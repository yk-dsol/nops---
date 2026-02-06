package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.entrymonitorterm;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.entrymonitorterm.EntryMonitorTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視端末名更新処理ビジネストランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 */
public final class EntryMonitorTermUpdNmBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EntryMonitorTermUpdNmBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ENTRY_MONITOR_TERM_UPD_NM_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EntryMonitorTermUpdNmBC.class);

    /**
     * ヒント句(UPDATE)です。
     */
    private String hintComment = DBUtil.createUpdHintComment("EntryMonitorTermUpdNmBC");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     */
    public EntryMonitorTermUpdNmBC(BusinessComponentContext newContext) {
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

        try {
            if (MHH.isDebug()) {
                MHH.debug("ENTRY_MONITOR_TERM_UPD_NM BC 監視端末名更新処理:");
            }
            UpdateClause updClause = new UpdateClause();
            HintClause hintClause = new HintClause();
            WhereClause whereClause = new WhereClause();
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            // 電文返信用BOの作成
            EntryMonitorTermBO monitorBo = new EntryMonitorTermBO();
            monitorBo = (EntryMonitorTermBO)req;

            if (req != null) {
                monitorBo.setUserId(req.getUserId());
            }
            // 監視端末名更新
            whereClause.clear();
            updClause.clear();
            hintClause.clear();
            hintClause.setComment(hintComment);
            updClause.stringColumn("A_TERM_NM").setValue(monitorBo.getTermName());
            updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(monitorBo.getPersonalUserId());
            // 条件を設定
            whereClause.intColumn("A_USERKBN_CD").equal(monitorBo.getTermKindCd().intValue());
            whereClause.stringColumn("A_TERM_ID").equal(monitorBo.getTermManageId());
            // UPDATE
            SimpleSQLExecuter.update(conn, "E_TERM", updClause, whereClause, hintClause, true);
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
}

/*
 * $Log: EntryMonitorTermUpdNmBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
