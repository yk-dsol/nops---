package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 関連ファイルの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/5/30 CWK2-0163 SI4 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/5/30 和泉 龍 初版
 */
public final class RelatedFileConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RelatedFileConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対応業務の関連ファイルの上限値のデフォルト値（50MB(=50000KB)）です。
     */
    public static final int SUPPORT_RELATED_FILE_DEFAULT_MAX_SIZE = 50000;

    /**
     * 連絡業務の関連ファイルの上限値のデフォルト値（50MB(=50000KB)）です。
     */
    public static final int CONTACT_RELATED_FILE_DEFAULT_MAX_SIZE = 50000;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private RelatedFileConstants() {
    }
}

/*
 * $Log: RelatedFileConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */