package jp.co.ntt_f.ops.operation.bizcomponent.datareflect.monitoringcomm.monitoringcomm;

import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視サーバ送信用電文格納クラスです。</p>
 * <p>[詳 細] 送信先IPアドレスと送信電文を管理します。。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/29 CWK2-0258SI4 対応により追加。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/05/29 西田 淳 初版
 */
public final class MsgSendMonitoringBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MsgSendMonitoringBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視サーバ送信用電文管理クラスリスト格納キーです。
     */
    static final String MSG_SEND_MONITORING_BO_LIST_KEY = "MSG_SEND_MONITORING_BO_KEY";

    /**
     * 電文送信先ＩＰアドレスです。
     */
    private String destinationIpAddress = null;

    /**
     * ノード間通信電文です。
     */
    private AbstractNodeMessage nodeMessage = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MsgSendMonitoringBO() {
    }

    /**
     * <p>[概 要] 電文送信先ＩＰアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電文送信先ＩＰアドレス
     */
    public String getDestinationIpAddress() {
        return destinationIpAddress;
    }

    /**
     * <p>[概 要] 電文送信先ＩＰアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDestinationIpAddress 電文送信先ＩＰアドレス
     */
    public void setDestinationIpAddress(String newDestinationIpAddress) {
        destinationIpAddress = newDestinationIpAddress;
    }

    /**
     * <p>[概 要] ノード間通信電文を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ノード間通信電文
     */
    public AbstractNodeMessage getNodeMessage() {
        return nodeMessage;
    }

    /**
     * <p>[概 要] ノード間通信電文を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNodeMessage ノード間通信電文
     */
    public void setNodeMessage(AbstractNodeMessage newNodeMessage) {
        nodeMessage = newNodeMessage;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer("");
        sb.append("destinationIpAddress = ");
        sb.append(destinationIpAddress);
        sb.append(", nodeMessage = ");
        sb.append(nodeMessage);
        return sb.toString();
    }

}

/*
 * $Log: MsgSendMonitoringBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
