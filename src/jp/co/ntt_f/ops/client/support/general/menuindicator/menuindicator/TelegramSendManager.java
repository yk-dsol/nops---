package jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator;

// CWK2-0072SI4 追加行
import java.lang.reflect.InvocationTargetException;
import java.util.TimerTask;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
// CWK2-0135PT2 削除開始
//// CWK2-0072SI4 追加行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
// CWK2-0135PT2 削除終了
// CWK2-0072SI4 追加行
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.ComUtilException;
// CWK2-0072SI4 追加行
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// CWK2-0135PT2 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
// CWK2-0072SI4 追加行
import jp.co.ntt_f.ops.client.support.common.ComJacob;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 電文通信制御処理を定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/01 CWK2-0072SI4 対応。
 *            2006/07/12 CWK2-0135PT2 対応。
 *            2007/07/19 故障管理ID:0000305 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 葛西 孝史
 * @author 2006/05/01 西村 正英 CWK2-0072SI4 対応
 * @author 2006/07/12 西村 正英 CWK2-0135PT2 対応
 * @author 2007/07/19 方 頴慧 故障管理ID:0000305 対応
 */
public final class TelegramSendManager extends Thread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TelegramSendManager.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TelegramSendManager.class);

    /**
     * iniファイルからの情報取得に失敗した場合のエラーメッセージです。
     */
    private static final String MESSAGE_INIFILE_ERROR = "LI01003";

    /**
     * パトランプ鳴動失敗のエラーメッセージです。
     */
    private static final String MESSAGE_PATLITE_ERROR = "LI01004";

    /**
     * Comコンポーネントが例外を返したときに出力されるメッセージＩＤです。
     */
    private static final String MESSAGE_JACOB_ERROR = "LZ00119";

    // CWK2-0072SI4 追加開始
    /**
     * パトランプ及びブザーの制御に失敗した場合に出力するメッセージ ID です。
     */
    private static final String ID_PATLITE_CONTROL_ERROR = "CI01017";

    /**
     * エラーダイアログです。
     */
    // CWK2-0135PT2 修正開始
//    private BaseDialog errorDialog;
    private MonitoringDialog errorDialog;
    // CWK2-0135PT2 修正終了
    // CWK2-0072SI4 追加終了

    // CWK2-0072SI4 削除開始
//    /**
//     * VBプログラム戻り値trueの値。
//     */
//    private String vbReturnTrue = "-1";
//
//    /**
//     * VBプログラム戻り値falseの値。
//     */
//    private String vbReturnFalse = "0";
    // CWK2-0072SI4 削除終了

    /**
     * 保持する電文配列です。
     */
    private String[] work = null;

    // **************** VBプログラム定義 ******************
    /**
     * iniファイル情報処理のプログラムIDです。
     */
    final String vbIniFileID = "VBControl.clsIniFileControl";

    /**
     * iniファイル情報取得処理のメソッド名です。
     * Public Function fncGetIni_Main(strSection As String, strKeyNm As String) As String
     */
    final String vbIniFileGetMethod = "fncGetIni_Main";

    /**
     * ランプ・ブザー鳴動処理のプログラムIDです。
     */
    final String vbPatliteCtrlID = "VBControl.clsPatliteControl";

    /**
     * ランプ・ブザー鳴動処理のメソッド名です。
     * Public Function fncPatliteControl_Main(bytPatOrder As Byte) As Boolean
     */
    final String vbPatliteCtrlMethod = "fncPatliteControl_Main";

    /**
     * ランプ・ブザー停止処理のプログラムIDです。
     */
    final String vbPatliteStopID = "VBControl.clsPatliteStopControl";

    /**
     * ランプ・ブザー停止処理のメソッド名です。
     * Public Function prcPatliteStopControl_Main(bytPatOrder As Byte) As Boolean
     */
    final String vbPatliteStopMethod = "prcPatliteStopControl_Main";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TelegramSendManager() {
    }

    /**
     * <p>[概 要] 送信処理を実行します。</p>
     * <p>[詳 細] 電文送信中の場合、何もしません。
     *            電文送信中でない場合、電文格納エリアがnullでない限り
     *            新しい電文を送信しつづけます。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void run() {
        // 電文送信中の場合
        if (TelegramSendStatus.getInstance().getFlg()) {
            // 何もしない
            return;
        } else {
            // 電文送信処理

            // 送信処理開始
            TelegramSendStatus.getInstance().setFlg(true);

            while (true) {
                // 最新の電文情報を取得する
                work = TelegramBuffer.getInstance().getValue();

                if (work == null) {
                    // 新しい電文が書き込まれていなかったら終了する。
                    if (MHH.isDebug()) {
                        MHH.debug("送信電文なし。パトランプ駆動処理を終了します。");
                    }
                    break;
                } else {
                    // ActiveXへ処理を送信する
                    if (MHH.isDebug()) {
                        MHH.debug("送信電文あり。パトランプ駆動処理を開始します。");
                    }
                    executeSend();
                }
            }
            // 送信処理終了
            TelegramSendStatus.getInstance().setFlg(false);
        }
    }

    /**
     * <p>[概 要] 電文送信を実行します。</p>
     * <p>[詳 細] 電文送信処理を実行しパトランプを鳴動させます。
     *            また、iniファイル内のタイマーによる停止が設定されていた場合、
     *            停止のためのタイマータスクを実行します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void executeSend() {

        try {
            // VB実行結果格納変数
            String[] retcode = new String[1];
            String[] paramPatlight = work;
            final String notConnected = "2";
            final String updTimer     = "3";
            final String nonTimer     = "4";

            // パトランプ命令送信
            // CWK2-0072SI4 修正開始
//            retcode = jp.co.ntt_f.ops.client.support.common.ComJacob.call(
//                        vbPatliteCtrlID, vbPatliteCtrlMethod, paramPatlight);
            // CWK2-0135PT2 修正開始
//            retcode = ComJacob.call(vbPatliteCtrlID, vbPatliteCtrlMethod, paramPatlight);
            // ランプ・ブザーの制御処理をプライベートロック
            synchronized (TelegramSendStatus.getPatliteControlLock()) {

                retcode = ComJacob.call(vbPatliteCtrlID, vbPatliteCtrlMethod, paramPatlight);
            }
            // CWK2-0135PT2 修正終了
            // CWK2-0072SI4 修正終了
            // 実行確認処理
            if (retcode[0].equals(notConnected)) {
                // 実行失敗
                if (MHH.isDebug()) {
                    MHH.debug(" パトランプ命令コネクション接続失敗 ");
                }

                // CWK2-0072SI4 追加開始
                // エラーダイアログが既に存在し、表示中の場合
                if (errorDialog != null && errorDialog.isVisible()) {
                    errorDialog.closeDialog();
                }

                // エラーダイアログを生成
                // CWK2-0135PT2 修正開始
//                errorDialog = BaseDialog.createDialog(MenuIndicatorCL.getInstance(),
//                                                      MenuIndicatorCL.getInstance().getTitle(),
//                                                      null,
//                                                      DialogConstants.BUTTON_KIND_OK,
//                                                      DialogConstants.MESSAGE_KIND_ERROR,
//                                                      ID_PATLITE_CONTROL_ERROR);
                errorDialog = MonitoringDialog.createDialog(MenuIndicatorCL.getInstance(),
                                                            MenuIndicatorCL.getInstance().getTitle(),
                                                            null,
                                                            DialogConstants.BUTTON_KIND_OK,
                                                            DialogConstants.MESSAGE_KIND_ERROR,
                                                            ID_PATLITE_CONTROL_ERROR);
                // CWK2-0135PT2 修正終了
                // エラーダイアログを画面の中央に移動
                errorDialog.setBounds(ClientUtil.getCenterRectangle(errorDialog.getWidth(), errorDialog.getHeight()));

                try {
                    // AWTイベントディスパッチスレッドで非同期的に実行
                    SwingUtilities.invokeAndWait(new Runnable() {
                        public void run() {
                            // エラーダイアログを表示
                            errorDialog.showDialog();
                        }
                    });
                } catch (InterruptedException e) {

                    // 対応する必要はありません
                } catch (InvocationTargetException e) {

                    // 対応する必要はありません
                }

                // ワークエリアの値を更新し、電文送信制御を別スレッドで起動
                TelegramBuffer.getInstance().putValue(paramPatlight);
                // CWK2-0072SI4 追加終了
            } else if (retcode[0].equals(updTimer)) {
                // 実行成功
                if (MHH.isDebug()) {
                    MHH.debug(" パトランプ命令接続成功タイマ更新あり ");
                }
                // タイマの更新
                updateTimer(paramPatlight);

            } else if (retcode[0].equals(nonTimer))  {
                // 実行成功
                if (MHH.isDebug()) {
                    MHH.debug(" パトランプ命令接続成功タイマ更新なし ");
                }
            }
        } catch (ComUtilException e) {
            setErrorLog(MESSAGE_JACOB_ERROR,
                        new String[]{e.getVbErrorNumber(), e.getMessage()},
                        e);

        } catch (Exception e) {
            setErrorLog(MESSAGE_PATLITE_ERROR, e);
        }
    }

    /**
     * <p>[概 要] タイマによるパトランプ停止タスクを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 電文
     */
    private void updateTimer(final String[] param) {
        // ブザー処理
        // ブザー命令実行
        try {
            final int miriTime = 1000;

            String[] intervalParam = new String[2];
            long alarmDelay = 0;

            // iniファイルよりパトランプの端子番号を取得する
            // セクション名："BUZZERTIME" キー名："BUZZERTIME"
            intervalParam[0] = "BUZZERTIME";
            // キー
            intervalParam[1] = "BUZZERTIME";

            // CWK2-0072SI4 修正開始
//            String[] getAlarmDelayStr = jp.co.ntt_f.ops.client.support.common.ComJacob.call(
//                    vbIniFileID, vbIniFileGetMethod, intervalParam);
            String[] getAlarmDelayStr = ComJacob.call(vbIniFileID, vbIniFileGetMethod, intervalParam);
            // CWK2-0072SI4 修正終了
            try {
                // ブザー再生時間を数値化
                alarmDelay = Integer.parseInt(getAlarmDelayStr[0]) * miriTime;

                if (MHH.isDebug()) {
                    MHH.debug(alarmDelay + "ミリ秒後に停止命令を出します。");
                }

                // 停止命令を設定
                TelegramSendStatus.setStopMessage(param);

                // アラーム再生時間後に停止処理作動。
                TelegramSendStatus.getTimer().schedule(new TimerTask() {
                    public void run() {
                        setTimer();
                    }
                    private void setTimer() {

                        try {
                            // CWK2-0072SI4 修正開始
//                            String[] retcode = jp.co.ntt_f.ops.client.support.common.ComJacob
//                                .call(vbPatliteStopID, vbPatliteStopMethod, TelegramSendStatus.getStopMessage());
                            // CWK2-0135PT2 修正開始
//                            String[] retcode = ComJacob.call(vbPatliteStopID,
//                                                             vbPatliteStopMethod,
//                                                             TelegramSendStatus.getStopMessage());
                            String[] retcode;

                            // ランプ・ブザーの制御処理をプライベートロック
                            synchronized (TelegramSendStatus.getPatliteControlLock()) {

                                retcode = ComJacob.call(vbPatliteStopID,
                                                        vbPatliteStopMethod,
                                                        TelegramSendStatus.getStopMessage());
                            }
                            // CWK2-0135PT2 修正終了
                            // CWK2-0072SI4 修正終了

                            // 停止命令をクリアします
                            TelegramSendStatus.clearStopMessage();

                            // 実行成功
                            if (MHH.isDebug()) {
                                //故障管理ID:0000305 修正開始
                                //MHH.debug(" 実行成功 戻り値 = " + retcode[0].toString());
                                MHH.debug(" 停止処理実行成功 ");
                                //故障管理ID:0000305 修正終了
                            }
                        } catch (ComUtilException e) {
                            setErrorLog(MESSAGE_JACOB_ERROR,
                                    new String[]{e.getVbErrorNumber(), e.getMessage()},
                                    e);

                        } catch (Exception e) {
                            setErrorLog(MESSAGE_PATLITE_ERROR, e);
                        }
                    }
                }, alarmDelay);

            } catch (NumberFormatException e) {
                if (MHH.isDebug()) {
                    MHH.debug("タイマー値の数値変換に失敗しました。iniファイルの[BUZZERTIME]を確認してください。");
                }
                throw e;
            }

        } catch (ComUtilException e) {
            setErrorLog(MESSAGE_JACOB_ERROR,
                    new String[]{e.getVbErrorNumber(), e.getMessage()},
                    e);

        } catch (Exception e) {
            setErrorLog(MESSAGE_INIFILE_ERROR, e);
        }
    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] ERRログを出します。</p>
     * <p>[備 考] 処理にエラーが起きた時間を出します。</p>
     * @param errId エラーログに出力するID
     * @param ex 例外
     */
    private void setErrorLog(String errId, Exception ex) {
        // 埋め込み文字列なしでログを出力
        setErrorLog(errId, null, ex);
    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] ERRログを出します。</p>
     * <p>[備 考] 処理にエラーが起きた時間を出します。</p>
     * @param errId エラーログに出力するID
     * @param paddingMessagge 埋め込み文字列
     * @param ex 例外
     */
    private void setErrorLog(String errId, String[] paddingMessagge, Exception ex) {
        // ログ出力
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(MenuIndicatorCL.FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(errId);
        logHelper.setMessageValues(paddingMessagge);
        logHelper.setException(ex);
        logHelper.writeLog();
    }
}

/*
 * $Log: TelegramSendManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
