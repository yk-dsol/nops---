package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.dayreptinfoextr;

import java.math.BigDecimal;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 最大最小値更新要求格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福島 徹
 */
final class MaxValMinValUpdReqBO extends AbstractDayReptInfoExtrBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MaxValMinValUpdReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 最大最小値更新要求情報をコンテキストに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "MAXVALMINVALUPDREQBO_PARAM_KEY";

    /**
     * 日報･月報記録索引IDです。
     */
    private long nippoSakuinId = NullValueConstants.LONG_NULL;

    /**
     * 最小値計測値エラーコードです。
     */
    private int minKeisokuErrCd = NullValueConstants.INT_NULL;

    /**
     * 最小値です。
     */
    private BigDecimal min;

    /**
     * 最小値時分です。
     */
    private String minHm;

    /**
     * 最大値計測値エラーコードです。
     */
    private int maxKeisokuErrCd = NullValueConstants.INT_NULL;

    /**
     * 最大値です。
     */
    private BigDecimal max;

    /**
     * 最大値時分です。
     */
    private String maxHm;

    /**
     * <p>[概 要] 日報･月報記録索引IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 日報･月報記録索引ID
     */
    public long getNippoSakuinId() {
        return nippoSakuinId;
    }

    /**
     * <p>[概 要] 日報･月報記録索引IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNippoSakuinId 日報･月報記録索引ID
     */
    public void setNippoSakuinId(long newNippoSakuinId) {
        nippoSakuinId = newNippoSakuinId;
    }

    /**
     * <p>[概 要] 最小値計測値エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最小値計測値エラーコード
     */
    public int getMinKeisokuErrCd() {
        return minKeisokuErrCd;
    }

    /**
     * <p>[概 要] 最小値計測値エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMinKeisokuErrCd 最小値計測値エラーコード
     */
    public void setMinKeisokuErrCd(int newMinKeisokuErrCd) {
        minKeisokuErrCd = newMinKeisokuErrCd;
    }

    /**
     * <p>[概 要] 最小値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最小値
     */
    public BigDecimal getMin() {
        return min;
    }

    /**
     * <p>[概 要] 最小値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMin 最小値
     */
    public void setMin(BigDecimal newMin) {
        min = newMin;
    }

    /**
     * <p>[概 要] 最小値時分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最小値時分
     */
    public String getMinHm() {
        return minHm;
    }

    /**
     * <p>[概 要] 最小値時分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMinHm 最小値時分
     */
    public void setMinHm(String newMinHm) {
        minHm = newMinHm;
    }

    /**
     * <p>[概 要] 最大値計測値エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最大値計測値エラーコード
     */
    public int getMaxKeisokuErrCd() {
        return maxKeisokuErrCd;
    }

    /**
     * <p>[概 要] 最大値計測値エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMaxKeisokuErrCd 最大値計測値エラーコード
     */
    public void setMaxKeisokuErrCd(int newMaxKeisokuErrCd) {
        maxKeisokuErrCd = newMaxKeisokuErrCd;
    }

    /**
     * <p>[概 要] 最大値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最大値
     */
    public BigDecimal getMax() {
        return max;
    }

    /**
     * <p>[概 要] 最大値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMax 最大値
     */
    public void setMax(BigDecimal newMax) {
        max = newMax;
    }

    /**
     * <p>[概 要] 最大値時分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最大値時分
     */
    public String getMaxHm() {
        return maxHm;
    }

    /**
     * <p>[概 要] 最大値時分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMaxHm 最大値時分
     */
    public void setMaxHm(String newMaxHm) {
        maxHm = newMaxHm;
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
        sb.append(", nippoSakuinId = ");
        sb.append(nippoSakuinId);
        sb.append(", minKeisokuErrCd = ");
        sb.append(minKeisokuErrCd);
        sb.append(", min = ");
        sb.append(min);
        sb.append(", minHm = ");
        sb.append(minHm);
        sb.append(", maxKeisokuErrCd = ");
        sb.append(maxKeisokuErrCd);
        sb.append(", max = ");
        sb.append(max);
        sb.append(", maxHm = ");
        sb.append(maxHm);

        return sb.toString();

    }
}
/*
 * $Log: MaxValMinValUpdReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */