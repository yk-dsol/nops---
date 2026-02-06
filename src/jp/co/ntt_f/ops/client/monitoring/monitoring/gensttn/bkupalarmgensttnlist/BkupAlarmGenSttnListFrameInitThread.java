package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlist;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.common.OpcDefaultSort;
import jp.co.ntt_f.ops.client.monitoring.common.OpcSortParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractFrameInitThread;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.EventHistoryEntryThread;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListComparator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListSystemDefaultSorter;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorymanage.eventhistorymanage.MoniterinigEventHistoryBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視画面管理へ監視イベントリスナ（監視イベントフック）を登録し
 *            登録に成功した場合に警報キャッシュへ初期読み込みを行うスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/23 CWK2-0087 FC2 対応。</p>
 * <p>[履 歴] 2007/11/21 v3_1-43 変更
 *            2008/3/8  CW31-0350SI 修正</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梶村 健太
 * @author 2006/08/23 鈴木 加奈 CWK2-0087 FC2 メッセージ変更
 * @author 2007/11/21 宮澤 宇寛 v3_1-43 変更
 * @author 2008/3/8  宮澤 宇寛 CW31-0350SI 修正
 */
final class BkupAlarmGenSttnListFrameInitThread extends AbstractFrameInitThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupAlarmGenSttnListFrameInitThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(BkupAlarmGenSttnListFrameInitThread.class);

    /**
     * B系警報発生状況一覧機能で使用するイベント内容です。
     */
    private static final String EVENT_CONTENT = "B系警報発生状況一覧表示";

    /**
     * B系警報発生状況一覧機能で使用するイベント履歴登録要求電文の電文 ID です。
     */
    private static final String REQUEST_MESSAGE_ID = "BA11001";

    // CWK2-0087 FC2 追加開始
    /**
     * ログ用のシステム異常の場合のメッセージIDです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";
    // CWK2-0087 FC2 追加終了

    /**
     * エラーダイアログです。
     */
    private MonitoringDialog errorDialog;

    /**
     * 優先されるキーのコードです。
     */
    private String[] priorityCode = new String[]{"00", "00", "00", "00"};

    /**
     * 優先されるキーの昇順・降順条件です。
     */
    private boolean[] priorityOrder = new boolean[]{true, true, true, true};

    //v3_1-43 追加開始
    /**
     * 追加するキーのコード（14：Ｂ系監視中）です。
     */
    private String[] priorityCodeBkup = {"14"};

    /**
     * 追加するキーの昇順・降順条件（false：降順）です。
     */
    private boolean[] priorityOrderBkup = {false};
    //v3_1-43 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     */
    protected BkupAlarmGenSttnListFrameInitThread(AbstractAsyncFrame parentFrame) {

        super(parentFrame);
    }

    /**
     * <p>[概 要] 監視イベント通知リスナの管理へ監視イベントリスナ（監視イベントフック）を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws Exception 何らかの例外が発生した場合
     */
    protected void registerMonitoringEventListener() throws Exception {

        // B系警報発生状況一覧画面を監視画面管理に登録
        Object[] listenerObj = {getParentFrame().getMonitoringEventHook(), null};
        MonitoringScreenManager.getInstance().putAlarmListener(BkupAlarmGenSttnListCL.FUNCTION_ID, listenerObj);
    }

    /**
     * <p>[概 要] 画面初期処理を行います。
     *            preAction() の後の preTerminate() 前の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドでは非同期処理画面へ監視イベントの通知を中断しています。</p>
     */
    protected void action() {

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("B系発生状況一覧機能：初期情報表示を非同期で行う為のスレッド開始");

            // 負荷調査
            MHH.debug("start : " + System.currentTimeMillis());
        }

        // B系発生状況一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BkupAlarmGenSttnListCacheReader reader = new BkupAlarmGenSttnListCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();

        try {

            // 警報キャッシュの参照処理を実行
            List alarmInfoList = (List) manager.readCache(reader, null);

            // B系発生状況一覧機能で使用する行グループリストを生成
            List rowGroupList = new ArrayList();

            // 警報情報リストより行グループリストを作成
            int alarmInfoListCount = alarmInfoList.size();
            for (int i = 0; i < alarmInfoListCount; i++) {

                rowGroupList.add(new BkupAlarmGenSttnListRowGroup((BkupAlarmGenSttnListCL) this.getParentFrame(),
                                                             (BkupAlarmGenSttnListAlarmInfo) alarmInfoList.get(i)));
            }

            // OPCデフォルトソート判定処理
            if (OpcDefaultSort.getInstance().getAttribute(OpcDefaultSort.GYOUMU_ID_BKUPGEN)) {

                // 条件取得
                priorityCode  = OpcSortParameters.getInstance().getKey();
                priorityOrder = OpcSortParameters.getInstance().getOrder();

                //v3_1-43 追加開始
                //最新Ｍ系異常中フラグの条件 ＋ OPCデフォルトソートの条件を格納する配列を生成
                String[] newPriorityCode = new String[priorityCode.length + 1];
                boolean[] newPriorityOrder = new boolean[priorityOrder.length + 1];

                // priorityCodeを新規作成
                System.arraycopy(priorityCodeBkup, 0, newPriorityCode, 0, 1);
                System.arraycopy(priorityCode, 0, newPriorityCode, 1, priorityCode.length);

                // priorityOrderを新規作成
                System.arraycopy(priorityOrderBkup, 0, newPriorityOrder, 0, 1);
                System.arraycopy(priorityOrder, 0, newPriorityOrder, 1, priorityOrder.length);
                //v3_1-43 追加終了

                //v3_1-43 変更開始
                //  並べ替え処理を実行(OPCデフォルトソートの並べ替え条件)
                //Collections.sort(rowGroupList, new GenSttnListComparator(priorityCode, priorityOrder));

                //並び替えを実行(最新Ｍ系異常中フラグの条件 ＋ OPCデフォルトソートの並べ替え条件)
                Collections.sort(rowGroupList, new GenSttnListComparator(newPriorityCode, newPriorityOrder));
                //v3_1-43 変更終了

                //CW31-0350SI 追加開始
                // セルの表示、非表示設定
                BkupAlarmGenSttnListCellOnOff.setCellOnOff(rowGroupList);

                // B系発生状況一覧テーブルを更新
                ((BkupAlarmGenSttnListCL) this.getParentFrame()).initDispTable(rowGroupList,
                                                                                    newPriorityCode,
                                                                                    newPriorityOrder);
                //CW31-0350SI 追加終了
            } else {

                // 並べ替え処理を実行(システムデフォルトソートの並べ替え条件)
                //v3_1-43 変更行
                //rowGroupList = GenSttnListSystemDefaultSorter.sortSystemdefault(rowGroupList);
                rowGroupList = GenSttnListSystemDefaultSorter.sortSystemBkupAlarm(rowGroupList);

                //CW31-0350SI 追加開始
                // セルの表示、非表示設定
                BkupAlarmGenSttnListCellOnOff.setCellOnOff(rowGroupList);

                // B系発生状況一覧テーブルを更新
                ((BkupAlarmGenSttnListCL) this.getParentFrame()).initDispTable(rowGroupList,
                                                                                    priorityCode,
                                                                                    priorityOrder);
                //CW31-0350SI 追加終了
            }
            //CW31-0350SI 削除開始
            // セルの表示、非表示設定
            //BkupAlarmGenSttnListCellOnOff.setCellOnOff(rowGroupList);

            // B系発生状況一覧テーブルを更新
            //((BkupAlarmGenSttnListCL) this.getParentFrame()).initDispTable(rowGroupList,
            //                                                                    priorityCode,
            //                                                                    priorityOrder);
            //CW31-0350SI 削除終了

        } catch (AlarmCacheException e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(this.getParentFrame().getTitle());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            // CWK2-0087 FC2 修正行
            //logHelper.setMessageId("CZ00102");
            logHelper.setMessageId(SYSTEM_ERROR_LOG);
            logHelper.setException(e);
            logHelper.writeLog();

            // エラーダイアログを生成
            errorDialog = MonitoringDialog.createDialog(
                    this.getParentFrame(),
                    this.getParentFrame().getTitle(),
                    null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    "CZ00102");
        }

        // デバック出力の場合
        if (MHH.isDebug()) {

            // 負荷調査
            MHH.debug("end : " + System.currentTimeMillis());
            MHH.debug("B系発生状況一覧機能：初期情報表示を非同期で行う為のスレッド終了");
        }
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
        } else {

            // イベント履歴登録要求電文を生成
            MoniterinigEventHistoryBO requestMessage = new MoniterinigEventHistoryBO();

            // 送信元機能名をセット
            requestMessage.setSenderFunctionName(this.getParentFrame().getTitle());
            // 電文IDをセット
            requestMessage.setMessageId(REQUEST_MESSAGE_ID);
            // 送信元機能ID
            requestMessage.setSenderFunctionId(this.getParentFrame().getFunctionId());
            // 東西OPC識別CDをセット
            requestMessage.setOpcSbtCd(Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn()));
            // 項番ID
            requestMessage.setItemNumId(MoniterinigEventHistoryBO.ITEMNUMID_SELECT);
            // イベント内容
            requestMessage.setEventNaiyo(EVENT_CONTENT);

            // イベント履歴を非同期で登録する為のスレッド開始
            new EventHistoryEntryThread(requestMessage).start();
        }
    }
}

/*
 * $Log: BkupAlarmGenSttnListFrameInitThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */