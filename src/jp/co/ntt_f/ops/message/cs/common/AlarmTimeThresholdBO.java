package jp.co.ntt_f.ops.message.cs.common;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 時間しきい値の格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see IBusinessObject
 */
public final class AlarmTimeThresholdBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmTimeThresholdBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報IDです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;

    /**
     * 設定値識別CD1です。
     */
    private int setteisbtCd1 = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値1設定値です。
     */
    private int tm1Value = NullValueConstants.INT_NULL;

    /**
     * 設定値識別CD2です。
     */
    private int setteisbtCd2 = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値2設定値です。
     */
    private int tm2Value = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] 警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ID
     */
    public long getKeihoId() {
        return keihoId;
    }

    /**
     * <p>[概 要] 警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoId 警報ID
     */
    public void setKeihoId(long newKeihoId) {
        keihoId = newKeihoId;
    }

    /**
     * <p>[概 要] 設定値識別CD1を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別CD1
     */
    public int getSetteisbtCd1() {
        return setteisbtCd1;
    }

    /**
     * <p>[概 要] 設定値識別CD1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtCd1 設定値識別CD1
     */
    public void setSetteisbtCd1(int newSetteisbtCd1) {
        setteisbtCd1 = newSetteisbtCd1;
    }

    /**
     * <p>[概 要] 時間しきい値1設定値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値1設定値
     */
    public int getTm1Value() {
        return tm1Value;
    }

    /**
     * <p>[概 要] 時間しきい値1設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1Value 時間しきい値1設定値
     */
    public void setTm1Value(int newTm1Value) {
        tm1Value = newTm1Value;
    }

    /**
     * <p>[概 要] 設定値識別CD2を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別CD2
     */
    public int getSetteisbtCd2() {
        return setteisbtCd2;
    }

    /**
     * <p>[概 要] 設定値識別CD2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtCd2 設定値識別CD2
     */
    public void setSetteisbtCd2(int newSetteisbtCd2) {
        setteisbtCd2 = newSetteisbtCd2;
    }

    /**
     * <p>[概 要] 時間しきい値2設定値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値2設定値
     */
    public int getTm2Value() {
        return tm2Value;
    }

    /**
     * <p>[概 要] 時間しきい値2設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2Value 時間しきい値2設定値
     */
    public void setTm2Value(int newTm2Value) {
        tm2Value = newTm2Value;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("keihoId = ");
        sb.append(keihoId);
        sb.append(", setteisbtCd1 = ");
        sb.append(setteisbtCd1);
        sb.append(", tm1Value = ");
        sb.append(tm1Value);
        sb.append(", setteisbtCd2 = ");
        sb.append(setteisbtCd2);
        sb.append(", tm2Value = ");
        sb.append(tm2Value);

        return sb.toString();
    }

    /**
     * <p>[概 要] 時間しきい値情報のディープコピーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値情報
     */
    public Object clone() {

        AlarmTimeThresholdBO bo = new AlarmTimeThresholdBO();

        bo.setKeihoId(this.keihoId);
        bo.setSetteisbtCd1(this.setteisbtCd1);
        bo.setTm1Value(this.tm1Value);
        bo.setSetteisbtCd2(this.setteisbtCd2);
        bo.setTm2Value(this.tm2Value);

        return (bo);
    }
}

/*
 * $Log: AlarmTimeThresholdBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */