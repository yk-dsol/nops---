package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.commtrblgensttnlist;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractMonitoringEventThread;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListComparator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListSystemDefaultSorter;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 通信異常発生状況一覧テーブルの更新を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[環 境] 2006/08/23 CWK2-0087 FC2 対応。
 *            2007/01/18 CWK2-0031 S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/08/23 鈴木 加奈 CWK2-0087 FC2 メッセージ変更
 * @author 2007/01/18 梶村 健太 CWK2-0031 S後 バグ修正
 */
final class CommTrblGenSttnListTableUpdThread extends AbstractMonitoringEventThread  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommTrblGenSttnListTableUpdThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(CommTrblGenSttnListTableUpdThread.class);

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
    private String[] priorityCode;

    /**
     * 優先されるキーの昇順・降順条件です。
     */
    private boolean[] priorityOrder;

    /**
     * 初期ロードフラグです。
     */
    private boolean initLoadFlag;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 初期ロード通知イベントの場合に使用されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame   処理中ダイアログの親フレーム
     * @param priorityCode  優先されるキーのコード
     * @param priorityOrder 優先されるキーの昇順・降順条件
     * @param initLoadFlag  初期ロードフラグ
     */
    public CommTrblGenSttnListTableUpdThread(AbstractAsyncFrame parentFrame,
                                          String[] priorityCode,
                                          boolean[] priorityOrder,
                                          boolean initLoadFlag) {

        super(parentFrame, true);
        this.priorityCode = priorityCode;
        this.priorityOrder = priorityOrder;
        this.initLoadFlag = initLoadFlag;
    }

    /**
     * <p>[概 要] run() メソッドから最初に呼び出されます。preAction() の前の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 呼び元により画面を非活性化するか、又は処理中ダイアログを出力するか異なる為オーバーライドしています。</p>
     * <P>[履 歴] CWK2-0031 S後 バグ修正により追加
     */
    protected void initialize() {

        // 初期ロードフラグを判定
        if (initLoadFlag) {

            // 自画面を非活性化
            parentFrame.setEnabled(false);
            if (MHH.isDebug()) {
                MHH.debug("初期ロード情報表示処理開始：画面非活性化");
            }
        } else {

            //処理中ダイアログを出力
            runningDialog = createRunningDialog();
            if (runningDialog != null) {
                try {

                    SwingUtilities.invokeAndWait(new Runnable() {

                        public void run() {

                            runningDialog.showDialog();
                        }
                    });
                } catch (InterruptedException e) {
                } catch (InvocationTargetException e) {
                }
                if (MHH.isDebug()) {
                    MHH.debug("並べ替え処理開始：処理中ダイアログ出力");
                }
            }
        }
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        // デバック出力の場合
        if (MHH.isDebug()) {
            // 初期ロードフラグを判定
            if (initLoadFlag) {
                MHH.debug("通信異常発生状況一覧機能：初期情報表示を非同期で行う為のスレッド開始");
            } else {
                MHH.debug("通信異常発生状況一覧機能：並べ替え処理を非同期で行う為のスレッド開始");
            }
            // 負荷調査
            MHH.debug("start : " + System.currentTimeMillis());
        }

        // 初期ロードフラグを判定
        if (initLoadFlag) {

            // 通信異常発生状況一覧機能で使用する行グループリストを生成
            List rowGroupList = new ArrayList();

            // 通信異常発生状況一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
            CommTrblGenSttnListCacheReader reader = new CommTrblGenSttnListCacheReader();
            // 警報キャッシュマネージャを取得
            AlarmCacheManager manager = AlarmCacheManager.getInstance();

            try {

                // 警報キャッシュの参照処理を実行
                List alarmInfoList = (List) manager.readCache(reader, null);

                // 警報情報リストより行グループリストを作成
                int alarmInfoListCount = alarmInfoList.size();
                for (int i = 0; i < alarmInfoListCount; i++) {

                    rowGroupList.add(new CommTrblGenSttnListRowGroup((CommTrblGenSttnListCL) this.getParentFrame(),
                                                                 (CommTrblGenSttnListAlarmInfo) alarmInfoList.get(i)));
                }

                // 並べ替え条件が変更されていない場合
                if (priorityCode[0] == CommTrblGenSttnListCL.LIST_ITEM_VALUE[0][1]
                    && priorityCode[1] == CommTrblGenSttnListCL.LIST_ITEM_VALUE[0][1]
                    && priorityCode[2] == CommTrblGenSttnListCL.LIST_ITEM_VALUE[0][1]
                    && priorityCode[3] == CommTrblGenSttnListCL.LIST_ITEM_VALUE[0][1]) {

                    // 並べ替え処理を実行(デフォルトの並べ替え条件)
                    rowGroupList = GenSttnListSystemDefaultSorter.sortSystemdefault(rowGroupList);

                } else {

                    // 並べ替え処理を実行
                    Collections.sort(rowGroupList, new GenSttnListComparator(priorityCode, priorityOrder));
                }

                // 行グループリストのセルの表示・非表示を設定
                CommTrblGenSttnListCellOnOff.setCellOnOff(rowGroupList);

                // 通信異常発生状況一覧テーブルを更新
                ((CommTrblGenSttnListCL) this.getParentFrame()).initLoadTable(rowGroupList);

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
        } else {

            // 通信異常発生状況一機能の表示されているテーブルよりスナップショットを取得
            CommTrblGenSttnListCL frame = (CommTrblGenSttnListCL) super.parentFrame;
            List rowGroupList = frame.getVisibleTable().getSnapShotGroupRowList();

            // 並べ替え処理を実行
            Collections.sort(rowGroupList, new GenSttnListComparator(priorityCode, priorityOrder));

            // 行グループリストのセルの表示・非表示を設定
            CommTrblGenSttnListCellOnOff.setCellOnOff(rowGroupList);

            // 通信異常発生状況一テーブルを更新
            ((CommTrblGenSttnListCL) this.getParentFrame()).sortTable(rowGroupList);
        }

        // デバック出力の場合
        if (MHH.isDebug()) {

            // 負荷調査
            MHH.debug("end : " + System.currentTimeMillis());

            // 初期ロードフラグを判定
            if (initLoadFlag) {
                MHH.debug("通信異常発生状況一覧機能：初期ロード表示を非同期で行う為のスレッド終了");
            } else {
                MHH.debug("通信異常発生状況一覧機能：並べ替え処理を非同期で行う為のスレッド終了");
            }
        }
    }

    /**
     * <p>[概 要] action() の後の terminate() 前の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 呼び元により画面を活性化するか、又は処理中ダイアログを消去するか異なる為オーバーライドしています。</p>
     * <P>[履 歴] CWK2-0031 S後 バグ修正により追加
     */
    protected void preTerminate() {

        // 初期ロードフラグを判定
        if (initLoadFlag) {

            // 自画面を活性化
            parentFrame.setEnabled(true);
            if (MHH.isDebug()) {
                MHH.debug("初期ロード情報表示処理終了：画面活性化");
            }
        } else {

            // 処理中ダイアログ消去
            if (runningDialog != null) {
                try {
                    SwingUtilities.invokeAndWait(new Runnable() {

                        public void run() {

                            runningDialog.closeDialog();
                            runningDialog = null;
                        }
                    });
                } catch (InterruptedException e) {
                } catch (InvocationTargetException e) {
                }
                if (MHH.isDebug()) {
                    MHH.debug("並べ替え処理終了：処理中ダイアログ消去");
                }
            }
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
        }
    }
}

/*
 * $Log: CommTrblGenSttnListTableUpdThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
