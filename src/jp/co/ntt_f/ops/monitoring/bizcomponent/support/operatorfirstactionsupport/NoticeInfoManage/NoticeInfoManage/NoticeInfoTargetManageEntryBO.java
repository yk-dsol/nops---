package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoManage.NoticeInfoManage;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
* <p>[概 要] アラーム対象警報管理登録情報ビジネスオブジェクトです。</p>
* <p>[詳 細] 特にありません。</p>
* <p>[備 考] 特にありません。</p>
* <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
* <p>[履 歴] 2007/12/28 v3_2-35 新規</p>
* <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
* <p>$Revision: 1.1.1.1 $</p>
* @author 2007/12/28 井堀 亮佑 初版
*/
public class NoticeInfoTargetManageEntryBO implements IBusinessObject {

  /**
   * 履歴情報格納変数です。
   */
  private static final String rcsid = "$Id: NoticeInfoTargetManageEntryBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

  /**
   * アラーム対象警報管理ＩＤです。
   */
  private long taisyoId = NullValueConstants.LONG_NULL;

  /**
   * アラームＩＤです。
   */
  private long alarmId =  NullValueConstants.LONG_NULL;

  /**
   * ビルＩＤです。
   */
  private String billId = null;

  /**
   * 警報ＩＤです。
   */
  private long keihoId =  NullValueConstants.LONG_NULL;

  /**
   * 通知日時です。
   */
  private Timestamp tuchiTime =  null;

  /**
   * 登録日時です。
   */
  private Timestamp entTime =  null;

  /**
   * <p>[概 要] アラーム対象警報管理ＩＤを取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return アラームＩＤ
   */
  public long getTaisyoId() {
      return taisyoId;
  }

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
   * <p>[概 要] ビルＩＤを取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return ビルＩＤ
   */
  public String getBillId() {
      return billId;
  }

  /**
   * <p>[概 要] 警報ＩＤを取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 警報ＩＤ
   */
  public long getKeihoId() {
      return keihoId;
  }

  /**
   * <p>[概 要] 通知開始時間を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 通知開始時間
   */
  public Timestamp getTuchiTime() {
      return tuchiTime;
  }

  /**
   * <p>[概 要] 登録日時を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 登録日時
   */
  public Timestamp getEntTime() {
      return entTime;
  }

  /**
   * <p>[概 要] アラーム対象警報管理ＩＤを設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newTaisyoId アラーム対象警報管理ＩＤ
   */
  public void setTaisyoId(long newTaisyoId) {
      taisyoId = newTaisyoId;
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
   * <p>[概 要] ビルＩＤを設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newBillId ビルＩＤ
   */
  public void setBillId(String newBillId) {
      billId = newBillId;
  }

  /**
   * <p>[概 要] 警報ＩＤを設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newKeihoId 警報ＩＤ
   */
  public void setKeihoId(long newKeihoId) {
      keihoId = newKeihoId;
  }

  /**
   * <p>[概 要] 通知開始時間を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newTuchiTime 通知開始時間
   */
  public void setTuchiTime(Timestamp newTuchiTime) {
      tuchiTime = newTuchiTime;
  }

  /**
   * <p>[概 要] 登録日時を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newEntTime 登録日時
   */
  public void setEntTime(Timestamp newEntTime) {
      entTime = newEntTime;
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
      sb.append(", billId = ");
      sb.append(billId);
      sb.append(", keihoId = ");
      sb.append(keihoId);

      return sb.toString();
  }

}

/*
* $Log: NoticeInfoTargetManageEntryBO.java,v $
* Revision 1.1.1.1  2017/04/26 10:02:11  cvs
*
*
*/
