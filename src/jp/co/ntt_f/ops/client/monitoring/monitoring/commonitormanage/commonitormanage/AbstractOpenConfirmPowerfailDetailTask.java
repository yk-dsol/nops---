package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;


import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.monitoring.common.ErrorFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor.PowerfailMonitorCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor.PowerfailMonitorCP;


/**
 * <p>[概 要] ワーカースレッドで停電監視画面を起動させる処理の抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/17 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/17 金 鍾煥 初版
 */
abstract class AbstractOpenConfirmPowerfailDetailTask implements IEventTask {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractOpenConfirmPowerfailDetailTask.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能名です。
     */
    private static final String FUNCTION_NAME = "停電監視画面起動処理";

    /**
     * システムエラー時にダイアログに表示するエラーメッセージIDです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * ログ用のシステム異常の場合のメッセージIDです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    AbstractOpenConfirmPowerfailDetailTask() {
    }

    /**
     * <p>[概 要] 停電監視画面を起動します。</p>
     * <p>[詳 細] 停電監視画面に表示する警報が警報キャッシュに存在するか確認し、
     *            存在した場合、その警報を持つビルに対して画面を開きます。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void execute() {
        try {
            // 停電監視画面が起動されているか確認
            if (MonitoringScreenManager.getInstance()
                    .isValid(PowerfailMonitorCL.FUNCTION_ID)) {
                // 既に起動されいる場合、以降の処理は行う必要なし
                return;
            }

            // 表示対象の情報を格納した停電監視画面間パラメータを取得
            final PowerfailMonitorCP cp = getDispTargetPowerfailCP();
            if (cp == null) {
                // 表示対象の警報が存在しなければ、直ちに終了
                return;
            }

            // 処理の間に停電監視画面が起動されている可能性があるので起動前にもう一度確認
            if (MonitoringScreenManager.getInstance()
                    .isValid(PowerfailMonitorCL.FUNCTION_ID)) {
                return;
            }

            // 停電監視画面の表示はイベントディスパッチスレッドで行わないと
            // イベントディスパッチスレッドとこのワーカースレッドでデッドロックを
            // 起こす事があるので、SwingUtilities.invokeLaterで表示処理を実行する。
            // invokeLaterだと停電監視画面を起動する前に次の初期表示タスクが実行されてしまうことに
            // なるが、その場合はAbstractFrameInitThread.startで2度初期表示スレッドを
            // 実行できない様制御されているので処理の整合性は保てる。
            // invokeAndWaitだと、停電監視画面の画面を閉じた時の自動起動処理で
            // このクラスのexecuteが呼ばれ、イベントディスパッチスレッド内から
            // invokeAndWaitを呼び出すことになり、ErrorとなるのでinvokeLaterメソッドを使用する。
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    // 停電監視画面の唯一のインスタンス取得し、表示処理呼び出し
                    PowerfailMonitorCL.getInstance().show(cp);
                }
            });

        } catch (Exception ex) {
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(SYSTEM_ERROR_LOG);
            logHelper.setException(ex);
            logHelper.writeLog();

            // ダイアログ表示
            ErrorFrame.showFrame(FUNCTION_NAME, SYSTEM_ERROR_DIALOG);

            return;
        }

    }

    /**
     * <p>[概 要] 表示対象となる停電監視画面間パラメータを作成し返す処理を実装します。</p>
     * <p>[詳 細] 停電監視に表示させる対象となる警報を持つビル情報を
     *            停電監視画面間パラメータに格納し返す処理を実装します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電監視画面間パラメータ、表示対象の警報が存在しない場合はnull
     * @throws Exception 何らかの例外発生時
     */
    protected abstract PowerfailMonitorCP getDispTargetPowerfailCP() throws Exception;
}

/*
 * $Log: AbstractOpenConfirmPowerfailDetailTask.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */