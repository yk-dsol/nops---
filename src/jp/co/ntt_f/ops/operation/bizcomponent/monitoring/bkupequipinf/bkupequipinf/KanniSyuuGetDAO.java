package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.bkupequipinf.bkupequipinf;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.monitoring.bkupequipinfo.bkupequipinfo.BkupEquipInfoRsltMsgHeaderBO;

/**
 * <p>[概 要] 簡易ＲＥ収容情報取得永続化クラスです。</p>
 * <p>[詳 細] 簡易ＲＥ取得に利用します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class KanniSyuuGetDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniSyuuGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易ＲＥ収容情報取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "KanniSyuuGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT DISTINCT "
        + HINT
        + " XFER_ID,"
        + " SNMP_ID,"
        + " BILL_ID"
        + " FROM ("
        + " SELECT "
        + " NVL(SYUU.A_XFER_ID, '') AS XFER_ID " // 情報転送装置ＩＤ
        + " ,NVL(SYUU.A_SNMP_SOTI_ID, '') AS SNMP_ID " // ＳＮＭＰ監視装置ＩＤ
        + " ,SYUU.A_BILL_ID AS BILL_ID" // ビルＩＤ
        + " FROM E_KANNIRE KANNIRE ,E_KANNI_SYUU SYUU, E_XFER XFER, E_SOTI SOTI "
        // エンティティ名：簡易ＲＥ En, 簡易ＲＥ収容情報 En, 情報転送装置 En, 監視装置 En
        + " WHERE KANNIRE.A_KANNIRE_ID = SYUU.A_KANNIRE_ID" // 簡易ＲＥＩＤ
        + " AND KANNIRE.A_KANNIRE_ID = ?" // WHERE句 簡易ＲＥＩＤ
        + " AND SYUU.A_XFER_ID = XFER.A_XFER_ID (+) " // 情報転送装置ＩＤ
        + " AND SYUU.A_SNMP_SOTI_ID = SOTI.A_SOTI_ID (+) " // 監視装置ＩＤ
        + " AND KANNIRE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON // 現用フラグ
        + " ORDER BY SYUU.A_BILL_ID," // ビルＩＤ
        // 監視装置 En、 フロア、機器品名ＣＤ、監視装置名称（個別）、号器、ＳＮＭＰ監視装置ＩＤ
        + " SOTI.A_FLOOR_CD, SOTI.A_KIKI_CD, SOTI.A_SOT_NM2, SOTI.A_GOKI, SYUU.A_SNMP_SOTI_ID, "
        // 情報転送装置 En、 フロア、機器品名ＣＤ、情報転送装置名称（個別）、号器、情報転送装置ＩＤ
        + " XFER.A_FLOOR_CD, XFER.A_KIKI_CD, XFER.A_XFER_KNM, XFER.A_GOKI, SYUU.A_XFER_ID "
        + ")";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(KanniSyuuGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KanniSyuuGetDAO() {
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException SQL異常
     */
    public Collection select(DBConnection conn, IBusinessObject bo) throws SQLException {

        // 引継ぎ検索条件
        BEInfoSrchSotiIdBO beInfoReqBO = (BEInfoSrchSotiIdBO) bo;
        String sotiId = beInfoReqBO.getSotiId();

        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // 結果格納用Collection
        List list = new ArrayList();

        try {
            if (MHH.isDebug()) {
                MHH.debug("KEY: " + sotiId);
            }

            // SQLのプリコンパイル
            pstmt = conn.prepareStatement(SELECT_SQL);

            // SQLのパラメータ設定
            pstmt.setString(1, sotiId);

            // 処理実行
            rs = pstmt.executeQuery();

            if (MHH.isDebug()) {
                MHH.debug("executeQuery success:");
            }

            while (rs.next()) {
                // 結果格納用ヘッダクラス
                BkupEquipInfoRsltMsgHeaderBO rsltHeaderSyuu  = new BkupEquipInfoRsltMsgHeaderBO();

                rsltHeaderSyuu.setXferId(rs.getString(1));
                rsltHeaderSyuu.setSnmpSotiId(rs.getString(2));
                rsltHeaderSyuu.setBillId(rs.getString(3));

                // 結果格納用CollectionにＤＢ検索オブジェクトを格納
                list.add(rsltHeaderSyuu);
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(beInfoReqBO.getUserId(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(beInfoReqBO.getUserId(), e);
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("KanniSyuuGetDAO.select success:");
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
        logHelper.setUserId(userId);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

}

/*
 * $Log: KanniSyuuGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
