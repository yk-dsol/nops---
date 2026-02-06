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
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.monitoring.macroalarmconddisp.macroalarmconddisp.MacroCondSrcBO;
import jp.co.ntt_f.ops.message.cs.monitoring.macroalarmconddisp.macroalarmconddisp.MacroAlarmGenCondBO;

/**
 * <p>[概 要] マクロ条件ビル情報取得永続化クラスです。</p>
 * <p>[詳 細] マクロ条件のビル情報取得に利用します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/26 v3_2-35 変更。
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @author 2008/01/26 井堀 亮佑 v3_2-35 変更
 */
public class MacroAlarmBillInfoGetDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroAlarmBillInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "マクロ条件ビル情報取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "MacroAlarmBillInfoGetDAO");

    // v3_2-35 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT2 =
                    DBUtil.createSelHint("LEADING(E_SOTI)"
                            + "INDEX(E_SOTI E_SOTI_N13) INDEX(E_SITEN E_SITEN_N1) "
                            + "INDEX(E_EIGYO E_EIGYO_N1) INDEX(E_SC E_SC_N1) "
                            + "INDEX(E_KIKIBILL E_KIKIBILL_N1) INDEX(E_STFOOR E_STFOOR_P) "
                            + "INDEX(SISN E_SISNKAI_N1) INDEX(SISN2 E_SISNKAI_N1) "
                            + "USE_NL(E_SITEN E_EIGYO E_SC E_KIKIBILL E_STFOOR SISN SISN2)", "");
    // v3_2-35 追加終了

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " A_SITEN_NM " // ブロック支店名称
        + " ,A_EIGYO_NM " // 県域支店名称
        + " ,A_SC_NM " // サービスセンタ名称
        + " ,A_BILL_NM " // ビル名称
        + " ,A_BLRANK_CD " // ビルランクＣＤ
        + " ,A_SISNKAI1 " // 資産管理会社名称(設備)
        + " ,A_SISNKAI2 " // 資産管理会社名称(ビル)
        + " ,A_SOT_NM1 " // 監視装置名称（共有）
        + " ,A_SOT_NM2 " // 監視装置名称（個別）
        + " ,A_GOKI " // 号器
        + " ,A_FLOOR_NM " // 設置フロア名称
        // v3_2-35 追加開始
        + " ,BILL_SISNKAI_CD " // ビル資産管理会社ＣＤ
        + " ,SOTI_SISNKAI_CD " // 装置資産管理会社ＣＤ
        // v3_2-35 追加終了
        + " FROM "
        + " (SELECT "
        // v3_2-35 追加開始
        + HINT2 + " "
        // v3_2-35 追加終了
        + " DISTINCT "
        + " NVL(E_SITEN.A_SITEN_NM, '" // ブロック支店名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10)
        + "') AS A_SITEN_NM "
        + " ,NVL(E_EIGYO.A_EIGYO_NM, '" // 県域支店名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10)
        + "') AS A_EIGYO_NM "
        + " ,NVL(E_SC.A_SC_NM, '" // サービスセンタ名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 20)
        + "') AS A_SC_NM"
        + " ,NVL(E_KIKIBILL.A_BILL_NM, '" // ビル名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 24)
        + "') AS A_BILL_NM "
        + " ,E_KIKIBILL.A_BLRANK_CD AS A_BLRANK_CD " // ビルランクＣＤ
        + " ,NVL(SISN.A_SISNKAI_NM, '" // 資産管理会社名称(設備)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40)
        + "') AS A_SISNKAI1 "
        + " ,NVL(SISN2.A_SISNKAI_NM, '" // 資産管理会社名称(ビル)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40)
         + "') AS A_SISNKAI2 "
        + " ,NVL(E_SOTI.A_SOT_NM1, '" // 監視装置名称（共有）
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 30)
        + "') AS A_SOT_NM1 "
        + " ,NVL(E_SOTI.A_SOT_NM2, '"
        + PaddingCharConstants.DOUBLE_HYPHEN
         + "') AS A_SOT_NM2 " // 監視装置名称（個別）
        + " ,NVL(E_SOTI.A_GOKI, "
        + NullValueConstants.INT_NULL
        + ") AS A_GOKI "// 号器
        + " ,E_SOTI.A_KIKI_CD AS A_KIKI_CD " // 機器品名ＣＤ
        + " ,NVL(E_STFOOR.A_FLOOR_NM, '" // 設置フロア名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10)
        + "') AS A_FLOOR_NM "
        // v3_2-35 追加開始
        + " ,NVL(E_KIKIBILL.A_SISNKAI_CD, "
        + NullValueConstants.INT_NULL
        + ") AS BILL_SISNKAI_CD " // ビル資産管理会社ＣＤ
        + " ,NVL(E_SOTI.A_SISNKAI_CD, "
        + NullValueConstants.INT_NULL
        + ") AS SOTI_SISNKAI_CD "      // 装置資産管理会社ＣＤ
        // v3_2-35 追加終了
        + " FROM (((((((  " // FROM句
        + " E_SOTI LEFT OUTER JOIN E_SITEN  " // エンティティ名：監視装置 En ,ブロック支店 En
        + " ON E_SOTI.A_SITEN_CD = E_SITEN.A_SITEN_CD  " // ブロック支店ＣＤ
        + " AND E_SITEN.A_GENYOU_FLG = " // 現用フラグ
        + GenyouFlgConstants.FLAG_ON
        + ") "
        + " LEFT OUTER JOIN E_EIGYO " // エンティティ名 県域支店
        + " ON E_SOTI.A_EIGYO_CD = E_EIGYO.A_EIGYO_CD " // 県域支店ＣＤ
        + " AND E_EIGYO.A_GENYOU_FLG = " // 現用フラグ
        + GenyouFlgConstants.FLAG_ON
        + ") "
        + " LEFT OUTER JOIN E_SC  " // エンティティ名 サービスセンタ
        + " ON E_SOTI.A_SC_CD = E_SC.A_SC_CD " // サービスセンタＣＤ
        + " AND E_SC.A_GENYOU_FLG = " // 現用フラグ
        + GenyouFlgConstants.FLAG_ON
        + ") "
        + " LEFT OUTER JOIN E_KIKIBILL " // エンティティ名 ビル
        + " ON E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID " // ビルＩＤ
        + " AND E_KIKIBILL.A_GENYOU_FLG = " // 現用フラグ
        + GenyouFlgConstants.FLAG_ON
        + ") "
        + " LEFT OUTER JOIN E_STFOOR " // エンティティ名 設置フロア
        + " ON E_SOTI.A_FLOOR_CD = E_STFOOR.A_FLOOR_CD " // 設置フロアＣＤ
        + ") "
        + " LEFT OUTER JOIN E_SISNKAI SISN " // エンティティ名 資産管理会社
        + " ON E_SOTI.A_SISNKAI_CD = SISN.A_SISNKAI_CD " // 資産管理会社ＣＤ
        + " AND SISN.A_GENYOU_FLG = " // 現用フラグ
        + GenyouFlgConstants.FLAG_ON
        + ") "
        + " LEFT OUTER JOIN E_SISNKAI SISN2 " // エンティティ名 資産管理会社
        + " ON E_KIKIBILL.A_SISNKAI_CD = SISN2.A_SISNKAI_CD " // 資産管理会社ＣＤ
        + " AND SISN2.A_GENYOU_FLG = " // 現用フラグ
        + GenyouFlgConstants.FLAG_ON
        + ") "
        + " WHERE E_SOTI.A_SOTI_ID = ? " // WHERE句 監視装置 En 監視装置ＩＤ
        + " AND E_SOTI.A_BILL_ID = ? " // 現用フラグ
        + " AND E_SOTI.A_GENYOU_FLG = " // 現用フラグ
        + GenyouFlgConstants.FLAG_ON
        + ")";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MacroAlarmBillInfoGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MacroAlarmBillInfoGetDAO() {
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

        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // 結果格納(返信)用Collection
        List list = new ArrayList();

        // 引継ぎ検索条件
        MacroCondSrcBO beInfoReqBO = (MacroCondSrcBO) bo;
        String sotiId = beInfoReqBO.getSotiID(); // 監視装置ＩＤ
        String billId = beInfoReqBO.getBillID(); // ビルＩＤ
        if (MHH.isDebug()) {
            MHH.debug("KEY:sotiId = " + sotiId);
            MHH.debug("KEY:billId = " + billId);
        }

        try {
            // SQLのプリコンパイル
            pstmt = conn.prepareStatement(SELECT_SQL);

            // SQLのパラメータ設定
            pstmt.setString(1, sotiId);
            pstmt.setString(2, billId);

            // 処理実行
            rs = pstmt.executeQuery();
            if (MHH.isDebug()) {
                MHH.debug("executeQuery success:");
            }
            if (rs.next()) {
                // 結果格納用ヘッダクラス
                MacroAlarmGenCondBO srcBO  = new MacroAlarmGenCondBO();

                // ブロック支店名称
                srcBO.setSitenNM(rs.getString(1));
                // 県域支店名称
                srcBO.setEigyoNM(rs.getString(2));
                // サービスセンタ名称
                srcBO.setScNM(rs.getString(3));
                // ビル名称
                srcBO.setBillNM(rs.getString(4));
                // ビルランクＣＤ
                if (rs.getBigDecimal(5) == null) {
                    srcBO.setBlRankCD(NullValueConstants.INT_NULL);
                } else {
                    srcBO.setBlRankCD(rs.getBigDecimal(5).intValue());
                }
                // 資産管理会社名称(設備)
                srcBO.setSisnkaiSoNM(rs.getString(6));
                // 資産管理会社名称(ビル)
                srcBO.setSisnkaiBkNM(rs.getString(7));
                // 監視装置名称（共有）
                srcBO.setSotNM1(rs.getString(8));
                // 監視装置名称（個別）
                srcBO.setSotNM2(rs.getString(9));
                // 号器
                srcBO.setGoki(rs.getBigDecimal(10).intValue());
                // 設置フロア名称
                srcBO.setFloorNM(rs.getString(11));

                // v3_2-35 追加開始
                // ビル資産管理会社ＣＤ
                srcBO.setSisnkaiBillCd(rs.getShort(12));
                // 装置資産管理会社ＣＤ
                srcBO.setSisnkaiSoCd(rs.getShort(13));
                // v3_2-35 追加終了

                list.add(srcBO);
            }

            if (MHH.isDebug()) {
                MHH.debug("Last rowCnt: " + list.size());
            }

            // 結果格納用CollectionにＤＢ検索結果オブジェクトを格納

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
            MHH.debug("MacroAlarmBillInfoGetDAO.select success:");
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
 * $Log: MacroAlarmBillInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
