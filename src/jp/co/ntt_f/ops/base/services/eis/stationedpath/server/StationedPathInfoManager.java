package jp.co.ntt_f.ops.base.services.eis.stationedpath.server;

import java.util.Map;

import EDU.oswego.cs.dl.util.concurrent.ConcurrentHashMap;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.inbound.IInboundConnectionPathInfo;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;

/**
 * <p>[概 要] 全てのクライアントとの常駐パスの接続パス情報を保有します。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>全てのクライアントとの間で確立している常駐パスの接続パス情報を保有します。</li>
 * <li>各クライアントからは複数の常駐パスを確立することが可能なため、このクラスでは
 *     確立した全ての常駐パスの接続パス情報を保有します。</li>
 * <li>実際には StationedPathInfoHolder が接続パス情報を保有します。
 *     このクラスは各クライアントに対応する StationedPathInfoHolder を一元管理します。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/01/25 CWK2-0091PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public class StationedPathInfoManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StationedPathInfoManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * マップからクライアント ID を取得するためのキーです。
     */
    public static final String CLIENT_ID = "CLIENT_ID";

    /**
     * マップから接続パス情報を取得するためのキーです。
     */
    public static final String PATH_INFO = "PATH_INFO";

    /**
     * デバッグログ出力用の MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(StationedPathInfoManager.class);

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final StationedPathInfoManager instance
        = new StationedPathInfoManager();

    /**
     * プライベートロックです。
     */
    private final Object lock = new Object();

    /**
     * クライアント単位での StationedPathInfoHolder を保有するマップです。
     */
    private final Map clientMap = new ConcurrentHashMap();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 通常は使用しません。サブクラスのために予約しています。</p>
     */
    protected StationedPathInfoManager() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * @return このクラスのインスタンス
     */
    public static StationedPathInfoManager getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 下り接続の接続パス情報を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ipAddress クライアント IP アドレス
     * @param clientId クライアント ID
     * @param newPathInfo 接続パス情報
     */
    public void addDownstreamPathInfo(
        String ipAddress,
        String clientId,
        IInboundConnectionPathInfo newPathInfo
    ) {

        if (MHH.isDebug()) {
            MHH.debug("invoked addDownstreamPathInfo. "
                + "ipAddress = [" + ipAddress + "], "
                + "clientId = [" + clientId + "], "
                + "newPathInfo = [" + newPathInfo.toString() + "]"
            );
        }

        // StationedPathInfoHolder の登録は PutIfAbsent なので、get と put を
        // アトミックに実行する必要がある点に注意。
        // また、remove メソッドともスレッド同期を行う必要がある点にも注意
        synchronized (lock) {
            StationedPathInfoHolder holder
                = (StationedPathInfoHolder)clientMap.get(ipAddress);

            if (holder == null) {
                MHH.debug("initialize StationedPathInfoHolder in addDownstreamPathInfo");
                holder = new StationedPathInfoHolder();
                clientMap.put(ipAddress, holder);
            }

            holder.addDownstreamPathInfo(clientId, newPathInfo);
        }

    }

    /**
     * <p>[概 要] 下り接続のクライアント ID と接続パス情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] (以下を参照)
     * <ol type="1">
     * <li>下り接続の情報を保有していない場合は null を返します。</li>
     * <li>下り接続の情報を複数保有している場合はラウンドロビン方式で返すべき情報を
     *     決定します。</li>
     * <li>返されるマップのキーについては public 定数フィールドに定義された文字列を
     *     使用しています。</li>
     * </ol>
     * @param ipAddress クライアント IP アドレス
     * @return クライアント ID と接続パス情報が設定されたマップ
     */
    public Map nextDownstreamInfo(String ipAddress) {

        StationedPathInfoHolder holder
            = (StationedPathInfoHolder)clientMap.get(ipAddress);

        Map map = null;

        if (holder != null) {
            map = holder.nextDownstreamInfo();
        }

        return map;

    }

    /**
     * <p>[概 要] 特定の接続パス情報を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ipAddress クライアント IP アドレス
     * @param port クライアントポート番号
     */
    public void remove(String ipAddress, int port) {

        if (MHH.isDebug()) {
            MHH.debug("invoked remove. "
                + "ipAddress = [" + ipAddress + "], "
                + "port = [" + port + "]"
            );
        }

        // StationedPathInfoHolder の削除を伴うので、addDownstreamPathInfo
        // メソッドとのスレッド同期が必要になる点に注意
        synchronized (lock) {
            StationedPathInfoHolder holder
                = (StationedPathInfoHolder)clientMap.get(ipAddress);

            if (holder != null) {
                holder.remove(port);

                if (holder.isEmpty()) {
                    clientMap.remove(ipAddress);
                }
            }
        }

    }

}

/*
 * $Log: StationedPathInfoManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
