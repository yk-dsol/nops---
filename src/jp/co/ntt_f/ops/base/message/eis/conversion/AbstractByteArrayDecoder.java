package jp.co.ntt_f.ops.base.message.eis.conversion;

import java.io.UnsupportedEncodingException;

/**
 * <p>[概 要] バイト配列のデコードを行うヘルパークラスの骨格実装です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public abstract class AbstractByteArrayDecoder implements IByteArrayDecoder {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractByteArrayDecoder.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractByteArrayDecoder() {
    }

    /**
     * <p>[概 要] バイト配列をデコードし、新しい文字列を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] decode(bytes, 0, bytes.length) を実行した結果と同じ結果を返します。</p>
     * @param bytes デコード対象のバイト配列
     * @return デコード結果の文字列
     */
    public String decode(byte[] bytes) {
        return (bytes == null) ? null : decode(bytes, 0, bytes.length);
    }

    /**
     * <p>[概 要] バイト配列をデコードし、新しい文字列を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 引数のバイト配列が null の場合は null を返します。</p>
     * @param bytes デコード対象のバイト配列
     * @param offset デコードの開始位置
     * @param length デコードするバイト数
     * @return デコード結果の文字列
     */
    public String decode(byte[] bytes, int offset, int length) {

        String value = null;

        if (bytes != null) {
            String encoding = getEncodingName();

            if ((encoding == null) || (encoding.length() == 0)) {
                throw new IllegalStateException("Null encoding");
            }

            try {
                value = new String(bytes, offset, length, encoding);
            } catch (UnsupportedEncodingException ueEx) {
                // 商用環境ではありえない例外なので RuntimeException に切り替える
                throw new IllegalStateException("Invalid encoding : " + encoding);
            }
        }

        return value;

    }

    /**
     * <p>[概 要] エンコーディング名を返します。</p>
     * <p>[詳 細] サブクラスはこのメソッドをオーバーライドして、サブクラスが
     *            サポートするエンコーディング名を返すよう実装して下さい。</p>
     * <p>[備 考] 誤ったエンコーディング名を返した場合、decode メソッドが
     *            IllegalStateException をスローするので注意して下さい。</p>
     * @return エンコーディング名
     */
    protected abstract String getEncodingName();

}

/*
 * $Log: AbstractByteArrayDecoder.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
