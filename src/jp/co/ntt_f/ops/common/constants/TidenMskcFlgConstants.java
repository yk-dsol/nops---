package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 停電マスク中フラグの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変－このクラスのインスタンスは定数として扱えます。
 *            外部での同期の必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
public final class TidenMskcFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TidenMskcFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 通常を示す定数です。
     */
    public static final int FLG_GENERAL = 0;

    /**
     * マスク中を示す定数です。
     */
    public static final int FLG_MASK = 1;

    /**
     * 判断前を示す定数です。
     */
    public static final int BEFORE_JUDGE = 2;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TidenMskcFlgConstants() {
    }

}

/*
 * $Log: TidenMskcFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
