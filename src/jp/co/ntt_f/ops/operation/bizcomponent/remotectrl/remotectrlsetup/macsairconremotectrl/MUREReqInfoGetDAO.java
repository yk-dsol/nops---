package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
//CWK2-0174PT2 追加開始
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
//CWK2-0174PT2 追加終了
//CWK2-0174PT2 削除開始
//import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
//CWK2-0174PT2 削除終了
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] MURE要求中情報の取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/19 CWK2-0083 SP 対応。
 *            2006/09/08 CWK2-0174 PT2 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梅崎 聡
 * @author 2006/09/08 瀧宮 善正 CWK2-0174 PT2 故障対応
 */
public final class MUREReqInfoGetDAO
        extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MUREReqInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "MURE要求中情報の取得";

    /**
     * ヒント句です。
     */
    //CWK2-0174PT2 修正開始
//    private static final String HINT = DBUtil.createSelHint("", "MUREReqInfoGetDAO");
    private static final String HINT = DBUtil.createSelHint
    ("ORDERED INDEX(e E_MACS_REMCONTL_K_N1) INDEX(d E_MACS_REMCONTL_S_N2)"
    + " INDEX(c E_ONDOGROUP_P) INDEX(b E_REQUEST_N7) INDEX(a E_REMCONTL_N1) USE_NL(a b c d e)"
    , "MUREReqInfoGetDAO");
    //CWK2-0174PT2 修正終了

    /**
     * SQLです。
     */
    private static final String SQL
                        = "SELECT"
                            + HINT
    //CWK2-0174PT2 修正開始
//                            + " A_ZONE_NO"
//                            + ",A_UNIT_NO"
//                            + ",A_CONTL_KBN"
//                            + " FROM"
//                            + " E_SEIGYO_REQ"
//                            + " WHERE"
//                            + " A_YOUKYUK_ID = ?"
//                            + " AND"
//                            + " A_CONTL_KBN != ?"
//                            + " AND"
//                            + " (A_IRAI_STS_CD = ? OR A_IRAI_STS_CD = ?)"
//                            + " ORDER BY"
//                            + " A_ZONE_NO"
//                            + ",A_UNIT_NO";
                            + " d.A_ZONE_NO AS COLUMN1"
                            + ",d.A_UNIT_NO AS COLUMN2"
                            + ",e.A_ERROR_CD AS COLUMN3"
                            + ",e.A_ONDO_SET AS COLUMN4"
                            + ",a.A_CONTL_KBN AS COLUMN5"
                            + ",a.A_JIKKOU_DT AS COLUMN6"
                            + " FROM"
                            + " E_REMCONTL a"
                            + ",E_REQUEST b"
                            + ",E_ONDOGROUP c"
                            + ",E_MACS_REMCONTL_S d"
                            + ",E_MACS_REMCONTL_K e"
                            + " WHERE"
                            + " a.A_SOTI_ID = ?"
                            + " AND a.A_CONTL_KBN = ?"
                            + " AND b.A_SOTI_ID = a.A_SOTI_ID"
                            + " AND c.A_ONDG_ID = b.A_ONDG_ID"
                            + " AND a.A_JIKKOU_DT > c.A_REC_TIMESTAMP"
                            + " AND d.A_ENKSE_ID = a.A_ENKSE_ID"
                            + " AND d.A_SEIGYO_NO <> 1"
                            + " AND e.A_ERROR_CD = ?"
                            + " AND e.A_MACS_SEIGYOS_ID = d.A_MACS_SEIGYOS_ID"
                            + " AND e.A_ERROR_CD <> ?"
                            + " UNION"
                            + " SELECT"
                            + HINT
                            + " d.A_ZONE_NO AS COLUMN1"
                            + ",d.A_UNIT_NO AS COLUMN2"
                            + ",e.A_ERROR_CD AS COLUMN3"
                            + ",e.A_ONDO_SET AS COLUMN4"
                            + ",a.A_CONTL_KBN AS COLUMN5"
                            + ",a.A_JIKKOU_DT AS COLUMN6"
                            + " FROM"
                            + " E_REMCONTL a"
                            + ",E_REQUEST b"
                            + ",E_ONDOGROUP c"
                            + ",E_MACS_REMCONTL_S d"
                            + ",E_MACS_REMCONTL_K e"
                            + " WHERE"
                            + " a.A_SOTI_ID = ?"
                            + " AND a.A_CONTL_KBN = ?"
                            + " AND b.A_SOTI_ID = a.A_SOTI_ID"
                            + " AND c.A_ONDG_ID = b.A_ONDG_ID"
                            + " AND a.A_JIKKOU_DT > c.A_REC_TIMESTAMP"
                            + " AND d.A_ENKSE_ID = a.A_ENKSE_ID"
                            + " AND d.A_SEIGYO_NO = 1"
                            + " AND d.A_ONDO_SET <> ' '"
                            + " AND e.A_MACS_SEIGYOS_ID = d.A_MACS_SEIGYOS_ID"
                            + " AND e.A_ERROR_CD = ?"
                            + " ORDER BY"
                            + " COLUMN2"
                            + " ,COLUMN6 DESC";
    //CWK2-0174PT2 修正終了

    //--------------------------------------------------------------------------


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MUREReqInfoGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        // SQL
        StringBuffer sql = new StringBuffer(SQL);

        return sql.toString();
    }


    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
            throws SQLException {

        MUREReqInfoGetBO paramBO = (MUREReqInfoGetBO) bo;

        // パラメータインデックス
        int index = 0;

        //CWK2-0174PT2 修正開始
//        // 要求管理ID
//        ps.setLong(++index, paramBO.getYoukyukId());
//        // 制御区分
//        ps.setInt(++index, ContlKbnCdConstants.TEMPT_GET);
//        // 依頼状態CD
//        ps.setInt(++index, IraiStsCdConstants.REQUEST);
//        ps.setInt(++index, IraiStsCdConstants.CONNECTION);

        // 監視装置ID
        ps.setString(++index, paramBO.getSotiId());
        // 制御区分
        ps.setInt(++index, ContlKbnCdConstants.SERIAL_MACS);
        // エラーCD（未設定）
        ps.setString(++index, ErrorCdConstants.ERROR_CD_UNSET);
        // エラーCD
        ps.setString(++index, ErrorCdConstants.SERIAL_CONTROL_IMPOSSIBLE);
        ps.setString(++index, paramBO.getSotiId());
        ps.setInt(++index, ContlKbnCdConstants.TEMPT_CHANGE);
        ps.setString(++index, ErrorCdConstants.ERROR_CD_UNSET);
        //CWK2-0174PT2 修正終了

        return ps;
    }


    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs)
            throws SQLException {

        List list = new ArrayList();

        // 検索結果
        if (rs != null) {
            while (rs.next()) {
                MUREReqInfoGetBO resultBO = new MUREReqInfoGetBO();

                //CWK2-0174PT2 修正開始
//                // ゾーン番号
//                resultBO.setZoneNo(rs.getString("A_ZONE_NO"));
//                // MACS空調ユニット番号
//                resultBO.setUnitNo(rs.getString("A_UNIT_NO"));
//                // 制御区分
//                resultBO.setContlKbn(rs.getInt("A_CONTL_KBN"));
                // ゾーン番号
                resultBO.setZoneNo(rs.getString("COLUMN1"));
                // MACS空調ユニット番号
                resultBO.setUnitNo(rs.getString("COLUMN2"));
                // エラーCD
                resultBO.setErrorCd(rs.getString("COLUMN3"));
                // 温度設定値
                resultBO.setOndoSet(rs.getString("COLUMN4"));
                // 制御区分
                resultBO.setContlKbn(rs.getInt("COLUMN5"));
                //CWK2-0174PT2 修正終了

                list.add(resultBO);
            }
        }

        return list;
    }
}

/*
 * $Log: MUREReqInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
