package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 激甚状態の定数コレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスは定数のみを定義します。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class GekijinFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GekijinFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 通常運用中であることを示します。
     */
    public static final int USUALLY_OPERATION = 0;

    /**
     * 激甚運用中であることを示します。
     */
    public static final int SEVERE_OPERATION = 1;

    /**
     * 切り替え・引き取り中であることを示します。
     */
    public static final int CHANGE_RECEIPT = 2;

    /**
     * 切り替え・引き渡し中であることを示します。
     */
    public static final int CHANGE_DELIVERY = 3;

    /**
     * 切り戻し・引き渡し中であることを示します。
     */
    public static final int RETURN_DELIVERY = 4;

    /**
     * 切り戻し・引き取り中であることを示します。
     */
    public static final int RETURN_RECEIPT = 5;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private GekijinFlgConstants() {
    }

}

/*
 * $Log: GekijinFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */