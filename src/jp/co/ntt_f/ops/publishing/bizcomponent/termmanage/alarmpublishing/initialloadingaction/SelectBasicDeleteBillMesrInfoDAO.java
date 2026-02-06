package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 災対・情報表示・お客様監視端末基本監視削除対象ビル取得処理です。</p>
 * <p>[詳 細] 対象設定用個別区域スナップを検索し、災対・情報表示・お客様監視端末においての
 *            基本監視削除対象ビルとして取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] CWK2-0046SP対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/4/6 西田 淳 初版
 * @see AbstractSelectDAO
 */
public final class SelectBasicDeleteBillMesrInfoDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectBasicDeleteBillMesrInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "災対・情報表示・お客様監視端末基本監視削除対象ビル取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("", "SelectBasicDeleteBillMesrInfoDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SQL =
          "SELECT " + HINT + " A_BILL_ID"
        + "  FROM E_TS_KOAREA_SNAP A "
        + " WHERE A.A_TERM_ID = ? "
        + "";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public SelectBasicDeleteBillMesrInfoDAO(String newUserId) {
         super(FUNCTION_NAME, null);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {
        return SQL;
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
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

        InitialLoadingBO bo = (InitialLoadingBO)ibo;

        ps.setString(1, bo.getTermId());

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

        List billIdList = new ArrayList();

        while (rs.next()) {
            billIdList.add(rs.getString("A_BILL_ID"));
        }

        return billIdList;
    }
}

/*
 * $Log: SelectBasicDeleteBillMesrInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
