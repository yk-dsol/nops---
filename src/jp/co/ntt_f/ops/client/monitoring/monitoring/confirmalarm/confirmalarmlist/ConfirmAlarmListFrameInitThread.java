package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmlist;

import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.List;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractFrameInitThread;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.EventHistoryEntryThread;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorymanage.eventhistorymanage.MoniterinigEventHistoryBO;

/**
 * <p>[概 要] 監視画面管理へ監視イベントリスナ（監視イベントフック）を登録し
 *            登録に成功した場合に警報キャッシュへ初期読み込みを行うスレッドです。</p>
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
 * @author 2007/11/03 方 頴慧 v3_1-23 変更
 */
final class ConfirmAlarmListFrameInitThread extends AbstractFrameInitThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmListFrameInitThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 警報確認一覧機能で使用するイベント内容です。
     */
    private static final String EVENT_CONTENT = "警報確認一覧表示";

    /**
     * 警報確認一覧機能で使用するイベント履歴登録要求電文の電文 ID です。
     */
    private static final String REQUEST_MESSAGE_ID = "BA01001";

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
    //v3_1-23 変更行
    //private String[] priorityCode = {"警報状態", "警報種別", "ビルランク","警報日時"};
    private String[] priorityCode = {"ＳＭＪ", "警報状態", "警報種別", "ビルランク", "警報日時"};

    /**
     * 優先されるキーの昇順・降順条件です。
     */
    //v3_1-23 変更行
    //private boolean[] priorityOrder = {true, true, true,true};
    private boolean[] priorityOrder = {true, true, true, true, true};

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     */
    protected ConfirmAlarmListFrameInitThread(AbstractAsyncFrame parentFrame) {

        super(parentFrame);
    }
    //v2_2-02 追加開始
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentDialog
     */
    protected ConfirmAlarmListFrameInitThread(AbstractAsyncDialog parentDialog) {

        super(parentDialog);
    }
    //v2_2-02 追加終了

    /**
     * <p>[概 要] 監視イベント通知リスナの管理へ監視イベントリスナ（監視イベントフック）を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws Exception 何らかの例外が発生した場合
     */
    protected void registerMonitoringEventListener() throws Exception {
        //v2_2-02 変更開始
        // 警報確認一覧画面を監視画面管理情報に登録
        //Object[] param = {getParentFrame().getMonitoringEventHook(), null};
        Object[] param = {getParentDialog().getMonitoringEventHook(), null};
        //v2_2-02 変更終了
        MonitoringScreenManager.getInstance().putAlarmListener(ConfirmAlarmListCL.FUNCTION_ID, param);
    }

    //v2_2-02 追加開始
    /**
     * <p>[概 要] run() メソッドから最初に呼び出されます。preAction() の前の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initialize() {

    }
    //v2_2-02 追加終了


    /**
     * <p>[概 要] 画面初期処理を行います。
     *            preAction() の後の preTerminate() 前の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドでは非同期処理画面へ監視イベントの通知を中断しています。</p>
     */
    protected void action() {
        //v2_2-02 変更開始
        // 警報確認一覧機能で使用する行グループリスト
        //List rowGroupList = new ArrayList();
        //v2_2-02 変更終了
        // 警報確認一覧機能で使用する警報情報リスト
        List alarmInfoList = null;

        // 警報確認一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        ConfirmAlarmListCacheReader reader = new ConfirmAlarmListCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();

        try {

            // 警報キャッシュの参照処理を実行
            alarmInfoList = (List) manager.readCache(reader, null);

            // 警報情報リストより行グループリストを作成
            int alarmInfoListCount = alarmInfoList.size();
            for (int i = 0; i < alarmInfoListCount; i++) {
                //v2_2-02 変更開始
                //rowGroupList.add(new ConfirmAlarmListRowGroup((ConfirmAlarmListAlarmInfo) alarmInfoList.get(i)));
                ((ConfirmAlarmListCL) this.getParentDialog()).billList.add(alarmInfoList.get(i));
                //v2_2-02 変更終了
            }

            // 並べ替え処理を実行(デフォルトの並べ替え条件)
            //v2_2-02 変更開始
            //rowGroupList = ConfirmAlarmListSystemDefaultSorter.sortSystemdefault(rowGroupList);
            if (((ConfirmAlarmListCL) this.getParentDialog()).billList.size() > 0) {

                Collections.sort(((ConfirmAlarmListCL) this.getParentDialog()).billList, new ConfirmAlarmListComparator(priorityCode,
                        priorityOrder));
            }

            // 警報確認一覧テーブルを更新
            //((ConfirmAlarmListCL) this.getParentFrame()).updSrcListTable(rowGroupList);
           ((ConfirmAlarmListCL) this.getParentDialog()).updSrcListTable();

            //v2_2-02 変更終了
        } catch (AlarmCacheException e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            // CWK2-0087 FC2 修正開始
            //logHelper.setExecutorName(this.getParentFrame().getFunctionId());
            //v2_2-02 変更開始
            //logHelper.setExecutorName(this.getParentFrame().getTitle());
            logHelper.setExecutorName(this.getParentDialog().getTitle());
            //v2_2-02 変更終了
            // CWK2-0087 FC2 修正終了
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
            //v2_2-02 削除開始
            //} else {

            //// イベント履歴登録要求電文を生成
            //MoniterinigEventHistoryBO requestMessage = new MoniterinigEventHistoryBO();
            ////v2_2-02 変更開始
            //// 送信元機能名をセット
            ////requestMessage.setSenderFunctionName(this.getParentFrame().getTitle());
            //requestMessage.setSenderFunctionName(this.getParentDialog().getTitle());
            ////v2_2-02 変更終了
            //// 電文IDをセット
            //requestMessage.setMessageId(REQUEST_MESSAGE_ID);
            ////v2_2-02 変更開始
            //
            //// 送信元機能ID
            ////requestMessage.setSenderFunctionId(this.getParentFrame().getFunctionId());
            //requestMessage.setSenderFunctionId(this.getParentDialog().getFunctionId());
            //
            ////v2_2-02 変更終了
            //// 東西OPC識別CDをセット
            //requestMessage.setOpcSbtCd(Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn()));
            //// 項番ID
            //requestMessage.setItemNumId(MoniterinigEventHistoryBO.ITEMNUMID_SELECT);
            //// イベント内容
            //requestMessage.setEventNaiyo(EVENT_CONTENT);
            //
            //// イベント履歴を非同期で登録する為のスレッド開始
            //new EventHistoryEntryThread(requestMessage).start();
            //v2_2-02 削除終了
        }
    }
}

/*
 * $Log: ConfirmAlarmListFrameInitThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */