package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading;

import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.StrgbatInfoHeadBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.StrgbatInfoMessageBO;

/**
 * <p>[概 要] 初期ロード蓄電池情報電文のライターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public final class StrgbatCacheWriter extends AbstractAlarmCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StrgbatCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public StrgbatCacheWriter() {
    }

    /**
     * <p>[概 要] 蓄電池情報を警報キャッシュの設備運転状態情報に書き込みます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
     */
    public void writeCache(Object writeHelper) {
        // 蓄電池情報ヘッダリスト取得
        List strgbatInfoList = ((StrgbatInfoMessageBO) writeHelper).getBilInfoList();

        // 設備運転状態情報ライター生成
        EquipOpeStatCacheWriter equipWriter = new EquipOpeStatCacheWriter();

        // 蓄電池情報ヘッダリストの件数取得し、ループ
        int strgbatInfoCount = strgbatInfoList.size();
        for (int i = 0; i < strgbatInfoCount; i++) {
            // 蓄電池情報ヘッダオブジェクト取得
            StrgbatInfoHeadBO strgbatHeadBO = (StrgbatInfoHeadBO) strgbatInfoList.get(i);
            // 警報キャッシュのビルIDに該当するビル情報取得
            BillInfo billInfo = getBillInfo(strgbatHeadBO.getBillId());
            if (billInfo == null) {
                // ビル情報が存在していない場合
                billInfo = new BillInfo();
                // ビルID設定
                billInfo.setBillId(strgbatHeadBO.getBillId());
            }

            // 引数のオブジェクト配列生成
            Object[] params = new Object[2];
            // 引数配列に設備運転状態情報設定
            params[EquipOpeStatCacheWriter.IX_EQUIP_INFO]
                                       = billInfo.getEquipOpeStatInfoList();
            // 引数配列に蓄電池情報ヘッダリスト設定
            params[EquipOpeStatCacheWriter.IX_ENGSTRG_BO]
                                       = strgbatHeadBO.getDetailList();
            // 設備運転状態情報作成処理呼び出し
            equipWriter.writeCache(params);

            // 警報キャッシュにビル情報格納
            putBillInfo(billInfo.getBillId(), billInfo);
        }
    }

}

/*
 * $Log: StrgbatCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
