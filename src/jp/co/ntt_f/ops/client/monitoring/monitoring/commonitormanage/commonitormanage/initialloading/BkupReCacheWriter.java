package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading;

import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.BkupREInfoBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.BkupREInfoMessageBO;

/**
 * <p>[概 要] 初期ロード簡易RE情報電文のライターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public final class BkupReCacheWriter extends AbstractAlarmCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupReCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BkupReCacheWriter() {
    }

    /**
     * <p>[概 要] 簡易RE情報を警報キャッシュのビル情報に書き込みます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
     */
    public void writeCache(Object writeHelper) {
        // 簡易RE情報リスト取得
        List bkupReInfoList = ((BkupREInfoMessageBO) writeHelper).getBilInfoList();

        // 簡易RE情報リストの件数取得し、ループ
        int bkupReInfoCount = bkupReInfoList.size();
        for (int i = 0; i < bkupReInfoCount; i++) {
            // 簡易RE情報オブジェクト取得
            BkupREInfoBO bkupReBO = (BkupREInfoBO) bkupReInfoList.get(i);
            // 警報キャッシュのビルIDに該当するビル情報取得
            BillInfo billInfo = getBillInfo(bkupReBO.getBillId());
            if (billInfo == null) {
                // ビル情報が存在していない場合
                billInfo = new BillInfo();
                // ビルID設定
                billInfo.setBillId(bkupReBO.getBillId());
            }

            // 簡易RE有無設定
            billInfo.setBkupREFlag(bkupReBO.getBkupREFlag());
            // 警報キャッシュにビル情報格納
            putBillInfo(billInfo.getBillId(), billInfo);
        }
    }

}

/*
 * $Log: BkupReCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
