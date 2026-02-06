package jp.co.ntt_f.ops.base.util.db;
import java.util.ArrayList;

/**
 * <p>[概 要] SQL 文格納抽象化クラスです。</p>
 * <p>[詳 細] 項目名、式、パラメータのリストを保持しています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public abstract class AbstractClause {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractClause.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 一時的な項目名変数です。
     */
    private String columnName = "";

    /**
     * 項目名リスト格納変数です。
     */
    protected ArrayList columnList = new ArrayList();

    /**
     * 式リスト格納変数です。
     */
    protected ArrayList operatorList = new ArrayList();

    /**
     * パラメータリスト格納変数です。
     */
    protected ArrayList paramList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractClause() {
    }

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
     * <p>[概 要] 式リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 式リスト
     */
    public ArrayList getOperatorList() {
        return this.operatorList;
    }

    /**
     * <p>[概 要] パラメータリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パラメータリスト
     */
    public ArrayList getParamList() {
        return this.paramList;
    }

    /**
     * <p>[概 要] 格納情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void clear() {
        this.columnName = "";
        this.columnList.clear();
        this.operatorList.clear();
        this.paramList.clear();
    }
}

/*
 * $Log: AbstractClause.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
