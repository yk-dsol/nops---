package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 診断情報収集二重チェック処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2006/6/14 CWK2-0168 PT2 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/6/14 野崎 啓史 CWK2-0168 PT2 故障対応
 */
public final class CheckInfoCollectDoubleCheckBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoCollectDoubleCheckBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1856";

    /**
     * 実行機能名（処理名）
     */
    private static final String FUNCTION_NAME = "診断情報収集二重チェック処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(CheckInfoCollectDoubleCheckBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "CheckInfoCollectDoubleCheckBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PG_NAME);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CheckInfoCollectDoubleCheckBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public CheckInfoCollectDoubleCheckBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                throws BusinessComponentException, EscapeBusinessComponentException {

        CheckGetReqBO req = (CheckGetReqBO)context.get(CheckGetReqBO.PARAM_KEY);

        CheckInfoCollectLogUtil.writeStartLog(FUNCTION_NAME, req.getUserId());

    }

    /**
     * <p>[概 要] 診断情報収集二重チェック処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                throws BusinessComponentException, EscapeBusinessComponentException {

        // 診断取得依頼取得
        CheckGetReqBO reqBO = (CheckGetReqBO)context.get(CheckGetReqBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("診断取得依頼：" + reqBO);
        }

        // DBコネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        try {

// CWK2-0168PT2 修正開始
//            for (int i = 0; i < reqBO.getGroupList().length; i++) {
//
//                CheckGetReqGroup group = reqBO.getGroupList()[i];
                  CheckGetReqGroup group = reqBO.getGroupList()[((Integer)context
                          .get(CheckInfoCollectAlarmInfoAcceptBT.GROUPINDEXKEY)).intValue()];
// CWK2-0168PT2 修正終了
                // 診断採取要求中チェック
                if (isRequest(conn, group.getSotiId())) {
                    // 診断採取要求中の場合
                    if (MHH.isDebug()) {
                        MHH.debug("診断採取要求中 監視装置ID：" + group.getSotiId());
                    }
                    // 要求可否を「否」に設定
                    group.setReqFlg(CheckGetReqGroup.REQ_FLG_NG);

                } else {
                    // 診断採取要求中でない場合
                    // 診断情報取得依頼登録
                    insertCheckInfoGetReq(conn, group);
                }
// CWK2-0168PT2 削除開始
//            }
// CWK2-0168PT2 削除終了
        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }

    /**
     * <p>[概 要] 診断採取要求中かどうかをチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @return 診断採取要求中の場合はtrue、そうでない場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isRequest(DBConnection conn, String sotiId) throws SQLException {

        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(sotiId);

        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        int count = SimpleSQLExecuter.selectCount(conn, "E_SINDAN_REQ", where, hint);

        return (count > 0);

    }

    /**
     * <p>[概 要] 診断情報取得依頼テーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param group 診断情報取得依頼の繰り返し部
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertCheckInfoGetReq(DBConnection conn, CheckGetReqGroup group) throws SQLException {

        InsertClause insert = new InsertClause();
        insert.stringColumn("A_SOTI_ID").setValue(group.getSotiId());
        insert.timestampColumn("A_DI_HASSEI_MDT").setValue(group.getDiHasseiMdt());
        insert.intColumn("A_DT_DI_FLG").setValue(group.getDtDiFlg());
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);

        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        SimpleSQLExecuter.insert(conn, "E_SINDAN_REQ", insert, hint);

    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                throws BusinessComponentException, EscapeBusinessComponentException {

        CheckGetReqBO req = (CheckGetReqBO)context.get(CheckGetReqBO.PARAM_KEY);

        CheckInfoCollectLogUtil.writeEndLog(FUNCTION_NAME, req.getUserId());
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
 * $Log: CheckInfoCollectDoubleCheckBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
