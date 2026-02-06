package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.accominfodetail.accominfodetail;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易ＲＥ収容情報Enから情報転送装置の場合の簡易ＲＥ収容情報を取得する永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 */
public class AccomInfoDetailBkupXferDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AccomInfoDetailBkupXferDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易ＲＥ収容情報情報転送装置取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "AccomInfoDetailBkupXferDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " DISTINCT "
        + " A_KANNIRE_ID " // 簡易ＲＥＩＤ
        + " FROM E_KANNI_SYUU " // 簡易ＲＥ収容情報En
        + " WHERE "
        + " A_XFER_ID = ? "; // 情報転送装置ＩＤ

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AccomInfoDetailBkupXferDAO() {
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     * @throws SQLException SQL実行異常
     */
    public Collection select(DBConnection conn, IBusinessObject bo) throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;

        //引継ぎ検索条件
        ReceptInfoBO udgenBO = (ReceptInfoBO)bo;

        //BOから情報転送装置ＩＤを引き継ぎ
        String infoTransEquId = udgenBO.getInfoTransEquipId();
        String userId = udgenBO.getUserId();

        // 結果格納(返信)用Collection
        List list = new ArrayList();

        try {
            // SQLのプリコンパイル
            pstmt = conn.prepareStatement(SELECT_SQL);
            // SQLのパラメータ設定
            pstmt.setString(1, infoTransEquId);
            // 処理実行
            rs = pstmt.executeQuery();
            if (rs.next()) {
                ReceptInfoBO kanReBO = new ReceptInfoBO();
                kanReBO.setSotiId(rs.getString(1));
                list.add(kanReBO);
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(userId, e);
                    throw e;
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(userId, e);
                    throw e;
                }
            }
        }
        return list;
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザーＩＤ
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(String userId, Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setUserId(userId);
        logHelper.setException(e);
        logHelper.writeLog();
    }

}

/*
 * $Log: AccomInfoDetailBkupXferDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
