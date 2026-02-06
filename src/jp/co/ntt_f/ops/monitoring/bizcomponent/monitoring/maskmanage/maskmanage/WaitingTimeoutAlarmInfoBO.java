package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 待ちタイムアウト処理対象警報情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class WaitingTimeoutAlarmInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WaitingTimeoutAlarmInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 待ち種別CDです。
     */
    private int yokusiSbtCd = NullValueConstants.INT_NULL;

    /**
     * 待ちタイムアウト日時です。
     */
    private Timestamp matiTimeoutDt = null;

    /**
     * 発生中警報検索情報です。
     */
    private UdgenAlarmInfoBO udgenAlarm = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public WaitingTimeoutAlarmInfoBO() {
    }


    /**
     * <p>[概 要] 待ち種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 待ち種別CD
     */
    public int getYokusiSbtCd() {
        return yokusiSbtCd;
    }

    /**
     * <p>[概 要] 待ち種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYokusiSbtCd 待ち種別CD
     */
    public void setYokusiSbtCd(int newYokusiSbtCd) {
        yokusiSbtCd = newYokusiSbtCd;
    }

    /**
     * <p>[概 要] 待ちタイムアウト日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 待ちタイムアウト日時
     */
    public Timestamp getMatiTimeoutDt() {
        return matiTimeoutDt;
    }

    /**
     * <p>[概 要] 待ちタイムアウト日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMatiTimeoutDt 待ちタイムアウト日時
     */
    public void setMatiTimeoutDt(Timestamp newMatiTimeoutDt) {
        matiTimeoutDt = newMatiTimeoutDt;
    }

    /**
     * <p>[概 要] 発生中警報検索情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報検索情報
     */
    public UdgenAlarmInfoBO getUdgenAlarm() {
        return udgenAlarm;
    }

    /**
     * <p>[概 要] 発生中警報検索情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUdgenAlarm 発生中警報検索情報
     */
    public void setUdgenAlarm(UdgenAlarmInfoBO newUdgenAlarm) {
        udgenAlarm = newUdgenAlarm;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("WaitingTimeoutAlarmInfoBO = [");
        sb.append("yokusiSbtCd = ");
        sb.append(yokusiSbtCd);
        sb.append("matiTimeoutDt = ");
        sb.append(matiTimeoutDt);
        sb.append(", udgenAlarm = ");
        sb.append(udgenAlarm);
        sb.append("]");

        return new String(sb);
    }

}

/*
 * $Log: WaitingTimeoutAlarmInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
