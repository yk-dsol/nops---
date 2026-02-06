package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
//CWK2-0184PT2 追加開始
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
//CWK2-0184PT2 追加終了
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.EngStrgbatUntenTmInfo;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] エンジン・蓄電池運転時間情報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/19 CWK2-0184PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/06/19 伊藤正顕 CWK2-0184 PT2 故障改修
 */
public final class EngStrgbatUntenTmInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EngStrgbatUntenTmInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "エンジン・蓄電池運転時間情報取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EngStrgbatUntenTmInfoGetDAO");


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EngStrgbatUntenTmInfoGetDAO(String userId) {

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
        //CWK2-0184PT2 修正開始
//        sql.append("SELECT ");
//        sql.append(HINT);
//        sql.append(" A.A_ENGBATSBT_CD AS COLUMN1 ");
//        sql.append(",A.A_SOUCHI_COND AS COLUMN2 ");
//        sql.append(",TRUNC((A.A_UNTEN_DT - SYSDATE) * 24 * 60 * 60 * 1000) AS COLUMN3 ");
//        sql.append(",A.A_UNTEN_IM_TM AS COLUMN4 ");
//        sql.append(",NVL(B.A_CODE_PROP1, '？？？？？？？？？？') AS COLUMN5 ");
//        sql.append(",NVL(B.A_CODE_PROP2, '？？？？') AS COLUMN6 ");
//        sql.append("FROM ");
//        sql.append(" E_UNTEN_TM A ");
//        sql.append(",E_MULTIPURP_CODE B ");
//        sql.append("WHERE ");
//        sql.append("     A.A_SOTI_ID = ? ");
//        sql.append(" AND B.A_MULTCODE_ID (+) = " + MultipurpCodeManager.ENGINE_BATTERY_TIME);
//        sql.append(" AND B.A_CODE_PROP (+) = SUBSTR(A.A_ENGBATSBT_CD, 0, 1) ");
//        sql.append(" AND B.A_YUKO_FROM_DT (+) <= SYSDATE ");
//        sql.append(" AND B.A_YUKO_END_DT (+) > SYSDATE ");

        sql.append(sqlPattern1());
        sql.append(" UNION ");
        sql.append(sqlPattern2());
        //CWK2-0184PT2 修正終了

        sql.append(" ORDER BY ");
        sql.append(" COLUMN1 DESC ");
        return sql.toString();

    }


    /**
     * <p>[概 要] SQLパターン１を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0184PT2 対応により追加。</p>
     * @return SQL文
     */
    private String sqlPattern1() {

        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" A.A_ENGBATSBT_CD AS COLUMN1 ");
        sql.append(",A.A_SOUCHI_COND AS COLUMN2 ");
        sql.append(",TRUNC((A.A_UNTEN_DT - SYSDATE) * 24 * 60 * 60 * 1000) AS COLUMN3 ");
        sql.append(",A.A_UNTEN_IM_TM AS COLUMN4 ");
        sql.append(",NVL(B.A_CODE_PROP1, '？？？？？？？？？？') AS COLUMN5 ");
        sql.append(",NVL(B.A_CODE_PROP2, '？？？？') AS COLUMN6 ");
        sql.append(",C.A_KEIHO_ID AS COLUMN7 ");
        sql.append("FROM ");
        sql.append(" E_UNTEN_TM A ");
        sql.append(",E_MULTIPURP_CODE B ");
        sql.append(",E_KEIHO C ");
        sql.append("WHERE ");
        sql.append("     A.A_SOTI_ID = ? ");
        sql.append(" AND SUBSTR(A.A_ENGBATSBT_CD, 0, 1) = 'E' ");
        sql.append(" AND B.A_MULTCODE_ID (+) = " + MultipurpCodeManager.ENGINE_BATTERY_TIME);
        sql.append(" AND B.A_CODE_PROP (+) = SUBSTR(A.A_ENGBATSBT_CD, 0, 1) ");
        sql.append(" AND B.A_YUKO_FROM_DT (+) <= SYSDATE ");
        sql.append(" AND B.A_YUKO_END_DT (+) > SYSDATE ");
        sql.append(" AND C.A_SOTI_ID (+) = A.A_SOTI_ID ");
        sql.append(" AND C.A_TIKITANSISBT_CD (+) = " + TikiTansiSbtCdConstants.ENGINE_OPERATION);

        return sql.toString();
    }


    /**
     * <p>[概 要] SQLパターン２を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0184PT2 対応により追加。</p>
     * @return SQL文
     */
    private String sqlPattern2() {

        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" A.A_ENGBATSBT_CD AS COLUMN1 ");
        sql.append(",A.A_SOUCHI_COND AS COLUMN2 ");
        sql.append(",TRUNC((A.A_UNTEN_DT - SYSDATE) * 24 * 60 * 60 * 1000) AS COLUMN3 ");
        sql.append(",A.A_UNTEN_IM_TM AS COLUMN4 ");
        sql.append(",NVL(B.A_CODE_PROP1, '？？？？？？？？？？') AS COLUMN5 ");
        sql.append(",NVL(B.A_CODE_PROP2, '？？？？') AS COLUMN6 ");
        sql.append(",C.A_KEIHO_ID AS COLUMN7 ");
        sql.append("FROM ");
        sql.append(" E_UNTEN_TM A ");
        sql.append(",E_MULTIPURP_CODE B ");
        sql.append(",E_KEIHO C ");
        sql.append("WHERE ");
        sql.append("     A.A_SOTI_ID = ? ");
        sql.append(" AND SUBSTR(A.A_ENGBATSBT_CD, 0, 1) = 'B' ");
        sql.append(" AND B.A_MULTCODE_ID (+) = " + MultipurpCodeManager.ENGINE_BATTERY_TIME);
        sql.append(" AND B.A_CODE_PROP (+) = SUBSTR(A.A_ENGBATSBT_CD, 0, 1) ");
        sql.append(" AND B.A_YUKO_FROM_DT (+) <= SYSDATE ");
        sql.append(" AND B.A_YUKO_END_DT (+) > SYSDATE ");
        sql.append(" AND C.A_SOTI_ID (+) = A.A_SOTI_ID ");
        sql.append(" AND C.A_TIKITANSISBT_CD (+) = " + TikiTansiSbtCdConstants.BATTERY_DISCHARGE);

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

        EngStrgbatUntenTmInfoGetBO paramBO = (EngStrgbatUntenTmInfoGetBO) bo;

        int index = 0;
        ps.setString(++index, paramBO.getSotiId());
        //CWK2-0184PT2 追加開始
        ps.setString(++index, paramBO.getSotiId());
        //CWK2-0184PT2 追加終了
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
                // エンジン・蓄電池運転時間情報
                EngStrgbatUntenTmInfo rec = new EngStrgbatUntenTmInfo();
                rec.setEngbatsbtCd(rsWrap.getString("COLUMN1"));
                rec.setSouchiCond(rsWrap.getBigDecimal("COLUMN2").intValue());
                rec.setDateDiff(rsWrap.getLongNull("COLUMN3"));
                rec.setUntenImTm(rsWrap.getIntNull("COLUMN4"));
                rec.setTimeNm(rsWrap.getString("COLUMN5"));
                rec.setCalculateImpNm(rsWrap.getString("COLUMN6"));
                //CWK2-0184PT2 追加開始
                rec.setKeihoId(rsWrap.getLongNull("COLUMN7"));
                //CWK2-0184PT2 追加終了
                list.add(rec);
            }
        }
        return list;
    }

}

/*
 * $Log: EngStrgbatUntenTmInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
