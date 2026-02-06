package jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants;

/**
 * <p>[概 要] ビル情報の確認警報更新フラグの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/19 v3_1-23 新規。
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 方 頴慧  初版
 */
public final class ConfirmAlmUpdFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlmUpdFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ビル確認警報更新フラグ初期値を表します。
     */
    public static final int INIT_FLG = 0;

    /**
     * ビル確認警報更新フラグ「更新有り」を表します。
     */
    public static final int UPDATE_FLG = 1;

    /**
     * ビル確認警報更新フラグ「確認済み」を表します。
     */
    public static final int CONFIRMED_FLG = 2;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private ConfirmAlmUpdFlgConstants() {

    }
}

/*
 * $Log: ConfirmAlmUpdFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */