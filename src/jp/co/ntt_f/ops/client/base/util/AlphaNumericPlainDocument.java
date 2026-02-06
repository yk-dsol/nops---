package jp.co.ntt_f.ops.client.base.util;

import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.StyleConstants;


/**
 * <p>[概 要] 半角英数字のプレーンなドキュメントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public class AlphaNumericPlainDocument extends BasePlainDocument {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlphaNumericPlainDocument.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 属性名です。
     */
    private static final Object ATTR_NAME = StyleConstants.ComposedTextAttribute;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param limit 入力可能なバイト数
     */
    public AlphaNumericPlainDocument(int limit) {
        super(limit, false);
    }


    /**
     * <p>[概 要] ドキュメントに内容を挿入します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param offset 開始オフセット
     * @param str    挿入する文字列
     * @param a      挿入されたコンテンツの属性
     */
    public void insertString(int offset, String str, AttributeSet a) {

        // 挿入する文字列を判定
        if (str == null || str.length() == 0) {
            return;
        }

        try {

            // 挿入されたコンテンツの属性を判定
            if (a != null && a.isDefined(ATTR_NAME)) {
                // 変換中の場合はそのまま insert する
                super.insertString(offset, str, a);
                return;
            }

            // 入力されている文字列のバイト数
            int txtLength = getText(0, getLength()).getBytes().length;

            String inStr = "";

            for (int i = 0; i < str.length(); i++) {
                char c = str.charAt(i);
                // 半角英数字以外は insert しない
                if ((0x0030 <= c && c <= 0x0039)
                    || (0x0041 <= c && c <= 0x005A)
                    || (0x0061 <= c && c <= 0x007A)) {
                    inStr += String.valueOf(c);
                }
            }

            // 挿入する文字列のバイト数
            int inTxtLength = inStr.getBytes().length;

            // 入力可能なバイト数を判定
            if ((txtLength + inTxtLength) <= super.getLimit()) {
                super.insertString(offset, inStr, a);
            } else if (txtLength < super.getLimit()) {
                super.insertString(offset, inStr.substring(0, super.getLimit() - txtLength), a);
            }

        } catch (BadLocationException e) {
            // 入力チェックをしており、入るはずがないので何もしない
        }
    }

}


/*
 * $Log: AlphaNumericPlainDocument.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */