package jp.co.ntt_f.ops.switchsiteclient.base.control;

import jp.co.ntt_f.ops.base.services.control.AbstractMainProcess;

import java.io.File;
import java.io.IOException;

/**
 * <p>[概 要] サイト切替切戻機能のメインプロセスです。</p>
 * <p>[詳 細] 特にありません。<br>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/05/09 III-V1-5-1 新規<br>
 *           2017/11/08 CWIII-0380 対応</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 2017/05/10 土屋 裕児 初版
 * @author 2017/11/08 田頭 翼 CWIII-0380 対応
 */
public final class SwitchSiteClientMainProcess extends AbstractMainProcess {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SwitchSiteClientMainProcess.java,v 1.4 2017/11/08 09:47:36 t.tagashira Exp $";

    /**
     * このプロセスのアプリケーション名です。
     */
    //CWIII-0380 修正行
    //public static final String APP_NAME = "kshome";
    public static final String APP_NAME = "kshome" + File.separator + "switchsite";

    /**
     * 設定ファイルのファイル名です。
     */
    private static final String CONFIG_FILE = "SwitchSiteClientInitFin.xml";

    /**
     * システムプロパティ raspberry.home のデフォルト値です。
     */
    private static final String DEFAULT_RASPBERRY_HOME = ".." + File.separator + "..";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     * <p>[備 考] 特にありません。</p>
     */
    private SwitchSiteClientMainProcess() {
    }

    /**
     * <p>[概 要] アプリケーション名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     * @return アプリケーション名
     */
    protected String getApplicationName() {
        return APP_NAME;
    }

    /**
     * <p>[概 要] 設定ファイル名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
     * @return 設定ファイル名
     */
    protected String getConfigFileName() {
        return CONFIG_FILE;
    }

    /**
     * <p>[概 要] クライアントのメイン処理を実装します。</p>
     * <p>[詳 細] クライアントの初期処理を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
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

        SwitchSiteClientMainProcess cmp = new SwitchSiteClientMainProcess();
        cmp.doMain(args);
    }
}

/*
 * $Log: SwitchSiteClientMainProcess.java,v $
 * Revision 1.4  2017/11/08 09:47:36  t.tagashira
 * CWIII-0380 対応
 *
 * Revision 1.3  2017/06/29 09:00:38  y-tuchiya
 * III-V1-5-1 サイト切替切戻機能 コーディング完了(ログ追加完了)
 *
 * Revision 1.2  2017/06/14 04:42:09  y-tuchiya
 * III-V1-5-1 サイト切替切戻機能 コメント反映(ログ、ダイアログは除く)
 *
 */