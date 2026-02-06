package jp.co.ntt_f.ops.base.util.db;
import java.util.ArrayList;

/**
 * <p>[概 要] INSERT 節作成補助抽象化クラスです。</p>
 * <p>[詳 細] 項目名、パラメータのリストに値を格納します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public abstract class AbstractColumnValuesExpr extends AbstractExpression {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractColumnValuesExpr.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnList 項目名リスト
     * @param operatorList 式リスト
     * @param paramList パラメータリスト
     */
    protected AbstractColumnValuesExpr(ArrayList columnList
                                        , ArrayList operatorList
                                        , ArrayList paramList) {
        super(columnList, operatorList, paramList);
    }

    /**
     * <p>[概 要] 登録項目を設定します。</p>
     * <p>[詳 細] 「項目名」「?」 という SQL を
     *            項目名、式のリストに分割して格納します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setValue() {
        addOperator("?");
    }

    /**
     * <p>[概 要] 項目を NULL で登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setNull() {
        addOperator("NULL");
    }
}

/*
 * $Log: AbstractColumnValuesExpr.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
