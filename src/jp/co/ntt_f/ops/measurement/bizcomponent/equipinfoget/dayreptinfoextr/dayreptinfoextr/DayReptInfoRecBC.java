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
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.MaxYukoFlgConstants;
import jp.co.ntt_f.ops.common.constants.MinYukoFlgConstants;
//CWK2-0110 SI4 修正開始
//import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0110 SI4 修正終了
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuErrCd;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 日報情報記録処理クラスです。</p>
 * <p>[詳 細] 日報情報記録処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/14 CWK2-0081 PT 対応。
 *            2006/04/10 CWK2-0110 SI4 対応。
 *            2006/04/10 CWK2-0118 SI4 対応。
 *            2006/08/24 CWK2-0091 FC2 対応。
 *            2007/02/05 CWK2-0047 S後 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福島 徹
 * @author 2006/04/10 梅崎 聡 CWK2-0110 SI4 バグ修正
 * @author 2006/04/10 梅崎 聡 CWK2-0118 SI4 バグ修正
 * @author 2006/08/24 野崎 啓史 CWK2-0091 FC2 故障対応
 * @author 2007/02/05 野崎 啓史 CWK2-0047 S後 故障対応
 */
final class DayReptInfoRecBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DayReptInfoRecBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(DayReptInfoRecBC.class);

    /**
     * 日報情報記録処理の日報月報記録索引IDをコンテキストに設定する際のキー名です。
     */
    public static final String NIPPO_SAKUIN_ID_KEY = "DAYREPTINFORECBC_NIPPO_SAKUIN_ID_KEY_KEY";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "DayReptInfoRecBC";

    /**
     * 日報情報記録処理の実行処理名です。
     */
    private static final String FUNCTION_NAME = "日報情報記録処理";

    /**
     * 日報情報記録を破棄した場合のメッセージIDです。
     */
    private static final String INFO_NO_UPD = "LC01001";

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
    public DayReptInfoRecBC() {

        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DayReptInfoRecBC(BusinessComponentContext context) {

        super(context);
    }

    /**
     * <p>[概 要] 日報情報記録処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 取得依頼受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 取得依頼受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 日報情報記録要求を取得
        DayReptInfoRecReqBO reqBO = (DayReptInfoRecReqBO)
                                                   context.get(DayReptInfoRecReqBO.PARAM_KEY);

        try {

            // DBコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + "要求[" + reqBO.toString() + "]");
            }

            long dayMonthReptInfo = 0;

            if (reqBO.getProcDiv() == DayReptInfoExtrConstants.INDEX_DAYREPTREC_ENTRY_VALID) {
                // 索引・日報記録（新規）（有効）（日報・月報記録索引ＩＤ新規）の場合

                dayMonthReptInfo = insertDayReptInfoRec(conn, reqBO);
            } else if ((reqBO.getProcDiv() == DayReptInfoExtrConstants.INDEX_DAYREPTREC_ENTRY_INVALID)
                    || (reqBO.getProcDiv() == DayReptInfoExtrConstants.DAYREPTREC_ENTRY)
                    || (reqBO.getProcDiv() == DayReptInfoExtrConstants.INDEX_DAYREPT_ENTRY_SAKUIN_USE)) {
                // 索引・日報記録（新規）（無効）
                // 日報記録（新規）
                // 索引・日報記録（新規）（有効）（日報記録ＩＤ継続使用） の場合

                dayMonthReptInfo = insertDayReptInfoRec(conn, reqBO);
            } else if ((reqBO.getProcDiv() == DayReptInfoExtrConstants.DAYREPTREC_UPD)
                    || (reqBO.getProcDiv() == DayReptInfoExtrConstants.INDEX_ENTRY)) {
                // 日報情報記録（更新）、もしくは索引（新規）の場合

                Iterator it = editDayReptInfoRecUpdInfo(conn, reqBO).iterator();
                if (it.hasNext()) {
                    DayReptInfoRecUpdBO recUpdBO = (DayReptInfoRecUpdBO)it.next();
                    dayMonthReptInfo = updateDayReptInfoRec(conn, reqBO, recUpdBO);

                }
            }
            context.put(DayReptInfoRecBC.NIPPO_SAKUIN_ID_KEY, new Long(dayMonthReptInfo));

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
    * @param reqBO 日報情報記録要求
    * @return 日報・月報記録索引ID
    * @throws ParseException 時計情報の解析に失敗した場合
    * @throws SQLException データベースアクセスエラーが発生した場合
    */
   private long insertDayReptInfoRec(DBConnection conn, DayReptInfoRecReqBO reqBO)
                                                           throws ParseException, SQLException {

        // 日報情報記録IDをシーケンスから取得
        final long dayReptRecId = OracleSequenceGenerator.nextLongValue(conn,
                                                       "A_NIPPO_KIROKU_ID_SEQ");

        long dayMonthReptRecId = 0;
        if (reqBO.getProcDiv() == DayReptInfoExtrConstants.DAYREPTREC_ENTRY
                || reqBO.getProcDiv() == DayReptInfoExtrConstants.INDEX_DAYREPT_ENTRY_SAKUIN_USE) {
            // 日報記録（新規）
            // または 索引・日報記録（新規）（有効）（日報記録ＩＤ継続使用）の場合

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

        if (MHH.isDebug()) {
            MHH.debug(" 日報情報記録ID [ " + dayReptRecId + "]");
            MHH.debug(" 日報・月報記録索引ID [ " + dayMonthReptRecId + "]");
        }

        // 新設中試験モードフラグを設定
        int sinsetuFlg = editSinsetuFlg(reqBO.getSinsetuFlg(), reqBO.getUnyoFromDt(), reqBO.getClockInfo());

        insClause.bigDecimalColumn(DayReptInfoExtrConstants.
                        NIPPO_TERM_ARRAY[reqBO.getClockInfoHour()][0]).setValue(reqBO.getKeisoku());
        insClause.intColumn(DayReptInfoExtrConstants.
                        NIPPO_TERM_ARRAY[reqBO.getClockInfoHour()][1]).setValue(reqBO.getKeisokuErrCd());
        insClause.intColumn(DayReptInfoExtrConstants.
                        NIPPO_TERM_ARRAY[reqBO.getClockInfoHour()][2]).setValue(sinsetuFlg);


        // CWK2-0047 S後 削除開始
        //if (reqBO.getMax() != null && !reqBO.getMax().equals("")) {
        //    // 最大最小計測点数が設定されている場合
        // CWK2-0047 S後 削除終了

            // CWK2-0047 S後 修正開始
            //if (!reqBO.getMin().equals(DayReptInfoExtrConstants.KEISOKU_NON_SETUP)
            //        && reqBO.getMinKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
            if (reqBO.getMin() != null && !reqBO.getMin().equals("")) {
            // CWK2-0047 S後 修正終了
                // 最小値が設定されている場合
                insClause.intColumn("A_MIN_YUKO_FLG").setValue(
                                // CWK2-0118 SI4 修正開始
                                //editMinValStateCd(sinsetuFlg, reqBO.getProcDiv(), reqBO.getKeisokuErrCd()));
                                editMinValStateCd(sinsetuFlg,
                                                  reqBO.getProcDiv(),
                                                  // CWK2-0047S後 修正行
                                                  //reqBO.getKeisokuErrCd(),
                                                  reqBO.getMinKeisokuErrCd(),
                                                  MinYukoFlgConstants.FLAG_OFF));
                                // CWK2-0118 SI4 修正終了
                insClause.bigDecimalColumn("A_MIN").setValue(reqBO.getMin());
            }
            // CWK2-0047 S後 修正開始
            //if (!reqBO.getMax().equals(DayReptInfoExtrConstants.KEISOKU_NON_SETUP)
            //        && reqBO.getMaxKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
            if (reqBO.getMax() != null && !reqBO.getMax().equals("")) {
            // CWK2-0047 S後 修正終了
                // 最大値が設定されている場合
                insClause.intColumn("A_MAX_YUKO_FLG").setValue(
                                // CWK2-0118 SI4 修正開始
                                //editMaxValStateCd(sinsetuFlg, reqBO.getProcDiv(), reqBO.getKeisokuErrCd()));
                                editMaxValStateCd(sinsetuFlg,
                                                  reqBO.getProcDiv(),
                                                  // CWK2-0047S後 修正行
                                                  //reqBO.getKeisokuErrCd(),
                                                  reqBO.getMaxKeisokuErrCd(),
                                                  MaxYukoFlgConstants.FLAG_OFF));
                                // CWK2-0118 SI4 修正終了
                insClause.bigDecimalColumn("A_MAX").setValue(reqBO.getMax());
            }
        // CWK2-0047 S後 削除行
        //}

        // 最大値時分の編集
        String maxHm = editMaxHm(reqBO);
        // 最小値時分の編集
        String minHm = editMinHm(reqBO);

        insClause.stringColumn("A_MAX_HM").setValue(maxHm);
        insClause.stringColumn("A_MIN_HM").setValue(minHm);

        if (reqBO.getKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
            // 計測値エラーコードが「正常」の場合

            insClause.bigDecimalColumn("A_KEISOKU_SUM").setValue(reqBO.getKeisoku());
            insClause.intColumn("A_KEISOKU_KEI").setValue(DayReptInfoExtrConstants.KEISOKU_SUM_ADD_VALUE);
        } else {
            // 上記以外の場合

            insClause.bigDecimalColumn("A_KEISOKU_SUM").setValue(DayReptInfoExtrConstants.KEISOKU_NON_SETUP);
            insClause.intColumn("A_KEISOKU_KEI").setValue(DayReptInfoExtrConstants.KEISOKU_SUM_INITIAL_VALUE);
        }

        if (reqBO.getKeisokuErrCd() == KeisokuErrCdConstants.NORMAL
                        && sinsetuFlg == SinsetuFlgConstants.FLAG_OFF) {
            // 計測値エラーコードが「正常」、かつ新設中試験モードフラグが「なし」の場合

            insClause.bigDecimalColumn("A_KEISOKU_SUM_TU").setValue(reqBO.getKeisoku());
            insClause.intColumn("A_KEISOKU_KEI_TU").setValue(DayReptInfoExtrConstants.KEISOKU_SUM_ADD_VALUE);
        } else {
            // 上記以外の場合

            insClause.bigDecimalColumn("A_KEISOKU_SUM_TU").setValue(DayReptInfoExtrConstants.KEISOKU_NON_SETUP);
            insClause.intColumn("A_KEISOKU_KEI_TU").setValue(DayReptInfoExtrConstants.KEISOKU_SUM_INITIAL_VALUE);

        }
        SimpleSQLExecuter.insert(conn, "E_NIPPO", insClause, hintClauseIns);

        return dayMonthReptRecId;
   }

   /**
    * <p>[概 要] 最大値時分を編集します。</p>
    * <p>[詳 細] 最大値時分の編集を行います。</p>
    * <p>[備 考] 特にありません。</p>
    * @param reqBO 日報情報記録要求
    * @return 最大値時分
    */
    private String editMaxHm(DayReptInfoRecReqBO reqBO) {

        // 初期値設定
        String maxHm = " ";
        if (reqBO.getMax() != null && !reqBO.getMax().equals("")
            // CWK2-0047 S後 削除行
            //&& !reqBO.getMax().equals(DayReptInfoExtrConstants.KEISOKU_NON_SETUP)
            && reqBO.getMaxKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
            // 最大値が設定されている場合

            maxHm = reqBO.getMaxHm();
        }
        return maxHm;
    }

    /**
     * <p>[概 要] 最小値時分を編集します。</p>
     * <p>[詳 細] 最小値時分の編集を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqBO 日報情報記録要求
     * @return 最小値時分
     */
     private String editMinHm(DayReptInfoRecReqBO reqBO) {

         // 初期値設定
         String minHm = " ";
         if (reqBO.getMin() != null && !reqBO.getMin().equals("")
            // CWK2-0047 S後 削除行
            //&& !reqBO.getMin().equals(DayReptInfoExtrConstants.KEISOKU_NON_SETUP)
            && reqBO.getMinKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
                 // 最小値が設定されている場合
                 minHm = reqBO.getMinHm();
         }
         return minHm;
     }

   /**
    * <p>[概 要] 日報情報記録テーブル更新情報を編集します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param conn DBConnectionオブジェクト
    * @param reqBO 日報情報記録要求
    * @return 日報情報記録更新情報
    * @throws SQLException データベースアクセスエラーが発生した場合
    */
   private Collection editDayReptInfoRecUpdInfo(DBConnection conn, DayReptInfoRecReqBO reqBO)
                                                           throws SQLException {

       DayReptInfoRecUpdBO recReqBO = new DayReptInfoRecUpdBO();
       recReqBO.setNippoSakuinId(reqBO.getNippoSakuinId());
       recReqBO.setClockInfo(reqBO.getClockInfoDate());
       DayReptInfoRecGetDAO recGetDAO = new DayReptInfoRecGetDAO(reqBO.getUserId());

       return recGetDAO.select(conn, recReqBO);
   }

   /**
    * <p>[概 要] 日報情報記録テーブルを更新します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param conn DBConnectionオブジェクト
    * @param reqBO 日報情報採取情報
    * @param recGetBO 日報情報記録情報
    * @return 日報情報記録更新情報
    * @throws ParseException 時計情報の解析に失敗した場合
    * @throws SQLException データベースアクセスエラーが発生した場合
    */
   private long updateDayReptInfoRec(DBConnection conn, DayReptInfoRecReqBO reqBO,
                                         DayReptInfoRecUpdBO recGetBO)throws ParseException, SQLException {

        HintClause hintClauseUpd = new HintClause();
        UpdateClause updClause = new UpdateClause();
        WhereClause where = new WhereClause();
        hintClauseUpd.clear();
        where.clear();
        updClause.clear();

        hintClauseUpd.setComment(HINT_UPD);
        // 検索条件
        where.longColumn("A_NIPPO_KIROKU_ID").equal(recGetBO.getNippoKirokuId());
        //   計測値エラーコード-nが０（未取得）の場合のみ更新する
        where.intColumn(DayReptInfoExtrConstants.
                NIPPO_TERM_ARRAY[reqBO.getClockInfoHour()][1]).equal(KeisokuErrCd.NON_GET.getValue());

        // 新設中試験モードフラグを設定
        int sinsetuFlg = editSinsetuFlg(reqBO.getSinsetuFlg(), reqBO.getUnyoFromDt(), reqBO.getClockInfo());
        Timestamp clockInfo = convertClockInfo(reqBO.getClockInfoDate());
        if (MHH.isDebug()) {
            MHH.debug("計測日 [ " + clockInfo.toString() + " ]");
        }
        // 更新内容
        updClause.timestampColumn("A_KEISOKU_DT").setValue(clockInfo);
        updClause.bigDecimalColumn(DayReptInfoExtrConstants.
                        NIPPO_TERM_ARRAY[reqBO.getClockInfoHour()][0]).setValue(reqBO.getKeisoku());
        updClause.intColumn(DayReptInfoExtrConstants.
                        NIPPO_TERM_ARRAY[reqBO.getClockInfoHour()][1]).setValue(reqBO.getKeisokuErrCd());
        updClause.intColumn(DayReptInfoExtrConstants.
                        NIPPO_TERM_ARRAY[reqBO.getClockInfoHour()][2]).setValue(sinsetuFlg);

        // CWK2-0047S後修正開始
        //if (reqBO.getMax() != null && !reqBO.equals("")) {
        //    // 最大最小値計測点数が設定されている場合
        //    if (reqBO.getMinKeisokuErrCd() == KeisokuErrCdConstants.NORMAL
        //        && !reqBO.getMin().equals(DayReptInfoExtrConstants.KEISOKU_NON_SETUP)) {
        //                        // 最小値計測値エラーコードが「正常」の場合
        //        if (reqBO.getMin().compareTo(recGetBO.getMin()) < 0
        //         || recGetBO.getMin().equals(DayReptInfoExtrConstants.KEISOKU_NON_SETUP)) {
        //            // 日報情報採取情報・最小値 ＜ 日報情報記録情報・最小値

        //            // 最小値状態CDを設定
        //            updClause.intColumn("A_MIN_YUKO_FLG").setValue(
        //                            // CWK2-0118 SI4 修正開始
        //                            //editMinValStateCd(sinsetuFlg, reqBO.getProcDiv(), reqBO.getKeisokuErrCd()));
        //                            editMinValStateCd(sinsetuFlg,
        //                                              reqBO.getProcDiv(),
        //                                              reqBO.getKeisokuErrCd(),
        //                                              recGetBO.getMinYukoFlg()));
        //                            // CWK2-0118 SI4 修正終了
        //            // 最小値を設定
        //            updClause.bigDecimalColumn("A_MIN").setValue(reqBO.getMin());
        //            // 最小値時分を設定
        //            updClause.stringColumn("A_MIN_HM").setValue(reqBO.getMinHm());
        //        }
        //    }

        //    if (reqBO.getMaxKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
        //        // 最大値計測値エラーコードが「正常」の場合
        //        if (!reqBO.getMax().equals(DayReptInfoExtrConstants.KEISOKU_NON_SETUP)
        //             && reqBO.getMax().compareTo(recGetBO.getMax()) > 0) {
        //            // 日報情報採取情報・最大値 ＞ 日報情報記録情報・最大値

        //            // 最大値状態CDを設定
        //            updClause.intColumn("A_MAX_YUKO_FLG").setValue(
        //                            // CWK2-0118 SI4 修正開始
        //                            //editMaxValStateCd(sinsetuFlg, reqBO.getProcDiv(), reqBO.getKeisokuErrCd()));
        //                            editMaxValStateCd(sinsetuFlg,
        //                                              reqBO.getProcDiv(),
        //                                              reqBO.getKeisokuErrCd(),
        //                                              recGetBO.getMaxYukoFlg()));
        //                            // CWK2-0118 SI4 修正終了
        //            // 最大値を設定
        //            updClause.bigDecimalColumn("A_MAX").setValue(reqBO.getMax());
        //            // 最大値時分を設定
        //            updClause.stringColumn("A_MAX_HM").setValue(reqBO.getMaxHm());
        //        }
        //    }
        //}

        // 日報情報採取情報・最小値設定有り かつ 日報情報採取情報・計測エラーコードが正常
        if (reqBO.getMin() != null && reqBO.getMinKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {

            // 最小値状態CDを設定
            updClause.intColumn("A_MIN_YUKO_FLG").setValue(editMinValStateCd(sinsetuFlg,
                    reqBO.getProcDiv(), reqBO.getMinKeisokuErrCd(), recGetBO.getMinYukoFlg()));
            // 最小値を設定
            updClause.bigDecimalColumn("A_MIN").setValue(reqBO.getMin());
            // 最小値時分を設定
            updClause.stringColumn("A_MIN_HM").setValue(reqBO.getMinHm());
        }
        // 日報情報採取情報・最大値設定有り かつ 日報情報採取情報・計測エラーコードが正常
        if (reqBO.getMax() != null && reqBO.getMaxKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
            // 最大値状態CDを設定
            updClause.intColumn("A_MAX_YUKO_FLG").setValue(editMaxValStateCd(sinsetuFlg,
                    reqBO.getProcDiv(), reqBO.getMaxKeisokuErrCd(), recGetBO.getMaxYukoFlg()));
            // 最大値を設定
            updClause.bigDecimalColumn("A_MAX").setValue(reqBO.getMax());
            // 最大値時分を設定
            updClause.stringColumn("A_MAX_HM").setValue(reqBO.getMaxHm());
            
        }
        // CWK2-0047S後 修正終了

        if (reqBO.getKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
            // 計測値エラーコードが「正常」の場合

            // 計測合計値を設定
            updClause.bigDecimalColumn("A_KEISOKU_SUM").setValue(recGetBO.getKeisokuSum().add(reqBO.getKeisoku()));
            // 計測値取得回数合計を設定
            updClause.longColumn("A_KEISOKU_KEI").setValue(recGetBO.getKeisokuKei() + 1);

            if (sinsetuFlg == SinsetuFlgConstants.FLAG_OFF) {
                // 新設中試験モードフラグが「なし」の場合

                // 計測合計値（通常）を設定
                updClause.bigDecimalColumn("A_KEISOKU_SUM_TU").
                                        setValue(recGetBO.getKeisokuSumTu().add(reqBO.getKeisoku()));
                // 計測値取得回数合計（通常）を設定
                updClause.longColumn("A_KEISOKU_KEI_TU").setValue(recGetBO.getKeisokuKeiTu() + 1);
            }
        }
        // レコード更新日時を設定
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        // レコード更新者を設定
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(DayReptInfoExtrConstants.FUNCTION_ID);

        // 更新SQLを発行して更新結果（通常１件）を取得
        int updateCount = SimpleSQLExecuter.update(conn, "E_NIPPO", updClause, where, hintClauseUpd, false);

        // 更新せず破棄した場合のログ出力
        if (updateCount <= 0) {
            // INFOログ出力
            InformationLogHelper infoLogHelper = new InformationLogHelper();
            infoLogHelper.setExecutorName(FUNCTION_NAME);
            infoLogHelper.setUserId(recGetBO.getUserId());
            infoLogHelper.setMessageId(INFO_NO_UPD);
            infoLogHelper.setMessageValues(new Object[]{reqBO.toString()});
            infoLogHelper.writeLog();
        }

        return reqBO.getNippoSakuinId();
   }

   /**
    * <p>[概 要] 新設中試験モードフラグを編集します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param clockInfo 時計情報
    * @param sinsetuFlg 新設中試験モードフラグ
    * @param unyoFromDt 運用開始日時
    * @return 新設中試験モードフラグ
    */
   private int editSinsetuFlg(int sinsetuFlg, String unyoFromDt,
                                                        String clockInfo) {

        // CWK2-0110 SI4 修正開始
//      if (sinsetuFlg == NullValueConstants.INT_NULL
//          || unyoFromDt == null || unyoFromDt.equals("")) {
//          // 新設中試験モードフラグは未設定、もしくは運用開始日時の場合
//
//          // 「無し」を設定
//          return SinsetuFlgConstants.FLAG_OFF;
//
//      }
//      if ((sinsetuFlg == SinsetuFlgConstants.FLAG_ON)
//          && unyoFromDt.compareTo(clockInfo) > 0) {
//          // 「有り」を設定
//          return SinsetuFlgConstants.FLAG_ON;
//
//      }
        if (sinsetuFlg == SinsetuFlgConstants.FLAG_ON) {
            // 新設中試験モードフラグが「新設中」の場合

            // 「有り」を設定
            return SinsetuFlgConstants.FLAG_ON;

        } else {
            if (unyoFromDt != null && !"".equals(unyoFromDt)) {
                if (sinsetuFlg == SinsetuFlgConstants.FLAG_OFF
                  && unyoFromDt.compareTo(clockInfo) > 0) {
                    // 新設中試験モードフラグが「通常」かつ
                    // 運用開始日時＞時計情報の場合

                    // 「有り」を設定
                    return SinsetuFlgConstants.FLAG_ON;
                }
            }
        }
        // CWK2-0110 SI4 修正終了

        // 「無し」を設定
        return SinsetuFlgConstants.FLAG_OFF;
   }

   /**
    * <p>[概 要] 最小値状態CDを編集します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param sinsetuFlg 新設中試験モードフラグ
    * @param procDiv 処理区分
    * @param keisokuErrCd 計測値エラーコード
    * @param minYukoFlg 最小値状態CD
    * @return 最小値状態CD
    */
   // CWK2-0118 SI4 修正開始
// private int editMinValStateCd(int sinsetuFlg, int procDiv, int keisokuErrCd) {
   private int editMinValStateCd(int sinsetuFlg, int procDiv, int keisokuErrCd, int minYukoFlg) {
   // CWK2-0118 SI4 修正終了

        if (procDiv == DayReptInfoExtrConstants.INDEX_DAYREPTREC_ENTRY_INVALID) {
            // 処理区分が「索引・日報記録（新規）（無効）」の場合

            // 「使用不可」を設定
            return MinYukoFlgConstants.IMPOSSIBLE;
        }
        // CWK2-0118 SI4 修正開始
        if (minYukoFlg == MinYukoFlgConstants.SETUP
            || minYukoFlg == MinYukoFlgConstants.IMPOSSIBLE) {
            // 最小値状態CDが「新設中」「使用不可」の場合

            return minYukoFlg;
        }
        // CWK2-0118 SI4 修正終了
        if (keisokuErrCd == KeisokuErrCdConstants.NORMAL) {
            // 計測値エラーコードが「正常」の場合

            if (sinsetuFlg == SinsetuFlgConstants.FLAG_OFF) {
                // 新設中試験モードフラグが「無効」の場合

                // 「通常」を設定
                return MinYukoFlgConstants.NORMAL;

            } else {
                // 上記以外の場合

                // 「新設中」を設定
                return MinYukoFlgConstants.SETUP;
            }
        }
        // CWK2-0118 SI4 修正開始
//      // 「使用不可」を設定
//      return MinYukoFlgConstants.IMPOSSIBLE;
        // 「無効」を設定
        return MinYukoFlgConstants.FLAG_OFF;
        // CWK2-0118 SI4 修正終了
   }

   /**
    * <p>[概 要] 最大値状態CDを編集します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param sinsetuFlg 新設中試験モードフラグ
    * @param procDiv 処理区分
    * @param keisokuErrCd 計測値エラーコード
    * @param maxYukoFlg 最大値状態CD
    * @return 最大値状態CD
    */
   // CWK2-0118 SI4 修正開始
// private int editMaxValStateCd(int sinsetuFlg, int procDiv, int keisokuErrCd) {
   private int editMaxValStateCd(int sinsetuFlg, int procDiv, int keisokuErrCd, int maxYukoFlg) {
   // CWK2-0118 SI4 修正終了

       if (procDiv == DayReptInfoExtrConstants.INDEX_DAYREPTREC_ENTRY_INVALID) {
           // 処理区分が「索引・日報記録（新規）（無効）」の場合

           // 「使用不可」を設定
           return MaxYukoFlgConstants.IMPOSSIBLE;
       }
       // CWK2-0118 SI4 修正開始
       if (maxYukoFlg == MaxYukoFlgConstants.SETUP
           || maxYukoFlg == MaxYukoFlgConstants.IMPOSSIBLE) {
           // 最大値状態CDが「新設中」「使用不可」の場合

           return maxYukoFlg;
       }
       // CWK2-0118 SI4 修正終了
       if (keisokuErrCd == KeisokuErrCdConstants.NORMAL) {
           // 計測値エラーコードが「正常」の場合

           if (sinsetuFlg == SinsetuFlgConstants.FLAG_OFF) {
               // 新設中試験モードフラグが「無効」の場合

               // 「通常」を設定
               return MaxYukoFlgConstants.NORMAL;

           } else {
               // 上記以外の場合

               // 「新設中」を設定
               return MaxYukoFlgConstants.SETUP;
           }
       }
       // CWK2-0118 SI4 修正開始
//     // 「通常」を設定
//     return MaxYukoFlgConstants.IMPOSSIBLE;
       // 「無効」を設定
       return MaxYukoFlgConstants.FLAG_OFF;
       // CWK2-0118 SI4 修正終了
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
 * $Log: DayReptInfoRecBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */