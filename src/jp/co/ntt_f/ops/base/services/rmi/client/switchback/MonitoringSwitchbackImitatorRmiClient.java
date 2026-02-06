package jp.co.ntt_f.ops.base.services.rmi.client.switchback;

import javax.naming.InitialContext;

import jp.co.ntt_f.ops.base.services.rmi.client.util.RmiClientUtil;
import jp.co.ntt_f.ops.base.services.rmi.switchback.ISwitchbackManagerRMI;

/**
 * <p>[概 要] 監視サーバ切戻処理を実行するための RMI クライアントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>[履 歴] CWK2-0241PT2 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/23 重井 真 初版
 */
public final class MonitoringSwitchbackImitatorRmiClient extends AbstractSwitchbackRmiClient {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitoringSwitchbackImitatorRmiClient.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視サーバ切戻機能（クライアント）";

    /**
     * RMI のバインド名です。
     */
    private static final String RMI_BIND_NAME = "MonitoringSwitchbackImitator";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private MonitoringSwitchbackImitatorRmiClient() {
    }

    /**
     * <p>[概 要] サーバ切戻機能 RMI オブジェクトを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ip IPアドレス
     * @param port ポート番号
     * @return サーバ切戻機能 RMI オブジェクト
     * @throws Exception ネーミング例外
     */
    protected ISwitchbackManagerRMI getServerRmiObject(String ip, String port) throws Exception {
        InitialContext ic = RmiClientUtil.getInitialContext("t3://" + ip + ":" + port);
        return (ISwitchbackManagerRMI)ic.lookup(RMI_BIND_NAME);
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    protected String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] このクラスの Class オブジェクトを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスの Class オブジェクト
     */
    protected Class getClazz() {
        return this.getClass();
    }

    /**
     * <p>[概 要] 監視サーバに対して監視サーバ切戻処理の実行を要求します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param argv コマンドライン引数を格納した配列
     */
    public static void main(String[] argv) {
        MonitoringSwitchbackImitatorRmiClient client = new MonitoringSwitchbackImitatorRmiClient();
        client.doMain(argv);
    }

}

/*
 * $Log: MonitoringSwitchbackImitatorRmiClient.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
