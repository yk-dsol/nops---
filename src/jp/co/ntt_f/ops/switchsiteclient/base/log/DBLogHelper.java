package jp.co.ntt_f.ops.switchsiteclient.base.log;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.switchsiteclient.support.general.switchsite.SwitchSiteCL;

/**
 * <p>[概 要] DBログ登録用のHelperクラス。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/28 III-V1-5-1 新規。</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1 $</p>
 * @author 2017/06/28 土屋 裕児
 */
public class DBLogHelper {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DBLogHelper.java,v 1.1 2017/06/29 09:00:38 y-tuchiya Exp $";
    
    /**
     * ログ登録先(対向サイト)DBコネクション。
     */
    DBConnection conct;
    
    /**
     * <p>[概 要] コンストラクタ。</p>
     * <p>[詳 細] インスタンスのパラメータ(サイト切替切戻の処理(CD))をスーパークラスに引き継ぐ。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param switchSiteCL サイト切替画面オブジェクト
     */
    public DBLogHelper(SwitchSiteCL switchSiteCL) {
        
        // 対向サイトのDBコネクション取得
        if (switchSiteCL.getResultOperatingSiteFlg() == SwitchSiteCL.GENYOU_OPERATING) {
            // サイト切替の場合、現用サイトのDBコネクションを返す。
            conct = switchSiteCL.getYobiDBconct();
        } 
        else if (switchSiteCL.getResultOperatingSiteFlg() == SwitchSiteCL.YOBI_OPERATING) {
            // サイト切戻の場合、予備サイトのDBコネクションを返す。
            conct = switchSiteCL.getGenyouDBconct();
        }
        
    }
    
    /**
     * <p>[概 要] FATAL DBログの登録用 メソッド。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/28 III-V1-5-1 新規。</p>
     * @param functionName 機能名
     * @param messageId メッセージID
     */
    public void insertFatalErrorDBLog(String functionName, String messageId) {
        insertFatalErrorDBLog(functionName, messageId, null, null);
    }
    
    /**
     * <p>[概 要] FATAL DBログの登録用 メソッド。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/28 III-V1-5-1 新規。</p>
     * @param functionName 機能名
     * @param messageId メッセージID
     * @param messageValue メッセージのバインド変数配列
     */
    public void insertFatalErrorDBLog(String functionName, String messageId, Object[] messageValue) {
        insertFatalErrorDBLog(functionName, messageId, messageValue, null);
    }
    
    /**
     * <p>[概 要] FATAL DBログの登録用 メソッド。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/28 III-V1-5-1 新規。</p>
     * @param functionName 機能名
     * @param messageId メッセージID
     * @param newException Exception
     */
    public void insertFatalErrorDBLog(String functionName, String messageId, Throwable newException) {
        insertFatalErrorDBLog(functionName, messageId, null, newException);
    }
    
    /**
     * <p>[概 要] ERROR DBログの登録用 メソッド。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/28 III-V1-5-1 新規。</p>
     * @param functionName 機能名
     * @param messageId メッセージID
     * @param messageValue メッセージのバインド変数配列
     * @param newException Exception
     */
    public void insertFatalErrorDBLog(String functionName, String messageId, Object[] messageValue , Throwable newException) {
        FatalErrorDBLogHelper logHelper = new FatalErrorDBLogHelper();
        logHelper.insertFatalErrorDBLog(conct, functionName, messageId, messageValue, newException);
    }
    
    /**
     * <p>[概 要] ERROR DBログの登録用 メソッド。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/28 III-V1-5-1 新規。</p>
     * @param functionName 機能名
     * @param messageId メッセージID
     */
    public void insertErrorDBLog(String functionName, String messageId) {
        insertErrorDBLog(functionName, messageId, null, null);
    }
    
    /**
     * <p>[概 要] ERROR DBログの登録用 メソッド。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/28 III-V1-5-1 新規。</p>
     * @param functionName 機能名
     * @param messageId メッセージID
     * @param messageValue メッセージのバインド変数配列
     */
    public void insertErrorDBLog(String functionName, String messageId, Object[] messageValue) {
        insertErrorDBLog(functionName, messageId, messageValue, null);
    }
    
    /**
     * <p>[概 要] ERROR DBログの登録用 メソッド。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/28 III-V1-5-1 新規。</p>
     * @param functionName 機能名
     * @param messageId メッセージID
     * @param newException Exception
     */
    public void insertErrorDBLog(String functionName, String messageId, Throwable newException) {
        insertErrorDBLog(functionName, messageId, null, newException);
    }
    
    /**
     * <p>[概 要] ERROR DBログの登録用 メソッド。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/28 III-V1-5-1 新規。</p>
     * @param functionName 機能名
     * @param messageId メッセージID
     * @param messageValue メッセージのバインド変数配列
     * @param newException Exception
     */
    public void insertErrorDBLog(String functionName, String messageId, Object[] messageValue , Throwable newException) {
        ErrorDBLogHelper logHelper = new ErrorDBLogHelper();
        logHelper.insertErrorDBLog(conct, functionName, messageId, messageValue, newException);
    }
    
    /**
     * <p>[概 要] WARN DBログの登録用 メソッド。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/28 III-V1-5-1 新規。</p>
     * @param functionName 機能名
     * @param messageId メッセージID
     */
    public void insertWarningDBLog(String functionName, String messageId) {
        insertWarningDBLog(functionName, messageId, null, null);
    }
    
    /**
     * <p>[概 要] WARN DBログの登録用 メソッド。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/28 III-V1-5-1 新規。</p>
     * @param functionName 機能名
     * @param messageId メッセージID
     * @param messageValue メッセージのバインド変数配列
     */
    public void insertWarningDBLog(String functionName, String messageId, Object[] messageValue) {
        insertWarningDBLog(functionName, messageId, messageValue, null);
    }
    
    /**
     * <p>[概 要] WARN DBログの登録用 メソッド。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/28 III-V1-5-1 新規。</p>
     * @param functionName 機能名
     * @param messageId メッセージID
     * @param newException Exception
     */
    public void insertWarningDBLog(String functionName, String messageId, Throwable newException) {
        insertWarningDBLog(functionName, messageId, null, newException);
    }
    
    /**
     * <p>[概 要] WARN DBログの登録用 メソッド。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/28 III-V1-5-1 新規。</p>
     * @param functionName 機能名
     * @param messageId メッセージID
     * @param messageValue メッセージのバインド変数配列
     * @param newException Exception
     */
    public void insertWarningDBLog(String functionName, String messageId, Object[] messageValue , Throwable newException) {
        WarningDBLogHelper logHelper = new WarningDBLogHelper();
        logHelper.insertWarningDBLog(conct, functionName, messageId, messageValue, newException);
    }
    
    /**
     * <p>[概 要] INFO DBログの登録用 メソッド。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/28 III-V1-5-1 新規。</p>
     * @param functionName 機能名
     * @param messageId メッセージID
     */
    public void insertInformationDBLog(String functionName, String messageId) {
        insertInformationDBLog(functionName, messageId, null);
    }
    
    /**
     * <p>[概 要] INFO DBログの登録用 メソッド。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/28 III-V1-5-1 新規。</p>
     * @param functionName 機能名
     * @param messageId メッセージID
     * @param messageValue メッセージのバインド変数配列
     */
    public void insertInformationDBLog(String functionName, String messageId, Object[] messageValue) {
        InformationDBLogHelper logHelper = new InformationDBLogHelper();
        logHelper.insertInformationDBLog(conct, functionName, messageId, messageValue);
    }
}
