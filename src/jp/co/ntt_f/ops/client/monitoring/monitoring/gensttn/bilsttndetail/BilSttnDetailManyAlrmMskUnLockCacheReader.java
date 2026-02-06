package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.ManyAlrmMskUnLockEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheReader;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.IAlarmInfoFinder;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MeasValInfo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ビル状況詳細機能多発マスク解除イベントで使用する警報キャッシュの参照処理です。</p>
 * <p>[詳 細] 初期表示または非同期電文受信の際に使用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/09/27 CWK2-0484 対応。
 *            2005/11/29 CWK2-0190 PT 対応。
 *            2006/08/04 CWK2-0076 MA 対応。
 *            2007/3/23  CW22-0154SI 修正 </p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 辻本 雅章
 * @author 2006/08/04 梶村 健太 CWK2-0076 MA  バグ修正
 * @author 2007/3/23 田中 久夫 CW22-0154SI バグ修正
 */
final class BilSttnDetailManyAlrmMskUnLockCacheReader extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnDetailManyAlrmMskUnLockCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(BilSttnDetailManyAlrmMskUnLockCacheReader.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    BilSttnDetailManyAlrmMskUnLockCacheReader() {
    }

    /**
     * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
     * <p>[詳 細] 警報キャッシュから多発マスク解除イベントで必要となるデータを取得し、取得した
     *            データを多発マスク解除イベントで使用する警報情報のコレクションに格納して返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @return 警報キャッシュから読み取った情報を格納したコレクション
     */
    public Collection readCache(Object readHelper) {
        // 非同期警報受信通知イベントのパラメータ情報を取得
        ManyAlrmMskUnLockEventParameters eventParameters = (ManyAlrmMskUnLockEventParameters) readHelper;

        // 指定されたビルIDに関連するビル情報を取得
        BillInfo billInfo = this.getBillInfo(eventParameters.getBillId());

        // 該当のビル情報が存在しない場合
        if (billInfo == null) {
            return null;
        }

        // ビル情報（キャッシュ）から、ビル情報（画面オブジェクト）を生成する
        BilSttnDetailBillInfo bilSttnDetailBillInfo = createBilSttnDetailBillInfo(billInfo);
        // ビル情報に紐付く指定された発生警報IDに関連する警報情報を格納するリストを取得
        List alarmInfoList = billInfo.findAlarmInfoList(
                new ManyAlrmMskUnLockTargetFinder(eventParameters));

        // ビル情報に緋づく警報情報に対する処理
        int alarmInfoListCount = (alarmInfoList != null ? alarmInfoList.size() : 0);
        for (int i = 0; i < alarmInfoListCount; i++) {
            // 警報情報を取得する
            AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(i);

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
     * <p>[概 要] 警報情報（キャッシュ）から警報情報（画面オブジェクト）を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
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
            // 警報情報の発生計測値情報に追加（参照）
            billSttnDetailAlarmInfo.getGenMeasValInfoList().add(bilSttnDetailMeasValInfo);
        }
        return billSttnDetailAlarmInfo;
    }

    /**
     * <p>[概 要] ビル状況詳細機能多発マスク解除イベントで使用する初期表示対象の警報情報抽出条件です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 辻本 雅章
     */
    private static final class ManyAlrmMskUnLockTargetFinder implements IAlarmInfoFinder {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BilSttnDetailManyAlrmMskUnLockCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * 警報内容コードです。
         */
        private int keihouCd;

        /**
         * 警報種別コードです。
         */
        private int keihousbtCd;

        /**
         * 警報識別コードです。
         */
        private int keihoSibtCd;

        /**
         * 警報識別詳細コードです。
         */
        private int keihoSistCd;

        /**
         * 監視装置ＩＤです。
         */
        private String sotiId;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param eventParameters イベントパラメータ
         */
        private ManyAlrmMskUnLockTargetFinder(ManyAlrmMskUnLockEventParameters eventParameters) {

            // 警報内容ＣＤ
            this.keihouCd = eventParameters.getKeihouCd();
            // 警報種別ＣＤ
            this.keihousbtCd = eventParameters.getKeihousbtCd();
            // 警報識別ＣＤ
            this.keihoSibtCd = eventParameters.getKeihoSibtCd();
            // 警報識別詳細ＣＤ
            this.keihoSistCd = eventParameters.getKeihoSistCd();
            // 監視装置ＩＤ
            this.sotiId = eventParameters.getSotiId();

        }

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

            if (alarmInfo == null) {
                return false;
            }

            // 発生中画面表示フラグが非表示
            if (!alarmInfo.isDispBillAlarm()) {
                return false;
            }

            // 警報種別が表示対象外
            if (alarmKindInfo.isGenComAlarmKindInfo(alarmInfo.getKeihousbtCd())) {
                return false;
            }

            // 警報キャッシュ抽出条件
            // 警報情報．発生・復旧識別 == "発生"かつ、
            // 警報情報．警報内容ＣＤ == イベントパラメータ．警報内容ＣＤかつ、
            // 警報情報．警報種別ＣＤ == イベントパラメータ．警報種別ＣＤかつ、
            // 警報情報．警報識別ＣＤ == イベントパラメータ．警報識別ＣＤかつ、
            // 警報情報．警報識別詳細ＣＤ == イベントパラメータ．警報識別詳細ＣＤかつ、
            // 警報情報．監視装置ＩＤ == イベントパラメータ．監視装置ＩＤの場合
            if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                    && alarmInfo.getKeihouCd() == keihouCd
                    && alarmInfo.getKeihousbtCd() == keihousbtCd
                    && alarmInfo.getKeihoSibtCd() == keihoSibtCd
                    && alarmInfo.getKeihoSistCd() == keihoSistCd
                    && alarmInfo.getSotiId().equals(sotiId)
                    && !alarmKindInfo.isGenComAlarmKindInfo(alarmInfo.getKeihousbtCd())) {

                // trueを返却します。
                return true;

            }

            // 抽出条件に当てはまらない場合、falseを返却します。
            return false;

        }
    }
}

/*
 * $Log: BilSttnDetailManyAlrmMskUnLockCacheReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */