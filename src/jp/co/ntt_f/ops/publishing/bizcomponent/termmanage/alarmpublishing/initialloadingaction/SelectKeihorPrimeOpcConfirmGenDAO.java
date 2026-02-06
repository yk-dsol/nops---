package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;

/**
 * <p>[概 要] 自OPC内の警報履歴から確認済み発生警報を取得するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/01/30 CWK2-0411PT 対応。
 *            2006/02/16 CWK2-0112SI3 対応。
 *            2006/07/06 CWK2-0313PT2 対応。
 *            2006/07/27 CWK2-0014MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宮田 幸姫
 * @author 2006/2/16 大藪 有理 CWK2-0112SI3 バグ修正
 * @author 2006/07/06 上間 祐芳 CWK2-0313PT2 バグ修正
 * @author 2006/07/27 瀧宮 善正 CWK2-0014MA バグ修正
 * @see AbstractSelectDAO
 */
public final class SelectKeihorPrimeOpcConfirmGenDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectKeihorPrimeOpcConfirmGenDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SelectKeihorPrimeOpcConfirmGenDAO";

    /**
     * 警報履歴マスタ検索部ヒント句です。
     */
    private static final String KEIHOR_HINT =
        DBUtil.createSelHint("LEADING(HU_KEIHO) USE_NL(HU_KEIHO KEIHOR) INDEX(KEIHOR E_KEIHOR_P) ", CLASS_NAME);

    /**
     * 復旧警報検索部ヒント句です。
     */
    private static final String RECV_HINT =
        DBUtil.createSelHint("INDEX(KEIHOR_HU E_KEIHOR_N12)", CLASS_NAME);

    /**
     * 監視装置検索部ヒント句です。
     */
    private static final String KEIHO_HINT =
        DBUtil.createSelHint("LEADING(HE_KEIHO) USE_NL(HE_KEIHO KEIHOR) INDEX(KEIHOR E_KEIHOR_P) ", CLASS_NAME);

    /**
     * 監視装置検索部ヒント句です。
     */
    private static final String SOTI_HINT =
        DBUtil.createSelHint("LEADING(KEIHOR) USE_NL(KEIHOR SOTI KAI JGSH) INDEX(SOTI E_SOTI_P) "
                + "INDEX(KAI E_SISNKAI_P) INDEX(JGSH E_SISNJGSH_P)", CLASS_NAME);

    /**
     * 監視装置用（未確認復旧有無ＳＴ）ヒント句です。
     */
    private static final String ST_HINT =
        DBUtil.createSelHint("INDEX(KEIHOR_ST E_KEIHOR_N12) INDEX(KAI E_SISNKAI_P) "
            + "INDEX(JGSH E_SISNJGSH_P) INDEX(SOTI E_SOTI_P)", CLASS_NAME);

    /**
     * センタ接続装置検索部ヒント句です。
     */
    private static final String CENTER_HINT =
        DBUtil.createSelHint("LEADING(KEIHOR) USE_NL(KEIHOR CENTER KAI JGSH) INDEX(CENTER E_CENTER_DIV_P) "
            + "INDEX(KAI E_SISNKAI_P) INDEX(JGSH E_SISNJGSH_P)", CLASS_NAME);

    /**
     * 情報転送装置検索部ヒント句です。
     */
    private static final String XFER_HINT =
        DBUtil.createSelHint("LEADING(KEIHOR) USE_NL(KEIHOR XFER KAI JGSH) INDEX(XFER E_XFER_P) INDEX(KAI E_SISNKAI_P) "
            + "INDEX(JGSH E_SISNJGSH_P)", CLASS_NAME);

    /**
     * 情報転送装置検索部ヒント句です。
     */
    private static final String XFERUNIT_HINT =
        DBUtil.createSelHint("LEADING(KEIHOR) USE_NL(KEIHOR XFERUNIT KAI JGSH) INDEX(XFERUNIT E_XFERUNIT_P) "
            + "INDEX(KAI E_SISNKAI_P) INDEX(JGSH E_SISNJGSH_P)", CLASS_NAME);

    /**
     * 情報転送装置検索部ヒント句です。
     */
    private static final String KANNIRE_HINT =
        DBUtil.createSelHint("LEADING(KEIHOR) USE_NL(KEIHOR KANNIRE KAI JGSH) INDEX(KANNIRE E_KANNIRE_P) "
            + "INDEX(KAI E_SISNKAI_P) INDEX(JGSH E_SISNJGSH_P)", CLASS_NAME);

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUNCTION_NAME = "自OPC内確認済み発生警報検索(通信異常)処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SelectKeihorPrimeOpcConfirmGenDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectKeihorPrimeOpcConfirmGenDAO(String newUserId) {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {

        PublisherParameterBO bo = (PublisherParameterBO)ibo;

        StringBuffer sb = new StringBuffer();

        sb.append("WITH KEIHOR AS ( ");
        sb.append("SELECT ");
        sb.append(KEIHOR_HINT + " ");
        sb.append("KEIHOR.A_KEIHO_ID, ");
        sb.append("KEIHOR.A_GEN_ID, ");
        sb.append("HU_KEIHO.A_KEIHO_ID A_RECV_ID, ");
        sb.append("KEIHOR.A_KHAFU_DT, ");
        sb.append("KEIHOR.A_HE_HU_FLG, ");
        sb.append("KEIHOR.A_MB_FLG, ");
        sb.append("KEIHOR.A_SITEN_CD, ");
        sb.append("KEIHOR.A_SITEN_RID, ");
        sb.append("KEIHOR.A_EIGYO_CD, ");
        sb.append("KEIHOR.A_EIGYO_RID, ");
        sb.append("KEIHOR.A_SC_CD, ");
        sb.append("KEIHOR.A_SC_RID, ");
        sb.append("KEIHOR.A_BILL_ID, ");
        sb.append("KEIHOR.A_BILL_RID, ");
        sb.append("KEIHOR.A_SOTI_ID, ");
        sb.append("KEIHOR.A_KSOUCHI_RID, ");
        sb.append("KEIHOR.A_SISNKAI_BK_RID, ");
        sb.append("KEIHOR.A_SISNKAI_SO_CD, ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID, ");
        sb.append("KEIHOR.A_SISNJGSH_CD, ");
        sb.append("KEIHOR.A_SISNJGSH_RID, ");
        sb.append("KEIHOR.A_RESIKEN_FLG, ");
        sb.append("KEIHOR.A_FLOOR_CD, ");
        sb.append("KEIHOR.A_FLOOR_NM, ");
        sb.append("KEIHOR.A_UNIT_SU, ");
        sb.append("KEIHOR.A_KEIHODT_SBT, ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD, ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_NM, ");
        sb.append("KEIHOR.A_KYOYU_FLG, ");
        sb.append("KEIHOR.A_KEIHOU_CD, ");
        sb.append("KEIHOR.A_KEIHOU_NM, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_CD, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_NM, ");
        sb.append("KEIHOR.A_TAIOCYU_FLG, ");
        sb.append("KEIHOR.A_SIKEN_FLG, ");
        sb.append("KEIHOR.A_SINSETU_FLG, ");
        sb.append("KEIHOR.A_KEIHO_MSKC_FLG, ");
        sb.append("KEIHOR.A_TIDENMSKC_FLG, ");
        sb.append("KEIHOR.A_ENSIKEN_FLG, ");
        sb.append("KEIHOR.A_TUSHINC_FLG, ");
        sb.append("KEIHOR.A_HOUDEN_FLG, ");
        //CWK2-0014MA 追加開始
        sb.append("KEIHOR.A_BKEI_FLG, ");
        //CWK2-0014MA 追加終了
        sb.append("KEIHOR.A_TIKITANSISBT_CD, ");
        sb.append("KEIHOR.A_KEISOKU_GID, ");
        sb.append("KEIHOR.A_MIKAKU_FLG, ");
        sb.append("KEIHOR.A_SHINDAN_G, ");
        sb.append("KEIHOR.A_YOKUKAISBT_CD ");

        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHOR KEIHOR, ");
        sb.append("(SELECT ");
        sb.append(RECV_HINT + " ");
        sb.append("KEIHOR_HU.A_KEIHO_ID, ");
        sb.append("KEIHOR_HU.A_GEN_ID, ");
        sb.append("KEIHOR_HU.A_BILL_ID, ");
        sb.append("KEIHOR_HU.A_MIKAKU_FLG, ");
        sb.append("KEIHOR_HU.A_HE_HU_FLG, ");
        sb.append("KEIHOR_HU.A_KEIHO_SIST_CD, ");
        sb.append("KEIHOR_HU.A_KEIHO_SIBT_CD ");
        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHOR KEIHOR_HU ");
        sb.append("WHERE ");
        sb.append("KEIHOR_HU.A_BILL_ID = ? AND ");
        sb.append("KEIHOR_HU.A_KEIHOUSBT_CD BETWEEN " + KeihouSbtCdConstants.SMJ + " AND "
                + KeihouSbtCdConstants.ST + " AND ");
        sb.append("KEIHOR_HU.A_MB_FLG BETWEEN " + MbFlgConstants.M + " AND " + MbFlgConstants.BKUPRE + " AND ");
        sb.append("KEIHOR_HU.A_MIKAKU_FLG = " + MikakuFlgConstants.NOT_CONFIRMED + " AND ");
        sb.append("KEIHOR_HU.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " ");
        sb.append(") HU_KEIHO ");

        sb.append("WHERE ");
        sb.append("KEIHOR.A_BILL_ID = ? AND ");
        sb.append("KEIHOR.A_MIKAKU_FLG = " + MikakuFlgConstants.CONFIRMED + " AND ");
        sb.append("KEIHOR.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING + " AND ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD BETWEEN " + KeihoSibtCdConstants.CHANGE_GROUND + " AND "
                + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD BETWEEN " + KeihoSistCdConstants.NON_SETUP + " AND "
                + KeihoSistCdConstants.BIZ_RGLT + " AND ");
        sb.append("HU_KEIHO.A_BILL_ID = KEIHOR.A_BILL_ID AND ");
        sb.append("HU_KEIHO.A_MIKAKU_FLG = " + MikakuFlgConstants.NOT_CONFIRMED + " AND ");
        sb.append("HU_KEIHO.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " AND ");
        sb.append("HU_KEIHO.A_KEIHO_SIBT_CD = KEIHOR.A_KEIHO_SIBT_CD AND ");
        sb.append("HU_KEIHO.A_KEIHO_SIST_CD = KEIHOR.A_KEIHO_SIST_CD AND ");
        sb.append("HU_KEIHO.A_GEN_ID = KEIHOR.A_KEIHO_ID ");
        sb.append("), ");

        sb.append("KEIHO AS ( ");
        sb.append("SELECT ");
        sb.append(KEIHO_HINT + " ");
        sb.append("KEIHOR.A_KEIHO_ID, ");
        sb.append("KEIHOR.A_GEN_ID, ");
        sb.append("KEIHOR.A_RECV_ID, ");
        sb.append("KEIHOR.A_KHAFU_DT, ");
        sb.append("KEIHOR.A_HE_HU_FLG, ");
        sb.append("KEIHOR.A_MB_FLG, ");
        sb.append("KEIHOR.A_SITEN_CD, ");
        sb.append("KEIHOR.A_SITEN_RID, ");
        sb.append("KEIHOR.A_EIGYO_CD, ");
        sb.append("KEIHOR.A_EIGYO_RID, ");
        sb.append("KEIHOR.A_SC_CD, ");
        sb.append("KEIHOR.A_SC_RID, ");
        sb.append("KEIHOR.A_BILL_ID, ");
        sb.append("KEIHOR.A_BILL_RID, ");
        sb.append("KEIHOR.A_SOTI_ID, ");
        sb.append("KEIHOR.A_KSOUCHI_RID, ");
        sb.append("KEIHOR.A_SISNKAI_BK_RID, ");
        sb.append("KEIHOR.A_SISNKAI_SO_CD, ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID, ");
        sb.append("KEIHOR.A_SISNJGSH_CD, ");
        sb.append("KEIHOR.A_SISNJGSH_RID, ");
        sb.append("KEIHOR.A_RESIKEN_FLG, ");
        sb.append("KEIHOR.A_FLOOR_CD, ");
        sb.append("KEIHOR.A_FLOOR_NM, ");
        sb.append("KEIHOR.A_UNIT_SU, ");
        sb.append("KEIHOR.A_KEIHODT_SBT, ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD, ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_NM, ");
        sb.append("KEIHOR.A_KYOYU_FLG, ");
        sb.append("KEIHOR.A_KEIHOU_CD, ");
        sb.append("KEIHOR.A_KEIHOU_NM, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_CD, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_NM, ");
        sb.append("KEIHOR.A_TAIOCYU_FLG, ");
        sb.append("KEIHOR.A_SIKEN_FLG, ");
        sb.append("KEIHOR.A_SINSETU_FLG, ");
        sb.append("KEIHOR.A_KEIHO_MSKC_FLG, ");
        sb.append("KEIHOR.A_TIDENMSKC_FLG, ");
        sb.append("KEIHOR.A_ENSIKEN_FLG, ");
        sb.append("KEIHOR.A_TUSHINC_FLG, ");
        sb.append("KEIHOR.A_HOUDEN_FLG, ");
        //CWK2-0014MA 追加開始
        sb.append("KEIHOR.A_BKEI_FLG, ");
        //CWK2-0014MA 追加終了
        sb.append("KEIHOR.A_TIKITANSISBT_CD, ");
        sb.append("KEIHOR.A_KEISOKU_GID, ");
        sb.append("KEIHOR.A_MIKAKU_FLG, ");
        sb.append("KEIHOR.A_SHINDAN_G, ");
        sb.append("KEIHOR.A_YOKUKAISBT_CD ");

        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHOR KEIHOR, ");
        sb.append("(SELECT ");
        sb.append(" /*+ INDEX(KEIHO E_KEIHO_N5 ) */ ");
        sb.append("KEIHO.A_KEIHO_ID, ");
        sb.append("KEIHO.A_BILL_ID, ");
        sb.append("KEIHO.A_KEIHO_SIST_CD, ");
        sb.append("KEIHO.A_KEIHO_SIBT_CD ");
        sb.append("FROM ");
        sb.append("E_KEIHO KEIHO ");
        sb.append("WHERE ");
        sb.append("KEIHO.A_BILL_ID = ? AND ");
        sb.append("KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.ST + " AND ");
        sb.append("KEIHO.A_MB_FLG = " + MbFlgConstants.M + " AND ");
        sb.append("(KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.CHANGE_GROUND + " OR ");
        sb.append("KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.MEAS_THRESHOLD + " OR ");
        sb.append("KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.TIME_THRESHOLD + " OR ");
        sb.append("KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.MACRO + " ) ");
        sb.append(") HE_KEIHO ");

        sb.append("WHERE ");
        sb.append("KEIHOR.A_BILL_ID = ? AND ");
        sb.append("KEIHOR.A_MIKAKU_FLG = " + MikakuFlgConstants.CONFIRMED + " AND ");
        sb.append("KEIHOR.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING + " AND ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD BETWEEN " + KeihoSibtCdConstants.CHANGE_GROUND + " AND "
                + KeihoSibtCdConstants.MACRO + " AND ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD BETWEEN " + KeihoSistCdConstants.NON_SETUP + " AND "
                + KeihoSistCdConstants.TIME_THRHID2 + " AND ");
        sb.append("HE_KEIHO.A_BILL_ID = KEIHOR.A_BILL_ID AND ");
        sb.append("HE_KEIHO.A_KEIHO_SIBT_CD = KEIHOR.A_KEIHO_SIBT_CD AND ");
        sb.append("HE_KEIHO.A_KEIHO_SIST_CD = KEIHOR.A_KEIHO_SIST_CD AND ");
        sb.append("HE_KEIHO.A_KEIHO_ID = KEIHOR.A_KEIHO_ID ");
        sb.append(") ");

        sb.append("SELECT ");
        sb.append(SOTI_HINT + " ");
        sb.append("KEIHOR.A_KEIHO_ID, ");
        sb.append("KEIHOR.A_GEN_ID, ");
        sb.append("KEIHOR.A_RECV_ID, ");
        sb.append("KEIHOR.A_KHAFU_DT, ");
        sb.append("KEIHOR.A_HE_HU_FLG, ");
        sb.append("KEIHOR.A_MB_FLG, ");
        sb.append("KEIHOR.A_SITEN_CD, ");
        sb.append("KEIHOR.A_SITEN_RID, ");
        sb.append("KEIHOR.A_EIGYO_CD, ");
        sb.append("KEIHOR.A_EIGYO_RID, ");
        sb.append("KEIHOR.A_SC_CD, ");
        sb.append("KEIHOR.A_SC_RID, ");
        sb.append("KEIHOR.A_BILL_ID, ");
        sb.append("KEIHOR.A_BILL_RID, ");
        sb.append("KEIHOR.A_SOTI_ID, ");
        sb.append("KEIHOR.A_KSOUCHI_RID, ");
        sb.append("SOTI.A_SOT_NM1 A_SOT_NM1, ");
        sb.append("SOTI.A_SOT_NM2 A_SOT_NM2, ");
        sb.append("KEIHOR.A_SISNKAI_BK_RID, ");
        sb.append("KEIHOR.A_SISNKAI_SO_CD, ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID, ");
        sb.append("KAI.A_SISNKAI_NM, ");
        sb.append("KEIHOR.A_SISNJGSH_CD, ");
        sb.append("KEIHOR.A_SISNJGSH_RID, ");
        sb.append("JGSH.A_SISNJGSH_NM, ");
        sb.append("SOTI.A_KIKI_CD, ");
        sb.append("KEIHOR.A_RESIKEN_FLG, ");
        sb.append("KEIHOR.A_FLOOR_CD, ");
        sb.append("KEIHOR.A_FLOOR_NM, ");
        sb.append("SOTI.A_SOTI_IF_CD, ");
        sb.append("SOTI.A_GOKI, ");
        sb.append("KEIHOR.A_UNIT_SU, ");
        sb.append("KEIHOR.A_KEIHODT_SBT, ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD, ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_NM, ");
        sb.append("KEIHOR.A_KYOYU_FLG, ");
        sb.append("KEIHOR.A_KEIHOU_CD, ");
        sb.append("KEIHOR.A_KEIHOU_NM, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_CD, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_NM, ");
        sb.append("KEIHOR.A_TAIOCYU_FLG, ");
        sb.append("KEIHOR.A_SIKEN_FLG, ");
        sb.append("KEIHOR.A_SINSETU_FLG, ");
        sb.append("KEIHOR.A_KEIHO_MSKC_FLG, ");
        sb.append("KEIHOR.A_TIDENMSKC_FLG, ");
        sb.append("KEIHOR.A_ENSIKEN_FLG, ");
        sb.append("KEIHOR.A_TUSHINC_FLG, ");
        sb.append("KEIHOR.A_HOUDEN_FLG, ");
        //CWK2-0014MA 追加開始
        sb.append("KEIHOR.A_BKEI_FLG, ");
        //CWK2-0014MA 追加終了
        sb.append("KAI.A_GYK_FLG, ");
        sb.append("KEIHOR.A_TIKITANSISBT_CD, ");
        sb.append("KEIHOR.A_KEISOKU_GID, ");
        sb.append("KEIHOR.A_MIKAKU_FLG, ");
        sb.append("KEIHOR.A_SHINDAN_G, ");
        sb.append("KEIHOR.A_YOKUKAISBT_CD ");

        sb.append("FROM ");
        sb.append("KEIHOR, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_SOTI SOTI, ");
        sb.append("E_SISNKAI KAI, ");
        sb.append("E_SISNJGSH JGSH ");

        sb.append("WHERE ");
        sb.append("KEIHOR.A_MB_FLG = " + MbFlgConstants.M + " AND ");
        //CWK2-0112SI3 修正開始
        //sb.append("((KEIHOR.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.CHANGE_GROUND + " AND ");
        sb.append("((KEIHOR.A_KEIHO_SIBT_CD BETWEEN " + KeihoSibtCdConstants.CHANGE_GROUND
                + " AND " + KeihoSibtCdConstants.MACRO + " AND ");
        //CWK2-0112SI3 修正終了
        sb.append("(KEIHOR.A_KEIHO_SIST_CD BETWEEN " + KeihoSistCdConstants.NON_SETUP
                + " AND " + KeihoSistCdConstants.TIME_THRHID2 + " OR ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MLU_COMM_ERROR + " OR ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SOTI_COMM_ERROR + " )) OR ");
        sb.append("(KEIHOR.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SNMP_COMM_ERROR + " )) AND ");
        sb.append("KEIHOR.A_KSOUCHI_RID = SOTI.A_KSOUCHI_RID AND ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID = KAI.A_SISNKAI_RID AND ");
        sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID ");

        sb.append("UNION ");

        sb.append("SELECT ");
        sb.append(ST_HINT + " ");
        sb.append("KEIHOR_ST.A_KEIHO_ID, ");
        sb.append("KEIHOR_ST.A_GEN_ID, ");
        sb.append("KEIHOR_ST.A_RECV_ID, ");
        sb.append("KEIHOR_ST.A_KHAFU_DT, ");
        sb.append("KEIHOR_ST.A_HE_HU_FLG, ");
        sb.append("KEIHOR_ST.A_MB_FLG, ");
        sb.append("KEIHOR_ST.A_SITEN_CD, ");
        sb.append("KEIHOR_ST.A_SITEN_RID, ");
        sb.append("KEIHOR_ST.A_EIGYO_CD, ");
        sb.append("KEIHOR_ST.A_EIGYO_RID, ");
        sb.append("KEIHOR_ST.A_SC_CD, ");
        sb.append("KEIHOR_ST.A_SC_RID, ");
        sb.append("KEIHOR_ST.A_BILL_ID, ");
        sb.append("KEIHOR_ST.A_BILL_RID, ");
        sb.append("KEIHOR_ST.A_SOTI_ID, ");
        sb.append("KEIHOR_ST.A_KSOUCHI_RID, ");
        sb.append("SOTI.A_SOT_NM1, ");
        sb.append("SOTI.A_SOT_NM2, ");
        sb.append("KEIHOR_ST.A_SISNKAI_BK_RID, ");
        sb.append("KEIHOR_ST.A_SISNKAI_SO_CD, ");
        sb.append("KEIHOR_ST.A_SISNKAI_SO_RID, ");
        sb.append("KAI.A_SISNKAI_NM, ");
        sb.append("KEIHOR_ST.A_SISNJGSH_CD, ");
        sb.append("KEIHOR_ST.A_SISNJGSH_RID, ");
        sb.append("JGSH.A_SISNJGSH_NM, ");
        sb.append("SOTI.A_KIKI_CD, ");
        sb.append("KEIHOR_ST.A_RESIKEN_FLG, ");
        sb.append("KEIHOR_ST.A_FLOOR_CD, ");
        sb.append("KEIHOR_ST.A_FLOOR_NM, ");
        sb.append("SOTI.A_SOTI_IF_CD, ");
        sb.append("SOTI.A_GOKI, ");
        sb.append("KEIHOR_ST.A_UNIT_SU, ");
        sb.append("KEIHOR_ST.A_KEIHODT_SBT, ");
        sb.append("KEIHOR_ST.A_KEIHO_SIBT_CD, ");
        sb.append("KEIHOR_ST.A_KEIHO_SIST_CD, ");
        sb.append("KEIHOR_ST.A_KEIHOUSBT_CD, ");
        sb.append("KEIHOR_ST.A_KEIHOUSBT_NM, ");
        sb.append("KEIHOR_ST.A_KYOYU_FLG, ");
        sb.append("KEIHOR_ST.A_KEIHOU_CD, ");
        sb.append("KEIHOR_ST.A_KEIHOU_NM, ");
        sb.append("KEIHOR_ST.A_TAIOUBUNRUI_CD, ");
        sb.append("KEIHOR_ST.A_TAIOUBUNRUI_NM, ");
        sb.append("KEIHOR_ST.A_TAIOCYU_FLG, ");
        sb.append("KEIHOR_ST.A_SIKEN_FLG, ");
        sb.append("KEIHOR_ST.A_SINSETU_FLG, ");
        sb.append("KEIHOR_ST.A_KEIHO_MSKC_FLG, ");
        sb.append("KEIHOR_ST.A_TIDENMSKC_FLG, ");
        sb.append("KEIHOR_ST.A_ENSIKEN_FLG, ");
        sb.append("KEIHOR_ST.A_TUSHINC_FLG, ");
        sb.append("KEIHOR_ST.A_HOUDEN_FLG, ");
        //CWK2-0014MA 追加開始
        sb.append("KEIHOR_ST.A_BKEI_FLG, ");
        //CWK2-0014MA 追加終了
        sb.append("KAI.A_GYK_FLG, ");
        sb.append("KEIHOR_ST.A_TIKITANSISBT_CD, ");
        sb.append("KEIHOR_ST.A_KEISOKU_GID, ");
        sb.append("KEIHOR_ST.A_MIKAKU_FLG, ");
        sb.append("KEIHOR_ST.A_SHINDAN_G, ");
        sb.append("KEIHOR_ST.A_YOKUKAISBT_CD ");

        sb.append("FROM ");
        sb.append("KEIHO KEIHOR_ST, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_SOTI SOTI, ");
        sb.append("E_SISNKAI KAI, ");
        sb.append("E_SISNJGSH JGSH ");

        sb.append("WHERE ");
        sb.append("KEIHOR_ST.A_KSOUCHI_RID = SOTI.A_KSOUCHI_RID AND ");
        sb.append("KEIHOR_ST.A_SISNKAI_SO_RID = KAI.A_SISNKAI_RID AND ");
        sb.append("KEIHOR_ST.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID ");

        sb.append("UNION ");

        sb.append("SELECT ");
        sb.append(CENTER_HINT + " ");
        sb.append("KEIHOR.A_KEIHO_ID, ");
        sb.append("KEIHOR.A_GEN_ID, ");
        sb.append("KEIHOR.A_RECV_ID, ");
        sb.append("KEIHOR.A_KHAFU_DT, ");
        sb.append("KEIHOR.A_HE_HU_FLG, ");
        sb.append("KEIHOR.A_MB_FLG, ");
        sb.append("KEIHOR.A_SITEN_CD, ");
        sb.append("KEIHOR.A_SITEN_RID, ");
        sb.append("KEIHOR.A_EIGYO_CD, ");
        sb.append("KEIHOR.A_EIGYO_RID, ");
        sb.append("KEIHOR.A_SC_CD, ");
        sb.append("KEIHOR.A_SC_RID, ");
        sb.append("KEIHOR.A_BILL_ID, ");
        sb.append("KEIHOR.A_BILL_RID, ");
        sb.append("KEIHOR.A_SOTI_ID, ");
        sb.append("KEIHOR.A_KSOUCHI_RID, ");
        sb.append("CENTER.A_CENTER_DIV_C_NM A_SOT_NM1, ");
        sb.append("CENTER.A_CENTER_DIV_K_NM A_SOT_NM2, ");
        sb.append("KEIHOR.A_SISNKAI_BK_RID, ");
        sb.append("KEIHOR.A_SISNKAI_SO_CD, ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID, ");
        sb.append("KAI.A_SISNKAI_NM, ");
        sb.append("KEIHOR.A_SISNJGSH_CD, ");
        sb.append("KEIHOR.A_SISNJGSH_RID, ");
        sb.append("JGSH.A_SISNJGSH_NM, ");
        sb.append("CENTER.A_KIKI_CD, ");
        sb.append("KEIHOR.A_RESIKEN_FLG, ");
        sb.append("KEIHOR.A_FLOOR_CD, ");
        sb.append("KEIHOR.A_FLOOR_NM, ");
        sb.append(SotiIfCdConstants.METALLIC + " A_SOTI_IF_CD, ");
        sb.append("CENTER.A_GOKI, ");
        sb.append("KEIHOR.A_UNIT_SU, ");
        sb.append("KEIHOR.A_KEIHODT_SBT, ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD, ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_NM, ");
        sb.append("KEIHOR.A_KYOYU_FLG, ");
        sb.append("KEIHOR.A_KEIHOU_CD, ");
        sb.append("KEIHOR.A_KEIHOU_NM, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_CD, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_NM, ");
        sb.append("KEIHOR.A_TAIOCYU_FLG, ");
        sb.append("KEIHOR.A_SIKEN_FLG, ");
        sb.append("KEIHOR.A_SINSETU_FLG, ");
        sb.append("KEIHOR.A_KEIHO_MSKC_FLG, ");
        sb.append("KEIHOR.A_TIDENMSKC_FLG, ");
        sb.append("KEIHOR.A_ENSIKEN_FLG, ");
        sb.append("KEIHOR.A_TUSHINC_FLG, ");
        sb.append("KEIHOR.A_HOUDEN_FLG, ");
        //CWK2-0014MA 追加開始
        sb.append("KEIHOR.A_BKEI_FLG, ");
        //CWK2-0014MA 追加終了
        sb.append("KAI.A_GYK_FLG, ");
        sb.append("KEIHOR.A_TIKITANSISBT_CD, ");
        sb.append("KEIHOR.A_KEISOKU_GID, ");
        sb.append("KEIHOR.A_MIKAKU_FLG, ");
        sb.append("KEIHOR.A_SHINDAN_G, ");
        sb.append("KEIHOR.A_YOKUKAISBT_CD ");

        sb.append("FROM ");
        sb.append("KEIHOR, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_CENTER_DIV CENTER, ");
        sb.append("E_SISNKAI KAI, ");
        sb.append("E_SISNJGSH JGSH ");

        sb.append("WHERE ");
        sb.append("KEIHOR.A_MB_FLG = " + MbFlgConstants.M + " AND ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("(KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BASE_ERROR + " OR ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MURE_COMM_ERROR + " ) AND ");
        sb.append("KEIHOR.A_KSOUCHI_RID = CENTER.A_CENTER_DIV_RID AND ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID = KAI.A_SISNKAI_RID AND ");
        sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID ");

        sb.append("UNION ");

        sb.append("SELECT ");
        sb.append(XFER_HINT + " ");
        sb.append("KEIHOR.A_KEIHO_ID, ");
        sb.append("KEIHOR.A_GEN_ID, ");
        sb.append("KEIHOR.A_RECV_ID, ");
        sb.append("KEIHOR.A_KHAFU_DT, ");
        sb.append("KEIHOR.A_HE_HU_FLG, ");
        sb.append("KEIHOR.A_MB_FLG, ");
        sb.append("KEIHOR.A_SITEN_CD, ");
        sb.append("KEIHOR.A_SITEN_RID, ");
        sb.append("KEIHOR.A_EIGYO_CD, ");
        sb.append("KEIHOR.A_EIGYO_RID, ");
        sb.append("KEIHOR.A_SC_CD, ");
        sb.append("KEIHOR.A_SC_RID, ");
        sb.append("KEIHOR.A_BILL_ID, ");
        sb.append("KEIHOR.A_BILL_RID, ");
        sb.append("KEIHOR.A_SOTI_ID, ");
        sb.append("KEIHOR.A_KSOUCHI_RID, ");
        sb.append("XFER.A_XFER_CNM A_SOT_NM1, ");
        sb.append("XFER.A_XFER_KNM A_SOT_NM2, ");
        sb.append("KEIHOR.A_SISNKAI_BK_RID, ");
        sb.append("KEIHOR.A_SISNKAI_SO_CD, ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID, ");
        sb.append("KAI.A_SISNKAI_NM, ");
        sb.append("KEIHOR.A_SISNJGSH_CD, ");
        sb.append("KEIHOR.A_SISNJGSH_RID, ");
        sb.append("JGSH.A_SISNJGSH_NM, ");
        sb.append("XFER.A_KIKI_CD, ");
        sb.append("KEIHOR.A_RESIKEN_FLG, ");
        sb.append("KEIHOR.A_FLOOR_CD, ");
        sb.append("KEIHOR.A_FLOOR_NM, ");
        sb.append(SotiIfCdConstants.METALLIC + " A_SOTI_IF_CD, ");
        sb.append("XFER.A_GOKI, ");
        sb.append("KEIHOR.A_UNIT_SU, ");
        sb.append("KEIHOR.A_KEIHODT_SBT, ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD, ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_NM, ");
        sb.append("KEIHOR.A_KYOYU_FLG, ");
        sb.append("KEIHOR.A_KEIHOU_CD, ");
        sb.append("KEIHOR.A_KEIHOU_NM, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_CD, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_NM, ");
        sb.append("KEIHOR.A_TAIOCYU_FLG, ");
        sb.append("KEIHOR.A_SIKEN_FLG, ");
        sb.append("KEIHOR.A_SINSETU_FLG, ");
        sb.append("KEIHOR.A_KEIHO_MSKC_FLG, ");
        sb.append("KEIHOR.A_TIDENMSKC_FLG, ");
        sb.append("KEIHOR.A_ENSIKEN_FLG, ");
        sb.append("KEIHOR.A_TUSHINC_FLG, ");
        sb.append("KEIHOR.A_HOUDEN_FLG, ");
        //CWK2-0014MA 追加開始
        sb.append("KEIHOR.A_BKEI_FLG, ");
        //CWK2-0014MA 追加終了
        sb.append("KAI.A_GYK_FLG, ");
        sb.append("KEIHOR.A_TIKITANSISBT_CD, ");
        sb.append("KEIHOR.A_KEISOKU_GID, ");
        sb.append("KEIHOR.A_MIKAKU_FLG, ");
        sb.append("KEIHOR.A_SHINDAN_G, ");
        sb.append("KEIHOR.A_YOKUKAISBT_CD ");

        sb.append("FROM ");
        sb.append("KEIHOR, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_XFER XFER, ");
        sb.append("E_SISNKAI KAI, ");
        sb.append("E_SISNJGSH JGSH ");

        sb.append("WHERE ");
        sb.append("KEIHOR.A_MB_FLG = " + MbFlgConstants.M + " AND ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("(KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.RE_COMM_ERROR + " OR ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BIZ_RGLT + " ) AND ");
        sb.append("KEIHOR.A_KSOUCHI_RID = XFER.A_XFER_RID AND ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID = KAI.A_SISNKAI_RID AND ");
        sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID ");

        sb.append("UNION ");

        sb.append("SELECT ");
        sb.append(XFERUNIT_HINT + " ");
        sb.append("KEIHOR.A_KEIHO_ID, ");
        sb.append("KEIHOR.A_GEN_ID, ");
        sb.append("KEIHOR.A_RECV_ID, ");
        sb.append("KEIHOR.A_KHAFU_DT, ");
        sb.append("KEIHOR.A_HE_HU_FLG, ");
        sb.append("KEIHOR.A_MB_FLG, ");
        sb.append("KEIHOR.A_SITEN_CD, ");
        sb.append("KEIHOR.A_SITEN_RID, ");
        sb.append("KEIHOR.A_EIGYO_CD, ");
        sb.append("KEIHOR.A_EIGYO_RID, ");
        sb.append("KEIHOR.A_SC_CD, ");
        sb.append("KEIHOR.A_SC_RID, ");
        sb.append("KEIHOR.A_BILL_ID, ");
        sb.append("KEIHOR.A_BILL_RID, ");
        sb.append("KEIHOR.A_SOTI_ID, ");
        sb.append("KEIHOR.A_KSOUCHI_RID, ");
        sb.append("XFERUNIT.A_XFERUNIT_CNM A_SOT_NM1, ");
        sb.append("XFERUNIT.A_XFERUNIT_KNM A_SOT_NM2, ");
        sb.append("KEIHOR.A_SISNKAI_BK_RID, ");
        sb.append("KEIHOR.A_SISNKAI_SO_CD, ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID, ");
        sb.append("KAI.A_SISNKAI_NM, ");
        sb.append("KEIHOR.A_SISNJGSH_CD, ");
        sb.append("KEIHOR.A_SISNJGSH_RID, ");
        sb.append("JGSH.A_SISNJGSH_NM, ");
        sb.append("XFERUNIT.A_KIKI_CD, ");
        sb.append("KEIHOR.A_RESIKEN_FLG, ");
        sb.append("KEIHOR.A_FLOOR_CD, ");
        sb.append("KEIHOR.A_FLOOR_NM, ");
        sb.append(SotiIfCdConstants.METALLIC + " A_SOTI_IF_CD, ");
        sb.append("XFERUNIT.A_GOKI, ");
        sb.append("KEIHOR.A_UNIT_SU, ");
        sb.append("KEIHOR.A_KEIHODT_SBT, ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD, ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_NM, ");
        sb.append("KEIHOR.A_KYOYU_FLG, ");
        sb.append("KEIHOR.A_KEIHOU_CD, ");
        sb.append("KEIHOR.A_KEIHOU_NM, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_CD, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_NM, ");
        sb.append("KEIHOR.A_TAIOCYU_FLG, ");
        sb.append("KEIHOR.A_SIKEN_FLG, ");
        sb.append("KEIHOR.A_SINSETU_FLG, ");
        sb.append("KEIHOR.A_KEIHO_MSKC_FLG, ");
        sb.append("KEIHOR.A_TIDENMSKC_FLG, ");
        sb.append("KEIHOR.A_ENSIKEN_FLG, ");
        sb.append("KEIHOR.A_TUSHINC_FLG, ");
        sb.append("KEIHOR.A_HOUDEN_FLG, ");
        //CWK2-0014MA 追加開始
        sb.append("KEIHOR.A_BKEI_FLG, ");
        //CWK2-0014MA 追加終了
        sb.append("KAI.A_GYK_FLG, ");
        sb.append("KEIHOR.A_TIKITANSISBT_CD, ");
        sb.append("KEIHOR.A_KEISOKU_GID, ");
        sb.append("KEIHOR.A_MIKAKU_FLG, ");
        sb.append("KEIHOR.A_SHINDAN_G, ");
        sb.append("KEIHOR.A_YOKUKAISBT_CD ");

        sb.append("FROM ");
        sb.append("KEIHOR, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_XFERUNIT XFERUNIT, ");
        sb.append("E_SISNKAI KAI, ");
        sb.append("E_SISNJGSH JGSH ");

        sb.append("WHERE ");
        sb.append("KEIHOR.A_MB_FLG = " + MbFlgConstants.M + " AND ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("(KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SLU_COMM_ERROR + " OR ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MLU_COMM_ERROR + " OR ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.FU_COMM_ERROR + " ) AND ");
        sb.append("KEIHOR.A_KSOUCHI_RID = XFERUNIT.A_XFERUNIT_RID AND ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID = KAI.A_SISNKAI_RID AND ");
        sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID ");

        sb.append("UNION ");

        sb.append("SELECT ");
        sb.append(KANNIRE_HINT + " ");
        sb.append("KEIHOR.A_KEIHO_ID, ");
        sb.append("KEIHOR.A_GEN_ID, ");
        sb.append("KEIHOR.A_RECV_ID, ");
        sb.append("KEIHOR.A_KHAFU_DT, ");
        sb.append("KEIHOR.A_HE_HU_FLG, ");
        sb.append("KEIHOR.A_MB_FLG, ");
        sb.append("KEIHOR.A_SITEN_CD, ");
        sb.append("KEIHOR.A_SITEN_RID, ");
        sb.append("KEIHOR.A_EIGYO_CD, ");
        sb.append("KEIHOR.A_EIGYO_RID, ");
        sb.append("KEIHOR.A_SC_CD, ");
        sb.append("KEIHOR.A_SC_RID, ");
        sb.append("KEIHOR.A_BILL_ID, ");
        sb.append("KEIHOR.A_BILL_RID, ");
        sb.append("KEIHOR.A_SOTI_ID, ");
        sb.append("KEIHOR.A_KSOUCHI_RID, ");
        sb.append("KANNIRE.A_KANNIRE_CNM A_SOT_NM1, ");
        sb.append("KANNIRE.A_KANNIRE_KNM A_SOT_NM2, ");
        sb.append("KEIHOR.A_SISNKAI_BK_RID, ");
        sb.append("KEIHOR.A_SISNKAI_SO_CD, ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID, ");
        sb.append("KAI.A_SISNKAI_NM, ");
        sb.append("KEIHOR.A_SISNJGSH_CD, ");
        sb.append("KEIHOR.A_SISNJGSH_RID, ");
        sb.append("JGSH.A_SISNJGSH_NM, ");
        sb.append("KANNIRE.A_KIKI_CD, ");
        sb.append("KEIHOR.A_RESIKEN_FLG, ");
        sb.append("KEIHOR.A_FLOOR_CD, ");
        sb.append("KEIHOR.A_FLOOR_NM, ");
        sb.append(SotiIfCdConstants.METALLIC + " A_SOTI_IF_CD, ");
        sb.append("KANNIRE.A_GOKI, ");
        sb.append("KEIHOR.A_UNIT_SU, ");
        sb.append("KEIHOR.A_KEIHODT_SBT, ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD, ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_NM, ");
        sb.append("KEIHOR.A_KYOYU_FLG, ");
        sb.append("KEIHOR.A_KEIHOU_CD, ");
        sb.append("KEIHOR.A_KEIHOU_NM, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_CD, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_NM, ");
        sb.append("KEIHOR.A_TAIOCYU_FLG, ");
        sb.append("KEIHOR.A_SIKEN_FLG, ");
        sb.append("KEIHOR.A_SINSETU_FLG, ");
        sb.append("KEIHOR.A_KEIHO_MSKC_FLG, ");
        sb.append("KEIHOR.A_TIDENMSKC_FLG, ");
        sb.append("KEIHOR.A_ENSIKEN_FLG, ");
        sb.append("KEIHOR.A_TUSHINC_FLG, ");
        sb.append("KEIHOR.A_HOUDEN_FLG, ");
        //CWK2-0014MA 追加開始
        sb.append("KEIHOR.A_BKEI_FLG, ");
        //CWK2-0014MA 追加終了
        sb.append("KAI.A_GYK_FLG, ");
        sb.append("KEIHOR.A_TIKITANSISBT_CD, ");
        sb.append("KEIHOR.A_KEISOKU_GID, ");
        sb.append("KEIHOR.A_MIKAKU_FLG, ");
        sb.append("KEIHOR.A_SHINDAN_G, ");
        sb.append("KEIHOR.A_YOKUKAISBT_CD ");

        sb.append("FROM ");
        sb.append("KEIHOR, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KANNIRE KANNIRE, ");
        sb.append("E_SISNKAI KAI, ");
        sb.append("E_SISNJGSH JGSH ");

        sb.append("WHERE ");
        sb.append("KEIHOR.A_MB_FLG = " + MbFlgConstants.BKUPRE + " AND ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD IN ( "
                + KeihoSibtCdConstants.CHANGE_GROUND + " , "
                + KeihoSibtCdConstants.COMM_TROUBLE + " ) AND ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD IN ( "
                + KeihoSistCdConstants.NON_SETUP + " , "
                + KeihoSistCdConstants.BKUPRE_COMM_ERROR + " ) AND ");
        sb.append("KEIHOR.A_KSOUCHI_RID = KANNIRE.A_KANNIRE_RID AND ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID = KAI.A_SISNKAI_RID AND ");
        sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID ");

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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo) throws SQLException {

        PublisherParameterBO bo = (PublisherParameterBO)ibo;

        int index = 1;
        ps.setString(index++, bo.getBillId());
        ps.setString(index++, bo.getBillId());
        ps.setString(index++, bo.getBillId());
        ps.setString(index++, bo.getBillId());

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
        ResultSetWrap rsWrap = new ResultSetWrap(rs);

        while (rs.next()) {

            AlarmHistoryBO row = new AlarmHistoryBO();

            row.setKeihoId(rs.getLong("A_KEIHO_ID"));
            row.setGenId(rs.getLong("A_GEN_ID"));
            row.setRecvId(rs.getLong("A_RECV_ID"));
            row.setKhafuDt(rs.getTimestamp("A_KHAFU_DT"));
            row.setHeHuFlg(rs.getInt("A_HE_HU_FLG"));
            row.setMbFlg(rs.getInt("A_MB_FLG"));
            row.setSitenCd(rs.getInt("A_SITEN_CD"));
            row.setSitenHistoryId(rs.getLong("A_SITEN_RID"));
            row.setEigyoCd(rs.getInt("A_EIGYO_CD"));
            row.setEigyoHistoryId(rs.getLong("A_EIGYO_RID"));
            row.setScCd(rs.getInt("A_SC_CD"));
            row.setScHistoryId(rs.getLong("A_SC_RID"));
            row.setBillId(rs.getString("A_BILL_ID"));
            row.setBillHistoryId(rs.getLong("A_BILL_RID"));
            row.setSotiId(rs.getString("A_SOTI_ID"));
            row.setSotiHistoryId(rs.getLong("A_KSOUCHI_RID"));
            row.setSotNm1(rs.getString("A_SOT_NM1"));
            row.setSotNm2(rs.getString("A_SOT_NM2"));
            row.setKSisnkaiHistoryId(rs.getLong("A_SISNKAI_BK_RID"));
            row.setSSisnkaiCd(rs.getInt("A_SISNKAI_SO_CD"));
            row.setSSisnkaiHistoryId(rs.getLong("A_SISNKAI_SO_RID"));
            row.setSSisnkaiNm(rs.getString("A_SISNKAI_NM"));
            row.setSisnjgshCd(rs.getInt("A_SISNJGSH_CD"));
            row.setSisnjgshHistoryId(rs.getLong("A_SISNJGSH_RID"));
            row.setSisnjgshNm(rs.getString("A_SISNJGSH_NM"));
            row.setKikiCd(rs.getLong("A_KIKI_CD"));
            row.setResikenFlg(rs.getInt("A_RESIKEN_FLG"));
            row.setFloorCd(rs.getInt("A_FLOOR_CD"));
            row.setFloorNm(rs.getString("A_FLOOR_NM"));
            row.setSotiIfCd(rs.getInt("A_SOTI_IF_CD"));
            row.setGoki(rs.getInt("A_GOKI"));
            row.setUnitSu(rsWrap.getIntNull("A_UNIT_SU"));
            row.setKeihodtSbt(rs.getInt("A_KEIHODT_SBT"));
            row.setKeihoSibtCd(rs.getInt("A_KEIHO_SIBT_CD"));
            row.setKeihoSistCd(rs.getInt("A_KEIHO_SIST_CD"));
            row.setKeihousbtCd(rs.getInt("A_KEIHOUSBT_CD"));
            row.setKeihousbtNm(rs.getString("A_KEIHOUSBT_NM"));
            row.setKyoyuFlg(rs.getInt("A_KYOYU_FLG"));
            row.setKeihouCd(rs.getInt("A_KEIHOU_CD"));
            row.setKeihouNm(rs.getString("A_KEIHOU_NM"));
            //CWK2-0313PT2 修正開始
//          row.setTaioubunruiCd(rs.getInt("A_TAIOUBUNRUI_CD"));
            row.setTaioubunruiCd(rsWrap.getIntNull("A_TAIOUBUNRUI_CD"));
            //CWK2-0313PT2 修正終了
            row.setTaioubunruiNm(rs.getString("A_TAIOUBUNRUI_NM"));
            row.setTaiocyuFlg(rs.getInt("A_TAIOCYU_FLG"));
            row.setSikenFlg(rs.getInt("A_SIKEN_FLG"));
            row.setSinsetuFlg(rs.getInt("A_SINSETU_FLG"));
            row.setKeihoMskcFlg(rs.getInt("A_KEIHO_MSKC_FLG"));
            row.setTidenmskcFlg(rs.getInt("A_TIDENMSKC_FLG"));
            row.setEnsikenFlg(rs.getInt("A_ENSIKEN_FLG"));
            row.setTushincFlg(rs.getInt("A_TUSHINC_FLG"));
            row.setHoudenFlg(rs.getInt("A_HOUDEN_FLG"));
            //CWK2-0014MA 追加開始
            row.setBkeiFlg(rs.getInt("A_BKEI_FLG"));
            //CWK2-0014MA 追加終了
            row.setGykFlg(rs.getInt("A_GYK_FLG"));
            row.setTikitansisbtCd(rs.getInt("A_TIKITANSISBT_CD"));
            row.setKeisokuGid(rs.getLong("A_KEISOKU_GID"));
            row.setMikakuFlg(rs.getInt("A_MIKAKU_FLG"));
            row.setShindanG(rs.getString("A_SHINDAN_G"));
            row.setYokukaisbtCd(rs.getInt("A_YOKUKAISBT_CD"));

            if (MHH.isDebug()) {
                MHH.debug(row.toString());
            }

            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: SelectKeihorPrimeOpcConfirmGenDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */