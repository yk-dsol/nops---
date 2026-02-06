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
 * <p>[概 要] 停電マスク状態を取得するクラスです。</p>
 * <p>[詳 細] 検索キーは <li>ビルＩＤ</li> です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/12/27 CWK2-0271 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class PowerfailMaskStatGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMaskStatGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電マスク状態取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint(
            "ORDERED USE_NL(E_BLPOS E_KIKIBILL) INDEX(E_BLPOS E_BLPOS_P)"
            + " INDEX(E_KIKIBILL E_KIKIBILL_N1)", "PowerfailMaskStatGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private StringBuffer selectSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailMaskStatGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public PowerfailMaskStatGetDAO(String newFunctionName, String newUserId) {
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

        // 現用フラグの定数です。
        final int genyou = GenyouFlgConstants.FLAG_ON;  // "現用データ"

        // BOから処理対象となるビルIDの件数を取得します。
        int bilNum = ((SrchKeyListBO)bo).getKeyList().size();


        selectSQL = new StringBuffer();
        selectSQL.append("SELECT ").append(HINT);
        selectSQL.append(      " E_BLPOS.A_BILL_ID          AS BILL_ID,");      // 1 ビルID
        selectSQL.append(      " E_BLPOS.A_TIDENMSK_POS_FLG AS MSK_POS_FLG,");  // 2 停電マスク状態フラグ
        selectSQL.append(      " E_BLPOS.A_TIDENMACHI_FLG   AS MACHI_FLG,");    // 3 停電待ち判定フラグ
        selectSQL.append(      " E_KIKIBILL.A_ENGINE_FLG    AS ENGINE_FLG");    // 4 エンジン有無
        selectSQL.append( " FROM E_BLPOS,");      // ビル状態管理E
        selectSQL.append(      " E_KIKIBILL");    // ビルE
        selectSQL.append(" WHERE E_BLPOS.A_BILL_ID = E_KIKIBILL.A_BILL_ID");  // 結合キー: ビルID
        selectSQL.append(  " AND E_KIKIBILL.A_GENYOU_FLG = ").append(genyou);
        selectSQL.append(  " AND (");
        // 検索キー(ビルID)を追加していきます。
        for (int i = 0; i < bilNum; i++) {
            if (i == 0) {
                selectSQL.append("E_BLPOS.A_BILL_ID = ?");      // 1件目
            } else {
                selectSQL.append(" OR E_BLPOS.A_BILL_ID = ?");  // 2件目以降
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

        // BOからビルIDのリストを取得します。
        ArrayList bilIdList = ((SrchKeyListBO)bo).getKeyList();

        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        // パラメータをセットする際のインデックスです。
        int paramIndex = 0;

        while (paramIndex < bilIdList.size()) {
            // リストからビルIDを取得してセットします。
            psWrap.setString(paramIndex + 1, (String)bilIdList.get(paramIndex));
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
            PowerfailMaskStatGroupBO row = new PowerfailMaskStatGroupBO();

            row.setBilId(rsWrap.getString("BILL_ID"));                // 1 ビルID
            row.setTidenMskPosFlg(rsWrap.getIntNull("MSK_POS_FLG"));  // 2 停電マスク状態フラグ
            row.setTidenmachiFlg(rsWrap.getIntNull("MACHI_FLG"));     // 3 停電待ち判定フラグ
            row.setEngineFlg(rsWrap.getIntNull("ENGINE_FLG"));        // 4 エンジン有無

            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: PowerfailMaskStatGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
