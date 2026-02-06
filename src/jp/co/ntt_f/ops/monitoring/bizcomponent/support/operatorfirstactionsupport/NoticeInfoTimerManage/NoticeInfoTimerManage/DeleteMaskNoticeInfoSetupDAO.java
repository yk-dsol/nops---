package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoTimerManage.NoticeInfoTimerManage;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskPosFlgConstants;
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;

/**
 * <p>[概 要] マスク中のアラーム対象警報を削除します。</p>
 * <p>[詳 細] マスク中で復旧状態のアラーム対象警報を削除します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/14 v3_2-35 新規
 *            2008/02/15 STEP3-2 仕様変更対応
 *            2008/04/05 CW32-0438 SIバグ修正。</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/14 山田 直樹 初版
 * @author 2008/02/15 山田 直樹 STEP3-2仕様変更対応
 * @author 2008/04/05 山田 直樹 CW32-0438 SIバグ修正
 */
public final class DeleteMaskNoticeInfoSetupDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DeleteMaskNoticeInfoSetupDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "マスク中アラーム対象警報削除処理";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "DeleteMaskNoticeInfoSetupDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("INDEX(TAISYO E_ALM_TAISYO_MGT_N1) ", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT2 =
        DBUtil.createSelHint("LEADING(TAISYO) INDEX(TAISYO E_ALM_TAISYO_MGT_N1) "
                + " INDEX(KEIHOR1 E_KEIHOR_P) INDEX(KEIHOR2 E_KEIHOR_P) USE_NL(KEIHOR1 KEIHOR2) ", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT3 =
        DBUtil.createSelHint("LEADING(TAISYO) INDEX(TAISYO E_ALM_TAISYO_MGT_N1) "
                + " INDEX(KEIHO E_KEIHO_P) USE_NL(KEIHO) ", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT4 =
        DBUtil.createSelHint("LEADING(TAISYO) INDEX(TAISYO E_ALM_TAISYO_MGT_N1) "
                + " INDEX(KEIHOR E_KEIHOR_P) USE_NL(KEIHOR) ", CLASS_NAME);

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DeleteMaskNoticeInfoSetupDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public DeleteMaskNoticeInfoSetupDAO(String newUserId) {
         super(FUNCTION_NAME, newUserId);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        InputNoticeInfoBO inputBO = (InputNoticeInfoBO)bo;

        String hint = "";

        // 処理対象区分がアラームタイマタイムアウト警報の場合
        if (inputBO.getProcKbnFlg() == InputNoticeInfoBO.TIMEOUT_NOTICE_INFO) {
            hint = HINT4;
        // 処理対象区分が配信先アラームまとめ警報の場合
        } else {
            hint = HINT;
        }

        StringBuffer sb = new StringBuffer();

        sb.append("DELETE ");
        sb.append(HINT);

        sb.append("FROM ");
        sb.append(" E_ALM_TAISYO_MGT TAISYO ");

        sb.append("WHERE ");
        sb.append(" TAISYO.A_KEIHO_ID IN ");

        sb.append(" (SELECT ");
        sb.append(hint + " ");
        sb.append("   TAISYO.A_KEIHO_ID ");
        sb.append("  FROM ");
        sb.append("   E_ALM_TAISYO_MGT TAISYO ");
        // 処理対象区分がアラームタイマタイムアウト警報の場合
        if (inputBO.getProcKbnFlg() == InputNoticeInfoBO.TIMEOUT_NOTICE_INFO) {
            sb.append("    ,E_KEIHOR KEIHOR ");
            sb.append("   WHERE ");
            sb.append("    TAISYO.A_ALM_ID = ? AND ");
            // CW32-0438 SI修正開始
            //sb.append("    TAISYO.A_ALM_THCHI_TIME  <  TO_DATE(? , '"
            //        + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            sb.append("    TAISYO.A_ALM_THCHI_TIME  <=  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            // CW32-0438 SI修正終了
            sb.append("    KEIHOR.A_KEIHO_ID = TAISYO.A_KEIHO_ID ");
        // 処理対象区分が配信先アラームまとめ警報の場合
        } else {
            sb.append("   WHERE ");
            sb.append("    TAISYO.A_ALM_ID = ? AND ");
            sb.append("    TAISYO.A_ENT_TIME  <  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            sb.append("    TAISYO.A_BILL_ID = ? ");
        }

        // マスク中でないアラーム対象警報を除外
        sb.append("MINUS ");

        sb.append(" SELECT ");
        sb.append(HINT2 + " ");
        sb.append("  TAISYO.A_KEIHO_ID ");
        sb.append(" FROM ");
        sb.append("  E_ALM_TAISYO_MGT TAISYO, ");
        sb.append("  E_KEIHOR KEIHOR1, ");
        sb.append("  E_KEIHOR KEIHOR2 ");
        sb.append(" WHERE ");
        sb.append("  TAISYO.A_ALM_ID = ? AND ");
        // 処理対象区分がアラームタイマタイムアウト警報の場合
        if (inputBO.getProcKbnFlg() == InputNoticeInfoBO.TIMEOUT_NOTICE_INFO) {
            // CW32-0438 SI修正開始
            //sb.append(" TAISYO.A_ALM_THCHI_TIME  <  TO_DATE(? , '"
            //        + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            sb.append(" TAISYO.A_ALM_THCHI_TIME  <=  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            // CW32-0438 SI修正終了
        // 処理対象区分が配信先アラームまとめ警報の場合
        } else {
            sb.append(" TAISYO.A_ENT_TIME  <  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            sb.append(" TAISYO.A_BILL_ID = ? AND ");
        }
        sb.append("  KEIHOR1.A_KEIHO_ID = TAISYO.A_KEIHO_ID AND ");
        sb.append("  KEIHOR2.A_KEIHO_ID = KEIHOR1.A_RECV_ID AND ");
        sb.append("  KEIHOR2.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " AND ");
        sb.append("  KEIHOR2.A_TIDENMSKC_FLG = " + KeihoMskPosFlgConstants.FLG_NOT_MSK + " AND ");
        sb.append("  KEIHOR2.A_HOUDEN_FLG = " + KeihoMskPosFlgConstants.FLG_NOT_MSK + " AND ");
        // STEP3-2仕様変更対応 変更開始(Mantis0000387)
        //sb.append("  KEIHOR2.A_ENSIKEN_FLG = " + EnsikenFlgConstants.FLG_NON_TEST + " ");
        sb.append("  KEIHOR2.A_ENSIKEN_FLG = " + EnsikenFlgConstants.FLG_NON_TEST + " AND ");
        sb.append("  KEIHOR2.A_KEIHO_MSKC_FLG = " + KeihoMskPosFlgConstants.FLG_NOT_MSK + " ");
        // STEP3-2仕様変更対応 変更終了(Mantis0000387)

        // マスク中で発生状態のアラーム対象警報を除外
        sb.append("MINUS ");

        sb.append("SELECT ");
        sb.append(HINT3 + " ");
        sb.append("  TAISYO.A_KEIHO_ID ");
        sb.append(" FROM ");
        sb.append("  E_ALM_TAISYO_MGT TAISYO, ");
        sb.append("  E_KEIHO KEIHO ");
        sb.append(" WHERE ");
        sb.append("  TAISYO.A_ALM_ID = ? AND ");
        // 処理対象区分がアラームタイマタイムアウト警報の場合
        if (inputBO.getProcKbnFlg() == InputNoticeInfoBO.TIMEOUT_NOTICE_INFO) {
            // CW32-0438 SI修正開始
            //sb.append(" TAISYO.A_ALM_THCHI_TIME  <  TO_DATE(? , '"
            //        + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            sb.append(" TAISYO.A_ALM_THCHI_TIME  <=  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            // CW32-0438 SI修正終了
        // 処理対象区分が配信先アラームまとめ警報の場合
        } else {
            sb.append(" TAISYO.A_ENT_TIME  <  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            sb.append(" TAISYO.A_BILL_ID = ? AND ");
        }
        sb.append(" KEIHO.A_KEIHO_ID = TAISYO.A_KEIHO_ID ");
        sb.append("  )");

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

        InputNoticeInfoBO param = (InputNoticeInfoBO)ibo;

        int index = 1;
        //処理対象区分がアラームタイマタイムアウト警報の場合
        if (param.getProcKbnFlg() == InputNoticeInfoBO.TIMEOUT_NOTICE_INFO) {
            ps.setLong(index++, param.getNoticeInfoId());
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setLong(index++, param.getNoticeInfoId());
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setLong(index++, param.getNoticeInfoId());
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));

        } else {
            ps.setLong(index++, param.getNoticeInfoId());
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setString(index++, param.getBillId());
            ps.setLong(index++, param.getNoticeInfoId());
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setString(index++, param.getBillId());
            ps.setLong(index++, param.getNoticeInfoId());
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setString(index++, param.getBillId());
        }

        return ps;
    }
}

/*
 * $Log: DeleteMaskNoticeInfoSetupDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */