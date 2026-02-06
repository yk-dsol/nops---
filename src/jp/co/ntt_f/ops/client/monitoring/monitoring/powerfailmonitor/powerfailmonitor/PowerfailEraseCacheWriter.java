package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.PowerfailInfo;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailerase.PowerfailEraseDetailBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 停電消去処理のライターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 */
public final class PowerfailEraseCacheWriter extends AbstractAlarmCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailEraseCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(PowerfailEraseCacheWriter.class);

    /**
     * <p>[概 要] 警報消去処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗したことを示す例外
     */
    public void writeCache(Object writeHelper) throws AlarmCacheException {

        List bilList = (List) writeHelper;
        int bilListCount = bilList.size();
        for (int i = 0; i < bilListCount; i++) {

            PowerfailEraseDetailBO powerfailEraseBo = (PowerfailEraseDetailBO) bilList.get(i);
            BillInfo billInfo = getBillInfo(powerfailEraseBo.getBillId());
            if (billInfo == null) {
                // ビル情報が存在していなかった場合
                if (MHH.isDebug()) {
                    MHH.debug("ビル情報無し【ビルＩＤ：" + powerfailEraseBo.getBillId() + "】");
                }
                continue;
            }

            // ビル停電管理情報の取得
            PowerfailInfo powerfailInfo = billInfo.findPowerfailInfoAt(powerfailEraseBo.getSotiId());
            if (powerfailInfo == null) {
                // ビル停電管理情報が存在していなかった場合
                if (MHH.isDebug()) {
                    MHH.debug("停電情報無し【監視装置ＩＤ：" + powerfailEraseBo.getSotiId() + "】");
                }
                continue;
            }

            // ビル停電管理情報の削除
            if ((powerfailEraseBo.getSaiTkeihoHatId() != NullValueConstants.LONG_NULL)
                    && (powerfailEraseBo.getSaiTkeihoHatId() == powerfailInfo.getLatestGenId())) {
                // 最新発生警報IDが一致した場合

                // ビル停電管理情報を削除
                billInfo.removePowerfailInfoAt(powerfailInfo);
            }
        }
    }
}

/*
 * $Log: PowerfailEraseCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
