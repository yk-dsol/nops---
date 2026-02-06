package jp.co.ntt_f.ops.client.operation.common.text;

import java.math.BigDecimal;
import java.text.AttributedCharacterIterator;
import java.text.AttributedString;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.text.Format;
import java.text.ParsePosition;


/**
 * <p>[概 要] 制御業務汎用フォーマットです。</p>
 * <p>[詳 細] indexString + DecimalFormat#format(String sorce) の全角表現 + lastString の文字列表現へ
 * java.math.BigDecimal をフォーマットします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class OperationFormat extends Format {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OperationFormat.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 半角→全角のコードの差です。
     */
    private static final int CHAR_OFFSET = 65248;

    /**
     * indexString + DecimalFormat#format(String sorce) の全角表現 + lastString 形式の indexString です。
     */
    protected String indexString = null;

    /**
     * indexString + DecimalFormat#format(String sorce) の全角表現 + lastString 形式の lastString です。
     */
    protected String lastString = null;

    /**
     * indexString + DecimalFormat#format(String sorce) の全角表現 + lastString の DecimalFormat です。
     */
    protected DecimalFormat decimalFormat = null;

    /**
     * indexString + DecimalFormat#format(String sorce) の全角表現 + lastString の全角表現フラグです。
     */
    protected boolean multiByteFlag = false;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OperationFormat() {

        this(null, "℃", "0.0", true);

    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIndexString indexString
     * @param newLastString lastString
     */
    public OperationFormat(String newIndexString, String newLastString) {

        this(newIndexString, newLastString, "0.0", true);

    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIndexString indexString
     * @param newLastString lastString
     * @param decimalFormatPattern DecimalFormat のフォーマットパターン
     * @param newMultiByteFlag 全角表現フラグ
     */
    public OperationFormat(String newIndexString, String newLastString,
                    String decimalFormatPattern, boolean newMultiByteFlag) {

        this.indexString = newIndexString;
        this.lastString = newLastString;
        this.multiByteFlag = newMultiByteFlag;
        if (decimalFormatPattern != null) {
            decimalFormat = new DecimalFormat(decimalFormatPattern);
        }
    }


    /**
     * <p>[概 要] オブジェクトをフォーマットし、指定された文字列バッファに結果のテキストを追加します。</p>
     * <p>[詳 細] pos 引数がフォーマットによって使用されるフィールドを識別する場合は、
     * その引数のインデックスは最初に検出されたフィールドの開始と終了に設定されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param number フォーマットするオブジェクト
     * @param toAppendTo テキストを追加する位置
     * @param pos フォーマットされたテキスト内のフィールドを識別する FieldPosition
     * @return toAppendTo として渡される文字列バッファ。フォーマットされたテキストが追加される
     * @throws NullPointerException toAppendTo または pos が null の場合
     * @throws IllegalArgumentException 指定されたオブジェクトを Format でフォーマットできない場合
     */
    public StringBuffer format(Object number, StringBuffer toAppendTo,
                    FieldPosition pos) {

        if (toAppendTo == null || pos == null) {
            throw new NullPointerException();
        }
        if (indexString != null) {
            toAppendTo.append(indexString);
        }

        if (decimalFormat != null) {
            try{
            number = decimalFormat.format(number);
            } catch(IllegalArgumentException e){
            }
        }
        if (multiByteFlag) {
            number = toMultiByteChar(String.valueOf(number));
        }

        toAppendTo.append(number);

        if (lastString != null) {
            toAppendTo.append(lastString);
        }

        return toAppendTo;
    }


    /**
     * <p>[概 要] Object をフォーマットし、AttributedCharacterIterator を生成します。</p>
     * <p>[詳 細] 返された AttributedCharacterIterator を使用すると、
     * 結果の String を構築できるとともに、結果の String についての情報を判定できます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param number フォーマットするオブジェクト
     * @return フォーマットされた値を説明する AttributedCharacterIterator
     * @throws NullPointerException obj が null の場合
     * @throws IllegalArgumentException 指定されたオブジェクトを Format でフォーマットできない場合
     */
    public AttributedCharacterIterator formatToCharacterIterator(Object number) {

        String s = format(number);
        AttributedString as = new AttributedString(s);

        return as.getIterator();
    }


    /**
     * <p>[概 要] 指定された文字列の先頭からテキストを解析してオブジェクトを生成します。</p>
     * <p>[詳 細] メソッドは pos によって指定されたインデックスを開始位置としてテキストの解析を試みます。
     * 解析が完了すると、pos のインデックスは、使用された最後の文字 (解析では、文字列の最後までのすべての
     * 文字を使用するとは限らない) のあとのインデックスに更新され、
     * 解析されたオブジェクトが返されます。更新された pos は、このメソッドの次の呼び出しの開始点を示すのに
     * 使用できます。エラーが発生した場合は、pos のインデックスは変更されず、
     * エラーが発生した文字のインデックスに pos のエラーインデックスが設定され、null が返されます。 </p>
     * <p>[備 考] 特にありません。</p>
     * @param formatedNumber 部分的に解析される String
     * @param pos 上記のインデックスおよびエラーインデックス情報を持つ ParsePosition オブジェクト
     * @return 文字列から解析された Object。エラーの場合は null
     * @throws NullPointerException - pos が null の場合
     */
    public Object parseObject(String formatedNumber, ParsePosition pos) {

        if (pos == null) {
            throw new NullPointerException();
        }
        if (formatedNumber == null) {
            return null;
        }
        String temp = formatedNumber;
        pos.setIndex(formatedNumber.length());
        if (indexString != null) {
            int index = temp.indexOf(indexString);
            if (index == 0) {
                temp = temp.substring(indexString.length(), temp.length());
            }

        }
        if (lastString != null) {
            int index = temp.lastIndexOf(lastString);
            int lastStringLength = lastString.length();
            int length = temp.length();
            if (0 <= index && length == (lastStringLength + index)) {
                temp = temp.substring(0, index);
            }
        }

        if (temp != null) {

            if (multiByteFlag) {
                temp = toByteChar(temp);
            }

            temp.trim();
            try {
                BigDecimal number = new BigDecimal(temp);
                return number;
            } catch (NumberFormatException e) {
            }
        }
        return temp;
    }


    /**
     * <p>[概 要] 指定された文字列の全角文字を半角文字にした文字列を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param multiByteChar 指定された文字列
     * @return 全角文字を半角文字にした文字列
     */
    protected static final String toByteChar(String multiByteChar) {

        int length = multiByteChar.length();
        char[] tmp = new char[length];
        for (int i = 0; i < length; i++) {
            if (!(Byte.MIN_VALUE <= multiByteChar.charAt(i) && multiByteChar
                            .charAt(i) <= Byte.MAX_VALUE)) {
                tmp[i] = (char) ((multiByteChar.charAt(i) - CHAR_OFFSET));
            } else {
                tmp[i] = multiByteChar.charAt(i);
            }
        }
        return new String(tmp);
    }


    /**
     * <p>[概 要] 指定された文字列の半角文字を全角文字にした文字列を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param byteChar 指定された文字列
     * @return 半角文字を全角文字にした文字列
     */
    protected static final String toMultiByteChar(String byteChar) {

        int length = byteChar.length();
        char[] tmp = new char[length];
        for (int i = 0; i < length; i++) {
            if (Byte.MIN_VALUE <= byteChar.charAt(i)
                            && byteChar.charAt(i) <= Byte.MAX_VALUE) {
                tmp[i] = (char) ((byteChar.charAt(i) + CHAR_OFFSET));
            } else {
                tmp[i] = byteChar.charAt(i);
            }
        }
        return new String(tmp);
    }
}

/*
 * $Log: OperationFormat.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */