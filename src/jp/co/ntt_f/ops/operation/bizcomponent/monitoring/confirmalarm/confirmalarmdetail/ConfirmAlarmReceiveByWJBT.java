package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.confirmalarm.confirmalarmdetail;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.rest.IRestMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.operation.common.constants.ConfirmAlarmResultConstants;
import jp.co.ntt_f.ops.operation.rest.message.ReqConfirmAlarmByWJ;
import jp.co.ntt_f.ops.operation.rest.message.ResConfirmAlarmByWJ;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

import java.sql.SQLException;

/**
 * <p>[概 要] WJシステムの警報確認（消込）要求受信処理トランザクションです。</p>
 * <p>[詳 細] WJシステムの警報確認（消込）要求を受信し、
 *            WJシステムの警報確認（消込）要求のパラメータチェック、
 *            非同期処理(Message-Driven Bean)クラスの呼び出し、
 *            監視SV送信を行います。</p>
 * <p>[備 考] REST APIから呼び出されます。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ
 */
public class ConfirmAlarmReceiveByWJBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "WJシステムの警報確認（消込）要求受信処理";

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END_MESSAGE = "LZ00107";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージＩＤです。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * リトライ時に出力するメッセージ ID です。
     */
    private static final String INFO_RETRY = "LA00013";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(ConfirmAlarmReceiveByWJBT.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ConfirmAlarmReceiveByWJBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] トランザクションのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        // WJシステムへの警報確認（消込）要求
        ReqConfirmAlarmByWJ req =
                (ReqConfirmAlarmByWJ) context.get(IRestMessage.REQUEST_MESSAGE_KEY);
        // WJシステムへの警報確認（消込）応答
        ResConfirmAlarmByWJ res =
                (ResConfirmAlarmByWJ) context.get(IRestMessage.RESPONSE_MESSAGE_KEY);

        // 開始ログを出力
        writeInfoLog(req.getUserId(), START_MESSAGE);

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;

        try {
            if (!dbProblemRetryFlg) {
                // DB障害によるリトライ以外の場合
                // 警報確認（消込）要求のパラメータチェック処理実行
                ConfirmAlarmParamsCheckBC confirmAlarmParamsCheckBC =
                        new ConfirmAlarmParamsCheckBC(context);
                confirmAlarmParamsCheckBC.action();

                // WJシステムへの警報確認（消込）応答
                res = (ResConfirmAlarmByWJ) context
                        .get(IRestMessage.RESPONSE_MESSAGE_KEY);

                if ((ConfirmAlarmResultConstants.NORMAL).equals(res.getStatus())) {
                    // パラメータチェックが正常の場合

                    // 警報確認非同期処理呼出し処理実行
                    ConfirmAlarmEntryOrUpdBC confirmAlarmEntryOrUpdBC =
                            new ConfirmAlarmEntryOrUpdBC(context);
                    confirmAlarmEntryOrUpdBC.action();

                    // データベース接続を取得します。
                    conn = dscProxy.getPrimaryDBConnection();

                    // 取得できたかどうかをチェックします。
                    if (conn == null) {
                        // ログの設定
                        writeFatalLog(res.getUserId());
                        throw new EscapeBusinessComponentException();
                    }
                    context.put(DB_CONNECTION_KEY, conn);

                    // 警報確認（消込）要求の監視SV送信処理実行
                    ConfirmAlarmMonitoringSVSendBC confirmAlarmMonitoringSVSendBC =
                            new ConfirmAlarmMonitoringSVSendBC(context);
                    confirmAlarmMonitoringSVSendBC.action();
                }
            } else {
                // DB障害によるリトライの場合

                // 処理ステータス(0:正常)、エラー内容(0:正常)を結果電文へ格納
                res.setStatus(ConfirmAlarmResultConstants.NORMAL);
                res.setErrorCd(ConfirmAlarmResultConstants.NORMAL);

                // データベース接続を取得します。
                conn = dscProxy.getPrimaryDBConnection();

                // 取得できたかどうかをチェックします。
                if (conn == null) {
                    // ログの設定
                    writeFatalLog(res.getUserId());
                    throw new EscapeBusinessComponentException();
                }
                context.put(DB_CONNECTION_KEY, conn);

                // 警報確認（消込）要求の監視SV送信処理再実行
                ConfirmAlarmMonitoringSVSendBC confirmAlarmMonitoringSVSendBC =
                        new ConfirmAlarmMonitoringSVSendBC(context);
                confirmAlarmMonitoringSVSendBC.action();

                InformationLogHelper logHelper = new InformationLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(res.getUserId());
                logHelper.setMessageId(INFO_RETRY);
                logHelper.writeLog();
            }
        } catch (SQLException sqlEx) {
            // 処理ステータス(1:異常)、エラー内容(9:システム異常)を結果電文へ格納
            res.setStatus(ConfirmAlarmResultConstants.ABNORMAL);
            res.setErrorCd(ConfirmAlarmResultConstants.SYS_ERROR);
            writeErrorLog(res.getUserId(), sqlEx);
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        } catch (EscapeBusinessComponentException escEx) {
            // 処理ステータス(1:異常)、エラー内容(9:システム異常)を結果電文へ格納
            res.setStatus(ConfirmAlarmResultConstants.ABNORMAL);
            res.setErrorCd(ConfirmAlarmResultConstants.SYS_ERROR);
            writeErrorLog(res.getUserId(), escEx);
            throw escEx;
        } catch (BusinessComponentException bcEx) {
            // 処理ステータス(1:異常)、エラー内容(9:システム異常)を結果電文へ格納
            res.setStatus(ConfirmAlarmResultConstants.ABNORMAL);
            res.setErrorCd(ConfirmAlarmResultConstants.SYS_ERROR);
            writeErrorLog(res.getUserId(), bcEx);
            throw bcEx;
        } finally {
            // 結果電文をコンポーネントコンテキストに格納
            context.put(IRestMessage.RESPONSE_MESSAGE_KEY, res);
            // 終了ログを出力
            writeInfoLog(req.getUserId(), END_MESSAGE);
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException rbEx) {
                    writeWarningLog(res.getUserId(), rbEx);
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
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
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     * @param messageId メッセージID
     */
    private void writeInfoLog(String userId, String messageId) {
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(messageId);
        logHelper.setUserId(userId);
        logHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     * @param ex 異常ログの出力原因となった例外
     */
    private void writeErrorLog(String userId, Exception ex) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(SYSTEM_ERROR_LOG);
        logHelper.setUserId(userId);
        logHelper.setException(ex);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    private void writeFatalLog(String userId) {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     * @param ex 警告ログの出力原因となった例外
     */
    private void writeWarningLog(String userId, Exception ex) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(ex);
        logHelper.writeLog();
    }
}

/*
 * $Log$
 */
