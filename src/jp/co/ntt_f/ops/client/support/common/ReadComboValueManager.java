package jp.co.ntt_f.ops.client.support.common;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.nttcom.parts.io.ComwareConfigAccessException;
import jp.co.nttcom.parts.io.ConfigInformation;
import jp.co.nttcom.parts.io.ConfigManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] XMLファイルを管理するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7, WebLogic 10.3.5</p>
 * <p>[履 歴] 2006/08/08 CWK2-0006 FC2 対応。
 *            2016/12/21 連絡票235 修正。</p>
 * <p>Copyright(c) 2005, 2016 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 安藤 友一 初版
 * @author 2006/08/08 武正 貴嗣 CWK2-0006 FC2 対応
 * @author 2016/12/21 小柳 光平 連絡票235 修正
 */
public final class ReadComboValueManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReadComboValueManager.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 入力履歴ファイルの入出力に失敗した場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String READ_COMBO_ERROR = "CZ00021";

    /**
     * 入力履歴ファイルの入出力に失敗した場合に出力するダイアログの埋め込み文字列です。
     */
    private static final String[] READ_COMBO_INFO = {"コンボボックス取得ファイル"};

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(ReadComboValueManager.class);

    /**
     * キー項目（最大要素数）です。
     */
    public static final String KEY_COUNT = "counter";

    /**
     * キー項目（項目のテンプレート）です。
     */
    public static final String KEY_VALUE = "value";

    /**
     * キー項目（コードのテンプレート）です。
     */
    public static final String KEY_CODE = "code";

    // CWK2-0006 FC2 修正開始
    /**
     * 空文字です。
     */
    public static final String EMPTY_STRING = "";

    /**
     * 数値判定用の正規表現です。
     */
    private static final String MATCH_NUMERIC = "\\d+";
    // CWK2-0006 FC2 修正終了

    // 連絡票235 追加開始
    /**
     * xmlファイルで取得した2次元配列の2次元目を指定します。
     */
    private static final int ARRY_NUM = 1;
    // 連絡票235 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private ReadComboValueManager() {

    }

    /**
     * <p>[概 要] 設定されたXMLファイルのコンボボックス情報を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param configFile ファイル名称
     * @param frame 呼び出し元画面
     * @return comboValues 設定情報
     * @throws ComwareConfigAccessException ファイル出力に失敗した場合
     */
    public static String[][] getComboValues(AbstractFrame frame,
            String configFile) throws ComwareConfigAccessException {
        //取得値を設定する為のString配列
        String[][] comboValues;
        //1件分を保持するString配列
        String[] strs;
        try {

            //取得値の塊(hashTable)を取得
            ConfigInformation valueInfo = loadComboValues(configFile);
            //要素数を取得
            int counter = Integer.parseInt(valueInfo.getParameter(KEY_COUNT));
            comboValues = new String[counter][2];

            for (int i = 1; i <= counter; i++) {
                strs = new String[2];
                strs[0] = String.valueOf(i);
                strs[1] = valueInfo.getParameter(KEY_VALUE + i);
                comboValues[i - 1] = strs;

            }
            return comboValues;
        } catch (ComwareConfigAccessException e) {
            showDialog(frame, READ_COMBO_ERROR, READ_COMBO_INFO);
            throw e;
        }
    }

    /**
     * <p>[概 要] 設定されたXMLファイルのコンボボックス情報を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 内線番号取得時に使用します。</p>
     * @param configFile ファイル名称
     * @param frame 呼び出し元画面
     * @param configFileName ファイル名称(カナ)
     * @return comboValues 設定情報
     * @throws ComwareConfigAccessException ファイル出力に失敗した場合
     */
    public static String[][] getComboValues(AbstractFrame frame,
            String configFile, String configFileName) throws ComwareConfigAccessException {

        // CWK2-0006 FC2 削除開始
//        // ファイル名称(カナ)をメッセージに設定します。
//        String[] message = {configFileName};
        // CWK2-0006 FC2 削除終了

        //取得値を設定する為のString配列
        String[][] comboValues;
        //1件分を保持するString配列
        String[] strs;
        try {

            //取得値の塊(hashTable)を取得
            ConfigInformation valueInfo = loadComboValues(configFile);
            //要素数を取得
            // CWK2-0006 FC2 追加開始
            String keyCounter = valueInfo.getParameter(KEY_COUNT);
            boolean isNum = isNumeric(keyCounter);
            // 該当情報が数値でない場合、パラメータをnullで戻します。
            if (!isNum) {
                return null;
            }
            // CWK2-0006 FC2 追加終了
            int counter = Integer.parseInt(keyCounter);
            comboValues = new String[counter][2];

            for (int i = 1; i <= counter; i++) {
                strs = new String[2];
                strs[0] = String.valueOf(i);
                strs[1] = valueInfo.getParameter(KEY_VALUE + i);
                comboValues[i - 1] = strs;
            }
            return comboValues;
        } catch (ComwareConfigAccessException e) {
            // CWK2-0006 FC2 削除行
//            showDialog(frame, READ_COMBO_ERROR, message);
            throw e;
        }
    }

    /**
     * <p>[概 要] 設定されたXMLファイルのコンボボックス情報を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param configFile ファイル名称
     * @param frame 呼び出し元画面
     * @param showDialogFlg ダイアログ表示フラグ
     * @return comboValues 設定情報
     * @throws ComwareConfigAccessException ファイル出力に失敗した場合
     */
    public static String[][] getComboValues(AbstractFrame frame,
            String configFile, boolean showDialogFlg) throws ComwareConfigAccessException {
        //取得値を設定する為のString配列
        String[][] comboValues;
        //1件分を保持するString配列
        String[] strs;
        try {

            //取得値の塊(hashTable)を取得
            ConfigInformation valueInfo = loadComboValues(configFile);
            //要素数を取得
            int counter = Integer.parseInt(valueInfo.getParameter(KEY_COUNT));
            comboValues = new String[counter][2];

            for (int i = 1; i <= counter; i++) {
                strs = new String[2];
                strs[0] = String.valueOf(i);
                strs[1] = valueInfo.getParameter(KEY_VALUE + i);
                comboValues[i - 1] = strs;
            }
            return comboValues;
        } catch (ComwareConfigAccessException e) {
            if (showDialogFlg) {
                showDialog(frame, READ_COMBO_ERROR, READ_COMBO_INFO);
            }
            throw e;
        }
    }

    /**
     * <p>[概 要] 設定されたXMLファイルのコンボボックス情報を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param configFile ファイル名称
     * @param frame 呼び出し元画面
     * @return comboValues 設定情報
     * @throws ComwareConfigAccessException ファイル出力に失敗した場合
     */
    public static String[][] getXMLValues(AbstractFrame frame,
            String configFile) throws ComwareConfigAccessException {
        //取得値を設定する為のString配列
        String[][] comboValues;
        //1件分を保持するString配列
        String[] strs;
        try {

            //取得値の塊(hashTable)を取得
            ConfigInformation valueInfo = loadComboValues(configFile);
            //要素数を取得
            int counter = Integer.parseInt(valueInfo.getParameter(KEY_COUNT));
            comboValues = new String[counter][2];

            for (int i = 1; i <= counter; i++) {
                strs = new String[2];
                strs[0] = String.valueOf(i);
                strs[1] = valueInfo.getParameter(KEY_VALUE + i);
                comboValues[i - 1] = strs;

            }
            return comboValues;
        } catch (ComwareConfigAccessException e) {
            showDialog(frame, READ_COMBO_ERROR, READ_COMBO_INFO);
            throw e;
        }
    }

    /**
     * <p>[概 要] 設定されたXMLファイルのコンボボックス情報を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param configFile ファイル名称
     * @param frame 呼び出し元画面
     * @return comboValues 設定情報
     * @throws ComwareConfigAccessException ファイル出力に失敗した場合
     */
    public static String[][] getComboCodeAndValues(AbstractFrame frame,
            String configFile) throws ComwareConfigAccessException {
        //取得値を設定する為のString配列
        String[][] comboValues;
        //1件分を保持するString配列
        String[] strs;
        try {

            //取得値の塊(hashTable)を取得
            ConfigInformation valueInfo = loadComboValues(configFile);
            //要素数を取得
            int counter = Integer.parseInt(valueInfo.getParameter(KEY_COUNT));
            comboValues = new String[counter][2];

            for (int i = 1; i <= counter; i++) {
                strs = new String[2];
                strs[0] = valueInfo.getParameter(KEY_CODE + i);
                strs[1] = valueInfo.getParameter(KEY_VALUE + i);
                comboValues[i - 1] = strs;
            }
            return comboValues;
        } catch (ComwareConfigAccessException e) {
            showDialog(frame, READ_COMBO_ERROR, READ_COMBO_INFO);
            throw e;
        }
    }

    /**
     * <p>[概 要] 設定情報をロードします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param configFile ファイル名称
     * @return config 設定情報
     * @throws ComwareConfigAccessException ファイル出力に失敗した場合
     */
    private static ConfigInformation loadComboValues(String configFile) throws ComwareConfigAccessException {

        try {
            ConfigInformation config = ConfigManager.loadConfig(getInitFinConfigPath(configFile));

            return config;
        } catch (ComwareConfigAccessException e) {
            throw e;
        }
    }

    /**
     * <p>[概 要] コンボボックス設定ファイルパス取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param configFile コンボボックス設定ファイル
     * @return コンボボックス設定ファイルパス
     */
    private static String getInitFinConfigPath(String configFile) {

        String raspberryHome = null;

        try {
            raspberryHome = System.getProperty("raspberry.home");
        } catch (SecurityException secEx) {
            if (MHH.isDebug()) {
                MHH.debug("[FATAL] " + secEx);
            }
            System.exit(1);
        }
        if ((raspberryHome == null) || (raspberryHome.length() == 0)) {
            if (MHH.isDebug()) {
                MHH.debug("[FATAL] Could not get a property -- raspberry.home");
            }
            System.exit(1);
        }

        String configPath = ClientCommonPathConstants.AP_CONFIG_PATH;
        String initFinConfigPath = configPath + File.separator + configFile;

        return initFinConfigPath;
    }

    /**
     * <p>[概 要] 出力エラーダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frame 呼び出し元フレーム
     * @param messageId 設定メッセージ
     * @param message   メッセージ内容
     */
    private static void showDialog(AbstractFrame frame, String messageId, String[] message) {

        // 日付フォーマットを取得
        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
        // ダイアログを生成
        BaseDialog dialog = BaseDialog.createDialog(frame,
                frame.getTitle(),
                sdf.format(new Date()),
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_WARNING,
                messageId,
                message);

        // ダイアログを表示
        dialog.showDialog();
    }

    /**
     * <p>[概 要] 指定文字列が数値型か判定します。</p>
     * <p>[詳 細] 指定文字列が数値型に変換可能かを判定します。</p>
     * <p>[備 考] true:数値変換可
     *            false:数値変換不可</p>
     * @param strValue 指定文字列
     * @return 判定結果
     */
    public static boolean isNumeric(String strValue) {
        if (strValue == null ||  EMPTY_STRING.equals(strValue)) {
            return false;
        }
        Pattern pattern = Pattern.compile(MATCH_NUMERIC);
        Matcher matcher = pattern.matcher(strValue);
        return matcher.matches();
    }

    // 連絡票235 追加開始
    /**
     * <p>[概 要] XMLファイルから取得した2次元配列のKEY_VALUEを取り出しリスト化します。</p>
     * <p>[詳 細] XMLファイルから取得したデータの内、2次元配列の2次元目であるKEY_VALUEを取得し、リストにします。</p>
     * <p>[備 考] 連絡票235 修正により追加</p>
     * @param frame 呼び出し元画面
     * @param filename ファイル名称
     * @param configFileName ファイル名称(カナ)
     * @return XMLファイルから取得したデータのKEY_VALUEリスト
     * @throws ComwareConfigAccessException ファイル出力に失敗した場合
     */
    public static List getXmlVal(AbstractFrame frame, String filename, String configFileName)
            throws ComwareConfigAccessException {

        // XMLファイルから取得するカウンターとvalueが格納された2次元配列を格納します。
        String[][] xmlstrs = null;
        // xmlリストから取得したvalueを格納リスト
        List aryvallst = new ArrayList();

        //xmlファイルのデータを取得するために設定されたxmlのデータを読み込んで２次元配列で返却するメソッドを呼び出します
        xmlstrs = getComboValues(frame, filename, configFileName);

        //xmlファイルから取得したデータがnullでなければ、必要なvalue要素を取り出すための判定です、
        if (xmlstrs != null) {
            //取得したデータからコンボボックスの表示に必要な要素をリストにします。
            for (int i = 0; i < xmlstrs.length; i++) {
                aryvallst.add(xmlstrs[i][ARRY_NUM]);
            }
        }
        return aryvallst;
    }
    // 連絡票235 追加終了

}

/*
 * $Log: ReadComboValueManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
