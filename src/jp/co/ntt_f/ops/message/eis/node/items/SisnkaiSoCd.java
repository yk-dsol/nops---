package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractShortItem;

/**
 * <p>[概 要] 資産管理会社ＣＤ（装置）を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 資産管理会社ＣＤ（装置）は 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *  　　　　　明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽　秀樹
 */
public final class SisnkaiSoCd extends AbstractShortItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SisnkaiSoCd.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ＮＴＴ東日本を示す定数です。
     */
    private static final short FLG_EAST = (short)1;

    /**
     * ＮＴＴデータを示す定数です。
     */
    private static final short FLG_DATA = (short)2;

    /**
     * ＮＴＴＤｏＣｏＭｏを示す定数です。
     */
    private static final short FLG_DOCOMO = (short)3;

    /**
     * ＮＴＴファシリティーズを示す定数です。
     */
    private static final short FLG_FE = (short)4;

    /**
     * ＮＴＴコムウエアを示す定数です。
     */
    private static final short FLG_CW = (short)5;

    /**
     * ＮＴＴ西日本を示す定数です。
     */
    private static final short FLG_WEST = (short)6;

    /**
     * ＮＴＴ－ＣＯＭを示す定数です。
     */
    private static final short FLG_COM = (short)7;

    /**
     * ＮＴＴ－特殊を示す定数です。
     */
    private static final short FLG_SP = (short)8;

    /**
     * ＮＴＴ－ＭＥを示す定数です。
     */
    private static final short FLG_ME = (short)9;

    /**
     * ＮＴＴリースを示す定数です。
     */
    private static final short FLG_LEASE = (short)10;

    /**
     * ＮＴＴ国際電話を示す定数です。
     */
    private static final short FLG_INTERNATIONAL = (short)11;

    /**
     * ＮＴＴ宇宙を示す定数です。
     */
    private static final short FLG_COSMOS = (short)12;

    /**
     * Nullを示すインスタンスです。
     */
    public static final SisnkaiSoCd NULL = new SisnkaiSoCd();

    /**
     * ＮＴＴ東日本を示すインスタンスです。
     */
    public static final SisnkaiSoCd NTT_EAST = new SisnkaiSoCd(FLG_EAST);

    /**
     * ＮＴＴデータを示すインスタンスです。
     */
    public static final SisnkaiSoCd NTT_DATA = new SisnkaiSoCd(FLG_DATA);

    /**
     * ＮＴＴＤｏＣｏＭｏを示すインスタンスです。
     */
    public static final SisnkaiSoCd NTT_DOCOMO = new SisnkaiSoCd(FLG_DOCOMO);

    /**
     * ＮＴＴファシリティーズを示すインスタンスです。
     */
    public static final SisnkaiSoCd NTT_F = new SisnkaiSoCd(FLG_FE);

    /**
     * ＮＴＴコムウエアを示すインスタンスです。
     */
    public static final SisnkaiSoCd NTT_CW = new SisnkaiSoCd(FLG_CW);

    /**
     * ＮＴＴ西日本を示すインスタンスです。
     */
    public static final SisnkaiSoCd NTT_WEST = new SisnkaiSoCd(FLG_WEST);

    /**
     * ＮＴＴ－ＣＯＭを示すインスタンスです。
     */
    public static final SisnkaiSoCd NTT_COM = new SisnkaiSoCd(FLG_COM);

    /**
     * ＮＴＴ－特殊を示すインスタンスです。
     */
    public static final SisnkaiSoCd NTT_SP = new SisnkaiSoCd(FLG_SP);

    /**
     * ＮＴＴ－ＭＥを示すインスタンスです。
     */
    public static final SisnkaiSoCd NTT_ME = new SisnkaiSoCd(FLG_ME);

    /**
     * ＮＴＴリースを示すインスタンスです。
     */
    public static final SisnkaiSoCd NTT_LEASE = new SisnkaiSoCd(FLG_LEASE);

    /**
     * ＮＴＴ国際電話を示すインスタンスです。
     */
    public static final SisnkaiSoCd NTT_INTERNATIONAL = new SisnkaiSoCd(FLG_INTERNATIONAL);

    /**
     * ＮＴＴ宇宙を示すインスタンスです。
     */
    public static final SisnkaiSoCd NTT_COSMOS = new SisnkaiSoCd(FLG_COSMOS);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SisnkaiSoCd() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cd 資産管理会社ＣＤ
     */
    public SisnkaiSoCd(short cd) {
        super(cd);
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤがＮＴＴ東日本であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＮＴＴ東日本なら true、そうでなければ false
     */
    public boolean isNTTEast() {
        return (value == FLG_EAST);
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤがＮＴＴデータであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＮＴＴデータなら true、そうでなければ false
     */
    public boolean isNTTData() {
        return (value == FLG_DATA);
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤがＮＴＴＤｏＣｏＭｏであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＮＴＴＤｏＣｏＭｏなら true、そうでなければ false
     */
    public boolean isNTTDocomo() {
        return (value == FLG_DOCOMO);
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤがＮＴＴファシリティーズであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＮＴＴファシリティーズなら true、そうでなければ false
     */
    public boolean isNTTF() {
        return (value == FLG_FE);
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤがＮＴＴコムウエアであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＮＴＴコムウエアなら true、そうでなければ false
     */
    public boolean isNTTCw() {
        return (value == FLG_CW);
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤがＮＴＴ西日本であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＮＴＴ西日本なら true、そうでなければ false
     */
    public boolean isNTTWest() {
        return (value == FLG_WEST);
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤがＮＴＴ－ＣＯＭであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＮＴＴ－ＣＯＭなら true、そうでなければ false
     */
    public boolean isNTTCom() {
        return (value == FLG_COM);
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤがＮＴＴ－特殊であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＮＴＴ－特殊なら true、そうでなければ false
     */
    public boolean isNTTSp() {
        return (value == FLG_SP);
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤがＮＴＴ－ＭＥであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＮＴＴ－ＭＥなら true、そうでなければ false
     */
    public boolean isNTTMe() {
        return (value == FLG_ME);
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤがＮＴＴリースであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＮＴＴリースなら true、そうでなければ false
     */
    public boolean isNTTLease() {
        return (value == FLG_LEASE);
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤがＮＴＴ国際電話であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＮＴＴ国際電話なら true、そうでなければ false
     */
    public boolean isNTTInternational() {
        return (value == FLG_INTERNATIONAL);
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤがＮＴＴ宇宙であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＮＴＴ宇宙なら true、そうでなければ false
     */
    public boolean isNTTCosmos() {
        return (value == FLG_COSMOS);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return  new SisnkaiSoCd();
    }

}

/*
 * $Log: SisnkaiSoCd.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
