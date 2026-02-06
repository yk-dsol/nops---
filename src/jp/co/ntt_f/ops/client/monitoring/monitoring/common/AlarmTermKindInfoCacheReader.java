package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheReader;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmTermKindInfo;

/**
 * <p>[概 要] 警報キャッシュの警報・端子種別設定情報参照処理クラスです。</p>
 * <p>[詳 細] 初期ロード電文受信の際に使用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 */
public final class AlarmTermKindInfoCacheReader extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmTermKindInfoCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmTermKindInfoCacheReader() {
    }

    /**
     * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
     * <p>[詳 細] 警報キャッシュから警報・端子種別設定情報を取得し、取得した
     *            データを各監視画面で使用する警報・端子種別設定情報のコレクションに格納して返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @return 警報キャッシュから読み取った情報を格納したコレクション
     */
    public Collection readCache(Object readHelper) {

        // 警報キャッシュから読み取った情報を格納するリスト
        List bufferAlarmTermInfoList = new ArrayList();

        // 共通の警報・端子種別設定情報を取得
        CommonAlarmTermKindInfo comAlarmTermInfo = CommonAlarmTermKindInfo.getInstance();

        // 警報キャッシュから警報・端子種別設定情報を取得
        AlarmTermKindInfo alarmTermInfo = this.getAlarmTermKindInfo();

        // 共通の警報・端子種別設定情報へ警報キャッシュからの警報・端子種別設定情報を設定
        // SMJ設定有無を設定
        comAlarmTermInfo.setSmjFlg(alarmTermInfo.isSmjFlg());
        // MJ設定有無を設定
        comAlarmTermInfo.setMjFlg(alarmTermInfo.isMjFlg());
        // 通信異常設定有無を設定
        comAlarmTermInfo.setCommTroubleFlg(alarmTermInfo.isCommTroubleFlg());
        // 停電設定有無を設定
        comAlarmTermInfo.setPowerFailureFlg(alarmTermInfo.isPowerFailureFlg());
        // MN設定有無を設定
        comAlarmTermInfo.setMnFlg(alarmTermInfo.isMnFlg());
        // ST設定有無を設定
        comAlarmTermInfo.setStFlg(alarmTermInfo.isStFlg());
        // DT設定有無を設定
        comAlarmTermInfo.setDtFlg(alarmTermInfo.isDtFlg());
        // DI設定有無を設定
        comAlarmTermInfo.setDiFlg(alarmTermInfo.isDiFlg());
        // US設定有無を設定
        comAlarmTermInfo.setUsFlg(alarmTermInfo.isUsFlg());
        // RE試験中設定有無を設定
        comAlarmTermInfo.setReTestingFlg(alarmTermInfo.isReTestingFlg());
        // 蓄電池充電有無を設定
        comAlarmTermInfo.setBatteryChargeFlg(alarmTermInfo.isBatteryChargeFlg());
        // 蓄電池放電設定有無を設定
        comAlarmTermInfo.setBatteryDischargeFlg(alarmTermInfo.isBatteryDischargeFlg());
        // エンジン運転設定有無を設定
        comAlarmTermInfo.setEngineOperationFlg(alarmTermInfo.isEngineOperationFlg());
        // エンジン故障設定有無を設定
        comAlarmTermInfo.setEngineTroubleFlg(alarmTermInfo.isEngineTroubleFlg());
        // 劣化判定試験設定有無を設定
        comAlarmTermInfo.setLostJudgeTestFlg(alarmTermInfo.isLostJudgeTestFlg());


        // 各監視画面で使用する警報・端子種別設定情報を追加
        bufferAlarmTermInfoList.add(comAlarmTermInfo);

        return bufferAlarmTermInfoList;
    }

}

/*
 * $Log: AlarmTermKindInfoCacheReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
