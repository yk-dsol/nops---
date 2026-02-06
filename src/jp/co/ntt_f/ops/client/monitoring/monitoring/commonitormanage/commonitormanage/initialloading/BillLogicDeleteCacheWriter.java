package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading;

import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.BillDeleteFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
// CW22-0127 SI 追加開始
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.AutoRestConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.PowerfailInfo;
// CW22-0127 SI 追加終了
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.DeleteBuildingRequestBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 初期ロードビル削除要求電文のライターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 災害対策用端末ユーザ、情報表示端末ユーザ、お客様監視端末ユーザ、お客様ユーザの場合に使用します。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/19 CWK2-0002 PT2 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梶村 健太
 * @author 2006/05/19 梶村 健太 CWK2-0002 PT2 対応
 * @author 2007/03/09 金 鍾煥 CW22-0127 SI 対応
 */
public final class BillLogicDeleteCacheWriter extends AbstractAlarmCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BillLogicDeleteCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(BillLogicDeleteCacheWriter.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BillLogicDeleteCacheWriter() {
    }

    /**
     * <p>[概 要] 警報キャッシュのビル情報を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
     */
    public void writeCache(Object writeHelper) {
        // ビル削除要求電文にキャスト
        DeleteBuildingRequestBO billBO = (DeleteBuildingRequestBO) writeHelper;

        // 削除ビル情報リスト取得
        List deleteBillList = billBO.getDelBuildingList();

        // 削除ビル数取得
        int billCount = deleteBillList.size();
        for (int i = 0; i < billCount; i++) {

            // マップに格納されたビル情報取得
            BillInfo billInfo = getBillInfo((String) deleteBillList.get(i));
            if (billInfo == null) {
                // ビル情報が存在しない場合
                if (MHH.isDebug()) {
                    MHH.debug("ビル削除要求電文ビルＩＤ：" + (String) deleteBillList.get(i) + "は存在しません。");
                }
                continue;
            }

            // ビル削除中フラグに"削除中"を設定
            billInfo.setBillDeleteFlg(BillDeleteFlgConstants.DELETE_YES);
            if (MHH.isDebug()) {
                MHH.debug("論理削除中設定【ビルＩＤ：" + billInfo.getBillId() + "】");
            }

            // CWK2-0002 PT2 追加開始
            // ビル情報・入局状態クリア
            billInfo.setEnterStat(0);
            // ビル情報・警報マスク設定フラグクリア
            billInfo.setKeihoMskSetupFlg(0);
            // CWK2-0002 PT2 追加開始
            // ビル情報に紐付く設備運転状態情報リスト削除
            billInfo.removeEquipOpeStatInfoList();
            // ビルに紐付く全警報を論理削除
            billInfo.removeLogicAlarmInfoList();
            // ビル情報に紐付く発生中警報情報の共有警報カウントクリア
            billInfo.getUdgenAlarmInfo().clearComCnt();
            // ビル情報に紐付く発生中警報情報の地気端子種別の各項目をクリア
            billInfo.getUdgenAlarmInfo().clearTikitansi();

            // CW22-0127 SI 追加開始
            for (int j = 0; j < billInfo.getPowerfailInfoList().size(); j++) {
                PowerfailInfo powerfailInfo = (PowerfailInfo)billInfo.getPowerfailInfoList().get(j);
                powerfailInfo.setAutoRestFlg(AutoRestConstants.AUTOREST_BEFORE);
            }
            // CW22-0127 SI 追加終了
        }
    }
}

/*
 * $Log: BillLogicDeleteCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
