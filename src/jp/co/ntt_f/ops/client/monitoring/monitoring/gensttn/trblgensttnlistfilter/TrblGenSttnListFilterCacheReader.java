package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlistfilter;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IMonitoringEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheReader;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.IAlarmInfoFinder;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MeasValInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListComAlarmKindInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListMeasValInfo;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 故障発生状況一覧（フィルタ）機能で使用する警報キャッシュの参照処理です。</p>
 * <p>[詳 細] 初期表示または非同期電文受信または状態変化受信の際に使用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/08/04 CWK2-0069 MA  対応。
 *            2006/08/30 CWK2-0035 MA  対応。
 *            2006/12/22 v2_2-22 変更
 *            2007/09/25 v3_1-20 変更
 *            2026/04/20 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 * @author 2006/08/04 梶村 健太 CWK2-0069 MA  バグ修正
 * @author 2006/08/30 原口 雅則 CWK2-0035 MA  バグ修正
 * @author 2006/12/22 李 可 v2_2-22 変更
 * @author 2007/09/25 方 頴慧 v3_1-20 変更
 * @author 2026/04/20 曹 卓卿 IV-V1-2-1 対応
 */
final class TrblGenSttnListFilterCacheReader extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TrblGenSttnListFilterCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(TrblGenSttnListFilterCacheReader.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    TrblGenSttnListFilterCacheReader() {
    }

    /**
     * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
     * <p>[詳 細] 警報キャッシュから故障発生状況一覧（フィルタ）機能で必要となるデータを取得し、取得した
     *            データを故障発生状況一覧（フィルタ）機能で使用する警報情報のコレクションに格納して返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @return 警報キャッシュから読み取った情報を格納したコレクション
     */
    public Collection readCache(Object readHelper) {

        // 監視業務で使用するイベントのパラメータ情報を取得
        IMonitoringEventParameters eventParameters = (IMonitoringEventParameters) readHelper;

        // 警報キャッシュから読み取った情報を格納するリスト
        List bufferAlarmInfoList = new ArrayList();

        // ビル情報を格納するリスト
        List billInfoList;

        // 非同期警報受信通知イベントのパラメータ情報がない場合
        if (eventParameters == null) {

            // 全てのビル情報を格納するリストを取得
            billInfoList = this.getBillInfoList();
        } else {

            // ビル情報を格納するリストを初期化
            billInfoList = new ArrayList();
            // 指定されたビルIDに関連するビル情報を取得
            billInfoList.add(this.getBillInfo(eventParameters.getBillId()));
        }

        int billInfoListCount = billInfoList.size();
        for (int i = 0; i < billInfoListCount; i++) {

            BillInfo billInfo = (BillInfo) billInfoList.get(i);

            // CWK2-0035 MA 追加開始
            if (billInfo == null) {
                continue;
            }
            // CWK2-0035 MA 追加終了

            // ビル情報に紐付く警報情報を格納するリスト
            List alarmInfoList;

            // 非同期警報受信通知イベントのパラメータ情報がない場合
            if (eventParameters == null) {

                // ビル情報に紐付く警報情報を格納するリストを取得
                alarmInfoList = billInfo.findAlarmInfoList(new TrblGenSttnListFilterTargetFinder(null));
            } else {

                // ビル情報に紐付く指定された発生警報IDに関連する警報情報を格納するリストを取得
                alarmInfoList = billInfo.findAlarmInfoList(
                        new TrblGenSttnListFilterTargetFinder(eventParameters.getGenIdList()));
            }

            int alarmInfoListCount = alarmInfoList.size();
            for (int j = 0; j < alarmInfoListCount; j++) {

                AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(j);

                // 故障発生状況一覧（フィルタ）機能で使用する警報情報を生成
                TrblGenSttnListFilterAlarmInfo trblGenSttnListFilterAlarmInfo = new TrblGenSttnListFilterAlarmInfo();

                // ビル情報のビルＩＤ
                trblGenSttnListFilterAlarmInfo.setBillId(billInfo.getBillId());
                // ビル情報のブロック支店ＣＤを設定
                trblGenSttnListFilterAlarmInfo.setSitenCd(billInfo.getSitenCd());
                // ビル情報のブロック支店名称を設定
                trblGenSttnListFilterAlarmInfo.setSitenNm(billInfo.getSitenNm());
                // ビル情報の県域支店ＣＤ
                trblGenSttnListFilterAlarmInfo.setEigyoCd(billInfo.getEigyoCd());
                // ビル情報の県域支店名称
                trblGenSttnListFilterAlarmInfo.setEigyoNm(billInfo.getEigyoNm());
                // ビル情報のサービスセンタＣＤ
                trblGenSttnListFilterAlarmInfo.setScCd(billInfo.getScCd());
                // ビル情報のサービスセンタ名称
                trblGenSttnListFilterAlarmInfo.setScNm(billInfo.getScNm());
                // ビル情報のビルランクＣＤ
                trblGenSttnListFilterAlarmInfo.setBlrankCd(billInfo.getBlrankCd());
                // ビル情報のビルランク記号
                trblGenSttnListFilterAlarmInfo.setBillRk(billInfo.getBillRk());
                // ビル情報のビル名称
                trblGenSttnListFilterAlarmInfo.setBillNm(billInfo.getBillNm());
                // ビル情報のビル読み仮名
                trblGenSttnListFilterAlarmInfo.setBillKnm(billInfo.getBillKnm());
                // ビル情報の監視資産管理会社ＣＤ
                trblGenSttnListFilterAlarmInfo.setKSisnkaiCd(billInfo.getKSisnkaiCd());
                // ビル情報の監視資産管理会社名称
                trblGenSttnListFilterAlarmInfo.setKSisnkaiNm(billInfo.getKSisnkaiNm());
                // ビル情報の特定作業中フラグ
                trblGenSttnListFilterAlarmInfo.setTokuteiOnFlg(billInfo.getTokuteiOnFlg());
                // ビル情報のエンジン有無
                trblGenSttnListFilterAlarmInfo.setEngFlag(billInfo.getEngFlag());
                //v3_1-20 追加開始
                // ビル情報の入局状態
                trblGenSttnListFilterAlarmInfo.setEnterStat(billInfo.getEnterStat());
                //v3_1-20 追加終了
                // 発生中警報情報の停電(M系)
                trblGenSttnListFilterAlarmInfo.setPowerFailM(billInfo.getUdgenAlarmInfo().getPowerFailMnCnt());
                // 発生中警報情報の停電(B系)
                trblGenSttnListFilterAlarmInfo.setPowerFailB(billInfo.getUdgenAlarmInfo().getPowerFailBCnt());

                // 警報情報の発生警報ＩＤ
                trblGenSttnListFilterAlarmInfo.setGenId(alarmInfo.getGenId());
                // 警報情報の復旧警報ＩＤ
                trblGenSttnListFilterAlarmInfo.setRestId(alarmInfo.getRestId());
                // 警報情報のＭ系・簡易ＲＥ識別フラグ
                trblGenSttnListFilterAlarmInfo.setMbFlg(alarmInfo.getMbFlg());
                // 警報情報の発生・復旧識別フラグ
                trblGenSttnListFilterAlarmInfo.setGenRestDisting(alarmInfo.getGenRestDisting());
                // 警報情報の警報内容ＣＤ
                trblGenSttnListFilterAlarmInfo.setKeihouCd(alarmInfo.getKeihouCd());
                // 警報情報の最新警報内容名称
                trblGenSttnListFilterAlarmInfo.setNewestKeihouNm(alarmInfo.getNewestKeihouNm());
                // 警報情報の地気端子種別CD
                trblGenSttnListFilterAlarmInfo.setTikitansisbtCd(alarmInfo.getTikitansisbtCd());
                // 警報情報の警報種別ＣＤ
                trblGenSttnListFilterAlarmInfo.setKeihousbtCd(alarmInfo.getKeihousbtCd());
                // 警報情報の最新警報種別名称
                trblGenSttnListFilterAlarmInfo.setNewestKeihousbtNm(alarmInfo.getNewestKeihousbtNm());
                // 警報情報の警報識別ＣＤ
                trblGenSttnListFilterAlarmInfo.setKeihoSibtCd(alarmInfo.getKeihoSibtCd());
                // 警報情報の警報識別詳細ＣＤ
                trblGenSttnListFilterAlarmInfo.setKeihoSistCd(alarmInfo.getKeihoSistCd());
                // 警報情報の最新対応分類ＣＤ
                // CWK2-0069MA 修正開始
                //trblGenSttnListFilterAlarmInfo.setTaioubunruiCd(alarmInfo.getTaioubunruiCd());
                trblGenSttnListFilterAlarmInfo.setTaioubunruiCd(alarmInfo.getNewestTaioubunruiCd());
                // CWK2-0069MA 修正終了
                // 警報情報の最新対応分類名称
                trblGenSttnListFilterAlarmInfo.setNewestTaioubunruiNm(alarmInfo.getNewestTaioubunruiNm());
                // 警報情報の最新共有フラグ
                // CWK2-0069MA 修正開始
                //trblGenSttnListFilterAlarmInfo.setKyoyuFlg(alarmInfo.getKyoyuFlg());
                trblGenSttnListFilterAlarmInfo.setKyoyuFlg(alarmInfo.getNewestKyoyuFlg());
                // CWK2-0069MA 修正終了
                // 警報情報の設備I/F種別
                trblGenSttnListFilterAlarmInfo.setSotiIfCd(alarmInfo.getSotiIfCd());
                // 警報情報の警報発生日時
                trblGenSttnListFilterAlarmInfo.setAlarmGenDt(alarmInfo.getAlarmGenDt());
                // 警報情報の警報日時識別(発生)
                trblGenSttnListFilterAlarmInfo.setGenKeihoDtSbt(alarmInfo.getGenKeihoDtSbt());
                // 警報情報の発生中画面表示フラグ
                trblGenSttnListFilterAlarmInfo.setUdgenScrDispFlg(alarmInfo.getUdgenScrDispFlg());
                // 警報情報の診断グループ識別（発生）
                trblGenSttnListFilterAlarmInfo.setGenShindanG(alarmInfo.getGenShindanG());
                //v2_2-22 追加開始
                // 警報情報の診断情報採取状態フラグ
                trblGenSttnListFilterAlarmInfo.setShindanStateFlag(alarmInfo.getShindanStateFlg());
                //v2_2-22 追加終了
                // 警報情報の最新RE試験中フラグ
                trblGenSttnListFilterAlarmInfo.setNewestResikenFlg(alarmInfo.getNewestResikenFlg());
                // 警報情報の最新停電マスク中フラグ
                trblGenSttnListFilterAlarmInfo.setNewestTidenmskcFlg(alarmInfo.getNewestTidenmskcFlg());
                // 警報情報の最新警報マスク中フラグ
                trblGenSttnListFilterAlarmInfo.setNewestKeihoMskcFlg(alarmInfo.getNewestKeihoMskcFlg());
                // 警報情報の最新新設中試験モードフラグ
                trblGenSttnListFilterAlarmInfo.setNewestSinsetuFlg(alarmInfo.getNewestSinsetuFlg());
                // 警報情報の最新対応中フラグ
                trblGenSttnListFilterAlarmInfo.setNewestTaiocyuFlg(alarmInfo.getNewestTaiocyuFlg());
                // 警報情報の最新遠隔試験中フラグ
                trblGenSttnListFilterAlarmInfo.setNewestEnsikenFlg(alarmInfo.getNewestEnsikenFlg());
                // 警報情報の最新多発警報マスク中フラグ
                trblGenSttnListFilterAlarmInfo.setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
                // 警報情報の最新設定値識別CD 1
                trblGenSttnListFilterAlarmInfo.setNewestSetteisbtCd1(alarmInfo.getNewestSetteisbtCd1());
                // 警報情報の最新時間しきい値 1 設定値
                trblGenSttnListFilterAlarmInfo.setNewestTm1Value(alarmInfo.getNewestTm1Value());
                // 警報情報の最新設定値識別CD 2
                trblGenSttnListFilterAlarmInfo.setNewestSetteisbtCd2(alarmInfo.getNewestSetteisbtCd2());
                // 警報情報の最新時間しきい値 2 設定値
                trblGenSttnListFilterAlarmInfo.setNewestTm2Value(alarmInfo.getNewestTm2Value());
                // 警報情報の最新装置試験中フラグ
                trblGenSttnListFilterAlarmInfo.setNewestSikenFlg(alarmInfo.getNewestSikenFlg());
                // 警報情報の監視装置ＩＤ
                trblGenSttnListFilterAlarmInfo.setSotiId(alarmInfo.getSotiId());
                // 警報情報の最新設置フロアＣＤ
                // CWK2-0069MA 修正開始
                //trblGenSttnListFilterAlarmInfo.setFloorCd(alarmInfo.getFloorCd());
                trblGenSttnListFilterAlarmInfo.setFloorCd(alarmInfo.getNewestFloorCd());
                // CWK2-0069MA 修正終了
                // 警報情報の最新設置フロア名称
                trblGenSttnListFilterAlarmInfo.setNewestFloorNm(alarmInfo.getNewestFloorNm());
                // 警報情報の最新Ｍ系異常中フラグ
                trblGenSttnListFilterAlarmInfo.setNewestMTroublecFlg(alarmInfo.getNewestMTroublecFlg());
                // 警報情報の機器品名ＣＤ
                trblGenSttnListFilterAlarmInfo.setKikiCd(alarmInfo.getKikiCd());
                // 警報情報の最新監視装置名称（共通）
                trblGenSttnListFilterAlarmInfo.setNewestSotNm1(alarmInfo.getNewestSotNm1());
                // 警報情報の最新監視装置名称（個別）
                trblGenSttnListFilterAlarmInfo.setNewestSotNm2(alarmInfo.getNewestSotNm2());
                // 警報情報の最新号器
                trblGenSttnListFilterAlarmInfo.setNewestGoki(alarmInfo.getNewestGoki());
                // 警報情報の最新ユニット台数
                trblGenSttnListFilterAlarmInfo.setNewestUnitSu(alarmInfo.getNewestUnitSu());
                // 警報情報の監視設備資産管理会社ＣＤ
                trblGenSttnListFilterAlarmInfo.setSSisnkaiCd(alarmInfo.getSSisnkaiCd());
                // 警報情報の最新監視設備資産管理会社名称
                trblGenSttnListFilterAlarmInfo.setSSisnkaiNm(alarmInfo.getNewestSSisnkaiNm());
                // 警報情報の資産管理事業所ＣＤ
                trblGenSttnListFilterAlarmInfo.setSisnjgshCd(alarmInfo.getSisnjgshCd());
                // 警報情報の最新資産管理事業所名称
                trblGenSttnListFilterAlarmInfo.setNewestSisnjgshNm(alarmInfo.getNewestSisnjgshNm());
                // IV-V1-2-3 追加開始
                // ビル特異情報有無フラグ
                trblGenSttnListFilterAlarmInfo.setBillTokuiFlag(billInfo.getBilTokuInfoFlg());
                // 警報特異情報有無フラグ
                trblGenSttnListFilterAlarmInfo.setGenTokuiFlag(alarmInfo.getKeihoTokuInfoFlg());
                // 装置特異情報有無フラグ
                trblGenSttnListFilterAlarmInfo.setSotiTokuiFlag(alarmInfo.getSotiTokuInfoFlg());
                // IV-V1-2-3 追加終了

                // 警報情報に紐付く発生計測値情報を格納するリストを取得
                List genMeasValInfoList = alarmInfo.getGenMeasValInfoList();

                int genMeasValInfoListCount = genMeasValInfoList.size();
                for (int k = 0; k < genMeasValInfoListCount; k++) {

                    MeasValInfo measValInfo = (MeasValInfo) genMeasValInfoList.get(k);

                    // 発生状況一覧機能で使用する計測値情報を生成
                    GenSttnListMeasValInfo genSttnListMeasValInfo = new GenSttnListMeasValInfo();

                    // 発生計測値情報の最新計測内容名称
                    genSttnListMeasValInfo.setNewestKeisokuNm(measValInfo.getNewestKeisokuNm());
                    // 発生計測値情報の計測値
                    genSttnListMeasValInfo.setKeisoku(measValInfo.getKeisoku());
                    // 発生計測値情報の極性
                    genSttnListMeasValInfo.setKyokusei(measValInfo.getKyokusei());
                    // 発生計測値情報の最新計測単位名称
                    genSttnListMeasValInfo.setNewestKeisokutaniNm(measValInfo.getNewestKeisokutaniNm());
                    // 発生計測値情報のしきい値設定値
                    genSttnListMeasValInfo.setSikiValue(measValInfo.getSikiValue());
                    // 発生計測値情報の計測端子種別CD
                    genSttnListMeasValInfo.setKeisokutansisbtCd(measValInfo.getKeisokutansisbtCd());
                    // 発生計測値情報の計測値エラーコード
                    genSttnListMeasValInfo.setKeisokuErrCd(measValInfo.getKeisokuErrCd());
                    // 発生計測値情報の設定値識別CD
                    genSttnListMeasValInfo.setSetteisbtCd(measValInfo.getSetteisbtCd());
                    // 発生計測値情報の最新設定値識別名称
                    genSttnListMeasValInfo.setNewestSetteisbtNm(measValInfo.getNewestSetteisbtNm());
                    //v2_2-28 追加開始
                    // 発生計測値情報の設定値状態識別CD
                    genSttnListMeasValInfo.setSetteiJyotaiSbtCd(measValInfo.getSetteiStatSbtCd());
                    //v2_2-28 追加終了
                    // 警報情報の発生計測値情報
                    trblGenSttnListFilterAlarmInfo.getGenMeasValInfoList().add(genSttnListMeasValInfo);
                }

                // 故障発生状況一覧（フィルタ）機能で使用する警報情報を追加
                bufferAlarmInfoList.add(trblGenSttnListFilterAlarmInfo);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("bufferAlarmInfoList：" + bufferAlarmInfoList);
        }

        return bufferAlarmInfoList;
    }

    /**
     * <p>[概 要] 故障発生状況一覧（フィルタ）機能で使用する警報情報抽出条件です。</p>
     * <p>[詳 細] 初期表示または非同期電文受信または状態変化受信の際に使用されます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 西村 正英
     */
    private static final class TrblGenSttnListFilterTargetFinder implements IAlarmInfoFinder {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: TrblGenSttnListFilterCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * 発生警報 ID のリストです。
         */
        private long[] genIdList;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param genIdList 発生警報 ID のリスト
         */
        private TrblGenSttnListFilterTargetFinder(long[] genIdList) {
            this.genIdList = genIdList;
        }

        /**
         * <p>[概 要] 指定された警報情報が抽出条件に一致するかどうかを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param alarmInfo 警報情報
         * @return 抽出条件に一致する場合は true、そうでなければ false
         */
        public boolean isTargetAlarmInfo(AlarmInfo alarmInfo) {

            // 発生状況一覧用の警報・端子種別設定情報
            GenSttnListComAlarmKindInfo genComAlarmKindInfo = GenSttnListComAlarmKindInfo.getInstance();

            // 警報種別・警報内容表示有無が有りの場合
            if (alarmInfo != null && !genComAlarmKindInfo.isGenComAlarmKindInfo(alarmInfo.getKeihousbtCd())) {

                // 警報種別CDを判定
                switch (alarmInfo.getKeihousbtCd()) {
                // 警報種別CDが「SMJ」の場合
                case KeihouSbtCdConstants.SMJ:
                // 警報種別CDが「MJ」の場合
                case KeihouSbtCdConstants.MJ:
                // 警報種別CDが「MN」の場合
                case KeihouSbtCdConstants.MN:

                    // 発生警報IDのリストがない場合(初期表示の場合)
                    if (genIdList == null) {

                        // M系簡易RE識別が「M系」、かつ発生中画面表示フラグが「表示」の場合
                        if (alarmInfo.isDispUdgenAlarm()) {

                            return true;
                        }
                    } else {

                        // M系簡易RE識別が「M系」の場合
                        if (alarmInfo.getMbFlg() == MbFlgConstants.M) {
                            int genIdCount = genIdList.length;
                            for (int i = 0; i < genIdCount; i++) {

                                // 発生警報IDが一致した場合
                                if (alarmInfo.getGenId() == genIdList[i]) {

                                    return true;
                                }
                            }
                        }
                    }
                default:

                    break;
                }
            }

            return false;
        }
    }
}

/*
 * $Log: TrblGenSttnListFilterCacheReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */