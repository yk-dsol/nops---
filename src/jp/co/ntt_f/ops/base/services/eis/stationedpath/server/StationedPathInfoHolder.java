package jp.co.ntt_f.ops.base.services.eis.stationedpath.server;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.inbound.IInboundConnectionPathInfo;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;

/**
 * <p>[概 要] 常駐パスの接続パス情報をクライアント単位で保有します。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>単一のクライアントとの間で確立している常駐パスの接続パス情報を保有します。</li>
 * <li>単一のクライアントから複数の常駐パスを確立することが可能なため、このクラスでは
 *     確立した全ての常駐パスの接続パス情報を保有します。</li>
 * <li>一つの常駐パスはクライアントからの電文を受信する上り接続と、クライアントへ
 *     電文を送信する下り接続の二つの接続の集約として表現されます。</li>
 * <li>このクラスでは下り接続の接続パス情報をクライアント ID 単位で保有します。
 *     このクライアント ID は一つの常駐パスに割り当てられた論理的なクライアントの
 *     ID となります。</li>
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
public class StationedPathInfoHolder {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StationedPathInfoHolder.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログ出力用の MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(StationedPathInfoHolder.class);

    /**
     * 下り接続の接続パス情報を保有するためのマップです。
     * キーはクライアント ID とします。
     */
    private Map dsClientMap = new HashMap();

    /**
     * 下り接続のクライアント ID のリストです。
     * 次に使用されるべき下り接続をラウンドロビン方式で決定するために使用します。
     */
    private List dsClientList = new ArrayList();

    /**
     * 下り接続のクライアント ID のインデックスです。
     * 次に使用されるべき下り接続をラウンドロビン方式で決定するために使用します。
     */
    private int dsClientIndex;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public StationedPathInfoHolder() {
    }

    /**
     * <p>[概 要] 下り接続の接続パス情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドは下り接続の確立時に一度だけ呼び出されます。
     *            その後、下り接続が切断されるまでは、このメソッドを呼び出しても
     *            例外がスローされるので注意して下さい。</p>
     * @param clientId クライアント ID
     * @param newPathInfo 接続パス情報
     * @throws IllegalStateException 接続パス情報を上書きしようとした場合
     */
    public synchronized void addDownstreamPathInfo(
        String clientId,
        IInboundConnectionPathInfo newPathInfo
    ) {

        if (MHH.isDebug()) {
            MHH.debug("invoked addDownstreamPathInfo. "
                + "clientId = [" + clientId + "], "
                + "newPathInfo = [" + newPathInfo + "]"
            );
        }

        IInboundConnectionPathInfo oldPathInfo
            = (IInboundConnectionPathInfo)dsClientMap.get(clientId);

        if (oldPathInfo == null) {
            dsClientMap.put(clientId, newPathInfo);
            dsClientList.add(clientId);
        } else {
            StringBuffer sb = new StringBuffer();
            sb.append("Already added.");
            sb.append(" client = [");
            sb.append(clientId);
            sb.append("] old = [");
            sb.append(oldPathInfo);
            sb.append("] new = [");
            sb.append(newPathInfo);
            sb.append("]");
            throw new IllegalStateException(new String(sb));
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
     * <li>返されるマップのキーについては StationedPathInfoManager の public 定数
     *     フィールドに定義された文字列を使用します。</li>
     * </ol>
     * @return クライアント ID と接続パス情報が設定されたマップ
     */
    public synchronized Map nextDownstreamInfo() {

        int size = dsClientList.size();

        if (size == 0) {
            return null;
        }

        if (dsClientIndex >= size) {
            dsClientIndex = 0;
        }

        String clientId = (String)dsClientList.get(dsClientIndex);
        dsClientIndex++;

        IInboundConnectionPathInfo pathInfo
            = (IInboundConnectionPathInfo)dsClientMap.get(clientId);

        Map map = new HashMap();

        map.put(StationedPathInfoManager.CLIENT_ID, clientId);
        map.put(StationedPathInfoManager.PATH_INFO, pathInfo);

        return map;

    }

    /**
     * <p>[概 要] 特定の接続パス情報を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param port ポート番号
     */
    public synchronized void remove(int port) {

        if (MHH.isDebug()) {
            MHH.debug("invoked remove. port = [" + port + "]");
        }

        int size = dsClientList.size();

        for (int i = 0; i < size; i++) {
            String clientId = (String)dsClientList.get(i);

            IInboundConnectionPathInfo pathInfo
                = (IInboundConnectionPathInfo)dsClientMap.get(clientId);

            if (port == pathInfo.getPort()) {
                dsClientMap.remove(clientId);
                dsClientList.remove(clientId);
                break;
            }
        }

    }

    /**
     * <p>[概 要] 接続パス情報が設定されているかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 接続パス情報が設定されていれば true、そうでなければ false
     */
    public synchronized boolean isEmpty() {
        return dsClientList.isEmpty();
    }

}

/*
 * $Log: StationedPathInfoHolder.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
