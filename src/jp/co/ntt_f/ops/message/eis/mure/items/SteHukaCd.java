package jp.co.ntt_f.ops.message.eis.mure.items;

import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractSingleByteStringItem;

/**
 * <p>[概 要] 設定不可情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 設定不可情報は MURE/IMRE によって設定される項目であり、通信サーバ上の
 *            業務プログラムは常に値を参照するのみとなります。
 *            このため、このクラスでは明示的な初期値を与えることが可能となる
 *            コンストラクタは提供しません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public final class SteHukaCd extends AbstractSingleByteStringItem implements IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SteHukaCd.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * バイト配列のサイズです。
     */
    private static final int SIZE = 1;

    /**
     * 異常応答を表します。
     */
    private static final String ERROR_RES = "1";

    /**
     * Null オブジェクトです。
     */
    public static final SteHukaCd NULL = new SteHukaCd();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SteHukaCd() {
        super(SIZE);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new SteHukaCd();
    }

    /**
     * <p>[概 要] 設定不可情報が範囲内であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 範囲内なら true、範囲外なら false
     * @see jp.co.ntt_f.ops.base.message.eis.IValidatable#isValid()
     */
    public boolean isValid() {
        return (ERROR_RES.equals(value));
    }
}

/*
 * $Log: SteHukaCd.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
