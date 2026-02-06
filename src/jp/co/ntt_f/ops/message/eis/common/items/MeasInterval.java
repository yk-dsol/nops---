package jp.co.ntt_f.ops.message.eis.common.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractShortItem;

/**
 * <p>[概 要] 計測間隔を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class MeasInterval extends AbstractShortItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasInterval.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Null オブジェクトです。
     */
    public static final MeasInterval NULL = new MeasInterval();

    /**
     * 計測間隔の係数です。
     */
    private static final short PERIOD_FACTOR = (short)30;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MeasInterval() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param measInterval 計測間隔
     */
    public MeasInterval(short measInterval) {
        super(measInterval);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new MeasInterval();
    }

    /**
     * <p>[概 要] 内部で保有する値の妥当性を検証します。</p>
     * <p>[詳 細] 0 以下、または 30 の倍数でない場合は不正な値とします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正しい値なら true、そうでなければ false
     */
    public boolean isValid() {
        if ((value <= 0) || (value % PERIOD_FACTOR != 0)) {
            return false;
        }
        return true;
    }
}

/*
 * $Log: MeasInterval.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
