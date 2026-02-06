package jp.co.ntt_f.ops.base.services.control;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.management.MBeanServer;
import javax.management.MBeanServerConnection;
import javax.management.ObjectName;
import javax.naming.Context;
import javax.naming.InitialContext;
//III-V1-4 対応 追加開始
import javax.naming.NamingException;
//III-V1-4 対応 追加終了

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;

/**
 * <p>[概 要] 計測情報収集サーバ完了待機処理を行います。</p>
 * <p>[詳 細] WebLogicのJMXを用いて、JMSキューに貯まっているメッセージ数が
 *            0になっていることをチェックします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] 2012/03/23 II-V1-5-2 新規。
 *            2017/06/15 III-V1-4 対応。</p>
 * <p>Copyright(c) 2012,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 2012/03/23 林 範そく 初版
 * @author 2017/06/15 小池 弘幸 III-V1-4 変更
 */
public final class JMSQueueFinalizer implements IRaspberryFinalizer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: JMSQueueFinalizer.java,v 1.2 2017/06/20 04:33:10 h-koike Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測情報収集サーバ完了待機処理";

    /**
     * チェック対象のJMSキュー名をパラメータマップから取得するためのキーです。
     */
    private static final String JMS_QUEUE_NAME = "JMS_QUEUE_NAME";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(JMSQueueFinalizer.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public JMSQueueFinalizer() {
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 詳細はクラス説明を参照して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param args 終了処理に与えられたパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 終了処理の実行に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {

        // パラメータマップからチェック対象のJMSキュー名を取得します。
        List queueNameList = getJMSQueueName(args);

        //III-V1-4 対応 追加開始
        Context context = null;
        //III-V1-4 対応 追加終了
        try {
            //III-V1-4 対応 変更開始
            //Context context = new InitialContext();
            context = new InitialContext();
            //III-V1-4 対応 変更終了
            MBeanServerConnection connection =
                                    (MBeanServer) context.lookup(
                                                            "java:comp/env/jmx/runtime");

            // 計測サーバ内のJMSキューを取得します。
            ObjectName[] svQueues = getServerJMSQueues(connection);
            Map svQueueMap = getServerQueueMap(connection, svQueues);

            int paramSize = queueNameList.size();
            for (int i = 0; i < paramSize; i++) {
                String paramQueueName = (String) queueNameList.get(i);

                if (MHH.isDebug()) {
                    MHH.debug(FUNCTION_NAME
                                    + " チェック対象JMSキュー名 : " + paramQueueName);
                }

                ObjectName queueObjectName = (ObjectName) svQueueMap.get(paramQueueName);
                if (queueObjectName == null) {
                    // チェック対象キューが計測サーバに存在しない場合の処理です。
                    if (MHH.isDebug()) {
                        MHH.debug(FUNCTION_NAME
                                    + " チェック対象JMSキューがありません : "
                                    + paramQueueName);
                    }
                    continue;
                }

                int messageCount = 0;
                while (true) {
                    // チェック対象のJMSキュー内の残存メッセージ数を取得します。
                    messageCount = ((Long) connection.getAttribute(
                                    queueObjectName, "MessagesPendingCount")).intValue();

                    if (MHH.isDebug()) {
                        MHH.debug(FUNCTION_NAME + " 残存メッセージ数 : " + messageCount);
                    }

                    if (messageCount == 0) {
                        break;
                    } else {
                        // JMSキュー内の残存メッセージがある場合は、1秒待機します。
                        Thread.sleep(1000);
                    }
                }
            }
        } catch (Exception e) {
            throw new ComwareAppInitFinException(e, "JMSQueue get error of finalize.");
        //III-V1-4 対応 追加開始
        } finally {
            if(context != null) {
                try {
                    context.close();
                } catch (NamingException e) {
                }
            }
        //III-V1-4 対応 追加開始
        }

    }

    /**
     * <p>[概 要] 計測サーバ内のJMSキュー名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param connection MBeanServerコネクション
     * @throws Exception 計測サーバ内のJMSキューオブジェクト名取得に失敗した場合
     * @return 計測サーバ内のJMSキューオブジェクト名配列
     */
    private ObjectName[] getServerJMSQueues(MBeanServerConnection connection)
        throws Exception {

        ObjectName service =
            new ObjectName(
                "com.bea:Name=RuntimeService,"
                + "Type=weblogic.management.mbeanservers.runtime.RuntimeServiceMBean");
        ObjectName serverRuntime =
            (ObjectName) connection.getAttribute(service, "ServerRuntime");
        ObjectName jmsRuntime =
            (ObjectName) connection.getAttribute(serverRuntime, "JMSRuntime");
        ObjectName[] jmsServers =
            (ObjectName[]) connection.getAttribute(jmsRuntime, "JMSServers");
        ObjectName[] svQueues =
            (ObjectName[]) connection.getAttribute(jmsServers[0], "Destinations");

        return svQueues;
    }

    /**
     * <p>[概 要] 計測サーバ内のJMSキュー情報を格納したMAPを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param connection MBeanServerコネクション
     * @param svQueues 計測サーバ内のJMSキュー
     * @throws Exception JMSキュー名取得に失敗した場合
     * @return 計測サーバJMSキュー情報マップ キー:JMSキュー名、バリュー:JMSキュー
     */
    private Map getServerQueueMap(MBeanServerConnection connection, ObjectName[] svQueues)
        throws Exception {

        Map svQueueMap = new HashMap();
        int queueCount = svQueues.length;
        for (int i = 0; i < queueCount; i++) {
            String queueNameWithModule =
                                    (String) connection.getAttribute(svQueues[i], "Name");
            String queueName =
                    queueNameWithModule.substring(queueNameWithModule.indexOf("!") + 1);
            svQueueMap.put(queueName, svQueues[i]);
        }

        return svQueueMap;
    }

    /**
     * <p>[概 要] パラメータマップからJMSキュー名を格納したリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に与えられたパラメータを格納した Hashtable
     * @return チェック対象のJMSキュー名を格納したリスト
     */
    private List getJMSQueueName(Hashtable args) {

        List queueNameList = new ArrayList();
        Iterator paramIter = args.keySet().iterator();
        while (paramIter.hasNext()) {
            String key = (String) paramIter.next();
            if (key.startsWith(JMS_QUEUE_NAME)) {
                String jmsQueue = (String) args.get(key);
                if (!jmsQueue.isEmpty()) {
                    // パラメータからJMSキュー名を取得します。
                    String jmsQueueName = jmsQueue.substring(jmsQueue.indexOf("/") + 1);
                    queueNameList.add(jmsQueueName);
                }
            }
        }

        return queueNameList;
    }
}

/*
 * $Log: JMSQueueFinalizer.java,v $
 * Revision 1.2  2017/06/20 04:33:10  h-koike
 * III-V1-4 APポーティング：コーディング完了
 *
 */
