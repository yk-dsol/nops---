package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect;


/**
 * <p>[概 要] ＳＮＭＰ装置接続応答情報インターフェイスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/29 III-V1-5-8 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 兼子 英明
 * @author 2017/06/29 陳 ろ III-V1-5-8 変更
 */

public final class SNMPInfoCollectMessage {

    /**
     * 履歴情報格納変数です。
     */
    public static final String rcsid = "$Id: SNMPInfoCollectMessage.java,v 1.2 2017/07/04 07:50:36 chin Exp $";

    /**
     * コンテキストからレスポンス情報を取得するためのキーです。
     */
    public static final String RESPONSE_MESSAGE_KEY = "SNMP_RESPONSE_MESSAGE";

    // III-V1-5-8 追加行
    /**
     * コンテキストからレスポンス情報を取得するためのキーです。
     */
    public static final String REQUEST_MESSAGE_KEY = "SNMP_REQUEST_MESSAGE";
}

/*
 * $Log: SNMPInfoCollectMessage.java,v $
 * Revision 1.2  2017/07/04 07:50:36  chin
 * III-V1-5-8 変更 コーディング完了
 *
 */