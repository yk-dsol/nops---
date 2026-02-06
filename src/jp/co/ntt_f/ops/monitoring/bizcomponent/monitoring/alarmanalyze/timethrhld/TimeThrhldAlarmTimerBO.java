package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.timethrhld;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 時間しきい値警報タイマ管理情報検索用のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
final class TimeThrhldAlarmTimerBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimeThrhldAlarmTimerBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストにマッピングする際のキーです
     */
    public static final String MESSAGE_KEY = "TimeThrhldAlarmTimerBO";

    /**
     * 時間しきい値警報タイマ管理ＩＤ
     */
    private long timeSikiTimerId = NullValueConstants.LONG_NULL;

    /**
     * 地気ＩＤです。
     */
    private String chikiId;

    /**
     * ビルＩＤです。
     */
    private String billId;

    /**
     * 設定値識別ＣＤです。
     */
    private byte setteisbtCd;

    /**
     * 時間しきい値タイムアウト日時です。
     */
    private Timestamp sikiTimoutDt;

    /**
     * システム日時です。
     */
    private Timestamp sysDate;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TimeThrhldAlarmTimerBO() {
        super();
    }

    /**
     * <p>[概 要] 時間しきい値警報タイマ管理ＩＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値警報タイマ管理ＩＤ
     */
    public long getTimeSikiTimerId() {
        return timeSikiTimerId;
    }
    /**
     * <p>[概 要] 時間しきい値警報タイマ管理ＩＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTimeSikiTimerId 時間しきい値警報タイマ管理ＩＤ
     */
    public void setTimeSikiTimerId(long newTimeSikiTimerId) {
        this.timeSikiTimerId = newTimeSikiTimerId;
    }

    /**
     * <p>[概 要] 地気ＩＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気ＩＤ
     */
    public String getChikiId() {
        return chikiId;
    }
    /**
     * <p>[概 要] 地気ＩＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChikiId 地気ＩＤ
     */
    public void setChikiId(String newChikiId) {
        this.chikiId = newChikiId;
    }

    /**
     * <p>[概 要] ビルＩＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return billId;
    }
    /**
     * <p>[概 要] ビルＩＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        this.billId = newBillId;
    }

    /**
     * <p>[概 要] 設定値識別ＣＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別ＣＤ
     */
    public byte getSetteisbtCd() {
        return setteisbtCd;
    }
    /**
     * <p>[概 要] 設定値識別ＣＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtCd 設定値識別ＣＤ
     */
    public void setSetteisbtCd(byte newSetteisbtCd) {
        this.setteisbtCd = newSetteisbtCd;
    }

    /**
     * <p>[概 要] 時間しきい値タイムアウト日時を返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値タイムアウト日時
     */
    public Timestamp getSikiTimoutDt() {
        return sikiTimoutDt;
    }
    /**
     * <p>[概 要] 時間しきい値タイムアウト日時を設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikiTimoutDt 時間しきい値タイムアウト日時
     */
    public void setSikiTimoutDt(Timestamp newSikiTimoutDt) {
        this.sikiTimoutDt = newSikiTimoutDt;
    }

    /**
     * <p>[概 要] システム日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム日時
     */
    public Timestamp getSysDate() {
        return sysDate;
    }
    /**
     * <p>[概 要] システム日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSysDate システム日時
     */
    public void setSysDate(Timestamp newSysDate) {
        sysDate = newSysDate;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("TimeSikiTimerId = ");
        sb.append(timeSikiTimerId);
        sb.append(", ChikiId = ");
        sb.append(chikiId);
        sb.append(", BillId = ");
        sb.append(billId);
        sb.append(", SetteisbtCd = ");
        sb.append(setteisbtCd);
        sb.append(", SikiTimoutDt = ");
        sb.append(sikiTimoutDt);
        sb.append(", SysDate = ");
        sb.append(sysDate);

        return sb.toString();
    }
}

/*
 * $Log: TimeThrhldAlarmTimerBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
