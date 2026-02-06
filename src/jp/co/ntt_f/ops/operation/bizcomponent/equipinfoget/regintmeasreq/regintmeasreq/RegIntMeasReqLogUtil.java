package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasreq.regintmeasreq;

// CWK2-0112FC2 修正開始
//// CWK2-0021 FC2 削除行
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
// CWK2-0112FC2 修正終了
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 定間隔計測要求機能のログユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/16 CWK2-0021 FC2 対応。
 *            2006/09/20 CWK2-0112 FC2 対応。
 *            2006/10/04 CWK2-0147 FC2 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/08/16 鈴木 加奈 CWK2-0021 FC2 故障対応
 * @author 2006/09/20 野崎 啓史 CWK2-0112 FC2 故障対応
 * @author 2006/10/04 野崎 啓史 CWK2-0147 FC2 故障対応
 */
final class RegIntMeasReqLogUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasReqLogUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RegIntMeasReqLogUtil.class);

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 通信異常発生時のメッセージ ID です。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * 設備状態管理機能チェックエラー時のメッセージ ID です。
     */
    private static final String ERR_EQUIPSTAT_CHECK = "LC14001";

    // CWK2-0147FC2 追加開始
    /**
     * 通信サーバのIPアドレスが取得できなかった場合のメッセージ ID です。
     */
    private static final String NO_MEDIATIONSERVERIP = "LZ00122";
    // CWK2-0147FC2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private RegIntMeasReqLogUtil() {
    }

    /**
     * <p>[概 要] 開始ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    public static void writeStartLog(String functionName, String userId) {

        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(functionName);
        infoLogHelper.setUserId(userId);
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[]{functionName});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 終了ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    public static void writeEndLog(String functionName, String userId) {

        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(functionName);
        infoLogHelper.setUserId(userId);
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[]{functionName});
        infoLogHelper.writeLog();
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

        // CWK2-0112FC2 修正行
        //FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_COMMUNICATION);
        logHelper.setMessageValues(new Object[]{"配信・業務サーバ～通信サーバ"});
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 通信エラー時の警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/09/20 CWK2-0112 FC2 対応により追加</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param e 致命的エラーログの出力原因となった例外
     */
    public static void writeWarningLogComm(String functionName, String userId,
                                                    ComwareEisConnectionException e) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_COMMUNICATION);
        logHelper.setMessageValues(new Object[]{"配信・業務サーバ～通信サーバ"});
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 設備状態管理機能チェックエラー時のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param reqName 要求名
     * @param procResult 処理結果
     */
    public static void writeErrorLogEquipStat(String functionName, String userId,
                                                 String reqName, int procResult) {
        // CWK2-0021 FC2 修正行
        //ErrorLogHelper logHelper = new ErrorLogHelper();
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_EQUIPSTAT_CHECK);
        logHelper.setMessageValues(new Object[]{reqName, new Integer(procResult)});
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 通信SVのIPが取得できなかった（null）場合のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/10/04 CWK2-0147 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param centDivId センタ接続装置ID
     */
    static void writeErrorLogNoMediationServerIp(String functionName, String userId, String centDivId) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(NO_MEDIATIONSERVERIP);
        logHelper.setMessageValues(new Object[]{centDivId});
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 通信SVのIPが取得できなかった（null）場合の警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/10/04 CWK2-0147 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param centDivId センタ接続装置ID
     */
    static void writeWarnLogNoMediationServerIp(String functionName, String userId, String centDivId) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(NO_MEDIATIONSERVERIP);
        logHelper.setMessageValues(new Object[]{centDivId});
        logHelper.writeLog();
    }

}

/*
 * $Log: RegIntMeasReqLogUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
