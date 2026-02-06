package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading;

import java.util.List;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.DeleteBuildingRequestBO;

/**
 * <p>[概 要] 初期ロードビル削除要求電文コピーです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/03 v3_1-23　初版。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 方 頴慧　v3_1-23 初版
 */
public final class BillDeleteCopyCacheWriter extends AbstractAlarmCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BillDeleteCopyCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 退避警報情報です。
     */
    private DelBilCopyInfo newDelBilCopyInfo = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param delBilCopyInfo  退避警報
     */
    public BillDeleteCopyCacheWriter(DelBilCopyInfo delBilCopyInfo) {
        this.newDelBilCopyInfo = delBilCopyInfo;
    }

    /**
     * <p>[概 要] 警報キャッシュのビル情報をコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
     */
    public void writeCache(Object writeHelper) {
        // ビル削除要求電文にキャスト
        DeleteBuildingRequestBO billBO = (DeleteBuildingRequestBO) writeHelper;
        // 削除ビル情報リスト取得
        List deleteBillList = billBO.getDelBuildingList();

        if (deleteBillList != null) {
            //削除ビルID設定
            newDelBilCopyInfo.setBillDeleteId((String)deleteBillList.get(0));
            //マップに格納された削除ビル情報取得
            BillInfo delBillInfo = getBillInfo((String) deleteBillList.get(0));
            //退避情報マップに削除ビル情報格納する
            newDelBilCopyInfo.setBillDeleteCopyInfo(delBillInfo);
        }
    }
}

/*
 * $Log: BillDeleteCopyCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
