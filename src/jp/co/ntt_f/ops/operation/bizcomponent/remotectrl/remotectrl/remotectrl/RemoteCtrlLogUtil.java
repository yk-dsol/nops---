package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrl.remotectrl;

//CWK2-0129FC2 削除開始
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//CWK2-0129FC2 削除終了
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
// CWK2-0148FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0129FC2 追加開始
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
//CWK2-0129FC2 追加終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0148FC2 削除行
//import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 遠隔制御機能のログ出力のためのユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/16 CWK2-0023 FC2 対応。
 *            2006/09/12 CWK2-0129 FC2 対応。
 *            2006/10/03 CWK2-0148 FC2 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之 初版
 * @author 2006/08/16 鈴木 加奈 CWK2-0023 FC2 故障対応
 * @author 2006/09/12 内海 淳 CWK2-0129 FC2 対応
 * @author 2006/10/03 野崎 啓史 CWK2-0148 FC2 故障対応
 */
final class RemoteCtrlLogUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlLogUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RemoteCtrlLogUtil.class);

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 対象データなしのメッセージIDです。
     */
    private static final String ERR_NO_DATA = "LZ00108";

    /**
     * 遠隔制御結果異常のメッセージIDです。
     */
    private static final String ERR_RESULT = "LD02001";

    // CWK2-0148FC2 追加開始
    /**
     * 通信サーバのIPアドレスが取得できなかった場合のメッセージ ID です。
     */
    private static final String NO_MEDIATIONSERVERIP = "LZ00122";
    // CWK2-0148FC2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private RemoteCtrlLogUtil() {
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
        infoLogHelper.setMessageValues(new Object[] {functionName});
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
        infoLogHelper.setMessageValues(new Object[] {functionName});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告ログ(対象データなし)を出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param table テーブル名
     * @param key 検索キー
     */
    public static void writeNoDataLog(String functionName, String userId, String table, String key) {

        //CWK2-0129FC2 修正開始
        //ErrorLogHelper logHelper = new ErrorLogHelper();
        WarningLogHelper logHelper = new WarningLogHelper();
        //CWK2-0129FC2 修正終了
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_NO_DATA);
        logHelper.setMessageValues(new Object[] {table, key});
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] エラーログ(遠隔制御結果異常)を出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param errCd エラーコード
     */
    public static void writeAbnormalLog(String functionName, String userId, String errCd) {

        // CWK2-0023 FC2 修正行
        //ErrorLogHelper logHelper = new ErrorLogHelper();
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_RESULT);
        logHelper.setMessageValues(new Object[] {errCd});
        logHelper.writeLog();
    }

// CWK2-0148FC2 削除開始
//    /**
//     * <p>[概 要] 通信エラー時の致命的エラーログを出力します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param functionName 実行機能名
//     * @param userId ユーザID
//     * @param e 致命的エラーログの出力原因となった例外
//     */
//    public static void writeFatalLogComm(String functionName, String userId, ComwareEisConnectionException e) {
//        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
//        logHelper.setExecutorName(functionName);
//        logHelper.setUserId(userId);
//        logHelper.setMessageId(RemoteCtrlConstants.FUNCTION_ID);
//        logHelper.setMessageValues(new Object[] {"業務サーバ～通信サーバ"});
//        logHelper.setException(e);
//        logHelper.writeLog();
//    }
// CWK2-0148FC2 削除終了

    /**
     * <p>[概 要] 通信SVのIPが取得できなかった（null）場合のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/10/03 CWK2-0148 FC2 対応により追加。</p>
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


}

/*
 * $Log: RemoteCtrlLogUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
