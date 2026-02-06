package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
* <p>[概 要] 特異情報ビジネスオブジェクトです。</p>
* <p>[詳 細] 特にありません。</p>
* <p>[備 考] 特にありません。</p>
* <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
* <p>[履 歴] 2007/12/28 v3_2-35 新規</p>
* <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
* <p>$Revision: 1.1.1.1 $</p>
* @author 2007/12/28 井堀 亮佑 初版
*/
public class NoticeInfoManageTokuiBO implements IBusinessObject {

  /**
   * 履歴情報格納変数です。
   */
  private static final String rcsid = "$Id: NoticeInfoManageTokuiBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

  /**
   * ビル特異情報有無です。
   */
  private int billTokui = NullValueConstants.INT_NULL;

  /**
   * 装置特異情報有無です。
   */
  private int sotiTokui = NullValueConstants.INT_NULL;

  /**
   * 警報特異情報有無です。
   */
  private int keihoTokui = NullValueConstants.INT_NULL;

  /**
   * <p>[概 要] ビル特異情報を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 検索結果
   */
  public int getBillTokui() {
      return billTokui;
  }

  /**
   * <p>[概 要] 装置特異情報を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 検索結果
   */
  public int getSotiTokui() {
      return sotiTokui;
  }

  /**
   * <p>[概 要] 警報特異情報を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 検索結果
   */
  public int getKeihoTokui() {
      return keihoTokui;
  }

  /**
   * <p>[概 要] ビル特異情報を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newBillTokui ビル特異情報
   */
  public void setBillTokui(int newBillTokui) {
      billTokui = newBillTokui;
  }

  /**
   * <p>[概 要] 装置特異情報を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newSotiTokui 装置特異情報
   */
  public void setSotiTokui(int newSotiTokui) {
      sotiTokui = newSotiTokui;
  }

  /**
   * <p>[概 要] 警報特異情報を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newKeihoTokui 警報特異情報
   */
  public void setKeihoTokui(int newKeihoTokui) {
      keihoTokui = newKeihoTokui;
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
      sb.append("billTokui = ");
      sb.append(billTokui);
      sb.append(", sotiTokui = ");
      sb.append(sotiTokui);
      sb.append(", keihoTokui = ");
      sb.append(keihoTokui);
      return sb.toString();
  }

}

/*
* $Log: NoticeInfoManageTokuiBO.java,v $
* Revision 1.1.1.1  2017/04/26 10:02:11  cvs
*
*
*/
