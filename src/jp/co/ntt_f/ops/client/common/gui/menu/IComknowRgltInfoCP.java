package jp.co.ntt_f.ops.client.common.gui.menu;


/**
 * <p>[概 要] 保守支援WebB・周知・規制情報受取パラメータを表現するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public interface IComknowRgltInfoCP {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IComknowRgltInfoCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    String getBillId();


    /**
     * <p>[概 要] 県域支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    int getEigyoCd();


    /**
     * <p>[概 要] 外部システムを URL 起動処理の例外及びエラーを通知する対象を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 外部システムを URL 起動処理の例外及びエラーを通知する対象
     */
    IExternalSystemUrlCallBack getExternalSystemUrlCallBack();


    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    String getSotiId();


    /**
     * <p>[概 要] 表示区分を返します。</p>
     * <p>[詳 細] ビル <code>SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_BILL</code> , または
     *            設備 <code>SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_EQUIP</code>
     *            を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示区分
     */
    int getType();

}

/*
 * $Log: IComknowRgltInfoCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */