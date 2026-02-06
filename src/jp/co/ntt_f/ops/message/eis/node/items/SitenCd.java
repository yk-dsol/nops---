package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractShortItem;

/**
 * <p>[概 要] ブロック支店ＣＤを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] ブロック支店ＣＤは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class SitenCd extends AbstractShortItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SitenCd.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 首都圏を示す定数です。
     */
    private static final short FLG_SYUTOKEN = (short)1;

    /**
     * 東海を示す定数です。
     */
    private static final short FLG_TOKAI = (short)3;

    /**
     * 関西を示す定数です。
     */
    private static final short FLG_KANSAI = (short)5;

    /**
     * 中国を示す定数です。
     */
    private static final short FLG_TYUGOKU = (short)6;

    /**
     * 九州を示す定数です。
     */
    private static final short FLG_KYUSYU = (short)8;

    /**
     * 東北を示す定数です。
     */
    private static final short FLG_TOHOKU = (short)9;

    /**
     * 北海道を示す定数です。
     */
    private static final short FLG_HOKKAIDO = (short)10;

    /**
     * 営業本部を示す定数です。
     */
    private static final short FLG_HEAD_OFFICE = (short)12;

    /**
     * Null オブジェクトです。
     */
    public static final SitenCd NULL = new SitenCd();

    /**
     * 首都圏を示すインスタンスです。
     */
    public static final SitenCd SYUTOKEN = new SitenCd(FLG_SYUTOKEN);

    /**
     * 東海を示すインスタンスです。
     */
    public static final SitenCd TOKAI = new SitenCd(FLG_TOKAI);

    /**
     * 関西を示すインスタンスです。
     */
    public static final SitenCd KANSAI = new SitenCd(FLG_KANSAI);

    /**
     * 中国を示すインスタンスです。
     */
    public static final SitenCd TYUGOKU = new SitenCd(FLG_TYUGOKU);

    /**
     * 九州を示すインスタンスです。
     */
    public static final SitenCd KYUSYU = new SitenCd(FLG_KYUSYU);

    /**
     * 東北を示すインスタンスです。
     */
    public static final SitenCd TOHOKU = new SitenCd(FLG_TOHOKU);

    /**
     * 北海道を示すインスタンスです。
     */
    public static final SitenCd HOKKAIDO = new SitenCd(FLG_HOKKAIDO);

    /**
     * 営業本部を示すインスタンスです。
     */
    public static final SitenCd SALES_HEAD_OFFICE = new SitenCd(FLG_HEAD_OFFICE);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SitenCd() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cd 地気端子種別ＣＤ
     */
    public SitenCd(short cd) {
        super(cd);
    }

    /**
     * <p>[概 要] ブロック支店ＣＤが首都圏であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 首都圏なら true、そうでなければ false
     */
    public boolean isSyutoken() {
        return (value == FLG_SYUTOKEN);
    }

    /**
     * <p>[概 要] ブロック支店ＣＤが東海であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東海なら true、そうでなければ false
     */
    public boolean isTokai() {
        return (value == FLG_TOKAI);
    }

    /**
     * <p>[概 要] ブロック支店ＣＤが関西であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関西なら true、そうでなければ false
     */
    public boolean isKansai() {
        return (value == FLG_KANSAI);
    }

    /**
     * <p>[概 要] ブロック支店ＣＤが中国であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 中国なら true、そうでなければ false
     */
    public boolean isTyugoku() {
        return (value == FLG_TYUGOKU);
    }

    /**
     * <p>[概 要] ブロック支店ＣＤが九州であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 九州なら true、そうでなければ false
     */
    public boolean isKyusyu() {
        return (value == FLG_KYUSYU);
    }

    /**
     * <p>[概 要] ブロック支店ＣＤが東北であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東北なら true、そうでなければ false
     */
    public boolean isTohoku() {
        return (value == FLG_TOHOKU);
    }

    /**
     * <p>[概 要] ブロック支店ＣＤが北海道であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 北海道なら true、そうでなければ false
     */
    public boolean isHokkaido() {
        return (value == FLG_HOKKAIDO);
    }

    /**
     * <p>[概 要] ブロック支店ＣＤが営業本部であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 営業本部なら true、そうでなければ false
     */
    public boolean isSalesHeadOffice() {
        return (value == FLG_HEAD_OFFICE);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new SitenCd();
    }

}

/*
 * $Log: SitenCd.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */