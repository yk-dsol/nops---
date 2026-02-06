package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoManage.NoticeInfoManage;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
* <p>[概 要] アラームタイマ引渡情報ビジネスオブジェクトです。</p>
* <p>[詳 細] アラームタイマ管理機能に引き渡すアラームＩＤを保持するＢＯ。</p>
* <p>[備 考] 特にありません。</p>
* <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
* <p>[履 歴] 2007/12/28 v3_2-35 新規</p>
* <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
* <p>$Revision: 1.1.1.1 $</p>
* @author 2007/12/28 井堀 亮佑 初版
*/
public class NoticeInfoGetBO implements IBusinessObject {

  /**
   * 履歴情報格納変数です。
   */
  private static final String rcsid = "$Id: NoticeInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

  /**
   * このオブジェクトをコレクションにマッピングする際のキーです。
   */
  public static final String MAPPING_KEY = "NoticeInfoGetBO";

  /**
   * アラームＩＤです。
   */
  private  long noticeInfoId = NullValueConstants.LONG_NULL;

  /**
   * 警報ＩＤです。
   */
  private  long keihoId = NullValueConstants.LONG_NULL;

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
   * <p>[概 要] 警報ＩＤを取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 警報ＩＤ
   */
  public long getKeihoId() {
      return keihoId;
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
   * <p>[概 要] アラームＩＤを設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newsetNoticeInfoId アラームＩＤ
   */
  public void setNoticeInfoId(long newsetNoticeInfoId) {
      noticeInfoId = newsetNoticeInfoId;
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
      sb.append(" noticeInfo = ");
      sb.append(noticeInfoId);
      sb.append(", keihoId = ");
      sb.append(keihoId);
      sb.append(", opcSbtCd = ");
      sb.append(opcSbtCd);
      return sb.toString();
  }
}

/*
* $Log: NoticeInfoGetBO.java,v $
* Revision 1.1.1.1  2017/04/26 10:02:11  cvs
*
*
*/
