package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 警報マスク状態フラグの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *           外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
public final class KeihoMskPosFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihoMskPosFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * マスク無し（表示対象）を表す定数です。
     */
    public static final int FLG_NOT_MSK = 0;

    /**
     * マスク中（表示しない）を表す定数です。
     */
    public static final int FLG_MSK = 1;

    /**
     * 中断（マスク中断し表示対象）を表す定数です。
     */
    public static final int FLG_SUSPEND = 2;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private KeihoMskPosFlgConstants() {

    }

}

/*
 * $Log: KeihoMskPosFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
