package jp.co.ntt_f.ops.client.base.util;

import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.StyleConstants;



/**
 * <p>[概 要] 半角カナ入力禁止のプレーンなドキュメントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/02/18 v3_2-35 新規
 * <p>[履 歴] 2008/04/03 CW32-0424 SI修正。</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/02/18 胡　佳平  初版
 * @author 2008/04/03 胡　佳平  CW32-0424 SI修正
 */
public class SingleKanaNoinputPlainDocument extends BasePlainDocument {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SingleKanaNoinputPlainDocument.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
    public SingleKanaNoinputPlainDocument(int limit) {
        super(limit, false);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newI 入力可能なバイト数
     * @param newB アンダーバーフラグ
     */
    public SingleKanaNoinputPlainDocument(int newI, boolean newB) {
        super(newI, newB);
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
                // 禁則文字=[,][']["][%][_][，]
                // CW32-0424 SI修正開始
                //// [ﾟ][ﾞ][ｱ-ﾝ]
                if (c == 0x002C || c == 0x0027 || c == 0x0022 || c == 0x0025 || c == 0x005F
                //        || c == 0xFF0C || c == 0xFF9F || c == 0xFF9E) {
                          || c == 0xFF0C) {
                // CW32-0424 SI修正終了
                    continue;
                }
                // CW32-0424 SI修正開始
                // [｡]～[ﾟ](半角カナ)
                // if (c >= 0xFF71 && c <= 0xFF9D) {
                if (c >= 0xFF61 && c <= 0xFF9F) {
                // CW32-0424 SI修正終了
                    continue;
                }
                inStr += String.valueOf(c);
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
 * $Log: SingleKanaNoinputPlainDocument.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */