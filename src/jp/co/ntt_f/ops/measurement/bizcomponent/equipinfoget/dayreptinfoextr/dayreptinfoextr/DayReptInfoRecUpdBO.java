package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.dayreptinfoextr;

import java.math.BigDecimal;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 日報情報記録更新格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福島 徹
 */
final class DayReptInfoRecUpdBO extends AbstractDayReptInfoExtrBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DayReptInfoRecUpdBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 日報･月報記録索引IDです。
     */
    private long nippoSakuinId = NullValueConstants.LONG_NULL;

    /**
     * 日報情報記録IDです。
     */
    private long nippoKirokuId = NullValueConstants.LONG_NULL;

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

    /**
     * 最小値状態CDです。
     */
    private int minYukoFlg = NullValueConstants.INT_NULL;

    /**
     * 最小値です。
     */
    private BigDecimal min;

    /**
     * 最小値時分です。
     */
    private String minHm;

    /**
     * 最大値状態CDです。
     */
    private int maxYukoFlg = NullValueConstants.INT_NULL;

    /**
     * 最大値です。
     */
    private BigDecimal max;

    /**
     * 最大値時分です。
     */
    private String maxHm;

    /**
     * 計測合計値です。
     */
    private BigDecimal keisokuSum;

    /**
     * 計測値取得回数合計です。
     */
    private int keisokuKei = NullValueConstants.INT_NULL;

    /**
     * 計測合計値(通常)です。
     */
    private BigDecimal keisokuSumTu;

    /**
     * 計測値取得回数合計(通常)です。
     */
    private int keisokuKeiTu = NullValueConstants.INT_NULL;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;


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
     * <p>[概 要] 日報情報記録IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 日報･月報記録索引ID
     */
    public long getNippoKirokuId() {
        return nippoKirokuId;
    }

    /**
     * <p>[概 要] 日報情報記録IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNippoKirokuId 日報情報記録ID
     */
    public void setNippoKirokuId(long newNippoKirokuId) {
        nippoKirokuId = newNippoKirokuId;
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
     * <p>[概 要] 計測合計値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測合計値
     */
    public BigDecimal getKeisokuSum() {
        return keisokuSum;
    }

    /**
     * <p>[概 要] 計測合計値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuSum 計測合計値
     */
    public void setKeisokuSum(BigDecimal newKeisokuSum) {
        keisokuSum = newKeisokuSum;
    }

    /**
     * <p>[概 要] 計測値取得回数合計を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値取得回数合計
     */
    public int getKeisokuKei() {
        return keisokuKei;
    }

    /**
     * <p>[概 要] 計測値取得回数合計を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuKei 計測値取得回数合計
     */
    public void setKeisokuKei(int newKeisokuKei) {
        keisokuKei = newKeisokuKei;
    }

    /**
     * <p>[概 要] 計測合計値(通常)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測合計値(通常)
     */
    public BigDecimal getKeisokuSumTu() {
        return keisokuSumTu;
    }

    /**
     * <p>[概 要] 計測合計値(通常)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuSumTu 計測合計値(通常)
     */
    public void setKeisokuSumTu(BigDecimal newKeisokuSumTu) {
        keisokuSumTu = newKeisokuSumTu;
    }

    /**
     * <p>[概 要] 計測値取得回数合計(通常)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値取得回数合計(通常)
     */
    public int getKeisokuKeiTu() {
        return keisokuKeiTu;
    }

    /**
     * <p>[概 要] 計測値取得回数合計(通常)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuKeiTu 計測値取得回数合計(通常)
     */
    public void setKeisokuKeiTu(int newKeisokuKeiTu) {
        keisokuKeiTu = newKeisokuKeiTu;
    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public String getRecUpdateId() {
        return recUpdateId;
    }

    /**
     * <p>[概 要] レコード更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId レコード更新者
     */
    public void setRecUpdateId(String newRecUpdateId) {
        recUpdateId = newRecUpdateId;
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
        sb.append(", nippoKirokuId = ");
        sb.append(nippoKirokuId);
        sb.append(", keisokuErrCd = ");
        sb.append(keisokuErrCd);
        sb.append(", Keisoku = ");
        sb.append(keisoku);
        sb.append(", keisokuErrCd = ");
        sb.append(keisokuErrCd);
        sb.append(", sinsetuFlg = ");
        sb.append(sinsetuFlg);
        sb.append(", minYukoFlg = ");
        sb.append(minYukoFlg);
        sb.append(", min = ");
        sb.append(min);
        sb.append(", minHm = ");
        sb.append(minHm);
        sb.append(", maxYukoFlg = ");
        sb.append(maxYukoFlg);
        sb.append(", max = ");
        sb.append(max);
        sb.append(", maxHm = ");
        sb.append(maxHm);
        sb.append(", keisokuSum = ");
        sb.append(keisokuSum);
        sb.append(", keisokuKei = ");
        sb.append(keisokuKei);
        sb.append(", keisokuSumTu = ");
        sb.append(keisokuSumTu);
        sb.append(", keisokuKeiTu = ");
        sb.append(keisokuKeiTu);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);

        return sb.toString();

    }
}
/*
 * $Log: DayReptInfoRecUpdBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */