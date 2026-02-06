package jp.co.ntt_f.ops.base.util.db;

/**
 * <p>[概 要] WHERE 節格納クラスです。</p>
 * <p>[詳 細] 項目名、式、パラメータのリストを保持しています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class WhereClause extends AbstractClause {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WhereClause.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * WHERE 節作成補助クラス（ String ）変数です。
     */
    private StringCondition stringCondition;

    /**
     * WHERE 節作成補助クラス（ int ）変数です。
     */
    private IntCondition intCondition;

    /**
     * WHERE 節作成補助クラス（ short ）変数です。
     */
    private ShortCondition shortCondition;

    /**
     * WHERE 節作成補助クラス（ long ）変数です。
     */
    private LongCondition longCondition;

    /**
     * WHERE 節作成補助クラス（ BigDecimal ）変数です。
     */
    private BigDecimalCondition bigDecimalCondition;

    /**
     * WHERE 節作成補助クラス（ Timestamp ）変数です。
     */
    private TimestampCondition timestampCondition;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public WhereClause() {
        this.stringCondition = new StringCondition(columnList, operatorList, paramList);
        this.intCondition = new IntCondition(columnList, operatorList, paramList);
        this.shortCondition = new ShortCondition(columnList, operatorList, paramList);
        this.longCondition = new LongCondition(columnList, operatorList, paramList);
        this.bigDecimalCondition = new BigDecimalCondition(columnList, operatorList, paramList);
        this.timestampCondition = new TimestampCondition(
                columnList, operatorList, paramList);
    }

    /**
     * <p>[概 要] 項目名（ String 型）を指定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 項目名
     * @return StringCondition オブジェクト
     */
    public StringCondition stringColumn(String columnName) {
        this.stringCondition.setColumnName(columnName);
        return this.stringCondition;
    }

    /**
     * <p>[概 要] 項目名（ int 型）を指定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 項目名
     * @return IntCondition オブジェクト
     */
    public IntCondition intColumn(String columnName) {
        this.intCondition.setColumnName(columnName);
        return this.intCondition;
    }

    /**
     * <p>[概 要] 項目名（ short 型）を指定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 項目名
     * @return ShortCondition オブジェクト
     */
    public ShortCondition shortColumn(String columnName) {
        this.shortCondition.setColumnName(columnName);
        return this.shortCondition;
    }

    /**
     * <p>[概 要] 項目名（ long 型）を指定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 項目名
     * @return LongCondition オブジェクト
     */
    public LongCondition longColumn(String columnName) {
        this.longCondition.setColumnName(columnName);
        return this.longCondition;
    }

    /**
     * <p>[概 要] 項目名（ BigDecimal 型）を指定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 項目名
     * @return BigDecimalCondition オブジェクト
     */
    public BigDecimalCondition bigDecimalColumn(String columnName) {
        this.bigDecimalCondition.setColumnName(columnName);
        return this.bigDecimalCondition;
    }

    /**
     * <p>[概 要] 項目名（ Timestamp 型）を指定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 項目名
     * @return TimestampCondition オブジェクト
     */
    public TimestampCondition timestampColumn(String columnName) {
        this.timestampCondition.setColumnName(columnName);
        return this.timestampCondition;
    }
}

/*
 * $Log: WhereClause.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
