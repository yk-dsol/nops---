package jp.co.ntt_f.ops.base.services.rmi.client.reconnect;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import jp.co.ntt_f.ops.base.services.rmi.client.util.RmiClientUtil;
import jp.co.ntt_f.ops.publishing.base.services.rmi.reconnect.IPublishingReconnectRMI;

/**
 * <p>[概 要] 配信サーバ再接続機能のRMIのクライアント。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public final class PublishReconnectRmiClient
                    extends AbstractPublishReconnectRmiClient {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PublishReconnectRmiClient.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "配信サーバ再接続機能（クライアント）";

    /**
     * RMIのバインド名です。
     */
    private static final String RMI_BIND_NAME = "PublishReconnectManager";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private PublishReconnectRmiClient() {
    }

    /**
     * <p>[概 要] 配信サーバ再接続機能のRRMIオブジェクトを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ip IPアドレス
     * @param port ポート番号
     * @return 配信サーバ再接続機能のRRMIオブジェクト
     * @throws NamingException ネーミング例外
     */
    protected IPublishingReconnectRMI getServerRmiObject(String ip, String port) throws NamingException {
        InitialContext ic = RmiClientUtil.getInitialContext("t3://" + ip + ":" + port);
        return (IPublishingReconnectRMI)ic.lookup(RMI_BIND_NAME);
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
     * <p>[概 要] 本クラスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return クラス
     */
    protected Class getClazz() {
        return this.getClass();
    }

    /**
     * <p>[概 要] 配信サーバ再接続機能のリモートオブジェクトの実行。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param argv コマンドライン引数を格納した配列
     * @throws Exception 例外
     */
    public static void main(String[] argv) throws Exception {
        PublishReconnectRmiClient client = new PublishReconnectRmiClient();
        client.doMain(argv);
    }
}

/*
 * $Log: PublishReconnectRmiClient.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
