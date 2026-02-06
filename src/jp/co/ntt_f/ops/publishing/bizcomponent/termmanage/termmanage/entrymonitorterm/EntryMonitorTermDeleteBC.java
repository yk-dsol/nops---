package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.entrymonitorterm;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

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
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.entrymonitorterm.EntryMonitorTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;

/**
 * <p>[概 要] 監視端末削除機能ビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 */
public final class EntryMonitorTermDeleteBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EntryMonitorTermDeleteBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ENTRY_MONITOR_TERM_DELETE_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EntryMonitorTermDeleteBC.class);

    /**
     * ヒント句(UPDATE)です。
     */
    private String hintUpdComment = DBUtil.createUpdHintComment("EntryMonitorTermDeleteBC");

    /**
     * ヒント句(DELETE)です。
     */
    private String hintDelComment = DBUtil.createDelHintComment("EntryMonitorTermDeleteBC");

    /**
     * 端末管理ＩＤ格納リストです。
     */
    private List termIdList = null;

    /**
     * 端末状態ＣＤ格納リストです。
     */
    private List termPosCdList = null;

    /**
     * 監視端末種別ＣＤ格納リストです。
     */
    private List termKindCdList = null;

    /**
     * 監視端末種別ＣＤです。
     */
    private String termKindCd = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     */
    public EntryMonitorTermDeleteBC(BusinessComponentContext newContext) {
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
                MHH.debug("ENTRY_MONITOR_TERM_DELETE BC 監視端末削除処理: ");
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
                monitorBo.setUserId(req.getPersonalUserId());
            }
            // 監視警報区分情報取得
            SelectEntryMonitorTermEntFlgDAO getMonitorTermEntFlgDao =
                new SelectEntryMonitorTermEntFlgDAO(req.getPersonalUserId());
            // 端末管理ＩＤのセット
            termIdList = new ArrayList();
            termIdList = (List)getMonitorTermEntFlgDao.select(conn, monitorBo);
            // 端末管理（端末状態）情報取得
            SelectEntryMonitorTermStatDAO getMonitorTermStatDao =
                new SelectEntryMonitorTermStatDAO(req.getPersonalUserId());
            termPosCdList = new ArrayList();
            termPosCdList = (List)getMonitorTermStatDao.select(conn, monitorBo);
            // レコードが存在する場合または端末状態が監視中または非監視中の場合エラー電文を生成
            if (!termIdList.isEmpty() || !termPosCdList.isEmpty()) {
                monitorBo.setDialogMessageId("CB03002");
                monitorBo.setDialogMessage(MessageHandlerUtil.getMessage("CB03002"));
                monitorBo.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, monitorBo);
                throw new EscapeBusinessComponentException();
            }
            // 監視端末種別更新

            // 監視端末種別情報取得
            SelectEntryMonitorTermKindDAO getMonitorTermKindDao =
                new SelectEntryMonitorTermKindDAO(req.getPersonalUserId());
            termKindCdList = new ArrayList();
            termKindCdList = (List)getMonitorTermKindDao.select(conn, monitorBo);
            termKindCd = (String)termKindCdList.get(0);
            // 監視端末種別がピンポイント端末の場合
            if (termKindCd.equals(Integer.toString(KTermSbtConstants.PINPOINT))) {
                whereClause.clear();
                hintClause.clear();
                hintClause.setComment(hintDelComment);
                // 条件を設定
                whereClause.stringColumn("A_TERM_ID").equal(monitorBo.getTermManageId());
                // ピンポイント設定Enからの削除
                SimpleSQLExecuter.delete(conn, "E_PIN_PNT", whereClause, hintClause);

            // 監視端末種別が予備端末の場合
            } else if (termKindCd.equals(Integer.toString(KTermSbtConstants.SPARE))) {
                // 端末管理En
                whereClause.clear();
                updClause.clear();
                hintClause.clear();
                hintClause.setComment(hintUpdComment);
                updClause.stringColumn("A_YOBI_TERM_ID").setValue(null);
                updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                updClause.stringColumn("A_REC_UPDATE_ID").setValue(monitorBo.getPersonalUserId());
                // UPDATE
                SimpleSQLExecuter.update(conn, "E_TERM", updClause, whereClause, hintClause, true);
            }

            // ユーザ テーブル
            whereClause.clear();
            hintClause.clear();
            hintClause.setComment(hintDelComment);
            // 条件を設定
            whereClause.intColumn("A_USERKBN_CD").equal(monitorBo.getTermKindCd().intValue());
            whereClause.stringColumn("A_TERM_ID").equal(monitorBo.getTermManageId());
            // DELETE
            SimpleSQLExecuter.delete(conn, "E_USER", whereClause, hintClause);

            // 端末管理 テーブル
            whereClause.clear();
            hintClause.clear();
            hintClause.setComment(hintDelComment);
            // 条件を設定
            whereClause.intColumn("A_USERKBN_CD").equal(monitorBo.getTermKindCd().intValue());
            whereClause.stringColumn("A_TERM_ID").equal(monitorBo.getTermManageId());
            // DELETE
            SimpleSQLExecuter.delete(conn, "E_TERM", whereClause, hintClause);

            // 監視警報種別En
            whereClause.clear();
            hintClause.clear();
            hintClause.setComment(hintDelComment);
            // 条件を設定
            whereClause.intColumn("A_USERKBN_CD").equal(UserDivCdConstants.REGULATION_TERMINAL_USER);
            whereClause.stringColumn("A_TERM_ID").equal(monitorBo.getTermManageId());
            // DELETE
            SimpleSQLExecuter.delete(conn, "E_KANSI_KEIHOSBT", whereClause, hintClause);

            // 監視端子種別En
            whereClause.clear();
            hintClause.clear();
            hintClause.setComment(hintDelComment);
            // 条件を設定
            whereClause.intColumn("A_USERKBN_CD").equal(UserDivCdConstants.REGULATION_TERMINAL_USER);
            whereClause.stringColumn("A_TERM_ID").equal(monitorBo.getTermManageId());
            // DELETE
            SimpleSQLExecuter.delete(conn, "E_KANSI_TIKISBT", whereClause, hintClause);

            // 監視端末用個別区域スナップEnからの削除
            whereClause.clear();
            // 条件を設定
            whereClause.stringColumn("A_TERM_ID").equal(monitorBo.getTermManageId());
            SimpleSQLExecuter.delete(conn, "E_KTERM_KOAREA_SNAP", whereClause, hintClause);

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
 * $Log: EntryMonitorTermDeleteBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
