package jp.co.ntt_f.ops.client.support.common;

/**
 * <p>[概 要] 非同期起動のダイアログからのコールバックを受け付けるためのインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/08/03 CWK2-0084MA 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/08/03 藤本 勇人 初版
 */
public interface IDialogCallBack {

    /**
     * 履歴情報格納変数です。
     */
    public static final String rcsid = "$Id: IDialogCallBack.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] ダイアログからのコールバックメッセージを受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     * @param dialogInfo ダイアログ情報 
     */
    public void receiveDialogAnswer(int answer, Object dialogInfo);

}

/*
 * $Log: IDialogCallBack.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
