package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodisp;

import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// CWK2-0034FC2 追加行
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;


/**
 * <p>[概 要] 運転状態取得機能のログクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/17 CWK2-0034 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/08/17 野崎 啓史 CWK2-0034 FC2 故障対応
 */
public final class OpeStatGetLogUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatGetLogUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージＩＤです。
     */
    public static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージＩＤです。
     */
    public static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 入力電文不正の場合に出力する異常ログのメッセージＩＤです。
     */
    public static final String MESSAGE_ERROR = "LZ00105";

    /**
     * 激甚状態エラーの場合に出力する異常ログのメッセージＩＤです。
     */
    public static final String GEKIJIN_STAT_ERROR = "LZ00114";

    /**
     * 異常ログの埋め込み文字列（ReqStartOpeStatGet）です。
     */
    public static final String MSGVALUES_REQSTARTOPESTATGET = "ReqStartOpeStatGet";

    /**
     * 異常ログの埋め込み文字列（ReqEndOpeStatGet）です。
     */
    public static final String MSGVALUES_REQENDOPESTATGET = "ReqEndOpeStatGet";

    /**
     * ＩＰアドレスの長さです。
     */
    public static final int LENGTH_IPADDRESS = 39;

    /**
     * セッションＩＤ＋画面ＩＤの長さです。
     */
    public static final int LENGTH_SESSIDFRAMEID = 25;

    /**
     * ユーザＩＤの長さです。
     */
    public static final int LENGTH_USERID = 15;

    /**
     * 監視装置ＩＤの長さです。
     */
    public static final int LENGTH_SOTIID = 32;

    /**
     * 処理番号の長さです。
     */
    public static final int LENGTH_SHORINO = 2;

    /**
     * ユーザ名称の長さです。
     */
    public static final int LENGTH_USERNAME = 30;

    /**
     * ユーザ所属会社名の長さです。
     */
    public static final int LENGTH_COMPANYNM = 40;

    /**
     * ユーザ所属部署名の長さです。
     */
    public static final int LENGTH_BUSYONM = 60;

    /**
     * 要求管理ＩＤの長さです。
     */
    public static final int LENGTH_YOUKYUKID = 16;

    /**
     * 運転状態グループＩＤの長さです。
     */
    public static final int LENGTH_UNTNGID = 16;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private OpeStatGetLogUtil() {

    }


    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザＩＤ
     * @param messageId メッセージＩＤ
     */
    public static void writeFatalLog(String functionName, String userId, String messageId) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.writeLog();
    }


    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] msgValuseによって埋め込み文字列を指定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザＩＤ
     * @param messageId メッセージＩＤ
     * @param msgValues 埋め込み文字列
     */
    public static void writeFatalLog(String functionName, String userId,
                    String messageId, String[] msgValues) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(msgValues);
        logHelper.writeLog();
    }


    /**
     * <p>[概 要] 処理異常ログを出力します。</p>
     * <p>[詳 細] msgValuseによって埋め込み文字列を指定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザＩＤ
     * @param messageId メッセージＩＤ
     */
    public static void writeErrorLog(String functionName, String userId,
                    String messageId) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.writeLog();
    }


    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザＩＤ
     * @param messageId メッセージＩＤ
     * @param e 警告ログの出力原因となった例外
     */
    public static void writeWarningLog(String functionName, String userId,
                    String messageId, Exception e) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0034 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザＩＤ
     * @param messageId メッセージＩＤ
     */
    public static void writeInfoLog(String functionName, String userId, String messageId) {

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.writeLog();
    }
}

/*
 * $Log: OpeStatGetLogUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
