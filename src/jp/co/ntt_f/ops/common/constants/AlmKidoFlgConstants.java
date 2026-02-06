
package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] アラーム起動設定フラグの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変－このクラスのインスタンスは定数として扱えます。
 *            外部での同期の必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福
 */
public final class AlmKidoFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlmKidoFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 未使用を示す定数です。
     */
    public static final int FLG_MISIYOU = 0;

    /**
     * 警報を示す定数です。
     */
    public static final int FLG_KEHO = 1;

    /**
     * 計測しきい値を示す定数です。
     */
    public static final int FLG_KEISOKU = 2;

    /**
     * マクロを示す定数です。
     */
    public static final int FLG_MAKRO = 3;

    /**
     * 対応進捗を示す定数です。
     */
    public static final int FLG_TAIYO = 4;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private AlmKidoFlgConstants() {
    }
}

/*
 * $Log: AlmKidoFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
