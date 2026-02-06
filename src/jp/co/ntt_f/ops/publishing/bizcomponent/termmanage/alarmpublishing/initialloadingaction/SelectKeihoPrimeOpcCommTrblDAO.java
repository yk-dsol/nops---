package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
//CWK2-0313PT2 追加開始
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
//CWK2-0313PT2 追加終了
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 発生中警報エンティティから通常運用時の自OPC内の発生中警報(通信異常)を取得するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/12/13 CWK2-0290PT 対応。
 *            2005/12/14 CWK2-0286PT 対応。
 *            2006/05/09 CWK2-0147SI4 対応。
 *            2006/07/06 CWK2-0313PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @author 2006/05/09 西田 淳 CWK2-0147SI4 バグ修正
 * @author 2006/07/06 上間 祐芳 CWK2-0313PT2 バグ修正
 * @see AbstractSelectDAO
 */
public final class SelectKeihoPrimeOpcCommTrblDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectKeihoPrimeOpcCommTrblDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SelectKeihoPrimeOpcCommTrblDAO";

    /**
     * センタ接続装置用ヒント句です。
     */
    private static final String CENTER_HINT =
        DBUtil.createSelHint("ORDERED USE_NL(KEIHO,SC,CENTER,KAI,JGSH)", CLASS_NAME);

    /**
     * 情報転送装置用ヒント句です。
     */
    private static final String XFER_HINT =
        DBUtil.createSelHint("ORDERED USE_NL(KEIHO,SC,XFER,KAI,JGSH)", CLASS_NAME);

    /**
     * 情報転送装置ユニット用ヒント句です。
     */
    private static final String XFERUNIT_HINT =
        DBUtil.createSelHint("ORDERED USE_NL(KEIHO,SC,XFERUNIT,KAI,JGSH)", CLASS_NAME);

    /**
     * 簡易ＲＥ用ヒント句です。
     */
    private static final String KANNIRE_HINT =
        DBUtil.createSelHint("ORDERED USE_NL(KEIHO,SC,KANNIRE,KAI,JGSH)", CLASS_NAME);

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUNCTION_NAME = "自OPC内発生中警報検索(通信異常)処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SelectKeihoPrimeOpcCommTrblDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectKeihoPrimeOpcCommTrblDAO(String newUserId) {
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

        sb.append("SELECT ");
        sb.append(CENTER_HINT + " ");
        sb.append("KEIHO.A_KEIHO_ID, ");
        sb.append("KEIHO.A_KHATU_DT, ");
        sb.append("KEIHO.A_MB_FLG, ");
        sb.append("KEIHO.A_SOTI_ID, ");
        sb.append("CENTER.A_CENTER_DIV_C_NM A_SOT_NM1, ");
        sb.append("CENTER.A_CENTER_DIV_K_NM A_SOT_NM2, ");
        sb.append("CENTER.A_SISNKAI_CD, ");
        sb.append("KAI.A_SISNKAI_NM, ");
        sb.append("CENTER.A_SISNJGSH_CD, ");
        sb.append("JGSH.A_SISNJGSH_NM, ");
        sb.append("CENTER.A_KIKI_CD, ");

        sb.append("DECODE( ");
        sb.append("(SELECT ");
        sb.append("COUNT (KEIHO.A_KEIHO_ID) ");
        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHO KEIHO_RE, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_XFER XFER ");
        sb.append("WHERE ");
// CWK2-0147SI4 修正行
//        sb.append("KEIHO.A_XFER_ID = XFER.A_XFER_ID AND ");
        sb.append("KEIHO.A_SOTI_ID = XFER.A_XFER_ID AND ");
        sb.append("XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("XFER.A_XFER_ID = KEIHO_RE.A_SOTI_ID AND ");
        sb.append("KEIHO_RE.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.RE_TESTING + "), ");
        sb.append("0, 0, 1) A_RESIKEN_FLG, ");

        sb.append("KEIHO.A_FLOOR_CD, ");
        sb.append("KEIHO.A_FLOOR_NM, ");
        sb.append("CENTER.A_GOKI, ");
        sb.append("KEIHO.A_KEIHODT_SBT, ");
        sb.append("KEIHO.A_KEIHO_SIBT_CD, ");
        sb.append("KEIHO.A_KEIHO_SIST_CD, ");
        sb.append("KEIHO.A_KEIHOUSBT_CD, ");
        sb.append("KEIHO.A_KEIHOUSBT_NM, ");
        sb.append("KEIHO.A_KYOYU_FLG, ");
        sb.append("KEIHO.A_KEIHOU_CD, ");
        sb.append("KEIHO.A_KEIHOU_NM, ");
        sb.append("KEIHO.A_TAIOUBUNRUI_CD, ");
        sb.append("KEIHO.A_TAIOUBUNRUI_NM, ");

        sb.append("DECODE( ");
        sb.append("(SELECT ");
        sb.append("COUNT(KEIHO.A_KEIHO_ID) ");
        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHO KEIHO_DT ");
        sb.append("WHERE ");
        sb.append("KEIHO_DT.A_SOTI_ID = KEIHO.A_SOTI_ID AND ");
        sb.append("KEIHO_DT.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.DT + "), ");
        sb.append("0, 0, 1) A_SIKEN_FLG, ");

        sb.append(SinsetuFlgConstants.FLAG_OFF + " A_SINSETU_FLG, ");
        sb.append("KEIHO.A_KEIHO_MSKC_FLG, ");
        sb.append("KEIHO.A_TIDENMSKC_FLG, ");
        sb.append("KEIHO.A_ENSIKEN_FLG, ");
        sb.append("KEIHO.A_TUSHINC_FLG, ");
        sb.append("KEIHO.A_HOUDEN_FLG, ");
        sb.append("KAI.A_GYK_FLG, ");
        sb.append("KEIHO.A_TIKITANSISBT_CD, ");
        sb.append("KEIHO.A_KEISOKU_GID, ");
        sb.append("KEIHO.A_SHINDAN_G ");

        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHO KEIHO, ");
        sb.append("E_SC SC, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_CENTER_DIV CENTER, ");
        sb.append("E_SISNKAI KAI, ");
        sb.append("E_SISNJGSH JGSH ");

        sb.append("WHERE ");
        sb.append("KEIHO.A_BILL_ID = ? AND ");
        sb.append("KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("(KEIHO.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BASE_ERROR + " OR ");
        sb.append("KEIHO.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MURE_COMM_ERROR + " ) AND ");
        sb.append("KEIHO.A_SC_CD = SC.A_SC_CD AND ");
        sb.append("SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("KEIHO.A_SOTI_ID = CENTER.A_CENTER_DIV_ID AND ");
        sb.append("CENTER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("CENTER.A_SISNKAI_CD = KAI.A_SISNKAI_CD AND ");
        sb.append("KAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("CENTER.A_SISNJGSH_CD = JGSH.A_SISNJGSH_CD AND ");
        sb.append("JGSH.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        sb.append("UNION ");

        sb.append("SELECT ");
        sb.append(XFER_HINT + " ");
        sb.append("KEIHO.A_KEIHO_ID, ");
        sb.append("KEIHO.A_KHATU_DT, ");
        sb.append("KEIHO.A_MB_FLG, ");
        sb.append("KEIHO.A_SOTI_ID, ");
        sb.append("XFER.A_XFER_CNM A_SOT_NM1, ");
        sb.append("XFER.A_XFER_KNM A_SOT_NM2, ");
        sb.append("XFER.A_SISNKAI_CD, ");
        sb.append("KAI.A_SISNKAI_NM, ");
        sb.append("XFER.A_SISNJGSH_CD, ");
        sb.append("JGSH.A_SISNJGSH_NM, ");
        sb.append("XFER.A_KIKI_CD, ");

        sb.append("DECODE( ");
        sb.append("(SELECT ");
        sb.append("COUNT (KEIHO.A_KEIHO_ID) ");
        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHO KEIHO_RE, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_XFER XFER ");
        sb.append("WHERE ");
        sb.append("KEIHO.A_XFER_ID = XFER.A_XFER_ID AND ");
        sb.append("XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("XFER.A_XFER_ID = KEIHO_RE.A_SOTI_ID AND ");
        sb.append("KEIHO_RE.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.RE_TESTING + "), ");
        sb.append("0, 0, 1) A_RESIKEN_FLG, ");

        sb.append("KEIHO.A_FLOOR_CD, ");
        sb.append("KEIHO.A_FLOOR_NM, ");
        sb.append("XFER.A_GOKI, ");
        sb.append("KEIHO.A_KEIHODT_SBT, ");
        sb.append("KEIHO.A_KEIHO_SIBT_CD, ");
        sb.append("KEIHO.A_KEIHO_SIST_CD, ");
        sb.append("KEIHO.A_KEIHOUSBT_CD, ");
        sb.append("KEIHO.A_KEIHOUSBT_NM, ");
        sb.append("KEIHO.A_KYOYU_FLG, ");
        sb.append("KEIHO.A_KEIHOU_CD, ");
        sb.append("KEIHO.A_KEIHOU_NM, ");
        sb.append("KEIHO.A_TAIOUBUNRUI_CD, ");
        sb.append("KEIHO.A_TAIOUBUNRUI_NM, ");

        sb.append("DECODE( ");
        sb.append("(SELECT ");
        sb.append("COUNT(KEIHO.A_KEIHO_ID) ");
        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHO KEIHO_DT ");
        sb.append("WHERE ");
        sb.append("KEIHO_DT.A_SOTI_ID = KEIHO.A_SOTI_ID AND ");
        sb.append("KEIHO_DT.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.DT + "), ");
        sb.append("0, 0, 1) A_SIKEN_FLG, ");

        sb.append(SinsetuFlgConstants.FLAG_OFF + " A_SINSETU_FLG, ");
        sb.append("KEIHO.A_KEIHO_MSKC_FLG, ");
        sb.append("KEIHO.A_TIDENMSKC_FLG, ");
        sb.append("KEIHO.A_ENSIKEN_FLG, ");
        sb.append("KEIHO.A_TUSHINC_FLG, ");
        sb.append("KEIHO.A_HOUDEN_FLG, ");
        sb.append("KAI.A_GYK_FLG, ");
        sb.append("KEIHO.A_TIKITANSISBT_CD, ");
        sb.append("KEIHO.A_KEISOKU_GID, ");
        sb.append("KEIHO.A_SHINDAN_G ");

        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHO KEIHO, ");
        sb.append("E_SC SC, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_XFER XFER, ");
        sb.append("E_SISNKAI KAI, ");
        sb.append("E_SISNJGSH JGSH ");

        sb.append("WHERE ");
        sb.append("KEIHO.A_BILL_ID = ? AND ");
        sb.append("KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("(KEIHO.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.RE_COMM_ERROR + " OR ");
        sb.append("KEIHO.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BIZ_RGLT + ") AND ");
        sb.append("KEIHO.A_SC_CD = SC.A_SC_CD AND ");
        sb.append("SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("KEIHO.A_SOTI_ID = XFER.A_XFER_ID AND ");
        sb.append("XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("XFER.A_SISNKAI_CD = KAI.A_SISNKAI_CD AND ");
        sb.append("KAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("XFER.A_SISNJGSH_CD = JGSH.A_SISNJGSH_CD AND ");
        sb.append("JGSH.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        sb.append("UNION ");

        sb.append("SELECT ");
        sb.append(XFERUNIT_HINT + " ");
        sb.append("KEIHO.A_KEIHO_ID, ");
        sb.append("KEIHO.A_KHATU_DT, ");
        sb.append("KEIHO.A_MB_FLG, ");
        sb.append("KEIHO.A_SOTI_ID, ");
        sb.append("XFERUNIT.A_XFERUNIT_CNM A_SOT_NM1, ");
        sb.append("XFERUNIT.A_XFERUNIT_KNM A_SOT_NM2, ");
        sb.append("XFERUNIT.A_SISNKAI_CD, ");
        sb.append("KAI.A_SISNKAI_NM, ");
        sb.append("XFERUNIT.A_SISNJGSH_CD, ");
        sb.append("JGSH.A_SISNJGSH_NM, ");
        sb.append("XFERUNIT.A_KIKI_CD, ");

        sb.append("DECODE( ");
        sb.append("(SELECT ");
        sb.append("COUNT (KEIHO.A_KEIHO_ID) ");
        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHO KEIHO_RE, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_XFER XFER ");
        sb.append("WHERE ");
        sb.append("KEIHO.A_XFER_ID = XFER.A_XFER_ID AND ");
        sb.append("XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("XFER.A_XFER_ID = KEIHO_RE.A_SOTI_ID AND ");
        sb.append("KEIHO_RE.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.RE_TESTING + "), ");
        sb.append("0, 0, 1) A_RESIKEN_FLG, ");

        sb.append("KEIHO.A_FLOOR_CD, ");
        sb.append("KEIHO.A_FLOOR_NM, ");
        sb.append("XFERUNIT.A_GOKI, ");
        sb.append("KEIHO.A_KEIHODT_SBT, ");
        sb.append("KEIHO.A_KEIHO_SIBT_CD, ");
        sb.append("KEIHO.A_KEIHO_SIST_CD, ");
        sb.append("KEIHO.A_KEIHOUSBT_CD, ");
        sb.append("KEIHO.A_KEIHOUSBT_NM, ");
        sb.append("KEIHO.A_KYOYU_FLG, ");
        sb.append("KEIHO.A_KEIHOU_CD, ");
        sb.append("KEIHO.A_KEIHOU_NM, ");
        sb.append("KEIHO.A_TAIOUBUNRUI_CD, ");
        sb.append("KEIHO.A_TAIOUBUNRUI_NM, ");

        sb.append("DECODE( ");
        sb.append("(SELECT ");
        sb.append("COUNT(KEIHO.A_KEIHO_ID) ");
        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHO KEIHO_DT ");
        sb.append("WHERE ");
        sb.append("KEIHO_DT.A_SOTI_ID = KEIHO.A_SOTI_ID AND ");
        sb.append("KEIHO_DT.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.DT + "), ");
        sb.append("0, 0, 1) A_SIKEN_FLG, ");

        sb.append(SinsetuFlgConstants.FLAG_OFF + " A_SINSETU_FLG, ");
        sb.append("KEIHO.A_KEIHO_MSKC_FLG, ");
        sb.append("KEIHO.A_TIDENMSKC_FLG, ");
        sb.append("KEIHO.A_ENSIKEN_FLG, ");
        sb.append("KEIHO.A_TUSHINC_FLG, ");
        sb.append("KEIHO.A_HOUDEN_FLG, ");
        sb.append("KAI.A_GYK_FLG, ");
        sb.append("KEIHO.A_TIKITANSISBT_CD, ");
        sb.append("KEIHO.A_KEISOKU_GID, ");
        sb.append("KEIHO.A_SHINDAN_G ");

        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHO KEIHO, ");
        sb.append("E_SC SC, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_XFERUNIT XFERUNIT, ");
        sb.append("E_SISNKAI KAI, ");
        sb.append("E_SISNJGSH JGSH ");

        sb.append("WHERE ");
        sb.append("KEIHO.A_BILL_ID = ? AND ");
        sb.append("KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("(KEIHO.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SLU_COMM_ERROR + " OR ");
        sb.append("KEIHO.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MLU_COMM_ERROR + " OR ");
        sb.append("KEIHO.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.FU_COMM_ERROR + ") AND ");
        sb.append("KEIHO.A_SC_CD = SC.A_SC_CD AND ");
        sb.append("SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("KEIHO.A_SOTI_ID = XFERUNIT.A_XFERUNIT_ID AND ");
        sb.append("XFERUNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("XFERUNIT.A_SISNKAI_CD = KAI.A_SISNKAI_CD AND ");
        sb.append("KAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("XFERUNIT.A_SISNJGSH_CD = JGSH.A_SISNJGSH_CD AND ");
        sb.append("JGSH.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        sb.append("UNION ");

        sb.append("SELECT ");
        sb.append(KANNIRE_HINT + " ");
        sb.append("KEIHO.A_KEIHO_ID, ");
        sb.append("KEIHO.A_KHATU_DT, ");
        sb.append("KEIHO.A_MB_FLG, ");
        sb.append("KEIHO.A_SOTI_ID, ");
        sb.append("KANNIRE.A_KANNIRE_CNM A_SOT_NM1, ");
        sb.append("KANNIRE.A_KANNIRE_KNM A_SOT_NM2, ");
        sb.append("KANNIRE.A_SISNKAI_CD, ");
        sb.append("KAI.A_SISNKAI_NM, ");
        sb.append("KANNIRE.A_SISNJGSH_CD, ");
        sb.append("JGSH.A_SISNJGSH_NM, ");
        sb.append("KANNIRE.A_KIKI_CD, ");
        sb.append(ReSikenFlgConstants.FLAG_OFF + " A_RESIKEN_FLG, ");
        sb.append("KEIHO.A_FLOOR_CD, ");
        sb.append("KEIHO.A_FLOOR_NM, ");
        sb.append("KANNIRE.A_GOKI, ");
        sb.append("KEIHO.A_KEIHODT_SBT, ");
        sb.append("KEIHO.A_KEIHO_SIBT_CD, ");
        sb.append("KEIHO.A_KEIHO_SIST_CD, ");
        sb.append("KEIHO.A_KEIHOUSBT_CD, ");
        sb.append("KEIHO.A_KEIHOUSBT_NM, ");
        sb.append("KEIHO.A_KYOYU_FLG, ");
        sb.append("KEIHO.A_KEIHOU_CD, ");
        sb.append("KEIHO.A_KEIHOU_NM, ");
        sb.append("KEIHO.A_TAIOUBUNRUI_CD, ");
        sb.append("KEIHO.A_TAIOUBUNRUI_NM, ");

        sb.append("DECODE( ");
        sb.append("(SELECT ");
        sb.append("COUNT(KEIHO.A_KEIHO_ID) ");
        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHO KEIHO_DT ");
        sb.append("WHERE ");
        sb.append("KEIHO_DT.A_SOTI_ID = KEIHO.A_SOTI_ID AND ");
        sb.append("KEIHO_DT.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.DT + "), ");
        sb.append("0, 0, 1) A_SIKEN_FLG, ");

        sb.append(SinsetuFlgConstants.FLAG_OFF + " A_SINSETU_FLG, ");
        sb.append("KEIHO.A_KEIHO_MSKC_FLG, ");
        sb.append("KEIHO.A_TIDENMSKC_FLG, ");
        sb.append("KEIHO.A_ENSIKEN_FLG, ");
        sb.append("KEIHO.A_TUSHINC_FLG, ");
        sb.append("KEIHO.A_HOUDEN_FLG, ");
        sb.append("KAI.A_GYK_FLG, ");
        sb.append("KEIHO.A_TIKITANSISBT_CD, ");
        sb.append("KEIHO.A_KEISOKU_GID, ");
        sb.append("KEIHO.A_SHINDAN_G ");

        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHO KEIHO, ");
        sb.append("E_SC SC, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KANNIRE KANNIRE, ");
        sb.append("E_SISNKAI KAI, ");
        sb.append("E_SISNJGSH JGSH ");

        sb.append("WHERE ");
        sb.append("KEIHO.A_BILL_ID = ? AND ");
        sb.append("KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("KEIHO.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BKUPRE_COMM_ERROR + " AND ");
        sb.append("KEIHO.A_SC_CD = SC.A_SC_CD AND ");
        sb.append("SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("KEIHO.A_SOTI_ID = KANNIRE.A_KANNIRE_ID AND ");
        sb.append("KANNIRE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("KANNIRE.A_SISNKAI_CD = KAI.A_SISNKAI_CD AND ");
        sb.append("KAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("KANNIRE.A_SISNJGSH_CD = JGSH.A_SISNJGSH_CD AND ");
        sb.append("JGSH.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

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
        //CWK2-0313PT2 追加開始
        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        //CWK2-0313PT2 追加終了

        while (rs.next()) {

            AlarmDetailBO row = new AlarmDetailBO();

            row.setGenId(rs.getLong("A_KEIHO_ID"));
            row.setKhafuDt(rs.getTimestamp("A_KHATU_DT"));
            row.setMbFlg(rs.getInt("A_MB_FLG"));
            row.setSotiId(rs.getString("A_SOTI_ID"));
            row.setSotNm1(rs.getString("A_SOT_NM1"));
            row.setSotNm2(rs.getString("A_SOT_NM2"));
            row.setSSisnkaiCd(rs.getInt("A_SISNKAI_CD"));
            row.setSSisnkaiNm(rs.getString("A_SISNKAI_NM"));
            row.setSisnjgshCd(rs.getInt("A_SISNJGSH_CD"));
            row.setSisnjgshNm(rs.getString("A_SISNJGSH_NM"));
            row.setKikiCd(rs.getLong("A_KIKI_CD"));
            row.setResikenFlg(rs.getInt("A_RESIKEN_FLG"));
            row.setFloorCd(rs.getInt("A_FLOOR_CD"));
            row.setFloorNm(rs.getString("A_FLOOR_NM"));
            row.setSotiIfCd(SotiIfCdConstants.METALLIC);
            row.setGoki(rs.getInt("A_GOKI"));
            row.setUnitSu(NullValueConstants.INT_NULL);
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
            row.setSikenFlg(rs.getInt("A_SIKEN_FLG"));
            row.setSinsetuFlg(rs.getInt("A_SINSETU_FLG"));
            row.setKeihoMskcFlg(rs.getInt("A_KEIHO_MSKC_FLG"));
            row.setTidenmskcFlg(rs.getInt("A_TIDENMSKC_FLG"));
            row.setEnsikenFlg(rs.getInt("A_ENSIKEN_FLG"));
            row.setTushincFlg(rs.getInt("A_TUSHINC_FLG"));
            row.setHoudenFlg(rs.getInt("A_HOUDEN_FLG"));
            row.setGykFlg(rs.getInt("A_GYK_FLG"));
            row.setTikitansisbtCd(rs.getInt("A_TIKITANSISBT_CD"));
            row.setKeisokuGid(rs.getLong("A_KEISOKU_GID"));
            row.setShindanG(rs.getString("A_SHINDAN_G"));

            if (MHH.isDebug()) {
                MHH.debug(row.toString());
            }

            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: SelectKeihoPrimeOpcCommTrblDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */