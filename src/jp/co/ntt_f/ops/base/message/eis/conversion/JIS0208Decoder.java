package jp.co.ntt_f.ops.base.message.eis.conversion;

/**
 * <p>[概 要] エンコーディング名 JIS0208 でバイト配列をデコードします。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class JIS0208Decoder extends AbstractByteArrayDecoder {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: JIS0208Decoder.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public JIS0208Decoder() {
    }

    /**
     * <p>[概 要] エンコーディング名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンコーディング名
     */
    protected String getEncodingName() {
        return "JIS0208";
    }

}

/*
 * $Log: JIS0208Decoder.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
