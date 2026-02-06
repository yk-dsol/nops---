package jp.co.ntt_f.ops.message.eis.mure.group;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractCompositeItem;
import jp.co.ntt_f.ops.base.message.eis.items.ReservedItem;
import jp.co.ntt_f.ops.message.eis.common.items.MeasInfo;
import jp.co.ntt_f.ops.message.eis.mure.items.MaxMinValueStat;
import jp.co.ntt_f.ops.message.eis.mure.items.MeasTermNo;

/**
 * <p>[概 要] 逸脱情報グループを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] MURE/IMRE からの通知でのみ使用される電文のため、本来の性質は読み取り
 *            専用となります。このため、個別部の setter メソッドについては定義を
 *            省略しています。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class DvatInfoGroup extends AbstractCompositeItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DvatInfoGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 計測端子番号です。
     */
    private MeasTermNo measTermNo = MeasTermNo.NULL;

    /**
     * 計測情報です。
     */
    private MeasInfo measInfo = MeasInfo.NULL;

    /**
     * 上限値／下限値状態です。
     */
    private MaxMinValueStat maxminValueStat = MaxMinValueStat.NULL;

    /**
     * 予備です。
     */
    private ReservedItem reserve = ReservedItem.RESERVED_ITEM_3;

    /**
     * NULLオブジェクトです。
     */
    static final DvatInfoGroup NULL = new DvatInfoGroup();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DvatInfoGroup() {
        super();
    }

    /**
     * <p>[概 要] 計測端子番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測端子番号
     */
    public MeasTermNo getMeasTermNo() {
        return measTermNo;
    }

    /**
     * <p>[概 要] 計測情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測情報
     */
    public MeasInfo getMeasInfo() {
        return measInfo;
    }

    /**
     * <p>[概 要] 上限値／下限値状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 上限値／下限値状態
     */
    public MaxMinValueStat getMaxMinValueStat() {
        return maxminValueStat;
    }

    /**
     * <p>[概 要] 計測端子番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMeasTermNo 計測端子番号
     */
    public final void setMeasTermNo(MeasTermNo newMeasTermNo) {
        measTermNo = newMeasTermNo;
    }

    /**
     * <p>[概 要] 計測情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMeasInfo 計測情報
     */
    public final void setMeasInfo(MeasInfo newMeasInfo) {
        measInfo = newMeasInfo;
    }

    /**
     * <p>[概 要] 上限値／下限値状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMaxMinValueStat 上限値／下限値状態
     */
    public final void setMaxMinValueStat(MaxMinValueStat newMaxMinValueStat) {
        maxminValueStat = newMaxMinValueStat;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("{measTermNo = ");
        sb.append(measTermNo);
        sb.append(", measInfo = ");
        sb.append(measInfo);
        sb.append(", maxminValueStat = ");
        sb.append(maxminValueStat);
        sb.append("}");

        return sb.toString();
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractCompositeItem newInstance() {
        return new DvatInfoGroup();
    }

    /**
     * <p>[概 要] この電文オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {
        return new IEisMessageItem[] {
                measTermNo,
                measInfo,
                maxminValueStat,
                reserve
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
        measTermNo = (MeasTermNo) items[0];
        measInfo = (MeasInfo) items[1];
        maxminValueStat = (MaxMinValueStat) items[2];
        reserve = (ReservedItem) items[3];
    }
}

/*
 * $Log: DvatInfoGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

