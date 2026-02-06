package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.kannithrhld.kannithrhld;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易しきい値通知情報検索クラスです。</p>
 * <p>[詳 細] 簡易しきい値通知電文に必要な項目を取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/22 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/04 CW32-0449SI 修正</p>
 * <p>[履 歴] 2008/04/14 CW32-0474SI 修正</p>
 * <p>[履 歴] 2008/04/28 CW32-0499SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/22 米谷 幸城 初版
 * @author 2008/04/04 米谷 幸城 CW32-0449SI 修正
 * @author 2008/04/14 米谷 幸城 CW32-0474SI 修正
 * @author 2008/04/28 山田 直樹 CW32-0499SI 修正
 */
final class SelectKanniNoticeInfoDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectKanniNoticeInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易しきい値通知情報取得処理";

    // CW32-0449SI 追加開始
    /**
     * 監視装置名称（共有）と（個別）のNULL時変換文字列です。
     */
    private static final String SOTI_NM_NULL_CHG_STR = "？？？？？？？？？？？？？？？";
    // CW32-0449SI 追加終了

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint(
                      "LEADING(KANNI) INDEX(KANNI E_KANNI_THRHLD_P) INDEX(EIGYO E_EIGYO_N1)"
                    + " INDEX(SC E_SC_N1) INDEX(BILL E_KIKIBILL_N1) INDEX(MCODE E_MULTIPURP_CODE_N1)"
                    + " INDEX(SISANA E_SISNKAI_N1) INDEX(SISANB E_SISNKAI_N1) "
                    + " INDEX(SISANJG E_SISNJGSH_N1) INDEX(SOTI E_SOTI_N1) INDEX(KEISOKU E_KEISOKU_N3)"
                    + " INDEX(FOOR E_STFOOR_P) USE_NL(KANNI EIGYO SC BILL MCODE SISANA SISANB"
                    + " SISANJG SOTI KEISOKU FOOR)", "SelectKanniNoticeInfoDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        " SELECT " + HINT
            + "   BILL.A_BILL_NM, "    // ビル・ビル名称
            + "   BILL.A_BILL_KNM, "    // ビル・ビル読み仮名称
            + "   SOTI.A_SOTI_ID, "    // 監視装置・監視装置ＩＤ
            + "   SOTI.A_FLOOR_CD, "    // 監視装置・設置フロアＣＤ
            + "   NVL(RTRIM(FOOR.A_FLOOR_NM),'？？？？？') A_FLOOR_NM, "    // 設置フロア・設置フロア名称
            + "   SOTI.A_KIKI_CD, "    // 監視装置・機器品名ＣＤ
            // CW32-0449SI 修正開始
            //+ "   NVL(RTRIM(SOTI.A_SOT_NM1),'？？？？？？？？？？？？？？？') A_SOT_NM1, "    // 監視装置・監視装置名称（共有）
            + "   NVL(RTRIM(SOTI.A_SOT_NM1),'" + SOTI_NM_NULL_CHG_STR + "') A_SOT_NM1, "    // 監視装置・監視装置名称（共有）
            // CW32-0449SI 修正終了
            + "   NVL(RTRIM(SOTI.A_SOT_NM2),'') A_SOT_NM2, "    // 監視装置・監視装置名称（個別）
            + "   SOTI.A_GOKI, "       // 監視装置・号器
            // CW32-0499SI 追加行
            + "   KEISOKU.A_KEISOKU_ID, "    // 計測・計測ＩＤ
            + "   SISANA.A_SISNKAI_CD BILL_SISNKAI_CD, "    // 資産管理会社・資産管理会社ＣＤ（ビル）
            + "   SISANA.A_SISNKAI_NM BILL_SISNKAI_NM,  "    // 資産管理会社・資産管理会社名称（ビル）
            + "   SISANB.A_SISNKAI_CD SOTI_SISNKAI_CD,  "    // 資産管理会社・資産管理会社ＣＤ（装置）
            + "   NVL(RTRIM(SISANB.A_SISNKAI_NM ),  "
            + "   '？？？？？？？？？？？？？？？？？？？？') SOTI_SISNKAI_NM, "  // 資産管理会社・資産管理会社名称（装置）
            + "   SISANJG.A_SISNJGSH_CD, "    // 資産管理事業所・資産管理事業所ＣＤ
            + "   EIGYO.A_EIGYO_CD, "    // 県域支店・県域支店ＣＤ
            + "   EIGYO.A_EIGYO_NM, "    // 県域支店・県域支店名称
            + "   SC.A_SC_CD, "    // サービスセンタ・サービスセンタＣＤ
            + "   SC.A_SC_NM, "    // サービスセンタ・サービスセンタ名称
            + "   MCODE.A_CODE_PROP_NM BILL_RANK  "    // 汎用コードマスタ・コード名称（ビルランク）
            + " FROM "
            + "   E_KANNI_THRHLD KANNI, "    // 簡易しきい値管理En
            + "   E_EIGYO EIGYO, "    // 県域支店En
            + "   E_SC SC, "    // サービスセンタEn
            + "   E_KIKIBILL BILL, "    // ビルEn
            + "   E_MULTIPURP_CODE MCODE, "    // 汎用コードマスタEn
            + "   E_SISNKAI SISANA, "    // 資産管理会社En（ビル）
            + "   E_SISNKAI SISANB, "    // 資産管理会社En（装置）
            + "   E_SISNJGSH SISANJG, "    // 資産管理事業所En
            + "   E_SOTI SOTI, "    // 監視装置En
            + "   E_KEISOKU KEISOKU, "    // 計測En
            + "   E_STFOOR FOOR  "    // 設置フロアEn
            + " WHERE "
            // 簡易しきい値・簡易しきい値管理ＩＤ　＝　バインド変数（簡易しきい値監視設備の簡易しきい値管理ＩＤ）
            + "   KANNI.A_KANNI_SHIKII_ID = ? AND "
            // 簡易しきい値管理・ビルＩＤ = ビル・ビルＩＤ
            + "   KANNI.A_BILL_ID = BILL.A_BILL_ID AND  "
            // ビル・現用フラグ = １（現用データ）
            + "   BILL.A_GENYOU_FLG = 1 AND "
            // 簡易しきい値管理・監視装置ＩＤ = 監視装置・監視装置ＩＤ
            + "   KANNI.A_SOTI_ID = SOTI.A_SOTI_ID(+) AND  "
            // 監視装置・現用フラグ = １（現用データ）
            + "   SOTI.A_GENYOU_FLG(+) = 1 AND "
            // ビル・県域支店ＣＤ = 県域支店・県域支店ＣＤ
            + "   BILL.A_EIGYO_CD = EIGYO.A_EIGYO_CD AND "
            // 県域支店・現用フラグ = １（現用データ）
            + "   EIGYO.A_GENYOU_FLG = 1 AND "
            // ビル・サービスセンタＣＤ = サービスセンタ・サービスセンタＣＤ
            + "   BILL.A_SC_CD = SC.A_SC_CD AND "
            // サービスセンタ・現用フラグ = １（現用データ）
            + "   SC.A_GENYOU_FLG = 1 AND "
            // ビル・資産管理会社ＣＤ = 資産管理会社（ビル）・資産管理会社ＣＤ
            + "   BILL.A_SISNKAI_CD = SISANA.A_SISNKAI_CD AND "
            // 資産管理会社（ビル）・現用フラグ = １（現用データ）
            + "   SISANA.A_GENYOU_FLG = 1 AND "
            // 監視装置・資産管理会社ＣＤ = 資産管理会社（装置）・資産管理会社ＣＤ
            + "   SOTI.A_SISNKAI_CD = SISANB.A_SISNKAI_CD(+) AND "
            // 資産管理会社（装置）・現用フラグ = １（現用データ）
            + "   SISANB.A_GENYOU_FLG(+) = 1 AND "
            // 監視装置・資産管理事業所ＣＤ = 資産管理事業所・資産管理事業所ＣＤ
            + "   SOTI.A_SISNJGSH_CD = SISANJG.A_SISNJGSH_CD(+) AND  "
            // 資産管理事業所・現用フラグ = １（現用データ）
            + "   SISANJG.A_GENYOU_FLG(+) = 1 AND "
            // 監視装置・設置フロアＣＤ = 設置フロア・設置フロアＣＤ
            + "   SOTI.A_FLOOR_CD = FOOR.A_FLOOR_CD(+) AND "
            // 簡易しきい値・計測内容ＣＤ = 計測・計測内容ＣＤ
            + "   KANNI.A_KEISOKU_CD = KEISOKU.A_KEISOKU_CD(+) AND "
            // 計測・監視装置ＩＤ = 簡易しきい値・監視装置ＩＤ
            + "   KEISOKU.A_SOTI_ID(+) = KANNI.A_SOTI_ID AND "
            // 汎用コードマスタ・汎用コードＩＤ = 002013(ビルランク記号)
            + "   MCODE.A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' AND "
            // 汎用コードマスタ・コード値 = ビル・ビルランクＣＤ
            + "   BILL.A_BLRANK_CD = MCODE.A_CODE_PROP(+)  ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectKanniNoticeInfoDAO(String newUserId) {
        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SelectKanniNoticeInfoDAO() {
        super (FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {
        // 簡易しきい値監視設備情報を取得する
        KanniThrhldEquipResultInfoBO monitorEquipInfo = (KanniThrhldEquipResultInfoBO)bo;

        // preparedに検索条件:簡易しきい値管理ＩＤを設定する
        ps.setLong(1, monitorEquipInfo.getKanniShikiiId());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList lst = new ArrayList();
        ResultSetWrap rsW =  new ResultSetWrap(rs);

        while (rsW.next()) {

            // 検索結果を格納する。
            KanniNoticeResultInfoBO resultBO = new KanniNoticeResultInfoBO();
            resultBO.setBillNm(rsW.getString("A_BILL_NM")); // ビル名称
            // CW32-0474SI修正開始
            //resultBO.setBillKnm(rsW.getString("A_BILL_KNM")); // ビル読み仮名称
            // ビル読み仮名称を設定
            if (rsW.getString("A_BILL_KNM") == null) {
                resultBO.setBillKnm("");
            } else {
                resultBO.setBillKnm(rsW.getString("A_BILL_KNM"));
            }
            // CW32-0474SI修正終了
            resultBO.setFloorCd(rsW.getIntNull("A_FLOOR_CD")); // 設置フロアＣＤ
            resultBO.setFloorNm(rsW.getString("A_FLOOR_NM")); // 設置フロア名称
            resultBO.setSotiId(rsW.getString("A_SOTI_ID")); // 監視装置ＩＤ
            resultBO.setKikiCd(rsW.getLongNull("A_KIKI_CD")); // 機器品名ＣＤ
            resultBO.setSotNm1(rsW.getString("A_SOT_NM1")); // 監視装置名称（共有）
            // CW32-0449SI 修正開始
            //resultBO.setSotNm2(rsW.getString("A_SOT_NM2")); // 監視装置名称（個別）
            // 監視装置名称（個別）を設定する。
            if (rsW.getString("A_SOT_NM2") == null) {
                // SQL取得結果がNULLの場合
                if (resultBO.getSotNm1().equals(SOTI_NM_NULL_CHG_STR)) {
                    // 監視装置名称（共有）がNULL時変換文字列の場合は監視装置名称（個別）に
                    // NULL時変換文字列を設定
                    resultBO.setSotNm2(SOTI_NM_NULL_CHG_STR);
                } else {
                    // 上記以外(装置が登録されていて、監視装置名称（個別）そのものにNULLが
                    // 設定されている場合は空文字を設定
                    resultBO.setSotNm2("");
                }
            } else {
                // SQL取得結果がNULL以外の場合、取得した値をそのまま設定
                resultBO.setSotNm2(rsW.getString("A_SOT_NM2"));
            }
            // 監視装置名称（共有）がNULL時変換文字列の場合、監視装置名称（個別）に空文字を設定
            // CW32-0449SI 修正終了
            int resultGoki = rsW.getIntNull("A_GOKI"); // 号器
            if (resultGoki == NullValueConstants.INT_NULL) {
                resultBO.setGoki("????");
            } else {
                resultBO.setGoki(String.valueOf(resultGoki));
            }
            // CW32-0499SI 追加行
            resultBO.setKeisokuId(rsW.getString("A_KEISOKU_ID")); // 計測ＩＤ
            resultBO.setBillSisnkaiCd(rsW.getIntNull("BILL_SISNKAI_CD")); // ビル資産管理会社ＣＤ
            resultBO.setBillSisnkaiNm(rsW.getString("BILL_SISNKAI_NM")); // ビル資産管理会社名称
            resultBO.setSotiSisnkaiCd(rsW.getIntNull("SOTI_SISNKAI_CD")); // 装置資産管理会社ＣＤ
            resultBO.setSotiSisnkaiNm(rsW.getString("SOTI_SISNKAI_NM")); // 装置資産管理会社名称
            resultBO.setSisnjgshCd(rsW.getIntNull("A_SISNJGSH_CD")); // 資産管理事業所ＣＤ
            resultBO.setEigyoCd(rsW.getIntNull("A_EIGYO_CD")); // 県域支店ＣＤ
            resultBO.setEigyoNm(rsW.getString("A_EIGYO_NM")); // 県域支店名称
            resultBO.setScCd(rsW.getIntNull("A_SC_CD")); // サービスセンタＣＤ
            resultBO.setScNm(rsW.getString("A_SC_NM")); // サービスセンタ名称
            resultBO.setBillRank(rsW.getString("BILL_RANK")); // ビルランク

            lst.add(resultBO);
        }

        return lst;
    }

}

/*
 * $Log: SelectKanniNoticeInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
