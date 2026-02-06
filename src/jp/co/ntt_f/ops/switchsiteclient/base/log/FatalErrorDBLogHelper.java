package jp.co.ntt_f.ops.switchsiteclient.base.log;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;

/**
 * <p>[概 要] FATAL DBログの登録クラス。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/28 III-V1-5-1 新規。</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1 $</p>
 * @author 2017/06/28 土屋 裕児
 */
public class FatalErrorDBLogHelper extends FatalErrorLogHelper{
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FatalErrorDBLogHelper.java,v 1.1 2017/06/29 09:00:38 y-tuchiya Exp $";
    
    /**
     * 端末共通情報を取得です。
     */
    private ClientCommonInfo comInfo = ClientCommonInfo.getInstance();
    
    /**
     * <p>[概 要] ERRORログ用のメッセージを登録。</p>
     * <p>[詳 細] 登録用のメッセージを作成してログの登録処理を呼び出す。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/28 III-V1-5-1 新規。</p>
     * @param conct DBコネクション
     * @param functionName 機能名
     * @param messageId メッセージID
     * @param messageValue メッセージのバインド変数配列
     * @param newException Exception
     */
    void insertFatalErrorDBLog(DBConnection conct, String functionName, String messageId, Object[] messageValue , Throwable newException) {
        
        // ログ登録用メッセージ作成
        setExecutorName(functionName);
        setUserId(comInfo.getUserId());
        setMessageId(messageId);
        setMessageValues(messageValue);
        setException(newException);
        
        String message = "FATAL|" + toLogMessage();
        
        // DBへのログレコード登録
        BaseDBLog dbLog = new BaseDBLog();
        dbLog.insertDBLog(conct, message);
        
    }
}
