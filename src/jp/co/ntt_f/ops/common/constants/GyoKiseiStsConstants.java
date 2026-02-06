package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 業務規制状態の定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変－このクラスのインスタンスは定数として扱えます。
 *            外部での同期の必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野藤 香織
 */
public final class GyoKiseiStsConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GyoKiseiStsConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 業務規制なしを示す定数です。
     */
    public static final int FLAG_NON = 0;

    /**
     * 業務規制中を示す定数です。
     */
    public static final int FLAG_ON = 1;

    /**
     * 業務規制解除を示す定数です。
     */
    public static final int FLAG_CREAR = 2;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private GyoKiseiStsConstants() {
    }
}

/*
 * $Log: GyoKiseiStsConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
