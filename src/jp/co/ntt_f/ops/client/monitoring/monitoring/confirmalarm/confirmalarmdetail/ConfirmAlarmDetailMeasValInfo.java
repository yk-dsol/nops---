package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

import java.math.BigDecimal;

import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.SingleSpaceReplace;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;

/**
 * <p>[概 要] 警報確認詳細画面の計測値情報保持クラスです。</p>
 * <p>[詳 細] 警報キャッシュから取得した警報確認詳細画面で扱う計測値情報を保持します。</p>
 * <p>[備 考] データアクセサメソッドのみのクラスです。</p>
 * <p>[履 歴] 2006/12/26 v2_2-28 変更。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 * @author 2006/12/26 李 可 v2_2-28 変更
 */
public final class ConfirmAlarmDetailMeasValInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmDetailMeasValInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 計測値名称、計測値の文字列長です。
     */
    private static final int MEAS_CHAR_LEGTH = 16;

    /**
     * 警報キャッシュ計測値情報の計測内容CDです。
     */
    private int keisokuCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ計測値情報の計測内容名称です。
     */
    private String keisokuNm = null;

    /**
     * 警報キャッシュ計測値情報の極性です。
     */
    private String kyokusei = null;

    /**
     * 警報キャッシュ計測値情報の計測値です。
     */
    private BigDecimal keisoku = null;

    /**
     * 警報キャッシュ計測値情報の計測単位単位名称です。
     */
    private String keisokutaniNm = null;

    /**
     * 警報キャッシュ計測値情報のしきい値設定値です。
     */
    private BigDecimal sikiValue;

    /**
     * 警報キャッシュ計測値情報の計測端子種別CDです。
     */
    private int keisokutansisbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ計測値情報の設定値識別CDです。
     */
    private int setteisbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ計測値情報の計測値エラーコードです。
     */
    private int keisokuErrCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ計測値情報の設定値識別名称です。
     */
    private String setteisbtNm = null;

    /**
     * 警報キャッシュ設備I/F種別です。
     */
    private int sotiIfCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュテーブル表示用に編集した計測内容名称です。
     */
    private String tableMeasNm = null;

    /**
     * 警報キャッシュテーブル表示用に編集した計測値です。
     */
    private String tableMeasVal = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    ConfirmAlarmDetailMeasValInfo() {
    }

    /**
     * <p>[概 要] 計測内容CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容CD
     */
    public int getKeisokuCd() {
        return this.keisokuCd;
    }

    /**
     * <p>[概 要] 計測内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuCd 計測内容CD
     */
    public void setKeisokuCd(int newKeisokuCd) {
        this.keisokuCd = newKeisokuCd;
    }

    /**
     * <p>[概 要] 計測内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容名称
     */
    public String getKeisokuNm() {
        return this.keisokuNm;
    }

    /**
     * <p>[概 要] 計測内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuNm 計測内容名称
     */
    void setKeisokuNm(String newKeisokuNm) {
        this.keisokuNm = newKeisokuNm;
    }

    /**
     * <p>[概 要] テーブル表示用に編集した計測内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル表示用に編集した計測内容名称
     */
    String getTableMeasNm() {
        return this.tableMeasNm;
    }

    //v2_2-28 追加開始
    /**
     * 設定値状態識別CDです。
     */
    private int setteiJyotaiSbtCd = NullValueConstants.INT_NULL;
    //v2_2-28 追加終了
    
    /**
     * <p>[概 要] CSV出力用計測内容名称を返します。</p>
     * <p>[詳 細] CSV出力用に編集した計測内容名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容名称
     */
    String getCsvKeisokuNm() {
        // CSV出力用に編集した計測値内容名称を取得し、返す
        return StringUtil.rightPadding(
                this.getTableMeasNm(), PaddingCharConstants.DOUBLE_PADDING_CHAR, MEAS_CHAR_LEGTH);
    }

    /**
     * <p>[概 要] XML出力用計測内容名称を返します。</p>
     * <p>[詳 細] XML出力用に編集した計測内容名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容名称
     */
    String getXmlKeisokuNm() {
        // XML出力用に編集した計測値内容名称を取得し、返す
        return SingleSpaceReplace.replace(this.getTableMeasNm());
    }

    /**
     * <p>[概 要] テーブル表示用に編集した計測内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTableMeasNm テーブル表示用に編集した計測内容名称
     */
    void setTableMeasNm(String newTableMeasNm) {
        this.tableMeasNm = newTableMeasNm;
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
     * <p>[概 要] テーブル表示用に編集した計測値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル表示用に編集した計測値
     */
    String getTableMeasVal() {
        return this.tableMeasVal;
    }

    /**
     * <p>[概 要] XML出力用計測値を返します。</p>
     * <p>[詳 細] XML出力用に編集した計測値を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値
     */
    String getCsvKeisoku() {
        return StringUtil.rightPadding(
                    this.getTableMeasVal(), PaddingCharConstants.PADDING_CHAR, MEAS_CHAR_LEGTH);
    }

    /**
     * <p>[概 要] XML出力用計測値を返します。</p>
     * <p>[詳 細] XML出力用に編集した計測値を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値
     */
    String getXmlKeisoku() {
        return SingleSpaceReplace.replace(this.getTableMeasVal());
    }

    /**
     * <p>[概 要] テーブル表示用に編集した計測値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTableMeasVal テーブル表示用に編集した計測値
     */
    void setTableMeasVal(String newTableMeasVal) {
        this.tableMeasVal = newTableMeasVal;
    }

    /**
     * <p>[概 要] 計測単位名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位名称
     */
    public String getKeisokutaniNm() {
        return this.keisokutaniNm;
    }

    /**
     * <p>[概 要] 計測単位名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniNm 計測単位名称
     */
    void setKeisokutaniNm(String newKeisokutaniNm) {
        this.keisokutaniNm = newKeisokutaniNm;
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
     * @param newSikiValue しきい値設定値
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
        return this.keisokutansisbtCd;
    }

    /**
     * <p>[概 要] 計測端子種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutansisbtCd 計測端子種別CD
     */
    public void setKeisokutansisbtCd(int newKeisokutansisbtCd) {
        this.keisokutansisbtCd = newKeisokutansisbtCd;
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
     * @param newKeisokuErrCd 計測値エラーコード
     */
    void setKeisokuErrCd(int newKeisokuErrCd) {
        this.keisokuErrCd = newKeisokuErrCd;
    }

    /**
     * <p>[概 要] 設定値識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別CD
     */
    int getSetteisbtCd() {
        return this.setteisbtCd;
    }

    /**
     * <p>[概 要] 設定値識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtCd 設定値識別CD
     */
    void setSetteisbtCd(int newSetteisbtCd) {
        this.setteisbtCd = newSetteisbtCd;
    }

    /**
     * <p>[概 要] 設定値識別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別名称
     */
    public String getSetteisbtNm() {
        return this.setteisbtNm;
    }

    /**
     * <p>[概 要] 設定値識別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtNm 設定値識別名称
     */
    void setSetteisbtNm(String newSetteisbtNm) {
        this.setteisbtNm = newSetteisbtNm;
    }

    /**
     * <p>[概 要] 設備I/F種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備I/F種別
     */
    public int getSotiIfCd() {
        return this.sotiIfCd;
    }

    /**
     * <p>[概 要] 設備I/F種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIfCd 設備I/F種別
     */
    void setSotiIfCd(int newSotiIfCd) {
         this.sotiIfCd = newSotiIfCd;
    }

    /** 
     * <p>[概 要] 設定値状態識別CDを設定します。</p>        
     * <p>[詳 細] 特にありません。</p>        
     * <p>[備 考] 特にありません。</p>        
     * <p>[履 歴] v2_2-28 追加。</p>        
     * @param newSetteiJyotaiSbtCd 設定値状態識別CD        
     */ 
    public void setSetteiJyotaiSbtCd(int newSetteiJyotaiSbtCd) {
        setteiJyotaiSbtCd = newSetteiJyotaiSbtCd;
    }   

    /** 
     * <p>[概 要] 設定値状態識別CDを返します。</p>     
     * <p>[詳 細] 特にありません。</p>        
     * <p>[備 考] 特にありません。</p>        
     * <p>[履 歴] v2_2-28 追加。</p>        
     * @return 設定値状態識別CD        
     */ 
    public int getSetteiJyotaiSbtCd() {
        return this.setteiJyotaiSbtCd;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        // 計測内容CD
        sb.append("keisokuCd = ");
        sb.append(this.keisokuCd);
        // 計測内容名称
        sb.append(", keisokuNm = ");
        sb.append(this.keisokuNm);
        // 極性
        sb.append(", kyokusei = ");
        sb.append(this.kyokusei);
        // 計測値
        sb.append(", keisoku = ");
        sb.append(this.keisoku);
        // 計測単位名称
        sb.append(", keisokutaniNm = ");
        sb.append(this.keisokutaniNm);
        // しきい値
        sb.append(", sikiValue = ");
        sb.append(this.sikiValue);
        // 計測端子種別CD
        sb.append(", keisokutansisbtCd = ");
        sb.append(this.keisokutansisbtCd);
        // 設定値識別CD
        sb.append(", setteisbtCd = ");
        sb.append(this.setteisbtCd);
        // 計測値エラーコード
        sb.append(", keisokuErrCd = ");
        sb.append(this.keisokuErrCd);
        // 設定値識別名称
        sb.append(", setteisbtNm = ");
        sb.append(this.setteisbtNm);
        // 設備I/F種別
        sb.append(", sotiIfCd = ");
        sb.append(this.sotiIfCd);
        // テーブル表示用に編集した計測内容名称
        sb.append(", tableMeasNm = ");
        sb.append(this.tableMeasNm);
        // テーブル表示用に編集した計測値
        sb.append(", tableMeasVal = ");
        sb.append(this.tableMeasVal);
        //v2_2-28 追加開始
        // 設定値状態識別CD
        sb.append(", setteiJyotaiSbtCd = ");
        sb.append(setteiJyotaiSbtCd);
        //v2_2-28 追加終了

        return sb.toString();
    }
}

/*
 * $Log: ConfirmAlarmDetailMeasValInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
