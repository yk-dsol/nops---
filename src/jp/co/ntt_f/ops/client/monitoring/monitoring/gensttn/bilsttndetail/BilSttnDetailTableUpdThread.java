package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractMonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractMonitoringEventThread;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.BillMonitoringTargetFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ビル状況詳細テーブルの更新を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/23 CWK2-0087 FC2 対応。</p>
 * <p>[履 歴] 2006/12/28 v2_2-04 変更</p>
 * <p>[履 歴] 2007/01/18 CWK2-0031 S後 対応。</p>
 * <p>[履 歴] 2007/3/16  CW22-0193SI バグ修正</p>
 * <p>[履 歴] 2007/3/16  CW22-0154SI バグ修正</p>
 * <p>[履 歴] 2007/3/27  CW22-0244SI バグ修正</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 辻本 雅章
 * @author 2006/08/23 鈴木 加奈 CWK2-0087 FC2 メッセージ変更
 * @author 2006/12/28 田中 久夫　v2_2-04 変更
 * @author 2007/01/18 梶村 健太 CWK2-0031 S後 バグ修正
 * @author 2007/3/16 田中 久夫 CW22-0193SI バグ修正
 * @author 2007/3/23 田中 久夫 CW22-0154SI バグ修正
 * @author 2007/3/27 田中 久夫 CW22-0244SI バグ修正
 */
final class BilSttnDetailTableUpdThread extends AbstractMonitoringEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnDetailTableUpdThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(BilSttnDetailTableUpdThread.class);

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    // CWK2-0087 FC2 修正行
    //private static final String SYSTEM_ERROR_LOG = "CZ00102";
    private static final String SYSTEM_ERROR_LOG = "LZ00104";
    //  v2_2-04 削除開始
    //    /**
    //     * 指定されたビルで警報が発生していない場合に出力するメッセージＩＤです。
    //     */
    //    private static final String RESULT_ERROR_DIALOG = "CA00003";
    //  v2_2-04 削除終了
    //CW22-0193SI追加開始
        /**
         * 指定されたビルで警報が発生していない場合に出力するメッセージＩＤです。
         */
        private static final String RESULT_ERROR_DIALOG = "CA00003";
    //CW22-0193SI追加終了
    /**
     * 指定されたビルで警報が発生していない場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String RESULT_ERROR_LOG = "LA00024";
    //  v2_2-04 追加開始
    /**
     * オペレータ操作による画面更新処理で異常となった場合に出力するメッセージＩＤです。
     */
    private static final String RESULT_ERROR_DIALOG_OPERATION = "CA01019";
    /**
     * 監視管理機能による画面更新処理で異常となった場合に出力するメッセージＩＤです。
     */
    private static final String RESULT_ERROR_DIALOG_SYSTEM = "CA01020";
    /**
     * 表示するビルがなくなり画面を閉じる場合に出力するメッセージＩＤです。
     */
    private static final String RESULT_ERROR_DIALOG_CLOSE = "CA01021";

    /**
     * 呼び出し元機能コード（オペレータ操作による更新要求）
     */
    private static final int CALL_FUNCTION_OPERATION = 1;

    /**
     * 呼び出し元機能コード（監視管理機能からの更新要求）
     */
    private static final int CALL_FUNCTION_SYSTEM = 0;


    //  v2_2-04 追加終了
    /**
     * 優先されるキーのコードです。
     */
    private String[] priorityCode;

    /**
     * 優先されるキーの昇順・降順条件です。
     */
    private boolean[] priorityOrder;

    //v2_2-04 削除開始
    ///**
    // * 初期ロードフラグです。
    // */
    //private boolean initLoadFlag;
    //v2_2-04 削除終了

    //v2_2-04 追加開始
    /**
     * 画面へ表示するビルのビルCDです。
     */
    String  billCd;

    /**
     * 処理区分(0:ソート処理のみ、1:警報キャッシュからの取得による画面描画)です。
     */
    boolean needReloadCache;

    /**
     * 呼び出し元機能コード（0:監視管理機能からの更新要求、1:オペレータ操作による更新要求）
     */
    int callFunctionCd;

    /**
     * 繰り返し処理要否です。
     */
    boolean repeatMode;

    //v2_2-04 追加終了

    /**
     * エラーダイアログです。
     */
    private MonitoringDialog errorDialog;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-04 変更</p>
     * @param parentFrame 親フレーム
     * @param priorityCode     優先されるキーのコード
     * @param priorityOrder    優先されるキーの昇順・降順条件
     * @param billCd           画面へ表示するビルのビルCD(nullの場合、ビルコンボから取得する。ソートの時もnull)
     * @param needReloadCache  処理区分(0:ソート処理のみ、1:警報キャッシュからの取得による画面描画)
     * @param callFunctionCd   呼び出し元機能コード（0:監視管理機能からの更新要求、1:オペレータ操作による更新要求）
     * @param repeatMode       繰り返し処理要否(0：繰り返しなし（エラー時はダイアログ）、1:繰り返しあり(エラー時は次のビルを処理))
     */
    //v2_2-04変更開始
    //protected BilSttnDetailTableUpdThread(AbstractAsyncFrame parentFrame,
    //                                            String[] priorityCode,
    //                                            boolean[] priorityOrder,
    //                                            boolean initLoadFlag) {
    protected BilSttnDetailTableUpdThread(AbstractAsyncFrame parentFrame,
                                                        String[] priorityCode,
                                                        boolean[] priorityOrder,
                                                        String  billCd,
                                                        boolean needReloadCache,
                                                        int callFunctionCd,
                                                        boolean repeatMode) {
        super(parentFrame, true);
        this.setName(BilSttnDetailTableUpdThread.class.getName());

        this.priorityCode = priorityCode;
        this.priorityOrder = priorityOrder;
        //v2_2-04変更開始
        // 初期表示フラグを設定
        //this.initLoadFlag = initLoadFlag;
        this.billCd = billCd;
        this.needReloadCache = needReloadCache;
        this.callFunctionCd = callFunctionCd;
        this.repeatMode = repeatMode;
        //v2_2-04変更終了

    }
    /**
     * <p>[概 要] run() メソッドから最初に呼び出されます。preAction() の前の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 呼び元により画面を非活性化するか、又は処理中ダイアログを出力するか異なる為オーバーライドしています。</p>
     * <P>[履 歴] CWK2-0031 S後 バグ修正により追加</p>
     * <p>[履 歴] v2_2-04 変更</p>
     */
    protected void initialize() {

        //v2_2-04変更開始
        // 初期ロードフラグを判定
        //if (initLoadFlag) {
        if (this.callFunctionCd == CALL_FUNCTION_SYSTEM) {
        //v2_2-04変更終了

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
     * <p>[概 要] 画面初期処理を行います。
     *            preAction() の後の preTerminate() 前の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドでは非同期処理画面へ監視イベントの通知を中断しています。</p>
     * <p>[履 歴] v2_2-04 削除</p>
     */
//    protected void action() {
//        // デバック出力の場合
//        if (MHH.isDebug()) {
//            // 初期ロードフラグを判定
//            if (initLoadFlag) {
//                MHH.debug("ビル状況詳細機能：初期情報表示を非同期で行う為のスレッド開始");
//            } else {
//                MHH.debug("ビル状況詳細機能：並べ替え処理を非同期で行う為のスレッド開始");
//            }
//        }
//
//        if (this.initLoadFlag) {
//
//            // ビル状況詳細機能で使用する行グループリストを生成
//            List rowGroupList = new ArrayList();
//            // ビル状況詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
//            BilSttnDetailCacheInitReader reader = new BilSttnDetailCacheInitReader();
//            // 警報キャッシュマネージャを取得
//            AlarmCacheManager manager = AlarmCacheManager.getInstance();
//
//            List bilInfoList = null;
//            try {
//                // 警報キャッシュからビルIDに該当するビル情報及び、警報情報を取得する
//                bilInfoList = (List) manager.readCache(reader, ((BilSttnDetailCL) this.parentFrame).getBillId());
//
//                // 画面表示処理を呼び出す
//                if (bilInfoList != null && bilInfoList.size() > 0) {
//
//                    // 行グループを格納するリストを初期化する
//                    BilSttnDetailBillInfo rBilInfo =
//                            (BilSttnDetailBillInfo) bilInfoList.get(0);
//
//                    // 画面上部ビル情報に値を設定
//                    ((BilSttnDetailCL) this.parentFrame).setBuilInfo(rBilInfo);
//
//                    // 警報情報の取得
//                    List alarmInfoList = rBilInfo.getAlarmInfoList();
//
//                    // 警報情報の件数を取得
//                    int alarmSize = alarmInfoList != null ? alarmInfoList.size() : 0;
//                    // 警報数分ループを行い、行グループを生成する
//                    for (int i = 0; i < alarmSize; i++) {
//                        // ビル状況詳細画面行グループを作成しながら、リストに格納
//                        rowGroupList.add(
//                                new BilSttnDetailRowGroup(
//                                        (BilSttnDetailCL) this.parentFrame,
//                                        (BilSttnDetailAlarmInfo) alarmInfoList.get(i)));
//                    }
//
//                    // 並べ替え条件が変更されていない場合
//                    if (priorityCode[0] == BilSttnDetailCL.LIST_ITEM_VALUE[0][1]
//                        && priorityCode[1] == BilSttnDetailCL.LIST_ITEM_VALUE[0][1]
//                        && priorityCode[2] == BilSttnDetailCL.LIST_ITEM_VALUE[0][1]
//                        && priorityCode[3] == BilSttnDetailCL.LIST_ITEM_VALUE[0][1]) {
//
//                        // 並べ替え処理を実行(デフォルトの並べ替え条件)
//                        rowGroupList = BilSttnDetailSystemDefaultSorter.sortSystemdefault(rowGroupList);
//                    } else {
//                        // 並べ替え処理を実行
//                        Collections.sort(rowGroupList, new BilSttnDetailComparator(priorityCode, priorityOrder));
//                    }
//                    // 行グループリストのセルの非表示
//                    BilSttnDetailCellOnOff.setCellOnOff(rowGroupList);
//                    // ビル状況詳細テーブルを更新
//                    ((BilSttnDetailCL) this.getParentFrame()).initLoadTable(rowGroupList);
//                } else {
//                    // 対象のビルが警報キャッシュ存在しない場合、ダイアログを出力
//
//                    // エラーログ出力処理
//                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
//                    logHelper.setExecutorName(getParentFrame().getFunctionId());
//                    logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
//                    logHelper.setMessageId(RESULT_ERROR_LOG);
//                    logHelper.writeLog();
//
//                    // ダイアログを生成
//                    errorDialog = MonitoringDialog.createDialog(getParentFrame(),
//                                                           getParentFrame().getTitle(),
//                                                           null,
//                                                           DialogConstants.BUTTON_KIND_OK,
//                                                           DialogConstants.MESSAGE_KIND_ERROR,
//                                                           RESULT_ERROR_DIALOG);
//                }
//            } catch (AlarmCacheException e) {
//
//                // システム異常ログを出力
//                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
//                logHelper.setExecutorName(this.getParentFrame().getTitle());
//                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
//                logHelper.setMessageId(SYSTEM_ERROR_LOG);
//                logHelper.setException(e);
//                logHelper.writeLog();
//
//                // エラーダイアログを生成
//                errorDialog = MonitoringDialog.createDialog(
//                        this.getParentFrame(),
//                        this.getParentFrame().getTitle(),
//                        null,
//                        DialogConstants.BUTTON_KIND_OK,
//                        DialogConstants.MESSAGE_KIND_ERROR,
//                        "CZ00102");
//            }
//        } else {
//            // ビル状況詳細機能の表示されているテーブルよりスナップショットを取得
//            BilSttnDetailCL frame = (BilSttnDetailCL) super.parentFrame;
//            List rowGroupList = frame.getVisibleTable().getSnapShotGroupRowList();
//            // 並べ替え処理を実行
//            Collections.sort(rowGroupList, new BilSttnDetailComparator(priorityCode, priorityOrder));
//            // 行グループリストのセルの非表示
//            BilSttnDetailCellOnOff.setCellOnOff(rowGroupList);
//            // ビル状況詳細テーブルを更新
//            ((BilSttnDetailCL) this.getParentFrame()).sortTable(rowGroupList);
//
//        }
//
//        // デバック出力の場合
//        if (MHH.isDebug()) {
//            // 初期ロードフラグを判定
//            if (initLoadFlag) {
//                MHH.debug("ビル状況詳細機能：初期ロード表示を非同期で行う為のスレッド終了");
//            } else {
//                MHH.debug("ビル状況詳細機能：並べ替え処理を非同期で行う為のスレッド終了");
//            }
//        }
//    }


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
     * <p>[履 歴] v2_2-04 追加</p>
     * <p>[履 歴] CW22-0193SI バグ修正</p>
     * <p>[履 歴] CW22-0244SI バグ修正</p>
     */
    protected void action() {

        //エラーダイアログ表示中は処理を終了
        if (((BilSttnDetailCL) this.parentFrame).isErrorDialogFlg()) {
            return;
        }
        // デバック出力の場合
        if (MHH.isDebug()) {
            // 初期ロードフラグを判定
            if (needReloadCache) {
                MHH.debug("ビル状況詳細機能：初期情報表示を非同期で行う為のスレッド開始(UpdThread)");
            } else {
                MHH.debug("ビル状況詳細機能：並べ替え処理を非同期で行う為のスレッド開始(UpdThread)");
            }
        }

        if (this.needReloadCache) {
            // 警報キャッシュの情報により画面描画する場合
            try {
                if (this.repeatMode) {
                    // ビルコンボボックスのリストを読み出して、エラー発生時は次のビルの処理を順次行う。
                    displayNextBillInList();
                } else {
                    // 警報キャッシュの取得でエラーとなったら、エラーダイアログを表示する。
                    if (!displayOneBillInList(billCd)) {
                        //対象のビルが警報キャッシュ存在しない場合、ダイアログを出力

                        // デバック出力の場合
                        if (MHH.isDebug()) {
                                MHH.debug("ビル状況詳細機能：選択されたビル情報の警報キャッシュへの情報取得エラー！！");
                        }
                        // エラーログ出力処理
                        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                        logHelper.setExecutorName(getParentFrame().getFunctionId());
                        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                        logHelper.setMessageId(RESULT_ERROR_LOG);
                        logHelper.writeLog();

                        ((BilSttnDetailCL)this.parentFrame).setFrameEndFlag(false);
                        //CW22-0193SI 修正開始
                        //BaseComboBox wkBilNameCmbBx = ((BilSttnDetailCL)this.parentFrame).getBilNameCmbBx();
                        //String wkMessage =
                        //    ((BilSttnDetailBillComboBoxInfo)wkBilNameCmbBx.getSelectedItem()).getBillComBoxNmNoRk();
                        int matchedIndex = ((BilSttnDetailCL)this.parentFrame).isContainInList(billCd);
                        //表示履歴リストにあるかどうかを判断
                        if (matchedIndex >= 0) {
                            //表示履歴リストにある場合
                            BaseComboBox wkBilNameCmbBx = ((BilSttnDetailCL)this.parentFrame).getBilNameCmbBx();
                            //表示履歴リストと一致したビルアイテムのビル名称をセット
                            String wkMessage =
                                ((BilSttnDetailBillComboBoxInfo)wkBilNameCmbBx.getItemAt(matchedIndex)).getBillComBoxNmNoRk();                            
                        //CW22-0193SI 修正終了
                            if (callFunctionCd == CALL_FUNCTION_SYSTEM) {
                                // デバック出力の場合
                                if (MHH.isDebug()) {
                                    MHH.debug("ビル状況詳細機能：監視管理機能からの更新要求エラー時のダイアログ作成");
                                }

                                //表示履歴リストに１件しかない場合
                                if (wkBilNameCmbBx.getItemCount() == 1) {

                                    ((BilSttnDetailCL)this.parentFrame).setFrameEndFlag(true);
                                    // ダイアログを生成
                                    errorDialog = MonitoringDialog.createDialog(getParentFrame(),
                                                                           BilSttnDetailCL.FUNCTION_NAME,
                                                                           null,
                                                                           DialogConstants.BUTTON_KIND_OK,
                                                                           DialogConstants.MESSAGE_KIND_INFORMATION,
                                                                           RESULT_ERROR_DIALOG_CLOSE);
                                } else {
                                    // ダイアログを生成
                                    errorDialog = MonitoringDialog.createDialog(getParentFrame(),
                                            BilSttnDetailCL.FUNCTION_NAME,
                                            null,
                                            DialogConstants.BUTTON_KIND_OK,
                                            //CW22-0244SI修正開始
                                            //DialogConstants.MESSAGE_KIND_ERROR,
                                            DialogConstants.MESSAGE_KIND_INFORMATION,
                                            //CW22-0244SI修正終了
                                            RESULT_ERROR_DIALOG_SYSTEM,
                                            new String[] {wkMessage});
                                }
                            } else {
                                // デバック出力の場合
                                if (MHH.isDebug()) {
                                    MHH.debug("ビル状況詳細機能：オペレータ操作の更新要求エラー時のダイアログ作成");
                                }
                                //ダイアログを生成
                                errorDialog = MonitoringDialog.createDialog(getParentFrame(),
                                        BilSttnDetailCL.FUNCTION_NAME,
                                        null,
                                        DialogConstants.BUTTON_KIND_OK,
                                        //CW22-0244SI修正開始
                                        //DialogConstants.MESSAGE_KIND_ERROR,
                                        DialogConstants.MESSAGE_KIND_INFORMATION,
                                        //CW22-0244SI修正終了
                                        RESULT_ERROR_DIALOG_OPERATION,
                                        new String[] {wkMessage});
                            }
                        } else { //CW22-0193SI追加開始
                            //表示履歴リストにない場合
                            // デバック出力
                            if (MHH.isDebug()) {
                                MHH.debug("ビル状況詳細機能：表示履歴リストになくかつ警報キャッシュにない場合のダイアログ作成");
                            }
                            // ダイアログを生成
                            errorDialog = MonitoringDialog.createDialog(getParentFrame(),
                                    BilSttnDetailCL.FUNCTION_NAME,
                                    null,
                                    DialogConstants.BUTTON_KIND_OK,
                                    //CW22-0244SI修正開始
                                    //DialogConstants.MESSAGE_KIND_ERROR,
                                    DialogConstants.MESSAGE_KIND_WARNING,
                                    //CW22-0244SI修正終了
                                    RESULT_ERROR_DIALOG);
                        } //CW22-0193SI追加終了

                        //エラーダイアログフラグをセット
                        ((BilSttnDetailCL) this.parentFrame).setErrorDialogFlg(true);
                    }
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
                        BilSttnDetailCL.FUNCTION_NAME,
                        null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        "CZ00102");
                //エラーダイアログフラグをセット
                ((BilSttnDetailCL) this.parentFrame).setErrorDialogFlg(true);
            }
        } else {
            // ソートのみ実施する場合

            // ビル状況詳細機能の表示されているテーブルよりスナップショットを取得
            BilSttnDetailCL frame = (BilSttnDetailCL) super.parentFrame;
            List rowGroupList = frame.getVisibleTable().getSnapShotGroupRowList();
            // 並べ替え処理を実行
            Collections.sort(rowGroupList, new BilSttnDetailComparator(priorityCode, priorityOrder));
            // 行グループリストのセルの非表示
            BilSttnDetailCellOnOff.setCellOnOff(rowGroupList);
            // ビル状況詳細テーブルを更新
            ((BilSttnDetailCL) this.getParentFrame()).sortTable(rowGroupList);
        }
        // デバック出力の場合
        if (MHH.isDebug()) {
            // 初期ロードフラグを判定
            if (needReloadCache) {
                MHH.debug("ビル状況詳細機能：初期情報表示を非同期で行う為のスレッド終了(UpdThread)");
            } else {
                MHH.debug("ビル状況詳細機能：並べ替え処理を非同期で行う為のスレッド終了(UpdThread)");
            }
        }
    }

    /**
     * <p>[概 要] action() の後の terminate() 前の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 呼び元により画面を活性化するか、又は処理中ダイアログを消去するか異なる為オーバーライドしています。</p>
     * <P>[履 歴] CWK2-0031 S後 バグ修正により追加</p>
     * <p>[履 歴] v2_2-04 変更</p>
     */
    protected void preTerminate() {
        //v2_2-04変更開始
        // 初期ロードフラグを判定
        //if (initLoadFlag) {
        if (this.callFunctionCd == CALL_FUNCTION_SYSTEM) {
        //v2_2-04変更終了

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
        //v2_2-04 追加開始
        //処理中ダイアログ表示中フラグを解除
        ((BilSttnDetailCL) this.parentFrame).setRunningDialogFlg(false);
        //v2_2-04 追加終了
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


    /**
     * <p>[概 要] run() メソッドが実行され initialize() ～ preTerminate() の間に
     *            表示するダイアログを作成しそのダイアログを返します。</p>
     * <p>[詳 細] 処理中ダイアログをオーバーライドします。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-04追加</p>
     * @return ダイアログ または null
     */
    protected AbstractMonitoringDialog createRunningDialog() {

        return MonitoringDialog.createDialog(parentFrame,
                BilSttnDetailCL.FUNCTION_NAME, null,
                DialogConstants.BUTTON_KIND_NOTHING,
                DialogConstants.MESSAGE_KIND_PROCESS, "CZ00107");
    }

    /**
     * <p>[概 要] ビルコンボボックスのリストを読み出して、エラー発生時は次のビルの処理を順次行う。 </p>
     * <p>[詳 細] 特にありません。 </p>
     * <p>[備 考] このメソッドでは非同期処理画面へ監視イベントの通知を中断しています。</p>
     * <p>[履 歴] v2_2-04 追加</p>
     * <p>[履 歴] 2007/3/16 CW22-0193SI対応により修正</p>
     * <p>[履 歴] 2007/3/27 CW22-0244SI対応により修正</p>
     * @throws AlarmCacheException 警報キャッシュを読み込めなかった場合に発生する例外
     */
    private void displayNextBillInList() throws AlarmCacheException {
        // デバック出力の場合
        if (MHH.isDebug()) {
            // 繰り返し処理フラグを判定
            if (this.repeatMode) {
                MHH.debug("ビル状況詳細機能：エラー発生時に次のビルの順次表示処理開始");
            }
        }
        boolean nextBillResult = false;


        BaseComboBox bilNameCmbBx = ((BilSttnDetailCL) this.parentFrame).getBilNameCmbBx();

        //次のビルを表示する前にまずビルコンボボックスから選択エラーとなったビルを削除
        //CW22-0193SI 修正開始
        //bilNameCmbBx.removeItem(bilNameCmbBx.getSelectedItem());
        int matchedIndex = ((BilSttnDetailCL) this.parentFrame)
                            .isContainInList(((BilSttnDetailCL) this.parentFrame).getBillId());
        if (matchedIndex >= 0) {
            bilNameCmbBx.removeItemAt(matchedIndex);
        }
        //CW22-0193SI 修正終了
        int itemCount = bilNameCmbBx.getItemCount();

        for (int i = 0; i < itemCount; i++) {
            //ビルコンボボックスのリスト先頭のビルを表示する
            //CW22-0193SI 修正開始
            //boolean result =
            //displayOneBillInList(((BilSttnDetailBillComboBoxInfo)bilNameCmbBx.getItemAt(0)).getBillId());
            //表示履歴リストの先頭ビルアイテムを表示対象ビルにセット
            String selectedItemBillId = ((BilSttnDetailBillComboBoxInfo)bilNameCmbBx.getItemAt(0)).getBillId();
            ((BilSttnDetailCL)this.parentFrame).setBillId(selectedItemBillId);
            //表示対象ビルの描画処理を行う
            boolean result = displayOneBillInList(selectedItemBillId);
            //CW22-0193SI 修正終了
            if (result) {
                nextBillResult = true;
                break;
            } else {
                //ビルコンボボックスからエラーとなったビルを削除
                bilNameCmbBx.removeItemAt(0);
            }
        }
        if (!nextBillResult) {
            // デバック出力の場合
            if (MHH.isDebug()) {
                    MHH.debug("ビル状況詳細機能：全表示リストの警報キャッシュへの情報取得エラー！！");
            }
            //ビル詳細画面を閉じる旨のエラーダイアログを作成
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(getParentFrame().getFunctionId());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(RESULT_ERROR_LOG);
            logHelper.writeLog();

            ((BilSttnDetailCL)this.parentFrame).setFrameEndFlag(true);
            // ダイアログを生成
            errorDialog = MonitoringDialog.createDialog(getParentFrame(),
                                                   BilSttnDetailCL.FUNCTION_NAME,
                                                   null,
                                                   DialogConstants.BUTTON_KIND_OK,
                                                   //CW22-0244SI修正開始
                                                   //DialogConstants.MESSAGE_KIND_ERROR,
                                                   DialogConstants.MESSAGE_KIND_INFORMATION,
                                                   //CW22-0244SI修正終了
                                                   RESULT_ERROR_DIALOG_CLOSE);
            //エラーダイアログフラグをセット
            ((BilSttnDetailCL) this.parentFrame).setErrorDialogFlg(true);
        }
        // デバック出力の場合
        if (MHH.isDebug()) {
            // 繰り返し処理フラグを判定
            if (this.repeatMode) {
                MHH.debug("ビル状況詳細機能：エラー発生時は次のビルの順次表示処理終了");
            }
        }
    }
  /**
   * <p>[概 要] 警報キャッシュの情報により画面描画を行う。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] このメソッドでは非同期処理画面へ監視イベントの通知を中断しています。</p>
   * <p>[履 歴] v2_2-04 追加</p>
   * <p>[履 歴] CW22-0154SI 対応により修正</p>
   * @param wkBillCd 画面描画表示対象ビルコード
   * @return 表示対象ビルが警報キャッシュ上に存在するかどうか
   * @throws AlarmCacheException 警報キャッシュを読み込めなかった場合に発生する例外
   */

    private boolean displayOneBillInList(String wkBillCd) throws AlarmCacheException {

                    // ビル状況詳細機能で使用する行グループリストを生成
                    List rowGroupList = new ArrayList();
                    // ビル状況詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
                    BilSttnDetailCacheInitReader reader = new BilSttnDetailCacheInitReader();
                    // 警報キャッシュマネージャを取得
                    AlarmCacheManager manager = AlarmCacheManager.getInstance();
                    List bilInfoList = null;

                    // 警報キャッシュからビルIDに該当するビル情報及び、警報情報を取得する
                        bilInfoList = (List) manager.readCache(reader, wkBillCd);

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
                            BilSttnDetailBillInfo rBilInfo =
                                    (BilSttnDetailBillInfo) bilInfoList.get(0);

                            // 画面上部ビル情報に値を設定
                            ((BilSttnDetailCL) this.parentFrame).setBuilInfo(rBilInfo);

                            // 警報情報の取得
                            List alarmInfoList = rBilInfo.getAlarmInfoList();

                            // 警報情報の件数を取得
                            int alarmSize = alarmInfoList != null ? alarmInfoList.size() : 0;
                            // 警報数分ループを行い、行グループを生成する
                            for (int i = 0; i < alarmSize; i++) {
                                // ビル状況詳細画面行グループを作成しながら、リストに格納
                                rowGroupList.add(
                                        new BilSttnDetailRowGroup(
                                                (BilSttnDetailCL) this.parentFrame,
                                                (BilSttnDetailAlarmInfo) alarmInfoList.get(i)));
                            }

                            // 並べ替え条件が変更されていない場合
                            if (priorityCode[0] == BilSttnDetailCL.LIST_ITEM_VALUE[0][1]
                                && priorityCode[1] == BilSttnDetailCL.LIST_ITEM_VALUE[0][1]
                                && priorityCode[2] == BilSttnDetailCL.LIST_ITEM_VALUE[0][1]
                                && priorityCode[3] == BilSttnDetailCL.LIST_ITEM_VALUE[0][1]) {

                                // 並べ替え処理を実行(デフォルトの並べ替え条件)
                                rowGroupList = BilSttnDetailSystemDefaultSorter.sortSystemdefault(rowGroupList);
                            } else {
                                // 並べ替え処理を実行
                                Collections.sort(rowGroupList,
                                        new BilSttnDetailComparator(priorityCode, priorityOrder));
                            }
                            // 行グループリストのセルの非表示
                            BilSttnDetailCellOnOff.setCellOnOff(rowGroupList);
                            // ビル状況詳細テーブルを更新
                            ((BilSttnDetailCL) this.getParentFrame()).initLoadTable(rowGroupList);
                            return true;
                        } else {
                           return false;
                        }

  }
}
/*
 * $Log: BilSttnDetailTableUpdThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */