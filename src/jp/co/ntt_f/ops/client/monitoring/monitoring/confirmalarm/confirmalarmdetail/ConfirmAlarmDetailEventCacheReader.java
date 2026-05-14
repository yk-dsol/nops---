package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IMonitoringEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.MeasureValueUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.MeasureValueUtil.MeasureValueParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmDispFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheReader;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.IAlarmInfoFinder;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MeasValInfo;
//v2_2-18 開始行
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuTansiSbtCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報確認詳細機能で使用する警報キャッシュの参照処理です。</p>
 * <p>[詳 細] 非同期電文受信、状態変化受信の際に使用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/08/24 CWK2-0144 PT2 対応。
 *            2007/01/16 v2_2-28 変更。
 *            2007/01/31 v2_2-18,25 変更。
 *            2007/03/01 CW22-0093SI バグ修正。
 *            2007/04/16 CW22-0271SI バグ修正
 *            2008/02/06 v3_2-365 変更
 *            2026/03/06 IV-V1-2-3 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 * @author 2006/08/24 原口 雅則 CWK2-0144 PT2 バグ修正
 * @author 2007/01/16 李 可 v2_2-28 変更
 * @author 2007/01/31 李 可 v2_2-18,25 変更
 * @author 2007/03/01 鄭林琳 CW22-0093SI バグ修正
 * @author 2007/04/16 方頴慧 CW22-0271SI バグ修正
 * @author 2008/02/06 宮澤 宇寛 v3_2-365 変更
 * @author 2026/03/06 金 スヒョン IV-V1-2-3 変更
 */
public class ConfirmAlarmDetailEventCacheReader extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmDetailEventCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(ConfirmAlarmDetailEventCacheReader.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    ConfirmAlarmDetailEventCacheReader() {
    }

    /**
     * <p>[概 要] 警報情報の計測値情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param measValInfo 警報情報の計測値情報
     * @param confirmAlarmDetailMeasValInfo 警報確認詳細の計測値情報
     * @param sotiIfCd 設備IF種別
     * @return 警報確認詳細の計測値情報
     */
    private ConfirmAlarmDetailMeasValInfo setMeasValInfo(MeasValInfo measValInfo,
                                                          ConfirmAlarmDetailMeasValInfo confirmAlarmDetailMeasValInfo,
                                                          int sotiIfCd) {

        // 計測内容CD
        confirmAlarmDetailMeasValInfo.setKeisokuCd(measValInfo.getKeisokuCd());
        // 計測内容名称
        confirmAlarmDetailMeasValInfo.setKeisokuNm(measValInfo.getKeisokuNm());
        // 計測値
        confirmAlarmDetailMeasValInfo.setKeisoku(measValInfo.getKeisoku());
        // 極性
        confirmAlarmDetailMeasValInfo.setKyokusei(measValInfo.getKyokusei());
        // 計測単位名称
        confirmAlarmDetailMeasValInfo.setKeisokutaniNm(measValInfo.getKeisokutaniNm());
        // しきい値設定値
        confirmAlarmDetailMeasValInfo.setSikiValue(measValInfo.getSikiValue());
        // 計測端子種別CD
        confirmAlarmDetailMeasValInfo.setKeisokutansisbtCd(measValInfo.getKeisokutansisbtCd());
        // 計測値エラーコード
        confirmAlarmDetailMeasValInfo.setKeisokuErrCd(measValInfo.getKeisokuErrCd());
        // 設定値識別CD
        confirmAlarmDetailMeasValInfo.setSetteisbtCd(measValInfo.getSetteisbtCd());
        // 設定値識別名称
        confirmAlarmDetailMeasValInfo.setSetteisbtNm(measValInfo.getSetteisbtNm());
        // 設備I/F種別
        confirmAlarmDetailMeasValInfo.setSotiIfCd(sotiIfCd);
        //v2_2-28 追加行
        // 設定状態識別CD
        confirmAlarmDetailMeasValInfo.setSetteiJyotaiSbtCd(measValInfo.getSetteiStatSbtCd());

        return confirmAlarmDetailMeasValInfo;
    }

    /**
     * <p>[概 要] 計測値取得用の引数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param measInfo 計測値情報
     * @param tm1Value 時間しきい値1
     * @param tm2Value 時間しきい値2
     * @param keihoSibtCd 警報識別CD
     * @return 計測値取得用の引数
     */
    private MeasureValueParameters setMeasPrameters(ConfirmAlarmDetailMeasValInfo measInfo,
                                                     int tm1Value,
                                                     int tm2Value,
                                                     int keihoSibtCd) {

        MeasureValueUtil.MeasureValueParameters params
            = new MeasureValueUtil.MeasureValueParameters();

        // 計測内容名称設定
        params.setKeisokuNm(measInfo.getKeisokuNm());
        // 計測値設定
        params.setMeasValue(measInfo.getKeisoku());
        // 極性設定
        params.setPoleMark(measInfo.getKyokusei());
        // 計測単位名称設定
        params.setUnit(measInfo.getKeisokutaniNm());
        // しきい値設定値設定
        params.setSikiValue(measInfo.getSikiValue());
        // 計測端子種別CD
        params.setKeisokutansisbtCd(measInfo.getKeisokutansisbtCd());
        // 計測値エラーコード
        params.setMeasValueErrorCd(measInfo.getKeisokuErrCd());
        // 設定値識別名称
        params.setSetteisbtNm(measInfo.getSetteisbtNm());
        // 警報識別CD
        params.setKeihoSibtCd(keihoSibtCd);
        // 設備I/F種別
        params.setEquipIFKind(measInfo.getSotiIfCd());
        // 時間しきい値1設定値
        params.setTm1Value(tm1Value);
        // 時間しきい値2設定値
        params.setTm2Value(tm2Value);
        //v2_2-28 追加行
        // 設定状態識別CD
        params.setSetteiJyotaiSbtCd(measInfo.getSetteiJyotaiSbtCd());
        return params;
    }

    /**
     * <p>[概 要] 時間しきい値計測値取得用の引数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoSibtCd 警報識別CD
     * @param sotiIfCd 設備I/F CD
     * @param setteisbtCd1 設定値識別CD1
     * @param tm1Value 時間しきい値1
     * @param setteisbtCd2 設定値識別CD2
     * @param tm2Value 時間しきい値2
     * @return 計測値取得用の引数
     */
    private MeasureValueParameters createMeasureValueParameters(
            int keihoSibtCd,
            int sotiIfCd,
            int setteisbtCd1,
            int tm1Value,
            int setteisbtCd2,
            int tm2Value) {

        MeasureValueUtil.MeasureValueParameters params = new MeasureValueUtil.MeasureValueParameters();

        // 計測単位名称
        params.setUnit("H");
        // 計測端子種別CD
        params.setKeisokutansisbtCd(KeisokuTansiSbtCdConstants.TIME);
        // 計測値エラーコード
        params.setMeasValueErrorCd(KeisokuErrCdConstants.NORMAL);

        // 警報識別CD
        params.setKeihoSibtCd(keihoSibtCd);
        // 設備I/F種別
        params.setEquipIFKind(sotiIfCd);
        // 設定値識別ＣＤ１
        params.setSetteisbtCd1(setteisbtCd1);
        // 時間しきい値1設定値
        params.setTm1Value(tm1Value);
        // 設定値識別ＣＤ２
        params.setSetteisbtCd2(setteisbtCd2);
        // 時間しきい値2設定値
        params.setTm2Value(tm2Value);

        return params;
    }

    /**
     * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
     * <p>[詳 細] 警報キャッシュから警報確認詳細機能で必要となるデータを取得し、取得した
     *            データを警報確認詳細機能で使用する警報情報のコレクションに格納して返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するビルID
     * @return 警報キャッシュから読み取った情報を格納したコレクション
     */
    public Collection readCache(Object readHelper) {

        // イベントパラメータの取得
        IMonitoringEventParameters eventParameters = (IMonitoringEventParameters) readHelper;

        // 警報キャッシュから読み取った情報を格納するリスト
        List bufferAlarmInfoList = new ArrayList();
        // 計測値情報を格納するリスト
        List measList = new ArrayList();
        // 発生の計測値情報格納用変数
        ConfirmAlarmDetailMeasValInfo genAlarmMeasValInfo = null;
        // 復旧の計測値情報格納用変数
        ConfirmAlarmDetailMeasValInfo restAlarmMeasValInfo = null;
        // イベントパラメータ重複チェック用変数
        HashSet hashSet = new HashSet();

        // ビル情報の取得
        BillInfo billInfo = this.getBillInfo(eventParameters.getBillId());

        // ビル情報を取得
        if (billInfo != null) {

            // ビル情報を格納用オブジェクト
            ConfirmAlarmDetailBillInfo confirmAlarmDetailBillInfo = new ConfirmAlarmDetailBillInfo();

            // ブロック支店名称
            confirmAlarmDetailBillInfo.setSitenNm(billInfo.getSitenNm());
            // 県域支店名称
            confirmAlarmDetailBillInfo.setEigyoNm(billInfo.getEigyoNm());
            // サービスセンタ名称
            confirmAlarmDetailBillInfo.setScNm(billInfo.getScNm());
            // ビルランクCD
            confirmAlarmDetailBillInfo.setBlrankCd(billInfo.getBlrankCd());
            // ビルランク記号
            confirmAlarmDetailBillInfo.setBillRk(billInfo.getBillRk());
            // ビル名称
            confirmAlarmDetailBillInfo.setBillNm(billInfo.getBillNm());
            // ビル読み仮名
            confirmAlarmDetailBillInfo.setBillKnm(billInfo.getBillKnm());
            // 監視資産管理会社CD
            confirmAlarmDetailBillInfo.setKSisnkaiCd(billInfo.getKSisnkaiCd());
            // 監視資産管理会社名称
            confirmAlarmDetailBillInfo.setKSisnkaiNm(billInfo.getKSisnkaiNm());
            // エンジン有無
            confirmAlarmDetailBillInfo.setEngFlag(billInfo.getEngFlag());
            // 入局中
            confirmAlarmDetailBillInfo.setEnterStat(billInfo.getEnterStat());
            // 特定作業中
            confirmAlarmDetailBillInfo.setTokuteiOnFlg(billInfo.getTokuteiOnFlg());
            // v3_2-365 追加開始
            // ビル特異情報有無フラグ
            confirmAlarmDetailBillInfo.setBillTokuiFlg(billInfo.getBilTokuInfoFlg());
            // v3_2-365 追加終了
            // IV-V1-2-3 追加開始
            // Ｂ系ＭＪ警報（共有）件数
            confirmAlarmDetailBillInfo.setMjBComCnt(billInfo.getUdgenAlarmInfo().getMjBComCnt());
            // Ｂ系ＭＮ警報（共有）件数
            confirmAlarmDetailBillInfo.setMnBComCnt(billInfo.getUdgenAlarmInfo().getMnBComCnt());
            // Ｂ系通信異常警報（共有）件数
            confirmAlarmDetailBillInfo.setCommTrblBComCnt(billInfo.getUdgenAlarmInfo().getCommTrblBComCnt());
            // Ｂ系ＭＪ警報件数
            confirmAlarmDetailBillInfo.setMjBCnt(billInfo.getUdgenAlarmInfo().getMjBCnt());
            // Ｂ系ＭＮ警報件数
            confirmAlarmDetailBillInfo.setMnBCnt(billInfo.getUdgenAlarmInfo().getMnBCnt());
            // Ｂ系通信異常警報件数
            confirmAlarmDetailBillInfo.setCommTrblBCnt(billInfo.getUdgenAlarmInfo().getCommTrblBCnt());
            // IV-V1-2-3 追加終了

            // ビル情報に紐づく警報情報の取得
            List alarmInfoList = billInfo.findAlarmInfoList(new ConfirmAlarmDetailTargetFinder());
            for (int i = 0; i < alarmInfoList.size(); i++) {

                // 警報情報を取得
                AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(i);
                
                //v2_2-18 追加開始
                if(alarmInfo.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE){
                    // 警報情報の警報種別CD：停電の場合は　リストに入れてない
                    continue;
                }
                //v2_2-18 追加終了

                for (int j = 0; j < eventParameters.getGenIdList().length; j++) {

                    // ビル情報に紐づく警報情報の発生警報IDとイベントパラメータの発生警報IDが一致し、
                    // なおかつ、その警報が警報キャッシュ上から取得されていない場合
                    if (alarmInfo.getGenId() == eventParameters.getGenIdList()[j]
                           && !hashSet.contains(new Long(eventParameters.getGenIdList()[j]))) {

                        // 重複チェック用変数にイベントパラメータを格納
                        hashSet.add(new Long(eventParameters.getGenIdList()[j]));
                        // 警報確認詳細機能で使用する警報情報を生成
                        ConfirmAlarmDetailAlarmInfo confirmAlarmDetailAlarmInfo = new ConfirmAlarmDetailAlarmInfo();

                        // 警報情報の発生警報ID
                        confirmAlarmDetailAlarmInfo.setGenId(alarmInfo.getGenId());
                        // 警報情報の復旧警報ID
                        confirmAlarmDetailAlarmInfo.setRestId(alarmInfo.getRestId());
                        // 警報情報のＭ系・簡易ＲＥ識別フラグ
                        confirmAlarmDetailAlarmInfo.setMbFlg(alarmInfo.getMbFlg());
                        // 警報情報の発生・復旧識別
                        confirmAlarmDetailAlarmInfo.setGenRestDisting(alarmInfo.getGenRestDisting());
                        // 警報情報の警報内容CD
                        confirmAlarmDetailAlarmInfo.setKeihouCd(alarmInfo.getKeihouCd());
                        // 警報情報の警報内容名称
                        confirmAlarmDetailAlarmInfo.setKeihouNm(alarmInfo.getKeihouNm());
                        // 警報情報の警報種別CD
                        confirmAlarmDetailAlarmInfo.setKeihousbtCd(alarmInfo.getKeihousbtCd());
                        // 警報情報の警報種別名称
                        confirmAlarmDetailAlarmInfo.setKeihousbtNm(alarmInfo.getKeihousbtNm());
                        // 警報情報の警報識別CD
                        confirmAlarmDetailAlarmInfo.setKeihoSibtCd(alarmInfo.getKeihoSibtCd());
                        // 警報情報の警報識別詳細CD
                        confirmAlarmDetailAlarmInfo.setKeihoSistCd(alarmInfo.getKeihoSistCd());
                        // 警報情報の対応分類CD
                        confirmAlarmDetailAlarmInfo.setTaioubunruiCd(alarmInfo.getTaioubunruiCd());
                        // 警報情報の対応分類名称
                        confirmAlarmDetailAlarmInfo.setTaioubunruiNm(alarmInfo.getTaioubunruiNm());
                        // 警報情報の共有フラグ
                        confirmAlarmDetailAlarmInfo.setKyoyuFlg(alarmInfo.getKyoyuFlg());
                        // 警報情報の設備I/F種別
                        confirmAlarmDetailAlarmInfo.setSotiIfCd(alarmInfo.getSotiIfCd());
                        // 警報情報の警報日時識別(発生)
                        confirmAlarmDetailAlarmInfo.setGenKeihoDtSbt(alarmInfo.getGenKeihoDtSbt());
                        // 警報情報の警報日時識別(復旧)
                        confirmAlarmDetailAlarmInfo.setRestKeihoDtSbt(alarmInfo.getRestKeihoDtSbt());
                        // 警報情報の診断グループ識別
                        // 診断グループ識別（発生）が設定されている場合
                        if (alarmInfo.getGenShindanG() != null) {
                            // 警報情報の診断グループ識別（発生）を設定
                            confirmAlarmDetailAlarmInfo.setShindanG(alarmInfo.getGenShindanG());
                        }
                        // 警報情報の遠隔試験中フラグ
                        confirmAlarmDetailAlarmInfo.setEnsikenFlg(alarmInfo.getEnsikenFlg());
                        // 警報情報の多発警報マスク中フラグ
                        confirmAlarmDetailAlarmInfo.setManyMaskFlg(alarmInfo.getManyMaskFlg());
                        // 警報情報の最新多発警報マスク中フラグ
                        confirmAlarmDetailAlarmInfo.setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
                        // CWK2-0144 PT2 追加開始
                        // 警報情報の診断情報採取状態フラグ
                        confirmAlarmDetailAlarmInfo.setShindanStateFlg(alarmInfo.getShindanStateFlg());
                        // CWK2-0144 PT2 追加終了
                        // 警報情報の設定値識別CD1
                        confirmAlarmDetailAlarmInfo.setSetteisbtCd1(alarmInfo.getSetteisbtCd1());
                        // 警報情報の時間しきい値1
                        confirmAlarmDetailAlarmInfo.setTm1Value(alarmInfo.getTm1Value());
                        // 警報情報の設定値識別CD2
                        confirmAlarmDetailAlarmInfo.setSetteisbtCd2(alarmInfo.getSetteisbtCd2());
                        // 警報情報の時間しきい値2
                        confirmAlarmDetailAlarmInfo.setTm2Value(alarmInfo.getTm2Value());

                        // 確認画面表示フラグ（復旧）の場合
                        if (alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {

                            // 警報情報のRE試験中フラグ（復旧）を設定
                            confirmAlarmDetailAlarmInfo.setResikenFlg(alarmInfo.getRestResikenFlg());
                            // 警報情報の装置試験中フラグ（復旧）を設定
                            confirmAlarmDetailAlarmInfo.setSikenFlg(alarmInfo.getRestSikenFlg());
                            // 警報情報の新設中試験モードフラグ（復旧）を設定
                            confirmAlarmDetailAlarmInfo.setSinsetuFlg(alarmInfo.getRestSinsetuFlg());
                            // 警報情報の対応中フラグ（復旧）を設定
                            confirmAlarmDetailAlarmInfo.setTaiocyuFlg(alarmInfo.getRestTaiocyuFlg());
                            // 警報情報の抑止解除種別CD（復旧）を設定
                            confirmAlarmDetailAlarmInfo.setYokukaiSbtCd(alarmInfo.getRestYokukaiSbtCd());
                            //CW22-0271SI 追加開始
                            // 警報情報の自動配信対象フラグ(復旧)を設定
                            confirmAlarmDetailAlarmInfo.setJidouHaisintsFlg(alarmInfo.getRestAutoPblsTargetFlg());
                            //CW22-0271SI 追加終了
                        // 確認画面表示フラグ（発生）の場合
                        } else {

                            // 警報情報のRE試験中フラグ（発生）を設定
                            confirmAlarmDetailAlarmInfo.setResikenFlg(alarmInfo.getGenResikenFlg());
                            // 警報情報の装置試験中フラグ（発生）を設定
                            confirmAlarmDetailAlarmInfo.setSikenFlg(alarmInfo.getGenSikenFlg());
                            // 警報情報の新設中試験モードフラグ（発生）を設定
                            confirmAlarmDetailAlarmInfo.setSinsetuFlg(alarmInfo.getGenSinsetuFlg());
                            // 警報情報の対応中フラグ（発生）を設定
                            confirmAlarmDetailAlarmInfo.setTaiocyuFlg(alarmInfo.getGenTaiocyuFlg());
                            // 警報情報の抑止解除種別CD（発生）を設定
                            confirmAlarmDetailAlarmInfo.setYokukaiSbtCd(alarmInfo.getGenYokukaiSbtCd());
                            //CW22-0271SI 追加開始
                            // 警報情報の自動配信対象フラグ(発生)を設定
                            confirmAlarmDetailAlarmInfo.setJidouHaisintsFlg(alarmInfo.getGenAutoPblsTargetFlg());
                            //CW22-0271SI 追加終了
                        }
                        //CW22-0093SI 追加開始
                        // 警報情報の自動配信対象フラグ
                        //CW22-0271SI 削除開始
                        //confirmAlarmDetailAlarmInfo.setJidouHaisintsFlg(alarmInfo.getAutoPblsTargetFlg());
                        //CW22-0271SI 削除終了
                        //CW22-0093SI 追加終了
                        // 警報情報の監視装置ID
                        confirmAlarmDetailAlarmInfo.setSotiId(alarmInfo.getSotiId());
                        // 警報情報の設置フロアCD
                        confirmAlarmDetailAlarmInfo.setFloorCd(alarmInfo.getFloorCd());
                        // 警報情報の設置フロア名称
                        confirmAlarmDetailAlarmInfo.setFloorNm(alarmInfo.getFloorNm());
                        // 警報情報の機器品名CD
                        confirmAlarmDetailAlarmInfo.setKikiCd(alarmInfo.getKikiCd());
                        // 警報情報の監視装置名称（共通）
                        confirmAlarmDetailAlarmInfo.setSotNm1(alarmInfo.getSotNm1());
                        // 警報情報の監視装置名称（個別）
                        confirmAlarmDetailAlarmInfo.setSotNm2(alarmInfo.getSotNm2());
                        // 警報情報の号器
                        confirmAlarmDetailAlarmInfo.setGoki(alarmInfo.getGoki());
                        // 警報情報のユニット数
                        confirmAlarmDetailAlarmInfo.setUnitSu(alarmInfo.getUnitSu());
                        // 警報情報の監視設備資産管理会社CD
                        confirmAlarmDetailAlarmInfo.setSSisnkaiCd(alarmInfo.getSSisnkaiCd());
                        // 警報情報の監視設備資産管理会社名称
                        confirmAlarmDetailAlarmInfo.setSSisnkaiNm(alarmInfo.getSSisnkaiNm());
                        // 警報情報の資産管理事業所CD
                        confirmAlarmDetailAlarmInfo.setSisnjgshCd(alarmInfo.getSisnjgshCd());
                        // 警報情報の資産管理事業所名称
                        confirmAlarmDetailAlarmInfo.setSisnjgshNm(alarmInfo.getSisnjgshNm());
                        // 警報情報の警報発生日時
                        confirmAlarmDetailAlarmInfo.setAlarmGenDt(alarmInfo.getAlarmGenDt());
                        // v3_2-365 追加開始
                        // 警報情報の装置特異情報フラグ
                        confirmAlarmDetailAlarmInfo.setSotiTokuiFlg(alarmInfo.getSotiTokuInfoFlg());
                        // 警報情報の警報特異情報フラグ
                        confirmAlarmDetailAlarmInfo.setKeihoTokuiFlg(alarmInfo.getKeihoTokuInfoFlg());
                        // v3_2-365 追加終了
                        // 警報情報の確認画面表示フラグ(発生)
                        confirmAlarmDetailAlarmInfo.setGenConfirmDispFlg(alarmInfo.getGenConfirmDispFlg());
                        // 警報情報に紐付く発生計測値情報を格納するリストを取得
                        List genMeasValInfoList = alarmInfo.getGenMeasValInfoList();

                        if (genMeasValInfoList != null) {
                            measList = new ArrayList();

                            int size = genMeasValInfoList.size();
                            if (size > 0) {

                                // 件数分だけ発生計測値情報を取得
                                for (int k = 0; k < size; k++) {

                                    MeasValInfo genMeasValInfo = (MeasValInfo) genMeasValInfoList.get(k);

                                    // 発生計測値情報格納用クラスのインスタンス生成
                                    genAlarmMeasValInfo = new ConfirmAlarmDetailMeasValInfo();

                                    // 発生計測値情報を設定
                                    genAlarmMeasValInfo = setMeasValInfo(genMeasValInfo,
                                                                         genAlarmMeasValInfo,
                                                                         confirmAlarmDetailAlarmInfo.getSotiIfCd());

                                    // 計測値情報取得メソッドの引数を設定
                                    MeasureValueUtil.MeasureValueParameters params
                                        = this.setMeasPrameters(genAlarmMeasValInfo,
                                                confirmAlarmDetailAlarmInfo.getTm1Value(),
                                                confirmAlarmDetailAlarmInfo.getTm2Value(),
                                                confirmAlarmDetailAlarmInfo.getKeihoSibtCd());

                                    // テーブル表示用の計測内容名称の取得
                                    String[] genMeasNm = MeasureValueUtil.measureContent(params);
                                    // テーブル表示用の計測値の取得
                                    String[] genMeasVal = MeasureValueUtil.measureValue(params);

                                    // 発生計測値情報のテーブル表示用計測内容名称
                                    genAlarmMeasValInfo.setTableMeasNm(genMeasNm[0]);
                                    // 発生計測値情報のテーブル表示用計測値
                                    genAlarmMeasValInfo.setTableMeasVal(genMeasVal[0]);

                                    // 警報情報の発生計測値情報の設定
                                    measList.add(genAlarmMeasValInfo);
                                    confirmAlarmDetailAlarmInfo.setGenMeasValInfoList(measList);

                                    // １件目のみ計測値リストを設定
                                    confirmAlarmDetailAlarmInfo.getGenMeasValList().add(genAlarmMeasValInfo);

                                    if (genMeasNm[1] != null) {
                                        // 計測値情報が2件存在する場合

                                        // 発生計測値情報格納用クラスのインスタンス生成
                                        genAlarmMeasValInfo = new ConfirmAlarmDetailMeasValInfo();

                                        // 発生計測値情報を設定
                                        genAlarmMeasValInfo
                                            = setMeasValInfo(genMeasValInfo,
                                                             genAlarmMeasValInfo,
                                                             confirmAlarmDetailAlarmInfo.getSotiIfCd());

                                        // 発生計測値情報のテーブル表示用計測内容名称を設定
                                        genAlarmMeasValInfo.setTableMeasNm(genMeasNm[1]);
                                        // 発生計測値情報のテーブル表示用計測値を設定
                                        genAlarmMeasValInfo.setTableMeasVal(genMeasVal[1]);

                                        // 警報情報の発生計測値情報の設定
                                        measList.add(genAlarmMeasValInfo);
                                        confirmAlarmDetailAlarmInfo.setGenMeasValInfoList(measList);
                                    }
                                }

                            } else {

                                // 確認画面表示フラグが "発生" または "発生復旧" の場合
                                if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                                        || alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {

                                    MeasureValueUtil.MeasureValueParameters params = createMeasureValueParameters(
                                            alarmInfo.getKeihoSibtCd(),
                                            alarmInfo.getSotiIfCd(),
                                            alarmInfo.getSetteisbtCd1(),
                                            alarmInfo.getTm1Value(),
                                            alarmInfo.getSetteisbtCd2(),
                                            alarmInfo.getTm2Value());

                                    // テーブル表示用の計測内容名称の取得
                                    String[] genMeasNm = MeasureValueUtil.measureContent(params);
                                    // テーブル表示用の計測値の取得
                                    String[] genMeasVal = MeasureValueUtil.measureValue(params);

                                    for (int k = 0; k < genMeasNm.length; k++) {
                                        if (genMeasNm[k] == null || genMeasVal[k] == null) {
                                            continue;
                                        }
                                        // 発生計測値情報格納用クラスのインスタンス生成
                                        genAlarmMeasValInfo = new ConfirmAlarmDetailMeasValInfo();
                                        // 発生計測値情報のテーブル表示用計測内容名称
                                        genAlarmMeasValInfo.setTableMeasNm(genMeasNm[k]);
                                        // 発生計測値情報のテーブル表示用計測値
                                        genAlarmMeasValInfo.setTableMeasVal(genMeasVal[k]);

                                        // 警報情報の発生計測値情報の設定
                                        measList.add(genAlarmMeasValInfo);
                                        confirmAlarmDetailAlarmInfo.setGenMeasValInfoList(measList);
                                    }
                                }
                            }
                        }

                        // 計測値情報（復旧）を表示する場合
                        if (alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {

                            // 診断グループ識別（復旧）が設定されている場合
                            if (alarmInfo.getRestShindanG() != null) {

                                // 警報情報の診断グループ識別（復旧）を設定
                                confirmAlarmDetailAlarmInfo.setShindanG(alarmInfo.getRestShindanG());
                            }
                            // 警報情報の警報復旧日時
                            confirmAlarmDetailAlarmInfo.setAlarmRestDt(alarmInfo.getAlarmRestDt());
                            // 警報情報の確認画面表示フラグ(復旧)
                            confirmAlarmDetailAlarmInfo.setRestConfirmDispFlg(alarmInfo.getRestConfirmDispFlg());
                            // 警報情報に紐付く復旧計測値情報を格納するリストを取得
                            List restMeasValInfoList = alarmInfo.getRestMeasValInfoList();

                            if (restMeasValInfoList != null) {
                                measList = new ArrayList();

                                int size = restMeasValInfoList.size();
                                if (size > 0) {

                                    // 件数分だけ復旧計測値情報を取得
                                    for (int k = 0; k < size; k++) {

                                        MeasValInfo restMeasValInfo = (MeasValInfo) restMeasValInfoList.get(k);

                                        // 復旧計測値情報格納用クラスのインスタンス生成
                                        restAlarmMeasValInfo = new ConfirmAlarmDetailMeasValInfo();

                                        // 復旧計測値情報を設定
                                        restAlarmMeasValInfo = setMeasValInfo(restMeasValInfo,
                                                restAlarmMeasValInfo,
                                                confirmAlarmDetailAlarmInfo.getSotiIfCd());

                                        // 計測値情報取得メソッドの引数を設定
                                        MeasureValueUtil.MeasureValueParameters params
                                            = this.setMeasPrameters(restAlarmMeasValInfo,
                                                    confirmAlarmDetailAlarmInfo.getTm1Value(),
                                                    confirmAlarmDetailAlarmInfo.getTm2Value(),
                                                    confirmAlarmDetailAlarmInfo.getKeihoSibtCd());

                                        // テーブル表示用の計測内容名称の取得
                                        String[] restMeasNm = MeasureValueUtil.measureContent(params);
                                        // テーブル表示用の計測値の取得
                                        String[] restMeasVal = MeasureValueUtil.measureValue(params);

                                        // 発生計測値情報のテーブル表示用計測内容名称
                                        restAlarmMeasValInfo.setTableMeasNm(restMeasNm[0]);
                                        // 発生計測値情報のテーブル表示用計測値
                                        restAlarmMeasValInfo.setTableMeasVal(restMeasVal[0]);

                                        // 警報情報の復旧計測値情報の設定
                                        measList.add(restAlarmMeasValInfo);
                                        confirmAlarmDetailAlarmInfo.setRestMeasValInfoList(measList);

                                        // １件目のみ計測値リストを設定
                                        confirmAlarmDetailAlarmInfo.getRestMeasValList().add(restAlarmMeasValInfo);

                                        if (restMeasNm[1] != null) {
                                            // 計測値情報が2件存在する場合

                                            // 復旧計測値情報格納用クラスのインスタンス生成
                                            restAlarmMeasValInfo = new ConfirmAlarmDetailMeasValInfo();

                                            // 復旧計測値情報を設定
                                            restAlarmMeasValInfo
                                                = setMeasValInfo(restMeasValInfo,
                                                                 restAlarmMeasValInfo,
                                                                 confirmAlarmDetailAlarmInfo.getSotiIfCd());

                                            // 復旧計測値情報のテーブル表示用計測内容名称
                                            restAlarmMeasValInfo.setTableMeasNm(restMeasNm[1]);
                                            // 復旧計測値情報のテーブル表示用計測値
                                            restAlarmMeasValInfo.setTableMeasVal(restMeasVal[1]);

                                            // 警報情報の復旧計測値情報の設定
                                            measList.add(restAlarmMeasValInfo);
                                            confirmAlarmDetailAlarmInfo.setRestMeasValInfoList(measList);
                                        }
                                    }

                                } else {

                                    // 確認画面表示フラグが "復旧" または "発生復旧" の場合
                                    if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.RESTORATION
                                            || alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {

                                        MeasureValueUtil.MeasureValueParameters params = createMeasureValueParameters(
                                                alarmInfo.getKeihoSibtCd(),
                                                alarmInfo.getSotiIfCd(),
                                                alarmInfo.getSetteisbtCd1(),
                                                alarmInfo.getTm1Value(),
                                                alarmInfo.getSetteisbtCd2(),
                                                alarmInfo.getTm2Value());

                                        // テーブル表示用の計測内容名称の取得
                                        String[] restMeasNm = MeasureValueUtil.measureContent(params);
                                        // テーブル表示用の計測値の取得
                                        String[] restMeasVal = MeasureValueUtil.measureValue(params);

                                        for (int k = 0; k < restMeasNm.length; k++) {
                                            if (restMeasNm[k] == null || restMeasVal[k] == null) {
                                                continue;
                                            }
                                            // 発生計測値情報格納用クラスのインスタンス生成
                                            restAlarmMeasValInfo = new ConfirmAlarmDetailMeasValInfo();
                                            // 発生計測値情報のテーブル表示用計測内容名称
                                            restAlarmMeasValInfo.setTableMeasNm(restMeasNm[k]);
                                            // 発生計測値情報のテーブル表示用計測値
                                            restAlarmMeasValInfo.setTableMeasVal(restMeasVal[k]);

                                            // 警報情報の発生計測値情報の設定
                                            measList.add(restAlarmMeasValInfo);
                                            confirmAlarmDetailAlarmInfo.setRestMeasValInfoList(measList);
                                        }
                                    }
                                }
                            }
                        }
                        // 警報確認詳細で使用する警報情報をビル情報に追加
                        confirmAlarmDetailBillInfo.getAlarmInfoList().add(confirmAlarmDetailAlarmInfo);
                    }
                }
            }
            // 警報確認詳細機能で使用する情報を追加
            bufferAlarmInfoList.add(confirmAlarmDetailBillInfo);
        }

        if (MHH.isDebug()) {
            MHH.debug("bufferAlarmInfoList：" + bufferAlarmInfoList);
        }

        return bufferAlarmInfoList;
    }

    /**
     * <p>[概 要] 警報確認詳細機能で使用する警報情報抽出条件です。</p>
     * <p>[詳 細] 初期表示または非同期電文受信の際に使用されます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 久保 崇
     */
    private static final class ConfirmAlarmDetailTargetFinder implements IAlarmInfoFinder {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: ConfirmAlarmDetailEventCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private ConfirmAlarmDetailTargetFinder() {
        }

        /**
         * <p>[概 要] 指定された警報情報が抽出条件に一致するかどうかを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param alarmInfo 警報情報
         * @return 抽出条件に一致する場合は true、そうでなければ false
         */
        public boolean isTargetAlarmInfo(AlarmInfo alarmInfo) {

            return alarmInfo.isDispConfirmAlarm();
        }
    }
}

/*
 * $Log: ConfirmAlarmDetailEventCacheReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
