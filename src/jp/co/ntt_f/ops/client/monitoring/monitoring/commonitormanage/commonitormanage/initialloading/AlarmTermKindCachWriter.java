package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading;

import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmTermKindInfo;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.AlarmTermKindSetupInfoBO;

/**
 * <p>[概 要] 初期ロード警報･端子種別設定情報電文のライターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public final class AlarmTermKindCachWriter extends AbstractAlarmCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmTermKindCachWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmTermKindCachWriter() {
    }

    /**
     * <p>[概 要] 警報キャッシュの警報･端子種別設定情報に書き込みます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
     */
    public void writeCache(Object writeHelper) {
        // 警報･端子種別設定情報電文にキャスト
        AlarmTermKindSetupInfoBO termKindBO = (AlarmTermKindSetupInfoBO) writeHelper;

        // 警報キャッシュの警報･端子種別設定情報取得
        AlarmTermKindInfo termKindInfo = getAlarmTermKindInfo();

        // SMJ設定有無設定
        termKindInfo.setSmjFlg(termKindBO.getSmjFlg());
        // MJ設定有無設定
        termKindInfo.setMjFlg(termKindBO.getMjFlg());
        // 通信異常設定有無設定
        termKindInfo.setCommTroubleFlg(termKindBO.getCommTroubleFlg());
        // 停電設定有無設定
        termKindInfo.setPowerFailureFlg(termKindBO.getPowerFailureFlg());
        // MN設定有無設定
        termKindInfo.setMnFlg(termKindBO.getMnFlg());
        // ST設定有無設定
        termKindInfo.setStFlg(termKindBO.getStFlg());
        // DT設定有無設定
        termKindInfo.setDtFlg(termKindBO.getDtFlg());
        // DI設定有無設定
        termKindInfo.setDiFlg(termKindBO.getDiFlg());
        // US設定有無設定
        termKindInfo.setUsFlg(termKindBO.getUsFlg());
        // RE試験中設定有無設定
        termKindInfo.setReTestingFlg(termKindBO.getReTestingFlg());
        // 蓄電池放電設定有無設定
        termKindInfo.setBatteryDischargeFlg(termKindBO.getBatteryDischargeFlg());
        // 蓄電池充電設定有無設定
        termKindInfo.setBatteryChargeFlg(termKindBO.getBatteryChargeFlg());
        // エンジン運転設定有無設定
        termKindInfo.setEngineOperationFlg(termKindBO.getEngineOperationFlg());
        // エンジン故障設定有無設定
        termKindInfo.setEngineTroubleFlg(termKindBO.getEngineTroubleFlg());
        // 劣化判定試験設定有無設定
        termKindInfo.setLostJudgeTestFlg(termKindBO.getRekkaTestFlg());
    }

}

/*
 * $Log: AlarmTermKindCachWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
