package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmAlmUpdFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractBillCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ビル確認警報更新フラグ変更処理のライターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/02 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/02 方頴慧 v3_1-23 初版
 */
 public final class BillConfirmUpdateCacheWriter extends AbstractBillCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BillConfirmUpdateCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(BillConfirmUpdateCacheWriter.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BillConfirmUpdateCacheWriter() {
    }

    /**
     * <p>[概 要] ビル確認警報更新フラグ変更処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
     */
    public void writeCache(Object writeHelper) {

        String billId = (String) writeHelper;
        BillInfo billInfo = getBillInfo(billId);
        if (billInfo == null) {
            // ビル情報が存在していなかった場合
            if (MHH.isDebug()) {
                MHH.debug("ビル情報無し【ビルＩＤ：" + billId + "】");
            }
            // 直ちに処理終了し、以降の処理は行わない
            return;
        }
        //確認警報更新フラグを設定「2：変更無」
        billInfo.setConfirmUpdFlg(ConfirmAlmUpdFlgConstants.CONFIRMED_FLG);
    }
}

/*
 * $Log: BillConfirmUpdateCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
