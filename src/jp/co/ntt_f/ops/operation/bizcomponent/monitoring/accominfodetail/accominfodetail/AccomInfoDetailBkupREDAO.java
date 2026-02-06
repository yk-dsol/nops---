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
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.accominfodetail.accominfodetail.AccomInfoDetailBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易ＲＥEnからＢ系装置情報を取得する永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 */
public class AccomInfoDetailBkupREDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AccomInfoDetailBkupREDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易ＲＥEnＢ系装置情報取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "AccomInfoDetailBkupREDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " DISTINCT "
        + " KAN.A_KIKI_CD, " // 機器品名ＣＤ
        + " NVL(KAN.A_KANNIRE_CNM, '" // 簡易ＲＥ名称(共有)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 30) + "'), "
        + " NVL(KAN.A_KANNIRE_KNM, '" + PaddingCharConstants.DOUBLE_HYPHEN + "'), " // 簡易ＲＥ名称(個別)
        + " NVL(FOOR.A_FLOOR_NM, '" // 設置フロア名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10) + "'), "
        + " NVL(BILL.A_BILL_NM, '" // ビル名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 24) + "'), "
        + " NVL(BILL.A_BLRANK_CD, " + NullValueConstants.INT_NULL + "), " // ビルランクＣＤ
        + " KAN.A_GOKI " // 号器
        + " FROM E_KANNIRE KAN, E_STFOOR FOOR, E_KIKIBILL BILL"
        + " WHERE " // 簡易ＲＥEn, 設置フロアEn, ビルEn
        + " KAN.A_KANNIRE_ID = ? " // 簡易ＲＥＩＤ
        + " AND KAN.A_FLOOR_CD = FOOR.A_FLOOR_CD (+) " // 設置フロアＣＤ
        + " AND KAN.A_BILL_ID = BILL.A_BILL_ID (+) " // ビルＩＤ
        + " AND KAN.A_GENYOU_FLG = BILL.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND KAN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON; // 現用フラグ

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AccomInfoDetailBkupREDAO() {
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

        //BOから簡易ＲＥＩＤを引き継ぎ
        String infoTransEquId = udgenBO.getSotiId();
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
                //ＢＯに結果を格納
                AccomInfoDetailBO simpReSet = new AccomInfoDetailBO();

                //機器品名ＣＤ
                simpReSet.setMachineNmCd(rs.getBigDecimal(1).intValue());
                //監視装置名称(共有)
                simpReSet.setMonitorEquipNm1Bkup(rs.getString(2));
                //監視装置名称(個別）
                simpReSet.setMonitorEquipNm2Bkup(rs.getString(3));
                //設置フロア名称
                simpReSet.setFloorNmBkup(rs.getString(4));
                //ビル名称
                simpReSet.setBilNmBkup(rs.getString(5));
                //ビルランクＣＤ
                simpReSet.setBilRankCdBkup(rs.getBigDecimal(6).intValue());
                // 号器
                simpReSet.setNumBkup(rs.getBigDecimal(7).intValue());

                list.add(simpReSet);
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
 * $Log: AccomInfoDetailBkupREDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
