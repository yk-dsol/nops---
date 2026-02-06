package jp.co.ntt_f.ops.message.eis.common.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractShortItem;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;

/**
 * <p>[概 要] 処理結果を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 処理結果は MURE/IMRE によって設定される項目であり、通信サーバ上の
 *            業務プログラムは常に値を参照するのみとなります。
 *            このため、このクラスでは明示的な初期値を与えることが可能となる
 *            コンストラクタは提供しません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class ProcResult extends AbstractShortItem implements IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ProcResult.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 正常を示す値です。
     */
    private static final short FLG_NORMAL = (short)0;

    /**
     * 異常を示す値です。
     */
    private static final short FLG_ABNORMAL = (short)1;

    /**
     * 正常を示すインスタンスです。
     */
    public static final ProcResult NORMAL = new ProcResult(FLG_NORMAL);

    /**
     * 異常を示すインスタンスです。
     */
    public static final ProcResult ABNORMAL = new ProcResult(FLG_ABNORMAL);

    /**
     * Null オブジェクトです。
     */
    public static final ProcResult NULL = new ProcResult();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ProcResult() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param procResult 処理結果
     */
    public ProcResult(short procResult) {
        super(procResult);
    }

    /**
     * <p>[概 要] 処理結果が正常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正常なら true、そうでなければ false
     */
    public boolean isNormal() {
        return (value == FLG_NORMAL);
    }

    /**
     * <p>[概 要] 処理結果が異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 異常なら true、そうでなければ false
     */
    public boolean isAbnormal() {
        return (value == FLG_ABNORMAL);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new ProcResult();
    }

    /**
     * <p>[概 要] 値が範囲内であるか判定します</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 範囲内なら true、範囲外なら false
     * @see jp.co.ntt_f.ops.base.message.eis.IValidatable#isValid()
     */
    public boolean isValid() {
        return (value == FLG_NORMAL || value == FLG_ABNORMAL);
    }

}

/*
 * $Log: ProcResult.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
