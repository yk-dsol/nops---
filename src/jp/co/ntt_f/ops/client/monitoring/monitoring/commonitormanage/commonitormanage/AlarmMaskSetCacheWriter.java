package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.common.constants.KeihoMskSetupFlgConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.cs.common.StatChgBO;

/**
 * <p>[概 要] 警報マスク設定ライタークラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梶村 健太
 */
final class AlarmMaskSetCacheWriter extends AbstractBillCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskSetCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AlarmMaskSetCacheWriter() {

    }

    /**
     * <p>[概 要] 警報マスク設定警報を警報キャッシュに書き込みます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
     */
    public void writeCache(Object writeHelper) {

        // 警報ヘッダ電文にキャスト
        AlarmBO alarmBO = (AlarmBO) writeHelper;

        // マップに格納されたビル情報取得
        BillInfo billInfo = getBillInfo(alarmBO.getBillId());
        if (billInfo == null) {
            // ビル情報が存在しない場合
            billInfo = new BillInfo();
        }
        // ビル情報書き込み処理呼び出し
        writeBillInfo(billInfo, alarmBO);

        // 状態変化個別オブジェクトリスト取得
        List alarmList = alarmBO.getDetailList();
        // 警報マスク設定フラグカウント
        int keihoMskSetupFlgCnt = 0;

        // 状態変化数分ループ
        for (Iterator ite = alarmList.iterator(); ite.hasNext();) {
            // 共有警報個別オブジェクト取得
            StatChgBO statChgBO = (StatChgBO) ite.next();

            // 警報マスク設定フラグ判定
            switch (statChgBO.getKeihoMskSetupFlg()) {

                case KeihoMskSetupFlgConstants.START:
                    // 開始の場合
                    // 警報マスク設定フラグ加算
                    keihoMskSetupFlgCnt++;

                    break;

                case KeihoMskSetupFlgConstants.CANCEL:
                    // 解除の場合
                    // 警報マスク設定フラグ減算
                    keihoMskSetupFlgCnt--;

                    break;

                default:
                    break;

            }

        }

        // ビル警報・警報マスク設定フラグ設定
        billInfo.setKeihoMskSetupFlg(billInfo.getKeihoMskSetupFlg() + keihoMskSetupFlgCnt);

        // 警報キャッシュにビル情報を格納
        AlarmCache.getInstance().putBillInfo(billInfo.getBillId(), billInfo);

    }

}

/*
 * $Log: AlarmMaskSetCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
