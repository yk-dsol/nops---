package jp.co.ntt_f.ops.client.support.support.supportbasic.common;

import java.util.List;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 停電・記事一括設定画面への引渡しパラメータです。</p>
 * <p>[詳 細] SupportInfoSearchResultBO型のリストをセットして下さい。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長谷川 太郎
 */
public class BlackoutNewsPackageDelivCP {

    /**
     * 選択されたBOリスト
     */
    private List selectList;

    /**
     * 実行するシナリオのメッセージIDです。
     */
    private String messageId = null;

    /**
     * コンボボックス情報取得の為のシナリオ分岐の変数です。
     */
    private int desisionTypeComboGet = NullValueConstants.INT_NULL;

    /**
     * 対応情報更新の為のシナリオ分岐の変数です。
     */
    private int desisionTypeUpdate = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] 選択された対応情報検索結果リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択された対応情報検索結果リスト
     */
    public List getSelectList() {
        return selectList;
    }

    /**
     * <p>[概 要] 選択された対応情報検索結果リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectList 選択された対応情報検索結果リスト
     */
    public void setSelectList(List newSelectList) {
        selectList = newSelectList;
    }

    /**
     * <p>[概 要] メッセージIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージID
     */
    public String getMessageId() {
        return messageId;
    }

    /**
     * <p>[概 要] メッセージIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessageId メッセージID
     */
    public void setMessageId(String newMessageId) {
        messageId = newMessageId;
    }

    /**
     * <p>[概 要] シナリオ分岐を取得します。</p>
     * <p>[詳 細] コンボボックス情報取得の為のシナリオ分岐を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return シナリオ分岐
     */
    public int getDesisionTypeComboGet() {
        return desisionTypeComboGet;
    }

    /**
     * <p>[概 要] シナリオ分岐を設定します。</p>
     * <p>[詳 細] コンボボックス情報取得の為のシナリオ分岐を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDesisionTypeComboGet シナリオ分岐
     */
    public void setDesisionTypeComboGet(int newDesisionTypeComboGet) {
        desisionTypeComboGet = newDesisionTypeComboGet;
    }

    /**
     * <p>[概 要] シナリオ分岐を取得します。</p>
     * <p>[詳 細] 対応情報更新の為のシナリオ分岐を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return シナリオ分岐
     */
    public int getDesisionTypeUpdate() {
        return desisionTypeUpdate;
    }

    /**
     * <p>[概 要] シナリオ分岐を取得します。</p>
     * <p>[詳 細] 対応情報更新の為のシナリオ分岐を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDesisionTypeUpdate シナリオ分岐
     */
    public void setDesisionTypeUpdate(int newDesisionTypeUpdate) {
        desisionTypeUpdate = newDesisionTypeUpdate;
    }
}

/*
 * $Log: BlackoutNewsPackageDelivCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */