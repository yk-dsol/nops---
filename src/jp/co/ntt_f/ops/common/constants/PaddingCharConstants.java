package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] パディング用文字列を定義したクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2008/02/11 富永　賢士 v3_2-35 変更
 */
public final class PaddingCharConstants {


    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PaddingCharConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 全角文字の疑問符です。
     */
    public static final String DOUBLE_QUEST  = "？";

    /**
     * 半角文字の疑問符です。
     */
    public static final String SINGLE_QUEST  = "?";

    /**
     * 全角のハイフォン(実際に定義されている値は全角マイナス)です。
     */
    public static final String DOUBLE_HYPHEN  = "－";

    // v3_2-35 追加開始
    /**
     * 半角のハイフォン(実際に定義されている値は半角角マイナス)です。
     */
    public static final String SINGLE_HYPHEN  = "-";
    // v3_2-35 追加終了

    /**
     * パディング文字です。
     */
    public static final String PADDING_CHAR  = " ";

    /**
     * 全角空白です。
     */
    public static final String DOUBLE_PADDING_CHAR  = "　";

    /**
     * 全角コロンです。
     */
    public static final String DOUBLE_COLON_CHAR  = "：";

    // v3_2-35 追加開始
    /**
     * 全角スラッシュです。
     */
    public static final String DOUBLE_SLASH_CHAR  = "／";

    /**
     * 全角句読点です。
     */
    public static final String DOUBLE_KUTOUTEN_CHAR  = "、";
    // v3_2-35 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private PaddingCharConstants() {
    }

}

/*
 * $Log: PaddingCharConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
