package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzeentry;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
// CWK2-0065MA 削除開始
//import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
//import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
//import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
// CWK2-0065MA 削除終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
// CWK2-0065MA 削除開始
//import jp.co.ntt_f.ops.message.eis.node.MureCommTrblNoticeBO;
//import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
// CWK2-0065MA 削除終了
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect.RegulationStateUpdateBC;
// CWK2-0065MA 削除開始
//import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.mediationcomm.MsgSendReqMediationBC;
// CWK2-0065MA 削除終了
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
// CWK2-0065MA 削除開始
//import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
// CWK2-0065MA 削除終了
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
// CWK2-0065MA 削除開始
//import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageKeyConstants;
//import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
// CWK2-0065MA 削除終了
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 業務規制通知処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/08/03 CWK2-0065 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 * @author 2006/08/03 野崎 啓史 CWK2-0065 MA 対応。
 */
public final class RgltNoticeBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RgltNoticeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "業務規制通知処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(RgltNoticeBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RgltNoticeBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 編集用警報情報を取得
        AbstractEditAlarmInfoGroup editAlarmInfoGroup
            = (AbstractEditAlarmInfoGroup)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY);

        IBusinessComponent bc;

        // 警報の判定後発生復旧チェックが発生または復旧の場合
        if (editAlarmInfoGroup.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING
            || editAlarmInfoGroup.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {

            // データ反映機能に処理を依頼
            bc = new RegulationStateUpdateBC(context);
            bc.action();

// CWK2-0065MA 削除開始
//            // 警報情報を取得
//            AbstractAlarmInfoGroup alarmInfoGroup = editAlarmInfoGroup.getAlarmInfoGroup();
//
//            // 編集用警報情報電文の取得
//            EditMsgAlarmInfoBO editMsgAlarmInfoBO
//                = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
//
//            // ＭＵＲＥ通信異常通知電文を作成
//            MureCommTrblNoticeBO mureCommTrblNoticeBO = new MureCommTrblNoticeBO();
//
//            // ＭＵＲＥ通信異常通知電文の電文共通ヘッダを設定
//            mureCommTrblNoticeBO.setOpcSbtCd(new OpcSbtCd(editMsgAlarmInfoBO.getOpcSbtCd()));
//            mureCommTrblNoticeBO.setSenderFunctionId(
//                    new SenderFunctionId(FunctionConstants.ALARM_ANALYZE_ENTRY_ID));
//            mureCommTrblNoticeBO.setSenderFunctionName(
//                    new SenderFunctionName(FunctionConstants.ALARM_ANALYZE_ENTRY_NM));
//
//            // ＭＵＲＥ通信異常通知電文の個別部を設定
//            mureCommTrblNoticeBO.setXferId(alarmInfoGroup.getXferId());
//            mureCommTrblNoticeBO.setKeihoSistCd(alarmInfoGroup.getKeihoSistCd());
//            mureCommTrblNoticeBO.setHeHuFlg(alarmInfoGroup.getHeHuFlg());
//
//            if (MHH.isDebug()) {
//                MHH.debug("業務規制通知:" + mureCommTrblNoticeBO);
//            }
//
//            // サーバ間通信機能（監視・対通信）に電文送信を依頼
//            context.put(SendMessageKeyConstants.MEDIATION_SEND_MSG_KEY, mureCommTrblNoticeBO);
//            bc = new MsgSendReqMediationBC(context);
//            bc.action();
// CWK2-0065MA 削除終了

        }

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
 * $Log: RgltNoticeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
