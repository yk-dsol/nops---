package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// CWK2-0096FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
// CWK2-0010FC2 追加行
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;

/**
 * <p>[概 要] 定時隔計測採取機能のログ出力のためのユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/16 CWK2-0010 FC2, CWK2-0011 FC2, CWK2-0012 FC2, CWK2-0013 FC2,
 *                       CWK2-0014 FC2, CWK2-0015 FC2, CWK2-0017 FC2, CWK2-0018 FC2
 *                       CWK2-0022 FC2, CWK2-0081 FC2 対応。
 *            2006/09/21 CWK2-0096 FC2 対応。
 *            2006/10/05 CWK2-0144 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/08/16 野崎 啓史 CWK2-0010 FC2, CWK2-0011 FC2, CWK2-0012 FC2, CWK2-0013 FC2,
 *                               CWK2-0014 FC2, CWK2-0015 FC2, CWK2-0017 FC2, CWK2-0018 FC2
 *                               CWK2-0022 FC2, CWK2-0081 FC2 故障対応
 * @author 2006/09/21 野崎 啓史 CWK2-0096 FC2 故障対応
 * @author 2006/10/05 野崎 啓史 CWK2-0144 FC2 故障対応
 */
final class FixtimeMeasExtrLogUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasExtrLogUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
                = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasExtrLogUtil.class);

    // CWK2-0144FC2 追加開始
    /**
     * 通信サーバのIPアドレスが取得できなかった場合のメッセージ ID です。
     */
    private static final String NO_MEDIATIONSERVERIP = "LZ00122";
    // CWK2-0144FC2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private FixtimeMeasExtrLogUtil() {
    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgId メッセージID
     */
    public static void writeErrorLog(String functionName, String userId, String msgId) {

        writeErrorLog(functionName, userId, msgId, null);

    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgId メッセージID
     * @param msgValue メッセージのプレースホルダに埋め込む値
     */
    public static void writeErrorLog(String functionName, String userId, String msgId, Object[] msgValue) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(msgId);
        if (msgValue != null) {
            logHelper.setMessageValues(msgValue);
        }
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0010 FC2, CWK2-0011 FC2, CWK2-0012 FC2, CWK2-0013 FC2, CWK2-0014 FC2,
     *            CWK2-0015 FC2, CWK2-0017 FC2, CWK2-0018 FC2, CWK2-0022 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgId メッセージID
     */
    public static void writeInfoLog(String functionName, String userId, String msgId) {

        writeInfoLog(functionName, userId, msgId, null);

    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0010 FC2, CWK2-0011 FC2, CWK2-0012 FC2, CWK2-0013 FC2, CWK2-0014 FC2,
     *            CWK2-0015 FC2, CWK2-0017 FC2, CWK2-0018 FC2, CWK2-0022 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgId メッセージID
     * @param msgValue メッセージのプレースホルダに埋め込む値
     */
    public static void writeInfoLog(String functionName, String userId, String msgId, Object[] msgValue) {

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(msgId);
        if (msgValue != null) {
            logHelper.setMessageValues(msgValue);
        }
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 通信エラー時の致命的エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param e EIS通信異常発生時の例外
     */
    public static void writeFatalLogComm(String functionName, String userId, ComwareEisConnectionException e) {

        // CWK2-0096FC2 修正行
        //FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId("LZ00102");
        logHelper.setMessageValues(new Object[]{"計測情報収集サーバ～通信サーバ"});
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 通信エラー時の警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/10/05 CWK2-0144 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param e EIS通信異常発生時の例外
     */
    public static void writeWarnLogComm(String functionName, String userId, ComwareEisConnectionException e) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId("LZ00102");
        logHelper.setMessageValues(new Object[]{"計測情報収集サーバ～通信サーバ"});
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 激甚切替／切戻中のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    public static void writeErrorGekijin(String functionName, String userId) {

        // CWK2-0081FC2 修正開始
        //ErrorLogHelper logHelper = new ErrorLogHelper();
        InformationLogHelper logHelper = new InformationLogHelper();
        // CWK2-0081FC2 修正終了
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId("LZ00114");
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 通信SVのIPが取得できなかった（null）場合の警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/10/05 CWK2-0144 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param centDivId センタ接続装置ID
     */
    public static void writeWarnLogNoServerIp(String functionName, String userId, String centDivId) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(NO_MEDIATIONSERVERIP);
        logHelper.setMessageValues(new Object[]{centDivId});
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 通信SVのIPが取得できなかった（null）場合の処理異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/10/05 CWK2-0144 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param centDivId センタ接続装置ID
     */
    public static void writeErrorLogNoServerIp(String functionName, String userId, String centDivId) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(NO_MEDIATIONSERVERIP);
        logHelper.setMessageValues(new Object[]{centDivId});
        logHelper.writeLog();
    }

}

/*
 * $Log: FixtimeMeasExtrLogUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
