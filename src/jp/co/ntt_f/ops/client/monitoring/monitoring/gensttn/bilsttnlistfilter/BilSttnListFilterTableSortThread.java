package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttnlistfilter;

import java.util.Collections;
import java.util.List;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractMonitoringEventThread;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ビル状況一覧（フィルタ）テーブルの並べ替え処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 */
final class BilSttnListFilterTableSortThread extends AbstractMonitoringEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnListFilterTableSortThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(BilSttnListFilterTableSortThread.class);

    /**
     * 優先されるキーのコードです。
     */
    private String[] priorityCode;

    /**
     * 優先されるキーの昇順・降順条件です。
     */
    private boolean[] priorityOrder;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 並べ替えの場合に使用されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame      処理中ダイアログの親フレーム
     * @param priorityCode     優先されるキーのコード
     * @param priorityOrder    優先されるキーの昇順・降順条件
     */
    public BilSttnListFilterTableSortThread(AbstractAsyncFrame parentFrame,
                                            String[] priorityCode,
                                            boolean[] priorityOrder) {

        super(parentFrame, true);
        this.priorityCode = priorityCode;
        this.priorityOrder = priorityOrder;
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("ビル状況一覧（フィルタ）機能：並べ替え処理を非同期で行う為のスレッド開始");
        }

        // 故障発生状況一覧（フィルタ）機能の表示されているテーブルよりスナップショットを取得
        BilSttnListFilterCL frame = (BilSttnListFilterCL) super.parentFrame;
        List rowGroupList = frame.getVisibleTable().getSnapShotGroupRowList();

        // 並べ替え処理を実行
        Collections.sort(rowGroupList, new BilSttnListFilterComparator(priorityCode, priorityOrder));

        // ビル状況一覧フィルタテーブルを更新
        ((BilSttnListFilterCL) this.getParentFrame()).sortSrcListTable(rowGroupList);

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("ビル状況一覧（フィルタ）機能：並べ替え処理を非同期で行う為のスレッド終了");
        }
    }

}

/*
 * $Log: BilSttnListFilterTableSortThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */