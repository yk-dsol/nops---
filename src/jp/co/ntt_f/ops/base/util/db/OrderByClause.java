package jp.co.ntt_f.ops.base.util.db;
import java.util.ArrayList;

/**
 * <p>[概 要] ORDER BY 節格納クラスです。</p>
 * <p>[詳 細] 項目名、ソート順のリストを保持しています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] CWK2-0152SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/05/12 重井 真 CWK2-0152SP バグ対応
 */
public final class OrderByClause {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OrderByClause.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 項目名リスト格納変数です。
     */
    private ArrayList columnList = new ArrayList();

    /**
     * ソート順リスト格納変数です。
     */
    private ArrayList sortList = new ArrayList();

    /**
     * <p>[概 要] 項目名リストを取得します</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 項目名リスト
     */
    public ArrayList getColumnList() {
        return this.columnList;
    }

    /**
     * <p>[概 要] ソート順リストを取得します</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ソート順リスト
     */
    public ArrayList getSortList() {
        return this.sortList;
    }

    /**
     * <p>[概 要] 格納情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void clear() {
        this.columnList.clear();
        this.sortList.clear();
    }

    /**
     * <p>[概 要] 項目名を指定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドの呼び出し後に asc、または desc メソッドを明示的に
     *            呼び出さなかった場合、指定された項目のソート順は昇順となります。</p>
     * @param columnName 項目名
     * @return このオブジェクトのインスタンス
     */
    //CWK2-0152SP 修正開始
    //public Sort column(String columnName) {
    //    return new Sort(columnName, this.columnList, this.sortList);
    public OrderByClause column(String columnName) {
        this.columnList.add(columnName);
        this.sortList.add(" ASC");
        return this;
    //CWK2-0152SP 修正終了
    }

    /**
     * <p>[概 要] ソート順を昇順に設定します。</p>
     * <p>[詳 細] 最後の column メソッド呼び出しで指定した項目名に
     *            対応するソート順を昇順に設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0152SP 対応により追加。</p>
     * @throws IllegalStateException column メソッドをまだ一度も呼び出していない状態で
     *         このメソッドを呼び出した場合
     */
    public void asc() {

        if (columnList.isEmpty()) {
            throw new IllegalStateException("this#column has not been called once");
        }

        this.sortList.set(this.columnList.size() - 1, " ASC");

    }

    /**
     * <p>[概 要] ソート順を降順に設定します。</p>
     * <p>[詳 細] 最後の column メソッド呼び出しで指定した項目名に
     *            対応するソート順を降順に設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0152SP 対応により追加。</p>
     * @throws IllegalStateException column メソッドをまだ一度も呼び出していない状態で
     *         このメソッドを呼び出した場合
     */
    public void desc() {

        if (columnList.isEmpty()) {
            throw new IllegalStateException("this#column has not been called once");
        }

        this.sortList.set(this.columnList.size() - 1, " DESC");

    }

    /**
     * <p>[概 要] ORDER BY 節作成補助クラスです。</p>
     * <p>[詳 細] 項目名、ソート順のリストに値を格納します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2</p>
     * <p>[履 歴] CWK2-0152SP 対応により削除。</p>
     * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
     * @author 広瀬 直之
     * @author 2006/05/12 重井 真 CWK2-0152SP バグ対応
     */
//    public class Sort {
//
//        /**
//         * 項目名リスト格納変数です。
//         */
//        private ArrayList columnList;
//
//        /**
//         * ソート順リスト格納変数です。
//         */
//        private ArrayList sortList;
//
//        /**
//         * 一時的な項目名変数です。
//         */
//        private String columnName = "";
//
//        /**
//         * <p>[概 要] コンストラクタです。</p>
//         * <p>[詳 細] 特にありません。</p>
//         * <p>[備 考] 特にありません。</p>
//         * @param newColumnName 項目名
//         * @param newColumnList 項目名リスト
//         * @param newSortList ソート順リスト
//         */
//        Sort(String newColumnName, ArrayList newColumnList, ArrayList newSortList) {
//            this.columnList = newColumnList;
//            this.sortList = newSortList;
//            this.columnName = newColumnName;
//        }
//
//        /**
//         * <p>[概 要] 昇順を設定します。</p>
//         * <p>[詳 細] 特にありません。</p>
//         * <p>[備 考] 特にありません。</p>
//         */
//        public void asc() {
//            this.columnList.add(this.columnName);
//            this.sortList.add(" ASC");
//        }
//
//        /**
//         * <p>[概 要] 降順を設定します。</p>
//         * <p>[詳 細] 特にありません。</p>
//         * <p>[備 考] 特にありません。</p>
//         */
//        public void desc() {
//            this.columnList.add(this.columnName);
//            this.sortList.add(" DESC");
//        }
//    }
}

/*
 * $Log: OrderByClause.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
