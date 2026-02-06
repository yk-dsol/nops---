package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common;

/**
 * <p>[概 要] 画面項目表示フォーマッティング機能を提供します。</p>
 * <p>[詳 細] イベント履歴登録用に作成。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 崇夫
 */
public final class SComEventFormatter {

    /**
     * 履歴情報格納変数です。
     */
    public static final String rcsid = "$Id: SComEventFormatter.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 半角ハイフンです。
     */
    public static final String HALF_HYPHEN = "-";

    /**
     * 全角ハイフンです。
     */
    public static final String FULL_HYPHEN = "－";
    
    /**
     * 半角はてなです。
     */
    public static final String HALF_QUESTION = "?";

    /**
     * 全角はてなです。
     */
    public static final String FULL_QUESTION = "？";
    
    /**
     * 空文字です。
     */
    public static final String EMPTY_STRING = "";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス化を禁止します。</p>
     */
    private SComEventFormatter() { }

    /**
     * <p>[概 要] 指定された文字列がハイフンやハテナだけだった場合、nullを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val 対象文字列
     * @return null空変換後の文字列
     */
    public static String convertToNull(String val) {
        return chkString(val) ? null : val;
    }

    /**
     * <p>[概 要] 指定された文字列が以下のいずれかに当てはまる場合trueを返します。
     * １．半角ハイフン１文字である。
     * ２．全角ハイフン１文字である。
     * ３．すべての文字が半角ハテナである。
     * ４．すべての文字が全角ハテナである。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val 対象文字列
     * @return チェック結果
     */
    private static boolean chkString(String val) {

        if (val == null) {
            // nullチェック
            return false;

        } else if (val.equals(HALF_HYPHEN)) {
            // 半角ハイフンのチェック
            return true;

        } else if (val.equals(FULL_HYPHEN)) {
            // 全角ハイフンチェック
            return true;

        } else if (replace(val, HALF_QUESTION, EMPTY_STRING).equals(EMPTY_STRING)) {
            // 半角ハテナチェック
            return true;

        } else if (replace(val, FULL_QUESTION, EMPTY_STRING).equals(EMPTY_STRING)) {
            // 全角ハテナチェック
            return true;

        } else {
            // 条件にあてはまらなかった場合、そのまま返す
            return false;
        }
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
     * @return 変換結果文字列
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
}

/*
 * $Log: SComEventFormatter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
