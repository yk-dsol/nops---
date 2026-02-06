package jp.co.ntt_f.ops.client.base.net;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 端末基盤で使用する常駐パスの再接続時に通知されるイベントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public final class BaseStationedPathReconnectEvent implements IStationedPathReconnectEvent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseStationedPathReconnectEvent.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 東西 OPC 再接続 CD です。
     */
    private int opcReconnectCd = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BaseStationedPathReconnectEvent() {
    }


    /**
     * <p>[概 要] 東西 OPC 再接続 CD を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西 OPC 再接続 CD
     */
    public int getOpcReconnectCd() {
        return opcReconnectCd;
    }


    /**
     * <p>[概 要] 東西 OPC 再接続 CD を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcReconnectCd 東西 OPC 再接続 CD
     */
    void setOpcReconnectCd(int newOpcReconnectCd) {
        this.opcReconnectCd = newOpcReconnectCd;
    }

}


/*
 * $Log: BaseStationedPathReconnectEvent.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */