package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common;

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
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 現用でなくなった装置の情報を取得する（監視装置En）。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2010/10/27 故障管理ID:0001204　新規。</p>
 * <p>Copyright(c) 2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2010/10/27 方 頴慧 初版
 */
public final class DelSotiFromSotiGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DelSotiFromSotiGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "現用でなくなった装置の情報を取得クラス（監視装置En）";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("INDEX(S1 E_SOTI_N1) ", "DelSotiFromSotiGetDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT1
        = DBUtil.createSelHint("INDEX(S2 E_SOTI_N1) ", "DelSotiFromSotiGetDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DelSotiFromSotiGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public DelSotiFromSotiGetDAO(String newFunctionName, String newUserId) {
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

        // BOから処理対象となるパラメータ件数を取得します。
        int sotiListNum = ((DelSotiGetBO)bo).getKeihoList().size();


        StringBuffer selectSQL = new StringBuffer();
        
        selectSQL.append("SELECT ").append(HINT);
        selectSQL.append(      " DISTINCT ");       
        selectSQL.append(      " S1.A_SOTI_ID ");          // 監視装置ＩＤ
        selectSQL.append( " FROM E_SOTI S1");
        selectSQL.append(" WHERE ");
        selectSQL.append(  " (");
        // 検索キー(装置ＩＤ)を追加していきます。
        for (int i = 0; i < sotiListNum; i++) {
            if (i == 0) {
                selectSQL.append("(S1.A_XFER_ID = ?");       // 1件目
                selectSQL.append("AND S1.A_SOTI_ID = ?)");       // 1件目
            } else {
                selectSQL.append(" OR (S1.A_XFER_ID = ?");   // 2件目以降
                selectSQL.append(" AND S1.A_SOTI_ID = ?)");   // 2件目以降
            }
        }
        selectSQL.append(       ") ");
        selectSQL.append(  " AND NOT EXISTS");
        selectSQL.append("(SELECT ").append(HINT1);
        selectSQL.append(      " 'X'");       
        selectSQL.append( " FROM E_SOTI S2");
        selectSQL.append( " WHERE ");
        selectSQL.append(       " S1.A_XFER_ID = S2.A_XFER_ID ");
        selectSQL.append(       " AND S1.A_SOTI_ID = S2.A_SOTI_ID ");
        selectSQL.append(       " AND S2.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON);
        selectSQL.append(       " )");
        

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

        // BOから警報のリストを取得します。
        ArrayList keihoList = ((DelSotiGetBO)bo).getKeihoList();
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        // パラメータをセットする際のインデックスです。
        int paramIndex = 1;
        // リストからビルIDを取り出す際のインデックスです。
        int sotiIndex = 0;

        // パラメータをセットします。
        while (sotiIndex < keihoList.size()) {
            String temXferId = ((AbstractAlarmInfoGroup)keihoList.get(sotiIndex)).getXferId().getValue();
            String temSotiId = ((AbstractAlarmInfoGroup)keihoList.get(sotiIndex)).getSotiId().getValue();
            psWrap.setString(paramIndex, temXferId);
            paramIndex++;
            psWrap.setString(paramIndex, temSotiId);
            paramIndex++;
            sotiIndex++;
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

            list.add(rsWrap.getString("A_SOTI_ID")); //  監視装置ID
        }

        return list;
    }

}

/*
 * $Log: DelSotiFromSotiGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
