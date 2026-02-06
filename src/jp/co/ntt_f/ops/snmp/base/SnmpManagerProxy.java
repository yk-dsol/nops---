package jp.co.ntt_f.ops.snmp.base;

import jp.co.nttcom.parts.concurrent.ThreadChannel;
import jp.co.nttcom.parts.concurrent.ThreadWork;
import jp.co.nttcom.parts.exception.ComwareIllegalArgumentException;
import jp.co.nttcom.parts.exception.ComwareParameterNullException;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;

/**
 * <p>[概 要] SNMP 送受信処理を実行するためのクラスです。</p>
 * <p>[詳 細] 内部でスレッドプールを管理し、SNMP 送受信処理を並列に実行します。</p>
 * <p>[備 考] スレッドプールについては Parts が提供する ThreadChannel を使用します。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/01/25 CWK2-0133PT 対応。</p>
 * <p>[履 歴] 2011/7/15 システム正常性監視強化 変更</p>
 * <p>Copyright(c) 2005,2011 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 * @author 2011/7/15 東川佳弘 システム正常性監視強化 変更
 */
public final class SnmpManagerProxy {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SnmpManagerProxy.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * スレッドプール名です。
     */
    private static final String POOL_NAME = "SnmpManagerProxy";

    /**
     * 機能名です。
     */
    private static final String FUNCTION_NAME = "SNMP送受信機能";

    /**
     * 処理名です。
     */
    private static final String PROCESS_NAME = "SNMP送受信処理";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static SnmpManagerProxy instance = new SnmpManagerProxy();

    /**
     * デバッグログ出力用の Logger です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SnmpManagerProxy.class);

    /**
     * スレッドプールです。
     */
    private ThreadChannel threadChannel;

    /**
     * スレッドプール終了に伴う警告ログがすでに出力されているかどうかを示します。
     */
    private boolean alreadyLogged;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を抑止します。</p>
     */
    private SnmpManagerProxy() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * @return このクラスのインスタンス
     */
    public static SnmpManagerProxy getInstace() {
        return instance;
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] スレッドプールを起動します。</p>
     * <p>[備 考] すでにスレッドプールが起動されている場合は何もしません。</p>
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public synchronized void initialize() throws ComwareAppInitFinException {

        // すでにスレッドプールが起動されている場合は何もしない
        if (threadChannel != null) {
            MHH.debug("SnmpManagerProxy : already initialized");
            return;
        }

        // ワーカスレッド数は SnmpConfigMap から取得する
        int threads = Integer.parseInt(SnmpConfigMap.get(SnmpConfigMap.POOLSIZE_MANAGER));

        try {
            // スレッドプールを起動する。なおキューの大きさは無制限とする
            threadChannel = new ThreadChannel(threads, POOL_NAME);
            threadChannel.execute();
            MHH.debug("SnmpManagerProxy : successfully initialized");
        } catch (ComwareIllegalArgumentException argEx) {
            // キューの大きさを無制限としているため、この例外は実際にはスローされない
            throw new ComwareAppInitFinException(argEx, argEx.getMessage());
        }

        // 警告ログの抑止を解除する
        alreadyLogged = false;

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] スレッドプールを終了します。</p>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>すでにスレッドプールが終了している場合は何もしません。</li>
     * <li>スレッドプールの終了は ThreadChannel#shutdown で行います。
     *     スレッドプールのキュー上のタスクがどのように扱われるかについては
     *     Parts API ドキュメントを参照して下さい。</li>
     * </ol>
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public synchronized void terminate() throws ComwareAppInitFinException {

        // すでにスレッドプールが終了している場合は何もしない
        if (threadChannel == null) {
            MHH.debug("SnmpManagerProxy : already terminated");
            return;
        }

        // スレッドプールを終了する
        threadChannel.shutdown();
        threadChannel = null;
        MHH.debug("SnmpManagerProxy : successfully terminated");

    }

    /**
     * <p>[概 要] スレッドプールに仕事を登録します。</p>
     * <p>[詳 細] 登録された仕事は、スレッドプールにキューイングされます。</p>
     * <p>[備 考] すでにスレッドプールが終了している場合は警告ログを出力して
     *            処理を終了します。なお、この警告ログは一度しか出力しません。</p>
     * @param work スレッドプールに登録する仕事
     * @throws SnmpException スレッドプールへの仕事の登録に失敗した場合
     */
    public synchronized void setWork(ThreadWork work) throws SnmpException {

        // すでにスレッドプールが終了している場合は何もしない
        if (threadChannel == null) {
            // 最初に上記の条件を満たしたスレッドによって一度だけ警告ログを出力する
            if (!alreadyLogged) {
                WarningLogHelper logHelper = new WarningLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setMessageId("LJ05001");
                logHelper.setMessageValues(new String[] {PROCESS_NAME});
                logHelper.writeLog();
                alreadyLogged = true;
            }
            return;
        }

        try {
            // スレッドプールに仕事を登録する
            threadChannel.put(work);

            if (MHH.isDebug()) {
                MHH.debug("SnmpManagerProxy : 実行待ちのタスク数 = " + threadChannel.getPoolSize());
            }
        } catch (ComwareParameterNullException nullEx) {
            throw new SnmpException("ThreadWork is null", nullEx);
        } catch (InterruptedException irEx) {
        }

    }

    /**
     * <p>[概 要] スレッドプールにおける「キューに登録されている仕事の数」を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ThreadChannel#getPoolSize() の委譲メソッドです。</p>
     * <p>[履 歴] 2011/7/15 システム正常性監視強化 追加</p>
     * @return キューに登録されている仕事の数
     * @see jp.co.nttcom.parts.concurrent.ThreadChannel#getPoolSize()
     */
    public synchronized int getPoolSize() {
        return threadChannel.getPoolSize();
    }

}

/*
 * $Log: SnmpManagerProxy.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
