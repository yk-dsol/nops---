package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.autosupportpublish;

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

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;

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
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 葛西 孝史
 */
public final class SupportXsltHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportXsltHelper.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 出力するエンコーディング。
     */
    public static final String OUT_ENCODE_MS932 = "MS932";

    /**
     * 出力するエンコーディング。
     */
    public static final String OUT_ENCODE_SHIFT_JIS = "Shift_JIS";

    /**
     * 出力するエンコーディング。
     */
    public static final String OUT_ENCODE_UTF8 = "UTF-8";

    
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からインスタンスを生成することはできません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private SupportXsltHelper() {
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
     * @throws SupportXsltHelperException 処理中にエラーが発生した場合
     */
    public static String transform(String inputXml, String xsltFileName, String encode)
                                                  throws SupportXsltHelperException {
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
     * @throws SupportXsltHelperException 処理中にエラーが発生した場合
     */
    public static String transform(InputStream inputXml, String xsltFileName, String encode)
                                                  throws SupportXsltHelperException {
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
     * @throws SupportXsltHelperException 処理中にエラーが発生した場合
     */
    private static String transform(StreamSource inputXml, String xsltFileName, String encode)
                                                  throws SupportXsltHelperException {

        try {

            // 出力エンコード
            String outEncode = null;

            // TransformerFactoryインスタンスを取得
            TransformerFactory factory = TransformerFactory.newInstance();

            String configPath = System.getProperty("raspberry.home")
                + File.separator + AdhocConfigMap.get(AdhocConfigMapKeys.APP_NAME)
                + File.separator + "config";

            // XSLTファイルを取得
            File xsltFile = new File(configPath + "/" + xsltFileName);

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

            return outHtml.toString();

        } catch (TransformerConfigurationException e) {
            // Tranceformer取得失敗
            throw new SupportXsltHelperException(e.getMessage(), e);
        } catch (TransformerException e) {
            // 変換処理失敗
            throw new SupportXsltHelperException(e.getMessage(), e);
        }
    }

}

/*
 * $Log: SupportXsltHelper.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
