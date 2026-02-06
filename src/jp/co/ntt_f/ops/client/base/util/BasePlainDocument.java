package jp.co.ntt_f.ops.client.base.util;

import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.PlainDocument;
import javax.swing.text.StyleConstants;


/**
 * <p>[概 要] 汎用のプレーンなドキュメントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public class BasePlainDocument extends PlainDocument {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BasePlainDocument.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 属性名です。
     */
    private static final Object ATTR_NAME = StyleConstants.ComposedTextAttribute;

    /**
     * 入力可能なバイト数です。
     */
    private int limit;

    /**
     * アンダーバーフラグです。
     */
    private boolean underBerFlag;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLimit        入力可能なバイト数
     * @param newUnderBerFlag アンダーバーフラグ
     */
    public BasePlainDocument(int newLimit, boolean newUnderBerFlag) {
        this.limit = newLimit;
        this.underBerFlag = newUnderBerFlag;
    }


    /**
     * <p>[概 要] 入力可能なバイト数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 入力可能なバイト数
     */
    protected int getLimit() {
        return limit;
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
                // 禁則文字は insert しない(「,」及び「'」及び「"」及び「%」及び「，」)
                if (!(c == 0x002C || c == 0x0027 || c == 0x0022 || c == 0x0025 || c == 0xFF0C)) {

                    // アンダーバーフラグが無効な場合は「_」は insert しない
                    if (!underBerFlag && c == 0x005F) {

                        continue;
                    }
                    inStr += String.valueOf(c);
                }
            }

            // 挿入する文字列のバイト数
            int inTxtLength = inStr.getBytes().length;

            // 入力可能なバイト数を判定
            if ((txtLength + inTxtLength) <= this.getLimit()) {

                super.insertString(offset, inStr, a);
            } else if (txtLength < this.getLimit()) {

                int rest = this.getLimit() - txtLength;
                int dstlen = 0;
                for (int i = 0; i < inTxtLength; i++) {
                    dstlen += (inStr.charAt(i) <= 0xff ? 1 : 2);
                    if (dstlen > rest) {
                        dstlen = i;
                        break;
                    }
                }
                super.insertString(offset, inStr.substring(0, dstlen), a);
            }
        } catch (BadLocationException e) {

            // 入力チェックをしており、入るはずがないので何もしない
        }
    }
}

/*
 * $Log: BasePlainDocument.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */