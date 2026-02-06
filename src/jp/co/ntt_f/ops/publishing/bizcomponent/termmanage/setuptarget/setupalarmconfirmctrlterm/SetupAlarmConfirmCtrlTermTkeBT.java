package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.setuptarget.setupalarmconfirmctrlterm;

import java.sql.SQLException;
// CWK2-0123SP 修正開始
//import java.util.ArrayList;
// CWK2-0123SP 修正開始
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
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
// CWK2-0048SI4 修正開始
//import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
// CWK2-0048SI4 修正終了
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupalarmconfirmctrlterm.SetupAlarmConfirmCtrlTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractTermManageBT;
// CWK2-0123SP 修正開始
//import jp.co.ntt_f.ops.publishing.bizcomponent.support.supporthistory.supporthistory.ManyMaskInfoBO;
//import jp.co.ntt_f.ops.publishing.bizcomponent.support.supporthistory.supporthistory.ManyMaskInfoListBO;
// CWK2-0123SP 修正開始
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingrequest.InitialLoadingRequestBC;
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.ChatteringCancelCommonBC;
// CWK2-0023S後 削除行
//import jp.co.ntt_f.ops.publishing.common.services.util.EditEventHistoryUtil;
// CWK2-0123SP 修正開始
//import jp.co.ntt_f.ops.publishing.util.db.ManyMaskHistoryEntryUtil;
// CWK2-0123SP 修正終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報確認設定（統制）登録情報取得ビジネストランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/04/10 CWK2-0048 SI4 対応。
 *            2006/04/20 CWk2-0123 SP 対応。
 *            2006/12/01 CWK2-0023S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 * @author 2006/04/10 上間 祐芳 CWK2-0048 SI4 多発警報マスクが解除されないバグの対応
 * @author 2006/04/20 瀧宮 善正 CWK2-0123 SP バグ修正
 * @author 2006/12/01 上間 祐芳 CWK2-0023S後 イベント履歴修正
 */
public final class SetupAlarmConfirmCtrlTermTkeBT extends AbstractTermManageBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupAlarmConfirmCtrlTermTkeBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_ALARM_CONFILM_CTRL_TERM_TKE_BT";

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
        = MessageHandlerUtil.getMessageHandlingHelper(SetupAlarmConfirmCtrlTermTkeBT.class);

    /**
     * リトライポイントです。
     */
    private int retryPoint = 0;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     */
    public SetupAlarmConfirmCtrlTermTkeBT(BusinessComponentContext newContext) {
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
        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        if (MHH.isDebug()) {
            MHH.debug("SETUP_ALARM_CONFILM_CTRL_TERM_TKE_BT 警報確認設定（統制）登録情報取得:");
        }
        // データコネクション
        DBConnection conn = null;
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        SetupAlarmConfirmCtrlTermBO bo = (SetupAlarmConfirmCtrlTermBO)req;
        if (retryPoint == 0) {
            try {
                // コネクションの取得
                conn = dscProxy.getDBConnection(req.getOpcSbtCd());
                if (conn == null) {
                    writeFatalLog(context);
                    // エラー電文
                    SetupAlarmConfirmCtrlTermBO resMessage = new SetupAlarmConfirmCtrlTermBO();
                    resMessage = (SetupAlarmConfirmCtrlTermBO)req;
                    resMessage.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                    resMessage
                        .setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                    resMessage.setProcessResult(ProcessResultConstants.ERROR);
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);
                    throw new EscapeBusinessComponentException();
                }

                // トランザクション開始
                conn.setAutoCommit(false);
                // コネクションの格納
                context.put(DB_CONNECTION_KEY, conn);

                // 登録処理実行
                SetupAlarmConfirmCtrlTermTkeBC component = new SetupAlarmConfirmCtrlTermTkeBC(context);
                component.action();

                // 多発警報削除処理
                // CWK2-0048SI4 修正開始
                //context.put(ChatteringCancelCommonBC.USERKBN_KEY,
                //        new Integer(UserDivCdConstants.REGULATION_TERMINAL_USER));
                context.put(ChatteringCancelCommonBC.CHATTERING_CANCEL_KIND_KEY,
                        new Integer(ChatteringCancelCommonBC.CHATTERING_CANCEL_CTRLTERM));
                // CWK2-0048SI4 修正終了

                ChatteringCancelCommonBC cancel = new ChatteringCancelCommonBC(context);
                cancel.action();

                // コミット
                conn.commit();
                // 初期ロード要求処理を実行
                context.put(InitialLoadingRequestBC.LOAD_REQ_TERM_ID, new TermId(bo.getTermId()));
                context.put(InitialLoadingRequestBC.LOAD_REQ_USERKBN_CD, new UserKbnCd(bo.getUserKbnCd()));
                InitialLoadingRequestBC initLoadCompornent = new InitialLoadingRequestBC(context);
                initLoadCompornent.action();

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
            // CWk2-0123SP 修正開始
//            // 多発警報設定情報を対応履歴へ登録
//            ArrayList chatList = (ArrayList)context.get(ChatteringCancelCommonBC.MASKINFO_KEY);
//            if (chatList != null && chatList.size() > 0) {
//                ManyMaskInfoListBO maskListBo = new ManyMaskInfoListBO();

//                // 対応履歴登録用のビジネスオブジェクトに変換する
//                int listSize = chatList.size();
//                for (int cntList = 0; cntList < listSize; cntList++) {
//                    maskListBo.addList((ManyMaskInfoBO)chatList.get(cntList));
//                }

//                // 東西OPC種別CDを設定
//                maskListBo.setOpcSbtCd(req.getOpcSbtCd());

//                if (MHH.isDebug()) {
//                    // 登録情報デバッグログ
//                    MHH.debug("多発解除情報：" + maskListBo.toString());
//                }
//                // 対応履歴へ登録情報を送る
//                ManyMaskHistoryEntryUtil.addManyMaskHistory(maskListBo);
//            }
            // CWK2-0123SP 修正終了
            // イベント履歴登録機能
            EventHistoryManageBO eventHistory = new EventHistoryManageBO(bo);

            eventHistory.setItemNumId("1");
            eventHistory.setMessageId(bo.getMessageId());

            // CWK2-0023S後 削除開始
//            // 操作履歴登録パラメータの東西ＯＰＣ識別ＣＤを編集する。
//            EditEventHistoryUtil.editOpssbtCd(eventHistory);
            // CWK2-0023S後 削除終了
            // 操作履歴登録処理（イベント履歴登録機能）の実行
            EventHistoryUtil.addEventHistory(eventHistory);

        }
        if (!dbProblemRetryFlg) {
            // リトライポイント
            retryPoint = 1;
            // ビジネスコンポーネントコンテキスト退避
            businessComponentContextStock = (BusinessComponentContext) context.clone();
        }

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
 * $Log: SetupAlarmConfirmCtrlTermTkeBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */