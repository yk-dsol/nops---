package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.node.DiAlarmNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.group.DiAlarmNoticeGroup;
import jp.co.ntt_f.ops.message.eis.node.group.DiAlarmNoticeGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.mediationcomm.MsgSendReqMediationBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ユニット通信異常 診断情報要求通知処理クラスです。</p>
 * <p>[詳 細] ユニット通信異常復旧時の場合、
 *            通信サーバにＤＩ発生警報通知電文を送信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
public class UnitCheckInfoReqNoticeBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UnitCheckInfoReqNoticeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ユニット通信異常 診断情報要求通知処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(UnitCheckInfoReqNoticeBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public UnitCheckInfoReqNoticeBC(BusinessComponentContext context) {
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

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 編集用警報情報電文の取得
        EditMsgAlarmInfoBO editMsgAlarmInfoBO
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        // 警報一覧を取得
        EditAlarmInfoList editAlarmInfoList = editMsgAlarmInfoBO.getEditAlarmInfoList();

        // ＤＩ発生警報通知電文を作成
        DiAlarmNoticeBO diAlarmNoticeBO = new DiAlarmNoticeBO();
        DiAlarmNoticeGroupList diAlarmNoticeGroupList = diAlarmNoticeBO.getGroupList();

        try {
            for (int i = 0; i < editAlarmInfoList.size(); i++) {
                // 編集用警報情報を取得
                AbstractEditAlarmInfoGroup editAlarmInfoGroup = editAlarmInfoList.get(i);
                // 警報情報を取得
                AbstractAlarmInfoGroup alarmInfoGroup = editAlarmInfoGroup.getAlarmInfoGroup();

                if (!alarmInfoGroup.getKeihodtSbt().isChg()) {
                    continue;
                }

                if (alarmInfoGroup.getHeHuFlg().isRest()
                       || alarmInfoGroup.getHeHuFlg().isNull()) {

                    UnitCheckTargetAlarmGetDAO targetAlarmGetDAO = new UnitCheckTargetAlarmGetDAO(null);
                    List lstSoti = (List)targetAlarmGetDAO.select(conn, alarmInfoGroup);

                    for (int j = 0; j < lstSoti.size(); j++) {
                        // 診断要求項目データを取得します。
                        CheckInfoItemDataBO checkInfoItemDataBO = (CheckInfoItemDataBO)lstSoti.get(j);

                        // ＤＩ発生警報通知電文繰り返し部を作成
                        DiAlarmNoticeGroup diAlarmNoticeGroup = new DiAlarmNoticeGroup();
                        diAlarmNoticeGroup.setSotiId(checkInfoItemDataBO.getSotiId());
                        diAlarmNoticeGroup.setKeihouSbtCd(checkInfoItemDataBO.getKeihouSbtCd());
                        diAlarmNoticeGroup.setHeHuFlg(new HeHuFlg((byte)HeHuFlgConstants.GENERATING));

                        // 取得した診断要求項目データの時計情報を"YYYYMMDDHHMMSS"形式で格納します。
                        SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
                        format.setLenient(false);
                        Date getDate
                            = format.parse(format.format(checkInfoItemDataBO.getClockInfo()), new ParsePosition(0));
                        Timestamp getClockInfo = new Timestamp(getDate.getTime());
                        diAlarmNoticeGroup.setClockInfo(new ClockInfo(getClockInfo));

                        diAlarmNoticeGroupList.add(diAlarmNoticeGroup);
                    }
                }
            }

            if (diAlarmNoticeGroupList.size() > 0) {
                // ＤＩ発生警報通知電文の電文共通ヘッダを設定
                diAlarmNoticeBO.setOpcSbtCd(new OpcSbtCd(editMsgAlarmInfoBO.getOpcSbtCd()));
                diAlarmNoticeBO.setSenderFunctionId(
                        new SenderFunctionId(FunctionConstants.COMM_TRBL_MANAGE_ID));
                diAlarmNoticeBO.setSenderFunctionName(
                        new SenderFunctionName(FunctionConstants.COMM_TRBL_MANAGE_NM));

                // サーバ間通信機能（監視・対通信）に電文送信を依頼
                MHH.debug(getFunctionName() + " 警報通知電文 >>> " + diAlarmNoticeBO.toString());

                context.put(SendMessageKeyConstants.MEDIATION_SEND_MSG_KEY, diAlarmNoticeBO);
                IBusinessComponent bc = new MsgSendReqMediationBC(context);
                bc.action();
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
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
 * $Log: UnitCheckInfoReqNoticeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
