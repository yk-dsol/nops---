package jp.co.ntt_f.ops.publishing.common.services.station;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.dispatcher.PublishingNotificationDataListener;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialization.PublishingDisconnectListener;
import jp.co.nttcom.raspberry.services.clientnotification.socket.SocketCommunicationClient;

/**
 * <p>[概 要] C/S間通信の設定情報を管理するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 */
public final class NotificationManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NotificationManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 接続不可監視サーバ1を取得するキーです。
     */
    public static final String IGNORE_MONITORING_1 = "IGNORE_MONITORING_1";

    /**
     * 接続不可監視サーバ2を取得するキーです。
     */
    public static final String IGNORE_MONITORING_2 = "IGNORE_MONITORING_2";

    /**
     * 接続不可監視サーバ3を取得するキーです。
     */
    public static final String IGNORE_MONITORING_3 = "IGNORE_MONITORING_3";

    /**
     * 接続不可監視サーバ4を取得するキーです。
     */
    public static final String IGNORE_MONITORING_4 = "IGNORE_MONITORING_4";

    /**
     * 接続不可監視サーバ5を取得するキーです。
     */
    public static final String IGNORE_MONITORING_5 = "IGNORE_MONITORING_5";

    /**
     * 接続不可監視サーバ6を取得するキーです。
     */
    public static final String IGNORE_MONITORING_6 = "IGNORE_MONITORING_6";

    /**
     * 接続不可監視サーバ7を取得するキーです。
     */
    public static final String IGNORE_MONITORING_7 = "IGNORE_MONITORING_7";

    /**
     * 接続不可監視サーバ8を取得するキーです。
     */
    public static final String IGNORE_MONITORING_8 = "IGNORE_MONITORING_8";

    /**
     * 接続不可監視サーバ9を取得するキーです。
     */
    public static final String IGNORE_MONITORING_9 = "IGNORE_MONITORING_9";

    /**
     * 接続不可監視サーバ10を取得するキーです。
     */
    public static final String IGNORE_MONITORING_10 = "IGNORE_MONITORING_10";

    /**
     * 監視サーバの接続先ポート番号を取得するためのキーです。
     */
    public static final String MONITORING_PORT = "MONITORING_PORT";

    /**
     * 自身の唯一のインスタンスです。
     */
    private static final NotificationManager instance = new NotificationManager();

    /**
     * 警報受信リスナです。
     */
    private PublishingNotificationDataListener listener = new PublishingNotificationDataListener();

    /**
     * 監視サーバの接続先ポート番号です。
     */
    private int portNo;

    /**
     * 業務サーバのIPアドレスです。
     */
    private String operationIpAddress;

    /**
     * ソケット通信用通信クライアント格納マップです。
     */
    private Map sccMap = Collections.synchronizedMap(new HashMap());

    /**
     * 監視サーバ切断リスナ格納マップです。
     */
    private Map disconnListenerMap = Collections.synchronizedMap(new HashMap());

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private NotificationManager() {
    }

    /**
     * <p>[概 要] インスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自身の唯一のインスタンス
     */
    public static NotificationManager getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 監視サーバのポート番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視サーバのポート番号
     */
    public int getPortNo() {
        return portNo;
    }

    /**
     * <p>[概 要] 監視サーバのポート番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPortNo 監視サーバのポート番号
     */
    public void setPortNo(int newPortNo) {
        this.portNo = newPortNo;
    }

    /**
     * <p>[概 要] 業務サーバのIPアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業務サーバのIPアドレス
     */
    public String getOperationIpAddress() {
        return operationIpAddress;
    }

    /**
     * <p>[概 要] 業務サーバのIPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOperationIpAddress 業務サーバのIPアドレス
     */
    public void setOperationIpAddress(String newOperationIpAddress) {
        this.operationIpAddress = newOperationIpAddress;
    }

    /**
     * <p>[概 要] ソケット通信用通信クライアントをマップに追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ipAddress 監視サーバのIPアドレス
     * @param scc ソケット通信用通信クライアント
     */
    public void addScc(String ipAddress, SocketCommunicationClient scc) {
        sccMap.put(ipAddress, scc);
    }

    /**
     * <p>[概 要] ソケット通信用通信クライアント格納マップ値のコレクションを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ソケット通信用通信クライアント格納マップの値のコレクション
     */
    public Collection getSccValues() {
        return sccMap.values();
    }

    /**
     * <p>[概 要] ソケット通信用通信クライアントをマップから削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ipAddress 監視サーバのIPアドレス
     */
    public void removeScc(String ipAddress) {
        sccMap.remove(ipAddress);
    }

    /**
     * <p>[概 要] ソケット通信用通信クライアントをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void clear() {
        sccMap.clear();
        disconnListenerMap.clear();
    }

    /**
     * <p>[概 要] 指定された監視サーバとの接続有無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ipAddress 監視サーバのIPアドレス
     * @return 指定された監視サーバと接続されている場合はtrue、そうでない場合はfalse
     */
    public boolean containsKey(String ipAddress) {
        return sccMap.containsKey(ipAddress);
    }

    /**
     * <p>[概 要] 警報受信リスナを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報受信リスナ
     */
    public PublishingNotificationDataListener getNotificationDataListener() {
        return listener;
    }

    /**
     * <p>[概 要] 監視サーバ切断リスナをマップに追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param scc ソケット通信用通信クライアント
     * @param disconnListener 監視サーバのIPアドレス
     */
    public void addDisconnectListener(SocketCommunicationClient scc, PublishingDisconnectListener disconnListener) {
        disconnListenerMap.put(scc, disconnListener);
    }

    /**
     * <p>[概 要] 監視サーバ切断リスナを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param scc ソケット通信用通信クライアント
     * @return 監視サーバ切断リスナ
     */
    public PublishingDisconnectListener getDisconnectListener(SocketCommunicationClient scc) {
        return (PublishingDisconnectListener)disconnListenerMap.get(scc);
    }

}

/*
 * $Log: NotificationManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */