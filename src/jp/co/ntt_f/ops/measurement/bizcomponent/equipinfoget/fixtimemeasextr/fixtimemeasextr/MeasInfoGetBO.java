package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.math.BigDecimal;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class MeasInfoGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 情報転送装置IDです。
     */
    private String xferId;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 計測単位CDです。
     */
    private int keisokutaniCd = NullValueConstants.INT_NULL;

    /**
     * 計測内容CDです。
     */
    private int keisokuCd = NullValueConstants.INT_NULL;

    /**
     * 定格容量値です。
     */
    private BigDecimal teikaku;

    /**
     * 計測端子番号です。
     */
    private int keisokuNo = NullValueConstants.INT_NULL;

    /**
     * 補正値です。
     */
    private BigDecimal hosei;

    /**
     * 倍率です。
     */
    private BigDecimal bairitu;

    /**
     * 計測内容名称です。
     */
    private String keisokuNm;

    /**
     * 計測単位名称です。
     */
    private String keisokutaniNm;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MeasInfoGetBO() {
    }

    /**
     * <p>[概 要] 情報転送装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ID
     */
    public String getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ID
     */
    public void setXferId(String newXferId) {
        xferId = newXferId;
    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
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
     * <p>[概 要] 定格容量値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定格容量値
     */
    public BigDecimal getTeikaku() {
        return teikaku;
    }

    /**
     * <p>[概 要] 定格容量値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeikaku 定格容量値
     */
    public void setTeikaku(BigDecimal newTeikaku) {
        teikaku = newTeikaku;
    }

    /**
     * <p>[概 要] 計測端子番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測端子番号
     */
    public int getKeisokuNo() {
        return keisokuNo;
    }

    /**
     * <p>[概 要] 計測端子番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuNo 計測端子番号
     */
    public void setKeisokuNo(int newKeisokuNo) {
        keisokuNo = newKeisokuNo;
    }

    /**
     * <p>[概 要] 補正値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 補正値
     */
    public BigDecimal getHosei() {
        return hosei;
    }

    /**
     * <p>[概 要] 補正値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHosei 補正値
     */
    public void setHosei(BigDecimal newHosei) {
        hosei = newHosei;
    }

    /**
     * <p>[概 要] 倍率を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 倍率
     */
    public BigDecimal getBairitu() {
        return bairitu;
    }

    /**
     * <p>[概 要] 倍率を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBairitu 倍率
     */
    public void setBairitu(BigDecimal newBairitu) {
        bairitu = newBairitu;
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
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("xferId = ");
        sb.append(xferId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", keisokutaniCd = ");
        sb.append(keisokutaniCd);
        sb.append(", keisokuCd = ");
        sb.append(keisokuCd);
        sb.append(", teikaku = ");
        sb.append(teikaku);
        sb.append(", keisokuNo = ");
        sb.append(keisokuNo);
        sb.append(", hosei = ");
        sb.append(hosei);
        sb.append(", bairitu = ");
        sb.append(bairitu);
        sb.append(", keisokuNm = ");
        sb.append(keisokuNm);
        sb.append(", keisokutaniNm = ");
        sb.append(keisokutaniNm);

        return sb.toString();

    }
}

/*
 * $Log: MeasInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
