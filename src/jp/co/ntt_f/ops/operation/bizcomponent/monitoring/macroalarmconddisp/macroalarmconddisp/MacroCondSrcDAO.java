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
// v3_2-35 削除開始
// import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// v3_2-35 削除終了
// CWK2-0242 PT2 追加行
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.monitoring.macroalarmconddisp.macroalarmconddisp.MacroAlarmReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.macroalarmconddisp.macroalarmconddisp.MacroCondSrcBO;

/**
 * <p>[概 要] マクロ警報発生条件情報取得処理に使用する検索条件取得処理永続化クラスです。</p>
 * <p>[詳 細] マクロ警報発生条件情報取得処理に使用する検索条件取得に利用します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/09 CWK2-0244 SI4 対応。
 *            2006/06/29 CWK2-0242 PT2 対応。
 *            2006/07/21 CWK2-0003 MA(CWK2-0058 PT3) 対応。
 *            2008/01/26 v3_2-35 変更。
 *            2008/03/31 CW32-0405 SI修正</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @author 2006/05/09 橋本 浩一 CWK2-0244 SI4 バグ修正
 * @author 2006/06/29 原口 雅則 CWK2-0242 PT2 バグ修正
 * @author 2006/07/21 梶村 健太 CWK2-0003 MA(CWK2-0058 PT3) バグ修正
 * @author 2008/01/26 井堀 亮佑 v3_2-35 変更
 * @author 2008/03/31 井堀 亮佑 CW32-0405 SI修正
 */
public class MacroCondSrcDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroCondSrcDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "マクロ警報発生条件情報取得処理に使用する検索条件取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    // v3_2-35 変更開始
    // private static final String HINT =
    //                DBUtil.createSelHint("", "MacroCondSrcDAO");
    private static final String HINT =
        // CW32-0405 変更開始
        // DBUtil.createSelHint("LEADING(KR) INDEX(KR E_KEIHOR_P) "
        //         + "INDEX(KO E_MACRO_KEIHO_TEST1) INDEX(KJ E_MACRO_KEIHJ_N2) "
        //         + "USE_NL(KO KJ)", "MacroCondSrcDAO");
        DBUtil.createSelHint("LEADING(KR) INDEX(KR E_KEIHOR_P) "
            + "INDEX(KO E_MACRO_KEIHO_N1) INDEX(KJ E_MACRO_KEIHJ_N2) "
            + "USE_NL(KO KJ)", "MacroCondSrcDAO");
        // CW32-0405 変更終了
    // v3_2-35 変更終了

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
            + HINT
            + " KJ.A_HE_HU_FLG"           // マクロ警報条件 発生・復旧フラグ
            + " ,KJ.A_BILL_ID"            // マクロ警報条件 ビルＩＤ
            + " ,KJ.A_SOTI_ID"            // マクロ警報条件 監視装置ＩＤ
            + " ,KJ.A_KEIHOUSBT_CD"       // マクロ警報条件 警報種別ＣＤ
            + " ,KJ.A_KEIHOU_CD"          // マクロ警報条件 警報内容ＣＤ
            + " ,KJ.A_CHIKI_ID"           // マクロ警報条件 地気ＩＤ
            // CWK2-0003 MA(CWK2-0058 PT3) 追加開始
            + " ,KJ.A_KEISOKU_ID"         // マクロ警報条件 計測ＩＤ
            // CWK2-0003 MA(CWK2-0058 PT3) 追加終了
            // CWK2-0244 SI4 追加開始
            + " ,KJ.A_SIKIKH_KBN"         // マクロ警報条件 しきい値警報区分
            // CWK2-0244 SI4 追加終了
            + " ,KJ.A_MACRO_KEIHC_ID"     // マクロ警報条件 マクロ警報条件ＩＤ
            + " ,KJ.A_MACRO_KEIHO_ID"     // マクロ警報条件 マクロ警報ＩＤ
            + " FROM E_KEIHOR KR"         // 警報履歴
            + " ,E_MACRO_KEIHO KO"        // マクロ警報
            + " ,E_MACRO_KEIHJ KJ"        // マクロ警報条件
            + " WHERE KR.A_KEIHO_ID = ?"  // 警報ＩＤ
            + " AND KO.A_BILL_ID = ?"     // ビルＩＤ
            + " AND KR.A_BILL_ID = KO.A_BILL_ID"                // ビルＩＤ
            + " AND KR.A_SOTI_ID = KO.A_SOTI_ID"                // 監視装置ＩＤ
            + " AND KR.A_KEIHOU_CD = KO.A_KEIHOU_CD"            // 警報内容ＣＤ
            + " AND KR.A_KEIHOUSBT_CD = KO.A_KEIHOUSBT_CD"      // 警報種別ＣＤ
            // v3_2-35 削除開始
            // + " AND NVL(KR.A_TAIOUBUNRUI_CD, " + NullValueConstants.INT_NULL + ")"
            // + " = NVL(KO.A_TAIOUBUNRUI_CD, " + NullValueConstants.INT_NULL + ")"  // 対応分類ＣＤ
            // v3_2-35 削除終了
            + " AND KO.A_MACRO_KEIHO_ID = KJ.A_MACRO_KEIHO_ID"; //マクロ警報ＩＤ

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MacroCondSrcDAO() {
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
        MacroAlarmReqMsgBO reqMsgBO = (MacroAlarmReqMsgBO) bo;
        long keihoID = reqMsgBO.getAlarmHistoryID(); // 警報履歴ＩＤ
        String billID = reqMsgBO.getBillID();         // ビルＩＤ

        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // 結果格納用リスト
        List srcList = new ArrayList();

        try {

            // SQLのプリコンパイル
            pstmt = conn.prepareStatement(SELECT_SQL);

            // SQLのパラメータ設定
            pstmt.setLong  (1, keihoID); // 警報履歴ＩＤ
            pstmt.setString(2, billID);  // ビルＩＤ

            // 処理実行
            rs = pstmt.executeQuery();

            while (rs.next()) {

                // 結果格納用ヘッダクラス
                MacroCondSrcBO srcBO  = new MacroCondSrcBO();

                // CWK2-0242 PT2 修正開始
                //// マクロ警報条件 発生・復旧フラグ
                //srcBO.setHeHuFlg(rs.getBigDecimal(1).intValue());
                //// マクロ警報条件 ビルＩＤ
                //srcBO.setBillID(rs.getString(2));
                //// マクロ警報条件 監視装置ＩＤ
                //srcBO.setSotiID(rs.getString(3));
                //// マクロ警報条件 警報種別ＣＤ
                //srcBO.setKeihouSbtCD(rs.getBigDecimal(4).intValue());
                //// マクロ警報条件 警報内容ＣＤ
                //srcBO.setKeihouCD(rs.getBigDecimal(5).intValue());
                //// マクロ警報条件 地気ＩＤ
                //srcBO.setChikiId(rs.getString(6));
                //// CWK2-0244 SI4 追加開始
                //// マクロ警報条件 しきい値警報区分
                //srcBO.setSikikhKbn(rs.getBigDecimal(7).intValue());
                //// CWK2-0244 SI4 追加終了

                ResultSetWrap wrap = new ResultSetWrap(rs);

                // マクロ警報条件 発生・復旧フラグ
                srcBO.setHeHuFlg(wrap.getIntNull("A_HE_HU_FLG"));
                // マクロ警報条件 ビルＩＤ
                srcBO.setBillID(wrap.getString("A_BILL_ID"));
                // マクロ警報条件 監視装置ＩＤ
                srcBO.setSotiID(wrap.getString("A_SOTI_ID"));
                // マクロ警報条件 警報種別ＣＤ
                srcBO.setKeihouSbtCD(wrap.getIntNull("A_KEIHOUSBT_CD"));
                // マクロ警報条件 警報内容ＣＤ
                srcBO.setKeihouCD(wrap.getIntNull("A_KEIHOU_CD"));
                // マクロ警報条件 地気ＩＤ
                srcBO.setChikiId(wrap.getString("A_CHIKI_ID"));
                // マクロ警報条件 しきい値警報区分
                srcBO.setSikikhKbn(wrap.getIntNull("A_SIKIKH_KBN"));
                // CWK2-0242 PT2 修正終了
                // CWK2-0003 MA(CWK2-0058 PT3) 追加開始
                srcBO.setKeisokuId(wrap.getString("A_KEISOKU_ID"));
                // CWK2-0003 MA(CWK2-0058 PT3) 追加終了

                // 結果格納用ListにＤＢ検索結果を格納
                srcList.add(srcBO);
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(reqMsgBO.getUserId(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(reqMsgBO.getUserId(), e);
                }
            }
        }
        return srcList;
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
 * $Log: MacroCondSrcDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
