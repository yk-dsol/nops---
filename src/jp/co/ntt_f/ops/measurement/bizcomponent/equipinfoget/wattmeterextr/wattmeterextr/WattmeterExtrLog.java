package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.wattmeterextr.wattmeterextr;

import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
// CWK2-0097FC2 修正開始
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// CWK2-0097FC2 修正終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;


/**
 * <p>[概 要] 電力量採取機能のログクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/06 CWK2-0152 MA 対応。
 *            2006/09/15 CWK2-0097 FC2 対応。
 *            2006/10/05 CWK2-0145 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西野 淳子
 * @author 2006/09/06 野崎 啓史 CWK2-0152 MA 故障対応
 * @author 2006/09/15 野崎 啓史 CWK2-0097 FC2 故障対応
 * @author 2006/10/05 野崎 啓史 CWK2-0145 FC2 故障対応
 */
public final class WattmeterExtrLog {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WattmeterExtrLog.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(WattmeterExtrLog.class);

    /**
     * 処理開始時のメッセージ ID です。
     */
    public static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    public static final String INFO_END = "LZ00107";

    /**
     * 不正電文受信時のメッセージ ID です。
     */
    public static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * 通信異常発生時のメッセージ ID です。
     */
    public static final String ERR_COMMUNICATION = "LZ00102";

// CWK2-0152MA 削除開始
//    /**
//     * DB検索結果なしのメッセージIDです。
//     */
//    public static final String ERR_DB = "LZ00108";
// CWK2-0152MA 削除終了

    /**
     * データベース異常のメッセージIDです。
     */
    public static final String ERR_UNIT = "LZ00101";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    public static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力するシステム異常ログのメッセージ ID です。
     */
    public static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    // CWK2-0145FC2 追加開始
    /**
     * 通信サーバのIPアドレスが取得できなかった場合のメッセージ ID です。
     */
    private static final String NO_MEDIATIONSERVERIP = "LZ00122";
    // CWK2-0145FC2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private WattmeterExtrLog() { }

    /**
     * <p>[概 要] 不正電文受信時のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    public static void writeErrorLogMsg(String functionName, String userId) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_ABNORMAL_MSG_RECEIPT);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 通信エラー時の致命的エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param e 致命的エラーログの出力原因となった例外
     */
    public static void writeFatalLogComm(String functionName, String userId,
                    ComwareEisConnectionException e) {
        // CWK2-0097FC2 修正行
        //FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_COMMUNICATION);
        logHelper.setMessageValues(new Object[] {"計測情報収集サーバ～通信サーバ"});
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 通信SVのIPが取得できなかった（null）場合の警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/10/05 CWK2-0145 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param centDivId センタ接続装置ID
     */
    public static void writeLogNoMediationServerIp(String functionName, String userId, String centDivId) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(NO_MEDIATIONSERVERIP);
        logHelper.setMessageValues(new Object[]{centDivId});
        logHelper.writeLog();
    }

// CWK2-0152MA 削除開始
//    /**
//     * <p>[概 要] DB検索結果がない場合のエラーログを出力します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param functionName 実行機能名
//     * @param userId ユーザID
//     * @param table テーブル名
//     * @param key 検索キー
//     */
//    public static void writeDBErrorLog(String functionName, String userId, String table,
//                    String key) {
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(functionName);
//        logHelper.setUserId(userId);
//        logHelper.setMessageId(ERR_DB);
//        logHelper.setMessageValues(new Object[] {table, key});
//        logHelper.writeLog();
//    }
// CWK2-0152MA 削除終了
}
/*
 * $Log: WattmeterExtrLog.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
