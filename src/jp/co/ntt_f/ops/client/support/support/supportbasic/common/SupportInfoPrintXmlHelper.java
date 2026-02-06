package jp.co.ntt_f.ops.client.support.support.supportbasic.common;

import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0089 SI3 リソース改善 対応により追加
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
// CWK2-0271 SI4 追加行
import jp.co.ntt_f.ops.base.util.misc.XMLUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.XsltHelperException;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.util.misc.HtmlUtil;
import jp.co.ntt_f.ops.client.support.common.SComXsltHelper;
import jp.co.ntt_f.ops.client.support.common.StringSplitter;
import jp.co.ntt_f.ops.common.constants.BkeiFlgConstants;
import jp.co.ntt_f.ops.common.constants.EKnsaConstants;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnNmConstants;
import jp.co.ntt_f.ops.common.constants.KaketukeCdConstants;
import jp.co.ntt_f.ops.common.constants.KaketukeReCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
//CWK2-0103MA 削除開始
//import jp.co.ntt_f.ops.common.constants.KeizokuFlgConstants;
//CWK2-0103MA 削除終了
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.RenDenCdConstants;
import jp.co.ntt_f.ops.common.constants.RenEndCdConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuDomConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuKekaConstants;
import jp.co.ntt_f.ops.common.constants.SikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.SyuuriCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouYusenCdConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.TokuteiOnFlgConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.common.constants.ZerohouCdConstants;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportBasicOutputBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportFdcCardBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportHistoryOutputBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoResBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportMakerOpenBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応情報の印刷処理をするクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/2/16 CWK2-0089 SI3 リソース改善 対応。
 *            2006/5/25 CWK2-0271 SI4 対応。
 *            2006/08/16 CWK2-0103MA 対応。
 *            2006/12/21 v2_2-15 修正。
 *            2007/01/15 v2_2-32,50 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/2/16 千葉 哲也 CWK2-0089 SI3 リソース改善対応
 * @author 2006/5/25 山中 泉   CWK2-0271 SI4 対応
 * @author 2006/08/16 内海 淳 CWK2-0103MA 対応
 * @author 2006/12/21 田中 正晃 v2_2-15 修正
 * @author 2007/01/15 田中 正晃 v2_2-32,50 変更
 */
public final class SupportInfoPrintXmlHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportInfoPrintXmlHelper.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    // CWK2-0089 SI3 リソース改善 追加開始
    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "対応情報印刷";
    // CWK2-0089 SI3 リソース改善 追加終了

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SupportInfoPrintXmlHelper.class);

    /**
     * XSLTファイル名です。
     */
    private static final String XSLT_FILE_NAME1 = "PcXslSupport01.xsl";

    /**
     * XSLTファイル名です。
     */
    private static final String XSLT_FILE_NAME2 = "PcXslSupport02.xsl";

    /**
     * XSLTファイル名です。
     */
    private static final String XSLT_FILE_NAME3 = "PcXslSupport03.xsl";

    /**
     * 出力するエンコーディング。
     */
    //CWK2-0103MA 修正開始
    //public static final String OUT_ENCODE_SHIFT_JIS = "Shift_JIS";
    private static final String OUT_ENCODE_SHIFT_JIS = "Shift_JIS";
    //CWK2-0103MA 修正終了

    /**
     * 定数「－」です。
     */
    private static final String STR_NULL = "－";

    /**
     * 定数 HTML出力した時の日付データ無しの表示値です。
     */
    private static final String STR_NULL_DATE = "　";

    //CWK2-0103MA 削除開始
    ///**
    // * １ページ最大表示行数。
    // */
    //public static final int MAX_PAGE_LINES = 100;
    //CWK2-0103MA 削除終了

    //CWK2-0103MA 削除開始
    ///**
    // * セールの最大表示桁数。
    // */
    //public static final int MAX_LINE_CLUMS = 60;
    //CWK2-0103MA 削除終了

    /**
     * HTML出力した時のデータ無しの表示値です。
     */
    //CWK2-0103MA 修正開始
    //public static final String HTML_NBSP = "　";
    private static final String HTML_NBSP = "　";
    //CWK2-0103MA 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からインスタンスを生成することはできません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private SupportInfoPrintXmlHelper() { }

    /**
     * <p>[概 要] XMLを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resBO レスポンスBO
     * @param type タイプ
     * @param functionId 呼び出し元機能ＩＤ
     * @return XMLファイル
     */
    // v2_2-32 変更開始
    //public static String getXml(SupportInfoResBO resBO, int type) {
    public static String getXml(SupportInfoResBO resBO, int type, String functionId) {
    // v2_2-32 変更終了
        int printLines = 112;
        int bheadLines = 14;
        int dheadLines = 12;
        int totalLines = 0;

        String fileName = XSLT_FILE_NAME1;
        if (type == 1) {
            fileName = XSLT_FILE_NAME1;
        } else if (type == 2) {
            fileName = XSLT_FILE_NAME2;
        } else if (type == 3) {
            fileName = XSLT_FILE_NAME3;
        }
        StringBuffer setxml = new StringBuffer();
        setxml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        setxml.append("<?xml-stylesheet type=\"text/xsl\" href=\"");
        setxml.append(fileName);
        setxml.append("\"?>");

        setxml.append("<support>");
        // 対応基本情報リストを取得します。
        List dataList = resBO.getBasicResultList();
        // 対応出力フラグ
        if (type == 1) {
            setxml.append("<supportinfo>").append("\n");
            // 対応基本情報詳細部
            if (dataList != null && dataList.size() > 0) {
                // 詳細データあるかどうか
                boolean detailFlg = false;
                boolean headerFlg = false;
                for (int i = 0; i < dataList.size(); i++) {
                    if (i == 0) {
                        setxml.append("<support_basic>").append("\n");
                        // v2_2-32 変更開始
                        setxml.append("<support_basic_header>").append("\n");
                        setxml.append("<functionId><![CDATA[" + functionId + "]]></functionId>").append("\n");
                        setxml.append("</support_basic_header>").append("\n");
                        //setxml.append("<support_basic_header/>").append("\n");
                        // v2_2-32 変更終了
                        totalLines = bheadLines;
                        headerFlg = true;
                        detailFlg = false;
                    }
                    SupportBasicOutputBO basicBO = (SupportBasicOutputBO) dataList.get(i);
                    StringBuffer wkBuffer = new StringBuffer();
                    // v2_2-32 変更開始
                    //int recordLines = appendBasicInfo(wkBuffer, basicBO, resBO);
                    int recordLines = appendBasicInfo(wkBuffer, basicBO, resBO, functionId);
                    // v2_2-32 変更終了

                    if (recordLines > printLines - totalLines) {
                        if (detailFlg) {
                            setxml.append("<pagebreak1/>").append("\n");
                            setxml.append("</support_basic>").append("\n");

                            // 新ページを作成
                            setxml.append("<support_basic>").append("\n");
                            // v2_2-32 変更開始
                            setxml.append("<support_basic_header>").append("\n");
                            setxml.append("<functionId><![CDATA[" + functionId + "]]></functionId>").append("\n");
                            setxml.append("</support_basic_header>").append("\n");
                            //setxml.append("<support_basic_header/>").append("\n");
                            // v2_2-32 変更終了
                            setxml.append(wkBuffer.toString());
                            totalLines = bheadLines + recordLines;
                            detailFlg = true;
                            headerFlg = true;
                        } else {
                            setxml.append(wkBuffer.toString());
                            setxml.append("<pagebreak1/>").append("\n");
                            setxml.append("</support_basic>").append("\n");

                            // 新ページを作成
                            if (i != dataList.size() - 1) {
                                setxml.append("<support_basic>").append("\n");
                                // v2_2-32 変更開始
                                setxml.append("<support_basic_header>").append("\n");
                                setxml.append("<functionId><![CDATA[" + functionId + "]]></functionId>").append("\n");
                                setxml.append("</support_basic_header>").append("\n");
                                //setxml.append("<support_basic_header/>").append("\n");
                                // v2_2-32 変更終了
                                totalLines = bheadLines;
                                headerFlg = true;
                            } else {
                                headerFlg = false;
                            }
                            detailFlg = false;
                        }
                    } else {
                        setxml.append(wkBuffer.toString());
                        totalLines = totalLines + recordLines;
                        detailFlg = true;
                    }
                }
                if (headerFlg) {
                    setxml.append("</support_basic>").append("\n");
                }
            }
            setxml.append("</supportinfo>").append("\n");
        } else {
            // 対応基本情報詳細部
            if (dataList != null && dataList.size() > 0) {
                for (int i = 0; i < dataList.size(); i++) {
                    setxml.append("<supportinfo>").append("\n");
                    setxml.append("<support_basic>").append("\n");
                    // v2_2-32 変更開始
                    setxml.append("<support_basic_header>").append("\n");
                    setxml.append("<functionId><![CDATA[" + functionId + "]]></functionId>").append("\n");
                    setxml.append("</support_basic_header>").append("\n");
                    //setxml.append("<support_basic_header/>").append("\n");
                    // v2_2-32 変更終了

                    // 対応基本情報BO
                    SupportBasicOutputBO basicBO = (SupportBasicOutputBO) dataList.get(i);
                    StringBuffer wkBuffer = new StringBuffer();
                    // v2_2-32 変更開始
                    //int recordLines = appendBasicInfo(wkBuffer, basicBO, resBO);
                    int recordLines = appendBasicInfo(wkBuffer, basicBO, resBO, functionId);
                    // v2_2-32 変更終了
                    setxml.append(wkBuffer.toString());
                    totalLines = bheadLines + recordLines;
                    setxml.append("</support_basic>").append("\n");

                    // 対応履歴情報を取得します。
                    List historyList = getTaiouInfoList(resBO.getTaiouRirekiMap(), basicBO);
                    if (historyList != null && historyList.size() > 0) {
                        // 詳細データあるかどうか
                        boolean detailFlg = false;
                        // ヘッダーあるかどうか
                        boolean headerFlg = false;
                        for (int j = 0; j < historyList.size(); j++) {
                            if (j == 0) {
                                setxml.append("<support_history>").append("\n");
                                setxml.append("<support_history_header/>").append("\n");
                                totalLines = totalLines + dheadLines;
                                headerFlg = true;
                                detailFlg = false;
                            }
                            SupportHistoryOutputBO historyBO = (SupportHistoryOutputBO) historyList.get(j);
                            wkBuffer = new StringBuffer();
                            recordLines = appendHistoryInfo(wkBuffer, historyBO);

                            if (recordLines > printLines - totalLines) {
                                if (detailFlg) {
                                    setxml.append("<pagebreak1/>").append("\n");
                                    setxml.append("</support_history>").append("\n");

                                    // 新ページを作成
                                    setxml.append("<support_history>").append("\n");
                                    setxml.append("<support_history_header/>").append("\n");
                                    setxml.append(wkBuffer.toString());
                                    totalLines = dheadLines + recordLines;
                                    detailFlg = true;
                                    headerFlg = true;
                                } else {
                                    setxml.append(wkBuffer.toString());
                                    setxml.append("<pagebreak1/>").append("\n");
                                    setxml.append("</support_history>").append("\n");

                                    // 新ページを作成
                                    if (j != dataList.size() - 1) {
                                        setxml.append("<support_history>").append("\n");
                                        setxml.append("<support_history_header/>").append("\n");
                                        totalLines = dheadLines;
                                        headerFlg = true;
                                    } else {
                                        headerFlg = false;
                                    }
                                    detailFlg = false;
                                }
                            } else {
                                setxml.append(wkBuffer.toString());
                                totalLines = totalLines + recordLines;
                                detailFlg = true;
                            }
                        }
                        if (headerFlg) {
                            if (i != dataList.size() - 1) {
                                setxml.append("<pagebreak1/>").append("\n");
                            }
                            setxml.append("</support_history>").append("\n");
                        }
                    }
                    setxml.append("</supportinfo>").append("\n");
                }
            }
        }
        setxml.append("</support>").append("\n");
        return setxml.toString();
    }

    /**
     * <p>[概 要] XMLファイルに対応履歴情報を追加ます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bff 編集対象
     * @param historyBO 対応履歴情報BO
     * @return 編集結果
     */
    private static int appendHistoryInfo(StringBuffer bff, SupportHistoryOutputBO historyBO) {
        // マスク系存在フラグ
        boolean blnExistFlg = false;

        int defaultwds = 60;
        int sisankblwds = defaultwds;
        int sisankstwds = defaultwds;
        int billknmwds = defaultwds;
        int naiyouwds = 40;

        int defaultLine = 12;
        int cell1Line = defaultLine;
        int cell2Line = defaultLine;
        int maxLine = defaultLine;

        bff.append("<support_history_detail>").append("\n");

        // 対応日時
        String dt1 = convTimeStamp(historyBO.getTaiouMdt());
        String taiouMdt = "";
        // v2_2-15 変更開始
        if (dt1 != null && dt1.length() == 19) {
        //if (dt1 != null && dt1.length() == 16) {
        // v2_2-15 変更終了
            if (historyBO.getKeihodtSbt() == KeihoDtSbtFlgConstants.INIT_INFO) {
                taiouMdt = "(" + dt1 + ")";
            } else {
                taiouMdt = dt1;
            }
        }
        bff = appendItems(bff, taiouMdt, "taiouMdt");

        // 対応区分
        bff = appendItems(bff, historyBO.getTaiouKbnNm(), "taiouKbnNm");

        // エリア、県域、サービスセンタ
        bff = appendItems(bff, historyBO.getSitenNm(), "sitenNm");
        bff = appendItems(bff, historyBO.getEigyoNm(), "eigyoNm");
        bff = appendItems(bff, historyBO.getScNm(), "scNm");

        // ＲＥ試験
        String reSikenm = STR_NULL;
        if (historyBO.getResikenFlg() != NullValueConstants.INT_NULL) {
            if (historyBO.getResikenFlg() == ReSikenFlgConstants.FLAG_ON) {
                reSikenm = "ＲＥ試験中";
            }
        }
        bff = appendItems(bff, reSikenm, "reSiken");

        // ビル読み仮名、ビル、資産管理会社、フロア
        StringBuffer wkBuffer = new StringBuffer();
        String billknm = STR_NULL;

        if (historyBO.getBillKnm() != null && !historyBO.getBillKnm().equals("")) {
            billknm = historyBO.getBillKnm();
        }
        cell1Line = cell1Line + getItemLines(wkBuffer,
                billknmwds, billknm, "billKnm", true);
        bff.append(wkBuffer.toString());

        String billnm = STR_NULL;
        if (historyBO.getBillId() == null) {
            billnm = (historyBO.getBillTaNm() == null) ? "" : historyBO.getBillTaNm();
        } else {
            String bilRnm = historyBO.getBlrankNm();
            billnm = historyBO.getBillTaNm();
            if (billnm == null) {
                billnm = "";
                if (bilRnm == null) {
                    bilRnm = "";
                }
            } else if (bilRnm == null) {
                bilRnm = "";
            }
            billnm = StringUtil.ltrim(bilRnm + billnm);
        }
        if (billnm == null || billnm.equals("")) {
            billnm = STR_NULL;
        }
        bff = appendItems(bff, billnm, "billNm");

        // 資産管理会社（ビル）
        wkBuffer = new StringBuffer();
        String sisnkBlnm = STR_NULL;
        if (historyBO.getSisnkaiBkNm() != null && !historyBO.getSisnkaiBkNm().equals("")) {
            sisnkBlnm = historyBO.getSisnkaiBkNm();
        }

        cell1Line = cell1Line + getItemLines(wkBuffer, sisankblwds,
                sisnkBlnm, "sisnkaiBkNm", true);
        bff.append(wkBuffer.toString());

        String floornm = STR_NULL;

        if (historyBO.getFloorTaNm() != null && !historyBO.getFloorTaNm().equals("")) {
            floornm = historyBO.getFloorTaNm();
        }
        bff = appendItems(bff, floornm, "floorTaNm");

        // 設備、号器、ユニット台数、資産管理会社、資産管理事業所
        String taiouSotNm = historyBO.getTaiouSotNm();
        String sotNm2 = historyBO.getSotNm2();
        if (sotNm2 == null || sotNm2.length() == 0) {
            sotNm2 = STR_NULL;
        }
        if (taiouSotNm != null && taiouSotNm.getBytes().length > 40) {
            String[] sotiNames = StringSplitter.split(taiouSotNm, 40);
            sotNm2 = sotiNames[1];
            taiouSotNm = sotiNames[0];
        }
        bff = appendItems(bff, taiouSotNm, "taiouSotNm");
        bff = appendItems(bff, sotNm2, "sotNm2");
        // 号器
        String strGoki = STR_NULL;
        if (historyBO.getGoki() != NullValueConstants.INT_NULL) {
            strGoki = "号器：" + String.valueOf(historyBO.getGoki());
        }
        bff = appendItems(bff, strGoki, "goki");
        // ユニット台数
        String strUnitSu = STR_NULL;
        if (historyBO.getUnitSu() != NullValueConstants.INT_NULL) {
            strUnitSu = "ユニット台数：" + String.valueOf(historyBO.getUnitSu());
        }
        bff = appendItems(bff, strUnitSu, "unitSu");

        // 資産管理会社（設備）、資産管理事業所
        wkBuffer = new StringBuffer();
        cell1Line = cell1Line + getItemLines(wkBuffer, sisankstwds,
                historyBO.getSisnkaiTaNm(), "sisnkaiTaNm", true);
        bff.append(wkBuffer.toString());
        bff = appendItems(bff, historyBO.getSisnjgshNm(), "sisnjgshNm");

        // 設備試験
        String stsiken = STR_NULL;
        StringBuffer sbfSetbiSiken = new StringBuffer();
        int sikenFlg = historyBO.getSikenFlg();
        if (sikenFlg == SikenFlgConstants.FLAG_ON) {
            stsiken = "試験中";
        }
        sbfSetbiSiken.append(stsiken).append(",");

        // 遠隔試験
        String ensikenFlg = STR_NULL;
        if (historyBO.getEnsikenFlg() == EnsikenFlgConstants.FLG_TEST) {
            ensikenFlg = "遠隔試験中";
        }
        sbfSetbiSiken.append(ensikenFlg).append(",");

        // 設備新設
        String sinsetu = STR_NULL;
        if (historyBO.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
            sinsetu = "新設中";
        }
        sbfSetbiSiken.append(sinsetu);

        bff = appendItems(bff, sbfSetbiSiken.toString(), "setSiken");

        // 警報種別、警報内容、発生／復旧
        StringBuffer ksbNm = new StringBuffer();
        if (historyBO.getKeihousbtNm() != null) {
            ksbNm.append(historyBO.getKeihousbtNm());
        } else {
            ksbNm.append("");
        }
        if (historyBO.getKyoyuFlgNm() != null) {
            ksbNm.append(historyBO.getKyoyuFlgNm());
        }
        bff = appendItems(bff, ksbNm.toString(), "keihousbtNm");
        bff = appendItems(bff, historyBO.getKeihouTaNm(), "keihouTaNm");
        // 発生／復旧
        String heHuflg = STR_NULL;
        int intflg = historyBO.getHeHuFlg();
        if (intflg == HeHuFlgConstants.RESTORATION) {
            heHuflg = "復旧";
        } else if (intflg == HeHuFlgConstants.GENERATING) {
            heHuflg = "発生";
        }
        bff = appendItems(bff, heHuflg, "heHuflg");
        bff = appendItems(bff, historyBO.getTaioubunruiNm(), "taioubunruiNm");

        // 対応先
        wkBuffer = new StringBuffer();
        getItemLines(wkBuffer, defaultwds, historyBO.getAudiCompNm(), "audiCompNm", true);
        bff.append(wkBuffer.toString());

        wkBuffer = new StringBuffer();
        getItemLines(wkBuffer, defaultwds, historyBO.getAudiBumnNm(), "audiBumnNm", true);
        bff.append(wkBuffer.toString());

        wkBuffer = new StringBuffer();
        getItemLines(wkBuffer, defaultwds, historyBO.getAudiTaioTaNm(), "audiTaioTaNm", true);
        bff.append(wkBuffer.toString());

        wkBuffer = new StringBuffer();
        getItemLines(wkBuffer, defaultwds, historyBO.getAudiTel(), "audiTel", true);
        bff.append(wkBuffer.toString());

        // 連絡方向
        String renrakuDom = HTML_NBSP;
        int renrakuDomFlg = historyBO.getRenrakuDom();
        if (renrakuDomFlg == RenrakuDomConstants.LEFT) {
            renrakuDom = "↑";
        } else if (renrakuDomFlg == RenrakuDomConstants.RIGHT) {
            renrakuDom = "↓";
        }
        bff = appendItems(bff, renrakuDom, "renrakuDom");

        // 対応元
        wkBuffer = new StringBuffer();
        getItemLines(wkBuffer, defaultwds, historyBO.getJisya(), "jisya", true);
        bff.append(wkBuffer.toString());

        wkBuffer = new StringBuffer();
        getItemLines(wkBuffer, defaultwds, historyBO.getJibmn(), "jibmn", true);
        bff.append(wkBuffer.toString());

        wkBuffer = new StringBuffer();
        getItemLines(wkBuffer, defaultwds, historyBO.getTaiouNm(), "taiouNm", true);
        bff.append(wkBuffer.toString());

        // 対応内容
        String taiouNaiyo = historyBO.getTaiouNaiyo();
        String[] naiyo = new String[0];
        if (taiouNaiyo != null) {
            String[] temp = taiouNaiyo.split("\n");
            List naiyoList = new ArrayList();
            for (int i = 0; i < temp.length; i++) {
                String[] temp2 = StringSplitter.split(temp[i], naiyouwds);
                for (int j = 0; j < temp2.length; j++) {
                    naiyoList.add(temp2[j]);
                }
            }
            naiyo = (String[]) naiyoList.toArray(new String[0]);
        }

        if (naiyo != null && naiyo.length > 0) {
            for (int i = 0; i < naiyo.length; i++) {
                bff.append("<taiou_naiyo>");
                bff = appendItems(bff, naiyo[i], "taiouNaiyo");
                bff.append("</taiou_naiyo>");
            }
            cell2Line = naiyo.length;
        } else {
            bff.append("<taiou_naiyo>");
            bff = appendItems(bff, HTML_NBSP, "taiouNaiyo");
            bff.append("</taiou_naiyo>");
        }

        // 連絡手段、連絡結果
        bff = appendItems(bff, historyBO.getRenrakusNm(), "renrakusNm");
        String renrakuKekaNm = historyBO.getRenrakuKekaNm();
        int kekaCd = historyBO.getRenrakuKeka();
        if (kekaCd == RenrakuKekaConstants.ERROR) {
            if (historyBO.getNgYouin() != null && historyBO.getNgYouin().length() > 0) {
                renrakuKekaNm = renrakuKekaNm + "（" + historyBO.getNgYouin() + "）";
            }
        }
        bff = appendItems(bff, renrakuKekaNm, "renrakuKekaNm");

        // メール受領確認日時
        String dt2 = convTimeStamp(historyBO.getAudiJryoDt());
        if (dt2 == null || dt2.equals("")) {
            dt2 = STR_NULL_DATE;
        }
        bff = appendItems(bff, dt2, "audiJryoDt");

        // 関連ファイル
        String relatedFileCnt = historyBO.getRelatedFileCnt() > 0 ? "関連ファイル：有り" : STR_NULL;
        bff = appendItems(bff, relatedFileCnt, "relatedFileCnt");

        // 計測情報
        String keisokuId = "";
        if (historyBO.getKeisokuGid() != NullValueConstants.LONG_NULL) {
            keisokuId = "計測情報：有り";
        }
        if (keisokuId.length() > 0) {
            bff.append("<mask_info>");
            bff = appendItems(bff, keisokuId, "maskdata");
            bff.append("</mask_info>");
            blnExistFlg = true;
        }

        // 診断情報
        String shindanG = "";
        if (historyBO.getShindanG() != null && historyBO.getShindanG().length() > 0) {
            shindanG = "診断情報：有り";
        }
        if (shindanG.length() > 0) {
            bff.append("<mask_info>");
            bff = appendItems(bff, shindanG, "maskdata");
            bff.append("</mask_info>");
            blnExistFlg = true;
        }

        // 警報マスク
        int keihouflg = historyBO.getKeihoMskFlg();
        String strKeihouflg = "";
        if (keihouflg == KeihoMskFlgConstants.OUT) {
            strKeihouflg = "警報マスク：対象外";
        } else if (keihouflg == KeihoMskFlgConstants.TARGET) {
            strKeihouflg = "警報マスク：対象";
        } else if (keihouflg == KeihoMskFlgConstants.SUSPEND) {
            strKeihouflg = "警報マスク：中断";
        }

        // 警報マスク中
        int keihoucflg = historyBO.getKeihoMskcFlg();
        if (keihoucflg == KeihoMskcFlgConstants.MASK) {
            strKeihouflg = strKeihouflg + "、マスク中";
        }
        if (strKeihouflg.length() > 0) {
            bff.append("<mask_info>");
            bff = appendItems(bff, strKeihouflg, "maskdata");
            bff.append("</mask_info>");
            blnExistFlg = true;
        }

        // 停電マスク
        int teidenflg = historyBO.getTidenmskFlg();
        String strTeidenflg = "";
        if (teidenflg == TidenMskFlgConstants.FLG_NOT_TARGET) {
            strTeidenflg = "停電マスク：対象外";
        } else if (teidenflg == TidenMskFlgConstants.FLG_TARGET) {
            strTeidenflg = "停電マスク：対象";
        } else if (teidenflg == TidenMskFlgConstants.FLG_RELEASE) {
            strTeidenflg = "停電マスク：解除";
            blnExistFlg = true;
        }

        // 停電マスク中
        int teidencflg = historyBO.getTidenmskcFlg();
        if (teidencflg == TidenMskcFlgConstants.FLG_MASK
                || teidencflg == TidenMskcFlgConstants.BEFORE_JUDGE) {
            strTeidenflg = strTeidenflg + "、マスク中";
        }
        if (strTeidenflg.length() > 0) {
            bff.append("<mask_info>");
            bff = appendItems(bff, strTeidenflg, "maskdata");
            bff.append("</mask_info>");
            blnExistFlg = true;
        }

        // 放電中マスク
        int houdencflg = historyBO.getHoudenFlg();
        String strHoudencflg = "";
        if (houdencflg == HoudenFlgConstants.MASK) {
            strHoudencflg = "放電中マスク：マスク中";
        }
        if (strHoudencflg.length() > 0) {
            bff.append("<mask_info>");
            bff = appendItems(bff, strHoudencflg, "maskdata");
            bff.append("</mask_info>");
            blnExistFlg = true;
        }

        // 通信異常マスク
        int tushincflg = historyBO.getTushincFlg();
        String strTushincflg = "";
        if (tushincflg == TushinCFlgConstants.MASK) {
            strTushincflg = "通信異常マスク：マスク中";
        }
        if (strTushincflg.length() > 0) {
            bff.append("<mask_info>");
            bff = appendItems(bff, strTushincflg, "maskdata");
            bff.append("</mask_info>");
            blnExistFlg = true;
        }

        // B系マスク
        int bkeicflg = historyBO.getBkeiFlg();
        String strBkeicflg = "";
        if (bkeicflg == BkeiFlgConstants.FLG_MASK) {
            strBkeicflg = "B系マスク：マスク中";
        }
        if (strBkeicflg.length() > 0) {
            bff.append("<mask_info>");
            bff = appendItems(bff, strBkeicflg, "maskdata");
            bff.append("</mask_info>");
            blnExistFlg = true;
        }
        // 計測情報、診断情報、設備状態、マスク状態がいずれも存在しない場合処理します。
        if (!blnExistFlg) {
            bff.append("<mask_info>");
            bff = appendItems(bff, HTML_NBSP, "maskdata");
            bff.append("</mask_info>");
        }
        bff.append("</support_history_detail>").append("\n");

        maxLine = (maxLine > cell1Line) ? maxLine : cell1Line;
        maxLine = (maxLine > cell2Line) ? maxLine : cell2Line;

        return maxLine;
    }

    /**
     * <p>[概 要] XMLファイルに対応基本情報を追加ます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bff 編集対象
     * @param basicBO 対応基本情報BO
     * @param resBO 出力情報
     * @param functionId 呼び出し元機能ＩＤ
     * @return 最大行数
     */
    private static int appendBasicInfo(StringBuffer bff,
            // v2_2-32 変更開始
            //SupportBasicOutputBO basicBO, SupportInfoResBO resBO) {
            SupportBasicOutputBO basicBO, SupportInfoResBO resBO, String functionId) {
            // v2_2-32 変更終了
        int defaultwds = 60;
        int sisankblwds = defaultwds;
        int sisankstwds = defaultwds;
        int billknmwds = defaultwds;
        int fdcNowds = 20;
        int makerNmwds = 20;
        int naiyouwds = 40;

        int defaultLine = 14;
        int cell1Line = defaultLine;
        int cell2Line = defaultLine;
        int cell3Line = 0;
        int cell4Line = 0;
        int maxLine = defaultLine;

        bff.append("<support_basic_detail>").append("\n");
        // 対応番号
        bff = appendItems(bff, basicBO.getTaiouNo(), "taiouNo");

        // 対応状態
        int taiouJyotai = basicBO.getTaiouJyoutai();
        String strTaiouJyotai = "";
        if (taiouJyotai == TaiouJyoutaiCdConstants.YET) {
            strTaiouJyotai = "対応前";
        } else if (taiouJyotai == TaiouJyoutaiCdConstants.EXECUTING) {
            strTaiouJyotai = "対応中";
        } else if (taiouJyotai == TaiouJyoutaiCdConstants.FIN) {
            strTaiouJyotai = "対応完了";
        }
        bff = appendItems(bff, strTaiouJyotai, "taiouJyoutai");
        // v2_2-50 変更開始
        // SC引継ぎ
        //int scHikitugiFlg = basicBO.getScHikitugiFlg();
        //String strScHikitugiFlg = "未";
        //if (scHikitugiFlg == 1) {
        //    strScHikitugiFlg = "済";
        //}
        //bff = appendItems(bff, strScHikitugiFlg, "scHikitugiFlg");
        // xslファイルにはscHikitugiFlgとしてSC引継ぎフラグ名称を送信
        String scHikitsugiNm = basicBO.getScHikitugiFlgNm();
        bff = appendItems(bff, scHikitsugiNm, "scHikitugiFlg");
        // v2_2-50 変更終了

        // v2_2-32 追加開始
        // OPC表示名称
        String opcHyojiNm = basicBO.getOpcHyoujiNm();
        bff = appendItems(bff, opcHyojiNm, "opcHyojiNm");

        // 呼び出し元機能ＩＤ
        bff = appendItems(bff, functionId, "functionId");
        // v2_2-32 追加終了

        // 対応優先
        int taiouYusenCd = basicBO.getTaiouYusenCd();
        String taiouYusen = "";
        if (taiouYusenCd == TaiouYusenCdConstants.IMPORTANT) {
            taiouYusen = "重要";
        } else if (taiouYusenCd == TaiouYusenCdConstants.GENERAL) {
            taiouYusen = "一般";
        } else if (taiouYusenCd == TaiouYusenCdConstants.PRESERVATION) {
            taiouYusen = "保全";
        }
        bff = appendItems(bff, taiouYusen, "taiouYusenCd");

        // 情報区分
        String johokbnCd = "";
        if (basicBO.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_ON) {
            johokbnCd = JohoKbnNmConstants.STR_BL
                    + "（" + JohoKbnNmConstants.STR_MONITOR_ON + "）";
        } else if (basicBO.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_OFF) {
            johokbnCd = JohoKbnNmConstants.STR_BL
                    + "（" + JohoKbnNmConstants.STR_MONITOR_OFF + "）";
        } else if (basicBO.getJohokbnCd() == JohoKbnCdConstants.EXBIZ_MONITOR_ON) {
            johokbnCd = JohoKbnNmConstants.STR_EXBIZ
                    + "（" + JohoKbnNmConstants.STR_MONITOR_ON + "）";
        } else if (basicBO.getJohokbnCd() == JohoKbnCdConstants.EXBIZ_MONITOR_OFF) {
            johokbnCd = JohoKbnNmConstants.STR_EXBIZ
                    + "（" + JohoKbnNmConstants.STR_MONITOR_OFF + "）";
        }
        bff = appendItems(bff, johokbnCd, "johokbnCd");

        // 情報種別名称
        bff = appendItems(bff, basicBO.getJohosbtNm(), "johosbtNm");

        // エリア、県域、サービスセンタ
        bff = appendItems(bff, basicBO.getSitenNm(), "sitenNm");
        bff = appendItems(bff, basicBO.getEigyoNm(), "eigyoNm");
        bff = appendItems(bff, basicBO.getScNm(), "scNm");

        // ビル読み仮名、ビル、ＥＮＧ設置、特定作業、資産管理会社、フロア
        StringBuffer wkBuffer = new StringBuffer();
        String billknm = STR_NULL;

        if (basicBO.getBillKnm() != null && !basicBO.getBillKnm().equals("")) {
            billknm = basicBO.getBillKnm();
        }

        cell1Line = cell1Line + getItemLines(wkBuffer,
                billknmwds, billknm, "billKnm", true);
        bff.append(wkBuffer.toString());

        String billnm = STR_NULL;
        if (basicBO.getBillId() == null) {
            billnm = (basicBO.getBillTaNm() == null) ? "" : basicBO.getBillTaNm();
        } else {
            String bilRnm = basicBO.getBlrankNm();
            billnm = basicBO.getBillTaNm();
            if (billnm == null) {
                billnm = "";
                if (bilRnm == null) {
                    bilRnm = "";
                }
            } else if (bilRnm == null) {
                bilRnm = "";
            }
            billnm = StringUtil.ltrim(bilRnm + billnm);
        }
        if (billnm == null || billnm.equals("")) {
            billnm = STR_NULL;
        }

        bff = appendItems(bff, billnm, "billNm");
        // 資産管理会社（ビル）
        String sisnknm = STR_NULL;
        if (basicBO.getSisnkaiNm() != null && !basicBO.getSisnkaiNm().equals("")) {
            sisnknm = basicBO.getSisnkaiNm();
        }

        wkBuffer = new StringBuffer();
        cell1Line = cell1Line + getItemLines(wkBuffer, sisankblwds,
                sisnknm, "sisnkaiBkNm", true);
        bff.append(wkBuffer.toString());

        String floornm = STR_NULL;

        if (basicBO.getFloorTaNm() != null && !basicBO.getFloorTaNm().equals("")) {
            floornm = basicBO.getFloorTaNm();
        }
        bff = appendItems(bff, floornm, "floorTaNm");
        // ＥＮＧ設置
        String engineFlgNm = basicBO.getEngineFlgNm();
        if (engineFlgNm != null && engineFlgNm.length() > 0 && !engineFlgNm.equals(STR_NULL)) {
            engineFlgNm = "ＥＮＧ設置：" + engineFlgNm;
        }
        bff = appendItems(bff, engineFlgNm, "engineFlgNm");

        // 特定作業
        String tokuteiOnFlg = STR_NULL;
        if (basicBO.getTokuteiFlg() == TokuteiOnFlgConstants.FLAG_ON) {
            tokuteiOnFlg = "特定作業：有り";
        }
        bff = appendItems(bff, tokuteiOnFlg, "tokuteiOnFlg");

        // 設備、号器、ユニット台数、資産管理会社、資産管理事業所
        String taiouSotNm = basicBO.getTaiouSotNm();
        String sotNm2 = basicBO.getSotNm2();
        if (sotNm2 == null || sotNm2.length() == 0) {
            sotNm2 = STR_NULL;
        }
        if (taiouSotNm != null && taiouSotNm.getBytes().length > 40) {
            String[] sotiNames = StringSplitter.split(taiouSotNm, 40);
            sotNm2 = sotiNames[1];
            taiouSotNm = sotiNames[0];
        }
        bff = appendItems(bff, taiouSotNm, "taiouSotNm");
        bff = appendItems(bff, sotNm2, "sotNm2");

        // 号器
        String strGoki = STR_NULL;
        if (basicBO.getGoki() != NullValueConstants.INT_NULL) {
            strGoki = "号器：" + String.valueOf(basicBO.getGoki());
        }
        bff = appendItems(bff, strGoki, "goki");
        // ユニット台数
        String strUnitSu = STR_NULL;
        if (basicBO.getUnitSu() != NullValueConstants.INT_NULL) {
            strUnitSu = "ユニット台数：" + String.valueOf(basicBO.getUnitSu());
        }
        bff = appendItems(bff, strUnitSu, "unitSu");

        // 資産管理会社
        wkBuffer = new StringBuffer();
        cell1Line = cell1Line + getItemLines(wkBuffer, sisankstwds,
                basicBO.getSisnkaiTaNm(), "sisnkaiTaNm", true);
        bff.append(wkBuffer.toString());
        // 資産管理事業所
        bff = appendItems(bff, basicBO.getSisnjgshNm(), "sisnjgshNm");

        // 警報種別、警報内容、対応分類、発生日時、復旧日時
        String ksbNm = basicBO.getKeihousbtNm() == null ? "" : basicBO.getKeihousbtNm();
        if (basicBO.getKyoyuFlgNm() != null) {
            ksbNm = ksbNm + basicBO.getKyoyuFlgNm();
        }
        bff = appendItems(bff, ksbNm, "keihousbtNm");
        // 警報内容
        bff = appendItems(bff, basicBO.getKeihouTaNm(), "keihouTaNm");
        bff = appendItems(bff, basicBO.getTaioubunruiNm(), "taioubunruiNm");
        // 発生日時
        String hatuDt = convTimeStamp(basicBO.getHatuDt());
        // v2_2-15 変更開始
        if ((hatuDt.length() == 19)
        //if ((hatuDt.length() == 16)
                && (basicBO.getKeihodtHaSbt() == KeihoDtSbtFlgConstants.INIT_INFO)) {
            hatuDt = "(" + hatuDt + ")";
            //hatuDt = "(" + hatuDt.substring(0, 10) + ") ("
            //        + hatuDt.substring(11) + ")";
        }
        bff = appendItems(bff, hatuDt, "hatuDt");
        // 復旧日時
        String hukuDt = convTimeStamp(basicBO.getHukuDt());
        if ((hukuDt.length() == 19)
        //if ((hukuDt.length() == 16)
                && (basicBO.getKeihodtFuSbt() == KeihoDtSbtFlgConstants.INIT_INFO)) {
            hukuDt = "(" + hukuDt + ")";
            //hukuDt = "(" + hukuDt.substring(0, 10) + ") ("
            //        + hukuDt.substring(11) + ")";
        // v2_2-15 変更終了
        }
        if (hukuDt == null || hukuDt.length() == 0) {
            hukuDt = STR_NULL_DATE;
        }
        bff = appendItems(bff, hukuDt, "hukuDt");
        //CWK2-0103MA 削除開始
        //// 警報継続
        //String keizokuFlg = "";
        //if (basicBO.getKeizokuFlg() == KeizokuFlgConstants.ON) {
        //    keizokuFlg = "継続発生中";
        //}
        //bff = appendItems(bff, keizokuFlg, "keizokuFlg");
        //CWK2-0103MA 削除終了

        // ０報連絡状況
        int cd = basicBO.getZerohouCd();
        if (cd == ZerohouCdConstants.EXECUTING || cd == ZerohouCdConstants.FIN) {
            bff.append("<zerohou_info>");
            bff = appendItems(bff, String.valueOf(basicBO.getZerohouE()), "zerohouSu");
            bff.append("</zerohou_info>");
            bff.append("<zerohou_info>");
            bff = appendItems(bff, "/" , "zerohouSu");
            bff.append("</zerohou_info>");
            bff.append("<zerohou_info>");
            bff = appendItems(bff, String.valueOf(basicBO.getZerohouSu()), "zerohouSu");
            bff.append("</zerohou_info>");
            bff.append("<zerohou_info>");
            bff = appendItems(bff, "完了", "zerohouSu");
            bff.append("</zerohou_info>");
        } else {
            bff.append("<zerohou_info>");
            bff = appendItems(bff, STR_NULL, "zerohouSu");
            bff.append("</zerohou_info>");
        }

        // 電力会社連絡状況
        cd = basicBO.getRenDenCd();
        String text = STR_NULL;
        if (cd == RenDenCdConstants.FIN) {
            text = "完了";
        }
        bff = appendItems(bff, text, "renDenCd");

        // 駆付け要請
        cd = basicBO.getKaketukeReCd();
        text = STR_NULL;
        if (cd == KaketukeReCdConstants.FIN) {
            text = "完了";
        }
        bff = appendItems(bff, text, "kaketukeReCd");

        // 駆付け
        cd = basicBO.getKaketukeCd();
        text = STR_NULL;
        if (cd == KaketukeCdConstants.EXECUTING) {
            text = "中";
        } else if (cd == KaketukeCdConstants.FIN) {
            text = "完了";
        }
        bff = appendItems(bff, text, "kaketukeCd");

        // 修理措置
        cd = basicBO.getSyuuriCd();
        text = STR_NULL;
        if (cd == SyuuriCdConstants.EXECUTING) {
            text = "中";
        } else if (cd == SyuuriCdConstants.SUB_RECOVERY) {
            text = "仮回復";
        } else if (cd == SyuuriCdConstants.RECOVERY) {
            text = "本回復";
        }
        bff = appendItems(bff, text, "syuuriCd");

        // 終報連絡
        cd = basicBO.getRenEndCd();
        if (cd == RenEndCdConstants.EXECUTING || cd == RenEndCdConstants.FIN) {
            bff.append("<renend_info>");
            bff = appendItems(bff, String.valueOf(basicBO.getRenEndE()), "renEndCd");
            bff.append("</renend_info>");
            bff.append("<renend_info>");
            bff = appendItems(bff, "/" , "renEndCd");
            bff.append("</renend_info>");
            bff.append("<renend_info>");
            bff = appendItems(bff, String.valueOf(basicBO.getZerohouSu()), "renEndCd");
            bff.append("</renend_info>");
            bff.append("<renend_info>");
            bff = appendItems(bff, "完了", "renEndCd");
            bff.append("</renend_info>");
        } else {
            bff.append("<renend_info>");
            bff = appendItems(bff, STR_NULL, "renEndCd");
            bff.append("</renend_info>");
        }

        // 最終検査
        cd = basicBO.getEknsaCd();
        text = STR_NULL;
        if (cd == EKnsaConstants.FIN) {
            text = "完了";
        }
        bff = appendItems(bff, text, "eknsaCd");

        // 記事
        String kijiNaiyo = basicBO.getKiji400();
        String[] naiyo = new String[0];
        if (kijiNaiyo != null) {
            String[] temp = kijiNaiyo.split("\n");
            List naiyoList = new ArrayList();
            for (int i = 0; i < temp.length; i++) {
                String[] temp2 = StringSplitter.split(temp[i], naiyouwds);
                for (int j = 0; j < temp2.length; j++) {
                    naiyoList.add(temp2[j]);
                }
            }
            naiyo = (String[]) naiyoList.toArray(new String[0]);
        }
        if (naiyo != null && naiyo.length > 0) {
            for (int i = 0; i < naiyo.length; i++) {
                bff.append("<kiji_naiyo>");
                bff = appendItems(bff, naiyo[i], "kiji400");
                bff.append("</kiji_naiyo>");
            }
            cell2Line = naiyo.length;
        } else {
            bff.append("<kiji_naiyo>");
            bff = appendItems(bff, STR_NULL, "kiji400");
            bff.append("</kiji_naiyo>");
        }

        // 停電原因
        bff = appendItems(bff, basicBO.getTidenGein(), "tidenGeinCd");
        bff = appendItems(bff, basicBO.getSyukeiKbn(), "syukeiKbn");

        // FDC
        List list = getTaiouInfoList(resBO.getKosyoMap(), basicBO);
        if (list != null && list.size() > 0) {
            cell3Line = 0;
            for (int i = 0; i < list.size(); i++) {
                wkBuffer = new StringBuffer();
                cell3Line = cell3Line + getItemLines(wkBuffer, fdcNowds,
                        ((SupportFdcCardBO) list.get(i)).getCardNo(), "fdcNo", false);
                bff.append(wkBuffer.toString());
            }
        } else {
            bff.append("<fdcNo_info>");
            bff = appendItems(bff, STR_NULL, "fdcNo");
            bff.append("</fdcNo_info>");
        }

        // メーカ公開
        list = getTaiouInfoList(resBO.getMakerKoukaiMap(), basicBO);
        if (list != null && list.size() > 0) {
            cell4Line = 0;
            for (int i = 0; i < list.size(); i++) {
                wkBuffer = new StringBuffer();
                cell4Line = cell4Line + getItemLines(wkBuffer, makerNmwds,
                        ((SupportMakerOpenBO) list.get(i)).getMakerNm(), "makerNm", false);
                bff.append(wkBuffer.toString());
            }
        } else {
            bff.append("<makerNm_info>");
            bff = appendItems(bff, STR_NULL, "makerNm");
            bff.append("</makerNm_info>");
        }

        // 対応発行
        String taiouHakkou = "";
        if (basicBO.getTaiouHakkouMdt() == null || basicBO.getTaiouHakkouMdt().equals("")) {
            taiouHakkou = STR_NULL_DATE;
        } else {
            taiouHakkou = convTimeStamp(basicBO.getTaiouHakkouMdt());
        }
        bff = appendItems(bff, taiouHakkou, "taiouHakkouMdt");
        wkBuffer = new StringBuffer();
        getItemLines(wkBuffer, defaultwds, basicBO.getTaiouHakkouKnm(), "taiouHakkouKnm", true);
        bff.append(wkBuffer.toString());

        wkBuffer = new StringBuffer();
        getItemLines(wkBuffer, defaultwds, basicBO.getTaiouHakkouBnm(), "taiouHakkouBnm", true);
        bff.append(wkBuffer.toString());

        wkBuffer = new StringBuffer();
        getItemLines(wkBuffer, defaultwds, basicBO.getTaiouHakkouNm(), "taiouHakkouNm", true);
        bff.append(wkBuffer.toString());

        // 対応完了
        String taiouEnd = STR_NULL;
        if (basicBO.getTaiouKanMdt() == null || basicBO.getTaiouKanMdt().equals("")) {
            taiouEnd = STR_NULL_DATE;
        } else {
            taiouEnd = convTimeStamp(basicBO.getTaiouKanMdt());
        }
        bff = appendItems(bff, taiouEnd, "taiouKanMdt");
        wkBuffer = new StringBuffer();
        // 会社名（対応発行）
        if (basicBO.getTaiouEndKnm() != null && !basicBO.getTaiouEndKnm().equals("")) {
            taiouEnd = basicBO.getTaiouEndKnm();
        } else {
            taiouEnd = STR_NULL;
        }
        getItemLines(wkBuffer, defaultwds, taiouEnd, "taiouEndKnm", true);
        bff.append(wkBuffer.toString());

        wkBuffer = new StringBuffer();
        if (basicBO.getTaiouEndBnm() != null && !basicBO.getTaiouEndBnm().equals("")) {
            taiouEnd = basicBO.getTaiouEndBnm();
        } else {
            taiouEnd = STR_NULL;
        }
        getItemLines(wkBuffer, defaultwds, taiouEnd, "taiouEndBnm", true);
        bff.append(wkBuffer.toString());

        wkBuffer = new StringBuffer();
        if (basicBO.getTaiouEndNm() != null && !basicBO.getTaiouEndNm().equals("")) {
            taiouEnd = basicBO.getTaiouEndNm();
        } else {
            taiouEnd = STR_NULL;
        }
        getItemLines(wkBuffer, defaultwds, taiouEnd, "taiouEndNm", true);
        bff.append(wkBuffer.toString());
        bff.append("</support_basic_detail>").append("\n");

        maxLine = (maxLine > cell1Line) ? maxLine : cell1Line;
        maxLine = (maxLine > cell2Line) ? maxLine : cell2Line;
        maxLine = (maxLine > cell3Line) ? maxLine : cell3Line;
        maxLine = (maxLine > cell4Line) ? maxLine : cell4Line;

        return maxLine;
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
        // CWK2-0271 SI4 修正開始
//        bff.append(itemValue);
        bff.append(XMLUtil.createCDATASection(itemValue));
        // CWK2-0271 SI4 修正終了
        bff.append("</").append(itemName).append(">");
        return bff;
    }

    /**
     * <p>[概 要] XMLファイル要素を追加ます。</p>
     * <p>[詳 細] 特にありません。</p>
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
        // 記事
        int rtnInt = 0;
        String[] temp = StringSplitter.split(itemValue, itemLen);
        if (temp != null && temp.length > 0) {
            for (int i = 0; i < temp.length; i++) {
                bff.append("<").append(itemName).append("_info").append(">");
                bff = appendItems(bff, temp[i], itemName);
                bff.append("</").append(itemName).append("_info").append(">");
            }
            return temp.length;
        } else if (rtnSpace) {
            bff.append("<").append(itemName).append("_info").append(">");
            bff = appendItems(bff, HTML_NBSP, itemName);
            bff.append("</").append(itemName).append("_info").append(">");
            return 1;
        } else {
            return 0;
        }
    }

    /**
     * <p>[概 要] タイムスタンプをYYYY/MM/DD HH:mmの形で返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ts 変換前の日付
     * @return String 変換後の日付
     */
    private static String convTimeStamp(Object ts) {
        String tmp = "";
        if (ts != null) {
            if (ts instanceof String) {
                tmp = (String) ts;
            } else {
                tmp = ts.toString();
            }
        }
        String ret = tmp.replaceAll("-", "/");
        // v2_2-15 変更開始
        //if (ret.length() > 16) {
        //    ret = ret.substring(0, 16);
        if (ret.length() > 19) {
            ret = ret.substring(0, 19);
        // v2_2-15 変更終了
        }
        return ret;
    }

    /**
     * <p>[概 要] ＨＴＭＬの出力処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param setxml               XML
     * @param scrname              画面名
     * @param functionId           画面ＩＤ
     * @param type                 タイプ
     * @throws XsltHelperException HTML取得時に失敗した場合
     * @throws IOException         URLを送ってIE起動に失敗した場合
     */
    public static void outputHtml(String setxml, String scrname, String functionId, int type)
    throws XsltHelperException, IOException {
        final String pass = ClientCommonPathConstants.HTML_PATH + ClientUtil.FILE_SEPARATOR;
        String xsltFileName = XSLT_FILE_NAME1;
        if (type == 1) {
            xsltFileName = XSLT_FILE_NAME1;
        } else if (type == 2) {
            xsltFileName = XSLT_FILE_NAME2;
        } else if (type == 3) {
            xsltFileName = XSLT_FILE_NAME3;
        }
        String sethtml = SComXsltHelper.transform(setxml, xsltFileName, OUT_ENCODE_SHIFT_JIS);
        // ファイル名の取得します。
        SimpleDateFormat date = new SimpleDateFormat("yyyyMMddHHmmss");
        String filename = pass + scrname + "-" + date.format(new Date()) + ".html";
        // FileOutputStreamクラス宣言します。
        FileOutputStream fos = null;

        // CWK2-0089 SI3 リソース改善 修正開始
//        // FileOutputStreamクラス生成します。
//        fos = new FileOutputStream(filename);
//        fos.write(sethtml.getBytes());
//        HtmlUtil.showie(filename);

        try {

            // FileOutputStreamクラス生成します。
            fos = new FileOutputStream(filename);
            fos.write(sethtml.getBytes());
            HtmlUtil.showie(filename);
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
     * <p>[概 要] 対応基本ＩＤに関連する情報リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param infoMap 情報マップ
     * @param basicBO 対応基本情報
     * @return 情報リスト
     */
    private static List getTaiouInfoList(Map infoMap, SupportBasicOutputBO basicBO) {
        if (infoMap == null || basicBO == null) {
            return null;
        }
        long taiouId = basicBO.getTaiouId();
        List infoList = (List) infoMap.get(new Long(taiouId));
        return infoList;
    }
}

/*
 * $Log: SupportInfoPrintXmlHelper.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */