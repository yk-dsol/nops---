package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.measthrhlddvatinfo;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] しきい値情報検索用のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class ThrhldInfoSelectBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ThrhldInfoSelectBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 計測IDです。
     */
    private String keisokuId;

    /**
     * 計測しきい値設定値です。
     */
    private String sikiValue;

    /**
     * 警報種別ＣＤです。
     */
    private short keihousbtCd = NullValueConstants.SHORT_NULL;

    /**
     * 対応分類ＣＤです。
     */
    private short taioubunruiCd = NullValueConstants.SHORT_NULL;

    /**
     * 停電マスクフラグです。
     */
    private byte tidenMskFlg = NullValueConstants.BYTE_NULL;

    /**
     * 警報マスクフラグです。
     */
    private byte keihoMskFlg = NullValueConstants.BYTE_NULL;

    /**
     * 自動配信対象フラグです。
     */
    private byte autoDelivFlg = NullValueConstants.BYTE_NULL;

    /**
     * 自動対応管理フラグです。
     */
    private byte autoTaioFlg = NullValueConstants.BYTE_NULL;

    /**
     * 警報対象フラグです。
     */
    private byte macroFlg = NullValueConstants.BYTE_NULL;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNm;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNm;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ThrhldInfoSelectBO() {
        super();
    }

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
     * <p>[概 要] 計測しきい値設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測しきい値設定値
     */
    public String getSikiValue() {
        return sikiValue;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別ＣＤ
     */
    public short getKeihousbtCd() {
        return keihousbtCd;
    }

    /**
     * <p>[概 要] 対応分類ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類ＣＤ
     */
    public short getTaioubunruiCd() {
        return taioubunruiCd;
    }

    /**
     * <p>[概 要] 停電マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスクフラグ
     */
    public byte getTidenMskFlg() {
        return tidenMskFlg;
    }

    /**
     * <p>[概 要] 警報マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスクフラグ
     */
    public byte getKeihoMskFlg() {
        return keihoMskFlg;
    }

    /**
     * <p>[概 要] 自動配信対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自動配信対象フラグ
     */
    public byte getAutoDelivFlg() {
        return autoDelivFlg;
    }

    /**
     * <p>[概 要] 自動対応管理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自動対応管理フラグ
     */
    public byte getAutoTaioFlg() {
        return autoTaioFlg;
    }

    /**
     * <p>[概 要] 警報対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報対象フラグ
     */
    public byte getMacroFlg() {
        return macroFlg;
    }

    /**
     * <p>[概 要] 警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getKeihousbtNm() {
        return keihousbtNm;
    }

    /**
     * <p>[概 要] 対応分類名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    public String getTaioubunruiNm() {
        return taioubunruiNm;
    }

    /**
     * <p>[概 要] 計測IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuId 計測ID
     */
    public void setKeisokuId(String newKeisokuId) {
        this.keisokuId = newKeisokuId;
    }

    /**
     * <p>[概 要] 計測しきい値設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikiValue 計測しきい値設定値
     */
    public void setSikiValue(String newSikiValue) {
        this.sikiValue = newSikiValue;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別ＣＤ
     */
    public void setKeihousbtCd(short newKeihousbtCd) {
        this.keihousbtCd = newKeihousbtCd;
    }

    /**
     * <p>[概 要] 対応分類ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類ＣＤ
     */
    public void setTaioubunruiCd(short newTaioubunruiCd) {
        this.taioubunruiCd = newTaioubunruiCd;
    }

    /**
     * <p>[概 要] 停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenMskFlg 停電マスクフラグ
     */
    public void setTidenMskFlg(byte newTidenMskFlg) {
        this.tidenMskFlg = newTidenMskFlg;
    }

    /**
     * <p>[概 要] 警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMskFlg 警報マスクフラグ
     */
    public void setKeihoMskFlg(byte newKeihoMskFlg) {
        this.keihoMskFlg = newKeihoMskFlg;
    }

    /**
     * <p>[概 要] 自動配信対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAutoDelivFlg 自動配信対象フラグ
     */
    public void setAutoDelivFlg(byte newAutoDelivFlg) {
        this.autoDelivFlg = newAutoDelivFlg;
    }

    /**
     * <p>[概 要] 自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAutoTaioFlg 自動対応管理フラグ
     */
    public void setAutoTaioFlg(byte newAutoTaioFlg) {
        this.autoTaioFlg = newAutoTaioFlg;
    }

    /**
     * <p>[概 要] 警報対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacroFlg 警報対象フラグ
     */
    public void setMacroFlg(byte newMacroFlg) {
        this.macroFlg = newMacroFlg;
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
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNm 対応分類名称
     */
    public void setTaioubunruiNm(String newTaioubunruiNm) {
        this.taioubunruiNm = newTaioubunruiNm;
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
        sb.append("sikiValue = [");
        sb.append(sikiValue);
        sb.append("],");
        sb.append("keihousbtCd = [");
        sb.append(keihousbtCd);
        sb.append("],");
        sb.append("taioubunruiCd = [");
        sb.append(taioubunruiCd);
        sb.append("],");
        sb.append("tidenMskFlg = [");
        sb.append(tidenMskFlg);
        sb.append("],");
        sb.append("keihoMskFlg = [");
        sb.append(keihoMskFlg);
        sb.append("],");
        sb.append("autoDelivFlg = [");
        sb.append(autoDelivFlg);
        sb.append("],");
        sb.append("autoTaioFlg = [");
        sb.append(autoTaioFlg);
        sb.append("macroFlg = [");
        sb.append(macroFlg);
        sb.append("],");
        sb.append("keihousbtNm = [");
        sb.append(keihousbtNm);
        sb.append("],");
        sb.append("taioubunruiNm = [");
        sb.append(taioubunruiNm);
        sb.append("]");

        return sb.toString();
    }

}

/*
 * $Log: ThrhldInfoSelectBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

