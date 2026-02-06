package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailAlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailMeasValInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail.BilSttnDetailAlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail.BilSttnDetailBillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail.BilSttnDetailMeasValInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.AbstractGenSttnListAlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListMeasValInfo;
// CWK2-0137 PT2 追加行
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] XML作成メソッドの引数を表現したクラスです。</p>
 * <p>[詳 細] XML作成メソッドを呼び出す場合は、このクラスのインスタンスを生成し渡します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/07 CWK2-0137 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/06/07 原口 雅則 CWK2-0137 PT2 対応
 */
public final class XMLCreatorParameters {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: XMLCreatorParameters.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 県域支店です。
     */
    private String eigyoNm;

    /**
     * サービスセンタです。
     */
    private String scNm;

    /**
     * ビルランク記号です。
     */
    private String blRank;

    /**
     * ビル名称です。
     */
    private String billNm;

    /**
     * ビル資産管理会社名称です。
     */
    private String sisnkaiNm;

    /**
     * エンジン有無フラグです。
     */
    private int engFlag = NullValueConstants.INT_NULL;

    /**
     * 特定作業中フラグです。
     */
    private int tokuteiOnFlg = NullValueConstants.INT_NULL;

    /**
     * 最新Ｍ系異常中フラグです。
     */
    private int newestMTroublecFlg = NullValueConstants.INT_NULL;

    /**
     * 最新ＲＥ試験中フラグです。
     */
    private int newestResikenFlg = NullValueConstants.INT_NULL;

    /**
     * 最新設置フロア名称です。
     */
    private String newestFloorNm;

    /**
     * 最新装置試験中フラグです。
     */
    private int newestSikenFlg = NullValueConstants.INT_NULL;

    /**
     * 最新遠隔試験中フラグです。
     */
    private int newestEnsikenFlg = NullValueConstants.INT_NULL;

    /**
     * 最新新設中試験モードフラグです。
     */
    private int newestSinsetuFlg = NullValueConstants.INT_NULL;

    /**
     * 最新停電マスク中フラグです。
     */
    private int newestTidenmskcFlg = NullValueConstants.INT_NULL;

    /**
     * 最新警報マスク中フラグです。
     */
    private int newestKeihoMskcFlg = NullValueConstants.INT_NULL;

    /**
     * 最新監視装置名称（共通）です。
     */
    private String newestSotNm1;

    /**
     * 最新監視装置名称（個別）です。
     */
    private String newestSotNm2;

    /**
     * 最新号器です。
     */
    private int newestGoki = NullValueConstants.INT_NULL;

    /**
     * 最新ユニット数です。
     */
    private int newestUnitSu = NullValueConstants.INT_NULL;

    /**
     * 監視設備資産管理会社名称です。
     */
    private String sSisnkaiNm;

    /**
     * 資産管理事業所名称です。
     */
    private String newestSisnjgshNm;

    /**
     * 最新警報種別名称です。
     */
    private String newestKeihousbtNm;

    /**
     * 共有フラグです。
     */
    private int kyoyuFlg = NullValueConstants.INT_NULL;

    /**
     * 発生・復旧識別です。
     */
    private int genRestDisting = NullValueConstants.INT_NULL;

    /**
     * 最新警報内容名称です。
     */
    private String newestKeihouNm;

    /**
     * 警報発生日時です。
     */
    private Date alarmGenDt;

    /**
     * 警報日時識別(発生)です。
     */
    private int genKeihoDtSbt = NullValueConstants.INT_NULL;

    /**
     * 警報復旧日時です。
     */
    private Date alarmRestDt;

    /**
     * 警報日時識別(復旧)です。
     */
    private int restKeihoDtSbt = NullValueConstants.INT_NULL;

    /**
     * 警報識別ＣＤです。
     */
    private int keihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 装置Ｉ／Ｆ種別です。
     */
    private int sotiIfCd = NullValueConstants.INT_NULL;

    /**
     * 計測値情報です。
     */
    private List measValList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public XMLCreatorParameters() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 発生状況一覧機能用です。</p>
     * @param alarmInfo 発生状況一覧機能で使用する警報情報
     */
    public XMLCreatorParameters(AbstractGenSttnListAlarmInfo alarmInfo) {

        // 警報情報をパラメータに設定する。
        eigyoNm = alarmInfo.getEigyoNm();
        scNm = alarmInfo.getScNm();
        blRank = alarmInfo.getBillRk();
        billNm = alarmInfo.getBillNm();
        sisnkaiNm = alarmInfo.getKSisnkaiNm();
        tokuteiOnFlg = alarmInfo.getTokuteiOnFlg();
        newestMTroublecFlg = alarmInfo.getNewestMTroublecFlg();
        newestResikenFlg = alarmInfo.getNewestResikenFlg();
        newestFloorNm = alarmInfo.getNewestFloorNm();
        newestSikenFlg = alarmInfo.getNewestSikenFlg();
        newestEnsikenFlg = alarmInfo.getNewestEnsikenFlg();
        newestSinsetuFlg = alarmInfo.getNewestSinsetuFlg();
        newestTidenmskcFlg = alarmInfo.getNewestTidenmskcFlg();
        newestKeihoMskcFlg = alarmInfo.getNewestKeihoMskcFlg();
        newestSotNm1 = alarmInfo.getNewestSotNm1();
        newestSotNm2 = alarmInfo.getNewestSotNm2();
        newestGoki = alarmInfo.getNewestGoki();
        newestUnitSu = alarmInfo.getNewestUnitSu();
        sSisnkaiNm = alarmInfo.getNewestSSisnkaiNm();
        newestSisnjgshNm = alarmInfo.getNewestSisnjgshNm();
        newestKeihousbtNm = alarmInfo.getNewestKeihousbtNm();
        kyoyuFlg = alarmInfo.getKyoyuFlg();
        genRestDisting = alarmInfo.getGenRestDisting();
        newestKeihouNm = alarmInfo.getNewestKeihouNm();
        alarmGenDt = alarmInfo.getAlarmGenDt();
        genKeihoDtSbt = alarmInfo.getGenKeihoDtSbt();

        keihoSibtCd = alarmInfo.getKeihoSibtCd();
        sotiIfCd = alarmInfo.getSotiIfCd();

        int size = alarmInfo.getGenMeasValInfoList().size();
        if (size > 0) {

            for (int i = 0; i < size; i++) {

                MeasureValueUtil.MeasureValueParameters params =
                    new MeasureValueUtil.MeasureValueParameters();
                GenSttnListMeasValInfo measValInfo =
                    (GenSttnListMeasValInfo) alarmInfo.getGenMeasValInfoList().get(i);

                // 計測内容名称設定
                params.setKeisokuNm(measValInfo.getNewestKeisokuNm());
                // 計測値設定
                params.setMeasValue(measValInfo.getKeisoku());
                // 極性設定
                params.setPoleMark(measValInfo.getKyokusei());
                // 計測単位名称設定
                params.setUnit(measValInfo.getNewestKeisokutaniNm());
                // しきい値設定値設定
                params.setSikiValue(measValInfo.getSikiValue());
                // 計測端子種別CD
                params.setKeisokutansisbtCd(measValInfo.getKeisokutansisbtCd());
                // 計測値エラーコード
                params.setMeasValueErrorCd(measValInfo.getKeisokuErrCd());
                // 設定値識別名称
                params.setSetteisbtNm(measValInfo.getNewestSetteisbtNm());
                // 警報識別CD
                params.setKeihoSibtCd(alarmInfo.getKeihoSibtCd());
                // 設備I/F種別
                params.setEquipIFKind(alarmInfo.getSotiIfCd());
                // 設定値識別CD1
                params.setSetteisbtCd1(alarmInfo.getNewestSetteisbtCd1());
                // 時間しきい値1設定値
                params.setTm1Value(alarmInfo.getNewestTm1Value());
                // 設定値識別CD2
                params.setSetteisbtCd2(alarmInfo.getNewestSetteisbtCd2());
                // 時間しきい値2設定値
                params.setTm2Value(alarmInfo.getNewestTm2Value());

                measValList.add(params);
            }

        } else {

            MeasureValueUtil.MeasureValueParameters params =
                new MeasureValueUtil.MeasureValueParameters();

            // 計測単位名称設定
            params.setUnit("H");
            // 計測端子種別CD
            params.setKeisokutansisbtCd(KeisokuTansiSbtCdConstants.TIME);
            // 計測値エラーコード
            params.setMeasValueErrorCd(KeisokuErrCdConstants.NORMAL);
            // 警報識別CD
            params.setKeihoSibtCd(alarmInfo.getKeihoSibtCd());
            // 設備I/F種別
            params.setEquipIFKind(alarmInfo.getSotiIfCd());
            // 設定値識別CD1
            params.setSetteisbtCd1(alarmInfo.getNewestSetteisbtCd1());
            // 時間しきい値1設定値
            params.setTm1Value(alarmInfo.getNewestTm1Value());
            // 設定値識別CD2
            params.setSetteisbtCd2(alarmInfo.getNewestSetteisbtCd2());
            // 時間しきい値2設定値
            params.setTm2Value(alarmInfo.getNewestTm2Value());

            measValList.add(params);
        }
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ビル状況詳細機能用です。</p>
     * @param bilInfo ビル状況詳細機能で使用するビル情報
     * @param alarmInfo ビル状況詳細機能で使用する警報情報
     */
    public XMLCreatorParameters(BilSttnDetailBillInfo bilInfo,
            BilSttnDetailAlarmInfo alarmInfo) {

        // 警報情報をパラメータに設定する。
        eigyoNm = bilInfo.getEigyoNm();
        scNm = bilInfo.getScNm();
        blRank = bilInfo.getBillRkMark();
        billNm = bilInfo.getBillNm();
        sisnkaiNm = bilInfo.getKSisnkaiNm();
        // エンジン有無
        engFlag = bilInfo.getEngFlag();
        tokuteiOnFlg = bilInfo.getTokuteiOnFlg();
        newestMTroublecFlg = alarmInfo.getNewestMTroublecFlg();
        newestResikenFlg = alarmInfo.getNewestResikenFlg();
        newestFloorNm = alarmInfo.getNewestFloorNm();
        newestSikenFlg = alarmInfo.getNewestSikenFlg();
        newestEnsikenFlg = alarmInfo.getNewestEnsikenFlg();
        newestSinsetuFlg = alarmInfo.getNewestSinsetuFlg();
        newestTidenmskcFlg = alarmInfo.getNewestTidenmskcFlg();
        newestKeihoMskcFlg = alarmInfo.getNewestKeihoMskcFlg();
        newestSotNm1 = alarmInfo.getNewestSotNm1();
        newestSotNm2 = alarmInfo.getNewestSotNm2();
        newestGoki = alarmInfo.getNewestGoki();
        newestUnitSu = alarmInfo.getNewestUnitSu();
        sSisnkaiNm = alarmInfo.getNewestSSisnkaiNm();
        newestSisnjgshNm = alarmInfo.getNewestSisnjgshNm();
        newestKeihousbtNm = alarmInfo.getTableNewestKeihousbtNm();
        kyoyuFlg = alarmInfo.getKyoyuFlg();
        genRestDisting = alarmInfo.getGenRestDisting();
        newestKeihouNm = alarmInfo.getKeihouNm();
        alarmGenDt = alarmInfo.getAlarmGenDt();
        genKeihoDtSbt = alarmInfo.getGenKeihoDtSbt();

        keihoSibtCd = alarmInfo.getKeihoSibtCd();
        sotiIfCd = alarmInfo.getSotiIfCd();

        int size = alarmInfo.getGenMeasValInfoList().size();
        if (size > 0) {
            for (int i = 0; i < size; i++) {

                MeasureValueUtil.MeasureValueParameters params =
                    new MeasureValueUtil.MeasureValueParameters();
                BilSttnDetailMeasValInfo measValInfo =
                    (BilSttnDetailMeasValInfo) alarmInfo.getGenMeasValInfoList().get(i);

                // 計測内容名称設定
                params.setKeisokuNm(measValInfo.getNewestKeisokuNm());
                // 計測値設定
                params.setMeasValue(measValInfo.getKeisoku());
                // 極性設定
                params.setPoleMark(measValInfo.getKyokusei());
                // 計測単位名称設定
                params.setUnit(measValInfo.getNewestKeisokutaniNm());
                // しきい値設定値設定
                params.setSikiValue(measValInfo.getSikiValue());
                // 計測端子種別CD
                params.setKeisokutansisbtCd(measValInfo.getKeisokutansisbtCd());
                // 計測値エラーコード
                params.setMeasValueErrorCd(measValInfo.getKeisokuErrCd());
                // 設定値識別名称
                params.setSetteisbtNm(measValInfo.getNewestSetteisbtNm());
                // 警報識別CD
                params.setKeihoSibtCd(alarmInfo.getKeihoSibtCd());
                // 設備I/F種別
                params.setEquipIFKind(alarmInfo.getSotiIfCd());
                // 設定値識別CD1
                params.setSetteisbtCd1(alarmInfo.getNewestSetteisbtCd1());
                // 時間しきい値1設定値
                params.setTm1Value(alarmInfo.getNewestTm1Value());
                // 設定値識別CD2
                params.setSetteisbtCd2(alarmInfo.getNewestSetteisbtCd2());
                // 時間しきい値2設定値
                params.setTm2Value(alarmInfo.getNewestTm2Value());

                measValList.add(params);
            }

        } else {

            MeasureValueUtil.MeasureValueParameters params =
                new MeasureValueUtil.MeasureValueParameters();

            // 計測単位名称設定
            params.setUnit("H");
            // 計測端子種別CD
            params.setKeisokutansisbtCd(KeisokuTansiSbtCdConstants.TIME);
            // 計測値エラーコード
            params.setMeasValueErrorCd(KeisokuErrCdConstants.NORMAL);
            // 警報識別CD
            params.setKeihoSibtCd(alarmInfo.getKeihoSibtCd());
            // 設備I/F種別
            params.setEquipIFKind(alarmInfo.getSotiIfCd());
            // 設定値識別CD1
            params.setSetteisbtCd1(alarmInfo.getNewestSetteisbtCd1());
            // 時間しきい値1設定値
            params.setTm1Value(alarmInfo.getNewestTm1Value());
            // 設定値識別CD2
            params.setSetteisbtCd2(alarmInfo.getNewestSetteisbtCd2());
            // 時間しきい値2設定値
            params.setTm2Value(alarmInfo.getNewestTm2Value());

            measValList.add(params);
        }
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 警報確認詳細機能用です。</p>
     * @param confirmAlarmDetailCL 警報確認詳細機能で使用するビル情報
     * @param alarmInfo 警報確認詳細機能で使用する警報情報
     */
    public XMLCreatorParameters(ConfirmAlarmDetailCL confirmAlarmDetailCL,
            ConfirmAlarmDetailAlarmInfo alarmInfo) {

        // 県域支店名
        eigyoNm = confirmAlarmDetailCL.getEigyoNm();
        // サービスセンタ名
        scNm = confirmAlarmDetailCL.getScNm();
        // ビルランク名称
        blRank = confirmAlarmDetailCL.getBillRankNm();
        // ビル名称
        billNm = confirmAlarmDetailCL.getBillNm();
        // 資産管理会社名称
        sisnkaiNm = confirmAlarmDetailCL.getKSisnkaiNm();
        // エンジン有無フラグ
        engFlag = confirmAlarmDetailCL.getEngStat();
        // 特定作業中フラグ
        tokuteiOnFlg = confirmAlarmDetailCL.getTokuteiOnFlg();
        // RE試験中フラグ
        newestResikenFlg = alarmInfo.getResikenFlg();
        // フロア名称
        newestFloorNm = alarmInfo.getFloorNm();
        // 監視装置名称(共有)
        newestSotNm1 = alarmInfo.getSotNm1();
        // 監視装置名称(個別)
        newestSotNm2 = alarmInfo.getSotNm2();
        // 号器
        newestGoki = alarmInfo.getGoki();
        // ユニット数
        newestUnitSu = alarmInfo.getUnitSu();
        // 監視設備資産管理会社名称
        sSisnkaiNm = alarmInfo.getSSisnkaiNm();
        // 資産管理事業所名称
        newestSisnjgshNm = alarmInfo.getSisnjgshNm();
        // 装置試験中フラグ
        newestSikenFlg = alarmInfo.getSikenFlg();
        // 新設中試験モードフラグ
        newestSinsetuFlg = alarmInfo.getSinsetuFlg();
        // 警報種別名称
        newestKeihousbtNm = alarmInfo.getKeihousbtNm();
        // 共有フラグ
        kyoyuFlg = alarmInfo.getKyoyuFlg();
        // 発生・復旧識別
        genRestDisting = alarmInfo.getGenRestDisting();
        // 警報内容名称
        newestKeihouNm = alarmInfo.getKeihouNm();
        // 警報発生日時
        alarmGenDt = alarmInfo.getAlarmGenDt();
        // 警報復旧日時
        alarmRestDt = alarmInfo.getAlarmRestDt();

        if (alarmInfo.getGenMeasValList() != null) {
            int size = alarmInfo.getGenMeasValList().size();
            // CWK2-0137 PT2 修正開始
            //if (size > 0) {
            if (size > 0 || alarmInfo.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD) {
            // CWK2-0137 PT2 修正終了
                for (int i = 0; i < size; i++) {

                    MeasureValueUtil.MeasureValueParameters params =
                        new MeasureValueUtil.MeasureValueParameters();

                    ConfirmAlarmDetailMeasValInfo measValInfo =
                        (ConfirmAlarmDetailMeasValInfo) alarmInfo.getGenMeasValList().get(i);

                    // 計測内容名称設定
                    params.setKeisokuNm(measValInfo.getKeisokuNm());
                    // 計測値設定
                    params.setMeasValue(measValInfo.getKeisoku());
                    // 極性設定
                    params.setPoleMark(measValInfo.getKyokusei());
                    // 計測単位名称設定
                    params.setUnit(measValInfo.getKeisokutaniNm());
                    // しきい値設定値設定
                    params.setSikiValue(measValInfo.getSikiValue());
                    // 計測端子種別CD
                    params.setKeisokutansisbtCd(measValInfo.getKeisokutansisbtCd());
                    // 計測値エラーコード
                    params.setMeasValueErrorCd(measValInfo.getKeisokuErrCd());
                    // 設定値識別名称
                    params.setSetteisbtNm(measValInfo.getSetteisbtNm());
                    // 警報識別CD
                    params.setKeihoSibtCd(alarmInfo.getKeihoSibtCd());
                    // 設備I/F種別
                    params.setEquipIFKind(measValInfo.getSotiIfCd());
                    // 設定値識別CD1
                    params.setSetteisbtCd1(alarmInfo.getSetteisbtCd1());
                    // 時間しきい値1設定値
                    params.setTm1Value(alarmInfo.getTm1Value());
                    // 設定値識別CD2
                    params.setSetteisbtCd2(alarmInfo.getSetteisbtCd2());
                    // 時間しきい値2設定値
                    params.setTm2Value(alarmInfo.getTm2Value());

                    measValList.add(params);
                }

            } else {

                if (genRestDisting == GenRestDistingConstants.GENERATING
                        || genRestDisting == GenRestDistingConstants.GEN_AND_REST) {

                    MeasureValueUtil.MeasureValueParameters params =
                        new MeasureValueUtil.MeasureValueParameters();

                    // 計測単位名称設定
                    params.setUnit("H");
                    // 計測端子種別CD
                    params.setKeisokutansisbtCd(KeisokuTansiSbtCdConstants.TIME);
                    // 計測値エラーコード
                    params.setMeasValueErrorCd(KeisokuErrCdConstants.NORMAL);
                    // 警報識別CD
                    params.setKeihoSibtCd(alarmInfo.getKeihoSibtCd());
                    // 設備I/F種別
                    params.setEquipIFKind(alarmInfo.getSotiIfCd());
                    // 設定値識別CD1
                    params.setSetteisbtCd1(alarmInfo.getSetteisbtCd1());
                    // 時間しきい値1設定値
                    params.setTm1Value(alarmInfo.getTm1Value());
                    // 設定値識別CD2
                    params.setSetteisbtCd2(alarmInfo.getSetteisbtCd2());
                    // 時間しきい値2設定値
                    params.setTm2Value(alarmInfo.getTm2Value());

                    measValList.add(params);
                }
            }
        }

        if (alarmInfo.getRestMeasValList() != null) {
            int size = alarmInfo.getRestMeasValList().size();
            // CWK2-0137 PT2 修正開始
            //if (size > 0) {
            if (size > 0 || alarmInfo.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD) {
            // CWK2-0137 PT2 修正終了
                for (int i = 0; i < size; i++) {

                    MeasureValueUtil.MeasureValueParameters params =
                        new MeasureValueUtil.MeasureValueParameters();

                    ConfirmAlarmDetailMeasValInfo measValInfo =
                        (ConfirmAlarmDetailMeasValInfo) alarmInfo.getRestMeasValList().get(i);

                    // 計測内容名称設定
                    params.setKeisokuNm(measValInfo.getKeisokuNm());
                    // 計測値設定
                    params.setMeasValue(measValInfo.getKeisoku());
                    // 極性設定
                    params.setPoleMark(measValInfo.getKyokusei());
                    // 計測単位名称設定
                    params.setUnit(measValInfo.getKeisokutaniNm());
                    // しきい値設定値設定
                    params.setSikiValue(measValInfo.getSikiValue());
                    // 計測端子種別CD
                    params.setKeisokutansisbtCd(measValInfo.getKeisokutansisbtCd());
                    // 計測値エラーコード
                    params.setMeasValueErrorCd(measValInfo.getKeisokuErrCd());
                    // 設定値識別名称
                    params.setSetteisbtNm(measValInfo.getSetteisbtNm());
                    // 警報識別CD
                    params.setKeihoSibtCd(alarmInfo.getKeihoSibtCd());
                    // 設備I/F種別
                    params.setEquipIFKind(measValInfo.getSotiIfCd());
                    // 設定値識別CD1
                    params.setSetteisbtCd1(alarmInfo.getSetteisbtCd1());
                    // 時間しきい値1設定値
                    params.setTm1Value(alarmInfo.getTm1Value());
                    // 設定値識別CD2
                    params.setSetteisbtCd2(alarmInfo.getSetteisbtCd2());
                    // 時間しきい値2設定値
                    params.setTm2Value(alarmInfo.getTm2Value());

                    measValList.add(params);
                }

            } else {

                if (genRestDisting == GenRestDistingConstants.RESTORATION
                        || genRestDisting == GenRestDistingConstants.GEN_AND_REST) {

                    MeasureValueUtil.MeasureValueParameters params =
                        new MeasureValueUtil.MeasureValueParameters();

                    // 計測単位名称設定
                    params.setUnit("H");
                    // 計測端子種別CD
                    params.setKeisokutansisbtCd(KeisokuTansiSbtCdConstants.TIME);
                    // 計測値エラーコード
                    params.setMeasValueErrorCd(KeisokuErrCdConstants.NORMAL);
                    // 警報識別CD
                    params.setKeihoSibtCd(alarmInfo.getKeihoSibtCd());
                    // 設備I/F種別
                    params.setEquipIFKind(alarmInfo.getSotiIfCd());
                    // 設定値識別CD1
                    params.setSetteisbtCd1(alarmInfo.getSetteisbtCd1());
                    // 時間しきい値1設定値
                    params.setTm1Value(alarmInfo.getTm1Value());
                    // 設定値識別CD2
                    params.setSetteisbtCd2(alarmInfo.getSetteisbtCd2());
                    // 時間しきい値2設定値
                    params.setTm2Value(alarmInfo.getTm2Value());

                    measValList.add(params);
                }
            }
        }
    }

    /**
     * <p>[概 要] 警報発生日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日時
     */
    public Date getAlarmGenDt() {
        return alarmGenDt;
    }

    /**
     * <p>[概 要] 警報発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmGenDt 警報発生日時
     */
    public void setAlarmGenDt(Date newAlarmGenDt) {
        alarmGenDt = newAlarmGenDt;
    }

    /**
     * <p>[概 要] 警報復旧日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報復旧日時
     */
    public Date getAlarmRestDt() {
        return alarmRestDt;
    }

    /**
     * <p>[概 要] 警報復旧日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmRestDt 警報復旧日時
     */
    public void setAlarmRestDt(Date newAlarmRestDt) {
        alarmRestDt = newAlarmRestDt;
    }

    /**
     * <p>[概 要] ビル名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNm() {
        return billNm;
    }

    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {
        billNm = newBillNm;
    }

    /**
     * <p>[概 要] ビルランクを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク
     */
    public String getBlRank() {
        return blRank;
    }

    /**
     * <p>[概 要] ビルランクを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlRank ビルランク
     */
    public void setBlRank(String newBlRank) {
        blRank = newBlRank;
    }

    /**
     * <p>[概 要] 県域支店を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店
     */
    public String getEigyoNm() {
        return eigyoNm;
    }

    /**
     * <p>[概 要] 県域支店を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNm 県域支店
     */
    public void setEigyoNm(String newEigyoNm) {
        eigyoNm = newEigyoNm;
    }

    /**
     * <p>[概 要] エンジン有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン有無フラグ
     */
    public int getEngFlag() {
        return engFlag;
    }

    /**
     * <p>[概 要] エンジン有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngFlag エンジン有無フラグ
     */
    public void setEngFlag(int newEngFlag) {
        engFlag = newEngFlag;
    }

    /**
     * <p>[概 要] 警報日時識別（発生）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報日時識別（発生）
     */
    public int getGenKeihoDtSbt() {
        return genKeihoDtSbt;
    }

    /**
     * <p>[概 要] 警報日時識別（発生）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenKeihoDtSbt 警報日時識別（発生）
     */
    public void setGenKeihoDtSbt(int newGenKeihoDtSbt) {
        genKeihoDtSbt = newGenKeihoDtSbt;
    }

    /**
     * <p>[概 要] 発生・復旧識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生・復旧識別
     */
    public int getGenRestDisting() {
        return genRestDisting;
    }

    /**
     * <p>[概 要] 発生・復旧識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenRestDisting 発生・復旧識別
     */
    public void setGenRestDisting(int newGenRestDisting) {
        genRestDisting = newGenRestDisting;
    }

    /**
     * <p>[概 要] 共有フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有フラグ
     */
    public int getKyoyuFlg() {
        return kyoyuFlg;
    }

    /**
     * <p>[概 要] 共有フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyoyuFlg 共有フラグ
     */
    public void setKyoyuFlg(int newKyoyuFlg) {
        kyoyuFlg = newKyoyuFlg;
    }

    /**
     * <p>[概 要] 計測値情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値情報
     */
    public List getMeasValList() {
        return measValList;
    }

    /**
     * <p>[概 要] 計測値情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMeasValList 計測値情報
     */
    public void setMeasValList(List newMeasValList) {
        measValList = newMeasValList;
    }

    /**
     * <p>[概 要] 最新設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新設置フロア名称
     */
    public String getNewestFloorNm() {
        return newestFloorNm;
    }

    /**
     * <p>[概 要] 最新設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestFloorNm 最新設置フロア名称
     */
    public void setNewestFloorNm(String newNewestFloorNm) {
        newestFloorNm = newNewestFloorNm;
    }

    /**
     * <p>[概 要] 最新号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新号器
     */
    public int getNewestGoki() {
        return newestGoki;
    }

    /**
     * <p>[概 要] 最新号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestGoki 最新号器
     */
    public void setNewestGoki(int newNewestGoki) {
        newestGoki = newNewestGoki;
    }

    /**
     * <p>[概 要] 最新警報マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新警報マスク中フラグ
     */
    public int getNewestKeihoMskcFlg() {
        return newestKeihoMskcFlg;
    }

    /**
     * <p>[概 要] 最新警報マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestKeihoMskcFlg 最新警報マスク中フラグ
     */
    public void setNewestKeihoMskcFlg(int newNewestKeihoMskcFlg) {
        newestKeihoMskcFlg = newNewestKeihoMskcFlg;
    }

    /**
     * <p>[概 要] 最新警報内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新警報内容名称
     */
    public String getNewestKeihouNm() {
        return newestKeihouNm;
    }

    /**
     * <p>[概 要] 最新警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestKeihouNm 最新警報内容名称
     */
    public void setNewestKeihouNm(String newNewestKeihouNm) {
        newestKeihouNm = newNewestKeihouNm;
    }

    /**
     * <p>[概 要] 最新警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新警報種別名称
     */
    public String getNewestKeihousbtNm() {
        return newestKeihousbtNm;
    }

    /**
     * <p>[概 要] 最新警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestKeihousbtNm 最新警報種別名称
     */
    public void setNewestKeihousbtNm(String newNewestKeihousbtNm) {
        newestKeihousbtNm = newNewestKeihousbtNm;
    }

    /**
     * <p>[概 要] 最新Ｍ系異常中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新Ｍ系異常中フラグ
     */
    public int getNewestMTroublecFlg() {
        return newestMTroublecFlg;
    }

    /**
     * <p>[概 要] 最新Ｍ系異常中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestMTroublecFlg 最新Ｍ系異常中フラグ
     */
    public void setNewestMTroublecFlg(int newNewestMTroublecFlg) {
        newestMTroublecFlg = newNewestMTroublecFlg;
    }

    /**
     * <p>[概 要] 最新ＲＥ試験中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新ＲＥ試験中フラグ
     */
    public int getNewestResikenFlg() {
        return newestResikenFlg;
    }

    /**
     * <p>[概 要] 最新ＲＥ試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestResikenFlg 最新ＲＥ試験中フラグ
     */
    public void setNewestResikenFlg(int newNewestResikenFlg) {
        newestResikenFlg = newNewestResikenFlg;
    }

    /**
     * <p>[概 要] 最新装置試験中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新装置試験中フラグ
     */
    public int getNewestSikenFlg() {
        return newestSikenFlg;
    }

    /**
     * <p>[概 要] 最新装置試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSikenFlg 最新装置試験中フラグ
     */
    public void setNewestSikenFlg(int newNewestSikenFlg) {
        newestSikenFlg = newNewestSikenFlg;
    }

    /**
     * <p>[概 要] 最新新設中試験モードフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新新設中試験モードフラグ
     */
    public int getNewestSinsetuFlg() {
        return newestSinsetuFlg;
    }

    /**
     * <p>[概 要] 最新新設中試験モードフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSinsetuFlg 最新新設中試験モードフラグ
     */
    public void setNewestSinsetuFlg(int newNewestSinsetuFlg) {
        newestSinsetuFlg = newNewestSinsetuFlg;
    }

    /**
     * <p>[概 要] 資産管理事業所名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所名称
     */
    public String getNewestSisnjgshNm() {
        return newestSisnjgshNm;
    }

    /**
     * <p>[概 要] 資産管理事業所名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSisnjgshNm 資産管理事業所名称
     */
    public void setNewestSisnjgshNm(String newNewestSisnjgshNm) {
        newestSisnjgshNm = newNewestSisnjgshNm;
    }

    /**
     * <p>[概 要] 最新監視装置名称（共有）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新監視装置名称（共有）
     */
    public String getNewestSotNm1() {
        return newestSotNm1;
    }

    /**
     * <p>[概 要] 最新監視装置名称（共有）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSotNm1 最新監視装置名称（共有）
     */
    public void setNewestSotNm1(String newNewestSotNm1) {
        newestSotNm1 = newNewestSotNm1;
    }

    /**
     * <p>[概 要] 最新監視装置名称（個別）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新監視装置名称（個別）
     */
    public String getNewestSotNm2() {
        return newestSotNm2;
    }

    /**
     * <p>[概 要] 最新監視装置名称（個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSotNm2 最新監視装置名称（個別）
     */
    public void setNewestSotNm2(String newNewestSotNm2) {
        newestSotNm2 = newNewestSotNm2;
    }

    /**
     * <p>[概 要] 最新停電マスク中を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新停電マスク中
     */
    public int getNewestTidenmskcFlg() {
        return newestTidenmskcFlg;
    }

    /**
     * <p>[概 要] 最新停電マスク中を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestTidenmskcFlg 最新停電マスク中
     */
    public void setNewestTidenmskcFlg(int newNewestTidenmskcFlg) {
        newestTidenmskcFlg = newNewestTidenmskcFlg;
    }

    /**
     * <p>[概 要] 最新ユニット数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新ユニット数
     */
    public int getNewestUnitSu() {
        return newestUnitSu;
    }

    /**
     * <p>[概 要] 最新ユニット数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestUnitSu 最新ユニット数
     */
    public void setNewestUnitSu(int newNewestUnitSu) {
        newestUnitSu = newNewestUnitSu;
    }

    /**
     * <p>[概 要] 警報日時識別（復旧）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報日時識別（復旧）
     */
    public int getRestKeihoDtSbt() {
        return restKeihoDtSbt;
    }

    /**
     * <p>[概 要] 警報日時識別（復旧）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestKeihoDtSbt 警報日時識別（復旧）
     */
    public void setRestKeihoDtSbt(int newRestKeihoDtSbt) {
        restKeihoDtSbt = newRestKeihoDtSbt;
    }

    /**
     * <p>[概 要] サービスセンタ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    public String getScNm() {
        return scNm;
    }

    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNm サービスセンタ名称
     */
    public void setScNm(String newScNm) {
        scNm = newScNm;
    }

    /**
     * <p>[概 要] ビル資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル資産管理会社名称
     */
    public String getSisnkaiNm() {
        return sisnkaiNm;
    }

    /**
     * <p>[概 要] ビル資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNm ビル資産管理会社名称
     */
    public void setSisnkaiNm(String newSisnkaiNm) {
        sisnkaiNm = newSisnkaiNm;
    }

    /**
     * <p>[概 要] 監視設備資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視設備資産管理会社名称
     */
    public String getSSisnkaiNm() {
        return sSisnkaiNm;
    }

    /**
     * <p>[概 要] 監視設備資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNm 監視設備資産管理会社名称
     */
    public void setSSisnkaiNm(String newSisnkaiNm) {
        sSisnkaiNm = newSisnkaiNm;
    }

    /**
     * <p>[概 要] 特定作業中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特定作業中フラグ
     */
    public int getTokuteiOnFlg() {
        return tokuteiOnFlg;
    }

    /**
     * <p>[概 要] 特定作業中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTokuteiOnFlg 特定作業中フラグ
     */
    public void setTokuteiOnFlg(int newTokuteiOnFlg) {
        tokuteiOnFlg = newTokuteiOnFlg;
    }

    /**
     * <p>[概 要] 警報識別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別ＣＤ
     */
    public int getKeihoSibtCd() {
        return keihoSibtCd;
    }

    /**
     * <p>[概 要] 特定作業中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別ＣＤ
     */
    public void setKeihoSibtCd(int newKeihoSibtCd) {
        keihoSibtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要] 装置Ｉ／Ｆ種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置Ｉ／Ｆ種別
     */
    public int getSotiIfCd() {
        return sotiIfCd;
    }

    /**
     * <p>[概 要] 装置Ｉ／Ｆ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIfCd 装置Ｉ／Ｆ種別
     */
    public void setSotiIfCd(int newSotiIfCd) {
        sotiIfCd = newSotiIfCd;
    }

    /**
     * <p>[概 要] 最新遠隔試験中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新遠隔試験中フラグ
     */
    public int getNewestEnsikenFlg() {
        return newestEnsikenFlg;
    }

    /**
     * <p>[概 要] 最新遠隔試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestEnsikenFlg 最新遠隔試験中フラグ
     */
    public void setNewestEnsikenFlg(int newNewestEnsikenFlg) {
        newestEnsikenFlg = newNewestEnsikenFlg;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // 県域支店
        sb.append("eigyoNm = ");
        sb.append(eigyoNm);
        // サービスセンタ
        sb.append(", scNm = ");
        sb.append(scNm);
        // ビルランク記号
        sb.append(", blRank = ");
        sb.append(blRank);
        // ビル名称
        sb.append(", billNm = ");
        sb.append(billNm);
        // ビル資産管理会社名称
        sb.append(", sisnkaiNm = ");
        sb.append(sisnkaiNm);
        // エンジン有無フラグ
        sb.append(", engFlag = ");
        sb.append(engFlag);
        // 特定作業中フラグ
        sb.append(", tokuteiOnFlg = ");
        sb.append(tokuteiOnFlg);
        // 最新Ｍ系異常中フラグ
        sb.append(", newestMTroublecFlg = ");
        sb.append(newestMTroublecFlg);
        // 最新ＲＥ試験中フラグ
        sb.append(", newestResikenFlg = ");
        sb.append(newestResikenFlg);
        // 最新設置フロア名称
        sb.append(", newestFloorNm = ");
        sb.append(newestFloorNm);
        // 最新装置試験中フラグ
        sb.append(", newestSikenFlg = ");
        sb.append(newestSikenFlg);
        // 最新遠隔試験中フラグです。
        sb.append(", newestEnsikenFlg = ");
        sb.append(newestEnsikenFlg);
        // 最新新設中試験モードフラグ
        sb.append(", newestSinsetuFlg = ");
        sb.append(newestSinsetuFlg);
        // 最新停電マスク中フラグ
        sb.append(", newestTidenmskcFlg = ");
        sb.append(newestTidenmskcFlg);
        // 最新警報マスク中フラグ
        sb.append(", newestKeihoMskcFlg = ");
        sb.append(newestKeihoMskcFlg);
        // 最新監視装置名称（共通）
        sb.append(", newestSotNm1 = ");
        sb.append(newestSotNm1);
        // 最新監視装置名称（個別）
        sb.append(", newestSotNm2 = ");
        sb.append(newestSotNm2);
        // 最新号器
        sb.append(", newestGoki = ");
        sb.append(newestGoki);
        // 最新ユニット数
        sb.append(", newestUnitSu = ");
        sb.append(newestUnitSu);
        // 監視設備資産管理会社名称
        sb.append(", sSisnkaiNm = ");
        sb.append(sSisnkaiNm);
        // 資産管理事業所名称
        sb.append(", newestSisnjgshNm = ");
        sb.append(newestSisnjgshNm);
        // 最新警報種別名称
        sb.append(", newestKeihousbtNm = ");
        sb.append(newestKeihousbtNm);
        // 共有フラグ
        sb.append(", kyoyuFlg = ");
        sb.append(kyoyuFlg);
        // 発生・復旧識別
        sb.append(", genRestDisting = ");
        sb.append(genRestDisting);
        // 最新警報内容名称
        sb.append(", newestKeihouNm = ");
        sb.append(newestKeihouNm);
        // 警報発生日時
        sb.append(", alarmGenDt = ");
        sb.append(alarmGenDt);
        // 警報日時識別(発生)
        sb.append(", genKeihoDtSbt = ");
        sb.append(genKeihoDtSbt);
        // 警報復旧日時
        sb.append(", alarmRestDt = ");
        sb.append(alarmRestDt);
        // 警報日時識別(復旧)
        sb.append(", restKeihoDtSbt = ");
        sb.append(restKeihoDtSbt);
        // 警報識別ＣＤ
        sb.append(", keihoSibtCd = ");
        sb.append(keihoSibtCd);
        // 装置Ｉ／Ｆ種別
        sb.append(", sotiIfCd = ");
        sb.append(sotiIfCd);
        // 計測値情報
        sb.append(", measValList = {");
        for (int i = 0; i < measValList.size(); i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(measValList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: XMLCreatorParameters.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
