package jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch;

import java.util.List;

/**
 * <p>[概 要] ビル検索画面から遷移パラメータ情報を受けるためのインターフェースです。</p>
 * <p>[詳 細] ビル検索画面から遷移パラメータ情報を受ける処理を提供します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 */
public interface IBilSrchCallBack {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IBilSrchCallBack.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] ビル検索画面から遷移パラメータ情報を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param delivList ビル検索画面から受け取った遷移パラメータ情報
     */
    void bilSrchCallBack(List delivList);

}

/*
 * $Log: IBilSrchCallBack.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */