package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.autosupportpublish;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.rmi.RemoteException;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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
import org.xml.sax.SAXException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
//CWK2-0053PT3 削除
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0053PT3 削除
//import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.mail.JavaMailHelper;
import jp.co.ntt_f.ops.base.util.mail.JavaMailHelperException;
//CWK2-0030PT2 削除開始
//import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComEquipDataBO;
//import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComEquipDataDAO;
//CWK2-0030PT2 削除終了
import jp.co.ntt_f.ops.common.bizcomponent.reportinfo.SComPublishHistoryAndDispEntryBC;
import jp.co.ntt_f.ops.common.bizcomponent.reportinfo.SComPublishHistoryAndDispEntryBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComRelatedFileBC;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportHistoryEntryBC;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.JohosbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KyoyuFlgConstants;
//CWK2-0053PT3 削除
//import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuDomConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuKekaConstants;
import jp.co.ntt_f.ops.common.constants.RenrakusCdConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.SophiaRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouKbnConstants;
//CWK2-0030PT2 追加
import jp.co.ntt_f.ops.common.constants.TaiouSotiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.TokuteiOnFlgConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.support.common.SComRelatedFileBO;
import jp.co.ntt_f.ops.message.cs.support.common.SComRelatedFileInfoBO;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
import jp.co.ntt_f.ops.message.eis.node.group.MeasValAlarmInfoBO;
//CW22-0291SI,CW22-0292SI 追加行
import jp.co.ntt_f.ops.message.eis.node.items.Keisoku;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.EditInfoAlarmBO;
//CWK2-0030PT2 追加開始
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.SupportEntryInfoBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.SupportEntryInfoSetupBC;
//CWK2-0030PT2 追加終了
import jp.co.ntt_f.ops.sophia.monitoring.rmi.support.IContactListGetRMI;
import jp.co.ntt_f.ops.sophia.monitoring.rmi.support.SophiaContactInfoReqBO;
import jp.co.ntt_f.ops.sophia.monitoring.rmi.support.SophiaContactInfoResBO;

import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応自動配信登録機能ビジネスコンポーネントです。</p>
 * <p>[詳 細] 対応側警報分析機能で自動発行対象と判定された警報に対しての対応情報の配信を行う</p>
 * <p>[備 考] データベース障害の判定を当該クラスで個別で行います。<br>
 *            AbstractBusinessTransactionComponent#isCauseDbProblem(Exception e)<br>
 *            に修正がある場合は、当クラス実装の変更も必要です。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7, WebLogic 10.3.5</p>
 * <p>[履 歴] 2005/11/30 CWK2-0234PT 対応。
 *            2006/02/20 CWK2-0089SI3 リソース改善対応。
 *            2006/03/29 CWK2-0236PT 対応。
 *            2006/04/19 CWK2-0257PT 対応。
 *            2006/05/09 CWK2-0018SP 対応。
 *            2006/06/05 CWK2-0030PT2 対応。
 *            2006/06/09 CWK2-0086PT2 対応。
 *            2006/06/28 CWK2-0161SP 対応。
 *            2006/07/06 CWK2-0231PT2 対応。
 *            2006/07/27 CWK2-0053PT3 対応。
 *            2007/01/27 v2_2-25 対応。</p>
 * <p>[履 歴] 2007/02/19 CW22-7021SI 修正。
 *            2007/04/02 CW22-0258SI 修正。
 *            2007/04/04 CW22-0291SI 修正。
 *            2007/04/04 CW22-0292SI 修正。
 *            2007/05/28 故障管理ID:0000313 対応。
 *            2013/06/14 故障管理ID:0001579 対応。</p>
 * <p>Copyright(c) 2005,2013 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 葛西 孝史 初版
 * @author 2006/02/20 内海 淳 CWK2-0089SI3 リソース改善対応
 * @author 2006/03/29 辻本 雅章 CWK2-0236 PT 文字コード変換の対応
 * @author 2006/04/19 内海 淳 CWK2-0257PT 対応
 * @author 2006/05/09 内海 淳 CWK2-0018SP 対応
 * @author 2006/06/05 内海 淳 CWK2-0030PT2 対応
 * @author 2006/06/09 藤本 勇人 CWK2-0086PT2 対応
 * @author 2006/06/28 藤本 勇人 CWK2-0161SP 対応
 * @author 2006/07/06 藤本 勇人 CWK2-0231SI4 対応
 * @author 2006/07/27 内海 淳 CWK2-0053PT3 対応
 * @author 2007/01/17 寺下 真理子 v2_2-25 対応
 * @author 2007/02/19 寺下 真理子 CW22-7021SI 修正
 * @author 2007/04/02 寺下 真理子 CW22-0258SI 修正
 * @author 2007/04/06 寺下 真理子 CW22-0291SI,CW22-0292SI 修正
 * @author 2007/05/28 方 頴慧 故障管理ID:0000313 対応
 * @author 2013/06/14 林 範そく 故障管理ID:0001579 対応
 */
public class AutoSupportPublishBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoSupportPublishBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "自動配信処理登録機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AutoSupportPublishBC.class);

    /**
     * クラスの名です。
     */
    private static final String CLASSNAME = "AutoSupportPublishBC";

    /**
     * 異常終了ログのメッセージ ID です。
     */
    private static final String SYSTEM_ERROR = "LZ00104";

    /**
     * 電文異常ログのメッセージ ID です。
     */
    private static final String BO_ERROR = "LZ00105";

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END = "LZ00107";

    //CWK2-0089 SI3 リソース改善 追加開始
    /**
     * ファイルクローズ異常のメッセージIDです。
     */
    private static final String CLOSE_ERROR = "LZ00110";
    //CWK2-0089 SI3 リソース改善 追加終了

    /**
     * FAXであることを示します。
     */
    public static final int FAX = 1;

    /**
     * MAIL1であることを示します。
     */
    public static final int MAIL1 = 2;

    /**
     * MAIL2であることを示します。
     */
    public static final int MAIL2 = 3;

    /**
     * MAIL3であることを示します。
     */
    public static final int MAIL3 = 4;

    /**
     * xml エンコードです。
     */
    private static final String ENCODE_XML = "SJIS";

    /**
     * 受領確認用URLの固定値です。
     */
    private static final String URL_PARAM = "?application=alm_mail&service=startup";

    /**
     * 受領確認用URLのパラメータ(連絡・情報配信識別ＣＤ)です。
     */
    private static final String PARAM_REN_HAISN_S_ID = "&A_REN_HAISN_S_ID=";

    /**
     * 受領確認用URLのパラメータ(OPC識別ＣＤ)です。
     */
    private static final String PARAM_OPCSBT_CD = "&OPCSBT_CD=";

    //v2_2-25 削除開始
    ///**
    // * 通常メール時の文言です。
    // */
    //private static final String IN_MAIL_BODY = "詳細については、添付ファイルを参照してください。";
    //v2_2-25 削除終了

    /**
     * HINT句です。
     */
    public static final String HINT = DBUtil.createSelHintComment("AutoSupportPublishBC");

    /**
     * iモードメールのドメイン名です。
     */
    public static final String IMODE_DOMAIN = "@docomo.ne.jp";

    /**
     * コントロールファイルの拡張子です。
     */
    private static final String FILE_EXTENSION = ".html";

    /**
     * コントロールファイルの拡張子です。
     */
    private static final String CONTROLFILE_EXTENSION = ".fsc";

    /**
     * 改行コードです。
     */
    private String nr = System.getProperty("line.separator");

    /**
     * HTML上の半角スペースです。
     */
    private static final String SPACE = "&nbsp;";

    /**
     * HTML上の半角スペース(temp)です。
     */
    private static final String TEMP_SPACE = "&amp;nbsp;";

    //v2_2-25 追加開始
    /**
     * TEXT用の半角スペースです。
     */
    private static final String SPACE_TEXT = " ";
    //v2_2-25 追加終了

    /**
     * ファイル区切り文字を格納しています。
     */
    private static final String FILE_SEPARATOR = "\\";

    /**
     * imode 要素文字列です。
     */
    private static final String ELEMENT_IMODE = "imode";

    /**
     * imode_mail 要素文字列です。
     */
    private static final String ELEMENT_IMODE_MAIL = "imode_mail";

    /**
     * anchor_url 要素文字列です。
     */
    private static final String ELEMENT_ANCHOR_URL = "anchor_url";

    /**
     * data_keniki 要素文字列です。
     */
    private static final String ELEMENT_DATA_KENIKI = "data_keniki";

    /**
     * data_svcenter 要素文字列です。
     */
    private static final String ELEMENT_DATA_SVCENTER = "data_svcenter";

    /**
     * data_billrank 要素文字列です。
     */
    private static final String ELEMENT_DATA_BILL_RANK = "data_billrank";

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
     * data_mkei 要素文字列です。
     */
    private static final String ELEMENT_DATA_MKEI = "data_mkei";

    /**
     * data_sagyo 要素文字列です。
     */
    private static final String ELEMENT_DATA_SAGYO = "data_sagyo";

    /**
     * data_floor 要素文字列です。
     */
    private static final String ELEMENT_DATA_FLOOR = "data_floor";

    /**
     * data_rest 要素文字列です。
     */
    private static final String ELEMENT_DATA_REST = "data_rest";

    /**
     * data_soti1 要素文字列です。
     */
    private static final String ELEMENT_DATA_SOTI1 = "data_soti1";

    /**
     * data_soti2 要素文字列です。
     */
    private static final String ELEMENT_DATA_SOTI2 = "data_soti2";

    /**
     * data_goki 要素文字列です。
     */
    private static final String ELEMENT_DATA_GOKI = "data_goki";

    /**
     * data_unit 要素文字列です。
     */
    private static final String ELEMENT_DATA_UNIT = "data_unit";

    /**
     * data_setubisisan 要素文字列です。
     */
    private static final String ELEMENT_DATA_SETUBISISAN = "data_setubisisan";

    /**
     * data_sisankanri 要素文字列です。
     */
    private static final String ELEMENT_DATA_SISANKANRI = "data_sisankanri";

    /**
     * data_setubist1 要素文字列です。
     */
    private static final String ELEMENT_DATA_SETUBIST1 = "data_setubist1";

    /**
     * data_setubist2 要素文字列です。
     */
    private static final String ELEMENT_DATA_SETUBIST2 = "data_setubist2";

    /**
     * data_setubist3 要素文字列です。
     */
    private static final String ELEMENT_DATA_SETUBIST3 = "data_setubist3";

    /**
     * data_setubist4 要素文字列です。
     */
    private static final String ELEMENT_DATA_SETUBIST4 = "data_setubist4";

    /**
     * data_keihost 要素文字列です。
     */
    private static final String ELEMENT_DATA_KEIHOST = "data_keihost";

    /**
     * data_kyouyu 要素文字列です。
     */
    private static final String ELEMENT_DATA_KYOUYU = "data_kyouyu";

    /**
     * data_hafuflg 要素文字列です。
     */
    private static final String ELEMENT_DATA_HAFUFLG = "data_hafuflg";

    /**
     * data_keiho 要素文字列です。
     */
    private static final String ELEMENT_DATA_KEIHO = "data_keiho";

    /**
     * data_hadt 要素文字列です。
     */
    private static final String ELEMENT_DATA_HADT = "data_hadt";

    /**
     * data_fudt 要素文字列です。
     */
    private static final String ELEMENT_DATA_FUDT = "data_fudt";

    /**
     * data_keisoku 要素文字列です。
     */
    private static final String ELEMENT_DATA_KEISOKU = "data_keisoku";

    /**
     * naiyo 要素文字列です。
     */
    private static final String ELEMENT_DATA_NAIYO = "naiyo";

    /**
     * fugo 要素文字列です。
     */
    private static final String ELEMENT_DATA_FUGO = "fugo";

    /**
     * value 要素文字列です。
     */
    private static final String ELEMENT_DATA_VALUE = "value";

    /**
     * tani 要素文字列です。
     */
    private static final String ELEMENT_DATA_TANI = "tani";

    //v2_2-25 追加開始
    /**
     * sitecCd 要素文字列です。
     */
    private static final String ELEMENT_SHITEN_CD = "sitenCd";

    /**
     * eigyoCd 要素文字列です。
     */
    private static final String ELEMENT_EIGYO_CD = "eigyoCd";

    /**
     * scCd 要素文字列です。
     */
    private static final String ELEMENT_SC_CD = "scCd";
    //v2_2-25 追加終了

    /**
     * 処理後のWindowsファイルの扱いです。 ※コントロールファイルは常に削除（0：何もせずそのまま）
     */
    private static final String DONEDOC_NOTHING = "2";

    /**
     * カバーシートの種類です。(1：日本語（3：FAXSPOOLの登録カバーシート）)
     */
    private static final String CVR_TYPE_JAPAN = "1";

    /**
     * 日本語または英語のカバーシートのみを送付する場合のモードです。（0：ノーマル）
     */
    private static final String CVR_MODE_NOMAL = "0";

    //CWK2-0257PT 削除開始
    ///**
    // * 添付ファイル名です。
    // */
    //private ArrayList tempFileName = new ArrayList();
    //CWK2-0257PT 削除終了

    /**
     * 汎用コードIDです。
     */
    private static final String MULTCODE_ID_MAIL = "003016";

    /**
     * 東西ＯＰＣ識別ＣＤ(東日本ＯＰＣ)です。
     */
    private static final int OPSSBT_CD_EAST = 1;

    /**
     * 東西ＯＰＣ識別ＣＤ(西日本ＯＰＣ)です。
     */
    private static final int OPSSBT_CD_WEST = 2;

    /**
     * コード値(東日本ＯＰＣ)です。
     */
    private static final String CODE_PROP_EAST = "0";

    /**
     * コード値(西日本ＯＰＣ)です。
     */
    private static final String CODE_PROP_WEST = "1";

    /**
     * フラグＯＮです。
     */
    private static final String FLG_ON = "1";

    /**
     * フラグＯＦＦです。
     */
    private static final String FLG_OFF = "";

    /**
     * 呼び出し元です。
     */
    private static final int CALL_ORIGIN_SYSTEM = 1;

    //CWK2-0018SP 削除開始
    ///**
    // * null値 短整数型
    // */
    //private static final int NULLVALUE_SHORT = -32768;
    //CWK2-0018SP 削除終了

    /**
     * 連絡・情報配信ＩＤのキーです。
     */
    private static final String RENRAKU_HAISIN_ID_KEY = "RENRAKU_HAISIN_ID";

    /**
     * 関連ファイルのファイル名のキーです。
     */
    private static final String KANREN_FILE_NM_KEY = "KANREN_FILE_NM";

    /**
     * 関連ファイルのファイルのキーです。
     */
    private static final String KANREN_FILE_KEY = "KANREN_FILE";

    //CWK2-0086PT2 追加開始
    /**
     * 連絡手段のキーです。
     */
    private static final String RENRAKUS_CD_KEY = "RENRAKUS_CD";

    /**
     * 連絡手段:メール
     */
    private static final String RENRAKUS_CD_MAIL = "1";

    /**
     * 連絡手段:FAX
     */
    private static final String RENRAKUS_CD_FAX = "2";
    //CWK2-0086PT2 追加終了

    /**
     * システム自動用ユーザＩＤです。
     */
    private static final String USER_ID_SYSAUTO = "システム自動";

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD =
        DBUtil.createUpdHintComment("AutoSupportPublishBC");

    /**
     * メール計測タイプ．その他です。
     */
    private static final int MAIL_TYPE_OTHAR = 0;

    /**
     * メール計測タイプ．時間閾値です。
     */
    private static final int MAIL_TYPE_SHIKII_TIME = 1;

    /**
     * メール計測タイプ．計測閾値（計測）です。
     */
    private static final int MAIL_TYPE_SHIKII_KEISOKU = 2;

    /**
     * メール計測タイプ．停電です。
     */
    private static final int MAIL_TYPE_TEIDEN = 3;

    /**
     * メール計測タイプ．通信異常です。
     */
    private static final int MAIL_TYPE_TSUUSHIN = 4;

    /**
     * メール計測タイプ．故障です。
     */
    private static final int MAIL_TYPE_KOSHO = 5;

    //CWK2-0018SP 追加開始
    // トランザクション進捗管理ステータス
    /**
     * トランザクションポイント（配信先）です。
     * 配信先のトランザクション進捗を管理します。
     */
    private int tranPointPublish = 0;

    /**
     * トランザクションポイント（配信処理）です。
     * 配信処理のトランザクション進捗を管理します。
     */
    private int tranPointPublishFunc = 0;

    /**
     * 配信結果
     */
    private int publishResult = NullValueConstants.INT_NULL;

    /**
     * 機能進捗(初期)
     */
    private static final int TRAN_STAT_INIT = 0;

    /**
     * 機能進捗(配信前/配信結果更新完了)
     */
    private static final int TRAN_STAT_PUBLISH_INIT = 1;

    /**
     * 機能進捗(履歴更新)
     */
    private static final int TRAN_STAT_PUBLISH_PRE = 2;

    /**
     * 機能進捗(配信完了)
     */
    private static final int TRAN_STAT_PUBLISH_FIN = 3;

    /**
     * DB 障害オラクルエラーコードです。
     */
    private static final int[] DB_PROBLEM_ORACLE_ERROR_CODES = {28, 17002, 17008, 17410, 2068, 3113};

    /**
     * DB 障害オラクルエラーメッセージです。
     */
    private static final String[] DB_PROBLEM_ORACLE_ERROR_MESSAGES = {"OALL8 is in an inconsistent state"};

    //CWK2-0018SP 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoSupportPublishBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public AutoSupportPublishBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] RMIの機能を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // リモートオブジェクトの取得
        IContactListGetRMI obj = null;
        // リモートオブジェクトのメソッドの実行結果
        SophiaContactInfoResBO result = null;
        ArrayList lstRes = null;
        //CWK2-0018SP 削除開始
        //HashMap mapRes = null;
        //CWK2-0018SP 削除終了
        String strAutoKbn = null;
        String strMail = null;

        // 開始ログを出力する
        writeStartLog(context, FUNCTION_NAME, START);

        if (context.get(ICsMessage.REQUEST_MESSAGE_KEY) instanceof EditInfoAlarmBO) {

            //CWK2-0018SP 削除開始
            //if (MHH.isDebug()) {
            //    MHH.debug("▲▲▲ＲＭＩ呼び出し処理");
            //}
            //CWK2-0018SP 削除終了
            //CWK2-0030PT2 追加開始
            // 名称情報取得処理
            getSupportEntryInfo(context);
            //CWK2-0030PT2 追加終了

            // 対応警報分析処理から起動される.
            // 配信警報情報パラメータを取得。
            EditInfoAlarmBO editBo = (EditInfoAlarmBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            //CWK2-0018SP 追加開始
            // トランザクション進捗管理ステータス
            tranPointPublish = editBo.getTranPointPublish();
            tranPointPublishFunc = editBo.getTranPointPublishFunc();
            publishResult = editBo.getPublishResult();
            ArrayList publishDataList = editBo.getPublishDataList();
            ArrayList publishKbnList  = editBo.getPublishKbnList();

            try {
            //CWK2-0018SP 追加終了

                //CWK2-0018SP 追加開始
                if (tranPointPublishFunc == TRAN_STAT_INIT) {

                    try {
                        if (MHH.isDebug()) {
                            MHH.debug("▲▲▲ＲＭＩ呼び出し処理");
                            }
                //CWK2-0018SP 追加終了

                        // SOPHIAへのリクエストメッセージ
                        SophiaContactInfoReqBO sreq = new SophiaContactInfoReqBO();

                        // CS間リクエストをSOPHIAへのリクエストへ設定する。
                        sreq.setSotiId(editBo.getSotiId());
                        sreq.setBillId(editBo.getBillId());
                        sreq.setEigyoCd(editBo.getEigyoCd());
                        sreq.setKeihousbtCd(editBo.getKeihousbtCd());
                        sreq.setOpcSbtCd(editBo.getOpcSbtCd());
                        sreq.setUserId(editBo.getUserId());

                        // SOPHIAからのレスポンス
                        SophiaContactInfoResBO sres = new SophiaContactInfoResBO();

                        try {
                            if (MHH.isDebug()) {
                                MHH.debug("▲▲▲連絡先検索開始");
                            }
                            // リモートインターフェースを取得
                            obj = (IContactListGetRMI)getRemoteObject(IContactListGetRMI.BIND_NAME);

                            if (MHH.isDebug()) {
                                MHH.debug("▲▲▲連絡先検索終了");
                            }

                            // リモートからデータを取得
                            result = obj.getData(sreq, sres);

                        } catch (RemoteException e2) {
                            if (MHH.isDebug()) {
                                MHH.debug("▲▲▲RemoteException");
                            }
                            // CWK2-0161SP 修正開始
                            //throw new BusinessComponentException(e2.getMessage(), e2);
                            writeFatalLog(context, FUNCTION_NAME, SYSTEM_ERROR, e2);
                            return;
                            // CWK2-0161SP 修正終了
                        }
                        if (MHH.isDebug()) {
                            MHH.debug("▲▲▲データ取得処理開始");
                        }
                        sres = (SophiaContactInfoResBO)result;
                        if (MHH.isDebug()) {
                            MHH.debug("▲▲▲データ取得処理終了");
                        }

                        if ((sres == null) || (sres.getResult() == null)) {
                            if (MHH.isDebug()) {
                                MHH.debug("▲▲▲sres = null");
                            }
                            writeFatalLog(context, FUNCTION_NAME, SYSTEM_ERROR);
                            throw new EscapeBusinessComponentException();
                        }

                        lstRes = sres.getResult();
                        if (MHH.isDebug()) {
                            MHH.debug("▲▲▲件数 = " + sres.getResultCount());
                        }

                        //CWK2-0018SP 修正開始
                        //for (int i = 0; i < sres.getResultCount(); i++) {
                        //    mapRes = (HashMap)lstRes.get(i);
                        //    strAutoKbn = null;
                        //    if (MHH.isDebug()) {
                        //        MHH.debug("▲▲▲ " + i + " 件目処理開始");
                        //        MHH.debug("▲▲▲mapRes = " + mapRes.toString());
                        //    }
                        //    for (int j = 0; j < 4; j++) {
                        //        // 自動配信区分の取得を行う。(自動配信区分１～４)
                        //        strAutoKbn = null;
                        //        if (j == 0) {
                        //            strAutoKbn = (String)mapRes.get(SophiaContactInfoResBO.AUTO_KBN1_KEY);
                        //        } else if (j == 1) {
                        //            strAutoKbn = (String)mapRes.get(SophiaContactInfoResBO.AUTO_KBN2_KEY);
                        //        } else if (j == 2) {
                        //            strAutoKbn = (String)mapRes.get(SophiaContactInfoResBO.AUTO_KBN3_KEY);
                        //        } else if (j == 3) {
                        //            strAutoKbn = (String)mapRes.get(SophiaContactInfoResBO.AUTO_KBN4_KEY);
                        //        }
                        //

                        publishDataList = new ArrayList();
                        publishKbnList = new ArrayList();

                        HashMap mapResult = null;

                        for (int i = 0;  i < lstRes.size(); i++) {

                            mapResult = (HashMap)lstRes.get(i);

                            for (int j = 0; j < 4; j++) {

                                publishDataList.add(mapResult);

                                if (j == 0) {
                                    publishKbnList.add(mapResult.get(SophiaContactInfoResBO.AUTO_KBN1_KEY));
                                } else if (j == 1) {
                                    publishKbnList.add(mapResult.get(SophiaContactInfoResBO.AUTO_KBN2_KEY));
                                } else if (j == 2) {
                                    publishKbnList.add(mapResult.get(SophiaContactInfoResBO.AUTO_KBN3_KEY));
                                } else if (j == 3) {
                                    publishKbnList.add(mapResult.get(SophiaContactInfoResBO.AUTO_KBN4_KEY));
                                }

                            }
                        }

                    } catch (Exception e1) {
                        // CWK2-0161SP 修正開始
                        // writeWarningLog(context, getFunctionName(), SYSTEM_ERROR, e1);
                        writeFatalLog(context, getFunctionName(), SYSTEM_ERROR, e1);
                        // CWK2-0161SP 修正終了
                        return;
                    }
                    // 進捗・配信前
                    tranPointPublishFunc = TRAN_STAT_PUBLISH_INIT;
                }

                DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

                HashMap mapPublish = null;

                for (; tranPointPublish < publishDataList.size(); tranPointPublish++) {

                    mapPublish = (HashMap)publishDataList.get(tranPointPublish);

                    if (MHH.isDebug()) {
                        if (tranPointPublish % 4 == 0) {
                            MHH.debug("▲▲▲ " + (tranPointPublish / 4) + " 件目処理開始");
                            MHH.debug("▲▲▲mapPublish = " + mapPublish);
                        }
                    }

                    strAutoKbn = (String)publishKbnList.get(tranPointPublish);
                    //CWK2-0018SP 修正終了
                    //CWK2-0018SP 追加開始
                    try {
                    //CWK2-0018SP 追加終了
                        // 自動配信区分毎に配信処理を振り分ける。
                        if (strAutoKbn != null) {
                            if (strAutoKbn.equals((new Integer(FAX)).toString())) {
                                if (MHH.isDebug()) {
                                    MHH.debug("▲▲▲ＦＡＸ送信処理");
                                }
                                // ＦＡＸ送信処理
                                // CWK2-0231SI4 追加
                                mapPublish.put(SophiaContactInfoResBO.MAIL_KEY, null);
                                executeSendFax(context, editBo, mapPublish);
                            } else if (strAutoKbn.equals((new Integer(MAIL1)).toString())) {
                                // メール１の情報をメールに設定する
                                strMail = (String)mapPublish.get(SophiaContactInfoResBO.MAIL1_KEY);

                                if (MHH.isDebug()) {
                                    MHH.debug("▲▲▲メール１送信処理 (" + strMail + ")");
                                }

                                if (strMail != null && strMail.length() > 0) {
                                    // メール１送信処理
                                    mapPublish.put(SophiaContactInfoResBO.MAIL_KEY, strMail);
                                    executeSendMail(context, editBo, mapPublish);
                                }
                            } else if (strAutoKbn.equals((new Integer(MAIL2)).toString())) {
                                // メール２の情報をメールに設定する
                                strMail = (String)mapPublish.get(SophiaContactInfoResBO.MAIL2_KEY);

                                if (MHH.isDebug()) {
                                    MHH.debug("▲▲▲メール２送信処理 (" + strMail + ")");
                                }

                                if (strMail != null && strMail.length() > 0) {
                                    // メール２送信処理
                                    mapPublish.put(SophiaContactInfoResBO.MAIL_KEY, strMail);
                                    executeSendMail(context, editBo, mapPublish);
                                }
                            } else if (strAutoKbn.equals((new Integer(MAIL3)).toString())) {
                                // メール３の情報をメールに設定する
                                strMail = (String)mapPublish.get(SophiaContactInfoResBO.MAIL3_KEY);

                                if (MHH.isDebug()) {
                                    MHH.debug("▲▲▲メール３送信処理 (" + strMail + ")");
                                }

                                if (strMail != null && strMail.length() > 0) {
                                    // メール３送信処理
                                    mapPublish.put(SophiaContactInfoResBO.MAIL_KEY, strMail);
                                    executeSendMail(context, editBo, mapPublish);
                                }
                            }
                        }
                    //CWK2-0018SP 追加開始
                    } catch (SQLException e1) {
                        // CWK2-0161SP 修正開始
                        // writeWarningLog(context, getFunctionName(), SYSTEM_ERROR, e1);
                        writeFatalLog(context, getFunctionName(), SYSTEM_ERROR, e1);
                        // CWK2-0161SP 修正終了
                        if (conn != null) {
                            try {
                                conn.rollback();
                            } catch (SQLException rbEx) {
                                throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                            }
                        }
                        if (isCauseDbProblem(e1)) {
                            throw new BusinessComponentException(e1.getMessage(), e1);
                        }
                    } catch (EscapeBusinessComponentException e1) {
                        // CWK2-0161SP 削除開始
                        // writeWarningLog(context, getFunctionName(), SYSTEM_ERROR, e1);
                        // CWK2-0161SP 削除終了
                        if (conn != null) {
                            try {
                                conn.rollback();
                            } catch (SQLException rbEx) {
                                throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                            }
                        }
                        if (isCauseDbProblem(e1)) {
                            throw new BusinessComponentException(e1.getMessage(), e1);
                        }
                    } catch (BusinessComponentException e1) {
                        // CWK2-0161SP 修正開始
                        // writeWarningLog(context, getFunctionName(), SYSTEM_ERROR, e1);
                        writeFatalLog(context, getFunctionName(), SYSTEM_ERROR, e1);
                        // CWK2-0161SP 修正終了
                        if (conn != null) {
                            try {
                                conn.rollback();
                            } catch (SQLException rbEx) {
                                throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                            }
                        }
                        if (isCauseDbProblem(e1)) {
                            throw e1;
                        }
                    } catch (Exception e1) {
                        // CWK2-0161SP 修正開始
                        // writeWarningLog(context, getFunctionName(), SYSTEM_ERROR, e1);
                        writeFatalLog(context, getFunctionName(), SYSTEM_ERROR, e1);
                        // CWK2-0161SP 修正終了
                        if (conn != null) {
                            try {
                                conn.rollback();
                            } catch (SQLException rbEx) {
                                throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                            }
                        }
                        if (isCauseDbProblem(e1)) {
                            throw new BusinessComponentException(e1.getMessage(), e1);
                        }
                    }

                    // 進捗・配信結果更新完了
                    tranPointPublishFunc = TRAN_STAT_PUBLISH_INIT;
                    //CWK2-0018SP 追加終了
                    //CWK2-0018SP 削除開始
                    //    }
                    //CWK2-0018SP 削除終了
                }
                //CWK2-0018SP 追加開始
            } finally {
                // 進捗状態をBOに退避する
                editBo.setTranPointPublish(tranPointPublish);
                editBo.setTranPointPublishFunc(tranPointPublishFunc);
                editBo.setPublishResult(publishResult);
                editBo.setPublishDataList(publishDataList);
                editBo.setPublishKbnList(publishKbnList);
            }
            //CWK2-0018SP 追加終了

        } else {
            // 不正電文受信ログを出力する。
            writeFatalLog(context, FUNCTION_NAME, BO_ERROR);
        }

        // 終了ログを出力する。
        writeEndLog(context, FUNCTION_NAME, END);
    }

    /**
     * <p>[概 要] FAX送信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト情報
     * @param editBo 配信警報情報パラメータ
     * @param sres 連絡先情報
     * @throws SQLException 業務ロジック実行に失敗した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void executeSendFax(BusinessComponentContext context,
            EditInfoAlarmBO editBo,
            HashMap sres)
    //CWK2-0018SP 修正開始
    //        throws BusinessComponentException, EscapeBusinessComponentException {
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {
    //CWK2-0018SP 修正開始

        //CWK2-0086PT2 追加
        sres.put(RENRAKUS_CD_KEY, RENRAKUS_CD_FAX);
        //CWK2-0018SP 削除開始
        //int result = 0;
        //String strRenHsnID = null;
        //String strTaiouRID = null;
        //CWK2-0018SP 削除開始

        //CWK2-0018SP 修正開始
        //// 連絡・情報配信登録
        //strRenHsnID = executeContactEntry(context, editBo, sres, 2);
        //// 登録時に使用した、連絡・情報配信識別ＩＤを返却する。
        //sres.put(RENRAKU_HAISIN_ID_KEY, strRenHsnID);
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        if (tranPointPublishFunc == TRAN_STAT_PUBLISH_INIT) {

            // 連絡・情報配信登録
            //CWK2-0018SP 修正開始
            //strRenHsnID = executeContactEntry(context, editBo, sres, 2);
            editBo.setRenHaisnSId(executeContactEntry(context, editBo, sres, 2));
            //CWK2-0018SP 修正終了
            // 登録時に使用した、連絡・情報配信識別ＩＤを返却する。
            //CWK2-0018SP 修正開始
            //sres.put(RENRAKU_HAISIN_ID_KEY, strRenHsnID);
            sres.put(RENRAKU_HAISIN_ID_KEY, editBo.getRenHaisnSId());
            //CWK2-0018SP 修正終了

            // 連絡・情報配信登録処理のコミット
            conn.commit();

            // 進捗・配信前
            tranPointPublishFunc = TRAN_STAT_PUBLISH_PRE;

        }

        if (tranPointPublishFunc == TRAN_STAT_PUBLISH_PRE) {

            int result = 0;
        //CWK2-0018SP 修正終了

            try {
                //CWK2-0257PT 追加開始
                //CWK2-0018SP 削除開始
                //DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
                //conn.commit();
                //CWK2-0018SP 削除終了
                //CWK2-0257PT 追加終了
                //CWK2-0257PT 修正開始
                //if (MHH.isDebug()) {
                //    MHH.debug("▲▲▲コントロールファイル共有ディレクトリ格納");
                //}
                //// コントロールファイルを共有ディレクトリに格納します。
                //putSendfile(context, editBo, sres);
                //
                //if (MHH.isDebug()) {
                //    MHH.debug("▲▲▲送付ファイル共有ディレクトリ格納");
                //}
                //// 添付ファイルを共有ディレクトリに格納します。
                //putAttachedFile(context, editBo, sres);
                if (MHH.isDebug()) {
                    MHH.debug("▲▲▲送付ファイル名取得");
                }
                String strFileNm = getFileNm();
                if (MHH.isDebug()) {
                    MHH.debug("▲▲▲送付ファイル共有ディレクトリ格納");
                }
                // 添付ファイルを共有ディレクトリに格納します。
                putAttachedFile(context, editBo, sres, strFileNm);
                if (MHH.isDebug()) {
                    MHH.debug("▲▲▲コントロールファイル共有ディレクトリ格納");
                }
                // コントロールファイルを共有ディレクトリに格納します。
                putSendfile(context, editBo, sres, strFileNm);
                //CWK2-0257PT 修正終了
            } catch (Exception e) {
                //CWK2-0018SP 追加
                // CWK2-0161SP 修正開始
                // writeWarningLog(context, getFunctionName(), SYSTEM_ERROR, e);
                writeFatalLog(context, getFunctionName(), SYSTEM_ERROR, e);
                // CWK2-0161SP 修正終了
                if (MHH.isDebug()) {
                    MHH.debug("△△Exception : " + e.getMessage());
                    MHH.debug("△△△ e = " + e.toString());
                }
                result = 1;
            }

        //CWK2-0018SP 追加開始
            // 結果を退避
            publishResult = result;
            // 進捗・配信完了
            tranPointPublishFunc = TRAN_STAT_PUBLISH_FIN;

        }

        if (tranPointPublishFunc == TRAN_STAT_PUBLISH_FIN) {
        //CWK2-0018SP 追加終了

            // 対応履歴登録
            //CWK2-0018SP 修正開始
            //if (result == 0) {
            if (publishResult == 0) {
            //CWK2-0018SP 修正終了
                // ＦＡＸ送信処理が正常の場合のみ 対応履歴登録処理を行う。
                //CWK2-0018SP 修正
                String strTaiouRID = null;
                //if (editBo.getTaiouId() != null) {
                if (editBo.getTaiouId() != NullValueConstants.LONG_NULL) {
                    // 対応登録情報が存在するもののみ履歴追加を行う
                    //CWK2-0018SP 修正開始
                    //strTaiouRID = executeTaiourEntry(context, editBo, sres, 2, strRenHsnID);
                    strTaiouRID = executeTaiourEntry(context, editBo, sres, 2, editBo.getRenHaisnSId());
                    //CWK2-0018SP 修正終了
                }

                // 関連ファイル登録機能呼び出し。
                //CWK2-0018SP 修正開始
                //addTaiouKanrenFile(context, editBo, sres, strRenHsnID, strTaiouRID);
                addTaiouKanrenFile(context, editBo, sres, editBo.getRenHaisnSId(), strTaiouRID);
                //CWK2-0018SP 修正終了
            } else {
                // ＦＡＸ送信処理が異常終了した場合は、連絡配信履歴Enのステータス変更処理を行う。
                //CWK2-0018SP 修正開始
                //updateRenrakuHaishin(context, strRenHsnID);
                updateRenrakuHaishin(context, editBo.getRenHaisnSId());
                //CWK2-0018SP 修正終了

                // 関連ファイル登録機能呼び出し。
                //CWK2-0257PT 修正開始
                //addTaiouKanrenFile(context, editBo, sres, strRenHsnID, null);
                if (sres.get(KANREN_FILE_NM_KEY) != null) {
                    //CWK2-0018SP 修正開始
                    //addTaiouKanrenFile(context, editBo, sres, strRenHsnID, null);
                    addTaiouKanrenFile(context, editBo, sres, editBo.getRenHaisnSId(), null);
                    //CWK2-0018SP 修正終了
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("△△関連ファイル名が取得できない為、関連ファイルの登録処理を行わない。");
                    }
                }
                //CWK2-0257PT 修正終了
            }
        //CWK2-0018SP 追加開始
            // 対応履歴登録処理のコミット
            conn.commit();

        }
        //CWK2-0018SP 追加終了
    }

    /**
     * <p>[概 要] メール送信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト情報
     * @param editBo 配信警報情報パラメータ
     * @param sres 連絡先情報
     * @throws SQLException 業務ロジック実行に失敗した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void executeSendMail(BusinessComponentContext context,
            EditInfoAlarmBO editBo,
            HashMap sres)
    //CWK2-0018SP 修正開始
    //        throws BusinessComponentException, EscapeBusinessComponentException {
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {
    //CWK2-0018SP 修正開始

        //CWK2-0086PT2 追加
        sres.put(RENRAKUS_CD_KEY, RENRAKUS_CD_MAIL);
        //CWK2-0018SP 削除開始
        //int result = 0;
        //String strRenHsnID = null;
        //String strTaiouRID = null;
        //CWK2-0018SP 削除開始

        //CWK2-0018SP 修正開始
        // 連絡・情報配信登録
        //strRenHsnID = executeContactEntry(context, editBo, sres, 1);
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        if (tranPointPublishFunc == TRAN_STAT_PUBLISH_INIT) {

            // BC実行
            editBo.setRenHaisnSId(executeContactEntry(context, editBo, sres, 1));

            // 連絡・情報配信登録処理のコミット
            conn.commit();

            // 進捗・配信前
            tranPointPublishFunc = TRAN_STAT_PUBLISH_PRE;

        }

        if (tranPointPublishFunc == TRAN_STAT_PUBLISH_PRE) {

            int result = 0;
        //CWK2-0018SP 修正終了
            //CWK2-0257PT 追加開始
            try {
                //CWK2-0018SP 削除開始
                //DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
                //conn.commit();
                //CWK2-0018SP 削除終了
                //CWK2-0257PT 追加終了
                // 登録時に使用した、連絡・情報配信識別ＩＤを返却する。
                //CWK2-0018SP 修正開始
                //sres.put(RENRAKU_HAISIN_ID_KEY, strRenHsnID);
                sres.put(RENRAKU_HAISIN_ID_KEY, editBo.getRenHaisnSId());
                //CWK2-0018SP 修正終了
                if (sendMail(context, editBo, sres)) {
                    result = 0;
                } else {
                    result = 1;
                }
                //CWK2-0257PT 追加開始
            } catch (Exception e) {
                if (MHH.isDebug()) {
                    MHH.debug("△△Exception : " + e.getMessage());
                    MHH.debug("△△△ e = " + e.toString());
                }
                result = 1;
            }
            //CWK2-0257PT 追加終了
        //CWK2-0018SP 追加開始
            // 結果を退避
            publishResult = result;
            // 進捗・配信完了
            tranPointPublishFunc = TRAN_STAT_PUBLISH_FIN;

        }

        if (tranPointPublishFunc == TRAN_STAT_PUBLISH_FIN) {
        //CWK2-0018SP 追加終了

            // 対応履歴登録
            //CWK2-0018SP 修正開始
            //if (result == 0) {
            if (publishResult == 0) {
            //CWK2-0018SP 修正終了
                //CWK2-0018SP 修正
                String strTaiouRID = null;
                //if (editBo.getTaiouId() != null) {
                if (editBo.getTaiouId() != NullValueConstants.LONG_NULL) {
                    // 対応登録情報が存在するもののみ履歴追加を行う
                    // メール送信処理が正常の場合のみ 対応履歴登録処理を行う。
                    //CWK2-0018SP 修正開始
                    //strTaiouRID = executeTaiourEntry(context, editBo, sres, 1, strRenHsnID);
                    strTaiouRID = executeTaiourEntry(context, editBo, sres, 1, editBo.getRenHaisnSId());
                    //CWK2-0018SP 修正終了
                }

                // 関連ファイル登録機能呼び出し。
                //CWK2-0018SP 修正開始
                //addTaiouKanrenFile(context, editBo, sres, strRenHsnID, strTaiouRID);
                addTaiouKanrenFile(context, editBo, sres, editBo.getRenHaisnSId(), strTaiouRID);
                //CWK2-0018SP 修正終了
            } else {
                // メール送信処理が異常終了した場合は、連絡配信履歴Enのステータス変更処理を行う。
                //CWK2-0018SP 修正開始
                //updateRenrakuHaishin(context, strRenHsnID);
                updateRenrakuHaishin(context, editBo.getRenHaisnSId());
                //CWK2-0018SP 修正終了

                // 関連ファイル登録機能呼び出し。
                //CWK2-0257PT 修正開始
                //addTaiouKanrenFile(context, editBo, sres, strRenHsnID, null);
                if (sres.get(KANREN_FILE_NM_KEY) != null) {
                    //CWK2-0018SP 修正開始
                    //addTaiouKanrenFile(context, editBo, sres, strRenHsnID, null);
                    addTaiouKanrenFile(context, editBo, sres, editBo.getRenHaisnSId(), null);
                    //CWK2-0018SP 修正終了
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("△△関連ファイル名が取得できない為、関連ファイルの登録処理を行わない。");
                    }
                }
                //CWK2-0257PT 修正終了
            }
        //CWK2-0018SP 追加開始
            // 対応履歴登録処理のコミット
            conn.commit();
        }
        //CWK2-0018SP 追加終了
    }

    /**
     * <p>[概 要] 連絡・情報配信登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param editBo 配信警報情報パラメータ
     * @param sres 連絡先情報
     * @param context コンテキスト情報
     * @param send 送信情報 Mail:1 Fax:2
     * @return 連絡配信ID
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private String executeContactEntry(BusinessComponentContext context,
            EditInfoAlarmBO editBo,
            HashMap sres,
            int send)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("▲▲▲連絡情報配信登録開始");
        }
        SComPublishHistoryAndDispEntryBO scomEntryBo = new SComPublishHistoryAndDispEntryBO(editBo);

        // BOの設定
        //CWK2-0018SP 修正
        //if (editBo.getTaiouId() != null) {
        if (editBo.getTaiouId() != NullValueConstants.LONG_NULL) {
            scomEntryBo.setTaiouId(new Long(editBo.getTaiouId()));
        }
        scomEntryBo.setRenrakusakiID(sres.get(SophiaContactInfoResBO.RENRAKU_ID_KEY).toString());
        scomEntryBo.setRenrakuKekka(RenrakuKekaConstants.SUCCESS); // 連絡結果は正常値を固定で設定。
        //CWK2-0030PT2 修正開始
        //scomEntryBo.setRenrakuAiteNm("");
        scomEntryBo.setRenrakuAiteNm((String)sres.get(SophiaContactInfoResBO.TANTO_NM_KEY));
        //CWK2-0030PT2 修正終了
        scomEntryBo.setTaioumotoNm(USER_ID_SYSAUTO);
        scomEntryBo.setNGyouin("");
        //CWK2-0030PT2 修正開始
        //scomEntryBo.setRenrakusakiKNm("");
        //scomEntryBo.setRenrakusakiBS("");
        scomEntryBo.setRenrakusakiKNm((String)sres.get(SophiaContactInfoResBO.KAISYA_NM_KEY));
        scomEntryBo.setRenrakusakiBS((String)sres.get(SophiaContactInfoResBO.RENRAKU_NM_KEY));
        //CWK2-0030PT2 修正終了
        scomEntryBo.setTaiouBS("");
        scomEntryBo.setTaiouKNm("");
        if (send == 1) {
            scomEntryBo.setRenrakusaki(sres.get(SophiaContactInfoResBO.MAIL_KEY).toString());
        } else if (send == 2) {
            scomEntryBo.setRenrakusaki(sres.get(SophiaContactInfoResBO.FAX_KEY).toString());
        }
        scomEntryBo.setSousinCD(send);
        scomEntryBo.setRenrakujyouhouHaisinCD(4);
        scomEntryBo.setRenrakuNaiyou("自動情報配信");
        scomEntryBo.setRenrakusakiKubun(getAliceRenrakuKbn(
                Integer.parseInt((String)sres.get(SophiaContactInfoResBO.RENRAKU_KBN_KEY))));
        scomEntryBo.setMakerNmCD(0);
        scomEntryBo.setMakerRenCD(0);
        scomEntryBo.setJidouSyudouCD(0);
        scomEntryBo.setJikkousyaKaisyaNm("");
        scomEntryBo.setJikkousyaBsyoNm("");
        scomEntryBo.setJikkousyaNm(USER_ID_SYSAUTO);
        scomEntryBo.setAudiJryoDt(null);
        scomEntryBo.setUserKbnNm(USER_ID_SYSAUTO);
        scomEntryBo.setKeihouID(new Long(editBo.getKeihoId()));
        String ipAddress1 = (String)context.get(HOST_ADDRESS_KEY);
        String ipAddress2 = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
        String ipAddress3 = getMyIpAddress();
        if (MHH.isDebug()) {
            MHH.debug("■ipAddress1 = " + ipAddress1);
            MHH.debug("■ipAddress2 = " + ipAddress2);
            MHH.debug("■ipAddress3 = " + ipAddress3);
        }
        if (ipAddress1 != null && ipAddress1.length() > 0) {
            // contextにIPアドレスが設定されていれば、設定されているIPアドレスを取得する。
            scomEntryBo.setSenderIpAddress(ipAddress1);
        } else if (ipAddress2 != null && ipAddress2.length() > 0) {
            // 上記で取得できない場合は、自ホストのIPアドレスを取得する。
            scomEntryBo.setSenderIpAddress(ipAddress2);
        } else {
            // 上記で取得できない場合は、JavaAPIより 自ホストのIPアドレスを取得する。
            scomEntryBo.setSenderIpAddress(ipAddress3);
        }
        scomEntryBo.setUserId(editBo.getUserId());
        // Boの格納
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, scomEntryBo);

        // 連絡情報配信履歴のビジネスコンポーネントを起動。
        SComPublishHistoryAndDispEntryBC sComEntryBC = new SComPublishHistoryAndDispEntryBC(context);
        sComEntryBC.action();

        // Boの取得
        scomEntryBo = (SComPublishHistoryAndDispEntryBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // Boの格納
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, editBo);
        if (MHH.isDebug()) {
            MHH.debug("▲▲▲連絡情報配信登録終了 連絡配信ID：" + scomEntryBo.getRenrakuJyouhouHaisinRID());
        }

        return scomEntryBo.getRenrakuJyouhouHaisinRID();

    }

    /**
     * <p>[概 要] 連絡・情報配信ステータス更新処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト情報
     * @param strRenHsnID 連絡・情報配信ＩＤ
     * @return 更新結果件数
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private int updateRenrakuHaishin(BusinessComponentContext context,
            String strRenHsnID)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("▲▲▲連絡情報配信更新開始");
        }

        UpdateClause updClause = new UpdateClause();
        WhereClause where = new WhereClause();
        // コネクションの取得をします。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        int iReturn = NullValueConstants.INT_NULL;

        // ヒント句の設定
        HintClause hintClauseUpd = new HintClause();
        hintClauseUpd.clear();
        hintClauseUpd.setComment(HINT_UPD);

        try {
            updClause.clear();
            where.clear();

            // 更新項目
            updClause.intColumn("A_RENRAKU_KEKA").setValue(RenrakuKekaConstants.ERROR);
            updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(USER_ID_SYSAUTO);

            // 検索条件
            where.longColumn("A_REN_HAISN_S_ID").equal(Long.parseLong(strRenHsnID));

            // 処理実行
            iReturn = SimpleSQLExecuter.update(conn, "E_REN_HAISN_S", updClause, where, hintClauseUpd, false);

            if (MHH.isDebug()) {
                MHH.debug("▲▲▲連絡情報配信更新終了：" + iReturn);
            }

            return iReturn;

        } catch (SQLException e) {
            //CWK2-0018SP 削除
            //writeWarningLog(context, getFunctionName(), SYSTEM_ERROR, e);
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (Exception e) {
            //CWK2-0018SP 削除
            //writeWarningLog(context, getFunctionName(), SYSTEM_ERROR, e);
            throw new BusinessComponentException(e.getMessage(), e);
        }

    }

    /**
     * <p>[概 要] 対応履歴登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param editBo 配信警報情報パラメータ
     * @param sres 連絡先情報
     * @param context コンテキスト情報
     * @param send 送信情報 Mail:1 Fax:2
     * @param strRenHsnID 連絡配信ＩＤ
     * @return 対応履歴ＩＤ
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private String executeTaiourEntry(BusinessComponentContext context,
            EditInfoAlarmBO editBo,
            HashMap sres,
            int send,
            String strRenHsnID)
            throws BusinessComponentException, EscapeBusinessComponentException {

        SComSupportBasicEntryBO dataBo = new SComSupportBasicEntryBO();
        String strTaiouRID = null;

        if (MHH.isDebug()) {
            MHH.debug("▲▲▲対応履歴登録開始");
        }

        // Boの設定
        dataBo.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT_R); // 3=履歴登録
        dataBo.setCallOrigin(CALL_ORIGIN_SYSTEM);
        dataBo.setJohosbtCd(JohosbtCdConstants.ALARM);
        //CWK2-0018SP 修正
        //dataBo.setTaiouId(Integer.parseInt(editBo.getTaiouId()));
        dataBo.setTaiouId(editBo.getTaiouId());
        dataBo.setTaiouKbn(TaiouKbnConstants.INFO_PUBLISH);
        if (send == 1) {
            dataBo.setRenrakuSCd(RenrakusCdConstants.MAIL);
        } else {
            dataBo.setRenrakuSCd(RenrakusCdConstants.FAX);
        }
        dataBo.setRenrakuDom(RenrakuDomConstants.LEFT);
        dataBo.setRenrakuKeka(RenrakuKekaConstants.SUCCESS);
        dataBo.setAudiCompNm((String)sres.get(SophiaContactInfoResBO.KAISYA_NM_KEY));
        dataBo.setAudiBumnNm((String)sres.get(SophiaContactInfoResBO.RENRAKU_NM_KEY));
        dataBo.setAudiTaioTaNm((String)sres.get(SophiaContactInfoResBO.TANTO_NM_KEY));
        if (send == 1) {
            dataBo.setAudiTel((String)sres.get(SophiaContactInfoResBO.MAIL_KEY));
        } else {
            dataBo.setAudiTel((String)sres.get(SophiaContactInfoResBO.FAX_KEY));
        }
        dataBo.setRenHaisnSId(Long.parseLong(strRenHsnID));
        dataBo.setUserId(USER_ID_SYSAUTO);
        dataBo.setPersonalUserId(USER_ID_SYSAUTO);
        dataBo.setJisya("");
        dataBo.setJiBmn("");
        dataBo.setTaiouNm(USER_ID_SYSAUTO);
        //CWK2-0030PT2 追加開始
        dataBo.setKeihoId(editBo.getKeihoId());                     // 警報ＩＤ
        dataBo.setSitenCd(editBo.getSitenCd());                     // ブロック支店ＣＤ
        dataBo.setSitenRid(editBo.getSitenRid());                   // ブロック支店履歴ＩＤ
        dataBo.setEigyoCd(editBo.getEigyoCd());                     // 県域支店ＣＤ
        dataBo.setEigyoRid(editBo.getEigyoRid());                   // 県域支店履歴ＩＤ
        dataBo.setScCd(editBo.getScCd());                           // サービスセンタＣＤ
        dataBo.setScRid(editBo.getScRid());                         // サービスセンタ履歴ＩＤ
        dataBo.setBillId(editBo.getBillId());                       // ビルＩＤ
        dataBo.setBillRid(editBo.getBillRid());                     // ビル履歴ＩＤ
        dataBo.setFloorCd(editBo.getFloorCd());                     // 設置フロアＣＤ
        dataBo.setFloorNm(editBo.getFloorNm());                     // 設置フロア名称（混在
        dataBo.setTaiouSotiSbtCd(TaiouSotiSbtCdConstants.E_SOTI);   // 対応装置種別ＣＤ
        dataBo.setSotiId(editBo.getSotiId());                       // 監視装置ＩＤ
        dataBo.setKsouchiRid(editBo.getKsouchiRid());               // 監視装置履歴ＩＤ
        dataBo.setSisnkaiBkRid(editBo.getSisnkaiBkRid());           // 資産管理会社履歴ＩＤ（ビル）
        dataBo.setSisnkaiSoCd(editBo.getSisnkaiSoCd());             // 資産管理会社ＣＤ（装置・混在）
        dataBo.setSisnkaiSoRid(editBo.getSisnkaiSoRid());           // 資産管理会社履歴ＩＤ（装置）
        dataBo.setSisnjgshCd(editBo.getSisnjgshCd());               // 資産管理事業所ＣＤ
        dataBo.setSisnjgshRid(editBo.getSisnjgshRid());             // 資産管理事業所履歴ＩＤ
        dataBo.setUnitSu(editBo.getUnitSu());                       // ユニット数
        dataBo.setHeHuFlg(editBo.getHeHuFlg());                     // 発生・復旧フラグ
        dataBo.setKeihouCd(editBo.getKeihouCd());                   // 警報内容ＣＤ
        dataBo.setKeihouNm(editBo.getKeihouNm());                   // 警報内容名称（混在）
        dataBo.setKeihousbtCd(editBo.getKeihousbtCd());             // 警報種別ＣＤ
        dataBo.setKeihousbtNm(editBo.getKeihousbtNm());             // 警報種別名称
        dataBo.setKeihodtSbt(editBo.getKeihodtSbt());               // 警報日時識別
        dataBo.setKeihoSibtCd(editBo.getKeihoSibtCd());             // 警報識別ＣＤ
        dataBo.setKeihoSistCd(editBo.getKeihoSistCd());             // 警報識別詳細ＣＤ
        dataBo.setTaioubunruiCd(editBo.getTaioubunruiCd());         // 対応分類ＣＤ
        dataBo.setTaioubunruiNm(editBo.getTaioubunruiNm());         // 対応分類名称
        if (editBo.getSupportEntryInfo() != null) {
            // ビル名称（混在）
            dataBo.setBillNm(editBo.getSupportEntryInfo().getBillNm());
            // 対応装置名称
            dataBo.setTaiouSotNm(editBo.getSupportEntryInfo().getTaiouSotNm());
            // 監視装置名称（個別）
            dataBo.setSotNm2(editBo.getSupportEntryInfo().getSotNm2());
            // 号器
            dataBo.setGoki(editBo.getSupportEntryInfo().getGoki());
            // 資産管理会社名称（混在）
            dataBo.setSisnkaiTaNm(editBo.getSupportEntryInfo().getSisnkaiTaNm());
            // 資産管理事業所名称
            dataBo.setSisnjgshNm(editBo.getSupportEntryInfo().getSisnjgshNm());
        }
        //CWK2-0030PT2 追加終了

        // Boの格納
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, dataBo);

        // 対応基本情報発行のビジネスコンポーネントを起動。
        SComSupportHistoryEntryBC sComSupportBC = new SComSupportHistoryEntryBC(context);
        sComSupportBC.action();

        // 追加された履歴情報のＩＤを取得する。
        SComSupportBasicEntryBO resBo = (SComSupportBasicEntryBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        strTaiouRID = Long.toString(resBo.getTaiouRId());

        // Boの格納
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, editBo);
        if (MHH.isDebug()) {
            MHH.debug("▲▲▲対応履歴登録終了");
        }

        return strTaiouRID;

    }

    /**
     * <p>[概 要] 関連ファイル登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト情報
     * @param editBo 配信警報情報パラメータ
     * @param sres 連絡先情報
     * @param strRenHsnID 連絡配信ＩＤ
     * @param strTaiouRID 対応履歴ＩＤ
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void addTaiouKanrenFile(BusinessComponentContext context,
            EditInfoAlarmBO editBo,
            HashMap sres,
            String strRenHsnID,
            String strTaiouRID)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("▲▲▲関連ファイル登録開始");
        }
        SComRelatedFileBO fileReq = new SComRelatedFileBO();
        // 機能区分設定
        fileReq.setOpSbt(SComRelatedFileBO.OPSBT_ADD);
        // 連絡・情報配信履歴ＩＤ
        if (strRenHsnID != null && strRenHsnID.length() > 0) {
            fileReq.setRenHaisnSId(Long.parseLong(strRenHsnID));
        }
        // 対応履歴ID設定
        if (strTaiouRID != null && strTaiouRID.length() > 0) {
            fileReq.setTaiouRId(Long.parseLong(strTaiouRID));
        }
        // ファイル数
        fileReq.setFileCount(1);
        // ファイル
        List lstTempFileList = new ArrayList();
        SComRelatedFileInfoBO fileInfoBO = null;

        fileInfoBO = new SComRelatedFileInfoBO();

        fileInfoBO.setAddDelFlg(SComRelatedFileInfoBO.ADD_FLG);
        String strFullPath = (String)sres.get(KANREN_FILE_NM_KEY);
        if (strFullPath != null) {
            int iLastIndex = 0;
            if ((iLastIndex = strFullPath.lastIndexOf("\\")) != -1) {
                // WindowsPathの場合
                fileInfoBO.setTempFileNm(strFullPath.substring(iLastIndex + 1, strFullPath.length()));
            } else if ((iLastIndex = strFullPath.lastIndexOf("/")) != -1) {
                // UnixPathの場合
                fileInfoBO.setTempFileNm(strFullPath.substring(iLastIndex + 1, strFullPath.length()));
            } else {
                // どちらでもない場合は、ファイル名のみと判断する。
                fileInfoBO.setTempFileNm(strFullPath);
            }
            fileInfoBO.setTempFilePath(strFullPath);    // フルパスを設定する。
        } else {
            fileInfoBO.setTempFilePath("");             // フルパスを設定する。
        }
        if ((String)sres.get(KANREN_FILE_KEY) != null) {
            // CWK2-0236 PT 修正開始
            // デフォルト指定のバイトシーケンス取得から、UTFに指定するよう変更。
//            fileInfoBO.setTempFile(((String)sres.get(KANREN_FILE_KEY)).getBytes()); // 添付ファイルを設定する。
            try {
                // 添付ファイルを設定する。
                fileInfoBO.setTempFile(
                        ((String) sres.get(KANREN_FILE_KEY)).getBytes(SupportXsltHelper.OUT_ENCODE_UTF8));
            } catch (UnsupportedEncodingException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }
            // CWK2-0236 PT 修正終了
        } else {
            fileInfoBO.setTempFile("".getBytes()); // 添付ファイルを設定する。
        }

        lstTempFileList.add(fileInfoBO);
        fileReq.setRelatedFileList(lstTempFileList);
        fileReq.setUserId(USER_ID_SYSAUTO);
        fileReq.setPersonalUserId(USER_ID_SYSAUTO);

        // コンテキストに登録
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, fileReq);

        SComRelatedFileBC fileBC = new SComRelatedFileBC(context);

        fileBC.action();

        context.put(ICsMessage.REQUEST_MESSAGE_KEY, editBo);
        if (MHH.isDebug()) {
            MHH.debug("▲▲▲関連ファイル登録終了");
        }

    }

    /**
     * <p>[概 要] メール送信のメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param editBo アラーム情報オブジェクト
     * @param sres 連絡先オブジェクト
     * @return 成功・失敗
     */
    private boolean sendMail(BusinessComponentContext context,
            EditInfoAlarmBO editBo,
            HashMap sres) {

        try {
            if (MHH.isDebug()) {
                MHH.debug("▲メール送信メイン処理開始");
            }
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // メールヘルパークラスのインスタンスを作成する。
            JavaMailHelper mailHelper = new JavaMailHelper();

            // 送信先名です。
            String toName = null;
            // 送信先メールアドレスです。
            String toAddress = null;
            // 送信元名です。
            String fromName = null;
            // 送信元メールアドレスです。
            String fromAddress = null;
            // メール送信用のHTML内容です。
            String htmlText = null;
            //CWK2-0231SI4追加開始
            // メール送信用のTEXT内容です。
            String plainText = null;
            //CWK2-0231SI4追加終了
            // 送信先の名前を編集します。
            toName = sres.get(SophiaContactInfoResBO.TANTO_NM_KEY).toString();
            // 送信先メールアドレスを設定します。
            toAddress = sres.get(SophiaContactInfoResBO.MAIL_KEY).toString();
            // 送信先の設定をします。
            mailHelper.setTo(toAddress, toName);

            // 件名を設定します。
            // 「警報種別名称」＋「発生●／復旧○」、
            // 「ビル名」＋「半角スペース」＋「警報内容」
            String strKenmei = "";
            String mark = "";
            //CWK2-0018SP 修正
            //if (editBo.getHeHuFlg().equals("1")) {
            if (editBo.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                mark = "●";
            } else {
                mark = "○";
            }
            //CWK2-0030PT2 修正開始
            //strKenmei = editBo.getKeihousbtNm()
            //    + mark
            //    + (String)((getBill(conn,
            //                         editBo,
            //                         sres)).get("A_BILL_NM"))
            //    + " "
            //    + editBo.getKeihouNm();
            if (editBo.getSupportEntryInfo() != null) {
                strKenmei = editBo.getKeihousbtNm()
                    + mark
                    + editBo.getSupportEntryInfo().getBillNm()
                    + " "
                    + editBo.getKeihouNm();
            } else {
                strKenmei = editBo.getKeihousbtNm()
                    + mark
                    + " "
                    + editBo.getKeihouNm();
            }
            //CWK2-0030PT2 修正終了
            mailHelper.setSubject(strKenmei);

            // 送信元の名前を編集します。
            fromAddress = getFromAddress(conn, editBo);
            fromName = getMailSendName();
            // 送信元メールアドレスを設定します。
            mailHelper.setFrom(fromAddress, fromName);

            // ファイル名称
            String filename = null;
            // 時間をファイル名に設定します。
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd'_'HHmmss");
            filename = sdf.format(new Date()) + FILE_EXTENSION;
            sres.put(KANREN_FILE_NM_KEY, filename);     // 関連ファイル名設定

            // 本文格納用です。
            StringBuffer message = new StringBuffer();

            //v2_2-25 削除開始
            //// iモードの場合は変換したHTMLを本文に設定します。
            //if (isImode(toAddress)) {
            //v2_2-25 削除終了
                // HTMLファイル内容を取得します。
                if (MHH.isDebug()) {
                    MHH.debug("メールアドレス:" + toAddress);
                    MHH.debug("▲▲▲ＨＴＭＬテキスト取得処理開始");
                    MHH.debug("▲▲▲editBo = " + editBo.toString());
                    MHH.debug("▲▲▲sres = " + sres.toString());
                }
                htmlText = getHtmlText(context, editBo, sres, SupportXsltHelper.OUT_ENCODE_UTF8);
                //v2_2-25 修正終了
                ////CWK2-0231SI4 追加開始
                //plainText = createImodeTxtData(context, editBo, sres);
                ////CWK2-0231SI4 追加終了
                plainText = createTxtData(context, editBo, sres);
                //v2_2-25 修正終了

                if (MHH.isDebug()) {
                    MHH.debug("▲▲▲ＨＴＭＬテキスト取得処理終了");
                    MHH.debug("▲▲▲htmlText = " + htmlText);
                }

                // 変換されたHTMLを本文に設定します。
                //CWK2-0231SI4 修正開始
                //message.append(htmlText);
                message.append(toHalf(plainText));
                //CWK2-0231SI4 修正終了
                sres.put(KANREN_FILE_KEY, htmlText);        // 関連ファイル設定

                // メールに設定します。
                mailHelper.setMessage(message.toString());
                // メールを送信します。
                //CWK2-0231SI4 修正開始
                //mailHelper.htmlMailSend();
                // CW22-7021SI 修正開始
                //mailHelper.imodeMailSend();
                if (isImode(toAddress)) {
                    mailHelper.imodeMailSend();
                } else {
                    mailHelper.pcMailSend();
                }
                // CW22-7021SI 修正終了
                //CWK2-0231SI4 修正終了
            //v2_2-25 削除開始
            //} else {
            //    // HTMLファイル内容を取得します。
            //    if (MHH.isDebug()) {
            //        MHH.debug("メールアドレスは通常メールです:" + toAddress);
            //        MHH.debug("▲▲▲ＨＴＭＬテキスト取得処理開始");
            //        MHH.debug("▲▲▲editBo = " + editBo.toString());
            //    }
            //    htmlText = getHtmlText(context, editBo, sres, null);
            //    if (MHH.isDebug()) {
            //        MHH.debug("▲▲▲ＨＴＭＬテキスト取得処理終了");
            //        MHH.debug("▲▲▲htmlText = " + htmlText);
            //    }

            //    // 本文を設定します。
            //    message.append(IN_MAIL_BODY);

            //    // 変換されたHTMLをメールに添付します。
            //    mailHelper.setAttach(new ByteArrayInputStream(htmlText.getBytes()), filename);
            //    sres.put(KANREN_FILE_KEY, htmlText);        // 関連ファイル設定

            //    // メールに設定します。
            //    mailHelper.setMessage(message.toString());
            //    // メールを送信します。
            //    mailHelper.mailSend();
            //}
            //v2_2-25 削除終了

            if (MHH.isDebug()) {
                MHH.debug("▲メール送信メイン処理終了");
            }

            return true;

        } catch (SQLException e) {
            // SQLエラーです。
            if (MHH.isDebug()) {
                MHH.debug("△△SQLException : " + e.getMessage());
                MHH.debug("△△△ e = " + e.toString());
            }
            //CWK2-0257PT 追加
            // CWK2-0161SP 修正開始
            //writeWarningLog(context, FUNCTION_NAME, "LZ00104", e);
            writeFatalLog(context, FUNCTION_NAME, "LZ00104", e);
            // CWK2-0161SP 修正終了
            return false;
        } catch (JavaMailHelperException e) {
            // メール送信処理エラーです。
            if (MHH.isDebug()) {
                MHH.debug("△△JavaMailHelperException : " + e.getMessage());
                MHH.debug("△△△ e = " + e.toString());
            }
            //CWK2-0257PT 追加
            // CWK2-0161SP 修正開始
            //writeWarningLog(context, FUNCTION_NAME, "LZ00104", e);
            writeFatalLog(context, FUNCTION_NAME, "LZ00104", e);
            // CWK2-0161SP 修正終了
            return false;
        } catch (Exception e) {
            // その他のエラー
            if (MHH.isDebug()) {
                MHH.debug("△△Exception : " + e.getMessage());
                MHH.debug("△△△ e = " + e.toString());
            }
            //CWK2-0257PT 追加
            // CWK2-0161SP 修正開始
            //writeWarningLog(context, FUNCTION_NAME, "LZ00104", e);
            writeFatalLog(context, FUNCTION_NAME, "LZ00104", e);
            // CWK2-0161SP 修正終了
            return false;
        }
    }

    //CWK2-0231SI4 追加開始
    /**
     * <p>[概 要] i-mode用警報確認詳細情報の TXT を作成します。</p>
     * <p>[詳 細] i-mode用警報確認詳細情報 TXT</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0231SI4 による追加</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param editBo 配信警報情報パラメータ
     * @param sres 連絡先情報
     * @throws SQLException SQLException例外の場合
     * @return String
     */
    private String createImodeTxtData(BusinessComponentContext context,
        EditInfoAlarmBO editBo,
        HashMap sres) throws SQLException {

        // 編集用textのバッファ
        StringBuffer txtbuffer = new StringBuffer();

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // line(1):保守支援Web-URL
        // line(2):メール受領フッタ（空白）
        if (SophiaRenrakuKbnCdConstants.CUSTOMER
                != Integer.parseInt((String)sres.get(SophiaContactInfoResBO.RENRAKU_KBN_KEY))) {
            // 連絡先区分がお客様の場合、受領確認URLを作成
            txtbuffer.append(getAnchorURL(editBo, sres));
            txtbuffer.append(nr);
            txtbuffer.append(nr);
        }

        // line(3):県域名
        txtbuffer.append(editBo.getSupportEntryInfo().getEigyoNm());
        txtbuffer.append(nr);

        // line(4):サービスセンタ名
        txtbuffer.append(editBo.getSupportEntryInfo().getScNm());
        txtbuffer.append(nr);

        // line(5):ビルランク、ビル、フロア名
        String strBillRank = null;
        if (editBo.getBlbankCd() != NullValueConstants.INT_NULL) {
            strBillRank = MultipurpCodeManager.getMultipurpCode(conn,
                    MultipurpCodeManager.BILL_RANK,
                    Integer.toString(editBo.getBlbankCd()),
                    "A_CODE_PROP_NM");
        }
        if (strBillRank == null) {
            strBillRank = "";
        }
        txtbuffer.append(strBillRank);
        txtbuffer.append(editBo.getSupportEntryInfo().getBillNm());
        txtbuffer.append("・");
        txtbuffer.append(editBo.getFloorNm());
        txtbuffer.append(nr);

        // line(6):設備名（共有）
        txtbuffer.append(editBo.getSupportEntryInfo().getTaiouSotNm());
        txtbuffer.append(nr);

        // line(6):設備名（個別）
        if (editBo.getSupportEntryInfo().getSotNm2() != null) {
            txtbuffer.append(editBo.getSupportEntryInfo().getSotNm2());
            txtbuffer.append(nr);
        }

        // line(7):号器
        String strGoki = null;
        if (editBo.getSupportEntryInfo().getGoki() != NullValueConstants.INT_NULL) {
            strGoki = Integer.toString(editBo.getSupportEntryInfo().getGoki());
        }
        if (strGoki == null) {
            strGoki = "";
        }
        txtbuffer.append(strGoki);
        txtbuffer.append(nr);

        // line(8):設備資産管理会社
        txtbuffer.append(editBo.getSupportEntryInfo().getSisnkaiTaNm());
        txtbuffer.append(nr);

        // line(9):空白行
        txtbuffer.append(nr);

        // line(10):警報種別、共有、発生・復旧フラグ
        txtbuffer.append(editBo.getKeihousbtNm());
        if (FLG_ON.equals(getKyoyu(editBo))) {
            txtbuffer.append("（共有）");
        }
        txtbuffer.append(" ");
        txtbuffer.append(getHafuFlg(editBo));
        txtbuffer.append(nr);

        // line(10):警報名
        txtbuffer.append(editBo.getKeihouNm());
        txtbuffer.append(nr);

        SimpleDateFormat format = new SimpleDateFormat("MM/dd HH:mm");
        if (HeHuFlgConstants.GENERATING == editBo.getHeHuFlg()) {
            // 発生警報の場合

            // line(11):発生日時
            txtbuffer.append("発生 ");
            txtbuffer.append(format.format(editBo.getTime()));
            // 最終行の改行はしない

            // line(12):復旧日時
            // 表示しない

        } else {
            // 復旧警報の場合

            // line(11):発生日時
            txtbuffer.append("発生 ");
            Timestamp haDt = getHaDt(conn, editBo.getHAKeihoId());
            if (haDt != null) {
                txtbuffer.append(format.format(haDt));
            } else {
                txtbuffer.append("");
            }
            txtbuffer.append(nr);

            // line(12):復旧日時
            txtbuffer.append("復旧 ");
            txtbuffer.append(format.format(editBo.getTime()));
            // 最終行の改行はしない

        }

        return txtbuffer.toString();
    }
    //CWK2-0231SI4 追加終了

    /**
     * <p>[概 要] メール(PC,i-mode)警報確認詳細情報の TXT を作成します。</p>
     * <p>[詳 細] 警報確認詳細情報 TXT</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-25 による追加</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param editBo 配信警報情報パラメータ
     * @param sres 連絡先情報
     * @throws SQLException SQLException例外の場合
     * @return String
     */
    private String createTxtData(BusinessComponentContext context,
        EditInfoAlarmBO editBo,
        HashMap sres) throws SQLException {

        // 編集用textのバッファ
        StringBuffer txtbuffer = new StringBuffer();

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        //連絡先区分がお客様の場合、
        if (SophiaRenrakuKbnCdConstants.CUSTOMER
                != Integer.parseInt((String)sres.get(SophiaContactInfoResBO.RENRAKU_KBN_KEY))) {

            // メール受領ヘッダ
            //CW22-0258SI 修正開始
            //txtbuffer.append("≪メール受領≫");
            txtbuffer.append("<<メール受領>>");
            //CW22-0258SI 修正終了
            txtbuffer.append(nr);
            // URLタイトル
            txtbuffer.append("メール受領確認のため、下記URLをクリックしてください。");
            txtbuffer.append(nr);

            // 保守支援Web-URL(受領確認URL)
            txtbuffer.append(getAnchorURL(editBo, sres));
            txtbuffer.append(nr);
            //メール受領フッタ(空白)
            txtbuffer.append(nr);
        }

        // 警報情報ヘッダ
        //CW22-0258SI 修正開始
        //txtbuffer.append("≪警報情報≫");
        txtbuffer.append("<<警報情報>>");
        //CW22-0258SI 修正終了
        txtbuffer.append(nr);

        // 県域タイトル
        txtbuffer.append("■県域・SC");
        txtbuffer.append(nr);

        // 県域名
        txtbuffer.append(editBo.getSupportEntryInfo().getEigyoNm());
        txtbuffer.append(nr);

        // サービスセンタ名
        txtbuffer.append(editBo.getSupportEntryInfo().getScNm());
        txtbuffer.append(nr);

        // ビル・フロアタイトル
        txtbuffer.append("■ビル・フロア");
        txtbuffer.append(nr);

        // ビルランク、ビル、フロア名
        String strBillRank = null;
        if (editBo.getBlbankCd() != NullValueConstants.INT_NULL) {
            strBillRank = MultipurpCodeManager.getMultipurpCode(conn,
                    MultipurpCodeManager.BILL_RANK,
                    Integer.toString(editBo.getBlbankCd()),
                    "A_CODE_PROP_NM");
        }
        //CW22-0258SI 修正開始
        //if (strBillRank == null) {
        if (strBillRank == null || "　".equals(strBillRank)) {
        //CW22-0258SI 修正終了
            strBillRank = "";
        }
        txtbuffer.append(strBillRank);
        txtbuffer.append(editBo.getSupportEntryInfo().getBillNm());
        txtbuffer.append("・");
        txtbuffer.append(editBo.getFloorNm());
        txtbuffer.append(nr);

        // 資産管理会社名称
        String strBillKanri = null;
        if (editBo.getSupportEntryInfo() != null) {
            strBillKanri = editBo.getSupportEntryInfo().getSisnkaiBkNm();
        }
        if (strBillKanri == null) {
            strBillKanri = "";
        }
        txtbuffer.append(strBillKanri);
        txtbuffer.append(nr);

        // エンジン有無名称
        if (editBo.getSupportEntryInfo() != null
                && editBo.getSupportEntryInfo().getEngineNm() != null) {
            txtbuffer.append(editBo.getSupportEntryInfo().getEngineNm());
        }
        txtbuffer.append(nr);

        // 特定作業フラグ
        if (editBo.getSupportEntryInfo() != null
                && !"".equals(getSagyo(editBo.getSupportEntryInfo().getTokuteiFlg()))) {
            txtbuffer.append("特定作業有り");
            txtbuffer.append(nr);
        }

        // Ｍ系・簡易ＲＥ識別フラグ
        if (!"".equals(getBillMkei(editBo.getMbFlg()))) {
            txtbuffer.append("M系異常");
            txtbuffer.append(nr);
        }

        // ＲＥ試験中フラグ
        if (!"".equals(getRest(editBo.getResikenFlg()))) {
            txtbuffer.append("RE試験中");
            txtbuffer.append(nr);
        }

        // ■設備タイトル
        txtbuffer.append("■設備");
        txtbuffer.append(nr);

        // 設備名（共有）
        txtbuffer.append(editBo.getSupportEntryInfo().getTaiouSotNm());
        txtbuffer.append(nr);

        // 設備名（個別）
        if (editBo.getSupportEntryInfo() != null
                && editBo.getSupportEntryInfo().getSotNm2() != null) {
            txtbuffer.append(editBo.getSupportEntryInfo().getSotNm2());
            txtbuffer.append(nr);
        }

        // 号器
        txtbuffer.append("号器：");
        String strGoki = null;
        if (editBo.getSupportEntryInfo().getGoki() != NullValueConstants.INT_NULL) {
            strGoki = Integer.toString(editBo.getSupportEntryInfo().getGoki());
        }
        if (strGoki == null) {
            strGoki = "";
        }
        txtbuffer.append(strGoki);
        txtbuffer.append(nr);

        // ユニット台数
        if (editBo.getUnitSu() != NullValueConstants.INT_NULL) {
            txtbuffer.append("ユニット台数:");
            txtbuffer.append(Integer.toString(editBo.getUnitSu()));
            txtbuffer.append(nr);
        }

        // 設備資産管理会社
        txtbuffer.append(editBo.getSupportEntryInfo().getSisnkaiTaNm());
        txtbuffer.append(nr);

        // 設備資産管理事業所名
        String strSisanKanri = null;
        if (editBo.getSupportEntryInfo() != null) {
            strSisanKanri = editBo.getSupportEntryInfo().getSisnjgshNm();
        }
        if (strSisanKanri == null) {
            strSisanKanri = "";
        }
        txtbuffer.append(strSisanKanri);
        txtbuffer.append(nr);

        // 設備種別
        if (!"".equals(getTest(editBo))) {
            txtbuffer.append("試験中");
            txtbuffer.append(nr);
        }

        if (editBo.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
            if (!"".equals(Integer.toString(editBo.getSinsetuFlg()))) {
                txtbuffer.append("新設中");
                txtbuffer.append(nr);
            }
        }

        if (!"".equals(getKeihoMskc(editBo))) {
            txtbuffer.append("警報マスク中");
            txtbuffer.append(nr);
        }

        if (!"".equals(getTidenMsk(editBo))) {
            txtbuffer.append("停電マスク中");
            txtbuffer.append(nr);
        }

        // 警報タイトル
        txtbuffer.append("■警報");
        txtbuffer.append(nr);

        // 警報種別、共有、発生・復旧フラグ
        if (editBo.getKeihousbtNm() != null) {
            txtbuffer.append(editBo.getKeihousbtNm());
        }
        txtbuffer.append(" ");
        if (FLG_ON.equals(getKyoyu(editBo))) {
            txtbuffer.append("(共有)");
        }
        txtbuffer.append("　");
        txtbuffer.append(getHafuFlg(editBo));
        txtbuffer.append(nr);

        // 警報名
        txtbuffer.append(editBo.getKeihouNm());
        txtbuffer.append(nr);

        if (HeHuFlgConstants.GENERATING == editBo.getHeHuFlg()) {
            // 発生警報の場合

            // 発生日時
            txtbuffer.append("発生 ");
            txtbuffer.append(formatHeHuTime(editBo.getTime()));
            txtbuffer.append(nr);

            // 復旧日時
            // 表示しない

        } else {
            // 復旧警報の場合

            // 発生日時
            txtbuffer.append("発生 ");
            Timestamp haDt = getHaDt(conn, editBo.getHAKeihoId());
            if (haDt != null) {
                txtbuffer.append(formatHeHuTime(haDt));
            } else {
                txtbuffer.append("");
            }
            txtbuffer.append(nr);

            // 復旧日時
            txtbuffer.append("復旧 ");
            txtbuffer.append(formatHeHuTime(editBo.getTime()));
            txtbuffer.append(nr);
        }

        // 計測タイトル
        txtbuffer.append("■計測");
        txtbuffer.append(nr);

        // 計測情報(複数行)
        setKeisoku(editBo, txtbuffer);

        // 転送コード
        txtbuffer.append("■転送CD");

        // エリアＣＤは必ず設定されているので、NULLチェックは行わない。
        String strSitecCd = String.valueOf(editBo.getSitenCd());
        if (strSitecCd.length() < 2) {
            // 半角スペース埋め
            for (int k = strSitecCd.length(); k < 2; k++) {
                strSitecCd = "0" + strSitecCd;
            }
        }

        // 県域ＣＤは必ず設定されているので、NULLチェックは行わない。
        String strEigyoCd = String.valueOf(editBo.getEigyoCd());
        if (strEigyoCd.length() < 3) {
            // 半角スペース埋め
            for (int k = strEigyoCd.length(); k < 3; k++) {
                strEigyoCd = "0" + strEigyoCd;
            }
        }

        // サービスセンタＣＤは必ず設定されているので、NULLチェックは行わない。
        String strScCd = String.valueOf(editBo.getScCd());
        if (strScCd.length() < 3) {
            // 半角スペース埋め
            for (int k = strScCd.length(); k < 3; k++) {
                strScCd = "0" + strScCd;
            }
        }

        txtbuffer.append(strSitecCd);
        txtbuffer.append("/");
        txtbuffer.append(strEigyoCd);
        txtbuffer.append("/");
        txtbuffer.append(strScCd);
        txtbuffer.append(nr);

        // 警報情報フッタ
        //CW22-0258SI 修正開始
        //txtbuffer.append("≪終了≫");
        txtbuffer.append("<<終了>>");
        //CW22-0258SI 修正終了
        //最終行は改行しない。

        return txtbuffer.toString();
    }

    /**
     * <p>[概 要] 発生・復旧日時をZ9/Z9△Z9:99:99形式に編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-25 による追加</p>
     * @param time 発生・復旧日時
     * @return 編集後の発生・復旧日時
     */
    private String formatHeHuTime(Timestamp time) {

        if (time == null) {
            return "";
        }

        SimpleDateFormat format = new SimpleDateFormat("MM/dd HH:mm:ss");
        String formatTime = format.format(time);

        StringBuffer formatTimeTemp = new StringBuffer(formatTime);

        //Z9/Z9△Z9:99:99形式に編集
        if ("0".equals(formatTimeTemp.substring(0, 1))) {
            formatTimeTemp.replace(0, 1, " ");
        }
        if ("0".equals(formatTimeTemp.substring(3, 4))) {
            formatTimeTemp.replace(3, 4, " ");
        }
        if ("0".equals(formatTimeTemp.substring(6, 7))) {
            formatTimeTemp.replace(5, 7, "　");
        }
        return formatTimeTemp.toString();
    }

    /**
     * <p>[概 要] メール(PC,i-mode)警報確認詳細情報の TXT に計測情報を設定します。</p>
     * <p>[詳 細] 警報確認詳細情報 TXT</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-25 による追加</p>
     * @param editBo 配信警報情報パラメータ
     * @param txtbuffer 編集用textのバッファ
     */
    private void setKeisoku(EditInfoAlarmBO editBo, StringBuffer txtbuffer) {
        // メールタイプを取得する
        int iMailType = getMailType(editBo);
        if (MHH.isDebug()) {
            MHH.debug("メールタイプ:" + iMailType);
        }

        // メールタイプ別レイアウト設定
        if (iMailType == MAIL_TYPE_TEIDEN
                || iMailType == MAIL_TYPE_KOSHO) {
            // 停電、故障の場合の出力設定
            ArrayList lstKeisoku = editBo.getListKeisoku();
            for (int i = 0; i < lstKeisoku.size(); i++) {
                // 計測情報
                MeasValAlarmInfoBO measValAlarmInfoBO = (MeasValAlarmInfoBO)lstKeisoku.get(i);

                // 計測内容名称
                txtbuffer.append(measValAlarmInfoBO.getKeisokuNm().toString());
                //CW22-0291SI 削除開始
                txtbuffer.append(SPACE_TEXT);
                //CW22-0291SI 削除終了
                // 符号
                txtbuffer.append(measValAlarmInfoBO.getKyokusei().toString());
                // 計測値
                String strValue1 = null;
                if (editBo.getSnmpFlg()) {
                    //CW22-292SI 修正開始
                    //strValue1 = measValAlarmInfoBO.getKeisoku().toString();
                    String strTani = measValAlarmInfoBO.getKeisokutaniNm().toString();
                    if (strTani != null && "H".equals(strTani)) {
                        //単位が「分」で設定されているので、単位を「時間」に変換する。
                        if (measValAlarmInfoBO.getKeisoku() != Keisoku.NULL) {
                            // 故障管理ID:0001579 変更開始
                            // strValue1 = formatTime(Integer.parseInt(measValAlarmInfoBO.getKeisoku().toString()));
                            try {
                                strValue1 = formatTime(Integer.parseInt(measValAlarmInfoBO.getKeisoku().toString()));
                            } catch (NumberFormatException nfe) {
                                // 小数点の計測値が設定されている場合
                                strValue1 = measValAlarmInfoBO.getKeisoku().toString();
                            }
                            // 故障管理ID:0001579 変更終了
                        }
                    } else {
                        strValue1 = measValAlarmInfoBO.getKeisoku().toString();
                    }
                    //CW22-292SI 修正終了
                } else {
                    //CW22-292SI 修正開始
                    //strValue1 = formatKeisoku(measValAlarmInfoBO.getKeisoku().toString());
                    String strTani = measValAlarmInfoBO.getKeisokutaniNm().toString();
                    if (strTani != null && "H".equals(strTani)) {
                        //単位が「分」で設定されているので、単位を「時間」に変換する。
                        if (measValAlarmInfoBO.getKeisoku() != Keisoku.NULL) {
                            // 故障管理ID:0001579 変更開始
                            // strValue1 = formatTime(Integer.parseInt(measValAlarmInfoBO.getKeisoku().toString()));
                            try {
                                strValue1 = formatTime(Integer.parseInt(measValAlarmInfoBO.getKeisoku().toString()));
                            } catch (NumberFormatException nfe) {
                              // 小数点の計測値が設定されている場合
                                strValue1 = formatKeisoku(measValAlarmInfoBO.getKeisoku().toString());
                            }
                            // 故障管理ID:0001579 変更終了
                        }
                    } else {
                        strValue1 = formatKeisoku(measValAlarmInfoBO.getKeisoku().toString());
                    }
                    //CW22-292SI 修正終了
                }
                if (strValue1 == null) {
                    strValue1 = "";
                }
                //CW22-0291SI 削除開始
                //// 半角スペース埋め
                //for (int k = strValue1.length(); k < 8; k++) {
                //    strValue1 = " " + strValue1;
                //}
                //CW22-0291SI 削除終了
                txtbuffer.append(strValue1);

                // 単位
                txtbuffer.append(measValAlarmInfoBO.getKeisokutaniNm().toString());

                txtbuffer.append(nr);
            }
        }
        if (iMailType == MAIL_TYPE_SHIKII_KEISOKU) {
            // 計測閾値

            //計測内容名称
            txtbuffer.append("計測値");
            //CW22-0291SI 削除開始
            txtbuffer.append(SPACE_TEXT);
            //CW22-0291SI 削除終了
            //符号
            txtbuffer.append(editBo.getKyokusei());

            //計測値
            String strValue = null;
            if (editBo.getSnmpFlg()) {
                strValue = editBo.getKeisoku();
            } else {
                strValue = formatKeisoku(editBo.getKeisoku());
            }
            if (strValue == null) {
                strValue = "";
            }
            //CW22-0291SI 削除開始
            //// 半角スペース埋め
            //for (int k = strValue.length(); k < 8; k++) {
            //    strValue = SPACE_TEXT + strValue;
            //}
            //CW22-0291SI 削除終了
            txtbuffer.append(strValue);

            //単位
            txtbuffer.append(editBo.getKeisokutaniNm());

            txtbuffer.append(nr);
            //故障管理ID:0000313 追加開始
            //計測内容名称
            txtbuffer.append("設定値");
            //半角スペース
            txtbuffer.append(SPACE_TEXT);
            //符号
            txtbuffer.append(editBo.getKyokusei());

            //計測値
            String sikiValue = null;
            if (editBo.getSnmpFlg()) {
                sikiValue = editBo.getSikiValue();
            } else {
                sikiValue = formatKeisoku(editBo.getSikiValue());
            }
            if (sikiValue == null) {
                sikiValue = "";
            }

            txtbuffer.append(sikiValue);

            //単位
            txtbuffer.append(editBo.getKeisokutaniNm());

            txtbuffer.append(nr);
            //故障管理ID:0000313 追加終了

        }
        if (iMailType == MAIL_TYPE_SHIKII_TIME) {
            String strValue = null;

            // 時間閾値1
            strValue = formatTime(editBo.getTm1Value());
            if (strValue.length() != 0) {
                //故障管理ID:0000313 修正行
                //txtbuffer.append("計測値");
                txtbuffer.append("設定値1");
                txtbuffer.append(SPACE_TEXT);
                txtbuffer.append(strValue);
                //故障管理ID:0000313 修正行
                //txtbuffer.append(" Ｈ");
                txtbuffer.append("Ｈ");
                txtbuffer.append(nr);
            }

            // 時間閾値2
            strValue = formatTime(editBo.getTm2Value());
            if (strValue.length() != 0) {
                //故障管理ID:0000313 修正行
                //txtbuffer.append("設定値");
                txtbuffer.append("設定値2");
                txtbuffer.append(SPACE_TEXT);
                txtbuffer.append(strValue);
                //故障管理ID:0000313 修正行
                //txtbuffer.append(" Ｈ");
                txtbuffer.append("Ｈ");
                txtbuffer.append(nr);
            }
        }
    }


    //CWK2-0231SI4 追加開始
    /**
     * <p>[概 要] i-mode用警報確認詳細情報の XML を作成します。</p>
     * <p>[詳 細] i-mode用警報確認詳細情報 xml</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0231SI4 による追加</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param editBo 配信警報情報パラメータ
     * @param sres 連絡先情報
     * @return String
     * @throws ParserConfigurationException 例外の場合
     * @throws SAXException SAXException例外の場合
     * @throws IOException IOExceptionr例外の場合
     * @throws TransformerException TransformerException例外の場合
     * @throws SQLException SQLException例外の場合
     */
    private String createImodeXmlData(BusinessComponentContext context,
            EditInfoAlarmBO editBo,
            HashMap sres) throws ParserConfigurationException,
            SAXException, IOException, TransformerException, SQLException {

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        DocumentBuilder documentBuilder = dbf.newDocumentBuilder();
        Document plainDocument = documentBuilder.newDocument();

        // <imode> 要素を作成
        Element elementImodeMail = plainDocument.createElement(ELEMENT_IMODE);

        // <imode_mail> 要素を作成
        Element elementImodeMail2 = plainDocument
            .createElement(ELEMENT_IMODE_MAIL);
        // <anchor_url> 要素を作成
        Element elementDataAnchor = plainDocument
            .createElement(ELEMENT_ANCHOR_URL);
        if (SophiaRenrakuKbnCdConstants.CUSTOMER
                != Integer.parseInt((String)sres.get(SophiaContactInfoResBO.RENRAKU_KBN_KEY))) {
            // <anchor_url> 要素にテキストノードを追加
            String strAnchorURL = getAnchorURL(editBo, sres);
            elementDataAnchor.appendChild(plainDocument
                .createTextNode(strAnchorURL));
        } else {
            // <anchor_url> 要素にテキストノードを追加
            elementDataAnchor.appendChild(plainDocument.createTextNode(""));
        }
        // <imode_mail> 要素に <anchor_url> 要素を追加
        elementImodeMail2.appendChild(elementDataAnchor);
        // <imode> 要素に <imode_mail> 要素を追加
        elementImodeMail.appendChild(elementImodeMail2);

        // 県域<data_keniki> 要素を作成
        Element elementDataKeniki = plainDocument
            .createElement(ELEMENT_DATA_KENIKI);
        // <data_keniki> 要素にテキストノードを追加
        elementDataKeniki.appendChild(plainDocument
            .createTextNode(nvl(editBo.getSupportEntryInfo().getEigyoNm())));
        // <imode_mail> 要素に <data_keniki> 要素を追加
        elementImodeMail.appendChild(elementDataKeniki);

        // ＳＣ<data_svcenter> 要素を作成
        Element elementDataSvcenter = plainDocument
            .createElement(ELEMENT_DATA_SVCENTER);
        // <data_svcenter> 要素にテキストノードを追加
        elementDataSvcenter.appendChild(plainDocument
            .createTextNode(nvl(editBo.getSupportEntryInfo().getScNm())));
        // <imode_mail> 要素に <data_svcenter> 要素を追加
        elementImodeMail.appendChild(elementDataSvcenter);

        // ビルランク<data_billrank> 要素を作成
        Element elementDataBillRank = plainDocument
            .createElement(ELEMENT_DATA_BILL_RANK);
        // <data_billrank> 要素にテキストノードを追加
        String strBillRank = null;
        if (editBo.getBlbankCd() != NullValueConstants.INT_NULL) {
            strBillRank = MultipurpCodeManager.getMultipurpCode(conn,
                    MultipurpCodeManager.BILL_RANK,
                    Integer.toString(editBo.getBlbankCd()),
                    "A_CODE_PROP_NM");
        }
        elementDataBillRank.appendChild(plainDocument
            .createTextNode(nvl(strBillRank)));
        // <imode_mail> 要素に <data_billrank> 要素を追加
        elementImodeMail.appendChild(elementDataBillRank);

        // ビル名称<data_bill> 要素を作成
        Element elementDataBill = plainDocument
            .createElement(ELEMENT_DATA_BILL);
        // <data_bill> 要素にテキストノードを追加
        elementDataBill.appendChild(plainDocument
            .createTextNode(nvl(editBo.getSupportEntryInfo().getBillNm())));
        // <imode_mail> 要素に <data_bill> 要素を追加
        elementImodeMail.appendChild(elementDataBill);

        // 設置フロア名称<data_floor> 要素を作成
        Element elementDataFloor = plainDocument
            .createElement(ELEMENT_DATA_FLOOR);
        // <data_floor> 要素にテキストノードを追加
        elementDataFloor.appendChild(plainDocument
                .createTextNode(nvl(editBo.getFloorNm())));
        // <imode_mail> 要素に <data_floor> 要素を追加
        elementImodeMail.appendChild(elementDataFloor);

        // 監視装置名称（共有）<data_soti1> 要素を作成
        Element elementDataSetubi1 = plainDocument
            .createElement(ELEMENT_DATA_SOTI1);
        // <data_soti1> 要素にテキストノードを追加
        elementDataSetubi1.appendChild(plainDocument
            .createTextNode(nvl(editBo.getSupportEntryInfo().getTaiouSotNm())));
        // <imode_mail> 要素に <data_soti1> 要素を追加
        elementImodeMail.appendChild(elementDataSetubi1);

        // 監視装置名称（個別）<data_soti2> 要素を作成
        Element elementDataSetubi2 = plainDocument
            .createElement(ELEMENT_DATA_SOTI2);
        // <data_soti2> 要素にテキストノードを追加
        elementDataSetubi2.appendChild(plainDocument
            .createTextNode(nvl(editBo.getSupportEntryInfo().getSotNm2())));
        // <imode_mail> 要素に <data_soti2> 要素を追加
        elementImodeMail.appendChild(elementDataSetubi2);

        // 号器<data_goki> 要素を作成
        Element elementDataGoki = plainDocument
            .createElement(ELEMENT_DATA_GOKI);
        // <data_goki> 要素にテキストノードを追加
        String strGoki = null;
        if (editBo.getSupportEntryInfo().getGoki() != NullValueConstants.INT_NULL) {
            strGoki = Integer.toString(editBo.getSupportEntryInfo().getGoki());
        }
        if (strGoki == null) {
            strGoki = "";
        }
        elementDataGoki.appendChild(plainDocument
            .createTextNode(strGoki));
        // <imode_mail> 要素に <data_goki> 要素を追加
        elementImodeMail.appendChild(elementDataGoki);

        // 設備資産管理会社<data_setubisisan> 要素を作成
        Element elementDataSetubisisan = plainDocument.createElement(ELEMENT_DATA_SETUBISISAN);
        // <data_setubisisan> 要素にテキストノードを追加
        elementDataSetubisisan.appendChild(plainDocument
            .createTextNode(nvl(editBo.getSupportEntryInfo().getSisnkaiTaNm())));
        // <imode_mail> 要素に <data_setubisisan> 要素を追加
        elementImodeMail.appendChild(elementDataSetubisisan);

        // 警報種別<data_keihost> 要素を作成
        Element elementDataKeihoSt = plainDocument
            .createElement(ELEMENT_DATA_KEIHOST);
        // <data_keihost> 要素にテキストノードを追加
        elementDataKeihoSt.appendChild(plainDocument
            .createTextNode(nvl(editBo.getKeihousbtNm())));
        // <imode_mail> 要素に <data_keihost> 要素を追加
        elementImodeMail.appendChild(elementDataKeihoSt);

        // 共有フラグ<data_kyouyu> 要素を作成
        Element elementDataKyouyu = plainDocument
            .createElement(ELEMENT_DATA_KYOUYU);
        // <data_kyouyu> 要素にテキストノードを追加
        elementDataKyouyu.appendChild(plainDocument
            .createTextNode(getKyoyu(editBo)));
        // <imode_mail> 要素に <data_kyouyu> 要素を追加
        elementImodeMail.appendChild(elementDataKyouyu);

        // 発生・復旧<data_hafuflg> 要素を作成
        Element elementDataHafuFlg = plainDocument
            .createElement(ELEMENT_DATA_HAFUFLG);
        // <data_hafuflg> 要素にテキストノードを追加
        elementDataHafuFlg.appendChild(plainDocument
            .createTextNode(getHafuFlg(editBo)));
        // <imode_mail> 要素に <data_hafuflg> 要素を追加
        elementImodeMail.appendChild(elementDataHafuFlg);

        // 警報内容<data_keiho> 要素を作成
        Element elementDataTaibun = plainDocument
            .createElement(ELEMENT_DATA_KEIHO);
        // <data_keiho> 要素にテキストノードを追加
        elementDataTaibun.appendChild(plainDocument
            .createTextNode(editBo.getKeihouNm()));
        // <imode_mail> 要素に <data_keiho> 要素を追加
        elementImodeMail.appendChild(elementDataTaibun);

        SimpleDateFormat format = new SimpleDateFormat("MM/dd HH:mm");
        if (HeHuFlgConstants.GENERATING == editBo.getHeHuFlg()) {
            // 発生警報の場合
            // <data_hadt> 要素を作成
            Element elementDataHadt = plainDocument
                .createElement(ELEMENT_DATA_HADT);
            // <data_hadt> 要素にテキストノードを追加
            elementDataHadt.appendChild(plainDocument
                .createTextNode(format.format(editBo.getTime())));
            // <imode_mail> 要素に <data_hadt> 要素を追加
            elementImodeMail.appendChild(elementDataHadt);

            // <data_fudt> 要素を作成
            Element elementDataFudt = plainDocument
                .createElement(ELEMENT_DATA_FUDT);
            // <data_hadt> 要素にテキストノードを追加
            elementDataFudt.appendChild(plainDocument
                .createTextNode(""));
            // <imode_mail> 要素に <data_fudt> 要素を追加
            elementImodeMail.appendChild(elementDataFudt);
        } else {
            // 復旧警報の場合
            // <data_hadt> 要素を作成
            Element elementDataHadt = plainDocument
                .createElement(ELEMENT_DATA_HADT);
            Timestamp haDt = getHaDt(conn, editBo.getHAKeihoId());
            if (haDt != null) {
                // <data_hadt> 要素にテキストノードを追加
                elementDataHadt.appendChild(plainDocument
                    .createTextNode(format.format(haDt)));
            } else {
                // <data_hadt> 要素にテキストノードを追加
                elementDataHadt.appendChild(plainDocument
                    .createTextNode(""));
            }
            // <imode_mail> 要素に <data_hadt> 要素を追加
            elementImodeMail.appendChild(elementDataHadt);

            // <data_fudt> 要素を作成
            Element elementDataFudt = plainDocument
                .createElement(ELEMENT_DATA_FUDT);
            // <data_hadt> 要素にテキストノードを追加
            elementDataFudt.appendChild(plainDocument
                .createTextNode(format.format(editBo.getTime())));
            // <imode_mail> 要素に <data_fudt> 要素を追加
            elementImodeMail.appendChild(elementDataFudt);
        }

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {

            TransformerFactory tfactory = TransformerFactory.newInstance();
            Transformer transformer = tfactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.ENCODING, ENCODE_XML);
            transformer.transform(new DOMSource(elementImodeMail),
                new StreamResult(out));

            if (MHH.isDebug()) {
                MHH.debug("i-mode mail XML data:" + toHalf(out.toString()));
            }
            return toHalf(out.toString());

        } finally {
            if (out != null) {
                try {
                    out.close();
                } catch (IOException e) {
                    writeFatalLog(context, FUNCTION_NAME, CLOSE_ERROR);
                }
            }
        }

    }
    //CWK2-0231SI4 追加終了

    /**
     * <p>[概 要] 警報確認詳細情報の XML を作成します。</p>
     * <p>[詳 細] 警報確認詳細情報 xml</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param editBo 配信警報情報パラメータ
     * @param sres 連絡先情報
     * @return String
     * @throws ParserConfigurationException 例外の場合
     * @throws SAXException SAXException例外の場合
     * @throws IOException IOExceptionr例外の場合
     * @throws TransformerException TransformerException例外の場合
     * @throws SQLException SQLException例外の場合
     */
    public String createXmlData(BusinessComponentContext context,
            EditInfoAlarmBO editBo,
            HashMap sres) throws ParserConfigurationException,
            SAXException, IOException, TransformerException, SQLException {

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        DocumentBuilder documentBuilder = dbf.newDocumentBuilder();
        Document plainDocument = documentBuilder.newDocument();

        //CWK2-0086PT2 追加
        String renraksCd = nvl((String)sres.get(RENRAKUS_CD_KEY));

        // <imode> 要素を作成
        Element elementImodeMail = plainDocument.createElement(ELEMENT_IMODE);
        //CWK2-0086PT2 修正開始
        //if (SophiaRenrakuKbnCdConstants.CUSTOMER
        //        != Integer.parseInt((String)sres.get(SophiaContactInfoResBO.RENRAKU_KBN_KEY))) {
        if (SophiaRenrakuKbnCdConstants.CUSTOMER
                != Integer.parseInt((String)sres.get(SophiaContactInfoResBO.RENRAKU_KBN_KEY))
                && RENRAKUS_CD_MAIL.equals(renraksCd)) {
        //CWK2-0086PT2 修正終了
            // <imode_mail> 要素を作成
            Element elementImodeMail2 = plainDocument
                .createElement(ELEMENT_IMODE_MAIL);
            // <anchor_url> 要素を作成
            Element elementDataAnchor = plainDocument
                .createElement(ELEMENT_ANCHOR_URL);
            // <anchor_url> 要素にテキストノードを追加
            String strAnchorURL = getAnchorURL(editBo, sres);
            elementDataAnchor.appendChild(plainDocument
                .createTextNode(strAnchorURL));
            // <imode_mail> 要素に <anchor_url> 要素を追加
            elementImodeMail2.appendChild(elementDataAnchor);
            // <imode> 要素に <imode_mail> 要素を追加
            elementImodeMail.appendChild(elementImodeMail2);
            if (MHH.isDebug()) {
                MHH.debug("<anchor_url>:" + strAnchorURL);
            }
        } else {
            // <imode_mail> 要素を作成
            Element elementImodeMail2 = plainDocument
                .createElement(ELEMENT_IMODE_MAIL);
            // <anchor_url> 要素を作成
            Element elementDataAnchor = plainDocument
                .createElement(ELEMENT_ANCHOR_URL);
            // <anchor_url> 要素にテキストノードを追加
            elementDataAnchor.appendChild(plainDocument.createTextNode(""));
            // <imode_mail> 要素に <anchor_url> 要素を追加
            elementImodeMail2.appendChild(elementDataAnchor);
            // <imode> 要素に <imode_mail> 要素を追加
            elementImodeMail.appendChild(elementImodeMail2);
            if (MHH.isDebug()) {
                MHH.debug("<anchor_url>:");
            }
        }

        // <data_keniki> 要素を作成
        Element elementDataKeniki = plainDocument
            .createElement(ELEMENT_DATA_KENIKI);
        // <data_keniki> 要素にテキストノードを追加
        //CWK2-0030PT2 修正開始
        //String strKeniki = getKeniki(conn, editBo, sres);
        String strKeniki = null;
        if (editBo.getSupportEntryInfo() != null) {
            strKeniki = editBo.getSupportEntryInfo().getEigyoNm();
        }
        if (strKeniki == null) {
            strKeniki = "";
        }
        //CWK2-0030PT2 修正終了
        elementDataKeniki.appendChild(plainDocument
            .createTextNode(strKeniki));
        // <imode_mail> 要素に <data_keniki> 要素を追加
        elementImodeMail.appendChild(elementDataKeniki);
        if (MHH.isDebug()) {
            MHH.debug("<data_keniki>:" + strKeniki);
        }

        // <data_svcenter> 要素を作成
        Element elementDataSvcenter = plainDocument
            .createElement(ELEMENT_DATA_SVCENTER);
        // <data_svcenter> 要素にテキストノードを追加
        //CWK2-0030PT2 修正開始
        //String strSc = getSc(conn, editBo, sres);
        String strSc = null;
        if (editBo.getSupportEntryInfo() != null) {
            strSc = editBo.getSupportEntryInfo().getScNm();
        }
        if (strSc == null) {
            strSc = "";
        }
        //CWK2-0030PT2 修正終了
        elementDataSvcenter.appendChild(plainDocument
            .createTextNode(strSc));
        // <imode_mail> 要素に <data_svcenter> 要素を追加
        elementImodeMail.appendChild(elementDataSvcenter);
        if (MHH.isDebug()) {
            MHH.debug("<data_svcenter>:" + strSc);
        }

        //CWK2-0083PT2 削除開始
        //HashMap hshbill = getBill(conn, editBo, sres);
        //CWK2-0083PT2 削除終了
        // <data_billrank> 要素を作成
        Element elementDataBillRank = plainDocument
            .createElement(ELEMENT_DATA_BILL_RANK);
        // <data_billrank> 要素にテキストノードを追加
        //CWK2-0083PT2 修正開始
        //String strBillRank = MultipurpCodeManager.getMultipurpCode(conn,
        //        MultipurpCodeManager.BILL_RANK,
        //        (String)hshbill.get("A_BLRANK_CD"),
        //        "A_CODE_PROP_NM");
        String strBillRank = null;
        if (editBo.getBlbankCd() != NullValueConstants.INT_NULL) {
            strBillRank = MultipurpCodeManager.getMultipurpCode(conn,
                    MultipurpCodeManager.BILL_RANK,
                    Integer.toString(editBo.getBlbankCd()),
                    "A_CODE_PROP_NM");
        }
        //CWK2-0083PT2 修正終了
        //CW22-0258SI 修正開始
        //if (strBillRank == null) {
        if (strBillRank == null || "　".equals(strBillRank)) {
        //CW22-0258SI 修正開始
            strBillRank = "";
        }
        elementDataBillRank.appendChild(plainDocument
            .createTextNode(strBillRank));
        // <imode_mail> 要素に <data_billrank> 要素を追加
        elementImodeMail.appendChild(elementDataBillRank);
        if (MHH.isDebug()) {
            MHH.debug("<data_billrank>:" + strBillRank);
        }

        // <data_bill> 要素を作成
        Element elementDataBill = plainDocument
            .createElement(ELEMENT_DATA_BILL);
        // <data_bill> 要素にテキストノードを追加
        //CWK2-0083PT2 修正開始
        //String strBillNm = (String)hshbill.get("A_BILL_NM");
        String strBillNm = null;
        if (editBo.getSupportEntryInfo() != null) {
            strBillNm = editBo.getSupportEntryInfo().getBillNm();
        }
        //CWK2-0083PT2 修正終了
        if (strBillNm == null) {
            strBillNm = "";
        }
        elementDataBill.appendChild(plainDocument
            .createTextNode(strBillNm));
        // <imode_mail> 要素に <data_bill> 要素を追加
        elementImodeMail.appendChild(elementDataBill);
        if (MHH.isDebug()) {
            MHH.debug("<data_bill>:" + strBillNm);
        }

        // <data_floor> 要素を作成
        Element elementDataFloor = plainDocument
            .createElement(ELEMENT_DATA_FLOOR);
        // <data_floor> 要素にテキストノードを追加
        String strFloorNm = editBo.getFloorNm();
        if (strFloorNm == null) {
            strFloorNm = "";
        }
        elementDataFloor.appendChild(plainDocument
                .createTextNode(editBo.getFloorNm()));
        // <imode_mail> 要素に <data_floor> 要素を追加
        elementImodeMail.appendChild(elementDataFloor);
        if (MHH.isDebug()) {
            MHH.debug("<data_floor>:" + strFloorNm);
        }

        // <data_billshisan> 要素を作成
        Element elementDataBillshisan = plainDocument
            .createElement(ELEMENT_DATA_BILLSHISAN);
        // <data_billshisan> 要素にテキストノードを追加
        //CWK2-0030PT2 修正開始
        //String strBillKanri = getBillKanri(conn, editBo, sres);
        String strBillKanri = null;
        if (editBo.getSupportEntryInfo() != null) {
            strBillKanri = editBo.getSupportEntryInfo().getSisnkaiBkNm();
        }
        if (strBillKanri == null) {
            strBillKanri = "";
        }
        //CWK2-0030PT2 修正終了
        elementDataBillshisan.appendChild(plainDocument
            .createTextNode(strBillKanri));
        // <imode_mail> 要素に <data_billshisan> 要素を追加
        elementImodeMail.appendChild(elementDataBillshisan);
        if (MHH.isDebug()) {
            MHH.debug("<data_billshisan>:" + strBillKanri);
        }

        // <data_eng> 要素を作成
        Element elementDataEng = plainDocument
            .createElement(ELEMENT_DATA_ENG);
        // <data_eng> 要素にテキストノードを追加
        //CWK2-0030PT2 修正開始
        //String strEng = getEng(conn, (String)hshbill.get("A_ENGINE_FLG"));
        String strEng = null;
        if (editBo.getSupportEntryInfo() != null) {
            strEng = editBo.getSupportEntryInfo().getEngineNm();
        }
        if (strEng == null) {
            strEng = "";
        }
        //CWK2-0030PT2 修正終了
        elementDataEng.appendChild(plainDocument
            .createTextNode(strEng));
        // <imode_mail> 要素に <data_eng> 要素を追加
        elementImodeMail.appendChild(elementDataEng);
        if (MHH.isDebug()) {
            MHH.debug("<data_eng>:" + strEng);
        }

        // <data_sagyo> 要素を作成
        Element elementDataSagyo = plainDocument
            .createElement(ELEMENT_DATA_SAGYO);
        // <data_sagyo> 要素にテキストノードを追加
        //CWK2-0030PT2 修正開始
        //String strSagyo = getSagyo(hshbill);
        String strSagyo = "";
        if (editBo.getSupportEntryInfo() != null) {
            strSagyo = getSagyo(editBo.getSupportEntryInfo().getTokuteiFlg());
        }
        //CWK2-0030PT2 修正終了
        elementDataSagyo.appendChild(plainDocument
            .createTextNode(strSagyo));
        // <imode_mail> 要素に <data_sagyo> 要素を追加
        elementImodeMail.appendChild(elementDataSagyo);
        if (MHH.isDebug()) {
            MHH.debug("<data_sagyo>:" + strSagyo);
        }

        // <data_mkei> 要素を作成
        Element elementDataBillMkei = plainDocument
            .createElement(ELEMENT_DATA_MKEI);
        // <data_mkei> 要素にテキストノードを追加
        String strBillMkei = getBillMkei(editBo.getMbFlg());
        elementDataBillMkei.appendChild(plainDocument
            .createTextNode(strBillMkei));
        // <imode_mail> 要素に <data_mkei> 要素を追加
        elementImodeMail.appendChild(elementDataBillMkei);
        if (MHH.isDebug()) {
            MHH.debug("<data_mkei>:" + strBillMkei);
        }

        // <data_rest> 要素を作成
        Element elementDataRest = plainDocument
            .createElement(ELEMENT_DATA_REST);
        // <data_rest> 要素にテキストノードを追加
        String strRest = getRest(editBo.getResikenFlg());
        elementDataRest.appendChild(plainDocument
            .createTextNode(strRest));
        // <imode_mail> 要素に <data_rest> 要素を追加
        elementImodeMail.appendChild(elementDataRest);
        if (MHH.isDebug()) {
            MHH.debug("<data_rest>:" + strRest);
        }

        //CWK2-0030PT2 削除開始
        //SComEquipDataBO para = new SComEquipDataBO();
        //
        ////CWK2-0018SP 修正開始
        ////para.setSitenCd(Integer.parseInt(editBo.getSitenCd()));
        ////para.setEigyoCd(Integer.parseInt(editBo.getEigyoCd()));
        ////para.setScCd(Integer.parseInt(editBo.getScCd()));
        ////para.setBillId(editBo.getBillId());
        ////para.setFloorCd(Integer.parseInt(editBo.getFloorCd()));
        ////para.setSoutiId(editBo.getSotiId());
        //para.setSitenCd(editBo.getSitenCd());
        //para.setEigyoCd(editBo.getEigyoCd());
        //para.setScCd(editBo.getScCd());
        //para.setBillId(editBo.getBillId());
        //para.setFloorCd(editBo.getFloorCd());
        //para.setSoutiId(editBo.getSotiId());
        ////CWK2-0018SP 修正終了
        //CWK2-0030PT2 削除終了

        //CWK2-0030PT2 修正開始
        //HashMap mapMetubi = getSetubiGoukicnt(conn, para);
        //if (mapMetubi != null) {
        if (editBo.getSupportEntryInfo() != null) {
        //CWK2-0030PT2 修正終了
            // <data_soti1> 要素を作成
            Element elementDataSetubi1 = plainDocument
                .createElement(ELEMENT_DATA_SOTI1);
            // <data_soti1> 要素にテキストノードを追加
            //CWK2-0030PT2 修正開始
            //String strSotiNm1 = (String)mapMetubi.get("SOTINM1");
            String strSotiNm1 = editBo.getSupportEntryInfo().getTaiouSotNm();
            //CWK2-0030PT2 修正終了
            if (strSotiNm1 == null) {
                strSotiNm1 = "";
            }
            elementDataSetubi1.appendChild(plainDocument
                .createTextNode(strSotiNm1));
            // <imode_mail> 要素に <data_soti1> 要素を追加
            elementImodeMail.appendChild(elementDataSetubi1);
            if (MHH.isDebug()) {
                MHH.debug("<data_soti1>:" + strSotiNm1);
            }

            // <data_soti2> 要素を作成
            Element elementDataSetubi2 = plainDocument
                .createElement(ELEMENT_DATA_SOTI2);
            // <data_soti2> 要素にテキストノードを追加
            //CWK2-0030PT2 修正開始
            //String strSotiNm2 = (String)mapMetubi.get("SOTINM2");
            String strSotiNm2 = editBo.getSupportEntryInfo().getSotNm2();
            //CWK2-0030PT2 修正終了
            if (strSotiNm2 == null) {
                strSotiNm2 = "";
            }
            elementDataSetubi2.appendChild(plainDocument
                .createTextNode(strSotiNm2));
            // <imode_mail> 要素に <data_soti2> 要素を追加
            elementImodeMail.appendChild(elementDataSetubi2);
            if (MHH.isDebug()) {
                MHH.debug("<data_soti2>:" + strSotiNm2);
            }

            // <data_goki> 要素を作成
            Element elementDataGoki = plainDocument
                .createElement(ELEMENT_DATA_GOKI);
            // <data_goki> 要素にテキストノードを追加
            //CWK2-0030PT2 修正開始
            //String strGoki = (String)mapMetubi.get("GOKI");
            String strGoki = null;
            if (editBo.getSupportEntryInfo().getGoki() != NullValueConstants.INT_NULL) {
                strGoki = Integer.toString(editBo.getSupportEntryInfo().getGoki());
            }
            //CWK2-0030PT2 修正終了
            if (strGoki == null) {
                strGoki = "";
            }
            elementDataGoki.appendChild(plainDocument
                .createTextNode(strGoki));
            // <imode_mail> 要素に <data_goki> 要素を追加
            elementImodeMail.appendChild(elementDataGoki);
            if (MHH.isDebug()) {
                MHH.debug("<data_goki>:" + strGoki);
            }
        } else {
            // <data_soti1> 要素を作成
            Element elementDataSetubi1 = plainDocument
                .createElement(ELEMENT_DATA_SOTI1);
            // <data_soti1> 要素にテキストノードを追加
            elementDataSetubi1.appendChild(plainDocument
                .createTextNode(""));
            // <imode_mail> 要素に <data_soti1> 要素を追加
            elementImodeMail.appendChild(elementDataSetubi1);
            if (MHH.isDebug()) {
                MHH.debug("<data_soti1>:");
            }

            // <data_soti2> 要素を作成
            Element elementDataSetubi2 = plainDocument
                .createElement(ELEMENT_DATA_SOTI2);
            // <data_soti2> 要素にテキストノードを追加
            elementDataSetubi2.appendChild(plainDocument
                .createTextNode(""));
            // <imode_mail> 要素に <data_soti2> 要素を追加
            elementImodeMail.appendChild(elementDataSetubi2);
            if (MHH.isDebug()) {
                MHH.debug("<data_soti2>:");
            }

            // <data_goki> 要素を作成
            Element elementDataGoki = plainDocument
                .createElement(ELEMENT_DATA_GOKI);
            // <data_goki> 要素にテキストノードを追加
            elementDataGoki.appendChild(plainDocument
                .createTextNode(""));
            // <imode_mail> 要素に <data_goki> 要素を追加
            elementImodeMail.appendChild(elementDataGoki);
            if (MHH.isDebug()) {
                MHH.debug("<data_goki>:");
            }
        }

        // <data_unit> 要素を作成
        Element elementDataUnit = plainDocument
            .createElement(ELEMENT_DATA_UNIT);
        // <data_unit> 要素にテキストノードを追加
        //CWK2-0018SP 修正開始
        //String strUnitSu = editBo.getUnitSu();
        //if (strUnitSu == null
        //        || Integer.parseInt(strUnitSu) == NULLVALUE_SHORT) {
        //    strUnitSu = "";
        //}
        String strUnitSu = null;
        if (editBo.getUnitSu() == NullValueConstants.INT_NULL) {
            strUnitSu = "";
        } else {
            strUnitSu = Integer.toString(editBo.getUnitSu());
        }
        //CWK2-0018SP 修正終了
        elementDataUnit.appendChild(plainDocument
            .createTextNode(strUnitSu));
        // <imode_mail> 要素に <data_unit> 要素を追加
        elementImodeMail.appendChild(elementDataUnit);
        if (MHH.isDebug()) {
            MHH.debug("<data_unit>:" + strUnitSu);
        }

        // <data_setubisisan> 要素を作成
        Element elementDataSetubisisan = plainDocument.createElement(ELEMENT_DATA_SETUBISISAN);
        // <data_setubisisan> 要素にテキストノードを追加
        //CWK2-0030PT2 修正開始
        //String strSetubiKanri = getSetubiKanri(conn, editBo, sres);
        String strSetubiKanri = null;
        if (editBo.getSupportEntryInfo() != null) {
            strSetubiKanri = editBo.getSupportEntryInfo().getSisnkaiTaNm();
        }
        if (strSetubiKanri == null) {
            strSetubiKanri = "";
        }
        //CWK2-0030PT2 修正終了
        elementDataSetubisisan.appendChild(plainDocument
            .createTextNode(strSetubiKanri));
        // <imode_mail> 要素に <data_setubisisan> 要素を追加
        elementImodeMail.appendChild(elementDataSetubisisan);
        if (MHH.isDebug()) {
            MHH.debug("<data_setubisisan>:" + strSetubiKanri);
        }

        // <data_sisankanri> 要素を作成
        Element elementDataSisanKanri = plainDocument
            .createElement(ELEMENT_DATA_SISANKANRI);
        // <data_sisankanri> 要素にテキストノードを追加
        //CWK2-0030PT2 修正開始
        //String strSisanKanri = getSisanKanri(conn, editBo, sres);
        String strSisanKanri = null;
        if (editBo.getSupportEntryInfo() != null) {
            strSisanKanri = editBo.getSupportEntryInfo().getSisnjgshNm();
        }
        if (strSisanKanri == null) {
            strSisanKanri = "";
        }
        //CWK2-0030PT2 修正終了
        elementDataSisanKanri.appendChild(plainDocument
            .createTextNode(strSisanKanri));
        // <imode_mail> 要素に <data_sisankanri> 要素を追加
        elementImodeMail.appendChild(elementDataSisanKanri);
        if (MHH.isDebug()) {
            MHH.debug("<data_sisankanri>:" + strSisanKanri);
        }

        // <data_setubist1> 要素を作成
        Element elementDataSetubiSt1 = plainDocument
            .createElement(ELEMENT_DATA_SETUBIST1);
        // <data_setubist1> 要素にテキストノードを追加
        String strTest = getTest(editBo);
        elementDataSetubiSt1.appendChild(plainDocument
            .createTextNode(strTest));
        // <imode_mail> 要素に <data_setubist1> 要素を追加
        elementImodeMail.appendChild(elementDataSetubiSt1);
        if (MHH.isDebug()) {
            MHH.debug("<data_setubist1>:" + strTest);
        }

        // <data_setubist2> 要素を作成
        Element elementDataSetubiSt2 = plainDocument
            .createElement(ELEMENT_DATA_SETUBIST2);
        // <data_setubist2> 要素にテキストノードを追加
        //CWK2-0018SP 修正開始
        //String strSinsetu = getSinsetu(conn, editBo, sres);
        String strSinsetu = null;
        if (editBo.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
            strSinsetu = Integer.toString(editBo.getSinsetuFlg());
        } else {
            strSinsetu = "";
        }
        //CWK2-0018SP 修正修正
        elementDataSetubiSt2.appendChild(plainDocument
            .createTextNode(strSinsetu));
        // <imode_mail> 要素に <data_setubist2> 要素を追加
        elementImodeMail.appendChild(elementDataSetubiSt2);
        if (MHH.isDebug()) {
            MHH.debug("<data_setubist2>:" + strSinsetu);
        }

        // <data_setubist3> 要素を作成
        Element elementDataSetubiSt3 = plainDocument
            .createElement(ELEMENT_DATA_SETUBIST3);
        // <data_setubist3> 要素にテキストノードを追加
        String strKeihoMskc = getKeihoMskc(editBo);
        elementDataSetubiSt3.appendChild(plainDocument
            .createTextNode(strKeihoMskc));
        // <imode_mail> 要素に <data_setubist3> 要素を追加
        elementImodeMail.appendChild(elementDataSetubiSt3);
        if (MHH.isDebug()) {
            MHH.debug("<data_setubist3>:" + strKeihoMskc);
        }

        // <data_setubist4> 要素を作成
        Element elementDataSetubiSt4 = plainDocument
            .createElement(ELEMENT_DATA_SETUBIST4);
        // <data_setubist4> 要素にテキストノードを追加
        String strTidenMsk = getTidenMsk(editBo);
        elementDataSetubiSt4.appendChild(plainDocument
            .createTextNode(strTidenMsk));
        // <imode_mail> 要素に <data_setubist4> 要素を追加
        elementImodeMail.appendChild(elementDataSetubiSt4);
        if (MHH.isDebug()) {
            MHH.debug("<data_setubist4>:" + strTidenMsk);
        }

        // <data_keihost> 要素を作成
        Element elementDataKeihoSt = plainDocument
            .createElement(ELEMENT_DATA_KEIHOST);
        // <data_keihost> 要素にテキストノードを追加
        String strKeihousbtNm = editBo.getKeihousbtNm();
        if (strKeihousbtNm == null) {
            strKeihousbtNm = "";
        }
        elementDataKeihoSt.appendChild(plainDocument
            .createTextNode(strKeihousbtNm));
        // <imode_mail> 要素に <data_keihost> 要素を追加
        elementImodeMail.appendChild(elementDataKeihoSt);
        if (MHH.isDebug()) {
            MHH.debug("<data_keihost>:" + strKeihousbtNm);
        }

        // <data_kyouyu> 要素を作成
        Element elementDataKyouyu = plainDocument
            .createElement(ELEMENT_DATA_KYOUYU);
        // <data_kyouyu> 要素にテキストノードを追加
        String strKyoyu = getKyoyu(editBo);
        elementDataKyouyu.appendChild(plainDocument
            .createTextNode(strKyoyu));
        // <imode_mail> 要素に <data_kyouyu> 要素を追加
        elementImodeMail.appendChild(elementDataKyouyu);
        if (MHH.isDebug()) {
            MHH.debug("<data_kyouyu>:" + strKyoyu);
        }

        // <data_hafuflg> 要素を作成
        Element elementDataHafuFlg = plainDocument
            .createElement(ELEMENT_DATA_HAFUFLG);
        // <data_hafuflg> 要素にテキストノードを追加
        String strHafuFlg = getHafuFlg(editBo);
        elementDataHafuFlg.appendChild(plainDocument
            .createTextNode(strHafuFlg));
        // <imode_mail> 要素に <data_hafuflg> 要素を追加
        elementImodeMail.appendChild(elementDataHafuFlg);
        if (MHH.isDebug()) {
            MHH.debug("<data_hafuflg>:" + strHafuFlg);
        }

        // <data_keiho> 要素を作成
        Element elementDataTaibun = plainDocument
            .createElement(ELEMENT_DATA_KEIHO);
        // <data_keiho> 要素にテキストノードを追加
        String strKeiho = editBo.getKeihouNm();
        //CWK2-0030PT2 追加開始
        if (strKeiho == null) {
            strKeiho = "";
        }
        //CWK2-0030PT2 追加終了
        elementDataTaibun.appendChild(plainDocument
            .createTextNode(strKeiho));
        // <imode_mail> 要素に <data_keiho> 要素を追加
        elementImodeMail.appendChild(elementDataTaibun);
        if (MHH.isDebug()) {
            MHH.debug("<data_keiho>:" + strKeiho);
        }

        //v2_2-25 修正開始
        //SimpleDateFormat format = new SimpleDateFormat("MM/dd HH:mm");
        //v2_2-25 修正終了

        //CWK2-0018SP 修正開始
        //if (isNumeric(editBo.getHeHuFlg())) {
        //    if (HeHuFlgConstants.GENERATING == Integer.parseInt(editBo.getHeHuFlg())) {
        if (HeHuFlgConstants.GENERATING == editBo.getHeHuFlg()) {
        //CWK2-0018SP 修正終了
            // 発生警報の場合
            if (MHH.isDebug()) {
                MHH.debug("発生警報:");
            }
            // <data_hadt> 要素を作成
            Element elementDataHadt = plainDocument
                .createElement(ELEMENT_DATA_HADT);
            // <data_hadt> 要素にテキストノードを追加
            //v2_2-25 修正開始
            //elementDataHadt.appendChild(plainDocument
            //    .createTextNode(format.format(editBo.getTime())));
            elementDataHadt.appendChild(plainDocument
                    .createTextNode(formatHeHuTime(editBo.getTime())));
            //v2_2-25 修正終了
            // <imode_mail> 要素に <data_hadt> 要素を追加
            elementImodeMail.appendChild(elementDataHadt);

            // <data_fudt> 要素を作成
            Element elementDataFudt = plainDocument
                .createElement(ELEMENT_DATA_FUDT);
            // <data_hadt> 要素にテキストノードを追加
            elementDataFudt.appendChild(plainDocument
                .createTextNode(""));
            // <imode_mail> 要素に <data_fudt> 要素を追加
            elementImodeMail.appendChild(elementDataFudt);
        } else {
            // 復旧警報の場合
            if (MHH.isDebug()) {
                MHH.debug("復旧警報:");
            }
            // <data_hadt> 要素を作成
            Element elementDataHadt = plainDocument
                .createElement(ELEMENT_DATA_HADT);
            Timestamp haDt = getHaDt(conn, editBo.getHAKeihoId());
            if (haDt != null) {
                // <data_hadt> 要素にテキストノードを追加
                //v2_2-25 修正開始
                //elementDataHadt.appendChild(plainDocument
                //    .createTextNode(format.format(haDt)));
                elementDataHadt.appendChild(plainDocument
                        .createTextNode(formatHeHuTime(haDt)));
                //v2_2-25 修正終了
            } else {
                // <data_hadt> 要素にテキストノードを追加
                elementDataHadt.appendChild(plainDocument
                    .createTextNode(""));
            }
            // <imode_mail> 要素に <data_hadt> 要素を追加
            elementImodeMail.appendChild(elementDataHadt);

            // <data_fudt> 要素を作成
            Element elementDataFudt = plainDocument
                .createElement(ELEMENT_DATA_FUDT);
            // <data_hadt> 要素にテキストノードを追加
            //v2_2-25 修正開始
            //elementDataFudt.appendChild(plainDocument
            //    .createTextNode(format.format(editBo.getTime())));
            elementDataFudt.appendChild(plainDocument
                    .createTextNode(formatHeHuTime(editBo.getTime())));
            //v2_2-25 修正終了
            // <imode_mail> 要素に <data_fudt> 要素を追加
            elementImodeMail.appendChild(elementDataFudt);
        }
        //CWK2-0018SP 削除開始
        //} else {
        //    if (MHH.isDebug()) {
        //        MHH.debug("発生・復旧警報以外:");
        //    }
        //    // <data_hadt> 要素を作成
        //    Element elementDataHadt = plainDocument
        //        .createElement(ELEMENT_DATA_HADT);
        //    // <data_hadt> 要素にテキストノードを追加
        //    elementDataHadt.appendChild(plainDocument
        //        .createTextNode(""));
        //    // <imode_mail> 要素に <data_hadt> 要素を追加
        //    elementImodeMail.appendChild(elementDataHadt);
        //
        //    // <data_fudt> 要素を作成
        //    Element elementDataFudt = plainDocument
        //        .createElement(ELEMENT_DATA_FUDT);
        //    // <data_hadt> 要素にテキストノードを追加
        //    elementDataFudt.appendChild(plainDocument
        //        .createTextNode(""));
        //    // <imode_mail> 要素に <data_fudt> 要素を追加
        //    elementImodeMail.appendChild(elementDataFudt);
        //}
        //CWK2-0018SP 削除終了

        // メールタイプを取得する
        int iMailType = getMailType(editBo);
        if (MHH.isDebug()) {
            MHH.debug("メールタイプ:" + iMailType);
        }

        // メールタイプ別レイアウト設定
        if (iMailType == MAIL_TYPE_TEIDEN
                || iMailType == MAIL_TYPE_KOSHO) {
            // 停電、故障の場合の出力設定
            ArrayList lstKeisoku = editBo.getListKeisoku();
            for (int i = 0; i < lstKeisoku.size(); i++) {
                // 計測情報
                MeasValAlarmInfoBO measValAlarmInfoBO = (MeasValAlarmInfoBO)lstKeisoku.get(i);

                // <data_keisoku> 要素を作成
                Element elementDataKeisoku = plainDocument.createElement(ELEMENT_DATA_KEISOKU);

                // <naiyo> 要素を作成
                Element elementNaiyo = plainDocument.createElement(ELEMENT_DATA_NAIYO);
                // <naiyo> 要素にテキストノードを追加
                String strNaiyo = measValAlarmInfoBO.getKeisokuNm().toString();
                elementNaiyo.appendChild(plainDocument.createTextNode(strNaiyo));
                // <data_keisoku> 要素に <naiyo> 要素を追加
                elementDataKeisoku.appendChild(elementNaiyo);

                // <fugo> 要素を作成
                Element elementFugo = plainDocument.createElement(ELEMENT_DATA_FUGO);
                // <fugo> 要素にテキストノードを追加
                String strFugo = measValAlarmInfoBO.getKyokusei().toString();
                elementFugo.appendChild(plainDocument.createTextNode(strFugo));
                // <data_keisoku> 要素に <fugo> 要素を追加
                elementDataKeisoku.appendChild(elementFugo);

                // <value> 要素を作成
                Element elementKeisokuValue = plainDocument.createElement(ELEMENT_DATA_VALUE);
                // <value> 要素にテキストノードを追加
                String strValue = null;
                if (editBo.getSnmpFlg()) {
                    //CW22-292SI 修正開始
                    //strValue = measValAlarmInfoBO.getKeisoku().toString();
                    String strTani = measValAlarmInfoBO.getKeisokutaniNm().toString();
                    if (strTani != null && "H".equals(strTani)) {
                        //単位が「分」で設定されているので、単位を「時間」に変換する。
                        if (measValAlarmInfoBO.getKeisoku() != Keisoku.NULL) {
                            // 故障管理ID:0001579 変更開始
                            // strValue = formatTime(Integer.parseInt(measValAlarmInfoBO.getKeisoku().toString()));
                            try {
                                strValue = formatTime(Integer.parseInt(measValAlarmInfoBO.getKeisoku().toString()));
                            } catch (NumberFormatException nfe) {
                                // 小数点の計測値が設定されている場合
                                strValue = measValAlarmInfoBO.getKeisoku().toString();
                            }
                            // 故障管理ID:0001579 変更終了
                        }
                    } else {
                        strValue = measValAlarmInfoBO.getKeisoku().toString();
                    }
                    //CW22-292SI 修正終了
                } else {
                    //CW22-292SI 修正開始
                    //strValue = formatKeisoku(measValAlarmInfoBO.getKeisoku().toString());
                    String strTani = measValAlarmInfoBO.getKeisokutaniNm().toString();
                    if (strTani != null && "H".equals(strTani)) {
                        //単位が「分」で設定されているので、単位を「時間」に変換する。
                        if (measValAlarmInfoBO.getKeisoku() != Keisoku.NULL) {
                            // 故障管理ID:0001579 変更開始
                            // strValue = formatTime(Integer.parseInt(measValAlarmInfoBO.getKeisoku().toString()));
                            try {
                                strValue = formatTime(Integer.parseInt(measValAlarmInfoBO.getKeisoku().toString()));
                            } catch (NumberFormatException nfe) {
                                // 小数点の計測値が設定されている場合
                                strValue = formatKeisoku(measValAlarmInfoBO.getKeisoku().toString());
                            }
                            // 故障管理ID:0001579 変更終了
                        }
                    } else {
                        strValue = formatKeisoku(measValAlarmInfoBO.getKeisoku().toString());
                    }
                    //CW22-292SI 修正終了
                }
                if (strValue == null) {
                    strValue = "";
                }
                //CW22-291SI 削除開始
                //// 半角スペース埋め
                //for (int k = strValue.length(); k < 8; k++) {
                //    strValue = SPACE + strValue;
                //}
                //CW22-291SI 削除終了
                elementKeisokuValue.appendChild(plainDocument.createTextNode(strValue));
                // <data_keisoku> 要素に <value> 要素を追加
                elementDataKeisoku.appendChild(elementKeisokuValue);

                // <tani> 要素を作成
                Element elementKeisokuTani = plainDocument.createElement(ELEMENT_DATA_TANI);
                // <tani> 要素にテキストノードを追加
                String strTani = measValAlarmInfoBO.getKeisokutaniNm().toString();
                elementKeisokuTani.appendChild(plainDocument.createTextNode(strTani));
                // <data_keisoku> 要素に <tani> 要素を追加
                elementDataKeisoku.appendChild(elementKeisokuTani);

                // <imode> 要素に <data_keisoku> 要素を追加
                elementImodeMail.appendChild(elementDataKeisoku);

                if (MHH.isDebug()) {
                    MHH.debug("<data_keisoku>(" + i + ")");
                    MHH.debug("<naiyo>:" + strNaiyo);
                    MHH.debug("<fugo>:" + strFugo);
                    MHH.debug("<value>:" + strValue);
                    MHH.debug("<tani>:" + strTani);
                }
            }
        }
        if (iMailType == MAIL_TYPE_SHIKII_KEISOKU) {
            // 計測閾値
            // <data_keisoku> 要素を作成
            Element elementDataKeisoku = plainDocument.createElement(ELEMENT_DATA_KEISOKU);

            // <naiyo> 要素を作成
            Element elementNaiyo = plainDocument.createElement(ELEMENT_DATA_NAIYO);
            // <naiyo> 要素にテキストノードを追加
            String strNaiyo = "計測値";
            elementNaiyo.appendChild(plainDocument.createTextNode(strNaiyo));
            // <data_keisoku> 要素に <naiyo> 要素を追加
            elementDataKeisoku.appendChild(elementNaiyo);

            // <fugo> 要素を作成
            Element elementFugo = plainDocument.createElement(ELEMENT_DATA_FUGO);
            // <fugo> 要素にテキストノードを追加
            String strFugo = editBo.getKyokusei();
            elementFugo.appendChild(plainDocument.createTextNode(strFugo));
            // <data_keisoku> 要素に <fugo> 要素を追加
            elementDataKeisoku.appendChild(elementFugo);

            // <value> 要素を作成
            Element elementKeisokuValue = plainDocument.createElement(ELEMENT_DATA_VALUE);
            // <value> 要素にテキストノードを追加
            String strValue = null;
            if (editBo.getSnmpFlg()) {
                strValue = editBo.getKeisoku();
            } else {
                strValue = formatKeisoku(editBo.getKeisoku());
            }
            if (strValue == null) {
                strValue = "";
            }
            //CW22-0291SI 削除開始
            // 半角スペース埋め
            //for (int k = strValue.length(); k < 8; k++) {
            //    strValue = SPACE + strValue;
            //}
            //CW22-0291SI 削除終了
            elementKeisokuValue.appendChild(plainDocument.createTextNode(strValue));
            // <data_keisoku> 要素に <value> 要素を追加
            elementDataKeisoku.appendChild(elementKeisokuValue);

            // <tani> 要素を作成
            Element elementKeisokuTani = plainDocument.createElement(ELEMENT_DATA_TANI);
            // <tani> 要素にテキストノードを追加
            String strTani = editBo.getKeisokutaniNm();
            elementKeisokuTani.appendChild(plainDocument.createTextNode(strTani));
            // <data_keisoku> 要素に <tani> 要素を追加
            elementDataKeisoku.appendChild(elementKeisokuTani);

            // <imode> 要素に <data_keisoku> 要素を追加
            elementImodeMail.appendChild(elementDataKeisoku);

            if (MHH.isDebug()) {
                MHH.debug("<data_keisoku>");
                MHH.debug("<naiyo>:" + strNaiyo);
                MHH.debug("<fugo>:" + strFugo);
                MHH.debug("<value>:" + strValue);
                MHH.debug("<tani>:" + strTani);
            }
            //故障管理ID:0000313 追加開始
            //<data_keisoku> 要素を作成
            Element elementDataKeisoku2 = plainDocument.createElement(ELEMENT_DATA_KEISOKU);

            // <naiyo> 要素を作成
            Element elementNaiyo2 = plainDocument.createElement(ELEMENT_DATA_NAIYO);
            // <naiyo> 要素にテキストノードを追加
            String strNaiyo2 = "設定値";
            elementNaiyo2.appendChild(plainDocument.createTextNode(strNaiyo2));
            // <data_keisoku> 要素に <naiyo> 要素を追加
            elementDataKeisoku2.appendChild(elementNaiyo2);

            // <fugo> 要素を作成
            Element elementFugo2 = plainDocument.createElement(ELEMENT_DATA_FUGO);
            // <fugo> 要素にテキストノードを追加
            String strFugo2 = editBo.getKyokusei();
            elementFugo2.appendChild(plainDocument.createTextNode(strFugo2));
            // <data_keisoku> 要素に <fugo> 要素を追加
            elementDataKeisoku2.appendChild(elementFugo2);

            // <value> 要素を作成
            Element elementKeisokuValue2 = plainDocument.createElement(ELEMENT_DATA_VALUE);
            // <value> 要素にテキストノードを追加
            String sikiValue = null;
            if (editBo.getSnmpFlg()) {
                sikiValue = editBo.getSikiValue();
            } else {
                sikiValue = formatKeisoku(editBo.getSikiValue());
            }
            if (sikiValue == null) {
                sikiValue = "";
            }
            elementKeisokuValue2.appendChild(plainDocument.createTextNode(sikiValue));
            // <data_keisoku> 要素に <value> 要素を追加
            elementDataKeisoku2.appendChild(elementKeisokuValue2);

            // <tani> 要素を作成
            Element elementKeisokuTani2 = plainDocument.createElement(ELEMENT_DATA_TANI);
            // <tani> 要素にテキストノードを追加
            String strTani2 = editBo.getKeisokutaniNm();
            elementKeisokuTani2.appendChild(plainDocument.createTextNode(strTani2));
            // <data_keisoku> 要素に <tani> 要素を追加
            elementDataKeisoku2.appendChild(elementKeisokuTani2);

            // <imode> 要素に <data_keisoku> 要素を追加
            elementImodeMail.appendChild(elementDataKeisoku2);

            if (MHH.isDebug()) {
                MHH.debug("<data_keisoku>");
                MHH.debug("<naiyo>:" + strNaiyo2);
                MHH.debug("<fugo>:" + strFugo2);
                MHH.debug("<value>:" + sikiValue);
                MHH.debug("<tani>:" + strTani2);
            }
            //故障管理ID:0000313 追加終了
        }
        if (iMailType == MAIL_TYPE_SHIKII_TIME) {
            String strValue = null;

            // 時間閾値1
            strValue = formatTime(editBo.getTm1Value());
            if (strValue.length() != 0) {
                // <data_keisoku> 要素を作成
                Element elementDataKeisoku = plainDocument.createElement(ELEMENT_DATA_KEISOKU);

                // <naiyo> 要素を作成
                Element elementNaiyo = plainDocument.createElement(ELEMENT_DATA_NAIYO);
                // <naiyo> 要素にテキストノードを追加
                //故障管理ID:0000313 修正行
                //String strNaiyo = "計測値";
                String strNaiyo = "設定値1";
                elementNaiyo.appendChild(plainDocument.createTextNode(strNaiyo));
                // <data_keisoku> 要素に <naiyo> 要素を追加
                elementDataKeisoku.appendChild(elementNaiyo);

                // <fugo> 要素を作成
                Element elementFugo = plainDocument.createElement(ELEMENT_DATA_FUGO);
                // <fugo> 要素にテキストノードを追加
                String strFugo = SPACE;
                elementFugo.appendChild(plainDocument.createTextNode(strFugo));
                // <data_keisoku> 要素に <fugo> 要素を追加
                elementDataKeisoku.appendChild(elementFugo);

                // <value> 要素を作成
                Element elementKeisokuValue = plainDocument.createElement(ELEMENT_DATA_VALUE);
                // <value> 要素にテキストノードを追加
                elementKeisokuValue.appendChild(plainDocument.createTextNode(strValue));
                // <data_keisoku> 要素に <value> 要素を追加
                elementDataKeisoku.appendChild(elementKeisokuValue);

                // <tani> 要素を作成
                Element elementKeisokuTani = plainDocument.createElement(ELEMENT_DATA_TANI);
                // <tani> 要素にテキストノードを追加
                //故障管理ID:0000313 修正行
                //String strTani = " Ｈ";
                String strTani = "Ｈ";
                elementKeisokuTani.appendChild(plainDocument.createTextNode(strTani));
                // <data_keisoku> 要素に <tani> 要素を追加
                elementDataKeisoku.appendChild(elementKeisokuTani);

                // <imode> 要素に <data_keisoku> 要素を追加
                elementImodeMail.appendChild(elementDataKeisoku);

                if (MHH.isDebug()) {
                    MHH.debug("<data_keisoku>");
                    MHH.debug("<naiyo>:" + strNaiyo);
                    MHH.debug("<fugo>:" + strFugo);
                    MHH.debug("<value>:" + strValue);
                    MHH.debug("<tani>:" + strTani);
                }
            }

            // 時間閾値2
            strValue = formatTime(editBo.getTm2Value());
            if (strValue.length() != 0) {
                // <data_keisoku> 要素を作成
                Element elementDataKeisoku = plainDocument.createElement(ELEMENT_DATA_KEISOKU);

                // <naiyo> 要素を作成
                Element elementNaiyo = plainDocument.createElement(ELEMENT_DATA_NAIYO);
                // <naiyo> 要素にテキストノードを追加
                //故障管理ID:0000313 修正行
                //String strNaiyo = "設定値";
                String strNaiyo = "設定値2";
                elementNaiyo.appendChild(plainDocument.createTextNode(strNaiyo));
                // <data_keisoku> 要素に <naiyo> 要素を追加
                elementDataKeisoku.appendChild(elementNaiyo);

                // <fugo> 要素を作成
                Element elementFugo = plainDocument.createElement(ELEMENT_DATA_FUGO);
                // <fugo> 要素にテキストノードを追加
                String strFugo = SPACE;
                elementFugo.appendChild(plainDocument.createTextNode(strFugo));
                // <data_keisoku> 要素に <fugo> 要素を追加
                elementDataKeisoku.appendChild(elementFugo);

                // <value> 要素を作成
                Element elementKeisokuValue = plainDocument.createElement(ELEMENT_DATA_VALUE);
                // <value> 要素にテキストノードを追加
                elementKeisokuValue.appendChild(plainDocument.createTextNode(strValue));
                // <data_keisoku> 要素に <value> 要素を追加
                elementDataKeisoku.appendChild(elementKeisokuValue);

                // <tani> 要素を作成
                Element elementKeisokuTani = plainDocument.createElement(ELEMENT_DATA_TANI);
                // <tani> 要素にテキストノードを追加
                //故障管理ID:0000313 修正行
                //String strTani = " Ｈ";
                String strTani = "Ｈ";
                elementKeisokuTani.appendChild(plainDocument.createTextNode(strTani));
                // <data_keisoku> 要素に <tani> 要素を追加
                elementDataKeisoku.appendChild(elementKeisokuTani);

                // <imode> 要素に <data_keisoku> 要素を追加
                elementImodeMail.appendChild(elementDataKeisoku);

                if (MHH.isDebug()) {
                    MHH.debug("<data_keisoku>");
                    MHH.debug("<naiyo>:" + strNaiyo);
                    MHH.debug("<fugo>:" + strFugo);
                    MHH.debug("<value>:" + strValue);
                    MHH.debug("<tani>:" + strTani);
                }
            }
        }

        //v2_2-25 追加開始
        // <sitecCd> 要素を作成
        Element elementDataSitecCd = plainDocument
            .createElement(ELEMENT_SHITEN_CD);

        // <sitenCd> 要素にテキストノードを追加
        // エリアＣＤ(支店CD)は必ず設定されているので、NULLチェックは行わない。
        String strSitenCd = String.valueOf(editBo.getSitenCd());

        if (strSitenCd.length() < 2) {
            // 半角スペース埋め
            for (int k = strSitenCd.length(); k < 2; k++) {
                strSitenCd = "0" + strSitenCd;
            }
        }
        elementDataSitecCd.appendChild(plainDocument
            .createTextNode(strSitenCd));

        // <imode_mail> 要素に <sitenCd> 要素を追加
        elementImodeMail.appendChild(elementDataSitecCd);
        if (MHH.isDebug()) {
            MHH.debug("<sitenCd>:" + strSitenCd);
        }

        // <eigyoCd> 要素を作成
        Element elementDataEigyoCd = plainDocument
            .createElement(ELEMENT_EIGYO_CD);

        // <eigyoCd> 要素にテキストノードを追加
        // 県域ＣＤは必ず設定されているので、NULLチェックは行わない。
        String strEigyoCd = String.valueOf(editBo.getEigyoCd());

        if (strEigyoCd.length() < 3) {
            // 半角スペース埋め
            for (int k = strEigyoCd.length(); k < 3; k++) {
                strEigyoCd = "0" + strEigyoCd;
            }
        }
        elementDataEigyoCd.appendChild(plainDocument
            .createTextNode(strEigyoCd));

        // <imode_mail> 要素に <eigyoCd> 要素を追加
        elementImodeMail.appendChild(elementDataEigyoCd);
        if (MHH.isDebug()) {
            MHH.debug("<eigyoCd>:" + strEigyoCd);
        }

        // <scCd> 要素を作成
        Element elementDataScCd = plainDocument
            .createElement(ELEMENT_SC_CD);

        // <scCd> 要素にテキストノードを追加
        // サービスセンタＣＤは必ず設定されているので、NULLチェックは行わない。
        String strScCd = String.valueOf(editBo.getScCd());

        if (strScCd.length() < 3) {
            // 半角スペース埋め
            for (int k = strScCd.length(); k < 3; k++) {
                strScCd = "0" + strScCd;
            }
        }
        elementDataScCd.appendChild(plainDocument
            .createTextNode(strScCd));

        // <imode_mail> 要素に <scCd> 要素を追加
        elementImodeMail.appendChild(elementDataScCd);
        if (MHH.isDebug()) {
            MHH.debug("<scCd>:" + strScCd);
        }
        //v2_2-25 追加終了

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {

            TransformerFactory tfactory = TransformerFactory.newInstance();
            Transformer transformer = tfactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.ENCODING, ENCODE_XML);
            transformer.transform(new DOMSource(elementImodeMail),
                new StreamResult(out));
            // CWK2-0086PT2 修正開始
            //return out.toString();
            return toHalf(out.toString());
            // CWK2-0086PT2 修正終了

        } finally {
            if (out != null) {
                try {
                    out.close();
                } catch (IOException e) {
                    //CWK2-0089 SI3 リソース改善 追加
                    writeFatalLog(context, FUNCTION_NAME, CLOSE_ERROR);
                }
            }
        }
    }

    /**
     * <p>[概 要] コントロールファイルを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param editBo ビジネスオブジェクトBO
     * @param sres 電文
     * @param strFileNm ファイル名
     * @return byte[]
     * @throws SQLException SQLエラーが発生した場合
     */
    //CWK2-0257PT 修正開始
    //private byte[] getControlFile(BusinessComponentContext context,
    //        EditInfoAlarmBO editBo,
    //        HashMap sres) throws SQLException {
    private byte[] getControlFile(BusinessComponentContext context,
            EditInfoAlarmBO editBo,
            HashMap sres,
            String strFileNm) throws SQLException {
    //CWK2-0257PT 修正終了

        // コントロールファイル内容です。
        StringBuffer sendFile = new StringBuffer();
        // 送信するFAX番号です。
        sendFile.append("FAXNO=" + sres.get(SophiaContactInfoResBO.FAX_KEY).toString() + nr);

        // 送信するドキュメントです。（複数ファイルはカンマ区切り）
        // 添付ファイルがある場合設定します。
        //CWK2-0257PT 修正開始
        //if (tempFileName != null && tempFileName.size() > 0) {
        //    // 送信ファイル内容テキストエリアに設定します。
        //    StringBuffer sbFilename = new StringBuffer();
        //    for (int i = 0; i < tempFileName.size(); i++) {
        //        if (i > 0) {
        //            sbFilename.append(",");
        //        }
        //        sbFilename.append((String)tempFileName.get(i));
        //    }
        //    // ファイル名を設定します。
        //    sendFile.append("DOCS=" + sbFilename + nr);
        //} else {
        //    // ない場合は空白を設定します。
        //    sendFile.append("DOCS=" + nr);
        //}
        if (strFileNm != null) {
            // ファイル名を設定します。
            sendFile.append("DOCS=" + strFileNm + FILE_EXTENSION + nr);
        } else {
            // ない場合は空白を設定します。
            sendFile.append("DOCS=" + nr);
        }
        //CWK2-0257PT 修正終了

        // 処理後のWindowsファイルの扱いを設定します。 ※コントロールファイルは常に削除
        sendFile.append("DONEDOC=" + DONEDOC_NOTHING + nr);
        // 件名（最大文字数は47バイト）
        // 件名を設定します。
        // 「警報種別名称」＋「発生●／復旧○」、
        // 「ビル名」＋「半角スペース」＋「警報内容」
        String strKenmei = "";
        String mark = "";
        //CWK2-0018SP 修正
        //if (editBo.getHeHuFlg().equals("1")) {
        if (editBo.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
             mark = "●";
        } else {
             mark = "○";
        }

        //CWK2-0030PT2 修正開始
        //// コネクションの取得
        //DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        //
        //strKenmei = editBo.getKeihousbtNm()
        //    + mark
        //    + (String)((getBill(conn,
        //                        editBo,
        //                        sres)).get("A_BILL_NM"))
        //    + " "
        //    + editBo.getKeihouNm();
        if (editBo.getSupportEntryInfo() != null) {
            strKenmei = editBo.getKeihousbtNm()
                + mark
                + editBo.getSupportEntryInfo().getBillNm()
                + " "
                + editBo.getKeihouNm();
        } else {
            strKenmei = editBo.getKeihousbtNm()
                + mark
                + " "
                + editBo.getKeihouNm();
        }
        //CWK2-0030PT2 修正終了

        sendFile.append("TITLE=" + strKenmei.trim() + nr);
        // カバーシートの種類を設定します(1：日本語（3：FAXSPOOLの登録カバーシート）)
        sendFile.append("CVR_TYPE=" + CVR_TYPE_JAPAN + nr);
        // 日本語または英語のカバーシートのみを送付する場合のモードを設定します（0：ノーマル）
        sendFile.append("CVR_MODE=" + CVR_MODE_NOMAL + nr);
        // 送信者の名前を設定します
        sendFile.append("SND_NAME=" + getFaxSendName() + nr);
        // 送信者の会社名を設定します
        sendFile.append("SND_COMPANY=" + getFaxSendCompany() + nr);
        // 送信者の部署名を設定します
        sendFile.append("SND_SECTION=" + getFaxSendSection() + nr);
        // 受信者の名前を設定します
        sendFile.append("RCV_NAME=" + sres.get(SophiaContactInfoResBO.TANTO_NM_KEY).toString() + nr);
        // 受信者の会社名を設定します
        sendFile.append("RCV_COMPANY=" + sres.get(SophiaContactInfoResBO.KAISYA_NM_KEY).toString() + nr);
        // メッセージを設定します
        sendFile.append("CVR_MESSAGE=" + nr);

        return  sendFile.toString().getBytes();
    }

    /**
     * <p>[概 要] コントロールファイルを共有ディレクトリに格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param editBo 配信警報情報パラメータ
     * @param sres 連絡先情報
     * @param strFileNm ファイル名
     * @throws IOException 処理中にエラーが発生した場合
     * @throws SQLException SQLエラーが発生した場合
     */
    //CWK2-0257PT 修正開始
    //public void putSendfile(BusinessComponentContext context,
    //        EditInfoAlarmBO editBo,
    //        HashMap sres) throws IOException, SQLException {
    public void putSendfile(BusinessComponentContext context,
            EditInfoAlarmBO editBo,
            HashMap sres,
            String strFileNm) throws IOException, SQLException {
    //CWK2-0257PT 修正終了

        //CWK2-0089 SI3 リソース改善 修正開始
        //// コントロールファイル実態です。
        //byte[] sendFile = null;
        //// 出力ファイル名です。
        //String sendFileName = null;
        //
        //// 時間をファイル名に設定します。
        //SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd'_'HHmmss");
        //String filename = sdf.format(new Date());
        //
        //tempFileName.add(filename + FILE_EXTENSION);
        //
        //// コントロールファイルを取得します。
        //sendFile = getControlFile(context, editBo, sres);
        //
        //// ファイル名を設定します。
        //sendFileName = getSendfilePath() + filename + CONTROLFILE_EXTENSION;
        //// ファイル内容です。
        //ByteArrayInputStream fis = new ByteArrayInputStream(sendFile);
        //// 出力内容です。
        //FileOutputStream fos = new FileOutputStream(sendFileName);
        //
        //// ファイル出力処理を行います。
        //BufferedInputStream input = new BufferedInputStream(fis);
        //BufferedOutputStream output = new BufferedOutputStream(fos);
        //byte[] buf = new byte[256];
        //int len;
        //while ((len = input.read(buf)) != -1) {
        //    output.write(buf, 0, len);
        //}
        //output.flush();
        //output.close();
        //input.close();
        FileOutputStream fos = null;
        BufferedInputStream input = null;
        BufferedOutputStream output = null;
        try {
            // コントロールファイル実態です。
            byte[] sendFile = null;
            // 出力ファイル名です。
            String sendFileName = null;

            //CWK2-0257PT 削除開始
            //// 時間をファイル名に設定します。
            //SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd'_'HHmmss");
            //String filename = sdf.format(new Date());
            //
            //tempFileName = filename + FILE_EXTENSION;
            //CWK2-0257PT 削除終了

            // コントロールファイルを取得します。
            //CWK2-0257PT
            //sendFile = getControlFile(context, editBo, sres);
            sendFile = getControlFile(context, editBo, sres, strFileNm);

            // ファイル名を設定します。
            //CWK2-0257PT 修正
            //sendFileName = getSendfilePath() + filename + CONTROLFILE_EXTENSION;
            sendFileName = getSendfilePath() + strFileNm + CONTROLFILE_EXTENSION;
            // ファイル内容です。
            ByteArrayInputStream fis = new ByteArrayInputStream(sendFile);
            // 出力内容です。
            fos = new FileOutputStream(sendFileName);

            // ファイル出力処理を行います。
            input = new BufferedInputStream(fis);
            output = new BufferedOutputStream(fos);
            byte[] buf = new byte[256];
            int len;
            while ((len = input.read(buf)) != -1) {
                output.write(buf, 0, len);
            }
            output.flush();
        } finally {
            if (output != null) {
                try {
                    output.close();
                } catch (IOException outCloseEx) {
                    writeFatalLog(context, FUNCTION_NAME, CLOSE_ERROR);
                }
            }
            if (input != null) {
                try {
                    input.close();
                } catch (IOException inCloseEx) {
                    writeFatalLog(context, FUNCTION_NAME, CLOSE_ERROR);
                }
            }
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException foutCloseEx) {
                    writeFatalLog(context, FUNCTION_NAME, CLOSE_ERROR);
                }
            }
        }
        //CWK2-0089 SI3 リソース改善 修正終了
    }

    /**
     * <p>[概 要] 添付ファイルを共有ディレクトリに格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param editBo ビジネスオブジェクトBO
     * @param sres 依頼電文
     * @param strFileNm ファイル名
     * @throws SupportXsltHelperException XsltHelperException例外の場合
     * @throws ParserConfigurationException ParserConfigurationException例外の場合
     * @throws SAXException SAXException例外の場合
     * @throws IOException IOException例外の場合
     * @throws TransformerException TransformerException例外の場合
     * @throws SQLException SQLException例外の場合
     */
    //CWK2-0257PT 修正開始
    //public void putAttachedFile(BusinessComponentContext context,
    //        EditInfoAlarmBO editBo,
    //        HashMap sres)
    //        throws SupportXsltHelperException,
    //        ParserConfigurationException, SAXException,
    //        IOException, TransformerException, SQLException {
    public void putAttachedFile(BusinessComponentContext context,
            EditInfoAlarmBO editBo,
            HashMap sres,
            String strFileNm)
            throws SupportXsltHelperException,
            ParserConfigurationException, SAXException,
            IOException, TransformerException, SQLException {
    //CWK2-0257PT 修正終了

        //CWK2-0257PT 削除開始
        //// ファイル名称格納リスト変数です。
        //ArrayList fileNameList = tempFileName;
        //CWK2-0257PT 削除終了
        // ファイル実体格納リスト変数です。
        // Key：ファイル名称 Value:ファイル実体（byte[]）

        // HTMLファイル内容を取得します。
        if (MHH.isDebug()) {
            MHH.debug("▲▲▲ＨＴＭＬテキスト取得処理開始");
            MHH.debug("▲▲▲editBo = " + editBo.toString());
        }
        String htmlText = getHtmlText(context, editBo, sres, null);
        if (MHH.isDebug()) {
            MHH.debug("▲▲▲ＨＴＭＬテキスト取得処理終了");
            MHH.debug("▲▲▲htmlText = " + htmlText);
        }
        sres.put(KANREN_FILE_KEY, htmlText);        // 関連ファイルを設定

        byte[] filework = htmlText.getBytes();

        // ファイル名称リストの数だけinsertSQLを発行します。
        //CWK2-0089 SI3 リソース改善 修正開始
        //for (int i = 0; i < fileNameList.size(); i++) {
        //    // ファイルパスです。
        //    String sendFilePath = null;
        //    // 出力ファイル名です。
        //    String sendFileName = null;
        //
        //    // ファイルパスを取得します。
        //    sendFilePath = (String)fileNameList.get(i);
        //
        //    // ファイル名を設定します。
        //    sendFileName = getSpoolworkPath()
        //                   + sendFilePath.substring(
        //                           sendFilePath.lastIndexOf(FILE_SEPARATOR) + 1,
        //                           sendFilePath.length());
        //    sres.put(KANREN_FILE_NM_KEY, sendFileName);         // 関連ファイル名を設定
        //
        //    // ファイル内容です。
        //    ByteArrayInputStream fis = new ByteArrayInputStream(filework);
        //    // 出力内容です。
        //    FileOutputStream fos = new FileOutputStream(sendFileName);
        //
        //    BufferedInputStream input = new BufferedInputStream(fis);
        //    BufferedOutputStream output = new BufferedOutputStream(fos);
        //    byte[] buf = new byte[256];
        //    int len;
        //    while ((len = input.read(buf)) != -1) {
        //        output.write(buf, 0, len);
        //    }
        //    output.flush();
        //    output.close();
        //    input.close();
        //}
        FileOutputStream fos = null;
        BufferedInputStream input = null;
        BufferedOutputStream output = null;
        try {
            //CWK2-0257PT 削除
            //for (int i = 0; i < fileNameList.size(); i++) {

            //CWK2-0257PT 修正開始
            //// ファイルパスです。
            //String sendFilePath = null;
            //// 出力ファイル名です。
            //String sendFileName = null;
            //
            //// ファイルパスを取得します。
            //sendFilePath = (String)fileNameList.get(i);
            //
            //// ファイル名を設定します。
            //sendFileName = getSpoolworkPath()
            //               + sendFilePath.substring(
            //                       sendFilePath.lastIndexOf(FILE_SEPARATOR) + 1,
            //                       sendFilePath.length());
            // 出力ファイル名です。
            String sendFileName = getSpoolworkPath()
                           + strFileNm + FILE_EXTENSION;
            //CWK2-0257PT 修正終了
            sres.put(KANREN_FILE_NM_KEY, sendFileName);         // 関連ファイル名を設定

            // ファイル内容です。
            ByteArrayInputStream fis = new ByteArrayInputStream(filework);
            // 出力内容です。
            fos = new FileOutputStream(sendFileName);

            input = new BufferedInputStream(fis);
            output = new BufferedOutputStream(fos);
            byte[] buf = new byte[256];
            int len;
            while ((len = input.read(buf)) != -1) {
                output.write(buf, 0, len);
            }
            output.flush();
            //CWK2-0257PT 削除
            //}
            //CWK2-0089 SI3 リソース改善 修正終了
        } finally {
            if (output != null) {
                try {
                    output.close();
                } catch (IOException outCloseEx) {
                    writeFatalLog(context, FUNCTION_NAME, CLOSE_ERROR);
                }
            }
            if (input != null) {
                try {
                    input.close();
                } catch (IOException inCloseEx) {
                    writeFatalLog(context, FUNCTION_NAME, CLOSE_ERROR);
                }
            }
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException foutCloseEx) {
                    writeFatalLog(context, FUNCTION_NAME, CLOSE_ERROR);
                }
            }
        }
        //CWK2-0089 SI3 リソース改善 修正終了
    }

    /**
     * <p>[概 要] コントロールファイル格納ディレクトリパスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コントロールファイル格納ディレクトリパス
     */
    public String getSendfilePath() {
        return AdhocConfigMap.get(AdhocConfigMapKeys.CTI_SENDFILE_PATH);
    }

    /**
     * <p>[概 要] 添付ファイル格納ディレクトリパスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 添付ファイル格納ディレクトリパス
     */
    public String getSpoolworkPath() {
        return AdhocConfigMap.get(AdhocConfigMapKeys.CTI_SPOOLWORK_PATH);
    }

    /**
     * <p>[概 要] メール送信者名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メール送信者名
     */
    private String getMailSendName() {
        return ContactConfigMap.get(ContactConfigMap.MAIL_FROM_NAME);
    }

    /**
     * <p>[概 要] FAX送信元名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return FAX送信元名
     */
    private String getFaxSendName() {
        return ContactConfigMap.get(ContactConfigMap.FAX_SND_NAME);
    }

    /**
     * <p>[概 要] FAX送信元会社名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return FAX送信元会社名
     */
    private String getFaxSendCompany() {
        return ContactConfigMap.get(ContactConfigMap.FAX_SND_COMPANY);
    }

    /**
     * <p>[概 要] FAX送信元部署名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return FAX送信元部署名
     */
    private String getFaxSendSection() {
        return ContactConfigMap.get(ContactConfigMap.FAX_SND_SECTION);
    }

    /**
     * <p>[概 要] iモードかどうか確認します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param toAddress 送信先アドレスです。
     * @return iモードかどうか
     */
    private boolean isImode(String toAddress) {
        return (toAddress.indexOf(IMODE_DOMAIN) != -1);
    }

    /**
     * <p>[概 要] 警報メールURLを付加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param editBo ビジネスオブジェクトBO
     * @param sres 依頼電文
     * @param encode エンコード
     * @return 警報メールURLを付加したHTML内容です。
     * @throws SupportXsltHelperException XsltHelperException例外の場合
     * @throws ParserConfigurationException ParserConfigurationException例外の場合
     * @throws SAXException SAXException例外の場合
     * @throws IOException IOException例外の場合
     * @throws TransformerException TransformerException例外の場合
     * @throws SQLException SQLException例外の場合
     */
    private String getHtmlText(BusinessComponentContext context,
            EditInfoAlarmBO editBo,
            HashMap sres,
            String encode) throws
            SupportXsltHelperException,
            ParserConfigurationException,
            SAXException, IOException,
            TransformerException,
            SQLException {

        StringBuffer result = new StringBuffer();

        // XMLファイル内容です。
        String xmlTextTemp = null;
        // XSLTファイル名です。
        String xsltFileName = null;
        // CWK2-0231SI4修正開始
        //// XMLファイル内容を取得します。
        //xmlTextTemp = createXmlData(context, editBo, sres);
        //// XSLTファイル名を取得します。
        //xsltFileName = "PcXslSupport04.xsl";

        //v2_2-25 修正開始
        //String strRenCdKey = (String)sres.get(RENRAKUS_CD_KEY);
        //if (RENRAKUS_CD_MAIL.equals(strRenCdKey) && isImode(sres.get(SophiaContactInfoResBO.MAIL_KEY).toString())) {
        //    // i-modeメールの場合のみフォーマットを変更
        //    // XMLファイル内容を取得します。
        //    xmlTextTemp = createImodeXmlData(context, editBo, sres);
        //    // XSLTファイル名を取得します。
        //    xsltFileName = "ImodeXslMonitor02.xsl";
        //} else {
        //    // PCメール、FAXのフォーマット
        //    // XMLファイル内容を取得します。
        //    xmlTextTemp = createXmlData(context, editBo, sres);
        //    // XSLTファイル名を取得します。
        //    xsltFileName = "PcXslSupport04.xsl";
        //}

        // i-modeメール、PCメール、FAXのフォーマット
        // XMLファイル内容を取得します。
        xmlTextTemp = createXmlData(context, editBo, sres);

        // XSLTファイル名を取得します。
        xsltFileName = "MailXslSupport.xsl";
        //v2_2-25 修正終了

        // CWK2-0231SI4修正終了

        result.append(getHtmlTextTemp(xmlTextTemp, xsltFileName, encode));

        String str = result.toString();
        str = str.replaceAll(TEMP_SPACE, SPACE);

        return str;
    }

    /**
     * <p>[概 要] メール送信用のHTML内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param inputXml XMLの文字列
     * @param xsltFileName パスを含めたXSLTファイル名
     * @param encode エンコード
     * @return メール送信用のHTML内容
     * @throws SupportXsltHelperException XML変換に読み込みに失敗した場合
     */
    private String getHtmlTextTemp(String inputXml, String xsltFileName, String encode)
            throws SupportXsltHelperException {

        // XML内容です。
        String xmlText = null;
        // HTML内容(一時格納用)です。
        String htmlTextTemp = null;

        try {
            xmlText = inputXml;

            // 対応の共通クラスを呼び出します。
            htmlTextTemp = SupportXsltHelper.transform(xmlText, xsltFileName, encode);

        } catch (StringIndexOutOfBoundsException e) {
            // 受領確認不正の場合です。
            throw new SupportXsltHelperException(e.getMessage(), e);
        } catch (IllegalArgumentException e) {
            // 引数不正の場合です。
            throw new SupportXsltHelperException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("XSLTファイル名：" + xsltFileName);
        }

        return htmlTextTemp;
    }

    /**
     * <p>[概 要] 警報メールURLを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param editBo 配信警報情報パラメータ
     * @param sres 連絡先情報
     * @return 警報メールURL
     */
    private String getAnchorURL(EditInfoAlarmBO editBo, HashMap sres) {

        // URL格納用です。
        StringBuffer strURL = new StringBuffer();
        // 保守支援WebシステムURLを設定します。
        strURL.append(getMaintenanceSupportWebUrl());
        // URL固定のパラメータを設定します。
        strURL.append(URL_PARAM);
        // 受領確認用URLのパラメータ(連絡・情報配信識別ＩＤ)を設定します。
        strURL.append(PARAM_REN_HAISN_S_ID);
        strURL.append((String)sres.get(RENRAKU_HAISIN_ID_KEY));
        // 受領確認用URLのパラメータ(OPC識別ＣＤ)を設定します。
        strURL.append(PARAM_OPCSBT_CD);
        strURL.append(editBo.getOpcSbtCd());

        if (MHH.isDebug()) {
            MHH.debug("警報メールURL:" + strURL.toString());
        }

        return strURL.toString();
    }

    /**
     * <p>[概 要] 保守支援WebシステムURLを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保守支援WebシステムURL
     */
    public String getMaintenanceSupportWebUrl() {
        return AdhocConfigMap.get(AdhocConfigMapKeys.MAINTENANCE_SUPPORT_WEB_URL);
    }

    //CWK2-0030PT2 削除開始
    ///**
    // * <p>[概 要] 県域名を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param conn DBコネクション
    // * @param editBo アラーム情報
    // * @param sres 連絡先情報
    // * @return 県域情報
    // * @throws SQLException SQL例外です。
    // */
    //private String getKeniki(DBConnection conn,
    //        EditInfoAlarmBO editBo,
    //        HashMap sres) throws SQLException {
    //
    //    // 返却値用です。
    //    String work = "";
    //
    //    // ヒント句の設定をします。
    //    HintClause hintClauseSel = new HintClause();
    //    hintClauseSel.setComment(HINT);
    //
    //    // where節です。
    //    WhereClause whereClause = new WhereClause();
    //    whereClause.clear();
    //
    //    long key = 0;
    //    //CWK2-0018SP 修正
    //    //key = Long.parseLong(editBo.getEigyoRid());
    //    key = editBo.getEigyoRid();
    //
    //    whereClause.longColumn("A_EIGYO_RID").equal(key);
    //
    //    // select節です。
    //    SelectClause selClause = new SelectClause();
    //    selClause.clear();
    //    // SELECT文の項目です。
    //    selClause.column("A_EIGYO_NM");
    //
    //    // 検索を実行します。
    //    Iterator it = SimpleSQLExecuter.select(conn, "E_EIGYO", selClause,
    //                                           whereClause, hintClauseSel).iterator();
    //
    //    // 戻り値格納用です。
    //    HashMap itReslt = new HashMap();
    //
    //    // 取得項目を取得します。
    //    while (it.hasNext()) {
    //        itReslt = (HashMap)it.next();
    //        work = (String)itReslt.get("A_EIGYO_NM");
    //    }
    //
    //    return work;
    //}
    //CWK2-0030PT2 削除終了

    //CWK2-0030PT2 削除開始
    ///**
    // * <p>[概 要] サービスセンタ名を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param conn DBコネクション
    // * @param editBo アラーム情報
    // * @param sres 連絡先情報
    // * @return サービスセンタ情報
    // * @throws SQLException SQL例外です。
    // */
    //private String getSc(DBConnection conn,
    //        EditInfoAlarmBO editBo,
    //        HashMap sres) throws SQLException {
    //
    //    // 返却値用です。
    //    String work = "";
    //
    //    // ヒント句の設定をします。
    //    HintClause hintClauseSel = new HintClause();
    //    hintClauseSel.setComment(HINT);
    //
    //    // where節です。
    //    WhereClause whereClause = new WhereClause();
    //    whereClause.clear();
    //
    //    long key = 0;
    //    //CWK2-0018SP 修正
    //    //key = Long.parseLong(editBo.getScRid());
    //    key = editBo.getScRid();
    //
    //    whereClause.longColumn("A_SC_RID").equal(key);
    //
    //    // select節です。
    //    SelectClause selClause = new SelectClause();
    //    selClause.clear();
    //    // SELECT文の項目です。
    //    selClause.column("A_SC_NM");
    //
    //    // 検索を実行します。
    //    Iterator it = SimpleSQLExecuter.select(conn, "E_SC", selClause,
    //                                           whereClause, hintClauseSel).iterator();
    //
    //    // 戻り値格納用です。
    //    HashMap itReslt = new HashMap();
    //
    //    // 取得項目を取得します。
    //    while (it.hasNext()) {
    //        itReslt = (HashMap)it.next();
    //        work = (String)itReslt.get("A_SC_NM");
    //    }
    //
    //    return work;
    //}
    //CWK2-0030PT2 削除終了

    //CWK2-0030PT2 削除開始
    ///**
    // * <p>[概 要] ビル名を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param conn DBコネクション
    // * @param editBo アラーム情報
    // * @param sres 連絡先情報
    // * @return ビル名
    // * @throws SQLException SQL例外です。
    // */
    //private HashMap getBill(DBConnection conn,
    //        EditInfoAlarmBO editBo,
    //        HashMap sres) throws SQLException {
    //
    //    // 返却値用です。
    //    HashMap work = new HashMap();
    //
    //    // ヒント句の設定をします。
    //    HintClause hintClauseSel = new HintClause();
    //    hintClauseSel.setComment(HINT);
    //
    //    // where節です。
    //    WhereClause whereClause = new WhereClause();
    //    whereClause.clear();
    //
    //    long key = 0;
    //    //CWK2-0018SP 修正
    //    //key = Long.parseLong(editBo.getBillRid());
    //    key = editBo.getBillRid();
    //
    //    whereClause.longColumn("A_BILL_RID").equal(key);
    //
    //    // select節です。
    //    SelectClause selClause = new SelectClause();
    //    selClause.clear();
    //    // SELECT文の項目です。
    //    selClause.column("A_BILL_NM");
    //    selClause.column("A_BILL_KNM");
    //    selClause.column("A_TOKUTEI_ON_FLG");
    //    selClause.column("A_ENGINE_FLG");
    //    selClause.column("A_BLRANK_CD");
    //
    //    // 検索を実行します。
    //    Iterator it = SimpleSQLExecuter.select(conn, "E_KIKIBILL", selClause,
    //                                           whereClause, hintClauseSel).iterator();
    //
    //    // 戻り値格納用です。
    //    HashMap itReslt = new HashMap();
    //
    //    // 取得項目を取得します。
    //    while (it.hasNext()) {
    //        itReslt = (HashMap)it.next();
    //        work.put("A_BILL_NM", (String)itReslt.get("A_BILL_NM"));
    //        work.put("A_BILL_KNM", (String)itReslt.get("A_BILL_KNM"));
    //        work.put("A_TOKUTEI_ON_FLG", itReslt.get("A_TOKUTEI_ON_FLG").toString());
    //        work.put("A_ENGINE_FLG", itReslt.get("A_ENGINE_FLG").toString());
    //        work.put("A_BLRANK_CD", itReslt.get("A_BLRANK_CD").toString());
    //    }
    //
    //    return work;
    //}
    //CWK2-0030PT2 削除終了

    //CWK2-0030PT2 削除開始
    ///**
    // * <p>[概 要] ビル資産管理会社名を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param conn DBコネクション
    // * @param editBo 配信警報情報パラメータ
    // * @param sres 連絡先情報
    // * @return ビル資産管理会社名
    // * @throws SQLException SQL例外です。
    // */
    //private String getBillKanri(DBConnection conn,
    //        EditInfoAlarmBO editBo,
    //        HashMap sres) throws SQLException {
    //
    //    // 返却値用です。
    //    String work = "";
    //
    //    // ヒント句の設定をします。
    //    HintClause hintClauseSel = new HintClause();
    //    hintClauseSel.setComment(HINT);
    //
    //    // where節です。
    //    WhereClause whereClause = new WhereClause();
    //    whereClause.clear();
    //
    //    long key = 0;
    //    //CWK2-0018SP 修正
    //    //key = Long.parseLong(editBo.getSisnkaiBkRid());
    //    key = editBo.getSisnkaiBkRid();
    //
    //    whereClause.longColumn("A_SISNKAI_RID").equal(key);
    //
    //    // select節です。
    //    SelectClause selClause = new SelectClause();
    //    selClause.clear();
    //    // SELECT文の項目です。
    //    selClause.column("A_SISNKAI_NM");
    //
    //    // 検索を実行します。
    //    Iterator it = SimpleSQLExecuter.select(conn, "E_SISNKAI", selClause,
    //                                           whereClause, hintClauseSel).iterator();
    //
    //    // 戻り値格納用です。
    //    HashMap itReslt = new HashMap();
    //
    //    // 取得項目を取得します。
    //    while (it.hasNext()) {
    //        itReslt = (HashMap)it.next();
    //        work = (String)itReslt.get("A_SISNKAI_NM");
    //    }
    //
    //    return work;
    //}
    //CWK2-0030PT2 削除終了

    //CWK2-0030PT2 削除開始
    ///**
    // * <p>[概 要] ENG設置名を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param conn DBコネクション
    // * @param engFlg エンジンフラグ
    // * @return エンジン情報
    // * @throws SQLException SQL例外です。
    // */
    //private String getEng(DBConnection conn, String engFlg)
    //        throws SQLException {
    //
    //    // 返却値用です。
    //    String work = "";
    //
    //    // ヒント句の設定をします。
    //    HintClause hintClauseSel = new HintClause();
    //    hintClauseSel.setComment(HINT);
    //
    //    if (engFlg == null || engFlg.length() == 0) {
    //        return "";
    //    }
    //
    //    // where節です。
    //    WhereClause whereClause = new WhereClause();
    //    whereClause.clear();
    //
    //    whereClause.intColumn("A_ENGINE_FLG").equal(Integer.parseInt(engFlg));
    //
    //    // select節です。
    //    SelectClause selClause = new SelectClause();
    //    selClause.clear();
    //    // SELECT文の項目です。
    //    selClause.column("A_ENGINE_NM");
    //
    //    // 検索を実行します。
    //    Iterator it = SimpleSQLExecuter.select(conn, "E_ENGINE", selClause,
    //                                           whereClause, hintClauseSel).iterator();
    //
    //    // 戻り値格納用です。
    //    HashMap itReslt = new HashMap();
    //
    //    // 取得項目を取得します。
    //    while (it.hasNext()) {
    //        itReslt = (HashMap)it.next();
    //        work = (String)itReslt.get("A_ENGINE_NM");
    //        if (work != null) {
    //            work = "ENG" + work;
    //        }
    //    }
    //
    //    return work;
    //}
    //CWK2-0030PT2 削除終了

    /**
     * <p>[概 要] Ｍ系異常判定を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mbFlg Ｍ系フラグ
     * @return ビル状態名
     */
    //CWK2-0018SP 修正
    //private String getBillMkei(String strMbFlg) {
    private String getBillMkei(int mbFlg) {
        //CWK2-0053PT3 修正開始
        //// 返却値用です。
        //String work = null;
        //
        ////CWK2-0018SP 修正開始
        ////if (strMbFlg != null
        ////        && MbFlgConstants.M == Integer.parseInt(strMbFlg)) {
        //if (MbFlgConstants.M == mbFlg) {
        ////CWK2-0018SP 修正終了
        //    work = FLG_ON;
        //} else {
        //    work = FLG_OFF;
        //}
        //
        //return work;
        return FLG_OFF;
        //CWK2-0053PT3 修正終了
    }

    /**
     * <p>[概 要] ＲＥ試験中判定を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reTest ＲＥ試験中フラグ
     * @return ビル状態名
     */
    //CWK2-0018SP 修正
    //private String getRest(String strRest) {
    private String getRest(int reTest) {
        // 返却値用です。
        String work = null;

        //CWK2-0018SP 修正開始
        //if (strRest != null
        //        && ReSikenFlgConstants.FLAG_ON == Integer.parseInt(strRest)) {
        if (ReSikenFlgConstants.FLAG_ON == reTest) {
        //CWK2-0018SP 修正終了
            work = FLG_ON;
        } else {
            work = FLG_OFF;
        }

        return work;
    }

    /**
     * <p>[概 要] 特定作業名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param hshwork 特定作業名
     * @return 特定作業名
     */
    //CWK2-0030PT2 修正開始
    //private String getSagyo(HashMap hshwork) throws SQLException {
    private String getSagyo(int hshwork) {
    //CWK2-0030PT2 修正終了

        //CWK2-0030PT2 修正開始
        //// 返却値用です。
        //String work = (String)hshwork.get("A_TOKUTEI_ON_FLG");
        //
        //if (work != null
        //        && TokuteiOnFlgConstants.FLAG_ON == Integer.parseInt(work)) {
        //    work = FLG_ON;
        //} else {
        //    work = FLG_OFF;
        //}
        String work = null;

        if (TokuteiOnFlgConstants.FLAG_ON == hshwork) {
            work = FLG_ON;
        } else {
            work = FLG_OFF;
        }
        //CWK2-0030PT2 修正終了

        return work;
    }

    //CWK2-0030PT2 削除開始
    ///**
    // * 設備号器情報を返却用メッセージにセットします。
    // * @param conn コネクションオブジェクト
    // * @param req 配信警報情報パラメータ
    // * @return 検索結果
    // * @throws SQLException DB操作失敗時
    // */
    //private HashMap getSetubiGoukicnt(DBConnection conn, SComEquipDataBO req)
    //        throws SQLException {
    //
    //    // 検索実行
    //    SComEquipDataDAO dao = new SComEquipDataDAO();
    //    SComEquipDataBO equipDatacntData = dao.getResult(conn, req);
    //
    //    HashMap mapSetubi = new HashMap();
    //
    //    // 取得した結果を返却用メッセージにセットする
    //    List result = equipDatacntData.getResult();
    //
    //    if (result != null && result.size() > 0) {
    //
    //        mapSetubi.put("SOTINM1", equipDatacntData.getSotNm1(0));
    //        mapSetubi.put("SOTINM2", equipDatacntData.getSotNm2(0));
    //        mapSetubi.put("GOKI", Integer.toString(equipDatacntData.getGoki(0)));
    //
    //    }
    //    return mapSetubi;
    //
    //}
    //CWK2-0030PT2 削除終了

    //CWK2-0030PT2 削除開始
    ///**
    // * <p>[概 要] 設備資産管理会社名を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param conn DBコネクション
    // * @param editBo アラーム情報
    // * @param sres 連絡先情報
    // * @return 設備資産管理会社名
    // * @throws SQLException SQL例外です。
    // */
    //private String getSetubiKanri(DBConnection conn,
    //        EditInfoAlarmBO editBo,
    //        HashMap sres) throws SQLException {
    //
    //    // 返却値用です。
    //    String work = "";
    //
    //    // ヒント句の設定をします。
    //    HintClause hintClauseSel = new HintClause();
    //    hintClauseSel.setComment(HINT);
    //
    //    // where節です。
    //    WhereClause whereClause = new WhereClause();
    //    whereClause.clear();
    //
    //    long key = 0;
    //    //CWK2-0018SP 修正
    //    //key = Long.parseLong(editBo.getSisnkaiSoRid());
    //    key = editBo.getSisnkaiSoRid();
    //
    //    whereClause.longColumn("A_SISNKAI_RID").equal(key);
    //
    //    // select節です。
    //    SelectClause selClause = new SelectClause();
    //    selClause.clear();
    //    // SELECT文の項目です。
    //    selClause.column("A_SISNKAI_NM");
    //
    //    // 検索を実行します。
    //    Iterator it = SimpleSQLExecuter.select(conn, "E_SISNKAI", selClause,
    //                                           whereClause, hintClauseSel).iterator();
    //
    //    // 戻り値格納用です。
    //    HashMap itReslt = new HashMap();
    //
    //    // 取得項目を取得します。
    //    while (it.hasNext()) {
    //        itReslt = (HashMap)it.next();
    //        work = (String)itReslt.get("A_SISNKAI_NM");
    //    }
    //
    //    return work;
    //}
    //CWK2-0030PT2 削除終了

    //CWK2-0030PT2 削除開始
    ///**
    // * <p>[概 要] 資産管理事業所名を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param conn DBコネクション
    // * @param editBo アラーム情報
    // * @param sres 連絡先情報
    // * @return 資産管理事業所名
    // * @throws SQLException SQL例外です。
    // */
    //private String getSisanKanri(DBConnection conn,
    //        EditInfoAlarmBO editBo,
    //        HashMap sres) throws SQLException {
    //
    //    // 返却値用です。
    //    String work = "";
    //
    //    // ヒント句の設定をします。
    //    HintClause hintClauseSel = new HintClause();
    //    hintClauseSel.setComment(HINT);
    //
    //    // where節です。
    //    WhereClause whereClause = new WhereClause();
    //    whereClause.clear();
    //
    //    long key = 0;
    //    //CWK2-0018SP 修正
    //    //key = Long.parseLong(editBo.getSisnjgshRid());
    //    key = editBo.getSisnjgshRid();
    //
    //    whereClause.longColumn("A_SISNJGSH_RID").equal(key);
    //
    //    // select節です。
    //    SelectClause selClause = new SelectClause();
    //    selClause.clear();
    //    // SELECT文の項目です。
    //    selClause.column("A_SISNJGSH_NM");
    //
    //    // 検索を実行します。
    //    Iterator it = SimpleSQLExecuter.select(conn, "E_SISNJGSH", selClause,
    //                                           whereClause, hintClauseSel).iterator();
    //
    //    // 戻り値格納用です。
    //    HashMap itReslt = new HashMap();
    //
    //    // 取得項目を取得します。
    //    while (it.hasNext()) {
    //        itReslt = (HashMap)it.next();
    //        work = (String)itReslt.get("A_SISNJGSH_NM");
    //    }
    //
    //    return work;
    //}
    //CWK2-0030PT2 削除終了

    /**
     * <p>[概 要] 試験中かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param editBo アラーム情報
     * @return 試験中
     */
    private String getTest(EditInfoAlarmBO editBo) {

        //CWK2-0018SP 修正開始
        //if ((!"0".equals(editBo.getResikenFlg()))
        //        || (!"0".equals(editBo.getSikenFlg()))
        //        || (!"0".equals(editBo.getEnsikenFlg()))) {
        if (0 != editBo.getResikenFlg()
                || 0 != editBo.getSikenFlg()
                || 0 != editBo.getEnsikenFlg()) {
        //CWK2-0018SP 修正終了
            return FLG_ON;
        } else {
            return FLG_OFF;
        }
    }

    //CWK2-0018SP 削除開始
    ///**
    // * <p>[概 要] 新設中かどうかを返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <p>[履 歴] CWK2-0018SP対応により削除。</p>
    // * @param conn DBコネクション
    // * @param editBo アラーム情報
    // * @param sres 連絡先情報
    // * @return 新設中
    // * @throws SQLException SQL例外です。
    // */
    //private String getSinsetu(DBConnection conn,
    //        EditInfoAlarmBO editBo,
    //        HashMap sres) throws SQLException {
    //
    //    // 返却値用です。
    //    String work = FLG_OFF;
    //
    //    // ヒント句の設定をします。
    //    HintClause hintClauseSel = new HintClause();
    //    hintClauseSel.setComment(HINT);
    //
    //    // where節です。
    //    WhereClause whereClause = new WhereClause();
    //    whereClause.clear();
    //
    //    String key = null;
    //    key = editBo.getKsouchiRid(); // 監視装置履歴ＩＤ
    //
    //    whereClause.stringColumn("A_SOTI_ID").equal(key);
    //
    //    // select節です。
    //    SelectClause selClause = new SelectClause();
    //    selClause.clear();
    //    // SELECT文の項目です。
    //    selClause.column("A_SOTI_ID");
    //
    //    // 検索を実行します。
    //    Iterator it = SimpleSQLExecuter.select(conn, "E_TS_SIN_SET_KAN", selClause,
    //                                           whereClause, hintClauseSel).iterator();
    //
    //    // 取得項目を取得します。
    //    while (it.hasNext()) {
    //        it.next();
    //        work = FLG_ON;
    //    }
    //
    //    return work;
    //}
    //CWK2-0018SP 削除終了

    /**
     * <p>[概 要] 警報発生日時を取得します。</p>
     * <p>[詳 細] 発生中警報ＩＤに紐付く発生警報の発生日時を取得する。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param keihoId 発生中警報ＩＤ
     * @return 警報発生日時
     * @throws SQLException SQL例外です。
     */
    private Timestamp getHaDt(DBConnection conn,
            long keihoId) throws SQLException {

        // 返却値用です。
        Timestamp work = null;

        if (keihoId == NullValueConstants.LONG_NULL) {
            return null;
        }

        // ヒント句の設定をします。
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT);

        // where節です。
        WhereClause whereClause = new WhereClause();
        whereClause.clear();

        whereClause.longColumn("A_KEIHO_ID").equal(keihoId);

        // select節です。
        SelectClause selClause = new SelectClause();
        selClause.clear();
        // SELECT文の項目です。
        selClause.column("A_KHAFU_DT");

        // 検索を実行します。
        Iterator it = SimpleSQLExecuter.select(conn, "E_KEIHOR", selClause,
                                               whereClause, hintClauseSel).iterator();

        // 戻り値格納用です。
        HashMap itReslt = new HashMap();

        // 取得項目を取得します。
        while (it.hasNext()) {
            itReslt = (HashMap)it.next();
            work = (Timestamp)itReslt.get("A_KHAFU_DT");
        }

        return work;
    }

    /**
     * <p>[概 要] 警報マスク中かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param editBo アラーム情報
     * @return 警報マスク中
     */
    private String getKeihoMskc(EditInfoAlarmBO editBo) {

        //CWK2-0018SP 修正開始
        //if (editBo.getKeihoMskcFlg() != null
        //        && KeihoMskcFlgConstants.MASK == Integer.parseInt(editBo.getKeihoMskcFlg())) {
        if (KeihoMskcFlgConstants.MASK == editBo.getKeihoMskcFlg()) {
        //CWK2-0018SP 修正終了
            return FLG_ON;
        } else {
            return FLG_OFF;
        }
    }

    /**
     * <p>[概 要] 停電マスク中かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param editBo アラーム情報
     * @return 停電マスク中
     */
    private String getTidenMsk(EditInfoAlarmBO editBo) {

        //CWK2-0018SP 修正開始
        //if (editBo.getTidenmskcFlg() != null
        //        && TidenMskcFlgConstants.FLG_MASK == Integer.parseInt(editBo.getTidenmskcFlg())) {
        if (TidenMskcFlgConstants.FLG_MASK == editBo.getTidenmskcFlg()) {
        //CWK2-0018SP 修正終了
            return FLG_ON;
        } else {
            return FLG_OFF;
        }
    }

    /**
     * <p>[概 要] 共有フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param editBo アラーム情報
     * @return 共有フラグ
     */
    private String getKyoyu(EditInfoAlarmBO editBo) {

        //CWK2-0018SP 修正開始
        //if (editBo.getKyoyuFlg() != null
        //        && KyoyuFlgConstants.EXIST == Integer.parseInt(editBo.getKyoyuFlg())) {
        if (KyoyuFlgConstants.EXIST == editBo.getKyoyuFlg()) {
        //CWK2-0018SP 修正終了
            return FLG_ON;
        } else {
            return FLG_OFF;
        }
    }

    /**
     * <p>[概 要] 発生復旧フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param editBo アラーム情報
     * @return 発生復旧フラグ
     */
    private String getHafuFlg(EditInfoAlarmBO editBo) {

        //CWK2-0018SP 修正
        //if (editBo.getHeHuFlg().equals("0")) {
        if (editBo.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
            return "復旧";
        } else {
            return "発生";
        }
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 実行機能名
     * @param messageId メッセージＩＤ
     */
    private void writeFatalLog(BusinessComponentContext context, String functionName, String messageId) {
        AbstractCsMessage req = (AbstractCsMessage)
                            context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(messageId);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 開始ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 実行機能名。
     * @param messageId メッセージＩＤ
     */
    private void writeStartLog(BusinessComponentContext context, String functionName, String messageId) {

        InformationLogHelper logHelper = new InformationLogHelper();
        String[] valuse = new String[1];
        valuse[0] = CLASSNAME;
        logHelper.setExecutorName(functionName);
        logHelper.setMessageValues(valuse);
        logHelper.setMessageId(messageId);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 終了ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 実行機能名。
     * @param messageId メッセージＩＤ
     */
    private void writeEndLog(BusinessComponentContext context, String functionName, String messageId) {

        InformationLogHelper logHelper = new InformationLogHelper();
        String[] valuse = new String[1];
        valuse[0] = CLASSNAME;
        logHelper.setMessageValues(valuse);
        logHelper.setExecutorName(functionName);
        logHelper.setMessageId(messageId);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 送信元メールアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param editBo アラーム情報
     * @return 送信元メールアドレス
     * @throws SQLException SQL例外です。
     */
    private String getFromAddress(DBConnection conn, EditInfoAlarmBO editBo) throws SQLException {

        // 返却値用の送信メールアドレスです。
        String fromAddress = null;

        // ヒント句の設定をします。
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT);

        // where節です。
        WhereClause whereClause = new WhereClause();
        whereClause.clear();
        whereClause.stringColumn("A_MULTCODE_ID").equal(MULTCODE_ID_MAIL);

        // OSP区分を条件に設定します。
        int opcCd = editBo.getOpcSbtCd();
        String codeProp = null;

        if (opcCd == OPSSBT_CD_EAST) {
            // 東日本ＯＰＣの場合です。
            codeProp = CODE_PROP_EAST;
        } else {
            // 西日本ＯＰＣの場合です。
            codeProp = CODE_PROP_WEST;
        }

        whereClause.stringColumn("A_CODE_PROP").equal(codeProp);

        // select節です。
        SelectClause selClause = new SelectClause();
        selClause.clear();
        // SELECT文の項目です。
        selClause.column("A_CODE_PROP_NM");
        selClause.column("A_CODE_PROP1");

        // 検索を実行します。
        Iterator it = SimpleSQLExecuter.select(conn, "E_MULTIPURP_CODE", selClause,
                                               whereClause, hintClauseSel).iterator();

        // 戻り値格納用です。
        HashMap itReslt = new HashMap();

        // メールアドレスを取得します。
        while (it.hasNext()) {
            itReslt = (HashMap)it.next();
            fromAddress = (String)itReslt.get("A_CODE_PROP1");
        }

        if (MHH.isDebug()) {
            MHH.debug("送信元メールアドレス：" + fromAddress);
        }

        // 送信元メールアドレスを返却します。
        return fromAddress;
    }

    /**
     * <p>[概 要] 指定文字列が数値型判定です。</p>
     * <p>[詳 細] 指定文字列が数値型に変換可能かを判定する。</p>
     * <p>[備 考] true:変更可
     *            false:変更不可</p>
     * @param strValue 指定文字列
     * @return 判定結果
     */
    private static boolean isNumeric(String strValue) {

        if (strValue == null ||  strValue.equals("")) {
            return false;
        }
        Pattern pattern = Pattern.compile("\\d+");
        Matcher matcher = pattern.matcher(strValue);
        return matcher.matches();
    }

    /**
     * <p>[概 要] メールタイプを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param editBo アラーム情報
     * @return メールタイプ
     */
    private int getMailType(EditInfoAlarmBO editBo) {

        //CWK2-0018SP 修正開始
        //if (editBo.getKeihoSibtCd() != null && editBo.getKeihoSibtCd().length() > 0) {
        //    if (Integer.parseInt(editBo.getKeihoSibtCd()) == KeihoSibtCdConstants.TIME_THRESHOLD) {
        //        // 時間閾値
        //        return MAIL_TYPE_SHIKII_TIME;
        //    } else if (Integer.parseInt(editBo.getKeihoSibtCd()) == KeihoSibtCdConstants.MEAS_THRESHOLD) {
        //        // 計測閾値
        //        return MAIL_TYPE_SHIKII_KEISOKU;
        //    }
        //}
        //if (editBo.getKeihousbtCd() != null && editBo.getKeihousbtCd().length() > 0) {
        //    if (Integer.parseInt(editBo.getKeihousbtCd()) == KeihouSbtCdConstants.COMM_TROUBLE) {
        //        // 通信異常に常時
        //        return MAIL_TYPE_TSUUSHIN;
        //    } else if (Integer.parseInt(editBo.getKeihousbtCd()) == KeihouSbtCdConstants.POWER_FAILURE) {
        //        // 停電に常時
        //        return MAIL_TYPE_TEIDEN;
        //    } else {
        //        // 故障（通信異常、停電を除く全ての警報）
        //        return MAIL_TYPE_KOSHO;
        //    }
        //}
        if (editBo.getKeihoSibtCd() != NullValueConstants.INT_NULL) {
            if (editBo.getKeihoSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD) {
                // 時間閾値
                return MAIL_TYPE_SHIKII_TIME;
            } else if (editBo.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD) {
                // 計測閾値
                return MAIL_TYPE_SHIKII_KEISOKU;
            }
        }
        if (editBo.getKeihousbtCd() != NullValueConstants.INT_NULL) {
            if (editBo.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE) {
                // 通信異常に常時
                return MAIL_TYPE_TSUUSHIN;
            } else if (editBo.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
                // 停電に常時
                return MAIL_TYPE_TEIDEN;
            } else {
                // 故障（通信異常、停電を除く全ての警報）
                return MAIL_TYPE_KOSHO;
            }
        }
        //CWK2-0018SP 修正終了

        // 全ての条件に当てはまらない場合は、その他とする。
        return MAIL_TYPE_OTHAR;
    }

    /**
     * <p>[概 要] 指定文字列フォーマット編集を行います。</p>
     * <p>[詳 細] 指定文字列を'ZZZ9.999'形式にフォーマット変換します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strValue 指定文字列
     * @return 変換後文字列
     */
    private static String formatKeisoku(String strValue) {

        if (strValue == null ||  strValue.equals("")) {
            return "";
        }
        DecimalFormat decimalFormat = new DecimalFormat("###0.000");
        return decimalFormat.format(new Double(strValue).doubleValue());
    }

    /**
     * <p>[概 要] 指定文字列フォーマット編集を行います。</p>
     * <p>[詳 細] 指定文字列を'ZZZ9:59'形式にフォーマット変換します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param iValue 指定文字列
     * @return 変換後文字列
     */
    //CWK2-0018SP 修正
    //private static String formatTime(String strValue) {
    private static String formatTime(int iValue) {

        int iHH = 0;
        int iMM = 0;
        String strReturn = null;
        DecimalFormat decimalFormat = null;

        //CWK2-0018SP 修正開始
        //if (strValue == null ||  strValue.equals("")) {
        //    return "";
        //}
        //if (!isNumeric(strValue)) {
        //    return "";
        //}
        //
        //iHH = Integer.parseInt(strValue) / 60;
        //iMM = Integer.parseInt(strValue) % 60;
        if (iValue == NullValueConstants.INT_NULL) {
            return "";
        }

        iHH = iValue / 60;
        iMM = iValue % 60;
        //CWK2-0018SP 修正終了

        decimalFormat = new DecimalFormat("###0");
        strReturn = decimalFormat.format(new Double(iHH).doubleValue());
        strReturn += ":";
        decimalFormat = new DecimalFormat("00");
        strReturn += decimalFormat.format(new Double(iMM).doubleValue());
        return strReturn;
    }

    /**
     * <p>[概 要] sophiaコード体系の連絡区分を aliceコード体系の連絡区分に変換する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sophiaRenrakuKbn 連絡区分(sophia)
     * @return 連絡区分(alice)
     */
    private static int getAliceRenrakuKbn(int sophiaRenrakuKbn) {
        int iReturn = NullValueConstants.INT_NULL;

        if (sophiaRenrakuKbn != NullValueConstants.INT_NULL) {
            if (sophiaRenrakuKbn == SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION) {
                // ＮＴＴ－Ｆ／ＦＥ　組織
                iReturn = RenrakuKbnCdConstants.NTTFFE_ORGANIZATION;
            } else if (sophiaRenrakuKbn == SophiaRenrakuKbnCdConstants.CUSTOMER) {
                // お客様
                iReturn = RenrakuKbnCdConstants.CUSTOMER;
            } else if (sophiaRenrakuKbn == SophiaRenrakuKbnCdConstants.EPC) {
                // 電力会社
                iReturn = RenrakuKbnCdConstants.EPC;
            } else if (sophiaRenrakuKbn == SophiaRenrakuKbnCdConstants.OTHER) {
                // その他
                iReturn = RenrakuKbnCdConstants.OTHER;
            } else if (sophiaRenrakuKbn == SophiaRenrakuKbnCdConstants.NTTFFE_INDIVIDUAL) {
                // ＮＴＴ－Ｆ／ＦＥ　個人
                iReturn = RenrakuKbnCdConstants.NTTFFE_INDIVIDUAL;
            } else if (sophiaRenrakuKbn == SophiaRenrakuKbnCdConstants.MAKER) {
                // メーカ
                iReturn = RenrakuKbnCdConstants.MAKER;
            } else if (sophiaRenrakuKbn == SophiaRenrakuKbnCdConstants.SUPPLIER) {
                // 調達先
                iReturn = RenrakuKbnCdConstants.SUPPLIER;
            }
        }

        return iReturn;
    }

    /**
     * <p>[概 要] 自端末のIPAddressの取得を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自端末のIPAddress
     */
    private static String getMyIpAddress() {

        String strIpAddress = null;
        try {
            strIpAddress = InetAddress.getLocalHost().getHostAddress();
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("□自端末のIPアドレスの取得に失敗しました。");
            }
            strIpAddress = null;
        }
        return strIpAddress;
    }

    //CWK2-0257PT 追加開始
    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0257PT対応により追加。
     *            CWK2-0161SP対応によりメソッド名変更。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 実行機能名
     * @param messageId メッセージＩＤ
     * @param exception エクセプション
     */
    private void writeFatalLog(
            BusinessComponentContext context, String functionName, String messageId, Exception exception) {
        AbstractCsMessage req = (AbstractCsMessage)
                            context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // CWK2-0161ST 修正開始
        // WarningLogHelper logHelper = new WarningLogHelper();
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        // CWK2-0161ST 修正終了
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setException(exception);
        logHelper.writeLog();
    }
    //CWK2-0257PT 追加終了

    //CWK2-0257PT 追加開始
    /**
     * <p>[概 要] ファイル名の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0257PT対応により追加。</p>
     * @return ファイル名返却
     */
    private String getFileNm() {
        // 時間をファイル名に設定します。
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd'_'HHmmss");
        String filename = sdf.format(new Date());
        return filename;
    }
    //CWK2-0257PT 追加終了

    //CWK2-0018SP 追加開始
    /**
     * <p>[概 要] 例外の原因がデータベース障害ならTrueを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 調査する例外
     * @return 例外の原因がデータベース障害どうか
     */
    private final boolean isCauseDbProblem(Exception e) {

        Throwable cause = e.getCause();
        SQLException se = null;
        while (cause != null) {
            if (cause instanceof SQLException) {
                se = (SQLException) cause;
                if (isDbProblemSQLException(se)) {
                    return true;
                }
                se = se.getNextException();
                while (se != null) {
                    if (isDbProblemSQLException(se)) {
                        return true;
                    }
                    se = se.getNextException();
                }
            }
            cause = cause.getCause();
        }
        return false;

    }

    /**
     * <p>[概 要] SQLException がデータベース障害ならTrueを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 調査する SQLException
     * @return SQLException がデータベース障害どうか
     */
    private boolean isDbProblemSQLException(SQLException e) {

        int errCode = e.getErrorCode();
        String errMessage = e.getMessage();
        for (int i = 0; i < DB_PROBLEM_ORACLE_ERROR_CODES.length; i++) {
            if (errCode == DB_PROBLEM_ORACLE_ERROR_CODES[i]) {
                return true;
            }
        }
        for (int i = 0; i < DB_PROBLEM_ORACLE_ERROR_MESSAGES.length; i++) {
            if (errMessage.indexOf(DB_PROBLEM_ORACLE_ERROR_MESSAGES[i]) != -1) {
                return true;
            }
        }
        return false;

    }
    //CWK2-0018SP 追加終了

    //CWK2-0030PT2 追加開始
    /**
     * <p>[概 要] 対応登録情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    private void getSupportEntryInfo(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        EditInfoAlarmBO reqBo = (EditInfoAlarmBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        if (reqBo.getSupportEntryInfo() != null) {
            if (MHH.isDebug()) {
                MHH.debug("対応登録情報設定済。【SupportEntryInfoBO ≠ null】");
            }
            return;
        }

        SupportEntryInfoBO supportEntryInfoBO = new SupportEntryInfoBO();
        supportEntryInfoBO.setEigyoRid(reqBo.getEigyoRid());
        supportEntryInfoBO.setScRid(reqBo.getScRid());
        supportEntryInfoBO.setBillRid(reqBo.getBillRid());
        supportEntryInfoBO.setKsouchiRid(reqBo.getKsouchiRid());
        supportEntryInfoBO.setSisnkaiSoRid(reqBo.getSisnkaiSoRid());
        supportEntryInfoBO.setSisnkaiBkRid(reqBo.getSisnkaiBkRid());
        supportEntryInfoBO.setSisnjgshRid(reqBo.getSisnjgshRid());
        context.put(SupportEntryInfoBO.REQUEST_MESSAGE_KEY, supportEntryInfoBO);

        SupportEntryInfoSetupBC bc = new SupportEntryInfoSetupBC(context);
        bc.action();

        reqBo.setSupportEntryInfo((SupportEntryInfoBO)context.get(SupportEntryInfoBO.RESPONSE_MESSAGE_KEY));

        // リクエスト情報に対応登録情報を設定する。
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBo);
    }
    //CWK2-0030PT2 追加終了

    //CWK2-0086PT2 追加開始
    /**
     * <p>[概 要] 英数字列を半角文字に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strXml 変換文字列
     * @return 変換結果を返します。
     */
    private String toHalf(String strXml) {
        StringBuffer strBuf = new StringBuffer();
        char ch;
        for (int i = 0; i < strXml.length(); i++) {
            ch = strXml.charAt(i);
            if (ch >= 'ａ' && ch <= 'ｚ') {
                ch += 'a' - 'ａ';
            } else if (ch >= 'Ａ' && ch <= 'Ｚ') {
                ch += 'A' - 'Ａ';
            } else if (ch >= '０' && ch <= '９') {
                ch += '0' - '０';
            }
            strBuf.append(ch);
        }
        return strBuf.toString();
    }
    //CWK2-0086PT2 追加終了

    //CWK2-0086PT2 追加開始
    /**
     * <p>[概 要] nullを空文字に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 変換文字列
     * @return 変換結果を返します。
     */
    private String nvl(String value) {
        if (value == null) {
            return "";
        }
        return value;
    }
    //CWK2-0086PT2 追加終了

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: AutoSupportPublishBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
