package jp.co.ntt_f.ops.client.monitoring.monitoring.base;

/**
 * <p>[概 要] フィルタ画面の親画面であることを宣言するためのインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public interface IFilterParentFrame {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IFilterParentFrame.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] フィルタボタンを活性化または非活性化にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void doEnabledFilterButton();

}

/*
 * $Log: IFilterParentFrame.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */