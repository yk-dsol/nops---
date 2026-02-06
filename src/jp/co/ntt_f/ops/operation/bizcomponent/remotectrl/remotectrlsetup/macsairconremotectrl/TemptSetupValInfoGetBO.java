package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 温度設定値情報の取得格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class TemptSetupValInfoGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TemptSetupValInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 温度情報グループIDです。
     */
    private long ondgId = NullValueConstants.LONG_NULL;

    //--------------------------------------------------------------------------

    /**
     * 時計情報
     */
    private Timestamp time;

    /**
     * エラーCDです。
     */
    private String errorCd;

    /**
     * ゾーン番号です。
     */
    private String zoneNo;

    /**
     * MACS空調ユニット番号です。
     */
    private String unitNo;

    /**
     * 受付結果CDです。
     */
    private int uketukeCd = NullValueConstants.INT_NULL;

    /**
     * 室内温度です。
     */
    private String ondo;

    /**
     * 運転モードCDです。
     */
    private int untnCd = NullValueConstants.INT_NULL;

    /**
     * 状態情報です。
     */
    private String jyotai;

    /**
     * 状態情報CDです。
     */
    private int jyotaiCd = NullValueConstants.INT_NULL;

    /**
     * 吸込み温度設定値です。
     */
    private String ondoSetS;

    /**
     * 吹出し温度設定値です。
     */
    private String ondoSetH;

    /**
     * メッセージ内容です。
     */
    private String messageNyu;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TemptSetupValInfoGetBO() {

        super();
    }


    /**
     * <p>[概 要] 温度情報グループIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度情報グループID
     */
    public long getOndgId() {

        return ondgId;
    }


    /**
     * <p>[概 要] 温度情報グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndgId 温度情報グループID
     */
    public void setOndgId(long newOndgId) {

        ondgId = newOndgId;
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
     * <p>[概 要] 時計情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報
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
     * <p>[概 要] ゾーン番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ゾーン番号
     */
    public String getZoneNo() {

        return zoneNo;
    }


    /**
     * <p>[概 要] ゾーン番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZoneNo ゾーン番号
     */
    public void setZoneNo(String newZoneNo) {

        zoneNo = newZoneNo;
    }


    /**
     * <p>[概 要] MACS空調ユニット番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MACS空調ユニット番号
     */
    public String getUnitNo() {

        return unitNo;
    }


    /**
     * <p>[概 要] MACS空調ユニット番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitNo MACS空調ユニット番号
     */
    public void setUnitNo(String newUnitNo) {

        unitNo = newUnitNo;
    }


    /**
     * <p>[概 要] 受付結果CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受付結果CD
     */
    public int getUketukeCd() {

        return uketukeCd;
    }


    /**
     * <p>[概 要] 受付結果CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUketukeCd 受付結果CD
     */
    public void setUketukeCd(int newUketukeCd) {

        uketukeCd = newUketukeCd;
    }


    /**
     * <p>[概 要] 室内温度を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 室内温度
     */
    public String getOndo() {

        return ondo;
    }


    /**
     * <p>[概 要] 室内温度を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndo 室内温度
     */
    public void setOndo(String newOndo) {

        ondo = newOndo;
    }


    /**
     * <p>[概 要] 運転モードCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転モードCD
     */
    public int getUntnCd() {

        return untnCd;
    }


    /**
     * <p>[概 要] 運転モードCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntnCd 運転モードCD
     */
    public void setUntnCd(int newUntnCd) {

        untnCd = newUntnCd;
    }


    /**
     * <p>[概 要] 状態情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状態情報
     */
    public String getJyotai() {

        return jyotai;
    }


    /**
     * <p>[概 要] 状態情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJyotai 状態情報CD
     */
    public void setJyotai(String newJyotai) {

        jyotai = newJyotai;
    }


    /**
     * <p>[概 要] 状態情報CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状態情報CD
     */
    public int getJyotaiCd() {

        return jyotaiCd;
    }


    /**
     * <p>[概 要] 状態情報CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJyotaiCd 状態情報CD
     */
    public void setJyotaiCd(int newJyotaiCd) {

        jyotaiCd = newJyotaiCd;
    }


    /**
     * <p>[概 要] 吸込み温度設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 吸込み温度設定値
     */
    public String getOndoSetS() {

        return ondoSetS;
    }


    /**
     * <p>[概 要] 吸込み温度設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoSetS 吸込み温度設定値
     */
    public void setOndoSetS(String newOndoSetS) {

        ondoSetS = newOndoSetS;
    }


    /**
     * <p>[概 要] 吹出し温度設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 吹出し温度設定値
     */
    public String getOndoSetH() {

        return ondoSetH;
    }


    /**
     * <p>[概 要] 吹出し温度設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoSetH 吹出し温度設定値
     */
    public void setOndoSetH(String newOndoSetH) {

        ondoSetH = newOndoSetH;
    }


    /**
     * <p>[概 要] メッセージ内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージ内容
     */
    public String getMessageNyu() {

        return messageNyu;
    }


    /**
     * <p>[概 要] メッセージ内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessageNyu メッセージ内容
     */
    public void setMessageNyu(String newMessageNyu) {

        messageNyu = newMessageNyu;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(", time = ");
        sb.append(time);
        sb.append(", ondgId = ");
        sb.append(ondgId);
        sb.append(", errorCd = ");
        sb.append(errorCd);
        sb.append(", zoneNo = ");
        sb.append(zoneNo);
        sb.append(", unitNo = ");
        sb.append(unitNo);
        sb.append(", uketukeCd = ");
        sb.append(uketukeCd);
        sb.append(", ondo = ");
        sb.append(ondo);
        sb.append(", untnCd = ");
        sb.append(untnCd);
        sb.append(", jyotai = ");
        sb.append(jyotai);
        sb.append(", jyotaiCd = ");
        sb.append(jyotaiCd);
        sb.append(", ondoSetS = ");
        sb.append(ondoSetS);
        sb.append(", ondoSetH = ");
        sb.append(ondoSetH);
        sb.append(", messageNyu = ");
        sb.append(messageNyu);
        return sb.toString();

    }
}
/*
 * $Log: TemptSetupValInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
