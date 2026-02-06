package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.taiounoticeinfowiz.combolistget;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComSetubiGokiListBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備・号器一覧リスト取得処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/25 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/11 CW32-0465SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/25 鄭 宰奉 初版
 * @author 2008/04/11 平山 剛士 CW32-0465SI修正
 */
public class TaiouNoticeInfoWizListGetSotiDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizListGetSotiDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備・号器一覧リスト取得処理";

    // ===========================================================================
    /**
     * ヒント句（設置フロア）です。
     */
    private static final String HINT_TMP_STFOOR =
        "LEADING(SF) USE_NL(E_STFOOR)"
        + " INDEX(E_STFOOR_P)";
    /**
     * ヒント句（設置フロア）の作成です。
     */
    private static final String HINT_STFOOR
    = DBUtil.createSelHint(HINT_TMP_STFOOR, "TaiouSysalmWizListGetSotiDAO");
    // ===========================================================================
    /**
     * ヒント句（資産管理会社・ES）です。
     */
    private static final String HINT_TMP_SISNKAI_ES =
        " LEADING(ES) USE_NL(E_SISNKAI)"
        + " INDEX(ES E_SOTI_N2)"
        + " INDEX(E_SISNKAI E_SISNKAI_N2)";
    /**
     * ヒント句（資産管理会社・ES）の作成です。
     */
    private static final String HINT_SISNKAI_ES
    = DBUtil.createSelHint(HINT_TMP_SISNKAI_ES, "TaiouSysalmWizListGetSotiDAO");
    // ===========================================================================
    /**
     * ヒント句（資産管理会社・EX）です。
     */
    private static final String HINT_TMP_SISNKAI_EX =
        "LEADING(EC) USE_NL(E_SISNKAI)"
        + " INDEX(EC E_CENTER_DIV_N2)"
        + " INDEX(E_SISNKAI E_SISNKAI_N2)";
    /**
     * ヒント句（資産管理会社・EX）の作成です。
     */
   private static final String HINT_SISNKAI_EX
   = DBUtil.createSelHint(HINT_TMP_SISNKAI_EX, "TaiouSysalmWizListGetSotiDAO");
    // ===========================================================================
    /**
     * ヒント句（監視装置・EX）です。
     */
    private static final String HINT_TMP_SOTI_EX =
        "LEADING(EX) USE_NL(E_SISNKAI E_SOTI)"
        + " INDEX(E_SOTI E_SOTI_N1)"
        + " INDEX(EX E_XFER_N3)"
        + " INDEX(E_SISNKAI E_SISNKAI_N2)";
    /**
     * ヒント句（監視装置・EX）の作成です。
     */
   private static final String HINT_SOTI_EX
   = DBUtil.createSelHint(HINT_TMP_SOTI_EX, "TaiouSysalmWizListGetSotiDAO");
    // ===========================================================================
    /**
     * ヒント句（資産管理会社・EU）です。
     */
    private static final String HINT_TMP_SISNKAI_EU =
        "LEADING(EU) USE_NL(E_SISNKAI)"
        + " INDEX(EU E_XFERUNIT_N2)"
        + " INDEX(E_SISNKAI E_SISNKAI_N2)";
    /**
     * ヒント句（資産管理会社・EU）の作成です。
     */
   private static final String HINT_SISNKAI_EU
   = DBUtil.createSelHint(HINT_TMP_SISNKAI_EU, "TaiouSysalmWizListGetSotiDAO");
    // ===========================================================================
    /**
     * ヒント句（監視装置・EU）です。
     */
    private static final String HINT_TMP_SOTI_EU =
        "LEADING(EU) USE_NL(E_SISNKAI E_SOTI)"
        + " INDEX(E_SOTI E_SOTI_N1)"
        + " INDEX(EU E_XFERUNIT_N2)"
        + " INDEX(E_SISNKAI E_SISNKAI_N2)";
    /**
     * ヒント句（監視装置・EU）の作成です。
     */
   private static final String HINT_SOTI_EU
   = DBUtil.createSelHint(HINT_TMP_SOTI_EU, "TaiouSysalmWizListGetSotiDAO");
    // ===========================================================================

   /**
    * <p>[概 要] コンストラクタです。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param userId ユーザID
    */
   public TaiouNoticeInfoWizListGetSotiDAO(String userId) {
       super(FUNCTION_NAME, userId);
   }

   /**
    * <p>[概 要] SQLを作成します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param bo ビジネスオブジェクト
    * @return SQL文
    */
   protected String createSql(IBusinessObject bo) {

       // リクエストBOを使用
       OpeFstActSptComComboListGetReqBO paramBO = (OpeFstActSptComComboListGetReqBO) bo;

       StringBuffer sb = null;                         // SQL連結用
       sb = new StringBuffer();

       sb.append(" SELECT ");
       sb.append(HINT_STFOOR);
       sb.append(" SF.SOTI_ID_CD,");
       sb.append(" SF.FLOOR_CD,");
       sb.append(" SF.SOTI_NM1,");
       sb.append(" SF.SOTI_NM2,");
       sb.append(" SF.GOKI,");
       sb.append(" SF.KIKI_CD,");
       sb.append(" SF.SOTIGN_CD,");
       sb.append(" SF.SOTISBT_CD,");
       sb.append(" E_STFOOR.A_FLOOR_NM");
       sb.append(" FROM");
       sb.append(" E_STFOOR,");
       sb.append(" (SELECT ");
       sb.append(HINT_SISNKAI_ES);
       sb.append(" ES.A_SOTI_ID AS SOTI_ID_CD,");
       sb.append(" ES.A_FLOOR_CD AS FLOOR_CD,");
       sb.append(" ES.A_SOT_NM1 AS SOTI_NM1,");
       sb.append(" ES.A_SOT_NM2 AS SOTI_NM2,");
       sb.append(" ES.A_GOKI AS GOKI,");
       sb.append(" ES.A_KIKI_CD AS KIKI_CD,");
       sb.append(" ES.A_SOTIGN_CD AS SOTIGN_CD,");
       sb.append(" ES.A_SOTISBT_CD AS SOTISBT_CD");
       sb.append(" FROM");
       sb.append(" E_SOTI ES,");
       sb.append(" E_SISNKAI");
       sb.append(" WHERE");
       sb.append(" ES.A_BILL_ID = ?");
       sb.append(" AND ES.A_GENYOU_FLG = 1");
       if (paramBO.getKeyEnData().getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
           sb.append(" AND ES.A_SISNKAI_CD = ?");      // 資産管理会社の指定がある場合のみ
       }
       sb.append(" AND ES.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD");
       sb.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
       sb.append(" AND E_SISNKAI.A_GYK_FLG = 0");
       sb.append(" UNION");
       sb.append(" SELECT");
       sb.append(HINT_SISNKAI_EX);
       sb.append(" EX.A_XFER_ID AS SOTI_ID_CD,");
       sb.append(" EX.A_FLOOR_CD AS FLOOR_CD,");
       sb.append(" EX.A_XFER_CNM AS SOTI_NM1,");
       sb.append(" EX.A_XFER_KNM AS SOTI_NM2,");
       sb.append(" EX.A_GOKI AS GOKI,");
       sb.append(" EX.A_KIKI_CD AS KIKI_CD,");
       sb.append(" TRUNC(EX.A_KIKI_CD/100000000) AS SOTIGN_CD,");
       sb.append(" TRUNC(MOD(EX.A_KIKI_CD,100000000)/100000) AS SOTISBT_CD");
       sb.append(" FROM");
       sb.append(" E_XFER EX,");
       sb.append(" E_SISNKAI");
       sb.append(" WHERE");
       sb.append(" EX.A_BILL_ID = ?");
       sb.append(" AND EX.A_GENYOU_FLG = 1");
       if (paramBO.getKeyEnData().getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
           sb.append(" AND EX.A_SISNKAI_CD = ?");      // 資産管理会社の指定がある場合のみ
       }
       sb.append(" AND EX.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD");
       sb.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
       sb.append(" AND E_SISNKAI.A_GYK_FLG = 0");
       sb.append(" MINUS");
       sb.append(" SELECT");
       sb.append(HINT_SOTI_EX);
       sb.append(" EX.A_XFER_ID AS SOTI_ID_CD,");
       sb.append(" EX.A_FLOOR_CD AS FLOOR_CD,");
       sb.append(" EX.A_XFER_CNM AS SOTI_NM1,");
       sb.append(" EX.A_XFER_KNM AS SOTI_NM2,");
       sb.append(" EX.A_GOKI AS GOKI,");
       sb.append(" EX.A_KIKI_CD AS KIKI_CD,");
       sb.append(" TRUNC(EX.A_KIKI_CD/100000000) AS SOTIGN_CD,");
       sb.append(" TRUNC(MOD(EX.A_KIKI_CD,100000000)/100000) AS SOTISBT_CD");
       sb.append(" FROM");
       sb.append(" E_XFER EX,");
       sb.append(" E_SISNKAI,");
       sb.append(" E_SOTI");
       sb.append(" WHERE");
       sb.append(" EX.A_BILL_ID = ?");
       sb.append(" AND EX.A_GENYOU_FLG = 1");
       if (paramBO.getKeyEnData().getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
           sb.append(" AND EX.A_SISNKAI_CD = ?");      // 資産管理会社の指定がある場合のみ
       }
       sb.append(" AND EX.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD");
       sb.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
       sb.append(" AND E_SISNKAI.A_GYK_FLG = 0");
       sb.append(" AND EX.A_XFER_ID = E_SOTI.A_SOTI_ID");
       sb.append(" AND E_SOTI.A_GENYOU_FLG = 1");
       sb.append(" UNION");
       sb.append(" SELECT");
       sb.append(HINT_SISNKAI_EU);
       sb.append(" EU.A_XFERUNIT_ID AS SOTI_ID_CD,");
       sb.append(" EU.A_FLOOR_CD AS FLOOR_CD,");
       sb.append(" EU.A_XFERUNIT_CNM AS SOTI_NM1,");
       sb.append(" EU.A_XFERUNIT_KNM AS SOTI_NM2,");
       sb.append(" EU.A_GOKI AS GOKI,");
       sb.append(" EU.A_KIKI_CD AS KIKI_CD,");
       sb.append(" TRUNC(EU.A_KIKI_CD/100000000) AS SOTIGN_CD,");
       sb.append(" TRUNC(MOD(EU.A_KIKI_CD,100000000)/100000) AS SOTISBT_CD");
       sb.append(" FROM");
       sb.append(" E_XFERUNIT EU,");
       sb.append(" E_SISNKAI");
       sb.append(" WHERE");
       sb.append(" EU.A_BILL_ID = ?");
       sb.append(" AND EU.A_GENYOU_FLG = 1");
       if (paramBO.getKeyEnData().getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
           sb.append(" AND EU.A_SISNKAI_CD = ?");      // 資産管理会社の指定がある場合のみ
       }
       sb.append(" AND EU.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD");
       sb.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
       sb.append(" AND E_SISNKAI.A_GYK_FLG = 0");
       sb.append(" MINUS");
       sb.append(" SELECT");
       sb.append(HINT_SOTI_EU);
       sb.append(" EU.A_XFERUNIT_ID AS SOTI_ID_CD,");
       sb.append(" EU.A_FLOOR_CD AS FLOOR_CD,");
       sb.append(" EU.A_XFERUNIT_CNM AS SOTI_NM1,");
       sb.append(" EU.A_XFERUNIT_KNM AS SOTI_NM2,");
       sb.append(" EU.A_GOKI AS GOKI,");
       sb.append(" EU.A_KIKI_CD AS KIKI_CD,");
       sb.append(" TRUNC(EU.A_KIKI_CD/100000000) AS SOTIGN_CD,");
       sb.append(" TRUNC(MOD(EU.A_KIKI_CD,100000000)/100000) AS SOTISBT_CD");
       sb.append(" FROM");
       sb.append(" E_XFERUNIT EU,");
       sb.append(" E_SISNKAI,");
       sb.append(" E_SOTI");
       sb.append(" WHERE");
       sb.append(" EU.A_BILL_ID = ?");
       sb.append(" AND EU.A_GENYOU_FLG = 1");
       if (paramBO.getKeyEnData().getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
           sb.append(" AND EU.A_SISNKAI_CD = ?");      // 資産管理会社の指定がある場合のみ
       }
       sb.append(" AND EU.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD");
       sb.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
       sb.append(" AND E_SISNKAI.A_GYK_FLG = 0");
       sb.append(" AND EU.A_XFER_ID = E_SOTI.A_SOTI_ID");
       sb.append(" AND E_SOTI.A_GENYOU_FLG = 1");
       sb.append(" ORDER BY KIKI_CD, SOTI_NM2, GOKI ) SF");
       sb.append(" WHERE");
       sb.append(" E_STFOOR.A_FLOOR_CD = SF.FLOOR_CD");
       return sb.toString();
   }

   /**
    * <p>[概 要] SQLのパラメータを設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param ps PreparedStatementオブジェクト
    * @param bo ビジネスオブジェクト
    * @return PreparedStatementオブジェクト
    * @throws SQLException データベースアクセスエラーが発生した場合
    */
   protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
   throws SQLException {
       // コンボ・一覧リスト取得要求BOを使用
       OpeFstActSptComComboListGetReqBO paramBO = (OpeFstActSptComComboListGetReqBO) bo;

       // 資産管理会社の指定がある場合
       if (paramBO.getKeyEnData().getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
           ps.setString(1, paramBO.getBillId());                     // 電文中のビルID
           ps.setInt(2, paramBO.getKeyEnData().getSisnkaiSotCdw());  // 電文中の資産管理会社CD
           ps.setString(3, paramBO.getBillId());                     // 電文中のビルID
           ps.setInt(4, paramBO.getKeyEnData().getSisnkaiSotCdw());  // 電文中の資産管理会社CD
           ps.setString(5, paramBO.getBillId());                     // 電文中のビルID
           ps.setInt(6, paramBO.getKeyEnData().getSisnkaiSotCdw());  // 電文中の資産管理会社CD
           ps.setString(7, paramBO.getBillId());                     // 電文中のビルID
           ps.setInt(8, paramBO.getKeyEnData().getSisnkaiSotCdw());  // 電文中の資産管理会社CD
           ps.setString(9, paramBO.getBillId());                     // 電文中のビルID
           ps.setInt(10, paramBO.getKeyEnData().getSisnkaiSotCdw()); // 電文中の資産管理会社CD
       } else {
           ps.setString(1, paramBO.getBillId());                     // 電文中のビルID
           ps.setString(2, paramBO.getBillId());                     // 電文中のビルID
           ps.setString(3, paramBO.getBillId());                     // 電文中のビルID
           ps.setString(4, paramBO.getBillId());                     // 電文中のビルID
           ps.setString(5, paramBO.getBillId());                     // 電文中のビルID
       }
       return ps;
   }

   /**
    * <p>[概 要] SQL実行結果を取得します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param rs ResultSetオブジェクト
    * @return 検索結果
    * @throws SQLException データベースアクセスエラーが発生した場合
    */
   protected List getResult(ResultSet rs) throws SQLException {

       // 返却用リストを定義
       List list = new ArrayList();

       if (rs != null) {
           ResultSetWrap rsWrap = new ResultSetWrap(rs);
           while (rsWrap.next()) {
               // 設備・号器一覧リストBO
               OpeFstActSptComSetubiGokiListBO row = new OpeFstActSptComSetubiGokiListBO();

               // 装置ID
               row.setSotiID(rsWrap.getString("SOTI_ID_CD"));
               // 設置フロアCD
               row.setFloorCd(rsWrap.getInt("FLOOR_CD"));
               // 監視装置名称（共有＋個別）
               // CW32-0465 SI修正開始
               // row.setSotNm(rsWrap.getString("SOTI_NM1")
               //    + PaddingCharConstants.PADDING_CHAR + rsWrap.getString("SOTI_NM2"));
               // 装置名称（個別）の編集→NULLの場合、空文字に変換する
               String sotiKobetu = rsWrap.getString("SOTI_NM2");
               if (sotiKobetu == null || sotiKobetu.length() == 0) {
                   row.setSotNm(rsWrap.getString("SOTI_NM1"));
               } else {
                   row.setSotNm(rsWrap.getString("SOTI_NM1") + PaddingCharConstants.PADDING_CHAR + sotiKobetu);
               }
               // CW32-0465 SI修正終了
               // 号器
               row.setGoki(rsWrap.getInt("GOKI"));
               // 装置群CD
               row.setSotignCd(rsWrap.getInt("SOTIGN_CD"));
               // 装置種別群CD
               row.setSotisbtCd(rsWrap.getInt("SOTISBT_CD"));
               // 設置フロア名称
               row.setFloorNm(rsWrap.getString("A_FLOOR_NM"));
               /**
                * 設備・号器（絞込み用）の編集
                */
               // 装置名称（共有＋個別）から、半角・全角スペースを削除する
               String filterSetubiGoki = StringUtil.toEmptyString(row.getSotNm());
               // 半角スペースを削除
               filterSetubiGoki = filterSetubiGoki.replaceAll(PaddingCharConstants.PADDING_CHAR, "");
               // 全角スペースを削除
               filterSetubiGoki = filterSetubiGoki.replaceAll(PaddingCharConstants.DOUBLE_PADDING_CHAR, "");
               //アルファベット小文字を大文字に、英数字半角を全角に変換
               filterSetubiGoki = StringUtil.toFullWidthChar(filterSetubiGoki);
               // ビル一覧リストBOのビル名称（絞込み用）に編集結果を設定する
               row.setFilterSetubiGoki(filterSetubiGoki);

               // 設備・号器（表示用）の編集
               // 監視装置名称（共有）MAX30 ＋ " " + 監視装置名称（個別）MAX30 ＋ " " + 号器 4（66Byte固定）
               String dispSetubi = row.getSotNm();
               dispSetubi = StringUtil.rightPadding(dispSetubi, PaddingCharConstants.PADDING_CHAR, 62);

               int goki = row.getGoki();
               String dispGoki = null;
               if (goki < 10) {
                   dispGoki = "   " + String.valueOf(goki);
               } else if (goki < 100) {
                   dispGoki = PaddingCharConstants.DOUBLE_PADDING_CHAR + String.valueOf(goki);
               } else if (goki < 1000) {
                   dispGoki = PaddingCharConstants.PADDING_CHAR + String.valueOf(goki);
               } else {
                   dispGoki = String.valueOf(goki);
               }
               row.setDispSetubiGoki(dispSetubi + dispGoki);

               // リストにSQL取得結果を結合する
               list.add(row);
           }
       }
       return list;
   }
}
