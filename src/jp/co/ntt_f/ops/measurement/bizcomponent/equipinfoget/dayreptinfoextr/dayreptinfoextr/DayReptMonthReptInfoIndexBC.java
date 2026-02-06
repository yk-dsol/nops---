package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.dayreptinfoextr;

import java.sql.SQLException;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.SimpleSQLExecuterUtil;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 日報／月報情報索引処理クラスです。</p>
 * <p>[詳 細] 日報／月報情報索引処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/14 CWK2-0081 PT 対応。
 *            2006/08/24 CWK2-0091 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福島 徹
 * @author 2006/08/24 野崎 啓史 CWK2-0091 FC2 故障対応
 */
final class DayReptMonthReptInfoIndexBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DayReptMonthReptInfoIndexBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(DayReptMonthReptInfoIndexBC.class);

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "DayReptMonthReptInfoIndexBC";

    /**
     * 日報／月報情報索引処理の実行処理名です。
     */
    private static final String FUNCTION_NAME = "日報／月報情報索引処理";

    /**
     * ヒント句（登録）です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PGNAME);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DayReptMonthReptInfoIndexBC() {

        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DayReptMonthReptInfoIndexBC(BusinessComponentContext context) {

        super(context);
    }

    /**
     * <p>[概 要]日報／月報情報索引処理を行います。</p>
     * <p>[詳 細] 処理区分が「索引・日報記録（新規）（有効）」、「索引・日報記録（新規）（無効）」、
     *            「索引（新規）」の場合、日報／月報情報索引の登録を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 取得依頼受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 取得依頼受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 日報／月報情報索引要求を取得
        DayReptMonthReptInfoIndexReqBO reqBO = (DayReptMonthReptInfoIndexReqBO)
                                                   context.get(DayReptMonthReptInfoIndexReqBO.PARAM_KEY);

        try {

            // DBコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            if (MHH.isDebug()) {
                MHH.debug("日報／月報情報索引要求[" + reqBO.toString() + "]");
            }

            int procDiv = reqBO.getProcDiv();
            if (procDiv == DayReptInfoExtrConstants.INDEX_DAYREPTREC_ENTRY_VALID
                || procDiv == DayReptInfoExtrConstants.INDEX_DAYREPTREC_ENTRY_INVALID
                || procDiv == DayReptInfoExtrConstants.INDEX_ENTRY
                || procDiv == DayReptInfoExtrConstants.INDEX_DAYREPT_ENTRY_SAKUIN_USE) {
                // 処理区分が「索引・日報記録（新規）（有効）」、「索引・日報記録（新規）（無効）」、
                // 「索引（新規）」の場合

                // 日報／月報情報索引登録処理呼出
                insertDayReptMonthReptInfoIndex(conn, reqBO);
            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }

    /**
     * <p>[概 要] 日報／月報情報索引を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBO 日報・月報情報索引登録要求
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertDayReptMonthReptInfoIndex(DBConnection conn, DayReptMonthReptInfoIndexReqBO reqBO)
                    throws SQLException {

        HintClause hintClauseIns = new HintClause();
        hintClauseIns.clear();
        hintClauseIns.setComment(HINT_INS);

        // 日報／月報情報索引IDをシーケンスから取得
        final long nigeSakuinId = OracleSequenceGenerator.nextLongValue(conn,
                                                    "A_NIGE_SAKUIN_ID_SEQ");
        InsertClause insClause = new InsertClause();

        insClause.longColumn("A_NIGE_SAKUIN_ID").setValue(nigeSakuinId);
        if (MHH.isDebug()) {
            MHH.debug(" nigeSakuinId [ " + nigeSakuinId + " ]");
        }
        // 日報月報記録索引IDを設定
        insClause.longColumn("A_NIPPO_SAKUIN_ID").setValue(reqBO.getNippoSakuinId());
        // ブロック支店を設定
        insClause.intColumn("A_SITEN_CD").setValue(reqBO.getSitenCd());
        // 県域支店CD
        insClause.intColumn("A_EIGYO_CD").setValue(reqBO.getEigyoCd());
        // サービスセンタCDを設定
        insClause.intColumn("A_SC_CD").setValue(reqBO.getScCd());
        // ビルIDを設定
        insClause.stringColumn("A_BILL_ID").setValue(reqBO.getBillId());
        // ビル履歴IDを設定
        insClause.longColumn("A_BILL_RID").setValue(reqBO.getBillRid());
        // 設置フロアCDを設定
        insClause.intColumn("A_FLOOR_CD").setValue(reqBO.getFloorCd());
        // 設置フロア名称を設定
        insClause.stringColumn("A_FLOOR_NM").setValue(reqBO.getFloorNm());
        // 監視装置IDを設定
        insClause.stringColumn("A_SOTI_ID").setValue(reqBO.getSotiId());
        // 監視装置履歴IDを設定
        insClause.longColumn("A_KSOUCHI_RID").setValue(reqBO.getKsouchiRid());
        // 資産管理会社履歴ID（ビル）を設定
        SimpleSQLExecuterUtil.setLongNull(insClause, "A_SISNKAI_BK_RID", reqBO.getSisnkaiBkRid());
        // 資産管理会社CD（装置）を設定
        insClause.intColumn("A_SISNKAI_SO_CD").setValue(reqBO.getSisnkaiSoCd());
        // 資産管理会社履歴ID（装置）を設定
        insClause.longColumn("A_SISNKAI_SO_RID").setValue(reqBO.getSisnkaiSoRid());
        // 資産管理事業本部CDを設定
        SimpleSQLExecuterUtil.setLongNull(insClause, "A_SISNJGHB_CD", reqBO.getSisnjghbCd());
        // 資産管理事業部CDを設定
        SimpleSQLExecuterUtil.setLongNull(insClause, "A_SISNJGBU_CD", reqBO.getSisnjgbuCd());
        // 資産管理事業所CDを設定
        insClause.longColumn("A_SISNJGSH_CD").setValue(reqBO.getSisnjgshCd());
        // 計測端子番号を設定
        insClause.intColumn("A_KEISOKU_NO").setValue(reqBO.getKeisokuNo());
        // 計測内容CDを設定
        SimpleSQLExecuterUtil.setLongNull(insClause, "A_KEISOKU_CD", reqBO.getKeisokuCd());
        // 計測内容名称を設定
        insClause.stringColumn("A_KEISOKU_NM").setValue(reqBO.getKeisokuNm());
        // 計測端子種別CDを設定
        SimpleSQLExecuterUtil.setLongNull(insClause, "A_KEISOKUTANSISBT_CD", reqBO.getKeisokutansisbtCd());
        // 計測単位CDを設定
        SimpleSQLExecuterUtil.setLongNull(insClause, "A_KEISOKUTANI_CD", reqBO.getKeisokutaniCd());
        // 計測単位名称を設定
        insClause.stringColumn("A_KEISOKUTANI_NM").setValue(reqBO.getKeisokutaniNm());
        // 極性を設定
        insClause.stringColumn("A_KYOKUSEI").setValue(reqBO.getKyokusei());
        // 倍率を設定
        insClause.bigDecimalColumn("A_BAIRITU").setValue(reqBO.getBairitu());
        // 補正値を設定
        insClause.bigDecimalColumn("A_HOSEI").setValue(reqBO.getHosei());
        // 定格容量値を設定
        insClause.bigDecimalColumn("A_TEIKAKU").setValue(reqBO.getTeikaku());
        // レコード更新者を設定
        insClause.stringColumn("A_REC_UPDATE_ID").setValue(DayReptInfoExtrConstants.FUNCTION_ID);
        // レコード更新日時を設定
        insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();

        SimpleSQLExecuter.insert(conn, "E_NIP_GEP_IDX", insClause, hintClauseIns);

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
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/08/24 CWK2-0091 FC2 対応により追加。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 初期処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理の実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "を開始します。");
        }
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/08/24 CWK2-0091 FC2 対応により追加。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "が終了しました。");
        }
    }
}
/*
 * $Log: DayReptMonthReptInfoIndexBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */