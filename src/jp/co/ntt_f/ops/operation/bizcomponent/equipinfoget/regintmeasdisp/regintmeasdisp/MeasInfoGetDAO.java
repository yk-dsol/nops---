package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IMeasInfoGetBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.MeasInfoBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 計測情報取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/17 CWK2-0139PT 対応。
 *            2005/12/13 CWK2-0266PT 対応。
 *            2006/05/31 CWK2-0085PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/05/31 伊藤 正顕 CWK2-0085 PT2 SQL改善
 */
public class MeasInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測情報取得";

    /**
     * ヒント句です。
     */
    //CWK2-0085PT2 修正開始
//    private static final String HINT = DBUtil.createSelHint(
//            "INDEX(C E_MULTIPURP_CODE_N1)", "MeasInfoGetDAO");
    private static final String HINT = DBUtil.createSelHint(
            "INDEX(T E_TEIKAN_N5) INDEX(C E_MULTIPURP_CODE_N1)", "MeasInfoGetDAO");
    //CWK2-0085PT2 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MeasInfoGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    public String createSql(IBusinessObject bo) {

        // 計測情報取得処理実行パラメータ
        IMeasInfoGetBO paramBO = (IMeasInfoGetBO) bo;

        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" T.A_SOTI_ID");
        sql.append(", T.A_KEISOKU_CD");

        sql.append(", CASE WHEN T.A_KEISOKU_NM IS NULL AND T.A_KEISOKU_CD IS NOT NULL THEN '？？？？？？？？'");
        sql.append(" ELSE T.A_KEISOKU_NM END KEISOKU_NM");
        sql.append(", T.A_KEISOKUTANSISBT_CD");
        sql.append(", T.A_KEISOKUTANI_CD");
        sql.append(", CASE WHEN T.A_KEISOKUTANI_NM IS NULL AND T.A_KEISOKUTANI_CD IS NOT NULL THEN '？？？？'");
        sql.append(" ELSE T.A_KEISOKUTANI_NM END KEISOKUTANI_NM");
        sql.append(", T.A_KYOKUSEI");
        sql.append(", T.A_KEISOKU");
        sql.append(", T.A_KEISOKU_ERR_CD");
        sql.append(", NVL(C.A_CODE_PROP1, '？？？？？') KEISOKU_ERR_NM");

        sql.append(" FROM");
        sql.append(" E_TEIKAN T");
        sql.append(", E_MULTIPURP_CODE C");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(", E_OK_KAN_SET_SISN CK");
        }
        sql.append(" WHERE");
        sql.append(" T.A_BILL_ID = ?");
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            sql.append(" AND T.A_SOTI_ID IN (");
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append(")");
        }
        sql.append(" AND T.A_KEISOKU_ERR_CD != " + KeisokuErrCdConstants.NO_MEASUREMENT_TERMINAL);
        sql.append(" AND C.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.MEAS_VALUE_ERROR + "'");
        sql.append(" AND C.A_CODE_PROP(+) = T.A_KEISOKU_ERR_CD");
        sql.append(" AND C.A_YUKO_FROM_DT(+) <= SYSDATE");
        sql.append(" AND C.A_YUKO_END_DT(+) > SYSDATE");
         if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK.A_TERM_ID = ?");
            sql.append(" AND CK.A_SISNKAI_CD = T.A_SISNKAI_CD");
         }
         sql.append(" ORDER BY A_SOTI_ID, T.A_KEISOKU_CD");

        return sql.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        IMeasInfoGetBO paramBO = (IMeasInfoGetBO) bo;

        int index = 1;

        ps.setString(index++, paramBO.getBillId());
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                ps.setString(index++, paramBO.getDivId()[i]);
            }
        }
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
        }

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 返す java.util.List のエレメントは計測情報(MeasInfoBO)のみ設定されています。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();
        ResultSetWrap rsw = new ResultSetWrap(rs);

        while (rsw.next()) {

            // 計測情報
            MeasInfoBO measInfoBO = new MeasInfoBO();

            // 装置ID
            measInfoBO.setDivId(rsw.getString("A_SOTI_ID"));
            // 計測内容CD
            measInfoBO.setKeisokuCd(rsw.getIntNull("A_KEISOKU_CD"));
            // 計測内容名称
            measInfoBO.setKeisokuNm(rsw.getString("KEISOKU_NM"));
            // 計測端子種別CD
            measInfoBO.setKeisokutansisbtCd(rsw.getIntNull("A_KEISOKUTANSISBT_CD"));
            // 計測単位CD
            measInfoBO.setKeisokutaniCd(rsw.getIntNull("A_KEISOKUTANI_CD"));
            // 計測単位名称
            measInfoBO.setKeisokutaniNm(rsw.getString("KEISOKUTANI_NM"));
            // 極性
            measInfoBO.setKyokusei(rsw.getString("A_KYOKUSEI"));
            // 計測値
            measInfoBO.setKeisoku(rsw.getBigDecimal("A_KEISOKU"));
            // 計測値エラーコード
            measInfoBO.setKeisokuErrCd(rsw.getIntNull("A_KEISOKU_ERR_CD"));
            // 計測値エラー名称
            measInfoBO.setKeisokuErrNm(rsw.getString("KEISOKU_ERR_NM"));

            list.add(measInfoBO);
        }

        return list;
    }



}

/*
 * $Log: MeasInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */