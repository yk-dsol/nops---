package jp.co.ntt_f.ops.publishing.common.constants;

/**
 * <p>[概 要] 初期ロード優先度の定数コレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/02/27 CWK2-0136SI3 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/2/27 大藪 有理 初版
 */
public final class InitialLoadingPriorityConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitialLoadingPriorityConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 最優先の初期ロードであることを示します。
     */
    public static final String FIRST_PRIORITY = "FIRST_PRIORITY";

    /**
     * 最優先の初期ロード後の初期ロードであることを示します。
     */
    public static final String REST_FIRST_PRIORITY = "REST_FIRST_PRIORITY";

    /**
     * 第二優先の初期ロードであることを示します。
     */
    public static final String SECOND_PRIORITY = "SECOND_PRIORITY";

    /**
     * 第三優先の初期ロードであることを示します。
     */
    public static final String THIRD_PRIORITY = "THIRD_PRIORITY";

    /**
     * 最低優先の初期ロードであることを示します。
     */
    public static final String LOWEST_PRIORITY = "LOWEST_PRIORITY";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private InitialLoadingPriorityConstants() {
    }

}

/*
 * $Log: InitialLoadingPriorityConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */