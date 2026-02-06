package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitornodetrbl.monitornodetrbl;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 再構築タイマ情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class RebuildTimerInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RebuildTimerInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能CDです。
     */
    private String kinouCd;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * タスクIDです。
     */
    private String taskId;

    /**
     * サーバ管理IDです。
     */
    private long servermId = NullValueConstants.LONG_NULL;

    /**
     * タイムアウト日時です。
     */
    private Timestamp timeOut;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RebuildTimerInfoBO() {
    }


    /**
     * <p>[概 要] 機能CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能CD
     */
    public String getKinouCd() {
        return kinouCd;
    }

    /**
     * <p>[概 要] 機能CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKinouCd 機能CD
     */
    public void setKinouCd(String newKinouCd) {
        kinouCd = newKinouCd;
    }

    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] タスクIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タスクID
     */
    public String getTaskId() {
        return taskId;
    }

    /**
     * <p>[概 要] タスクIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaskId タスクID
     */
    public void setTaskId(String newTaskId) {
        taskId = newTaskId;
    }

    /**
     * <p>[概 要] サーバ管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ管理ID
     */
    public long getServermId() {
        return servermId;
    }

    /**
     * <p>[概 要] サーバ管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServermId サーバ管理ID
     */
    public void setServermId(long newServermId) {
        servermId = newServermId;
    }

    /**
     * <p>[概 要] タイムアウト日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タイムアウト日時
     */
    public Timestamp getTimeOut() {
        return timeOut;
    }

    /**
     * <p>[概 要] タイムアウト日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTimeOut タイムアウト日時
     */
    public void setTimeOut(Timestamp newTimeOut) {
        timeOut = newTimeOut;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("RebuildTimerInfoBO = [");
        sb.append("kinouCd = ");
        sb.append(kinouCd);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", taskId = ");
        sb.append(taskId);
        sb.append(", servermId = ");
        sb.append(servermId);
        sb.append(", timeOut = ");
        sb.append(timeOut);
        sb.append("]");

        return new String(sb);
    }

}

/*
 * $Log: RebuildTimerInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
