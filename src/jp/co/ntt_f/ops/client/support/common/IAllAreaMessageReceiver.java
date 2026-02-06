package jp.co.ntt_f.ops.client.support.common;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;

/**
 * <p>[概 要] サーバへの問い合わせ結果を受け取るためのインターフェースです。</p>
 * <p>[詳 細] 東西全国の検索処理に対応したインターフェースです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 千葉 哲也
 */
public interface IAllAreaMessageReceiver {

    /**
     * 履歴情報格納変数です。
     */
    public static final String rcsid = "$Id: IAllAreaMessageReceiver.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] サーバからレスポンスメッセージを受け取ります。</p>
     * <p>[詳 細] 東西OPC（全国）対応用のインターフェースです。</p>
     * <p>[備 考] 特にありません。</p>
     * @param response レスポンスメッセージ前画面から受け取った画面間パラメータ
     */
    public void receiveMessage(ICsMessage[] response);

}

/*
 * $Log: IAllAreaMessageReceiver.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
