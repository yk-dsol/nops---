package jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants;

/**
 * <p>[概 要] 警報キャッシュビル停電管理情報の自動復旧識別の定数クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/17 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/03/05 金 鍾煥 初版
 */
public final class AutoRestConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRestConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 自動復旧判断前。
     */
    public static final int AUTOREST_BEFORE = 0;

    /**
     * 自動復旧なし。
     */
    public static final int AUTOREST_NO_EXIST = 1;

    /**
     * 自動復旧あり。
     */
    public static final int AUTOREST_EXIST = 2;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private AutoRestConstants() {
    }

}


/*
 * $Log: AutoRestConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
