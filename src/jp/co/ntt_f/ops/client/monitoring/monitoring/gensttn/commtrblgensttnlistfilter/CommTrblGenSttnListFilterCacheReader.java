package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.commtrblgensttnlistfilter;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IMonitoringEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheReader;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.IAlarmInfoFinder;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListComAlarmKindInfo;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 通信異常発生状況一覧（フィルタ）機能で使用する警報キャッシュの参照処理です。</p>
 * <p>[詳 細] 初期表示または非同期電文受信の際に使用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/08/04 CWK2-0073 MA  対応。
 *            2006/08/30 CWK2-0035 MA  対応。</p>
 *            2026/03/30 IV-V1-2-3 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/08/04 梶村 健太 CWK2-0073 MA  バグ修正
 * @author 2006/08/30 原口 雅則 CWK2-0035 MA  バグ修正
 * @author 2026/03/30 申 晙燮 IV-V1-2-3 変更
 */
final class CommTrblGenSttnListFilterCacheReader extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommTrblGenSttnListFilterCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(CommTrblGenSttnListFilterCacheReader.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    CommTrblGenSttnListFilterCacheReader() {
    }


    /**
     * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
     * <p>[詳 細] 警報キャッシュから通信異常発生状況一覧（フィルタ）機能で必要となるデータを取得し、取得した
     *            データを通信異常発生状況一覧（フィルタ）機能で使用する警報情報のコレクションに格納して返します。</p>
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
                alarmInfoList = billInfo.findAlarmInfoList(new CommTrblGenSttnListFilterTargetFinder(null));
            } else {

                // ビル情報に紐付く指定された発生警報IDに関連する警報情報を格納するリストを取得
                alarmInfoList = billInfo.findAlarmInfoList(
                        new CommTrblGenSttnListFilterTargetFinder(eventParameters.getGenIdList()));
            }

            int alarmInfoListCount = alarmInfoList.size();
            for (int j = 0; j < alarmInfoListCount; j++) {

                AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(j);

                // 通信異常発生状況一覧（フィルタ）機能で使用する警報情報を生成
                CommTrblGenSttnListFilterAlarmInfo commTrblGenSttnListFilterAlarmInfo =
                    new CommTrblGenSttnListFilterAlarmInfo();

                // ビル情報のビルＩＤ
                commTrblGenSttnListFilterAlarmInfo.setBillId(billInfo.getBillId());
                // ビル情報のブロック支店ＣＤを設定
                commTrblGenSttnListFilterAlarmInfo.setSitenCd(billInfo.getSitenCd());
                // ビル情報のブロック支店名称を設定
                commTrblGenSttnListFilterAlarmInfo.setSitenNm(billInfo.getSitenNm());
                // ビル情報の県域支店ＣＤ
                commTrblGenSttnListFilterAlarmInfo.setEigyoCd(billInfo.getEigyoCd());
                // ビル情報の県域支店名称
                commTrblGenSttnListFilterAlarmInfo.setEigyoNm(billInfo.getEigyoNm());
                // ビル情報のサービスセンタＣＤ
                commTrblGenSttnListFilterAlarmInfo.setScCd(billInfo.getScCd());
                // ビル情報のサービスセンタ名称
                commTrblGenSttnListFilterAlarmInfo.setScNm(billInfo.getScNm());
                // ビル情報のビルランクＣＤ
                commTrblGenSttnListFilterAlarmInfo.setBlrankCd(billInfo.getBlrankCd());
                // ビル情報のビルランク記号
                commTrblGenSttnListFilterAlarmInfo.setBillRk(billInfo.getBillRk());
                // ビル情報のビル名称
                commTrblGenSttnListFilterAlarmInfo.setBillNm(billInfo.getBillNm());
                // ビル情報のビル読み仮名
                commTrblGenSttnListFilterAlarmInfo.setBillKnm(billInfo.getBillKnm());
                // ビル情報の監視資産管理会社ＣＤ
                commTrblGenSttnListFilterAlarmInfo.setKSisnkaiCd(billInfo.getKSisnkaiCd());
                // ビル情報の監視資産管理会社名称
                commTrblGenSttnListFilterAlarmInfo.setKSisnkaiNm(billInfo.getKSisnkaiNm());
                // ビル情報の特定作業中フラグ
                commTrblGenSttnListFilterAlarmInfo.setTokuteiOnFlg(billInfo.getTokuteiOnFlg());
                // ビル情報のエンジン有無
                commTrblGenSttnListFilterAlarmInfo.setEngFlag(billInfo.getEngFlag());

                // 発生中警報情報の停電(M系)
                commTrblGenSttnListFilterAlarmInfo.setPowerFailM(billInfo.getUdgenAlarmInfo().getPowerFailMnCnt());
                // 発生中警報情報の停電(B系)
                commTrblGenSttnListFilterAlarmInfo.setPowerFailB(billInfo.getUdgenAlarmInfo().getPowerFailBCnt());

                // 警報情報の発生警報ＩＤ
                commTrblGenSttnListFilterAlarmInfo.setGenId(alarmInfo.getGenId());
                // 警報情報の復旧警報ＩＤ
                commTrblGenSttnListFilterAlarmInfo.setRestId(alarmInfo.getRestId());
                // 警報情報のＭ系・簡易ＲＥ識別フラグ
                commTrblGenSttnListFilterAlarmInfo.setMbFlg(alarmInfo.getMbFlg());
                // 警報情報の発生・復旧識別フラグ
                commTrblGenSttnListFilterAlarmInfo.setGenRestDisting(alarmInfo.getGenRestDisting());
                // 警報情報の警報内容ＣＤ
                commTrblGenSttnListFilterAlarmInfo.setKeihouCd(alarmInfo.getKeihouCd());
                // 警報情報の最新警報内容名称
                commTrblGenSttnListFilterAlarmInfo.setNewestKeihouNm(alarmInfo.getNewestKeihouNm());
                // 警報情報の地気端子種別ＣＤ
                commTrblGenSttnListFilterAlarmInfo.setTikitansisbtCd(alarmInfo.getTikitansisbtCd());
                // 警報情報の警報種別ＣＤ
                commTrblGenSttnListFilterAlarmInfo.setKeihousbtCd(alarmInfo.getKeihousbtCd());
                // 警報情報の最新警報種別名称
                commTrblGenSttnListFilterAlarmInfo.setNewestKeihousbtNm(alarmInfo.getNewestKeihousbtNm());
                // 警報情報の警報識別ＣＤ
                commTrblGenSttnListFilterAlarmInfo.setKeihoSibtCd(alarmInfo.getKeihoSibtCd());
                // 警報情報の警報識別詳細ＣＤ
                commTrblGenSttnListFilterAlarmInfo.setKeihoSistCd(alarmInfo.getKeihoSistCd());
                // 警報情報の最新対応分類ＣＤ
                // CWK2-0073MA 修正開始
                //commTrblGenSttnListFilterAlarmInfo.setTaioubunruiCd(alarmInfo.getTaioubunruiCd());
                commTrblGenSttnListFilterAlarmInfo.setTaioubunruiCd(alarmInfo.getNewestTaioubunruiCd());
                // CWK2-0073MA 修正終了
                // 警報情報の最新対応分類名称
                commTrblGenSttnListFilterAlarmInfo.setNewestTaioubunruiNm(alarmInfo.getNewestTaioubunruiNm());
                // 警報情報の最新共有フラグ
                // CWK2-0073MA 修正開始
                //commTrblGenSttnListFilterAlarmInfo.setKyoyuFlg(alarmInfo.getKyoyuFlg());
                commTrblGenSttnListFilterAlarmInfo.setKyoyuFlg(alarmInfo.getNewestKyoyuFlg());
                // CWK2-0073MA 修正終了
                // 警報情報の設備I/F種別
                commTrblGenSttnListFilterAlarmInfo.setSotiIfCd(alarmInfo.getSotiIfCd());
                // 警報情報の警報発生日時
                commTrblGenSttnListFilterAlarmInfo.setAlarmGenDt(alarmInfo.getAlarmGenDt());
                // 警報情報の警報日時識別(発生)
                commTrblGenSttnListFilterAlarmInfo.setGenKeihoDtSbt(alarmInfo.getGenKeihoDtSbt());
                // 警報情報の発生中画面表示フラグ
                commTrblGenSttnListFilterAlarmInfo.setUdgenScrDispFlg(alarmInfo.getUdgenScrDispFlg());
                // 警報情報の最新RE試験中フラグ
                commTrblGenSttnListFilterAlarmInfo.setNewestResikenFlg(alarmInfo.getNewestResikenFlg());
                // 警報情報の最新停電マスク中フラグ
                commTrblGenSttnListFilterAlarmInfo.setNewestTidenmskcFlg(alarmInfo.getNewestTidenmskcFlg());
                // 警報情報の最新警報マスク中フラグ
                commTrblGenSttnListFilterAlarmInfo.setNewestKeihoMskcFlg(alarmInfo.getNewestKeihoMskcFlg());
                // 警報情報の最新新設中試験モードフラグ
                commTrblGenSttnListFilterAlarmInfo.setNewestSinsetuFlg(alarmInfo.getNewestSinsetuFlg());
                // 警報情報の最新対応中フラグ
                commTrblGenSttnListFilterAlarmInfo.setNewestTaiocyuFlg(alarmInfo.getNewestTaiocyuFlg());
                // IV-V1-2-3 追加行
                // 警報情報の最新多発警報マスク中フラグ
                commTrblGenSttnListFilterAlarmInfo.setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
                // 警報情報の最新設定値識別CD1
                commTrblGenSttnListFilterAlarmInfo.setNewestSetteisbtCd1(alarmInfo.getNewestSetteisbtCd1());
                // 警報情報の最新時間しきい値1設定値
                commTrblGenSttnListFilterAlarmInfo.setNewestTm1Value(alarmInfo.getNewestTm1Value());
                // 警報情報の最新設定値識別CD2
                commTrblGenSttnListFilterAlarmInfo.setNewestSetteisbtCd2(alarmInfo.getNewestSetteisbtCd2());
                // 警報情報の最新時間しきい値2設定値
                commTrblGenSttnListFilterAlarmInfo.setNewestTm2Value(alarmInfo.getNewestTm2Value());
                // 警報情報の最新装置試験中フラグ
                commTrblGenSttnListFilterAlarmInfo.setNewestSikenFlg(alarmInfo.getNewestSikenFlg());
                // 警報情報の監視装置ＩＤ
                commTrblGenSttnListFilterAlarmInfo.setSotiId(alarmInfo.getSotiId());
                // 警報情報の最新設置フロアＣＤ
                // CWK2-0073MA 修正開始
                //commTrblGenSttnListFilterAlarmInfo.setFloorCd(alarmInfo.getFloorCd());
                commTrblGenSttnListFilterAlarmInfo.setFloorCd(alarmInfo.getNewestFloorCd());
                // CWK2-0073MA 修正終了
                // 警報情報の最新設置フロア名称
                commTrblGenSttnListFilterAlarmInfo.setNewestFloorNm(alarmInfo.getNewestFloorNm());
                // 警報情報の最新Ｍ系異常中フラグ
                commTrblGenSttnListFilterAlarmInfo.setNewestMTroublecFlg(alarmInfo.getNewestMTroublecFlg());
                // 警報情報の機器品名ＣＤ
                commTrblGenSttnListFilterAlarmInfo.setKikiCd(alarmInfo.getKikiCd());
                // 警報情報の最新監視装置名称（共通）
                commTrblGenSttnListFilterAlarmInfo.setNewestSotNm1(alarmInfo.getNewestSotNm1());
                // 警報情報の最新監視装置名称（個別）
                commTrblGenSttnListFilterAlarmInfo.setNewestSotNm2(alarmInfo.getNewestSotNm2());
                // 警報情報の最新号器
                commTrblGenSttnListFilterAlarmInfo.setNewestGoki(alarmInfo.getNewestGoki());
                // 警報情報の最新ユニット台数
                commTrblGenSttnListFilterAlarmInfo.setNewestUnitSu(alarmInfo.getNewestUnitSu());
                // 警報情報の監視設備資産管理会社ＣＤ
                commTrblGenSttnListFilterAlarmInfo.setSSisnkaiCd(alarmInfo.getSSisnkaiCd());
                // 警報情報の最新監視設備資産管理会社名称
                commTrblGenSttnListFilterAlarmInfo.setSSisnkaiNm(alarmInfo.getNewestSSisnkaiNm());
                // 警報情報の資産管理事業所ＣＤ
                commTrblGenSttnListFilterAlarmInfo.setSisnjgshCd(alarmInfo.getSisnjgshCd());
                // 警報情報の最新資産管理事業所名称
                commTrblGenSttnListFilterAlarmInfo.setNewestSisnjgshNm(alarmInfo.getNewestSisnjgshNm());

                // IV-V1-2-3 追加開始
                // ビル特異情報有無フラグ
                commTrblGenSttnListFilterAlarmInfo.setBillTokuiFlag(billInfo.getBilTokuInfoFlg());
                // 警報特異情報有無フラグ
                commTrblGenSttnListFilterAlarmInfo.setGenTokuiFlag(alarmInfo.getKeihoTokuInfoFlg());
                // 装置特異情報有無フラグ
                commTrblGenSttnListFilterAlarmInfo.setSotiTokuiFlag(alarmInfo.getSotiTokuInfoFlg());
                // IV-V1-2-3 追加終了

                // 通信異常発生状況一覧機能で使用する警報情報を追加
                bufferAlarmInfoList.add(commTrblGenSttnListFilterAlarmInfo);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("bufferAlarmInfoList：" + bufferAlarmInfoList);
        }

        return bufferAlarmInfoList;
    }

    /**
     * <p>[概 要] 通信異常発生状況一覧（フィルタ）機能で使用する初期表示対象の警報情報抽出条件です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 原口 雅則
     */
    private static final class CommTrblGenSttnListFilterTargetFinder implements IAlarmInfoFinder {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: CommTrblGenSttnListFilterCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
        private CommTrblGenSttnListFilterTargetFinder(long[] genIdList) {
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
            if (alarmInfo != null
                    && !genComAlarmKindInfo.isGenComAlarmKindInfo(alarmInfo.getKeihousbtCd())) {

                // 警報種別CDを判定
                switch (alarmInfo.getKeihousbtCd()) {

                    // 警報種別CDが「通信異常」の場合
                    case KeihouSbtCdConstants.COMM_TROUBLE:

                        // 発生警報IDのリストがない場合
                        if (genIdList == null) {

                            // 簡易RE識別が「M系」、かつ発生中画面表示フラグが「表示」の場合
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
 * $Log: CommTrblGenSttnListFilterCacheReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
