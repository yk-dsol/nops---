package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.util.Comparator;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCP;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.DispEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EquipInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ReceptEquipGokiListInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ReceptEquipInfoBO;

/**
 * <p>[概 要] RegIntMeasDispTableRow のコレクションで「全体順序付け」を行う比較関数です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
final class TableRowComparator implements Comparator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TableRowComparator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 未設定のコードを表します。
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
     * <UL>
     * <LI>フロア : 設置フロアＣＤ</LI>
     * <LI>設備 : 機器品名ＣＤ</LI>
     * <LI>号器 : 号器</LI>
     * </UL>
     */
    static final String[][] SORT_ITEM = { {"", "00"}, {"フロア", "01"},
        {"設備", "02"}, {"号器", "03"}};

    /**
     * 所有者／並べ替え条件入力画面間の遷移パラメータ情報です。
     */
    private SortCondInputCP sort;

    /**
     * Ｍ系・簡易ＲＥ識別フラグです。
     */
    private int mreFlag = NullValueConstants.INT_NULL;

    /**
     * 選択された収容装置・号器コンボボックスアイテム「収容種別」です。
     * ００：全収容単位
     * １１：センタ接続装置（全て）
     * １２：センタ接続装置直収
     * ２０：情報転送装置（ＲＥ）
     * ３０：情報転送装置（仮想ＲＥ）
     * ４０：全ＳＮＭＰ設備
     * ５０：簡易ＲＥ
     * ６０：Ｂ系収容なし
     */
    private int receptKind = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMreFlag Ｍ系・簡易ＲＥ識別フラグ
     * @param newReceptKind 「収容種別」
     */
    private TableRowComparator(int newMreFlag, int newReceptKind) {

        mreFlag = newMreFlag;
        receptKind = newReceptKind;
    }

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
     * <p>[概 要] 順序付けのために 2 つの RegIntMeasDispTableRow を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row1 RegIntMeasDispTableRow 1
     * @param row2 RegIntMeasDispTableRow 2
     * @return 最初の RegIntMeasDispTableRow が 2 番目の RegIntMeasDispTableRow より小さい場合は
     * 負の整数、両方が等しい場合は 0、最初の引数が 2 番目の引数より大きい場合は正の整数
     */
    public int compare(Object row1, Object row2) {

        ReceptEquipInfoBO receptEquipInfo1 = ((RegIntMeasDispTableRow) row1)
            .getReceptEquipInfoBO();
        ReceptEquipInfoBO receptEquipInfo2 = ((RegIntMeasDispTableRow) row2)
            .getReceptEquipInfoBO();
        int result;
        if (sort == null) {
            if (mreFlag == NullValueConstants.INT_NULL || receptKind == NullValueConstants.INT_NULL ) {
                // デフォルト時の並べ替え
                DispEquipInfoBO dispEquipInfo1 = receptEquipInfo1
                    .getDispEquipInfoBO();
                DispEquipInfoBO dispEquipInfo2 = receptEquipInfo2
                    .getDispEquipInfoBO();
                result = selectionItemCompare(SORT_ITEM_INDEX_FLOOR, true,
                    dispEquipInfo1, dispEquipInfo2);
                if (result != 0) {
                    return result;
                }
                result = selectionItemCompare(SORT_ITEM_INDEX_KIKI, true,
                    dispEquipInfo1, dispEquipInfo2);
                if (result != 0) {
                    return result;
                }
                result = selectionItemCompare(SORT_ITEM_INDEX_GOKI, true,
                    dispEquipInfo1, dispEquipInfo2);
            } else {
                result = receptEquipInfoCompare(mreFlag, receptKind, receptEquipInfo1,
                    receptEquipInfo2);
            }
        } else {
            DispEquipInfoBO dispEquipInfo1 = receptEquipInfo1
                .getDispEquipInfoBO();
            DispEquipInfoBO dispEquipInfo2 = receptEquipInfo2
                .getDispEquipInfoBO();
            result = selectionItemCompare(sort.getFirstSelectedIndex(), sort
                .isFirstOrderAscending(), dispEquipInfo1, dispEquipInfo2);
            if (result != 0) {
                return result;
            }
            result = selectionItemCompare(sort.getSecondSelectedIndex(), sort
                .isSecondOrderAscending(), dispEquipInfo1, dispEquipInfo2);
            if (result != 0) {
                return result;
            }
            result = selectionItemCompare(sort.getThirdSelectedIndex(), sort
                .isThirdOrderAscending(), dispEquipInfo1, dispEquipInfo2);
        }
        return result;
    }

    /**
     * <p>[概 要] 並べ替え画面の遷移パラメータ情報から定間隔計測表示テーブル行比較関数を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sortInfoCP 並べ替え画面の遷移パラメータ情報
     * @return 定間隔計測表示テーブル行比較関数
     */
    static final TableRowComparator createComparator(SortCondInputCP sortInfoCP) {

        return new TableRowComparator(sortInfoCP);
    }

    /**
     * <p>[概 要] 収容装置指定の定間隔計測表示テーブル行比較関数を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mreFlag Ｍ系・簡易ＲＥ識別フラグ
     * @param receptKind 「収容種別」
     * @return 定間隔計測表示テーブル行比較関数
     */
    static final TableRowComparator createComparator(int mreFlag, int receptKind) {

        return new TableRowComparator(mreFlag, receptKind);
    }

    /**
     * <p>[概 要] 2 つの ReceptEquipInfoBO を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mreFlag Ｍ系・簡易ＲＥ識別フラグ
     * @param receptKind 「収容種別」
     * @param receptEquipInfo1 ReceptEquipInfoBO 1
     * @param receptEquipInfo2 ReceptEquipInfoBO 2
     * @return 最初の ReceptEquipInfoBO が 2 番目の ReceptEquipInfoBO より小さい場合は負の整数、両方が等しい場合は 0、
     * 最初の引数が 2 番目の引数より大きい場合は正の整数
     */
    private static int receptEquipInfoCompare(int mreFlag, int receptKind,
        ReceptEquipInfoBO receptEquipInfo1, ReceptEquipInfoBO receptEquipInfo2) {

        int result = 0;
        if (mreFlag == FilterObject.OPTION_B
            && receptKind != ReceptEquipGokiListInfoBO.RECEPT_KIND_NO_BSERIES) {

            // 簡易ＲＥ情報
            EquipInfoBO equipInfo1 = receptEquipInfo1.getBkupREInfoBO();
            EquipInfoBO equipInfo2 = receptEquipInfo2.getBkupREInfoBO();
            if ((equipInfo1 == null || equipInfo1.getDivId() == null)
                && (equipInfo2 == null || equipInfo2.getDivId() == null)) {
                // 共に null のときは 0
                return 0;
            } else if (equipInfo1 == null || equipInfo1.getDivId() == null) {
                // equipInfo1 が null なので equipInfo1 を上
                return 1;
            } else if (equipInfo2 == null || equipInfo2.getDivId() == null) {
                // equipInfo2 が null なので equipInfo1 を下
                return -1;
            }
            result = equipInfoCompare(equipInfo1, equipInfo2);
            if (result != 0) {
                return result;
            }
            int subClassType1 = getSubClassTypeBSeries(receptEquipInfo1
                .getClassType());
            int subClassType2 = getSubClassTypeBSeries(receptEquipInfo2
                .getClassType());

            result = intCompare(subClassType1, subClassType2);
            if (result != 0) {
                return result;
            }
        } else {
            if (receptEquipInfo1.getClassType() == 0
                || receptEquipInfo2.getClassType() == 0) {
                // 表示装置が簡易ＲＥの場合
                if ((receptEquipInfo1.getClassType() == 0)
                    && (receptEquipInfo2.getClassType() == 0)) {
                    // 共に null のときは続行
                    result = equipInfoCompare(receptEquipInfo1
                        .getBkupREInfoBO(), receptEquipInfo2.getBkupREInfoBO());
                    if (result != 0) {
                        return result;
                    }
                } else if (receptEquipInfo1.getClassType() == 0) {
                    // equipInfo2 が null なので equipInfo1 を上
                    return -1;
                } else if (receptEquipInfo2.getClassType() == 0) {
                    // equipInfo1 が null なので equipInfo1 を下
                    return 1;
                }
            } else {
                if ((ReceptEquipInfoBO.CLASS_TYPE_1 <= receptEquipInfo1
                    .getClassType() && receptEquipInfo1.getClassType() <= ReceptEquipInfoBO.CLASS_TYPE_11)
                    && (ReceptEquipInfoBO.CLASS_TYPE_1 <= receptEquipInfo2
                        .getClassType() && receptEquipInfo2.getClassType() <= ReceptEquipInfoBO.CLASS_TYPE_11)) {
                    // センタ接続装置情報
                    result = equipInfoCompare(receptEquipInfo1
                        .getCenterConnectEquipInfoBO(), receptEquipInfo2
                        .getCenterConnectEquipInfoBO());
                    if (result != 0) {
                        return result;
                    }
                }
            }
            int subClassType1 = getSubClassTypeMSeries(receptEquipInfo1
                .getClassType());
            int subClassType2 = getSubClassTypeMSeries(receptEquipInfo2
                .getClassType());

            result = intCompare(subClassType1, subClassType2);
            if (result != 0) {
                return result;
            }
        }

        if ((ReceptEquipInfoBO.CLASS_TYPE_1 <= receptEquipInfo1.getClassType() && receptEquipInfo1
            .getClassType() <= ReceptEquipInfoBO.CLASS_TYPE_18)
            && (ReceptEquipInfoBO.CLASS_TYPE_1 <= receptEquipInfo2
                .getClassType() && receptEquipInfo2.getClassType() <= ReceptEquipInfoBO.CLASS_TYPE_18)) {
            result = equipInfoCompare(receptEquipInfo1
                .getInfoTransEquipInfoBO(), receptEquipInfo2
                .getInfoTransEquipInfoBO());
            if (result != 0) {
                return result;
            }
        }
        if ((ReceptEquipInfoBO.CLASS_TYPE_1 <= receptEquipInfo1.getClassType() && receptEquipInfo1
            .getClassType() <= ReceptEquipInfoBO.CLASS_TYPE_20)
            && (ReceptEquipInfoBO.CLASS_TYPE_1 <= receptEquipInfo2
                .getClassType() && receptEquipInfo2.getClassType() <= ReceptEquipInfoBO.CLASS_TYPE_20)) {
            result = equipInfoCompare(receptEquipInfo1
                .getInfoTransEquipUnitInfoBO(), receptEquipInfo2
                .getInfoTransEquipUnitInfoBO());
            if (result != 0) {
                return result;
            }
        }
        // 階層種別
        result = intCompare(receptEquipInfo1.getClassType(), receptEquipInfo2
            .getClassType());
        if (result != 0) {
            return result;
        }
        result = equipInfoCompare(receptEquipInfo1.getMonitorEquipInfoBO(), 
            receptEquipInfo2.getMonitorEquipInfoBO());
        return result;
    }

    /**
     * <p>[概 要] 指定された階層種別から装置の比較関数で比較する値を判定しその値を返します。</p>
     * <p>[詳 細] 値は指定された階層種別によって以下の値を返します。
     * <ul>
     * <li>センタ接続装置(直収):1<li>
     * <li>情報転送装置(RE):2<li>
     * <li>情報転送装置(仮想RE):3<li>
     * <li>センタ接続装置監視対象外の情報転送装置(RE):4<li>
     * <li>センタ接続装置監視対象外の情報転送装置(仮想RE):5<li>
     * <li>情報転送装置監視対象外の情報転送装置ユニット:6<li>
     * <li>情報転送装置ユニット監視対象外の監視装置:7<li>
     * <li>SNMP装置:8<li>
     * <li>上記以外:9<li>
     * </ul>
     * </p>
     * <p>[備 考] 特にありません。</p>
     * @param classType 指定された階層種別
     * @return 装置の比較関数で比較する値
     */
    private static int getSubClassTypeMSeries(int classType) {

        switch (classType) {
        case 0:
            return 0;
        case ReceptEquipInfoBO.CLASS_TYPE_1:
        case ReceptEquipInfoBO.CLASS_TYPE_2:
        case ReceptEquipInfoBO.CLASS_TYPE_3:
        case ReceptEquipInfoBO.CLASS_TYPE_4:
            return 1;
        case ReceptEquipInfoBO.CLASS_TYPE_5:
        case ReceptEquipInfoBO.CLASS_TYPE_6:
        case ReceptEquipInfoBO.CLASS_TYPE_7:
        case ReceptEquipInfoBO.CLASS_TYPE_8:
            return 2;
        case ReceptEquipInfoBO.CLASS_TYPE_9:
        case ReceptEquipInfoBO.CLASS_TYPE_10:
        case ReceptEquipInfoBO.CLASS_TYPE_11:
            return 3;
        case ReceptEquipInfoBO.CLASS_TYPE_12:
        case ReceptEquipInfoBO.CLASS_TYPE_13:
        case ReceptEquipInfoBO.CLASS_TYPE_14:
        case ReceptEquipInfoBO.CLASS_TYPE_15:
            return 4;
        case ReceptEquipInfoBO.CLASS_TYPE_16:
        case ReceptEquipInfoBO.CLASS_TYPE_17:
        case ReceptEquipInfoBO.CLASS_TYPE_18:
            return 5;
        case ReceptEquipInfoBO.CLASS_TYPE_19:
        case ReceptEquipInfoBO.CLASS_TYPE_20:
            return 6;
        case ReceptEquipInfoBO.CLASS_TYPE_21:
            return 7;
        case ReceptEquipInfoBO.CLASS_TYPE_22:
            return 8;
        default:
            break;
        }
        return 9;
    }

    /**
     * <p>[概 要] 指定された階層種別から装置の比較関数で比較する値を判定しその値を返します。</p>
     * <p>[詳 細] 値は指定された階層種別によって以下の値を返します。
     * <ul>
     * <li>センタ接続装置(直収):1<li>
     * <li>情報転送装置(RE):2<li>
     * <li>情報転送装置(仮想RE):3<li>
     * <li>SNMP装置:8<li>
     * <li>上記以外:9<li>
     * </ul>
     * </p>
     * <p>[備 考] 特にありません。</p>
     * @param classType 指定された階層種別
     * @return 装置の比較関数で比較する値
     */
    private static int getSubClassTypeBSeries(int classType) {

        switch (classType) {
        case 0:
            return 0;
        case ReceptEquipInfoBO.CLASS_TYPE_1:
        case ReceptEquipInfoBO.CLASS_TYPE_2:
        case ReceptEquipInfoBO.CLASS_TYPE_3:
        case ReceptEquipInfoBO.CLASS_TYPE_4:
            return 1;
        case ReceptEquipInfoBO.CLASS_TYPE_5:
        case ReceptEquipInfoBO.CLASS_TYPE_6:
        case ReceptEquipInfoBO.CLASS_TYPE_7:
        case ReceptEquipInfoBO.CLASS_TYPE_8:
        case ReceptEquipInfoBO.CLASS_TYPE_12:
        case ReceptEquipInfoBO.CLASS_TYPE_13:
        case ReceptEquipInfoBO.CLASS_TYPE_14:
        case ReceptEquipInfoBO.CLASS_TYPE_15:
            return 2;
        case ReceptEquipInfoBO.CLASS_TYPE_9:
        case ReceptEquipInfoBO.CLASS_TYPE_10:
        case ReceptEquipInfoBO.CLASS_TYPE_11:
        case ReceptEquipInfoBO.CLASS_TYPE_16:
        case ReceptEquipInfoBO.CLASS_TYPE_17:
        case ReceptEquipInfoBO.CLASS_TYPE_18:
            return 3;
        case ReceptEquipInfoBO.CLASS_TYPE_19:
        case ReceptEquipInfoBO.CLASS_TYPE_20:
            // 情報転送装置が存在しないのでこのパターンでＢ系は存在しない。
            return 6;
        case ReceptEquipInfoBO.CLASS_TYPE_21:
            // 情報転送装置が存在しないのでこのパターンでＢ系は存在しない。
            return 7;
        case ReceptEquipInfoBO.CLASS_TYPE_22:
            return 8;
        default:
            break;
        }
        return 9;
    }
    /**
     * <p>[概 要] 2 つの EquipInfoBO を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equipInfo1 EquipInfoBO 1
     * @param equipInfo2 EquipInfoBO 2
     * @return 最初の EquipInfoBO が 2 番目の EquipInfoBO より小さい場合は負の整数、両方が等しい場合は 0、
     * 最初の引数が 2 番目の引数より大きい場合は正の整数
     */
    private static int equipInfoCompare(EquipInfoBO equipInfo1,
        EquipInfoBO equipInfo2) {

        if ((equipInfo1 == null || equipInfo1.getDivId() == null)
            && (equipInfo2 == null || equipInfo2.getDivId() == null)) {
            // 共に null のときは等しい
            return 0;
        }
        if (equipInfo2 == null || equipInfo2.getDivId() == null) {
            // equipInfo2 が null なので equipInfo1 を下
            return 1;
        }
        if (equipInfo1 == null || equipInfo1.getDivId() == null) {
            // equipInfo1 が null なので equipInfo1 を上
            return -1;
        }
        // ビル区分（自他）
        int result = intCompare(equipInfo1.getBillDiv(), equipInfo2
            .getBillDiv());
        if (result != 0) {
            return result;
        }

        // ビル読み仮名
        result = stringCompare(equipInfo1.getBillKnm(), equipInfo2.getBillKnm());
        if (result != 0) {
            return result;
        }
        // フロア
        result = intCompare(equipInfo1.getFloorCd(), equipInfo2.getFloorCd());
        if (result != 0) {
            return result;
        }
        // 機器品名CD
        result = longCompare(equipInfo1.getKikiCd(), equipInfo2.getKikiCd());
        if (result != 0) {
            return result;
        }
        // 号器
        result = intCompare(equipInfo1.getGoki(), equipInfo2.getGoki());
        if (result != 0) {
            return result;
        }
        return result;
    }

    /**
     * <p>[概 要] 2 つの String を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param string1 String 1
     * @param string2 String 2
     * @return 最初の String が 2 番目の String より小さい場合は負の整数、両方が等しい場合は 0、
     * 最初の引数が 2 番目の引数より大きい場合は正の整数
     */
    private static int stringCompare(String string1, String string2) {

        if (string1 == null && string2 == null) {
            // 共に null のときは等しい
            return 0;
        }
        if (string2 == null) {
            // string2 が null なので string1 を大とする（string1 が上）
            return -1;
        }
        if (string1 == null) {
            // string1 が null なので string2 大とする（string1 が下）
            return 1;
        }
        return string1.compareTo(string2);
    }

    /**
     * <p>[概 要] 2 つの int を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param code1 int 1
     * @param code2 int 2
     * @return 最初の int が 2 番目の int より小さい場合は負の整数、両方が等しい場合は 0、
     * 最初の引数が 2 番目の引数より大きい場合は正の整数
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
        Integer.toString(1);
        if (code1 == NullValueConstants.INT_NULL) {
            // code1 が null なので大とする（code1 が下）
            return 1;
        }
        return (code1 < code2 ? -1 : (code1 == code2 ? 0 : 1));
    }

    /**
     * <p>[概 要] 2 つの long を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param code1 long 1
     * @param code2 long 2
     * @return 最初の long が 2 番目の long より小さい場合は負の整数、両方が等しい場合は 0、
     * 最初の引数が 2 番目の引数より大きい場合は正の整数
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

        return (code1 < code2 ? -1 : (code1 == code2 ? 0 : 1));
    }

    /**
     * <p>[概 要] 表示装置情報を指定されたコンボボックスアイテムのコードで比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selection コンボボックスアイテムのコード
     * @param isOrderAscending 昇順フラグ
     * @param dispEquipInfo1 表示装置情報 1
     * @param dispEquipInfo2 表示装置情報 2
     * @return 最初の表示装置情報が 2 番目の表示装置情報より小さい場合は負の整数、両方が等しい場合は 0、
     * 最初の引数が 2 番目の引数より大きい場合は正の整数
     */
    private int selectionItemCompare(int selection, boolean isOrderAscending,
        DispEquipInfoBO dispEquipInfo1, DispEquipInfoBO dispEquipInfo2) {

        int result = 0;
        switch (selection) {
        case SORT_ITEM_INDEX_FLOOR:
            result = intCompare(dispEquipInfo1.getFloorCd(), dispEquipInfo2
                .getFloorCd());
            break;
        case SORT_ITEM_INDEX_KIKI:
            result = longCompare(dispEquipInfo1.getKikiCd(), dispEquipInfo2
                .getKikiCd());
            break;
        case SORT_ITEM_INDEX_GOKI:
            result = intCompare(dispEquipInfo1.getGoki(), dispEquipInfo2
                .getGoki());
            break;
        default:
            return 0;
        }

        if (isOrderAscending) {
            return result;
        } else {
            return result * -1;
        }
    }

    /**
     * <p>[概 要] RegIntMeasDispTableRow のコレクションで「全体順序付け」を行う比較関数です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 福井 紀隆
     */
    static final class ReceptEquipInfoComparator implements Comparator {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: TableRowComparator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        ReceptEquipInfoComparator() {

        }

        /**
         * <p>[概 要] 順序付けのために 2 つの ReceptEquipInfoBO を比較します。</p>
         * <p>[詳 細] フロア、機器品名CD、号器を昇順に比較します。</p>
         * <p>[備 考] 特にありません。</p>
         * @param receptEquipInfo1 ReceptEquipInfoBO 1
         * @param receptEquipInfo2 ReceptEquipInfoBO 2
         * @return 最初の RegIntMeasDispTableRow が 2 番目の RegIntMeasDispTableRow より小さい場合は
         * 負の整数、両方が等しい場合は 0、最初の引数が 2 番目の引数より大きい場合は正の整数
         */
        public int compare(Object receptEquipInfo1, Object receptEquipInfo2) {

            DispEquipInfoBO dispEquipInfo1 = ((ReceptEquipInfoBO) receptEquipInfo1)
                .getDispEquipInfoBO();

            DispEquipInfoBO dispEquipInfo2 = ((ReceptEquipInfoBO) receptEquipInfo2)
                .getDispEquipInfoBO();

            int result;
            result = intCompare(dispEquipInfo1.getFloorCd(), dispEquipInfo2
                .getFloorCd());
            if (result != 0) {
                return result;
            }
            result = longCompare(dispEquipInfo1.getKikiCd(), dispEquipInfo2
                .getKikiCd());
            if (result != 0) {
                return result;
            }
            result = intCompare(dispEquipInfo1.getGoki(), dispEquipInfo2
                .getGoki());
            return result;
        }
    }
}

/*
 * $Log: TableRowComparator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */