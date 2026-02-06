package jp.co.ntt_f.ops.operation.bizcomponent.support.common.supportopcchange;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.common.SupportOpcChangeBO;
import jp.co.ntt_f.ops.message.cs.support.common.SupportOpcChangeListBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] OPC表示区分変更機能BTです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/04/24 内海 淳 初版
 */
public class SupportOpcChangeBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportOpcChangeBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "OPC表示区分変更機能";

    /**
     * クラス名です。
     */
    private static final String CLASSNAME = "SupportOpcChangeBT";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SupportOpcChangeBT.class);

    /**
     * 電文異常ログのメッセージID です。
     */
    private static final String BO_ERROR = "LZ00105";

    /**
     * 開始ログのメッセージID です。
     */
    private static final String START = "LZ00106";

    /**
     * 終了ログのメッセージID です。
     */
    private static final String END = "LZ00107";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00108";

    /**
     * 複数件エラー時の場合のメッセージIDです。
     */
    private static final String ERROR_ID_LIST = "CF00002";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SupportOpcChangeBT(BusinessComponentContext context) {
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
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {

        // 開始ログを出力する
        writeStartLog(context, FUNCTION_NAME, START, CLASSNAME);

        // 装置階層情報
        SupportOpcChangeListBO req = null;   // リクエスト

        if (context.get(SupportOpcChangeListBO.REQUEST_MESSAGE_KEY) instanceof SupportOpcChangeListBO) {

            // データソースコントローラの取得
            DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
            // データコネクション
            DBConnection conn = null;
            // リクエストオブジェクトを取得
            req = (SupportOpcChangeListBO) context.get(SupportOpcChangeListBO.REQUEST_MESSAGE_KEY);

            try {
                // コネクションの取得
                conn = dscProxy.getDBConnection(req.getTaiouOpcSbtCd());
                if (conn == null) {
                    writeFatalLog(context, CONNECTION_TIMEOUT_ERROR, null);

                    // エラーメッセージの設定
                    req.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                    req.setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                    req.setProcessResult(ProcessResultConstants.ERROR);

                    // レスポンスをコンテキストに登録
                    context.put(SupportOpcChangeListBO.RESPONSE_MESSAGE_KEY, req);
                    throw new EscapeBusinessComponentException();
                }
                // コネクションの格納
                context.put(DB_CONNECTION_KEY, conn);

                // 呼出共通ビジネスコンポーネント
                IBusinessComponent bc = null;

                // ユーザＩＤ
                String PersonalUserId = req.getPersonalUserId();

                // OPC表示区分更新情報リスト
                List lstSupportOpcChangeList = req.getSupportOpcChangeList();
                if (lstSupportOpcChangeList == null
                        || lstSupportOpcChangeList.size() == 0) {
                    if (MHH.isDebug()) {
                        MHH.debug("□□OPC表示区分更新処理 対象情報がありません");
                    }
                } else {
                    for (int i = 0; i < lstSupportOpcChangeList.size(); i++) {
                        try {
                            if (MHH.isDebug()) {
                                MHH.debug("■■OPC表示区分更新処理:" + (i + 1));
                            }
                            ((SupportOpcChangeBO)lstSupportOpcChangeList.get(i)).setTaiouUserId(PersonalUserId);
                            context.put(SupportOpcChangeBO.REQUEST_MESSAGE_KEY, lstSupportOpcChangeList.get(i));
                            // ビジネスコンポーネント
                            bc = new SupportOpcChangeBC(context);
                            bc.action();
                            // コミット
                            conn.commit();
                            lstSupportOpcChangeList.set(i, context.get(SupportOpcChangeBO.RESPONSE_MESSAGE_KEY));
                        } catch (EscapeBusinessComponentException e) {
                            if (conn != null) {
                                try {
                                    conn.rollback();
                                } catch (SQLException es) {
                                    if (MHH.isDebug()) {
                                        MHH.debug("□□SQLException:" + es);
                                    }
                                }
                            }
                            if (MHH.isDebug()) {
                                MHH.debug("□□EscapeBusinessComponentException:" + e);
                            }
                        } catch (BusinessComponentException e) {
                            if (conn != null) {
                                try {
                                    conn.rollback();
                                } catch (SQLException es) {
                                    if (MHH.isDebug()) {
                                        MHH.debug("□□SQLException:" + es);
                                    }
                                }
                            }
                            if (MHH.isDebug()) {
                                MHH.debug("□□BusinessComponentException:" + e);
                            }
                        } catch (Exception e) {
                            if (conn != null) {
                                try {
                                    conn.rollback();
                                } catch (SQLException es) {
                                    if (MHH.isDebug()) {
                                        MHH.debug("□□SQLException:" + es);
                                    }
                                }
                            }
                            if (MHH.isDebug()) {
                                MHH.debug("□□Exception:" + e);
                            }
                        }
                    }
                    if (MHH.isDebug()) {
                        MHH.debug("■■OPC表示区分更新処理 終了");
                    }
                }
                req.setSupportOpcChangeList(lstSupportOpcChangeList);

                //
                SupportOpcChangeBO workBo = null;
                if (lstSupportOpcChangeList.size() == 1) {
                    // 更新対象が１件の場合。
                    workBo = ((SupportOpcChangeBO)lstSupportOpcChangeList.get(0));
                    if (workBo.getStatus() == SupportOpcChangeBO.STATUS_OK) {
                        req.setProcessResult(ProcessResultConstants.NORMAL);
                    } else {
                        req.setDialogMessage(workBo.getDialogMessage());
                        req.setDialogMessageId(workBo.getDialogMessageId());
                        req.setProcessResult(ProcessResultConstants.ERROR);
                    }
                } else if (lstSupportOpcChangeList.size() > 1) {
                    List lstMessage = new ArrayList();
                    // 更新対象が複数件の場合。
                    for (int i = 0; i < lstSupportOpcChangeList.size(); i++) {
                        workBo = ((SupportOpcChangeBO)lstSupportOpcChangeList.get(i));
                        if (workBo.getStatus() == SupportOpcChangeBO.STATUS_NG) {
                            lstMessage.add(workBo.getTaiouNo());
                        }
                    }
                    if (lstMessage.size() == 0) {
                        req.setProcessResult(ProcessResultConstants.NORMAL);
                    } else {
                        req.setProcessResult(ProcessResultConstants.ERROR);
                        req.setDialogMessageId(ERROR_ID_LIST);
                        req.setDialogMessage(
                                MessageHandlerUtil.getMessage(ERROR_ID_LIST, new String[]{lstMessage.toString()}));
                    }
                }

            } catch (Exception e) {
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException es) {
                        if (MHH.isDebug()) {
                            MHH.debug("□□SQLException:" + es);
                        }
                    }
                }
                if (MHH.isDebug()) {
                    MHH.debug("□□Exception:" + e);
                }
            } finally {

                if (conn != null) {
                    try {
                        conn.close();
                    } catch (SQLException e) {
                        writeWarningLog(context, e);
                    }
                }

                // 終了ログを出力する。
                writeEndLog(context, FUNCTION_NAME, END, CLASSNAME);

                context.put(SupportOpcChangeListBO.RESPONSE_MESSAGE_KEY, req);
            }
        } else {
            // 不正電文受信ログを出力する。
            writeFatalLog(context, FUNCTION_NAME, BO_ERROR);

            context.put(SupportOpcChangeListBO.RESPONSE_MESSAGE_KEY,
                    context.get(SupportOpcChangeListBO.REQUEST_MESSAGE_KEY));

            // 終了ログを出力する。
            writeEndLog(context, FUNCTION_NAME, END, CLASSNAME);
        }
    }

    /**
     * <p>[概 要] 開始ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 実行機能名
     * @param messageId　メッセージID
     * @param className　クラスの名
     */
    private void writeStartLog(BusinessComponentContext context,
            String functionName, String messageId, String className) {

        InformationLogHelper logHelper = new InformationLogHelper();
        String[] valuse = new String[1];
        valuse[0] = className;
        logHelper.setExecutorName(functionName);
        logHelper.setMessageValues(valuse);
        logHelper.setMessageId(messageId);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 終了ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 実行機能名。
     * @param messageId　メッセージID
     * @param className　クラスの名
     */
    private void writeEndLog(BusinessComponentContext context,
            String functionName, String messageId, String className) {

        InformationLogHelper logHelper = new InformationLogHelper();
        String[] valuse = new String[1];
        valuse[0] = className;
        logHelper.setMessageValues(valuse);
        logHelper.setExecutorName(functionName);
        logHelper.setMessageId(messageId);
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
        AbstractCsMessage req =
            (AbstractCsMessage) context.get(SupportOpcChangeListBO.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 実行機能名。
     * @param messageId　メッセージID
     */
    private void writeFatalLog(BusinessComponentContext context, String functionName, String messageId) {
        AbstractCsMessage req = (AbstractCsMessage)
                            context.get(SupportOpcChangeListBO.REQUEST_MESSAGE_KEY);

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(messageId);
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
 * $Log: SupportOpcChangeBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
