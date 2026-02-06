package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.groundchg;

import jp.co.ntt_f.ops.message.eis.node.group.MeasValAlarmInfoBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測値作業情報検索用のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class MeasWorkInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasWorkInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 計測端子番号です。
     */
    private short keisokuNo;

    /**
     * 極性（ＤＢ）です。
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
     * 警報情報（計測値）グループです。
     */
    private MeasValAlarmInfoBO measValAlarmInfoBO;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MeasWorkInfoBO() {
        super();
    }

    /**
     * <p>[概 要] 計測端子番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測端子番号
     */
    public short getKeisokuNo() {
        return keisokuNo;
    }

    /**
     * <p>[概 要] 極性（ＤＢ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 極性（ＤＢ）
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
     * <p>[概 要] 警報情報（計測値）グループを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報情報（計測値）グループ
     */
    public MeasValAlarmInfoBO getMeasValAlarmInfoBO() {
        return measValAlarmInfoBO;
    }

    /**
     * <p>[概 要] 計測端子番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuNo 計測端子番号
     */
    public void setKeisokuNo(short newKeisokuNo) {
        keisokuNo = newKeisokuNo;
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
     * <p>[概 要] 警報情報（計測値）グループを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMeasValAlarmInfoBO 警報情報（計測値）グループ
     */
    public void setMeasValAlarmInfoBO(MeasValAlarmInfoBO newMeasValAlarmInfoBO) {
        measValAlarmInfoBO = newMeasValAlarmInfoBO;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("kyokusei = [");
        sb.append(kyokusei);
        sb.append("],");
        sb.append("bairitu = [");
        sb.append(bairitu);
        sb.append("],");
        sb.append("hosei = [");
        sb.append(hosei);
        sb.append("],");
        sb.append("measValAlarmInfoBO = [");
        sb.append(measValAlarmInfoBO);
        sb.append("]");

        return sb.toString();
    }

}

/*
 * $Log: MeasWorkInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

