package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmlist;

import java.util.Comparator;
import java.util.Date;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 警報確認一覧機能で使用する行グループのコレクションで「全体順序付け」を行う比較関数です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/15 CWK2-0045 PT 対応。
 *            2007/01/10 v2_2-02 変更。
 *            2007/11/03 v3_1-23 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 * @author 2007/01/10 方頴慧 v2_2-02 変更
 * @author 2007/11/03 方頴慧　v3_1-23 変更
 */
public final class ConfirmAlarmListComparator implements Comparator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmListComparator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
     * 入力可能な並べ替え条件数です。
     */
    //v3_1-23 変更行
    //private static final int SORT_ITEM_COUNT = 4;
    private static final int SORT_ITEM_COUNT = 5;
    //v3_1-23 追加開始
    /**
     * ＳＭＪのキーを表します。
     */

    private static final String SORT_ITEM_CODE_SMJ = "ＳＭＪ";
    //v3_1-23 追加終了

    /**
     * 警報状態のキーを表します。
     */

    private static final String SORT_ITEM_CODE_STATUS = "警報状態";

    /**
     * 警報種別のキーを表します。
     */

    private static final String SORT_ITEM_CODE_KIND = "警報種別";

    /**
     * ビルランクのキーを表します。
     */

    private static final String SORT_ITEM_CODE_BLRANK = "ビルランク";

    /**
     * 最古未確認警報日時のキーを表します。
     */

    private static final String SORT_ITEM_CODE_DATE = "警報日時";

    /**
     * 優先されるキーのコードです。
     */
    private String[] priorityCode;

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
    public ConfirmAlarmListComparator(String[] priorityCode, boolean[] priorityOrder) {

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
        //v2_2-02 変更開始
        // 比較対象の最初の警報確認一覧機能で使用する警報情報を取得
        //ConfirmAlarmListAlarmInfo alarmInfo1 =
        //((ConfirmAlarmListRowGroup) o1).getAlarmInfo();

        // 比較対象の2番目の警報確認一覧機能で使用する警報情報を取得
        //ConfirmAlarmListAlarmInfo alarmInfo2 =
          //((ConfirmAlarmListRowGroup) o2).getAlarmInfo();
        //比較対象の最初の警報確認一覧機能で使用する警報情報を取得
        ConfirmAlarmListAlarmInfo alarmInfo1 =
            (ConfirmAlarmListAlarmInfo) o1;
        //比較対象の2番目の警報確認一覧機能で使用する警報情報を取得
        ConfirmAlarmListAlarmInfo alarmInfo2 =
            (ConfirmAlarmListAlarmInfo) o2;
        //v2_2-02 変更終了
        // 比較結果
        int result = RESULT_EQUAL;
        for (int i = 0; i < SORT_ITEM_COUNT; i++) {
            result = alarmInfoCompare(priorityCode[i], priorityOrder[i],
                    alarmInfo1, alarmInfo2);
            if (result != RESULT_EQUAL) {
                return result;
            }
        }
        return result;
    }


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
    private int alarmInfoCompare(String selection, boolean order,
            ConfirmAlarmListAlarmInfo alarmInfo1, ConfirmAlarmListAlarmInfo alarmInfo2) {

        // 比較結果
        int result = RESULT_EQUAL;
        //v3_1-23 変更開始
        //v2_2-02 更新開始
        //優先されるキーのコードが「警報状態」の場合
        //if (SORT_ITEM_CODE_STATUS.equals(selection.trim())) {

        //    result = isExistsGenCompare(alarmInfo1.isExistsGen(),
        //            alarmInfo2.isExistsGen());
        //    //優先されるキーのコードが「警報種別」の場合
        //} else if (SORT_ITEM_CODE_KIND.equals(selection.trim())) {
        //    result = intCompare(alarmInfo1.getAlarmKindCd(),
        //            alarmInfo2.getAlarmKindCd());
        //    //優先されるキーのコードが「ビルランク」の場合
        //} else if (SORT_ITEM_CODE_BLRANK.equals(selection.trim())) {
        //    result = intCompare(alarmInfo1.getBlrankCd(),
        //            alarmInfo2.getBlrankCd());
        //    //優先されるキーのコードが「警報日時」の場合
        //} else if (SORT_ITEM_CODE_DATE.equals(selection.trim())) {

        //    result = dateCompare(alarmInfo1.getUnconfirmAlarmGenDt(),
        //            alarmInfo2.getUnconfirmAlarmGenDt());
        //}
        //v2_2-02 更新終了
        //優先されるキーのコードが「ＳＭＪ」の場合
        if (SORT_ITEM_CODE_SMJ.equals(selection.trim())) {

            result = intCompare(alarmInfo1.getSmjAlarmStateCd(),
                    alarmInfo2.getSmjAlarmStateCd());
            //優先されるキーのコードが「警報状態」の場合
        } else if (SORT_ITEM_CODE_STATUS.equals(selection.trim())) {

            result = isExistsGenCompare(alarmInfo1.isExistsGen(),
                    alarmInfo2.isExistsGen());
            //優先されるキーのコードが「警報種別」の場合
        } else if (SORT_ITEM_CODE_KIND.equals(selection.trim())) {
            result = intCompare(alarmInfo1.getAlarmKindCd(),
                    alarmInfo2.getAlarmKindCd());
            //優先されるキーのコードが「ビルランク」の場合
        } else if (SORT_ITEM_CODE_BLRANK.equals(selection.trim())) {
            result = intCompare(alarmInfo1.getBlrankCd(),
                    alarmInfo2.getBlrankCd());
            //優先されるキーのコードが「警報日時」の場合
        } else if (SORT_ITEM_CODE_DATE.equals(selection.trim())) {

            result = dateCompare(alarmInfo1.getUnconfirmAlarmGenDt(),
                    alarmInfo2.getUnconfirmAlarmGenDt());
        }
        //v3_1-23 変更終了
        if (!order) {
            result *= -1;
        }
        return result;
    }

    /**
     * <p>[概 要] 警報情報が発生復旧かどうかを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flag1 比較対象の最初の flag1
     * @param flag2 比較対象の 2 番目の flag2
     * @return 最初の flag が true 2 番目の flag false場合は負の整数、
     *          両方が等しい場合は 0、
     *          最初の flag が false 2 番目の flag true場合は正の整数
     */
    private int isExistsGenCompare(boolean flag1, boolean flag2) {

        if (flag1 == true && flag2 ==true) {
            //共に true の場合は等しい
            return RESULT_EQUAL;
        }
        if (flag1 == true){
            //flag1 が true なので flag1 を大とする（flag1 が上）
            return RESULT_SMALL;
        }
        if (flag2 ==true) {
            //flag2 が true なので flag2 を大とする（flag2 が上）  
            return RESULT_LARGE;
        }
        return RESULT_EQUAL;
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

            // int1 が null なので int2 大とする（int1 が下）
            return RESULT_LARGE;
        }
        return int1 - int2;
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
}

/*
 * $Log: ConfirmAlarmListComparator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
