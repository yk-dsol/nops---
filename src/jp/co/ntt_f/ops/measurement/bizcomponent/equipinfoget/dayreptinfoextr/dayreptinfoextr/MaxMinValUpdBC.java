package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.dayreptinfoextr;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.MaxYukoFlgConstants;
import jp.co.ntt_f.ops.common.constants.MinYukoFlgConstants;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 最大最小値更新処理クラスです。</p>
 * <p>[詳 細] 最大最小値更新処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/14 CWK2-0081 PT 対応。
 *            2006/08/24 CWK2-0091 FC2 対応。
 *            2007/02/08 CWK2-0047 S後 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福島 徹
 * @author 2006/08/24 野崎 啓史 CWK2-0091 FC2 故障対応
 * @author 2007/02/08 野崎 啓史 CWK2-0047 S後 故障対応
 */
final class MaxMinValUpdBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MaxMinValUpdBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MaxMinValUpdBC.class);

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "MaxMinValUpdBC";

    /**
     * 最大最小値更新処理の実行処理名です。
     */
    private static final String FUNCTION_NAME = "最大最小値更新処理";

    /**
     * 最大最小値更新処理の日報月報記録索引IDをコンテキストに設定する際のキー名です。
     */
    public static final String NIPPO_SAKUIN_ID_KEY = "MAXMINVALUPDBC_NIPPO_SAKUIN_ID_KEY";

    /**
     * ヒント句（登録）です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PGNAME);

    /**
     * ヒント句（更新）です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PGNAME);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MaxMinValUpdBC() {

        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MaxMinValUpdBC(BusinessComponentContext context) {

        super(context);
    }

    /**
     * <p>[概 要] 最大最小値更新処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 取得依頼受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 取得依頼受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 最大最小値更新要求を取得
        MaxValMinValUpdReqBO reqBO = (MaxValMinValUpdReqBO)context.get(MaxValMinValUpdReqBO.PARAM_KEY);

        try {
            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + " 開始");
            }
            // DBコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            if (MHH.isDebug()) {
                MHH.debug("最大最小値更新要求[" + reqBO.toString() + "]");
            }

            long dayMonthReptInfo = 0;

            if (reqBO.getProcDiv() == DayReptInfoExtrConstants.INDEX_DAYREPTREC_ENTRY_VALID) {
                // 索引・日報記録（新規）（有効）の場合

                dayMonthReptInfo = insertDayReptInfoRec(conn, reqBO);
            } else if ((reqBO.getProcDiv() == DayReptInfoExtrConstants.INDEX_DAYREPTREC_ENTRY_INVALID)
                    || (reqBO.getProcDiv() == DayReptInfoExtrConstants.DAYREPTREC_ENTRY)
                    || (reqBO.getProcDiv() == DayReptInfoExtrConstants.INDEX_DAYREPT_ENTRY_SAKUIN_USE)) {
                // 索引・日報記録（新規）（無効）
                // 日報記録（新規）
                // 索引・日報記録（新規）（有効）（日報記録ＩＤ継続使用） の場合

                dayMonthReptInfo = insertDayReptInfoRec(conn, reqBO);
            } else if (reqBO.getProcDiv() == DayReptInfoExtrConstants.DAYREPTREC_UPD) {
                // 日報情報記録（更新）の場合
                Iterator it = getDayReptInfoRecUpdInfo(conn, reqBO).iterator();
                if (it.hasNext()) {
                    DayReptInfoRecUpdBO recUpdBO = (DayReptInfoRecUpdBO)it.next();
                    if (MHH.isDebug()) {
                        MHH.debug("最大最小値更新情報 [ " + recUpdBO + " ]");
                    }
                    dayMonthReptInfo = updateDayReptInfoRec(conn, reqBO, recUpdBO);
                }
            }
            // 日報・月報記録索引IDを設定
            context.put(NIPPO_SAKUIN_ID_KEY, new Long(dayMonthReptInfo));
            if (MHH.isDebug()) {
                MHH.debug("日報・月報記録索引ID [ " + dayMonthReptInfo + " ]");
                MHH.debug(FUNCTION_NAME + " 終了");
            }
        } catch (ParseException e) {
            // 時計情報が不正
            throw new BusinessComponentException(e.getMessage(), e);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }

    /**
     * <p>[概 要] 日報情報記録テーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBO 最大最小値更新要求
     * @return 日報・月報記録索引ID
     * @throws ParseException 時計情報の解析に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long insertDayReptInfoRec(DBConnection conn, MaxValMinValUpdReqBO reqBO)
                                                            throws ParseException, SQLException {

         if (MHH.isDebug()) {
             MHH.debug("日報情報記録登録処理（最大最小値更新） 開始");
         }

         // 日報情報記録IDをシーケンスから取得
         final long dayReptRecId = OracleSequenceGenerator.nextLongValue(conn,
                                                        "A_NIPPO_KIROKU_ID_SEQ");

         long dayMonthReptRecId = 0;

         if (reqBO.getProcDiv() == DayReptInfoExtrConstants.DAYREPTREC_ENTRY
                 || reqBO.getProcDiv() == DayReptInfoExtrConstants.INDEX_DAYREPT_ENTRY_SAKUIN_USE) {
             // 日報記録（新規）
             // 索引・日報記録（新規）（有効）（日報記録ＩＤ継続使用） の場合

             // 処理対象判定処理で取得した日報・月報記録索引IDを設定
             dayMonthReptRecId = reqBO.getNippoSakuinId();
         } else {

             // 日報・月報記録索引IDをシーケンスから取得
             dayMonthReptRecId = OracleSequenceGenerator.nextLongValue(conn,
                                                        "A_NIPPO_SAKUIN_ID_SEQ");
         }

         HintClause hintClauseIns = new HintClause();
         hintClauseIns.clear();
         hintClauseIns.setComment(HINT_INS);

         InsertClause insClause = new InsertClause();
         // 日報情報記録IDを設定
         insClause.longColumn("A_NIPPO_KIROKU_ID").setValue(dayReptRecId);
         // 日報・月報情報記録索引IDを設定
         insClause.longColumn("A_NIPPO_SAKUIN_ID").setValue(dayMonthReptRecId);
         // 時計情報（年月日）を設定
         insClause.timestampColumn("A_KEISOKU_DT").setValue(convertClockInfo(reqBO.getClockInfoDate()));
         // レコード更新日時を設定
         insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
         // レコード更新者を設定
         insClause.stringColumn("A_REC_UPDATE_ID").setValue(DayReptInfoExtrConstants.FUNCTION_ID);

         // 初期値設定
         insClause.bigDecimalColumn("A_KEISOKU_SUM").setValue(DayReptInfoExtrConstants.KEISOKU_NON_SETUP);
         insClause.intColumn("A_KEISOKU_KEI").setValue(DayReptInfoExtrConstants.KEISOKU_SUM_INITIAL_VALUE);
         insClause.bigDecimalColumn("A_KEISOKU_SUM_TU").setValue(DayReptInfoExtrConstants.KEISOKU_NON_SETUP);
         insClause.intColumn("A_KEISOKU_KEI_TU").setValue(DayReptInfoExtrConstants.KEISOKU_SUM_INITIAL_VALUE);

         if (MHH.isDebug()) {
             MHH.debug(" 日報情報記録ID [ " + dayReptRecId + " ]");
             MHH.debug(" 日報・月報記録索引ID　[ " + dayMonthReptRecId + " ]");
         }

         // CWK2-0047S後 変更開始
         //if (reqBO.getMinKeisokuErrCd() == KeisokuErrCdConstants.NORMAL
         //    && !reqBO.getMin().equals(DayReptInfoExtrConstants.KEISOKU_NON_SETUP)) {
         if (reqBO.getMinKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
         // CWK2-0047S後 変更終了
             // 最小値が設定されている場合
             insClause.intColumn("A_MIN_YUKO_FLG").setValue(MinYukoFlgConstants.NORMAL);
             insClause.bigDecimalColumn("A_MIN").setValue(reqBO.getMin());
             insClause.stringColumn("A_MIN_HM").setValue(reqBO.getMinHm());

         } else {
             insClause.stringColumn("A_MIN_HM").setValue(" ");

         }

         // CWK2-0047S後 変更開始
         //if (reqBO.getMaxKeisokuErrCd() == KeisokuErrCdConstants.NORMAL
         //    && !reqBO.getMax().equals(DayReptInfoExtrConstants.KEISOKU_NON_SETUP)) {
         if (reqBO.getMaxKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
         // CWK2-0047S後 変更終了
             // 最大値が設定されている場合
             insClause.intColumn("A_MAX_YUKO_FLG").setValue(MaxYukoFlgConstants.NORMAL);
             insClause.bigDecimalColumn("A_MAX").setValue(reqBO.getMax());
             insClause.stringColumn("A_MAX_HM").setValue(reqBO.getMaxHm());
         } else {
             insClause.stringColumn("A_MAX_HM").setValue(" ");
         }
         SimpleSQLExecuter.insert(conn, "E_NIPPO", insClause, hintClauseIns);

         if (MHH.isDebug()) {
            MHH.debug("日報情報記録登録処理（最大最小値更新） 終了");
         }
         return dayMonthReptRecId;
    }

    /**
     * <p>[概 要] 日報情報記録テーブル更新情報を取得します。</p>
     * <p>[詳 細] 日報情報記録テーブルの最大最小値の更新情報を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBO 最大値最小値更新処理要求
     * @return 日報情報記録更新情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Collection getDayReptInfoRecUpdInfo(DBConnection conn, MaxValMinValUpdReqBO reqBO)
                                                            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("最大最小値更新情報取得処理 開始");
        }
        DayReptInfoRecUpdBO recReqBO = new DayReptInfoRecUpdBO();
        recReqBO.setNippoSakuinId(reqBO.getNippoSakuinId());
        recReqBO.setClockInfo(reqBO.getClockInfoDate());
        DayReptInfoRecGetDAO recGetDAO = new DayReptInfoRecGetDAO(reqBO.getUserId());
        if (MHH.isDebug()) {
            MHH.debug("最大最小値更新情報取得処理 終了");
        }
        return recGetDAO.select(conn, recReqBO);
    }

    /**
     * <p>[概 要] 日報情報記録テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBO 最大値最小値更新要求
     * @param recGetBO 日報情報記録更新情報
     * @return 日報・月報記録索引ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long updateDayReptInfoRec(DBConnection conn, MaxValMinValUpdReqBO reqBO,
                                                                 DayReptInfoRecUpdBO recGetBO)throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("日報情報記録更新処理（最大最小値更新） 開始");
        }
        HintClause hintClauseUpd = new HintClause();
        UpdateClause updClause = new UpdateClause();
        WhereClause where = new WhereClause();
        hintClauseUpd.clear();
        where.clear();
        updClause.clear();

        hintClauseUpd.setComment(HINT_UPD);
        // 検索条件
        where.longColumn("A_NIPPO_KIROKU_ID").equal(recGetBO.getNippoKirokuId());

        // 更新内容

        // CWK2-0047S後 修正開始
        //if (reqBO.getMinKeisokuErrCd() == KeisokuErrCdConstants.NORMAL
        //    && !reqBO.getMin().equals(DayReptInfoExtrConstants.KEISOKU_NON_SETUP)) {
        if (reqBO.getMinKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
        // CWK2-0047S後 修正終了

            // CWK2-0047S後 削除開始
            //if (reqBO.getMin().compareTo(recGetBO.getMin()) < 0
            //    || recGetBO.getMin().equals(DayReptInfoExtrConstants.KEISOKU_NON_SETUP)) {
            //    // 日報情報採取情報・最小値 ＜ 日報情報記録情報・最小値
            // CWK2-0047S後 削除終了

                // 最小値を設定
                updClause.bigDecimalColumn("A_MIN").setValue(reqBO.getMin());
                // 最小値時分を設定
                updClause.stringColumn("A_MIN_HM").setValue(reqBO.getMinHm());
            // CWK2-0047S後 削除行
            //}
        }

        // CWK2-0047S後 修正開始
        //if (reqBO.getMinKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
        //    if (!reqBO.getMax().equals(DayReptInfoExtrConstants.KEISOKU_NON_SETUP)
        //         && reqBO.getMax().compareTo(recGetBO.getMax()) > 0) {
        //        // 日報情報採取情報・最大値 ＞ 日報情報記録情報・最大値
        if (reqBO.getMaxKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
        // CWK2-0047S後 修正終了

                // 最大値を設定
                updClause.bigDecimalColumn("A_MAX").setValue(reqBO.getMax());
                // 最大値時分を設定
                updClause.stringColumn("A_MAX_HM").setValue(reqBO.getMaxHm());
            // CWK2-0047S後 削除行
            //}
        }

        // レコード更新日時を設定
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        // レコード更新者を設定
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(DayReptInfoExtrConstants.FUNCTION_ID);

        SimpleSQLExecuter.update(conn, "E_NIPPO", updClause, where, hintClauseUpd, false);

        if (MHH.isDebug()) {
            MHH.debug("日報情報記録更新処理（最大最小値更新） 終了");
        }

        return reqBO.getNippoSakuinId();

    }

    /**
     * <p>[概 要] 時計情報をTimestamp型に変換して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clockInfo 時計情報
     * @return 時計情報
     * @throws ParseException 時計情報の解析に失敗した場合
     */
    private Timestamp convertClockInfo(String clockInfo) throws ParseException {

        SimpleDateFormat df = new SimpleDateFormat("yyyyMMdd");
        return new Timestamp(df.parse(clockInfo).getTime());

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
 * $Log: MaxMinValUpdBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */