package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 監視画面業務で使用する電文の処理結果の定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/6 CWK2-0225 PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 * @author 2006/3/6 橋本 浩一 CWK2-0225 PT バグ修正
 */
public final class MonitoringProcessResultConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitoringProcessResultConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 既に多発警報マスク設定がされている状態です。
     */
    public static final String ALREADY_SET  = "9001";

    /**
     * 該当ビルでは停電警報が既に復旧し、停電情報が取得できない状態です。
     */
    public static final String POWER_NO_DATA_FOUND  = "9002";

    /**
     * マスク解除は既にされている状態です。
     */
    public static final String MASK_NO_DATA_FOUND  = "9003";

    /**
     * 激甚状態です。
     */
    public static final String OPC_SVRE_FLAG  = "9004";

    // CWK2-0225 PT 追加開始
    /**
     * 全国端末で該当データ無しです。
     */
    public static final String ALL_TERM_NO_DATA_FOUND  = "9005";
    // CWK2-0225 PT 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private MonitoringProcessResultConstants() {
    }

}


/*
 * $Log: MonitoringProcessResultConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */