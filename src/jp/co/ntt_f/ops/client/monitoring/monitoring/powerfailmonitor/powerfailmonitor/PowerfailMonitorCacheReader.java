package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IMonitoringEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheReader;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.EquipOpeStatInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.IAlarmInfoFinder;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.PowerfailInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.UdgenAlarmInfo;
// CW22-0126SI 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.common.PowerfailUnconfirmAlarmInfo;
import jp.co.ntt_f.ops.common.constants.EngBatSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;

/**
 * <p>[概 要] 停電監視機能で使用する警報キャッシュの参照処理です。</p>
 * <p>[詳 細] 初期表示、非同期警報または状態変化警報の際に使用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/18 v2_2-18 新規</p>
 * <p>[履 歴] 2007/03/07 CW22-0126 SI 修正。</p>
 * <p>[履 歴] 2007/03/26 CW22-0227 SI 修正。</p>
 *            2007/09/18 v3_1-99 変更。
 *            2007/12/03 v3_2-365 変更。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/18 浅野 智博 初版
 * @author 2007/03/07 浅野 智博 CW22-0126 SI バグ修正
 * @author 2007/03/26 浅野 智博 CW22-0227 SI バグ修正
 * @author 2007/09/18 方 頴慧 v3_1-99 変更
 * @author 2007/12/03 方 頴慧 v3_2-365 変更
 */
final class PowerfailMonitorCacheReader extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    PowerfailMonitorCacheReader() {
    }

    /**
     * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
     * <p>[詳 細] 警報キャッシュから停電監視機能で必要となるデータを取得し、取得した
     *            データを停電監視機能で使用する警報情報のコレクションに格納して返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @return 警報キャッシュから読み取った情報を格納したコレクション
     */
    public Collection readCache(Object readHelper) {

        // 警報キャッシュから読み取った情報を格納するリスト
        List bufferAlarmInfoList = new ArrayList();
        // ビル情報を格納するリスト
        List billInfoList;

        // 受信通知イベントのパラメータがない場合
        if (readHelper == null) {
            // 全てのビル情報を格納するリストを取得
            billInfoList = this.getBillInfoList();

        } else {
            // ビルIDを初期化
            String billId = null;
            billId = ((IMonitoringEventParameters) readHelper).getBillId();

            // ビル情報を格納するリストを初期化
            billInfoList = new ArrayList();
            // 指定されたビルIDに関連するビル情報を取得
            billInfoList.add(this.getBillInfo(billId));
        }

        // 現在時刻のlong値を取得
        long nowDateGetTime = System.currentTimeMillis();

        int billInfoListCount = billInfoList.size();
        for (int i = 0; i < billInfoListCount; i++) {
            BillInfo billInfo = (BillInfo) billInfoList.get(i);
            // ビル情報がnullの場合
            if (billInfo == null) {
                continue;
            }

            // ビル情報の停電情報を取得
            List powerfailInfoList = billInfo.getPowerfailInfoList();

            // 停電情報がなければ読み飛ばす
            if ((powerfailInfoList == null) || powerfailInfoList.isEmpty()) {
                continue;
            }

            // ビル情報の発生中警報情報を取得
            UdgenAlarmInfo udgenAlarmInfo = billInfo.getUdgenAlarmInfo();

            int powerfailInfoCount = powerfailInfoList.size();
            for (int j = 0; j < powerfailInfoCount; j++) {

                // 停電監視機能で使用する警報情報を生成
                PowerfailMonitorAlarmInfo powerfailMonitorAlarmInfo = new PowerfailMonitorAlarmInfo();

                // ビル情報のビル停電管理情報を取得
                PowerfailInfo powerfailInfo = (PowerfailInfo) powerfailInfoList.get(j);

                // 先程取得しておいた現在時刻を転記
                powerfailMonitorAlarmInfo.setPresentMilliSecond(nowDateGetTime);
                // ビル情報を転記
                setBillInfo(powerfailMonitorAlarmInfo, billInfo);
                // 停電情報を転記
                setPowerfailInfo(powerfailMonitorAlarmInfo, powerfailInfo);
                // 発生中警報情報を転記
                setUdgenAlarmInfo(powerfailMonitorAlarmInfo, udgenAlarmInfo);
                // 設備運転状態情報を転記
                setEquipOpeStatInfo(
                        powerfailMonitorAlarmInfo, billInfo, udgenAlarmInfo, nowDateGetTime);
                // CW22-0126SI 追加開始
                // 未確認の停電警報情報のリストを転記
                setPowerfailUnconfirmedAlarmInfo(powerfailMonitorAlarmInfo, billInfo, powerfailInfo);
                // CW22-0126SI 追加終了

                bufferAlarmInfoList.add(powerfailMonitorAlarmInfo);
            }
        }

        return bufferAlarmInfoList;
    }

    /**
     * <p>[概 要] 警報キャッシュから取得したビル情報を停電監視用の警報情報に転記します。</p>
     * <p>[詳 細] 警報キャッシュから停電監視機能で必要となるデータを取得し、
     *            取得したデータを停電監視機能で使用する警報情報のコレクションに格納します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param powerfailMonitorAlarmInfo 停電監視機能で使用する警報情報
     * @param billInfo 警報キャッシュから取得したビル情報
     */
    private void setBillInfo(
            PowerfailMonitorAlarmInfo powerfailMonitorAlarmInfo, BillInfo billInfo) {

        // ビルID
        powerfailMonitorAlarmInfo.setBillId(billInfo.getBillId());
        // ブロック支店CD
        powerfailMonitorAlarmInfo.setSitenCd(billInfo.getSitenCd());
        // 県域支店CD
        powerfailMonitorAlarmInfo.setEigyoCd(billInfo.getEigyoCd());
        // 県域支店名称
        powerfailMonitorAlarmInfo.setEigyoNm(billInfo.getEigyoNm());
        // サービスセンタCD
        powerfailMonitorAlarmInfo.setScCd(billInfo.getScCd());
        // サービスセンタ名称
        powerfailMonitorAlarmInfo.setScNm(billInfo.getScNm());
        // ビルランクCD
        powerfailMonitorAlarmInfo.setBlrankCd(billInfo.getBlrankCd());
        // ビルランク記号
        powerfailMonitorAlarmInfo.setBillRk(billInfo.getBillRk());
        // ビル名称
        powerfailMonitorAlarmInfo.setBillNm(billInfo.getBillNm());
        // ビル読み仮名
        powerfailMonitorAlarmInfo.setBillKnm(billInfo.getBillKnm());
        // 監視資産管理会社CD
        powerfailMonitorAlarmInfo.setKSisnkaiCd(billInfo.getKSisnkaiCd());
        // 監視資産管理会社名称
        powerfailMonitorAlarmInfo.setKSisnkaiNm(billInfo.getKSisnkaiNm());
        // 特定作業中フラグ
        powerfailMonitorAlarmInfo.setTokuteiOnFlg(billInfo.getTokuteiOnFlg());
        // 入局状態
        powerfailMonitorAlarmInfo.setEnterStat(billInfo.getEnterStat());
        // エンジン有無
        powerfailMonitorAlarmInfo.setEngFlag(billInfo.getEngFlag());
        // 受電形態名称
        powerfailMonitorAlarmInfo.setReceivedTypeNm(billInfo.getReceivedTypeNm());
        // 業拡(業拡有無フラグ)
        powerfailMonitorAlarmInfo.setGyokakuFlg(billInfo.getGyokakuFlg());
    }

    /**
     * <p>[概 要] 警報キャッシュから取得した停電情報を停電監視用の警報情報に転記します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param powerfailMonitorAlarmInfo 停電監視機能で使用する警報情報
     * @param powerfailInfo 警報キャッシュから取得した停電情報
     */
    private void setPowerfailInfo(
            PowerfailMonitorAlarmInfo powerfailMonitorAlarmInfo, PowerfailInfo powerfailInfo) {

        // 監視装置ID
        powerfailMonitorAlarmInfo.setSotiId(powerfailInfo.getKansiId());
        // 設置フロアCD
        powerfailMonitorAlarmInfo.setFloorCd(powerfailInfo.getFloorCd());
        // 資産管理会社CD
        powerfailMonitorAlarmInfo.setSSisnkaiCd(powerfailInfo.getSisnkaiSoCd());
        // 資産管理事業所CD
        powerfailMonitorAlarmInfo.setSisnjgshCd(powerfailInfo.getSisnkaiOfficeCd());
        // 設備I/F種別CD
        powerfailMonitorAlarmInfo.setSotiIfCd(powerfailInfo.getSotiIfCd());
        // 警報識別CD
        powerfailMonitorAlarmInfo.setKeihoSibtCd(powerfailInfo.getKeihoSibtCd());
        // 対応分類CD
        powerfailMonitorAlarmInfo.setTaioubunruiCd(powerfailInfo.getTaioubunruiCd());
        // 対応分類名称
        powerfailMonitorAlarmInfo.setTaioubunruiNm(powerfailInfo.getTaioubunruiNm());
        // Ｍ系異常フラグ
        powerfailMonitorAlarmInfo.setMTroublecFlg(powerfailInfo.getMTroublecFlg());
        // 初回発生警報ID
        powerfailMonitorAlarmInfo.setFirstGenId(powerfailInfo.getFirstGenId());
        // 初回発生日時
        powerfailMonitorAlarmInfo.setFirstGenDate(powerfailInfo.getFirstGenDate());
        // 初回発生日時識別
        powerfailMonitorAlarmInfo.setFirstGenDateSbt(powerfailInfo.getFirstGenDateFlg());
        // 初回発生確認フラグ
        powerfailMonitorAlarmInfo.setFirstGenKakuninFlg(powerfailInfo.getFirstGenFlg());
        // 初回復旧警報ID
        powerfailMonitorAlarmInfo.setFirstRestId(powerfailInfo.getFirstRestId());
        // 初回復旧確認フラグ
        powerfailMonitorAlarmInfo.setFirstRestKakuninFlg(powerfailInfo.getFirstRestFlg());
        // 停電回数
        powerfailMonitorAlarmInfo.setTeidenNum(powerfailInfo.getTeidenNum());
        // 発生・復旧識別フラグ
        powerfailMonitorAlarmInfo.setHeHuFlg(powerfailInfo.getHanteiHeHuFlg());
        // 最新発生警報ID
        powerfailMonitorAlarmInfo.setLatestGenId(powerfailInfo.getLatestGenId());
        // 最新発生日時
        powerfailMonitorAlarmInfo.setLatestGenDate(powerfailInfo.getLatestGenDate());
        // 最新発生日時識別
        powerfailMonitorAlarmInfo.setLatestGenDateSbt(powerfailInfo.getLatestGenDateFlg());
        // 最新発生確認フラグ
        powerfailMonitorAlarmInfo.setLatestGenKakuninFlg(powerfailInfo.getLatestGenFlg());
        // 最新復旧警報ID
        powerfailMonitorAlarmInfo.setLatestRestId(powerfailInfo.getLatestRestId());
        // 最新復旧日時
        powerfailMonitorAlarmInfo.setLatestRestDate(powerfailInfo.getLatestRestDate());
        // 最新復旧日時識別
        powerfailMonitorAlarmInfo.setLatestRestDateSbt(powerfailInfo.getLatestRestDateFlg());
        // 最新復旧確認フラグ
        powerfailMonitorAlarmInfo.setLatestRestKakuninFlg(powerfailInfo.getLatestRestFlg());
        // 累積経過秒
        powerfailMonitorAlarmInfo.setTotalSec(powerfailInfo.getTotalSec());
        // 累積日時識別
        powerfailMonitorAlarmInfo.setTotalDtSbt(powerfailInfo.getTotalDtSbt());
        // 業拡装置フラグ
        powerfailMonitorAlarmInfo.setGyksotiFlg(powerfailInfo.getGyksotiFlg());
        //v3_2-365 追加開始
        // 特異情報有無フラグ
        powerfailMonitorAlarmInfo.setTokuInfoFlg(powerfailInfo.getTokuInfoFlg());
        //v3_2-365 追加終了
    }

    /**
     * <p>[概 要] 警報キャッシュから取得した発生中警報情報を停電監視用の警報情報に転記します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param powerfailMonitorAlarmInfo 停電監視機能で使用する警報情報
     * @param udgenAlarmInfo 警報キャッシュから取得した発生中警報情報
     */
    private void setUdgenAlarmInfo(
            PowerfailMonitorAlarmInfo powerfailMonitorAlarmInfo, UdgenAlarmInfo udgenAlarmInfo) {

        // ＥＮＧ（運転）件数
        powerfailMonitorAlarmInfo.setEngOpeCnt(udgenAlarmInfo.getEngOpeCnt());
        // ＥＮＧ（故障）件数
        powerfailMonitorAlarmInfo.setEngTrblCnt(udgenAlarmInfo.getEngTrblCnt());
        // ＥＮＧ（運転）（共有）件数
        powerfailMonitorAlarmInfo.setEngOpeComCnt(udgenAlarmInfo.getEngOpeComCnt());
        // ＥＮＧ（故障）（共有）件数
        powerfailMonitorAlarmInfo.setEngTrblComCnt(udgenAlarmInfo.getEngTrblComCnt());
    }

    /**
     * <p>[概 要] 警報キャッシュから取得した設備運転状態情報を集計して警報情報に設定します。</p>
     * <p>[詳 細] 以下の集計、および判定を行います。
     * <ul>
     * <li>エンジン台数のカウント</li>
     * <li>エンジン・蓄電池CDごとに最短の運転(放電)可能残時間の判定</li>
     * <li>最短の運転(放電)可能残時間と判定した装置の警報発生日時・日時識別・運転可能残時間を警報情報に設定</li>
     * </ul></p>
     * <p>[備 考] 特にありません。</p>
     * @param powerfailMonitorAlarmInfo 停電監視機能で使用する警報情報
     * @param billInfo 警報キャッシュから取得したビル情報
     * @param udgenAlarmInfo 警報キャッシュから取得した発生中警報情報
     * @param nowDateGetTime 現在時刻(ミリ秒)
     */
    private void setEquipOpeStatInfo(
            PowerfailMonitorAlarmInfo powerfailMonitorAlarmInfo,
            BillInfo billInfo, UdgenAlarmInfo udgenAlarmInfo, long nowDateGetTime) {

        List equipOpeStatInfoList = billInfo.getEquipOpeStatInfoList();

        // 最短のエンジン運転可能残時間
        int shortestEngOpeImTm = Integer.MAX_VALUE;
        // 最短の蓄電池(-48V)放電残時間
        int shortestBat48VOpeImTm = Integer.MAX_VALUE;
        // 最短の蓄電池(その他)放電残時間
        int shortestBatOtherOpeImTm = Integer.MAX_VALUE;

        // ビル情報に紐付く警報情報のリストを取得
        List alarmInfoList = billInfo.findAlarmInfoList(new PowerfailMonitorTargetFinder());
        // 警報情報の件数
        int alarmInfoListCount = alarmInfoList.size();

        // 設備運転状態リストのサイズ
        int equipOpeStatInfoListCount = equipOpeStatInfoList.size();
        for (int i = 0; i < equipOpeStatInfoListCount; i++) {
            EquipOpeStatInfo equipOpeStatInfo = (EquipOpeStatInfo)equipOpeStatInfoList.get(i);

            // エンジン・蓄電池CDが「エンジン」の場合
            if (EngBatSbtCdConstants.ENGINE.equals(equipOpeStatInfo.getEngbatsbtCd())) {
                // ＥＮＧ台数カウントアップ
                powerfailMonitorAlarmInfo.incEngCnt();
            }

            // 発生中警報情報のＥＮＧ（運転）が0件以下、
            // かつ、発生中警報情報の蓄電池放電中が0件以下の場合
            if ((udgenAlarmInfo.getEngOpeCnt() <= 0)
                    && (udgenAlarmInfo.getAccumuDischgCnt() <= 0)) {
                // 警報情報は取得しない
                continue;
            }

            for (int j = 0; j < alarmInfoListCount; j++) {
                // 警報情報
                AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(j);

                // 警報情報の監視装置IDと設備運転状態情報の監視装置IDが同じ場合
                if (alarmInfo.getSotiId().equals(equipOpeStatInfo.getSotiId())) {

                    // エンジン・蓄電池CDが「エンジン」
                    // かつエンジン運転中の場合
                    if ((equipOpeStatInfo.getEngbatsbtCd().equals(EngBatSbtCdConstants.ENGINE))
                            && (alarmInfo.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_OPERATION)) {

                        // エンジン運転可能残時間を取得
                        // CW22-0227SI 修正開始
                        //int engOpeImTm = PowerfailMonitorFormatUtil.getEngBatOpeImTm(
                        //        alarmInfo.getAlarmGenDt(), nowDateGetTime, equipOpeStatInfo.getUntenImTm());
                        //v3_1-99 変更開始
                        //int engOpeImTm = PowerfailMonitorFormatUtil.getEngBatOpeImTm(
                        //        alarmInfo.getAlarmGenDt(), alarmInfo.getGenKeihoDtSbt(),
                        //        nowDateGetTime, equipOpeStatInfo.getUntenImTm());
                        int engOpeImTm =  equipOpeStatInfo.getUntenImTm();
                        //v3_1-99 変更終了
                        // CW22-0227SI 修正終了

                        // 運転中エンジンの運転可能残時間が小さい場合
                        if (engOpeImTm < shortestEngOpeImTm) {

                            // 運転中エンジンの警報発生日時を設定
                            powerfailMonitorAlarmInfo.setEngAlarmGenDt(alarmInfo.getAlarmGenDt());
                            // 運転中エンジンの警報日時識別を設定
                            powerfailMonitorAlarmInfo.setEngUntenKeihoDtSbt(alarmInfo.getGenKeihoDtSbt());
                            // 運転中エンジンの運転可能初期時間を設定
                            powerfailMonitorAlarmInfo.setEngUntenImTm(equipOpeStatInfo.getUntenImTm());
                            // 最短のエンジン運転可能残時間を設定
                            shortestEngOpeImTm = engOpeImTm;
                        }

                    // エンジン・蓄電池CDが「蓄電池(-48V)」
                    // かつ蓄電池放電中の場合
                    } else if ((equipOpeStatInfo.getEngbatsbtCd().equals(EngBatSbtCdConstants.BAT_48V))
                            && (alarmInfo.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_DISCHARGE)) {

                        // 蓄電池(-48V)の放電中台数をカウントアップ
                        powerfailMonitorAlarmInfo.incBat48VAccumuDischgCnt();

                        // 放電中蓄電池(-48V)放電残時間を取得
                        // CW22-0227SI 修正開始
                        //int bat48VOpeImTm = PowerfailMonitorFormatUtil.getEngBatOpeImTm(
                        //            alarmInfo.getAlarmGenDt(), nowDateGetTime, equipOpeStatInfo.getUntenImTm());
                        //v3_1-99 変更開始
                        //int bat48VOpeImTm = PowerfailMonitorFormatUtil.getEngBatOpeImTm(
                        //            alarmInfo.getAlarmGenDt(), alarmInfo.getGenKeihoDtSbt(),
                        //            nowDateGetTime, equipOpeStatInfo.getUntenImTm());
                        int bat48VOpeImTm = equipOpeStatInfo.getUntenImTm();
                        //v3_1-99 変更終了
                        // CW22-0227SI 修正終了

                        // 放電中蓄電池(-48V)の放電残時間が小さい場合
                        if (bat48VOpeImTm < shortestBat48VOpeImTm) {

                            // 放電中蓄電池(-48V)の警報発生日時を設定
                            powerfailMonitorAlarmInfo.setBat48VAlarmGenDt(alarmInfo.getAlarmGenDt());
                            // 放電中蓄電池(-48V)の警報日時識別を設定
                            powerfailMonitorAlarmInfo.setBat48VUntenKeihoDtSbt(alarmInfo.getGenKeihoDtSbt());
                            // 放電中蓄電池(-48V)の放電残初期時間を設定
                            powerfailMonitorAlarmInfo.setBat48VUntenImTm(equipOpeStatInfo.getUntenImTm());
                            // 最短の蓄電池(-48V)放電残時間を設定
                            shortestBat48VOpeImTm = bat48VOpeImTm;
                        }

                    // エンジン・蓄電池CDが「蓄電池(その他)」
                    // かつ蓄電池放電中の場合
                    } else if ((equipOpeStatInfo.getEngbatsbtCd().equals(EngBatSbtCdConstants.BAT_OTHER))
                            && (alarmInfo.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_DISCHARGE)) {

                        // 蓄電池(その他)の放電中件数をカウントアップ
                        powerfailMonitorAlarmInfo.incBatOtherAccumuDischgCnt();

                        // 放電中蓄電池(その他)運放電残時間を取得
                        // CW22-0227SI 修正開始
                        //int batOtherOpeImTm = PowerfailMonitorFormatUtil.getEngBatOpeImTm(
                        //        alarmInfo.getAlarmGenDt(), nowDateGetTime, equipOpeStatInfo.getUntenImTm());
                        //v3_1-99 変更開始
                        //int batOtherOpeImTm = PowerfailMonitorFormatUtil.getEngBatOpeImTm(
                        //        alarmInfo.getAlarmGenDt(), alarmInfo.getGenKeihoDtSbt(),
                        //        nowDateGetTime, equipOpeStatInfo.getUntenImTm());
                        int batOtherOpeImTm = equipOpeStatInfo.getUntenImTm();
                        //v3_1-99 変更終了
                        // CW22-0227SI 修正終了

                        // 放電中蓄電池(その他)最短の放電残時間が小さい場合
                        if (batOtherOpeImTm < shortestBatOtherOpeImTm) {

                            // 放電中蓄電池(その他)の警報発生日時を設定
                            powerfailMonitorAlarmInfo.setBatOtherAlarmGenDt(alarmInfo.getAlarmGenDt());
                            // 放電中蓄電池(その他)の警報日時識別を設定
                            powerfailMonitorAlarmInfo.setBatOtherUntenKeihoDtSbt(alarmInfo.getGenKeihoDtSbt());
                            // 放電中蓄電池(その他)の放電残初期時間を設定
                            powerfailMonitorAlarmInfo.setBatOtherUntenImTm(equipOpeStatInfo.getUntenImTm());
                            // 最短の蓄電池(その他)放電残時間を設定
                            shortestBatOtherOpeImTm = batOtherOpeImTm;
                        }
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] 警報キャッシュから取得した未確認停電警報情報を停電監視用の警報情報に転記します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/07 CW22-0126 SI 対応により追加。</p>
     * @param powerfailMonitorAlarmInfo 停電監視機能で使用する警報情報
     * @param billInfo 警報キャッシュから取得したビル情報
     * @param powerfailInfo 警報キャッシュから取得した警報情報
     */
    private void setPowerfailUnconfirmedAlarmInfo(
            PowerfailMonitorAlarmInfo powerfailMonitorAlarmInfo,
            BillInfo billInfo,
            PowerfailInfo powerfailInfo) {

        // 未確認の停電警報情報のリストを取得する
        List alarmInfoList = billInfo.findUnConfirmedAlarmInfoListAt(powerfailInfo.getKansiId());
        int alarmInfoCount = alarmInfoList.size();
        for (int k = 0; k < alarmInfoCount; k++) {

            AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(k);

            // 未確認停電警報情報を生成
            PowerfailUnconfirmAlarmInfo powerfailUnconfirmAlarmInfo = new PowerfailUnconfirmAlarmInfo();

            // 発生警報ＩＤ
            powerfailUnconfirmAlarmInfo.setGenId(alarmInfo.getGenId());
            // 確認済みフラグ（発生）
            powerfailUnconfirmAlarmInfo.setGenConfirmedFlg(alarmInfo.getGenConfirmedFlg());
            // 復旧警報ＩＤ
            powerfailUnconfirmAlarmInfo.setRestId(alarmInfo.getRestId());
            // 確認済みフラグ（復旧）
            powerfailUnconfirmAlarmInfo.setRestConfirmedFlg(alarmInfo.getRestConfirmedFlg());
            // 発生・復旧識別フラグ
            powerfailUnconfirmAlarmInfo.setGenRestDisting(alarmInfo.getGenRestDisting());

            powerfailMonitorAlarmInfo.getUnconfirmAlarmInfoList().add(powerfailUnconfirmAlarmInfo);
        }
    }

    /**
     * <p>[概 要] 停電監視機能で使用する警報情報抽出条件です。</p>
     * <p>[詳 細] 初期表示または非同期警報またはビル停電警報または
     *            ビル停電警報状態変化通知の際に使用されます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[履 歴] 2007/01/18 v2_2-18 新規</p>
     * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 2007/01/18 浅野 智博 初版
     */
    private static final class PowerfailMonitorTargetFinder implements IAlarmInfoFinder {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: PowerfailMonitorCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private PowerfailMonitorTargetFinder() {
        }

        /**
         * <p>[概 要] 指定された警報情報が抽出条件に一致するかどうかを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param alarmInfo 警報情報
         * @return 抽出条件に一致する場合は true、そうでなければ false
         */
        public boolean isTargetAlarmInfo(AlarmInfo alarmInfo) {

            // 警報情報がnullの場合はfalseを返す
            if (alarmInfo == null) {
                return false;
            }

            // 発生・復旧識別(発生・復旧フラグ)が「発生のみ」でない場合はfalseを返す
            if (alarmInfo.getGenRestDisting() != GenRestDistingConstants.GENERATING) {
                return false;
            }

            // 地気端子種別CDを取得
            switch(alarmInfo.getTikitansisbtCd()) {
                // エンジン運転・エンジン故障・蓄電池放電のいずれかの場合はtrueを返す
                case TikiTansiSbtCdConstants.ENGINE_OPERATION:
                    // falls through
                case TikiTansiSbtCdConstants.ENGINE_TROUBLE:
                    // falls through
                case TikiTansiSbtCdConstants.BATTERY_DISCHARGE:
                    return true;

                // 上記以外はfalseを返す
                default:
                    return false;
            }
        }
    }
}

/*
 * $Log: PowerfailMonitorCacheReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
