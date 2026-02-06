package jp.co.ntt_f.ops.message.eis.mure.group;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractCompositeItem;
import jp.co.ntt_f.ops.message.eis.common.items.DetectTime;
import jp.co.ntt_f.ops.message.eis.common.items.MeasInfo;

/**
 * <p>[概 要] 最大最小値計測情報グループを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
* @author 長野 初美
 */
public class MaxMinValMeasInfoGroup extends AbstractCompositeItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MaxMinValMeasInfoGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Null オブジェクトです。
     */
    public static final MaxMinValMeasInfoGroup NULL
                                            = new MaxMinValMeasInfoGroup();

    /**
     * 最大値です。
     */
    private MeasInfo max = MeasInfo.NULL;

    /**
     * 最大値時刻です。
     */
    private DetectTime maxHm = DetectTime.NULL;

    /**
     * 最小値です。
     */
    private MeasInfo min = MeasInfo.NULL;

    /**
     * 最小値時刻です。
     */
    private DetectTime minHm = DetectTime.NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MaxMinValMeasInfoGroup() {
    }

    /**
     * <p>[概 要] 最大値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最大値
     */
    public MeasInfo getMax() {
        return max;
    }

    /**
     * <p>[概 要] 最大値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMaxValInfo 最大値
     */
    public void setMax(MeasInfo newMaxValInfo) {
        max = newMaxValInfo;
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
     * @param newMaxValDetectTime 最大値時刻
     */
    public void setMaxHm(DetectTime newMaxValDetectTime) {
        maxHm = newMaxValDetectTime;
    }

    /**
     * <p>[概 要] 最小値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最小値
     */
    public MeasInfo getMin() {
        return min;
    }

    /**
     * <p>[概 要] 最小値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMinValInfo 最小値
     */
    public void setMin(MeasInfo newMinValInfo) {
        min = newMinValInfo;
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
     * @param newMinValDetectTime 最小値時刻
     */
    public void setMinHm(DetectTime newMinValDetectTime) {
        minHm = newMinValDetectTime;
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
        sb.append("max = ");
        sb.append(max);
        sb.append(", maxHm = ");
        sb.append(maxHm);
        sb.append(", min = ");
        sb.append(min);
        sb.append(", minHm = ");
        sb.append(minHm);
        sb.append("}");

        return new String(sb);

    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractCompositeItem newInstance() {
        return new MaxMinValMeasInfoGroup();
    }

    /**
     * <p>[概 要] この電文項目オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文項目オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {
        return new IEisMessageItem[] {
            max,
            maxHm,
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

        max = (MeasInfo)items[0];
        maxHm = (DetectTime)items[1];
        min = (MeasInfo)items[2];
        minHm = (DetectTime)items[3];
    }

}

/*
 * $Log: MaxMinValMeasInfoGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
