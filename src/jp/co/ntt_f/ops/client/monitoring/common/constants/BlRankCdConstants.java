package jp.co.ntt_f.ops.client.monitoring.common.constants;

/**
 * <p>[概 要] ビルランクＣＤの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武藤 達彦
 */
public final class BlRankCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BlRankCdConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ビルランクＣＤの最重要を表します。
     */
    public static final int BILRANK_SAIMAIN = 0;

    /**
     * ビルランクＣＤの重要を表します。
     */
    public static final int BILRANK_MAIN = 1;

    /**
     * ビルランクＣＤの標準を表します。
     */
    public static final int BILRANK_STAN = 2;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private BlRankCdConstants() {

    }
}

/*
 * $Log: BlRankCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */