package jp.co.ntt_f.ops.client.base.net;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 端末基盤で使用する常駐パスの切断時に通知されるイベントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public final class BaseStationedPathDisconnectEvent implements IStationedPathDisconnectEvent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseStationedPathDisconnectEvent.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 東西 OPC 切断 CD です。
     */
    private int opcDisconnectCd = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BaseStationedPathDisconnectEvent() {
    }


    /**
     * <p>[概 要] 東西 OPC 切断 CD を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西 OPC 切断 CD
     */
    public int getOpcDisconnectCd() {
        return opcDisconnectCd;
    }


    /**
     * <p>[概 要] 東西 OPC 切断 CD を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcDisconnectCd 東西 OPC 切断 CD
     */
    void setOpcDisconnectCd(int newOpcDisconnectCd) {
        this.opcDisconnectCd = newOpcDisconnectCd;
    }

}


/*
 * $Log: BaseStationedPathDisconnectEvent.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */