package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import java.util.Collections;
import java.util.List;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractMonitoringEventThread;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 停電監視テーブルの並べ替え処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/25 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/25 松宮 亜希 初版
 */
final class PowerfailMonitorTableSortThread extends AbstractMonitoringEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorTableSortThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(PowerfailMonitorTableSortThread.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 並べ替えの場合に使用されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 処理中ダイアログの親フレーム
     */
    public PowerfailMonitorTableSortThread(AbstractAsyncFrame parentFrame) {

        super(parentFrame, true);
    }

    /**
     * <p>[概 要] run() メソッドから最初に呼び出されます。preAction() の前の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 処理中ダイアログを出力しないためにオーバーライドしています。</p>
     */
    protected void initialize() {

        // 自画面を非活性化
        parentFrame.setEnabled(false);
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("停電監視機能：並べ替え処理を非同期で行う為のスレッド開始");
        }

        // 停電監視機能の表示されているテーブルよりスナップショットを取得
        PowerfailMonitorCL frame = (PowerfailMonitorCL) getParentFrame();
        List rowGroupList = frame.getVisibleTable().getSnapShotGroupRowList();

        // 並べ替え処理を実行
        PowerfailMonitorSortCondition sortCondition = PowerfailMonitorSortCondition.getInstance();
        Collections.sort(rowGroupList, new PowerfailMonitorComparator(
                sortCondition.getPriorityCode(), sortCondition.getPriorityOrder()));

        // 停電監視テーブルを並べ替え
        frame.sortPowerfailMonitorTable(rowGroupList);

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("停電監視機能：並べ替え処理を非同期で行う為のスレッド終了");
        }
    }

    /**
     * <p>[概 要] action() の後の terminate() 前の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preTerminate() {

        // 自画面を活性化
        parentFrame.setEnabled(true);
    }
}

/*
 * $Log: PowerfailMonitorTableSortThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */