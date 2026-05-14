package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlist;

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
 * <p>[概 要] B系警報発生状況一覧機能で使用する警報キャッシュの参照処理です。</p>
 * <p>[詳 細] 初期表示または非同期電文受信または状態変化受信の際に使用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/08/04 CWK2-0074 MA  対応。
 *            2006/08/30 CWK2-0035 MA  対応。</p>
 * <p>[履 歴] 2007/12/06 v3_1-43 変更</p>
 *            2026/02/20 IV-V1-2-3 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梶村 健太
 * @author 2006/08/04 梶村 健太 CWK2-0074 MA  バグ修正
 * @author 2006/08/30 原口 雅則 CWK2-0035 MA  バグ修正
 * @author 2007/12/06 宮澤 宇寛 v3_1-43 変更
 * @author 2026/02/20 申 晙燮 IV-V1-2-3 変更
 */
final class BkupAlarmGenSttnListCacheReader extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupAlarmGenSttnListCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    BkupAlarmGenSttnListCacheReader() {
    }

    /**
     * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
     * <p>[詳 細] 警報キャッシュからB系警報発生状況一覧機能で必要となるデータを取得し、取得した
     *            データをB系警報発生状況一覧機能で使用する警報情報のコレクションに格納して返します。</p>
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
                alarmInfoList = billInfo.findAlarmInfoList(new BkupAlarmGenSttnListTargetFinder(null));
            } else {

                // ビル情報に紐付く指定された発生警報IDに関連する警報情報を格納するリストを取得
                alarmInfoList = billInfo.findAlarmInfoList(
                        new BkupAlarmGenSttnListTargetFinder(eventParameters.getGenIdList()));
            }

            int alarmInfoListCount = alarmInfoList.size();
            for (int j = 0; j < alarmInfoListCount; j++) {

                AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(j);

                // B系警報発生状況一覧機能で使用する警報情報を生成
                BkupAlarmGenSttnListAlarmInfo bkupAlarmGenSttnListAlarmInfo = new BkupAlarmGenSttnListAlarmInfo();

                // ビル情報のビルＩＤ
                bkupAlarmGenSttnListAlarmInfo.setBillId(billInfo.getBillId());
                // ビル情報のブロック支店ＣＤを設定
                bkupAlarmGenSttnListAlarmInfo.setSitenCd(billInfo.getSitenCd());
                // ビル情報のブロック支店名称を設定
                bkupAlarmGenSttnListAlarmInfo.setSitenNm(billInfo.getSitenNm());
                // ビル情報の県域支店ＣＤ
                bkupAlarmGenSttnListAlarmInfo.setEigyoCd(billInfo.getEigyoCd());
                // ビル情報の県域支店名称
                bkupAlarmGenSttnListAlarmInfo.setEigyoNm(billInfo.getEigyoNm());
                // ビル情報のサービスセンタＣＤ
                bkupAlarmGenSttnListAlarmInfo.setScCd(billInfo.getScCd());
                // ビル情報のサービスセンタ名称
                bkupAlarmGenSttnListAlarmInfo.setScNm(billInfo.getScNm());
                // ビル情報のビルランクＣＤ
                bkupAlarmGenSttnListAlarmInfo.setBlrankCd(billInfo.getBlrankCd());
                // ビル情報のビルランク記号
                bkupAlarmGenSttnListAlarmInfo.setBillRk(billInfo.getBillRk());
                // ビル情報のビル名称
                bkupAlarmGenSttnListAlarmInfo.setBillNm(billInfo.getBillNm());
                // ビル情報のビル読み仮名
                bkupAlarmGenSttnListAlarmInfo.setBillKnm(billInfo.getBillKnm());
                // ビル情報の監視資産管理会社ＣＤ
                bkupAlarmGenSttnListAlarmInfo.setKSisnkaiCd(billInfo.getKSisnkaiCd());
                // ビル情報の監視資産管理会社名称
                bkupAlarmGenSttnListAlarmInfo.setKSisnkaiNm(billInfo.getKSisnkaiNm());
                // ビル情報の特定作業中フラグ
                bkupAlarmGenSttnListAlarmInfo.setTokuteiOnFlg(billInfo.getTokuteiOnFlg());
                // ビル情報のエンジン有無
                bkupAlarmGenSttnListAlarmInfo.setEngFlag(billInfo.getEngFlag());
                // ビル情報の簡易RE有無
                bkupAlarmGenSttnListAlarmInfo.setBkupREFlag(billInfo.getBkupREFlag());

                // 発生中警報情報の停電(M系)
                bkupAlarmGenSttnListAlarmInfo.setPowerFailM(billInfo.getUdgenAlarmInfo().getPowerFailMnCnt());
                // 発生中警報情報の停電(B系)
                bkupAlarmGenSttnListAlarmInfo.setPowerFailB(billInfo.getUdgenAlarmInfo().getPowerFailBCnt());

                // 警報情報の発生警報ＩＤ
                bkupAlarmGenSttnListAlarmInfo.setGenId(alarmInfo.getGenId());
                // 警報情報の復旧警報ＩＤ
                bkupAlarmGenSttnListAlarmInfo.setRestId(alarmInfo.getRestId());
                // 警報情報のＭ系・簡易ＲＥ識別フラグ
                bkupAlarmGenSttnListAlarmInfo.setMbFlg(alarmInfo.getMbFlg());
                // 警報情報の発生・復旧識別フラグ
                bkupAlarmGenSttnListAlarmInfo.setGenRestDisting(alarmInfo.getGenRestDisting());
                // 警報情報の警報内容ＣＤ
                bkupAlarmGenSttnListAlarmInfo.setKeihouCd(alarmInfo.getKeihouCd());
                // 警報情報の最新警報内容名称
                bkupAlarmGenSttnListAlarmInfo.setNewestKeihouNm(alarmInfo.getNewestKeihouNm());
                // 警報情報の警報種別ＣＤ
                bkupAlarmGenSttnListAlarmInfo.setKeihousbtCd(alarmInfo.getKeihousbtCd());
                // 警報情報の最新警報種別名称
                bkupAlarmGenSttnListAlarmInfo.setNewestKeihousbtNm(alarmInfo.getNewestKeihousbtNm());
                // 警報情報の警報識別ＣＤ
                bkupAlarmGenSttnListAlarmInfo.setKeihoSibtCd(alarmInfo.getKeihoSibtCd());
                // 警報情報の警報識別詳細ＣＤ
                bkupAlarmGenSttnListAlarmInfo.setKeihoSistCd(alarmInfo.getKeihoSistCd());
                // 警報情報の最新共有フラグ
                // CWK2-0074MA 修正開始
                //bkupAlarmGenSttnListAlarmInfo.setKyoyuFlg(alarmInfo.getKyoyuFlg());
                bkupAlarmGenSttnListAlarmInfo.setKyoyuFlg(alarmInfo.getNewestKyoyuFlg());
                // CWK2-0074MA 修正終了
                // 警報情報の警報発生日時
                bkupAlarmGenSttnListAlarmInfo.setAlarmGenDt(alarmInfo.getAlarmGenDt());
                // 警報情報の警報日時識別(発生)
                bkupAlarmGenSttnListAlarmInfo.setGenKeihoDtSbt(alarmInfo.getGenKeihoDtSbt());
                // 警報情報の発生中画面表示フラグ
                bkupAlarmGenSttnListAlarmInfo.setUdgenScrDispFlg(alarmInfo.getUdgenScrDispFlg());
                // 警報情報の最新RE試験中フラグ
                bkupAlarmGenSttnListAlarmInfo.setNewestResikenFlg(alarmInfo.getNewestResikenFlg());
                // 警報情報の最新対応中フラグ
                bkupAlarmGenSttnListAlarmInfo.setNewestTaiocyuFlg(alarmInfo.getNewestTaiocyuFlg());
                // 警報情報の最新多発警報マスク中フラグ
                bkupAlarmGenSttnListAlarmInfo.setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
                // 警報情報の最新装置試験中フラグ
                bkupAlarmGenSttnListAlarmInfo.setNewestSikenFlg(alarmInfo.getNewestSikenFlg());
                // 警報情報の最新新設中試験モードフラグ
                bkupAlarmGenSttnListAlarmInfo.setNewestSinsetuFlg(alarmInfo.getNewestSinsetuFlg());
                // 警報情報の監視装置ＩＤ
                bkupAlarmGenSttnListAlarmInfo.setSotiId(alarmInfo.getSotiId());
                // 警報情報の最新設置フロアＣＤ
                // CWK2-0074MA 修正開始
                //bkupAlarmGenSttnListAlarmInfo.setFloorCd(alarmInfo.getFloorCd());
                bkupAlarmGenSttnListAlarmInfo.setFloorCd(alarmInfo.getNewestFloorCd());
                // CWK2-0074MA 修正終了
                // 警報情報の最新設置フロア名称
                bkupAlarmGenSttnListAlarmInfo.setNewestFloorNm(alarmInfo.getNewestFloorNm());
                // 警報情報の最新Ｍ系異常中フラグ
                //v3_1-43 変更開始
                //bkupAlarmGenSttnListAlarmInfo.setNewestMTroublecFlg(alarmInfo.getNewestMTroublecFlg());
                //最新多発警報マスク中フラグを判定し、１：マスク中である場合
                // IV-V1-2-3 追加開始
                // ビル特異情報有無フラグ
                bkupAlarmGenSttnListAlarmInfo.setBillTokuiFlag(billInfo.getBilTokuInfoFlg());
                // 警報特異情報有無フラグ
                bkupAlarmGenSttnListAlarmInfo.setGenTokuiFlag(alarmInfo.getKeihoTokuInfoFlg());
                // 装置特異情報有無フラグ
                bkupAlarmGenSttnListAlarmInfo.setSotiTokuiFlag(alarmInfo.getSotiTokuInfoFlg());
                // IV-V1-2-3 追加終了
                if (alarmInfo.getNewestManyMaskFlg() == ManyMaskFlgConstants.MANY_MASK) {
                    bkupAlarmGenSttnListAlarmInfo.setNewestMTroublecFlg(MainDuringTrblFlagConstants.BKUP_MONITORING);
                } else {
                    //警報情報の最新Ｍ系異常中フラグを設定する。
                    bkupAlarmGenSttnListAlarmInfo.setNewestMTroublecFlg(alarmInfo.getNewestMTroublecFlg());
                }
                //v3_1-43 変更終了
                // 警報情報の機器品名ＣＤ
                bkupAlarmGenSttnListAlarmInfo.setKikiCd(alarmInfo.getKikiCd());
                // 警報情報の最新監視装置名称（共通）
                bkupAlarmGenSttnListAlarmInfo.setNewestSotNm1(alarmInfo.getNewestSotNm1());
                // 警報情報の最新監視装置名称（個別）
                bkupAlarmGenSttnListAlarmInfo.setNewestSotNm2(alarmInfo.getNewestSotNm2());
                // 警報情報の最新号器
                bkupAlarmGenSttnListAlarmInfo.setNewestGoki(alarmInfo.getNewestGoki());
                // 警報情報の最新ユニット数
                bkupAlarmGenSttnListAlarmInfo.setNewestUnitSu(alarmInfo.getNewestUnitSu());
                // 警報情報の監視設備資産管理会社ＣＤ
                bkupAlarmGenSttnListAlarmInfo.setSSisnkaiCd(alarmInfo.getSSisnkaiCd());
                // 警報情報の最新監視設備資産管理会社名称
                bkupAlarmGenSttnListAlarmInfo.setSSisnkaiNm(alarmInfo.getNewestSSisnkaiNm());
                // 警報情報の資産管理事業所ＣＤ
                bkupAlarmGenSttnListAlarmInfo.setSisnjgshCd(alarmInfo.getSisnjgshCd());
                // 警報情報の最新資産管理事業所名称
                bkupAlarmGenSttnListAlarmInfo.setNewestSisnjgshNm(alarmInfo.getNewestSisnjgshNm());

                // B系警報発生状況一覧機能で使用する警報情報を追加
                bufferAlarmInfoList.add(bkupAlarmGenSttnListAlarmInfo);

                }
        }

        return bufferAlarmInfoList;
    }

    /**
     * <p>[概 要] B系警報発生状況一覧機能で使用する警報情報抽出条件です。</p>
     * <p>[詳 細] 初期表示または非同期電文受信または状態変化受信の際に使用されます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 梶村 健太
     */
    private static final class BkupAlarmGenSttnListTargetFinder implements IAlarmInfoFinder {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BkupAlarmGenSttnListCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
        private BkupAlarmGenSttnListTargetFinder(long[] genIdList) {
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
 * $Log: BkupAlarmGenSttnListCacheReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */