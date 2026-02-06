package jp.co.ntt_f.ops.message.cs.common;

import java.util.List;
import java.util.ArrayList;
import java.sql.Timestamp;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0257PT2 行追加
import jp.co.ntt_f.ops.common.constants.ManyMaskFlgConstants;

/**
 * <p>[概 要] 警報情報の格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/7/6 CWK2-0257PT2 対応。
 *            2007/12/12 v3_2-365 変更</p>
 * <p>Copyright(c) 2005, 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/7/6 戸谷 孝太郎 CWK2-0257PT2 バグ修正
 * @author 2007/12/12 方 頴慧 v3_2-365 変更
 * @see IEquipInfoBO
 */
public final class AlarmDetailBO implements IEquipInfoBO, IAlarmDetailBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmDetailBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 発生警報IDです。
     */
    private long genId = NullValueConstants.LONG_NULL;

    /**
     * 復旧警報IDです。
     */
    private long recvId = NullValueConstants.LONG_NULL;

    /**
     * 警報発生･復旧日時です。
     */
    private Timestamp khafuDt;

    /**
     * 発生･復旧フラグです。
     */
    private int heHuFlg = NullValueConstants.INT_NULL;

    /**
     * M系･簡易RE識別フラグです。
     */
    private int mbFlg = NullValueConstants.INT_NULL;

    /**
     * 警報確認フラグです。
     */
    private int keihoKakuninFlg = NullValueConstants.INT_NULL;

    /**
     * 配信対象区分です。
     */
    private int mikakuFlg = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 監視装置名称(共有)です。
     */
    private String sotNm1;

    /**
     * 監視装置名称(個別)です。
     */
    private String sotNm2;

    /**
     * 監視設備資産管理会社CDです。
     */
    private int sSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 監視設備資産管理会社名称です。
     */
    private String sSisnkaiNm;

    /**
     * 資産管理事業所CDです。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業所名称です。
     */
    private String sisnjgshNm;

    /**
     * 機器品名CDです。
     */
    private long kikiCd = NullValueConstants.LONG_NULL;

    /**
     * RE試験中フラグです。
     */
    private int resikenFlg = NullValueConstants.INT_NULL;

    /**
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * 設備I/F種別です。
     */
    private int sotiIfCd = NullValueConstants.INT_NULL;

    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;

    /**
     * ユニット数です。
     */
    private int unitSu = NullValueConstants.INT_NULL;

    /**
     * 警報日時識別です。
     */
    private int keihodtSbt = NullValueConstants.INT_NULL;

    /**
     * 警報識別CDです。
     */
    private int keihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 警報識別詳細CDです。
     */
    private int keihoSistCd = NullValueConstants.INT_NULL;

    /**
     * 警報種別CDです。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNm;

    /**
     * 共有フラグです。
     */
    private int kyoyuFlg = NullValueConstants.INT_NULL;

    /**
     * 警報内容CDです。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * 警報内容名称です。
     */
    private String keihouNm;

    /**
     * 対応分類CDです。
     */
    private int taioubunruiCd = NullValueConstants.INT_NULL;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNm;

    /**
     * 対応中フラグです。
     */
    private int taiocyuFlg = NullValueConstants.INT_NULL;

    /**
     * 装置試験中フラグです。
     */
    private int sikenFlg = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグです。
     */
    private int sinsetuFlg = NullValueConstants.INT_NULL;

    /**
     * 警報マスク中フラグです。
     */
    private int keihoMskcFlg = NullValueConstants.INT_NULL;

    /**
     * 停電マスク中フラグです。
     */
    private int tidenmskcFlg = NullValueConstants.INT_NULL;

    /**
     * 放電マスク中フラグです。
     */
    private int houdenFlg = NullValueConstants.INT_NULL;

    /**
     * 遠隔試験中フラグです。
     */
    private int ensikenFlg = NullValueConstants.INT_NULL;

    /**
     * 通信異常マスク中フラグです。
     */
    private int tushincFlg = NullValueConstants.INT_NULL;

    /**
     * B系マスク中フラグです。
     */
    private int bkeiFlg = NullValueConstants.INT_NULL;

    /**
     * 業拡用組織フラグです。
     */
    private int gykFlg = NullValueConstants.INT_NULL;

    /**
     * 地気端子種別CDです。
     */
    private int tikitansisbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報計測値グループIDです。
     */
    private long keisokuGid = NullValueConstants.LONG_NULL;

    /**
     * 多発警報マスク中フラグです。
     */
    // CWK2-0257PT2 修正開始
    //private int manyMaskFlg = NullValueConstants.INT_NULL;
    private int manyMaskFlg = ManyMaskFlgConstants.NOT_MANY_MASK;
    // CWK2-0257PT2 修正終了

    /**
     * 診断グループ識別です。
     */
    private String shindanG;

    /**
     * 抑止解除種別CDです。
     */
    private int yokukaisbtCd = NullValueConstants.INT_NULL;

    /**
     * M系異常中フラグです。
     */
    private int mTroublecFlg = NullValueConstants.INT_NULL;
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
     * 警報計測値格納リストです。
     */
    private List measList = new ArrayList();

    /**
     * 時間しきい値格納リストです。
     */
    private List timeThresholdList = new ArrayList();


    /**
     * <p>[概 要] 発生警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報ID
     */
    public long getGenId() {
        return genId;
    }

    /**
     * <p>[概 要] 発生警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenId 発生警報ID
     */
    public void setGenId(long newGenId) {
        genId = newGenId;
    }

    /**
     * <p>[概 要] 復旧警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧警報ID
     */
    public long getRecvId() {
        return recvId;
    }

    /**
     * <p>[概 要] 復旧警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecvId 復旧警報ID
     */
    public void setRecvId(long newRecvId) {
        recvId = newRecvId;
    }

    /**
     * <p>[概 要] 警報発生･復旧日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生･復旧日時
     */
    public Timestamp getKhafuDt() {
        return khafuDt;
    }

    /**
     * <p>[概 要] 警報発生･復旧日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKhafuDt 警報発生･復旧日時
     */
    public void setKhafuDt(Timestamp newKhafuDt) {
        khafuDt = newKhafuDt;
    }

    /**
     * <p>[概 要] 発生･復旧フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生･復旧フラグ
     */
    public int getHeHuFlg() {
        return heHuFlg;
    }

    /**
     * <p>[概 要] 発生･復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHeHuFlg 発生･復旧フラグ
     */
    public void setHeHuFlg(int newHeHuFlg) {
        heHuFlg = newHeHuFlg;
    }

    /**
     * <p>[概 要] M系･簡易RE識別フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return M系･簡易RE識別フラグ
     */
    public int getMbFlg() {
        return mbFlg;
    }

    /**
     * <p>[概 要] M系･簡易RE識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMbFlg M系･簡易RE識別フラグ
     */
    public void setMbFlg(int newMbFlg) {
        mbFlg = newMbFlg;
    }

    /**
     * <p>[概 要] 警報確認フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報確認フラグ
     */
    public int getKeihoKakuninFlg() {
        return keihoKakuninFlg;
    }

    /**
     * <p>[概 要] 警報確認フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoKakuninFlg 警報確認フラグ
     */
    public void setKeihoKakuninFlg(int newKeihoKakuninFlg) {
        keihoKakuninFlg = newKeihoKakuninFlg;
    }

    /**
     * <p>[概 要] 配信対象区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 配信対象区分
     */
    public int getMikakuFlg() {
        return mikakuFlg;
    }

    /**
     * <p>[概 要] 配信対象区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMikakuFlg 配信対象区分
     */
    public void setMikakuFlg(int newMikakuFlg) {
        mikakuFlg = newMikakuFlg;
    }

    /**
     * <p>[概 要] 監視装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 監視装置名称(共有)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称(共有)
     */
    public String getSotNm1() {
        return sotNm1;
    }

    /**
     * <p>[概 要] 監視装置名称(共有)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm1 監視装置名称(共有)
     */
    public void setSotNm1(String newSotNm1) {
        sotNm1 = newSotNm1;
    }

    /**
     * <p>[概 要] 監視装置名称(個別)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称(個別)
     */
    public String getSotNm2() {
        return sotNm2;
    }

    /**
     * <p>[概 要] 監視装置名称(個別)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm2 監視装置名称(個別)
     */
    public void setSotNm2(String newSotNm2) {
        sotNm2 = newSotNm2;
    }

    /**
     * <p>[概 要] 監視設備資産管理会社CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視設備資産管理会社CD
     */
    public int getSSisnkaiCd() {
        return sSisnkaiCd;
    }

    /**
     * <p>[概 要] 監視設備資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSSisnkaiCd 監視設備資産管理会社CD
     */
    public void setSSisnkaiCd(int newSSisnkaiCd) {
        sSisnkaiCd = newSSisnkaiCd;
    }

    /**
     * <p>[概 要] 監視設備資産管理会社名称を取得します。</p>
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
     * @param newSSisnkaiNm 監視設備資産管理会社名称
     */
    public void setSSisnkaiNm(String newSSisnkaiNm) {
        sSisnkaiNm = newSSisnkaiNm;
    }

    /**
     * <p>[概 要] 資産管理事業所CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所CD
     */
    public int getSisnjgshCd() {
        return sisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所CD
     */
    public void setSisnjgshCd(int newSisnjgshCd) {
        sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所名称
     */
    public String getSisnjgshNm() {
        return sisnjgshNm;
    }

    /**
     * <p>[概 要] 資産管理事業所名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshNm 資産管理事業所名称
     */
    public void setSisnjgshNm(String newSisnjgshNm) {
        sisnjgshNm = newSisnjgshNm;
    }

    /**
     * <p>[概 要] 機器品名CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名CD
     */
    public long getKikiCd() {
        return kikiCd;
    }

    /**
     * <p>[概 要] 機器品名CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKikiCd 機器品名CD
     */
    public void setKikiCd(long newKikiCd) {
        kikiCd = newKikiCd;
    }

    /**
     * <p>[概 要] RE試験中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE試験中フラグ
     */
    public int getResikenFlg() {
        return resikenFlg;
    }

    /**
     * <p>[概 要] RE試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResikenFlg RE試験中フラグ
     */
    public void setResikenFlg(int newResikenFlg) {
        resikenFlg = newResikenFlg;
    }

    /**
     * <p>[概 要] 設置フロアCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアCD
     */
    public int getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] 設置フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアCD
     */
    public void setFloorCd(int newFloorCd) {
        floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 設置フロア名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
    }

    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {
        floorNm = newFloorNm;
    }

    /**
     * <p>[概 要] 設備I/F種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備I/F種別
     */
    public int getSotiIfCd() {
        return sotiIfCd;
    }

    /**
     * <p>[概 要] 設備I/F種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIfCd 設備I/F種別
     */
    public void setSotiIfCd(int newSotiIfCd) {
        sotiIfCd = newSotiIfCd;
    }

    /**
     * <p>[概 要] 号器を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public int getGoki() {
        return goki;
    }

    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号器
     */
    public void setGoki(int newGoki) {
        goki = newGoki;
    }

    /**
     * <p>[概 要] ユニット数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット数
     */
    public int getUnitSu() {
        return unitSu;
    }

    /**
     * <p>[概 要] ユニット数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitSu ユニット数
     */
    public void setUnitSu(int newUnitSu) {
        unitSu = newUnitSu;
    }

    /**
     * <p>[概 要] 警報日時識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報日時識別
     */
    public int getKeihodtSbt() {
        return keihodtSbt;
    }

    /**
     * <p>[概 要] 警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihodtSbt 警報日時識別
     */
    public void setKeihodtSbt(int newKeihodtSbt) {
        keihodtSbt = newKeihodtSbt;
    }

    /**
     * <p>[概 要] 警報識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別CD
     */
    public int getKeihoSibtCd() {
        return keihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別CD
     */
    public void setKeihoSibtCd(int newKeihoSibtCd) {
        keihoSibtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別詳細CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細CD
     */
    public int getKeihoSistCd() {
        return keihoSistCd;
    }

    /**
     * <p>[概 要] 警報識別詳細CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSistCd 警報識別詳細CD
     */
    public void setKeihoSistCd(int newKeihoSistCd) {
        keihoSistCd = newKeihoSistCd;
    }

    /**
     * <p>[概 要] 警報種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD
     */
    public int getKeihousbtCd() {
        return keihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別CD
     */
    public void setKeihousbtCd(int newKeihousbtCd) {
        keihousbtCd = newKeihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getKeihousbtNm() {
        return keihousbtNm;
    }

    /**
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtNm 警報種別名称
     */
    public void setKeihousbtNm(String newKeihousbtNm) {
        keihousbtNm = newKeihousbtNm;
    }

    /**
     * <p>[概 要] 共有フラグを取得します。</p>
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
     * <p>[概 要] 警報内容CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容CD
     */
    public int getKeihouCd() {
        return keihouCd;
    }

    /**
     * <p>[概 要] 警報内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容CD
     */
    public void setKeihouCd(int newKeihouCd) {
        keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 警報内容名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
     */
    public String getKeihouNm() {
        return keihouNm;
    }

    /**
     * <p>[概 要] 警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouNm 警報内容名称
     */
    public void setKeihouNm(String newKeihouNm) {
        keihouNm = newKeihouNm;
    }

    /**
     * <p>[概 要] 対応分類CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類CD
     */
    public int getTaioubunruiCd() {
        return taioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類CD
     */
    public void setTaioubunruiCd(int newTaioubunruiCd) {
        taioubunruiCd = newTaioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    public String getTaioubunruiNm() {
        return taioubunruiNm;
    }

    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNm 対応分類名称
     */
    public void setTaioubunruiNm(String newTaioubunruiNm) {
        taioubunruiNm = newTaioubunruiNm;
    }

    /**
     * <p>[概 要] 対応中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応中フラグ
     */
    public int getTaiocyuFlg() {
        return taiocyuFlg;
    }

    /**
     * <p>[概 要] 対応中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiocyuFlg 対応中フラグ
     */
    public void setTaiocyuFlg(int newTaiocyuFlg) {
        taiocyuFlg = newTaiocyuFlg;
    }

    /**
     * <p>[概 要] 装置試験中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置試験中フラグ
     */
    public int getSikenFlg() {
        return sikenFlg;
    }

    /**
     * <p>[概 要] 装置試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenFlg 装置試験中フラグ
     */
    public void setSikenFlg(int newSikenFlg) {
        sikenFlg = newSikenFlg;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ
     */
    public int getSinsetuFlg() {
        return sinsetuFlg;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg 新設中試験モードフラグ
     */
    public void setSinsetuFlg(int newSinsetuFlg) {
        sinsetuFlg = newSinsetuFlg;
    }

    /**
     * <p>[概 要] 警報マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク中フラグ
     */
    public int getKeihoMskcFlg() {
        return keihoMskcFlg;
    }

    /**
     * <p>[概 要] 警報マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMskcFlg 警報マスク中フラグ
     */
    public void setKeihoMskcFlg(int newKeihoMskcFlg) {
        keihoMskcFlg = newKeihoMskcFlg;
    }

    /**
     * <p>[概 要] 停電マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスク中フラグ
     */
    public int getTidenmskcFlg() {
        return tidenmskcFlg;
    }

    /**
     * <p>[概 要] 停電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenmskcFlg 停電マスク中フラグ
     */
    public void setTidenmskcFlg(int newTidenmskcFlg) {
        tidenmskcFlg = newTidenmskcFlg;
    }

    /**
     * <p>[概 要] 放電マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電マスク中フラグ
     */
    public int getHoudenFlg() {
        return houdenFlg;
    }

    /**
     * <p>[概 要] 放電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHhoudenFlg 放電マスク中フラグ
     */
    public void setHoudenFlg(int newHhoudenFlg) {
        houdenFlg = newHhoudenFlg;
    }

    /**
     * <p>[概 要] 遠隔試験中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔試験中フラグ
     */
    public int getEnsikenFlg() {
        return ensikenFlg;
    }

    /**
     * <p>[概 要] 遠隔試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnsikenFlg 遠隔試験中フラグ
     */
    public void setEnsikenFlg(int newEnsikenFlg) {
        ensikenFlg = newEnsikenFlg;
    }

    /**
     * <p>[概 要] 通信異常マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常マスク中フラグ
     */
    public int getTushincFlg() {
        return tushincFlg;
    }

    /**
     * <p>[概 要] 通信異常マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTushincFlg 通信異常マスク中フラグ
     */
    public void setTushincFlg(int newTushincFlg) {
        tushincFlg = newTushincFlg;
    }

    /**
     * <p>[概 要] B系マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return B系マスク中フラグ
     */
    public int getBkeiFlg() {
        return bkeiFlg;
    }

    /**
     * <p>[概 要] B系マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBkeiFlg B系マスク中フラグ
     */
    public void setBkeiFlg(int newBkeiFlg) {
        bkeiFlg = newBkeiFlg;
    }

    /**
     * <p>[概 要] 業拡用組織フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業拡用組織フラグ
     */
    public int getGykFlg() {
        return gykFlg;
    }

    /**
     * <p>[概 要] 業拡用組織フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGykFlg 業拡用組織フラグ
     */
    public void setGykFlg(int newGykFlg) {
        gykFlg = newGykFlg;
    }

    /**
     * <p>[概 要] 地気端子種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気端子種別CD
     */
    public int getTikitansisbtCd() {
        return tikitansisbtCd;
    }

    /**
     * <p>[概 要] 地気端子種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTikitansisbtCd 地気端子種別CD
     */
    public void setTikitansisbtCd(int newTikitansisbtCd) {
        tikitansisbtCd = newTikitansisbtCd;
    }

    /**
     * <p>[概 要] 警報計測値グループIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報計測値グループID
     */
    public long getKeisokuGid() {
        return keisokuGid;
    }

    /**
     * <p>[概 要] 警報計測値グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuGid 警報計測値グループID
     */
    public void setKeisokuGid(long newKeisokuGid) {
        keisokuGid = newKeisokuGid;
    }

    /**
     * <p>[概 要] 多発警報マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 多発警報マスク中フラグ
     */
    public int getManyMaskFlg() {
        return manyMaskFlg;
    }

    /**
     * <p>[概 要] 多発警報マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newManyMaskFlg 多発警報マスク中フラグ
     */
    public void setManyMaskFlg(int newManyMaskFlg) {
        manyMaskFlg = newManyMaskFlg;
    }

    /**
     * <p>[概 要] 診断グループ識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断グループ識別
     */
    public String getShindanG() {
        return shindanG;
    }

    /**
     * <p>[概 要] 診断グループ識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShindanG 診断グループ識別
     */
    public void setShindanG(String newShindanG) {
        shindanG = newShindanG;
    }

    /**
     * <p>[概 要] 抑止解除種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 抑止解除種別CD
     */
    public int getYokukaisbtCd() {
        return yokukaisbtCd;
    }

    /**
     * <p>[概 要] 抑止解除種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYokukaisbtCd 抑止解除種別CD
     */
    public void setYokukaisbtCd(int newYokukaisbtCd) {
        yokukaisbtCd = newYokukaisbtCd;
    }

    /**
     * <p>[概 要] M系異常中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return M系異常中フラグ
     */
    public int getMTroublecFlg() {
        return mTroublecFlg;
    }

    /**
     * <p>[概 要] M系異常中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMTroublecFlg M系異常中フラグ
     */
    public void setMTroublecFlg(int newMTroublecFlg) {
        mTroublecFlg = newMTroublecFlg;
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
     * <p>[概 要] 計測値格納リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値格納リスト
     */
    public List getMeasList() {
        return measList;
    }

    /**
     * <p>[概 要] 計測値格納リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMeasList 計測値格納リスト
     */
    public void setMeasList(List newMeasList) {
        measList = newMeasList;
    }

    /**
     * <p>[概 要] 計測値格納リストに計測値情報を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 計測値情報
     */
    public void addMeasList(AlarmMeasBO bo) {
        measList.add(bo);
    }

    /**
     * <p>[概 要] 時間しきい値格納リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値格納リスト
     */
    public List getTimeThresholdList() {
        return timeThresholdList;
    }

    /**
     * <p>[概 要] 時間しきい値リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTimeThresholdList 時間しきい値格納リスト
     */
    public void setTimeThresholdList(List newTimeThresholdList) {
        timeThresholdList = newTimeThresholdList;
    }

    /**
     * <p>[概 要] 時間しきい値格納リストに時間しきい値情報を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 時間しきい値情報
     */
    public void addTimeThresholdList(AlarmTimeThresholdBO bo) {
        timeThresholdList.add(bo);
    }


    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("genId = ");
        sb.append(genId);
        sb.append(", recvId = ");
        sb.append(recvId);
        sb.append(", khafuDt = ");
        sb.append(khafuDt);
        sb.append(", heHuFlg = ");
        sb.append(heHuFlg);
        sb.append(", mbFlg = ");
        sb.append(mbFlg);
        sb.append(", keihoKakuninFlg = ");
        sb.append(keihoKakuninFlg);
        sb.append(", mikakuFlg = ");
        sb.append(mikakuFlg);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", sotNm1 = ");
        sb.append(sotNm1);
        sb.append(", sotNm2 = ");
        sb.append(sotNm2);
        sb.append(", sSisnkaiCd = ");
        sb.append(sSisnkaiCd);
        sb.append(", sSisnkaiNm = ");
        sb.append(sSisnkaiNm);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", sisnjgshNm = ");
        sb.append(sisnjgshNm);
        sb.append(", kikiCd = ");
        sb.append(kikiCd);
        sb.append(", resikenFlg = ");
        sb.append(resikenFlg);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", sotiIfCd = ");
        sb.append(sotiIfCd);
        sb.append(", goki = ");
        sb.append(goki);
        sb.append(", unitSu = ");
        sb.append(unitSu);
        sb.append(", keihodtSbt = ");
        sb.append(keihodtSbt);
        sb.append(", keihoSibtCd = ");
        sb.append(keihoSibtCd);
        sb.append(", keihoSistCd = ");
        sb.append(keihoSistCd);
        sb.append(", keihousbtCd = ");
        sb.append(keihousbtCd);
        sb.append(", keihousbtNm = ");
        sb.append(keihousbtNm);
        sb.append(", kyoyuFlg = ");
        sb.append(kyoyuFlg);
        sb.append(", keihouCd = ");
        sb.append(keihouCd);
        sb.append(", keihouNm = ");
        sb.append(keihouNm);
        sb.append(", taioubunruiCd = ");
        sb.append(taioubunruiCd);
        sb.append(", taioubunruiNm = ");
        sb.append(taioubunruiNm);
        sb.append(", taiocyuFlg = ");
        sb.append(taiocyuFlg);
        sb.append(", sikenFlg = ");
        sb.append(sikenFlg);
        sb.append(", sinsetuFlg = ");
        sb.append(sinsetuFlg);
        sb.append(", keihoMskcFlg = ");
        sb.append(keihoMskcFlg);
        sb.append(", tidenmskcFlg = ");
        sb.append(tidenmskcFlg);
        sb.append(", houdenFlg = ");
        sb.append(houdenFlg);
        sb.append(", ensikenFlg = ");
        sb.append(ensikenFlg);
        sb.append(", tushincFlg = ");
        sb.append(tushincFlg);
        sb.append(", bkeiFlg = ");
        sb.append(bkeiFlg);
        sb.append(", gykFlg = ");
        sb.append(gykFlg);
        sb.append(", tikitansisbtCd = ");
        sb.append(tikitansisbtCd);
        sb.append(", keisokuGid = ");
        sb.append(keisokuGid);
        sb.append(", manyMaskFlg = ");
        sb.append(manyMaskFlg);
        sb.append(", shindanG = ");
        sb.append(shindanG);
        sb.append(", yokukaisbtCd = ");
        sb.append(yokukaisbtCd);
        sb.append(", mTroublecFlg = ");
        sb.append(mTroublecFlg);
        //v3_2-365 追加開始
        sb.append(", sotitokuinfoFlg = ");
        sb.append(sotitokuinfoFlg);
        sb.append(", keihotokuinfoFlg = ");
        sb.append(keihotokuinfoFlg);
        //v3_2-365 追加終了

        int len;

        sb.append(", measList = {");
        len = measList.size();
        for (int i = 0; i < len; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(measList.get(i)).toString();
            sb.append("}");
        }
        sb.append("}");

        sb.append(", timeThresholdList = {");
        len = timeThresholdList.size();
        for (int i = 0; i < len; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(timeThresholdList.get(i)).toString();
            sb.append("}");
        }
        sb.append("}");

        return sb.toString();
   }

    /**
     * <p>[概 要] 警報情報のディープコピーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報情報
     */
    public Object clone() {

        AlarmDetailBO detail = new AlarmDetailBO();

        detail.setGenId(this.genId);
        detail.setRecvId(this.recvId);
        detail.setKhafuDt(this.khafuDt);
        detail.setHeHuFlg(this.heHuFlg);
        detail.setMbFlg(this.mbFlg);
        detail.setKeihoKakuninFlg(this.keihoKakuninFlg);
        detail.setMikakuFlg(this.mikakuFlg);
        detail.setSotiId(this.sotiId);
        detail.setSotNm1(this.sotNm1);
        detail.setSotNm2(this.sotNm2);
        detail.setSSisnkaiCd(this.sSisnkaiCd);
        detail.setSSisnkaiNm(this.sSisnkaiNm);
        detail.setSisnjgshCd(this.sisnjgshCd);
        detail.setSisnjgshNm(this.sisnjgshNm);
        detail.setKikiCd(this.kikiCd);
        detail.setResikenFlg(this.resikenFlg);
        detail.setFloorCd(this.floorCd);
        detail.setFloorNm(this.floorNm);
        detail.setSotiIfCd(this.sotiIfCd);
        detail.setGoki(this.goki);
        detail.setUnitSu(this.unitSu);
        detail.setKeihodtSbt(this.keihodtSbt);
        detail.setKeihoSibtCd(this.keihoSibtCd);
        detail.setKeihoSistCd(this.keihoSistCd);
        detail.setKeihousbtCd(this.keihousbtCd);
        detail.setKeihousbtNm(this.keihousbtNm);
        detail.setKyoyuFlg(this.kyoyuFlg);
        detail.setKeihouCd(this.keihouCd);
        detail.setKeihouNm(this.keihouNm);
        detail.setTaioubunruiCd(this.taioubunruiCd);
        detail.setTaioubunruiNm(this.taioubunruiNm);
        detail.setTaiocyuFlg(this.taiocyuFlg);
        detail.setSikenFlg(this.sikenFlg);
        detail.setSinsetuFlg(this.sinsetuFlg);
        detail.setKeihoMskcFlg(this.keihoMskcFlg);
        detail.setTidenmskcFlg(this.tidenmskcFlg);
        detail.setHoudenFlg(this.houdenFlg);
        detail.setEnsikenFlg(this.ensikenFlg);
        detail.setTushincFlg(this.tushincFlg);
        detail.setBkeiFlg(this.bkeiFlg);
        detail.setGykFlg(this.gykFlg);
        detail.setTikitansisbtCd(this.tikitansisbtCd);
        detail.setKeisokuGid(this.keisokuGid);
        detail.setManyMaskFlg(this.manyMaskFlg);
        detail.setShindanG(this.shindanG);
        detail.setYokukaisbtCd(this.yokukaisbtCd);
        detail.setMTroublecFlg(this.mTroublecFlg);
        //v3_2-365 追加開始
        detail.setSotiTokuInfoFlg(this.sotitokuinfoFlg);
        detail.setKeihoTokuInfoFlg(this.keihotokuinfoFlg);
        //v3_2-365 追加終了

        int len;

        len = this.measList.size();
        for (int i = 0; i < len; i++) {
            detail.addMeasList((AlarmMeasBO)
                    ((AlarmMeasBO)this.measList.get(i)).clone());
        }

        len = this.timeThresholdList.size();
        for (int i = 0; i < len; i++) {
            detail.addTimeThresholdList((AlarmTimeThresholdBO)
                    ((AlarmTimeThresholdBO)this.timeThresholdList.get(i)).clone());
        }

        return (detail);
    }
}

/*
 * $Log: AlarmDetailBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */