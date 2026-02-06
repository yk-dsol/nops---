package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonAlarmTermKindInfo;

/**
 * <p>[概 要] 停電監視機能で使用する並べ替え条件を保持するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>[履 歴] 2007/03/24 CW22-0223 SI 修正。
 *            2007/09/18 v3_1-99 変更</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 * @author 2007/03/24 浅野 智博 CW22-0223 SI バグ修正
 * @author 2007/09/18 方 頴慧 v3_1-99 変更
 */
final class PowerfailMonitorSortCondition {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorSortCondition.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 並べ替え条件画面への引渡し情報です。
     */
    private static final String[] LIST_ITEM_VALUE = {
            "初回発生日時",
            "ビルランク",
            "エリア",
            "県域",
            "サービスセンタ",
            "ビル",
            //v3_1-99 変更行
            //"蓄電池放電残時間",
            "蓄電池最短保持時間",
            "業拡設備有無",
            "累積経過時間",
            "エンジン故障有無",
            "エンジン運転可能時間",
            "警報日時",
    };

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static PowerfailMonitorSortCondition thisInstance
        = new PowerfailMonitorSortCondition();

    /**
     * 並べ替え条件を保持する Map です。
     */
    private Map sortCondMap = null;

    /**
     * 並べ替え条件設定画面に表示させる名称です。
     */
    private List sortOrderList = null;

    /**
     * 優先されるキーのコードです。
     */
    private int[] priorityCode = null;

    /**
     * 優先されるキーの昇順・降順条件です。
     */
    private boolean[] priorityOrder = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private PowerfailMonitorSortCondition() {

        // ソート条件の並べ替えキーと並べ替え順序を保持する Map を生成する
        createSortCondMap();
        // デフォルトの並べ替え条件を生成する
        createDefaultSortOrder();
        // デフォルトの並べ替えキーと並べ替え順序を設定する
        setDefaultSortCondition();
    }

    /**
     * <p>[概 要] このクラスの唯一のインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return thisInstance
     */
    static PowerfailMonitorSortCondition getInstance() {
        return thisInstance;
    }

    /**
     * <p>[概 要] 並べ替え条件を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並べ替え条件
     */
    List getSortOrder() {

        // お客様端末以外は並べ替え項目が増減することはない
        if (!ClientCommonInfo.getInstance().isCustomerUser()) {
            return sortOrderList;
        }

        CommonAlarmTermKindInfo comAlarmTermKindInfo =
            CommonAlarmTermKindInfo.getInstance();

        // 蓄電池放電設定有無
        if (comAlarmTermKindInfo.isBatteryDischargeFlg()) {
            // 蓄電池放電設定有りの場合

            // 並べ替え条件に蓄電池放電残時間が設定されていない場合
            if (!sortOrderList.contains(LIST_ITEM_VALUE[6])) {
                // 並べ替え条件の後ろに蓄電池放電残時間を追加する
                sortOrderList.add(LIST_ITEM_VALUE[6]);
            }
        } else {
            // 蓄電池放電設定無しの場合

            // 並べ替え条件に蓄電池放電残時間が設定されている場合
            if (sortOrderList.contains(LIST_ITEM_VALUE[6])) {
                // 並べ替え条件から蓄電池放電残時間を削除する
                sortOrderList.remove(LIST_ITEM_VALUE[6]);
            }
        }

        // エンジン運転・故障設定有無
        if (comAlarmTermKindInfo.isEngineOperationFlg()
                || comAlarmTermKindInfo.isEngineTroubleFlg()) {
            // エンジン設定有りまたはエンジン故障設定有りの場合

            // エンジン故障有無が設定されていない場合
            if (!sortOrderList.contains(LIST_ITEM_VALUE[9])) {
                // 並べ替え条件の後ろにエンジン故障有無を追加する
                sortOrderList.add(LIST_ITEM_VALUE[9]);
            }
            // エンジン運転可能時間が設定されていない場合
            if (!sortOrderList.contains(LIST_ITEM_VALUE[10])) {
                // 並べ替え条件の後ろにエンジン運転可能時間を追加する
                sortOrderList.add(LIST_ITEM_VALUE[10]);
            }
        } else {
            // エンジン設定無し、かつエンジン故障設定無しの場合

            // エンジン故障有無が設定されている場合
            if (sortOrderList.contains(LIST_ITEM_VALUE[9])) {
                // 並べ替え条件からエンジン故障有無を削除する
                sortOrderList.remove(LIST_ITEM_VALUE[9]);
            }

            // エンジン運転可能時間が設定されている場合
            if (sortOrderList.contains(LIST_ITEM_VALUE[10])) {
                // 並べ替え条件からエンジン運転可能時間を削除する
                sortOrderList.remove(LIST_ITEM_VALUE[10]);
            }
        }

        return sortOrderList;
    }

    /**
     * <p>[概 要] 並べ替え条件を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSortOrderList 並べ替え条件
     */
    void setSortOrder(List newSortOrderList) {
        sortOrderList = newSortOrderList;

        // CW22-0223SI 追加開始
        // 並べ替え条件を再設定
        sortOrderList = getSortOrder();
        // CW22-0223SI 追加終了

        setSortCondition(sortOrderList);
    }

    /**
     * <p>[概 要] 並べ替えキーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並べ替えキー
     */
    synchronized int[] getPriorityCode() {
        return priorityCode;
    }

    /**
     * <p>[概 要] 並べ替え順序を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並べ替え順序
     */
    synchronized boolean[] getPriorityOrder() {
        return priorityOrder;
    }

    /**
     * <p>[概 要] デフォルトの並べ替えキーと並べ替え順序を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setDefaultSortCondition() {

        // 並べ替えキーと並べ替え順序を設定する
        setSortCondition(sortOrderList);
    }

    /**
     * <p>[概 要] 並べ替え順序を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createSortCondMap() {

        sortCondMap = new HashMap();

        // 初回発生日時
        sortCondMap.put(LIST_ITEM_VALUE[0],  new SortConditionItem(1,  true));
        // ビルランク
        sortCondMap.put(LIST_ITEM_VALUE[1],  new SortConditionItem(2,  true));
        // エリア
        sortCondMap.put(LIST_ITEM_VALUE[2],  new SortConditionItem(3,  true));
        // 県域
        sortCondMap.put(LIST_ITEM_VALUE[3],  new SortConditionItem(4,  true));
        // サービスセンタ
        sortCondMap.put(LIST_ITEM_VALUE[4],  new SortConditionItem(5,  true));
        // ビル
        sortCondMap.put(LIST_ITEM_VALUE[5],  new SortConditionItem(6,  true));
        // 蓄電池放電残時間
        sortCondMap.put(LIST_ITEM_VALUE[6],  new SortConditionItem(7,  true));
        // 業拡設備有無
        sortCondMap.put(LIST_ITEM_VALUE[7],  new SortConditionItem(8,  false));
        // 累積経過時間
        sortCondMap.put(LIST_ITEM_VALUE[8],  new SortConditionItem(9,  false));
        // エンジン故障有無
        sortCondMap.put(LIST_ITEM_VALUE[9],  new SortConditionItem(10, false));
        // エンジン運転可能時間
        sortCondMap.put(LIST_ITEM_VALUE[10], new SortConditionItem(11, true));
        // 警報日時
        sortCondMap.put(LIST_ITEM_VALUE[11], new SortConditionItem(12, true));
    }

    /**
     * <p>[概 要] デフォルトの並べ替え条件を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createDefaultSortOrder() {

        sortOrderList = new ArrayList();

        if (ClientCommonInfo.getInstance().isCustomerUser()) {
            // お客様端末の場合

            CommonAlarmTermKindInfo comAlarmKindInfo =
                CommonAlarmTermKindInfo.getInstance();
            // 初回発生日時は表示しない
            // ビルランク
            sortOrderList.add(LIST_ITEM_VALUE[1]);
            // エリア
            sortOrderList.add(LIST_ITEM_VALUE[2]);
            // 県域
            sortOrderList.add(LIST_ITEM_VALUE[3]);
            // サービスセンタ
            sortOrderList.add(LIST_ITEM_VALUE[4]);
            // ビル
            sortOrderList.add(LIST_ITEM_VALUE[5]);
            // 蓄電池放電残時間
            if (comAlarmKindInfo.isBatteryDischargeFlg()) {
                sortOrderList.add(LIST_ITEM_VALUE[6]);
            }
            // 業拡設備有無、累積経過時間は表示しない
            // エンジン故障有無
            // エンジン運転可能時間
            if (comAlarmKindInfo.isEngineOperationFlg()
                    || comAlarmKindInfo.isEngineTroubleFlg()) {
                sortOrderList.add(LIST_ITEM_VALUE[9]);
                sortOrderList.add(LIST_ITEM_VALUE[10]);
            }
            // 警報日時
            sortOrderList.add(LIST_ITEM_VALUE[11]);

        } else {
            // お客様端末以外では、LIST_ITEM_VALUE の内容を全て設定
            sortOrderList.addAll(Arrays.asList(LIST_ITEM_VALUE));
        }
    }

    /**
     * <p>[概 要] 並べ替え条件の並べ替えキーと並べ替え順序を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSortOrderList 優先度リスト
     */
    private void setSortCondition(List newSortOrderList) {

        int size = newSortOrderList.size();
        int[] code = new int[size];
        boolean[] order = new boolean[size];

        for (int i = 0; i < size; i++) {

            String key = (String) newSortOrderList.get(i);
            SortConditionItem item = (SortConditionItem) sortCondMap.get(key);
            code[i] = item.getSortKey();
            order[i] = item.isSortOrder();
        }
        // 同期をとるため synchronized ブロックで囲う
        synchronized (this) {
            priorityCode = code;
            priorityOrder = order;
        }
    }

    /**
     * <p>[概 要] 並べ替えキーと並べ替え順序を保持するクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 2007/01/16 原口 雅則 初版
     */
    private final class SortConditionItem {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: PowerfailMonitorSortCondition.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * 並べ替えキーです。
         */
        private final int sortKey;

        /**
         * 並べ替え順序です。
         */
        private final boolean sortOrder;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKey 並べ替えキー
         * @param newOrder 昇順なら true, 降順なら false
         */
        SortConditionItem(int newKey, boolean newOrder) {

            this.sortKey = newKey;
            this.sortOrder = newOrder;
        }

        /**
         * <p>[概 要] 並べ替えキーを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 並べ替えキー
         */
        int getSortKey() {
            return sortKey;
        }

        /**
         * <p>[概 要] 並べ替え順序を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 昇順なら true, 降順なら false
         */
        boolean isSortOrder() {
            return sortOrder;
        }

        /**
         * <p>[概 要] オブジェクトの文字列表現を返します。</p>
         * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
         *            書式編集した文字列を返します。</p>
         * <p>[備 考] 特にありません。</p>
         * @return このオブジェクトの文字列表現
         */
        public String toString() {

            StringBuffer sb = new StringBuffer();

            // 並べ替えキー
            sb.append("sortKey = ");
            sb.append(sortKey);
            // 並べ替え順序
            sb.append(", sortOrder = ");
            sb.append(sortOrder);

            return sb.toString();
        }
    }
}

/*
 * $Log: PowerfailMonitorSortCondition.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
