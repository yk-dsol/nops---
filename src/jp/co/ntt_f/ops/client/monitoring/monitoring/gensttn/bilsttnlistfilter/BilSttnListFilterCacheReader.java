package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttnlistfilter;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AsyncEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.CommonAlarmEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.KeihoMskChangeEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.ManyAlrmMskSetEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.ManyAlrmMskUnLockEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.StateChangeEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheReader;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.EquipOpeStatInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.IAlarmInfoFinder;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.UdgenAlarmInfo;
import jp.co.ntt_f.ops.common.constants.EngBatSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;

/**
 * <p>[概 要] ビル状況一覧フィルタ機能で使用する警報キャッシュの参照処理です。</p>
 * <p>[詳 細] 初期表示または非同期警報または状態変化警報または
 *            共有警報または多発マスク解除通知受信の際に使用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2005/12/19 CWK2-0334 PT 対応。
 *            2006/09/26 CWK2-0119 MA 対応。
 *            2007/04/6  CW22-0255SI バグ修正
 *            2007/09/20  v3_1-99 変更
 *            2026/02/09 IV-V1-2-3 変更</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 * @author 2006/09/26 原口 雅則 CWK2-0119 MA 対応
 * @author 2007/04/6 田中 久夫 CW22-0255SI バグ修正
 * @author 2007/09/20 方 頴慧 v3_1-99 変更
 * @author 2026/02/09 金 スヒョン IV-V1-2-3 変更
 */
final class BilSttnListFilterCacheReader extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnListFilterCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    BilSttnListFilterCacheReader() {
    }

    /**
     * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
     * <p>[詳 細] 警報キャッシュからビル状況一覧フィルタ機能で必要となるデータを取得し、取得した
     *            データをビル状況一覧フィルタ機能で使用する警報情報のコレクションに格納して返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW22-0255SI バグ修正</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @return 警報キャッシュから読み取った情報を格納したコレクション
     */
    public Collection readCache(Object readHelper) {

        // イベントパラメータ情報のビルＩＤ
        String billId = null;

        // パラメータ情報が非同期警報受信通知イベントの場合
        if (readHelper instanceof AsyncEventParameters) {

            billId = ((AsyncEventParameters)readHelper).getBillId();
        // パラメータ情報が状態変化警報受信通知イベントの場合
        } else if (readHelper instanceof StateChangeEventParameters) {

            billId = ((StateChangeEventParameters)readHelper).getBillId();
        // パラメータ情報が多発マスク設定イベントの場合
        } else if (readHelper instanceof ManyAlrmMskSetEventParameters) {

            billId = ((ManyAlrmMskSetEventParameters)readHelper).getBillId();
        // パラメータ情報が多発マスク解除イベントの場合
        } else if (readHelper instanceof ManyAlrmMskUnLockEventParameters) {

            billId = ((ManyAlrmMskUnLockEventParameters)readHelper).getBillId();
        // パラメータ情報が共有警報イベントの場合
        } else if (readHelper instanceof CommonAlarmEventParameters) {

            billId = ((CommonAlarmEventParameters)readHelper).getBillId();
        // パラメータ情報が警報マスク設定フラグ変更イベントの場合
        } else if (readHelper instanceof KeihoMskChangeEventParameters) {

            billId = ((KeihoMskChangeEventParameters)readHelper).getBillId();
        }

        // 警報キャッシュから読み取った情報を格納するリスト
        List bufferAlarmInfoList = new ArrayList();

        // ビル情報を格納するリスト
        List billInfoList;

        // 非同期警報受信通知イベントのパラメータ情報がない場合
        if (readHelper == null) {

            // 全てのビル情報を格納するリストを取得
            billInfoList = this.getBillInfoList();
        } else {

            // ビル情報を格納するリストを初期化
            billInfoList = new ArrayList();
            // 指定されたビルIDに関連するビル情報を取得
            billInfoList.add(this.getBillInfo(billId));
        }

        // 現在時刻のlong値を取得
        long nowDateGetTime = System.currentTimeMillis();

        // ビル情報のサイズ
        int billInfoListCount = billInfoList.size();
        for (int i = 0; i < billInfoListCount; i++) {

            BillInfo billInfo = (BillInfo) billInfoList.get(i);
            // ビル情報がnullでない場合
            if (billInfo != null) {

                // ビル情報の発生中警報情報を取得
                UdgenAlarmInfo udgenAlarmInfo = billInfo.getUdgenAlarmInfo();

                // 入局状態が0件より下かつ
                // 警報マスク設定フラグが0件以下かつ
                // 発生中警報情報に警報がない場合
                if (billInfo.getEnterStat() <= 0
                        && (billInfo.getKeihoMskSetupFlg() <= 0
                                || ClientCommonInfo.getInstance().isCustomerUser())
                        && !udgenAlarmInfo.isExists()) {

                    // 警報情報は取得しない
                    continue;
                }
                
                // ビル状況一覧フィルタ機能で使用する警報情報を生成
                BilSttnListFilterAlarmInfo bilSttnListAlarmInfo = new BilSttnListFilterAlarmInfo();

                // 現在時刻を設定
                bilSttnListAlarmInfo.setPresentMilliSecond(nowDateGetTime);
                // ビル情報のビルＩＤ
                bilSttnListAlarmInfo.setBillId(billInfo.getBillId());
                // ビル情報のブロック支店ＣＤ
                bilSttnListAlarmInfo.setSitenCd(billInfo.getSitenCd());
                // ビル情報のブロック支店名称
                bilSttnListAlarmInfo.setSitenNm(billInfo.getSitenNm());
                // ビル情報の県域支店ＣＤ
                bilSttnListAlarmInfo.setEigyoCd(billInfo.getEigyoCd());
                // ビル情報の県域支店名称
                bilSttnListAlarmInfo.setEigyoNm(billInfo.getEigyoNm());
                // ビル情報のサービスセンタＣＤ
                bilSttnListAlarmInfo.setScCd(billInfo.getScCd());
                // ビル情報のサービスセンタ名称
                bilSttnListAlarmInfo.setScNm(billInfo.getScNm());
                // ビル情報のビルランクＣＤ
                bilSttnListAlarmInfo.setBlrankCd(billInfo.getBlrankCd());
                // ビル情報のビルランク記号
                bilSttnListAlarmInfo.setBillRk(billInfo.getBillRk());
                // ビル情報のビル名称
                bilSttnListAlarmInfo.setBillNm(billInfo.getBillNm());
                // ビル情報のビル読み仮名
                bilSttnListAlarmInfo.setBillKnm(billInfo.getBillKnm());
                // ビル情報の監視資産管理会社ＣＤ
                bilSttnListAlarmInfo.setKSisnkaiCd(billInfo.getKSisnkaiCd());
                // ビル情報の監視資産管理会社名称
                bilSttnListAlarmInfo.setKSisnkaiNm(billInfo.getKSisnkaiNm());
                // ビル情報の入局状態
                bilSttnListAlarmInfo.setEnterStat(billInfo.getEnterStat());
                // ビル情報の特定作業中フラグ
                bilSttnListAlarmInfo.setTokuteiOnFlg(billInfo.getTokuteiOnFlg());
                // エンジン有無
                bilSttnListAlarmInfo.setEngFlag(billInfo.getEngFlag());
                // ビル情報の簡易ＲＥ有無
                bilSttnListAlarmInfo.setBkupREFlag(billInfo.getBkupREFlag());
                // ビル情報の警報マスク設定フラグ
                bilSttnListAlarmInfo.setKeihoMskSetupFlg(billInfo.getKeihoMskSetupFlg());
                // IV-V1-2-3 追加行
                // ビル特異情報有無フラグ
                bilSttnListAlarmInfo.setBillTokuiFlg(billInfo.getBilTokuInfoFlg());
                
                // 発生中警報情報のＳＭＪ（Ｍ系）
                bilSttnListAlarmInfo.setSmjMnCnt(udgenAlarmInfo.getSmjMnCnt());
                // 発生中警報情報のＳＭＪ（Ｂ系）
                bilSttnListAlarmInfo.setSmjBCnt(udgenAlarmInfo.getSmjBCnt());
                // 発生中警報情報のＭＪ（Ｍ系）
                bilSttnListAlarmInfo.setMjMnCnt(udgenAlarmInfo.getMjMnCnt());
                // 発生中警報情報のＭＪ（Ｂ系）
                bilSttnListAlarmInfo.setMjBCnt(udgenAlarmInfo.getMjBCnt());
                // 発生中警報情報のＭＮ（Ｍ系）
                bilSttnListAlarmInfo.setMnMnCnt(udgenAlarmInfo.getMnMnCnt());
                // 発生中警報情報のＭＮ（Ｂ系）
                bilSttnListAlarmInfo.setMnBCnt(udgenAlarmInfo.getMnBCnt());
                // 発生中警報情報の通信異常（Ｍ系）
                bilSttnListAlarmInfo.setCommTrblMnCnt(udgenAlarmInfo.getCommTrblMnCnt());
                // 発生中警報情報の通信異常（Ｂ系）
                bilSttnListAlarmInfo.setCommTrblBCnt(udgenAlarmInfo.getCommTrblBCnt());
                // 発生中警報情報の通信異常（共有）
                bilSttnListAlarmInfo.setCommTrblComCnt(udgenAlarmInfo.getCommTrblComCnt());
                // 発生中警報情報の停電（Ｍ系）
                bilSttnListAlarmInfo.setPowerFailMnCnt(udgenAlarmInfo.getPowerFailMnCnt());
                // 発生中警報情報の停電（Ｂ系）
                bilSttnListAlarmInfo.setPowerFailBCnt(udgenAlarmInfo.getPowerFailBCnt());
                // 発生中警報情報の停電（共有）
                bilSttnListAlarmInfo.setPowerFailComCnt(udgenAlarmInfo.getPowerFailComCnt());
                // 発生中警報情報のＢ系（共有）
                bilSttnListAlarmInfo.setBcComCnt(udgenAlarmInfo.getBcComCnt());
                // 発生中警報情報のＥＮＧ（運転）
                bilSttnListAlarmInfo.setEngOpeCnt(udgenAlarmInfo.getEngOpeCnt());
                // 発生中警報情報のＥＮＧ（故障）
                bilSttnListAlarmInfo.setEngTrblCnt(udgenAlarmInfo.getEngTrblCnt());
                // 発生中警報情報のＥＮＧ（運転）（共有）
                bilSttnListAlarmInfo.setEngOpeComCnt(udgenAlarmInfo.getEngOpeComCnt());
                // 発生中警報情報のＥＮＧ（故障）（共有）
                bilSttnListAlarmInfo.setEngTrblComCnt(udgenAlarmInfo.getEngTrblComCnt());
                // 発生中警報情報の蓄電池放電中
                bilSttnListAlarmInfo.setAccumuDischgCnt(udgenAlarmInfo.getAccumuDischgCnt());
                // 発生中警報情報の蓄電池充電中
                bilSttnListAlarmInfo.setAccumuChgCnt(udgenAlarmInfo.getAccumuChgCnt());
                // 発生中警報情報の警報発生日時
                bilSttnListAlarmInfo.setUdgenAlarmGenDt(udgenAlarmInfo.getAlarmGenDt());
                // 発生中警報情報の停電（Ｍ系）警報発生日時
                bilSttnListAlarmInfo.setPowerFailMnGenDt(udgenAlarmInfo.getPowerFailMnGenDt());
                // 発生中警報情報の停電（Ｍ系）警報発生日時の警報日時識別
                bilSttnListAlarmInfo.setGenKeihoDtSbt(udgenAlarmInfo.getGenKeihoDtSbt());
                // 発生中警報情報のＭＪ（Ｂ系）（共有）
                bilSttnListAlarmInfo.setMjBComCnt(udgenAlarmInfo.getMjBComCnt());
                // 発生中警報情報のＭＮ（Ｂ系）（共有）
                bilSttnListAlarmInfo.setMnBComCnt(udgenAlarmInfo.getMnBComCnt());
                // 発生中警報情報の通信異常（Ｂ系）（共有）
                bilSttnListAlarmInfo.setCommTrblBComCnt(udgenAlarmInfo.getCommTrblBComCnt());

                // ビル情報に紐付く設備運転状態情報取得
                List equipOpeStatInfoList = billInfo.getEquipOpeStatInfoList();

                // 最短のエンジン運転可能残時間
                //CW22-0255SI 修正行
                //int shortestEngOpeImTm = NullValueConstants.INT_NULL;
                int shortestEngOpeImTm = Integer.MAX_VALUE;
                // 最短の蓄電池(-48V)放電残時間
                //CW22-0255SI 修正行
                //int shortestBat48VOpeImTm = NullValueConstants.INT_NULL;
                int shortestBat48VOpeImTm = Integer.MAX_VALUE;
                // 最短の蓄電池(その他)放電残時間
                //CW22-0255SI 修正行
                //int shortestBatOtherOpeImTm = NullValueConstants.INT_NULL;
                int shortestBatOtherOpeImTm = Integer.MAX_VALUE;

                // 設備運転状態リストのサイズ
                int equipOpeStatInfoListCount = equipOpeStatInfoList.size();
                for (int j = 0; j < equipOpeStatInfoListCount; j++) {

                    EquipOpeStatInfo equipOpeStatInfo = (EquipOpeStatInfo)equipOpeStatInfoList.get(j);

                    // エンジン・蓄電池CDがエンジンの場合
                    if (equipOpeStatInfo.getEngbatsbtCd().equals(EngBatSbtCdConstants.ENGINE)) {

                        // ENG台数カウントアップ
                        bilSttnListAlarmInfo.incEngCnt();
                    // エンジン・蓄電池CDが蓄電池の場合
                    } else if (equipOpeStatInfo.getEngbatsbtCd().equals(EngBatSbtCdConstants.BAT_48V)
                            || equipOpeStatInfo.getEngbatsbtCd().equals(EngBatSbtCdConstants.BAT_OTHER)) {

                        // 蓄電池台数カウントアップ
                        bilSttnListAlarmInfo.incBatCnt();
                    }

                    // 発生中警報情報のＥＮＧ（運転）件数が0件以下
                    // かつ発生中警報情報の蓄電池放電中件数が0件以下の場合
                    if (udgenAlarmInfo.getEngOpeCnt() <= 0
                            && udgenAlarmInfo.getAccumuDischgCnt() <= 0) {

                        // 警報情報は取得しない
                        continue;
                    }

                    // ビル情報に紐付く警報情報を格納するリストを取得
                    List alarmInfoList = billInfo.findAlarmInfoList(new BilSttnListFilterTargetFinder());

                    int alarmInfoListCount = alarmInfoList.size();
                    for (int k = 0; k < alarmInfoListCount; k++) {

                        AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(k);

                        // 警報情報の監視装置IDと設備運転状態情報の監視装置IDが同じ場合
                        if (alarmInfo.getSotiId().equals(equipOpeStatInfo.getSotiId())) {

                            // エンジン・蓄電池CDがエンジンの場合
                            // かつエンジンが運転中の場合
                            if (equipOpeStatInfo.getEngbatsbtCd().equals(EngBatSbtCdConstants.ENGINE)
                                    && alarmInfo.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_OPERATION) {

                                // エンジン運転可能残時間を取得
                                //CW22-0255SI 修正開始
                                //int engOpeImTm = bilSttnListAlarmInfo.getEngBatOpeImTm(alarmInfo.getAlarmGenDt(),
                                //                                                nowDateGetTime,
                                //                                                equipOpeStatInfo.getUntenImTm());
                                //v3_1-99 変更開始
                                //int engOpeImTm = bilSttnListAlarmInfo.getEngBatOpeImTm(alarmInfo.getAlarmGenDt(),
                                //                                                alarmInfo.getGenKeihoDtSbt(),
                                //                                                nowDateGetTime,
                                //                                                equipOpeStatInfo.getUntenImTm());
                                int engOpeImTm = equipOpeStatInfo.getUntenImTm();
                                //v3_1-99　変更終了
                                //CW22-0255SI 修正終了

                                //CW22-0255SI 修正開始
                                //// 運転中エンジンの最短の運転可能残時間がnullの場合
                                //// または運転中エンジンの運転可能残時間がさらに小さい場合
                                //if (shortestEngOpeImTm == NullValueConstants.INT_NULL
                                //        || engOpeImTm < shortestEngOpeImTm) {
                                // 運転中エンジンの運転可能残時間がさらに小さい場合
                                if (engOpeImTm < shortestEngOpeImTm) {
                                //CW22-0255SI 修正終了

                                    // 運転中エンジンの警報発生日時を設定
                                    bilSttnListAlarmInfo.setEngAlarmGenDt(alarmInfo.getAlarmGenDt());
                                    // 運転中エンジンの警報日時識別を設定
                                    bilSttnListAlarmInfo.setEngUntenKeihoDtSbt(alarmInfo.getGenKeihoDtSbt());
                                    // 運転中エンジンの運転可能残時間を設定
                                    bilSttnListAlarmInfo.setEngUntenImTm(equipOpeStatInfo.getUntenImTm());
                                    // 最短のエンジン運転可能残時間を設定
                                    shortestEngOpeImTm = engOpeImTm;
                                }
                             // エンジン・蓄電池CDが蓄電池(-48V)の場合
                            // かつ蓄電池が放電の場合
                            } else if (equipOpeStatInfo.getEngbatsbtCd().equals(EngBatSbtCdConstants.BAT_48V)
                                    && alarmInfo.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_DISCHARGE) {

                                // 放電中蓄電池(-48V)運転可能残時間を取得
                                //CW22-0255SI 修正開始
                                //int bat48VOpeImTm = bilSttnListAlarmInfo.getEngBatOpeImTm(alarmInfo.getAlarmGenDt(),
                                //                                                nowDateGetTime,
                                //                                                equipOpeStatInfo.getUntenImTm());
                                //v3_1-99 変更開始
                                //int bat48VOpeImTm = bilSttnListAlarmInfo.getEngBatOpeImTm(alarmInfo.getAlarmGenDt(),
                                //                                                alarmInfo.getGenKeihoDtSbt(),
                                //                                                nowDateGetTime,
                                //                                                equipOpeStatInfo.getUntenImTm());
                                int bat48VOpeImTm = equipOpeStatInfo.getUntenImTm();
                                //v3_1-99 変更終了
                                //CW22-0255SI 修正終了

                                //CW22-0255SI 修正開始
                                //// 放電中蓄電池(-48V)最短の放電残時間がnullの場合
                                //// または放電中蓄電池(-48V)の放電残時間がさらに小さい場合
                                //if (shortestBat48VOpeImTm == NullValueConstants.INT_NULL
                                //        || bat48VOpeImTm < shortestBat48VOpeImTm) {
                                if (bat48VOpeImTm < shortestBat48VOpeImTm) {
                                //CW22-0255SI 修正終了

                                    // 放電中蓄電池(-48V)の警報発生日時を設定
                                    bilSttnListAlarmInfo.setBat48VAlarmGenDt(alarmInfo.getAlarmGenDt());
                                    // 放電中蓄電池(-48V)の警報日時識別を設定
                                    bilSttnListAlarmInfo.setBat48VUntenKeihoDtSbt(alarmInfo.getGenKeihoDtSbt());
                                    // 放電中蓄電池(-48V)の放電残時間を設定
                                    bilSttnListAlarmInfo.setBat48VUntenImTm(equipOpeStatInfo.getUntenImTm());
                                    // 最短の蓄電池(-48V)放電残時間を設定
                                    shortestBat48VOpeImTm = bat48VOpeImTm;
                                }

                                // 蓄電池(-48V)カウントアップ
                                bilSttnListAlarmInfo.incBat48VAccumuDischgCnt();
                            // エンジン・蓄電池CDが蓄電池(その他)の場合
                            // かつ蓄電池放電中の場合
                            } else if (equipOpeStatInfo.getEngbatsbtCd().equals(EngBatSbtCdConstants.BAT_OTHER)
                                    && alarmInfo.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_DISCHARGE) {

                                // 放電中蓄電池(その他)運転可能残時間を取得
                                //CW22-0255SI 修正開始
                                //int batOtherOpeImTm = bilSttnListAlarmInfo.getEngBatOpeImTm(alarmInfo.getAlarmGenDt(),
                                //                                                nowDateGetTime,
                                //                                                equipOpeStatInfo.getUntenImTm());
                                //v3_1-99 変更開始
                                //int batOtherOpeImTm = bilSttnListAlarmInfo.getEngBatOpeImTm(alarmInfo.getAlarmGenDt(),
                                //                                                alarmInfo.getGenKeihoDtSbt(),
                                //                                                nowDateGetTime,
                                //                                                equipOpeStatInfo.getUntenImTm());
                                int batOtherOpeImTm = equipOpeStatInfo.getUntenImTm();
                                //v3_1-99 変更終了
                                //CW22-0255SI 修正終了

                                //CW22-0255SI 修正開始
                                //// 放電中蓄電池(その他)の放電残時間がnullの場合
                                //// または放電中蓄電池(その他)最短の放電残時間がさらに小さい場合
                                //if(shortestBatOtherOpeImTm == NullValueConstants.INT_NULL
                                //    || batOtherOpeImTm < shortestBatOtherOpeImTm) {
                                if (batOtherOpeImTm < shortestBatOtherOpeImTm) {
                                //CW22-0255SI 修正終了

                                    // 放電中蓄電池(その他)の警報発生日時を設定
                                    bilSttnListAlarmInfo.setBatOtherAlarmGenDt(alarmInfo.getAlarmGenDt());
                                    // 放電中蓄電池(その他)の警報日時識別を設定
                                    bilSttnListAlarmInfo.setBatOtherUntenKeihoDtSbt(alarmInfo.getGenKeihoDtSbt());
                                    // 放電中蓄電池(その他)の放電残時間を設定
                                    bilSttnListAlarmInfo.setBatOtherUntenImTm(equipOpeStatInfo.getUntenImTm());
                                    // 最短の蓄電池(その他)放電残時間を設定
                                    shortestBatOtherOpeImTm = batOtherOpeImTm;
                                }

                                // 蓄電池(その他)カウントアップ
                                bilSttnListAlarmInfo.incBatOtherAccumuDischgCnt();
                            }
                        }
                    }
                }

                // CWK2-0119 MA 追加開始
                if (billInfo.getEnterStat() <= 0
                        && (billInfo.getKeihoMskSetupFlg() <= 0
                                || ClientCommonInfo.getInstance().isCustomerUser())
                        && !udgenAlarmInfo.isExistsAlarm()
                        && isExistsAccumuDischg(udgenAlarmInfo)
                        && bilSttnListAlarmInfo.getBat48VAccumuDischgCnt() == 0
                        && bilSttnListAlarmInfo.getBatOtherAccumuDischgCnt() == 0) {
                    // 入局なし かつ 警報マスクなし かつ 発生中警報無し かつ 蓄電池放電のみで
                    // 設備なしの情報は破棄する
                    continue;
                }
                // CWK2-0119 MA 追加終了

                bufferAlarmInfoList.add(bilSttnListAlarmInfo);
            }
        }

        return bufferAlarmInfoList;
    }

    /**
     * <p>[概 要] 蓄電池放電のみが存在しているかを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0119 MA 対応により追加
     * @param udgenAlarmInfo 発生中警報情報
     * @return 蓄電池放電のみが存在している場合 true
     */
    private boolean isExistsAccumuDischg(UdgenAlarmInfo udgenAlarmInfo) {

        return udgenAlarmInfo.getEngOpeCnt() == 0
                && udgenAlarmInfo.getEngTrblCnt() == 0
                && udgenAlarmInfo.getAccumuDischgCnt() > 0
                && udgenAlarmInfo.getAccumuChgCnt() == 0;
    }

    /**
     * <p>[概 要] ビル状況一覧フィルタ機能で使用する警報情報抽出条件です。</p>
     * <p>[詳 細] 初期表示または非同期警報または状態変化警報または
     *            警報確認または多発マスク解除通知受信の際に使用されます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 服部 真一
     */
    private static final class BilSttnListFilterTargetFinder implements IAlarmInfoFinder {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BilSttnListFilterCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private BilSttnListFilterTargetFinder() {
        }

        /**
         * <p>[概 要] 指定された警報情報が抽出条件に一致するかどうかを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param alarmInfo 警報情報
         * @return 抽出条件に一致する場合は true、そうでなければ false
         */
        public boolean isTargetAlarmInfo(AlarmInfo alarmInfo) {

            // 発生・復旧識別が発生の場合
            if (alarmInfo != null
                    && alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING) {

                return true;
            }
            return false;
        }
    }
}

/*
 * $Log: BilSttnListFilterCacheReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */