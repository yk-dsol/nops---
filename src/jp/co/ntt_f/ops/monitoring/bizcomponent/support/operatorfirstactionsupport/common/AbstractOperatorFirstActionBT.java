package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;

/**
 * <p>[概 要] 監視サーバに配備されるオペレータ初動サポート機能のビジネストランザクションの骨格実装です。</p>
 * <p>[詳 細] jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent を拡張し、
 *            いくつかのヘルパーメソッドを追加しています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/21 米谷 幸城 初版
 */
public abstract class AbstractOperatorFirstActionBT extends
        AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractOperatorFirstActionBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージＩＤです。
     */
    protected static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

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
     * <p>[備 考] exceptionが未設定の場合、例外情報の設定を行いません</p>
     *  @param errMsgId 出力するエラーメッセージのID
     *  @param ex ログ出力する例外の情報
     */
    protected void writeErrorLog(String errMsgId, Throwable ex) {
        writeErrorLog(errMsgId, null, ex);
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
     * <p>[概 要] DBコネクションをロールバックします。</p>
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
}

/*
 * $Log: AbstractOperatorFirstActionBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
