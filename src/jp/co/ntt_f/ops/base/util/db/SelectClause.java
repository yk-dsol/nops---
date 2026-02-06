package jp.co.ntt_f.ops.base.util.db;
import java.util.ArrayList;

/**
 * <p>[概 要] SELECT 節格納クラスです。</p>
 * <p>[詳 細] 項目名のリストを保持しています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class SelectClause {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectClause.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 一時的な項目名変数です。
     */
    private String columnName;

    /**
     * 項目名リスト格納変数です。
     */
    private ArrayList columnList = new ArrayList();

    /**
     * DISTINCT 設定変数です。
     */
    private boolean distinct = false;

    /**
     * <p>[概 要] 項目名リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 項目名リスト
     */
    public ArrayList getColumnList() {
        return this.columnList;
    }

    /**
     * <p>[概 要] 格納情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void clear() {
        this.columnName = "";
        this.columnList.clear();
        this.distinct = false;
    }

    /**
     * <p>[概 要] 項目名を指定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newColumnName 項目名
     */
    public void column(String newColumnName) {
        this.columnList.add(newColumnName);
    }

    /**
     * <p>[概 要] DISTINCT 演算子を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDistinct DISTINCT 演算子を使用するなら true 、しないなら false
     */
    public void setDistinct(boolean newDistinct) {
        this.distinct = newDistinct;
    }

    /**
     * <p>[概 要] DISTINCT 演算子を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DISTINCT 演算子を使用するなら true 、
     *                  しないなら false を返します。
     */
    public boolean getDistinct() {
        return this.distinct;
    }
}

/*
 * $Log: SelectClause.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
