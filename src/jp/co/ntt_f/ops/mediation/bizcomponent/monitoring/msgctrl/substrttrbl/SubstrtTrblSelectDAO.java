package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.substrttrbl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 基板異常情報検索クラスです。</p>
 * <p>[詳 細] 検索キー(基板異常ＣＤ:KibanCd)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
final class SubstrtTrblSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SubstrtTrblSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "基板異常情報取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SubstrtTrblSelectDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        " SELECT " + HINT
        + "       E_KIBAN.A_KIBAN_CD,"          // 基板異常ＣＤ
        + "       E_KIBAN.A_KIBAN_NM,"          // 基板異常名称
        + "       E_KIBAN.A_KEIHOUSBT_CD,"      // 警報種別ＣＤ
        + "       E_KIBAN.A_KEIHO_SIBT_CD,"     // 警報識別ＣＤ
        + "       E_KIBAN.A_KEIHO_SIST_CD,"     // 警報識別詳細ＣＤ
        + "       E_KIBAN.A_TIDENMSK_FLG,"      // 停電マスクフラグ
        + "       E_KIBAN.A_KEIHO_MSK_FLG,"     // 警報マスクフラグ
        + "       E_KEIHOUSBT.A_KEIHOUSBT_NM"   // 警報種別名称
        + "  FROM E_KIBAN,"
        + "       E_KEIHOUSBT"
        + " WHERE E_KIBAN.A_KIBAN_CD = ?"
        + "   AND E_KIBAN.A_KEIHOUSBT_CD = E_KEIHOUSBT.A_KEIHOUSBT_CD";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SubstrtTrblSelectDAO(String newUserId) {

        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        SubstrtTrblSelectBO selectBO = (SubstrtTrblSelectBO)bo;

        ps.setShort(1, selectBO.getKibanCd());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs)
                                            throws SQLException {

        // 検索結果格納リストを作成します。
        ArrayList lst = new ArrayList();
        // SQL実行結果を取得します。
        ResultSetWrap rsW = new ResultSetWrap(rs);

        while (rsW.next()) {
            SubstrtTrblSelectBO row = new SubstrtTrblSelectBO();

            // 基板異常情報
            row.setKibanCd(rsW.getShortNull("A_KIBAN_CD"));          // 基板異常CDに「基板異常・基板異常CD」を格納します。
            row.setKibanNm(rsW.getString("A_KIBAN_NM"));             // 基板異常名称に「基板異常・基板異常名称」を格納します。
            row.setKeihousbtCd(rsW.getShortNull("A_KEIHOUSBT_CD"));  // 基板種別CDに「基板異常・基板種別CD」を格納します。
            row.setKeihoSibtCd(rsW.getByteNull("A_KEIHO_SIBT_CD"));  // 基板識別CDに「基板異常・基板識別CD」を格納します。
            row.setKeihoSistCd(rsW.getByteNull("A_KEIHO_SIST_CD"));  // 基板識別詳細CDに「基板異常・基板識別詳細CD」を格納します。
            row.setTidenmskFlg(rsW.getByteNull("A_TIDENMSK_FLG"));   // 停電マスクフラグに「基板異常・停電マスクフラグ」を格納します。
            row.setKeihoMskFlg(rsW.getByteNull("A_KEIHO_MSK_FLG"));  // 警報マスクフラグに「基板異常・警報マスクフラグ」を格納します。
            row.setKeihousbtNm(rsW.getString("A_KEIHOUSBT_NM"));     // 基板種別名称に「基板異常・基板種別名称」を格納します。

            // 格納した基板異常情報をリストに格納します。
            lst.add(row);
        }

        return lst;
    }
}

/*
 * $Log: SubstrtTrblSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
