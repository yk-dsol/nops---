package jp.co.ntt_f.ops.client.base.util;

import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
// II-V1-5-7 削除行
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
//v2_2-52 追加開始
import java.io.File;
import jp.co.nttcom.parts.io.ComwareConfigAccessException;
import jp.co.nttcom.parts.io.ConfigInformation;
import jp.co.nttcom.parts.io.ConfigManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.parts.string.ComwarePrimitiveCheckException;
import jp.co.nttcom.parts.string.PrimitiveChecker;
// 故障管理ID:0002117 行追加
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil.ScreenInfo;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
//v2_2-52 追加終了

/**
 * <p>[概 要] クライアントの論理定数を表現し、共通関数を実装します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/09 v2_2-52 変更</p>
 * <p>        2012/06/18 II-V1-5-7 変更</p>
 * <p>        2015/03/17 故障管理ID:0002117 対応</p>
 * <p>Copyright(c) 2005,2015 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 * @author 2007/01/09 重井 真 v2_2-52 変更
 * @author 2012/06/18 林 範そく II-V1-5-7 変更
 * @author 2015/03/17 飯島 健一 故障管理ID:0002117 変更
 */
public final class ClientUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ClientUtil.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 属性情報よりユーザ ID を取得する為のキーです。
     */
    public static final String ATTR_USER_ID = "comid";

    /**
     * 属性情報よりユーザ名称を取得する為のキーです。
     */
    public static final String ATTR_USER_NAME = "cn";

    /**
     * 属性情報よりユーザ区分コードを取得する為のキーです。
     */
    public static final String ATTR_USERKBN_CD = "uc";

    /**
     * 属性情報より東西 OPC 区分を取得する為のキーです。
     */
    public static final String ATTR_OPC_KBN = "opc";

    /**
     * 属性情報よりブロック支店コードを取得する為のキーです。
     */
    public static final String ATTR_SITEN_CD = "bb";

    /**
     * 属性情報より県域支店コードを取得する為のキーです。
     */
    public static final String ATTR_EIGYO_CD = "pb";

    /**
     * 属性情報よりサービスセンタコードを取得する為のキーです。
     */
    public static final String ATTR_SC_CD = "sc";

    /**
     * 属性情報より資産管理会社コードを取得する為のキーです。
     */
    public static final String ATTR_SISNKAI_CD = "amc";

    /**
     * 属性情報より資産管理事業本部コードを取得する為のキーです。
     */
    public static final String ATTR_SISNJGHB_CD = "amh";

    /**
     * 属性情報より資産管理事業部コードを取得する為のキーです。
     */
    public static final String ATTR_SISNJGBU_CD = "amd";

    /**
     * 属性情報より資産管理事業所コードを取得する為のキーです。
     */
    public static final String ATTR_SISNJGSH_CD = "amb";

    /**
     * 属性情報よりメーカコードを取得する為のキーです。
     */
    public static final String ATTR_MAKER_CD = "mk";

    /**
     * 属性情報より接続先 OPC 区分を取得する為のキーです。
     */
    public static final String ATTR_CONNOPC_KBN = "copc";

    /**
     * 属性情報より機能番号を取得する為のキーです。
     */
    public static final String ATTR_FUNCTION_NO = "fc";

    /**
     * 属性情報より会社を取得する為のキーです。
     */
    public static final String ATTR_COMPANY_NM = "com";

    /**
     * 属性情報より部署を取得する為のキーです。
     */
    public static final String ATTR_BUSYO_NM = "sec";

    /**
     * ユーザの現在の作業ディレクトリを格納しています。
     */
    public static final String USER_DIR = System.getProperty("user.dir");

    /**
     * ファイル区切り文字を格納しています。
     */
    public static final String FILE_SEPARATOR = System.getProperty("file.separator");

    /**
     * 改行文字列を格納しています。
     */
    public static final String LINE_SEPARATOR = System.getProperty("line.separator");

    // II-V1-5-7 削除開始
    ///**
    // * 地図情報表示システムの実行ファイルパスを取得する為のキーです。
    // */
    //public static final String KEY_OGGK_MAIN_PATH = "oggkMain";
    // II-V1-5-7 削除終了

    /**
     * 対応完了者情報BOを格納する為のキーです。
     */
    public static final String SUPPORT_END_BO = "supportEndBO";

    /**
     * 格納用レクタングルのバインドキーに付加します。
     */
    public static final String KEY_RECT = "Rectangle";

    /**
     * ツールチップに使用するヘッダテキストを格納しています。
     */
    public static final String TOOL_TIP_HEAD_TEXT = "<html><Body bgcolor=\"#FFFF99\">";

    /**
     * ツールチップに使用するフッタテキストを格納しています。
     */
    public static final String TOOL_TIP_FOOT_TEXT = "</Body></html>";

    /**
     * 画面を識別するシーケンス番号が「最初の番号」であることを示します。
     */
    private static final int SEQUENCE_START_NUMBER = 0;

    /**
     * 画面を識別するシーケンス番号が「最後の番号」であることを示します。
     */
    private static final int SEQUENCE_END_NUMBER = 999999;

    /**
     * 画面を識別するシーケンス番号の 000000 フォーマットです。
     */
    public static final DecimalFormat SEQUENCE_NUMBER_FORMAT =
        new DecimalFormat("000000");

    /**
     * システムデータの MM/DD HH:MM フォーマットです。
     */
    public static final SimpleDateFormat SYSTEM_DATE_FORMAT =
        new SimpleDateFormat("MM/dd HH:mm");

    // 故障管理ID:0002117 追加開始
    /**
     * シーケンス番号管理設定ファイルのファイル名です。
     */
    private static final String CL_SEQUENCE_NUM_FILE = "CLSequenceNum.xml";

    /**
     * シーケンス番号管理設定のシーケンス番号を取得するキーを表します。
     */
    private static final String SEQ_NUM = "SEQ_NUM";

    /**
     * シーケンス番号管理設定ファイル読み込み、書き込み処理のリトライ回数です。
     */
    private static int fileIORetryNum = 5;

    /**
     * シーケンス番号管理設定ファイル読み込み、書き込み処理のリトライ間隔です。
     */
    private static int fileIORetryInterval = 200;

    /**
     * 文字列の"OK"を表します。
     */
    private static final String OK = "OK";

    /**
     * 文字列の"NG"を表します。
     */
    private static final String NG = "NG";

    /**
     * ファイルへの書き込みが成功したかを表すフラグです。<br>
     * OK: ファイルへ書き込めた場合に設定されます。<br>
     * NG: ファイルへ書き込めなかった場合に設定されます。<br>
     */
    private static String writeFileFlg = "OK";
    // 故障管理ID:0002117 追加終了

    /**
     * 画面を識別するためのシーケンス番号です。
     */
    private static int sequence;

    //v2_2-52 追加開始
    /**
     * 画面情報設定ファイルの格納ディレクトリです。
     */
    private static final String FRAME_CONFIG_DIR = "rect";

    /**
     * 画面情報設定ファイルから X 座標を取得するためのキーです。
     */
    private static final String FRAME_CONFIG_X = "x";

    /**
     * 画面情報設定ファイルから Y 座標を取得するためのキーです。
     */
    private static final String FRAME_CONFIG_Y = "y";

    /**
     * 画面情報設定ファイルから幅を取得するためのキーです。
     */
    private static final String FRAME_CONFIG_WIDTH = "width";

    /**
     * 画面情報設定ファイルから高さを取得するためのキーです。
     */
    private static final String FRAME_CONFIG_HEIGHT = "height";

    // 故障管理ID:0002117 追加開始
    /**
     * ファイルの読み込みに失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String FILE_READ_ERROR = "LZ00125";

    /**
     * ファイルの書き込みに失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String FILE_WRITE_ERROR = "LZ00126";

    /**
     * パラメータの設定誤りの場合に出力する警告ログのメッセージ ID です。
     */
    private static final String PARAMETER_ERROR = "LZ00127";

    /**
     * その他の異常が発生した場合に出力するエラーログのメッセージ ID です。
     */
    private static final String OTHER_ERROR = "LZ00104";
    // 故障管理ID:0002117 追加終了

    /**
     * デバッグログ出力用の Logger です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ClientUtil.class);
    //v2_2-52 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private ClientUtil() {
    }


    // 故障管理ID:0002117 追加開始
    /**
     * <p>[概 要] シーケンス番号生成処理の警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageID - String メッセージID
     * @param messageValues - ログに出力するメッセージ
     */
    private static void writeGetSequenceWarningLog(String messageID, String [] messageValues) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName("クライアント基底機能（共通クラス）");
        logHelper.setMessageId(messageID);
        logHelper.setMessageValues(messageValues);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] シーケンス番号管理設定ファイル読み込み処理です。</p>
     * <p>[詳 細] シーケンス番号を読み込み、読み込んだ値をチェックしてから
     *            読み込んだ値を変数sequenceへ設定します。<br>
     *            ファイルが読み込めない場合は、リトライを行います。<br>
     *            リトライを行ってもファイルが読み込めない場合や、
     *            読み込んだ値が正しくない場合、
     *            変数sequenceは変更しません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param restTryNum - int 残り実行回数
     */
    private static void readCLSequenceNumFile(int restTryNum) {
        if (MHH.isDebug()) {
            MHH.debug("readCLSequenceNumFile開始 残り実行回数: " + restTryNum);
        }
        if (restTryNum <= 0) {
            // リトライを行ってもファイルが読み込めない場合、変数sequenceは変更しない。
            String [] messageValues = {CL_SEQUENCE_NUM_FILE};
            writeGetSequenceWarningLog(FILE_READ_ERROR, messageValues);
            if (MHH.isDebug()) {
                MHH.debug("readCLSequenceNumFile終了 残り実行回数: " + restTryNum);
            }
            return;
        }

        // 前回シーケンス番号生成処理時にシーケンス番号管理設定ファイルへの書き込みが
        // 成功していた場合、シーケンス番号管理設定ファイル読み込み処理を行います。
        if (OK.equals(writeFileFlg)) {
            String fileSeqStr = "";
            try {
                // シーケンス番号管理設定ファイルからシーケンス番号を読み込む。
                ConfigInformation config = ConfigManager.loadConfig(
                        ClientCommonPathConstants.AP_CONFIG_PATH + FILE_SEPARATOR
                        + CL_SEQUENCE_NUM_FILE);
                fileSeqStr = config.getParameter(SEQ_NUM);
                // 読み込んだ値が整数、かつ、シーケンス番号の最小値以上最大値以下の間で
                // あるかのチェックを行う。
                PrimitiveChecker.checkInteger(fileSeqStr, SEQUENCE_START_NUMBER, SEQUENCE_END_NUMBER);
                sequence = Integer.parseInt(fileSeqStr);
                if (MHH.isDebug()) {
                    MHH.debug("ファイルから読み込んだシーケンス番号: " + sequence);
                }
            } catch (ComwareConfigAccessException e1) {
                // ファイルが読み込めない場合、リトライ。
                try {
                    Thread.sleep(fileIORetryInterval);
                } catch (InterruptedException e2) {
                    ErrorLogHelper logHelper = new ErrorLogHelper();
                    logHelper.setException(e2);
                    logHelper.setMessageId(OTHER_ERROR);
                    logHelper.writeLog();
                }
                if (MHH.isDebug()) {
                    MHH.debug("readCLSequenceNumFile終了 残り実行回数: " + restTryNum);
                }
                // 再帰的にメソッドを呼びリトライする。
                readCLSequenceNumFile(restTryNum - 1);
            } catch (ComwarePrimitiveCheckException e) {
                // 読み込んだ値が整数以外、または、最小値～最大値外の値の場合、警告ログを出力。
                String [] messageValues = {"fileSeqNum", fileSeqStr};
                writeGetSequenceWarningLog(PARAMETER_ERROR, messageValues);
                if (MHH.isDebug()) {
                    MHH.debug("readCLSequenceNumFile終了");
                }
            }
        }
    }

    /**
     * <p>[概 要] シーケンス番号管理設定ファイル書き込み処理です。</p>
     * <p>[詳 細] 変数sequenceのシーケンス番号をシーケンス番号管理設定ファイルへ
     *            書き込みます。<br>
     *            ファイルへ書き込めない場合は、リトライ回数分のリトライを行い、
     *            それでも書き込めない場合は、シーケンス番号管理設定ファイルの
     *            シーケンス番号を変更しません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param restTryNum - int 残り実行回数
     */
    private static void writeCLSequenceNumFile(int restTryNum) {
        if (MHH.isDebug()) {
            MHH.debug("writeCLSequenceNumFile開始 残り実行回数: " + restTryNum);
        }
        if (restTryNum <= 0) {
            // リトライを行ってもファイルが書き込めない場合、変数sequenceは変更しない。
            writeFileFlg = NG;
            String [] messageValues = {CL_SEQUENCE_NUM_FILE};
            writeGetSequenceWarningLog(FILE_WRITE_ERROR, messageValues);
            if (MHH.isDebug()) {
                MHH.debug("writeCLSequenceNumFile終了 残り実行回数: " + restTryNum);
            }
            return;
        }

        // シーケンス番号管理設定ファイルへ書き込む値を設定する。
        ConfigInformation config = new ConfigInformation();
        config.setParameter(SEQ_NUM, String.valueOf(sequence));
        try {
            // シーケンス番号管理設定ファイルへ書き込む。
            ConfigManager.storeConfig(ClientCommonPathConstants.AP_CONFIG_PATH
                    + FILE_SEPARATOR + CL_SEQUENCE_NUM_FILE, config);
            // 書き込めた場合、書き込み成功フラグにOKを設定する。
            writeFileFlg = OK;
            if (MHH.isDebug()) {
                MHH.debug("ファイルへ書き込んだシーケンス番号: " + sequence);
            }
        } catch (ComwareConfigAccessException e1) {
            // ファイルが書き込めない場合、リトライ。
            try {
                Thread.sleep(fileIORetryInterval);
            } catch (InterruptedException e2) {
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setException(e2);
                logHelper.setMessageId(OTHER_ERROR);
                logHelper.writeLog();
            }
            if (MHH.isDebug()) {
                MHH.debug("writeCLSequenceNumFile終了 残り実行回数: " + restTryNum);
            }
            // 再帰的にメソッドを呼びリトライする。
            writeCLSequenceNumFile(restTryNum - 1);
        }
        if (MHH.isDebug()) {
            MHH.debug("writeCLSequenceNumFile終了 残り実行回数: " + restTryNum);
        }
    }
    // 故障管理ID:0002117 追加終了

    /**
     * <p>[概 要] フォーマット 000000 の画面、セクションを識別するシーケンス番号を返します。</p>
     * <p>[詳 細] 端末APを再起動した場合でもシーケンス番号はリセットされません。
     *            （ハード故障時除く）</p>
     * <p>[備 考] 特にありません。</p>
     * @return フォーマット 000000 の画面を識別するシーケンス番号
     */
    public static synchronized String getSequence() {
        // 故障管理ID:0002117 追加開始
        // リトライ回数、リトライ間隔の設定値を取得
        String fileIORetryNumStr = AdhocConfigMap.get(AdhocConfigMapKeys.SEQNUM_FILE_IO_RETRY_NUM);
        String fileIORetryIntervalStr = AdhocConfigMap.get(AdhocConfigMapKeys.SEQNUM_FILE_IO_RETRY_INTERVAL);
        if (MHH.isDebug()) {
            MHH.debug("SEQNUM_FILE_IO_RETRY_NUM: " + fileIORetryNumStr);
            MHH.debug("SEQNUM_FILE_IO_RETRY_INTERVAL: " + fileIORetryIntervalStr);
        }
        try {
            // リトライ回数、リトライ間隔の値をチェック
            // 整数、かつ、0以上int型の最大値以下の数であれば、変数へ設定値を設定する
            PrimitiveChecker.checkInteger(fileIORetryNumStr, 0, Integer.MAX_VALUE);
            PrimitiveChecker.checkInteger(fileIORetryIntervalStr, 0, Integer.MAX_VALUE);
            fileIORetryNum = Integer.parseInt(fileIORetryNumStr);
            fileIORetryInterval = Integer.parseInt(fileIORetryIntervalStr);
        } catch (ComwarePrimitiveCheckException e) {
            String [] messageValues =
            {"SEQNUM_FILE_IO_RETRY_NUM, " + "SEQNUM_FILE_IO_RETRY_INTERVAL",
                    fileIORetryNumStr + ", " + fileIORetryIntervalStr};
            writeGetSequenceWarningLog(PARAMETER_ERROR, messageValues);
        }
        // シーケンス番号管理設定ファイルの値をsequenceに設定します。
        readCLSequenceNumFile(fileIORetryNum + 1);
        // 故障管理ID:0002117 追加終了

        if (SEQUENCE_END_NUMBER <= sequence) {
            sequence = SEQUENCE_START_NUMBER;
        }
        sequence++;

        // 故障管理ID:0002117 行追加
        // sequenceの値をシーケンス番号管理設定ファイルに設定します。
        writeCLSequenceNumFile(fileIORetryNum + 1);

        return SEQUENCE_NUMBER_FORMAT.format(sequence);
    }

    /**
     * <p>[概 要] 画面の中央になる Rectangle を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dim 画面の Dimension
     * @return 画面の中央になる Rectangle
     */
    public static Rectangle getCenterRectangle(Dimension dim) {
        return getCenterRectangle(dim.getWidth(), dim.getHeight());
    }


    /**
     * <p>[概 要] 画面の中央になる Rectangle を返します。</p>
     * <p>[詳 細] メニューインジケータの高さを考慮して境界を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param iWidth  画面幅
     * @param iHeight 画面高
     * @return 画面の中央になる Rectangle
     */
    public static Rectangle getCenterRectangle(double iWidth, double iHeight) {

        // スクリーンサイズを取得
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        // メニューインジケータのインスタンスを取得
        MenuIndicatorCL cl = MenuIndicatorCL.getInstance();

        // 画面の中央になる y 軸を算出
        int centerY = (int) (dim.height / 2 - iHeight / 2);
        // 画面の中央になるy軸がメニューインジケータの高さより小さい場合
        if (centerY < cl.getDefaultHeight()) {
            // メニューインジケータの高さを設定
            centerY = cl.getDefaultHeight();
        }

        Rectangle rectReturn = new Rectangle((int) (dim.width / 2 - iWidth / 2),
                                              centerY,
                                              (int) iWidth,
                                              (int) iHeight);

        return rectReturn;
    }


    /**
     * <p>[概 要] 指定されたキーで格納されている Rectangle を返します。</p>
     * <p>[詳 細] 格納されていない場合は、画面の中央になる Rectangle を返します。</p>
     * <p>[備 考] 格納されている Rectangle は、画面終了時に格納した Rectangle です。</p>
     * @param strKey  バインドキー
     * @param dWidth  デフォルトの画面の幅
     * @param dHeight デフォルトの画面の高さ
     * @return 指定されたキーで格納されている Rectangle
     */
    public static Rectangle getKeepRectangle(String strKey, int dWidth, int dHeight) {

        //v2_2-52 追加行
        return getKeepRectangle0(strKey, getCenterRectangle(dWidth, dHeight));
        //v2_2-52 削除開始
        // キャッシュオブジェクト生成
        //CacheObject cache = CacheObject.getInstance();
        //
        // バインドキーで取得したデータをRectangleにキャスト
        //Rectangle rectReturn = (Rectangle) cache.getAttribute(strKey + KEY_RECT);
        //
        // Rectangleを判定
        //if (rectReturn == null) {
        //    rectReturn = getCenterRectangle(dWidth, dHeight);
        //}
        //
        //return rectReturn;
        //v2_2-52 削除終了

    }


    /**
     * <p>[概 要] 指定されたキーで格納されている Rectangle を返します。</p>
     * <p>[詳 細] 格納されていない場合は、引数で指定された位置、サイズを設定した
     *            Rectangle を返します。</p>
     * <p>[備 考] 格納されている Rectangle は、画面終了時に格納した Rectangle です。</p>
     * <p>[履 歴] 2007/01/23 v2_2-52 追加</p>
     * @param strKey  バインドキー
     * @param dWidth  デフォルトの画面の幅
     * @param dHeight デフォルトの画面の高さ
     * @param x デフォルトの X 座標
     * @param y デフォルトの Y 座標
     * @return 指定されたキーで格納されている Rectangle
     */
    public static Rectangle getKeepRectangle(String strKey, int dWidth, int dHeight, int x, int y) {
        return getKeepRectangle0(strKey, new Rectangle(x, y, dWidth, dHeight));
    }


    /**
     * <p>[概 要] 指定されたキーで Rectangle を格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面終了時に Rectangle を格納します。</p>
     * @param strKey バインドキー
     * @param rect   指定されたキーで格納する Rectangle
     */
    public static void setKeepRectangle(String strKey, Rectangle rect) {

        //v2_2-52 追加開始
        if ((strKey == null) || (strKey.length() == 0)) {
            MHH.debug("[setKeepRectangle] 引数strKeyがnullまたは空文字列のため処理終了");
            return;
        }
        //v2_2-52 追加終了

        // キャッシュオブジェクト生成
        CacheObject cache = CacheObject.getInstance();
        // キャッシュを更新
        cache.setAttribute(strKey + KEY_RECT, rect);

        //v2_2-52 追加開始
        // Rectangleを外部ファイルに保存する
        storeFrameConfig(strKey, rect);
        //v2_2-52 追加終了

    }


    /**
     * <p>[概 要] 地図情報表示システムの実行ファイルパスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/18 II-V1-5-7 削除</p>
     * @return 地図情報表示システムの実行ファイルパス
     */
    //public static String getOggkMainPath() {
    //
    //    // キャッシュオブジェクト生成
    //    CacheObject cache = CacheObject.getInstance();
    //
    //    // 格納されている地図情報表示システムの実行ファイルパスを取得
    //    String oggkMainPath = (String) cache.getAttribute(KEY_OGGK_MAIN_PATH);
    //
    //    return oggkMainPath;
    //
    //}


    /**
     * <p>[概 要] 地図情報表示システムの実行ファイルパスを格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/18 II-V1-5-7 削除</p>
     * @param oggkMainPath 地図情報表示システムの実行ファイルパス
     */
    //public static void setOggkMainPath(String oggkMainPath) {
    //
    //    // キャッシュオブジェクト生成
    //    CacheObject cache = CacheObject.getInstance();
    //    // キャッシュを更新
    //    cache.setAttribute(KEY_OGGK_MAIN_PATH, oggkMainPath);
    //
    //}


    /**
     * <p>[概 要] 対応完了者情報 BO を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応完了者情報 BO
     */
    public static IBusinessObject getSupportEndBO() {

        // キャッシュオブジェクト生成
        CacheObject cache = CacheObject.getInstance();

        // 格納されている対応完了者情報 BO を取得
        IBusinessObject supportEndBO = (IBusinessObject) cache.getAttribute(SUPPORT_END_BO);

        return supportEndBO;
    }


    /**
     * <p>[概 要] 対応完了者情報 BO を格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param supportEndBO 対応完了者情報 BO
     */
    public static void setSupportEndBO(IBusinessObject supportEndBO) {

        // キャッシュオブジェクト生成
        CacheObject cache = CacheObject.getInstance();
        // キャッシュを更新
        cache.setAttribute(SUPPORT_END_BO, supportEndBO);
    }


    /**
     * <p>[概 要] フォーマット MM/DD HH:MM のシステムデータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フォーマット MM/DD HH:MM のシステムデータ
     */
    public static String getSystemDate() {
        return SYSTEM_DATE_FORMAT.format(new Date());
    }


    /**
     * <p>[概 要] 地図情報表示システムを起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/18 II-V1-5-7 削除</p>
     * @param buildingId    ビル ID
     * @param showMapKindCd 地図表示種別 CD
     * @return 起動に成功した場合は true、そうでなければ false
     */
    //public static boolean startUpMapSystem(String buildingId, String showMapKindCd) {
    //
    //    // 端末共通情報を取得
    //    ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
    //    // 格納領域
    //    StringBuffer buffer = new StringBuffer();
    //    buffer.append(getOggkMainPath());
    //    buffer.append(" -A ");
    //    buffer.append(clientInfo.getAccessTicket());
    //    buffer.append(" -G ");
    //    buffer.append(clientInfo.getSvreKbn());
    //
    //    // 個人ユーザとして識別されている場合
    //    if (clientInfo.isPersonalized()) {
    //        buffer.append(" -U ");
    //        buffer.append(clientInfo.getPersonalUserId());
    //    }
    //
    //    buffer.append(" -T ");
    //    buffer.append(clientInfo.getUserKbnCd());
    //
    //    buffer.append(" -M ");
    //    buffer.append(showMapKindCd);
    //
    //    // ビルIDを判定
    //    if (buildingId != null && 0 < buildingId.length()) {
    //        buffer.append(" -B ");
    //        buffer.append(buildingId);
    //    }
    //
    //    try {
    //
    //        // 地図情報表示システムを起動
    //        Runtime.getRuntime().exec(buffer.toString());
    //        return true;
    //
    //    } catch (Exception e) {
    //
    //        // システム異常ログを出力
    //        FatalErrorLogHelper fatalLogHelper = new FatalErrorLogHelper();
    //        fatalLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
    //        fatalLogHelper.setMessageId("CJ01005");
    //        fatalLogHelper.setException(e);
    //        fatalLogHelper.writeLog();
    //
    //        return false;
    //
    //    }
    //
    //}

    /**
     * <p>[概 要] 指定されたキーで格納されている Rectangle を返します。</p>
     * <p>[詳 細] 格納されていない場合は、引数で指定されたデフォルトの
     *            Rectangle を返します。</p>
     * <p>[備 考] 格納されている Rectangle は、画面終了時に格納した Rectangle です。</p>
     * <p>[履 歴] 2007/01/23 v2_2-52 追加</p>
     * @param key バインドキー
     * @param defaultRectangle デフォルトの画面位置、および画面サイズを格納した Rectangle
     * @return 指定されたキーで格納されている Rectangle
     */
    private static Rectangle getKeepRectangle0(String key, Rectangle defaultRectangle) {

        if ((key == null) || (key.length() == 0)) {
            MHH.debug("[getKeepRectangle] 引数strKeyがnullまたは空文字列のため処理不可能");
            return defaultRectangle;
        }

        // キャッシュオブジェクト生成
        CacheObject cache = CacheObject.getInstance();

        // バインドキーで取得したデータをRectangleにキャスト
        Rectangle r = (Rectangle)cache.getAttribute(key + KEY_RECT);

        // Rectangleを判定
        if (r == null) {
            // 画面情報設定ファイルからRectangleを取得する
            r = loadFrameConfig(key);
        }

        if (r == null) {
            // Rectangleがキャッシュにも画面情報設定ファイルにも
            // 保存されていない場合はデフォルトのRectangleを返す
            r = defaultRectangle;
        } else {
            // キャッシュ、または画面情報設定ファイルから
            // Rectangleを取得できた場合はそのRectangleの
            // 妥当性をチェックする
            if (!isValidRectangle(r)) {
                // 妥当性チェックでエラーとなった場合は
                // デフォルトのRectangleを返す
                r = defaultRectangle;
            }
        }

        return r;

    }


    /**
     * <p>[概 要] 画面情報設定ファイルから Rectangle を取得します。</p>
     * <p>[詳 細] 画面情報設定ファイルに保存されている Rectangle の
     *            内容を復元して返します。</p>
     * <p>[備 考] 画面情報設定ファイルから Rectangle を取得できない場合は
     *            null を返します。</p>
     * <p>[履 歴] 2007/01/09 v2_2-52 追加</p>
     * @param key バインドキー
     * @return 画面情報設定ファイルから取得した Rectangle
     */
    private static Rectangle loadFrameConfig(String key) {

        // 画面情報設定ファイルのフルパスを編集する
        String fileName = getFrameConfigFileName(key);
        File file = new File(fileName);

        // 画面情報設定ファイルが存在しない場合はこの時点で処理を終了する
        if (!file.exists()) {
            return null;
        }

        Rectangle r = null;

        try {
            ConfigInformation config = ConfigManager.loadConfig(fileName);

            String x = config.getParameter(FRAME_CONFIG_X);
            String y = config.getParameter(FRAME_CONFIG_Y);
            String width = config.getParameter(FRAME_CONFIG_WIDTH);
            String height = config.getParameter(FRAME_CONFIG_HEIGHT);

            // 画面情報設定ファイルから読み込んだ設定値の妥当性を検証する
            PrimitiveChecker.checkInteger(x, Integer.MIN_VALUE, Integer.MAX_VALUE);
            PrimitiveChecker.checkInteger(y, Integer.MIN_VALUE, Integer.MAX_VALUE);
            PrimitiveChecker.checkInteger(width, Integer.MIN_VALUE, Integer.MAX_VALUE);
            PrimitiveChecker.checkInteger(height, Integer.MIN_VALUE, Integer.MAX_VALUE);

            // 画面情報設定ファイルから読み込んだ設定値からRectangleを作成する
            r = new Rectangle();
            r.x = Integer.parseInt(x);
            r.y = Integer.parseInt(y);
            r.width = Integer.parseInt(width);
            r.height = Integer.parseInt(height);
        } catch (ComwareConfigAccessException configEx) {
            writeConfigAccessErrorLog("画面情報復元処理", "LJ07001", fileName, configEx);
        } catch (ComwarePrimitiveCheckException checkEx) {
            writeConfigAccessErrorLog("画面情報復元処理", "LJ07001", fileName, checkEx);
        }

        return r;

    }


    /**
     * <p>[概 要] Rectangle を画面情報設定ファイルへ保存します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/09 v2_2-52 追加</p>
     * @param key バインドキー
     * @param r 画面情報設定ファイルへ保存する Rectangle
     */
    private static void storeFrameConfig(String key, Rectangle r) {

        // 画面情報設定ファイルへの出力内容を編集する
        ConfigInformation config = new ConfigInformation();
        config.setParameter(FRAME_CONFIG_X, String.valueOf(r.x));
        config.setParameter(FRAME_CONFIG_Y, String.valueOf(r.y));
        config.setParameter(FRAME_CONFIG_WIDTH, String.valueOf(r.width));
        config.setParameter(FRAME_CONFIG_HEIGHT, String.valueOf(r.height));

        // 画面情報設定ファイルのフルパスを編集する
        String fileName = getFrameConfigFileName(key);

        try {
            ConfigManager.storeConfig(fileName, config);
        } catch (ComwareConfigAccessException configEx) {
            writeConfigAccessErrorLog("画面情報保存処理", "LJ07002", fileName, configEx);
        }

    }


    /**
     * <p>[概 要] 画面情報設定ファイルのフルパスを編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/09 v2_2-52 追加</p>
     * @param key バインドキー
     * @reutrn 画面情報設定ファイルのフルパス
     */
    private static String getFrameConfigFileName(String key) {

        StringBuffer sb = new StringBuffer();
        sb.append(System.getProperty("raspberry.home"));
        sb.append(FILE_SEPARATOR);
        sb.append(AdhocConfigMap.get(AdhocConfigMapKeys.APP_NAME));
        sb.append(FILE_SEPARATOR);
        sb.append(FRAME_CONFIG_DIR);
        sb.append(FILE_SEPARATOR);
        sb.append(key);
        sb.append(".xml");

        return sb.toString();

    }


    /**
     * <p>[概 要] 画面情報設定ファイルアクセスエラー時の警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/09 v2_2-52 追加</p>
     * @param executorName 処理名
     * @param messageId メッセージ ID
     * @param fileName 画面情報設定ファイルのフルパス
     * @param t ファイルアクセスエラーを示す例外
     */
    private static void writeConfigAccessErrorLog(
        String executorName,
        String messageId,
        String fileName,
        Throwable t
    ) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(executorName);
        logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(new String[] {fileName});
        logHelper.setException(t);
        logHelper.writeLog();

    }


    /**
     * <p>[概 要] Rectangle の内容が正しいかどうかを返します。</p>
     * <p>[詳 細] Rectangle の内容に基づく画面の位置、およびサイズの設定が
     *            可能かどうかを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/09 v2_2-52 追加</p>
     * @param r 判定対象の Rectangle
     * @return Rectangle の内容が正しい場合は true、そうでなければ false
     */
    private static boolean isValidRectangle(Rectangle r) {

        int x = r.x;
        int y = r.y;
        int width = r.width;
        int height = r.height;

        // 引数の Rectangle の妥当性を検証するために必要となる
        // デスクトップ描画領域に関する情報を取得する
        ScreenInfo si = GraphicsUtil.getScreenInfo();
        int minX = si.getMinX();
        int maxX = si.getMaxX();
        int minY = si.getMinY();
        int maxY = si.getMaxY();
        int minWidth = si.getMinFrameWidth();
        int maxWidth = si.getMaxFrameWidth();
        int minHeight = si.getMinFrameHeight();
        int maxHeight = si.getMaxFrameHeight();

        // X座標がデスクトップ描画領域の範囲外であればエラーとする
        if ((x < minX) || (x > maxX)) {
            return false;
        }

        // Y座標がデスクトップ描画領域の範囲外であればエラーとする
        if ((y < minY) || (y > maxY)) {
            return false;
        }

        // 画面幅が指定可能範囲外であればエラーとする
        if ((width < minWidth) || (width > maxWidth)) {
            return false;
        }

        // 画面高さが指定可能範囲外であればエラーとする
        if ((height < minHeight) || (height > maxHeight)) {
            return false;
        }

        return true;

    }


}


/*
 * $Log: ClientUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */