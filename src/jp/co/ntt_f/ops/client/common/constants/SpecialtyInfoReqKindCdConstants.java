package jp.co.ntt_f.ops.client.common.constants;

/**
 * <p>[概 要] 特異情報表示機能要求種別の定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/14 v3_2-365 新規。
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 方 頴慧  初版
 */
public final class SpecialtyInfoReqKindCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SpecialtyInfoReqKindCdConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ビル指定を表します。
     */
    public static final String BILL_REQCD = "1";

    /**
     * 監視装置指定を表します。
     */
    public static final String EQUIP_REQCD = "2";

    /**
     * 警報指定を表します。
     */
    public static final String KEIHO_REQCD = "3";

    /**
     * ビル（停電）指定を表します。
     */
    public static final String POWERFAIL_REQCD = "4";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SpecialtyInfoReqKindCdConstants() {

    }
}

/*
 * $Log: SpecialtyInfoReqKindCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */