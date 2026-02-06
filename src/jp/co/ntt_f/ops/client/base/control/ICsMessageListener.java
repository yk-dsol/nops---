package jp.co.ntt_f.ops.client.base.control;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;


/**
 * <p>[概 要] サーバからのメッセージ受信通知を受けるためのインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public interface ICsMessageListener {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ICsMessageListener.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message サーバから受信したメッセージ
     */
    void csMessageArrived(ICsMessage message);

}


/*
 * $Log: ICsMessageListener.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */