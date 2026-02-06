package jp.co.ntt_f.ops.base.services.rmi.severe;

import java.io.Serializable;

/**
 * <p>[概 要] 激甚切戻の要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public class ReqRecoverBO implements Serializable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqRecoverBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 激甚状態です。
     */
    private int svreFlag;

    /**
     * ユーザIDです。
     */
    private String userId;

    /**
     * ユーザ区分CDです。
     */
    private int userKbnCd;

    /**
     * 端末IPアドレスです。
     */
    private String ipAddress;

    /**
     * 会社です。
     */
    private String companyNm;

    /**
     * 部署です。
     */
    private String busyoNm;

    /**
     * ユーザ名称です。
     */
    private String userName;

    /**
     * 復旧センタ識別CDです。
     */
    private int recvCentCd;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReqRecoverBO() {
    }

    /**
     * <p>[概 要] 激甚状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 激甚状態
     */
     public int getSvreFlag() {
         return this.svreFlag;
     }

     /**
      * <p>[概 要] 激甚状態を設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newSvreFlag 激甚状態
      */
     public void setSvreFlag(int newSvreFlag) {
         this.svreFlag = newSvreFlag;
     }

     /**
      * <p>[概 要] ユーザIDを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return ユーザID
      */
      public String getUserId() {
          return this.userId;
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
       * <p>[概 要] ユーザ区分CDを取得します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @return ユーザ区分CD
       */
       public int getUserKbnCd() {
           return this.userKbnCd;
       }

       /**
        * <p>[概 要] ユーザ区分CDを設定します。</p>
        * <p>[詳 細] 特にありません。</p>
        * <p>[備 考] 特にありません。</p>
        * @param newUserKbnCd ユーザ区分CD
        */
       public void setUserKbnCd(int newUserKbnCd) {
           this.userKbnCd = newUserKbnCd;
       }

     /**
      * <p>[概 要] 端末IPアドレスを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 端末IPアドレス
      */
     public String getIpAddress() {
         return this.ipAddress;
     }

     /**
      * <p>[概 要] 端末IPアドレスを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newIpAddress 端末IPアドレス
      */
     public void setIpAddress(String newIpAddress) {
         this.ipAddress = newIpAddress;
     }

     /**
      * <p>[概 要] 会社を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 会社
      */
     public String getCompanyNm() {
         return this.companyNm;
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
         return this.busyoNm;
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
      * <p>[概 要] ユーザ名称を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return ユーザ名称
      */
     public String getUserName() {
         return this.userName;
     }

     /**
      * <p>[概 要] ユーザ名称を設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newUserName ユーザ名称
      */
     public void setUserName(String newUserName) {
         this.userName = newUserName;
     }

     /**
      * <p>[概 要] 復旧センタ識別CDを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 復旧センタ識別CD
      */
     public int getRecvCentCd() {
         return this.recvCentCd;
     }

     /**
      * <p>[概 要] 復旧センタ識別CDを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newRecvCentCd 復旧センタ識別CD
      */
     public void setRecvCentCd(int newRecvCentCd) {
         this.recvCentCd = newRecvCentCd;
     }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("svreFlag = ");
        sb.append(this.svreFlag);
        sb.append(", userID = ");
        sb.append(this.userId);
        sb.append(", userKbnCd = ");
        sb.append(this.userKbnCd);
        sb.append(", ipAddress = ");
        sb.append(this.ipAddress);
        sb.append(", companyNm = ");
        sb.append(this.companyNm);
        sb.append(", busyoNm = ");
        sb.append(this.busyoNm);
        sb.append(", userName = ");
        sb.append(this.userName);
        sb.append(", recvCentCd = ");
        sb.append(this.recvCentCd);
        return new String(sb);

    }

}

/*
 * $Log: ReqRecoverBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
