package jp.co.ntt_f.ops.message.eis.mure.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] 上限値／下限値状態を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 上限値／下限値状態は MURE/IMRE によって設定される項目であり、通信サーバ上の
 *            業務プログラムは常に値を参照するのみとなります。
 *            このため、このクラスでは明示的な初期値を与えることが可能となる
 *            コンストラクタは提供しません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class MaxMinValueStat extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MaxMinValueStat.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 上限2（保全上限）逸脱発生を示す値です。
     */
    private static final int MAX_2_DVAT_OCCUR_MSK = 0x80;

    /**
     * 上限2（保全上限）逸脱復旧を示す値です。
     */
    private static final int MAX_2_DVAT_RESTORE_MSK = 0x40;

    /**
     * 上限1逸脱発生を示す値です。
     */
    private static final int MAX_1_DVAT_OCCUR_MSK = 0x20;

    /**
     * 上限1逸脱復旧を示す値です。
     */
    private static final int MAX_1_DVAT_RESTORE_MSK = 0x10;

    /**
     * 下限2逸脱発生を示す値です。
     */
    private static final int MIN_2_DVAT_OCCUR_MSK = 0x08;

    /**
     * 下限2逸脱復旧を示す値です。
     */
    private static final int MIN_2_DVAT_RESTORE_MSK = 0x04;

    /**
     * 下限1逸脱発生を示す値です。
     */
    private static final int MIN_1_DVAT_OCCUR_MSK = 0x02;

    /**
     * 下限1逸脱復旧を示す値です。
     */
    private static final int MIN_1_DVAT_RESTORE_MSK = 0x01;

    /**
     * NULLを示す値です。
     */
    private static final int NULL_VAL = 0x00;

    /**
     * Null オブジェクトです。
     */
    public static final MaxMinValueStat NULL = new MaxMinValueStat();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MaxMinValueStat() {
        this((byte)NULL_VAL);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  maxminValueStat 上限値／下限値状態
     */
    public MaxMinValueStat(byte maxminValueStat) {
        super(maxminValueStat);
    }

    /**
     * <p>[概 要] 上限2（保全上限）逸脱発生であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 上限2（保全上限）逸脱発生なら true、そうでなければ false
     */
    public boolean isMax2DvatOccur() {
        return ((value & MAX_2_DVAT_OCCUR_MSK) == 0) ? false : true;
    }

    /**
     * <p>[概 要] 上限2（保全上限）逸脱復旧であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 上限2（保全上限）逸脱復旧なら true、そうでなければ false
     */
    public boolean isMax2DvatRestore() {
        return ((value & MAX_2_DVAT_RESTORE_MSK) == 0) ? false : true;
    }

    /**
     * <p>[概 要] 上限1（監視上限）逸脱発生であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 上限1（監視上限）逸脱発生なら true、そうでなければ false
     */
    public boolean isMax1DvatOccur() {
        return ((value & MAX_1_DVAT_OCCUR_MSK) == 0) ? false : true;
    }

    /**
     * <p>[概 要] 上限1（監視上限）逸脱復旧であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 上限1（監視上限）逸脱復旧なら true、そうでなければ false
     */
    public boolean isMax1DvatRestore() {
        return ((value & MAX_1_DVAT_RESTORE_MSK) == 0) ? false : true;
    }

    /**
     * <p>[概 要] 下限2逸脱発生であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 下限2逸脱発生なら true、そうでなければ false
     */
    public boolean isMin2DvatOccur() {
        return ((value & MIN_2_DVAT_OCCUR_MSK) == 0) ? false : true;
    }

    /**
     * <p>[概 要] 下限2逸脱復旧であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 下限2逸脱復旧なら true、そうでなければ false
     */
    public boolean isMin2DvatRestore() {
        return ((value & MIN_2_DVAT_RESTORE_MSK) == 0) ? false : true;
    }

    /**
     * <p>[概 要] 下限1（監視下限）逸脱発生であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 下限1（監視下限）逸脱発生なら true、そうでなければ false
     */
    public boolean isMin1DvatOccur() {
        return ((value & MIN_1_DVAT_OCCUR_MSK) == 0) ? false : true;
    }

    /**
     * <p>[概 要] 下限1（監視下限）逸脱復旧であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 下限1（監視下限）逸脱復旧なら true、そうでなければ false
     */
    public boolean isMin1DvatRestore() {
        return ((value & MIN_1_DVAT_RESTORE_MSK) == 0) ? false : true;
    }

    /**
     * <p>[概 要] ＮＵＬＬであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＮＵＬＬなら true、そうでなければ false
     */
    public boolean isNull() {
        return ((value) == NULL_VAL) ? false : true;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("maxMinValueStat = [");
        sb.append(" max1_Occur = ");
        sb.append(isMax1DvatOccur());
        sb.append(", max1_Restore = ");
        sb.append(isMax1DvatRestore());
        sb.append(", max2_Occur = ");
        sb.append(isMax2DvatOccur());
        sb.append(", max2_Restore = ");
        sb.append(isMax2DvatRestore());
        sb.append(", min1_Occur = ");
        sb.append(isMin1DvatOccur());
        sb.append(", min1_Restore = ");
        sb.append(isMin1DvatRestore());
        sb.append(", min2_Occur = ");
        sb.append(isMin2DvatOccur());
        sb.append(", min2_Restore = ");
        sb.append(isMin2DvatRestore());
        sb.append("]");

        return new String(sb);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new MaxMinValueStat();
    }

}

/*
 * $Log: MaxMinValueStat.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
