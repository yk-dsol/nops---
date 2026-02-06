package jp.co.ntt_f.ops.base.util.db;
import java.util.ArrayList;

/**
 * <p>[概 要] SQL 作成抽象化クラスです。</p>
 * <p>[詳 細] 項目名、式、パラメータのリストに値を格納します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public abstract class AbstractExpression implements IBindBase {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractExpression.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 一時的な項目名変数です。
     */
    private String columnName = "";

    /**
     * 項目名リスト格納変数です。
     */
    private ArrayList columnList;

    /**
     * 式リスト格納変数です。
     */
    private ArrayList operatorList;

    /**
     * パラメータリスト格納変数です。
     */
    private ArrayList paramList;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newColumnList 項目名リスト
     * @param newOperatorList 式リスト
     * @param newParamList パラメータリスト
     */
    protected AbstractExpression(ArrayList newColumnList
                                , ArrayList newOperatorList
                                , ArrayList newParamList) {
        this.columnName = "";
        this.columnList = newColumnList;
        this.operatorList = newOperatorList;
        this.paramList = newParamList;
    }

    /**
     * <p>[概 要] 項目名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newColumnName 項目名
     */
    protected void setColumnName(String newColumnName) {
        this.columnName = newColumnName;
    }

    /**
     * <p>[概 要] 項目名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 項目名です。
     */
    protected String getColumnName() {
        return this.columnName;
    }

    /**
     * <p>[概 要] 項目名・式リスト格納変数に値を格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param operator 式
     */
    protected void addOperator(String operator) {
        if (this.columnList != null) { columnList.add(this.columnName); }
        if (this.operatorList != null) { operatorList.add(" " + operator + " "); }
    }

    /**
     * <p>[概 要] パラメータリスト格納変数に値を格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param パラメータ値
     */
    protected void addParam(Object param) {
        ParameterInfo pinfo = new ParameterInfo(param, this, columnName);
        if (this.paramList != null) { paramList.add(pinfo); }
    }
}

/*
 * $Log: AbstractExpression.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
