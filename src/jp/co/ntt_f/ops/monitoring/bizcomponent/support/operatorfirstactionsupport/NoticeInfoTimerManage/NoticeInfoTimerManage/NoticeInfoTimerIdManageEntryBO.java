package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoTimerManage.NoticeInfoTimerManage;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
* <p>[概 要] アラームタイマ登録情報ビジネスオブジェクトです。</p>
* <p>[詳 細] 特にありません。</p>
* <p>[備 考] 特にありません。</p>
* <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
* <p>[履 歴] 2008/01/08 v3_2-35 新規</p>
* <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
* <p>$Revision: 1.1.1.1 $</p>
* @author 2008/01/08 山田 直樹 初版
*/
public class NoticeInfoTimerIdManageEntryBO implements IBusinessObject {

  /**
   * 履歴情報格納変数です。
   */
  private static final String rcsid = "$Id: NoticeInfoTimerIdManageEntryBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

  /**
   * タスクＩＤです。
   */
  private String taskId = "";

  /**
   * アラームＩＤです。
   */
  private long noticeInfoId =  NullValueConstants.LONG_NULL;

  /**
   * サーバ管理ＩＤです。
   */
  private long servId = NullValueConstants.LONG_NULL;



  /**
   * <p>[概 要] タスクＩＤを取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return タスクＩＤ
   */
   public String getTaskId() {
       return taskId;
   }

  /**
   * <p>[概 要] タスクＩＤを設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newTaskId タスクＩＤ
   */
   public void setTaskId(String newTaskId) {
       taskId = newTaskId;
   }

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
     * <p>[概 要] サーバ管理ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ管理ＩＤ
     */
    public long getServId() {
        return servId;
    }
    /**
     * <p>[概 要] サーバ管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServId サーバ管理ＩＤ
     */
     public void setServId(long newServId) {
         servId = newServId;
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
      sb.append(", taskId = ");
      sb.append(taskId);
      sb.append(", noticeInfoId = ");
      sb.append(noticeInfoId);
      sb.append(", servId = ");
      sb.append(servId);

      return sb.toString();
  }

}

/*
* $Log: NoticeInfoTimerIdManageEntryBO.java,v $
* Revision 1.1.1.1  2017/04/26 10:02:11  cvs
*
*
*/
