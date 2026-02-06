package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
// CWK2-0116 MA 追加行
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
// CWK2-0116 MA 追加行
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskFlgConstants;
// CWK2-0116 MA 追加行
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 発生中警報Eから、警報マスク中断警報の発生件数をビルごとに取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/12/20 CWK2-0390 対応。
 *            2006/10/24 CWK2-0116 MA 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2006/10/24 鈴木 加奈 CWK2-0116 MA 故障対応
 */
final class AlarmMaskSuspendNumGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskSuspendNumGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク中断警報発生中件数取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("INDEX(E_KEIHO E_KEIHO_N1)", "AlarmMaskSuspendNumGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private StringBuffer selectSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmMaskSuspendNumGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID(null)
     */
    public AlarmMaskSuspendNumGetDAO(String newFunctionName, String newUserId) {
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

        // 警報マスクフラグの定数定義です。
        final int suspend = KeihoMskFlgConstants.SUSPEND;    // "中断"

        selectSQL = new StringBuffer();
        // CWK2-0116 MA 修正開始
        //selectSQL.append("SELECT ").append(HINT);
        //selectSQL.append(      " A_BILL_ID,");
        //selectSQL.append(      " COUNT(ROWID) AS CNT");
        //selectSQL.append( " FROM E_KEIHO");
        //selectSQL.append(" WHERE A_KEIHO_MSK_FLG = " + suspend);   // "中断"
        //selectSQL.append(  " AND (");

        // BOから処理対象となるビルIDの件数を取得します。
        //int billIdNum = ((SrchKeyListBO)bo).getKeyList().size();

        //for (int i = 0; i < billIdNum; i++) {
        //    if (i == 0) {
        //        selectSQL.append("A_BILL_ID = ?");      // 1件目
        //    } else {
        //        selectSQL.append(" OR A_BILL_ID = ?");  // 2件目以降
        //    }
        //}

        //selectSQL.append(       ")");
        //selectSQL.append(" GROUP BY A_BILL_ID");
        selectSQL.append("SELECT ").append(HINT);
        selectSQL.append  (" A_BILL_ID,");
        selectSQL.append  (" COUNT(A_BILL_ID) AS CNT");
        selectSQL.append(" FROM (");
        selectSQL.append      (" SELECT");
        selectSQL.append        (" A_BILL_ID");
        selectSQL.append      (" FROM E_KEIHO K");
        selectSQL.append      (" WHERE ").append(createBillCondition(bo));
        selectSQL.append      (" AND K.A_KEIHOUSBT_CD <> ").append(KeihouSbtCdConstants.COMM_TROUBLE);
        selectSQL.append      (" AND K.A_KEIHO_MSK_FLG = ").append(suspend);
        selectSQL.append      (" UNION ALL");
        selectSQL.append      (" SELECT");
        selectSQL.append        (" K.A_BILL_ID");
        selectSQL.append      (" FROM E_KEIHO K,");
        selectSQL.append           (" E_TUSHIN_MNG T");
        selectSQL.append      (" WHERE ").append(createBillCondition(bo));
        selectSQL.append      (" AND K.A_KEIHO_MSK_FLG = ").append(suspend);
        selectSQL.append      (" AND K.A_KEIHOUSBT_CD = ").append(KeihouSbtCdConstants.COMM_TROUBLE);
        selectSQL.append      (" AND K.A_KEIHO_ID = T.A_KEIHO_ID");
        selectSQL.append      (" AND T.A_HE_HU_FLG = ").append(HeHuFlgConstants.GENERATING);
        selectSQL.append(" )");
        selectSQL.append(" GROUP BY A_BILL_ID");
        // CWK2-0116 MA 修正終了

        return selectSQL.toString();
    }

    /**
     * <p>[概 要] ビルIDの検索条件をSQL文に追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0116 MA により追加。</p>
     * @param bo ビジネスオブジェクト
     * @return selSql SQL文
     */
    private StringBuffer createBillCondition(IBusinessObject bo) {

        // BOから処理対象となるビルIDの件数を取得します。
        int billIdNum = ((SrchKeyListBO)bo).getKeyList().size();

        StringBuffer selSql = new StringBuffer();
        for (int i = 0; i < billIdNum; i++) {
            if (i == 0) {
                selSql.append("(K.A_BILL_ID = ?");
            } else {
                selSql.append(" OR K.A_BILL_ID = ?");
            }
        }
        selSql.append(")");
        return selSql;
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

        // 受け取るのはキーリスト情報です。
        ArrayList paramList = ((SrchKeyListBO)bo).getKeyList();
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        // パラメータをセットする際のインデックスです。
        int paramIndex = 0;

        // CWK2-0116 MA 修正開始
        //while (paramIndex < paramList.size()) {
        //    // リストからビルIDを取得してセットします。
        //    psWrap.setString(paramIndex + 1, (String)paramList.get(paramIndex));
        //    paramIndex++;
        //}
        paramIndex = setBillParameter(psWrap, paramIndex, paramList);
        paramIndex = setBillParameter(psWrap, paramIndex, paramList);
        // CWK2-0116 MA 修正終了

        return ps;
    }

    /**
     * <p>[概 要] ビルIDの検索条件をSQL文に追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0116 MA により追加。</p>
     * @param psWrap プリペアドステートメント
     * @param paramIndex インデックス
     * @param paramList ビルIDリスト
     * @return インデックス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int setBillParameter(PreparedStatementWrap psWrap,
                                   int paramIndex,
                                   ArrayList paramList) throws SQLException {
        Iterator paramItr = paramList.iterator();
        while (paramItr.hasNext()) {
            psWrap.setString(++paramIndex, (String)paramItr.next());
        }
        return paramIndex;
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
            UdgenAlarmBilNumInfoBO row = new UdgenAlarmBilNumInfoBO();
            row.setBillId(rsWrap.getString("A_BILL_ID"));
            row.setAlarmNum(rsWrap.getIntNull("CNT"));
            list.add(row);
        }

        // 実行結果は空の場合もあります。
        return list;
    }

}

/*
 * $Log: AlarmMaskSuspendNumGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
