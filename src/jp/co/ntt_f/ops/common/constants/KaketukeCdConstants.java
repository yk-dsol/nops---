package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 駆付状態ＣＤの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瀬尾 高史
 */
public final class KaketukeCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KaketukeCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 未実施（初期状態）を表します。
     */
    public static final int YET = 0;

    /**
     * 駆付け中（保守支援ＷＥＢからの変更依頼時）を表します。
     */
    public static final int EXECUTING = 1;

    /**
     * 駆付け完了（保守支援ＷＥＢからの変更依頼時）を表します。
     */
    public static final int FIN = 2;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private KaketukeCdConstants() {
    }

}

/*
 * $Log: KaketukeCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */