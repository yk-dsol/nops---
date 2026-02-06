package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common;

import java.math.BigDecimal;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.MeasureValueUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 発生状況一覧機能で使用する計測値情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/12/22 v2_2-28 変更</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武藤 達彦
 */
public final class GenSttnListMeasValInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenSttnListMeasValInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 最新計測内容名称です。
     */
    private String newestKeisokuNm = null;

    /**
     * 計測値です。
     */
    private BigDecimal keisoku = null;

    /**
     * 極性です。
     */
    private String kyokusei = null;

    /**
     * 最新計測単位単位名称です。
     */
    private String newestKeisokutaniNm = null;

    /**
     * 計測値端子種別CDです。
     */
    private int keisokutansisbtCd = NullValueConstants.INT_NULL;

    /**
     * しきい値設定値です。
     */
    private BigDecimal sikiValue = null;

    /**
     * 計測値エラーコードです。
     */
    private int keisokuErrCd = NullValueConstants.INT_NULL;

    /**
     * 設定値識別CDです。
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
    public GenSttnListMeasValInfo() {
    }

    /**
     * <p>[概 要] 画面表示用に編集した計測値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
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
        //v2_2-28 追加行
        // 設定値状態識別CD
        params.setSetteiJyotaiSbtCd(getSetteiJyotaiSbtCd());

        return MeasureValueUtil.getDispMeasValue(params);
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
     * @param newNewestKeisokuNm 最新計測内容名称
     */
    public void setNewestKeisokuNm(String newNewestKeisokuNm) {

        this.newestKeisokuNm = newNewestKeisokuNm;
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
    public void setKeisoku(BigDecimal newKeisoku) {

        this.keisoku = newKeisoku;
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
    public void setKyokusei(String newKyokusei) {

        this.kyokusei = newKyokusei;
    }

    /**
     * <p>[概 要] 最新計測単位名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新計測単位名称
     */
    public String getNewestKeisokutaniNm() {

        return this.newestKeisokutaniNm;
    }

    /**
     * <p>[概 要] 最新計測単位名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestKeisokutaniNm 最新計測単位名称
     */
    public void setNewestKeisokutaniNm(String newNewestKeisokutaniNm) {

        this.newestKeisokutaniNm = newNewestKeisokutaniNm;
    }

    /**
     * <p>[概 要] しきい値設定値を返します。</p>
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
     * @param newSikiValue sikiValue しきい値設定値
     */
    public void setSikiValue(BigDecimal newSikiValue) {

        sikiValue = newSikiValue;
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
     * @param newKeisokuErrCd 計測値エラーコード
     */
    public void setKeisokuErrCd(int newKeisokuErrCd) {

        this.keisokuErrCd = newKeisokuErrCd;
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
     * @param newSetteisbtCd 設定値識別CD
     */
    public void setSetteisbtCd(int newSetteisbtCd) {

        this.setteisbtCd = newSetteisbtCd;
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
     * @param newNewestSetteisbtNm 最新設定値識別名称
     */
    public void setNewestSetteisbtNm(String newNewestSetteisbtNm) {

        this.newestSetteisbtNm = newNewestSetteisbtNm;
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
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // 最新計測値内容名称
        sb.append("newestKeisokuNm = ");
        sb.append(newestKeisokuNm);
        // 極性
        sb.append(", kyokusei = ");
        sb.append(kyokusei);
        // 計測値
        sb.append(", keisoku = ");
        sb.append(keisoku);
        // 最新計測単位名称
        sb.append(", newestKeisokutaniNm = ");
        sb.append(newestKeisokutaniNm);
        // しきい値設定値
        sb.append(", sikiValue = ");
        sb.append(sikiValue);
        // 計測値エラーコード
        sb.append(", keisokuErrCd = ");
        sb.append(keisokuErrCd);
        // 設定値識別CD
        sb.append(", setteisbtCd = ");
        sb.append(setteisbtCd);
        // 最新設定値識別名称
        sb.append(", newestSetteisbtNm = ");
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
 * $Log: GenSttnListMeasValInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */