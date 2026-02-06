package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitorupdbillist;

import java.util.Comparator;
import java.util.Date;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 停電監視更新ビル一覧機能で使用する行グループのコレクションで「全体順序付け」を行う比較関数です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 */
final class PowerfailMonitorUpdBilListComparator implements Comparator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorUpdBilListComparator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
     * 警報日時のキーを表します。
     */
    private static final int SORT_ITEM_KEY_ALARM_DATE = 0;

    /**
     * ビルランクのキーを表します。
     */
    private static final int SORT_ITEM_KEY_BLRANK = 1;

    /**
     * エリアのキーを表します。
     */
    private static final int SORT_ITEM_KEY_SITEN = 2;

    /**
     * 県域のキーを表します。
     */
    private static final int SORT_ITEM_KEY_EIGYO = 3;

    /**
     * サービスセンタのキーを表します。
     */
    private static final int SORT_ITEM_KEY_SC = 4;

    /**
     * ビルのキーを表します。
     */
    private static final int SORT_ITEM_KEY_BILL = 5;

    /**
     * ソートキーです。
     */
    private static final int[] SORT_KEY = {
        SORT_ITEM_KEY_ALARM_DATE,
        SORT_ITEM_KEY_BLRANK,
        SORT_ITEM_KEY_SITEN,
        SORT_ITEM_KEY_EIGYO,
        SORT_ITEM_KEY_SC,
        SORT_ITEM_KEY_BILL
    };

    /**
     * ソート順です。
     */
    private static final boolean[] SORT_ORDER = {
        false, true, true, true, true, true
    };

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    PowerfailMonitorUpdBilListComparator() {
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
        PowerfailMonitorUpdBilListBillInfo billInfo1 =
            ((PowerfailMonitorUpdBilListRowGroup) o1).getBillInfo();
        // 比較対象の2番目のビル状況一覧機能で使用する警報情報を取得
        PowerfailMonitorUpdBilListBillInfo billInfo2 =
            ((PowerfailMonitorUpdBilListRowGroup) o2).getBillInfo();

        // 比較結果
        int result = RESULT_EQUAL;
        // 並べ替え条件数
        int conditionSize = SORT_KEY.length;

        for (int i = 0; i < conditionSize; i++) {
            result = billInfoCompare(SORT_KEY[i], SORT_ORDER[i], billInfo1, billInfo2);
            if (result != RESULT_EQUAL) {
                break;
            }
        }
        return result;
    }

    /**
     * <p>[概 要] 順序付けのために 2 つの int を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param int1 比較対象の最初の int
     * @param int2 比較対象の 2 番目の int
     * @return 最初の int が 2 番目の int より小さい場合は負の整数、
     *          両方が等しい場合は 0、
     *          最初の int が 2 番目の int より大きい場合は正の整数
     */
    private int intCompare(int int1, int int2) {

        // int1 及び int2 が null の場合
        if (int1 == NullValueConstants.INT_NULL && int2 == NullValueConstants.INT_NULL) {

            // 共に null の場合は等しい
            return RESULT_EQUAL;
        }

        // int2 が null の場合
        if (int2 == NullValueConstants.INT_NULL) {

            // int2 が null なので int1 を大とする（int1 が上）
            return RESULT_SMALL;
        }

        // int1 が null の場合
        if (int1 == NullValueConstants.INT_NULL) {

            // int1 が null なので int2 を大とする（int1 が下）
            return RESULT_LARGE;
        }
        return int1 - int2;
    }

    /**
     * <p>[概 要] 順序付けのために 2 つの String を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param str1 比較対象の最初の String
     * @param str2 比較対象の 2 番目の String
     * @return 最初の String が 2 番目の String より小さい場合は負の整数、
     *          両方が等しい場合は 0、
     *          最初の String が 2 番目の String より大きい場合は正の整数
     */
    private int stringCompare(String str1, String str2) {

        // str1 及び str2 が null の場合
        if (str1 == null && str2 == null) {

            // 共に null の場合は等しい
            return RESULT_EQUAL;
        }

        // str2 が null の場合
        if (str2 == null) {

            // str2 が null なので str1 を大とする（str1 が上）
            return RESULT_SMALL;
        }

        // str1 が null の場合
        if (str1 == null) {

            // str1 が null なので str2 を大とする（str1 が下）
            return RESULT_LARGE;
        }

        return str1.compareTo(str2);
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

            // date1 が null なので date2 を大とする（date1 が下）
            return RESULT_LARGE;
        }

        return date1.compareTo(date2);
    }

    /**
     * <p>[概 要] 順序付けのために 2 つの 警報情報 を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selection ソートキーのコード
     * @param order 昇順フラグ
     * @param billInfo1 比較対象の最初の警報情報
     * @param billInfo2 比較対象の 2 番目の警報情報
     * @return 最初の警報情報が 2 番目の警報情報より小さい場合は負の整数、
     *          両方が等しい場合は 0、
     *          最初の警報情報が 2 番目の警報情報より大きい場合は正の整数
     */
    private int billInfoCompare(int selection, boolean order,
            PowerfailMonitorUpdBilListBillInfo billInfo1,
            PowerfailMonitorUpdBilListBillInfo billInfo2) {

        // 比較結果
        int result = RESULT_EQUAL;

        switch(selection) {

        // 警報日時
        case SORT_ITEM_KEY_ALARM_DATE:

            // 警報日時を比較して結果を取得
            result = dateCompare(billInfo1.getSortDate(), billInfo2.getSortDate());
            break;

        // ビルランク
        case SORT_ITEM_KEY_BLRANK:

            // ビルランクを比較して結果を取得
            result = intCompare(billInfo1.getBlrankCd(), billInfo2.getBlrankCd());
            break;

        // エリア
        case SORT_ITEM_KEY_SITEN:

            // ブロック支店ＣＤを比較して結果を取得
            result = intCompare(billInfo1.getSitenCd(), billInfo2.getSitenCd());
            break;

        // 県域
        case SORT_ITEM_KEY_EIGYO:

            // 県域支店ＣＤを比較して結果を取得
            result = intCompare(billInfo1.getEigyoCd(), billInfo2.getEigyoCd());
            break;

        // サービスセンタ
        case SORT_ITEM_KEY_SC:

            // サービスセンタＣＤを比較して結果を取得
            result = intCompare(billInfo1.getScCd(), billInfo2.getScCd());
            break;

        // ビル
        case SORT_ITEM_KEY_BILL:

            // ビル読み仮名を比較して結果を取得
            result = stringCompare(billInfo1.getBillKnm(), billInfo2.getBillKnm());
            break;

        default:
            break;
        }

        // 結果を返却
        if (!order) {
            return result * (-1);
        }
        return result;
    }
}

/*
 * $Log: PowerfailMonitorUpdBilListComparator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
