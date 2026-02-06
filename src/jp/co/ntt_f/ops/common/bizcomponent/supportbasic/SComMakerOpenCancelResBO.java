package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] メーカ公開テーブル削除時のリクエストBOです。</p>
 * <p>[詳 細] 検索条件を保持します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class SComMakerOpenCancelResBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComMakerOpenCancelResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理件数です。
     */
    private int resultCount;

    /**
     * コンストラクタ。
     */
    public SComMakerOpenCancelResBO() {
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 電文共通項目のみコピーします。
     *            また、発生時刻を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピーの基になるメッセージ
     */
    public SComMakerOpenCancelResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 処理件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    public int getResult() {
        return resultCount;
    }

    /**
     * <p>[概 要] 処理件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultCount 処理件数
     */
    public void setResult(int newResultCount) {
        this.resultCount = newResultCount;
    }
}

/*
 * $Log: SComMakerOpenCancelResBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
