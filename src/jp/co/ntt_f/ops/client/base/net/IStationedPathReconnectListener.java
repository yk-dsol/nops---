package jp.co.ntt_f.ops.client.base.net;

import jp.co.ntt_f.ops.client.base.exception.ConnectException;


/**
 * <p>[概 要] 常駐パスの再接続通知を受けるためのインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public interface IStationedPathReconnectListener {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IStationedPathReconnectListener.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] 常駐パスの再接続通知イベントが発生すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 常駐パスの再接続時に通知されるイベント
     * @throws ConnectException 接続に失敗した場合
     */
    void stationedPathReconnected(IStationedPathReconnectEvent event) throws ConnectException;

}


/*
 * $Log: IStationedPathReconnectListener.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */