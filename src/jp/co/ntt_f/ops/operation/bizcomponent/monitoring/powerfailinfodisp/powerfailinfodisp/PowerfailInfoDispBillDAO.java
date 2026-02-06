package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.powerfailinfodisp.powerfailinfodisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailinfodisp.powerfailinfodisp.PowerfailInfoDispBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 停電情報表示情報を取得する永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</P>
 * <p>[備 考] ビル情報を取得します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 */
public class PowerfailInfoDispBillDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailInfoDispBillDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電情報表示";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "PowerfailInfoDispBillDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " E_KIKIBILL.A_BILL_NM A_BILL_NM"
        + ", NVL(E_KIKIBILL.A_BILL_KNM, '"
        + PaddingCharConstants.DOUBLE_HYPHEN
        + "') A_BILL_KNM"
        + ", E_KIKIBILL.A_BLRANK_CD A_BLRANK_CD"
        + ", NVL(E_SISNKAI.A_SISNKAI_NM, '"
        + StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, 40)
        + "') A_SISNKAI_NM"
        + " FROM"
        + " E_KIKIBILL"
        + ", E_SISNKAI"
        + " WHERE"
        + " E_KIKIBILL.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD(+)"
        + " AND"
        + " E_KIKIBILL.A_GENYOU_FLG = E_SISNKAI.A_GENYOU_FLG(+)"
        + " AND"
        + " E_KIKIBILL.A_BILL_ID = ?"
        + " AND"
        + " E_KIKIBILL.A_GENYOU_FLG = "
        + GenyouFlgConstants.FLAG_ON;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public PowerfailInfoDispBillDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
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
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        PowerfailInfoDispBO paramBO = (PowerfailInfoDispBO) bo;
        int index = 0;

        ps.setString(++index, paramBO.getBilId());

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

        ArrayList lst = new ArrayList();
        while (rs.next()) {

            PowerfailInfoDispBO record = new PowerfailInfoDispBO();
            ResultSetWrap wrap = new ResultSetWrap(rs);

            //ビル名称
            record.setBilNm(rs.getString("A_BILL_NM"));
            //ビル読み仮名
            record.setBilKana(rs.getString("A_BILL_KNM"));
            //ビルランクＣＤ
            record.setBilRankCd(wrap.getIntNull("A_BLRANK_CD"));
            //資産管理会社名称（ビル）
            record.setAsstManageNmBill(rs.getString("A_SISNKAI_NM"));
            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: PowerfailInfoDispBillDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
