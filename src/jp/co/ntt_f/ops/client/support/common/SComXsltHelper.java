package jp.co.ntt_f.ops.client.support.common;

import java.io.File;
import java.io.InputStream;
import java.io.StringReader;
import java.io.StringWriter;

import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.XsltHelperException;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;

/**
 * <p>[概 要] XML、XSLTからHTMLを生成するクラスです。</p>
 * <p>[詳 細] Streamで取得したXMLとXSLTから、Xalan(XSLTプロセッサ)にて
 *            HTML文書を生成する。</p>
 * <p>[備 考] Xalanは、J2SE 1.4からは、 JAXP参照実装(Xalan+Crimson)
 *            としてJava本体に取り込まれている。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/05/29 CWK2-0271 SI4対応。
 *            2006/07/14 CWK2-0033 PT3対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信 初版
 * @author 2006/05/29 山中 泉 CWK2-0271 SI4対応
 * @author 2006/07/14 武正 貴嗣 CWK2-0033 PT3対応
 */
public final class SComXsltHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComXsltHelper.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 出力するエンコーディング。
     */
    public static final String OUT_ENCODE_MS932 = "MS932";

    /**
     * 出力するエンコーディング。
     */
    public static final String OUT_ENCODE_SHIFT_JIS = "Shift_JIS";

    // CWK2-0033 PT3 追加開始
    /**
     * 出力するエンコーディング(i-modeメール用)。
     */
    public static final String OUT_ENCODE_UTF8 = "UTF-8";
    // CWK2-0033 PT3 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からインスタンスを生成することはできません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private SComXsltHelper() {
    }

    /**
     * <p>[概 要] XML、XSLTからHTMLを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] xsltFileNameはファイル名、または相対パスで指定して下さい。<br>
     *            相対パスで指定する場合、カレントは［インストールフォルダ]/client/xsltフォルダになります。</p>
     * @param inputXml XMLの文字列
     * @param xsltFileName パスを含めたXSLTファイル名
     * @param encode エンコード
     * @return 生成したHTML文字列
     * @throws IllegalArgumentException 引数がnullの場合
     * @throws XsltHelperException 処理中にエラーが発生した場合
     */
    public static String transform(String inputXml, String xsltFileName, String encode)
                                                  throws XsltHelperException {
        // 引数チェック
        if (inputXml == null || xsltFileName == null) {
            throw new IllegalArgumentException();
        }
        return transform(new StreamSource(new StringReader(inputXml)), xsltFileName, encode);
    }

    /**
     * <p>[概 要] XML、XSLTからHTMLを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] xsltFileNameはファイル名、または相対パスで指定して下さい。<br>
     *            相対パスで指定する場合、カレントは［インストールフォルダ]/client/xsltフォルダになります。</p>
     * @param inputXml XMLファイルの入力ストリーム
     * @param xsltFileName パスを含めたXSLTファイル名
     * @param encode エンコード
     * @return 生成したHTML文字列
     * @throws IllegalArgumentException 引数がnullの場合
     * @throws XsltHelperException 処理中にエラーが発生した場合
     */
    public static String transform(InputStream inputXml, String xsltFileName, String encode)
                                                  throws XsltHelperException {
        // 引数チェック
        if (inputXml == null || xsltFileName == null) {
            throw new IllegalArgumentException();
        }

        return transform(new StreamSource(inputXml), xsltFileName, encode);
    }


    /**
     * <p>[概 要] XML、XSLTからHTMLを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] xsltFileNameはファイル名、または相対パスで指定して下さい。<br>
     *            相対パスで指定する場合、カレントは［インストールフォルダ]/client/xsltフォルダになります。</p>
     * @param inputXml ストリームソース
     * @param xsltFileName パスを含めたXSLTファイル名
     * @param encode エンコード
     * @return 生成したHTML文字列
     * @throws XsltHelperException 処理中にエラーが発生した場合
     */
    private static String transform(StreamSource inputXml, String xsltFileName, String encode)
                                                  throws XsltHelperException {

        try {

            // 出力エンコード
            String outEncode = null;

            // TransformerFactoryインスタンスを取得
            TransformerFactory factory = TransformerFactory.newInstance();

            // XSLTファイルを取得
            File xsltFile = new File(ClientCommonPathConstants.XSLT_PATH
                    + ClientUtil.FILE_SEPARATOR
                    + xsltFileName);

            // XSLTファイルからTranceformerを取得
            Transformer transformer = factory.newTransformer(
                                        new StreamSource(xsltFile));

            // エンコードが指定されていない場合は、MS932を設定します。
            if (encode == null || encode.equals("")) {
                outEncode = OUT_ENCODE_MS932;
            } else {
                outEncode = encode;
            }

            // 出力するエンコーディングを設定
            transformer.setOutputProperty(OutputKeys.ENCODING, outEncode);

            // XMLファイルをXSLTで変換
            StringWriter outHtml = new StringWriter();
            transformer.transform(inputXml, new StreamResult(outHtml));

            // CWK2-0271 SI4 修正開始
//          return outHtml.toString();
            // XMLUtil.createCDATASection() にてCDATAセクションを生成後に
            // transform を実行すると、& や > が実体参照に置換されてしまうため
            // 本来の文字列に置換し直しています。
            String tmp = outHtml.toString();
            tmp = tmp.replaceAll("&amp;nbsp;", "&nbsp;");
            tmp = tmp.replaceAll("&amp;gt;", "&gt;");
            return tmp;
            // CWK2-0271 SI4 修正終了

        } catch (TransformerConfigurationException e) {
            // Tranceformer取得失敗
            throw new XsltHelperException(e.getMessage(), e);
        } catch (TransformerException e) {
            // 変換処理失敗
            throw new XsltHelperException(e.getMessage(), e);
        }
    }

}


/*
 * $Log: SComXsltHelper.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */