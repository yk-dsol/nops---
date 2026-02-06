package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] 停電マスクフラグを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 停電マスクフラグは通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class TidenMskFlg extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TidenMskFlg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 抑止対象外を示す変数です。
     */
    private static final byte FLG_NON = (byte)0;

    /**
     * 抑止対象を示す変数です。
     */
    private static final byte FLG_TARGET = (byte)1;

    /**
     * 解除するを示す変数です。
     */
    private static final byte FLG_RELEASE = (byte)2;

    /**
     * Null オブジェクトです。
     */
    public static final TidenMskFlg NULL = new TidenMskFlg();

    /**
     * 抑止対象外を示すインスタンスです。
     */
    public static final TidenMskFlg NONTARGET = new TidenMskFlg(FLG_NON);

    /**
     * 抑止対象を示すインスタンスです。
     */
    public static final TidenMskFlg TARGET = new TidenMskFlg(FLG_TARGET);

    /**
     * 解除するを示すインスタンスです。
     */
    public static final TidenMskFlg RELEASE = new TidenMskFlg(FLG_RELEASE);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TidenMskFlg() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg 停電マスクフラグ
     */
    public TidenMskFlg(byte flg) {
        super(flg);
    }

    /**
     * <p>[概 要] 抑止対象外であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 抑止対象外なら true、そうでなければ false
     */
    public boolean isNonTarget() {
        return (value == FLG_NON);
    }

    /**
     * <p>[概 要] 抑止対象であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 抑止対象なら true、そうでなければ false
     */
    public boolean isTarget() {
        return (value == FLG_TARGET);
    }


    /**
     * <p>[概 要] 解除であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 解除なら true、そうでなければ false
     */
    public boolean isRelease() {
        return (value == FLG_RELEASE);
    }


    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new TidenMskFlg();
    }

}

/*
 * $Log: TidenMskFlg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
