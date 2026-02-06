package jp.co.ntt_f.ops.common.bizcomponent.eventhistory;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
// CWK2-0092FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.AlterSessionCloseDblinkDAO;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;

/**
 * <p>[概 要] イベント履歴管理機能(一括登録)のビジネストランザクションです。</p>
 * <p>[詳 細] イベント履歴管理機能ビジネスコンポーネントを起動します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/09/11 CWK2-0092FC2 対応。
 *            2006/12/04 CWK2-0023S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 田尻 秀信 初版
 * @author 2006/09/11 山口 優 CWK2-0092FC2 ログ出力対応
 * @author 2006/12/04 武正 貴嗣 CWK2-0023S後 配信DBLINK対応
 */
public final class EventHistoryManageListBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryManageListBT.java,v 1.5 2017/06/26 09:35:33 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "イベント履歴管理機能(一括登録)";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    // CWK2-0092FC2 削除開始
//    /**
//     * 開始ログのメッセージ ID です。
//     */
//    private static final String START_MESSAGE = "LZ00106";
//
//    /**
//     * 終了ログのメッセージ ID です。
//     */
//    private static final String END_MESSAGE = "LZ00107";
    // CWK2-0092FC2 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EventHistoryManageListBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public EventHistoryManageListBT(BusinessComponentContext context) {
        super(context);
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
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[詳 細] ビジネスコンポーネントを起動します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException イベント履歴管理機能に失敗した場合
     * @throws EscapeBusinessComponentException イベント履歴管理機能に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // CWK2-0092FC2 削除開始
//        // 開始ログを出力します。
//        writeLog(context, START_MESSAGE, new String[]{FUNCTION_NAME});
        // CWK2-0092FC2 削除終了

        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;
        AbstractCsMessage req =
            (AbstractCsMessage) context.get(EventHistoryManageBO.EVENT_HISTORY_MANAGE_KEY);

        // CWK2-0023S後 追加行
        boolean dblinkFlg = false;

        try {
            // 東西OPC識別CDからコネクションを取得
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());
            if (conn == null) {
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(req.getUserId());
                logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            } else if (OpcStateManager.getGekijinFlg(conn, req.getOpcSbtCd())
                    == GekijinFlgConstants.CHANGE_DELIVERY) {
                // 激甚エラー

                WarningLogHelper logHelper = new WarningLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(req.getUserId());
                logHelper.setMessageId("LZ00118");
                logHelper.writeLog();

                // エラー電文
                EventHistoryManageBO res =
                    new EventHistoryManageBO((AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY));
                // エラーメッセージの設定
                res.setDialogMessageId("CZ00116");
                res.setDialogMessage(MessageHandlerUtil.getMessage("CZ00116"));
                res.setProcessResult(ProcessResultConstants.ERROR);

                // レスポンスをコンテキストに登録
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();
            }
            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);

            // 操作履歴登録パラメータリストの取得
            List list = ((EventHistoryManageListBO)req).getEventHistoryManageBoList();
            EventHistoryManageBO bo = null;
            for (int i = 0; i < list.size(); i++) {
                try {
                    // 操作履歴登録パラメータクラスを生成します。
                    bo = (EventHistoryManageBO)list.get(i);
                    // BOを設定します。
                    context.put(EventHistoryManageBO.EVENT_HISTORY_MANAGE_KEY, bo);

                    // 履歴ＩＤ取得機能実行
                    IBusinessComponent rbc = new EventHistoryRIdGetBC(context);
                    rbc.action();

                    // イベント履歴管理機能実行
                    IBusinessComponent ibc = new EventHistoryManageBC(context);
                    ibc.action();

                    // コミット
                    conn.commit();

                    // CWK2-0023S後 追加開始
                    // DBLinkが使用されている情報が1件でも存在する場合は、
                    // finallyでDBLinkをクローズします。
                    if (!dblinkFlg) {
                        if (bo.getDblinkNm() != null && !bo.getDblinkNm().equals("")) {
                            dblinkFlg = true;
                        }
                    }
                    // CWK2-0023S後 追加終了
                } catch (EscapeBusinessComponentException e) {
                    // ロールバック
                    conn.rollback();
                } catch (BusinessComponentException e) {
                    // エラーログ
                    FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(
                                        FUNCTION_NAME, bo.getUserId(), e);
                    logHelper.writeLog();

                    // ロールバック
                    conn.rollback();
                }
            }

            // CWK2-0092FC2 削除開始
//            // 終了ログを出力する
//            writeLog(context, END_MESSAGE, new String[]{FUNCTION_NAME});
            // CWK2-0092FC2 削除終了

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
                    throw new EscapeBusinessComponentException();
                }
            }
            throw e;
        } finally {

            // CWK2-0023S後 追加開始
            // DBLINKのセッションをクローズします。
            closeDblinkCursor(context, dblinkFlg);
            // CWK2-0023S後 追加終了

            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                }
            }
        }
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {
        AbstractCsMessage req =
            (AbstractCsMessage) context.get(EventHistoryManageBO.EVENT_HISTORY_MANAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] DBLINKのセッションをクローズします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] DBLINKフラグを参照し、実行可否を決定します。</p>
     * <p>[履 歴] CWK2-0023S後 対応により追加。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param dblinkFlg DBLinkが使用されているか判定するフラグ
     */
    private void closeDblinkCursor(BusinessComponentContext context, boolean dblinkFlg) {

        AbstractCsMessage req =
            (AbstractCsMessage) context.get(EventHistoryManageBO.EVENT_HISTORY_MANAGE_KEY);

        // DBLinkが使用されている場合、セッションをクローズします。
        if (dblinkFlg) {

            DBConnection conn = (DBConnection) context.get(IBusinessComponent.DB_CONNECTION_KEY);
            String functionName = getFunctionName();

            String userId = null;
            userId = req.getUserId();

            try {
                AlterSessionCloseDblinkDAO.execute(functionName, userId, conn);
            } catch (Exception e) {
                writeWarningLog(context, e);
            }
        }
    }

    // CWK2-0092FC2 削除開始
//    /**
//     * <p>[概 要] 情報ログを出力します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param context 共有オブジェクト格納オブジェクト
//     * @param msgId ログ出力メッセージID
//     * @param msgValues メッセージ編集パラメータ
//     */
//    public void writeLog(BusinessComponentContext context, String msgId, Object[] msgValues) {
//        AbstractCsMessage req =
//            (AbstractCsMessage) context.get(EventHistoryManageBO.EVENT_HISTORY_MANAGE_KEY);
//        InformationLogHelper logHelper = new InformationLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(req.getUserId());
//        logHelper.setMessageId(msgId);
//        logHelper.setMessageValues(msgValues);
//        logHelper.writeLog();
//    }
    // CWK2-0092FC2 削除終了
}

/*
 * $Log: EventHistoryManageListBT.java,v $
 * Revision 1.5  2017/06/26 09:35:33  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */
