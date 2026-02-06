package jp.co.ntt_f.ops.client.support.support.makeropen.makeropensetuplist;

import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportBasicMakerRelatedCP;


/**
 * <p>[概 要] メーカ公開設定一覧画面からの返却パラメータを受けとるためのインターフェースです。</p>
 * <p>[詳 細] メーカ公開設定一覧画面からの返却パラメータを受ける処理を提供します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public interface IMakerOpenSetupListCallBack {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IMakerOpenSetupListCallBack.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] メーカ公開設定一覧画面からの返却パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param callBackCp メーカ公開設定一覧画面から受け取った遷移パラメータ情報
     */
    void makerOpenSetupListCallBack(SupportBasicMakerRelatedCP callBackCp);

}

/*
 * $Log: IMakerOpenSetupListCallBack.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */