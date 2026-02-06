package jp.co.ntt_f.ops.client.common.gui.menu;


/**
 * <p>[概 要] 外部システムを URL 起動処理の例外及び返却されたコードを
 *            通知する対象を表現するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public interface IExternalSystemUrlCallBack {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IExternalSystemUrlCallBack.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] 外部システムを URL 起動処理から返却されたコードの通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param code 外部システムを URL 起動処理から返却されたコード
     */
    void callBackExternalSystemUrlCode(int code);


    /**
     * <p>[概 要] 外部システムを URL 起動処理の例外の通知を受けます。</p>
     * <p>[詳 細] このときにログの出力は行っていません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 外部システムを URL 起動処理の例外
     */
    void callBackExternalSystemUrlException(Exception e);
}

/*
 * $Log: IExternalSystemUrlCallBack.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */