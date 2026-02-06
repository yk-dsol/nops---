package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.dayreptinfoextr;

import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0116FC2 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;


/**
 * <p>[概 要] 日報情報採取機能のログクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/21 CWK2-0116 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福島 徹
 * @author 2006/09/21 野崎 啓史 CWK2-0116 FC2 故障対応
 */
final class DayReptInfoExtrLog {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DayReptInfoExtrLog.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(DayReptInfoExtrLog.class);

    /**
     * 処理開始時のメッセージ ID です。
     */
    protected static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    protected static final String INFO_END = "LZ00107";

    /**
     * 不正電文受信時のメッセージ ID です。
     */
    protected static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * 通信異常発生時のメッセージ ID です。
     */
    protected static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * DB検索結果なしのメッセージIDです。
     */
    protected static final String ERR_DB = "LZ00108";

    /**
     * データベース異常のメッセージIDです。
     */
    protected static final String ERR_UNIT = "LZ00101";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    protected static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力するシステム異常ログのメッセージ ID です。
     */
    protected static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";



    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private DayReptInfoExtrLog() { }

    /**
     * <p>[概 要] 不正電文受信時のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    protected static final void writeErrorLogMsg(String functionName, String userId) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_ABNORMAL_MSG_RECEIPT);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] DB検索結果がない場合のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param table テーブル名
     * @param key 検索キー
     */
    protected static final void writeDBErrorLog(String functionName, String userId, String table,
                    String key) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_DB);
        logHelper.setMessageValues(new Object[] {table, key});
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] DB検索結果がない場合の警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0116 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param table テーブル名
     * @param key 検索キー
     */
    protected static final void writeDBWarningLog(String functionName, String userId, String table,
                    String key) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_DB);
        logHelper.setMessageValues(new Object[] {table, key});
        logHelper.writeLog();
    }
}
/*
 * $Log: DayReptInfoExtrLog.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
