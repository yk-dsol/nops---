package jp.co.ntt_f.ops.mediation.base.services.eis.monitoring;

import jp.co.ntt_f.ops.base.services.eis.stationedpath.client.AbstractStationedPathManager;
import jp.co.ntt_f.ops.base.services.eis.stationedpath.client.AbstractStationedPathManagerInitFin;

/**
 * <p>[概 要] 監視サーバ常駐パスクライアントマネージャの初期処理、および終了処理を
 *            定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class MonitoringStationedPathManagerInitFin
    extends AbstractStationedPathManagerInitFin
{

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitoringStationedPathManagerInitFin.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonitoringStationedPathManagerInitFin() {
    }

    /**
     * <p>[概 要] 監視サーバ常駐パスクライアントマネージャのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視サーバ常駐パスクライアントマネージャのインスタンス
     */
    protected AbstractStationedPathManager getManager() {
        return MonitoringStationedPathManager.getInstance();
    }

}

/*
 * $Log: MonitoringStationedPathManagerInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
