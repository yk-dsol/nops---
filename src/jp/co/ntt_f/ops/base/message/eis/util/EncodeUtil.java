package jp.co.ntt_f.ops.base.message.eis.util;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import jp.co.ntt_f.ops.base.message.eis.conversion.IStringEncoder;
import jp.co.ntt_f.ops.base.message.eis.conversion.JIS0201Encoder;

/**
 * <p>[概 要] エンコードのためのユーティリティメソッドコレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class EncodeUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EncodeUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * int 値を格納するバイト配列のサイズです。
     */
    private static final int INT_SIZE = 4;

    /**
     * short 値を格納するバイト配列のサイズです。
     */
    private static final int SHORT_SIZE = 2;

    /**
     * long 値を格納するバイト配列のサイズです。
     */
    private static final int LONG_SIZE = 8;

    /**
     * unsigned int 値を格納するバイト配列のサイズです。
     */
    private static final int UNSIGNED_INT_SIZE = 4;

    /**
     * unsigned int 値の上限です。
     */
    private static final long UNSIGNED_INT_LIMIT = 4294967295L;

    /**
     * BCD 文字列のパターンです。
     */
    private static final Pattern VALUE_PATTERN = Pattern.compile("\\d+");

    /**
     * BCD 文字列のエンコーダです。
     */
    private static final IStringEncoder ENCODER = new JIS0201Encoder();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private EncodeUtil() {
    }

    /**
     * <p>[概 要] int 値をバイト配列に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返されるバイト配列の長さは常に 4 となります。</p>
     * @param value int 値
     * @return 変換したバイト配列
     */
    public static byte[] intToByteArray(int value) {

        byte[] bytes = new byte[INT_SIZE];

        for (int i = 0; i < INT_SIZE; i++) {
            int shift = 8 * (INT_SIZE - i - 1);
            bytes[i] = (byte)((value >> shift) & 0xFF);
        }

        return bytes;

    }

    /**
     * <p>[概 要] short 値をバイト配列に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返されるバイト配列の長さは常に 2 となります。</p>
     * @param value short 値
     * @return 変換したバイト配列
     */
    public static byte[] shortToByteArray(short value) {

        byte[] bytes = new byte[SHORT_SIZE];

        for (int i = 0; i < SHORT_SIZE; i++) {
            int shift = 8 * (SHORT_SIZE - i - 1);
            bytes[i] = (byte)((value >> shift) & 0xFF);
        }

        return bytes;

    }

    /**
     * <p>[概 要] long 値をバイト配列に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返されるバイト配列の長さは常に 8 となります。</p>
     * @param value long 値
     * @return 変換したバイト配列
     */
    public static byte[] longToByteArray(long value) {

        byte[] bytes = new byte[LONG_SIZE];

        for (int i = 0; i < LONG_SIZE; i++) {
            int shift = 8 * (LONG_SIZE - i - 1);
            bytes[i] = (byte)((value >> shift) & 0xFF);
        }

        return bytes;

    }

    /**
     * <p>[概 要] long 値を 4 オクテット で表現される unsigned int に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返されるバイト配列の長さは常に 4 となります。</p>
     * @param value long 値
     * @return 変換したバイト配列
     * @throws IllegalArgumentException value が負の値、または 0xFFFFFFFF を超える場合
     */
    public static byte[] longToUnsignedInt(long value) {

        if ((value < 0) || (value > UNSIGNED_INT_LIMIT)) {
            throw new IllegalArgumentException(
                "Invalid value : " + String.valueOf(value));
        }

        byte[] bytes = new byte[UNSIGNED_INT_SIZE];

        for (int i = 0; i < UNSIGNED_INT_SIZE; i++) {
            int shift = 8 * (UNSIGNED_INT_SIZE - i - 1);
            bytes[i] = (byte)((value >> shift) & 0xFF);
        }

        return bytes;

    }

    /**
     * <p>[概 要] 文字列を BCD 表現のバイト配列に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] value が null、または空文字列の場合は null を返します。</p>
     * @param value 文字列
     * @return 変換したバイト配列
     * @throws IllegalArgumentException value に '0' ～ '9' 以外の文字が
     *         含まれている場合
     */
    public static byte[] stringToBCD(String value) {

        if ((value == null) || (value.length() == 0)) {
            return null;
        }

        Matcher matcher = VALUE_PATTERN.matcher(value);

        if (!matcher.matches()) {
            throw new IllegalArgumentException(
                "Contains non-numeric character : " + value);
        }

        int figures = value.length() / 2;

        if (value.length() % 2 != 0) {
            figures++;
        }

        byte[] bcdBytes = new byte[figures];
        byte[] encodedBytes = ENCODER.encode(value);

        Arrays.fill(bcdBytes, (byte)0x00);

        int bcdOffset = bcdBytes.length;
        int readCount = 1;
        int bytesOffset = encodedBytes.length - 1;

        for (; bytesOffset >= 0; readCount++, bytesOffset--) {
            byte b = (byte)(encodedBytes[bytesOffset] ^ (byte)0x30);

            if ((readCount % 2) == 0) {
                b = (byte)(b << 4);
            } else {
                bcdOffset--;
            }

            bcdBytes[bcdOffset] |= b;
        }

        return bcdBytes;

    }

}

/*
 * $Log: EncodeUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
