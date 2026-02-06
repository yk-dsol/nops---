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
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視装置ＩＤをセンタ接続装置En,情報転送装置En,情報転送装置ユニットEn,
 *            監視装置En, 簡易ＲＥEnの各ＩＤと比較し、件数を取得する永続化クラスです。</p>
 * <p>[詳 細] 各Enに存在する件数を取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 */
public class AccomInfoDetailDivergeDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AccomInfoDetailDivergeDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "上位装置情報取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "AccomInfoDetailDivergeDAO");

    /**
     * センタ接続装置En,情報転送装置En, 情報転送装置ユニットEn検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
    "SELECT "
    + HINT
    + "NVL(NUM1, 0), NVL(NUM2, 0), NVL(NUM3, 0), NVL(NUM4, 0), NVL(NUM5, 0) FROM "
    + " (SELECT  COUNT(E_CENTER_DIV.A_CENTER_DIV_ID) AS NUM1"// センタ接続装置ＩＤ
    + "  FROM  E_CENTER_DIV " // センタ接続装置En
    + "  WHERE "
    + "  E_CENTER_DIV.A_CENTER_DIV_ID = ? " // センタ接続装置ＩＤ
    + "  AND E_CENTER_DIV.A_GENYOU_FLG = "  // 現用フラグ
    + GenyouFlgConstants.FLAG_ON
    + "), "
    + " (SELECT  COUNT(E_XFER.A_XFER_ID)  AS NUM2 " // 情報転送装置ＩＤ
    + "  FROM  E_XFER "// 情報転送装置En
    + "  WHERE "
    + "  E_XFER.A_XFER_ID = ? " // 情報転送装置ＩＤ
    + "  AND E_XFER.A_GENYOU_FLG = " // 現用フラグ
    + GenyouFlgConstants.FLAG_ON
    + "),"
    + " (SELECT  COUNT(E_XFERUNIT.A_XFERUNIT_ID) AS NUM3 " // 情報転送装置ユニットＩＤ
    + "  FROM  E_XFERUNIT " // 情報転送装置ユニットEn
    + "  WHERE "
    + "  E_XFERUNIT.A_XFERUNIT_ID = ? " // 情報転送装置ユニットＩＤ
    + "  AND E_XFERUNIT.A_GENYOU_FLG = " // 現用フラグ
    + GenyouFlgConstants.FLAG_ON
    + "), "
    + " (SELECT  COUNT(E_SOTI.A_SOTI_ID) AS NUM4 " // 監視装置ＩＤ
    + "  FROM  E_SOTI " // 監視装置En
    + "  WHERE "
    + "  E_SOTI.A_SOTI_ID = ? " // 監視装置ＩＤ
    + "  AND E_SOTI.A_GENYOU_FLG = "
    + GenyouFlgConstants.FLAG_ON
    + "), " // 現用フラグ
    + " (SELECT  COUNT(E_KANNIRE.A_KANNIRE_ID) AS NUM5 " // 簡易ＲＥＩＤ
    + "  FROM  E_KANNIRE " // 簡易ＲＥEn
    + "  WHERE "
    + "  E_KANNIRE.A_KANNIRE_ID = ? " // 簡易ＲＥＩＤ
    + "  AND E_KANNIRE.A_GENYOU_FLG = "
    + GenyouFlgConstants.FLAG_ON
    + ") "; // 現用フラグ

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AccomInfoDetailDivergeDAO() {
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
        ReceptInfoBO moniBO = (ReceptInfoBO)bo;
        //発生中警報BOから監視装置ＩＤを引き継ぎ
        String moniEquipId = moniBO.getSotiId();
        String userId = moniBO.getUserId();

        // 結果格納(返信)用Collection
        List list = new ArrayList();

        try {
            // SQLのプリコンパイル
            pstmt = conn.prepareStatement(SELECT_SQL);
            // SQLのパラメータ設定
            // センタ接続装置ＩＤ
            pstmt.setString(1, moniEquipId);
            // 情報転送装置ＩＤ
            pstmt.setString(2, moniEquipId);
            // 情報転送装置ユニットＩＤ
            pstmt.setString(3, moniEquipId);
            // 監視装置ＩＤ
            pstmt.setString(4, moniEquipId);
            // 簡易ＲＥＩＤ
            pstmt.setString(5, moniEquipId);
            // 処理実行
            rs = pstmt.executeQuery();
            if (rs.next()) {
                list.add(new Integer(rs.getBigDecimal(1).intValue())); // センタ接続装置
                list.add(new Integer(rs.getBigDecimal(2).intValue())); // 情報転送装置
                list.add(new Integer(rs.getBigDecimal(3).intValue())); // 情報転送装置ユニット
                list.add(new Integer(rs.getBigDecimal(4).intValue())); // 監視装置
                list.add(new Integer(rs.getBigDecimal(5).intValue())); // 簡易ＲＥ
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
 * $Log: AccomInfoDetailDivergeDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
