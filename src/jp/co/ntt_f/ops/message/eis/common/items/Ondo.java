package jp.co.ntt_f.ops.message.eis.common.items;

import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractSingleByteStringItem;

/**
 * <p>[概 要] 室内温度を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2026/03/25 IV-V1-2-1 バグ修正</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2026/03/25 石井 大樹 IV-V1-2-1 バグ修正
 */
public final class Ondo extends AbstractSingleByteStringItem implements IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: Ondo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * バイト配列のサイズです。
     */
    private static final int SIZE = 4;

    /**
     * 室内温度の最大値です。
     */
    private static final int MAX = +550;

    /**
     * 室内温度の最大値です。
     */
    // IV-V1-2-1 変更行
    //private static final int MIN = -050;
    private static final int MIN = -50;

    /**
     * 室内温度（空白）です。
     */
    private static final String SPACE = "    ";

    /**
     * Null オブジェクトです。
     */
    public static final Ondo NULL = new Ondo();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public Ondo() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ondo 温度
     */
    public Ondo(String ondo) {
        super(SIZE, ondo);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new Ondo();
    }

    /**
     * <p>[概 要] 室内温度が範囲内であるかどうかを返します。</p>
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
        String tempt = value.substring(1, value.length());
        return (Integer.parseInt(tempt) >= MIN && Integer.parseInt(tempt) <= MAX);
    }
}

/*
 * $Log: Ondo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
