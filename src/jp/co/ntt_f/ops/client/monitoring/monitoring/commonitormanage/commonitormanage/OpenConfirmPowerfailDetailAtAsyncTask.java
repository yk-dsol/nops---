package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor.IPowerfailMonitorCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor.PowerfailMonitorCP;

/**
 * <p>[概 要] 非同期ビル停電管理電文を受信時に停電監視画面を起動させる為のクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/17 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/17 金 鍾煥 初版
 */
public final class OpenConfirmPowerfailDetailAtAsyncTask extends AbstractOpenConfirmPowerfailDetailTask {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpenConfirmPowerfailDetailAtAsyncTask.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpenConfirmPowerfailDetailAtAsyncTask() {
    }

    /**
     * <p>[概 要] 非同期ビル停電管理電文を受信時の表示対象となったビル情報を
     *            停電監視画面間パラメータに設定し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電監視画面間パラメータ
     */
    protected PowerfailMonitorCP getDispTargetPowerfailCP() {
        // 停電監視画面間パラメータ
    	PowerfailMonitorCP cp = new PowerfailMonitorCP();
    	// 表示区分を設定
    	cp.setType(IPowerfailMonitorCP.TYPE_MONITOR);

        return cp;
    }
}

/*
 * $Log: OpenConfirmPowerfailDetailAtAsyncTask.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
