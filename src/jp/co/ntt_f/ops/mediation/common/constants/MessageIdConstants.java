package jp.co.ntt_f.ops.mediation.common.constants;

/**
 * <p>[概 要] 通信サーバで設定するメッセージＩＤの定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class MessageIdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MessageIdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 地気電文を表すＩＤです。
     */
    public static final String GROUND = "DA0101";

    /**
     * 計測しきい値逸脱電文を表すＩＤです。
     */
    public static final String MEAS_THRHLD = "DA0103";

    /**
     * 基盤委譲電文を表すＩＤです。
     */
    public static final String SUBSTRT = "DA0105";

    /**
     * ＭＵＲＥ通信異常電文を表すＩＤです。
     */
    public static final String MURE_COMM = "DA0107";

    /**
     * ＲＥ通信異常電文を表すＩＤです。
     */
    public static final String RE_COMM = "DA0108";

    /**
     * ＵＮＩＴ通信異常電文を表すＩＤです。
     */
    public static final String UNIT_COMM = "DA0109";

    /**
     * 簡易ＲＥ地気変化電文を表すＩＤです。
     */
    public static final String BKUP_RE = "DA0110";

    /**
     * 業務規制電文を表すＩＤです。
     */
    public static final String REGULATION = "DA0118";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] インスタンス生成不可です。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private MessageIdConstants() {
    }

}

/*
 * $Log: MessageIdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */