package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.battmeasinfoget;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 蓄電池計測情報収集対象監視装置取得情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/01 v3_1-437 新規。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/01 野崎 啓史 初版
 */
final class BatteryInfoTargetEquipGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BatteryInfoTargetEquipGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 起動時分です。
     */
    private String startTime = null;

    /**
     * 次回取得間隔日数です。
     */
    private int intervalDays = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * IPアドレスです。
     */
    private String ipAddress = null;

    /**
     * 排他制御有無です。
     */
    private int exclFlg = NullValueConstants.INT_NULL;

    /**
     * Noです。
     */
    private int no = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BatteryInfoTargetEquipGetBO() {
    }

    /**
     * <p>[概 要] 起動時分を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 起動時分
     */
    public String getStartTime() {
        return startTime;
    }

    /**
     * <p>[概 要] 起動時分を設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStartTime 起動時分
     */
    public void setStartTime(String newStartTime) {
        startTime = newStartTime;
    }

    /**
     * <p>[概 要] 次回取得間隔日数を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 次回取得間隔日数
     */
    public int getIntervalDays() {
        return intervalDays;
    }

    /**
     * <p>[概 要] 次回取得間隔日数を設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIntervalDays 次回取得間隔日数
     */
    public void setIntervalDays(int newIntervalDays) {
        intervalDays = newIntervalDays;
    }

    /**
     * <p>[概 要] 監視装置IDを返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] IPアドレスを返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IPアドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] IPアドレスを設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress IPアドレス
     */
    public void setIpAddress(String newIpAddress) {
        ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] 排他制御有無を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 排他制御有無
     */
    public int getExclFlg() {
        return exclFlg;
    }

    /**
     * <p>[概 要] 排他制御有無を設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newExclFlg 排他制御有無
     */
    public void setExclFlg(int newExclFlg) {
        exclFlg = newExclFlg;
    }

    /**
     * <p>[概 要] Noを返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return No
     */
    public int getNo() {
        return no;
    }

    /**
     * <p>[概 要] Noを設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNo No
     */
    public void setNo(int newNo) {
        no = newNo;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("startTime = ");
        sb.append(startTime);
        sb.append(", intervalDays = ");
        sb.append(intervalDays);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        sb.append(", exclFlg = ");
        sb.append(exclFlg);
        sb.append(", no = ");
        sb.append(no);
        return sb.toString();
    }
}
/*
 * $Log: BatteryInfoTargetEquipGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
