package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlist;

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
//v3_1-43 追加開始
import jp.co.ntt_f.ops.common.constants.MainDuringTrblFlagConstants;
import jp.co.ntt_f.ops.common.constants.ManyMaskFlgConstants;
//v3_1-43 追加終了
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;

/**
 * <p>[概 要] B系警報発生状況一覧機能多発マスク解除イベントで使用する警報キャッシュの参照処理です。</p>
 * <p>[詳 細] マスク解除の際に使用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/04 CWK2-0285 PT2 対応。
 *            2006/08/04 CWK2-0074 MA  対応。
 *            2006/08/30 CWK2-0035 MA  対応。</p>
 * <p>[履 歴] 2007/12/06 v3_1-43 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梶村 健太
 * @author 2006/07/04 梶村 健太 CWK2-0285 PT2 バグ修正
 * @author 2006/08/04 梶村 健太 CWK2-0074 MA  バグ修正
 * @author 2006/08/30 原口 雅則 CWK2-0035 MA  バグ修正
 * @author 2007/12/06 宮澤 宇寛 v3_1-43 変更
 */
final class ManyAlrmMskUnLockCacheReader extends AbstractAlarmCacheReader {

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

            // 警報情報の発生警報ＩＤ
            bkupAlarmGenSttnListAlarmInfo.setGenId(alarmInfo.getGenId());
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
            if (alarmInfo.getNewestManyMaskFlg() == ManyMaskFlgConstants.MANY_MASK) {
                //固定で２：Ｂ系監視中を設定する。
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

            // B系警報発生状況一覧機能多発マスク解除イベントで使用する警報情報を追加
            bufferAlarmInfoList.add(bkupAlarmGenSttnListAlarmInfo);
        }

        return bufferAlarmInfoList;
    }

    /**
     * <p>[概 要] B系警報発生状況一覧機能多発マスク解除イベントで使用する警報情報抽出条件です。</p>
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

            // 警報情報がＮｕｌｌの場合表示対象外
            if (alarmInfo == null) {

                // falseを返却します。
                return false;
            }

            // CWK2-0285PT2 追加開始
            // 発生中画面表示フラグが非表示
            if (!alarmInfo.isDispBkupAlarm()) {
                return false;
            }
            // CWK2-0285PT2 追加終了

            // 警報種別・警報内容表示有無がなしの場合表示対象外
            if (GenSttnListComAlarmKindInfo.getInstance().isGenComAlarmKindInfo(alarmInfo.getKeihousbtCd())) {

                // falseを返却します。
                return false;
            }

            // Ｍ系・簡易ＲＥ識別がＢ系以外の場合表示対象外
            if (alarmInfo.getMbFlg() != MbFlgConstants.BKUPRE) {

                // falseを返却します。
                return false;
            }

            // 警報情報・警報種別ＣＤが「ＭＪ」「ＭＮ」「通信異常」以外の場合表示対象外
            if (alarmInfo.getKeihousbtCd() != KeihouSbtCdConstants.MJ
                    && alarmInfo.getKeihousbtCd() != KeihouSbtCdConstants.MN
                    && alarmInfo.getKeihousbtCd() != KeihouSbtCdConstants.COMM_TROUBLE) {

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