package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 多発警報マスク中フラグの定数コレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスは定数のみを定義します。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 */
public final class ManyMaskFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyMaskFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 多発警報マスク中でないことを示します。
     */
    public static final int NOT_MANY_MASK = 0;

    /**
     * 多発警報マスク中であることを示します。
     */
    public static final int MANY_MASK = 1;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private ManyMaskFlgConstants() {
    }

}

/*
 * $Log: ManyMaskFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
