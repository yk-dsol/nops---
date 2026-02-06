package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.setuptarget.setupalarmconfirmmesrinfocustterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
//CWK2-0312PT2 修正開始
//import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDisableStatementCacheSelectDAO;
//CWK2-0312PT2 修正終了
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupalarmconfirmmesrinfocustterm.SetupAlarmConfirmMesrInfoCustTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 通常時のビル(個別指定)設定情報を取得するDAOクラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/03/13 CWK2-0171SI3 対応。
 *            2006/7/13 CWK2-0312PT2 対応。
 *            2017/09/07 CWIII-0050SI 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 木下 章子
 * @author 2006/03/13 上間 祐芳 CWK2-0171SI3 性能改善
 * @author 2006/7/13 戸谷 孝太郎 CWK2-0312PT2 バグ修正
 * @author 2017/09/07 田頭 翼 CWIII-0050SI 修正  
 * @see AbstractDisableStatementCacheSelectDAO
 */
//CWK2-0312PT2 修正開始
//public final class SelectSetupAlarmConfirmMesrInfoCustTermBilKoNmlDAO extends AbstractSelectDAO {
public final class SelectSetupAlarmConfirmMesrInfoCustTermBilKoNmlDAO extends AbstractDisableStatementCacheSelectDAO {
//CWK2-0312PT2 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupAlarmConfirmMesrInfoCustTermBilKoNmlDAO.java,v 1.5 2017/08/25 00:59:33 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_ALARM_CONFIRM_MESR_INFO_CUST_TERM_BIL_KO_NML";

    /**
     * ヒント句です。
     */
    //CWK2-0171SI3 修正開始
    //private static final MessageHandlingHelper MHH
    //    = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupAlarmConfirmMesrInfoCustTermBilKoNmlDAO.class);
    private static final String HINT =
        DBUtil.createSelHint("INDEX(VBILL E_KIKIBILL_N5)", "SelectSetupAlarmConfirmMesrInfoCustTermBilKoNmlDAO");
    //CWK2-0171SI3 修正終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupAlarmConfirmMesrInfoCustTermBilKoNmlDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
     public SelectSetupAlarmConfirmMesrInfoCustTermBilKoNmlDAO(String userId) {
         super(FUNCTION_NAME, userId);
     }

     /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        SetupAlarmConfirmMesrInfoCustTermBO sqlBo = (SetupAlarmConfirmMesrInfoCustTermBO)bo;

        StringBuffer sb = new StringBuffer();
        if (sqlBo.getReferEastWestFlag() == 0 || sqlBo.getReferEastWestFlag() == 1) {
            //東西両センタ、または自センタよりデータを取得する場合
            sb.append("SELECT ");
            //CWK2-0171SI3 修正開始
            //sb.append(DBUtil.createSelHint("", "SelectSetupAlarmConfirmMesrInfoCustTermBilKoNmlDAO"));
            sb.append(HINT); //ヒント句
            //CWK2-0171SI3 修正終了
            sb.append("TSBIL.A_SITEN_CD A_SITEN_CD ");
            sb.append(",TSBIL.A_EIGYO_CD A_EIGYO_CD ");
            sb.append(",TSBIL.A_SC_CD A_SC_CD ");
            sb.append(",TSBIL.A_BILL_ID A_BILL_ID ");
            sb.append(",NVL(RTRIM(SITEN.A_SITEN_NM), '？？？？？') A_SITEN_NM ");
            sb.append(",NVL(RTRIM(EIGYO.A_EIGYO_NM), '？？？？？') A_EIGYO_NM ");
            sb.append(",NVL(RTRIM(SC.A_SC_NM), '？？？？？？？？？？') A_SC_NM ");
            sb.append(",NVL(RTRIM(VBILL.A_BILL_NM), '？？？？？？？？？？？？') A_BILL_NM ");
            sb.append(",NVL(MULT.A_CODE_PROP_NM,'　') A_CODE_PROP_NM ");
            sb.append(",SIKAN.A_SISNKAI_NM A_SISNKAI_NM ");
            sb.append("FROM ");
            sb.append("E_TS_KAKU_BILL TSBIL ");

            sb.append("INNER JOIN E_KIKIBILL VBILL ");

            sb.append("  INNER JOIN E_SITEN SITEN ");
            sb.append("  ON VBILL.A_SITEN_CD = SITEN.A_SITEN_CD ");
            sb.append("  AND SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("  AND SITEN.A_OPSSBT_CD = ? ");

            sb.append("  INNER JOIN E_EIGYO EIGYO ");
            sb.append("  ON VBILL.A_EIGYO_CD = EIGYO.A_EIGYO_CD ");
            sb.append("  AND EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("  INNER JOIN E_SC SC ");
            sb.append("  ON VBILL.A_SC_CD = SC.A_SC_CD ");
            sb.append("  AND SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("  INNER JOIN E_SISNKAI SIKAN ");
            sb.append("  ON VBILL.A_SISNKAI_CD = SIKAN.A_SISNKAI_CD ");
            sb.append("  AND SIKAN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("  LEFT JOIN E_MULTIPURP_CODE MULT ");
            sb.append("  ON MULT.A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' ");
            sb.append("  AND MULT.A_CODE_PROP = TO_CHAR(VBILL.A_BLRANK_CD) ");

            sb.append("ON TSBIL.A_TERM_ID = ? ");
            sb.append("AND TSBIL.A_USERKBN_CD = ? ");
            sb.append("AND TSBIL.A_SITEN_CD = VBILL.A_SITEN_CD ");
            sb.append("AND TSBIL.A_EIGYO_CD = VBILL.A_EIGYO_CD ");
            sb.append("AND TSBIL.A_SC_CD = VBILL.A_SC_CD ");
            sb.append("AND TSBIL.A_BILL_ID = VBILL.A_BILL_ID ");
            sb.append("AND VBILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        }
        if (sqlBo.getReferEastWestFlag() == 0) {
            //東西両センタから取得する場合
            sb.append("UNION ");
        }
        if (sqlBo.getReferEastWestFlag() == 0 || sqlBo.getReferEastWestFlag() == 2) {
            //東西両センタ、または対向センタよりデータを取得する場合
            sb.append("SELECT ");
            //CWK2-0171SI3 修正開始
            //sb.append(DBUtil.createSelHint("", "SelectSetupAlarmConfirmMesrInfoCustTermBilKoNmlDAO"));
            sb.append(HINT); //ヒント句
            //CWK2-0171SI3 修正終了
            sb.append("TSBIL.A_SITEN_CD A_SITEN_CD ");
            sb.append(",TSBIL.A_EIGYO_CD A_EIGYO_CD ");
            sb.append(",TSBIL.A_SC_CD A_SC_CD ");
            sb.append(",TSBIL.A_BILL_ID A_BILL_ID ");
            sb.append(",NVL(RTRIM(SITEN.A_SITEN_NM), '？？？？？') A_SITEN_NM ");
            sb.append(",NVL(RTRIM(EIGYO.A_EIGYO_NM), '？？？？？') A_EIGYO_NM ");
            sb.append(",NVL(RTRIM(SC.A_SC_NM), '？？？？？？？？？？') A_SC_NM ");
            sb.append(",NVL(RTRIM(VBILL.A_BILL_NM), '？？？？？？？？？？？？') A_BILL_NM ");
            sb.append(",NVL(MULT.A_CODE_PROP_NM,'　') A_CODE_PROP_NM ");
            sb.append(",SIKAN.A_SISNKAI_NM A_SISNKAI_NM ");
            sb.append("FROM ");
            sb.append("E_TS_KAKU_BILL TSBIL ");

            sb.append("INNER JOIN E_KIKIBILL@" + sqlBo.getDbLinkNm() + " VBILL ");

            sb.append("  INNER JOIN E_SITEN SITEN ");
            sb.append("  ON VBILL.A_SITEN_CD = SITEN.A_SITEN_CD ");
            sb.append("  AND SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("  AND SITEN.A_OPSSBT_CD = ? ");

            sb.append("  INNER JOIN E_EIGYO EIGYO ");
            sb.append("  ON VBILL.A_EIGYO_CD = EIGYO.A_EIGYO_CD ");
            sb.append("  AND EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("  INNER JOIN E_SC SC ");
            sb.append("  ON VBILL.A_SC_CD = SC.A_SC_CD ");
            sb.append("  AND SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("  INNER JOIN E_SISNKAI SIKAN ");
            sb.append("  ON VBILL.A_SISNKAI_CD = SIKAN.A_SISNKAI_CD ");
            sb.append("  AND SIKAN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("  LEFT JOIN E_MULTIPURP_CODE MULT ");
            sb.append("  ON MULT.A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' ");
            sb.append("  AND MULT.A_CODE_PROP = TO_CHAR(VBILL.A_BLRANK_CD) ");

            sb.append("ON TSBIL.A_TERM_ID = ? ");
            sb.append("AND TSBIL.A_USERKBN_CD = ? ");
            sb.append("AND TSBIL.A_SITEN_CD = VBILL.A_SITEN_CD ");
            sb.append("AND TSBIL.A_EIGYO_CD = VBILL.A_EIGYO_CD ");
            sb.append("AND TSBIL.A_SC_CD = VBILL.A_SC_CD ");
            sb.append("AND TSBIL.A_BILL_ID = VBILL.A_BILL_ID ");
            sb.append("AND VBILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        }
        sb.append("ORDER BY  A_SITEN_CD, A_EIGYO_CD, A_SC_CD,  A_BILL_ID  ");

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo) throws SQLException {
        int i = 1;
        SetupAlarmConfirmMesrInfoCustTermBO bo = (SetupAlarmConfirmMesrInfoCustTermBO)ibo;
        if (bo.getReferEastWestFlag() == 0 || bo.getReferEastWestFlag() == 1) {
            //自センタの条件
            // CWIII-0050SI 修正行
            //ps.setInt(i++, bo.getOpcSbtCd());              //東西OPC識別CD
            ps.setInt(i++, OpsSbtCdConstants.EAST);        // 東西OPC識別CD
            ps.setString(i++, bo.getTermId());             //端末管理ID
            ps.setInt(i++, bo.getUserKbnCd());             //ユーザ区分CD
        }
        if (bo.getReferEastWestFlag() == 0 || bo.getReferEastWestFlag() == 2) {
            // CWIII-0050SI 修正開始
            ////対向センタの条件
            //if (bo.getOpcSbtCd() == OpsSbtCdConstants.EAST) {
            //    ps.setInt(i++, OpsSbtCdConstants.WEST);    //東西OPC識別
            //} else {
            //    ps.setInt(i++, OpsSbtCdConstants.EAST);    //東西OPC識別
            //}
            ps.setInt(i++, OpsSbtCdConstants.WEST);
            // CWIII-0050SI 修正終了
            ps.setString(i++, bo.getTermId());             //端末管理ID
            ps.setInt(i++, bo.getUserKbnCd());             //ユーザ区分CD
        }

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        List list = new ArrayList();

        while (rs.next()) {
            SetupAlarmConfirmMesrInfoCustTermBO row = new SetupAlarmConfirmMesrInfoCustTermBO();
            row.setSitenCd(rs.getInt("A_SITEN_CD"));          //ブロック支店CD
            row.setEigyoCd(rs.getInt("A_EIGYO_CD"));          //県域支店CD
            row.setScCd(rs.getInt("A_SC_CD"));                //SCCD
            row.setBillId(rs.getString("A_BILL_ID"));         //ビルID
            row.setSitenNm(rs.getString("A_SITEN_NM"));       //ブロック支店名称
            row.setEigyoNm(rs.getString("A_EIGYO_NM"));       //県域支店名称
            row.setScNm(rs.getString("A_SC_NM"));             //SC名称
            row.setBillNm(rs.getString("A_BILL_NM"));         //ビル名称
            row.setBlRank(rs.getString("A_CODE_PROP_NM"));    //ビルランク
            row.setSisnkaiNm(rs.getString("A_SISNKAI_NM"));   //資産管理会社名称
            list.add(row);
        }

        return list;
    }
}

/*
 * $Log: SelectSetupAlarmConfirmMesrInfoCustTermBilKoNmlDAO.java,v $
 * Revision 1.5  2017/08/25 00:59:33  t.tagashira
 * SI故障一覧013対応
 *
 */
