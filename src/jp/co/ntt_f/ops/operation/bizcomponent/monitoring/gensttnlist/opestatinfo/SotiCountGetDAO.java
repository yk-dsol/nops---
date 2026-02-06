package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.gensttnlist.opestatinfo;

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
import jp.co.ntt_f.ops.common.constants.UsKbnConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;

/**
 * <p>[概 要] 監視装置試験項目取得永続化クラスです。</p>
 * <p>[詳 細] 監視装置試験項目取得に利用します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class SotiCountGetDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SotiCountGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視装置試験項目取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "SotiCountGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " E_SIKENKOMOKU.A_SKNKOMOKU_NM" // 試験項目名称
        + " ,E_SIKENKOMOKU.A_SHORI_NO" // 処理番号
        + " FROM E_SIKENKOMOKU, E_SOTI" // FROM句 エンティティ名：試験項目 En, 監視装置 En
        + " WHERE E_SOTI.A_SOTI_ID = ?" // WHERE句 監視装置ＩＤ
        + " AND E_SOTI.A_SIKENGRP_CD = E_SIKENKOMOKU.A_SIKENGRP_CD" // 試験設備グループＣＤ
        + " AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON // 現用フラグ 現用データ
        + " AND E_SIKENKOMOKU.A_US_KBN = " + UsKbnConstants.STATE_INFO; // 運転・試験区分 運転状態情報

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SotiCountGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SotiCountGetDAO() {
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
        SotiCountSrchBO sotiSrchReqBO = (SotiCountSrchBO) bo;
        String sotiId = sotiSrchReqBO.getSotiId();

        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // 結果格納(返信)用Collection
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

            int rowCnt = 0;
            String sknkomokuNm = ""; // 試験項目名称
            String shoriNo = ""; // 処理番号

            while (rs.next()) {
                //二件以上の場合は中断
                if (rowCnt > 1) {
                    break;
                }
                sknkomokuNm = rs.getString(1);
                shoriNo = rs.getString(2);
                rowCnt++;
            }
            if (MHH.isDebug()) {
                MHH.debug("Last rowCnt: " + rowCnt);
            }

            // 結果格納用CollectionにＤＢ検索結果オブジェクトを格納
            list.add(new Integer(rowCnt));
            list.add(sknkomokuNm);
            list.add(shoriNo);

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(sotiSrchReqBO.getUserId(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(sotiSrchReqBO.getUserId(), e);
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("SotiCountGetDAO.select success:");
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
 * $Log: SotiCountGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
