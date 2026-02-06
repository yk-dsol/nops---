package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mediationnodetrbl.mediationnodetrbl;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisMessageId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ConctFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.bizrglt.RgltAlarmEditBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.bizrglt.RgltREInfoBO;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.mediation.common.constants.MessageIdConstants;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.AlarmInfoList;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 激甚切替時業務規制発生処理クラスです。</p>
 * <p>[詳 細] 激甚切替・切戻時、全ての情報転送装置にて業務規制警報を発生させます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
public class SvreSwitchOverRgltGenBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SvreSwitchOverRgltGenBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "激甚切替時業務規制発生処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SvreSwitchOverRgltGenBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SvreSwitchOverRgltGenBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext newContext)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            // コネクションの取得
            DBConnection conn = (DBConnection)newContext.get(DB_CONNECTION_KEY);

            // サーバ情報取得ＤＡＯの作成
            FirstMediationServerGetDAO firstMediationServerGetDAO = new FirstMediationServerGetDAO();
            FirstMediationServerGetBO firstMediationServerGetBO = new FirstMediationServerGetBO();
            // サーバ管理Ｅを検索する際の東西ＯＰＣ識別ＣＤは、プライマリ側である事に注意
            DataSourceControllerProxy proxy = DataSourceControllerProxy.getInstance();
            firstMediationServerGetBO.setOpcSbtCd(proxy.getPrimaryOpcSbtCd());

            // Ｍ系通信サーバ情報の取得
            firstMediationServerGetBO.setConctFlg(ConctFlgConstants.MURE_SNMP);
            Collection colMSvr = firstMediationServerGetDAO.select(conn, firstMediationServerGetBO);
            Iterator iterMSvr = colMSvr.iterator();
            if (!iterMSvr.hasNext()) {
                // Ｍ系通信サーバ情報の取得に失敗しました。
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(getFunctionName());
                logHelper.setMessageId("LA00027");
                logHelper.writeLog();
                return;
            }
            ServerInfoBO serverInfoBoMSvr = (ServerInfoBO)iterMSvr.next();

            // 取得したＭ系通信サーバ情報が自サーバの情報でない場合
            if (!AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS).equals(serverInfoBoMSvr.getIpAddress())) {
                if (MHH.isDebug()) {
                    MHH.debug("自通信サーバは激甚切替処理の担当ではありません。担当サーバ:" + serverInfoBoMSvr.getIpAddress());
                }
                return;
            }

            // 全センタ接続装置情報を取得
            AllCenterDivGetDAO allCenterDivGetDAO = new AllCenterDivGetDAO();
            Collection coll = allCenterDivGetDAO.select(conn, null);

            // 取得したセンタ接続装置が１件でもある場合
            if (!coll.isEmpty()) {

                if (MHH.isDebug()) {
                    MHH.debug("被災センタのセンタ接続装置数:" + (coll.size() / 2));
                }

                Iterator iter = coll.iterator();

                // 取得したセンタ接続装置分だけ繰り返す
                while (iter.hasNext()) {

                    String strCenterDivId = (String)iter.next();
                    String strIpAddress = (String)iter.next();

                    if (MHH.isDebug()) {
                        MHH.debug("被災センタのＭＵＲＥ:" + strCenterDivId + ":IP=" + strIpAddress);
                    }

                    RgltREInfoBO rgltREInfoBO = new RgltREInfoBO();
                    rgltREInfoBO.setCenterDivId(strCenterDivId);
                    rgltREInfoBO.setHehuFlg(HeHuFlgConstants.GENERATING);

                    newContext.put(RgltREInfoBO.RGLT_RE_KEY, rgltREInfoBO);

                    // 業務規制機能を実行
                    IBusinessComponent rgltAlarmEditBC = new RgltAlarmEditBC(newContext);
                    rgltAlarmEditBC.action();

                    AlarmInfoList alarmInfoList = (AlarmInfoList)newContext.get(RgltAlarmEditBC.RGLT_ALARM_LIST_KEY);

                    // 業務規制警報の警報情報リストが取得できた場合のみ処理
                    if (alarmInfoList != null) {

                        if (MHH.isDebug()) {
                            MHH.debug("被災センタのＭＵＲＥ:" + strCenterDivId + ":業務規制数=" + alarmInfoList.size());
                        }

                        MsgAlarmInfoBO msgAlarmInfoBO = new MsgAlarmInfoBO();

                        msgAlarmInfoBO.setAlarmInfoList(alarmInfoList);

                        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
                        msgAlarmInfoBO.setEisMessageId(new EisMessageId(MessageIdConstants.REGULATION));
                        msgAlarmInfoBO.setClockInfo(new ClockInfo(formatter.format(new Date())));
                        msgAlarmInfoBO.setMsgKind(MsgKind.REGULATION_KIND);
                        msgAlarmInfoBO.setOpcSbtCd(new OpcSbtCd(((Integer)newContext.get(OPC_SBT_CD_KEY)).intValue()));
                        msgAlarmInfoBO.setSenderFunctionId(new SenderFunctionId(FunctionConstants.TRBL_SUPPORT_ID));
                        msgAlarmInfoBO.setSenderFunctionName(new SenderFunctionName(FunctionConstants.TRBL_SUPPORT_NM));

                        sendToMonitoringServer(strIpAddress, msgAlarmInfoBO);

                    } else {

                        if (MHH.isDebug()) {
                            MHH.debug("被災センタのＭＵＲＥ:" + strCenterDivId + ":配下に情報転送装置が無いため、業務規制は送信しませんでした。");
                        }

                    }

                }

            } else {

                if (MHH.isDebug()) {
                    MHH.debug("被災センタのセンタ接続装置数:Empty");
                }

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
 * $Log: SvreSwitchOverRgltGenBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
