package jp.co.ntt_f.ops.common.bizcomponent.data;


import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
/**
 * <p>[概 要] 監視依頼要求詳細通知情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class DataCreateNoticeDetailBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataCreateNoticeDetailBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 更新テーブル名です。
     */
    private String updFileNm;

    /**
     * データ作成対象IDです。
     */
    private String dataTargetId;

    /**
     * 設備Ｉ／Ｆ種別です。
     */
    private String iFSyubetu;

    /**
     * データ作成フラグです。
     */
    private String dataMakingFlag;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DataCreateNoticeDetailBO() {
    }

    /**
     * <p>[概 要] 更新テーブル名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataDistingCd
     */
    public String getUpdFileNm() {
        return updFileNm;
    }

    /**
     * <p>[概 要] 更新テーブル名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdFileNm 更新テーブル名
     */
     public void setUpdFileNm(String newUpdFileNm) {
        this.updFileNm = newUpdFileNm;
     }

    /**
     * <p>[概 要] データ作成対象IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataTargetId
     */
     public String getDataTargetId() {
         return dataTargetId;
     }

    /**
     * <p>[概 要] データ作成対象IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataTargetId データ作成対象ID
     */
     public void setDataTargetId(String newDataTargetId) {
         this.dataTargetId = newDataTargetId;
     }

     /**
      * <p>[概 要] 設備Ｉ／Ｆ種別を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return dataDistingCd
      */
     public String getIfSyubetu() {
         return iFSyubetu;
     }

     /**
      * <p>[概 要] 設備Ｉ／Ｆ種別を設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newIfSyubetu 設備Ｉ／Ｆ種別
      */
      public void setIfSyubetu(String newIfSyubetu) {
         this.iFSyubetu = newIfSyubetu;
      }

     /**
      * <p>[概 要] データ作成フラグを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return dataMakingFlag
      */
      public String getDataMakingFlag() {
          return dataMakingFlag;
      }

     /**
      * <p>[概 要] データ作成フラグを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newDataMakingFlag データ作成フラグ
      */
      public void setDataMakingFlag(String newDataMakingFlag) {
          this.dataMakingFlag = newDataMakingFlag;
      }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。 </p>
     * @return 文字列
     */
     public String toString() {
         StringBuffer sb = new StringBuffer();
         sb.append("updFileNm = ").append(updFileNm);
         sb.append(", dataTargetId = ").append(dataTargetId);
         sb.append(", IFSyubetu = ").append(iFSyubetu);
         sb.append(", dataMakingFlag = ").append(dataMakingFlag);
         return sb.toString();
     }
}

/*
 * $Log: DataCreateNoticeDetailBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

