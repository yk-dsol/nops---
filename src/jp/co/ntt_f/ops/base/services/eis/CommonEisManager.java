package jp.co.ntt_f.ops.base.services.eis;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
import jp.co.nttcom.raspberry.integration.systemconnection.EisManager;
import jp.co.nttcom.raspberry.integration.systemconnection.inbound.IInboundConnectionPathInfo;
import jp.co.nttcom.raspberry.integration.systemconnection.inbound.simple.ISimpleEisInboundConnection;
import jp.co.nttcom.raspberry.integration.systemconnection.outbound.IEisConnectionFactory;
import jp.co.nttcom.raspberry.integration.systemconnection.outbound.simple.ISimpleEisConnection;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

/**
 * <p>[概 要] サーバ・EIS 間通信の管理クラスです。</p>
 * <p>[詳 細] Raspberry フレームワークが提供するサーバ・EIS 間通信機能を用いて、
 *            サーバ内での EIS コネクション（ソケット接続）を管理します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, J2EE Connector Architecture 1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class CommonEisManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommonEisManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final CommonEisManager instance = new CommonEisManager();

    /**
     * プライベートロックです。
     */
    private final Object lock = new Object();

    /**
     * アプリケーションごとの EisManager のインスタンスを格納します。
     */
    private Map emMap = new HashMap();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private CommonEisManager() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static CommonEisManager getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 指定されたアプリケーションの初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param appName アプリケーション名
     * @param path 設定ファイルのパス
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(String appName, String path)
        throws ComwareAppInitFinException
    {

        synchronized (lock) {
            if (emMap.containsKey(appName)) {
                throw new ComwareAppInitFinException(appName + " was already initialized");
            }

            EisManager em = EisManager.createNonManagedInstance();
            em.initialize(appName, path, null);
            emMap.put(appName, em);
        }

    }

    /**
     * <p>[概 要] 指定されたアプリケーションの終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param appName アプリケーション名
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void terminate(String appName) throws ComwareAppInitFinException {

        EisManager em = null;

        synchronized (lock) {
            if (!emMap.containsKey(appName)) {
                throw new ComwareAppInitFinException(appName + " was already terminated");
            }

            em = (EisManager)emMap.remove(appName);
        }

        em.terminate(null);

    }

    /**
     * <p>[概 要] 発呼コネクションインタフェースを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cfName コネクションファクトリ名
     * @return 発呼コネクションインタフェース
     * @throws ComwareEisConnectionException インターフェースの取得に失敗した場合
     */
    public ISimpleEisConnection getOutboundConnection(String cfName)
        throws ComwareEisConnectionException
    {

        IEisConnectionFactory ecf = getEisConnectionFactory(cfName);
        return ecf.getSimpleEisConnection();

    }

    /**
     * <p>[概 要] 着呼コネクションインタフェースを取得します。</p>
     * <p>[詳 細] 指定された接続パス情報を持つ着呼コネクションインターフェースを
     *            取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cfName コネクションファクトリ名
     * @param pathInfo 接続パス情報
     * @return 着呼コネクションインタフェース
     * @throws ComwareEisConnectionException インターフェースの取得に失敗した場合
     */
    public ISimpleEisInboundConnection getInboundConnection(
        String cfName,
        IInboundConnectionPathInfo pathInfo
    )   throws ComwareEisConnectionException
    {

        IEisConnectionFactory ecf = getEisConnectionFactory(cfName);
        return ecf.getSimpleEisInboundConnection(pathInfo);

    }

    /**
     * <p>[概 要] コネクションファクトリを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cfName コネクションファクトリ名
     * @return コネクションファクトリ
     * @throws ComwareEisConnectionException コネクションファクトリの取得に失敗した場合
     */
    private IEisConnectionFactory getEisConnectionFactory(String cfName)
        throws ComwareEisConnectionException
    {

        IEisConnectionFactory ecf = null;

        synchronized (lock) {
            Iterator it = emMap.keySet().iterator();

            while (it.hasNext() && (ecf == null)) {
                String appName = (String)it.next();
                EisManager em = (EisManager)emMap.get(appName);
                Map cfMap = em.getConnectionFactories();
                ecf = (IEisConnectionFactory)cfMap.get(cfName);
            }
        }

        if (ecf == null) {
            throw new ComwareEisConnectionException(
                "No such EIS connection factory (" + cfName + ")");
        }

        return ecf;

    }

}

/*
 * $Log: CommonEisManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
