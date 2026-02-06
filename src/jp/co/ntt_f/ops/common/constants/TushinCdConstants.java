package jp.co.ntt_f.ops.common.constants;;

/**
 * <p>[概 要] 通信異常ＣＤの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変－このクラスのインスタンスは定数として扱えます。
 *            外部での同期の必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class TushinCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TushinCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * センタ接続装置通信異常を表現する定数です。
     */
    public static final short MURE_COMM_TRBL = 1;

    /**
     * ＲＥ通信異常を表現する定数です。
     */
    public static final short RE_COMM_TRBL = 2;

    /**
     * Ｓ／Ｌ－Ｕ通信異常を表現する定数です。
     */
    public static final short SLU_COMM_TRBL = 3;

    /**
     * Ｍ／Ｌ－Ｕ通信異常を表現する定数です。
     */
    public static final short MLU_COMM_TRBL = 4;

    /**
     * ＦＵ通信異常を表現する定数です。
     */
    public static final short FU_COMM_TRBL = 5;

    /**
     * 設備通信異常を表現する定数です。
     */
    public static final short SI_COMM_TRBL = 6;

    /**
     * ＳＮＭＰ設備通信異常を表現する定数です。
     */
    public static final short SNMP_COMM_TRBL = 7;

    /**
     * Ｂ系通信異常を表現する定数です。
     */
    public static final short BKUP_COMM_TRBL = 8;

    /**
     * 業務規制を表現する定数です。
     */
    public static final short RGLT = 9;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TushinCdConstants() {
    }

}

/*
 * $Log: TushinCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */