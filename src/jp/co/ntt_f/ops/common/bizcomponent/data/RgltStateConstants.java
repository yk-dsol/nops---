package jp.co.ntt_f.ops.common.bizcomponent.data;

/**
 * <p>[概 要] 業務規制状態の定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 石川 知恵子

 */
public final class RgltStateConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RgltStateConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 規制中を表します。
     */
    public static final int REGULATION = 1;

    /**
     * 規制中以外を表します。
     */
    public static final int OTHER = 0;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private RgltStateConstants() {

    }
}

/*
 * $Log: RgltStateConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */