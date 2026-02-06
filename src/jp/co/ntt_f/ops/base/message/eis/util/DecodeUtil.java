package jp.co.ntt_f.ops.base.message.eis.util;

/**
 * <p>[概 要] デコードのためのユーティリティメソッドコレクションです。</p>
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
public final class DecodeUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DecodeUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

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
     * unsinged int 値を格納するバイト配列のサイズです。
     */
    private static final int UNSIGNED_INT_SIZE = 4;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private DecodeUtil() {
    }

    /**
     * <p>[概 要] バイト配列の内容を int 値に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bytes バイト配列
     * @return 変換結果となる int 値
     * @throws IllegalArgumentException bytes が null、または bytes.length が 4 でない場合
     */
    public static int byteArrayToInt(byte[] bytes) {

        if (bytes == null) {
            throw new IllegalArgumentException("Null bytes");
        }

        if (bytes.length != INT_SIZE) {
            throw new IllegalArgumentException(
                "Invalid bytes.length : " + String.valueOf(bytes.length));
        }

        int value = 0;

        for (int i = 0; i < INT_SIZE; i++) {
            int bits = bytes[i] & 0xFF;
            value = value << 8;
            value |= bits;
        }

        return value;

    }

    /**
     * <p>[概 要] バイト配列の内容を short 値に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bytes バイト配列
     * @return 変換結果となる short 値
     * @throws IllegalArgumentException bytes が null、または bytes.length が 2 でない場合
     */
    public static short byteArrayToShort(byte[] bytes) {

        if (bytes == null) {
            throw new IllegalArgumentException("Null bytes");
        }

        if (bytes.length != SHORT_SIZE) {
            throw new IllegalArgumentException(
                "Invalid bytes.length : " + String.valueOf(bytes.length));
        }

        short value = 0;

        for (int i = 0; i < SHORT_SIZE; i++) {
            int bits = bytes[i] & 0xFF;
            value = (short)(value << 8);
            value |= bits;
        }

        return value;

    }

    /**
     * <p>[概 要] バイト配列の内容を long 値に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bytes バイト配列
     * @return 変換結果となる long 値
     * @throws IllegalArgumentException bytes が null、または bytes.length が 8 でない場合
     */
    public static long byteArrayToLong(byte[] bytes) {

        if (bytes == null) {
            throw new IllegalArgumentException("Null bytes");
        }

        if (bytes.length != LONG_SIZE) {
            throw new IllegalArgumentException(
                "Invalid bytes.length : " + String.valueOf(bytes.length));
        }

        long value = 0;

        for (int i = 0; i < LONG_SIZE; i++) {
            int bits = bytes[i] & 0xFF;
            value = value << 8;
            value |= bits;
        }

        return value;

    }

    /**
     * <p>[概 要] 4 オクテットで表現される unsigned int を long 値に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bytes バイト配列
     * @return 変換結果となる long 値
     * @throws IllegalArgumentException bytes が null、または bytes.length が 4 でない場合
     */
    public static long unsignedIntToLong(byte[] bytes) {

        if (bytes == null) {
            throw new IllegalArgumentException("Null bytes");
        }

        if (bytes.length != UNSIGNED_INT_SIZE) {
            throw new IllegalArgumentException(
                "Invalid bytes.length : " + String.valueOf(bytes.length));
        }

        long value = 0;

        for (int i = 0; i < UNSIGNED_INT_SIZE; i++) {
            int bits = bytes[i] & 0xFF;
            value <<= 8;
            value |= bits;
        }

        return value;

    }

    /**
     * <p>[概 要] バイト配列の BCD 表現を文字列に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bytes バイト配列
     * @return 変換結果となる文字列
     * @throws IllegalArgumentException bytes が null、または BCD 表現でない値が
     *         bytes に含まれている場合
     */
    public static String bcdToString(byte[] bytes) {

        if (bytes == null) {
            throw new IllegalArgumentException("Null bytes");
        }

        char[] chars = new char[bytes.length * 2];

        int bcdOffset = bytes.length - 1;
        int charOffset = chars.length - 1;

        for (; bcdOffset >= 0; bcdOffset--, charOffset--) {
            int left = (bytes[bcdOffset] & 0xf0) >> 4;
            int right = bytes[bcdOffset] & 0x0f;

            if ((left > 9) || (right > 9)) {
                throw new IllegalArgumentException("Contains non-BCD expression");
            }

            chars[charOffset--] = (char)(right | 0x30);
            chars[charOffset] = (char)(left | 0x30);
        }

        return new String(chars);

    }

    /**
     * <p>[概 要] バイト配列の内容を 16 進数文字列によるダンプに変換します。</p>
     * <p>[詳 細] バイト配列の内容から以下のフォーマットに基づくダンプを生成します。</p>
     * <ol type="1">
     * <li>先頭 4 桁にオフセットの 16 進数表記を出力します。4 桁のため、0x0000 ～
     *     0xFFFF の範囲でループすることになります。</li>
     * <li>次に 16 バイト分のバイト配列の内容について 16 進数表記を出力します。</li>
     * <li>最後に 16 バイト分のバイト配列の内容について ASCII 文字による表記を
     *     出力します。</li>
     * </ol>
     * <p>具体的なダンプのイメージは以下のようになります。</p>
     * 0000: 00 00 00 00 00 00 00 00   00 00 00 00 00 00 00 00 00  ................<br>
     * 0010: 00 00 00 00 00 00 00 00   00 00 00 00 00 00 00 00 00  ................
     * <p>[備 考] sun.misc.HexDumpEncoder はダンプの最終行のみ ASCII 文字による
     *            表記が出力されないため、独自に実装しています。</p>
     * @param bytes バイト配列
     * @return ダンプデータ
     * @throws IllegalArgumentException bytes が null の場合
     */
    public static String byteArrayToHexDump(byte[] bytes) {

        if (bytes == null) {
            throw new IllegalArgumentException("Null bytes");
        }

        int totalLength = bytes.length;
        int bytesPerLine = 16;

        int lineCount = totalLength / bytesPerLine;
        int remainder = totalLength % bytesPerLine;

        if (remainder > 0) {
            lineCount++;
        }

        String lineSeparator = System.getProperty("line.separator");

        int lineLength = 73 + lineSeparator.length();
        int capacity = lineLength * lineCount;

        // バッファ容量はダンプ 1 行あたりの出力文字数×出力行数で算出できるので
        // 必要な容量をあらかじめ確保するようにする。
        StringBuffer sb = new StringBuffer(capacity);

        // ダンプの最終行が 1 行あたりのバイト数に満たない場合のバイト数
        remainder = bytesPerLine - remainder;

        // ダンプの先頭に出力するオフセットの桁数
        int offsetDigits = 4;
        char[] linePrefix = new char[offsetDigits];

        // ダンプ 1 行あたりのバイト数ごとにエンコードを行う
        for (int i = 0; i < totalLength; i += bytesPerLine) {
            if (i > 0) {
                sb.append(lineSeparator);
            }

            // ダンプの先頭に出力するオフセットの 16 進数表記を編集する
            for (int j = 0; j < offsetDigits; j++) {
                int shiftBits = (offsetDigits - 1 - j) * 4;
                linePrefix[j] = Character.forDigit((i >> shiftBits) & 0x0F, 16);
            }

            sb.append(new String(linePrefix).toUpperCase());
            sb.append(": ");

            // ダンプ 1 行分のエンコードを行う
            for (int k = 0; k < bytesPerLine; k++) {
                // 途中でバイト配列の上限に到達した場合は処理を打ち切る
                if (totalLength < (i + k + 1)) {
                    if (remainder > 0) {
                        // キャラクタ表示部の開始位置が他の行とずれないように
                        // 端数の分だけ空白埋めを行う
                        for (int l = 0; l < remainder; l++) {
                            sb.append("   ");
                        }
                        if (remainder > 8) {
                            sb.append("  ");
                        }
                    }

                    break;
                }

                // 左 4 ビットの 16 進数表記を編集する
                char c = (char)((bytes[i + k] >> 4) & 0x0F);

                if (c > 9) {
                    c = (char)((c - 10) + 'A');
                } else {
                    c = (char)(c + '0');
                }

                sb.append(c);

                // 右 4 ビットの 16 進数表記を編集する
                c = (char)(bytes[i + k] & 0x0F);

                if (c > 9) {
                    c = (char)((c - 10) + 'A');
                } else {
                    c = (char)(c + '0');
                }

                sb.append(c);

                // 文字間に空白を挿入して間隔を設ける
                // ただし、8 文字目と 9 文字目の間のみ間隔を広くする
                if (k == 7) {
                    sb.append("   ");
                } else {
                    sb.append(" ");
                }
            }

            sb.append(" ");

            // キャラクタ表示部を編集する
            for (int m = 0; m < bytesPerLine; m++) {
                // 途中でバイト配列の上限に到達した場合は処理を打ち切る
                if (totalLength < (i + m + 1)) {
                    break;
                }

                char c = (char)bytes[i + m];

                // 表示するキャラクタは ASCII 文字のみとする
                if ((c < ' ') || (c > 'z')) {
                    sb.append(".");
                } else {
                    sb.append(c);
                }
            }
        }

        return new String(sb);

    }

}

/*
 * $Log: DecodeUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
