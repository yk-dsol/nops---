package jp.co.ntt_f.ops.message.eis.mure.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractShortItem;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;

/**
 * <p>[概 要] 計測端子番号を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class MeasTermNo extends AbstractShortItem implements IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasTermNo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 計測端子番号の最小値です。
     */
    private static final int MIN = 1;

    /**
     * 計測端子番号の最大値です。
     */
    private static final int MAX = 288;

    /**
     * Null オブジェクトです。
     */
    public static final MeasTermNo NULL = new MeasTermNo();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MeasTermNo() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param measTermNo 計測端子番号
     */
    public MeasTermNo(short measTermNo) {
        super(measTermNo);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new MeasTermNo();
    }

    /**
     * <p>[概 要] 計測端子番号が範囲内であるか判定します</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 範囲内なら true、範囲外なら false
     * @see jp.co.ntt_f.ops.base.message.eis.IValidatable#isValid()
     */
    public boolean isValid() {
        return (value >= MIN && value <= MAX);
    }

}

/*
 * $Log: MeasTermNo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
