package jp.co.ntt_f.ops.base.util.misc;

import java.io.UnsupportedEncodingException;

/**
 * <p>[概 要] 入力チェッククラスです。</p>
 * <p>[詳 細] 各入力チェックメソッドを提供します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中山 俊彦
 */
public final class InputChecker {

    /**
     * 履歴情報格納変数です。 
     */ 
    private static final String rcsid = "$Id: InputChecker.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * エンコーディング名です。
     */
    private static final String ENCODING = "MS932";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private InputChecker() {}

    /**
     * <p>[概 要] 必須チェックを行います。</p>
     * <p>[詳 細] null、または空文字列の場合にエラーとなります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param checkValue チェック対象データ
     * @return 空文字列でない場合は true 、空文字列の場合は false
     */
    public static boolean necessityCheck(String checkValue) {

        // 全て空白の場合でもエラーとなるよう空白を取り除く
        String value = StringUtil.rtrim(checkValue);

        if ((value == null) || (value.length() == 0)) {
            return false;
        }

        return true;
    }

    /**
     * <p>[概 要] レングスチェックチェックを行います。</p>
     * <p>[詳 細] チェック対象データのレングスが最大桁数を超える場合にエラーとなります。半角文字／全角文字の区別を行い、全角文字は 2 桁で数えます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param checkValue チェック対象データ
     * @param maxLength 最大桁数
     * @return 最大桁数以下の場合は true 、最大桁数を超える場合は false
     */
    public static boolean lengthCheck(String checkValue, int maxLength) {
        if ((checkValue == null) || (checkValue.length() == 0)) {
            return true;
        }

        try {
            byte[] checkBytes = checkValue.getBytes(ENCODING);

            if (checkBytes.length > maxLength) {
                return false;
            }
        } catch (UnsupportedEncodingException e) {
            // 開発時にしかありえないので対処しない
            return false;
        }

        return true;
    }

    /**
     * <p>[概 要] 全角文字チェックを行います。</p>
     * <p>[詳 細] チェック対象データに半角文字が含まれる場合にエラーとなります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param checkValue チェック対象データ
     * @return 全て全角文字の場合は true 、半角文字が含まれている場合は false
     */
    public static boolean fullwidthCharCheck(String checkValue) {
        if ((checkValue == null) || (checkValue.length() == 0)) {
            return true;
        }

        char[] checkChars = checkValue.toCharArray();

        for(int index = 0, len = checkChars.length; index < len; index++) {
            char checkChar = checkChars[index];

            // アスキー文字もしくは半角カナ文字が含まれていたらエラー
            if((0x000 <= checkChar && checkChar <= 0x007F)
                 || (0xFF61 <= checkChar && checkChar <= 0xFF9F)) {
                return false;
            }
        }

        return true;
    }

    /**
     * <p>[概 要] 数字チェックを行います。</p>
     * <p>[詳 細] チェック対象データに半角数字以外の文字が含まれる場合にエラーとなります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param checkValue チェック対象データ
     * @return 全て半角数字の場合は true 、半角数字以外の文字が含まれている場合は false
     */
    public static boolean numericCheck(String checkValue) {
        if ((checkValue == null) || (checkValue.length() == 0)) {
            return true;
        }

        char[] checkChars = checkValue.toCharArray();

        for(int index = 0, len = checkChars.length; index < len; index++) {
            char checkChar = checkChars[index];

            if ((checkChar >= 0x30) && (checkChar <= 0x39)) {
                continue;
            } else {
                return false;
            }
        }

        return true;
    }

    /**
     * <p>[概 要] 英数字チェックを行います。</p>
     * <p>[詳 細] チェック対象データに英半角数字以外の文字が含まれる場合にエラーとなります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param checkValue チェック対象データ
     * @return 全て英半角数字の場合は true 、英半角数字以外の文字が含まれている場合は false
     */
    public static boolean alphaNumericCheck(String checkValue) {
        if ((checkValue == null) || (checkValue.length() == 0)) {
            return true;
        }

        char[] checkChars = checkValue.toCharArray();

        for(int index = 0, len = checkChars.length; index < len; index++) {
            char checkChar = checkChars[index];

            if (((checkChar >= 0x30) && (checkChar <= 0x39))
                    || ((checkChar >= 0x41) && (checkChar <= 0x5a))
                    || ((checkChar >= 0x61) && (checkChar <= 0x7a))
                    || (checkChar == 0x2d)) {
                continue;
            } else {
                return false;
            }
        }

        return true;
    }
}

/*
 * $Log: InputChecker.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
