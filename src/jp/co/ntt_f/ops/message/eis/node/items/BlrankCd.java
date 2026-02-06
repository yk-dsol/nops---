package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] ビルランクＣＤを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] ビルランクＣＤは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class BlrankCd extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BlrankCd.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Null オブジェクトです。
     */
    public static final BlrankCd NULL = new BlrankCd();

    /**
     * 最重要を示す変数です。
     */
    private static final byte FLG_MOST = (byte)0;

    /**
     * 重要を示す変数です。
     */
    private static final byte FLG_MAIN = (byte)1;

    /**
     * 標準を示す変数です。
     */
    private static final byte FLG_AVE = (byte)2;

    /**
     * 最重要を示すインスタンスです。
     */
    public static final BlrankCd MOST_MAIN = new BlrankCd(FLG_MOST);

    /**
     * 重要を示すインスタンスです。
     */
    public static final BlrankCd MAIN = new BlrankCd(FLG_MAIN);

    /**
     * 標準を示すインスタンスです。
     */
    public static final BlrankCd AVERAGE = new BlrankCd(FLG_AVE);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BlrankCd() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cd ビルランクＣＤ
     */
    public BlrankCd(byte cd) {
        super(cd);
    }

    /**
     * <p>[概 要] ビルランクＣＤが最重要であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最重要なら true、そうでなければ false
     */
    public boolean isMostMain() {
        return (value == FLG_MOST);
    }

    /**
     * <p>[概 要] ビルランクＣＤが重要であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 重要なら true、そうでなければ false
     */
    public boolean isMain() {
        return (value == FLG_MAIN);
    }

    /**
     * <p>[概 要] ビルランクＣＤが標準であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 標準なら true、そうでなければ false
     */
    public boolean isAverage() {
        return (value == FLG_AVE);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new BlrankCd();
    }

}

/*
 * $Log: BlrankCd.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
