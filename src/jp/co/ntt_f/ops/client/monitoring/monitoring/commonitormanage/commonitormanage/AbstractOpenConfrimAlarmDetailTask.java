package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;


import java.util.List;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.monitoring.common.ErrorFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailBillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailCacheReader;


/**
 * <p>[概 要] ワーカースレッドで警報確認詳細画面を起動させる処理の抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/24 CWK2-0087 FC2 対応。
 *            2007/02/06 v2_2-18 変更。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/08/24 鈴木 加奈 CWK2-0087 FC2 メッセージ変更
 * @author 2007/02/06 李 可 v2_2-18 変更
 */
abstract class AbstractOpenConfrimAlarmDetailTask implements IEventTask {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractOpenConfrimAlarmDetailTask.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能名です。
     */
    private static final String FUNCTION_NAME = "警報確認詳細画面起動処理";

    /**
     * システムエラー時にダイアログに表示するエラーメッセージIDです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    // CWK2-0087 FC2 追加開始
    /**
     * ログ用のシステム異常の場合のメッセージIDです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";
    // CWK2-0087 FC2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    AbstractOpenConfrimAlarmDetailTask() {
    }

    /**
     * <p>[概 要] 警報確認詳細画面を起動します。</p>
     * <p>[詳 細] 警報確認詳細画面に表示する警報が警報キャッシュに存在するか確認し、
     *            存在した場合、その警報を持つビルに対して画面を開きます。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void execute() {
        try {
            // 警報確認詳細画面が起動されているか確認
            if (MonitoringScreenManager.getInstance()
                    .isValid(ConfirmAlarmDetailCL.FUNCTION_ID)) {
                // 既に起動されいる場合、以降の処理は行う必要なし
                return;
            }

            // 表示対象の情報を格納した警報確認画面間パラメータを取得
            final ConfirmAlarmDetailCP cp = getDispTargetAlarmCP();
            if (cp == null) {
                // 表示対象の警報が存在しなければ、直ちに終了
                return;
            }

            // 処理の間に警報確認詳細画面が起動されている可能性があるので起動前にもう一度確認
            if (MonitoringScreenManager.getInstance()
                    .isValid(ConfirmAlarmDetailCL.FUNCTION_ID)) {
                return;
            }

            //v2_2-18 追加開始
            // 警報確認詳細機能で使用する警報情報リスト
            List confirmAlarmDetailList = null;

            // 警報確認詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
            ConfirmAlarmDetailCacheReader reader = new ConfirmAlarmDetailCacheReader();
            // 警報キャッシュマネージャを取得
            AlarmCacheManager manager = AlarmCacheManager.getInstance();

            // 警報キャッシュの参照処理を実行
            confirmAlarmDetailList = (List) manager.readCache(reader, cp.getA010200bilId());

            for (int i = 0; i < confirmAlarmDetailList.size(); i++) {
                ConfirmAlarmDetailBillInfo billInfo = (ConfirmAlarmDetailBillInfo)confirmAlarmDetailList.get(i);
                if (billInfo.getAlarmInfoList().size() == 0)
                    // 警報がないから、ビルを削除する。
                    confirmAlarmDetailList.remove(i);
            }

            if (confirmAlarmDetailList.size() > 0) {
            //v2_2-18 追加終了

                // 警報確認詳細画面の表示はイベントディスパッチスレッドで行わないと
                // イベントディスパッチスレッドとこのワーカースレッドでデッドロックを
                // 起こす事があるので、SwingUtilities.invokeLaterで表示処理を実行する。
                // invokeLaterだと詳細画面を起動する前に次の初期表示タスクが実行されてしまうことに
                // なるが、その場合はAbstractFrameInitThread.startで2度初期表示スレッドを
                // 実行できない様制御されているので処理の整合性は保てる。
                // invokeAndWaitだと、警報確認詳細画面の画面を閉じた時の自動起動処理で
                // このクラスのexecuteが呼ばれ、イベントディスパッチスレッド内から
                // invokeAndWaitを呼び出すことになり、ErrorとなるのでinvokeLaterメソッドを使用する。
                SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        // 確認詳細画面の唯一のインスタンス取得し、表示処理呼び出し
                        ConfirmAlarmDetailCL.getInstance().show(cp);
                    }
                });
            //v2_2-18 追加行
            }
        } catch (Exception ex) {
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            // CWK2-0087 FC2 修正行
            //logHelper.setMessageId(SYSTEM_ERROR_DIALOG);
            logHelper.setMessageId(SYSTEM_ERROR_LOG);
            logHelper.setException(ex);
            logHelper.writeLog();

            // ダイアログ表示
            ErrorFrame.showFrame(FUNCTION_NAME, SYSTEM_ERROR_DIALOG);

            return;
        }

    }

    /**
     * <p>[概 要] 表示対象となる警報確認詳細画面間パラメータを作成し返す処理を実装します。</p>
     * <p>[詳 細] 警報確認詳細に表示させる対象となる警報を持つビル情報を
     *            警報確認詳細画面間パラメータに格納し返す処理を実装します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報確認詳細画面間パラメータ、表示対象の警報が存在しない場合はnull
     * @throws Exception 何らかの例外発生時
     */
    protected abstract ConfirmAlarmDetailCP getDispTargetAlarmCP() throws Exception;
}

/*
 * $Log: AbstractOpenConfrimAlarmDetailTask.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */