package jp.co.ntt_f.ops.message.eis.mure.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractShortItem;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;

/**
 * <p>[概 要] 種別を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 種別は MURE/IMRE によって設定される項目であり、通信サーバ上の
 *            業務プログラムは常に値を参照するのみとなります。
 *            このため、このクラスでは明示的な初期値を与えることが可能となる
 *            コンストラクタは提供しません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class Kind extends AbstractShortItem implements IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: Kind.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 解除を示す値です。
     */
    private static final short FLG_RELEASE = (short)0;

    /**
     * 開始を示す値です。
     */
    private static final short FLG_START = (short)1;

    /**
     * Null オブジェクトです。
     */
    public static final Kind NULL = new Kind();

    /**
     * 解除を示すインスタンスです。
     */
    public static final Kind RELEASE = new Kind(FLG_RELEASE);

    /**
     * 開始を示すインスタンスです。
     */
    public static final Kind START = new Kind(FLG_START);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public Kind() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンス化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kind 種別
     */
    public Kind(short kind) {
        super(kind);
    }

    /**
     * <p>[概 要] 解除であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正常なら true、そうでなければ false
     */
    public boolean isRelease() {
        return (value == FLG_RELEASE);
    }

    /**
     * <p>[概 要] 開始であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 異常なら true、そうでなければ false
     */
    public boolean isStart() {
        return (value == FLG_START);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new Kind();
    }

    /**
     * <p>[概 要] 値が範囲内であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 範囲内なら true、範囲外なら false
     * @see jp.co.ntt_f.ops.base.message.eis.IValidatable#isValid()
     */
    public boolean isValid() {
        return (value == FLG_RELEASE || value == FLG_START);
    }
}

/*
 * $Log: Kind.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */