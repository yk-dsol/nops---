package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.monthrepttotal;

import java.math.BigDecimal;
import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 日報情報記録（時間単位）格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/02/22 CWK2-0050 S後 対応。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 * @author 2007/02/22 野崎 啓史 CWK2-0050 S後 故障対応
 */
public class DayReptInfoHourRecBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DayReptInfoHourRecBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 日報･月報記録索引IDです。
     */
    private long nippoSakuinId = NullValueConstants.LONG_NULL;

    /**
     * 計測日です。
     */
    private Timestamp keisokuDt;

    /**
     * 計測年月です。
     */
    private String keisokuMonth;

    /**
     * 計測年月日時分秒です。
     */
    private Timestamp keisokuDateTime;

    /**
     * 計測値です。
     */
    private BigDecimal keisoku;

    /**
     * 計測値エラーコードです。
     */
    private int keisokuErrCd = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグです。
     */
    private int sinsetuFlg = NullValueConstants.INT_NULL;

    // CWK2-0050S後 削除開始
    ///**
    // * 最小値状態CDです。
    // */
    //private int minYukoFlg = NullValueConstants.INT_NULL;

    ///**
    // * 最小値です。
    // */
    //private BigDecimal min;

    ///**
    // * 最小値時分です。
    // */
    //private String minHm;

    ///**
    // * 最大値状態CDです。
    // */
    //private int maxYukoFlg = NullValueConstants.INT_NULL;

    ///**
    // * 最大値です。
    // */
    //private BigDecimal max;

    ///**
    // * 最大値時分です。
    // */
    //private String maxHm;
    // CWK2-0050S後 削除終了

    /**
     * ０時です。
     */
    public static final String HOUR00 = "0000";

    /**
     * １時です。
     */
    public static final String HOUR01 = "0100";

    /**
     * ２時です。
     */
    public static final String HOUR02 = "0200";

    /**
     * ３時です。
     */
    public static final String HOUR03 = "0300";

    /**
     * ４時です。
     */
    public static final String HOUR04 = "0400";

    /**
     * ５時です。
     */
    public static final String HOUR05 = "0500";

    /**
     * ６時です。
     */
    public static final String HOUR06 = "0600";

    /**
     * ７時です。
     */
    public static final String HOUR07 = "0700";

    /**
     * ８時です。
     */
    public static final String HOUR08 = "0800";

    /**
     * ９時です。
     */
    public static final String HOUR09 = "0900";

    /**
     * １０時です。
     */
    public static final String HOUR10 = "1000";

    /**
     * １１時です。
     */
    public static final String HOUR11 = "1100";

    /**
     * １２時です。
     */
    public static final String HOUR12 = "1200";

    /**
     * １３時です。
     */
    public static final String HOUR13 = "1300";

    /**
     * １４時です。
     */
    public static final String HOUR14 = "1400";

    /**
     * １５時です。
     */
    public static final String HOUR15 = "1500";

    /**
     * １６時です。
     */
    public static final String HOUR16 = "1600";

    /**
     * １７時です。
     */
    public static final String HOUR17 = "1700";

    /**
     * １８時です。
     */
    public static final String HOUR18 = "1800";

    /**
     * １９時です。
     */
    public static final String HOUR19 = "1900";

    /**
     * ２０時です。
     */
    public static final String HOUR20 = "2000";

    /**
     * ２１時です。
     */
    public static final String HOUR21 = "2100";

    /**
     * ２２時です。
     */
    public static final String HOUR22 = "2200";

    /**
     * ２３時です。
     */
    public static final String HOUR23 = "2300";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DayReptInfoHourRecBO() {
    }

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
     * <p>[概 要] 計測年月日時分秒を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測年月日時分秒
     */
    public Timestamp getKeisokuDateTime() {
        return keisokuDateTime;
    }

    /**
     * <p>[概 要] 計測年月日時分秒を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newkeisokuDateTime 計測年月日時分秒
     */
    public void setKeisokuDateTime(Timestamp newkeisokuDateTime) {
        keisokuDateTime = newkeisokuDateTime;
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
     * <p>[概 要] 計測値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値
     */
    public BigDecimal getKeisoku() {
        return keisoku;
    }

    /**
     * <p>[概 要] 計測値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku 計測値
     */
    public void setKeisoku(BigDecimal newKeisoku) {
        keisoku = newKeisoku;
    }

    /**
     * <p>[概 要] 計測値エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード
     */
    public int getKeisokuErrCd() {
        return keisokuErrCd;
    }

    /**
     * <p>[概 要] 計測値エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd 計測値エラーコード
     */
    public void setKeisokuErrCd(int newKeisokuErrCd) {
        keisokuErrCd = newKeisokuErrCd;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ
     */
    public int getSinsetuFlg() {
        return sinsetuFlg;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg 新設中試験モードフラグ
     */
    public void setSinsetuFlg(int newSinsetuFlg) {
        sinsetuFlg = newSinsetuFlg;
    }

    // CWK2-0050S後 削除開始
    ///**
    // * <p>[概 要] 最小値状態CDを返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 最小値状態CD
    // */
    //public int getMinYukoFlg() {
    //    return minYukoFlg;
    //}

    ///**
    // * <p>[概 要] 最小値状態CDを設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newMinYukoFlg 最小値状態CD
    // */
    //public void setMinYukoFlg(int newMinYukoFlg) {
    //    minYukoFlg = newMinYukoFlg;
    //}

    ///**
    // * <p>[概 要] 最小値を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 最小値
    // */
    //public BigDecimal getMin() {
    //    return min;
    //}

    ///**
    // * <p>[概 要] 最小値を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newMin 最小値
    // */
    //public void setMin(BigDecimal newMin) {
    //    min = newMin;
    //}

    ///**
    // * <p>[概 要] 最小値時分を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 最小値時分
    // */
    //public String getMinHm() {
    //    return minHm;
    //}

    ///**
    // * <p>[概 要] 最小値時分を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newMinHm 最小値時分
    // */
    //public void setMinHm(String newMinHm) {
    //    minHm = newMinHm;
    //}

    ///**
    // * <p>[概 要] 最大値状態CDを返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 最大値状態CD
    // */
    //public int getMaxYukoFlg() {
    //    return maxYukoFlg;
    //}

    ///**
    // * <p>[概 要] 最大値状態CDを設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newMaxYukoFlg 最大値状態CD
    // */
    //public void setMaxYukoFlg(int newMaxYukoFlg) {
    //    maxYukoFlg = newMaxYukoFlg;
    //}

    ///**
    // * <p>[概 要] 最大値を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 最大値
    // */
    //public BigDecimal getMax() {
    //    return max;
    //}

    ///**
    // * <p>[概 要] 最大値を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newMax 最大値
    // */
    //public void setMax(BigDecimal newMax) {
    //    max = newMax;
    //}

    ///**
    // * <p>[概 要] 最大値時分を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 最大値時分
    // */
    //public String getMaxHm() {
    //    return maxHm;
    //}

    ///**
    // * <p>[概 要] 最大値時分を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newMaxHm 最大値時分
    // */
    //public void setMaxHm(String newMaxHm) {
    //    maxHm = newMaxHm;
    //}
    // CWK2-0050S後 削除終了

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("{");
        sb.append("nippoSakuinId = ");
        sb.append(nippoSakuinId);
        sb.append(", keisokuDt = ");
        sb.append(keisokuDt);
        sb.append(", keisokuDateTime = ");
        sb.append(keisokuDateTime);
        sb.append(", keisoku = ");
        sb.append(keisoku);
        sb.append(", keisokuErrCd = ");
        sb.append(keisokuErrCd);
        sb.append(", sinsetuFlg = ");
        sb.append(sinsetuFlg);
        // CWK2-0050S後 削除開始
        //sb.append(", minYukoFlg = ");
        //sb.append(minYukoFlg);
        //sb.append(", min = ");
        //sb.append(min);
        //sb.append(", minHm = ");
        //sb.append(minHm);
        //sb.append(", maxYukoFlg = ");
        //sb.append(maxYukoFlg);
        //sb.append(", max = ");
        //sb.append(max);
        //sb.append(", maxHm = ");
        //sb.append(maxHm);
        // CWK2-0050S後 削除終了
        sb.append("}");
        return sb.toString();
    }
}

/*
 * $Log: DayReptInfoHourRecBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
