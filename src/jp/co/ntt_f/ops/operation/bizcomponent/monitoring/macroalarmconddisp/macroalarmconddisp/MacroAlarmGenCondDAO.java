package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.macroalarmconddisp.macroalarmconddisp;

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
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.monitoring.macroalarmconddisp.macroalarmconddisp.MacroCondSrcBO;
import jp.co.ntt_f.ops.message.cs.monitoring.macroalarmconddisp.macroalarmconddisp.MacroAlarmGenCondBO;

/**
 * <p>[概 要] マクロ警報発生条件情報取得処理永続化クラスです。</p>
 * <p>[詳 細] マクロ警報発生条件情報取得に利用します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/09 CWK2-0244 SI4 対応。
 *            2006/07/06 CWK2-0206 PT2 対応。
 *            2006/12/26 v2_2-15 変更。</p>
 *            2007/05/14 CW22-0151SI 変更。</p>
 * <p>Copyright(c) 2005,2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @author 2006/05/09 橋本 浩一 CWK2-0244 SI4 バグ修正
 * @author 2006/07/06 原口 雅則 CWK2-0206 PT2 バグ修正
 * @author 2006/12/26 鄭林琳 v2_2-15 変更
 * @author 2007/05/14 方頴慧 CW22-0151SI 変更
 */
public class MacroAlarmGenCondDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroAlarmGenCondDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "マクロ警報発生条件情報取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "MacroAlarmGenCondDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + "A_HE_HU_FLG"          // 発生・復旧フラグ
        + " ,TO_CHAR_A_KHAFU_DT" // 警報発生・復旧日時
        + " ,A_BLRANK_CD"        // ビルランクＣＤ
        + " ,A_FLOOR_CD"         // 設置フロアＣＤ
        + " ,A_FLOOR_NM"         // 設置フロア名称
        + " ,A_SOTI_ID"          // 監視装置ＩＤ
        + " ,A_MB_FLG"           // Ｍ系・簡易ＲＥ識別フラグ
        + " ,A_KEIHOU_CD"        // 警報内容ＣＤ
        + " ,A_KEIHOU_NM"        // 警報内容名称
        + " ,A_KEIHOUSBT_CD"     // 警報種別ＣＤ
        + " ,A_KEIHOUSBT_NM"     // 警報種別名称
        + " ,A_TIKITANSISBT_CD"  // 地気端子種別ＣＤ
        + " ,A_KEIHODT_SBT"      // 警報日時識別
        + " ,A_KEIHO_SIBT_CD"    // 警報識別ＣＤ
        + " ,A_KEIHO_SIST_CD"    // 警報識別詳細ＣＤ
        + " ,A_TAIOUBUNRUI_CD"   // 対応分類ＣＤ
        + " ,A_TAIOUBUNRUI_NM"   // 対応分類名称
        + " ,A_KYOYU_FLG"        // 共有フラグ
        + " ,A_KEISOKU_GID"      // 警報計測値グループＩＤ
        + " ,A_SITEN_NM"         // ブロック支店名称
        + " ,A_OPSSBT_CD"        // 東西ＯＰＣ識別ＣＤ
        + " ,A_EIGYO_NM"         // 県域支店名称
        + " ,A_SC_NM"            // サービスセンタ名称
        + " ,A_BILL_NM"          // ビル名称
        + " ,A_SOT_NM1"          // 監視装置名称（共有）
        + " ,A_SOT_NM2"          // 監視装置名称（個別）
        + " ,A_GOKI"             // 号器
        + " ,A_SOTI_IF_CD"       // 設備Ｉ/Ｆ種別ＣＤ
        + " ,A_SISNKAI_NM_BILL"  // 資産管理会社（ビル）
        + " ,A_SISNKAI_NM_SOTI"  // 資産管理会社（装置）
        //CW22-0151SI 追加開始
        + " ,A_KEIHO_ID"  // 警報ID
        //CW22-0151SI 追加終了
        + " FROM "
        + " (SELECT "
        // 警報履歴
        + " KEHR.A_HE_HU_FLG AS A_HE_HU_FLG"                 // 発生・復旧フラグ
        //v2_2-15変更行
        //+ " ,TO_CHAR(KEHR.A_KHAFU_DT, 'YYYY/MM/DD HH24:MI') AS TO_CHAR_A_KHAFU_DT" // 警報発生・復旧日時
        + " ,TO_CHAR(KEHR.A_KHAFU_DT, 'YYYY/MM/DD HH24:MI:SS') AS TO_CHAR_A_KHAFU_DT" // 警報発生・復旧日時
        + " ,NVL(KEHR.A_BLRANK_CD, "                         // ビルランクＣＤ
        + NullValueConstants.INT_NULL
        + ") AS A_BLRANK_CD"
        + " ,NVL(KEHR.A_FLOOR_CD, "                          // 設置フロアＣＤ
        + NullValueConstants.INT_NULL
        + ") AS A_FLOOR_CD"
        + " ,NVL(KEHR.A_FLOOR_NM, '"                         // 設置フロア名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10)
        + "') AS A_FLOOR_NM"
        + " ,KEHR.A_SOTI_ID AS A_SOTI_ID"                    // 監視装置ＩＤ
        + " ,KEHR.A_MB_FLG AS A_MB_FLG"                      // Ｍ系・簡易ＲＥ識別フラグ
        + " ,NVL(KEHR.A_KEIHOU_CD, "                         // 警報内容ＣＤ
        + NullValueConstants.INT_NULL
        + ") AS A_KEIHOU_CD"
        + " ,NVL(KEHR.A_KEIHOU_NM, '"                        // 警報内容名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 30)
        + "') AS A_KEIHOU_NM"
        + " ,KEHR.A_KEIHOUSBT_CD AS A_KEIHOUSBT_CD"          // 警報種別ＣＤ
        + " ,KEHR.A_KEIHOUSBT_NM AS A_KEIHOUSBT_NM"          // 警報種別名称
        + " ,KEHR.A_TIKITANSISBT_CD AS A_TIKITANSISBT_CD"    // 地気端子種別ＣＤ
        + " ,KEHR.A_KEIHODT_SBT AS A_KEIHODT_SBT"            // 警報日時識別
        + " ,KEHR.A_KEIHO_SIBT_CD AS A_KEIHO_SIBT_CD"        // 警報識別ＣＤ
        + " ,KEHR.A_KEIHO_SIST_CD AS A_KEIHO_SIST_CD"        // 警報識別詳細ＣＤ
        + " ,NVL(KEHR.A_TAIOUBUNRUI_CD, "                    // 対応分類ＣＤ
        + NullValueConstants.INT_NULL
        + ") AS A_TAIOUBUNRUI_CD"
        // CWK2-0206 PT2 修正開始
        //+ " ,NVL(KEHR.A_TAIOUBUNRUI_NM, '"                   // 対応分類名称
        //+ PaddingCharConstants.DOUBLE_HYPHEN
        //+ "') AS A_TAIOUBUNRUI_NM"
        + ", CASE WHEN KEHR.A_TAIOUBUNRUI_CD IS NULL THEN NVL(KEHR.A_TAIOUBUNRUI_NM, '"
        + PaddingCharConstants.DOUBLE_HYPHEN
        + "') ELSE NVL(KEHR.A_TAIOUBUNRUI_NM, '"
        + StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, 30)
        + "') END A_TAIOUBUNRUI_NM"
        // CWK2-0206 PT2 修正終了
        + " ,NVL(KEHR.A_KYOYU_FLG, "                         // 共有フラグ
        + NullValueConstants.INT_NULL
        + ") AS A_KYOYU_FLG"
        + " ,NVL(KEHR.A_KEISOKU_GID, "                       // 警報計測値グループＩＤ
        + NullValueConstants.LONG_NULL
        + ") AS A_KEISOKU_GID"
        // ブロック支店
        + " ,NVL(SITN.A_SITEN_NM, '"                         // ブロック支店名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10)
        + "') AS A_SITEN_NM"
        + " ,NVL(SITN.A_OPSSBT_CD, "                         // 東西ＯＰＣ識別ＣＤ
        + NullValueConstants.INT_NULL
        + ") AS A_OPSSBT_CD"
        // 県域支店
        + " ,NVL(EIGY.A_EIGYO_NM, '"                         // 県域支店名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10)
        + "') AS A_EIGYO_NM"
        // サービスセンタ
        + " ,NVL(SC.A_SC_NM, '"                              // サービスセンタ名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 20)
        + "') AS A_SC_NM"
        // ビル
        + " ,NVL(BILL.A_BILL_NM, '"                          // ビル名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 24)
        + "') AS A_BILL_NM"
        // 監視装置
        + " ,NVL(SOTI.A_SOT_NM1, '"                          // 監視装置名称（共有）
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 30)
        + "') AS A_SOT_NM1"
        + " ,NVL(SOTI.A_SOT_NM2, '"                          // 監視装置名称（個別）
        + PaddingCharConstants.DOUBLE_HYPHEN
        + "') AS A_SOT_NM2"
        + " ,NVL(SOTI.A_GOKI, "                              // 号器
        + NullValueConstants.INT_NULL
        + ") AS A_GOKI"
        + " ,NVL(SOTI.A_SOTI_IF_CD, "                        // 設備Ｉ/Ｆ種別ＣＤ
        + NullValueConstants.INT_NULL
        + ") AS A_SOTI_IF_CD"
        // 資産管理会社（ビル）
        + " ,NVL(SIS1.A_SISNKAI_NM, '"                       // 資産管理会社（ビル）
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40)
        + "') AS A_SISNKAI_NM_BILL"
        // 資産管理会社（装置）
        + " ,NVL(SIS2.A_SISNKAI_NM, '"                       // 資産管理会社（装置）
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40)
        + "') AS A_SISNKAI_NM_SOTI"
        //CW22-0151SI 追加開始
        + " ,KEHR.A_KEIHO_ID AS A_KEIHO_ID"                  // 警報ID
        //CW22-0151SI 追加終了
        + " FROM"
        + " E_KEIHOR KEHR"    // 警報履歴
        + " ,E_SITEN SITN"    // ブロック支店
        + " ,E_EIGYO EIGY"    // 県域支店
        + " ,E_SC SC"         // サービスセンタ
        + " ,E_KIKIBILL BILL" // ビル
        + " ,E_SOTI SOTI"     // 監視装置
        + " ,E_SISNKAI SIS1"  // 資産管理会社（ビル）
        + " ,E_SISNKAI SIS2"  // 資産管理会社（装置）
        + " WHERE KEHR.A_BILL_ID = ?" // ビルＩＤ
        + " AND KEHR.A_SOTI_ID = ?" // 監視装置ＩＤ
        + " AND KEHR.A_KEIHOUSBT_CD = ?" // 警報種別ＣＤ
        + " AND KEHR.A_KEIHOU_CD = ?" // 警報内容ＣＤ
        // CWK2-0244 SI4 追加開始
        + " AND KEHR.A_KEIHO_SIST_CD = ?" // 警報識別詳細ＣＤ
        // CWK2-0244 SI4 追加終了
        + " AND KEHR.A_SITEN_CD = SITN.A_SITEN_CD (+) " // ブロック支店ＣＤ
        + " AND KEHR.A_EIGYO_CD = EIGY.A_EIGYO_CD (+) " // 県域支店ＣＤ
        + " AND KEHR.A_SC_CD = SC.A_SC_CD (+) "         // サービスセンタＣＤ
        + " AND KEHR.A_BILL_ID = BILL.A_BILL_ID (+) "   // ビルＩＤ
        + " AND KEHR.A_SOTI_ID = SOTI.A_SOTI_ID (+)"    // 監視装置ＩＤ
        + " AND KEHR.A_SISNKAI_BK_RID = SIS1.A_SISNKAI_RID (+)" // 資産管理会社履歴ＩＤ（ビル）
        + " AND KEHR.A_SISNKAI_SO_RID = SIS2.A_SISNKAI_RID (+)" // 資産管理会社履歴ＩＤ（装置）
        + " AND SITN.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON  // 現用フラグ
        + " AND EIGY.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON  // 現用フラグ
        + " AND SC.A_GENYOU_FLG (+) = "   + GenyouFlgConstants.FLAG_ON  // 現用フラグ
        + " AND BILL.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON  // 現用フラグ
        + " AND SOTI.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON  // 現用フラグ
        + " ORDER BY KEHR.A_KHAFU_DT DESC " // 最新順
        + " ) WHERE ROWNUM <= 1 "; // ROWNUM // 最新一件

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MacroAlarmGenCondDAO() {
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
        MacroCondSrcBO srcBO = (MacroCondSrcBO) bo;
        String billID = srcBO.getBillID();          // ビルＩＤ
        String sotiID = srcBO.getSotiID();          // 監視装置ＩＤ
        int keihouSbtCD = srcBO.getKeihouSbtCD();   // 警報種別ＣＤ
        int keihouCD = srcBO.getKeihouCD();         // 警報内容ＣＤ
        // CWK2-0244 SI4 追加開始
        int keihoSistCD = srcBO.getKeihoSistCD();   // 警報識別詳細ＣＤ
        // CWK2-0244 SI4 追加終了

        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // 結果格納用Collection
        List list = new ArrayList();

        // 結果格納用ヘッダクラス
        MacroAlarmGenCondBO genCondBO  = new MacroAlarmGenCondBO();

        try {

            // SQLのプリコンパイル
            pstmt = conn.prepareStatement(SELECT_SQL);

            // SQLのパラメータ設定
            pstmt.setString  (1, billID);      // ビルＩＤ
            pstmt.setString  (2, sotiID);      // 監視装置ＩＤ
            pstmt.setInt     (3, keihouSbtCD); // 警報種別ＣＤ
            pstmt.setInt     (4, keihouCD);    // 警報内容ＣＤ
            // CWK2-0244 SI4 追加開始
            pstmt.setInt     (5, keihoSistCD); // 警報識別詳細ＣＤ
            // CWK2-0244 SI4 追加終了

            // 処理実行
            rs = pstmt.executeQuery();

            if (rs.next()) {
                // 警報履歴
                genCondBO.setHeHuFlg(rs.getBigDecimal(1).intValue());         // 発生・復旧フラグ
                genCondBO.setKhafuDT(rs.getString(2));                        // 警報発生・復旧日時
                genCondBO.setBlRankCD(rs.getBigDecimal(3).intValue());        // ビルランクＣＤ
                genCondBO.setFloorCD(rs.getBigDecimal(4).intValue());         // 設置フロアＣＤ
                genCondBO.setFloorNM(rs.getString(5));                        // 設置フロア名称
                genCondBO.setSotiID(rs.getString(6));                         // 監視装置ＩＤ
                genCondBO.setMbFlg(rs.getBigDecimal(7).intValue());           // Ｍ系・簡易ＲＥ識別フラグ
                genCondBO.setKeihouCD(rs.getBigDecimal(8).intValue());        // 警報内容ＣＤ
                genCondBO.setKeihouNM(rs.getString(9));                       // 警報内容名称
                genCondBO.setKeihouSbtCD(rs.getBigDecimal(10).intValue());    // 警報種別ＣＤ
                genCondBO.setKeihouSbtNM(rs.getString(11));                   // 警報種別名称
                genCondBO.setTikitansiSbtCD(rs.getBigDecimal(12).intValue()); // 地気端子種別ＣＤ
                genCondBO.setKeihoDtSbt(rs.getBigDecimal(13).intValue());     // 警報日時識別
                genCondBO.setKeihoSibtCD(rs.getBigDecimal(14).intValue());    // 警報識別ＣＤ
                genCondBO.setKeihoSistCD(rs.getBigDecimal(15).intValue());    // 警報識別詳細ＣＤ
                genCondBO.setTaioubunruiCD(rs.getBigDecimal(16).intValue());  // 対応分類ＣＤ
                genCondBO.setTaioubunruiNM(rs.getString(17));                 // 対応分類名称
                genCondBO.setKyoyuFlg(rs.getBigDecimal(18).intValue());       // 共有フラグ
                genCondBO.setKeisokuGID(rs.getBigDecimal(19).longValue());    // 警報計測値グループＩＤ
                // ブロック支店
                genCondBO.setSitenNM(rs.getString(20));                       // ブロック支店名称
                genCondBO.setOpcSbtCd(rs.getBigDecimal(21).intValue());       // 東西ＯＰＣ識別ＣＤ
                // 県域支店
                genCondBO.setEigyoNM(rs.getString(22));                       // 県域支店名称
                // サービスセンタ
                genCondBO.setScNM(rs.getString(23));                          // サービスセンタ名称
                // ビル
                genCondBO.setBillNM(rs.getString(24));                        // ビル名称
                // 監視装置
                genCondBO.setSotNM1(rs.getString(25));                        // 監視装置名称（共有）
                genCondBO.setSotNM2(rs.getString(26));                        // 監視装置名称（個別）
                genCondBO.setGoki(rs.getBigDecimal(27).intValue());           // 号器
                genCondBO.setSotiIFCD(rs.getBigDecimal(28).intValue());       // 設備Ｉ/Ｆ種別ＣＤ
                // 資産管理会社（ビル）
                genCondBO.setSisnkaiBkNM(rs.getString(29));                   // 資産管理会社（ビル）
                // 資産管理会社（装置）
                genCondBO.setSisnkaiSoNM(rs.getString(30));                   // 資産管理会社（装置）
                //CW22-0151SI 追加開始
                //警報ID
                genCondBO.setKeihoID(rs.getBigDecimal(31).longValue());       // 警報ID
                //CW22-0151SI 追加終了


                // 結果格納用ListにＤＢ検索オブジェクトを格納
                list.add(genCondBO);
            }

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(srcBO.getUserId(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(srcBO.getUserId(), e);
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
        logHelper.setUserId(userId);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

}

/*
 * $Log: MacroAlarmGenCondDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
