package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo;

import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.util.ComUtilException;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.common.ComJacob;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラーム鳴動を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/19 v3_2-35 </p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/19 方 頴慧 初版
 */
final class NoticeInfoRumblingManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoRumblingManager.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(NoticeInfoRumblingManager.class);

    /**
     * アラーム再生失敗の場合のダイアログメッセージIDです。
     */
    private static final String ALARMCTRL_ERROR_DIALOGID = "CM08001";

    /**
     * アラーム再生失敗の場合のログメッセージIDです。
     */
    private static final String ALARMCTRL_ERROR_LOGID = "LM10001";

    /**
     * ミリ秒の定数定義です。
     */
    private static final int MIRI_TIME = 1000;

    /**
     * アラームモード(iniファイル情報)の定数定義です。
     */
    private static final String[] ALARM_MODE = {"BUZZERMODE", "MODE"};

    /**
     * アラーム鳴動時間(iniファイル情報)の定数定義です。
     */

    private static final String[] ALARM_TIME = {"BUZZERTIME", "ALARMBUZZERTIME"};

    /**
     * アラームモード「OFF」の定数定義です。
     */
    private static final String ALARMMODE_OFF = "0";

    /**
     * アラームモード「ON」の定数定義です。
     */
    private static final String ALARMMODE_ON = "1";

    /**
     * iniファイル情報取得処理のプログラムIDです。
     */

    private static final String VB_INIFILE_ID = "AlarmControl.clsAlarmIniFileControl";

    /**
     * iniファイル情報取得処理のメソッド名です。
     */
    private static final String VB_INIFILE_METHOD = "fncGetIni_Main";

    /**
     * アラーム鳴動処理のプログラムIDです。
     */
    private static final String VB_ALARM_CTRL_ID = "AlarmControl.clsAlarmControl";

    /**
     * アラーム鳴動処理のメソッド名です。
     */
    private static final String VB_ALARM_CTRL_METHOD = "fncAlarmControl_Main";

    /**
     * アラーム停止処理のプログラムIDです。
     */
    private static final String VB_ALARM_STOP_ID = "AlarmControl.clsAlarmStopControl";

    /**
     * アラーム停止処理のメソッド名です。
     */
    private static final String VB_ALARM_STOP_METHOD = "fncAlarmStopControl_Main";

    /**
     * アラームモードです。
     */
    private static String alarmMode = null;

    /**
     * 鳴動時間です。
     */
    private static int rumblingTime = 0;

    /**
     * アラーム鳴動フラグです。
     */
    private static boolean alarmRumblingFlg = false;

    /**
     * 親画面(アラーム通知画面)です。
     */
    private static AbstractFrame parentFrame = null;

    /**
     * エラーダイアログです。
     */
    private static BaseDialog dialog = null;

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static NoticeInfoRumblingManager instance = null;

    /**
     * アラーム鳴動の排他制御用オブジェクト
     */
    private static final Object alarmMutex = new Object();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private NoticeInfoRumblingManager() {
    }


    /**
     * <p>[概 要] アラーム再生処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public static synchronized void startAlarm() {

        try {

            synchronized (alarmMutex) {

                // アラーム再生処理
                ComJacob.call(VB_ALARM_CTRL_ID, VB_ALARM_CTRL_METHOD, null);

                alarmRumblingFlg = true;

            }

        } catch (ComUtilException e) {
            if (MHH.isDebug()) {
                MHH.debug("アラームの再生に失敗しました。");
            }

            if (dialog == null) {
                // エラーダイアログ
                setErrorDialog(ALARMCTRL_ERROR_DIALOGID);
            }

            // エラーログ
            setErrorLog(ALARMCTRL_ERROR_LOGID, e);

            // アラームの停止
            stopAlarm();
        }
    }


    /**
     * <p>[概 要] アラーム停止処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */

    public static synchronized void stopAlarm() {


        if (alarmRumblingFlg) {
            try {

                synchronized (alarmMutex) {

                    // アラーム停止処理
                    ComJacob.call(VB_ALARM_STOP_ID, VB_ALARM_STOP_METHOD, null);

                    alarmRumblingFlg = false;

                }


            } catch (ComUtilException e) {
                if (MHH.isDebug()) {
                    MHH.debug("アラームの停止に失敗しました。");
                }

                if (dialog == null) {
                    // エラーダイアログ
                    setErrorDialog(ALARMCTRL_ERROR_DIALOGID);
                }

                // エラーログ
                setErrorLog(ALARMCTRL_ERROR_LOGID, e);
            }
        }
    }


    /**
     * <p>[概 要] エラーダイアログログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     */
    private static synchronized void setErrorDialog(String messageId) {

        dialog = BaseDialog.createDialog(null,
                                         parentFrame.getTitle(),
                                         null,
                                         DialogConstants.BUTTON_KIND_OK,
                                         DialogConstants.MESSAGE_KIND_WARNING,
                                         messageId);
        dialog.showDialog();

        parentFrame.setEnabled(true);
    }


    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param e 例外
     */
    private static synchronized void setErrorLog(String messageId, Exception e) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(parentFrame.getTitle());
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setException(e);
        logHelper.writeLog();
    }


    /**
     * <p>[概 要] 管理対象画面からの初期通知を受取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親画面(アラーム通知画面)
     */
    public static synchronized void initNotice(AbstractFrame newParentFrame) {

        if (instance == null) {

            parentFrame = newParentFrame;

            instance = new NoticeInfoRumblingManager();

            try {
                String[] callBack = new String[1];

                // アラームモードの取得
                synchronized (alarmMutex) {

                    callBack =  ComJacob.call(VB_INIFILE_ID, VB_INIFILE_METHOD, ALARM_MODE);

                }

                alarmMode = callBack[0];
                if (alarmMode == null
                        || !(alarmMode.equals(ALARMMODE_OFF) || alarmMode.equals(ALARMMODE_ON))) {
                    // 「iniファイルから取得不可」 or 「"0", "1" 以外の値」
                    if (MHH.isDebug()) {
                        MHH.debug("アラームモードの取得に失敗しました。");
                    }

                    if (dialog == null) {
                        // エラーダイアログ
                        setErrorDialog(ALARMCTRL_ERROR_DIALOGID);
                    }

                    // エラーログ
                    setErrorLog(ALARMCTRL_ERROR_LOGID, null);
                }

                // アラーム鳴動時間の取得

                synchronized (alarmMutex) {

                    callBack = ComJacob.call(VB_INIFILE_ID, VB_INIFILE_METHOD, ALARM_TIME);

                }

                rumblingTime = Integer.parseInt(callBack[0]) * MIRI_TIME;

            } catch (NumberFormatException e) {
                if (MHH.isDebug()) {
                    MHH.debug("タイマー鳴動時間の数値化に失敗しました。");
                }

                if (dialog == null) {
                    // エラーダイアログ
                    setErrorDialog(ALARMCTRL_ERROR_DIALOGID);
                }

                // エラーログ
                setErrorLog(ALARMCTRL_ERROR_LOGID, e);
            } catch (ComUtilException e) {
                if (MHH.isDebug()) {
                    MHH.debug("iniファイルからの情報取得に失敗しました。");
                }

                if (dialog == null) {
                    // エラーダイアログ
                    setErrorDialog(ALARMCTRL_ERROR_DIALOGID);
                }

                // エラーログ
                setErrorLog(ALARMCTRL_ERROR_LOGID, e);
            }
        }
    }


    /**
     * <p>[概 要] アラーム鳴動処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public static synchronized void rumblingAlarm() {

        startAlarm();

    }


    /**
     * <p>[概 要] 管理対象画面からの終了通知を受取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public static synchronized void closeNotice() {

        // アラームの停止
        stopAlarm();


    }
}

/*
 * $Log: NoticeInfoRumblingManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
