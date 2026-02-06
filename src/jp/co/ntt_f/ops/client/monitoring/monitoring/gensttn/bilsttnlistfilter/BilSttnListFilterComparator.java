package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttnlistfilter;

import java.util.Comparator;
import java.util.Date;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] ビル状況一覧フィルタ機能で使用する行グループのコレクションで「全体順序付け」を行う比較関数です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 */
final class BilSttnListFilterComparator implements Comparator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnListFilterComparator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
     * 入力可能な並べ替え条件数です。
     */
    private static final int SORT_ITEM_COUNT = 3;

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
    BilSttnListFilterComparator(String[] priorityCode, boolean[] priorityOrder) {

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

        // 比較対象の最初のビル状況一覧フィルタ機能で使用する警報情報を取得
        BilSttnListFilterAlarmInfo alarmInfo1 = ((BilSttnListFilterRowGroup) o1).getAlarmInfo();
        // 比較対象の2番目のビル状況一覧フィルタ機能で使用する警報情報を取得
        BilSttnListFilterAlarmInfo alarmInfo2 = ((BilSttnListFilterRowGroup) o2).getAlarmInfo();

        // 比較結果
        int result;

        for (int i = 0; i < SORT_ITEM_COUNT; i++) {

            // 優先されるキーのコードが「エリア」の場合
            if (priorityCode[i].equals("0")) {

                // ブロック支店ＣＤを比較して結果を取得
                result = intCompare(alarmInfo1.getSitenCd(), alarmInfo2.getSitenCd(), priorityOrder[i]);
            // 優先されるキーのコードが「県域」の場合
            } else if (priorityCode[i].equals("2")) {

                // 県域支店ＣＤを比較して結果を取得
                result = intCompare(alarmInfo1.getEigyoCd(), alarmInfo2.getEigyoCd(), priorityOrder[i]);
            // 優先されるキーのコードが「サービスセンタ」の場合
            } else if (priorityCode[i].equals("32")) {

                // サービスセンタＣＤを比較して結果を取得
                result = intCompare(alarmInfo1.getScCd(), alarmInfo2.getScCd(), priorityOrder[i]);
            // 優先されるキーのコードが「ビルランク」の場合
            } else if (priorityCode[i].equals("27")) {

                // ビルランクＣＤを比較して結果を取得
                result = intCompare(alarmInfo1.getBlrankCd(), alarmInfo2.getBlrankCd(), priorityOrder[i]);
            // 優先されるキーのコードが「ビル」の場合
            } else if (priorityCode[i].equals("6")) {

                //  ビル読み仮名を比較して結果を取得
                result = stringCompare(alarmInfo1.getBillKnm(), alarmInfo2.getBillKnm(), priorityOrder[i]);
            // 優先されるキーのコードが「資産管理会社」の場合
            } else if (priorityCode[i].equals("34")) {

                // 資産管理会社ＣＤを比較して結果を取得
                result = intCompare(alarmInfo1.getKSisnkaiCd(), alarmInfo2.getKSisnkaiCd(), priorityOrder[i]);
            // 優先されるキーのコードが「ＳＭＪ(M系)」の場合
            } else if (priorityCode[i].equals("10")) {

                // ＳＭＪ(M系)件数を比較して結果を取得
                result = intCompare(alarmInfo1.getSmjMnCnt(), alarmInfo2.getSmjMnCnt(), priorityOrder[i]);
            // 優先されるキーのコードが「ＳＭＪ(B系)」の場合
            } else if (priorityCode[i].equals("40")) {

                // ＳＭＪ(B系)件数を比較して結果を取得
                result = intCompare(alarmInfo1.getSmjBCnt(), alarmInfo2.getSmjBCnt(), priorityOrder[i]);
            // 優先されるキーのコードが「ＭＪ(M系)」の場合
            } else if (priorityCode[i].equals("11")) {

                // ＭＪ(M系)件数を比較して結果を取得
                result = intCompare(alarmInfo1.getMjMnCnt(), alarmInfo2.getMjMnCnt(), priorityOrder[i]);
             // 優先されるキーのコードが「ＭＪ(B系)」の場合
            } else if (priorityCode[i].equals("41")) {

                // ＭＪ(B系)件数を比較して結果を取得
                result = intCompare(alarmInfo1.getMjBCnt(), alarmInfo2.getMjBCnt(), priorityOrder[i]);
            // 優先されるキーのコードが「ＭＮ(M系)」の場合
            } else if (priorityCode[i].equals("12")) {

                // ＭＮ(M系)件数を比較して結果を取得
                result = intCompare(alarmInfo1.getMnMnCnt(), alarmInfo2.getMnMnCnt(), priorityOrder[i]);
            // 優先されるキーのコードが「ＭＮ(B系)」の場合
            } else if (priorityCode[i].equals("42")) {

                // ＭＮ(B系)件数を比較して結果を取得
                result = intCompare(alarmInfo1.getMnBCnt(), alarmInfo2.getMnBCnt(), priorityOrder[i]);
            // 優先されるキーのコードが「通信異常(M系)」の場合
            } else if (priorityCode[i].equals("13")) {

                // 通信異常(M系)件数を比較して結果を取得
                result = intCompare(alarmInfo1.getCommTrblMnCnt(), alarmInfo2.getCommTrblMnCnt(), priorityOrder[i]);
            // 優先されるキーのコードが「通信異常(B系)」の場合
            } else if (priorityCode[i].equals("43")) {

                // 通信異常(B系)件数を比較して結果を取得
                result = intCompare(alarmInfo1.getCommTrblBCnt(), alarmInfo2.getCommTrblBCnt(), priorityOrder[i]);
            // 優先されるキーのコードが「停電(M系)」の場合
            } else if (priorityCode[i].equals("14")) {

                // 停電(M系)件数を比較して結果を取得
                result = intCompare(alarmInfo1.getPowerFailMnCnt(), alarmInfo2.getPowerFailMnCnt(), priorityOrder[i]);
            // 優先されるキーのコードが「停電(B系)」の場合
            } else if (priorityCode[i].equals("44")) {

                // 停電(B系)件数を比較して結果を取得
                result = intCompare(alarmInfo1.getPowerFailBCnt(), alarmInfo2.getPowerFailBCnt(), priorityOrder[i]);
            // 優先されるキーのコードが「警報発生日時」の場合
            } else if (priorityCode[i].equals("28")) {

                // 警報発生日時を比較して結果を取得
                result = dateCompare(alarmInfo1.getUdgenAlarmGenDt(),
                        alarmInfo2.getUdgenAlarmGenDt(), priorityOrder[i]);
            } else {

                // 等しい比較結果を設定
                result = RESULT_EQUAL;
            }

            // 比較結果が等しくない場合
            if (result != RESULT_EQUAL) {

                return result;
            }
        }
        return RESULT_EQUAL;

    }

    /**
     * <p>[概 要] 順序付けのために 2 つの Date を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param date1 比較対象の最初の Date
     * @param date2 比較対象の 2 番目の Date
     * @param orderFlag 順序を示すフラグ
     * @return 最初の Date が 2 番目の Date より小さい場合は負の整数、
     *          両方が等しい場合は 0、
     *          最初の Date が 2 番目の Date より大きい場合は正の整数
     */
    private int dateCompare(Date date1, Date date2, boolean orderFlag) {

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

        // 順序を示すフラグが昇順の場合
        if (orderFlag) {

            // date1 と date2 の順序を比較
            return date1.compareTo(date2);
        // 順序を示すフラグが降順の場合
        } else {

            // date2 と date1 の順序を比較
            return date2.compareTo(date1);
        }
    }

    /**
     * <p>[概 要] 順序付けのために 2 つの int を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param int1 比較対象の最初の int
     * @param int2 比較対象の 2 番目の int
     * @param orderFlag 順序を示すフラグ
     * @return 最初の int が 2 番目の int より小さい場合は負の整数、
     *          両方が等しい場合は 0、
     *          最初の int が 2 番目の int より大きい場合は正の整数
     */
    private int intCompare(int int1, int int2, boolean orderFlag) {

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

        // 順序を示すフラグが昇順の場合
        if (orderFlag) {

            // int1 と int2 の順序を比較
            return (int1 < int2 ? RESULT_SMALL : (int1 == int2 ? RESULT_EQUAL : RESULT_LARGE));
        // 順序を示すフラグが降順の場合
        } else {

            // int1 と int2 の順序を比較
            return (int2 < int1 ? RESULT_SMALL : (int1 == int2 ? RESULT_EQUAL : RESULT_LARGE));
        }
    }

    /**
     * <p>[概 要] 順序付けのために 2 つの String を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param str1 比較対象の最初の String
     * @param str2 比較対象の 2 番目の String
     * @param orderFlag 順序を示すフラグ
     * @return 最初の String が 2 番目の String より小さい場合は負の整数、
     *          両方が等しい場合は 0、
     *          最初の String が 2 番目の String より大きい場合は正の整数
     */
    private int stringCompare(String str1, String str2, boolean orderFlag) {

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

            // str1 が null なので str2 大とする（str1 が下）
            return RESULT_LARGE;
        }

        // 順序を示すフラグが昇順の場合
        if (orderFlag) {

            // str1 と str2 の順序を比較
            return str1.compareTo(str2);
        // 順序を示すフラグが降順の場合
        } else {

            // str2 と str1 の順序を比較
            return str2.compareTo(str1);
        }
    }
}

/*
 * $Log: BilSttnListFilterComparator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */