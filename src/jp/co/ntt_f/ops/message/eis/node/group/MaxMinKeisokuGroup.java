package jp.co.ntt_f.ops.message.eis.node.group;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractCompositeItem;
import jp.co.ntt_f.ops.message.eis.common.items.DetectTime;
import jp.co.ntt_f.ops.message.eis.node.items.Keisoku;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuErrCd;

/**
 * <p>[概 要] 日報情報採取電文の最大最小値計測情報グループを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
public class MaxMinKeisokuGroup extends AbstractCompositeItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MaxMinKeisokuGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Null オブジェクトです。
     */
    public static final MaxMinKeisokuGroup NULL
                                            = new MaxMinKeisokuGroup();

    /**
     * 最大値計測値エラーコードです。
     */
    private KeisokuErrCd maxKeisokuErrCd = KeisokuErrCd.NULL;

    /**
     * 最大値です。
     */
    private Keisoku max = Keisoku.NULL;

    /**
     * 最大値時刻です。
     */
    private DetectTime maxHm = DetectTime.NULL;

    /**
     * 最小値値計測値エラーコードです。
     */
    private KeisokuErrCd minKeisokuErrCd = KeisokuErrCd.NULL;

    /**
     * 最小値です。
     */
    private Keisoku min = Keisoku.NULL;

    /**
     * 最小値時刻です。
     */
    private DetectTime minHm = DetectTime.NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MaxMinKeisokuGroup() {
    }

    /**
     * <p>[概 要] 最大値計測値エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最大値計測値エラーコード
     */
    public KeisokuErrCd getMaxKeisokuErrCd() {
        return maxKeisokuErrCd;
    }

    /**
     * <p>[概 要] 最大値計測値エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMaxKeisokuErrCd 最大値計測値エラーコード
     */
    public void setMaxKeisokuErrCd(KeisokuErrCd newMaxKeisokuErrCd) {
        maxKeisokuErrCd = newMaxKeisokuErrCd;
    }

    /**
     * <p>[概 要] 最大値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最大値
     */
    public Keisoku getMax() {
        return max;
    }

    /**
     * <p>[概 要] 最大値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMax 最大値
     */
    public void setMax(Keisoku newMax) {
        max = newMax;
    }

    /**
     * <p>[概 要] 最大値時刻を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最大値時刻
     */
    public DetectTime getMaxHm() {
        return maxHm;
    }

    /**
     * <p>[概 要] 最大値時刻を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMaxHm 最大値時刻
     */
    public void setMaxHm(DetectTime newMaxHm) {
        maxHm = newMaxHm;
    }

    /**
     * <p>[概 要] 最小値計測値エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最小値計測値エラーコード
     */
    public KeisokuErrCd getMinKeisokuErrCd() {
        return minKeisokuErrCd;
    }

    /**
     * <p>[概 要] 最小値計測値エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMinKeisokuErrCd 最小値計測値エラーコード
     */
    public void setMinKeisokuErrCd(KeisokuErrCd newMinKeisokuErrCd) {
        minKeisokuErrCd = newMinKeisokuErrCd;
    }

    /**
     * <p>[概 要] 最小値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最小値
     */
    public Keisoku getMin() {
        return min;
    }

    /**
     * <p>[概 要] 最小値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMin 最小値
     */
    public void setMin(Keisoku newMin) {
        min = newMin;
    }

    /**
     * <p>[概 要] 最小値時刻を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最小値時刻
     */
    public DetectTime getMinHm() {
        return minHm;
    }

    /**
     * <p>[概 要] 最小値時刻を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMinHm 最小値時刻
     */
    public void setMinHm(DetectTime newMinHm) {
        minHm = newMinHm;
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractCompositeItem newInstance() {
        return new MaxMinKeisokuGroup();
    }

    /**
     * <p>[概 要] この電文項目オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文項目オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {
        return new IEisMessageItem[] {
            maxKeisokuErrCd,
            max,
            maxHm,
            minKeisokuErrCd,
            min,
            minHm
        };
    }

    /**
     * <p>[概 要] フォーマット情報に従って生成された電文項目オブジェクトの参照を
     *            更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 新しく生成された電文項目オブジェクトの配列
     */
    protected void updateItemReferences(IEisMessageItem[] items) {

        maxKeisokuErrCd = (KeisokuErrCd)items[0];
        max = (Keisoku)items[1];
        maxHm = (DetectTime)items[2];
        minKeisokuErrCd = (KeisokuErrCd)items[3];
        min = (Keisoku)items[4];
        minHm = (DetectTime)items[5];

    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("{");
        sb.append("maxKeisokuErrCd = ");
        sb.append(maxKeisokuErrCd);
        sb.append(", max = ");
        sb.append(max);
        sb.append(", maxHm = ");
        sb.append(maxHm);
        sb.append(", minKeisokuErrCd = ");
        sb.append(minKeisokuErrCd);
        sb.append(", min = ");
        sb.append(min);
        sb.append(", minHm = ");
        sb.append(minHm);
        sb.append("}");

        return new String(sb);
    }
}

/*
 * $Log: MaxMinKeisokuGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
