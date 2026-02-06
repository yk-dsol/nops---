package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 温度設定値変更要求補完処理（要求）パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class ReqMACSAirconTemptSetupValChgReqEditParamBO
        extends AbstractMACSAirconRemoteCtrlComponentReqParamBO
        implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqMACSAirconTemptSetupValChgReqEditParamBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストから応答パラメータを取得するためのキーです。
     */
    public static final String PARAM_KEY = "REQ_MACS_AIRCON_AAAA_BO";

    /**
     * 温度情報グループIDです。
     */
    private long ondgId = NullValueConstants.LONG_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * 繰り返し数です。
     */
    private String roopCount = null;

    /**
     * ゾーン番号です。
     */
    private String zoneNo[] = null;

    /**
     * ユニット番号です。
     */
    private String unitNo[] = null;

    /**
     * 温度設定値です。
     */
    private String ondoSet[] = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 対象のＲＭＩ電文からノード間通信に必要な項目をコピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象のＲＭＩ電文
     */
    public ReqMACSAirconTemptSetupValChgReqEditParamBO(AbstractRmiRequestMessage requestMessage) {
        super(requestMessage);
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
     * <p>[概 要] 繰り返し数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し数
     */
    public String getRoopCount() {

        return roopCount;
    }

    /**
     * <p>[概 要] 繰り返し数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRoopCount 繰り返し数
     */
    public void setRoopCount(String newRoopCount) {

        roopCount = newRoopCount;
    }

    /**
     * <p>[概 要] ゾーン番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ゾーン番号
     */
    public String[] getZoneNo() {

        return zoneNo;
    }

    /**
     * <p>[概 要] ゾーン番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZoneNo ゾーン番号
     */
    public void setZoneNo(String[] newZoneNo) {

        zoneNo = newZoneNo;
    }

    /**
     * <p>[概 要] ユニット番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット番号
     */
    public String[] getUnitNo() {

        return unitNo;
    }

    /**
     * <p>[概 要] ユニット番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitNo ユニット番号
     */
    public void setUnitNo(String[] newUnitNo) {

        unitNo = newUnitNo;
    }

    /**
     * <p>[概 要] 温度設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度設定値
     */
    public String[] getOndoSet() {

        return ondoSet;
    }

    /**
     * <p>[概 要] 温度設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoSet 温度設定値
     */
    public void setOndoSet(String[] newOndoSet) {

        ondoSet = newOndoSet;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", ondgId = ");
        sb.append(ondgId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        if (zoneNo != null) {
            int length = zoneNo.length;
            for (int i = 0; i < length; i++) {
                sb.append(", zoneNo[");
                sb.append(i);
                sb.append("] = ");
                sb.append(zoneNo[i]);
            }
        } else {
            sb.append(", zoneNo[] = ");
            sb.append(zoneNo);
        }
        if (unitNo != null) {
            int length = unitNo.length;
            for (int i = 0; i < length; i++) {
                sb.append(", unitNo[");
                sb.append(i);
                sb.append("] = ");
                sb.append(unitNo[i]);
            }
        } else {
            sb.append(", unitNo[] = ");
            sb.append(unitNo);
        }
        if (ondoSet != null) {
            int length = ondoSet.length;
            for (int i = 0; i < length; i++) {
                sb.append(", ondoSet[");
                sb.append(i);
                sb.append("] = ");
                sb.append(ondoSet[i]);
            }
        } else {
            sb.append(", ondoSet[] = ");
            sb.append(ondoSet);
        }

        return sb.toString();

    }
}
/*
 * $Log: ReqMACSAirconTemptSetupValChgReqEditParamBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
