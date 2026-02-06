package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] 放電中マスクフラグを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 放電中マスクフラグは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class HoudenFlg extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HoudenFlg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 放電マスク対象外を示す変数です。
     */
    private static final byte FLG_NON = (byte)0;

    /**
     * 放電マスク中を示す変数です。
     */
    private static final byte FLG_MASK = (byte)1;

    /**
     * 放電マスク対象外を示す値です。
     */
    public static final HoudenFlg NON_CORRESPOND = new HoudenFlg(FLG_NON);

    /**
     * 放電マスク中を示す値です。
     */
    public static final HoudenFlg MASK = new HoudenFlg(FLG_MASK);

    /**
     * Null オブジェクトです。
     */
    public static final HoudenFlg NULL = new HoudenFlg();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public HoudenFlg() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg 放電中マスクフラグ
     */
    public HoudenFlg(byte flg) {
        super(flg);
    }

    /**
     * <p>[概 要] 放電マスク対象外であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電マスク対象外なら true、そうでなければ false
     */
    public boolean isNonCorrespond() {
        return (value == FLG_NON);
    }

    /**
     * <p>[概 要] 放電マスク中であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電マスク中なら true、そうでなければ false
     */
    public boolean isMask() {
        return (value == FLG_MASK);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new HoudenFlg();
    }

}

/*
 * $Log: HoudenFlg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
