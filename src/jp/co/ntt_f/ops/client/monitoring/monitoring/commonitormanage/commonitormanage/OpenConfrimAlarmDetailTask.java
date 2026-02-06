package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailCP;


/**
 * <p>[概 要] ワーカースレッドで警報キャッシュの全ビルの全警報を検索し警報確認詳細画面を起動させる為のクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public final class OpenConfrimAlarmDetailTask extends AbstractOpenConfrimAlarmDetailTask {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpenConfrimAlarmDetailTask.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpenConfrimAlarmDetailTask() {
    }

    /**
     * <p>[概 要] 警報確認詳細に表示させる対象となる警報を持つビル情報を
     *            警報確認詳細画面間パラメータに格納し返します。</p>
     * <p>[詳 細] 警報キャッシュの全ビルの全警報から警報確認詳細画面に表示対象となる警報を
     *            検索し、その警報を持つビル情報を警報確認詳細画面間パラメータに格納し返す処理を実装します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報確認詳細画面間パラメータ、表示対象の警報が存在しない場合はnull
     * @throws AlarmCacheException 警報キャッシュI/O例外
     */
    protected ConfirmAlarmDetailCP getDispTargetAlarmCP() throws AlarmCacheException {
        // 警報確認詳細画面に表示対象の警報を取得
        List rtnList = (List) AlarmCacheManager.getInstance().readCache(
                                                new ConfirmAlarmDispCacheReader(), null);
        ConfirmAlarmDetailCP cp = null;
        for (int i = 0; i < rtnList.size(); i++) {
            // 取得結果は1件のはずである
            cp = (ConfirmAlarmDetailCP) rtnList.get(i);
        }
        // 上記ループで取得できていない場合はnullをそのまま返す
        return cp;
    }
}

/*
 * $Log: OpenConfrimAlarmDetailTask.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */