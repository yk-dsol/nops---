package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 「ＭＡＣＳ空調遠隔制御」コンポーネントパラメータ（応答）の抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/10 v3_2-365 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2007/12/10 原口 雅則 v3_2-365 変更
 */
public abstract class AbstractMACSAirconRemoteCtrlComponentReplyParamBO
        implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractMACSAirconRemoteCtrlComponentReplyParamBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ステータス（正常）です。
     */
    public static final String STAT_SUCCESS = "0";

    /**
     * ステータス（異常）です。
     */
    public static final String STAT_ERROR = "1";

    /**
     * エラー内容（正常）です。
     */
    public static final String ERRORNAIYO_SUCCESS = "0";

    /**
     * エラー内容（作業警報マスク）です。
     */
    public static final String ERRORNAIYO_KEIHOU_MASK = "1";

    /**
     * エラー内容（ビル入局中）です。
     */
    public static final String ERRORNAIYO_BILL_ENTER = "2";

    /**
     * エラー内容（特定作業）です。
     */
    public static final String ERRORNAIYO_SPECIFY = "3";

    /**
     * エラー内容（ＲＥ試験中）です。
     */
    public static final String ERRORNAIYO_RE_TEST = "4";

    /**
     * エラー内容（システム異常）です。
     */
    public static final String ERRORNAIYO_SYSTEMERROR = "8";

    /**
     * エラー内容（対象監視装置なし）です。
     */
    public static final String ERRORNAIYO_NO_TARGET = "9";

    /**
     * 処理結果です。
     */
    private String processResult = null;

    /**
     * メッセージIDです。
     */
    private String dialogMessageId = null;

    /**
     * メッセージです。
     */
    private String dialogMessage = null;

    /**
     * 発生時刻です。
     */
    private String occurenceTimeStamp = null;

    /**
     * ステータスです。
     */
    private String status = null;

    /**
     * エラー内容です。
     */
    private String errorNaiyo = null;


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AbstractMACSAirconRemoteCtrlComponentReplyParamBO() {

        super();
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] 処理結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    public String getProcessResult() {
        return processResult;
    }


    /**
     * <p>[概 要] 処理結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcessResult 処理結果
     */
    public void setProcessResult(String newProcessResult) {
        processResult = newProcessResult;
    }


    /**
     * <p>[概 要] メッセージIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージID
     */
    public String getDialogMessageId() {
        return dialogMessageId;
    }


    /**
     * <p>[概 要] メッセージIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDialogMessageId メッセージID
     */
    public void setDialogMessageId(String newDialogMessageId) {
        dialogMessageId = newDialogMessageId;
    }


    /**
     * <p>[概 要] メッセージを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージ
     */
    public String getDialogMessage() {
        return dialogMessage;
    }


    /**
     * <p>[概 要] メッセージを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDialogMessage メッセージ
     */
    public void setDialogMessage(String newDialogMessage) {
        dialogMessage = newDialogMessage;
    }


    /**
     * <p>[概 要] 発生時刻を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生時刻
     */
    public String getOccurenceTimeStamp() {
        return occurenceTimeStamp;
    }


    /**
     * <p>[概 要] 発生時刻を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOccurenceTimeStamp 発生時刻
     */
    public void setOccurenceTimeStamp(String newOccurenceTimeStamp) {
        occurenceTimeStamp = newOccurenceTimeStamp;
    }


    /**
     * <p>[概 要] ステータスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ステータス
     */
    public String getStatus() {
        return status;
    }


    /**
     * <p>[概 要] ステータスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStatus ステータス
     */
    public void setStatus(String newStatus) {
        status = newStatus;
    }


    /**
     * <p>[概 要] エラー内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラー内容
     */
    public String getErrorNaiyo() {
        return errorNaiyo;
    }


    /**
     * <p>[概 要] エラー内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorNaiyo エラー内容
     */
    public void setErrorNaiyo(String newErrorNaiyo) {
        errorNaiyo = newErrorNaiyo;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        // v3_2-365 変更開始
        //sb.append(", processResult = ");
        sb.append("processResult = ");
        // v3_2-365 変更終了
        sb.append(processResult);
        sb.append(", dialogMessageId = ");
        sb.append(dialogMessageId);
        sb.append(", dialogMessage = ");
        sb.append(dialogMessage);
        sb.append(", occurenceTimeStamp = ");
        sb.append(occurenceTimeStamp);
        sb.append(", status = ");
        sb.append(status);
        sb.append(", errorNaiyo = ");
        sb.append(errorNaiyo);

        return sb.toString();
    }
}
/*
 * $Log: AbstractMACSAirconRemoteCtrlComponentReplyParamBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */