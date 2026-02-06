package jp.co.ntt_f.ops.client.support.support.makeropen.allmakerlist;

import java.util.List;


/**
 * <p>[概 要] 全メーカ検索画面からの返却パラメータを受けとるためのインターフェースです。</p>
 * <p>[詳 細] 全メーカ検索画面からの返却パラメータを受ける処理を提供します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public interface IAllMakerListCallBack {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IAllMakerListCallBack.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] 全メーカ検索画面からの返却パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param list 全メーカ検索画面から受け取った遷移パラメータ情報
     */
    void allMakerListCallBack(List list);
}

/*
 * $Log: IAllMakerListCallBack.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */