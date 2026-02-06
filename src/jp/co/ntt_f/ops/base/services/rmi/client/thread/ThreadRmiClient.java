package jp.co.ntt_f.ops.base.services.rmi.client.thread;

import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RMISecurityManager;
import java.rmi.RemoteException;
import java.util.HashMap;

import javax.naming.InitialContext;
import javax.naming.NamingException;

import jp.co.ntt_f.ops.base.services.rmi.client.util.Log4JLogger;
import jp.co.ntt_f.ops.base.services.rmi.client.util.RmiClientUtil;
import jp.co.ntt_f.ops.base.services.rmi.thread.IThreadRMI;
import jp.co.ntt_f.ops.base.services.rmi.thread.ReqThreadBO;
import jp.co.ntt_f.ops.base.services.rmi.thread.ResThreadBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;

/**
 * <p>[概 要] スレッド監視機能のRMIのクライアント。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>[履 歴] 2011/7/15 システム正常性監視強化 新規</p>
 * <p>Copyright(c) 2011 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2011/7/15 東川佳弘 初版
 */
public class ThreadRmiClient {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ThreadRmiClient.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "サーバスレッド監視機能（クライアント）";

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
    protected ThreadRmiClient() {
    }

    /**
     * <p>[概 要] スレッド監視機能のリモートオブジェクトの実行。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args コマンドライン引数を格納した配列
     */
    public final void doMain(String[] args) {

        logger.info(FUNCTION_NAME + "開始");

        try {
            HashMap argMap = RmiClientUtil.getOptionValueThread(args);

            String ip = (String) argMap.get(RmiClientUtil.IP_KEY);
            String port = (String) argMap.get(RmiClientUtil.PORT_KEY);
            String serverSbt = (String) argMap.get(RmiClientUtil.SERVER_SBT);

            IThreadRMI obj = getServerRmiObject(ip, port, serverSbt);

            ReqThreadBO req = new ReqThreadBO();
            ResThreadBO res = obj.thread(req);

            StringBuffer resMsg = new StringBuffer();
            resMsg.append("スレット情報を取得しました。").append(LS);
            String[] resAry = res.toString().split(",");
            for (int i = 0; i < resAry.length; i++) {
                resMsg.append(KEYWORD).append(resAry[i].trim()).append(LS);
            }
            logger.info(resMsg.toString());

            if (res.getStatus().equals(ProcessResultConstants.ERROR)) {
                logger.warn(FUNCTION_NAME + "応答ステータス" + RmiClientUtil.getStatusExpression(res.getStatus()));
            } else {
                logger.info(FUNCTION_NAME + "応答ステータス" + RmiClientUtil.getStatusExpression(res.getStatus()));
            }
        } catch (NamingException e) {
            logger.fatal(createErrorMsg("NamingException", e), null);
        } catch (MalformedURLException e) {
            logger.fatal(createErrorMsg("MalformedURLException", e), null);
        } catch (RemoteException e) {
            logger.fatal(createErrorMsg("RemoteException", e), null);
        } catch (NotBoundException e) {
            logger.fatal(createErrorMsg("NotBoundException", e), null);
        }
        logger.info(FUNCTION_NAME + "終了");
    }

    /**
     * <p>[概 要] スレッド監視機能のRMIオブジェクトを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ip IPアドレス
     * @param port ポート番号
     * @param serverSbt サーバ種別
     * @return スレッド監視機能のRMIオブジェクト
     * @throws NotBoundException  バインドされていない場合
     * @throws RemoteException レジストリに接続できな場合
     * @throws MalformedURLException URLの形式が不正な場合
     * @throws NamingException ネーミング例外
     */
    protected IThreadRMI getServerRmiObject(String ip, String port, String serverSbt)
        throws MalformedURLException, RemoteException, NotBoundException, NamingException {
        IThreadRMI ret = null;
        if (ServerSbtConstants.MEDIATION.equals(serverSbt)) {
            String url = "rmi://" + ip + ":" + port + "/MediationThreadManager";
            ret = getUnManagedServerRmiObject(url);
        } else if (ServerSbtConstants.MONITORING.equals(serverSbt)) {
            String url = "t3://" + ip + ":" + port;
            ret = getManagedServerRmiObject(url, "MonitoringThreadManager");
        } else if (ServerSbtConstants.PUBLISHING.equals(serverSbt)) {
            String url = "t3://" + ip + ":" + port;
            ret = getManagedServerRmiObject(url, "PublishThreadManager");
        } else if (ServerSbtConstants.OPERATION.equals(serverSbt)) {
            String url = "t3://" + ip + ":" + port;
            ret = getManagedServerRmiObject(url, "OperationThreadManager");
        } else if (ServerSbtConstants.MEASUREMENT.equals(serverSbt)) {
            String url = "t3://" + ip + ":" + port;
            ret = getManagedServerRmiObject(url, "MeasurementThreadManager");
        }
        return ret;
    }

    /**
     * <p>[概 要] WebLogic RMI のスレッド監視機能のRMIオブジェクトを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param url 接続URL
     * @param bindName RMIバインド名
     * @return スレッド監視機能のRMIオブジェクト
     * @throws NamingException ネーミング例外
     */
    private IThreadRMI getManagedServerRmiObject(String url, String bindName) throws NamingException {
        InitialContext ic = RmiClientUtil.getInitialContext(url);
        return (IThreadRMI)ic.lookup(bindName);
    }

    /**
     * <p>[概 要] Java RMI のスレッド監視機能のRMIオブジェクトを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param url 接続URL
     * @return スレッド監視機能のRMIオブジェクト
     * @throws NotBoundException  バインドされていない場合
     * @throws RemoteException レジストリに接続できな場合
     * @throws MalformedURLException URLの形式が不正な場合
     */
    private IThreadRMI getUnManagedServerRmiObject(String url)
        throws MalformedURLException, RemoteException, NotBoundException {
        System.setSecurityManager(new RMISecurityManager());
        return (IThreadRMI)Naming.lookup(url);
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
        ThreadRmiClient client = new ThreadRmiClient();
        client.doMain(argv);
    }
}

/*
 * $Log: ThreadRmiClient.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

