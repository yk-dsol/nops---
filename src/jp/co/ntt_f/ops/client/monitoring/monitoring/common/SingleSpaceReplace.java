package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

// CWK2-0270SI4 追加行
import jp.co.ntt_f.ops.base.util.misc.XMLUtil;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;


/**
 * <p>[概 要] HTML出力時に半角スペースを変換するユーティリティを提供します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/05 CWK2-0270 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/06/05 梶村 健太 CWK2-0270 SI4 バグ修正
 */
public final class SingleSpaceReplace {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SingleSpaceReplace.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 半角スペースを表すHTMLの特殊文字です。
     */
    private static final String HTML_SPACE = "&#160;";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からインスタンスを生成することはできません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private SingleSpaceReplace() {
    }

    /**
     * <p>[概 要] 半角スペースをHtml出力用の半角スペースを表す特殊文字に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target 変換対象文字列
     * @return Htmlの半角スペースを表す特殊文字で置換した引数の文字列
     */
    public static String replace(String target) {
        // CWK2-0270 SI4 修正開始
        //return target.replaceAll(PaddingCharConstants.PADDING_CHAR, HTML_SPACE);
        return XMLUtil.createCDATASection(target).replaceAll(PaddingCharConstants.PADDING_CHAR, HTML_SPACE);
        // CWK2-0270 SI4 修正終了
    }

}

/*
 * $Log: SingleSpaceReplace.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */