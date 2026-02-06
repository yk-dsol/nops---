package jp.co.ntt_f.ops.client.monitoring.common;

/**
 * <p>[概 要] OPCソートパラメータ情報を表現します。</p>
 * <p>[詳 細] OPCソートパラメータ受け渡しを実装する場合に使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 安田 貴彦
 */
public final class OpcSortParameters {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpcSortParameters.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static OpcSortParameters thisInstance = new OpcSortParameters();

    /**
     * ソートキーのパラメータです。
     */
    private String[] key;

    /**
     * 並び順のパラメータです。
     */
    private boolean[] order;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private OpcSortParameters() {
    }


    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static OpcSortParameters getInstance() {
        return thisInstance;
    }

    /**
     * <p>[概 要] ソートキーのパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パラメータ
     */
    public String[] getKey() {
        return key;
    }

    /**
     * <p>[概 要] 並び順のパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パラメータ
     */
    public boolean[] getOrder() {
        return order;
    }
    /**
     * <p>[概 要] ソートキーのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKey ソートキーのパラメータ
     */
    public void setKey(String[] newKey) {
        this.key = newKey;
    }

    /**
     * <p>[概 要] 並び順のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOrder 並び順のパラメータ
     */
    public void setOrder(boolean[] newOrder) {
        this.order = newOrder;
    }
}

/*
 * $Log: OpcSortParameters.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */