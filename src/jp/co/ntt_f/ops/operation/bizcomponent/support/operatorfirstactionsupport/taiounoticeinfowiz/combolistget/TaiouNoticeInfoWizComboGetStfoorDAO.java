package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.taiounoticeinfowiz.combolistget;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComFloorComboBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] フロアコンボリスト取得処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/25 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/25 鄭 宰奉 初版
 */
public class TaiouNoticeInfoWizComboGetStfoorDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizComboGetStfoorDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "フロアコンボリスト取得DAO";

    /**
     * ヒント句1です。
     */
    private static final String HINT_TMP1 =
        "LEADING(ES) USE_NL(E_SISNKAI)"
        + " INDEX(ES E_SOTI_N2)"
        + " INDEX(E_SISNKAI E_SISNKAI_N2)";

    /**
     * ヒント句2です。
     */
    private static final String HINT_TMP2 =
        "LEADING(EC) USE_NL(E_SISNKAI)"
        + " INDEX(EC E_CENTER_DIV_N2)"
        + " INDEX(E_SISNKAI E_SISNKAI_N2)";

    /**
    * ヒント句3です。
    */
   private static final String HINT_TMP3 =
       "LEADING(EX) USE_NL(E_SISNKAI)"
       + " INDEX(EX E_XFER_N3)"
       + " INDEX(E_SISNKAI E_SISNKAI_N2)";

   /**
    * ヒント句4です。
    */
   private static final String HINT_TMP4 =
       "LEADING(EU) USE_NL(E_SISNKAI)"
       + " INDEX(EU E_XFERUNIT_N2)"
       + " INDEX(E_SISNKAI E_SISNKAI_N2)";

   /**
    * ヒント句5です。
    */
   private static final String HINT_TMP =
       "LEADING(SF) USE_NL(E_STFOOR)"
       + " INDEX(E_STFOOR_P)";

   /**
    * ヒント句1の作成です。
    */
   private static final String HINT1
   = DBUtil.createSelHint(HINT_TMP1, "TaiouSysalmWizComboGetStfoorDAO");
   /**
    * ヒント句2の作成です。
    */
   private static final String HINT2
   = DBUtil.createSelHint(HINT_TMP2, "TaiouSysalmWizComboGetStfoorDAO");
   /**
    * ヒント句3の作成です。
    */
   private static final String HINT3
   = DBUtil.createSelHint(HINT_TMP3, "TaiouSysalmWizComboGetStfoorDAO");
   /**
    * ヒント句4の作成です。
    */
   private static final String HINT4
   = DBUtil.createSelHint(HINT_TMP4, "TaiouSysalmWizComboGetStfoorDAO");
   /**
    * ヒント句5の作成です。
    */
   private static final String HINT
   = DBUtil.createSelHint(HINT_TMP, "TaiouSysalmWizComboGetStfoorDAO");

   /**
    * 監視装置に紐つくフロアCDを求めるSQL文です。
    */
   private static final String SELECT_SQL1 =
    "SELECT "
    + HINT1
    + " ES.A_FLOOR_CD AS FLOOR_CD"
    + " FROM"
    + " E_SOTI ES,"
    + " E_SISNKAI"
    + " WHERE";
   /**
    * センタ接続装置に紐つくフロアCDを求めるSQL文です。
    */
   private static final String SELECT_SQL2 =
    "SELECT "
    + HINT2
    + " EC.A_FLOOR_CD AS FLOOR_CD"
    + " FROM"
    + " E_CENTER_DIV EC,"
    + " E_SISNKAI"
    + " WHERE";
   /**
    * 情報転送装置に紐つくフロアCDを求めるSQL文です。
    */
   private static final String SELECT_SQL3 =
    "SELECT "
    + HINT3
    + " EX.A_FLOOR_CD AS FLOOR_CD"
    + " FROM"
    + " E_XFER EX,"
    + " E_SISNKAI"
    + " WHERE";
   /**
    * 情報転送装置ユニットに紐つくフロアCDを求めるSQL文です。
    */
   private static final String SELECT_SQL4 =
    "SELECT "
    + HINT4
    + " EU.A_FLOOR_CD AS FLOOR_CD"
    + " FROM"
    + " E_XFERUNIT EU,"
    + " E_SISNKAI"
    + " WHERE";
   /**
    * フロアCDにフロア名称を付加するSQL文です。(SELECT_SQL1～4をUNIONで連結用)
    */
   private static final String SELECT_SQL =
    "SELECT "
    + HINT
    + " E_STFOOR.A_FLOOR_CD,"
    + " E_STFOOR.A_FLOOR_NM"
    + " FROM"
    + " E_STFOOR,";

   /**
    * <p>[概 要] コンストラクタです。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param userId ユーザID
    */
   public TaiouNoticeInfoWizComboGetStfoorDAO(String userId) {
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

       StringBuffer sql1 = null;             // 監視装置に紐つくフロアCD
       StringBuffer sql2 = null;             // センタ接続装置に紐つくフロアCD
       StringBuffer sql3 = null;             // 情報転送装置に紐つくフロアCD
       StringBuffer sql4 = null;             // 情報転送装置ユニットに紐つくフロアCD
       StringBuffer sb = null;               // 最終連結用（UNION）

       sql1 = new StringBuffer(SELECT_SQL1); // 監視装置に紐つくフロアCD
       sql2 = new StringBuffer(SELECT_SQL2); // センタ接続装置に紐つくフロアCD
       sql3 = new StringBuffer(SELECT_SQL3); // 情報転送装置に紐つくフロアCD
       sql4 = new StringBuffer(SELECT_SQL4); // 情報転送装置ユニットに紐つくフロアCD
       sb = new StringBuffer(SELECT_SQL);    // 最終連結用（UNION）

           sql1.append(" ES.A_BILL_ID = ?");
           sql1.append(" AND ES.A_GENYOU_FLG = 1");
           sql2.append(" EC.A_BILL_ID = ?");
           sql2.append(" AND EC.A_GENYOU_FLG = 1");
           sql3.append(" EX.A_BILL_ID = ?");
           sql3.append(" AND EX.A_GENYOU_FLG = 1");
           sql4.append(" EU.A_BILL_ID = ?");
           sql4.append(" AND EU.A_GENYOU_FLG = 1");

           // 資産管理会社の指定がある場合
       if (paramBO.getKeyEnData().getSisnkaiSotCdw()
               != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
           sql1.append(" AND ES.A_SISNKAI_CD = ?");
           sql2.append(" AND EC.A_SISNKAI_CD = ?");
           sql3.append(" AND EX.A_SISNKAI_CD = ?");
           sql4.append(" AND EU.A_SISNKAI_CD = ?");
       }
           sql1.append(" AND ES.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD");
           sql1.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
           sql1.append(" AND E_SISNKAI.A_GYK_FLG = 0");
           sql2.append(" AND EC.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD");
           sql2.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
           sql2.append(" AND E_SISNKAI.A_GYK_FLG = 0");
           sql3.append(" AND EX.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD");
           sql3.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
           sql3.append(" AND E_SISNKAI.A_GYK_FLG = 0");
           sql4.append(" AND EU.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD");
           sql4.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
           sql4.append(" AND E_SISNKAI.A_GYK_FLG = 0");

       // 上記SQLの連結
           sb.append(" (");
           sb.append(sql1);
           sb.append(" UNION ");
           sb.append(sql2);
           sb.append(" UNION ");
           sb.append(sql3);
           sb.append(" UNION ");
           sb.append(sql4);
           sb.append(" ) SF");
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
       if (paramBO.getKeyEnData().getSisnkaiSotCdw()
               != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
           ps.setString(1, paramBO.getBillId());                    // 電文中のビルID
           ps.setInt(2, paramBO.getKeyEnData().getSisnkaiSotCdw()); // 電文中の装置資産管理会社CD
           ps.setString(3, paramBO.getBillId());                    // 電文中のビルID
           ps.setInt(4, paramBO.getKeyEnData().getSisnkaiSotCdw()); // 電文中の装置資産管理会社CD
           ps.setString(5, paramBO.getBillId());                    // 電文中のビルID
           ps.setInt(6, paramBO.getKeyEnData().getSisnkaiSotCdw()); // 電文中の装置資産管理会社CD
           ps.setString(7, paramBO.getBillId());                    // 電文中のビルID
           ps.setInt(8, paramBO.getKeyEnData().getSisnkaiSotCdw()); // 電文中の装置資産管理会社CD
       } else {
           ps.setString(1, paramBO.getBillId());                    // 電文中のビルID
           ps.setString(2, paramBO.getBillId());                    // 電文中のビルID
           ps.setString(3, paramBO.getBillId());                    // 電文中のビルID
           ps.setString(4, paramBO.getBillId());                    // 電文中のビルID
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
               // フロアコンボリストBO
               OpeFstActSptComFloorComboBO row = new OpeFstActSptComFloorComboBO();

               // フロアCD
               row.setFloorCd(rsWrap.getInt("A_FLOOR_CD"));
               // フロア名称
               row.setFloorNm(rsWrap.getString("A_FLOOR_NM"));

               // リストにSQL取得結果を結合する
               list.add(row);
           }
       }
       return list;
   }
}