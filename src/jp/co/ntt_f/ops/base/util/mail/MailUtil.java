package jp.co.ntt_f.ops.base.util.mail;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

import javax.activation.DataHandler;
import javax.mail.MessagingException;
import javax.mail.Part;
import javax.mail.internet.ContentDisposition;
import javax.mail.internet.ContentType;
import javax.mail.internet.MimeUtility;

import com.sun.mail.util.BASE64EncoderStream;

/**
 * <p>[概 要] JavaMailHelperのサポートクラスです。</p>
 * <p>[詳 細] ヘッダに対する加工機能を提供します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JavaMail1.3</p>
 * <p>[履 歴] 2006/07/07 CWK2-0300SI4 対応。</p>
 * <p>[履 歴] 2007/02/19 CW22-7021SI 追加。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 * @author 2006/07/07 武正 貴嗣 CWK2-0300SI4 文字コード変換ロジック追加
 * @author 2007/02/19 寺下 真理子 CW22-7021SI追加
 */
public final class MailUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MailUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 半角カナの全角への変換テーブルです。
     */
    protected static final byte[] SJIS_KANA;
    static {
        try {
            SJIS_KANA = "。「」、・ヲァィゥェォャュョッーアイウエオカキクケコサシスセソタチツテトナニヌネノハヒフヘホマミムメモヤユヨラリルレロワン゛゜".getBytes("Shift_JIS");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("CANT HAPPEN");
        }
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス生成の抑止。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private MailUtil() {
    }

    /**
     * <p>[概 要] 日本語添付ファイル名の文字化けに対応する。</p>
     * <p>[詳 細] ファイル名をRFC2231形式エンコードして、set Content-Disposition</p>
     * <p>[備 考] JavaMailは日本語添付ファイル名に未対応。</p>
     * @param part     MIME 本文部分
     * @param filename 添付ファイル名
     * @param charset  文字エンコーディング
     * @param lang     言語指定子
     * @throws MessagingException メッセージ例外
     */
    protected static void setFileName(Part part,
                                     String filename,
                                     String charset,
                                     String lang) throws MessagingException {
        // Set the Content-Disposition "filename" parameter
        ContentDisposition disposition;
        String[] strings = part.getHeader("Content-Disposition");
        if (strings == null || strings.length < 1) {
            disposition = new ContentDisposition(Part.ATTACHMENT);
        } else {
            disposition = new ContentDisposition(strings[0]);
            disposition.getParameterList().remove("filename");
        }
        part.setHeader("Content-Disposition", disposition.toString()
                                              + encodeParameter("filename",
                                                                filename,
                                                                charset, lang));
        ContentType cType;
        strings = part.getHeader("Content-Type");
        if (strings == null || strings.length < 1) {
            cType = new ContentType(part.getDataHandler().getContentType());
        } else {
            cType = new ContentType(strings[0]);
        }
        try {
            // I want to public the MimeUtility#doEncode()!!!
            String mimeString = MimeUtility.encodeWord(filename, charset, "B");
            // cut <CRLF>...
            StringBuffer sb = new StringBuffer();
            int i;
            while ((i = mimeString.indexOf('\r')) != -1) {
                sb.append(mimeString.substring(0, i));
                mimeString = mimeString.substring(i + 2);
            }
            sb.append(mimeString);
            cType.setParameter("name", new String(sb));
        } catch (UnsupportedEncodingException e) {
            throw new MessagingException("Encoding error", e);
        }
        part.setHeader("Content-Type", cType.toString());
    }

    /**
     * <p>[概 要] ヘッダのパラメタ部のエンコードを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param name パラメタ名
     * @param value エンコード対象のパラメタ値
     * @param encoding 文字エンコーディング
     * @param lang 言語指定子
     * @return エンコード済み文字列 ";\r\n name*0*=ISO-8859-2''・・・;\r\n name*1*=・・"
     */
    private static String encodeParameter(String name,
                                            String value,
                                            String encoding,
                                            String lang) {
        StringBuffer result = new StringBuffer();
        StringBuffer encodedPart = new StringBuffer();
        boolean needWriteCES = !isAllAscii(value);
        boolean cesWasWritten = false;
        boolean encoded;
        boolean needFolding = false;
        int sequenceNo = 0;
        int column;
        while (value.length() > 0) {
            // index of boundary of ascii/non ascii
            int lastIndex;
            boolean isAscii = value.charAt(0) < 0x80;
            for (lastIndex = 1; lastIndex < value.length(); lastIndex++) {
                if (value.charAt(lastIndex) < 0x80) {
                    if (!isAscii) {
                        break;
                    }
                } else {
                    if (isAscii) {
                        break;
                    }
                }
            }
            if (lastIndex != value.length()) {
                needFolding = true;
            }
            RETRY: while (true) {
                encodedPart.setLength(0);
                String target = value.substring(0, lastIndex);
                byte[] bytes;
                try {
                    if (isAscii) {
                        bytes = target.getBytes("us-ascii");
                    } else {
                        bytes = target.getBytes(encoding);
                    }
                } catch (UnsupportedEncodingException e) {
                    bytes = target.getBytes(); // use default encoding
                    encoding = MimeUtility.mimeCharset(MimeUtility
                            .getDefaultJavaCharset());
                }
                encoded = false;
                // It is not strict.
                column = name.length() + 7; // size of " " and "*nn*=" and ";"
                for (int i = 0; i < bytes.length; i++) {
                    if ((bytes[i] >= '0' && bytes[i] <= '9')
                        || (bytes[i] >= 'A' && bytes[i] <= 'Z')
                        || (bytes[i] >= 'a' && bytes[i] <= 'z')
                        || bytes[i] == '$' || bytes[i] == '.'
                        || bytes[i] == '!') {
                        encodedPart.append((char) bytes[i]);
                        column++;
                    } else {
                        encoded = true;
                        encodedPart.append('%');
                        String hex = Integer.toString(bytes[i] & 0xff, 16);
                        if (hex.length() == 1) {
                            encodedPart.append('0');
                        }
                        encodedPart.append(hex);
                        column += 3;
                    }
                    if (column > 76) {
                        needFolding = true;
                        lastIndex /= 2;
                        continue RETRY;
                    }
                }
                result.append(";\r\n ").append(name);
                if (needFolding) {
                    result.append('*').append(sequenceNo);
                    sequenceNo++;
                }
                if (!cesWasWritten && needWriteCES) {
                    result.append("*=");
                    cesWasWritten = true;
                    result.append(encoding).append('\'');
                    if (lang != null) {
                        result.append(lang);
                    }
                    result.append('\'');
                } else if (encoded) {
                    result.append("*=");
                } else {
                    result.append('=');
                }
                result.append(new String(encodedPart));
                value = value.substring(lastIndex);
                break;
            }
        }
        return new String(result);
    }

    /**
     * <p>[概 要] ascii文字チェック。</p>
     * <p>[詳 細] 指定文字列にascii文字列以外が含まれるかチェックします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param text チェックする文字列
     * @return ascii文字列以外が含まれるとfalse
     */
    private static boolean isAllAscii(String text) {
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) > 0x7f) { // non-ascii
                return false;
            }
        }
        return true;
    }

    /**
     * <p>[概 要] 日本語を含むヘッダ用テキストを生成します。</p>
     * <p>[詳 細] 変換結果は ASCII なので、これをそのまま setSubject や InternetAddress
     *            のパラメタとして使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param s 生成もと文字列
     * @return 日本語を含むヘッダ用テキスト
     */
    protected static String encodeWordJIS(String s) {
        try {
            return "=?ISO-2022-JP?B?"
                + new String(
                    BASE64EncoderStream.encode(
                        sjisToJis(
                            correctToCP932(s)
                                .getBytes("Windows-31J")
                        )
                    )
                ) + "?=";
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("CANT HAPPEN");
        }
    }

    /**
     * <p>[概 要] Shift_JIS エンコーディングスキームに基づくバイト列を
     *            ISO-2022-JP エンコーディングスキームに変換します。
     *           「半角カナ」は対応する全角文字に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sjisBytes Shift_JIS エンコーディングスキームに基づくバイト列
     * @return ISO-2022-JP エンコーディングスキームに基づくバイト列
     */
    protected static byte[] sjisToJis(byte[] sjisBytes) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        boolean nonAscii = false;
        int len = sjisBytes.length;
        for (int i = 0; i < len; i++) {
            if (sjisBytes[i] >= 0) {
                if (nonAscii) {
                    nonAscii = false;
                    out.write(0x1b);
                    out.write('(');
                    out.write('B');
                }
                out.write(sjisBytes[i]);
            } else {
                if (!nonAscii) {
                    nonAscii = true;
                    out.write(0x1b);
                    out.write('$');
                    out.write('B');
                }
                int b = sjisBytes[i] & 0xff;
                if (b >= 0xa1 && b <= 0xdf) {
                    // 半角カナは全角に変換
                    int kanaIndex = (b - 0xA1) * 2;
                    sjisToJis(out, SJIS_KANA[kanaIndex], SJIS_KANA[kanaIndex + 1]);
                } else {
                    i++;
                    if (i == len) { break; }
                    sjisToJis(out, sjisBytes[i - 1], sjisBytes[i]);
                }
            }
        }
        if (nonAscii) {
            out.write(0x1b);
            out.write('(');
            out.write('B');
        }
        return out.toByteArray();
    }

    /**
     * <p>[概 要] １文字の２バイト Shift_JIS コードを JIS コードに変換して書き出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param out    書き出し先
     * @param bh     1バイト目
     * @param bl     ２バイト目
     */
    private static void sjisToJis(
                ByteArrayOutputStream out, byte bh, byte bl) {
        int h = (bh << 1) & 0xFF;
        int l = bl & 0xFF;
        if (l < 0x9F) {
            if (h < 0x3F) {
                h += 0x1F;
            } else {
                h -= 0x61;
            }
            if (l > 0x7E) {
                l -= 0x20;
            } else {
                l -= 0x1F;
            }
        } else {
            if (h < 0x3F) {
                h += 0x20;
            } else {
                h -= 0x60;
            }
            l -= 0x7E;
        }
        out.write(h);
        out.write(l);
    }

    /**
     * <p>[概 要] Unicode 文字列の補正を行います。</p>
     * <p>[詳 細] "MS932" コンバータでエンコードしようとした際に
     *            正常に変換できない部分を補正します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param s     変換対象文字列
     * @return 変換後文字列
     */
    protected static String correctToCP932(String s) {
        StringBuffer buf = new StringBuffer();
        char c;
        for (int i = 0; i < s.length(); i++) {
            c  = s.charAt(i);
            switch (c) {
            case 0x301c:        // WAVE DASH ->
                c = 0xff5e;  // FULLWIDTH TILDE
                break;
            case 0x2016:        // DOUBLE VERTICAL LINE ->
                c = 0x2225;  // PARALLEL TO
                break;
            case 0x2212:        // MINUS SIGN ->
                c = 0xff0d;  // FULLWIDTH HYPHEN-MINUS
                break;
            default:
                break;
            }
            buf.append(c);
        }
        return new String(buf);
    }

    /**
     * <p>[概 要] Unicode 文字列の補正を行います。</p>
     * <p>[詳 細] "Shift_JIS" コンバータでエンコードしようとした際に
     *            正常に変換できない部分を補正します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/07/07 CWK2-0300SI4 による追加。</p>
     * @param s     変換対象文字列
     * @return 変換後文字列
     */
    public static String toJIS(String s) {
        StringBuffer sb = new StringBuffer();
        char c;
        for (int i = 0; i < s.length(); i++) {
            c = s.charAt(i);
            switch (c) {
            case 0xff3c: // FULLWIDTH REVERSE SOLIDUS ->
                c = 0x005c; // REVERSE SOLIDUS
                break;
            case 0xff5e: // FULLWIDTH TILDE ->
                c = 0x301c; // WAVE DASH
                break;
            case 0x2225: // PARALLEL TO ->
                c = 0x2016; // DOUBLE VERTICAL LINE
                break;
            case 0xff0d: // FULLWIDTH HYPHEN-MINUS ->
                c = 0x2212; // MINUS SIGN
                break;
            case 0xffe0: // FULLWIDTH CENT SIGN ->
                c = 0x00a2; // CENT SIGN
                break;
            case 0xffe1: // FULLWIDTH POUND SIGN ->
                c = 0x00a3; // POUND SIGN
                break;
            case 0xffe2: // FULLWIDTH NOT SIGN ->
                c = 0x00ac; // NOT SIGN
                break;
            }
            sb.append(c);
        }
        return new String(sb);
    }

    /**
     * <p>[概 要] テキストをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param part     MIME 本文部分
     * @param contentType Content-Type
     * @param message  メッセージ本文
     * @throws MessagingException メッセージ例外
     */
    protected static void setTextContent(Part part, String contentType, String message) throws MessagingException {
        part.setDataHandler(new DataHandler(new JISDataSource(message)));
        part.setHeader("Content-Transfer-Encoding", "7bit");
        part.setHeader("Content-Type", contentType);
    }

    /**
     * <p>[概 要] 日本語を含む本文用テキストを生成します。</p>
     * <p>[詳 細] 変換結果は ASCII なので、これをそのまま 本文
     *            のパラメタとして使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW22-7021SI 対応により追加。</p>
     * @param s 生成もと文字列
     * @return 日本語を含む本文用テキスト
     */
    protected static String encodeWordJISText(String s) {
        try {
            return new String(
                        sjisToJis(
                            correctToCP932(s)
                                .getBytes("Windows-31J")
                        )
                    );
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("CANT HAPPEN");
        }
    }
}

/*
 * $Log: MailUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
