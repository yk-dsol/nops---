package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.aircontemptsetup;

import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//CWK2-0121FC2 追加開始
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
//CWK2-0121FC2 追加終了

/**
 * <p>[概 要] 空調温度設定機能のログ出力ユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/15 CWK2-0121FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則 初版
 * @author 2006/09/15 内海 淳 CWK2-0121FC2 対応
 */
final class AirconTemptSetupLogUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupLogUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private AirconTemptSetupLogUtil() {
    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgId メッセージID
     * @param msgValue メッセージの埋め込み値
     */
    public static void writeErrorLogMsg(
            String functionName,
            String userId,
            String msgId,
            Object[] msgValue) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(msgId);
        if (msgValue != null) {
            logHelper.setMessageValues(msgValue);
        }
        logHelper.writeLog();
    }

    //CWK2-0121FC2 追加開始
    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgId メッセージID
     * @param msgValue メッセージの埋め込み値
     */
    public static void writeWarningLogMsg(
            String functionName,
            String userId,
            String msgId,
            Object[] msgValue) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(msgId);
        if (msgValue != null) {
            logHelper.setMessageValues(msgValue);
        }
        logHelper.writeLog();
    }
    //CWK2-0121FC2 追加終了
}

/*
 * $Log: AirconTemptSetupLogUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
