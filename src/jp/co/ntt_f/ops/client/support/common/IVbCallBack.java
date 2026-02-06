package jp.co.ntt_f.ops.client.support.common;


/**
 * <p>[概 要] VBアプリケーションをからの戻り値を受け取ります。</p>
 * <p>[詳 細] VBを非同期で実行した際する際にはこのクラスを画面に実装してください。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public interface IVbCallBack {

    /**
     * 履歴情報格納変数です。
     */
    public static final String rcsid = "$Id: IVbCallBack.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] 故障カード発行アプリケーションからの戻り値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param returnCd 故障カード発行からの戻り値
     */
    public void vbCallBack(String[] returnCd);
}

/*
 * $Log: IVbCallBack.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
