package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

/**
 * <p>[概 要] 定間隔計測終了応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class RegIntMeasManageEndReplyMsgBO extends AbstractRegIntMeasDispReplyMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasManageEndReplyMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequestMessage　画面終了要求電文
     */
    RegIntMeasManageEndReplyMsgBO(RegIntMeasManageEndReqMsgBO newRequestMessage) {

        super(newRequestMessage);
    }

    /**
     * <p>[概 要] フィールド値の配列で length が 0 のフィールド値のインスタンスに null を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setNull() {

    }
}

/*
 * $Log: RegIntMeasManageEndReplyMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */