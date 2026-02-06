package jp.co.ntt_f.ops.message.eis.common.items;

import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractSingleByteStringItem;

/**
 * <p>[概 要] 受付結果を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public final class Uketuke extends AbstractSingleByteStringItem implements IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: Uketuke.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * バイト配列のサイズです。
     */
    private static final int SIZE = 1;

    /**
     * 正常を示す値です。
     */
    private static final String NORMAL = "0";

    /**
     * 設定変更処理中を示す値です。
     */
    private static final String SETUP_CHG = "1";

    /**
     * ゾーン通信異常を示す値です。
     */
    private static final String COMM_TRBL = "2";

    /**
     * 指定ゾーンなしを示す値です。
     */
    private static final String NOT_ZONE = "3";

    /**
     * 装置情報採取不能を示す値です。
     */
    private static final String INFO_EXTR = "4";

    /**
     * Null オブジェクトです。
     */
    public static final Uketuke NULL = new Uketuke();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public Uketuke() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param uketuke 受付結果
     */
    public Uketuke(String uketuke) {
        super(SIZE, uketuke);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new Uketuke();
    }

    /**
     * <p>[概 要] 受付結果が範囲内であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 範囲内なら true、範囲外なら false
     * @see jp.co.ntt_f.ops.base.message.eis.IValidatable#isValid()
     */
    public boolean isValid() {
        return (value.equals(NORMAL)
                || value.equals(SETUP_CHG)
                || value.equals(COMM_TRBL)
                || value.equals(NOT_ZONE)
                || value.equals(INFO_EXTR));
    }
}

/*
 * $Log: Uketuke.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
