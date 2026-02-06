package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.timethrhld;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 時間しきい値警報履歴情報用のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
final class TimeThrhldHistoryBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimeThrhldHistoryBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストにマッピングする際のキーです。
     */
    public static final String MESSAGE_KEY = "TimeThrhldHistoryBO";

    /**
     * 警報ＩＤです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;

    /**
     * 設定値識別ＣＤ１です。
     */
    private byte setteisbtCd1 = NullValueConstants.BYTE_NULL;

    /**
     * 時間しきい値１設定値です。
     */
    private int tm1Value = NullValueConstants.INT_NULL;

    /**
     * 設定値識別ＣＤ２です。
     */
    private byte setteisbtCd2 = NullValueConstants.BYTE_NULL;

    /**
     * 時間しきい値２設定値です。
     */
    private int tm2Value = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TimeThrhldHistoryBO() {
        super();
    }

    /**
     * <p>[概 要] 警報ＩＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ＩＤ
     */
    public long getKeihoId() {
        return keihoId;
    }
    /**
     * <p>[概 要] 警報ＩＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoId 警報ＩＤ
     */
    public void setKeihoId(long newKeihoId) {
        this.keihoId = newKeihoId;
    }

    /**
     * <p>[概 要] 設定値識別ＣＤ１を返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別ＣＤ１
     */
    public byte getSetteisbtCd1() {
        return setteisbtCd1;
    }
    /**
     * <p>[概 要] 設定値識別ＣＤ１を設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtCd1 設定値識別ＣＤ１
     */
    public void setSetteisbtCd1(byte newSetteisbtCd1) {
        this.setteisbtCd1 = newSetteisbtCd1;
    }

    /**
     * <p>[概 要] 時間しきい値１設定値を返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値１設定値
     */
    public int getTm1Value() {
        return tm1Value;
    }
    /**
     * <p>[概 要] 時間しきい値１設定値を設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1Value 時間しきい値１設定値
     */
    public void setTm1Value(int newTm1Value) {
        this.tm1Value = newTm1Value;
    }

    /**
     * <p>[概 要] 設定値識別ＣＤ２を返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別ＣＤ２
     */
    public byte getSetteisbtCd2() {
        return setteisbtCd2;
    }
    /**
     * <p>[概 要] 設定値識別ＣＤ２を設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtCd2 設定値識別ＣＤ２
     */
    public void setSetteisbtCd2(byte newSetteisbtCd2) {
        this.setteisbtCd2 = newSetteisbtCd2;
    }

    /**
     * <p>[概 要] 時間しきい値２設定値を返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値２設定値
     */
    public int getTm2Value() {
        return tm2Value;
    }
    /**
     * <p>[概 要] 時間しきい値２設定値を設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2Value 時間しきい値２設定値
     */
    public void setTm2Value(int newTm2Value) {
        this.tm2Value = newTm2Value;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("KeihoId = ");
        sb.append(keihoId);
        sb.append("SetteisbtCd1 = ");
        sb.append(setteisbtCd1);
        sb.append("Tm1Value = ");
        sb.append(tm1Value);
        sb.append("SetteisbtCd2 = ");
        sb.append(setteisbtCd2);
        sb.append("Tm2Value = ");
        sb.append(tm2Value);

        return sb.toString();
    }
}

/*
 * $Log: TimeThrhldHistoryBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
