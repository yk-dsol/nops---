package jp.co.ntt_f.ops.message.cs.support.makeropen.allmakerlist;

import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;

/**
 * <p>[概 要] 全メーカ検索用リクエストBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class AllMakerListReqBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AllMakerListReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "BF5101";

    /**
     * メーカＣＤ
     */
    private Integer makerCd;

    /**
     * メーカ名です。
     */
    private String makerNm;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AllMakerListReqBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] メーカＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカＣＤ
     */
    public Integer getMakerCd() {
        return makerCd;
    }

    /**
     * <p>[概 要] メーカＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMakerCd メーカＣＤ
     */
    public void setMakerCd(Integer newMakerCd) {
        makerCd = newMakerCd;
    }

    /**
     * <p>[概 要] メーカ名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ名
     */
    public String getMakerNm() {
        return makerNm;
    }

    /**
     * <p>[概 要] メーカ名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMakerNm メーカ名
     */
    public void setMakerNm(String newMakerNm) {
        makerNm = newMakerNm;
    }
}

/*
 * $Log: AllMakerListReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
