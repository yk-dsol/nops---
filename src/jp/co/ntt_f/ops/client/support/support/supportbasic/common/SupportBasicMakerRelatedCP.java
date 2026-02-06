package jp.co.ntt_f.ops.client.support.support.supportbasic.common;

/**
 * <p>[概 要] 故障カード一覧の画面間パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瀬尾 高史
 */
public class SupportBasicMakerRelatedCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportBasicMakerRelatedCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能名です。
     */
    private static final String FUNCTION_NAME = "メーカ公開関連付け戻り情報格納パラメータ";
    /**
     * メーカ公開(情報数)です。
     */
    private long makerNum;
    /**
     *      (メーカ名CD)です。
     */
    private int[] makerCd;
    /**
     *      (メーカ名称)です。
     */
    private String[] makerNm;
        /**
     * <p>[概 要] メーカ公開(情報数)</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value メーカ公開(情報数)
     */
    public void setMakerNum(long value) {
        makerNum = value;
    }

    /**
     * <p>[概 要]      (メーカ名CD)</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value      (メーカ名CD)
     */
    public void setMakerCd(int[] value) {
        makerCd = value;
    }
    /**
     * <p>[概 要]      (メーカ名称)</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value      (メーカ名称)
     */
    public void setMakerNm(String[] value) {
        makerNm = value;
    }
        /**
     * <p>[概 要]メーカ公開(情報数)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  メーカ公開(情報数)
     */
    public long getMakerNum() {
        return makerNum;
    }

    /**
     * <p>[概 要]     (メーカ名CD)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return       (メーカ名CD)
     */
    public int[] getMakerCd() {
        return makerCd;
    }
    /**
     * <p>[概 要]     (メーカ名称)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return       (メーカ名称)
     */
    public String[] getMakerNm() {
        return makerNm;
    }
}

/*
 * $Log: SupportBasicMakerRelatedCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
