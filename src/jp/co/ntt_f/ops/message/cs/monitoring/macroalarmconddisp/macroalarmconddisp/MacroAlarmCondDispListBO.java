package jp.co.ntt_f.ops.message.cs.monitoring.macroalarmconddisp.macroalarmconddisp;

import java.math.BigDecimal;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] マクロ警報発生条件における警報計測値履歴情報を保持するクラスです。</p>
 * <p>[詳 細] マクロ警報、マクロ警報発生条件のリスト情報として保持されます。
 *            ＤＡＯから呼び出されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
public class MacroAlarmCondDispListBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroAlarmCondDispListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 計測内容ＣＤです。
     */
    private int keisokuCD = NullValueConstants.INT_NULL;

    /**
     * 計測内容名称です。
     */
    private String keisokuNM = null;

    /**
     * 計測端子種別ＣＤです。
     */
    private int keisokuTansiSbtCD = NullValueConstants.INT_NULL;

    /**
     * 計測単位ＣＤです。
     */
    private int keisokuTaniCD = NullValueConstants.INT_NULL;

    /**
     * 計測単位名称です。
     */
    private String keisokuTaniNM = null;

    /**
     * 極性です。
     */
    private String kyokusei = null;

    /**
     * 計測値です。
     */
    private BigDecimal keisoku = new BigDecimal(NullValueConstants.LONG_NULL);

    /**
     * 計測値エラーコードです。
     */
    private int keisokuErrCD = NullValueConstants.INT_NULL;

    /**
     * 設定値識別ＣＤです。
     */
    private int setteiSbtCD = NullValueConstants.INT_NULL;

    /**
     * しきい値設定値です。
     */
    private BigDecimal sikiValue = new BigDecimal(NullValueConstants.LONG_NULL);

    /**
     * 時間しきい値１設定値です。
     */
    private int tm1Value = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値２設定値です。
     */
    private int tm2Value = NullValueConstants.INT_NULL;

    /**
     * 設定値状態識別ＣＤです。
     */
    private int setteiJyotaiSbtCD = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MacroAlarmCondDispListBO() {
        super();
    }

    /**
     * <p>[概 要] 計測内容ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容ＣＤ
     */
    public int getKeisokuCD() {
        return keisokuCD;
    }

    /**
     * <p>[概 要] 計測内容ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuCD 計測内容ＣＤ
     */
    public void setKeisokuCD(int newKeisokuCD) {
        keisokuCD = newKeisokuCD;
    }

    /**
     * <p>[概 要] 計測内容名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容名称
     */
    public String getKeisokuNM() {
        return keisokuNM;
    }

    /**
     * <p>[概 要] 計測内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuNM 計測内容名称
     */
    public void setKeisokuNM(String newKeisokuNM) {
        keisokuNM = newKeisokuNM;
    }

    /**
     * <p>[概 要] 計測端子種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測端子種別ＣＤ
     */
    public int getKeisokuTansiSbtCD() {
        return keisokuTansiSbtCD;
    }

    /**
     * <p>[概 要] 計測端子種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuTansiSbtCD 計測端子種別ＣＤ
     */
    public void setKeisokuTansiSbtCD(int newKeisokuTansiSbtCD) {
        keisokuTansiSbtCD = newKeisokuTansiSbtCD;
    }

    /**
     * <p>[概 要] 計測単位ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤ
     */
    public int getKeisokuTaniCD() {
        return keisokuTaniCD;
    }

    /**
     * <p>[概 要] 計測単位ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuTaniCD 設置計測単位ＣＤ
     */
    public void setKeisokuTaniCD(int newKeisokuTaniCD) {
        keisokuTaniCD = newKeisokuTaniCD;
    }

    /**
     * <p>[概 要] 計測単位名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位名称
     */
    public String getKeisokuTaniNM() {
        return keisokuTaniNM;
    }

    /**
     * <p>[概 要] 計測単位名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuTaniNM 計測単位名称
     */
    public void setKeisokuTaniNM(String newKeisokuTaniNM) {
        keisokuTaniNM = newKeisokuTaniNM;
    }

    /**
     * <p>[概 要] 極性を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 極性
     */
    public String getKyokusei() {
        return kyokusei;
    }

    /**
     * <p>[概 要] 極性を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyokusei 極性
     */
    public void setKyokusei(String newKyokusei) {
        kyokusei = newKyokusei;
    }

    /**
     * <p>[概 要] 計測値を取得します。</p>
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
     * <p>[概 要] 計測値エラーコードＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコードＣＤ
     */
    public int getKeisokuErrCD() {
        return keisokuErrCD;
    }

    /**
     * <p>[概 要] 計測値エラーコードＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCD 計測値エラーコードＣＤ
     */
    public void setKeisokuErrCD(int newKeisokuErrCD) {
        keisokuErrCD = newKeisokuErrCD;
    }

    /**
     * <p>[概 要] 設定値識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別ＣＤ
     */
    public int getSetteiSbtCD() {
        return setteiSbtCD;
    }

    /**
     * <p>[概 要] 設定値識別ＣＤ設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteiSbtCD 設定値識別ＣＤ
     */
    public void setSetteiSbtCD(int newSetteiSbtCD) {
        setteiSbtCD = newSetteiSbtCD;
    }

    /**
     * <p>[概 要] しきい値設定値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return しきい値設定値
     */
    public BigDecimal getSikiValue() {
        return sikiValue;
    }

    /**
     * <p>[概 要] しきい値設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikiValue しきい値設定値
     */
    public void setSikiValue(BigDecimal newSikiValue) {
        sikiValue = newSikiValue;
    }

    /**
     * <p>[概 要] 時間しきい値１設定値を取得します。</p>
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
     * <p>[概 要] 時間しきい値２設定値を取得します。</p>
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
     * <p>[概 要] 設定値状態識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値状態識別ＣＤ
     */
    public int getSetteiJyotaiSbtCD() {
        return setteiJyotaiSbtCD;
    }

    /**
     * <p>[概 要] 設定値状態識別ＣＤ設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteiJyotaiSbtCD 設定値状態識別ＣＤ
     */
    public void setSetteiJyotaiSbtCD(int newSetteiJyotaiSbtCD) {
        setteiJyotaiSbtCD = newSetteiJyotaiSbtCD;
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

        sb.append(" keisokuCD = ");
        sb.append(keisokuCD);
        sb.append(", keisokuNM = ");
        sb.append(keisokuNM);
        sb.append(", keisokuTansiSbtCD = ");
        sb.append(keisokuTansiSbtCD);
        sb.append(", keisokuTaniCD = ");
        sb.append(keisokuTaniCD);
        sb.append(", keisokuTaniNM = ");
        sb.append(keisokuTaniNM);
        sb.append(", kyokusei = ");
        sb.append(kyokusei);
        sb.append(", keisoku = ");
        sb.append(keisoku);
        sb.append(", keisokuErrCD = ");
        sb.append(keisokuErrCD);
        sb.append(", setteiSbtCD = ");
        sb.append(setteiSbtCD);
        sb.append(", sikiValue = ");
        sb.append(sikiValue);
        sb.append(", tm1Value = ");
        sb.append(tm1Value);
        sb.append(", tm2Value = ");
        sb.append(tm2Value);
        sb.append(", setteiJyotaiSbtCD = ");
        sb.append(setteiJyotaiSbtCD);

        return sb.toString();
    }
}

/*
 * $Log: MacroAlarmCondDispListBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */