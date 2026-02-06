package jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants;


/**
 * <p>[概 要] 監視画面業務で使われる表示変更ボタンの共通プロパティを定義したクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public final class ChngShowBtnConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ChngShowBtnConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * テーブルヘッダーの表示変更ボタンの最小表示にするテキストです。
     */
    public static final String TEXT_HIDDEN = "▲";

    /**
     * テーブルヘッダーの表示変更ボタンの最大表示にするテキストです。
     */
    public static final String TEXT_SHOW = "▼";

    /**
     * テーブルヘッダーの表示変更ボタン行の高さです。
     */
    public static final int HEAD_ROW_HEIGHT = 23;

    /**
     * テーブルヘッダーの表示変更ボタンの列幅です。
     */
    public static final int HEAD_COL_WIDTH = 26;

    /**
     * テーブルヘッダーの表示変更ボタンの高さです。
     */
    public static final int HEAD_BTN_HEIGHT = 20;

    /**
     * テーブルヘッダーの表示変更ボタンの幅です。
     */
    public static final int HEAD_BTN_WIDTH = 19;

    /**
     * テーブルの表示変更ボタン行の高さです。
     */
    public static final int ROW_ROW_HEIGHT = HEAD_ROW_HEIGHT;

    /**
     * テーブルの表示変更ボタンの列幅です。
     */
    public static final int ROW_COL_WIDTH = HEAD_COL_WIDTH;

    /**
     * テーブルの表示変更ボタンの高さです。
     */
    public static final int ROW_BTN_HEIGHT = HEAD_BTN_HEIGHT;

    /**
     * テーブルの表示変更ボタンの幅です。
     */
    public static final int ROW_BTN_WIDTH = HEAD_BTN_WIDTH;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private ChngShowBtnConstants() {
    }

}


/*
 * $Log: ChngShowBtnConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
