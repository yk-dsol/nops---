package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoManage.NoticeInfoManage;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
* <p>[概 要] 発生アラーム取得結果情報ビジネスオブジェクトです。</p>
* <p>[詳 細] 特にありません。</p>
* <p>[備 考] 特にありません。</p>
* <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
* <p>[履 歴] 2007/12/28 v3_2-35 新規</p>
* <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
* <p>$Revision: 1.1.1.1 $</p>
* @author 2007/12/28 井堀 亮佑 初版
*/
public class GeneratingNoticeInfoGetResultBO implements IBusinessObject {

  /**
   * 履歴情報格納変数です。
   */
  private static final String rcsid = "$Id: GeneratingNoticeInfoGetResultBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

  /**
   * アラームＩＤです。
   */
  private long alarmId = NullValueConstants.LONG_NULL;

  /**
   * アラーム名称です。
   */
  private String alarmNm = null;

  /**
   * 連絡先です。
   */
  private String renrakuNm = null;

  /**
   * アラーム内容です。
   */
  private String almNaiyo = null;

  /**
   * アラーム優先度です。
   */
  private long almYusen = NullValueConstants.LONG_NULL;

  /**
   * アラーム通知時間です。
   */
  private int almTuchitime = NullValueConstants.INT_NULL;

  /**
   * 繰り返し通知間隔です。
   */
  private int almTuchintv = NullValueConstants.INT_NULL;

  /**
   * 通知解除条件です。
   */
  private int almTuchikaijo = NullValueConstants.INT_NULL;

  /**
   * 通知端末種別ＣＤです。
   */
  private int termTuchi = NullValueConstants.INT_NULL;

  /**
   * <p>[概 要] アラームＩＤを取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return アラームＩＤ
   */
  public long getAlarmId() {
      return alarmId;
  }

  /**
   * <p>[概 要] アラーム名称を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return アラーム名称
   */
  public String getAlarmNm() {
      return alarmNm;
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
   * <p>[概 要] アラーム内容を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return アラーム内容
   */
  public String getAlmNaiyo() {
      return almNaiyo;
  }

  /**
   * <p>[概 要] アラーム優先度を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return アラーム優先度
   */
  public long getAlmYusen() {
      return almYusen;
  }

  /**
   * <p>[概 要] アラーム通知時間を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return アラーム通知時間
   */
  public int getAlmTuchitime() {
      return almTuchitime;
  }

  /**
   * <p>[概 要] 繰り返し通知間隔を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 繰り返し通知間隔
   */
  public int getAlmTuchintv() {
      return almTuchintv;
  }

  /**
   * <p>[概 要] 通知解除条件を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 通知解除条件
   */
  public int getAlmTuchikaijo() {
      return almTuchikaijo;
  }

  /**
   * <p>[概 要] 通知端末種別ＣＤを取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 通知端末種別ＣＤ
   */
  public int getTermTuchi() {
      return termTuchi;
  }

  /**
   * <p>[概 要] アラームＩＤを設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newAlarmId アラームＩＤ
   */
  public void setAlarmId(long newAlarmId) {
      alarmId = newAlarmId;
  }

  /**
   * <p>[概 要] アラーム名称を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newAlarmNm アラーム名称
   */
  public void setAlarmNm(String newAlarmNm) {
      alarmNm = newAlarmNm;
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
   * <p>[概 要] アラーム内容を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newAlmNaiyo アラーム内容
   */
  public void setAlmNaiyo(String newAlmNaiyo) {
      almNaiyo = newAlmNaiyo;
  }

  /**
   * <p>[概 要] アラーム優先度を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newAlmYusen アラーム優先度
   */
  public void setAlmYusen(long newAlmYusen) {
      almYusen = newAlmYusen;
  }

  /**
   * <p>[概 要] アラーム通知時間を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newAlmTuchitime アラーム通知時間
   */
  public void setAlmTuchitime(int newAlmTuchitime) {
      almTuchitime = newAlmTuchitime;
  }

  /**
   * <p>[概 要] 繰り返し通知間隔を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newAlmTuchintv 繰り返し通知間隔
   */
  public void setAlmTuchintv(int newAlmTuchintv) {
      almTuchintv = newAlmTuchintv;
  }

  /**
   * <p>[概 要] 通知解除条件を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newAlmTuchikaijo 通知解除条件
   */
  public void setAlmTuchikaijo(int newAlmTuchikaijo) {
      almTuchikaijo = newAlmTuchikaijo;
  }

  /**
   * <p>[概 要] 通知端末種別ＣＤを設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newTermTuchi 通知端末種別ＣＤ
   */
  public void setTermTuchi(int newTermTuchi) {
      termTuchi = newTermTuchi;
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
      sb.append(", alarmId = ");
      sb.append(alarmId);
      sb.append(", alarmNm = ");
      sb.append(alarmNm);
      sb.append(", renrakuNm = ");
      sb.append(renrakuNm);
      sb.append(", almNaiyo = ");
      sb.append(almNaiyo);
      sb.append(", almYusen = ");
      sb.append(almYusen);
      sb.append(", almTuchitime = ");
      sb.append(almTuchitime);
      sb.append(", almTuchintv = ");
      sb.append(almTuchintv);
      sb.append(", almTuchikaijo = ");
      sb.append(almTuchikaijo);
      sb.append(", termTuchi = ");
      sb.append(termTuchi);
      return sb.toString();
  }
}

/*
* $Log: GeneratingNoticeInfoGetResultBO.java,v $
* Revision 1.1.1.1  2017/04/26 10:02:11  cvs
*
*
*/
