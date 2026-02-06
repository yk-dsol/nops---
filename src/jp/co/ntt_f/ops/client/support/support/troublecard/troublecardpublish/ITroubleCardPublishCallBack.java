package jp.co.ntt_f.ops.client.support.support.troublecard.troublecardpublish;



/**
 * <p>[概 要] FDC発行画面からの返却パラメータを受けとるためのインターフェースです。</p>
 * <p>[詳 細] FDC発行画面からの返却パラメータを受ける処理を提供します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 森嶋 寿敏
 */
public interface ITroubleCardPublishCallBack {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ITroubleCardPublishCallBack.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] FDC発行画面からの返却パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param callBackCp FDC発行画面から受け取った遷移パラメータ情報
     */
    void troubleCardPublishCallBack(TroubleCardPublishCP callBackCp);
}

/*
 * $Log: ITroubleCardPublishCallBack.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */