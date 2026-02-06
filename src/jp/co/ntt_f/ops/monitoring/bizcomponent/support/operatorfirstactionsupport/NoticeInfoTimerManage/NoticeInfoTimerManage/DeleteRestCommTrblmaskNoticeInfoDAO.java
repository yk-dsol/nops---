package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoTimerManage.NoticeInfoTimerManage;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
// CW32-0450SI 追加行
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.NoticeInfoCancelConstants;

/**
 * <p>[概 要] 復旧状態でマスク中の通信異常のアラームを削除します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/09 v3_2-35 新規
 *            2008/04/07 CW32-0450SI バグ改修
 *            2008/04/10 CW32-0450SI バグ改修</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/09 山田 直樹 初版
 * @author 2008/04/07 井堀 亮佑 CW32-0450SI バグ改修
 * @author 2008/04/10 井堀 亮佑 CW32-0450SI バグ改修
 */
public final class DeleteRestCommTrblmaskNoticeInfoDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DeleteRestCommTrblmaskNoticeInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "通信異常マスク復旧アラーム対象削除処理";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "DeleteRestCommTrblmaskNoticeInfoDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createDelHint("INDEX(TAISYO E_ALM_TAISYO_MGT_N3) ", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT2 =
        DBUtil.createDelHint("LEADING(TAISYO) INDEX(SYALM E_SYALM_P) INDEX(TAISYO E_ALM_TAISYO_MGT_N1) "
                + "INDEX(KEIHOR E_KEIHOR_P) USE_NL(SYALM KEIHOR)", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT3 =
        DBUtil.createDelHint("INDEX(KEIHO E_KEIHO_P) ", CLASS_NAME);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public DeleteRestCommTrblmaskNoticeInfoDAO(String newUserId) {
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

        sb.append("DELETE ");
        sb.append(HINT + " ");

        sb.append("FROM ");
        sb.append("  E_ALM_TAISYO_MGT TAISYO ");
        sb.append("WHERE ");
        sb.append("  TAISYO.A_ALM_ID = ? AND ");
        sb.append("  TAISYO.A_KEIHO_ID IN ");
        sb.append("  (SELECT ");
        sb.append(HINT2 + " ");
        sb.append("    TAISYO.A_KEIHO_ID ");
        sb.append("   FROM ");
        sb.append("    E_SYALM SYALM, ");
        sb.append("    E_ALM_TAISYO_MGT TAISYO, ");
        sb.append("    E_KEIHOR KEIHOR ");
        sb.append("   WHERE ");
        sb.append("    TAISYO.A_ALM_ID = ? AND ");
        sb.append("    TAISYO.A_KEIHO_ID = KEIHOR.A_KEIHO_ID AND ");
        // CW32-0450SI 削除行
        // sb.append("    KEIHOR.A_HE_HU_FLG  = " + HeHuFlgConstants.RESTORATION + " AND ");
        // CW32-0450SI 変更開始
        // sb.append("    KEIHOR.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("    (( KEIHOR.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.CHANGE_GROUND + " AND ");
        sb.append("     ( KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MLU_COMM_ERROR + " OR ");
        sb.append("       KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SOTI_COMM_ERROR + " )) OR ");
        sb.append("     KEIHOR.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " ) AND ");
        // CW32-0450SI 変更終了
        sb.append("    SYALM.A_ALM_ID = TAISYO.A_ALM_ID AND ");
        sb.append("    SYALM.A_TUCHI_KAIJO  = " + NoticeInfoCancelConstants.FLG_ON + " AND ");
        sb.append("    NOT EXISTS ");
        sb.append("     (SELECT ");
        sb.append(HINT3 + " ");
        sb.append("      'X' ");
        sb.append("      FROM ");
        sb.append("       E_KEIHO KEIHO ");
        sb.append("      WHERE ");
        sb.append("       KEIHO.A_KEIHO_ID = KEIHOR.A_KEIHO_ID ) ");
        sb.append("   ) ");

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
            ps.setLong(index++, param.getNoticeInfoId());
        return ps;
    }

}

/*
 * $Log: DeleteRestCommTrblmaskNoticeInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */