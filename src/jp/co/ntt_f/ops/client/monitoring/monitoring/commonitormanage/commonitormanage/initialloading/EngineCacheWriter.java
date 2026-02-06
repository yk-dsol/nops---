package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading;

import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.common.constants.EngineFlgConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.EngInfoHeadBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.EngInfoMessageBO;

/**
 * <p>[概 要] 初期ロードエンジン情報電文のライターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public final class EngineCacheWriter extends AbstractAlarmCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EngineCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EngineCacheWriter() {
    }

    /**
     * <p>[概 要] エンジン情報を警報キャッシュの設備運転状態情報に書き込みます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
     */
    public void writeCache(Object writeHelper) {
        // エンジン情報ヘッダリスト取得
        List engInfoList = ((EngInfoMessageBO) writeHelper).getBilInfoList();

        // 設備運転状態情報ライター生成
        EquipOpeStatCacheWriter equipWriter = new EquipOpeStatCacheWriter();

        // エンジン情報ヘッダリストの件数取得し、ループ
        int engInfoCount = engInfoList.size();
        for (int i = 0; i < engInfoCount; i++) {
            // エンジン情報ヘッダオブジェクト取得
            EngInfoHeadBO engHeadBO = (EngInfoHeadBO) engInfoList.get(i);

            // ビル情報取得
            BillInfo billInfo = getBillInfo(engHeadBO.getBillId());
            if (billInfo == null) {
                // ビル情報が存在していない場合
                billInfo = new BillInfo();
                // ビルID設定
                billInfo.setBillId(engHeadBO.getBillId());
            }

            // エンジン有無設定処理
            if (!engHeadBO.getShareFlag()) {
                // 共有有無が共有無しの場合

                if (!engHeadBO.getEngineFlag()) {
                    // エンジン有無が無しの場合

                    // ｢エンジン無し｣を設定
                    billInfo.setEngFlag(EngineFlgConstants.NONE);
                } else {
                    // エンジン有無が有りの場合

                    // ｢エンジン有り｣を設定
                    billInfo.setEngFlag(EngineFlgConstants.EXIST);

                    // 引数のオブジェクト配列生成
                    Object[] params = new Object[2];
                    // 引数配列に設備運転状態情報設定
                    params[EquipOpeStatCacheWriter.IX_EQUIP_INFO]
                                               = billInfo.getEquipOpeStatInfoList();
                    // 引数配列に蓄電池情報ヘッダリスト設定
                    params[EquipOpeStatCacheWriter.IX_ENGSTRG_BO]
                                               = engHeadBO.getDetailList();
                    // 設備運転状態情報作成処理呼び出し
                    equipWriter.writeCache(params);
                }
            } else {
                // 共有有無が共有有りの場合

                if (!engHeadBO.getEngineFlag()) {
                    // エンジン情報リストが無しの場合

                    // エンジン無(共有)を設定
                    billInfo.setEngFlag(EngineFlgConstants.NONE_COMMON);
                } else {
                    // エンジン情報が存在する場合

                    // エンジン有り(共有)を設定
                    billInfo.setEngFlag(EngineFlgConstants.EXIST_COMMON);

                    // 引数のオブジェクト配列生成
                    Object[] params = new Object[2];
                    // 引数配列に設備運転状態情報設定
                    params[EquipOpeStatCacheWriter.IX_EQUIP_INFO]
                                               = billInfo.getEquipOpeStatInfoList();
                    // 引数配列に蓄電池情報ヘッダリスト設定
                    params[EquipOpeStatCacheWriter.IX_ENGSTRG_BO]
                                               = engHeadBO.getDetailList();
                    // 設備運転状態情報作成処理呼び出し
                    equipWriter.writeCache(params);
                }
            }
            // 警報キャッシュにビル情報格納
            putBillInfo(billInfo.getBillId(), billInfo);
        }
    }

}

/*
 * $Log: EngineCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
