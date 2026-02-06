package jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator;

import java.util.Hashtable;

import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
// CWK2-0022S後 追加行
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
// CWK2-0022S後 追加開始
import jp.co.ntt_f.ops.client.support.common.ComJacob;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0022S後 追加終了
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;


/**
 * <p>[概 要] メニューインジゲータの初期処理及び終了処理を定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/10 CWK2-0002SP  対応。
 *            2006/12/13 CWK2-0022S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 * @author 2006/04/10 西村 正英 CWK2-0002SP  対応
 * @author 2006/12/13 梶村 健太 CWK2-0022S後 対応
 */
public final class MenuIndicatorCLInitFin implements IRaspberryInitializer, IRaspberryFinalizer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MenuIndicatorCLInitFin.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    // CWK2-0022S後 追加開始
    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MenuIndicatorCLInitFin.class);
    // CWK2-0022S後 追加終了

    /**
     * 機能名です。
     */
    public static final String FUNCTION_NAME = "メニューインジケータInitFin";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MenuIndicatorCLInitFin() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 引数の Hashtable に初期設定値を格納しています。
     * ・</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {


        // 実行プログラムID
        final String programID = "VBControl.clsStayKeyGetControl";
        // 実行メソッド名
        final String methodName = "StayKeyGetStartControl_Main";

        try {
            jp.co.ntt_f.ops.client.support.common.ComJacob.call(programID, methodName, null);

        } catch (Exception ex) {
            setErrorLog("LZ00119", ex);
        }
        // メニューインジケータを起動
        MenuIndicatorCL menu = MenuIndicatorCL.getInstance();
        // CWK2-0002SP 修正開始
//        menu.setInitializeProcess();
        menu.setInitializeProcess(args);
        // CWK2-0002SP 修正終了
        menu.setVisible(true);
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 何もしません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {
        // CWK2-0002SP 追加開始
        // リソース管理を終了
        ResourceMonitor.getInstance().terminate();
        // CWK2-0002SP 追加終了

        // CWK2-0022S後 追加開始
        // 警報契機の鳴動（外部／内部）終了処理
        this.callF11Control();
        // アラーム契機の鳴動終了処理
        this.callAlarmStopControl();
        // システムエラー契機の鳴動終了処理
        this.callRmtStopControl();
        // CWK2-0022S後 追加終了

        // 実行プログラムID
        final String programID = "VBControl.clsStayKeyGetControl";
        // 実行メソッド名
        final String methodName = "StayKeyGetEndControl_Main";

        try {
            jp.co.ntt_f.ops.client.support.common.ComJacob.call(programID, methodName, null);

        } catch (Exception ex) {
            setErrorLog("LZ00119", ex);
        }
    }

    /**
     * <p>[概 要] 警報契機の鳴動（外部／内部）終了処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0022 S後 対応により追加
     */
    private void callF11Control() {
        String[] result = null;
        try {

            TelegramSendStatus.getTimer().cancel();
            result = ComJacob.call("VBControl.clsF11Control", "fncPatliteStop_Main", null);
        } catch (Exception ex) {

            // 処理異常ログを出力
            setErrorLog("LI01002", ex);
        }
        if (MHH.isDebug() && result != null) {

            MHH.debug("警報契機の鳴動（外部／内部）終了処理");
            if (result != null && result[0] != null) {
                MHH.debug("処理結果【 " + result[0].toString() + "】");
            }
        }
    }

    /**
     * <p>[概 要] アラーム契機の鳴動終了処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0022 S後 対応により追加
     */
    private void callAlarmStopControl() {
        String[] result = null;
        try {

            result = ComJacob.call("AlarmControl.clsAlarmStopControl", "fncAlarmStopControl_Main", null);
        } catch (Exception ex) {

            // 処理異常ログを出力
            setErrorLog("LI01002", ex);
        }
        if (MHH.isDebug() && result != null) {

            MHH.debug("アラーム契機の鳴動終了処理");
            if (result != null && result[0] != null) {
                MHH.debug("処理結果【 " + result[0].toString() + "】");
            }
        }
    }

    /**
     * <p>[概 要] システムエラー契機の鳴動終了処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0022 S後 対応により追加
     */
    private void callRmtStopControl() {
        String[] result = null;
        try {

            result = ComJacob.call("RmtControl.clsRmtStopControl", "fncRmtStopControl_Main", null);
        } catch (Exception ex) {

            // 処理異常ログを出力
            setErrorLog("LI01002", ex);
        }
        if (MHH.isDebug() && result != null) {

            MHH.debug("システムエラー契機の鳴動終了処理");
            if (result != null && result[0] != null) {
                MHH.debug("処理結果【 " + result[0].toString() + "】");
            }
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
        // ログ出力ヘルパーオブジェクト
        ErrorLogHelper logHelper = new ErrorLogHelper();

        // 必須出力部
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
        logHelper.setMessageId(errId);

        // エラー出力原因例外
        if (ex != null) {
            logHelper.setException(ex);
        }

        // ログ出力
        logHelper.writeLog();
    }
}


/*
 * $Log: MenuIndicatorCLInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */