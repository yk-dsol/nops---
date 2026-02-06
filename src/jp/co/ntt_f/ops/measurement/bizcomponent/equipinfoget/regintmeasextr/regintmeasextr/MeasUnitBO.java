package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.regintmeasextr.regintmeasextr;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測単位情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class MeasUnitBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasUnitBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 計測単位CDです。
     */
    private int keisokutaniCd = NullValueConstants.INT_NULL;

    /**
     * 計測単位名称です。
     */
    private String keisokutaniNm;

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
     * <p>[概 要] 計測単位名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位名称
     */
    public String getKeisokutaniNm() {
        return keisokutaniNm;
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
     * <p>[概 要] 計測単位名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniNm 計測単位名称
     */
    public void setKeisokutaniNm(String newKeisokutaniNm) {
        keisokutaniNm = newKeisokutaniNm;
    }

    /**
     * <p>[概 要] 文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("keisokutaniCd = ");
        sb.append(keisokutaniCd);
        sb.append(", keisokutaniNm = ");
        sb.append(keisokutaniNm);

        return sb.toString();
    }
}

/*
 * $Log: MeasUnitBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
