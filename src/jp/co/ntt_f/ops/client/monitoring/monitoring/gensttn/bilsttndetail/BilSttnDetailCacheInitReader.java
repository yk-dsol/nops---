package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheReader;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.IAlarmInfoFinder;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MeasValInfo;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KyoyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ビル状況詳細機能で使用する警報キャッシュの参照処理です。</p>
 * <p>[詳 細] 初期表示の際に使用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/09/27 CWK2-0484 対応。
 *            2005/11/29 CWK2-0190 PT 対応。
 *            2006/08/04 CWK2-0076 MA  対応。
 *            2007/1/09 v2_2-22,28変更
 *            2007/3/23  CW22-0154SI 修正</p>
 * <p>Copyright(c) 2005,2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 辻本 雅章
 * @author 2006/08/04 梶村 健太 CWK2-0076 MA  バグ修正
 * @author 2007/1/09 田中 久夫 v2_2-22,28変更
 * @author 2007/3/23 田中 久夫 CW22-0154SI バグ修正
 */
public class BilSttnDetailCacheInitReader extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnDetailCacheInitReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(BilSttnDetailCacheInitReader.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    BilSttnDetailCacheInitReader() {
    }

    /**
     * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
     * <p>[詳 細] 警報キャッシュからビル状況詳細機能で必要となるデータを取得し、取得した
     *            データをビル状況詳細機能で使用する警報情報のコレクションに格納して返します。</p>
     * <p>[備 考] 該当ビル情報が存在しなかった場合、 null を返す。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @return 警報キャッシュから読み取った情報を格納したコレクション
     */
    public Collection readCache(Object readHelper) {

        // 初期表示
        String billId = (String) readHelper;

        // ビル情報を取得
        BillInfo billInfo = getBillInfo(billId);

        // 該当のビル情報が存在しない場合、nullを返却
        if (billInfo == null) {
            return null;
        }

        // ビル情報（キャッシュ）から、ビル情報（画面オブジェクト）を生成する
        BilSttnDetailBillInfo bilSttnDetailBillInfo = createBilSttnDetailBillInfo(billInfo);
        // ビル情報に紐付く警報情報を格納するリストを取得
        List alarmInfoList = billInfo.findAlarmInfoList(new BilSttnDetailTargetFinder());

        // ビル情報に緋づく警報情報に対する処理
        int alarmInfoListCount = (alarmInfoList != null ? alarmInfoList.size() : 0);
        for (int i = 0; i < alarmInfoListCount; i++) {
            // 警報情報を取得する
            AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(i);

            // 共有警報であるかを判定し件数をカウントする
            countComCnt(bilSttnDetailBillInfo, alarmInfo);

            // ビル状況詳細機能で使用する警報情報を追加（ビル情報に）
            bilSttnDetailBillInfo.getAlarmInfoList().add(createBilSttnDetailAlarmInfo(alarmInfo));
        }

        // 警報キャッシュから読み取った情報を格納する結果リスト
        List bufferBilInfoList = new ArrayList();
        // ビル情報を返却用コレクションに設定
        bufferBilInfoList.add(bilSttnDetailBillInfo);

        if (MHH.isDebug()) {
            MHH.debug("bufferAlarmInfoList：" + bufferBilInfoList);
        }

        return bufferBilInfoList;
    }

    /**
     * <p>[概 要] ビル情報（キャッシュ）からビル情報（画面オブジェクト）を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/3/23 CW22-0154SI対応により修正</p>
     * @param billInfo ビル情報（警報キャッシュ）
     * @return ビル情報（画面情報を格納するオブジェクト）
     */
    private BilSttnDetailBillInfo createBilSttnDetailBillInfo(BillInfo billInfo) {

        BilSttnDetailBillInfo bilSttnDetailBillInfo = new BilSttnDetailBillInfo();

        // ビルＩＤ
        bilSttnDetailBillInfo.setBillId(billInfo.getBillId());
        // ブロック支店ＣＤ
        bilSttnDetailBillInfo.setSitenCd(billInfo.getSitenCd());
        // ブロック支店名称
        bilSttnDetailBillInfo.setSitenNm(billInfo.getSitenNm());
        // 県域支店ＣＤ
        bilSttnDetailBillInfo.setEigyoCd(billInfo.getEigyoCd());
        // 県域支店名称
        bilSttnDetailBillInfo.setEigyoNm(billInfo.getEigyoNm());
        // サービスセンタＣＤ
        bilSttnDetailBillInfo.setScCd(billInfo.getScCd());
        // サービスセンタ名称
        bilSttnDetailBillInfo.setScNm(billInfo.getScNm());
        // ビルランクＣＤ
        bilSttnDetailBillInfo.setBlrankCd(billInfo.getBlrankCd());
        // ビルランク記号
        bilSttnDetailBillInfo.setBillRkMark(billInfo.getBillRk());
        // ビル名称
        bilSttnDetailBillInfo.setBillNm(billInfo.getBillNm());
        // ビル読み仮名
        bilSttnDetailBillInfo.setBillKnm(billInfo.getBillKnm());
        // 監視資産管理会社ＣＤ
        bilSttnDetailBillInfo.setKSisnkaiCd(billInfo.getKSisnkaiCd());
        // 監視資産管理会社名称
        bilSttnDetailBillInfo.setKSisnkaiNm(billInfo.getKSisnkaiNm());
        // 入局状態
        bilSttnDetailBillInfo.setEnterStat(billInfo.getEnterStat());
        // 特定作業中フラグ
        bilSttnDetailBillInfo.setTokuteiOnFlg(billInfo.getTokuteiOnFlg());
        // エンジン有無
        bilSttnDetailBillInfo.setEngFlag(billInfo.getEngFlag());
        // 通信異常(共有)件数
        bilSttnDetailBillInfo.setCommTrblComCnt(billInfo.getUdgenAlarmInfo().getCommTrblComCnt());
        // 停電(共有)件数
        bilSttnDetailBillInfo.setPowerFailComCnt(billInfo.getUdgenAlarmInfo().getPowerFailComCnt());
        // B系(共有)件数
        bilSttnDetailBillInfo.setBcComCnt(billInfo.getUdgenAlarmInfo().getBcComCnt());
        // ENG(運転)(共有)件数
        bilSttnDetailBillInfo.setEngOpeComCnt(billInfo.getUdgenAlarmInfo().getEngOpeComCnt());
        // ENG(故障)(共有)件数
        bilSttnDetailBillInfo.setEngTrblComCnt(billInfo.getUdgenAlarmInfo().getEngTrblComCnt());
        // 通信異常件数
        bilSttnDetailBillInfo.setCommTrblCnt(billInfo.getUdgenAlarmInfo().getCommTrblMnCnt());
        // 停電件数
        bilSttnDetailBillInfo.setPowerFailCnt(billInfo.getUdgenAlarmInfo().getPowerFailMnCnt());
        // B系件数
        bilSttnDetailBillInfo.setBcCnt(billInfo.getUdgenAlarmInfo().getSmjBCnt()
                + billInfo.getUdgenAlarmInfo().getMjBCnt()
                + billInfo.getUdgenAlarmInfo().getMnBCnt()
                + billInfo.getUdgenAlarmInfo().getCommTrblBCnt()
                + billInfo.getUdgenAlarmInfo().getPowerFailBCnt());
        // ENG(運転)件数
        bilSttnDetailBillInfo.setEngOpeCnt(billInfo.getUdgenAlarmInfo().getEngOpeCnt());
        // ENG(故障)件数
        bilSttnDetailBillInfo.setEngTrblCnt(billInfo.getUdgenAlarmInfo().getEngTrblCnt());

        //CW22-0154SI 追加開始
        //監視対象ビルフラグを設定
        bilSttnDetailBillInfo.setBillMonitoringTargetFlg(billInfo.getBillMonitoringTargetFlg());
        //CW22-0154SI 追加終了

        return bilSttnDetailBillInfo;
    }

    /**
     * <p>[概 要] 共有警報であるかを判定し件数をカウントする。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilInfo 画面表示用ビル情報
     * @param aInfo 警報情報（警報キャッシュ）
     */
    private void countComCnt(BilSttnDetailBillInfo bilInfo, AlarmInfo aInfo) {
        // 共有警報でない場合
        if (aInfo.getKyoyuFlg() != KyoyuFlgConstants.EXIST) {
            countComCntProcess(bilInfo, aInfo);
        // 共有警報の場合
        } else {
            countComCntExist(bilInfo, aInfo);
        }
    }

    /**
     * <p>[概 要] 共有警報の件数をカウントする。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilInfo 画面表示用ビル情報
     * @param aInfo 警報情報（警報キャッシュ）
     */
    private void countComCntExist(BilSttnDetailBillInfo bilInfo, AlarmInfo aInfo) {
        // Ｍ系である
        if (aInfo.getMbFlg() == MbFlgConstants.M) {

            // 警報種別の判別
            switch (aInfo.getKeihousbtCd()) {
                // 通信異常の場合
                case KeihouSbtCdConstants.COMM_TROUBLE:
                    // 自ビルで発生した発生中警報情報の通信異常(共有)件数を 1加算
                    bilInfo.incSelfCommTrblComCnt();
                    break;
                // 停電の場合
                case KeihouSbtCdConstants.POWER_FAILURE:
                    // 自ビルで発生した発生中警報情報の停電(共有)件数を 1加算
                    bilInfo.incSelfPowerFailComCnt();
                    break;
                default:
                    break;
            }
            // 地気端子種別の判別
            switch (aInfo.getTikitansisbtCd()) {
                // ＥＮＧ（運転）の場合
                case TikiTansiSbtCdConstants.ENGINE_OPERATION:
                    // 自ビルで発生した発生中警報情報のENG(運転)(共有)件数を 1加算
                    bilInfo.incSelfEngOpeComCnt();
                    break;
                // ＥＮＧ（故障）の場合
                case TikiTansiSbtCdConstants.ENGINE_TROUBLE:
                    // 自ビルで発生した発生中警報情報のENG(故障)(共有)件数を 1加算
                    bilInfo.incSelfEngTrblComCnt();
                    break;
                default:
                    break;
            }
        // Ｂ系である
        } else if (aInfo.getMbFlg() == MbFlgConstants.BKUPRE) {
            bilInfo.incSelfBcComCnt();
        }
    }

    /**
     * <p>[概 要] 共有警報でない警報の件数をカウントする。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilInfo 画面表示用ビル情報
     * @param aInfo 警報情報（警報キャッシュ）
     */
    private void countComCntProcess(BilSttnDetailBillInfo bilInfo, AlarmInfo aInfo) {
        // Ｍ系である
        if (aInfo.getMbFlg() == MbFlgConstants.M) {

            // 警報種別の判別
            switch (aInfo.getKeihousbtCd()) {
                // 通信異常の場合
                case KeihouSbtCdConstants.COMM_TROUBLE:
                    // 自ビルで発生した発生中警報情報の通信異常件数を 1加算
                    bilInfo.incSelfCommTrblCnt();
                    break;
                // 停電の場合
                case KeihouSbtCdConstants.POWER_FAILURE:
                    // 自ビルで発生した発生中警報情報の停電件数を 1加算
                    bilInfo.incSelfPowerFailCnt();
                    break;
                default:
                    break;
            }
            // 地気端子種別の判別
            switch (aInfo.getTikitansisbtCd()) {
                // ＥＮＧ（運転）の場合
                case TikiTansiSbtCdConstants.ENGINE_OPERATION:
                    // 自ビルで発生した発生中警報情報のENG(運転)件数を 1加算
                    bilInfo.incSelfEngOpeCnt();
                    break;
                // ＥＮＧ（故障）の場合
                case TikiTansiSbtCdConstants.ENGINE_TROUBLE:
                    // 自ビルで発生した発生中警報情報のENG(故障)件数を 1加算
                    bilInfo.incSelfEngTrblCnt();
                    break;
                default:
                    break;
            }
        // Ｂ系である
        } else if (aInfo.getMbFlg() == MbFlgConstants.BKUPRE) {
            // 警報種別の判別
            switch (aInfo.getKeihousbtCd()) {
                // SMJ、MJ、MN、通信異常、停電の場合
                case KeihouSbtCdConstants.SMJ:
                case KeihouSbtCdConstants.MJ:
                case KeihouSbtCdConstants.MN:
                case KeihouSbtCdConstants.COMM_TROUBLE:
                case KeihouSbtCdConstants.POWER_FAILURE:
                    // 自ビルで発生した発生中警報情報のＢ系件数を 1加算
                    bilInfo.incSelfBcCnt();
                    break;
                default:
                    break;
            }
        }
    }

    /**
     * <p>[概 要] 警報情報（キャッシュ）から警報情報（画面オブジェクト）を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-22,28変更</p>
     * @param cacheArmInfo 警報情報（警報キャッシュ）
     * @return 画面表示用警報情報
     */
    private BilSttnDetailAlarmInfo createBilSttnDetailAlarmInfo(AlarmInfo cacheArmInfo) {
        // ビル状況詳細機能で使用する警報情報を生成
        BilSttnDetailAlarmInfo billSttnDetailAlarmInfo = new BilSttnDetailAlarmInfo();

        // 発生警報ＩＤ
        billSttnDetailAlarmInfo.setGenId(cacheArmInfo.getGenId());
        // 復旧警報ＩＤ
        billSttnDetailAlarmInfo.setRestId(cacheArmInfo.getRestId());
        // Ｍ系・簡易ＲＥ識別フラグ
        billSttnDetailAlarmInfo.setMbFlg(cacheArmInfo.getMbFlg());
        // 発生・復旧識別フラグ
        billSttnDetailAlarmInfo.setGenRestDisting(cacheArmInfo.getGenRestDisting());
        // 警報内容ＣＤ
        billSttnDetailAlarmInfo.setKeihouCd(cacheArmInfo.getKeihouCd());
        // 最新警報内容名称
        billSttnDetailAlarmInfo.setNewestKeihouNm(cacheArmInfo.getNewestKeihouNm());
        // 警報種別ＣＤ
        billSttnDetailAlarmInfo.setKeihousbtCd(cacheArmInfo.getKeihousbtCd());
        // 最新警報種別名称
        billSttnDetailAlarmInfo.setNewestKeihousbtNm(cacheArmInfo.getNewestKeihousbtNm());
        // 地気端子種別
        billSttnDetailAlarmInfo.setTikitansisbtCd(cacheArmInfo.getTikitansisbtCd());
        // 警報識別ＣＤ
        billSttnDetailAlarmInfo.setKeihoSibtCd(cacheArmInfo.getKeihoSibtCd());
        // 警報識別詳細ＣＤ
        billSttnDetailAlarmInfo.setKeihoSistCd(cacheArmInfo.getKeihoSistCd());
        // 最新対応分類ＣＤ
        // CWK2-0076MA 修正開始
        //billSttnDetailAlarmInfo.setTaioubunruiCd(cacheArmInfo.getTaioubunruiCd());
        billSttnDetailAlarmInfo.setTaioubunruiCd(cacheArmInfo.getNewestTaioubunruiCd());
        // CWK2-0076MA 修正終了
        // 最新対応分類名称
        billSttnDetailAlarmInfo.setNewestTaioubunruiNm(cacheArmInfo.getNewestTaioubunruiNm());
        // 最新共有フラグ
        // CWK2-0076MA 修正開始
        //billSttnDetailAlarmInfo.setKyoyuFlg(cacheArmInfo.getKyoyuFlg());
        billSttnDetailAlarmInfo.setKyoyuFlg(cacheArmInfo.getNewestKyoyuFlg());
        // CWK2-0076MA 修正終了
        // 設備I/F種別
        billSttnDetailAlarmInfo.setSotiIfCd(cacheArmInfo.getSotiIfCd());
        // 警報発生日時
        billSttnDetailAlarmInfo.setAlarmGenDt(cacheArmInfo.getAlarmGenDt());
        // 警報日時識別(発生)
        billSttnDetailAlarmInfo.setGenKeihoDtSbt(cacheArmInfo.getGenKeihoDtSbt());
        // 発生中画面表示フラグ
        billSttnDetailAlarmInfo.setUdgenScrDispFlg(cacheArmInfo.getUdgenScrDispFlg());
        // 診断グループ識別（発生）
        billSttnDetailAlarmInfo.setGenShindanG(cacheArmInfo.getGenShindanG());
        //v2_2-22 変更開始
        //警報情報の診断情報採取状態フラグ
        billSttnDetailAlarmInfo.setShindanStateFlag(cacheArmInfo.getShindanStateFlg());
        //v2_2-22 変更終了
        // 最新RE試験中フラグ
        billSttnDetailAlarmInfo.setNewestResikenFlg(cacheArmInfo.getNewestResikenFlg());
        // 最新停電マスク中フラグ
        billSttnDetailAlarmInfo.setNewestTidenmskcFlg(cacheArmInfo.getNewestTidenmskcFlg());
        // 最新警報マスク中フラグ
        billSttnDetailAlarmInfo.setNewestKeihoMskcFlg(cacheArmInfo.getNewestKeihoMskcFlg());
        // 最新新設中試験モードフラグ
        billSttnDetailAlarmInfo.setNewestSinsetuFlg(cacheArmInfo.getNewestSinsetuFlg());
        // 最新対応中フラグ
        billSttnDetailAlarmInfo.setNewestTaiocyuFlg(cacheArmInfo.getNewestTaiocyuFlg());
        // 最新遠隔試験中フラグ
        billSttnDetailAlarmInfo.setNewestEnsikenFlg(cacheArmInfo.getNewestEnsikenFlg());
        // 最新多発警報マスク中フラグ
        billSttnDetailAlarmInfo.setNewestManyMaskFlg(cacheArmInfo.getNewestManyMaskFlg());
        // 最新設定値識別CD1
        billSttnDetailAlarmInfo.setNewestSetteisbtCd1(cacheArmInfo.getNewestSetteisbtCd1());
        // 最新しきい値１設定値
        billSttnDetailAlarmInfo.setNewestTm1Value(cacheArmInfo.getNewestTm1Value());
        // 最新設定値識別CD2
        billSttnDetailAlarmInfo.setNewestSetteisbtCd2(cacheArmInfo.getNewestSetteisbtCd2());
        // 最新しきい値２設定値
        billSttnDetailAlarmInfo.setNewestTm2Value(cacheArmInfo.getNewestTm2Value());
        // 最新装置試験中フラグ
        billSttnDetailAlarmInfo.setNewestSikenFlg(cacheArmInfo.getNewestSikenFlg());
        // 監視装置ＩＤ
        billSttnDetailAlarmInfo.setSotiId(cacheArmInfo.getSotiId());
        // 最新設置フロアＣＤ
        // CWK2-0076MA 修正開始
        //billSttnDetailAlarmInfo.setFloorCd(cacheArmInfo.getFloorCd());
        billSttnDetailAlarmInfo.setFloorCd(cacheArmInfo.getNewestFloorCd());
        // CWK2-0076MA 修正終了
        // 最新設置フロア名称
        billSttnDetailAlarmInfo.setNewestFloorNm(cacheArmInfo.getNewestFloorNm());
        // 最新Ｍ系異常中フラグ
        billSttnDetailAlarmInfo.setNewestMTroublecFlg(cacheArmInfo.getNewestMTroublecFlg());
        // 機器品名ＣＤ
        billSttnDetailAlarmInfo.setKikiCd(cacheArmInfo.getKikiCd());
        // 最新監視装置名称（共通）
        billSttnDetailAlarmInfo.setNewestSotNm1(cacheArmInfo.getNewestSotNm1());
        // 最新監視装置名称（個別）
        billSttnDetailAlarmInfo.setNewestSotNm2(cacheArmInfo.getNewestSotNm2());
        // 最新号器
        billSttnDetailAlarmInfo.setNewestGoki(cacheArmInfo.getNewestGoki());
        // 最新ユニット台数
        billSttnDetailAlarmInfo.setNewestUnitSu(cacheArmInfo.getNewestUnitSu());
        // 監視設備資産管理会社ＣＤ
        billSttnDetailAlarmInfo.setSSisnkaiCd(cacheArmInfo.getSSisnkaiCd());
        // 最新監視設備資産管理会社名称
        billSttnDetailAlarmInfo.setNewestSSisnkaiNm(cacheArmInfo.getNewestSSisnkaiNm());
        // 資産管理事業所ＣＤ
        billSttnDetailAlarmInfo.setSisnjgshCd(cacheArmInfo.getSisnjgshCd());
        // 最新資産管理事業所名称
        billSttnDetailAlarmInfo.setNewestSisnjgshNm(cacheArmInfo.getNewestSisnjgshNm());
        // 警報情報に紐付く発生計測値情報を格納するリストを取得
        List genMeasValInfoList = cacheArmInfo.getGenMeasValInfoList();

        // 計測値に対する処理
        int genMeasValInfoListCount = 0;
        if (genMeasValInfoList != null) {
            genMeasValInfoListCount = genMeasValInfoList.size();
        }

        for (int k = 0; k < genMeasValInfoListCount; k++) {

            MeasValInfo measValInfo = (MeasValInfo) genMeasValInfoList.get(k);

            // 発生状況一覧機能で使用する計測値情報を生成
            BilSttnDetailMeasValInfo bilSttnDetailMeasValInfo = new BilSttnDetailMeasValInfo();

            // 発生計測値情報の最新計測内容名称
            bilSttnDetailMeasValInfo.setNewestKeisokuNm(measValInfo.getNewestKeisokuNm());
            // 発生計測値情報の計測値
            bilSttnDetailMeasValInfo.setKeisoku(measValInfo.getKeisoku());
            // 発生計測値情報の極性
            bilSttnDetailMeasValInfo.setKyokusei(measValInfo.getKyokusei());
            // 発生計測値情報の最新計測単位名称
            bilSttnDetailMeasValInfo.setNewestKeisokutaniNm(measValInfo.getNewestKeisokutaniNm());
            // 発生計測値情報の計測端子種別CD
            bilSttnDetailMeasValInfo.setKeisokutansisbtCd(measValInfo.getKeisokutansisbtCd());
            // 発生計測値情報のしきい値設定値
            bilSttnDetailMeasValInfo.setSikiValue(measValInfo.getSikiValue());
            // 発生計測値情報の計測値エラーコード
            bilSttnDetailMeasValInfo.setKeisokuErrCd(measValInfo.getKeisokuErrCd());
            // 発生計測値情報の設定値識別CD
            bilSttnDetailMeasValInfo.setSetteisbtCd(measValInfo.getSetteisbtCd());
            // 発生計測値情報の最新設定値識別名称
            bilSttnDetailMeasValInfo.setNewestSetteisbtNm(measValInfo.getNewestSetteisbtNm());
            //v2_2-28 追加行
            // 発生計測値情報の設定値状態識別CD
            bilSttnDetailMeasValInfo.setSetteiJyotaiSbtCd(measValInfo.getSetteiStatSbtCd());
            // 警報情報の発生計測値情報に追加（参照）
            billSttnDetailAlarmInfo.getGenMeasValInfoList().add(bilSttnDetailMeasValInfo);
        }
        return billSttnDetailAlarmInfo;
    }

    /**
     * <p>[概 要] ビル状況詳細機能で使用する初期表示対象の警報情報抽出条件です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 辻本 雅章
     */
    private static final class BilSttnDetailTargetFinder implements IAlarmInfoFinder {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BilSttnDetailCacheInitReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] 指定された警報情報が抽出条件に一致するかどうかを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param alarmInfo 警報情報
         * @return 抽出条件に一致する場合は true、そうでなければ false
         */
        public boolean isTargetAlarmInfo(AlarmInfo alarmInfo) {
            BilSttnDetailComAlarmKindInfo alarmKindInfo
                    = BilSttnDetailComAlarmKindInfo.getInstance();

            // １．発生中画面表示フラグが【表示】
            // ２．警報種別が表示対象（グレーアウト）
            if (alarmInfo != null
                    && alarmInfo.isDispBillAlarm()
                    && !alarmKindInfo.isGenComAlarmKindInfo(alarmInfo.getKeihousbtCd())) {
                return true;
            }
            return false;
        }
    }
}

/*
 * $Log: BilSttnDetailCacheInitReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */