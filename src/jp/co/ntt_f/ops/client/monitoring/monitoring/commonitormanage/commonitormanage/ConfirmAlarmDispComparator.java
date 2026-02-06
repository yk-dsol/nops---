package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.Comparator;
import java.util.Date;

/**
 * <p>[概 要] ConfirmAlarmDispAlarmInfo のコレクションで「全体順序付け」を行う比較関数です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/15 CWK2-0045 PT 対応。 </p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
final class ConfirmAlarmDispComparator implements Comparator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmDispComparator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 比較結果が等しいことを示します。
     */
    public static final int RESULT_EQUAL = 0;

    /**
     * 比較結果が大きいことを示します。
     */
    public static final int RESULT_LARGE = 1;

    /**
     * 比較結果が小さいことを示します。
     */
    public static final int RESULT_SMALL = -1;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    ConfirmAlarmDispComparator() {
    }

    /**
     * <p>[概 要] 順序付けのために 2 つの引数を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param o1 比較対象の最初のオブジェクト
     * @param o2 比較対象の 2 番目のオブジェクト
     * @return 最初の引数が 2 番目の引数より小さい場合は負の整数、
     *          両方が等しい場合は 0、
     *          最初の引数が 2 番目の引数より大きい場合は正の整数
     */
    public int compare(Object o1, Object o2) {

        // 比較対象の最初の警報情報を取得
        ConfirmAlarmDispAlarmInfo alarmInfo1 = ((ConfirmAlarmDispAlarmInfo) o1);
        // 比較対象の2番目の警報情報を取得
        ConfirmAlarmDispAlarmInfo alarmInfo2 = ((ConfirmAlarmDispAlarmInfo) o2);

        // 比較結果
        // 警報発生日時を比較して結果を取得
        return alarmInfoCompare(alarmInfo1, alarmInfo2);
    }

    /**
     * <p>[概 要] 順序付けのために 2 つの Date を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param date1 比較対象の最初の Date
     * @param date2 比較対象の 2 番目の Date
     * @return 最初の Date が 2 番目の Date より小さい場合は負の整数、
     *          両方が等しい場合は 0、
     *          最初の Date が 2 番目の Date より大きい場合は正の整数
     */
    private int dateCompare(Date date1, Date date2) {

        // date1 及び date2 が null の場合
        if (date1 == null && date2 == null) {

            // 共に null の場合は等しい
            return RESULT_EQUAL;
        }

        // date2 が null の場合
        if (date2 == null) {

            // date2 が null なので date1 を大とする（date1 が上）
            return RESULT_SMALL;
        }

        // date1 が null の場合
        if (date1 == null) {

            // date1 が null なので date2 大とする（date1 が下）
            return RESULT_LARGE;
        }

        return date1.compareTo(date2);
    }

    /**
     * <p>[概 要] 順序付けのために 2 つの 警報情報 を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarm1 比較対象の最初の警報情報
     * @param alarm2 比較対象の 2 番目の警報情報
     * @return 最初の警報情報が 2 番目の警報情報より小さい場合は負の整数、
     *          両方が等しい場合は 0、
     *          最初の警報情報が 2 番目の警報情報より大きい場合は正の整数
     */
    private int alarmInfoCompare(ConfirmAlarmDispAlarmInfo alarm1,
            ConfirmAlarmDispAlarmInfo alarm2) {

        // alarm1 が SMJ で、alarm2 が SMJ 以外の場合
        if (isSmj(alarm1) && !isSmj(alarm2)) {
            return RESULT_SMALL;
        }

        // alarm1 が SMJ 以外で、alarm2 が SMJ の場合
        if (!isSmj(alarm1) && isSmj(alarm2)) {
            return RESULT_LARGE;
        }

        // alarm1,alarm2 共に SMJ あるいは SMJ 以外の場合は警報発生日時で比較
        return dateCompare(alarm1.getAlarmGenDt(),
                alarm2.getAlarmGenDt());
    }

    /**
     * <p>[概 要] 警報情報がＳＭＪかどうかを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 比較対象の最初の警報情報
     * @return ＳＭＪ警報が存在する場合 true、ＳＭＪ警報が存在しない場合 false
     */
    private boolean isSmj(ConfirmAlarmDispAlarmInfo alarmInfo) {

        if (alarmInfo.getBillInfo().getUnconfirmedArmInfo().getSmjGenCnt() > 0) {
            return true;
        }
        if (alarmInfo.getBillInfo().getUnconfirmedArmInfo().getSmjRestCnt() > 0) {
            return true;
        }
        return false;
    }
}

/*
 * $Log: ConfirmAlarmDispComparator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
