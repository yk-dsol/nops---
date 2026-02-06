package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termconnect;

import java.sql.SQLException;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// III-V1-5-1 追加開始
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
// III-V1-5-1 追加終了
// 故障管理ID:0000578 追加行
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingconnect.PublishingConnectReplyBO;
// CWK2-0134SP 削除行
//import jp.co.ntt_f.ops.publishing.util.db.ManyMaskHistoryEntryUtil;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBT;
// CWK2-0134SP 削除行
//import jp.co.ntt_f.ops.publishing.bizcomponent.support.supporthistory.supporthistory.ManyMaskInfoListBO;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
// CWK2-0134SP 削除行
//import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.RemakeKtermKoAreaBC;

/**
 * <p>[概 要] 端末接続機能のトランザクションクラスです。</p>
 * <p>[詳 細] 特にありません</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/04/21 CWK2-0134SP 対応。
 *            2009/03/09 故障管理ID:0000578 対応。 
 *            2017/05/23 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.8 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/4/21 西田 淳 CWK2-0134SP 性能改善
 * @author 2009/3/9  山田 直樹 故障管理ID:0000578 修正
 * @author 2017/05/23 田頭 翼 III-V1-5-1 変更
 * @see AbstractPublishingBT
 */
public final class TermConnectBT extends AbstractPublishingBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermConnectBT.java,v 1.8 2017/06/23 08:30:57 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = PublishingFunctionNameConstants.TERMINAL_CONNECT;

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TermConnectBT.class);

    /**
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00108";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    // 故障管理ID:0000578 追加開始
    /**
     * 端末管理Ｅｎのロック処理で既にロック中の場合に出力する警告ログのメッセージ ID です。
     */
    private static final String TERM_LOCK_ERROR = "CB22004";
    // 故障管理ID:0000578 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TermConnectBT(BusinessComponentContext context) {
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
     * <p>[概 要] 端末接続処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();

        DBConnection conn = null;

        //電文を解析
        AbstractCsMessage reqMessage
                = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        try {
            // III-V1-5-1 削除開始
            // conn = dscProxy.getPrimaryDBConnection();
            // III-V1-5-1 削除終了
            // III-V1-5-1 追加開始
            // デバック出力の場合
            if (MHH.isDebug()) {
                MHH.debug("東西OPC識別CD = " + reqMessage.getOpcSbtCd());
            }
            int opcSbtCd = reqMessage.getOpcSbtCd();
            if (opcSbtCd == NullValueConstants.INT_NULL) {
                opcSbtCd = OpsSbtCdConstants.OTHERS;
            }

            if (opcSbtCd == OpsSbtCdConstants.OTHERS) {
                // 全国端末の東側のコネクション取得
                conn = dscProxy.getPrimaryDBConnection();
            } else if (opcSbtCd == OpsSbtCdConstants.EAST) {
                // 東側端末のコネクション取得
                conn = dscProxy.getPrimaryDBConnection();
            } else {
                // 西側端末のコネクション取得
                conn = dscProxy.getSecondaryDBConnection();
            }
            // III-V1-5-1 追加終了
            if (conn == null) {
                writeFatalLog(reqMessage);

                //エラー電文を作成
                PublishingConnectReplyBO errorResMessage
                        = new PublishingConnectReplyBO(reqMessage);
                errorResMessage.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                errorResMessage.setDialogMessage(
                        MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                errorResMessage.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, errorResMessage);

                throw new EscapeBusinessComponentException();
            }

            context.put(DB_CONNECTION_KEY, conn);
            // III-V1-5-1 追加開始
            context.put(OPC_SBT_CD_KEY, new Integer(opcSbtCd));
            // III-V1-5-1 追加終了
            // 端末接続処理
            TermConnectBC bc = new TermConnectBC(context);
            bc.action();

            conn.commit();

        } catch (SQLException sqlEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);

        } catch (BusinessComponentException bcEx) {
            // 故障管理ID:0000578 追加開始
            // 例外の原因がSQLExceptionのリソースビジー(ORA-0054)である場合
            if (isCauseSqlEx(bcEx)) {
                if (MHH.isDebug()) {
                    MHH.debug("リソースビジー(ORA-0054)の為、端末に表示するダイアログメッセージを設定");
                }
                //エラー電文を作成し、処理を終了する。
                PublishingConnectReplyBO errorResMessage
                        = new PublishingConnectReplyBO(reqMessage);
                errorResMessage.setDialogMessageId(TERM_LOCK_ERROR);
                errorResMessage.setDialogMessage(
                        MessageHandlerUtil.getMessage(TERM_LOCK_ERROR));
                errorResMessage.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, errorResMessage);
                
                // 故障管理ID:0000578 追加開始（SIバグ DBlinkにて東ＤＢをロックしたままだとExceptionとなる事象）
                // リソースビジー(ORA-0054)が発生した場合は必ずrollbackを行う。
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    // rollbackに失敗した場合、EscapeBusinessComponentExceptionとなり
                    // メッセージが出力されない。その為、ここでFatalを出力する。
                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setException(rbEx);
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setMessageId("LZ00101");
                    logHelper.setMessageValues(new String[] {String.valueOf(rbEx.getErrorCode())});
                    logHelper.writeLog();
                    if (MHH.isDebug()) {
                        MHH.debug("rollback失敗");
                    }
                }
                // 故障管理ID:0000578 追加終了（SIバグ）
                throw new EscapeBusinessComponentException();
            }

            // 故障管理ID:0000578 追加終了
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw bcEx;

        } catch (EscapeBusinessComponentException escEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw escEx;

        } finally {
            if (conn != null) {
                try {
                    closeDblinkCursor(context);
                    conn.close();
                } catch (SQLException closeEx) {
                    writeWarningLog(reqMessage, closeEx);
                }
            }
        }

// CWK2-0134SP 削除開始
//        Object chatInfoDelChatObj = context.get(DeleteChatteringBC.CANCEL_CHATTERING_INFO_DELETE_CHATTERING);
//        if (chatInfoDelChatObj != null) {
//            if (MHH.isDebug()) {
//                MHH.debug("多発警報設定解除情報 = " + ((ManyMaskInfoListBO)chatInfoDelChatObj).toString());
//            }
//            // 多発警報設定の解除情報を対応履歴に登録
//            ManyMaskHistoryEntryUtil.addManyMaskHistory((ManyMaskInfoListBO)chatInfoDelChatObj);
//        }
//
//        Object chatInfoRemakeObj = context.get(RemakeKtermKoAreaBC.CANCEL_CHATTERING_INFO_REMAKE);
//        if (chatInfoRemakeObj != null) {
//            if (MHH.isDebug()) {
//                MHH.debug("多発警報設定解除情報 = " + ((ManyMaskInfoListBO)chatInfoRemakeObj).toString());
//            }
//            // 多発警報設定の解除情報を対応履歴に登録
//            ManyMaskHistoryEntryUtil.addManyMaskHistory((ManyMaskInfoListBO)chatInfoRemakeObj);
//        }
// CWK2-0134SP 削除終了
        try {

            // 初期ロード管理機能のため、コネクションを再取得
            // III-V1-5-1 修正開始
            // conn = dscProxy.getPrimaryDBConnection();
            int opcSbtCd = reqMessage.getOpcSbtCd();
            if (opcSbtCd == NullValueConstants.INT_NULL) {
                opcSbtCd = OpsSbtCdConstants.OTHERS;
                conn = dscProxy.getDBConnection(OpsSbtCdConstants.EAST);
            }else {
                conn = dscProxy.getDBConnection(opcSbtCd);
            }
            // III-V1-5-1 修正終了
            if (conn == null) {
                writeFatalLog(reqMessage);

                //エラー電文を作成
                PublishingConnectReplyBO errorResMessage
                        = new PublishingConnectReplyBO(reqMessage);
                errorResMessage.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                errorResMessage.setDialogMessage(
                        MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                errorResMessage.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, errorResMessage);

                throw new EscapeBusinessComponentException();
            }

            context.put(DB_CONNECTION_KEY, conn);

            // 端末接続初期ロード処理
            TermConnectInitialLoadingBC ilbc = new TermConnectInitialLoadingBC(context);
            ilbc.action();

            conn.commit();

        } catch (SQLException sqlEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);

        } catch (BusinessComponentException bcEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw bcEx;

        } catch (EscapeBusinessComponentException escEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw escEx;

        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException closeEx) {
                    writeWarningLog(reqMessage, closeEx);
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }
    }

    /**
     * <p>[概 要] 例外の原因がSQLExceptionでかつ、データベース障害(リソース・ビジー)かどうかを返します。</p>
     * <p>[詳 細] 例外の原因がデータベース障害(リソース・ビジー)かどうかを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/3/9 故障管理ID:0000578 追加。</p>
     * @param e 調査する例外
     * @return 例外の原因がデータベース障害(リソース・ビジー)なら true、そうでなければ false
     */
    public static boolean isCauseSqlEx(Exception e) {

        Throwable cause = e;
        SQLException se = null;

        while (cause != null) {
            if (cause instanceof SQLException) {
                // Exceptionの種類がSQLExceptionの場合
                se = (SQLException)cause;

                if (isDbLockSQLException(se)) {
                    // データベース障害(リソース・ビジー)の場合
                    return true;
                }

                se = se.getNextException();

                while (se != null) {
                    if (isDbLockSQLException(se)) {
                        return true;
                    }

                    se = se.getNextException();
                }
            }

            cause = cause.getCause();
        }

        return false;

    }

    /**
     * <p>[概 要] SQLException がデータベース障害(リソース・ビジー)ならTrueを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/3/9 故障管理ID:0000578 追加。
     * @param e 調査する SQLException
     * @return SQLException がデータベース障害(リソース・ビジー)かどうか
     */
    private static boolean isDbLockSQLException(SQLException e) {

        return e.getErrorCode() == OracleErrCdConstants.ORA_00054;

    }

    /**
     * <p>[概 要] 接続異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     */
    private void writeFatalLog(AbstractCsMessage reqMessage) {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(reqMessage.getPersonalUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] コネクション切断異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(AbstractCsMessage reqMessage, Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setException(e);
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(reqMessage.getPersonalUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.writeLog();
    }
}


/*
 * $Log: TermConnectBT.java,v $
 * Revision 1.8  2017/06/23 08:30:57  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - 端末接続処理関連（サーバ側）.xls No47-48の対応
 *
 */
