package jp.co.ntt_f.ops.base.util.db;

/**
 * <p>[概 要] パラメータ格納クラスです。</p>
 * <p>[詳 細] 項目名、IBindBase 、パラメータを格納します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[履 歴] 2017/06/01 III-V1-5-1 変更</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 広瀬 直之
 * @author 2017/06/01 土屋 裕児  III-V1-5-1 変更
 */
// III-V1-5-1 変更開始
// final class ParameterInfo {
public final class ParameterInfo {
// III-V1-5-1 変更終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ParameterInfo.java,v 1.3 2017/06/14 04:42:08 y-tuchiya Exp $";

    /**
     * パラメータ値格納変数です。
     */
    private Object value;

    /**
     * IBindBase オブジェクト格納変数です。
     */
    private IBindBase bindBase;

    /**
     * 項目名格納変数です。
     */
    private String columnName = "";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newValue パラメータ値
     * @param newBindBase IBindBase オブジェクト
     * @param newColumnName 項目名
     */
    public ParameterInfo(Object newValue, IBindBase newBindBase, String newColumnName) {
        this.value = newValue;
        this.bindBase = newBindBase;
        this.columnName = newColumnName;
    }

    /**
     * <p>[概 要] IBindBase オブジェクトを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IBindBase オブジェクト
     */
    public IBindBase getBindBase() {
        return bindBase;
    }

    /**
     * <p>[概 要] 項目名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 項目名
     */
    public String getColumnName() {
        return columnName;
    }

    /**
     * <p>[概 要] パラメータ値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パラメータ値
     */
    public Object getValue() {
        return value;
    }

    /**
     * <p>[概 要] パラメータ値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newValue パラメータ値
     */
    public void setValue(Object newValue) {
        this.value = newValue;
    }
}

/*
 * $Log: ParameterInfo.java,v $
 * Revision 1.3  2017/06/14 04:42:08  y-tuchiya
 * III-V1-5-1 サイト切替切戻機能 コメント反映(ログ、ダイアログは除く)
 *
 */
