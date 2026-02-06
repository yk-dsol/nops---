package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.startreq;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.DataSasbtCdConstants;
import jp.co.ntt_f.ops.common.constants.GyoKiseiStsConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ReTushinCdConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.soap.equip.DataCreateStartRequestBO;
import jp.co.ntt_f.ops.operation.soap.equip.DataCreateStartRequestDetailBO;
import jp.co.ntt_f.ops.operation.soap.equip.DataCreateStartResponseBO;
import jp.co.ntt_f.ops.operation.soap.equip.DataCreateStartResponseDetailBO;
import jp.co.ntt_f.ops.operation.soap.equip.MonitorDataCreateRequestBO;
import jp.co.ntt_f.ops.operation.soap.equip.MonitorDataCreateRequestDetailBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] データ作成要求管理作成ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松村 康右
 * @author 2006/07/03 広瀬 直之 CWK2-0237PT2
 */
public final class DataCreateRequestManageBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataCreateRequestManageBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(DataCreateRequestManageBC.class);

    /**
     * 正常を示すコード値です。
     */
    private static final String NORMAL = "0";

    /**
     * 強制モード可を示すコード値です。
     */
    private static final String COMPULSION_MODE_ACCEPTABLE = "1";

    /**
     * 強制モード不可を示すコード値です。
     */
    private static final String COMPULSION_MODE_NOT_ACCEPTABLE = "2";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ作成要求管理作成機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DataCreateRequestManageBC(BusinessComponentContext context) {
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

        DataCreateStartRequestBO req =
            (DataCreateStartRequestBO) context.get(ISoapMessage.REQUEST_MESSAGE_KEY);
        DataCreateStartResponseBO res =
            (DataCreateStartResponseBO) context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);

        DataCreateStartRequestDetailBO[] dbo = req.getDetailBO();

        if (MHH.isDebug()) {
            MHH.debug("◇プロパティ◇");
            MHH.debug("＿RepeatCount = " + req.getRepeatCount());
            MHH.debug("＿Schema = " + req.getSchema());
            MHH.debug("＿OpcSbtCd = " + req.getOpcSbtCd());
            MHH.debug("＿CompulsionMode = " + req.getCompulsionMode());
            for (int i = 0; i < Integer.parseInt(req.getRepeatCount()); i++) {
                MHH.debug("＿＋対象 " + i);
                MHH.debug("＿＿DataDistingCd = " + dbo[i].getDataDistingCd());
                MHH.debug("＿＿DataTargetId = " + dbo[i].getDataTargetId());
                MHH.debug("＿＿DataMakingFlag = " + dbo[i].getDataMakingFlag());
            }
        }

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        try {

            // データ作成要求管理のデータを作成する。
            createDataSakusei(conn, req, res);

        } catch (BusinessComponentException e) {

            res.setReturnCd(DataCreateRequestCommon.STATUS_9);
            res.setRepeatCount(DataCreateRequestCommon.NO_DATA);
            res.setDetailBO(new DataCreateStartResponseDetailBO[0]);
            throw e;
        }

        if (MHH.isDebug()) {
            MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
        }
    }

    /**
     * <p>[概 要] データ作成要求管理のデータを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param request データ作成開始要求電文
     * @param response データ作成開始応答電文
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     */
    private void createDataSakusei(DBConnection conn,
            DataCreateStartRequestBO request,
            DataCreateStartResponseBO response)
            // CWK2-0237PT2 修正開始
            //throws BusinessComponentException, EscapeBusinessComponentException {
            throws BusinessComponentException {
            // CWK2-0237PT2 修正終了

        // 強制フラグ
        boolean isCompulsion = false;
        // 繰り返し数
        int count = 0;
        // データ作成要求管理ＩＤ
        long dataSaId = NullValueConstants.LONG_NULL;
        // ステータス
        int returnCd = Integer.parseInt(DataCreateRequestCommon.STATUS_0);
        // データ作成開始応答電文（詳細部）のリスト
        List detailList = new ArrayList();

        if (request.getCompulsionMode().equals(COMPULSION_MODE_ACCEPTABLE)) {
            isCompulsion = true;
        }

        // 繰り返し数を取得
        count = Integer.parseInt(request.getRepeatCount());

        DataCreateStartRequestDetailBO[] reqDetail = request.getDetailBO();

        // CWK2-0237PT2 修正開始
        try {
            dataSaId = OracleSequenceGenerator.nextLongValue(conn, "A_DATA_SA_ID_SEQ");
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        // CWK2-0237PT2 修正終了

        // データ作成開始要求電文の繰返し
        for (int i = 0; i < count; i++) {

            int status = NullValueConstants.INT_NULL;
            DataCreateStartResponseDetailBO resDetail = new DataCreateStartResponseDetailBO();
            resDetail.setDataDistingCd(reqDetail[i].getDataDistingCd());
            resDetail.setDataTargetId(reqDetail[i].getDataTargetId());

            if (MHH.isDebug()) {
                DataCreateStartRequestDetailBO reqBo = reqDetail[i];
                MHH.debug("データ作成識別CD : " + reqBo.getDataDistingCd());
                MHH.debug("データ作成対象ID : " + reqBo.getDataTargetId());
                MHH.debug("データ作成フラグ : " + reqBo.getDataMakingFlag());
            }

            if (!isCompulsion) {
                // 強制フラグ = 通常モード

                List list = getDataSakusei(conn, request, reqDetail[i]);

                if (!list.isEmpty()) {
                    // データあり

                    DataSakuseiBO bo = (DataSakuseiBO) list.get(0);
                    status = bo.getDataSaSts();
                    // CWK2-0237PT2 修正開始
                    //dataSaId = bo.getDataSaId();
                    bo.setDataSaId(dataSaId);

                    try {
                        DataSaIdUpdateDAO updDao = new DataSaIdUpdateDAO(request.getUserId());
                        updDao.update(conn, bo, true);
                    } catch (SQLException e) {
                        throw new BusinessComponentException(e.getMessage(), e);
                    }
                    // CWK2-0237PT2 修正終了

                    if (status == 1 || status == 8 || status == 9) {

                        // 対象IDステータス = 強制モード可
                        resDetail.setTargetIdState(COMPULSION_MODE_ACCEPTABLE);

                        if (MHH.isDebug()) {
                            MHH.debug("⇒ 通常モード - 強制モード可 → (1:要求キー重複(強制モード可))");
                        }

                        // ステータスがまだ正常の場合のみステータスに値を設定
                        if (returnCd < Integer.parseInt(DataCreateRequestCommon.STATUS_1)) {
                            // ステータス = 要求キー重複(強制モード可)
                            returnCd = Integer.parseInt(DataCreateRequestCommon.STATUS_1);
                        }
                    } else {

                        // 対象IDステータス = 強制モード不可
                        resDetail.setTargetIdState(COMPULSION_MODE_NOT_ACCEPTABLE);

                        if (MHH.isDebug()) {
                            MHH.debug("⇒ 通常モード - 強制モード不可 → (2:要求キー重複(強制モード不可))");
                        }

                        // ステータス = 要求キー重複(強制モード不可)
                        returnCd = Integer.parseInt(DataCreateRequestCommon.STATUS_2);
                    }

                } else {
                    // データなし

                    // CWK2-0237PT2 修正開始
                    //dataSaId = insertDataSakusei(conn, request, reqDetail[i], dataSaId);
                    insertDataSakusei(conn, request, reqDetail[i], dataSaId);
                    // CWK2-0237PT2 修正終了

                    // 対象IDステータス = 正常
                    resDetail.setTargetIdState(NORMAL);

                    if (MHH.isDebug()) {
                        MHH.debug("⇒ 通常モード - データなし → (0:正常)");
                    }
                }

            } else {
                // 強制フラグ = 強制モード

                List list = getDataSakusei(conn, request, reqDetail[i]);

                if (!list.isEmpty()) {
                    // データあり

                    DataSakuseiBO bo = (DataSakuseiBO) list.get(0);
                    status = bo.getDataSaSts();
                    // CWK2-0237PT2 修正開始
                    //dataSaId = bo.getDataSaId();
                    bo.setDataSaId(dataSaId);

                    try {
                        DataSaIdUpdateDAO updDao = new DataSaIdUpdateDAO(request.getUserId());
                        updDao.update(conn, bo, true);
                    } catch (SQLException e) {
                        throw new BusinessComponentException(e.getMessage(), e);
                    }
                    // CWK2-0237PT2 修正終了

                    if (status == 1 || status == 8 || status == 9) {

                        if (MHH.isDebug()) {
                            MHH.debug("⇒ 強制モード - 強制モード可 → (0:正常)");
                        }

                    } else {

                        // 対象IDステータス = 強制モード不可
                        resDetail.setTargetIdState(COMPULSION_MODE_NOT_ACCEPTABLE);

                        // ステータス = 要求キー重複(強制モード不可)
                        returnCd = Integer.parseInt(DataCreateRequestCommon.STATUS_2);

                        if (MHH.isDebug()) {
                            MHH.debug("⇒ 強制モード - 強制モード不可 → (2:要求キー重複(強制モード不可))");
                        }
                    }

                } else {

                    // データなし(ステータス = DB異常)
                    returnCd = Integer.parseInt(DataCreateRequestCommon.STATUS_9);

                    if (MHH.isDebug()) {
                        MHH.debug("⇒ 強制モード - データなし → (9:DB異常)");
                    }

                    break;
                }
            }
            detailList.add(resDetail);
        }

        // ステータス
        response.setReturnCd(String.valueOf(returnCd));
        // データ作成要求管理ID
        if (dataSaId == NullValueConstants.LONG_NULL) {
            response.setRequestId(null);
        } else {
            response.setRequestId(String.valueOf(dataSaId));
        }
        if (returnCd != Integer.parseInt(DataCreateRequestCommon.STATUS_1)) {
            // 繰り返し回数
            response.setRepeatCount(DataCreateRequestCommon.NO_DATA);
            // 詳細部
            response.setDetailBO(new DataCreateStartResponseDetailBO[0]);
        } else {
            // 繰り返し回数
            response.setRepeatCount(String.valueOf(detailList.size()));
            // 詳細部
            DataCreateStartResponseDetailBO[] detailBO =
                (DataCreateStartResponseDetailBO[]) detailList.toArray(new DataCreateStartResponseDetailBO[0]);
            response.setDetailBO(detailBO);
        }
    }

    /**
     * <p>[概 要] データ作成要求管理を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param request データ作成開始要求電文
     * @param detail データ作成開始要求電文（詳細部）
     * @return 検索結果
     * @throws BusinessComponentException SQLの実行に失敗した場合
     */
    private List getDataSakusei(DBConnection conn,
            DataCreateStartRequestBO request,
            DataCreateStartRequestDetailBO detail)
            throws BusinessComponentException {

        DataSakuseiBO dataSakusei = new DataSakuseiBO();
        RequestDataSakuseiSelectDAO dataSakuseiSelDao =
                new RequestDataSakuseiSelectDAO(getBusinessComponentContext(), request.getUserId());

        dataSakusei.setDataSasbtCd(Integer.parseInt(detail.getDataDistingCd()));
        // データ作成対象ＩＤ
        dataSakusei.setDataSatblId(detail.getDataTargetId());
        // データ作成フラグ
        dataSakusei.setDataSaFlg(Integer.parseInt(detail.getDataMakingFlag()));

        try {

            // データ作成要求管理の取得
            return (List) dataSakuseiSelDao.select(conn, dataSakusei);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] データ作成要求管理を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param request データ作成開始要求電文
     * @param detail データ作成開始要求電文（詳細部）
     * @param dataSaId データ作成要求ＩＤ
     * @throws BusinessComponentException SQLの実行に失敗した場合
     */
    //private long insertDataSakusei(
    //        DBConnection conn,
    //        DataCreateStartRequestBO request,
    //        DataCreateStartRequestDetailBO detail,
    //        long dataSaId)
    //        throws BusinessComponentException {
    //
    //    DataSakuseiBO dataSakusei = new DataSakuseiBO();
    //    RequestDataSakuseiInsertDAO dataSakuseiInsDao =
    //            new RequestDataSakuseiInsertDAO(getBusinessComponentContext(), request.getUserId());
    //
    //    // データ作成要求者ＩＤ
    //    dataSakusei.setDataYoukyuId(request.getUserId());
    //    // データ作成スキーマ名
    //    dataSakusei.setDataSaNm(request.getSchema());
    //    // 東西ＯＰＣ識別ＣＤ
    //    dataSakusei.setOpssbtCd(Integer.parseInt(request.getOpcSbtCd()));
    //    // データ作成識別ＣＤ
    //    dataSakusei.setDataSasbtCd(Integer.parseInt(detail.getDataDistingCd()));
    //    // データ作成対象ＩＤ
    //    dataSakusei.setDataSatblId(detail.getDataTargetId());
    //    // データ作成フラグ
    //    dataSakusei.setDataSaFlg(Integer.parseInt(detail.getDataMakingFlag()));
    //
    //    try {
    //
    //        // データ作成要求ＩＤの取得
    //        if (dataSaId == NullValueConstants.LONG_NULL) {
    //            dataSaId = OracleSequenceGenerator.nextLongValue(conn, "A_DATA_SA_ID_SEQ");
    //        }
    //        // データ作成要求ＩＤ
    //        dataSakusei.setDataSaId(dataSaId);
    //
    //        // ＲＥの場合、ＲＥ通信状態ＣＤを取得する。
    //        // ＲＥ通信状態ＣＤ＝4:規制中の場合、業務規制状態＝1:規制中を設定する。それ以外はNullとする。
    //        if (dataSakusei.getDataSasbtCd() == DataSasbtCdConstants.RE_EN) {
    //            EXferPosSelectDAO eXferPosSelDao =
    //                new EXferPosSelectDAO(getBusinessComponentContext(), request.getUserId());
    //            List list = (List) eXferPosSelDao.select(conn, dataSakusei);
    //            if (list.size() > 0) {
    //                DataSakuseiBO eXferBO = (DataSakuseiBO)list.get(0);
    //                if (eXferBO.getGyoKiseiSts() == ReTushinCdConstants.REGULATION) {
    //                    dataSakusei.setGyoKiseiSts(GyoKiseiStsConstants.FLAG_ON);
    //                }
    //            }
    //        }
    //
    //        // データ作成要求管理の登録
    //        dataSakuseiInsDao.insert(conn, dataSakusei);
    //
    //        // データ作成要求管理ＩＤを返却する
    //        return dataSaId;
    //
    //    } catch (SQLException e) {
    //        throw new BusinessComponentException(e.getMessage(), e);
    //    }
    //}
    private void insertDataSakusei(DBConnection conn, DataCreateStartRequestBO request,
                    DataCreateStartRequestDetailBO detail, long dataSaId)
                        throws BusinessComponentException {

        DataSakuseiBO dataSakusei = new DataSakuseiBO();
        RequestDataSakuseiInsertDAO dataSakuseiInsDao =
            new RequestDataSakuseiInsertDAO(getBusinessComponentContext(), request.getUserId());

        // データ作成要求者ＩＤ
        dataSakusei.setDataYoukyuId(request.getUserId());
        // データ作成スキーマ名
        dataSakusei.setDataSaNm(request.getSchema());
        // 東西ＯＰＣ識別ＣＤ
        dataSakusei.setOpssbtCd(Integer.parseInt(request.getOpcSbtCd()));
        // データ作成識別ＣＤ
        dataSakusei.setDataSasbtCd(Integer.parseInt(detail.getDataDistingCd()));
        // データ作成対象ＩＤ
        dataSakusei.setDataSatblId(detail.getDataTargetId());
        // データ作成フラグ
        dataSakusei.setDataSaFlg(Integer.parseInt(detail.getDataMakingFlag()));
        // データ作成要求ＩＤ
        dataSakusei.setDataSaId(dataSaId);

        try {

            // ＲＥの場合、ＲＥ通信状態ＣＤを取得する。
            // ＲＥ通信状態ＣＤ＝4:規制中の場合、業務規制状態＝1:規制中を設定する。それ以外はNullとする。
            if (dataSakusei.getDataSasbtCd() == DataSasbtCdConstants.RE_EN) {
                EXferPosSelectDAO eXferPosSelDao =
                    new EXferPosSelectDAO(getBusinessComponentContext(), request.getUserId());
                List list = (List) eXferPosSelDao.select(conn, dataSakusei);
                if (list.size() > 0) {
                    DataSakuseiBO eXferBO = (DataSakuseiBO)list.get(0);
                    if (eXferBO.getGyoKiseiSts() == ReTushinCdConstants.REGULATION) {
                        dataSakusei.setGyoKiseiSts(GyoKiseiStsConstants.FLAG_ON);
                    }
                }
            }

            // データ作成要求管理の登録
            dataSakuseiInsDao.insert(conn, dataSakusei);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] 監視依頼要求を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param request データ作成開始要求電文
     * @param response データ作成開始応答電文
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    private void callMonitorRequest(DBConnection conn,
            DataCreateStartRequestBO request,
            DataCreateStartResponseBO response)
            throws BusinessComponentException, EscapeBusinessComponentException {

        DataCreateStartRequestDetailBO[] dbo = request.getDetailBO();

        // 監視依頼要求のSOAP詳細依頼電文
        MonitorDataCreateRequestDetailBO[] monDtlBoArray =
            new MonitorDataCreateRequestDetailBO[Integer.parseInt(request.getRepeatCount())];

        for (int i = 0; i < Integer.parseInt(request.getRepeatCount()); i++) {
            MonitorDataCreateRequestDetailBO monDtlBo = new MonitorDataCreateRequestDetailBO();
            // データ作成識別ＣＤ
            monDtlBo.setDataDistingCd(dbo[i].getDataDistingCd());
            // データ作成対象ＩＤ
            monDtlBo.setDataTargetId(dbo[i].getDataTargetId());
            monDtlBoArray[i] = monDtlBo;
        }

        MonitorDataCreateRequestBO monReq = new MonitorDataCreateRequestBO();
        // データ作成要求ＩＤ
        monReq.setRequestId(response.getRequestId());
        // ＩＰアドレス
        monReq.setIpAddress(request.getIpAddress());
        // セッションＩＤ＋画面ＩＤ
        monReq.setSessIdFrameId(request.getSessIdFrameId());
        // ユーザＩＤ
        monReq.setUserId(request.getUserId());
        // 繰り返し数
        monReq.setRepeatCount(String.valueOf(request.getRepeatCount()));
        // 東西OPC識別CD
        monReq.setOpcSbtCd(request.getOpcSbtCd());
        // ユーザ名称
        monReq.setUserName(request.getUserName());
        // ユーザ所属会社名
        monReq.setCompanyNm(request.getCompanyNm());
        // ユーザ所属部署名
        monReq.setBusyoNm(request.getBusyoNm());
        // データ作成識別CDとデータ作成対象ID格納対象
        monReq.setDetailBO(monDtlBoArray);

        // 監視依頼要求
        ExecMonitorDataCreateWebBC wbc = new ExecMonitorDataCreateWebBC();
        wbc.execMonitorReqStart(conn, monReq);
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
 * $Log: DataCreateRequestManageBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
