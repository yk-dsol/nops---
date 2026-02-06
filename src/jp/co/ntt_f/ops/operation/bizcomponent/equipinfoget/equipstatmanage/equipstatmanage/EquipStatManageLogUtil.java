package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 設備状態管理機能ログクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
final class EquipStatManageLogUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatManageLogUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理開始時のメッセージ ID です。
     */
    public static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    public static final String INFO_END = "LZ00107";

    /**
     * 不正電文受信時のメッセージ ID です。
     */
    public static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * 通信異常発生時のメッセージ ID です。
     */
    public static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private EquipStatManageLogUtil() {
    }

    /**
     * <p>[概 要] 不正電文受信時のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    public static void writeErrorLogMsg(String functionName, String userId) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_ABNORMAL_MSG_RECEIPT);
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
    public static void writeFatalLogComm(String functionName, String userId,
            ComwareEisConnectionException e) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_COMMUNICATION);
        logHelper.setException(e);
        logHelper.writeLog();
    }

}

/*
 * $Log: EquipStatManageLogUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
