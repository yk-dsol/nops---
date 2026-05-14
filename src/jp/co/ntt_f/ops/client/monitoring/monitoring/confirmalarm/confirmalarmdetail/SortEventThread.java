package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Collections;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractMonitoringEventThread;

/**
 * <p>[概 要] 警報確認詳細テーブルの更新を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2026/02/13 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 * @author 2026/02/13 金 スヒョン IV-V1-2-1 変更
 */
public final class SortEventThread extends AbstractMonitoringEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SortEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * エラーダイアログです。
     */
    private MonitoringDialog errorDialog = null;

    /**
     * 並べ替え処理で使用する条件項目です。
     */
    private String[] sortItem = null;

    /**
     *  並べ替え処理で使用する昇順降順条件です。
     */
    private boolean[] orderList = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 処理中ダイアログの親フレーム
     * @param newSortItem 並べ替え処理で使用する条件項目
     * @param newOrderList 並べ替え処理で使用する昇順降順条件
     */
    public SortEventThread(AbstractAsyncFrame newParentFrame,
                            String[] newSortItem,
                            boolean[] newOrderList) {
        super(newParentFrame, true);
        sortItem = newSortItem;
        orderList = newOrderList;
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        // 警報確認詳細機能の表示されているテーブルよりスナップショットを取得
        ConfirmAlarmDetailCL frame = (ConfirmAlarmDetailCL) super.parentFrame;
        // IV-V1-2-1 変更行
        //final List rowGroupList = frame.getVisibleTable().getSnapShotGroupRowList();
        final List rowGroupList = frame.getVisibleTable().getSnapShotGroupRowViewList();

        // ソート実行
        Collections.sort(rowGroupList, new TableRowComparator(sortItem, orderList));

        // 警報確認詳細テーブルを更新
        ((ConfirmAlarmDetailCL) this.getParentFrame()).sortTable(rowGroupList);
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] エラーダイアログが存在する場合は表示します。</p>
     * <p>[備 考] このメソッドでは非同期処理画面へ監視イベントの通知を中断しています。</p>
     */
    protected void terminate() {

        // エラーダイアログが存在する場合
        if (errorDialog != null) {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        // エラーダイアログを表示
                        errorDialog.showDialog();
                    }
                });
            } catch (InterruptedException e) {

                // 対応する必要はありません
            } catch (InvocationTargetException e) {

                // 対応する必要はありません
            }
        }
    }
}

/*
 * $Log: SortEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
