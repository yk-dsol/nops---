package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.KyokuseiConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.RegIntMeasResultInfo;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 定間隔計測結果取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/11/28 CWIII-0169SI 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2017/11/28 田頭 翼 CWIII-0169SI 変更
 */
public final class RegIntMeasResultGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasResultGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定間隔計測結果取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "RegIntMeasResultGetDAO");


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public RegIntMeasResultGetDAO(String userId) {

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

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" A.A_TIME COLUMN1 ");
        sql.append(",A.A_KEISOKU COLUMN2 ");
        sql.append(",DECODE(A.A_KYOKUSEI, '" + KyokuseiConstants.MINUS + "', '-' , '') COLUMN3 ");
        sql.append(",A.A_KEISOKU_CD COLUMN4 ");
        sql.append(",CASE  ");
        sql.append(" WHEN A.A_KEISOKU_NM IS NULL AND A.A_KEISOKU_CD IS NOT NULL THEN '？？？？？？？？' ");
        sql.append(" ELSE A.A_KEISOKU_NM END COLUMN5 ");
        sql.append(",CASE  ");
        sql.append(" WHEN A.A_KEISOKUTANI_NM IS NULL AND A.A_KEISOKUTANI_CD IS NOT NULL THEN '？？？？' ");
        sql.append(" ELSE A.A_KEISOKUTANI_NM END COLUMN6 ");
        sql.append(",A.A_KEISOKU_ERR_CD COLUMN7 ");
        sql.append(",A.A_KEISOKUTANSISBT_CD COLUMN8 ");
        sql.append(",NVL(B.A_CODE_PROP1, '？？？？？') COLUMN9 ");
        sql.append("FROM ");
        sql.append(" E_TEIKAN A ");
        sql.append(",E_MULTIPURP_CODE B ");
        sql.append("WHERE ");
        sql.append("     A.A_TEIKAN_KID = ? ");
        sql.append(" AND A.A_SOTI_ID = ? ");
        sql.append(" AND A.A_KEISOKU_ERR_CD <> " + KeisokuErrCdConstants.NO_MEASUREMENT_TERMINAL);
        // CWIII-0169SI 変更開始
        //sql.append(" AND B.A_MULTCODE_ID (+) = " + MultipurpCodeManager.MEAS_VALUE_ERROR);
        //sql.append(" AND B.A_CODE_PROP (+) = A.A_KEISOKU_ERR_CD ");
        sql.append(" AND B.A_MULTCODE_ID (+) = '" + MultipurpCodeManager.MEAS_VALUE_ERROR + "'");
        sql.append(" AND B.A_CODE_PROP (+) = TO_CHAR(A.A_KEISOKU_ERR_CD) ");
        // CWIII-0169SI 変更終了
        sql.append(" AND B.A_YUKO_FROM_DT (+) <= SYSDATE ");
        sql.append(" AND B.A_YUKO_END_DT (+) > SYSDATE ");
        sql.append("ORDER BY ");
        sql.append(" COLUMN4 ");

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

        RegIntMeasResultGetBO paramBO = (RegIntMeasResultGetBO) bo;

        int index = 0;
        ps.setLong(++index, paramBO.getTeikanKId());
        ps.setString(++index, paramBO.getSotiId());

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
            while (rs.next()) {
                // 定間隔計測値情報
                RegIntMeasResultInfo rec = new RegIntMeasResultInfo();
                rec.setTime(rs.getTimestamp("COLUMN1"));
                rec.setKeisoku(rsWrap.getBigDecimal("COLUMN2"));
                rec.setKyokusei(rsWrap.getString("COLUMN3"));
                rec.setKeisokuCd(rsWrap.getIntNull("COLUMN4"));
                rec.setKeisokuNm(rsWrap.getString("COLUMN5"));
                rec.setKeisokutaniNm(rsWrap.getString("COLUMN6"));
                rec.setKeisokuErrCd((rsWrap.getBigDecimal("COLUMN7")).intValue());
                rec.setKeisokutansiSbtCd(rsWrap.getIntNull("COLUMN8"));
                rec.setKeisokuErrVal(rs.getString("COLUMN9"));
                list.add(rec);
            }
        }
        return list;
    }

}

/*
 * $Log: RegIntMeasResultGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
