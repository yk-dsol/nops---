package jp.co.ntt_f.ops.client.support.support.supportcontact.mailcontact;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.control.ICsMessageListener;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextArea;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.XsltHelperException;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.SComXsltHelper;
import jp.co.ntt_f.ops.client.support.control.SupportCsMessageDispatcher;
import jp.co.ntt_f.ops.client.support.support.supportcontact.common.SupportContactScreenIdConstants;
import jp.co.ntt_f.ops.client.support.support.supportcontact.common.SupportContactUtil;
import jp.co.ntt_f.ops.client.support.support.supportcontact.sendfile.IRelatedFileCallBack;
import jp.co.ntt_f.ops.client.support.support.supportcontact.sendfile.RelatedFileCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.sendfile.RelatedFileCP;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SupportRenrakuKbnCdConstants;
//v2_2-18 追加行
import jp.co.ntt_f.ops.common.constants.XslFileNameConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.mailcontact.MailReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.mailcontact.MailResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.mailcontact.MailSendInformation;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] メール送信画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/02/17 CWK2-0089 SI3 対応。>
 *            2006/04/07 CWK2-0030 SI4 対応。
 *            2006/04/07 CWK2-0001 SI4 対応。
 *            2006/04/25 CWK2-0176 SI4 対応。
 *            2006/04/25 CWK2-0145 SI4 対応。
 *            2006/05/23 CWK2-0023 FC  対応。
 *            2006/05/30 CWK2-0106 FC  対応。
 *            2006/06/05 CWK2-0310 SI4 対応。
 *            2006/06/28 CWK2-0300 SI4 対応。
 *            2006/06/28 CWK2-0053 PT2 対応。
 *            2006/07/14 CWK2-0033 PT3 対応。
 *            2007/01/30 v2_2-25 対応。
 *            2007/02/07 v2_2-18 変更。
 *            2010/12/15 v4-02 対応。
 *            2011/01/11 CW42-1239 SI 対応。
 *            2012/06/25 II-V1-5-7 変更。
 *            2026/03/11 IV-V1-2-1 削除</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信 初版
 * @author 2006/02/17 武正 貴嗣 CWK2-0089 SI3
 * @author 2006/04/07 中村 哲也 CWK2-0030SI4 対応
 * @author 2006/04/07 内海 淳 CWK2-0001SI4 対応
 * @author 2006/04/25 辻本 雅章 CWK2-0176 SI4 対応
 * @author 2006/04/29 武正 貴嗣 CWK2-0145 SI4 対応
 * @author 2006/05/23 森 美也子 CWK2-0023 FC  対応
 * @author 2006/05/30 辻本 雅章 CWK2-0106 FC
 * @author 2006/06/05 和泉 龍   CWK2-0310 SI4 関連ファイル上限値対応
 * @author 2006/06/28 森 美也子 CWK2-0300 SI4 対応
 * @author 2006/06/30 森 美也子 CWK2-0053 PT2 対応
 * @author 2006/07/14 武正 貴嗣 CWK2-0033 PT3 対応
 * @author 2007/01/30 寺下 真理子 v2_2-25 対応
 * @author 2007/02/07 寺下 真理子 v2_2-18 変更
 * @author 2010/12/15 宋   正訓 v4-02 対応
 * @author 2011/01/11 宋   正訓 CW42-1239 SI 対応
 * @author 2012/06/25 林 範そく II-V1-5-7 変更
 * @author 2026/03/11 久保田 萌美 IV-V1-2-1 削除
 */
public class MailContactCL extends AbstractSupportFrame
            implements ICsMessageListener, IParameterReceiver, IMessageReceiver, IRelatedFileCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MailContactCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDにメール送信の画面IDを設定します。
     */
    private static final String FUNCTION_ID = "F020605";

    /**
     * 機能名にメール送信の画面名を設定します。
     */
    private static final String FUNCTION_NAME = "メール送信";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MailContactCL.class);

    /**
     * タイトル（NTT-F/FE）です。
     */
    //v2_2-25 修正開始
    //private static final String TITLE_NTTFFE = "（NTT-F/FE）";
    private static final String TITLE_NTTFFE = "（社内）";
    //v2_2-25 修正終了

    /**
     * タイトル（お客様）です。
     */
    private static final String TITLE_CUSTOMER = "（お客様）";
    /**
     * タイトル（電力会社）です。
     */
    private static final String TITLE_EPC = "（電力会社）";
    /**
     * タイトル（その他）です。
     */
    private static final String TITLE_OTHER = "（その他）";
    /**
     * タイトル（メーカ）です。
     */
    private static final String TITLE_MAKER = "（メーカ）";
    /**
     * タイトル（調達先）です。
     */
    private static final String TITLE_SUPPLIER = "（調達先）";
    /**
     * タイトル（ビル）です。
     */
    private static final String TITLE_BUILDING = "（ビル連絡先）";

    /**
     * 添付ファイル無しです。
     */
    private static final int TEMPFILE_NULL = 0;

    // CWK2-0023 FC 削除開始
//    /**
//     * メール送信のメッセージＩＤです。
//     */
//    private static final String MAIL_SEND_MESSAGE = "CF26008";
//
//    /**
//     * ファイル容量オーバーのメッセージＩＤです。
//     */
//    private static final String FILE_SIZE_OVER = "CF26020";
    // CWK2-0023 FC 削除終了

    /**
     * 必須エラーのメッセージＩＤです。
     */
    private static final String INDISP_WARNING_DIALOG = "CZ00001";

    // CWK2-0023 FC 削除開始
//    /**
//     * 必須入力エラーのメッセージＩＤです。
//     */
//    private static final String INPUT_TEXT_WARNING_DIALOG = "CZ00001";
//
//    /**
//     * 必須選択エラーのメッセージＩＤです。
//     */
//    private static final String INPUT_CHECKBOX_WARNING_DIALOG = "CZ00002";
//
//    /**
//     * メール形式エラーのメッセージＩＤです。
//     */
//    private static final String MAIL_ADDRESS_WARNING_DIALOG = "CF26021";
    // CWK2-0023 FC 削除終了

    /**
     * ファイル読み込みエラーのメッセージＩＤです。
     */
    private static final String FILE_READ_ERROR_MESSAGE = "CZ00021";

    /**
     * ファイル出力エラーのメッセージＩＤです。
     */
    private static final String FILE_OUT_ERROR_MESSAGE = "CZ00112";

    /**
     * 必須エラーのメッセージＩＤです。
     */
    private static final String PARAM_ERROR_DIALOG = "CF26041";

    // CWK2-0145SI4 修正開始
    /**
     * 検索結果が削除された場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_DEL = "CZ00121";
    // CWK2-0145SI4 修正終了
    /**
     * 必須エラーの埋め込みメッセージです。
     */
    private static final String[] PARAM_ERROR_MESSAGE = {"メールアドレス", "メール送信"};

    // CWK2-0310 SI4 削除開始
//    /**
//     * ダイアログ（デフォルト)のインデックスです。
//     */
//    private static final int DAIALOG_FLG_DEF = 0;
//
//    /**
//     * ダイアログ（閉じるボタン押下)のインデックスです。
//     */
//    private static final int DAIALOG_FLG_ERR = 1;
//
    // CWK2-0310 SI4 削除開始
    // CWK2-0023 FC 削除開始
//    /**
//     * ダイアログ（エラー)のインデックスです。
//     */
//    private static final int DAIALOG_FLG_CLOSE = 2;
    // CWK2-0023 FC 削除終了

    /**
     * メールアドレス（会社）の添え字です。
     */
    private static final int MAIL_COMPANY_INDEX = 0;

    /**
     * メールアドレス（携帯電話）の添え字です。
     */
    private static final int MAIL_MOBILE_INDEX = 1;

    /**
     * メールアドレス（自宅）の添え字です。
     */
    private static final int MAIL_HOME_INDEX = 2;

    // CWK2-0310 SI4 削除開始
//    /**
//     * 親画面です。
//     */
//    private AbstractFrame parentFrame = null;
//
//    /**
//     * ダイアログ判断フラグです。
//     */
//    private int daialogFlag = DAIALOG_FLG_DEF;
    // CWK2-0310 SI4 削除終了

    /**
     * 画面表示判断変数です。(連絡先区分)
     */
    private int clChek = 0;

    /**
     * 画面名格納変数です。（連絡先区分名）
     */
    private String subName = "";

    /**
     * 送信ファイル名です。
     */
    private String sendFilePath = null;

    /**
     * 添付ファイル名です。
     */
    private ArrayList lstFilePath = new ArrayList();

    /**
     * 前画面からのパラメータです。
     */
    private MailContactCP cp = null;

    /**
     * 関連ファイル画面のパラメータです。
     */
    private RelatedFileCP relatedFileCp = null;

    /**
     * 端末共通情報を保持しておきます。
     */
    private ClientCommonInfo clientInfo = null;

    /**
     * パネルです。
     */
    private BasePanel jContentPane = null;

    /**
     * 送信アドレス(会社)チェックボックスです。
     */
    private BaseCheckBox mailKaisyaCheckBox = null;
    /**
     * 送信アドレス(携帯電話)チェックボックスです。
     */
    private BaseCheckBox mailKeitaiCheckBox = null;
    /**
     * 送信アドレス(自宅)チェックボックスです。
     */
    private BaseCheckBox mailJitakuCheckBox = null;
    /**
     * 受領確認チェックボックスです。
     */
    private BaseCheckBox jyuryouCheckBox = null;

    /**
     * ラベルです。
     */

    /**
     * 連絡先です。
     */
    private BaseLabel renrakuSakiLabel = null;
    /**
     * 連絡元です。
     */
    private BaseLabel renrakuMotoLabel = null;
    /**
     * 送信アドレス(会社)です。
     */
    private BaseLabel mailKaisyaLabel = null;
    /**
     * 送信アドレス(携帯電話)です。
     */
    private BaseLabel mailKeitaiLabel = null;
    /**
     * 送信アドレス(自宅)です。
     */
    private BaseLabel mailJitakuLabel = null;
    /**
     * 件名です。
     */
    private BaseLabel subjectLabel = null;
    /**
     * 本文です。
     */
    private BaseLabel honbunLabel = null;
    /**
     * 状況表示ラベルです。
     */
    private BaseLabel jyoukyouLabel = null;

    /**
     * テキストフィールドです。
     */
    /**
     * 連絡先会社名称です。
     */
    private BaseTextField contactSCompany = null;
    /**
     * 連絡先部署名称です。
     */
    private BaseTextField contactSPost = null;
    /**
     * 連絡先担当者名称です。
     */
    private BaseTextField contactSName = null;
    /**
     * 連絡元会社名称です。
     */
    private BaseTextField contactMCompany = null;
    /**
     * 連絡元部署名称です。
     */
    private BaseTextField contactMPost = null;
    /**
     * 連絡元担当者名称です。
     */
    private BaseTextField contactMName = null;
    /**
     * メール件名です。
     */
    private BaseTextField mailSubject = null;

    /**
     * 本文内容テキストエリアです。
     */
    private BaseTextArea honbunTextArea = null;

    /**
     * 送信ファイル内容テキストエリアです。
     */
    private BaseTextArea fileTextArea = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeBtn = null;

    /**
     * 送信ボタンです。
     */
    private BaseButton sendBtn = null;

    /**
     * 送信ファイルボタンです。
     */
    private BaseButton sendFileBtn = null;

    /**
     * ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * デシジョンポイント１の分岐タイプです。
     */
    private int desisionType = NullValueConstants.INT_NULL;

    /**
     * 初期表示フラグです。
     */
    private boolean initFlg = true;

    //CWK2-0001SI4 追加開始
    /**
     * 出力するエンコーディング。
     */
    public static final String OUT_ENCODE_UTF8 = "UTF-8";
    //CWK2-0001SI4 追加終了

    // CWK2-0023 FC 追加開始
    // CWK2-0310 SI4 削除開始
//    /**
//     * 送信メッセージファイル設定時の仮のファイルパスです。
//     */
//    private static final String TEMP_FILEPATH = "";
    // CWK2-0310 SI4 削除終了

    /**
     * HTMLファイル名（送信メッセージファイル名）です。
     */
    private String htmlFileName = null;
    // CWK2-0023 FC 追加終了

    // CWK2-0300 SI4 追加開始
    /**
     * HTMLの形式（テキスト形式）です。
     */
    private static final int HTML_FORM_TEXT = 1;

    /**
     * HTMLの形式（HTML形式）です。
     */
    private static final int HTML_FORM_HTML = 2;

    /**
     * iモード用XSLTファイル名（定間隔計測情報）（HTML形式用）です。
     */
    private static final String IMODE_XSLT_NAME_CTRL_HTML = "ImodeXslCtrl01.xsl";

    /**
     * iモード用XSLTファイル名（定間隔計測情報）（テキスト形式用）です。
     */
    private static final String IMODE_XSLT_NAME_CTRL_TEXT = "ImodeXslCtrl01Text.xsl";

    /**
     * iモード用XSLTファイル名（警報情報）（HTML形式用）です。
     */
    private static final String IMODE_XSLT_NAME_MNTR_HTML = "ImodeXslMonitor01.xsl";

    /**
     * iモード用XSLTファイル名（警報情報）（テキスト形式用）です。
     */
    private static final String IMODE_XSLT_NAME_MNTR_TEXT = "ImodeXslMonitor01Text.xsl";

    // CWK2-0300 SI4 追加終了

    //v2_2-25 修正開始
    /**
     * XSLTファイル名（B系警報発生状況一覧用）（テキスト形式用）です。
     */
    private static final String IMODE_XSLT_NAME_MNTR_TEXT_02 = "ImodeXslMonitor02Text.xsl";

    /**
     * XSLTファイル名（停電監視）（テキスト形式用）です。
     */
    private static final String MAIL_XSL_SUPPORT_TEXT_01 = "PowerfailMonitorText.xsl";

    //v2_2-25 修正終了

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親画面
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame,
            Object newParameter) {
      // IV-V1-2-1 削除開始
//        // CWK2-0310 SI4 削除行
////        parentFrame = newParentFrame;
//        receiveParameter(newParameter);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(Object newParameter) {
      // IV-V1-2-1 削除開始
//        cp = (MailContactCP)newParameter;
//
//        if (MHH.isDebug()) {
//            MHH.debug("メール送信画面引数：");
//            MHH.debug(cp.toString());
//        }
//
//        // 必須チェックを行います。
//        if (!paramChk()) {
//            errorMultiMsgDialog(PARAM_ERROR_DIALOG, PARAM_ERROR_MESSAGE);
//            return;
//        }
//        // 東西OPC識別CDを設定します。
//        if (cp.getOpcSbtCd() != NullValueConstants.INT_NULL) {
//            opcSbtCd = cp.getOpcSbtCd();
//        }
//        // 画面に画面間パラメータの値を設定します。
//        setDisplay();
//
//        // 画面IDが以下の場合、件名取得処理を行います。
//        String gamenId = cp.getGamenId();
//        //v2_2-18 修正開始
//        //if (gamenId != null
//        //        && (gamenId.equals("A010200")      // A010200 警報確認詳細
//        //             || gamenId.equals("A020100")  // A020100 故障発生状況一覧
//        //             || gamenId.equals("A020200")  // A020200 故障発生状況一覧（フィルタ）
//        //             || gamenId.equals("A020300")  // A020300 停電発生状況一覧
//        //             || gamenId.equals("A020400")  // A020400 停電発生状況一覧（フィルタ）
//        //             || gamenId.equals("A020500")  // A020500 通信異常発生状況一覧
//        //             || gamenId.equals("A020600")  // A020600 通信異常発生状況一覧（フィルタ）
//        //             || gamenId.equals("A020700")  // A020700 B系警報発生状況一覧
//        //             || gamenId.equals("A020800")  // A020800 B系警報発生状況一覧（フィルタ）
//        //             || gamenId.equals("A021200")  // A021200 ビル状況詳細
//        //             || gamenId.equals("A021000")  // A021000 ビル状況一覧
//        //             || gamenId.equals("A021100")  // A021100 ビル状況一覧（フィルタ）
//        //             || gamenId.equals("C080100")  // C080100 定間隔計測情報表示
//        //             || gamenId.equals("C090200")  // C090200 運転状態情報表示
//        //             || gamenId.equals("C100100")  // C100100 診断情報表示
//        //             || gamenId.equals(MailReqBO.GAMEN_ID_TIZU)) // 地図表示
//        //) {
//        if (gamenId != null
//                && (gamenId.equals("A010200")      // A010200 警報確認詳細
//                     || gamenId.equals("A020100")  // A020100 故障発生状況一覧
//                     || gamenId.equals("A020200")  // A020200 故障発生状況一覧（フィルタ）
//                     || gamenId.equals("A020500")  // A020500 通信異常発生状況一覧
//                     || gamenId.equals("A020600")  // A020600 通信異常発生状況一覧（フィルタ）
//                     || gamenId.equals("A020700")  // A020700 B系警報発生状況一覧
//                     || gamenId.equals("A020800")  // A020800 B系警報発生状況一覧（フィルタ）
//                     || gamenId.equals("A021200")  // A021200 ビル状況詳細
//                     || gamenId.equals("A021000")  // A021000 ビル状況一覧
//                     || gamenId.equals("A021100")  // A021100 ビル状況一覧（フィルタ）
//                     || gamenId.equals("C080100")  // C080100 定間隔計測情報表示
//                     || gamenId.equals("C090200")  // C090200 運転状態情報表示
//                     || gamenId.equals("C100100")  // C100100 診断情報表示
//                     // II-V1-5-7 削除行
//                     //|| gamenId.equals(MailReqBO.GAMEN_ID_TIZU) // 地図表示
//                     || gamenId.equals("A280100")) // A280100 停電監視表示
//        ) {
//        //v2_2-18 修正開始
//            // 件名を検索します。
//            // リクエストBOを生成します。
//            MailReqBO req = new MailReqBO();
//            // 画面IDを設定します。
//            req.setGamenId(cp.getGamenId());
//            // 警報IDを設定します。
//            req.setKeihoId(cp.getKeihoId());
//            // ビルIDを設定します。
//            req.setBillId(cp.getBillId());
//            // 監視装置IDを設定します。
//            req.setSotiId(cp.getSotiId());
//
//            // 東西ＯＰＣ区分を設定します。
//            req.setOpcSbtCd(opcSbtCd);
//            // 送信元機能名をセットします。
//            req.setSenderFunctionName(FUNCTION_NAME);
//            // DP1(デシジョンポイント１)の分岐タイプを設定します。
//            desisionType = AbstractSupportRequestMsgBO.DESISION_TYPE_P_2;
//            req.setDesisionType(desisionType);
//
//            // サーバ処理実行します。
//            SComEventThread thrd = new SComEventThread(this, req);
//            thrd.start();
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 必須チェックを行います。</p>
     * <p>[詳 細] メールアドレスがすべて設定されていない場合、エラーとします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 必須チェック結果 true:チェックOK false:チェックNG
     */
    private boolean paramChk() {
      // IV-V1-2-1 削除開始
//        // メールアドレス１、２、３がすべてNullもしくは空文字の場合エラーとします。
//        if ((cp.getMailAddress(0) == null || cp.getMailAddress(0).equals(""))
//         && (cp.getMailAddress(1) == null || cp.getMailAddress(1).equals(""))
//         && (cp.getMailAddress(2) == null || cp.getMailAddress(2).equals(""))) {
//            return false;
//        }
      // IV-V1-2-1 削除終了
        return true;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MailContactCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
      // IV-V1-2-1 削除開始
//        if (answer == DialogConstants.YES_OPTION && initFlg) {
//            // 画面を閉じます。
//            closeActionPerformed();
//        } else if (answer == DialogConstants.OK_OPTION && initFlg) {
//            // 画面を閉じます。
//            closeActionPerformed();
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]画面終了時に呼ばれます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void closeActionPerformed() {
      // IV-V1-2-1 削除開始
//        SupportCsMessageDispatcher.getInstance().removeCsMessageListener(this);
//        dispose();
      // IV-V1-2-1 削除終了
        
    }

    /**
     * <p>[概要]サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param message メッセージ受信通知
     */
    public void csMessageArrived(ICsMessage message) {
        // 特に何もしません。
    }

    /**
     * <p>[概 要] サーバからのレスポンスメッセージを受信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message レスポンスメッセージ
     */
    public void receiveMessage(ICsMessage message) {
      // IV-V1-2-1 削除開始
//        // サーバからのレスポンス処理によって分岐します。
//        // 正常に送信された場合、画面を終了します。
//        if (message.isProcessResultNormal()) {
//            // 初期表示の場合、件名を設定します。
//            if (desisionType == AbstractSupportRequestMsgBO.DESISION_TYPE_P_2) {
//                MailResBO res = (MailResBO)message;
//                mailSubject.setText(res.getSubject());
//            } else {
//                // CWK2-0145SI4 修正開始
//                AbstractCsMessage res = (AbstractCsMessage)message;
//                if (ProcessResultConstants.NORMAL.equals(res.getProcessResult())) {
//                    // FAX送信処理の場合、画面を終了します。
//                    closeActionPerformed();
//                } else if (SEARCH_RESULT_DEL.equals(res.getDialogMessageId())) {
//                    // ダイアログを表示します。
//                    errorDialog(res.getDialogMessageId(), res.getDialogMessage());
//                }
//                // CWK2-0145SI4 修正終了
//
//                // CWK2-0176 SI4 修正開始（再描画処理を削除）
//                // 親画面を再描画します。
////                if (parentFrame != null && parentFrame instanceof CustContactListOfBillCL) {
////                    ((CustContactListOfBillCL)parentFrame).reflesh();
////                } else if (parentFrame != null && parentFrame instanceof CustContactListOfEquipCL) {
////                    ((CustContactListOfEquipCL)parentFrame).reflesh();
////                } else if (parentFrame != null && parentFrame instanceof EPCContactListCL) {
////                    ((EPCContactListCL)parentFrame).reflesh();
////                } else if (parentFrame != null && parentFrame instanceof NTTFFEContactListCL) {
////                    ((NTTFFEContactListCL)parentFrame).reflesh();
////                } else if (parentFrame != null && parentFrame instanceof MakerContactListCL) {
////                    ((MakerContactListCL)parentFrame).reflesh();
////                }
//                // CWK2-0176 SI4 修正終了（再描画処理を削除）
//            }
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]初期処理を実行します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void initialize() {
      // IV-V1-2-1 削除開始
//        // 機能IDを設定します。
//        this.setFunctionId(FUNCTION_ID);
//        // タイトルを設定します。
//        this.setTitle(FUNCTION_NAME);
//        // 実行時及び本番環境ではコメントアウト(VisualEditor編集用)
//        //this.setBounds(0, 0, 550, 645);
//        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
//        //v2_2-25 修正開始
//        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 550, 645));
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 550, 719));
//        //v2_2-25 修正終了
//
//        // CS間メッセージのリスナーを登録します。
//        SupportCsMessageDispatcher.getInstance().addCsMessageListener(this);
//
//        // 東西OPC識別CDを設定します。
//        // デフォルトは共通端末情報から取得します。
//        opcSbtCd = Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn());
//
//        this.setContentPane(getJContentPane());
//        // フォーカストラヴァーサルポリシーを生成
//        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
//        // フォーカスオーダーを設定
//        order.addOrderComponent(contactSCompany);
//        order.addOrderComponent(contactSPost);
//        order.addOrderComponent(contactSName);
//        order.addOrderComponent(contactMCompany);
//        order.addOrderComponent(contactMPost);
//        order.addOrderComponent(contactMName);
//        order.addOrderComponent(mailKaisyaCheckBox);
//        order.addOrderComponent(mailKeitaiCheckBox);
//        order.addOrderComponent(mailJitakuCheckBox);
//        order.addOrderComponent(mailSubject);
//        order.addOrderComponent(jyuryouCheckBox);
//        order.addOrderComponent(sendFileBtn);
//        order.addOrderComponent(honbunTextArea.getTextArea());
//        order.addOrderComponent(sendBtn);
//        order.addOrderComponent(closeBtn);
//        this.setFocusTraversalPolicy(order);
//
//        // 送信ボタンを非活性にします。
//        getSendBtn().setEnabled(false);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面に値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setDisplay() {
      // IV-V1-2-1 削除開始
//        // サブタイトルの設定をします。
//        setSubTitle();
//        // タイトルの設定をします。
//        this.setTitle(FUNCTION_NAME + subName);
//
//        // 画面間パラメータを画面に設定します。
//        setParameter();
//
//        // 端末共通情報を取得します。
//        clientInfo = ClientCommonInfo.getInstance();
//        // 端末共通情報を画面に設定します。
//        setClientInfo();
//
//        // チェックボックスの制御をします。
//        setCheckBox();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]画面のサブタイトルを設定します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void setSubTitle() {
      // IV-V1-2-1 削除開始
//        // 連絡先区分
//        clChek = cp.getRenrakuKbn();
//        // 連絡先区分によりサブタイトルを設定する。
//        if (clChek == SupportRenrakuKbnCdConstants.NTTFFE_ORGANIZATION
//                || clChek == SupportRenrakuKbnCdConstants.NTTFFE_INDIVIDUAL) {
//            // 「NTT-F/FE」を設定します。
//            subName = TITLE_NTTFFE;
//        } else if (clChek == SupportRenrakuKbnCdConstants.CUSTOMER) {
//            // 「お客様」を設定します。
//            subName = TITLE_CUSTOMER;
//        } else if (clChek == SupportRenrakuKbnCdConstants.EPC) {
//            // 「電力会社」を設定します。
//            subName = TITLE_EPC;
//        } else if (clChek == SupportRenrakuKbnCdConstants.OTHER
//                    || clChek == SupportRenrakuKbnCdConstants.OTHERS) {
//            // 「その他」を設定します。
//            subName = TITLE_OTHER;
//        } else if (clChek == SupportRenrakuKbnCdConstants.MAKER) {
//            // 「メーカ」を設定します。
//            subName = TITLE_MAKER;
//        } else if (clChek == SupportRenrakuKbnCdConstants.SUPPLIER) {
//            // 「調達先」を設定します。
//            subName = TITLE_SUPPLIER;
//        } else if (clChek == SupportRenrakuKbnCdConstants.BUILDING) {
//            // 「ビル」を設定します。
//            subName = TITLE_BUILDING;
//        } else {
//            subName = "";
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]画面間パラメータを画面に設定します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void setParameter() {
      // IV-V1-2-1 削除開始
//        // 連絡先会社名称を表示します。
//        contactSCompany.setText(cp.getRenrakuCompNm());
//        // 連絡先部署名称を表示します。
//        contactSPost.setText(cp.getRenrakuBumnNm());
//        // 連絡先担当者名称を表示します。
//        contactSName.setText(cp.getRenrakuAiteNm());
//
//        // メールアドレスを表示します。
//        // 会社を設定します。
//        mailKaisyaLabel.setText(cp.getMailAddress(MAIL_COMPANY_INDEX));
//        // 自宅を設定します。
//        mailKeitaiLabel.setText(cp.getMailAddress(MAIL_MOBILE_INDEX));
//        // 携帯電話を設定します。
//        mailJitakuLabel.setText(cp.getMailAddress(MAIL_HOME_INDEX));
//
//        // CWK2-0023 FC 追加開始
//        // 送信ファイル内容
//        StringBuffer sbDisp = new StringBuffer();
//
//        // 遷移元画面が送信メッセージファイル設定対象の場合
//        if (isSetTransMessageFile()) {
//            // 送信メッセージファイル名を設定します。
//            htmlFileName = SupportContactUtil.makeHtmlFileName(FUNCTION_NAME);
//            // 送信ファイル内容テキストエリアに設定します。
//            sbDisp.append(htmlFileName + ClientUtil.LINE_SEPARATOR);
//
//            // 初回の場合、関連ファイルパラメータのインスタンスを生成します。
//            if (relatedFileCp == null) {
//                relatedFileCp = new RelatedFileCP();
//                // CWK2-0310 SI4 追加開始
//                relatedFileCp.setOpcKbn(opcSbtCd);
//                // CWK2-0310 SI4 追加終了
//            }
//            // 連絡系関連ファイル画面のパラメータをセットします。
//            // ファイル名
//            String[] strTmpFileName = {htmlFileName};
//            // CWK2-0310 SI4 修正開始
////            relatedFileCp.setTempFileName(strTmpFileName);
////            // ファイルパス（空文字をセット）
////            String[] strTmpFilePath = {TEMP_FILEPATH};
////            relatedFileCp.setTempFilePath(strTmpFilePath);
//            // XMLファイルとXSLTファイルを設定する。
//            String xmlFile = cp.getXmlTextMail();
//            String xsltFile = cp.getXslFileMail();
//            if (strTmpFileName[0] != null && !strTmpFileName[0].equals("")
//                    && xmlFile != null && !xmlFile.equals("")
//                    && xsltFile != null && !xsltFile.equals("")) {
//                relatedFileCp.setTempFileName(strTmpFileName);
//                relatedFileCp.setTempFilePath(new String[]{xmlFile});
//                relatedFileCp.setXsltFile(xsltFile);
//            }
//            relatedFileCp.setOpcKbn(opcSbtCd);
//            // CWK2-0310 SI4 修正終了
//        }
//        // CWK2-0023 FC 追加終了
//
//        // 添付ファイルを表示します。
//        if (cp.getTempFile() != null
//                && cp.getTempFile().size() > 0
//                && cp.getTempFileCnt() > 0) {
//
//            // 各変数の宣言と初期化をします。
//            // CWK2-0023 FC 削除行
////            StringBuffer sbDisp = new StringBuffer();
//            lstFilePath = new ArrayList();
//            // ファイル名称です。
//            String strFileName = null;
//            // ファイル名称（フルパス）
//            String strFilePath = null;
//            // ファイルの実体です。
//            File binaryFile = null;
//            // ファイル数分ループします。
//            for (int i = 0; i < cp.getTempFile().size(); i++) {
//                strFilePath = (String)cp.getTempFile().get(i);
//                // ファイルの存在チェック
//                binaryFile = new File(strFilePath);
//                // ファイルが存在する場合はファイル名を表示します。
//                if (binaryFile.exists()) {
//                    // ファイルパスを設定します。
//                    lstFilePath.add(strFilePath);
//                    // ファイル名を取得します。
//                    strFileName = strFilePath.substring(
//                            strFilePath.lastIndexOf(ClientUtil.FILE_SEPARATOR) + 1,
//                            strFilePath.length());
//                    // 送信ファイル内容テキストエリアに設定します。
//                    sbDisp.append(strFileName + ClientUtil.LINE_SEPARATOR);
//                }
//            }
//            // 初回の場合、関連ファイルパラメータのインスタンスを生成します。
//            if (relatedFileCp == null) {
//                relatedFileCp = new RelatedFileCP();
//                // CWK2-0310 SI4 追加開始
//                relatedFileCp.setOpcKbn(opcSbtCd);
//                // CWK2-0310 SI4 追加終了
//                // CWK2-0023 FC 削除行
////                relatedFileCp.setFuncMode(RelatedFileCP.FUNCMODE_CHOOSE);
//            }
//            relatedFileCp.setTempFilePath((String[]) lstFilePath.toArray(new String[0]));
//            // CWK2-0023 FC 削除行
////            fileTextArea.setText(sbDisp.toString());
//        }
//        // CWK2-0023 FC 追加開始
//        if (sbDisp != null && sbDisp.length() != 0) {
//            fileTextArea.setText(sbDisp.toString());
//            //v2_2-25 追加開始
//            //スクロールバーの表示位置を一番上に設定します。
//            fileTextArea.getTextArea().setCaretPosition(0);
//            //v2_2-25 追加終了
//        }
//        // CWK2-0023 FC 追加終了
//
//        //v2_2-25 追加開始
//        //起動元画面が監視系の場合、本文テキストエリアに初期値を設定します。
//        if (monitoringGamenFlg()) {
//            try {
//                //本文テキストエリアへ表示する初期値(Text)の作成
//                String htmlTextMonitor = getHtmlTextMonitor();
//                //本文テキストエリアに初期値を設定します。
//                honbunTextArea.setText(htmlTextMonitor);
//                //スクロールバーの表示位置を一番上に設定します。
//                honbunTextArea.getTextArea().setCaretPosition(0);
//
//            } catch (XsltHelperException e) {
//                // エラーログを出力します。
//                writeErrorLog(e , FILE_OUT_ERROR_MESSAGE , new String[]{sendFilePath});
//                // エラーダイアログを表示します。
//                String entryErrMsg = MessageHandlerUtil.getMessage(
//                        FILE_OUT_ERROR_MESSAGE, new String[]{sendFilePath});
//                errorDialog(FILE_OUT_ERROR_MESSAGE, entryErrMsg);
//            }
//        }
//        //v2_2-25 追加終了
//
//        //v2_2-25 追加開始
//        //ラベル("携帯へのメールは、本文が送信されません。")の出力制御を行います。
//        //コンストラクタでは画面IDを取得できないため、ここで出力制御を行います。
//        //起動元画面が監視系の場合、
//        if (monitoringGamenFlg()) {
//            //ラベル(「携帯へのメールは、本文が送信されません。」)を表示しない。
//            jyoukyouLabel.setText("");
//        }
//        //v2_2-25 追加終了
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] メール送信(起動元画面が監視系)用のHTML内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/29 v2_2-25 追加。</p>
     * @return メール送信用のHTML内容
     * @throws XsltHelperException XML変換に読み込みに失敗した場合
     */
    private String getHtmlTextMonitor()
        throws XsltHelperException {
      // IV-V1-2-1 削除開始
//
//        // パラメータです。
//        String xsltFileName = null;
//        String encode = null;
//
//        // XML内容です。
//        String xmlText = null;
//        // HTML内容です。
//        String htmlText = null;
//        // HTML内容(一時格納用)です。
//        String htmlTextTemp = null;
//
//        //v2_2-18 修正開始
//        // パラメータを取得します。
//        //xmlText = cp.getXmlTextIMode();
//        //xsltFileName = "XslMonitorText.xsl";
//        String gamenId = cp.getGamenId();
//
//        //停電監視表示画面の場合、
//        //XMLファイル内容（通常メール用）及びXSLTファイル名（通常メール用）を使用します。
//        if ("A280100".equals(gamenId)) {
//            xmlText = cp.getXmlTextMail();
//            if (XslFileNameConstants.MAIL_XSL_SUPPORT_01.equals(cp.getXslFileMail())) {
//                xsltFileName = MAIL_XSL_SUPPORT_TEXT_01;
//            }
//        } else {
//            xmlText = cp.getXmlTextIMode();
//            if (XslFileNameConstants.I_MODE_XSL_MONITOR_01.equals(cp.getXslFileIMode())) {
//                xsltFileName = IMODE_XSLT_NAME_MNTR_TEXT;
//            } else if (XslFileNameConstants.I_MODE_XSL_MONITOR_02.equals(cp.getXslFileIMode())) {
//                xsltFileName = IMODE_XSLT_NAME_MNTR_TEXT_02;
//            }
//        }
//        //v2_2-18 修正終了
//
//        // エンコードを設定します。
//        encode = OUT_ENCODE_UTF8;
//
//        // 本文がない場合は、本文欄に何も表示しません。
//        if (xmlText == null || xmlText.equals("")) {
//            return "";
//        }
//
//        try {
//            //v2_2-18 修正開始
//            ////発生,復旧日時の編集を行います。
//            //xmlText = setGenrecvDate(xmlText);
//
//            ////転送CDを設定します。
//            //xmlText = addForwardingCd(xmlText);
//
//            //停電監視表示画面は 発生日時、復旧日時、転送CDの形式編集は
//            //起動元画面で行うためここではしない。
//            if (!"A280100".equals(gamenId)) {
//                //発生及び復旧日時の編集を行います。
//                xmlText = setGenrecvDate(xmlText);
//
//                //B系警報発生状況一覧の場合は転送CDを設定しない。
//                if (!("A020700".equals(gamenId) || "A020800".equals(gamenId))) {
//                    //転送CDを設定します。
//                    xmlText = addForwardingCd(xmlText);
//                }
//            }
//            //v2_2-18 修正終了
//
//            //CW22-0258SI 追加開始
//            xmlText = setBillDate(xmlText);
//            //CW22-0258SI 追加終了
//
//            // 対応の共通クラスを呼び出します。
//            htmlTextTemp = SComXsltHelper.transform(xmlText, xsltFileName, encode);
//
//            // 半角全角変換を行います。
//            htmlText = toHalf(htmlTextTemp);
//
//            //v4-02 追加開始
//            if (MHH.isDebug()) {
//                MHH.debug("本文欄表示内容の変換・編集について");
//                MHH.debug("①変換時のXSLTファイル名 = " + xsltFileName);
//                MHH.debug("②変換元データ = " + xmlText);
//                MHH.debug("③変換結果 = " + htmlText);
//            }
//            //v4-02 追加終了
//
//            // 不要な文字列を削除します。
//            // (<?xml version="1.0" encoding="UTF-8"?>)
//            StringBuffer tmpBf = new StringBuffer(htmlText);
//            int startIndex = 0;
//            int endIndex = tmpBf.indexOf(">");
//            //CW42-1239 SI 修正開始
//            //htmlText = tmpBf.delete(startIndex, endIndex + 3).toString();
//            htmlText = tmpBf.delete(startIndex, endIndex + 1).toString();
//            //CW42-1239 SI 修正終了
//
//            // (LINESEPARATOR) XSLTでHTML変換しないため、改行が正しく認識されないため
//            // 固定文字列を埋め込むことで改行があると認識させ、その後その文字列を削除する。
//            StringBuffer lnBf = new StringBuffer(htmlText);
//            int lnFrom = lnBf.indexOf("LINESEPARATOR");
//            while (lnFrom != -1) {
//                lnBf.delete(lnFrom, lnFrom + "LINESEPARATOR".length());
//
//                lnFrom = lnBf.indexOf("LINESEPARATOR");
//            }
//
//            // (DALETELINESEPARATOR) 文字列が2個連続で並ぶと必要のない改行が入ってしまうため
//            // 必要のない改行が入る場所に固定文字列を埋め込むみ、その後その改行コード及び文字列を削除する。
//            //"DALETEBACK"の後ろにある改行コードを削除します。
//            int lnFromB = lnBf.indexOf("DALETEBACK");
//            while (lnFromB != -1) {
//                lnBf.delete(lnFromB, lnFromB + ("DALETEBACK" + "\r\n").length());
//
//                lnFromB = lnBf.indexOf("DALETEBACK");
//            }
//
//            //"DALETE"の前後にある改行コードを削除します。
//            int lnFromA = lnBf.indexOf("DALETE");
//            while (lnFromA != -1) {
//                //CW42-1239 SI 修正開始
//                //v4-02 修正開始
//                //lnBf.delete(lnFromA - ("\r\n").length(), lnFromA + ("DALETE" + "\r\n").length());
//                //int delStart = lnFromA - ("\r\n").length();
//                //if (delStart >= 0 && "\r\n".equals(lnBf.substring(delStart, lnFromA))) {
//                //    lnBf.delete(delStart, lnFromA + ("DALETE" + "\r\n").length());
//                //} else {
//                //    lnBf.delete(lnFromA, lnFromA + ("DALETE" + "\r\n").length());
//                //}
//                //v4-02 修正終了
//                lnBf.delete(lnFromA, lnFromA + ("DALETE" + "\r\n").length());
//                //CW42-1239 SI 修正終了
//                lnFromA = lnBf.indexOf("DALETE");
//            }
//
//            //"<"及び">"は"&lt;"及び"&gt;"に変換されるため、
//            //"&lt;"及び"&gt;"を"<"及び">"に置き換えます。
//            int lnFromLt = lnBf.indexOf("&lt;");
//            while (lnFromLt != -1) {
//                lnBf.replace(lnFromLt, lnFromLt + "&lt;".length(), "<");
//
//                lnFromLt = lnBf.indexOf("&lt;");
//            }
//            int lnFromGt = lnBf.indexOf("&gt;");
//            while (lnFromGt != -1) {
//                lnBf.replace(lnFromGt, lnFromGt + "&gt;".length(), ">");
//
//                lnFromGt = lnBf.indexOf("&gt;");
//            }
//
//            //v2_2-18 修正開始
//            ////計測タイトルの後の改行CDをひとつ削除します。
//            //lnBf.delete(lnBf.indexOf("■計測") + 3 , lnBf.indexOf("■計測") + 6);
//            //v2_2-18 修正終了
//
//            //CW42-1239 SI 追加開始
//            //文字が開始する前の改行を削除します。
//            while (lnBf.charAt(0) == '\r' || lnBf.charAt(0) == '\n') {
//                lnBf.delete(0, 1);
//            }
//            //CW42-1239 SI 追加終了
//
//            htmlText = lnBf.toString();
//
//            //CW42-1239 SI 追加開始
//            if (MHH.isDebug()) {
//                MHH.debug("④編集結果 = " + htmlText);
//            }
//            //CW42-1239 SI 追加終了
//
//        } catch (StringIndexOutOfBoundsException e) {
//            // 受領確認不正の場合です。
//            throw new XsltHelperException(e.getMessage(), e);
//        } catch (IllegalArgumentException e) {
//            // 引数不正の場合です。
//            throw new XsltHelperException(e.getMessage(), e);
//        }
//
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return htmlText;
      return null;
    }

    /**
     * <p>[概 要] 警報メール発生及び復旧日時用のデータを編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/30 v2_2-25 追加。</p>
     * @param strXML XML内容
     * @return 発生・復旧日時を付加したXML内容
     */
    private String setGenrecvDate(String strXML) {
      // IV-V1-2-1 削除開始
//
//        StringBuffer result = new StringBuffer();
//        result.append(strXML);
//
//        //yyyy/MM/dd HH:mm:ss又は(yyyy/MM/dd HH:mm:ss)(9999/Z9/Z9:99:99)を
//        //MM/dd HH:mm:ss(Z9/Z9:99:99)に編集します。
//        //発生日時の編集
//        String gendateAttrStart = "<data_gendate>";
//        String gendateAttrEnd = "</data_gendate>";
//        editGenrecvDate(result, gendateAttrStart, gendateAttrEnd);
//
//        //復旧日時の編集
//        String recvdateAttrStart = "<data_recvdate>";
//        String recvdateAttEndr = "</data_recvdate>";
//        editGenrecvDate(result, recvdateAttrStart, recvdateAttEndr);
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return result.toString();
      return null;
    }

    /**
     * <p>[概 要] 警報メール発生及び復旧日時用のデータを編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/02/08 v2_2-25 追加。</p>
     * @param result XML内容
     * @param genrecvDateAttrStart startタグ
     * @param genrecvDateAttrEnd endタグ
     * @return result 編集した発生日時又は復旧日時を付加したXML内容
     */
    private StringBuffer editGenrecvDate(
            StringBuffer result, String genrecvDateAttrStart, String genrecvDateAttrEnd) {
      // IV-V1-2-1 削除開始
//        //発生日時又は復旧日時のタグのインデックス
//        int indexDateAttrStart = result.indexOf(genrecvDateAttrStart);
//        int indexDateAttrEnd = result.indexOf(genrecvDateAttrEnd);
//
//        //発生日時又は復旧日時のタグが存在する場合、
//        if (indexDateAttrStart >= 0) {
//            int format =  (genrecvDateAttrStart + "YYYY/MM/DD HH:mm:ss").length();
//            int startIndex = 0;
//            int endIndex = 0;
//
//            //(YYYY/MM/DD HH:mm:ss)形式の場合、
//            if ((indexDateAttrEnd - indexDateAttrStart) == format) {
//                //削除用のインデックスを設定します。
//                startIndex = indexDateAttrStart + genrecvDateAttrStart.length();
//                endIndex = indexDateAttrStart + (genrecvDateAttrStart + "YYYY/").length();
//
//                //YYYY/MM/DD HH:mm:ss形式の場合、
//            } else if ((indexDateAttrEnd - indexDateAttrStart) > format) {
//                //削除用のインデックスを設定します。
//                startIndex = indexDateAttrStart + (genrecvDateAttrStart + "(").length();
//                endIndex = indexDateAttrStart + (genrecvDateAttrStart + "(YYYY/").length();
//            }
//            return result.delete(startIndex, endIndex);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return result;
      return null;
    }

    /**
     * <p>[概 要] 警報メール転送CD用のノードを付加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/30 v2_2-25 追加。</p>
     * @param strXML XML内容
     * @return 転送CDを付加したXML内容
     */
    private String addForwardingCd(String strXML) {
      // IV-V1-2-1 削除開始
//        // 編集用textのバッファ
//        StringBuffer txtbuffer = new StringBuffer();
//
//        // ブロック支店ＣＤ/県域ＣＤ/サービスセンタＣＤ(99/999/999)に編集します。
//        txtbuffer.append(editForwardingCd(cp.getSitenCd(), 2));
//        txtbuffer.append(editForwardingCd(cp.getEigyoCd(), 3));
//        txtbuffer.append(editForwardingCd(cp.getScCd(), 3));
//        if (txtbuffer.length() > 0) {
//            txtbuffer.delete(txtbuffer.length() - 1, txtbuffer.length());
//        }
//
//        StringBuffer result = new StringBuffer();
//        result.append(strXML);
//
//        // 転送CDを埋め込みます。
//        result.insert(result.indexOf("</imode>"), "<forwardingCd>" + txtbuffer.toString() + "</forwardingCd>");
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return result.toString();
      return null;

    }

    /**
     * <p>[概 要] XMLデータを編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/04/02 CW22-0258SI 追加。</p>
     * @param strXML XML内容
     * @return ビルを編集したXML内容
     */
    private String setBillDate(String strXML) {
      // IV-V1-2-1 削除開始
//        StringBuffer result = new StringBuffer();
//        result.append(strXML);
//
//        int indexBillStart = result.indexOf("<data_bill>");
//
//        //ビルタグがある場合、
//        if (indexBillStart >= 0) {
//            int deleteIndex = indexBillStart + "<data_bill>".length();
//            //ビルランク名称が"　"の場合、削除する。
//            if ("　".equals(result.substring(deleteIndex, deleteIndex + 1))) {
//                result.delete(deleteIndex, deleteIndex + 1);
//            }
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return result.toString();
      return null;
    }

    /**
     * <p>[概 要] 指定された桁数に"0"埋めされた値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/30 v2_2-25 追加。</p>
     * @param data 編集する値
     * @param size 桁数
     * @return editData 編集後のデータ
     */
    private String editForwardingCd(int data, int size) {
      // IV-V1-2-1 削除開始
//        String editData = "";
//        if (data != NullValueConstants.INT_NULL) {
//            editData = String.valueOf(data);
//            // 引数のsizeの長さになるまで左に"0"を埋めます。
//            for (int k = editData.length(); k < size; k++) {
//                editData = "0" + editData;
//            }
//            return editData + "/";
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return editData;
      return null;
    }

    /**
     * <p>[概要]端末共通情報を画面に設定します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void setClientInfo() {
      // IV-V1-2-1 削除開始
//        // 連絡元会社名称を表示します。
//        contactMCompany.setText(clientInfo.getCompanyNm());
//        // 連絡元部署名称を表示します。
//        contactMPost.setText(clientInfo.getBusyoNm());
//        // 連絡元担当者名称を表示します。
//        if (clientInfo.getPersonalUserName() != null) {
//            contactMName.setText(clientInfo.getPersonalUserName());
//        } else {
//            contactMName.setText(clientInfo.getUserName());
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]チェックボックスの可／不可を設定します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void setCheckBox() {
      // IV-V1-2-1 削除開始
//        // メールアドレスが設定されていない場合、チェックボックスを使用不可にします。
//        // 会社を設定します。
//        if (cp.getMailAddress(MAIL_COMPANY_INDEX) == null
//                || cp.getMailAddress(MAIL_COMPANY_INDEX).equals("")) {
//            mailKaisyaCheckBox.setEnabled(false);
//        }
//        // 自宅を設定します。
//        if (cp.getMailAddress(MAIL_MOBILE_INDEX) == null
//                || cp.getMailAddress(MAIL_MOBILE_INDEX).equals("")) {
//            mailKeitaiCheckBox.setEnabled(false);
//        }
//        // 携帯電話を設定します。
//        if (cp.getMailAddress(MAIL_HOME_INDEX) == null
//                || cp.getMailAddress(MAIL_HOME_INDEX).equals("")) {
//            mailJitakuCheckBox.setEnabled(false);
//        }
//
//        // NTT-F/FEでない場合、受領確認のチェックボックスを使用不可にします。
//        if (clChek != SupportRenrakuKbnCdConstants.NTTFFE_ORGANIZATION
//                && clChek != SupportRenrakuKbnCdConstants.NTTFFE_INDIVIDUAL) {
//            jyuryouCheckBox.setVisible(false);
//        }
//
//        // CWK2-0030 SI4 修正開始
//        if (SupportRenrakuKbnCdConstants.NTTFFE_ORGANIZATION == clChek) {
//            jyuryouCheckBox.setEnabled(false);
//        } else if (SupportRenrakuKbnCdConstants.NTTFFE_INDIVIDUAL == clChek) {
//            jyuryouCheckBox.setEnabled(true);
//        }
//        // CWK2-0030 SI4 修正終了
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  JPanel メインパネル
     */
    private BasePanel getJContentPane() {
      // IV-V1-2-1 削除開始
//        if (jContentPane == null) {
//            // メインパネルです。
//            jContentPane = new BasePanel();
//            jContentPane.setLayout(null);
//            // ラベルです。
//            jContentPane.add(getRenrakuSakiLabel(), null);
//            jContentPane.add(getRenrakuMotoLabel(), null);
//            jContentPane.add(getSubjectLabel(), null);
//            jContentPane.add(getMailKaisyaLabel(), null);
//            jContentPane.add(getMailKeitaiLabel(), null);
//            jContentPane.add(getMailJitakuLabel(), null);
//            jContentPane.add(getHonbunLabel(), null);
//            jContentPane.add(getJyoukyouLabel(), null);
//            // テキストフィールドです。
//            jContentPane.add(getContactSCompany());
//            jContentPane.add(getContactSPost());
//            jContentPane.add(getContactSName());
//            jContentPane.add(getContactMCompany());
//            jContentPane.add(getContactMPost());
//            jContentPane.add(getContactMName());
//            jContentPane.add(getMailSubject());
//            // テキストエリアです。
//            jContentPane.add(getHonbunTextArea(), null);
//            jContentPane.add(getFileTextArea(), null);
//            // ボタンです。
//            jContentPane.add(getCloseBtn(), null);
//            jContentPane.add(getSendBtn(), null);
//            jContentPane.add(getSendFileBtn(), null);
//            // ラジオボタンです。
//            jContentPane.add(getMailKaisyaCheckBox(), null);
//            jContentPane.add(getMailKeitaiCheckBox(), null);
//            jContentPane.add(getMailJitakuCheckBox(), null);
//            jContentPane.add(getJyuryouCheckBox(), null);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return jContentPane;
      return null;
    }

    /**
     * <p>[概 要] 連絡先ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先ラベル
     */
    private BaseLabel getRenrakuSakiLabel() {
      // IV-V1-2-1 削除開始
//        if (renrakuSakiLabel == null) {
//            renrakuSakiLabel = new BaseLabel();
//            renrakuSakiLabel.setBounds(12, 12, 80, 25);
//            renrakuSakiLabel.setText("連絡先：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return renrakuSakiLabel;
      return null;
    }

    /**
     * <p>[概 要] 連絡元ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡元ラベル
     */
    private BaseLabel getRenrakuMotoLabel() {
      // IV-V1-2-1 削除開始
//        if (renrakuMotoLabel == null) {
//            renrakuMotoLabel = new BaseLabel();
//            //v2_2-25 修正開始
//            //renrakuMotoLabel.setBounds(12, 136, 79, 25);
//            renrakuMotoLabel.setBounds(12, 105, 79, 25);
//            //v2_2-25 修正終了
//            renrakuMotoLabel.setText("連絡元：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return renrakuMotoLabel;
      return null;
    }

    /**
     * <p>[概 要] メールアドレス（会社）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メールアドレス（会社）ラベル
     */
    private BaseLabel getMailKaisyaLabel() {
      // IV-V1-2-1 削除開始
//        if (mailKaisyaLabel == null) {
//            mailKaisyaLabel = new BaseLabel();
//            //v2_2-25 修正開始
//            //mailKaisyaLabel.setBounds(213, 260, 320, 25);
//            mailKaisyaLabel.setBounds(298, 198, 320, 20);
//            //v2_2-25 修正終了
//            mailKaisyaLabel.setText("");
//            mailKaisyaLabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return mailKaisyaLabel;
      return null;
    }

    /**
     * <p>[概 要] メールアドレス（携帯電話）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メールアドレス（携帯電話）ラベル
     */
    private BaseLabel getMailKeitaiLabel() {
      // IV-V1-2-1 削除開始
//        if (mailKeitaiLabel == null) {
//            mailKeitaiLabel = new BaseLabel();
//            //v2_2-25 修正開始
//            //mailKeitaiLabel.setBounds(213, 291, 320, 25);
//            mailKeitaiLabel.setBounds(298, 227, 320, 20);
//            //v2_2-25 修正終了
//            mailKeitaiLabel.setText("");
//            mailKeitaiLabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return mailKeitaiLabel;
      return null;
    }

    /**
     * <p>[概 要] メールアドレス（自宅）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メールアドレス（自宅）ラベル
     */
    private BaseLabel getMailJitakuLabel() {
      // IV-V1-2-1 削除開始
//        if (mailJitakuLabel == null) {
//            mailJitakuLabel = new BaseLabel();
//            //v2_2-25 修正開始
//            //mailJitakuLabel.setBounds(213, 322, 320, 25);
//            mailJitakuLabel.setBounds(298, 256, 320, 20);
//            //v2_2-25 修正終了
//            mailJitakuLabel.setText("");
//            mailJitakuLabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return mailJitakuLabel;
      return null;
    }

    /**
     * <p>[概 要] 件名ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 件名ラベル
     */
    private BaseLabel getSubjectLabel() {
      // IV-V1-2-1 削除開始
//        if (subjectLabel == null) {
//            subjectLabel = new BaseLabel();
//            //v2_2-25 修正開始
//            //subjectLabel.setBounds(71, 353, 47, 25);
//            subjectLabel.setBounds(12, 287, 47, 25);
//            //v2_2-25 修正終了
//            subjectLabel.setText("件名 :");
//            subjectLabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return subjectLabel;
      return null;
    }

    /**
     * <p>[概 要] 本文ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 本文ラベル
     */
    private BaseLabel getHonbunLabel() {
      // IV-V1-2-1 削除開始
//        if (honbunLabel == null) {
//            honbunLabel = new BaseLabel();
//            //v2_2-25 修正開始
//            //honbunLabel.setBounds(71, 481, 47, 25);
//            honbunLabel.setBounds(12, 374, 47, 25);
//            //v2_2-25 修正終了
//            honbunLabel.setText("本文 :");
//            honbunLabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return honbunLabel;
      return null;
    }

    /**
     * <p>[概 要] 状態ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状態ラベル
     */
    private BaseLabel getJyoukyouLabel() {
      // IV-V1-2-1 削除開始
//        if (jyoukyouLabel == null) {
//            jyoukyouLabel = new BaseLabel();
//            //v2_2-25 修正開始
//            //jyoukyouLabel.setBounds(12, 547, 328, 25);
//            jyoukyouLabel.setBounds(12, 621, 328, 25);
//            //v2_2-25 修正終了
//            // CWK2-0052 PT2 修正開始
////            jyoukyouLabel.setText("");
//            jyoukyouLabel.setText("携帯へのメールは、本文が送信されません。");
//            // CWK2-0052 PT2 修正終了
//            jyoukyouLabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return jyoukyouLabel;
      return null;
    }

    /**
     * <p>[概 要] 受領確認チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受領確認チェックボックス
     */
    private BaseCheckBox getJyuryouCheckBox() {
      // IV-V1-2-1 削除開始
//        if (jyuryouCheckBox == null) {
//            jyuryouCheckBox = new BaseCheckBox();
//            jyuryouCheckBox.setText("受領確認要");
//            //v2_2-25 修正開始
//            //jyuryouCheckBox.setBounds(71, 384, 100, 25);
//            jyuryouCheckBox.setBounds(420, 169, 100, 25);
//            //v2_2-25 修正終了
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return jyuryouCheckBox;
      return null;
    }

    /**
     * <p>[概 要] メールアドレス（会社）チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メールアドレス（会社）チェックボックス
     */
    private BaseCheckBox getMailKaisyaCheckBox() {
      // IV-V1-2-1 削除開始
//        if (mailKaisyaCheckBox == null) {
//            mailKaisyaCheckBox = new BaseCheckBox();
//            mailKaisyaCheckBox.setText("メールアドレス（会社）    ：");
//            // v2_2-25 修正開始
//            //mailKaisyaCheckBox.setLocation(12, 260);
//            //mailKaisyaCheckBox.setSize(195, 25);
//            mailKaisyaCheckBox.setLocation(97, 198);
//            mailKaisyaCheckBox.setSize(195, 20);
//            //v2_2-25 修正終了
//            mailKaisyaCheckBox.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//
//                    // 激甚フラグチェック
//                    if (isGekijin(opcSbtCd)) {
//                        return;
//                    }
//                    changeTextActionPerformed();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return mailKaisyaCheckBox;
      return null;
    }


    /**
     * <p>[概 要] メールアドレス（携帯）チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メールアドレス（携帯）チェックボックス
     */
    private BaseCheckBox getMailKeitaiCheckBox() {
      // IV-V1-2-1 削除開始
//        if (mailKeitaiCheckBox == null) {
//            mailKeitaiCheckBox = new BaseCheckBox();
//            mailKeitaiCheckBox.setText("メールアドレス（携帯）    ：");
//            // v2_2-25 修正開始
//            //mailKeitaiCheckBox.setLocation(12, 291);
//            //mailKeitaiCheckBox.setSize(195, 25);
//            mailKeitaiCheckBox.setLocation(97, 227);
//            mailKeitaiCheckBox.setSize(195, 20);
//            //v2_2-25 修正終了
//            mailKeitaiCheckBox.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//
//                    // 激甚フラグチェック
//                    if (isGekijin(opcSbtCd)) {
//                        return;
//                    }
//                    changeTextActionPerformed();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return mailKeitaiCheckBox;
      return null;
    }

    /**
     * <p>[概 要] メールアドレス（自宅）チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メールアドレス（自宅）チェックボックス
     */
    private BaseCheckBox getMailJitakuCheckBox() {
      // IV-V1-2-1 削除開始
//        if (mailJitakuCheckBox == null) {
//            mailJitakuCheckBox = new BaseCheckBox();
//            mailJitakuCheckBox.setText("メールアドレス（自宅）    ：");
//            // v2_2-25 修正開始
//            //mailJitakuCheckBox.setLocation(12, 322);
//            //mailJitakuCheckBox.setSize(195, 25);
//            mailJitakuCheckBox.setLocation(97, 256);
//            mailJitakuCheckBox.setSize(195, 20);
//            //v2_2-25 修正終了
//            mailJitakuCheckBox.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//
//                    // 激甚フラグチェック
//                    if (isGekijin(opcSbtCd)) {
//                        return;
//                    }
//                    changeTextActionPerformed();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return mailJitakuCheckBox;
      return null;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先会社名称テキストフィールド
     */
    private BaseTextField getContactSCompany() {
      // IV-V1-2-1 削除開始
//        if (contactSCompany == null) {
//
//            contactSCompany = new BaseTextField();
//            // v2_2-25 修正開始
//            //contactSCompany.setBounds(12, 43, 250, 25);
//            contactSCompany.setBounds(97, 12, 250, 25);
//            //v2_2-25 修正終了
//            // 文字数制限です。
//            contactSCompany.setLimitLen(40, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactSCompany;
      return null;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先部署名称テキストフィールド
     */
    private BaseTextField getContactSPost() {
      // IV-V1-2-1 削除開始
//        if (contactSPost == null) {
//
//            contactSPost = new BaseTextField();
//            // v2_2-25 修正開始
//            //contactSPost.setBounds(12, 74, 370, 25);
//            contactSPost.setBounds(97, 43, 370, 25);
//            //v2_2-25 修正終了
//            // 文字数制限です。
//            contactSPost.setLimitLen(60, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactSPost;
      return null;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先担当者名称テキストフィールド
     */
    private BaseTextField getContactSName() {
      // IV-V1-2-1 削除開始
//        if (contactSName == null) {
//
//            contactSName = new BaseTextField();
//            // v2_2-25 修正開始
//            //contactSName.setBounds(12, 105, 190, 25);
//            contactSName.setBounds(97, 74, 190, 25);
//            //v2_2-25 修正終了
//            // 文字数制限です。
//            contactSName.setLimitLen(30, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactSName;
      return null;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡元会社名称テキストフィールド
     */
    private BaseTextField getContactMCompany() {
      // IV-V1-2-1 削除開始
//        if (contactMCompany == null) {
//
//            contactMCompany = new BaseTextField();
//            // v2_2-25 修正開始
//            //contactMCompany.setBounds(12, 167, 250, 25);
//            contactMCompany.setBounds(97, 105, 250, 25);
//            //v2_2-25 修正終了
//            // 文字数制限です。
//            contactMCompany.setLimitLen(40, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactMCompany;
      return null;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡元部署名称テキストフィールド
     */
    private BaseTextField getContactMPost() {
      // IV-V1-2-1 削除開始
//        if (contactMPost == null) {
//
//            contactMPost = new BaseTextField();
//            // v2_2-25 修正開始
//            //contactMPost.setBounds(12, 198, 370, 25);
//            contactMPost.setBounds(97, 136, 370, 25);
//            //v2_2-25 修正終了
//            // 文字数制限です。
//            contactMPost.setLimitLen(60, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactMPost;
      return null;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡者名称テキストフィールド
     */
    private BaseTextField getContactMName() {
      // IV-V1-2-1 削除開始
//        if (contactMName == null) {
//
//            contactMName = new BaseTextField();
//            // v2_2-25 修正開始
//            //contactMName.setBounds(12, 229, 190, 25);
//            contactMName.setBounds(97, 169, 190, 25);
//            //v2_2-25 修正終了
//            // 文字数制限です。
//            contactMName.setLimitLen(30, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactMName;
      return null;
    }

    /**
     * <p>[概 要] 件名フィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 件名テキストフィールド
     */
    private BaseTextField getMailSubject() {
      // IV-V1-2-1 削除開始
//        if (mailSubject == null) {
//
//            mailSubject = new BaseTextField();
//            // v2_2-25 修正開始
//            //mailSubject.setBounds(136, 353, 285, 25);
//            mailSubject.setBounds(97, 287, 370, 25);
//            //v2_2-25 修正終了
//            // 文字数制限です。
//            mailSubject.setLimitLen(40, false);
//            mailSubject.addKeyListener(new KeyListener() {
//                public void keyPressed(KeyEvent newE) {
//                }
//                public void keyReleased(KeyEvent newE) {
//                    changeTextActionPerformed();
//                }
//                public void keyTyped(KeyEvent newE) {
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return mailSubject;
      return null;
    }

    /**
     * <p>[概 要] 本文テキストエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 入力文字10000バイト制限です。</p>
     * @return 本文テキストエリア
     */
    private BaseTextArea getHonbunTextArea() {
      // IV-V1-2-1 削除開始
//        if (honbunTextArea == null) {
//            honbunTextArea = new BaseTextArea();
//            // v2_2-25 修正開始
//            //honbunTextArea.setBounds(136, 481, 285, 60);
//            honbunTextArea.setBounds(97, 374, 370, 241);
//            //v2_2-25 修正終了
//            // 文字数制限です。
//            // CWK2-0106 FC 修正開始
////            honbunTextArea.setLimitLen(200);
//            honbunTextArea.setLimitLen(10000);
//            // CWK2-0106 FC 修正終了
//            honbunTextArea.setEnabled(true);
//            honbunTextArea.getTextArea().addKeyListener (new KeyListener() {
//                public void keyReleased(KeyEvent newE) {
//                    changeTextActionPerformed();
//                }
//                public void keyPressed(KeyEvent newE) {
//                }
//                public void keyTyped(KeyEvent newE) {
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return honbunTextArea;
      return null;
    }

    /**
     * <p>[概 要] テキストエリアに変更あった場合の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void changeTextActionPerformed() {
      // IV-V1-2-1 削除開始
//        if ((mailKaisyaCheckBox.isSelected()
//                || mailKeitaiCheckBox.isSelected()
//                || mailJitakuCheckBox.isSelected())
//                && (honbunTextArea.getText() != null
//                && StringUtil.rtrim(honbunTextArea.getText()).length() > 0)
//                && (mailSubject.getText() != null
//                && StringUtil.rtrim(mailSubject.getText()).length() > 0)) {
//            // 送信ボタンを活性にします。
//            sendBtn.setEnabled(true);
//        } else {
//            // 送信ボタンを非活性にします。
//            sendBtn.setEnabled(false);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 送信ファイル内容テキストエリアを返します。</p>
     * <p>[詳 細] 入力文字10000バイト制限です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信ファイル内容テキストエリア
     */
    private BaseTextArea getFileTextArea() {
      // IV-V1-2-1 削除開始
//        if (fileTextArea == null) {
//            fileTextArea = new BaseTextArea();
//            fileTextArea.setLimitLen(10000);
//            // v2_2-25 修正開始
//            //fileTextArea.setBounds(136, 415, 285, 60);
//            fileTextArea.setBounds(97, 318, 370, 50);
//            //v2_2-25 修正終了
//            fileTextArea.setEditable(false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return fileTextArea;
      return null;
    }
    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 閉じるボタン
     */
    private BaseButton getCloseBtn() {
      // IV-V1-2-1 削除開始
//        if (closeBtn == null) {
//            closeBtn = new BaseButton("閉じる");
//            //v2_2-25 修正開始
//            //closeBtn.setLocation(420, 578);
//            closeBtn.setLocation(420, 652);
//            //v2_2-25 修正終了
//            // アクションリスナーに規定アダプターを追加します。
//            closeBtn.addActionListener(new CloseButtonActionAdapter(this));
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return closeBtn;
      return null;
    }

    /**
     * <p>[概 要] 送信ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 送信ボタン
     */
    private BaseButton getSendBtn() {
      // IV-V1-2-1 削除開始
//        if (sendBtn == null) {
//            sendBtn = new BaseButton("送 信");
//            sendBtn.setEnabled(false);
//            //v2_2-25 修正開始
//            //sendBtn.setLocation(12, 578);
//            sendBtn.setLocation(12, 652);
//            //v2_2-25 修正終了
//            sendBtn.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//
//                    // 初期処理フラグをオフにします。
//                    initFlg = false;
//
//                    // 激甚フラグチェック
//                    if (isGekijin(opcSbtCd)) {
//                        return;
//                    }
//                    sendBtnActnPerformed(e);
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      //return sendBtn;
      return null;
    }

    /**
     * <p>[概 要] 添付ファイルボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 添付ファイルボタン
     */
    private BaseButton getSendFileBtn() {
      // IV-V1-2-1 削除開始
//        if (sendFileBtn == null) {
//            //v2_2-25 修正開始
//            //sendFileBtn = new BaseButton("添付ファイル");
//            sendFileBtn = new BaseButton("添付");
//            sendFileBtn.setSize(68, 25);
//            //v2_2-25 修正終了
//            sendFileBtn.setEnabled(true);
//            //v2_2-25 修正開始
//            //sendFileBtn.setLocation(12, 415);
//            sendFileBtn.setLocation(12, 318);
//            //v2_2-25 修正終了
//            sendFileBtn.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    sendFileBtnActnPerformed(e);
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return sendFileBtn;
      return null;
    }

    /**
     * <p>[概 要] 添付ファイル押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    protected void sendFileBtnActnPerformed(ActionEvent e) {
      // IV-V1-2-1 削除開始
//        // 関連ファイル画面を呼び出します。
//        RelatedFileCL cl = new RelatedFileCL();
//        // 初回の場合、関連ファイルパラメータのインスタンスを生成します。
//        if (relatedFileCp == null) {
//            relatedFileCp = new RelatedFileCP();
//            // CWK2-0310 SI4 追加開始
//            relatedFileCp.setOpcKbn(opcSbtCd);
//            // CWK2-0310 SI4 追加終了
//            // CWK2-0023 FC 削除行
////            relatedFileCp.setFuncMode(RelatedFileCP.FUNCMODE_CHOOSE);
//        }
//        // CWK2-0023 追加開始
//        if (MHH.isDebug()) {
//            MHH.debug("メール送信→関連ファイル:" + relatedFileCp.toString());
//        }
//        // CWK2-0023 追加終了
//
//        // CWK2-0310 SI4 修正開始
////        cl.receiveParameter(this, relatedFileCp);
//        cl.setVisible(true);
//        cl.receiveParameter(this, relatedFileCp);
//        // CWK2-0310 SI4 修正終了
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 関連ファイル画面からの返却処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRelatedFile 関連ファイル画面パラメータ
     */
    public void relatedFileCallBack(RelatedFileCP newRelatedFile) {
      // IV-V1-2-1 削除開始
//        // 関連ファイル画面パラメータを設定します。
//        relatedFileCp = newRelatedFile;
//
//        // ファイル情報を取得します。
//        String[] aryFilePath = newRelatedFile.getTempFilePath();
//        // ファイル名称です。
//        String[] strFileName = newRelatedFile.getTempFileName();
//        // CWK2-0023 FC 追加開始
//        // 送信メッセージファイル（HTML）有無フラグ
//        boolean haveHtmlFileFlg = false;
//        // CWK2-0023 FC 追加終了
//
//        if (aryFilePath != null) {
//            // 各変数の宣言と初期化をします。
//            StringBuffer sbDisp = new StringBuffer();
//            lstFilePath = new ArrayList();
//
//            // ファイル数分ループします。
//            for (int i = 0; i < aryFilePath.length; i++) {
//                // CWK2-0023 FC 修正開始
////                // ファイルパスを設定します。
////                lstFilePath.add(aryFilePath[i]);
//
//                // 送信メッセージファイルの場合、ファイルパスを設定しません。
//                // 送信メッセージファイルは、呼び元画面が監視or定間画面で、
//                // 関連ファイル画面にて削除されない場合設定されています。
//                // CWK2-0310 SI4 修正開始
////                if (TEMP_FILEPATH.equals(aryFilePath[i])) {
//                if (strFileName[i].equals(htmlFileName)) {
//                // CWK2-0310 SI4 修正終了
//                    // 送信メッセージファイル名(メール送信-yyyyMMddHHmmss.html)を設定します。
//                    // 初期表示時に編集したファイル名と同じはずですが、上書きします。
//                    htmlFileName = strFileName[i];
//
//                    // 送信メッセージファイル（HTML）有無フラグを「有」にします。
//                    haveHtmlFileFlg = true;
//
//                } else {
//                    // ファイルパスを設定します。
//                    lstFilePath.add(aryFilePath[i]);
//                }
//                // CWK2-0023 FC 修正終了
//
//                // 送信ファイル内容テキストエリアに設定します。
//                sbDisp.append(strFileName[i] + ClientUtil.LINE_SEPARATOR);
//            }
//            fileTextArea.setText(sbDisp.toString());
//
//            // CWK2-0023 FC 追加開始
//            if (MHH.isDebug()) {
//                MHH.debug("関連ファイル画面から取得したファイルパス------>");
//                MHH.debug("aryFilePath.length = " + aryFilePath.length);
//                for (int i = 0; i < aryFilePath.length; i++) {
//                    MHH.debug("[" + i + "]"  + aryFilePath[i]);
//                }
//            }
//            // CWK2-0023 FC 追加終了
//        }
//
//        // CWK2-0023 FC 追加開始
//        // 初期表示時に送信メッセージファイル名(メール送信-yyyyMMddHHmmss.html)を編集したが、
//        // 関連ファイル画面にて削除された場合
//        if (htmlFileName != null && !haveHtmlFileFlg) {
//            // 送信メッセージファイル名を初期化します。
//            htmlFileName = null;
//        }
//        // CWK2-0023 FC 追加終了
      // IV-V1-2-1 削除終了

    }

    /**
     * <p>[概 要] 送信ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    protected void sendBtnActnPerformed(ActionEvent e) {
      // IV-V1-2-1 削除開始
//        // エラーメッセージ格納用です。
//        String entryErrMsg = "";
//
//        // 状況表示ラベルをクリアします。
//        // CWK2-0052 PT2 削除行
////        jyoukyouLabel.setText("");
//
//        try {
//            // 入力値チェックが問題ない場合は処理を行います。
//            if (inputCheck()) {
//                // リクエストBOを取得します。
//                MailReqBO req = getRequest();
//                // サーバ処理実行します。
//                SComEventThread thrd = new SComEventThread(this, req);
//                thrd.start();
//            }
//            sendBtn.setEnabled(true);
//            closeBtn.setEnabled(true);
//
//        } catch (FileNotFoundException ex) {
//            // エラーログを出力します。
//            writeErrorLog(ex , FILE_READ_ERROR_MESSAGE , new String[]{sendFilePath});
//            // エラーダイアログを表示します。
//            entryErrMsg = MessageHandlerUtil.getMessage(
//                    FILE_READ_ERROR_MESSAGE, new String[]{sendFilePath});
//            errorDialog(FILE_READ_ERROR_MESSAGE, entryErrMsg);
//        } catch (IOException ex) {
//            // エラーログを出力します。
//            writeErrorLog(ex , FILE_READ_ERROR_MESSAGE , new String[]{sendFilePath});
//            // エラーダイアログを表示します。
//            entryErrMsg = MessageHandlerUtil.getMessage(
//                    FILE_READ_ERROR_MESSAGE, new String[]{sendFilePath});
//            errorDialog(FILE_READ_ERROR_MESSAGE, entryErrMsg);
//        } catch (XsltHelperException ex) {
//            // エラーログを出力します。
//            writeErrorLog(ex , FILE_OUT_ERROR_MESSAGE , new String[]{sendFilePath});
//            // エラーダイアログを表示します。
//            entryErrMsg = MessageHandlerUtil.getMessage(
//                    FILE_OUT_ERROR_MESSAGE, new String[]{sendFilePath});
//            errorDialog(FILE_OUT_ERROR_MESSAGE, entryErrMsg);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 必須入力値のチェックをします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true/false
     */
    private boolean inputCheck() {
      // IV-V1-2-1 削除開始
//        // 返却値格納用です。
//        boolean result = true;
//        // エラーメッセージ格納用です。
//        String entryErrMsg = "";
//
//        // 入力チェックをします。
//        if (contactMName.getText().equals("")) {
//            entryErrMsg = entryErrMsg + MessageHandlerUtil.getMessage(
//                    INDISP_WARNING_DIALOG, new String[]{"連絡者名"}) + ClientUtil.LINE_SEPARATOR;
//        }
//        if (mailSubject.getText().equals("")) {
//            entryErrMsg = entryErrMsg + MessageHandlerUtil.getMessage(
//                    INDISP_WARNING_DIALOG, new String[]{"件名"}) + ClientUtil.LINE_SEPARATOR;
//        }
//        if (honbunTextArea.getText().equals("")) {
//            entryErrMsg = entryErrMsg + MessageHandlerUtil.getMessage(
//                    INDISP_WARNING_DIALOG, new String[]{"本文"}) + ClientUtil.LINE_SEPARATOR;
//        }
//
//        // エラーがあった場合、エラーダイアログを出力します。
//        // CWK2-0030SI4 修正開始
////        if (entryErrMsg != null && entryErrMsg != "") {
////            // エラーダイアログを表示します。
////            errorDialog(INDISP_WARNING_DIALOG, entryErrMsg);
////            result = false;
////        }
//        if (entryErrMsg != null && !"".equals(entryErrMsg)) {
//            // エラーダイアログを表示します。
//            errorDialog(INDISP_WARNING_DIALOG, entryErrMsg);
//            result = false;
//        }
//        // CWK2-0030SI4 修正終了
//        // チェック結果を返します。
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return result;
      return true;
    }

    /**
     * <p>[概 要] リクエストBOに値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リクエストメッセージ
     * @throws IOException ファイルの読み込みに失敗した場合
     * @throws XsltHelperException XML変換に読み込みに失敗した場合
     */
    private MailReqBO getRequest() throws IOException, XsltHelperException {
      // IV-V1-2-1 削除開始
//        // リクエストＢＯを作成します。
//        MailReqBO req = new MailReqBO();
//
//        // 共通部分を設定します。
//        // 東西ＯＰＣ区分を設定します。
//        req.setOpcSbtCd(opcSbtCd);
//        // 送信元機能名をセットします。
//        req.setSenderFunctionName(FUNCTION_NAME);
//        // DP1(デシジョンポイント１)の分岐タイプを設定します。
//        desisionType = AbstractSupportRequestMsgBO.DESISION_TYPE_P_1;
//        req.setDesisionType(desisionType);
//
//        // 画面間パラメータより取得します。
//        // 画面IDを設定します。
//        req.setGamenId(cp.getGamenId());
//        // 警報IDを設定します。
//        req.setKeihoId(cp.getKeihoId());
//        // ビルIDを設定します。
//        req.setBillId(cp.getBillId());
//        // 監視装置IDを設定します。
//        req.setSotiId(cp.getSotiId());
//        // 対応基本IDを設定します。
//        // CWK2-0023 FC 削除行
////        req.setTaiouId(cp.getTaiouId());
//        // 連絡先IDを設定します。
//        req.setRenrakuId(cp.getRenrakuId());
//        // 連絡先区分を設定します。
//        req.setRenrakuKbn(cp.getRenrakuKbn());
//
//        // 受領確認を設定します。
//        if (jyuryouCheckBox.isVisible()) {
//            req.setJyuryouCheck(jyuryouCheckBox.isSelected());
//        } else {
//            req.setJyuryouCheck(false);
//        }
//
//        // 画面内の情報を格納します。
//        // 件名を設定します。
//        req.setKenmei(mailSubject.getText());
//        // 記事を設定します。
//        // CWK2-0053 PT2 修正開始
////        req.setHonbun(honbunTextArea.getText());
//        req.setHonbun(toHalf(honbunTextArea.getText()));
//        // CWK2-0053 PT2 修正終了
//
//        // 連絡先会社名称を設定します。
//        req.setRenrakuCompNm(contactSCompany.getText());
//        // 連絡先部署名称を設定します。
//        req.setRenrakuBumnNm(contactSPost.getText());
//        // 連絡先相手名称を設定します。
//        req.setRenrakuAiteNm(contactSName.getText());
//
//        // 対応元会社名称を設定します。
//        req.setTaiouCompNm(clientInfo.getCompanyNm());
//        // 対応元部署名称を設定します。
//        req.setTaiouBumnNm(clientInfo.getBusyoNm());
//        // 対応元担当者名称を設定します。
//        if (clientInfo.getPersonalUserName() != null) {
//            req.setTaioumotoNm(clientInfo.getPersonalUserName());
//        } else {
//            req.setTaioumotoNm(clientInfo.getUserName());
//        }
//
//        // 実行者会社名称を設定します。
//        req.setJikkouCompNm(contactMCompany.getText());
//        // 実行者部署名称を設定します。
//        req.setJikkouBumnNm(contactMPost.getText());
//        // 実行者名称を設定します。
//        if (contactMName.getText() != null && !contactMName.getText().equals("")) {
//            req.setJikkouNm(contactMName.getText());
//        } else {
//            if (clientInfo.getPersonalUserName() != null) {
//                req.setJikkouNm(clientInfo.getPersonalUserName());
//            } else {
//                req.setJikkouNm(clientInfo.getUserName());
//            }
//        }
//
//        // メールアドレス、チェックボックスを設定します。
//        // メールアドレス（会社）が選択されている場合、会社のアドレスを設定します。
//        if (mailKaisyaCheckBox.isSelected()) {
//            req.setMailAddress(MAIL_COMPANY_INDEX, cp.getMailAddress(MAIL_COMPANY_INDEX));
//            req.setSendMailCheck(MAIL_COMPANY_INDEX, true);
//        }
//        // メールアドレス（携帯電話）が選択されている場合、携帯電話のアドレスを設定します。
//        if (mailKeitaiCheckBox.isSelected()) {
//            req.setMailAddress(MAIL_MOBILE_INDEX, cp.getMailAddress(MAIL_MOBILE_INDEX));
//            req.setSendMailCheck(MAIL_MOBILE_INDEX, true);
//        }
//        // メールアドレス（自宅）が選択されている場合、自宅のアドレスを設定します。
//        if (mailJitakuCheckBox.isSelected()) {
//            req.setMailAddress(MAIL_HOME_INDEX, cp.getMailAddress(MAIL_HOME_INDEX));
//            req.setSendMailCheck(MAIL_HOME_INDEX, true);
//        }
//
//        // 添付ファイルの情報を設定します。
//        setTempFileInfo(req);
//
//        // CWK2-0023 FC 修正開始
////        // HTML内容を設定します。
////        req.setHtmlText(getHtmlTextPC());
//
//        // 送信メッセージファイルが設定済みの場合
//        // （送信メッセージファイルは、呼び元画面が監視or定間画面で、
//        // 　関連ファイル画面にて削除されない場合設定されています。）
//        if (htmlFileName != null) {
//            // HTML内容を設定します。
//            req.setHtmlText(getHtmlTextPC());
//
//            // XML変換後HTMLファイル名を設定します。（項目名とは異なり、実際はXML未変換です。)
//            // 初期表示時に作成した送信メッセージファイル名をセットします。
//            req.setHtmlOutputFileName(htmlFileName);
//        } else {
//            // XML変換後HTMLファイル名を設定します。（項目名とは異なり、実際はXML未変換です。)
//            // 送信メッセージファイルが未設定の場合、空文字をセットします。
//            req.setHtmlOutputFileName("");
//        }
//        // CWK2-0023 FC 修正終了
//
//        // CWK2-0023 FC 修正開始
//        // HTML内容(iモード)を設定します。
//        // （送信メッセージファイルは、呼び元画面が監視or定間画面で、
//        // 　関連ファイル画面にて削除されない場合設定されています。）
//        if (htmlFileName != null) {
//            // CWK2-0300 SI4 修正開始
////          req.setHtmlTextIMode(getHtmlTextImode(req));
//
//            // HTML形式のHTML内容(iモード)
//            req.setHtmlTextIMode(getHtmlTextImode(req, HTML_FORM_HTML));
//            // テキスト形式のHTML内容(iモード)
//            req.setTextFrmHtmlTextIMode(getHtmlTextImode(req, HTML_FORM_TEXT));
//            // CWK2-0300 SI4 修正終了
//
//            // XML変換後HTMLファイル名を設定します。（項目名とは異なり、実際はXML未変換です。)
//            // 初期表示時に作成した送信メッセージファイル名をセットします。
//            req.setHtmlOutputFileName(htmlFileName);
//        } else {
//            // XML変換後HTMLファイル名を設定します。（項目名とは異なり、実際はXML未変換です。)
//            // 送信メッセージファイルが未設定の場合、空文字をセットします。
//            req.setHtmlOutputFileName("");
//        }
//        // CWK2-0023 FC 修正終了
//
//        // CWK2-0023 FC 削除開始
////        // ビル情報が設定されている場合、ビル情報をセットします。
////        if (cp.getBillInfo() != null && cp.getBillInfo().size() > 0) {
////            setBillList(req);
////        }
//        // CWK2-0023 FC 削除終了
//
//        // メーカの場合はメーカ情報を設定します。
//        if (cp.getRenrakuKbn() == SupportRenrakuKbnCdConstants.MAKER) {
//            // メーカ名CD(sophaiデータ:会社ＣＤ)をセットします。
//            req.setMakerCd(cp.getMakerCd());
//            // メーカ連絡先CD(sophaiデータ:メーカ連絡KEY)をセットします。
//            req.setMakerrenCd(cp.getMakerrenCd());
//        }
//
//        // 対応画面フラグを設定します。
//        req.setTaiouGamenFlg(cp.isTaiouGamenFlg());
//
//        // 端末情報からセット
//        // 端末種別名称を設定します。
//        req.setTermKindName(clientInfo.getTermKindName());
//        // 発行支店コード
//        int[] sitenhCd = clientInfo.getSitenCd();
//        if (sitenhCd != null) {
//            req.setHaSitenCd(sitenhCd[0]);
//        } else {
//            req.setHaSitenCd(NullValueConstants.INT_NULL);
//        }
//        // 発行者ユーザ区分
//        req.setHaUserKbnCd(clientInfo.getUserKbnCd());
//
//        // CWK2-0023 FC 追加開始
//        // 送信情報が設定されている場合、送信情報をセットします。
//        if (cp.getTransmitInfo() != null && cp.getTransmitInfo().length > 0) {
//            setSendInfo(req);
//        }
//        // CWK2-0023 FC 追加終了
//
//        // CWK2-0023 FC 削除開始
////        // エリア
////        if (cp.getSitenCd() != NullValueConstants.INT_NULL) {
////            req.setSitenCd(cp.getSitenCd());
////        }
////        // 県域
////        if (cp.getEigyoCd() != NullValueConstants.INT_NULL) {
////            req.setEigyoCd(cp.getEigyoCd());
////        }
////        // サービスセンタ
////        if (cp.getScCd() != NullValueConstants.INT_NULL) {
////            req.setScCd(cp.getScCd());
////        }
////        // ビル名称
////        if (cp.getBillTaNm() != null) {
////            req.setBillTaNm(cp.getBillTaNm());
////        }
////        // 設置フロアＣＤ
////        if (cp.getFloorCd() != NullValueConstants.INT_NULL) {
////            req.setFloorCd(cp.getFloorCd());
////        }
////        // 設置フロア名称
////        if (cp.getFloorTaNm() != null) {
////            req.setFloorTaNm(cp.getFloorTaNm());
////        }
////        // 警報内容
////        if (cp.getKeihouNm() != null) {
////            req.setKeihouNm(cp.getKeihouNm());
////        }
////        // 警報種別
////        if (cp.getKeihousbtNm() != null) {
////            req.setKeihousbtNm(cp.getKeihousbtNm());
////        }
////        // 資産管理事業所ＣＤ
////        if (cp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
////            req.setSisnjgshCd(cp.getSisnjgshCd());
////        }
////        // 資産管理会社ＣＤ（ビル）
////        if (cp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
////            req.setSisnkaiCd(cp.getSisnkaiCd());
////        }
////        // 資産管理会社ＣＤ（混在）
////        if (cp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
////            req.setSisnkaiSotaCd(cp.getSisnkaiSotaCd());
////        }
////        // 資産管理会社名称（混在）
////        if (cp.getSisnkaiTaNm() != null) {
////            req.setSisnkaiTaNm(cp.getSisnkaiTaNm());
////        }
////        // 対応分類名称
////        if (cp.getTaioubunruiNm() != null) {
////            req.setTaioubunruiNm(cp.getTaioubunruiNm());
////        }
////        // 対応装置名称
////        if (cp.getTaiouSotNm() != null) {
////            req.setTaiouSotNm(cp.getTaiouSotNm());
////        }
//        // CWK2-0023 FC 削除終了
//
//        // CWK2-0023 FC 追加開始
//        if (MHH.isDebug()) {
//            MHH.debug("メール送信画面・送信イベント→サーバ処理：" + req.toString());
//        }
//        // CWK2-0023 FC 追加終了
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return req;
      return null;
    }

//    /**
//     * <p>[概 要] ビル情報をリクエストBOに設定します。</p>
//     * <p>[詳 細] 画面間パラメータで受け取ったビル情報をリクエストBOに設定します。</p>
//     * <p>[備 考] 特にありません。</p>
//     * <p>[履 歴] CWK2-0023 FC 対応により削除。</p>
//     * @param req リクエストメッセージ
//     */
//    private void setBillList(MailReqBO req) {
//        // 次の画面へ渡すビル情報リスト
//        List billList = cp.getBillInfo();
//        for (int i = 0; i < billList.size(); i++) {
//            // CPのビル情報を取得します。
//            HashMap billCpMap = (HashMap)billList.get(i);
//
//            // BOに設定するビル情報を設定します。
//            HashMap billBoMap = new HashMap();
//            billBoMap.put(MailReqBO.TAIOU_ID, billCpMap.get(EPCContactListResBO.TAIOU_ID));
//            billBoMap.put(MailReqBO.KEIHO_ID, billCpMap.get(EPCContactListResBO.KEIHO_ID));
//
//            // BOに設定します。
//            req.addBillList(billBoMap);
//        }
//    }

    /**
     * <p>[概 要] 添付ファイル情報をリクエストBOに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * CWK2-0089 SI3により修正 OPT.CIO-1
     * @param req リクエストメッセージ
     * @throws IOException ファイルの読み込みに失敗した場合
     */
    private void setTempFileInfo(MailReqBO req) throws IOException {
      // IV-V1-2-1 削除開始
//        // CWK2-0023 FC 追加開始
//        // リクエスト設定用添付ファイル名です。
//        String[] reqFileName = null;
//        // リクエスト設定用ファイル実体です。
//        byte[][] reqFile = null;
//        // CWK2-0023 FC 追加終了
//
//        // 添付ファイルがある場合設定します。
//        if (lstFilePath != null && lstFilePath.size() > 0) {
//            // ファイル数を取得します。
//            int fileCnt = 0;
//            fileCnt = lstFilePath.size();
//
//            // 添付ファイル数を設定します。
//            req.setFileCnt(fileCnt);
//            // CWK2-0023 FC 削除開始
////            // ファイル実体格納用です。
////            HashMap hmFile = new HashMap();
//            // CWK2-0023 FC 削除終了
//            // ファイルの長さ格納用です。
//            int[] len = new int[fileCnt];
//            // ファイル名称です。
//            String strFileName = null;
//
//            // CWK2-0023 FC 追加開始
//            // リクエスト設定用添付ファイル名を生成します。
//            reqFileName = new String[fileCnt];
//            // リクエスト設定用ファイル実体を生成します。
//            reqFile = new byte[fileCnt][];
//            // CWK2-0023 FC 追加終了
//
//            // 添付ファイル名称、ファイルの実体、長さを取得します。
//            for (int i = 0; i < fileCnt; i++) {
//                // ファイル名を設定します。
//                sendFilePath = (String)lstFilePath.get(i);
//                // 添付ファイル名称を設定します。
//                strFileName = sendFilePath.substring(
//                        sendFilePath.lastIndexOf(ClientUtil.FILE_SEPARATOR) + 1,
//                        sendFilePath.length());
//                // CWK2-0023 FC 修正開始
////                req.setFilename(strFileName);
//                reqFileName[i] = strFileName;
//                // CWK2-0023 FC 修正終了
//
//                // ファイルの実体を設定します。
//                File binaryFile = new File(sendFilePath);
//                long ee = binaryFile.length();
//                len[i] = (int)ee;
//
//                FileInputStream fileinputstream = null;
//                // CWK2-0089 SI3 修正開始
////                 byte配列に格納してファイルの実体を送ります。
////                fileinputstream = new  FileInputStream(binaryFile);
////                byte[] bytearray = new byte[len[i]];
////                fileinputstream.read(bytearray);
////                // ファイル実体を格納します。
////                hmFile.put(strFileName, bytearray);
////                // クローズ処理をします。
////                fileinputstream.close();
//                try {
//                    // byte配列に格納してファイルの実体を送ります。
//                    fileinputstream = new  FileInputStream(binaryFile);
//                    byte[] bytearray = new byte[len[i]];
//                    fileinputstream.read(bytearray);
//                    // ファイル実体を格納します。
//                    // CWK2-0023 FC 修正開始
////                    hmFile.put(strFileName, bytearray);
//                    reqFile[i] = bytearray;
//                    // CWK2-0023 FC 修正終了
//                } finally {
//                    // クローズ処理をします。
//                    if (fileinputstream != null) {
//                        try {
//                            fileinputstream.close();
//                        } catch (IOException e) {
//                            // 警告ログを出力
//                            WarningLogHelper warningLogHelper = new WarningLogHelper();
//                            warningLogHelper.setExecutorName(FUNCTION_NAME);
//                            warningLogHelper.setUserId(clientInfo.getPersonalUserId());
//                            warningLogHelper.setMessageId("LZ00110");
//                            warningLogHelper.setException(e);
//                            warningLogHelper.writeLog();
//                        }
//                    }
//                }
//                // CWK2-0089 SI3 修正終了
//            }
//            // CWK2-0023 FC 修正開始
////            // ファイルの実態設定
////            req.setFile(hmFile);
//
//            // ファイルの名称設定
//            req.setFilename(reqFileName);
//            // ファイルの実態設定
//            req.setFile(reqFile);
//            // CWK2-0023 FC 修正終了
//
//            // ファイルの長さ設定
//            req.setFileLen(len);
//
//        } else {
//            // CWK2-0023 FC 追加開始
//            // リクエスト設定用添付ファイル名をサイズ０で生成します。
//            reqFileName = new String[0];
//            // リクエスト設定用ファイル実体をサイズ０で生成します。
//            reqFile = new byte[0][];
//
//            // ファイルの名称設定
//            req.setFilename(reqFileName);
//            // ファイルの実態設定
//            req.setFile(reqFile);
//            // CWK2-0023 FC 追加終了
//
//            // 添付ファイル数に０を設定します。
//            req.setFileCnt(TEMPFILE_NULL);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] メール送信(PC)用のHTML内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メール送信用のHTML内容
     * @throws XsltHelperException XML変換に読み込みに失敗した場合
     */
    private String getHtmlTextPC()
        throws XsltHelperException {
      // IV-V1-2-1 削除開始
//        // パラメータです。
//        String inputXml = null;
//        String xsltFileName = null;
//        // CWK2-0033 PT3 削除行
////        String encode = null;
//
//        // XML内容です。
//        String xmlText = null;
//        // HTML内容です。
//        String htmlText = null;
//        // HTML内容(一時格納用)です。
//        String htmlTextTemp = null;
//
//        // パラメータを取得します。
//        inputXml = cp.getXmlTextMail();
//        xsltFileName = cp.getXslFileMail();
//
//        // エンコードを設定します。
//        //encode = SComXsltHelper.OUT_ENCODE_MS932;
//        // CWK2-0033 PT3 削除行
////        encode = SComXsltHelper.OUT_ENCODE_SHIFT_JIS;
//
//        if (MHH.isDebug()) {
//            MHH.debug("PC用のXML内容 = " + inputXml);
//            MHH.debug("PC用のXSLTファイル名 = " + xsltFileName);
//        }
//
//        // 本文がない場合は、HTML作成処理をおこないません。
//        if (inputXml == null || inputXml.equals("")) {
//            return "";
//        }
//
//        try {
//            // XML内容を設定します。
//            xmlText = inputXml;
//            // CWK2-0033 PT3 修正開始
//            // 定間隔計測機能,運転状態機能,診断情報機能はDOMでUnicodeを使用しているため、UTF-8で変換します。
//            if (SupportContactScreenIdConstants.SCREEN_ID_TEIKAN_KEISOKU.equals(cp.getGamenId())
//             || SupportContactScreenIdConstants.SCREEN_ID_UNTEN.equals(cp.getGamenId())
//             || SupportContactScreenIdConstants.SCREEN_ID_SHINDAN.equals(cp.getGamenId())) {
//                // 対応の共通クラスを呼び出します。
//                htmlTextTemp = SComXsltHelper.transform(xmlText, xsltFileName, SComXsltHelper.OUT_ENCODE_UTF8);
//            // 定間隔計測機能以外はString文字列そのままを使用しているため、Shift_JISで変換します。
//            } else {
//                // 対応の共通クラスを呼び出します。
//                htmlTextTemp = SComXsltHelper.transform(xmlText, xsltFileName, SComXsltHelper.OUT_ENCODE_SHIFT_JIS);
//            }
//            // CWK2-0033 PT3 修正終了
//            // 半角全角変換を行います。
//            htmlText = toHalf(htmlTextTemp);
//
//        } catch (StringIndexOutOfBoundsException e) {
//            // 受領確認不正の場合です。
//            throw new XsltHelperException(e.getMessage(), e);
//        } catch (IllegalArgumentException e) {
//            // 引数不正の場合です。
//            throw new XsltHelperException(e.getMessage(), e);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return htmlText;
      return null;
    }

    /**
     * <p>[概 要] メール送信(iモード)用のHTML内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストメッセージ
     * @param form HTMLの形式(CWK2-0300 SI4 対応により追加)
     * @return メール送信用のHTML内容
     * @throws XsltHelperException XML変換に読み込みに失敗した場合
     */
    // CWK2-0300 SI4 修正開始
    //private String getHtmlTextImode(MailReqBO req)
    private String getHtmlTextImode(MailReqBO req, int form)
    // CWK2-0300 SI4 修正終了
        throws XsltHelperException {
      // IV-V1-2-1 削除開始
//        // パラメータです。
//        String inputXml = null;
//        String xsltFileName = null;
//        String encode = null;
//
//        // XML内容です。
//        String xmlText = null;
//        // HTML内容です。
//        String htmlText = null;
//        // HTML内容(一時格納用)です。
//        String htmlTextTemp = null;
//
//        // パラメータを取得します。
//        inputXml = cp.getXmlTextIMode();
//        xsltFileName = cp.getXslFileIMode();
//
//        // CWK2-0300 SI4 追加開始
//        // テキスト形式指定の場合
//        if (form == HTML_FORM_TEXT && xsltFileName != null) {
//            // XSLTファイル名(HTML形式用)に応じて、テキスト形式用のXSLTファイル名を取得します。
//            xsltFileName = getTextFormXsltFileName(xsltFileName);
//        }
//        // CWK2-0300 SI4 追加終了
//
//        // エンコードを設定します。
//        //CWK2-0001SI4 修正
////        encode = SComXsltHelper.OUT_ENCODE_SHIFT_JIS;
//        encode = OUT_ENCODE_UTF8;
//
//        if (MHH.isDebug()) {
//            if (form == HTML_FORM_TEXT) {
//                MHH.debug("iモード用のHTMLの形式 ->[テキスト形式]");
//            } else if (form == HTML_FORM_HTML) {
//                MHH.debug("iモード用のHTMLの形式 ->[HTML形式]");
//            }
//            MHH.debug("iモード用のXML内容 = " + inputXml);
//            MHH.debug("iモード用のXSLTファイル名 = " + xsltFileName);
//        }
//
//        // 本文がない場合は、HTML作成処理をおこないます。
//        if (inputXml == null || inputXml.equals("")) {
//            return null;
//        }
//
//        try {
//            // 受領確認の場合は受領確認用のノードを設定します。
//            if (jyuryouCheckBox.isVisible() && jyuryouCheckBox.isSelected()) {
//                xmlText = addWebUrl(inputXml);
//            } else {
//                xmlText = inputXml;
//            }
//            // 対応の共通クラスを呼び出します。
//            htmlTextTemp = SComXsltHelper.transform(xmlText, xsltFileName, encode);
//
//            // 半角全角変換を行います。
//            htmlText = toHalf(htmlTextTemp);
//
//            // CWK2-0300 SI4 追加開始
//            // テキスト形式指定の場合
//            if (form == HTML_FORM_TEXT) {
//                if (MHH.isDebug()) {
//                    MHH.debug("テキスト形式に変換前のHTML内容" + htmlText);
//                }
//                // 不要な文字列を削除します。
//                // (<?xml version="1.0" encoding="UTF-8"?>)
//                StringBuffer tmpBf = new StringBuffer(htmlText);
//                int startIndex = 0;
//                int endIndex = tmpBf.indexOf(">");
//                //CW42-1239 SI 修正開始
//                //htmlText = tmpBf.delete(startIndex, endIndex + 2).toString();
//                htmlText = tmpBf.delete(startIndex, endIndex + 1).toString();
//                //CW42-1239 SI 修正終了
//
//                // (LINESEPARATOR) XSLTでHTML変換しないため、改行が正しく認識されないため
//                // 固定文字列を埋め込むことで改行があると認識させ、その後その文字列を削除する。
//                StringBuffer lnBf = new StringBuffer(htmlText);
//                int lnFrom = lnBf.indexOf("LINESEPARATOR");
//                while (lnFrom != -1) {
//                    lnBf.delete(lnFrom, lnFrom + "LINESEPARATOR".length());
//                    lnFrom = lnBf.indexOf("LINESEPARATOR");
//                }
//
//                //CW42-1239 SI 追加開始
//                //文字が開始する前の改行を削除します。
//                while (lnBf.charAt(0) == '\r' || lnBf.charAt(0) == '\n') {
//                    lnBf.delete(0, 1);
//                }
//                //CW42-1239 SI 追加終了
//
//                htmlText = lnBf.toString();
//            }
//            // CWK2-0300 SI4 追加終了
//
//        } catch (StringIndexOutOfBoundsException e) {
//            // 受領確認不正の場合です。
//            throw new XsltHelperException(e.getMessage(), e);
//        } catch (IllegalArgumentException e) {
//            // 引数不正の場合です。
//            throw new XsltHelperException(e.getMessage(), e);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return htmlText;
      return null;
    }

    /**
     * <p>[概 要] 警報メールURL用のノードを付加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strXML XML内容
     * @return 警報メールURLを付加したXML内容
     */
    private String addWebUrl(String strXML) {
      // IV-V1-2-1 削除開始
//        StringBuffer result = new StringBuffer();
//
//        result.append(strXML);
//
//        // URLを埋め込みます。
//        result.insert(result.indexOf("<imode>") + 7,
//                "<imode_mail><anchor_url>" + MailReqBO.ALARM_MAIL_URL + "</anchor_url></imode_mail>");
//
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return result.toString();
      return null;
    }

    /**
     * <p>[概 要] 英数字列を半角文字に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strXml 変換文字列
     * @return 変換結果を返します。
     */
    private String toHalf(String strXml) {
      // IV-V1-2-1 削除開始
//        StringBuffer strBuf = new StringBuffer();
//        char ch;
//        for (int i = 0; i < strXml.length(); i++) {
//            ch = strXml.charAt(i);
//            if (ch >= 'ａ' && ch <= 'ｚ') {
//                ch += 'a' - 'ａ';
//            } else if (ch >= 'Ａ' && ch <= 'Ｚ') {
//                ch += 'A' - 'Ａ';
//            } else if (ch >= '０' && ch <= '９') {
//                ch += '0' - '０';
//            }
//            strBuf.append(ch);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return strBuf.toString();
      return null;
    }

    /**
     * <p>[概 要] Errorダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     */
    public void errorDialog(String messageId) {
      // IV-V1-2-1 削除開始
//        if (!this.isVisible()) {
//            this.setVisible(true);
//        }
//        // ダイアログを生成します。
//        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//        dialog = BaseDialog.createDialog(this, this.getTitle(),
//                sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                DialogConstants.MESSAGE_KIND_WARNING, messageId);
//
//        // CWK2-0310 SI4 削除行
////        daialogFlag = DAIALOG_FLG_ERR;
//        // ダイアログを表示します。
//        dialog.showDialog();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] Errorダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param massage メッセージに埋め込む文字列
     */
    public void errorDialog(String messageId, String massage) {
      // IV-V1-2-1 削除開始
//        if (!this.isVisible()) {
//            this.setVisible(true);
//        }
//        // ダイアログを生成します。
//        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//        dialog = BaseDialog.createDialog(this, this.getTitle(),
//                sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                DialogConstants.MESSAGE_KIND_WARNING, messageId, massage);
//
//        // CWK2-0310 SI4 削除行
////        daialogFlag = DAIALOG_FLG_ERR;
//        // ダイアログを表示します。
//        dialog.showDialog();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] Errorダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param massage メッセージに埋め込む文字列(配列)
     */
    public void errorMultiMsgDialog(String messageId, String[] massage) {
      // IV-V1-2-1 削除開始
//        if (!this.isVisible()) {
//            this.setVisible(true);
//        }
//        // ダイアログを生成します。
//        dialog = BaseDialog.createDialog(this, this.getTitle(),
//                ClientUtil.SYSTEM_DATE_FORMAT.format(new Date()),
//                DialogConstants.BUTTON_KIND_OK,
//                DialogConstants.MESSAGE_KIND_WARNING, messageId, massage);
//
//        // ダイアログを表示します。
//        dialog.showDialog();
      // IV-V1-2-1 削除終了
    }
    /**
     * <p>[概 要] Errorログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e エラーログの出力原因となった例外
     * @param messageId メッセージID
     */
    public void writeErrorLog(Exception e, String messageId) {
      // IV-V1-2-1 削除開始
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(this.getTitle());
//        logHelper.setMessageId(messageId);
//        logHelper.setException(e);
//        logHelper.writeLog();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] Errorログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e エラーログの出力原因となった例外
     * @param messageId メッセージID
     * @param massage メッセージに埋め込む文字列
     */
    public void writeErrorLog(Exception e, String messageId, String[] massage) {
      // IV-V1-2-1 削除開始
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(this.getTitle());
//        logHelper.setMessageId(messageId);
//        logHelper.setException(e);
//        logHelper.setMessageValues(massage);
//        logHelper.writeLog();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 激甚フラグチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtKbn 東西OPC識別コード
     * @return チェック結果
     */
    private boolean isGekijin(int opcSbtKbn) {
      // IV-V1-2-1 削除開始
//        if ((opcSbtKbn == OpsSbtCdConstants.EAST
//            && ClientCommonInfo.getInstance().getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)
//            || (opcSbtKbn == OpsSbtCdConstants.WEST
//                && ClientCommonInfo.getInstance().getWestOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)) {
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            dialog = BaseDialog.createDialog(this,
//                    this.getTitle(),
//                    sdf.format(new Date()),
//                    DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_ERROR,
//                    "CZ00116");
//
//            // ダイアログを表示します。
//            dialog.showDialog();
//            return true;
//        }
      // IV-V1-2-1 削除終了
        return false;
    }

    /**
     * <p>[概 要] 送信メッセージファイルを設定するかどうかを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0023 FC 対応により追加。</p>
     * @return チェック結果
     */
    private boolean isSetTransMessageFile() {
      // IV-V1-2-1 削除開始
//        // 画面ID
//        String gamenId = cp.getGamenId();
//        if (MHH.isDebug()) {
//            MHH.debug("呼び元の画面ID = " + gamenId);
//        }
//
//        // 画面IDが以下の場合
//        //v2_2-25 修正開始
//        if (gamenId != null
//            //&& (SupportContactScreenIdConstants.SCREEN_ID_KEIHO_SHYOSAI.equals(gamenId)             // A010200 警報確認詳細
//            //    || SupportContactScreenIdConstants.SCREEN_ID_KOSYO_LIST.equals(gamenId)             // A020100 故障発生状況一覧
//            //    || SupportContactScreenIdConstants.SCREEN_ID_KOSYO_LIST_FLT.equals(gamenId)         // A020200 故障発生状況一覧（フィルタ）
//            //    || SupportContactScreenIdConstants.SCREEN_ID_TEIDEN_LIST.equals(gamenId)            // A020300 停電発生状況一覧
//            //    || SupportContactScreenIdConstants.SCREEN_ID_TEIDEN_LIST_FLT.equals(gamenId)        // A020400 停電発生状況一覧（フィルタ）
//            //    || SupportContactScreenIdConstants.SCREEN_ID_TSUSHIN_ABNML_LIST.equals(gamenId)     // A020500 通信異常発生状況一覧
//            //    || SupportContactScreenIdConstants.SCREEN_ID_TSUSHIN_ABNML_LIST_FIT.equals(gamenId) // A020600 通信異常発生状況一覧（フィルタ）
//            //    || SupportContactScreenIdConstants.SCREEN_ID_B_KEIHO_LIST.equals(gamenId)           // A020700 B系警報発生状況一覧
//            //    || SupportContactScreenIdConstants.SCREEN_ID_B_KEIHO_LIST_FLT.equals(gamenId)       // A020800 B系警報発生状況一覧（フィルタ）
//            //    || SupportContactScreenIdConstants.SCREEN_ID_BUIL_SYOSAI.equals(gamenId)            // A021200 ビル状況詳細
//            //    || SupportContactScreenIdConstants.SCREEN_ID_BUIL_LIST.equals(gamenId)              // A021000 ビル状況一覧
//            //    || SupportContactScreenIdConstants.SCREEN_ID_BUIL_LIST_FLT.equals(gamenId)          // A021100 ビル状況一覧（フィルタ）
//            //    || SupportContactScreenIdConstants.SCREEN_ID_TEIKAN_KEISOKU.equals(gamenId)         // C080100 定間隔計測情報表示
//            //    || SupportContactScreenIdConstants.SCREEN_ID_UNTEN.equals(gamenId)                  // C090200 運転状態情報表示
//            //    || SupportContactScreenIdConstants.SCREEN_ID_SHINDAN.equals(gamenId)                // C100100 診断情報表示
//            //)
//            && (SupportContactScreenIdConstants.SCREEN_ID_BUIL_LIST.equals(gamenId)           // A021000 ビル状況一覧
//                || SupportContactScreenIdConstants.SCREEN_ID_BUIL_LIST_FLT.equals(gamenId)    // A021100 ビル状況一覧（フィルタ）
//                || SupportContactScreenIdConstants.SCREEN_ID_TEIKAN_KEISOKU.equals(gamenId)   // C080100 定間隔計測情報表示
//                || SupportContactScreenIdConstants.SCREEN_ID_UNTEN.equals(gamenId)            // C090200 運転状態情報表示
//                || SupportContactScreenIdConstants.SCREEN_ID_SHINDAN.equals(gamenId)          // C100100 診断情報表示
//            )
//        //v2_2-25 修正終了
//
//        ) {
//            return true;
//        }
      // IV-V1-2-1 削除終了
        return false;
    }

    /**
     * <p>[概 要] 送信情報をリクエストBOに設定します。</p>
     * <p>[詳 細] 画面間パラメータで受け取った送信情報をリクエストBOに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0023 FC 対応により追加。</p>
     * @param req リクエストメッセージ
     */
    private void setSendInfo(MailReqBO req) {
      // IV-V1-2-1 削除開始
//        // 画面受取パラメータより送信情報を取得
//        MailTransmissionInfo[] mailTrnsInfoCp = cp.getTransmitInfo();
//
//        // リクエスト情報となる送信情報の生成
//        MailSendInformation[] mailSendInfo = new MailSendInformation[mailTrnsInfoCp.length];
//
//        // リクエスト情報の送信情報に画面受取パラメータの送信情報（対応基本ID、警報ID）を移送
//        for (int i = 0; i < mailTrnsInfoCp.length; i++) {
//            mailSendInfo[i] = new MailSendInformation(mailTrnsInfoCp[i].getTaiouId(),
//                                                    mailTrnsInfoCp[i].getKeihoId());
//        }
//        // BOに設定します。
//        req.setMailSendInfo(mailSendInfo);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] iモード用XSLTファイル名（テキスト形式用）を取得します。</p>
     * <p>[詳 細] iモード用XSLTファイル名（HTML形式用）に応じて取得します。</p>
     * <p>        ①定間隔計測情報（HTML形式用）の場合、定間隔計測情報（テキスト形式用）。</p>
     * <p>        ②警報情報（HTML形式用）の場合、警報情報（テキスト形式用）。</p>
     * <p>        ③上記以外の場合、NULL（ありえないパターン）</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0300 SI4 対応により追加。</p>
     * @param xsltFileName XSLTファイル名
     * @return XSLTファイル名（テキスト形式用）
     */
    private String getTextFormXsltFileName(String xsltFileName) {
      // IV-V1-2-1 削除開始
//        // XSLTファイル名が定間隔計測情報（HTML形式用）の場合
//        if (IMODE_XSLT_NAME_CTRL_HTML.equals(xsltFileName)) {
//            // 定間隔計測情報（テキスト形式用）のXSLTファイル名
//            return IMODE_XSLT_NAME_CTRL_TEXT;
//
//        // XSLTファイル名が警報情報（HTML形式用）の場合
//        } else if (IMODE_XSLT_NAME_MNTR_HTML.equals(xsltFileName)) {
//            // 警報情報（テキスト形式用）のXSLTファイル名
//            return IMODE_XSLT_NAME_MNTR_TEXT;
//        }
//        // それ以外のファイル名の場合、NULL
      // IV-V1-2-1 削除終了
        return null;
    }

    /**
     * <p>[概 要] 起動元画面が監視系であるかの判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-25 対応により追加。</p>
     * @return チェック結果
     */
    private boolean monitoringGamenFlg() {
      // IV-V1-2-1 削除開始
//        String gamenId = cp.getGamenId();
//        // 起動元画面が監視系であるか判定
//        if (gamenId != null
//                && (gamenId.equals("A010200")           // A010200 警報確認詳細
//                        || gamenId.equals("A020100")    // A020100 故障発生状況一覧
//                        || gamenId.equals("A020200")    // A020200 故障発生状況一覧（フィルタ）
//                        || gamenId.equals("A020500")    // A020500 通信異常発生状況一覧
//                        || gamenId.equals("A020600")    // A020600 通信異常発生状況一覧（フィルタ）
//                        || gamenId.equals("A020700")    // A020700 B系警報発生状況一覧
//                        || gamenId.equals("A020800")    // A020800 B系警報発生状況一覧（フィルタ）
//                        //v2_2-18 修正開始
//                        //|| gamenId.equals("A021200"))   // A021200 ビル状況詳細
//                        || gamenId.equals("A021200")    // A021200 ビル状況詳細
//                        || gamenId.equals("A280100"))   // A280100 停電監視表示
//                        //v2_2-18 修正終了
//        ) {
//            return true;
//        }
      // IV-V1-2-1 削除終了
        return false;
    }
}

/*
 * $Log: MailContactCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
