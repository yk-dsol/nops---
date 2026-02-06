package jp.co.ntt_f.ops.base.message.eis.conversion;

import java.io.UnsupportedEncodingException;

/**
 * <p>[概 要] 文字列のエンコードを行うヘルパークラスの骨格実装です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public abstract class AbstractStringEncoder implements IStringEncoder {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractStringEncoder.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractStringEncoder() {
    }

    /**
     * <p>[概 要] 文字列をエンコードし、新しいバイト配列を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 引数の文字列が null の場合は null を返します。</p>
     * @param value エンコード対象の文字列
     * @return エンコード結果のバイト配列
     */
    public byte[] encode(String value) {

        byte[] bytes = null;

        if (value != null) {
            String encoding = getEncodingName();

            if ((encoding == null) || (encoding.length() == 0)) {
                throw new IllegalStateException("Null encoding");
            }

            try {
                bytes = value.getBytes(encoding);
            } catch (UnsupportedEncodingException ueEx) {
                // 商用環境ではありえない例外なので RuntimeException に切り替える
                throw new IllegalStateException("Invalid encoding : " + encoding);
            }
        }

        return bytes;

    }

    /**
     * <p>[概 要] エンコーディング名を返します。</p>
     * <p>[詳 細] サブクラスはこのメソッドをオーバーライドして、サブクラスが
     *            サポートするエンコーディング名を返すよう実装して下さい。</p>
     * <p>[備 考] 誤ったエンコーディング名を返した場合、encode メソッドが
     *            IllegalStateException をスローするので注意して下さい。</p>
     * @return エンコーディング名
     */
    protected abstract String getEncodingName();

}

/*
 * $Log: AbstractStringEncoder.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
