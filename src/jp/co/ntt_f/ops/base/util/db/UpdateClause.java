package jp.co.ntt_f.ops.base.util.db;

/**
 * <p>[概 要] UPDATE 節格納クラスです。</p>
 * <p>[詳 細] 項目名、式、パラメータのリストを保持しています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class UpdateClause extends AbstractClause {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UpdateClause.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * UPDATE 節作成補助クラス（ int ）変数です。
     */
    private IntColumnExpr intColumnExpr;

    /**
     * UPDATE 節作成補助クラス（ String ）変数です。
     */
    private StringColumnExpr stringColumnExpr;

    /**
     * UPDATE 節作成補助クラス（ Timestamp ）変数です。
     */
    private TimestampColumnExpr timestampColumnExpr;

    /**
     * UPDATE 節作成補助クラス（ short ）変数です。
     */
    private ShortColumnExpr shortColumnExpr;

    /**
     * UPDATE 節作成補助クラス（ long ）変数です。
     */
    private LongColumnExpr longColumnExpr;

    /**
     * UPDATE 節作成補助クラス（ BigDecimal ）変数です。
     */
    private BigDecimalColumnExpr bigDecimalColumnExpr;

    /**
     * UPDATE 節作成補助クラス（ byte[] ）変数です。
     */
    private BytesColumnExpr bytesColumnExpr;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UpdateClause() {
        this.intColumnExpr = new IntColumnExpr(columnList, operatorList, paramList);
        this.stringColumnExpr = new StringColumnExpr(columnList, operatorList, paramList);
        this.timestampColumnExpr = new TimestampColumnExpr(
                columnList, operatorList, paramList);
        this.shortColumnExpr = new ShortColumnExpr(columnList, operatorList, paramList);
        this.longColumnExpr = new LongColumnExpr(columnList, operatorList, paramList);
        this.bigDecimalColumnExpr = new BigDecimalColumnExpr(columnList, operatorList, paramList);
        this.bytesColumnExpr = new BytesColumnExpr(columnList, operatorList, paramList);
    }

    /**
     * <p>[概 要] 項目名（ String 型）を指定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 項目名
     * @return StringColumnValuesExpr オブジェクト
     */
    public StringColumnExpr stringColumn(String columnName) {
        this.stringColumnExpr.setColumnName(columnName);
        return this.stringColumnExpr;
    }

    /**
     * <p>[概 要] 項目名（ int 型）を指定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 項目名
     * @return StringColumnValuesExpr オブジェクト
     */
    public IntColumnExpr intColumn(String columnName) {
        this.intColumnExpr.setColumnName(columnName);
        return this.intColumnExpr;
    }

    /**
     * <p>[概 要] 項目名（ Timestamp 型）を指定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 項目名
     * @return StringColumnValuesExpr オブジェクト
     */
    public TimestampColumnExpr timestampColumn(String columnName) {
        this.timestampColumnExpr.setColumnName(columnName);
        return this.timestampColumnExpr;
    }

    /**
     * <p>[概 要] 項目名（ short 型）を指定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 項目名
     * @return StringColumnValuesExpr オブジェクト
     */
    public ShortColumnExpr shortColumn(String columnName) {
        this.shortColumnExpr.setColumnName(columnName);
        return this.shortColumnExpr;
    }

    /**
     * <p>[概 要] 項目名（ long 型）を指定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 項目名
     * @return StringColumnValuesExpr オブジェクト
     */
    public LongColumnExpr longColumn(String columnName) {
        this.longColumnExpr.setColumnName(columnName);
        return this.longColumnExpr;
    }

    /**
     * <p>[概 要] 項目名（ BigDecimal 型）を指定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 項目名
     * @return StringColumnValuesExpr オブジェクト
     */
    public BigDecimalColumnExpr bigDecimalColumn(String columnName) {
        this.bigDecimalColumnExpr.setColumnName(columnName);
        return this.bigDecimalColumnExpr;
    }

    /**
     * <p>[概 要] 項目名（ byte[] 型）を指定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 項目名
     * @return StringColumnValuesExpr オブジェクト
     */
    public BytesColumnExpr bytesColumn(String columnName) {
        this.bytesColumnExpr.setColumnName(columnName);
        return this.bytesColumnExpr;
    }
}

/*
 * $Log: UpdateClause.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
