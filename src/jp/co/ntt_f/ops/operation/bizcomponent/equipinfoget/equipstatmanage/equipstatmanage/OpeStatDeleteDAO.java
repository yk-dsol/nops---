package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IDeleteDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 運転状態削除永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2012/1/10 故障管理ID:0001380 対応</p>
 * * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2012/1/10 渋谷 克則 故障管理ID:0001380 故障対応
 **/
public class OpeStatDeleteDAO implements IDeleteDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ログに出力する実行機能名です。
     */
    private String functionName;

    /**
     * ログに出力するユーザIDです。
     */
    private String userId;

    /**
     * ヒント句です。
     */
    //故障管理ID:0001380 追加開始
    private static final String HINT = DBUtil.createDelHint("INDEX(E_OPE E_OPE_N2)", "OpeStatDeleteDAO");
    //故障管理ID:0001380 追加終了

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "運転状態削除";

    /**
     * SQLです。
     */
    private static final String SQL = "DELETE "
                    + HINT
                    + " FROM E_OPE"
                    + " WHERE A_UNTNG_ID = ?";

    /**
     * テーブルロック用の SQL です。
     */
    //故障管理ID:0001380 修正開始
    //private static final String LOCK_SQL = "SELECT "
    //                + HINT
    //                + " *"
    //                + " FROM E_OPE"
    //                + " WHERE A_UNTNG_ID = ?"
    //                + " FOR UPDATE";
    private static final String LOCK_SQL = "SELECT "
                    + HINT
                    + " A_UNTN_ID"
                    + " FROM E_OPE"
                    + " WHERE A_UNTNG_ID = ?"
                    + " FOR UPDATE ORDER BY A_UNTN_ID";
    //故障管理ID:0001380 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public OpeStatDeleteDAO(String newUserId) {
        functionName = FUNCTION_NAME;
        userId = newUserId;
    }

    /**
     * <p>[概 要] 削除処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int delete(DBConnection conn, IBusinessObject bo)
            throws SQLException {

        PreparedStatement psForSelect = null;
        PreparedStatement psForDelete = null;
        ResultSet rs = null;
        int count = 0;

        OpeStatDeleteBO param = (OpeStatDeleteBO) bo;
        try {

            // ロック文
            psForSelect = conn.prepareStatement(LOCK_SQL);

            setLockParameter(psForSelect, param);

            rs = psForSelect.executeQuery();

            if (!rs.next()) {
                return 0;
            }

            // 削除文
            psForDelete = conn.prepareStatement(SQL);

            setParameter(psForDelete, param);

            count = psForDelete.executeUpdate();

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (psForSelect != null) {
                try {
                    psForSelect.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (psForDelete != null) {
                try {
                    psForDelete.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return count;
    }

    /**
     * <p>[概 要] テーブルロック用のSQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        OpeStatDeleteBO paramBO = (OpeStatDeleteBO) bo;

        int index = 0;
        // 運転状態グループID
        ps.setLong(++index, paramBO.getUntngId());
        return ps;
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        OpeStatDeleteBO paramBO = (OpeStatDeleteBO) bo;

        int index = 0;
        // 運転状態グループID
        ps.setLong(++index, paramBO.getUntngId());
        return ps;
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }
}

/*
 * $Log: OpeStatDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */