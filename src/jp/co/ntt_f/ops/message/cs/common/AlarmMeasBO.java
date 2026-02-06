package jp.co.ntt_f.ops.message.cs.common;

import java.math.BigDecimal;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測値の格納クラスです。</p>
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
public final class AlarmMeasBO implements IBusinessObject {



    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMeasBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報計測値履歴IDです。
     */
    private long keisokuRid = NullValueConstants.LONG_NULL;

    /**
     * 計測内容CDです。
     */
    private int keisokuCd = NullValueConstants.INT_NULL;

    /**
     * 計測内容名称です。
     */
    private String keisokuNm;

    /**
     * 計測端子種別CDです。
     */
    private int keisokutansisbtCd = NullValueConstants.INT_NULL;

    /**
     * 計測単位CDです。
     */
    private int keisokutaniCd = NullValueConstants.INT_NULL;

    /**
     * 計測単位名称です。
     */
    private String keisokutaniNm;

    /**
     * 極性です。
     */
    private String kyokusei;

    /**
     * 計測値です。
     */
    private BigDecimal keisoku;

    /**
     * 計測値エラーコードです。
     */
    private int keisokuErrCd = NullValueConstants.INT_NULL;

    /**
     * 設定値識別CDです。
     */
    private int setteisbtCd = NullValueConstants.INT_NULL;

    /**
     * 設定値識別名称です。
     */
    private String setteisbtNm;

    /**
     * しきい値設定値です。
     */
    private BigDecimal sikiValue;

    /**
     * <p>[概 要] 警報計測値履歴IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報計測値履歴ID
     */
    public long getKeisokuRid() {
        return keisokuRid;
    }

    /**
     * <p>[概 要] 警報計測値履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuRid 警報計測値履歴ID
     */
    public void setKeisokuRid(long newKeisokuRid) {
        keisokuRid = newKeisokuRid;
    }

    /**
     * <p>[概 要] 計測内容CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容CD
     */
    public int getKeisokuCd() {
        return keisokuCd;
    }

    /**
     * <p>[概 要] 計測内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuCd 計測内容CD
     */
    public void setKeisokuCd(int newKeisokuCd) {
        keisokuCd = newKeisokuCd;
    }

    /**
     * <p>[概 要] 計測内容名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容名称
     */
    public String getKeisokuNm() {
        return keisokuNm;
    }

    /**
     * <p>[概 要] 計測内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuNm 計測内容名称
     */
    public void setKeisokuNm(String newKeisokuNm) {
        keisokuNm = newKeisokuNm;
    }

    /**
     * <p>[概 要] 計測端子種別CDを取得します。</p>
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
     * <p>[概 要] 計測単位CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位CD
     */
    public int getKeisokutaniCd() {
        return keisokutaniCd;
    }

    /**
     * <p>[概 要] 計測単位CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniCd 計測単位CD
     */
    public void setKeisokutaniCd(int newKeisokutaniCd) {
        keisokutaniCd = newKeisokutaniCd;
    }

    /**
     * <p>[概 要] 計測単位名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位名称
     */
    public String getKeisokutaniNm() {
        return keisokutaniNm;
    }

    /**
     * <p>[概 要] 計測単位名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniNm 計測単位名称
     */
    public void setKeisokutaniNm(String newKeisokutaniNm) {
        keisokutaniNm = newKeisokutaniNm;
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
     * <p>[概 要] 計測値エラーコードを取得します。</p>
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
     * <p>[概 要] 設定値識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別CD
     */
    public int getSetteisbtCd() {
        return setteisbtCd;
    }

    /**
     * <p>[概 要] 設定値識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtCd 設定値識別CD
     */
    public void setSetteisbtCd(int newSetteisbtCd) {
        setteisbtCd = newSetteisbtCd;
    }

    /**
     * <p>[概 要] 設定値識別名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別名称
     */
    public String getSetteisbtNm() {
        return setteisbtNm;
    }

    /**
     * <p>[概 要] 設定値識別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtNm 設定値識別名称
     */
    public void setSetteisbtNm(String newSetteisbtNm) {
        setteisbtNm = newSetteisbtNm;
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
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("keisokuRid = ");
        sb.append(keisokuRid);
        sb.append(", keisokuCd = ");
        sb.append(keisokuCd);
        sb.append(", keisokuNm = ");
        sb.append(keisokuNm);
        sb.append(", keisokutansisbtCd = ");
        sb.append(keisokutansisbtCd);
        sb.append(", keisokutaniCd = ");
        sb.append(keisokutaniCd);
        sb.append(", keisokutaniNm = ");
        sb.append(keisokutaniNm);
        sb.append(", kyokusei = ");
        sb.append(kyokusei);
        sb.append(", keisoku = ");
        sb.append(keisoku);
        sb.append(", keisokuErrCd = ");
        sb.append(keisokuErrCd);
        sb.append(", setteisbtCd = ");
        sb.append(setteisbtCd);
        sb.append(", setteisbtNm = ");
        sb.append(setteisbtNm);
        sb.append(", sikiValue = ");
        sb.append(sikiValue);

        return sb.toString();

    }

    /**
     * <p>[概 要] 計測値情報のディープコピーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値情報
     */
    public Object clone() {

        AlarmMeasBO bo = new AlarmMeasBO();

        bo.setKeisokuRid(this.keisokuRid);
        bo.setKeisokuCd(this.keisokuCd);
        bo.setKeisokuNm(this.keisokuNm);
        bo.setKeisokutansisbtCd(this.keisokutansisbtCd);
        bo.setKeisokutaniCd(this.keisokutaniCd);
        bo.setKeisokutaniNm(this.keisokutaniNm);
        bo.setKyokusei(this.kyokusei);
        bo.setKeisoku(this.keisoku);
        bo.setKeisokuErrCd(this.keisokuErrCd);
        bo.setSetteisbtCd(this.setteisbtCd);
        bo.setSetteisbtNm(this.setteisbtNm);
        bo.setSikiValue(this.sikiValue);

        return (bo);
    }
}

/*
 * $Log: AlarmMeasBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */