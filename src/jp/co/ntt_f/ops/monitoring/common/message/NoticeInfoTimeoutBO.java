package jp.co.ntt_f.ops.monitoring.common.message;

import jp.co.ntt_f.ops.base.message.timer.AbstractTimeoutMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
* <p>[概 要] アラームタイマタイムアウト情報ビジネスオブジェクトです。</p>
* <p>[詳 細] アラームタイマタイムアウトに取得するアラームＩＤを保持するＢＯ。</p>
* <p>[備 考] 特にありません。</p>
* <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
* <p>[履 歴] 2008/01/08 v3_2-35 新規</p>
* <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
* <p>$Revision: 1.1.1.1 $</p>
* @author 2008/01/08 山田 直樹 初版
*/
public class NoticeInfoTimeoutBO extends AbstractTimeoutMessage {

  /**
   * 履歴情報格納変数です。
   */
  private static final String rcsid = "$Id: NoticeInfoTimeoutBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

  /**
   * アラームＩＤです。
   */
  private  long noticeInfoId = NullValueConstants.LONG_NULL;

  /**
   * 東西ＯＰＣコードです。
   */
  private int opcSbtCd = NullValueConstants.INT_NULL;

  /**
   * <p>[概 要] アラームＩＤを取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return アラームＩＤ
   */
  public long getNoticeInfoId() {
      return noticeInfoId;
  }

  /**
   * <p>[概 要] アラームＩＤを設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newNoticeInfoId アラームＩＤ
   */
  public void setNoticeInfoId(long newNoticeInfoId) {
      noticeInfoId = newNoticeInfoId;
  }

  /**
   * <p>[概 要] 東西ＯＰＣコードを取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 東西ＯＰＣコード
   */
  public int getOpcSbtCd() {
      return opcSbtCd;
  }

  /**
   * <p>[概 要] 東西ＯＰＣコードを設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newOpcSbtCd 東西ＯＰＣコード
   */
  public void setOpcSbtCd(int newOpcSbtCd) {
      opcSbtCd = newOpcSbtCd;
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
      sb.append("noticeInfoId = ");
      sb.append(noticeInfoId);
      sb.append("opcSbtCd = ");
      sb.append(opcSbtCd);
      return sb.toString();
  }
}

/*
* $Log: NoticeInfoTimeoutBO.java,v $
* Revision 1.1.1.1  2017/04/26 10:02:11  cvs
*
*
*/
