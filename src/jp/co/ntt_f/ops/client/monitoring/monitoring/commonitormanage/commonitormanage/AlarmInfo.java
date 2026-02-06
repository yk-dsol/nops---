package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmDispFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
//CW22-0143SI 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.UdgenAlarmFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.UdgenScrDispFlgConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 警報情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/04 CWK2-0044 MA  対応。
 *            2006/08/24 CWK2-0144 PT2 対応。
 *            2006/12/19 v2_2-25,27 変更。
 *            2007/03/01 CW22-0093SI バグ修正。
 *            2007/03/13 CW22-0143SI バグ修正。
 *            2007/04/09 CW22-0270SI バグ修正。
 *            2007/04/16 CW22-0271SI バグ修正。
 *            2007/12/12 v3_2-365 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/08/04 梶村 健太 CWK2-0044 MA  バグ修正
 * @author 2006/08/24 原口 雅則 CWK2-0144 PT2 バグ修正
 * @author 2006/12/19 鄭林琳 v2_2-25,27 変更
 * @author 2007/03/01 鄭林琳 CW22-0093SI バグ修正
 * @author 2007/03/13 鄭林琳 CW22-0143SI バグ修正
 * @author 2007/04/09 田中 壮一 CW22-0270SI バグ修正
 * @author 2007/04/16 方頴慧 CW22-0271SI バグ修正
 * @author 2007/12/12 方頴慧 v3_2-365 変更
 */
public final class AlarmInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 発生警報IDです。
     */
    private long genId = NullValueConstants.LONG_NULL;

    /**
     * 復旧警報IDです。
     */
    private long restId = NullValueConstants.LONG_NULL;

    /**
     * M系･簡易RE識別フラグです。
     */
    private int mbFlg = NullValueConstants.INT_NULL;

    /**
     * 発生･復旧識別です。
     */
    private int genRestDisting = NullValueConstants.INT_NULL;

    /**
     * 警報内容CDです。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * 警報内容名称です。
     */
    private String keihouNm;

    /**
     * 最新警報内容名称です。
     */
    private String newestKeihouNm;

    /**
     * 地気端子種別CDです。
     */
    private int tikitansisbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報種別CDです。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNm;

    /**
     * 最新警報種別名称です。
     */
    private String newestKeihousbtNm;

    /**
     * 警報識別CDです。
     */
    private int keihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 警報識別詳細CDです。
     */
    private int keihoSistCd = NullValueConstants.INT_NULL;

    /**
     * 対応分類CDです。
     */
    private int taioubunruiCd = NullValueConstants.INT_NULL;

    // CWK2-0044MA 追加開始
    /**
     * 最新対応分類CDです。
     */
    private int newestTaioubunruiCd = NullValueConstants.INT_NULL;
    // CWK2-0044MA 追加終了

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNm;

    /**
     * 最新対応分類名称です。
     */
    private String newestTaioubunruiNm;

    /**
     * 共有フラグです。
     */
    private int kyoyuFlg = NullValueConstants.INT_NULL;

    // CWK2-0044MA 追加開始
    /**
     * 最新共有フラグです。
     */
    private int newestKyoyuFlg = NullValueConstants.INT_NULL;
    // CWK2-0044MA 追加終了

    /**
     * 設備I/F種別です。
     */
    private int sotiIfCd = NullValueConstants.INT_NULL;

    /**
     * 警報発生日時です。
     */
    private Date alarmGenDt;

    /**
     * 警報日時識別(発生)です。
     */
    private int genKeihoDtSbt = NullValueConstants.INT_NULL;

    /**
     * 確認画面表示フラグ(発生)です。
     */
    private int genConfirmDispFlg = NullValueConstants.INT_NULL;

    /**
     * 警報確認フラグ(発生)です。
     */
    private int genKeihoKakuninFlg = NullValueConstants.INT_NULL;

    /**
     * 配信対象区分(発生)です。
     */
    private int genMikakuFlg = NullValueConstants.INT_NULL;

    /**
     * 発生中画面表示フラグです。
     */
    private int udgenScrDispFlg = NullValueConstants.INT_NULL;

    /**
     * 診断グループ識別(発生)です。
     */
    private String genShindanG;

    /**
     * 確認済みフラグ(発生)です。
     */
    private int genConfirmedFlg = NullValueConstants.INT_NULL;

    /**
     * 警報復旧日時です。
     */
    private Date alarmRestDt;

    /**
     * 警報日時識別(復旧)です。
     */
    private int restKeihoDtSbt = NullValueConstants.INT_NULL;

    /**
     * 確認画面表示フラグ(復旧)です。
     */
    private int restConfirmDispFlg = NullValueConstants.INT_NULL;

    /**
     * 警報確認フラグ(復旧)です。
     */
    private int restKeihoKakuninFlg = NullValueConstants.INT_NULL;

    /**
     * 配信対象区分(復旧)です。
     */
    private int restMikakuFlg = NullValueConstants.INT_NULL;

    /**
     * 診断グループ識別(復旧)です。
     */
    private String restShindanG;

    /**
     * 確認済みフラグ(復旧)です。
     */
    private int restConfirmedFlg = NullValueConstants.INT_NULL;

    /**
     * RE試験中フラグ(発生)です。
     */
    private int genResikenFlg = NullValueConstants.INT_NULL;

    /**
     * RE試験中フラグ(復旧)です。
     */
    private int restResikenFlg = NullValueConstants.INT_NULL;

    /**
     * 最新RE試験中フラグです。
     */
    private int newestResikenFlg = NullValueConstants.INT_NULL;

    /**
     * 停電マスク中フラグです。
     */
    private int tidenmskcFlg = NullValueConstants.INT_NULL;

    /**
     * 最新停電マスク中フラグです。
     */
    private int newestTidenmskcFlg = NullValueConstants.INT_NULL;

    /**
     * 警報マスク中フラグです。
     */
    private int keihoMskcFlg = NullValueConstants.INT_NULL;

    /**
     * 最新警報マスク中フラグです。
     */
    private int newestKeihoMskcFlg = NullValueConstants.INT_NULL;

    /**
     * 確認決定日時です。
     */
    private Date yokukaiMDt;

    /**
     * 最新確認決定日時です。
     */
    private Date newestYokukaiMDt;

    /**
     * 抑止解除種別CD(発生)です。
     */
    private int genYokukaiSbtCd = NullValueConstants.INT_NULL;

    /**
     * 抑止解除種別CD(復旧)です。
     */
    private int restYokukaiSbtCd = NullValueConstants.INT_NULL;

    /**
     * 装置試験中フラグ(発生)です。
     */
    private int genSikenFlg = NullValueConstants.INT_NULL;

    /**
     * 装置試験中フラグ(復旧)です。
     */
    private int restSikenFlg = NullValueConstants.INT_NULL;

    /**
     * 最新装置試験中フラグです。
     */
    private int newestSikenFlg = NullValueConstants.INT_NULL;

    /**
     * 通信異常マスク中フラグです。
     */
    private int tushincFlg = NullValueConstants.INT_NULL;

    /**
     * 最新通信異常マスク中フラグです。
     */
    private int newestTushincFlg = NullValueConstants.INT_NULL;

    /**
     * 放電マスク中フラグです。
     */
    private int houdenFlg = NullValueConstants.INT_NULL;

    /**
     * 最新放電マスク中フラグです。
     */
    private int newestHoudenFlg = NullValueConstants.INT_NULL;

    /**
     * B系マスク中フラグです。
     */
    private int bkeiFlg = NullValueConstants.INT_NULL;

    /**
     * 最新B系マスク中フラグです。
     */
    private int newestBkeiFlg = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ(発生)です。
     */
    private int genSinsetuFlg = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ(復旧)です。
     */
    private int restSinsetuFlg = NullValueConstants.INT_NULL;

    /**
     * 最新新設中試験モードフラグです。
     */
    private int newestSinsetuFlg = NullValueConstants.INT_NULL;

    /**
     * 対応中フラグ(発生)です。
     */
    private int genTaiocyuFlg = NullValueConstants.INT_NULL;

    /**
     * 対応中フラグ(復旧)です。
     */
    private int restTaiocyuFlg = NullValueConstants.INT_NULL;

    //
    /**
     * 最新対応中フラグです。
     */
    private int newestTaiocyuFlg = NullValueConstants.INT_NULL;
    //CW22-0271SI　修正開始
    //v2_2-25 追加開始
    ///**
    // * 自動配信対象フラグです。
    // */
    //private int autoPblsTargetFlg = NullValueConstants.INT_NULL;
    //v2_2-25 追加終了
    /**
     * 自動配信対象フラグ(発生)です。
     */
    private int genAutoPblsTargetFlg = NullValueConstants.INT_NULL;
    /**
     * 自動配信対象フラグ(復旧)です。
     */
    private int restAutoPblsTargetFlg = NullValueConstants.INT_NULL;
    //CW22-0271SI　修正終了
    /**
     * 遠隔試験中フラグです。
     */
    private int ensikenFlg = NullValueConstants.INT_NULL;

    /**
     * 最新遠隔試験中フラグです。
     */
    private int newestEnsikenFlg = NullValueConstants.INT_NULL;

    /**
     * 多発警報マスク中フラグです。
     */
    private int manyMaskFlg = NullValueConstants.INT_NULL;

    /**
     * 最新多発警報マスク中フラグです。
     */
    private int newestManyMaskFlg = NullValueConstants.INT_NULL;

    // CWK2-0144 PT2 追加開始
    /**
     * 診断情報採取状態フラグです。
     */
    private int shindanStateFlg = NullValueConstants.INT_NULL;
    // CWK2-0144 PT2 追加終了

    /**
     * 設定値識別CD1です。
     */
    private int setteisbtCd1 = NullValueConstants.INT_NULL;

    /**
     * 最新設定値識別CD1です。
     */
    private int newestSetteisbtCd1 = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値1設定値です。
     */
    private int tm1Value = NullValueConstants.INT_NULL;

    /**
     * 最新時間しきい値1設定値です。
     */
    private int newestTm1Value = NullValueConstants.INT_NULL;

    /**
     * 設定値識別CD2設定値です。
     */
    private int setteisbtCd2 = NullValueConstants.INT_NULL;

    /**
     * 最新設定値識別CD2設定値です。
     */
    private int newestSetteisbtCd2 = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値2設定値です。
     */
    private int tm2Value = NullValueConstants.INT_NULL;

    /**
     * 最新時間しきい値2設定値です。
     */
    private int newestTm2Value = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    // CWK2-0044MA 追加開始
    /**
     * 最新設置フロアCDです。
     */
    private int newestFloorCd = NullValueConstants.INT_NULL;
    // CWK2-0044MA 追加終了

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * 最新設置フロア名称です。
     */
    private String newestFloorNm;

    /**
     * M系異常中フラグです。
     */
    private int mTroublecFlg = NullValueConstants.INT_NULL;

    /**
     * 最新M系異常中フラグです。
     */
    private int newestMTroublecFlg = NullValueConstants.INT_NULL;

    /**
     * 機器品名CDです。
     */
    private long kikiCd = NullValueConstants.LONG_NULL;

    /**
     * 監視装置名称(共有)です。
     */
    private String sotNm1;

    /**
     * 最新監視装置名称(共有)です。
     */
    private String newestSotNm1;

    /**
     * 監視装置名称(個別)です。
     */
    private String sotNm2;

    /**
     * 最新監視装置名称(個別)です。
     */
    private String newestSotNm2;

    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;

    /**
     * 最新号器です。
     */
    private int newestGoki = NullValueConstants.INT_NULL;

    /**
     * ユニット数です。
     */
    private int unitSu = NullValueConstants.INT_NULL;

    /**
     * 最新ユニット数です。
     */
    private int newestUnitSu = NullValueConstants.INT_NULL;

    /**
     * 監視設備資産管理会社CDです。
     */
    private int sSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 監視設備資産管理会社名称です。
     */
    private String sSisnkaiNm;

    /**
     * 最新監視設備資産管理会社名称です。
     */
    private String newestSSisnkaiNm;

    /**
     * 資産管理事業所CDです。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業所名称です。
     */
    private String sisnjgshNm;

    /**
     * 最新資産管理事業所名称です。
     */
    private String newestSisnjgshNm;
    
    //v2_2-27 追加開始
    /**
     * 発生中警報フラグです。
     */
    //CW22-0143SI 修正開始
    //private int udgenAlarmFlg = 0;
    private int udgenAlarmFlg = UdgenAlarmFlgConstants.INIT_INFO;
    //CW22-0143SI 修正終了
    //v2_2-27 追加終了

    //v3_2-365 追加開始
    /**
     * 装置特異情報有無フラグです。
     */
    private int sotitokuinfoFlg = NullValueConstants.INT_NULL;

    /**
     * 警報特異情報有無フラグです。
     */
    private int keihotokuinfoFlg = NullValueConstants.INT_NULL;
    //v3_2-365 追加終了

    /**
     * この警報情報に紐付く発生計測値情報です。
     */
    private final List genMeasValInfoList = new ArrayList();

    /**
     * この警報情報に紐付く復旧計測値情報です。
     */
    private final List restMeasValInfoList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmInfo() {
    }

    /**
     * <p>[概 要] 発生警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報ID
     */
    public long getGenId() {
        return this.genId;
    }

    /**
     * <p>[概 要] 発生警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenId 発生警報ID
     */
    public void setGenId(long newGenId) {
        this.genId = newGenId;
    }

    /**
     * <p>[概 要] 復旧警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧警報ID
     */
    public long getRestId() {
        return this.restId;
    }

    /**
     * <p>[概 要] 復旧警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestId 復旧警報ID
     */
    public void setRestId(long newRestId) {
        this.restId = newRestId;
    }

    /**
     * <p>[概 要] M系･簡易RE識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return M系･簡易RE識別フラグ
     */
    public int getMbFlg() {
        return this.mbFlg;
    }

    /**
     * <p>[概 要] M系･簡易RE識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMbFlg M系･簡易RE識別フラグ
     */
    public void setMbFlg(int newMbFlg) {
        this.mbFlg = newMbFlg;
    }

    /**
     * <p>[概 要] 発生･復旧識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生･復旧識別
     */
    public int getGenRestDisting() {
        return this.genRestDisting;
    }

    /**
     * <p>[概 要] 発生･復旧識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenRestDisting 発生･復旧識別
     */
    public void setGenRestDisting(int newGenRestDisting) {
        this.genRestDisting = newGenRestDisting;
    }

    /**
     * <p>[概 要] 警報内容CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容CD
     */
    public int getKeihouCd() {
        return this.keihouCd;
    }

    /**
     * <p>[概 要] 警報内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容CD
     */
    public void setKeihouCd(int newKeihouCd) {
        this.keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 警報内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
     */
    public String getKeihouNm() {
        return this.keihouNm;
    }

    /**
     * <p>[概 要] 警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouNm 警報内容名称
     */
    public void setKeihouNm(String newKeihouNm) {
        this.keihouNm = newKeihouNm;
    }

    /**
     * <p>[概 要] 最新警報内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新警報内容名称
     */
    public String getNewestKeihouNm() {
        return this.newestKeihouNm;
    }

    /**
     * <p>[概 要] 最新警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestKeihouNm 最新警報内容名称
     */
    public void setNewestKeihouNm(String newNewestKeihouNm) {
        this.newestKeihouNm = newNewestKeihouNm;
    }

    /**
     * <p>[概 要] 地気端子種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気端子種別CD
     */
    public int getTikitansisbtCd() {
        return this.tikitansisbtCd;
    }

    /**
     * <p>[概 要] 地気端子種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTikitansisbtCd 地気端子種別CD
     */
    public void setTikitansisbtCd(int newTikitansisbtCd) {
        this.tikitansisbtCd = newTikitansisbtCd;
    }

    /**
     * <p>[概 要] 警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD
     */
    public int getKeihousbtCd() {
        return this.keihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別CD
     */
    public void setKeihousbtCd(int newKeihousbtCd) {
        this.keihousbtCd = newKeihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getKeihousbtNm() {
        return this.keihousbtNm;
    }

    /**
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtNm 警報種別名称
     */
    public void setKeihousbtNm(String newKeihousbtNm) {
        this.keihousbtNm = newKeihousbtNm;
    }

    /**
     * <p>[概 要] 最新警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新警報種別名称
     */
    public String getNewestKeihousbtNm() {
        return this.newestKeihousbtNm;
    }

    /**
     * <p>[概 要] 最新警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestKeihousbtNm 最新警報種別名称
     */
    public void setNewestKeihousbtNm(String newNewestKeihousbtNm) {
        this.newestKeihousbtNm = newNewestKeihousbtNm;
    }

    /**
     * <p>[概 要] 警報識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別CD
     */
    public int getKeihoSibtCd() {
        return this.keihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別CD
     */
    public void setKeihoSibtCd(int newKeihoSibtCd) {
        this.keihoSibtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別詳細CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細CD
     */
    public int getKeihoSistCd() {
        return this.keihoSistCd;
    }

    /**
     * <p>[概 要] 警報識別詳細CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSistCd 警報識別詳細CD
     */
    public void setKeihoSistCd(int newKeihoSistCd) {
        this.keihoSistCd = newKeihoSistCd;
    }

    /**
     * <p>[概 要] 対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類CD
     */
    public int getTaioubunruiCd() {
        return this.taioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類CD
     */
    public void setTaioubunruiCd(int newTaioubunruiCd) {
        this.taioubunruiCd = newTaioubunruiCd;
    }

    /**
     * <p>[概 要] 最新対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0044 MA バグ修正により追加
     * @return 最新対応分類CD
     */
    public int getNewestTaioubunruiCd() {
        return this.newestTaioubunruiCd;
    }

    /**
     * <p>[概 要] 最新対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0044 MA バグ修正により追加
     * @param newNewestTaioubunruiCd 最新対応分類CD
     */
    public void setNewestTaioubunruiCd(int newNewestTaioubunruiCd) {
        this.newestTaioubunruiCd = newNewestTaioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    public String getTaioubunruiNm() {
        return this.taioubunruiNm;
    }

    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNm 対応分類名称
     */
    public void setTaioubunruiNm(String newTaioubunruiNm) {
        this.taioubunruiNm = newTaioubunruiNm;
    }

    /**
     * <p>[概 要] 最新対応分類名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新対応分類名称
     */
    public String getNewestTaioubunruiNm() {
        return this.newestTaioubunruiNm;
    }

    /**
     * <p>[概 要] 最新対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestTaioubunruiNm 最新対応分類名称
     */
    public void setNewestTaioubunruiNm(String newNewestTaioubunruiNm) {
        this.newestTaioubunruiNm = newNewestTaioubunruiNm;
    }

    /**
     * <p>[概 要] 共有フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有フラグ
     */
    public int getKyoyuFlg() {
        return this.kyoyuFlg;
    }

    /**
     * <p>[概 要] 共有フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyoyuFlg 共有フラグ
     */
    public void setKyoyuFlg(int newKyoyuFlg) {
        this.kyoyuFlg = newKyoyuFlg;
    }

    /**
     * <p>[概 要] 最新共有フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0044 MA バグ修正により追加
     * @return 最新共有フラグ
     */
    public int getNewestKyoyuFlg() {
        return this.newestKyoyuFlg;
    }

    /**
     * <p>[概 要] 最新共有フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0044 MA バグ修正により追加
     * @param newNewestKyoyuFlg 最新共有フラグ
     */
    public void setNewestKyoyuFlg(int newNewestKyoyuFlg) {
        this.newestKyoyuFlg = newNewestKyoyuFlg;
    }

    /**
     * <p>[概 要] 設備I/F種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備I/F種別
     */
    public int getSotiIfCd() {
        return this.sotiIfCd;
    }

    /**
     * <p>[概 要] 設備I/F種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIfCd 設備I/F種別
     */
    public void setSotiIfCd(int newSotiIfCd) {
        this.sotiIfCd = newSotiIfCd;
    }

    /**
     * <p>[概 要] 警報発生日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日時
     */
    public Date getAlarmGenDt() {
        return this.alarmGenDt;
    }

    /**
     * <p>[概 要] 警報発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmGenDt 警報発生日時
     */
    public void setAlarmGenDt(Date newAlarmGenDt) {
        this.alarmGenDt = newAlarmGenDt;
    }

    /**
     * <p>[概 要] 警報日時識別(発生)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報日時識別(発生)
     */
    public int getGenKeihoDtSbt() {
        return this.genKeihoDtSbt;
    }

    /**
     * <p>[概 要] 警報日時識別(発生)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenKeihoDtSbt 警報日時識別(発生)
     */
    public void setGenKeihoDtSbt(int newGenKeihoDtSbt) {
        this.genKeihoDtSbt = newGenKeihoDtSbt;
    }

    /**
     * <p>[概 要] 確認画面表示フラグ(発生)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認画面表示フラグ(発生)
     */
    public int getGenConfirmDispFlg() {
        return this.genConfirmDispFlg;
    }

    /**
     * <p>[概 要] 確認画面表示フラグ(発生)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenConfirmDispFlg 確認画面表示フラグ(発生)
     */
    public void setGenConfirmDispFlg(int newGenConfirmDispFlg) {
        this.genConfirmDispFlg = newGenConfirmDispFlg;
    }

    /**
     * <p>[概 要] 警報確認フラグ(発生)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報確認フラグ(発生)
     */
    public int getGenKeihoKakuninFlg() {
        return this.genKeihoKakuninFlg;
    }

    /**
     * <p>[概 要] 警報確認フラグ(発生)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenKeihoKakuninFlg 警報確認フラグ(発生)
     */
    public void setGenKeihoKakuninFlg(int newGenKeihoKakuninFlg) {
        this.genKeihoKakuninFlg = newGenKeihoKakuninFlg;
    }

    /**
     * <p>[概 要] 配信対象区分(発生)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 配信対象区分(発生)
     */
    public int getGenMikakuFlg() {
        return genMikakuFlg;
    }

    /**
     * <p>[概 要] 配信対象区分(発生)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenMikakuFlg 配信対象区分(発生)
     */
    public void setGenMikakuFlg(int newGenMikakuFlg) {
        genMikakuFlg = newGenMikakuFlg;
    }

    /**
     * <p>[概 要] 発生中画面表示フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中画面表示フラグ
     */
    public int getUdgenScrDispFlg() {
        return this.udgenScrDispFlg;
    }

    /**
     * <p>[概 要] 発生中画面表示フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenUdgenScrDispFlg 発生中画面表示フラグ
     */
    public void setUdgenScrDispFlg(int newGenUdgenScrDispFlg) {
        this.udgenScrDispFlg = newGenUdgenScrDispFlg;
    }

    /**
     * <p>[概 要] 診断グループ識別(発生)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断グループ識別(発生)
     */
    public String getGenShindanG() {
        return this.genShindanG;
    }

    /**
     * <p>[概 要] 診断グループ識別(発生)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenShindanG 診断グループ識別(発生)
     */
    public void setGenShindanG(String newGenShindanG) {
        this.genShindanG = newGenShindanG;
    }

    /**
     * <p>[概 要] 確認済みフラグ(発生)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認済みフラグ(発生)
     */
    public int getGenConfirmedFlg() {
        return this.genConfirmedFlg;
    }

    /**
     * <p>[概 要] 確認済みフラグ(発生)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenConfirmedFlg 確認済みフラグ(発生)
     */
    public void setGenConfirmedFlg(int newGenConfirmedFlg) {
        this.genConfirmedFlg = newGenConfirmedFlg;
    }

    /**
     * <p>[概 要] 警報復旧日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報復旧日時
     */
    public Date getAlarmRestDt() {
        return this.alarmRestDt;
    }

    /**
     * <p>[概 要] 警報復旧日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmRestDt 警報復旧日時
     */
    public void setAlarmRestDt(Date newAlarmRestDt) {
        this.alarmRestDt = newAlarmRestDt;
    }

    /**
     * <p>[概 要] 警報日時識別(復旧)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報日時識別(復旧)
     */
    public int getRestKeihoDtSbt() {
        return this.restKeihoDtSbt;
    }

    /**
     * <p>[概 要] 警報日時識別(復旧)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestKeihoDtSbt 警報日時識別(復旧)
     */
    public void setRestKeihoDtSbt(int newRestKeihoDtSbt) {
        this.restKeihoDtSbt = newRestKeihoDtSbt;
    }

    /**
     * <p>[概 要] 確認画面表示フラグ(復旧)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認画面表示フラグ(復旧)
     */
    public int getRestConfirmDispFlg() {
        return this.restConfirmDispFlg;
    }

    /**
     * <p>[概 要] 確認画面表示フラグ(復旧)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestConfirmDispFlg 確認画面表示フラグ(復旧)
     */
    public void setRestConfirmDispFlg(int newRestConfirmDispFlg) {
        this.restConfirmDispFlg = newRestConfirmDispFlg;
    }

    /**
     * <p>[概 要] 警報確認フラグ(復旧)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報確認フラグ(復旧)
     */
    public int getRestKeihoKakuninFlg() {
        return this.restKeihoKakuninFlg;
    }

    /**
     * <p>[概 要] 警報確認フラグ(復旧)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestKeihoKakuninFlg 警報確認フラグ(復旧)
     */
    public void setRestKeihoKakuninFlg(int newRestKeihoKakuninFlg) {
        this.restKeihoKakuninFlg = newRestKeihoKakuninFlg;
    }

    /**
     * <p>[概 要] 配信対象区分(復旧)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 配信対象区分(復旧)
     */
    public int getRestMikakuFlg() {
        return restMikakuFlg;
    }

    /**
     * <p>[概 要] 配信対象区分(復旧)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestMikakuFlg 配信対象区分(復旧)
     */
    public void setRestMikakuFlg(int newRestMikakuFlg) {
        restMikakuFlg = newRestMikakuFlg;
    }

    /**
     * <p>[概 要] 診断グループ識別(復旧)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断グループ識別(復旧)
     */
    public String getRestShindanG() {
        return this.restShindanG;
    }

    /**
     * <p>[概 要] 診断グループ識別(復旧)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestShindanG 診断グループ識別(復旧)
     */
    public void setRestShindanG(String newRestShindanG) {
        this.restShindanG = newRestShindanG;
    }

    /**
     * <p>[概 要] 確認済みフラグ(復旧)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認済みフラグ(復旧)
     */
    public int getRestConfirmedFlg() {
        return this.restConfirmedFlg;
    }

    /**
     * <p>[概 要] 確認済みフラグ(復旧)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestConfirmedFlg 確認済みフラグ(復旧)
     */
    public void setRestConfirmedFlg(int newRestConfirmedFlg) {
        this.restConfirmedFlg = newRestConfirmedFlg;
    }

    /**
     * <p>[概 要] 設置フロアCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアCD
     */
    public int getFloorCd() {
        return this.floorCd;
    }

    /**
     * <p>[概 要] 設置フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアCD
     */
    public void setFloorCd(int newFloorCd) {
        this.floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 最新設置フロアCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0044 MA バグ修正により追加
     * @return 最新設置フロアCD
     */
    public int getNewestFloorCd() {
        return this.newestFloorCd;
    }

    /**
     * <p>[概 要] 最新設置フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0044 MA バグ修正により追加
     * @param newNewestFloorCd 最新設置フロアCD
     */
    public void setNewestFloorCd(int newNewestFloorCd) {
        this.newestFloorCd = newNewestFloorCd;
    }

    /**
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return this.floorNm;
    }

    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {
        this.floorNm = newFloorNm;
    }

    /**
     * <p>[概 要] 最新設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新設置フロア名称
     */
    public String getNewestFloorNm() {
        return this.newestFloorNm;
    }

    /**
     * <p>[概 要] 最新設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestFloorNm 最新設置フロア名称
     */
    public void setNewestFloorNm(String newNewestFloorNm) {
        this.newestFloorNm = newNewestFloorNm;
    }

    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public int getGoki() {
        return this.goki;
    }

    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号器
     */
    public void setGoki(int newGoki) {
        this.goki = newGoki;
    }

    /**
     * <p>[概 要] 最新号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新号器
     */
    public int getNewestGoki() {
        return this.newestGoki;
    }

    /**
     * <p>[概 要] 最新号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestGoki 最新号器
     */
    public void setNewestGoki(int newNewestGoki) {
        this.newestGoki = newNewestGoki;
    }

    /**
     * <p>[概 要] 機器品名CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名CD
     */
    public long getKikiCd() {
        return this.kikiCd;
    }

    /**
     * <p>[概 要] 機器品名CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKikiCd 機器品名CD
     */
    public void setKikiCd(long newKikiCd) {
        this.kikiCd = newKikiCd;
    }

    /**
     * <p>[概 要] M系異常中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return M系異常中フラグ
     */
    public int getMTroublecFlg() {
        return this.mTroublecFlg;
    }

    /**
     * <p>[概 要] M系異常中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTroublecFlg M系異常中フラグ
     */
    public void setMTroublecFlg(int newTroublecFlg) {
        this.mTroublecFlg = newTroublecFlg;
    }

    /**
     * <p>[概 要] 最新M系異常中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新M系異常中フラグ
     */
    public int getNewestMTroublecFlg() {
        return this.newestMTroublecFlg;
    }

    /**
     * <p>[概 要] 最新M系異常中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestMTroublecFlg 最新M系異常中フラグ
     */
    public void setNewestMTroublecFlg(int newNewestMTroublecFlg) {
        this.newestMTroublecFlg = newNewestMTroublecFlg;
    }

    /**
     * <p>[概 要] 装置試験中フラグ(発生)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置試験中フラグ(発生)
     */
    public int getGenSikenFlg() {
        return this.genSikenFlg;
    }

    /**
     * <p>[概 要] 装置試験中フラグ(発生)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenSikenFlg 装置試験中フラグ(発生)
     */
    public void setGenSikenFlg(int newGenSikenFlg) {
        this.genSikenFlg = newGenSikenFlg;
    }

    /**
     * <p>[概 要] 装置試験中フラグ(復旧)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置試験中フラグ(復旧)
     */
    public int getRestSikenFlg() {
        return this.restSikenFlg;
    }

    /**
     * <p>[概 要] 装置試験中フラグ(復旧)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestSikenFlg 装置試験中フラグ(復旧)
     */
    public void setRestSikenFlg(int newRestSikenFlg) {
        this.restSikenFlg = newRestSikenFlg;
    }

    /**
     * <p>[概 要] 最新装置試験中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新装置試験中フラグ
     */
    public int getNewestSikenFlg() {
        return this.newestSikenFlg;
    }

    /**
     * <p>[概 要] 最新装置試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSikenFlg 最新装置試験中フラグ
     */
    public void setNewestSikenFlg(int newNewestSikenFlg) {
        this.newestSikenFlg = newNewestSikenFlg;
    }

    /**
     * <p>[概 要] 資産管理事業所CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所CD
     */
    public int getSisnjgshCd() {
        return this.sisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所CD
     */
    public void setSisnjgshCd(int newSisnjgshCd) {
        this.sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所名称
     */
    public String getSisnjgshNm() {
        return this.sisnjgshNm;
    }

    /**
     * <p>[概 要] 資産管理事業所名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshNm 資産管理事業所名称
     */
    public void setSisnjgshNm(String newSisnjgshNm) {
        this.sisnjgshNm = newSisnjgshNm;
    }

    /**
     * <p>[概 要] 最新資産管理事業所名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新資産管理事業所名称
     */
    public String getNewestSisnjgshNm() {
        return this.newestSisnjgshNm;
    }

    /**
     * <p>[概 要] 最新資産管理事業所名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSisnjgshNm 最新資産管理事業所名称
     */
    public void setNewestSisnjgshNm(String newNewestSisnjgshNm) {
        this.newestSisnjgshNm = newNewestSisnjgshNm;
    }

    /**
     * <p>[概 要] 監視装置名称(共有)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称(共有)
     */
    public String getSotNm1() {
        return this.sotNm1;
    }

    /**
     * <p>[概 要] 監視装置名称(共有)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm1 監視装置名称(共有)
     */
    public void setSotNm1(String newSotNm1) {
        this.sotNm1 = newSotNm1;
    }

    /**
     * <p>[概 要] 最新監視装置名称(共有)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新監視装置名称(共有)
     */
    public String getNewestSotNm1() {
        return this.newestSotNm1;
    }

    /**
     * <p>[概 要] 最新監視装置名称(共有)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSotNm1 最新監視装置名称(共有)
     */
    public void setNewestSotNm1(String newNewestSotNm1) {
        this.newestSotNm1 = newNewestSotNm1;
    }

    /**
     * <p>[概 要] 監視装置名称(個別)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称(個別)
     */
    public String getSotNm2() {
        return this.sotNm2;
    }

    /**
     * <p>[概 要] 監視装置名称(個別)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm2 監視装置名称(個別)
     */
    public void setSotNm2(String newSotNm2) {
        this.sotNm2 = newSotNm2;
    }

    /**
     * <p>[概 要] 最新監視装置名称(個別)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新監視装置名称(個別)
     */
    public String getNewestSotNm2() {
        return this.newestSotNm2;
    }

    /**
     * <p>[概 要] 最新監視装置名称(個別)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSotNm2 最新監視装置名称(個別)
     */
    public void setNewestSotNm2(String newNewestSotNm2) {
        this.newestSotNm2 = newNewestSotNm2;
    }

    /**
     * <p>[概 要] 監視設備資産管理会社CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視設備資産管理会社CD
     */
    public int getSSisnkaiCd() {
        return this.sSisnkaiCd;
    }

    /**
     * <p>[概 要] 監視設備資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 監視設備資産管理会社CD
     */
    public void setSSisnkaiCd(int newSisnkaiCd) {
        this.sSisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] 監視設備資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視設備資産管理会社名称
     */
    public String getSSisnkaiNm() {
        return this.sSisnkaiNm;
    }

    /**
     * <p>[概 要] 監視設備資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNm 監視設備資産管理会社名称
     */
    public void setSSisnkaiNm(String newSisnkaiNm) {
        this.sSisnkaiNm = newSisnkaiNm;
    }

    /**
     * <p>[概 要] 最新監視設備資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新監視設備資産管理会社名称
     */
    public String getNewestSSisnkaiNm() {
        return this.newestSSisnkaiNm;
    }

    /**
     * <p>[概 要] 最新監視設備資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSSisnkaiNm 最新監視設備資産管理会社名称
     */
    public void setNewestSSisnkaiNm(String newNewestSSisnkaiNm) {
        this.newestSSisnkaiNm = newNewestSSisnkaiNm;
    }

    /**
     * <p>[概 要] ユニット数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット台数
     */
    public int getUnitSu() {
        return this.unitSu;
    }

    /**
     * <p>[概 要] ユニット数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitSu ユニット台数
     */
    public void setUnitSu(int newUnitSu) {
        this.unitSu = newUnitSu;
    }

    /**
     * <p>[概 要] 最新ユニット数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新ユニット数
     */
    public int getNewestUnitSu() {
        return this.newestUnitSu;
    }

    /**
     * <p>[概 要] 最新ユニット数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestUnitSu 最新ユニット数
     */
    public void setNewestUnitSu(int newNewestUnitSu) {
        this.newestUnitSu = newNewestUnitSu;
    }

    /**
     * <p>[概 要] RE試験中フラグ(発生)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE試験中フラグ(発生)
     */
    public int getGenResikenFlg() {
        return this.genResikenFlg;
    }

    /**
     * <p>[概 要] RE試験中フラグ(発生)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenResikenFlg RE試験中フラグ(発生)
     */
    public void setGenResikenFlg(int newGenResikenFlg) {
        this.genResikenFlg = newGenResikenFlg;
    }

    /**
     * <p>[概 要] RE試験中フラグ(復旧)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE試験中フラグ(復旧)
     */
    public int getRestResikenFlg() {
        return this.restResikenFlg;
    }

    /**
     * <p>[概 要] RE試験中フラグ(復旧)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestResikenFlg RE試験中フラグ(復旧)
     */
    public void setRestResikenFlg(int newRestResikenFlg) {
        this.restResikenFlg = newRestResikenFlg;
    }

    /**
     * <p>[概 要] 最新RE試験中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新RE試験中フラグ
     */
    public int getNewestResikenFlg() {
        return this.newestResikenFlg;
    }

    /**
     * <p>[概 要] 最新RE試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestResikenFlg 最新RE試験中フラグ
     */
    public void setNewestResikenFlg(int newNewestResikenFlg) {
        this.newestResikenFlg = newNewestResikenFlg;
    }

    /**
     * <p>[概 要] 停電マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスク中フラグ
     */
    public int getTidenmskcFlg() {
        return this.tidenmskcFlg;
    }

    /**
     * <p>[概 要] 停電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenmskcFlg 停電マスク中フラグ
     */
    public void setTidenmskcFlg(int newTidenmskcFlg) {
        this.tidenmskcFlg = newTidenmskcFlg;
    }

    /**
     * <p>[概 要] 最新停電マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新停電マスク中フラグ
     */
    public int getNewestTidenmskcFlg() {
        return this.newestTidenmskcFlg;
    }

    /**
     * <p>[概 要] 最新停電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestTidenmskcFlg 最新停電マスク中フラグ
     */
    public void setNewestTidenmskcFlg(int newNewestTidenmskcFlg) {
        this.newestTidenmskcFlg = newNewestTidenmskcFlg;
    }

    /**
     * <p>[概 要] 警報マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク中フラグ
     */
    public int getKeihoMskcFlg() {
        return this.keihoMskcFlg;
    }

    /**
     * <p>[概 要] 警報マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMskcFlg 警報マスク中フラグ
     */
    public void setKeihoMskcFlg(int newKeihoMskcFlg) {
        this.keihoMskcFlg = newKeihoMskcFlg;
    }

    /**
     * <p>[概 要] 最新警報マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新警報マスク中フラグ
     */
    public int getNewestKeihoMskcFlg() {
        return this.newestKeihoMskcFlg;
    }

    /**
     * <p>[概 要] 最新警報マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestKeihoMskcFlg 最新警報マスク中フラグ
     */
    public void setNewestKeihoMskcFlg(int newNewestKeihoMskcFlg) {
        this.newestKeihoMskcFlg = newNewestKeihoMskcFlg;
    }

    /**
     * <p>[概 要] 確認決定日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認決定日時
     */
    public Date getYokukaiMDt() {
        return this.yokukaiMDt;
    }

    /**
     * <p>[概 要] 確認決定日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYokukaiMDt 確認決定日時
     */
    public void setYokukaiMDt(Date newYokukaiMDt) {
        this.yokukaiMDt = newYokukaiMDt;
    }

    /**
     * <p>[概 要] 最新確認決定日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新確認決定日時
     */
    public Date getNewestYokukaiMDt() {
        return this.newestYokukaiMDt;
    }

    /**
     * <p>[概 要] 最新確認決定日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestYokukaiMDt 最新確認決定日時
     */
    public void setNewestYokukaiMDt(Date newNewestYokukaiMDt) {
        this.newestYokukaiMDt = newNewestYokukaiMDt;
    }

    /**
     * <p>[概 要] 抑止解除種別CD(発生)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 抑止解除種別CD(発生)
     */
    public int getGenYokukaiSbtCd() {
        return this.genYokukaiSbtCd;
    }

    /**
     * <p>[概 要] 抑止解除種別CD(発生)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenYokukaiSbtCd 抑止解除種別CD(発生)
     */
    public void setGenYokukaiSbtCd(int newGenYokukaiSbtCd) {
        this.genYokukaiSbtCd = newGenYokukaiSbtCd;
    }

    /**
     * <p>[概 要] 抑止解除種別CD(復旧)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 抑止解除種別CD(復旧)
     */
    public int getRestYokukaiSbtCd() {
        return this.restYokukaiSbtCd;
    }

    /**
     * <p>[概 要] 抑止解除種別CD(復旧)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestYokukaiSbtCd 抑止解除種別CD(復旧)
     */
    public void setRestYokukaiSbtCd(int newRestYokukaiSbtCd) {
        this.restYokukaiSbtCd = newRestYokukaiSbtCd;
    }

    /**
     * <p>[概 要] 通信異常マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常マスク中フラグ
     */
    public int getTushincFlg() {
        return this.tushincFlg;
    }

    /**
     * <p>[概 要] 通信異常マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTushincFlg 通信異常マスク中フラグ
     */
    public void setTushincFlg(int newTushincFlg) {
        this.tushincFlg = newTushincFlg;
    }

    /**
     * <p>[概 要] 最新通信異常マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新通信異常マスク中フラグ
     */
    public int getNewestTushincFlg() {
        return this.newestTushincFlg;
    }

    /**
     * <p>[概 要] 最新通信異常マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestTushincFlg 最新通信異常マスク中フラグ
     */
    public void setNewestTushincFlg(int newNewestTushincFlg) {
        this.newestTushincFlg = newNewestTushincFlg;
    }

    /**
     * <p>[概 要] 放電マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電マスク中フラグ
     */
    public int getHoudenFlg() {
        return this.houdenFlg;
    }

    /**
     * <p>[概 要] 放電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHoudenFlg 放電マスク中フラグ
     */
    public void setHoudenFlg(int newHoudenFlg) {
        this.houdenFlg = newHoudenFlg;
    }

    /**
     * <p>[概 要] 最新放電マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新放電マスク中フラグ
     */
    public int getNewestHoudenFlg() {
        return this.newestHoudenFlg;
    }

    /**
     * <p>[概 要] 最新放電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestHoudenFlg 最新放電マスク中フラグ
     */
    public void setNewestHoudenFlg(int newNewestHoudenFlg) {
        this.newestHoudenFlg = newNewestHoudenFlg;
    }

    /**
     * <p>[概 要] B系マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return B系マスク中フラグ
     */
    public int getBkeiFlg() {
        return this.bkeiFlg;
    }

    /**
     * <p>[概 要] B系マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBkeiFlg B系マスク中フラグ
     */
    public void setBkeiFlg(int newBkeiFlg) {
        this.bkeiFlg = newBkeiFlg;
    }

    /**
     * <p>[概 要] 最新B系マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新B系マスク中フラグ
     */
    public int getNewestBkeiFlg() {
        return this.newestBkeiFlg;
    }

    /**
     * <p>[概 要] 最新B系マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestBkeiFlg 最新B系マスク中フラグ
     */
    public void setNewestBkeiFlg(int newNewestBkeiFlg) {
        this.newestBkeiFlg = newNewestBkeiFlg;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ(発生)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ(発生)
     */
    public int getGenSinsetuFlg() {
        return this.genSinsetuFlg;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ(発生)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenSinsetuFlg 新設中試験モードフラグ(発生)
     */
    public void setGenSinsetuFlg(int newGenSinsetuFlg) {
        this.genSinsetuFlg = newGenSinsetuFlg;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ(復旧)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ(復旧)
     */
    public int getRestSinsetuFlg() {
        return this.restSinsetuFlg;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ(復旧)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestSinsetuFlg 新設中試験モードフラグ(復旧)
     */
    public void setRestSinsetuFlg(int newRestSinsetuFlg) {
        this.restSinsetuFlg = newRestSinsetuFlg;
    }

    /**
     * <p>[概 要] 最新新設中試験モードフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新新設中試験モードフラグ
     */
    public int getNewestSinsetuFlg() {
        return this.newestSinsetuFlg;
    }

    /**
     * <p>[概 要] 最新新設中試験モードフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSinsetuFlg 最新新設中試験モードフラグ
     */
    public void setNewestSinsetuFlg(int newNewestSinsetuFlg) {
        this.newestSinsetuFlg = newNewestSinsetuFlg;
    }

    /**
     * <p>[概 要] 対応中フラグ(発生)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応中フラグ(発生)
     */
    public int getGenTaiocyuFlg() {
        return this.genTaiocyuFlg;
    }

    /**
     * <p>[概 要] 対応中フラグ(発生)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW22-0093SI 削除</p>
     * @param newGenTaiocyuFlg 対応中フラグ(発生)
     */
    //public void setGenTaiocyuFlg(int newGenTaiocyuFlg) {
    //    this.genTaiocyuFlg = newGenTaiocyuFlg;
    //}
    
    /**
     * <p>[概 要] 対応中フラグ(発生)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 非同期警報の場合にのみ呼び出されます。</p>
     * <p>[履 歴] CW22-0093SI 追加</p>
     * @param newGenTaiocyuFlg 対応中フラグ(発生)
     */
    public void setGenTaiocyuFlg(int newGenTaiocyuFlg) {

        //自動配信対象の場合、警報キャッシュの「対応中フラグ(発生)」と「自動配信対象フラグ」を設定する
        if (newGenTaiocyuFlg >= 100) {
            //対応中フラグ(発生)を設定する(0:対応前,1:対応中)
            this.genTaiocyuFlg = newGenTaiocyuFlg%100;
            //自動配信対象フラグを設定する(1:自動配信対象)
            //CW22-0271SI 修正開始
            //this.autoPblsTargetFlg = newGenTaiocyuFlg/100;
            this.genAutoPblsTargetFlg = newGenTaiocyuFlg/100;
            //CW22-0271SI 修正終了
        } else if (newGenTaiocyuFlg >= 0 && newGenTaiocyuFlg < 100) {
        //自動配信対象以外の場合、警報キャッシュの「対応中フラグ(発生)」と「自動配信対象フラグ」を設定する
            //対応中フラグ(発生)を設定する
            this.genTaiocyuFlg = newGenTaiocyuFlg;
            //自動配信対象フラグに「0:通常」を設定する
            //CW22-0271SI 修正開始
            //this.autoPblsTargetFlg = 0;
            this.genAutoPblsTargetFlg = 0;
            //CW22-0271SI 修正終了
        }
    }

    /**
     * <p>[概 要] 対応中フラグ(発生)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 初期ロード警報の場合にのみ呼び出されます。</p>
     * <p>[履 歴] CW22-0270SI 追加</p>
     * @param newGenTaiocyuFlg 対応中フラグ(発生)
     */
    public void setGenTaiocyuFlgLoad(int newGenTaiocyuFlg) {

        //自動配信対象の場合、警報キャッシュの「対応中フラグ(発生)」と「自動配信対象フラグ」を設定する
        if (newGenTaiocyuFlg >= 100) {
            //対応中フラグ(発生)を設定する(0:対応前,1:対応中)
            this.genTaiocyuFlg = newGenTaiocyuFlg%100;
            //自動配信対象フラグを設定する(1:自動配信対象)
            //CW22-0271SI 修正開始
            //if (this.autoPblsTargetFlg == NullValueConstants.INT_NULL) {
            //    this.autoPblsTargetFlg = newGenTaiocyuFlg/100;
            //}
            if (this.genAutoPblsTargetFlg == NullValueConstants.INT_NULL) {
                this.genAutoPblsTargetFlg = newGenTaiocyuFlg/100;
            }
            //CW22-0271SI 修正終了
        } else if (newGenTaiocyuFlg >= 0 && newGenTaiocyuFlg < 100) {
        //自動配信対象以外の場合、警報キャッシュの「対応中フラグ(発生)」と「自動配信対象フラグ」を設定する
            //対応中フラグ(発生)を設定する
            this.genTaiocyuFlg = newGenTaiocyuFlg;
            //自動配信対象フラグに「0:通常」を設定する
            //CW22-0271SI 修正開始
            //if (this.autoPblsTargetFlg == NullValueConstants.INT_NULL) {
            //   this.autoPblsTargetFlg = 0;
            //}
            if (this.genAutoPblsTargetFlg == NullValueConstants.INT_NULL) {
                this.genAutoPblsTargetFlg = 0;
            }
            //CW22-0271SI 修正終了
        }
    }

    /**
     * <p>[概 要] 対応中フラグ(復旧)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応中フラグ(復旧)
     */
    public int getRestTaiocyuFlg() {
        return this.restTaiocyuFlg;
    }

    /**
     * <p>[概 要] 対応中フラグ(復旧)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW22-0093SI 削除</p>
     * @param newRestTaiocyuFlg 対応中フラグ(復旧)
     */
    //public void setRestTaiocyuFlg(int newRestTaiocyuFlg) {
    //    this.restTaiocyuFlg = newRestTaiocyuFlg;
    //}
    
    /**
     * <p>[概 要] 対応中フラグ(復旧)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 非同期警報の場合にのみ呼び出されます。</p>
     * <p>[履 歴] CW22-0093SI 追加</p>
     * @param newRestTaiocyuFlg 対応中フラグ(復旧)
     */
    public void setRestTaiocyuFlg(int newRestTaiocyuFlg) {

        //自動配信対象の場合、警報キャッシュの「対応中フラグ(復旧)」と「自動配信対象フラグ」を設定する
        if (newRestTaiocyuFlg >= 100) {
            //対応中フラグ(復旧)を設定する(0:対応前,1:対応中)
            this.restTaiocyuFlg = newRestTaiocyuFlg%100;
            //自動配信対象フラグを設定する(1:自動配信対象)
            //CW22-0271SI 修正開始
            //this.autoPblsTargetFlg = newRestTaiocyuFlg/100;
            this.restAutoPblsTargetFlg = newRestTaiocyuFlg/100;
            //CW22-0271SI 修正終了
            
        } else if (newRestTaiocyuFlg >= 0 && newRestTaiocyuFlg < 100) {
        //自動配信対象以外の場合、警報キャッシュの「対応中フラグ(復旧)」と「自動配信対象フラグ」を設定する
            //対応中フラグ(復旧)を設定する
            this.restTaiocyuFlg = newRestTaiocyuFlg;
            //自動配信対象フラグに「0:通常」を設定する
            //CW22-0271SI 修正開始
            //this.autoPblsTargetFlg = 0;
            this.restAutoPblsTargetFlg = 0;
            //CW22-0271SI 修正終了
        }
    }

    /**
     * <p>[概 要] 対応中フラグ(復旧)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 初期ロード警報の場合にのみ呼び出されます。</p>
     * <p>[履 歴] CW22-0270SI 追加</p>
     * @param newRestTaiocyuFlg 対応中フラグ(復旧)
     */
    public void setRestTaiocyuFlgLoad(int newRestTaiocyuFlg) {

        //自動配信対象の場合、警報キャッシュの「対応中フラグ(復旧)」と「自動配信対象フラグ」を設定する
        if (newRestTaiocyuFlg >= 100) {
            //対応中フラグ(復旧)を設定する(0:対応前,1:対応中)
            this.restTaiocyuFlg = newRestTaiocyuFlg%100;
            //自動配信対象フラグを設定する(1:自動配信対象)
            //CW22-0271SI 修正開始
            //if (this.autoPblsTargetFlg == NullValueConstants.INT_NULL) {
            //    this.autoPblsTargetFlg = newRestTaiocyuFlg/100;
            //}
            if (this.restAutoPblsTargetFlg == NullValueConstants.INT_NULL) {
                this.restAutoPblsTargetFlg = newRestTaiocyuFlg/100;
            }
            //CW22-0271SI 修正終了
        } else if (newRestTaiocyuFlg >= 0 && newRestTaiocyuFlg < 100) {
        //自動配信対象以外の場合、警報キャッシュの「対応中フラグ(復旧)」と「自動配信対象フラグ」を設定する
            //対応中フラグ(復旧)を設定する
            this.restTaiocyuFlg = newRestTaiocyuFlg;
            //自動配信対象フラグに「0:通常」を設定する
            //CW22-0271SI 修正開始
            //if (this.autoPblsTargetFlg == NullValueConstants.INT_NULL) {
            //    this.autoPblsTargetFlg = 0;
            //}
            if (this.restAutoPblsTargetFlg == NullValueConstants.INT_NULL) {
                this.restAutoPblsTargetFlg = 0;
            }
            //CW22-0271SI 修正終了
        }
    }

    /**
     * <p>[概 要] 最新対応中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新対応中フラグ
     */
    public int getNewestTaiocyuFlg() {
        return this.newestTaiocyuFlg;
    }

    /**
     * <p>[概 要] 最新対応中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-25 削除</p>
     * @param newNewestTaiocyuFlg 最新対応中フラグ
     */
    //public void setNewestTaiocyuFlg(int newNewestTaiocyuFlg) {
    //    this.newestTaiocyuFlg = newNewestTaiocyuFlg;
    //}

    /**
     * <p>[概 要] 最新対応中フラグと自動配信対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-25 追加</p>
     * @param taiocyuFlg 対応中フラグ
     */
    public void setNewestTaiocyuFlg(int taiocyuFlg) {

        //自動配信対象の場合、警報キャッシュの「最新対応中フラグ」と「自動配信対象フラグ」を設定する
        if (taiocyuFlg >= 100) {
            //最新対応中フラグを設定する(0:対応前,1:対応中)
            this.newestTaiocyuFlg = taiocyuFlg%100;
            //自動配信対象フラグを設定する(1:自動配信対象)
            //CW22-0270SI 修正開始
            //this.autoPblsTargetFlg = taiocyuFlg/100;
            //CW22-0271SI 削除開始
            //if (this.autoPblsTargetFlg == NullValueConstants.INT_NULL) {
            //    this.autoPblsTargetFlg = taiocyuFlg/100;
            //}
            //CW22-0271SI 削除終了
            //CW22-0270SI 修正終了
        } else if (taiocyuFlg >= 0 && taiocyuFlg < 100) {
        //自動配信対象以外の場合、警報キャッシュの「最新対応中フラグ」と「自動配信対象フラグ」を設定する
            //最新対応中フラグを設定する
            this.newestTaiocyuFlg = taiocyuFlg;
            //自動配信対象フラグに「0:通常」を設定する
            //CW22-0270SI 修正開始
            //this.autoPblsTargetFlg = 0;
            //CW22-0271SI 削除開始
            //if (this.autoPblsTargetFlg == NullValueConstants.INT_NULL) {
            //    this.autoPblsTargetFlg = 0;
            //}
            //CW22-0271SI 削除終了
            //CW22-0270SI 修正終了
        }
    }

    /**
     * <p>[概 要] 自動配信対象フラグ(発生)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-25 追加
     *            CW22-0270SI 修正</p>
     * @return 自動配信対象フラグ
     */
    //CW22-0271SI 修正開始
    //public int getAutoPblsTargetFlg() {
    //    return autoPblsTargetFlg;
    //}
    public int getGenAutoPblsTargetFlg() {
        return genAutoPblsTargetFlg;
    }
    //CW22-0271SI 修正終了
    /**
     * <p>[概 要] 自動配信対象フラグ(復旧)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW22-0270SI 追加</p>
     * @return 自動配信対象フラグ
     */

    public int getRestAutoPblsTargetFlg() {
        return restAutoPblsTargetFlg;
    }
    //CW22-0271SI 修正終了

    /**
     * <p>[概 要] 遠隔試験中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔試験中フラグ
     */
    public int getEnsikenFlg() {
        return this.ensikenFlg;
    }

    /**
     * <p>[概 要] 遠隔試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnsikenFlg 遠隔試験中フラグ
     */
    public void setEnsikenFlg(int newEnsikenFlg) {
        this.ensikenFlg = newEnsikenFlg;
    }

    /**
     * <p>[概 要] 最新遠隔試験中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新遠隔試験中フラグ
     */
    public int getNewestEnsikenFlg() {
        return this.newestEnsikenFlg;
    }

    /**
     * <p>[概 要] 最新遠隔試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestEnsikenFlg 最新遠隔試験中フラグ
     */
    public void setNewestEnsikenFlg(int newNewestEnsikenFlg) {
        this.newestEnsikenFlg = newNewestEnsikenFlg;
    }

    /**
     * <p>[概 要] 多発警報マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 多発警報マスク中フラグ
     */
    public int getManyMaskFlg() {
        return this.manyMaskFlg;
    }

    /**
     * <p>[概 要] 多発警報マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newManyMaskFlg 多発警報マスク中フラグ
     */
    public void setManyMaskFlg(int newManyMaskFlg) {
        this.manyMaskFlg = newManyMaskFlg;
    }

    /**
     * <p>[概 要] 最新多発警報マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新多発警報マスク中フラグ
     */
    public int getNewestManyMaskFlg() {
        return this.newestManyMaskFlg;
    }

    /**
     * <p>[概 要] 最新多発警報マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestManyMaskFlg 最新多発警報マスク中フラグ
     */
    public void setNewestManyMaskFlg(int newNewestManyMaskFlg) {
        this.newestManyMaskFlg = newNewestManyMaskFlg;
    }

    /**
     * <p>[概 要] 診断情報採取状態フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0144 PT2 対応により追加。</p>
     * @return 診断情報採取状態フラグ
     */
    public int getShindanStateFlg() {
        return this.shindanStateFlg;
    }

    /**
     * <p>[概 要] 診断情報採取状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0144 PT2 対応により追加。</p>
     * @param newShindanStateFlg 診断情報採取状態フラグ
     */
    public void setShindanStateFlg(int newShindanStateFlg) {
        this.shindanStateFlg = newShindanStateFlg;
    }

    /**
     * <p>[概 要] 設定値識別CD1を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別CD1
     */
    public int getSetteisbtCd1() {
        return this.setteisbtCd1;
    }

    /**
     * <p>[概 要] 設定値識別CD1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtCd1 設定値識別CD1
     */
    public void setSetteisbtCd1(int newSetteisbtCd1) {
        this.setteisbtCd1 = newSetteisbtCd1;
    }

    /**
     * <p>[概 要] 最新設定値識別CD1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新設定値識別CD1
     */
    public int getNewestSetteisbtCd1() {
        return this.newestSetteisbtCd1;
    }

    /**
     * <p>[概 要] 最新設定値識別CD1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSetteisbtCd1 最新設定値識別CD1
     */
    public void setNewestSetteisbtCd1(int newNewestSetteisbtCd1) {
        this.newestSetteisbtCd1 = newNewestSetteisbtCd1;
    }

    /**
     * <p>[概 要] 時間しきい値1設定値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値1設定値
     */
    public int getTm1Value() {
        return this.tm1Value;
    }

    /**
     * <p>[概 要] 時間しきい値1設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1Value 時間しきい値1設定値
     */
    public void setTm1Value(int newTm1Value) {
        this.tm1Value = newTm1Value;
    }

    /**
     * <p>[概 要] 最新時間しきい値1設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新時間しきい値1設定値
     */
    public int getNewestTm1Value() {
        return this.newestTm1Value;
    }

    /**
     * <p>[概 要] 最新時間しきい値1設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestTm1Value 最新時間しきい値1設定値
     */
    public void setNewestTm1Value(int newNewestTm1Value) {
        this.newestTm1Value = newNewestTm1Value;
    }

    /**
     * <p>[概 要] 設定値識別CD2を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別CD2
     */
    public int getSetteisbtCd2() {
        return this.setteisbtCd2;
    }

    /**
     * <p>[概 要] 設定値識別CD2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtCd2 設定値識別CD2
     */
    public void setSetteisbtCd2(int newSetteisbtCd2) {
        this.setteisbtCd2 = newSetteisbtCd2;
    }

    /**
     * <p>[概 要] 最新設定値識別CD2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新設定値識別CD2
     */
    public int getNewestSetteisbtCd2() {
        return this.newestSetteisbtCd2;
    }

    /**
     * <p>[概 要] 最新設定値識別CD2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSetteisbtCd2 最新設定値識別CD2
     */
    public void setNewestSetteisbtCd2(int newNewestSetteisbtCd2) {
        this.newestSetteisbtCd2 = newNewestSetteisbtCd2;
    }

    /**
     * <p>[概 要] 時間しきい値2設定値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値2設定値
     */
    public int getTm2Value() {
        return this.tm2Value;
    }

    /**
     * <p>[概 要] 時間しきい値2設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2Value 時間しきい値2設定値
     */
    public void setTm2Value(int newTm2Value) {
        this.tm2Value = newTm2Value;
    }

    /**
     * <p>[概 要] 最新時間しきい値2設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新時間しきい値2設定値
     */
    public int getNewestTm2Value() {
        return this.newestTm2Value;
    }

    /**
     * <p>[概 要] 最新時間しきい値2設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestTm2Value 最新時間しきい値2設定値
     */
    public void setNewestTm2Value(int newNewestTm2Value) {
        this.newestTm2Value = newNewestTm2Value;
    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return this.sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        this.sotiId = newSotiId;
    }

    /**
     * <p>[概 要] この警報情報に紐付く発生計測値情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この警報情報に紐付く発生計測値情報
     */
    public List getGenMeasValInfoList() {
        return this.genMeasValInfoList;
    }

    /**
     * <p>[概 要] この警報情報に紐付く復旧計測値情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この警報情報に紐付く復旧計測値情報
     */
    public List getRestMeasValInfoList() {
        return this.restMeasValInfoList;
    }

    /**
     * <p>[概 要] この警報が発生かを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true:発生 false:発生以外
     */
    public boolean isGenerating() {
        return this.getGenRestDisting() == GenRestDistingConstants.GENERATING;
    }

    /**
     * <p>[概 要] この警報が復旧かを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true:復旧 false:復旧以外
     */
    public boolean isRestoration() {
        return this.getGenRestDisting() == GenRestDistingConstants.RESTORATION;
    }

    /**
     * <p>[概 要] この警報が発生･復旧かを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true:発生･復旧 false:発生･復旧以外
     */
    public boolean isGenAndRest() {
        return this.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST;
    }

    /**
     * <p>[概 要] この警報が警報確認一覧、警報確認詳細画面に表示する警報かを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true:表示する false:表示しない
     */
    public boolean isDispConfirmAlarm() {
        // 表示する発生警報、または表示する復旧警報ならtrue
        return this.getGenConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES
                || this.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES;
    }

    /**
     * <p>[概 要] この警報が発生系画面に表示する警報かを判定します。</p>
     * <p>[詳 細] この警報が故障発生状況画面、停電発生状況画面、通信発生状況画面に表示する警報かを表します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true:表示する false:表示しない
     */
    public boolean isDispUdgenAlarm() {
        // 簡易RE識別がM系、かつ発生中画面表示フラグが表示ならtrue
        return this.getMbFlg() == MbFlgConstants.M
                && this.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES;
    }

    /**
     * <p>[概 要] この警報がB系警報発生状況画面に表示する警報かを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true:表示する false:表示しない
     */
    public boolean isDispBkupAlarm() {
        // 簡易RE識別がB系、かつ発生中画面表示フラグが表示ならtrue
        return this.getMbFlg() == MbFlgConstants.BKUPRE
                && this.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES;
    }

    /**
     * <p>[概 要] この警報がビル状況画面に表示する警報かを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true:表示する false:表示しない
     */
    public boolean isDispBillAlarm() {
        // 発生中画面表示フラグが表示ならtrue
        return this.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES;
    }
    
    
    /**
     * <p>[概 要] 発生中警報フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-27 追加</p>
     * @return 発生中警報フラグ
     */
    public int getUdgenAlarmFlg() {
        return udgenAlarmFlg;
    }
    
    /**
     * <p>[概 要] 発生中警報フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-27 追加</p>
     * @param newUdgenAlarmFlg 最新発生中警報フラグ
     */
    public void setUdgenAlarmFlg(int newUdgenAlarmFlg) {
        udgenAlarmFlg = newUdgenAlarmFlg;
    }

    /**
     * <p>[概 要] 装置特異情報有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/12 v3_2-365 新規。</p>
     * @return 装置特異情報有無フラグ
     */
    public int getSotiTokuInfoFlg() {
        return sotitokuinfoFlg;
    }

    /**
     * <p>[概 要] 装置特異情報有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/12 v3_2-365 新規。</p>
     * @param newSotitokuinfoFlg 装置特異情報有無フラグ
     */
    public void setSotiTokuInfoFlg(int newSotitokuinfoFlg) {
        sotitokuinfoFlg = newSotitokuinfoFlg;
    }

    /**
     * <p>[概 要] 警報特異情報有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/12 v3_2-365 新規。</p>
     * @return 警報特異情報有無フラグ
     */
    public int getKeihoTokuInfoFlg() {
        return keihotokuinfoFlg;
    }

    /**
     * <p>[概 要] 警報特異情報有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/12 v3_2-365 新規。</p>
     * @param newKeihotokuinfoFlg 警報特異情報有無フラグ
     */
    public void setKeihoTokuInfoFlg(int newKeihotokuinfoFlg) {
        keihotokuinfoFlg = newKeihotokuinfoFlg;
    }
    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // 発生警報ID
        sb.append("genId = ");
        sb.append(genId);
        // 復旧警報ID
        sb.append(", restId = ");
        sb.append(restId);
        // M系･簡易RE識別フラグ
        sb.append(", mbFlg = ");
        sb.append(mbFlg);
        // 発生･復旧識別
        sb.append(", genRestDisting = ");
        sb.append(genRestDisting);
        // 警報内容CD
        sb.append(", keihouCd = ");
        sb.append(keihouCd);
        // 警報内容名称
        sb.append(", keihouNm = ");
        sb.append(keihouNm);
        // 最新警報内容名称
        sb.append(", newestKeihouNm = ");
        sb.append(newestKeihouNm);
        // 地気端子種別CD
        sb.append(", tikitansisbtCd = ");
        sb.append(tikitansisbtCd);
        // 警報種別CD
        sb.append(", keihousbtCd = ");
        sb.append(keihousbtCd);
        // 警報種別名称
        sb.append(", keihousbtNm = ");
        sb.append(keihousbtNm);
        // 最新警報種別名称
        sb.append(", newestKeihousbtNm = ");
        sb.append(newestKeihousbtNm);
        // 警報識別CD
        sb.append(", keihoSibtCd = ");
        sb.append(keihoSibtCd);
        // 警報識別詳細CD
        sb.append(", keihoSistCd = ");
        sb.append(keihoSistCd);
        // 対応分類CD
        sb.append(", taioubunruiCd = ");
        sb.append(taioubunruiCd);
        // CWK2-0044MA 追加開始
        // 最新対応分類CD
        sb.append(", newestTaioubunruiCd = ");
        sb.append(newestTaioubunruiCd);
        // CWK2-0044MA 追加終了
        // 対応分類名称
        sb.append(", taioubunruiNm = ");
        sb.append(taioubunruiNm);
        // 最新対応分類名称
        sb.append(", newestTaioubunruiNm = ");
        sb.append(newestTaioubunruiNm);
        // 共有フラグ
        sb.append(", kyoyuFlg = ");
        sb.append(kyoyuFlg);
        // CWK2-0044MA 追加開始
        // 最新共有フラグ
        sb.append(", newestKyoyuFlg = ");
        sb.append(newestKyoyuFlg);
        // CWK2-0044MA 追加終了
        // 設備I/F種別
        sb.append(", sotiIfCd = ");
        sb.append(sotiIfCd);
        // 警報発生日時
        sb.append(", alarmGenDt = ");
        sb.append(alarmGenDt);
        // 警報日時識別(発生)
        sb.append(", genKeihoDtSbt = ");
        sb.append(genKeihoDtSbt);
        // 未確認画面表示フラグ(発生)
        sb.append(", genConfirmDispFlg = ");
        sb.append(genConfirmDispFlg);
        // 確認画面表示フラグ(発生)
        sb.append(", genKeihoKakuninFlg = ");
        sb.append(genKeihoKakuninFlg);
        // 配信対象区分(発生)
        sb.append(", genMikakuFlg = ");
        sb.append(genMikakuFlg);
        // 発生中画面表示フラグ
        sb.append(", udgenScrDispFlg = ");
        sb.append(udgenScrDispFlg);
        // 診断グループ識別(発生)
        sb.append(", genShindanG = ");
        sb.append(genShindanG);
        // 警報確認フラグ(発生)
        sb.append(", genConfirmedFlg = ");
        sb.append(genConfirmedFlg);
        // 警報復旧日時
        sb.append(", alarmRestDt = ");
        sb.append(alarmRestDt);
        // 警報日時識別(復旧)
        sb.append(", restKeihoDtSbt = ");
        sb.append(restKeihoDtSbt);
        // 未確認画面表示フラグ(復旧)
        sb.append(", restConfirmDispFlg = ");
        sb.append(restConfirmDispFlg);
        // 確認画面表示フラグ(復旧)
        sb.append(", restKeihoKakuninFlg = ");
        sb.append(restKeihoKakuninFlg);
        // 配信対象区分(復旧)
        sb.append(", restMikakuFlg = ");
        sb.append(restMikakuFlg);
        // 診断グループ識別(復旧)
        sb.append(", restShindanG = ");
        sb.append(restShindanG);
        // 警報確認フラグ(復旧)
        sb.append(", restConfirmedFlg = ");
        sb.append(restConfirmedFlg);
        // RE試験中フラグ(発生)
        sb.append(", genResikenFlg = ");
        sb.append(genResikenFlg);
        // RE試験中フラグ(復旧)
        sb.append(", restResikenFlg = ");
        sb.append(restResikenFlg);
        // 最新RE試験中フラグ
        sb.append(", newestResikenFlg = ");
        sb.append(newestResikenFlg);
        // 停電マスク中フラグ
        sb.append(", tidenmskcFlg = ");
        sb.append(tidenmskcFlg);
        // 最新停電マスク中フラグ
        sb.append(", newestTidenmskcFlg = ");
        sb.append(newestTidenmskcFlg);
        // 警報マスク中フラグ
        sb.append(", keihoMskcFlg = ");
        sb.append(keihoMskcFlg);
        // 最新警報マスク中フラグ
        sb.append(", newestKeihoMskcFlg = ");
        sb.append(newestKeihoMskcFlg);
        // 確認決定日時
        sb.append(", yokukaiMDt = ");
        sb.append(yokukaiMDt);
        // 最新確認決定日時
        sb.append(", newestYokukaiMDt = ");
        sb.append(newestYokukaiMDt);
        // 抑止解除種別CD(発生)
        sb.append(", genYokukaiSbtCd = ");
        sb.append(genYokukaiSbtCd);
        // 抑止解除種別CD(復旧)
        sb.append(", restYokukaiSbtCd = ");
        sb.append(restYokukaiSbtCd);
        // 装置試験中フラグ(発生)
        sb.append(", genSikenFlg = ");
        sb.append(genSikenFlg);
        // 装置試験中フラグ(復旧)
        sb.append(", restSikenFlg = ");
        sb.append(restSikenFlg);
        // 最新装置試験中フラグ
        sb.append(", newestSikenFlg = ");
        sb.append(newestSikenFlg);
        // 通信異常マスク中フラグ
        sb.append(", tushincFlg = ");
        sb.append(tushincFlg);
        // 最新通信異常マスク中フラグ
        sb.append(", newestTushincFlg = ");
        sb.append(newestTushincFlg);
        // 放電マスク中フラグ
        sb.append(", houdenFlg = ");
        sb.append(houdenFlg);
        // 最新放電マスク中フラグ
        sb.append(", newestHoudenFlg = ");
        sb.append(newestHoudenFlg);
        // B系マスク中フラグ称
        sb.append(", bkeiFlg = ");
        sb.append(bkeiFlg);
        // 最新B系マスク中フラグ称
        sb.append(", newestBkeiFlg = ");
        sb.append(newestBkeiFlg);
        // 新設中試験モードフラグ(発生)
        sb.append(", genSinsetuFlg = ");
        sb.append(genSinsetuFlg);
        // 新設中試験モードフラグ(復旧)
        sb.append(", restSinsetuFlg = ");
        sb.append(restSinsetuFlg);
        // 最新新設中試験モードフラグ
        sb.append(", newestSinsetuFlg = ");
        sb.append(newestSinsetuFlg);
        // 対応中フラグ(発生)
        sb.append(", genTaiocyuFlg = ");
        sb.append(genTaiocyuFlg);
        // 対応中フラグ(復旧)
        sb.append(", restTaiocyuFlg = ");
        sb.append(restTaiocyuFlg);
        // 最新対応中フラグ
        sb.append(", newestTaiocyuFlg = ");
        sb.append(newestTaiocyuFlg);
        //CW22-271SI 修正開始
        //v2_2-25 追加開始
        // 自動配信対象フラグ(発生)
        //sb.append(", autoPblsTargetFlg = ");
        //sb.append(autoPblsTargetFlg);
        //v2_2-25 追加終了
        sb.append(", genAutoPblsTargetFlg = ");
        sb.append(genAutoPblsTargetFlg);
        // 自動配信対象フラグ(復旧)
        sb.append(", restAutoPblsTargetFlg = ");
        sb.append(restAutoPblsTargetFlg);
        //CW22-271SI 修正終了
        // 遠隔試験中フラグ
        sb.append(", ensikenFlg = ");
        sb.append(ensikenFlg);
        // 最新遠隔試験中フラグ
        sb.append(", newestEnsikenFlg = ");
        sb.append(newestEnsikenFlg);
        // 多発警報マスク中フラグ
        sb.append(", manyMaskFlg = ");
        sb.append(manyMaskFlg);
        // 最新多発警報マスク中フラグ
        sb.append(", newestManyMaskFlg = ");
        sb.append(newestManyMaskFlg);
        // CWK2-0144 PT2 追加開始
        // 診断情報採取状態フラグ
        sb.append(", shindanStateFlg = ");
        sb.append(shindanStateFlg);
        // CWK2-0144 PT2 追加終了
        // 設定値識別CD1
        sb.append(", setteisbtCd1 = ");
        sb.append(setteisbtCd1);
        // 最新設定値識別CD1
        sb.append(", newestSetteisbtCd1 = ");
        sb.append(newestSetteisbtCd1);
        // 時間しきい値1設定値
        sb.append(", tm1Value = ");
        sb.append(tm1Value);
        // 最新時間しきい値1設定値
        sb.append(", newestTm1Value = ");
        sb.append(newestTm1Value);
        // 設定値識別CD2
        sb.append(", setteisbtCd2 = ");
        sb.append(setteisbtCd2);
        // 最新設定値識別CD2
        sb.append(", newestSetteisbtCd2 = ");
        sb.append(newestSetteisbtCd2);
        // 時間しきい値2設定値
        sb.append(", tm2Value = ");
        sb.append(tm2Value);
        // 最新時間しきい値2設定値
        sb.append(", newestTm2Value = ");
        sb.append(newestTm2Value);
        // 監視装置ID
        sb.append(", sotiId = ");
        sb.append(sotiId);
        // 設置フロアCD
        sb.append(", floorCd = ");
        sb.append(floorCd);
        // CWK2-0044MA 追加開始
        // 最新設置フロアCD
        sb.append(", newestFloorCd = ");
        sb.append(newestFloorCd);
        // CWK2-0044MA 追加終了
        // 設置フロア名称
        sb.append(", floorNm = ");
        sb.append(floorNm);
        // 最新設置フロア名称
        sb.append(", newestFloorNm = ");
        sb.append(newestFloorNm);
        // M系異常中フラグ
        sb.append(", mTroublecFlg = ");
        sb.append(mTroublecFlg);
        // 最新M系異常中フラグ
        sb.append(", newestMTroublecFlg = ");
        sb.append(newestMTroublecFlg);
        // 機器品名CD
        sb.append(", kikiCd = ");
        sb.append(kikiCd);
        // 監視装置名称(共有)
        sb.append(", sotNm1 = ");
        sb.append(sotNm1);
        // 最新監視装置名称(共有)
        sb.append(", newestSotNm1 = ");
        sb.append(newestSotNm1);
        // 監視装置名称(個別)
        sb.append(", sotNm2 = ");
        sb.append(sotNm2);
        // 最新監視装置名称(個別)
        sb.append(", newestSotNm2 = ");
        sb.append(newestSotNm2);
        // 号器
        sb.append(", goki = ");
        sb.append(goki);
        // 最新号器
        sb.append(", newestGoki = ");
        sb.append(newestGoki);
        // ユニット台数
        sb.append(", unitSu = ");
        sb.append(unitSu);
        // 最新ユニット台数
        sb.append(", newestUnitSu = ");
        sb.append(newestUnitSu);
        // 監視設備資産管理会社CD
        sb.append(", sSisnkaiCd = ");
        sb.append(sSisnkaiCd);
        // 監視設備資産管理会社名称
        sb.append(", sSisnkaiNm = ");
        sb.append(sSisnkaiNm);
        // 最新監視設備資産管理会社名称
        sb.append(", newestSSisnkaiNm = ");
        sb.append(newestSSisnkaiNm);
        // 資産管理事業所CD
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        // 資産管理事業所名称
        sb.append(", sisnjgshNm = ");
        sb.append(sisnjgshNm);
        // 最新資産管理事業所名称
        sb.append(", newestSisnjgshNm = ");
        sb.append(newestSisnjgshNm);
        //v2_2-27 追加開始
        // 発生中警報フラグ
        sb.append(", udgenAlarmFlg = ");
        sb.append(udgenAlarmFlg);
        //v2_2-27 追加終了
        //v3_2-365 追加開始
        sb.append(", sotitokuinfoFlg = ");
        sb.append(sotitokuinfoFlg);
        sb.append(", keihotokuinfoFlg = ");
        sb.append(keihotokuinfoFlg);
        //v3_2-365 追加終了
        // この警報情報に紐付く発生計測値情報
        sb.append(", genMeasValInfoList = {");
        for (int i = 0; i < genMeasValInfoList.size(); i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(genMeasValInfoList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");
        // この警報情報に紐付く復旧計測値情報
        sb.append(", restMeasValInfoList = {");
        for (int i = 0; i < restMeasValInfoList.size(); i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(restMeasValInfoList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: AlarmInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */