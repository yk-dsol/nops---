package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0123FC2 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;

/**
 * <p>[概 要] 診断情報収集機能のログ出力クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2006/09/20 CWK2-0123 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/09/20 野崎 啓史 CWK2-0123 FC2 故障対応
 */
final class CheckInfoCollectLogUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoCollectLogUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(CheckInfoCollectLogUtil.class);

    /**
     * 通信異常発生時のメッセージIDです。
     */
    static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1856";

    /**
     * 処理開始時のメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 不正電文受信のメッセージIDです。
     */
    private static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * DB検索結果がない時のメッセージIDです。
     */
    private static final String ERR_NO_DATA = "LZ00108";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private CheckInfoCollectLogUtil() {
    }

    /**
     * <p>[概 要] 開始ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    static void writeStartLog(String functionName, String userId) {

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
    static void writeEndLog(String functionName, String userId) {

        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(functionName);
        infoLogHelper.setUserId(userId);
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[]{functionName});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 不正電文受信時のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    public static void writeMsgErrorLog(String functionName, String userId) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_ABNORMAL_MSG_RECEIPT);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] DB検索結果がない時のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     * @param table テーブル名
     * @param key 検索キー
     */
    static void writeDBErrorLog(String userId, String table, String key) {

        // CWK2-0123FC2 修正行
        //ErrorLogHelper logHelper = new ErrorLogHelper();
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_ID);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_NO_DATA);
        logHelper.setMessageValues(new Object[] {table, key});
        logHelper.writeLog();
    }

}

/*
 * $Log: CheckInfoCollectLogUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
