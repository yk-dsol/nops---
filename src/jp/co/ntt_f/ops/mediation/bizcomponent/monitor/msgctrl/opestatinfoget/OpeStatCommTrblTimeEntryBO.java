package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.opestatinfoget;

import java.sql.Timestamp;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 運転状態登録情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
final class OpeStatCommTrblTimeEntryBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatCommTrblTimeEntryBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ＳＮＭＰ通信異常通知フラグです。
     * ＭＵＲＥ通信異常通知電文の場合：false
     * ＳＮＭＰ通信異常通知電文の場合：true
     */
    private boolean snmpFlg = false;

    /**
     * 運転状態IDです。
     */
    private long untnId = NullValueConstants.LONG_NULL;

    /**
     * 時計情報です。
     */
    private Timestamp time;

    /**
     * RE･UA番号です。
     */
    private int reUaNo = NullValueConstants.INT_NULL;

    /**
     * 結果です。
     */
    private String kekka;

    /**
     * エラーCDです。
     */
    private String errorCd;

    /**
     * 継続フラグです。
     */
    private int kizokuFlg = NullValueConstants.INT_NULL;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;

    /**
     * センタ接続装置IDです。
     */
    private String centerDivId;

    /**
     * 現用フラグです。
     */
    private int genyouFlg = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 情報転送装置IDです。
     */
    private String xferId;

    /**
     * 情報転送装置ユニットIDです。
     */
    private String xferunitId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatCommTrblTimeEntryBO() {
    }

    /**
     * <p>[概 要] ＳＮＭＰ通信異常通知フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＳＮＭＰ通信異常通知フラグ
     */
    public boolean getSnmpFlg() {

        return snmpFlg;
    }

    /**
     * <p>[概 要] ＳＮＭＰ通信異常通知フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSnmpFlg ＳＮＭＰ通信異常通知フラグ
     */
    public void setSnmpFlg(boolean newSnmpFlg) {

        snmpFlg = newSnmpFlg;
    }

    /**
     * <p>[概 要] 運転状態IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態ID
     */
    public long getUntnId() {
        return untnId;
    }

    /**
     * <p>[概 要] 運転状態IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntnId 運転状態ID
     */
    public void setUntnId(long newUntnId) {
        untnId = newUntnId;
    }

    /**
     * <p>[概 要] 時計情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報
     */
    public Timestamp getTime() {
        return time;
    }

    /**
     * <p>[概 要] 時計情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTime 時計情報
     */
    public void setTime(Timestamp newTime) {
        time = newTime;
    }

    /**
     * <p>[概 要] 結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果
     */
    public String getKekka() {
        return kekka;
    }

    /**
     * <p>[概 要] 結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKekka 結果
     */
    public void setKekka(String newKekka) {
        kekka = newKekka;
    }

    /**
     * <p>[概 要] エラーCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーCD
     */
    public String getErrorCd() {
        return errorCd;
    }

    /**
     * <p>[概 要] エラーCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorCd エラーCD
     */
    public void setErrorCd(String newErrorCd) {
        errorCd = newErrorCd;
    }

    /**
     * <p>[概 要] 継続フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 継続フラグ
     */
    public int getKizokuFlg() {
        return kizokuFlg;
    }

    /**
     * <p>[概 要] 継続フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKizokuFlg 継続フラグ
     */
    public void setKizokuFlg(int newKizokuFlg) {
        kizokuFlg = newKizokuFlg;
    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public String getRecUpdateId() {
        return recUpdateId;
    }

    /**
     * <p>[概 要] レコード更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId レコード更新者
     */
    public void setRecUpdateId(String newRecUpdateId) {
        recUpdateId = newRecUpdateId;
    }

    /**
     * <p>[概 要] センタ接続装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ID
     */
    public String getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] センタ接続装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置ID
     */
    public void setCenterDivId(String newCenterDivId) {
        centerDivId = newCenterDivId;
    }

    /**
     * <p>[概 要] 現用フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現用フラグ
     */
    public int getGenyouFlg() {
        return genyouFlg;
    }

    /**
     * <p>[概 要] 現用フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenyouFlg 現用フラグ
     */
    public void setGenyouFlg(int newGenyouFlg) {
        genyouFlg = newGenyouFlg;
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
     * <p>[概 要] RE･UA番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE･UA番号
     */
    public int getReUaNo() {
        return reUaNo;
    }

    /**
     * <p>[概 要] RE･UA番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReUaNo RE･UA番号
     */
    public void setReUaNo(int newReUaNo) {
        reUaNo = newReUaNo;
    }

    /**
     * <p>[概 要] 情報転送装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ID
     */
    public String getXferId() {

        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ID
     */
    public void setXferId(String newXferId) {

        xferId = newXferId;
    }

    /**
     * <p>[概 要] 情報転送装置ユニットIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ユニットID
     */
    public String getXferunitId() {

        return xferunitId;
    }

    /**
     * <p>[概 要] 情報転送装置ユニットIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferunitId 情報転送装置ユニットID
     */
    public void setXferunitId(String newXferunitId) {

        xferunitId = newXferunitId;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("snmpFlg = ");
        sb.append(snmpFlg);
        sb.append(", untnId = ");
        sb.append(untnId);
        sb.append(", time = ");
        sb.append(time);
        sb.append(", reUaNo = ");
        sb.append(reUaNo);
        sb.append(", kekka = ");
        sb.append(kekka);
        sb.append(", errorCd = ");
        sb.append(errorCd);
        sb.append(", kizokuFlg = ");
        sb.append(kizokuFlg);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);
        sb.append(", centerDivId = ");
        sb.append(centerDivId);
        sb.append(", genyouFlg = ");
        sb.append(genyouFlg);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", xferId = ");
        sb.append(xferId);
        sb.append(", xferunitId = ");
        sb.append(xferunitId);
        return sb.toString();
    }
}
/*
 * $Log: OpeStatCommTrblTimeEntryBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
