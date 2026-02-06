package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import java.util.Comparator;
import java.util.Date;

import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 停電監視機能で使用する行グループのコレクションで「全体順序付け」を行う比較関数です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/25 v2_2-18 新規</p>
 * <p>[履 歴] 2007/03/05 CW22-0110 SI 修正。</p>
 * <p>[履 歴] 2007/03/24 CW22-0221 SI 修正。</p>
 * <p>[履 歴] 2007/03/28 CW22-0232 SI 修正。</p>
 *            2007/09/18 v3_1-99 変更。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/25 浅野 智博 初版
 * @author 2007/03/05 浅野 智博 CW22-0110 SI バグ修正
 * @author 2007/03/24 浅野 智博 CW22-0221 SI バグ修正
 * @author 2007/03/28 浅野 智博 CW22-0232 SI バグ修正
 * @author 2007/09/18 方 頴慧 v3_1-99 変更
 */
final class PowerfailMonitorComparator implements Comparator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorComparator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 初回発生日時のキーを表します。
     */
    static final int SORT_ITEM_CODE_FIRST_DATE = 1;

    /**
     * ビルランクのキーを表します。
     */
    static final int SORT_ITEM_CODE_BLRANK = 2;

    /**
     * エリアのキーを表します。
     */
    static final int SORT_ITEM_CODE_SITEN = 3;

    /**
     * 県域のキーを表します。
     */
    static final int SORT_ITEM_CODE_EIGYO = 4;

    /**
     * サービスセンタのキーを表します。
     */
    static final int SORT_ITEM_CODE_SC = 5;

    /**
     * ビルのキーを表します。
     */
    static final int SORT_ITEM_CODE_BILL = 6;

    /**
     * 蓄電池放電残時間のキーを表します。
     */
    static final int SORT_ITEM_CODE_BATTERY = 7;

    /**
     * 業拡設備有無のキーを表します。
     */
    static final int SORT_ITEM_CODE_GYOKAKU = 8;

    /**
     * 累積経過時間のキーを表します。
     */
    static final int SORT_ITEM_CODE_TOTAL = 9;

    /**
     * エンジン故障有無のキーを表します。
     */
    static final int SORT_ITEM_CODE_ENG_TRBL = 10;

    /**
     * エンジン運転可能時間のキーを表します。
     */
    static final int SORT_ITEM_CODE_ENG_UNTN = 11;

    /**
     * 警報日時のキーを表します。
     */
    static final int SORT_ITEM_CODE_ALARM_DT = 12;

    /**
     * 比較結果が等しいことを示します。
     */
    private static final int RESULT_EQUAL = 0;

    /**
     * 比較結果が大きいことを示します。
     */
    private static final int RESULT_LARGE = 1;

    /**
     * 比較結果が小さいことを示します。
     */
    private static final int RESULT_SMALL = -1;

    /**
     * 優先されるキーのコードです。
     */
    private int[] priorityCode;

    /**
     * 優先されるキーの昇順・降順条件です。
     */
    private boolean[] priorityOrder;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param priorityCode  優先されるキーのコード
     * @param priorityOrder 優先されるキーの昇順・降順条件
     */
    PowerfailMonitorComparator(int[] priorityCode, boolean[] priorityOrder) {

        this.priorityCode = priorityCode;
        this.priorityOrder = priorityOrder;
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

        // 比較対象の最初のビル状況一覧機能で使用する警報情報を取得
        PowerfailMonitorAlarmInfo alarmInfo1 = ((PowerfailMonitorRowGroup) o1).getAlarmInfo();
        // 比較対象の2番目のビル状況一覧機能で使用する警報情報を取得
        PowerfailMonitorAlarmInfo alarmInfo2 = ((PowerfailMonitorRowGroup) o2).getAlarmInfo();

        // 比較結果
        int result = RESULT_EQUAL;
        // 並べ替え条件数
        int conditionSize = priorityCode.length;

        for (int i = 0; i < conditionSize; i++) {
            result = alarmInfoCompare(priorityCode[i], priorityOrder[i], alarmInfo1, alarmInfo2);
            if (result != RESULT_EQUAL) {
                break;
            }
        }
        return result;
    }

    /**
     * <p>[概 要] 順序付けのために 2 つの int を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 比較対象のいずれかが 論理的NULL値 の場合は、論理的NULL値の方が大きいと判断します。</p>
     * @param int1 比較対象の最初の int
     * @param int2 比較対象の 2 番目の int
     * @return 最初の int が 2 番目の int より小さい場合は負の整数、
     *          両方が等しい場合は 0、
     *          最初の int が 2 番目の int より大きい場合は正の整数
     */
    private int intCompare(int int1, int int2) {

        // int1 及び int2 が null の場合
        if ((int1 == NullValueConstants.INT_NULL) && (int2 == NullValueConstants.INT_NULL)) {

            // 共に null の場合は等しい
            return RESULT_EQUAL;
        }

        // int2 が null の場合
        if (int2 == NullValueConstants.INT_NULL) {

            // int2 が null なので int1 を小とする（int1 が上）
            return RESULT_SMALL;
        }

        // int1 が null の場合
        if (int1 == NullValueConstants.INT_NULL) {

            // int1 が null なので int2 を小とする（int1 が下）
            return RESULT_LARGE;
        }
        return int1 - int2;
    }

    /**
     * <p>[概 要] 順序付けのために 2 つの int を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 比較対象のいずれかが 論理的NULL値 の場合は、論理的NULL値の方が小さいと判断します。</p>
     * <p>[履 歴] 2007/03/24 CW22-0221 SI 対応により追加。</p>
     * @param int1 比較対象の最初の int
     * @param int2 比較対象の 2 番目の int
     * @return 最初の int が 2 番目の int より小さい場合は正の整数、
     *          両方が等しい場合は 0、
     *          最初の int が 2 番目の int より大きい場合は負の整数
     */
    private int intCompare2(int int1, int int2) {

        // int1 及び int2 が null の場合
        if ((int1 == NullValueConstants.INT_NULL)
                    && (int2 == NullValueConstants.INT_NULL)) {

                // 共に null の場合は等しい
            return RESULT_EQUAL;
        }

        // int2 が null の場合
        if (int2 == NullValueConstants.INT_NULL) {

            // int2 が null なので int1 を大とする（int2 が上）
            return RESULT_LARGE;
        }

        // int1 が null の場合
        if (int1 == NullValueConstants.INT_NULL) {

            // int1 が null なので int2 を大とする（int2 が下）
            return RESULT_SMALL;
        }
        return int1 - int2;
    }

    /**
     * <p>[概 要] 順序付けのために 2 つの String を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 比較対象のいずれかが null の場合は、nullの方が大きいと判断します。</p>
     * @param str1 比較対象の最初の String
     * @param str2 比較対象の 2 番目の String
     * @return 最初の String が 2 番目の String より小さい場合は負の整数、
     *          両方が等しい場合は 0、
     *          最初の String が 2 番目の String より大きい場合は正の整数
     */
    private int stringCompare(String str1, String str2) {

        // str1 及び str2 が null の場合
        if ((str1 == null) && (str2 == null)) {

            // 共に null の場合は等しい
            return RESULT_EQUAL;
        }

        // str2 が null の場合
        if (str2 == null) {

            // str2 が null なので str1 を小とする（str1 が上）
            return RESULT_SMALL;
        }

        // str1 が null の場合
        if (str1 == null) {

            // str1 が null なので str2 を小とする（str1 が下）
            return RESULT_LARGE;
        }

        return str1.compareTo(str2);
    }

    /**
     * <p>[概 要] 順序付けのために 2 つの Date を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 比較対象のいずれかが null の場合は、nullの方が大きいと判断します。</p>
     * @param date1 比較対象の最初の Date
     * @param date2 比較対象の 2 番目の Date
     * @return 最初の Date が 2 番目の Date より小さい場合は負の整数、
     *          両方が等しい場合は 0、
     *          最初の Date が 2 番目の Date より大きい場合は正の整数
     */
    private int dateCompare(Date date1, Date date2) {

        // date1 及び date2 が null の場合
        if ((date1 == null) && (date2 == null)) {

            // 共に null の場合は等しい
            return RESULT_EQUAL;
        }

        // date2 が null の場合
        if (date2 == null) {

            // date2 が null なので date1 を小とする（date1 が上）
            return RESULT_SMALL;
        }

        // date1 が null の場合
        if (date1 == null) {

            // date1 が null なので date2 を小とする（date1 が下）
            return RESULT_LARGE;
        }

        return date1.compareTo(date2);
    }

    /**
     * <p>[概 要] 順序付けのために 2 つの 蓄電池放電残時間 を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 比較対象のいずれかが null の場合は、nullの方が大きいと判断します。</p>
     * @param alarmInfo1 比較対象の最初の警報情報
     * @param alarmInfo2 比較対象の 2 番目の警報情報
     * @return 最初の放電残時間が 2 番目の放電残時間より小さい場合は負の整数、
     *          両方が等しい場合は 0、
     *          最初の放電残時間が 2 番目の放電残時間より大きい場合は正の整数
     */
    private int dischargeRemainderTmCompare(PowerfailMonitorAlarmInfo alarmInfo1,
            PowerfailMonitorAlarmInfo alarmInfo2) {

        // CW22-0232SI 修正開始
        // --------------------------------------------------------------------
        // CW22-0232SI対応にて、処理を全面的に変更
        // --------------------------------------------------------------------
        //// --------------------------------------------------------------------
        //// ここでは、大小関係を以下の通り扱う
        ////   ・「-48V系」 < 「その他」
        ////   ・「算出不能」 < 数字(" 1:23"など)
        //// --------------------------------------------------------------------
        //// 最初の蓄電池(-48V系)が存在する場合
        //if (0 < alarmInfo1.getBat48VAccumuDischgCnt()) {
        //
        //    // 2番目の蓄電池(-48V系)が存在する場合
        //    if (0 < alarmInfo2.getBat48VAccumuDischgCnt()) {
        //
        //        // -48V系の比較結果を返す
        //        // CW22-0221SI 修正開始
        //        //return untenImTmCompare(alarmInfo1.getTableDischargeRemainderTmV48(),
        //        //        alarmInfo2.getTableDischargeRemainderTmV48());
        //
        //        int untenTm1 = PowerfailMonitorFormatUtil.getIntBatOpeTm(
        //                alarmInfo1.getBat48VAccumuDischgCnt(),
        //                alarmInfo1.getBat48VUntenImTm(),
        //                alarmInfo1.getBat48VAlarmGenDt(),
        //                alarmInfo1.getBat48VUntenKeihoDtSbt(),
        //                alarmInfo1.getPresentMilliSecond());
        //        int untenTm2 = PowerfailMonitorFormatUtil.getIntBatOpeTm(
        //                alarmInfo2.getBat48VAccumuDischgCnt(),
        //                alarmInfo2.getBat48VUntenImTm(),
        //                alarmInfo2.getBat48VAlarmGenDt(),
        //                alarmInfo2.getBat48VUntenKeihoDtSbt(),
        //                alarmInfo2.getPresentMilliSecond());
        //        return intCompare2(untenTm1, untenTm2);
        //        // CW22-0221SI 修正終了
        //
        //    // 2番目の蓄電池(-48V系)が存在しない場合
        //    } else {
        //
        //        // 最初の-48V系を小とする(最初の-48V系が上)
        //        return RESULT_SMALL;
        //    }
        //
        //// 2番目の蓄電池(-48V系)が存在する場合
        //} else if (0 < alarmInfo2.getBat48VAccumuDischgCnt()) {
        //
        //        // 最初の-48V系を大とする(最初の-48V系が下)
        //        return RESULT_LARGE;
        //
        //// 最初の蓄電池(その他系)が存在する場合
        //} else if (0 < alarmInfo1.getBatOtherAccumuDischgCnt()) {
        //
        //    // 2番目の蓄電池(その他系)が存在する場合
        //    if (0 < alarmInfo2.getBatOtherAccumuDischgCnt()) {
        //
        //        // その他系の比較結果を返す
        //        // CW22-0221SI 修正開始
        //        //return untenImTmCompare(alarmInfo1.getTableDischargeRemainderTmOther(),
        //        //        alarmInfo2.getTableDischargeRemainderTmOther());
        //
        //        int untenTm1 = PowerfailMonitorFormatUtil.getIntBatOpeTm(
        //                alarmInfo1.getBatOtherAccumuDischgCnt(),
        //                alarmInfo1.getBatOtherUntenImTm(),
        //                alarmInfo1.getBatOtherAlarmGenDt(),
        //                alarmInfo1.getBatOtherUntenKeihoDtSbt(),
        //                alarmInfo1.getPresentMilliSecond());
        //        int untenTm2 = PowerfailMonitorFormatUtil.getIntBatOpeTm(
        //                alarmInfo2.getBatOtherAccumuDischgCnt(),
        //                alarmInfo2.getBatOtherUntenImTm(),
        //                alarmInfo2.getBatOtherAlarmGenDt(),
        //                alarmInfo2.getBatOtherUntenKeihoDtSbt(),
        //                alarmInfo2.getPresentMilliSecond());
        //        return intCompare2(untenTm1, untenTm2);
        //        // CW22-0221SI 修正終了
        //
        //    // 2番目の蓄電池(その他系)が存在しない場合
        //    } else {
        //
        //        // 最初のその他系を小とする(最初のその他系が上)
        //        return RESULT_SMALL;
        //    }
        //
        //// 2番目の蓄電池(その他系)が存在する場合
        //} else if (0 < alarmInfo2.getBatOtherAccumuDischgCnt()) {
        //
        //        // 最初のその他系を大とする(最初のその他系が下)
        //        return RESULT_LARGE;
        //}
        //
        //// -48V系もその他系も存在しない場合は等しい
        //return RESULT_EQUAL;

        // --------------------------------------------------------------------
        // ここでは、大小関係を以下の通り扱う
        //   ・「算出不能」 < 残時間の昇順("1:23" < "12:34") < 未放電("")
        // 但し、１つのビルに「-48V系」と「その他系」の両方の蓄電池が存在し、
        // ともに「放電中」の場合、残時間の少ない方をそのビルの残時間として
        // ソートを行う。
        // この時、大きい方の残時間はソートには使用しない。
        // --------------------------------------------------------------------

        // 1つめの停電警報情報
        int untenTm1 = Integer.MAX_VALUE;
        // 2つめの停電警報情報
        int untenTm2 = Integer.MAX_VALUE;

        // 蓄電池(-48V系)の放電残時間
        int untenTm48V = Integer.MAX_VALUE;
        // 蓄電池(その他系)の放電残時間
        int untenTmOther = Integer.MAX_VALUE;

        // --------------------------------------------------------------------
        // 各蓄電池の残時間を求める
        // --------------------------------------------------------------------
        // 1つめの停電警報情報に放電中蓄電池(-48V系)が存在する場合
        //v3_1-99 変更開始
        //if (0 < alarmInfo1.getBat48VAccumuDischgCnt()) {
        //    untenTm48V = PowerfailMonitorFormatUtil.getIntEngBatOpeTm(
        //            alarmInfo1.getBat48VAccumuDischgCnt(),
        //            alarmInfo1.getBat48VUntenImTm(),
        //            alarmInfo1.getBat48VAlarmGenDt(),
        //            alarmInfo1.getBat48VUntenKeihoDtSbt(),
        //            alarmInfo1.getPresentMilliSecond());
        //}
        if (0 < alarmInfo1.getBat48VAccumuDischgCnt()) {
            untenTm48V = PowerfailMonitorFormatUtil.getIntEngBatOpeTm(
                    alarmInfo1.getBat48VUntenImTm());
        }
        //v3_1-99 変更終了
        // 1つめの停電警報情報に放電中蓄電池(その他系)が存在する場合
        //v3_1-99 変更開始
        //if (0 < alarmInfo1.getBatOtherAccumuDischgCnt()) {
        //    untenTmOther = PowerfailMonitorFormatUtil.getIntEngBatOpeTm(
        //            alarmInfo1.getBatOtherAccumuDischgCnt(),
        //            alarmInfo1.getBatOtherUntenImTm(),
        //            alarmInfo1.getBatOtherAlarmGenDt(),
        //            alarmInfo1.getBatOtherUntenKeihoDtSbt(),
        //            alarmInfo1.getPresentMilliSecond());
        //}
        if (0 < alarmInfo1.getBatOtherAccumuDischgCnt()) {
            untenTmOther = PowerfailMonitorFormatUtil.getIntEngBatOpeTm(
                    alarmInfo1.getBatOtherUntenImTm());
        }
        //v3_1-99 変更終了
        // 1つめの残時間を決める
        if (untenTm48V <= untenTmOther) {
            untenTm1 = untenTm48V;
        } else {
            untenTm1 = untenTmOther;
        }

        untenTm48V = Integer.MAX_VALUE;
        untenTmOther = Integer.MAX_VALUE;

        // 2つめの停電警報情報に放電中蓄電池(-48V系)が存在する場合
        //v3_1-99 変更開始
        //if (0 < alarmInfo2.getBat48VAccumuDischgCnt()) {
        //    untenTm48V = PowerfailMonitorFormatUtil.getIntEngBatOpeTm(
        //            alarmInfo2.getBat48VAccumuDischgCnt(),
        //            alarmInfo2.getBat48VUntenImTm(),
        //            alarmInfo2.getBat48VAlarmGenDt(),
        //            alarmInfo2.getBat48VUntenKeihoDtSbt(),
        //            alarmInfo2.getPresentMilliSecond());
        //}
        if (0 < alarmInfo2.getBat48VAccumuDischgCnt()) {
            untenTm48V = PowerfailMonitorFormatUtil.getIntEngBatOpeTm(
                    alarmInfo2.getBat48VUntenImTm());
        }
        //v3_1-99 変更終了
        // 2つめの停電警報情報に放電中蓄電池(その他系)が存在する場合
        //v3_1-99 変更開始
        //if (0 < alarmInfo2.getBatOtherAccumuDischgCnt()) {
        //    untenTmOther = PowerfailMonitorFormatUtil.getIntEngBatOpeTm(
        //            alarmInfo2.getBatOtherAccumuDischgCnt(),
        //            alarmInfo2.getBatOtherUntenImTm(),
        //            alarmInfo2.getBatOtherAlarmGenDt(),
        //            alarmInfo2.getBatOtherUntenKeihoDtSbt(),
        //            alarmInfo2.getPresentMilliSecond());
        //}
        if (0 < alarmInfo2.getBatOtherAccumuDischgCnt()) {
            untenTmOther = PowerfailMonitorFormatUtil.getIntEngBatOpeTm(
                    alarmInfo2.getBatOtherUntenImTm());
        }
        //v3_1-99 変更終了
        // 2つめの残時間を決める
        if (untenTm48V <= untenTmOther) {
            untenTm2 = untenTm48V;
        } else {
            untenTm2 = untenTmOther;
        }

        // 比較結果を返す
        return intCompare2(untenTm1, untenTm2);
        // CW22-0232SI 修正終了
    }

    /**
     * <p>[概 要] 順序付けのために 2 つの 運転可能残時間/放電残時間 を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/24 CW22-0221 SI 対応により削除。</p>
     * @param val1 比較対象の最初の運転可能残時間/放電残時間
     * @param val2 比較対象の 2 番目の運転可能残時間/放電残時間
     * @return 最初の残時間が 2 番目の残時間より小さい場合は負の整数、
     *          両方が等しい場合は 0、
     *          最初の残時間が 2 番目の残時間より大きい場合は正の整数
     */
    //private int untenImTmCompare(String val1, String val2) {
    //
    //    // --------------------------------------------------------------------
    //    // ここでは、大小関係を
    //    //   「算出不能」 < 数字(" 1:23"など) として扱う。
    //    // --------------------------------------------------------------------
    //    // val1 及び val2 が 、
    //    // 共に空文字列、または、共に「算出不能」の場合は等しい
    //    if (("".equals(val1) && "".equals(val2))
    //            || (PowerfailMonitorAlarmInfo.TEXT_CALC_ERR.equals(val1)
    //                    && PowerfailMonitorAlarmInfo.TEXT_CALC_ERR.equals(val2))) {
    //        return RESULT_EQUAL;
    //    }
    //
    //    // val2 が 空文字列 の場合
    //    if ("".equals(val2)) {
    //
    //        // val2 が 空文字列 なので val1 を小とする（val1 が上）
    //        return RESULT_SMALL;
    //    }
    //
    //    // val1 が null の場合
    //    if ("".equals(val1)) {
    //
    //        // val1 が 空文字列 なので val2 を小とする（val1 が下）
    //        return RESULT_LARGE;
    //    }
    //
    //    // --------------------------------------------------------------------
    //    // val1 または val2 が 空文字列 であるケースはここまでで処理してあるので、
    //    // ここ以降では、val1 および val2は、数字または「算出不能」である。
    //    // --------------------------------------------------------------------
    //    // val1 が 「算出不能」 の場合
    //    if (PowerfailMonitorAlarmInfo.TEXT_CALC_ERR.equals(val1)) {
    //
    //        // val2 が 「算出不能」 なので val2 を大とする（val1 が上）
    //        return RESULT_SMALL;
    //    }
    //
    //    // val2 が 「算出不能」 の場合
    //    if (PowerfailMonitorAlarmInfo.TEXT_CALC_ERR.equals(val2)) {
    //
    //        // val1 が 「算出不能」 なので val1 を大とする（val1 が下）
    //        return RESULT_LARGE;
    //    }
    //
    //    return val1.compareTo(val2);
    //}

    /**
     * <p>[概 要] 順序付けのために 2 つの 警報情報 を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selection ソートキーのコード
     * @param order 昇順フラグ
     * @param alarmInfo1 比較対象の最初の警報情報
     * @param alarmInfo2 比較対象の 2 番目の警報情報
     * @return 最初の警報情報が 2 番目の警報情報より小さい場合は負の整数、
     *          両方が等しい場合は 0、
     *          最初の警報情報が 2 番目の警報情報より大きい場合は正の整数
     */
    private int alarmInfoCompare(int selection, boolean order,
            PowerfailMonitorAlarmInfo alarmInfo1, PowerfailMonitorAlarmInfo alarmInfo2) {

        // 比較結果
        int result = RESULT_EQUAL;

        switch (selection) {

            // 優先されるキーのコードが「初回発生日時」の場合
            case SORT_ITEM_CODE_FIRST_DATE:

                // 初回発生日時を比較して結果を取得
                result = dateCompare(alarmInfo1.getFirstGenDate(),
                        alarmInfo2.getFirstGenDate());
                break;

            // 優先されるキーのコードが「ビルランク」の場合
            case SORT_ITEM_CODE_BLRANK:

                // ビルランクＣＤを比較して結果を取得
                result = intCompare(alarmInfo1.getBlrankCd(),
                        alarmInfo2.getBlrankCd());
                break;

            // 優先されるキーのコードが「エリア」の場合
            case SORT_ITEM_CODE_SITEN:

                // ブロック支店ＣＤを比較して結果を取得
                result = intCompare(alarmInfo1.getSitenCd(),
                        alarmInfo2.getSitenCd());
                break;

            // 優先されるキーのコードが「県域」の場合
            case SORT_ITEM_CODE_EIGYO:

                // 県域支店ＣＤを比較して結果を取得
                result = intCompare(alarmInfo1.getEigyoCd(),
                        alarmInfo2.getEigyoCd());
                break;

            // 優先されるキーのコードが「サービスセンタ」の場合
            case SORT_ITEM_CODE_SC:

                // サービスセンタＣＤを比較して結果を取得
                result = intCompare(alarmInfo1.getScCd(),
                        alarmInfo2.getScCd());
                break;

            // 優先されるキーのコードが「ビル」の場合
            case SORT_ITEM_CODE_BILL:

                // ビル読み仮名を比較して結果を取得
                result = stringCompare(alarmInfo1.getBillKnm(),
                        alarmInfo2.getBillKnm());
                break;

            // 優先されるキーのコードが「蓄電池放電残時間」の場合
            case SORT_ITEM_CODE_BATTERY:

                // 蓄電池放電残時間を比較して結果を取得
                result = dischargeRemainderTmCompare(alarmInfo1, alarmInfo2);
                break;

            // 優先されるキーのコードが「業拡設備有無」の場合
            case SORT_ITEM_CODE_GYOKAKU:

                // 業拡設備有無を比較して結果を取得
                // ------------------------------------------------------------
                // 「有り(1) → 無し(0)」の順に並べる場合はorderにfalseを指定
                // ------------------------------------------------------------
                result = intCompare(alarmInfo1.getGyokakuFlg(),
                        alarmInfo2.getGyokakuFlg());
                break;

            // 優先されるキーのコードが「累積経過時間」の場合
            case SORT_ITEM_CODE_TOTAL:

                // 累積経過時間を比較して結果を取得
                // ------------------------------------------------------------
                // 「120 → 10」の順に並べる場合はorderにfalseを指定
                // ------------------------------------------------------------
                // CW22-0110SI 修正開始
                //result = intCompare(alarmInfo1.getTotalSec(), alarmInfo2.getTotalSec());
                int totalSec1 = PowerfailMonitorFormatUtil.getIntTotalSec(
                        alarmInfo1.getTotalSec(),
                        alarmInfo1.getLatestGenDate(),
                        alarmInfo1.getLatestRestDate(),
                        alarmInfo1.getPresentMilliSecond());
                int totalSec2 = PowerfailMonitorFormatUtil.getIntTotalSec(
                        alarmInfo2.getTotalSec(),
                        alarmInfo2.getLatestGenDate(),
                        alarmInfo2.getLatestRestDate(),
                        alarmInfo2.getPresentMilliSecond());

                result = intCompare(totalSec1, totalSec2);
                // CW22-0110SI 修正終了

                break;

            // 優先されるキーのコードが「エンジン故障有無」の場合
            case SORT_ITEM_CODE_ENG_TRBL:

                // エンジン故障有無(故障件数)を比較して結果を取得
                // ------------------------------------------------------------
                // 「2件 → 1件」の順に並べる場合はorderにfalseを指定
                // ------------------------------------------------------------
                result = intCompare(alarmInfo1.getEngTrblCnt(),
                        alarmInfo2.getEngTrblCnt());
                break;

            // 優先されるキーのコードが「エンジン運転可能時間」の場合
            case SORT_ITEM_CODE_ENG_UNTN:

                // エンジン運転可能時間を比較して結果を取得
                // ------------------------------------------------------------
                // 「算出不能 → エンジン運転可能時間の昇順 → エンジン停止中」
                // CW22-0221SI 削除行
                //// の順とする仕様だが、
                // の順とする
                // CW22-0221SI 削除開始
                //// エンジン運転可能時間の比較では逆に並んでしまうため、
                //// 引数に指定する順番を入れ替えて、判定結果を反転させる
                // CW22-0221SI 削除終了
                // ------------------------------------------------------------
                // CW22-0221SI 修正開始
                //result = untenImTmCompare(alarmInfo1.getTableEngOpeEnableTm(),
                //        alarmInfo2.getTableEngOpeEnableTm());
                //v3_1-99 変更開始
                //int untenTm1 = PowerfailMonitorFormatUtil.getIntEngBatOpeTm(
                //        alarmInfo1.getEngOpeCnt(),
                //        alarmInfo1.getEngUntenImTm(),
                //        alarmInfo1.getEngAlarmGenDt(),
                //        alarmInfo1.getEngUntenKeihoDtSbt(),
                //        alarmInfo1.getPresentMilliSecond());
                //int untenTm2 = PowerfailMonitorFormatUtil.getIntEngBatOpeTm(
                //        alarmInfo2.getEngOpeCnt(),
                //        alarmInfo2.getEngUntenImTm(),
                //        alarmInfo2.getEngAlarmGenDt(),
                //        alarmInfo2.getEngUntenKeihoDtSbt(),
                //        alarmInfo2.getPresentMilliSecond());
                int untenTm1 = Integer.MAX_VALUE;
                int untenTm2 = Integer.MAX_VALUE;
                //警報が存在場合は運転可能初期時間を設定
                //警報が存在しない場合は最大値を設定
                if (alarmInfo1.getEngOpeCnt() > 0) {                    
                    untenTm1 = PowerfailMonitorFormatUtil.getIntEngBatOpeTm(
                            alarmInfo1.getEngUntenImTm());
                }
                //警報が存在場合は運転可能初期時間を設定
                if (alarmInfo2.getEngOpeCnt() > 0) {                  
                    untenTm2 = PowerfailMonitorFormatUtil.getIntEngBatOpeTm(
                            alarmInfo2.getEngUntenImTm());
                }
                //v3_1-99 変更終了
                result = intCompare2(untenTm1, untenTm2);
                // CW22-0221SI 修正終了
                break;

            // 優先されるキーのコードが「警報発生日時」の場合
            case SORT_ITEM_CODE_ALARM_DT:
                Date date1 = null;
                Date date2 = null;
                // 発生の場合
                if (alarmInfo1.getHeHuFlg() == GenRestDistingConstants.GENERATING) {
                    date1 = alarmInfo1.getLatestGenDate();

                // 復旧、または発生復旧の場合
                } else {
                    date1 = alarmInfo1.getLatestRestDate();
                }

                // 発生の場合
                if (alarmInfo2.getHeHuFlg() == GenRestDistingConstants.GENERATING) {
                    date2 = alarmInfo2.getLatestGenDate();

                // 復旧、または発生復旧の場合
                } else {
                    date2 = alarmInfo2.getLatestRestDate();
                }

                // 最新発生/復旧日時を比較して結果を取得
                result = dateCompare(date1, date2);
                break;

            default:
                break;
        }

        // 昇順フラグに「降順」が指定されている場合は比較結果を正負反転する
        if (!order) {
            result *= -1;
        }
        return result;
    }
}

/*
 * $Log: PowerfailMonitorComparator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
