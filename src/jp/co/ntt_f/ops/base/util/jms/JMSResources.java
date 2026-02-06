package jp.co.ntt_f.ops.base.util.jms;

import javax.jms.Queue;
import javax.jms.QueueConnectionFactory;

/**
 * <p>[概 要] JMS キューへのメッセージ送信で必要となるリソースを格納します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
final class JMSResources {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: JMSResources.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * JMS 接続ファクトリです。
     */
    private QueueConnectionFactory connectionFactory;

    /**
     * JMS キューです。
     */
    private Queue queue;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からのインスタンス生成を禁止します。</p>
     * @param newConnectionFactory JMS 接続ファクトリ
     * @param newQueue JMS キュー
     */
    JMSResources(
        QueueConnectionFactory newConnectionFactory,
        Queue newQueue
    ) {

        connectionFactory = newConnectionFactory;
        queue = newQueue;

    }

    /**
     * <p>[概 要] JMS 接続ファクトリを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return JMS 接続ファクトリ
     */
    QueueConnectionFactory getConnectionFactory() {
        return connectionFactory;
    }

    /**
     * <p>[概 要] JMS キューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return JMS キュー
     */
    Queue getQueue() {
        return queue;
    }

}

/*
 * $Log: JMSResources.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
