package jp.co.ntt_f.ops.base.message.eis.conversion;

import java.io.Serializable;

/**
 * <p>[概 要] 文字列のエンコードを行うヘルパークラスのインターフェースです。</p>
 * <p>[詳 細] このインターフェースを実装するクラスは、文字列を特定の
 *            エンコーディング名でエンコードし、新しいバイト配列を生成する
 *            機能を提供します。</p>
 * <p>[備 考] このインターフェースを実装するクラスは全てスレッドセーフで
 *            なければなりません。これは電文項目オブジェクトの生成過程で
 *            このインターフェースを実装するクラスの参照がオブジェクト間で
 *            共有されることがあるためです。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public interface IStringEncoder extends Serializable {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IStringEncoder.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] 文字列をエンコードし、新しいバイト配列を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 引数のリストにエンコーディング名は定義しません。
     *            エンコーディング名の決定方法については、このインターフェースを
     *            実装するクラスによって定義されるものとします。</p>
     * @param value エンコード対象の文字列
     * @return エンコード結果のバイト配列
     */
    byte[] encode(String value);

}

/*
 * $Log: IStringEncoder.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
