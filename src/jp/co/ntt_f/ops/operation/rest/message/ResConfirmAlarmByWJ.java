package jp.co.ntt_f.ops.operation.rest.message;

import jp.co.ntt_f.ops.base.message.rest.IRestMessage;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>[概 要] WJシステムからの警報確認（消込）応答電文です。</p>
 * <p>[詳 細] WJシステムからの警報確認（消込）応答電文を格納するクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, WebLogic 12.2.1</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(propOrder = {"requestId", "status", "errorCd", "userId", "sysDate"})
@XmlRootElement
public class ResConfirmAlarmByWJ implements IRestMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 警報確認要求IDです。
     */
    private String requestId;

    /**
     * ステータスです。
     */
    private String status;

    /**
     * エラー内容です。
     */
    private String errorCd;

    /**
     * ユーザIDです。
     */
    private String userId;

    /**
     * 処理日時です。
     */
    private String sysDate;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ResConfirmAlarmByWJ() {

    }

    /**
     * <p>[概 要] 警報確認要求IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報確認要求ID
     */
    public String getRequestId() {
        return requestId;
    }

    /**
     * <p>[概 要] 警報確認要求IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequestId 警報確認要求ID
     */
    public void setRequestId(String newRequestId) {
        this.requestId = newRequestId;
    }

    /**
     * <p>[概 要] ステータスを取得します。</p>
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
        this.status = newStatus;
    }

    /**
     * <p>[概 要] エラー内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラー内容
     */
    public String getErrorCd() {
        return errorCd;
    }

    /**
     * <p>[概 要] エラー内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorCd エラー内容
     */
    public void setErrorCd(String newErrorCd) {
        this.errorCd = newErrorCd;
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
     * <p>[概 要] 処理日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSysDate 処理日時
     */
    public void setSysDate(String newSysDate) {
        sysDate = newSysDate;
    }

    /**
     * <p>[概 要] 処理日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理日時
     */
    public String getSysDate() {
        return sysDate;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("requestId = ");
        sb.append(requestId);
        sb.append(", status = ");
        sb.append(status);
        sb.append(", errorCd = ");
        sb.append(errorCd);
        sb.append(", userId = ");
        sb.append(userId);
        sb.append(", sysDate = ");
        sb.append(sysDate);

        return sb.toString();
    }
}

/*
 * $Log$
 */
