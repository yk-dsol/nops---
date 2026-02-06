package jp.co.ntt_f.ops.base.message.cs;

import java.text.SimpleDateFormat;
import java.util.Date;

//CWK2-0039SP 追加開始
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.LogTraceKeyHolder;
//CWK2-0039SP 追加終了
import jp.co.ntt_f.ops.base.util.misc.UserInfoUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;

/**
 * <p>[概 要] 電文抽象クラスです。</p>
 * <p>[詳 細] 各電文の親クラスとなります。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0039SP 対応。<br>
 *            CWK2-0150SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @author 2006/03/29 重井 真 CWK2-0039SP ログ改善
 * @author 2006/05/10 重井 真 CWK2-0150SP バグ対応
 * @see ICsMessage
 */

public abstract class AbstractCsMessage implements ICsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractCsMessage.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AbstractCsMessage() {
        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
        this.occurenceTimeStamp = sdf.format(new Date());
        //CWK2-0039SP 追加開始
        // サーバ側で呼び出された場合のみスレッドに関連付けてキャッシュされている
        // ログトレースキーをログトレースキーの初期値とする。
        // クライアントではログトレースキーのキャッシュは行わないので何もしない
        if (AdhocConfigMap.get(AdhocConfigMapKeys.SERVER_SBT) != null) {
            this.logTraceKey = LogTraceKeyHolder.get();
        }
        //CWK2-0039SP 追加終了
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 電文共通項目のみコピーします。
     *            また、発生時刻を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピーの基になるメッセージ
     */
    public AbstractCsMessage(AbstractCsMessage requestMessage) {
        this.clientId = requestMessage.getClientId();
        this.messageId = requestMessage.getMessageId();
        this.opcSbtCd = requestMessage.getOpcSbtCd();
        this.userId = requestMessage.getUserId();
        this.personalUserId = requestMessage.getPersonalUserId();
        this.personalUserName = requestMessage.getPersonalUserName();
        this.companyNm = requestMessage.getCompanyNm();
        this.busyoNm = requestMessage.getBusyoNm();
        this.termId = requestMessage.getTermId();
        this.userKbnCd = requestMessage.getUserKbnCd();
        this.senderFunctionId = requestMessage.getSenderFunctionId();
        this.senderFunctionName = requestMessage.getSenderFunctionName();
        this.senderIpAddress = requestMessage.getSenderIpAddress();
        this.processResult = requestMessage.getProcessResult();
        this.dialogMessageId = requestMessage.getDialogMessageId();
        this.dialogMessage = requestMessage.getDialogMessage();
        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
        this.occurenceTimeStamp = sdf.format(new Date());
        //CWK2-0039SP 追加行
        this.logTraceKey = requestMessage.getLogTraceKey();
    }

    /**
     * クライアントIDです。
     */
    private String clientId;

    /**
     * 電文IDです。
     */
    private String messageId;

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * ユーザIDです。
     */
    private String userId;

    /**
     * 個人ユーザＩＤです。
     */
    private String personalUserId;

    /**
     * 個人氏名（漢字）です。
     */
    private String personalUserName;

    /**
     * 会社です。
     */
    private String companyNm;

    /**
     * 部署です。
     */
    private String busyoNm;

    /**
     * 端末管理IDです。
     */
    private String termId;

    /**
     * ユーザ区分コードです。
     */
    private int userKbnCd = NullValueConstants.INT_NULL;

    /**
     * 送信元機能IDです。
     */
    private String senderFunctionId;

    /**
     * 送信元機能名です。
     */
    private String senderFunctionName;

    /**
     * 送信元IPアドレスです。
     */
    private String senderIpAddress;

    /**
     * 処理結果です。
     */
    private String processResult;

    /**
     * メッセージIDです。
     */
    private String dialogMessageId;

    /**
     * メッセージです。
     */
    private String dialogMessage;

    /**
     * 発生時刻です。
     */
    private String occurenceTimeStamp;

    //CWK2-0039SP 追加開始
    /**
     * ログトレースキーです。
     */
    private String logTraceKey = null;
    //CWK2-0039SP 追加終了

    /**
     * <p>[概 要] クライアントIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newClientId クライアントID
     */
    public void setClientId(String newClientId) {
        this.clientId = newClientId;
    }

    /**
     * <p>[概 要] クライアントIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return クライアントID
     */
    public String getClientId() {
        return clientId;
    }

    /**
     * <p>[概 要] メッセージIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessageId メッセージID
     */
    public void setMessageId(String newMessageId) {
        this.messageId = newMessageId;
    }

    /**
     * <p>[概 要] メッセージIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージID
     */
    public String getMessageId() {
        return messageId;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        this.opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] ユーザIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] ユーザIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public void setUserId(String newUserId) {
        this.userId = newUserId;
    }

    /**
     * <p>[概 要] 個人ユーザＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個人ユーザＩＤ
     */
    public String getPersonalUserId() {
        return personalUserId;
    }

    /**
     * <p>[概 要] 個人ユーザＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPersonalUserId ユーザID
     */
    public void setPersonalUserId(String newPersonalUserId) {
        this.personalUserId = newPersonalUserId;
    }

    /**
     * <p>[概 要] 個人氏名（漢字）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個人氏名（漢字）
     */
    public String getPersonalUserName() {
        return personalUserName;
    }

    /**
     * <p>[概 要] 個人氏名（漢字）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPersonalUserName 個人氏名（漢字）
     */
    public void setPersonalUserName(String newPersonalUserName) {
        this.personalUserName = newPersonalUserName;
    }

    /**
     * <p>[概 要] 会社を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 会社
     */
    public String getCompanyNm() {
        return companyNm;
    }

    /**
     * <p>[概 要] 会社を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCompanyNm 会社
     */
    public void setCompanyNm(String newCompanyNm) {
        this.companyNm = newCompanyNm;
    }

    /**
     * <p>[概 要] 部署を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 部署
     */
    public String getBusyoNm() {
        return busyoNm;
    }

    /**
     * <p>[概 要] 部署を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBusyoNm 部署
     */
    public void setBusyoNm(String newBusyoNm) {
        this.busyoNm = newBusyoNm;
    }

    /**
     * <p>[概 要] 端末管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理ID
     */
    public String getTermId() {
        return termId;
    }

    /**
     * <p>[概 要] 端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermId 端末管理ID
     */
    public void setTermId(String newTermId) {
        this.termId = newTermId;
    }

    /**
     * <p>[概 要] ユーザ区分コードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分コード
     */
    public int getUserKbnCd() {
        return userKbnCd;
    }

    /**
     * <p>[概 要] ユーザ区分コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserKbnCd ユーザ区分コード
     */
    public void setUserKbnCd(int newUserKbnCd) {
        this.userKbnCd = newUserKbnCd;
    }
    /**
     * <p>[概 要] 送信元機能IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信元機能ID
     */
    public String getSenderFunctionId() {
        return senderFunctionId;
    }

    /**
     * <p>[概 要] 送信元機能IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSenderFunctionId 送信元機能ID
     */
    public void setSenderFunctionId(String newSenderFunctionId) {
        this.senderFunctionId = newSenderFunctionId;
    }

    /**
     * <p>[概 要] 送信元機能名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信元機能名
     */
    public String getSenderFunctionName() {
        return senderFunctionName;
    }

    /**
     * <p>[概 要] 送信元機能名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSenderFunctionName 送信元機能名
     */
    public void setSenderFunctionName(String newSenderFunctionName) {
        this.senderFunctionName = newSenderFunctionName;
    }

    /**
     * <p>[概 要] 送信元IPアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信元IPアドレス
     */
    public String getSenderIpAddress() {
        return senderIpAddress;
    }

    /**
     * <p>[概 要] 送信元IPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSenderIpAddress 送信元IPアドレス
     */
    public void setSenderIpAddress(String newSenderIpAddress) {
        this.senderIpAddress = newSenderIpAddress;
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
     * <p>[概 要] 発生時刻を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生時刻
     */
    public String getOccurenceTimeStamp() {
        return occurenceTimeStamp;
    }

    /**
     * <p>[概 要] メッセージのバイト列を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージ
     */
    public byte[] getByteMessage() {
        return null;
    }

    /**
     * <p>[概 要] お客様ユーザか判定した結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return お客様ユーザか判定した結果
     */
    public boolean isCustomerUser() {
        return UserInfoUtil.isCustomerUser(this.userKbnCd);
    }

    /**
     * <p>[概 要] ログトレースキーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @return ログトレースキー
     */
    public String getLogTraceKey() {
        return logTraceKey;
    }

    /**
     * <p>[概 要] ログトレースキーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @param newLogTraceKey ログトレースキー
     */
    public void setLogTraceKey(String newLogTraceKey) {
        logTraceKey = newLogTraceKey;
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
        //CWK2-0039SP 修正開始
        //sb.append("clientId = ");
        //sb.append(clientId);
        //sb.append(", messageId = ");
        //sb.append(messageId);
        //sb.append(", opcSbtCd = ");
        //sb.append(opcSbtCd);
        //sb.append(", userId = ");
        //sb.append(userId);
        //sb.append(", personalUserId = ");
        //sb.append(personalUserId);
        //sb.append(", personalUserName = ");
        //sb.append(personalUserName);
        //sb.append(", companyNm = ");
        //sb.append(companyNm);
        //sb.append(", busyoNm = ");
        //sb.append(busyoNm);
        //sb.append(", termId = ");
        //sb.append(termId);
        //sb.append(", userKbnCd = ");
        //sb.append(userKbnCd);
        //sb.append(", senderFunctionId = ");
        //sb.append(senderFunctionId);
        //sb.append(", senderFunctionName = ");
        //sb.append(senderFunctionName);
        //sb.append(", senderIpAddress = ");
        //sb.append(senderIpAddress);
        //sb.append(", processResult = ");
        //sb.append(processResult);
        //sb.append(", dialogMessageId = ");
        //sb.append(dialogMessageId);
        //sb.append(", dialogMessage = ");
        //sb.append(dialogMessage);
        //sb.append(", occurenceTimeStamp = ");
        //sb.append(occurenceTimeStamp);
        sb.append("logTraceKey = ");
        sb.append(logTraceKey);
        sb.append(", clientId = ");
        sb.append(clientId);
        sb.append(", messageId = ");
        sb.append(messageId);
        sb.append(", opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", userId = ");
        sb.append(userId);
        sb.append(", personalUserId = ");
        sb.append(personalUserId);
        sb.append(", termId = ");
        sb.append(termId);
        sb.append(", userKbnCd = ");
        sb.append(userKbnCd);
        //CWK2-0150SP 追加開始
        sb.append(", senderFunctionId = ");
        sb.append(senderFunctionId);
        sb.append(", senderIpAddress = ");
        sb.append(senderIpAddress);
        //CWK2-0150SP 追加終了
        sb.append(", processResult = ");
        sb.append(processResult);
        sb.append(", dialogMessageId = ");
        sb.append(dialogMessageId);
        sb.append(", dialogMessage = ");
        sb.append(dialogMessage);
        sb.append(", personalUserName = ");
        sb.append(personalUserName);
        sb.append(", companyNm = ");
        sb.append(companyNm);
        sb.append(", busyoNm = ");
        sb.append(busyoNm);
        //CWK2-0150SP 削除開始
        //sb.append(", senderFunctionId = ");
        //sb.append(senderFunctionId);
        //CWK2-0150SP 削除終了
        sb.append(", senderFunctionName = ");
        sb.append(senderFunctionName);
        //CWK2-0150SP 削除開始
        //sb.append(", senderIpAddress = ");
        //sb.append(senderIpAddress);
        //CWK2-0150SP 削除終了
        sb.append(", occurenceTimeStamp = ");
        sb.append(occurenceTimeStamp);
        //CWK2-0039SP 修正終了

        return sb.toString();
    }
}

/*
 * $Log: AbstractCsMessage.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */