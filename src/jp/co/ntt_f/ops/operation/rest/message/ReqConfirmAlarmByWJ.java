package jp.co.ntt_f.ops.operation.rest.message;

import jp.co.ntt_f.ops.base.message.rest.IRestMessage;

import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>[概 要] WJシステムからの警報確認（消込）要求電文です。</p>
 * <p>[詳 細] WJシステムからの警報確認（消込）要求電文を格納するクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, WebLogic 12.2.1</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * 
 * @author 陳 ろ
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(propOrder = {"requestId", "opcSbtCd", "userId", "userName", "companyNm",
        "busyoNm", "userKbnCd", "ipAddress", "kakuninDate", "billId", "billTaNm",
        "keihoInfoList"})
@XmlRootElement
public class ReqConfirmAlarmByWJ implements IRestMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 警報確認要求IDです。
     */
    private String requestId;

    /**
     * 東西OPC識別CDです。
     */
    private String opcSbtCd;

    /**
     * ユーザIDです。
     */
    private String userId;

    /**
     * ユーザ名です。
     */
    private String userName;

    /**
     * 会社です。
     */
    private String companyNm;

    /**
     * 部署です。
     */
    private String busyoNm;

    /**
     * ユーザ区分CDです。
     */
    private String userKbnCd;

    /**
     * 端末IPアドレスです。
     */
    private String ipAddress;

    /**
     * 確認決定日時です。
     */
    private String kakuninDate;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * ビル名称（混在）です。
     */
    private String billTaNm;

    /**
     * 警報情報格納リストです。
     */
    private List<ConfirmAlarmInfoBO> keihoInfoList;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReqConfirmAlarmByWJ() {

    }

    /**
     * <p>[概 要] 警報確認要求IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 警報確認要求ID
     */
    public String getRequestId() {
        return requestId;
    }

    /**
     * <p>[概 要] 警報確認要求IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newRequestId 警報確認要求ID
     */
    public void setRequestId(String newRequestId) {
        this.requestId = newRequestId;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 東西OPC識別CD
     */
    public String getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newOpcSbtCd 東西OPC識別CD
     */
    public void setOpcSbtCd(String newOpcSbtCd) {
        this.opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] ユーザIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return ユーザID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] ユーザIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newUserId ユーザID
     */
    public void setUserId(String newUserId) {
        this.userId = newUserId;
    }

    /**
     * <p>[概 要] ユーザ名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return ユーザ名
     */
    public String getUserName() {
        return userName;
    }

    /**
     * <p>[概 要] ユーザ名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newUserName ユーザ名
     */
    public void setUserName(String newUserName) {
        this.userName = newUserName;
    }

    /**
     * <p>[概 要] 会社を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 会社
     */
    public String getCompanyNm() {
        return companyNm;
    }

    /**
     * <p>[概 要] 会社を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newCompanyNm 会社
     */
    public void setCompanyNm(String newCompanyNm) {
        this.companyNm = newCompanyNm;
    }

    /**
     * <p>[概 要] 部署を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 部署
     */
    public String getBusyoNm() {
        return busyoNm;
    }

    /**
     * <p>[概 要] 部署を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newBusyoNm 部署
     */
    public void setBusyoNm(String newBusyoNm) {
        this.busyoNm = newBusyoNm;
    }

    /**
     * <p>[概 要] ユーザ区分コCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return ユーザ区分CD
     */
    public String getUserKbnCd() {
        return userKbnCd;
    }

    /**
     * <p>[概 要] ユーザ区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newUserKbnCd ユーザ区分CD
     */
    public void setUserKbnCd(String newUserKbnCd) {
        this.userKbnCd = newUserKbnCd;
    }

    /**
     * <p>[概 要] 端末IPアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 端末IPアドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] 端末IPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newIpAddress 端末IPアドレス
     */
    public void setIpAddress(String newIpAddress) {
        this.ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] 確認決定日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newKakuninDate 確認決定日時
     */
    public void setKakuninDate(String newKakuninDate) {
        kakuninDate = newKakuninDate;
    }

    /**
     * <p>[概 要] 確認決定日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 確認決定日時
     */
    public String getKakuninDate() {
        return kakuninDate;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビル名称（混在）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newBillTaNm ビル名称（混在）
     */
    public void setBillTaNm(String newBillTaNm) {
        billTaNm = newBillTaNm;
    }

    /**
     * <p>[概 要] ビル名称（混在）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return ビル名称（混在）
     */
    public String getBillTaNm() {
        return billTaNm;
    }

    /**
     * <p>[概 要] 警報情報リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newKeihoInfoList 警報情報リスト
     */
    public void setKeihoInfoList(List<ConfirmAlarmInfoBO> newKeihoInfoList) {
        keihoInfoList = newKeihoInfoList;
    }

    /**
     * <p>[概 要] 警報情報リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 警報情報リスト
     */
    public List<ConfirmAlarmInfoBO> getKeihoInfoList() {
        return keihoInfoList;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("requestId = ");
        sb.append(requestId);
        sb.append(", opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", userId = ");
        sb.append(userId);
        sb.append(", userName = ");
        sb.append(userName);
        sb.append(", companyNm = ");
        sb.append(companyNm);
        sb.append(", busyoNm = ");
        sb.append(busyoNm);
        sb.append(", userKbnCd = ");
        sb.append(userKbnCd);
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        sb.append(", kakuninDate = ");
        sb.append(kakuninDate);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billTaNm = ");
        sb.append(billTaNm);

        sb.append(", keihoInfoList = {");
        int size = (keihoInfoList != null ? keihoInfoList.size() : 0);
        for (int i = 0; i < size; i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(keihoInfoList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log$
 */
