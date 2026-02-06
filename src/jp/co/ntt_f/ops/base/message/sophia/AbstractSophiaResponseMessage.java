package jp.co.ntt_f.ops.base.message.sophia;

import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;

/**
 * <p>[概 要] Sophiaの応答電文抽象クラスです。</p>
 * <p>[詳 細] Sophiaの各応答電文の親クラスとなります。</p>
 * <p>[備 考] 今のところ共通項目はありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.3.1, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */

public abstract class AbstractSophiaResponseMessage implements ISophiaMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractSophiaResponseMessage.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    private String dialogMessageId;

    /**
     * メッセージです。
     */
    private String dialogMessage;

    /**
     * 処理結果です。
     */
    private String processResult;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AbstractSophiaResponseMessage() {
    }

    /**
     * <p>[概 要] 処理結果を取得します。</p>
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
        this.processResult = newProcessResult;
    }

    /**
     * <p>[概 要] 処理結果が正常でtrueを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    public boolean isProcessResultNormal() {
        if (processResult.equals(ProcessResultConstants.NORMAL)) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 処理結果が異常でtrueを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    public boolean isProcessResultError() {
        if (processResult.equals(ProcessResultConstants.ERROR)) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] メッセージIDを取得します。</p>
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
        this.dialogMessageId = newDialogMessageId;
    }

    /**
     * <p>[概 要] メッセージを取得します。</p>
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
        this.dialogMessage = newDialogMessage;
    }
    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(1024);

        // 共通項目系ダンプ
        sb.append("dialogMessageId = ");
        sb.append(dialogMessageId);
        sb.append(", dialogMessage = ");
        sb.append(dialogMessage);
        sb.append(", processResult = ");
        sb.append(processResult);
        return sb.toString();
    }

}


/*
 * $Log: AbstractSophiaResponseMessage.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */