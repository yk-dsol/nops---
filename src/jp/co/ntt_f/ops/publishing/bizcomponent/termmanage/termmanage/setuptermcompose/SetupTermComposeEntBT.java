package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setuptermcompose;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.TermId;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserKbnCd;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalLockBC;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setuptermcompose.SetupTermComposeBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractTermManageBT;
// CWK2-0131SP 修正開始
//import jp.co.ntt_f.ops.publishing.bizcomponent.support.supporthistory.supporthistory.ManyMaskInfoListBO;
// CWK2-0131SP 修正終了
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingrequest.InitialLoadingRequestBC;
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.RemakeKtermKoAreaBC;
import jp.co.ntt_f.ops.publishing.common.services.util.EditEventHistoryUtil;
// CWK2-0131SP 修正開始
//import jp.co.ntt_f.ops.publishing.util.db.ManyMaskHistoryEntryUtil;
// CWK2-0131SP 修正終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 端末構成設定登録処理ビジネストランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005/11/22 CWK2-0063PT 対応。
 *            2006/04/20 CWK2-0131SP 対応。
 *            2006/09/13 CWK2-0155MA 対応。
 *            2017/06/29 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 木下 章子
 * @author 2006/04/20 瀧宮 善正 CWK2-0131SP バグ修正
 * @author 2006/09/13 重井 真   CWK2-0155MA 故障対応
 * @author 2017/06/29 田頭 翼 III-V1-5-1 変更
 */
public final class SetupTermComposeEntBT extends AbstractTermManageBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupTermComposeEntBT.java,v 1.2 2017/06/29 07:51:07 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_TERM_COMPOSE_ENT_BT";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00108";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupTermComposeEntBT.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public SetupTermComposeEntBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] メイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                          throws BusinessComponentException, EscapeBusinessComponentException {
        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // データコネクション
        DBConnection conn = null;
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        SetupTermComposeBO bo = new SetupTermComposeBO();
        bo = (SetupTermComposeBO)req;

        try {
            // コネクションの取得
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());

            if (conn == null) {
                writeFatalLog(context);
                //エラー電文
                SetupTermComposeBO setupTermGroupResMessage = new SetupTermComposeBO();
                setupTermGroupResMessage = (SetupTermComposeBO)req;
                setupTermGroupResMessage.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                setupTermGroupResMessage
                    .setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                setupTermGroupResMessage.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, setupTermGroupResMessage);
                throw new EscapeBusinessComponentException();
            }

            // トランザクション開始
            conn.setAutoCommit(false);
            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);

            // 端末管理ロック処理実行
            TerminalLockBC terminalLockBC = new TerminalLockBC(context);
            terminalLockBC.action();

            // CWK2-0155MA 追加開始
            // 更新前の監視警報区分情報を取得し、コンテキストに設定する
            SetupTermComposeSnapGetBC snapBC = new SetupTermComposeSnapGetBC(context);
            snapBC.action();
            // CWK2-0155MA 追加終了

            // 検索処理実行
            SetupTermComposeEntBC component = new SetupTermComposeEntBC(context);
            component.action();

            Boolean flg;
            flg = (Boolean)context.get(SetupTermComposeEntBC.REMAKE_KTERM_KO_AREA_FLG_KEY);
            if (flg != null && flg.booleanValue()) {
                // 監視端末用個別監視区域再作成処理実行
                RemakeKtermKoAreaBC remarkCompornent = new RemakeKtermKoAreaBC(context);
                remarkCompornent.action();
            }
            // コミット
            conn.commit();

            flg = (Boolean)context.get(SetupTermComposeEntBC.INITIAL_LOADING_REQUEST_FLG_KEY);
            if (flg != null && flg.booleanValue()) {
                // 初期ロード要求処理を実行
                context.put(InitialLoadingRequestBC.LOAD_REQ_USERKBN_CD, new UserKbnCd(bo.getUserKbnCd()));
                // III-V1-5-1 追加行
                context.put(InitialLoadingRequestBC.LOAD_REQ_TERM_ID, new TermId(bo.getTermId()));
                InitialLoadingRequestBC initLoadCompornent = new InitialLoadingRequestBC(context);
                initLoadCompornent.action();
            }

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    // ロールバック
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
       } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                }
            }
        }

       // CWK2-0131SP 修正開始
//       // コンテキストからオブジェクトを取得
//       Object obj = context.get(RemakeKtermKoAreaBC.CANCEL_CHATTERING_INFO_REMAKE);

//       if (obj != null) {
//           // 多発警報解除情報を取得
//           ManyMaskInfoListBO maskListBo = (ManyMaskInfoListBO)obj;
//           // 対応履歴へ登録情報を送る
//           ManyMaskHistoryEntryUtil.addManyMaskHistory(maskListBo);
//       }
       // CWK2-0131SP 修正終了


       // CWK2-0155MA 修正開始
       // イベント履歴登録機能
//       EventHistoryManageBO eventHistory = new EventHistoryManageBO(bo);
//
//       eventHistory.setItemNumId("2");
//       eventHistory.setMessageId(bo.getMessageId());
//
//       String[] contentsValues = {bo.getTermGroupName()};
//       eventHistory.setEventContentsValues(contentsValues);
       // 操作履歴登録パラメータを作成する
       SetupTermComposeEventMakeBC eventMakeBC = new SetupTermComposeEventMakeBC(context);
       eventMakeBC.action();

       EventHistoryManageBO eventHistory
           = (EventHistoryManageBO)context.get(SetupTermComposeEventMakeBC.EVENT_HISTORY_KEY);

       // 前回と今回で登録内容が同じだった場合は操作履歴の登録は不要となる
       if (eventHistory == null) {
           MHH.debug("操作履歴の登録は不要のため処理を終了します");
           return;
       }
       // CWK2-0155MA 修正終了

       // 操作履歴登録パラメータの東西ＯＰＣ識別ＣＤを編集する。
       EditEventHistoryUtil.editOpssbtCd(eventHistory);
       // 操作履歴登録処理（イベント履歴登録機能）の実行
       EventHistoryUtil.addEventHistory(eventHistory);


    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void writeFatalLog(BusinessComponentContext context) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getPersonalUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getPersonalUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 機能名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: SetupTermComposeEntBT.java,v $
 * Revision 1.2  2017/06/29 07:51:07  t.tagashira
 * コーディング完了
 * termIdを設定する処理を修正
 *
 */

