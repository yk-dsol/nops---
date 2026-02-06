package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.monthrepttotal;

import java.math.BigDecimal;
import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.MaxYukoFlgConstants;
import jp.co.ntt_f.ops.common.constants.MinYukoFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 日報情報記録最大値最小値格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/02/22 CWK2-0050 S後 対応により追加。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/02/22 野崎 啓史 CWK2-0050 S後 故障対応
 */
final class DayReptInfoMaxMinBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DayReptInfoMaxMinBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 計測日です。
     */
    private Timestamp keisokuDt = null;

    /**
     * 計測年月です。
     */
    private String keisokuMonth = null;

    /**
     * 最小値状態CDです。
     */
    private int minYukoFlg = MinYukoFlgConstants.FLAG_OFF;

    /**
     * 最小値です。
     */
    private BigDecimal min = null;

    /**
     * 最小値時分です。
     */
    private String minHm = null;

    /**
     * 最小値日時分です。
     */
    private Timestamp minMmMdt = null;

    /**
     * 最大値状態CDです。
     */
    private int maxYukoFlg = MaxYukoFlgConstants.FLAG_OFF;

    /**
     * 最大値です。
     */
    private BigDecimal max = null;

    /**
     * 最大値時分です。
     */
    private String maxHm = null;

    /**
     * 最大値日時分です。
     */
    private Timestamp maxMmMdt = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DayReptInfoMaxMinBO() {
    }

    /**
     * <p>[概 要] 計測日を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測日
     */
    public Timestamp getKeisokuDt() {
        return keisokuDt;
    }

    /**
     * <p>[概 要] 計測日を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuDt 計測日
     */
    public void setKeisokuDt(Timestamp newKeisokuDt) {
        keisokuDt = newKeisokuDt;
    }

    /**
     * <p>[概 要] 計測年月を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測年月
     */
    public String getKeisokuMonth() {
        return keisokuMonth;
    }

    /**
     * <p>[概 要] 計測年月を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuMonth 計測年月
     */
    public void setKeisokuMonth(String newKeisokuMonth) {
        keisokuMonth = newKeisokuMonth;
    }

    /**
     * <p>[概 要] 最小値状態CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最小値状態CD
     */
    public int getMinYukoFlg() {
        return minYukoFlg;
    }

    /**
     * <p>[概 要] 最小値状態CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMinYukoFlg 最小値状態CD
     */
    public void setMinYukoFlg(int newMinYukoFlg) {
        minYukoFlg = newMinYukoFlg;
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
     * <p>[概 要] 最小値日時分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最小値日時分
     */
    public Timestamp getMinMmMdt() {
        return minMmMdt;
    }

    /**
     * <p>[概 要] 最小値日時分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMinMmMdt 最小値日時分
     */
    public void setMinMmMdt(Timestamp newMinMmMdt) {
        minMmMdt = newMinMmMdt;
    }

    /**
     * <p>[概 要] 最大値状態CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最大値状態CD
     */
    public int getMaxYukoFlg() {
        return maxYukoFlg;
    }

    /**
     * <p>[概 要] 最大値状態CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMaxYukoFlg 最大値状態CD
     */
    public void setMaxYukoFlg(int newMaxYukoFlg) {
        maxYukoFlg = newMaxYukoFlg;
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
     * <p>[概 要] 最大値日時分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最大値日時分
     */
    public Timestamp getMaxMmMdt() {
        return maxMmMdt;
    }

    /**
     * <p>[概 要] 最大値日時分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMaxMmMdt 最大値日時分
     */
    public void setMaxMmMdt(Timestamp newMaxMmMdt) {
        maxMmMdt = newMaxMmMdt;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("keisokuDt = ");
        sb.append(keisokuDt);
        sb.append(", keisokuMonth = ");
        sb.append(keisokuMonth);
        sb.append(", minYukoFlg = ");
        sb.append(minYukoFlg);
        sb.append(", min = ");
        sb.append(min);
        sb.append(", minHm = ");
        sb.append(minHm);
        sb.append(", minMmMdt = ");
        sb.append(minMmMdt);
        sb.append(", maxYukoFlg = ");
        sb.append(maxYukoFlg);
        sb.append(", max = ");
        sb.append(max);
        sb.append(", maxHm = ");
        sb.append(maxHm);
        sb.append(", maxMmMdt = ");
        sb.append(maxMmMdt);
        return sb.toString();
    }
}

/*
 * $Log: DayReptInfoMaxMinBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
