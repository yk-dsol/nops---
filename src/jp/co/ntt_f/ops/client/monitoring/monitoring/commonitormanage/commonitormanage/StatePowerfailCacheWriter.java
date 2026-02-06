package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.List;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.common.PowerfailBO;
import jp.co.ntt_f.ops.message.cs.common.PowerfailDetailBO;

/**
 * <p>[概 要] ビル停電管理状態変化電文のライターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/23 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/23 金 鍾煥 初版
 * @author 2007/03/14 金 鍾煥 CW22-0164SI対応
 */
public final class StatePowerfailCacheWriter extends AbstractPowerfailCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StatePowerfailCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    // CW22-0164SI 削除開始
    ///**
    // * ビル停電管理状態変化電文受信時に停電監視画面を起動する処理クラスです。
    // */
    //private OpenConfirmPowerfailDetailAtAsyncTask openConfirmTask = null;
    // CW22-0164SI 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public StatePowerfailCacheWriter() {
    }


    /**
     * <p>[概 要] ビル停電管理情報を警報キャッシュに書き込みます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param writeHelper 非同期ビル停電管理電文
     */
    public void writeCache(Object writeHelper) {

        // ビル停電管理電文にキャスト
        PowerfailBO powerfailBO = (PowerfailBO) writeHelper;
        // ビル情報取得
        BillInfo billInfo = getBillInfo(powerfailBO.getBillId());
        if (billInfo == null) {
            // 処理終了
            return;
        }

        // ビル停電管理詳細情報リスト取得
        List powerfailList = powerfailBO.getDetailList();

        // ビル停電管理詳細情報数分ループ
        int powerfailCount = powerfailList.size();
        for (int i = 0; i < powerfailCount; i++) {
            // ビル停電管理詳細情報取得
            PowerfailDetailBO powerfailDetailBO = (PowerfailDetailBO) powerfailList.get(i);

                //-------------------------------------
                // ビル停電管理詳細情報毎の書き込み処理
                //-------------------------------------
                doWriteProcess(billInfo, powerfailDetailBO);

        }

        // CW22-0164SI 削除開始
        //// 停電監視画面起動処理依頼
        //if (this.openConfirmTask != null) {
        //    MonitoringScreenManager.getInstance().requestTask(this.openConfirmTask);
        //}
        // CW22-0164SI 削除終了
    }

    /**
     * <p>[概 要] ビル停電管理詳細情報毎の書き込み処理を行います。</p>
     * <p>[詳 細] 非同期停電電文に特化した処理です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo 警報キャッシュのビル情報
     * @param powerfailDetailBO ビル停電管理電文・ビル停電管理詳細情報
     */
    protected void doWriteProcess(BillInfo billInfo,
            PowerfailDetailBO powerfailDetailBO) {
        // ビル停電管理情報オブジェクト定義
        PowerfailInfo powerfailInfo = null;

        // 警報キャッシュから監視装置IDに該当するビル停電管理情報取得
        powerfailInfo = billInfo.findPowerfailInfoAt(powerfailDetailBO.getKansiId());

        // ビル停電管理情報が無い場合はそのまま終了
        if (powerfailInfo == null) {
            return;
        }

        // ビル停電管理状態変化情報警報キャッシュ更新
        writeStateChangePowerfailInfo(powerfailInfo, powerfailDetailBO);
    }

    /**
     * <p>[概 要] ビル停電管理状態変化情報警報キャッシュ更新</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param powerfailInfo 警報キャッシュのビル情報・ビル停電管理情報
     * @param powerfailDetailBO ビル停電管理電文・ビル停電管理詳細情報
     */
    protected void writeStateChangePowerfailInfo(PowerfailInfo powerfailInfo, PowerfailDetailBO powerfailDetailBO) {
        // ビル停電管理電文・ビル停電管理詳細オブジェクト・Ｍ系異常が論理NULLでは無い場合
        if (powerfailDetailBO.getMTroublecFlg() != NullValueConstants.INT_NULL) {
            powerfailInfo.setMTroublecFlg(powerfailDetailBO.getMTroublecFlg());

            // CW22-0164SI 削除開始
            //if (this.openConfirmTask == null) {
            //    openConfirmTask = new OpenConfirmPowerfailDetailAtAsyncTask();
            //}
            // CW22-0164SI 削除終了
        }
    }
}

/*
 * $Log: StatePowerfailCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
