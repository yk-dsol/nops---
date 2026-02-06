package jp.co.ntt_f.ops.client.support.support.alarm.alarmnotice;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Hashtable;
import java.util.regex.Pattern;

import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// CWK2-0084MA 追加行
import jp.co.ntt_f.ops.client.support.common.IDialogCallBack;
import jp.co.ntt_f.ops.client.support.common.SComCallBackDialog;
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;
import jp.co.ntt_f.ops.common.constants.AlmSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.alarm.alarmnotice.AlarmNoticePublishBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラーム通知を管理します。</p>
 * <p>[詳 細] システムアラームと端末アラームの受付を行います。
 *            アラーム通知履歴ファイルの作成と、アラーム通知画面の抑制を行います。
 *            アラーム通知画面は必ずこのクラスを経由して呼び出す必要があります。
 *            アラーム通知画面終了時に、必ずこのクラスの終了メソッドを呼び出す必要があります。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/07/20 CWK2-0146SP 新規作成。
 *            2017/06/15 III-V1-4 対応。</p>
 * <p>Copyright(c) 2006,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 2006/07/20 藤本 勇人 初版
 * @author 2017/06/15 小池 弘幸 III-V1-4 変更
 */
// CWK2-0084MA 修正開始
//public final class AlarmNoticeHistoryManage {
public final class AlarmNoticeHistoryManage implements IDialogCallBack{
//  CWK2-0084MA 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmNoticeHistoryManage.java,v 1.2 2017/06/20 04:33:11 h-koike Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AlarmNoticeHistoryManage.class);

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "F040700";

    /**
     * 機能名称です。
     */
    private static final String FUNCTION_NAME = "アラーム通知";

    /**
     * 初期パラメータキー:アラーム通知表示制限値
     */
    private static final String KEY_ALARM_NOTICE_LIMIT  = "ALARM_NOTICE_LIMIT";

    /**
     * 初期パラメータキー:履歴ファイルフォルダパス
     */
    private static final String KEY_FILE_DIR_PATH  = "FILE_DIR_PATH";

    /**
     * 初期パラメータキー:履歴ファイル規定容量
     */
    private static final String KEY_FILE_LIMIT  = "FILE_LIMIT";

    /**
     * ファイルセパレータ
     */
    private static final String FILE_SEPARATOR = System.getProperty("file.separator");

    /**
     * 行セパレータ
     */
    private static final String LINE_SEPARATOR = System.getProperty("line.separator");

    /**
     * 埋め込み文字:半角スペース
     */
    private static final String HALF_SPECE = " ";

    /**
     * 埋め込み文字:半角ハイフン
     */
    private static final String HALF_HYPHEN  = "-";

    /**
     * 埋め込み文字:全角ハイフン
     */
    private static final String FULL_HYHPEN  = "－";

    /**
     * ユーザディレクトリ
     */
    private static final String USER_DIR = System.getProperty("user.dir");

    /**
     * カレントファイル名（ファイル比較のため小文字に制限）
     */
    private static final String CURRENT_FILE_NAME = "alarmhistory.txt";

    /**
     * テンポラリファイル名（ファイル比較のため小文字に制限）
     */
    private static final String TEMP_FILE_NAME = "alarmhistorytemp.txt";

    /**
     * メモ帳実行コマンド
     */
    private static final String EXEC_NOTEPAD_COMMAND = "notepad";

    /**
     * ファイルエンコード
     */
    private static final String FILE_ENCODE = "MS932";

    /**
     * ダイアログＩＤ：表示抑止のダイアログ
     */
    private static final String DIALOG_ID_DSP_OFF = "DSP_OFF";

    /**
     * メッセージ：CF45003
     */
    private static final String MESSAGE_ID_DSP_OVER = "CF45003";

    /**
     * メッセージ：CF45004
     */
    private static final String MESSAGE_ID_CREATE_FILE_FAILD = "CF45004";

    /**
     * メッセージ：CF45005
     */
    private static final String MESSAGE_ID_CALL_NOTEPAD_FAILD = "CF45005";

    /**
     * メッセージ：CF45006
     */
    private static final String MESSAGE_ID_NO_DIR_PATH = "CF45006";

    /**
     * メッセージ：CF45007
     */
    private static final String MESSAGE_ID_NO_WRITE_PERMISSION  = "CF45007";

    /**
     * メッセージ：CZ00102
     */
    private static final String MESSAGE_ID_SYSTEM_ERROR  = "CZ00102";

    /**
     * メッセージ：LF45002
     */
    private static final String LOG_ID_CREATE_FILE_FAILD = "LF45002";

    /**
     * メッセージ：LF45003
     */
    private static final String LOG_ID_CALL_NOTEPAD_FAILD = "LF45003";

    /**
     * メッセージ：LF45004
     */
    private static final String LOG_ID_FILE_RENAME_FAILD = "LF45004";

    /**
     * メッセージ：LF45005
     */
    private static final String LOG_ID_NO_WRITE_PERMISSION = "LF45005";

    /**
     * メッセージ：LZ00104
     */
    private static final String LOG_ID_SYSTEM_ERROR  = "LZ00104";

    /**
     * メッセージ：LZ00110
     */
    private static final String LOG_ID_RELEASE_ERROR  = "LZ00110";

    /**
     * アラーム通知履歴ファイルのパターン定義
     */
    public static final Pattern filePattern = Pattern.compile("\\d{14}.*txt");

    /**
     * アラーム通知表示制限値：（件数）<デフォルト：10>
     */
    private static int alarmNoticeLimit = 10;

    /**
     * 履歴ファイルフォルダパス：（パス）<デフォルト：../almh>
     */
    private static String fileDirPath = USER_DIR + FILE_SEPARATOR + ".." + FILE_SEPARATOR + "almh";

    /**
     * 履歴ファイル規定容量：（ＫＢ）<デフォルト：80>
     */
    private static int fileLimit = 80 * 1024;

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static AlarmNoticeHistoryManage instance = null;

    /**
     * アラーム通知履歴ファイル書き込み排他制御用オブジェクト
     */
    private final Object logMutex = new Object();

    /**
     * 通知上限判定処理の排他制御用オブジェクト
     */
    private final Object countMutex = new Object();

    /**
     * 表示オーバーフラグ
     */
    private boolean isDspOver = false;

    /**
     * 表示件数
     */
    private int currentDspCount = 0;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private AlarmNoticeHistoryManage() {
    }

    /**
     * <p>[概 要] 唯一のインスタンスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return AlarmNoticeHistoryManage
     */
    public static synchronized AlarmNoticeHistoryManage getInstance() {

        if (instance == null) {
            instance = new AlarmNoticeHistoryManage();
        }

        return instance;
    }

    /**
     * <p>[概 要] 初期化情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     */
    void initialize(Hashtable args) {
        //-- 内部初期パラメータの設定を行う
        // アラーム通知表示制限値の初期設定
        if (args.containsKey(KEY_ALARM_NOTICE_LIMIT)) {
            try {
                alarmNoticeLimit = Integer.parseInt(args.get(KEY_ALARM_NOTICE_LIMIT).toString());
            } catch (Exception e) {
                // エラー時はデフォルトで動作する。
                if (MHH.isDebug()) {
                    MHH.debug("アラーム通知表示制限値は初期値で動作します。（設定値：" + alarmNoticeLimit +  "）");
                }
            }
        }
        // 履歴ファイルフォルダパスの初期設定
        String tmpFileDirPath = null;
        if (args.containsKey(KEY_FILE_DIR_PATH)) {
            try {
                tmpFileDirPath = args.get(KEY_FILE_DIR_PATH).toString();
            } catch (Exception e) {
                // エラー時はデフォルトで動作する。
            }
        }
        // 履歴ファイル規定容量の初期設定
        if (args.containsKey(KEY_FILE_LIMIT)) {
            try {
                fileLimit = Integer.parseInt(args.get(KEY_FILE_LIMIT).toString()) * 1024;
            } catch (Exception e) {
                // エラー時はデフォルトで動作する。
                if (MHH.isDebug()) {
                    MHH.debug("履歴ファイル規定容量は初期値で動作します。（設定値：" + fileLimit +  "）");
                }
            }
        }

        // 表示オーバーフラグの初期化
        isDspOver = false;
        // 現在のアラーム通知画面数の初期化
        currentDspCount = 0;

        //-- ファイル書き込みチェックを行う。
        // フォルダパスの設定チェック
        if (tmpFileDirPath == null || tmpFileDirPath.length() == 0) {
            // デフォルトパスで動作する。

            showCenterDialog(MenuIndicatorCL.getInstance(),
                    // CWK2-0084MA 追加開始
                    null,
                    null,
                    // CWK2-0084MA 追加終了
                    FUNCTION_NAME,
                    ClientUtil.SYSTEM_DATE_FORMAT.format(new Date()),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_WARNING,
                    MESSAGE_ID_NO_DIR_PATH,
                    new String [] {fileDirPath});

            if (MHH.isDebug()) {
                MHH.debug("履歴ファイルフォルダパスは初期値で動作します。（設定値：" + fileDirPath +  "）");
            }
        } else {
            // 指定パスを設定する。
            fileDirPath = tmpFileDirPath;
        }

        // パスが存在しない
        File dirPath = new File(fileDirPath);
        File filePath = new File(fileDirPath, CURRENT_FILE_NAME);
        if (!dirPath.exists()) {
            if (dirPath.mkdir()) {
                if (MHH.isDebug()) {
                    MHH.debug("フォルダが見つかりません。新規作成します。（パス：" + dirPath.getPath() +  "）");
                }
            } else {
                // フォルダ自体の作成に失敗
                showCenterDialog(MenuIndicatorCL.getInstance(),
                        // CWK2-0084MA 追加開始
                        null,
                        null,
                        // CWK2-0084MA 追加終了
                        FUNCTION_NAME,
                        ClientUtil.SYSTEM_DATE_FORMAT.format(new Date()),
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_WARNING,
                        MESSAGE_ID_NO_WRITE_PERMISSION,
                        new String [] {filePath.getPath()});
                return;
            }
        }

        // 履歴ファイルの書き込みチェック
        if (filePath.exists()) {
            // ファイルが存在すれば書き込みチェックを行う。
            if (filePath.isFile() && filePath.canWrite()) {
                // 書き込み可能なファイルであればＯＫ
                if (MHH.isDebug()) {
                    MHH.debug("アラーム通知履歴ファイルパスを設定しました。（パス：" + filePath.getPath() +  "）");
                }
            } else {
                // 書き込み不可であればＮＧ
                showCenterDialog(MenuIndicatorCL.getInstance(),
                        // CWK2-0084MA 追加開始
                        null,
                        null,
                        // CWK2-0084MA 追加終了
                        FUNCTION_NAME,
                        ClientUtil.SYSTEM_DATE_FORMAT.format(new Date()),
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_WARNING,
                        MESSAGE_ID_NO_WRITE_PERMISSION,
                        new String [] {filePath.getPath()});
                return;
            }
        } else {
            // ファイルが存在しなければ新規作成する。
            try {
                filePath.createNewFile();
            } catch (IOException ioe) {
                // 新規ファイル作成に失敗した場合
                showCenterDialog(MenuIndicatorCL.getInstance(),
                        // CWK2-0084MA 追加開始
                        null,
                        null,
                        // CWK2-0084MA 追加終了
                        FUNCTION_NAME,
                        ClientUtil.SYSTEM_DATE_FORMAT.format(new Date()),
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_WARNING,
                        MESSAGE_ID_NO_WRITE_PERMISSION,
                        new String [] {filePath.getPath()});
                return;
            }
        }
    }


    /**
     * <p>[概 要] メニューインジケータからアラーム通知画面を呼び出すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 画面間パラメータ
     */
    public void receiveParameter(Object message) {
        receiveParameter(null, message);
    }

    /**
     * <p>[概 要] アラーム通知画面を呼び出すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親画面
     * @param message 画面間パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame, Object message) {

        // 配信サーバオブジェクトの場合、データの詰め替えを行う
        AlarmNoticeCP almParam = null;

        if (message instanceof AlarmNoticePublishBO) {
            almParam = convertParameter((AlarmNoticePublishBO)message);
        } else {
            almParam = (AlarmNoticeCP)message;
        }

        if (MHH.isDebug()) {
            MHH.debug("アラーム通知履歴の書き込みを行います。");
        }
        // ファイル書き込みのためスレッド間排他制御を行う
        synchronized (logMutex) {
            logAlarmNoticeHistory(almParam);
        }

        if (MHH.isDebug()) {
            MHH.debug("通知上限判定（カウントアップ）を行います。");
        }
        // 通知上限値判定のためスレッド間排他制御を行う
        synchronized (countMutex) {

            // 表示フラグ判定
            if (isDspOver) {
                // 表示オーバーフラグがONの場合、当該処理を終了する。
                return;
            }

            // 表示件数判定を行う
            if (currentDspCount == alarmNoticeLimit) {
                // 現在表示件数とアラーム通知表示制限値が同じの場合
                // 表示オーバーフラグをONに設定
                isDspOver = true;
                // CWK2-0084MA 追加開始
                AlarmRumblingManager.startAlarm();
                // CWK2-0084MA 追加終了
                // INFOダイアログを表示し、処理終了
                showCenterDialog(MenuIndicatorCL.getInstance(),
                        // CWK2-0084MA 追加開始
                        this,
                        DIALOG_ID_DSP_OFF,
                        // CWK2-0084MA 追加終了
                        FUNCTION_NAME,
                        ClientUtil.SYSTEM_DATE_FORMAT.format(new Date()),
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_INFORMATION,
                        MESSAGE_ID_DSP_OVER,
                        new String [] {Integer.toString(alarmNoticeLimit)});

                return;
            }

            // 表示件数をカウントアップ
            currentDspCount++;

            // アラーム通知画面を開きます
            AlarmNoticeCL frame = new AlarmNoticeCL();
            frame.receiveParameter(newParentFrame, message);
            frame.setVisible(true);

        }

    }

    /**
     * <p>[概 要] アラーム通知画面の終了契機で呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeNotice() {
        if (MHH.isDebug()) {
            MHH.debug("通知上限判定（カウントダウン）を行います。");
        }
        // 通知上限値判定のためスレッド間排他制御を行う
        synchronized (countMutex) {
            // アラーム通知画面の表示件数をカウントダウン
            currentDspCount--;
            // アラーム通知画面の表示件数が０件であれば
            // 表示オーバーフラグをＯＦＦに設定する。
            if (currentDspCount == 0) {
                isDspOver = false;
            }
        }
    }

    /**
     * <p>[概 要] アラーム通知画面より通知履歴表示ボタン押下で呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param newParentFrame 親画面
     */
    public void callAlarmNoticeHistoryFile(AbstractFrame newParentFrame) {
        // 表示用のアラーム通知履歴ファイル作成を行う
        BufferedWriter writer = null;
        BufferedReader reader = null;
        //III-V1-4 対応 追加開始
        FileOutputStream fileOutputStream = null;
        OutputStreamWriter outputStreamWriter = null;
        FileInputStream fileInputStream = null;
        InputStreamReader inputStreamReader = null;
        //III-V1-4 対応 追加終了

        // ファイル書き込みのためスレッド間排他制御を行う
        synchronized (logMutex) {

            try {
                // アラーム通知履歴ファイルフィルタを与えて、ファイルリストを取得する。
                File currentDir = new File(fileDirPath);
                File[] fileList = currentDir.listFiles(new AlarmNoticeHistoryFileFilter());

                // 最新の履歴ファイル取得
                File leastHistoryFile = null;
                for (int i = 0; i < fileList.length; i++) {
                    if (leastHistoryFile == null
                            || leastHistoryFile.getName().compareTo(fileList[i].getName()) < 0) {
                        leastHistoryFile = fileList[i];
                    }
                }

                // テンポラリ履歴ファイルのオープン
                File tempfile = new File(fileDirPath, TEMP_FILE_NAME);
                File currentfile = new File(fileDirPath, CURRENT_FILE_NAME);

                // 新規追加でテンポラリファイルをオープンする。
                //III-V1-4 対応 変更開始
                //writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(tempfile, false), FILE_ENCODE));
                fileOutputStream = new FileOutputStream(tempfile, false);
                outputStreamWriter = new OutputStreamWriter(fileOutputStream, FILE_ENCODE);
                writer = new BufferedWriter(outputStreamWriter);
                //III-V1-4 対応 変更終了

                // １世代前の履歴ファイルが存在すれば書き込む
                if (leastHistoryFile != null) {
                    // 履歴ファイルを読み込む
                    //III-V1-4 対応 変更開始
                    //reader = new BufferedReader(
                    //        new InputStreamReader(new FileInputStream(leastHistoryFile), FILE_ENCODE));
                    fileInputStream = new FileInputStream(leastHistoryFile);
                    inputStreamReader = new InputStreamReader(fileInputStream, FILE_ENCODE);
                    reader = new BufferedReader(inputStreamReader);
                    //III-V1-4 対応 変更終了
                    int c;
                    while ((c = reader.read()) != -1) {
                        // テンポラリファイルに書き込む
                        writer.write(c);
                    }

                    // readerをクローズする
                    reader.close();
                    reader = null;
                    //III-V1-4 対応 追加開始
                    inputStreamReader.close();
                    inputStreamReader = null;
                    fileInputStream.close();
                    fileInputStream = null;
                    //III-V1-4 対応 追加終了
                }
                // カレントファイルを読み込む
                // ファイルが存在しない場合はエラーとする
                //III-V1-4 対応 変更開始
                //reader = new BufferedReader(
                //        new InputStreamReader(new FileInputStream(currentfile), FILE_ENCODE));
                fileInputStream = new FileInputStream(currentfile);
                inputStreamReader = new InputStreamReader(fileInputStream, FILE_ENCODE);
                reader = new BufferedReader(inputStreamReader);
                //III-V1-4 対応 変更終了
                int c;
                while ((c = reader.read()) != -1) {
                    // テンポラリファイルに書き込む
                    writer.write(c);
                }

                // readerをクローズする
                reader.close();
                reader = null;
                //III-V1-4 対応 追加開始
                inputStreamReader.close();
                inputStreamReader = null;
                fileInputStream.close();
                fileInputStream = null;
                //III-V1-4 対応 追加終了

                writer.flush();

            } catch (IOException ioe) {
                // ファイル書き込みエラーダイアログ表示
                BaseDialog.createDialog(newParentFrame,
                        FUNCTION_NAME,
                        ClientUtil.SYSTEM_DATE_FORMAT.format(new Date()),
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        MESSAGE_ID_CREATE_FILE_FAILD).showDialog();
                // INFOログ出力
                InformationLogHelper logHelper = new InformationLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
                logHelper.setMessageId(LOG_ID_CREATE_FILE_FAILD);
                logHelper.writeLog();
                // 処理終了
                return;
            } catch (Exception e) {
                // システムエラーダイアログ
                BaseDialog.createDialog(newParentFrame,
                        FUNCTION_NAME,
                        ClientUtil.SYSTEM_DATE_FORMAT.format(new Date()),
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        MESSAGE_ID_SYSTEM_ERROR).showDialog();
                // システムエラーログ
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
                logHelper.setMessageId(LOG_ID_SYSTEM_ERROR);
                logHelper.setException(e);
                logHelper.writeLog();
                // 処理終了
                return;
            } finally {
                if (writer != null) {
                    try {
                        writer.close();
                        writer = null;
                    } catch (IOException ex) {
                        // リソース開放に失敗
                        WarningLogHelper logHelper = new WarningLogHelper();
                        logHelper.setExecutorName(FUNCTION_NAME);
                        logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
                        logHelper.setMessageId(LOG_ID_RELEASE_ERROR);
                        logHelper.setException(ex);
                        logHelper.writeLog();
                    }
                }
                //III-V1-4 対応 追加開始
                if(outputStreamWriter != null) {
                    try {
                        outputStreamWriter.close();
                        outputStreamWriter = null;
                    } catch (IOException ex) {
                        // リソース開放に失敗
                        WarningLogHelper logHelper = new WarningLogHelper();
                        logHelper.setExecutorName(FUNCTION_NAME);
                        logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
                        logHelper.setMessageId(LOG_ID_RELEASE_ERROR);
                        logHelper.setException(ex);
                        logHelper.writeLog();
                    }
                }
                if(fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                        fileOutputStream = null;
                    } catch (IOException ex) {
                        // リソース開放に失敗
                        WarningLogHelper logHelper = new WarningLogHelper();
                        logHelper.setExecutorName(FUNCTION_NAME);
                        logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
                        logHelper.setMessageId(LOG_ID_RELEASE_ERROR);
                        logHelper.setException(ex);
                        logHelper.writeLog();
                    }
                }
                //III-V1-4 対応 追加終了
                if (reader != null) {
                    try {
                        reader.close();
                        reader = null;
                    } catch (IOException ex) {
                        // リソース開放に失敗
                        WarningLogHelper logHelper = new WarningLogHelper();
                        logHelper.setExecutorName(FUNCTION_NAME);
                        logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
                        logHelper.setMessageId(LOG_ID_RELEASE_ERROR);
                        logHelper.setException(ex);
                        logHelper.writeLog();
                    }
                }
                //III-V1-4 対応 追加開始
                if(inputStreamReader != null) {
                    try {
                        inputStreamReader.close();
                        inputStreamReader = null;
                    } catch (IOException ex) {
                        // リソース開放に失敗
                        WarningLogHelper logHelper = new WarningLogHelper();
                        logHelper.setExecutorName(FUNCTION_NAME);
                        logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
                        logHelper.setMessageId(LOG_ID_RELEASE_ERROR);
                        logHelper.setException(ex);
                        logHelper.writeLog();
                    }
                }
                if(fileInputStream != null) {
                    try {
                        fileInputStream.close();
                        fileInputStream = null;
                    } catch (IOException ex) {
                        // リソース開放に失敗
                        WarningLogHelper logHelper = new WarningLogHelper();
                        logHelper.setExecutorName(FUNCTION_NAME);
                        logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
                        logHelper.setMessageId(LOG_ID_RELEASE_ERROR);
                        logHelper.setException(ex);
                        logHelper.writeLog();
                    }
                }
                //III-V1-4 対応 追加終了
            }

        }

        // テンポラリ履歴ファイルをメモ帳にて呼び出す
        try {
            File tempfile = new File(fileDirPath, TEMP_FILE_NAME);
            String []  execParam = new String[2];
            // notepadを指定
            execParam[0] = EXEC_NOTEPAD_COMMAND;
            // パスは絶対パスを設定
            execParam[1] = tempfile.getCanonicalPath();
            Runtime.getRuntime().exec(execParam);
        } catch (IOException ioe) {
            // メモ帳起動失敗のダイアログ
            BaseDialog.createDialog(newParentFrame,
                    FUNCTION_NAME,
                    ClientUtil.SYSTEM_DATE_FORMAT.format(new Date()),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    MESSAGE_ID_CALL_NOTEPAD_FAILD).showDialog();
            // メモ帳起動失敗のログ
            InformationLogHelper logHelper = new InformationLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
            logHelper.setMessageId(LOG_ID_CALL_NOTEPAD_FAILD);
            logHelper.writeLog();
        } catch (Exception e) {
            // メモ帳起動失敗のダイアログ
            BaseDialog.createDialog(newParentFrame,
                    FUNCTION_NAME,
                    ClientUtil.SYSTEM_DATE_FORMAT.format(new Date()),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    MESSAGE_ID_CALL_NOTEPAD_FAILD).showDialog();
            // メモ帳起動失敗のログ
            InformationLogHelper logHelper = new InformationLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
            logHelper.setMessageId(LOG_ID_CALL_NOTEPAD_FAILD);
            logHelper.writeLog();
        }
    }

    /**
     * <p>[概 要] 配信サーバ経由の情報を画面間パラメータに変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message システムアラーム通知クライアントサーバ間パラメータ
     * @return AlarmNoticeCP アラーム通知画面間パラメータ
     */
    private AlarmNoticeCP convertParameter(AlarmNoticePublishBO message) {

        AlarmNoticeCP cp = new AlarmNoticeCP();
        //対応番号を設定します。
        cp.setTaiouNo(message.getTaiouNo());
        //対応基本ＩＤを設定します。
        cp.setTaiouId(Long.parseLong(message.getTaiouId()));
        //エリアを設定します。
        cp.setSitenNm(message.getSitenNm());
        //県域支店ＣＤを設定します。
        cp.setEigyoCd(message.getEigyoCd());
        //県域を設定します。
        cp.setEigyoNm(message.getEigyoNm());
        //サービスセンタＣＤを設定します。
        cp.setScCd(message.getScCd());
        //サービスセンタを設定します。
        cp.setScNm(message.getScNm());
        //ビルＩＤを設定します。
        cp.setBillId(message.getBillId());
        //ビルを設定します。
        cp.setBillNm(message.getBillNm());
        //ビルランクを設定します。
        cp.setBilRank(message.getBilRank());
        //フロアＣＤを設定します。
        cp.setFloorCd(message.getFloorCd());
        //フロア名称を設定します。
        cp.setFloorNm(message.getFloorNm());
        //設備を設定します。
        cp.setSotiId(message.getSotiId());
        //設備（名称）を設定します。
        cp.setSotiNm(message.getSotiNm());
        //号器を設定します。
        cp.setGoki(Integer.parseInt(message.getGoki()));
        //アラーム番号を設定します。
        cp.setAlmsId(Long.parseLong(message.getAlmsId()));
        //アラーム名称を設定します。
        cp.setAlmNm(message.getAlmNm());
        //通知内容を設定します。
        cp.setTuchiNm(message.getTuchiNm());
        //簡易起動時間を設定します。
        cp.setKnniKidoMdt(message.getKnniKidoMdt());
        //通知時隔を設定します。
        cp.setTuchiIntval(message.getTuchiIntval());
        //通知時間を設定します。
        cp.setTuchiMtm(message.getTuchiMtm());
        //繰り返し有効を設定します。
        cp.setOrikaeFlg(message.getOrikaeFlg());
        //アラーム起動フラグを設定します。
        cp.setAlmKidoFlg(message.getAlmKidoFlg());
        //アラーム種別を設定します。
        cp.setAlmSbt(Integer.parseInt(message.getAlmSbt()));
        //資産管理会社を設定します。
        cp.setSisnkaiNm(message.getSisnkaiNm());
        //ブロック支店CDを設定します。
        cp.setSitenCd(message.getSitenCd());
        //設置フロアCDを設定します。
        cp.setFloorCd(message.getFloorCd());
        //設置フロア名称を設定します。
        cp.setFloorNm(message.getFloorNm());
        //資産管理会社CDを設定します。
        cp.setSisnkaiCd(message.getSisnkaiCd());
        //東西OPC識別を設定します。
        cp.setWeOpcFlg(message.getOpcSbtCd());

        return cp;
    }

    /**
     * <p>[概 要] アラーム通知履歴ファイル編集処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param almParam アラーム通知画面間パラメータ
     */
    private void logAlarmNoticeHistory(AlarmNoticeCP almParam) {

        File currentFile = new File(fileDirPath, CURRENT_FILE_NAME);

        // ---カレントファイルのファイルサイズを判定する。---
        try {
            // ファイルが存在しなければ、処理対象外
            if (currentFile.exists()) {

                if (!currentFile.isFile()) {
                    throw new IOException("指定パスはファイルではありません。：" + currentFile.getPath());
                }

                // ファイルサイズ取得
                long fileSize = currentFile.length();

                // カレントファイルサイズが規定容量を超えた場合
                // 世代管理を行う
                if (fileSize > fileLimit) {
                    if (MHH.isDebug()) {
                        MHH.debug("カレントファイルサイズが規定容量を超えたため、リネームを行います。");
                    }
                    // 世代管理処理
                    // 新ファイル名取得
                    String newFileName = getNewAlarmNoticeHistoryFileName();

                    // ファイルのリネームを行う。
                    // リネームではタイムスタンプは変わらないので、削除対象からははずれない。
                    currentFile.renameTo(new File(fileDirPath, newFileName));

                    // １ヶ月超過の履歴ファイル削除
                    deleteOldAlarmNoticeHistoryFile();
                }

            }

        } catch (IOException ioe) {
            // 世代管理失敗のエラーログ
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
            logHelper.setMessageId(LOG_ID_FILE_RENAME_FAILD);
            logHelper.setException(ioe);
            logHelper.writeLog();
        } catch (Exception ex) {
            // システムエラーログ
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
            logHelper.setMessageId(LOG_ID_SYSTEM_ERROR);
            logHelper.setException(ex);
            logHelper.writeLog();
        }

        // アラーム通知履歴の書き込み用FileWriter
        BufferedWriter writer = null;

        // ---アラーム情報の履歴書き込みを行う。---
        try {
            // 出力ファイルを編集する。
            String alarmNoticeTxt = getAlarmNoticeTxt(almParam);

            // ファイルの最後に履歴追加する。
            writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(currentFile, true), FILE_ENCODE));
            writer.write(alarmNoticeTxt);
            writer.flush();

        } catch (IOException ioe) {
            // 履歴追加失敗のエラーログ
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
            logHelper.setMessageId(LOG_ID_NO_WRITE_PERMISSION);
            logHelper.setException(ioe);
            logHelper.writeLog();
        } catch (Exception ex) {
            // システムエラーログ
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
            logHelper.setMessageId(LOG_ID_SYSTEM_ERROR);
            logHelper.setException(ex);
            logHelper.writeLog();
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                    writer = null;
                } catch (IOException ex) {
                    // リソース開放に失敗
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
                    logHelper.setMessageId(LOG_ID_RELEASE_ERROR);
                    logHelper.setException(ex);
                    logHelper.writeLog();
                }
            }
        }

    }

    /**
     * <p>[概 要] 新ファイル名取得処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return newFileName リネーム先のファイル名
     */
    private String getNewAlarmNoticeHistoryFileName() {

        Calendar now = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");

        // リネーム先のベースとなるファイル名を取得
        String baseName = sdf.format(now.getTime());
        File newFilePath = new File(fileDirPath, baseName + ".txt");

        // ファイル名のINDEX
        int index = 0;

        // すでにファイルが存在すれば
        // ファイルがしなくなるまで、ファイル名のにINDEXを付加する
        while (newFilePath.exists()) {
            newFilePath = new File(fileDirPath, baseName + "_" + index + ".txt");
            index++;
        }

        return newFilePath.getName();
    }


    /**
     * <p>[概 要] １ヶ月超過の履歴ファイル削除処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void deleteOldAlarmNoticeHistoryFile() {

        // アラーム通知履歴ファイルフィルタを与えて、ファイルリストを取得する。
        File currentDir = new File(fileDirPath);
        File[] fileList = currentDir.listFiles(new AlarmNoticeHistoryFileFilter());

        // 現在時刻より１ヶ月前を取得する
        Calendar now = Calendar.getInstance();
        int nowDay = now.get(Calendar.DAY_OF_MONTH);

        // １ヶ月前に設定（2004/03/30 22:50:58.991⇒2004/02/29 22:50:58.991）
        now.add(Calendar.MONTH, -1);
        int lastMonthDay = now.get(Calendar.DAY_OF_MONTH);

        // 日時が変わった場合日付が切り捨てられたとする
        if (nowDay != lastMonthDay) {
            // 切捨てられた場合、時刻はMAX（23:59:59.999）を設定する。
            now.set(Calendar.HOUR_OF_DAY, 23);
            now.set(Calendar.MINUTE, 59);
            now.set(Calendar.SECOND, 59);
            now.set(Calendar.MILLISECOND, 999);
        }

        // １ヶ月前の基準時刻longを取得する。
        long baseTime = now.getTimeInMillis();

        // 基準日時刻以前の最終更新日を持つファイルを削除する。
        if (fileList != null) {

            for (int i = 0; i < fileList.length; i++) {
                if (baseTime >= fileList[i].lastModified()) {
                    // ファイルを削除する。
                    if (!fileList[i].delete()) {
                        // 削除失敗のエラーログ出力
                        ErrorLogHelper logHelper = new ErrorLogHelper();
                        logHelper.setExecutorName(FUNCTION_NAME);
                        logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
                        logHelper.setMessageId(LOG_ID_NO_WRITE_PERMISSION);
                        logHelper.setException(new IOException("file delete error:" + fileList[i].getPath()));
                        logHelper.writeLog();
                        // 処理継続する。
                    }
                }
            }
        }

    }

    /**
     * <p>[概 要] アラーム通知履歴テキスト編集処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param almParam アラーム通知画面間パラメータ
     * @return alarmNoticeTxt アラーム通知履歴テキストデータ
     */
    private String getAlarmNoticeTxt(AlarmNoticeCP almParam) {

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd H:mm:ss");

        StringBuffer strbuff = new StringBuffer();

        //-- 1行目：通知日時
        strbuff.append("　　通知日時：");
        // 現在の端末時刻を設定する。
        Date sysdate = new Date(System.currentTimeMillis());
        strbuff.append(sdf.format(sysdate));
        strbuff.append(LINE_SEPARATOR);

        //-- 2行目：対応番号
        strbuff.append("　　対応番号：");
        strbuff.append(almParam.getTaiouNo());
        strbuff.append(LINE_SEPARATOR);

        //-- 3行目：エリア、県域、サービスセンタ
        strbuff.append("　　　エリア：");
        strbuff.append(StringUtil.rightPadding(almParam.getSitenNm(), HALF_SPECE, 10));
        strbuff.append("　　県域：");
        strbuff.append(StringUtil.rightPadding(almParam.getEigyoNm(), HALF_SPECE, 10));
        strbuff.append("　　サービスセンタ：");
        if (almParam.getScNm() == null || almParam.getScNm().length() == 0) {
            strbuff.append(FULL_HYHPEN);
        } else {
            strbuff.append(almParam.getScNm());
        }
        strbuff.append(LINE_SEPARATOR);

        //-- 4行目：ビル
        strbuff.append("　　　　ビル：");
        if (almParam.getBillNm() == null || almParam.getBillNm().length() == 0) {
            strbuff.append(FULL_HYHPEN);
        } else {
            String billRank = almParam.getBilRank();
            if (billRank == null || "　".equals(billRank)) {
                billRank = "";
            }
            strbuff.append(billRank);
            strbuff.append(almParam.getBillNm());
        }
        strbuff.append(LINE_SEPARATOR);

        //-- 5行目：フロア
        strbuff.append("　　　フロア：");
        if (almParam.getFloorNm() == null || almParam.getFloorNm().length() == 0) {
            strbuff.append(FULL_HYHPEN);
        } else {
            strbuff.append(almParam.getFloorNm());
        }
        strbuff.append(LINE_SEPARATOR);

        //-- 6行目：設備・号器
        strbuff.append("　設備・号器：");
        if (almParam.getSotiNm() == null || almParam.getSotiNm().length() == 0) {
            strbuff.append(FULL_HYHPEN);
        } else {
            strbuff.append(StringUtil.rtrim(almParam.getSotiNm()));
        }
        strbuff.append(HALF_SPECE);
        if (almParam.getGoki() == NullValueConstants.INT_NULL) {
            strbuff.append(HALF_HYPHEN);
        } else {
            strbuff.append(almParam.getGoki());
        }
        strbuff.append(LINE_SEPARATOR);

        //-- 7行目：アラーム名称、アラーム種別
        strbuff.append("アラーム名称：");
        strbuff.append(StringUtil.rightPadding(almParam.getAlmNm(), HALF_SPECE, 30));
        strbuff.append("　　アラーム種別：");
        if (almParam.getAlmSbt() == AlmSbtCdConstants.CD_SYSTEM) {
            strbuff.append("システム");
        } else {
            strbuff.append("端末");
        }
        strbuff.append(LINE_SEPARATOR);

        //-- 8行目：通知内容
        strbuff.append("　　通知内容：");
        strbuff.append(almParam.getTuchiNm());
        strbuff.append(LINE_SEPARATOR);

        //-- 9行目：区切りライン(120)
        strbuff.append("########################################################################################################################");
        strbuff.append(LINE_SEPARATOR);

        return strbuff.toString();
    }

    /**
     * <p>[概 要] ダイアログを表示します。</p>
     * <p>[詳 細] メッセージを取得する際に MessageHandlerUtil クラスを使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame   親フレーム
     * @param newCallBack    結果返却先
     * @param newDialogInfo  ダイアログ情報
     * @param newTitle         タイトル
     * @param newGenDate       発生時刻
     * @param newBtnKind       ボタン種別
     * @param newMessageKind   メッセージ種別
     * @param newMessageId     メッセージID
     * @param newMessageValues メッセージに埋め込む文字列
     */
//  CWK2-0084MA 修正開始
//    private void showCenterDialog(AbstractFrame newParentFrame,
//                                  String newTitle,
//                                  String newGenDate,
//                                  int newBtnKind,
//                                  int newMessageKind,
//                                  String newMessageId,
//                                  String[] newMessageValues) {
    private void showCenterDialog(AbstractFrame newParentFrame,
                        IDialogCallBack newCallBack,
                        Object newDialogInfo,
                        String newTitle,
                        String newGenDate,
                        int newBtnKind,
                        int newMessageKind,
                        String newMessageId,
                        String[] newMessageValues) {
//      CWK2-0084MA 修正終了

// CWK2-0084MA 修正開始
//        BaseDialog baseDialog;
//
//        if (newMessageValues == null) {
//            // ダイアログ出力
//            baseDialog = BaseDialog.createDialog(newParentFrame,
//                    newTitle,
//                    newGenDate,
//                    newBtnKind,
//                    newMessageKind,
//                    newMessageId);
//        } else {
//            // ダイアログ出力
//            baseDialog = BaseDialog.createDialog(newParentFrame,
//                    newTitle,
//                    newGenDate,
//                    newBtnKind,
//                    newMessageKind,
//                    newMessageId,
//                    newMessageValues);
//        }
//
//        baseDialog.setBounds(ClientUtil.getCenterRectangle(
//                baseDialog.getWidth(), baseDialog.getHeight()));
//        baseDialog.showDialog();
        SComCallBackDialog callBackDialog;

        if (newMessageValues == null) {
            // ダイアログ出力
            callBackDialog = SComCallBackDialog.createDialog(newParentFrame,
                    newCallBack,
                    newDialogInfo,
                    newTitle,
                    newGenDate,
                    newBtnKind,
                    newMessageKind,
                    newMessageId);
        } else {
            // ダイアログ出力
            callBackDialog = SComCallBackDialog.createDialog(newParentFrame,
                    newCallBack,
                    newDialogInfo,
                    newTitle,
                    newGenDate,
                    newBtnKind,
                    newMessageKind,
                    newMessageId,
                    newMessageValues);
        }

        callBackDialog.setBounds(ClientUtil.getCenterRectangle(
                callBackDialog.getWidth(), callBackDialog.getHeight()));
        callBackDialog.showDialog();
//      CWK2-0084MA 修正終了

    }

    /**
     * <p>[概 要] ダイアログからのコールバックメッセージを受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/08/03 CWK2-0084MA 追加。</p>
     * @param answer ボタン押下結果
     * @param dialogInfo ダイアログ情報
     */
    public void receiveDialogAnswer(int answer, Object dialogInfo) {

        // 表示抑止のダイアログからの戻り
        if (DIALOG_ID_DSP_OFF.equals(dialogInfo)) {
            // アラームの停止を呼び出す。
            AlarmRumblingManager.stopAlarm();
        }
    }

    /**
     * <p>[概 要] アラーム通知履歴ファイルフィルタ。</p>
     * <p>[詳 細] アラーム通知履歴ファイルリストを取得します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private final class AlarmNoticeHistoryFileFilter implements FileFilter {

        /**
         * <p>[概 要] 指定された抽象パス名がアラーム通知履歴ファイル名であるかどうかを判定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newPathname ファイルパス
         * @return 判定結果
         */
        public boolean accept(File newPathname) {

            // 該当パスはファイルである。
            if (newPathname.exists() && newPathname.isFile()) {
                // 該当ファイルはテンポラリファイル、カレントファイルではない。
                if (!CURRENT_FILE_NAME.equals(newPathname.getName().toLowerCase())) {
                    if (!TEMP_FILE_NAME.equals(newPathname.getName().toLowerCase())) {
                        // パターン定義（"\\d{14}.*txt"）されたファイルである。
                        if (filePattern.matcher(newPathname.getName()).matches()) {
                            return true;
                        }
                    }
                }
            }

            return false;
        }

    }

}

/*
 * $Log: AlarmNoticeHistoryManage.java,v $
 * Revision 1.2  2017/06/20 04:33:11  h-koike
 * III-V1-4 APポーティング：コーディング完了
 *
 */
