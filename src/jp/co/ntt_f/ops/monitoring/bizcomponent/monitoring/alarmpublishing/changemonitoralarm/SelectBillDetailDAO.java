package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmpublishing.changemonitoralarm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 変換警報にて使用されるビル必要項目を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/17 CWK2-0149 対応。
 *            2005/12/27 CWK2-0252 対応。
 *            2006/01/31 CWK2-0021 SI3 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @see AbstractSelectDAO
 */
public final class SelectBillDetailDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectBillDetailDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUCTION_NAME = "警報変換ビル項目検索処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint(
                "USE_NL(E_KIKIBILL E_SITEN E_EIGYO E_SC E_SISNKAI E_MULTIPURP_CODE)"
                + " INDEX(E_SITEN E_SITEN_N1) INDEX(E_KEIHO_MASK_MNG E_KEIHO_MASK_MNG_U1)"
                + " INDEX(E_SC E_SC_N1) INDEX(E_SOTI_POS_MNG E_SOTI_POS_MNG_P)"
                , "SelectBillDetailDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SelectBillDetailDAO() {
        super(FUCTION_NAME, null);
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
        sb.append(HINT + " ");
        sb.append("E_SITEN.A_SITEN_CD, ");
        sb.append("E_SITEN.A_SITEN_NM A_SITEN_NM, ");
        sb.append("E_EIGYO.A_EIGYO_CD, ");
        sb.append("E_EIGYO.A_EIGYO_NM A_EIGYO_NM, ");
        sb.append("E_SC.A_SC_CD, ");
        sb.append("E_SC.A_SC_NM A_SC_NM, ");
        sb.append("E_KIKIBILL.A_BILL_ID A_BILL_ID, ");
        sb.append("E_KIKIBILL.A_BILL_NM A_BILL_NM, ");
        sb.append("E_KIKIBILL.A_BILL_KNM A_BILL_KNM, ");
        sb.append("E_KIKIBILL.A_BLRANK_CD A_BLRANK_CD, ");
        sb.append("E_MULTIPURP_CODE.A_CODE_PROP_NM A_CODE_PROP_NM, ");
        sb.append("E_KIKIBILL.A_SISNKAI_CD, ");
        sb.append("E_SISNKAI.A_SISNKAI_NM A_SISNKAI_NM, ");
        sb.append("E_KIKIBILL.A_TOKUTEI_ON_FLG ");
        sb.append("FROM ");
        sb.append("((((E_KIKIBILL INNER JOIN E_SITEN ON E_KIKIBILL.A_SITEN_CD = E_SITEN.A_SITEN_CD) "
                + "INNER JOIN E_EIGYO ON E_KIKIBILL.A_EIGYO_CD = E_EIGYO.A_EIGYO_CD) INNER JOIN E_SC "
                + "ON E_KIKIBILL.A_SC_CD = E_SC.A_SC_CD) INNER JOIN E_SISNKAI "
                + "ON E_KIKIBILL.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD) INNER JOIN E_MULTIPURP_CODE "
                + "ON TO_CHAR(E_KIKIBILL.A_BLRANK_CD) = E_MULTIPURP_CODE.A_CODE_PROP ");
        sb.append("WHERE ");
        sb.append("(((E_SITEN.A_GENYOU_FLG) = " + GenyouFlgConstants.FLAG_ON + ") AND ");
        sb.append("((E_EIGYO.A_GENYOU_FLG) = " + GenyouFlgConstants.FLAG_ON + ") AND ");
        sb.append("((E_SC.A_GENYOU_FLG) = " + GenyouFlgConstants.FLAG_ON + ") AND ");
        sb.append("((E_KIKIBILL.A_GENYOU_FLG) = " + GenyouFlgConstants.FLAG_ON + ") AND ");
        sb.append("((E_SISNKAI.A_GENYOU_FLG) = " + GenyouFlgConstants.FLAG_ON + ") AND ");
        sb.append("((E_MULTIPURP_CODE.A_MULTCODE_ID) = ?) AND ");
        sb.append("((E_KIKIBILL.A_BILL_ID) = ?))");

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

        AlarmBO bo = (AlarmBO)ibo;

        int index = 1;
        ps.setString(index++, bo.getBillRk());
        ps.setString(index++, bo.getBillId());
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
        AlarmBO row = new AlarmBO();

        while (rs.next()) {
            row.setSitenCd(rs.getInt("A_SITEN_CD"));
            row.setSitenNm(rs.getString("A_SITEN_NM"));
            row.setEigyoCd(rs.getInt("A_EIGYO_CD"));
            row.setEigyoNm(rs.getString("A_EIGYO_NM"));
            row.setScCd(rs.getInt("A_SC_CD"));
            row.setScNm(rs.getString("A_SC_NM"));
            row.setBillId(rs.getString("A_BILL_ID"));
            row.setBillNm(rs.getString("A_BILL_NM"));
            row.setBillKnm(rs.getString("A_BILL_KNM"));
            row.setBlrankCd(rs.getInt("A_BLRANK_CD"));
            row.setBillRk(rs.getString("A_CODE_PROP_NM"));
            row.setKSisnkaiCd(rs.getInt("A_SISNKAI_CD"));
            row.setKSisnkaiNm(rs.getString("A_SISNKAI_NM"));
            row.setTokuteiOnFlg(rs.getInt("A_TOKUTEI_ON_FLG"));

            list.add(row);
        }
        return list;
    }
}

/*
 * $Log: SelectBillDetailDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */