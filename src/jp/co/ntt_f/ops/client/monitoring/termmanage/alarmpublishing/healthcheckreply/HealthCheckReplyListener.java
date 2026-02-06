package jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.healthcheckreply;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.client.base.control.ICsMessageListener;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.healthcheckmanager.HealthCheckRequestBO;
import jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect.PublishingConnect;
/**
 * <p>[概 要] ヘルスチェック応答機能のリスナーです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/06 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 笹本 雅也
 * @author 2017/06/06 田頭 翼 III-V1-5-1 変更
 */
public final class HealthCheckReplyListener implements ICsMessageListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HealthCheckReplyListener.java,v 1.5 2017/06/14 08:21:43 t.tagashira Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public HealthCheckReplyListener() {
    }

    /**
     * <p>[概 要] サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message サーバから受信したメッセージ
     */
    public void csMessageArrived(ICsMessage message) {

        if (message.getMessageId().equals(HealthCheckRequestBO.MESSAGE_ID)) {

            PublishingConnect publishConnect = PublishingConnect.getInstance();

            // 電文送信元が東OPCの場合
            if (message.getOpcSbtCd() == OpsSbtCdConstants.EAST) {
                // 東OPCに配信接続されている場合
                if (publishConnect.getPublishConnectEastFlg()) {
                    HealthCheckEastEventThread thread = new HealthCheckEastEventThread();
                    thread.start();
                // III-V1-5-1 修正開始
                // }
                // 予備サイトに配信接続されている場合
                } else if (publishConnect.getPublishConnectWestFlg()) {
                    HealthCheckWestEventThread thread = new HealthCheckWestEventThread();
                    thread.start();
                }
                // III-V1-5-1 修正終了
            // 電文送信元が西OPCの場合
            } else {
                // 西OPCに配信接続されている場合
                if (publishConnect.getPublishConnectWestFlg()) {
                    HealthCheckWestEventThread thread = new HealthCheckWestEventThread();
                    thread.start();
                // III-V1-5-1 修正開始
                // }
                // 現用サイトに配信接続されている場合
                } else if (publishConnect.getPublishConnectEastFlg()) {
                    HealthCheckEastEventThread thread = new HealthCheckEastEventThread();
                    thread.start();
                }
                // III-V1-5-1 修正終了
            }
        }
    }
}

/*
 * $Log: HealthCheckReplyListener.java,v $
 * Revision 1.5  2017/06/14 08:21:43  t.tagashira
 * コメントアウトのインデント修正完了
 *
 */