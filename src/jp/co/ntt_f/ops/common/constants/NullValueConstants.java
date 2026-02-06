package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] NULLを表す定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 基本データ型において論理的にNULLを表現する場合は、このクラスを使用して下さい。</p>
 * <p>[同 期] 不変 - このクラスはインスタンス化できません。
 *            また、このクラスに定義される定数も全て不変です。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] J2SE 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中山 俊彦
 */
public final class NullValueConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NullValueConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private NullValueConstants() {
    }

    /**
     * byte型の論理的NULL値表現です。
     */
    public static final byte BYTE_NULL = Byte.MIN_VALUE;

    /**
     * short型の論理的NULL値表現です。
     */
    public static final short SHORT_NULL = Short.MIN_VALUE;

    /**
     * int型の論理的NULL値表現です。
     */
    public static final int INT_NULL = Integer.MIN_VALUE;

    /**
     * long型の論理的NULL値表現です。
     */
    public static final long LONG_NULL = Long.MIN_VALUE;

}

/*
 * $Log: NullValueConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
