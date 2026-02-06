package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Iterator;


import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
//CWK2-0023SP 追加開始
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0023SP 追加終了
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.EquipStatManageDistrbBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RegIntMeasManageIdDeleteReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RegIntMeasManageIdDeleteReqGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 定間隔計測終了要求処理コンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/31 CWK2-0112 SI4 対応。
 *            2006/04/18 伊藤正顕 CWK2-0023SP対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福島 徹
 * @author 2006/3/31 梅崎 聡 CWK2-0112 SI4 SQL改善
 * @author 2006/04/18 伊藤正顕 CWK2-0023SP 故障改修
 */
public final class RegIntMeasEndReqBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasEndReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定間隔計測終了要求処理";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "RegIntMeasEndReqBC";

    /**
     * ヒント句（検索）です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RegIntMeasEndReqBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RegIntMeasEndReqBC(BusinessComponentContext context) {

        super(context);
    }


    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(RegIntMeasDispEndReqMsgBO.PARAM_KEY);

        // サーバ実行ログ（要求）
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId(RegIntMeasDispOutsdConnectConstants.INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();

    }

    /**
     * <p>[概 要] 定間隔計測終了要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // クライアント要求電文の取得
            AbstractCsMessage req = (AbstractCsMessage) context
                            .get(RegIntMeasDispEndReqMsgBO.PARAM_KEY);

            // 定間隔計測表示終了要求電文の取得
            RegIntMeasDispEndReqMsgBO msgBO = (RegIntMeasDispEndReqMsgBO)context.get(
                            RegIntMeasDispEndReqMsgBO.PARAM_KEY);
            // 定間隔計測管理ID取得処理
            List groupList = selectReqManage(conn, msgBO);
            if (!groupList.isEmpty()) {
                // 定間隔計測管理IDが存在する場合

                RegIntMeasManageIdDeleteReqBO deleteReqBO = new RegIntMeasManageIdDeleteReqBO(req);
                deleteReqBO.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);
                deleteReqBO.setProcSbt(RegIntMeasManageIdDeleteReqBO.PROCSBT_DELETE);
                deleteReqBO.setGamenId(msgBO.getGamenId());
                deleteReqBO.setGroup((RegIntMeasManageIdDeleteReqGroup[])groupList.toArray(
                                new RegIntMeasManageIdDeleteReqGroup[groupList.size()]));

                RegIntMeasDispOutsdConnectUtil.setInformation(deleteReqBO, this);
                context.put(RegIntMeasManageIdDeleteReqBO.PARAM_KEY, deleteReqBO);

                // ログ出力
                if (MHH.isDebug()) {
                    MHH.debug("定間隔計測終了要求電文 [ " + deleteReqBO.toString() + " ]");
                }

                // 設備状態管理機能 設備状態管理振分処理へ
                EquipStatManageDistrbBC equipStatManageDistrbBC = new EquipStatManageDistrbBC(context);

                equipStatManageDistrbBC.action();

            }

            // 定間隔計測表示終了応答電文を設定
            RegIntMeasDispEndReplyMsgBO replyMsgBO = new RegIntMeasDispEndReplyMsgBO(req);
            // 処理結果に「正常」を設定
            replyMsgBO.setProcessResult(ProcessResultConstants.NORMAL);

            RegIntMeasDispOutsdConnectUtil.setInformation(replyMsgBO, this);

            // コンポーネントコンテキストへ定間計測表示終了応答電文を設定
            context.put(RegIntMeasDispEndReplyMsgBO.PARAM_KEY, replyMsgBO);
            if (MHH.isDebug()) {
                MHH.debug("定間隔計測表示終了応答電文 [ " + replyMsgBO.toString() + " ]");
            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }

    /**
     * <p>[概 要] 要求管理テーブルを検索します。</p>
     * <p>[詳 細] 定間隔計測表示終了要求電文を基に要求管理テーブルを検索し、
     *            定間隔計測管理IDを取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBO 定間隔計測終了要求電文
     * @return 定間隔計測管理ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private List selectReqManage(DBConnection conn, RegIntMeasDispEndReqMsgBO reqBO)
                                                        throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("要求管理検索処理 開始");
        }
        HintClause hintClauseSel = new HintClause();
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();

        hintClauseSel.setAccessPath("INDEX(E_REQUEST E_REQUEST_N2)");
        hintClauseSel.setComment(HINT_SEL);

        // 検索条件

        // 保守WEB識別フラグを判定
        if (reqBO.getHwebFlg() == HWebFlgConstants.FLAG_OFF) {
            // 「設備監視」の場合

            where.stringColumn("A_TERM_ID").equal(reqBO.getTermId());       // 端末管理IDを設定
            // CWK2-0112 SI4 修正開始
//          where.stringColumn("A_GAMEN_ID").equal(reqBO.getGamenId());     // 画面IDを設定
            // CWK2-0112 SI4 修正終了
        } else {
            // 「保守支援Web」の場合

            where.stringColumn("A_SESSION_ID").equal(reqBO.getSessionId()); // セッションIDを設定
        }
        // CWK2-0112 SI4 修正開始
        where.stringColumn("A_GAMEN_ID").equal(reqBO.getGamenId());     // 画面IDを設定
        // CWK2-0112 SI4 修正終了
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REG_INT_MEASUREMENT);
                                                                            // 要求種別CDを設定
        // 取得項目
        selClause.column("A_TEIKAN_KID");           // 定間隔計測管理ID
        Iterator it = SimpleSQLExecuter.select(conn, "E_REQUEST", selClause, where, hintClauseSel).iterator();

        // このメソッドからの戻り値
        List result = new ArrayList();
        while (it.hasNext()) {
            // 取得結果分、定間隔管理IDを取得
            HashMap row = (HashMap) it.next();
            RegIntMeasManageIdDeleteReqGroup group = new RegIntMeasManageIdDeleteReqGroup();
            //CWK2-0023SP 修正開始
            //group.setTeikanKid(((BigDecimal)row.get("A_TEIKAN_KID")).longValue());
            Object teikanKid = row.get("A_TEIKAN_KID");
            if (teikanKid == null) {
                group.setTeikanKid(NullValueConstants.LONG_NULL);
            } else {
                group.setTeikanKid(((BigDecimal)teikanKid).longValue());
            }
            //CWK2-0023SP 修正終了
            result.add(group);
        }

        // 検索結果を返却
        return result;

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
                        .get(RegIntMeasDispEndReqMsgBO.PARAM_KEY);

        // サーバ実行ログ（結果）
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId(RegIntMeasDispOutsdConnectConstants.INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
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
 * $Log: RegIntMeasEndReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
