package jp.co.ntt_f.ops.client.support.support.supportbasic.common;

import java.util.Comparator;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0160SI4 追加行
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
// CWK2-0160SI4 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportBasicOutputBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] オブジェクトの比較基準クラスです。</p>
 * <p>[詳 細] Collections.sortなどに渡して使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/05/03 CWK2-0161SI4 対応。
 *            2006/06/07 CWK2-0160SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長谷川 太郎 初版
 * @author 2006/05/03 山中 泉 CWK2-0161SI4 対応
 * @author 2006/06/07 西村 正英 CWK2-0160SI4 対応
 */
public class ComparatorSupportInfoList implements Comparator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComparatorSupportInfoList.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 1番目のコンボボックスのデータ行です。
     */
    private int comb1 = 0;

    /**
     * 2番目のコンボボックスのデータ行です。
     */
    private int comb2 = 0;

    /**
     *3番目のコンボボックスのデータ行です。
     */
    private int comb3 = 0;

    /**
     *4番目のコンボボックスのデータ行です。
     */
    private int comb4 = 0;

    /**
     * 1番目のラジオボタンのデータです。true:昇順 false:降順
     */
    private boolean radio1 = true;

    /**
     * 2番目のラジオボタンのデータです。true:昇順 false:降順
     */
    private boolean radio2 = true;

    /**
     * 3番目のラジオボタンのデータです。true:昇順 false:降順
     */
    private boolean radio3 = true;

    /**
     * 4番目のラジオボタンのデータです。true:昇順 false:降順
     */
    private boolean radio4 = true;
    /**
     * 文字列フィールドの場所を表したインデックスです。
     */
    private int[] stringItemIndex
        = {1, 11, 13, 16, 18, 19, 20, 21};

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(ComparatorSupportInfoList.class);

    /**
     * <p>[概 要] 並び替え条件を設定します。</p>
     * <p>[詳 細] 並び替え画面で選択されたデータを取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param combNo1 一番目のコンボボックスのデータ行
     * @param combNo2 二番目のコンボボックスのデータ行
     * @param combNo3 三番目のコンボボックスのデータ行
     * @param radioNo1 一番目のラジオボタンのboolean
     * @param radioNo2 二番目のラジオボタンのboolean
     * @param radioNo3 三番目のラジオボタンのboolean
     */
    public void setParam(
            int combNo1,
            int combNo2,
            int combNo3,
            boolean radioNo1,
            boolean radioNo2,
            boolean radioNo3) {

        setParam(combNo1, combNo2, combNo3, 0,
                radioNo1, radioNo2, radioNo3, true);
    }

    /**
     * <p>[概 要] 並び替え条件を設定します。</p>
     * <p>[詳 細] 並び替え画面で選択されたデータを取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param combNo1 一番目のコンボボックスのデータ行
     * @param combNo2 二番目のコンボボックスのデータ行
     * @param combNo3 三番目のコンボボックスのデータ行
     * @param combNo4 四番目のコンボボックスのデータ行
     * @param radioNo1 一番目のラジオボタンのboolean
     * @param radioNo2 二番目のラジオボタンのboolean
     * @param radioNo3 三番目のラジオボタンのboolean
     * @param radioNo4 四番目のラジオボタンのboolean
     */
    public void setParam(
            int combNo1,
            int combNo2,
            int combNo3,
            int combNo4,
            boolean radioNo1,
            boolean radioNo2,
            boolean radioNo3,
            boolean radioNo4) {

        this.comb1  = combNo1;  // コンボボックス行
        this.comb2  = combNo2;  // コンボボックス行
        this.comb3  = combNo3;  // コンボボックス行
        this.comb4  = combNo4;  // コンボボックス行
        this.radio1 = radioNo1; // ラジオボタンboolean
        this.radio2 = radioNo2; // ラジオボタンboolean
        this.radio3 = radioNo3; // ラジオボタンboolean
        this.radio4 = radioNo4; // ラジオボタンboolean
    }

    /**
     * <p>[概 要] 指定されたインデックスのフィールドが文字列フィールドかチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 指定されたインデックス
     * @return TRUE 文字列フィールド FALSE 数値フィールド
     */
    private boolean isStringField(int index) {
        for (int i = 0; i < stringItemIndex.length; i++) {
            if (stringItemIndex[i] == index) {
                return true;
            }
        }
        return false;
    }

    /**
     * <p>[概 要] 並び替えを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param object1 比較データ1
     * @param object2 比較データ2
     * @return 昇順か降順かの判別
     */
    public int compare(Object object1, Object object2) {
        try {
            AccessComparatorSupportInfoList comp1 = new AccessComparatorSupportInfoList(object1);
            AccessComparatorSupportInfoList comp2 = new AccessComparatorSupportInfoList(object2);
            // 最優先コンボボックス
            if (comb1 != -1 && (comp1.get(comb1)).compareTo(comp2.get(comb1)) != 0) {
                // 昇順
                if (radio1) {
                    if (isStringField(comb1)) {
                         return (comp1.get(comb1)).compareTo(comp2.get(comb1));
                    } else {
                         int i = Integer.parseInt(comp1.get(comb1));
                        int j = Integer.parseInt(comp2.get(comb1));

                        if (i < j) {
                            return -1;
                        } else if (i > j) {
                            return 1;
                        }
                    }
                } else { // 降順
                    if (isStringField(comb1)) {
                        return (comp1.get(comb1)).compareTo(comp2.get(comb1)) * -1;
                    } else {
                        int i = Integer.parseInt(comp1.get(comb1));
                        int j = Integer.parseInt(comp2.get(comb1));
                        if (i < j) {
                            return 1;
                        } else if (i > j) {
                            return -1;
                        }
                    }
                }
            }
            // 2番目コンボボックス
            if (comb2 != -1 && (comp1.get(comb2)).compareTo(comp2.get(comb2)) != 0) {
                // 昇順
                if (radio2) {
                    if (isStringField(comb2)) {
                        return (comp1.get(comb2)).compareTo(comp2.get(comb2));
                    } else {
                        int i = Integer.parseInt(comp1.get(comb2));
                        int j = Integer.parseInt(comp2.get(comb2));
                        if (i < j) {
                            return -1;
                        } else if (i > j) {
                            return 1;
                        }
                    }
                } else { // 降順
                    if (isStringField(comb2)) {
                        return (comp1.get(comb2)).compareTo(comp2.get(comb2)) * -1;
                    } else {
                        int i = Integer.parseInt(comp1.get(comb2));
                        int j = Integer.parseInt(comp2.get(comb2));
                        if (i < j) {
                            return 1;
                        } else if (i > j) {
                            return -1;
                        }
                    }
                }
            }

            // 3番目コンボボックス
            if (comb3 != -1 && (comp1.get(comb3)).compareTo(comp2.get(comb3)) != 0) {
                // 昇順
                if (radio3) {
                    if (isStringField(comb3)) {
                        return (comp1.get(comb3)).compareTo(comp2.get(comb3));
                    } else {
                        int i = Integer.parseInt(comp1.get(comb3));
                        int j = Integer.parseInt(comp2.get(comb3));
                        if (i < j) {
                            return -1;
                        } else if (i > j) {
                            return 1;
                        }
                    }
                } else { // 降順
                    if (isStringField(comb3)) {
                        return (comp1.get(comb3)).compareTo(comp2.get(comb3)) * -1;
                    } else {
                        int i = Integer.parseInt(comp1.get(comb3));
                        int j = Integer.parseInt(comp2.get(comb3));
                        if (i < j) {
                            return 1;
                        } else if (i > j) {
                            return -1;
                        }
                    }
                }
            }

            // 4番目コンボボックス
            if (comb4 != -1 && (comp1.get(comb4)).compareTo(comp2.get(comb4)
                            ) != 0) {
                // 昇順
                if (radio4) {
                    if (isStringField(comb4)) {
                        return (comp1.get(comb4)).compareTo(comp2.get(comb4));
                    } else {
                        int i = Integer.parseInt(comp1.get(comb4));
                        int j = Integer.parseInt(comp2.get(comb4));
                        if (i < j) {
                            return -1;
                        } else if (i > j) {
                            return 1;
                        }
                    }
                } else { // 降順
                    if (isStringField(comb4)) {
                        return (comp1.get(comb4)).compareTo(comp2.get(comb4)) * -1;
                    } else {
                        int i = Integer.parseInt(comp1.get(comb4));
                        int j = Integer.parseInt(comp2.get(comb4));
                        if (i < j) {
                            return 1;
                        } else if (i > j) {
                            return -1;
                        }
                    }
                }
            } else {
                return 1;
            }
        } catch (ArrayIndexOutOfBoundsException aiobe) {
            MHH.error(aiobe);
            return 1;
        } catch (NumberFormatException nfe) {
            MHH.error(nfe);
            return 1;
        } catch (Exception e) {
            MHH.error(e);
            return 1;
        }
        return 1;
    }

    /**
     * <p>[概 要] 比較クラスで使用する</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 長谷川
     */
    private class AccessComparatorSupportInfoList {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: ComparatorSupportInfoList.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /** ソート比較クラス */
        private SupportBasicOutputBO compBo;

        /**
         * コンストラクタ
         * @param bo 対応情報検索結果クラス
         */
        public AccessComparatorSupportInfoList(Object bo) {
            this.compBo = ( SupportBasicOutputBO )bo;
        }
        /**
         * <p>[概 要] ソート項目にコンボボックスのインデックスでアクセスします。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param index コンボボックスインデックス
         * @return インデックスで指定された項目値
         */
        public String get(int index) {
            return getOriginal(index) == null ? "" : getOriginal(index);
        }
        /**
         * <p>[概 要] ソート項目にコンボボックスのインデックスでアクセスします。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param index コンボボックスインデックス
         * @return インデックスで指定された項目値
         */
        private String getOriginal(int index) {

            switch (index) {
                case 1: // 対応番号
                    return compBo.getTaiouNo();

                case 2: // 対応状態
                    return Integer.toString(compBo.getTaiouJyoutai());

                case 3: // ＳＣ引継ぎ
                    return Integer.toString(compBo.getScHikitugiFlg());

                case 4: // 対応優先度
                    return Integer.toString(compBo.getTaiouYusenCd());

                case 5: // 情報区分・監視対象
                    return Integer.toString(compBo.getJohokbnCd());

                case 6: // 情報種別
                    return Integer.toString(compBo.getJohosbtCd());

                case 7: // ブロック
                    return Integer.toString(compBo.getSitenCd());

                case 8: // 県域
                    return Integer.toString(compBo.getEigyoCd());

                case 9: // サービスセンタ
                    return Integer.toString(compBo.getScCd());

                case 10: // ビルランク
                    return Integer.toString(compBo.getBlrankCd());

                case 11:    // ビル
                    return compBo.getBillKnm();

                case 12:    // フロア
                    return Integer.toString(compBo.getFloorCd());

                case 13:    // 設備
                    // CWK2-0160SI4 修正開始
//                    return compBo.getSotiId();
                    // 機器品名CDを取得
                    String kikiCd;
                    if (compBo.getKikiCd() == NullValueConstants.LONG_NULL) {
                        kikiCd = "0000000000";
                    } else {
                        kikiCd = StringUtil.leftPadding(String.valueOf(compBo.getKikiCd()), "0", 10);
                    }

                    // 号器を取得
                    String goki;
                    if (compBo.getGoki() == NullValueConstants.INT_NULL) {
                        goki = "0000";
                    } else {
                        goki = StringUtil.leftPadding(String.valueOf(compBo.getGoki()), "0", 4);
                    }

                    return kikiCd + goki;
                    // CWK2-0160SI4 修正終了

                case 14:    // 資産管理会社
                    return Integer.toString(compBo.getSisnkaiSotaCd());

                case 15:    // 警報種別
                    return Integer.toString(compBo.getKeihousbtCd());

                case 16:    // 警報内容
                    // CWK2-0161SI4 修正開始
//                    return compBo.getKeihouTaNm();
                    return Integer.toString(compBo.getKeihouCd());
                    // CWK2-0161SI4 修正終了

                case 17:    // 対応分類
                    return Integer.toString(compBo.getTaioubunruiCd());

                case 18:    // 発生日時
                    return convTimeStamp(compBo.getHatuDt());

                case 19:    // 復旧日時
                    return convTimeStamp(compBo.getHukuDt());

                case 20:    // 対応発行日時
                    return convTimeStamp(compBo.getTaiouHakkouMdt());

                case 21:    // 対応完了日時
                    return convTimeStamp(compBo.getTaiouKanMdt());

                default:
                    return "";  // 本来通過することのない箇所です
            }
        }
    }

    /**
     * <p>[概 要] タイムスタンプをYYYY/MM/DD HH:mmの形で返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ts 変換前の日付
     * @return String 変換後の日付
     */
    private String convTimeStamp(Object ts) {
        String tmp = "";
        if (ts != null) {
            if (ts instanceof String) {
                tmp = (String) ts;
            } else {
                tmp = ts.toString();
            }
        }
        String ret = tmp.replaceAll("-", "/");
        return ret;
    }
}

/*
 * $Log: ComparatorSupportInfoList.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */