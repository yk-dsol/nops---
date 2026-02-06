package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] システム番号情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class SystemNumInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemNumInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視設備ＩＤです。
     */
    private String divId;

    /**
     * システム番号です。
     */
    private String systemNo;

    /**
     * <p>[概 要] 監視設備ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視設備ＩＤ
     */
    public String getDivId() {

        return divId;
    }


    /**
     * <p>[概 要] 監視設備ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDivId 監視設備ＩＤ
     */
    public void setDivId(String newDivId) {

        divId = newDivId;
    }


    /**
     * <p>[概 要] システム番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム番号
     */
    public String getSystemNo() {

        return systemNo;
    }


    /**
     * <p>[概 要] システム番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSystemNo システム番号
     */
    public void setSystemNo(String newSystemNo) {

        systemNo = newSystemNo;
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

        sb.append("divId = ");
        sb.append(divId);
        sb.append(", systemNo = ");
        sb.append(systemNo);

        return sb.toString();
    }
}

/*
 * $Log: SystemNumInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */