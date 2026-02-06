package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoTimerManage.NoticeInfoTimerManage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskPosFlgConstants;
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;

/**
 * <p>[概 要] アラーム通知対象のアラーム対象警報を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/09 v3_2-35 新規
 *            2008/04/01 CW32-0423SI 修正
 *            2008/04/05 CW32-0438 SIバグ修正。</p></p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/09 山田 直樹 初版
 * @author 2008/02/15 山田 直樹 STEP3-2仕様変更対応
 * @author 2008/04/01 阿部 雄太 CW32-0423SI 修正
 * @author 2008/04/05 山田 直樹 CW32-0438 SIバグ修正
 */
public final class SelectNoticeInfoTargetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectNoticeInfoTargetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム通知対象警報検索処理";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SelectNoticeInfoTargetDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT1 =
        DBUtil.createSelHint("LEADING(TAISYO) INDEX(TAISYO E_ALM_TAISYO_MGT_N1) INDEX(KEIHOR1 E_KEIHOR_P) "
                + " INDEX(KEIHOR2 E_KEIHOR_P) INDEX(BILL E_KIKIBILL_N1) USE_NL(KEIHOR BILL) ", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT2 =
        DBUtil.createSelHint("LEADING(TAISYO) INDEX(TAISYO E_ALM_TAISYO_MGT_N1) INDEX(KEIHO E_KEIHO_P) "
                + " INDEX(KEIHOR E_KEIHOR_P) INDEX(BILL E_KIKIBILL_N1) USE_NL(KEIHO KEIHOR BILL) ", CLASS_NAME);

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectNoticeInfoTargetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public SelectNoticeInfoTargetDAO(String newUserId) {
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

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(HINT1 + " ");
        sb.append("  TAISYO.A_ALM_TAISYO_ID, ");
        sb.append("  TAISYO.A_BILL_ID, ");
        sb.append("  KEIHOR1.A_KEIHO_ID, ");
        sb.append("  KEIHOR1.A_SOTI_ID, ");
        sb.append("  BILL.A_SISNKAI_CD, ");
        sb.append("  KEIHOR1.A_SISNKAI_SO_CD, ");
        sb.append("  KEIHOR1.A_EIGYO_CD, ");
        sb.append("  KEIHOR1.A_KEIHOUSBT_CD, ");
        sb.append("  KEIHOR1.A_KEIHOUSBT_NM, ");
        sb.append("  KEIHOR1.A_KEIHOU_CD, ");
        sb.append("  KEIHOR1.A_KEIHOU_NM, ");
        sb.append("  KEIHOR1.A_KEIHO_SIBT_CD, ");
        sb.append("  KEIHOR1.A_KEIHO_SIST_CD ");

        sb.append("FROM ");
        sb.append("  E_ALM_TAISYO_MGT TAISYO, ");
        sb.append("  E_KEIHOR KEIHOR1, ");
        sb.append("  E_KEIHOR KEIHOR2, ");
        sb.append("  E_KIKIBILL BILL ");

        sb.append("WHERE ");
        sb.append("  TAISYO.A_ALM_ID = ? AND ");
        // CW32-0438 SI修正開始
        //sb.append("  TAISYO.A_ALM_THCHI_TIME  <  TO_DATE(? , '"
        //        + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
        sb.append("  TAISYO.A_ALM_THCHI_TIME  <=  TO_DATE(? , '"
                + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
        // CW32-0438 SI修正終了
        sb.append("  KEIHOR1.A_KEIHO_ID = TAISYO.A_KEIHO_ID AND ");
        sb.append("  KEIHOR2.A_KEIHO_ID = KEIHOR1.A_RECV_ID AND ");
        sb.append("  KEIHOR2.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " AND ");
        sb.append("  KEIHOR2.A_TIDENMSKC_FLG = " + KeihoMskPosFlgConstants.FLG_NOT_MSK + " AND ");
        sb.append("  KEIHOR2.A_HOUDEN_FLG = " + KeihoMskPosFlgConstants.FLG_NOT_MSK + " AND ");
        sb.append("  KEIHOR2.A_ENSIKEN_FLG = " + EnsikenFlgConstants.FLG_NON_TEST + " AND ");
        // STEP3-2仕様変更対応 追加開始(Mantis0000387)
        sb.append("  KEIHOR2.A_KEIHO_MSKC_FLG = " + KeihoMskPosFlgConstants.FLG_NOT_MSK + " AND ");
        // STEP3-2仕様変更対応 追加終了(Mantis0000387)
        sb.append("  BILL.A_BILL_ID = KEIHOR2.A_BILL_ID AND ");
        sb.append("  BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        // CW32-0423SI 修正開始
        //sb.append("UNION ALL ");
        sb.append("UNION ");
        // CW32-0423SI 修正終了

        sb.append("SELECT ");
        sb.append(HINT2 + " ");
        sb.append("  TAISYO.A_ALM_TAISYO_ID, ");
        sb.append("  TAISYO.A_BILL_ID, ");
        sb.append("  KEIHOR.A_KEIHO_ID, ");
        sb.append("  KEIHOR.A_SOTI_ID, ");
        sb.append("  BILL.A_SISNKAI_CD, ");
        sb.append("  KEIHOR.A_SISNKAI_SO_CD, ");
        sb.append("  KEIHOR.A_EIGYO_CD, ");
        sb.append("  KEIHOR.A_KEIHOUSBT_CD, ");
        sb.append("  KEIHOR.A_KEIHOUSBT_NM, ");
        sb.append("  KEIHOR.A_KEIHOU_CD, ");
        sb.append("  KEIHOR.A_KEIHOU_NM, ");
        sb.append("  KEIHOR.A_KEIHO_SIBT_CD, ");
        sb.append("  KEIHOR.A_KEIHO_SIST_CD ");

        sb.append("FROM ");
        sb.append("  E_ALM_TAISYO_MGT TAISYO, ");
        sb.append("  E_KEIHO KEIHO, ");
        sb.append("  E_KEIHOR KEIHOR, ");
        sb.append("  E_KIKIBILL BILL ");

        sb.append("WHERE ");
        sb.append("  TAISYO.A_ALM_ID = ? AND ");
        // CW32-0438 SI修正開始
        //sb.append("  TAISYO.A_ALM_THCHI_TIME  <  TO_DATE(? , '"
        //        + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
        sb.append("  TAISYO.A_ALM_THCHI_TIME  <=  TO_DATE(? , '"
                + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
        // CW32-0438 SI修正終了
        sb.append("  KEIHO.A_KEIHO_ID = TAISYO.A_KEIHO_ID AND ");
        sb.append("  KEIHO.A_TIDENMSKC_FLG = " + KeihoMskPosFlgConstants.FLG_NOT_MSK + " AND ");
        sb.append("  KEIHO.A_HOUDEN_FLG = " + KeihoMskPosFlgConstants.FLG_NOT_MSK + " AND ");
        sb.append("  KEIHO.A_ENSIKEN_FLG = " + EnsikenFlgConstants.FLG_NON_TEST + " AND ");
        // STEP3-2仕様変更対応 追加開始(Mantis0000387)
        sb.append("  KEIHO.A_KEIHO_MSKC_FLG = " + KeihoMskPosFlgConstants.FLG_NOT_MSK + " AND ");
        // STEP3-2仕様変更対応 追加終了(Mantis0000387)
        sb.append("  KEIHOR.A_KEIHO_ID = KEIHO.A_KEIHO_ID AND ");
        sb.append("  BILL.A_BILL_ID = KEIHO.A_BILL_ID AND ");
        sb.append("  BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        sb.append("ORDER BY ");
        sb.append("  A_ALM_TAISYO_ID ");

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
        ps.setLong(index++, param.getNoticeInfoId());
        ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
        ps.setLong(index++, param.getNoticeInfoId());
        ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();
        ResultSetWrap wrap = new ResultSetWrap(rs);

        while (wrap.next()) {
            ResultPublishTargetNoticeInfoBO row = new ResultPublishTargetNoticeInfoBO();

            // アラーム対象警報管理ＩＤ
            row.setTaisyoId(wrap.getLongNull("A_ALM_TAISYO_ID"));
            // ビルＩＤ
            row.setBillId(wrap.getString("A_BILL_ID"));
            // 警報ＩＤ
            row.setKeihoId(wrap.getLongNull("A_KEIHO_ID"));
            // 監視装置ＩＤ
            row.setSotiId(wrap.getString("A_SOTI_ID"));
            // 資産管理会社ＣＤ（ビル）
            row.setBSisnkaiCd(wrap.getLongNull("A_SISNKAI_CD"));
            // 資産管理会社ＣＤ（装置）
            row.setSSisnkaiCd(wrap.getIntNull("A_SISNKAI_SO_CD"));
            // 県域支店ＣＤ
            row.setEigyoCd(wrap.getShortNull("A_EIGYO_CD"));
            // 警報種別ＣＤ
            row.setKeihousbtCd(wrap.getIntNull("A_KEIHOUSBT_CD"));
            // 警報種別名称
            row.setKeihousbtNm(wrap.getString("A_KEIHOUSBT_NM"));
            // 警報内容ＣＤ
            row.setKeihouCd(wrap.getIntNull("A_KEIHOU_CD"));
            // 警報内容名称
            row.setKeihouNm(wrap.getString("A_KEIHOU_NM"));
            // 警報識別ＣＤ
            row.setKeihoSibtCd(wrap.getInt("A_KEIHO_SIBT_CD"));
            // 警報識別詳細ＣＤ
            row.setKeihoSistCd(wrap.getInt("A_KEIHO_SIST_CD"));

            if (MHH.isDebug()) {
                MHH.debug(row.toString());
            }

            list.add(row);
        }

        return list;
    }
}

/*
 * $Log: SelectNoticeInfoTargetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */