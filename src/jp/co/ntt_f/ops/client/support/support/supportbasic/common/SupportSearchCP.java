package jp.co.ntt_f.ops.client.support.support.supportbasic.common;

import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoSearchBO;

/**
 * <p>[概 要] 対応情報一覧共通引継ぎパラメータです。</p>
 * <p>[詳 細] 対応情報一覧、対応検索一覧、監視エリア外情報一覧、対応検索条件設定共通。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 */
public class SupportSearchCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportSearchCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 画面IDです。
     */
    private String gamenId;

    /**
     * 検索条件BOです。
     */
    private SupportInfoSearchBO searchBO = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportSearchCP() {
        super();
    }

    /**
     * <p>[概 要] 画面IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面ID
     */
    public String getGamenId() {
        return gamenId;
    }

    /**
     * <p>[概 要] 画面IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGamenId 画面ID
     */
    public void setGamenId(String newGamenId) {
        gamenId = newGamenId;
    }

    /**
     * <p>[概 要] 検索条件BOを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索条件BO
     */
    public SupportInfoSearchBO getSearchBO() {
        return searchBO;
    }

    /**
     * <p>[概 要] 検索条件BOを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSearchBO 検索条件BO
     */
    public void setSearchBO(SupportInfoSearchBO newSearchBO) {
        searchBO = newSearchBO;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", gamenId = ");
        sb.append(gamenId);
        sb.append(", searchBO = ");
        sb.append(searchBO);

        return sb.toString();

    }

}

/*
 * $Log: SupportSearchCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

