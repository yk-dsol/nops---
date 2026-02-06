package jp.co.ntt_f.ops.publishing.common.constants;

/**
 * <p>[概 要] 初期ロードモードの定数コレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 */
public final class InitialLoadingModeConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitialLoadingModeConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 通常の初期ロードであることを示します。
     */
    public static final String NORMAL = "0";

    /**
     * 予備端末切替時の初期ロードであることを示します。
     */
    public static final String SPARE = "1";

    /**
     * データ反映時の初期ロードであることを示します。
     */
    public static final String DATA_REFLECT = "2";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private InitialLoadingModeConstants() {
    }

}

/*
 * $Log: InitialLoadingModeConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
