package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 連絡方向の定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瀬尾 高史
 */
public final class RenrakuDomConstants {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RenrakuDomConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 初期値を表します。
     */
    public static final int INIT = 0;

    /**
     * 左矢印(←）を表します。
     */
    public static final int LEFT = 1;

    /**
     * 右矢印(→）を表します。
     */
    public static final int RIGHT = 2;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private RenrakuDomConstants() {

    }
}

/*
 * $Log: RenrakuDomConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */