package jp.co.ntt_f.ops.snmp.base;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import com.adventnet.snmp.snmp2.SnmpAPI;
import com.adventnet.snmp.snmp2.SnmpException;
import com.adventnet.snmp.snmp2.SnmpSession;

import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

/**
 * <p>[概 要] SnmpSession オブジェクトのファクトリです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] このクラスが参照されるまでに SnmpConfigMap が適切に
 *            初期化されている必要がある点に注意して下さい。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, AdventNet SNMP API 4</p>
 * <p>[履 歴] 2006/01/26 CWK2-0084PT, CWK2-0087PT 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class SnmpSessionFactory {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SnmpSessionFactory.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * SNMP API のデバッグモードをパラメータマップから取得するためのキーです。
     */
    private static final String SNMPAPI_DEBUG = "SNMPAPI_DEBUG";

    /**
     * このクラスのインスタンスです。
     */
    private static final SnmpSessionFactory instance = new SnmpSessionFactory();

    /**
     * プライベートロックです。
     */
    private final Object lock = new Object();

    /**
     * 初期化されているかどうかを示します。
     */
    private boolean initialized;

    /**
     * SnmpAPI オブジェクトです。
     */
    private SnmpAPI api;

    /**
     * SNMP エージェントとの通信タイムアウト時間です。
     */
    private int timeout;

    /**
     * スレッドごとの SnmpSession オブジェクトを格納するマップです。
     * java.lang.ThreadLocal で管理した場合、terminate メソッドで
     * 全ての SnmpSession をクローズすることができないのでマップで
     * 管理するようにしています。
     */
    private Map sessionMap;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SnmpSessionFactory() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * @return このクラスのインスタンス
     */
    public static SnmpSessionFactory getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 内部状態を初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Map args) throws ComwareAppInitFinException {

        synchronized (lock) {
            // すでに初期処理が実行されている場合はエラーとする
            if (initialized) {
                throw new ComwareAppInitFinException("already initialized");
            }

            boolean debug = Boolean.valueOf((String)args.get(SNMPAPI_DEBUG)).booleanValue();

            api = new SnmpAPI(debug);
            timeout = Integer.parseInt(SnmpConfigMap.get(SnmpConfigMap.SNMP_TIME_OUT));
            sessionMap = new HashMap();
            initialized = true;
        }

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 内部状態をクリアします。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void terminate() throws ComwareAppInitFinException {

        SnmpAPI oldApi = null;
        Map oldSessionMap = null;

        synchronized (lock) {
            // すでに終了処理が実行されている場合は何もしない
            if (!initialized) {
                return;
            }

            oldApi = api;
            oldSessionMap = sessionMap;

            // インスタンスフィールドの内容をクリアする
            api = null;
            timeout = 0;
            sessionMap = null;
            initialized = false;
        }

        Iterator it = oldSessionMap.values().iterator();

        // SnmpSession スレッドを停止する
        while (it.hasNext()) {
            SnmpSession session = (SnmpSession)it.next();
            session.close();
        }

        oldSessionMap.clear();

        // SnmpAPI スレッドを停止する
        oldApi.close();

    }

    /**
     * <p>[概 要] SnmpSession オブジェクトを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] (以下を参照)
     * <ol type="1">
     * <li>返される SnmpSession オブジェクトのプロパティのうち、
     *     タイムアウトに関するプロパティについてはあらかじめ
     *     このメソッドで設定します。</li>
     * <li>返される SnmpSession オブジェクトはすでにオープンされているため、
     *     呼び出し元で SnmpSession#open を実行してはなりません。</li>
     * </ol>
     * @return SnmpSession オブジェクト
     * @throws IllegalStateException 初期処理が実行されていない場合
     * @throws SnmpException SnmpSession オブジェクトの生成に失敗した場合
     */
    public SnmpSession getSnmpSession() throws SnmpException {

        String threadName = Thread.currentThread().getName();

        synchronized (lock) {
            if (!initialized) {
                throw new IllegalStateException("already terminated");
            }

            // SnmpSession オブジェクトはスレッド単位で再利用する
            SnmpSession session = (SnmpSession)sessionMap.get(threadName);

            if (session == null) {
                session = new SnmpSession(api);
                session.setTimeout(timeout);
                session.setTimeoutPolicy(new SnmpTimeoutPolicy());
                session.open();

                sessionMap.put(threadName, session);
            }

            return session;
        }

    }

}

/*
 * $Log: SnmpSessionFactory.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
