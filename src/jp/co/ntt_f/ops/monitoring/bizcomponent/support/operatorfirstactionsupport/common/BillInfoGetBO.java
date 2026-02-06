package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
* <p>[概 要] ビル情報取得情情報ビジネスオブジェクトです。</p>
* <p>[詳 細] 特にありません。</p>
* <p>[備 考] 特にありません。</p>
* <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
* <p>[履 歴] 2007/12/28 v3_2-35 新規</p>
* <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
* <p>$Revision: 1.1.1.1 $</p>
* @author 2007/12/28 井堀 亮佑 初版
*/
public class BillInfoGetBO implements IBusinessObject {

  /**
   * 履歴情報格納変数です。
   */
  private static final String rcsid = "$Id: BillInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

  /**
   * ビルＩＤです。
   */
  private  String billId = null;

  /**
   * ビル名称です。
   */
  private  String billNm = null;

  /**
   * ビル読み仮名称です。
   */
  private  String billKnm = null;

  /**
   * 県域支店ＣＤです。
   */
  private  int eigyoCd = NullValueConstants.INT_NULL;

  /**
   * 県域支店名称です。
   */
  private  String eigyoNm = null;

  /**
   * サービスセンタＣＤです。
   */
  private  int scCd = NullValueConstants.INT_NULL;

  /**
   * サービスセンタ名称です。
   */
  private  String scNm = null;

  /**
   * 資産管理会社名称です。
   */
  private  String sisanNm = null;

  /**
   * ビルランクです。
   */
  private  String billRank = null;

  /**
   * <p>[概 要] ビルＩＤを取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return ビルＩＤ
   */
  public String getBillId() {
      return billId;
  }

  /**
   * <p>[概 要] ビル名称を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return ビル名称
   */
  public String getBillNm() {
      return billNm;
  }

  /**
   * <p>[概 要] ビル読み仮名称を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return ビル読み仮名称
   */
  public String getBillKnm() {
      return billKnm;
  }

  /**
   * <p>[概 要] 県域支店ＣＤを取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 県域支店ＣＤ
   */
  public int getEisyoCd() {
      return eigyoCd;
  }

  /**
   * <p>[概 要] 県域支店名称を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 県域支店名称
   */
  public String getEisyoNm() {
      return eigyoNm;
  }

  /**
   * <p>[概 要] サービスセンタＣＤを取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return サービスセンタＣＤ
   */
  public int getScCd() {
      return scCd;
  }

  /**
   * <p>[概 要] サービスセンタ名称を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return サービスセンタ名称
   */
  public String getScNm() {
      return scNm;
  }

  /**
   * <p>[概 要] 資産管理会社名称を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 資産管理会社名称
   */
  public String getSisanNm() {
      return sisanNm;
  }

  /**
   * <p>[概 要] ビルランクを取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 資産管理会社名称
   */
  public String getBillRank() {
      return billRank;
  }

  /**
   * <p>[概 要] ビルＩＤを設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newBillId ビルＩＤ
   */
  public void setBillId(String newBillId) {
      billId = newBillId;
  }

  /**
   * <p>[概 要] ビル名称を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newBillNm ビル名称
   */
  public void setBillNm(String newBillNm) {
      billNm = newBillNm;
  }

  /**
   * <p>[概 要] ビル読み仮名称を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newBillKnm ビル読み仮名称
   */
  public void setBillKnm(String newBillKnm) {
      billKnm = newBillKnm;
  }

  /**
   * <p>[概 要] 県域支店ＣＤを設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newEigyoCd 県域支店ＣＤ
   */
  public void setEigyoCd(int newEigyoCd) {
      eigyoCd = newEigyoCd;
  }

  /**
   * <p>[概 要] 県域支店名称を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newEigyoNm 県域支店名称
   */
  public void setEigyoNm(String newEigyoNm) {
      eigyoNm = newEigyoNm;
  }

  /**
   * <p>[概 要] サービスセンタＣＤを設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newScCd サービスセンタＣＤ
   */
  public void setScCd(int newScCd) {
      scCd = newScCd;
  }

  /**
   * <p>[概 要] サービスセンタ名称を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newScNm サービスセンタ名称
   */
  public void setScNm(String newScNm) {
      scNm = newScNm;
  }

  /**
   * <p>[概 要] 資産管理会社名称を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newSisanNm 資産管理会社名称
   */
  public void setSisanNm(String newSisanNm) {
      sisanNm = newSisanNm;
  }

  /**
   * <p>[概 要] ビルランクを設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newBillRank ビルランク
   */
  public void setBillRank(String newBillRank) {
      billRank = newBillRank;
  }

  /**
   * <p>[概 要] 保持情報を返します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 保持情報
   */
  public String toString() {

      StringBuffer sb = new StringBuffer("");

      sb.append(super.toString());
      sb.append(", billId = ");
      sb.append(billId);
      sb.append(", billNm = ");
      sb.append(billNm);
      sb.append(", billKnm = ");
      sb.append(billKnm);
      sb.append(", eigyoCd = ");
      sb.append(eigyoCd);
      sb.append(", eigyoNm = ");
      sb.append(eigyoNm);
      sb.append(", scCd = ");
      sb.append(scCd);
      sb.append(", scNm = ");
      sb.append(scNm);
      sb.append(", sisanNm = ");
      sb.append(sisanNm);
      sb.append(", billRank = ");
      sb.append(billRank);
      return sb.toString();
  }

}

/*
* $Log: BillInfoGetBO.java,v $
* Revision 1.1.1.1  2017/04/26 10:02:11  cvs
*
*
*/
