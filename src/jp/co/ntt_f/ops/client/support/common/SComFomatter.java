package jp.co.ntt_f.ops.client.support.common;

import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 画面項目表示フォーマッティング機能を提供します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 */
public final class SComFomatter {

    /**
     * 履歴情報格納変数です。
     */
    public static final String rcsid = "$Id: SComFomatter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 半角ハイフンです。
     */
    public static final String HALF_HYPHEN = "-";

    /**
     * 全角ハイフンです。
     */
    public static final String FULL_HYPHEN = "－";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス化を禁止します。</p>
     */
    private SComFomatter() { }

   /**
     * <p>[概 要] 固定長表示（半角）します。</p>
     * <p>[詳 細] 半角スペースで固定長にパーディングします。nullの場合の場合、「?」を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param source 対象文字列
     * @param fixSize 文字列を分割するバイト数
     * @param nvl nullの場合の代替文字列
     * @param rightPadding 右パーディングフラグ
     * @return 対象文字列を分割した文字列配列
     */
    public static String padding(String source, int fixSize, String nvl, boolean rightPadding) {
        if (source == null) {
            return StringUtil.rightPadding("", nvl, fixSize);
        } else if (rightPadding) {
            return StringUtil.rightPadding(source, " ", fixSize);
        } else {
            return StringUtil.leftPadding(source, " ", fixSize);
        }
    }

    /**
     * <p>[概 要] 固定長表示（半角）します。</p>
     * <p>[詳 細] 半角スペースで固定長にパーディングします。nullの場合の場合、「?」を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param source 対象文字列
     * @param fixSize 文字列を分割するバイト数
     * @param nvl nullの場合の代替文字列
     * @param rightPadding 右パーディングフラグ
     * @return 対象文字列を分割した文字列配列
     */
    public static String padding(int source, int fixSize, String nvl, boolean rightPadding) {
        String val = null;
        if (source != NullValueConstants.INT_NULL) {
            val = String.valueOf(source);
        }
        return padding(val, fixSize, nvl, rightPadding);
    }

    /**
     * <p>[概 要] 固定長表示（半角）します。</p>
     * <p>[詳 細] 半角スペースで固定長にパーディングします。nullの場合の場合、「?」を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param source 対象文字列
     * @param fixSize 文字列を分割するバイト数
     * @param nvl nullの場合の代替文字列
     * @param rightPadding 右パーディングフラグ
     * @return 対象文字列を分割した文字列配列
     */
    public static String padding(long source, int fixSize, String nvl, boolean rightPadding) {
        String val = null;
        if (source != NullValueConstants.LONG_NULL) {
            val = String.valueOf(source);
        }
        return padding(val, fixSize, nvl, rightPadding);
    }

    /**
     * <p>[概 要] nullもしくは空文字の文字列を受け取った場合、ハイフン（半角）に変換します。</p>
     * <p>[詳 細] nullもしくは空文字の場合半角ハイフンを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val 対象文字列
     * @return null空変換後の文字列
     */
    public static String n2HalfDisp(Object val) {
        if (val == null
                || val.equals("")) {
            val = HALF_HYPHEN;
        }
        return (String)val;
    }

    /**
     * <p>[概 要] nullもしくは空文字の文字列を受け取った場合、ハイフン（全角）に変換します。</p>
     * <p>[詳 細] nullもしくは空文字の場合全角ハイフンを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val 対象文字列
     * @return null空変換後の文字列
     */
    public static String n2FullDisp(Object val) {
        if (val == null
                || val.equals("")) {
            val = FULL_HYPHEN;
        }
        return (String)val;
    }

    /**
     * <p>[概 要] 指定された文字列がハイフンやハテナだけだった場合、空の文字列として返します。</p>
     * <p>[詳 細] 指定された文字列がnullだった場合はnullをそのまま返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val 対象文字列
     * @return null空変換後の文字列
     */
    public static String convertToBlank(String val) {
        return chkString(val) ? "" : val;
    }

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

        } else if (StringUtil.replace(val, "?", "").equals("")) {
            // 半角ハテナチェック
            return true;

        } else if (StringUtil.replace(val, "？", "").equals("")) {
            // 全角ハテナチェック
            return true;

        } else {
            // 条件にあてはまらなかった場合、そのまま返す
            return false;
        }
    }
}

/*
 * $Log: SComFomatter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
