package jp.co.ntt_f.ops.operation.common.bizcomponent.ssobrowsergetopc;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.common.SsoBrowserGetOpcSbtCdReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.common.SsoBrowserGetOpcSbtCdReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.common.bizcomponent.utihonkoseisrch.OpcKbnGetDAO;
import jp.co.ntt_f.ops.operation.common.bizcomponent.utihonkoseisrch.OpcKbnSrchBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 東西OPC識別CD検索コンポーネントです。</p>
 * <p>[詳 細] 東西OPC識別CD検索処理を行うクラスです。</p>
 * <p>[備 考] 東西OPC識別CD検索トランザクションクラスから呼び出されます。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/12/04 III-V1-5-11 新規。</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * 
 * @author 2017/12/04 陳 ろ III-V1-5-11 初版
 */
public class SsoBrowserGetOpcBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "東西OPC識別CD検索処理";

    /**
     * 東西OPC識別CDの取得が異常の場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String GET_OPC_ERROR = "LZ00128";

    /**
     * 東西OPC識別CDの取得が異常の場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_GET_OPC_ERROR = "CZ00132";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(SsoBrowserGetOpcBC.class);

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "SsoBrowserGetOpcBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SsoBrowserGetOpcBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("東西OPC識別CD検索処理を開始します。");
        }

        // 画面からの要求
        SsoBrowserGetOpcSbtCdReqMsgBO req = (SsoBrowserGetOpcSbtCdReqMsgBO) context
                .get(ICsMessage.REQUEST_MESSAGE_KEY);

        // 応答電文取得
        SsoBrowserGetOpcSbtCdReplyMsgBO res = (SsoBrowserGetOpcSbtCdReplyMsgBO) context
                .get(ICsMessage.RESPONSE_MESSAGE_KEY);
        try {
            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 分岐タイプを取得
            int branchType = req.getBranchType();
            // 検索条件を取得
            String searchCriteria = req.getSearchCriteria();
            // 東西OPC識別CDを取得
            int opcSbtCd = NullValueConstants.INT_NULL;
            if (branchType == SsoBrowserGetOpcSbtCdReqMsgBO.EIGYO_CD) {
                opcSbtCd = getOpcByEigyoCd(req, conn);
            } else if (branchType == SsoBrowserGetOpcSbtCdReqMsgBO.SITEN_CD) {
                opcSbtCd = getOpcBySitenCd(searchCriteria, conn);
            } else if (branchType == SsoBrowserGetOpcSbtCdReqMsgBO.BILL_ID) {
                opcSbtCd = getOpcByBillId(searchCriteria, conn);
            }

            if (opcSbtCd == OpsSbtCdConstants.EAST
                    || opcSbtCd == OpsSbtCdConstants.WEST) {
                res.setOpcSbtCd(opcSbtCd);
                res.setProcessResult(ProcessResultConstants.NORMAL);
                res.setErrorCode(SsoBrowserGetOpcSbtCdReplyMsgBO.NORMAL);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
            } else {
                // エラー出力
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(req.getUserId());
                logHelper.setMessageId(GET_OPC_ERROR);
                logHelper.writeLog();

                // エラー情報を結果電文へ格納
                res.setDialogMessageId(C_GET_OPC_ERROR);
                res.setDialogMessage(
                        MessageHandlerUtil.getMessage(C_GET_OPC_ERROR));
                res.setProcessResult(ProcessResultConstants.ERROR);
                res.setErrorCode(SsoBrowserGetOpcSbtCdReplyMsgBO.OPC_ERROR_CD);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();
            }

            if (MHH.isDebug()) {
                MHH.debug("東西OPC識別CD検索処理を終了しました。");
            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }


    /**
     * <p>[概 要] ブロック支店CDで東西OPC識別CDを検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 東西OPC識別CD検索要求
     * @param conn DBコネクション
     * 
     * @return 東西OPC識別CD
     * @throws SQLException データベースアクセス異常の場合
     */
    private int getOpcByEigyoCd(SsoBrowserGetOpcSbtCdReqMsgBO req, DBConnection conn)
            throws SQLException {

        // 東西ＯＰＣ識別ＣＤ検索条件格納オブジェクトを生成
        OpcKbnSrchBO opcKbnSrchBO = new OpcKbnSrchBO();

        // 検索条件を取得
        String searchCriteria = req.getSearchCriteria();
        // 検索条件格納
        opcKbnSrchBO.setEigyoCd(Integer.parseInt(searchCriteria));

        // 東西ＯＰＣ識別ＣＤ取得処理実行
        OpcKbnGetDAO opcKbnGetDAO = new OpcKbnGetDAO(req.getUserId());
        List list = (List) opcKbnGetDAO.select(conn, opcKbnSrchBO);

        int opcSbtCd = NullValueConstants.INT_NULL;
        if (list.size() > 0) {
            // 該当データ有り
            opcSbtCd = ((BigDecimal) list.get(0)).intValue();
        }

        return opcSbtCd;
    }

    /**
     * <p>[概 要] ブロック支店CDで東西OPC識別CDを検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param sitenCd ブロック支店CD
     * @param conn DBコネクション
     * 
     * @return 東西OPC識別CD
     * @throws SQLException データベースアクセス異常の場合
     */
    private int getOpcBySitenCd(String sitenCd, DBConnection conn) throws SQLException {

        // 東西OPC識別CDを取得
        WhereClause where = new WhereClause();
        SelectClause selClause = new SelectClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);

        // 取得項目
        // 東西OPC識別CD
        selClause.column("A_OPSSBT_CD");
        // 検索条件
        // 現用フラグが"1"
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        // ブロック支店CD
        where.intColumn("A_SITEN_CD").equal(Integer.parseInt(sitenCd));

        // 処理実行
        Iterator it = SimpleSQLExecuter
                .select(conn, "E_SITEN", selClause, where, hintClauseSel).iterator();

        // 東西OPC識別CDの検索結果を返却
        int opcSbtCd = NullValueConstants.INT_NULL;
        if (it.hasNext()) {
            // 該当データ有り
            HashMap data = (HashMap) it.next();
            opcSbtCd = ((BigDecimal) data.get("A_OPSSBT_CD")).intValue();
        }

        return opcSbtCd;
    }

    /**
     * <p>[概 要] ビルIDで東西OPC識別CDを検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param billId ビルID
     * @param conn DBコネクション
     * 
     * @return 東西OPC識別CD
     * @throws SQLException データベースアクセス異常の場合
     */
    private int getOpcByBillId(String billId, DBConnection conn) throws SQLException {

        // 東西OPC区分情報取得
        WhereClause where = new WhereClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);

        // 検索条件
        // 現用フラグが"1"
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        // ビルID
        where.stringColumn("A_BILL_ID").equal(billId);

        // 東スキーマで処理実行
        int count = SimpleSQLExecuter.selectCount(conn, "EAST.E_KIKIBILL", where,
                hintClauseSel);

        int opcSbtCd = NullValueConstants.INT_NULL;
        if (count == 0) {
            // 西スキーマで処理実行
            count = SimpleSQLExecuter.selectCount(conn, "WEST.E_KIKIBILL", where,
                    hintClauseSel);
            if (count != 0) {
                opcSbtCd = OpsSbtCdConstants.WEST;
            }
        } else {
            opcSbtCd = OpsSbtCdConstants.EAST;
        }

        return opcSbtCd;
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log$
 */
