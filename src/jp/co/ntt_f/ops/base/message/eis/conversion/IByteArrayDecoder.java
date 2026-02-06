package jp.co.ntt_f.ops.base.message.eis.conversion;

import java.io.Serializable;

/**
 * <p>[概 要] バイト配列のデコードを行うヘルパークラスのインターフェースです。</p>
 * <p>[詳 細] このインターフェースを実装するクラスは、バイト配列を特定の
 *            エンコーディング名でデコードし、新しい文字列を生成する機能を
 *            提供します。</p>
 * <p>[備 考] このインターフェースを実装するクラスは全てスレッドセーフで
 *            なければなりません。これは電文項目オブジェクトの生成過程で
 *            このインターフェースを実装するクラスの参照がオブジェクト間で
 *            共有されることがあるためです。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public interface IByteArrayDecoder extends Serializable {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IByteArrayDecoder.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] バイト配列をデコードし、新しい文字列を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドは decode(bytes, 0, bytes.length) を実行した場合と
     *            同じ結果を返します。</p>
     * @param bytes デコード対象のバイト配列
     * @return デコード結果の文字列
     */
    String decode(byte[] bytes);

    /**
     * <p>[概 要] バイト配列をデコードし、新しい文字列を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 引数のリストにエンコーディング名は定義しません。
     *            エンコーディング名の決定方法については、このインターフェースを
     *            実装するクラスによって定義されるものとします。</p>
     * @param bytes デコード対象のバイト配列
     * @param offset デコードの開始位置
     * @param length デコードするバイト数
     * @return デコード結果の文字列
     */
    String decode(byte[] bytes, int offset, int length);

}

/*
 * $Log: IByteArrayDecoder.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
