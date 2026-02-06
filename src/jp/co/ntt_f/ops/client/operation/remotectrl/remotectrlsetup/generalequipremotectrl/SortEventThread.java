package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.util.Collections;
import java.util.List;
import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCP;

/**
 * <p>[概 要] 並び替えイベントスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 */
class SortEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SortEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 一般遠隔制御設定画面です。
     */
    private final GeneralEquipRemoteCtrlCL generalEquipRemoteCtrlCL;

    /**
     * テーブル行並べ替え比較関数です。
     */
    private final SortCondInputCP sortCondInputCP;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGeneralEquipRemoteCtrlCL 一般遠隔制御設定画面
     * @param newSortCondInputCP テーブル行並べ替え比較関数
     */
    public SortEventThread(GeneralEquipRemoteCtrlCL newGeneralEquipRemoteCtrlCL, SortCondInputCP newSortCondInputCP) {
        super(newGeneralEquipRemoteCtrlCL);
        this.generalEquipRemoteCtrlCL = newGeneralEquipRemoteCtrlCL;
        sortCondInputCP = newSortCondInputCP;
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 一般遠隔制御画面を無効（ GeneralEquipRemoteCtrlCL#setEnabled(false) ）にします。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initialize() {
        this.generalEquipRemoteCtrlCL.setEnabled(false);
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
            // 排他の獲得
            generalEquipRemoteCtrlCL.getLock().acquire();
            // 並べ替え条件入力画面から受け取った遷移パラメータ情報を設定
            generalEquipRemoteCtrlCL.sortCondInputCP = sortCondInputCP;
            // ダブルバッファリング用テーブルに対してソート処理実行
            List group = generalEquipRemoteCtrlCL.getVisibleKeihoTable().getSnapShotGroupRowList();  // ソート元テーブルデータ取得
            Collections.sort(group, generalEquipRemoteCtrlCL.new BillKeihoTableComparator());
            generalEquipRemoteCtrlCL.getHiddenKeihoTable().removeAllData();  // ソート先テーブルデータの削除
            generalEquipRemoteCtrlCL.getHiddenKeihoTable().addTableRowGroups(group);
            generalEquipRemoteCtrlCL.sortAlarmHistoryInfo(generalEquipRemoteCtrlCL.getHiddenKeihoTable());  // ソート処理の呼び出し
            // AWTイベントディスパッチスレッドで非同期的に実行
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    // ビル警報テーブルのスイッチ処理
                    generalEquipRemoteCtrlCL.switchKeihoTable();
                }
            });
        } catch (InterruptedException e) {
        } finally {
            // 排他の開放
            generalEquipRemoteCtrlCL.getLock().release();
        }
    }

    /**
     * <p>[概 要] 終了前処理を実行します。</p>
     * <p>[詳 細] 一般遠隔制御設定画面を有効（ RegIntMeasDispCL#setEnabled(true) ）にします。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preTerminate() {
        this.generalEquipRemoteCtrlCL.setEnabled(true);
    }
}

/*
 * $Log: SortEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */