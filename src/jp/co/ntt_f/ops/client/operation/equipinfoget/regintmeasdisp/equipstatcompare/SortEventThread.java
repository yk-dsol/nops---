package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.equipstatcompare;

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
     * 設備状態選択画面です。
     */
    private EquipStatCompareCL equipStatCompareCL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipStatCompareCL 設備状態選択画面
     */
    public SortEventThread(EquipStatCompareCL newEquipStatCompareCL) {
        super(newEquipStatCompareCL);
        this.equipStatCompareCL = newEquipStatCompareCL;
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 設備状態選択画面を無効（ EquipStatCompareCL#setEnabled(false) ）にします。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initialize() {
        this.equipStatCompareCL.setEnabled(false);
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
        this.equipStatCompareCL.sortByDoubleBuffering();
    }

    /**
     * <p>[概 要] 終了前処理を実行します。</p>
     * <p>[詳 細] 設備状態選択画面を有効（ EquipStatCompareCL#setEnabled(true) ）にします。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preTerminate() {
        this.equipStatCompareCL.setEnabled(true);
    }
}

/*
 * $Log: SortEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */