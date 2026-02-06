package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 「ＭＡＣＳ空調遠隔制御」コンポーネントパラメータ（要求）の抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public abstract class AbstractMACSAirconRemoteCtrlComponentReqParamBO
        implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractMACSAirconRemoteCtrlComponentReqParamBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * ユーザIDです。
     */
    private String userId = null;

    /**
     * 個人ユーザIDです。
     */
    private String personalUserId = null;

    /**
     * 個人氏名（漢字）です。
     */
    private String personalUserName;

    /**
     * 会社名です。
     */
    private String companyNm = null;

    /**
     * 部署名です。
     */
    private String busyoNm = null;

    /**
     * 端末管理IDです。
     */
    private String termId = null;

    /**
     * ユーザ区分CDです。
     */
    private int userKbnCd = NullValueConstants.INT_NULL;

    /**
     * 送信元機能IDです。
     */
    private String senderFunctionId = null;

    /**
     * 送信元機能名です。
     */
    private String senderFunctionName = null;

    /**
     * 送信元IPアドレスです。
     */
    private String senderIpAddress = null;

    /**
     * 画面IDです。
     */
    private String gamenId = null;

    /**
     * セッションIDです。
     */
    private String sessId = null;


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 対象のＣＳ電文からノード間通信に必要な項目をコピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象のＣＳ電文
     */
    public AbstractMACSAirconRemoteCtrlComponentReqParamBO(AbstractCsMessage requestMessage) {

        super();

        // 東西OPC識別CD
        this.opcSbtCd = requestMessage.getOpcSbtCd();
        // ユーザID
        this.userId = requestMessage.getUserId();
        // 個人ユーザID
        this.personalUserId = requestMessage.getPersonalUserId();
        // 個人氏名（漢字）
        this.personalUserName = requestMessage.getPersonalUserName();
        // 会社名
        this.companyNm = requestMessage.getCompanyNm();
        // 部署名
        this.busyoNm = requestMessage.getBusyoNm();
        // 端末管理ID
        this.termId = requestMessage.getTermId();
        // ユーザ区分CD
        this.userKbnCd = requestMessage.getUserKbnCd();
        // 送信元機能ID
        this.senderFunctionId = requestMessage.getSenderFunctionId();
        // 送信元機能名
        this.senderFunctionName = requestMessage.getSenderFunctionName();
        // 送信元IPアドレス
        this.senderIpAddress = requestMessage.getSenderIpAddress();
        // 画面ID
        this.gamenId = null;
        // セッションID
        this.sessId = null;
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 対象のＲＭＩ電文からノード間通信に必要な項目をコピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象のＲＭＩ電文
     */
    public AbstractMACSAirconRemoteCtrlComponentReqParamBO(AbstractRmiRequestMessage requestMessage) {

        super();

        // 東西OPC識別CD
        this.opcSbtCd = Integer.parseInt(requestMessage.getOpcSbtCd());
        // ユーザID
        this.userId = requestMessage.getUserId();
        // 個人ユーザID
        this.personalUserId = requestMessage.getUserId();
        // 個人氏名（漢字）
        this.personalUserName = requestMessage.getUserName();
        // 会社名
        this.companyNm = requestMessage.getCompanyNm();
        // 部署名
        this.busyoNm = requestMessage.getBusyoNm();
        // 端末管理ID
        this.termId = null;
        // ユーザ区分CD
        this.userKbnCd = NullValueConstants.INT_NULL;
        // 送信元機能ID
        this.senderFunctionId = null;
        // 送信元機能名
        this.senderFunctionName = null;
        // 送信元IPアドレス
        this.senderIpAddress = requestMessage.getIpAddress();
        // 画面ID
        this.gamenId = requestMessage.getFrameId();
        // セッションID
        this.sessId = requestMessage.getSessionId();
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] 東西OPC識別CDを返します。</p>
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
        opcSbtCd = newOpcSbtCd;
    }


    /**
     * <p>[概 要] ユーザIDを返します。</p>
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
        userId = newUserId;
    }


    /**
     * <p>[概 要] 個人ユーザIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個人ユーザID
     */
    public String getPersonalUserId() {
        return personalUserId;
    }


    /**
     * <p>[概 要] 個人ユーザIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPersonalUserId 個人ユーザID
     */
    public void setPersonalUserId(String newPersonalUserId) {
        personalUserId = newPersonalUserId;
    }


    /**
     * <p>[概 要] 個人氏名（漢字）を返します。</p>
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
        personalUserName = newPersonalUserName;
    }


    /**
     * <p>[概 要] 会社名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 会社名
     */
    public String getCompanyNm() {
        return companyNm;
    }


    /**
     * <p>[概 要] 会社名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCompanyNm 会社名
     */
    public void setCompanyNm(String newCompanyNm) {
        companyNm = newCompanyNm;
    }


    /**
     * <p>[概 要] 部署名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 部署名
     */
    public String getBusyoNm() {
        return busyoNm;
    }


    /**
     * <p>[概 要] 部署名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBusyoNm 部署名
     */
    public void setBusyoNm(String newBusyoNm) {
        busyoNm = newBusyoNm;
    }


    /**
     * <p>[概 要] 端末管理IDを返します。</p>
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
        termId = newTermId;
    }


    /**
     * <p>[概 要] ユーザ区分CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分CD
     */
    public int getUserKbnCd() {
        return userKbnCd;
    }


    /**
     * <p>[概 要] ユーザ区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserKbnCd ユーザ区分CD
     */
    public void setUserKbnCd(int newUserKbnCd) {
        userKbnCd = newUserKbnCd;
    }


    /**
     * <p>[概 要] 送信元機能IDを返します。</p>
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
        senderFunctionId = newSenderFunctionId;
    }


    /**
     * <p>[概 要] 送信元機能名を返します。</p>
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
        senderFunctionName = newSenderFunctionName;
    }


    /**
     * <p>[概 要] 送信元IPを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信元IP
     */
    public String getSenderIpAddress() {
        return senderIpAddress;
    }


    /**
     * <p>[概 要] 送信元IPを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSenderIpAddress 送信元IP
     */
    public void setSenderIpAddress(String newSenderIpAddress) {
        senderIpAddress = newSenderIpAddress;
    }


    /**
     * <p>[概 要] 画面IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面ID
     */
    public String getGamenId() {
        return gamenId;
    }


    /**
     * <p>[概 要] 画面IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGamenId 画面ID
     */
    public void setGamenId(String newGamenId) {
        gamenId = newGamenId;
    }


    /**
     * <p>[概 要] セッションIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セッションID
     */
    public String getSessId() {
        return sessId;
    }


    /**
     * <p>[概 要] セッションIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSessId セッションID
     */
    public void setSessId(String newSessId) {
        sessId = newSessId;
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
        sb.append(", opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", userId = ");
        sb.append(userId);
        sb.append(", personalUserId = ");
        sb.append(personalUserId);
        sb.append(", personalUserName = ");
        sb.append(personalUserName);
        sb.append(", companyNm = ");
        sb.append(companyNm);
        sb.append(", busyoNm = ");
        sb.append(busyoNm);
        sb.append(", termId = ");
        sb.append(termId);
        sb.append(", userKbnCd = ");
        sb.append(userKbnCd);
        sb.append(", senderFunctionId = ");
        sb.append(senderFunctionId);
        sb.append(", senderFunctionName = ");
        sb.append(senderFunctionName);
        sb.append(", senderIpAddress = ");
        sb.append(senderIpAddress);
        sb.append(", gamenId = ");
        sb.append(gamenId);
        sb.append(", sessId = ");
        sb.append(sessId);

        return sb.toString();
    }
}
/*
 * $Log: AbstractMACSAirconRemoteCtrlComponentReqParamBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */