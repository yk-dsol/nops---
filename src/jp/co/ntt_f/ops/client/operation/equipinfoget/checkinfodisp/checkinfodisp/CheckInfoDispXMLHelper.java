package jp.co.ntt_f.ops.client.operation.equipinfoget.checkinfodisp.checkinfodisp;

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
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.SubordntCheckInfo;

import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;


/**
 * <p>[概 要] 診断エンティティ「診断２」のノードを診断情報表示機能の
 *            帳票を行う時の XML への変換を行うクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>[履 歴] 2007/01/23 v2_2-22 変更</p>
 * <p>[履 歴] 2007/02/07 CW22-5001 SI 修正</p>
 * <p>[履 歴] 2007/02/22 CW22-0041 SI 修正</p>
 * <p>[履 歴] 2010/12/03 v4-02 対応</p>
 * <p>Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆 初版
 * @author 2007/01/23 野崎 啓史 v2_2-22 変更
 * @author 2007/02/07 野崎 啓史 CW22-5001 SI バグ修正
 * @author 2007/02/22 野崎 啓史 CW22-0041 SI 修正
 * @author 2010/12/03 宋   正訓 v4-02 対応
 */
public final class CheckInfoDispXMLHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoDispXMLHelper.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
     * CheckInfoDispPrint 要素です。
     */
    public static final String ELEMENT_CHECK_INF_DISP_PRINT = "CheckInfoDispPrint";

    /**
     * OperationInf 要素です。
     */
    public static final String ELEMENT_OPERATION_INF = "OperationInf";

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

    //v2_2-22 追加開始
    /**
     * CheckInfoUnit 要素です。
     */
    public static final String ELEMENT_CHECK_INFO_UNIT = "CheckInfoUnit";
    //v2_2-22 追加終了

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

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private CheckInfoDispXMLHelper() {

    }

    //v2_2-22 削除開始
    ///**
    // * <p>[概 要] 診断エンティティ「診断２」のノードを診断情報表示機能の帳票を行う時の XML への変換を行います。</p>
    // * <p>[詳 細] 診断２スキーマ
    // * <pre>
    // * root
    // *  ┗OperationInf
    // *     ┣Form @No="1" *
    // *     ┃ ┗Time @Color @Position
    // *     ┣Form @No="2" *
    // *     ┃ ┗Detail @Color @Position
    // *     ┣Form @No="3" *
    // *     ┃ ┣Detail @Color @Position
    // *     ┃ ┗Unusual @Color @Position
    // *     ┣Form @No="4" *
    // *     ┃ ┗Detail @Color @Position
    // *     ┗Form @No="5" *
    // *        ┣Detail @Color @Position
    // *        ┣Unusual @Color @Position
    // *        ┗Time @Color @Position
    // * </pre>
    // * <br>
    // * 診断情報表示帳票スキーマ
    // * <pre>
    // * root
    // *  ┗CheckInfoDispPrint
    // *      ┣Header
    // *      ┃ ┣SitenNm
    // *      ┃ ┣EigyoNm
    // *      ┃ ┣ScNm
    // *      ┃ ┣SisnkaiNm
    // *      ┃ ┣BillNm
    // *      ┃ ┣BillKnm
    // *      ┃ ┣FloorNm
    // *      ┃ ┣EquipGoki
    // *      ┃ ┣SisnkaiNm2
    // *      ┃ ┗SisnjgshNm
    // *      ┗OperationInf ?
    // *         ┣Form @No="1" *
    // *         ┃ ┗Time @Color @Length @Position
    // *         ┣Form @No="2" *
    // *         ┃ ┗Detail @Color @Length @Position
    // *         ┣Form @No="3" *
    // *         ┃ ┣Detail @Color @Length @Position
    // *         ┃ ┗Unusual @Color @Length @Position
    // *         ┣Form @No="4" *
    // *         ┃ ┗Detail @Color @Length @Position
    // *         ┗Form @No="5" *
    // *            ┣Detail @Color @Length @Position
    // *            ┣Unusual @Color @Length @Position
    // *            ┗Time @Color @Length @Position
    // * </pre>
    // * </p>
    // * <p>[備 考] 特にありません。</p>
    // * @param cidcbi コンボボックスアイテム
    // * @return 診断情報表示機能の帳票を行う時の XML
    // * @throws ParserConfigurationException XMLのスキーマが例外の場合
    // * @throws SAXException SAX 例外の場合
    // * @throws IOException IO例外の場合
    // * @throws TransformerException 変換例外の場合
    // */
    //public static String toCheckInfoDispXML(CheckInfoDispComboBoxItem cidcbi) throws ParserConfigurationException,
    //    SAXException, IOException, TransformerException {

    //    SubordntCheckInfo subordntCheckInfo = null;

    //    if (cidcbi.getSubordntCheckInfo() != null) {
    //        subordntCheckInfo = cidcbi.getSubordntCheckInfo();
    //    }
    //    DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();

    //    DocumentBuilder documentBuilder = dbf.newDocumentBuilder();
    //    Document sindan2;

    //    if (cidcbi != null) {
    //        String[] shindanTemp = cidcbi.getShindan2();
    //        StringBuffer sb = new StringBuffer(TAG_START_OPERATION_INF);
    //        for (int i = 0; i < shindanTemp.length; i++) {
    //            sb.append(getFormElement(shindanTemp[i]));
    //        }
    //        sb.append(TAG_END_OPERATION_INF);

    //        StringReader stringReader = new StringReader(sb.toString());

    //        try {
    //            InputSource inputSource = new InputSource(stringReader);
    //            inputSource.setEncoding(ENCODE_XML);
    //            // 診断２ をドキュメント化
    //            sindan2 = documentBuilder.parse(inputSource);
    //        } finally {
    //            if (stringReader != null) {
    //                stringReader.close();
    //            }
    //        }
    //    } else {
    //        // root ノードを作成
    //        sindan2 = documentBuilder.newDocument();
    //    }
    //    // <CheckInfoDispPrint> 要素を作成
    //    Element elementCheckInfoDispPrint = sindan2
    //        .createElement(ELEMENT_CHECK_INF_DISP_PRINT);

    //    // <Header> 要素を作成
    //    Element elementHeader = sindan2.createElement(ELEMENT_HEADER);
    //    // <CheckInfoDispPrint> 要素に <Header> 要素を追加
    //    elementCheckInfoDispPrint.appendChild(elementHeader);

    //    // <SitenNm> 要素を作成
    //    Element elementSitenNm = sindan2.createElement(ELEMENT_SITEN_NM);
    //    if (subordntCheckInfo != null && subordntCheckInfo.getSitenNm() != null) {
    //        // <SitenNm> 要素に「ブロック支店名称」テキストノードを追加
    //        // ex.<SitenNm>ブロック支店名称</SitenNm>
    //        elementSitenNm
    //            .appendChild(sindan2.createTextNode(subordntCheckInfo.getSitenNm()));
    //    }
    //    // <Header> 要素に <SitenNm> 要素を追加
    //    elementHeader.appendChild(elementSitenNm);

    //    // <EigyoNm> 要素を作成
    //    Element elementEigyoNm = sindan2.createElement(ELEMENT_EIGYO_NM);
    //    if (subordntCheckInfo != null && subordntCheckInfo.getEigyoNm() != null) {
    //        // <EigyoNm> 要素に「県域支店名称」テキストノードを追加
    //        elementEigyoNm
    //            .appendChild(sindan2.createTextNode(subordntCheckInfo.getEigyoNm()));
    //    }
    //    // <Header> 要素に <EigyoNm> 要素を追加
    //    elementHeader.appendChild(elementEigyoNm);

    //    // <ScNm> 要素を作成
    //    Element elementScNm = sindan2.createElement(ELEMENT_SC_NM);
    //    if (subordntCheckInfo != null && subordntCheckInfo.getScNm() != null) {
    //        // <ScNm> 要素に「サービスセンタ名称」テキストノードを追加
    //        elementScNm.appendChild(sindan2.createTextNode(subordntCheckInfo.getScNm()));
    //    }
    //    // <Header> 要素に <ScNm> 要素を追加
    //    elementHeader.appendChild(elementScNm);

    //    // <SisnkaiNm> 要素を作成
    //    Element elementSisnkaiNm = sindan2.createElement(ELEMENT_SISNKAI_NM);
    //    if (subordntCheckInfo != null && subordntCheckInfo.getSisnkaiNm() != null) {
    //        // <SisnkaiNm> 要素に「資産管理会社名称」テキストノードを追加
    //        elementSisnkaiNm.appendChild(sindan2.createTextNode(subordntCheckInfo
    //            .getSisnkaiNm()));
    //    }
    //    // <Header> 要素に <SisnkaiNm> 要素を追加
    //    elementHeader.appendChild(elementSisnkaiNm);

    //    // <BillNm> 要素を作成
    //    Element elementBillNm = sindan2.createElement(ELEMENT_BILL_NM);

    //    String billNm = CheckInfoDispCL.createBillText(subordntCheckInfo.getBlrankCd(), subordntCheckInfo
    //        .getBlrankMark(), subordntCheckInfo.getBillNm());
    //    // <BillNm> 要素に「ビルランク + ビル名称」テキストノードを追加
    //    elementBillNm.appendChild(sindan2.createTextNode(billNm));
    //    // <Header> 要素に <BillNm> 要素を追加
    //    elementHeader.appendChild(elementBillNm);

    //    // <BillKnm> 要素を作成
    //    Element elementBillKnm = sindan2.createElement(ELEMENT_BILL_KNM);
    //    if (subordntCheckInfo != null && subordntCheckInfo.getBillKnm() == null) {
    //        elementBillKnm.appendChild(sindan2
    //            .createTextNode("－"));
    //    } else {
    //        // <BillKnm> 要素に「ビル読み仮名」テキストノードを追加
    //        elementBillKnm
    //            .appendChild(sindan2.createTextNode(subordntCheckInfo.getBillKnm()));
    //    }
    //    // <Header> 要素に <BillKnm> 要素を追加
    //    elementHeader.appendChild(elementBillKnm);

    //    // <FloorNm> 要素を作成
    //    Element elementFloorNm = sindan2.createElement(ELEMENT_FLOOR_NM);
    //    if (subordntCheckInfo != null && subordntCheckInfo.getFloorNm() != null) {
    //        // <FloorNm> 要素に「設置フロア名称」テキストノードを追加
    //        elementFloorNm.appendChild(sindan2.createTextNode(subordntCheckInfo.getFloorNm()));
    //    }
    //    // <Header> 要素に <FloorNm> 要素を追加
    //    elementHeader.appendChild(elementFloorNm);

    //    // <EquipGoki> 要素を作成
    //    Element elementEquipGoki = sindan2.createElement(ELEMENT_EQUIP_GOKI);
    //    if (cidcbi != null && cidcbi.toString() != null) {
    //        String equipGoki = StringUtil.replace(cidcbi.toString(), "  ",
    //            "　");
    //        // <EquipGoki> 要素に「監視装置名称(共有) + " " + 監視装置名称(固有) + " " + 号器」テキストノードを追加
    //        elementEquipGoki.appendChild(sindan2.createTextNode(equipGoki));
    //    }
    //    // <Header> 要素に <EquipGoki> 要素を追加
    //    elementHeader.appendChild(elementEquipGoki);

    //    // <SisnkaiNm2> 要素を作成
    //    Element elementSisnkaiNm2 = sindan2.createElement(ELEMENT_SISNKAI_NM2);
    //    if (subordntCheckInfo != null && subordntCheckInfo.getSisnkaiNm() != null) {
    //        // <SisnkaiNm2> 要素に「資産管理会社名称」テキストノードを追加
    //        elementSisnkaiNm2.appendChild(sindan2.createTextNode(subordntCheckInfo.getSisnkaiNm()));
    //    }
    //    // <Header> 要素に <SisnkaiNm2> 要素を追加
    //    elementHeader.appendChild(elementSisnkaiNm2);

    //    // <SisnjgshNm> 要素を作成
    //    Element elementSisnjgshNm = sindan2.createElement(ELEMENT_SISNJGSH_NM);
    //    if (subordntCheckInfo != null && subordntCheckInfo.getSisnjgshNm() != null) {
    //        // <SisnjgshNm> 要素に「資産管理事業所名称」テキストノードを追加
    //        elementSisnjgshNm.appendChild(sindan2.createTextNode(subordntCheckInfo.getSisnjgshNm()));
    //    }
    //    // <Header> 要素に <SisnjgshNm> 要素を追加
    //    elementHeader.appendChild(elementSisnjgshNm);

    //    NodeList list = sindan2.getChildNodes();

    //    for (int i = 0; i < list.getLength(); i++) {

    //        Node nodeOperationInf = list.item(i);

    //        if (nodeOperationInf.getNodeType() == Node.ELEMENT_NODE
    //            && ELEMENT_OPERATION_INF.equals(nodeOperationInf.getNodeName())) {
    //            // <OperationInf> 要素の場合

    //            NodeList nodeListForm = nodeOperationInf.getChildNodes();
    //            for (int j = 0; j < nodeListForm.getLength(); j++) {

    //                Node nodeForm = nodeListForm.item(j);

    //                if (nodeForm.getNodeType() == Node.ELEMENT_NODE
    //                    && ELEMENT_FORM.equals(nodeForm.getNodeName())) {
    //                    // <Form> 要素の場合

    //                    // <Form> 要素の各子属性を変更
    //                    changeAttribute((Element) nodeForm);
    //                }
    //            }

    //            // <CheckInfoDispPrint> 要素に <OperationInf> 要素を追加
    //            elementCheckInfoDispPrint.appendChild(nodeOperationInf.cloneNode(true));
    //        }
    //    }

    //    ByteArrayOutputStream out = new ByteArrayOutputStream();
    //    try {

    //        TransformerFactory tfactory = TransformerFactory.newInstance();
    //        Transformer transformer = tfactory.newTransformer();
    //        transformer.setOutputProperty(OutputKeys.ENCODING, ENCODE_XML);

    //        transformer.transform(new DOMSource(elementCheckInfoDispPrint),
    //            new StreamResult(out));
    //        return out.toString();

    //    } finally {
    //        if (out != null) {
    //            try {
    //                out.close();
    //            } catch (IOException e) {
    //            }
    //        }
    //    }
    //}
    //v2_2-22 削除終了

    /**
     * <p>[概 要] 診断エンティティ「診断２」のノードを診断情報表示機能の帳票を行う時の XML への変換を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/2/21 CW22-0041 SI 追加</p>
     * @param subInfo 従属診断情報
     * @param cp 診断情報表示画面受け取りパラメータ
     * @param equipGokiText 設備･号機テキストフィールド
     * @param item 選択アイテム
     * @return 診断情報表示機能の帳票を行う時の XML
     * @throws ParserConfigurationException XMLのスキーマが例外の場合
     * @throws SAXException SAX 例外の場合
     * @throws IOException IO例外の場合
     * @throws TransformerException 変換例外の場合
     */
    public static String toCheckInfoDispXML(SubordntCheckInfo[] subInfo, ICheckInfoDispCP cp,
            String equipGokiText, CheckInfoDispComboBoxItem item)
    throws ParserConfigurationException, SAXException, IOException, TransformerException {
        String printXml = null;

        if (CheckInfoDispCL.ALL_SELECT.equals(item.getSubordntCheckInfo().getSotNm1())) {
            printXml = changeAllInfo(subInfo, cp, equipGokiText);
        } else {
            printXml = changeUnitInfo(item.getSubordntCheckInfo(), item.getShindan2(),
                    cp, equipGokiText, item.toString(), true);
        }

        return insertPageBreak(printXml);
    }

    /**
     * <p>[概 要] 「すべて」選択時の XML 変換処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/26 v2_2-22 追加</p>
     * @param subInfo 従属診断情報
     * @param cp 診断情報表示画面受け取りパラメータ
     * @param equipGokiText 設備･号機テキストフィールド
     * @return 診断情報表示機能の帳票を行う時の XML
     * @throws ParserConfigurationException XMLのスキーマが例外の場合
     * @throws SAXException SAX 例外の場合
     * @throws IOException IO例外の場合
     * @throws TransformerException 変換例外の場合
     */
    //CW22-0041SI 修正行
    //public static String toCheckInfoDispXML(SubordntCheckInfo[] subInfo, ICheckInfoDispCP cp, String equipGokiText)
    private static String changeAllInfo(SubordntCheckInfo[] subInfo, ICheckInfoDispCP cp, String equipGokiText)
    throws ParserConfigurationException, SAXException, IOException, TransformerException {

        if (subInfo == null) {
            //CW22-0041SI 修正行
            //return toCheckInfoDispXML(cp, equipGokiText, CheckInfoDispCL.ALL_SELECT);
            return blankXML(cp, equipGokiText, CheckInfoDispCL.ALL_SELECT);
        }

        // 返却用XML
        StringBuffer xml = new StringBuffer();

        for (int i = 0; subInfo.length > i; i++) {

            SubordntCheckInfo item = subInfo[i];
            //CW22-5001SI 追加開始
            if (item.getSindan2() == null) {
                continue;
            }
            //CW22-5001SI 追加終了
            String[] sindan2 = new String[]{item.getSindan2()};

            if (xml.length() == 0) {
                //CW22-0041SI 修正行
                //xml.append(toCheckInfoDispXML(item, sindan2, cp, equipGokiText, CheckInfoDispCL.ALL_SELECT, true));
                xml.append(changeUnitInfo(item, sindan2, cp, equipGokiText, CheckInfoDispCL.ALL_SELECT, true));
            } else {
                xml.insert((xml.length() - ELEMENT_CHECK_INF_DISP_PRINT.length() - 3 - TAG_END_OPERATION_INF.length()),
                        //CW22-0041SI 修正行
                        //getFormElement(toCheckInfoDispXML(item, sindan2, cp, equipGokiText,
                        getFormElement(changeUnitInfo(item, sindan2, cp, equipGokiText,
                                CheckInfoDispCL.ALL_SELECT, false)));
            }
        }

        //CW22-5001SI 追加開始
        if (xml.length() == 0) {
            //CW22-0041SI 修正行
            //return toCheckInfoDispXML(cp, equipGokiText, CheckInfoDispCL.ALL_SELECT);
            return blankXML(cp, equipGokiText, CheckInfoDispCL.ALL_SELECT);
        }

        //CW22-5001SI 追加終了
        return xml.toString();
    }

    /**
     * <p>[概 要] 診断エンティティ「診断２」のノードを診断情報表示機能の帳票を行う時の XML への変換を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/26 v2_2-22 追加</p>
     * @param subInfo 従属診断情報
     * @param shindanTemp 診断２
     * @param cp 診断情報表示画面受け取りパラメータ
     * @param equipGokiText 設備･号機テキストフィールド
     * @param checkInfoUnit 診断情報単位
     * @param isHead 先頭フラグ
     * @return 診断情報表示機能の帳票を行う時の XML
     * @throws ParserConfigurationException XMLのスキーマが例外の場合
     * @throws SAXException SAX 例外の場合
     * @throws IOException IO例外の場合
     * @throws TransformerException 変換例外の場合
     */
    //CW22-0041SI 修正行
    //public static String toCheckInfoDispXML(SubordntCheckInfo subInfo, String[] shindanTemp,
    private static String changeUnitInfo(SubordntCheckInfo subInfo, String[] shindanTemp,
            ICheckInfoDispCP cp, String equipGokiText, String checkInfoUnit, boolean isHead)
    throws ParserConfigurationException, SAXException, IOException, TransformerException {

        if (subInfo == null) {
            //CW22-0041SI 修正行
            //return toCheckInfoDispXML(cp, equipGokiText, CheckInfoDispCL.ALL_SELECT);
            return blankXML(cp, equipGokiText, CheckInfoDispCL.ALL_SELECT);
        }

        // 装置名称（共有） + 号機
        String sotNm1 = createSotNm1(subInfo.getSotNm1(), subInfo.getGoki());
        // 装置名称（個別）
        String sotNm2 = null;

        if (sotNm1 == null) {
            sotNm1 = "？？？？？？？？？？？？？？？ ????";
            sotNm2 = "？？？？？？？？？？？？？？？";
        } else {
            sotNm2 = subInfo.getSotNm2();
            if (sotNm2 == null) {
                sotNm2 = "－";
            }
        }

        // 診断２ドキュメントの作成
        Document sindan2;

        // 返却用XML
        StringBuffer xml = new StringBuffer();

        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        DocumentBuilder documentBuilder = dbf.newDocumentBuilder();

        for (int k = 0; k < shindanTemp.length; k++) {

            // 診断２ドキュメントを作成
            // <OperationInf><Form>*n</OperationInf>
            StringBuffer sb = new StringBuffer(TAG_START_OPERATION_INF);
            sb.append(getFormElement(shindanTemp[k]));
            sb.append(TAG_END_OPERATION_INF);
            StringReader stringReader = new StringReader(sb.toString());
            try {
                InputSource inputSource = new InputSource(stringReader);
                inputSource.setEncoding(ENCODE_XML);
                sindan2 = documentBuilder.parse(inputSource);
            } finally {
                if (stringReader != null) {
                    stringReader.close();
                }
            }

            NodeList list = sindan2.getChildNodes();

            for (int i = 0; i < list.getLength(); i++) {

                Node nodeOperationInf = list.item(i);

                if (nodeOperationInf.getNodeType() == Node.ELEMENT_NODE
                    && ELEMENT_OPERATION_INF.equals(nodeOperationInf.getNodeName())) {
                    // <OperationInf> 要素の場合

                    //CW22-0041SI 削除行
                    //boolean flg = false;

                    NodeList nodeListForm = nodeOperationInf.getChildNodes();
                    for (int j = 0; j < nodeListForm.getLength(); j++) {

                        Node nodeForm = nodeListForm.item(j);

                        if (nodeForm.getNodeType() == Node.ELEMENT_NODE
                            && ELEMENT_FORM.equals(nodeForm.getNodeName())) {
                            // <Form> 要素の場合

                            // 形式1の場合
                            String formNo = ((Element)nodeForm).getAttribute("No");
                            //CW22-0041SI 修正行
                            //if (!flg && "1".equals(formNo)) {
                            if ("1".equals(formNo)) {
                                //子要素を生成
                                Element form1 = sindan2.createElement("Form");

                                form1.appendChild(createDetailNode(sindan2, sotNm2));
                                Attr attrNo = sindan2.createAttribute("No");
                                attrNo.setValue("1");
                                form1.setAttributeNode(attrNo);

                                // 形式１の後に形式１の監視装置名称（個別）を追加する
                                Node form1NextNode = nodeForm.getNextSibling();
                                if (form1NextNode != null) {
                                    nodeOperationInf.insertBefore(form1, form1NextNode);
                                } else {
                                    nodeOperationInf.appendChild(form1);
                                }

                                // 形式１の先頭に監視装置名称（共通）を追加する
                                nodeForm.insertBefore(createDetailNode(sindan2, sotNm1), nodeForm.getFirstChild());
                                //CW22-0041SI 削除行
                                //flg = true;
                                j++;

                                if (!isHead) {
                                    // 二件目以降の場合、ライン要素を作成
                                    //CW22-0041SI 修正開始
                                    //nodeForm.appendChild(sindan2.createElement("Line"));
                                    nodeOperationInf.insertBefore(sindan2.createElement("Block"), nodeForm);
                                    nodeOperationInf.insertBefore(sindan2.createElement("Line"), nodeForm);
                                    nodeOperationInf.insertBefore(sindan2.createElement("Block"), nodeForm);

                                    nodeListForm = nodeOperationInf.getChildNodes();
                                    j += 3;
                                    //CW22-0041SI 修正終了
                                }
                            }

                            // <Form> 要素の各子属性を変更
                            changeAttribute((Element) nodeForm);
                        }
                    }

                    // <CheckInfoDispPrint> 要素を作成
                    Element elementCheckInfoDispPrint = sindan2.createElement(ELEMENT_CHECK_INF_DISP_PRINT);

                    if (isHead) {
                        // <CheckInfoDispPrint> 要素に <Header> 要素を追加
                        elementCheckInfoDispPrint.appendChild(createHeader(checkInfoUnit, sindan2, cp, equipGokiText));
                    }

                    // <CheckInfoDispPrint> 要素に <OperationInf> 要素を追加
                    elementCheckInfoDispPrint.appendChild(nodeOperationInf.cloneNode(true));

                    ByteArrayOutputStream out = new ByteArrayOutputStream();
                    try {

                        TransformerFactory tfactory = TransformerFactory.newInstance();
                        Transformer transformer = tfactory.newTransformer();
                        transformer.setOutputProperty(OutputKeys.ENCODING, ENCODE_XML);

                        transformer.transform(new DOMSource(elementCheckInfoDispPrint),
                            new StreamResult(out));

                        if (xml.length() == 0) {
                            xml.append(out.toString());
                            isHead = false;
                        } else {
                            xml.insert((xml.length() - ELEMENT_CHECK_INF_DISP_PRINT.length() - 3
                                    - TAG_END_OPERATION_INF.length()), getFormElement(out.toString()));
                        }

                    } finally {
                        if (out != null) {
                            try {
                                out.close();
                            } catch (IOException e) {
                            }
                        }
                    }
                }
            }
        }

        //CW22-5001SI 追加開始
        if (xml.length() == 0) {
            //CW22-0041SI 修正行
            //return toCheckInfoDispXML(cp, equipGokiText, checkInfoUnit);
            return blankXML(cp, equipGokiText, checkInfoUnit);
        }
        //CW22-5001SI 追加終了

        return xml.toString();
    }

    /**
     * <p>[概 要] 従属診断情報が未設定の場合の診断情報表示機能の帳票を行う時の XML への変換を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/26 v2_2-22 追加</p>
     * @param cp 診断情報表示画面受け取りパラメータ
     * @param equipGokiText 設備･号機テキストフィールド
     * @param checkInfoUnit 診断情報単位
     * @return 診断情報表示機能の帳票を行う時の XML
     * @throws ParserConfigurationException XMLのスキーマが例外の場合
     * @throws SAXException SAX 例外の場合
     * @throws IOException IO例外の場合
     * @throws TransformerException 変換例外の場合
     */
    //CW22-0041SI 修正行
    //public static String toCheckInfoDispXML(ICheckInfoDispCP cp, String equipGokiText, String checkInfoUnit)
    private static String blankXML(ICheckInfoDispCP cp, String equipGokiText, String checkInfoUnit)
    throws ParserConfigurationException, SAXException, IOException, TransformerException {

        // 診断２ドキュメントの作成
        Document sindan2;

        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        DocumentBuilder documentBuilder = dbf.newDocumentBuilder();

        sindan2 = documentBuilder.newDocument();

        // <CheckInfoDispPrint> 要素を作成
        Element elementCheckInfoDispPrint = sindan2
            .createElement(ELEMENT_CHECK_INF_DISP_PRINT);

        // <CheckInfoDispPrint> 要素に <Header> 要素を追加
        elementCheckInfoDispPrint.appendChild(createHeader(checkInfoUnit, sindan2, cp, equipGokiText));

        //CW22-5001SI 追加開始
        // <CheckInfoDispPrint> 要素に <OperationInf> 要素を追加
        elementCheckInfoDispPrint.appendChild(sindan2.createElement(ELEMENT_OPERATION_INF));
        //CW22-5001SI 追加終了

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {

            TransformerFactory tfactory = TransformerFactory.newInstance();
            Transformer transformer = tfactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.ENCODING, ENCODE_XML);

            transformer.transform(new DOMSource(elementCheckInfoDispPrint),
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
     * <p>[概 要] <Header> 要素を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/26 v2_2-22 追加</p>
     * @param checkInfoUnit 診断情報単位
     * @param doc ドキュメント
     * @param cp 診断情報表示画面受け取りパラメータ
     * @param equipGokiText 設備･号機テキストフィールド
     * @return elementHeader 作成したHeader
     */
    private static Element createHeader(String checkInfoUnit,
            Document doc, ICheckInfoDispCP cp, String equipGokiText) {

        // <Header> 要素を作成
        Element elementHeader = doc.createElement(ELEMENT_HEADER);

        // <SitenNm> 要素を作成
        Element elementSitenNm = doc.createElement(ELEMENT_SITEN_NM);
        if (cp != null && cp.getSitenNm() != null) {
            // <SitenNm> 要素に「ブロック支店名称」テキストノードを追加
            // ex.<SitenNm>ブロック支店名称</SitenNm>
            elementSitenNm
                .appendChild(doc.createTextNode(cp.getSitenNm()));
        }
        // <Header> 要素に <SitenNm> 要素を追加
        elementHeader.appendChild(elementSitenNm);

        // <EigyoNm> 要素を作成
        Element elementEigyoNm = doc.createElement(ELEMENT_EIGYO_NM);
        if (cp != null && cp.getEigyoNm() != null) {
            // <EigyoNm> 要素に「県域支店名称」テキストノードを追加
            elementEigyoNm
                .appendChild(doc.createTextNode(cp.getEigyoNm()));
        }
        // <Header> 要素に <EigyoNm> 要素を追加
        elementHeader.appendChild(elementEigyoNm);

        // <ScNm> 要素を作成
        Element elementScNm = doc.createElement(ELEMENT_SC_NM);
        if (cp != null && cp.getScNm() != null) {
            // <ScNm> 要素に「サービスセンタ名称」テキストノードを追加
            elementScNm.appendChild(doc.createTextNode(cp.getScNm()));
        }
        // <Header> 要素に <ScNm> 要素を追加
        elementHeader.appendChild(elementScNm);

        // <SisnkaiNm> 要素を作成
        Element elementSisnkaiNm = doc.createElement(ELEMENT_SISNKAI_NM);
        if (cp != null && cp.getSisnkaiNm() != null) {
            // <SisnkaiNm> 要素に「資産管理会社名称」テキストノードを追加
            elementSisnkaiNm.appendChild(doc.createTextNode(cp
                .getSisnkaiNm()));
        }
        // <Header> 要素に <SisnkaiNm> 要素を追加
        elementHeader.appendChild(elementSisnkaiNm);

        // <BillNm> 要素を作成
        Element elementBillNm = doc.createElement(ELEMENT_BILL_NM);

        String billNm = CheckInfoDispCL.createBillText(cp.getBlrankCd(), cp
            .getBlrankNm(), cp.getBillNm());
        // <BillNm> 要素に「ビルランク + ビル名称」テキストノードを追加
        elementBillNm.appendChild(doc.createTextNode(billNm));
        // <Header> 要素に <BillNm> 要素を追加
        elementHeader.appendChild(elementBillNm);

        // <BillKnm> 要素を作成
        Element elementBillKnm = doc.createElement(ELEMENT_BILL_KNM);
        if (cp != null && cp.getBillKnm() == null) {
            elementBillKnm.appendChild(doc
                .createTextNode("－"));
        } else {
            // <BillKnm> 要素に「ビル読み仮名」テキストノードを追加
            elementBillKnm
                .appendChild(doc.createTextNode(cp.getBillKnm()));
        }
        // <Header> 要素に <BillKnm> 要素を追加
        elementHeader.appendChild(elementBillKnm);

        // <FloorNm> 要素を作成
        Element elementFloorNm = doc.createElement(ELEMENT_FLOOR_NM);
        if (cp != null && cp.getFloorNm() != null) {
            // <FloorNm> 要素に「設置フロア名称」テキストノードを追加
            elementFloorNm.appendChild(doc.createTextNode(cp.getFloorNm()));
        }
        // <Header> 要素に <FloorNm> 要素を追加
        elementHeader.appendChild(elementFloorNm);

        // <EquipGoki> 要素を作成
        Element elementEquipGoki = doc.createElement(ELEMENT_EQUIP_GOKI);
        if (equipGokiText != null) {
            String equipGoki = StringUtil.replace(equipGokiText, "  ", "　");
            // <EquipGoki> 要素に「監視装置名称(共有) + " " + 監視装置名称(固有) + " " + 号器」テキストノードを追加
            elementEquipGoki.appendChild(doc.createTextNode(equipGoki));
        }
        // <Header> 要素に <EquipGoki> 要素を追加
        elementHeader.appendChild(elementEquipGoki);

        // <CheckInfoUnit> 要素を作成
        Element elementCheckInfoUnit = doc.createElement(ELEMENT_CHECK_INFO_UNIT);
        // <elementCheckInfoUnit> 要素に診断情報単位を追加
        elementCheckInfoUnit.appendChild(doc.createTextNode(StringUtil.replace(checkInfoUnit, "  ", "　")));

        // <Header> 要素に <CheckInfoUnit> 要素を追加
        elementHeader.appendChild(elementCheckInfoUnit);

        return elementHeader;
    }

    /**
     * <p>[概 要] 診断２から Form 要素を取得し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sindan2 診断２
     * @return 診断２
     */
    private static String getFormElement(String sindan2) {

        if (sindan2 == null) {
            return "";
        }

        int startIndex = sindan2.indexOf(TAG_START_OPERATION_INF);
        int endIndex = sindan2.indexOf(TAG_END_OPERATION_INF);
        if (startIndex < 0 || endIndex < 0) {
            return "";
        }
        return sindan2.substring(startIndex + TAG_START_OPERATION_INF.length(),
            endIndex);
    }

    /**
     * <p>[概 要] Form 要素の各子属性にを変更します。</p>
     * <p>[詳 細] Position 属性を変更し、Length 属性を追加します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param elementForm Form 要素
     */
    private static void changeAttribute(Element elementForm) {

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

                        // 全角文字数に対応させる為、 Position の属性値を2倍に変更します。
                        String position = ((Element) node).getAttribute(ATTRIBUTE_POSITION);
                        int multiPosition = (Integer.parseInt(position) - 1) * 2 + 1;
                        ((Element) node).setAttribute(ATTRIBUTE_POSITION, Integer.toString(multiPosition));

                        break;
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] 詳細要素を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/31 v2_2-22 追加</p>
     * @param sindan2 ドキュメント
     * @param textNode 作成する詳細要素のテキスト
     * @return 作成された要素
     */
    private static Element createDetailNode(Document sindan2, String textNode) {
        Element element = sindan2.createElement("Detail");
        element.appendChild(sindan2.createTextNode(textNode));
        Attr attrPosition = sindan2.createAttribute("Position");
        attrPosition.setValue("1");
        element.setAttributeNode(attrPosition);
        Attr attrColor = sindan2.createAttribute("Color");
        attrColor.setValue("15");
        element.setAttributeNode(attrColor);

        return element;
    }

    /**
     * <p>[概 要] 改ページタグ挿入処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/02/22 CW22-0041 SI 修正により追加</p>
     * @param xml 改ページタグを挿入する前のXML
     * @return 改ページタグを挿入したXML
     * @throws ParserConfigurationException XMLのスキーマが例外の場合
     * @throws SAXException SAX 例外の場合
     * @throws IOException IO例外の場合
     * @throws TransformerException 変換例外の場合
     */
    private static String insertPageBreak(String xml)
    throws ParserConfigurationException, IOException, SAXException, TransformerException {

        // 診断２ドキュメントの作成
        Document sindan2;

        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        DocumentBuilder documentBuilder = dbf.newDocumentBuilder();

        // 診断２ドキュメントを作成
        StringReader stringReader = new StringReader(xml);
        try {
            InputSource inputSource = new InputSource(stringReader);
            inputSource.setEncoding(ENCODE_XML);
            sindan2 = documentBuilder.parse(inputSource);
        } finally {
            if (stringReader != null) {
                stringReader.close();
            }
        }

        Node newNodeOperationInf =  sindan2.createElement(ELEMENT_OPERATION_INF);

        // 診断2の子要素{CheckInfoDispPrint}の子要素{Header, OperationInf}を取得
        Node checkInfoDispPrint = sindan2.getFirstChild();
        NodeList list = checkInfoDispPrint.getChildNodes();
        for (int i = 0; i < list.getLength(); i++) {

            Node nodeOperationInf = list.item(i);
            if (nodeOperationInf.getNodeType() == Node.ELEMENT_NODE
                && ELEMENT_OPERATION_INF.equals(nodeOperationInf.getNodeName())) {

                Element page = sindan2.createElement("Page");

                // OperationInfの子要素{Form, Line, Block}を取得
                NodeList nodeList = nodeOperationInf.getChildNodes();
                boolean firstPageFlg = true;
                int line = 0;
                for (int j = 0; j < nodeList.getLength(); j++) {

                    Node nodeForm = nodeList.item(j);
                    page.appendChild(nodeForm.cloneNode(true));
                    if (nodeForm.getNodeType() == Node.ELEMENT_NODE
                            && (ELEMENT_FORM.equals(nodeForm.getNodeName())
                                    || "Line".equals(nodeForm.getNodeName())
                                    || "Block".equals(nodeForm.getNodeName()))) {
                        line++;
                        if (firstPageFlg && line >= 30) {

                            newNodeOperationInf.appendChild(page);
                            page = sindan2.createElement("Page");
                            line = 0;
                            firstPageFlg = false;
                        } else if (!firstPageFlg && line >= 40) {

                            newNodeOperationInf.appendChild(page);
                            page = sindan2.createElement("Page");
                            line = 0;
                        }
                    }
                }
                if (page.getChildNodes().getLength() > 0) {
                    newNodeOperationInf.appendChild(page);
                }

                checkInfoDispPrint.removeChild(nodeOperationInf);
                checkInfoDispPrint.appendChild(newNodeOperationInf);
            }
        }

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {

            TransformerFactory tfactory = TransformerFactory.newInstance();
            Transformer transformer = tfactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.ENCODING, ENCODE_XML);

            transformer.transform(new DOMSource(sindan2),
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
     * <p>[概 要] 監視装置名称（共有）を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotNm1 監視装置名称（共有）
     * @param goki 号機
     * @return 編集文字列
     */
    private static String createSotNm1(String sotNm1, int goki) {
        StringBuffer equip = new StringBuffer();

        if (sotNm1 != null) {
            equip.append(sotNm1);
        } else {
            return null;
        }

        String gokiNm = "";
        if (goki != NullValueConstants.INT_NULL) {
            gokiNm = String.valueOf(goki);
        }

        return StringUtil.rightPadding(equip.toString(), " ", 31)
            + StringUtil.leftPadding(gokiNm, " ", 4);
    }
}

/*
 * $Log: CheckInfoDispXMLHelper.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */