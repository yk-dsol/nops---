package jp.co.ntt_f.ops.base.services.rmi.switchback;

/**
 * <p>[概 要] 監視サーバ切戻機能でイベントステップを実行する際のコンテキストのキーの定数コレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスは定数のみを定義します。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public final class MonitoringSwitchbackContextConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitoringSwitchbackContextConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 通信サーバIPアドレスをコンテキストに格納するためのキーです。
     */
    public static final String MEDIATION_IP_ADDRESS_KEY = "MEDIATION_IP_ADDRESS_KEY";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private MonitoringSwitchbackContextConstants() {
    }

}

/*
 * $Log: MonitoringSwitchbackContextConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
