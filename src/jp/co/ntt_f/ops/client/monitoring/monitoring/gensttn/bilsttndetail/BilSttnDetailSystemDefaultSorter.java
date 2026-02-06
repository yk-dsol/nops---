package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail;

import java.util.ArrayList;
import java.util.Collections;
// CWK2-0007SP(CWK2-0129SI3) 追加開始
import java.util.Iterator;
import java.util.LinkedHashMap;
// CWK2-0007SP(CWK2-0129SI3) 追加終了
import java.util.List;
// CWK2-0007SP(CWK2-0129SI3) 追加行
import java.util.Map;

// CWK2-0007SP(CWK2-0129SI3) 追加開始
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0007SP(CWK2-0129SI3) 追加終了

/**
 * <p>[概 要] ビル状況詳細機能で使用する並べ替え処理を提供します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/2/17 CWK2-0089 SI3 対応。
 *            2006/3/22 CWK2-0007 SP(CWK2-0129 SI3) 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 辻本 雅章
 * @author 2006/2/17 梶村 健太 CWK2-0089 SI3 対応
 * @author 2006/3/22 梶村 健太 CWK2-0007 SP(CWK2-0129 SI3) 対応
 */
final class BilSttnDetailSystemDefaultSorter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnDetailSystemDefaultSorter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    // CWK2-0007SP(CWK2-0129SI3) 追加開始
    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(BilSttnDetailSystemDefaultSorter.class);
    // CWK2-0007SP(CWK2-0129SI3) 追加終了

    // CWK2-0089 SI3 削除開始
    ///**
    // * ビル状況詳細機能で使用する行グループリストです。
    // */
    //private static List rowGroupList;
    // CWK2-0089 SI3 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private BilSttnDetailSystemDefaultSorter () {
    }

    /**
     * <p>[概 要] 並べ替え処理を実行します。</p>
     * <p>[詳 細] デフォルトの並べ替え条件の場合に使用されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList ビル状況詳細機能で使用する行グループリスト
     * @return 並べ替え後のビル状況詳細機能で使用する行グループリスト
     */
    public static List sortSystemdefault(List newRowGroupList) {

        // CWK2-0007SP(CWK2-0129SI3) 修正開始
        //// 0件の場合返す
        //if (newRowGroupList.size() < 1) {
        // return newRowGroupList;
        //}
        //
        //// CWK2-0089 SI3 修正行
        //List rowGroupList = newRowGroupList;
        //
        //// 発生日付の昇順に並べ替え
        //Collections.sort(rowGroupList, new BilSttnDetailComparator(new String[]{"03", "00", "00"},
        //                                                     new boolean[]{true, true, true}));
        //
        //// sort後の行グループリスト
        //List rowGroupListSort = new ArrayList();
        //// 1件目を入れます
        //rowGroupListSort.add(rowGroupList.get(0));
        //// rowGroupListのサイズ取得
        //int rowGroupListSize = rowGroupList.size();
        //// システムデフォルトソート
        //for (int i = 1; i < rowGroupListSize; i++) {
        //
        //    // 1行分の取り出し
        //    BilSttnDetailAlarmInfo alarmInfo = ((BilSttnDetailRowGroup) rowGroupList.get(i)).getAlarmInfo();
        //    // 行の挿入
        //    rowGroupListSort.add(getIndex(rowGroupListSort, alarmInfo) + 1, rowGroupList.get(i));
        //}
        //return rowGroupListSort;

        // １件以下の場合はソートの必要がないため処理を行なわない
        if (newRowGroupList.size() <= 1) {
            return newRowGroupList;
        }

        // 発生日付の昇順に並べ替え
        Collections.sort(newRowGroupList, new BilSttnDetailComparator(new String[]{"03", "00", "00"},
                                                                    new boolean[]{true, true, true}));

        Map floorMap = new LinkedHashMap();

        // 行グループリスト件数分処理繰返し
        int size = newRowGroupList.size();
        for (int i = 0; i < size; i++) {

            // 行グループリストから行グループ取得
            BilSttnDetailRowGroup rowGroup = (BilSttnDetailRowGroup) newRowGroupList.get(i);
            // 行グループに関連する警報情報取得
            BilSttnDetailAlarmInfo alarmInfo = rowGroup.getAlarmInfo();

            // フロアCD
            int floorCd = alarmInfo.getFloorCd();
            // 機器品名CD
            long kikiCd = alarmInfo.getKikiCd();
            // 監視装置名称（個別）
            String sotiNm = alarmInfo.getNewestSotNm2();
            // 号器
            int goki = alarmInfo.getNewestGoki();

            Map kikiMap = (Map) floorMap.get(String.valueOf(floorCd));
            if (kikiMap == null) {

                kikiMap = new LinkedHashMap();
                floorMap.put(String.valueOf(floorCd), kikiMap);
            }

            Map sotiMap = (Map) kikiMap.get(String.valueOf(kikiCd));
            if (sotiMap == null) {

                sotiMap = new LinkedHashMap();
                kikiMap.put(String.valueOf(kikiCd), sotiMap);
            }

            Map gokiMap = (Map) sotiMap.get(sotiNm);
            if (gokiMap == null) {

                gokiMap = new LinkedHashMap();
                sotiMap.put(sotiNm, gokiMap);
            }

            List leafList = (List) gokiMap.get(String.valueOf(goki));
            if (leafList == null) {

                leafList = new ArrayList();
                gokiMap.put(String.valueOf(goki), leafList);
            }
            leafList.add(rowGroup);
        }

        // 並べ替え後の行グループリスト
        List result = new ArrayList();

        for (Iterator floorIt = floorMap.values().iterator(); floorIt.hasNext();) {
            Map kikiMap = (Map) floorIt.next();
            for (Iterator kikiIt = kikiMap.values().iterator(); kikiIt.hasNext();) {
                Map sotiMap = (Map) kikiIt.next();
                for (Iterator sotiIt = sotiMap.values().iterator(); sotiIt.hasNext();) {
                    Map gokiMap = (Map) sotiIt.next();
                    for (Iterator gokiIt = gokiMap.values().iterator(); gokiIt.hasNext();) {
                        List leafList = (List) gokiIt.next();
                        result.addAll(leafList);
                    }
                }
            }
        }

        floorMap.clear();
        floorMap = null;

        return result;
        // CWK2-0007SP(CWK2-0129SI3) 修正終了
    }

    /**
     * <p>[概 要] 行グループリストに挿入するインデックスを返します。</p>
     * <p>[詳 細] 条件はシステムデフォルトソートをもとにして返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroupListSort ソートに使用する行グループリスト
     * @param alarmInfo 挿入する警報情報
     * @return 挿入するインデックス
     */
    static int getIndex(List rowGroupListSort, BilSttnDetailAlarmInfo alarmInfo) {

        // CWK2-0007SP(CWK2-0129SI3) 修正開始
        //int[] result = {-1, -1};
        //boolean resultflg = false;
        //
        //// フロアＣＤ
        //// rowGroupListSortのサイズ取得
        //int rowGroupListSortSize = rowGroupListSort.size();
        //for (int i = 0; i < rowGroupListSortSize; i++) {
        //
        //    // 一行分の警報情報取得
        //    BilSttnDetailAlarmInfo alramInfoSort = ((BilSttnDetailRowGroup) rowGroupListSort.get(i)).getAlarmInfo();
        //
        //    if (alarmInfo.getFloorCd() == alramInfoSort.getFloorCd()) {
        //
        //        if (!resultflg) {
        //
        //            result[0] = i;
        //            result[1] = i;
        //            resultflg = true;
        //        } else {
        //
        //            result[1] = i;
        //        }
        //    }
        //}
        //if (!resultflg) {
        //
        //    return rowGroupListSort.size() - 1;
        //}
        //if (result[0] == result[1]) {
        //
        //    return result[1];
        //}
        //
        //int resultvalue = result[1];
        //resultflg = false;
        //// 機器品名ＣＤ
        //for (int i = result[0]; i <= resultvalue; i++) {
        //
        //    // 一行分の警報情報取得
        //    BilSttnDetailAlarmInfo alramInfoSort = ((BilSttnDetailRowGroup) rowGroupListSort.get(i)).getAlarmInfo();
        //
        //    if (alarmInfo.getKikiCd() == alramInfoSort.getKikiCd()) {
        //
        //        if (!resultflg) {
        //
        //            result[0] = i;
        //            result[1] = i;
        //            resultflg = true;
        //        } else {
        //
        //            result[1] = i;
        //        }
        //    }
        //}
        //if (result[0] == result[1] || !resultflg) {
        //
        //    return result[1];
        //}
        //
        //resultvalue = result[1];
        //resultflg = false;
        //// 監視装置名称（個別）
        //for (int i = result[0]; i <= resultvalue; i++) {
        //
        //    // 一行分の警報情報取得
        //    BilSttnDetailAlarmInfo alramInfoSort = ((BilSttnDetailRowGroup) rowGroupListSort.get(i)).getAlarmInfo();
        //
        //    // 比較元、または比較先の監視装置名称（個別）がnullの場合
        //    // 共にnullの場合は次の処理を行なう必要がある。
        //    if ((alarmInfo.getNewestSotNm2() == null || alramInfoSort.getNewestSotNm2() == null)
        //            && !(alarmInfo.getNewestSotNm2() == null && alramInfoSort.getNewestSotNm2() == null)) {
        //
        //        continue;
        //    }
        //
        //    if ((alarmInfo.getNewestSotNm2() == null && alramInfoSort.getNewestSotNm2() == null)
        //            || (alarmInfo.getNewestSotNm2().equals(alramInfoSort.getNewestSotNm2()))) {
        //
        //        if (!resultflg) {
        //
        //            result[0] = i;
        //            result[1] = i;
        //            resultflg = true;
        //        } else {
        //
        //            result[1] = i;
        //        }
        //    }
        //}
        //if (result[0] == result[1] || !resultflg) {
        //
        //    return result[1];
        //}
        //
        //resultvalue = result[1];
        //resultflg = false;
        //// 号器
        //for (int i = result[0]; i <= resultvalue; i++) {
        //
        //    // 一行分の警報情報取得
        //    BilSttnDetailAlarmInfo alramInfoSort = ((BilSttnDetailRowGroup) rowGroupListSort.get(i)).getAlarmInfo();
        //
        //    if (alarmInfo.getNewestGoki() == alramInfoSort.getNewestGoki()) {
        //
        //        if (!resultflg) {
        //
        //            result[0] = i;
        //            result[1] = i;
        //            resultflg = true;
        //        } else {
        //
        //            result[1] = i;
        //        }
        //    }
        //}
        //return result[1];

        // フロアＣＤ一致フラグ
        boolean floorCdFlg = false;
        // 機器品名ＣＤ一致フラグ
        boolean kikiCdFlg = false;
        //　監視装置名称（個別）一致フラグ
        boolean newestSotNm2Flg = false;
        // 号器一致フラグ
        boolean newestGokiFlg = false;

        // ソートに使用する行グループリスト件数分処理繰返し
        int rowGroupListSortCnt = rowGroupListSort.size();
        for (int i = 0; i < rowGroupListSortCnt; i++) {

            // 一行分の警報情報取得
            BilSttnDetailAlarmInfo alarmInfoSort = ((BilSttnDetailRowGroup) rowGroupListSort.get(i)).getAlarmInfo();

            // フロアＣＤ比較
            if (compareFloorCd(alarmInfoSort, alarmInfo)) {
                // フロアＣＤが等価の場合
                floorCdFlg = true;
            } else {
                // フロアＣＤが等価でない場合

                // フロアＣＤ一致フラグ判定
                if (floorCdFlg) {
                    // 前の行のインデックスを返却
                    if (MHH.isDebug()) {
                        MHH.debug("getIndex return:" + (i - 1));
                        MHH.debug("FloorCd(1):" + alarmInfo.getFloorCd());
                        MHH.debug("FloorCd(2):" + alarmInfoSort.getFloorCd());
                    }
                    return i - 1;
                }

                continue;
            }

            // 機器品名ＣＤ比較
            if (compareKikiCd(alarmInfoSort, alarmInfo)) {
                // 機器品名ＣＤが等価の場合
                kikiCdFlg = true;
            } else {
                // 機器品名ＣＤが等価でない場合

                // 機器品名ＣＤ一致フラグ判定
                if (kikiCdFlg) {
                    // 前の行のインデックスを返却
                    if (MHH.isDebug()) {
                        MHH.debug("getIndex return:" + (i - 1));
                        MHH.debug("KikiCd(1):" + alarmInfo.getKikiCd());
                        MHH.debug("KikiCd(2):" + alarmInfoSort.getKikiCd());
                    }
                    return i - 1;
                }

                continue;
            }

            // 監視装置名称（個別）比較
            if (compareNewestSotNm2(alarmInfoSort, alarmInfo)) {
                // 監視装置名称（個別）が等価の場合
                newestSotNm2Flg = true;
            } else {
                // 監視装置名称（個別）が等価でない場合

                // 監視装置名称（個別）一致フラグ判定
                if (newestSotNm2Flg) {
                    // 前の行のインデックスを返却
                    if (MHH.isDebug()) {
                        MHH.debug("getIndex return:" + (i - 1));
                        MHH.debug("NewestSotNm2(1):" + alarmInfo.getNewestSotNm2());
                        MHH.debug("NewestSotNm2(2):" + alarmInfoSort.getNewestSotNm2());
                    }
                    return i - 1;
                }

                continue;
            }

            // 号器比較
            if (compareNewestGoki(alarmInfoSort, alarmInfo)) {
                // 号器が等価の場合
                newestGokiFlg = true;
            } else {
                // 号器が等価でない場合

                // 号器一致フラグ判定
                if (newestGokiFlg) {
                    // 前の行のインデックスを返却
                    if (MHH.isDebug()) {
                        MHH.debug("getIndex return:" + (i - 1));
                        MHH.debug("NewestGoki(1):" + alarmInfo.getNewestGoki());
                        MHH.debug("NewestGoki(2):" + alarmInfoSort.getNewestGoki());
                    }
                    return i - 1;
                }
            }
        }
        // 上記条件にてインデックス取得できない場合
        if (MHH.isDebug()) {
            MHH.debug("getIndex return rowGroupListSortCnt:" + (rowGroupListSortCnt - 1));
        }
        return rowGroupListSortCnt - 1;
        // CWK2-0007SP(CWK2-0129SI3) 修正終了
    }

    /**
     * <p>[概 要] フロアＣＤを比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/3/22 CWK2-0007 SP(CWK2-0129 SI3)修正により追加</p>
     * @param alarmInfo1 比較対象警報情報１
     * @param alarmInfo2 比較対象警報情報２
     * @return true:等価 false:等価でない
     */
    private static boolean compareFloorCd(BilSttnDetailAlarmInfo alarmInfo1
                                            , BilSttnDetailAlarmInfo alarmInfo2) {

        // フロアＣＤが等価の場合
        if (alarmInfo1.getFloorCd() == alarmInfo2.getFloorCd()) {
            return true;
        }
        // 上記以外の場合
        return false;
    }

    /**
     * <p>[概 要] 機器品名ＣＤを比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/3/22 CWK2-0007 SP(CWK2-0129 SI3)修正により追加</p>
     * @param alarmInfo1 比較対象警報情報１
     * @param alarmInfo2 比較対象警報情報２
     * @return true:等価 false:等価でない
     */
    private static boolean compareKikiCd(BilSttnDetailAlarmInfo alarmInfo1
                                            , BilSttnDetailAlarmInfo alarmInfo2) {

        // 機器品名ＣＤが等価の場合
        if (alarmInfo1.getKikiCd() == alarmInfo2.getKikiCd()) {
            return true;
        }
        // 上記以外の場合
        return false;
    }

    /**
     * <p>[概 要] 監視装置名称（個別）を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/3/22 CWK2-0007 SP(CWK2-0129 SI3)修正により追加</p>
     * @param alarmInfo1 比較対象警報情報１
     * @param alarmInfo2 比較対象警報情報２
     * @return true:等価 false:等価でない
     */
    private static boolean compareNewestSotNm2(BilSttnDetailAlarmInfo alarmInfo1
                                            , BilSttnDetailAlarmInfo alarmInfo2) {

        // 監視装置名称（個別）が共にnullの場合（データ上存在し得ないパターンであるが、考慮）
        if (alarmInfo1.getNewestSotNm2() == null && alarmInfo2.getNewestSotNm2() == null) {
            return true;
        }
        // 監視装置名称（個別）が等価の場合
        if (alarmInfo1.getNewestSotNm2() != null && alarmInfo2.getNewestSotNm2() != null
                && alarmInfo1.getNewestSotNm2().equals(alarmInfo2.getNewestSotNm2())) {
            return true;
        }
        // 上記以外の場合
        return false;
    }

    /**
     * <p>[概 要] 号器を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/3/22 CWK2-0007 SP(CWK2-0129 SI3)修正により追加</p>
     * @param alarmInfo1 比較対象警報情報１
     * @param alarmInfo2 比較対象警報情報２
     * @return true:等価 false:等価でない
     */
    private static boolean compareNewestGoki(BilSttnDetailAlarmInfo alarmInfo1
                                            , BilSttnDetailAlarmInfo alarmInfo2) {

        // 号器が等価の場合
        if (alarmInfo1.getNewestGoki() == alarmInfo2.getNewestGoki()) {
            return true;
        }
        // 上記以外の場合
        return false;
    }

}

/*
 * $Log: BilSttnDetailSystemDefaultSorter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */