package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.message.eis.node.MureCommTrblNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.SnmpCommTrblNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.ntt_f.ops.message.eis.node.items.XferunitId;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.mediationcomm.MsgSendReqMediationBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] サーバ間通信機能送信処理（監視・対通信）クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/09/06 CWK2-0037PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 * @author 2006/09/06 広瀬 直之 CWK2-0037PT3
 */
public final class ServerCommFuncSendCommBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ServerCommFuncSendCommBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "サーバ間通信機能送信処理（監視・対通信）";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(ServerCommFuncSendCommBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ServerCommFuncSendCommBC(BusinessComponentContext context) {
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

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 警報情報電文の取得します。
        AbstractEditAlarmInfoGroup editAlarmInfoGroup
            = (AbstractEditAlarmInfoGroup)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY);

        // 警報情報電文の取得します。
        AbstractAlarmInfoGroup alarmInfoGroup = editAlarmInfoGroup.getAlarmInfoGroup();

        // 編集用警報情報電文の取得
        EditMsgAlarmInfoBO editMsgAlarmInfoBO
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

        OpcSbtCd opcSbtCd = opcSbtCd = new OpcSbtCd(editMsgAlarmInfoBO.getOpcSbtCd());

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "受信電文" + editAlarmInfoGroup);
        }

        int hanteiHeHuFlg = editAlarmInfoGroup.getHanteiHeHuFlg();

        HeHuFlg heHuFlg = HeHuFlg.NULL;
        // CWK2-0037PT3 修正開始
        // 電文の警報詳細識別CDがＭＵＲＥ・ＩＭＲＥ通信異常の場合
        if (alarmInfoGroup.getKeihoSistCd().isMureCommTrbl()) {
            heHuFlg = alarmInfoGroup.getHeHuFlg();
        // 発生
        //if (hanteiHeHuFlg == HeHuFlgConstants.GENERATING) {
        } else if (hanteiHeHuFlg == HeHuFlgConstants.GENERATING) {
        // CWK2-0037PT3 修正終了
            heHuFlg = HeHuFlg.GEN;
        // 復旧
        } else if (hanteiHeHuFlg == HeHuFlgConstants.RESTORATION) {
            heHuFlg = HeHuFlg.REST;
        // 以外は、処理しない
        } else {
            if (MHH.isDebug()) {
                // CWK2-0037PT3 修正開始
                //MHH.debug("判定後発生・復旧フラグが発生または復旧ではない為、処理を行いません");
                MHH.debug("ＭＵＲＥ・ＩＭＲＥ通信異常ではない。且つ判定後発生・復旧フラグが発生または復旧ではない為、処理を行いません");
                // CWK2-0037PT3 修正終了
            }
        }
        // 判定後発生・復旧フラグが発生または復旧でなければ処理しない
        if (!heHuFlg.isNull()) {

            // 警報識別詳細ＣＤを取得
            KeihoSistCd keihoSistCd = alarmInfoGroup.getKeihoSistCd();

            // 警報識別詳細ＣＤがＳＮＭＰ装置通信異常の場合
            if (keihoSistCd.isSnmpCommTrbl()) {

                // ＳＮＭＰ通信異常通知電文を作成
                SnmpCommTrblNoticeBO snmpCommTrblNoticeBO = new SnmpCommTrblNoticeBO();

                // ＳＮＭＰ通信異常通知電文ヘッダーの設定
                snmpCommTrblNoticeBO.setOpcSbtCd(opcSbtCd);
                snmpCommTrblNoticeBO.setSenderFunctionId(
                        new SenderFunctionId(FunctionConstants.COMM_TRBL_MANAGE_ID));
                snmpCommTrblNoticeBO.setSenderFunctionName(
                        new SenderFunctionName(FunctionConstants.COMM_TRBL_MANAGE_NM));

                // ＳＮＭＰ通信異常通知電文の設定
                snmpCommTrblNoticeBO.setSotiId(alarmInfoGroup.getSotiId());
                snmpCommTrblNoticeBO.setHeHuFlg(heHuFlg);

                if (MHH.isDebug()) {
                    MHH.debug("ＳＮＭＰ通信異常通知電文:" + snmpCommTrblNoticeBO);
                }

                // サーバ間通信機能（監視・対通信）に電文送信を依頼
                context.put(SendMessageKeyConstants.MEDIATION_SEND_MSG_KEY, snmpCommTrblNoticeBO);
                IBusinessComponent bc = new MsgSendReqMediationBC(context);
                bc.action();

            } else {

                // ＭＵＲＥ通信異常通知電文を作成
                MureCommTrblNoticeBO mureCommTrblNoticeBO = new MureCommTrblNoticeBO();

                // ＭＵＲＥ通信異常通知電文ヘッダーの設定
                mureCommTrblNoticeBO.setOpcSbtCd(opcSbtCd);
                mureCommTrblNoticeBO.setSenderFunctionId(
                        new SenderFunctionId(FunctionConstants.COMM_TRBL_MANAGE_ID));
                mureCommTrblNoticeBO.setSenderFunctionName(
                        new SenderFunctionName(FunctionConstants.COMM_TRBL_MANAGE_NM));

                // ＭＵＲＥ通信異常通知電文の装置ＩＤの設定
                String sotiId = alarmInfoGroup.getSotiId().getValue();

                switch (keihoSistCd.getValue()) {

                    case KeihoSistCdConstants.MURE_COMM_ERROR:
                        // ＭＵＲＥ通信異常の場合
                        mureCommTrblNoticeBO.setCenterDivId(new CenterDivId(sotiId));
                        break;
                    case KeihoSistCdConstants.RE_COMM_ERROR:
                        // ＲＥ通信異常の場合
                        mureCommTrblNoticeBO.setXferId(new XferId(sotiId));
                        break;
                    case KeihoSistCdConstants.FU_COMM_ERROR:
                        // ＦＵ通信異常の場合
                        mureCommTrblNoticeBO.setXferunitId(new XferunitId(sotiId));
                        break;
                    case KeihoSistCdConstants.SLU_COMM_ERROR:
                        // ＳＬＵ通信異常の場合
                        mureCommTrblNoticeBO.setXferunitId(new XferunitId(sotiId));
                        break;
                    case KeihoSistCdConstants.MLU_COMM_ERROR:
                        // ＭＬＵ通信異常の場合
                        // ＲＥＵ通信異常の場合
                        if (alarmInfoGroup.getTikitansiSbtCd().isREUTrbl()
                                || alarmInfoGroup.getMsgKind().isEquipCommEndNotice()) {
                            mureCommTrblNoticeBO.setSotiId(new SotiId(sotiId));
                        } else {
                            mureCommTrblNoticeBO.setXferunitId(new XferunitId(sotiId));
                        }
                        break;
                    case KeihoSistCdConstants.SOTI_COMM_ERROR:
                        // 装置通信異常の場合
                        mureCommTrblNoticeBO.setSotiId(new SotiId(sotiId));
                        break;
                    case KeihoSistCdConstants.BIZ_RGLT:
                        // 業務規制の場合
                        mureCommTrblNoticeBO.setXferId(new XferId(sotiId));
                        break;
                    default:
                        // 不正な電文種別の場合は電文の妥当性エラー
                        writeMsgValidLog();
                        throw new EscapeBusinessComponentException();
                }

                // 発生復旧フラグの設定
                mureCommTrblNoticeBO.setHeHuFlg(heHuFlg);
                // 警報識別詳細ＣＤの設定
                mureCommTrblNoticeBO.setKeihoSistCd(keihoSistCd);

                if (MHH.isDebug()) {
                    MHH.debug("ＭＵＲＥ通信異常通知電文:" + mureCommTrblNoticeBO);
                }

                // サーバ間通信機能（監視・対通信）に電文送信を依頼
                context.put(SendMessageKeyConstants.MEDIATION_SEND_MSG_KEY, mureCommTrblNoticeBO);
                IBusinessComponent bc = new MsgSendReqMediationBC(context);
                bc.action();
            }
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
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
 * $Log: ServerCommFuncSendCommBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
