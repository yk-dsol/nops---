package jp.co.ntt_f.ops.operation.bizcomponent.test.test.remotetestcollect;

import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
// CWK2-0114 FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
// CWK2-0114,0134FC2 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;

/**
 * <p>[概 要] 遠隔試験収集機能のログ出力のためのユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/17 CWK2-0034 FC2 対応。
 *            2006/09/19 CWK2-0114 FC2, CWK2-0134 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/08/17 野崎 啓史 CWK2-0034 FC2 故障対応
 * @author 2006/09/19 野崎 啓史 CWK2-0114 FC2, CWK2-0134 FC2 故障対応
 */
final class RemoteTestCollectLogUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestCollectLogUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RemoteTestCollectLogUtil.class);

    /**
     * 不正電文受信時のメッセージ ID です。
     */
    private static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * 通信異常発生時のメッセージ ID です。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private RemoteTestCollectLogUtil() {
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
        infoLogHelper.setMessageId("LZ00106");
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
        infoLogHelper.setMessageId("LZ00107");
        infoLogHelper.setMessageValues(new Object[]{functionName});
        infoLogHelper.writeLog();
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
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0134 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgId メッセージID
     * @param msgValue メッセージのプレースホルダに埋め込む値
     */
    public static void writeWarningLog(String functionName, String userId, String msgId, Object[] msgValue) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(msgId);
        if (msgValue != null) {
            logHelper.setMessageValues(msgValue);
        }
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

        // CWK2-0034FC2 修正開始
        //ErrorLogHelper logHelper = new ErrorLogHelper();
        InformationLogHelper logHelper = new InformationLogHelper();
        // CWK2-0034FC2 修正終了
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId("LZ00114");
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
    public static void writeFatalLogComm(String functionName, String userId, ComwareEisConnectionException e) {

        // CWK2-0114 FC2 修正行
        //FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId("LZ00102");
        logHelper.setMessageValues(new Object[]{"配信・業務サーバ～通信サーバ"});
        logHelper.setException(e);
        logHelper.writeLog();
    }

}

/*
 * $Log: RemoteTestCollectLogUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
