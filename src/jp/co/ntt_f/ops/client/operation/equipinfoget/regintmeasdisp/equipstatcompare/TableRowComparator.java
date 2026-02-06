package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.equipstatcompare;

import java.util.Comparator;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCP;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.EquipInfoGetRsltBO;

/**
 * <p>[概 要] EquipStatCompareTableRow のコレクションで「全体順序付け」を行う比較関数です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
final class TableRowComparator implements Comparator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TableRowComparator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 選択なしのコードを表します。
     */
    private static final int SORT_ITEM_INDEX_NOVALUE = 0;

    /**
     * 設置フロアＣＤのコードを表します。
     */
    private static final int SORT_ITEM_INDEX_FLOOR = 1;

    /**
     * 機器品名ＣＤのコードを表します。
     */
    private static final int SORT_ITEM_INDEX_KIKI = 2;

    /**
     * 号器のコードを表します。
     */
    private static final int SORT_ITEM_INDEX_GOKI = 3;

    /**
     * 並び替え画面用アイテム定数です。
     */
    static final String[][] SORT_ITEM = {{"", "00"}, {"フロア", "01"},
        {"設備", "02"}, {"号器", "03"}};

    /**
     * 所有者／並べ替え条件入力画面間の遷移パラメータ情報です。
     */
    private SortCondInputCP sort;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSort 所有者／並べ替え条件入力画面間の遷移パラメータ情報
     */
    private TableRowComparator(SortCondInputCP newSort) {

        sort = newSort;
    }

    /**
     * <p>[概 要] 順序付けのために 2 つの EquipStatCompareTableRow を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param o1 EquipStatCompareTableRow 1
     * @param o2 EquipStatCompareTableRow 2
     * @return 最初の EquipStatCompareTableRow が 2 番目の EquipStatCompareTableRow より小さい場合は負の整数、両方が等しい場合は 0、最初の引数が 2 番目の引数より大きい場合は正の整数
     */
    public int compare(Object o1, Object o2) {

        EquipStatCompareTableRow row1 = (EquipStatCompareTableRow) o1;

        EquipStatCompareTableRow row2 = (EquipStatCompareTableRow) o2;

        int result = 0;
        result = selectionItemCompare(sort.getFirstSelectedIndex(), sort.isFirstOrderAscending(),
                row1, row2);
        if (result != 0) {
            return result;
        }
        result = selectionItemCompare(sort.getSecondSelectedIndex(), sort.isSecondOrderAscending(),
                row1, row2);
        if (result != 0) {
            return result;
        }
        result = selectionItemCompare(sort.getThirdSelectedIndex(), sort.isThirdOrderAscending(),
                row1, row2);
        return result;
    }


    /**
     * <p>[概 要] 並べ替え画面の遷移パラメータ情報から設備状態比較テーブル行比較関数を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sortInfoCP 並べ替え画面の遷移パラメータ情報
     * @return 設備状態比較テーブル行比較関数
     */
    static final TableRowComparator createComparator(SortCondInputCP sortInfoCP) {

        TableRowComparator comparator = new TableRowComparator(sortInfoCP);
        return comparator;
    }

    /**
     * <p>[概 要] 2 つの int を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param code1 int 1
     * @param code2 int 2
     * @return 最初の int が 2 番目の int より小さい場合は負の整数、両方が等しい場合は 0、最初の引数が 2 番目の引数より大きい場合は正の整数
     */
    private static int intCompare(int code1, int code2) {

        if (code1 == NullValueConstants.INT_NULL
            && code2 == NullValueConstants.INT_NULL) {
            // 共に null のときは等しい
            return 0;
        }
        if (code2 == NullValueConstants.INT_NULL) {
            // code2 が null なので大とする（code1 が上）
            return -1;
        }
        if (code1 == NullValueConstants.INT_NULL) {
            // code1 が null なので大とする（code1 が下）
            return 1;
        }
        return code1 - code2;
    }

    /**
     * <p>[概 要] 2 つの long を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param code1 long 1
     * @param code2 long 2
     * @return 最初の long が 2 番目の long より小さい場合は負の整数、両方が等しい場合は 0、最初の引数が 2 番目の引数より大きい場合は正の整数
     */
    private static int longCompare(long code1, long code2) {

        if (code1 == NullValueConstants.LONG_NULL
            && code2 == NullValueConstants.LONG_NULL) {
            // 共に null のときは等しい
            return 0;
        }
        if (code2 == NullValueConstants.LONG_NULL) {
            // code2 が null なので大とする（code1 が上）
            return -1;
        }
        if (code1 == NullValueConstants.LONG_NULL) {
            // code1 が null なので大とする（code1 が下）
            return 1;
        }
        long result = code1 - code2;
        if (0 < result) {
            return 1;
        } else if (result < 0) {
            return -1;
        } else {
            return 0;
        }

    }

    /**
     * <p>[概 要] 表示装置情報を指定されたコンボボックスアイテムのコードで比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selection コンボボックスアイテムのコード
     * @param order 昇順フラグ
     * @param row1 表示装置情報 1
     * @param row2 表示装置情報 2
     * @return 最初の表示装置情報が 2 番目の表示装置情報より小さい場合は負の整数、両方が等しい場合は 0、最初の引数が 2 番目の引数より大きい場合は正の整数
     */
    private static int selectionItemCompare(int selection, boolean order,
        EquipStatCompareTableRow row1, EquipStatCompareTableRow row2) {

        int result = 0;
        EquipInfoGetRsltBO equipInfo1 = row1.getEquipInfoGetRsltBO();
        EquipInfoGetRsltBO equipInfo2 = row2.getEquipInfoGetRsltBO();
        switch (selection) {
        case SORT_ITEM_INDEX_NOVALUE:
            result = 0;
            break;
        case SORT_ITEM_INDEX_FLOOR:
            result = intCompare(equipInfo1.getFloorCd(),
                    equipInfo2.getFloorCd());
            break;
        case SORT_ITEM_INDEX_KIKI:
            result = longCompare(equipInfo1.getKikiCd(),
                    equipInfo2.getKikiCd());
            break;
        case SORT_ITEM_INDEX_GOKI:
            result = intCompare(equipInfo1.getGoki(),
                    equipInfo2.getGoki());
            break;
        default:
            break;
        }

        if (order) {
            return result;
        } else {
            return result * -1;
        }
    }
}

/*
 * $Log: TableRowComparator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
