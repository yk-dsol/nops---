package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.monitoring.common.ErrorFrame;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 監視情報管理から依頼された処理を実行するワーカースレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/24 CWK2-0087 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/08/24 鈴木 加奈 CWK2-0087 FC2 メッセージ変更
 */
final class MonitorInfoManageWorker extends Thread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorInfoManageWorker.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能名です。
     */
    private static final String FUNCTION_NAME = "監視情報管理ワーカースレッド";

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
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MonitorInfoManageWorker.class);

    /**
     * 処理依頼元と画面間の中継クラスです。
     */
    private final EventChannel channel;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChannel 処理依頼元との中継クラスのオブジェクト
     */
    MonitorInfoManageWorker(EventChannel newChannel) {
        this.channel = newChannel;
        if (MHH.isDebug()) {
            this.setName("MonitorInfoManageWorker");
        }
    }

    /**
     * <p>[概 要] 依頼された処理を1つ取り出し実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void run() {
       try {
           while (true) {
               IEventTask task = channel.takeTask();
               task.execute();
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

       }
    }
}

/*
 * $Log: MonitorInfoManageWorker.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */