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
public final class SNMPErrStatConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPErrStatConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * SNMP処理結果正常を表します。
     */
    public static final String NOMAL = "0";

    /**
     * SNMP処理結果ＰＤＵサイズエラーを表します。
     */
    public static final String PDUSIZE = "1";

    /**
     * SNMP処理結オブジェクト存在エラーを表します。
     */
    public static final String OBJ = "2";

    /**
     * SNMP処理結未定義エラーを表します。
     */
    public static final String NOCONST = "4";

    /**
     * SNMP処理結定義されないエラーを表します。
     */
    public static final String NOCONSTERR = "5";

    /**
     * SNMP処理結果通信異常を表します。
     */
    public static final String ERROR = "7";

    /**
     * SNMP処理結果バージョンエラーを表します。
     */
    public static final String VERERR = "8";

    /**
     * SNMP処理結果例外エラーを表します。
     */
    public static final String EXCERR = "9";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] インスタンス生成不可です。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private SNMPErrStatConstants() {
    }

}

/*
 * $Log: SNMPErrStatConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */