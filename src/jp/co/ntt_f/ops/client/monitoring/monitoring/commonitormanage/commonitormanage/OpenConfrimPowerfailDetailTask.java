package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor.PowerfailMonitorCP;


/**
 * <p>[概 要] 初期ロード終了通知電文を受信時に停電監視画面を起動させる為のクラスです。</p>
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
public final class OpenConfrimPowerfailDetailTask extends AbstractOpenConfirmPowerfailDetailTask {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpenConfrimPowerfailDetailTask.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpenConfrimPowerfailDetailTask() {
    }

    /**
     * <p>[概 要] 停電監視画面に表示させる対象となる警報を検索し
     *            見つかった場合停電監視画面間パラメータを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電監視画面間パラメータ、表示対象の警報が存在しない場合はnull
     * @throws AlarmCacheException 警報キャッシュI/O例外
     */
    protected PowerfailMonitorCP getDispTargetPowerfailCP() throws AlarmCacheException {
        // 停電監視画面に表示対象の警報を取得
        List rtnList = (List) AlarmCacheManager.getInstance().readCache(
                                                new ConfirmPowerfailDispCacheReader(), null);
        PowerfailMonitorCP cp = null;
        for (int i = 0; i < rtnList.size(); i++) {
            // 取得結果は1件のはずである
            cp = (PowerfailMonitorCP) rtnList.get(i);
            if (cp != null) {
                break;
            }
        }
        // 上記ループで取得できていない場合はnullをそのまま返す
        return cp;
    }
}

/*
 * $Log: OpenConfrimPowerfailDetailTask.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */