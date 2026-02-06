package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail;

import java.math.BigDecimal;

import jp.co.ntt_f.ops.client.monitoring.monitoring.common.MeasureValueUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] ビル状況詳細画面の計測値情報保持クラスです。</p>
 * <p>[詳 細] 警報キャッシュから取得した警報確認詳細画面で扱う計測値情報を保持します。</p>
 * <p>[備 考] データアクセサメソッドのみのクラスです。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/1/09 v2_2-28変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 辻本 雅章
 * @author 2007/1/09 田中 久夫 v2_2-28変更
 */
public final class BilSttnDetailMeasValInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnDetailMeasValInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 計測値情報の最新計測内容名称です。
     */
    private String newestKeisokuNm = null;

    /**
     * 計測値情報の極性です。
     */
    private String kyokusei = null;

    /**
     * 計測値情報の計測値です。
     */
    private BigDecimal keisoku = null;

    /**
     * 計測値情報の最新計測単位単位名称です。
     */
    private String newKeisokutaniNm = null;

    /**
     * 計測値端子種別CDです。
     */
    private int keisokutansisbtCd = NullValueConstants.INT_NULL;

    /**
     * しきい値設定値です。
     */
    private BigDecimal sikiValue = null;

    /**
     * 計測値情報の計測値エラーコードです。
     */
    private int keisokuErrCd = NullValueConstants.INT_NULL;

    /**
     * 計測値情報の設定値識別CDです。
     */
    private int setteisbtCd = NullValueConstants.INT_NULL;

    /**
     * 最新設定値識別名称です。
     */
    private String newestSetteisbtNm = null;
    //v2_2-28 追加開始
    /**
     * 設定値状態識別CDです。
     */
    private int setteiJyotaiSbtCd = NullValueConstants.INT_NULL;
    //v2_2-28 追加終了
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    BilSttnDetailMeasValInfo() {
    }


    /**
     * <p>[概 要] 最新計測内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新計測内容名称
     */
    public String getNewestKeisokuNm() {
        return this.newestKeisokuNm;
    }

    /**
     * <p>[概 要] 最新計測内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kNewKeisokuNm 最新計測内容名称
     */
    public void setNewestKeisokuNm(String kNewKeisokuNm) {
            this.newestKeisokuNm = kNewKeisokuNm;
    }

    /**
     * <p>[概 要] 計測値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値
     */
    public BigDecimal getKeisoku() {
        return this.keisoku;
    }

    /**
     * <p>[概 要] 計測値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku 計測値
     */
    void setKeisoku(BigDecimal newKeisoku) {
            this.keisoku = newKeisoku;
    }

    /**
     * <p>[概 要] 最新計測単位名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新計測単位名称
     */
    public String getNewestKeisokutaniNm() {
        return this.newKeisokutaniNm;
    }

    /**
     * <p>[概 要] 最新計測単位名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kNewKeisokutaniNm 最新計測単位名称
     */
    public void setNewestKeisokutaniNm(String kNewKeisokutaniNm) {
            this.newKeisokutaniNm = kNewKeisokutaniNm;
    }

    /**
     * <p>[概 要] しきい値設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return しきい値設定値
     */
    public BigDecimal getSikiValue() {

        return this.sikiValue;
    }

    /**
     * <p>[概 要] しきい値設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikiValue sikiValue しきい値設定値
     */
    public void setSikiValue(BigDecimal newSikiValue) {

        this.sikiValue = newSikiValue;
    }

    /**
     * <p>[概 要] 計測端子種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測端子種別CD
     */
    public int getKeisokutansisbtCd() {

        return keisokutansisbtCd;
    }

    /**
     * <p>[概 要] 計測端子種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutansisbtCd 計測端子種別CD
     */
    public void setKeisokutansisbtCd(int newKeisokutansisbtCd) {

        keisokutansisbtCd = newKeisokutansisbtCd;
    }

    /**
     * <p>[概 要] 極性を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 極性
     */
    public String getKyokusei() {
        return this.kyokusei;
    }

    /**
     * <p>[概 要] 極性を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyokusei 極性
     */
    void setKyokusei(String newKyokusei) {
            this.kyokusei = newKyokusei;
    }

    /**
     * <p>[概 要] 計測値エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード
     */
    public int getKeisokuErrCd() {
        return this.keisokuErrCd;
    }

    /**
     * <p>[概 要] 計測値エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param aKeisokuErrCd 計測値エラーコード
     */
    public void setKeisokuErrCd(int aKeisokuErrCd) {
        this.keisokuErrCd = aKeisokuErrCd;
    }

    /**
     * <p>[概 要] 設定値識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別CD
     */
    public int getSetteisbtCd() {
        return this.setteisbtCd;
    }

    /**
     * <p>[概 要] 設定値識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param aSetteisbtCd 設定値識別CD
     */
    public void setSetteisbtCd(int aSetteisbtCd) {
        this.setteisbtCd = aSetteisbtCd;
    }

    /**
     * <p>[概 要] 最新設定値識別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新設定値識別名称
     */
    public String getNewestSetteisbtNm() {
        return this.newestSetteisbtNm;
    }

    /**
     * <p>[概 要] 最新設定値識別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kNewestSetteisbtNm 最新設定値識別名称
     */
    public void setNewestSetteisbtNm(String kNewestSetteisbtNm) {
        this.newestSetteisbtNm = kNewestSetteisbtNm;
    }

    /**
     * <p>[概 要] 設定値状態識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-28 追加</p>
     * @param newSetteiJyotaiSbtCd 設定値状態識別CD
     */
    public void setSetteiJyotaiSbtCd(int newSetteiJyotaiSbtCd) {
        setteiJyotaiSbtCd = newSetteiJyotaiSbtCd;
    }

    /**
     * <p>[概 要] 設定値状態識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-28 追加</p>
     * @return 設定値状態識別CD
     */
    public int getSetteiJyotaiSbtCd() {
        return this.setteiJyotaiSbtCd;
    }
    /**
     * <p>[概 要] 画面表示用に編集した計測値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-28変更</p>
     * @param alarmDistingCd 警報識別CD
     * @param equipIFKind    設備I/F種別
     * @param tm1Value       時間しきい値1設定値
     * @param tm2Value       時間しきい値2設定値
     * @return 画面表示用に編集した計測値
     */
    public String[] getTableMeasValue(int alarmDistingCd,
                                       int equipIFKind,
                                       int tm1Value,
                                       int tm2Value) {

        MeasureValueUtil.MeasureValueParameters params = new MeasureValueUtil.MeasureValueParameters();

        // 計測内容名称設定
        params.setKeisokuNm(getNewestKeisokuNm());
        // 計測値設定
        params.setMeasValue(getKeisoku());
        // 極性設定
        params.setPoleMark(getKyokusei());
        // 計測単位名称設定
        params.setUnit(getNewestKeisokutaniNm());
        // しきい値設定値設定
        params.setSikiValue(getSikiValue());
        // 計測端子種別CD
        params.setKeisokutansisbtCd(getKeisokutansisbtCd());
        // 計測値エラーコード
        params.setMeasValueErrorCd(getKeisokuErrCd());
        // 設定値識別名称
        params.setSetteisbtNm(getNewestSetteisbtNm());
        // 警報識別CD
        params.setKeihoSibtCd(alarmDistingCd);
        // 設備I/F種別
        params.setEquipIFKind(equipIFKind);
        // 時間しきい値1設定値
        params.setTm1Value(tm1Value);
        // 時間しきい値2設定値
        params.setTm2Value(tm2Value);
        //v2_2-28 追加開始
        // 設定値状態識別CD
        params.setSetteiJyotaiSbtCd(getSetteiJyotaiSbtCd());
        //v2_2-28 追加終了
        return MeasureValueUtil.getDispMeasValue(params);
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-28変更</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        // 最新計測値名称
        sb.append("newKeisokuNm = ");
        sb.append(this.newestKeisokuNm);
        // 計測値
        sb.append(", keisoku = ");
        sb.append(this.keisoku);
        // 極性
        sb.append(", kyokusei = ");
        sb.append(this.kyokusei);
        // 最新計測単位名称
        sb.append(", keisokutaniNm = ");
        sb.append(this.newKeisokutaniNm);
        // 計測値エラーコード
        sb.append(", keisokuErrCd = ");
        sb.append(this.keisokuErrCd);
        // 最新計測単位名称
        sb.append(", keisokutaniNm = ");
        sb.append(this.newKeisokutaniNm);
        // 計測値端子種別CD
        sb.append(", keisokutansisbtCd = ");
        sb.append(this.keisokutansisbtCd);
        // しきい値設定値
        sb.append(", sikiValue = ");
        sb.append(sikiValue);
        // 設定値識別CD
        sb.append(", setteisbtCd = ");
        sb.append(this.setteisbtCd);
        // 最新設定値識別名称
        sb.append(", newSetteisbtNm = ");
        sb.append(newestSetteisbtNm);
        //v2_2-28 追加開始
        // 設定値状態識別CD
        sb.append(", setteiJyotaiSbtCd = ");
        sb.append(setteiJyotaiSbtCd);
        //v2_2-28 追加終了

        return sb.toString();
    }

}

/*
 * $Log: BilSttnDetailMeasValInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */