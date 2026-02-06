package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.dayreptinfoextr;

import java.math.BigDecimal;


/**
 * <p>[概 要] オブジェクト比較ユーティリティです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福島 徹
 */
final class ObjectCompareUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ObjectCompareUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private ObjectCompareUtil() {
    }

    /**
     * <p>[概 要] 文字列比較の結果を返します。</p>
     * <p>[詳 細] 文字列の比較を行い、その結果を返します。
     *            互いの文字列がNULL値の場合も「一致」で返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param stringPrev 文字列
     * @param stringAfter 文字列
     * @return 一致の場合true、不一致の場合はfalse
     */
    static final boolean isStringCompare(String stringPrev, String stringAfter) {

        if (stringPrev == null) {
            // NULLの場合
            if (stringAfter == null) {
               // 互いの文字列がNULL値
               return true;
            }
            // 片方のみNULL値
            return false;
        }
        if (stringPrev.equals(stringAfter)) {
           // 互いの文字列が一致
           return true;
        }
        return false;

    }

    /**
     * <p>[概 要] BigDecimal型オブジェクト比較の結果を返します。</p>
     * <p>[詳 細] BigDecimal型オブジェクトの比較を行い、その結果を返します。
     *            互いのオブジェクトがNULL値の場合も「一致」で返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bigDecimalPrev BigDecimal型オブジェクト
     * @param bigDecimalAfter BigDecimal型オブジェクト
     * @return 一致の場合true、不一致の場合はfalse
     */
    static final boolean isBigDecimalCompare(BigDecimal bigDecimalPrev, BigDecimal bigDecimalAfter) {

        if (bigDecimalPrev == null) {
            // NULLの場合
            if (bigDecimalAfter == null) {
               // 互いがNULL値
               return true;
            }
            // 片方のみNULL値
            return false;
        }
        if (bigDecimalPrev.equals(bigDecimalAfter)) {
           // 互いが一致
           return true;
        }
        return false;

    }
}
/*
 * $Log: ObjectCompareUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
