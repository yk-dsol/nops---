package jp.co.ntt_f.ops.client.operation.common.util.misc;

import java.io.File;
// v3_1-56 削除行
//import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.nttcom.parts.io.ComwareConfigAccessException;
import jp.co.nttcom.parts.io.ConfigInformation;
import jp.co.nttcom.parts.io.ConfigManager;
// v3_1-56 削除行
//import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 入力履歴ファイルを管理するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2007/11/08 原口 雅則 v3_1-56 変更
 */
public final class InputHistoryFileManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InputHistoryFileManager.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    // v3_1-56 削除開始
    ///**
    // * このプロセスのアプリケーション名です。
    // */
    //private static final String APP_NAME = "client";
    // v3_1-56 削除終了

    // v3_1-56 削除開始
    ///**
    // * 設定ファイルのパスです。
    // */
    //private static final String CONFIG_PATH = "inh";
    // v3_1-56 削除終了

    /**
     * 入力履歴ファイルの入力に失敗した場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String INPUT_ERROR = "CZ00021";

    /**
     * 入力履歴ファイルの出力に失敗した場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String OUTPUT_ERROR = "CZ00112";

    /**
     * 入力履歴ファイルの入出力に失敗した場合に出力するダイアログの埋め込み文字列です。
     */
    private static final String[] INPUT_HISTORY_FILE = {"入力履歴"};

    // v3_1-56 削除開始
    ///**
    // * メッセージ出力変数です。
    // */
    //private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(InputHistoryFileManager.class);
    // v3_1-56 削除終了

    /**
     * 入力履歴ファイル名（運転情報情報設定）です。
     */
    public static final String OPESTATINFOSETUP_FILE = "inh_opestatinfosetup.xml";

    /**
     * 入力履歴ファイル名（遠隔制御設定）です。
     */
    public static final String REMOTECTRLSETUP_FILE = "inh_remotectrlsetup.xml";

    /**
     * 入力履歴ファイル名（定間隔計測表示）です。
     */
    public static final String REGINTMEASDISP_FILE = "inh_regintmeasdisp.xml";

    // v3_1-56 追加開始
    /**
     * 入力履歴ファイル名（システム警報試験）です。
     */
    public static final String SYSTEMALARMTEST_FILE = "inh_systemalarmtest.xml";
    // v3_1-56 追加終了

    /**
     * キー項目（選択オプション区分）です。
     */
    public static final String KEY_SELECTKBN = "selectKbn";

    /**
     * キー項目（バーコード番号）です。
     */
    public static final String KEY_BARCORD = "barcord";

    /**
     * キー項目（東西ＯＰＣ識別ＣＤ）です。
     */
    public static final String KEY_OPCSBTCD = "opcSbtCd";

    /**
     * キー項目（エリア名称）です。
     */
    public static final String KEY_SITENNM = "sitenNm";

    /**
     * キー項目（エリアＣＤ）です。
     */
    public static final String KEY_SITENCD = "sitenCd";

    /**
     * キー項目（県域名称）です。
     */
    public static final String KEY_EIGYONM = "eigyoNm";

    /**
     * キー項目（県域ＣＤ）です。
     */
    public static final String KEY_EIGYOCD = "eigyoCd";

    /**
     * キー項目（サービスセンタ名称）です。
     */
    public static final String KEY_SCNM = "scNm";

    /**
     * キー項目（サービスセンタＣＤ）です。
     */
    public static final String KEY_SCCD = "scCd";

    /**
     * キー項目（ビル名称）です。
     */
    public static final String KEY_BILLNM = "billNm";

    /**
     * キー項目（ビルＩＤ）です。
     */
    public static final String KEY_BILLID = "billId";

    /**
     * キー項目（ビル読み仮名）です。
     */
    public static final String KEY_BILLKNM = "billKNm";

    /**
     * キー項目（ビルランク）です。
     */
    public static final String KEY_BLRANK = "blRank";

    /**
     * キー項目（資産管理会社名称（ビル））です。
     */
    public static final String KEY_SISNKAIBINM = "sisnkaiBiNm";

    /**
     * キー項目（資産管理会社ＣＤ（ビル））です。
     */
    public static final String KEY_SISNKAIBICD = "sisnkaiBiCd";

    /**
     * キー項目（設備群名称）です。
     */
    public static final String KEY_SOTIGNNM = "setubignNm";

    /**
     * キー項目（設備群ＣＤ）です。
     */
    public static final String KEY_SOTIGNCD = "setubignCd";

    /**
     * キー項目（設置フロア名称）です。
     */
    public static final String KEY_FLOORNM = "floorNm";

    /**
     * キー項目（設置フロアＣＤ）です。
     */
    public static final String KEY_FLOORCD = "floorCd";

    /**
     * キー項目（資産管理会社名称（設備））です。
     */
    public static final String KEY_SISNKAISONM = "sisnkaiSoNm";

    /**
     * キー項目（資産管理会社ＣＤ（設備））です。
     */
    public static final String KEY_SISNKAISOCD = "sisnkaiSoCd";

    /**
     * キー項目（監視装置ＩＤ）です。
     */
    public static final String KEY_SOTIID = "sotiId";

    /**
     * キー項目（資産管理会社名称）です。
     */
    public static final String KEY_SISNKAINM = "sisnkaiNm";

    /**
     * キー項目（資産管理会社ＣＤ）です。
     */
    public static final String KEY_SISNKAICD = "sisnkaiCd";

    /**
     * キー項目（処理番号）です。
     */
    public static final String KEY_SHORINO = "shoriNo";

    /**
     * キー項目（システム番号）です。
     */
    public static final String KEY_SYSTEMNO = "systemNo";

    /**
     * キー項目（供給先ＣＤ）です。
     */
    public static final String KEY_KYOKYUCD = "kyokyuCd";

    /**
     * キー項目（設備フィルタオプション）です。
     */
    public static final String KEY_SETUBIFILTER = "setubiFilter";

    /**
     * キー項目（蓄電池・エンジン設備）です。
     */
    public static final String KEY_ENGBATSBT = "engBatSbt";

    /**
     * キー項目（Ｍ系・簡易ＲＥ識別フラグ）です。
     */
    public static final String KEY_MBFLG = "mbFlg";

    /**
     * キー項目（収容種別）です。
     */
    public static final String KEY_SYUSBT = "syuSbt";

    /**
     * キー項目（収容ビルＩＤ）です。
     */
    public static final String KEY_SYUBILLID = "syuBillId";

    /**
     * キー項目（収容監視装置ＩＤ）です。
     */
    public static final String KEY_SYUSOTIID = "syuSotiId";

    /**
     * キー項目（設備状態選択有無）です。
     */
    public static final String KEY_SETUBISTATSELECT = "setubiStatSelect";

    /**
     * キー項目（設備状態）です。
     */
    public static final String KEY_SETUBISTAT = "setubiStat";

    /**
     * キー項目（警報種別選択有無）です。
     */
    public static final String KEY_KEIHOUSBTSELECT = "keihouSbtSelect";

    /**
     * キー項目（警報種別）です。
     */
    public static final String KEY_KEIHOUSBT = "keihouSbt";

    /**
     * キー項目（表示情報フィルタ）です。
     */
    public static final String KEY_DISPINFOFILTER = "dispInfoFilter";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private InputHistoryFileManager() {

    }


    /**
     * <p>[概 要] 入力履歴ファイルパス取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param configFile 入力履歴ファイル
     * @return 入力履歴ファイルパス
     * @throws ComwareConfigAccessException ファイル入出力に失敗した場合
     */
    private static String getInitFinConfigPath(String configFile) throws ComwareConfigAccessException {

        String configPath = ClientCommonPathConstants.INH_PATH + File.separator + configFile;
        return configPath;
    }


    /**
     * <p>[概 要] 入出力エラーダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frame 呼び出し元フレーム
     * @param messageId メッセージＩＤ
     */
    private static void showDialog(AbstractFrame frame, String messageId) {

        // ダイアログを生成
        BaseDialog dialog = BaseDialog.createDialog(frame, frame.getTitle(), null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_WARNING, messageId,
                        INPUT_HISTORY_FILE);

        // ダイアログを表示
        dialog.showDialog();
        dialog.toFront();
    }


    /**
     * <p>[概 要] 入力履歴の存在チェックを行います。</p>
     * <p>[詳 細] 入力履歴の利用可否チェックも行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param configFile 入力履歴ファイル
     * @return checkFlg 存在チェックフラグ
     */
    public static boolean checkExistFile(String configFile) {

        boolean checkFlg = false;
        try {
            // 設定情報をロード
            ConfigInformation config = ConfigManager.loadConfig(getInitFinConfigPath(configFile));
            // データの存在チェック
            if ((config.keys()).hasMoreElements()) {
                // データ有 かつ 利用可能
                checkFlg = true;
            } else {
                // データ無
                checkFlg = false;
            }
        } catch (ComwareConfigAccessException e) {
            // ファイルロードエラー
            checkFlg = false;
        }
        return checkFlg;
    }


    /**
     * <p>[概 要] ファイル出力時の設定情報をロードします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frame 呼び出し元フレーム
     * @param configFile 入力履歴ファイル
     * @return config 設定情報
     * @throws ComwareConfigAccessException ファイル入出力に失敗した場合
     */
    public static ConfigInformation outputLoadConfig(AbstractFrame frame,
                    String configFile) throws ComwareConfigAccessException {

        try {
            // 設定情報をロード
            ConfigInformation config = ConfigManager.loadConfig(getInitFinConfigPath(configFile));

            return config;
        } catch (ComwareConfigAccessException e) {
            // 入出力エラーダイアログを表示
            showDialog(frame, OUTPUT_ERROR);
            throw e;
        }
    }


    /**
     * <p>[概 要] ファイル情報取得時の設定情報をロードします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frame 呼び出し元フレーム
     * @param configFile 入力履歴ファイル
     * @return config 設定情報
     * @throws ComwareConfigAccessException ファイル入出力に失敗した場合
     */
    public static ConfigInformation inputLoadConfig(AbstractFrame frame, String configFile)
                    throws ComwareConfigAccessException {

        try {
            // 設定情報をロード
            ConfigInformation config = ConfigManager.loadConfig(getInitFinConfigPath(configFile));

            return config;
        } catch (ComwareConfigAccessException e) {
            // 入出力エラーダイアログを表示
            showDialog(frame, INPUT_ERROR);
            throw e;
        }
    }


    /**
     * <p>[概 要] 設定情報を保存します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frame 呼び出し元フレーム
     * @param configFile 入力履歴ファイル
     * @param config 設定情報
     * @throws ComwareConfigAccessException ファイル保存に失敗した場合
     */
    public static void storeConfig(AbstractFrame frame, String configFile,
                    ConfigInformation config) throws ComwareConfigAccessException {

        try {
            // 設定を保存
            ConfigManager.storeConfig(getInitFinConfigPath(configFile), config);
        } catch (ComwareConfigAccessException e) {
            // 入出力エラーダイアログを表示
            showDialog(frame, OUTPUT_ERROR);
            throw e;
        }
    }

    /**
     * <p>[概 要] 入力履歴ファイルの利用可否を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param config 設定情報
     * @return 入力履歴ファイルの利用可否
     */
    public static boolean isUsable(ConfigInformation config) {

        boolean retFlg = false;

        // 入力履歴ファイルの東西ＯＰＣ識別ＣＤを取得
        int opcSbtCd = Integer.parseInt(config.getParameter(InputHistoryFileManager.KEY_OPCSBTCD));
        // 端末共通情報を取得
        ClientCommonInfo commonInfo = ClientCommonInfo.getInstance();

        if (commonInfo.isAllAreasClient() || opcSbtCd == Integer.parseInt(commonInfo.getConnOpcKbn())) {
            // 全国監視端末 または 入力履歴ファイルの東西OPC識別＝端末の接続先OPC識別
            retFlg = true;
        } else {
            // 入力履歴ファイルの東西OPC識別≠端末の接続先OPC識別
            retFlg = false;
        }
        return retFlg;
    }
}

/*
 * $Log: InputHistoryFileManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
