package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlistfilter;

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
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListComAlarmKindInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListMeasValInfo;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 故障発生状況一覧（フィルタ）機能の多発マスク解除イベントで使用する警報キャッシュの参照処理です。</p>
 * <p>[詳 細] マスク解除の際に使用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/04 CWK2-0282 PT2 対応。
 *            2006/08/04 CWK2-0069 MA  対応。
 *            2006/08/30 CWK2-0035 MA  対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梶村 健太
 * @author 2006/07/04 梶村 健太 CWK2-0282 PT2 バグ修正
 * @author 2006/08/04 梶村 健太 CWK2-0069 MA  バグ修正
 * @author 2006/08/30 原口 雅則 CWK2-0035 MA  バグ修正
 */
final class ManyAlrmMskUnLockCacheReader extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlrmMskUnLockCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(ManyAlrmMskUnLockCacheReader.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    ManyAlrmMskUnLockCacheReader() {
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

        // 警報キャッシュから読み取った情報を格納するリスト
        List bufferAlarmInfoList = new ArrayList();

        // 指定されたビルIDに関連するビル情報を取得
        BillInfo billInfo = this.getBillInfo(eventParameters.getBillId());

        // CWK2-0035 MA 追加開始
        if (billInfo == null) {
            return bufferAlarmInfoList;
        }
        // CWK2-0035 MA 追加終了

        // ビル情報に紐付く指定された発生警報IDに関連する警報情報を格納するリストを取得
        List alarmInfoList = billInfo.findAlarmInfoList(
                new ManyAlrmMskUnLockTargetFinder(eventParameters));

        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {

            AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(i);

            // 多発マスク解除イベントで使用する警報情報を生成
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
            // 警報情報の最新設定値識別CD1
            trblGenSttnListFilterAlarmInfo.setNewestSetteisbtCd1(alarmInfo.getNewestSetteisbtCd1());
            // 警報情報の最新時間しきい値1設定値
            trblGenSttnListFilterAlarmInfo.setNewestTm1Value(alarmInfo.getNewestTm1Value());
            // 警報情報の最新設定値識別CD2
            trblGenSttnListFilterAlarmInfo.setNewestSetteisbtCd2(alarmInfo.getNewestSetteisbtCd2());
            // 警報情報の最新時間しきい値2設定値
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

            // 警報情報に紐付く発生計測値情報を格納するリストを取得
            List genMeasValInfoList = alarmInfo.getGenMeasValInfoList();

            int genMeasValInfoListCount = genMeasValInfoList.size();
            for (int j = 0; j < genMeasValInfoListCount; j++) {

                MeasValInfo measValInfo = (MeasValInfo) genMeasValInfoList.get(j);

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

                // 警報情報の発生計測値情報
                trblGenSttnListFilterAlarmInfo.getGenMeasValInfoList().add(genSttnListMeasValInfo);
            }

            // 故障発生状況一覧（フィルタ）機能多発マスク解除イベントで使用する警報情報を追加
            bufferAlarmInfoList.add(trblGenSttnListFilterAlarmInfo);
        }

        if (MHH.isDebug()) {
            MHH.debug("bufferAlarmInfoList：" + bufferAlarmInfoList);
        }

        return bufferAlarmInfoList;
    }

    /**
     * <p>[概 要] 故障発生状況一覧（フィルタ）機能多発マスク解除イベントで使用する警報情報抽出条件です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 梶村 健太
     */
    private static final class ManyAlrmMskUnLockTargetFinder implements IAlarmInfoFinder {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: ManyAlrmMskUnLockCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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

            // 警報キャッシュ抽出条件
            // 発生状況一覧用の警報・端子種別設定情報
            GenSttnListComAlarmKindInfo genComAlarmKindInfo = GenSttnListComAlarmKindInfo.getInstance();

            // 警報種別・警報内容表示有無が有りの場合
            if (alarmInfo == null || genComAlarmKindInfo.isGenComAlarmKindInfo(alarmInfo.getKeihousbtCd())) {
                return false;
            }

            // CWK2-0282PT2 追加開始
            // 発生中画面表示フラグが非表示
            if (!alarmInfo.isDispUdgenAlarm()) {
                return false;
            }
            // CWK2-0282PT2 追加終了

            // Ｍ系以外の場合
            if (alarmInfo.getMbFlg() != MbFlgConstants.M) {
                return false;
            }

            // 警報種別が「ＭＪ」「ＭＮ」以外の場合
            if (alarmInfo.getKeihousbtCd() != KeihouSbtCdConstants.MJ
                    && alarmInfo.getKeihousbtCd() != KeihouSbtCdConstants.MN) {
                return false;
            }

            // 警報情報．発生・復旧識別 == "発生" かつ、
            // 警報情報．警報内容ＣＤ == イベントパラメータ．警報内容ＣＤ かつ、
            // 警報情報．警報種別ＣＤ == イベントパラメータ．警報種別ＣＤ かつ、
            // 警報情報．警報識別ＣＤ == イベントパラメータ．警報識別ＣＤ かつ、
            // 警報情報．警報識別詳細ＣＤ == イベントパラメータ．警報識別詳細ＣＤ かつ、
            // 警報情報．監視装置ＩＤ == イベントパラメータ．監視装置ＩＤ の場合
            if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                    && alarmInfo.getKeihouCd() == keihouCd
                    && alarmInfo.getKeihousbtCd() == keihousbtCd
                    && alarmInfo.getKeihoSibtCd() == keihoSibtCd
                    && alarmInfo.getKeihoSistCd() == keihoSistCd
                    && alarmInfo.getSotiId().equals(sotiId)) {

                // trueを返却します。
                return true;

            }

            // 抽出条件に当てはまらない場合、falseを返却します。
            return false;

        }
    }
}

/*
 * $Log: ManyAlrmMskUnLockCacheReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */