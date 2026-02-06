package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate;

import java.sql.PreparedStatement;
import java.sql.SQLException;
// CW22-0317SI 削除行
//import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComSupportBasicSearch;
// CWK2-0112MA 削除行
//import jp.co.ntt_f.ops.common.constants.AutoTaioFlgConstants;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
// CWK2-0112MA 削除開始
//import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
//import jp.co.ntt_f.ops.common.constants.SikenFlgConstants;
// CWK2-0112MA 削除終了
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TaiocyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokukaiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] S/L-U,M/L-U,FU通信異常の場合の警報履歴（復旧）登録クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/08/28 CWK2-0112 MA 対応。
 *            2007/04/17 CW22-0317SI 修正。</p>
 *  * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 * @author 2006/08/28 広瀬 直之 CWK2-0112MA 対応
 * @author 2007/04/17 田中 壮一 CW22-0317SI 修正
 * */

public class KeihorInsertSMFCommDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihorInsertSMFCommDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報履歴（復旧）登録（S/L-U,M/L-U,FU通信異常）";

    /**
     * シーケンスのオブジェクト名です。
     */
    private static final String SEQ_NAME = "A_KEIHO_ID_SEQ";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "KeihorInsertSMFCommDAO");

    /**
     * DBConnectionです。
     */
    private DBConnection connection;

    /**
     * INSERT時に使用するSQL文（警報識別詳細ＣＤ＝S/L-U通信異常、M/L-U通信異常、FU通信異常）です。
     */
    private static final String SELECT =
          "SELECT "
        +     "?, "                                     // 警報ＩＤ
        +     HeHuFlgConstants.RESTORATION + ", "       // 発生・復旧フラグ
        +     "SYSDATE, "                               // 警報発生・復旧日時
        +     "?, "                                     // ブロック支店ＣＤ
        +     "SITEN.A_SITEN_RID, "                     // ブロック支店履歴ＩＤ
        +     "?, "                                     // 県域支店ＣＤ
        +     "EIGYO.A_EIGYO_RID, "                     // 県域支店履歴ＩＤ
        +     "?, "                                     // サービスセンタＣＤ
        +     "SC.A_SC_RID, "                           // サービスセンタ履歴ＩＤ
        +     "?, "                                     // ビルＩＤ
        +     "BILL.A_BILL_RID, "                       // ビル履歴ＩＤ
        +     "?, "                                     // ビルランクＣＤ
        +     "?, "                                     // 設置フロアＣＤ
        +     "?, "                                     // 設置フロア名称
        +     "?, "                                     // 監視装置ＩＤ
        +     "SOTI.A_XFERUNIT_RID, "                   // 監視装置履歴ＩＤ
        +     "SISNA.A_SISNKAI_RID, "                   // 資産管理会社履歴ＩＤ（ビル）
        +     "SOTI.A_SISNKAI_CD, "                     // 資産管理会社ＣＤ（装置）
        +     "SISNB.A_SISNKAI_RID, "                   // 資産管理会社履歴ＩＤ（装置）
        +     "SOTI.A_SISNJGHB_CD, "                    // 資産管理事業本部ＣＤ
        +     "SOTI.A_SISNJGBU_CD, "                    // 資産管理事業部ＣＤ
        +     "SOTI.A_SISNJGSH_CD, "                    // 資産管理事業所ＣＤ
        +     "JGSH.A_SISNJGSH_RID, "                   // 資産管理事業所履歴ＩＤ
        +     "?, "                                     // Ｍ系・簡易ＲＥ識別フラグ
        +     "?, "                                     // 警報内容ＣＤ
        +     "?, "                                     // 警報内容名称
        +     "?, "                                     // 警報種別ＣＤ
        +     "?, "                                     // 警報種別名称
        +     "?, "                                     // 地気端子種別ＣＤ
        +     KeihoDtSbtFlgConstants.INIT_INFO + ", "   // 警報日時識別
        +     "?, "                                     // 警報識別ＣＤ
        +     "?, "                                     // 警報識別詳細ＣＤ
        +     "?, "                                     // 対応分類ＣＤ
        +     "?, "                                     // 対応分類名称
        +     "?, "                                     // 停電マスクフラグ
        +     "?, "                                     // 停電待ちフラグ
        +     "?, "                                     // 停電マスク中フラグ
        +     "?, "                                     // 警報マスクフラグ
        +     "?, "                                     // 警報マスク中フラグ
        +     "?, "                                     // Ｂ系マスク中フラグ
        +     SinsetuFlgConstants.FLAG_OFF + ", "       // 新設中試験モードフラグ
        +     "?, "                                     // ＲＥ試験中フラグ
        +     "?, "                                     // 装置試験中フラグ
        +     "?, "                                     // 遠隔試験中フラグ
        +     TushinCFlgConstants.NORMAL + ", "         // 通信異常マスク中フラグ
        +     "?, "                                     // 放電待ちフラグ
        +     "?, "                                     // 放電マスク中フラグ
        +     "?, "                                     // 対応中フラグ
        +     YokukaiSbtCdConstants.NON_SETUP + ", "    // 抑止解除種別ＣＤ
        +     "DECODE(?, 0, SYSDATE, NULL),"            // 確認決定日時
        +     "NULL, "                                  // ユニット数
        +     "?, "                                     // 共有フラグ
        +     "?, "                                     // 配信対象区分
        +     "?, "                                     // 発生警報ＩＤ(警報IDをセット)
        +     "NULL, "                                  // 復旧警報ＩＤ
        +     "NULL, "                                  // 診断グループ識別
        +     "NULL, "                                  // 警報計測値グループＩＤ
        +     "SYSDATE, "                               // レコード更新日時
        +     "'" + FunctionConstants.DATA_REFLECT_ID + "' "  // レコード更新者
        + "FROM "
        +     "E_SITEN       SITEN, "
        +     "E_EIGYO       EIGYO, "
        +     "E_SC          SC, "
        +     "E_KIKIBILL    BILL, "
        +     "E_SISNKAI     SISNA, "
        +     "E_SISNKAI     SISNB, "
        +     "E_XFERUNIT    SOTI, "
        +     "E_SISNJGSH    JGSH "
        + "WHERE "
        +     "SITEN.A_SITEN_CD      = ? "
        + "AND SITEN.A_GENYOU_FLG    = " + GenyouFlgConstants.FLAG_ON + " "
        + "AND EIGYO.A_EIGYO_CD      = ? "
        + "AND EIGYO.A_GENYOU_FLG    = " + GenyouFlgConstants.FLAG_ON + " "
        + "AND SC.A_SC_CD            = ? "
        + "AND SC.A_GENYOU_FLG       = " + GenyouFlgConstants.FLAG_ON + " "
        + "AND BILL.A_BILL_ID        = ? "
        + "AND BILL.A_GENYOU_FLG     = " + GenyouFlgConstants.FLAG_ON + " "
        + "AND SISNA.A_SISNKAI_CD    = BILL.A_SISNKAI_CD "
        + "AND SISNA.A_GENYOU_FLG    = " + GenyouFlgConstants.FLAG_ON + " "
        + "AND SISNB.A_SISNKAI_CD    = SOTI.A_SISNKAI_CD "
        + "AND SISNB.A_GENYOU_FLG    = " + GenyouFlgConstants.FLAG_ON + " "
        + "AND SOTI.A_XFERUNIT_ID    = ? "
        + "AND SOTI.A_GENYOU_FLG     = " + GenyouFlgConstants.FLAG_ON + " "
        + "AND JGSH.A_SISNJGSH_CD    = SOTI.A_SISNJGSH_CD "
        + "AND JGSH.A_GENYOU_FLG     = " + GenyouFlgConstants.FLAG_ON + " "
        + "";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public KeihorInsertSMFCommDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);

    }

    /**
     * <p>[概 要] 実行するSQLを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 生成されたSQL
     */
    protected String createSql(IBusinessObject bo) {
        StringBuffer sb = new StringBuffer();
        sb.append("INSERT ").append(HINT).append("INTO E_KEIHOR ")
          .append("( ")
          .append    ("A_KEIHO_ID, ")
          .append    ("A_HE_HU_FLG, ")
          .append    ("A_KHAFU_DT, ")
          .append    ("A_SITEN_CD, ")
          .append    ("A_SITEN_RID, ")
          .append    ("A_EIGYO_CD, ")
          .append    ("A_EIGYO_RID, ")
          .append    ("A_SC_CD, ")
          .append    ("A_SC_RID, ")
          .append    ("A_BILL_ID, ")
          .append    ("A_BILL_RID, ")
          .append    ("A_BLRANK_CD, ")
          .append    ("A_FLOOR_CD, ")
          .append    ("A_FLOOR_NM, ")
          .append    ("A_SOTI_ID, ")
          .append    ("A_KSOUCHI_RID, ")
          .append    ("A_SISNKAI_BK_RID, ")
          .append    ("A_SISNKAI_SO_CD, ")
          .append    ("A_SISNKAI_SO_RID, ")
          .append    ("A_SISNJGHB_CD, ")
          .append    ("A_SISNJGBU_CD, ")
          .append    ("A_SISNJGSH_CD, ")
          .append    ("A_SISNJGSH_RID, ")
          .append    ("A_MB_FLG, ")
          .append    ("A_KEIHOU_CD, ")
          .append    ("A_KEIHOU_NM, ")
          .append    ("A_KEIHOUSBT_CD, ")
          .append    ("A_KEIHOUSBT_NM, ")
          .append    ("A_TIKITANSISBT_CD, ")
          .append    ("A_KEIHODT_SBT, ")
          .append    ("A_KEIHO_SIBT_CD, ")
          .append    ("A_KEIHO_SIST_CD, ")
          .append    ("A_TAIOUBUNRUI_CD, ")
          .append    ("A_TAIOUBUNRUI_NM, ")
          .append    ("A_TIDENMSK_FLG, ")
          .append    ("A_TIDENMATI_FLG, ")
          .append    ("A_TIDENMSKC_FLG, ")
          .append    ("A_KEIHO_MSK_FLG, ")
          .append    ("A_KEIHO_MSKC_FLG, ")
          .append    ("A_BKEI_FLG, ")
          .append    ("A_SINSETU_FLG, ")
          .append    ("A_RESIKEN_FLG, ")
          .append    ("A_SIKEN_FLG, ")
          .append    ("A_ENSIKEN_FLG, ")
          .append    ("A_TUSHINC_FLG, ")
          .append    ("A_HOUDENMATI_FLG, ")
          .append    ("A_HOUDEN_FLG, ")
          .append    ("A_TAIOCYU_FLG, ")
          .append    ("A_YOKUKAISBT_CD, ")
          .append    ("A_YOKUKAI_MDT, ")
          .append    ("A_UNIT_SU, ")
          .append    ("A_KYOYU_FLG, ")
          .append    ("A_MIKAKU_FLG, ")
          .append    ("A_GEN_ID, ")
          .append    ("A_RECV_ID, ")
          .append    ("A_SHINDAN_G, ")
          .append    ("A_KEISOKU_GID, ")
          .append    ("A_REC_TIMESTAMP, ")
          .append    ("A_REC_UPDATE_ID ")
          .append(") ")
          .append(SELECT);
        return sb.toString();
    }

    /**
     * <p>[概 要] 登録処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo   ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public int insert(DBConnection conn, IBusinessObject bo) throws SQLException {

        connection = conn;

        return super.insert(conn, bo);
    }

    /**
     * <p>[概 要] SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {
        PreparedStatementWrap wrap = new PreparedStatementWrap(ps);
        KeihorBO reqBo = (KeihorBO)bo;

        int index = 0;
        ps.setLong(++index, reqBo.getFukkyuKeihoId());      // 警報ＩＤ
        // (SQLで設定)                                         発生・復旧フラグ
        // (SQLで設定)                                         警報発生・復旧日時
        ps.setLong  (++index, reqBo.getSitenCd());          // ブロック支店ＣＤ
        // (SQLで設定)                                         ブロック支店履歴ＩＤ
        ps.setLong  (++index, reqBo.getEigyoCd());          // 県域支店ＣＤ
        // (SQLで設定)                                         県域支店履歴ＩＤ
        ps.setInt   (++index, reqBo.getScCd());             // サービスセンタＣＤ
        // (SQLで設定)                                         サービスセンタ履歴ＩＤ
        ps.setString(++index, reqBo.getBillId());           // ビルＩＤ
        // (SQLで設定)                                         ビル履歴ＩＤ
        wrap.setIntNull(++index, reqBo.getKeihoBlrankCd()); // ビルランクＣＤ
        wrap.setIntNull(++index, reqBo.getKeihoFloorCd());  // 設置フロアＣＤ
        ps.setString(++index, reqBo.getKeihoFloorNm());     // 設置フロア名称
        ps.setString(++index, reqBo.getSotiId());           // 監視装置ＩＤ
        // (SQLで設定)                                         監視装置履歴ＩＤ
        // (SQLで設定)                                         資産管理会社履歴ＩＤ（ビル）
        // (SQLで設定)                                      // 資産管理会社ＣＤ（装置）
        // (SQLで設定)                                      // 資産管理会社履歴ＩＤ（装置）
        // (SQLで設定)                                      // 資産管理事業本部ＣＤ
        // (SQLで設定)                                      // 資産管理事業部ＣＤ
        // (SQLで設定)                                      // 資産管理事業所ＣＤ
        // (SQLで設定)                                      // 資産管理事業所履歴ＩＤ
        ps.setInt   (++index, reqBo.getMbFlg());            // Ｍ系・簡易ＲＥ識別フラグ
        wrap.setIntNull(++index, reqBo.getKeihouCd());      // 警報内容ＣＤ
        ps.setString(++index, reqBo.getKeihouNm());         // 警報内容名称
        ps.setInt   (++index, reqBo.getKeihousbtCd());      // 警報種別ＣＤ
        ps.setString(++index, reqBo.getKeihousbtNm());      // 警報種別名称
        ps.setInt   (++index, reqBo.getTikitansisbtCd());   // 地気端子種別ＣＤ
        // (SQLで設定)                                         警報日時識別
        ps.setInt   (++index, reqBo.getKeihoSibtCd());      // 警報識別ＣＤ
        wrap.setIntNull(++index, reqBo.getKeihoSistCd());   // 警報識別詳細ＣＤ
        wrap.setIntNull(++index, reqBo.getKeihoTaioubunruiCd());    // 対応分類ＣＤ
        ps.setString(++index, reqBo.getKeihoTaioubunruiNm());       // 対応分類名称
        ps.setInt   (++index, reqBo.getTidenmskFlg());      // 停電マスクフラグ
        ps.setInt   (++index, reqBo.getTidenmatiFlg());     // 停電待ちフラグ
        if (reqBo.getTidenmskcFlg() == TidenMskcFlgConstants.BEFORE_JUDGE) {
            ps.setInt   (++index, TidenMskcFlgConstants.FLG_MASK);
        } else {
            ps.setInt   (++index, reqBo.getTidenmskcFlg());
        }                                                   // 停電マスク中フラグ
        wrap.setIntNull(++index, reqBo.getKeihoMskFlg());   // 警報マスクフラグ
        ps.setInt   (++index, reqBo.getKeihoMskcFlg());     // 警報マスク中フラグ
        wrap.setIntNull(++index, reqBo.getBkeiFlg());       // Ｂ系マスク中フラグ
        // (SQLで設定)                                         新設中試験モードフラグ
        ps.setInt   (++index, reqBo.getEditResikenFlg());   // ＲＥ試験中フラグ
        ps.setInt   (++index, reqBo.getEditSikenFlg());     // 装置試験中フラグ
        ps.setInt   (++index, reqBo.getEnsikenFlg());       // 遠隔試験中フラグ
        // (SQLで設定)                                         通信異常マスク中フラグ
        ps.setInt   (++index, reqBo.getHoudenmatiFlg());    // 放電待ちフラグ
        if (reqBo.getHoudenFlg() == HoudenFlgConstants.BEFORE_JUDGE) {
            ps.setInt   (++index, HoudenFlgConstants.MASK);
        } else {
            ps.setInt   (++index, reqBo.getHoudenFlg());
        }                                                   // 放電マスク中フラグ
        // CW22-0317SI 修正開始
        //boolean chkFlg = SComSupportBasicSearch.chkTaiouId(connection,
        //                                                    reqBo.getSotiId(),
        //                                                    new Timestamp(System.currentTimeMillis()),
        //                                                    reqBo.getBillId(),
        //                                                    reqBo.getKeihousbtCd());
        // 対応基本En存在チェック（対応中フラグ判定）
        boolean chkFlg = SComSupportBasicSearch.chkTaiouId(connection,
                                                            reqBo.getKeihoKeihoId());
        // CW22-0317SI 修正終了

        if (chkFlg) {
            ps.setInt   (++index, TaiocyuFlgConstants.FLG_SUPPORT);
        } else {
            // CWK2-0112MA 修正開始
            ps.setInt   (++index, TaiocyuFlgConstants.FLG_BEFORE);
            //if (reqBo.getKeihoEnsikenFlg() == EnsikenFlgConstants.FLG_TEST) {
            //    ps.setInt   (++index, TaiocyuFlgConstants.FLG_BEFORE);
            //} else if (reqBo.getKeihoTushincFlg() == TushinCFlgConstants.MASK) {
            //    ps.setInt   (++index, TaiocyuFlgConstants.FLG_BEFORE);
            //} else if (reqBo.getAutoTaioFlg() == AutoTaioFlgConstants.SUPPORT_OFF) {
            //    ps.setInt   (++index, TaiocyuFlgConstants.FLG_BEFORE);
            //} else if (reqBo.getKeihoHoudenFlg() == HoudenFlgConstants.BEFORE_JUDGE
            //        || reqBo.getKeihoHoudenFlg() == HoudenFlgConstants.MASK) {
            //    ps.setInt   (++index, TaiocyuFlgConstants.FLG_BEFORE);
            //} else if (reqBo.getKeihoTidenmskcFlg() == TidenMskcFlgConstants.BEFORE_JUDGE
            //        || reqBo.getKeihoTidenmskcFlg() == TidenMskcFlgConstants.FLG_MASK) {
            //    ps.setInt   (++index, TaiocyuFlgConstants.FLG_BEFORE);
            //} else if (reqBo.getKeihoKeihoMskcFlg() == KeihoMskcFlgConstants.MASK) {
            //    ps.setInt   (++index, TaiocyuFlgConstants.FLG_BEFORE);
            //} else if (reqBo.getEditSikenFlg() == SikenFlgConstants.FLAG_ON) {
            //    ps.setInt   (++index, TaiocyuFlgConstants.FLG_BEFORE);
            //} else if (reqBo.getEditResikenFlg() == ReSikenFlgConstants.FLAG_ON) {
            //    ps.setInt   (++index, TaiocyuFlgConstants.FLG_BEFORE);
            //} else {
            //    ps.setInt   (++index, TaiocyuFlgConstants.FLG_SUPPORT);
            //}
            // CWK2-0112MA 修正終了
        }                                                   // 対応中フラグ
        // (SQLで設定)                                         抑止解除種別ＣＤ
        if (reqBo.getEnsikenFlg() == EnsikenFlgConstants.FLG_NON_TEST
                && reqBo.getHoudenFlg() == HoudenFlgConstants.GENERAL
                && reqBo.getTidenmskcFlg() == TidenMskcFlgConstants.FLG_GENERAL
                && reqBo.getKeihoMskcFlg() == KeihoMskcFlgConstants.NOMAL) {
            ps.setInt(++index, 0);
        } else {
            ps.setInt(++index, 1);
        }                                                   // 確認決定日時
        // (SQLで設定)                                         ユニット数
        wrap.setIntNull(++index, reqBo.getKyoyuFlg());      // 共有フラグ
        if (reqBo.getEnsikenFlg() == EnsikenFlgConstants.FLG_TEST
                || reqBo.getHoudenFlg() == HoudenFlgConstants.BEFORE_JUDGE
                || reqBo.getHoudenFlg() == HoudenFlgConstants.MASK
                || reqBo.getTidenmskcFlg() == TidenMskcFlgConstants.BEFORE_JUDGE
                || reqBo.getTidenmskcFlg() == TidenMskcFlgConstants.FLG_MASK
                || reqBo.getKeihoMskcFlg() == KeihoMskcFlgConstants.MASK) {
            ps.setInt   (++index, MikakuFlgConstants.CONFIRMED);
        } else {
            ps.setInt   (++index, reqBo.getMikakuFlg());
        }                                                   // 配信対象区分
        wrap.setLongNull(++index, reqBo.getKeihoKeihoId()); // 発生警報ＩＤ
        // (SQLで設定)                                         復旧警報ＩＤ
        // (SQLで設定)                                         診断グループ識別
        // (SQLで設定)                                         警報計測値グループＩＤ
        // (SQLで設定)                                         レコード更新日時
        // (SQLで設定)                                         レコード更新者

        // WHERE句
        ps.setLong  (++index, reqBo.getSitenCd());          // ブロック支店ID
        ps.setLong  (++index, reqBo.getEigyoCd());          // 県域支店CD
        ps.setLong  (++index, reqBo.getScCd());             // サービスセンタCD
        ps.setString(++index, reqBo.getBillId());           // ビルID
        ps.setString(++index, reqBo.getSotiId());           // 監視装置ID

        return ps;
    }

}

/*
 * $Log: KeihorInsertSMFCommDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */