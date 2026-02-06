package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.mure.ClockSetupNoticeBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 時計情報再設定処理クラスです。</p>
 * <p>[詳 細] ＭＵＲＥの時計の再設定を行うための時計情報通知電文をＭＵＲＥに送信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class ClockInfoResetupBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ClockInfoResetupBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "時計情報再設定処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(ClockInfoResetupBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ClockInfoResetupBC(BusinessComponentContext context) {
        super(context);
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

        try {

            String hostAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);

            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            CommServerSrchCondBO commServerSrchCondBO = new CommServerSrchCondBO();
            commServerSrchCondBO.setIpAddress(hostAddress);

            MURECommManageAllSelectDAO mureCommManageAllSelectDAO = new MURECommManageAllSelectDAO(null);
            if (MHH.isDebug()) {
                MHH.debug("commServerSrchCondBO >> " + commServerSrchCondBO.toString());
            }
            List lst = (List)mureCommManageAllSelectDAO.select(conn, commServerSrchCondBO);

            Iterator itr = lst.iterator();
            // 時計情報設定通知電文
            ClockSetupNoticeBO sendMessage = new ClockSetupNoticeBO();
            Date nowDate = new Date();
            SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
            sendMessage.setClockInfo(new ClockInfo(formatter.format(nowDate)));
            // 時計情報設定通知電文を各ＭＵＲＥに送信する。
            while (itr.hasNext()) {
                String centerDivID = (((MUREIdBO)itr.next()).getCenterDivId()).trim();
                try {
                    sendToMureIndirectly(centerDivID, sendMessage);
                    if (MHH.isDebug()) {
                        MHH.debug("送信成功  centerDivID = [" + centerDivID + "]");
                    }
                } catch (ComwareEisConnectionException e) {
                    if (MHH.isDebug()) {
                        MHH.debug("送信失敗 " + e.toString() + getFunctionName());
                    }
                }
                if (MHH.isDebug()) {
                    MHH.debug("ClockSetupNoticeBO >> {" + sendMessage.toString() + "}");
                    MHH.debug("centerDivID = [" + centerDivID + "]");
                }
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


}

/*
 * $Log: ClockInfoResetupBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
