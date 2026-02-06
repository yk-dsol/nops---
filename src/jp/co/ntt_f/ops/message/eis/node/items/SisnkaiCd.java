package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractShortItem;

/**
 * <p>[概 要] 資産管理会社ＣＤを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 資産管理会社ＣＤは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class SisnkaiCd extends AbstractShortItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SisnkaiCd.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ＮＴＴ東日本を示す定数です。
     */
    private static final short FLG_EAST = (short)1;

    /**
     * ＮＴＴＤｏＣｏＭｏを示す定数です。
     */
    private static final short FLG_DOCOMO = (short)2;

    /**
     * ＮＴＴデータを示す定数です。
     */
    private static final short FLG_DATA = (short)3;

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
     * Nullを示すインスタンスです。
     */
    public static final SisnkaiCd NULL = new SisnkaiCd();

    /**
     * ＮＴＴ東日本を示すインスタンスです。
     */
    public static final SisnkaiCd NTT_EAST = new SisnkaiCd(FLG_EAST);

    /**
     * ＮＴＴＤｏＣｏＭｏを示すインスタンスです。
     */
    public static final SisnkaiCd NTT_DOCOMO = new SisnkaiCd(FLG_DOCOMO);

    /**
     * ＮＴＴデータを示すインスタンスです。
     */
    public static final SisnkaiCd NTT_DATA = new SisnkaiCd(FLG_DATA);

    /**
     * ＮＴＴファシリティーズを示すインスタンスです。
     */
    public static final SisnkaiCd NTT_F = new SisnkaiCd(FLG_FE);

    /**
     * ＮＴＴコムウエアを示すインスタンスです。
     */
    public static final SisnkaiCd NTT_CW = new SisnkaiCd(FLG_CW);

    /**
     * ＮＴＴ西日本を示すインスタンスです。
     */
    public static final SisnkaiCd NTT_WEST = new SisnkaiCd(FLG_WEST);

    /**
     * ＮＴＴ－ＣＯＭを示すインスタンスです。
     */
    public static final SisnkaiCd NTT_COM = new SisnkaiCd(FLG_COM);

    /**
     * ＮＴＴ－特殊を示すインスタンスです。
     */
    public static final SisnkaiCd NTT_SP = new SisnkaiCd(FLG_SP);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SisnkaiCd() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cd 資産管理会社ＣＤ
     */
    public SisnkaiCd(short cd) {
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
     * <p>[概 要] 資産管理会社ＣＤがＮＴＴＤｏＣｏＭｏであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＮＴＴＤｏＣｏＭｏなら true、そうでなければ false
     */
    public boolean isNTTDocomo() {
        return (value == FLG_DOCOMO);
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
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return  new SisnkaiCd();
    }

}

/*
 * $Log: SisnkaiCd.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
