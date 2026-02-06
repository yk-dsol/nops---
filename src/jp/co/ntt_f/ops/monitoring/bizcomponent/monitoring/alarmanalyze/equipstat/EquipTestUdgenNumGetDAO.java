package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.equipstat;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 装置試験中警報の発生中件数を、監視装置ごとに取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class EquipTestUdgenNumGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipTestUdgenNumGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置試験警報発生中件数取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("", "EquipTestUdgenNumGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private StringBuffer selectSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipTestUdgenNumGetDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public EquipTestUdgenNumGetDAO(String newUserId) {
        super (FUNCTION_NAME, newUserId);
    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        // BOから検索対象となる監視装置の件数を取得します。
        int sotiNum = ((EquipStatSrchKeyBO)bo).getSotiIdSet().size();

        // 警報種別CDの定数です。
        final int dt = KeihouSbtCdConstants.DT;   // "DT"


        selectSQL = new StringBuffer();
        selectSQL.append("SELECT ").append(HINT);
        selectSQL.append(      " A_SOTI_ID,");            // 監視装置ID
        selectSQL.append(      " COUNT(ROWID) AS CNT");
        selectSQL.append( " FROM E_KEIHO");               // 発生中警報E
        selectSQL.append(" WHERE A_KEIHOUSBT_CD = ").append(dt);  // 警報種別CD
        selectSQL.append(  " AND (");

        for (int i = 0; i < sotiNum; i++) {
            if (i == 0) {
                selectSQL.append("A_SOTI_ID = ?");      // 1件目
            } else {
                selectSQL.append(" OR A_SOTI_ID = ?");  // 2件目以降
            }
        }

        selectSQL.append(       ")");
        selectSQL.append(" GROUP BY A_SOTI_ID");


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

        // 受け取るのは設備状態検索キー情報です。
        HashSet sotiIdSet = ((EquipStatSrchKeyBO)bo).getSotiIdSet();
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        int paramIndex = 1;
        Iterator it = sotiIdSet.iterator();
        while (it.hasNext()) {

            psWrap.setString(paramIndex, (String)it.next());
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

        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        List ret = new ArrayList();

        while (rsWrap.next()) {

            EquipTestUdgenNumInfoBO row = new EquipTestUdgenNumInfoBO();
            row.setSotiId(rsWrap.getString("A_SOTI_ID"));   // 監視装置ID
            row.setAlarmNum(rsWrap.getIntNull("CNT"));      // 装置試験中警報発生中件数

            ret.add(row);
        }

        return ret;
    }

}

/*
 * $Log: EquipTestUdgenNumGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
