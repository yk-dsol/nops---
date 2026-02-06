package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.unittotal;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.AbstractEquipStatManageBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.EquipStatManageDistrbBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdDeleteReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdDeleteReqBO;
// CWK2-0146MA 削除行
//import jp.co.ntt_f.ops.operation.mdb.equipinfoget.opestatinfochg.opestatinfochg.OpeStatInfoReqBO;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.opestatinfochg.unittotal.UnitTotalCompBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] ユニット集計完了受付ビジネスコンポーネントです。</p>
 * <p>[詳 細] ユニット集計完了受付処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/14 CWK2-0097 対応。
 *            2005/12/08 CWK2-0097 PT 対応。
 *            2005/12/19 CWK2-0352 PT 対応。
 *            2006/09/14 CWK2-0146 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/09/14 野崎 啓史 CWK2-0146 MA 故障対応
 */
public final class UnitTotalCompAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UnitTotalCompAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ユニット集計完了受付処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "C0502";

    /**
     * ユニットの画面IDです。
     */
    private static final String UNIT_GAMEN_ID = "C050200000000";

    /**
     * 劣化の画面IDです。
     */
    private static final String LOST_GAMEN_ID = "C050300000000";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(UnitTotalCompAcceptBC.class);

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "UnitTotalCompAcceptBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public UnitTotalCompAcceptBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログ、サーバ実行ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[]
            {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] ユニット集計完了受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {
        // ユニット集計完了電文を受信します。
        UnitTotalCompBO unitTotalCompBO = (UnitTotalCompBO) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("ユニット集計完了電文：" + unitTotalCompBO.toString());
        }
        try {
            // DBコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            // 運転状態グループID
            long untngId = unitTotalCompBO.getUntngId();
            // 要求管理ID取得
            Iterator it = getYoukyukId(conn, untngId);
            HashMap data = null;
            long youkyuId = NullValueConstants.LONG_NULL;
            String sotiId = null;
            if (it.hasNext()) {
                data = (HashMap) it.next();
                youkyuId = ((BigDecimal) data.get("A_YOUKYUK_ID")).longValue();
                sotiId = data.get("A_SOTI_ID").toString();
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("要求管理ID取得失敗");
                }
                return;
            }

            // 運転状態グループID削除要求を編集します。
            OpeStatGroupIdDeleteReqBO opeReqBO = new OpeStatGroupIdDeleteReqBO(
                            unitTotalCompBO);
            opeReqBO.setMessageId(null);
            opeReqBO.setSenderFunctionId(FUNCTION_ID);
            opeReqBO.setSenderFunctionName(FUNCTION_NAME);
            opeReqBO.setYoukyuSbt(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
            opeReqBO.setProcSbt(AbstractEquipStatManageBO.PROCSBT_DELETE);
            opeReqBO.setGamenId(UNIT_GAMEN_ID);
            opeReqBO.setUntngId(untngId);
            opeReqBO.setYoukyukId(youkyuId); // 要求管理ID
            if (MHH.isDebug()) {
                MHH.debug("運転状態グループID削除要求：" + opeReqBO.toString());
            }
            // コンポーネントコンテキストに依頼電文セット
            context.put(OpeStatGroupIdDeleteReqBO.PARAM_KEY, opeReqBO);
            EquipStatManageDistrbBC equipStatManageDistrbBC = new EquipStatManageDistrbBC(
                            context);
            equipStatManageDistrbBC.action();
            OpeStatGroupIdDeleteReplyBO opeReplyBO = (OpeStatGroupIdDeleteReplyBO) context
                            .get(OpeStatGroupIdDeleteReplyBO.PARAM_KEY);
            if (MHH.isDebug()) {
                MHH.debug("運転状態グループID削除応答受信：" + opeReplyBO.toString());
            }

// CWK2-0146MA 削除開始
//            OpeStatInfoReqBO sendBo = null;
//            // 運転状態グループＩＤ削除応答・処理結果が“他に要求中”の場合
//            if (opeReplyBO.getProcResult() == OpeStatGroupIdDeleteReplyBO.PROCRESULT_DEMANDING) {
//                // 運転状態情報要求編集
//                sendBo = new OpeStatInfoReqBO(unitTotalCompBO);
//                sendBo.setUntngId(unitTotalCompBO.getUntngId());
//                sendBo.setSotiId(sotiId);
//                sendBo.setSenderFunctionId(FUNCTION_ID);
//                sendBo.setSenderFunctionName(FUNCTION_NAME);
//
//            // 運転状態グループＩＤ削除応答・処理結果が“他に要求中”の以外場合
//            } else {
//
//                // 劣化試験取得要求取得
//                long lostUntngId = getLostTestGetReq(conn, sotiId);
//                if (lostUntngId != NullValueConstants.LONG_NULL) {
//                    // 運転状態情報要求編集
//                    sendBo = new OpeStatInfoReqBO(unitTotalCompBO);
//                    sendBo.setUntngId(lostUntngId);
//                    sendBo.setSotiId(sotiId);
//                    sendBo.setSenderFunctionId(FUNCTION_ID);
//                    sendBo.setSenderFunctionName(FUNCTION_NAME);
//
//                // 取得できなかった場合
//                } else {
//
//                    // 処理を終了する
//                    return;
//                }
//            }
//
//            if (sendBo != null) {
//                if (MHH.isDebug()) {
//                    MHH.debug("運転状態情報要求電文：" + sendBo.toString());
//                }
//                // 送信処理へのパラメータを設定
//                context.put(OpeStatInfoReqBO.MESSAGE_ID, sendBo);
//            }
// CWK2-0146MA 削除終了
        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 要求管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param untngId 運転状態グループID
     * @return 要求管理ID
     * @throws SQLException DBエラー
     */
    private static Iterator getYoukyukId(DBConnection conn, long untngId) throws SQLException {
        WhereClause where = new WhereClause();
        SelectClause selClause = new SelectClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        // 項目
        selClause.column("A_YOUKYUK_ID");
        selClause.column("A_SOTI_ID");
        // 検索条件
        where.longColumn("A_UNTNG_ID").equal(untngId);
        where.stringColumn("A_GAMEN_ID").equal(UNIT_GAMEN_ID);
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_REQUEST", selClause, where,
                        hintClauseSel).iterator();

        return it;
    }

    /**
     * <p>[概 要] 劣化試験取得要求を取得します。</p>
     * <p>[詳 細] 要求管理・監視装置ＩＤより、劣化試験取得要求が存在するかをチェックします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @return 要求管理ID
     * @throws SQLException DBエラー
     */
    private static long getLostTestGetReq(DBConnection conn, String sotiId) throws SQLException {
        WhereClause where = new WhereClause();
        SelectClause selClause = new SelectClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setAccessPath("INDEX(E_REQUEST E_REQUEST_N6)");
        hintClauseSel.setComment(HINT_SEL);
        // 項目
        selClause.column("A_UNTNG_ID");
        // 検索条件
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        where.stringColumn("A_GAMEN_ID").equal(LOST_GAMEN_ID);
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_REQUEST", selClause, where, hintClauseSel).iterator();

        HashMap data = null;
        long untngId = NullValueConstants.LONG_NULL;
        if (it.hasNext()) {
            data = (HashMap) it.next();
            untngId = ((BigDecimal) data.get("A_UNTNG_ID")).longValue();
        } else {
            if (MHH.isDebug()) {
                MHH.debug("劣化試験取得要求取得失敗");
            }
        }

        return untngId;
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[]
            {FUNCTION_NAME});
        infoLogHelper.writeLog();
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
 * $Log: UnitTotalCompAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
