package jp.co.ntt_f.ops.base.util.db;

/**
 * <p>[概 要] INSERT 節格納クラスです。</p>
 * <p>[詳 細] 項目名、式、パラメータのリストを保持しています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class InsertClause extends AbstractClause {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertClause.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * INSERT 節作成補助クラス（ int ）変数です。
     */
    private IntColumnValuesExpr intColumnValuesExpr;

    /**
     * INSERT 節作成補助クラス（ String ）変数です。
     */
    private StringColumnValuesExpr stringColumnValuesExpr;

    /**
     * INSERT 節作成補助クラス（ Timestamp ）変数です。
     */
    private TimestampColumnValuesExpr timestampColumnValuesExpr;

    /**
     * INSERT 節作成補助クラス（ short ）変数です。
     */
    private ShortColumnValuesExpr shortColumnValuesExpr;

    /**
     * INSERT 節作成補助クラス（ long ）変数です。
     */
    private LongColumnValuesExpr longColumnValuesExpr;

    /**
     * INSERT 節作成補助クラス（ BigDecimal ）変数です。
     */
    private BigDecimalColumnValuesExpr bigDecimalColumnValuesExpr;

    /**
     * INSERT 節作成補助クラス（ byte[] ）変数です。
     */
    private BytesColumnValuesExpr bytesColumnValuesExpr;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public InsertClause() {
        this.intColumnValuesExpr =
                new IntColumnValuesExpr(columnList, operatorList, paramList);
        this.stringColumnValuesExpr =
                new StringColumnValuesExpr(columnList, operatorList, paramList);
        this.timestampColumnValuesExpr =
                new TimestampColumnValuesExpr(columnList, operatorList, paramList);
        this.shortColumnValuesExpr =
                new ShortColumnValuesExpr(columnList, operatorList, paramList);
        this.longColumnValuesExpr =
                new LongColumnValuesExpr(columnList, operatorList, paramList);
        this.bigDecimalColumnValuesExpr =
                new BigDecimalColumnValuesExpr(columnList, operatorList, paramList);
        this.bytesColumnValuesExpr =
                new BytesColumnValuesExpr(columnList, operatorList, paramList);
    }

    /**
     * <p>[概 要] 項目名（ String 型）を指定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 項目名
     * @return StringColumnValuesExpr オブジェクト
     */
    public StringColumnValuesExpr stringColumn(String columnName) {
        this.stringColumnValuesExpr.setColumnName(columnName);
        return this.stringColumnValuesExpr;
    }

    /**
     * <p>[概 要] 項目名（ int 型）を指定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 項目名
     * @return IntColumnValuesExpr オブジェクト
     */
    public IntColumnValuesExpr intColumn(String columnName) {
        this.intColumnValuesExpr.setColumnName(columnName);
        return this.intColumnValuesExpr;
    }

    /**
     * <p>[概 要] 項目名（ Timestamp 型）を指定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 項目名
     * @return TimestampColumnValuesExpr オブジェクト
     */
    public TimestampColumnValuesExpr timestampColumn(String columnName) {
        this.timestampColumnValuesExpr.setColumnName(columnName);
        return this.timestampColumnValuesExpr;
    }

    /**
     * <p>[概 要] 項目名（ short 型 ) を指定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 項目名
     * @return ShortColumnValuesExpr オブジェクト
     */
    public ShortColumnValuesExpr shortColumn(String columnName) {
        this.shortColumnValuesExpr.setColumnName(columnName);
        return this.shortColumnValuesExpr;
    }

    /**
     * <p>[概 要] 項目名 ( long 型）を指定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 項目名
     * @return LongColumnValuesExpr オブジェクト
     */
    public LongColumnValuesExpr longColumn(String columnName) {
        this.longColumnValuesExpr.setColumnName(columnName);
        return this.longColumnValuesExpr;
    }

    /**
     * <p>[概 要] 項目名（ BigDecimal 型）を指定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 項目名
     * @return BigDecimalColumnValuesExpr オブジェクト
     */
    public BigDecimalColumnValuesExpr bigDecimalColumn(String columnName) {
        this.bigDecimalColumnValuesExpr.setColumnName(columnName);
        return this.bigDecimalColumnValuesExpr;
    }

    /**
     * <p>[概 要] 項目名（ byte[] 型）を指定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 項目名
     * @return BytesColumnValuesExpr オブジェクト
     */
    public BytesColumnValuesExpr bytesColumn(String columnName) {
        this.bytesColumnValuesExpr.setColumnName(columnName);
        return this.bytesColumnValuesExpr;
    }
}

/*
 * $Log: InsertClause.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
