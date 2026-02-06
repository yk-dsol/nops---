package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor.IPowerfailMonitorCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor.PowerfailMonitorCP;

/**
 * <p>[概 要] 停電監視画面に自動表示しなければいけない警報を持つビル情報を検索し取得します。</p>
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
final class ConfirmPowerfailDispCacheReader extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmPowerfailDispCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    ConfirmPowerfailDispCacheReader() {
    }

    /**
     * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
     * <p>[詳 細] 停電（発生）件数、または停電（復旧）件数が1件でも存在するビル情報がある場合
     *            停電監視画面のクラス間パラメータに格納して返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @return 停電監視画面のクラス間パラメータを1件のみ格納したリスト 表示するビルが無い場合はサイズ0のリスト
     */
    public Collection readCache(Object readHelper) {

        // 停電監視画面クラス間パラメータ
    	PowerfailMonitorCP cp = null;

        // 全ビル情報のリストを取得
        List billInfoList = getBillInfoList();
        List rtnList = new ArrayList();

        // ビル情報の件数分ループ
        int billListCount = billInfoList.size();
        for (int i = 0; i < billListCount; i++) {
            // ビル情報取得
            BillInfo billInfo = (BillInfo) billInfoList.get(i);
            // 未確認警報情報取得
            UnconfirmedArmInfo unconfirmedArmInfo = billInfo.getUnconfirmedArmInfo();
            // 停電（発生）件数、または停電（復旧）件数が1件でも存在する場合
            if ((unconfirmedArmInfo.getPowerfailGenCnt() > 0)
            		|| (unconfirmedArmInfo.getPowerfailRestCnt() > 0)) {
                cp = new PowerfailMonitorCP();
            	// 表示区分を設定
            	cp.setType(IPowerfailMonitorCP.TYPE_MONITOR);
                rtnList.add(cp);
                break;
            }
        }
        return rtnList;
    }
}

/*
 * $Log: ConfirmPowerfailDispCacheReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
