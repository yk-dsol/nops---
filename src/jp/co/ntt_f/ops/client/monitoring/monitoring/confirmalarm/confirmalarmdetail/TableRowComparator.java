package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

import java.util.Comparator;
import java.util.Date;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] ConfirmAlarmDetailRowGroupのコレクションで「全体順序付け」を行う比較関数です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
class TableRowComparator implements Comparator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TableRowComparator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TableRowComparator.class);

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
     * 並べ替え条件の定数です
     */
    static final String[][] LIST_ITEM_VALUE = {
        {"", "00"},
        {"フロア", "01"},
        {"設備", "02"},
        {"警報種別", "03"},
        {"警報内容", "04"},
        {"対応分類", "05"},
        {"発生情報", "06"},
        {"復旧情報", "07"}
    };

    /**
     * 「設備（監視装置名称（個別））」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_SOTNM2 = "08";

    /**
     * 「設備（号器）」のキーコードです。
     */
    public static final String SORT_ITEM_INDEX_GOKI = "09";

    /**
     * 並べ替えキーの配列です。
     */
    private final String[] sortItem;

    /**
     * 並べ替えキーに対する順序の配列です。
     */
    private final boolean[] orderList;

    /**
     * 比較対象の最初の警報情報保持オブジェクトです。
     */
    private ConfirmAlarmDetailAlarmInfo alarmInfo1;

    /**
     * 比較対象の2番目の警報情報保持オブジェクトです。
     */
    private ConfirmAlarmDetailAlarmInfo alarmInfo2;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSortItem 並べ替えキーの配列
     * @param newOrderList 並べ替えキーに対する順序の配列
     */
    TableRowComparator(String[] newSortItem, boolean[] newOrderList) {
        if (MHH.isDebug()) {
            MHH.debug("TableRowComparator: Start");
        }
        this.sortItem = editPriorityCode(newSortItem);
        this.orderList = editPriorityOrder(newSortItem, newOrderList);
    }


    /**
     * <p>[概 要] 順序付けのために2つのConfirmAlarmDetailRowGroupを比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param o1 比較対象の最初のオブジェクト(警報確認詳細行グループ)
     * @param o2 比較対象の2番目のオブジェクト(警報確認詳細行グループ)
     * @return 比較結果
     */
    public int compare(Object o1, Object o2) {

        // 比較対象の警報情報保持クラスを警報確認詳細行グループクラスから取得
        this.alarmInfo1 = ((ConfirmAlarmDetailRowGroup) o1).getAlarmInfo();
        this.alarmInfo2 = ((ConfirmAlarmDetailRowGroup) o2).getAlarmInfo();

        // 並べ替え条件数分ループ
        for (int i = 0; i < SORT_ITEM_COUNT; i++) {
            // 並べ替え条件判定処理
            if (this.sortItem[i] == null) {
                // 条件がnullの場合
                // 次の条件検索
                continue;
            } else if (this.sortItem[i].equals(LIST_ITEM_VALUE[0][1])) {
                // 未選択の場合
                // 次の条件検索
                continue;
            } else if (this.sortItem[i].equals(LIST_ITEM_VALUE[1][1])) {
                // フロアの場合
                // フロアCDの比較
                if (this.alarmInfo1.getFloorCd() == this.alarmInfo2.getFloorCd()) {
                    // フロアCDが等価の場合
                    // 次の条件検索
                    continue;
                }

                // 等価でない場合は、int比較処理呼び出し
                return intCompare(this.alarmInfo1.getFloorCd(), this.alarmInfo2.getFloorCd(), this.orderList[i]);

            } else if (this.sortItem[i].equals(LIST_ITEM_VALUE[2][1])) {
                // 設備（機器品名CD）の場合
                // 機器品名CDの比較
                if (this.alarmInfo1.getKikiCd() == this.alarmInfo2.getKikiCd()) {
                    // 機器品名CDが等価の場合
                    // 次の条件検索
                    continue;
                }

                // 等価でない場合は、long比較処理呼び出し
                return longCompare(this.alarmInfo1.getKikiCd(), this.alarmInfo2.getKikiCd(), this.orderList[i]);

            } else if (this.sortItem[i].equals(LIST_ITEM_VALUE[3][1])) {
                // 警報種別の場合
                // 警報種別CDの比較
                if (this.alarmInfo1.getKeihousbtCd() == this.alarmInfo2.getKeihousbtCd()) {
                    // 警報種別CDが等価の場合
                    // 次の条件検索
                    continue;
                }

                // 等価でない場合は、int比較処理呼び出し
                return intCompare(this.alarmInfo1.getKeihousbtCd(),
                                   this.alarmInfo2.getKeihousbtCd(),
                                   this.orderList[i]);

            } else if (this.sortItem[i].equals(LIST_ITEM_VALUE[4][1])) {
                // 警報内容の場合
                // 警報内容CDの比較
                if (this.alarmInfo1.getKeihouCd() == this.alarmInfo2.getKeihouCd()) {
                    // 警報内容CDが等価の場合
                    // 次の条件検索
                    continue;
                }

                // 等価でない場合は、int比較処理呼び出し
                return intCompare(this.alarmInfo1.getKeihouCd(), this.alarmInfo2.getKeihouCd(), this.orderList[i]);

            } else if (this.sortItem[i].equals(LIST_ITEM_VALUE[5][1])) {
                // 対応分類の場合
                // 対応分類CDの比較
                if (this.alarmInfo1.getTaioubunruiCd() == this.alarmInfo2.getTaioubunruiCd()) {
                    // 対応分類CDが等価の場合
                    // 次の条件検索
                    continue;
                }

                // 等価でない場合は、int比較処理呼び出し
                return intCompare(this.alarmInfo1.getTaioubunruiCd(),
                                   this.alarmInfo2.getTaioubunruiCd(),
                                   this.orderList[i]);

            } else if (this.sortItem[i].equals(LIST_ITEM_VALUE[6][1])) {
                // 発生情報の場合
                // int比較処理呼び出し
                int sortResult = dateCompare(this.alarmInfo1.getAlarmGenDt(),
                                      this.alarmInfo2.getAlarmGenDt(),
                                      this.orderList[i]);
                if (sortResult == RESULT_EQUAL) {
                    // 発生情報が等価の場合
                    // 次の条件検索
                    continue;
                } else {
                    return sortResult;
                }
            } else if (this.sortItem[i].equals(LIST_ITEM_VALUE[7][1])) {
                // 復旧情報の場合
                // int比較処理呼び出し
                int sortResult = dateCompare(this.alarmInfo1.getAlarmRestDt(),
                                             this.alarmInfo2.getAlarmRestDt(),
                                             this.orderList[i]);
                if (sortResult == RESULT_EQUAL) {
                    // 復旧情報が等価の場合
                    // 次の条件検索
                    continue;
                } else {
                    return sortResult;
                }
            } else if (this.sortItem[i].equals(SORT_ITEM_INDEX_SOTNM2)) {
                // 設備（監視装置名称（個別））の場合
                // String比較処理呼び出し
                int sortResult = stringCompare(this.alarmInfo1.getSotNm2(), this.alarmInfo2.getSotNm2(), orderList[i]);
                if (sortResult == RESULT_EQUAL) {
                    // 設備（監視装置名称（個別））が等価の場合
                    // 次の条件検索
                    continue;
                } else {
                    return sortResult;
                }
            } else if (this.sortItem[i].equals(SORT_ITEM_INDEX_GOKI)) {
                // 設備（号器）の場合
                // 号器の比較
                if (this.alarmInfo1.getGoki() == this.alarmInfo2.getGoki()) {
                    continue;
                }

                // 等価でない場合は、int比較処理呼び出し
                return intCompare(this.alarmInfo1.getGoki(), this.alarmInfo2.getGoki(), orderList[i]);
            }
        }
        return RESULT_EQUAL;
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
     * <p>[概 要] 順序付けのために2つの文字列を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param date1 比較対象の最初の文字列
     * @param date2 比較対象の2番目の文字列
     * @param topDown 昇順降順フラグ
     * @return 昇順降順フラグが昇順の場合:最初の引数が2番目の引数より小さい場合は負の整数、両方が等しい場合は0、
     *          最初の引数が2番目の引数より大きい場合は正の整数<br>
     *          昇順降順フラグが降順の場合:最初の引数が2番目の引数より小さい場合は正の整数、両方が等しい場合は0、
     *          最初の引数が2番目の引数より大きい場合は負の整数
     */
    private int dateCompare(Date date1, Date date2, boolean topDown) {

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

        if (topDown) {
            // 昇順の場合
            // 大小の比較
            return date1.compareTo(date2);
        }

        // 降順の場合
        // 大小の比較
        return date2.compareTo(date1);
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
            if (newPriorityCode[i].equals(LIST_ITEM_VALUE[2][1])) {
                // 優先キーのコードに「機器品名ＣＤ」を設定
                editPriorityCode[editCnt] = LIST_ITEM_VALUE[2][1];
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
            if (newPriorityCode[i].equals(LIST_ITEM_VALUE[2][1])) {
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
 * $Log: TableRowComparator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
