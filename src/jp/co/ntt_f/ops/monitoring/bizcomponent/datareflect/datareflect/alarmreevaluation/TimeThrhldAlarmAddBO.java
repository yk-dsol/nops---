package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.alarmreevaluation;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 時間しきい値逸脱警報追加情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/12 CWK2-0034MA 対応のため追加</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 津崎 真一
 */
public class TimeThrhldAlarmAddBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimeThrhldAlarmAddBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 時間しきい値警報タイマ管理ＩＤです。
     */
    private long timeSikiTimerId = NullValueConstants.LONG_NULL;

    /**
     * 地気IDです。
     */
    private String chikiId = null;

    /**
     * 時間しきい値１設定値です。
    **/
    private int tm1Value = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値２設定値です。
    **/
    private int tm2Value = NullValueConstants.INT_NULL;

    /**
     * ビルID（発生中警報）です。
     */
    private String billId = null;

    /**
     * 警報発生日時です。
     */
    private Timestamp khaDt = null;

    /**
     * タイムアウト日時です。
     */
    private Timestamp timeOutDt = null;

    /**
     * 設定値識別CDです。
     */
    private int setteisbtCd = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TimeThrhldAlarmAddBO() {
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
     * <p>[概 要] 地気IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気ＩＤ
     */
    public String getChikiId() {
        return chikiId;
    }

    /**
     * <p>[概 要] 地気IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChikiId 地気ＩＤ
     */
    public void setChikiId(String newChikiId) {
        chikiId = newChikiId;
    }

    /**
     * <p>[概 要] 警報発生日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日時
     */
    public Timestamp getKhaDt() {
        return khaDt;
    }

    /**
     * <p>[概 要] 警報発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKhaDt 警報発生日時
     */
    public void setKhaDt(Timestamp newKhaDt) {
        khaDt = newKhaDt;
    }

    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiBillId ビルID
     */
    public void setBillId(String newSotiBillId) {
        billId = newSotiBillId;
    }

    /**
     * <p>[概 要] 時間しきい値１設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値１設定値
     */
    public int getTm1Value() {
        return tm1Value;
    }

    /**
     * <p>[概 要] 時間しきい値１設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1Value 時間しきい値１設定値
     */
    public void setTm1Value(int newTm1Value) {
        tm1Value = newTm1Value;
    }

    /**
     * <p>[概 要] 時間しきい値２設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値２設定値
     */
    public int getTm2Value() {
        return tm2Value;
    }

    /**
     * <p>[概 要] 時間しきい値２設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2Value 時間しきい値２設定値
     */
    public void setTm2Value(int newTm2Value) {
        tm2Value = newTm2Value;
    }

    /**
     * <p>[概 要] タイムアウト日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タイムアウト日時
     */
    public Timestamp getTimeOutDt() {
        return timeOutDt;
    }

    /**
     * <p>[概 要] タイムアウト日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTimeOutDt タイムアウト日時
     */
    public void setTimeOutDt(Timestamp newTimeOutDt) {
        timeOutDt = newTimeOutDt;
    }

    /**
     * <p>[概 要] 設定値識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別CD
     */
    public int getSetteisbtCd() {
        return setteisbtCd;
    }

    /**
     * <p>[概 要] 設定値識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtCd 設定値識別CD
     */
    public void setSetteisbtCd(int newSetteisbtCd) {
        setteisbtCd = newSetteisbtCd;
    }

    /**
     * <p>[概 要] 文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("chikiId = ");
        sb.append(chikiId);
        sb.append(", tm1Value = ");
        sb.append(tm1Value);
        sb.append(", tm2Value = ");
        sb.append(tm2Value);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", khaDt = ");
        sb.append(khaDt);
        sb.append(", timeOutDt = ");
        sb.append(timeOutDt);
        sb.append(", timeSikiTimerId = ");
        sb.append(timeSikiTimerId);
        sb.append(", setteisbtCd = ");
        sb.append(setteisbtCd);

        return sb.toString();
    }
}

/*
 * $Log: TimeThrhldAlarmAddBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
