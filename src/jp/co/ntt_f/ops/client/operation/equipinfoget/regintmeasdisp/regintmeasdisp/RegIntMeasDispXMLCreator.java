package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
// IV-V1-2-1 修正行
// import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.KyoyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//v2_2-28 追加行
import jp.co.ntt_f.ops.common.constants.SetteiJyotaisbtCdConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.AlarmInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.DispEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.InstBilInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.MeasInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ReceptEquipInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xml.sax.SAXException;

/**
 * <p>[概 要] 印刷機能時に定間隔計測表示の XML を作成するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/04/06 CWK2-0001SI4 対応。</p>
 * <p>[履 歴] 2006/05/09 伊藤 正顕 CWK2-0192 SI4 対応。</p>
 * <p>[履 歴] 2006/06/01 伊藤 正顕 CWK2-0299 SI4 対応。</p>
 * <p>[履 歴] 2006/09/28 野崎 啓史 CWK2-0180 MA 対応。</p>
 * <p>[履 歴] 2007/02/07 重井 真 v2_2-28 変更</p>
 * <p>[履 歴] 2007/04/05 故障管理ID:0000267 対応</p>
 * <p>[履 歴] 2007/11/01 v3_1-99 変更</p>
 * <p>[履 歴] 2010/12/17 v4-02 対応</p>
 * <p>[履 歴] 2026/03/30 IV-V1-2-1 対応</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/04/06 伊藤 正顕 CWK2-0148 SI4 故障改修
 * @author 2006/05/09 伊藤 正顕 CWK2-0192 SI4 故障改修
 * @author 2006/06/01 伊藤 正顕 CWK2-0299 SI4 故障改修
 * @author 2006/09/28 野崎 啓史 CWK2-0180 MA 故障対応
 * @author 2007/02/07 重井 真 v2_2-28 変更
 * @author 2007/04/05 金井 直子 故障管理ID:0000267 故障対応
 * @author 2007/11/01 原口 雅則 v3_1-99 変更
 * @author 2010/12/17 宋   正訓 v4-02 対応
 * @author 2026/03/30 竹村 昇丸 IV-V1-2-1 対応
 */
public final class RegIntMeasDispXMLCreator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasDispXMLCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    //v4-02 修正開始
    /**
     * xml エンコードです。
     */
    //private static final String ENCODE_XML = "SJIS";
    private static final String ENCODE_XML = "Windows-31J";
    //v4-02 修正終了

    /**
     * RegIntMeasDispPrint 要素文字列です。
     */
    public static final String ELEMENT_REG_INT_DISP_PRINT = "RegIntMeasDispPrint";

    /**
     * Header 要素文字列です。
     */
    public static final String ELEMENT_HEADER = "Header";

    /**
     * SitenNm 要素文字列です。
     */
    public static final String ELEMENT_SITEN_NM = "SitenNm";

    /**
     * EigyoNm 要素文字列です。
     */
    public static final String ELEMENT_EIGYO_NM = "EigyoNm";

    /**
     * ScNm 要素文字列です。
     */
    public static final String ELEMENT_SC_NM = "ScNm";

    /**
     * BillNm 要素文字列です。
     */
    public static final String ELEMENT_BILL_NM = "BillNm";

    /**
     * BillKnm 要素文字列です。
     */
    public static final String ELEMENT_BILL_KNM = "BillKnm";

    /**
     * SisnkaiNm 要素文字列です。
     */
    public static final String ELEMENT_SISNKAI_NM = "SisnkaiNm";

    /**
     * EngInst 要素文字列です。
     */
    public static final String ELEMENT_ENG_INST = "EngInst";

    /**
     * ComInfo1,ComInfo2, ComInfo3, ComInfo4 要素文字列です。
     */
    public static final String[] ELEMENT_COM_INFO = {"ComInfo1", "ComInfo2",
        "ComInfo3", "ComInfo4"};

    /**
     * BillStat1, BillStat2, BillStat3 要素文字列です。
     */
    public static final String[] ELEMENT_BILL_STAT = {"BillStat1", "BillStat2",
        "BillStat3"};

    /**
     * OperationInf 要素文字列です。
     */
    public static final String ELEMENT_OPERATION_INF = "OperationInf";

    /**
     * Equip 要素文字列です。
     */
    public static final String ELEMENT_EQUIP = "Equip";

    /**
     * Form 要素文字列です。
     */
    public static final String ELEMENT_FORM = "Form";

    /**
     * Row 要素文字列です。
     */
    private static final String ELEMENT_ROW = "Row";

    /**
     * No 属性文字列です。
     */
    private static final String ATTRIBUTE_NO = "No";

// CWK2-0180MA 追加開始
    /**
     * Page 要素文字列です。
     */
    private static final String ELEMENT_PAGE = "Page";

    /**
     * PageBreak 要素文字列です。
     */
    private static final String ELEMENT_PAGE_BREAK = "PageBreak";

    /**
     * 1ページ目の最大行数です。
     */
    private static final int MAX_LINE_1 = 33;

    /**
     * 2ページ目以降の最大行数です。
     */
    private static final int MAX_LINE_2 = 40;

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(RegIntMeasDispXMLCreator.class);
// CWK2-0180MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private RegIntMeasDispXMLCreator() {

    }

    /**
     * <p>[概 要] 定間隔計測表示の帳票を行う時の XML を作成します。</p>
     * <p>[詳 細] 定間隔計測表示 xml
     * <pre>
     * root
     *  ┗RegIntMeasDispPrint
     *      ┣Header
     *      ┃ ┣SitenNm
     *      ┃ ┣EigyoNm
     *      ┃ ┣ScNm
     *      ┃ ┣BillNm
     *      ┃ ┣BillKnm
     *      ┃ ┣SisnkaiNm
     *      ┃ ┣EngInst
     *      ┃ ┣ComInfo1
     *      ┃ ┣ComInfo2
     *      ┃ ┣ComInfo3
     *      ┃ ┣ComInfo4
     *      ┃ ┣BillStat1
     *      ┃ ┣BillStat2
     *      ┃ ┗BillStat3
     *      ┗OperationInf
     *         ┗Equip*
     *            ┗Form+
     *               ┣Row @No=1
     *               ┣Row @No=2
     *               ┗Row @No=3
     * </pre>
     * </p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo ビル情報
     * @param textHelper ヘルパ
     * @param comAlarmBilStatInfo 共有警報、ビル状態
     * @param tableRowGroup 選択装置ＩＤ
     * @return 診断情報表示機能の帳票を行う時の XML
     * @throws ParserConfigurationException XMLのスキーマが例外の場合
     * @throws SAXException SAX 例外の場合
     * @throws IOException IO例外の場合
     * @throws TransformerException 変換例外の場合
     */
    public static String createRegIntMeasDispXML(InstBilInfoBO billInfo,
        TextHelper textHelper, ComAlarmBilStatInfo comAlarmBilStatInfo,
        List tableRowGroup) throws ParserConfigurationException, SAXException,
        IOException, TransformerException {

        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();

        DocumentBuilder documentBuilder = dbf.newDocumentBuilder();

        Document plainDocument = documentBuilder.newDocument();

        // <RegIntMeasDispPrint> 要素を作成
        Element elementRegIntMeasDispPrint = plainDocument
            .createElement(ELEMENT_REG_INT_DISP_PRINT);

        // <Header> 要素を作成
        Element elementHeader = plainDocument.createElement(ELEMENT_HEADER);

        // <RegIntMeasDispPrint> 要素に <Header> 要素を追加
        elementRegIntMeasDispPrint.appendChild(elementHeader);

        // <SitenNm> 要素を作成
        Element elementSitenNm = plainDocument.createElement(ELEMENT_SITEN_NM);
        if (billInfo.getSitenNm() != null) {
            // <SitenNm> 要素に「ブロック支店名称」テキストノードを追加
            elementSitenNm.appendChild(plainDocument.createTextNode(billInfo
                .getSitenNm()));
        } else {
            // <SitenNm> 要素に「ブロック支店名称」テキストノードを追加
            elementSitenNm.appendChild(plainDocument.createTextNode("？？？？？"));
        }
        // <Header> 要素に <SitenNm> 要素を追加
        elementHeader.appendChild(elementSitenNm);

        // <EigyoNm> 要素を作成
        Element elementEigyoNm = plainDocument.createElement(ELEMENT_EIGYO_NM);
        if (billInfo.getEigyoNm() != null) {
            // <EigyoNm> 要素に「県域支店名称」テキストノードを追加
            elementEigyoNm.appendChild(plainDocument.createTextNode(billInfo
                .getEigyoNm()));
        } else {
            // <EigyoNm> 要素に「県域支店名称」テキストノードを追加
            elementEigyoNm.appendChild(plainDocument.createTextNode("？？？？？"));
        }
        // <Header> 要素に <EigyoNm> 要素を追加
        elementHeader.appendChild(elementEigyoNm);

        // <ScNm> 要素を作成
        Element elementScNm = plainDocument.createElement(ELEMENT_SC_NM);
        if (billInfo.getScNm() != null) {
            // <ScNm> 要素に「サービスセンタ名称」テキストノードを追加
            elementScNm.appendChild(plainDocument.createTextNode(billInfo
                .getScNm()));
        } else {
            // <ScNm> 要素に「サービスセンタ名称」テキストノードを追加
            elementScNm.appendChild(plainDocument.createTextNode("？？？？？？？？？？"));
        }
        // <Header> 要素に <ScNm> 要素を追加
        elementHeader.appendChild(elementScNm);

        // <BillNm> 要素を作成
        Element elementBillNm = plainDocument.createElement(ELEMENT_BILL_NM);
        String billNm = textHelper.createBillText(billInfo.getBlrankCd(),
            billInfo.getBillNm());

        // <BillNm> 要素に「ビルランク + ビル名称」テキストノードを追加
        elementBillNm.appendChild(plainDocument.createTextNode(billNm));

        // <Header> 要素に <BillNm> 要素を追加
        elementHeader.appendChild(elementBillNm);

        // <BillKnm> 要素を作成
        Element elementBillKnm = plainDocument.createElement(ELEMENT_BILL_KNM);
        if (billInfo.getBillKnm() != null) {
            // <BillKnm> 要素に「ビル読み仮名」テキストノードを追加
            elementBillKnm.appendChild(plainDocument.createTextNode(billInfo
                .getBillKnm()));
        } else {
            // <BillKnm> 要素に「ビル読み仮名」テキストノードを追加
            elementBillKnm.appendChild(plainDocument
                .createTextNode("－"));
        }
        // <Header> 要素に <BillKnm> 要素を追加
        elementHeader.appendChild(elementBillKnm);

        // ELEMENT_ENG_INST

        // <EngInst> 要素を作成
        Element elementEngInst = plainDocument.createElement(ELEMENT_ENG_INST);
        if (billInfo.getEngineNm() != null) {
            // <EngInst> 要素に「エンジン有無名称」テキストノードを追加
            elementEngInst.appendChild(plainDocument.createTextNode(billInfo
                .getEngineNm()));
        } else {
            // <EngInst> 要素に「エンジン有無名称」テキストノードを追加
            elementEngInst.appendChild(plainDocument.createTextNode("　"));
        }
        // <Header> 要素に <EngInst> 要素を追加
        elementHeader.appendChild(elementEngInst);

        // <SisnkaiNm> 要素を作成
        Element elementSisnkaiNm = plainDocument
            .createElement(ELEMENT_SISNKAI_NM);
        if (billInfo.getSisnkaiNm() != null) {
            // <SisnkaiNm> 要素に「資産管理会社名称」テキストノードを追加
            elementSisnkaiNm.appendChild(plainDocument.createTextNode(billInfo
                .getSisnkaiNm()));
        } else {
            // <SisnkaiNm> 要素に「資産管理会社名称」テキストノードを追加
            elementSisnkaiNm.appendChild(plainDocument
                .createTextNode("？？？？？？？？？？？？？？？？？？？？"));
        }
        // <Header> 要素に <SisnkaiNm> 要素を追加
        elementHeader.appendChild(elementSisnkaiNm);

        // <ComInfo1> ,<ComInfo2> ,<ComInfo3> ,<ComInfo4> の配列を作成
        Element[] elementComInfo = new Element[ELEMENT_COM_INFO.length];

        if (comAlarmBilStatInfo.getComAlarmCommTrbl() == 1) {
            // <ComInfo1> 要素に「通信異常」テキストノードを追加
            setElement(plainDocument, ELEMENT_COM_INFO, elementComInfo, "通信異常");
        }

        if (comAlarmBilStatInfo.getComAlarmPowerfailExistThisBil() == 1
            || comAlarmBilStatInfo.getComAlarmPowerfailExistOtherBil() == 1) {
            // <ComInfo1> 要素に「停電」テキストノードを追加
            setElement(plainDocument, ELEMENT_COM_INFO, elementComInfo, "停電");
        }

        if (comAlarmBilStatInfo.getComAlarmEng() == 2) {
            // <ComInfo1> 要素に「停電」テキストノードを追加
            setElement(plainDocument, ELEMENT_COM_INFO, elementComInfo, "ＥＮＧ故障");
        } else if (comAlarmBilStatInfo.getComAlarmEng() == 1) {
            // <ComInfo1> 要素に「停電」テキストノードを追加
            setElement(plainDocument, ELEMENT_COM_INFO, elementComInfo, "ＥＮＧ運転");
        }

        if (!ClientCommonInfo.getInstance().isCustomerUser()
            && (comAlarmBilStatInfo.getComAlarmBSeriesInfoThisBil() == 1 || comAlarmBilStatInfo
                .getComAlarmBSeriesInfoOtherBil() == 1)) {
            // <ComInfo1> 要素に「停電」テキストノードを追加
            setElement(plainDocument, ELEMENT_COM_INFO, elementComInfo, "Ｂ系");
        }

        for (int i = 0; i < elementComInfo.length; i++) {
            if (elementComInfo[i] == null) {
                elementComInfo[i] = plainDocument
                    .createElement(ELEMENT_COM_INFO[i]);
                elementComInfo[i]
                    .appendChild(plainDocument.createTextNode("　"));
            }
            // <Header> 要素に <ComInfo> 要素を追加
            elementHeader.appendChild(elementComInfo[i]);
        }

        // <BillStat1> ,<BillStat2> ,<BillStat3> の配列を作成
        Element[] elementBillStat = new Element[ELEMENT_BILL_STAT.length];

        // 入局中
        if (comAlarmBilStatInfo.getBilStatEnterExist() == 1) {
            // <BillStat1> 要素に「入局中」テキストノードを追加
            setElement(plainDocument, ELEMENT_BILL_STAT, elementBillStat, "入局中");
        }
        // 特定作業
        if (!ClientCommonInfo.getInstance().isCustomerUser()
            && comAlarmBilStatInfo.getBilStatSpecifyWorkExist() == 1) {
            // <BillStat1> 要素に「特定作業」テキストノードを追加
            setElement(plainDocument, ELEMENT_BILL_STAT, elementBillStat,
                "特定作業");
        }
        // 停電マスク中
        if (comAlarmBilStatInfo.getBilStatPowerfailMaskExist() == 1) {
            // <BillStat1> 要素に「停電マスク中」テキストノードを追加
            setElement(plainDocument, ELEMENT_BILL_STAT, elementBillStat,
                "停電マスク中");
        }

        for (int i = 0; i < elementBillStat.length; i++) {
            if (elementBillStat[i] == null) {
                elementBillStat[i] = plainDocument
                    .createElement(ELEMENT_BILL_STAT[i]);
                elementBillStat[i].appendChild(plainDocument
                    .createTextNode("　"));
            }
            // <Header> 要素に <BillStat> 要素を追加
            elementHeader.appendChild(elementBillStat[i]);
        }

        // <OperationInf> 要素を作成
        Element elementOperationInf = plainDocument
            .createElement(ELEMENT_OPERATION_INF);
        int size = 0;
        if (tableRowGroup != null) {
            size = tableRowGroup.size();
        }

        // CWK2-0180MA 修正開始
        //for (int i = 0; i < size; i++) {
        //    RegIntMeasDispTableRow tableRow = (RegIntMeasDispTableRow) tableRowGroup
        //        .get(i);
        //    Element elementForm = toFormElement(plainDocument, tableRow);
        //    if (elementForm != null) {
        //        elementOperationInf.appendChild(elementForm);
        //    }
        //}

        int pageCnt = 0;
        int lineCnt = 0;
        Element elementPage = null;

        //故障管理ID:0000267 追加行
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                RegIntMeasDispTableRow tableRow = (RegIntMeasDispTableRow) tableRowGroup
                    .get(i);
                Element elementForm = null;
                ArrayList lst = toFormElement(plainDocument, tableRow, pageCnt);

                // 単独で1ページを超える設備
                if (lst.size() > 1) {
                    if (elementPage != null) {
                        // <OperationInf>に<Page>～<PageBreak/></Page>を追加
                        elementPage.appendChild(plainDocument.createElement(ELEMENT_PAGE_BREAK));
                        elementOperationInf.appendChild(elementPage);
                        if (MHH.isDebug()) {
                            MHH.debug("【" + pageCnt + "ページ目 完了】");
                        }
                        pageCnt++;
                        elementPage = null;
                    }
                    if (MHH.isDebug()) {
                        MHH.debug("[複ページ設備]");
                    }
                    for (int j = 0; j < lst.size(); j++) {
                        if (MHH.isDebug()) {
                            MHH.debug("[ページ] " + (j + 1) + " / " + lst.size());
                        }
                        // <Equip>を順番に取り出す
                        elementForm = (Element)lst.get(j);
                        if (elementForm == null) {
                            continue;
                        }

                        if (pageCnt == 0) {
                            pageCnt = 1;
                        }
                        // <Page> 要素を作成
                        elementPage = plainDocument.createElement(ELEMENT_PAGE);
                        // <Page>に<Equip>を追加
                        elementPage.appendChild(elementForm);
                        lineCnt++;

                        if (j < lst.size() - 1) {
                            // <OperationInf>に<Page>～<PageBreak/></Page>を追加
                            elementPage.appendChild(plainDocument.createElement(ELEMENT_PAGE_BREAK));
                            elementOperationInf.appendChild(elementPage);
                            if (MHH.isDebug()) {
                                MHH.debug("【" + pageCnt + "ページ目 完了】");
                            }
                            pageCnt++;
                            elementPage = null;
                        } else {
                            // <Equip>にある<Form>の数（行数）
                            lineCnt = elementForm.getChildNodes().getLength();
                            if (MHH.isDebug()) {
                                MHH.debug("繰越行数 = " + lineCnt);
                            }
                        }
                    }

                // 単独で1ページを超えない設備
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("[単ページ設備]");
                    }
                    // <Equip>は1件のみ
                    elementForm = (Element)lst.get(0);
                    if (elementForm == null) {
                        continue;
                    }

                    if (pageCnt == 0) {
                        pageCnt = 1;
                    }
                    if (elementPage == null) {
                        // <Page> 要素を作成
                        elementPage = plainDocument.createElement(ELEMENT_PAGE);
                    }
                    // <Equip>にある<Form>の数（行数）
                    lineCnt += elementForm.getChildNodes().getLength();
                    if ((pageCnt == 1 && lineCnt  >= MAX_LINE_1)
                            || lineCnt  >= MAX_LINE_2) {
                        // 現ページ数+新設備情報行数が１ページを超える場合
                        // <OperationInf>に<Page>～<PageBreak/></Page>を追加
                        elementPage.appendChild(plainDocument.createElement(ELEMENT_PAGE_BREAK));
                        elementOperationInf.appendChild(elementPage);
                        if (MHH.isDebug()) {
                            MHH.debug("【" + pageCnt + "ページ目 完了】");
                        }
                        pageCnt++;
                        elementPage = null;
                        // 新ページ作成
                        elementPage = plainDocument.createElement(ELEMENT_PAGE);
                        // 新ページの行数
                        lineCnt = elementForm.getChildNodes().getLength();
                    }
                    // <Page>に<Equip>を追加
                    elementPage.appendChild(elementForm);
                    lineCnt++;
                    if (MHH.isDebug()) {
                        MHH.debug("現在の行数 = " + lineCnt);
                    }
                }
            }
            if (MHH.isDebug()) {
                MHH.debug("【" + pageCnt + "ページ目 完了】");
            }
        //故障管理ID:0000267 追加開始
        } else {
            // <Page> 要素を作成
            elementPage = plainDocument.createElement(ELEMENT_PAGE);
        }
        //故障管理ID:0000267 追加終了
        elementOperationInf.appendChild(elementPage);
        // CWK2-0180MA 修正終了

        // <RegIntMeasDispPrint> 要素に <OperationInf> 要素を追加
        elementRegIntMeasDispPrint.appendChild(elementOperationInf);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {

            TransformerFactory tfactory = TransformerFactory.newInstance();
            Transformer transformer = tfactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.ENCODING, ENCODE_XML);
            transformer.transform(new DOMSource(elementRegIntMeasDispPrint),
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
     * <p>[概 要] elements の一番若いインデックスでインスタンスが null の elements に
     * elementNames の名称の要素を作成し
     * その elementNames 要素に textValue のテキストノードを追加し設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param documentBase ドキュメント
     * @param elementNames 要素の名称
     * @param elements 要素の配列
     * @param textValue テキストノードの値
     */
    private static void setElement(Document documentBase,
        String[] elementNames, Element[] elements, String textValue) {

        if (textValue == null) {
            return;
        }
        for (int i = 0; i < elements.length; i++) {
            if (elements[i] == null) {
                elements[i] = documentBase.createElement(elementNames[i]);
                elements[i].appendChild(documentBase.createTextNode(textValue));
                return;
            }
        }
    }

// CWK2-0180MA 修正開始
//    /**
//     * <p>[概 要] 定間隔計測テーブル「１行」から Equip 要素を作成しします。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param documentBase ドキュメント
//     * @param tableRowGroup 定間隔計測テーブル「１行」
//     * @return Equip 要素
//     */
//    private static Element toFormElement(Document documentBase,
//        RegIntMeasDispTableRow tableRowGroup) {
//
//        if (tableRowGroup == null) {
//            return null;
//        }
//        int rowCount = tableRowGroup.getGroupRowCount();
//
//        Element elementEquip = null;
//        IBaseTableRow tableRow;
//        Element elementForm;
//        Element row1;
//        Element row2;
//        Element row3;
//        String value1;
//        String value2;
//        String value3;
//
//        //CWK2-0192SI4 追加開始
//        List buttonHiddenRowList = tableRowGroup.getButtonHiddenRowList();
//        //CWK2-0192SI4 追加終了
//
//        for (int i = 0; i < rowCount; i++) {
//            tableRow = tableRowGroup.getTableRow(i);
//            //CWK2-0192SI4 修正開始
//            //if (!tableRow.isHidden()) {
//            if ((buttonHiddenRowList != null && buttonHiddenRowList.contains(new Integer(i)))
//                    || !tableRow.isHidden()) {
//            //CWK2-0192SI4 修正終了
//
//                // <Form> 要素を作成
//                elementForm = documentBase.createElement(ELEMENT_FORM);
//
//                // <Row> 要素を作成
//                row1 = documentBase.createElement(ELEMENT_ROW);
//                //  No="1" 属性を設定
//                row1.setAttribute(ATTRIBUTE_NO, "1");
//                value1 = (String) tableRow.getValueAt(0);
//                if (value1 != null) {
//                    // <Row1> 要素にテキストノードを追加
//                    row1.appendChild(documentBase.createTextNode(value1));
//                }
//
//                // <Form> 要素に <Row1> 要素を追加
//                elementForm.appendChild(row1);
//
//                // <Row> 要素を作成
//                row2 = documentBase.createElement(ELEMENT_ROW);
//                //  No="2" 属性を設定
//                row2.setAttribute(ATTRIBUTE_NO, "2");
//                value2 = (String) tableRow.getValueAt(2);
//                if (value2 != null) {
//                    // <Row2> 要素にテキストノードを追加
//                    row2.appendChild(documentBase.createTextNode(value2));
//                }
//
//                // <Form> 要素に <Row2> 要素を追加
//                elementForm.appendChild(row2);
//
//                // <Row> 要素を作成
//                row3 = documentBase.createElement(ELEMENT_ROW);
//                //  No="3" 属性を設定
//                row3.setAttribute(ATTRIBUTE_NO, "3");
//                value3 = (String) tableRow.getValueAt(3);
//                if (value3 != null) {
//                    // <Row3> 要素にテキストノードを追加
//                    row3.appendChild(documentBase.createTextNode(value3));
//                }
//
//                // <Form> 要素に <Row3> 要素を追加
//                elementForm.appendChild(row3);
//
//                if (elementEquip == null) {
//                    // <Equip> 要素を作成
//                    elementEquip = documentBase.createElement(ELEMENT_EQUIP);
//                }
//                // <Equip> 要素に <Form> 要素を追加
//                elementEquip.appendChild(elementForm);
//
//            }
//        }
//
//        return elementEquip;
//    }
    /**
     * <p>[概 要] 定間隔計測テーブル「１行」から Equip 要素を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] Form要素が最大件数を超える場合は分割します。</p>
     * @param documentBase ドキュメント
     * @param tableRowGroup 定間隔計測テーブル「１行」
     * @param pageCnt 現ページ番号
     * @return Equip 要素
     */
    private static ArrayList toFormElement(Document documentBase,
        RegIntMeasDispTableRow tableRowGroup, int pageCnt) {

        if (tableRowGroup == null) {
            return null;
        }
        int rowCount = tableRowGroup.getGroupRowCount();

        ArrayList list = new ArrayList();
        int formCnt = 0;

        Element elementEquip = null;
        IBaseTableRow tableRow;
        Element elementForm;
        Element row1;
        Element row2;
        Element row3;
        String value1;
        String value2;
        String value3;

        List buttonHiddenRowList = tableRowGroup.getButtonHiddenRowList();

        for (int i = 0; i < rowCount; i++) {
            tableRow = tableRowGroup.getTableRow(i);
            if ((buttonHiddenRowList != null && buttonHiddenRowList.contains(new Integer(i)))
                    || !tableRow.isHidden()) {

                // <Form> 要素を作成
                elementForm = documentBase.createElement(ELEMENT_FORM);

                // <Row> 要素を作成
                row1 = documentBase.createElement(ELEMENT_ROW);
                //  No="1" 属性を設定
                row1.setAttribute(ATTRIBUTE_NO, "1");
                value1 = (String) tableRow.getValueAt(0);
                if (value1 != null) {
                    // <Row1> 要素にテキストノードを追加
                    row1.appendChild(documentBase.createTextNode(value1));
                }

                // <Form> 要素に <Row1> 要素を追加
                elementForm.appendChild(row1);

                // <Row> 要素を作成
                row2 = documentBase.createElement(ELEMENT_ROW);
                //  No="2" 属性を設定
                row2.setAttribute(ATTRIBUTE_NO, "2");
                value2 = (String) tableRow.getValueAt(2);
                if (value2 != null) {
                    // <Row2> 要素にテキストノードを追加
                    row2.appendChild(documentBase.createTextNode(value2));
                }

                // <Form> 要素に <Row2> 要素を追加
                elementForm.appendChild(row2);

                // <Row> 要素を作成
                row3 = documentBase.createElement(ELEMENT_ROW);
                //  No="3" 属性を設定
                row3.setAttribute(ATTRIBUTE_NO, "3");
                value3 = (String) tableRow.getValueAt(3);
                if (value3 != null) {
                    // <Row3> 要素にテキストノードを追加
                    row3.appendChild(documentBase.createTextNode(value3));
                }

                // <Form> 要素に <Row3> 要素を追加
                elementForm.appendChild(row3);

                if (elementEquip == null) {
                    // <Equip> 要素を作成
                    elementEquip = documentBase.createElement(ELEMENT_EQUIP);
                }
                // <Equip> 要素に <Form> 要素を追加
                elementEquip.appendChild(elementForm);

                // Form数が最大数を超えた場合
                formCnt++;
                if ((pageCnt == 0 && formCnt >= MAX_LINE_1)
                        || formCnt >= MAX_LINE_2) {
                    list.add(elementEquip);
                    elementEquip = null;
                    MHH.debug("[ページ番号]=" + pageCnt + " [件数]=" + formCnt);
                    pageCnt++;
                    formCnt = 0;
                }
            }
        }

        list.add(elementEquip);
        return list;
    }
// CWK2-0180MA 修正終了

    //CWK2-0248SI4 修正開始
//    /**
//     * imode_mail 要素文字列です。
//     */
//    private static final String ELEMENT_IMODE_MAIL = "imode_mail";
    /**
     * imode 要素文字列です。
     */
    private static final String ELEMENT_IMODE_MAIL = "imode";
    //CWK2-0148SI4 修正終了

    /**
     * data_keniki 要素文字列です。
     */
    private static final String ELEMENT_DATA_KENIKI = "data_keniki";

    /**
     * data_svcenter 要素文字列です。
     */
    private static final String ELEMENT_DATA_SVCENTER = "data_svcenter";

    /**
     * data_bill 要素文字列です。
     */
    private static final String ELEMENT_DATA_BILL = "data_bill";

    /**
     * data_billshisan 要素文字列です。
     */
    private static final String ELEMENT_DATA_BILLSHISAN = "data_billshisan";

    /**
     * data_eng 要素文字列です。
     */
    private static final String ELEMENT_DATA_ENG = "data_eng";

    /**
     * data_sagyo 要素文字列です。
     */
    private static final String ELEMENT_DATA_SAGYO = "data_sagyo";

    /**
     * data_syuturyokunichiij 要素文字列です。
     */
    private static final String ELEMENT_DATA_SYUTURYOKUNICHIIJI = "data_syuturyokunichiij";

    /**
     * data_teikan 要素文字列です。
     */
    private static final String ELEMENT_DATA_TEIKAN = "data_teikan";

    /**
     * data_setubijyouho 要素文字列です。
     */
    private static final String ELEMENT_DATA_SETUBIJYOUHO = "data_setubijyouho";

    /**
     * data_floor 要素文字列です。
     */
    private static final String ELEMENT_DATA_FLOOR = "data_floor";

    /**
     * data_mflg 要素文字列です。
     */
    private static final String ELEMENT_DATA_MFLG = "data_mflg";

    /**
     * data_rest 要素文字列です。
     */
    private static final String ELEMENT_DATA_REST = "data_rest";

    /**
     * data_setubikyoyuu 要素文字列です。
     */
    private static final String ELEMENT_DATA_SETUBIKYOYUU = "data_setubikyoyuu";

    /**
     * data_setubikobetsu 要素文字列です。
     */
    private static final String ELEMENT_DATA_SETUBIKOBETSU = "data_setubikobetsu";

    /**
     * data_sisankanrikaisya 要素文字列です。
     */
    private static final String ELEMENT_DATA_SISANKANRIKAISYA = "data_sisankanrikaisya";

    /**
     * data_sisankanrijigyousyo 要素文字列です。
     */
    private static final String ELEMENT_DATA_SISANKANRIJIGYOUSYO = "data_sisankanrijigyousyo";

    /**
     * data_gouki 要素文字列です。
     */
    private static final String ELEMENT_DATA_GOUKI = "data_gouki";

    /**
     * data_unit 要素文字列です。
     */
    private static final String ELEMENT_DATA_UNIT = "data_unit";

    /**
     * data_setubishikenflg 要素文字列です。
     */
    private static final String ELEMENT_DATA_SETUBISHIKENFLG = "data_setubishikenflg";

    /**
     * data_setubisinsetsuflg 要素文字列です。
     */
    private static final String ELEMENT_DATA_SETUBISINSETSUFLG = "data_setubisinsetsuflg";

    /**
     * data_setubikeihoumasukuflg 要素文字列です。
     */
    private static final String ELEMENT_DATA_SETUBIKEIHOUMASUKUFLG = "data_setubikeihoumasukuflg";

    /**
     * data_setubiteidenmasukuflg 要素文字列です。
     */
    //CWK2-0148SI4 修正開始
    //private static final String ELEMENT_DATA_SETUBITEIDENMASUKUFLG = "data_setubiteidenmasukuflg";
    private static final String ELEMENT_DATA_SETUBITEIDENMASUKUFLG = "data_teidenmasukuflg";
    //CWK2-0148SI4 修正終了

    /**
     * data_keiho 要素文字列です。
     */
    private static final String ELEMENT_DATA_KEIHO = "data_keiho";

    /**
     * data_keihonaiyo 要素文字列です。
     */
    private static final String ELEMENT_DATA_KEIHONAIYO = "data_keihonaiyo";

    /**
     * data_keihost 要素文字列です。
     */
    private static final String ELEMENT_DATA_KEIHOST = "data_keihost";

    /**
     * data_shikiichi1 要素文字列です。
     */
    private static final String ELEMENT_DATA_SHIKIICHI1 = "data_shikiichi1";

    /**
     * data_shikiichi2 要素文字列です。
     */
    private static final String ELEMENT_DATA_SHIKIICHI2 = "data_shikiichi2";

    /**
     * data_keisoku 要素文字列です。
     */
    private static final String ELEMENT_DATA_KEISOKU = "data_keisoku";

    /**
     * data_keisokunaiyo 要素文字列です。
     */
    private static final String ELEMENT_DATA_KEISOKUNAIYO = "data_keisokunaiyo";

    /**
     * data_keisokujyouhou 要素文字列です。
     */
    private static final String ELEMENT_DATA_KEISOKUJYOUHOU = "data_keisokujyouhou";

    /**
     * data_engunten 要素文字列です。
     */
    private static final String ELEMENT_DATA_ENGUNTEN = "data_engunten";

    /**
     * data_tikuden 要素文字列です。
     */
    private static final String ELEMENT_DATA_TIKUDEN = "data_tikuden";

    //CWK2-0299SI4 追加開始
    /**
     * data_jikoku 要素文字列です。
     */
    private static final String ELEMENT_DATA_JIKOKU = "data_jikoku";
    //CWK2-0299SI4 追加終了

    /**
     * <p>[概 要] 定間隔計測表示の帳票(i-mode用)を行う時の XML を作成します。</p>
     * <p>[詳 細] 定間隔計測表示 xml
     * <pre>
     * root
     *  ┗RegIntMeasDispPrint
     *      ┣Header
     *      ┃ ┣SitenNm
     *      ┃ ┣EigyoNm
     *      ┃ ┣ScNm
     *      ┃ ┣BillNm
     *      ┃ ┣BillKnm
     *      ┃ ┣SisnkaiNm
     *      ┃ ┣EngInst
     *      ┃ ┣ComInfo1
     *      ┃ ┣ComInfo2
     *      ┃ ┣ComInfo3
     *      ┃ ┣ComInfo4
     *      ┃ ┣BillStat1
     *      ┃ ┣BillStat2
     *      ┃ ┗BillStat3
     *      ┗OperationInf
     *         ┗Equip*
     *            ┗Form+
     *               ┣Row @No=1
     *               ┣Row @No=2
     *               ┗Row @No=3
     * </pre>
     * </p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo ビル情報
     * @param textHelper ヘルパ
     * @param comAlarmBilStatInfo 共有警報、ビル状態
     * @param tableRow 選択行情報
     * @return 定間隔計測表示機能の帳票(i-mode用)を行う時の XML
     * @throws ParserConfigurationException XMLのスキーマが例外の場合
     * @throws SAXException SAX 例外の場合
     * @throws IOException IO例外の場合
     * @throws TransformerException 変換例外の場合
     */
    //CWK2-0299SI4 修正開始
//    public static String createRegIntMeasDispXMLforImode(
//            InstBilInfoBO billInfo, TextHelper textHelper,
//            ComAlarmBilStatInfo comAlarmBilStatInfo, List tableRowGroup)
//            throws ParserConfigurationException, SAXException, IOException,
//            TransformerException {
    public static String createRegIntMeasDispXMLforImode(
        InstBilInfoBO billInfo, TextHelper textHelper,
        ComAlarmBilStatInfo comAlarmBilStatInfo, RegIntMeasDispTableRow tableRow)
        throws ParserConfigurationException, SAXException, IOException,
        TransformerException {
    //CWK2-0299SI4 修正終了
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();

        DocumentBuilder documentBuilder = dbf.newDocumentBuilder();

        Document plainDocument = documentBuilder.newDocument();

        //CWK2-0148SI4 行修正
        // <imode_mail> 要素を作成
        //// <imode> 要素を作成
        Element elementImodeMail = plainDocument
            .createElement(ELEMENT_IMODE_MAIL);
        // <data_mailchk> 要素, <anchor_url> 要素は作成しない

        // <data_keniki> 要素を作成
        Element elementDataKeniki = plainDocument
            .createElement(ELEMENT_DATA_KENIKI);
        if (billInfo.getEigyoNm() == null) {
            // <data_keniki> 要素にテキストノードを追加
            elementDataKeniki
                .appendChild(plainDocument.createTextNode("？？？？？"));
        } else {
            // <data_keniki> 要素にテキストノードを追加
            elementDataKeniki.appendChild(plainDocument.createTextNode(billInfo
                .getEigyoNm()));
        }
        //CWK2-0148SI4 行修正
        // <imode_mail> 要素に <data_keniki> 要素を追加
        // <imode> 要素に <data_keniki> 要素を追加
        elementImodeMail.appendChild(elementDataKeniki);

        // <data_svcenter> 要素を作成
        Element elementDataSvcenter = plainDocument
            .createElement(ELEMENT_DATA_SVCENTER);
        // <data_svcenter> 要素にテキストノードを追加
        if (billInfo.getScNm() == null) {
            elementDataSvcenter.appendChild(plainDocument
                .createTextNode("？？？？？？？？？？"));
        } else {
            elementDataSvcenter.appendChild(plainDocument
                .createTextNode(billInfo.getScNm()));
        }
        //CWK2-0148SI4 行修正
        // <imode_mail> 要素に <data_svcenter> 要素を追加
        // <imode> 要素に <data_svcenter> 要素を追加
        elementImodeMail.appendChild(elementDataSvcenter);

        // <data_bill> 要素を作成
        Element elementDataBill = plainDocument
            .createElement(ELEMENT_DATA_BILL);
        String bill = textHelper.createBillText(billInfo.getBlrankCd(),
            billInfo.getBillNm());
        // <data_bill> 要素にテキストノードを追加
        elementDataBill.appendChild(plainDocument.createTextNode(bill));
        //CWK2-0148SI4 行修正
        //// <imode_mail> 要素に <data_bill> 要素を追加
        // <imode> 要素に <data_bill> 要素を追加
        elementImodeMail.appendChild(elementDataBill);

        // <data_billshisan> 要素を作成
        Element elementDataBillshisan = plainDocument
            .createElement(ELEMENT_DATA_BILLSHISAN);
        // <data_billshisan> 要素にテキストノードを追加
        if (billInfo.getSisnkaiNm() != null) {
            elementDataBillshisan.appendChild(plainDocument
                .createTextNode(billInfo.getSisnkaiNm()));
        } else {
            elementDataBillshisan.appendChild(plainDocument
                .createTextNode("？？？？？？？？？？"));
        }
        //CWK2-0148SI4 行修正
        //// <imode_mail> 要素に <data_billshisan> 要素を追加
        // <imode> 要素に <data_billshisan> 要素を追加
        elementImodeMail.appendChild(elementDataBillshisan);

        // <data_eng> 要素を作成
        Element elementDataEng = plainDocument.createElement(ELEMENT_DATA_ENG);
        // <data_eng> 要素にテキストノードを追加
        elementDataEng.appendChild(plainDocument.createTextNode("ENG"
            + billInfo.getEngineNm()));
        //CWK2-0148SI4 行修正
        //// <imode_mail> 要素に <data_eng> 要素を追加
        // <imode> 要素に <data_eng> 要素を追加
        elementImodeMail.appendChild(elementDataEng);

        // <data_sagyo> 要素を作成
        Element elementDataSagyo = plainDocument
            .createElement(ELEMENT_DATA_SAGYO);
        // <data_sagyo> 要素にテキストノードを追加
        if (comAlarmBilStatInfo != null
            && !ClientCommonInfo.getInstance().isCustomerUser()
            && comAlarmBilStatInfo.getBilStatSpecifyWorkExist() == 1) {
            // 特定作業
            elementDataSagyo
                .appendChild(plainDocument.createTextNode("特定作業有り"));
        } else {
            elementDataSagyo.appendChild(plainDocument.createTextNode(""));
        }

        //CWK2-0148SI4 行修正
        //// <imode_mail> 要素に <data_sagyo> 要素を追加
        // <imode> 要素に <data_sagyo> 要素を追加
        elementImodeMail.appendChild(elementDataSagyo);

        //CWK2-0148 SI4修正開始
        // <data_teidenmasukuflg> 要素を作成
        Element elementSetubiTeidenmasukuflg = plainDocument
            .createElement(ELEMENT_DATA_SETUBITEIDENMASUKUFLG);
        // <data_teidenmasukuflg> 要素にテキストノードを追加
        if (comAlarmBilStatInfo != null
                && comAlarmBilStatInfo.getBilStatPowerfailMaskExist() == 1) {
            // 停電マスク中
            elementSetubiTeidenmasukuflg
            .appendChild(plainDocument.createTextNode("停電マスク中"));
        } else {
            elementSetubiTeidenmasukuflg.appendChild(plainDocument.createTextNode(""));
        }
        elementImodeMail.appendChild(elementSetubiTeidenmasukuflg);
        //CWK2-0148 SI4修正終了

        // <data_syuturyokunichiij> 要素を作成
        Element elementDataSyuturyokunichiij = plainDocument
            .createElement(ELEMENT_DATA_SYUTURYOKUNICHIIJI);
        // <data_syuturyokunichiij> 要素にテキストノード(システム日時 MM/dd HH:mm)を追加
        SimpleDateFormat format = new SimpleDateFormat("MM/dd HH:mm");
        elementDataSyuturyokunichiij.appendChild(plainDocument
            .createTextNode(format.format(new Date())));
        //CWK2-0148SI4 行修正
        //// <imode_mail> 要素に <data_syuturyokunichiij> 要素を追加
        // <imode> 要素に <data_syuturyokunichiij> 要素を追加
        elementImodeMail.appendChild(elementDataSyuturyokunichiij);

        // <data_teikan> 要素を作成
        Element elementDataTeikan = plainDocument
            .createElement(ELEMENT_DATA_TEIKAN);

        //CWK2-0299SI4 修正開始
//        int size = 0;
//        if (tableRowGroup != null) {
//            size = tableRowGroup.size();
//        }
//        for (int i = 0; i < size; i++) {
//            RegIntMeasDispTableRow tableRow = (RegIntMeasDispTableRow) tableRowGroup
//                .get(i);
//            Element elementDataSetubijyouho = toDataSetubijyouhoElement(
//                plainDocument, tableRow, textHelper);
//            if (elementDataSetubijyouho != null) {
//                // <data_teikan> 要素に <data_setubijyouho> 要素を追加
//                elementDataTeikan.appendChild(elementDataSetubijyouho);
//            }
//        }
        if (tableRow != null) {
            Element elementDataSetubijyouho = toDataSetubijyouhoElement(plainDocument, tableRow, textHelper);
            if (elementDataSetubijyouho != null) {
                // <data_teikan> 要素に <data_setubijyouho> 要素を追加
                elementDataTeikan.appendChild(elementDataSetubijyouho);
            }
        }
        //CWK2-0299SI4 修正終了

        //CWK2-0148SI4 行修正
        //// <imode_mail> 要素に <data_teikan> 要素を追加
        // <imode> 要素に <data_teikan> 要素を追加
        elementImodeMail.appendChild(elementDataTeikan);

        //CWK2-0299SI4 追加開始
        // <data_jikoku> 要素を作成
        Element elementDataJikoku = plainDocument.createElement(ELEMENT_DATA_JIKOKU);
        format = new SimpleDateFormat("HH:mm現在");
        elementDataJikoku.appendChild(plainDocument.createTextNode(format.format(new Date())));
        elementImodeMail.appendChild(elementDataJikoku);
        //CWK2-0299SI4 追加終了

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {

            TransformerFactory tfactory = TransformerFactory.newInstance();
            Transformer transformer = tfactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.ENCODING, ENCODE_XML);
            transformer.transform(new DOMSource(elementImodeMail),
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
     * <p>[概 要] 定間隔計測テーブル「１行」から data_setubijyouho 要素を作成しします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param documentBase ドキュメント
     * @param tableRowGroup 定間隔計測テーブル「１行」
     * @param textHelper テキストヘルパ
     * @return data_setubijyouho 要素
     */
    private static Element toDataSetubijyouhoElement(Document documentBase,
        RegIntMeasDispTableRow tableRowGroup, TextHelper textHelper) {

        if (tableRowGroup == null || tableRowGroup.getTableRow(0).isHidden()) {

            return null;
        }
        ReceptEquipInfoBO receptEquipInfo = tableRowGroup
            .getReceptEquipInfoBO();
        DispEquipInfoBO dispEquipInfo = receptEquipInfo.getDispEquipInfoBO();
        // <data_setubijyouho> 要素を作成
        Element elementDataSetubijyouho = documentBase
            .createElement(ELEMENT_DATA_SETUBIJYOUHO);

        // <data_floor> 要素を作成
        Element elementDataFloor = documentBase
            .createElement(ELEMENT_DATA_FLOOR);

        if (dispEquipInfo.getFloorNm() != null) {
            elementDataFloor.appendChild(documentBase
                .createTextNode(dispEquipInfo.getFloorNm()));
        } else {
            elementDataFloor.appendChild(documentBase.createTextNode("？？？？？"));
        }
        // <data_setubijyouho> 要素に <data_floor> 要素を追加
        elementDataSetubijyouho.appendChild(elementDataFloor);

        if ((tableRowGroup.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_TRANS_STAT_M) != 0) {
            // M系異常
            // <data_mflg> 要素を作成
            Element elementDataMflg = documentBase
                .createElement(ELEMENT_DATA_MFLG);

            elementDataMflg
                .appendChild(documentBase
                    .createTextNode(textHelper
                        .createMonitorReceptStatText(TextHelper.MONITOR_RECEPT_STAT_M)));
            // <data_setubijyouho> 要素に <data_mflg> 要素を追加
            elementDataSetubijyouho.appendChild(elementDataMflg);
        }

        if ((tableRowGroup.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_TRANS_STAT_TEST) != 0) {
            // RE試験中

            // <data_rest> 要素を作成
            Element elementDataRest = documentBase.createElement(ELEMENT_DATA_REST);

            elementDataRest.appendChild(documentBase.createTextNode("ＲＥ試験中"));
            // <data_setubijyouho> 要素に <data_rest> 要素を追加
            elementDataSetubijyouho.appendChild(elementDataRest);
        }
        // 装置名称(共有)
        // <data_setubikyoyuu> 要素を作成
        Element elementDataSetubikyoyuu = documentBase
            .createElement(ELEMENT_DATA_SETUBIKYOYUU);
        if (dispEquipInfo.getDivNm1() != null) {
            elementDataSetubikyoyuu.appendChild(documentBase
                .createTextNode(dispEquipInfo.getDivNm1()));
        }
        // <data_setubijyouho> 要素に <data_setubikyoyuu> 要素を追加
        elementDataSetubijyouho.appendChild(elementDataSetubikyoyuu);

        if (dispEquipInfo.getDivNm2() != null) {
            // 装置名称(個別)
            // <data_setubikobetsu> 要素を作成
            Element elementDataSetubikobetsu = documentBase
                .createElement(ELEMENT_DATA_SETUBIKOBETSU);
            elementDataSetubikobetsu.appendChild(documentBase
                .createTextNode(dispEquipInfo.getDivNm2()));
            // <data_setubijyouho> 要素に <data_setubikobetsu> 要素を追加
            elementDataSetubijyouho.appendChild(elementDataSetubikobetsu);
        }

        // <data_sisankanrikaisya> 要素を作成
        Element elementDataSisankanrikaisya = documentBase
            .createElement(ELEMENT_DATA_SISANKANRIKAISYA);
        if (dispEquipInfo.getSisnkaiNm() != null) {
            // 資産管理会社名称
            elementDataSisankanrikaisya.appendChild(documentBase
                .createTextNode(dispEquipInfo.getSisnkaiNm()));
        } else {
            elementDataSisankanrikaisya.appendChild(documentBase
                .createTextNode("？？？？？？？？？？？？？？？？？？？"));
        }
        // <data_setubijyouho> 要素に <data_sisankanrikaisya> 要素を追加
        elementDataSetubijyouho.appendChild(elementDataSisankanrikaisya);

        // <data_sisankanrijigyousyo> 要素を作成
        Element elementDataSisankanrijigyousyo = documentBase
            .createElement(ELEMENT_DATA_SISANKANRIJIGYOUSYO);
        if (dispEquipInfo.getSisnjgshNm() != null) {
            // 資産管理事業所名称
            elementDataSisankanrijigyousyo.appendChild(documentBase
                .createTextNode(dispEquipInfo.getSisnjgshNm()));
        } else {
            elementDataSisankanrijigyousyo.appendChild(documentBase
                .createTextNode("？？？？？？？？？？？？？？？？？？？"));
        }
        // <data_setubijyouho> 要素に <data_sisankanrijigyousyo> 要素を追加
        elementDataSetubijyouho.appendChild(elementDataSisankanrijigyousyo);

        // <data_gouki> 要素を作成
        Element elementDataGouki = documentBase
            .createElement(ELEMENT_DATA_GOUKI);
        //CWK2-0299SI4 修正開始
//        String goki = "号器：";
//        if (dispEquipInfo.getGoki() != NullValueConstants.INT_NULL) {
//            // 号器
//            goki += String.valueOf(dispEquipInfo.getGoki());
//        }
        // 号器
        String goki = String.valueOf(dispEquipInfo.getGoki());
        //CWK2-0299SI4 修正終了
        elementDataGouki.appendChild(documentBase.createTextNode(goki));
        // <data_setubijyouho> 要素に <data_gouki> 要素を追加
        elementDataSetubijyouho.appendChild(elementDataGouki);

        if (dispEquipInfo.getUnitSu() != NullValueConstants.INT_NULL) {

            // <data_unit> 要素を作成
            Element elementDataUnit = documentBase.createElement(ELEMENT_DATA_UNIT);
            // ユニット数
            String unitSu = "ユニット台数：" + String.valueOf(dispEquipInfo.getUnitSu());
            elementDataUnit.appendChild(documentBase.createTextNode(unitSu));
            // <data_setubijyouho> 要素に <data_unit> 要素を追加
            elementDataSetubijyouho.appendChild(elementDataUnit);
        }
        if ((tableRowGroup.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_EQUIP_STAT_TEST) != 0) {
            // 試験中
            // <data_setubishikenflg> 要素を作成
            Element elementDataSetubishikenflg = documentBase
                .createElement(ELEMENT_DATA_SETUBISHIKENFLG);
            elementDataSetubishikenflg.appendChild(documentBase
                .createTextNode(textHelper.createEquipStatText(TextHelper.EQUIP_STAT_STAT_TEST)));
            // <data_setubijyouho> 要素に <data_setubishikenflg> 要素を追加
            elementDataSetubijyouho.appendChild(elementDataSetubishikenflg);
        }

        if ((tableRowGroup.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_EQUIP_STAT_NEW) != 0) {
            // 新設中
            // <data_setubisinsetsuflg> 要素を作成
            Element elementDataSetubisinsetsuflg = documentBase
                .createElement(ELEMENT_DATA_SETUBISINSETSUFLG);
            elementDataSetubisinsetsuflg.appendChild(documentBase
                .createTextNode(textHelper.createEquipStatText(TextHelper.EQUIP_STAT_STAT_NEW)));
            // <data_setubijyouho> 要素に <data_setubishikenflg> 要素を追加
            elementDataSetubijyouho.appendChild(elementDataSetubisinsetsuflg);
        }

        if ((tableRowGroup.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_EQUIP_STAT_MASK) != 0) {

            // <data_setubikeihoumasukuflg> 要素を作成
            Element elementDataSetubikeihoumasukuflg = documentBase
                .createElement(ELEMENT_DATA_SETUBIKEIHOUMASUKUFLG);
            // 警報マスク中
            elementDataSetubikeihoumasukuflg.appendChild(documentBase
                .createTextNode(textHelper.createEquipStatText(TextHelper.EQUIP_STAT_STAT_MASK)));
            // <data_setubijyouho> 要素に <data_setubikeihoumasukuflg> 要素を追加
            elementDataSetubijyouho
                .appendChild(elementDataSetubikeihoumasukuflg);
        }

        // <data_keiho> 要素を作成
        Element elementDataKeiho = documentBase
            .createElement(ELEMENT_DATA_KEIHO);

        List alarmInfoList = tableRowGroup.getAlarmInfoList();
        int alarmInfoListSize = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListSize; i++) {
            AlarmInfoBO alarmInfo = (AlarmInfoBO) alarmInfoList.get(i);
            // <data_keihonaiyo> 要素を作成
            Element elementDataKeihonaiyo = documentBase
                .createElement(ELEMENT_DATA_KEIHONAIYO);

            // <data_keihost> 要素を作成
            Element elementDataKeihost = documentBase
                .createElement(ELEMENT_DATA_KEIHOST);

            StringBuffer sbAlarmInfoLine1 = new StringBuffer();
            sbAlarmInfoLine1.append(alarmInfo.getKeihousbtNm());
            sbAlarmInfoLine1.append(" ");
            if (alarmInfo.getKyoyuFlg() == KyoyuFlgConstants.EXIST) {
                sbAlarmInfoLine1.append(alarmInfo.getKyoyuFlgNm());
                sbAlarmInfoLine1.append(" ");
            }
            sbAlarmInfoLine1.append(alarmInfo.getKeihouNm());
            // <data_keihost> 要素にテキストノードを追加
            elementDataKeihost.appendChild(documentBase
                .createTextNode(sbAlarmInfoLine1.toString()));

            // <data_keihonaiyo> 要素に <data_keihost> 要素を追加
            elementDataKeihonaiyo.appendChild(elementDataKeihost);
            //v2_2-28 変更開始
            //switch (alarmInfo.getKeihoSibtCd()) {
            int keihoSibtCd = alarmInfo.getKeihoSibtCd();
            switch (keihoSibtCd) {
            //v2_2-28 変更終了
            case KeihoSibtCdConstants.MEAS_THRESHOLD:
                // falls through
            case KeihoSibtCdConstants.TIME_THRESHOLD:
                //v2_2-28 追加開始
                int sotiIfCd = dispEquipInfo.getSotiIfCd();
                int keisokuTansiSbtCd = alarmInfo.getKeisokutansisbtCd();
                String kyokusei = alarmInfo.getKyokusei();
                BigDecimal setteiSbt1 = alarmInfo.getSetteisbt1();
                BigDecimal setteiSbt2 = alarmInfo.getSetteisbt2();
                String keisokuTaniNm = alarmInfo.getKeisokutaniNm();
                String keisokuErrNm = alarmInfo.getKeisokuErrNm();
                int setteiJyotaiSbtCd = alarmInfo.getSetteiJyotaiSbtCd();
                String setteiJyotaiSbtNm = alarmInfo.getSetteiJyotaiSbtNm();

                StringBuffer dataShikiichi1 = new StringBuffer();
                StringBuffer dataShikiichi2 = new StringBuffer();

                // 計測しきい値の場合
                if (keihoSibtCd == KeihoSibtCdConstants.MEAS_THRESHOLD) {
                    dataShikiichi1.append("検出値 ");

                    if (alarmInfo.getKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
                        // 計測エラーCDが正常の場合は検出値/設定値の出力内容を編集する
                        dataShikiichi1.append(TextHelper.createAlarmValue(
                            sotiIfCd, keihoSibtCd, keisokuTansiSbtCd, kyokusei, setteiSbt1));
                        dataShikiichi1.append('　');
                        dataShikiichi1.append(keisokuTaniNm);

                        dataShikiichi2.append("設定値 ");

                        if (setteiJyotaiSbtCd == SetteiJyotaisbtCdConstants.DATA_MAKING) {
                            // 設定値状態識別CDがデータ作成中の場合は設定値ではなく
                            // 設定値状態識別名称を出力する
                            dataShikiichi2.append(setteiJyotaiSbtNm);
                        } else {
                            // 設定値状態識別CDがデータ作成中以外の場合は設定値を出力する
                            dataShikiichi2.append(TextHelper.createAlarmValue(
                                sotiIfCd, keihoSibtCd, keisokuTansiSbtCd, kyokusei, setteiSbt2));
                        }

                        dataShikiichi2.append('　');
                        dataShikiichi2.append(keisokuTaniNm);
                    } else {
                        // 計測エラーCDが正常以外の場合は計測エラー名称を出力し、
                        // 設定値については出力しない
                        dataShikiichi1.append(keisokuErrNm);
                    }
                // 時間しきい値の場合
                } else {
                    // 設定値1を取得している場合のみ出力内容を編集する
                    if (setteiSbt1 != null) {
                        dataShikiichi1.append("設定値1 ");
                        dataShikiichi1.append(TextHelper.createAlarmValue(
                            sotiIfCd, keihoSibtCd, keisokuTansiSbtCd, kyokusei, setteiSbt1));
                        dataShikiichi1.append('　');
                        dataShikiichi1.append(keisokuTaniNm);
                    }

                    // 設定値2を取得している場合のみ出力内容を編集する
                    if (setteiSbt2 != null) {
                        dataShikiichi2.append("設定値2 ");
                        dataShikiichi2.append(TextHelper.createAlarmValue(
                            sotiIfCd, keihoSibtCd, keisokuTansiSbtCd, kyokusei, setteiSbt2));
                        dataShikiichi2.append('　');
                        dataShikiichi2.append(keisokuTaniNm);
                    }
                }

                if (dataShikiichi1.length() > 0) {
                    // 検出値/設定値1の出力内容を編集した場合のみ<data_shikiichi1>要素を
                    // <data_keihonaiyo>要素に追加する
                    Element elementDataShikiichi1
                        = documentBase.createElement(ELEMENT_DATA_SHIKIICHI1);
                    elementDataShikiichi1.appendChild(
                        documentBase.createTextNode(dataShikiichi1.toString()));
                    elementDataKeihonaiyo.appendChild(elementDataShikiichi1);
                }

                if (dataShikiichi2.length() > 0) {
                    // 設定値/設定値2の出力内容を編集した場合のみ<data_shikiichi2>要素を
                    // <data_keihonaiyo>要素に追加する
                    Element elementDataShikiichi2
                        = documentBase.createElement(ELEMENT_DATA_SHIKIICHI2);
                    elementDataShikiichi2.appendChild(
                        documentBase.createTextNode(dataShikiichi2.toString()));
                    elementDataKeihonaiyo.appendChild(elementDataShikiichi2);
                }
                //v2_2-28 追加終了
                //v2_2-28 削除開始
                //String settei1;
                //String settei2;
                //if (alarmInfo.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD) {
                //    settei1 = "検出値 ";
                //    settei2 = "設定値 ";
                //} else {
                //    settei1 = "設定値1 ";
                //    settei2 = "設定値2 ";
                //}
                //
                //if (alarmInfo.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                //    && alarmInfo.getKeisokuErrCd() != KeisokuErrCdConstants.NORMAL) {
                //    // <data_shikiichi1> 要素を作成
                //    Element elementDataShikiichi1 = documentBase
                //    .createElement(ELEMENT_DATA_SHIKIICHI1);
                //
                //    String dataShikiichi1 = settei1
                //        + alarmInfo.getKeisokuErrNm();
                //    elementDataShikiichi1.appendChild(documentBase
                //        .createTextNode(dataShikiichi1));
                //    // <data_keihonaiyo> 要素に <data_shikiichi1> 要素を追加
                //    elementDataKeihonaiyo.appendChild(elementDataShikiichi1);
                //} else {
                //
                //    BigDecimal setteisbt1 = alarmInfo.getSetteisbt1();
                //    BigDecimal setteisbt2 = alarmInfo.getSetteisbt2();
                //
                //    if (setteisbt1 != null
                //            || alarmInfo.getKeihoSibtCd() != KeihoSibtCdConstants.TIME_THRESHOLD) {
                //        // 「設定値が有」 且つ 「時間しきい値警報で無」 場合
                //
                //        // <data_shikiichi1> 要素を作成
                //        Element elementDataShikiichi1 = documentBase
                //        .createElement(ELEMENT_DATA_SHIKIICHI1);
                //
                //        String dataShikiichi1 = settei1
                //            + TextHelper.createAlarmValue(dispEquipInfo
                //                .getSotiIfCd(), alarmInfo.getKeihoSibtCd(),
                //                alarmInfo.getKeisokutansisbtCd(), alarmInfo
                //                    .getKyokusei(), alarmInfo.getSetteisbt1())
                //            + "　" + alarmInfo.getKeisokutaniNm();
                //        elementDataShikiichi1.appendChild(documentBase
                //            .createTextNode(dataShikiichi1));
                //        // <data_keihonaiyo> 要素に <data_shikiichi1> 要素を追加
                //        elementDataKeihonaiyo.appendChild(elementDataShikiichi1);
                //    }
                //
                //    if (setteisbt2 != null
                //            || alarmInfo.getKeihoSibtCd() != KeihoSibtCdConstants.TIME_THRESHOLD) {
                //        // 「設定値が有」 且つ 「時間しきい値警報で無」 場合
                //
                //        // <data_shikiichi2> 要素を作成
                //        Element elementDataShikiichi2 = documentBase
                //            .createElement(ELEMENT_DATA_SHIKIICHI2);
                //        String dataShikiichi2 = settei2
                //            + TextHelper.createAlarmValue(dispEquipInfo
                //                .getSotiIfCd(), alarmInfo.getKeihoSibtCd(),
                //                alarmInfo.getKeisokutansisbtCd(), alarmInfo
                //                    .getKyokusei(), alarmInfo.getSetteisbt2())
                //            + "　" + alarmInfo.getKeisokutaniNm();
                //        elementDataShikiichi2.appendChild(documentBase
                //            .createTextNode(dataShikiichi2));
                //        // <data_keihonaiyo> 要素に <data_shikiichi2> 要素を追加
                //        elementDataKeihonaiyo.appendChild(elementDataShikiichi2);
                //    }
                //}
                //v2_2-28 削除終了
                break;
            default:
                break;
            }
            // <data_keiho> 要素に <data_keihonaiyo> 要素を追加
            elementDataKeiho.appendChild(elementDataKeihonaiyo);
        }
        // <data_setubijyouho> 要素に <data_keiho> 要素を追加
        elementDataSetubijyouho.appendChild(elementDataKeiho);

        // <data_keisoku> 要素を作成
        Element elementDataKeisoku = documentBase
            .createElement(ELEMENT_DATA_KEISOKU);
        List measInfoList = tableRowGroup.getMeasInfoList();
        List measValueList = tableRowGroup.getMeasValueList();
        int measValueListSize = measValueList.size();
        for (int i = 0; i < measValueListSize; i++) {
            MeasInfoBO measInfo = (MeasInfoBO) measInfoList.get(i);
            String measValue = (String) measValueList.get(i);

            String keisokujyouhou = "";
            switch (measInfo.getKeisokuErrCd()) {
            case KeisokuErrCdConstants.NORMAL:
                // falls through
            case KeisokuErrCdConstants.COMMUNICATION_TROUBLE:
                // falls through
            case KeisokuErrCdConstants.MEASUREMENT_VALUE_TROUBLE:
                // falls through
            case KeisokuErrCdConstants.MEASUREMENT_BAD:
                // falls through
            case KeisokuErrCdConstants.REGULATION_DURING:
                // 正常、通信異常、計測値異常、計測不能、業務規制中の場合

                // 計測内容名称
                keisokujyouhou = measInfo
                    .getKeisokuNm();
                break;
            case KeisokuErrCdConstants.INITIAL_VALUE:
                // 未取得の場合

                // 計測値エラー名称"採取中"
                keisokujyouhou = measInfo
                    .getKeisokuErrNm();
                break;
            default:
                // 上記以外

                // 計測値エラー名称"採取中"
                keisokujyouhou = measInfo
                    .getKeisokuErrNm();
                break;
            }
            if (measValue != null && 0 < measValue.length()) {
                keisokujyouhou += " " + measValue;
            }
            // <data_keisokunaiyo> 要素を作成
            Element elementDataKeisokunaiyo = documentBase
                .createElement(ELEMENT_DATA_KEISOKUNAIYO);

            // <data_keisokujyouhou> 要素を作成
            Element elementDataKeisokujyouhou = documentBase
                .createElement(ELEMENT_DATA_KEISOKUJYOUHOU);

            // <data_keisokujyouhou> 要素にテキストノードを追加
            elementDataKeisokujyouhou.appendChild(documentBase
                .createTextNode(keisokujyouhou));

            // <data_keisokunaiyo> 要素に <data_keisokujyouhou> 要素を追加
            elementDataKeisokunaiyo.appendChild(elementDataKeisokujyouhou);

            // <data_keisoku> 要素に <data_keisokunaiyo> 要素を追加
            elementDataKeisoku.appendChild(elementDataKeisokunaiyo);
        }
        List engStrgbatTimeCacheList = tableRowGroup.getEngStrgbatTimeCacheList();
        int engStrgbatTimeCacheListSize = engStrgbatTimeCacheList.size();
        for (int i = 0; i < engStrgbatTimeCacheListSize; i++) {
            RegIntMeasDispCL.EngStrgbatTimeCache timeChache =
                (RegIntMeasDispCL.EngStrgbatTimeCache) engStrgbatTimeCacheList
                .get(i);
            // v3_1-99 変更開始
            //String time = timeChache.getFormatedRunningTimeForImode() + "／"
            //    + timeChache.getFormatedBaseTimeForImode() + "H";
            String time = timeChache.getFormatedBaseTimeForImode() + "H";
            // v3_1-99 変更終了
            if (timeChache.getEngbatsbtCd().equals("E")) {
                // <data_keisokunaiyo> 要素を作成
                Element elementDataKeisokunaiyo = documentBase
                    .createElement(ELEMENT_DATA_KEISOKUNAIYO);

                // <data_engunten> 要素を作成
                Element elementDataEngunten = documentBase
                    .createElement(ELEMENT_DATA_ENGUNTEN);

                // <data_engunten> 要素にテキストノードを追加
                elementDataEngunten.appendChild(documentBase
                    .createTextNode("ENG運転可能時間 " + time));

                // <data_keisokunaiyo> 要素に <data_engunten> 要素を追加
                elementDataKeisokunaiyo.appendChild(elementDataEngunten);

                // <data_keisoku> 要素に <data_keisokunaiyo> 要素を追加
                elementDataKeisoku.appendChild(elementDataKeisokunaiyo);
            } else {
                // <data_keisokunaiyo> 要素を作成
                Element elementDataKeisokunaiyo = documentBase
                    .createElement(ELEMENT_DATA_KEISOKUNAIYO);

                // <data_tikuden> 要素を作成
                Element elementDataTikuden = documentBase
                    .createElement(ELEMENT_DATA_TIKUDEN);

                // <data_tikuden> 要素にテキストノードを追加
                // v3_1-99 変更開始
                //elementDataTikuden.appendChild(documentBase
                //    .createTextNode("蓄電池放電残時間 " + time));
                elementDataTikuden.appendChild(documentBase
                    .createTextNode("蓄電池耐用保持時間 " + time));
                // v3_1-99 変更開始

                // <data_keisokunaiyo> 要素に <data_tikuden> 要素を追加
                elementDataKeisokunaiyo.appendChild(elementDataTikuden);

                // <data_keisoku> 要素に <data_keisokunaiyo> 要素を追加
                elementDataKeisoku.appendChild(elementDataKeisokunaiyo);
            }
        }
        // <data_setubijyouho> 要素に <data_keisoku> 要素を追加
        elementDataSetubijyouho.appendChild(elementDataKeisoku);

        return elementDataSetubijyouho;
    }
}

/*
 * $Log: RegIntMeasDispXMLCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */