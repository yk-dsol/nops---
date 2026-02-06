package jp.co.ntt_f.ops.base.services.rmi.client.outbound;
import javax.naming.InitialContext;

import jp.co.ntt_f.ops.base.services.rmi.outbound.IOutBoundEisApplicationControlRMI;
import jp.co.ntt_f.ops.base.services.rmi.client.util.RmiClientUtil;

/**
 * <p>[概 要] 発呼EISアプリケーション再構築機能のRMIのクライアント。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public final class MeasurementOutBoundRmiClient
                    extends AbstractOutBoundRmiClient {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasurementOutBoundRmiClient.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発呼EISアプリケーション再構築機能（クライアント）";

    /**
     * RMIのバインド名です。
     */
    private static final String RMI_BIND_NAME = "MeasurementOutBoundEisApplicationManager";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private MeasurementOutBoundRmiClient() {
    }

    /**
     * <p>[概 要] 発呼EISアプリケーション再構築機能RMIオブジェクトを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ip IPアドレス
     * @param port ポート番号
     * @return 発呼EISアプリケーション再構築機能RMIオブジェクト
     * @throws Exception ネーミング例外
     */
    protected IOutBoundEisApplicationControlRMI getServerRmiObject(String ip, String port) throws Exception {
        InitialContext ic = RmiClientUtil.getInitialContext("t3://" + ip + ":" + port);
        return (IOutBoundEisApplicationControlRMI)ic.lookup(RMI_BIND_NAME);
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
     * <p>[概 要] 発呼EISアプリケーション再構築機能のリモートオブジェクトの実行。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param argv コマンドライン引数を格納した配列
     * @throws Exception 例外
     */
    public static void main(String[] argv) throws Exception {
        MeasurementOutBoundRmiClient client = new MeasurementOutBoundRmiClient();
        client.doMain(argv);
    }
}

/*
 * $Log: MeasurementOutBoundRmiClient.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
