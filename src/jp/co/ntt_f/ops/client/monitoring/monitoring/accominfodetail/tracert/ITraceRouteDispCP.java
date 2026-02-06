package jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.tracert;

/**
 * <p>[概 要] 通信状況確認画面への画面間パラメータを表現するインターフェースです。</p>
 * <p>[詳 細] 通信状況確認画面へ値を渡すためのインターフェースクラスです。</p>
 * <p>[備 考] 各項目の値は収容情報詳細を呼ぶ側で設定を行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 安田 貴彦
 */
public interface ITraceRouteDispCP {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ITraceRouteDispCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] IPアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IPアドレス
     */
    public String getA050101ipAddress();
}

/*
 * $Log: ITraceRouteDispCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
