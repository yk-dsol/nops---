package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.initinfogetreqrequest;

import java.sql.SQLException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
// CWK2-0118 FC 削除行
//import jp.co.ntt_f.ops.common.constants.DataSakbnCdConstants;
import jp.co.ntt_f.ops.common.constants.DataSasbtCdConstants;
import jp.co.ntt_f.ops.common.constants.GyoKiseiStsConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// CWK2-0085 MA 追加行
import jp.co.ntt_f.ops.common.constants.ReSbtCdConstants;
import jp.co.ntt_f.ops.message.eis.node.InitInfoGetReqRequestBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
// CWK2-0085 MA 追加開始
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.rgltmsgmkng.EXferSbtCdBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.rgltmsgmkng.EXferSbtCdSelectDAO;
// CWK2-0085 MA 追加終了
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.mediationcomm.MsgSendReqMediationBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageKeyConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 初期情報取得要求依頼処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/06/05 CWK2-0118 FC 対応。
 *            2006/10/06 CWK2-0085 MA 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瓦葺 圭介
 * @author 2006/06/05 鈴木 加奈 CWK2-0118 FC 故障対応
 * @author 2006/10/06 鈴木 加奈 CWK2-0085 MA 故障対応
 */
public class InitInfoGetReqRequestBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitInfoGetReqRequestBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(InitInfoGetReqRequestBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期情報取得要求依頼処理";

    /**
     * 不正電文受信のメッセージIDです。
     */
    private static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "InitInfoGetReqRequestBC";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public InitInfoGetReqRequestBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 初期情報取得要求依頼を実行します。</p>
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

        DataSakuseiBO request = (DataSakuseiBO)context.get(
                DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);

        // データ作成識別CD≠REの場合は当該処理を終了する。
        if (request.getDataSasbtCd() != DataSasbtCdConstants.RE_EN) {
            if (MHH.isDebug()) {
                MHH.debug("■ 処理終了（データ作成識別CD≠RE）");
            }
            return;
        }

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 業務規制中の場合 または 情報転送装置追加の場合
        if (getGyoKiseiSts(conn, request) == GyoKiseiStsConstants.FLAG_ON
                || getInitInfoReq(conn, request) == 0) {

            // CWK2-0085 MA 追加開始
            if (getReSbtCd(conn, request) == ReSbtCdConstants.ELCE) {
                if (MHH.isDebug()) {
                    MHH.debug("■処理対象ＲＥのＲＥ種別がＥＬＣＥの為、当処理を終了します。");
                }
                return;
            }
            // CWK2-0085 MA 追加終了

            InitInfoGetReqRequestSelectDAO dao
                = new InitInfoGetReqRequestSelectDAO(request.getUserId());

            try {

                Iterator it = dao.select(conn, request).iterator();
                if (it.hasNext()) {
                    InitInfoGetReqRequestBO bo = (InitInfoGetReqRequestBO)it.next();
                    // 東西OPC識別CD
                    bo.setOpcSbtCd(new OpcSbtCd(request.getOpcSbtCd()));
                    // 送信元機能ID
                    bo.setSenderFunctionId(
                            new SenderFunctionId(FunctionConstants.DATA_REFLECT_ID));
                    // 送信元機能名
                    bo.setSenderFunctionName(
                            new SenderFunctionName(FunctionConstants.DATA_REFLECT_NM));
                    context.put(SendMessageKeyConstants.MEDIATION_SEND_MSG_KEY, bo);
                    if (MHH.isDebug()) {
                        MHH.debug("◆◆◆初期情報取得要求依頼電文: " + bo.toString());
                    }
                    MsgSendReqMediationBC bc = new MsgSendReqMediationBC(context);
                    bc.action();
                }

            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }

    /**
     * <p>[概 要] 不正電文受信時のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    public static void writeErrorLogMsg(String functionName, String userId) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_ABNORMAL_MSG_RECEIPT);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] データ作成要求管理テーブルを検索し、業務規制状態を取得します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param dbo データ作成BO
     * @return 業務規制状態
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     */
    private int getGyoKiseiSts(DBConnection conn, DataSakuseiBO dbo)
        throws BusinessComponentException, EscapeBusinessComponentException {
        /*
         * -- SQLイメージ
         * SELECT A_GYO_KISEI_STS   -- 業務規制状態 num(1)
         *   FROM E_DATA_SAKUSEI    -- データ作成要求管理テーブル
         *  WHERE A_DATA_SAKUSEI_ID = ? -- データ作成要求管理ID num(16)
         */
        SelectClause select = new SelectClause();
        select.column("A_GYO_KISEI_STS"); // 業務規制状態 num(1)
        WhereClause where = new WhereClause();
        where.longColumn("A_DATA_SAKUSEI_ID").equal(dbo.getDataSakuseiId()); // データ作成要求管理ID num(16)
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
        List result;
        try {
            result = (List)SimpleSQLExecuter.select(
                    conn, "E_DATA_SAKUSEI", select, where, hint);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // レコードなしの場合
        if (result == null || result.isEmpty()) {
            if (MHH.isDebug()) {
                MHH.debug("業務規制状態=[レコードなし]");
            }
            return NullValueConstants.INT_NULL;
        }

        // 検索結果取得
        Map row = (Map)result.get(0);
        // 業務規制状態
        Number gyoKiseiSts = (Number)row.get("A_GYO_KISEI_STS");
        if (MHH.isDebug()) {
            MHH.debug("業務規制状態=[" + gyoKiseiSts + "]");
        }
        if (gyoKiseiSts == null) {
            return NullValueConstants.INT_NULL;
        }
        return gyoKiseiSts.intValue();
    }

    /**
     * <p>[概 要] データ反映更新イベントテーブルを検索し、初期情報要求の要否を取得します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param dbo データ作成BO
     * @return 初期情報要求の要否
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     */
    private int getInitInfoReq(DBConnection conn, DataSakuseiBO dbo)
        throws BusinessComponentException, EscapeBusinessComponentException {
        // 2006/06/05 CWK2-0118 FC 修正開始
        /*
         * -- SQLイメージ
         * SELECT COUNT(*)
         *   FROM E_DATA_SA_EVENT               -- データ反映更新イベントテーブル
         *  WHERE A_DATA_SAKUSEI_ID = ?         -- データ作成要求管理ID num(16)
         *    AND A_DATA_SAKBN_CD in (218, 212, 216)         -- データ反映区分CD num(3)
         */
//        WhereClause where = new WhereClause();
//        where.longColumn("A_DATA_SAKUSEI_ID").equal(dbo.getDataSakuseiId());    // データ作成要求管理ID num(16)
//        where.longColumn("A_DATA_SAKBN_CD").in(new long[]{
//                DataSakbnCdConstants.DEL_CENTERCONNECTEQUIP,
//                DataSakbnCdConstants.ADD_CENTERCONNECTEQUIP,
//                DataSakbnCdConstants.DEL_INFOTRANSEQUIP});  // データ反映区分CD num(3)
//        HintClause hint = new HintClause();
//        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
//        int count = 0;
//        try {
//            count = SimpleSQLExecuter.selectCount(conn, "E_DATA_SA_EVENT", where, hint);
//        } catch (SQLException e) {
//            throw new BusinessComponentException(e.getMessage(), e);
//        }

        EDataSaEventSelectDAO selDao = new EDataSaEventSelectDAO(dbo.getUserId());
        List list = null;
        try {
            list = (List)selDao.select(conn, dbo);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        int count = ((Integer)list.get(0)).intValue();
        if (MHH.isDebug()) {
            MHH.debug("初期情報要求の要否=[" + count + "]");
        }
        // 2006/06/05 CWK2-0118 FC 修正終了

        return count;
    }

    /**
     * <p>[概 要] 情報転送装置テーブルを検索し、ＲＥ種別を取得します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0085 MA 対応により追加。</p>
     * @param conn コネクション
     * @param dbo データ作成BO
     * @return ＲＥ種別
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private int getReSbtCd(DBConnection conn, DataSakuseiBO dbo)
            throws BusinessComponentException {
        EXferSbtCdSelectDAO xferSbtSelectDao = new EXferSbtCdSelectDAO(dbo.getUserId());
        List reSbtCdList;
        try {
            reSbtCdList = (List)xferSbtSelectDao.select(conn, dbo);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        int reSbtCd = NullValueConstants.INT_NULL;
        if (!reSbtCdList.isEmpty()) {
            reSbtCd = ((EXferSbtCdBO)reSbtCdList.get(0)).getResbtCd().intValue();
        }
        if (MHH.isDebug()) {
            MHH.debug("ＲＥ種別 = [" + reSbtCd + "]");
        }

        return reSbtCd;
    }

}

/*
 * $Log: InitInfoGetReqRequestBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */