package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhldwiz.update;


import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
// CW32-0416 SI追加開始
import jp.co.ntt_f.ops.common.constants.KanninStsCdConstants;
// CW32-0416 SI追加終了
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizReqBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易しきい値変更DAOです。</p>
 * <p>[詳 細] BC呼出し。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/04 CW32-0416SI 修正
 *            2008/05/07 CW32-0496 SIバグ修正。</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 平山 剛士 初版
 * @author 2008/04/04 平山 剛士 CW32-0416SI修正
 * @author 2008/05/07 山田 直樹 CW32-0496 SIバグ修正
 */

public class KanniThrhldWizUpdateDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易しきい値変更DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP = "INDEX(E_KANNI_THRHLD E_KANNI_THRHLD_P) ";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT
    = DBUtil.createSelHint(HINT_TMP, "KanniThrhldWizUpdateDAO");

    /**
     * 簡易しきい値追加用のSQL文です。
     */
    private static final String SELECT_SQL =
        "UPDATE "                         // UPDATE
        + HINT                            // ヒント句
        + "  E_KANNI_THRHLD"              // 簡易しきい値
        + " SET "                         // SET
        + "  A_KANNI_SHIKII_NM = ?,"      // 簡易しきい値名称
        + "  A_RENRAKU_NM = ?,"           // 連絡先
        + "  A_TUCHI_NM = ?,"             // 通知内容
        + "  A_END_YTI_TIME = ?,"         // 終了予定日時
        + "  A_TERM_TUCHI = ?,"           // 通知端末種別CD
        + "  A_KANNI_KUBUN = ?,"          // 簡易しきい値指定区分
        + "  A_KANNI_UP_VALUE = ?,"       // 簡易しきい値上限値
        + "  A_KANNI_DOWN_VALUE = ?,"     // 簡易しきい値下限値
        // CW32-0416 SI修正開始
        + "  A_KANNIN_UP_KEIZOKU = ?,"    // 上限逸脱継続時間
        + "  A_KANNIN_DOWN_KEIZOKU = ?,"; // 下限逸脱継続時間
        // CW32-0416 SI修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public KanniThrhldWizUpdateDAO(String userId) {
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

        // 簡易しきい値ウィザードの起動情報BOを使用
        KanniThrhldWizReqBO paramBO = (KanniThrhldWizReqBO) bo;
        StringBuffer sb = null;
        sb = new StringBuffer(SELECT_SQL);

        // CW32-0416 SI修正開始
//        // 電文中の簡易しきい値ステータスコードが0、1、3、4の場合
//        if (paramBO.getKeyEnData().getKanninStsCd() == 0
//                || paramBO.getKeyEnData().getKanninStsCd() == 1
//                || paramBO.getKeyEnData().getKanninStsCd() == 3
//                || paramBO.getKeyEnData().getKanninStsCd() == 4) {
//            sb.append("  A_KANNIN_UP_KEIZOKU = ?,");          // 上限逸脱継続時間
//            sb.append("  A_KANNIN_DOWN_KEIZOKU = ?,");        // 下限逸脱継続時間
//        // 電文中の簡易しきい値ステータスコードが0、1、3、4以外の場合
//        } else {
//            sb.append("  A_KANNIN_UP_TIME = null,");          // 上限逸脱開始日時
//            sb.append("  A_KANNIN_DOWN_TIME = null,");        // 下限逸脱開始日時
//            sb.append("  A_KANNI_ITSUDATSU_VALUE = null,");   // 簡易しきい値逸脱値
//            sb.append("  A_ITSUDATSU_FLG = 0,");              // 逸脱フラグ
//            sb.append("  A_KANNIN_STS_CD = 0,");              // 簡易しきい値ステータスコード
//        }
//        // 共通で使用する項目追加
//        sb.append("  A_REC_TIMESTAMP = sysdate,");            // レコード更新日時
//        sb.append("  A_REC_UPDATE_ID = ?");                   // レコード更新者
//        sb.append(" WHERE");                                  // WHERE
//        sb.append("  A_KANNI_SHIKII_ID = ?");                 // 電文中の簡易しきい値管理ID

        // -------------------------------------------------------------------------
        // 電文中の簡易しきい値ステータスコードによって、更新する項目を決定する。
        // -------------------------------------------------------------------------
        // 簡易しきい値ステータスCDが、「0、1、3、4」以外の場合のみ更新する
        // 0：正常
        // 1：逸脱済み
        // 3：終了済み
        // 4：終了通知済み（アラーム確認待ち）
        if (paramBO.getKeyEnData().getKanninStsCd() != KanninStsCdConstants.NORMAL
                // CW32-0496 SI追加行
                && paramBO.getKeyEnData().getKanninStsCd() != KanninStsCdConstants.DEVIATED
                && paramBO.getKeyEnData().getKanninStsCd() != KanninStsCdConstants.END
                && paramBO.getKeyEnData().getKanninStsCd() != KanninStsCdConstants.END_NOTICE_ALARM_CONFIRM) {
            sb.append("  A_KANNIN_UP_TIME = null,");          // 上限逸脱開始日時
            sb.append("  A_KANNIN_DOWN_TIME = null,");        // 下限逸脱開始日時
            sb.append("  A_KANNI_ITSUDATSU_VALUE = null,");   // 簡易しきい値逸脱値
            sb.append("  A_ITSUDATSU_FLG = 0,");              // 逸脱フラグ
        }
        // CW32-0496 SI変更開始
        //sb.append("  A_KANNIN_STS_CD = 0,");                  // 簡易しきい値ステータスコード
        // 簡易しきい値ステータスCDが0(正常)、または1（逸脱済み）以外の場合のみ簡易しきい値ステータスコードを更新する
        if (paramBO.getKeyEnData().getKanninStsCd() != KanninStsCdConstants.NORMAL
                && paramBO.getKeyEnData().getKanninStsCd() != KanninStsCdConstants.DEVIATED) {
            sb.append("  A_KANNIN_STS_CD = 0,");                  // 簡易しきい値ステータスコード
        }
        // CW32-0496 SI変更終了
        sb.append("  A_REC_TIMESTAMP = sysdate,");            // レコード更新日時
        sb.append("  A_REC_UPDATE_ID = ?");                   // レコード更新者
        sb.append(" WHERE");                                  // WHERE
        sb.append("  A_KANNI_SHIKII_ID = ?");                 // 電文中の簡易しきい値管理ID
        // CW32-0416 SI修正終了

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

        // 簡易しきい値ウィザードの起動情報BOを使用
        KanniThrhldWizReqBO paramBO = (KanniThrhldWizReqBO) bo;

        // バインドパラメータのカウント用
        int paramIndex = 1;

        // 電文中の簡易しきい値名称
        ps.setString(paramIndex, paramBO.getKeyEnData().getKanniShikiiNm());
        paramIndex++;
        // 電文中の連絡先
        ps.setString(paramIndex, paramBO.getKeyEnData().getRenrakuNm());
        paramIndex++;
        // 電文中の通知内容
        ps.setString(paramIndex, paramBO.getKeyEnData().getTuchiNm());
        paramIndex++;
        // 電文中の終了予定日時
        ps.setTimestamp(paramIndex, paramBO.getKeyEnData().getEndYtiTime());
        paramIndex++;
        // 電文中の通知端末種別CD
        ps.setInt(paramIndex, paramBO.getKeyEnData().getTermTuchi());
        paramIndex++;
        // 電文中の簡易しきい値指定区分
        ps.setInt(paramIndex, paramBO.getKeyEnData().getKanniKubun());
        paramIndex++;
        // 電文中の簡易しきい値上限値
        ps.setBigDecimal(paramIndex, paramBO.getKeyEnData().getKanniUpValue());
        paramIndex++;
        // 電文中の簡易しきい値下限値
        ps.setBigDecimal(paramIndex, paramBO.getKeyEnData().getKanniDownValue());
        paramIndex++;

        //CW32-0416 SI修正開始
//        // 電文中の簡易しきい値ステータスコードが0、1、3、4の場合
//        if (paramBO.getKeyEnData().getKanninStsCd() == 0
//                || paramBO.getKeyEnData().getKanninStsCd() == 1
//                || paramBO.getKeyEnData().getKanninStsCd() == 3
//                || paramBO.getKeyEnData().getKanninStsCd() == 4) {
//            // 電文中の上限逸脱継続時間
//            ps.setInt(paramIndex, paramBO.getKeyEnData().getKanniUpKeizoku());
//            paramIndex++;
//            // 電文中の下限逸脱継続時間
//            ps.setInt(paramIndex, paramBO.getKeyEnData().getKanninDownKeizoku());
//            paramIndex++;
//        }
        // 電文中の上限逸脱継続時間
        ps.setInt(paramIndex, paramBO.getKeyEnData().getKanniUpKeizoku());
        paramIndex++;
        // 電文中の下限逸脱継続時間
        ps.setInt(paramIndex, paramBO.getKeyEnData().getKanninDownKeizoku());
        paramIndex++;
        // CW32-0416 SI修正終了

        // 電文中のユーザID
        ps.setString(paramIndex, paramBO.getUserId());
        paramIndex++;
        // 電文中の簡易しきい値管理ID
        ps.setLong(paramIndex, paramBO.getKeyEnData().getKanniShikiiId());
        paramIndex++;

        return ps;
    }
}

/*
 * $Log: KanniThrhldWizUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
