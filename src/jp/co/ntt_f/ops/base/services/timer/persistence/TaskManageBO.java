package jp.co.ntt_f.ops.base.services.timer.persistence;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

import jp.co.ntt_f.ops.base.services.timer.AbstractSchedulerTask;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;

/**
 * <p>[概 要] タスク管理情報を格納します。</p>
 * <p>[詳 細] タスク管理テーブルの検索条件、検索結果、更新内容を格納します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class TaskManageBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaskManageBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このオブジェクトをコレクションにマッピングする際のキーです。
     */
    static final String MAPPING_KEY = "TaskManageBO";

    /**
     * タスク ID です。
     */
    private String taskId;

    /**
     * IP アドレスです。
     */
    private String ipAddress;

    /**
     * サーバ種別です。
     */
    private String serverSbt;

    /**
     * タスクです。
     */
    private AbstractSchedulerTask schedulerTask;

    /**
     * スケジュール情報です。
     */
    private IScheduleIterator scheduleIterator;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TaskManageBO() {
    }

    /**
     * <p>[概 要] タスク ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タスク ID
     */
    public String getTaskId() {
        return taskId;
    }

    /**
     * <p>[概 要] IP アドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IP アドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] サーバ種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ種別
     */
    public String getServerSbt() {
        return serverSbt;
    }

    /**
     * <p>[概 要] タスクを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タスク
     */
    public AbstractSchedulerTask getSchedulerTask() {
        return schedulerTask;
    }

    /**
     * <p>[概 要] スケジュール情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スケジュール情報
     */
    public IScheduleIterator getScheduleIterator() {
        return scheduleIterator;
    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public String getRecUpdateId() {
        return recUpdateId;
    }

    /**
     * <p>[概 要] タスク ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaskId タスク ID
     */
    public void setTaskId(String newTaskId) {
        taskId = newTaskId;
    }

    /**
     * <p>[概 要] IP アドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress IP アドレス
     */
    public void setIpAddress(String newIpAddress) {
        ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] サーバ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServerSbt サーバ種別
     */
    public void setServerSbt(String newServerSbt) {
        serverSbt = newServerSbt;
    }

    /**
     * <p>[概 要] タスクを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSchedulerTask タスク
     */
    public void setSchedulerTask(AbstractSchedulerTask newSchedulerTask) {
        schedulerTask = newSchedulerTask;
    }

    /**
     * <p>[概 要] スケジュール情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScheduleIterator スケジュール情報
     */
    public void setScheduleIterator(IScheduleIterator newScheduleIterator) {
        scheduleIterator = newScheduleIterator;
    }

    /**
     * <p>[概 要] レコード更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId レコード更新者
     */
    public void setRecUpdateId(String newRecUpdateId) {
        recUpdateId = newRecUpdateId;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("taskId = ");
        sb.append(taskId);
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        sb.append(", serverSbt = ");
        sb.append(serverSbt);
        sb.append(", schedulerTask = ");

        if (schedulerTask == null) {
            sb.append("null");
        } else {
            sb.append("{");
            sb.append(schedulerTask);
            sb.append("}");
        }

        sb.append(", scheduleIterator = ");

        if (scheduleIterator == null) {
            sb.append("null");
        } else {
            sb.append("{");
            sb.append(scheduleIterator);
            sb.append("}");
        }

        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);

        return new String(sb);

    }

}

/*
 * $Log: TaskManageBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
