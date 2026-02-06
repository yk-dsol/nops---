package jp.co.ntt_f.ops.client.operation.test.systemalarmtest.systemalarmtest;

import java.util.Comparator;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCP;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.InfoTransEquipInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] SystemAlarmTestTableRow のコレクションで「全体順序付け」を行う比較関数です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class TableRowComparator implements Comparator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TableRowComparator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(TableRowComparator.class);

    /**
     * コードを表します。
     */
    private static final int SORT_ITEM_INDEX_NOVALUE = 0;

    /**
     * ビル読み仮名のコードを表します。
     */
    private static final int SORT_ITEM_INDEX_BILL = 1;

    /**
     * 設置フロアＣＤのコードを表します。
     */
    private static final int SORT_ITEM_INDEX_FLOOR = 2;

    /**
     * 機器品名ＣＤのコードを表します。
     */
    private static final int SORT_ITEM_INDEX_KIKI = 3;

    /**
     * 号器のコードを表します。
     */
    private static final int SORT_ITEM_INDEX_GOKI = 4;

    /**
     * 並び替え画面用アイテム定数です。
     */
    static final String[][] SORT_ITEM = {{"", "00"},
        {"ビル", "01"}, {"フロア", "02"},
        {"設備", "03"}, {"号器", "04"}};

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
     * <p>[概 要] 順序付けのために 2 つの SystemAlarmTestTableRow を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param o1 SystemAlarmTestTableRow 1
     * @param o2 SystemAlarmTestTableRow 2
     * @return 最初の引数が 2 番目の引数より小さい場合は負の整数、
     *          両方が等しい場合は 0、最初の引数が 2 番目の引数より大きい場合は正の整数
     */
    public int compare(Object o1, Object o2) {

        SystemAlarmTestTableRow row1 = (SystemAlarmTestTableRow) o1;
        InfoTransEquipInfoBO infoTransEquipInfoBO1 = row1.getInfoTransEquipInfoBO();
        SystemAlarmTestTableRow row2 = (SystemAlarmTestTableRow) o2;
        InfoTransEquipInfoBO infoTransEquipInfoBO2 = row2.getInfoTransEquipInfoBO();

        if (infoTransEquipInfoBO1 == null && infoTransEquipInfoBO2 == null) {
            return 0;
        }
        if (infoTransEquipInfoBO2 == null) {
            return 1;
        }
        if (infoTransEquipInfoBO1 == null) {
            return -1;
        }

        if (MHH.isDebug()) {
            MHH.debug("並べ替えキー１ [インデックス：" + sort.getFirstSelectedIndex()
                            + " 順序：" + sort.isFirstOrderAscending() + "]");
            MHH.debug("並べ替えキー２ [インデックス：" + sort.getSecondSelectedIndex()
                            + " 順序：" + sort.isSecondOrderAscending() + "]");
            MHH.debug("並べ替えキー３ [インデックス：" + sort.getThirdSelectedIndex()
                            + " 順序：" + sort.isThirdOrderAscending() + "]");
        }

        int result = 0;
        result = selectionItemCompare(sort.getFirstSelectedIndex(), sort.isFirstOrderAscending(),
            infoTransEquipInfoBO1, infoTransEquipInfoBO2);
        if (result != 0) {
            return result;
        }
        result = selectionItemCompare(sort.getSecondSelectedIndex(), sort.isSecondOrderAscending(),
            infoTransEquipInfoBO1, infoTransEquipInfoBO2);
        if (result != 0) {
            return result;
        }
        result = selectionItemCompare(sort.getThirdSelectedIndex(), sort.isThirdOrderAscending(),
            infoTransEquipInfoBO1, infoTransEquipInfoBO2);
        return result;
    }


    /**
     * <p>[概 要] 並べ替え画面の遷移パラメータ情報からシステム警報試験テーブル行比較関数を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sortInfoCP 並べ替え画面の遷移パラメータ情報
     * @return システム警報試験テーブル行比較関数
     */
    static final TableRowComparator createComparator(SortCondInputCP sortInfoCP) {

        TableRowComparator comparator = new TableRowComparator(sortInfoCP);
        return comparator;
    }

    /**
     * <p>[概 要] 2 つの String を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param code1 String 1
     * @param code2 String 2
     * @return 最初の String が 2 番目の String より小さい場合は負の整数、
     *          両方が等しい場合は 0、最初の引数が 2 番目の引数より大きい場合は正の整数
     */
    private static int stringCompare(String code1, String code2) {

        if (code1 == null
            && code2 == null) {
            // 共に null のときは等しい
            return 0;
        }
        if (code2 == null) {
            // code2 が null なので大とする（code1 が上）
            return 1;
        }
        if (code1 == null) {
            // code1 が null なので小とする（code1 が下）
            return -1;
        }

        return code1.compareTo(code2);

    }

    /**
     * <p>[概 要] 2 つの int を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param code1 int 1
     * @param code2 int 2
     * @return 最初の int が 2 番目の int より小さい場合は負の整数、
     *          両方が等しい場合は 0、最初の引数が 2 番目の引数より大きい場合は正の整数
     */
    private static int intCompare(int code1, int code2) {

        if (code1 == NullValueConstants.INT_NULL
            && code2 == NullValueConstants.INT_NULL) {
            // 共に null のときは等しい
            return 0;
        }
        if (code2 == NullValueConstants.INT_NULL) {
            // code2 が null なので大とする（code1 が上）
            return 1;
        }
        if (code1 == NullValueConstants.INT_NULL) {
            // code1 が null なので小とする（code1 が下）
            return -1;
        }
        return code1 - code2;
    }

    /**
     * <p>[概 要] 2 つの long を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param code1 long 1
     * @param code2 long 2
     * @return 最初の long が 2 番目の long より小さい場合は負の整数、
     *          両方が等しい場合は 0、最初の引数が 2 番目の引数より大きい場合は正の整数
     */
    private static int longCompare(long code1, long code2) {

        if (code1 == NullValueConstants.LONG_NULL
            && code2 == NullValueConstants.LONG_NULL) {
            // 共に null のときは等しい
            return 0;
        }
        if (code2 == NullValueConstants.LONG_NULL) {
            // code2 が null なので大とする（code1 が上）
            return 1;
        }
        if (code1 == NullValueConstants.LONG_NULL) {
            // code1 が null なので小とする（code1 が下）
            return -1;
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
     * <p>[概 要] 情報転送装置情報を指定されたコンボボックスアイテムのコードで比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selection コンボボックスアイテムのコード
     * @param order 昇順フラグ
     * @param infoTransEquipInfoBO1 情報転送装置情報 1
     * @param infoTransEquipInfoBO2 情報転送装置情報 2
     * @return 最初の表示装置情報が 2 番目の表示装置情報より小さい場合は負の整数、
     *          両方が等しい場合は 0、最初の引数が 2 番目の引数より大きい場合は正の整数
     */
    private static int selectionItemCompare(int selection, boolean order,
            InfoTransEquipInfoBO infoTransEquipInfoBO1, InfoTransEquipInfoBO infoTransEquipInfoBO2) {

        int result = 0;
        switch (selection) {
        case SORT_ITEM_INDEX_NOVALUE:
            result = 0;
            break;
        case SORT_ITEM_INDEX_BILL:
            result = stringCompare(infoTransEquipInfoBO1.getBillKnm(),
                    infoTransEquipInfoBO2.getBillKnm());
            break;
        case SORT_ITEM_INDEX_FLOOR:
            result = intCompare(infoTransEquipInfoBO1.getFloorCd(),
                    infoTransEquipInfoBO2.getFloorCd());
            break;
        case SORT_ITEM_INDEX_KIKI:
            result = longCompare(infoTransEquipInfoBO1.getKikiCd(),
                    infoTransEquipInfoBO2.getKikiCd());
            break;
        case SORT_ITEM_INDEX_GOKI:
            result = intCompare(infoTransEquipInfoBO1.getGoki(),
                    infoTransEquipInfoBO2.getGoki());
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