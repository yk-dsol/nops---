package jp.co.ntt_f.ops.client.support.support.supportbasic.relatedfile;

/**
 * <p>[概 要] 関連ファイル画面から結果パラメータを受けるためのインターフェースです。</p>
 * <p>[詳 細] 関連ファイ画面から結果パラメータを受ける処理を提供します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 */
public interface IRelatedFileCallBack {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IRelatedFileCallBack.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] 子画面から遷移パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param relatedFile 子画面から受け取った遷移パラメータ
     */
    void relatedFileCallBack(RelatedFileCP relatedFile);

}

/*
 * $Log: IRelatedFileCallBack.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */