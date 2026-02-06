package jp.co.ntt_f.ops.base.util.db;

/**
 * <p>[概 要] 項目情報格納クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
final class ColumnInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ColumnInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * SQL の型格納変数です。
     */
    private int dataType;

    /**
     * 列サイズ格納変数です。
     */
    private int columnSize;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ColumnInfo() {
    }

    /**
     * <p>[概 要] 列サイズを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 列サイズ
     */
    public int getColumnSize() {
        return columnSize;
    }

    /**
     * <p>[概 要] 列サイズを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newColumnSize 列サイズ
     */
    public void setColumnSize(int newColumnSize) {
        this.columnSize = newColumnSize;
    }

    /**
     * <p>[概 要] SQL の型を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataType java.sql.Types からの SQL の型
     */
    public int getDataType() {
        return dataType;
    }

    /**
     * <p>[概 要] SQL の型を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataType java.sql.Types からの SQL の型
     */
    public void setDataType(int newDataType) {
        this.dataType = newDataType;
    }
}

/*
 * $Log: ColumnInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

