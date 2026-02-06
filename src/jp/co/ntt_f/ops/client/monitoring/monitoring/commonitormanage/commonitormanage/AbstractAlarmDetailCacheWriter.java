package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.common.KeihoSibtJudge;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmDispFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmedFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.UdgenScrDispFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
// CW22-0270SI追加行
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TaiocyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;
import jp.co.ntt_f.ops.message.cs.common.AlarmMeasBO;
import jp.co.ntt_f.ops.message.cs.common.AlarmTimeThresholdBO;

/**
 * <p>[概 要] 警報個別電文受信時の抽象ライタークラスです。</p>
 * <p>[詳 細] 警報個別電文を警報キャッシュに書き込むライタークラスは全てこのクラスを継承します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/11 CWK2-0047 SI4 対応。
 *            2006/05/15 CWK2-0273 SI4 対応。
 *            2006/06/01 CWK2-0088 FC  対応。
 *            2006/08/04 CWK2-0044 MA  対応。
 *            2007/02/23 v2_2-18 変更。
 *            2007/03/20 CW22-0203SI バグ修正。
 *            2007/04/09 CW22-0270SI バグ修正。
 *            2007/11/01 v3_1-23  変更。
 *            2007/12/13 v3_2-365  変更。
 *            2008/05/13 CW31-0506SI バグ修正。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/04/11 梶村 健太 CWK2-0047 SI4 バグ修正
 * @author 2006/05/15 原口 雅則 CWK2-0273 SI4 バグ修正
 * @author 2006/06/01 原口 雅則 CWK2-0088 FC  バグ修正
 * @author 2006/08/04 梶村 健太 CWK2-0044 MA  バグ修正
 * @author 2007/02/23 方頴慧 v2_2-18 変更
 * @author 2007/04/09 田中 壮一 CW22-0270SI バグ修正
 * @author 2007/11/01 方 頴慧 v3_1-23 変更
 * @author 2007/12/13 方 頴慧 v3_2-365 変更
 * @author 2008/05/13 山田 直樹 CW31-0506SI バグ修正
 */
public abstract class AbstractAlarmDetailCacheWriter extends AbstractBillCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractAlarmDetailCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 新規警報を表します。
     */
    protected static final int NEWALARM = 0;

    /**
     * 復旧警報を表します。
     */
    protected static final int RESTALARM = 1;

    /**
     * 発生警報を表します。
     */
    protected static final int GENALARM = 2;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractAlarmDetailCacheWriter() {
    }

    /**
     * <p>[概 要] 警報情報を警報キャッシュに書き込みます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
     */
    public void writeCache(Object writeHelper) {

        // 警報ヘッダ電文にキャスト
        AlarmBO alarmBO = (AlarmBO) writeHelper;
        // マップに格納されたビル情報取得
        BillInfo billInfo = getBillInfo(alarmBO.getBillId());
        if (billInfo == null) {
            // ビル情報が存在しない場合
            billInfo = new BillInfo();
        }
        // ビル情報書き込み処理呼び出し
        writeBillInfo(billInfo, alarmBO);

        //v3_2-365 追加開始
        // 初期ロード確認電文受信、非同期電文受信場合
        // ビル情報にビル特異情報有無フラグを書き込み処理
        if (alarmBO.getMessageKind() == MessageKindConstants.ALARM
                || alarmBO.getMessageKind() == MessageKindConstants.LOAD_CONFIRM_ALARM) {
            billInfo.setBilTokuInfoFlg(alarmBO.getBilTokuInfoFlg());
        }
        //v3_2-365 追加終了

        // 警報個別オブジェクトリスト取得
        List alarmList = alarmBO.getDetailList();
        // 警報個別オブジェクトRE試験中合計数
        int reCount = 0;

        // 警報数分ループ
        int alarmCount = alarmList.size();
        for (int i = 0; i < alarmCount; i++) {
            // 警報個別オブジェクト取得
            AlarmDetailBO alarmDetailBO = (AlarmDetailBO) alarmList.get(i);

            // RE試験中カウント処理
            if (KeihoSibtJudge.isReTesting(alarmDetailBO.getKeihousbtCd())) {
                // RE試験中の場合

                if (alarmDetailBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                    // 発生の場合
                    // RE試験中加算
                    reCount++;
                } else if (alarmDetailBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                    // 復旧の場合
                    // RE試験中減算
                    reCount--;
                }

            } else {
                // RE試験中以外の場合

                //------------------------
                // 警報毎の書き込み処理
                //------------------------
                //CW22-0270SI 修正開始
                //doWriteProcess(billInfo, alarmDetailBO);
                doWriteProcess(billInfo, alarmDetailBO, alarmBO.getMessageKind());
                //CW22-0270SI 修正終了

            }

        }

        // 入局状態設定、既存の件数と合計する
        billInfo.setEnterStat(billInfo.getEnterStat() + reCount);

        // 警報キャッシュにビル情報を格納
        AlarmCache.getInstance().putBillInfo(billInfo.getBillId(), billInfo);

    }

    /**
     * <p>[概 要] 警報毎の書き込み処理を実装します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     * @param alarmDetailBO 警報個別オブジェクト
     * @param messageKind 電文種別
     */
    //CW22-0270SI 修正開始
    //protected abstract void doWriteProcess(BillInfo billInfo,
    //                                       AlarmDetailBO alarmDetailBO);
    protected abstract void doWriteProcess(BillInfo billInfo,
            AlarmDetailBO alarmDetailBO,
            int messageKind);
    //CW22-0270SI 修正終了

    /**
     * <p>[概 要] 共通部分の書き込み処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @param alarmDetailBO 警報個別オブジェクト
     */
    protected void writeCommonAlarmInfo(AlarmInfo alarmInfo, AlarmDetailBO alarmDetailBO) {
        // M系･簡易RE識別フラグ設定
        alarmInfo.setMbFlg(alarmDetailBO.getMbFlg());
        // 警報内容CD
        alarmInfo.setKeihouCd(alarmDetailBO.getKeihouCd());
        // 地気端子種別CD
        alarmInfo.setTikitansisbtCd(alarmDetailBO.getTikitansisbtCd());
        // 警報種別CD
        alarmInfo.setKeihousbtCd(alarmDetailBO.getKeihousbtCd());
        // 警報識別CD
        alarmInfo.setKeihoSibtCd(alarmDetailBO.getKeihoSibtCd());
        // 警報識別詳細CD
        alarmInfo.setKeihoSistCd(alarmDetailBO.getKeihoSistCd());
        // CWK2-0044MA 削除開始
        //// 対応分類CD
        //alarmInfo.setTaioubunruiCd(alarmDetailBO.getTaioubunruiCd());
        //// 共有フラグ
        //alarmInfo.setKyoyuFlg(alarmDetailBO.getKyoyuFlg());
        // CWK2-0044MA 削除終了
        // 設備I/F種別
        alarmInfo.setSotiIfCd(alarmDetailBO.getSotiIfCd());
        // 監視装置ID
        alarmInfo.setSotiId(alarmDetailBO.getSotiId());
        // CWK2-0044MA 削除開始
        //// 設置フロアCD
        //alarmInfo.setFloorCd(alarmDetailBO.getFloorCd());
        // CWK2-0044MA 削除終了
        // 機器品名CD
        alarmInfo.setKikiCd(alarmDetailBO.getKikiCd());
        // 監視設備資産管理会社CD
        alarmInfo.setSSisnkaiCd(alarmDetailBO.getSSisnkaiCd());
        // 資産管理事業所CD
        alarmInfo.setSisnjgshCd(alarmDetailBO.getSisnjgshCd());
    }

    /**
     * <p>[概 要] 初期情報の書き込み処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @param alarmDetailBO 警報個別オブジェクト
     */
    protected void writeOriginalAlarmInfo(AlarmInfo alarmInfo, AlarmDetailBO alarmDetailBO) {
        // 警報内容名称
        alarmInfo.setKeihouNm(alarmDetailBO.getKeihouNm());
        // 警報種別名称
        alarmInfo.setKeihousbtNm(alarmDetailBO.getKeihousbtNm());
        // CWK2-0044MA 追加開始
        // 対応分類CD
        alarmInfo.setTaioubunruiCd(alarmDetailBO.getTaioubunruiCd());
        // CWK2-0044MA 追加終了
        // 対応分類名称
        alarmInfo.setTaioubunruiNm(alarmDetailBO.getTaioubunruiNm());
        // 停電マスク中フラグ
        alarmInfo.setTidenmskcFlg(alarmDetailBO.getTidenmskcFlg());
        // 警報マスク中フラグ
        alarmInfo.setKeihoMskcFlg(alarmDetailBO.getKeihoMskcFlg());
        // 通信異常マスク中フラグ
        alarmInfo.setTushincFlg(alarmDetailBO.getTushincFlg());
        // 放電マスク中フラグ
        alarmInfo.setHoudenFlg(alarmDetailBO.getHoudenFlg());
        // B系マスク中フラグ
        alarmInfo.setBkeiFlg(alarmDetailBO.getBkeiFlg());
        // 遠隔試験中フラグ
        alarmInfo.setEnsikenFlg(alarmDetailBO.getEnsikenFlg());
        // 多発警報マスク中フラグ
        alarmInfo.setManyMaskFlg(alarmDetailBO.getManyMaskFlg());
        // CWK2-0044MA 追加開始
        // 設置フロアCD
        alarmInfo.setFloorCd(alarmDetailBO.getFloorCd());
        // CWK2-0044MA 追加終了
        // 設置フロア名称
        alarmInfo.setFloorNm(alarmDetailBO.getFloorNm());
        // M系異常中フラグ
        alarmInfo.setMTroublecFlg(alarmDetailBO.getMTroublecFlg());
        // 監視装置名称(共有)
        alarmInfo.setSotNm1(alarmDetailBO.getSotNm1());
        // 監視装置名称(個別)
        alarmInfo.setSotNm2(alarmDetailBO.getSotNm2());
        // 号器
        alarmInfo.setGoki(alarmDetailBO.getGoki());
        // ユニット数
        alarmInfo.setUnitSu(alarmDetailBO.getUnitSu());
        // 監視設備資産管理会社名称
        alarmInfo.setSSisnkaiNm(alarmDetailBO.getSSisnkaiNm());
        // 資産管理事業所名称
        alarmInfo.setSisnjgshNm(alarmDetailBO.getSisnjgshNm());
        // CWK2-0044MA 追加開始
        // 共有フラグ
        alarmInfo.setKyoyuFlg(alarmDetailBO.getKyoyuFlg());
        // CWK2-0044MA 追加終了

        // 時間しきい値情報設定処理
        if (!alarmDetailBO.getTimeThresholdList().isEmpty()) {
            // 時間しきい値オブジェクトが空でない場合

            // 時間しきい値オブジェクトを1件だけ取得
            // (サーバからはリストに入れて送られてくるが、入っているのは1件のみの為)
            AlarmTimeThresholdBO alarmTimeBO
                = (AlarmTimeThresholdBO) alarmDetailBO.getTimeThresholdList().get(0);

            // 設定値識別CD1設定
            alarmInfo.setSetteisbtCd1(alarmTimeBO.getSetteisbtCd1());
            // 時間しきい値1設定値設定
            alarmInfo.setTm1Value(alarmTimeBO.getTm1Value());
            // 設定値識別CD2設定
            alarmInfo.setSetteisbtCd2(alarmTimeBO.getSetteisbtCd2());
            // 時間しきい値2設定値設定
            alarmInfo.setTm2Value(alarmTimeBO.getTm2Value());
        }

    }

    /**
     * <p>[概 要] 最新情報の書き込み処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報キャッシュの警報情報
     * @param alarmDetailBO 警報個別オブジェクト
     */
    protected void writeNewestAlarmInfo(AlarmInfo alarmInfo, AlarmDetailBO alarmDetailBO) {
        // 最新警報内容名称
        alarmInfo.setNewestKeihouNm(alarmDetailBO.getKeihouNm());
        // 最新警報種別名称
        alarmInfo.setNewestKeihousbtNm(alarmDetailBO.getKeihousbtNm());
        // CWK2-0044MA 追加開始
        // 最新対応分類CD
        alarmInfo.setNewestTaioubunruiCd(alarmDetailBO.getTaioubunruiCd());
        // CWK2-0044MA 追加終了
        // 最新対応分類名称
        alarmInfo.setNewestTaioubunruiNm(alarmDetailBO.getTaioubunruiNm());
        // CWK2-0273 SI4 削除開始
        //// 最新RE試験中フラグ
        //alarmInfo.setNewestResikenFlg(alarmDetailBO.getResikenFlg());
        // CWK2-0273 SI4 削除終了
        // 最新停電マスク中フラグ
        alarmInfo.setNewestTidenmskcFlg(alarmDetailBO.getTidenmskcFlg());
        // 最新警報マスク中フラグ
        alarmInfo.setNewestKeihoMskcFlg(alarmDetailBO.getKeihoMskcFlg());
        // 最新通信異常マスク中フラグ
        alarmInfo.setNewestTushincFlg(alarmDetailBO.getTushincFlg());
        // 最新放電マスク中フラグ
        alarmInfo.setNewestHoudenFlg(alarmDetailBO.getHoudenFlg());
        // 最新B系マスク中フラグ
        alarmInfo.setNewestBkeiFlg(alarmDetailBO.getBkeiFlg());
        // CWK2-0273 SI4 削除開始
        //// 最新新設中試験モードフラグ
        //alarmInfo.setNewestSinsetuFlg(alarmDetailBO.getSinsetuFlg());
        //// 最新対応中フラグ(既に"対応中"の場合以外)
        //if (alarmInfo.getNewestTaiocyuFlg() != TaiocyuFlgConstants.FLG_SUPPORT) {
        //    alarmInfo.setNewestTaiocyuFlg(alarmDetailBO.getTaiocyuFlg());
        //}
        // CWK2-0273 SI4 削除終了
        // 最新遠隔試験中フラグ
        alarmInfo.setNewestEnsikenFlg(alarmDetailBO.getEnsikenFlg());
        // 最新多発警報マスク中フラグ
        alarmInfo.setNewestManyMaskFlg(alarmDetailBO.getManyMaskFlg());
        // CWK2-0273 SI4 削除開始
        //// 最新装置試験中フラグ
        //alarmInfo.setNewestSikenFlg(alarmDetailBO.getSikenFlg());
        // CWK2-0273 SI4 削除終了
        // CWK2-0044MA 追加開始
        // 最新設置フロアCD
        alarmInfo.setNewestFloorCd(alarmDetailBO.getFloorCd());
        // CWK2-0044MA 追加終了
        // 最新設置フロア名称
        alarmInfo.setNewestFloorNm(alarmDetailBO.getFloorNm());
        // 最新M系異常中フラグ
        alarmInfo.setNewestMTroublecFlg(alarmDetailBO.getMTroublecFlg());
        // 最新監視装置名称(共有)
        alarmInfo.setNewestSotNm1(alarmDetailBO.getSotNm1());
        // 最新監視装置名称(個別)
        alarmInfo.setNewestSotNm2(alarmDetailBO.getSotNm2());
        // 最新号器
        alarmInfo.setNewestGoki(alarmDetailBO.getGoki());
        // 最新ユニット数
        alarmInfo.setNewestUnitSu(alarmDetailBO.getUnitSu());
        // 最新監視設備資産管理会社名称
        alarmInfo.setNewestSSisnkaiNm(alarmDetailBO.getSSisnkaiNm());
        // 最新資産管理事業所名称
        alarmInfo.setNewestSisnjgshNm(alarmDetailBO.getSisnjgshNm());
        // CWK2-0044MA 追加開始
        // 最新共有フラグ
        alarmInfo.setNewestKyoyuFlg(alarmDetailBO.getKyoyuFlg());
        // CWK2-0044MA 追加終了

        // 最新時間しきい値情報設定処理
        if (!alarmDetailBO.getTimeThresholdList().isEmpty()) {
            // 時間しきい値オブジェクトが空でない場合

            // 時間しきい値オブジェクトを1件だけ取得
            // (サーバからはリストに入れて送られてくるが、入っているのは1件のみの為)
            AlarmTimeThresholdBO alarmTimeBO
                = (AlarmTimeThresholdBO) alarmDetailBO.getTimeThresholdList().get(0);

            // 最新設定値識別CD1設定
            alarmInfo.setNewestSetteisbtCd1(alarmTimeBO.getSetteisbtCd1());
            // 最新時間しきい値1設定値設定
            alarmInfo.setNewestTm1Value(alarmTimeBO.getTm1Value());
            // 最新設定値識別CD2設定
            alarmInfo.setNewestSetteisbtCd2(alarmTimeBO.getSetteisbtCd2());
            // 最新時間しきい値2設定値設定
            alarmInfo.setNewestTm2Value(alarmTimeBO.getTm2Value());
        }

    }

    /**
     * <p>[概 要] 最新情報の書き込み処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0273 SI4 対応により追加。</p>
     * @param alarmInfo 警報キャッシュの警報情報
     * @param alarmDetailBO 警報個別オブジェクト
     */
    protected void writeNewestAlarmFlagInfo(AlarmInfo alarmInfo,
            AlarmDetailBO alarmDetailBO) {

        // 最新RE試験中フラグ
        alarmInfo.setNewestResikenFlg(alarmDetailBO.getResikenFlg());
        // 最新新設中試験モードフラグ
        alarmInfo.setNewestSinsetuFlg(alarmDetailBO.getSinsetuFlg());
        // 最新対応中フラグ(既に"対応中"の場合以外)
        if (alarmInfo.getNewestTaiocyuFlg() != TaiocyuFlgConstants.FLG_SUPPORT) {
            alarmInfo.setNewestTaiocyuFlg(alarmDetailBO.getTaiocyuFlg());
        }
        // 最新装置試験中フラグ
        alarmInfo.setNewestSikenFlg(alarmDetailBO.getSikenFlg());
    }

    /**
     * <p>[概 要] 発生警報の書き込み処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @param alarmDetailBO 警報個別オブジェクト
     */
    protected void writeGenAlarmInfo(AlarmInfo alarmInfo,
                                    AlarmDetailBO alarmDetailBO) {
        // 警報発生日時
        alarmInfo.setAlarmGenDt(alarmDetailBO.getKhafuDt());
        // 警報日時識別(発生)
        alarmInfo.setGenKeihoDtSbt(alarmDetailBO.getKeihodtSbt());

        // CWK2-0047 SI4 修正開始
        // 既存の警報確認フラグが"警報確認あり"以外の場合
        if (alarmInfo.getGenKeihoKakuninFlg() != KeihoKakuninFlgConstants.FLAG_ON) {
            // 警報確認フラグ(発生)
            alarmInfo.setGenKeihoKakuninFlg(alarmDetailBO.getKeihoKakuninFlg());
            // 配信対象区分(発生)
            alarmInfo.setGenMikakuFlg(alarmDetailBO.getMikakuFlg());
            // 確認済みフラグ設定処理
            if (alarmDetailBO.getKeihoKakuninFlg() == KeihoKakuninFlgConstants.FLAG_ON
                    && alarmDetailBO.getMikakuFlg() != MikakuFlgConstants.CONFIRMED) {
                // 警報確認フラグが"確認有り"、かつ配信対象区分が"確認した"以外の場合
                // 確認済みフラグに"未確認"設定
                alarmInfo.setGenConfirmedFlg(ConfirmedFlgConstants.UNCONFIRMED);
            } else {
                // 確認済みフラグに"確認済み"設定
                alarmInfo.setGenConfirmedFlg(ConfirmedFlgConstants.CONFIRMED);
            }
        }
        // CWK2-0047 SI4 修正終了

        // 診断グループ識別(発生)
        alarmInfo.setGenShindanG(alarmDetailBO.getShindanG());
        // CWK2-0273 SI4 削除開始
        //// RE試験中フラグ(発生)
        //alarmInfo.setGenResikenFlg(alarmDetailBO.getResikenFlg());
        //// 新設中試験モードフラグ(発生)
        //alarmInfo.setGenSinsetuFlg(alarmDetailBO.getSinsetuFlg());
        //// 対応中フラグ(発生)(既に"対応中"の場合以外)
        //if (alarmInfo.getGenTaiocyuFlg() != TaiocyuFlgConstants.FLG_SUPPORT) {
        //    alarmInfo.setGenTaiocyuFlg(alarmDetailBO.getTaiocyuFlg());
        //}
        // CWK2-0273 SI4 削除終了
        // 抑止解除種別CD(発生)
        alarmInfo.setGenYokukaiSbtCd(alarmDetailBO.getYokukaisbtCd());
        // CWK2-0273 SI4 削除開始
        //// 装置試験中フラグ(発生)
        //alarmInfo.setGenSikenFlg(alarmDetailBO.getSikenFlg());
        // CWK2-0273 SI4 削除終了

    }

    /**
     * <p>[概 要] 発生警報の書き込み処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0273 SI4 対応により追加。</p>
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @param alarmDetailBO 警報個別オブジェクト
     * @param messageKind 電文種別
     */
    //CW22-0270SI 修正開始
    //protected void writeGenAlarmFlagInfo(AlarmInfo alarmInfo,
    //        AlarmDetailBO alarmDetailBO) {
    protected void writeGenAlarmFlagInfo(AlarmInfo alarmInfo,
            AlarmDetailBO alarmDetailBO,
            int messageKind) {
    //CW22-0270SI 修正終了

        // RE試験中フラグ(発生)
        alarmInfo.setGenResikenFlg(alarmDetailBO.getResikenFlg());
        // 新設中試験モードフラグ(発生)
        alarmInfo.setGenSinsetuFlg(alarmDetailBO.getSinsetuFlg());
        // 対応中フラグ(発生)(既に"対応中"の場合以外)
        if (alarmInfo.getGenTaiocyuFlg() != TaiocyuFlgConstants.FLG_SUPPORT) {
            //CW22-0270SI 修正開始
            //alarmInfo.setGenTaiocyuFlg(alarmDetailBO.getTaiocyuFlg());
            if (messageKind == MessageKindConstants.ALARM) {
                // 非同期警報の場合
                alarmInfo.setGenTaiocyuFlg(alarmDetailBO.getTaiocyuFlg());
            } else {
                // 初期ロードの場合
                alarmInfo.setGenTaiocyuFlgLoad(alarmDetailBO.getTaiocyuFlg());
            }
            //CW22-0270SI 修正終了
        }
        // 装置試験中フラグ(発生)
        alarmInfo.setGenSikenFlg(alarmDetailBO.getSikenFlg());
    }

    /**
     * <p>[概 要] 復旧情報の書き込み処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @param alarmDetailBO 警報個別オブジェクト
     */
    protected void writeRestAlarmInfo(AlarmInfo alarmInfo,
                                    AlarmDetailBO alarmDetailBO) {
        // 警報復旧日時
        alarmInfo.setAlarmRestDt(alarmDetailBO.getKhafuDt());
        // 警報日時識別(復旧)
        alarmInfo.setRestKeihoDtSbt(alarmDetailBO.getKeihodtSbt());

        // CWK2-0047 SI4 修正開始
        // 既存の警報確認フラグが"警報確認あり"以外の場合
        if (alarmInfo.getRestKeihoKakuninFlg() != KeihoKakuninFlgConstants.FLAG_ON) {
            // 警報確認フラグ(復旧)
            alarmInfo.setRestKeihoKakuninFlg(alarmDetailBO.getKeihoKakuninFlg());
            // 配信対象区分(復旧)
            alarmInfo.setRestMikakuFlg(alarmDetailBO.getMikakuFlg());
            // 確認済みフラグ(復旧)設定処理
            if (alarmDetailBO.getKeihoKakuninFlg() == KeihoKakuninFlgConstants.FLAG_ON
                    && alarmDetailBO.getMikakuFlg() != MikakuFlgConstants.CONFIRMED) {
                // 警報確認フラグが"確認有り"、かつ配信対象区分が"確認した"以外の場合
                // 確認済みフラグ(復旧)"未確認"設定
                alarmInfo.setRestConfirmedFlg(ConfirmedFlgConstants.UNCONFIRMED);
            } else {
                // 確認済みフラグ(復旧)"確認済み"設定
                alarmInfo.setRestConfirmedFlg(ConfirmedFlgConstants.CONFIRMED);
            }
        }
        // CWK2-0047 SI4 修正終了

        // 診断グループ識別(復旧)
        alarmInfo.setRestShindanG(alarmDetailBO.getShindanG());
        // CWK2-0273 SI4 削除開始
        //// RE試験中フラグ(復旧)
        //alarmInfo.setRestResikenFlg(alarmDetailBO.getResikenFlg());
        //// 新設中試験モードフラグ(復旧)
        //alarmInfo.setRestSinsetuFlg(alarmDetailBO.getSinsetuFlg());
        //// 対応中フラグ(復旧)(既に"対応中"の場合以外)
        //if (alarmInfo.getRestTaiocyuFlg() != TaiocyuFlgConstants.FLG_SUPPORT) {
        //    alarmInfo.setRestTaiocyuFlg(alarmDetailBO.getTaiocyuFlg());
        //}
        // CWK2-0273 SI4 削除終了
        // 抑止解除種別CD(復旧)
        alarmInfo.setRestYokukaiSbtCd(alarmDetailBO.getYokukaisbtCd());
        // CWK2-0273 SI4 削除開始
        //// 装置試験中フラグ(復旧)
        //alarmInfo.setRestSikenFlg(alarmDetailBO.getSikenFlg());
        // CWK2-0273 SI4 削除終了
    }

    /**
     * <p>[概 要] 復旧情報の書き込み処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0273 SI4 対応により追加。</p>
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @param alarmDetailBO 警報個別オブジェクト
     * @param messageKind 電文種別
     */
    //CW22-0270SI 修正開始
    //protected void writeRestAlarmFlagInfo(AlarmInfo alarmInfo,
    //        AlarmDetailBO alarmDetailBO) {
    protected void writeRestAlarmFlagInfo(AlarmInfo alarmInfo,
            AlarmDetailBO alarmDetailBO,
            int messageKind) {
    //CW22-0270SI 修正終了

        // RE試験中フラグ(復旧)
        alarmInfo.setRestResikenFlg(alarmDetailBO.getResikenFlg());
        // 新設中試験モードフラグ(復旧)
        alarmInfo.setRestSinsetuFlg(alarmDetailBO.getSinsetuFlg());
        // 対応中フラグ(復旧)(既に"対応中"の場合以外)
        if (alarmInfo.getRestTaiocyuFlg() != TaiocyuFlgConstants.FLG_SUPPORT) {
            //CW22-0270SI 修正開始
            //alarmInfo.setRestTaiocyuFlg(alarmDetailBO.getTaiocyuFlg());
            if (messageKind == MessageKindConstants.ALARM) {
                // 非同期警報の場合
                alarmInfo.setRestTaiocyuFlg(alarmDetailBO.getTaiocyuFlg());
            } else {
                // 初期ロードの場合
                alarmInfo.setRestTaiocyuFlgLoad(alarmDetailBO.getTaiocyuFlg());
            }
            //CW22-0270SI 修正終了
        }
        // 装置試験中フラグ(復旧)
        alarmInfo.setRestSikenFlg(alarmDetailBO.getSikenFlg());
    }

    /**
     * <p>[概 要] 計測値情報の書き込み処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param toMeasList 書き込み先計測値情報リスト
     * @param fromMeasList 取得元計測値情報リスト取得
     */
    protected void writeMeasVal(List toMeasList, List fromMeasList) {
        // 計測値BO定義
        AlarmMeasBO alarmMeasBO;
        // 警報キャッシュ計測値情報オブジェクト定義
        MeasValInfo measValInfo;
        // 計測値件数取得しループ
        int measCount = fromMeasList.size();
        for (int i = 0; i < measCount; i++) {
            // 計測値BO取得
            alarmMeasBO = (AlarmMeasBO) fromMeasList.get(i);
            // 警報キャッシュ計測値情報オブジェクト生成
            measValInfo = new MeasValInfo();

            // 警報計測値履歴ID
            measValInfo.setKeisokuRid(alarmMeasBO.getKeisokuRid());
            // 計測内容CD
            measValInfo.setKeisokuCd(alarmMeasBO.getKeisokuCd());
            // 計測内容名称
            measValInfo.setKeisokuNm(alarmMeasBO.getKeisokuNm());
            // 最新計測内容名称
            measValInfo.setNewestKeisokuNm(alarmMeasBO.getKeisokuNm());
            // 計測値
            measValInfo.setKeisoku(alarmMeasBO.getKeisoku());
            // 極性
            measValInfo.setKyokusei(alarmMeasBO.getKyokusei());
            // 計測単位名称
            measValInfo.setKeisokutaniNm(alarmMeasBO.getKeisokutaniNm());
            // 最新計測単位名称
            measValInfo.setNewestKeisokutaniNm(alarmMeasBO.getKeisokutaniNm());
            // しきい値設定値
            measValInfo.setSikiValue(alarmMeasBO.getSikiValue());
            // 計測端子種別CD
            measValInfo.setKeisokutansisbtCd(alarmMeasBO.getKeisokutansisbtCd());
            // 計測値エラーコード
            measValInfo.setKeisokuErrCd(alarmMeasBO.getKeisokuErrCd());
            // 設定値識別CD
            measValInfo.setSetteisbtCd(alarmMeasBO.getSetteisbtCd());
            // 設定値識別名称
            measValInfo.setSetteisbtNm(alarmMeasBO.getSetteisbtNm());
            // 最新設定値識別名称
            measValInfo.setNewestSetteisbtNm(alarmMeasBO.getSetteisbtNm());

            // 警報情報の計測値情報格納リストに追加
            toMeasList.add(measValInfo);
        }
    }

    /**
     * <p>[概 要] 最新計測値情報の書き込み処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param toMeasList 書き込み先計測値情報リスト
     * @param fromMeasList 取得元計測値情報リスト取得
     */
    protected void writeNewestMeasVal(List toMeasList, List fromMeasList) {
        // 計測値BO定義
        AlarmMeasBO alarmMeasBO = null;
        // 警報キャッシュ計測値情報オブジェクト定義
        MeasValInfo measValInfo = null;

        // 取得元計測値件数取得しループ
        int fromMeasCount = fromMeasList.size();
        for (int i = 0; i < fromMeasCount; i++) {
            // 計測値BO取得
            alarmMeasBO = (AlarmMeasBO) fromMeasList.get(i);

            // 既存計測値リストから更新対象計測値取得処理
            int toMeasCount = toMeasList.size();
            for (int j = 0; j < toMeasCount; j++) {
                if (((MeasValInfo) toMeasList.get(j)).getKeisokuRid()
                        == alarmMeasBO.getKeisokuRid()) {
                    // 既存計測値履歴IDと取得元計測値履歴IDが一致した場合
                    // 警報キャッシュ計測値情報取得
                    measValInfo = (MeasValInfo) toMeasList.get(j);
                    // 最新計測内容名称
                    measValInfo.setNewestKeisokuNm(alarmMeasBO.getKeisokuNm());
                    // 最新計測単位名称
                    measValInfo.setNewestKeisokutaniNm(alarmMeasBO.getKeisokutaniNm());
                    // 最新設定値識別名称
                    measValInfo.setNewestSetteisbtNm(alarmMeasBO.getSetteisbtNm());
                    //CW22-0203SI 追加開始
                    // 設定値状態識別CD
                    int boSetteiStatSbt = alarmMeasBO.getSetteisbtCd() / 100;
                    // 警報キャッシュデータ作成中で、電文データ作成中以外(異常、設定値解除)の場合
                    if (measValInfo.getSetteiStatSbtCd() == 1
                            && boSetteiStatSbt != 1) {
                        // しきい値設定値
                        measValInfo.setSikiValue(alarmMeasBO.getSikiValue());
                        // 設定値識別CD
                        measValInfo.setSetteisbtCd(alarmMeasBO.getSetteisbtCd());
                    }
                    //CW22-0203SI 追加終了
                    continue;
                }
            }

            if (measValInfo == null) {
                // 既存計測値から見つからなかった場合
                // 新規計測値情報書き込み処理呼び出し
                writeMeasVal(toMeasList, fromMeasList);
                continue;
            }

        }
    }

    /**
     * <p>[概 要] 未確認警報情報の発生警報に関する各項目を加算します。</p>
     * <p>[詳 細] 警報情報の確認画面表示フラグ(発生)を"表示する"に設定した時に呼び出されます。
     *            この処理で警報種別を判断し、該当項目の件数を加算します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param unconfirmedArmInfo 警報キャッシュの未確認警報情報オブジェクト
     * @param alarmDetailBO 警報個別オブジェクト
     */
    private void incGenUncnfirmdArmInf(UnconfirmedArmInfo unconfirmedArmInfo, AlarmDetailBO alarmDetailBO) {

        // CWK2-0088 FC 追加開始
        boolean isSmjExists = unconfirmedArmInfo.isSmj();
        // CWK2-0088 FC 追加終了

        // 未確認警報情報件数加算処理(発生)呼び出し
        unconfirmedArmInfo.incrementGen(alarmDetailBO.getKeihousbtCd());

        // CWK2-0088 FC 修正開始
        //// 警報発生日時設定処理
        //if (unconfirmedArmInfo.getAlarmGenDt() == null
        //        || unconfirmedArmInfo.getAlarmGenDt().after(alarmDetailBO.getKhafuDt())) {
        //    // 警報発生日時が既存の日付より前の場合、更新する
        //    // 警報発生日時
        //    unconfirmedArmInfo.setAlarmGenDt(alarmDetailBO.getKhafuDt());
        //}
        // 警報発生日時設定処理
        setAlarmGenDt(unconfirmedArmInfo, alarmDetailBO, isSmjExists);
        // CWK2-0088 FC 修正終了
    }

    /**
     * <p>[概 要] 未確認警報情報の復旧警報に関する各項目を加算します。</p>
     * <p>[詳 細] 警報情報の確認画面表示フラグ(復旧)を"表示する"に設定した時に呼び出されます。
     *            この処理で警報種別を判断し、該当項目の件数を加算します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param unconfirmedArmInfo 警報キャッシュの未確認警報情報オブジェクト
     * @param alarmDetailBO 警報個別オブジェクト
     */
    private void incRestUncnfirmdArmInf(UnconfirmedArmInfo unconfirmedArmInfo, AlarmDetailBO alarmDetailBO) {

        // CWK2-0088 FC 追加開始
        boolean isSmjExists = unconfirmedArmInfo.isSmj();
        // CWK2-0088 FC 追加終了

        // 未確認警報情報件数加算処理(復旧)呼び出し
        unconfirmedArmInfo.incrementRest(alarmDetailBO.getKeihousbtCd());

        // CWK2-0088 FC 修正開始
        //// 警報発生日時設定処理
        //if (unconfirmedArmInfo.getAlarmGenDt() == null
        //        || unconfirmedArmInfo.getAlarmGenDt().after(alarmDetailBO.getKhafuDt())) {
        //    // 警報発生日時が既存の日付より前の場合、更新
        //    // 警報発生日時
        //    unconfirmedArmInfo.setAlarmGenDt(alarmDetailBO.getKhafuDt());
        //}
        // 警報発生日時設定処理
        setAlarmGenDt(unconfirmedArmInfo, alarmDetailBO, isSmjExists);
        // CWK2-0088 FC 修正終了
    }

    /**
     * <p>[概 要] 発生中警報情報の各項目を加算します。</p>
     * <p>[詳 細] 警報情報の発生中画面表示フラグを"表示する"に設定した時に呼び出されます。
     *            この処理で警報種別を判断し、該当項目の件数を加算します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param udgenAlarmInfo 警報キャッシュの発生中警報情報オブジェクト
     * @param alarmDetailBO 警報個別オブジェクト
     */
    private void incUdgenArmInf(UdgenAlarmInfo udgenAlarmInfo, AlarmDetailBO alarmDetailBO) {
        // 発生中警報情報加算処理呼び出し
        udgenAlarmInfo.incrementThis(alarmDetailBO.getMbFlg(),
                                     alarmDetailBO.getKeihousbtCd());

        // 停電(M系)警報発生日時設定処理
        if (alarmDetailBO.getMbFlg() == MbFlgConstants.M
                && KeihoSibtJudge.isPowerFailure(alarmDetailBO.getKeihousbtCd())) {
            // M系･簡易RE識別フラグがM系、かつ警報種別が停電の場合

            if (udgenAlarmInfo.getPowerFailMnGenDt() == null
                    || udgenAlarmInfo.getPowerFailMnGenDt().after(alarmDetailBO.getKhafuDt())) {
                // 警報発生日時が既存の日付より前の場合、設定
                // 停電（Ｍ系）発生日時
                udgenAlarmInfo.setPowerFailMnGenDt(alarmDetailBO.getKhafuDt());
                // 停電（Ｍ系）発生日時の警報日時識別設定
                udgenAlarmInfo.setGenKeihoDtSbt(alarmDetailBO.getKeihodtSbt());
            }
        }

        // 警報発生日時設定処理
        if (udgenAlarmInfo.getAlarmGenDt() == null
                || udgenAlarmInfo.getAlarmGenDt().after(alarmDetailBO.getKhafuDt())) {
            // 警報発生日時が既存の日付より前の場合
            // 警報発生日時
            udgenAlarmInfo.setAlarmGenDt(alarmDetailBO.getKhafuDt());
        }
    }

    /**
     * <p>[概 要] 発生中警報情報の各項目を減算します。</p>
     * <p>[詳 細] 警報情報の発生中画面表示フラグを"表示しない"に設定した時に呼び出されます。
     *            この処理で警報種別を判断し、該当項目の件数を加算します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param udgenAlarmInfo 警報キャッシュの発生中警報情報オブジェクト
     * @param alarmDetailBO 警報個別オブジェクト
     */
    private void decUdgenArmInf(UdgenAlarmInfo udgenAlarmInfo, AlarmDetailBO alarmDetailBO) {
        // 発生中警報情報減算処理呼び出し
        udgenAlarmInfo.decrementThis(alarmDetailBO.getMbFlg(),
                                     alarmDetailBO.getKeihousbtCd());
    }

    /**
     * <p>[概 要] 未確認警報情報の各項目の加算を行い、確認画面表示フラグに"表示する"を設定します。</p>
     * <p>[詳 細] 既存の確認画面表示フラグがNull、または"表示しない"場合に"表示する"を設定し、
     *            未確認警報情報の各項目の加算処理を行ないます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @param alarmDetailBO 警報個別オブジェクト
     */
    protected void setIncUncnfirmdArmInf(BillInfo billInfo, AlarmInfo alarmInfo, AlarmDetailBO alarmDetailBO) {

        // 発生・復旧識別判定
        if (alarmDetailBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
            // -----------
            // 発生の場合
            // -----------
            // 確認画面表示フラグ（発生）判定
            switch (alarmInfo.getGenConfirmDispFlg()) {
                // 既存の設定内容が"表示する"場合
                case ConfirmDispFlgConstants.DISP_YES:
                    return;
                // 既存の設定内容が"表示しない"場合
                case ConfirmDispFlgConstants.DISP_NONE:
                // Nullの場合
                case NullValueConstants.INT_NULL:
                    // 未確認警報情報件数加算処理(発生)呼び出し
                    incGenUncnfirmdArmInf(billInfo.getUnconfirmedArmInfo(), alarmDetailBO);
                    // 確認画面表示フラグ（発生）に"表示する"を設定
                    alarmInfo.setGenConfirmDispFlg(ConfirmDispFlgConstants.DISP_YES);
                    //v3_1-23 追加開始
                    //対応分類付与警報数加算処理
                    setIncTaiouKindCnt(billInfo, alarmInfo, alarmDetailBO);
                    //v3_1-23 追加終了
                    return;
                // 条件に当てはまらない場合
                default:
                    return;
            }
        } else if (alarmDetailBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
            // -----------
            // 復旧の場合
            // -----------
            // 確認画面表示フラグ（復旧）判定
            switch (alarmInfo.getRestConfirmDispFlg()) {
                // 既存の設定内容が"表示する"場合
                case ConfirmDispFlgConstants.DISP_YES:
                    return;
                // 既存の設定内容が"表示しない"場合
                case ConfirmDispFlgConstants.DISP_NONE:
                // Nullの場合
                case NullValueConstants.INT_NULL:
                    // 未確認警報情報件数加算処理(復旧)呼び出し
                    incRestUncnfirmdArmInf(billInfo.getUnconfirmedArmInfo(), alarmDetailBO);
                    // 確認画面表示フラグ（復旧）に"表示する"を設定
                    alarmInfo.setRestConfirmDispFlg(ConfirmDispFlgConstants.DISP_YES);
                    //v3_1-23 追加開始
                    //対応分類付与警報数計算
                    setIncTaiouKindCnt(billInfo, alarmInfo, alarmDetailBO);
                    //v3_1-23 追加終了
                    return;
                // 条件に当てはまらない場合
                default:
                    return;
            }
        }
    }

    /**
     * <p>[概 要] 未確認警報情報の各項目の減算を行い、確認画面表示フラグに"表示しない"を設定します。</p>
     * <p>[詳 細] 既存の確認画面表示フラグが"表示する"場合に"表示しない"を設定し、
     *            未確認警報情報の各項目の減算処理を行ないます。
     *            既存の確認画面表示フラグがNullの場合に"表示しない"を設定し、
     *            未確認警報情報の各項目の減算処理は行ないません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @param alarmDetailBO 警報個別オブジェクト
     */
    protected void setDecUncnfirmdArmInf(BillInfo billInfo, AlarmInfo alarmInfo, AlarmDetailBO alarmDetailBO) {

        // 発生・復旧識別判定
        if (alarmDetailBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
            // -----------
            // 発生の場合
            // -----------
            // 確認画面表示フラグ（発生）判定
            switch (alarmInfo.getGenConfirmDispFlg()) {
                // 既存の設定内容が"表示する"場合
                case ConfirmDispFlgConstants.DISP_YES:
                    // 未確認警報情報件数減算処理(発生)呼び出し
                    billInfo.getUnconfirmedArmInfo().decrementGen(alarmInfo.getKeihousbtCd());
                    // 確認画面表示フラグ（発生）に"表示しない"を設定
                    alarmInfo.setGenConfirmDispFlg(ConfirmDispFlgConstants.DISP_NONE);
                    // v3_1-23 追加開始
                    // 対応分類付与警報数減算処理
                    setDecTaiouKindCnt(billInfo, alarmInfo, alarmDetailBO);
                    // v3_1-23 追加終了
                    return;
                // 既存の設定内容が"表示しない"場合
                case ConfirmDispFlgConstants.DISP_NONE:
                    return;
                // Nullの場合
                case NullValueConstants.INT_NULL:
                    // 確認画面表示フラグ（発生）に"表示しない"を設定
                    alarmInfo.setGenConfirmDispFlg(ConfirmDispFlgConstants.DISP_NONE);
                    return;
                // 条件に当てはまらない場合
                default:
                    return;
            }
        } else if (alarmDetailBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
            // -----------
            // 復旧の場合
            // -----------
            // 確認画面表示フラグ（復旧）判定
            switch (alarmInfo.getRestConfirmDispFlg()) {
                // 既存の設定内容が"表示する"場合
                case ConfirmDispFlgConstants.DISP_YES:
                    // 未確認警報情報件数減算処理(復旧)呼び出し
                    billInfo.getUnconfirmedArmInfo().decrementRest(alarmInfo.getKeihousbtCd());
                    // 確認画面表示フラグ（復旧）に"表示しない"を設定
                    alarmInfo.setRestConfirmDispFlg(ConfirmDispFlgConstants.DISP_NONE);
                    // v3_1-23 追加開始
                    // 対応分類付与警報数減算処理
                    setDecTaiouKindCnt(billInfo, alarmInfo, alarmDetailBO);
                    // v3_1-23 追加終了
                    return;
                // 既存の設定内容が"表示しない"場合
                case ConfirmDispFlgConstants.DISP_NONE:
                    return;
                // Nullの場合
                case NullValueConstants.INT_NULL:
                    // 確認画面表示フラグ（復旧）に"表示しない"を設定
                    alarmInfo.setRestConfirmDispFlg(ConfirmDispFlgConstants.DISP_NONE);
                    return;
                // 条件に当てはまらない場合
                default:
                    return;
            }
        }
    }

    /**
     * <p>[概 要] 発生中警報情報の各項目の加算を行い、発生中画面表示フラグに"表示する"を設定します。</p>
     * <p>[詳 細] 既存の発生中画面表示フラグがNull、または"表示しない"場合に"表示する"を設定し、
     *            発生中警報情報の各項目の加算処理を行ないます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @param alarmDetailBO 警報個別オブジェクト
     */
    protected void setIncUdgenArmInf(BillInfo billInfo, AlarmInfo alarmInfo, AlarmDetailBO alarmDetailBO) {

        // 発生中画面表示フラグ判定
        switch (alarmInfo.getUdgenScrDispFlg()) {
            // 既存の設定内容が"表示する"場合
            case UdgenScrDispFlgConstants.DISP_YES:
                return;
            // 既存の設定内容が"表示しない"場合
            case UdgenScrDispFlgConstants.DISP_NONE:
            // 既存の設定内容が"削除対象警報"場合
            case UdgenScrDispFlgConstants.DELETE_ALARM:
            // Nullの場合
            case NullValueConstants.INT_NULL:
                // 発生中警報情報件数加算処理呼び出し
                incUdgenArmInf(billInfo.getUdgenAlarmInfo(), alarmDetailBO);
                // 発生中画面表示フラグに"表示する"を設定
                alarmInfo.setUdgenScrDispFlg(UdgenScrDispFlgConstants.DISP_YES);
                return;
            // 条件に当てはまらない場合
            default:
                return;
        }
    }

    /**
     * <p>[概 要] 発生中警報情報の各項目の減算を行い、発生中画面表示フラグに"表示しない"を設定します。</p>
     * <p>[詳 細] 既存の発生中画面表示フラグが"表示する"場合に"表示しない"を設定し、
     *            発生中警報情報の各項目の減算処理を行ないます。
     *            既存の発生中画面表示フラグがNullの場合に"表示しない"を設定し、
     *            発生中警報情報の各項目の減算処理は行ないません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @param alarmDetailBO 警報個別オブジェクト
     */
    protected void setDecUdgenArmInf(BillInfo billInfo, AlarmInfo alarmInfo, AlarmDetailBO alarmDetailBO) {

        // 発生中画面表示フラグ判定
        switch (alarmInfo.getUdgenScrDispFlg()) {
            // 既存の設定内容が"表示する"場合
            case UdgenScrDispFlgConstants.DISP_YES:
                // 発生中警報情報件数減算処理呼び出し
                decUdgenArmInf(billInfo.getUdgenAlarmInfo(), alarmDetailBO);
                // 発生中画面表示フラグに"表示しない"を設定
                alarmInfo.setUdgenScrDispFlg(UdgenScrDispFlgConstants.DISP_NONE);
                return;
            // 既存の設定内容が"表示しない"場合
            case UdgenScrDispFlgConstants.DISP_NONE:
                return;
            // 既存の設定内容が"削除対象警報"場合
            case UdgenScrDispFlgConstants.DELETE_ALARM:
            // Nullの場合
            case NullValueConstants.INT_NULL:
                // 発生中画面表示フラグに"表示しない"を設定
                alarmInfo.setUdgenScrDispFlg(UdgenScrDispFlgConstants.DISP_NONE);
                return;
            // 条件に当てはまらない場合
            default:
                return;
        }
    }

    /**
     * <p>[概 要] 受信した警報個別オブジェクトに対して通信異常マスク中フラグ設定処理を行います。</p>
     * <p>[詳 細] 初期ロード確認警報、初期ロード発生中警報で使用されます。</p>
     * <p>[備 考] 監視画面側では、通信異常の発生警報には通信異常のマスクが設定されていないという前提で
     *            処理を行なう必要があります。しかし、実際にはマスクが設定された状態で受信する可能性が
     *            あるために、条件に一致する電文に対して「正常」を設定します。</p>
     * @param alarmDetailBO 警報個別オブジェクト
     */
    protected void setTushincFlg(AlarmDetailBO alarmDetailBO) {

        // 発生復旧フラグ＝「発生」、
        // 且つＭ系・簡易ＲＥ識別フラグ＝「Ｍ系」、
        // 且つ警報種別ＣＤ＝「通信異常」
        if (alarmDetailBO.getHeHuFlg() == HeHuFlgConstants.GENERATING
                && alarmDetailBO.getMbFlg() == MbFlgConstants.M
                && alarmDetailBO.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE) {

            // 通信異常マスク中フラグに「正常」設定
            alarmDetailBO.setTushincFlg(TushinCFlgConstants.NORMAL);
        }
    }

    /**
     * <p>[概 要] 警報キャッシュに書き込まれている警報の発生／復旧を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @return 1：復旧　2：発生　0:新規警報（発生／復旧どちらでもない）
     */
    protected int judgeHeHu(AlarmInfo alarmInfo) {

        if (alarmInfo.getRestId() != NullValueConstants.LONG_NULL) {
            // 復旧
            return RESTALARM;
        } else if (alarmInfo.getGenId() != NullValueConstants.LONG_NULL
                && alarmInfo.getRestId() == NullValueConstants.LONG_NULL) {
            // 発生
            return GENALARM;
        } else if (alarmInfo.getGenId() == NullValueConstants.LONG_NULL
                && alarmInfo.getRestId() == NullValueConstants.LONG_NULL) {
            // 新規警報
            return NEWALARM;
        }
        // 以上のいずれにも当てはまらない
        return 99;
    }

    /**
     * <p>[概 要] 警報発生日時の設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0088 FC 対応により追加。</p>
     * @param unconfirmedArmInfo 警報キャッシュの未確認警報情報オブジェクト
     * @param alarmDetailBO 警報個別オブジェクト
     * @param isSmjExists SMJ存在有無
     */
    private void setAlarmGenDt(UnconfirmedArmInfo unconfirmedArmInfo,
            AlarmDetailBO alarmDetailBO,
            boolean isSmjExists) {
        //v2_2-18 変更開始
        // 発生日時がnullの場合は無条件に設定
        //if (unconfirmedArmInfo.getAlarmGenDt() == null) {
        //    unconfirmedArmInfo.setAlarmGenDt(alarmDetailBO.getKhafuDt());
        //    return;
        //}
        //// 今回の警報がＳＭＪで他にＳＭＪ警報がない場合
        //if (alarmDetailBO.getKeihousbtCd() == KeihouSbtCdConstants.SMJ && !isSmjExists) {
        //    unconfirmedArmInfo.setAlarmGenDt(alarmDetailBO.getKhafuDt());
        //    return;
        //}
        //
        //// 今回の警報がＳＭＪで他にＳＭＪ警報がある場合
        //if (alarmDetailBO.getKeihousbtCd() == KeihouSbtCdConstants.SMJ && isSmjExists
        //        && unconfirmedArmInfo.getAlarmGenDt().after(alarmDetailBO.getKhafuDt())) {
        //    // 警報発生日時が既存の日付より前の場合、更新
        //    unconfirmedArmInfo.setAlarmGenDt(alarmDetailBO.getKhafuDt());
        //    return;
        //}
        //
        //// 今回の警報がＳＭＪ以外で他にＳＭＪ警報がない場合
        //if (alarmDetailBO.getKeihousbtCd() != KeihouSbtCdConstants.SMJ && !isSmjExists
        //        && unconfirmedArmInfo.getAlarmGenDt().after(alarmDetailBO.getKhafuDt())) {
        //    // 警報発生日時が既存の日付より前の場合、更新
        //    unconfirmedArmInfo.setAlarmGenDt(alarmDetailBO.getKhafuDt());
        //    return;
        //}

        // 発生日時がnullの場合は無条件に設定
        if (alarmDetailBO.getKeihousbtCd() != KeihouSbtCdConstants.POWER_FAILURE && unconfirmedArmInfo.getAlarmGenDt() == null) {
            unconfirmedArmInfo.setAlarmGenDt(alarmDetailBO.getKhafuDt());
            return;
        }
        // 今回の警報が停電以外で場合
        if (alarmDetailBO.getKeihousbtCd() != KeihouSbtCdConstants.POWER_FAILURE
          && unconfirmedArmInfo.getAlarmGenDt().after(alarmDetailBO.getKhafuDt())) {
            // 警報発生日時が既存の日付より前の場合、更新
            unconfirmedArmInfo.setAlarmGenDt(alarmDetailBO.getKhafuDt());
            return;
        }
        //v2_2-18 変更終了

    }

    /**
     * <p>[概 要] 受信した警報個別オブジェクトに対してビルの警報対応分類CD更新設定処理を行います。</p>
     * <p>[詳 細] 非同期警報で使用されます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_1-23 追加。</p>
     * @param alarmDetailBO 警報個別オブジェクト
     * @param alarmInfo 警報キャッシュの既存警報
     */
    protected void updateTaioubunruiCd(AlarmInfo alarmInfo, AlarmDetailBO alarmDetailBO) {

        //対応分類に値が設定されている
        if (alarmDetailBO.getTaioubunruiCd() != NullValueConstants.INT_NULL
                && alarmDetailBO.getTaioubunruiCd() != alarmInfo.getTaioubunruiCd()) {
            //対応分類付CDを更新
            alarmInfo.setTaioubunruiCd(alarmDetailBO.getTaioubunruiCd());
            //対応分類名称を更新
            alarmInfo.setTaioubunruiNm(alarmDetailBO.getTaioubunruiNm());
        }
    }

    /**
     * <p>[概 要] 受信した警報個別オブジェクトに対してビルの対応分類付与警報数設定処理を行います。</p>
     * <p>[詳 細] 非同期警報で使用されます。</p>
     * <p>[備 考] 対応分類に値が設定されている場合「対応分類付与警報数」を加算する</p>
     * <p>[履 歴] v3_1-23 追加。</p>
     * @param alarmDetailBO 警報個別オブジェクト
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     */
    protected void setIncTaiouKindCnt(BillInfo billInfo, AlarmInfo alarmInfo, AlarmDetailBO alarmDetailBO) {
        // 対応分類付与警報合計数
        int taiouCount = 0;
        //対応分類に値が設定されている
        if (alarmDetailBO.getTaioubunruiCd() != NullValueConstants.INT_NULL) {
            //発生場合
            if (alarmDetailBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                //対応分類付与警報数加算
                taiouCount++;
            } else if (alarmDetailBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                //復旧場合
                if (alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {
                    //発生警報非表示,かつ復旧警報表示場合
                    if (alarmInfo.getGenConfirmDispFlg() == ConfirmDispFlgConstants.DISP_NONE) {
                        //対応分類付与警報数加算
                        taiouCount++;
                    } else {
                        //警報キャッシュの対応分類ＣＤがＮＵＬＬ場合
                        if (alarmInfo.getTaioubunruiCd() == NullValueConstants.INT_NULL) {
                            //対応分類付与警報数加算
                            taiouCount++;
                        }
                    }
                } else {
                    //復旧警報非表示場合
                    //発生警報表示、かつ警報キャッシュの対応分類ＣＤがＮＵＬＬ場合
                    if (alarmInfo.getGenConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES
                            && alarmInfo.getTaioubunruiCd() == NullValueConstants.INT_NULL) {
                        //対応分類付与警報数
                        taiouCount++;
                    }
                }

            }

        } else {
            // 対応分類設定されていない場合
            // 警報復旧場合
            if (alarmDetailBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                // 警報キャッシュの対応分類ＣＤが設定されている、かつ発生警報確認表示フラグ非表示場合
                if (alarmInfo.getGenConfirmDispFlg() == ConfirmDispFlgConstants.DISP_NONE
                        && alarmInfo.getTaioubunruiCd() != NullValueConstants.INT_NULL) {

                    // CW31-0506SI変更開始
                    //// 対応分類付与警報数加算
                    //taiouCount++;
                    // 受信した復旧警報の確認表示フラグが表示の場合
                    if (alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {
                        // 対応分類付与警報数加算
                        taiouCount++;
                    }
                    // CW31-0506SI変更終了

                }
            }
        }
        //ビル情報オブジェクトに対応分類付与警報数を設定
        billInfo.setTaiouKindCnt(billInfo.getTaiouKindCnt() + taiouCount);
    }

    /**
     * <p>[概 要] 受信した警報個別オブジェクトに対してビルの対応分類付与警報数設定処理を行います。</p>
     * <p>[詳 細] 非同期警報で使用されます。</p>
     * <p>[備 考] 対応分類に値が設定されている場合「対応分類付与警報数」を減算する</p>
     * <p>[履 歴] v3_1-23 追加。</p>
     * @param alarmDetailBO 警報個別オブジェクト
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     */
    protected void setDecTaiouKindCnt(BillInfo billInfo, AlarmInfo alarmInfo, AlarmDetailBO alarmDetailBO) {
        // 対応分類付与警報合計数
        int taiouCount = 0;
        //警報キャッシュの対応分類に値が設定されている
        if (alarmInfo.getTaioubunruiCd() != NullValueConstants.INT_NULL) {
            //発生場合
            if (alarmDetailBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                if (alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_NONE
                        || alarmInfo.getRestConfirmDispFlg() == NullValueConstants.INT_NULL) {
                    //対応分類付与警報数減算
                    taiouCount--;
                }
            } else if (alarmDetailBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                //復旧場合
                //発生警報非表示場合
                if (alarmInfo.getGenConfirmDispFlg() == ConfirmDispFlgConstants.DISP_NONE
                        || alarmInfo.getGenConfirmDispFlg() == NullValueConstants.INT_NULL) {
                    //対応分類付与警報数加算
                    taiouCount--;
                }
            }
        }
        //ビル情報オブジェクトに対応分類付与警報数を設定
        billInfo.setTaiouKindCnt(billInfo.getTaiouKindCnt() + taiouCount);
    }

    /**
     * <p>[概 要] 特異情報有無フラグの書き込み処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_2-365 追加。</p>
     * @param alarmInfo 警報キャッシュの警報情報オブジェクト
     * @param alarmDetailBO 警報個別オブジェクト
     */
    protected void writeTokuInfoFlgAlarmInfo(AlarmInfo alarmInfo, AlarmDetailBO alarmDetailBO) {
        // 装置特異情報有無フラグ
        alarmInfo.setSotiTokuInfoFlg(alarmDetailBO.getSotiTokuInfoFlg());
        // 警報特異情報有無フラグ
        alarmInfo.setKeihoTokuInfoFlg(alarmDetailBO.getKeihoTokuInfoFlg());
    }
}

/*
 * $Log: AbstractAlarmDetailCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
