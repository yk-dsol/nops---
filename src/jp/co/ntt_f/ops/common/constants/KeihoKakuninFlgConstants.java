package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 警報確認フラグの定数コレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスは定数のみを定義します。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 */
public final class KeihoKakuninFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihoKakuninFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報確認無しであることを示します。
     */
    public static final int FLAG_OFF = 0;

    /**
     * 警報確認有りであることを示します。
     */
    public static final int FLAG_ON = 1;

    /**
     * 確認済み発生であることを示します。
     */
    public static final int CONFIRMED_GEN = 2;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private KeihoKakuninFlgConstants() {
    }

}

/*
 * $Log: KeihoKakuninFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
