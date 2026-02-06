package jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp;


/**
 * <p>[概 要] 前・次診断情報取得要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/19 v2_2-22 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/19 野崎 啓史 初版
 */
public final class BeforeAfterCheckInfoGetReqMsgBO extends
                AbstractCheckInfoDispRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BeforeAfterCheckInfoGetReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    public BeforeAfterCheckInfoGetReqMsgBO() {

    }

    /**
     * <p>[概 要] 診断情報取得応答電文のインスタンスを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報取得応答電文
     */
    public AbstractCheckInfoDispResponseMsgBO getResponseMessage() {

        return new CheckInfoGetRsltMsgBO(this);
    }
}

/*
 * $Log: BeforeAfterCheckInfoGetReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */