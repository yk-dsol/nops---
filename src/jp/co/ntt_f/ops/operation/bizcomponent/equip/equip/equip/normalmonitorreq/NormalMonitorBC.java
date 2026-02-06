package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.normalmonitorreq;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.BusyoNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.CompanyNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisUserId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserName;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.DataSasbtCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.message.eis.node.DataReflectRequestBO;
import jp.co.ntt_f.ops.message.eis.node.group.DataReflectRequestGroup;
import jp.co.ntt_f.ops.message.eis.node.group.DataReflectRequestGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.DataSaId;
import jp.co.ntt_f.ops.message.eis.node.items.DataSakuseiId;
import jp.co.ntt_f.ops.message.eis.node.items.DataSasbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.DataSatblId;
import jp.co.ntt_f.ops.message.eis.node.items.KansiIraiId;
import jp.co.ntt_f.ops.operation.bizcomponent.datareflect.monitoringcomm.monitoringcomm.MsgSendReqMonitoringBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.startreq.DataCreateRequestCommon;
import jp.co.ntt_f.ops.operation.soap.equip.NormalMonitorRequestBO;
import jp.co.ntt_f.ops.operation.soap.equip.NormalMonitorRequestDetailBO;
import jp.co.ntt_f.ops.operation.soap.equip.NormalMonitorResponseBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 通常監視依頼要求のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 胡 震鈺
 */
public final class NormalMonitorBC extends AbstractBusinessTransactionComponent {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NormalMonitorBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(NormalMonitorBC.class);

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1501";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備管理接続管理機能";

    /**
     * 現用フラグは１です。
     */
    public static final int GENYOUFLG = GenyouFlgConstants.FLAG_ON;

    /**
     * 新設中試験モードフラグは０です。
     */
    public static final int SINSETUFLG = SinsetuFlgConstants.FLAG_OFF;

    /**
     * レコード更新者です。
     */
    public static final String RECUPDATEID = "DATA-SAKUSEI";

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * データ作成要求IDです。
     */
    private long dataSaReqId;

    /**
     * 監視依頼IDです。
     */
    private long kansiReqId;

    /**
     * データ反映依頼電文を格納しておくリストです。
     */
    private List sendDataList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public NormalMonitorBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            // BOの作成
            SotiBO sotiBO = new SotiBO();
            KeihoBO keihoBO = new KeihoBO();

            NormalMonitorRequestBO request = (NormalMonitorRequestBO)
                                        context.get(ISoapMessage.REQUEST_MESSAGE_KEY);

            NormalMonitorRequestDetailBO[] requestDetail = request.getDetailBO();

            NormalMonitorResponseBO response = (NormalMonitorResponseBO)
                                        context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);

            if (request != null) {
                sotiBO.setUserId(request.getUserId());
                keihoBO.setUserId(request.getUserId());
            }

            int length = Integer.parseInt(request.getRepeatCount());

            for (int i = 0; i < length; i++) {
                // 監視装置Enの更新処理-----
                // 更新値
                sotiBO.setSinsetuFlg(SINSETUFLG);                          // 新設中試験モードフラグ
                sotiBO.setRecUpdateId(RECUPDATEID);                        // レコード更新者
                // 検索条件
                sotiBO.setSotiId(requestDetail[i].getDataCreateId());      // 監視装置ＩＤ
                // 更新処理
                NormalMonitorUpdataDAO normalMonitorUpdataDAO =
                        new NormalMonitorUpdataDAO(context, sotiBO.getUserId());
                // 検索（LOCK）
                List list = (List) normalMonitorUpdataDAO.select(conn, sotiBO);

                if (list.size() > 0) {
                    billId = ((SotiResultBO) list.get(0)).getBillId();
                }

                if (MHH.isDebug()) {
                    MHH.debug("監視装置Enより取得したビルID[" + billId + "]");
                }

                int count = 0;
                if (!list.isEmpty()) {
                    count = normalMonitorUpdataDAO.update(conn, sotiBO);
                }

                if (MHH.isDebug()) {
                    MHH.debug("監視装置En " + count + "件が更新しました。");
                }
                if (count == 0) {
                    response.setReturnCd(DataCreateRequestCommon.STATUS_9);
                    return;
                }

                // 発生中警報Enの更新処理-----
                // 更新値
                keihoBO.setSinsetuFlg(SINSETUFLG);                               // 新設中試験モードフラグ
                keihoBO.setRecUpdateId(RECUPDATEID);                             // レコード更新者
                // 検索条件
                keihoBO.setSotiId(requestDetail[i].getDataCreateId());           // 監視装置ＩＤ
                // 更新処理
                UdgenAlarmNewEstTestMdFlgUpdataDAO udgenAlarmNewEstTestMdFlgUpdataDAO =
                    new UdgenAlarmNewEstTestMdFlgUpdataDAO(context, keihoBO.getUserId());
                // 検索（LOCK）
                udgenAlarmNewEstTestMdFlgUpdataDAO.select(conn, keihoBO);

                int countKeiho = udgenAlarmNewEstTestMdFlgUpdataDAO.update(conn, keihoBO);

                if (MHH.isDebug()) {
                    MHH.debug("発生中警報En " + countKeiho + "件が更新しました。");
                }

                // データ反映更新イベントEnの登録処理-----
                DataSakuseiEventInsertBO dataSaEvtIBO = new DataSakuseiEventInsertBO();

                // データ作成要求ＩＤと、監視依頼ＩＤは１回のみ採番を行う。
                if (i == 0) {
                    dataSaReqId = OracleSequenceGenerator.nextLongValue(conn, "A_DATA_SA_ID_SEQ");
                    kansiReqId  = OracleSequenceGenerator.nextLongValue(conn, "A_KANSI_IRAI_ID_SEQ");

               }

                dataSaEvtIBO.setDataSaRequestId(dataSaReqId);
                dataSaEvtIBO.setKansiRequestId(kansiReqId);

                // データ作成要求管理ＩＤはレコード単位毎に採番を行う。
                dataSaEvtIBO.setDataSakuseiId(
                        OracleSequenceGenerator.nextLongValue(conn, "A_DATA_SAKUSEI_ID_SEQ"));

                if (MHH.isDebug()) {
                    MHH.debug("繰り返し：" + (i + 1) + "回目");
                    MHH.debug("データ作成要求ＩＤ [" + dataSaEvtIBO.getDataSaRequestId() + "]");
                    MHH.debug("監視依頼ＩＤ [" + dataSaEvtIBO.getKansiRequestId() + "]");
                    MHH.debug("データ作成要求管理ＩＤ [" + dataSaEvtIBO.getDataSakuseiId() + "]");
                }

                if (request != null) {
                    dataSaEvtIBO.setUserId(request.getUserId());
                }

                dataSaEvtIBO.setDataSikibetuCd(DataSasbtCdConstants.NTRL_EN);          // データ作成識別CD
                dataSaEvtIBO.setDataTaisyoId(requestDetail[i].getDataCreateId());      // 監視装置ID
                dataSaEvtIBO.setBillId(billId);                                        // ビルID
                dataSaEvtIBO.setRecUpdateId(RECUPDATEID);                              // レコード更新者

                // 登録処理
                DataReflectUpdEventInsertDAO dataReflectUpdateEventInsertDAO =
                    new DataReflectUpdEventInsertDAO(context, dataSaEvtIBO.getUserId());
                dataReflectUpdateEventInsertDAO.insert(conn, dataSaEvtIBO);

                sendDataList.add(dataSaEvtIBO);
            }

            // サーバ間通信機能（業務 対監視）にデータ反映依頼電文を作成
            DataReflectRequestBO sendBO = new DataReflectRequestBO();

            // 電文共通ヘッダーを設定
            sendBO.setEisMessageId(DataReflectRequestBO.MESSAGE_ID);                       // 電文ID
            sendBO.setOpcSbtCd(new OpcSbtCd(Integer.parseInt(request.getOpcSbtCd())));     // 東西OPC識別CD
            sendBO.setEisUserId(new EisUserId(request.getUserId()));                       // ユーザID
            sendBO.setPersonalUserId(new EisUserId(request.getUserId()));                  // 個人ユーザID
            sendBO.setPersonalUserName(new UserName(request.getUserName()));               // 個人氏名（漢字）
            sendBO.setCompanyNm(new CompanyNm(request.getCompanyNm()));                    // 会社
            sendBO.setBusyoNm(new BusyoNm(request.getBusyoNm()));                          // 部署
            sendBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));                 // 送信元機能ID
            sendBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));           // 送信元機能名

            // 監視依頼IDを設定
            sendBO.setKansiRequestId(new KansiIraiId(kansiReqId));

            // 繰り返し部を設定
            DataReflectRequestGroupList dataGroupList = new DataReflectRequestGroupList();

            Iterator iterator = sendDataList.iterator();

            while (iterator.hasNext()) {
                DataReflectRequestGroup dataGroup = new DataReflectRequestGroup();
                DataSakuseiEventInsertBO sendData = (DataSakuseiEventInsertBO)iterator.next();
                dataGroup.setDataSakuseiId(new DataSakuseiId(sendData.getDataSakuseiId()));
                dataGroup.setDataSaId(new DataSaId(sendData.getDataSaRequestId()));
                dataGroup.setDataSasbtCd(new DataSasbtCd(sendData.getDataSikibetuCd()));
                dataGroup.setDataSatblId(new DataSatblId(sendData.getDataTaisyoId()));

                dataGroupList.add(dataGroup);
            }

            sendBO.setGroupList(dataGroupList);

            if (MHH.isDebug()) {
                MHH.debug(sendBO.toString());
            }

            context.put(DataReflectRequestBO.MESSAGE_ID.toString(), sendBO);

            // 電文送信依頼処理を呼び出す
            IBusinessComponent addMsgBc = new MsgSendReqMonitoringBC(context);
            addMsgBc.action();

            response.setReturnCd(DataCreateRequestCommon.STATUS_0);

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (SQLException e) {
            NormalMonitorResponseBO response = (NormalMonitorResponseBO)
                                        context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);
            response.setReturnCd(DataCreateRequestCommon.STATUS_9);
            if (MHH.isDebug()) {
                if (response != null) {
                    MHH.debug(response.toString());
                }
            }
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
 * $Log: NormalMonitorBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
