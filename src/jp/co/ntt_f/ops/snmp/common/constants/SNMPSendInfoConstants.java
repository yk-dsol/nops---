package jp.co.ntt_f.ops.snmp.common.constants;

/**
 * <p>[概 要] ＳＮＭＰの送信情報の定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public final class SNMPSendInfoConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPSendInfoConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * SNMP用 Communityを表します。
     */
    public static final String COMMUNITY = "snmpro";

    /**
     * SIRU用 Communityを表します。
     */
    public static final String SIRU_COMMUNITY = "siruro";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] インスタンス生成不可です。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private SNMPSendInfoConstants() {
    }

}

/*
 * $Log: SNMPSendInfoConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
