package jp.co.ntt_f.ops.message.eis.common.items;

import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractSingleByteStringItem;

/**
 * <p>[概 要] 状態情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public final class JyotaiCd extends AbstractSingleByteStringItem implements IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: JyotaiCd.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * バイト配列のサイズです。
     */
    private static final int SIZE = 1;

    /**
     * 空調機なしを示す値です。
     */
    private static final String AIRCON_NONE = "0";

    /**
     * 手元状態を示す値です。
     */
    private static final String HAND_STS = "1";

    /**
     * 遠方状態を示す値です。
     */
    private static final String DIST_STS = "2";

    /**
     * 通信異常を示す値です。
     */
    private static final String COMM_TRBL = "3";

    /**
     * 情報採取不能を示す値です。
     */
    private static final String INFO_EXTR = "4";

    /**
     * Null オブジェクトです。
     */
    public static final JyotaiCd NULL = new JyotaiCd();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public JyotaiCd() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param jyotaiCd 状態情報
     */
    public JyotaiCd(String jyotaiCd) {
        super(SIZE, jyotaiCd);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new JyotaiCd();
    }

    /**
     * <p>[概 要] 状態情報が範囲内であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 範囲内なら true、範囲外なら false
     * @see jp.co.ntt_f.ops.base.message.eis.IValidatable#isValid()
     */
    public boolean isValid() {
        return (value.equals(AIRCON_NONE)
                || value.equals(HAND_STS)
                || value.equals(DIST_STS)
                || value.equals(COMM_TRBL)
                || value.equals(INFO_EXTR));
    }
}

/*
 * $Log: JyotaiCd.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
