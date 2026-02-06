package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] 計測端子種別ＣＤを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 計測端子種別ＣＤは通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class KeisokutansisbtCd extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeisokutansisbtCd.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 一般の計測値を示す定数です。
     */
    private static final byte FLG_GENERAL = (byte)1;

    /**
     * 時間の計測値を示す定数です。
     */
    private static final byte FLG_TIME = (byte)2;

    /**
     * NULLオブジェクトです。
     */
    public static final KeisokutansisbtCd NULL = new KeisokutansisbtCd();

    /**
     * 一般の計測値を示すインスタンスです。
     */
    public static final KeisokutansisbtCd GENERAL = new KeisokutansisbtCd(FLG_GENERAL);

    /**
     * 時間の計測値を示すインスタンスです。
     */
    public static final KeisokutansisbtCd TIME = new KeisokutansisbtCd(FLG_TIME);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KeisokutansisbtCd() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cd 計測端子種別ＣＤ
     */
    public KeisokutansisbtCd(byte cd) {
        super(cd);
    }

    /**
     * <p>[概 要] 計測端子種別ＣＤが一般の計測値であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 一般の計測値なら true、そうでなければ false
     */
    public boolean isGeneral() {
        return (value == FLG_GENERAL);
    }

    /**
     * <p>[概 要] 計測端子種別ＣＤが時間の計測値であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間の計測値なら true、そうでなければ false
     */
    public boolean isTime() {
        return (value == FLG_TIME);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new KeisokutansisbtCd();
    }

}

/*
 * $Log: KeisokutansisbtCd.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */