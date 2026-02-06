package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 駆付状態名称の定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 馬場 宝伯
 */
public final class KaketukeNmConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KaketukeNmConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 未実施（初期状態）を表す文字列表現です。
     */
    public static final String STR_YET = "―";

    /**
     * 駆付け中（保守支援ＷＥＢからの変更依頼時）を表す文字列表現です。
     */
    public static final String STR_EXECUTING = "中";

    /**
     * を表す文字列表現です。
     */
    public static final String STR_FIN = "完了";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private KaketukeNmConstants() {
    }

}

/*
 * $Log: KaketukeNmConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */