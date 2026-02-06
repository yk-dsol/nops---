package jp.co.ntt_f.ops.common.bizcomponent.data;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視依頼要求通知情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class DataCreateNoticeBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataCreateNoticeBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 更新テーブル名、データ作成対象ID、設備Ｉ／Ｆ種別、とデータ作成フラグ格納クラスです。
     */
    private DataCreateNoticeDetailBO[] dbo;

    /**
     * クライアントＩＤです。
     */
    private String clientId;

    /**
     * 電文ＩＤです。
     */
    private String denbunId;

    /**
     * 東西ＯＰＣ識別ＣＤです。
     */
    private int opssbtCd;

    /**
     * ユーザＩＤです。
     */
    private String userId;

    /**
     * 個人ユーザＩＤです。
     */
    private String kojinUserId;

    /**
     * 個人氏名（漢字）です。
     */
    private String kojinSimei;

    /**
     * 会社です。
     */
    private String company;

    /**
     * 部署です。
     */
    private String busyo;

    /**
     * 端末管理ＩＤです。
     */
    private String tanmatuId;

    /**
     * ユーザ区分コードです。
     */
    private String userKubunCd;

    /**
     * 送信元機能ＩＤです。
     */
    private String sousinId;

    /**
     * 送信元機能名です。
     */
    private String sousinNm;

    /**
     * 送信元ＩＰアドレスです。
     */
    private String sousinIp;

    /**
     * 処理結果です。
     */
    private String syoriKeka;

    /**
     * メッセージＩＤです。
     */
    private String messageId;

    /**
     * メッセージです。
     */
    private String message;

    /**
     * 発生時刻です。
     */
    private String haseiTime;

    /**
     * 開始・終了識別です。
     */
    private String begEndSikibetu;

    /**
     * 監視依頼ＩＤです。
     */
    private long kansiIraiId;

    /**
     * 繰り返し数です。
     */
    private String repeatCount;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DataCreateNoticeBO() {
    }

    /**
     * <p>[概 要] 更新テーブル名、データ作成対象ID、設備Ｉ／Ｆ種別、とデータ作成フラグ格納クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dbo
     */
    public DataCreateNoticeDetailBO[] getDetailBO() {
        return dbo;
    }

    /**
     * <p>[概 要] 更新テーブル名、データ作成対象ID、設備Ｉ／Ｆ種別、とデータ作成フラグ格納クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDbo データ作成識別CD、データ作成対象IDとデータ作成フラグ格納クラス格納クラス
     */
     public void setDetailBO(DataCreateNoticeDetailBO[] newDbo) {
        this.dbo = newDbo;
    }

     /**
      * <p>[概 要] クライアントＩＤを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return クライアントＩＤ
      */
     public  String getClientId() {
         return clientId;
     }

     /**
      * <p>[概 要] クライアントＩＤを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newClientId クライアントＩＤ
      */
     public void setClientId(String newClientId) {
         this.clientId = newClientId;
     }

     /**
      * <p>[概 要] 電文ＩＤを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 電文ＩＤ
      */
     public  String getDenbunId() {
         return denbunId;
     }

     /**
      * <p>[概 要] 電文ＩＤを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newDenbunId 電文ＩＤ
      */
     public void setDenbunId(String newDenbunId) {
         this.denbunId = newDenbunId;
     }

     /**
      * <p>[概 要] 東西ＯＰＣ識別ＣＤを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 東西ＯＰＣ識別ＣＤ
      */
     public  int getOpssbtCd() {
         return opssbtCd;
     }

     /**
      * <p>[概 要] 東西ＯＰＣ識別ＣＤを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newOpssbtCd 東西ＯＰＣ識別ＣＤ
      */
     public void setOpssbtCd(int newOpssbtCd) {
         this.opssbtCd = newOpssbtCd;
     }

     /**
      * <p>[概 要] ユーザＩＤを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return ユーザＩＤ
      */
     public  String getUserId() {
         return userId;
     }

     /**
      * <p>[概 要] ユーザＩＤを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newUserId ユーザＩＤ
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
     public  String getKojinUserId() {
         return kojinUserId;
     }

     /**
      * <p>[概 要] 個人ユーザＩＤを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newKojinUserId 個人ユーザＩＤ
      */
     public void setKojinUserId(String newKojinUserId) {
         this.kojinUserId = newKojinUserId;
     }

     /**
      * <p>[概 要] 個人氏名（漢字）を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 個人氏名（漢字）
      */
     public  String getKojinSimei() {
         return kojinSimei;
     }

     /**
      * <p>[概 要] 個人氏名（漢字）を設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newKojinSimei 個人氏名（漢字）
      */
     public void setKojinSimei(String newKojinSimei) {
         this.kojinSimei = newKojinSimei;
     }

     /**
      * <p>[概 要] 会社を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 会社
      */
     public  String getCompany() {
         return company;
     }

     /**
      * <p>[概 要] 会社を設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newCompany 会社
      */
     public void setCompany(String newCompany) {
         this.company = newCompany;
     }

     /**
      * <p>[概 要] 部署を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 部署
      */
     public  String getBusyo() {
         return busyo;
     }

     /**
      * <p>[概 要] 部署を設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newBusyo 部署
      */
     public void setBusyo(String newBusyo) {
         this.busyo = newBusyo;
     }

     /**
      * <p>[概 要] 端末管理ＩＤを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 端末管理ＩＤ
      */
     public  String getTanmatuId() {
         return tanmatuId;
     }

     /**
      * <p>[概 要] 端末管理ＩＤを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newTanmatuId 端末管理ＩＤ
      */
     public void setTanmatuId(String newTanmatuId) {
         this.tanmatuId = newTanmatuId;
     }

     /**
      * <p>[概 要] ユーザ区分コードを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return ユーザ区分コード
      */
     public  String getUserKubunCd() {
         return userKubunCd;
     }

     /**
      * <p>[概 要] ユーザ区分コードを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newUserKubunCd ユーザ区分コード
      */
     public void setUserKubunCd(String newUserKubunCd) {
         this.userKubunCd = newUserKubunCd;
     }

     /**
      * <p>[概 要] 送信元機能ＩＤを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 送信元機能ＩＤ
      */
     public  String getSousinId() {
         return sousinId;
     }

     /**
      * <p>[概 要] 送信元機能ＩＤを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newSousinId 送信元機能ＩＤ
      */
     public void setSousinId(String newSousinId) {
         this.sousinId = newSousinId;
     }

     /**
      * <p>[概 要] 送信元機能名を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 送信元機能名
      */
     public  String getSousinNm() {
         return sousinNm;
     }

     /**
      * <p>[概 要] 送信元機能名を設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newSousinNm 送信元機能名
      */
     public void setSousinNm(String newSousinNm) {
         this.sousinNm = newSousinNm;
     }

     /**
      * <p>[概 要] 送信元ＩＰアドレスを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 送信元ＩＰアドレス
      */
     public  String getSousinIp() {
         return sousinIp;
     }

     /**
      * <p>[概 要] 送信元ＩＰアドレスを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newSousinIp 送信元ＩＰアドレス
      */
     public void setSousinIp(String newSousinIp) {
         this.sousinIp = newSousinIp;
     }

     /**
      * <p>[概 要] 処理結果を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 処理結果
      */
     public  String getSyoriKeka() {
         return syoriKeka;
     }

     /**
      * <p>[概 要] 処理結果を設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newSyoriKeka 処理結果
      */
     public void setSyoriKeka(String newSyoriKeka) {
         this.syoriKeka = newSyoriKeka;
     }

     /**
      * <p>[概 要] メッセージＩＤを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return メッセージＩＤ
      */
     public  String getMessageId() {
         return messageId;
     }

     /**
      * <p>[概 要] メッセージＩＤを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newMessageId メッセージＩＤ
      */
     public void setMessageId(String newMessageId) {
         this.messageId = newMessageId;
     }

     /**
      * <p>[概 要] メッセージを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return メッセージ
      */
     public  String getMessage() {
         return message;
     }

     /**
      * <p>[概 要] メッセージを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newMessage メッセージ
      */
     public void setMessage(String newMessage) {
         this.message = newMessage;
     }

     /**
      * <p>[概 要] 発生時刻を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 発生時刻
      */
     public  String getHaseiTime() {
         return haseiTime;
     }

     /**
      * <p>[概 要] 発生時刻を設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newHaseiTime 発生時刻
      */
     public void setHaseiTime(String newHaseiTime) {
         this.haseiTime = newHaseiTime;
     }

     /**
      * <p>[概 要] 開始・終了識別を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 開始・終了識別
      */
     public  String getBegEndSikibetu() {
         return begEndSikibetu;
     }

     /**
      * <p>[概 要] 開始・終了識別を設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newBegEndSikibetu 開始・終了識別
      */
     public void setBegEndSikibetu(String newBegEndSikibetu) {
         this.begEndSikibetu = newBegEndSikibetu;
     }

     /**
      * <p>[概 要] 監視依頼ＩＤを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 監視依頼ＩＤ
      */
     public  long getKansiIraiId() {
         return kansiIraiId;
     }

     /**
      * <p>[概 要] 監視依頼ＩＤを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newKansiIraiId 監視依頼ＩＤ
      */
     public void setKansiIraiId(long newKansiIraiId) {
         this.kansiIraiId = newKansiIraiId;
     }

     /**
      * <p>[概 要] 繰り返し数を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 繰り返し数
      */
     public  String getRepeatCount() {
         return repeatCount;
     }

     /**
      * <p>[概 要] 繰り返し数を設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newRepeatCount 繰り返し数
      */
     public void setRepeatCount(String newRepeatCount) {
         this.repeatCount = newRepeatCount;
     }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("clientId = ").append(clientId);
        sb.append(", denbunId = ").append(denbunId);
        sb.append(", opssbtCd = ").append(opssbtCd);
        sb.append(", userId = ").append(userId);
        sb.append(", kojinUserId = ").append(kojinUserId);
        sb.append(", kojinSimei = ").append(kojinSimei);
        sb.append(", company = ").append(company);
        sb.append(", busyo = ").append(busyo);
        sb.append(", tanmatuId = ").append(tanmatuId);
        sb.append(", userKubunCd = ").append(userKubunCd);
        sb.append(", sousinId = ").append(sousinId);
        sb.append(", sousinNm = ").append(sousinNm);
        sb.append(", sousinIp = ").append(sousinIp);
        sb.append(", syoriKeka = ").append(syoriKeka);
        sb.append(", messageId = ").append(messageId);
        sb.append(", message = ").append(message);
        sb.append(", haseiTime = ").append(haseiTime);
        sb.append(", begEndSikibetu = ").append(begEndSikibetu);
        sb.append(", kansiIraiId = ").append(kansiIraiId);
        sb.append(", repeatCount = ").append(repeatCount);
        sb.append(dbo.toString());
        return sb.toString();
    }

}

/*
 * $Log: DataCreateNoticeBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
