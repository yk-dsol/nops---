package jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp;

import java.io.Serializable;


/**
 * <p>[概 要] 運転状態情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class OpeStatInfo implements Serializable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 運転状態ＩＤです。
     */
    private String untnId;

    /**
     * 形式です。
     */
    private String type;

    /**
     * 運転状態情報２です。
     */
    private String ope2;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatInfo() {

    }


    /**
     * <p>[概 要] 運転状態ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態ＩＤ
     */
    public String getUntnId() {

        return untnId;
    }


    /**
     * <p>[概 要] 運転状態ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntnId 運転状態ＩＤ
     */
    public void setUntnId(String newUntnId) {

        untnId = newUntnId;
    }


    /**
     * <p>[概 要] 形式を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 形式
     */
    public String getType() {

        return type;
    }


    /**
     * <p>[概 要] 形式を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newType 形式
     */
    public void setType(String newType) {

        type = newType;
    }


    /**
     * <p>[概 要] 運転状態情報２を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報２
     */
    public String getOpe2() {

        return ope2;
    }


    /**
     * <p>[概 要] 運転状態情報２を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpe2 運転状態情報２
     */
    public void setOpe2(String newOpe2) {

        ope2 = newOpe2;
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

        sb.append("[untnId = ");
        sb.append(untnId);
        sb.append(", type = ");
        sb.append(type);
        sb.append(", ope2 = ");
        sb.append(ope2);
        sb.append("]");
        return sb.toString();

    }
}

/*
 * $Log: OpeStatInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */