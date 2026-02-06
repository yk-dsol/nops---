package jp.co.ntt_f.ops.base.services.rmi.client.healthcheck;

import javax.naming.InitialContext;
import javax.naming.NamingException;

import jp.co.ntt_f.ops.base.services.rmi.client.util.RmiClientUtil;
import jp.co.ntt_f.ops.base.services.rmi.healthcheck.IServerHealthCheckManagerRMI;

/**
 * <p>[概 要] 計測情報収集サーバに対してサーバ間ヘルスチェック再開要求を送信する
 *            RMI クライアントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic Server 8.1J SP4</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public final class MeasurementServerHealthCheckSuspendRmiClient
    extends AbstractHealthCheckSuspendRmiClient
{

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasurementServerHealthCheckSuspendRmiClient.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME
        = "計測情報収集サーバ・サーバ間ヘルスチェック中断機能（クライアント）";

    /**
     * リモートオブジェクトのバインド名です。
     */
    private static final String RMI_BIND_NAME = "MeasurementServerHealthCheckManager";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private MeasurementServerHealthCheckSuspendRmiClient() {
    }

    /**
     * <p>[概 要] サーバ間ヘルスチェック機能のリモートオブジェクトを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ip IP アドレス
     * @param port ポート番号
     * @return リモートオブジェクト
     * @throws NamingException ネーミング例外が発生した場合
     */
    protected IServerHealthCheckManagerRMI getServerRmiObject(
        String ip,
        String port
    ) throws NamingException
    {
        InitialContext ic = RmiClientUtil.getInitialContext("t3://" + ip + ":" + port);
        return (IServerHealthCheckManagerRMI)ic.lookup(RMI_BIND_NAME);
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
     * <p>[概 要] 計測情報収集サーバに対してヘルスチェック中断要求を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param argv コマンドライン引数を格納した配列
     */
    public static void main(String[] argv) {

        MeasurementServerHealthCheckSuspendRmiClient client
            = new MeasurementServerHealthCheckSuspendRmiClient();

        client.doMain(argv);

    }

}

/*
 * $Log: MeasurementServerHealthCheckSuspendRmiClient.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
