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
import jp.co.ntt_f.ops.message.cs.monitoring.accominfodetail.accominfodetail.AccomInfoDetailBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 情報転送装置En旧Ｂ系接続有無に対する永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class AccomInfoDetailXferOblineFlgDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AccomInfoDetailXferOblineFlgDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置En旧Ｂ系接続有無情報取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "AccomInfoDetailXferOblineFlgDAO");

    /**
     * 情報転送装置En検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " XF.A_OBLINE_FLG " // 旧Ｂ系接続有無
        + " FROM "
        + " E_XFER XF" // 情報転送装置En
        + " WHERE "
        + " XF.A_XFER_ID = ? " // 情報転送装置ID
        + " AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON; // 現用フラグ

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AccomInfoDetailXferOblineFlgDAO() {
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

        // 引継ぎ検索条件
        ReceptInfoBO infoEquipBO = (ReceptInfoBO) bo;

        // 情報転送装置ＩＤを取得
        String strXferId = infoEquipBO.getInfoTransEquipId();
        String userId = infoEquipBO.getUserId();

        // 結果格納（DB結果格納）用Collection
        List list = new ArrayList();

        try {
            // SQLのプリコンパイル
            pstmt = conn.prepareStatement(SELECT_SQL);
            // SQLのパラメータ設定 (情報転送装置ＩＤで検索)
            pstmt.setString(1, strXferId);
            // 処理実行
            rs = pstmt.executeQuery();
            if (rs.next()) {
                // ＢＯに結果を格納
                AccomInfoDetailBO infoTrEquipUnitSet = new AccomInfoDetailBO();
                // 旧Ｂ系接続有無
                infoTrEquipUnitSet.setOblineFlg(rs.getBigDecimal(1).intValue());
                list.add(infoTrEquipUnitSet);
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
 * $Log: AccomInfoDetailXferOblineFlgDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
