package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.entrycustterm;

import java.sql.SQLException;
// 故障管理ID:0000550 追加行
import java.sql.Timestamp;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
//CWK2-0162MA 追加行
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.LockTermBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
//CWK2-0162MA 追加行
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.entrycustterm.EntryCustTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractTermManageBT;
//CWK2-0162MA 追加行
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.LockTermBC;
import jp.co.ntt_f.ops.publishing.common.services.util.EditEventHistoryUtil;
//故障管理ID:0000550 追加開始
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.AbstractDataReflectJudgeBC;
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.DataReflectJudgeBO;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
//故障管理ID:0000550 追加終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] お客様端末削除情報取得ビジネストランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/09/12 CWK2-0162 MA 対応。<br>
 *            2006/12/08 CWK2-0023 S後 対応。<br>
 *            2010/04/15 故障管理ID:0000550 対応。<br>
 *            2017/06/26 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 服部 真一
 * @author 2006/09/12 上間 祐芳 CWK2-0162 MA 機能改善
 * @author 2006/12/08 野崎 啓史 CWK2-0023 S後 故障対応
 * @author 2010/04/15 方 頴慧 故障管理ID:0000550 修正
 * @author 2017/06/26 田頭 翼 III-V1-5-1 変更
 */
public final class EntryCustTermDelBT extends AbstractTermManageBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EntryCustTermDelBT.java,v 1.4 2017/06/27 01:09:42 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ENTRY_CUST_TERM_DEL_BT";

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

    // 故障管理ID:0000550 追加開始
    /**
     * データ反映中の処理中断時に出力する画面用のメッセージIDです。
     */
    private static final String CANCEL_FOR_DATA_REFLECT = "CB11013";
    // 故障管理ID:0000550 追加終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EntryCustTermDelBT.class);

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
    public EntryCustTermDelBT(BusinessComponentContext newContext) {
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
        // データコネクション
        DBConnection conn = null;
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        EntryCustTermBO bo = (EntryCustTermBO)req;

        if (retryPoint == 0) {
            try {
                // コネクションの取得
                conn = dscProxy.getDBConnection(req.getOpcSbtCd());
                if (conn == null) {
                    writeFatalLog(context);
                    // エラー電文
                    EntryCustTermBO resMessage = new EntryCustTermBO();
                    resMessage = (EntryCustTermBO)req;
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

                // 故障管理ID:0000550 追加開始
                // 処理開始日時取得
                Timestamp startTimestamp = PublishingUtil.getSysdate(conn);
                // 開始時チェック
                dataReflectJudge(context, req, DataReflectJudgeBO.Opportunity.START, null);
                // 故障管理ID:0000550 追加終了

                // CWK2-0162MA 追加開始
                // ロックパラメータ編集
                LockTermBO lockBO = new LockTermBO();
                lockBO.setTermId(bo.getTermManageId());
                lockBO.setUserkbnCd(new int[]{UserDivCdConstants.CUSTOMER_USER});
                lockBO.setReverseLockFlg(true);
                lockBO.setContinueFlg(false);
                context.put(LockTermBO.LOCK_INFO, lockBO);

                // 東西端末管理ロック処理
                LockTermBC lockTerm = new LockTermBC(context);
                lockTerm.action();
                // CWK2-0162MA 追加終了

                // 削除処理実行
                EntryCustTermDelBC delComponent = new EntryCustTermDelBC(context);
                delComponent.action();
                // 登録処理での結果を反映
                context.put(ICsMessage.REQUEST_MESSAGE_KEY, context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
                // 検索処理実行
                EntryCustTermInitBC initComponent = new EntryCustTermInitBC(context);
                initComponent.action();

                // 故障管理ID:0000550 追加開始
                // 終了時チェック
                dataReflectJudge(context, req, DataReflectJudgeBO.Opportunity.END, startTimestamp);
                // 故障管理ID:0000550 追加終了
                // コミット
                conn.commit();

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
                        closeDblinkCursor(context);
                        conn.close();
                    } catch (SQLException e) {
                        writeWarningLog(context, e);
                    }
                }
            }
            // イベント履歴登録機能
            EventHistoryManageBO eventHistory = new EventHistoryManageBO(bo);

            String[] contentsValues = {bo.getIpAddress(),
                                      bo.getTermName()};

            eventHistory.setEventContentsValues(contentsValues);
            eventHistory.setItemNumId("3");
            eventHistory.setMessageId(bo.getMessageId());

            // CWK2-0023S後 修正開始
            //// 操作履歴登録パラメータの東西ＯＰＣ識別ＣＤを編集する。
            //EditEventHistoryUtil.editOpssbtCd(eventHistory);
            //// 操作履歴登録処理（イベント履歴登録機能）の実行
            //EventHistoryUtil.addEventHistory(eventHistory);
            if (EditEventHistoryUtil.isSvreOpretion()) {
                // 操作履歴登録処理（イベント履歴登録機能）の実行
                EventHistoryUtil.addEventHistory(eventHistory);
            } else {
                EventHistoryManageBO eventHistorySecond = new EventHistoryManageBO(bo);
                // III-V1-5-1 修正行
                //eventHistorySecond.setDblinkNm(dscProxy.getEastAndWestDbLinkName());
                eventHistorySecond.setDblinkNm(dscProxy.getDbLinkName(req.getOpcSbtCd()));
                eventHistorySecond.setEventContentsValues(contentsValues);
                eventHistorySecond.setItemNumId("3");
                eventHistorySecond.setMessageId(bo.getMessageId());
                // 操作履歴登録処理（イベント履歴登録機能）の実行
                ArrayList lst = new ArrayList();
                lst.add(eventHistory);
                lst.add(eventHistorySecond);
                EventHistoryUtil.addEventHistory(lst);
            }
            // CWK2-0023S後 修正終了
        }

        if (!dbProblemRetryFlg) {
            // リトライポイント
            retryPoint = 1;
            // ビジネスコンポーネントコンテキスト退避
            businessComponentContextStock = (BusinessComponentContext) context.clone();
        }
    }

    /**
     * <p>[概 要] データ反映中判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 故障管理ID:0000550 追加。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文
     * @param opportunity 判定契機
     * @param startTimestamp 処理開始日時
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void dataReflectJudge(BusinessComponentContext context,
            AbstractCsMessage req, int opportunity, Timestamp startTimestamp)
        throws BusinessComponentException, EscapeBusinessComponentException {

        DataReflectJudgeBO judgeBO = new DataReflectJudgeBO();
        EntryCustTermBO bo = (EntryCustTermBO)req;
        // データ反映中判定入力パラメータを設定
        judgeBO.setTermId(bo.getTermManageId());
        judgeBO.setUserkbnCd(UserDivCdConstants.CUSTOMER_USER);
        judgeBO.setOpportunity(opportunity);
        judgeBO.setStartTimestamp(startTimestamp);
        context.put(DataReflectJudgeBO.PARAM_KEY, judgeBO);
        AbstractDataReflectJudgeBC startJudgeBC = AbstractDataReflectJudgeBC.getInstance(context);
        startJudgeBC.action();
        DataReflectJudgeBO result = (DataReflectJudgeBO)context.get(DataReflectJudgeBO.PARAM_KEY);
        if (result.getDataReflectJudgeResult() == DataReflectJudgeBO.Result.CANCEL) {
            // データ反映中判定処理結果が「処理中断」の場合
            EntryCustTermBO res = new EntryCustTermBO();
            res = (EntryCustTermBO)req;
            res.setDialogMessageId(CANCEL_FOR_DATA_REFLECT);
            res.setDialogMessage(
                    MessageHandlerUtil.getMessage(CANCEL_FOR_DATA_REFLECT));
            res.setProcessResult(ProcessResultConstants.NORMAL);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
            throw new EscapeBusinessComponentException();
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
 * $Log: EntryCustTermDelBT.java,v $
 * Revision 1.4  2017/06/27 01:09:42  t.tagashira
 * DBLink名取得方法の変更
 *
 */
