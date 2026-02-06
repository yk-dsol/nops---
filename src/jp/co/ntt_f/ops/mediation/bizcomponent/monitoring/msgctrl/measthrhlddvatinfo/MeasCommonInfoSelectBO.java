package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.measthrhlddvatinfo;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測共通情報検索用のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/12 v3_2_35 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2007/12/12 李 哲換 v3_2-35 変更
 */
final class MeasCommonInfoSelectBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasCommonInfoSelectBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 計測ＩＤです。
     */
    private String keisokuId;

    /**
     * 情報転送装置ＩＤです。
     */
    private String xferId;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId;

    /**
     * 計測内容ＣＤです。
     */
    private int keisokuCd = NullValueConstants.INT_NULL;

    /**
     * 計測内容名称です。
     */
    private String keisokuNm;

    /**
     * 監視装置履歴ＩＤです。
     */
    private long ksouchiRid = NullValueConstants.LONG_NULL;

    /**
     * ブロック支店ＣＤです。
     */
    private short sitenCd = NullValueConstants.SHORT_NULL;

    /**
     * 県域支店ＣＤです。
     */
    private short eigyoCd = NullValueConstants.SHORT_NULL;

    /**
     * サービスセンタＣＤです。
     */
    private short scCd = NullValueConstants.SHORT_NULL;

    /**
     * ビルＩＤです。
     */
    private String billId;

    /**
     * 設置フロアＣＤです。
     */
    private short floorCd = NullValueConstants.SHORT_NULL;

    /**
     * 資産管理会社ＣＤ（監視装置）です。
     */
    private short sisnkaiSoCd = NullValueConstants.SHORT_NULL;

    /**
     * 資産管理事業本部ＣＤ（監視装置）です。
     */
    private short sisnjghbCd = NullValueConstants.SHORT_NULL;

    /**
     * 資産管理事業部ＣＤ（監視装置）です。
     */
    private short sisnjgbuCd = NullValueConstants.SHORT_NULL;

    /**
     * 資産管理事業所ＣＤ（監視装置）です。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * ユニット数です。
     */
    private short unitSu = NullValueConstants.SHORT_NULL;

    /**
     * 新設中試験モードフラグです。
     */
    private byte sinsetuFlg = NullValueConstants.BYTE_NULL;

    /**
     * ビル履歴ＩＤです。
     */
    private long billRid = NullValueConstants.LONG_NULL;

    /**
     * ビルランクＣＤです。
     */
    private byte blrankCd = NullValueConstants.BYTE_NULL;

    //v3_2-35 追加開始
    /**
     * 資産管理会社CD(ビル)です。
     */
    private short sisnkaiBillCd = NullValueConstants.SHORT_NULL;
     //v3_2-35 追加終了


    /**
     * 資産管理会社履歴ＩＤ(ビル)です。
     */
    private long sisnkaiBkRid = NullValueConstants.LONG_NULL;

    /**
     * ブロック支店履歴IDです。
     */
    private long sitenRid = NullValueConstants.LONG_NULL;

    /**
     * 県域支店履歴IDです。
     */
    private long eigyoRid = NullValueConstants.LONG_NULL;

    /**
     * サービスセンタ履歴IDです。
     */
    private long scRid = NullValueConstants.LONG_NULL;

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * 資産管理会社履歴ID（監視装置）です。
     */
    private long sisnkaiSoRid = NullValueConstants.LONG_NULL;

    /**
     * 資産管理事業所履歴ID（監視装置）です。
     */
    private long sisnjgshRid = NullValueConstants.LONG_NULL;

    /**
     * 監視上限しきい値対象フラグです。
     */
    private byte knUpFlg = NullValueConstants.BYTE_NULL;

    /**
     * 監視下限しきい値対象フラグです。
     */
    private byte knDnFlg = NullValueConstants.BYTE_NULL;

    /**
     * 保全上限しきい値対象フラグです。
     */
    private byte hzUpFlg = NullValueConstants.BYTE_NULL;

    /**
     * 保全下限しきい値対象フラグです。
     */
    private byte hzDnFlg = NullValueConstants.BYTE_NULL;

    /**
     * 計測端子種別ＣＤです。
     */
    private byte keisokutansisbtCd = NullValueConstants.BYTE_NULL;

    /**
     * 計測単位ＣＤです。
     */
    private short keisokutaniCd = NullValueConstants.SHORT_NULL;

    /**
     * 計測単位名称です。
     */
    private String keisokutaniNm;

    /**
     * 極性です。
     */
    private String kyokusei;

    /**
     * 倍率です。
     */
    private String bairitu;

    /**
     * 補正値です。
     */
    private String hosei;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MeasCommonInfoSelectBO() {
        super();
    }

    /**
     * <p>[概 要] 計測ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測ＩＤ
     */
    public String getKeisokuId() {
        return keisokuId;
    }

    /**
     * <p>[概 要] 情報転送装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ＩＤ
     */
    public String getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 計測内容ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容ＣＤ
     */
    public int getKeisokuCd() {
        return keisokuCd;
    }

    /**
     * <p>[概 要] 計測内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容名称
     */
    public String getKeisokuNm() {
        return keisokuNm;
    }

    /**
     * <p>[概 要] 監視装置履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置履歴ＩＤ
     */
    public long getKsouchiRid() {
        return ksouchiRid;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    public short getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public short getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public short getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアＣＤ
     */
    public short getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（監視装置）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ（監視装置）
     */
    public short getSisnkaiSoCd() {
        return sisnkaiSoCd;
    }

    /**
     * <p>[概 要] 資産管理事業本部ＣＤ（監視装置）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業本部ＣＤ（監視装置）
     */
    public short getSisnjghbCd() {
        return sisnjghbCd;
    }

    /**
     * <p>[概 要] 資産管理事業部ＣＤ（監視装置）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業部ＣＤ（監視装置）
     */
    public short getSisnjgbuCd() {
        return sisnjgbuCd;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤ（監視装置）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所ＣＤ（監視装置）
     */
    public int getSisnjgshCd() {
        return sisnjgshCd;
    }

    /**
     * <p>[概 要] ユニット数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット数
     */
    public short getUnitSu() {
        return unitSu;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ
     */
    public byte getSinsetuFlg() {
        return sinsetuFlg;
    }

    /**
     * <p>[概 要] ビル履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル履歴ＩＤ
     */
    public long getBillRid() {
        return billRid;
    }

    /**
     * <p>[概 要] ビルランクＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクＣＤ
     */
    public byte getBlrankCd() {
        return blrankCd;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ＩＤ(ビル)
     */
    public long getSisnkaiBkRid() {
        return sisnkaiBkRid;
    }

    /**
     * <p>[概 要] ブロック支店履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店履歴ID
     */
    public long getSitenRid() {
        return sitenRid;
    }

    /**
     * <p>[概 要] 県域支店履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店履歴ID
     */
    public long getEigyoRid() {
        return eigyoRid;
    }

    /**
     * <p>[概 要] サービスセンタ履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ履歴ID
     */
    public long getScRid() {
        return scRid;
    }

    /**
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ID（監視装置）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ID（監視装置）
     */
    public long getSisnkaiSoRid() {
        return sisnkaiSoRid;
    }

    /**
     * <p>[概 要] 資産管理事業所履歴ID（監視装置）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所履歴ID（監視装置）
     */
    public long getSisnjgshRid() {
        return sisnjgshRid;
    }

    /**
     * <p>[概 要] 監視上限しきい値対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値対象フラグ
     */
    public byte getKnUpFlg() {
        return knUpFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値対象フラグ
     */
    public byte getKnDnFlg() {
        return knDnFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値対象フラグ
     */
    public byte getHzUpFlg() {
        return hzUpFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値対象フラグ
     */
    public byte getHzDnFlg() {
        return hzDnFlg;
    }

    /**
     * <p>[概 要] 計測端子種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測端子種別ＣＤ
     */
    public byte getKeisokutansisbtCd() {
        return keisokutansisbtCd;
    }

    /**
     * <p>[概 要] 計測単位ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤ
     */
    public short getKeisokutaniCd() {
        return keisokutaniCd;
    }

    /**
     * <p>[概 要] 計測単位名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位名称
     */
    public String getKeisokutaniNm() {
        return keisokutaniNm;
    }

    /**
     * <p>[概 要] 極性を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 極性
     */
    public String getKyokusei() {
        return kyokusei;
    }

    /**
     * <p>[概 要] 倍率を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 倍率
     */
    public String getBairitu() {
        return bairitu;
    }

    /**
     * <p>[概 要] 補正値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 補正値
     */
    public String getHosei() {
        return hosei;
    }

    /**
     * <p>[概 要] 資産管理会社CD(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/12　v3_2-35 追加</p>
     * @return 資産管理会社CD(ビル)
    */
    public short getSisnkaiBillCd() {
          return sisnkaiBillCd;
    }
    /**
     * <p>[概 要] 計測ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuId 計測ＩＤ
     */
    public void setKeisokuId(String newKeisokuId) {
        this.keisokuId = newKeisokuId;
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
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {
        this.sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 計測内容ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuCd 計測内容ＣＤ
     */
    public void setKeisokuCd(int newKeisokuCd) {
        this.keisokuCd = newKeisokuCd;
    }

    /**
     * <p>[概 要] 計測内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuNm 計測内容名称
     */
    public void setKeisokuNm(String newKeisokuNm) {
        this.keisokuNm = newKeisokuNm;
    }

    /**
     * <p>[概 要] 監視装置履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKsouchiRid 監視装置履歴ＩＤ
     */
    public void setKsouchiRid(long newKsouchiRid) {
        this.ksouchiRid = newKsouchiRid;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店ＣＤ
     */
    public void setSitenCd(short newSitenCd) {
        this.sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
     */
    public void setEigyoCd(short newEigyoCd) {
        this.eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタＣＤ
     */
    public void setScCd(short newScCd) {
        this.scCd = newScCd;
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
     * <p>[概 要] 設置フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアＣＤ
     */
    public void setFloorCd(short newFloorCd) {
        this.floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（監視装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSoCd 資産管理会社ＣＤ（監視装置）
     */
    public void setSisnkaiSoCd(short newSisnkaiSoCd) {
        this.sisnkaiSoCd = newSisnkaiSoCd;
    }

    /**
     * <p>[概 要] 資産管理事業本部ＣＤ（監視装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjghbCd 資産管理事業本部ＣＤ（監視装置）
     */
    public void setSisnjghbCd(short newSisnjghbCd) {
        this.sisnjghbCd = newSisnjghbCd;
    }

    /**
     * <p>[概 要] 資産管理事業部ＣＤ（監視装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgbuCd 資産管理事業部ＣＤ（監視装置）
     */
    public void setSisnjgbuCd(short newSisnjgbuCd) {
        this.sisnjgbuCd = newSisnjgbuCd;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤ（監視装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所ＣＤ（監視装置）
     */
    public void setSisnjgshCd(int newSisnjgshCd) {
        this.sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] ユニット数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitSu ユニット数
     */
    public void setUnitSu(short newUnitSu) {
        this.unitSu = newUnitSu;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg 新設中試験モードフラグ
     */
    public void setSinsetuFlg(byte newSinsetuFlg) {
        this.sinsetuFlg = newSinsetuFlg;
    }

    /**
     * <p>[概 要] ビル履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRid ビル履歴ＩＤ
     */
    public void setBillRid(long newBillRid) {
        this.billRid = newBillRid;
    }

    /**
     * <p>[概 要] ビルランクＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankCd ビルランクＣＤ
     */
    public void setBlrankCd(byte newBlrankCd) {
        this.blrankCd = newBlrankCd;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBkRid 資産管理会社履歴ＩＤ(ビル)
     */
    public void setSisnkaiBkRid(long newSisnkaiBkRid) {
        this.sisnkaiBkRid = newSisnkaiBkRid;
    }

    /**
     * <p>[概 要] ブロック支店履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenRid ブロック支店履歴ID
     */
    public void setSitenRid(long newSitenRid) {
        this.sitenRid = newSitenRid;
    }

    /**
     * <p>[概 要] 県域支店履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoRid 県域支店履歴ID
     */
    public void setEigyoRid(long newEigyoRid) {
        this.eigyoRid = newEigyoRid;
    }

    /**
     * <p>[概 要] サービスセンタ履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScRid サービスセンタ履歴ID
     */
    public void setScRid(long newScRid) {
        this.scRid = newScRid;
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
     * <p>[概 要] 資産管理会社履歴ID（監視装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSoRid 資産管理会社履歴ID（監視装置）
     */
    public void setSisnkaiSoRid(long newSisnkaiSoRid) {
        this.sisnkaiSoRid = newSisnkaiSoRid;
    }

    /**
     * <p>[概 要] 資産管理事業所履歴ID（監視装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshRid 資産管理事業所履歴ID（監視装置）
     */
    public void setSisnjgshRid(long newSisnjgshRid) {
        this.sisnjgshRid = newSisnjgshRid;
    }

    /**
     * <p>[概 要] 監視上限しきい値対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpFlg 監視上限しきい値対象フラグ
     */
    public void setKnUpFlg(byte newKnUpFlg) {
        this.knUpFlg = newKnUpFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnFlg 監視下限しきい値対象フラグ
     */
    public void setKnDnFlg(byte newKnDnFlg) {
        this.knDnFlg = newKnDnFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpFlg 保全上限しきい値対象フラグ
     */
    public void setHzUpFlg(byte newHzUpFlg) {
        this.hzUpFlg = newHzUpFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnFlg 保全下限しきい値対象フラグ
     */
    public void setHzDnFlg(byte newHzDnFlg) {
        this.hzDnFlg = newHzDnFlg;
    }

    /**
     * <p>[概 要] 計測端子種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutansisbtCd 計測端子種別ＣＤ
     */
    public void setKeisokutansisbtCd(byte newKeisokutansisbtCd) {
        this.keisokutansisbtCd = newKeisokutansisbtCd;
    }

    /**
     * <p>[概 要] 計測単位ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniCd 計測単位ＣＤ
     */
    public void setKeisokutaniCd(short newKeisokutaniCd) {
        this.keisokutaniCd = newKeisokutaniCd;
    }

    /**
     * <p>[概 要] 計測単位名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniNm 計測単位名称
     */
    public void setKeisokutaniNm(String newKeisokutaniNm) {
        this.keisokutaniNm = newKeisokutaniNm;
    }

    /**
     * <p>[概 要] 極性を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyokusei 極性
     */
    public void setKyokusei(String newKyokusei) {
        this.kyokusei = newKyokusei;
    }

    /**
     * <p>[概 要] 倍率を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBairitu 倍率
     */
    public void setBairitu(String newBairitu) {
        this.bairitu = newBairitu;
    }

    /**
     * <p>[概 要] 補正値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHosei 補正値
     */
    public void setHosei(String newHosei) {
        this.hosei = newHosei;
    }

    /**
     * <p>[概 要] 資産管理会社CD(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/12　v3_2-35 追加</p>
     * @param newSisnkaiBillCd 資産管理会社CD(ビル)
     */
    public void setSisnkaiBillCd(short newSisnkaiBillCd) {
          this.sisnkaiBillCd = newSisnkaiBillCd;
    }


    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("keisokuId = [");
        sb.append(keisokuId);
        sb.append("],");
        sb.append("xferId = [");
        sb.append(xferId);
        sb.append("],");
        sb.append("sotiId = [");
        sb.append(sotiId);
        sb.append("],");
        sb.append("keisokuCd = [");
        sb.append(keisokuCd);
        sb.append("],");
        sb.append("keisokuNm = [");
        sb.append(keisokuNm);
        sb.append("],");
        sb.append("ksouchiRid = [");
        sb.append(ksouchiRid);
        sb.append("],");
        sb.append("sitenCd = [");
        sb.append(sitenCd);
        sb.append("],");
        sb.append("eigyoCd = [");
        sb.append(eigyoCd);
        sb.append("],");
        sb.append("scCd = [");
        sb.append(scCd);
        sb.append("],");
        sb.append("billId = [");
        sb.append(billId);
        sb.append("],");
        sb.append("floorCd = [");
        sb.append(floorCd);
        sb.append("],");
        sb.append("sisnkaiSoCd = [");
        sb.append(sisnkaiSoCd);
        sb.append("],");
        sb.append("sisnjghbCd = [");
        sb.append(sisnjghbCd);
        sb.append("],");
        sb.append("sisnjgbuCd = [");
        sb.append(sisnjgbuCd);
        sb.append("],");
        sb.append("sisnjgshCd = [");
        sb.append(sisnjgshCd);
        sb.append("],");
        sb.append("unitSu = [");
        sb.append(unitSu);
        sb.append("],");
        sb.append("sinsetuFlg = [");
        sb.append(sinsetuFlg);
        sb.append("],");
        sb.append("billRid = [");
        sb.append(billRid);
        sb.append("],");
        sb.append("blrankCd = [");
        sb.append(blrankCd);
        sb.append("],");
       //v3_2-35 追加開始
        sb.append("sisnkaiBillCd = [");
        sb.append(sisnkaiBillCd);
        sb.append("],");
       //v3_2-35 追加終了
        sb.append("sisnkaiBkRid = [");
        sb.append(sisnkaiBkRid);
        sb.append("],");
        sb.append("sitenRid = [");
        sb.append(sitenRid);
        sb.append("],");
        sb.append("eigyoRid = [");
        sb.append(eigyoRid);
        sb.append("],");
        sb.append("scRid = [");
        sb.append(scRid);
        sb.append("],");
        sb.append("floorNm = [");
        sb.append(floorNm);
        sb.append("],");
        sb.append("sisnkaiSoRid = [");
        sb.append(sisnkaiSoRid);
        sb.append("],");
        sb.append("sisnjgshRid = [");
        sb.append(sisnjgshRid);
        sb.append("],");
        sb.append("knUpFlg = [");
        sb.append(knUpFlg);
        sb.append("],");
        sb.append("knDnFlg = [");
        sb.append(knDnFlg);
        sb.append("],");
        sb.append("hzUpFlg = [");
        sb.append(hzUpFlg);
        sb.append("],");
        sb.append("hzDnFlg = [");
        sb.append(hzDnFlg);
        sb.append("],");
        sb.append("keisokutansisbtCd = [");
        sb.append(keisokutansisbtCd);
        sb.append("],");
        sb.append("keisokutaniCd = [");
        sb.append(keisokutaniCd);
        sb.append("],");
        sb.append("keisokutaniNm = [");
        sb.append(keisokutaniNm);
        sb.append("],");
        sb.append("kyokusei = [");
        sb.append(kyokusei);
        sb.append("],");
        sb.append("bairitu = [");
        sb.append(bairitu);
        sb.append("],");
        sb.append("hosei = [");
        sb.append(hosei);
        sb.append("]");

        return sb.toString();
    }

}

/*
 * $Log: MeasCommonInfoSelectBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

