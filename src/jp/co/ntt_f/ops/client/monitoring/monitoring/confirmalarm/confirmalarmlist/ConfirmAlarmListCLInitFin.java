package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmlist;

import java.util.Hashtable;

import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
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
 * <p>[履 歴] 2007/01/01 v2_2-02 新規。
 *            2007/03/12 CW22-0163SI 変更。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/01 方 頴慧 初版
 * @author 2007/03/12 方 頴慧 CW22-0163SI 変更
 */
public final class ConfirmAlarmListCLInitFin implements IRaspberryInitializer, IRaspberryFinalizer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmListCLInitFin.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能名です。
     */
    public static final String FUNCTION_NAME = "警報確認一覧表示InitFin";
    // CW22-0163SI 追加開始
    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(ConfirmAlarmListCLInitFin.class);
    // CW22-0163SI 追加終了
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ConfirmAlarmListCLInitFin() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 引数の Hashtable に初期設定値を格納しています。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {


        // 警報確認一覧を起動
        ConfirmAlarmListCL alarmList = ConfirmAlarmListCL.getInstance();

        alarmList.setVisible(false);
        //alarmList.displayConfirmAlarmListCL();

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 何もしません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {

        //警報確認一覧を起動
        ConfirmAlarmListCL alarmList = ConfirmAlarmListCL.getInstance();
        if (alarmList.isVisible()) {
            ClientUtil.setKeepRectangle(alarmList.getFunctionId(), alarmList.getBounds());
            // CW22-0163SI 追加開始
            if (MHH.isDebug()) {
                MHH.debug("警報確認一覧終了処理");
                MHH.debug("画面位置とサイズ：機能ID[" + alarmList.getFunctionId() + "],位置とサイズ[" + alarmList.getBounds() + "]");
            }
            // CW22-0163SI 追加終了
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
 * $Log: ConfirmAlarmListCLInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 * Revision 1.6  2007/03/12 10:10:32  y-nakajima
 * SI 修正(CW22-0163SI)
 *
 * Revision 1.5  2007/03/12 09:17:34  y-nakajima
 * SI 修正(CW22-0163SI)
 *
 *
 */