package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail;

import java.util.Comparator;
import java.util.Date;

/**
 * <p>[概 要] ビル状況詳細機能で使用する行グループのコレクションで「全体順序付け」を行う比較関数です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 辻本 雅章
 */
public class BilSttnDetailComparator implements Comparator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnDetailComparator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 比較元行です。
     */
    private BilSttnDetailAlarmInfo armInfo1 = null;

    /**
     * 比較先行です。
     */
    private BilSttnDetailAlarmInfo armInfo2 = null;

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
    private static final int SORT_ITEM_COUNT = 6;

    /**
     * 未選択時に設定されるキーコードです。
     */
    public static final String SORT_ITEM_INDEX_ZERO = "00";

    /**
     * 「設備（機器品名ＣＤ）」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_KIKI = "01";

    /**
     * 「警報種別」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_KEIHOUSBT = "02";

    /**
     * 「発生日時」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_ALARMGENDT = "03";

    /**
     * 「警報内容」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_KEIHOU = "04";

    /**
     * 「対応分類」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_TAIOUBUNRUI = "05";

    /**
     * 「設備（監視装置名称（個別））」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_SOTNM2 = "06";

    /**
     * 「設備（号器）」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_GOKI = "07";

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
    public BilSttnDetailComparator(String[] priorityCode, boolean[] priorityOrder) {

        this.priorityCode = editPriorityCode(priorityCode);
        this.priorityOrder = editPriorityOrder(priorityCode, priorityOrder);
    }

    /**
     * <p>[概 要] 順序付けのために 2 つの引数を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param o1 比較元行
     * @param o2 比較先行
     * @return 最初の引数が 2 番目の引数より小さい場合は負の整数、
     *          両方が等しい場合は 0、最初の引数が 2 番目の引数より大きい場合は正の整数
     */
    public int compare(Object o1, Object o2) {

        this.armInfo1 = ((BilSttnDetailRowGroup) o1).getAlarmInfo();
        this.armInfo2 = ((BilSttnDetailRowGroup) o2).getAlarmInfo();

        for (int i = 0; i < SORT_ITEM_COUNT; i++) {
            if (priorityCode[i] == null) {
                continue;
            } else if (priorityCode[i].equals(SORT_ITEM_INDEX_ZERO)) {
                continue;
            } else if (priorityCode[i].equals(SORT_ITEM_INDEX_KIKI)) {
                // 設備（機器品名ＣＤ）
                if (armInfo1.getKikiCd() == armInfo2.getKikiCd()) {
                    continue;
                }
                return longCompare(armInfo1.getKikiCd(), armInfo2.getKikiCd(), priorityOrder[i]);
            } else if (priorityCode[i].equals(SORT_ITEM_INDEX_KEIHOUSBT)) {
                // 警報種別ＣＤ
                if (armInfo1.getKeihousbtCd() == armInfo2.getKeihousbtCd()) {
                    continue;
                }
                return intCompare(armInfo1.getKeihousbtCd(), armInfo2.getKeihousbtCd(), priorityOrder[i]);
            } else if (priorityCode[i].equals(SORT_ITEM_INDEX_ALARMGENDT)) {
                //警報発生日時
                if (cmpareDate(armInfo1.getAlarmGenDt(), armInfo2.getAlarmGenDt())) {
                    continue;
                }
                return dateCompare(armInfo1.getAlarmGenDt(), armInfo2.getAlarmGenDt(), priorityOrder[i]);
            } else if (priorityCode[i].equals(SORT_ITEM_INDEX_KEIHOU)) {
                //警報内容ＣＤ
                if (armInfo1.getKeihouCd() == armInfo2.getKeihouCd()) {
                    continue;
                }
                return intCompare(armInfo1.getKeihouCd(), armInfo2.getKeihouCd(), priorityOrder[i]);
            } else if (priorityCode[i].equals(SORT_ITEM_INDEX_TAIOUBUNRUI)) {
                //対応分類ＣＤ
                if (armInfo1.getTaioubunruiCd() == armInfo2.getTaioubunruiCd()) {
                    continue;
                }
                return intCompare(armInfo1.getTaioubunruiCd(), armInfo2.getTaioubunruiCd(), priorityOrder[i]);
            } else if (priorityCode[i].equals(SORT_ITEM_INDEX_SOTNM2)) {
                // 設備（監視装置名称（個別））
                int sortResult = stringCompare(
                        armInfo1.getNewestSotNm2(), armInfo2.getNewestSotNm2(), priorityOrder[i]);
                if (sortResult == RESULT_EQUAL) {
                    // 設備（監視装置名称（個別））が等価の場合
                    // 次の条件検索
                    continue;
                } else {
                    return sortResult;
                }
            } else if (priorityCode[i].equals(SORT_ITEM_INDEX_GOKI)) {
                // 設備（号器）
                if (armInfo1.getNewestGoki() == armInfo2.getNewestGoki()) {
                    continue;
                }
                return intCompare(armInfo1.getNewestGoki(), armInfo2.getNewestGoki(), priorityOrder[i]);
            }
        }

        return RESULT_EQUAL;
    }

    /**
     * <p>[概 要] 2 つの日付が等しいかどうかをミリ秒まで比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param aDate 日付Ａ
     * @param bDate 日付Ｂ
     * @return ミリ秒まで比較し等しい場合true
     */
    private boolean cmpareDate(Date aDate, Date bDate) {

        // 日付が等しい場合
        if ((aDate == null && bDate == null)
                || (aDate != null && aDate.equals(bDate))) {
            return true;
        }

        return false;
    }

    /**
     * <p>[概 要] 順序付けのために2つのint値を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i1 比較対象の最初のint値
     * @param i2 比較対象の2番目のint値
     * @param topDown 昇順降順フラグ
     * @return 昇順降順フラグが昇順の場合:最初の引数が2番目の引数より小さい場合は負の整数、両方が等しい場合は0、
     *          最初の引数が2番目の引数より大きい場合は正の整数<br>
     *          昇順降順フラグが降順の場合:最初の引数が2番目の引数より小さい場合は正の整数、両方が等しい場合は0、
     *          最初の引数が2番目の引数より大きい場合は負の整数
     */
    private int intCompare(int i1, int i2, boolean topDown) {

        if (topDown) {
            // 昇順の場合
            // 大小の比較
            if (i1 < i2) {
                // i1がi2より小さい場合、負の整数を返す
                return RESULT_SMALL;
            } else if (i1 > i2) {
                // i1がi2より大きい場合、正の整数を返す
                return RESULT_LARGE;
            }

        } else {
            // 降順の場合
            // 大小の比較
            if (i1 < i2) {
                // i1がi2より小さい場合、正の整数を返す
                return RESULT_LARGE;
            } else if (i1 > i2) {
                // i1がi2より大きい場合、負の整数を返す
                return RESULT_SMALL;
            }
        }

        // 等価の場合
        // (この条件は事前に判定されているので、基本的に処理されない。よって最後に判定する)
        return RESULT_EQUAL;
    }

    /**
     * <p>[概 要] 順序付けのために2つのlong値を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param l1 比較対象の最初のlong値
     * @param l2 比較対象の2番目のlong値
     * @param topDown 昇順降順フラグ
     * @return 昇順降順フラグが昇順の場合:最初の引数が2番目の引数より小さい場合は負の整数、両方が等しい場合は0、
     *          最初の引数が2番目の引数より大きい場合は正の整数<br>
     *          昇順降順フラグが降順の場合:最初の引数が2番目の引数より小さい場合は正の整数、両方が等しい場合は0、
     *          最初の引数が2番目の引数より大きい場合は負の整数
     */
    private int longCompare(long l1, long l2, boolean topDown) {

        if (topDown) {
            // 昇順の場合
            // 大小の比較
            if (l1 < l2) {
                // l1がl2より小さい場合、負の整数を返す
                return RESULT_SMALL;
            } else if (l1 > l2) {
                // l1がl2より大きい場合、正の整数を返す
                return RESULT_LARGE;
            }

        } else {
            // 降順の場合
            // 大小の比較
            if (l1 < l2) {
                // l1がl2より小さい場合、正の整数を返す
                return RESULT_LARGE;
            } else if (l1 > l2) {
                // l1がl2より大きい場合、負の整数を返す
                return RESULT_SMALL;
            }
        }

        // 等価の場合
        // (この条件は事前に判定されているので、基本的に処理されない。よって最後に判定する)
        return RESULT_EQUAL;
    }

    /**
     * <p>[概 要] 順序付けのために2つの日付を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param aDate 比較対象の最初の日付
     * @param bDate 比較対象の2番目の日付
     * @param topDown 昇順降順フラグ
     * @return 昇順降順フラグが昇順の場合:最初の引数が2番目の引数より小さい場合は負の整数、両方が等しい場合は0、
     *          最初の引数が2番目の引数より大きい場合は正の整数<br>
     *          昇順降順フラグが降順の場合:最初の引数が2番目の引数より小さい場合は正の整数、両方が等しい場合は0、
     *          最初の引数が2番目の引数より大きい場合は負の整数
     */
    private int dateCompare(Date aDate, Date bDate, boolean topDown) {

        if (topDown) {
            // 昇順の場合
            // 大小の比較
            return aDate.compareTo(bDate);

        } else {
            // 降順の場合
            // 大小の比較
            return bDate.compareTo(aDate);
        }
    }

    /**
     * <p>[概 要] 順序付けのために2つのStringを比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param str1 比較対象の最初のString
     * @param str2 比較対象の2番目のString
     * @param topDown 順序を示すフラグ
     * @return 最初のStringが2番目のStringより小さい場合は負の整数、
     *          両方が等しい場合は0、
     *          最初のStringが2番目のStringより大きい場合は正の整数
     */
    private int stringCompare(String str1, String str2, boolean topDown) {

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
        if (topDown) {
            // str1 と str2 の順序を比較
            return str1.compareTo(str2);
        // 順序を示すフラグが降順の場合
        } else {

            // str2 と str1 の順序を比較
            return str2.compareTo(str1);
        }
    }

    /**
     * <p>[概 要] 並べ替えの優先されるキーのコードを編集します。</p>
     * <p>[詳 細] 画面側では１項目に対して１ソート条件しか設定できないため、
     *            １項目に対して複数ソート条件設定する場合に使用。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPriorityCode 優先されるキーのコード（編集元）
     * @return 優先されるキーのコード（編集先）
     */
    private String[] editPriorityCode(String[] newPriorityCode) {

        // 編集先の配列
        String[] editPriorityCode = new String[SORT_ITEM_COUNT];
        // 編集先の配列のカウント
        int editCnt = 0;

        // 編集元の配列のサイズ分処理繰返し
        for (int i = 0; i < newPriorityCode.length; i++) {

            // 配列の要素がnullの場合
            if (newPriorityCode[i] == null) {
                continue;
            }

            // 優先キーのコードが「設備」の場合
            // 編集先の配列に「機器品名ＣＤ」「監視装置名称（個別）」「号器」の３つ設定
            if (newPriorityCode[i].equals(SORT_ITEM_INDEX_KIKI)) {
                // 優先キーのコードに「機器品名ＣＤ」を設定
                editPriorityCode[editCnt] = SORT_ITEM_INDEX_KIKI;
                // 編集先の配列のカウントアップ
                editCnt++;
                // 優先先のコードに「監視装置名称（個別）」を設定
                editPriorityCode[editCnt] = SORT_ITEM_INDEX_SOTNM2;
                // 編集先の配列のカウントアップ
                editCnt++;
                // 優先先のコードに「号器」を設定
                editPriorityCode[editCnt] = SORT_ITEM_INDEX_GOKI;
                // 編集先の配列のカウントアップ
                editCnt++;
            } else {
                // 編集元のソートキーを編集先に設定
                editPriorityCode[editCnt] = newPriorityCode[i];
                // 編集先の配列のカウントアップ
                editCnt++;
            }
        }

        return editPriorityCode;
    }

    /**
     * <p>[概 要] 並べ替えの優先されるキーの昇順・降順条件を編集します。</p>
     * <p>[詳 細] 画面側では１項目に対して１ソート条件しか設定できないため、
     *            １項目に対して複数ソート条件設定する場合に使用。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPriorityCode 優先されるキーのコード
     * @param newPriorityOrder 優先されるキーの昇順・降順（編集元）
     * @return 優先されるキーの昇順・降順（編集先）
     */
    private boolean[] editPriorityOrder(String[] newPriorityCode, boolean[] newPriorityOrder) {

        // 編集先の配列
        boolean[] editPriorityOrder = new boolean[SORT_ITEM_COUNT];
        // 編集先の配列のカウント
        int editCnt = 0;

        // 優先されるキーのコード配列のサイズ分処理繰返し
        for (int i = 0; i < newPriorityCode.length; i++) {

            // 配列の要素がnullの場合
            if (newPriorityCode[i] == null) {
                continue;
            }

            // 優先キーのコードが「設備」の場合
            // 編集先の配列に「機器品名ＣＤ」「監視装置名称（個別）」「号器」の３つ分昇順・降順設定
            if (newPriorityCode[i].equals(SORT_ITEM_INDEX_KIKI)) {
                // 優先キーの昇順・降順に「機器品名ＣＤ」分の昇順・降順設定
                editPriorityOrder[editCnt] = newPriorityOrder[i];
                // 編集先の配列のカウントアップ
                editCnt++;
                // 優先先のコードに「監視装置名称（個別）」分の昇順・降順設定
                editPriorityOrder[editCnt] = newPriorityOrder[i];
                // 編集先の配列のカウントアップ
                editCnt++;
                // 優先先のコードに「号器」分の昇順・降順設定
                editPriorityOrder[editCnt] = newPriorityOrder[i];
                // 編集先の配列のカウントアップ
                editCnt++;
            } else {
                // 編集元の昇順・降順を編集先に設定
                editPriorityOrder[editCnt] = newPriorityOrder[i];
                // 編集先の配列のカウントアップ
                editCnt++;
            }
        }

        return editPriorityOrder;
    }
}

/*
 * $Log: BilSttnDetailComparator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */