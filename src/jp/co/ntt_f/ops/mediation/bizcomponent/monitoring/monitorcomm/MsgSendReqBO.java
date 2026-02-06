package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.monitorcomm;

import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視サーバへの電文送信依頼を表現します。</p>
 * <p>[詳 細] 対監視サーバの電文送信依頼処理において作成されます。
 *            コンテキストに直接にはマッピングされません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/06/27 CWK2-0187 PT2 対応。
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2006/06/27 津崎 真一 CWK2-0187 PT2 故障対応
 */

// CWK2-0187 PT2 修正行
//final class MsgSendReqBO implements IBusinessObject {
public final class MsgSendReqBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MsgSendReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 送信元IPアドレスです。
     */
    private String senderIpAddress;

    /**
     * 送信依頼されている電文です。
     */
    private AbstractNodeMessage nodeMessage = null;

    /**
     * Null オブジェクトです。
     */
    public static final MsgSendReqBO NULL = new MsgSendReqBO();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MsgSendReqBO() {
        super();
    }

    /**
     * <p>[概 要] 送信元IPアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return senderIpAddress 送信元IPアドレス
     */
    public String getSenderIpAddress() {
        return senderIpAddress;
    }

    /**
     * <p>[概 要] 送信元IPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSenderIpAddress 送信元IPアドレス
     */
    public void setSenderIpAddress(String newSenderIpAddress) {
        this.senderIpAddress = newSenderIpAddress;
    }

    /**
     * <p>[概 要] 送信依頼電文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return nodeMessage 送信依頼電文
     */
    public AbstractNodeMessage getNodeMessage() {
        return nodeMessage;
    }

    /**
     * <p>[概 要] 送信依頼電文を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNodeMessage 送信依頼電文
     */
    public void setNodeMessage(AbstractNodeMessage newNodeMessage) {
        this.nodeMessage = newNodeMessage;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("MsgSendReqBO = [");
        sb.append("senderIpAddress = ");
        sb.append(senderIpAddress);
        sb.append(", nodeMessage = [");
        sb.append(nodeMessage.toString());
        sb.append("]");

        return new String(sb);
    }

}

/*
 * $Log: MsgSendReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
