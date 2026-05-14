package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.commtrblgensttnlistfilter;

import java.util.Collections;
import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractMonitoringEventThread;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListComparator;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 通信異常発生状況一覧（フィルタ）テーブルの並べ替え処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
final class CommTrblGenSttnListFilterTableSortThread extends AbstractMonitoringEventThread  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommTrblGenSttnListFilterTableSortThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(CommTrblGenSttnListFilterTableSortThread.class);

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
    public CommTrblGenSttnListFilterTableSortThread(AbstractAsyncFrame parentFrame,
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

            MHH.debug("通信異常発生状況一覧（フィルタ）機能：並べ替え処理を非同期で行う為のスレッド開始");
            // 負荷調査
            MHH.debug("start : " + System.currentTimeMillis());
        }

        // 通信異常発生状況一覧（フィルタ）機能の表示されているテーブルよりスナップショットを取得
        CommTrblGenSttnListFilterCL frame = (CommTrblGenSttnListFilterCL) super.parentFrame;
        List rowGroupList = frame.getVisibleTable().getSnapShotGroupRowList();

        // 並べ替え処理を実行
        Collections.sort(rowGroupList, new GenSttnListComparator(priorityCode, priorityOrder));

        // セルの表示、非表示設定
        CommTrblGenSttnListFilterCellOnOff.setCellOnOff(rowGroupList);

        // 通信異常発生状況一覧（フィルタ）テーブルを並べ替え
        ((CommTrblGenSttnListFilterCL) this.getParentFrame()).sortCommTrblGenSttnListFilterTable(rowGroupList);


        // デバック出力の場合
        if (MHH.isDebug()) {

            // 負荷調査
            MHH.debug("end : " + System.currentTimeMillis());
            MHH.debug("通信異常発生状況一覧（フィルタ）機能：並べ替え処理を非同期で行う為のスレッド終了");
        }
    }
}

/*
 * $Log: CommTrblGenSttnListFilterTableSortThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
