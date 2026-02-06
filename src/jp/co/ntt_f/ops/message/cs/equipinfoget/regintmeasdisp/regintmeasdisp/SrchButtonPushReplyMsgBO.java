package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

/**
 * <p>[概 要] 検索ボタン押下処理応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class SrchButtonPushReplyMsgBO extends RegIntMeasRedispReplyMsgBO
    implements ISystemNumRsltBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SrchButtonPushReplyMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * システム番号情報です。
     */
    private SystemNumInfoBO[] systemNumInfoBO;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequestMessage 検索ボタン押下処理要求電文
     */
    SrchButtonPushReplyMsgBO(SrchButtonPushReqMsgBO newRequestMessage) {

        super(newRequestMessage);

    }

    /**
     * <p>[概 要] システム番号情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム番号情報
     */
    public final SystemNumInfoBO[] getSystemNumInfoBO() {

        return systemNumInfoBO;
    }

    /**
     * <p>[概 要] システム番号情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSystemNumInfoBO システム番号情報
     */
    public final void setSystemNumInfoBO(SystemNumInfoBO[] newSystemNumInfoBO) {

        systemNumInfoBO = newSystemNumInfoBO;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(arrayToString("systemNumInfoBO", systemNumInfoBO));
        return sb.toString();
    }

    /**
     * <p>[概 要] フィールド値の配列で length が 0 のフィールド値のインスタンスに null を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setNull() {

        super.setNull();
        if (systemNumInfoBO != null && systemNumInfoBO.length == 0) {
            systemNumInfoBO = null;
        }
    }
}

/*
 * $Log: SrchButtonPushReplyMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */