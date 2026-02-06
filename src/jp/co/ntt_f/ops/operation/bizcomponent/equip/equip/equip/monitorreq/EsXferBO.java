package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import java.util.Date;
import java.math.BigDecimal;

import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractDataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 情報転送装置のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsXferBO extends AbstractDataSakuseiBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsXferBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     *  情報転送装置履歴ＩＤです。
     */
    private long xferRid = NullValueConstants.LONG_NULL;

    /**
     *  センタ接続装置ＩＤです。
     */
    private String centerDivId;

    /**
     *  情報転送装置ＵＡです。
     */
    private BigDecimal xferuaNo;

    /**
     *  情報転送装置ＩＤです。
     */
    private String xferId;

    /**
     *  ビルＩＤです。
     */
    private String billId;

    /**
     *  設置フロアＣＤです。
     */
    private BigDecimal floorCd;

    /**
     *  情報転送装置名称（共有）です。
     */
    private String xferCnm;

    /**
     *  情報転送装置名称（個別）です。
     */
    private String xferKnm;

    /**
     *  号器です。
     */
    private BigDecimal goki;

    /**
     *  ＲＥ種別ＣＤです。
     */
    private BigDecimal resbtCd;

    /**
     *  対応分類ＣＤです。
     */
    private BigDecimal taioubunruiCd;

    /**
     *  機器品名ＣＤです。
     */
    private BigDecimal kikiCd;

    /**
     *  資産管理会社ＣＤです。
     */
    private BigDecimal sisnkaiCd;

    /**
     *  資産管理事業本部ＣＤです。
     */
    private BigDecimal sisnjghbCd;

    /**
     *  資産管理事業部ＣＤです。
     */
    private BigDecimal sisnjgbuCd;

    /**
     *  資産管理事業所ＣＤです。
     */
    private BigDecimal sisnjgshCd;

    /**
     *  旧Ｂ系接続有無です。
     */
    private BigDecimal oblineFlg;

    /**
     *  設備ＩＤです。
     */
    private String setubiId;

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
     * データ作成対象ＩＤです。
     */
    private String dataSatblId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataSakuseiBo データ作成BO
     */
    public EsXferBO(DataSakuseiBO dataSakuseiBo) {
        super(dataSakuseiBo);
    }

    /**
     * <p>[概 要] 情報転送装置履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferRid 情報転送装置履歴ＩＤ
     */
    public void setXferRid(long newXferRid) {
        this.xferRid = newXferRid;
    }

    /**
     * <p>[概 要] 情報転送装置履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置履歴ＩＤ
     */
    public long getXferRid() {
        return this.xferRid;
    }

    /**
     * <p>[概 要] センタ接続装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置ＩＤ
     */
    public void setCenterDivId(String newCenterDivId) {
        this.centerDivId = newCenterDivId;
    }

    /**
     * <p>[概 要] センタ接続装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ＩＤ
     */
    public String getCenterDivId() {
        return this.centerDivId;
    }

    /**
     * <p>[概 要] 情報転送装置ＵＡを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferuaNo 情報転送装置ＵＡ
     */
    public void setXferuaNo(BigDecimal newXferuaNo) {
        this.xferuaNo = newXferuaNo;
    }

    /**
     * <p>[概 要] 情報転送装置ＵＡを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ＵＡ
     */
    public BigDecimal getXferuaNo() {
        return this.xferuaNo;
    }

    /**
     * <p>[概 要] 情報転送装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ＩＤ
     */
    public void setXferId(String newXferId) {
        this.xferId = newXferId;
    }

    /**
     * <p>[概 要] 情報転送装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ＩＤ
     */
    public String getXferId() {
        return this.xferId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        this.billId = newBillId;
    }

    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return this.billId;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアＣＤ
     */
    public void setFloorCd(BigDecimal newFloorCd) {
        this.floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアＣＤ
     */
    public BigDecimal getFloorCd() {
        return this.floorCd;
    }

    /**
     * <p>[概 要] 情報転送装置名称（共有）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferCnm 情報転送装置名称（共有）
     */
    public void setXferCnm(String newXferCnm) {
        this.xferCnm = newXferCnm;
    }

    /**
     * <p>[概 要] 情報転送装置名称（共有）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置名称（共有）
     */
    public String getXferCnm() {
        return this.xferCnm;
    }

    /**
     * <p>[概 要] 情報転送装置名称（個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferKnm 情報転送装置名称（個別）
     */
    public void setXferKnm(String newXferKnm) {
        this.xferKnm = newXferKnm;
    }

    /**
     * <p>[概 要] 情報転送装置名称（個別）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置名称（個別）
     */
    public String getXferKnm() {
        return this.xferKnm;
    }

    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号器
     */
    public void setGoki(BigDecimal newGoki) {
        this.goki = newGoki;
    }

    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public BigDecimal getGoki() {
        return this.goki;
    }

    /**
     * <p>[概 要] ＲＥ種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResbtCd ＲＥ種別ＣＤ
     */
    public void setResbtCd(BigDecimal newResbtCd) {
        this.resbtCd = newResbtCd;
    }

    /**
     * <p>[概 要] ＲＥ種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＲＥ種別ＣＤ
     */
    public BigDecimal getResbtCd() {
        return this.resbtCd;
    }

    /**
     * <p>[概 要] 対応分類ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類ＣＤ
     */
    public void setTaioubunruiCd(BigDecimal newTaioubunruiCd) {
        this.taioubunruiCd = newTaioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類ＣＤ
     */
    public BigDecimal getTaioubunruiCd() {
        return this.taioubunruiCd;
    }

    /**
     * <p>[概 要] 機器品名ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKikiCd 機器品名ＣＤ
     */
    public void setKikiCd(BigDecimal newKikiCd) {
        this.kikiCd = newKikiCd;
    }

    /**
     * <p>[概 要] 機器品名ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名ＣＤ
     */
    public BigDecimal getKikiCd() {
        return this.kikiCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社ＣＤ
     */
    public void setSisnkaiCd(BigDecimal newSisnkaiCd) {
        this.sisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ
     */
    public BigDecimal getSisnkaiCd() {
        return this.sisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理事業本部ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjghbCd 資産管理事業本部ＣＤ
     */
    public void setSisnjghbCd(BigDecimal newSisnjghbCd) {
        this.sisnjghbCd = newSisnjghbCd;
    }

    /**
     * <p>[概 要] 資産管理事業本部ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業本部ＣＤ
     */
    public BigDecimal getSisnjghbCd() {
        return this.sisnjghbCd;
    }

    /**
     * <p>[概 要] 資産管理事業部ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgbuCd 資産管理事業部ＣＤ
     */
    public void setSisnjgbuCd(BigDecimal newSisnjgbuCd) {
        this.sisnjgbuCd = newSisnjgbuCd;
    }

    /**
     * <p>[概 要] 資産管理事業部ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業部ＣＤ
     */
    public BigDecimal getSisnjgbuCd() {
        return this.sisnjgbuCd;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所ＣＤ
     */
    public void setSisnjgshCd(BigDecimal newSisnjgshCd) {
        this.sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所ＣＤ
     */
    public BigDecimal getSisnjgshCd() {
        return this.sisnjgshCd;
    }

    /**
     * <p>[概 要] 旧Ｂ系接続有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOblineFlg 旧Ｂ系接続有無
     */
    public void setOblineFlg(BigDecimal newOblineFlg) {
        this.oblineFlg = newOblineFlg;
    }

    /**
     * <p>[概 要] 旧Ｂ系接続有無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 旧Ｂ系接続有無
     */
    public BigDecimal getOblineFlg() {
        return this.oblineFlg;
    }

    /**
     * <p>[概 要] 設備ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetubiId 設備ＩＤ
     */
    public void setSetubiId(String newSetubiId) {
        this.setubiId = newSetubiId;
    }

    /**
     * <p>[概 要] 設備ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備ＩＤ
     */
    public String getSetubiId() {
        return this.setubiId;
    }

    /**
     * <p>[概 要] 現用フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenyouFlg 現用フラグ
     */
    public void setGenyouFlg(BigDecimal newGenyouFlg) {
        this.genyouFlg = newGenyouFlg;
    }

    /**
     * <p>[概 要] 現用フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現用フラグ
     */
    public BigDecimal getGenyouFlg() {
        return this.genyouFlg;
    }

    /**
     * <p>[概 要] 有効開始日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYukoFromDt 有効開始日時
     */
    public void setYukoFromDt(Date newYukoFromDt) {
        this.yukoFromDt = newYukoFromDt;
    }

    /**
     * <p>[概 要] 有効開始日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 有効開始日時
     */
    public Date getYukoFromDt() {
        return this.yukoFromDt;
    }

    /**
     * <p>[概 要] 有効終了日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYukoEndDt 有効終了日時
     */
    public void setYukoEndDt(Date newYukoEndDt) {
        this.yukoEndDt = newYukoEndDt;
    }

    /**
     * <p>[概 要] 有効終了日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 有効終了日時
     */
    public Date getYukoEndDt() {
        return this.yukoEndDt;
    }

    /**
     * <p>[概 要] データ作成日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataTimestanp データ作成日時
     */
    public void setDataTimestanp(Date newDataTimestanp) {
        this.dataTimestanp = newDataTimestanp;
    }

    /**
     * <p>[概 要] データ作成日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成日時
     */
    public Date getDataTimestanp() {
        return this.dataTimestanp;
    }

    /**
     * <p>[概 要] レコード更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecTimestamp レコード更新日時
     */
    public void setRecTimestamp(Date newRecTimestamp) {
        this.recTimestamp = newRecTimestamp;
    }

    /**
     * <p>[概 要] レコード更新日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新日時
     */
    public Date getRecTimestamp() {
        return this.recTimestamp;
    }

    /**
     * <p>[概 要] レコード更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId レコード更新者
     */
    public void setRecUpdateId(String newRecUpdateId) {
        this.recUpdateId = newRecUpdateId;
    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public String getRecUpdateId() {
        return this.recUpdateId;
    }

    /**
     * <p>[概 要] データ作成対象ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成対象ＩＤ
     */
    public String getDataSatblId() {
        return dataSatblId;
    }

    /**
     * <p>[概 要] データ作成対象ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSatblId データ作成対象ＩＤ
     */
    public void setDataSatblId(String newDataSatblId) {
        this.dataSatblId = newDataSatblId;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("xferRid= ");
        sb.append(xferRid);
        sb.append(", centerDivId = ");
        sb.append(centerDivId);
        sb.append(", xferuaNo = ");
        sb.append(xferuaNo);
        sb.append(", xferId = ");
        sb.append(xferId);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", xferCnm = ");
        sb.append(xferCnm);
        sb.append(", xferKnm = ");
        sb.append(xferKnm);
        sb.append(", goki = ");
        sb.append(goki);
        sb.append(", resbtCd = ");
        sb.append(resbtCd);
        sb.append(", taioubunruiCd = ");
        sb.append(taioubunruiCd);
        sb.append(", kikiCd = ");
        sb.append(kikiCd);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", sisnjghbCd = ");
        sb.append(sisnjghbCd);
        sb.append(", sisnjgbuCd = ");
        sb.append(sisnjgbuCd);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", oblineFlg = ");
        sb.append(oblineFlg);
        sb.append(", setubiId = ");
        sb.append(setubiId);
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
        sb.append(", dataSatblId = ");
        sb.append(dataSatblId);

        return sb.toString();
    }
}

/*
 * $Log: EsXferBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

