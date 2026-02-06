package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmlist;

import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.List;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractMonitoringEventThread;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報確認一覧テーブルの更新を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/23 CWK2-0087 FC2 対応。</p>
 * <p>[履 歴] 2006/12/20 v2_2-02 変更。
 *            2007/11/03 v3_1-23 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 * @author 2006/08/23 鈴木 加奈 CWK2-0087 FC2 メッセージ変更
 * @author 2006/12/18 方 頴慧 v2_2-02 変更
 * @author 2007/11/03 方 頴慧 v3_1-23  変更
 */
final class ConfirmAlarmListTableUpdThread extends AbstractMonitoringEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmListTableUpdThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(ConfirmAlarmListTableUpdThread.class);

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
    //v2_2-02 変更開始
    //private boolean initLoadFlag;
    private int initLoadFlag;
    //v2_2-02 変更終了
    /**
     * 優先されるキーのコードです。
     */
    private String currentDetailBillId = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame   処理中ダイアログの親フレーム
     * @param priorityCode  優先されるキーのコード
     * @param priorityOrder 優先されるキーの昇順・降順条件
     * @param initLoadFlag  初期ロードフラグ
     */
    //v2_2-02 変更開始
    //public ConfirmAlarmListTableUpdThread(AbstractAsyncFrame parentFrame,
    //                                       String[] priorityCode,
    //                                       boolean[] priorityOrder,
    //                                       boolean initLoadFlag) {
    public ConfirmAlarmListTableUpdThread(AbstractAsyncFrame parentFrame,
            String[] priorityCode, boolean[] priorityOrder, int initLoadFlag) {

        super(parentFrame, true);
        this.priorityCode = priorityCode;
        this.priorityOrder = priorityOrder;
        this.initLoadFlag = initLoadFlag;
    }
    //v2_2-02 変更終了
    //v2_2-02 追加開始
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentDialog  処理中ダイアログの親ダイアログ
     * @param priorityCode  優先されるキーのコード
     * @param priorityOrder 優先されるキーの昇順・降順条件
     * @param initLoadFlag  初期ロードフラグ
     */
    public ConfirmAlarmListTableUpdThread(AbstractAsyncDialog parentDialog,
            String[] priorityCode, boolean[] priorityOrder, int initLoadFlag) {

        super(parentDialog, true);
        this.priorityCode = priorityCode;
        this.priorityOrder = priorityOrder;
        this.initLoadFlag = initLoadFlag;
}

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentDialog  処理中ダイアログの親ダイアログ
     * @param currentDetailBillId 詳細表示ビルID
     * @param priorityCode  優先されるキーのコード
     * @param priorityOrder 優先されるキーの昇順・降順条件
     * @param initLoadFlag  初期ロードフラグ
     */

    public ConfirmAlarmListTableUpdThread(AbstractAsyncDialog parentDialog,
            String currentDetailBillId, String[] priorityCode,
            boolean[] priorityOrder, int initLoadFlag) {

        super(parentDialog, true);
        this.currentDetailBillId = currentDetailBillId;
        this.priorityCode = priorityCode;
        this.priorityOrder = priorityOrder;
        this.initLoadFlag = initLoadFlag;
    }

    /**
     * <p>[概 要] run() メソッドから最初に呼び出されます。preAction() の前の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initialize() {
    }
    //v2_2-02 追加終了
    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        // デバック出力の場合
        if (MHH.isDebug()) {
            //v2_2-02 変更開始
            // 初期ロードフラグを判定
            //if (initLoadFlag) {
            //
            //        MHH.debug("警報確認一覧機能：初期情報表示を非同期で行う為のスレッド開始");
            //} else {
            //
            //    MHH.debug("警報確認一覧機能：並べ替え処理を非同期で行う為のスレッド開始");
            //}
            if (initLoadFlag == 0) {

                MHH.debug("警報確認一覧機能：初期情報表示を非同期で行う為のスレッド開始");
            } else if (initLoadFlag == 1) {

                MHH.debug("警報確認一覧機能：並べ替え処理を非同期で行う為のスレッド開始");
            } else {

                MHH.debug("警報確認一覧機能：詳細画面から処理を非同期で行う為のスレッド開始");
                MHH.debug("警報確認一覧機能：詳細画面から受け取ったビルID：" + currentDetailBillId);
            }
            //v2_2-02 変更終了
        }
        //v2_2-02 変更開始
        // 初期ロードフラグを判定
        //if (initLoadFlag) {
        if (initLoadFlag == 0) {
        //v2_2-02 変更開始

            // 警報確認一覧機能で使用する行グループリストを生成
            //v2_2-02 変更開始
            //List rowGroupList = new ArrayList();
            //v2_2-02 変更終了

            // 警報確認一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
            ConfirmAlarmListCacheReader reader = new ConfirmAlarmListCacheReader();
            // 警報キャッシュマネージャを取得
            AlarmCacheManager manager = AlarmCacheManager.getInstance();

            try {

                // 警報キャッシュの参照処理を実行
                List alarmInfoList = (List) manager.readCache(reader, null);

                // 警報情報リストより行グループリストを作成
                int alarmInfoListCount = alarmInfoList.size();

                //v2_2-02 変更開始
                // 警報確認一覧ビルリストクリア
                if (((ConfirmAlarmListCL) this.getParentDialog()).billList != null) {
                    ((ConfirmAlarmListCL) this.getParentDialog()).billList.clear();
                }

                for (int i = 0; i < alarmInfoListCount; i++) {
                    //ビルリストに追加する
                    ((ConfirmAlarmListCL) this.getParentDialog()).billList.add(alarmInfoList.get(i));
                }
                //v2_2-02 変更開始
                // 並べ替え処理を実行
                //Collections.sort(rowGroupList, new ConfirmAlarmListComparator(priorityCode, priorityOrder));
                Collections.sort(((ConfirmAlarmListCL) this.getParentDialog()).billList, new ConfirmAlarmListComparator(priorityCode, priorityOrder));
                // 警報確認一覧テーブルを更新
                //((ConfirmAlarmListCL) this.getParentFrame()).updSrcListTable(rowGroupList);
                ((ConfirmAlarmListCL) this.getParentDialog()).updSrcListTable();
                //v2_2-02 変更終了

            } catch (AlarmCacheException e) {

                // システム異常ログを出力
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                //v2_2-02 変更開始
                //logHelper.setExecutorName(this.getParentFrame().getTitle());
                logHelper.setExecutorName(this.getParentDialog().getTitle());
                //v2_2-02 変更終了
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                // CWK2-0087 FC2 修正行
                //logHelper.setMessageId("CZ00102");
                logHelper.setMessageId(SYSTEM_ERROR_LOG);
                logHelper.setException(e);
                logHelper.writeLog();
                //v2_2-02 変更開始
                // エラーダイアログを生成
                //errorDialog = MonitoringDialog.createDialog(
                //this.getParentFrame(),
                //this.getParentFrame().getTitle(),
                //null,
                //DialogConstants.BUTTON_KIND_OK,
                //DialogConstants.MESSAGE_KIND_ERROR,
                //"CZ00102");
                errorDialog = MonitoringDialog.createDialog(
                        this.getParentDialog(),
                        this.getParentDialog().getTitle(),
                        null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        "CZ00102");
                //v2_2-02 変更終了
            }
            //} else {
        } else if (initLoadFlag == 1) {
            //v2_2-02 変更開始
            // 警報確認一覧機能の表示されているテーブルよりスナップショットを取得
            //ConfirmAlarmListCL frame = (ConfirmAlarmListCL) super.parentFrame;
            //List rowGroupList = frame.getVisibleTable().getSnapShotGroupRowList();
            //List billList = ((ConfirmAlarmListBillTable)((ConfirmAlarmListCL)super.parentDialog).tblBillList).refFrontBillListData.getList();
            //List nowBillList = ((ConfirmAlarmListCL)super.parentDialog).billList;
            List nowBillList = ((ConfirmAlarmListCL) this.getParentDialog()).billList;
            // 並べ替え処理を実行
            //Collections.sort(rowGroupList, new ConfirmAlarmListComparator(priorityCode, priorityOrder));
            Collections.sort(nowBillList, new ConfirmAlarmListComparator(priorityCode, priorityOrder));
            // 警報確認一覧テーブルを更新
            //((ConfirmAlarmListCL) this.getParentFrame()).updSrcListTable(rowGroupList);
            ((ConfirmAlarmListCL) this.getParentDialog()).updSrcListTable();
            //v2_2-02 変更終了
        //v2_2-02 追加開始
        } else {
            //v3_1-23 変更開始
            //警報確認一覧機能で使用するリストを生成
            //List nowBillList = ((ConfirmAlarmListCL) this.getParentDialog()).billList;
            //for (int i = 0; i < nowBillList.size(); i++) {
            //    if ((((ConfirmAlarmListAlarmInfo) nowBillList.get(i))
            //            .getBillId()).equals(currentDetailBillId)) {
            //        //詳細表示中のビル設定
            //        ((ConfirmAlarmListCL) this.getParentDialog())
            //                .setCurrentBill(((ConfirmAlarmListAlarmInfo) nowBillList
            //                        .get(i)));
            //    }
            //}
            //// 並べ替え処理を実行
            //Collections.sort(nowBillList, new ConfirmAlarmListComparator(
            //        priorityCode, priorityOrder));
            ////警報確認一覧テーブルを更新
            //((ConfirmAlarmListCL) this.getParentDialog()).updSrcListTable();

            // 警報確認一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
            ConfirmAlarmListCacheReader reader = new ConfirmAlarmListCacheReader();
            // 警報キャッシュマネージャを取得
            AlarmCacheManager manager = AlarmCacheManager.getInstance();
            try {

                // 警報キャッシュの参照処理を実行
                List alarmInfoList = (List) manager.readCache(reader, null);

                // 警報情報リストより行グループリストを作成
                int alarmInfoListCount = alarmInfoList.size();

                // 警報確認一覧ビルリストクリア
                if (((ConfirmAlarmListCL) this.getParentDialog()).billList != null) {
                    ((ConfirmAlarmListCL) this.getParentDialog()).billList.clear();
                }

                for (int i = 0; i < alarmInfoListCount; i++) {
                    //ビルリストに追加する
                    ((ConfirmAlarmListCL) this.getParentDialog()).billList.add(alarmInfoList.get(i));
                }
                //警報確認一覧機能で使用するリストを生成
                List nowBillList = ((ConfirmAlarmListCL) this.getParentDialog()).billList;

                for (int i = 0; i < nowBillList.size(); i++) {

                    if ((((ConfirmAlarmListAlarmInfo) nowBillList.get(i))
                            .getBillId()).equals(currentDetailBillId)) {

                        //詳細表示中のビル設定
                        ((ConfirmAlarmListCL) this.getParentDialog())
                                .setCurrentBill(((ConfirmAlarmListAlarmInfo) nowBillList
                                        .get(i)));
                    }
                }
                //並べ替え処理を実行
                Collections.sort(nowBillList, new ConfirmAlarmListComparator(
                        priorityCode, priorityOrder));

                //警報確認一覧テーブルを更新
                ((ConfirmAlarmListCL) this.getParentDialog()).updSrcListTable();

            } catch (AlarmCacheException e) {

                // システム異常ログを出力
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(this.getParentDialog().getTitle());
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                logHelper.setMessageId(SYSTEM_ERROR_LOG);
                logHelper.setException(e);
                logHelper.writeLog();
                errorDialog = MonitoringDialog.createDialog(
                        this.getParentDialog(),
                        this.getParentDialog().getTitle(),
                        null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        "CZ00102");
            }
            //v3_1-23 更新終了
        }
        //v2_2-02 追加終了

        // デバック出力の場合
        if (MHH.isDebug()) {

            //v2_2-02 変更開始
            // 初期ロードフラグを判定
            //if (initLoadFlag) {
            if (initLoadFlag == 0) {

                MHH.debug("警報確認一覧機能：初期ロード表示を非同期で行う為のスレッド終了");
                //} else {
            } else if (initLoadFlag == 1) {

                MHH.debug("警報確認一覧機能：並べ替え処理を非同期で行う為のスレッド終了");
            } else {

                MHH.debug("警報確認一覧機能：詳細画面から処理を非同期で行う為のスレッド終了");
            }
            //v2_2-02 変更終了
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
 * $Log: ConfirmAlarmListTableUpdThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */