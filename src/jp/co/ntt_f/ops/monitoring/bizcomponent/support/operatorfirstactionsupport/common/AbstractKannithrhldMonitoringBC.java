package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;

/**
 * <p>[概 要] 監視サーバに配備される簡易しきい値管理のビジネスコンポーネント骨格実装です。</p>
 * <p>[詳 細] jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent を拡張し、
 *            いくつかのヘルパーメソッドを追加しています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/28 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/28 米谷 幸城 初版
 */
public abstract class AbstractKannithrhldMonitoringBC extends
        AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractKannithrhldMonitoringBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AbstractKannithrhldMonitoringBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] エラーメッセージをログ出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *  @param errMsgId 出力するエラーメッセージのID
     */
    protected void writeErrorLog(String errMsgId) {
        writeErrorLog(errMsgId, null);
    }

    /**
     * <p>[概 要] エラーメッセージをログ出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *  @param errMsgId 出力するエラーメッセージのID
     *  @param messageValues メッセージのプレースホルダに設定する文字列
     */
    protected void writeErrorLog(String errMsgId, String[] messageValues) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId(errMsgId);
        if (messageValues != null) {
            logHelper.setMessageValues(messageValues);
        }
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告メッセージをログ出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] messageValuesが未設定(null)の場合、プレースホルダへの設定を行いません。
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
     *  @param ex ログ出力する例外の情報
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
}

/*
 * $Log: AbstractKannithrhldMonitoringBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
