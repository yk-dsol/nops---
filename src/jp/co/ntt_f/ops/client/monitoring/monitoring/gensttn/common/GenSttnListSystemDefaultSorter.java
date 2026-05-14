package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common;

import java.util.ArrayList;
import java.util.Collections;
//CWK2-0007SP(CWK2-0129SI3) 追加開始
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
//v3_1-43 追加開始
import jp.co.ntt_f.ops.common.constants.MainDuringTrblFlagConstants;
//v3_1-43 追加終了
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.jtable.AbstractGenSttnListRowGroup;

/**
 * <p>[概 要] 発生状況一覧機能で使用する並べ替え処理を提供します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/2/17 CWK2-0089 SI3 対応。
 *            2006/3/22 CWK2-0007 SP(CWK2-0129 SI3) 対応。
 *            2006/3/22 CWK2-0008 SP(CWK2-0130 SI3) 対応。</p>
 * <p>[履 歴] 2007/10/31 v3_1-43 変更
 *            2026/02/20 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武藤 達彦
 * @author 2006/2/17 梶村 健太 CWK2-0089 SI3 対応
 * @author 2006/3/22 梶村 健太 CWK2-0007 SP(CWK2-0129 SI3) 対応
 * @author 2006/3/22 梶村 健太 CWK2-0008 SP(CWK2-0130 SI3) 対応
 * @author 2007/10/31 宮澤 宇寛 v3_1-43 変更
 * @author 2026/02/20 申 晙燮 IV-V1-2-1 変更
 */
public final class GenSttnListSystemDefaultSorter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenSttnListSystemDefaultSorter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    // CWK2-0007SP(CWK2-0129SI3) 追加開始
    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(GenSttnListSystemDefaultSorter.class);
    // CWK2-0007SP(CWK2-0129SI3) 追加終了

    // CWK2-0089 SI3 削除開始
    ///**
    // * 発生状況一覧機能で使用する行グループリストです。
    // */
    //private static List rowGroupList;
    // CWK2-0089 SI3 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private GenSttnListSystemDefaultSorter () {
    }

    /**
     * <p>[概 要] 並べ替え処理を実行します。</p>
     * <p>[詳 細] デフォルトの並べ替え条件の場合に使用されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList 発生状況一覧機能で使用する行グループリスト
     * @return 並べ替え後の発生状況一覧機能で使用する行グループリスト
     */
    public static List sortSystemdefault(List newRowGroupList) {

        // CWK2-0007SP(CWK2-0129SI3) 修正開始
        //// 0件の場合返す
        //if (newRowGroupList.size() < 1) {
        //    return newRowGroupList;
        //}
        //
        //// CWK2-0089 SI3 修正行
        //List rowGroupList = newRowGroupList;
        //
        //// 発生日付の昇順に並べ替え
        //Collections.sort(rowGroupList, new GenSttnListComparator(new String[]{"09", "00", "00"},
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
        //    AbstractGenSttnListAlarmInfo alarmInfo = ((AbstractGenSttnListRowGroup) rowGroupList.get(i)).getAlarmInfo();
        //    // 行の挿入
        //    rowGroupListSort.add(getIndex(rowGroupListSort, alarmInfo) + 1, rowGroupList.get(i));
        //}
        ////return rowGroupListSort;

        // １件以下の場合はソートの必要がないため処理を行なわない
        if (newRowGroupList.size() <= 1) {
            return newRowGroupList;
        }

        // 発生日付の昇順に並べ替え
        Collections.sort(newRowGroupList, new GenSttnListComparator(new String[]{"09", "00", "00"},
                                                             new boolean[]{false, false, false}));
                Map bilMap = new LinkedHashMap();
        
                // 行グループリスト件数分処理繰返し
                int size = newRowGroupList.size();
                for (int i = 0; i < size; i++) {
        
                    // 行グループリストから行グループ取得
                    AbstractGenSttnListRowGroup rowGroup = (AbstractGenSttnListRowGroup) newRowGroupList.get(i);
                    // 行グループに関連する警報情報取得
                    AbstractGenSttnListAlarmInfo alarmInfo = rowGroup.getAlarmInfo();
        
                    // ビルID
                    String billId = alarmInfo.getBillId();
                    // フロアCD
                    int floorCd = alarmInfo.getFloorCd();
                    // 機器品名CD
                    long kikiCd = alarmInfo.getKikiCd();
                    // 監視装置名称（個別）
                    String sotiNm = alarmInfo.getNewestSotNm2();
                    // 号器
                    int goki = alarmInfo.getNewestGoki();
        
                    Map floorMap = (Map) bilMap.get(billId);
                    if (floorMap == null) {
        
                        floorMap = new LinkedHashMap();
                        bilMap.put(billId, floorMap);
                    }
        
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
        
                for (Iterator bilIt = bilMap.values().iterator(); bilIt.hasNext();) {
                    Map floorMap = (Map) bilIt.next();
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
                }
        
                bilMap.clear();
                bilMap = null;
        return result;
        // CWK2-0007SP(CWK2-0129SI3) 修正終了

    }

    /**
     * <p>[概 要] 警報情報リストに対して並べ替え処理を実行します。</p>
     * <p>[詳 細] デフォルトの並べ替え条件の場合に使用されます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/3/22 CWK2-0008 SP(CWK2-0130 SI3)修正により削除</p>
     * @param newAlarmInfoList 発生状況一覧機能で使用する警報情報リスト
     * @return 並べ替え後の発生状況一覧機能で使用する警報情報リスト
     */
    //public static List sortSystemdefaultAlarmInfoList(List newAlarmInfoList) {
    //
    //    // 0件の場合返す
    //    if (newAlarmInfoList.size() < 1) {
    //        return newAlarmInfoList;
    //    }
    //
    //    List alarmInfoList = newAlarmInfoList;
    //
    //    // 発生日付の昇順に並べ替え
    //    Collections.sort(newAlarmInfoList, new GenSttnListComparator(new String[]{"09", "00", "00"},
    //                                                         new boolean[]{true, true, true}));
    //
    //    // sort後の警報情報リスト
    //    List alarmInfoListSort = new ArrayList();
    //    // 1件目を入れます
    //    alarmInfoListSort.add(alarmInfoList.get(0));
    //    // alarmInfoListのサイズ取得
    //    int alarmInfoListSize = alarmInfoList.size();
    //    // システムデフォルトソート
    //    for (int i = 1; i < alarmInfoListSize; i++) {
    //
    //        // 1行分の取り出し
    //        AbstractGenSttnListAlarmInfo alarmInfo = (AbstractGenSttnListAlarmInfo) alarmInfoList.get(i);
    //        // 警報情報の挿入
    //        alarmInfoListSort.add(getIndexAlarmInfoList(alarmInfoListSort, alarmInfo) + 1, alarmInfoList.get(i));
    //    }
    //    return alarmInfoListSort;
    //}

    /**
     * <p>[概 要] 行グループリストに挿入するインデックスを返します。</p>
     * <p>[詳 細] 条件はシステムデフォルトソートをもとにして返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroupListSort ソートに使用する行グループリスト
     * @param alarmInfo 挿入する警報情報
     * @return 挿入するインデックス
     */
    public static int getIndex(List rowGroupListSort, AbstractGenSttnListAlarmInfo alarmInfo) {

    	// CWK2-0007SP(CWK2-0129SI3) 修正開始
        //int[] result = {-1, -1};
        //boolean resultflg = false;
        //
        //// ビルＩＤ
        //// rowGroupListSortのサイズ取得
        //int rowGroupListSortSize = rowGroupListSort.size();
        //for (int i = 0; i < rowGroupListSortSize; i++) {
        //
        //    // 一行分の警報情報取得
        //    AbstractGenSttnListAlarmInfo alramInfoSort
        //        = ((AbstractGenSttnListRowGroup) rowGroupListSort.get(i)).getAlarmInfo();
        //
        //    if (alarmInfo.getBillId().equals(alramInfoSort.getBillId())) {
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
        //// フロアＣＤ
        //for (int i = result[0]; i <= resultvalue; i++) {
        //
        //    // 一行分の警報情報取得
        //    AbstractGenSttnListAlarmInfo alramInfoSort
        //            = ((AbstractGenSttnListRowGroup) rowGroupListSort.get(i)).getAlarmInfo();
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
        //if (result[0] == result[1] || !resultflg) {
        //
        //    return result[1];
        //}
        //
        //resultvalue = result[1];
        //resultflg = false;
        //// 機器品名ＣＤ
        //for (int i = result[0]; i <= resultvalue; i++) {
        //
        //    // 一行分の警報情報取得
        //    AbstractGenSttnListAlarmInfo alramInfoSort
        //            = ((AbstractGenSttnListRowGroup) rowGroupListSort.get(i)).getAlarmInfo();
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
        //    AbstractGenSttnListAlarmInfo alramInfoSort
        //            = ((AbstractGenSttnListRowGroup) rowGroupListSort.get(i)).getAlarmInfo();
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
        //    AbstractGenSttnListAlarmInfo alramInfoSort
        //            = ((AbstractGenSttnListRowGroup) rowGroupListSort.get(i)).getAlarmInfo();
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

        // ビルＩＤ一致フラグ
        boolean billIdFlg = false;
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
            AbstractGenSttnListAlarmInfo alarmInfoSort
                    = ((AbstractGenSttnListRowGroup) rowGroupListSort.get(i)).getAlarmInfo();

            // ビルＩＤ比較
            if (compareBillId(alarmInfoSort, alarmInfo)) {
                // ビルＩＤが等価の場合
                billIdFlg = true;
            } else {
                // ビルＩＤが等価でない場合

                // ビルＩＤ一致フラグ判定
                if (billIdFlg) {
                    // 前の行のインデックスを返却
                    if (MHH.isDebug()) {
                        MHH.debug("getIndex return:" + (i - 1));
                        MHH.debug("BillId(1):" + alarmInfo.getBillId());
                        MHH.debug("BillId(2):" + alarmInfoSort.getBillId());
                    }
                    return i - 1;
                }

                continue;
            }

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
    * <p>[概 要] Ｂ系警報発生状況一覧の行グループリストに挿入するインデックスを返します。</p>
    * <p>[詳 細] 条件はシステムデフォルトソートをもとにして返します。</p>
    * <p>[備 考] 手動並び替え、OPCデフォルトソートされたことがない場合かつ、
    *            ダブルバッファリングしない場合に利用します。</p>
    * <p>[履 歴] v3_1-43 追加</p>
    * @param rowGroupListSort ソートに使用する行グループリスト
    * @param alarmInfo 挿入する警報情報
    * @return 挿入するインデックス
    */
   public static int getIndexBkupSyssortNoDbBuf(List rowGroupListSort, AbstractGenSttnListAlarmInfo alarmInfo) {


        int rowGroupListSortCount = rowGroupListSort.size();

        //Ｍ系異常中フラグが２の場合に格納するリスト
        List  bkuprowgroup = new ArrayList();
        //Ｍ系異常中フラグが０の場合に格納するリスト
        List  normalrowgroup = new ArrayList();

        for (int i = 0; i < rowGroupListSortCount; i++) {

            AbstractGenSttnListRowGroup rowgroup = (AbstractGenSttnListRowGroup) rowGroupListSort.get(i);

            //Ｍ系異常中フラグが２：Ｂ系監視中の場合
            if (rowgroup.getAlarmInfo().getNewestMTroublecFlg()
                    == MainDuringTrblFlagConstants.BKUP_MONITORING) {

                //Ｍ系異常中フラグが２:Ｂ系監視中の行を追加する
                bkuprowgroup.add(rowgroup);

           //Ｍ系異常中フラグが０:通常の場合
            } else {

                //Ｍ系異常中フラグが０:通常の行を追加する
                normalrowgroup.add(rowgroup);
            }
        }

        //Ｍ系異常中フラグが２:Ｂ系監視中の行グループの取得インデックス
        int bkupIndex = 0;
        //Ｍ系異常中フラグが０:通常の行グループの取得インデックス
        int normalIndex = 0;
        //返却するインデックス
        int rowGroupListSortCnt = 0;

        //Ｍ系異常中フラグが２:Ｂ系監視中の行グループが存在する場合
        if (alarmInfo.getNewestMTroublecFlg() == MainDuringTrblFlagConstants.BKUP_MONITORING) {
            if (bkuprowgroup.isEmpty()) {
                rowGroupListSortCnt = -1;
            } else {
                //Ｍ系異常中フラグが２:Ｂ系監視中の行グループで挿入するインデックスを決定します
                rowGroupListSortCnt = GenSttnListSystemDefaultSorter.getIndex(bkuprowgroup, alarmInfo);
            }
        } else {
            //Ｍ系異常中フラグが０:通常の行グループが存在する場合
            if (normalrowgroup.isEmpty()) {
                rowGroupListSortCnt = bkuprowgroup.size() - 1;
            } else {
                //Ｍ系異常中フラグが０:通常の行グループで挿入するインデックスを決定します
                normalIndex = GenSttnListSystemDefaultSorter.getIndex(normalrowgroup, alarmInfo);
                //決定したインデックス＋Ｍ系異常中フラグが２の行グループの件数
                rowGroupListSortCnt = normalIndex + bkuprowgroup.size();
            }
        }
        return rowGroupListSortCnt;
    }
    /**
     * <p>[概 要] Ｍ系異常中フラグを比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_1-43 追加</p>
     * @param alarmInfo1 比較対象警報情報１
     * @param alarmInfo2 比較対象警報情報２
     * @return true:等価 false:等価でない
     */
    private static boolean compareNewestMTrblFlg(AbstractGenSttnListAlarmInfo alarmInfo1
                                            , AbstractGenSttnListAlarmInfo alarmInfo2) {

        // Ｍ系異常中フラグが等価の場合
        if (alarmInfo1.getNewestMTroublecFlg() == alarmInfo2.getNewestMTroublecFlg()) {
            return true;
        }
        // 上記以外の場合
        return false;
    }

    /**
     * <p>[概 要] ビルＩＤを比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/3/22 CWK2-0007 SP(CWK2-0129 SI3)修正により追加</p>
     * @param alarmInfo1 比較対象警報情報１
     * @param alarmInfo2 比較対象警報情報２
     * @return true:等価 false:等価でない
     */
    private static boolean compareBillId(AbstractGenSttnListAlarmInfo alarmInfo1
                                            , AbstractGenSttnListAlarmInfo alarmInfo2) {

        // ビルＩＤが共にnullの場合（データ上存在し得ないパターンであるが、考慮）
        if (alarmInfo1.getBillId() == null && alarmInfo2.getBillId() == null) {
            return true;
        }
        // ビルＩＤが等価の場合
        if (alarmInfo1.getBillId() != null && alarmInfo2.getBillId() != null
                && alarmInfo1.getBillId().equals(alarmInfo2.getBillId())) {
            return true;
        }
        // 上記以外の場合
        return false;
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
    private static boolean compareFloorCd(AbstractGenSttnListAlarmInfo alarmInfo1
                                            , AbstractGenSttnListAlarmInfo alarmInfo2) {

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
    private static boolean compareKikiCd(AbstractGenSttnListAlarmInfo alarmInfo1
                                            , AbstractGenSttnListAlarmInfo alarmInfo2) {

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
    private static boolean compareNewestSotNm2(AbstractGenSttnListAlarmInfo alarmInfo1
                                            , AbstractGenSttnListAlarmInfo alarmInfo2) {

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
    private static boolean compareNewestGoki(AbstractGenSttnListAlarmInfo alarmInfo1
                                            , AbstractGenSttnListAlarmInfo alarmInfo2) {

        // 号器が等価の場合
        if (alarmInfo1.getNewestGoki() == alarmInfo2.getNewestGoki()) {
            return true;
        }
        // 上記以外の場合
        return false;
    }

    /**
     * <p>[概 要] 警報情報リストに挿入するインデックスを返します。</p>
     * <p>[詳 細] 条件はシステムデフォルトソートをもとにして返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/3/22 CWK2-0008 SP(CWK2-0130 SI3)修正により削除</p>
     * @param alarmInfoListSort ソートに使用する警報情報リスト
     * @param alarmInfo 挿入する警報情報
     * @return 挿入するインデックス
     */
    //public static int getIndexAlarmInfoList(List alarmInfoListSort, AbstractGenSttnListAlarmInfo alarmInfo) {
    //
    //    int[] result = {-1, -1};
    //    boolean resultflg = false;
    //
    //    // ビルＩＤ
    //    // alarmInfoListSortのサイズ取得
    //    int alarmInfoListSortSize = alarmInfoListSort.size();
    //    for (int i = 0; i < alarmInfoListSortSize; i++) {
    //
    //        // 一行分の警報情報取得
    //        AbstractGenSttnListAlarmInfo alramInfoSort
    //            = (AbstractGenSttnListAlarmInfo) alarmInfoListSort.get(i);
    //
    //        if (alarmInfo.getBillId().equals(alramInfoSort.getBillId())) {
    //
    //            if (!resultflg) {
    //
    //                result[0] = i;
    //                result[1] = i;
    //                resultflg = true;
    //            } else {
    //
    //                result[1] = i;
    //            }
    //        }
    //    }
    //    if (!resultflg) {
    //
    //        return alarmInfoListSort.size() - 1;
    //    }
    //    if (result[0] == result[1]) {
    //
    //        return result[1];
    //    }
    //
    //    int resultvalue = result[1];
    //    resultflg = false;
    //    // フロアＣＤ
    //    for (int i = result[0]; i <= resultvalue; i++) {
    //
    //        // 一行分の警報情報取得
    //        AbstractGenSttnListAlarmInfo alramInfoSort
    //                = (AbstractGenSttnListAlarmInfo) alarmInfoListSort.get(i);
    //
    //        if (alarmInfo.getFloorCd() == alramInfoSort.getFloorCd()) {
    //
    //            if (!resultflg) {
    //
    //                result[0] = i;
    //                result[1] = i;
    //                resultflg = true;
    //            } else {
    //
    //                result[1] = i;
    //            }
    //        }
    //    }
    //    if (result[0] == result[1] || !resultflg) {
    //
    //        return result[1];
    //    }
    //
    //    resultvalue = result[1];
    //    resultflg = false;
    //    // 機器品名ＣＤ
    //    for (int i = result[0]; i <= resultvalue; i++) {
    //
    //        // 一行分の警報情報取得
    //        AbstractGenSttnListAlarmInfo alramInfoSort
    //                = (AbstractGenSttnListAlarmInfo) alarmInfoListSort.get(i);
    //
    //        if (alarmInfo.getKikiCd() == alramInfoSort.getKikiCd()) {
    //
    //            if (!resultflg) {
    //
    //                result[0] = i;
    //                result[1] = i;
    //                resultflg = true;
    //            } else {
    //
    //                result[1] = i;
    //            }
    //        }
    //    }
    //    if (result[0] == result[1] || !resultflg) {
    //
    //        return result[1];
    //    }
    //
    //    resultvalue = result[1];
    //    resultflg = false;
    //    // 監視装置名称（個別）
    //    for (int i = result[0]; i <= resultvalue; i++) {
    //
    //        // 一行分の警報情報取得
    //        AbstractGenSttnListAlarmInfo alramInfoSort
    //                = (AbstractGenSttnListAlarmInfo) alarmInfoListSort.get(i);
    //
    //        // 比較元、または比較先の監視装置名称（個別）がnullの場合
    //        // 共にnullの場合は次の処理を行なう必要がある。
    //        if ((alarmInfo.getNewestSotNm2() == null || alramInfoSort.getNewestSotNm2() == null)
    //                && !(alarmInfo.getNewestSotNm2() == null && alramInfoSort.getNewestSotNm2() == null)) {
    //
    //            continue;
    //        }
    //
    //        if ((alarmInfo.getNewestSotNm2() == null && alramInfoSort.getNewestSotNm2() == null)
    //                || (alarmInfo.getNewestSotNm2().equals(alramInfoSort.getNewestSotNm2()))) {
    //
    //            if (!resultflg) {
    //
    //                result[0] = i;
    //                result[1] = i;
    //                resultflg = true;
    //            } else {
    //
    //                result[1] = i;
    //            }
    //        }
    //    }
    //    if (result[0] == result[1] || !resultflg) {
    //
    //        return result[1];
    //    }
    //
    //    resultvalue = result[1];
    //    resultflg = false;
    //    // 号器
    //    for (int i = result[0]; i <= resultvalue; i++) {
    //
    //        // 一行分の警報情報取得
    //        AbstractGenSttnListAlarmInfo alramInfoSort
    //                = (AbstractGenSttnListAlarmInfo) alarmInfoListSort.get(i);
    //
    //        if (alarmInfo.getNewestGoki() == alramInfoSort.getNewestGoki()) {
    //
    //            if (!resultflg) {
    //
    //                result[0] = i;
    //                result[1] = i;
    //                resultflg = true;
    //            } else {
    //
    //                result[1] = i;
    //            }
    //        }
    //    }
    //    return result[1];
    //}

    /**
     * <p>[概 要] B系警報一覧の並べ替え処理を実行します。</p>
     * <p>[詳 細] デフォルトの並べ替え条件の場合に使用されます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_1-43 追加</p>
     * @param newRowGroupList 発生状況一覧機能で使用する行グループリスト
     * @return 並べ替え後の発生状況一覧機能で使用する行グループリスト
     */
    public static List sortSystemBkupAlarm(List newRowGroupList) {

        // １件以下の場合はソートの必要がないため処理を行なわない
        if (newRowGroupList.size() <= 1) {
            return newRowGroupList;
        }
        int rowGroupListCount = newRowGroupList.size();

        //Ｍ系異常中フラグが２の場合に格納するリスト
        List  bkuprowgroup = new ArrayList();
        //Ｍ系異常中フラグが０の場合に格納するリスト
        List  normalrowgroup = new ArrayList();

        for (int i = 0; i < rowGroupListCount; i++) {

            AbstractGenSttnListRowGroup rowgroup = (AbstractGenSttnListRowGroup) newRowGroupList.get(i);

            //Ｍ系異常中フラグが２：Ｂ系監視中の場合
            if (rowgroup.getAlarmInfo().getNewestMTroublecFlg()
                   == MainDuringTrblFlagConstants.BKUP_MONITORING) {

                //Ｍ系異常中フラグが２:Ｂ系監視中の行を追加する
                bkuprowgroup.add(rowgroup);

            //Ｍ系異常中フラグが０:通常の場合
            } else {

                //Ｍ系異常中フラグが０:通常の行を追加する
                normalrowgroup.add(rowgroup);
            }
        }
        //ソート結果格納リスト
        List result  = new ArrayList();

        //Ｍ系異常中フラグが２:Ｂ系監視中の行グループが存在する場合
        if (!bkuprowgroup.isEmpty()) {
            //Ｍ系異常中フラグが２:Ｂ系監視中の行グループをシステムデフォルトソートします
            bkuprowgroup = GenSttnListSystemDefaultSorter.sortSystemdefault(bkuprowgroup);
            result.addAll(bkuprowgroup);
        }

        //Ｍ系異常中フラグが０:通常の行グループが存在する場合
        if (!normalrowgroup.isEmpty()) {
            //Ｍ系異常中フラグが０:通常の行グループをシステムデフォルトソートします
            normalrowgroup = GenSttnListSystemDefaultSorter.sortSystemdefault(normalrowgroup);
            result.addAll(normalrowgroup);
        }

        return result;
    }

    /**
     * <p>[概 要] ビルのグループが挿入される位置を決定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 手動並び替え、OPCデフォルトソートされたことがない場合かつ、
     *            ダブルバッファリングしない場合に利用します。</p>
     * <p>[履 歴] v3_1-43 追加</p>
     * @param otherBillRowGroupList 同一ではないビルグループを格納したリスト
     * @param addRowGroupList ソート済みの追加行グループリスト
     * @return  挿入位置
     */
     public static int getInsertIndex(List otherBillRowGroupList, List addRowGroupList) {

        String bufBillId = "bufBillId";

        if (otherBillRowGroupList.isEmpty() || addRowGroupList.isEmpty()) {
            return 0;
        }

        //追加行の警報情報を取り出す
        AbstractGenSttnListRowGroup addrowGroup = (AbstractGenSttnListRowGroup)addRowGroupList.get(0);
        AbstractGenSttnListAlarmInfo alarmInfo = addrowGroup.getAlarmInfo();

        for (int i = 0; i < otherBillRowGroupList.size(); i++) {

            //行グループを1行取得
            AbstractGenSttnListRowGroup rowGroup = (AbstractGenSttnListRowGroup)otherBillRowGroupList.get(i);

            //前の行のビルＩＤと異なるビルＩＤの場合かつ、追加行グループの発生日時＜行グループの発生日時の場合
            //ビルグループの中で先頭のものと比較するため「前の行のビルＩＤと異なるビルＩＤ」を条件としている。
            if (!rowGroup.getAlarmInfo().getBillId().equals(bufBillId)
                && alarmInfo.getAlarmGenDt().compareTo(rowGroup.getAlarmInfo().getAlarmGenDt()) == -1) {

                //ソート済みの追加行グループリストを全て追加
                return i;

            }
            //ビルIDをコピーする
            bufBillId = rowGroup.getAlarmInfo().getBillId();
        }
        //最後尾へ追加
        return otherBillRowGroupList.size();
    }
}

/*
 * $Log: GenSttnListSystemDefaultSorter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */