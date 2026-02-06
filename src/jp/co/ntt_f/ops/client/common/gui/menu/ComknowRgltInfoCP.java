package jp.co.ntt_f.ops.client.common.gui.menu;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 保守支援WebB・周知・規制情報受取パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class ComknowRgltInfoCP implements IComknowRgltInfoCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComknowRgltInfoCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 表示区分です。
     * ビル <code>SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_BILL</code> , または
     * 設備 <code>SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_EQUIP</code>
     * が設定されます。</p>
     */
    private int type;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId;

    /**
     * 外部システムを URL 起動処理の例外及びエラーを通知する対象です。
     */
    private IExternalSystemUrlCallBack externalSystemUrlCallBack;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ComknowRgltInfoCP() {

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
     * <p>[概 要] 県域支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    public int getEigyoCd() {

        return eigyoCd;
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
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {

        return sotiId;
    }


    /**
     * <p>[概 要] 表示区分を返します。</p>
     * <p>[詳 細] ビル <code>SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_BILL</code> , または
     *            設備 <code>SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_EQUIP</code>
     *            を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示区分
     */
    public int getType() {

        return type;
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
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {

        eigyoCd = newEigyoCd;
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
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {

        sotiId = newSotiId;
    }


    /**
     * <p>[概 要] 表示区分を設定します。</p>
     * <p>[詳 細] ビルの場合 <code>SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_BILL</code>
     *            設備の場合 <code>SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_EQUIP</code>
     *            を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newType 表示区分
     */
    public void setType(int newType) {

        type = newType;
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
        sb.append("type = ");
        sb.append(type);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", externalSystemUrlCallBack = ");
        sb.append(externalSystemUrlCallBack);
        return sb.toString();
    }

}

/*
 * $Log: ComknowRgltInfoCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */