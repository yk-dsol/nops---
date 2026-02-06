package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoTimerManage.NoticeInfoTimerManage;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskPosFlgConstants;
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;

/**
 * <p>[概 要] マスク中のアラーム対象警報を更新します。</p>
 * <p>[詳 細] マスク中で発生状態のアラーム対象警報の通知日時を更新します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/14 v3_2-35 新規
 *            2008/03/28 CW32-0405 SI修正。
 *            2008/04/05 CW32-0438 SIバグ修正。</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/14 山田 直樹 初版
 * @author 2008/02/15 山田 直樹 STEP3-2仕様変更対応
 * @author 2008/03/28 山田 直樹 CW32-0405 SI修正
 * @author 2008/04/05 山田 直樹 CW32-0438 SIバグ修正
 */
public final class UpdateMaskNoticeInfoSetupDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UpdateMaskNoticeInfoSetupDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "マスク中アラーム対象警報更新処理";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "UpdateMaskNoticeInfoSetupDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        // CW32-0405 SI修正行
        //DBUtil.createSelHint("INDEX(TAISYO E_ALM_TAISYO_MGT_TEST1) ", CLASS_NAME);
        DBUtil.createSelHint("INDEX(TAISYO E_ALM_TAISYO_MGT_N3) ", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT1 =
        DBUtil.createSelHint("INDEX(TAISYO E_ALM_TAISYO_MGT_N1) ", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT2 =
        DBUtil.createSelHint("LEADING(TAISYO) INDEX(TAISYO E_ALM_TAISYO_MGT_N1) "
                + "INDEX(KEIHO E_KEIHO_P) USE_NL(KEIHO) ", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT3 =
        DBUtil.createSelHint("LEADING(TAISYO) INDEX(TAISYO E_ALM_TAISYO_MGT_N1) "
                + "INDEX(KEIHOR1 E_KEIHOR_P) INDEX(KEIHOR2 E_KEIHOR_P) USE_NL(KEIHOR1 KEIHOR2) ", CLASS_NAME);

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(UpdateMaskNoticeInfoSetupDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public UpdateMaskNoticeInfoSetupDAO(String newUserId) {
         super(FUNCTION_NAME, newUserId);
     }

     /**
      * <p>[概 要] レコードロックを行うSQLを作成します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param bo ビジネスオブジェクト
      * @return 実行するSQL
      */
     protected String createLockSql(IBusinessObject bo) {

         InputNoticeInfoBO inputBO = (InputNoticeInfoBO)bo;

         StringBuffer sb = new StringBuffer();

         sb.append("SELECT ");
         sb.append(HINT + " ");
         sb.append(" A_ALM_TAISYO_ID ");
         sb.append("FROM ");
         sb.append(" E_ALM_TAISYO_MGT TAISYO ");
         sb.append("WHERE ");
         sb = createWhereSql(sb, inputBO.getProcKbnFlg());
         sb.append(" FOR UPDATE ");


         return sb.toString();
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

        StringBuffer sb = new StringBuffer();

        sb.append("UPDATE ");
        sb.append(HINT + " ");
        sb.append("E_ALM_TAISYO_MGT TAISYO ");
        sb.append("SET ");
        sb.append(" A_ALM_THCHI_TIME = TO_DATE(? , '"
                + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "'), ");
        sb.append("A_REC_TIMESTAMP  = SYSDATE , ");
        sb.append("A_REC_UPDATE_ID  = '" + FunctionConstants.INFO_NOTICEINFOTIMER_ID + "' ");
        sb.append("WHERE ");
        sb = createWhereSql(sb, inputBO.getProcKbnFlg());

        return sb.toString();
    }

    /**
     * <p>[概 要] 更新用とロック用ＳＱＬの共通ＷＨＥＲＥ句を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param br 作成ＳＱＬ
     * @param procFlg 処理対象区分
     * @return ＷＨＥＲＥ条件追加後作成ＳＱＬ
     */
    protected StringBuffer createWhereSql(StringBuffer br, int procFlg) {

        br.append("  TAISYO.A_KEIHO_ID IN ");
        br.append("  (SELECT ");
        br.append(HINT1 + " ");
        br.append("    TAISYO.A_KEIHO_ID ");
        br.append("   FROM ");
        br.append("    E_ALM_TAISYO_MGT TAISYO ");
        br.append("   WHERE ");
        br.append("    TAISYO.A_ALM_ID = ? AND ");

        // 処理対象区分がアラームタイマタイムアウト警報の場合
        if (procFlg == InputNoticeInfoBO.TIMEOUT_NOTICE_INFO) {
            // CW32-0438 SI変更開始
            //br.append(" TAISYO.A_ALM_THCHI_TIME  <  TO_DATE(? , '"
            //        + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') ");
            br.append(" TAISYO.A_ALM_THCHI_TIME  <=  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') ");
            // CW32-0438 SI変更終了
        // 処理対象区分が配信先アラームまとめ警報の場合
        } else {
            // CW32-0438 SI変更開始
            //br.append(" TAISYO.A_ALM_THCHI_TIME  >=  TO_DATE(? , '"
            //        + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            br.append(" TAISYO.A_ALM_THCHI_TIME  >  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            // CW32-0438 SI変更終了
            br.append(" TAISYO.A_ENT_TIME  <  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            br.append(" TAISYO.A_BILL_ID = ? ");
        }

        // マスク中でないアラーム対象警報を除外
        br.append("MINUS ");

        br.append("SELECT ");
        br.append(HINT2 + " ");
        br.append("  TAISYO.A_KEIHO_ID ");
        br.append(" FROM ");
        br.append("  E_ALM_TAISYO_MGT TAISYO, ");
        br.append("  E_KEIHO KEIHO ");
        br.append(" WHERE ");
        br.append("  TAISYO.A_ALM_ID = ? AND ");

        // 処理対象区分がアラームタイマタイムアウト警報の場合
        if (procFlg == InputNoticeInfoBO.TIMEOUT_NOTICE_INFO) {
            // CW32-0438 SI変更開始
            //br.append(" TAISYO.A_ALM_THCHI_TIME  <  TO_DATE(? , '"
            //        + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            br.append(" TAISYO.A_ALM_THCHI_TIME  <=  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            // CW32-0438 SI変更終了
        // 処理対象区分が配信先アラームまとめ警報の場合
        } else {
            // CW32-0438 SI変更開始
            //br.append(" TAISYO.A_ALM_THCHI_TIME  >=  TO_DATE(? , '"
            //        + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            br.append(" TAISYO.A_ALM_THCHI_TIME  >  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            // CW32-0438 SI変更終了
            br.append(" TAISYO.A_ENT_TIME  <  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            br.append(" TAISYO.A_BILL_ID = ? AND ");
        }

        br.append("  KEIHO.A_KEIHO_ID = TAISYO.A_KEIHO_ID AND ");
        br.append("  KEIHO.A_TIDENMSKC_FLG = " + KeihoMskPosFlgConstants.FLG_NOT_MSK + " AND ");
        br.append("  KEIHO.A_HOUDEN_FLG = " + KeihoMskPosFlgConstants.FLG_NOT_MSK + " AND ");
        // STEP3-2仕様変更対応 変更開始(Mantis0000387)
        // br.append("  KEIHO.A_ENSIKEN_FLG = " + EnsikenFlgConstants.FLG_NON_TEST + " ");
        br.append("  KEIHO.A_ENSIKEN_FLG = " + EnsikenFlgConstants.FLG_NON_TEST + " AND ");
        br.append("  KEIHO.A_KEIHO_MSKC_FLG = " + KeihoMskPosFlgConstants.FLG_NOT_MSK + " ");
        // STEP3-2仕様変更対応 変更終了(Mantis0000387)

        // マスク中で復旧状態のアラーム対象警報を除外
        br.append("MINUS ");

        br.append("SELECT ");
        br.append(HINT3 + " ");
        br.append("  TAISYO.A_KEIHO_ID ");
        br.append(" FROM ");
        br.append("  E_ALM_TAISYO_MGT TAISYO, ");
        br.append("  E_KEIHOR KEIHOR1, ");
        br.append("  E_KEIHOR KEIHOR2 ");
        br.append(" WHERE ");
        br.append("  TAISYO.A_ALM_ID = ? AND ");

        // 処理対象区分がアラームタイマタイムアウト警報の場合
        if (procFlg == InputNoticeInfoBO.TIMEOUT_NOTICE_INFO) {
            // CW32-0438 SI変更開始
            //br.append(" TAISYO.A_ALM_THCHI_TIME  <  TO_DATE(? , '"
            //        + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            br.append(" TAISYO.A_ALM_THCHI_TIME  <=  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            // CW32-0438 SI変更終了
        // 処理対象区分が配信先アラームまとめ警報の場合
        } else {
            // CW32-0438 SI変更開始
            //br.append(" TAISYO.A_ALM_THCHI_TIME  >=  TO_DATE(? , '"
            //        + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            br.append(" TAISYO.A_ALM_THCHI_TIME  >  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            // CW32-0438 SI変更終了
            br.append(" TAISYO.A_ENT_TIME  <  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            br.append(" TAISYO.A_BILL_ID = ? AND ");
        }

        br.append("  KEIHOR1.A_KEIHO_ID = TAISYO.A_KEIHO_ID AND ");
        br.append("  KEIHOR2.A_KEIHO_ID = KEIHOR1.A_RECV_ID AND ");
        br.append("  KEIHOR2.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " ");
        br.append(" ) ");

        return br;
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
    protected PreparedStatement setLockParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

        InputNoticeInfoBO param = (InputNoticeInfoBO)ibo;

        int index = 1;
        // 処理対象区分がアラームタイマタイムアウト警報の場合
        if (param.getProcKbnFlg() == InputNoticeInfoBO.TIMEOUT_NOTICE_INFO) {
            ps.setLong(index++, param.getNoticeInfoId());
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setLong(index++, param.getNoticeInfoId());
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setLong(index++, param.getNoticeInfoId());
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
        // 処理対象区分が配信先アラームまとめ警報の場合
        } else {
            ps.setLong(index++, param.getNoticeInfoId());
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setString(index++, param.getBillId());
            ps.setLong(index++, param.getNoticeInfoId());
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setString(index++, param.getBillId());
            ps.setLong(index++, param.getNoticeInfoId());
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setString(index++, param.getBillId());
        }

        return ps;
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
        // 処理対象区分がアラームタイマタイムアウト警報の場合
        if (param.getProcKbnFlg() == InputNoticeInfoBO.TIMEOUT_NOTICE_INFO) {
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getNoticeInfoStartDt()));
            ps.setLong(index++, param.getNoticeInfoId());
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setLong(index++, param.getNoticeInfoId());
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setLong(index++, param.getNoticeInfoId());
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
        //  処理対象区分が配信先アラームまとめ警報の場合
        } else {
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getNoticeInfoStartDt()));
            ps.setLong(index++, param.getNoticeInfoId());
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setString(index++, param.getBillId());
            ps.setLong(index++, param.getNoticeInfoId());
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setString(index++, param.getBillId());
            ps.setLong(index++, param.getNoticeInfoId());
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setString(index++, param.getBillId());
        }

        return ps;
    }
}

/*
 * $Log: UpdateMaskNoticeInfoSetupDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */