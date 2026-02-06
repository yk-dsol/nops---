package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.kannithrhld.kannithrhld;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測情報検索の検索結果データビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/27 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/27 米谷 幸城 初版
 */
final class KeisokuResultInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeisokuResultInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 計測内容ＣＤです。
     */
    private int keisokuCd = NullValueConstants.INT_NULL;

    /**
     * 計測内容名称です。
     */
    private String keisokuNm = null;

    /**
     * 極性です。
     */
    private String kyokusei = null;

    /**
     * 計測単位ＣＤです。
     */
    private int keisokutaniCd = NullValueConstants.INT_NULL;

    /**
     * 計測単位名称です。
     */
    private String keisokutaniNm = null;

    /**
     * <p>[概 要] 計測内容ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容ＣＤ
     */
    public int getKeisokuCd() {
        return keisokuCd;
    }

    /**
     * <p>[概 要] 計測内容ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuCd 計測内容ＣＤ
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
        return keisokuNm;
    }

    /**
     * <p>[概 要] 計測内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuNm 計測内容名称
     */
    public void setKeisokuNm(String newKeisokuNm) {
        this.keisokuNm = newKeisokuNm;
    }

    /**
     * <p>[概 要] 計測単位ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤ
     */
    public int getKeisokutaniCd() {
        return keisokutaniCd;
    }

    /**
     * <p>[概 要] 計測単位ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newkeisokutaniCd 計測単位ＣＤ
     */
    public void setKeisokutaniCd(int newkeisokutaniCd) {
        this.keisokutaniCd = newkeisokutaniCd;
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
        this.keisokutaniNm = newKeisokutaniNm;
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
        this.kyokusei = newKyokusei;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {
        StringBuffer sb = new StringBuffer("");
        sb.append("keisokuCd = [");
        sb.append(keisokuCd);
        sb.append("],");
        sb.append("keisokuNm = [");
        sb.append(keisokuNm);
        sb.append("],");
        sb.append("kyokusei = [");
        sb.append(kyokusei);
        sb.append("],");
        sb.append("keisokutaniCd = [");
        sb.append(keisokutaniCd);
        sb.append("],");
        sb.append("keisokutaniNm = [");
        sb.append(keisokutaniNm);
        sb.append("]");

        return sb.toString();
    }
}

/*
 * $Log: KeisokuResultInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
