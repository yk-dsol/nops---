package jp.co.ntt_f.ops.base.util.db;
import java.util.ArrayList;

/**
 * <p>[概 要] WHERE 節作成補助抽象化クラスです。</p>
 * <p>[詳 細] 項目名、式、パラメータのリストに値を格納します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public abstract class AbstractCondition extends AbstractExpression {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractCondition.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnList 項目名リスト
     * @param operatorList 式リスト
     * @param paramList パラメータリスト
     */
    protected AbstractCondition(ArrayList columnList
                                , ArrayList operatorList
                                , ArrayList paramList) {
        super(columnList, operatorList, paramList);
    }

    /**
     * <p>[概 要] 検索条件を設定します。</p>
     * <p>[詳 細] 「項目名 BETWEEN xxx AND xxx 」 という SQL を
     *            項目名、式のリストに分割して格納します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void between() {
        addOperator("BETWEEN ? AND ?");
    }

    /**
     * <p>[概 要] 検索条件を設定します。</p>
     * <p>[詳 細] 「項目名 = xxx 」 という SQL を
     *            項目名、式のリストに分割して格納します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void equal() {
        addOperator("= ?");
    }

    /**
     * <p>[概 要] 検索条件を設定します。</p>
     * <p>[詳 細] 「項目名 <> xxx 」 という SQL を
     *            項目名、式のリストに分割して格納します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void notEqual() {
        addOperator("<> ?");
    }

    /**
     * <p>[概 要] 検索条件を設定します。</p>
     * <p>[詳 細] 「項目名 < xxx 」 という SQL を
     *            項目名、式のリストに分割して格納します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void lessThan() {
        addOperator("< ?");
    }

    /**
     * <p>[概 要] 検索条件を設定します。</p>
     * <p>[詳 細] 「項目名 > xxx 」 という SQL を
     *            項目名、式のリストに分割して格納します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void greaterThan() {
        addOperator("> ?");
    }

    /**
     * <p>[概 要] 検索条件を設定します。</p>
     * <p>[詳 細] 「項目名 <= xxx 」 という SQL を
     *            項目名、式のリストに分割して格納します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void lessThanEqual() {
        addOperator("<= ?");
    }

    /**
     * <p>[概 要] 検索条件を設定します。</p>
     * <p>[詳 細] 「項目名 >= xxx 」 という SQL を
     *            項目名、式のリストに分割して格納します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void greaterThanEqual() {
        addOperator(">= ?");
    }

    /**
     * <p>[概 要] 検索条件を設定します。</p>
     * <p>[詳 細] 「項目名 LIKE xxx  ESCAPE '\'」 という SQL を
     *            項目名、式のリストに分割して格納します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void like() {
        addOperator("LIKE ? ESCAPE '\\'");
    }

    /**
     * <p>[概 要] 検索条件を設定します。</p>
     * <p>[詳 細] 「項目名 IN (xxx, xxx, …)」 という SQL を
     *            項目名、式のリストに分割して格納します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mark パラメータの個数
     */
    protected void in(int mark) {
        String str = "";
        for (int i = 0; i < mark; i++) {
            if (i == (mark - 1)) {
                str += "?";
            } else {
                str += "?,";
            }
        }
        addOperator("IN (" + str + ")");
    }

    /**
     * <p>[概 要] 検索条件を設定します。</p>
     * <p>[詳 細] 「項目名 NOT IN (xxx, xxx, …) 」 という SQL を
     *            項目名、式のリストに分割して格納します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mark パラメータの個数
     */
    protected void notIn(int mark) {
        String str = "";
        for (int i = 0; i < mark; i++) {
            if (i == (mark - 1)) {
                str += "?";
            } else {
                str += "?,";
            }
        }
        addOperator("NOT IN (" + str + ")");
    }

    /**
     * <p>[概 要] 「項目 IS NULL 」で検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void isNull() {
        addOperator("IS NULL");
    }

    /**
     * <p>[概 要] 「項目 IS NOT NULL 」で検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void isNotNull() {
        addOperator("IS NOT NULL");
    }
}

/*
 * $Log: AbstractCondition.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
