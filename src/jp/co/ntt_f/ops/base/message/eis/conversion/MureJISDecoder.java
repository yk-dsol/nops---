package jp.co.ntt_f.ops.base.message.eis.conversion;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;

/**
 * <p>[概 要] エンコーディング名 ISO2022JP でバイト配列をデコードします。</p>
 * <p>[詳 細] シングルバイトが JIS0201、ダブルバイトが JIS0208 でエンコードされた
 *            バイト配列のデータをデコードします。このデコーダは実質的には MURE/IMRE
 *            から送信されるマルチバイト文字列のデコードでのみ使用されます。</p>
 * <p>[備 考] (以下を参照)</p>
 * <ol type="1">
 * <li>Java2SDK が提供しているコンバータを用いた場合、コンバータがデコードした
 *     結果をさらに MS932 にエンコードした場合に文字化けが起こるという現象が
 *     一部の文字で発生します。電文項目の値は最終的にWindows クライアントに
 *     表示されるため、前述の文字化けを回避しなければなりません。
 *     このため、独自にデコードを行い、文字化けが発生する文字コードについては
 *     Windows クライアントで表示できる UNICODE に置き換える措置を行います。</li>
 * <li>ダブルバイトの前後にはシフトコードが付与されます。
 *     シフトインコードは &quot;&lt;ESC&gt;$B&quot; (0x1B2442)、
 *     シフトアウトコードは &quot;&lt;ESC%gt;(J&quot; (0x1B284A) となります。</li>
 * </ol>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/01 CWK2-0014PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/06/01 重井 真 CWK2-0014PT2 バグ修正</p>
 */
public final class MureJISDecoder implements IByteArrayDecoder {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MureJISDecoder.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * シングルバイト部分のデコーダです。
     */
    private static final IByteArrayDecoder SINGLE_BYTE_DECODER = new JIS0201Decoder();

    /**
     * ダブルバイト部分のデコーダです。
     */
    private static final IByteArrayDecoder DOUBLE_BYTE_DECODER = new JIS0208Decoder();

    /**
     * シフトインコードです。
     */
    private static final byte[] SHIFT_IN = {(byte)0x1B, (byte)0x24, (byte)0x42};

    /**
     * シフトアウトコードです。
     */
    private static final byte[] SHIFT_OUT = {(byte)0x1B, (byte)0x28, (byte)0x4A};

    /**
     * シフトコードの長さです。
     */
    private static final int SHIFT_CODE_LENGTH = SHIFT_IN.length + SHIFT_OUT.length;

    /**
     * バッファのサイズです。
     */
    private static final int BUFFER_SIZE = 512;

    /**
     * ISO2022JP → UNICODE → MS932 の順序で文字コードを変換すると文字化けが
     * 発生する ISO2022JP の文字コードの集合です。
     */
    private static final IncompatibleChar[] INCOMPATIBLE_CHAR_TABLE = {
        new IncompatibleChar(new byte[] {(byte)0x21, (byte)0x3D}, '\u2015'),
        new IncompatibleChar(new byte[] {(byte)0x21, (byte)0x41}, '\uFF5E'),
        new IncompatibleChar(new byte[] {(byte)0x21, (byte)0x42}, '\u2225'),
        new IncompatibleChar(new byte[] {(byte)0x21, (byte)0x5D}, '\uFF0D')
    };

    //CWK2-0014PT2 追加開始
    /**
     * JIS0201 で空白を示す文字コードです。
     */
    private static final byte SPACE = 0x20;

    /**
     * JIS0201 でチルダを示す文字コードです。
     */
    private static final byte TILDE = 0x7E;

    /**
     * JIS0201 で句点を示す文字コードです。
     */
    private static final byte IDEOGRAPHIC_FULL_STOP = (byte)0xA1;

    /**
     * JIS0201 で半濁点を示す文字コードです。
     */
    private static final byte SEMI_VOICED_SOUND_MARK = (byte)0xDF;

    /**
     * UNICODE の置換文字です。
     */
    private static final char REPLACEMENT_CHAR = '\uFFFD';

    /**
     * エンコーディング名 JIS0201 に基づくデコードに失敗した場合の置換文字です。
     */
    private static final byte HALFWIDTH_REPLACEMENT_CHAR = 0x3F;

    /**
     * エンコーディング名 JIS0208 に基づくデコードに失敗した場合の置換文字です。
     */
    private static final char FULLWIDTH_REPLACEMENT_CHAR = '\uFF1F';
    //CWK2-0014PT2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MureJISDecoder() {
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
     * <p>[備 考] (以下を参照）</p>
     * <ol type="1">
     * <li>引数のバイト配列が null の場合は null を返します。</li>
     * <li>シフトコードの組み合わせが不正な場合であっても例外はスローされません。
     *     ただし、返される結果が文字化けを起こしていないことも保証されません。
     *     シフトコードの組み合わせが不正な場合、返される結果は不定となる点に
     *     注意して下さい。</li>
     * </ol>
     * @param bytes デコード対象のバイト配列
     * @param offset デコードの開始位置
     * @param length デコードするバイト数
     * @return デコード結果の文字列
     */
    public String decode(byte[] bytes, int offset, int length) {

        if (bytes == null) {
            return null;
        }

        byte[] target = new byte[length];
        System.arraycopy(bytes, offset, target, 0, length);

        if (length < SHIFT_CODE_LENGTH) {
            // バイト配列の長さがシフトコードの長さ未満なら
            // シングルバイトのみで構成されていると判断する
            //CWK2-0014PT2 修正行
            //return SINGLE_BYTE_DECODER.decode(target);
            return decodeSingleByte(target);
        } else if (length == SHIFT_CODE_LENGTH) {
            byte[] shiftCode = new byte[SHIFT_CODE_LENGTH];
            System.arraycopy(SHIFT_IN, 0, shiftCode, 0, SHIFT_IN.length);
            System.arraycopy(SHIFT_OUT, 0, shiftCode, SHIFT_IN.length, SHIFT_OUT.length);

            if (Arrays.equals(target, shiftCode)) {
                // バイト配列の内容がシフトコードなら空文字列を返す
                return "";
            } else {
                // シングルバイトのみで構成されていると判断する
                //CWK2-0014PT2 修正行
                //return SINGLE_BYTE_DECODER.decode(target);
                return decodeSingleByte(target);
            }
        }

        return decodeByteArray(target);

    }

    /**
     * <p>[概 要] バイト配列をデコードし、新しい文字列を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bytes デコード対象のバイト配列
     * @return デコード結果の文字列
     */
    private String decodeByteArray(byte[] bytes) {

        StringBuffer sb = new StringBuffer(BUFFER_SIZE);
        ByteArrayOutputStream out = new ByteArrayOutputStream(BUFFER_SIZE);
        byte[] shiftInCheckBytes = new byte[SHIFT_IN.length];
        byte[] shiftOutCheckBytes = new byte[SHIFT_OUT.length];
        byte[] doubleByteChar = new byte[2];
        int offset = 0;

        DECODE : for (;;) {
            SEARCH_SHIFT_IN : for (; offset < bytes.length; offset++) {
                if ((offset + SHIFT_IN.length) <= bytes.length) {
                    // シフトインが現れる可能性のあるオフセットでのみ
                    // シフトインのチェックを行う
                    System.arraycopy(
                        bytes, offset, shiftInCheckBytes, 0, SHIFT_IN.length);

                    if (Arrays.equals(shiftInCheckBytes, SHIFT_IN)) {
                        // シフトインが見つかればそこでシングルバイトの
                        // デコードを中断する
                        offset += SHIFT_IN.length;
                        break SEARCH_SHIFT_IN;
                    } else {
                        out.write(bytes[offset]);
                    }
                } else {
                    // もうシフトインは現れないので残りは全てシングルバイトとなる
                    out.write(bytes, offset, (bytes.length - offset));
                    offset = bytes.length;
                    break SEARCH_SHIFT_IN;
                }
            }

            // シフトインの出現位置までのバイト配列の内容は
            // 全てシングルバイトと判断できる
            if (out.size() > 0) {
                //CWK2-0014PT2 修正行
                //sb.append(SINGLE_BYTE_DECODER.decode(out.toByteArray()));
                sb.append(decodeSingleByte(out.toByteArray()));
                out.reset();
            }

            // シフトインを発見できなかった場合はここでデコードを終了する
            if (offset >= bytes.length) {
                break DECODE;
            }

            SEARCH_SHIFT_OUT : while (offset < bytes.length) {
                if ((offset + SHIFT_OUT.length) <= bytes.length) {
                    // シフトアウトが現れる可能性のあるオフセットでのみ
                    // シフトアウトのチェックを行う
                    System.arraycopy(
                        bytes, offset, shiftOutCheckBytes, 0, SHIFT_OUT.length);

                    if (Arrays.equals(shiftOutCheckBytes, SHIFT_OUT)) {
                        // シフトアウトが見つかればそこでダブルバイトの
                        // デコードを中断する
                        offset += SHIFT_OUT.length;
                        break SEARCH_SHIFT_OUT;
                    }
                }

                if ((offset + 1) < bytes.length) {
                    // JIS0208 → UNICODE → MS932 の順序で文字コードの変換を
                    // 行うと文字化けが発生する文字コードかどうかをチェックする
                    System.arraycopy(bytes, offset, doubleByteChar, 0, 2);
                    IncompatibleChar incompatibleChar = null;

                    CHECK_CHAR :
                    for (int k = 0; k < INCOMPATIBLE_CHAR_TABLE.length; k++) {
                        if (INCOMPATIBLE_CHAR_TABLE[k].matches(doubleByteChar)) {
                            incompatibleChar = INCOMPATIBLE_CHAR_TABLE[k];
                            break CHECK_CHAR;
                        }
                    }

                    if (incompatibleChar == null) {
                        out.write(bytes[offset]);
                        out.write(bytes[offset + 1]);
                    } else {
                        // これまでに保存しておいた内容は全てダブルバイトで
                        // あると判断できる
                        if (out.size() > 0) {
                            //CWK2-0014PT2 修正開始
                            //sb.append(
                            //    DOUBLE_BYTE_DECODER.decode(out.toByteArray()));
                            sb.append(decodeDoubleByte(out.toByteArray()));
                            //CWK2-0014PT2 修正終了
                            out.reset();
                        }

                        sb.append(incompatibleChar.getCompatibleChar());
                    }

                    offset += 2;
                } else {
                    // このパスを通過するのは、シフトアウトが出現せず、かつ
                    // 2 バイト文字の 1 バイト目の符号でバイト配列が終了して
                    // いる場合のみである。不正なバイト配列ではあるがあえて
                    // デコードを行い、文字化けを発生させるようにする
                    out.write(bytes[offset]);
                    offset++;
                }
            }

            // シフトアウトの出現位置までのバイト配列の内容は
            // 全てダブルバイトと判断できる
            if (out.size() > 0) {
                //CWK2-0014PT2 修正行
                //sb.append(DOUBLE_BYTE_DECODER.decode(out.toByteArray()));
                sb.append(decodeDoubleByte(out.toByteArray()));
                out.reset();
            }

            if (offset >= bytes.length) {
                break DECODE;
            }
        }

        return new String(sb);

    }

    /**
     * <p>[概 要] エンコーディング名 JIS0201 でバイトシーケンスをデコードします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] バイト配列から取り出したバイトシーケンスが以下の範囲にない場合、
     *            デコード結果は &quot;?&quot;(\u0031) となります。</p>
     * <ol type="1">
     * <li>0x20 ～ 0x7E</li>
     * <li>0xA1 ～ 0xDF</li>
     * </ol>
     * <p>[履 歴] CWK2-0014PT2 対応により追加。</p>
     * @param bytes デコード対象のバイト配列
     * @return デコード結果の文字列
     */
    private String decodeSingleByte(byte[] bytes) {
        return decodeSingleByte(bytes, 0, bytes.length);
    }

    /**
     * <p>[概 要] エンコーディング名 JIS0201 でバイトシーケンスをデコードします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] バイト配列から取り出したバイトシーケンスが以下の範囲にない場合、
     *            デコード結果は &quot;?&quot;(\u0031) となります。</p>
     * <ol type="1">
     * <li>0x20 ～ 0x7E</li>
     * <li>0xA1 ～ 0xDF</li>
     * </ol>
     * <p>[履 歴] CWK2-0014PT2 対応により追加。</p>
     * @param bytes デコード対象のバイト配列
     * @param offset デコードの開始位置
     * @param length デコードするバイト数
     * @return デコード結果の文字列
     */
    private String decodeSingleByte(byte[] bytes, int offset, int length) {

        for (int i = 0, j = offset; i < length; i++, j++) {
            if (((bytes[j] >= SPACE) && (bytes[j] <= TILDE))
                || ((bytes[j] >= IDEOGRAPHIC_FULL_STOP) && (bytes[j] <= SEMI_VOICED_SOUND_MARK))) {
                continue;
            } else {
                bytes[j] = HALFWIDTH_REPLACEMENT_CHAR;
            }
        }

        return SINGLE_BYTE_DECODER.decode(bytes, offset, length);

    }

    /**
     * <p>[概 要] エンコーディング名 JIS0208 でバイトシーケンスをデコードします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] バイト配列から取り出したバイトシーケンスをデコードできない場合、
     *            デコード結果は &quot;？&quot;(\uFF1F) となります。</p>
     * <p>[履 歴] CWK2-0014PT2 対応により追加。</p>
     * @param bytes デコード対象のバイト配列
     * @return デコード結果の文字列
     */
    private String decodeDoubleByte(byte[] bytes) {

        StringBuffer sb = new StringBuffer();
        int length = bytes.length;
        int decodeLength = length;

        // バイト配列の長さが偶数でない場合は最後の１バイトを
        // いったんデコード対象から外す
        if ((decodeLength % 2) > 0) {
            decodeLength--;
        }

        for (int i = 0; i < decodeLength; i += 2) {
            String s = DOUBLE_BYTE_DECODER.decode(bytes, i, 2);

            if ((s.length() == 1) && (s.charAt(0) != REPLACEMENT_CHAR)) {
                // デコードに成功した場合はデコード結果を挿入する
                sb.append(s);
            } else {
                // デコードに失敗した場合は代わりに置換文字を挿入する
                sb.append(FULLWIDTH_REPLACEMENT_CHAR);
            }
        }

        // バイト配列の長さが偶数でない場合は最後の１バイトを
        // シングルバイト文字として扱う
        if (length != decodeLength) {
            sb.append(decodeSingleByte(bytes, decodeLength, 1));
        }

        return new String(sb);

    }

    /**
     * <p>[概 要] 文字化けが発生する文字コードを格納するためのヘルパークラスです。</p>
     * <p>[詳 細] ISO2022JP → UNICODE → MS932 の順序で文字コードを変換すると
     *            文字化けが発生する ISO2022JP の文字コードと、文字化けを回避できる
     *            (MS932 にエンコード可能な) UNICODE の文字コードとのマッピングを
     *            定義するためのクラスです。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
     *            外部での同期は必要ありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 重井 真
     */
    private static class IncompatibleChar {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: MureJISDecoder.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

        /**
         * ISO2022JP の文字コードです。
         */
        private byte[] jisChar;

        /**
         * MS932 にエンコード可能な UNICODE の文字コードです。
         */
        private char compatibleChar;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] プライベートインナークラスのため、引数の妥当性に関する
         *            チェックは特に行いません。</p>
         * @param newJisChar ISO2022JP の文字コード
         * @param newCompatibleChar MS932 にエンコード可能な UNICODE の文字コード
         */
        public IncompatibleChar(byte[] newJisChar, char newCompatibleChar) {
            jisChar = newJisChar;
            compatibleChar = newCompatibleChar;
        }

        /**
         * <p>[概 要] 引数に指定されたの文字コードがこのオブジェクトで保持している
         *            ISO2022JP の文字コードと一致しているかチェックします。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] プライベートインナークラスのため、引数の妥当性に関する
         *            チェックは特に行いません。</p>
         * @param targetJisChar ISO2022JP の文字コード
         * @return 一致すれば true、一致しなければ false
         */
        public boolean matches(byte[] targetJisChar) {
            return Arrays.equals(targetJisChar, jisChar);
        }

        /**
         * <p>[概 要] MS932 にエンコード可能な UNICODE の文字コードを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return MS932 にエンコード可能な UNICODE の文字コード
         */
        public char getCompatibleChar() {
            return compatibleChar;
        }

    }

}

/*
 * $Log: MureJISDecoder.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
