package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.aircontemptsetup;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ゾーン・ユニット情報取得処理用格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 */
public final class ZoneUnitGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ZoneUnitGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 要求管理IDです。
     */
    private long youkyukId = NullValueConstants.LONG_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * ゾーン番号です。
     */
    private String zoneNo;

    /**
     * 温度情報グループIDです。
     */
    private long ondgId = NullValueConstants.LONG_NULL;

    /**
     * 受付結果CDです。
     */
    private int uketukeCd = NullValueConstants.INT_NULL;

    /**
     * MACS空調ユニット番号です。
     */
    private String unitNo;

    /**
     * エラーコードです。
     */
    private int errCd = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ZoneUnitGetBO() {
    }

    /**
     * <p>[概 要] 要求管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ID
     */
    public long getYoukyukId() {
        return youkyukId;
    }

    /**
     * <p>[概 要] 要求管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ID
     */
    public void setYoukyukId(long newYoukyukId) {
        youkyukId = newYoukyukId;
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
     * <p>[概 要] エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーコード
     */
    public int getErrCd() {
        return errCd;
    }

    /**
     * <p>[概 要] エラーコード を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrCd エラーコード
     */
    public void setErrCd(int newErrCd) {

        errCd = newErrCd;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(", youkyukId = ");
        sb.append(youkyukId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", zoneNo = ");
        sb.append(zoneNo);
        sb.append(", ondgId = ");
        sb.append(ondgId);
        sb.append(", uketukeCd = ");
        sb.append(uketukeCd);
        sb.append(", unitNo = ");
        sb.append(unitNo);
        sb.append(", errCd = ");
        sb.append(errCd);
        return sb.toString();

    }
}

/*
 * $Log: ZoneUnitGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
