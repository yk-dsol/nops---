package jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 警報確認へ挿入する情報を保持するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] ＢＣ、ＤＡＯクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
public class ConfirmAlarmEntryOrUpdInfoGetBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmEntryOrUpdInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報確認IDです。
     */
    private long confirmAlarmId;

    /**
     * 警報IDです。
     */
    private long alarmId;

    /**
     * 警報種別名称です。
     */
    private String alarmKindName;

    /**
     * 端末種別CDです。
     */
    private int termKindCd;

    /**
     * 資産管理会社CDです。
     */
    private String ipAddress;

    /**
     * レコード更新日時です。
     */
    private String recTimeStamp;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ConfirmAlarmEntryOrUpdInfoGetBO() {
        super();
    }

    /**
     * <p>[概 要] 警報確認IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newConfirmAlarmId 警報確認ID
     */
    public void setConfirmAlarmId(long newConfirmAlarmId) {
        confirmAlarmId = newConfirmAlarmId;
    }

    /**
     * <p>[概 要] 警報確認IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報確認ID
     */
    public long getConfirmAlarmId() {
        return confirmAlarmId;
    }

    /**
     * <p>[概 要] 警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmId 警報ID
     */
    public void setAlarmId(long newAlarmId) {
        alarmId = newAlarmId;
    }

    /**
     * <p>[概 要] 警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ID
     */
    public long getAlarmId() {
        return alarmId;
    }

    /**
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmKindName 警報種別名称
     */
    public void setAlarmKindName(String newAlarmKindName) {
        alarmKindName = newAlarmKindName;
    }

    /**
     * <p>[概 要] 警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getAlarmKindName() {
        return alarmKindName;
    }

    /**
     * <p>[概 要] 端末種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermKindCd 端末種別CD
     */
    public void setTermKindCd(int newTermKindCd) {
        termKindCd = newTermKindCd;
    }

    /**
     * <p>[概 要] 端末種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末種別CD
     */
    public int getTermKindCd() {
        return termKindCd;
    }

    /**
     * <p>[概 要] IPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress IPアドレス
     */
    public void setIpAddress(String newIpAddress) {
        ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] IPアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IPアドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] レコード更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecTimeStamp レコード更新日時
     */
    public void setRecTimeStamp(String newRecTimeStamp) {
        recTimeStamp = newRecTimeStamp;
    }

    /**
     * <p>[概 要] レコード更新日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新日時
     */
    public String getRecTimeStamp() {
        return recTimeStamp;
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
        sb.append(", confirmAlarmId = ");
        sb.append(confirmAlarmId);
        sb.append(", alarmId = ");
        sb.append(alarmId);
        sb.append(", alarmKindName = ");
        sb.append(alarmKindName);
        sb.append(", termSbt = ");
        sb.append(termKindCd);
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        sb.append(", recTimeStamp = ");
        sb.append(recTimeStamp);

        return sb.toString();
    }

}

/*
 * $Log: ConfirmAlarmEntryOrUpdInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */