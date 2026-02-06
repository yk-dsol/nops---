package jp.co.ntt_f.ops.client.base.gui.widgets;


/**
 * <p>[概 要] 汎用コンボボックスアイテムです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class BaseComboBoxItem implements Comparable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseComboBoxItem.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     *  コードです。
     */
    protected String code;

    /**
     * 表示文字列です。
     */
    protected String view;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newView 表示文字列
     */
    public BaseComboBoxItem(String newView) {
        this(newView, newView);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newView 表示文字列
     * @param newCode コード
     */
    public BaseComboBoxItem(String newView, String newCode) {
        this.view = newView;
        this.code = newCode;
    }


    /**
     * <p>[概 要] コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コード
     */
    public String getCode() {
        return code;
    }


    /**
     * <p>[概 要] 表示文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示文字列
     */
    public String toString() {
        return view;
    }


    /**
     * <p>[概 要] フィルタリング機能で判定して結果を返します。</p>
     * <p>[詳 細] BaseComboBox の filterItem(Object related) を使用する場合に、<br/>
     *            このメソッドをオーバーライドし、フィルタ判定を行う処理を実装する<br/>
     *            必要があります。</p>
     * <p>[備 考] フィルタリング機能を使用する場合に、このメソッドをオーバーライドします。</p>
     * @param obj フィルタ
     * @return フィルタ判定結果
     */
    protected boolean isAgreement(Object obj) {
        return true;
    }


    /**
     * <p>[概 要] ソート機能で判定して結果を返します。</p>
     * <p>[詳 細] BaseComboBox の setSort(boolean sort) を true に設定する場合に、<br/>
     *            このメソッドをオーバーライドし、昇順又は降順判定を行う処理を実装する<br/>
     *            必要があります。</p>
     * <p>[備 考] ソート機能を使用する場合に、このメソッドをオーバーライドします。</p>
     * @param o アイテム
     * @return 判定結果
     */
    public int compareTo(Object o) {
        return 0;
    }

}


/*
 * $Log: BaseComboBoxItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */