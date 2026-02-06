package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.base.PowerfailConfirmedEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.PowerfailConfirmedItem;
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
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>[履 歴] 2007/03/07 CW22-0126 SI 修正。</p>
 * <p>[履 歴] 2007/03/26 CW22-0227 SI 修正。
 *            2007/12/03 v3_1-99 変更。
 *            2007/12/03 v3_2-365 変更。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 * @author 2007/03/07 浅野 智博 CW22-0126 SI バグ修正
 * @author 2007/03/07 浅野 智博 CW22-0227 SI バグ修正
 * @author 2007/12/03 方 頴慧 v3_1-99 変更
 * @author 2007/12/03 方 頴慧 v3_2-365 変更
 */
final class PowerfailMonitorPowerfailConfirmCacheReader extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorPowerfailConfirmCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    PowerfailMonitorPowerfailConfirmCacheReader() {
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

        // 監視業務で使用するイベントのパラメータ情報を取得
        PowerfailConfirmedEventParameters eventParameter = (PowerfailConfirmedEventParameters) readHelper;

        // 警報キャッシュから読み取った情報を格納するリスト
        List bufferAlarmInfoList = new ArrayList();

        // 現在時刻のlong値を取得
        long nowDateGetTime = System.currentTimeMillis();

        PowerfailConfirmedItem[] itemList = eventParameter.getItemList();
        int billCount = itemList.length;

        for (int i = 0; i < billCount; i++) {

            BillInfo billInfo = this.getBillInfo(itemList[i].getBillId());

            // ビル情報がない場合は読み飛ばす
            if (billInfo == null) {
                continue;
            }

            // ビル情報の停電情報を取得
            PowerfailInfo powerfailInfo = billInfo.findPowerfailInfoAt(itemList[i].getSotiId());

            // 停電情報がない場合は読み飛ばす
            if (powerfailInfo == null) {
                continue;
            }

            // 停電監視機能で使用する警報情報を生成
            PowerfailMonitorAlarmInfo powerfailMonitorAlarmInfo = new PowerfailMonitorAlarmInfo();

            // ビル情報の発生中警報情報を取得
            UdgenAlarmInfo udgenAlarmInfo = billInfo.getUdgenAlarmInfo();

            // 現在時刻を設定
            powerfailMonitorAlarmInfo.setPresentMilliSecond(nowDateGetTime);
            // ビル情報を設定
            setBillInfo(powerfailMonitorAlarmInfo, billInfo);
            // ビル停電管理情報を設定
            setPowerfailInfo(powerfailMonitorAlarmInfo, powerfailInfo);
            // 発生中警報情報を設定
            setUdgenAlarmInfo(powerfailMonitorAlarmInfo, udgenAlarmInfo);
            // 設備運転状態情報を設定
            setEquipOpeStatInfo(powerfailMonitorAlarmInfo, billInfo, udgenAlarmInfo, nowDateGetTime);

            // CW22-0126SI 追加開始
            // 未確認の停電警報情報のリストを転記
            setPowerfailUnconfirmedAlarmInfo(powerfailMonitorAlarmInfo, billInfo, powerfailInfo);
            // CW22-0126SI 追加終了

            bufferAlarmInfoList.add(powerfailMonitorAlarmInfo);
        }

        return bufferAlarmInfoList;
    }

    /**
     * <p>[概 要] 警報キャッシュから取得したビル情報を停電監視用の警報情報に転記します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param powerfailMonitorAlarmInfo 停電監視機能で使用する警報情報
     * @param billInfo 警報キャッシュから取得したビル情報
     */
    private void setBillInfo(
            PowerfailMonitorAlarmInfo powerfailMonitorAlarmInfo,
            BillInfo billInfo) {

        // ブロック支店ＣＤ
        powerfailMonitorAlarmInfo.setSitenCd(billInfo.getSitenCd());
        // 県域支店ＣＤ
        powerfailMonitorAlarmInfo.setEigyoCd(billInfo.getEigyoCd());
        // 県域支店名称
        powerfailMonitorAlarmInfo.setEigyoNm(billInfo.getEigyoNm());
        // サービスセンタＣＤ
        powerfailMonitorAlarmInfo.setScCd(billInfo.getScCd());
        // サービスセンタ名称
        powerfailMonitorAlarmInfo.setScNm(billInfo.getScNm());
        // ビルＩＤ
        powerfailMonitorAlarmInfo.setBillId(billInfo.getBillId());
        // ビルランクＣＤ
        powerfailMonitorAlarmInfo.setBlrankCd(billInfo.getBlrankCd());
        // ビルランク記号
        powerfailMonitorAlarmInfo.setBillRk(billInfo.getBillRk());
        // ビル名称
        powerfailMonitorAlarmInfo.setBillNm(billInfo.getBillNm());
        // ビル読み仮名
        powerfailMonitorAlarmInfo.setBillKnm(billInfo.getBillKnm());
        // 資産管理会社ＣＤ
        powerfailMonitorAlarmInfo.setKSisnkaiCd(billInfo.getKSisnkaiCd());
        // 資産管理会社名称
        powerfailMonitorAlarmInfo.setKSisnkaiNm(billInfo.getKSisnkaiNm());
        // 受電形態名称
        powerfailMonitorAlarmInfo.setReceivedTypeNm(billInfo.getReceivedTypeNm());
        // 入局状態
        powerfailMonitorAlarmInfo.setEnterStat(billInfo.getEnterStat());
        // 特定作業中フラグ
        powerfailMonitorAlarmInfo.setTokuteiOnFlg(billInfo.getTokuteiOnFlg());
        // 業拡有無フラグ
        powerfailMonitorAlarmInfo.setGyokakuFlg(billInfo.getGyokakuFlg());
        // エンジン有無
        powerfailMonitorAlarmInfo.setEngFlag(billInfo.getEngFlag());
    }

    /**
     * <p>[概 要] 警報キャッシュから取得した停電情報を停電監視用の警報情報に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param powerfailMonitorAlarmInfo 停電監視機能で使用する警報情報
     * @param powerfailInfo 警報キャッシュから取得した停電情報
     */
    private void setPowerfailInfo(
            PowerfailMonitorAlarmInfo powerfailMonitorAlarmInfo,
            PowerfailInfo powerfailInfo) {

        // 監視装置ID
        powerfailMonitorAlarmInfo.setSotiId(powerfailInfo.getKansiId());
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
        // 停電回数
        powerfailMonitorAlarmInfo.setTeidenNum(powerfailInfo.getTeidenNum());
        // 累積経過秒
        powerfailMonitorAlarmInfo.setTotalSec(powerfailInfo.getTotalSec());
        // 累積日時識別
        powerfailMonitorAlarmInfo.setTotalDtSbt(powerfailInfo.getTotalDtSbt());
        // 警報識別ＣＤ
        powerfailMonitorAlarmInfo.setKeihoSibtCd(powerfailInfo.getKeihoSibtCd());
        // 対応分類ＣＤ
        powerfailMonitorAlarmInfo.setTaioubunruiCd(powerfailInfo.getTaioubunruiCd());
        // 対応分類名称
        powerfailMonitorAlarmInfo.setTaioubunruiNm(powerfailInfo.getTaioubunruiNm());
        // Ｍ系異常
        powerfailMonitorAlarmInfo.setMTroublecFlg(powerfailInfo.getMTroublecFlg());
        // 発生復旧フラグ
        powerfailMonitorAlarmInfo.setHeHuFlg(powerfailInfo.getHanteiHeHuFlg());
        // 設置フロアＣＤ
        powerfailMonitorAlarmInfo.setFloorCd(powerfailInfo.getFloorCd());
        // 装置資産管理会社ＣＤ
        powerfailMonitorAlarmInfo.setSSisnkaiCd(powerfailInfo.getSisnkaiSoCd());
        // 装置資産管理事業所ＣＤ
        powerfailMonitorAlarmInfo.setSisnjgshCd(powerfailInfo.getSisnkaiOfficeCd());
        // 設備Ｉ／Ｆ種別
        powerfailMonitorAlarmInfo.setSotiIfCd(powerfailInfo.getSotiIfCd());
        // 業拡装置フラグ
        powerfailMonitorAlarmInfo.setGyksotiFlg(powerfailInfo.getGyksotiFlg());
        //v3_2-365 追加開始
        //特異情報有無フラグ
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
            PowerfailMonitorAlarmInfo powerfailMonitorAlarmInfo,
            UdgenAlarmInfo udgenAlarmInfo) {

        // 発生中警報情報のＥＮＧ（運転）
        powerfailMonitorAlarmInfo.setEngOpeCnt(udgenAlarmInfo.getEngOpeCnt());
        // 発生中警報情報のＥＮＧ（故障）
        powerfailMonitorAlarmInfo.setEngTrblCnt(udgenAlarmInfo.getEngTrblCnt());
        // 発生中警報情報のＥＮＧ（運転）（共有）
        powerfailMonitorAlarmInfo.setEngOpeComCnt(udgenAlarmInfo.getEngOpeComCnt());
        // 発生中警報情報のＥＮＧ（故障）（共有）
        powerfailMonitorAlarmInfo.setEngTrblComCnt(udgenAlarmInfo.getEngTrblComCnt());
    }

    /**
     * <p>[概 要] 警報キャッシュから取得した設備運転状態情報を警報情報に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param powerfailMonitorAlarmInfo 停電監視機能で使用する警報情報
     * @param billInfo ビル情報
     * @param udgenAlarmInfo 発生中警報情報
     * @param nowDateGetTime 現在時刻(ミリ秒)
     */
    private void setEquipOpeStatInfo(
            PowerfailMonitorAlarmInfo powerfailMonitorAlarmInfo,
            BillInfo billInfo,
            UdgenAlarmInfo udgenAlarmInfo,
            long nowDateGetTime) {

        // ビル情報に紐付く設備運転状態情報取得
        List equipOpeStatInfoList = billInfo.getEquipOpeStatInfoList();

        // 最短のエンジン運転可能残時間
        int shortestEngOpeImTm = Integer.MAX_VALUE;
        // 最短の蓄電池(-48V)放電残時間
        int shortestBat48VOpeImTm = Integer.MAX_VALUE;
        // 最短の蓄電池(その他)放電残時間
        int shortestBatOtherOpeImTm = Integer.MAX_VALUE;

        // 設備運転状態リストのサイズ
        int equipOpeStatInfoListCount = equipOpeStatInfoList.size();
        for (int i = 0; i < equipOpeStatInfoListCount; i++) {

            EquipOpeStatInfo equipOpeStatInfo = (EquipOpeStatInfo)equipOpeStatInfoList.get(i);

            // エンジン・蓄電池CDがエンジンの場合
            if (equipOpeStatInfo.getEngbatsbtCd().equals(EngBatSbtCdConstants.ENGINE)) {

                // ENG台数カウントアップ
                powerfailMonitorAlarmInfo.incEngCnt();
            }

            // 発生中警報情報のＥＮＧ（運転）件数が0件以下
            // かつ発生中警報情報の蓄電池放電中件数が0件以下の場合
            if ((udgenAlarmInfo.getEngOpeCnt() <= 0)
                    && (udgenAlarmInfo.getAccumuDischgCnt() <= 0)) {

                // 警報情報は取得しない
                continue;
            }

            // ビル情報に紐付く警報情報を格納するリストを取得
            List alarmInfoList = billInfo.findAlarmInfoList(new PowerfailMonitorTargetFinder());

            int alarmInfoListCount = alarmInfoList.size();
            for (int j = 0; j < alarmInfoListCount; j++) {

                AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(j);

                // 警報情報の監視装置IDと設備運転状態情報の監視装置IDが同じ場合
                if (alarmInfo.getSotiId().equals(equipOpeStatInfo.getSotiId())) {

                    // エンジン・蓄電池CDがエンジンの場合
                    // かつエンジンが運転中の場合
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
                        int engOpeImTm = equipOpeStatInfo.getUntenImTm();
                        //v3_1-99 変更終了
                        // CW22-0227SI 修正終了

                        // 運転中エンジンの運転可能残時間が小さい場合
                        if (engOpeImTm < shortestEngOpeImTm) {

                            // 運転中エンジンの警報発生日時を設定
                            powerfailMonitorAlarmInfo.setEngAlarmGenDt(alarmInfo.getAlarmGenDt());
                            // 運転中エンジンの警報日時識別を設定
                            powerfailMonitorAlarmInfo.setEngUntenKeihoDtSbt(alarmInfo.getGenKeihoDtSbt());
                            // 運転中エンジンの運転可能残時間を設定
                            powerfailMonitorAlarmInfo.setEngUntenImTm(equipOpeStatInfo.getUntenImTm());
                            // 最短のエンジン運転可能残時間を設定
                            shortestEngOpeImTm = engOpeImTm;
                        }
                    // エンジン・蓄電池CDが蓄電池(-48V)の場合
                    // かつ蓄電池が放電の場合
                    } else if ((equipOpeStatInfo.getEngbatsbtCd().equals(EngBatSbtCdConstants.BAT_48V))
                            && (alarmInfo.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_DISCHARGE)) {

                        // 放電中蓄電池(-48V)運転可能残時間を取得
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
                            // 放電中蓄電池(-48V)の放電残時間を設定
                            powerfailMonitorAlarmInfo.setBat48VUntenImTm(equipOpeStatInfo.getUntenImTm());
                            // 最短の蓄電池(-48V)放電残時間を設定
                            shortestBat48VOpeImTm = bat48VOpeImTm;
                        }

                        // 蓄電池(-48V)カウントアップ
                        powerfailMonitorAlarmInfo.incBat48VAccumuDischgCnt();
                    // エンジン・蓄電池CDが蓄電池(その他)の場合
                    // かつ蓄電池放電中の場合
                    } else if ((equipOpeStatInfo.getEngbatsbtCd().equals(EngBatSbtCdConstants.BAT_OTHER))
                            && (alarmInfo.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_DISCHARGE)) {

                        // 放電中蓄電池(その他)運転可能残時間を取得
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
                            // 放電中蓄電池(その他)の放電残時間を設定
                            powerfailMonitorAlarmInfo.setBatOtherUntenImTm(equipOpeStatInfo.getUntenImTm());
                            // 最短の蓄電池(その他)放電残時間を設定
                            shortestBatOtherOpeImTm = batOtherOpeImTm;
                        }

                        // 蓄電池(その他)カウントアップ
                        powerfailMonitorAlarmInfo.incBatOtherAccumuDischgCnt();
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
     * <p>[詳 細] 停電確認受信時に使用されます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
     * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 2007/01/16 原口 雅則 初版
     */
    private static final class PowerfailMonitorTargetFinder implements IAlarmInfoFinder {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: PowerfailMonitorPowerfailConfirmCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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

            // 発生・復旧識別が「発生」、かつ、地気端子種別が
            // (「エンジン運転」「エンジン故障」「蓄電池放電」のいずれか)の場合
            return (alarmInfo != null)
                && (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING)
                && ((alarmInfo.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_OPERATION)
                    || (alarmInfo.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_TROUBLE)
                    || (alarmInfo.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_DISCHARGE));
        }
    }
}

/*
 * $Log: PowerfailMonitorPowerfailConfirmCacheReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
