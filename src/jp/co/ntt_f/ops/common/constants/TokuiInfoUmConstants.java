package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 特異情報有無を定義したクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/01 v3_2-365 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/01 原口 雅則 初版
 */
public final class TokuiInfoUmConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TokuiInfoUmConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 特異情報無しを表します。
     */
    public static final int NASI = 0;

    /**
     * 特異情報有りを表します。
     */
    public static final int ARI = 1;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TokuiInfoUmConstants() {
    }
}

/*
 * $Log: TokuiInfoUmConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
