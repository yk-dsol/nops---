package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 放電マスク中フラグの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変－このクラスのインスタンスは定数として扱えます。
 *            外部での同期の必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class HoudenFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HoudenFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 通常（警報確認画面に表示する。または表示した。）を示す定数です。
     */
    public static final int GENERAL = 0;

    /**
     * マスク中（警報確認画面に表示しない。または表示しなかった。）を示す定数です。
     */
    public static final int MASK = 1;

    /**
     * 判断前を示す定数です。
     */
    public static final int BEFORE_JUDGE = 2;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private HoudenFlgConstants() {
    }

}

/*
 * $Log: HoudenFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */