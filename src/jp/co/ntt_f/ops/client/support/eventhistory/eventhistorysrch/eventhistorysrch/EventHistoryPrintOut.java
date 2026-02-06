package jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
// CWK2-0040SI4 対応により削除
//import java.util.Iterator;
import java.util.List;
// CWK2-0040SI4 対応により追加
import org.xml.sax.SAXException;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0089SI3 リソース改善 対応により追加
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.XsltHelper;
import jp.co.ntt_f.ops.client.base.util.XsltHelperException;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.util.misc.HtmlUtil;
import jp.co.ntt_f.ops.client.support.common.SComFomatter;
import jp.co.ntt_f.ops.client.support.common.StringSplitter;
import jp.co.ntt_f.ops.client.support.eventhistory.common.EventHistoryComProcess;
import jp.co.ntt_f.ops.client.support.eventhistory.common.EventHistoryDispFormat;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp.EventHistoryDispAlarmCL;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp.EventHistoryDispCP;
// CWK2-0040SI4 対応により追加
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
// CWK2-0250PT2 追加開始
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
// CWK2-0250PT2 追加開始
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventAlarmConfirmInfoGetBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchDataBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchReqBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
// CWK2-0272SI4 追加行
import jp.co.ntt_f.ops.base.util.misc.XMLUtil;
//CWK2-0040SI4 対応により追加 開始
import java.io.ByteArrayOutputStream;
import java.io.StringReader;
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
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
//CWK2-0040SI4 対応により追加 終了

/**
 * <p>[概 要] イベント履歴のHTML帳票を印刷処理をするクラスです。</p>
 * <p>[詳 細] イベント履歴データのXMLファイルを作成して、XSLTファイルを元にHTML帳票を表示します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/02/16 CWK2-0089SI3 リソース改善 対応。
 *            2006/04/20 CWK2-0024FC 対応。
 *            2006/05/01 CWK2-0083FC、CWK2-0141FC 対応。
 *            2006/05/08 CWK2-0251SI4 対応。
 *            2006/05/10 CWK2-0040SI4 対応。
 *            2006/05/31 CWK2-0272SI4 対応。
 *            2006/06/01 CWK2-0028PT2 対応。
 *            2006/06/02 CWK2-0088PT2 対応。
 *            2006/06/05 CWK2-0082PT2 対応。
 *            2006/07/05 CWK2-0250PT2 対応。
 *            2007/01/12 v2_2-33      変更。
 *            2010/12/03 v4-02        対応。</p>
 * <p>Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.</p>
 * @author 千葉 哲也 初版
 * @author 2006/02/16 千葉 哲也 CWK2-0089SI3 リソース改善対応
 * @author 2006/04/05 千葉 哲也 CWK2-0066SI4 バグ修正
 * @author 2006/04/20 山口 優 CWK2-0024FC 対応
 * @author 2006/05/01 山口 優 CWK2-0083FC 対応
 * @author 2006/05/01 山口 優 CWK2-0141FC 対応
 * @author 2006/05/08 山口 優 CWK2-0251SI4 対応
 * @author 2006/05/10 千葉 哲也 CWK2-0040SI4 診断情報出力対応
 * @author 2006/05/31 山口 優 CWK2-0272SI4 帳票印刷エラー対応
 * @author 2006/06/01 山口 優 CWK2-0028PT2 帳票出力項目追加
 * @author 2006/06/02 山口 優 CWK2-0088PT2 イベント区分表示内容変更対応
 * @author 2006/06/05 山口 優 CWK2-0082PT2 警報確認取得項目変更
 * @author 2006/07/05 山口 優 CWK2-0250PT2 警報画面表示日時対応
 * @author 2007/01/12 松島 寿 v2_2-33 変更
 * @author 2010/12/03 宋 正訓 v4-02 対応
 */
public final class EventHistoryPrintOut {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryPrintOut.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "イベント履歴印刷";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(EventHistoryPrintOut.class);

    /**
     * イベント履歴（警告のみ）帳票出力用のXSLT名です。
     */
    private static final String XSLT_ALARM_NAME = "EventHistoryAlarmDetail.xsl";

    // v2_2-33 追加開始
    /**
     * イベント履歴（発生・復旧ペア）帳票出力用のXSLT名です。
     */
    private static final String XSLT_ALARM_PAIR_NAME = "EventHistoryAlarmPairDetail.xsl";
    // v2_2-33 追加終了

    /**
     * イベント履歴一覧（警報のみ）のクラスです。
     */
    private EventHistoryDispAlarmCL eventHstDspAlCL;

    // CWK2-0251SI4 削除開始
//    /**
//     * 定数０です
//     */
//    private static final int ZERO = 0;
    // CWK2-0251SI4 削除終了

    /**
     * 定数半角スペースです
     */
    private static final String HALF_SPACE = " ";

    /**
     * 定数全角スペースです
     */
    private static final String EM_SPACE = "　";

    /**
     * 定数「－」です
     */
    private static final String STR_NULL = "－";

    // CWK2-0250PT2 追加開始
    /**
     * 定数「-」です。
     */
    private static final String STR_NULL_HALF = "-";
    // CWK2-0250PT2 追加終了

    /**
     * 定数「？」です
     */
    private static final String STR_NO_DATA = "？";

    /**
     * 1行の最大文字数です。
     */
    private static final int MAX_ROW_STR_LEN = 60;

    /**
     * 帳票１ページの最大行数です。
     */
    private static final int MAX_PRINT_ROW_LEN = 100;

    /**
     * 最低必要行数です。
     */
    private static final int MIN_NES_ROW_LEN = 7;

    /**
     * 検索条件部分マージン行数です。
     */
    private static final int SRCH_ROW_LEN = 5;

   /**
     * 試験中フラグの表示項目です。
     */
    private static final String[] SIKEN_FLG_STR = {STR_NULL, "試験中"};

    //CWK2-0141FC 修正開始
//    /**
//     * 遠隔試験中フラグの表示項目です。
//     */
//    private static final String[] ENK_SIKEN_FLG_STR = {"試験未実施", "試験実施中"};
    /**
     * 遠隔試験中フラグの表示項目です。
     */
    private static final String[] ENK_SIKEN_FLG_STR = {STR_NULL, "試験中"};
    //CWK2-0141FC 修正終了

    /**
     * 発生・復旧フラグの表示項目です。
     */
    private static final String[] HE_HU_FLG_STR = {"復旧", "発生"};

    /**
     * 警報マスク設定の表示項目です。
     */
    private static final String[] KEIHO_MASK_STR = {"対象外", "対象", "中断"};

    /**
     * 停電マスク設定の表示項目です。
     */
    private static final String[] TIDEN_MASK_STR = {"対象外", "対象", "解除"};

    /**
     * マスク中フラグの表示項目です。
     */
    private static final String[] MASK_FLG_STR = {STR_NULL, "マスク中"};

    /**
     * 停電マスク中フラグの表示項目です。
     */
    private static final String[] TIDEN_MASK_FLG_STR = {STR_NULL, "マスク中", "判断前"};

    /**
     * 放電マスク中フラグの表示項目です。
     */
    private static final String[] HOUDEN_MASK_FLG_STR = {STR_NULL, "マスク中", "判断前"};

    /**
     * エンジンの表示項目です。
     */
    private static final String[] ENGINE_FLG_STR = {"無", "有", "有（共有）", "無（共有）"};


    // CWK2-0040SI4 修正開始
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
     * Position 属性です。
     */
    public static final String ATTRIBUTE_POSITION = "Position";

    /**
     * Length 属性です。
     */
    public static final String ATTRIBUTE_LENGTH = "Length";

    /**
     * form 開始タグです。
     */
    public static final String TAG_START_FORM = "<Form>";

    /**
     * form 終了タグです。
     */
    public static final String TAG_END_FORM = "</Form>";

    /**
     * OperationInf 開始タグです。
     */
    public static final String TAG_START_OPERATION_INF = "<OperationInf>";

    /**
     * OperationInf 終了タグです。
     */
    public static final String TAG_END_OPERATION_INF = "</OperationInf>";

    // CWK2-0040SI4 修正終了

    // CWK2-0024FC 修正開始
//    /**
//     * 警報確認１(確認日時)開始位置です。
//     */
//    private static final int START_KAKUNIN_MDT1 = 0;
//
//    /**
//     * 警報確認５(会社)終了位置です。
//     */
//    private static final int END_KAKU_COMP_NM5 = 35;
    /**
     * 警報確認表示数開始位置です。
     */
    // CWK2-0040SI4 修正行
//    private static final int START_KAKU_COMP = 0;
    // CWK2-0024FC 修正終了

    /**
     * 警報確認表示数です。
     */
    // CWK2-0040SI4 修正行
//    private static final int END_KAKU_COMP = 5;

    /**
     * 帳票データ編集用
     */
    private StringBuffer sbfDataWork = new StringBuffer();

    /**
     * 帳票データ編集用（計測値用）
     */
    private StringBuffer sbfDataWorkKei = new StringBuffer();

    /**
     * 帳票出力データリスト部
     */
    private ArrayList evnetHistoryDataList;

    /**
     * 帳票出力データリスト部
     */
    // CWK2-0040SI4 修正行
//    private ArrayList tableColumnData;

    // CWK2-0040SI4 修正開始
    /**
     * SindanError1 開始タグです。
     */
    public static final String TAG_START_SINDANERR1 = "<Form No=\"10\"><Detail><SindanError1>";

    /**
     * SindanError1 終了タグです。
     */
    public static final String TAG_END_SINDANERR1 = "</SindanError1></Detail></Form>";

    /**
     * SindanError2 開始タグです。
     */
    public static final String TAG_START_SINDANERR2 = "<Form No=\"10\"><Detail><SindanError2>";

    /**
     * SindanError2 終了タグです。
     */
    public static final String TAG_END_SINDANERR2 = "</SindanError2></Detail></Form>";
    // CWK2-0040SI4 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EventHistoryPrintOut() { }

    /**
     * <p>[概 要] XMLを返します。</p>
     * <p>[詳 細] 帳票出力に使用するのXMLファイルの文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqBO              検索条件
     * @param selCnbNm           検索条件（名称）
     * @param selAlKindNm        検索条件（警報種別）
     * @param altAlmEvent        イベント履歴データ（警告のみ）
     * @param functionId         画面ＩＤ
     * @return                   作成されたXMLの文字列
     */
    // v2_2-33 変更開始
    //public String getXml(EventHistorySrchReqBO reqBO, HashMap selCnbNm, ArrayList altAlmEvent, String functionId) {
    public String getXml(EventHistorySrchReqBO reqBO, HashMap selCnbNm,
            HashMap selAlKindNm, ArrayList altAlmEvent, String functionId) {
    //v2_2-33 変更終了
        ArrayList rowmain = null;
        StringBuffer setxml = new StringBuffer();

        setxml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        setxml.append("<?xml-stylesheet type=\"text/xsl\" href=\"");

        // v2_2-33 変更開始
        //setxml.append(XSLT_ALARM_NAME);
        if (reqBO.getOutJoken() == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
            setxml.append(XSLT_ALARM_PAIR_NAME);
        } else {
            setxml.append(XSLT_ALARM_NAME);
        }
        // v2_2-33 変更終了

        setxml.append("\"?>");

        // CWK2-0040SI4 修正開始
//        int printLines = 100;
//        int headLines = 7;
//        int srchLines = 5;
//        int totalLines = 0;
        // CWK2-0040SI4 修正終了

        setxml.append("<main>");
            // リスト検索条件部
            setxml.append("<condition>");
                setxml.append("<srharea>");
                // CWK2-0272SI4 修正行
//                setxml.append(selCnbNm.get(EventHistorySrchResBO.SITEN_NM));
                setxml.append(XMLUtil.createCDATASection(selCnbNm.get(EventHistorySrchResBO.SITEN_NM).toString()));
                setxml.append("</srharea>");
                setxml.append("<srheigyocd>");
                // CWK2-0272SI4 修正行
//                setxml.append(selCnbNm.get(EventHistorySrchResBO.EIGYO_NM));
                setxml.append(XMLUtil.createCDATASection(selCnbNm.get(EventHistorySrchResBO.EIGYO_NM).toString()));
                setxml.append("</srheigyocd>");
                setxml.append("<srhsccd>");
                // CWK2-0272SI4 修正行
//                setxml.append(selCnbNm.get(EventHistorySrchResBO.SC_NM));
                setxml.append(XMLUtil.createCDATASection(selCnbNm.get(EventHistorySrchResBO.SC_NM).toString()));
                setxml.append("</srhsccd>");
                setxml.append("<srhbill>");
                // CWK2-0272SI4 修正行
//                setxml.append(selCnbNm.get(EventHistorySrchResBO.BILL_NM));
                setxml.append(XMLUtil.createCDATASection(selCnbNm.get(EventHistorySrchResBO.BILL_NM).toString()));
                setxml.append("</srhbill>");
                setxml.append("<srhfloorcd>");
                // CWK2-0272SI4 修正行
//                setxml.append(selCnbNm.get(EventHistorySrchResBO.FLOOR_NM));
                setxml.append(XMLUtil.createCDATASection(selCnbNm.get(EventHistorySrchResBO.FLOOR_NM).toString()));
                setxml.append("</srhfloorcd>");
                setxml.append("<srhsotiid>");
                // CWK2-0272SI4 修正行
//                setxml.append(selCnbNm.get(EventHistorySrchResBO.SOTI_NAME1));
                setxml.append(XMLUtil.createCDATASection(selCnbNm.get(EventHistorySrchResBO.SOTI_NAME1).toString()));
                setxml.append("</srhsotiid>");
                setxml.append("<srhsisnkaicd>");
                // CWK2-0272SI4 修正行
//                setxml.append(selCnbNm.get(EventHistorySrchResBO.SISNKAI_NM));
                setxml.append(XMLUtil.createCDATASection(selCnbNm.get(EventHistorySrchResBO.SISNKAI_NM).toString()));
                setxml.append("</srhsisnkaicd>");
                setxml.append("<srhsisnjgshcd>");
                // CWK2-0272SI4 修正行
//                setxml.append(selCnbNm.get(EventHistorySrchResBO.SISNJGSH_NM));
                setxml.append(XMLUtil.createCDATASection(selCnbNm.get(EventHistorySrchResBO.SISNJGSH_NM).toString()));
                setxml.append("</srhsisnjgshcd>");
                setxml.append("<srhsotigncd>");
                // CWK2-0272SI4 修正行
//                setxml.append(selCnbNm.get(EventHistorySrchResBO.SOTIGN_NM));
                setxml.append(XMLUtil.createCDATASection(selCnbNm.get(EventHistorySrchResBO.SOTIGN_NM).toString()));
                setxml.append("</srhsotigncd>");
                setxml.append("<srhstartmdt>");
                // CWK2-0272SI4 修正開始
//                setxml.append(EventHistoryDispFormat.getEventDate(reqBO.getStartDt(), 1)).append(" ");
//                setxml.append(EventHistoryDispFormat.getEventTime(reqBO.getStartDt(), 1));
                setxml.append(XMLUtil.createCDATASection(
                        EventHistoryDispFormat.getEventDate(reqBO.getStartDt(), 1) + " "));
                setxml.append(XMLUtil.createCDATASection(
                        EventHistoryDispFormat.getEventTime(reqBO.getStartDt(), 1)));
                // CWK2-0272SI4 修正終了
                setxml.append("</srhstartmdt>");
                setxml.append("<srhendmdt>");
                // CWK2-0272SI4 修正開始
//                setxml.append(EventHistoryDispFormat.getEventDate(reqBO.getOverDt(), 1)).append(" ");
//                setxml.append(EventHistoryDispFormat.getEventTime(reqBO.getOverDt(), 1));
                setxml.append(XMLUtil.createCDATASection(
                        EventHistoryDispFormat.getEventDate(reqBO.getOverDt(), 1) + " "));
                setxml.append(XMLUtil.createCDATASection(
                        EventHistoryDispFormat.getEventTime(reqBO.getOverDt(), 1)));
                // CWK2-0272SI4 修正終了
                setxml.append("</srhendmdt>");
                setxml.append("<srhevtkbn>");
                // CWK2-0272SI4 修正行
//                setxml.append(getEventKbn(reqBO, selCnbNm));
                // v2_2-33 変更開始
                // setxml.append(XMLUtil.createCDATASection(getEventKbn(reqBO, selCnbNm)));
                setxml.append(XMLUtil.createCDATASection(getEventKbn(reqBO, selCnbNm, selAlKindNm)));
                // v2_2-33 変更終了

                setxml.append("</srhevtkbn>");
            setxml.append("</condition>");

            if (MHH.isDebug()) {
                MHH.debug("印刷名細部列数 ＝ [" + altAlmEvent.size() + "]");
            }

            // CWK2-0040SI4 修正開始
//            // 詳細部分（ヘッダ・リスト）
//            setxml.append("<syousai>");
//                // リスト詳細部
//                setxml.append("<dtllist>");
//                // リストヘッダー部
//                setxml.append("<dtlhead/>");
//                boolean headerFlg = false;
//                boolean detailFlg = false;
//                for (int iLoop = 0; altAlmEvent.size() > iLoop; iLoop++) {
//                    if (iLoop == 0) {
//                        // リスト詳細部
//                        setxml.append("<dtllist>");
//                        setxml.append("<dtlhead/>");
//                        // リストヘッダー部
//                        totalLines = headLines + srchLines;
//                        headerFlg = true;
//                        detailFlg = false;
//                    }
//                    rowmain = new ArrayList((ArrayList) altAlmEvent.get(iLoop));
//                    StringBuffer wkBuffer = new StringBuffer();
//                    int recordLines = makeDetailData(wkBuffer, rowmain);
//                    if (recordLines > printLines - totalLines) {
//                        if (detailFlg) {
//                            setxml.append("<pagebreak1/>").append("\n");
//                            setxml.append("</dtllist>").append("\n");
//
//                            // 新ページを作成
//                            setxml.append("<dtllist>").append("\n");
//                            setxml.append("<dtlhead/>").append("\n");
//                            setxml.append(wkBuffer.toString());
//                            totalLines = headLines + recordLines;
//                            detailFlg = true;
//                            headerFlg = true;
//                        } else {
//                            setxml.append(wkBuffer.toString());
//                            setxml.append("<pagebreak1/>").append("\n");
//                            setxml.append("</dtllist>").append("\n");
//
//                            // 新ページを作成
//                            if (iLoop != altAlmEvent.size() - 1) {
//                                setxml.append("<dtllist>").append("\n");
//                                setxml.append("<dtlhead/>").append("\n");
//                                totalLines = headLines;
//                                headerFlg = true;
//                            } else {
//                                headerFlg = false;
//                            }
//                            detailFlg = false;
//                        }
//                    } else {
//                        setxml.append(wkBuffer.toString());
//                        totalLines = totalLines + recordLines;
//                        detailFlg = true;
//                    }
//                    setxml.append(wkBuffer.toString());
//                }
//                if (headerFlg) {
//                    setxml.append("</dtllist>").append("\n");
//                }
//                setxml.append("</dtllist>");
//            setxml.append("</syousai>");
//        setxml.append("</main>");

            StringBuffer wkBuffer = null;
            // 詳細部分（ヘッダ・リスト）
            setxml.append("<syousai>");
                // リスト詳細部
                setxml.append("<dtllist>");
                // リストヘッダー部
                setxml.append("<dtlhead/>");
                for (int iLoop = 0; altAlmEvent.size() > iLoop; iLoop++) {
                    rowmain  = new ArrayList((ArrayList) altAlmEvent.get(iLoop));
                    wkBuffer = new StringBuffer();

                    // 改ページする場合
                    if (rowmain.get(0).toString().equals("true")) {
                        setxml.append("<pagebreak1/>").append("\n");
                        setxml.append("</dtllist>").append("\n");
                        // 新ページを作成
                        setxml.append("<dtllist>").append("\n");
                        setxml.append("<dtlhead/>").append("\n");
                    }

                    // 詳細部分のデータを設定します。
                    makeDetailData(wkBuffer, rowmain, reqBO.getOutJoken());
                    setxml.append(wkBuffer.toString());
                }
                setxml.append("</dtllist>");
            setxml.append("</syousai>");
        setxml.append("</main>");
        // CWK2-0040SI4 修正終了

        rowmain = null;

        if (MHH.isDebug()) {
            MHH.debug("出力XML ＝ " + setxml);
        }

        return setxml.toString();
    }

    // CWK2-0040SI4 修正開始
    /**
     * <p>[概 要] 詳細データのＨＴＭＬの出力処理を行います。</p>
     * <p>[詳 細] XMLファイルとXSLTファイルを使用してHTMLの帳票を表示します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param setxml   XML文字列
     * @param rowmain  詳細内容リスト
     * @return 詳細データの最大行数
     */
//    public int makeDetailData(StringBuffer setxml, List rowmain) {
//        int iCnt = 0;
//        int cell1Line = 0;
//        int maxLines = 15;
//        String subinm = null;
//        setxml.append("<dtldata>");
//        setxml.append("<eventmd>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</eventmd>");
//
//        setxml.append("<eventt>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</eventt>");
//        setxml.append("<sitennm>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</sitennm>");
//        setxml.append("<eigyonm>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</eigyonm>");
//        setxml.append("<scnm>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</scnm>");
//
//        setxml.append("<billnm>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</billnm>");
//        setxml.append("<sisnkainmbil>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</sisnkainmbil>");
//        setxml.append("<floornm>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</floornm>");
//        setxml.append("<resiken>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</resiken>");
//        subinm = (String)rowmain.get(iCnt++);
//        setxml.append("<sisnkainmset>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</sisnkainmset>");
//        setxml.append("<siken>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</siken>");
//        setxml.append("<subinmgoki>");
//        setxml.append(getSubinmGoki(subinm, (String)rowmain.get(iCnt++)));
//        setxml.append("</subinmgoki>");
//
//        setxml.append("<keihousbtnm>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</keihousbtnm>");
//        setxml.append("<keihounm>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</keihounm>");
//        setxml.append("<taioubunruinm>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</taioubunruinm>");
//        setxml.append("<hehu>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</hehu>");
//
//        ArrayList alWK1 = null;
//        ArrayList alWK2 = null;
//        StringBuffer wkBuffer = null;
//        String[] strWK = null;
//        int ialWK = 0;
//        alWK1 = (ArrayList)rowmain.get(iCnt++);
//        alWK2 = (ArrayList)rowmain.get(iCnt++);
//
//        // 詳細情報の本体部分と値部分を結合する
//        if (alWK1.size() > alWK2.size()) {
//            ialWK = alWK1.size();
//        } else {
//            ialWK = alWK2.size();
//        }
//        strWK = new String[ialWK];
//        for (int i1 = 0; i1 < ialWK; i1++) {
//            if ((i1 <= alWK1.size()) && (i1 <= alWK2.size())) {
//                strWK[i1] = getDetails((String)alWK1.get(i1), (String)alWK2.get(i1));
//            } else if (((i1 <= alWK1.size()) && (i1 > alWK2.size()))) {
//                strWK[i1] = getDetails((String)alWK1.get(i1), "");
//            } else if (((i1 > alWK1.size()) && (i1 <= alWK2.size()))) {
//                strWK[i1] = getDetails("", (String)alWK2.get(i1));
//            } else {
//                strWK[i1] = null;
//            }
//        }
//
//        // 必要な場合改行して整形する
//        for (int i2 = 0; i2 < strWK.length; i2++) {
//            wkBuffer = new StringBuffer();
//            cell1Line = getItemLines(wkBuffer,
//                    MAX_ROW_STR_LEN, strWK[i2], "strdetails", true);
//            setxml.append(wkBuffer.toString());
//        }
//
//        setxml.append("<sindaninfolist>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</sindaninfolist>");
//
//        setxml.append("<keihomskmsk>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</keihomskmsk>");
//        setxml.append("<tidenmskmsk>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</tidenmskmsk>");
//        setxml.append("<ensikenmsk>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</ensikenmsk>");
//        setxml.append("<houdenmsk>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</houdenmsk>");
//        setxml.append("<tushincmsk>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</tushincmsk>");
//
//        setxml.append("<yokukaimd>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</yokukaimd>");
//        setxml.append("<yokukait>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</yokukait>");
//
//        setxml.append("<tidengein>");
//        setxml.append(rowmain.get(iCnt++));
//        setxml.append("</tidengein>");
//
//        // 警報確認部分の作成(1～5)
//        for (int iNo = 1; 6 > iNo; iNo++) {
//            setxml.append("<kakuninmd").append(iNo).append(">");
//            setxml.append(rowmain.get(iCnt++));
//            setxml.append("</kakuninmd").append(iNo).append(">");
//            setxml.append("<kakunint").append(iNo).append(">");
//            setxml.append(rowmain.get(iCnt++));
//            setxml.append("</kakunint").append(iNo).append(">");
//            setxml.append("<termnm").append(iNo).append(">");
//            setxml.append(rowmain.get(iCnt++));
//            setxml.append("</termnm").append(iNo).append(">");
//            setxml.append("<ipaddress").append(iNo).append(">");
//            setxml.append(rowmain.get(iCnt++));
//            setxml.append("</ipaddress").append(iNo).append(">");
//            setxml.append("<kakucompnm").append(iNo).append(">");
//            setxml.append(rowmain.get(iCnt++));
//            setxml.append("</kakucompnm").append(iNo).append(">");
//            setxml.append("<kakubumnnm").append(iNo).append(">");
//            setxml.append(rowmain.get(iCnt++));
//            setxml.append("</kakubumnnm").append(iNo).append(">");
//            setxml.append("<kakuninnm").append(iNo).append(">");
//            setxml.append(rowmain.get(iCnt++));
//            setxml.append("</kakuninnm").append(iNo).append(">");
//        }
//        setxml.append("</dtldata>");
//        return maxLines > cell1Line ? maxLines : cell1Line;
//    }

    /**
     * <p>[概 要] 詳細データのＨＴＭＬの出力処理を行います。</p>
     * <p>[詳 細] XMLファイルとXSLTファイルを使用してHTMLの帳票を表示します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param setxml   XML文字列
     * @param outputCondition 出力条件
     * @param rowmain  詳細内容リスト
     */
    // v2_2-33 変更開始
    //public void makeDetailData(StringBuffer setxml, List rowmain) {
    public void makeDetailData(StringBuffer setxml, List rowmain, int outputCondition) {
    // v2_2-33 変更終了
        int iCnt = 1;
        int iAlarmpttern = Integer.parseInt(rowmain.get(iCnt++).toString());
        String subinm = null;

        setxml.append("<OperationInf>");
        setxml.append("<alarmpattern>");
        // CWK2-0272SI4 修正行
//        setxml.append(iAlarmpttern);
        setxml.append(XMLUtil.createCDATASection(String.valueOf(iAlarmpttern)));
        setxml.append("</alarmpattern>");
        setxml.append("<pageextendflg>");
        // CWK2-0272SI4 修正行
//        setxml.append(rowmain.get(iCnt++));
        setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
        setxml.append("</pageextendflg>");

        // v2_2-33 追加開始
        if (outputCondition == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
            setxml.append("<hukumd>");
            setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
            setxml.append("</hukumd>");
            setxml.append("<hukut>");
            setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
            setxml.append("</hukut>");
            setxml.append("<subinm1>");
            setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
            setxml.append("</subinm1>");
            setxml.append("<subinm2>");
            setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
            setxml.append("</subinm2>");
            setxml.append("<goki>");
            setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
            setxml.append("</goki>");
            setxml.append("<sinsetujotai>");
            setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
            setxml.append("</sinsetujotai>");
            setxml.append("<sikenjotai>");
            setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
            setxml.append("</sikenjotai>");           
            setxml.append("<taiobunrui>");
            setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
            setxml.append("</taiobunrui>");
            setxml.append("<shindanjoho>");
            setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
            setxml.append("</shindanjoho>");
        }
        // v2_2-33 追加終了

        setxml.append("<eventmd>");
        // CWK2-0272SI4 修正行
//        setxml.append(rowmain.get(iCnt++));
        setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
        setxml.append("</eventmd>");
        setxml.append("<eventt>");
        // CWK2-0272SI4 修正行
//        setxml.append(rowmain.get(iCnt++));
        setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
        setxml.append("</eventt>");
        setxml.append("<sitennm>");
        // CWK2-0272SI4 修正行
//        setxml.append(rowmain.get(iCnt++));
        setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
        setxml.append("</sitennm>");
        setxml.append("<eigyonm>");
        // CWK2-0272SI4 修正行
//        setxml.append(rowmain.get(iCnt++));
        setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
        setxml.append("</eigyonm>");
        setxml.append("<scnm>");
        // CWK2-0272SI4 修正行
//        setxml.append(rowmain.get(iCnt++));
        setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
        setxml.append("</scnm>");

        setxml.append("<billnm>");
        // CWK2-0272SI4 修正行
//        setxml.append(rowmain.get(iCnt++));
        setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
        setxml.append("</billnm>");
        setxml.append("<sisnkainmbil>");
        // CWK2-0272SI4 修正行
//        setxml.append(rowmain.get(iCnt++));
        setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
        setxml.append("</sisnkainmbil>");
        setxml.append("<floornm>");
        // CWK2-0272SI4 修正行
//        setxml.append(rowmain.get(iCnt++));
        setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
        setxml.append("</floornm>");
        setxml.append("<resiken>");
        // CWK2-0272SI4 修正行
//        setxml.append(rowmain.get(iCnt++));
        setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
        setxml.append("</resiken>");
        subinm = (String)rowmain.get(iCnt++);
        setxml.append("<sisnkainmset>");
        // CWK2-0272SI4 修正行
//        setxml.append(rowmain.get(iCnt++));
        setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
        setxml.append("</sisnkainmset>");
        setxml.append("<siken>");
        // CWK2-0272SI4 修正行
//        setxml.append(rowmain.get(iCnt++));
        setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
        setxml.append("</siken>");
        setxml.append("<subinmgoki>");
        // CWK2-0272SI4 修正行
//        setxml.append(getSubinmGoki(subinm, (String)rowmain.get(iCnt++)));
        setxml.append(XMLUtil.createCDATASection(getSubinmGoki(subinm, (String)rowmain.get(iCnt++))));
        setxml.append("</subinmgoki>");

        setxml.append("<keihousbtnm>");
        // CWK2-0272SI4 修正行
//        setxml.append(rowmain.get(iCnt++));
        setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
        setxml.append("</keihousbtnm>");
        setxml.append("<keihounm>");
        // CWK2-0272SI4 修正行
//        setxml.append(rowmain.get(iCnt++));
        setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
        setxml.append("</keihounm>");
        setxml.append("<taioubunruinm>");
        // CWK2-0272SI4 修正行
//        setxml.append(rowmain.get(iCnt++));
        setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
        setxml.append("</taioubunruinm>");
        setxml.append("<hehu>");
        // CWK2-0272SI4 修正行
//        setxml.append(rowmain.get(iCnt++));
        setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
        setxml.append("</hehu>");

        // 診断情報の場合
        if (iAlarmpttern == EventHistorySrchDataBO.M_CD_SINDAN) {
            ArrayList alWK2 = (ArrayList)rowmain.get(iCnt++); // 診断情報

            if (alWK2 == null) {
                // 診断情報を設定する
                setxml.append("");
            } else {
                // 診断情報を設定する
                for (int i = 0; i < alWK2.size(); i++) {
                    setxml.append(alWK2.get(i));
                }
            }

        // 診断情報以外の警報の場合
        } else {
            StringBuffer wkBuffer = null;
            ArrayList alWK1 = (ArrayList)rowmain.get(iCnt++); // イベント内容

            // 必要な場合改行して整形する
            for (int i = 0; i < alWK1.size(); i++) {
                wkBuffer = new StringBuffer();
                getItemLines(wkBuffer, MAX_ROW_STR_LEN, (String)alWK1.get(i), "strdetails", true);
                setxml.append(wkBuffer.toString());
            }

            setxml.append("<sindaninfolist>");
            // CWK2-0272SI4 修正行
//            setxml.append(rowmain.get(iCnt++));
            setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
            setxml.append("</sindaninfolist>");

            setxml.append("<keihomskmsk>");
            // CWK2-0272SI4 修正行
//            setxml.append(rowmain.get(iCnt++));
            setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
            setxml.append("</keihomskmsk>");
            setxml.append("<tidenmskmsk>");
            // CWK2-0272SI4 修正行
//            setxml.append(rowmain.get(iCnt++));
            setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
            setxml.append("</tidenmskmsk>");
            setxml.append("<ensikenmsk>");
            // CWK2-0272SI4 修正行
//            setxml.append(rowmain.get(iCnt++));
            setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
            setxml.append("</ensikenmsk>");
            setxml.append("<houdenmsk>");
            // CWK2-0272SI4 修正行
//            setxml.append(rowmain.get(iCnt++));
            setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
            setxml.append("</houdenmsk>");
            setxml.append("<tushincmsk>");
            // CWK2-0272SI4 修正行
//            setxml.append(rowmain.get(iCnt++));
            setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
            setxml.append("</tushincmsk>");
            // CWK2-0028PT2 追加開始
            setxml.append("<bkeimsk>");
//            setxml.append(rowmain.get(iCnt++));
            setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
            setxml.append("</bkeimsk>");
            // CWK2-0028PT2 追加終了

            setxml.append("<yokukaimd>");
            // CWK2-0272SI4 修正行
//            setxml.append(rowmain.get(iCnt++));
            setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
            setxml.append("</yokukaimd>");
            setxml.append("<yokukait>");
            // CWK2-0272SI4 修正行
//            setxml.append(rowmain.get(iCnt++));
            setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
            setxml.append("</yokukait>");

            setxml.append("<tidengein>");
            // CWK2-0272SI4 修正行
//            setxml.append(rowmain.get(iCnt++));
            setxml.append(XMLUtil.createCDATASection((String)rowmain.get(iCnt++)));
            setxml.append("</tidengein>");

            // 警報確認部分の作成(1～5)
            int iKikaku = 0;
            ArrayList altKikaku = null;
            ArrayList altKikakuRow = null;
            ArrayList altKikakuRows = (ArrayList)rowmain.get(iCnt++);

            // 警報確認１～５
            for (int i = 0; i < altKikakuRows.size(); i++) {
                altKikaku = (ArrayList)altKikakuRows.get(i);
                // 警報確認１～３行
                for (int iNo = 0; iNo < altKikaku.size(); iNo++) {
                    iKikaku = 0;
                    altKikakuRow = (ArrayList)altKikaku.get(iNo);
                    // １、２行目
                    if (altKikakuRow.size() == 3) {
                        setxml.append("<kikaku1_info>");
                            setxml.append("<kikaku1>");
                            // CWK2-0272SI4 修正行
//                            setxml.append(altKikakuRow.get(iKikaku++));
                            setxml.append(XMLUtil.createCDATASection((String)altKikakuRow.get(iKikaku++)));
                            setxml.append("</kikaku1>");
                        setxml.append("</kikaku1_info>");
                        setxml.append("<kikaku2_info>");
                            setxml.append("<kikaku2>");
                            // CWK2-0272SI4 修正行
//                            setxml.append(altKikakuRow.get(iKikaku++));
                            setxml.append(XMLUtil.createCDATASection((String)altKikakuRow.get(iKikaku++)));
                            setxml.append("</kikaku2>");
                        setxml.append("</kikaku2_info>");
                        setxml.append("<kikaku3_info>");
                            setxml.append("<kikaku3>");
                            // CWK2-0272SI4 修正行
//                            setxml.append(altKikakuRow.get(iKikaku++));
                            setxml.append(XMLUtil.createCDATASection((String)altKikakuRow.get(iKikaku++)));
                            setxml.append("</kikaku3>");
                        setxml.append("</kikaku3_info>");
                    } else if (altKikakuRow.size() == 1) {
                        // ３行目
                        setxml.append("<kikaku1_info>");
                            setxml.append("<kikaku1>");
                            setxml.append("");
                            setxml.append("</kikaku1>");
                        setxml.append("</kikaku1_info>");
                        setxml.append("<kikaku2_info>");
                            setxml.append("<kikaku2>");
                            setxml.append("");
                            setxml.append("</kikaku2>");
                        setxml.append("</kikaku2_info>");
                        setxml.append("<kikaku3_info>");
                            setxml.append("<kikaku3>");
                            // CWK2-0272SI4 修正行
//                            setxml.append(altKikakuRow.get(iKikaku++));
                            setxml.append(XMLUtil.createCDATASection((String)altKikakuRow.get(iKikaku++)));
                            setxml.append("</kikaku3>");
                        setxml.append("</kikaku3_info>");
                    }
                }
            }
        }
        setxml.append("</OperationInf>");
    }
    // CWK2-0040SI4 修正終了

    /**
     * <p>[概 要] ＨＴＭＬの出力処理を行います。</p>
     * <p>[詳 細] XMLファイルとXSLTファイルを使用してHTMLの帳票を表示します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param setxml               XML文字列
     * @param scrname              画面名
     * @param functionId           画面ＩＤ
     * @param outputCondition      出力条件
     * @throws XsltHelperException HTML取得時に失敗した場合
     * @throws IOException         URLを送ってIE起動に失敗した場合
     */
    // v2_2-33 変更開始
    //public void outputHtml(String setxml, String scrname, String functionId)
    public void outputHtml(String setxml, String scrname, String functionId, int outputCondition)
    // v2_2-33 変更終了
                                                    throws XsltHelperException, IOException {
        final String pass = ClientCommonPathConstants.HTML_PATH + ClientUtil.FILE_SEPARATOR;

        // v2_2-33 変更開始
        //String sethtml = XsltHelper.transform(setxml, XSLT_ALARM_NAME);
        String sethtml;
        if (outputCondition == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
            sethtml = XsltHelper.transform(setxml, XSLT_ALARM_PAIR_NAME);
        } else {
            sethtml = XsltHelper.transform(setxml, XSLT_ALARM_NAME);
        }
        // v2_2-33 変更終了

        //ファイル名の取得します。
        SimpleDateFormat date = new SimpleDateFormat("yyyyMMddHHmmss");
        StringBuffer filename =
                new StringBuffer(pass).append(scrname).append("_").append(date.format(new Date())).append(".html");

        // CWK2-0089 SI3 リソース改善 修正開始
//        // FileOutputStreamクラス宣言します。
//        FileOutputStream fos = null;
//        // FileOutputStreamクラス生成します。
//        fos = new FileOutputStream(filename.toString());
//        fos.write(sethtml.getBytes());
//        HtmlUtil.showie(filename.toString());

        // FileOutputStreamクラス宣言します。
        FileOutputStream fos = null;

        try {

            // FileOutputStreamクラス生成します。
            fos = new FileOutputStream(filename.toString());
            fos.write(sethtml.getBytes());
            HtmlUtil.showie(filename.toString());
        } finally {

            // 出力ストリームがある場合
            if (fos != null) {

                try {

                    // 出力ストリームを閉じる
                    fos.close();
                } catch (IOException e) {

                    // 警告ログを出力
                    WarningLogHelper warningLogHelper = new WarningLogHelper();
                    warningLogHelper.setExecutorName(FUNCTION_NAME);
                    warningLogHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                    warningLogHelper.setMessageId("LZ00110");
                    warningLogHelper.setException(e);
                    warningLogHelper.writeLog();
                }
            }
        }
        // CWK2-0089 SI3 リソース改善 修正終了
    }

    /**
     * <p>[概 要] イベント内容の編集を行います。</p>
     * <p>[詳 細] 帳票の表示幅を元に配列を編集します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo イベント履歴出力項目を格納したBO
     * @param altDetails イベント内容の配列
     * @return 編集後のイベント内容
     */
     private ArrayList editEventDtl(EventHistorySrchDataBO dataBo, ArrayList altDetails) {

        ArrayList altReturn = new ArrayList();

        // イベント履歴中区分が診断情報「5」の場合
        // イベント履歴中区分が試験情報（警報マスク履歴）「7」の場合
        if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_SINDAN
          || dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_TESTMASK) {
            for (int iLoop = 0; iLoop < altDetails.size(); iLoop++) {
                // イベント内容を設定します。
                altReturn.add(EventHistoryDispFormat.replaceFull(
                        (String)altDetails.get(iLoop), 1));
            }
        } else {
            ArrayList alWK = null;

            for (int iLoop = 0; iLoop < altDetails.size(); iLoop++) {
                alWK = (ArrayList)altDetails.get(iLoop);
                // イベント内容を設定します。
                altReturn.add(getDetails(EventHistoryDispFormat.replaceFull((String)alWK.get(0), 1),
                                        EventHistoryDispFormat.replaceFull((String)alWK.get(1), 1)));
            }
        }
        // 表示エリアにあわせて配列を調整
        return altReturn.size() <= 0 ? null : getListLineDev(altReturn, MAX_ROW_STR_LEN);
     }

    /**
     * <p>[概 要] 帳票出力（警報のみ）のデータを取得します。</p>
     * <p>[詳 細] イベント履歴（警報のみ）のデータを帳票出力用のオブジェクトに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cp            メインデータ
     * @param setPrintList    帳票データ
     * @return イベント履歴出力用リスト
     * @throws SAXException SAX 例外の場合
     * @throws IOException IO例外の場合
     * @throws ParserConfigurationException XMLのスキーマが例外の場合
     * @throws SAXException SAX 例外の場合
     * @throws IOException IO例外の場合
     * @throws TransformerException 変換例外の場合
     */
    // CWK2-0040SI4 修正行
//    public ArrayList getPrintListAlarmData(EventHistoryDispCP cp, ArrayList setPrintList) {
    public ArrayList getPrintListAlarmData(EventHistoryDispCP cp, ArrayList setPrintList)
                            throws ParserConfigurationException, SAXException, IOException, TransformerException {

        EventHistorySrchDataBO dataBo = null;
        eventHstDspAlCL = new EventHistoryDispAlarmCL(0);
        evnetHistoryDataList = setEvnetHistoryDataList(cp);

        // Listが設定されている場合、帳票出力用のデータに格納します。
        if (evnetHistoryDataList != null) {

            // CWK2-0040SI4 修正開始
//            // テーブル詳細項目
//            // 件数確認用
//            int rowGrpCount = 0;
//
//            // 件数分テーブル明細データを設定します。
//            for (rowGrpCount = 0; rowGrpCount < evnetHistoryDataList.size(); rowGrpCount++) {
//                // イベント履歴の項目を表示します。
//                dataBo = (EventHistorySrchDataBO)evnetHistoryDataList.get(rowGrpCount);
//                // 帳票出力用リストに格納
//                setPrintList.add(getPrintAlarmListData(dataBo, EventHistoryComProcess.getPrintDetails(dataBo)));
//            }

            // テーブル詳細項目
            // 件数確認用
            int rowGrpCount = 0;
            int iRowCnt = 0;
            int iSumCnt = 0;
            int iMaxRowLen = MAX_PRINT_ROW_LEN - (SRCH_ROW_LEN);
            ArrayList altEventDtl = null;

            setPageReturn(false);

            // 件数分テーブル明細データを設定します。
            for (rowGrpCount = 0; rowGrpCount < evnetHistoryDataList.size(); rowGrpCount++) {

                // イベント履歴の項目を表示します。
                dataBo = (EventHistorySrchDataBO)evnetHistoryDataList.get(rowGrpCount);

                // イベント内容（帳票の幅に合わせて配列数を分割）
                // v2_2-33 変更開始
                if (cp.getOutputCondition() != EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
                    altEventDtl = editEventDtl(dataBo, (ArrayList)EventHistoryComProcess.getPrintDetails(dataBo));
                    altEventDtl = getEventDetails(dataBo, altEventDtl, iMaxRowLen, iRowCnt);
                }
                //altEventDtl = editEventDtl(dataBo, (ArrayList)EventHistoryComProcess.getPrintDetails(dataBo));
                //altEventDtl = getEventDetails(dataBo, altEventDtl, iMaxRowLen, iRowCnt);
                // v2_2-33 変更終了

                // １明細の件数を取得
                iSumCnt = getRowCnt(dataBo, altEventDtl, iMaxRowLen, iRowCnt);

                // 複数行のデータが存在しない場合は１ページとして処理を行う
                if (iSumCnt <= 1) {
                    iSumCnt = 1;    // ページ数
                }

                // 分割処理
                for (int i = 0; i < iSumCnt; i++) {

                    if (i == 0) {
                        // 帳票出力用リストに格納
                        iRowCnt += setPrintAlarmListData(setPrintList, dataBo, altEventDtl, i, cp.getOutputCondition());
                    // １項目が複数ページにまたがる場合
                    } else {
                        // ページ内カウント
                        iRowCnt = 0;
                        // 帳票出力用リストに格納
                        iRowCnt += setPrintAlarmListData2(setPrintList, dataBo, altEventDtl, i, cp.getOutputCondition());
                    }
                    // 件数による補正（枠数の考慮）
                    iRowCnt++;

                    // １ページの最大値を超える場合
                    if (iRowCnt > (iMaxRowLen - MIN_NES_ROW_LEN)) {
                        // 改行フラグを設定
                        iRowCnt = 0;
                        // 改ページ区分
                        setPageReturn(true);
                        iMaxRowLen = MAX_PRINT_ROW_LEN;
                    } else {
                        // 改ページ区分
                        setPageReturn(false);
                    }
                }
            }
            // CWK2-0040SI4 修正終了

            // 件数を表示します。
            if (MHH.isDebug()) {
                MHH.debug("イベント履歴情報表示（帳票出力）:件数" + rowGrpCount);
            }
        }
        eventHstDspAlCL = null;
        return setPrintList;
    }

    /**
     * <p>[概 要] 帳票出力データのリスト部のデータを編集して設定します。</p>
     * <p>[詳 細] イベント履歴 （警報のみ）の出力用に編集した値を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/05/10 CWK2-0040SI4 対応により追加。</p>
     * @param altData 編集後の値格納用
     * @param dataBo イベント履歴出力項目を格納したBO
     * @param altDetails 詳細情報（ページ内）
     * @param rowCnt ページ数
     * @param outputCondition 出力条件
     * @return 帳票データ表示用の配列
     * @throws SAXException SAX 例外の場合
     * @throws IOException IO例外の場合
     */
    // v2_2-33 変更開始
    //private int setPrintAlarmListData2(ArrayList altData, EventHistorySrchDataBO dataBo, List altDetails,
    //        int rowCnt) throws SAXException, IOException {
    private int setPrintAlarmListData2(ArrayList altData, EventHistorySrchDataBO dataBo, List altDetails,
                int rowCnt, int outputCondition) throws SAXException, IOException {
    // v2_2-33 変更終了

        ArrayList tableColumnData = new ArrayList();

        // 改ページ区分
        tableColumnData.add(Boolean.toString(true));
        // 警報パターン
        tableColumnData.add(String.valueOf(dataBo.getAlarmPattern()));
        // ページ跨り区分
        tableColumnData.add(Boolean.toString(true));
        // イベント年月日、時分秒
        tableColumnData.add("");
        tableColumnData.add("");
        // エリア、県域、サービスセンタを設定します。
        tableColumnData.add("");
        tableColumnData.add("");
        tableColumnData.add("");
        // ビル、資産管理会社、フロア、ＲＥ状態を設定します。
        tableColumnData.add("");
        tableColumnData.add("");
        tableColumnData.add("");
        tableColumnData.add("");
        // 設備・号器、資産管理会社を設定します。
        tableColumnData.add("");
        tableColumnData.add("");
        tableColumnData.add("");
        tableColumnData.add("");
        // 警報種別、警報内容、対応区分、発生／復旧を設定します。
        tableColumnData.add("");
        tableColumnData.add("");
        tableColumnData.add("");
        tableColumnData.add("");

        List altDetailsInfo = null;
        List altSindanInfo  = null;
        List altKikaku      = null;

        // 診断情報の場合
        if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_SINDAN) {

            altSindanInfo = new ArrayList();

            if (dataBo.getSindan2() != null
                && rowCnt < dataBo.getSindan2().size()) {
                altSindanInfo = (ArrayList)dataBo.getSindan2().get(rowCnt);
            } else {
                altSindanInfo = null;
            }

            // 診断情報を設定します。
            tableColumnData.add(altSindanInfo);

        // 診断情報以外の警報の場合
        } else {

            altDetailsInfo = new ArrayList();

            if (altDetails != null && rowCnt < altDetails.size()) {
                altDetails = (altDetails == null ? null : (ArrayList)altDetails.get(rowCnt));
            } else {
                altDetails = null;
            }

            // イベント内容を設定します。
            if (altDetails == null || altDetails.size() == 0) {
                altDetailsInfo.add("");
            } else {
                altDetailsInfo = (ArrayList)altDetails;
            }
            tableColumnData.add(altDetailsInfo);

            // 診断情報有無を設定します。
            tableColumnData.add("");

            // 警報マスクを設定します。
            tableColumnData.add("");
            // 停電マスクを設定します。
            tableColumnData.add("");
            // 遠隔試験を設定します。
            tableColumnData.add("");
            // 放電中マスクを設定します。
            tableColumnData.add("");
            // 通信異常診断マスクを設定します。
            tableColumnData.add("");
            // CWK2-0028PT2 追加開始
            // Ｂ系マスクを設定します。
            tableColumnData.add("");
            // CWK2-0028PT2 追加終了
            // 警報画面表示年月日、時分秒を設定します。
            tableColumnData.add("");
            tableColumnData.add("");
            // 停電原因を設定します。
            tableColumnData.add("");

            List altKikakuRow  = null;
            List altKikakuRows = null;
            List altKikakuData = new ArrayList(5);

            if (dataBo.getAlarmConfirmInfoList() != null
                && rowCnt < dataBo.getAlarmConfirmInfoList().size()) {
                altKikaku = (ArrayList)dataBo.getAlarmConfirmInfoList().get(rowCnt);
            } else {
                altKikaku = null;
            }

            // 警報確認項目を表示します。
            if (altKikaku != null && altKikaku.size() > 0) {
                // １ページ目を設定する
                altKikakuRows = new ArrayList(3);

                // 警報確認
                for (int i = 0; i < altKikaku.size(); i++) {

                    altKikakuRow  = new ArrayList(3);
                    List altAlarmConfBo = (ArrayList)altKikaku.get(i);

                    for (int j = 0; j < altAlarmConfBo.size(); j++) {
                        // １行目（警報確認日、警報確認端末名称、警報会社）
                        // ２行目（警報確認時、ＩＰアドレス、部署）
                        // ３行目（担当者）
                        altKikakuRow.add(altAlarmConfBo.get(j));
                    }

                    // １～３行目まで格納
                    altKikakuRows.add(altKikakuRow);

                    // ３行目もしくは最後に格納
                    if (altAlarmConfBo.size() == 1 || (i == altKikaku.size() - 1)) {
                        // 警報確認１～５まで格納
                        altKikakuData.add(altKikakuRows);
                        altKikakuRows = new ArrayList(3);
                    }
                }
            } else {
                altKikakuRows = new ArrayList(3);

                // 項目数（最大で警報確認日時 ～ 担当者まで）
                for (int j = 0; j < 3; j++) {
                    altKikakuRow  = new ArrayList(3);

                    // １行目（警報確認日、警報確認端末名称、警報会社）
                    if (j == 0) {
                        altKikakuRow.add("");
                        altKikakuRow.add("");
                        altKikakuRow.add("");
                    }
                    // １行目を格納
                    altKikakuRows.add(altKikakuRow);
                }
                // 警報確認１を格納
                altKikakuData.add(altKikakuRows);
            }

            // 警報確認の内容を設定
            tableColumnData.add(altKikakuData);
        }

        // 編集したリストを設定
        altData.add(tableColumnData);
        return getMaxLineCnt(altDetails, altSindanInfo, altKikaku, 1);
    }

    /**
     * <p>[概 要] リストの中身を分割して格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/05/10 CWK2-0040SI4 対応により追加。</p>
     * @param altlist 分割前のリスト
     * @param firstRow 最初に格納するリストの個数
     * @param maxRow 通常格納するリストの個数
     * @return 分割格納後の配列２次元
     *          List （全体のリスト）
     *           ┗List （個別のリスト）
     */
    private ArrayList getListDiv(List altlist, int firstRow, int maxRow) {

        int iEndCnt = 0;
        int iAllCnt = 0;
        List altRow = new ArrayList();
        ArrayList altReturn = new ArrayList();

        // 配列を分割
        if (altlist.size() > 0) {
            // １ページ収まる場合（最低行数を考慮）
            if (firstRow >= altlist.size()
                    && firstRow >= MIN_NES_ROW_LEN) {
                iEndCnt = altlist.size();

                // １ページの配列の場合
                for (int i = 0; i < altlist.size(); i++) {
                    altRow.add(altlist.get(i));
                }
                altReturn.add(altRow);

            // 複数ページにまたがる場合
            } else {
                int iStrCnt = iEndCnt;
                boolean isBreak = false;

                iEndCnt = firstRow;

                // １行目の取得配列数を設定
                if (firstRow > altlist.size()) {
                    firstRow = altlist.size();
                }

                // １ページ目の配列（初回に最低行数以下の場合は改ページ）
                if (firstRow >= MIN_NES_ROW_LEN) {
                    for (int i = iStrCnt; i < firstRow; i++) {
                        altRow.add(altlist.get(i));
                    }
                } else {
                    // 最低行数以下は、１番目の配列にnullを挿入
                    for (int i = iStrCnt; i < firstRow; i++) {
                        altRow.add(altlist.get(i));
                    }
                    isBreak = true;
                }

                // １ページ格納
                altReturn.add(altRow);

                // ２ページ以降の配列
                while (!isBreak) {

                    // 開始位置
                    iStrCnt = iEndCnt;

                    // 残りの行数
                    iAllCnt = (altlist.size() - iEndCnt);

                    // 全体件数が０の場合は抜ける
                    if (iAllCnt <= 0) {
                        break;
                    } else if (iAllCnt > maxRow) {
                        iEndCnt = maxRow + iStrCnt;
                    } else {
                        iEndCnt = altlist.size();
                    }

                    altRow = new ArrayList();

                    // ２番目以降を格納
                    for (int j = iStrCnt; j < iEndCnt; j++) {
                        altRow.add(altlist.get(j));
                    }

                    // ２ページ目以降格納
                    altReturn.add(altRow);

                    // 全体の件数が超えている場合は抜ける
                    if (altlist.size() <= iEndCnt) {
                        isBreak = true;
                    }
                }
            }
        }
        return altReturn;
    }

    /**
     * <p>[概 要] 改ページ用に分割して登録します。</p>
     * <p>[詳 細] 診断情報２を編集する為に指定文字にしたがって配列化します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/05/10 CWK2-0040SI4 対応により追加。</p>
     * @param dataBo イベント履歴出力項目を格納したBO
     * @return 診断情報２のリスト
     * @throws ParserConfigurationException XMLのスキーマが例外の場合
     * @throws SAXException SAX 例外の場合
     * @throws IOException IO例外の場合
     * @throws TransformerException 変換例外の場合
     */
    private List getSindanRow(EventHistorySrchDataBO dataBo) throws ParserConfigurationException,
                                                        SAXException, IOException, TransformerException {

        final int iMarkLen = TAG_END_FORM.length();
        final int iStartLen = TAG_START_OPERATION_INF.length();
        final int iEndLen = TAG_START_OPERATION_INF.length();

        int iEnd = 0;
        int iStart = 0;
        int iSIndexOf = 0;
        int iEIndexOf = 0;
        int iSindanLen = 0;
        String strSindanError = "";
        boolean isError = false;

        List altRetrun = new ArrayList();
        StringBuffer sbWK = new StringBuffer();
        StringBuffer sbSindan = new StringBuffer();

//        // 診断情報２を取得
//        for (int i = 0; i < dataBo.getSindan2().size(); i++) {
//
//            sbWK.delete(0, sbWK.length());
//            sbWK.append(dataBo.getSindan2().get(i));
//
//            // エラー有無判断
//            if (((String)dataBo.getErrorCdList().get(i)).equals(ErrorCdConstants.NORMAL)) {
//
//                iIndexOf = sbWK.indexOf(TAG_START_OPERATION_INF);
//
//                // XMLの不要な書式を削除
//                if (iIndexOf != -1 && sbWK.length() > 72) {
//                    sbSindan.append(sbWK.substring((iIndexOf + iStartLen), sbWK.length() - 15));
//                } else {
//                    sbSindan.append(sbWK);
//                }
//            } else {
//                // エラーの場合
//                isError = true;
//                // エラーメッセージ埋め込み
//                sbSindan.append("<Form No=\"5\"><Detail Color=\"15\" Position=\"0\">");
//                sbSindan.append("診断情報取得エラーのため、以降の診断情報が取得できませんでした。");
//                sbSindan.append("</Detail>" + TAG_END_FORM);
//                sbSindan.append("<Form No=\"5\"><Detail Color=\"15\" Position=\"0\">");
//                sbSindan.append("エラー内容：" + dataBo.getMessageNyuList().get(i));
//                sbSindan.append("</Detail>" + TAG_END_FORM);
//                break;
//            }
//        }

        // 診断情報２を取得
        for (int i = 0; i < dataBo.getSindan2().size(); i++) {

            // エラー有無判断
            if (((String)dataBo.getErrorCdList().get(i)).equals(ErrorCdConstants.NORMAL)) {

                altRetrun.add(dataBo.getSindan2().get(i));
            } else {
                // 診断情報２が存在する場合
                if (dataBo.getSindan2().get(i) != null
                    && !dataBo.getSindan2().get(i).equals("")) {
                    altRetrun.add(dataBo.getSindan2().get(i));
                }

                isError = true;
                strSindanError = dataBo.getMessageNyuList().get(i).toString();
                break;
            }
        }

        sbWK.delete(0, sbWK.length());

        // 診断情報の表示書式設定
        sbWK.append(toCheckInfoDispXML(altRetrun));

        iSIndexOf = sbWK.indexOf(TAG_START_OPERATION_INF);
        iEIndexOf = sbWK.indexOf(TAG_END_OPERATION_INF);

        // XMLの不要な書式を削除
        if ((iSIndexOf != -1 && iEIndexOf != -1) && sbWK.length() > 72) {
            sbSindan.append(sbWK.substring((iSIndexOf + iStartLen), sbWK.length() - (iEndLen + 1)));
        } else {
            sbSindan.append(sbWK);
        }

        // エラーコードが存在する場合
        if (isError) {
            // エラーメッセージ埋め込み
            sbSindan.append(TAG_START_SINDANERR1);
            // CWK2-0272SI4 修正行
//            sbSindan.append(strSindanError);
            sbSindan.append(XMLUtil.createCDATASection(strSindanError));
            sbSindan.append(TAG_END_SINDANERR1);
            sbSindan.append(TAG_START_SINDANERR2);
            // CWK2-0272SI4 修正行
//            sbSindan.append(strSindanError);
            sbSindan.append(XMLUtil.createCDATASection(strSindanError));
            sbSindan.append(TAG_END_SINDANERR2);
        }

        altRetrun = new ArrayList();
        iSindanLen = sbSindan.length();

        // 診断情報２を分割してリストに格納
        while (true) {

            sbWK.delete(0, sbWK.length());
            sbWK.append(sbSindan.substring(iStart, iSindanLen));
            iSIndexOf = sbWK.indexOf(TAG_END_FORM);

            // 存在する場合は配列に格納する
            if (iSIndexOf != -1) {
                iEnd = iSIndexOf + iMarkLen;
                altRetrun.add(sbWK.substring(0, iEnd));
                iStart += iEnd;
            } else {
                break;
            }
        }

        return altRetrun;
    }

    /**
     * <p>[概 要] 改ページ用に分割して登録します。</p>
     * <p>[詳 細] 警報確認を配列化します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/05/10 CWK2-0040SI4 対応により追加。</p>
     * @param dataBo イベント履歴出力項目を格納したBO
     * @return 警報確認のリスト
     */
    private List getKikakuRow(EventHistorySrchDataBO dataBo) {

        List altKikaku = new ArrayList();
        List rowList   = new ArrayList();

        // 警報確認項目を表示します。
        if (dataBo.getAlarmConfirmInfoList() != null && dataBo.getAlarmConfirmInfoList().size() > 0) {

            EventAlarmConfirmInfoGetBO alarmConfBo = null;
            List lstAlarmConf = dataBo.getAlarmConfirmInfoList();

            for (int i = 0; i < lstAlarmConf.size(); i++) {
                alarmConfBo = (EventAlarmConfirmInfoGetBO)lstAlarmConf.get(i);

                altKikaku = new ArrayList();
                // １行目（警報確認日、警報確認端末名称、警報会社）
                altKikaku.add(EventHistoryDispFormat.getEventDate(alarmConfBo.getKakuninMdt()));
                // CWK2-0082PT2 修正行
//                altKikaku.add(EventHistoryDispFormat.replaceFullHyphen(alarmConfBo.getTermNm()));
                altKikaku.add(EventHistoryDispFormat.replaceFullHyphen(alarmConfBo.getUserKbnNm()));
                altKikaku.add(EventHistoryDispFormat.replaceFull(alarmConfBo.getKakuCompNm(), 1));
                // 行設定
                rowList.add(altKikaku);

                altKikaku = new ArrayList();
                // ２行目（警報確認時、ＩＰアドレス、部署）
                if (alarmConfBo.getKakuninMdt() != null) {
                    altKikaku.add(EventHistoryDispFormat.getEventTime(alarmConfBo.getKakuninMdt()));
                } else {
                    altKikaku.add(HALF_SPACE);
                }
                altKikaku.add(EventHistoryDispFormat.replaceFull(alarmConfBo.getIpAddress(), 1));
                altKikaku.add(EventHistoryDispFormat.replaceFull(alarmConfBo.getKakuBumnNm(), 1));
                // 行設定
                rowList.add(altKikaku);

                altKikaku = new ArrayList();
                // ３行目（担当者）
                altKikaku.add(EventHistoryDispFormat.replaceFull(alarmConfBo.getKakuninNm(), 1));
                // 行設定
                rowList.add(altKikaku);

            }
        }
        return rowList;
    }

    /**
     * <p>[概 要] 一定の長さで配列を分割します。</p>
     * <p>[詳 細] 長い文字列の場合に指定された長さに分割して配列を作成します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/05/10 CWK2-0040SI4 対応により追加。</p>
     * @param altVal 要素の内容
     * @param itemLen 要素のレングス
     * @return 指定行数で分割された配列
     */
    private static ArrayList getListLineDev(List altVal, int itemLen) {

        ArrayList altReturn = new ArrayList();

        for (int i = 0; i < altVal.size(); i++) {

            String[] temp = StringSplitter.split((String)altVal.get(i), itemLen);

            if (temp != null && temp.length > 0) {
                for (int j = 0; j < temp.length; j++) {
                    altReturn.add(temp[j]);
                }
            }
        }
        return altReturn;
    }

    /**
     * <p>[概 要] イベント内容を改ページ用に分割して設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/05/10 CWK2-0040SI4 対応により追加。</p>
     * @param dataBo イベント履歴出力項目を格納したBO
     * @param details 詳細情報
     * @param iMaxRowLen １ページの最大行数
     * @param sumRow 詳細合計数
     * @return １明細の最大行数
     */
    private ArrayList getEventDetails(EventHistorySrchDataBO dataBo, ArrayList details, int iMaxRowLen, int sumRow) {

        int iDtlCnt = details == null ? 0 : details.size();

        // イベント内容は、共通クラスで判断
        if (iDtlCnt > 0) {
            // リスト分割（イベント内容文字幅で作成）
            details = getListDiv(details, (iMaxRowLen - sumRow), iMaxRowLen);
        }
        return details;
    }

    /**
     * <p>[概 要] 改ページ用に分割して登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/05/10 CWK2-0040SI4 対応により追加。</p>
     * @param dataBo イベント履歴出力項目を格納したBO
     * @param details 詳細情報
     * @param iMaxRowLen １ページの最大行数
     * @param sumRow 詳細合計数
     * @return １明細の最大行数
     * @throws ParserConfigurationException XMLのスキーマが例外の場合
     * @throws SAXException SAX 例外の場合
     * @throws IOException IO例外の場合
     * @throws TransformerException 変換例外の場合
     */
    private int getRowCnt(EventHistorySrchDataBO dataBo, ArrayList details, int iMaxRowLen, int sumRow)
                            throws ParserConfigurationException, SAXException, IOException, TransformerException {

        int iReturn = 0;

        int iDtlCnt = details == null ? 0 : details.size();
        int iSindan = dataBo.getSindan2() == null ? 0 : dataBo.getSindan2().size();
        int iKikaku = dataBo.getAlarmConfirmInfoList() == null ? 0 : dataBo.getAlarmConfirmInfoList().size();

        // イベント内容は、共通クラスで判断
        if (iDtlCnt > 0) {
//            // リスト分割（イベント内容文字幅で作成）
//            details = getListDiv(details, (iMaxRowLen - sumRow), iMaxRowLen);
            // 表示ページ数
            iDtlCnt = details.size();
            // 最大ページを設定
            iReturn = iDtlCnt;
        }
        // 診断情報
        if (iSindan > 0) {
            // リスト分割
            dataBo.setSindan2(getListDiv(
                    getSindanRow(dataBo), (iMaxRowLen - sumRow), iMaxRowLen));
            // 表示ページ数
            iSindan = dataBo.getSindan2().size();
            // 最大ページ数を設定
            iReturn =  iSindan > iReturn ? iSindan : iReturn;
        }
        // 警報確認
        if (iKikaku > 0) {
            // 分割したリストを再登録
            dataBo.setAlarmConfirmInfoList(getListDiv(
                    getKikakuRow(dataBo), (iMaxRowLen - sumRow), iMaxRowLen));
            // 表示ページ数
            iKikaku = dataBo.getAlarmConfirmInfoList().size();
            // 最大ページ数を設定
            iReturn =  iKikaku > iReturn ? iKikaku : iReturn;
        }

        return iReturn;
    }

    /**
     * <p>[概 要] 帳票出力データ（警報のみ）の作成を行います。</p>
     * <p>[詳 細] イベント履歴（警報のみ）の警報履歴項目、警報マスク履歴項目の設定、ソート処理を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cp イベント履歴引継ぎ用オブジェクト
     * @return イベント履歴出力用リスト
     */
    private ArrayList setEvnetHistoryDataList(EventHistoryDispCP cp) {
        // CWK2-0066SI4 修正開始
        // イベント履歴一時格納用リストです。
//        ArrayList tmpEventList = new ArrayList();
        // 警報一時格納用リストです。
        ArrayList tmpKeihoList = new ArrayList();
        // CWK2-0066SI4 修正終了
        // 警告（復旧）一時格納用リストです。
        ArrayList restorationList = new ArrayList();

        // CWK2-0066SI4 修正開始
        // 警報（発生）一時格納用リストです。
        ArrayList outbreakList = null;
        // 診断情報一時格納用リストです。
        ArrayList sindanTempList = null;
        // 警報マスク一時格納用リストです。
        ArrayList maskTempList = null;
        // CWK2-0066SI4 修正終了

        // 診断情報（子監視装置）一時格納用リストです。
        // CWK2-0040SI4 修正行
        ArrayList sindanKoTempList = null;

        // イベント履歴のBOです。
        EventHistorySrchDataBO dataBo = null;
        // 一時格納用リストです。
        ArrayList alDataBoTmp = null;

        // 出力条件を取得します。
        int outputCondition = cp.getOutputCondition();

        // 警報履歴項目です。
        alDataBoTmp = (ArrayList)cp.getEventAlarmHistoryGetList();
        if (alDataBoTmp != null) {
            // CWK2-0066SI4 修正開始
            // 発生警報一時格納用リストです。
            outbreakList = new ArrayList();
            // 復旧警報一時格納用リストです。
            restorationList = new ArrayList();
            // CWK2-0066SI4 修正終了

            for (int i = 0; i < alDataBoTmp.size(); i++) {

                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);

                // 警報履歴項目のイベント区分を設定します
                eventHstDspAlCL.setAlarmHistoryEventKbn(dataBo);

                // CWK2-0066SI4 修正開始
//                // 出力条件（③発生・復旧ペアで発生時間による時系列）の場合の処理です。
//                if (outputCondition == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
//                    // 発生の場合は通常のListに格納します。
//                    if (dataBo.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
//                        // Listに格納します。
//                        tmpEventList.add(dataBo);
//                    // 復旧の場合は、復旧のリストに格納します。
//                    } else if (dataBo.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
//                        // Listに格納します。
//                        restorationList.add(dataBo);
//                    } else {
//                        // 発生復旧エラーです。
//                        if (MHH.isDebug()) {
//                            MHH.debug("発生／復旧フラグエラーです。" + dataBo.getKeihoId());
//                        }
//                    }
//                // 出力条件がペア以外の場合です。
//                } else {
//                    // Listに格納します。
//                    tmpEventList.add(dataBo);
//                }

                // 出力条件が出力条件（①発生・復旧時間での時系列）の場合。
                if (outputCondition == EventHistoryDispCP.OUTPUT_HAHUDT_TIME_SERIES) {

                    // ソートキーを設定
                    // CWK2-0040SI4 修正開始
//                    dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
//                            dataBo.getEventDt(), dataBo.getKeihoId(),
//                                EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg()));
                    dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
                            dataBo.getEventDt(), dataBo.getKeihoId(),
                                EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg(),
                                EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                                EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                    // CWK2-0040SI4 修正終了
                    // Listに格納します。
                    outbreakList.add(dataBo);
                // 出力条件が出力条件（②警報画面表示時間での時系列）の場合。
                } else if (outputCondition == EventHistoryDispCP.OUTPUT_DISPDT_TIME_SERIES) {

                    // ソートキーを設定
                    // CWK2-0250PT2 修正開始
//                    if (dataBo.getYokukaiMdt() == null) {
                    if (dataBo.getYokukaiMdt() == null
                            || (dataBo.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE
                            && dataBo.getKeihoSistCd() == KeihoSistCdConstants.BIZ_RGLT)
                            || dataBo.getKeihousbtCd() == KeihouSbtCdConstants.DT
                            || dataBo.getKeihousbtCd() == KeihouSbtCdConstants.US
                            || dataBo.getKeihousbtCd() == KeihouSbtCdConstants.RE_TESTING) {
                    // CWK2-0250PT2 修正終了
                        // CWK2-0040SI4 修正開始
//                        dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
//                                dataBo.getEventDt(), dataBo.getKeihoId(),
//                                    EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg()));
                        dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
                                dataBo.getEventDt(), dataBo.getKeihoId(),
                                    EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg(),
                                    EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                                    EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                        // CWK2-0040SI4 修正終了
                    } else {
                        // CWK2-0040SI4 修正開始
//                        dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
//                                dataBo.getYokukaiMdt(), dataBo.getKeihoId(),
//                                    EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg()));
                        dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
                                dataBo.getYokukaiMdt(), dataBo.getKeihoId(),
                                    EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg(),
                                    EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                                    EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                        // CWK2-0040SI4 修正終了
                    }
                    // Listに格納します。
                    outbreakList.add(dataBo);
                } else {

                    // 発生の場合は通常のListに格納します。
                    if (dataBo.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                        // ソートキーを設定
                        // CWK2-0040SI4 修正開始
//                        dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
//                                dataBo.getEventDt(), dataBo.getKeihoId(),
//                                    EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg()));
                        dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
                                dataBo.getEventDt(), dataBo.getKeihoId(),
                                EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg(),
                                EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                                EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                        // CWK2-0040SI4 修正終了
                        // Listに格納します。
                        outbreakList.add(dataBo);
                    // 復旧の場合は、復旧のリストに格納します。
                    } else if (dataBo.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                        // Listに格納します。
                        restorationList.add(dataBo);
                    }
                }
                // CWK2-0066SI4 修正終了
            }
        }

        // 警報マスク履歴項目です。
        alDataBoTmp = (ArrayList)cp.getEventAlarmMaskHistoryGetList();
        if (alDataBoTmp != null) {
            // CWK2-0066SI4 修正行
            // 警報マスク一時格納用リストです。
            maskTempList = new ArrayList();
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // 警報マスク履歴項目のイベント区分を設定します
                eventHstDspAlCL.setAlarmMaskHistoryEventKbn(dataBo);
                // CWK2-0066SI4 修正開始
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
//                        dataBo.getEventDt(), dataBo.getKeihoId(),
//                            EventHistorySrchDataBO.S_KBN_BRN_MASK, dataBo.getHeHuFlg()));
                dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_KEIHO_ID,
                            EventHistorySrchDataBO.S_KBN_BRN_MASK, dataBo.getHeHuFlg(),
                            EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                            EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
                // Listに格納します。
//                tmpEventList.add(dataBo);
                maskTempList.add(dataBo);
                // CWK2-0066SI4 修正終了
            }
        }

        // 診断情報のリストを画面間パラメータから取得します。
        alDataBoTmp = (ArrayList)cp.getSindanInfoGetList();
        if (alDataBoTmp != null) {
            // CWK2-0066SI4 修正行
            // 診断情報一時格納用リストです。
            sindanTempList = new ArrayList();
            // CWK2-0040SI4 修正行
            sindanKoTempList  = new ArrayList();

            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // 診断項目のイベント区分を設定します
                eventHstDspAlCL.setSindanInfoHistoryEventKbn(dataBo);
                // CWK2-0066SI4 修正開始
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
//                        dataBo.getEventDt(), dataBo.getKeihoId(),
//                            EventHistorySrchDataBO.S_KBN_BRN_SINDAN, dataBo.getHeHuFlg()));
                dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_KEIHO_ID,
                            EventHistorySrchDataBO.S_KBN_BRN_SINDAN, dataBo.getHeHuFlg(),
                            dataBo.getShindanG(), dataBo.getSotiId(), dataBo.getKoSotiId()));
                // Listに格納します。
//                tmpEventList.add(dataBo);
//                sindanTempList.add(dataBo);
                // CWK2-0066SI4 修正終了

                // CWK2-0040SI4 修正開始
                // 親監視装置の場合
                if (dataBo.getSotiId().equals(dataBo.getKoSotiId())) {
                    sindanTempList.add(dataBo);
                } else {
                    sindanKoTempList.add(dataBo);
                }
                // CWK2-0040SI4 修正終了
            }
        }

        // CWK2-0066SI4 修正開始
//        // 画面表示情報がある場合、ソート処理を実行します。
//        if (tmpEventList != null && tmpEventList.size() > 0) {
//            // ソート処理を行います。
//            tmpEventList = eventHstDspAlCL.sortDataList(tmpEventList, outputCondition);
//
//            // 出力条件（③発生・復旧ペアで発生時間による時系列）の場合の処理です。
//            if (outputCondition == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
//                // 警報（復旧）処理です。
//                if (restorationList != null && restorationList.size() > 0) {
//                    // ソート処理を行います。
//                    restorationList = eventHstDspAlCL.sortDataList(restorationList, outputCondition);
//                    // 発生に紐づくように復旧を画面表示用のリストに設定します。
//                    tmpEventList = eventHstDspAlCL.addRestorationDataList(tmpEventList, restorationList);
//                }
//            // 出力条件（②警報画面表示時間での時系列）の場合は、確認決定日時で並べ替えします。
//            } else if (outputCondition == EventHistoryDispCP.OUTPUT_DISPDT_TIME_SERIES) {
//                // 確認決定日時がNullのデータは、表示対象外とする。
//                tmpEventList = eventHstDspAlCL.dellNullYokukaiMdtDataList(tmpEventList);
//            }
//        }

        // 検索結果が存在する場合
        // CWK2-0040SI4 修正行
        if ((restorationList != null && restorationList.size() > 0)
             || (outbreakList != null && outbreakList.size() > 0)
             || (sindanTempList != null && sindanTempList.size() > 0)
             || (sindanKoTempList != null && sindanKoTempList.size() > 0)
             || (maskTempList != null && maskTempList.size() > 0)) {

             // 警報のリストを設定
             // CWK2-0040SI4 修正行
             tmpKeihoList = EventHistoryComProcess.setKeihoList(
//                     outbreakList, restorationList, sindanTempList, maskTempList);
                     outbreakList, restorationList, sindanTempList, sindanKoTempList,
                                    maskTempList, EventHistorySrchDataBO.LIST_PTN_ALARM);

             // ソート処理を行います。
             tmpKeihoList = EventHistoryComProcess.sortDataList(tmpKeihoList);

             // 開放
             outbreakList    = null;
             restorationList = null;
             sindanTempList  = null;
             maskTempList    = null;
             // CWK2-0066SI4 修正終了
        }
        // イベント履歴のリストに格納されたリストを設定します。
        // CWK2-0066SI4 修正行
//        return tmpEventList;
        return tmpKeihoList;
    }

    /**
     * <p>[概 要] 帳票出力データのリスト部のデータを編集して設定します。</p>
     * <p>[詳 細] イベント履歴 （警報のみ）の出力用に編集した値を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param altData 編集後の値格納用
     * @param dataBo イベント履歴確認項目を格納したBO
     * @param altDetails イベント内容
     * @param rowCnt ページ数
     * @param outputCondition 出力条件
     * @return 帳票データ表示用の配列
     * @throws SAXException SAX 例外の場合
     * @throws IOException IO例外の場合
     */
    // CWK2-0040SI4 修正行
//    private ArrayList getPrintAlarmListData(EventHistorySrchDataBO dataBo, List altDetails) {
    // v2_2-33 変更開始
    //private int setPrintAlarmListData(ArrayList altData, EventHistorySrchDataBO dataBo, List altDetails,
    //        int rowCnt) throws SAXException, IOException {
    private int setPrintAlarmListData(ArrayList altData, EventHistorySrchDataBO dataBo, List altDetails,
                                        int rowCnt, int outputCondition) throws SAXException, IOException {
    // v2_2-33 変更終了

        // CWK2-0040SI4 修正行
        ArrayList tableColumnData = new ArrayList();
        sbfDataWork.delete(0, sbfDataWork.length());
        sbfDataWorkKei.delete(0, sbfDataWorkKei.length());

        // CWK2-0040SI4 修正開始
        // 改ページ区分
        tableColumnData.add(Boolean.toString(isPageReturn()));
        // 警報パターン
        tableColumnData.add(String.valueOf(dataBo.getAlarmPattern()));
        // ページ跨り区分
        tableColumnData.add(Boolean.toString(false));
        // CWK2-0040SI4 修正終了

        // v2_2-33 追加開始
        // 出力条件「発生・復旧ペア」の場合
        if (outputCondition == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
            String wk;
            // 復旧日時を設定
            if (dataBo.getHukuDt() != null || "".equals(dataBo.getHukuDt())) {
                tableColumnData.add(EventHistoryDispFormat.getEventDate(dataBo.getHukuDt(), dataBo.getKeihodtFuSbt()));
                tableColumnData.add(EventHistoryDispFormat.getEventTime(dataBo.getHukuDt(), dataBo.getKeihodtFuSbt()));
            } else {
                tableColumnData.add(HALF_SPACE);
                tableColumnData.add(HALF_SPACE);
            }
            // 設備１を設定
            tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getSotNm1(), 15));
            // 設備２を設定
            tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getSotNm2(), 15));
            // 号器を設定
            wk = EventHistoryDispFormat.replaceInt(dataBo.getGoki());
            if (STR_NULL_HALF.equals(wk)) {
                tableColumnData.add(wk.toString());
            } else {
                tableColumnData.add(StringUtil.leftPadding(wk, HALF_SPACE, 4));
            }
            // 新設状態を設定
            wk = EventHistoryDispFormat.replaceFlg(
                    dataBo.getSinsetuFlg(), EventHistoryDispFormat.getConstValue(
                            EventHistoryDispFormat.SINSETU_FLG_STR,
                            EventHistoryDispFormat.replaceZero(dataBo.getSinsetuFlg())), 3);
            if (STR_NULL.equals(wk)) {
                tableColumnData.add(HALF_SPACE);
            } else {
                tableColumnData.add(wk.toString());
            }
            // 試験状態を設定
            wk = EventHistoryDispFormat.replaceFlg(
                    dataBo.getSikenFlg(), EventHistoryDispFormat.getConstValue(
                            EventHistoryDispFormat.SIKEN_FLG_STR,
                            EventHistoryDispFormat.replaceZero(dataBo.getSikenFlg())), 3);
            if (STR_NULL.equals(wk)) {
                tableColumnData.add(HALF_SPACE);
            } else {
                tableColumnData.add(wk.toString());
            }

            // 対応分類を設定
            String wk2 = EventHistoryDispFormat.replaceFull(dataBo.getTaioubunruiNm(), 15);
            if (STR_NULL.equals(wk2)) {
                tableColumnData.add(HALF_SPACE);
            } else {
                tableColumnData.add(wk2);
            }
            // 診断情報を設定
            wk = EventHistoryDispFormat.checkShindanDisp(dataBo.getShindanG());
            if (EventHistoryDispFormat.SINDAN_STR[1].equals(wk)) {
                tableColumnData.add("有り");
            } else {
                tableColumnData.add(HALF_SPACE);
            }
        }
        // v2_2-33 追加終了
          // イベント履歴中区分が診断情報「5」及び試験情報（警報履歴）「6」及び試験情報（警報マスク履歴）「7」以外の場合
          if (dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_SINDAN
              && dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_TESTRIREKI
              && dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_TESTMASK) {

              // イベント日時を設定
              tableColumnData.add(EventHistoryDispFormat.getEventDate(dataBo.getEventDt(), dataBo.getKeihodtSbt()));
              tableColumnData.add(EventHistoryDispFormat.getEventTime(dataBo.getEventDt(), dataBo.getKeihodtSbt()));
          } else {
              // イベント日時を設定（括弧の表示はしない）
              tableColumnData.add(EventHistoryDispFormat.getEventDate(
                                    dataBo.getEventDt(), KeihoDtSbtFlgConstants.CHG_INFO));
              tableColumnData.add(EventHistoryDispFormat.getEventTime(
                                    dataBo.getEventDt(), KeihoDtSbtFlgConstants.CHG_INFO));
          }

          // エリア、県域、サービスセンタを設定します。
          tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getSitenNm(), 5));
          tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getEigyoNm(), 5));
          tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getScNm(), 10));

          // ビル、資産管理会社、フロア、ＲＥ状態を設定します。
          // v2_2-33 変更開始
          //tableColumnData.add(EventHistoryDispFormat.getDispBillNm(dataBo.getBlrankNm(), dataBo.getBillNm(), 30));
          if (outputCondition == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
              tableColumnData.add(EventHistoryDispFormat.getDispBillNm(dataBo.getBlrankNm(), dataBo.getBillNm(), 13));
          } else {
              tableColumnData.add(EventHistoryDispFormat.getDispBillNm(dataBo.getBlrankNm(), dataBo.getBillNm(), 30));
          }
          // v2_2-33 変更終了
          tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmBil(), 30));
          tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getFloorNm(), 5));
          tableColumnData.add(EventHistoryDispFormat.replaceFlg(dataBo.getResikenFlg(),
                                    EventHistoryDispFormat.getConstValue(SIKEN_FLG_STR,
                                                  EventHistoryDispFormat.replaceZero(dataBo.getResikenFlg())), 3));

        // CWK2-0040SI4 修正開始
//          // 設備・号器、資産管理会社、設備状態を設定します。
//          sbfDataWork.append(getDispSetsubiCommon(dataBo.getSotNm2()));
//          sbfDataWork.append(HALF_SPACE).append(EventHistoryDispFormat.replaceFull(dataBo.getSotNm1(), 15));
//          tableColumnData.add(sbfDataWork.toString());
//          sbfDataWork.delete(0, sbfDataWork.length());
//          // CWK2-0083FC 修正行
////          tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmSet(), 30));
//          tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmSet(), 20));
//          tableColumnData.add(EventHistoryDispFormat.getDispSetsubijyotaiNm(
//                                                                dataBo.getSikenFlg(), dataBo.getSinsetuFlg()));
//          // 号器
//          tableColumnData.add(EventHistoryDispFormat.replaceInt(dataBo.getGoki(), 1));

        // 設備・号器、資産管理会社、設備状態を設定します。
        // 診断情報でないもしくは、診断情報で親監視装置の場合
        if (dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_SINDAN
               || (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_SINDAN
                    && dataBo.getSotiId().equals(dataBo.getKoSotiId()))) {

            sbfDataWork.append(EventHistoryDispFormat.replaceFull(dataBo.getSotNm1(), 15));
            sbfDataWork.append(HALF_SPACE).append(getDispSetsubiCommon(dataBo.getSotNm2()));
            tableColumnData.add(sbfDataWork.toString());
            sbfDataWork.delete(0, sbfDataWork.length());
            tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmSet(), 20));
            tableColumnData.add(EventHistoryDispFormat.getDispSetsubijyotaiNm(
                                                                dataBo.getSikenFlg(), dataBo.getSinsetuFlg()));
            // 号器
            tableColumnData.add(EventHistoryDispFormat.replaceInt(dataBo.getGoki(), 1));
        } else {

            sbfDataWork.append(EventHistoryDispFormat.replaceFull(dataBo.getKoSotiNm1(), 15));
            sbfDataWork.append(HALF_SPACE).append(getDispSetsubiCommon(dataBo.getKoSotiNm2()));
            tableColumnData.add(sbfDataWork.toString());
            sbfDataWork.delete(0, sbfDataWork.length());
            tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmSet(), 20));
            tableColumnData.add(EventHistoryDispFormat.getDispSetsubijyotaiNm(
                                                                dataBo.getSikenFlg(), dataBo.getSinsetuFlg()));
            // 号器
            tableColumnData.add(EventHistoryDispFormat.replaceInt(dataBo.getKoGoki(), 1));
        }
        // CWK2-0040SI4 修正終了

          // イベント履歴中区分が診断情報「5」の場合
          if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_SINDAN) {
              // 警報種別、警報内容、対応区分、発生／復旧を設定します。
              tableColumnData.add("診断情報");
              tableColumnData.add(STR_NULL);
              tableColumnData.add(STR_NULL);
              tableColumnData.add(STR_NULL);
          // イベント履歴中区分が試験情報（警報マスク履歴）「7」の場合
          } else if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_TESTMASK) {
              // 警報種別、警報内容、対応区分、発生／復旧を設定します。
              tableColumnData.add("試験情報");
              tableColumnData.add(STR_NULL);
              tableColumnData.add(STR_NULL);
              tableColumnData.add(STR_NULL);
          } else {
              // 警報種別、警報内容、対応区分、発生／復旧を設定します。
              tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getKeihousbtNm(), 10));
              // v2_2-33 変更開始
              //tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getKeihouNm(), 5));
              if (outputCondition == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
                  String wk = EventHistoryDispFormat.replaceFull(dataBo.getKeihouNm(), 5);
                  if (STR_NULL.equals(wk)) {
                      tableColumnData.add(HALF_SPACE);
                  } else {
                      tableColumnData.add(wk);
                  }
              } else {
                  tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getKeihouNm(), 5));
              }
              // v2_2-33 変更終了
              tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getTaioubunruiNm(), 15));
              tableColumnData.add(EventHistoryDispFormat.replaceFlg(dataBo.getHeHuFlg(),
                       EventHistoryDispFormat.getConstValue(
                               HE_HU_FLG_STR, EventHistoryDispFormat.replaceZero(dataBo.getHeHuFlg())), 2));
          }

          // CWK2-0040SI4 修正開始
//          ArrayList altDetailsInfo = new ArrayList();
//          ArrayList altDetailsInfoVal = new ArrayList();
//
//          // 詳細情報を設定します。
//          if (altDetails == null || altDetails.size() == 0) {
//              altDetailsInfo.add(STR_NULL);     // 詳細情報
//              altDetailsInfoVal.add(EM_SPACE);  // 詳細情報計測値
//          } else {
//              // イベント履歴中区分が診断情報「5」の場合
//              // イベント履歴中区分が試験情報（警報マスク履歴）「7」の場合
//              if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_SINDAN
//                || dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_TESTMASK) {
//                  for (int iLoop = 0; iLoop < altDetails.size(); iLoop++) {
//                      // 詳細情報を設定します。
//                      altDetailsInfo.add(EventHistoryDispFormat.replaceFull(
//                              (String)altDetails.get(iLoop), 1));
//                      // 詳細情報の計測値を設定します。
//                      altDetailsInfoVal.add("");
//                  }
//              } else {
//                  for (int iLoop = 0; iLoop < altDetails.size(); iLoop++) {
//                      alWK = (ArrayList)altDetails.get(iLoop);
//                      // 詳細情報を設定します。
//                      altDetailsInfo.add(EventHistoryDispFormat.replaceFull((String)alWK.get(0), 1));
//                      // 詳細情報の計測値を設定します。
//                      altDetailsInfoVal.add(EventHistoryDispFormat.replaceFull((String)alWK.get(1), 1));
//                  }
//              }
//          }
//          tableColumnData.add(altDetailsInfo);
//          tableColumnData.add(altDetailsInfoVal);
//
//          // 診断情報を設定します。
//          tableColumnData.add(EventHistoryDispFormat.checkShindanInfo(dataBo.getShindanG()));
//
//          // 警報マスクを設定します。
//          sbfDataWork.append(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMskFlg(),
//                                  EventHistoryDispFormat.getConstValue(KEIHO_MASK_STR,
//                                                EventHistoryDispFormat.replaceZero(dataBo.getKeihoMskFlg())), 1));
//
//          // CWK2-0066SI4 修正開始
//          tableColumnData.add(sbfDataWork.append(" ").append(
//                  EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMskcFlg(),
//                      EventHistoryDispFormat.getConstValue(
//                              MASK_FLG_STR, EventHistoryDispFormat.replaceZero(dataBo.getKeihoMskcFlg())), 1)));
//
//          sbfDataWork.append(" ").append(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMskcFlg(),
//                  EventHistoryDispFormat.getConstValue(MASK_FLG_STR,
//                                            EventHistoryDispFormat.replaceZero(dataBo.getKeihoMskcFlg())), 1));
//
//          tableColumnData.add(sbfDataWork.toString());
//          // CWK2-0066SI4 修正終了
//
//          sbfDataWork.delete(0, sbfDataWork.length());
//
//          // 停電マスクを設定します。
//          sbfDataWork.append(EventHistoryDispFormat.replaceFlg(dataBo.getTidenmskFlg(),
//                      EventHistoryDispFormat.getConstValue(
//                              TIDEN_MASK_STR, EventHistoryDispFormat.replaceZero(dataBo.getTidenmskFlg())), 1));
//
//          // CWK2-0066SI4 修正開始
//          tableColumnData.add(sbfDataWork.append(" ").append(
//                  EventHistoryDispFormat.replaceFlg(dataBo.getTidenmskcFlg(),
//                  EventHistoryDispFormat.getConstValue(
//                          TIDEN_MASK_FLG_STR, EventHistoryDispFormat.replaceZero(dataBo.getTidenmskcFlg())), 1)));
//
//          sbfDataWork.append(" ").append(EventHistoryDispFormat.replaceFlg(dataBo.getTidenmskcFlg(),
//                  EventHistoryDispFormat.getConstValue(TIDEN_MASK_FLG_STR,
//                                            EventHistoryDispFormat.replaceZero(dataBo.getTidenmskcFlg())), 1));
//
//          tableColumnData.add(sbfDataWork.toString());
//          // CWK2-0066SI4 修正終了
//
//          sbfDataWork.delete(0, sbfDataWork.length());
//
//          // 遠隔試験を設定します。
//          tableColumnData.add(EventHistoryDispFormat.replaceFlg(dataBo.getEnsikenFlg(),
//                                  EventHistoryDispFormat.getConstValue(ENK_SIKEN_FLG_STR,
//                                                EventHistoryDispFormat.replaceZero(dataBo.getEnsikenFlg())), 1));
//
//          // 放電中マスクを設定します。
//          tableColumnData.add(EventHistoryDispFormat.replaceFlg(dataBo.getHoudenFlg(),
//                  EventHistoryDispFormat.getConstValue(
//                          HOUDEN_MASK_FLG_STR, EventHistoryDispFormat.replaceZero(dataBo.getHoudenFlg())), 1));
//
//          // 通信異常診断マスクを設定します。
//          tableColumnData.add(EventHistoryDispFormat.replaceFlg(dataBo.getTushincFlg(),
//                  EventHistoryDispFormat.getConstValue(
//                          MASK_FLG_STR, EventHistoryDispFormat.replaceZero(dataBo.getTushincFlg())), 1));
//
//          // 警報画面表示日時を設定します。
//          // CWK2-0251SI4 修正開始
//          tableColumnData.add(EventHistoryDispFormat.getEventDate(dataBo.getYokukaiMdt(), dataBo.getKeihodtSbt()));
//          // CWK2-0024FC 修正開始
////          tableColumnData.add(EventHistoryDispFormat.getEventTime(dataBo.getYokukaiMdt(), dataBo.getKeihodtSbt()));
//          if (dataBo.getYokukaiMdt() != null) {
//            tableColumnData.add(EventHistoryDispFormat.getEventTime(dataBo.getYokukaiMdt(), dataBo.getKeihodtSbt()));
//          } else {
//              tableColumnData.add(HALF_SPACE);
//          }
//          // CWK2-0024FC 修正終了
//          tableColumnData.add(EventHistoryDispFormat.getEventDate(dataBo.getYokukaiMdt()));
//          if (dataBo.getYokukaiMdt() != null) {
//              tableColumnData.add(EventHistoryDispFormat.getEventTime(dataBo.getYokukaiMdt()));
//          } else {
//              tableColumnData.add(HALF_SPACE);
//          }
//          // CWK2-0251SI4 修正終了
//
//          // CWK2-0040SI4 修正開始
//          // 停電原因を設定します。
//          tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getTidenGein(), 10));
//
//          // 警報確認項目を表示します。
//          if (dataBo.getAlarmConfirmInfoList() != null && dataBo.getAlarmConfirmInfoList().size() > 0) {
//              int iLen = 0;
//              EventAlarmConfirmInfoGetBO alarmConfBo = null;
//              Iterator itrAlarmConf = dataBo.getAlarmConfirmInfoList().iterator();
//              while (itrAlarmConf.hasNext()) {
//                  iLen++;
//                  alarmConfBo = (EventAlarmConfirmInfoGetBO)itrAlarmConf.next();
//
//                  // 警報確認日時を設定します。
//                  // CWK2-0251SI4 修正開始
////                  tableColumnData.add(EventHistoryDispFormat.getEventDate(alarmConfBo.getKakuninMdt(), ZERO));
////                  // CWK2-0024FC 修正開始
//////                  tableColumnData.add(EventHistoryDispFormat.getEventTime(alarmConfBo.getKakuninMdt(), ZERO));
////                  if (alarmConfBo.getKakuninMdt() != null) {
////                      tableColumnData.add(EventHistoryDispFormat.getEventTime(alarmConfBo.getKakuninMdt(), ZERO));
////                  } else {
////                      tableColumnData.add(HALF_SPACE);
////                  }
////                  // CWK2-0024FC 修正終了
//                  tableColumnData.add(EventHistoryDispFormat.getEventDate(alarmConfBo.getKakuninMdt()));
//                  if (alarmConfBo.getKakuninMdt() != null) {
//                      tableColumnData.add(EventHistoryDispFormat.getEventTime(alarmConfBo.getKakuninMdt()));
//                  } else {
//                      tableColumnData.add(HALF_SPACE);
//                  }
//                  // CWK2-0251SI4 修正終了
//
//                  // 警報確認端末名称、IPアドレスを設定します。
//                  tableColumnData.add(EventHistoryDispFormat.replaceFullHyphen(alarmConfBo.getTermNm()));
//                  tableColumnData.add(EventHistoryDispFormat.replaceFull(alarmConfBo.getIpAddress(), 1));
//
//                  // 警報会社、部署、担当者を設定します。
//                  tableColumnData.add(EventHistoryDispFormat.replaceFull(alarmConfBo.getKakuCompNm(), 1));
//                  tableColumnData.add(EventHistoryDispFormat.replaceFull(alarmConfBo.getKakuBumnNm(), 1));
//                  tableColumnData.add(EventHistoryDispFormat.replaceFull(alarmConfBo.getKakuninNm(), 1));
//              }
//              // 警報確認項目が５件に満たない場合は補填する。
//              if (iLen < END_KAKU_COMP) {
//                  for (int i = iLen; i < END_KAKU_COMP; i++) {
//                      // CWK2-0024FC 修正行
////                      tableColumnData.add(STR_NULL);
//                      tableColumnData.add(HALF_SPACE);
//                      tableColumnData.add(STR_NULL);
//                      tableColumnData.add(STR_NULL);
//                      tableColumnData.add(STR_NULL);
//                      tableColumnData.add(STR_NULL);
//                      tableColumnData.add(STR_NULL);
//                      tableColumnData.add(STR_NULL);
//                  }
//              }
//          } else {
//              // 警報確認項目を初期化します。
//              // CWK2-0024FC 修正開始
////              for (int i = START_KAKUNIN_MDT1; i < END_KAKU_COMP_NM5; i++) {
////                  tableColumnData.add(STR_NULL);
////              }
//              for (int i = START_KAKU_COMP; i < END_KAKU_COMP; i++) {
//                  tableColumnData.add(STR_NULL);
//                  tableColumnData.add(HALF_SPACE);
//                  tableColumnData.add(STR_NULL);
//                  tableColumnData.add(STR_NULL);
//                  tableColumnData.add(STR_NULL);
//                  tableColumnData.add(STR_NULL);
//                  tableColumnData.add(STR_NULL);
//              }
//              // CWK2-0024FC 修正終了
//          }

        List altSindanInfo  = null;
        List altDetailsInfo = null;
        List altKikaku      = null;

        // 診断情報の場合
        if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_SINDAN) {

            altSindanInfo = new ArrayList();

            if (dataBo.getSindan2() != null
                && rowCnt < dataBo.getSindan2().size()) {
                altSindanInfo = (ArrayList)dataBo.getSindan2().get(rowCnt);
            } else {
                altSindanInfo = null;
            }

            // 診断情報を設定します。
            tableColumnData.add(altSindanInfo);

        // 診断情報以外の警報の場合
        } else {

            altDetailsInfo = new ArrayList();

            if (altDetails != null && rowCnt < altDetails.size()) {
              altDetails = (altDetails == null ? null : (ArrayList)altDetails.get(rowCnt));
            } else {
              altDetails = null;
            }

            // イベント内容を設定します。
            if (altDetails == null || altDetails.size() == 0) {
                altDetailsInfo.add(STR_NULL);
            } else {
                altDetailsInfo = (ArrayList)altDetails;
            }

            tableColumnData.add(altDetailsInfo);

            // 診断情報を設定します。
            tableColumnData.add(EventHistoryDispFormat.checkShindanInfo(dataBo.getShindanG()));

            sbfDataWork.delete(0, sbfDataWork.length());

            // 警報マスクを設定します。
            sbfDataWork.append(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMskFlg(),
                                  EventHistoryDispFormat.getConstValue(KEIHO_MASK_STR,
                                                EventHistoryDispFormat.replaceZero(dataBo.getKeihoMskFlg())), 1));

            sbfDataWork.append(" ").append(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMskcFlg(),
                  EventHistoryDispFormat.getConstValue(MASK_FLG_STR,
                                            EventHistoryDispFormat.replaceZero(dataBo.getKeihoMskcFlg())), 1));

            tableColumnData.add(sbfDataWork.toString());

            sbfDataWork.delete(0, sbfDataWork.length());

            // 停電マスクを設定します。
            sbfDataWork.append(EventHistoryDispFormat.replaceFlg(dataBo.getTidenmskFlg(),
                        EventHistoryDispFormat.getConstValue(
                                TIDEN_MASK_STR, EventHistoryDispFormat.replaceZero(dataBo.getTidenmskFlg())), 1));

            sbfDataWork.append(" ").append(EventHistoryDispFormat.replaceFlg(dataBo.getTidenmskcFlg(),
                    EventHistoryDispFormat.getConstValue(TIDEN_MASK_FLG_STR,
                                              EventHistoryDispFormat.replaceZero(dataBo.getTidenmskcFlg())), 1));

            tableColumnData.add(sbfDataWork.toString());

            sbfDataWork.delete(0, sbfDataWork.length());

            // 遠隔試験を設定します。
            tableColumnData.add(EventHistoryDispFormat.replaceFlg(dataBo.getEnsikenFlg(),
                                  EventHistoryDispFormat.getConstValue(ENK_SIKEN_FLG_STR,
                                                EventHistoryDispFormat.replaceZero(dataBo.getEnsikenFlg())), 1));

            // 放電中マスクを設定します。
            tableColumnData.add(EventHistoryDispFormat.replaceFlg(dataBo.getHoudenFlg(),
                  EventHistoryDispFormat.getConstValue(
                          HOUDEN_MASK_FLG_STR, EventHistoryDispFormat.replaceZero(dataBo.getHoudenFlg())), 1));

            // 通信異常診断マスクを設定します。
            tableColumnData.add(EventHistoryDispFormat.replaceFlg(dataBo.getTushincFlg(),
                  EventHistoryDispFormat.getConstValue(
                          MASK_FLG_STR, EventHistoryDispFormat.replaceZero(dataBo.getTushincFlg())), 1));

            // CWK2-0028PT2 追加開始
            // Ｂ系マスクを設定します。
            tableColumnData.add(EventHistoryDispFormat.replaceFlg(dataBo.getBkeiFlg(),
                  EventHistoryDispFormat.getConstValue(
                          MASK_FLG_STR, EventHistoryDispFormat.replaceZero(dataBo.getBkeiFlg())), 1));
            // CWK2-0028PT2 追加終了

            // CWK2-0250PT2 修正開始
//            tableColumnData.add(EventHistoryDispFormat.getEventDate(dataBo.getYokukaiMdt()));
//
//            // 有効開始日付
//            if (dataBo.getYokukaiMdt() != null) {
//                tableColumnData.add(EventHistoryDispFormat.getEventTime(dataBo.getYokukaiMdt()));
//            } else {
//                tableColumnData.add(HALF_SPACE);
//            }
            if ((dataBo.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE
                    && dataBo.getKeihoSistCd() == KeihoSistCdConstants.BIZ_RGLT)
                    || dataBo.getKeihousbtCd() == KeihouSbtCdConstants.DT
                    || dataBo.getKeihousbtCd() == KeihouSbtCdConstants.US
                    || dataBo.getKeihousbtCd() == KeihouSbtCdConstants.RE_TESTING) {
                tableColumnData.add(STR_NULL_HALF);
                tableColumnData.add(HALF_SPACE);
            } else {
                tableColumnData.add(EventHistoryDispFormat.getEventDate(dataBo.getYokukaiMdt()));

                // 有効開始日付
                if (dataBo.getYokukaiMdt() != null) {
                    tableColumnData.add(EventHistoryDispFormat.getEventTime(dataBo.getYokukaiMdt()));
                } else {
                    tableColumnData.add(HALF_SPACE);
                }
            }
            // CWK2-0250PT2 修正終了

            // 停電原因を設定します。
            tableColumnData.add(EventHistoryDispFormat.replaceFull(dataBo.getTidenGein(), 10));

            // 警報確認格納用
            List altKikakuRow  = null;
            List altKikakuRows = null;
            List altKikakuData = new ArrayList(5);

            if (dataBo.getAlarmConfirmInfoList() != null
                && rowCnt < dataBo.getAlarmConfirmInfoList().size()) {
                altKikaku = (ArrayList)dataBo.getAlarmConfirmInfoList().get(rowCnt);
            } else {
                altKikaku = null;
            }

            // 警報確認項目を表示します。
            if (altKikaku != null && altKikaku.size() > 0) {
                int iCnt = 0;
                int iRow = 0;
                // １ページ目を設定する
                altKikakuRows = new ArrayList(3);

                // 警報確認
                for (int i = 0; i < altKikaku.size(); i++) {
                    iCnt = 0;

                    altKikakuRow  = new ArrayList(3);
                    List altAlarmConfBo = (ArrayList)altKikaku.get(i);

                    iRow++;

                    // １行目（警報確認日、警報確認端末名称、警報会社）
                    if (iRow == 1) {

                        altKikakuRow.add(altAlarmConfBo.get(iCnt++));
                        altKikakuRow.add(altAlarmConfBo.get(iCnt++));
                        altKikakuRow.add(altAlarmConfBo.get(iCnt++));
                    // ２行目（警報確認時、ＩＰアドレス、部署）
                    } else if (iRow == 2) {

                        altKikakuRow.add(altAlarmConfBo.get(iCnt++));
                        altKikakuRow.add(altAlarmConfBo.get(iCnt++));
                        altKikakuRow.add(altAlarmConfBo.get(iCnt++));
                    // ３行目（担当者）
                    } else if (iRow == 3) {

                        altKikakuRow.add(altAlarmConfBo.get(iCnt++));
                    }

                    // １～３行目まで格納
                    altKikakuRows.add(altKikakuRow);

                    // ３行目もしくは最後に格納
                    if (iRow == 3 || i == (altKikaku.size() - 1)) {
                        iRow = 0;
                        // 警報確認１～５まで格納
                        altKikakuData.add(altKikakuRows);
                        altKikakuRows = new ArrayList(3);
                    }
                }
            } else {
                altKikakuRows = new ArrayList(3);

                // 項目数（最大で警報確認日時 ～ 担当者まで）
                for (int j = 0; j < 3; j++) {
                    altKikakuRow  = new ArrayList(3);

                    // １行目（警報確認日、警報確認端末名称、警報会社）
                    if (j == 0) {
                        altKikakuRow.add(STR_NULL);
                        altKikakuRow.add(STR_NULL);
                        altKikakuRow.add(STR_NULL);
                    // ２行目（警報確認時、ＩＰアドレス、部署）
                    } else if (j == 1) {
                        altKikakuRow.add("");
                        altKikakuRow.add(STR_NULL);
                        altKikakuRow.add(STR_NULL);
                    // ３行目（担当者）
                    } else if (j == 2) {
                        altKikakuRow.add(STR_NULL);
                    }
                    // １～３行目まで格納
                    altKikakuRows.add(altKikakuRow);
                }
                // 警報確認１～５まで格納
                altKikakuData.add(altKikakuRows);
            }
            // 警報確認を格納
            tableColumnData.add(altKikakuData);
        }
        // CWK2-0040SI4 修正終了

        // 編集したリストを設定
        altData.add(tableColumnData);
        // CWK2-0040SI4 修正行
        return getMaxLineCnt(altDetails, altSindanInfo, altKikaku, MIN_NES_ROW_LEN);
    }

    /**
     * <p>[概 要] XMLファイル要素を追加ます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bff 編集対象
     * @param itemValue 要素の内容
     * @param itemName 要素名
     * @return 編集結果
     */
    private static StringBuffer appendItems(StringBuffer bff, String itemValue, String itemName) {
        if (itemValue == null || itemValue.length() == 0) {
            itemValue = "";
        }
        bff.append("<").append(itemName).append(">");
        // CWK2-0272SI4 修正行
//        bff.append(itemValue);
        bff.append(XMLUtil.createCDATASection(itemValue));
        bff.append("</").append(itemName).append(">");
        return bff;
    }

    /**
     * <p>[概 要] XMLファイル要素を追加ます。</p>
     * <p>[詳 細] 長い文字列の場合に指定された長さに分割してタグを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bff 編集対象
     * @param itemLen 要素のレングス
     * @param itemValue 要素の内容
     * @param itemName 要素名
     * @param rtnSpace 全角SPACE返すかどうか
     * @return 行数
     */
    private static int getItemLines(StringBuffer bff, int itemLen,
            String itemValue, String itemName, boolean rtnSpace) {

        String[] temp = StringSplitter.split(itemValue, itemLen);
        if (temp != null && temp.length > 0) {
            for (int i = 0; i < temp.length; i++) {
                bff.append("<").append(itemName).append("_info").append(">");
                // CWK2-0272SI4 修正行
//                bff = appendItems(bff, replaceSingleSpaceForHtml(temp[i]), itemName);
                bff = appendItems(bff, temp[i], itemName);
                bff.append("</").append(itemName).append("_info").append(">");
            }
            return temp.length;
        } else if (rtnSpace) {
            bff.append("<").append(itemName).append("_info").append(">");
            bff = appendItems(bff, EM_SPACE, itemName);
            bff.append("</").append(itemName).append("_info").append(">");
            return 1;
        } else {
            return 0;
        }
    }

    /**
     * <p>[概 要] 帳票出力データのツールチップ部のデータを編集して設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0040SI4 使用されていない為削除。</p>
     * @param dataBo イベント履歴確認項目を格納したBO
     * @param altDetails 詳細情報
     */
//    private void getToolTipListData(EventHistorySrchDataBO dataBo, List altDetails) {
//
//        // ビル読み仮名です。
//        String billKnm = null;
//        // 資産管理事業所です。
//        String sisnjgshNm = null;
//        // 設備群です。
//        String sotignNm = null;
//        // 設備種別群です。
//        String sotisbtNm = null;
//
//        // 対応の場合は名称のみチェックします。
//        if (dataBo.getEventLCd() == EventHistorySrchDataBO.L_CD_TAIOU) {
//            // ビル読み仮名です。
//            billKnm = EventHistoryDispFormat.replaceFull(dataBo.getBillKnm() , 30);
//        // その他の場合はコードもチェックします。
//        } else {
//            // ビル読み仮名です。
//            billKnm = EventHistoryDispFormat.repBillKnm(dataBo.getBillKnm(), dataBo.getEventMCd());
//        }
//        // 資産管理事業所です。
//        sisnjgshNm = EventHistoryDispFormat.replaceFull(dataBo.getSisnjgshNm(), 20);
//        // 設備群です。
//        sotignNm = EventHistoryDispFormat.replaceFull(dataBo.getSotignNm(), 12);
//        // 設備種別群です。
//        sotisbtNm = EventHistoryDispFormat.replaceFull(dataBo.getSotisbtNm(), 24);
//
//        // イベント履歴大区分を判定
//        switch (dataBo.getEventLCd()) {
//
//            // 警報「1」の場合
//            case EventHistorySrchDataBO.L_CD_KEIHO:
//
//                // イベント履歴中区分が診断情報「5」の場合
//                if (dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_TESTMASK) {
//
//                    // ビル読み仮名を設定します。
//                    altDetails.add(billKnm);
//                    // エンジン有無を設定します。
//                    altDetails.add(EventHistoryDispFormat.replaceFlg(dataBo.getEngineFlg(),
//                                                   EventHistoryDispFormat.getConstValue(ENGINE_FLG_STR,
//                                                      EventHistoryDispFormat.replaceZero(dataBo.getEngineFlg())), 5));
//                    // 資産管理事業所を設定します。
//                    altDetails.add(sisnjgshNm);
//
//                    // ユニット数取得日時がある場合
//                    if (dataBo.getUnitSyuMdt() != null && !dataBo.getUnitSyuMdt().equals("")) {
//                        // ユニット台数を設定します。
//                        altDetails.add(EventHistoryDispFormat.replaceInt(dataBo.getUnitSu()));
//                    } else {
//                        // ユニット台数を設定します。
//                        altDetails.add(STR_NULL);
//                    }
//                } else {
//                    // ビル読み仮名を設定します。
//                    altDetails.add(STR_NULL);
//                    // エンジン有無を設定します。
//                    altDetails.add(STR_NULL);
//                    // 資産管理事業所を設定します。
//                    altDetails.add(STR_NULL);
//                    // ユニット台数を設定します。
//                    altDetails.add(STR_NULL);
//                }
//                break;
//            // 対応「2」の場合
//            case EventHistorySrchDataBO.L_CD_TAIOU:
//
//                // ビル読み仮名を設定します。
//                altDetails.add(billKnm);
//                // エンジン有無を設定します。
//                altDetails.add(STR_NULL);
//                // 資産管理事業所を設定します。
//                altDetails.add(sisnjgshNm);
//
//                // ユニット数取得日時がある場合
//                if (dataBo.getUnitSyuMdt() != null && !dataBo.getUnitSyuMdt().equals("")) {
//                    // ユニット台数を設定します。
//                    altDetails.add(EventHistoryDispFormat.replaceInt(dataBo.getUnitSu()));
//                } else {
//                    // ユニット台数を設定します。
//                    altDetails.add(STR_NULL);
//                }
//                break;
//            default:
//
//                // ビル読み仮名を設定します。
//                altDetails.add(billKnm);
//                // エンジン有無を設定します。
//                altDetails.add(STR_NULL);
//                // 資産管理事業所を設定します。
//                altDetails.add(sisnjgshNm);
//                // ユニット台数を設定します。
//                altDetails.add(STR_NULL);
//                break;
//        }
//
//        // イベント履歴大区分が警報試験「6」以外の場合
//        if (dataBo.getEventLCd() != EventHistorySrchDataBO.L_CD_KEIHOSIKEN) {
//
//            // 設備群を設定します。
//            altDetails.add(sotignNm);
//            // イベント履歴大区分が操作「5」以外の場合
//            if (dataBo.getEventLCd() != EventHistorySrchDataBO.L_CD_SOUSA) {
//                // 設備種別群を設定します。
//                altDetails.add(sotisbtNm);
//            } else {
//                // 設備種別群を設定します。
//                altDetails.add(STR_NULL);
//            }
//        } else {
//            // 設備群を設定します。
//            altDetails.add(STR_NULL);
//            // 設備種別群を設定します。
//            altDetails.add(STR_NULL);
//        }
//    }

    /**
     * <p>[概 要] 装置を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotNm2 監視装置名称(個別)
     * @return 出力装置名称
     */
    public String getDispSetsubiCommon(String sotNm2) {
        // 返却文字列です。
        StringBuffer result = new StringBuffer();

        // 取得できない場合は置き換え文字を設定します。
        if (sotNm2 == null) {
            result.append(STR_NULL);
        } else {
            // 設備・号器
            result.append(SComFomatter.padding(
                    EventHistoryDispFormat.replaceFull(sotNm2, 15),
                    30, " ", true)
                );
        }

        return result.toString();
    }


    /**
     * <p>[概 要] イベント区分（検索条件）の編集。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqBO     リクエストBO
     * @param selCnbNm  検索条件（名称）
     * @param selAlKindNm 検索条件（警報種別名称）
     * @return 編集後の返却用文字列
     */
    // v2_2-33 変更開始
    //private String getEventKbn(EventHistorySrchReqBO reqBO, HashMap selCnbNm) {
    private String getEventKbn(EventHistorySrchReqBO reqBO, HashMap selCnbNm, HashMap selAlKindNm) {
    // v2_2-33 変更終了

        // 各区分が設定済みか否か
        boolean[] isEditing = {false, false, false};
        // 返却文字列
        String rtnStr = new String("");
        // 大中小区分を示す値
        final int iKbn_L = 0;
        final int iKbn_M = 1;
        final int iKbn_S = 2;

        // 大区分「警報」が設定されている場合...
        if (reqBO.getAlarmSrchFlg() || reqBO.getSindanSrchFlg() || reqBO.getTestSrchFlg()) {

            // 返却文字列に大区分名称を付加する
            rtnStr = addEventKbnSeparator(rtnStr, iKbn_L, isEditing);
            rtnStr = rtnStr + "警報";
            isEditing[iKbn_L] = true;

            // 中区分「故障」が設定されている場合...
            if (reqBO.getTroubleSrchFlg()) {

                // 返却文字列に中区分名称を付加する
                rtnStr = addEventKbnSeparator(rtnStr, iKbn_M, isEditing);
                rtnStr = rtnStr + "故障";
                isEditing[iKbn_M] = true;

                // 小区分が設定されている場合...
                if (reqBO.getTroubleSrchType() != null) {

                    // 返却文字列に小区分名称を付加する
                    rtnStr = addEventKbnSeparator(rtnStr, iKbn_S, isEditing);

                    // v2_2-33 変更開始
                    //rtnStr = rtnStr + selCnbNm.get(EventHistorySrchResBO.TROUBLESKBN_NM);
                    rtnStr = rtnStr + selAlKindNm.get(EventHistorySrchResBO.TROUBLESKBN_NM);
                    // v2_2-33 変更終了

                    isEditing[iKbn_S] = true;
                }

                // 中区分「Ｂ系含む」が設定されている場合...
                if (reqBO.getTeiDenBSrchFlg()) {

                    // 返却文字列に小区分名称を付加する
                    rtnStr = addEventKbnSeparator(rtnStr, iKbn_S, isEditing);
                    rtnStr = rtnStr + "Ｂ系含む";
                    isEditing[iKbn_S] = true;
                }

                // 小区分が設定済みの場合、中小区分の区切り文字（閉じ）を付加する
                if (isEditing[iKbn_S]) {
                    rtnStr = rtnStr + ")";
                    isEditing[iKbn_S] = false;
                }
            }

            // 中区分「停電」が設定されている場合...
            if (reqBO.getTeiDenSrchFlg()) {

                // 返却文字列に中区分名称を付加する
                rtnStr = addEventKbnSeparator(rtnStr, iKbn_M, isEditing);
                rtnStr = rtnStr + "停電";
                isEditing[iKbn_M] = true;

                // 中区分「Ｂ系含む」が設定されている場合...
                if (reqBO.getTeiDenBSrchFlg()) {

                    // 返却文字列に小区分名称を付加する
                    rtnStr = addEventKbnSeparator(rtnStr, iKbn_S, isEditing);
                    rtnStr = rtnStr + "Ｂ系含む";
                    isEditing[iKbn_S] = true;
                }

                // 小区分が設定済みの場合、中小区分の区切り文字（閉じ）を付加する
                if (isEditing[iKbn_S]) {
                    rtnStr = rtnStr + ")";
                    isEditing[iKbn_S] = false;
                }
            }

            // 中区分「しきい値」が設定されている場合...
            if (reqBO.getSikiSrchFlg()) {

                // 返却文字列に中区分名称を付加する
                rtnStr = addEventKbnSeparator(rtnStr, iKbn_M, isEditing);
                rtnStr = rtnStr + "しきい値";
                isEditing[iKbn_M] = true;

                // 小区分が設定されている場合...
                if (reqBO.getSikiSrchType() != null) {

                    // 返却文字列に小区分名称を付加する
                    rtnStr = addEventKbnSeparator(rtnStr, iKbn_S, isEditing);

                    // v2_2-33 変更開始
                    //rtnStr = rtnStr + selCnbNm.get(EventHistorySrchResBO.SIKISKBN_NM);
                    rtnStr = rtnStr + selAlKindNm.get(EventHistorySrchResBO.SIKISKBN_NM);
                    // v2_2-33 変更終了

                    isEditing[iKbn_S] = true;
                }

                // 小区分が設定済みの場合、中小区分の区切り文字（閉じ）を付加する
                if (isEditing[iKbn_S]) {
                    rtnStr = rtnStr + ")";
                    isEditing[iKbn_S] = false;
                }
            }

            // 中区分「通信異常」が設定されている場合...
            if (reqBO.getCommErrSrchFlg()) {

                // 返却文字列に中区分名称を付加する
                rtnStr = addEventKbnSeparator(rtnStr, iKbn_M, isEditing);
                rtnStr = rtnStr + "通信異常";
                isEditing[iKbn_M] = true;

                // 小区分が設定されている場合...
                if (reqBO.getCommErrSrchType() != null) {

                    // 返却文字列に小区分名称を付加する
                    rtnStr = addEventKbnSeparator(rtnStr, iKbn_S, isEditing);
                    rtnStr = rtnStr + selCnbNm.get(EventHistorySrchResBO.COMMERRSKBN_NM);
                    isEditing[iKbn_S] = true;
                }

                // 中区分「業務規制含む」が設定されている場合...
                if (reqBO.getCommErrBSrchFlg()) {

                    // 返却文字列に小区分名称を付加する
                    rtnStr = addEventKbnSeparator(rtnStr, iKbn_S, isEditing);
                    rtnStr = rtnStr + "業務規制含む";
                    isEditing[iKbn_S] = true;
                }

                // 小区分が設定済みの場合、中小区分の区切り文字（閉じ）を付加する
                if (isEditing[iKbn_S]) {
                    rtnStr = rtnStr + ")";
                    isEditing[iKbn_S] = false;
                }
            }

            // 中区分「診断情報」が設定されている場合...
            if (reqBO.getSindanSrchFlg()) {

                // 返却文字列に中区分名称を付加する
                rtnStr = addEventKbnSeparator(rtnStr, iKbn_M, isEditing);
                rtnStr = rtnStr + "診断情報";
                isEditing[iKbn_M] = true;
            }

            // 中区分「試験情報」が設定されている場合...
            if (reqBO.getTestSrchFlg()) {

                // 返却文字列に中区分名称を付加する
                rtnStr = addEventKbnSeparator(rtnStr, iKbn_M, isEditing);
                rtnStr = rtnStr + "試験情報";
                isEditing[iKbn_M] = true;
            }

            isEditing[iKbn_M] = false;
        }
        isEditing[iKbn_L] = false;

        // 大区分「対応」が設定されている場合...
        if (reqBO.getTaiouSrchFlg()) {

            // 返却文字列に大区分名称を付加する
            rtnStr = addEventKbnSeparator(rtnStr, iKbn_L, isEditing);
            rtnStr = rtnStr + "対応";
            isEditing[iKbn_L] = true;

            // 中区分が設定されている場合...
            if (reqBO.getTaiouMSrchType() != null) {

                // 返却文字列に中区分名称を付加する
                rtnStr = addEventKbnSeparator(rtnStr, iKbn_M, isEditing);
                rtnStr = rtnStr + reqBO.getTaiouMSrchType();
                isEditing[iKbn_M] = true;

                // 小区分が設定されている場合...
                if (reqBO.getTaiouSSrchType() != null) {

                    // 返却文字列に小区分名称を付加する
                    rtnStr = addEventKbnSeparator(rtnStr, iKbn_S, isEditing);
                    rtnStr = rtnStr + reqBO.getTaiouSSrchType();
                    isEditing[iKbn_S] = true;
                }

                // 小区分が設定済みの場合、中小区分の区切り文字（閉じ）を付加する
                if (isEditing[iKbn_S]) {
                    rtnStr = rtnStr + ")";
                    isEditing[iKbn_S] = false;
                }
            }
            isEditing[iKbn_M] = false;
        }
        isEditing[iKbn_L] = false;

        // 大区分「連絡情報配信」が設定されている場合...
        if (reqBO.getContactSrchFlg()) {

            // 返却文字列に大区分名称・中区分名称を付加する
            rtnStr = addEventKbnSeparator(rtnStr, iKbn_L, isEditing);
            rtnStr = rtnStr + "連絡･情報配信:電話･ＦＡＸ･メール";
            isEditing[iKbn_L] = true;

            // 小区分が設定されている場合...
            if (reqBO.getContactSrchType() != null) {

                // 返却文字列に小区分名称を付加する
                rtnStr = addEventKbnSeparator(rtnStr, iKbn_S, isEditing);
                rtnStr = rtnStr + reqBO.getContactSrchType();
                isEditing[iKbn_S] = true;
            }

            // 小区分が設定済みの場合、中小区分の区切り文字（閉じ）を付加する
            if (isEditing[iKbn_S]) {
                rtnStr = rtnStr + ")";
                isEditing[iKbn_S] = false;
            }
        }
        isEditing[iKbn_L] = false;

        // 大区分「遠隔制御」が設定されている場合...
        if (reqBO.getRemoteSrchFlg()) {

            // 返却文字列に大区分名称を付加する
            rtnStr = addEventKbnSeparator(rtnStr, iKbn_L, isEditing);
            rtnStr = rtnStr + "遠隔制御";
            isEditing[iKbn_L] = true;

            // 中区分が設定されている場合...
            if (reqBO.getRemoteSrchType() != null) {

                // 返却文字列に中区分名称を付加する
               rtnStr = addEventKbnSeparator(rtnStr, iKbn_M, isEditing);
               rtnStr = rtnStr + reqBO.getRemoteSrchType();
               isEditing[iKbn_M] = true;
            }
            isEditing[iKbn_M] = false;
        }
        isEditing[iKbn_L] = false;

        // 大区分「操作」が設定されている場合...
        if (reqBO.getEventSrchFlg()) {

            // 返却文字列に大区分名称を付加する
            rtnStr = addEventKbnSeparator(rtnStr, iKbn_L, isEditing);
            rtnStr = rtnStr + "操作";
            isEditing[iKbn_L] = true;

            // 中区分が設定されている場合...
            if (reqBO.getEventSrchType() != null) {

                // 返却文字列に中区分名称を付加する
               rtnStr = addEventKbnSeparator(rtnStr, iKbn_M, isEditing);
               rtnStr = rtnStr + reqBO.getEventSrchType();
               isEditing[iKbn_M] = true;
            }
            isEditing[iKbn_M] = false;
        }
        isEditing[iKbn_L] = false;


        // 大区分「警報試験」が設定されている場合...
        if (reqBO.getSysAlarmSrchFlg()) {

            // 返却文字列に大区分名称を付加する
            rtnStr = addEventKbnSeparator(rtnStr, iKbn_L, isEditing);
            // CWK2-0088PT2 修正行
//            rtnStr = rtnStr + "警報試験";
            rtnStr = rtnStr + "システム警報試験";
            isEditing[iKbn_L] = true;
        }
        isEditing[iKbn_L] = false;

        return rtnStr;
    }


    /**
     * <p>[概 要] イベント区分（検索条件）を列挙する際の区切り文字の追加。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rtnStr     編集中の返却用文字列
     * @param iKbn       現在編集対象としている区分（0:大区分 1:中区分 2:小区分）
     * @param isEditing  現在の編集状況（引数 0:大区分 1:中区分 2:小区分）
     * @return 編集後の返却用文字列
     */
    private String addEventKbnSeparator(String rtnStr, int iKbn, boolean[] isEditing) {

        switch(iKbn) {

        // 大区分編集中の場合...
        case 0:

            // 大区分が設定済みの場合、半角空白を付加する

            if (isEditing[0]) {
                rtnStr = rtnStr + ' ';
            }
            break;

        // 中区分編集中の場合...
        case 1:

            // 中区分が設定済みの場合、中中区分の区切り文字を付加する
            // 中区分が未設定の場合、大中区分の区切り文字を付加する
            if (isEditing[1]) {
                rtnStr = rtnStr + ',';
            } else {
                rtnStr = rtnStr + ':';
            }
            break;

        // 小区分編集中の場合...
        case 2:

            // 小区分が設定済みの場合、小小区分の区切り文字を付加する
            // 小区分が未設定の場合、中小区分の区切り文字を付加する
            if (isEditing[2]) {
                rtnStr = rtnStr + ',';
            } else {
                rtnStr = rtnStr + '(';
            }
            break;

        // いずれにも当てはまらない場合...
        default:
            // 処理なし
            break;
        }

        return rtnStr;
    }

    /**
     * <p>[概 要] 設備と号器の結合。</p>
     * <p>[詳 細] 設備と号器を桁合わせを考慮して連結する。</p>
     * <p>[備 考] 特にありません。</p>
     * @param subinm     設備
     * @param goki       号器
     * @return 編集後の設備＋号器
     */
    private String getSubinmGoki(String subinm, String goki) {

        String retStr = null;

        // 設備は半角60文字分の幅があるため、設備の「後」に空白を付加して50文字分にする
        // 号器は半角4文字分の幅があるため、号器の「前」に空白を付加して4文字分にする

        int iLenSubinm = 0;
        // CWK2-0040SI4 修正行
//        int iLenGoki = 0;
        int iSpacesSubinm = 0;
        // CWK2-0040SI4 修正行
//        int iSpacesGoki = 0;

        try {
            subinm = subinm.trim();
            goki = goki.trim();

            iLenSubinm = subinm.getBytes("MS932").length;
            // CWK2-0040SI4 修正行
//            iLenGoki = goki.getBytes("MS932").length;

            iSpacesSubinm = (50 - iLenSubinm) % 2;
            // CWK2-0040SI4 修正行
//            iSpacesGoki = (4 - iLenGoki) / 2;

            retStr = StringUtil.rightPadding(subinm, "　", 60);
            if (iSpacesSubinm == 1) {
                retStr = retStr + " ";
            }
            retStr = retStr + StringUtil.leftPadding(goki, "　", 4);

            // CWK2-0040SI4 修正開始
//            if (iSpacesGoki == 1) {
//                retStr = " " + retStr;
//            }
            // CWK2-0040SI4 修正終了

            // CWK2-0272SI4 修正行
//            return replaceSingleSpaceForHtml(retStr);
            return retStr;

        } catch (UnsupportedEncodingException e) {
            // 開発時にしかありえないので対処しない
            return null;
        }
    }

    /**
     * <p>[概 要] 詳細情報の結合。</p>
     * <p>[詳 細] 詳細情報の名称部と値部を桁合わせを考慮して連結する。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strdetails     詳細情報名称部分
     * @param strdetailsVal  詳細情報値部分
     * @return 編集後の詳細情報
     */
    private String getDetails(String strdetails, String strdetailsVal) {

        String retStr = null;

        // 詳細情報名称部分は半角50文字分の幅があるため、値の「後」に空白を付加して50文字分にする
        // 詳細情報値部分は半角10文字分の幅があるため、値の「前」に空白を付加して10文字分にする

        int iLenDetails = 0;
        // CWK2-0040SI4 修正行
//        int iLenDetailsVal = 0;
        int iSpacesDetails = 0;
        // CWK2-0040SI4 修正行
//        int iSpacesDetailsVal = 0;

        try {
            strdetails = strdetails.trim();
            strdetailsVal = strdetailsVal.trim();

            iLenDetails = strdetails.getBytes("MS932").length;
            // CWK2-0040SI4 修正行
//            iLenDetailsVal = strdetailsVal.getBytes("MS932").length;

            iSpacesDetails = (50 - iLenDetails) % 2;
            // CWK2-0040SI4 修正行
//            iSpacesDetailsVal = (10 - iLenDetailsVal) % 2;

            retStr = StringUtil.rightPadding(strdetails, "　", 50);
            if (iSpacesDetails == 1) {
                retStr = retStr + " ";
            }
            return retStr;

        } catch (UnsupportedEncodingException e) {
            // 開発時にしかありえないので対処しない
            return null;
        }
    }

    /**
     * <p>[概 要] 半角スペースをHtml出力用の半角スペースを表す特殊文字に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0272SI4 対応により削除。</p>
     * @param target 変換対象文字列
     * @return Htmlの半角スペースを表す特殊文字で置換した引数の文字列
     */
//    private static String replaceSingleSpaceForHtml(String target) {
//
//        if (target == null) {
//            return null;
//        }
//        return target.replaceAll(" ", "&#160;");
//
//    }

    /**
     * <p>[概 要] １明細で最大のライン数を返しますします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/05/10 CWK2-0040SI4 対応により追加。</p>
     * @param altDetails イベント内容
     * @param altSindanInfo 診断情報内容
     * @param altKikaku 警報確認内容
     * @param defCnt 最低必要行数
     * @return １明細の最大ライン行
     */
    private int getMaxLineCnt(List altDetails, List altSindanInfo, List altKikaku, int defCnt) {

        int iReturn = defCnt;
        int iEventDtlCnt = altDetails == null ? 0 : altDetails.size();
        int iShidanCnt = altSindanInfo == null ? 0 : altSindanInfo.size();
        int iKikakuCnt = altKikaku == null ? 0 : altKikaku.size();

        // イベント内容
        if (iReturn < iEventDtlCnt) {
            iReturn = iEventDtlCnt;
        }
        // 診断情報
        if (iReturn < iShidanCnt) {
            iReturn = iShidanCnt;
        }
        // 警報確認
        if (iReturn < iKikakuCnt) {
            iReturn = iKikakuCnt;
        }
        return iReturn;
    }

    /**
     * 改ページフラグです。
     */
    private boolean pageReturn = false;

    /**
     * <p>[概 要] 改ページするかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/05/10 CWK2-0040SI4 対応により追加。</p>
     * @return 改ページの有無
     */
    private boolean isPageReturn() {
        return pageReturn;
    }

    /**
     * <p>[概 要] 改ページするかを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/05/10 CWK2-0040SI4対応により追加。</p>
     * @param newPageReturn 改ページ有無
     */
    public void setPageReturn(boolean newPageReturn) {
        pageReturn = newPageReturn;
    }

    /**
     * <p>[概 要] 診断エンティティ「診断２」のノードを診断情報を行う時の XML への変換を行います。</p>
     * <p>[詳 細] 診断２スキーマ
     * <pre>
     * root
     *  ┗OperationInf
     *     ┣Form @No="1" *
     *     ┃ ┗Time @Color @Position
     *     ┣Form @No="2" *
     *     ┃ ┗Detail @Color @Position
     *     ┣Form @No="3" *
     *     ┃ ┣Detail @Color @Position
     *     ┃ ┗Unusual @Color @Position
     *     ┣Form @No="4" *
     *     ┃ ┗Detail @Color @Position
     *     ┗Form @No="5" *
     *        ┣Detail @Color @Position
     *        ┣Unusual @Color @Position
     *        ┗Time @Color @Position
     * </pre>
     * <br>
     * 診断情報表示帳票スキーマ
     * <pre>
     * root
     *  ┗CheckInfoDispPrint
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
     * <p>[履 歴] 2006/05/10 CWK2-0040SI4 対応により追加。</p>
     * @param cidcbi 診断情報2
     * @return 診断情報表示機能の帳票を行う時の XML
     * @throws ParserConfigurationException XMLのスキーマが例外の場合
     * @throws SAXException SAX 例外の場合
     * @throws IOException IO例外の場合
     * @throws TransformerException 変換例外の場合
     */
    public static String toCheckInfoDispXML(List cidcbi) throws ParserConfigurationException,
        SAXException, IOException, TransformerException {

        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        DocumentBuilder documentBuilder = dbf.newDocumentBuilder();
        Document sindan2;

        if (cidcbi != null && cidcbi.size() > 0) {

            StringBuffer sb = new StringBuffer(TAG_START_OPERATION_INF);
//            StringBuffer sb = new StringBuffer();
            for (int i = 0; i < cidcbi.size(); i++) {
                sb.append(getFormElement((String)cidcbi.get(i)));
            }
            sb.append(TAG_END_OPERATION_INF);

            StringReader stringReader = new StringReader(sb.toString());

            try {
                InputSource inputSource = new InputSource(stringReader);
                inputSource.setEncoding(ENCODE_XML);
                // 診断２ をドキュメント化
                sindan2 = documentBuilder.parse(inputSource);
            } finally {
                if (stringReader != null) {
                    stringReader.close();
                }
            }
        } else {
            // root ノードを作成
            sindan2 = documentBuilder.newDocument();
            return "";
        }
        // <CheckInfoDispPrint> 要素を作成
        Element elementCheckInfoDispPrint = sindan2
            .createElement(ELEMENT_CHECK_INF_DISP_PRINT);

        NodeList list = sindan2.getChildNodes();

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

                        // <Form> 要素の各子属性を変更
                        changeAttribute((Element) nodeForm);
                    }
                }

                // <CheckInfoDispPrint> 要素に <OperationInf> 要素を追加
                elementCheckInfoDispPrint.appendChild(nodeOperationInf.cloneNode(true));
            }
        }

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {

            TransformerFactory tfactory = TransformerFactory.newInstance();
            Transformer transformer = tfactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.ENCODING, ENCODE_XML);

            transformer.transform(new DOMSource(elementCheckInfoDispPrint.getFirstChild()),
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
     * <p>[概 要] Form 要素の各子属性にを変更します。</p>
     * <p>[詳 細] Position 属性を変更し、Length 属性を追加します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/05/10 CWK2-0040SI4 対応により追加。</p>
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
     * <p>[概 要] 診断情報２から Form 要素を取得し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/05/10 CWK2-0040SI4 対応により追加。</p>
     * @param sindan2 診断情報２
     * @return 診断情報２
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


}

/*
 * $Log: EventHistoryPrintOut.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */