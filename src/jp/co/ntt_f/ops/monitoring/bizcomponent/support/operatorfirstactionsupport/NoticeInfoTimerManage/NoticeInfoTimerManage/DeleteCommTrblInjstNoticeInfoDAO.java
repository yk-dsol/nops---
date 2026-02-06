package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoTimerManage.NoticeInfoTimerManage;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.SimpleDateFormat;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;

/**
 * <p>[概 要] 通信異常のアラーム対象警報の不正アラームを削除します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/09 v3_2-35 新規
 *            2008/04/05 CW32-0438 SIバグ修正。</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/09 山田 直樹 初版
 * @author 2008/04/05 山田 直樹 CW32-0438 SIバグ修正
 */
public final class DeleteCommTrblInjstNoticeInfoDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DeleteCommTrblInjstNoticeInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "通信異常不正アラーム対象削除処理";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "DeleteCommTrblInjstNoticeInfoDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        // CW32-0438 SI修正行
        //DBUtil.createDelHint("INDEX(TAISYO E_ALM_TAISYO_MGT_N1)", CLASS_NAME);
        DBUtil.createDelHint("INDEX(TAISYO E_ALM_TAISYO_MGT_N3)", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT2 =
        DBUtil.createDelHint("LEADING(TAISYO)  INDEX(TAISYO E_ALM_TAISYO_MGT_N1) "
                + " INDEX(KEIHOR E_KEIHOR_P) USE_NL(KEIHOR) ", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT3 =
        DBUtil.createDelHint("LEADING(TAISYO) INDEX(TAISYO E_ALM_TAISYO_MGT_N1) "
                + " INDEX(SISNKAI E_SISNKAI_N2) INDEX(SOTI E_SOTI_N1) INDEX(KEIHOR E_KEIHOR_P) "
                + " USE_NL(SISNKAI SOTI KEIHOR) ", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT4 =
        DBUtil.createDelHint("LEADING(TAISYO) INDEX(TAISYO E_ALM_TAISYO_MGT_N1) "
                + " INDEX(SISNKAI E_SISNKAI_N2) INDEX(XFER E_XFER_N2) INDEX(KEIHOR E_KEIHOR_P) "
                + " USE_NL(SISNKAI XFER KEIHOR) ", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT5 =
        DBUtil.createDelHint("LEADING(TAISYO) INDEX(TAISYO E_ALM_TAISYO_MGT_N1) "
                + " INDEX(SISNKAI E_SISNKAI_N2) INDEX(UNIT E_XFERUNIT_N1) INDEX(KEIHOR E_KEIHOR_P) "
                + " USE_NL(SISNKAI UNIT KEIHOR) ", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT6 =
        DBUtil.createDelHint("LEADING(TAISYO) INDEX(TAISYO E_ALM_TAISYO_MGT_N1) "
                + " INDEX(SISNKAI E_SISNKAI_N2) INDEX(CENTER E_CENTER_DIV_N1) INDEX(KEIHOR E_KEIHOR_P) "
                + " USE_NL(SISNKAI CENTER KEIHOR) ", CLASS_NAME);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public DeleteCommTrblInjstNoticeInfoDAO(String newUserId) {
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

        StringBuffer sb = new StringBuffer();

        sb.append("DELETE ");
        sb.append(HINT + " ");

        sb.append("FROM ");
        sb.append("  E_ALM_TAISYO_MGT TAISYO ");
        sb.append("WHERE ");
        sb.append("  TAISYO.A_KEIHO_ID IN ");
        sb.append("  (SELECT ");
        sb.append(HINT2 + " ");
        sb.append("    TAISYO.A_KEIHO_ID ");
        sb.append("   FROM ");
        sb.append("    E_ALM_TAISYO_MGT TAISYO, ");
        sb.append("    E_KEIHOR KEIHOR ");
        sb.append("   WHERE ");
        sb.append("    TAISYO.A_ALM_ID = ? AND ");
        sb.append("    KEIHOR.A_KEIHO_ID = TAISYO.A_KEIHO_ID AND ");
        sb.append("    KEIHOR.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        // 処理対象区分がアラームタイマタイムアウト警報の場合
        if (inputBO.getProcKbnFlg() == InputNoticeInfoBO.TIMEOUT_NOTICE_INFO) {
            // CW32-0438 SI 修正開始
            //sb.append("    TAISYO.A_ALM_THCHI_TIME  <  TO_DATE(? , '"
            //        + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') ");
            sb.append("    TAISYO.A_ALM_THCHI_TIME  <=  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') ");
            // CW32-0438 SI 修正終了
        // 処理対象区分が配信先アラームまとめ警報の場合
        } else {
            sb.append("    TAISYO.A_ENT_TIME  <  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            sb.append("    TAISYO.A_BILL_ID = ? ");
        }

        // アラーム対象警報管理Ｅｎに登録されている有効な装置通信異常のアラーム対象警報
        sb.append("MINUS ");

        sb.append("SELECT ");
        sb.append(HINT3 + " ");
        sb.append("   TAISYO.A_KEIHO_ID ");
        sb.append(" FROM ");
        sb.append("   E_ALM_TAISYO_MGT TAISYO, ");
        sb.append("   E_KEIHOR KEIHOR, ");
        sb.append("   E_SOTI SOTI, ");
        sb.append("   E_SISNKAI SISNKAI ");
        sb.append(" WHERE ");
        sb.append("   TAISYO.A_ALM_ID = ? AND ");
        // 処理対象区分がアラームタイマタイムアウト警報の場合
        if (inputBO.getProcKbnFlg() == InputNoticeInfoBO.TIMEOUT_NOTICE_INFO) {
            // CW32-0438 SI 修正開始
            //sb.append(" TAISYO.A_ALM_THCHI_TIME  <  TO_DATE(? , '"
            //        + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            sb.append(" TAISYO.A_ALM_THCHI_TIME  <=  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            // CW32-0438 SI 修正終了
        // 処理対象区分が配信先アラームまとめ警報の場合
        } else {
            sb.append(" TAISYO.A_ENT_TIME  <  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            sb.append(" TAISYO.A_BILL_ID = ? AND ");
        }
        sb.append("   KEIHOR.A_KEIHO_ID = TAISYO.A_KEIHO_ID AND ");
        sb.append("   KEIHOR.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("   KEIHOR.A_KEIHO_SIST_CD IN (" + KeihoSistCdConstants.SOTI_COMM_ERROR + "," + KeihoSistCdConstants.SNMP_COMM_ERROR + ") AND ");
        sb.append("   SOTI.A_SOTI_ID = KEIHOR.A_SOTI_ID AND ");
        sb.append("   SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("   SISNKAI.A_SISNKAI_CD = KEIHOR.A_SISNKAI_SO_CD AND ");
        sb.append("   SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("   SISNKAI.A_GYK_FLG = " + GyoukakuFlgConstants.FLAG_OFF + " ");

        // アラーム対象警報管理Ｅｎに登録されている有効な情報転送装置通信異常のアラーム対象警報
        sb.append("MINUS ");

        sb.append("SELECT ");
        sb.append(HINT4 + " ");
        sb.append("   TAISYO.A_KEIHO_ID ");
        sb.append(" FROM ");
        sb.append("   E_ALM_TAISYO_MGT TAISYO, ");
        sb.append("   E_KEIHOR KEIHOR, ");
        sb.append("   E_XFER XFER, ");
        sb.append("   E_SISNKAI SISNKAI ");
        sb.append(" WHERE ");
        sb.append("   TAISYO.A_ALM_ID = ? AND ");
        // 処理対象区分がアラームタイマタイムアウト警報の場合
        if (inputBO.getProcKbnFlg() == InputNoticeInfoBO.TIMEOUT_NOTICE_INFO) {
            // CW32-0438 SI 修正開始
            //sb.append(" TAISYO.A_ALM_THCHI_TIME  <  TO_DATE(? , '"
            //        + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            sb.append(" TAISYO.A_ALM_THCHI_TIME  <=  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            // CW32-0438 SI 修正終了
        // 処理対象区分が配信先アラームまとめ警報の場合
        } else {
            sb.append(" TAISYO.A_ENT_TIME  <  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            sb.append(" TAISYO.A_BILL_ID = ? AND ");
        }
        sb.append("   KEIHOR.A_KEIHO_ID = TAISYO.A_KEIHO_ID AND ");
        sb.append("   KEIHOR.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("   KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.RE_COMM_ERROR + " AND ");
        sb.append("   XFER.A_XFER_ID = KEIHOR.A_SOTI_ID AND ");
        sb.append("   XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("   SISNKAI.A_SISNKAI_CD = KEIHOR.A_SISNKAI_SO_CD AND ");
        sb.append("   SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("   SISNKAI.A_GYK_FLG = " + GyoukakuFlgConstants.FLAG_OFF + " ");

        // アラーム対象警報管理Ｅｎに登録されている有効な情報転送装置ユニット通信異常のアラーム対象警報
        sb.append("MINUS ");

        sb.append("SELECT ");
        sb.append(HINT5 + " ");
        sb.append("   TAISYO.A_KEIHO_ID ");
        sb.append(" FROM ");
        sb.append("   E_ALM_TAISYO_MGT TAISYO, ");
        sb.append("   E_KEIHOR KEIHOR, ");
        sb.append("   E_XFERUNIT UNIT, ");
        sb.append("   E_SISNKAI SISNKAI ");
        sb.append(" WHERE ");
        sb.append("   TAISYO.A_ALM_ID = ? AND ");
        // 処理対象区分がアラームタイマタイムアウト警報の場合
        if (inputBO.getProcKbnFlg() == InputNoticeInfoBO.TIMEOUT_NOTICE_INFO) {
            // CW32-0438 SI 修正開始
            //sb.append(" TAISYO.A_ALM_THCHI_TIME  <  TO_DATE(? , '"
            //        + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            sb.append(" TAISYO.A_ALM_THCHI_TIME  <=  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            // CW32-0438 SI 修正終了
        // 処理対象区分が配信先アラームまとめ警報の場合
        } else {
            sb.append(" TAISYO.A_ENT_TIME  <  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            sb.append(" TAISYO.A_BILL_ID = ? AND ");
        }
        sb.append("   KEIHOR.A_KEIHO_ID = TAISYO.A_KEIHO_ID AND ");
        sb.append("   KEIHOR.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("   KEIHOR.A_KEIHO_SIST_CD IN (" + KeihoSistCdConstants.SLU_COMM_ERROR + ","
                + KeihoSistCdConstants.MLU_COMM_ERROR + "," + KeihoSistCdConstants.FU_COMM_ERROR + ") AND ");
        sb.append("   UNIT.A_XFERUNIT_ID = KEIHOR.A_SOTI_ID AND ");
        sb.append("   UNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("   SISNKAI.A_SISNKAI_CD = KEIHOR.A_SISNKAI_SO_CD AND ");
        sb.append("   SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("   SISNKAI.A_GYK_FLG = " + GyoukakuFlgConstants.FLAG_OFF + " ");


        // アラーム対象警報管理Ｅｎに登録されている有効なセンタ接続装置通信異常のアラーム対象警報
        sb.append("MINUS ");
        sb.append("SELECT ");
        sb.append(HINT6 + " ");
        sb.append("   TAISYO.A_KEIHO_ID ");
        sb.append(" FROM ");
        sb.append("   E_ALM_TAISYO_MGT TAISYO, ");
        sb.append("   E_KEIHOR KEIHOR, ");
        sb.append("   E_CENTER_DIV CENTER, ");
        sb.append("   E_SISNKAI SISNKAI ");
        sb.append(" WHERE ");
        sb.append("   TAISYO.A_ALM_ID = ? AND ");
        // 処理対象区分がアラームタイマタイムアウト警報の場合
        if (inputBO.getProcKbnFlg() == InputNoticeInfoBO.TIMEOUT_NOTICE_INFO) {
            // CW32-0438 SI 修正開始
            //sb.append(" TAISYO.A_ALM_THCHI_TIME  <  TO_DATE(? , '"
            //        + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            sb.append(" TAISYO.A_ALM_THCHI_TIME  <=  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            // CW32-0438 SI 修正終了
        // 処理対象区分が配信先アラームまとめ警報の場合
        } else {
            sb.append(" TAISYO.A_ENT_TIME  <  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            sb.append(" TAISYO.A_BILL_ID = ? AND ");
        }
        sb.append("   KEIHOR.A_KEIHO_ID = TAISYO.A_KEIHO_ID AND ");
        sb.append("   KEIHOR.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("   KEIHOR.A_KEIHO_SIST_CD IN (" + KeihoSistCdConstants.BASE_ERROR + "," + KeihoSistCdConstants.MURE_COMM_ERROR + ") AND ");
        sb.append("   CENTER.A_CENTER_DIV_ID = KEIHOR.A_SOTI_ID AND ");
        sb.append("   CENTER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("   SISNKAI.A_SISNKAI_CD = KEIHOR.A_SISNKAI_SO_CD AND ");
        sb.append("   SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("   SISNKAI.A_GYK_FLG = " + GyoukakuFlgConstants.FLAG_OFF + " ) ");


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
        // 処理対象区分がアラームタイマタイムアウト警報の場合
        if (param.getProcKbnFlg() == InputNoticeInfoBO.TIMEOUT_NOTICE_INFO) {
            ps.setLong(index++, param.getNoticeInfoId());
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setLong(index++, param.getNoticeInfoId());
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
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
            ps.setString(index++, param.getBillId());
            ps.setLong(index++, param.getNoticeInfoId());
            ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
            ps.setString(index++, param.getBillId());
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
 * $Log: DeleteCommTrblInjstNoticeInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */