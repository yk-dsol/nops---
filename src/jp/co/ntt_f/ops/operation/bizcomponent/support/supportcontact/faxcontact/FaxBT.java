package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.faxcontact;

import java.sql.SQLException;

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
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuKekaConstants;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.faxcontact.FaxReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.faxcontact.FaxResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.faxcontact.FaxSendInformation;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] Fax送信のビジネストランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/11 CWK2-0145 SI4</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 * @author 2006/05/16 辻本 雅章 CWK2-0145 SI4 対応
 */
public class FaxBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FaxBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "FAX送信ビジネストランザクションクラス";

    // CWK2-0145 SI4 追加開始
    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "FaxBT";
    // CWK2-0145 SI4 追加終了

    // CWK2-0145 SI4 削除開始
//    /**
//     * クラス名です。
//     */
//    private static final String CLASS_NAME = "FaxBT";
    // CWK2-0145 SI4 削除終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(FaxBT.class);

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END_MESSAGE = "LZ00107";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    // CWK2-0145 SI4 追加開始
    /**
     * 激甚エラー時のメッセージ ID です。
     */
    private static final String GEKIJIN_ERROR = "LZ00118";

    /**
     * SQLエラーメッセージIDです。
     */
    private static final String SQL_ERROR_CZ00101 = "CZ00101";
    // CWK2-0145 SI4 追加終了

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00108";

    // CWK2-0145 SI4 追加開始
    /**
     * 激甚切替・引き渡し中のため更新ができない場合のメッセージ ID です。
     */
    private static final String GEKIJIN_ERR_ID_CZ00116 = "CZ00116";

    /**
     * ORA-00001 「ORA-00001 一意制約：(XXXXXXX)に反しています。」のエラーコード値を示します。
     */
    public static final int ORA_00001 = 1;

    /**
     * ORA-00054 「ORA-00054 リソースビジー。」のエラーコード値を示します。
     */
    public static final int ORA_00054 = 54;
    // CWK2-0145 SI4 追加終了

    // CWK2-0145 SI4 削除開始
//    /**
//     * 機能のメッセージ ID です。
//     */
//    private static final String MESSAGEID = "BF06001";
    // CWK2-0145 SI4 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public FaxBT(BusinessComponentContext context) {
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

        // データソースコントローラの取得します。
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // データコネクションを宣言します。
        DBConnection conn = null;
        // リクエストオブジェクトを取得します。
        FaxReqBO req = (FaxReqBO)
                            context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // CWK2-0145 SI4 修正開始
        writeLog(context, FUNCTION_NAME, START_MESSAGE, CLASS_NAME, req.getUserId());

        if (MHH.isDebug()) {
            MHH.debug("## リクエスト情報|" + req.getClass().getName() + "|" + req.toString());
        }
        // CWK2-0145 SI4 修正終了
        try {
            // コネクションを取得します。
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());
            if (conn == null) {
                writeFatalLog(context);
                //エラー電文を取得します。
                FaxResBO res = new FaxResBO(
                    (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY));

                // エラーメッセージの設定します。
                res.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                res.setDialogMessage(
                    MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                res.setProcessResult(ProcessResultConstants.ERROR);

                // レスポンスをコンテキストに登録します。
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();

            } else if (OpcStateManager.getGekijinFlg(conn, req.getOpcSbtCd())
                    == GekijinFlgConstants.CHANGE_DELIVERY) {
                // 激甚エラー

                WarningLogHelper logHelper = new WarningLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(req.getUserId());
                // CWK2-0145 SI4 修正開始
//                logHelper.setMessageId("LZ00118");
                logHelper.setMessageId(GEKIJIN_ERROR);
                // CWK2-0145 SI4 修正終了
                logHelper.writeLog();

                // エラー電文
                FaxResBO res =
                    new FaxResBO((AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY));
                // エラーメッセージの設定
                // CWK2-0145 SI4 修正開始
//                res.setDialogMessageId("CZ00116");
//                res.setDialogMessage(MessageHandlerUtil.getMessage("CZ00116"));
                // CWK2-0145 SI4 修正終了
                res.setDialogMessageId(GEKIJIN_ERR_ID_CZ00116);
                res.setDialogMessage(MessageHandlerUtil.getMessage(GEKIJIN_ERR_ID_CZ00116));
                res.setProcessResult(ProcessResultConstants.ERROR);

                // レスポンスをコンテキストに登録
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();

            }
            // コネクションを格納します。
            context.put(DB_CONNECTION_KEY, conn);

            // FAX送信登録処理を実行します。
            // CWK2-0145 SI4 修正開始
            // コミットタイミングの変更を行う。
//            IBusinessComponent fbc = new FaxBC(context);
//            fbc.action();
//
//            conn.commit();

            // FAX送信処理を行います。
            int renrakuResult = sendFax(context);
            // 連絡結果をリクエストに設定
            req.setRenrakuResut(renrakuResult);

            // 【送信情報】
            FaxSendInformation[] sendInfo = req.getFaxSendInfo();
            // 送信対象の件数分、登録処理を行う。
            int len = sendInfo.length;
            for (int i = 0; i < len; i++) {

                // 登録のリクエスト情報（対応基本ＩＤ、警報ＩＤ）を設定する。
                setTaiouAndKeihouId(req, sendInfo[i]);

                // FAX送信情報の登録をします。
                entryFax(context, conn, req);
            }

            // CWK2-0145 SI4 修正終了

        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (Exception e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                }
            }
        }
        // CWK2-0145 SI4 修正開始
        writeLog(context, FUNCTION_NAME, END_MESSAGE, CLASS_NAME, req.getUserId());
        // CWK2-0145 SI4 修正終了
    }

    /**
     * <p>[概 要] ＦＡＸ送信情報を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト情報
     * @param conn コネクション
     * @param req ＦＡＸ送信登録リクエスト情報
     * @throws BusinessComponentException 業務ロジックで例外が発生した場合
     * @throws EscapeBusinessComponentException 業務ロジックで例外が発生した場合
     * @throws SQLException SQL 例外が発生した場合
     */
    private void entryFax(BusinessComponentContext context, DBConnection conn, FaxReqBO req)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        if (MHH.isDebug()) {
            MHH.debug("## FAX送信登録処理リクエスト情報 : " + req.toString());
        }

        // コンテキストにリクエスト情報を再設定する（対応登録ＡＰＩ等を使用するため）。
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);

        // リクエスト情報
        IBusinessComponent entryBC = new FaxEntryBC(context);

        try {

            // FAX送信情報登録処理を行う。
            entryBC.action();
            // 送信登録処理が正常に行えた場合のみコミットする。
            conn.commit();

        } catch (BusinessComponentException e) {
            Throwable thw = e.getCause();

            // 例外発生の原因を解析。
            if (thw != null && thw instanceof SQLException) {
                SQLException sqlException = (SQLException) thw;

                // 一意制約違反、リソースビジーの場合はロールバックして処理を続行
                if (sqlException.getErrorCode() == ORA_00001
                        || sqlException.getErrorCode() == ORA_00054) {

                    if (MHH.isDebug()) {
                        MHH.debug("## ＦＡＸ送信登録処理にてORA_00001或いは、ORA_00054が発生しました。"
                                + "|対応基本ＩＤ = " + req.getTaiouId());
                    }

                    // ロールバック処理を行う。
                    conn.rollback();

                    // 一意制約違反、リソースビジーの場合は正常処理とする。
                    // レスポンス情報を編集する（正常処理）。
                    FaxResBO resBo = new FaxResBO(req);
                    resBo.setProcessResult(ProcessResultConstants.NORMAL);
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
                    // 処理続行
                } else {
                    // その他ＳＱＬ例外の場合
                    FaxResBO resBo = new FaxResBO(req);
                    resBo.setProcessResult(ProcessResultConstants.ERROR);
                    resBo.setDialogMessageId(SQL_ERROR_CZ00101);
                    resBo.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR_CZ00101,
                            new String[] {String.valueOf(sqlException.getErrorCode())}));
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
                    throw new EscapeBusinessComponentException();
                }
            } else {
                // SQL例外の場合以外はそのままスロー。
                throw e;
            }
        }
    }

    /**
     * <p>[概 要] ＦＡＸ送信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param context コンテキスト情報
     * @return 連絡結果 ( OK / NG )
     * @throws BusinessComponentException 業務ロジックでエラーが発生した場合
     * @throws EscapeBusinessComponentException 業務ロジックでエラーが発生した場合
     */
    private int sendFax(BusinessComponentContext context)
            throws BusinessComponentException,
                    EscapeBusinessComponentException {

        // FAX送信処理を行う（共有フォルダにファイルを保存）。
        IBusinessComponent sendBC = new FaxSendBC(context);
        sendBC.action();

        // FAX送信処理の処理結果を判断し、
        // 連絡情報配信登録パラメータ・連絡結果に結果を設定する。

        // ローカル変数：連絡配信結果（FAX送信結果）
        int renrakuResult;
        FaxResBO faxSendResBO
                = (FaxResBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        // ＦＡＸ送信の結果判定
        if (ProcessResultConstants.NORMAL.equals(faxSendResBO.getProcessResult())) {
            // 成功
            renrakuResult = RenrakuKekaConstants.SUCCESS;
        } else {
            // エラー
            renrakuResult = RenrakuKekaConstants.ERROR;
        }

        // リクエスト情報に連絡結果を設定する。
        return renrakuResult;
    }

    /**
     * <p>[概 要] 送信情報から、対応登録のリクエストに対応基本ＩＤと警報ＩＤを移送します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param req ＦＡＸ送信登録リクエスト
     * @param info 送信情報
     */
    private void setTaiouAndKeihouId(FaxReqBO req, FaxSendInformation info) {

        long taiouId;
        long keihouId;
        // 送信情報がＮＵＬＬでないかを判定する（NULLはありえない）。
        if (info != null) {
            taiouId = info.getTaiouId();
            keihouId = info.getKeihouId();
        } else {
            taiouId = NullValueConstants.LONG_NULL;
            keihouId = NullValueConstants.LONG_NULL;
        }

        req.setTaiouId(taiouId);
        req.setKeihoId(keihouId);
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
        AbstractCsMessage req = (AbstractCsMessage)
                            context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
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
        AbstractCsMessage req = (AbstractCsMessage)
                            context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 実行機能名
     * @param messageId メッセージID
     * @param className クラス名
     * @param userId ユーザＩＤ
     */
    // CWK2-0145 SI4 修正開始
//    public void writeLog(BusinessComponentContext context, String functionName, String messageId, String className) {
    public void writeLog(
            BusinessComponentContext context,
            String functionName,
            String messageId,
            String className,
            String userId) {
    // CWK2-0145 SI4 修正終了
        InformationLogHelper logHelper = new InformationLogHelper();
        String[] valuse = new String[1];
        valuse[0] = className;
        logHelper.setExecutorName(functionName);
        logHelper.setMessageValues(valuse);
        logHelper.setMessageId(messageId);
        // CWK2-0145 SI4 修正開始
        logHelper.setUserId(userId);
        // CWK2-0145 SI4 修正終了
        logHelper.writeLog();
    }
}

/*
 * $Log: FaxBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
