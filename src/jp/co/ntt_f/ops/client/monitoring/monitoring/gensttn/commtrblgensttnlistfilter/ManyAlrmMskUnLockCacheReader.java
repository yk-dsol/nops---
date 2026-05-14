package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.commtrblgensttnlistfilter;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.base.ManyAlrmMskUnLockEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheReader;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.IAlarmInfoFinder;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListComAlarmKindInfo;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;

/**
 * <p>[概 要] 通信異常発生状況一覧機能の多発マスク解除イベントで使用する警報キャッシュの参照処理です。</p>
 * <p>[詳 細] 初期表示または非同期電文受信の際に使用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2026/03/16 IV-V1-2-3 新規。</p>
 * <p>Copyright(c) 2005, 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2026/03/16 申 晙燮 IV-V1-2-3 新規
 */
class ManyAlrmMskUnLockCacheReader extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlrmMskUnLockCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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

        if (billInfo == null) {
            return bufferAlarmInfoList;
        }

        // ビル情報に紐付く指定された発生警報IDに関連する警報情報を格納するリストを取得
        List alarmInfoList = billInfo.findAlarmInfoList(
                new ManyAlrmMskUnLockTargetFinder(eventParameters));

        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {

            AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(i);

            // 多発マスク解除イベントで使用する警報情報を生成
            CommTrblGenSttnListFilterAlarmInfo CommTrblGenSttnListFilterAlarmInfo
                = new CommTrblGenSttnListFilterAlarmInfo();

            // ビル情報のビルＩＤ
            CommTrblGenSttnListFilterAlarmInfo.setBillId(billInfo.getBillId());
            // ビル情報のブロック支店ＣＤを設定
            CommTrblGenSttnListFilterAlarmInfo.setSitenCd(billInfo.getSitenCd());
            // ビル情報のブロック支店名称を設定
            CommTrblGenSttnListFilterAlarmInfo.setSitenNm(billInfo.getSitenNm());
            // ビル情報の県域支店ＣＤ
            CommTrblGenSttnListFilterAlarmInfo.setEigyoCd(billInfo.getEigyoCd());
            // ビル情報の県域支店名称
            CommTrblGenSttnListFilterAlarmInfo.setEigyoNm(billInfo.getEigyoNm());
            // ビル情報のサービスセンタＣＤ
            CommTrblGenSttnListFilterAlarmInfo.setScCd(billInfo.getScCd());
            // ビル情報のサービスセンタ名称
            CommTrblGenSttnListFilterAlarmInfo.setScNm(billInfo.getScNm());
            // ビル情報のビルランクＣＤ
            CommTrblGenSttnListFilterAlarmInfo.setBlrankCd(billInfo.getBlrankCd());
            // ビル情報のビル名称
            CommTrblGenSttnListFilterAlarmInfo.setBillNm(billInfo.getBillNm());
            // ビル情報のビル読み仮名
            CommTrblGenSttnListFilterAlarmInfo.setBillKnm(billInfo.getBillKnm());
            // ビル情報の監視資産管理会社ＣＤ
            CommTrblGenSttnListFilterAlarmInfo.setKSisnkaiCd(billInfo.getKSisnkaiCd());
            // ビル情報の監視資産管理会社名称
            CommTrblGenSttnListFilterAlarmInfo.setKSisnkaiNm(billInfo.getKSisnkaiNm());
            // ビル情報の特定作業中フラグ
            CommTrblGenSttnListFilterAlarmInfo.setTokuteiOnFlg(billInfo.getTokuteiOnFlg());
            // ビル情報のエンジン有無
            CommTrblGenSttnListFilterAlarmInfo.setEngFlag(billInfo.getEngFlag());

            // 警報情報の発生警報ＩＤ
            CommTrblGenSttnListFilterAlarmInfo.setGenId(alarmInfo.getGenId());
            // 警報情報の復旧警報ＩＤ
            CommTrblGenSttnListFilterAlarmInfo.setRestId(alarmInfo.getRestId());
            // 警報情報のＭ系・簡易ＲＥ識別フラグ
            CommTrblGenSttnListFilterAlarmInfo.setMbFlg(alarmInfo.getMbFlg());
            // 警報情報の発生・復旧識別フラグ
            CommTrblGenSttnListFilterAlarmInfo.setGenRestDisting(alarmInfo.getGenRestDisting());
            // 警報情報の警報内容ＣＤ
            CommTrblGenSttnListFilterAlarmInfo.setKeihouCd(alarmInfo.getKeihouCd());
            // 警報情報の最新警報内容名称
            CommTrblGenSttnListFilterAlarmInfo.setNewestKeihouNm(alarmInfo.getNewestKeihouNm());
            // 警報情報の警報種別ＣＤ
            CommTrblGenSttnListFilterAlarmInfo.setKeihousbtCd(alarmInfo.getKeihousbtCd());
            // 警報情報の最新警報種別名称
            CommTrblGenSttnListFilterAlarmInfo.setNewestKeihousbtNm(alarmInfo.getNewestKeihousbtNm());
            // 警報情報の警報識別ＣＤ
            CommTrblGenSttnListFilterAlarmInfo.setKeihoSibtCd(alarmInfo.getKeihoSibtCd());
            // 警報情報の警報識別詳細ＣＤ
            CommTrblGenSttnListFilterAlarmInfo.setKeihoSistCd(alarmInfo.getKeihoSistCd());
            // 警報情報の最新対応分類ＣＤ
            CommTrblGenSttnListFilterAlarmInfo.setTaioubunruiCd(alarmInfo.getNewestTaioubunruiCd());
            // 警報情報の最新対応分類名称
            CommTrblGenSttnListFilterAlarmInfo.setNewestTaioubunruiNm(alarmInfo.getNewestTaioubunruiNm());
            // 警報情報の最新共有フラグ
            CommTrblGenSttnListFilterAlarmInfo.setKyoyuFlg(alarmInfo.getNewestKyoyuFlg());
            // 警報情報の設備I/F種別
            CommTrblGenSttnListFilterAlarmInfo.setSotiIfCd(alarmInfo.getSotiIfCd());
            // 警報情報の警報発生日時
            CommTrblGenSttnListFilterAlarmInfo.setAlarmGenDt(alarmInfo.getAlarmGenDt());
            // 警報情報の警報日時識別(発生)
            CommTrblGenSttnListFilterAlarmInfo.setGenKeihoDtSbt(alarmInfo.getGenKeihoDtSbt());
            // 警報情報の発生中画面表示フラグ
            CommTrblGenSttnListFilterAlarmInfo.setUdgenScrDispFlg(alarmInfo.getUdgenScrDispFlg());
            // 警報情報の最新RE試験中フラグ
            CommTrblGenSttnListFilterAlarmInfo.setNewestResikenFlg(alarmInfo.getNewestResikenFlg());
            // 警報情報の最新停電マスク中フラグ
            CommTrblGenSttnListFilterAlarmInfo.setNewestTidenmskcFlg(alarmInfo.getNewestTidenmskcFlg());
            // 警報情報の最新警報マスク中フラグ
            CommTrblGenSttnListFilterAlarmInfo.setNewestKeihoMskcFlg(alarmInfo.getNewestKeihoMskcFlg());
            // 警報情報の最新新設中試験モードフラグ
            CommTrblGenSttnListFilterAlarmInfo.setNewestSinsetuFlg(alarmInfo.getNewestSinsetuFlg());
            // 警報情報の最新対応中フラグ
            CommTrblGenSttnListFilterAlarmInfo.setNewestTaiocyuFlg(alarmInfo.getNewestTaiocyuFlg());
            // 警報情報の最新設定値識別CD1
            CommTrblGenSttnListFilterAlarmInfo.setNewestSetteisbtCd1(alarmInfo.getNewestSetteisbtCd1());
            // 警報情報の最新時間しきい値1設定値
            CommTrblGenSttnListFilterAlarmInfo.setNewestTm1Value(alarmInfo.getNewestTm1Value());
            // 警報情報の最新設定値識別CD2
            CommTrblGenSttnListFilterAlarmInfo.setNewestSetteisbtCd2(alarmInfo.getNewestSetteisbtCd2());
            // 警報情報の最新時間しきい値2設定値
            CommTrblGenSttnListFilterAlarmInfo.setNewestTm2Value(alarmInfo.getNewestTm2Value());
            // 警報情報の最新装置試験中フラグ
            CommTrblGenSttnListFilterAlarmInfo.setNewestSikenFlg(alarmInfo.getNewestSikenFlg());
            // 警報情報の監視装置ＩＤ
            CommTrblGenSttnListFilterAlarmInfo.setSotiId(alarmInfo.getSotiId());
            // 警報情報の最新設置フロアＣＤ
            CommTrblGenSttnListFilterAlarmInfo.setFloorCd(alarmInfo.getNewestFloorCd());
            // 警報情報の最新設置フロア名称
            CommTrblGenSttnListFilterAlarmInfo.setNewestFloorNm(alarmInfo.getNewestFloorNm());
            // 警報情報の最新Ｍ系異常中フラグ
            CommTrblGenSttnListFilterAlarmInfo.setNewestMTroublecFlg(alarmInfo.getNewestMTroublecFlg());
            // 警報情報の機器品名ＣＤ
            CommTrblGenSttnListFilterAlarmInfo.setKikiCd(alarmInfo.getKikiCd());
            // 警報情報の最新監視装置名称（共通）
            CommTrblGenSttnListFilterAlarmInfo.setNewestSotNm1(alarmInfo.getNewestSotNm1());
            // 警報情報の最新監視装置名称（個別）
            CommTrblGenSttnListFilterAlarmInfo.setNewestSotNm2(alarmInfo.getNewestSotNm2());
            // 警報情報の最新号器
            CommTrblGenSttnListFilterAlarmInfo.setNewestGoki(alarmInfo.getNewestGoki());
            // 警報情報の最新ユニット台数
            CommTrblGenSttnListFilterAlarmInfo.setNewestUnitSu(alarmInfo.getNewestUnitSu());
            // 警報情報の監視設備資産管理会社ＣＤ
            CommTrblGenSttnListFilterAlarmInfo.setSSisnkaiCd(alarmInfo.getSSisnkaiCd());
            // 警報情報の最新監視設備資産管理会社名称
            CommTrblGenSttnListFilterAlarmInfo.setSSisnkaiNm(alarmInfo.getNewestSSisnkaiNm());
            // 警報情報の資産管理事業所ＣＤ
            CommTrblGenSttnListFilterAlarmInfo.setSisnjgshCd(alarmInfo.getSisnjgshCd());
            // 警報情報の最新資産管理事業所名称
            CommTrblGenSttnListFilterAlarmInfo.setNewestSisnjgshNm(alarmInfo.getNewestSisnjgshNm());
            // 警報情報の最新多発警報マスク中フラグ
            CommTrblGenSttnListFilterAlarmInfo.setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
            // 警報情報の最新Ｍ系異常中フラグ
            CommTrblGenSttnListFilterAlarmInfo.setNewestMTroublecFlg(alarmInfo.getNewestMTroublecFlg());

            // 通信異常発生状況一覧機能多発マスク解除イベントで使用する警報情報を追加
            bufferAlarmInfoList.add(CommTrblGenSttnListFilterAlarmInfo);
        }

        return bufferAlarmInfoList;
    }

    /**
     * <p>[概 要] 通信異常発生状況一覧機能多発マスク解除イベントで使用する初期表示対象の警報情報抽出条件です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2026/03/16 IV-V1-2-3 新規。</p>
     * <p>Copyright(c) 2005, 2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 2026/03/16 申 晙燮 IV-V1-2-3 新規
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

            // 警報情報がＮｕｌｌの場合表示対象外
            if (alarmInfo == null) {

                // falseを返却します。
                return false;
            }

            // 警報種別・警報内容表示有無がなしの場合表示対象外
            if (GenSttnListComAlarmKindInfo.getInstance().isGenComAlarmKindInfo(alarmInfo.getKeihousbtCd())) {

                // falseを返却します。
                return false;
            }

            // 警報種別が「通信異常」以外の場合表示対象外
            if (alarmInfo.getKeihousbtCd() != KeihouSbtCdConstants.COMM_TROUBLE) {

                // falseを返却します。
                return false;
            }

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