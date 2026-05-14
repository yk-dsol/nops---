package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading;

import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.EquipOpeStatInfo;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.EngStrgbatInfoBO;

/**
 * <p>[概 要] 設備運転状態情報を作成します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2026/03/18 IV-V1-2-3 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2026/03/18 金 スヒョン IV-V1-2-3 変更
 */
final class EquipOpeStatCacheWriter extends AbstractAlarmCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipOpeStatCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * 引数の配列で設備運転状態情報を指すインデックスです。
     */
    static final int IX_EQUIP_INFO = 0;

    /**
     * 引数の配列でエンジン･蓄電池情報オブジェクトを指すインデックスです。
     */
    static final int IX_ENGSTRG_BO = 1;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected EquipOpeStatCacheWriter() {
    }

    /**
     * <p>[概 要] 警報キャッシュの設備運転状態情報に書き込みます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param writeHelper オブジェクトの配列 0番目:設備運転状態情報 1番目:エンジン･蓄電池情報のリスト
     */
    public void writeCache(Object writeHelper) {
        // 警報キャッシュビル情報の設備運転状態情報リストを取得
        List equipInfoList = (List) ((Object[]) writeHelper)[IX_EQUIP_INFO];
        // エンジン･蓄電池情報オブジェクトのリストを取得
        List engBOList = (List) ((Object[]) writeHelper)[IX_ENGSTRG_BO];

        // エンジン･蓄電池情報件数取得し、件数分ループ
        int engBoCount = engBOList.size();
        for (int i = 0; i < engBoCount; i++) {
            // エンジン･蓄電池情報オブジェクト取得
            EngStrgbatInfoBO engBO = (EngStrgbatInfoBO) engBOList.get(i);
            // 設備運転状態情報オブジェクト生成
            EquipOpeStatInfo equipInfo = new EquipOpeStatInfo();

            // 監視装置ID設定
            equipInfo.setSotiId(engBO.getSotiId());
            // エンジン･蓄電池CD設定
            equipInfo.setEngbatsbtCd(engBO.getEngbatsbtCd());
            // 装置状態設定
            equipInfo.setSouchiCond(engBO.getSouchiCond());
            // 運転可能日時設定
            equipInfo.setUntenDt(engBO.getUntenDt());
            // 運転可能初期時間設定
            equipInfo.setUntenImTm(engBO.getUntenImTm());
            // IV-V1-2-3 追加
            // 資産管理会社名設定
            equipInfo.setsSisnkaiNm(engBO.getSisnkaiNm());

            // 設備運転状態情報リストに格納
            equipInfoList.add(equipInfo);
        }
    }

}

/*
 * $Log: EquipOpeStatCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
