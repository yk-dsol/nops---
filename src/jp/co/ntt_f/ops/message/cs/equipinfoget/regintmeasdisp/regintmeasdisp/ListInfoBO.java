package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.util.Comparator;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ＣＤと名称を持つリスト情報の一件です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class ListInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ListInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ＣＤをソートのキーとすることを示します。
     */
    public static final int SORT_KEY_CD = 1;

    /**
     * 名称をソートのキーとすることを示します。
     */
    public static final int SORT_KEY_NM = 2;

    /**
     * ＣＤです。
     */
    private int cd = NullValueConstants.INT_NULL;

    /**
     * 名称です。
     */
    private String nm;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ListInfoBO() {

    }


    /**
     * <p>[概 要] ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＣＤ
     */
    public int getCd() {

        return cd;
    }


    /**
     * <p>[概 要] ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCd ＣＤ
     */
    public void setCd(int newCd) {

        cd = newCd;
    }


    /**
     * <p>[概 要] 名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 名称
     */
    public String getNm() {

        return nm;
    }


    /**
     * <p>[概 要] 名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNm 名称
     */
    public void setNm(String newNm) {

        nm = newNm;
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
        sb.append("cd = ");
        sb.append(cd);
        sb.append(", nm = ");
        sb.append(nm);
        return sb.toString();

    }

    /**
     * <p>[概 要] リスト情報のＣＤで順序付けを行うコンパレータです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 藤本 薫
     */
    public static class CdComparator implements Comparator {

        /**
         * <p>[概 要] 順序付けのために 2 つの引数を比較します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param o1 比較対象の最初のオブジェクト
         * @param o2 比較対象の2番目のオブジェクト
         * @return 最初の引数が2番目の引数より小さい場合は負の整数、両方が等しい場合は0、
         *          最初の引数が2番目の引数より大きい場合は正の整数
         */
        public int compare(Object o1, Object o2) {
            return new Integer(((ListInfoBO)o1).getCd()).compareTo(new Integer(((ListInfoBO)o2).getCd()));
        }
    }

    /**
     * <p>[概 要] リスト情報の名称で順序付けを行うコンパレータです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 藤本 薫
     */
    public static class NmComparator implements Comparator {

        /**
         * <p>[概 要] 順序付けのために 2 つの引数を比較します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param o1 比較対象の最初のオブジェクト
         * @param o2 比較対象の2番目のオブジェクト
         * @return 最初の引数が2番目の引数より小さい場合は負の整数、両方が等しい場合は0、
         *          最初の引数が2番目の引数より大きい場合は正の整数
         */
        public int compare(Object o1, Object o2) {
            return ((ListInfoBO)o1).getNm().compareTo(((ListInfoBO)o2).getNm());
        }
    }


}

/*
 * $Log: ListInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */