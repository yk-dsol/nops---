package jp.co.ntt_f.ops.client.base.net;

import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;


/**
 * <p>[概 要] 常駐パスの切断時に通知されるイベントのインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public interface IStationedPathDisconnectEvent {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IStationedPathDisconnectEvent.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 東西 OPC 切断 CD が「東」であることを示します。
     */
    int DISCONNECT_EAST = OpsSbtCdConstants.EAST;

    /**
     * 東西 OPC 切断 CD が「西」であることを示します。
     */
    int DISCONNECT_WEST = OpsSbtCdConstants.WEST;


    /**
     * <p>[概 要] 東西 OPC 切断 CD を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西 OPC 切断 CD
     */
    int getOpcDisconnectCd();

}


/*
 * $Log: IStationedPathDisconnectEvent.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */