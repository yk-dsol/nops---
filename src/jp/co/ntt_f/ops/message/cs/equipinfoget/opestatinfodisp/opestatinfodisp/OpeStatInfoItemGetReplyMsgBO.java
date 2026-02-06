package jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;


/**
 * <p>[概 要] 運転状態情報項目取得応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class OpeStatInfoItemGetReplyMsgBO extends AbstractOpeStatInfoDispResponseMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoItemGetReplyMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビル・設備情報検索結果です。
     */
    private BilEquipInfoSrchRsltBO bilEquipInfoSrchRsltBO;

    /**
     * 運転状態情報項目検索結果です。
     */
    private OpeStatInfoItemSrchRsltBO opeStatInfoItemSrchRsltBO;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequestMessage 運転状態情報項目取得要求電文
     */
    public OpeStatInfoItemGetReplyMsgBO(AbstractCsMessage newRequestMessage) {

        super(newRequestMessage);
    }


    /**
     * <p>[概 要] ビル・設備情報検索応答を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル・設備情報検索応答
     */
    public BilEquipInfoSrchRsltBO getBilEquipInfoSrchRsltBO() {

        return bilEquipInfoSrchRsltBO;
    }


    /**
     * <p>[概 要] ビル・設備情報検索応答を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilEquipInfoSrchRsltBO ビル・設備情報検索応答
     */
    public void setBilEquipInfoSrchRsltBO(BilEquipInfoSrchRsltBO newBilEquipInfoSrchRsltBO) {

        bilEquipInfoSrchRsltBO = newBilEquipInfoSrchRsltBO;
    }


    /**
     * <p>[概 要] 運転状態情報項目検索応答を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報項目検索応答
     */
    public OpeStatInfoItemSrchRsltBO getOpeStatInfoItemSrchRsltBO() {

        return opeStatInfoItemSrchRsltBO;
    }


    /**
     * <p>[概 要] 運転状態情報項目検索応答を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatInfoItemSrchRsltBO 運転状態情報項目検索応答
     */
    public void setOpeStatInfoItemSrchRsltBO(OpeStatInfoItemSrchRsltBO newOpeStatInfoItemSrchRsltBO) {

        opeStatInfoItemSrchRsltBO = newOpeStatInfoItemSrchRsltBO;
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
        sb.append(super.toString());

        sb.append(", bilEquipInfoSrchRsltBO = {");
        sb.append(bilEquipInfoSrchRsltBO);
        sb.append("}");

        sb.append(", opeStatInfoItemSrchRsltBO = {");
        sb.append(opeStatInfoItemSrchRsltBO);
        sb.append("}");

        return sb.toString();
    }

}

/*
 * $Log: OpeStatInfoItemGetReplyMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */