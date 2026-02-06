package jp.co.ntt_f.ops.base.util.misc;

import java.io.StringWriter;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;

/**
 * <p>[概 要] XML 関連のユーティリティメソッドコレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/5/12 CWK2-0009SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/5/12 西村 正英 CWK2-0009SI4 対応
 */
public final class XMLUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: XMLUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(XMLUtil.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private XMLUtil() {
    }

    /**
     * <p>[概 要] DOM Document インスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DOM Document の新しいインスタンス
     * @throws ParserConfigurationException DocumentBuilder を生成できない場合
     */
    public static Document createDocument() throws ParserConfigurationException {

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();

        return builder.newDocument();

    }

    /**
     * <p>[概 要] DOM Document インスタンスのソースツリーを文字列に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 文字エンコーディング名は Shift_JIS とします。</p>
     * @param document DOM Document インスタンス
     * @return ソースツリーを文字列に変換した結果
     * @throws TransformerException 変換処理中に例外が発生した場合
     */
    public static String toString(Document document) throws TransformerException {

        StringWriter out = new StringWriter();

        TransformerFactory factory = TransformerFactory.newInstance();
        Transformer transformer = factory.newTransformer();
        transformer.setOutputProperty(OutputKeys.ENCODING, "Shift_JIS");
        transformer.transform(new DOMSource(document), new StreamResult(out));

        return out.toString();

    }

    /**
     * <p>[概 要] 文字列をCDATAセクションテキストに変換します。</p>
     * <p>[詳 細] 同時に半角空白を実体参照に変換します。</p>
     * <p>[備 考] 「]]>」が含まれる場合はCDATAの入れ子になるため、置換します。</p>
     * <p>[履 歴] CWK2-0009SI4 対応により追加。</p>
     * @param value テキストデータ
     * @return 変換した文字列
     */
    public static String createCDATASection(String value){

        if (MHH.isDebug()) {
            MHH.debug("変換前のテキストデータ【  " + value + " 】");
        }

        if ((value == null) || (value.length() == 0)) {
            return value;
        }

        value = value.replaceAll("]]>", "]]&gt;");
        value = value.replaceAll(" ", "&nbsp;");

        StringBuffer buf = new StringBuffer();
        buf.append("<![CDATA[");
        buf.append(value);
        buf.append("]]>");

        if (MHH.isDebug()) {
            MHH.debug("変換後のテキストデータ【  " + buf.toString() + " 】");
        }

        return buf.toString();

    }

}

/*
 * $Log: XMLUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
