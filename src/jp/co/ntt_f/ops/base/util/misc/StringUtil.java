package jp.co.ntt_f.ops.base.util.misc;

import java.io.UnsupportedEncodingException;
import java.util.StringTokenizer;
import java.text.DecimalFormat;


/**
 * <p>[概 要] 文字列ユーティリティクラスです。</p>
 * <p>[詳 細] 文字列操作に関するユーティリティメソッドを提供します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中山 俊彦
 * @author 2008/02/01 平山　剛士 v3_2-35 変更
 */
public final class StringUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StringUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ORACLE の SQL 文の LIKE 述部で使用するエスケープ文字です。
     */
    private static final String ORACLE_ESCAPE_CHAR = "\\";

    /**
     * エンコーディング名です。
     */
    private static final String ENCODING = "MS932";

    /**
     * 半角→全角のコードの差です。
     */
    private static final int CHAR_OFFSET = 65248;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス化を禁止します。</p>
     */
    private StringUtil() {}

    /**
     * <p>[概 要] String オブジェクトの null を空文字列に変換します。</p>
     * <p>[詳 細] String オブジェクトの内容が null の場合は空文字列を返します。</p>
     * <p>[備 考] null でない場合は String オブジェクトへの参照を返します。</p>
     * @param value 変換対象となる String オブジェクト
     * @return 上記メソッド説明を参照
     */
    public static String toEmptyString(String value) {
        return (value == null) ? "" : value;
    }

    /**
     * <p>[概 要] String オブジェクトの空文字列を null に変換します。</p>
     * <p>[詳 細] String オブジェクトの内容が null の場合は空文字列を返します。</p>
     * <p>[備 考] null でない場合は String オブジェクトへの参照を返します。</p>
     * @param value 変換対象となる String オブジェクト
     * @return 上記メソッド説明を参照
     */
    public static String toNull(String value) {
        return ((value != null) && (value.length() == 0)) ? null : value;
    }

    /**
     * <p>[概 要] 文字列の前の空白を削除した結果を返します。</p>
     * <p>[詳 細] 半角、全角を問わず文字列の前の空白を全て削除し、その結果を新しい文字列として返します。</p>
     * <p>[備 考] 以下の場合は文字列への参照がそのまま返ります。</p>
     * <p><UL>
     * <LI>文字列が null または空文字列の場合</LI>
     * <LI>文字列の前に空白が見つからない場合</LI>
     * </UL></p>
     * @param value 対象文字列
     * @return 上記メソッド説明を参照
     */
    public static String ltrim(String value) {
        if ((value == null) || (value.length() == 0)) {
            return value;
        }

        if (!value.startsWith(" ") && !value.startsWith("　")) {
            return value;
        }

        int offset = 0;

        for (; offset < value.length(); offset++) {
            String charValue = value.substring(offset, offset + 1);

            if (!charValue.equals(" ") && !charValue.equals("　")) {
                break;
            }
        }

        return value.substring(offset);
    }

    /**
     * <p>[概 要] 文字列の後ろ空白を削除した結果を返します。</p>
     * <p>[詳 細] 半角、全角を問わず文字列の後ろ空白を全て削除し、その結果を新しい文字列として返します。</p>
     * <p>[備 考] 以下の場合は文字列への参照がそのまま返ります。</p>
     * <p><UL>
     * <LI>文字列が null または空文字列の場合</LI>
     * <LI>文字列の前に空白が見つからない場合</LI>
     * </UL></p>
     * @param value 対象文字列
     * @return 上記メソッド説明を参照
     */
    public static String rtrim(String value) {
        if ((value == null) || (value.length() == 0)) {
            return value;
        }

        if (!value.endsWith(" ") && !value.endsWith("　")) {
            return value;
        }

        int offset = value.length() - 1;

        for (; offset >= 0; offset--) {
            String charValue = value.substring(offset, offset + 1);

            if (!charValue.equals(" ") && !charValue.equals("　")) {
                break;
            }
        }

        return value.substring(0, offset + 1);
    }

    /**
     * <p>[概 要] 文字列内にある全ての oldString を newString に置換した結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 以下の場合は文字列への参照がそのまま返ります。</p>
     * <p><UL>
     * <LI>文字列が null または空文字列の場合</LI>
     * <LI>oldString が null または空文字列の場合</LI>
     * <LI>newString が null の場合</LI>
     * <LI>oldString と newString が同じ内容の場合</LI>
     * <LI>oldString が 文字列内に見つからない場合</LI>
     * </UL>
     * </P>
     * <P>
     * 上記以外の場合は置換した結果を新しい文字列として返します。<BR>
     * </P>
     * <B>例:</B><PRE>
     *     replace("abcabcabc", "bc", "yz") → "ayzayzayz"
     *     replace("abcabcabc", "bc", "")   → "aaa"
     *
     *     replace(null, "bc", "yz")        → null
     *     replace("", "bc", "yz")          → ""
     *     replace("abcabcabc", null, "yz") → "abcabcabc"
     *     replace("abcabcabc", "", "yz")   → "abcabcabc"
     *     replace("abcabcabc", "bc", null) → "abcabcabc"
     *     replace("abcabcabc", "bc", "bc") → "abcabcabc"
     *     replace("abcabcabc", "yz", "bc") → "abcabcabc"</PRE>
     * @param value 対象文字列
     * @param oldString 以前の文字列
     * @param newString 新しい文字列
     * @return 上記メソッド説明を参照
     */
    public static String replace(
        String value,
        String oldString,
        String newString
    ) {
        if ((value == null) || (value.length() == 0)) {
            return value;
        }

        if ((oldString == null) || (oldString.length() == 0)) {
            return value;
        }

        if (newString == null) {
            return value;
        }

        if (oldString.equals(newString)) {
            return value;
        }

        if (value.indexOf(oldString) == -1) {
            return value;
        }

        int baseOffset = 0;
        int offset = 0;
        int oldLength = oldString.length();
        StringBuffer sb = new StringBuffer();

        while ((offset = value.indexOf(oldString, baseOffset)) != -1) {
            // 検索開始位置 ～ oldString の直前までの文字列を追加
            sb.append(value.substring(baseOffset, offset));
            // oldString を newString に置換する
            sb.append(newString);
            // oldString の長さ分、検索開始位置をずらす
            baseOffset = offset + oldLength;
        }

        // 残りの文字列を追加
        sb.append(value.substring(baseOffset));

        return new String(sb);
    }

    /**
     * <p>[概 要] 文字列から不要な文字を取り除きます。</p>
     * <p>[詳 細] String オブジェクトの内容が null の場合は空文字列を返します。</p>
     * <p>[備 考] null でない場合は String オブジェクトへの参照を返します。</p>
     * @param targetStr 対象となる文字列
     * @param needlessChar 不要な文字
     * @return 上記メソッド説明を参照
     */
    public static String removeChar(String targetStr, char needlessChar) {
        StringTokenizer st = new StringTokenizer(targetStr, "" + needlessChar);
        StringBuffer sbuf = new StringBuffer();
        while (st.hasMoreTokens()) {
            String token = st.nextToken();
            sbuf.append(token);
        }

        return sbuf.toString();
    }

    /**
     * <p>[概 要] 文字列長を超えない範囲で、対象文字列の右側に埋め文字列を埋めて返します。(SJIS換算)</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] (例) ("99","123","6")→"991231"</p>
     * @param targetString 対象文字列
     * @param paddingString 埋め文字列 
     * @param len 文字列長（byte） 
     * @return String 変換後の文字列 
     */
    public static String rightPadding(String targetString, String paddingString, long len) {

        boolean appendflg        = true;                    // ループ用フラグ
        long targetLen            = 0;                    // 対象文字列のバイト数
        long padLen                = 0;                    // 埋めるバイト数
        long padStringLen        = 0;                    // 埋める文字のバイト数
        String padString        = null;                    // 埋める文字
        StringBuffer converted    = new StringBuffer();    // 変換後文字列を格納

        // 入力チェック
        if ( targetString == null) {
            return targetString;
        }
        if ( paddingString == null || paddingString.length() == 0) {
            return targetString;
        }

        try {
            appendflg = true;

            // 変換後文字列に対象文字列を追加
            converted.append(targetString);

            // 対象文字列のバイト数を取得
            targetLen = targetString.getBytes("MS932").length;

            // 埋めるバイト数を取得
            padLen = len - targetLen;

            // 埋めるバイト数が0以下の場合、埋める処理なし
            if(padLen <= 0 ){
                appendflg = false;
            }

            // 埋め処理
            while(appendflg){
                // 埋め文字列から埋め文字を取得
                for (int i=0;i<paddingString.length();i++){
                    padString = paddingString.substring(i,i+1);
                    padStringLen = padString.getBytes(ENCODING).length;
                    
                    // 埋めるバイト数を超えた場合終了
                    if(padLen < padStringLen){
                        appendflg = false;
                        break;
                    }

                    // 対象文字列に埋め文字を追加
                    converted.append(padString);

                    // 埋めるバイト数から埋めたバイト数分を引く
                    padLen = padLen - padStringLen;
                }
            }

            // 変換後文字列を返す
            return converted.toString();

        } catch (UnsupportedEncodingException e) {
            // 開発時にしかありえないので対処しない
            return null;
        }
    }

    /**
     * <p>[概 要] 文字列長を超えない範囲で、対象文字列の左側に埋め文字列を埋めて返します。(SJIS換算)</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] (例) ("99","123","6")→"123199"</p>
     * @param targetString 対象文字列
     * @param paddingString 埋め文字列 
     * @param len 文字列長（byte） 
     * @return String 変換後の文字列 
     */
    public static String leftPadding(String targetString, String paddingString, long len) {

        boolean appendflg        = true;                // ループ用フラグ
        long targetLen            = 0;                    // 対象文字列のバイト数
        long padLen            = 0;                    // 埋めるバイト数
        long padStringLen        = 0;                    // 埋める文字のバイト数
        String padString        = null;                // 埋める文字
        StringBuffer converted    = new StringBuffer();    // 変換後文字列を格納

        // 入力チェック
        if ( targetString == null) {
            return targetString;
        }
        if ( paddingString == null || paddingString.length() == 0) {
            return targetString;
        }

        try {
            appendflg = true;

            // 対象文字列のバイト数を取得
            targetLen = targetString.getBytes(ENCODING).length;

            // 埋めるバイト数を取得
            padLen = len - targetLen;

            // 埋めるバイト数が0以下の場合、埋める処理なし
            if(padLen <= 0 ){
                appendflg = false;
            }

            // 埋め処理
            while(appendflg){
                // 埋め文字列から埋め文字を取得
                for (int i=0;i<paddingString.length();i++){
                    padString = paddingString.substring(i,i+1);
                    padStringLen = padString.getBytes(ENCODING).length;
                    
                    // 埋めるバイト数を超えた場合終了
                    if(padLen < padStringLen){
                        appendflg = false;
                        break;
                    }

                    // 対象文字列に埋め文字を追加
                    converted.append(padString);

                    // 埋めるバイト数から埋めたバイト数分を引く
                    padLen = padLen - padStringLen;
                }
            }

            // 変換後文字列に対象文字列を追加
            converted.append(targetString);

            // 変換後文字列を返す
            return converted.toString();
        } catch (UnsupportedEncodingException e) {
            // 開発時にしかありえないので対処しない
            return null;
        }
    }

    /**
     * <p>[概 要] バイト配列を 16 進数表現に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param argBytes 変換対象となるバイト配列
     * @return 16 進数表現 (例：0x080A)。ただし、引数が null の場合は
     *         null を、バイト配列の要素数が 0 の場合は空文字列を返す。
     */
    public static String toHexString(byte[] argBytes) {
        if(argBytes == null) {
            // 引数がnullの場合はnullを返す
            return null;
        }

        if(argBytes.length == 0) {
            // 引数が空の配列の場合は空文字列を返す
            return "";
        }

        // 16進数表現 編集用バッファ
        StringBuffer hexBuffer = new StringBuffer("0x");

        // １バイトずつの処理
        for(int i = 0; i < argBytes.length; i++) {
            byte byteVal = argBytes[i];

            // バイトをひとまず int型に変換
            int intVal;
            if (byteVal < 0) {
                // 0x80 ～ 0xFF の場合
                intVal = 256 + byteVal;
            }
            else {
                // 0x00 ～ 0x7F の場合
                intVal = byteVal;
            }

            // １バイト分の16進数表現を取得
            String aHex = Integer.toHexString(intVal).toUpperCase();

            // バッファに追加
            if (aHex.length() < 2) {
                hexBuffer.append("0");
            }
            hexBuffer.append(aHex);
        }

        return hexBuffer.toString();
    }


    /**
     * <p>[概 要] Oracle の SQL 文の LIKE 述部で使用する特殊文字をエスケープします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>
     * <TABLE border="1" cellpadding="3">
     *     <TR>
     *         <TH>エスケープ対象の文字</TH>
     *         <TH>エスケープ結果</TH>
     *     </TR>
     *     <TR>
     *         <TD align="center">%</TD>
     *         <TD align="center">\%</TD>
     *     </TR>
     *     <TR>
     *         <TD align="center">％</TD>
     *         <TD align="center">\％</TD>
     *     </TR>
     *     <TR>
     *         <TD align="center">_</TD>
     *         <TD align="center">\_</TD>
     *     </TR>
     *     <TR>
     *         <TD align="center">＿</TD>
     *         <TD align="center">\＿</TD>
     *     </TR>
     *     <TR>
     *         <TD align="center">\</TD>
     *         <TD align="center">\\</TD>
     *     </TR>
     * </TABLE>
     * </P>
     * @param rawString 対象となる文字列
     * @return エスケープ後文字列
     */
    public static String toOracleEscapedString(String rawString) {
        if ((rawString == null) || (rawString.length() == 0)) {
            return rawString;
        }

        //エスケープ対象文字（エスケープ対象文字の前にエスケープ文字を
        //付加するので、エスケープ文字のエスケープを一番初めに行う）

        String[] escape = { ORACLE_ESCAPE_CHAR,
                            "%",
                            "％",
                            "_",
                            "＿"};

        String sqlBuff = new String(rawString);

        for (int i = 0; i < escape.length; i++) {
            sqlBuff = replace(sqlBuff,
                              escape[i],
                              ORACLE_ESCAPE_CHAR + escape[i]);
        }

        return sqlBuff.toString();
    }
    /**
     * <p>[概 要] 小数部が０の場合、小数点を取り除きます。</p>
     * <p>[詳 細] String オブジェクトの内容に小数点が無い場合（整数）、引数をそのまま返します。</p>
     * <p>[備 考] 小数部が有効な場合、引数をそのまま返します。</p>
     * @param str_val 変換対象となる String オブジェクト
     * @return 上記メソッド説明を参照
     */
    public static String realNumberFormat( String str_val ) {

        if( str_val.indexOf('.') < 0 ){
             return str_val;
        }

        DecimalFormat dft = new DecimalFormat("###########0.0");
        String dftval = dft.format(Double.parseDouble(str_val));

        if( ((Double.parseDouble(dftval)) % 1) == 0 ) {
            return dftval.substring( 0, str_val.indexOf('.') );
        }

        return dftval;
    }

    // v3_2-35 追加開始
    /**
     * <p>[概 要] アルファベット小文字を大文字に、英数字半角を全角に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param multiByteChar Stringオブジェクト
     * @return 変換結果
     */
    public static String toFullWidthChar(String multiByteChar) {

        if (multiByteChar != null) {
            int length = multiByteChar.length();
            char[] tmp = new char[length];
            for (int i = 0; i < length; i++) {
                //アルファベット小文字a-zの場合
                if ('a' <= multiByteChar.charAt(i)
                        && multiByteChar.charAt(i) <= 'z') {
                    tmp[i] = (char) ((multiByteChar.charAt(i) - 'a' + 'A' + CHAR_OFFSET));
                } else if ('0' <= multiByteChar.charAt(i)
                        && multiByteChar.charAt(i) <= '9'
                        || 'A' <= multiByteChar.charAt(i)
                        && multiByteChar.charAt(i) <= 'Z') {
                    //英数字半角の場合
                    tmp[i] = (char) ((multiByteChar.charAt(i) + CHAR_OFFSET));
                } else {
                    tmp[i] = multiByteChar.charAt(i);
                }
            }
            return new String(tmp);
        }
        return null;
    }
    // v3_2-35 追加終了
}

/*
 * $Log: StringUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
