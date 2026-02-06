package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// CWK2-0034FC2 追加行
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;

/**
 * <p>[概 要] 一般設備遠隔制御機能のログクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/17 CWK2-0034 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/08/17 野崎 啓史 CWK2-0034 FC2 故障対応
 */
public final class GeneralEquipRemoteCtrlLogUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlLogUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 入力電文不正の場合に出力する異常ログのメッセージＩＤです。
     */
    public static final String MESSAGE_ERROR = "LZ00105";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージＩＤです。
     */
    public static final String RELEASE_ERROR = "LZ00110";

    /**
     * パラメータ設定異常の場合に出力する異常ログのメッセージＩＤです。
     */
    public static final String PARAMETER_SET_ERROR = "LZ00111";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージＩＤです。
     */
    public static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 激甚状態チェックエラーの場合に出力するメッセージＩＤです。
     */
    public static final String GEKIJIN_ERROR = "LZ00114";

    /**
     * 異常ログの埋め込み文字列（ユーザＩＤ）です。
     */
    public static final String MSGVALUES_USERID = "ユーザＩＤ";

    /**
     * 異常ログの埋め込み文字列（ユーザＩＤ）です。
     */
    public static final String MSGVALUES_USERNAME = "ユーザ名称";

    /**
     * 異常ログの埋め込み文字列（ユーザＩＤ）です。
     */
    public static final String MSGVALUES_COMPANYNM = "ユーザ所属会社";

    /**
     * 異常ログの埋め込み文字列（ユーザＩＤ）です。
     */
    public static final String MSGVALUES_BUSYONM = "ユーザ所属部署名";

    /**
     * 異常ログの埋め込み文字列（ＩＰアドレス）です。
     */
    public static final String MSGVALUES_IPADDRESS = "ＩＰアドレス";

    /**
     * 異常ログの埋め込み文字列（セッションＩＤ）です。
     */
    public static final String MSGVALUES_SESSIONID = "セッションＩＤ";

    /**
     * 異常ログの埋め込み文字列（東西ＯＰＣ識別ＣＤ）です。
     */
    public static final String MSGVALUES_OPCSBTCD = "東西ＯＰＣ識別ＣＤ";

    /**
     * 異常ログの埋め込み文字列（情報取得フラグ）です。
     */
    public static final String MSGVALUES_INFOGETFLAG = "情報取得フラグ";

    /**
     * 異常ログの埋め込み文字列（監視装置ＩＤ）です。
     */
    public static final String MSGVALUES_SOTIID = "監視装置ＩＤ";

    /**
     * 異常ログの埋め込み文字列（要求管理ＩＤ）です。
     */
    public static final String MSGVALUES_YOUKYUKID = "要求管理ＩＤ";

    /**
     * 異常ログの埋め込み文字列（ＲＥ／装置識別フラグ）です。
     */
    public static final String MSGVALUES_RECONCTFLAG = "ＲＥ／装置識別フラグ";

    /**
     * 異常ログの埋め込み文字列（遠隔制御項目番号）です。
     */
    public static final String MSGVALUES_SEIGYOKOMOKU = "遠隔制御項目番号";

    /**
     * 異常ログの埋め込み文字列（強制フラグ）です。
     */
    public static final String MSGVALUES_COMPULACTFLAG = "強制フラグ";

    /**
     * 異常ログの埋め込み文字列（デバイスフラグ）です。
     */
    public static final String MSGVALUES_DIVSBTFLAG = "デバイスフラグ";

    /**
     * 異常ログの埋め込み文字列（ＲＥ／装置識別フラグ + 遠隔制御項目番号）です。
     */
    public static final String MSGVALUES_RECONCTFLAG_SEIGYOKOMOKU = "ＲＥ／装置識別フラグ + 遠隔制御項目番号";

    /**
     * 異常ログの埋め込み文字列（遠隔制御設定ＩＤ）です。
     */
    public static final String MSGVALUES_ENKSEID = "遠隔制御設定ＩＤ";

    /**
     * 異常ログの埋め込み文字列（要求管理ＩＤ + 遠隔制御設定ＩＤ）です。
     */
    public static final String MSGVALUES_YOUKYUID_ENKSEID = "要求管理ＩＤ + 遠隔制御設定ＩＤ";

    /**
     * 異常ログの埋め込み文字列（情報名）です。
     */
    public static final String MSGVALUES_INFONAME = "情報名";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private GeneralEquipRemoteCtrlLogUtil() {

    }


    /**
     * <p>[概 要] 異常ログを出力します。</p>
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
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] msgValuseによって埋め込み文字列を指定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザＩＤ
     * @param messageId メッセージＩＤ
     * @param msgValuse 埋め込み文字列
     */
    public static void writeFatalLog(String functionName, String userId,
                    String messageId, String[] msgValuse) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(msgValuse);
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
     * <p>[概 要] 処理異常ログを出力します。</p>
     * <p>[詳 細] msgValuseによって埋め込み文字列を指定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザＩＤ
     * @param messageId メッセージＩＤ
     * @param msgValues 埋め込み文字列
     */
    public static void writeErrorLog(String functionName, String userId,
                    String messageId, String[] msgValues) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(msgValues);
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
 * $Log: GeneralEquipRemoteCtrlLogUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
