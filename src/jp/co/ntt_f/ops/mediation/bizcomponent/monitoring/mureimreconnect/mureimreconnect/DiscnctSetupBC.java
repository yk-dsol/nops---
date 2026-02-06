package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
// II-V1-5-2 追加行
import jp.co.ntt_f.ops.mediation.bizcomponent.base.msgrcpt.MessageReceiptManagerCache;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.monitorcomm.MsgSendReqBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.commtrbl.MUREConnectTrblBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.commtrbl.MUREConnectTrblBO;
import jp.co.ntt_f.ops.mediation.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.mure.items.CommStatus;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 接続切断処理クラスです。</p>
 * <p>[詳 細] ＭＵＲＥまたはＩＭＲＥからの切断契機に対して、ＭＵＲＥ接続異常電文を生成し、
 *            通信異常機能へ通知します。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/06/22 CWK2-0187 PT2 対応。
 * <P>[履 歴] 2012/02/10 林 範そく II-V1-5-2 変更</p>
 * <p>Copyright(c) 2005, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2006/06/22 鈴木 加奈 CWK2-0187 PT2 故障対応
 * @author 2012/02/10 林 範そく II-V1-5-2 変更
 */
final class DiscnctSetupBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DiscnctSetupBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "接続切断処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(DiscnctSetupBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DiscnctSetupBC(BusinessComponentContext context) {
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
     * <p>[履 歴] 2012/02/10 II-V1-5-2 変更</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // II-V1-5-2 追加開始
        // 自サーバが閉塞状態の場合、当処理を終了します。
        MessageReceiptManagerCache msgRcptManager =
                                                MessageReceiptManagerCache.getInstance();
        if (msgRcptManager.isShutdownRequested()) {
            return;
        }
        // II-V1-5-2 追加終了

        // BOの作成
        AbstractMureMessage receivedMessage =
                (AbstractMureMessage)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);


        // 情報転送装置状態管理Eを"未接続"に更新します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        try {

            // センタ接続装置・通信サーバ管理[パス接続状態]の更新処理
            MURECommManageEntryBO mureCommManageEntryBO = new MURECommManageEntryBO();
            mureCommManageEntryBO.setCenterDivId(receivedMessage.getCenterDivId().getValue()); // センタ接続装置ＩＤ
            MURECommManagePathFlgUpdDAO pathFlgUpdDAO = new MURECommManagePathFlgUpdDAO(null);
            int count = pathFlgUpdDAO.update(conn, mureCommManageEntryBO, true);
            // CWK2-0187 PT2 追加開始
            if (MHH.isDebug()) {
                MHH.debug("センタ接続装置・通信サーバ管理En：" + count + "件更新しました。");
            }
            // 更新件数が0件の場合、当処理を終了します。
            if (count <= 0) {
                if (MHH.isDebug()) {
                    MHH.debug ("センタ接続装置・通信サーバ管理En：パス接続状態が切断中なので、当処理を終了します。");
                }
                return;
            }
            // CWK2-0187 PT2 追加終了
            AbstractUpdateDAO dao = new MUREDiscnctReflectDAO();
            int xferUpdCnt = dao.update(conn, receivedMessage.getCenterDivId());

            MHH.debug("情報転送装置状態管理E(未接続): " + xferUpdCnt + "件更新しました。");

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }


        // ＭＵＲＥ接続異常電文の生成
        MUREConnectTrblBO mureConnectTrblBO = new MUREConnectTrblBO();
        mureConnectTrblBO.setCenterDivId(receivedMessage.getCenterDivId());     // センタ接続装置ＩＤ
        mureConnectTrblBO.setOpcSbtCd(receivedMessage.getOpcSbtCd());           // 東西ＯＰＣ識別ＣＤ

        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
        mureConnectTrblBO.setClockInfo(new ClockInfo(formatter.format(new Date())));   // 時計情報
        mureConnectTrblBO.setCommStatus(CommStatus.ABNORMAL);                           // 通信状態
        mureConnectTrblBO.setProcResult(ProcResult.NORMAL);                             // 処理結果
        mureConnectTrblBO.setErrCode(ErrCd.NORMAL);                                     // エラーコード

        // 通信異常機能・ＭＵＲＥ接続異常編集処理の呼び出し
        context.put(MUREConnectTrblBO.MESSAGE_KEY, mureConnectTrblBO);
        if (MHH.isDebug()) {
            MHH.debug(mureConnectTrblBO.toString());
        }
        IBusinessComponent bc = new MUREConnectTrblBC(context);
        bc.action();

        // CWK2-0187 PT2 追加開始
        // センタ接続装置・通信サーバの通信サーバ状態フラグを監視待機に更新します。
        try {

            CentTusinFlgMonitorWaitUpdateDAO tusinFlgUpdDao = new CentTusinFlgMonitorWaitUpdateDAO();
            int updCnt = tusinFlgUpdDao.update(conn, receivedMessage.getCenterDivId());
            if (MHH.isDebug()) {
                MHH.debug("センタ接続装置・通信サーバ管理En：" + updCnt + "件更新しました。");
            }
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
        // CWK2-0187 PT2 追加終了

        // 編集されたMURE通信異常発生電文を送信依頼します。
        MsgAlarmInfoBO msg
            = (MsgAlarmInfoBO)context.get(MUREConnectTrblBC.MURE_COMM_TRBL_MSG_KEY);
        context.put(SendMessageKeyConstants.SEND_MSG_KEY, msg);

        // 電文送信依頼処理
        bc = new MsgSendReqBC(context);
        bc.action();
    }

}

/*
 * $Log: DiscnctSetupBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
