package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mediationnodetrbl.mediationnodetrbl;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.monitorcomm.MsgSendReqBO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.commtrbl.MUREConnectTrblBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.commtrbl.MUREConnectTrblBO;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.mure.items.CommStatus;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 通信SV障害対応機能MURE通信異常通知処理クラスです。</p>
 * <p>[詳 細] 障害発生通信サーバ配下のMURE全てに対して
 *            MURE通信異常電文を生成し、監視サーバへ送信します。
 *            障害発生通信サーバ配下のセンタ接続装置・情報転送装置の
 *            接続状態およびパス状態を更新します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/06/19 CWK2-0187 PT2 対応により追加。
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 津崎 真一
 */
public class MURECommTrblNoticeBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MURECommTrblNoticeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "通信SV障害対応機能MURE通信異常通知処理";

    /**
     * 送信依頼されている電文のキーです。
     */
    static final String MSG_REQ_KEY = "MSG_REQ_KEY";

    /**
     * 電文送信依頼を蓄積するリストです。
     */
    private ArrayList messageSendRequestList = null;

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MURECommTrblNoticeBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MURECommTrblNoticeBC(BusinessComponentContext context) {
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

            // 通信サーバ切替情報ＢＯの作成
            MediationServerSwitchBO mediationServerSwitchBO = new MediationServerSwitchBO();
            mediationServerSwitchBO.setFromIpAddress((String)newContext.get(HOST_ADDRESS_KEY));
            mediationServerSwitchBO.setToIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));

            // センタ接続装置・通信サーバ管理ロック処理
            TrblSupportSynchroCtrlProcDAO trblSupportSynchroCtrlProcDAO = new TrblSupportSynchroCtrlProcDAO();
            trblSupportSynchroCtrlProcDAO.select(conn, mediationServerSwitchBO);

            int intCnt;

            // センタ接続装置・通信サーバ管理[通信SV状態]更新処理(プライマリ)
            MURECommManagePrimTusinFlgUpdDAO primTusinFlgUpdDAO = new MURECommManagePrimTusinFlgUpdDAO(null);
            intCnt = primTusinFlgUpdDAO.update(conn, mediationServerSwitchBO);

            if (MHH.isDebug()) {
                MHH.debug("センタ接続装置・通信サーバ管理[通信SV状態]更新処理(プライマリ)更新件数:" + intCnt);
            }

            // センタ接続装置・通信サーバ管理[通信SV状態]更新処理(セカンダリ)
            MURECommManageScndTusinFlgUpdDAO scndTusinFlgUpdDAO = new MURECommManageScndTusinFlgUpdDAO(null);
            intCnt = scndTusinFlgUpdDAO.update(conn, mediationServerSwitchBO);

            if (MHH.isDebug()) {
                MHH.debug("センタ接続装置・通信サーバ管理[通信SV状態]更新処理(セカンダリ)更新件数:" + intCnt);
            }

            // センタ接続装置情報を取得
            TrblServerConnectMUREGetDAO trblServerConnectMUREGetDAO = new TrblServerConnectMUREGetDAO();
            Collection coll = trblServerConnectMUREGetDAO.select(conn, mediationServerSwitchBO);

            // 取得したセンタ接続装置が１件でもある場合
            if (!coll.isEmpty()) {

                if (MHH.isDebug()) {
                    MHH.debug("障害通信サーバに接続していたセンタ接続装置数:" + (coll.size() / 2));
                }

                Iterator iter = coll.iterator();

                // 取得したセンタ接続装置分だけ繰り返す
                while (iter.hasNext()) {

                    String strCenterDivId = (String)iter.next();
                    String strIpAddress = (String)iter.next();

                    if (MHH.isDebug()) {
                        MHH.debug("障害影響ＭＵＲＥ:" + strCenterDivId + ":IP=" + strIpAddress);
                    }

                    // ＭＵＲＥ接続異常電文の生成
                    MUREConnectTrblBO mureConnectTrblBO = new MUREConnectTrblBO();
                    mureConnectTrblBO.setCenterDivId(new CenterDivId(strCenterDivId));     // センタ接続装置ＩＤ
                    mureConnectTrblBO.setOpcSbtCd(new OpcSbtCd(((Integer)newContext.get(OPC_SBT_CD_KEY)).intValue()));
                       // 東西ＯＰＣ識別ＣＤ

                    SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
                    mureConnectTrblBO.setClockInfo(new ClockInfo(formatter.format(new Date())));   // 時計情報
                    mureConnectTrblBO.setCommStatus(CommStatus.ABNORMAL);                           // 通信状態
                    mureConnectTrblBO.setProcResult(ProcResult.NORMAL);                             // 処理結果
                    mureConnectTrblBO.setErrCode(ErrCd.NORMAL);                                     // エラーコード

                    // 通信異常機能・ＭＵＲＥ接続異常編集処理の呼び出し
                    newContext.put(MUREConnectTrblBO.MESSAGE_KEY, mureConnectTrblBO);
                    if (MHH.isDebug()) {
                        MHH.debug(mureConnectTrblBO.toString());
                    }
                    IBusinessComponent bc = new MUREConnectTrblBC(newContext);
                    bc.action();

                    // 編集されたMURE通信異常発生電文を送信依頼します。
                    MsgAlarmInfoBO msg
                        = (MsgAlarmInfoBO)newContext.get(MUREConnectTrblBC.MURE_COMM_TRBL_MSG_KEY);

                    // コンテキストから送信電文リストを取得します。
                    messageSendRequestList = (ArrayList)newContext.get(MSG_REQ_KEY);
                    // 送信電文リストが存在しない場合は新しく作ります。
                    if (messageSendRequestList == null) {
                        messageSendRequestList = new ArrayList();
                    }

                    // 送信依頼された電文を取得します。
                    AbstractNodeMessage receivedMessage = (AbstractNodeMessage)msg;

                    // MUREのIPアドレスを取得します。
                    String ipAddress = strIpAddress;
                    // 送信依頼電文BOに送信元IPアドレスと電文を格納します。
                    MsgSendReqBO messageSendRequest = new MsgSendReqBO();
                    messageSendRequest.setSenderIpAddress(ipAddress);
                    messageSendRequest.setNodeMessage(receivedMessage);

                    // 送信電文リストに追加して、コンテキストにマッピングします。
                    messageSendRequestList.add(messageSendRequest);
                    newContext.put(MSG_REQ_KEY, messageSendRequestList);

                }

                // 情報転送装置状態管理E[MURE通信状態判定CD,RE通信状態判定CD]の更新処理
                MUREDiscnctXferPosUpdDAO discnctXferPosUpdDAO = new MUREDiscnctXferPosUpdDAO();
                int xferUpdCnt = discnctXferPosUpdDAO.update(conn, mediationServerSwitchBO);

                MHH.debug("情報転送装置状態管理E(MURE通信状態判定CD,RE通信状態判定CD): " + xferUpdCnt
                        + "件更新しました。");

                // センタ接続装置・通信サーバ管理E更新処理
                MUREDiscnctCentTusinUpdDAO discnctCentTusinUpdDAO = new MUREDiscnctCentTusinUpdDAO();
                int centTusinUpdCnt = discnctCentTusinUpdDAO.update(conn, mediationServerSwitchBO);

                MHH.debug("センタ接続装置・通信サーバ管理E: " + centTusinUpdCnt + "件更新しました。");
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("障害通信サーバに接続していたセンタ接続装置数:Empty");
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
 * $Log: MURECommTrblNoticeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
