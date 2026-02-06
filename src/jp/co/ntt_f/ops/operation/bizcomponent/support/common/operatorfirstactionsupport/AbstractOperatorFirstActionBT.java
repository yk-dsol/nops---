package jp.co.ntt_f.ops.operation.bizcomponent.support.common.operatorfirstactionsupport;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.util.db.OpcStateManager;

/**
 * <p>[概 要] 業務サーバに配備されるオペレータ初動サポート機能のビジネストランザクションの骨格実装です。</p>
 * <p>[詳 細] jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent を拡張し、
 *            いくつかのヘルパーメソッドを追加しています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2008/01/21 v3_2-35 新規<br>
 *            2017/05/31 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2008,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 2008/01/21 米谷 幸城 初版
 * @author 2017/05/31 陳 ろ III-V1-5-1 変更
 */
public abstract class AbstractOperatorFirstActionBT extends
        AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractOperatorFirstActionBT.java,v 1.2 2017/05/31 00:56:48 chin Exp $";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージＩＤです。
     */
    protected static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    protected static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00108";

    /**
     * DBアクセスエラー時のメッセージID
     */
    protected static final String DB_ACCESS_ERROR = "LZ00101";

    /**
     * DBクローズエラー時のメッセージID
     */
    protected static final String DB_CLOSE_ERROR = "LZ00110";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public AbstractOperatorFirstActionBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] fatalエラーメッセージをログ出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *  @param errMsgId 出力するエラーメッセージのID
     */
    protected void writeFatalErrorLog(String errMsgId) {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId(errMsgId);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] fatalエラーメッセージをログ出力します。</p>
     * <p>[詳 細] 電文メッセージを元にfatalエラーメッセージをログ出力します。</p>
     * <p>[備 考] 特にありません。</p>
     *  @param errMsgId 出力するエラーメッセージのID
     *  @param reqMsg 受信した電文メッセージ
     */
    protected void writeFatalErrorLog(String errMsgId, AbstractCsMessage reqMsg) {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setUserId(reqMsg.getUserId());
        logHelper.setMessageId(errMsgId);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] エラーメッセージをログ出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *  @param errMsgId 出力するエラーメッセージのID
     */
    protected void writeErrorLog(String errMsgId) {
        writeErrorLog(errMsgId, null, null);
    }

    /**
     * <p>[概 要] エラーメッセージをログ出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *  @param errMsgId 出力するエラーメッセージのID
     *  @param messageValues メッセージのプレースホルダに設定する文字列
     */
    protected void writeErrorLog(String errMsgId, String[] messageValues) {
        writeErrorLog(errMsgId, messageValues, null);
    }

    /**
     * <p>[概 要] エラーメッセージをログ出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *  @param errMsgId 出力するエラーメッセージのID
     *  @param messageValues メッセージのプレースホルダに設定する文字列
     *  @param ex ログ出力する例外の情報
     */
    protected void writeErrorLog(String errMsgId, String[] messageValues, Throwable ex) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId(errMsgId);
        if (messageValues != null) {
            logHelper.setMessageValues(messageValues);
        }
        if (ex != null) {
            logHelper.setException(ex);
        }
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告メッセージをログ出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] messageValuesが未設定(null)の場合、プレースホルダへの設定を行いません。
     *            exceptionが未設定の場合、例外情報の設定を行いません</p>
     *  @param errMsgId 出力するエラーメッセージのID
     *  @param messageValues メッセージのプレースホルダに設定する文字列
     */
    protected void writeWarningLog(String errMsgId, String[] messageValues) {
        writeWarningLog(errMsgId, messageValues, null);
    }

    /**
     * <p>[概 要] 警告メッセージをログ出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] messageValuesが未設定(null)の場合、プレースホルダへの設定を行いません。
     *            exceptionが未設定の場合、例外情報の設定を行いません</p>
     *  @param errMsgId 出力するエラーメッセージのID
     *  @param messageValues メッセージのプレースホルダに設定する文字列
     *  @param ex エラー情報
     */
    protected void writeWarningLog(String errMsgId, String[] messageValues, Throwable ex) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId(errMsgId);
        if (messageValues != null) {
            logHelper.setMessageValues(messageValues);
        }
        if (ex != null) {
            logHelper.setException(ex);
        }
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告メッセージをログ出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] messageValuesが未設定(null)の場合、プレースホルダへの設定を行いません。
     *            exceptionが未設定の場合、例外情報の設定を行いません</p>
     *  @param errMsgId 出力するエラーメッセージのID
     *  @param messageValues メッセージのプレースホルダに設定する文字列
     *  @param ex エラー情報
     *  @param reqMsg 受信した電文メッセージ
     */
    protected void writeWarningLog(
            String errMsgId, String[] messageValues, Throwable ex, AbstractCsMessage reqMsg) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setUserId(reqMsg.getUserId());
        logHelper.setMessageId(errMsgId);
        if (messageValues != null) {
            logHelper.setMessageValues(messageValues);
        }
        if (ex != null) {
            logHelper.setException(ex);
        }
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] DBコネクションをロールバックします。</p>
     * <p>        SQLエラー時、例外を上位にスローせず、LZ00101を警告レベルでログ出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *  @param conn ロールバックを行うDBコネクション
     */
    protected void rollbackDBConnectionWng(DBConnection conn) {
        if (conn != null) {
            try {
                conn.rollback();
            } catch (SQLException ex) {
                // LZ00101メッセージを警告レベルで出力します。
                writeWarningLog(DB_ACCESS_ERROR, new String[]{ex.getSQLState()}, ex);
            }
        }
    }

    /**
     * <p>[概 要] DBコネクションをロールバックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ロールバック失敗時、エラーを出力せずに該当例外を上位にスローします。</p>
     *  @param conn ロールバックを行うDBコネクション
     *  @throws BusinessComponentException コネクションのロールバックに失敗した場合
     */
    protected void rollbackDBConnection(DBConnection conn)
        throws BusinessComponentException {
        if (conn != null) {
            try {
                conn.rollback();
            } catch (SQLException es) {
                throw new BusinessComponentException(es.getMessage(), es);
            }
        }
    }

    /**
     * <p>[概 要] DBコネクションをクローズします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *  @param conn クローズを行うDBコネクション
     */
    protected void closeDBConnection(DBConnection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException ex) {
                writeWarningLog(DB_CLOSE_ERROR, null, ex);
            }
        }
    }

    /**
     * <p>[概 要] DBコネクションをクローズします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *  @param conn クローズを行うDBコネクション
     *  @param reqMsg 受信した電文メッセージ
     */
    protected void closeDBConnection(DBConnection conn, AbstractCsMessage reqMsg) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException ex) {
                writeWarningLog(DB_CLOSE_ERROR, null, ex, reqMsg);
            }
        }
    }

    /**
     * <p>[概 要] アラーム通知画面機能の共通処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/31 III-V1-5-1 変更。</p>
     *  @param context コンテキスト
     *  @param reqMsg 入力情報の電文データ
     *  @throws BusinessComponentException 業務処理の実行に失敗した場合
     *  @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doCommonKanniNotice(
            BusinessComponentContext context, AbstractCsMessage reqMsg)
    throws BusinessComponentException, EscapeBusinessComponentException {

        // データソースコントローラの生成
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // III-V1-5-1 削除行
        //DBConnection pConn = null;
        DBConnection conn = null;

        try {
            // III-V1-5-1 削除開始
            //// プライマリのDBコネクションを取得する。
            //pConn = dscProxy.getPrimaryDBConnection();
            //if (pConn == null) {
                //// プライマリデータベース接続の取得に失敗した場合はログを出力します。
                //writeFatalErrorLog(CONNECTION_TIMEOUT_ERROR, reqMsg);

                //// エラー情報を結果電文(要求電文)へ格納する。
                //reqMsg.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                //reqMsg.setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                //reqMsg.setProcessResult(ProcessResultConstants.ERROR);

                //// 処理結果をコンテキストに設定し終了
                //context.put(ICsMessage.RESPONSE_MESSAGE_KEY, reqMsg);
                //throw new EscapeBusinessComponentException();
            //}

            //// プライマリ東西OPC識別コードを元に激甚状態を取得する。
            //int gekijinFlg = OpcStateManager.getGekijinFlg(pConn, dscProxy.getPrimaryOpcSbtCd());

            //// 激甚状態が０（通常運用中（正常））または４（切り戻し・引き渡し中）の場合、以下の処理を行う。
            //if (gekijinFlg == GekijinFlgConstants.USUALLY_OPERATION
                    //|| gekijinFlg == GekijinFlgConstants.RETURN_DELIVERY) {

                //// 当業務サーバの設定ファイルのプライマリ東西OPC識別コードと
                //// 要求電文の東西OPC識別コードが異なる場合、正常終了する。
                //if (dscProxy.getPrimaryOpcSbtCd() != reqMsg.getOpcSbtCd()) {
                    //reqMsg.setProcessResult(ProcessResultConstants.NORMAL);
                    //context.put(ICsMessage.RESPONSE_MESSAGE_KEY, reqMsg);
                    //return;
                //}
            //}
            // III-V1-5-1 削除終了

            // 要求電文の東西OPC接続情報を元に、DBコネクションを取得し、
            // コンテキストに設定します。
            conn = dscProxy.getDBConnection(reqMsg.getOpcSbtCd());
            if (conn == null) {
                // データベース接続の取得に失敗した場合はログを出力します。
                writeFatalErrorLog(CONNECTION_TIMEOUT_ERROR, reqMsg);

                // エラー情報を結果電文(要求電文)へ格納する。
                reqMsg.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                reqMsg.setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                reqMsg.setProcessResult(ProcessResultConstants.ERROR);

                // 処理結果をコンテキストに設定し終了
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, reqMsg);
                throw new EscapeBusinessComponentException();
            }

            // コネクション、OPC識別コードをコンテキストに設定する。
            context.put(DB_CONNECTION_KEY, conn);          // DBコネクション
            context.put(IBusinessComponent.OPC_SBT_CD_KEY,
                    new Integer(reqMsg.getOpcSbtCd()));    // OPC識別コード

            // 処理結果に初期値(null)を設定する。
            reqMsg.setProcessResult(null);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, reqMsg);

        } catch (SQLException ex) {

            // トランザクションをロールバックします。
            rollbackDBConnection(conn);
            // III-V1-5-1 削除行
            //rollbackDBConnection(pConn);
            throw new BusinessComponentException(ex.getMessage(), ex);

        // III-V1-5-1 削除開始
        //} finally {
            //// プライマリのDBコネクションをクローズします。
            //closeDBConnection(pConn, reqMsg);
        // III-V1-5-1 削除終了
        }
    }
}

/*
 * $Log: AbstractOperatorFirstActionBT.java,v $
 * Revision 1.2  2017/05/31 00:56:48  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
