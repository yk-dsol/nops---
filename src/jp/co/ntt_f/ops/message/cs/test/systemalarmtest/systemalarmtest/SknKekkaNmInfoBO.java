package jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 試験結果名称情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class SknKekkaNmInfoBO  implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SknKekkaNmInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 試験結果ＣＤです。
     */
    private int sknKekkaCd = NullValueConstants.INT_NULL;

    /**
     * ＭＮ試験結果名称です。
     */
    private String mnSknKekkaNm = null;

    /**
     * ＭＪ試験結果名称です。
     */
    private String mjSknKekkaNm = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SknKekkaNmInfoBO() {

    }


    /**
     * <p>[概 要] 試験結果ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験結果ＣＤ
     */
    public int getSknKekkaCd() {

        return sknKekkaCd;
    }


    /**
     * <p>[概 要] 試験結果ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknKekkaCd 試験結果ＣＤ
     */
    public void setSknKekkaCd(int newSknKekkaCd) {

        sknKekkaCd = newSknKekkaCd;
    }


    /**
     * <p>[概 要] ＭＮ試験結果名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＮ試験結果名称
     */
    public String getMnSknKekkaNm() {

        return mnSknKekkaNm;
    }


    /**
     * <p>[概 要] ＭＮ試験結果名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMnSknKekkaNm ＭＮ試験結果名称
     */
    public void setMnSknKekkaNm(String newMnSknKekkaNm) {

        mnSknKekkaNm = newMnSknKekkaNm;
    }


    /**
     * <p>[概 要] ＭＪ試験結果名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＪ試験結果名称
     */
    public String getMjSknKekkaNm() {

        return mjSknKekkaNm;
    }


    /**
     * <p>[概 要] ＭＪ試験結果名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMjSknKekkaNm ＭＪ試験結果名称
     */
    public void setMjSknKekkaNm(String newMjSknKekkaNm) {

        mjSknKekkaNm = newMjSknKekkaNm;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("[sknKekkaCd = ");
        sb.append(sknKekkaCd);
        sb.append(", mnSknKekkaNm = ");
        sb.append(mnSknKekkaNm);
        sb.append(", mjSknKekkaNm = ");
        sb.append(mjSknKekkaNm);
        sb.append("]");

        return sb.toString();
    }
}

/*
 * $Log: SknKekkaNmInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */