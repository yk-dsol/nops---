package jp.co.ntt_f.ops.base.services.healthcheck.bizcomponent;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ヘルスチェック間隔を格納します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class HchkIntervalInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HchkIntervalInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このオブジェクトをコレクションにマッピングする際のキーです。
     */
    public static final String MAPPING_KEY = "HchkIntervalInfoBO";

    /**
     * 通常間隔のデフォルト値です。
     */
    public static final long DEFAULT_ORDINARY_INTERVAL = 60000L;

    /**
     * 初期間隔のデフォルト値です。
     */
    public static final long DEFAULT_INITIAL_INTERVAL = 300000L;

    /**
     * 通常間隔です。
     */
    private long ordinaryInterval = DEFAULT_ORDINARY_INTERVAL;

    /**
     * 初期間隔です。
     */
    private long initialInterval = DEFAULT_INITIAL_INTERVAL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 通常間隔、および初期間隔にデフォルト値を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public HchkIntervalInfoBO() {
    }

    /**
     * <p>[概 要] 通常間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通常間隔
     */
    public long getOrdinaryInterval() {
        return ordinaryInterval;
    }

    /**
     * <p>[概 要] 初期間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期間隔
     */
    public long getInitialInterval() {
        return initialInterval;
    }

    /**
     * <p>[概 要] 通常間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOrdinaryInterval 通常間隔
     */
    public void setOrdinaryInterval(long newOrdinaryInterval) {
        ordinaryInterval = newOrdinaryInterval;
    }

    /**
     * <p>[概 要] 初期間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInitialInterval 初期間隔
     */
    public void setInitialInterval(long newInitialInterval) {
        initialInterval = newInitialInterval;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("ordinaryInterval = ");
        sb.append(ordinaryInterval);
        sb.append(", initialInterval = ");
        sb.append(initialInterval);

        return new String(sb);

    }

}

/*
 * $Log: HchkIntervalInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
