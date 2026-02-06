package jp.co.ntt_f.ops.client.support.general.sort.sort;


/**
 * <p>[概 要] 並べ替え条件入力画面から遷移パラメータ情報を受けるためのインターフェースです。</p>
 * <p>[詳 細] 並べ替え条件入力画面から遷移パラメータ情報を受ける処理を提供します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public interface ISortCondInputCallBack {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ISortCondInputCallBack.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] 並べ替え条件入力画面から遷移パラメータ情報を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSortCondInputCP 並べ替え条件入力画面から受け取った遷移パラメータ情報
     */
    void sortCondInputCallBack(SortCondInputCP newSortCondInputCP);


    /**
     * <p>[概 要] 並べ替え条件入力画面へ譲渡する遷移パラメータ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並べ替え条件入力画面へ譲渡する遷移パラメータ情報
     */
    SortCondInputCP getSortCondInputCP();
}


/*
 * $Log: ISortCondInputCallBack.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */