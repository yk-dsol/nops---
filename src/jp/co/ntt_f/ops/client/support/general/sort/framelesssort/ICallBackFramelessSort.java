package jp.co.ntt_f.ops.client.support.general.sort.framelesssort;


/**
 * <p>[概 要] 並べ替え条件入力画面から遷移パラメータ情報を受けるためのインターフェースです。</p>
 * <p>[詳 細] 並べ替え条件入力画面から遷移パラメータ情報を受ける処理を提供します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/12/26 v2_2-2 新規
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/12/26　大久保彰  初版
 */
public interface ICallBackFramelessSort {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ICallBackFramelessSort.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] 並べ替え条件入力画面から遷移パラメータ情報を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newframelessSortCP 並べ替え条件入力画面から受け取った遷移パラメータ情報
     * @param flag ボタン情報 OK=True キャンセル=False
     */
    void callBackFramelessSort(FramelessSortCP newframelessSortCP, boolean flag);

}
/*
 * $Log: ICallBackFramelessSort.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 * Revision 1.1  2007/01/29 04:37:30  y-nakajima
 * CD Complete （パッケージ名修正、共通部品Class名修正）
 *
 * Revision 1.1  2007/01/19 13:11:46  y-nakajima
 * CD Complete ソート画面修正
 *
 * Revision 1.1  2007/01/16 11:21:25  k-hou
 * CD Complete
 *
 */