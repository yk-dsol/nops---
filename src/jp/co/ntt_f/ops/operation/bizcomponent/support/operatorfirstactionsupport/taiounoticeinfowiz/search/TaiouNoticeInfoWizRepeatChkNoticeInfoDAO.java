package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.taiounoticeinfowiz.search;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizResBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] アラーム条件重複チェックDAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6 1.6.0, Raspberry 1.3.7, WebLogic 10.3.5</p>
 * <p>[履 歴] 2008/01/17 v3_2-35 新規</p>
 * <p>[履 歴] 2012/07/24 CWII-1474SIバグ修正</p>
 * <p>Copyright(c) 2008,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/17 平山 剛士 初版
 * @author 2012/07/24 水野 陽一 CWII-1474SI修正
 */
public class TaiouNoticeInfoWizRepeatChkNoticeInfoDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizRepeatChkNoticeInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム条件重複チェックDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP =
        "LEADING(EJ)"
        + " INDEX(EJ E_SYALM_SET_JO_N4)"
        + " INDEX(ET E_SYALM_P)"
        + " USE_NL(ET)";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT
    = DBUtil.createSelHint(HINT_TMP, "TaiouSysalmWizRepeatChkSysalmDAO");

    /**
     * アラーム条件重複を求めるSQL文です。
     */
     private static final String SELECT_SQL =
                    "SELECT "
                    + HINT
                    + " EJ.A_ALM_SET_REC_ID"
                    + " FROM"
                    + " E_SYALM_SET_JO EJ,"
                    + " E_SYALM ET";

     /**
      * <p>[概 要] コンストラクタです。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param userId ユーザID
      */
     public TaiouNoticeInfoWizRepeatChkNoticeInfoDAO(String userId) {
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

        // 対応分類・アラーム作成ウィザード要求BOを使用
        TaiouNoticeInfoWizReqBO paramBO = (TaiouNoticeInfoWizReqBO) bo;
        StringBuffer sb = null;
        sb = new StringBuffer(SELECT_SQL);
        sb.append(" WHERE");
        sb.append(" EJ.A_SISNKAI_BILL_CDW = ?");
        sb.append(" AND EJ.A_SISNKAI_SOT_CDW = ?");
        sb.append(" AND EJ.A_SOTIGN_CDW = ?");
        sb.append(" AND EJ.A_SOTISBT_CDW = ?");
        sb.append(" AND EJ.A_BILL_IDW = ?");
        sb.append(" AND EJ.A_SOTI_IDW = ?");
        sb.append(" AND EJ.A_KEIHOUSBT_CDW = ?");
        sb.append(" AND EJ.A_KEIHOU_CDW = ?");
        sb.append(" AND EJ.A_KEIHO_SIBT_CDW = ?");
        sb.append(" AND EJ.A_KEIHO_SIST_CDW = ?");
        sb.append(" AND EJ.A_TAIOUBUNRUI_CDW = ?");
        sb.append(" AND EJ.A_ALM_ID = ET.A_ALM_ID");
        sb.append(" AND ET.A_ALM_TUCHI_TIME = ?");
        sb.append(" AND ET.A_TUCHI_INTV = ?");
        sb.append(" AND ET.A_TUCHI_KAIJO = ?");
        // 電文中のアラーム設定条件IDがnullでない場合
        if (paramBO.getKeyData().getJokenId() != NullValueConstants.LONG_NULL) {
            sb.append(" AND (EJ.A_ALM_SET_JO_ID > ?");
            sb.append(" OR  EJ.A_ALM_SET_JO_ID < ?)");
        }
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

        // 対応分類・アラーム作成ウィザード要求BOを使用
        TaiouNoticeInfoWizReqBO paramBO = (TaiouNoticeInfoWizReqBO) bo;

        // ビル資産管理会社CD（ウィザード条件設定）
        ps.setInt(1, paramBO.getKeyData().getSisnkaiBillCdw());
        // 装置資産管理会社CD（ウィザード条件設定）
        ps.setInt(2, paramBO.getKeyData().getSisnkaiSotCdw());
        // 装置群CD（ウィザード条件設定）
        ps.setInt(3, paramBO.getKeyData().getSotignCdw());
        // 装置種別群CD（ウィザード条件設定）
        ps.setInt(4, paramBO.getKeyData().getSotisbtCdw());
        // ビルID（ウィザード条件設定）
        ps.setString(5, paramBO.getKeyData().getBillIdw());
        // 監視装置ID（ウィザード条件設定）
        ps.setString(6, paramBO.getKeyData().getSotiIdw());
        // 警報種別CD（ウィザード条件設定）
        ps.setInt(7, paramBO.getKeyData().getKeihousbtCdw());
        // 警報内容CD（ウィザード条件設定）
        ps.setInt(8, paramBO.getKeyData().getKeihouCdw());
        // 警報識別CD（ウィザード条件設定）
        ps.setInt(9, paramBO.getKeyData().getKeihoSibtCdw());
        // 警報識別詳細CD（ウィザード条件設定）
        ps.setInt(10, paramBO.getKeyData().getKeihoSistCdw());
        // 対応分類CD（ウィザード条件設定）
        ps.setInt(11, paramBO.getKeyData().getTaioubunruiCdw());
        // 通知開始時間
        ps.setInt(12, paramBO.getAlmTuchiTime());
        // 繰り返し通知時間
        ps.setInt(13, paramBO.getTuchiIntv());
        // 通知解除条件
        ps.setInt(14, paramBO.getTuchiKaijo());
        // 電文中のアラーム設定条件IDがnullでない場合
        if (paramBO.getKeyData().getJokenId() != NullValueConstants.LONG_NULL) {
            // アラーム設定条件ID
            ps.setLong(15, paramBO.getKeyData().getJokenId());
            // アラーム設定条件ID
            ps.setLong(16, paramBO.getKeyData().getJokenId());
        }
         return ps;
     }

     /**
      * <p>[概 要] SQL実行結果を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[履 歴] 2012/07/24 CWII-1473SIバグ修正。</p>
      * <p>[備 考] 特にありません。</p>
      * @param rs ResultSetオブジェクト
      * @return 検索結果
      * @throws SQLException データベースアクセスエラーが発生した場合
      */
     protected List getResult(ResultSet rs) throws SQLException {

         List list = new ArrayList();

         if (rs != null) {
             ResultSetWrap rsWrap = new ResultSetWrap(rs);
             while (rsWrap.next()) {

                 // 対応分類・アラーム作成ウィザード要求BOを使用
                 TaiouNoticeInfoWizResBO row = new TaiouNoticeInfoWizResBO();

                 // 対応分類条件管理ID
                 // CWII-1474 SI 修正行
                 // row.getResEnData().setRecId(rsWrap.getInt("A_ALM_SET_REC_ID"));
                 row.getResEnData().setRecId(rsWrap.getLong("A_ALM_SET_REC_ID"));

                 // リストにSQL取得結果を結合する
                 list.add(row);
             }
         }
         return list;
     }
}

/*
 * $Log: TaiouNoticeInfoWizRepeatChkNoticeInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
