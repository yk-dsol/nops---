package jp.co.ntt_f.ops.base.services.rmi.client.msgrcpt;

import java.net.MalformedURLException;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.UnmarshalException;
import java.util.HashMap;

import javax.naming.NamingException;

import jp.co.ntt_f.ops.base.services.rmi.client.util.Log4JLogger;
import jp.co.ntt_f.ops.base.services.rmi.client.util.RmiClientUtil;
import jp.co.ntt_f.ops.mediation.base.services.rmi.msgrcpt.IMediationShutdownManagerRMI;

/**
 * <p>[概 要] 通信サーバのRMIのクライアントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6</p>
 * <p>[履 歴] 2012/02/10 II-V1-5-2 新規</p>
 * <p>Copyright(c) 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2012/02/10 林 範そく 初版
 */
public final class MediationShutdownRmiClient {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MediationShutdownRmiClient.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "通信サーバ停止機能（クライアント）";

    /**
     * RMIのバインド名です。
     */
    private static final String RMI_BIND_NAME = "MediationShutdownManager";

    /**
     * 改行文字です。
     */
    private static final String LS = System.getProperty("line.separator");

    /**
     * 取得結果に付与するキーワードです。
     */
    private static final String KEYWORD = "<result>";

    /**
     * このクラスのLoggerです。
     */
    private final Log4JLogger logger = new Log4JLogger(this.getClass());

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private MediationShutdownRmiClient() {
    }

    /**
     * <p>[概 要] 通信サーバ停止のリモートオブジェクトの実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args コマンドライン引数を格納した配列
     */
    public final void doMain(String[] args) {

        logger.info(FUNCTION_NAME + " 開始");

        try {
            HashMap argMap = RmiClientUtil.getOptionValue(args);

            String ip = (String) argMap.get(RmiClientUtil.IP_KEY);
            String port = (String) argMap.get(RmiClientUtil.PORT_KEY);

            IMediationShutdownManagerRMI obj = this.getServerRmiObject(ip, port);
            obj.terminate();

        } catch (NamingException e) {
            logger.fatal(createErrorMsg("NamingException", e), null);
        } catch (MalformedURLException e) {
            logger.fatal(createErrorMsg("MalformedURLException", e), null);
        } catch (UnmarshalException e) {
            // 正常終了
        } catch (RemoteException e) {
            logger.fatal(createErrorMsg("RemoteException", e), null);
        } catch (NotBoundException e) {
            logger.fatal(createErrorMsg("NotBoundException", e), null);
        } catch (IllegalArgumentException e) {
            logger.fatal(createErrorMsg("IllegalArgumentException", e), null);
        } finally {
            logger.info(FUNCTION_NAME + " 終了");
        }
    }

    /**
     * <p>[概 要] 通信サーバ停止のRMIオブジェクトを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ip IPアドレス
     * @param port ポート番号
     * @return 通信サーバ停止のRMIオブジェクト
     * @throws NotBoundException  バインドされていない場合
     * @throws RemoteException レジストリに接続できな場合
     * @throws MalformedURLException URLの形式が不正な場合
     * @throws NamingException ネーミング例外
     */
    private IMediationShutdownManagerRMI getServerRmiObject(String ip, String port)
        throws MalformedURLException, RemoteException,
            NotBoundException, NamingException {

        System.setSecurityManager(new java.rmi.RMISecurityManager());
        String name = "rmi://" + ip + ":" + port + "/" + RMI_BIND_NAME;
        return (IMediationShutdownManagerRMI) java.rmi.Naming.lookup(name);
    }

    /**
     * <p>[概 要] エラーメッセージを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message メッセージ
     * @param e 例外
     * @return エラーメッセージ
     */
    private String createErrorMsg(String message, Exception e) {

        StringBuffer errMsg = new StringBuffer();
        errMsg.append("システム異常です。").append(LS);
        errMsg.append(KEYWORD).append(message).append(':').append(e.getClass().getName()).append(LS);
        return errMsg.toString();
    }

    /**
     * <p>[概 要] スレッド監視機能のリモートオブジェクトの実行。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param argv コマンドライン引数を格納した配列
     * @throws Exception 例外
     */
    public static void main(String[] argv) throws Exception {

        MediationShutdownRmiClient client = new MediationShutdownRmiClient();
        client.doMain(argv);
    }
}

/*
 * $Log: MediationShutdownRmiClient.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
