package jp.co.ntt_f.ops.message.cs.support.supportbasic.common;

import java.math.BigDecimal;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応履歴計測値BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/02/02 v2_2-28 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 * @author 2007/02/02 小西仁志 v2_2-28 変更
 */
public class SupportMeasureBO
        implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportMeasureBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対応履歴IDです。
     */
    private long taiouRid = NullValueConstants.LONG_NULL;

    /**
     * 警報識別CDです。
     */
    private int keihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 設備I/F種別です。
     */
    private int sotiIfCd = NullValueConstants.INT_NULL;

    /**
     * 警報計測値履歴IDです。
     */
    private long keisokuRid = NullValueConstants.LONG_NULL;

    /**
     * 警報計測値グループIDです。
     */
    private long keisokuGid = NullValueConstants.LONG_NULL;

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
     * 設定値状態識別CDです。
     */
    private int setteiJyotaisbtCd = NullValueConstants.INT_NULL;

    // v2_2-28追加開始
    /**
     * 設定値状態識別名称
     */
    private String setteiJyotaiSbtNm;
    //v2_2-28追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportMeasureBO() {
        super();
    }

    /**
     * <p>[概 要] 対応履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応履歴ID
     */
    public long getTaiouRid() {
        return taiouRid;
    }

    /**
     * <p>[概 要] 対応履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouRid 対応履歴ID
     */
    public void setTaiouRid(long newTaiouRid) {
        taiouRid = newTaiouRid;
    }

    /**
     * <p>[概 要] 警報識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別CD
     */
    public int getKeihoSibtCd() {
        return keihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別CD
     */
    public void setKeihoSibtCd(int newKeihoSibtCd) {
        keihoSibtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要] 設備I/F種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備I/F種別
     */
    public int getSotiIfCd() {
        return sotiIfCd;
    }

    /**
     * <p>[概 要] 設備I/F種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIfCd 設備I/F種別
     */
    public void setSotiIfCd(int newSotiIfCd) {
        sotiIfCd = newSotiIfCd;
    }

    /**
     * <p>[概 要] 警報計測値履歴IDを返します。</p>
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
     * <p>[概 要] 警報計測値グループIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報計測値グループID
     */
    public long getKeisokuGid() {
        return keisokuGid;
    }

    /**
     * <p>[概 要] 警報計測値グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuGid 警報計測値グループID
     */
    public void setKeisokuGid(long newKeisokuGid) {
        keisokuGid = newKeisokuGid;
    }

    /**
     * <p>[概 要] 計測内容CDを返します。</p>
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
     * <p>[概 要] 計測内容名称を返します。</p>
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
     * <p>[概 要] 計測単位CDを返します。</p>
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
     * <p>[概 要] 計測単位名称を返します。</p>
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
     * <p>[概 要] 極性を返します。</p>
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
     * <p>[概 要] 設定値識別CDを返します。</p>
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
     * <p>[概 要] 設定値識別名称を返します。</p>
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
     * @param newSikiValue しきい値設定値
     */
    public void setSikiValue(BigDecimal newSikiValue) {
        sikiValue = newSikiValue;
    }

    /**
     * <p>[概 要] 設定値状態識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値状態識別CD
     */
    public int getSetteiJyotaisbtCd() {
        return setteiJyotaisbtCd;
    }

    /**
     * <p>[概 要] 設定値状態識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteiJyotaisbtCd 設定値状態識別CD
     */
    public void setSetteiJyotaisbtCd(int newSetteiJyotaisbtCd) {
        setteiJyotaisbtCd = newSetteiJyotaisbtCd;
    }

    // v2_2-28追加開始
    /**
     * <P>[概 要] 設定値状態識別名称を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * <p>[履 歴] v2_2-28 追加</P>
     * @return 設定値状態識別名称
     */
    public String getSetteiJyotaiSbtNm() {
        return setteiJyotaiSbtNm;
    }

    /**
     * <p>[概 要] 設定値状態識別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-28 追加</P>
     * @param newSetteiJyotaiSbtNm 設定値状態識別名称
     */
    public void setSetteiJyotaiSbtNm(String newSetteiJyotaiSbtNm) {
        setteiJyotaiSbtNm = newSetteiJyotaiSbtNm;
    }
    //v2_2-28追加終了

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", taiouRid = ");
        sb.append(taiouRid);
        sb.append(", keihoSibtCd = ");
        sb.append(keihoSibtCd);
        sb.append(", sotiIfCd = ");
        sb.append(sotiIfCd);
        sb.append(", keisokuRid = ");
        sb.append(keisokuRid);
        sb.append(", keisokuGid = ");
        sb.append(keisokuGid);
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
        sb.append(", setteiJyotaisbtCd = ");
        sb.append(setteiJyotaisbtCd);
        //v2_2-28 追加開始
        sb.append(", setteiJyotaiSbtNm = ");
        sb.append(setteiJyotaiSbtNm);
        //v2_2-28追加終了

        return sb.toString();

    }

}

/*
 * $Log: SupportMeasureBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
