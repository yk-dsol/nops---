package jp.co.ntt_f.ops.client.support.support.supportbasic.common;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.util.CsvHelper;
import jp.co.ntt_f.ops.client.base.util.CsvHelperException;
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
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
//CWK2-0103MA 削除開始
//import jp.co.ntt_f.ops.common.constants.KeizokuFlgConstants;
//CWK2-0103MA 削除終了
import jp.co.ntt_f.ops.common.constants.KyoyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.RenDenCdConstants;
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
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportBasicOutputBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportFdcCardBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportHistoryOutputBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoResBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportMakerOpenBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応情報のＣＳＶ出力処理をするクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - なし。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/08/16 CWK2-0103MA 対応。
 *            2006/12/21 v2_2-15 修正
 *            2007/01/15 v2_2-32,50 変更
 *            2007/02/07 v2_2-32 変更
 *            2007/03/23 CW22-0231SI 対応。
 *            2007/04/12 CW22-0237SI 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 千葉 哲也 初版
 * @author 2006/08/16 内海 淳 CWK2-0103MA 対応
 * @author 2006/12/21 田中 正晃 v2_2-15 修正
 * @author 2007/01/15 田中 正晃 v2_2-32,50 変更
 * @author 2007/02/07 小西仁志 v2_2-32 変更
 * @author 2007/03/23 松島 寿 CW22-0231SI 対応
 * @author 2007/04/12 稲澤 佑大 CW22-0237SI 対応
 */
public final class SupportInfoListFileOutput {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportInfoListFileOutput.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SupportInfoListFileOutput.class);

    /**
     * 定数半角スペースです。
     */
    private static final String HALF_SPACE = " ";

    /**
     * 定数全角「－」です。
     */
    private static final String ALL_STR_NULL = "－";

    /**
     * 定数半角「-」です。
     */
    private static final String HALF_STR_NULL = "-";

    /**
     * 定数「？」です。
     */
    private static final String STR_NO_DATA = "？";

    /**
     * 定数「""（空白）」です。
     */
    private static final String STR_BLANK = "";

    // v_2-32 追加開始
    /**
     * ＣＳＶ出力用（対応情報検索一覧）のヘッダです。
     */
    private static final String TAIOU_JOHO_KENSAKU_ICHIRAN = "対応情報検索一覧";
    // v_2-32 追加終了

    // v_2-32 追加開始
    /**
     * ＣＳＶ出力用（対応情報詳細）のヘッダです。
     */
    private static final String TAIOU_JOHO_SHOSAI = "対応情報詳細";
    // v_2-32 追加終了

    /**
     * ＣＳＶ出力用（対応基本情報）のヘッダです。
     */
    private static final String SUPPORT_INFO_TITLE = "対応基本情報";

    /**
     * ＣＳＶ出力用（対応基本履歴情報）のヘッダです。
     */
    private static final String SUPPORT_INFO_HISTORY_TITLE = "対応履歴情報";

    /**
     * ＣＳＶ出力用（対応基本情報）のヘッダです。
     */
    // v2_2-32 変更開始
    //private static final String[] SUPPORT_INFO_HEAD = {
    private static final String[] SUPPORT_BASIC_HEAD = {
        "対応番号", "対応状態", "ＳＣ引継", "優先度", "情報区分", "監視設備",
        // CW22-0231SI 削除行
        //"対応番号", "対応状態", "ＳＣ引継", "ＯＰＣ表示", "優先度", "情報区分", "監視設備",
        "情報種別 ", "エリア", "県域", "サービスセンタ", "ビル", "ビルランク",
        "ＥＮＧ設置", "特定作業", "ビル読み仮名", "ビル資産管理会社", "フロア", "設備（共有）",
        "設備（個別）", "号器", "ユニット台数", "設備資産管理会社", "設備資産管理事業所", "設備群",
        "設備種別群", "警報種別", "他ビル共有", "警報内容", "警報識別", "対応分類",
        //CWK2-0103MA 修正開始
        //"発生日時", "発生日時識別", "復旧日時  ", "復旧日時識別", "警報継続", "０報連絡必要数",
        "発生日時", "発生日時識別", "復旧日時  ", "復旧日時識別", "０報連絡必要数",
        //CWK2-0103MA 修正終了
        "０報連絡完了数", "０報連絡状態", "電力会社連絡状態", "駆付け要請状態", "駆付け状態", "修理・措置状態",
        "終報連絡必要数", "終報連絡完了数", "終報連絡状態", "最終検査", "記事", "停電原因",
        "集計区分", "ＦＤＣ", "メーカ公開", "対応発行日時", "対応発行会社", "対応発行部署",
        "対応発行担当者", "対応完了日時", "対応完了会社", "対応完了部署", "対応完了担当者"
    };

    /**
     * ＣＳＶ出力用（対応基本履歴情報）のヘッダです。
     */
    private static final String[] SUPPORT_INFO_HISTORY_HEAD = {
        "対応日時", "警報日時識別", "対応区分", "エリア", "県域", "サービスセンタ", "ビル",
        "ビルランク", "ビル読み仮名", "ビル資産管理会社", "フロア", "設備（共有）", "設備（個別）", "号器",
        "ユニット台数", "設備資産管理会社", "設備資産管理事業所", "設備群", "警報種別", "他ビル共有", "警報内容",
        "警報識別", "対応分類  ", "発生／復旧", "計測情報", "診断情報 ", "ＲＥ試験 ", "設備試験 ",
        "遠隔試験", "設備新設", "警報マスク設定", "警報マスク", "停電マスク設定", "停電マスク", "放電中マスク",
        "通信異常マスク", "Ｂ系マスク", "対応先会社", "対応先部署", "対応先担当者", "連絡番号", "連絡方向 ", "対応元会社",
        "対応元部署", "対応元担当者", "対応内容", "連絡手段", "連絡結果", "メール受領確認日時", "関連ファイル"
    };

    // v2_2-32 追加開始
    /**
     * ＣＳＶ出力用（対応基本情報検索結果）のヘッダです。
     */
    private static final String[] SUPPORT_INFO_SRCH_HEAD = {
        "対応番号", "対応状態", "ＳＣ引継", "ＯＰＣ表示", "優先度", "情報区分", "監視設備",
        "情報種別 ", "エリア", "県域", "サービスセンタ", "ビル", "ビルランク",
        "ＥＮＧ設置", "特定作業", "ビル読み仮名", "ビル資産管理会社", "フロア", "設備（共有）",
        "設備（個別）", "号器", "ユニット台数", "設備資産管理会社", "設備資産管理事業所", "設備群",
        "設備種別群", "警報種別", "他ビル共有", "警報内容", "警報識別", "対応分類",
        "発生日時", "発生日時識別", "復旧日時  ", "復旧日時識別", "０報連絡必要数",
        "０報連絡完了数", "０報連絡状態", "電力会社連絡状態", "駆付け要請状態", "駆付け状態", "修理・措置状態",
        "終報連絡必要数", "終報連絡完了数", "終報連絡状態", "最終検査", "記事", "停電原因",
        "集計区分", "ＦＤＣ", "メーカ公開", "対応発行日時", "対応発行会社", "対応発行部署",
        "対応発行担当者", "対応完了日時", "対応完了会社", "対応完了部署", "対応完了担当者"
    };
    // v2_2-32 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からインスタンスを生成することはできません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private SupportInfoListFileOutput() { }

    /**
     * <p>[概 要] ＣＳＶ出力処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resBO レスポンスBO
     * @param parentFrame 親画面
     * @param scrname 画面名
     * @param csvflg ＣＳＶ処理フラグ
     * @throws CsvHelperException ＣＳＶ出力に失敗した場合
     */
    public static void outputCsvMain(SupportInfoResBO resBO, AbstractFrame parentFrame,
            String scrname, int csvflg) throws CsvHelperException {
        ArrayList setCsvList = new ArrayList();

        // ヘッダー部作成
        // v2_2-32 変更開始
        //setCsvList = getCsvListHeader(setCsvList, csvflg);
        setCsvList = getCsvListHeader(setCsvList, csvflg, scrname);
        // データ部作成
        //setCsvList = getCsvList(resBO, setCsvList, csvflg);
        setCsvList = getCsvList(resBO, setCsvList, csvflg, scrname);
        // v2_2-32 変更終了
        // ＣＳＶファイル出力
        CsvHelper.saveFile(setCsvList, parentFrame, getCsvFileNM(scrname, csvflg));
    }

    /**
     * <p>[概 要] ＣＳＶ出力ファイルの名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param scrname             画面名
     * @param csvflg             ＣＳＶ処理フラグ
     * @return 取得したＣＳＶファイルの名称
     */
    public static String getCsvFileNM(String scrname, int csvflg) {

        StringBuffer sbfCsvNM = new StringBuffer(scrname);

        // 実行したファイル出力名を設定
        if (csvflg == 1) {
            sbfCsvNM.append("(基本一括)");
        } else if (csvflg == 2) {
            sbfCsvNM.append("(基本＋履歴一括)");
        } else if (csvflg == 3) {
            sbfCsvNM.append("(基本＋履歴)");
        }
        // ＣＳＶファイル名称の設定
        SimpleDateFormat date = new SimpleDateFormat("yyyyMMddHHmmss");
        sbfCsvNM.append("-").append(date.format(new Date()));

        return sbfCsvNM.toString();
    }

    /**
     * <p>[概 要] ＣＳＶのヘッダ部を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param setCsvList          ＣＳＶ作成リスト
     * @param csvflg             ＣＳＶ処理フラグ
     * @param title              呼び出し
     * @return ＣＳＶのヘッダー部
     */
    private static ArrayList getCsvListHeader(ArrayList setCsvList, int csvflg, String title) {
        ArrayList csvlist = new ArrayList();

        // v2_2-32 追加開始
        String[] SUPPORT_INFO_HEAD = SUPPORT_BASIC_HEAD;
        if (TAIOU_JOHO_KENSAKU_ICHIRAN.equals(title)
                || TAIOU_JOHO_SHOSAI.equals(title)) {
            SUPPORT_INFO_HEAD = SUPPORT_INFO_SRCH_HEAD;
        }
        // v2_2-32 追加終了
        if (csvflg == 1) {
            // 対応基本
            csvlist.add(SUPPORT_INFO_TITLE);
            for (int i = 0; i < SUPPORT_INFO_HEAD.length - 1; i++) {
                csvlist.add(STR_BLANK);
            }
            setCsvList.add(csvlist);
            csvlist = new ArrayList();
            // 対応基本部分
            for (int i = 0; i < SUPPORT_INFO_HEAD.length; i++) {
                csvlist.add(SUPPORT_INFO_HEAD[i]);
            }
            setCsvList.add(csvlist);
        // 履歴も出力する場合のみ
        } else if (csvflg == 2 || csvflg == 3) {
            // 対応基本
            csvlist.add(SUPPORT_INFO_TITLE);
            for (int i = 0; i < SUPPORT_INFO_HEAD.length - 1; i++) {
                csvlist.add(STR_BLANK);
            }
            csvlist.add(SUPPORT_INFO_HISTORY_TITLE);
            // 対応基本履歴
            for (int i = 0; i < SUPPORT_INFO_HISTORY_HEAD.length - 1; i++) {
                csvlist.add(STR_BLANK);
            }
            setCsvList.add(csvlist);
            csvlist = new ArrayList();
            // 対応基本部分
            for (int i = 0; i < SUPPORT_INFO_HEAD.length; i++) {
                csvlist.add(SUPPORT_INFO_HEAD[i]);
            }
            // 対応基本履歴部分
            for (int i = 0; i < SUPPORT_INFO_HISTORY_HEAD.length; i++) {
                csvlist.add(SUPPORT_INFO_HISTORY_HEAD[i]);
            }
            setCsvList.add(csvlist);
        }
        return setCsvList;
    }

    /**
     * <p>[概 要] ＣＳＶのリスト部を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resBO         レスポンスBO
     * @param setCsvList          ＣＳＶ作成リスト
     * @param csvflg             ＣＳＶ処理フラグ
     * @param title              呼び出し元機能タイトル
     * @return ＣＳＶのヘッダー部
     */
    // v2_2-32 変更開始
    //private static ArrayList getCsvList(SupportInfoResBO resBO, ArrayList setCsvList, int csvflg) {
    private static ArrayList getCsvList(SupportInfoResBO resBO, ArrayList setCsvList, int csvflg, String title) {
    // v2_2-32 変更終了

        ArrayList csvlist = null;
        ArrayList csvlistwk = null;
        SupportBasicOutputBO basicBO = null;

        // 対応基本情報リストを取得します。
        List dataList = resBO.getBasicResultList();

        // 対応基本部分
        if (csvflg == 1) {
            if (dataList != null && dataList.size() > 0) {
                for (int i = 0; i < dataList.size(); i++) {
                    csvlist = new ArrayList();
                    basicBO = (SupportBasicOutputBO) dataList.get(i);
                    // 対応基本情報詳細部
                    // v2_2-32 変更開始
                    //setCsvList.add(getCsvListData(csvlist, basicBO, resBO, title));
                    setCsvList.add(getCsvListData(csvlist, basicBO, resBO, title));
                    // v2_2-32 変更終了
                }
            }
        // 履歴も出力する場合のみ
        } else if (csvflg == 2 || csvflg == 3) {
            if (dataList != null && dataList.size() > 0) {
                List historyList = null;
                for (int i = 0; i < dataList.size(); i++) {
                    csvlistwk = new ArrayList();
                    basicBO = (SupportBasicOutputBO) dataList.get(i);
                    // 対応基本情報詳細部
                    // v2_2-32 変更開始
                    //csvlistwk = getCsvListData(csvlistwk, basicBO, resBO);
                    csvlistwk = getCsvListData(csvlistwk, basicBO, resBO, title);
                    // v2_2-32 変更終了

                    historyList = getTaiouInfoList(resBO.getTaiouRirekiMap(), basicBO);
                    if (historyList != null && historyList.size() > 0) {
                        SupportHistoryOutputBO historyBO = null;
                        for (int j = 0; j < historyList.size(); j++) {
                            csvlist = new ArrayList((Collection)csvlistwk.clone());
                            // 対応情報部分を設定
                            historyBO = (SupportHistoryOutputBO) historyList.get(j);
                            // 対応基本情履歴報詳細部
                            setCsvList.add(getCsvListHistoryData(csvlist, historyBO));
                        }
                    } else {
                        // 対応基本のみ格納
                        setCsvList.add(csvlistwk);
                    }
                }
            }
        }
        return setCsvList;
    }

    /**
     * <p>[概 要] ＣＳＶのリスト部のデータ（対応基本）を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param csvlist ＣＳＶ作成リスト
     * @param basicBO 対応基本情報詳細部
     * @param resBO 出力情報
     * @param title 呼び出し元の機能名称
     * @return ＣＳＶのヘッダー部
     */
    private static ArrayList getCsvListData(ArrayList csvlist,
            // v2_2-32 変更開始
            //SupportBasicOutputBO basicBO, SupportInfoResBO resBO) {
            SupportBasicOutputBO basicBO, SupportInfoResBO resBO, String title) {
            // v2_2-32 変更終了
        // 対応番号
        csvlist.add(basicBO.getTaiouNo());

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
        csvlist.add(strTaiouJyotai);

        // v2_2-50 追加開始
        // SC引継ぎ
        //int scHikitugiFlg = basicBO.getScHikitugiFlg();
        //String strScHikitugiFlg = "未";
        //if (scHikitugiFlg == 1) {
        //    strScHikitugiFlg = "済";
        //}
        //csvlist.add(strScHikitugiFlg);
        String scHikitsugiNm = basicBO.getScHikitugiFlgNm();
        csvlist.add(scHikitsugiNm);
        // v2_2-50 追加終了

        // v2_2-32 追加開始
        if (TAIOU_JOHO_KENSAKU_ICHIRAN.equals(title)
                || TAIOU_JOHO_SHOSAI.equals(title)) {
            // OPC表示名称
            String opcHyojiNm = basicBO.getOpcHyoujiNm();
            csvlist.add(opcHyojiNm);
        }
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
        csvlist.add(taiouYusen);

        // 情報区分
        String johokbnCd = "";
        String strKanshiStb = "";
        if (basicBO.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_ON) {
            johokbnCd = JohoKbnNmConstants.STR_BL;
            strKanshiStb = JohoKbnNmConstants.STR_MONITOR_ON;
        } else if (basicBO.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_OFF) {
            johokbnCd = JohoKbnNmConstants.STR_BL;
            strKanshiStb = JohoKbnNmConstants.STR_MONITOR_OFF;
        } else if (basicBO.getJohokbnCd() == JohoKbnCdConstants.EXBIZ_MONITOR_ON) {
            johokbnCd = JohoKbnNmConstants.STR_EXBIZ;
            strKanshiStb = JohoKbnNmConstants.STR_MONITOR_ON;
        } else if (basicBO.getJohokbnCd() == JohoKbnCdConstants.EXBIZ_MONITOR_OFF) {
            johokbnCd = JohoKbnNmConstants.STR_EXBIZ;
            strKanshiStb = JohoKbnNmConstants.STR_MONITOR_OFF;
        }
        csvlist.add(johokbnCd);

        // 監視設備
        csvlist.add(strKanshiStb);
        // 情報種別名称
        csvlist.add(convNoDataFormat(basicBO.getJohosbtNm(), 5));
        // エリア、県域、サービスセンタ
        csvlist.add(convNoDataFormat(basicBO.getSitenNm(), 5));
        csvlist.add(convNoDataFormat(basicBO.getEigyoNm(), 5));
        csvlist.add(convNoDataFormat(basicBO.getScNm(), 10));

        // ビル名
        String billnm = "";
        if (basicBO.getBillId() == null) {
            billnm = (basicBO.getBillTaNm() == null) ? "" : basicBO.getBillTaNm();
        } else if (basicBO.getBillTaNm() != null) {
            billnm = basicBO.getBillTaNm();
        }
        csvlist.add(convNoDataFormat(billnm, 0));

        // ビルランク名称
        // ビルランクコード
        // ０：最重要
        // １：重要
        // ２：標準
        int blRrankCode = basicBO.getBlrankCd();
        String blRankName = "";
        if (blRrankCode == 0) {
            blRankName = "最重要";
        } else if (blRrankCode == 1) {
            blRankName = "重要";
        }
        csvlist.add(blRankName);

        // ＥＮＧ設置
        csvlist.add(convNoDataFormat(basicBO.getEngineFlgNm(), 5));
        // 特定作業
        String tokuteiOnFlg = "";
        if (basicBO.getTokuteiFlg() == TokuteiOnFlgConstants.FLAG_ON) {
            tokuteiOnFlg = "有り";
        } else {
            tokuteiOnFlg = "無し";
        }
        csvlist.add(tokuteiOnFlg);

        // ビル読み仮名
        csvlist.add(convNoDataFormat(basicBO.getBillKnm(), 30));
        // 資産管理会社（ビル）
        csvlist.add(convNoDataFormat(basicBO.getSisnkaiNm(), 20));
        // フロア
        csvlist.add(convNoDataFormat(basicBO.getFloorTaNm(), 0));

        String taiouSotNm = convNoDataFormat(basicBO.getTaiouSotNm(), 0);
        String sotNm2 = basicBO.getSotNm2();
        if (sotNm2 == null || sotNm2.length() == 0) {
            sotNm2 = "";
        }
        // 設備（共有）
        csvlist.add(taiouSotNm);
        // 設備（個別）
        csvlist.add(sotNm2);

        // 号器
        String strGoki = "";
        if (basicBO.getGoki() != NullValueConstants.INT_NULL) {
            strGoki = String.valueOf(basicBO.getGoki());
        }
        csvlist.add(strGoki);
        // ユニット台数
        String strUnitSu = "";
        if (basicBO.getUnitSu() != NullValueConstants.INT_NULL) {
            strUnitSu = String.valueOf(basicBO.getUnitSu());
        }
        csvlist.add(strUnitSu);

        // 資産管理会社（設備）
        csvlist.add(convNoDataFormat(basicBO.getSisnkaiTaNm(), 0));
        // 資産管理事業所（設備）
        csvlist.add(convNoDataFormat(basicBO.getSisnjgshNm(), 0));
        // 設備郡
        csvlist.add(convNoDataFormat(basicBO.getSotignNm(), 12));
        // 設備種別郡
        csvlist.add(convNoDataFormat(basicBO.getSotisbtNm(), 24));
        // 警報種別
        csvlist.add(convNoDataFormat(basicBO.getKeihousbtNm(), 0));
        // 他ビル共有
        if (basicBO.getKyoyuFlg() == KyoyuFlgConstants.EXIST) {
            csvlist.add("共有");
        } else {
            csvlist.add("");
        }
        // 警報内容
        csvlist.add(convNoDataFormat(basicBO.getKeihouTaNm(), 0));
        // 警報識別
        String kskbtNm = "";
        if (basicBO.getKeihoSibtCd() == KeihoSibtCdConstants.CHANGE_GROUND) {
            kskbtNm = "地気";
        } else if (basicBO.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD) {
            kskbtNm = "計測しきい値";
        } else if (basicBO.getKeihoSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD) {
            kskbtNm = "時間しきい値";
        } else if (basicBO.getKeihoSibtCd() == KeihoSibtCdConstants.MACRO) {
            kskbtNm = "マクロ";
        } else if (basicBO.getKeihoSibtCd() == KeihoSibtCdConstants.COMM_TROUBLE) {
            kskbtNm = "通信異常";
        }
        csvlist.add(kskbtNm);
        // 対応分類
        csvlist.add(convNoDataFormat(basicBO.getTaioubunruiNm(), 0));
        // 警報発生日時
        csvlist.add(convTimeStamp(basicBO.getHatuDt()));
        // 警報発生識別
        String keihesbt = "";
        
        // CW22-0237SI 変更開始
        //if (basicBO.getKeihodtHaSbt() == KeihoDtSbtFlgConstants.CHG_INFO) {
        //    keihesbt = "";
        //} else if (basicBO.getKeihodtHaSbt() == NullValueConstants.INT_NULL){

        //    keihesbt = "日時不明";
        //}
        // CW22-0237SI 変更終了
        
        if (basicBO.getKeihodtHaSbt() == KeihoDtSbtFlgConstants.CHG_INFO
                || basicBO.getKeihodtHaSbt() == NullValueConstants.INT_NULL) {
            keihesbt = "";
        } else if (basicBO.getKeihodtHaSbt() == KeihoDtSbtFlgConstants.INIT_INFO) {

            keihesbt = "日時不明";
        }
        
        csvlist.add(keihesbt);
        // 警報復旧日時
        csvlist.add(convTimeStamp(basicBO.getHukuDt()));
        // 警報復旧識別
        String keifusbt = "";
        if (basicBO.getKeihodtFuSbt() == KeihoDtSbtFlgConstants.CHG_INFO
                || basicBO.getKeihodtFuSbt() == NullValueConstants.INT_NULL) {
            keifusbt = "";
            
        //  CW22-0237SI 変更開始
        //} else if (basicBO.getKeihodtFuSbt() == NullValueConstants.INT_NULL
        //        || basicBO.getKeihodtFuSbt() == KeihoDtSbtFlgConstants.INIT_INFO) {
        //  CW22-0237SI 変更終了
        } else if (basicBO.getKeihodtFuSbt() == KeihoDtSbtFlgConstants.INIT_INFO) {                
        //  CW22-0237SI 変更行
        //  keihesbt = "日時不明";
            keifusbt = "日時不明";
        }
        csvlist.add(keifusbt);
        //CWK2-0103MA 削除開始
        //// 警報継続
        //String keizokuFlg = "";
        //if (basicBO.getKeizokuFlg() == KeizokuFlgConstants.ON) {
        //    keizokuFlg = "継続発生中";
        //}
        //csvlist.add(keizokuFlg);
        //CWK2-0103MA 削除終了

        // ０報連絡必要数
        csvlist.add(String.valueOf(basicBO.getZerohouSu()));
        // ０報連絡完了数
        csvlist.add(String.valueOf(basicBO.getZerohouE()));
        // ０報連絡状況
        int cd = basicBO.getZerohouCd();
        String text = "";
        if (basicBO.getZerohouSu() >= basicBO.getZerohouE()
                && basicBO.getZerohouE() > 0) {
            text = "完了";
        }
        csvlist.add(text);

        // 電力会社連絡状況
        cd = basicBO.getRenDenCd();
        text = "";
        if (cd == RenDenCdConstants.FIN) {
            text = "完了";
        }
        csvlist.add(text);

        // 駆付け要請
        cd = basicBO.getKaketukeReCd();
        text = "";
        if (cd == KaketukeReCdConstants.FIN) {
            text = "完了";
        }
        csvlist.add(text);

        // 駆付け
        cd = basicBO.getKaketukeCd();
        text = "";
        if (cd == KaketukeCdConstants.EXECUTING) {
            text = "中";
        } else if (cd == KaketukeCdConstants.FIN) {
            text = "完了";
        }
        csvlist.add(text);

        // 修理措置
        cd = basicBO.getSyuuriCd();
        text = "";
        if (cd == SyuuriCdConstants.EXECUTING) {
            text = "中";
        } else if (cd == SyuuriCdConstants.SUB_RECOVERY) {
            text = "仮回復";
        } else if (cd == SyuuriCdConstants.RECOVERY) {
            text = "本回復";
        }
        csvlist.add(text);

        // 終報連絡必要数
        csvlist.add(String.valueOf(basicBO.getZerohouSu()));
        // 終報連絡完了数
        csvlist.add(String.valueOf(basicBO.getRenEndE()));
        // 終報連絡
        cd = basicBO.getRenEndCd();
        text = "";
        if (basicBO.getZerohouSu() >= basicBO.getRenEndE()
                && basicBO.getRenEndE() > 0) {
            text = "完了";
        }
        csvlist.add(text);

        // 最終検査
        cd = basicBO.getEknsaCd();
        text = "";
        if (cd == EKnsaConstants.FIN) {
            text = "完了";
        }
        csvlist.add(text);

        // 記事
        csvlist.add(convNoDataFormat(basicBO.getKiji400(), 0));
        // 停電原因
        csvlist.add(convNoDataFormat(basicBO.getTidenGein(), 10));
        csvlist.add(convNoDataFormat(basicBO.getSyukeiKbn(), 0));

        // FDC
        String fdcNo = "";
        List list = getTaiouInfoList(resBO.getKosyoMap(), basicBO);
        if (list != null && list.size() > 0) {
            StringBuffer txtBuf = new StringBuffer();
            for (int i = 0; i < list.size(); i++) {
                if (i > 0) {
                    txtBuf.append(HALF_SPACE);
                }
                txtBuf.append(((SupportFdcCardBO) list.get(i)).getCardNo());
            }
            fdcNo = txtBuf.toString();
        }
        csvlist.add(fdcNo);

        // メーカ公開
        String makerNm = "";
        list = getTaiouInfoList(resBO.getMakerKoukaiMap(), basicBO);
        if (list != null && list.size() > 0) {
            StringBuffer txtBuf = new StringBuffer();
            for (int i = 0; i < list.size(); i++) {
                if (i > 0) {
                    txtBuf.append(HALF_SPACE);
                }
                txtBuf.append(((SupportMakerOpenBO) list.get(i)).getMakerNm());
            }
            makerNm = txtBuf.toString();
        }
        csvlist.add(makerNm);

        // 対応発行（日時、会社名、部署名、担当者）
        csvlist.add(convTimeStamp(basicBO.getTaiouHakkouMdt()));
        csvlist.add(convNoDataFormat(basicBO.getTaiouHakkouKnm(), 0));
        csvlist.add(convNoDataFormat(basicBO.getTaiouHakkouBnm(), 0));
        csvlist.add(convNoDataFormat(basicBO.getTaiouHakkouNm(), 0));
        // 対応完了（日時、会社名、部署名、担当者）
        csvlist.add(convTimeStamp(basicBO.getTaiouKanMdt()));
        csvlist.add(convNoDataFormat(basicBO.getTaiouEndKnm(), 0));
        csvlist.add(convNoDataFormat(basicBO.getTaiouEndBnm(), 0));
        csvlist.add(convNoDataFormat(basicBO.getTaiouEndNm(), 0));

        return csvlist;
    }

    /**
     * <p>[概 要] ＣＳＶのリスト部のデータ（対応基本履歴）を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param csvlist  ＣＳＶ作成リスト
     * @param historyBO 対応基本履歴
     * @return ＣＳＶのヘッダー部
     */
    private static ArrayList getCsvListHistoryData(ArrayList csvlist, SupportHistoryOutputBO historyBO) {
        // 対応日時
        csvlist.add(convTimeStamp(historyBO.getTaiouMdt()));
        // 警報日時識別
        String keiDtSbtflg = "";
        int intKeiSbt = historyBO.getKeihodtSbt();
        if (intKeiSbt == KeihoDtSbtFlgConstants.CHG_INFO) {
            keiDtSbtflg = "";
        } else if (intKeiSbt == NullValueConstants.INT_NULL
                || intKeiSbt == KeihoDtSbtFlgConstants.INIT_INFO) {
            keiDtSbtflg = "日時不明";
        }
        csvlist.add(keiDtSbtflg);
        // 対応区分
        csvlist.add(convNoDataFormat(historyBO.getTaiouKbnNm(), 0));

        // エリア、県域、サービスセンタ
        csvlist.add(convNoDataFormat(historyBO.getSitenNm(), 5));
        csvlist.add(convNoDataFormat(historyBO.getEigyoNm(), 5));
        csvlist.add(convNoDataFormat(historyBO.getScNm(), 10));

        // ビル名、ビル、資産管理会社、フロア
        String billnm = "";
        if (historyBO.getBillId() == null) {
            billnm = (historyBO.getBillTaNm() == null) ? "" : historyBO.getBillTaNm();
        } else if (historyBO.getBillTaNm() != null) {
            billnm = historyBO.getBillTaNm();
        }
        csvlist.add(convNoDataFormat(billnm, 0));

        // ビルランク名称
        // ビルランクコード
        // ０：最重要
        // １：重要
        // ２：標準
        int blRrankCode = historyBO.getBlrankCd();
        String blRankName = "";
        if (blRrankCode == 0) {
            blRankName = "最重要";
        } else if (blRrankCode == 1) {
            blRankName = "重要";
        }
        csvlist.add(blRankName);

        // ビル読み仮名
        csvlist.add(convNoDataFormat(historyBO.getBillKnm(), 30));
        // ビル資産管理会社
        csvlist.add(convNoDataFormat(historyBO.getSisnkaiBkNm(), 20));
        // フロア
        csvlist.add(convNoDataFormat(historyBO.getFloorTaNm(), 0));

        // 設備、号器、ユニット台数、資産管理会社、資産管理事業所
        String taiouSotNm = historyBO.getTaiouSotNm();
        String sotNm2 = historyBO.getSotNm2();
        if (sotNm2 == null || sotNm2.length() == 0) {
            sotNm2 = "";
        }
        // 設備（共有）
        csvlist.add(convNoDataFormat(taiouSotNm, 0));
        // 設備（個別）
        csvlist.add(sotNm2);

        // 号器
        String strGoki = "";
        if (historyBO.getGoki() != NullValueConstants.INT_NULL) {
            strGoki = String.valueOf(historyBO.getGoki());
        }
        csvlist.add(strGoki);
        // ユニット台数
        String strUnitSu = "";
        if (historyBO.getUnitSu() != NullValueConstants.INT_NULL) {
            strUnitSu = String.valueOf(historyBO.getUnitSu());
        }
        csvlist.add(strUnitSu);

        // 資産管理会社、資産管理事業所
        csvlist.add(convNoDataFormat(historyBO.getSisnkaiTaNm(), 0));
        csvlist.add(convNoDataFormat(historyBO.getSisnjgshNm(), 0));

        // 設備群
        csvlist.add(convNoDataFormat(historyBO.getSotignNm(), 12));

        // 警報種別
        csvlist.add(convNoDataFormat(historyBO.getKeihousbtNm(), 0));

        // 他ビル共有
        if (historyBO.getKyoyuFlg() == KyoyuFlgConstants.EXIST) {
            csvlist.add("共有");
        } else {
            csvlist.add("");
        }

        // 警報内容
        csvlist.add(convNoDataFormat(historyBO.getKeihouTaNm(), 0));

        // 警報識別
        String kskbtNm = "";
        if (historyBO.getKeihoSibtCd() == KeihoSibtCdConstants.CHANGE_GROUND) {
            kskbtNm = "地気";
        } else if (historyBO.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD) {
            kskbtNm = "計測しきい値";
        } else if (historyBO.getKeihoSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD) {
            kskbtNm = "時間しきい値";
        } else if (historyBO.getKeihoSibtCd() == KeihoSibtCdConstants.MACRO) {
            kskbtNm = "マクロ";
        } else if (historyBO.getKeihoSibtCd() == KeihoSibtCdConstants.COMM_TROUBLE) {
            kskbtNm = "通信異常";
        }
        csvlist.add(kskbtNm);

        // 対応分類
        csvlist.add(convNoDataFormat(historyBO.getTaioubunruiNm(), 0));

        // 発生／復旧
        String heHuflg = "";
        int intflg = historyBO.getHeHuFlg();
        if (intflg == HeHuFlgConstants.RESTORATION) {
            heHuflg = "復旧";
        } else if (intflg == HeHuFlgConstants.GENERATING) {
            heHuflg = "発生";
        }
        csvlist.add(heHuflg);

        // 計測情報
        String keisokuId = "";
        if (historyBO.getKeisokuGid() != NullValueConstants.LONG_NULL) {
            keisokuId = "有り";
        }
        csvlist.add(keisokuId);

        // 診断情報
        String shindanG = "";
        if (historyBO.getShindanG() != null && historyBO.getShindanG().length() > 0) {
            shindanG = "有り";
        }
        csvlist.add(shindanG);


        // ＲＥ試験
        String resiken = "";
        int resikenFlg = historyBO.getResikenFlg();
        if (resikenFlg == ReSikenFlgConstants.FLAG_ON) {
            resiken = "試験中";
        }
        csvlist.add(resiken);

        // 設備状態
        String stsiken = "";
        int sikenFlg = historyBO.getSikenFlg();
        if (sikenFlg == SikenFlgConstants.FLAG_ON) {
            stsiken = "試験中";
        }
        csvlist.add(stsiken);

        // 遠隔試験
        String ensikenFlg = "";
        if (historyBO.getEnsikenFlg() == EnsikenFlgConstants.FLG_TEST) {
            ensikenFlg = "試験中";
        }
        csvlist.add(ensikenFlg);

        // 設備新設
        String snsikenFlg = "";
        if (historyBO.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
            snsikenFlg = "試験中";
        }
        csvlist.add(snsikenFlg);

        // 警報マスク
        int keihouflg = historyBO.getKeihoMskFlg();
        String strKeihouflg = "";
        if (keihouflg == KeihoMskFlgConstants.OUT) {
            strKeihouflg = "対象外";
        } else if (keihouflg == KeihoMskFlgConstants.TARGET) {
            strKeihouflg = "対象";
        } else if (keihouflg == KeihoMskFlgConstants.SUSPEND) {
            strKeihouflg = "中断";
        }
        csvlist.add(strKeihouflg);

        // 警報マスク中
        int keihoucflg = historyBO.getKeihoMskcFlg();
        String strKeihouCflg = "";
        if (keihoucflg == KeihoMskcFlgConstants.MASK) {
            strKeihouCflg = "マスク中";
        }
        csvlist.add(strKeihouCflg);

        // 停電マスク
        int teidenflg = historyBO.getTidenmskFlg();
        String strTeidenflg = "";
        if (teidenflg == TidenMskFlgConstants.FLG_NOT_TARGET) {
            strTeidenflg = "対象外";
        } else if (teidenflg == TidenMskFlgConstants.FLG_TARGET) {
            strTeidenflg = "対象";
        } else if (teidenflg == TidenMskFlgConstants.FLG_RELEASE) {
            strTeidenflg = "解除";
        }
        csvlist.add(strTeidenflg);

        // 停電マスク中
        int teidencflg = historyBO.getTidenmskcFlg();
        String strTeidencflg = "";
        if (teidencflg == TidenMskcFlgConstants.FLG_MASK
                || teidencflg == TidenMskcFlgConstants.BEFORE_JUDGE) {
            strTeidencflg =  "マスク中";
        }
        csvlist.add(strTeidencflg);

        // 放電中マスク
        int houdencflg = historyBO.getHoudenFlg();
        String strHoudencflg = "";
        if (houdencflg == HoudenFlgConstants.MASK) {
            strHoudencflg = "マスク中";
        }
        csvlist.add(strHoudencflg);

        // 通信異常マスク
        int tushincflg = historyBO.getTushincFlg();
        String strTushincflg = "";
        if (tushincflg == TushinCFlgConstants.MASK) {
            strTushincflg = "マスク中";
        }
        csvlist.add(strTushincflg);


        // B系マスク
        int bkeicflg = historyBO.getBkeiFlg();
        String strBkeicflg = "";
        if (bkeicflg == BkeiFlgConstants.FLG_MASK) {
            strBkeicflg = "マスク中";
        }
        csvlist.add(strBkeicflg);

        // 対応先（会社名、部署名、担当者）
        csvlist.add(convNoDataFormat(historyBO.getAudiCompNm(), 0));
        csvlist.add(convNoDataFormat(historyBO.getAudiBumnNm(), 0));
        csvlist.add(convNoDataFormat(historyBO.getAudiTaioTaNm(), 0));

        // 連絡番号
        csvlist.add(convNoDataFormat(historyBO.getAudiTel(), 0));

        // 連絡方向
        String renrakuDom = "";
        int renrakuDomFlg = historyBO.getRenrakuDom();
        if (renrakuDomFlg == RenrakuDomConstants.LEFT) {
            renrakuDom = "←";
        } else if (renrakuDomFlg == RenrakuDomConstants.RIGHT) {
            renrakuDom = "→";
        }
        csvlist.add(renrakuDom);

        // 対応元（会社名、部署名、担当者）
        csvlist.add(convNoDataFormat(historyBO.getJisya(), 0));
        csvlist.add(convNoDataFormat(historyBO.getJibmn(), 0));
        csvlist.add(convNoDataFormat(historyBO.getTaiouNm(), 0));

        // 対応内容
        csvlist.add(convNoDataFormat(historyBO.getTaiouNaiyo(), 0));

        // 連絡手段
        csvlist.add(convNoDataFormat(historyBO.getRenrakusNm(), 3));

        // 連絡結果
        String renrakuKekaNm = convNoDataFormat(historyBO.getRenrakuKekaNm(), 1);
        int kekaCd = historyBO.getRenrakuKeka();
        if (kekaCd == RenrakuKekaConstants.ERROR) {
            if (historyBO.getNgYouin() != null && historyBO.getNgYouin().length() > 0) {
                renrakuKekaNm = renrakuKekaNm + "（" + historyBO.getNgYouin() + "）";
            }
        }
        csvlist.add(renrakuKekaNm);

        // メール受領確認日時
        String dt2 = convTimeStamp(historyBO.getAudiJryoDt());
        csvlist.add(dt2);

        // 関連ファイル
        String relatedFileCnt = historyBO.getRelatedFileCnt() > 0 ? "有り" : "";
        csvlist.add(relatedFileCnt);

        return csvlist;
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
        // v2_2-15 修正開始
        //if (ret.length() > 16) {
        //    ret = ret.substring(0, 16);
        if (ret.length() > 19) {
            ret = ret.substring(0, 19);
        // v2_2-15 修正終了
        } else {
            ret = "";
        }
        return ret;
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

    /**
     * <p>[概 要] 名称項目が"-"、"？"または"－"の場合、カラを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param text 変換前の文字列
     * @param len 文字列桁数（全角）
     * @return String 変換後の文字列
     */
    private static String convNoDataFormat(String text, int len) {
        String tmp = "";
        String strWk = "";
        if (text == null) {
            return tmp;
        }
        if (len > 0) {
            for (int i = 0; i < len; i++) {
                strWk = strWk + STR_NO_DATA;
            }
            if (strWk.equals(text)) {
                return tmp;
            }
        }
        if (text.equals(HALF_STR_NULL) || text.equals(ALL_STR_NULL)) {
            return tmp;
        }
        return text;
    }
}

/*
 * $Log: SupportInfoListFileOutput.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
