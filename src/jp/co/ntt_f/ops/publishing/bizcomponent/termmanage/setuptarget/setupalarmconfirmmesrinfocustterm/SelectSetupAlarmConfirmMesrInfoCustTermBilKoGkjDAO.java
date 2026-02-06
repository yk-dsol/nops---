package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.setuptarget.setupalarmconfirmmesrinfocustterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupalarmconfirmmesrinfocustterm.SetupAlarmConfirmMesrInfoCustTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 激甚時のビル(個別指定)設定情報を取得するDAOクラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SelectSetupAlarmConfirmMesrInfoCustTermBilKoGkjDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupAlarmConfirmMesrInfoCustTermBilKoGkjDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_ALARM_CONFIRM_MESR_INFO_CUST_TERM_BIL_KO_GKJ";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupAlarmConfirmMesrInfoCustTermBilKoGkjDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
     public SelectSetupAlarmConfirmMesrInfoCustTermBilKoGkjDAO(String userId) {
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

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("", "SelectSetupAlarmConfirmMesrInfoCustTermBilKoGkjDAO"));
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

        sb.append("INNER JOIN V_KIKIBILL VBILL ");

        sb.append("  INNER JOIN E_SITEN SITEN ");
        sb.append("  ON VBILL.A_SITEN_CD = SITEN.A_SITEN_CD ");
        sb.append("  AND SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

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

        sb.append("ORDER BY ");
        sb.append("A_SITEN_CD ");
        sb.append(", A_EIGYO_CD ");
        sb.append(", A_SC_CD ");
        sb.append(", A_BILL_ID ");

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

        //自センタの条件
        ps.setString(i++, bo.getTermId());             //端末管理ID
        ps.setInt(i++, bo.getUserKbnCd());             //ユーザ区分CD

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
 * $Log: SelectSetupAlarmConfirmMesrInfoCustTermBilKoGkjDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
