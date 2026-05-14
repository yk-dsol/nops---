package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlistfilter;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IMonitoringEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheReader;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.IAlarmInfoFinder;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListComAlarmKindInfo;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
//v3_1-43 追加開始
import jp.co.ntt_f.ops.common.constants.MainDuringTrblFlagConstants;
import jp.co.ntt_f.ops.common.constants.ManyMaskFlgConstants;
//v3_1-43 追加終了
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;

/**
 * <p>[概 要] B系警報発生状況一覧（フィルタ）機能で使用する警報キャッシュの参照処理です。</p>
 * <p>[詳 細] 初期表示または非同期電文受信または状態変化受信の際に使用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/08/04 CWK2-0075 MA  対応。
 *            2006/08/30 CWK2-0035 MA  対応。</p>
 * <p>[履 歴] 2007/12/06 v3_1-43 変更
 *            2026/03/09 IV-V1-2-3 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梶村 健太
 * @author 2006/08/04 梶村 健太 CWK2-0075 MA  バグ修正
 * @author 2006/08/30 原口 雅則 CWK2-0035 MA  バグ修正
 * @author 2007/12/06 宮澤 宇寛 v3_1-43 変更
 * @author 2026/03/09 申 晙燮 IV-V1-2-3 変更
 */
public class BkupAlarmGenSttnListFilterCacheReader extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupAlarmGenSttnListFilterCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    BkupAlarmGenSttnListFilterCacheReader() {
    }

    /**
     * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
     * <p>[詳 細] 警報キャッシュからB系警報発生状況一覧（フィルタ）機能で必要となるデータを取得し、取得した
     *            データをB系警報発生状況一覧（フィルタ）機能で使用する警報情報のコレクションに格納して返します。</p>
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
                alarmInfoList = billInfo.findAlarmInfoList(new BkupAlarmGenSttnListFilterTargetFinder(null));
            } else {

                // ビル情報に紐付く指定された発生警報IDに関連する警報情報を格納するリストを取得
                alarmInfoList = billInfo.findAlarmInfoList(
                        new BkupAlarmGenSttnListFilterTargetFinder(eventParameters.getGenIdList()));
            }

            int alarmInfoListCount = alarmInfoList.size();
            for (int j = 0; j < alarmInfoListCount; j++) {

                AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(j);

                // B系警報発生状況一覧（フィルタ）機能で使用する警報情報を生成
                BkupAlarmGenSttnListFilterAlarmInfo bkupAlarmGenSttnListFilterAlarmInfo
                    = new BkupAlarmGenSttnListFilterAlarmInfo();

                // ビル情報のビルＩＤ
                bkupAlarmGenSttnListFilterAlarmInfo.setBillId(billInfo.getBillId());
                // ビル情報のブロック支店ＣＤを設定
                bkupAlarmGenSttnListFilterAlarmInfo.setSitenCd(billInfo.getSitenCd());
                // ビル情報のブロック支店名称を設定
                bkupAlarmGenSttnListFilterAlarmInfo.setSitenNm(billInfo.getSitenNm());
                // ビル情報の県域支店ＣＤ
                bkupAlarmGenSttnListFilterAlarmInfo.setEigyoCd(billInfo.getEigyoCd());
                // ビル情報の県域支店名称
                bkupAlarmGenSttnListFilterAlarmInfo.setEigyoNm(billInfo.getEigyoNm());
                // ビル情報のサービスセンタＣＤ
                bkupAlarmGenSttnListFilterAlarmInfo.setScCd(billInfo.getScCd());
                // ビル情報のサービスセンタ名称
                bkupAlarmGenSttnListFilterAlarmInfo.setScNm(billInfo.getScNm());
                // ビル情報のビルランクＣＤ
                bkupAlarmGenSttnListFilterAlarmInfo.setBlrankCd(billInfo.getBlrankCd());
                // ビル情報のビルランク記号
                bkupAlarmGenSttnListFilterAlarmInfo.setBillRk(billInfo.getBillRk());
                // ビル情報のビル名称
                bkupAlarmGenSttnListFilterAlarmInfo.setBillNm(billInfo.getBillNm());
                // ビル情報のビル読み仮名
                bkupAlarmGenSttnListFilterAlarmInfo.setBillKnm(billInfo.getBillKnm());
                // ビル情報の監視資産管理会社ＣＤ
                bkupAlarmGenSttnListFilterAlarmInfo.setKSisnkaiCd(billInfo.getKSisnkaiCd());
                // ビル情報の監視資産管理会社名称
                bkupAlarmGenSttnListFilterAlarmInfo.setKSisnkaiNm(billInfo.getKSisnkaiNm());
                // ビル情報の特定作業中フラグ
                bkupAlarmGenSttnListFilterAlarmInfo.setTokuteiOnFlg(billInfo.getTokuteiOnFlg());
                // ビル情報のエンジン有無
                bkupAlarmGenSttnListFilterAlarmInfo.setEngFlag(billInfo.getEngFlag());
                // ビル情報の簡易RE有無
                bkupAlarmGenSttnListFilterAlarmInfo.setBkupREFlag(billInfo.getBkupREFlag());

                // 発生中警報情報の停電(M系)
                bkupAlarmGenSttnListFilterAlarmInfo.setPowerFailM(billInfo.getUdgenAlarmInfo().getPowerFailMnCnt());
                // 発生中警報情報の停電(B系)
                bkupAlarmGenSttnListFilterAlarmInfo.setPowerFailB(billInfo.getUdgenAlarmInfo().getPowerFailBCnt());

                // 警報情報の発生警報ＩＤ
                bkupAlarmGenSttnListFilterAlarmInfo.setGenId(alarmInfo.getGenId());
                // 警報情報の復旧警報ＩＤ
                bkupAlarmGenSttnListFilterAlarmInfo.setRestId(alarmInfo.getRestId());
                // 警報情報のＭ系・簡易ＲＥ識別フラグ
                bkupAlarmGenSttnListFilterAlarmInfo.setMbFlg(alarmInfo.getMbFlg());
                // 警報情報の発生・復旧識別フラグ
                bkupAlarmGenSttnListFilterAlarmInfo.setGenRestDisting(alarmInfo.getGenRestDisting());
                // 警報情報の警報内容ＣＤ
                bkupAlarmGenSttnListFilterAlarmInfo.setKeihouCd(alarmInfo.getKeihouCd());
                // 警報情報の最新警報内容名称
                bkupAlarmGenSttnListFilterAlarmInfo.setNewestKeihouNm(alarmInfo.getNewestKeihouNm());
                // 警報情報の地気端子種別ＣＤ
                bkupAlarmGenSttnListFilterAlarmInfo.setTikitansisbtCd(alarmInfo.getTikitansisbtCd());
                // 警報情報の警報種別ＣＤ
                bkupAlarmGenSttnListFilterAlarmInfo.setKeihousbtCd(alarmInfo.getKeihousbtCd());
                // 警報情報の最新警報種別名称
                bkupAlarmGenSttnListFilterAlarmInfo.setNewestKeihousbtNm(alarmInfo.getNewestKeihousbtNm());
                // 警報情報の警報識別ＣＤ
                bkupAlarmGenSttnListFilterAlarmInfo.setKeihoSibtCd(alarmInfo.getKeihoSibtCd());
                // 警報情報の警報識別詳細ＣＤ
                bkupAlarmGenSttnListFilterAlarmInfo.setKeihoSistCd(alarmInfo.getKeihoSistCd());
                // CWK2-0075MA 削除開始
                //// 警報情報の対応分類ＣＤ
                //bkupAlarmGenSttnListFilterAlarmInfo.setTaioubunruiCd(alarmInfo.getTaioubunruiCd());
                //// 警報情報の最新対応分類名称
                //bkupAlarmGenSttnListFilterAlarmInfo.setNewestTaioubunruiNm(alarmInfo.getNewestTaioubunruiNm());
                // CWK2-0075MA 削除終了
                // 警報情報の最新共有フラグ
                // CWK2-0075MA 修正開始
                //bkupAlarmGenSttnListFilterAlarmInfo.setKyoyuFlg(alarmInfo.getKyoyuFlg());
                bkupAlarmGenSttnListFilterAlarmInfo.setKyoyuFlg(alarmInfo.getNewestKyoyuFlg());
                // CWK2-0075MA 修正終了
                // 警報情報の設備I/F種別
                bkupAlarmGenSttnListFilterAlarmInfo.setSotiIfCd(alarmInfo.getSotiIfCd());
                // 警報情報の警報発生日時
                bkupAlarmGenSttnListFilterAlarmInfo.setAlarmGenDt(alarmInfo.getAlarmGenDt());
                // 警報情報の警報日時識別(発生)
                bkupAlarmGenSttnListFilterAlarmInfo.setGenKeihoDtSbt(alarmInfo.getGenKeihoDtSbt());
                // 警報情報の発生中画面表示フラグ
                bkupAlarmGenSttnListFilterAlarmInfo.setUdgenScrDispFlg(alarmInfo.getUdgenScrDispFlg());
                // 警報情報の最新RE試験中フラグ
                bkupAlarmGenSttnListFilterAlarmInfo.setNewestResikenFlg(alarmInfo.getNewestResikenFlg());
                // 警報情報の最新対応中フラグ
                bkupAlarmGenSttnListFilterAlarmInfo.setNewestTaiocyuFlg(alarmInfo.getNewestTaiocyuFlg());
                // 警報情報の最新多発警報マスク中フラグ
                bkupAlarmGenSttnListFilterAlarmInfo.setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
                // 警報情報の最新時間しきい値 1 設定値
                bkupAlarmGenSttnListFilterAlarmInfo.setNewestTm1Value(alarmInfo.getNewestTm1Value());
                // 警報情報の最新時間しきい値 2 設定値
                bkupAlarmGenSttnListFilterAlarmInfo.setNewestTm2Value(alarmInfo.getNewestTm2Value());
                // 警報情報の最新装置試験中フラグ
                bkupAlarmGenSttnListFilterAlarmInfo.setNewestSikenFlg(alarmInfo.getNewestSikenFlg());
                // 警報情報の最新新設中試験モードフラグ
                bkupAlarmGenSttnListFilterAlarmInfo.setNewestSinsetuFlg(alarmInfo.getNewestSinsetuFlg());
                // 警報情報の監視装置ＩＤ
                bkupAlarmGenSttnListFilterAlarmInfo.setSotiId(alarmInfo.getSotiId());
                // 警報情報の最新設置フロアＣＤ
                // CWK2-0075MA 修正開始
                //bkupAlarmGenSttnListFilterAlarmInfo.setFloorCd(alarmInfo.getFloorCd());
                bkupAlarmGenSttnListFilterAlarmInfo.setFloorCd(alarmInfo.getNewestFloorCd());
                // CWK2-0075MA 修正終了
                // 警報情報の最新設置フロア名称
                bkupAlarmGenSttnListFilterAlarmInfo.setNewestFloorNm(alarmInfo.getNewestFloorNm());
                // IV-V1-2-3 追加開始
                // ビル特異情報有無フラグ
                bkupAlarmGenSttnListFilterAlarmInfo.setBillTokuiFlag(billInfo.getBilTokuInfoFlg());
                // 警報特異情報有無フラグ
                bkupAlarmGenSttnListFilterAlarmInfo.setGenTokuiFlag(alarmInfo.getKeihoTokuInfoFlg());
                // 装置特異情報有無フラグ
                bkupAlarmGenSttnListFilterAlarmInfo.setSotiTokuiFlag(alarmInfo.getSotiTokuInfoFlg());
                // IV-V1-2-3 追加終了
                // 警報情報の最新Ｍ系異常中フラグ
                //v3_1-43 変更開始
                //bkupAlarmGenSttnListFilterAlarmInfo.setNewestMTroublecFlg(alarmInfo.getNewestMTroublecFlg());
                //最新多発警報マスク中フラグを判定し、１：マスク中である場合
                if (ManyMaskFlgConstants.MANY_MASK == alarmInfo.getNewestManyMaskFlg()) {
                    bkupAlarmGenSttnListFilterAlarmInfo.setNewestMTroublecFlg
                                                        (MainDuringTrblFlagConstants.BKUP_MONITORING);
                } else {
                    //警報情報の最新Ｍ系異常中フラグを設定する。
                    bkupAlarmGenSttnListFilterAlarmInfo.setNewestMTroublecFlg(alarmInfo.getNewestMTroublecFlg());
                }
                //v3_1-43 変更終了
                // 警報情報の機器品名ＣＤ
                bkupAlarmGenSttnListFilterAlarmInfo.setKikiCd(alarmInfo.getKikiCd());
                // 警報情報の最新監視装置名称（共通）
                bkupAlarmGenSttnListFilterAlarmInfo.setNewestSotNm1(alarmInfo.getNewestSotNm1());
                // 警報情報の最新監視装置名称（個別）
                bkupAlarmGenSttnListFilterAlarmInfo.setNewestSotNm2(alarmInfo.getNewestSotNm2());
                // 警報情報の最新号器
                bkupAlarmGenSttnListFilterAlarmInfo.setNewestGoki(alarmInfo.getNewestGoki());
                // 警報情報の最新ユニット台数
                bkupAlarmGenSttnListFilterAlarmInfo.setNewestUnitSu(alarmInfo.getNewestUnitSu());
                // 警報情報の監視設備資産管理会社ＣＤ
                bkupAlarmGenSttnListFilterAlarmInfo.setSSisnkaiCd(alarmInfo.getSSisnkaiCd());
                // 警報情報の最新監視設備資産管理会社名称
                bkupAlarmGenSttnListFilterAlarmInfo.setSSisnkaiNm(alarmInfo.getNewestSSisnkaiNm());
                // 警報情報の資産管理事業所ＣＤ
                bkupAlarmGenSttnListFilterAlarmInfo.setSisnjgshCd(alarmInfo.getSisnjgshCd());
                // 警報情報の最新資産管理事業所名称
                bkupAlarmGenSttnListFilterAlarmInfo.setNewestSisnjgshNm(alarmInfo.getNewestSisnjgshNm());

                // B系警報発生状況一覧（フィルタ）機能で使用する警報情報を追加
                bufferAlarmInfoList.add(bkupAlarmGenSttnListFilterAlarmInfo);
            }
        }

        return bufferAlarmInfoList;
    }

    /**
     * <p>[概 要] B系警報発生状況一覧（フィルタ）機能で使用する初期表示対象の警報情報抽出条件です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 梶村 健太
     */
    private static final class BkupAlarmGenSttnListFilterTargetFinder implements IAlarmInfoFinder {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BkupAlarmGenSttnListFilterCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
        private BkupAlarmGenSttnListFilterTargetFinder(long[] genIdList) {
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
                // 警報種別CDが「MJ」の場合
                case KeihouSbtCdConstants.MJ:
                // 警報種別CDが「MN」の場合
                case KeihouSbtCdConstants.MN:

                // 警報種別CDが「通信異常」の場合
                case KeihouSbtCdConstants.COMM_TROUBLE:

                    // 発生警報IDのリストがない場合(初期表示の場合)
                    if (genIdList == null) {
                        // B系警報発生状況一覧での取得判定
                        if (alarmInfo.isDispBkupAlarm()) {
                            return true;
                        }

                    // 非同期、状態変化の場合
                    } else {
                        // M系・簡易REフラグ
                        if (alarmInfo.getMbFlg() == MbFlgConstants.BKUPRE) {
                            // B系の場合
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
            // 表示条件に当てはまらない場合、falseを返却します。
            return false;
        }
    }
}

/*
 * $Log: BkupAlarmGenSttnListFilterCacheReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */