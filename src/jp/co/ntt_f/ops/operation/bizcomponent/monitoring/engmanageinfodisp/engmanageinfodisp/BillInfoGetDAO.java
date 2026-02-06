package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.engmanageinfodisp.engmanageinfodisp;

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
import jp.co.ntt_f.ops.message.cs.monitoring.engmanageinfodisp.engmanageinfodisp.BillInfoBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル取得永続化クラスです。</p>
 * <p>[詳 細] ビル取得に利用します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class BillInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BillInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "BillInfoGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " E_KIKIBILL.A_BILL_NM A_BILL_NM" // ビル名称
        + ", NVL(E_KIKIBILL.A_BILL_KNM, '"  // ビル読み仮名
        + PaddingCharConstants.DOUBLE_HYPHEN
        + "') A_BILL_KNM"
        + ", E_KIKIBILL.A_BLRANK_CD A_BLRANK_CD" // ビルランクＣＤ
        + ", NVL(E_SISNKAI.A_SISNKAI_NM, '" // 資産管理会社名称
        + StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, 40)
        + "') A_SISNKAI_NM"
        + ", E_KIKIBILL.A_ENGINE_FLG A_ENGINE_FLG" // エンジン有無
        + " FROM"
        + " (E_KIKIBILL"
        + " LEFT OUTER JOIN"
        + " E_SISNKAI" // FROM句 エンティティ名：ビル En ,資産管理会社 En
        + " ON"
        + " E_KIKIBILL.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD" // 資産管理会社ＣＤ
        + " AND"
        + " E_KIKIBILL.A_GENYOU_FLG = E_SISNKAI.A_GENYOU_FLG)" // 現用フラグ
        + " WHERE"
        + " E_KIKIBILL.A_BILL_ID = ?" // WHERE句 ビルID
        + " AND"
        + " E_KIKIBILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON; // 現用フラグ

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public BillInfoGetDAO(String userId) {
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

        InfoSrchBillIdBO paramBO = (InfoSrchBillIdBO) bo;
        int index = 0;

        ps.setString(++index, paramBO.getBillId());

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

            BillInfoBO record = new BillInfoBO();
            ResultSetWrap wrap = new ResultSetWrap(rs);

            // ビル名称
            record.setBillNm(rs.getString("A_BILL_NM"));
            // ビル読み仮名
            record.setBillNmKana(rs.getString("A_BILL_KNM"));
            // ビルランクＣＤ
            record.setBlRankCd(wrap.getIntNull("A_BLRANK_CD"));
            // 資産管理会社名称（ビル）
            record.setSisnKaiCdBill(rs.getString("A_SISNKAI_NM"));
            // エンジン設置フラグ
            record.setEnginFlg(wrap.getIntNull("A_ENGINE_FLG"));
            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: BillInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
