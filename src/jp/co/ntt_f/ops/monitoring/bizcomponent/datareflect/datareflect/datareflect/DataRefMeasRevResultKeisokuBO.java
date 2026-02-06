package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.math.BigDecimal;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測値EnのSelect結果を格納するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/17 v2_2-28新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * @author 増子 涼介 v2_2-28初版
 */

public final class DataRefMeasRevResultKeisokuBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    static final String rcsid = "$Id: DataRefMeasRevResultKeisokuBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視上限しきい値設定値です。
     */
    private BigDecimal knUpValue;

    /**
     * 監視下限しきい値設定値です。
     */
    private BigDecimal knDnValue;

    /**
     * 保全上限しきい値設定値です。
     */
    private BigDecimal hzUpValue;

    /**
     * 保全下限しきい値設定値です。
     */
    private BigDecimal hzDnValue;

    /**
     * 監視上限しきい値対象フラグです。
     */
    private int knUpFlg;

    /**
     * 監視下限しきい値対象フラグです。
     */
    private int knDnFlg;

    /**
     * 保全上限しきい値対象フラグです。
     */
    private int hzUpFlg;

    /**
     * 保全下限しきい値対象フラグです。
     */
    private int hzDnFlg;

    /**
     * <p>[概 要] 監視上限しきい値設定値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値設定値
     */
    public BigDecimal getKnUpValue() {
        return knUpValue;
    }

    /**
     * <p>[概 要] 監視上限しきい値設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpValue 監視上限しきい値設定値
     */
    public void setKnUpValue(BigDecimal newKnUpValue) {
        knUpValue = newKnUpValue;
    }

    /**
     * <p>[概 要] 監視下限しきい値設定値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値設定値
     */
    public BigDecimal getKnDnValue() {
        return knDnValue;
    }

    /**
     * <p>[概 要] 監視下限しきい値設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnValue 監視下限しきい値設定値
     */
    public void setKnDnValue(BigDecimal newKnDnValue) {
        knDnValue = newKnDnValue;
    }

    /**
     * <p>[概 要] 保全上限しきい値設定値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値設定値
     */
    public BigDecimal getHzUpValue() {
        return hzUpValue;
    }

    /**
     * <p>[概 要] 保全上限しきい値設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpValue 保全上限しきい値設定値
     */
    public void setHzUpValue(BigDecimal newHzUpValue) {
        hzUpValue = newHzUpValue;
    }

    /**
     * <p>[概 要] 保全下限しきい値設定値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限下限しきい値設定値
     */
    public BigDecimal getHzDnValue() {
        return hzDnValue;
    }

    /**
     * <p>[概 要] 保全下限しきい値設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnValue 保全下限しきい値設定値
     */
    public void setHzDnValue(BigDecimal newHzDnValue) {
        hzDnValue = newHzDnValue;
    }

    /**
     * <p>[概 要] 監視上限しきい値対象フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値対象フラグ
     */
    public int getKnUpFlg() {
        return knUpFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpFlg 監視上限しきい値対象フラグ
     */
    public void setKnUpFlg(int newKnUpFlg) {
        knUpFlg = newKnUpFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値対象フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値対象フラグ
     */
    public int getKnDnFlg() {
        return knDnFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnFlg 監視下限しきい値対象フラグ
     */
    public void setKnDnFlg(int newKnDnFlg) {
        knDnFlg = newKnDnFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値対象フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値対象フラグ
     */
    public int getHzUpFlg() {
        return hzUpFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpFlg 保全上限しきい値対象フラグ
     */
    public void setHzUpFlg(int newHzUpFlg) {
        hzUpFlg = newHzUpFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値対象フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値対象フラグ
     */
    public int getHzDnFlg() {
        return hzDnFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnFlg 保全下限しきい値対象フラグ
     */
    public void setHzDnFlg(int newHzDnFlg) {
        hzDnFlg = newHzDnFlg;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("DataRefMeasRevResultKeisokuBO = [");
        sb.append("A_KN_UP_VALUE = ");
        sb.append(knUpValue);
        sb.append(", A_KN_DN_VALUE = ");
        sb.append(knDnValue);
        sb.append(", A_HZ_UP_VALUE = ");
        sb.append(hzUpValue);
        sb.append(", A_HZ_DN_VALUE = ");
        sb.append(hzDnValue);
        sb.append(", A_KN_UP_FLG = ");
        sb.append(knUpFlg);
        sb.append(", A_KN_DN_FLG = ");
        sb.append(knDnFlg);
        sb.append(", A_HZ_UP_FLG = ");
        sb.append(hzUpFlg);
        sb.append(", A_HZ_DN_FLG = ");
        sb.append(hzDnFlg);
        sb.append("]");

        return sb.toString();
    }
}
/*
 * $Log: DataRefMeasRevResultKeisokuBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.2  2007/01/29 03:44:54  r-masuko
 * CD Complete
 *
 * Revision 1.1  2007/01/22 06:57:33  r-masuko
 * CD Complete
 *
 */