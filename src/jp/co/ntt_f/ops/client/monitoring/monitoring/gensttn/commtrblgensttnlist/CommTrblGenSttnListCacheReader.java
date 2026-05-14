package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.commtrblgensttnlist;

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
 * <p>[概 要] 通信異常発生状況一覧機能で使用する警報キャッシュの参照処理です。</p>
 * <p>[詳 細] 初期表示または非同期電文受信の際に使用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/08/04 CWK2-0072 MA  対応。
 *            2006/08/30 CWK2-0035 MA  対応。</p>
 *            2026/03/16 IV-V1-2-3 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/08/04 梶村 健太 CWK2-0072 MA  バグ修正
 * @author 2006/08/30 原口 雅則 CWK2-0035 MA  バグ修正
 * @author 2026/03/16 申 晙燮 IV-V1-2-3 変更
 */
final class CommTrblGenSttnListCacheReader extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommTrblGenSttnListCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(CommTrblGenSttnListCacheReader.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    CommTrblGenSttnListCacheReader() {
    }

    /**
     * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
     * <p>[詳 細] 警報キャッシュから通信異常発生状況一覧機能で必要となるデータを取得し、取得した
     *            データを通信異常発生状況一覧機能で使用する警報情報のコレクションに格納して返します。</p>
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
                alarmInfoList = billInfo.findAlarmInfoList(new CommTrblGenSttnListTargetFinder(null));
            } else {

                // ビル情報に紐付く指定された発生警報IDに関連する警報情報を格納するリストを取得
                alarmInfoList = billInfo.findAlarmInfoList(
                        new CommTrblGenSttnListTargetFinder(eventParameters.getGenIdList()));
            }

            int alarmInfoListCount = alarmInfoList.size();
            for (int j = 0; j < alarmInfoListCount; j++) {

                AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(j);

                // 通信異常発生状況一覧機能で使用する警報情報を生成
                CommTrblGenSttnListAlarmInfo commTrblGenSttnListAlarmInfo =
                    new CommTrblGenSttnListAlarmInfo();

                // ビル情報のビルＩＤ
                commTrblGenSttnListAlarmInfo.setBillId(billInfo.getBillId());
                // ビル情報のブロック支店ＣＤを設定
                commTrblGenSttnListAlarmInfo.setSitenCd(billInfo.getSitenCd());
                // ビル情報のブロック支店名称を設定
                commTrblGenSttnListAlarmInfo.setSitenNm(billInfo.getSitenNm());
                // ビル情報の県域支店ＣＤ
                commTrblGenSttnListAlarmInfo.setEigyoCd(billInfo.getEigyoCd());
                // ビル情報の県域支店名称
                commTrblGenSttnListAlarmInfo.setEigyoNm(billInfo.getEigyoNm());
                // ビル情報のサービスセンタＣＤ
                commTrblGenSttnListAlarmInfo.setScCd(billInfo.getScCd());
                // ビル情報のサービスセンタ名称
                commTrblGenSttnListAlarmInfo.setScNm(billInfo.getScNm());
                // ビル情報のビルランクＣＤ
                commTrblGenSttnListAlarmInfo.setBlrankCd(billInfo.getBlrankCd());
                // ビル情報のビルランク記号
                commTrblGenSttnListAlarmInfo.setBillRk(billInfo.getBillRk());
                // ビル情報のビル名称
                commTrblGenSttnListAlarmInfo.setBillNm(billInfo.getBillNm());
                // ビル情報のビル読み仮名
                commTrblGenSttnListAlarmInfo.setBillKnm(billInfo.getBillKnm());
                // ビル情報の監視資産管理会社ＣＤ
                commTrblGenSttnListAlarmInfo.setKSisnkaiCd(billInfo.getKSisnkaiCd());
                // ビル情報の監視資産管理会社名称
                commTrblGenSttnListAlarmInfo.setKSisnkaiNm(billInfo.getKSisnkaiNm());
                // ビル情報の特定作業中フラグ
                commTrblGenSttnListAlarmInfo.setTokuteiOnFlg(billInfo.getTokuteiOnFlg());
                // ビル情報のエンジン有無
                commTrblGenSttnListAlarmInfo.setEngFlag(billInfo.getEngFlag());

                // 発生中警報情報の停電(M系)
                commTrblGenSttnListAlarmInfo.setPowerFailM(billInfo.getUdgenAlarmInfo().getPowerFailMnCnt());
                // 発生中警報情報の停電(B系)
                commTrblGenSttnListAlarmInfo.setPowerFailB(billInfo.getUdgenAlarmInfo().getPowerFailBCnt());

                // 警報情報の発生警報ＩＤ
                commTrblGenSttnListAlarmInfo.setGenId(alarmInfo.getGenId());
                // 警報情報の復旧警報ＩＤ
                commTrblGenSttnListAlarmInfo.setRestId(alarmInfo.getRestId());
                // 警報情報のＭ系・簡易ＲＥ識別フラグ
                commTrblGenSttnListAlarmInfo.setMbFlg(alarmInfo.getMbFlg());
                // 警報情報の発生・復旧識別フラグ
                commTrblGenSttnListAlarmInfo.setGenRestDisting(alarmInfo.getGenRestDisting());
                // 警報情報の警報内容ＣＤ
                commTrblGenSttnListAlarmInfo.setKeihouCd(alarmInfo.getKeihouCd());
                // 警報情報の最新警報内容名称
                commTrblGenSttnListAlarmInfo.setNewestKeihouNm(alarmInfo.getNewestKeihouNm());
                // 警報情報の警報種別ＣＤ
                commTrblGenSttnListAlarmInfo.setKeihousbtCd(alarmInfo.getKeihousbtCd());
                // 警報情報の最新警報種別名称
                commTrblGenSttnListAlarmInfo.setNewestKeihousbtNm(alarmInfo.getNewestKeihousbtNm());
                // 警報情報の警報識別ＣＤ
                commTrblGenSttnListAlarmInfo.setKeihoSibtCd(alarmInfo.getKeihoSibtCd());
                // 警報情報の警報識別詳細ＣＤ
                commTrblGenSttnListAlarmInfo.setKeihoSistCd(alarmInfo.getKeihoSistCd());
                // 警報情報の最新対応分類ＣＤ
                // CWK2-0072MA 修正開始
                //commTrblGenSttnListAlarmInfo.setTaioubunruiCd(alarmInfo.getTaioubunruiCd());
                commTrblGenSttnListAlarmInfo.setTaioubunruiCd(alarmInfo.getNewestTaioubunruiCd());
                // CWK2-0072MA 修正終了
                // 警報情報の最新対応分類名称
                commTrblGenSttnListAlarmInfo.setNewestTaioubunruiNm(alarmInfo.getNewestTaioubunruiNm());
                // 警報情報の最新共有フラグ
                // CWK2-0072MA 修正開始
                //commTrblGenSttnListAlarmInfo.setKyoyuFlg(alarmInfo.getKyoyuFlg());
                commTrblGenSttnListAlarmInfo.setKyoyuFlg(alarmInfo.getNewestKyoyuFlg());
                // CWK2-0072MA 修正終了
                // 警報情報の設備I/F種別
                commTrblGenSttnListAlarmInfo.setSotiIfCd(alarmInfo.getSotiIfCd());
                // 警報情報の警報発生日時
                commTrblGenSttnListAlarmInfo.setAlarmGenDt(alarmInfo.getAlarmGenDt());
                // 警報情報の警報日時識別(発生)
                commTrblGenSttnListAlarmInfo.setGenKeihoDtSbt(alarmInfo.getGenKeihoDtSbt());
                // 警報情報の発生中画面表示フラグ
                commTrblGenSttnListAlarmInfo.setUdgenScrDispFlg(alarmInfo.getUdgenScrDispFlg());
                // 警報情報の最新RE試験中フラグ
                commTrblGenSttnListAlarmInfo.setNewestResikenFlg(alarmInfo.getNewestResikenFlg());
                // 警報情報の最新停電マスク中フラグ
                commTrblGenSttnListAlarmInfo.setNewestTidenmskcFlg(alarmInfo.getNewestTidenmskcFlg());
                // 警報情報の最新警報マスク中フラグ
                commTrblGenSttnListAlarmInfo.setNewestKeihoMskcFlg(alarmInfo.getNewestKeihoMskcFlg());
                // 警報情報の最新新設中試験モードフラグ
                commTrblGenSttnListAlarmInfo.setNewestSinsetuFlg(alarmInfo.getNewestSinsetuFlg());
                // 警報情報の最新対応中フラグ
                commTrblGenSttnListAlarmInfo.setNewestTaiocyuFlg(alarmInfo.getNewestTaiocyuFlg());
                // IV-V1-2-3 追加行
                // 警報情報の最新多発警報マスク中フラグ
                commTrblGenSttnListAlarmInfo.setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
                // 警報情報の最新設定値識別CD1
                commTrblGenSttnListAlarmInfo.setNewestSetteisbtCd1(alarmInfo.getNewestSetteisbtCd1());
                // 警報情報の最新時間しきい値1設定値
                commTrblGenSttnListAlarmInfo.setNewestTm1Value(alarmInfo.getNewestTm1Value());
                // 警報情報の最新設定値識別CD2
                commTrblGenSttnListAlarmInfo.setNewestSetteisbtCd2(alarmInfo.getNewestSetteisbtCd2());
                // 警報情報の最新時間しきい値2設定値
                commTrblGenSttnListAlarmInfo.setNewestTm2Value(alarmInfo.getNewestTm2Value());
                // 警報情報の最新装置試験中フラグ
                commTrblGenSttnListAlarmInfo.setNewestSikenFlg(alarmInfo.getNewestSikenFlg());
                // 警報情報の監視装置ＩＤ
                commTrblGenSttnListAlarmInfo.setSotiId(alarmInfo.getSotiId());
                // 警報情報の最新設置フロアＣＤ
                // CWK2-0072MA 修正開始
                //commTrblGenSttnListAlarmInfo.setFloorCd(alarmInfo.getFloorCd());
                commTrblGenSttnListAlarmInfo.setFloorCd(alarmInfo.getNewestFloorCd());
                // CWK2-0072MA 修正終了
                // 警報情報の最新設置フロア名称
                commTrblGenSttnListAlarmInfo.setNewestFloorNm(alarmInfo.getNewestFloorNm());
                // 警報情報の最新Ｍ系異常中フラグ
                commTrblGenSttnListAlarmInfo.setNewestMTroublecFlg(alarmInfo.getNewestMTroublecFlg());
                // 警報情報の機器品名ＣＤ
                commTrblGenSttnListAlarmInfo.setKikiCd(alarmInfo.getKikiCd());
                // 警報情報の最新監視装置名称（共通）
                commTrblGenSttnListAlarmInfo.setNewestSotNm1(alarmInfo.getNewestSotNm1());
                // 警報情報の最新監視装置名称（個別）
                commTrblGenSttnListAlarmInfo.setNewestSotNm2(alarmInfo.getNewestSotNm2());
                // 警報情報の最新号器
                commTrblGenSttnListAlarmInfo.setNewestGoki(alarmInfo.getNewestGoki());
                // 警報情報の最新ユニット台数
                commTrblGenSttnListAlarmInfo.setNewestUnitSu(alarmInfo.getNewestUnitSu());
                // 警報情報の監視設備資産管理会社ＣＤ
                commTrblGenSttnListAlarmInfo.setSSisnkaiCd(alarmInfo.getSSisnkaiCd());
                // 警報情報の最新監視設備資産管理会社名称
                commTrblGenSttnListAlarmInfo.setSSisnkaiNm(alarmInfo.getNewestSSisnkaiNm());
                // 警報情報の資産管理事業所ＣＤ
                commTrblGenSttnListAlarmInfo.setSisnjgshCd(alarmInfo.getSisnjgshCd());
                // 警報情報の最新資産管理事業所名称
                commTrblGenSttnListAlarmInfo.setNewestSisnjgshNm(alarmInfo.getNewestSisnjgshNm());
                // IV-V1-2-3 追加開始
                // ビル特異情報有無フラグ
                commTrblGenSttnListAlarmInfo.setBillTokuiFlag(billInfo.getBilTokuInfoFlg());
                // 警報特異情報有無フラグ
                commTrblGenSttnListAlarmInfo.setGenTokuiFlag(alarmInfo.getKeihoTokuInfoFlg());
                // 装置特異情報有無フラグ
                commTrblGenSttnListAlarmInfo.setSotiTokuiFlag(alarmInfo.getSotiTokuInfoFlg());
                // IV-V1-2-3 追加終了

                // 通信異常発生状況一覧機能で使用する警報情報を追加
                bufferAlarmInfoList.add(commTrblGenSttnListAlarmInfo);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("bufferAlarmInfoList：" + bufferAlarmInfoList);
        }

        return bufferAlarmInfoList;
    }

    /**
     * <p>[概 要] 通信異常発生状況一覧機能で使用する初期表示対象の警報情報抽出条件です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 原口 雅則
     */
    private static final class CommTrblGenSttnListTargetFinder implements IAlarmInfoFinder {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: CommTrblGenSttnListCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
        private CommTrblGenSttnListTargetFinder(long[] genIdList) {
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
 * $Log: CommTrblGenSttnListCacheReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
