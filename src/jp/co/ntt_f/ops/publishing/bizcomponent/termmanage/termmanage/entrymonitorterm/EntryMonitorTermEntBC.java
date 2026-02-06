package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.entrymonitorterm;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
//CWK2-0176MA 削除行
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.entrymonitorterm.EntryMonitorTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.common.constants.InitLoadKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;

/**
 * <p>[概 要] 監視端末登録処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] CWK2-0176MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 * @author 2006/09/26 重井 真 CWK2-0176MA 故障対応
 */
public final class EntryMonitorTermEntBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EntryMonitorTermEntBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ENTRY_MONITOR_TERM_ENT_BC";

    /**
     * 端末状態フラグです。
     */
    private static final int TERM_STATE_FLAG = 3;

    /**
     * 個別監視フラグです。
     */
    private static final int TERM_KANSI_FLG = 2;

    /**
     * 予備端末ＩＤです。
     */
    private static final String SPARE_TERM_ID = " ";

    /**
     * ユーザーＩＤです。
     */
    private static final String TERM_USER_ID = "";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EntryMonitorTermEntBC.class);

    /**
     * ヒント句(SELECT)です。
     */
    private String hintSelComment = DBUtil.createSelHintComment("EntryMonitorTermEntBC");

    /**
     * ヒント句(INSERT)です。
     */
    private String hintInsComment = DBUtil.createInsHintComment("EntryMonitorTermEntBC");

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     */
    public EntryMonitorTermEntBC(BusinessComponentContext newContext) {
        super(newContext);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        EntryMonitorTermBO monitorBo = new EntryMonitorTermBO();

        try {

            if (MHH.isDebug()) {
                MHH.debug("ENTRY_MONITOR_TERM_BC 監視端末登録処理 :");
            }

            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractCsMessage reqAbstractCsMessage = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            monitorBo = (EntryMonitorTermBO)reqAbstractCsMessage;

            if (reqAbstractCsMessage != null) {
                monitorBo.setUserId(reqAbstractCsMessage.getUserId());
            }

            // 監視端末登録処理
            SelectClause selClause = new SelectClause();
            InsertClause insClause = new InsertClause();
            WhereClause whereClause = new WhereClause();
            HintClause hintClauseSel = new HintClause();
            HintClause hintClauseIns = new HintClause();

            // 端末管理重複チェック
            selClause.clear();
            whereClause.clear();
            hintClauseSel.clear();
            hintClauseSel.setComment(hintSelComment);

            selClause.column("A_TERM_SBT_ID");
            whereClause.stringColumn("A_IP_ADDRESS").equal(monitorBo.getIpAddress());
            whereClause.intColumn("A_USERKBN_CD").equal(UserDivCdConstants.REGULATION_TERMINAL_USER);

            int num = ((List)SimpleSQLExecuter
                    .select(conn, "E_TERM", selClause, whereClause, hintClauseSel)).size();

            whereClause.clear();
            whereClause.stringColumn("A_IP_ADDRESS").equal(monitorBo.getIpAddress());
            whereClause.intColumn("A_USERKBN_CD").equal(UserDivCdConstants.MONITORING_TERMINAL_USER);

            num += ((List)SimpleSQLExecuter
                    .select(conn, "E_TERM", selClause, whereClause, hintClauseSel)).size();

            if (num > 0) {
                // 同一IPアドレスが登録されていた場合
                EntryMonitorTermBO res = new EntryMonitorTermBO();
                res = monitorBo;
                res.setDialogMessageId("CB03017");
                res.setDialogMessage(MessageHandlerUtil.getMessage("CB03017"));
                res.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                //CWK2-0176MA 削除行
                //writeFatalLog(res);
                throw new EscapeBusinessComponentException();
            }

            hintClauseIns.clear();
            hintClauseIns.setComment(hintInsComment);
            insClause.clear();
            // 登録するカラムをセット
            // 端末管理識別ＩＤ
            insClause.longColumn("A_TERM_SBT_ID")
                .setValue(OracleSequenceGenerator.nextLongValue(conn, "A_TERM_SBT_ID_SEQ"));
            // 端末管理ＩＤ
            insClause.stringColumn("A_TERM_ID")
                .setValue(PublishingUtil.getZeroFillIpaddress(monitorBo.getTermManageId()));
            // 端末名称
            insClause.stringColumn("A_TERM_NM").setValue(monitorBo.getTermName());
            // ユーザー区分ＣＤ
            insClause.intColumn("A_USERKBN_CD").setValue(UserDivCdConstants.MONITORING_TERMINAL_USER);
            // 監視端末種別ＣＤ
            insClause.intColumn("A_KTERM_SBT").setValue(monitorBo.getMonitorTermKindCd().intValue());
            // ＩＰアドレス
            insClause.stringColumn("A_IP_ADDRESS").setValue(monitorBo.getIpAddress());
            // 予備端末管理ＩＤ
            insClause.stringColumn("A_YOBI_TERM_ID").setValue(SPARE_TERM_ID);
            // 個別監視フラグ
            insClause.intColumn("A_KANSI_FLG").setValue(TERM_KANSI_FLG);
            // 端末状態フラグ
            insClause.intColumn("A_TERM_POS_CD").setValue(TERM_STATE_FLAG);
            // 初期ロード区分
            insClause.intColumn("A_INIT_LOAD_KBN_CD").setValue(InitLoadKbnCdConstants.DIFFERENCE);
            // ユーザーＩＤ
            insClause.stringColumn("A_USER_ID").setValue(TERM_USER_ID);
            // レコード更新日時
            insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            // レコード更新者
            insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqAbstractCsMessage.getPersonalUserId());

            // INSERT
            SimpleSQLExecuter.insert(conn, "E_TERM", insClause, hintClauseIns);
            //返信用電文のセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, monitorBo);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0176MA 対応により削除。</p>
     * @param bo 共有オブジェクト格納オブジェクト
     */
//    private void writeFatalLog(EntryMonitorTermBO bo) {
//        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(bo.getPersonalUserId());
//        logHelper.setMessageId(bo.getDialogMessageId());
//        logHelper.writeLog();
//    }

}

/*
 * $Log: EntryMonitorTermEntBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
