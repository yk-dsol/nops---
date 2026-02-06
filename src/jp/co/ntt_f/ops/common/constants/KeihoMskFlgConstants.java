package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 警報マスクフラグの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *           外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
public final class KeihoMskFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihoMskFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * "対象外"を表します。
     */
    public static final int OUT = 0;

    /**
     * "対象"を表します。
     */
    public static final int TARGET = 1;

    /**
     * "中断/中断する"を表します。
     */
    public static final int SUSPEND = 2;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private KeihoMskFlgConstants() {

    }

}

/*
 * $Log: KeihoMskFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
