package jp.co.ntt_f.ops.snmp.base;

import java.util.HashMap;
import java.util.Map;

import jp.co.nttcom.parts.io.MessageHandlingHelper;

import jp.co.ntt_f.ops.base.services.eis.stationedpath.client.AbstractStationedPathManager;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;

/**
 * <p>[概 要] SNMP 装置に対応する常駐パスのクライアント ID を管理するクラスの
 *            骨格実装です。</p>
 * <p>[詳 細] SNMP 装置の IP アドレスと常駐パスのクライアント ID とのマッピングを
 *            管理するクラスの骨格実装です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public abstract class AbstractClientIdHolder {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractClientIdHolder.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログ出力用の MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AbstractClientIdHolder.class);

    /**
     * SNMP 装置の IP アドレスと常駐パスのクライアント ID のマッピングを
     * 管理するためのマップです。
     */
    private final Map map = new HashMap();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractClientIdHolder() {
    }

    /**
     * <p>[概 要] SNMP 装置の IP アドレスに対応する常駐パスのクライアント ID を
     *            返します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>すでに IP アドレスに対応する常駐パスのクライアント ID が存在する場合は
     *     そのクライアント ID を返します。</li>
     * <li>IP アドレスに対応する常駐パスのクライアント ID が存在しない場合は、
     *     常駐パス管理クラスから常駐パスのクライアント ID を取得して、このクラスの
     *     内部で関連付けを保存した後に、取得したクライアント ID を返します。</li>
     * </ol>
     * <p>[備 考] クライアント ID を取得できない場合は null を返します。</p>
     * @param ipAddress IP アドレス
     * @return クライアント ID
     */
    public final synchronized String get(String ipAddress) {

        String clientId = (String)map.get(ipAddress);

        if (clientId != null) {
            return clientId;
        }

        AbstractStationedPathManager manager = getStationedPathManager();
        clientId = manager.nextClientId();

        if (clientId != null) {
            map.put(ipAddress, clientId);
        }

        return clientId;

    }

    /**
     * <p>[概 要] 常駐パス管理クラスのインスタンスを返します。</p>
     * <p>[詳 細] サブクラスはこのメソッドをオーバーライドして、常駐パス管理クラスの
     *            インスタンスを返すよう実装して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 常駐パス管理クラスのインスタンス
     */
    protected abstract AbstractStationedPathManager getStationedPathManager();

}

/*
 * $Log: AbstractClientIdHolder.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
