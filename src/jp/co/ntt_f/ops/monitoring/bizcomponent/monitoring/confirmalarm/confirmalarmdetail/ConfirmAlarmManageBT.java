package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.confirmalarm.confirmalarmdetail;

// 2021/01/27 III-V2-2-1736 削除開始
// import java.util.ArrayList;
// import java.util.List;
// 2021/01/27 III-V2-2-1736 削除終了

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
// 2021/01/27 III-V2-2-1736 削除行
// import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
// 2021/01/27 III-V2-2-1736 削除開始
// import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
// import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmNoticeBO;
// import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmNoticeDetailBO;
// import jp.co.ntt_f.ops.message.eis.node.ConfirmAlarmMonitoringSVNoticeBO;
// import jp.co.ntt_f.ops.message.eis.node.group.ConfirmAlarmDetailGroup;
// import jp.co.ntt_f.ops.message.eis.node.group.ConfirmAlarmDetailGroupList;
// import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.publishcomm.MsgSendReqPublishingBC;
// 2021/01/27 III-V2-2-1736 削除終了
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.publishcomm.MsgSendStartPublishingBC;
// 2021/01/27 III-V2-2-1736 削除開始
// import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
// import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageKeyConstants;
// import jp.co.nttcom.parts.io.MessageHandlingHelper;
// 2021/01/27 III-V2-2-1736 削除終了

/**
 * <p>[概 要] 警報確認管理処理制御ビジネストランザクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2021/01/27 III-V2-2-1736 修正</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ
 * @author 陳 ろ III-V2-2-1736 修正
 */
public final class ConfirmAlarmManageBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報確認管理機能";

    // 2021/01/27 III-V2-2-1736 削除開始
    // /**
    //  * メッセージ出力変数です。
    //  */
    // private static final MessageHandlingHelper MHH =
    //         MessageHandlerUtil.getMessageHandlingHelper(ConfirmAlarmManageBT.class);
    // 2021/01/27 III-V2-2-1736 削除終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ConfirmAlarmManageBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param context コンテキスト
     */
    public ConfirmAlarmManageBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[詳 細] データベース接続の取得とビジネスコンポーネントの実行を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2021/01/27 III-V2-2-1736 修正</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // 開始ログを出力します。
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId("LZ00106");
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();

        // 2021/01/27 III-V2-2-1736 削除開始
        // // 受信した警報消込通知電文です。
        // ConfirmAlarmMonitoringSVNoticeBO recvMsg =
        //         (ConfirmAlarmMonitoringSVNoticeBO) context
        //                 .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        // 
        // if (MHH.isDebug()) {
        //     MHH.debug("警報消込通知電文_詰め替え前【" + recvMsg.toString() + "】");
        // }
        // 2021/01/27 III-V2-2-1736 削除終了

        IBusinessComponent bc = null;
        try {
            // 配信SVに警報消込通知電文の送信依頼を行います。
            // 2021/01/27 III-V2-2-1736 修正開始
            // requestMsgSend(recvMsg, context);
            bc = new ConfirmAlarmManageBC(context);
            bc.action();
            // 2021/01/27 III-V2-2-1736 修正終了

            // サーバ間通信機能（監視対配信）電文送信開始処理を実行します。
            bc = new MsgSendStartPublishingBC(context);
            bc.action();

        } catch (BusinessComponentException bcEx) {
            throw bcEx;
        } catch (EscapeBusinessComponentException escEx) {
            throw escEx;
        } finally {
            // 終了ログを出力します。
            infoLogHelper.setExecutorName(FUNCTION_NAME);
            infoLogHelper.setMessageId("LZ00107");
            infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
            infoLogHelper.writeLog();
        }
    }

    /**
     * <p>[概 要] 警報消込通知電文を生成し、配信SVに送信依頼を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2021/01/27 III-V2-2-1736 削除</p>
     * @param recvMsg 警報消込通知電文
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    // private void requestMsgSend(ConfirmAlarmMonitoringSVNoticeBO recvMsg,
    //         BusinessComponentContext context)
    //         throws BusinessComponentException, EscapeBusinessComponentException {
    // 
    //     ConfirmAlarmNoticeBO bo = new ConfirmAlarmNoticeBO();
    //     // 電文共通ヘッダの設定
    //     bo.setOpcSbtCd(recvMsg.getOpcSbtCd().getValue()); // 東西ＯＰＣ識別ＣＤ
    //     bo.setUserId(recvMsg.getUserId()); // ユーザーＩＤ
    //     bo.setPersonalUserId(recvMsg.getPersonalUserId().getValue()); // 個人ユーザーＩＤ
    //     bo.setPersonalUserName(recvMsg.getPersonalUserName().getValue()); // 個人氏名
    //     bo.setCompanyNm(recvMsg.getCompanyNm().getValue()); // 会社
    //     bo.setBusyoNm(recvMsg.getBusyoNm().getValue()); // 部署
    //     bo.setSenderFunctionId(FunctionConstants.CONFIRM_ALARM_MANAGE_ID); // 送信元機能ＩＤ
    //     bo.setSenderFunctionName(FunctionConstants.CONFIRM_ALARM_MANAGE_NM); // 送信元機能名
    // 
    //     // 電文種別の設定
    //     bo.setMessageKind(MessageKindConstants.CONFIRM_ALARM_NOTICE);
    //     // ビルIDの設定
    //     bo.setBillId(recvMsg.getBillId().getValue());
    //     // 確認決定日時の設定
    //     bo.setKakuninDate(recvMsg.getKakuninDate().toString());
    //     // 警報数の設定
    //     bo.setKeihoCnt(recvMsg.getKeihoCnt().getValue());
    // 
    //     // 繰り返し部の設定
    //     List detailList = new ArrayList();
    //     ConfirmAlarmDetailGroupList groupList = recvMsg.getGroupList();
    //     for (int i = 0; i < groupList.size(); i++) {
    //         ConfirmAlarmDetailGroup group = (ConfirmAlarmDetailGroup) groupList.get(i);
    //         ConfirmAlarmNoticeDetailBO detailBo = new ConfirmAlarmNoticeDetailBO();
    //         // 警報ID
    //         detailBo.setAlarmID(group.getAlarmId().getValue());
    //         // 発生警報ID（警報キャッシュ更新時に使用）
    //         detailBo.setGenId(group.getGenId().getValue());
    //         // 発生/復旧フラグ
    //         detailBo.setGenRestFlg(group.getHeHuFlg().getValue());
    //         // 警報種別名称
    //         detailBo.setAlarmKindNM(group.getKeihouSbtNm().getValue());
    //         // 監視装置名称
    //         detailBo.setSotiId(group.getSotiId().getValue());
    //         detailList.add(detailBo);
    //     }
    // 
    //     bo.setDetailList(detailList);
    //     context.put(SendMessageKeyConstants.PUBLISHING_SEND_MSG_KEY, bo);
    // 
    //     if (MHH.isDebug()) {
    //         MHH.debug("警報消込通知電文_詰め替え後【" + bo.toString() + "】");
    //     }
    // 
    //     // サーバ間通信機能の電文送信依頼処理です。
    //     IBusinessComponent bc = new MsgSendReqPublishingBC(context);
    //     bc.action();
    // }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log$
 */
