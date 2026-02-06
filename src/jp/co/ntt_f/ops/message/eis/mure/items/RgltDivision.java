package jp.co.ntt_f.ops.message.eis.mure.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractShortItem;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;

/**
 * <p>[概要] 規制区分を表現します。</p>
 * <p>[詳細] 特にありません。</p>
 * <p>[備考] 規制区分は MURE/IMREによって設定される項目であり、通信サーバ上の
 *           業務プログラムは常に値を参照するのみとなります。
 *           このため、このクラスでは明示的な初期値を与えることが可能となる
 *           コンストラクタは提供しません。</p>
 * <p>[環境] Java2SDK 1.4.2,Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class RgltDivision extends AbstractShortItem implements IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RgltDivision.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 解除を示す値です。
     */
    private static final short FLG_RELEASE = (short)0;

    /**
     * 規制を示す値です。
     */
    private static final short FLG_CONTROL = (short)1;

    /**
     * 解除を示すインスタンスです。
     */
    public static final RgltDivision RELEASE = new RgltDivision(FLG_RELEASE);

    /**
     * 規制を示すインスタンスでです。
     */
    public static final RgltDivision CONTROL = new RgltDivision(FLG_CONTROL);

    /**
     * Nullオブジェクトです。
     */
    public static final RgltDivision NULL = new RgltDivision();

    /**
     * <p>[概要] コンストラクタです。</p>
     * <p>[詳細] 特にありません。</p>
     * <p>[備考] 特にありません。</p>
     */
    public RgltDivision() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rgltDivision 規制区分
     */
    public RgltDivision(short rgltDivision) {
        super(rgltDivision);
    }

    /**
     * <p>[概要] 規制区分が解除であるかどうかを返します。</p>
     * <p>[詳細] 特にありません。</p>
     * <p>[備考] 特にありません。</p>
     * @return 解除なら true,そうでなければ false
     */
    public boolean isRelease() {
        return (value == FLG_RELEASE);
    }

    /**
     * <p>[概要] 規制区分が規制であるかどうかを返します。</p>
     * <p>[詳細] 特にありません。</p>
     * <p>[備考] 特にありません。</p>
     * @return 規制なら true,そうでなければ false
     */
    public boolean isControl() {
        return (value == FLG_CONTROL);
    }

    /**
     * <p>[概要] このクラスのインスタンスを生成します。</p>
     * <p>[詳細] 特にありません。</p>
     * <p>[備考] 特にありません。</p>
     * @return このクラスのインスタンス
     * @see jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem#newInstance()
     */
    protected AbstractAtomicItem newInstance() {

        return new RgltDivision();
    }

    /**
     * <p>[概 要] 値が範囲内であるか判定します</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 範囲内なら true、範囲外なら false
     * @see jp.co.ntt_f.ops.base.message.eis.IValidatable#isValid()
     */
    public boolean isValid() {
        return (value == FLG_RELEASE || value == FLG_CONTROL);
    }

}

/*
 * $Log: RgltDivision.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
