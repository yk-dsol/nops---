package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;



/**
 * <p>[概 要] 画面初期情報取得（メニュー起動）要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public final class ScrInitInfoGetMenuReqMsgBO extends
                AbstractRegIntMeasDispReqMsgBO implements IScrInitInfoGetBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ScrInitInfoGetMenuReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ScrInitInfoGetMenuReqMsgBO() {

    }


    /**
     * <p>[概 要] 画面初期情報取得応答電文を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面初期情報取得応答電文
     */
    public AbstractRegIntMeasDispReplyMsgBO getResponseMessage() {

        return new ScrInitInfoGetMenuReplyMsgBO(this);
    }
}

/*
 * $Log: ScrInitInfoGetMenuReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */