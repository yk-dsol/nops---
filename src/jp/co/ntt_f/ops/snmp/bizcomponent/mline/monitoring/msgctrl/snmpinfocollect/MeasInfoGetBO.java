package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect;

import java.math.BigDecimal;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測情報取得のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class MeasInfoGetBO implements IBusinessObject {


    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 計測情報リストをコンテキストにマッピングする際のキーです。
     */
    public static final String MEAS_LIST_MSG_KEY = "MEAS_LIST_MSG_KEY";

    /**
     * 計測IDです。
     */
    private String keisokuId;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 計測内容CDです。
     */
    private int keisokuCd;

    /**
     * 計測端子種別CDです。
     */
    private byte keisokutansisbtCd;

    /**
     * 計測単位CDです。
     */
    private short keisokutaniCd;

    /**
     * 倍率です。
     */
    private BigDecimal bairitu;

    /**
     * OIDです。
     */
    private String oid;

    /**
     * 監視上限しきい値対象フラグです。
     */
    private byte knUpFlg;

    /**
     * 監視上限しきい値設定値です。
     */
    private BigDecimal knUpValue;

    /**
     * 監視上限しきい値警報種別CDです。
     */
    private short knUpKhsbtCd;

    /**
     * 監視上限しきい値対応分類CDです。
     */
    private short knUpThbriCd;

    /**
     * 監視上限しきい値停電マスクフラグです。
     */
    private byte knUpTmaskFlg;

    /**
     * 監視上限しきい値作業警報マスクフラグです。
     */
    private byte knUpMaskFlg;

    /**
     * 監視上限しきい値自動配信対象フラグです。
     */
    private byte knUpDelivFlg;

    /**
     * 監視上限しきい値自動対応管理フラグです。
     */
    private byte knUpTaioFlg;

    /**
     * 監視上限しきい値マクロ警報対象フラグです。
     */
    private byte knUpMacroFlg;

    /**
     * 監視下限しきい値対象フラグです。
     */
    private byte knDnFlg;

    /**
     * 監視下限しきい値設定値です。
     */
    private BigDecimal knDnValue;

    /**
     * 監視下限しきい値警報種別CDです。
     */
    private short knDnKhsbtCd;

    /**
     * 監視下限しきい値対応分類CDです。
     */
    private short knDnThbriCd;

    /**
     * 監視下限しきい値停電マスクフラグです。
     */
    private byte knDnTmaskFlg;

    /**
     * 監視下限しきい値作業警報マスクフラグです。
     */
    private byte knDnMaskFlg;

    /**
     * 監視下限しきい値自動配信対象フラグです。
     */
    private byte knDnDelivFlg;

    /**
     * 監視下限しきい値自動対応管理フラグです。
     */
    private byte knDnTaioFlg;

    /**
     * 監視下限しきい値マクロ警報対象フラグです。
     */
    private byte knDnMacroFlg;

    /**
     * 保全上限しきい値対象フラグです。
     */
    private byte hzUpFlg;

    /**
     * 保全上限しきい値設定値です。
     */
    private BigDecimal hzUpValue;

    /**
     * 保全上限しきい値警報種別CDです。
     */
    private short hzUpKhsbtCd;

    /**
     * 保全上限しきい値対応分類CDです。
     */
    private short hzUpThbriCd;

    /**
     * 保全上限しきい値停電マスクフラグです。
     */
    private byte hzUpTmaskFlg;

    /**
     * 保全上限しきい値作業警報マスクフラグです。
     */
    private byte hzUpMaskFlg;

    /**
     * 保全上限しきい値自動配信対象フラグです。
     */
    private byte hzUpDelivFlg;

    /**
     * 保全上限しきい値自動対応管理フラグです。
     */
    private byte hzUpTaioFlg;

    /**
     * 保全上限しきい値マクロ警報対象フラグです。
     */
    private byte hzUpMacroFlg;

    /**
     * 保全下限しきい値対象フラグです。
     */
    private byte hzDnFlg;

    /**
     * 保全下限しきい値設定値です。
     */
    private BigDecimal hzDnValue;

    /**
     * 保全下限しきい値警報種別CDです。
     */
    private short hzDnKhsbtCd;

    /**
     * 保全下限しきい値対応分類CDです。
     */
    private short hzDnThbriCd;

    /**
     * 保全下限しきい値停電マスクフラグです。
     */
    private byte hzDnTmaskFlg;

    /**
     * 保全下限しきい値作業警報マスクフラグです。
     */
    private byte hzDnMaskFlg;

    /**
     * 保全下限しきい値自動配信対象フラグです。
     */
    private byte hzDnDelivFlg;

    /**
     * 保全下限しきい値自動対応管理フラグです。
     */
    private byte hzDnTaioFlg;

    /**
     * 保全下限しきい値マクロ警報対象フラグです。
     */
    private byte hzDnMacroFlg;

    /**
     * 計測内容名称です。
     */
    private String keisokuNm;

    /**
     * 計測単位名称です。
     */
    private String keisokutaniNm;

    /**
     * 極性です。
     */
    private String kyokusei;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNmA;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNmB;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNmC;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNmD;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNmA;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNmB;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNmC;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNmD;



    /**
     * <p>[概 要] 計測IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測ID
     */
    public String getKeisokuId() {
        return keisokuId;
    }

    /**
     * <p>[概 要] 計測IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuId 計測ID
     */
    public void setKeisokuId(String newKeisokuId) {
        keisokuId = newKeisokuId;
    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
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
     * <p>[概 要] 計測内容CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容CD
     */
    public int getKeisokuCd() {
        return keisokuCd;
    }

    /**
     * <p>[概 要] 計測内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuCd 計測内容CD
     */
    public void setKeisokuCd(int newKeisokuCd) {
        keisokuCd = newKeisokuCd;
    }

    /**
     * <p>[概 要] 計測端子種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測端子種別CD
     */
    public byte getKeisokutansisbtCd() {
        return keisokutansisbtCd;
    }

    /**
     * <p>[概 要] 計測端子種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutansisbtCd 計測端子種別CD
     */
    public void setKeisokutansisbtCd(byte newKeisokutansisbtCd) {
        keisokutansisbtCd = newKeisokutansisbtCd;
    }

    /**
     * <p>[概 要] 計測単位CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位CD
     */
    public short getKeisokutaniCd() {
        return keisokutaniCd;
    }

    /**
     * <p>[概 要] 計測単位CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniCd 計測単位CD
     */
    public void setKeisokutaniCd(short newKeisokutaniCd) {
        keisokutaniCd = newKeisokutaniCd;
    }

    /**
     * <p>[概 要] 倍率を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 倍率
     */
    public BigDecimal getBairitu() {
        return bairitu;
    }

    /**
     * <p>[概 要] 倍率を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBairitu 倍率
     */
    public void setBairitu(BigDecimal newBairitu) {
        bairitu = newBairitu;
    }

    /**
     * <p>[概 要] OIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return OID
     */
    public String getOid() {
        return oid;
    }

    /**
     * <p>[概 要] OIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOid OID
     */
    public void setOid(String newOid) {
        oid = newOid;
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
     * <p>[概 要] 監視上限しきい値対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpFlg 監視上限しきい値対象フラグ
     */
    public void setKnUpFlg(byte newKnUpFlg) {
        knUpFlg = newKnUpFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値設定値
     */
    public BigDecimal getKnUpValue() {
        return knUpValue;
    }

    /**
     * <p>[概 要] 監視上限しきい値設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpValue 監視上限しきい値設定値
     */
    public void setKnUpValue(BigDecimal newKnUpValue) {
        knUpValue = newKnUpValue;
    }

    /**
     * <p>[概 要] 監視上限しきい値警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値警報種別CD
     */
    public short getKnUpKhsbtCd() {
        return knUpKhsbtCd;
    }

    /**
     * <p>[概 要] 監視上限しきい値警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpKhsbtCd 監視上限しきい値警報種別CD
     */
    public void setKnUpKhsbtCd(short newKnUpKhsbtCd) {
        knUpKhsbtCd = newKnUpKhsbtCd;
    }

    /**
     * <p>[概 要] 監視上限しきい値対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値対応分類CD
     */
    public short getKnUpThbriCd() {
        return knUpThbriCd;
    }

    /**
     * <p>[概 要] 監視上限しきい値対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpThbriCd 監視上限しきい値対応分類CD
     */
    public void setKnUpThbriCd(short newKnUpThbriCd) {
        knUpThbriCd = newKnUpThbriCd;
    }

    /**
     * <p>[概 要] 監視上限しきい値停電マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値停電マスクフラグ
     */
    public byte getKnUpTmaskFlg() {
        return knUpTmaskFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpTmaskFlg 監視上限しきい値停電マスクフラグ
     */
    public void setKnUpTmaskFlg(byte newKnUpTmaskFlg) {
        knUpTmaskFlg = newKnUpTmaskFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値作業警報マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値作業警報マスクフラグ
     */
    public byte getKnUpMaskFlg() {
        return knUpMaskFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値作業警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpMaskFlg 監視上限しきい値作業警報マスクフラグ
     */
    public void setKnUpMaskFlg(byte newKnUpMaskFlg) {
        knUpMaskFlg = newKnUpMaskFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値自動配信対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値自動配信対象フラグ
     */
    public byte getKnUpDelivFlg() {
        return knUpDelivFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値自動配信対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpDelivFlg 監視上限しきい値自動配信対象フラグ
     */
    public void setKnUpDelivFlg(byte newKnUpDelivFlg) {
        knUpDelivFlg = newKnUpDelivFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値自動対応管理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値自動対応管理フラグ
     */
    public byte getKnUpTaioFlg() {
        return knUpTaioFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpTaioFlg 監視上限しきい値自動対応管理フラグ
     */
    public void setKnUpTaioFlg(byte newKnUpTaioFlg) {
        knUpTaioFlg = newKnUpTaioFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値マクロ警報対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値マクロ警報対象フラグ
     */
    public byte getKnUpMacroFlg() {
        return knUpMacroFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値マクロ警報対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpMacroFlg 監視上限しきい値マクロ警報対象フラグ
     */
    public void setKnUpMacroFlg(byte newKnUpMacroFlg) {
        knUpMacroFlg = newKnUpMacroFlg;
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
     * <p>[概 要] 監視下限しきい値対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnFlg 監視下限しきい値対象フラグ
     */
    public void setKnDnFlg(byte newKnDnFlg) {
        knDnFlg = newKnDnFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値設定値
     */
    public BigDecimal getKnDnValue() {
        return knDnValue;
    }

    /**
     * <p>[概 要] 監視下限しきい値設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnValue 監視下限しきい値設定値
     */
    public void setKnDnValue(BigDecimal newKnDnValue) {
        knDnValue = newKnDnValue;
    }

    /**
     * <p>[概 要] 監視下限しきい値警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値警報種別CD
     */
    public short getKnDnKhsbtCd() {
        return knDnKhsbtCd;
    }

    /**
     * <p>[概 要] 監視下限しきい値警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnKhsbtCd 監視下限しきい値警報種別CD
     */
    public void setKnDnKhsbtCd(short newKnDnKhsbtCd) {
        knDnKhsbtCd = newKnDnKhsbtCd;
    }

    /**
     * <p>[概 要] 監視下限しきい値対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値対応分類CD
     */
    public short getKnDnThbriCd() {
        return knDnThbriCd;
    }

    /**
     * <p>[概 要] 監視下限しきい値対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnThbriCd 監視下限しきい値対応分類CD
     */
    public void setKnDnThbriCd(short newKnDnThbriCd) {
        knDnThbriCd = newKnDnThbriCd;
    }

    /**
     * <p>[概 要] 監視下限しきい値停電マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値停電マスクフラグ
     */
    public byte getKnDnTmaskFlg() {
        return knDnTmaskFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnTmaskFlg 監視下限しきい値停電マスクフラグ
     */
    public void setKnDnTmaskFlg(byte newKnDnTmaskFlg) {
        knDnTmaskFlg = newKnDnTmaskFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値作業警報マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値作業警報マスクフラグ
     */
    public byte getKnDnMaskFlg() {
        return knDnMaskFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値作業警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnMaskFlg 監視下限しきい値作業警報マスクフラグ
     */
    public void setKnDnMaskFlg(byte newKnDnMaskFlg) {
        knDnMaskFlg = newKnDnMaskFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値自動配信対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値自動配信対象フラグ
     */
    public byte getKnDnDelivFlg() {
        return knDnDelivFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値自動配信対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnDelivFlg 監視下限しきい値自動配信対象フラグ
     */
    public void setKnDnDelivFlg(byte newKnDnDelivFlg) {
        knDnDelivFlg = newKnDnDelivFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値自動対応管理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値自動対応管理フラグ
     */
    public byte getKnDnTaioFlg() {
        return knDnTaioFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnTaioFlg 監視下限しきい値自動対応管理フラグ
     */
    public void setKnDnTaioFlg(byte newKnDnTaioFlg) {
        knDnTaioFlg = newKnDnTaioFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値マクロ警報対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値マクロ警報対象フラグ
     */
    public byte getKnDnMacroFlg() {
        return knDnMacroFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値マクロ警報対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnMacroFlg 監視下限しきい値マクロ警報対象フラグ
     */
    public void setKnDnMacroFlg(byte newKnDnMacroFlg) {
        knDnMacroFlg = newKnDnMacroFlg;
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
     * <p>[概 要] 保全上限しきい値対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpFlg 保全上限しきい値対象フラグ
     */
    public void setHzUpFlg(byte newHzUpFlg) {
        hzUpFlg = newHzUpFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値設定値
     */
    public BigDecimal getHzUpValue() {
        return hzUpValue;
    }

    /**
     * <p>[概 要] 保全上限しきい値設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpValue 保全上限しきい値設定値
     */
    public void setHzUpValue(BigDecimal newHzUpValue) {
        hzUpValue = newHzUpValue;
    }

    /**
     * <p>[概 要] 保全上限しきい値警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値警報種別CD
     */
    public short getHzUpKhsbtCd() {
        return hzUpKhsbtCd;
    }

    /**
     * <p>[概 要] 保全上限しきい値警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpKhsbtCd 保全上限しきい値警報種別CD
     */
    public void setHzUpKhsbtCd(short newHzUpKhsbtCd) {
        hzUpKhsbtCd = newHzUpKhsbtCd;
    }

    /**
     * <p>[概 要] 保全上限しきい値対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値対応分類CD
     */
    public short getHzUpThbriCd() {
        return hzUpThbriCd;
    }

    /**
     * <p>[概 要] 保全上限しきい値対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpThbriCd 保全上限しきい値対応分類CD
     */
    public void setHzUpThbriCd(short newHzUpThbriCd) {
        hzUpThbriCd = newHzUpThbriCd;
    }

    /**
     * <p>[概 要] 保全上限しきい値停電マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値停電マスクフラグ
     */
    public byte getHzUpTmaskFlg() {
        return hzUpTmaskFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpTmaskFlg 保全上限しきい値停電マスクフラグ
     */
    public void setHzUpTmaskFlg(byte newHzUpTmaskFlg) {
        hzUpTmaskFlg = newHzUpTmaskFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値作業警報マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値作業警報マスクフラグ
     */
    public byte getHzUpMaskFlg() {
        return hzUpMaskFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値作業警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpMaskFlg 保全上限しきい値作業警報マスクフラグ
     */
    public void setHzUpMaskFlg(byte newHzUpMaskFlg) {
        hzUpMaskFlg = newHzUpMaskFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値自動配信対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値自動配信対象フラグ
     */
    public byte getHzUpDelivFlg() {
        return hzUpDelivFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値自動配信対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpDelivFlg 保全上限しきい値自動配信対象フラグ
     */
    public void setHzUpDelivFlg(byte newHzUpDelivFlg) {
        hzUpDelivFlg = newHzUpDelivFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値自動対応管理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値自動対応管理フラグ
     */
    public byte getHzUpTaioFlg() {
        return hzUpTaioFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpTaioFlg 保全上限しきい値自動対応管理フラグ
     */
    public void setHzUpTaioFlg(byte newHzUpTaioFlg) {
        hzUpTaioFlg = newHzUpTaioFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値マクロ警報対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値マクロ警報対象フラグ
     */
    public byte getHzUpMacroFlg() {
        return hzUpMacroFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値マクロ警報対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpMacroFlg 保全上限しきい値マクロ警報対象フラグ
     */
    public void setHzUpMacroFlg(byte newHzUpMacroFlg) {
        hzUpMacroFlg = newHzUpMacroFlg;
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
     * <p>[概 要] 保全下限しきい値対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnFlg 保全下限しきい値対象フラグ
     */
    public void setHzDnFlg(byte newHzDnFlg) {
        hzDnFlg = newHzDnFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値設定値
     */
    public BigDecimal getHzDnValue() {
        return hzDnValue;
    }

    /**
     * <p>[概 要] 保全下限しきい値設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnValue 保全下限しきい値設定値
     */
    public void setHzDnValue(BigDecimal newHzDnValue) {
        hzDnValue = newHzDnValue;
    }

    /**
     * <p>[概 要] 保全下限しきい値警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値警報種別CD
     */
    public short getHzDnKhsbtCd() {
        return hzDnKhsbtCd;
    }

    /**
     * <p>[概 要] 保全下限しきい値警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnKhsbtCd 保全下限しきい値警報種別CD
     */
    public void setHzDnKhsbtCd(short newHzDnKhsbtCd) {
        hzDnKhsbtCd = newHzDnKhsbtCd;
    }

    /**
     * <p>[概 要] 保全下限しきい値対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値対応分類CD
     */
    public short getHzDnThbriCd() {
        return hzDnThbriCd;
    }

    /**
     * <p>[概 要] 保全下限しきい値対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnThbriCd 保全下限しきい値対応分類CD
     */
    public void setHzDnThbriCd(short newHzDnThbriCd) {
        hzDnThbriCd = newHzDnThbriCd;
    }

    /**
     * <p>[概 要] 保全下限しきい値停電マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値停電マスクフラグ
     */
    public byte getHzDnTmaskFlg() {
        return hzDnTmaskFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnTmaskFlg 保全下限しきい値停電マスクフラグ
     */
    public void setHzDnTmaskFlg(byte newHzDnTmaskFlg) {
        hzDnTmaskFlg = newHzDnTmaskFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値作業警報マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値作業警報マスクフラグ
     */
    public byte getHzDnMaskFlg() {
        return hzDnMaskFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値作業警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnMaskFlg 保全下限しきい値作業警報マスクフラグ
     */
    public void setHzDnMaskFlg(byte newHzDnMaskFlg) {
        hzDnMaskFlg = newHzDnMaskFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値自動配信対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値自動配信対象フラグ
     */
    public byte getHzDnDelivFlg() {
        return hzDnDelivFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値自動配信対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnDelivFlg 保全下限しきい値自動配信対象フラグ
     */
    public void setHzDnDelivFlg(byte newHzDnDelivFlg) {
        hzDnDelivFlg = newHzDnDelivFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値自動対応管理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値自動対応管理フラグ
     */
    public byte getHzDnTaioFlg() {
        return hzDnTaioFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnTaioFlg 保全下限しきい値自動対応管理フラグ
     */
    public void setHzDnTaioFlg(byte newHzDnTaioFlg) {
        hzDnTaioFlg = newHzDnTaioFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値マクロ警報対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値マクロ警報対象フラグ
     */
    public byte getHzDnMacroFlg() {
        return hzDnMacroFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値マクロ警報対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnMacroFlg 保全下限しきい値マクロ警報対象フラグ
     */
    public void setHzDnMacroFlg(byte newHzDnMacroFlg) {
        hzDnMacroFlg = newHzDnMacroFlg;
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
     * <p>[概 要] 計測内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuNm 計測内容名称
     */
    public void setKeisokuNm(String newKeisokuNm) {
        keisokuNm = newKeisokuNm;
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
     * <p>[概 要] 計測単位名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniNm 計測単位名称
     */
    public void setKeisokutaniNm(String newKeisokutaniNm) {
        keisokutaniNm = newKeisokutaniNm;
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
     * <p>[概 要] 極性を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyokusei 極性
     */
    public void setKyokusei(String newKyokusei) {
        kyokusei = newKyokusei;
    }

    /**
     * <p>[概 要] 警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getKeihousbtNmA() {
        return keihousbtNmA;
    }

    /**
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtNmA 警報種別名称
     */
    public void setKeihousbtNmA(String newKeihousbtNmA) {
        keihousbtNmA = newKeihousbtNmA;
    }

    /**
     * <p>[概 要] 警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getKeihousbtNmB() {
        return keihousbtNmB;
    }

    /**
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtNmB 警報種別名称
     */
    public void setKeihousbtNmB(String newKeihousbtNmB) {
        keihousbtNmB = newKeihousbtNmB;
    }

    /**
     * <p>[概 要] 警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getKeihousbtNmC() {
        return keihousbtNmC;
    }

    /**
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtNmC 警報種別名称
     */
    public void setKeihousbtNmC(String newKeihousbtNmC) {
        keihousbtNmC = newKeihousbtNmC;
    }

    /**
     * <p>[概 要] 警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getKeihousbtNmD() {
        return keihousbtNmD;
    }

    /**
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtNmD 警報種別名称
     */
    public void setKeihousbtNmD(String newKeihousbtNmD) {
        keihousbtNmD = newKeihousbtNmD;
    }

    /**
     * <p>[概 要] 対応分類名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    public String getTaioubunruiNmA() {
        return taioubunruiNmA;
    }

    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNmA 対応分類名称
     */
    public void setTaioubunruiNmA(String newTaioubunruiNmA) {
        taioubunruiNmA = newTaioubunruiNmA;
    }

    /**
     * <p>[概 要] 対応分類名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    public String getTaioubunruiNmB() {
        return taioubunruiNmB;
    }

    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNmB 対応分類名称
     */
    public void setTaioubunruiNmB(String newTaioubunruiNmB) {
        taioubunruiNmB = newTaioubunruiNmB;
    }

    /**
     * <p>[概 要] 対応分類名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    public String getTaioubunruiNmC() {
        return taioubunruiNmC;
    }

    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNmC 対応分類名称
     */
    public void setTaioubunruiNmC(String newTaioubunruiNmC) {
        taioubunruiNmC = newTaioubunruiNmC;
    }

    /**
     * <p>[概 要] 対応分類名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    public String getTaioubunruiNmD() {
        return taioubunruiNmD;
    }

    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNmD 対応分類名称
     */
    public void setTaioubunruiNmD(String newTaioubunruiNmD) {
        taioubunruiNmD = newTaioubunruiNmD;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("measInfoGetBO = [");
        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", keisokuId = ");
        sb.append(keisokuId);
        sb.append(", keisokuCd = ");
        sb.append(keisokuCd);
        sb.append(", keisokutansisbtCd = ");
        sb.append(keisokutansisbtCd);
        sb.append(", keisokutaniCd = ");
        sb.append(keisokutaniCd);
        sb.append(", bairitu = ");
        sb.append(bairitu);
        sb.append(", oid = ");
        sb.append(oid);
        sb.append(", knUpFlg = ");
        sb.append(knUpFlg);
        sb.append(", knUpValue = ");
        sb.append(knUpValue);
        sb.append(", knUpKhsbtCd = ");
        sb.append(knUpKhsbtCd);
        sb.append(", knUpThbriCd = ");
        sb.append(knUpThbriCd);
        sb.append(", knUpTmaskFlg = ");
        sb.append(knUpTmaskFlg);
        sb.append(", knUpMaskFlg = ");
        sb.append(knUpMaskFlg);
        sb.append(", knUpDelivFlg = ");
        sb.append(knUpDelivFlg);
        sb.append(", knUpTaioFlg = ");
        sb.append(knUpTaioFlg);
        sb.append(", knUpMacroFlg = ");
        sb.append(knUpMacroFlg);
        sb.append(", knDnFlg = ");
        sb.append(knDnFlg);
        sb.append(", knDnValue = ");
        sb.append(knDnValue);
        sb.append(", knDnKhsbtCd = ");
        sb.append(knDnKhsbtCd);
        sb.append(", knDnThbriCd = ");
        sb.append(knDnThbriCd);
        sb.append(", knDnTmaskFlg = ");
        sb.append(knDnTmaskFlg);
        sb.append(", knDnMaskFlg = ");
        sb.append(knDnMaskFlg);
        sb.append(", knDnDelivFlg = ");
        sb.append(knDnDelivFlg);
        sb.append(", knDnTaioFlg = ");
        sb.append(knDnTaioFlg);
        sb.append(", knDnMacroFlg = ");
        sb.append(knDnMacroFlg);
        sb.append(", hzUpFlg = ");
        sb.append(hzUpFlg);
        sb.append(", hzUpValue = ");
        sb.append(hzUpValue);
        sb.append(", hzUpKhsbtCd = ");
        sb.append(hzUpKhsbtCd);
        sb.append(", hzUpThbriCd = ");
        sb.append(hzUpThbriCd);
        sb.append(", hzUpTmaskFlg = ");
        sb.append(hzUpTmaskFlg);
        sb.append(", hzUpMaskFlg = ");
        sb.append(hzUpMaskFlg);
        sb.append(", hzUpDelivFlg = ");
        sb.append(hzUpDelivFlg);
        sb.append(", hzUpTaioFlg = ");
        sb.append(hzUpTaioFlg);
        sb.append(", hzUpMacroFlg = ");
        sb.append(hzUpMacroFlg);
        sb.append(", hzDnFlg = ");
        sb.append(hzDnFlg);
        sb.append(", hzDnValue = ");
        sb.append(hzDnValue);
        sb.append(", hzDnKhsbtCd = ");
        sb.append(hzDnKhsbtCd);
        sb.append(", hzDnThbriCd = ");
        sb.append(hzDnThbriCd);
        sb.append(", hzDnTmaskFlg = ");
        sb.append(hzDnTmaskFlg);
        sb.append(", hzDnMaskFlg = ");
        sb.append(hzDnMaskFlg);
        sb.append(", hzDnDelivFlg = ");
        sb.append(hzDnDelivFlg);
        sb.append(", hzDnTaioFlg = ");
        sb.append(hzDnTaioFlg);
        sb.append(", hzDnMacroFlg = ");
        sb.append(hzDnMacroFlg);
        sb.append(", keisokuNm = ");
        sb.append(keisokuNm);
        sb.append(", kyokusei = ");
        sb.append(kyokusei);
        sb.append(", keisokutaniNm = ");
        sb.append(keisokutaniNm);
        sb.append(", keihousbtNmA = ");
        sb.append(keihousbtNmA);
        sb.append(", keihousbtNmB = ");
        sb.append(keihousbtNmB);
        sb.append(", keihousbtNmC = ");
        sb.append(keihousbtNmC);
        sb.append(", keihousbtNmD = ");
        sb.append(keihousbtNmD);
        sb.append(", taioubunruiNmA = ");
        sb.append(taioubunruiNmA);
        sb.append(", taioubunruiNmB = ");
        sb.append(taioubunruiNmB);
        sb.append(", taioubunruiNmC = ");
        sb.append(taioubunruiNmC);
        sb.append(", taioubunruiNmD = ");
        sb.append(taioubunruiNmD);
        sb.append("]");

        return sb.toString();

    }
}

/*
 * $Log: MeasInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
