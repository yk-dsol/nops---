package jp.co.ntt_f.ops.message.eis.common.items;

import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractSingleByteStringItem;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;

/**
 * <p>[概 要] 制御・リレー番号を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public final class SeigyoRelayNo extends AbstractSingleByteStringItem implements IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SeigyoRelayNo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * バイト配列のサイズです。
     */
    private static final int SIZE = 2;

    /**
     * 制御・リレー番号の最小値です。
     */
    private static final int MIN = 1;

    /**
     * 制御・リレー番号の最大値です。
     */
    private static final int MAX = 99;

    /**
     * Null オブジェクトです。
     */
    public static final SeigyoRelayNo NULL = new SeigyoRelayNo();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SeigyoRelayNo() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ctrlRelayNo 制御・リレー番号
     */
    public SeigyoRelayNo(String ctrlRelayNo) {
        super(SIZE, ctrlRelayNo);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ctrlRelayNo 制御・リレー番号
     */
    public SeigyoRelayNo(int ctrlRelayNo) {
        super(SIZE, StringUtil.leftPadding(String.valueOf(ctrlRelayNo), "0", 2));
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new SeigyoRelayNo();
    }

    /**
     * <p>[概 要] 制御・リレー番号が範囲内(01～99)であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 範囲内なら true、範囲外なら false
     * @see jp.co.ntt_f.ops.base.message.eis.IValidatable#isValid()
     */
    public boolean isValid() {
        if (isNull()) {
            return false;
        }

        char ch;
        for (int i = 0; i < value.length(); i++) {
            ch = value.charAt(i);
            if (!Character.isDigit(ch)) {
                return false;
            }
        }
        return (Integer.parseInt(value) >= MIN && Integer.parseInt(value) <= MAX);
    }

    /**
     * <p>[概 要] この電文項目の値をDBの型に変換して返します。</p>
     * <p>[詳 細] 10進数を16進数文字列に変換します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御・リレー番号
     */
    public String toDBValue() {
        int n = Integer.parseInt(value);
        return StringUtil.leftPadding(Integer.toHexString(n).toUpperCase(), "0", SIZE);
    }
}

/*
 * $Log: SeigyoRelayNo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
