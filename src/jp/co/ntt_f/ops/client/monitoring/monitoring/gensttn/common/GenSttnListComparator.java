package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common;

import java.util.Comparator;
import java.util.Date;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.jtable.AbstractGenSttnListRowGroup;
/**
 * <p>[概 要] 発生状況一覧機能で使用する行グループのコレクションで「全体順序付け」を行う比較関数です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2007/10/31 v3_1-43 変更</p>
 * <p>[履 歴] 2026/02/20 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005, 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武藤 達彦
 * @author 2007/10/31 宮澤 宇寛 v3_1-43 変更
 * @author 2026/02/20 申 晙燮 IV-V1-2-1 変更
 */
public final class GenSttnListComparator implements Comparator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenSttnListComparator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
     * 「エリア」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_SITEN = "01";

    /**
     * 「県域」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_EIGYO = "02";

    /**
     * 「サービスセンタ」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_SC = "03";

    /**
     * 「ビルランク」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_BLRANK = "04";

    /**
     * 「ビル」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_BILLKNM = "05";

    /**
     * 「フロア」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_FLOOR = "06";

    /**
     * 「設備（機器品名ＣＤ）」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_KIKI = "07";

    /**
     * 「警報種別」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_KEIHOUSBT = "08";

    /**
     * 「発生日時」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_ALARMGENDT = "09";

    /**
     * 「警報内容」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_KEIHOU = "10";

    /**
     * 「対応分類」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_TAIOUBUNRUI = "11";

    /**
     * 「設備（監視装置名称（個別））」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_SOTNM2 = "12";

    /**
     * 「設備（号器）」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_GOKI = "13";

    //v3_1-43 追加開始
    /**
     * 「最新Ｍ系異常中フラグ」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_MTROUBLECFLG = "14";
    //v3_1-43 追加終了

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
    public GenSttnListComparator(String[] priorityCode, boolean[] priorityOrder) {
        this.priorityCode = editPriorityCode(priorityCode);
        this.priorityOrder = editPriorityOrder(priorityCode, priorityOrder);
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

        AbstractGenSttnListAlarmInfo alarmInfo1;
        AbstractGenSttnListAlarmInfo alarmInfo2;

        if (o1 instanceof AbstractGenSttnListRowGroup) {
            // 比較対象の最初の発生状況一覧機能で使用する警報情報を取得
            alarmInfo1 = ((AbstractGenSttnListRowGroup) o1).getAlarmInfo();
        } else {
            alarmInfo1 = (AbstractGenSttnListAlarmInfo) o1;
        }

        if (o2 instanceof AbstractGenSttnListRowGroup) {
            // 比較対象の2番目の発生状況一覧機能で使用する警報情報を取得
            alarmInfo2 = ((AbstractGenSttnListRowGroup) o2).getAlarmInfo();
        } else {
            alarmInfo2 = (AbstractGenSttnListAlarmInfo) o2;
        }

        // 比較結果
        int result;

        for (int i = 0; i < SORT_ITEM_COUNT; i++) {

            if (priorityCode[i] == null) {
                continue;
            // 優先されるキーのコードが「エリア」の場合
            } else if (priorityCode[i].equals(SORT_ITEM_INDEX_SITEN)) {

                // ブロック支店ＣＤを比較して結果を取得
                result = intCompare(alarmInfo1.getSitenCd(), alarmInfo2.getSitenCd(), priorityOrder[i]);
            // 優先されるキーのコードが「県域」の場合
            } else if (priorityCode[i].equals(SORT_ITEM_INDEX_EIGYO)) {

                // 県域支店ＣＤを比較して結果を取得
                result = intCompare(alarmInfo1.getEigyoCd(), alarmInfo2.getEigyoCd(), priorityOrder[i]);
            // 優先されるキーのコードが「サービスセンタ」の場合
            } else if (priorityCode[i].equals(SORT_ITEM_INDEX_SC)) {

                // サービスセンタＣＤを比較して結果を取得
                result = intCompare(alarmInfo1.getScCd(), alarmInfo2.getScCd(), priorityOrder[i]);
            // 優先されるキーのコードが「ビルランク」の場合
            } else if (priorityCode[i].equals(SORT_ITEM_INDEX_BLRANK)) {

                // ビルランクＣＤを比較して結果を取得
                result = intCompare(alarmInfo1.getBlrankCd(), alarmInfo2.getBlrankCd(), priorityOrder[i]);
            // 優先されるキーのコードが「ビル」の場合
            } else if (priorityCode[i].equals(SORT_ITEM_INDEX_BILLKNM)) {

                // ビル読み仮名を比較して結果を取得
                result = stringCompare(alarmInfo1.getBillKnm(), alarmInfo2.getBillKnm(), priorityOrder[i]);
            // 優先されるキーのコードが「フロア」の場合
            } else if (priorityCode[i].equals(SORT_ITEM_INDEX_FLOOR)) {

                // フロアＣＤを比較して結果を取得
                result = intCompare(alarmInfo1.getFloorCd(), alarmInfo2.getFloorCd(), priorityOrder[i]);
            // 優先されるキーのコードが「設備（機器品名ＣＤ）」の場合
            } else if (priorityCode[i].equals(SORT_ITEM_INDEX_KIKI)) {

                // 機器品名ＣＤを比較して結果を取得
                result = longCompare(alarmInfo1.getKikiCd(), alarmInfo2.getKikiCd(), priorityOrder[i]);
            // 優先されるキーのコードが「警報種別」の場合
            } else if (priorityCode[i].equals(SORT_ITEM_INDEX_KEIHOUSBT)) {

                // 警報種別ＣＤを比較して結果を取得
                result = intCompare(alarmInfo1.getKeihousbtCd(), alarmInfo2.getKeihousbtCd(), priorityOrder[i]);
            // 優先されるキーのコードが「発生日時」の場合
            } else if (priorityCode[i].equals(SORT_ITEM_INDEX_ALARMGENDT)) {

                // 警報発生日時を比較して結果を取得
                result = dateCompare(alarmInfo1.getAlarmGenDt(), alarmInfo2.getAlarmGenDt(), priorityOrder[i]);
            // 優先されるキーのコードが「警報内容」の場合
            } else if (priorityCode[i].equals(SORT_ITEM_INDEX_KEIHOU)) {

                // 警報内容ＣＤを比較して結果を取得
                result = intCompare(alarmInfo1.getKeihouCd(), alarmInfo2.getKeihouCd(), priorityOrder[i]);
            // 優先されるキーのコードが「対応分類」の場合
            } else if (priorityCode[i].equals(SORT_ITEM_INDEX_TAIOUBUNRUI)) {

                // 対応分類ＣＤを比較して結果を取得
                result = intCompare(alarmInfo1.getTaioubunruiCd(), alarmInfo2.getTaioubunruiCd(), priorityOrder[i]);
            // 優先されるキーのコードが「設備（監視装置名称（個別）」の場合
            } else if (priorityCode[i].equals(SORT_ITEM_INDEX_SOTNM2)) {

                // 監視装置名称（個別）を比較して結果を取得
                result = stringCompare(alarmInfo1.getNewestSotNm2(), alarmInfo2.getNewestSotNm2(), priorityOrder[i]);
            // 優先されるキーのコードが「設備（号器）」の場合
            } else if (priorityCode[i].equals(SORT_ITEM_INDEX_GOKI)) {

                // 号器を比較して結果を取得
                result = intCompare(alarmInfo1.getNewestGoki(), alarmInfo2.getNewestGoki(), priorityOrder[i]);

            //v3_1-43 追加開始
                // 優先されるキーのコードが「最新Ｍ系異常中フラグ」の場合
            } else if (priorityCode[i].equals(SORT_ITEM_INDEX_MTROUBLECFLG)) {

                // 最新Ｍ系異常中フラグを比較して結果を取得
                result = intCompare(alarmInfo1.getNewestMTroublecFlg(),
                        alarmInfo2.getNewestMTroublecFlg(), priorityOrder[i]);
            //v3_1-43 追加終了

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
     * <p>[概 要] 順序付けのために 2 つの long を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param long1 比較対象の最初の long
     * @param long2 比較対象の 2 番目の long
     * @param orderFlag 順序を示すフラグ
     * @return 最初の long が 2 番目の long より小さい場合は負の整数、
     *          両方が等しい場合は 0、
     *          最初の long が 2 番目の long より大きい場合は正の整数
     */
    private int longCompare(long long1, long long2, boolean orderFlag) {

        // long1 及び long2 が null の場合
        if (long1 == NullValueConstants.LONG_NULL && long2 == NullValueConstants.LONG_NULL) {

            // 共に null の場合は等しい
            return RESULT_EQUAL;
        }

        // long2 が null の場合
        if (long2 == NullValueConstants.LONG_NULL) {

            // long2 が null なので long1 を大とする（long1 が上）
            return RESULT_SMALL;
        }

        // long1 が null の場合
        if (long1 == NullValueConstants.LONG_NULL) {

            // long1 が null なので long2 大とする（long1 が下）
            return RESULT_LARGE;
        }

        // 順序を示すフラグが昇順の場合
        if (orderFlag) {

            // long1 と long2 の順序を比較
            return (long1 < long2 ? RESULT_SMALL : (long1 == long2 ? RESULT_EQUAL : RESULT_LARGE));
        // 順序を示すフラグが降順の場合
        } else {

            // long1 と long2 の順序を比較
            return (long2 < long1 ? RESULT_SMALL : (long1 == long2 ? RESULT_EQUAL : RESULT_LARGE));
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
 * $Log: GenSttnListComparator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */