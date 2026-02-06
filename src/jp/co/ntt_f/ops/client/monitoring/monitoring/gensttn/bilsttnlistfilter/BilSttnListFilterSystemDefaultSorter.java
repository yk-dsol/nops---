package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttnlistfilter;

import java.util.Collections;
import java.util.List;

/**
 * <p>[概 要] ビル状況一覧フィルタ機能で使用する並べ替え処理を提供します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/2/17 CWK2-0089 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 * @author 2006/2/17 梶村 健太 CWK2-0089 SI3 対応
 */
final class BilSttnListFilterSystemDefaultSorter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnListFilterSystemDefaultSorter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    // CWK2-0089 SI3 削除開始
    ///**
    // * ビル状況一覧フィルタ機能で使用する行グループリストです。
    // */
    //private static List rowGroupList;
    // CWK2-0089 SI3 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private BilSttnListFilterSystemDefaultSorter() {
    }

    /**
     * <p>[概 要] 並べ替え処理を実行します。</p>
     * <p>[詳 細] デフォルトの並べ替え条件の場合に使用されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList ビル状況一覧フィルタ機能で使用する行グループリスト
     * @return 並べ替え後のビル状況一覧フィルタ機能で使用する行グループリスト
     */
    public static List sortSystemdefault(List newRowGroupList) {

        // 0件の場合返す
        if (newRowGroupList.isEmpty()) {

         return newRowGroupList;
        }

        // CWK2-0089 SI3 修正行
        List rowGroupList = newRowGroupList;

        // 警報発生日時の昇順に並べ替え
        Collections.sort(rowGroupList, new BilSttnListFilterComparator(new String[]{"28", "28", "28"},
                                                                      new boolean[]{true, true, true}));

        return rowGroupList;
    }

}

/*
 * $Log: BilSttnListFilterSystemDefaultSorter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */