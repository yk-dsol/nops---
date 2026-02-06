package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util;

import java.util.Comparator;

import jp.co.ntt_f.ops.message.eis.node.group.MeasValAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;

/**
 * <p>[概 要] 警報情報（計測値）より監視装置ＩＤを取り出し、比較するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class CompareMeasValAlarmInfo implements Comparator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CompareMeasValAlarmInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CompareMeasValAlarmInfo() {
        super();
    }

    /**
     * <p>[概 要] 順序付けのために 2 つの引数を比較します。</p>
     * <p>[詳 細] 最初の引数が 2 番目の引数より小さい場合は負の整数、両方が等しい場合は 0、
     *            最初の引数が 2 番目の引数より大きい場合は正の整数となります。 </p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo1 警報情報（計測値）1
     * @param alarmInfo2 警報情報（計測値）2
     * @return 処理結果
     */
    public int compare(Object alarmInfo1, Object alarmInfo2) {

        SotiId sotiId1 = ((MeasValAlarmInfoBO)alarmInfo1).getSotiIdKeisoku();
        SotiId sotiId2 = ((MeasValAlarmInfoBO)alarmInfo2).getSotiIdKeisoku();

        return sotiId1.getValue().compareTo(sotiId2.getValue());
    }
}

/*
 * $Log: CompareMeasValAlarmInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

