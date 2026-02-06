package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo;

import java.util.Comparator;
import java.util.Date;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.common.NoticeInfoPublishListBO;

/**
 * <p>[概 要] アラーム通知情報の警報「全体順序付け」を行う比較関数です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/11 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/11 方頴慧 初版
 */
public final class NoticeInfoDataSorter implements Comparator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoDataSorter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
     * 並べ替え条件数です。
     */
    private static final int SORT_ITEM_COUNT = 10;

    /**
     * 警報ペインの通知日時のキーを表します。
     */

    private static final String SORT_ITEM_CODE_INFOTIME = "通知日時";

    /**
     * 県域支店ＣＤのキーを表します。
     */

    private static final String SORT_ITEM_CODE_KENIKI = "県域";

    /**
     * サービスセンタＣＤのキーを表します。
     */

    private static final String SORT_ITEM_CODE_SC = "サービスセンタ";

    /**
     * ビル読み仮名のキーを表します。
     */

    private static final String SORT_ITEM_CODE_BLNM = "ビル";

    /**
     * 設置フロアＣＤのキーを表します。
     */

    private static final String SORT_ITEM_CODE_FLOOR = "フロア";

    /**
     * 設備（機器品名ＣＤ）のキーを表します。
     */

    private static final String SORT_ITEM_CODE_SETUBI1 = "設備（機器品名ＣＤ）";

    /**
     * 設備（設備名個別）のキーを表します。
     */

    private static final String SORT_ITEM_CODE_SETUBI2 = "設備（設備名個別）";

    /**
     * 号器のキーを表します。
     */

    private static final String SORT_ITEM_CODE_GOKI = "号器";

    /**
     * 警報種別ＣＤのキーを表します。
     */

    private static final String SORT_ITEM_CODE_SBT = "警報種別";

    /**
     * 警報内容ＣＤのキーを表します。
     */

    private static final String SORT_ITEM_CODE_CONTENT = "警報内容";

    /**
     * アラーム通知受信日時のキーを表します。
     */

    private static final String SORT_ITEM_CODE_SYSTEMTIME = "受信日時";

    /**
     * 優先されるキーのコードです。
     */
    private String[] priorityCode;

    /**
     * 優先されるキーの昇順・降順条件です。
     */
    private boolean[] priorityOrder;

    /**
     * 優先されるキーの昇順・降順条件フラグです。
     */
    private boolean priorityFlg = true;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param priorityCode  優先されるキーのコード
     * @param priorityOrder 優先されるキーの昇順・降順条件
     * @param newPriorityFlg 比較フラグ
     */
    public NoticeInfoDataSorter(String[] priorityCode, boolean[] priorityOrder, boolean newPriorityFlg) {

        this.priorityCode = priorityCode;
        this.priorityOrder = priorityOrder;
        this.priorityFlg = newPriorityFlg;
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

        // 比較結果
        int result = RESULT_EQUAL;
        if (priorityFlg) {
            //比較対象の最初の使用する警報情報を取得
            NoticeInfoPublishListBO alarmInfo1 = (NoticeInfoPublishListBO) o1;
            //比較対象の2番目の使用する警報情報を取得
            NoticeInfoPublishListBO alarmInfo2 = (NoticeInfoPublishListBO) o2;
            for (int i = 0; i < SORT_ITEM_COUNT; i++) {
                result = alarmInfoCompare(priorityCode[i], priorityOrder[i],
                        alarmInfo1, alarmInfo2);
                if (result != RESULT_EQUAL) {
                    return result;
                }
            }
        } else {
            //比較対象の最初の使用する通知情報を取得
            NoticeKnniCommonInfo noticeInfo1 = (NoticeKnniCommonInfo) o1;
            //比較対象の2番目の使用する通知情報を取得
            NoticeKnniCommonInfo noticeInfo2 = (NoticeKnniCommonInfo) o2;
            result = noticeInfoCompare(priorityCode[0], priorityOrder[0],
                    noticeInfo1, noticeInfo2);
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
            NoticeInfoPublishListBO alarmInfo1, NoticeInfoPublishListBO alarmInfo2) {

        // 比較結果
        int result = RESULT_EQUAL;

        //優先されるキーのコードが「通知日時」の場合
        if (SORT_ITEM_CODE_INFOTIME.equals(selection.trim())) {

            result = dateCompare(alarmInfo1.getNoticeTime(),
                    alarmInfo2.getNoticeTime());
            //優先されるキーのコードが「県域」の場合
        } else if (SORT_ITEM_CODE_KENIKI.equals(selection.trim())) {

            result = intCompare(alarmInfo1.getEigyoCD(),
                    alarmInfo2.getEigyoCD());
            //優先されるキーのコードが「サービスセンタ」の場合
        } else if (SORT_ITEM_CODE_SC.equals(selection.trim())) {

            result = intCompare(alarmInfo1.getScCD(),
                    alarmInfo2.getScCD());
            //優先されるキーのコードが「ビル」の場合
        } else if (SORT_ITEM_CODE_BLNM.equals(selection.trim())) {

            result = stringCompare(alarmInfo1.getBillKNM(),
                    alarmInfo2.getBillKNM());
            //優先されるキーのコードが「フロア」の場合
        } else if (SORT_ITEM_CODE_FLOOR.equals(selection.trim())) {

            result = intCompare(alarmInfo1.getFloorCD(),
                    alarmInfo2.getFloorCD());
            //優先されるキーのコードが「設備（機器品名ＣＤ）」の場合
        } else if (SORT_ITEM_CODE_SETUBI1.equals(selection.trim())) {

            result = longCompare(alarmInfo1.getKikiCD(),
                    alarmInfo2.getKikiCD());
            //優先されるキーのコードが「設備（設備名個別）」の場合
        } else if (SORT_ITEM_CODE_SETUBI2.equals(selection.trim())) {

            result = stringCompare(alarmInfo1.getSotiName(),
                    alarmInfo2.getSotiName());
            //優先されるキーのコードが「号器」の場合
        } else if (SORT_ITEM_CODE_GOKI.equals(selection.trim())) {
            // 警報１の号器型変換する
            int goki1 = NoticeInfoFormatUtil.compareFormat(alarmInfo1.getGoKi());
            // 警報２の号器型変換する
            int goki2 = NoticeInfoFormatUtil.compareFormat(alarmInfo2.getGoKi());

            result = intCompare(goki1, goki2);
            //優先されるキーのコードが「警報種別」の場合
        } else if (SORT_ITEM_CODE_SBT.equals(selection.trim())) {

            result = intCompare(alarmInfo1.getKeihousbtCD(),
                    alarmInfo2.getKeihousbtCD());
            //優先されるキーのコードが「警報内容」の場合
        } else if (SORT_ITEM_CODE_CONTENT.equals(selection.trim())) {

            result = intCompare(alarmInfo1.getKeihouCD(),
                    alarmInfo2.getKeihouCD());
        }

        if (!order) {
            result *= -1;
        }
        return result;
    }

    /**
     * <p>[概 要] 順序付けのために 2 つの 通知情報 を比較します。</p>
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
    private int noticeInfoCompare(String selection, boolean order,
            NoticeKnniCommonInfo alarmInfo1, NoticeKnniCommonInfo alarmInfo2) {

        // 比較結果
        int result = RESULT_EQUAL;

        //優先されるキーのコードが「受信日時」の場合
        if (SORT_ITEM_CODE_SYSTEMTIME.equals(selection.trim())) {

            result = dateCompare(alarmInfo1.getSystemTime(),
                    alarmInfo2.getSystemTime());
        }

        if (!order) {
            result *= -1;
        }
        return result;
    }

    /**
     * <p>[概 要] 順序付けのために2つのStringを比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param str1 比較対象の最初のString
     * @param str2 比較対象の2番目のString
     * @return 最初のStringが2番目のStringより小さい場合は負の整数、
     *          両方が等しい場合は0、
     *          最初のStringが2番目のStringより大きい場合は正の整数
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
            // str1 が null なので str2 大とする（str1 が下）
            return RESULT_LARGE;
        }
        // str1 と str2 の順序を比較
        return str1.compareTo(str2);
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

    /**
     * <p>[概 要] 順序付けのために2つのlong値を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param l1 比較対象の最初のlong値
     * @param l2 比較対象の2番目のlong値
     * @return 昇順降順フラグが昇順の場合:最初の引数が2番目の引数より小さい場合は負の整数、両方が等しい場合は0、
     *          最初の引数が2番目の引数より大きい場合は正の整数<br>
     *          昇順降順フラグが降順の場合:最初の引数が2番目の引数より小さい場合は正の整数、両方が等しい場合は0、
     *          最初の引数が2番目の引数より大きい場合は負の整数
     */
    private int longCompare(long l1, long l2) {
        // 昇順の場合
        // 大小の比較
        if (l1 < l2) {

            // l1がl2より小さい場合、負の整数を返す
            return RESULT_SMALL;

        } else if (l1 > l2) {

            // l1がl2より大きい場合、正の整数を返す
            return RESULT_LARGE;
        }
        // 等価の場合
        // (この条件は事前に判定されているので、基本的に処理されない。よって最後に判定する)
        return RESULT_EQUAL;
    }
}

/*
 * $Log: NoticeInfoDataSorter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
