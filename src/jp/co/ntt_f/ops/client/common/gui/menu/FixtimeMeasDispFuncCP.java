package jp.co.ntt_f.ops.client.common.gui.menu;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 保守支援WebA・定時計測表示機能受取パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class FixtimeMeasDispFuncCP implements IFixtimeMeasDispFuncCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasDispFuncCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * 東西OPC識別CDです。
     */
    private String opcsbtCd;

    /**
     * 外部システムを URL 起動処理の例外及びエラーを通知する対象です。
     */
    private IExternalSystemUrlCallBack externalSystemUrlCallBack;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasDispFuncCP() {

    }


    /**
     * <p>[概 要] 外部システムを URL 起動処理の例外及びエラーを通知する対象を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 外部システムを URL 起動処理の例外及びエラーを通知する対象
     */
    public IExternalSystemUrlCallBack getExternalSystemUrlCallBack() {

        return externalSystemUrlCallBack;
    }


    /**
     * <p>[概 要] 外部システムを URL 起動処理の例外及びエラーを通知する対象を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newExternalSystemUrlCallBack 外部システムを URL 起動処理の例外及びエラーを通知する対象
     */
    public void setExternalSystemUrlCallBack(
                    IExternalSystemUrlCallBack newExternalSystemUrlCallBack) {

        externalSystemUrlCallBack = newExternalSystemUrlCallBack;
    }


    /**
     * <p>[概 要] 東西OPC識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public String getOpcsbtCd() {

        return opcsbtCd;
    }


    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcsbtCd 東西OPC識別CD
     */
    public void setOpcsbtCd(String newOpcsbtCd) {

        opcsbtCd = newOpcsbtCd;
    }


    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcsbtCd 東西OPC識別CD
     */
    public void setOpcsbtCd(int newOpcsbtCd) {

        if (newOpcsbtCd == NullValueConstants.INT_NULL) {
            opcsbtCd = null;
        } else {
            opcsbtCd = String.valueOf(newOpcsbtCd);
        }
    }


    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {

        return billId;
    }


    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {

        billId = newBillId;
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
        sb.append("opcsbtCd = ");
        sb.append(opcsbtCd);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", externalSystemUrlCallBack = ");
        sb.append(externalSystemUrlCallBack);
        return sb.toString();
    }

}

/*
 * $Log: FixtimeMeasDispFuncCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */