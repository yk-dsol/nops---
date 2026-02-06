package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.math.BigDecimal;
import java.util.Date;

import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractDataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビルのビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsKikibillBO extends AbstractDataSakuseiBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsKikibillBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     *  ビル履歴ＩＤです。
     */
    private BigDecimal billRid;

    /**
     *  ビルＩＤです。
     */
    private String billId;

    /**
     *  ブロック支店ＣＤです。
     */
    private BigDecimal sitenCd;

    /**
     *  県域支店ＣＤです。
     */
    private BigDecimal eigyoCd;

    /**
     *  サービスセンタＣＤです。
     */
    private BigDecimal scCd;

    /**
     *  ビル名称です。
     */
    private String billNm;

    /**
     *  ビル読み仮名称です。
     */
    private String billKnm;

    /**
     *  所在地です。
     */
    private String syozaiNm;

    /**
     *  所在地読み仮名です。
     */
    private String syozaiKnm;

    /**
     *  資産管理会社ＣＤです。
     */
    private BigDecimal sisnkaiCd;

    /**
     *  資産管理事業所ＣＤです。
     */
    private BigDecimal sisnjgshCd;

    /**
     *  ビルランクＣＤです。
     */
    private BigDecimal blrankCd;

    /**
     *  ビル所在地緯度です。
     */
    private BigDecimal lat;

    /**
     *  ビル所在地経度です。
     */
    private BigDecimal lng;

    /**
     *  業拡装置有無フラグです。
     */
    private BigDecimal gyoukakuFlg;

    /**
     *  特定作業中フラグです。
     */
    private BigDecimal tokuteiOnFlg;

    /**
     *  エンジン有無です。
     */
    private BigDecimal engineFlg;

    /**
     *  現用フラグです。
     */
    private BigDecimal genyouFlg;

    /**
     *  有効開始日時です。
     */
    private Date yukoFromDt;

    /**
     *  有効終了日時です。
     */
    private Date yukoEndDt;

    /**
     *  データ作成日時です。
     */
    private Date dataTimestanp;

    /**
     *  レコード更新日時です。
     */
    private Date recTimestamp;

    /**
     *  レコード更新者です。
     */
    private String recUpdateId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataSakuseiBo データ作成BO
     */
    public EsKikibillBO(DataSakuseiBO dataSakuseiBo) {
        super(dataSakuseiBo);
    }

    /**
     * <p>[概 要] ビル履歴ＩＤ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRid ビル履歴ＩＤ
     */
    public void setBillRid(BigDecimal newBillRid) {
        this.billRid = newBillRid;
    }

    /**
     * <p>[概 要] ビル履歴ＩＤ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル履歴ＩＤ
     */
    public BigDecimal getBillRid() {
        return this.billRid;
    }

    /**
     * <p>[概 要] ビルＩＤ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        this.billId = newBillId;
    }

    /**
     * <p>[概 要] ビルＩＤ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return this.billId;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店ＣＤ
     */
    public void setSitenCd(BigDecimal newSitenCd) {
        this.sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    public BigDecimal getSitenCd() {
        return this.sitenCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
     */
    public void setEigyoCd(BigDecimal newEigyoCd) {
        this.eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public BigDecimal getEigyoCd() {
        return this.eigyoCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタＣＤ
     */
    public void setScCd(BigDecimal newScCd) {
        this.scCd = newScCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public BigDecimal getScCd() {
        return this.scCd;
    }

    /**
     * <p>[概 要] ビル名称 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {
        this.billNm = newBillNm;
    }

    /**
     * <p>[概 要] ビル名称 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNm() {
        return this.billNm;
    }

    /**
     * <p>[概 要] ビル読み仮名称 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKnm ビル読み仮名称
     */
    public void setBillKnm(String newBillKnm) {
        this.billKnm = newBillKnm;
    }

    /**
     * <p>[概 要] ビル読み仮名称 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名称
     */
    public String getBillKnm() {
        return this.billKnm;
    }

    /**
     * <p>[概 要] 所在地 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyozaiNm 所在地
     */
    public void setSyozaiNm(String newSyozaiNm) {
        this.syozaiNm = newSyozaiNm;
    }

    /**
     * <p>[概 要] 所在地 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 所在地
     */
    public String getSyozaiNm() {
        return this.syozaiNm;
    }

    /**
     * <p>[概 要] 所在地読み仮名 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyozaiKnm 所在地読み仮名
     */
    public void setSyozaiKnm(String newSyozaiKnm) {
        this.syozaiKnm = newSyozaiKnm;
    }

    /**
     * <p>[概 要] 所在地読み仮名 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 所在地読み仮名
     */
    public String getSyozaiKnm() {
        return this.syozaiKnm;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社ＣＤ
     */
    public void setSisnkaiCd(BigDecimal newSisnkaiCd) {
        this.sisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ
     */
    public BigDecimal getSisnkaiCd() {
        return this.sisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所ＣＤ
     */
    public void setSisnjgshCd(BigDecimal newSisnjgshCd) {
        this.sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所ＣＤ
     */
    public BigDecimal getSisnjgshCd() {
        return this.sisnjgshCd;
    }

    /**
     * <p>[概 要] ビルランクＣＤ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankCd ビルランクＣＤ
     */
    public void setBlrankCd(BigDecimal newBlrankCd) {
        this.blrankCd = newBlrankCd;
    }

    /**
     * <p>[概 要] ビルランクＣＤ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクＣＤ
     */
    public BigDecimal getBlrankCd() {
        return this.blrankCd;
    }

    /**
     * <p>[概 要] ビル所在地緯度 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLat ビル所在地緯度
     */
    public void setLat(BigDecimal newLat) {
        this.lat = newLat;
    }

    /**
     * <p>[概 要] ビル所在地緯度 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル所在地緯度
     */
    public BigDecimal getLat() {
        return this.lat;
    }

    /**
     * <p>[概 要] ビル所在地経度 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLng ビル所在地経度
     */
    public void setLng(BigDecimal newLng) {
        this.lng = newLng;
    }

    /**
     * <p>[概 要] ビル所在地経度 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル所在地経度
     */
    public BigDecimal getLng() {
        return this.lng;
    }

    /**
     * <p>[概 要] 業拡装置有無フラグ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGyoukakuFlg 業拡装置有無フラグ
     */
    public void setGyoukakuFlg(BigDecimal newGyoukakuFlg) {
        this.gyoukakuFlg = newGyoukakuFlg;
    }

    /**
     * <p>[概 要] 業拡装置有無フラグ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業拡装置有無フラグ
     */
    public BigDecimal getGyoukakuFlg() {
        return this.gyoukakuFlg;
    }

    /**
     * <p>[概 要] 特定作業中フラグ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTokuteiOnFlg 特定作業中フラグ
     */
    public void setTokuteiOnFlg(BigDecimal newTokuteiOnFlg) {
        this.tokuteiOnFlg = newTokuteiOnFlg;
    }

    /**
     * <p>[概 要] 特定作業中フラグ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特定作業中フラグ
     */
    public BigDecimal getTokuteiOnFlg() {
        return this.tokuteiOnFlg;
    }

    /**
     * <p>[概 要] エンジン有無 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngineFlg エンジン有無
     */
    public void setEngineFlg(BigDecimal newEngineFlg) {
        this.engineFlg = newEngineFlg;
    }

    /**
     * <p>[概 要] エンジン有無 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン有無
     */
    public BigDecimal getEngineFlg() {
        return this.engineFlg;
    }

    /**
     * <p>[概 要] 現用フラグ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenyouFlg 現用フラグ
     */
    public void setGenyouFlg(BigDecimal newGenyouFlg) {
        this.genyouFlg = newGenyouFlg;
    }

    /**
     * <p>[概 要] 現用フラグ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現用フラグ
     */
    public BigDecimal getGenyouFlg() {
        return this.genyouFlg;
    }

    /**
     * <p>[概 要] 有効開始日時 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYukoFromDt 有効開始日時
     */
    public void setYukoFromDt(Date newYukoFromDt) {
        this.yukoFromDt = newYukoFromDt;
    }

    /**
     * <p>[概 要] 有効開始日時 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 有効開始日時
     */
    public Date getYukoFromDt() {
        return this.yukoFromDt;
    }

    /**
     * <p>[概 要] 有効終了日時 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYukoEndDt 有効終了日時
     */
    public void setYukoEndDt(Date newYukoEndDt) {
        this.yukoEndDt = newYukoEndDt;
    }

    /**
     * <p>[概 要] 有効終了日時 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 有効終了日時
     */
    public Date getYukoEndDt() {
        return this.yukoEndDt;
    }

    /**
     * <p>[概 要] データ作成日時 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataTimestanp データ作成日時
     */
    public void setDataTimestanp(Date newDataTimestanp) {
        this.dataTimestanp = newDataTimestanp;
    }

    /**
     * <p>[概 要] データ作成日時 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成日時
     */
    public Date getDataTimestanp() {
        return this.dataTimestanp;
    }

    /**
     * <p>[概 要] レコード更新日時 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecTimestamp レコード更新日時
     */
    public void setRecTimestamp(Date newRecTimestamp) {
        this.recTimestamp = newRecTimestamp;
    }

    /**
     * <p>[概 要] レコード更新日時 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新日時
     */
    public Date getRecTimestamp() {
        return this.recTimestamp;
    }

    /**
     * <p>[概 要] レコード更新者 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId レコード更新者
     */
    public void setRecUpdateId(String newRecUpdateId) {
        this.recUpdateId = newRecUpdateId;
    }

    /**
     * <p>[概 要] レコード更新者 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public String getRecUpdateId() {
        return this.recUpdateId;
    }


    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("billRid= ");
        sb.append(billRid);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", billNm = ");
        sb.append(billNm);
        sb.append(", billKnm = ");
        sb.append(billKnm);
        sb.append(", syozaiNm = ");
        sb.append(syozaiNm);
        sb.append(", syozaiKnm = ");
        sb.append(syozaiKnm);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", blrankCd = ");
        sb.append(blrankCd);
        sb.append(", lat = ");
        sb.append(lat);
        sb.append(", lng = ");
        sb.append(lng);
        sb.append(", gyoukakuFlg = ");
        sb.append(gyoukakuFlg);
        sb.append(", tokuteiOnFlg = ");
        sb.append(tokuteiOnFlg);
        sb.append(", engineFlg = ");
        sb.append(engineFlg);
        sb.append(", genyouFlg = ");
        sb.append(genyouFlg);
        sb.append(", yukoFromDt = ");
        sb.append(yukoFromDt);
        sb.append(", yukoEndDt = ");
        sb.append(yukoEndDt);
        sb.append(", dataTimestanp = ");
        sb.append(dataTimestanp);
        sb.append(", recTimestamp = ");
        sb.append(recTimestamp);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);

        return sb.toString();
    }

}

/*
 * $Log: EsKikibillBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
