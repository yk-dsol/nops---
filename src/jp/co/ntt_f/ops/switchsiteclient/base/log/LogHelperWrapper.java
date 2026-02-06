package jp.co.ntt_f.ops.switchsiteclient.base.log;

import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;

/**
 * <p>[概 要] ログ出力のHelperクラス。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/28 III-V1-5-1 新規。</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1 $</p>
 * @author 2017/06/28 土屋 裕児
 */
public class LogHelperWrapper {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LogHelperWrapper.java,v 1.1 2017/06/29 09:00:38 y-tuchiya Exp $";
    
    /**
     * 端末共通情報を取得です。
     */
    private ClientCommonInfo comInfo = ClientCommonInfo.getInstance();
    
    /**
     * <p>[概 要] FATALログメッセージを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/28 II-V1-5-7 追加
     * @param functionName 機能名
     * @param messageId メッセージ ID
     */
    public void writeFatalErrorLog(String functionName, String messageId) {
        writeFatalErrorLog(functionName, messageId, null, null);
    }
    
    /**
     * <p>[概 要] FATALログメッセージを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/28 II-V1-5-7 追加
     * @param functionName 機能名
     * @param messageId メッセージ ID
     * @param messageValue メッセージのバインド変数配列
     */
    public void writeFatalErrorLog(String functionName, String messageId, Object[] messageValue) {
        writeFatalErrorLog(messageId, messageId, messageValue, null);
    }
    
    /**
     * <p>[概 要] FATALログメッセージを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/28 II-V1-5-7 追加
     * @param functionName 機能名
     * @param messageId メッセージ ID
     * @param newException Exception
     */
    public void writeFatalErrorLog(String functionName, String messageId, Throwable newException) {
        writeFatalErrorLog(messageId, messageId, null, newException);
    }
    
    /**
     * <p>[概 要] FATALログメッセージを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/28 II-V1-5-7 追加
     * @param functionName 機能名
     * @param messageId メッセージ ID
     * @param messageValue メッセージのバインド変数配列
     * @param newException Exception
     */
    public void writeFatalErrorLog(String functionName, String messageId, Object[] messageValue , Throwable newException) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(comInfo.getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValue);
        logHelper.setException(newException);
        logHelper.writeLog();
        
    }
    
    /**
     * <p>[概 要] ERRORログメッセージを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/28 II-V1-5-7 追加
     * @param functionName 機能名
     * @param messageId メッセージ ID
     */
    public void writeErrorLog(String functionName, String messageId) {
        writeErrorLog(messageId, messageId, null, null);
    }
    
    /**
     * <p>[概 要] ERRORログメッセージを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/28 II-V1-5-7 追加
     * @param functionName 機能名
     * @param messageId メッセージ ID
     * @param messageValue メッセージのバインド変数配列
     */
    public void writeErrorLog(String functionName, String messageId, Object[] messageValue) {
        writeErrorLog(messageId, messageId, messageValue, null);
    }
    
    /**
     * <p>[概 要] ERRORログメッセージを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/28 II-V1-5-7 追加
     * @param functionName 機能名
     * @param messageId メッセージ ID
     * @param newException Exception
     */
    public void writeErrorLog(String functionName, String messageId, Throwable newException) {
        writeErrorLog(messageId, messageId, null, newException);
    }
    
    /**
     * <p>[概 要] ERRORログメッセージを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/28 II-V1-5-7 追加
     * @param functionName 機能名
     * @param messageId メッセージ ID
     * @param messageValue メッセージのバインド変数配列
     * @param newException Exception
     */
    public void writeErrorLog(String functionName, String messageId, Object[] messageValue , Throwable newException) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(comInfo.getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValue);
        logHelper.setException(newException);
        logHelper.writeLog();
        
    }
    
    /**
     * <p>[概 要] WARNログメッセージを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/28 II-V1-5-7 追加
     * @param functionName 機能名
     * @param messageId メッセージ ID
     */
    public void writeWarningLog(String functionName, String messageId) {
        writeWarningLog(messageId, messageId, null, null);
    }
    
    /**
     * <p>[概 要] WARNログメッセージを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/28 II-V1-5-7 追加
     * @param functionName 機能名
     * @param messageId メッセージ ID
     * @param messageValue メッセージのバインド変数配列
     */
    public void writeWarningLog(String functionName, String messageId, Object[] messageValue) {
        writeWarningLog(messageId, messageId, messageValue, null);
    }
    
    /**
     * <p>[概 要] WARNログメッセージを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/28 II-V1-5-7 追加
     * @param functionName 機能名
     * @param messageId メッセージ ID
     * @param newException Exception
     */
    public void writeWarningLog(String functionName, String messageId, Throwable newException) {
        writeWarningLog(messageId, messageId, null, newException);
    }
    
    /**
     * <p>[概 要] WARNログメッセージを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/28 II-V1-5-7 追加
     * @param functionName 機能名
     * @param messageId メッセージ ID
     * @param messageValue メッセージのバインド変数配列
     * @param newException Exception
     */
    public void writeWarningLog(String functionName, String messageId, Object[] messageValue , Throwable newException) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(comInfo.getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValue);
        logHelper.setException(newException);
        logHelper.writeLog();
        
    }
    
    /**
     * <p>[概 要] INFOログメッセージを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/28 II-V1-5-7 追加
     * @param functionName 機能名
     * @param messageId メッセージ ID
     */
    public void writeInformationLog(String functionName, String messageId) {
        writeInformationLog(messageId, messageId, null);
    }
    
    /**
     * <p>[概 要] INFOログメッセージを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/28 II-V1-5-7 追加
     * @param functionName 機能名
     * @param messageId メッセージ ID
     * @param messageValue メッセージのバインド変数配列
     */
    public void writeInformationLog(String functionName, String messageId, Object[] messageValue) {

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(comInfo.getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValue);
        logHelper.writeLog();
        
    }
}
