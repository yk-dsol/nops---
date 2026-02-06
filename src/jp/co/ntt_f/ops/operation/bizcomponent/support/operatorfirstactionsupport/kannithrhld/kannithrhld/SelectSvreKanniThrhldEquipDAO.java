package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhld.kannithrhld;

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
 * <p>[概 要] 激甚時簡易しきい値監視設備検索クラスです。</p>
 * <p>[詳 細] 激甚切替・切戻時に、定間隔計測開始要求を行う簡易しきい値監視設備を取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/28 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/28 米谷 幸城 初版
 */
final class SelectSvreKanniThrhldEquipDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSvreKanniThrhldEquipDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "激甚時簡易しきい値監視設備取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("INDEX(E_KANNI_THRHLD E_KANNI_THRHLD_P)", "SelectSvreKanniThrhldEquipDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        " SELECT " + HINT
        + "   A_KANNI_SHIKII_ID, "  // 簡易しきい値・簡易しきい値管理ＩＤ
        + "   A_BILL_ID, "          // 簡易しきい値・ビルＩＤ
        + "   A_REC_UPDATE_ID "     // 簡易しきい値・レコード更新者
        + " FROM "
        + "   E_KANNI_THRHLD ";     // 簡易しきい値En

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectSvreKanniThrhldEquipDAO(String newUserId) {
        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SelectSvreKanniThrhldEquipDAO() {
        super (FUNCTION_NAME, null);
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
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {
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
    protected List getResult(ResultSet rs) throws SQLException {
        ArrayList lst = new ArrayList();
        ResultSetWrap rsW =  new ResultSetWrap(rs);

        while (rsW.next()) {

            // 検索結果を格納する
            SvreKanniThrhldEquipResultBO detailInfo = new SvreKanniThrhldEquipResultBO();
            detailInfo.setKanniShikiiId(rsW.getLongNull("A_KANNI_SHIKII_ID")); // 簡易しきい値管理ＩＤ
            detailInfo.setBillId(rsW.getString("A_BILL_ID"));                  // ビルＩＤ
            detailInfo.setRecUpdateId(rsW.getString("A_REC_UPDATE_ID"));       // レコード更新者

            lst.add(detailInfo);

        }

        return lst;
    }
}

/*
 * $Log: SelectSvreKanniThrhldEquipDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
