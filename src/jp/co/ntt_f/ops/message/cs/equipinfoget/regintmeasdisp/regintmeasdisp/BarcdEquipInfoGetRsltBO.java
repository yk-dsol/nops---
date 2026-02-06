package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] バーコード設備情報取得結果の１件です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class BarcdEquipInfoGetRsltBO   implements
                IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BarcdEquipInfoGetRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 設置ビル情報です。
     */
    private InstBilInfoBO instBilInfoBO;

    /**
     * 表示装置情報です。
     */
    private DispEquipInfoBO dispEquipInfoBO;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BarcdEquipInfoGetRsltBO() {

    }


    /**
     * <p>[概 要] 設置ビル情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置ビル情報
     */
    public InstBilInfoBO getInstBilInfoBO() {

        return instBilInfoBO;

    }


    /**
     * <p>[概 要] 設置ビル情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInstBilInfoBO 設置ビル情報
     */
    public void setInstBilInfoBO(InstBilInfoBO newInstBilInfoBO) {

        instBilInfoBO = newInstBilInfoBO;

    }


    /**
     * <p>[概 要] 表示装置情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示装置情報
     */
    public DispEquipInfoBO getDispEquipInfoBO() {

        return dispEquipInfoBO;
    }


    /**
     * <p>[概 要] 表示装置情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDispEquipInfoBO 表示装置情報
     */
    public void setDispEquipInfoBO(DispEquipInfoBO newDispEquipInfoBO) {

        dispEquipInfoBO = newDispEquipInfoBO;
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

        sb.append("instBilInfoBO = {");
        sb.append(instBilInfoBO);
        sb.append("}");
        sb.append(", dispEquipInfoBO = {");
        sb.append(dispEquipInfoBO);
        sb.append("}");
        return sb.toString();

    }
}

/*
 * $Log: BarcdEquipInfoGetRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */