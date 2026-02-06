package jp.co.ntt_f.ops.client.operation.test.systemalarmtest.systemalarmtest;

import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;

/**
 * <p>[概 要] 並び替えイベントスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
final class SortEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SortEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * システム警報試験画面です。
     */
    private SystemAlarmTestCL systemAlarmTestCL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSystemAlarmTestCL システム警報試験画面
     */
    public SortEventThread(SystemAlarmTestCL newSystemAlarmTestCL) {
        super(newSystemAlarmTestCL);
        this.systemAlarmTestCL = newSystemAlarmTestCL;
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] システム警報試験画面を無効（ SystemAlarmTestCL#setEnabled(false) ）にします。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initialize() {
        this.systemAlarmTestCL.setEnabled(false);
    }

    /**
     * <p>[概 要] イベント前処理を実行します。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preAction() {
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {
        this.systemAlarmTestCL.sortByDoubleBuffering();
    }

    /**
     * <p>[概 要] 終了前処理を実行します。</p>
     * <p>[詳 細] システム警報試験画面を有効（ SystemAlarmTestCL#setEnabled(true) ）にします。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preTerminate() {
        this.systemAlarmTestCL.setEnabled(true);
    }
}

/*
 * $Log: SortEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */