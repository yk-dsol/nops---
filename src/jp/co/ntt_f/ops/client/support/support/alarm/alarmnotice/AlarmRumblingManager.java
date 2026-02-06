package jp.co.ntt_f.ops.client.support.support.alarm.alarmnotice;

// CWK2-0084MA 削除行
//import java.util.Timer;
//CWK2-0084MA 削除行
//import java.util.TimerTask;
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
 * <p>[履 歴] 2006/08/03 CWK2-0084MA 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/08/03 藤本 勇人 CWK2-0084MA 対応
 */
final class AlarmRumblingManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmRumblingManager.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AlarmRumblingManager.class);

    /**
     * アラーム再生失敗の場合のダイアログメッセージIDです。
     */
    private static final String ALARMCTRL_ERROR_DIALOGID = "CF45002";

    /**
     * アラーム再生失敗の場合のログメッセージIDです。
     */
    private static final String ALARMCTRL_ERROR_LOGID = "LF45001";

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
    // CWK2-0084MA 修正開始
    //private static final String[] ALARM_TIME = {"BUZZERTIME", "BUZZERTIME"};
    private static final String[] ALARM_TIME = {"BUZZERTIME", "ALARMBUZZERTIME"};
    // CWK2-0084MA 修正終了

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
//  CWK2-0084MA 修正開始
    //private static final String VB_INIFILE_ID = "VBControl.clsIniFileControl";
    private static final String VB_INIFILE_ID = "AlarmControl.clsAlarmIniFileControl";
//  CWK2-0084MA 修正終了

    /**
     * iniファイル情報取得処理のメソッド名です。
     */
    private static final String VB_INIFILE_METHOD = "fncGetIni_Main";

    /**
     * アラーム鳴動処理のプログラムIDです。
     */
//  CWK2-0084MA 修正開始
//    private static final String VB_ALARM_CTRL_ID = "VBControl.clsAlarmControl";
    private static final String VB_ALARM_CTRL_ID = "AlarmControl.clsAlarmControl";
//  CWK2-0084MA 修正終了

    /**
     * アラーム鳴動処理のメソッド名です。
     */
    private static final String VB_ALARM_CTRL_METHOD = "fncAlarmControl_Main";

    /**
     * アラーム停止処理のプログラムIDです。
     */
//  CWK2-0084MA 修正開始
//    private static final String VB_ALARM_STOP_ID = "VBControl.clsAlarmStopControl";
    private static final String VB_ALARM_STOP_ID = "AlarmControl.clsAlarmStopControl";
//  CWK2-0084MA 修正終了

    /**
     * アラーム停止処理のメソッド名です。
     */
    private static final String VB_ALARM_STOP_METHOD = "fncAlarmStopControl_Main";

//  CWK2-0084MA 削除開始
//    /**
//     * 現在のタイマーです。
//     */
//    private static Timer timer = null;
//  CWK2-0084MA 削除終了

    /**
     * アラームモードです。
     */
    private static String alarmMode = null;

    /**
     * 鳴動時間です。
     */
    private static int rumblingTime = 0;

    /**
     * 管理画面数(現在表示されている画面数)です。
     */
    private static int screenCount = 0;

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
    private static AlarmRumblingManager instance = null;

    // CWK2-0084MA 追加開始
    /**
     * アラーム鳴動の排他制御用オブジェクト
     */
    private static final Object alarmMutex = new Object();
    // CWK2-0084MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private AlarmRumblingManager() {
    }


    /**
     * <p>[概 要] アラーム再生処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    // CWK2-0084MA 修正開始
//    private static synchronized void startAlarm() {
    public static synchronized void startAlarm() {
    // CWK2-0084MA 修正終了

        // CWK2-0084MA 削除開始
        //if (!alarmRumblingFlg) {
        // CWK2-0084MA 削除終了
        try {
            // CWK2-0084MA 修正開始
            synchronized (alarmMutex) {
            // CWK2-0084MA 修正終了
                // アラーム再生処理
                ComJacob.call(VB_ALARM_CTRL_ID, VB_ALARM_CTRL_METHOD, null);

                alarmRumblingFlg = true;
            // CWK2-0084MA 修正開始
            }
            // CWK2-0084MA 修正終了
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
        // CWK2-0084MA 削除開始
        //}
        // CWK2-0084MA 削除終了
    }


    /**
     * <p>[概 要] アラーム停止処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    // CWK2-0084MA 修正開始
//    private static synchronized void stopAlarm() {
    public static synchronized void stopAlarm() {
    // CWK2-0084MA 修正修正

        if (alarmRumblingFlg) {
            try {
                // CWK2-0084MA 修正開始
                synchronized (alarmMutex) {
                // CWK2-0084MA 修正終了
                    // アラーム停止処理
                    ComJacob.call(VB_ALARM_STOP_ID, VB_ALARM_STOP_METHOD, null);

                    alarmRumblingFlg = false;
                // CWK2-0084MA 修正開始
                }
                // CWK2-0084MA 修正終了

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


// CWK2-0084MA 削除開始
//    /**
//     * <p>[概 要] 現在のタイマーを返します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 現在のタイマー
//     */
//    private static synchronized Timer getTimer() {
//
//        if (timer == null) {
//            timer = new Timer();
//        } else {
//            timer.cancel();
//            timer = new Timer();
//        }
//        return timer;
//    }
//  CWK2-0084MA 削除終了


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

        // 管理画面数の加算
        screenCount++;
        if (MHH.isDebug()) {
            MHH.debug("管理画面数 [" + screenCount + "]");
        }
        if (instance == null) {

            parentFrame = newParentFrame;

            instance = new AlarmRumblingManager();

            try {
                String[] callBack = new String[1];

                // アラームモードの取得
                // CWK2-0084MA 修正開始
                synchronized (alarmMutex) {
                // CWK2-0084MA 修正終了
                    callBack =  ComJacob.call(VB_INIFILE_ID, VB_INIFILE_METHOD, ALARM_MODE);
                // CWK2-0084MA 修正開始
                }
                // CWK2-0084MA 修正終了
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
                // CWK2-0084MA 修正開始
                synchronized (alarmMutex) {
                // CWK2-0084MA 修正終了
                    callBack = ComJacob.call(VB_INIFILE_ID, VB_INIFILE_METHOD, ALARM_TIME);
                // CWK2-0084MA 修正開始
                }
                // CWK2-0084MA 修正終了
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

// CWK2-0084MA 修正開始
//        if (ALARMMODE_OFF.equals(alarmMode)) {
//            // モードOFF
//            // アラームの停止 → 鳴動
//            stopAlarm();
//            startAlarm();
//
//        } else if (ALARMMODE_ON.equals(alarmMode)) {
//            // モードON(定間隔鳴動)
//            // アラームの停止 → 鳴動
//            stopAlarm();
//            startAlarm();
//
//            // アラーム鳴動時間後に停止処理を起動
//            getTimer().schedule(new TimerTask() {
//                public void run() {
//                    setTimer();
//                }
//                private void setTimer() {
//                    // アラームの停止
//                    stopAlarm();
//                }
//            }, rumblingTime);
//        }
        startAlarm();
// CWK2-0084MA 修正終了
    }


    /**
     * <p>[概 要] 管理対象画面からの終了通知を受取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public static synchronized void closeNotice() {

        // 管理画面数の減算
        screenCount--;
        if (MHH.isDebug()) {
            MHH.debug("管理画面数 [" + screenCount + "]");
        }
//      CWK2-0084MA 追加開始
        // アラームの停止
        stopAlarm();
//      CWK2-0084MA 追加終了

        if (screenCount <= 0) {
            // インスタンスの初期化
            instance = null;
            dialog = null;
//          CWK2-0084MA 削除開始
//            // アラームの停止
//            stopAlarm();
//          CWK2-0084MA 削除終了
        }
    }
}

/*
 * $Log: AlarmRumblingManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
