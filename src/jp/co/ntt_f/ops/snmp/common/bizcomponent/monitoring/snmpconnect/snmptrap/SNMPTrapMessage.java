package jp.co.ntt_f.ops.snmp.common.bizcomponent.monitoring.snmpconnect.snmptrap;


/**
 * <p>[概 要] ＳＮＭＰＴｒａｐ電文インターフェイスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */

public final class SNMPTrapMessage  {

    /**
     * 履歴情報格納変数です。
     */
    public static final String rcsid = "$Id: SNMPTrapMessage.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * コンテキストからＴｒａｐ情報を取得するためのキーです。
     */
    public static final String RESPONSE_MESSAGE_KEY = "TRAP_RESPONSE_MESSAGE";

    /**
     * コンテキストからサーバ情報を取得するためのキーです。
     */
    public static final String COMMSERVERINFO_MESSAGE_KEY = "TRAP_COMMSERVERINFO_MESSAGE";

    /**
     * コンテキストから簡易ＲＥ情報を取得するためのキーです。
     */
    public static final String BACKUPREEQUIPINFO_MESSAGE_KEY = "TRAP_BACKUPREEQUIPINFO_MESSAGE";

    /**
     * コンテキストからＳＮＭＰ情報を取得するためのキーです。
     */
    public static final String SNMPEQUIPINFO_MESSAGE_KEY = "TRAP_SNMPEQUIPINFO_MESSAGE";

}

/*
 * $Log: SNMPTrapMessage.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */