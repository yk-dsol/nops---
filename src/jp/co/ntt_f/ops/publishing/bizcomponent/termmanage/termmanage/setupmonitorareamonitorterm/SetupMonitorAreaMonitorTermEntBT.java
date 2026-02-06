package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupmonitorareamonitorterm;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.message.eis.items.node.TermId;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserKbnCd;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalLockBC;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorareamonitorterm.SetupMonitorAreaMonitorTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractTermManageBT;
// CWK2-0124SP 修正開始
//import jp.co.ntt_f.ops.publishing.bizcomponent.support.supporthistory.supporthistory.ManyMaskInfoListBO;
// CWK2-0124SP 修正終了
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingrequest.InitialLoadingRequestBC;
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.RemakeKtermKoAreaBC;
import jp.co.ntt_f.ops.publishing.common.services.util.EditEventHistoryUtil;
// CWK2-0124SP 修正開始
//import jp.co.ntt_f.ops.publishing.util.db.ManyMaskHistoryEntryUtil;
// CWK2-0124SP 修正終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視区域設定機能登録処理のビジネストランザクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005/11/22 CWK2-0063PT 対応。
 *            2006/04/20 CWK2-0124SP 対応。
 *            2006/09/11 CWK2-0156MA 対応。
 *            2017/06/29 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 上田 直樹
 * @author 2006/04/20 瀧宮 善正 CWK2-0124SP バグ修正
 * @author 2006/09/11 重井 真   CWK2-0156MA 故障対応
 * @author 2017/06/29 田頭 翼 III-V1-5-1 変更
 * @see AbstractTermManageBT
 */
public final class SetupMonitorAreaMonitorTermEntBT
extends AbstractTermManageBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorAreaMonitorTermEntBT.java,v 1.3 2017/06/29 07:51:07 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_MONITOR_AREA_MONITOR_TERM_ENT_BT";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00108";

    /**
     * リトライポイントです。
     */
    private int retryPoint = 0;

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupMonitorAreaMonitorTermEntBT.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupMonitorAreaMonitorTermEntBT(BusinessComponentContext context) {
        super(context);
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

        if (MHH.isDebug()) {
            MHH.debug("Start:" + FUNCTION_NAME);
        }

        //データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //データコネクション
        DBConnection conn = null;
        //リクエストメッセージの取得
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        SetupMonitorAreaMonitorTermBO bo = (SetupMonitorAreaMonitorTermBO)req;

        if (retryPoint == 0) {
            try {
                //コネクションの取得
                conn = dscProxy.getDBConnection(req.getOpcSbtCd());

                //コネクション取得エラー
                if (conn == null) {
                    writeFatalLog(context);
                    SetupMonitorAreaMonitorTermBO resMessage = new SetupMonitorAreaMonitorTermBO();
                    resMessage = (SetupMonitorAreaMonitorTermBO)req;
                    resMessage.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                    resMessage.
                         setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                    resMessage.setProcessResult(ProcessResultConstants.ERROR);
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);
                    throw new EscapeBusinessComponentException();
                }

                // トランザクション開始
                conn.setAutoCommit(false);
                // コネクションの格納
                context.put(DB_CONNECTION_KEY, conn);

                // 監視状況表示画面から遷移してきた場合のみ実行する。
                if (bo.getMonitorPtnCd() == null || bo.getMonitorPtnCd().equals(KansipCdConstants.USINGPATTERN)) {
                    // 端末管理ロック処理実行
                    TerminalLockBC terminalLockBC = new TerminalLockBC(context);
                    terminalLockBC.action();
                }

                // 検索処理実行
                SetupMonitorAreaMonitorTermEntBC component = new SetupMonitorAreaMonitorTermEntBC(context);
                component.action();


                // 監視状況表示画面から遷移してきた場合のみ実行する。
                if (bo.getMonitorPtnCd() == null || bo.getMonitorPtnCd().equals(KansipCdConstants.USINGPATTERN)) {
                    // 監視端末用個別監視区域再作成処理実行
                    RemakeKtermKoAreaBC remarkCompornent = new RemakeKtermKoAreaBC(context);
                    remarkCompornent.action();
                }
                //コミット
                conn.commit();

                // 監視状況表示画面から遷移してきた場合のみ実行する。
                if (bo.getMonitorPtnCd() == null || bo.getMonitorPtnCd().equals(KansipCdConstants.USINGPATTERN)) {
                    // 初期ロード要求処理を実行
                    context.put(InitialLoadingRequestBC.LOAD_REQ_USERKBN_CD, new UserKbnCd(bo.getUserKbnCd()));
                    // III-V1-5-1 追加行
                    context.put(InitialLoadingRequestBC.LOAD_REQ_TERM_ID, new TermId(bo.getTermId()));
                    InitialLoadingRequestBC initLoadCompornent = new InitialLoadingRequestBC(context);
                    initLoadCompornent.action();
                }

                if (MHH.isDebug()) {
                    MHH.debug("End  :" + FUNCTION_NAME);
                }

            } catch (SQLException e) {
                if (conn != null) {
                    try {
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
            // CWK2-0124SP 修正開始
//            // コンテキストからオブジェクトを取得
//            Object obj = context.get(RemakeKtermKoAreaBC.CANCEL_CHATTERING_INFO_REMAKE);

//            if (obj != null) {
//                // 多発警報解除情報を取得
//                ManyMaskInfoListBO maskListBo = (ManyMaskInfoListBO)obj;
//                // 対応履歴へ登録情報を送る
//                ManyMaskHistoryEntryUtil.addManyMaskHistory(maskListBo);
//            }
            // CWK2-0124SP 修正終了

            // イベント履歴登録機能
            EventHistoryManageBO eventHistory = null;
            List eventHistoryList = new ArrayList();

            ArrayList updGrpList = (ArrayList)context.get("GRP_NAME");

            for (int arrayLoop = 0; arrayLoop < updGrpList.size(); arrayLoop++) {

                eventHistory = new EventHistoryManageBO(bo);

                // CWK2-0156MA 修正開始
//                String[] contentsValues = {bo.getMonitorPtnName(),
//                                           (String)updGrpList.get(arrayLoop)};
                String[] contentsValues = {bo.getMonitorPtnCd(),
                    bo.getMonitorPtnName(), (String)updGrpList.get(arrayLoop)};
                // CWK2-0156MA 修正終了

                eventHistory.setEventContentsValues(contentsValues);
                eventHistory.setItemNumId("2");
                eventHistory.setMessageId(bo.getMessageId());

                eventHistoryList.add(eventHistory);
            }
            // 操作履歴登録パラメータの東西ＯＰＣ識別ＣＤを編集する。
            EditEventHistoryUtil.editOpssbtCd(eventHistoryList);
            // 操作履歴登録処理（イベント履歴登録機能）の実行
            EventHistoryUtil.addEventHistory(eventHistoryList);

        }
        if (!dbProblemRetryFlg) {
            //リトライポイント
            retryPoint = 1;
            //ビジネスコンポーネントコンテキスト退避
            businessComponentContextStock = (BusinessComponentContext) context.clone();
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
}

/*
 * $Log: SetupMonitorAreaMonitorTermEntBT.java,v $
 * Revision 1.3  2017/06/29 07:51:07  t.tagashira
 * コーディング完了
 * termIdを設定する処理を修正
 *
 */