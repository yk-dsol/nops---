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
public class SupportBasicTroubleRelatedCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportBasicTroubleRelatedCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能名です。
     */
    private static final String FUNCTION_NAME = "故障カード関連付け戻り情報格納パラメータ";

    /**
     * FDC(情報数)です。
     */
    private int fdcInfoNum;
    /**
     *    (FDC番号)です。
     */
    private String[] cardNo;
    /**
     *    (SOPHIA故障カードID)です。
     */
    private String[] sophiaCardNo;
    /**
     * <p>[概 要] FDC(情報数)</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value FDC(情報数)
     */
    public void setFdcInfoNum(int value) {
        fdcInfoNum = value;
    }

    /**
     * <p>[概 要]    (FDC番号)</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value    (FDC番号)
     */
    public void setCardNo(String[] value) {
        cardNo = value;
    }
    /**
     * <p>[概 要]    (SOPHIA故障カードID)</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value    (SOPHIA故障カードID)
     */
    public void setSophiaCardNo(String[] value) {
        sophiaCardNo = value;
    }

    /**
     * <p>[概 要]FDC(情報数)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  FDC(情報数)
     */
    public int getFdcInfoNum() {
        return fdcInfoNum;
    }

    /**
     * <p>[概 要]   (FDC番号)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return     (FDC番号)
     */
    public String[] getCardNo() {
        return cardNo;
    }
    /**
     * <p>[概 要]   (SOPHIA故障カードID)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return     (SOPHIA故障カードID)
     */
    public String[] getSophiaCardNo() {
        return sophiaCardNo;
    }


}

/*
 * $Log: SupportBasicTroubleRelatedCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
