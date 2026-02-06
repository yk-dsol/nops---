package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 情報転送装置ユニット種別の定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class XferUnitSbtConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: XferUnitSbtConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Ｓ／Ｌ－Ｕを示す種別です。
     */
    public static final int SBT_SLU = 2;

    /**
     * Ｍ／Ｌ－Ｕを示す種別です。
     */
    public static final int SBT_MLU = 3;

    /**
     * ＦＵを示す種別です。
     */
    public static final int SBT_FU = 1;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] インスタンス生成不可です。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private XferUnitSbtConstants() {
    }
}
/*
 * $Log: XferUnitSbtConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */