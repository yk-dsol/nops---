package jp.co.ntt_f.ops.client.support.support.supportcontact.faxcontact;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
// CWK2-0022 FC 削除開始
//import java.util.Calendar;
// CWK2-0022 FC 削除終了
import java.util.Date;
// CWK2-0022 FC 削除開始
//import java.util.HashMap;
//import java.util.List;
// CWK2-0022 FC 削除終了

// CWK2-0145SI4 追加開始
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
// CWK2-0145SI4 追加終了
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0089 SI3 修正開始
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// CWK2-0089 SI3 修正終了
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.control.ICsMessageListener;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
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
// CWK2-0022 FC 修正開始
//import jp.co.ntt_f.ops.client.support.support.supportbasic.relatedfile.IRelatedFileCallBack;
//import jp.co.ntt_f.ops.client.support.support.supportbasic.relatedfile.RelatedFileCL;
//import jp.co.ntt_f.ops.client.support.support.supportbasic.relatedfile.RelatedFileCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.common.SupportContactScreenIdConstants;
import jp.co.ntt_f.ops.client.support.support.supportcontact.common.SupportContactUtil;
import jp.co.ntt_f.ops.client.support.support.supportcontact.sendfile.IRelatedFileCallBack;
import jp.co.ntt_f.ops.client.support.support.supportcontact.sendfile.RelatedFileCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.sendfile.RelatedFileCP;
// CWK2-0022 FC 修正終了
// CWK2-0022 FC 削除開始
//import jp.co.ntt_f.ops.client.support.support.supportcontact.custcontactlistofbill.CustContactListOfBillCL;
//import jp.co.ntt_f.ops.client.support.support.supportcontact.custcontactlistofequip.CustContactListOfEquipCL;
//import jp.co.ntt_f.ops.client.support.support.supportcontact.epccontactlist.EPCContactListCL;
//import jp.co.ntt_f.ops.client.support.support.supportcontact.makercontactlist.MakerContactListCL;
//import jp.co.ntt_f.ops.client.support.support.supportcontact.nttffecontactlist.NTTFFEContactListCL;
// CWK2-0022 FC 削除終了
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SupportRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
// CWK2-0022 FC 削除開始
//import jp.co.ntt_f.ops.message.cs.support.supportcontact.epccontactlist.EPCContactListResBO;
// CWK2-0022 FC 削除終了
import jp.co.ntt_f.ops.message.cs.support.supportcontact.faxcontact.FaxReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.faxcontact.FaxResBO;
// CWK2-0022 FC 追加開始
import jp.co.ntt_f.ops.message.cs.support.supportcontact.faxcontact.FaxSendInformation;
// CWK2-0022 FC 追加終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] FAX送信画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/02/17 CWK2-0089 SI3 対応。
 *            2006/04/10 CWK2-0091 SI4 対応。
 *            2006/04/25 CWK2-0176 SI4 対応。
 *            2006/04/29 CWK2-0145 SI4 対応。
 *            2006/05/23 CWK2-0022 FC  対応。
 *            2006/06/05 CWK2-0310 SI4 対応。
 *            2007/02/15 v2_2-18,25    変更。
 *            2012/06/25 II-V1-5-7     変更。
 *            2026/03/12 IV-V1-2-1 削除</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信 初版
 * @author 2006/02/17 武正 貴嗣 CWK2-0089 SI3
 * @author 2006/04/10 辻本 雅章 CWK2-0091 SI4
 * @author 2006/04/25 辻本 雅章 CWK2-0176 SI4
 * @author 2006/04/29 武正 貴嗣 CWK2-0145 SI4
 * @author 2006/05/23 森 美也子 CWK2-0022 FC
 * @author 2006/06/05 和泉 龍   CWK2-0310 SI4 関連ファイル上限値対応
 * @author 2007/02/15 松島 寿 　v2_2-18,25 変更
 * @author 2012/06/25 林 範そく II-V1-5-7 変更
 * @author 2026/03/12 久保田 萌美 IV-V1-2-1 削除
 */
public class FaxContactCL extends AbstractSupportFrame
            implements ICsMessageListener, IParameterReceiver, IMessageReceiver, IRelatedFileCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FaxContactCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDにFAX送信の画面IDを設定します。
     */
    private static final String FUNCTION_ID = "F020607";

    /**
     * 機能名にFAX送信の画面名を設定します。
     */
    private static final String FUNCTION_NAME = "FAX送信";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(FaxContactCL.class);

    /**
     * 添付ファイルの最大バイト数です。(100MB);
     */
    public static final int MAX_FILE_LEN = 100000000;

    /**
     * タイトル（NTT-F/FE）です。
     */
    // v2_2-25 変更開始
    //private static final String TITLE_NTTFFE = "（NTT-F/FE）";
    private static final String TITLE_NTTFFE = "（社内）";
    // v2_2-25 変更終了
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
     * 処理後のWindowsファイルの扱いです。 ※コントロールファイルは常に削除（2）
     */
    private static final String DONEDOC_DEL = "2";
    /**
     * カバーシートの種類です。(1：日本語（3：FAXSPOOLの登録カバーシート）)
     */
    private static final String CVR_TYPE_JAPAN = "1";
    /**
     * 日本語または英語のカバーシートのみを送付する場合のモードです。（0：ノーマル）
     */
    private static final String CVR_MODE_NOMAL = "0";
    // CWK2-0022 FC 削除開始
//   /**
//    * コントロールファイルのデータ無しです。
//    */
//   private static final String NO_DATA = "－";
//
//    /**
//     * ファイル名の区切り文字です。
//     */
//    private static final String FILE_SEPARATOR = "-";
//
//    /**
//     * ファイル名に使われる日時のフォーマットです。
//     */
//    private static final String DATE_FORMAT = "yyyyMMddHHmmss";
//
//    /**
//     * htmlファイルの拡張子です。
//     */
//    private static final String EXTENSION_HTML = ".html";
    // CWK2-0022 FC 削除終了

    /**
     * 添付ファイル無しです。
     */
    private static final int TEMPFILE_NULL = 0;

    // CWK2-0022 FC 削除開始
//    /**
//     * FAX送信のメッセージＩＤです。
//     */
//    private static final String FAX_SEND_MESSAGE = "CF26006";
//
//    /**
//     * ファイル容量オーバーのメッセージＩＤです。
//     */
//    private static final String FILE_SIZE_OVER = "CF26020";
    // CWK2-0022 FC 削除終了

    /**
     * 必須入力エラーのメッセージＩＤです。
     */
    private static final String INDISP_WARNING_DIALOG = "CZ00001";

    /**
     * ファイル読み込みエラーのメッセージＩＤです。
     */
    private static final String FILE_READ_ERROR_MESSAGE = "CZ00021";

    /**
     * 設定情報不足のメッセージＩＤです。
     */
    private static final String FAXNO_NOTHING_MESSAGE = "CF26041";

    // CWK2-0145SI4 修正開始
    /**
     * 検索結果が削除された場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_DEL = "CZ00121";
    // CWK2-0145SI4 修正終了
    // CWK2-0310 SI4 削除開始
//    /**
//     * 親画面です。
//     */
//    private AbstractFrame parentFrame = null;
    // CWK2-0310 SI4 削除終了

    /**
     * パネルです。
     */
    private BasePanel jContentPane = null;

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
     * 件名です。
     */
    private BaseLabel subjectLabel = null;
    /**
     * 連絡先FAX番号です。
     */
    private BaseLabel renrakuSakiFaxLabel = null;
    /**
     * 記事です。
     */
    private BaseLabel kijiLabel = null;
    /**
     * FAX番号です。
     */
    private BaseLabel faxNumLabel = null;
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
     * FAX件名です。
     */
    private BaseTextField faxSubject = null;

    /**
     * 記事内容テキストエリアです。
     */
    private BaseTextArea kijiTextArea = null;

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
     * 送信ファイルパスです。
     */
    private String sendFilePath = null;

    /**
     * 画面表示判断変数です。(連絡先区分)
     */
    private int clChek = 0;

    /**
     * 画面名格納変数です。（連絡先区分名）
     */
    private String subName = null;

    // CWK2-0022 FC 削除開始
//    /**
//     * コントロールファイル格納ディレクトリパスです。
//     */
//    private String sendfilePath = null;
//
//    /**
//     * 添付ファイル格納ディレクトリパスです。
//     */
//    private String spoolworkPath = null;
    // CWK2-0022 FC 削除終了

    /**
     * 添付ファイル名です。
     */
    private ArrayList lstFilePath = new ArrayList();

    /**
     * 前画面からのパラメータです。
     */
    private FaxContactCP cp = null;

    /**
     * 関連ファイル画面のパラメータです。
     */
    private RelatedFileCP relatedFileCp = null;

    /**
     * 端末共通情報を保持しておきます。
     */
    private ClientCommonInfo clientInfo = null;

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * デシジョンポイント１の分岐タイプです。
     */
    private int desisionType = NullValueConstants.INT_NULL;

    /**
     * HTML内容です。
     */
    private String htmlFileName = null;

    /**
     * ＦＡＸ番号未設定時エラー。
     */
    private boolean isFaxErrorFlg = false;

    // CWK2-0310 SI4 削除開始
//    // CWK2-0022 FC 追加開始
//    /**
//     * 送信メッセージファイル設定時の仮のファイルパスです。
//     */
//    private static final String TEMP_FILEPATH = "";
//    // CWK2-0022 FC 追加終了
    // CWK2-0310 SI4 削除終了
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
//        cp = (FaxContactCP)newParameter;
//
//        // 東西OPC識別CDを設定します。
//        if (cp.getOpcSbtCd() != NullValueConstants.INT_NULL) {
//            opcSbtCd = cp.getOpcSbtCd();
//        }
//        // 画面に画面間パラメータの値を設定します。
//        setDisplay();
//
//        // 画面IDが以下の場合、件名取得処理を行います。
//        String gamenId = cp.getGamenId();
//        if (gamenId != null
//                && (gamenId.equals("A010200")      // A010200 警報確認詳細
//                     || gamenId.equals("A020100")  // A020100 故障発生状況一覧
//                     || gamenId.equals("A020200")  // A020200 故障発生状況一覧（フィルタ）
//                     // v2_2-18 変更開始
//                     //|| gamenId.equals("A020300")  // A020300 停電発生状況一覧
//                     //|| gamenId.equals("A020400")  // A020400 停電発生状況一覧（フィルタ）
//                     || gamenId.equals("A280100")  // A280100 停電監視
//                     // v2_2-28 変更終了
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
//                     // II-V1-5-7 変更開始
//                     //|| gamenId.equals(FaxReqBO.GAMEN_ID_TIZU)) // 地図表示
//                     )
//                     // II-V1-5-7 変更終了
//        ) {
//            // 件名を検索します。
//            // リクエストBOを生成します。
//            FaxReqBO req = new FaxReqBO();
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
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FaxContactCL() {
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
//        // 初期表示エラーの場合のみ、ダイアログが閉じたときに画面クローズをする。
//        if (isFaxErrorFlg) {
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
//                FaxResBO res = (FaxResBO)message;
//                faxSubject.setText(res.getSubject());
//            } else {
//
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
//                // CWK2-0176 SI4 修正終了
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
//        //this.setBounds(0, 0, 442, 569);
//        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 442, 569));
//        // CS間メッセージのリスナーを登録します。
//        SupportCsMessageDispatcher.getInstance().addCsMessageListener(this);
//
//        // 東西OPC識別CDを設定します。
//        // デフォルトは共通端末情報から取得します。
//        opcSbtCd = Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn());
//
//        this.setContentPane(getJContentPane());
//        // フォーカストラヴァーサルポリシーを生成します。
//        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
//        // フォーカスオーダーを設定します。
//        order.addOrderComponent(contactSCompany);
//        order.addOrderComponent(contactSPost);
//        order.addOrderComponent(contactSName);
//        order.addOrderComponent(contactMCompany);
//        order.addOrderComponent(contactMPost);
//        order.addOrderComponent(contactMName);
//        order.addOrderComponent(faxSubject);
//        // JTextAreaにフォーカスオーダーを設定します。
//        order.addOrderComponent(kijiTextArea.getTextArea());
//        order.addOrderComponent(sendFileBtn);
//        order.addOrderComponent(sendBtn);
//        order.addOrderComponent(closeBtn);
//        this.setFocusTraversalPolicy(order);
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
//        // FAX番号が設定されていない場合、画面を閉じる処理を行う。
//        if (faxNumLabel.getText() == null || faxNumLabel.getText().equals("")) {
//            String entryErrMsg = MessageHandlerUtil.getMessage(
//                    FAXNO_NOTHING_MESSAGE, new String[]{"FAX番号", FUNCTION_NAME + subName});
//            errorDialog(FAXNO_NOTHING_MESSAGE, entryErrMsg);
//            isFaxErrorFlg = true;
//        }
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
//        // FAX番号を表示します。
//        faxNumLabel.setText(cp.getFaxNum());
//
//        // CWK2-0022 FC 追加開始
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
//            // CWK2-0310 SI4 修正終了
//        }
//        // CWK2-0022 FC 追加終了
//
//        // 添付ファイルを表示します。
//        if (cp.getTempFile() != null
//                && cp.getTempFile().size() > 0
//                && cp.getTempFileCnt() > 0) {
//
//            // 各変数の宣言と初期化をします。
//            // CWK2-0022 FC 削除行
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
//                    //  ファイル内容テキストエリアに設定します。
//                    sbDisp.append(strFileName + ClientUtil.LINE_SEPARATOR);
//                }
//            }
//            // 初回の場合、関連ファイルパラメータのインスタンスを生成します。
//            if (relatedFileCp == null) {
//                relatedFileCp = new RelatedFileCP();
//                // CWK2-0310 SI4 追加開始
//                relatedFileCp.setOpcKbn(opcSbtCd);
//                // CWK2-0310 SI4 追加終了
//                // CWK2-0022 FC 削除行
////                relatedFileCp.setFuncMode(RelatedFileCP.FUNCMODE_CHOOSE);
//            }
//            relatedFileCp.setTempFilePath((String[]) lstFilePath.toArray(new String[0]));
//            // CWK2-0022 FC 削除行
////            fileTextArea.setText(sbDisp.toString());
//        }
//        // CWK2-0022 FC 追加開始
//        if (sbDisp != null && sbDisp.length() != 0) {
//            fileTextArea.setText(sbDisp.toString());
//        }
//        // CWK2-0022 FC 追加終了
      // IV-V1-2-1 削除終了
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
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  BasePanel メインパネル
     */
    private BasePanel getJContentPane() {
      // IV-V1-2-1 削除開始
//        if (jContentPane == null) {
//            // メインパネルを設定します。
//            jContentPane = new BasePanel();
//            jContentPane.setLayout(null);
//            jContentPane.setSize(479, 548);
//
//            // ラベルを設定します。
//            jContentPane.add(getRenrakuSakiLabel(), null);
//            jContentPane.add(getRenrakuMotoLabel(), null);
//            jContentPane.add(getSubjectLabel(), null);
//            jContentPane.add(getRenrakuSakiFaxLabel(), null);
//            jContentPane.add(getKijiLabel(), null);
//            jContentPane.add(getFaxNumLabel(), null);
//            jContentPane.add(getJyoukyouLabel(), null);
//            // テキストフィールドを設定します。
//            jContentPane.add(getContactSName(), null);
//            jContentPane.add(getContactSPost(), null);
//            jContentPane.add(getContactSCompany(), null);
//            jContentPane.add(getContactMName(), null);
//            jContentPane.add(getContactMPost(), null);
//            jContentPane.add(getContactMCompany(), null);
//            jContentPane.add(getFaxSubject(), null);
//            // テキストエリアを設定します。
//            jContentPane.add(getKijiTextArea(), null);
//            jContentPane.add(getFileTextArea(), null);
//            // ボタンを設定します。
//            jContentPane.add(getSendFileBtn(), null);
//            jContentPane.add(getCloseBtn(), null);
//            jContentPane.add(getSendBtn(), null);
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
//            renrakuMotoLabel.setBounds(12, 136, 79, 25);
//            renrakuMotoLabel.setText("連絡元：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return renrakuMotoLabel;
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
//            subjectLabel.setBounds(71, 291, 47, 25);
//            subjectLabel.setText("件名 :");
//            subjectLabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return subjectLabel;
      return null;
    }

    /**
     * <p>[概 要] 連絡先FAX番号ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先FAX番号ラベル
     */
    private BaseLabel getRenrakuSakiFaxLabel() {
      // IV-V1-2-1 削除開始
//        if (renrakuSakiFaxLabel == null) {
//            renrakuSakiFaxLabel = new BaseLabel();
//            renrakuSakiFaxLabel.setBounds(54, 260, 108, 25);
//            renrakuSakiFaxLabel.setText("FAX番号 :");
//            renrakuSakiFaxLabel.setHorizontalTextPosition(javax.swing.SwingConstants.TRAILING);
//            renrakuSakiFaxLabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return renrakuSakiFaxLabel;
      return null;
    }

    /**
     * <p>[概 要] 記事ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 記事ラベル
     */
    private BaseLabel getKijiLabel() {
      // IV-V1-2-1 削除開始
//        if (kijiLabel == null) {
//            kijiLabel = new BaseLabel();
//            kijiLabel.setBounds(71, 322, 46, 25);
//            kijiLabel.setText("記事 :");
//            kijiLabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return kijiLabel;
      return null;
    }

    /**
     * <p>[概 要] FAX番号ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return FAX番号ラベル
     */
    private BaseLabel getFaxNumLabel() {
      // IV-V1-2-1 削除開始
//        if (faxNumLabel == null) {
//            faxNumLabel = new BaseLabel();
//            faxNumLabel.setBounds(136, 260, 284, 25);
//            faxNumLabel.setText("");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return faxNumLabel;
      return null;
    }

    /**
     * <p>[概 要] 状況表示ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状況表示ラベル
     */
    private BaseLabel getJyoukyouLabel() {
      // IV-V1-2-1 削除開始
//        if (jyoukyouLabel == null) {
//            jyoukyouLabel = new BaseLabel();
//            jyoukyouLabel.setBounds(12, 474, 313, 25);
//            jyoukyouLabel.setText("");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return jyoukyouLabel;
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
//            // 文字数制限を設定します。
//            contactMCompany.setBounds(12, 167, 250, 25);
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
//            // 文字数制限を設定します。
//            contactMPost.setBounds(12, 198, 370, 25);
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
//            // 文字数制限を設定します。
//            contactMName.setBounds(12, 229, 190, 25);
//            contactMName.setLimitLen(30, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactMName;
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
//            // 文字数制限を設定します。
//            contactSCompany.setBounds(12, 43, 250, 25);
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
//            // 文字数制限を設定します。
//            contactSPost.setBounds(12, 74, 370, 25);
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
//            // 文字数制限を設定します。
//            contactSName.setBounds(12, 105, 190, 25);
//            contactSName.setLimitLen(30, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactSName;
      return null;
    }

    /**
     * <p>[概 要] 件名フィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 件名テキストフィールド
     */
    private BaseTextField getFaxSubject() {
      // IV-V1-2-1 削除開始
//        if (faxSubject == null) {
//
//            faxSubject = new BaseTextField();
//            // 文字数制限を設定します。
//            faxSubject.setBounds(136, 291, 284, 25);
//            faxSubject.setLimitLen(40, false);
//            faxSubject.addKeyListener(new KeyListener() {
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
      // return faxSubject;
      return null;
    }

    /**
     * <p>[概 要] 記事内容テキストエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 記事内容テキストエリア
     */
    private BaseTextArea getKijiTextArea() {
      // IV-V1-2-1 削除開始
//        if (kijiTextArea == null) {
//            kijiTextArea = new BaseTextArea();
//            kijiTextArea.setLimitLen(200);
//            kijiTextArea.setBounds(136, 322, 284, 80);
//            kijiTextArea.setEnabled(true);
//            kijiTextArea.getTextArea().addKeyListener (new KeyListener() {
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
      // return kijiTextArea;
      return null;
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
//            // 基本的にはデフォルトサイズを使用して下さい。
//            fileTextArea.setLimitLen(10000);
//            fileTextArea.setBounds(136, 408, 284, 60);
//            fileTextArea.setEditable(false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return fileTextArea;
      return null;
    }

    /**
     * <p>[概 要] テキストエリアに変更あった場合の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void changeTextActionPerformed() {
      // IV-V1-2-1 削除開始
//        if ((kijiTextArea.getText() != null
//                && StringUtil.rtrim(kijiTextArea.getText()).length() > 0)
//                && (faxSubject.getText() != null
//                && StringUtil.rtrim(faxSubject.getText()).length() > 0)) {
//            // 送信ボタンを活性にします。
//            sendBtn.setEnabled(true);
//        } else {
//            // 送信ボタンを非活性にします。
//            sendBtn.setEnabled(false);
//        }
      // IV-V1-2-1 削除終了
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
//            closeBtn.setLocation(310, 505);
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
//            sendBtn.setLocation(12, 505);
//            sendBtn.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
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
      // return sendBtn;
      return null;
    }

    /**
     * <p>[概 要] 送信ファイルボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 送信ファイルボタン
     */
    private BaseButton getSendFileBtn() {
      // IV-V1-2-1 削除開始
//        if (sendFileBtn == null) {
//            sendFileBtn = new BaseButton("送信ファイル");
//            sendFileBtn.setEnabled(true);
//            sendFileBtn.setLocation(12, 408);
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
     * <p>[概 要] 送信ファイルボタン押下時の処理を行います。</p>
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
//            // CWK2-0022 FC 削除行
////            relatedFileCp.setFuncMode(RelatedFileCP.FUNCMODE_CHOOSE);
//        }
//        // CWK2-0022 FC 削除行
////        relatedFileCp.setFuncMode(RelatedFileCP.FUNCMODE_CHOOSE);
//        // CWK2-0022 追加開始
//        if (MHH.isDebug()) {
//            MHH.debug("FAX送信→関連ファイル:" + relatedFileCp.toString());
//        }
//        // CWK2-0022 追加終了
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
//        // CWK2-0022 FC 追加開始
//        // 送信メッセージファイル（HTML）有無フラグ
//        boolean haveHtmlFileFlg = false;
//        // CWK2-0022 FC 追加終了
//
//
//        if (aryFilePath != null) {
//            // 各変数の宣言と初期化をします。
//            StringBuffer sbDisp = new StringBuffer();
//            lstFilePath = new ArrayList();
//
//            // ファイル数分ループします。
//            for (int i = 0; i < aryFilePath.length; i++) {
//                // CWK2-0022 FC 修正開始
////              // ファイルパスを設定します。
////              lstFilePath.add(aryFilePath[i]);
//
//                // 送信メッセージファイルの場合、ファイルパスを設定しません。
//                // 送信メッセージファイルは、呼び元画面が監視or定間画面で、
//                // 関連ファイル画面にて削除されない場合設定されています。
//                // CWK2-0310 SI4 修正開始
////                if (TEMP_FILEPATH.equals(aryFilePath[i])) {
//                if (strFileName[i].equals(htmlFileName)) {
//                // CWK2-0310 SI4 修正終了
//                    // 送信メッセージファイル名(FAX送信-yyyyMMddHHmmss.html)を設定します。
//                    // 初期表示時に編集したファイル名と同じはずですが、一応上書きします。
//                    htmlFileName = strFileName[i];
//
//                    // 送信メッセージファイル（HTML）有無フラグを「有」にします。
//                    haveHtmlFileFlg = true;
//                } else {
//                    // ファイルパスを設定します。
//                    lstFilePath.add(aryFilePath[i]);
//                }
//                // CWK2-0022 FC 修正終了
//                // 送信ファイル内容テキストエリアに設定します。
//                sbDisp.append(strFileName[i] + ClientUtil.LINE_SEPARATOR);
//            }
//            fileTextArea.setText(sbDisp.toString());
//
//            // CWK2-0022 FC 追加開始
//            if (MHH.isDebug()) {
//                MHH.debug("関連ファイル画面から取得したファイルパス------>");
//                MHH.debug("aryFilePath.length = " + aryFilePath.length);
//                for (int i = 0; i < aryFilePath.length; i++) {
//                    MHH.debug("[" + i + "]"  + aryFilePath[i]);
//                }
//            }
//            // CWK2-0022 FC 追加終了
//        }
//
//        // CWK2-0022 FC 追加開始
//        // 初期表示時に送信メッセージファイル名(FAX送信-yyyyMMddHHmmss.html)を編集したが、
//        // 関連ファイル画面にて削除された場合
//        if (htmlFileName != null && !haveHtmlFileFlg) {
//            // 送信メッセージファイル名を初期化します。
//            htmlFileName = null;
//        }
//        // CWK2-0022 FC 追加終了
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
//        jyoukyouLabel.setText("");
//
//        try {
//            // 入力値チェックが問題ない場合は処理を行います。
//            if (inputCheck()) {
//                // リクエストBOを取得します。
//                FaxReqBO req = getRequest();
//                // サーバ処理実行します。
//                SComEventThread thrd = new SComEventThread(this, req);
//                thrd.start();
//            }
//        } catch (IOException ex) {
//            // エラーログを出力します。
//            writeErrorLog(ex , FILE_READ_ERROR_MESSAGE , new String[]{sendFilePath});
//            // エラーダイアログを表示します。
//            entryErrMsg = MessageHandlerUtil.getMessage(
//                    FILE_READ_ERROR_MESSAGE, new String[]{sendFilePath});
//            errorDialog(FILE_READ_ERROR_MESSAGE, entryErrMsg);
//        } catch (XsltHelperException ex) {
//            // エラーログを出力します。
//            writeErrorLog(ex , FILE_READ_ERROR_MESSAGE , new String[]{sendFilePath});
//            // エラーダイアログを表示します。
//            entryErrMsg = MessageHandlerUtil.getMessage(
//                    FILE_READ_ERROR_MESSAGE, new String[]{sendFilePath});
//            errorDialog(FILE_READ_ERROR_MESSAGE, entryErrMsg);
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
//        if (faxSubject.getText().equals("")) {
//            entryErrMsg = entryErrMsg + MessageHandlerUtil.getMessage(
//                    INDISP_WARNING_DIALOG, new String[]{"件名"}) + ClientUtil.LINE_SEPARATOR;
//        }
//        if (kijiTextArea.getText().equals("")) {
//            entryErrMsg = entryErrMsg + MessageHandlerUtil.getMessage(
//                    INDISP_WARNING_DIALOG, new String[]{"記事"}) + ClientUtil.LINE_SEPARATOR;
//        }
//
//        // エラーがあった場合、エラーダイアログを出力します。
//        if (entryErrMsg != null && entryErrMsg != "") {
//            // エラーダイアログを表示します。
//            errorDialog(INDISP_WARNING_DIALOG, entryErrMsg);
//            result = false;
//        }
//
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
    private FaxReqBO getRequest() throws IOException, XsltHelperException {
      // IV-V1-2-1 削除開始
//        // リクエストＢＯを作成します。
//        FaxReqBO req = new FaxReqBO();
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
//        // CWK2-0022 FC 削除開始
////        // 対応基本IDを設定します。
////        req.setTaiouId(cp.getTaiouId());
//        // CWK2-0022 FC 削除終了
//        // 連絡先IDを設定します。
//        req.setRenrakuId(cp.getRenrakuId());
//        // 連絡先区分を設定します。
//        req.setRenrakuKbn(cp.getRenrakuKbn());
//
//        // 画面内の情報を格納します。
//        // 件名を設定します。
//        req.setKenmei(faxSubject.getText());
//        // 記事を設定します。
//        req.setKiji(kijiTextArea.getText());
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
//        // FAX番号を設定します。
//        req.setFaxNum(cp.getFaxNum());
//
//        // 添付ファイル情報を設定します。
//        setTempFileInfo(req);
//
//        // CWK2-0022 FC 修正開始
////        // HTML内容を設定します。
////        getHtmlText(req);
//
//        // 送信メッセージファイル名（FAX送信-yyyyMMddHHmmss.html）が設定されている場合
//        if (htmlFileName != null) {
//            // HTML内容を設定します。
//            getHtmlText(req);
//        }
//        // CWK2-0022 FC 修正終了
//
//        // コントロールファイルを設定します。
//        req.setSendFile(getControlFile());
//
//        // CWK2-0022 FC 削除開始
////        // ビル情報が設定されている場合、ビル情報をセットします。
////        if (cp.getBillInfo() != null && cp.getBillInfo().size() > 0) {
////            setBillList(req);
////        }
//        // CWK2-0022 FC 削除終了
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
//        // CWK2-0022 FC 追加開始
//        // 送信情報が設定されている場合、送信情報をセットします。
//        if (cp.getTransmitInfo() != null && cp.getTransmitInfo().length > 0) {
//            setSendInfo(req);
//        }
//        // CWK2-0022 FC 追加終了
//
//        // CWK2-0022 FC 削除開始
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
////        // ビルID
////        if (cp.getBillId() != null) {
////            req.setBillId(cp.getBillId());
////        }
////        // 監視装置ID
////        if (cp.getSotiId() != null) {
////            req.setSotiId(cp.getSotiId());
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
//        // CWK2-0022 FC 削除終了
//        // CWK2-0022 FC 追加開始
//        if (MHH.isDebug()) {
//            MHH.debug("FAX送信画面・送信イベント→サーバ処理：" + req.toString());
//        }
//        // CWK2-0022 FC 追加終了
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return req;
      return null;
    }

//    /**
//     * <p>[概 要] ビル情報をリクエストBOに設定します。</p>
//     * <p>[詳 細] 画面間パラメータで受け取ったビル情報をリクエストBOに設定します。</p>
//     * <p>[備 考] 特にありません。</p>
//     * <p>[履 歴] CWK2-0022 FC 対応により削除。</p>
//     * @param req リクエストメッセージ
//     */
//    private void setBillList(FaxReqBO req) {
//        // 次の画面へ渡すビル情報リスト
//        List billList = cp.getBillInfo();
//        for (int i = 0; i < billList.size(); i++) {
//            // CPのビル情報を取得します。
//            HashMap billCpMap = (HashMap)billList.get(i);
//
//            // BOに設定するビル情報を設定します。
//            HashMap billBoMap = new HashMap();
//            billBoMap.put(FaxReqBO.TAIOU_ID, billCpMap.get(EPCContactListResBO.TAIOU_ID));
//            billBoMap.put(FaxReqBO.KEIHO_ID, billCpMap.get(EPCContactListResBO.KEIHO_ID));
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
    private void setTempFileInfo(FaxReqBO req) throws IOException {
      // IV-V1-2-1 削除開始
//        // CWK2-0022 FC 追加開始
//        // リクエスト設定用添付ファイル名です。
//        String[] reqFileName = null;
//        // リクエスト設定用ファイル実体です。
//        byte[][] reqFile = null;
//        // CWK2-0022 FC 追加終了
//
//        // 添付ファイルがある場合設定します。
//        if (lstFilePath != null && lstFilePath.size() > 0) {
//            // ファイル数を取得します。
//            int fileCnt = 0;
//            fileCnt = lstFilePath.size();
//
//            // 添付ファイル数を設定します。
//            req.setFileCnt(fileCnt);
//            // CWK2-0022 FC 削除開始
//            // ファイル実体格納用です。
////            HashMap hmFile = new HashMap();
//            // CWK2-0022 FC 削除終了
//            // ファイルの長さ格納用です。
//            int[] len = new int[fileCnt];
//            // ファイル名称です。
//            String strFileName = null;
//
//            // CWK2-0022 FC 追加開始
//            // リクエスト設定用添付ファイル名を生成します。
//            reqFileName = new String[fileCnt];
//            // リクエスト設定用ファイル実体を生成します。
//            reqFile = new byte[fileCnt][];
//            // CWK2-0022 FC 追加終了
//
//            // 添付ファイル名称、ファイルの実体、長さを取得します。
//            for (int i = 0; i < fileCnt; i++) {
//                // ファイル名を設定します。
//                sendFilePath = (String)lstFilePath.get(i);
//                // 添付ファイル名称を設定します。
//                strFileName = sendFilePath.substring(
//                        sendFilePath.lastIndexOf(ClientUtil.FILE_SEPARATOR) + 1,
//                        sendFilePath.length());
//
//                // CWK2-0022 FC 修正開始
////                req.setFilename(strFileName);
//                reqFileName[i] = strFileName;
//                // CWK2-0022 FC 修正終了
//
//                // ファイルの実体を設定します。
//                File binaryFile = new File(sendFilePath);
//                long ee = binaryFile.length();
//                len[i] = (int)ee;
//
//                FileInputStream fileinputstream = null;
//                // CWK2-0089 SI3 修正開始
////                fileinputstream.read(bytearray);
////                // ファイル実体を格納します。
////                hmFile.put(strFileName, bytearray);
////                byte[] bytearray = new byte[len[i]];
////                // クローズ処理をします。
////                fileinputstream.close();
//                try {
//                    // byte配列に格納してファイルの実体を送ります。
//                    fileinputstream = new  FileInputStream(binaryFile);
//                    byte[] bytearray = new byte[len[i]];
//                    fileinputstream.read(bytearray);
//                    // ファイル実体を格納します。
//                    // CWK2-0022 FC 修正開始
////                    hmFile.put(strFileName, bytearray);
//                    reqFile[i] = bytearray;
//                    // CWK2-0022 FC 修正終了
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
//            // CWK2-0022 FC 修正開始
////            // ファイルの実態設定
////            req.setFile(hmFile);
//
//            // ファイルの名称設定
//            req.setFilename(reqFileName);
//            // ファイルの実態設定
//            req.setFile(reqFile);
//            // CWK2-0022 FC 修正終了
//
//            // ファイルの長さ設定
//            req.setFileLen(len);
//
//        } else {
//            // CWK2-0022 FC 追加開始
//            // リクエスト設定用添付ファイル名をサイズ０で生成します。
//            reqFileName = new String[0];
//            // リクエスト設定用ファイル実体をサイズ０で生成します。
//            reqFile = new byte[0][];
//
//            // ファイルの名称設定
//            req.setFilename(reqFileName);
//            // ファイルの実態設定
//            req.setFile(reqFile);
//            // CWK2-0022 FC 追加終了
//
//            // 添付ファイル数に０を設定します。
//            req.setFileCnt(TEMPFILE_NULL);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] HTML内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストメッセージ
     * @throws XsltHelperException XML変換に読み込みに失敗した場合
     * @throws IOException ファイルの読み込みに失敗した場合
     */
    private void getHtmlText(FaxReqBO req)
        throws XsltHelperException, IOException {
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
//        inputXml = cp.getXmlTextMail();
//        xsltFileName = cp.getXslFileMail();
//
//        // エンコードを設定します。
//        encode = SComXsltHelper.OUT_ENCODE_MS932;
//
//        if (MHH.isDebug()) {
//            MHH.debug("PC用のXML内容 = " + inputXml);
//            MHH.debug("PC用のXSLTファイル名 = " + xsltFileName);
//        }
//
//        // 本文がない場合は、HTML作成処理をおこないません。
//        if (inputXml == null || inputXml.equals("")) {
//            return;
//        }
//
//        try {
//            // XML内容を設定します。
//            xmlText = inputXml;
//            // 対応の共通クラスを呼び出します。
//            htmlTextTemp = SComXsltHelper.transform(xmlText, xsltFileName, encode);
//
//            // 半角全角変換を行います。
//            htmlText = toHalf(htmlTextTemp);
//
//        } catch (StringIndexOutOfBoundsException e) {
//            // 受領確認不正の場合です。
//            if (MHH.isDebug()) {
//                MHH.debug("受領確認不正です");
//            }
//            throw new XsltHelperException(e.getMessage(), e);
//        } catch (IllegalArgumentException e) {
//            // 引数不正の場合です。
//            if (MHH.isDebug()) {
//                MHH.debug("引数不正です");
//            }
//            throw new XsltHelperException(e.getMessage(), e);
//        }
//
//        // 添付ファイルに設定します。
//        setTempFileHtmlText(req, htmlText);
      // IV-V1-2-1 削除終了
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
     * <p>[概 要] 添付ファイル情報をリクエストBOに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * CWK2-0089 SI3により修正 OPT.IRB-2
     * @param req リクエストメッセージ
     * @param htmlText HTML内容
     * @throws IOException ファイルの読み込みに失敗した場合
     */
    private void setTempFileHtmlText(FaxReqBO req, String htmlText) throws IOException {
      // IV-V1-2-1 削除開始
//        // 添付ファイル数を設定します。
//        int fileCnt = 0;
//        fileCnt = req.getFileCnt() + 1;
//        req.setFileCnt(fileCnt);
//
//        // CWK2-0022 FC 修正開始
////        // 添付ファイル名称を設定します。
////        htmlFileName = makeHtmlFileName(FUNCTION_NAME);
////        req.setFilename(htmlFileName);
//
////        // ファイル実体格納用です。
////        HashMap hmFile = req.getFile();
////        hmFile.put(htmlFileName, htmlText.getBytes());
////        // ファイルの実体
////        req.setFile(hmFile);
//
//        // 添付ファイル名称を設定します。
//        setHtmlFileName(req);
//
//        // ファイルの実体を設定します。
//        setHtmlFile(req, htmlText);
//        // CWK2-0022 FC 修正終了
//
//        // ファイルの長さ格納用です。
//        int[] len = new int[fileCnt];
//        int[] fileLen = req.getFileLen();
//        // CWK2-0089 SI3 修正開始
////        for (int i = 0; i < fileCnt - 1; i++) {
////            len[i] = fileLen[i];
////        }
//        // CWK2-0091 SI4 修正開始
//        // FaxReqBO#getFileLen() が null になる可能性があるので、
//        // null の場合は System.arraycopy を回避する。
//        if (fileLen != null) {
//        // CWK2-0091 SI4 修正終了
//            System.arraycopy(fileLen, 0, len, 0, fileCnt - 1);
//        // CWK2-0091 SI4 修正開始
//        }
//        // CWK2-0091 SI4 修正終了
//        if (MHH.isDebug()) {
//            for (int i = 0; i < fileCnt - 1; i++) {
//                MHH.debug("len配列:" + len[i]);
//                MHH.debug("fileLen配列:" + fileLen[i]);
//            }
//        }
//        // CWK2-0089 SI3 修正終了
//        len[fileCnt - 1] = htmlText.getBytes().length;
//        req.setFileLen(len);
      // IV-V1-2-1 削除終了
    }

//    /**
//     * <p>[概 要] htmlファイルの名称を生成し返します。</p>
//     * <p>[詳 細] 引数のfunctionNameがnullの場合空文字として扱い、ファイル名を生成します。
//     *            例外としては扱いません。
//     *            返されるファイル名形式は"functionName-yyyyMMddHHmmss.html"です｡
//     *            (yyyyMMddHHmmssは現在日時 例:20050425)</p>
//     * <p>[備 考] 特にありません。</p>
//     * <p>[履 歴] CWK2-0022 FC 対応により削除。</p>
//     * @param functionName 機能名称
//     * @return htmlファイル名
//     */
//    public static String makeHtmlFileName(String functionName) {
//
//        // 引数チェック処理
//        if (functionName == null) {
//            // 引数がnullなら空文字とする
//            functionName = "";
//        }
//
//        // 現在日時の文字列生成
//        String dateString
//            = new SimpleDateFormat(DATE_FORMAT).format(Calendar.getInstance().getTime());
//
//        // "機能名称" + "-" + "現在日時" + ".html"の文字列を戻す
//        return functionName + FILE_SEPARATOR + dateString + EXTENSION_HTML;
//
//    }

    /**
     * <p>[概 要] コントロールファイルを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コントロールファイル実態
     */
    private byte[] getControlFile() {
      // IV-V1-2-1 削除開始
//        // コントロールファイル内容です。
//        StringBuffer sendFile = new StringBuffer();
//        // 送信するFAX番号です。
//        sendFile.append("FAXNO=" + cp.getFaxNum() + ClientUtil.LINE_SEPARATOR);
//
//        // 送信するドキュメントです。（複数ファイルはカンマ区切り）
//        // ファイルパスです。
//        String strFilePath = null;
//        // 出力ファイル名です。
//        String strFileName = null;
//        // 添付ファイルがある場合設定します。
//        if ((lstFilePath != null && lstFilePath.size() > 0)
//                || (htmlFileName != null && !htmlFileName.equals(""))) {
//            // 送信ファイル内容テキストエリアに設定します。
//            StringBuffer sbFilename = new StringBuffer();
//            for (int i = 0; i < lstFilePath.size(); i++) {
//                if (i > 0) {
//                    sbFilename.append(",");
//                }
//                // ファイルパスを取得します。
//                strFilePath = (String)lstFilePath.get(i);
//                // ファイル名を取得します。
//                strFileName = strFilePath.substring(
//                        strFilePath.lastIndexOf(ClientUtil.FILE_SEPARATOR) + 1,
//                        strFilePath.length());
//                // ファイル名を設定します。
//                sbFilename.append(strFileName);
//            }
//
//            // HTMLが設定されている場合は、HTML名を設定します。
//            if (htmlFileName != null && !htmlFileName.equals("")) {
//                if (lstFilePath.size() > 0) {
//                    sbFilename.append(",");
//                }
//                // ファイル名を設定します。
//                sbFilename.append(htmlFileName);
//            }
//
//            // ファイル名を設定します。
//            sendFile.append("DOCS=" + sbFilename + ClientUtil.LINE_SEPARATOR);
//        } else {
//            // ない場合は空白を設定します。
//            sendFile.append("DOCS=" + ClientUtil.LINE_SEPARATOR);
//        }
//
//        // 処理後のWindowsファイルの扱いを設定します。 ※コントロールファイルは常に削除（2）
//        sendFile.append("DONEDOC=" + DONEDOC_DEL + ClientUtil.LINE_SEPARATOR);
//        // 件名（最大文字数は47バイト）
//        sendFile.append("TITLE=" + faxSubject.getText() + ClientUtil.LINE_SEPARATOR);
//        // カバーシートの種類を設定します(1：日本語（3：FAXSPOOLの登録カバーシート）)
//        sendFile.append("CVR_TYPE=" + CVR_TYPE_JAPAN + ClientUtil.LINE_SEPARATOR);
//        // 日本語または英語のカバーシートのみを送付する場合のモードを設定します（0：ノーマル）
//        sendFile.append("CVR_MODE=" + CVR_MODE_NOMAL + ClientUtil.LINE_SEPARATOR);
//        // 送信者の名前を設定します
//        sendFile.append("SND_NAME=" + contactMName.getText() + ClientUtil.LINE_SEPARATOR);
//        // 送信者の会社名を設定します
//        sendFile.append("SND_COMPANY=" + contactMCompany.getText() + ClientUtil.LINE_SEPARATOR);
//        // 送信者の部署名を設定します
//        sendFile.append("SND_SECTION=" + contactMPost.getText() + ClientUtil.LINE_SEPARATOR);
//        // 受信者の名前を設定します
//        sendFile.append("RCV_NAME=" + contactSName.getText() + ClientUtil.LINE_SEPARATOR);
//        // 受信者の会社名を設定します
//        sendFile.append("RCV_COMPANY=" + contactSCompany.getText() + ClientUtil.LINE_SEPARATOR);
//        // メッセージを設定します
//        sendFile.append("CVR_MESSAGE=" + kijiTextArea.getText() + ClientUtil.LINE_SEPARATOR);
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return  sendFile.toString().getBytes();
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
     * <p>[履 歴] CWK2-0022 FC 対応により追加。</p>
     * @return チェック結果
     */
    private boolean isSetTransMessageFile() {
      // IV-V1-2-1 削除開始
//      
//        // 画面ID
//        String gamenId = cp.getGamenId();
//        if (MHH.isDebug()) {
//            MHH.debug("呼び元の画面ID = " + gamenId);
//        }
//
//        // 画面IDが以下の場合
//        if (gamenId != null
//            && (SupportContactScreenIdConstants.SCREEN_ID_KEIHO_SHYOSAI.equals(gamenId)             // A010200 警報確認詳細
//                || SupportContactScreenIdConstants.SCREEN_ID_KOSYO_LIST.equals(gamenId)             // A020100 故障発生状況一覧
//                || SupportContactScreenIdConstants.SCREEN_ID_KOSYO_LIST_FLT.equals(gamenId)         // A020200 故障発生状況一覧（フィルタ）
//                // v2_2-18 変更開始
//                //|| SupportContactScreenIdConstants.SCREEN_ID_TEIDEN_LIST.equals(gamenId)            // A020300 停電発生状況一覧
//                //|| SupportContactScreenIdConstants.SCREEN_ID_TEIDEN_LIST_FLT.equals(gamenId)        // A020400 停電発生状況一覧（フィルタ）
//                || SupportContactScreenIdConstants.SCREEN_ID_TEIDEN_KANSI.equals(gamenId)           // A280100 停電監視
//                // v2_2-18 変更終了
//                || SupportContactScreenIdConstants.SCREEN_ID_TSUSHIN_ABNML_LIST.equals(gamenId)     // A020500 通信異常発生状況一覧
//                || SupportContactScreenIdConstants.SCREEN_ID_TSUSHIN_ABNML_LIST_FIT.equals(gamenId) // A020600 通信異常発生状況一覧（フィルタ）
//                || SupportContactScreenIdConstants.SCREEN_ID_B_KEIHO_LIST.equals(gamenId)           // A020700 B系警報発生状況一覧
//                || SupportContactScreenIdConstants.SCREEN_ID_B_KEIHO_LIST_FLT.equals(gamenId)       // A020800 B系警報発生状況一覧（フィルタ）
//                || SupportContactScreenIdConstants.SCREEN_ID_BUIL_SYOSAI.equals(gamenId)            // A021200 ビル状況詳細
//                || SupportContactScreenIdConstants.SCREEN_ID_BUIL_LIST.equals(gamenId)              // A021000 ビル状況一覧
//                || SupportContactScreenIdConstants.SCREEN_ID_BUIL_LIST_FLT.equals(gamenId)          // A021100 ビル状況一覧（フィルタ）
//                || SupportContactScreenIdConstants.SCREEN_ID_TEIKAN_KEISOKU.equals(gamenId)         // C080100 定間隔計測情報表示
//                || SupportContactScreenIdConstants.SCREEN_ID_UNTEN.equals(gamenId)                  // C090200 運転状態情報表示
//                || SupportContactScreenIdConstants.SCREEN_ID_SHINDAN.equals(gamenId)                // C100100 診断情報表示
//            )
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
     * <p>[履 歴] CWK2-0022 FC 対応により追加。</p>
     * @param req リクエストメッセージ
     */
    private void setSendInfo(FaxReqBO req) {
      // IV-V1-2-1 削除開始
//        // 画面受取パラメータより送信情報を取得
//        FaxTransmissionInfo[] faxTrnsInfoCp = cp.getTransmitInfo();
//
//        // リクエスト情報となる送信情報の生成
//        FaxSendInformation[] faxSendInfo = new FaxSendInformation[faxTrnsInfoCp.length];
//
//        // リクエスト情報の送信情報に画面受取パラメータの送信情報（対応基本ID、警報ID）を移送
//        for (int i = 0; i < faxTrnsInfoCp.length; i++) {
//            faxSendInfo[i] = new FaxSendInformation(faxTrnsInfoCp[i].getTaiouId(),
//                                                    faxTrnsInfoCp[i].getKeihoId());
//        }
//        // BOに設定します。
//        req.setFaxSendInfo(faxSendInfo);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 添付ファイル名称をリクエストBOに設定します。</p>
     * <p>[詳 細] 現在リクエスト情報の添付ファイル名称にHTMLファイル名称を追加します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0022 FC 対応により追加。</p>
     * @param req リクエストメッセージ
     */
    private void setHtmlFileName(FaxReqBO req) {
      // IV-V1-2-1 削除開始
//        // リクエスト設定用添付ファイル名称
//        String[] reqFileName = new String[req.getFilename().length + 1];
//
//        // 配列要素０番目より現在リクエスト情報にセットされている
//        // 添付ファイル名称をコピーします。
//        for (int i = 0; i < req.getFilename().length; i++) {
//            reqFileName[i] = req.getFilename()[i];
//        }
//        // 配列の最後尾に送信メッセージファイル名称（FAX送信-yyyyMMddHHmmss.html）
//        // を設定します。
//        reqFileName[req.getFilename().length] = htmlFileName;
//
//        // 添付ファイル名称を設定します。
//        req.setFilename(reqFileName);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 添付ファイル実体をリクエストBOに設定します。</p>
     * <p>[詳 細] 現在リクエスト情報の添付ファイル実体にHTML内容を追加します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0022 FC 対応により追加。</p>
     * @param req リクエストメッセージ
     * @param htmlText HTML内容
     */
    private void setHtmlFile(FaxReqBO req, String htmlText) {
      // IV-V1-2-1 削除開始
//        // リクエスト設定用ファイル実体
//        byte[][] reqFile = new byte[req.getFile().length + 1][];
//
//        // 配列要素０番目より現在リクエスト情報にセットされているファイル実体をコピーします。
//        for (int i = 0; i < req.getFile().length; i++) {
//            reqFile[i] = req.getFile()[i];
//        }
//        // 配列の最後尾に送信メッセージファイルの実体を設定します。
//        reqFile[req.getFile().length] = htmlText.getBytes();
//
//        // 添付ファイルの実体を設定します。
//        req.setFile(reqFile);
      // IV-V1-2-1 削除終了
    }
}


/*
 * $Log: FaxContactCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
