package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
// CWK2-0080FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
// CWK2-0026S後 追加行
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;

/**
 * <p>[概 要] ログ出力のためのユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/5/30 CWK2-0158 SP 対応。
 *            2006/08/09 CWK2-0080 FC2 対応。
 *            2006/12/26 CWK2-0026S後 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/05/30 鈴木 加奈 CWK2-0158 SP 機能改善
 * @author 2006/08/09 広瀬 直之 CWK2-0080 FC2
 * @author 2006/12/26 中村 哲也 CWK2-0026S後
 */
public final class EquipLogUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipLogUtil.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージIDです。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 激甚切替／切戻中により処理を中止する場合に出力するエラーログのメッセージ ID です。
     */
    private static final String GEKIJIN_STOP_ERROR = "LZ00114";

    /**
     * SYSTEM異常ログのメッセージ ID です。
     */
    private static final String SYSTEM_ERROR = "LZ00104";

    // CWK2-0026S後 追加開始
    /**
     * 全国共通データの取り込みに失敗した場合のメッセージIDです。
     */
    private static final String COMDATA_CREATE_ERROR = "LA00036";
    // CWK2-0026S後 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private EquipLogUtil() {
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
     * <p>[概 要] リソースの解放警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param e 警告ログの出力原因となった例外
     */
    public static void writeReleaseWarningLog(String functionName, String userId, Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param e 警告ログの出力原因となった例外
     */
    public static void writeSystemWarningLog(String functionName, String userId, Exception e) {
        // CWK2-0158 SP 修正行
//        WarningLogHelper logHelper = new WarningLogHelper();
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(SYSTEM_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 激甚切替／切戻中情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    //  CWK2-0080FC2 修正開始
    //public static void writeGekijinErrorLog(String functionName, String userId) {
    public static void writeGekijinInfoLog(String functionName, String userId) {
        //ErrorLogHelper logHelper = new ErrorLogHelper();
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(GEKIJIN_STOP_ERROR);
        logHelper.writeLog();
    }
    // CWK2-0080FC2 修正終了

    /**
     * <p>[概 要] 接続の取得異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    public static void writeConnTimeoutFatalLog(String functionName, String userId) {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param e 異常ログの出力原因となった例外
     */
    public static void writeFatalLog(String functionName, String userId, Exception e) {
        BusinessComponentException be = new BusinessComponentException(e.getMessage(), e);
        FatalErrorLogHelper logHelper =
            LogUtil.createFatalErrorLogHelper(functionName, userId, be);
        logHelper.writeLog();
    }

    // CWK2-0026S後 追加開始
    /**
     * <p>[概 要] 全国共通データの取り込みエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param e 異常ログの出力原因となった例外
     */
    public static void writeComCreateErrorLogMsg(String functionName, String userId, Exception e) {
        BusinessComponentException be = new BusinessComponentException(e.getMessage(), e);
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(COMDATA_CREATE_ERROR);
        logHelper.writeLog();
    }
    // CWK2-0026S後 追加終了

}

/*
 * $Log: EquipLogUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
