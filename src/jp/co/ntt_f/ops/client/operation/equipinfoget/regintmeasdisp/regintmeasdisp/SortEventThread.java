package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.util.Comparator;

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
class SortEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SortEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 定間隔計測表示画面です。
     */
    private final RegIntMeasDispCL regIntMeasDispCL;

    /**
     * テーブル行並べ替え比較関数です。
     */
    private final Comparator comparator;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasDispCL 定間隔計測表示画面
     * @param newComparator テーブル行並べ替え比較関数
     */
    public SortEventThread(RegIntMeasDispCL newRegIntMeasDispCL, Comparator newComparator) {
        super(newRegIntMeasDispCL);
        this.regIntMeasDispCL = newRegIntMeasDispCL;
        comparator = newComparator;
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 定間隔計測表示画面を無効（ RegIntMeasDispCL#setEnabled(false) ）にします。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initialize() {
        this.regIntMeasDispCL.setEnabled(false);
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
        try {
            // 結果が正常のとき
            regIntMeasDispCL.getLock().acquire();
            this.regIntMeasDispCL.sortByDoubleBuffering(comparator);
        } catch (InterruptedException e) {
        } finally {
            regIntMeasDispCL.getLock().release();
        }
    }

    /**
     * <p>[概 要] 終了前処理を実行します。</p>
     * <p>[詳 細] 定間隔計測表示画面を有効（ RegIntMeasDispCL#setEnabled(true) ）にします。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preTerminate() {
        this.regIntMeasDispCL.setEnabled(true);
    }
}

/*
 * $Log: SortEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */