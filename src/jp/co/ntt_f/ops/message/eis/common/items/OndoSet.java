package jp.co.ntt_f.ops.message.eis.common.items;

import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractSingleByteStringItem;

/**
 * <p>[概 要] 温度設定値を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public final class OndoSet extends AbstractSingleByteStringItem implements IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OndoSet.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * バイト配列のサイズです。
     */
    private static final int SIZE = 3;

    /**
     * 温度設定値の最大値です。
     */
    private static final int MAX = 550;

    /**
     * 温度設定値の最小値です。
     */
    private static final int MIN = 000;

    /**
     * 温度設定値（空白）です。
     */
    private static final String SPACE = "   ";

    /**
     * Null オブジェクトです。
     */
    public static final OndoSet NULL = new OndoSet();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OndoSet() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ondoSet 温度設定値
     */
    public OndoSet(String ondoSet) {
        super(SIZE, ondoSet);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new OndoSet();
    }

    /**
     * <p>[概 要] 温度設定値が範囲内であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 範囲内なら true、範囲外なら false
     * @see jp.co.ntt_f.ops.base.message.eis.IValidatable#isValid()
     */
    public boolean isValid() {
        if (isNull()) {
            return false;
        }
        if (value.equals(SPACE)) {
            return true;
        }
        return (Integer.parseInt(value) >= MIN && Integer.parseInt(value) <= MAX);
    }
}

/*
 * $Log: OndoSet.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
