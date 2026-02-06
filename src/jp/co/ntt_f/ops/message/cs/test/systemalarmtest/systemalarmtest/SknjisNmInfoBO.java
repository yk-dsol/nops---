package jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 試験状態名称情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class SknjisNmInfoBO  implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SknjisNmInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 試験状態ＣＤです。
     */
    private String sknjisCd = null;

    /**
     * 試験状態名称です。
     */
    private String sknjisNm = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SknjisNmInfoBO() {

    }


    /**
     * <p>[概 要] 試験状態ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験状態ＣＤ
     */
    public String getSknjisCd() {

        return sknjisCd;
    }


    /**
     * <p>[概 要] 試験状態ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknjisCd 試験状態ＣＤ
     */
    public void setSknjisCd(String newSknjisCd) {

        sknjisCd = newSknjisCd;
    }


    /**
     * <p>[概 要] 試験状態名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験状態名称
     */
    public String getSknjisNm() {

        return sknjisNm;
    }


    /**
     * <p>[概 要] 試験状態名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknjisNm 試験状態名称
     */
    public void setSknjisNm(String newSknjisNm) {

        sknjisNm = newSknjisNm;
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
        sb.append("[sknjisCd = ");
        sb.append(sknjisCd);
        sb.append(", sknjisNm = ");
        sb.append(sknjisNm);
        sb.append("]");

        return sb.toString();
    }
}

/*
 * $Log: SknjisNmInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */