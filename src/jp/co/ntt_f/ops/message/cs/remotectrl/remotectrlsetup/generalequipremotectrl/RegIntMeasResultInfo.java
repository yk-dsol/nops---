package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.math.BigDecimal;
import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 定間隔計測値情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class RegIntMeasResultInfo implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasResultInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 設備I/F種別です。
     */
    private int sotiIfCd = NullValueConstants.INT_NULL;

    /**
     * 時計情報です。
     */
    private Timestamp time = null;

    /**
     * 計測値です。
     */
    private BigDecimal keisoku = null;

    /**
     * 極性です。
     */
    private String kyokusei = null;

    /**
     * 計測内容CDです。
     */
    private int keisokuCd = NullValueConstants.INT_NULL;

    /**
     * 計測内容名称です。
     */
    private String keisokuNm = null;

    /**
     * 計測単位名称です。
     */
    private String keisokutaniNm = null;

    /**
     * 計測値エラーコードです。
     */
    private int keisokuErrCd = NullValueConstants.INT_NULL;

    /**
     * 計測端子種別CDです。
     */
    private int keisokutansiSbtCd = NullValueConstants.INT_NULL;

    /**
     * 計測値エラー値です。
     */
    private String keisokuErrVal = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegIntMeasResultInfo() {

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
     * <p>[概 要] 時計情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報
     */
    public Timestamp getTime() {

        return time;
    }


    /**
     * <p>[概 要] 時計情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTime 時計情報
     */
    public void setTime(Timestamp newTime) {

        time = newTime;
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
     * <p>[概 要] 計測端子種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測端子種別CD
     */
    public int getKeisokutansiSbtCd() {

        return keisokutansiSbtCd;
    }


    /**
     * <p>[概 要] 計測端子種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutansiSbtCd 計測端子種別CD
     */
    public void setKeisokutansiSbtCd(int newKeisokutansiSbtCd) {

        keisokutansiSbtCd = newKeisokutansiSbtCd;
    }


    /**
     * <p>[概 要] 計測値エラー値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラー値
     */
    public String getKeisokuErrVal() {

        return keisokuErrVal;
    }


    /**
     * <p>[概 要] 計測値エラー値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrVal 計測値エラー値
     */
    public void setKeisokuErrVal(String newKeisokuErrVal) {

        keisokuErrVal = newKeisokuErrVal;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index インデックス
     * @return 文字列
     */
    public String toString(int index) {

        StringBuffer sb = new StringBuffer();
        sb.append("sotiIfCd[" + index + "] = ");
        sb.append(sotiIfCd);
        sb.append(", time[" + index + "] = ");
        sb.append(time);
        sb.append(", keisoku[" + index + "] = ");
        sb.append(keisoku);
        sb.append(", kyokusei[" + index + "] = ");
        sb.append(kyokusei);
        sb.append(", keisokuCd[" + index + "] = ");
        sb.append(keisokuCd);
        sb.append(", keisokuNm[" + index + "] = ");
        sb.append(keisokuNm);
        sb.append(", keisokutaniNm[" + index + "] = ");
        sb.append(keisokutaniNm);
        sb.append(", keisokuErrCd[" + index + "] = ");
        sb.append(keisokuErrCd);
        sb.append(", keisokutansiSbtCd[" + index + "] = ");
        sb.append(keisokutansiSbtCd);
        sb.append(", keisokuErrVal[" + index + "] = ");
        sb.append(keisokuErrVal);
        return sb.toString();
    }

}

/*
 * $Log: RegIntMeasResultInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

