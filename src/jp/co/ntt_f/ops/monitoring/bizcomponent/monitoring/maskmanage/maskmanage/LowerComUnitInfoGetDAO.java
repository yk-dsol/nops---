package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 情報転送装置ユニットより下位方向の装置共有情報を検索するクラスです。</p>
 * <p>[詳 細] 検索キーは(監視装置ID:SotiId)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class LowerComUnitInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LowerComUnitInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "下位方向装置共有情報(ユニット)検索クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "LowerComUnitInfoGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private StringBuffer selectSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public LowerComUnitInfoGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID(null)
     */
    public LowerComUnitInfoGetDAO(String newFunctionName, String newUserId) {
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
        selectSQL.append(      " E_SOTI.A_SOTI_ID,");        // 監視装置ID
        selectSQL.append(      " E_SOTI.A_BILL_ID");         // ビルID
        selectSQL.append( " FROM E_SOTI");          // 監視装置E
        selectSQL.append(" WHERE E_SOTI.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON);  // "現用データ"
        selectSQL.append(  " AND (");
        // 検索キーを追加していきます。(監視装置E.情報転送装置ユニットID = 電文.監視装置ID)
        for (int i = 0; i < sotiNum; i++) {
            if (i == 0) {
                selectSQL.append("E_SOTI.A_XFERUNIT_ID = ?");      // 1件目
            } else {
                selectSQL.append(" OR E_SOTI.A_XFERUNIT_ID = ?");  // 2件目以降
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
            LowerComEquipInfoGroupBO row = new LowerComEquipInfoGroupBO();

            row.setChildSotiId(rsWrap.getString("A_SOTI_ID"));  // 子監視装置ID
            row.setChildBilId(rsWrap.getString("A_BILL_ID"));   // 子ビルID

            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: LowerComUnitInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
