package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.monthrepttotal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 日報情報検索用ビルＩＤ取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/21 CWK2-0396PT 対応。
 *                  2012/09/19 CWII-1593 SIバグ修正</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 * @author 2012/09/19 尹 喜眞 CWII-1593 SIバグ修正
 */
public class DayReptInfoBillGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DayReptInfoBillGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）
     */
    private static final String FUNCTION_NAME = "日報情報検索用ビルＩＤ取得";

    /**
     * ヒント句です。
     */
    // CWII-1593 SI 変更開始
    // private static final String HINT = DBUtil.createSelHint(
    // "ORDERED USE_NL(A B) INDEX(A E_NIPPO_N2) INDEX(B E_NIP_GEP_IDX_N1)", "DayReptInfoBillGetDAO");
    private static final String HINT = DBUtil.createSelHint(
            "", "DayReptInfoBillGetDAO");
    // CWII-1593 SI 変更終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(DayReptInfoBillGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " DISTINCT B.A_BILL_ID"         // 日報月報情報索引・ビルＩＤ
                    + " FROM"
                    + " E_NIPPO A"
                    + " ,E_NIP_GEP_IDX B"
                    + " WHERE"
                    + " B.A_NIPPO_SAKUIN_ID = A.A_NIPPO_SAKUIN_ID"
                    + " AND A.A_KEISOKU_DT >= ?"     // 計測日(FROM)
                    + " AND A.A_KEISOKU_DT < ?"      // 計測日(TO)
                    + " ORDER BY "
                    + " B.A_BILL_ID";                // ビルＩＤ

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public DayReptInfoBillGetDAO(String userId) {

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

        return SQL;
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {

        DayReptInfoRecGetBO paramBO = (DayReptInfoRecGetBO) bo;
        int index = 0;
        ps.setDate(++index, new Date(paramBO.getKeisokuDtFrom().getTime()));
        ps.setDate(++index, new Date(paramBO.getKeisokuDtTo().getTime()));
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
        // 検索結果取得
        while (rs.next()) {
            String wkBillId = rs.getString("A_BILL_ID");   // 日報月報情報索引・ビルＩＤ
            lst.add(wkBillId);
        }
        return lst;
    }
}

/*
 * $Log: DayReptInfoBillGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */