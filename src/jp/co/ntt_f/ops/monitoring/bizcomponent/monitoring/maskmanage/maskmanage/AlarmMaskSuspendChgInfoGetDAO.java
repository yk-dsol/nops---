package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskPosFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報マスク中断時に状態変化となる監視装置の情報を取得するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/03/14 CWK2-0186 SI3 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class AlarmMaskSuspendChgInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskSuspendChgInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク中断フラグ状態変更情報取得クラス";

    /**
     * ヒント句です。
     */
    // CWK2-0186 SI3 修正開始
    //private static final String HINT
    //    = DBUtil.createSelHint("", "AlarmMaskSuspendChgInfoGetDAO");
    private static final String HINT
        = DBUtil.createSelHint("USE_NL(E_SOTI E_SOTI_POS_MNG) INDEX(E_SOTI E_SOTI_N1)"
                + " INDEX(E_SOTI_POS_MNG E_SOTI_POS_MNG_N1)", "AlarmMaskSuspendChgInfoGetDAO");
    // CWK2-0186 SI3 修正終了

    /**
     * 検索用のSQL文です。
     */
    private StringBuffer selectSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmMaskSuspendChgInfoGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID(null)
     */
    public AlarmMaskSuspendChgInfoGetDAO(String newFunctionName, String newUserId) {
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
        final int genyou = GenyouFlgConstants.FLAG_ON;     // "現用データ"
        // 警報マスク状態フラグの定数です。
        final int mask = KeihoMskPosFlgConstants.FLG_MSK;  // "マスク中"


        selectSQL = new StringBuffer();
        selectSQL.append("SELECT ").append(HINT);
        selectSQL.append(      " E_SOTI.A_SOTI_ID,");        // 1 監視装置ID
        selectSQL.append(      " E_SOTI.A_SISNKAI_CD,");     // 2 資産管理会社CD
        selectSQL.append(      " E_SOTI.A_SITEN_CD,");       // 3 ブロック支店CD
        selectSQL.append(      " E_SOTI.A_EIGYO_CD,");       // 4 県域支店CD
        selectSQL.append(      " E_SOTI.A_SC_CD,");          // 5 サービスセンタCD
        selectSQL.append(      " E_SOTI.A_BILL_ID,");        // 6 ビルID
        selectSQL.append(      " E_SOTI.A_SINSETU_FLG");     // 7 新設中試験モードフラグ
        selectSQL.append( " FROM E_SOTI,");            // 監視装置E
        selectSQL.append(      " E_SOTI_POS_MNG");     // 監視装置状態管理E
        selectSQL.append(" WHERE E_SOTI.A_SOTI_ID = E_SOTI_POS_MNG.A_SOTI_ID");  // 結合キー: 監視装置ID
        selectSQL.append(  " AND E_SOTI.A_GENYOU_FLG = ").append(genyou);        // "現用データ"
        selectSQL.append(  " AND E_SOTI_POS_MNG.A_KEIHO_MASK_POS_FLG = ").append(mask);  // "マスク中"
        selectSQL.append(  " AND (");

        // BOから処理対象となるビルIDの件数を取得します。
        int billIdNum = ((SrchKeyListBO)bo).getKeyList().size();

        for (int i = 0; i < billIdNum; i++) {
            if (i == 0) {
                selectSQL.append("E_SOTI_POS_MNG.A_BILL_ID = ?");      // 1件目
            } else {
                selectSQL.append(" OR E_SOTI_POS_MNG.A_BILL_ID = ?");  // 2件目以降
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

        // 受け取るのはキーリスト情報です。
        ArrayList paramList = ((SrchKeyListBO)bo).getKeyList();
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        // ビルIDを取得する際のインデックスです。
        int paramIndex = 0;

        while (paramIndex < paramList.size()) {
            // リストからビルIDを取得してセットしていきます。
            psWrap.setString(paramIndex + 1, (String)paramList.get(paramIndex));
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
            FlagStatChgEquipInfoBO row = new FlagStatChgEquipInfoBO();

            row.setSotiId(rsWrap.getString("A_SOTI_ID"));           // 1 監視装置ID
            row.setSisnkaiCd(rsWrap.getIntNull("A_SISNKAI_CD"));    // 2 資産管理会社CD
            row.setSitenCd(rsWrap.getIntNull("A_SITEN_CD"));        // 3 ブロック支店CD
            row.setEigyoCd(rsWrap.getIntNull("A_EIGYO_CD"));        // 4 県域支店CD
            row.setScCd(rsWrap.getIntNull("A_SC_CD"));              // 5 サービスセンタCD
            row.setBillId(rsWrap.getString("A_BILL_ID"));           // 6 ビルID
            row.setSinsetuFlg(rsWrap.getIntNull("A_SINSETU_FLG"));  // 7 新設中試験モードフラグ

            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: AlarmMaskSuspendChgInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
