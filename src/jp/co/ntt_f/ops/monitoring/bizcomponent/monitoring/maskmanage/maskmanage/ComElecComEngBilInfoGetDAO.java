package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.MoktkiKbnCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 電力/エンジン共有のビルID(親・子)を検索するクラスです。</p>
 * <p>[詳 細] 検索キーは(ビルID:BillId)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class ComElecComEngBilInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComElecComEngBilInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電力共有・エンジン共有親子ビル情報検索クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "ComElecComEngBilInfoGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private StringBuffer selectSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ComElecComEngBilInfoGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID(null)
     */
    public ComElecComEngBilInfoGetDAO(String newFunctionName, String newUserId) {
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

        // BOから処理対象となるビルIDの件数を取得します。
        int billIdNum = ((SrchKeyListBO)bo).getKeyList().size();

        selectSQL = new StringBuffer();
        selectSQL.append("SELECT ").append(HINT);
        selectSQL.append(      " 0             AS OYAKO_FLG,");     // 1 親子フラグ(0:親/1:子)
        selectSQL.append(      " A_MOKTKI_KBN  AS MOKTKI_KBN,");    // 2 目的区分(停電/エンジン)
        selectSQL.append(      " A_BILL_KO_ID  AS THIS_BILL_ID,");  // 3 自ビルID = 子ビルID
        selectSQL.append(      " A_BILL_OYA_ID AS OYA_BILL_ID,");   // 4 親ビルID
        selectSQL.append(      " NULL          AS KO_BILL_ID");     // 5 子ビルID
        selectSQL.append( " FROM E_BILL_TREE");      // ビル階層E
        selectSQL.append(" WHERE A_MOKTKI_KBN IN (");
        selectSQL.append(                         MoktkiKbnCdConstants.POWER_FAIL).append(",");  // "停電"
        selectSQL.append(                         MoktkiKbnCdConstants.ENGINE).append(")");      // "エンジン"
        selectSQL.append(  " AND (");
        // 検索キー(子ビルID)を追加していきます。
        for (int i = 0; i < billIdNum; i++) {
            if (i == 0) {
                selectSQL.append("A_BILL_KO_ID = ?");      // 1件目
            } else {
                selectSQL.append(" OR A_BILL_KO_ID = ?");  // 2件目以降
            }
        }
        selectSQL.append(       ")");

        selectSQL.append(" UNION ALL");
        selectSQL.append(" SELECT 1             AS OYAKO_FLG,");     // 1 親子フラグ(0:親/1:子)
        selectSQL.append(       " A_MOKTKI_KBN  AS MOKTKI_KBN,");    // 2 目的区分(停電/エンジン)
        selectSQL.append(       " A_BILL_OYA_ID AS THIS_BILL_ID,");  // 3 自ビルID = 親ビルID
        selectSQL.append(       " NULL          AS OYA_BILL_ID,");   // 4 親ビルID
        selectSQL.append(       " A_BILL_KO_ID  AS KO_BILL_ID");     // 5 子ビルID
        selectSQL.append(  " FROM E_BILL_TREE");     // ビル階層E
        selectSQL.append( " WHERE A_MOKTKI_KBN IN (");
        selectSQL.append(                          MoktkiKbnCdConstants.POWER_FAIL).append(",");  // "停電"
        selectSQL.append(                          MoktkiKbnCdConstants.ENGINE).append(")");      // "エンジン"
        selectSQL.append(   " AND (");
        // 検索キー(親ビルID)を追加していきます。
        for (int i = 0; i < billIdNum; i++) {
            if (i == 0) {
                selectSQL.append( "A_BILL_OYA_ID = ?");       // 1件目
            } else {
                selectSQL.append( " OR A_BILL_OYA_ID = ?");   // 2件目以降
            }
        }
        selectSQL.append(        ")");
        selectSQL.append( " ORDER BY MOKTKI_KBN,");
        selectSQL.append(          " THIS_BILL_ID,");
        selectSQL.append(          " OYAKO_FLG");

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

        // BOからビルIDのリストを取得します。
        ArrayList billIdList = ((SrchKeyListBO)bo).getKeyList();

        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        // パラメータをセットする際のインデックスです。
        int paramIndex = 1;
        // リストからビルIDを取り出す際のインデックスです。
        int billIdIndex = 0;

        // 子ビルIDをセットします。
        while (billIdIndex < billIdList.size()) {
            psWrap.setString(paramIndex, (String)billIdList.get(billIdIndex));
            paramIndex++;
            billIdIndex++;
        }

        // 親ビルIDをセットします。
        billIdIndex = 0;
        while (billIdIndex < billIdList.size()) {
            psWrap.setString(paramIndex, (String)billIdList.get(billIdIndex));
            paramIndex++;
            billIdIndex++;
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
            ComElecComEngBilInfoBO row = new ComElecComEngBilInfoBO();

            row.setOyakoFlg(rsWrap.getIntNull("OYAKO_FLG"));      // 1 親子フラグ(NULLはありえない)
            row.setMoktkiKbn(rsWrap.getIntNull("MOKTKI_KBN"));    // 2 目的区分(停電/エンジン)
            row.setThisBilId(rsWrap.getString("THIS_BILL_ID"));   // 3 自ビルID
            row.setParentBilId(rsWrap.getString("OYA_BILL_ID"));  // 4 親ビルID
            row.setChildBilId(rsWrap.getString("KO_BILL_ID"));    // 5 子ビルID

            list.add(row);
        }

        // 実行結果は空の場合もあります。
        return list;
    }

}

/*
 * $Log: ComElecComEngBilInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
