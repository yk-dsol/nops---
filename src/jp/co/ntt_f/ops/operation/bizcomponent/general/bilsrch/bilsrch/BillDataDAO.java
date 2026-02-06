package jp.co.ntt_f.ops.operation.bizcomponent.general.bilsrch.bilsrch;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch.BilDataReqBO;
import jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch.BilDataResBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ビル情報検索（東西全国）処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class BillDataDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BillDataDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル情報検索（東西全国）処理";

    /**
     * ヒント句1です。
     */
    private static final String HINT1 = DBUtil.createSelHint("", "BillDataDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT2 = DBUtil.createSelHint("INDEX(B E_SC_N1)", "BillDataDAO");


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public BillDataDAO(String userId) {

        super(FUNCTION_NAME, userId);
    }


    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        BilDataReqBO condBO = (BilDataReqBO)bo;

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT1);
        sql.append(" STEP1.A_SITEN_CD AS COLUMN1, ");
        sql.append(" A.A_OPSSBT_CD AS COLUMN2, ");
        sql.append(" A.A_SITEN_NM AS COLUMN3, ");
        sql.append(" STEP1.A_EIGYO_CD AS COLUMN4, ");
        sql.append(" B.A_EIGYO_NM AS COLUMN5, ");
        sql.append(" STEP1.A_SC_CD AS COLUMN6, ");
        sql.append(" C.A_SC_NM AS COLUMN7, ");
        sql.append(" STEP1.A_SISNKAI_CD AS COLUMN8, ");
        sql.append(" D.A_SISNKAI_NM AS COLUMN9, ");
        sql.append(" STEP1.A_BILL_ID AS COLUMN10, ");
        sql.append(" STEP1.A_BILL_NM AS COLUMN11, ");
        sql.append(" STEP1.A_BILL_KNM AS COLUMN12, ");
        sql.append(" STEP1.A_BLRANK_CD AS COLUMN13, ");
        sql.append(" STEP2.A_CODE_PROP_NM AS COLUMN14 ");

        sql.append("FROM ");
        sql.append(" E_SITEN A, ");
        sql.append(" E_EIGYO B, ");
        sql.append(" E_SC C, ");
        sql.append(" E_SISNKAI D, ");
        sql.append(" (" + createSqlStep1(condBO) + ") STEP1, ");
        sql.append(" (" + createSqlStep2() + ") STEP2 ");

        sql.append("WHERE ");
        sql.append(" A.A_SITEN_CD(+) = STEP1.A_SITEN_CD ");
        sql.append(" AND A.A_GENYOU_FLG(+) = ? ");
        sql.append(" AND B.A_EIGYO_CD(+) = STEP1.A_EIGYO_CD ");
        sql.append(" AND B.A_GENYOU_FLG(+) = ? ");
        sql.append(" AND C.A_SC_CD(+) =  STEP1.A_SC_CD ");
        sql.append(" AND C.A_GENYOU_FLG(+) = ? ");
        sql.append(" AND D.A_SISNKAI_CD(+) = STEP1.A_SISNKAI_CD ");
        sql.append(" AND D.A_GENYOU_FLG(+) = ? ");
        sql.append(" AND STEP2.A_CODE_PROP(+) = STEP1.A_BLRANK_CD ");
        if (condBO.getGyokakuFlg() == BilDataReqBO.GYOKAKU_MODE_ON) {
            sql.append(" AND STEP1.A_GYKKNS_FLG <> ? ");
        }
        sql.append("ORDER BY ");
        sql.append(" COLUMN12, ");
        sql.append(" COLUMN10 ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(STEP1)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    private String createSqlStep1(BilDataReqBO bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT2);
        sql.append(" X.A_BILL_ID, ");
        sql.append(" X.A_SITEN_CD, ");
        sql.append(" X.A_EIGYO_CD, ");
        sql.append(" X.A_SC_CD, ");
        sql.append(" X.A_BILL_NM, ");
        sql.append(" X.A_BILL_KNM, ");
        sql.append(" X.A_SISNKAI_CD, ");
        sql.append(" X.A_BLRANK_CD, ");
        sql.append(" NVL(Y.A_GYKKNS_FLG, 0) A_GYKKNS_FLG ");
        sql.append("FROM ");
        sql.append(" E_KIKIBILL X, ");
        sql.append(" E_SC Y ");
        sql.append("WHERE ");
        sql.append(" X.A_GENYOU_FLG = ? ");
        sql.append(" AND X.A_SITEN_CD = ? ");
        if (bo.getEigyoCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND X.A_EIGYO_CD = ? ");
        }
        if (bo.getScCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND X.A_SC_CD = ? ");
        }
        if (bo.getSisnkaiCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND X.A_SISNKAI_CD = ? ");
        }
        if (bo.getBillNm() != null) {
            sql.append(" AND (X.A_BILL_NM LIKE ? ");
            sql.append("      OR X.A_BILL_KNM LIKE ? ) ");
        }
        sql.append(" AND Y.A_SC_CD(+) = X.A_SC_CD ");
        sql.append(" AND Y.A_GENYOU_FLG(+) = ? ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(STEP2)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL文
     */
    private String createSqlStep2() {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(" A_CODE_PROP, ");
        sql.append(" A_CODE_PROP_NM ");
        sql.append("FROM ");
        sql.append(" E_MULTIPURP_CODE ");
        sql.append("WHERE ");
        sql.append(" A_MULTCODE_ID = ? ");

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

        BilDataReqBO paramBO = (BilDataReqBO) bo;

        int index = 0;

        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, paramBO.getSitenCd());
        if (paramBO.getEigyoCd() != NullValueConstants.INT_NULL) {
            ps.setInt(++index, paramBO.getEigyoCd());
        }
        if (paramBO.getScCd() != NullValueConstants.INT_NULL) {
            ps.setInt(++index, paramBO.getScCd());
        }
        if (paramBO.getSisnkaiCd() != NullValueConstants.INT_NULL) {
            ps.setInt(++index, paramBO.getSisnkaiCd());
        }
        if (paramBO.getBillNm() != null) {
            ps.setString(++index, "%" + paramBO.getBillNm() + "%");
            ps.setString(++index, "%" + paramBO.getBillNm() + "%");
        }
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setString(++index, MultipurpCodeManager.BILL_RANK);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        if (paramBO.getGyokakuFlg() == BilDataReqBO.GYOKAKU_MODE_ON) {
            ps.setInt(++index, paramBO.getGyokakuFlg());
        }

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
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();
        if (rs != null) {
            ResultSetWrap rsWrap = new ResultSetWrap(rs);
            while (rsWrap.next()) {
                // １レコード分の検索結果をMapにセットします。
                Map row = new HashMap();
                int sitenCd = rsWrap.getIntNull("COLUMN1");
                String sitenNm = rs.getString("COLUMN3");
                if (sitenNm == null) {
                    // ブロック支店名称が未設定の場合
                    if (sitenCd == NullValueConstants.INT_NULL) {
                        sitenNm = "－";
                    } else {
                        sitenNm = "？？？？？";
                    }
                }
                row.put(BilDataResBO.SITEN_CD, new Integer(sitenCd));
                row.put(BilDataResBO.OPSSBT_CD, new Integer(rsWrap.getIntNull("COLUMN2")));
                row.put(BilDataResBO.SITEN_NM, sitenNm);

                int eigyoCd = rsWrap.getIntNull("COLUMN4");
                String eigyoNm = rs.getString("COLUMN5");
                if (eigyoNm == null) {
                    // 県域支店名称が未設定の場合
                    if (eigyoCd == NullValueConstants.INT_NULL) {
                        eigyoNm = "－";
                    } else {
                        eigyoNm = "？？？？？";
                    }
                }
                row.put(BilDataResBO.EIGYO_CD, new Integer(eigyoCd));
                row.put(BilDataResBO.EIGYO_NM, eigyoNm);

                int scCd = rsWrap.getIntNull("COLUMN6");
                String scNm = rs.getString("COLUMN7");
                if (scNm == null) {
                    // サービスセンタ名称が未設定の場合
                    if (scCd == NullValueConstants.INT_NULL) {
                        scNm = "－";
                    } else {
                        scNm = "？？？？？？？？？？";
                    }
                }
                row.put(BilDataResBO.SC_CD, new Integer(scCd));
                row.put(BilDataResBO.SC_NM, scNm);

                int sisnkaiCd = rsWrap.getIntNull("COLUMN8");
                String sisnkaiNm = rs.getString("COLUMN9");
                if (sisnkaiNm == null) {
                    // 資産管理会社名称が未設定の場合
                    if (sisnkaiCd == NullValueConstants.INT_NULL) {
                        sisnkaiNm = "－";
                    } else {
                        sisnkaiNm = "？？？？？？？？？？？？？？？？？？？？";
                    }
                }
                row.put(BilDataResBO.SISNKAI_CD, new Integer(sisnkaiCd));
                row.put(BilDataResBO.SISNKAI_NM, sisnkaiNm);

                row.put(BilDataResBO.BILL_ID, rs.getString("COLUMN10"));
                row.put(BilDataResBO.BILL_NM, rs.getString("COLUMN11"));
                String billKnm = rs.getString("COLUMN12");
                if (billKnm == null) {
                    billKnm = "－";
                }
                row.put(BilDataResBO.BILL_KNM, billKnm);
                row.put(BilDataResBO.BLRANK_CD, new Integer(rsWrap.getIntNull("COLUMN13")));

                String blrankNm = rs.getString("COLUMN14");
                if (blrankNm == null) {
                    // ビルランク名称が未設定の場合
                    blrankNm = "？";
                }
                row.put(BilDataResBO.BLRANK_NM, blrankNm);

                // セットが完了したHashMapをリストに追加します
                list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: BillDataDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
