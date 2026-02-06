package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractEisMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderIpAddress;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.node.CheckInfoExtrEndBO;
import jp.co.ntt_f.ops.message.eis.node.CheckInfoExtrEndNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.TestCheckInfoGetCompBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 診断情報送信処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/29 CWK2-0013 MA 対応</p>
 * <p>[履 歴] 2006/09/20 CWK2-0100 FC2 対応</p>
 * <p>[履 歴] 2007/01/17 v2_2-22 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉 初版
 * @author 2006/08/29 野崎 啓史 CWK2-0013 MA 故障対応
 * @author 2006/09/20 野崎 啓史 CWK2-0100 FC2 故障対応
 * @author 2007/01/17 野崎 啓史 v2_2-22 変更
 */
public final class CheckInfoSendBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoSendBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CheckInfoSendBC.class);

    /**
     * 実行機能名（処理名）：診断情報送信処理
     */
    private static final String FUNCTION_NAME = "診断情報送信処理";

    /**
     * 通信異常（接続異常）のメッセージＩＤです。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CheckInfoSendBC() {

        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public CheckInfoSendBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        String userId;
        AbstractEisMessage req = (AbstractEisMessage)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (req != null) {
            userId = req.getUserId();
        } else {
            userId = ((ITimeoutMessage)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY)).getUserId();
        }

        CheckInfoCollectLogUtil.writeStartLog(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 診断情報送信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 診断情報送信処理に失敗した場合
     * @throws EscapeBusinessComponentException 診断情報送信処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 診断情報採取終了情報電文取得
        CheckInfoExtrEndBO[] checkInfoExtrEndBO = (CheckInfoExtrEndBO[]) context
                        .get(CheckInfoExtrEndBO.MESSAGE_ID.toString());

        // 試験診断情報取得完了電文取得
        TestCheckInfoGetCompBO[] testCheckInfoGetCompBO = (TestCheckInfoGetCompBO[]) context
                        .get(TestCheckInfoGetCompBO.MESSAGE_ID.toString());

        // 診断情報採取終了通知電文取得
        //v2_2-22 変更開始
        //CheckInfoExtrEndNoticeBO[] checkInfoExtrEndNoticeBO = (CheckInfoExtrEndNoticeBO[]) context
        //                .get(CheckInfoExtrEndNoticeBO.MESSAGE_ID.toString());
        CheckInfoExtrEndNoticeBO checkInfoExtrEndNoticeBO = (CheckInfoExtrEndNoticeBO) context
                        .get(CheckInfoExtrEndNoticeBO.MESSAGE_ID.toString());
        //v2_2-22 変更終了

        //v2_2-22 削除終了
        //// DI完了通知(診断グループID)通知電文取得
        //CheckInfoHitorySetBO[] checkInfoHitorySetBO = (CheckInfoHitorySetBO[]) context
        //                .get(CheckInfoHitorySetBO.MESSAGE_ID.toString());
        //v2_2-22 削除終了

        try {

            if (checkInfoExtrEndBO != null) {

                // 業務サーバへ電文を送信
                for (int i = 0; i < checkInfoExtrEndBO.length; i++) {
                    if (MHH.isDebug()) {
                        MHH.debug("診断情報採取終了情報電文：" + checkInfoExtrEndBO[i]);
                    }
                    sendToOperationServer(checkInfoExtrEndBO[i]);
                }

            }

            if (testCheckInfoGetCompBO != null) {

                for (int i = 0; i < testCheckInfoGetCompBO.length; i++) {
                    if (MHH.isDebug()) {
                        MHH.debug("試験診断情報取得完了電文：" + testCheckInfoGetCompBO[i]);
                    }
                    // 業務サーバへ電文を送信
                    sendToOperationServer(testCheckInfoGetCompBO[i]);
                }
             }

        } catch (ComwareEisConnectionException connEx) {

            // 送信異常
            writeErrorLog(null, ERR_COMMUNICATION, new String[]
                {"通信サーバ～業務サーバ"}, connEx);
        }

        if (checkInfoExtrEndNoticeBO != null) {

            //v2_2-22 追加開始
            // MURE/IMRE の IP アドレスを取得
            String mureIpAddress = checkInfoExtrEndNoticeBO.getSenderIpAddress().toString();
            // MUREのIPアドレスを取得したので、送信元IPアドレスはクリアします
            checkInfoExtrEndNoticeBO.setSenderIpAddress(SenderIpAddress.NULL);
            if (MHH.isDebug()) {
                MHH.debug("送信先：" + mureIpAddress);
                MHH.debug("診断情報採取終了通知電文：" + checkInfoExtrEndNoticeBO);
            }

            // 監視サーバへ電文を送信
            sendToMonitoringServer(mureIpAddress, checkInfoExtrEndNoticeBO);
            //v2_2-22 追加終了

            //v2_2-22 削除開始
            //for (int i = 0; i < checkInfoExtrEndNoticeBO.length; i++) {

            //    if (checkInfoExtrEndNoticeBO[i] == null || checkInfoHitorySetBO[i] == null) {
            //        MHH.debug("診断情報採取終了通知電文：" + checkInfoExtrEndNoticeBO[i]);
            //        MHH.debug("DI完了通知(診断グループID)通知電文：" + checkInfoHitorySetBO[i]);
            //        MHH.debug("電文未設定の為、送信しません。");
            //        continue;
            //    }

            //    // MURE/IMRE の IP アドレスを取得
            //    String mureIpAddress = checkInfoExtrEndNoticeBO[i].getSenderIpAddress().toString();

            //    // MUREのIPアドレスを取得したので、送信元IPアドレスはクリアします
            //    checkInfoExtrEndNoticeBO[i].setSenderIpAddress(SenderIpAddress.NULL);
            //    checkInfoHitorySetBO[i].setSenderIpAddress(SenderIpAddress.NULL);

            //    if (MHH.isDebug()) {
            //        MHH.debug("送信先：" + mureIpAddress);
            //        MHH.debug("診断情報採取終了通知電文：" + checkInfoExtrEndNoticeBO[i]);
            //        MHH.debug("DI完了通知(診断グループID)通知電文：" + checkInfoHitorySetBO[i]);
            //    }

            //    // 監視サーバへ電文を送信
            //    sendToMonitoringServer(mureIpAddress, checkInfoExtrEndNoticeBO[i]);
            //    // 監視サーバ(対応機能)へ電文を送信
            //    sendToMonitoringServer(mureIpAddress, checkInfoHitorySetBO[i]);
            //}
            //v2_2-22 削除終了
        }
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        String userId;
        AbstractEisMessage req = (AbstractEisMessage)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (req != null) {
            userId = req.getUserId();
        } else {
            userId = ((ITimeoutMessage)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY)).getUserId();
        }

        CheckInfoCollectLogUtil.writeEndLog(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;

    }
}

/*
 * $Log: CheckInfoSendBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
