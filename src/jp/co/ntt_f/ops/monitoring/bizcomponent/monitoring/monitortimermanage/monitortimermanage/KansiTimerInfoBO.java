package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitortimermanage.monitortimermanage;

import java.sql.Timestamp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視サーバ管理情報のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class KansiTimerInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KansiTimerInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能ＩＤです。
     */
    private String funcId;

    /**
     * ビルＩＤです。
     */
    private String billId;

    /**
     * タスクＩＤです。
     */
    private String taskId;

    /**
     * サーバ管理IDです。
     */
    private long servermId;

    /**
     * タイムアウト日時です。
     */
    private Timestamp timeoutDt;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KansiTimerInfoBO() {
        super();
    }

    /**
     * <p>[概 要] 機能ＩＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能ＩＤ
     */
    public String getFuncId() {
        return funcId;
    }

    /**
     * <p>[概 要] 機能ＩＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFuncId 機能ＩＤ
     */
    public void setFuncId(String newFuncId) {
        this.funcId = newFuncId;
    }

    /**
     * <p>[概 要] ビルＩＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        this.billId = newBillId;
    }

    /**
     * <p>[概 要] タスクＩＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タスクＩＤ
     */
    public String getTaskId() {
        return taskId;
    }

    /**
     * <p>[概 要] タスクＩＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaskId タスクＩＤ
     */
    public void setTaskId(String newTaskId) {
        this.taskId = newTaskId;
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
        this.servermId = newServermId;
    }

    /**
     * <p>[概 要] タイムアウト日時を返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タイムアウト日時
     */
    public Timestamp getTimeoutDt() {
        return timeoutDt;
    }

    /**
     * <p>[概 要] タイムアウト日時を設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTimeoutDt タイムアウト日時
     */
    public void setTimeoutDt(Timestamp newTimeoutDt) {
        this.timeoutDt = newTimeoutDt;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("funcId = ");
        sb.append(funcId);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", taskId = ");
        sb.append(taskId);
        sb.append(", servermId = ");
        sb.append(servermId);
        sb.append(", timeoutDt = ");
        sb.append(timeoutDt);

        return new String(sb);

    }

}

/*
 * $Log: KansiTimerInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
