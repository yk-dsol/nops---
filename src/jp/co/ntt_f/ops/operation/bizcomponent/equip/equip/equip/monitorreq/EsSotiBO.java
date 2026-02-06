package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import java.util.Date;
import java.math.BigDecimal;

import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractDataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;

/**
 * <p>[概 要] 監視装置のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsSotiBO extends AbstractDataSakuseiBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsSotiBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     *  監視装置履歴ＩＤです。
     */
    private BigDecimal ksouchiRid;

    /**
     *  情報転送装置ＩＤです。
     */
    private String xferId;

    /**
     *  情報転送装置ユニットＩＤです。
     */
    private String xferunitId;

    /**
     *  監視装置ＩＤです。
     */
    private String sotiId;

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
     *  ビルＩＤです。
     */
    private String billId;

    /**
     *  設置フロアＣＤです。
     */
    private BigDecimal floorCd;

    /**
     *  監視装置名称（共有）です。
     */
    private String sotNm1;

    /**
     *  監視装置名称（個別）です。
     */
    private String sotNm2;

    /**
     *  号器です。
     */
    private BigDecimal goki;

    /**
     *  装置群ＣＤです。
     */
    private BigDecimal sotignCd;

    /**
     *  装置種別群ＣＤです。
     */
    private BigDecimal sotisbtCd;

    /**
     *  装置区分ＣＤです。
     */
    private BigDecimal sotikbnCd;

    /**
     *  機器品名ＣＤです。
     */
    private BigDecimal kikiCd;

    /**
     *  制御設備グループＣＤです。
     */
    private BigDecimal seigyogrpCd;

    /**
     *  試験設備グループＣＤです。
     */
    private BigDecimal sikengrpCd;

    /**
     *  診断設備グループＣＤです。
     */
    private BigDecimal sindangrpCd;

    /**
     *  設備Ｉ／Ｆ種別です。
     */
    private BigDecimal sotiIfCd;

    /**
     *  シリアルチャネル番号です。
     */
    private BigDecimal serialChNo;

    /**
     *  ＩＰアドレスです。
     */
    private String ipAddress;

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
     *  ユニット数です。
     */
    private BigDecimal unitSu;

    /**
     *  ユニット数取得日時です。
     */
    private Date unitSyuMdt;

    /**
     *  新設中試験モードフラグです。
     */
    private BigDecimal sinsetuFlg;

    /**
     *  リレー制御有無フラグです。
     */
    private BigDecimal relayFlg;

    /**
     *  運用開始日時です。
     */
    private Date unyoFromDt;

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
     *  データ作成対象ＩＤです。
     */
    private String dataSatblId;

    /**
     *  監視依頼日時です。
     */
    private Date kansiIraiDt;

    /**
     *  データ作成要求者ＩＤです。
     */
    private String dataYoukyuId;

    /**
     * サーバ管理ＩＤです。
     */
    private BigDecimal serverManageId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザＩＤ
     * @param newDataSakuseiId データ作成要求管理ＩＤ
     */
    public EsSotiBO(String newUserId, long newDataSakuseiId) {
        super(newUserId, newDataSakuseiId);
    }
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataSakuseiBo データ作成BO
     */
    public EsSotiBO(DataSakuseiBO dataSakuseiBo) {
        super(dataSakuseiBo);
    }

    /**
     * <p>[概 要] 監視装置履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKsouchiRid 監視装置履歴ＩＤ
     */
    public void setKsouchiRid(BigDecimal newKsouchiRid) {
        this.ksouchiRid = newKsouchiRid;
    }

    /**
     * <p>[概 要] 監視装置履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置履歴ＩＤ
     */
    public BigDecimal getKsouchiRid() {
        return this.ksouchiRid;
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
     * <p>[概 要] 情報転送装置ユニットＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferunitId 情報転送装置ユニットＩＤ
     */
    public void setXferunitId(String newXferunitId) {
        this.xferunitId = newXferunitId;
    }

    /**
     * <p>[概 要] 情報転送装置ユニットＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ユニットＩＤ
     */
    public String getXferunitId() {
        return this.xferunitId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {
        this.sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {
        return this.sotiId;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店ＣＤ
     */
    public void setSitenCd(BigDecimal newSitenCd) {
        this.sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    public BigDecimal getSitenCd() {
        return this.sitenCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
     */
    public void setEigyoCd(BigDecimal newEigyoCd) {
        this.eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public BigDecimal getEigyoCd() {
        return this.eigyoCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタＣＤ
     */
    public void setScCd(BigDecimal newScCd) {
        this.scCd = newScCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public BigDecimal getScCd() {
        return this.scCd;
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
     * <p>[概 要] 監視装置名称（共有）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm1 監視装置名称（共有）
     */
    public void setSotNm1(String newSotNm1) {
        this.sotNm1 = newSotNm1;
    }

    /**
     * <p>[概 要] 監視装置名称（共有）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（共有）
     */
    public String getSotNm1() {
        return this.sotNm1;
    }

    /**
     * <p>[概 要] 監視装置名称（個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm2 監視装置名称（個別）
     */
    public void setSotNm2(String newSotNm2) {
        this.sotNm2 = newSotNm2;
    }

    /**
     * <p>[概 要] 監視装置名称（個別）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（個別）
     */
    public String getSotNm2() {
        return this.sotNm2;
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
     * <p>[概 要] 装置群ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignCd 装置群ＣＤ
     */
    public void setSotignCd(BigDecimal newSotignCd) {
        this.sotignCd = newSotignCd;
    }

    /**
     * <p>[概 要] 装置群ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置群ＣＤ
     */
    public BigDecimal getSotignCd() {
        return this.sotignCd;
    }

    /**
     * <p>[概 要] 装置種別群ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotisbtCd 装置種別群ＣＤ
     */
    public void setSotisbtCd(BigDecimal newSotisbtCd) {
        this.sotisbtCd = newSotisbtCd;
    }

    /**
     * <p>[概 要] 装置種別群ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置種別群ＣＤ
     */
    public BigDecimal getSotisbtCd() {
        return this.sotisbtCd;
    }

    /**
     * <p>[概 要] 装置区分ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotikbnCd 装置区分ＣＤ
     */
    public void setSotikbnCd(BigDecimal newSotikbnCd) {
        this.sotikbnCd = newSotikbnCd;
    }

    /**
     * <p>[概 要] 装置区分ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置区分ＣＤ
     */
    public BigDecimal getSotikbnCd() {
        return this.sotikbnCd;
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
     * <p>[概 要] 制御設備グループＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyogrpCd 制御設備グループＣＤ
     */
    public void setSeigyogrpCd(BigDecimal newSeigyogrpCd) {
        this.seigyogrpCd = newSeigyogrpCd;
    }

    /**
     * <p>[概 要] 制御設備グループＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御設備グループＣＤ
     */
    public BigDecimal getSeigyogrpCd() {
        return this.seigyogrpCd;
    }

    /**
     * <p>[概 要] 試験設備グループＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikengrpCd 試験設備グループＣＤ
     */
    public void setSikengrpCd(BigDecimal newSikengrpCd) {
        this.sikengrpCd = newSikengrpCd;
    }

    /**
     * <p>[概 要] 試験設備グループＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験設備グループＣＤ
     */
    public BigDecimal getSikengrpCd() {
        return this.sikengrpCd;
    }

    /**
     * <p>[概 要] 診断設備グループＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindangrpCd 診断設備グループＣＤ
     */
    public void setSindangrpCd(BigDecimal newSindangrpCd) {
        this.sindangrpCd = newSindangrpCd;
    }

    /**
     * <p>[概 要] 診断設備グループＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断設備グループＣＤ
     */
    public BigDecimal getSindangrpCd() {
        return this.sindangrpCd;
    }

    /**
     * <p>[概 要] 設備Ｉ／Ｆ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIfCd 設備Ｉ／Ｆ種別
     */
    public void setSotiIfCd(BigDecimal newSotiIfCd) {
        this.sotiIfCd = newSotiIfCd;
    }

    /**
     * <p>[概 要] 設備Ｉ／Ｆ種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備Ｉ／Ｆ種別
     */
    public BigDecimal getSotiIfCd() {
        return this.sotiIfCd;
    }

    /**
     * <p>[概 要] シリアルチャネル番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSerialChNo シリアルチャネル番号
     */
    public void setSerialChNo(BigDecimal newSerialChNo) {
        this.serialChNo = newSerialChNo;
    }

    /**
     * <p>[概 要] シリアルチャネル番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return シリアルチャネル番号
     */
    public BigDecimal getSerialChNo() {
        return this.serialChNo;
    }

    /**
     * <p>[概 要] ＩＰアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress ＩＰアドレス
     */
    public void setIpAddress(String newIpAddress) {
        this.ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] ＩＰアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＩＰアドレス
     */
    public String getIpAddress() {
        return this.ipAddress;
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
     * <p>[概 要] ユニット数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitSu ユニット数
     */
    public void setUnitSu(BigDecimal newUnitSu) {
        this.unitSu = newUnitSu;
    }

    /**
     * <p>[概 要] ユニット数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット数
     */
    public BigDecimal getUnitSu() {
        return this.unitSu;
    }

    /**
     * <p>[概 要] ユニット数取得日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitSyuMdt ユニット数取得日時
     */
    public void setUnitSyuMdt(Date newUnitSyuMdt) {
        this.unitSyuMdt = newUnitSyuMdt;
    }

    /**
     * <p>[概 要] ユニット数取得日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット数取得日時
     */
    public Date getUnitSyuMdt() {
        return this.unitSyuMdt;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg 新設中試験モードフラグ
     */
    public void setSinsetuFlg(BigDecimal newSinsetuFlg) {
        this.sinsetuFlg = newSinsetuFlg;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ
     */
    public BigDecimal getSinsetuFlg() {
        return this.sinsetuFlg;
    }

    /**
     * <p>[概 要] リレー制御有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRelayFlg リレー制御有無フラグ
     */
    public void setRelayFlg(BigDecimal newRelayFlg) {
        this.relayFlg = newRelayFlg;
    }

    /**
     * <p>[概 要] リレー制御有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リレー制御有無フラグ
     */
    public BigDecimal getRelayFlg() {
        return this.relayFlg;
    }

    /**
     * <p>[概 要] 運用開始日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnyoFromDt 運用開始日時
     */
    public void setUnyoFromDt(Date newUnyoFromDt) {
        this.unyoFromDt = newUnyoFromDt;
    }

    /**
     * <p>[概 要] 運用開始日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運用開始日時
     */
    public Date getUnyoFromDt() {
        return this.unyoFromDt;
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
     * @return dataSatblId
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
     * <p>[概 要] 監視依頼日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視依頼日時
     */
    public Date getKansiIraiDt() {
        return kansiIraiDt;
    }

    /**
     * <p>[概 要] 監視依頼日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiIraiDt 監視依頼日時
     */
    public void setKansiIraiDt(Date newKansiIraiDt) {
        this.kansiIraiDt = newKansiIraiDt;
    }

    /**
     * <p>[概 要] データ作成要求者ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataYoukyuId
     */
    public String getDataYoukyuId() {
        return dataYoukyuId;
    }

    /**
     * <p>[概 要] データ作成要求者ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataYoukyuId データ作成要求者ＩＤ
     */
    public void setDataYoukyuId(String newDataYoukyuId) {
        this.dataYoukyuId = newDataYoukyuId;
    }

    /**
     * <p>[概 要] サーバ管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ管理ＩＤ
     */
    public BigDecimal getServerManageId() {
        return serverManageId;
    }

    /**
     * <p>[概 要] サーバ管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServerManageId サーバ管理ＩＤ
     */
    public void setServerManageId(BigDecimal newServerManageId) {
        this.serverManageId = newServerManageId;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("ksouchiRid= ");
        sb.append(ksouchiRid);
        sb.append(", xferId = ");
        sb.append(xferId);
        sb.append(", xferunitId = ");
        sb.append(xferunitId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", sotNm1 = ");
        sb.append(sotNm1);
        sb.append(", sotNm2 = ");
        sb.append(sotNm2);
        sb.append(", goki = ");
        sb.append(goki);
        sb.append(", sotignCd = ");
        sb.append(sotignCd);
        sb.append(", sotisbtCd = ");
        sb.append(sotisbtCd);
        sb.append(", sotikbnCd = ");
        sb.append(sotikbnCd);
        sb.append(", kikiCd = ");
        sb.append(kikiCd);
        sb.append(", seigyogrpCd = ");
        sb.append(seigyogrpCd);
        sb.append(", sikengrpCd = ");
        sb.append(sikengrpCd);
        sb.append(", sindangrpCd = ");
        sb.append(sindangrpCd);
        sb.append(", sotiIfCd = ");
        sb.append(sotiIfCd);
        sb.append(", serialChNo = ");
        sb.append(serialChNo);
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", sisnjghbCd = ");
        sb.append(sisnjghbCd);
        sb.append(", sisnjgbuCd = ");
        sb.append(sisnjgbuCd);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", unitSu = ");
        sb.append(unitSu);
        sb.append(", unitSyuMdt = ");
        sb.append(unitSyuMdt);
        sb.append(", sinsetuFlg = ");
        sb.append(sinsetuFlg);
        sb.append(", relayFlg = ");
        sb.append(relayFlg);
        sb.append(", unyoFromDt = ");
        sb.append(unyoFromDt);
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
        sb.append(", kansiIraiDt = ");
        sb.append(kansiIraiDt);
        sb.append(", dataYoukyuId = ");
        sb.append(dataYoukyuId);
        sb.append(", serverManageId = ");
        sb.append(serverManageId);
        return sb.toString();
    }
}

/*
 * $Log: EsSotiBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

