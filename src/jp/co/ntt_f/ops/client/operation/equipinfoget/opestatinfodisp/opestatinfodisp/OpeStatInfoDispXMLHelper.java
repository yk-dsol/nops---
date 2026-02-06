package jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfodisp;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.BilEquipInfoSrchRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoSrchRsltBO;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;


/**
 * <p>[概 要] 運転状態エンティティ「運転状態情報２」のノードを運転状態情報表示機能の
 *            帳票を行う時の XML への変換を行うクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>[履 歴] 2007/03/01 故障管理ID:0000051 修正</p>
 * <p>[履 歴] 2007/03/22 故障管理ID:0000188 修正</p>
 * <p>[履 歴] 2010/12/03 v4-02 対応</p>
 * <p>Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2007/03/01 野崎 啓史 故障管理ID:0000051 修正
 * @author 2007/03/22 野崎 啓史 故障管理ID:0000188 修正
 * @author 2010/12/03 宋   正訓 v4-02 対応
 */
public final class OpeStatInfoDispXMLHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoDispXMLHelper.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * xml エンコードです。
     */
    //v4-02 修正開始
    //private static final String ENCODE_XML = "SJIS";
    private static final String ENCODE_XML = "Windows-31J";
    //v4-02 修正終了

    /**
     * エンコードです。
     */
    private static final String ENCODE_LENGTH = "MS932";

    /**
     * OpeStatInfoDispPrint 要素です。
     */
    public static final String ELEMENT_OPESTATINFDISP_PRINT = "OpeStatInfoDispPrint";

    /**
     * OperationInf 要素です。
     */
    public static final String ELEMENT_OPERATION_INF = "OperationInf";

    //故障管理ID:0000051 追加開始
    /**
     * Page 要素です。
     */
    public static final String ELEMENT_PAGE = "Page";
    //故障管理ID:0000051 追加終了

    /**
     * Form 要素です。
     */
    public static final String ELEMENT_FORM = "Form";

    /**
     * Header 要素です。
     */
    public static final String ELEMENT_HEADER = "Header";

    /**
     * SitenNm 要素です。
     */
    public static final String ELEMENT_SITEN_NM = "SitenNm";

    /**
     * EigyoNm 要素です。
     */
    public static final String ELEMENT_EIGYO_NM = "EigyoNm";

    /**
     * ScNm 要素です。
     */
    public static final String ELEMENT_SC_NM = "ScNm";

    /**
     * SisnkaiNm 要素です。
     */
    public static final String ELEMENT_SISNKAI_NM = "SisnkaiNm";

    /**
     * BillNm 要素です。
     */
    public static final String ELEMENT_BILL_NM = "BillNm";

    /**
     * BillKnm 要素です。
     */
    public static final String ELEMENT_BILL_KNM = "BillKnm";

    /**
     * FloorNm 要素です。
     */
    public static final String ELEMENT_FLOOR_NM = "FloorNm";

    /**
     * EquipGoki 要素です。
     */
    public static final String ELEMENT_EQUIP_GOKI = "EquipGoki";

    /**
     * SisnkaiNm2 要素です。
     */
    public static final String ELEMENT_SISNKAI_NM2 = "SisnkaiNm2";

    /**
     * SisnjgshNm 要素です。
     */
    public static final String ELEMENT_SISNJGSH_NM = "SisnjgshNm";

    /**
     * OpeStatInfoItem 要素です。
     */
    public static final String ELEMENT_OPESTATINFOITEM = "OpeStatInfoItem";

    /**
     * Position 属性です。
     */
    public static final String ATTRIBUTE_POSITION = "Position";

    /**
     * Length 属性です。
     */
    public static final String ATTRIBUTE_LENGTH = "Length";

    /**
     * OperationInf 開始タグです。
     */
    public static final String TAG_START_OPERATION_INF = "<OperationInf>";

    /**
     * OperationInf 終了タグです。
     */
    public static final String TAG_END_OPERATION_INF = "</OperationInf>";

    //故障管理ID:0000051 追加開始
    /**
     * 1ページ目の行数です。
     */
    private static final int FIRSTPAGELINE = 30;

    /**
     * 2ページ目以降の行数です。
     */
    private static final int PAGELINE = 42;
    //故障管理ID:0000051 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private OpeStatInfoDispXMLHelper() {

    }


    /**
     * <p>[概 要] 運転状態エンティティ「運転状態情報２」のノードを運転状態情報表示機能の帳票を行う時の XML への変換を行います。</p>
     * <p>[詳 細] 運転状態情報２スキーマ
     * <pre>
     * root
     *  ┗OperationInf
     *     ┣Form @No="1" *
     *     ┃ ┗Time @Color @Position
     *  ┗OperationInf
     *     ┣Form @No="2" *
     *     ┃ ┗Detail @Color @Position
     *  ┗OperationInf
     *     ┣Form @No="3" *
     *     ┃ ┣Detail @Color @Position
     *     ┃ ┗Unusual @Color @Position
     *  ┗OperationInf
     *     ┣Form @No="4" *
     *     ┃ ┗Detail @Color @Position
     *  ┗OperationInf
     *     ┗Form @No="5" *
     *        ┣Detail @Color @Position
     *        ┣Unusual @Color @Position
     *        ┗Time @Color @Position
     *  ┗OperationInf
     *     ┣Form @No="2" *
     *     ┃ ┗Detail @Color @Position
     *     ┣Form @No="3" *
     *     ┃ ┣Detail @Color @Position
     *     ┃ ┗Unusual @Color @Position
     *     ┗Form @No="5" *
     *        ┣Detail @Color @Position
     *        ┣Unusual @Color @Position
     *        ┗Time @Color @Position
     * </pre>
     * <br>
     * 運転状態情報表示帳票スキーマ
     * <pre>
     * root
     *  ┗OpeStatInfoDispPrint
     *      ┣Header
     *      ┃ ┣SitenNm
     *      ┃ ┣EigyoNm
     *      ┃ ┣ScNm
     *      ┃ ┣SisnkaiNm
     *      ┃ ┣BillNm
     *      ┃ ┣BillKnm
     *      ┃ ┣FloorNm
     *      ┃ ┣EquipGoki
     *      ┃ ┣SisnkaiNm2
     *      ┃ ┗SisnjgshNm
     *      ┗OperationInf ?
     *         ┣Form @No="1" *
     *         ┃ ┗Time @Color @Length @Position
     *         ┣Form @No="2" *
     *         ┃ ┗Detail @Color @Length @Position
     *         ┣Form @No="3" *
     *         ┃ ┣Detail @Color @Length @Position
     *         ┃ ┗Unusual @Color @Length @Position
     *         ┣Form @No="4" *
     *         ┃ ┗Detail @Color @Length @Position
     *         ┗Form @No="5" *
     *            ┣Detail @Color @Length @Position
     *            ┣Unusual @Color @Length @Position
     *            ┗Time @Color @Length @Position
     * </pre>
     * </p>
     * <p>[備 考] 特にありません。</p>
     * @param bilEquipInfoSrchRslt ビル・設備情報検索結果
     * @param selectedItem コンボボックスアイテム
     * @param opeStatInfoSrchRslt 運転状態情報検索結果
     * @return 運転状態情報表示機能の帳票を行う時の XML
     * @throws ParserConfigurationException XMLのスキーマが例外の場合
     * @throws SAXException SAX 例外の場合
     * @throws IOException IO例外の場合
     * @throws TransformerException 変換例外の場合
     */
    public static String toOpeStatInfoDispXML(
            BilEquipInfoSrchRsltBO bilEquipInfoSrchRslt,
            OpeStatInfoDispComboBoxItem selectedItem,
            OpeStatInfoSrchRsltBO opeStatInfoSrchRslt)
            throws ParserConfigurationException, SAXException,
            IOException, TransformerException {

        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();

        DocumentBuilder documentBuilder = dbf.newDocumentBuilder();
        Document document;
        if (opeStatInfoSrchRslt != null
                && opeStatInfoSrchRslt.getOpeStatInfoNum() > 0) {

            StringBuffer sb = new StringBuffer(TAG_START_OPERATION_INF);
            for (int i = 0; i < opeStatInfoSrchRslt.getOpeStatInfoNum(); i++) {
                String ope2 = opeStatInfoSrchRslt.getOpeStatInfo()[i].getOpe2();
                if (ope2 != null) {
                    sb.append(getOpe2Element(ope2));
                }
            }
            sb.append(TAG_END_OPERATION_INF);

            StringReader stringReader = new StringReader(sb.toString());

            try {
                InputSource inputSource = new InputSource(stringReader);
                inputSource.setEncoding(ENCODE_XML);
                // 運転状態情報２ をドキュメント化
                document = documentBuilder.parse(inputSource);
            } finally {
                if (stringReader != null) {
                    stringReader.close();
                }
            }
        } else {
            // root ノードを作成
            document = documentBuilder.newDocument();
        }
        // <OpeStatInfoDispPrint> 要素を作成
        Element elementOpeStatInfoDispPrint = document.createElement(ELEMENT_OPESTATINFDISP_PRINT);

        // <Header> 要素を作成
        Element elementHeader = document.createElement(ELEMENT_HEADER);
        // <OpeStatInfoDispPrint> 要素に <Header> 要素を追加
        elementOpeStatInfoDispPrint.appendChild(elementHeader);

        // <SitenNm> 要素を作成
        Element elementSitenNm = document.createElement(ELEMENT_SITEN_NM);
        if (bilEquipInfoSrchRslt.getSitenNm() != null) {
            // <SitenNm> 要素に「ブロック支店名称」テキストノードを追加
            // ex.<SitenNm>ブロック支店名称</SitenNm>
            elementSitenNm.appendChild(document.createTextNode(bilEquipInfoSrchRslt.getSitenNm()));
        }
        // <Header> 要素に <SitenNm> 要素を追加
        elementHeader.appendChild(elementSitenNm);

        // <EigyoNm> 要素を作成
        Element elementEigyoNm = document.createElement(ELEMENT_EIGYO_NM);
        if (bilEquipInfoSrchRslt.getEigyoNm() != null) {
            // <EigyoNm> 要素に「県域支店名称」テキストノードを追加
            elementEigyoNm.appendChild(document.createTextNode(bilEquipInfoSrchRslt.getEigyoNm()));
        }
        // <Header> 要素に <EigyoNm> 要素を追加
        elementHeader.appendChild(elementEigyoNm);

        // <ScNm> 要素を作成
        Element elementScNm = document.createElement(ELEMENT_SC_NM);
        if (bilEquipInfoSrchRslt.getScNm() != null) {
            // <ScNm> 要素に「サービスセンタ名称」テキストノードを追加
            elementScNm.appendChild(document.createTextNode(bilEquipInfoSrchRslt.getScNm()));
        }
        // <Header> 要素に <ScNm> 要素を追加
        elementHeader.appendChild(elementScNm);

        // <BillNm> 要素を作成
        Element elementBillNm = document.createElement(ELEMENT_BILL_NM);
        String billNm = OpeStatInfoDispCL.createBillText(bilEquipInfoSrchRslt);
        if (billNm != null) {
            // <BillNm> 要素に「ビルランク + ビル名称」テキストノードを追加
            elementBillNm.appendChild(document.createTextNode(billNm));
        }
        // <Header> 要素に <BillNm> 要素を追加
        elementHeader.appendChild(elementBillNm);

        // <BillKnm> 要素を作成
        Element elementBillKnm = document.createElement(ELEMENT_BILL_KNM);
        if (bilEquipInfoSrchRslt.getBillKnm() != null) {
            // <BillKnm> 要素に「ビル読み仮名」テキストノードを追加
            elementBillKnm.appendChild(document.createTextNode(bilEquipInfoSrchRslt.getBillKnm()));
        } else {
            elementBillKnm.appendChild(document.createTextNode("－"));
        }
        // <Header> 要素に <BillKnm> 要素を追加
        elementHeader.appendChild(elementBillKnm);

        // <SisnkaiNm> 要素を作成
        Element elementSisnkaiNm = document.createElement(ELEMENT_SISNKAI_NM);
        if (bilEquipInfoSrchRslt.getBilSisnkaiNm() != null) {
            // <SisnkaiNm> 要素に「資産管理会社名称」テキストノードを追加
            elementSisnkaiNm.appendChild(document.createTextNode(bilEquipInfoSrchRslt.getBilSisnkaiNm()));
        }
        // <Header> 要素に <SisnkaiNm> 要素を追加
        elementHeader.appendChild(elementSisnkaiNm);

        // <FloorNm> 要素を作成
        Element elementFloorNm = document.createElement(ELEMENT_FLOOR_NM);
        if (bilEquipInfoSrchRslt.getFloorNm() != null) {
            // <FloorNm> 要素に「設置フロア名称」テキストノードを追加
            elementFloorNm.appendChild(document.createTextNode(bilEquipInfoSrchRslt.getFloorNm()));
        }
        // <Header> 要素に <FloorNm> 要素を追加
        elementHeader.appendChild(elementFloorNm);

        // <EquipGoki> 要素を作成
        Element elementEquipGoki = document.createElement(ELEMENT_EQUIP_GOKI);
        String equipGoki = OpeStatInfoDispCL.createEquipGokiText(bilEquipInfoSrchRslt);
        //故障管理ID:0000051 追加行
        equipGoki = StringUtil.replace(equipGoki, "  ", "　");
        if (equipGoki != null) {
            // <EquipGoki> 要素に「監視装置名称(共有) + " " + 監視装置名称(固有) + " " + 号器」テキストノードを追加
            elementEquipGoki.appendChild(document.createTextNode(equipGoki));
        }
        // <Header> 要素に <EquipGoki> 要素を追加
        elementHeader.appendChild(elementEquipGoki);

        // <SisnkaiNm2> 要素を作成
        Element elementSisnkaiNm2 = document.createElement(ELEMENT_SISNKAI_NM2);
        if (bilEquipInfoSrchRslt.getEquipSisnkaiNm() != null) {
            // <SisnkaiNm2> 要素に「資産管理会社名称」テキストノードを追加
            elementSisnkaiNm2.appendChild(document.createTextNode(bilEquipInfoSrchRslt.getEquipSisnkaiNm()));
        }
        // <Header> 要素に <SisnkaiNm2> 要素を追加
        elementHeader.appendChild(elementSisnkaiNm2);

        // <SisnjgshNm> 要素を作成
        Element elementSisnjgshNm = document.createElement(ELEMENT_SISNJGSH_NM);
        if (bilEquipInfoSrchRslt.getEquipSisnjgshNm() != null) {
            // <SisnjgshNm> 要素に「資産管理事業所名称」テキストノードを追加
            elementSisnjgshNm.appendChild(document.createTextNode(bilEquipInfoSrchRslt.getEquipSisnjgshNm()));
        }
        // <Header> 要素に <SisnjgshNm> 要素を追加
        elementHeader.appendChild(elementSisnjgshNm);

        // <OpeStatInfoItem> 要素を作成
        Element elementOpeStatInfoItem = document.createElement(ELEMENT_OPESTATINFOITEM);
        if (selectedItem.getOpeStatInfoItem().getSknkomokuNm() != null) {
            // <OpeStatInfoItem> 要素に「運転状態情報項目」テキストノードを追加
            elementOpeStatInfoItem.appendChild(
                    document.createTextNode(selectedItem.getOpeStatInfoItem().getSknkomokuNm()));
        }
        // <Header> 要素に <OpeStatInfoItem> 要素を追加
        elementHeader.appendChild(elementOpeStatInfoItem);

        NodeList list = document.getChildNodes();

        for (int i = 0; i < list.getLength(); i++) {

            Node nodeOperationInf = list.item(i);

            if (nodeOperationInf.getNodeType() == Node.ELEMENT_NODE
                && ELEMENT_OPERATION_INF.equals(nodeOperationInf.getNodeName())) {
                // <OperationInf> 要素の場合

                NodeList nodeListForm = nodeOperationInf.getChildNodes();

                for (int j = 0; j < nodeListForm.getLength(); j++) {

                    Node nodeForm = nodeListForm.item(j);

                    if (nodeForm.getNodeType() == Node.ELEMENT_NODE
                        && ELEMENT_FORM.equals(nodeForm.getNodeName())) {
                        // <Form> 要素の場合

                        // <Form> 要素の Position 属性を変更
                        changeAttributePosition((Element) nodeForm);
                    }
                }

                //故障管理ID:0000051 追加開始
                // ページ制御用OperationInfを作成
                Element newOperationInf = document.createElement(ELEMENT_OPERATION_INF);
                // Page要素を作成
                Element page = document.createElement(ELEMENT_PAGE);
                // 現在の行数
                int line = PAGELINE - FIRSTPAGELINE;
                // 罫線フラグ
                boolean lineFlg = false;
                //故障管理ID:0000051 追加終了

                boolean first = true;
                for (int j = 0; j < nodeListForm.getLength(); j++) {

                    Node nodeForm = nodeListForm.item(j);

                    if (nodeForm.getNodeType() == Node.ELEMENT_NODE
                        && ELEMENT_FORM.equals(nodeForm.getNodeName())) {
                        // <Form> 要素の場合

                        // <Form> 要素に Length 属性を追加
                        addAttributeLength((Element) nodeForm);

                        // 形式１の場合、<Form> 要素を追加
                        // （<Block/> 要素(改行)、<Line/> 要素(罫線)を持つ）
                        if (isForm1((Element) nodeForm)) {

                            if (!first) {
                                //故障管理ID:0000051 修正開始
                                //Element elementBlock = document.createElement(ELEMENT_FORM);
                                //elementBlock.appendChild(document.createElement("Block"));
                                //nodeOperationInf.insertBefore(elementBlock, nodeForm);
                                //Element elementLine = document.createElement(ELEMENT_FORM);
                                //elementLine.appendChild(document.createElement("Line"));
                                //nodeOperationInf.insertBefore(elementLine, nodeForm);
                                //elementBlock = document.createElement(ELEMENT_FORM);
                                //elementBlock.appendChild(document.createElement("Block"));
                                //nodeOperationInf.insertBefore(elementBlock, nodeForm);

                                //nodeListForm = nodeOperationInf.getChildNodes();
                                //j += 4;
                                if (lineFlg) {
                                    if (++line > PAGELINE) {
                                        newOperationInf.appendChild(page);
                                        page = document.createElement(ELEMENT_PAGE);
                                        line = 1;
                                    }
                                    page.appendChild(document.createElement("Block"));
                                    if (++line > PAGELINE) {
                                        newOperationInf.appendChild(page);
                                        page = document.createElement(ELEMENT_PAGE);
                                        line = 1;
                                    }
                                    page.appendChild(document.createElement("Line"));
                                    if (++line > PAGELINE) {
                                        newOperationInf.appendChild(page);
                                        page = document.createElement(ELEMENT_PAGE);
                                        line = 1;
                                    }
                                    page.appendChild(document.createElement("Block"));
                                    lineFlg = false;
                                } else {
                                    lineFlg = true;
                                }
                                //故障管理ID:0000051 修正終了
                            } else {
                                first = false;
                                //故障管理ID:0000051 削除行
                                //j += 1;
                            }
                        //故障管理ID:0000051 追加開始
                        } else {
                            lineFlg = true;
                        //故障管理ID:0000051 追加終了
                        }

                        //故障管理ID:0000051 追加開始
                        if (++line > PAGELINE) {
                            newOperationInf.appendChild(page);
                            page = document.createElement(ELEMENT_PAGE);
                            line = 1;
                        }
                        page.appendChild(nodeForm.cloneNode(true));
                        //故障管理ID:0000051 追加終了

                    }
                }

                //故障管理ID:0000051 修正開始
                //// <OpeStatInfoDispPrint> 要素に <OperationInf> 要素を追加
                //elementOpeStatInfoDispPrint.appendChild(nodeOperationInf.cloneNode(true));
                newOperationInf.appendChild(page);
                elementOpeStatInfoDispPrint.appendChild(newOperationInf);
                //故障管理ID:0000051 修正終了
            }
        }

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {

            TransformerFactory tfactory = TransformerFactory.newInstance();
            Transformer transformer = tfactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.ENCODING, ENCODE_XML);

            transformer.transform(new DOMSource(elementOpeStatInfoDispPrint),
                new StreamResult(out));
            return out.toString();

        } finally {
            if (out != null) {
                try {
                    out.close();
                } catch (IOException e) {
                }
            }
        }
    }


    /**
     * <p>[概 要] Form 要素の Position 属性を変更します。</p>
     * <p>[詳 細] 全角文字数に対応させる為、 Position の属性値を2倍に変更します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param elementForm Form 要素
     */
    private static void changeAttributePosition(Element elementForm) {

        NodeList nodeListForm = elementForm.getChildNodes();
        int length = nodeListForm.getLength();
        for (int i = 0; i < length; i++) {
            Node node = nodeListForm.item(i);
            if (node.getNodeType() == Node.ELEMENT_NODE) {
                //故障管理ID:0000188 削除開始
                //NodeList nodeList = node.getChildNodes();
                //int length2 = nodeList.getLength();
                //for (int j = 0; j < length2; j++) {
                //    Node node2 = nodeList.item(j);
                //    if (node2.getNodeType() == Node.TEXT_NODE) {
                //故障管理ID:0000188 削除終了

                        String position = ((Element) node).getAttribute(ATTRIBUTE_POSITION);
                        int multiPosition = (Integer.parseInt(position) - 1) * 2 + 1;
                        ((Element) node).setAttribute(ATTRIBUTE_POSITION, Integer.toString(multiPosition));

                //故障管理ID:0000188 削除開始
                //        break;
                //    }
                //}
                //故障管理ID:0000188 削除終了
            }
        }
    }


    /**
     * <p>[概 要] Form 要素の各子属性に Length 属性を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param elementForm Form 要素
     */
    private static void addAttributeLength(Element elementForm) {

        NodeList nodeListForm = elementForm.getChildNodes();
        int length = nodeListForm.getLength();
        for (int i = 0; i < length; i++) {
            Node node = nodeListForm.item(i);
            if (node.getNodeType() == Node.ELEMENT_NODE) {
                NodeList nodeList = node.getChildNodes();
                int length2 = nodeList.getLength();
                for (int j = 0; j < length2; j++) {
                    Node node2 = nodeList.item(j);
                    if (node2.getNodeType() == Node.TEXT_NODE) {
                        String value = node2.getNodeValue();
                        int bytelength;
                        try {
                            bytelength = value.getBytes(ENCODE_LENGTH).length;
                        } catch (UnsupportedEncodingException e) {
                            bytelength = value.getBytes().length;
                        }
                        ((Element) node).setAttribute(ATTRIBUTE_LENGTH,
                            String.valueOf(bytelength));
                        break;
                    }
                }
                //故障管理ID:0000188 追加開始
                if ("".equals(((Element) node).getAttribute(ATTRIBUTE_LENGTH))) {
                    ((Element) node).setAttribute(ATTRIBUTE_LENGTH, "0");
                }
                //故障管理ID:0000188 追加終了
            }
        }
    }


    /**
     * <p>[概 要] 形式１かどうか判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param elementForm Form 要素
     * @return 形式１の場合、true
     */
    private static boolean isForm1(Element elementForm) {

        String attribute = elementForm.getAttribute("No");

        return attribute.equals("1");
    }


    /**
     * <p>[概 要] 運転状態情報２から Form 要素を取得し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ope2 運転状態情報２
     * @return 運転状態情報２
     */
    private static String getOpe2Element(String ope2) {

        String element;
        int startIndex = ope2.indexOf(TAG_START_OPERATION_INF);
        int endIndex = ope2.indexOf(TAG_END_OPERATION_INF);

        element = ope2.substring(startIndex + TAG_START_OPERATION_INF.length(),
                                endIndex);

        return element;
    }

}

/*
 * $Log: OpeStatInfoDispXMLHelper.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */