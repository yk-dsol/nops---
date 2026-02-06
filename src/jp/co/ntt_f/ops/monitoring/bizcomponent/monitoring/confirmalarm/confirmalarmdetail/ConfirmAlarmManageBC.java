package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.confirmalarm.confirmalarmdetail;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmNoticeBO;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmNoticeDetailBO;
import jp.co.ntt_f.ops.message.eis.node.ConfirmAlarmMonitoringSVNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.group.ConfirmAlarmDetailGroup;
import jp.co.ntt_f.ops.message.eis.node.group.ConfirmAlarmDetailGroupList;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.publishcomm.MsgSendReqPublishingBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageKeyConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報確認管理処理を表現するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2021/01/27 III-V2-2-1736 新規作成</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ III-V2-2-1736 新規作成
 */
public class ConfirmAlarmManageBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報確認管理処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(ConfirmAlarmManageBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public ConfirmAlarmManageBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 警報消込通知電文を生成し、配信SVに送信依頼を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        // 受信した警報消込通知電文です。
        ConfirmAlarmMonitoringSVNoticeBO recvMsg = (ConfirmAlarmMonitoringSVNoticeBO) context
                .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("警報消込通知電文_詰め替え前【" + recvMsg.toString() + "】");
        }

        ConfirmAlarmNoticeBO bo = new ConfirmAlarmNoticeBO();
        // 電文共通ヘッダの設定
        bo.setOpcSbtCd(recvMsg.getOpcSbtCd().getValue()); // 東西ＯＰＣ識別ＣＤ
        bo.setUserId(recvMsg.getUserId()); // ユーザーＩＤ
        bo.setPersonalUserId(recvMsg.getPersonalUserId().getValue()); // 個人ユーザーＩＤ
        bo.setPersonalUserName(recvMsg.getPersonalUserName().getValue()); // 個人氏名
        bo.setCompanyNm(recvMsg.getCompanyNm().getValue()); // 会社
        bo.setBusyoNm(recvMsg.getBusyoNm().getValue()); // 部署
        bo.setSenderFunctionId(FunctionConstants.CONFIRM_ALARM_MANAGE_ID); // 送信元機能ＩＤ
        bo.setSenderFunctionName(FunctionConstants.CONFIRM_ALARM_MANAGE_NM); // 送信元機能名

        // 電文種別の設定
        bo.setMessageKind(MessageKindConstants.CONFIRM_ALARM_NOTICE);
        // ビルIDの設定
        bo.setBillId(recvMsg.getBillId().getValue());
        // 確認決定日時の設定
        bo.setKakuninDate(recvMsg.getKakuninDate().toString());
        // 警報数の設定
        bo.setKeihoCnt(recvMsg.getKeihoCnt().getValue());

        // 繰り返し部の設定
        List detailList = new ArrayList();
        ConfirmAlarmDetailGroupList groupList = recvMsg.getGroupList();
        for (int i = 0; i < groupList.size(); i++) {
            ConfirmAlarmDetailGroup group = (ConfirmAlarmDetailGroup) groupList.get(i);
            ConfirmAlarmNoticeDetailBO detailBo = new ConfirmAlarmNoticeDetailBO();
            // 警報ID
            detailBo.setAlarmID(group.getAlarmId().getValue());
            // 発生警報ID（警報キャッシュ更新時に使用）
            detailBo.setGenId(group.getGenId().getValue());
            // 発生/復旧フラグ
            detailBo.setGenRestFlg(group.getHeHuFlg().getValue());
            // 警報種別名称
            detailBo.setAlarmKindNM(group.getKeihouSbtNm().getValue());
            // 監視装置名称
            detailBo.setSotiId(group.getSotiId().getValue());
            detailList.add(detailBo);
        }

        bo.setDetailList(detailList);
        context.put(SendMessageKeyConstants.PUBLISHING_SEND_MSG_KEY, bo);

        if (MHH.isDebug()) {
            MHH.debug("警報消込通知電文_詰め替え後【" + bo.toString() + "】");
        }

        // サーバ間通信機能の電文送信依頼処理です。
        IBusinessComponent bc = new MsgSendReqPublishingBC(context);
        bc.action();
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
 * $Log$
 */
