package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視装置ごとの警報マスク状態フラグを取得するクラスです。</p>
 * <p>[詳 細] 検索キーは <li>監視装置ＩＤ</li> です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class KeihoMaskPosFlgGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihoMaskPosFlgGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク状態フラグ取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "KeihoMaskPosFlgGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private StringBuffer selectSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KeihoMaskPosFlgGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public KeihoMaskPosFlgGetDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }


    /**
     * <p>[概 要] 実行するSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        // BOから処理対象となる監視装置IDの件数を取得します。
        int sotiNum = ((SrchKeyListBO)bo).getKeyList().size();

        selectSQL = new StringBuffer();
        selectSQL.append("SELECT ").append(HINT);
        selectSQL.append(      " A_SOTI_ID            AS SOTI,");  // 1 監視装置ID
        selectSQL.append(      " A_BILL_ID            AS BILL,");  // 2 ビルID
        selectSQL.append(      " A_KEIHO_MASK_POS_FLG AS FLG");    // 3 警報マスク状態フラグ
        selectSQL.append( " FROM E_SOTI_POS_MNG");    // 監視装置状態管理E
        selectSQL.append(" WHERE (");
        // 検索キー(監視装置ID)を追加していきます。
        for (int i = 0; i < sotiNum; i++) {
            if (i == 0) {
                selectSQL.append("A_SOTI_ID = ?");      // 1件目
            } else {
                selectSQL.append(" OR A_SOTI_ID = ?");  // 2件目以降
            }
        }
        selectSQL.append(       ")");

        return selectSQL.toString();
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
    protected PreparedStatement setParameter(
            PreparedStatement ps,
            IBusinessObject bo
    ) throws SQLException {

        // BOから監視装置IDのリストを取得します。
        ArrayList sotiIdList = ((SrchKeyListBO)bo).getKeyList();

        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        // パラメータをセットする際のインデックスです。
        int paramIndex = 0;

        while (paramIndex < sotiIdList.size()) {
            // リストから監視装置IDを取得してセットします。
            psWrap.setString(paramIndex + 1, (String)sotiIdList.get(paramIndex));
            paramIndex++;
        }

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

        List list = new ArrayList();
        ResultSetWrap rsWrap = new ResultSetWrap(rs);

        while (rsWrap.next()) {
            AlarmMaskStatGroupBO row = new AlarmMaskStatGroupBO();

            row.setSotiId(rsWrap.getString("SOTI"));          // 1 監視装置ID
            row.setBilId(rsWrap.getString("BILL"));           // 2 ビルID
            row.setKeihoMskPosFlg(rsWrap.getIntNull("FLG"));  // 3 警報マスク状態フラグ

            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: KeihoMaskPosFlgGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
