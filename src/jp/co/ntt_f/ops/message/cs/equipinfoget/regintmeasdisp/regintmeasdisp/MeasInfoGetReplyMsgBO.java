package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

/**
 * <p>[概 要] 計測情報取得結果電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/20 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/20 原口 雅則 初版
 */
public class MeasInfoGetReplyMsgBO extends AbstractRegIntMeasDispReplyMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasInfoGetReplyMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 取得結果です。
     */
    private boolean result = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequestMessage 計測情報取得要求電文
     */
    MeasInfoGetReplyMsgBO(MeasInfoGetReqMsgBO newRequestMessage) {

        super(newRequestMessage);
    }

    /**
     * <p>[概 要] 取得結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 取得結果
     */
    public boolean isResult() {
        return result;
    }

    /**
     * <p>[概 要] 取得結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 取得結果
     */
    public void setResult(boolean newResult) {
        result = newResult;
    }

    /**
     * <p>[概 要] フィールド値の配列で length が 0 のフィールド値のインスタンスに null を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setNull() {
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

        sb.append(", result = ");
        sb.append(result);

        return sb.toString();
    }
}

/*
 * $Log: MeasInfoGetReplyMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
