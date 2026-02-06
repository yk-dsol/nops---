package jp.co.ntt_f.ops.client.base.control;

import java.io.File;
import java.io.IOException;
import jp.co.ntt_f.ops.base.services.control.AbstractMainProcess;


/**
 * <p>[概 要] クライアントのメインプロセスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public final class ClientMainProcess extends AbstractMainProcess {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ClientMainProcess.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * このプロセスのアプリケーション名です。
     */
    public static final String APP_NAME = "kshome";

    /**
     * 設定ファイルのファイル名です。
     */
    private static final String CONFIG_FILE = "ClientInitFin.xml";

    /**
     * システムプロパティ raspberry.home のデフォルト値です。
     */
    private static final String DEFAULT_RASPBERRY_HOME = ".." + File.separator + "..";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private ClientMainProcess() {
    }


    /**
     * <p>[概 要] アプリケーション名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アプリケーション名
     */
    protected String getApplicationName() {
        return APP_NAME;
    }


    /**
     * <p>[概 要] 設定ファイル名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定ファイル名
     */
    protected String getConfigFileName() {
        return CONFIG_FILE;
    }


    /**
     * <p>[概 要] クライアントのメイン処理を実装します。</p>
     * <p>[詳 細] クライアントの初期処理を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args コマンドライン引数を格納した配列
     */
    public static void main(String[] args) {

        // クライアントシステムをインストールしたディレクトリを決定する。
        // ・商用環境はデフォルト値
        // ・開発環境はシステムプロパティのraspberry.homeに指定された値
        String raspberryHome = System.getProperty("raspberry.home");

        if (raspberryHome == null) {
            raspberryHome = DEFAULT_RASPBERRY_HOME;
        }

        File file = new File(raspberryHome);

        // 相対パスも指定可能なので正規のパス名に変換する
        try {
            raspberryHome = file.getCanonicalPath();
        } catch (IOException ioEx) {
            ioEx.printStackTrace();
            System.exit(1);
        }

        System.setProperty("raspberry.home", raspberryHome);

        ClientMainProcess cmp = new ClientMainProcess();
        cmp.doMain(args);

    }

}


/*
 * $Log: ClientMainProcess.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */