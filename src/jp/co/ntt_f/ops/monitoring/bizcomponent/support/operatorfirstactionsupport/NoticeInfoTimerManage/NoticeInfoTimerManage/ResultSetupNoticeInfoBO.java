package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoTimerManage.NoticeInfoTimerManage;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
* <p>[概 要] アラーム設定情報取得時の結果格納クラスです。</p>
* <p>[詳 細] 特にありません。</p>
* <p>[備 考] 特にありません。</p>
* <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
* <p>[履 歴] 2008/01/14 v3_2-35 新規</p>
* <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
* <p>$Revision: 1.1.1.1 $</p>
* @author 2007/01/14 山田 直樹 初版
*/
public class ResultSetupNoticeInfoBO implements IBusinessObject {

  /**
   * 履歴情報格納変数です。
   */
  private static final String rcsid = "$Id: ResultSetupNoticeInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

  /**
   * アラーム名称です。
   */
  private String noticeInfoNm = null;

  /**
   * 連絡先です。
   */
  private String renrakuNm = null;

  /**
   * アラーム内容です。
   */
  private String noticeInfoNaiyo = null;

  /**
   * アラーム通知時間です。
   */
  private int noticeInfoTuchitime = NullValueConstants.INT_NULL;

  /**
   * 繰り返し通知間隔です。
   */
  private int noticeInfoTuchintv = NullValueConstants.INT_NULL;

  /**
   * 通知解除条件です。
   */
  private int noticeInfoTuchikaijo = Integer.MIN_VALUE;

  /**
   * 通知端末種別ＣＤです。
   */
  private int tuchiTermSbtCd = Integer.MIN_VALUE;


  /**
   * <p>[概 要] アラーム名称を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return アラーム名称
   */
  public String getNoticeInfoNm() {
      return noticeInfoNm;
  }

  /**
   * <p>[概 要] アラーム名称を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newNoticeInfoNm アラーム名称
   */
  public void setNoticeInfoNm(String newNoticeInfoNm) {
      noticeInfoNm = newNoticeInfoNm;
  }

  /**
   * <p>[概 要] 連絡先を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 連絡先
   */
  public String getRenrakuNm() {
      return renrakuNm;
  }

  /**
   * <p>[概 要] 連絡先を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newRenrakuNm 連絡先
   */
  public void setRenrakuNm(String newRenrakuNm) {
      renrakuNm = newRenrakuNm;
  }

  /**
   * <p>[概 要] アラーム内容を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return アラーム内容
   */
  public String getNoticeInfoNaiyo() {
      return noticeInfoNaiyo;
  }

  /**
   * <p>[概 要] アラーム内容を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newNoticeInfoNaiyo アラーム内容
   */
  public void setNoticeInfoNaiyo(String newNoticeInfoNaiyo) {
      noticeInfoNaiyo = newNoticeInfoNaiyo;
  }

  /**
   * <p>[概 要] アラーム通知時間を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return アラーム通知時間
   */
  public int getNoticeInfoTuchitime() {
      return noticeInfoTuchitime;
  }

  /**
   * <p>[概 要] アラーム通知時間を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newNoticeInfoTuchitime アラーム通知時間
   */
  public void setNoticeInfoTuchitime(int newNoticeInfoTuchitime) {
      noticeInfoTuchitime = newNoticeInfoTuchitime;
  }

  /**
   * <p>[概 要] 繰り返し通知間隔を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 繰り返し通知間隔
   */
  public int getNoticeInfoTuchintv() {
      return noticeInfoTuchintv;
  }

  /**
   * <p>[概 要] 繰り返し通知間隔を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newNoticeInfoTuchintv 繰り返し通知間隔
   */
  public void setNoticeInfoTuchintv(int newNoticeInfoTuchintv) {
      noticeInfoTuchintv = newNoticeInfoTuchintv;
  }

  /**
   * <p>[概 要] 通知解除条件を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 通知解除条件
   */
  public int getNoticeInfoTuchikaijo() {
      return noticeInfoTuchikaijo;
  }

  /**
   * <p>[概 要] 通知解除条件を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newNoticeInfoTuchikaijo 通知解除条件
   */
  public void setNoticeInfoTuchikaijo(int newNoticeInfoTuchikaijo) {
      noticeInfoTuchikaijo = newNoticeInfoTuchikaijo;
  }

  /**
   * <p>[概 要] 通知端末種別ＣＤを取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 通知端末種別ＣＤ
   */
   public int getTuchiTermSbtCd() {
       return tuchiTermSbtCd;
   }

  /**
   * <p>[概 要] 通知端末種別ＣＤを設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newTuchiTermSbtCd 通知端末種別ＣＤ
   */
   public void setTuchiTermSbtCd(int newTuchiTermSbtCd) {
       tuchiTermSbtCd = newTuchiTermSbtCd;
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
      sb.append(", noticeInfoNm = ");
      sb.append(noticeInfoNm);
      sb.append(", renrakuNm = ");
      sb.append(renrakuNm);
      sb.append(", noticeInfoNaiyo = ");
      sb.append(noticeInfoNaiyo);
      sb.append(", noticeInfoTuchitime = ");
      sb.append(noticeInfoTuchitime);
      sb.append(", noticeInfoTuchintv = ");
      sb.append(noticeInfoTuchintv);
      sb.append(", noticeInfoTuchikaijo = ");
      sb.append(tuchiTermSbtCd);
      sb.append(", tuchiTermSbtCd = ");
      sb.append(noticeInfoTuchikaijo);


      return sb.toString();
  }
}

/*
* $Log: ResultSetupNoticeInfoBO.java,v $
* Revision 1.1.1.1  2017/04/26 10:02:11  cvs
*
*
*/
