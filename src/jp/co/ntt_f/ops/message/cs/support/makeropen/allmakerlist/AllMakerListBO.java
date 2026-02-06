package jp.co.ntt_f.ops.message.cs.support.makeropen.allmakerlist;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 全メーカ検索用レスポンスBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class AllMakerListBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AllMakerListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 取得件数です。
     */
    private int resultCount;

    /**
     * 検索結果レコード保持リストです。
     */
    private ArrayList result = new ArrayList();

    /**
     * メーカCDを取得するキーです。
     */
    public static final String MAKER_CD_KEY = "MAKER_CD";

    /**
     * メーカ名を取得するキーです。
     */
    public static final String MAKER_NM_KEY = "MAKER_NM";

    /**
     * メーカ名ひらがなを取得するキーです。
     */
    public static final String MAKER_KANA_KEY = "KANA";

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピーの基になるメッセージ
     */
    public AllMakerListBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 検索結果
     */
    public void setResult(ArrayList newResult) {
        // 検索結果を保存
        result = newResult;

        // 取得件数を更新
        resultCount = result.size();
    }

    /**
     * <p>[概 要] 検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果
     */
    public ArrayList getResult() {
        return result;
    }

    /**
     * <p>[概 要] resultCountを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return resultCount
     */
    public int getResultCount() {
        return resultCount;
    }

}

/*
 * $Log: AllMakerListBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
