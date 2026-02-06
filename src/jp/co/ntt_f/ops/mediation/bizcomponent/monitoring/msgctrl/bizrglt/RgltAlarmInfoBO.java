package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.bizrglt;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.eis.node.group.RECommAlarmInfoBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 業務規制警報と情報転送装置UAの対応を保持します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class RgltAlarmInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RgltAlarmInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 情報転送装置UAです。
     */
    private short xferuaNo = NullValueConstants.SHORT_NULL;

    /**
     * 業務規制警報です。
     */
    private RECommAlarmInfoBO rgltAlarm = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RgltAlarmInfoBO() {
    }


    /**
     * <p>[概 要] 情報転送装置UAを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置UA
     */
    public short getXferuaNo() {
        return xferuaNo;
    }

    /**
     * <p>[概 要] 情報転送装置UAを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferuaNo 情報転送装置UA
     */
    public void setXferuaNo(short newXferuaNo) {
        xferuaNo = newXferuaNo;
    }

    /**
     * <p>[概 要] 業務規制警報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業務規制警報
     */
    public RECommAlarmInfoBO getRgltAlarm() {
        return rgltAlarm;
    }

    /**
     * <p>[概 要] 業務規制警報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRgltAlarm 業務規制警報
     */
    public void setRgltAlarm(RECommAlarmInfoBO newRgltAlarm) {
        rgltAlarm = newRgltAlarm;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("RgltAlarmInfoBO = [");
        sb.append("xferuaNo = ");
        sb.append(xferuaNo);
        sb.append(", rgltAlarm = ");
        sb.append(rgltAlarm);
        sb.append("]");


        return sb.toString();
    }

}

/*
 * $Log: RgltAlarmInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
