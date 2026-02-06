package jp.co.ntt_f.ops.base.services.control;

import java.io.File;

import jp.co.nttcom.parts.io.MessageHandler;
import jp.co.nttcom.parts.io.ComwareMessageHandlingException;

import jp.co.ntt_f.ops.base.services.initfin.InitFinConfigLoader;
import jp.co.ntt_f.ops.base.services.initfin.InitFinManager;

/**
 * <p>[概 要] メインプロセスの骨格実装です。</p>
 * <p>[詳 細] 通信サーバ、およびクライアントの main メソッドで実行する処理を
 *            定義します。具体的な内容については以下のとおりです。</p>
 * <ol type="1">
 * <li>メッセージハンドリング機能の初期処理を行います。</li>
 * <li>InitFinManager#runInitializer による初期処理を行います。</li>
 * <li>シャットダウンフックを登録し、終了処理の実行を予約します。</li>
 * </ol>
 * </p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public abstract class AbstractMainProcess {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractMainProcess.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 設定ファイルのパスです。
     */
    private static final String CONFIG_PATH = "config";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractMainProcess() {
    }

    /**
     * <p>[概 要] メイン処理を実行します。</p>
     * <p>[詳 細] クラス説明を参照して下さい。</p>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>初期処理でキャッチした例外がログ出力されるかどうかは例外が発生した
     *     タイミングに依存します。これはログを出力するためには、最低でも
     *     メッセージハンドリング機能の初期処理が正常終了している必要があるためです。
     *     メッセージハンドリング機能の初期処理が終了していない場合は、例外の
     *     スタックトレースをそのままコンソールへ出力するのみとなります。</li>
     * <li>このメソッドで例外をキャッチした場合は System.exit によって Java VM を
     *     終了します。なお、その際のステータスコードは 1 で固定します。</li>
     * </ol>
     * @param args コマンドライン引数を格納した配列
     */
    public final void doMain(String[] args) {

        String raspberryHome = null;

        try {
            raspberryHome = System.getProperty("raspberry.home");
        } catch (SecurityException secEx) {
            secEx.printStackTrace();
            System.exit(1);
        }

        if ((raspberryHome == null) || (raspberryHome.length() == 0)) {
            System.out.println("[FATAL] Could not get a property -- raspberry.home");
            System.exit(1);
        }

        String configPath
                = raspberryHome + File.separator
                + getApplicationName() + File.separator
                + CONFIG_PATH;

        try {
            MessageHandler.initialize(configPath);
        } catch (ComwareMessageHandlingException mhEx) {
            mhEx.printStackTrace();
            System.exit(1);
        }

        try {
            String initFinConfigPath = configPath + File.separator + getConfigFileName();
            InitFinConfigLoader configLoader = new InitFinConfigLoader(initFinConfigPath);
            InitFinManager manager = InitFinManager.getInstance();

            // シャットダウンフックは InitFinManager の初期化が完了しないと
            // 正常に動作しないので、まず初期化のみ行う
            manager.setUp(configLoader);

            // 初期処理で例外が発生した場合の System.exit でシャットダウンフックを
            // 起動し、成功した分の初期処理に対応する終了処理を実行したいので
            // シャットダウンフックの登録は初期処理の実行前に行う
            Thread hook = new ShutdownThread();
            Runtime.getRuntime().addShutdownHook(hook);

            manager.runInitializer();
        } catch (Exception ex) {
            MessageHandler mh = MessageHandler.getInstance();
            mh.handleException(this.getClass(), MessageHandler.FATAL, MessageHandler.FILE, ex);
            System.exit(1);
        }

    }

    /**
     * <p>[概 要] アプリケーション名を返します。</p>
     * <p>[詳 細] サブクラスはこのメソッドをオーバーライドして自分自身の
     *            アプリケーション名を返すよう実装して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アプリケーション名
     */
    protected abstract String getApplicationName();

    /**
     * <p>[概 要] 設定ファイル名を返します。</p>
     * <p>[詳 細] サブクラスはこのメソッドをオーバーライドして正しい
     *            設定ファイル名を返すよう実装して下さい。</p>
     * <p>[備 考] 設定ファイル名にパスを含める必要はありません。</p>
     * @return 設定ファイル名
     */
    protected abstract String getConfigFileName();

}

/*
 * $Log: AbstractMainProcess.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
