package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail;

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
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.BillMonitoringTargetFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 登録に成功した場合に警報キャッシュへ初期読み込みを行うスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/09 CWK2-0046 PT2 対応。
 *            2006/08/23 CWK2-0087 FC2 対応。
 *          　2006/12/28 v2_2-04 変更
 *            2007/3/16  CW22-0154SI バグ修正
 *            2007/3/27  CW22-0244SI バグ修正</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 辻本 雅章
 * @author 2006/06/09 原口 雅則 CWK2-0046 PT2 対応
 * @author 2006/08/23 鈴木 加奈 CWK2-0087 FC2 対応
 * @author 2006/12/28 田中 久夫　v2_2-04 変更
 * @author 2007/3/23 田中 久夫 CW22-0154SI バグ修正
 */
final class BilSttnDetailFrameInitThread extends AbstractFrameInitThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnDetailFrameInitThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(BilSttnDetailFrameInitThread.class);

    /**
     * システムエラーの場合に場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    // CWK2-0087 FC2 修正行
    //private static final String SYSTEM_ERROR_LOG = "CZ00102";
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * 指定されたビルで警報が発生していない場合に出力するメッセージＩＤです。
     */
    // CWK2-0046 PT2 修正開始
    //private static final String RESULT_ERROR_DIALOG = "CZ00014";
    private static final String RESULT_ERROR_DIALOG = "CA00003";
    // CWK2-0046 PT2 修正終了

    /**
     * 指定されたビルで警報が発生していない場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String RESULT_ERROR_LOG = "LA00024";

    /**
     * 優先されるキーのコードです。
     */
    private String[] priorityCode = new String[]{"00", "00", "00", "00"};

    /**
     * 優先されるキーの昇順・降順条件です。
     */
    private boolean[] priorityOrder = new boolean[]{true, true, true, true};

    /**
     * エラーダイアログです。
     */
    private MonitoringDialog errorDialog;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kParentFrame 親フレーム
     */
    protected BilSttnDetailFrameInitThread(AbstractAsyncFrame kParentFrame) {
        super(kParentFrame);
        this.setName(BilSttnDetailFrameInitThread.class.getName());
    }

    /**
     * <p>[概 要] 監視イベント通知リスナの管理へ監視イベントリスナ（監視イベントフック）を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws Exception 何らかの例外が発生した場合
     */
    protected void registerMonitoringEventListener() throws Exception {

        // 監視画面管理のインスタンスを取得
        MonitoringScreenManager manager = MonitoringScreenManager.getInstance();

        // ビル状況詳細画面を監視画面管理情報に登録
        Object[] listenerObj = {getParentFrame().getMonitoringEventHook(), null};
        manager.putAlarmListener(BilSttnDetailCL.FUNCTION_ID, listenerObj);
    }

    /**
     * <p>[概 要] initialize() の後の action() 前の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドでは suspendEventDispatch が true の場合は
     *            非同期処理画面へ監視イベントの通知を中断しています。</p>
     * <p>[履 歴] v2_2-04 追加</p>
     */

    protected void preAction() {

        //処理中ダイアログ表示中フラグをセット
        ((BilSttnDetailCL) this.parentFrame).setRunningDialogFlg(true);

    }

    /**
     * <p>[概 要] 画面初期処理を行います。
     *            preAction() の後の preTerminate() 前の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドでは非同期処理画面へ監視イベントの通知を中断しています。</p>
     * <p>[履 歴] v2_2-04 変更</p>
     * <p>[履 歴] CW22-0154SI 対応により修正</p>
     */
    protected void action() {
        //v2_2-04 追加開始
        //エラーダイアログ表示中は処理を終了
        if (((BilSttnDetailCL) this.parentFrame).isErrorDialogFlg()) {
            return;
        }
        //v2_2-04 追加終了
        // デバック出力の場合
        if (MHH.isDebug()) {
            MHH.debug("ビル状況詳細機能：初期情報表示を非同期で行う為のスレッド開始(InitThread) ビルＩＤ："
                        + ((BilSttnDetailCL) this.parentFrame).getBillId());
        }

        // ビル状況詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BilSttnDetailCacheInitReader reader = new BilSttnDetailCacheInitReader();

        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();

        try {

            // 警報キャッシュからビルIDに該当するビル情報及び、警報情報を取得する
            List bilInfoList = (List) manager.readCache(reader, ((BilSttnDetailCL) this.parentFrame).getBillId());
            //CW22-0154SI修正開始
            // 画面表示処理を呼び出す
            //if (bilInfoList != null && bilInfoList.size() > 0
            //        && ((BilSttnDetailBillInfo) bilInfoList.get(0)).getBillNm() != null){
            //ビル情報が存在しかつ
            //ビル名称がNULLではなくかつ
            //表示対象ビルは監視エリアないである場合のみ画面更新処理を行う
            if (bilInfoList != null && bilInfoList.size() > 0
                        && ((BilSttnDetailBillInfo) bilInfoList.get(0)).getBillNm() != null
                        && ((BilSttnDetailBillInfo) bilInfoList.get(0)).getBillMonitoringTargetFlg()
                        != BillMonitoringTargetFlgConstants.OFF) {
            //CW22-0154SI修正終了

                // 行グループを格納するリストを初期化する
                List rowGroupList = new ArrayList();

                BilSttnDetailBillInfo rBilInfo =
                        (BilSttnDetailBillInfo) bilInfoList.get(0);

                // 画面上部ビル情報に値を設定
                ((BilSttnDetailCL) this.parentFrame).setBuilInfo(rBilInfo);

                // 警報情報の取得
                List alarmInfoList = rBilInfo.getAlarmInfoList();

                // 警報情報の件数を取得
                int alarmSize = 0;
                if (alarmInfoList != null) {
                    alarmSize = alarmInfoList.size();
                }

                // 警報数分ループを行い、行グループを生成する
                for (int i = 0; i < alarmSize; i++) {
                    // ビル状況詳細画面行グループを作成しながら、リストに格納
                    rowGroupList.add(
                            new BilSttnDetailRowGroup(
                                    (BilSttnDetailCL) this.parentFrame,
                                    (BilSttnDetailAlarmInfo) alarmInfoList.get(i)));
                }

                // OPCデフォルトソート判定処理
                if (OpcDefaultSort.getInstance().getAttribute(OpcDefaultSort.GYOUMU_ID_BILSTTN)) {
                    // 条件取得
                    priorityCode  = OpcSortParameters.getInstance().getKey();
                    priorityOrder = OpcSortParameters.getInstance().getOrder();
                    //  並べ替え処理を実行(OPCデフォルトソートの並べ替え条件)
                    Collections.sort(rowGroupList, new BilSttnDetailComparator(priorityCode, priorityOrder));
                } else {

                    // 並べ替え処理を実行(システムデフォルトソートの並べ替え条件)
                    rowGroupList = BilSttnDetailSystemDefaultSorter.sortSystemdefault(rowGroupList);
                }

                // セルの表示、非表示設定
                BilSttnDetailCellOnOff.setCellOnOff(rowGroupList);

                // ビル状況詳細テーブルを更新
                ((BilSttnDetailCL) this.getParentFrame()).initDispTable(rowGroupList,
                        priorityCode,
                        priorityOrder);
                // 表示データが無い場合、各ボタンを非活性
                ((BilSttnDetailCL) this.getParentFrame()).doEnabledButton();

            } else {
                // 対象のビルが警報キャッシュ存在しない場合、ダイアログを出力

                // エラーログ出力処理
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(getParentFrame().getFunctionId());
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                logHelper.setMessageId(RESULT_ERROR_LOG);
                logHelper.writeLog();

                // ダイアログを生成
                errorDialog = MonitoringDialog.createDialog(getParentFrame(),
                                                       getParentFrame().getTitle(),
                                                       null,
                                                       DialogConstants.BUTTON_KIND_OK,
                                                       //CW22-0244SI修正開始
                                                       //DialogConstants.MESSAGE_KIND_ERROR,
                                                       DialogConstants.MESSAGE_KIND_WARNING,
                                                       //CW22-0244SI修正終了
                                                       RESULT_ERROR_DIALOG);
                //v2_2-04 追加開始
                //エラーダイアログフラグをセット
                ((BilSttnDetailCL) this.parentFrame).setErrorDialogFlg(true);
                //v2_2-04 追加終了
            }

        } catch (AlarmCacheException e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(this.getParentFrame().getTitle());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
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
                    SYSTEM_ERROR_DIALOG);
        }

        // デバック出力の場合
        if (MHH.isDebug()) {
            MHH.debug("ビル状況詳細機能：初期情報表示を非同期で行う為のスレッド終了(InitThread)");
        }
    }

    /**
     * <p>[概 要] action() の後の terminate() 前の処理です。</p>
     * <p>[詳 細] runningDialog が null で無い場合は runningDialog のダイアログを破棄します。</p>
     * <p>[備 考] このメソッドでは suspendEventDispatch が true の場合は
     *            非同期処理画面へ監視イベントの通知を中断しています。</p>
     * <p>[履 歴] v2_2-04追加</p>
     */
    protected void preTerminate() {

        super.preTerminate();
        //処理中ダイアログ表示中フラグを解除
        ((BilSttnDetailCL) this.parentFrame).setRunningDialogFlg(false);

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
 * $Log: BilSttnDetailFrameInitThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
