package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.telcontactepc;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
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
// CWK2-0092FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontactepc.TelContactEPCDataBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontactepc.TelContactEPCReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontactepc.TelContactEPCResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 電話登録のビジネストランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/20 CWK2-0145 SI4 対応。
 *            2006/09/11 CWK2-0092 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 柳 立川
 * @author 2006/05/20 辻本 雅章 CWK2-0145 SI4 対応
 * @author 2006/09/11 山口 優   CWK2-0092 FC2 対応
 */
public class TelContactEPCEntryBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TelContactEPCEntryBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電話登録ビジネストランザクションクラス";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "TelContactEPCEntryBT";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(TelContactEPCEntryBT.class);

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

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00108";

    // CWK2-0145 SI4 修正開始
//    /**
//     * 機能のメッセージ ID です。
//     */
//    private static final String MESSAGEID = "BF06001";
    // CWK2-0145 SI4 修正終了

    // CWK2-0145 SI4 追加開始
    /**
     * SQLエラーメッセージIDです。
     */
    private static final String SQL_ERROR_CZ00101 = "CZ00101";

    /**
     * 排他エラーメッセージIDです。
     */
    private static final String LOCK_ERROR_CZ00120 = "CZ00120";

    /**
     * ORA-00001 「ORA-00001 一意制約：(XXXXXXX)に反しています。」のエラーコード値を示します。
     */
    public static final int ORA_00001 = 1;

    /**
     * ORA-00054 「ORA-00054 リソースビジー。」のエラーコード値を示します。
     */
    public static final int ORA_00054 = 54;
    // CWK2-0145 SI4 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TelContactEPCEntryBT(BusinessComponentContext context) {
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
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy
                .getInstance();
        // データコネクションを宣言します。
        DBConnection conn = null;
        // リクエストオブジェクトを取得します。
        TelContactEPCReqBO req = (TelContactEPCReqBO) context
                .get(ICsMessage.REQUEST_MESSAGE_KEY);

        // CWK2-0145 SI4 修正開始
        writeLog(context, FUNCTION_NAME, START_MESSAGE, CLASS_NAME, req.getUserId());
        // CWK2-0145 SI4 修正終了

        try {
            // コネクションを取得します。
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());
            if (conn == null) {
                writeFatalLog(context, CONNECTION_TIMEOUT_ERROR, null);
                //エラー電文を取得します。
                TelContactEPCResBO res = new TelContactEPCResBO(
                        (AbstractCsMessage) context
                                .get(ICsMessage.REQUEST_MESSAGE_KEY));

                // エラーメッセージの設定します。
                res.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                res.setDialogMessage(MessageHandlerUtil
                        .getMessage(C_CONNECTION_TIMEOUT_ERROR));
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
                logHelper.setMessageId("LZ00118");
                logHelper.writeLog();

                // エラー電文
                TelContactEPCResBO res =
                    new TelContactEPCResBO((AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY));
                // エラーメッセージの設定
                res.setDialogMessageId("CZ00116");
                res.setDialogMessage(MessageHandlerUtil.getMessage("CZ00116"));
                res.setProcessResult(ProcessResultConstants.ERROR);

                // レスポンスをコンテキストに登録
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();

            }
            // コネクションを格納します。
            context.put(DB_CONNECTION_KEY, conn);

            // CWK2-0145 SI4 修正開始
//            // 電話登録処理を実行します。
//            IBusinessComponent bc = new TelContactEPCEntryBC(context);
//            bc.action();
//
//            // 更新結果格納BO
//            AbstractCsMessage res = (AbstractCsMessage) context
//                    .get(ICsMessage.RESPONSE_MESSAGE_KEY);
//            if (res == null || res.getProcessResult() == null) {
//                throw new BusinessComponentException("###実行結果未設定###");
//            }
//
//            conn.commit();
//
//            // 更新結果格納BO
//            AbstractCsMessage res = (AbstractCsMessage) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
//            if (res == null || res.getProcessResult() == null) {
//                throw new BusinessComponentException("###実行結果未設定###");
//            }

            // 登録対象ビルリスト取得
            // 登録処理が、何回成功したかを保持するカウンタ
            List list = req.getTelContactEntryList();
            List successBillList = new ArrayList();
            for (Iterator itr = list.iterator(); itr.hasNext();) {
                // 電話連絡（電力会社）の詳細データBO
                TelContactEPCDataBO dataBO = (TelContactEPCDataBO) itr.next();
                // 電話登録処理実行
                // ※成功か失敗かの判定を行う。
                boolean successFlg = entryEPCTel(context, req, dataBO);
                if (successFlg) {
                    // 成功した場合は結果リストに追加
                    successBillList.add(dataBO);
                }
            }

            TelContactEPCResBO resBo = new TelContactEPCResBO(req);
            // 登録処理の成功回数の判定を行う。
            if (successBillList.size() > 0) {
                // 複数回の登録のうち、いずれかが成功した場合
                resBo.setProcessResult(ProcessResultConstants.NORMAL);
                resBo.setTelContactEntryList(successBillList);
            } else {
                // 全ての登録で失敗（排他エラー）した場合（ダイアログ）
                resBo.setProcessResult(ProcessResultConstants.ERROR);
                resBo.setDialogMessageId(LOCK_ERROR_CZ00120);
                resBo.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR_CZ00120));
                // メッセージ種別：警告
                resBo.setMessageKind(AbstractSupportRequestMsgBO.MESSAGE_KIND_WARNING);
                if (MHH.isDebug()) {
                    MHH.debug("## 全ての登録で排他エラーに失敗しました。");
                }
            }

            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);

            // CWK2-0145 SI4 修正終了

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
                    writeWarningLog(context, RELEASE_ERROR, e);
                }
            }
        }

        // CWK2-0145 SI4 修正開始
        writeLog(context, FUNCTION_NAME, END_MESSAGE, CLASS_NAME, req.getUserId());
        // CWK2-0145 SI4 修正終了
    }

    /**
     * <p>[概 要] 電話連絡（電力会社）の登録処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 電話登録リクエスト情報
     * @param dataBO 電話連絡（電力会社）の詳細データBO
     * @return 登録成功・失敗のフラグ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException コミット、或いはロールバック処理で失敗した場合
     */
    private boolean entryEPCTel(
            BusinessComponentContext context,
            TelContactEPCReqBO req,
            TelContactEPCDataBO dataBO)
                throws BusinessComponentException,
                        EscapeBusinessComponentException,
                        SQLException {
        // 登録成功フラグ
        // ※BC処理が正常に終了すればtrue
        //   但し、ORA-00001、或いはORA-00054が発生したらfalseでフラグを返却する。
        //   それ以外の例外が発生すれば処理中断とみなし、呼び元まで例外がスローされる。
        boolean flg = false;

        // DBコネクションはコンテキストから取得する。
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
        // リクエストＢＯをコンテキストに再設定する。
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
        context.put(TelContactEPCDataBO.CONTEXT_KEY, dataBO);
        IBusinessComponent bc = new TelContactEPCEntryBC(context);

        try {
            bc.action();
            conn.commit();
            // コミット処理が正常に終了した場合のみ、trueが戻される。
            flg = true;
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
                                + "|対応基本ＩＤ = " + dataBO.getTaiouId());
                    }

                    // ロールバック処理を行う。
                    conn.rollback();

                    // 一意制約違反、リソースビジーの場合は正常処理とする。
                    // 成功回数の判定があるので、レスポンスはメイン処理で設定する。
                } else {
                    TelContactEPCResBO resBo = new TelContactEPCResBO(req);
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

        return flg;
    }

    // CWK2-0092FC2 削除開始
//    /**
//     * <p>[概 要] 例外発生時の処理を実行します。</p>
//     * <p>[詳 細] 例外発生時の処理を行います。</p>
//     * <p>[備 考] CWK2-0092FC2 対応により削除。</p>
//     * @param context 共有オブジェクト格納オブジェクト
//     * @param e Exceptionから派生した例外
//     * @throws BusinessComponentException 例外発生時処理の実行に失敗した場合
//     * @throws EscapeBusinessComponentException 例外発生時処理の実行に失敗した場合
//     */
//    protected void doCatch(BusinessComponentContext context, Exception e) throws BusinessComponentException,
//            EscapeBusinessComponentException {
//        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(req.getUserId());
//        logHelper.setException(e);
//        logHelper.writeLog();
//    }
    // CWK2-0092FC2 削除終了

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
     * @param msgId ログ出力メッセージID
     * @param e 警告ログの出力原因となった例外
     */
    private void writeFatalLog(BusinessComponentContext context, String msgId, Exception e) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param msgId ログ出力メッセージID
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, String msgId, Exception e) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により削除。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param msgId ログ出力メッセージID
     * @param msgValues メッセージ編集パラメータ
     */
//    public void writeLog(BusinessComponentContext context, String msgId, Object[] msgValues) {
//        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//        InformationLogHelper logHelper = new InformationLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(req.getUserId());
//        logHelper.setMessageId(msgId);
//        logHelper.setMessageValues(msgValues);
//        logHelper.writeLog();
//    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 実行機能名
     * @param messageId メッセージID
     * @param className クラス名
     * @param userId ユーザＩＤ
     */
    private void writeLog(
            BusinessComponentContext context,
            String functionName,
            String messageId,
            String className,
            String userId) {
        InformationLogHelper logHelper = new InformationLogHelper();
        String[] valuse = new String[1];
        valuse[0] = className;
        logHelper.setExecutorName(functionName);
        logHelper.setMessageValues(valuse);
        logHelper.setMessageId(messageId);
        logHelper.setUserId(userId);
        logHelper.writeLog();
    }
}

/*
 * $Log: TelContactEPCEntryBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */