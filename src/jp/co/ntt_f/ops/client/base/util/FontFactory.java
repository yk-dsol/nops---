package jp.co.ntt_f.ops.client.base.util;

import java.awt.Font;

/**
 * <p>[概 要] 画面共通仕様に準拠したフォントを提供するためのファクトリクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public final class FontFactory {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FontFactory.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デフォルトのポイントサイズです。
     */
    private static final int DEFAULT_SIZE = 12;

    /**
     * デフォルトのプレーンスタイルのフォント名です。
     */
    private static final String DEFAULT_PLAIN_NAME = "Monospaced";

    /**
     * デフォルトのボールドスタイルのフォント名です。
     */
    private static final String DEFAULT_BOLD_NAME = "ＭＳ ゴシック";

    /**
     * デフォルトのプレーンスタイルのフォントです。
     */
    private static final Font DEFAULT_PLAIN_FONT = new Font(DEFAULT_PLAIN_NAME, Font.PLAIN, DEFAULT_SIZE);

    /**
     * デフォルトのボールドスタイルのフォントです。
     */
    private static final Font DEFAULT_BOLD_FONT = new Font(DEFAULT_BOLD_NAME, Font.BOLD, DEFAULT_SIZE);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private FontFactory() {
    }

    /**
     * <p>[概 要] デフォルトのプレーンスタイルのフォントを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return デフォルトのプレーンスタイルのフォント
     */
    public static Font getDefaultPlainFont() {
        return DEFAULT_PLAIN_FONT;
    }

    /**
     * <p>[概 要] デフォルトのボールドスタイルのフォントを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return デフォルトのボールドスタイルのフォント
     */
    public static Font getDefaultBoldFont() {
        return DEFAULT_BOLD_FONT;
    }

}

/*
 * $Log: FontFactory.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */