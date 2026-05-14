package jp.co.ntt_f.ops.client.support.support.supportcontact.telcontactntt;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
// CWK2-0021FC 追加行
import java.lang.reflect.InvocationTargetException;
// CWK2-0021FC 削除行
//import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import javax.swing.ButtonGroup;
// CWK2-0021FC 追加行
import javax.swing.BorderFactory;
// CWK2-0021FC 追加行
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.control.ICsMessageListener;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 修正行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseRadioButton;
// IV-V1-2-1 修正開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
// IV-V1-2-1 修正終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextArea;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// CWK2-0006 FC2 削除行
//import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.ReadComboValueManager;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.SortUtil;
import jp.co.ntt_f.ops.client.support.common.TableCellPanel;
import jp.co.ntt_f.ops.client.support.control.SupportCsMessageDispatcher;
import jp.co.ntt_f.ops.client.support.support.supportcontact.telcancel.TelCallEventThread;
import jp.co.ntt_f.ops.client.support.support.supportcontact.telcancel.TelCancelCL;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.RenHaisnSbtConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuKekaConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcancel.TelCancelResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact.TelCallReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact.TelCallResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact.TelContactEntryReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact.TelContactEntryResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact.TelContactInitReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact.TelContactInitResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact.TelDiscnctReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact.TelDiscnctResBO;
import jp.co.nttcom.parts.io.ComwareConfigAccessException;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttf.sso.wrapper.SSOFacade;
// IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCCellRange;
// import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了

/**
 * <p>[概 要] 電話連絡（NTT-F/FE）画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/06/01 CWK2-0020 FC, CWK2-0021 FC 対応。
 *            2006/06/27 CWK2-0225 PT2 対応。
 *            2006/06/27 CWK2-0079 MA  対応。
 *            2006/08/08 CWK2-0006 FC2 対応。
 *            2026/03/11 IV-V1-2-1 削除</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信 初版
 * @author 2006/06/01 西村 正英 CWK2-0020 FC, CWK2-0021 FC 対応
 * @author 2006/06/27 武正 貴嗣 CWK2-0225 PT2 対応
 * @author 2006/08/03 武正 貴嗣 CWK2-0079 MA  対応
 * @author 2006/08/08 武正 貴嗣 CWK2-0006 FC2 対応
 * @author 2006/08/15 山口 優   CWK2-0106 MA  対応
 * @author 2026/03/11 西川 徹   IV-V1-2-1 削除
 */
public class TelContactNTTCL extends AbstractSupportFrame
        implements ICsMessageListener, IParameterReceiver, IMessageReceiver {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TelContactNTTCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDに電話連絡（NTT-F/FE）の画面IDを設定します。
     */
    private static final String FUNCTION_ID = "F020603";

    /**
     * 機能名に電話連絡（NTT-F/FE）の画面名を設定します。
     */
    private static final String FUNCTION_NAME = "電話連絡（NTT-F/FE）";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TelContactNTTCL.class);

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "BF2108";

    /**
     * 必須入力エラーのメッセージＩＤです。
     */
    private static final String INDISP_WARNING_DIALOG = "CZ00001";

    /**
     * 必須選択エラーのメッセージＩＤです。
     */
    private static final String INPUT_CHECKBOX_WARNING_DIALOG = "CZ00002";

    // CWK2-0020FC 削除開始
//    /**
//     * 電話発信処理正常のメッセージＩＤです。
//     */
//    private static final String CALL_SUCCESS_MESSAGE = "CF26001";
    // CWK2-0020FC 削除終了

    /**
     * 電話発信処理異常のメッセージＩＤです。
     */
    private static final String CALL_FAILURE_MESSAGE = "CF26024";

    /**
     * 切断処理正常のメッセージＩＤです。
     */
    private static final String DISCNCT_SUCCESS_MESSAGE = "CF26003";

    /**
     * 登録処理正常のメッセージＩＤです。
     */
    private static final String ENTRY_SUCCESS_MESSAGE = "CF26004";

    // CWK2-0020FC 削除開始
//    /**
//     * スライドが選択されていない場合のメッセージＩＤです。
//     */
//    private static final String SLIDE_NOSELECT_WARNING_DIALOG = "CF26023";
    // CWK2-0020FC 削除終了

    /**
     * 電話切断処理異常のメッセージＩＤです。
     */
    private static final String DISCNCT_FAILURE_MESSAGE = "CF26025";

    // CWK2-0020FC 削除開始
//    /**
//     * 発信処理が行われていない場合のメッセージＩＤです。
//     */
//    private static final String NOT_CALL_MESSAGE = "CF26026";
    // CWK2-0020FC 削除終了

    /**
     * 電話キャンセル処理異常のメッセージＩＤです。
     */
    private static final String CANCEL_FAILURE_MESSAGE = "CF26027";

    // CWK2-0020FC 削除開始
//    /**
//     * 電話キャンセル処理正常のメッセージＩＤです。
//     */
//    private static final String CANCEL_SUCCESS_MESSAGE = "CF26028";
    // CWK2-0020FC 削除終了

    /**
     * 内線番号取得エラーのメッセージＩＤです。
     */
    private static final String EXTENSION_NUM_MESSAGE = "CF26029";

    // CWK2-0006 FC2 削除開始
//    /**
//     * 内線番号取得時のExceptionが発生した時のメッセージＩＤです。
//     */
//    // CWK2-0225 PT2 修正開始
////    private static final String EXTENSION_EXCEPTION_MESSAGE = "CY00004";
//    private static final String EXTENSION_EXCEPTION_MESSAGE = "CZ00102";
//    // CWK2-0225 PT2 修正終了
    // CWK2-0006 FC2 削除終了

    /**
     * 必須エラーのメッセージＩＤです。
     */
    private static final String PARAM_ERROR_DIALOG = "CF26041";

    // CWK2-0106 MA 追加開始
    /**
     * 認証APIでユーザ情報取得失敗したときに出力するメッセージIDです。
     */
    private static final String API_GETINFOMATION_ERROR = "CI01001";
    // CWK2-0106 MA 追加終了

    /**
     * 必須エラーの埋め込みメッセージです。
     */
    private static final String[] PARAM_ERROR_MESSAGE = {"電話番号", FUNCTION_NAME};

    /**
     * テーブルヘッダ最大行数です。
     */
    private static final int MAX_HEADER_ROWS = 7;

    /**
     * テーブル明細最大行数です。
     */
    private static final int MAX_DATA_ROWS = 5;

    /**
     * テーブル固定列です。
     */
    private static final int FIX_COL_INDEX = 0;

    /**
     * テーブル固定行です。
     */
    private static final int FIX_ROW_INDEX = 0;

    /**
     * テーブル表示データインデックス（連絡先会社名称）
     */
    private static final int CONTACTS_COMPANY_INDEX = 1;

    /**
     * テーブル表示データインデックス（連絡先部署名称）
     */
    private static final int CONTACTS_POST_INDEX = 3;

    /**
     * テーブル表示データインデックス（連絡先担当者名称）
     */
    private static final int CONTACTS_NAME_INDEX = 5;

    /**
     * テーブル表示データインデックス（リトライ）
     */
    private static final int RETRY_INDEX = 0;

    /**
     * テーブル表示データインデックス:電話番号（会社昼間）
     */
    private static final int TEL_KAISYA_DAY_INDEX = 1;

    /**
     * テーブル表示データインデックス:電話番号（会社夜間）
     */
    private static final int TEL_KAISYA_NIGHT_INDEX = 2;

    /**
     * テーブル表示データインデックス:電話番号（携帯）
     */
    private static final int TEL_MOBILE_INDEX = 3;

    /**
     * テーブル表示データインデックス:電話番号（自宅）
     */
    private static final int TEL_HOME_INDEX = 4;

    /**
     * 空のカラム表示内容です。
     */
    private static final String EMPTY_COLUMN_STRING = "";

    // テーブルデータのキーです。
    /**
     * 駆付要請のキーです。
     */
    private static final String KAKETUKE_KEY = "KAKETUKE";

    /**
     * 連絡先会社名称のキーです。
     */
    private static final String KAISYA_NM_KEY = "KAISYA_NAME";

    /**
     * 連絡先部署名称のキーです。
     */
    private static final String BUSYO_NM_KEY = "BUSYO_NAME";

    /**
     * 連絡先担当者名称のキーです。
     */
    private static final String TANTO_NM_KEY = "TANTO_NAME";

    /**
     * 連絡先区分のキーです。
     */
    private static final String RENRAKU_KBN_KEY = "RENRAKU_KBN";

    /**
     * 連絡先IDのキーです。
     */
    private static final String RENRAKU_ID_KEY = "RENRAKU_ID";

    /**
     * リトライのキーです。
     */
    private static final String RETRY_KEY = "RETRY";

    /**
     * 会社番号（昼）のキーです。
     */
    private static final String TEL_KAISYA_DAY_KEY = "TEL_KAISYA_DAY";

    /**
     * 会社番号（夜）のキーです。
     */
    private static final String TEL_KAISYA_NIGHT_KEY = "TEL_KAISYA_NIGHT";

    /**
     * 携帯電話のキーです。
     */
    private static final String TEL_MOBILE_KEY = "TEL_MOBILE";

    /**
     * 自宅電話のキーです。
     */
    private static final String TEL_HOME_KEY = "TEL_HOME";

    /**
     * １行の高さです。
     */
    private static final int ROW_HEIGHT = 22;

    /**
     * ＮＧ要因３ : 不出です。
     */
    private static final String NG_FUSYUTSU = "3";

    /**
     * 駆付け要請：無しです。
     */
    private static final int KAKETUKE_NOTHING = 999;

    /**
     * テーブルデータ格納用Listです。
     */
    private List tableDataList = new ArrayList();

    /**
     * 連絡先表示データ取得用のキーです。
     */
    private HashMap renrakuKey = null;

    /**
     * 電話番号の取得用のキーです。
     */
    private HashMap telKey = null;

    /**
     * 発信処理をした回数です。
     */
    private int callCount = 1;

    /**
     * 接続した電話番号格納用です。
     */
    private String connectTelNumber = "";

    /**
     * 接続した電話番号の行番号です。
     */
    private int connectTelRowIndex = 0;

    /**
     * 接続した電話番号の列番号です。
     */
    private int connectTelColIndex = 0;

    // CWK2-0079 MA 追加開始
    /**
     * チェックされている電話番号の列番号です。
     */
    private int checkTelColIndex = 0;
    // CWK2-0079 MA 追加終了

    /**
     * 最初に発信した電話番号です。
     */
    private String startTelNumber = "";

    // CWK2-0020FC 削除開始
//    /**
//     * 最初に発信した電話番号の行番号です。
//     */
//    private int startTelRowIndex = 0;
    // CWK2-0020FC 削除終了

    // CWK2-0079 MA 削除開始
//    /**
//     * 最初に発信したした電話番号の列番号です。
//     */
//    private int startTelColIndex = 0;
//
//    /**
//     * 最後に発信する電話番号です。
//     */
//    private String lastTelNumber = "";
    // CWK2-0079 MA 削除終了

    /**
     * テーブルカラムの幅です。
     */
    private int[] columnWidth = null;

    /**
     * テーブル表示可能最大行数です。
     */
    public static final int ROW_GROUP_SIZE  = 1;

    /**
     * テーブルデータ追加時の改行数です。
     */
    public static final int INCREMENT_GAP = 1;

    /**
     * テーブル最大表示件数です。
     */
    private int maxColLen = 0;

    /**
     * 連絡先会社名称です。
     */
    private String contactSCompany = null;

    /**
     * 連絡先部署名称です。
     */
    private String contactSPost = null;

    /**
     * 連絡先担当者名称です。
     */
    private String contactSName = null;

    /**
     * 内線番号のXMLファイル名です。
     */
    private static final String XMLNAME = "extensionNum.xml";

    /**
     * パネルです。
     */
    private BasePanel jContentPane = null;

    // ラベルです。
    /**
     * 連絡相手先氏名コードです。
     */
    private BaseLabel renrakuAiteSimeiCdLabel = null;

    /**
     * 連絡元です。
     */
    private BaseLabel renrakuMotoLabel = null;

    /**
     * 連絡結果です。
     */
    private BaseLabel renrakuKekkaLabel = null;

    /**
     * 連絡内容です。
     */
    private BaseLabel renrakuNaiyoLabel = null;

    /**
     * 状況表示です。
     */
    private BaseLabel jyoukyouLabel = null;

    // ラジオボタンです。
    /**
     * 駆付連絡です。
     */
    private BaseRadioButton contactKind1RBtn = null;

    /**
     * 情報連絡です。
     */
    private BaseRadioButton contactKind2RBtn = null;

    /**
     * 連絡方法グループです。
     */
    private ButtonGroup groupKind = new ButtonGroup();

    // テキストフィールドです。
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
     * 連絡相手氏名コードです。
     */
    private BaseTextField contactAiteNameCode = null;

    /**
     * コンボボックスです。
     */
    private BaseComboBox contactResultCBox = null;

    /**
     * 連絡内容テキストエリアです。
     */
    private BaseTextArea textAreaContent = null;

    /**
     * スライドのチェックボックスです。
     */
    private BaseCheckBox slideCheckBox = null;

    // ボタンです。
    /**
     * 閉じるボタンです。
     */
    private BaseButton closeBtn = null;

    /**
     * 発信ボタンです。
     */
    private BaseButton callBtn = null;

    /**
     * 切断ボタンです。
     */
    private BaseButton discnctBtn = null;

    /**
     * 登録ボタンです。
     */
    private BaseButton entryBtn = null;

    /**
     * 継続ボタンです。
     */
    private BaseButton continueBtn = null;

    /**
     * コード変換ボタンです。
     */
    private BaseButton codeChangeBtn = null;

    /**
     * エラーメッセージ格納用です。
     */
    private String entryErrMsg = null;

    /**
     * ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * テーブルです。
     */
    private BaseTable table = null;

    // CWK2-0020FC 削除開始
//    /**
//     * 前画面のインスタンスです。
//     */
//    private AbstractFrame parentFrame = null;
    // CWK2-0020FC 削除終了

    /**
     * TelContactNTTCLの画面間パラメータです。
     */
    private TelContactNTTCP paramCp = null;

    /**
     * 端末共通情報を保持しておきます。
     */
    private ClientCommonInfo clientInfo = null;

    /**
     * NG要因です。
     */
    private String ngYouinCd = null;

    /**
     * キャンセルフレームです。
     */
    private TelCancelCL cancelFrame = null;

    /**
     * 発信フラグです。
     */
    private boolean callFlg = false;

    /**
     * キャンセルフラグです。
     */
    private boolean cancelFlg = false;

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 終了フラグです。
     */
    private boolean endFlg = false;

    /**
     * 連絡結果（リスト）です。
     */
    List contactResultList = null;

    /**
     * タイマー値です。
     */
    private long retryTime = 0;

    /**
     * リトライ回数です。
     */
    private int retryCount = 0;

    /**
     * 自動再表示タイマーです。
     */
    private Timer retryTimer;

    /**
     * 自動再表示タイマータスクです。
     */
    private RefreshTask retryTask = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TelContactNTTCL() {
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
//        if ((answer == DialogConstants.YES_OPTION || answer == DialogConstants.OK_OPTION)
//                && endFlg) {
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
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(Object newParameter) {
      // IV-V1-2-1 削除行
      // receiveParameter(null, newParameter);
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 呼び出し元画面
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame, Object newParameter) {
      // IV-V1-2-1 削除開始
//        // 内線番号を取得します。
//        String extensionNum = getExtensionNum();
//        if (extensionNum == null || extensionNum.equals("")) {
//            // 画面を閉じます。
//            endFlg = true;
//            return;
//        }
//
//        // CWK2-0020FC 削除開始
////        parentFrame = newParentFrame;
//        // CWK2-0020FC 削除終了
//        // 画面間パラメータを格納
//        paramCp = (TelContactNTTCP)newParameter;
//
//        // 必須チェックを行います。
//        if (!paramChk()) {
//            errorMultiMsgDialog(PARAM_ERROR_DIALOG, PARAM_ERROR_MESSAGE);
//            return;
//        }
//        // 東西OPC識別CDを設定します。
//        if (paramCp.getOpcSbtCd() != NullValueConstants.INT_NULL) {
//            opcSbtCd = paramCp.getOpcSbtCd();
//        }
//        // 画面に画面間パラメータの値を設定します。
//        setDisplay();
//        getCombo();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 必須チェックを行います。</p>
     * <p>[詳 細] 電話番号がすべて設定されていない場合、エラーとします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 必須チェック結果 true:チェックOK false:チェックNG
     */
    private boolean paramChk() {
      // IV-V1-2-1 削除開始
//        // 電話番号がすべてNullもしくは空文字の場合エラーとします。
//        String[] aryTelCompDay = paramCp.getTelCompDay();
//        String[] aryTelCompNight = paramCp.getTelCompNight();
//        String[] aryTelHome = paramCp.getTelHome();
//        String[] aryTelMobile = paramCp.getTelMobile();
//
//        if (aryTelCompDay == null && aryTelCompNight == null
//         && aryTelHome == null && aryTelMobile == null) {
//            endFlg = true;
//        } else if (aryTelCompDay != null && aryTelCompNight != null
//                && aryTelHome != null && aryTelMobile != null) {
//
//            for (int i = 0; i < aryTelCompDay.length; i++) {
//                if ((aryTelCompDay[i] == null || aryTelCompDay[i].trim().equals(""))
//                 && (aryTelCompNight[i] == null || aryTelCompNight[i].trim().equals(""))
//                 && (aryTelHome[i] == null || aryTelHome[i].trim().equals(""))
//                 && (aryTelMobile[i] == null || aryTelMobile[i].trim().equals(""))) {
//                    endFlg = true;
//                } else {
//                    endFlg = false;
//                    break;
//                }
//            }
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return !endFlg;
      return true;
    }
    /**
     * <p>[概要]サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param message メッセージ
     */
    public void csMessageArrived(ICsMessage message) {
        // 特に処理はありません。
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
//        if (message instanceof TelCallResBO) {
//
//            // 発信、継続の場合の処理です。
//            // キャンセル済みでない場合は、メッセージ出力処理をします。
//            if (!cancelFlg) {
//                contactResultCBox.setSelectedIndex(1);
//
//                // 正常の場合の処理です。
//                if (message.isProcessResultNormal()) {
//                    TelCallResBO res = (TelCallResBO)message;
//                    // 連絡結果が正常の場合、接続先電話番号の設定をします。
//                    if (res.getRenrakuKekka() == RenrakuKekaConstants.SUCCESS) {
//                        if (MHH.isDebug()) {
//                           MHH.debug(this.getTitle() + ":接続先電話番号 = " + connectTelNumber);
//                        }
//
//                        // 連絡結果をセットします。
//                        int idx = 0;
//                        int renrakuKekka = res.getRenrakuKekka();
//                        if (contactResultList != null && contactResultList.size() > 0) {
//                            for (int i = 0; i < contactResultList.size(); i++) {
//                                Map wkMap = (Map) contactResultList.get(i);
//                                String cd = wkMap.get("CD").toString();
//                                if (renrakuKekka == Integer.parseInt(cd)) {
//                                    idx = i;
//                                }
//                            }
//                            contactResultCBox.setSelectedIndex(idx);
//                        }
//
//                        // NG要因のコードです。
//                        ngYouinCd = res.getNgYouinCd();
//                        // ボタンの制御をします。
//                        callBtn.setEnabled(true);
//                        discnctBtn.setEnabled(true);
//                        entryBtn.setEnabled(true);
//                        closeBtn.setEnabled(true);
//                        codeChangeBtn.setEnabled(true);
//                        // CWK2-0079 MA 削除開始
////                        // 駆付けの場合で、最後の電話番号で無い場合、活性化します。
////                        if (contactKind1RBtn.isSelected() && !connectTelNumber.equals(lastTelNumber)) {
////                            continueBtn.setEnabled(true);
////                            // 各部品の活性・非活性を制御します。
////                            enabledComponent(false);
////                        } else {
////                            continueBtn.setEnabled(false);
////                            // 各部品の活性・非活性を制御します。
////                            enabledComponent(true);
////                        }
//                        // CWK2-0079 MA 削除終了
//                        // 状況メッセージを表示します。
//                        if (ngYouinCd != null && !ngYouinCd.equals("")) {
//                            jyoukyouLabel.setText(getCtiReceiveMessage(Integer.parseInt(ngYouinCd)));
//                        }
//                        // キャンセルフラグをtrueにします。
//                        cancelFlg = true;
//                        // リトライタイマをストップさせます。
//                        stop();
//                    } else {
//                        // NG要因のコードです。
//                        ngYouinCd = res.getNgYouinCd();
//                        // リトライチェックボックスを取得します。
//                        BaseCheckBox checkbox = (BaseCheckBox)(
//                                (HashMap)(tableDataList.get((connectTelColIndex - 1)))).get(RETRY_KEY);
//                        // リトライがチェックされている場合、リトライします。
//                        if (checkbox.isSelected() && callCount < retryCount) {
//                            // 接続できなかった場合の処理です。
//                            // 状況メッセージを表示します。
//                            if (ngYouinCd != null && !ngYouinCd.equals("")) {
//                                jyoukyouLabel.setText(getCtiReceiveMessage(Integer.parseInt(ngYouinCd)));
//                            }
//                            // リトライタイマを開始します。
//                            start();
//                            // 発信処理回数をカウントアップします。
//                            callCount++;
//                        } else {
//                            // 状況メッセージを表示します。
//                            if (ngYouinCd != null && !ngYouinCd.equals("")) {
//                                jyoukyouLabel.setText(getCtiReceiveMessage(Integer.parseInt(ngYouinCd)));
//                            }
//                            // 発信処理回数を初期化します。
//                            callCount = 1;
//                            // リトライがチェックされていない場合、次の電話番号を探します。
//                            connectTelNumber = getTelNumber();
//                            // 番号が取得できない場合、メッセージを表示して発信処理を終了します。
//                            if (connectTelNumber.equals("")) {
//                                // 電話番号をnullに設定します。
//                                connectTelNumber = null;
//                                connectTelRowIndex = 0;
//                                connectTelColIndex = 0;
//                                // 連絡結果をセットします。
//                                int idx = 0;
//                                int renrakuKekka = res.getRenrakuKekka();
//                                if (contactResultList != null && contactResultList.size() > 0) {
//                                    for (int i = 0; i < contactResultList.size(); i++) {
//                                        Map wkMap = (Map) contactResultList.get(i);
//                                        String cd = wkMap.get("CD").toString();
//                                        if (renrakuKekka == Integer.parseInt(cd)) {
//                                            idx = i;
//                                        }
//                                    }
//                                    contactResultCBox.setSelectedIndex(idx);
//                                }
//
//                                // ボタンの制御をします。
//                                callBtn.setEnabled(true);
//                                // CWK2-0255 PT2 削除行
////                                discnctBtn.setEnabled(false);
//                                entryBtn.setEnabled(true);
//                                codeChangeBtn.setEnabled(true);
//                                closeBtn.setEnabled(true);
//                                continueBtn.setEnabled(false);
//                                // CWK2-0079 MA 削除開始
////                                // 各部品の活性・非活性を制御します。
////                                enabledComponent(true);
//                                // CWK2-0079 MA 削除終了
//                                // ＮＧ要因３ : 不出を設定します。
//                                ngYouinCd = NG_FUSYUTSU;
//                                // リトライタイマを停止します。
//                                stop();
//                                // キャンセルフラグをtrueにします。
//                                cancelFlg = true;
//                            } else {
//                                // キャンセルフレームを消します。
//                                if (cancelFrame != null) {
//                                    cancelFrame.closeActionPerformed();
//                                    cancelFrame = null;
//                                }
//                                // 番号が取得できた場合、再びサーバ発信処理を呼び出します。
//                                // スライドは即実行します。
//                                callTelServer();
//                            }
//                        }
//                    }
//                } else {
//                    // ＮＧの場合、エラーメッセージを表示します。
//                    String dispMessage = MessageHandlerUtil.getMessage(CALL_FAILURE_MESSAGE, null);
//                    jyoukyouLabel.setText(dispMessage);
//                    // キャンセルフラグをtrueにします。
//                    cancelFlg = true;
//                }
//            }
//        } else if (message instanceof TelDiscnctResBO) {
//        // 切断の場合の処理です。
//
//            // 正常の場合の処理です。
//            if (message.isProcessResultNormal()) {
//                TelDiscnctResBO res = (TelDiscnctResBO)message;
//                // 切断の結果コードを取得します。
//                String kekkaCd = res.getKekkaCd();
//                // 成功の場合の処理です。
//                if (kekkaCd != null && kekkaCd.equals(String.valueOf(RenrakuKekaConstants.SUCCESS))) {
//                    // ボタンの制御をします。
//                    callBtn.setEnabled(true);
//                    discnctBtn.setEnabled(true);
//                    entryBtn.setEnabled(true);
//                    closeBtn.setEnabled(true);
//                    codeChangeBtn.setEnabled(true);
//                    continueBtn.setEnabled(false);
//                    // CWK2-0079 MA 削除開始
////                    // 各部品の活性・非活性を制御します。
////                    enabledComponent(true);
//                    // CWK2-0079 MA 削除終了
//
//                    // 正常の場合、メッセージを表示します。
//                    String dispMessage = MessageHandlerUtil.getMessage(DISCNCT_SUCCESS_MESSAGE, null);
//                    jyoukyouLabel.setText(dispMessage);
//                    // 接続番号をクリアします。
//                    connectTelNumber = null;
//                } else {
//                    // ＮＧの場合、エラーメッセージを表示します。
//                    String dispMessage = MessageHandlerUtil.getMessage(DISCNCT_FAILURE_MESSAGE, null);
//                    jyoukyouLabel.setText(dispMessage);
//                }
//            } else {
//                // ＮＧの場合、エラーメッセージを表示します。
//                String dispMessage = MessageHandlerUtil.getMessage(DISCNCT_FAILURE_MESSAGE, null);
//                jyoukyouLabel.setText(dispMessage);
//            }
//
//        } else if (message instanceof TelContactEntryResBO) {
//        // 登録の場合の処理です。
//
//            // 正常の場合の処理です。
//            if (message.isProcessResultNormal()) {
//                // ボタンの制御をします。
//                callBtn.setEnabled(true);
//                discnctBtn.setEnabled(true);
//                // CWK2-0079 MA 修正開始
////                entryBtn.setEnabled(false);
//                entryBtn.setEnabled(true);
//                // CWK2-0079 MA 修正終了
//                closeBtn.setEnabled(true);
//                // CWK2-0079 MA 修正開始
////                codeChangeBtn.setEnabled(false);
//                codeChangeBtn.setEnabled(true);
//                // CWK2-0079 MA 修正終了
//                continueBtn.setEnabled(false);
//                // CWK2-0079 MA 修正開始
////                // 各部品の活性・非活性を制御します。
////                enabledComponent(true);
//                // CWK2-0079 MA 修正終了
//
//                // 正常の場合、エラーメッセージを表示します。
//                String dispMessage = MessageHandlerUtil.getMessage(ENTRY_SUCCESS_MESSAGE, null);
//                jyoukyouLabel.setText(dispMessage);
//
//                // 発信番号をクリアします。
//                connectTelNumber = null;
//            }
//        } else if (message instanceof TelCancelResBO) {
//            // キャンセル処理の場合です。
//            // 発呼中の場合処理をおこないます。
//            if (cancelFrame != null) {
//                // 正常の場合の処理です。
//                if (message.isProcessResultNormal()) {
//                    TelCancelResBO res = (TelCancelResBO)message;
//                    // キャンセルの結果コードを取得します。
//                    String kekkaCd = res.getKekkaCd();
//                    // 成功の場合の処理です。
//                    if (kekkaCd != null && kekkaCd.equals(String.valueOf(RenrakuKekaConstants.SUCCESS))) {
//                        // ボタンの制御をします。
//                        callBtn.setEnabled(true);
//                        // CWK2-0255 PT2 削除行
////                        discnctBtn.setEnabled(false);
//                        // CWK2-0079 MA 修正開始
////                        entryBtn.setEnabled(false);
//                        entryBtn.setEnabled(true);
//                        // CWK2-0079 MA 修正終了
//                        closeBtn.setEnabled(true);
//                        codeChangeBtn.setEnabled(true);
//
//                        // CWK2-0079 MA 削除開始
////                        // 駆付けの場合で、最後の電話番号で無い場合、活性化します。
////                        if (contactKind1RBtn.isSelected() && !connectTelNumber.equals(lastTelNumber)) {
////                            continueBtn.setEnabled(true);
////                            // 各部品の活性・非活性を制御します。
////                            enabledComponent(false);
////                        } else {
////                            continueBtn.setEnabled(false);
////                            // 各部品の活性・非活性を制御します。
////                            enabledComponent(true);
////                        }
//                        // CWK2-0079 MA 削除終了
//
//                        // 正常の場合、メッセージを表示します。
//                        String dispMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_CANCEL_MESSAGE, null);
//                        jyoukyouLabel.setText(dispMessage);
//                        // ＮＧ要因３ : 不出を設定します。
//                        ngYouinCd = NG_FUSYUTSU;
//                        // 接続番号を初期化します。
//                        connectTelColIndex = 0;
//                        connectTelRowIndex = 0;
//
//                        // リトライタイマを停止します。
//                        stop();
//                        // キャンセルフラグをtrueにします。
//                        cancelFlg = true;
//                    // 失敗の場合の処理です。
//                    } else {
//                        // ＮＧの場合、エラーメッセージを表示します。
//                        String dispMessage = MessageHandlerUtil.getMessage(CANCEL_FAILURE_MESSAGE, null);
//                        jyoukyouLabel.setText(dispMessage);
//                    }
//                } else {
//                    // ＮＧの場合、エラーメッセージを表示します。
//                    String dispMessage = MessageHandlerUtil.getMessage(CANCEL_FAILURE_MESSAGE, null);
//                    jyoukyouLabel.setText(dispMessage);
//                }
//            }
//        } else if (message instanceof TelContactInitResBO) {
//            TelContactInitResBO res = (TelContactInitResBO)message;
//            // エラーの場合画面を閉じます。
//            if (message.isProcessResultError()
//                    || res.getProcessResult().equals(TelContactInitResBO.RESULT_NO_MASTER_DATA)) {
//                endFlg = true;
//                return;
//            }
//
//            // スリープ時間をセットします。
//            String strTime = res.getRetryTime();
//            // タイマ値の初期化をおこないます。
//            initTimer(strTime);
//
//            // リトライ回数を取得します。
//            if (res.getRetryCount() != null && !res.getRetryCount().equals("")) {
//                retryCount = Integer.parseInt(res.getRetryCount());
//            }
//
//            // 連絡結果（リスト）を取得します。
//            contactResultList = res.getContactresultList();
//            // コンボ情報を設定します。
//            setCombo();
//        }
//        // キャンセルフレームを消します。
//        if (cancelFrame != null && cancelFlg) {
//            cancelFrame.closeActionPerformed();
//            cancelFrame = null;
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]CTIからの応答メッセージを設定します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param iCtiReceiveCode CTIからの応答コード
     * @return 応答コードに対応したメッセージ文字列
     */
    public String getCtiReceiveMessage(int iCtiReceiveCode) {
      // IV-V1-2-1 削除開始
//        // メッセージを格納します。
//        String strCtiReceiveMessage = "";
//
//        // 応答コードからメッセージを設定します。
//        if (iCtiReceiveCode == TelCallResBO.CTI_SUCCESS_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_SUCCESS_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_TALK_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_TALK_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_NOTELNUMBER_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_NOTELNUMBER_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_CALLTIMEOUT_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_CALLTIMEOUT_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_CALLERRER_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_CALLERRER_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_ORIGINCALLBUSSY_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_ORIGINCALLBUSSY_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_ORIGINCALLTIMEOUT_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_ORIGINCALLTIMEOUT_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_CANCEL_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_CANCEL_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_BADPARMETER_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_BADPARMETER_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_DISPOSENG_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_DISPOSENG_MESSAGE, null);
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return strCtiReceiveMessage;
      return null;
    }

    /**
     * <p>[概要]初期処理を実行します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void initialize() {
      // IV-V1-2-1 削除開始
//        // 機能IDを設定します。
//        super.setFunctionId(FUNCTION_ID);
//        // タイトルを設定します。
//        this.setTitle(FUNCTION_NAME);
//        // 実行時及び本番環境ではコメントアウト(VisualEditor編集用)
//        // 本番環境では画面中央に表示される。
//        //this.setBounds(0, 0, 740, 624);
//        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
//        // CWK2-0021FC 修正開始
////        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 740, 624));
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 740, 674));
//        // CWK2-0021FC 修正終了
//        // CS間メッセージのリスナーを登録します。
//        SupportCsMessageDispatcher.getInstance().addCsMessageListener(this);
//
//        // 東西OPC識別CDを設定します。
//        // デフォルトは共通端末情報から取得します。
//        opcSbtCd = Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn());
//
//        this.setContentPane(getJContentPane());
//        SupportCsMessageDispatcher.getInstance().addCsMessageListener(this);
//        // フォーカスオーダーは画面間パラメータ取得時に行います。
//
//        // ボタンの制御をします。
//        callBtn.setEnabled(true);
//        continueBtn.setEnabled(false);
//        discnctBtn.setEnabled(true);
//        entryBtn.setEnabled(false);
//        codeChangeBtn.setEnabled(false);
//        closeBtn.setEnabled(true);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面に値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setDisplay() {
      // IV-V1-2-1 削除開始
//        // 画面間パラメータを画面に設定します。
//        setParameter();
//        // 端末共通情報を取得します。
//        clientInfo = ClientCommonInfo.getInstance();
//        // 端末共通情報を画面に設定します。
//        setClientInfo();
//
//        // テーブル情報を作成します。
//        jContentPane.add(getTable(), null);
//        // フォーカストラヴァーサルポリシーを生成します。
//        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
//
//        // フォーカスオーダーを設定します。
//        order.addOrderComponent(contactMCompany);
//        order.addOrderComponent(contactMPost);
//        order.addOrderComponent(contactMName);
//
//        // 連絡先にフォーカスオーダーを設定します。
//        HashMap map = null;
//        for (int i = 0; i < tableDataList.size(); i++) {
//            map = (HashMap)tableDataList.get(i);
//            // CWK2-0021FC 修正開始
////            order.addOrderComponent((BaseTextField)map.get(KAISYA_NM_KEY));
////            order.addOrderComponent((BaseTextField)map.get(BUSYO_NM_KEY));
////            order.addOrderComponent((BaseTextField)map.get(TANTO_NM_KEY));
//            order.addOrderComponent((BaseTextArea)map.get(KAISYA_NM_KEY));
//            order.addOrderComponent((BaseTextArea)map.get(BUSYO_NM_KEY));
//            order.addOrderComponent((BaseTextArea)map.get(TANTO_NM_KEY));
//            // CWK2-0021FC 修正終了
//        }
//
//        order.addOrderComponent(contactKind1RBtn);
//        order.addOrderComponent(contactKind2RBtn);
//        order.addOrderComponent(contactResultCBox);
//        order.addOrderComponent(contactAiteNameCode);
//        order.addOrderComponent(codeChangeBtn);
//        order.addOrderComponent(textAreaContent.getTextArea());
//        order.addOrderComponent(callBtn);
//        order.addOrderComponent(continueBtn);
//        order.addOrderComponent(discnctBtn);
//        order.addOrderComponent(entryBtn);
//        order.addOrderComponent(closeBtn);
//
//        this.setFocusTraversalPolicy(order);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 連絡結果のコンボボックスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getCombo() {
      // IV-V1-2-1 削除開始
//        // リクエストBOを取得します。
//        TelContactInitReqBO req = new TelContactInitReqBO();
//        // 東西ＯＰＣ区分を設定します。
//        req.setOpcSbtCd(opcSbtCd);
//        // 送信元機能名をセットします。
//        req.setSenderFunctionName(FUNCTION_NAME);
//        // メッセージIDを設定します。
//        req.setMessageId(MESSAGE_ID);
//        // デシジョンポイントを設定します。
//        req.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_4);
//        // サーバ処理実行します。
//        SComEventThread thrd = new SComEventThread(this, req);
//        thrd.start();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 連絡結果のコンボボックスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setCombo() {
      // IV-V1-2-1 削除開始
//        contactResultCBox.removeAllBaseComboBoxItem();
//        if (contactResultList != null && contactResultList.size() > 0) {
//            for (int i = 0; i < contactResultList.size(); i++) {
//                Map wkMap = (Map) contactResultList.get(i);
//                String cd = wkMap.get("CD").toString();
//                String nm = wkMap.get("NM").toString();
//                contactResultCBox.addBaseComboBoxItem(new BaseComboBoxItem(nm,
//                        cd));
//            }
//            contactResultCBox.setSelectedIndex(0);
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
//        // リストです。
//        List lst = new ArrayList();
//        // 駆付け順位です。
//        int[] paramKaketuke = paramCp.getYusenJun();
//        // 連絡先区分です。
//        int[] paramRenKubun = paramCp.getRenrakuKbn();
//        // 連絡先IDです。
//        String[] paramRenrakuId = paramCp.getRenrakuId();
//        // 連絡先相手名称です。
//        String[] paramRenAite = paramCp.getRenrakuAiteNm();
//        // 連絡先部署名称です。
//        String[] paramBusyo = paramCp.getRenrakuBumnNm();
//        // 連絡先会社名称です。
//        String[] paramRenKaisya = paramCp.getRenrakuCompNm();
//        // 電話自宅です。
//        String[] paramTelHome = paramCp.getTelHome();
//        // 電話携帯です。
//        String[] paramTelMobile = paramCp.getTelMobile();
//        // 電話会社夜です。
//        String[] paramTelCompyNight = paramCp.getTelCompNight();
//        // 電話会社昼です。
//        String[] paramTelCompyDay = paramCp.getTelCompDay();
//
//        // 連絡先件数を初期化します。
//        int renrakuSakiCount = 0;
//        for (int i = 0; paramRenrakuId.length > i; i++) {
//            if (paramRenrakuId[i] == null) {
//                break;
//            }
//            // 連絡先件数を更新します。
//            renrakuSakiCount++;
//        }
//
//        // ヘッダ情報を取得します。
//        for (int i = 0; i < renrakuSakiCount; i++) {
//            // データ格納用です。
//            HashMap map = new HashMap();
//            if (paramKaketuke[i] == NullValueConstants.INT_NULL) {
//                // 駆け付け順位を格納します
//                map.put(KAKETUKE_KEY, new Integer(KAKETUKE_NOTHING));
//            } else {
//                // 駆け付け順位を格納します
//                map.put(KAKETUKE_KEY, new Integer(paramKaketuke[i]));
//            }
//            // 連絡先区分を格納します
//            map.put(RENRAKU_KBN_KEY, new Integer(paramRenKubun[i]));
//            // 連絡先IDを格納します
//            map.put(RENRAKU_ID_KEY, paramRenrakuId[i]);
//
//            // 以下については直接BaseTextFieldを作成して格納します。
//            // 連絡先会社名を格納します。
//            map.put(KAISYA_NM_KEY, getContactSCompany(paramRenKaisya[i]));
//            // 連絡先部署名を格納します。
//            map.put(BUSYO_NM_KEY, getContactSPost(paramBusyo[i]));
//            // 連絡相手名称を格納します。
//            map.put(TANTO_NM_KEY, getContactSName(paramRenAite[i]));
//
//            // 以下については直接BaseCheckBoxを作成して格納します。
//            // 会社番号（昼）を格納します。
//            map.put(TEL_KAISYA_DAY_KEY, getTelCheckBox(paramTelCompyDay[i]));
//            // 会社番号（夜）を格納します。
//            map.put(TEL_KAISYA_NIGHT_KEY, getTelCheckBox(paramTelCompyNight[i]));
//            // 携帯電話を格納します。
//            map.put(TEL_MOBILE_KEY, getTelCheckBox(paramTelMobile[i]));
//            // 自宅電話を格納します。
//            map.put(TEL_HOME_KEY, getTelCheckBox(paramTelHome[i]));
//            // リトライを格納します。
//            map.put(RETRY_KEY, getRetryCheckBox());
//
//            if (MHH.isDebug()) {
//                // 入力内容を確認します。
//                MHH.debug(
//                        "駆付け順位:" + paramKaketuke[i]
//                        + "連絡先区分:" + paramRenKubun[i]
//                        + "連絡先ID:" + paramRenrakuId[i]
//                        + "連絡先会社名:" + paramRenKaisya[i]
//                        + "連絡先部署名:" + paramBusyo[i]
//                        + "連絡相手名称:" + paramRenAite[i]
//                        + "会社番号（昼）:" + paramTelCompyDay[i]
//                        + "会社番号（夜）:" + paramTelCompyNight[i]
//                        + "携帯電話:" + paramTelMobile[i]
//                        + "自宅電話:" + paramTelHome[i]
//                );
//            }
//            // Listに格納します。
//            lst.add(map);
//        }
//
//        // 優先順位で並べ替えをします。
//        // 並べ替え実行オブジェクト
//        SortUtil sortObj = null;
//        sortObj = new SortUtil();
//        sortObj.addAscOrder(KAKETUKE_KEY);
//        tableDataList = sortObj.sort(lst);
//
//        // テーブル最大列数を設定します。
//        maxColLen = renrakuSakiCount + 1;
//
//        // 連絡先表示データ取得用のキーを設定します。
//        renrakuKey = new HashMap();
//        renrakuKey.put(Integer.toString(CONTACTS_COMPANY_INDEX), KAISYA_NM_KEY);
//        renrakuKey.put(Integer.toString(CONTACTS_POST_INDEX), BUSYO_NM_KEY);
//        renrakuKey.put(Integer.toString(CONTACTS_NAME_INDEX), TANTO_NM_KEY);
//
//        // 電話番号の取得用のキーを設定します。
//        telKey  = new HashMap();
//        telKey.put(Integer.toString(RETRY_INDEX), RETRY_KEY);
//        telKey.put(Integer.toString(TEL_KAISYA_DAY_INDEX), TEL_KAISYA_DAY_KEY);
//        telKey.put(Integer.toString(TEL_KAISYA_NIGHT_INDEX), TEL_KAISYA_NIGHT_KEY);
//        telKey.put(Integer.toString(TEL_MOBILE_INDEX), TEL_MOBILE_KEY);
//        telKey.put(Integer.toString(TEL_HOME_INDEX), TEL_HOME_KEY);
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
//            // メインパネルです。
//            jContentPane = new BasePanel();
//            jContentPane.setLayout(null);
//            // ラベルです。
//            jContentPane.add(getRenrakuAiteSimeiCdLabel(), null);
//            jContentPane.add(getRenrakuMotoLabel(), null);
//            jContentPane.add(getRenrakuKekkaLabel(), null);
//            jContentPane.add(getRenrakuNaiyoLabel(), null);
//            jContentPane.add(getJyoukyouLabel(), null);
//            // ラジオボタンです。
//            jContentPane.add(getContactKind1RBtn(), null);
//            jContentPane.add(getContactKind2RBtn(), null);
//            // テキストフィールドです。
//            jContentPane.add(getContactMName());
//            jContentPane.add(getContactMPost());
//            jContentPane.add(getContactMCompany());
//            jContentPane.add(getContactAiteNameCode());
//            // コンボボックスです。
//            jContentPane.add(getContactResultCBox(), null);
//            // テキストエリアです。
//            jContentPane.add(getTextAreaContent(), null);
//            // ボタンです。
//            jContentPane.add(getCloseBtn(), null);
//            jContentPane.add(getCallBtn(), null);
//            jContentPane.add(getDiscnctBtn(), null);
//            jContentPane.add(getEntryBtn(), null);
//            jContentPane.add(getCodeChangeBtn(), null);
//            jContentPane.add(getContinueBtn(), null);
//            // テーブルはパラメータを受け取り後作成します。
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return jContentPane;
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
//            renrakuMotoLabel.setBounds(12, 12, 80, 25);
//            renrakuMotoLabel.setText("連絡元：");
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return renrakuMotoLabel;
      return null;
    }

    /**
     * <p>[概 要] 連絡相手氏名コードラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡相手氏名コードラベル
     */
    private BaseLabel getRenrakuAiteSimeiCdLabel() {
      // IV-V1-2-1 削除開始
//        if (renrakuAiteSimeiCdLabel == null) {
//            renrakuAiteSimeiCdLabel = new BaseLabel();
//            // CWK2-0021FC 修正開始
////            renrakuAiteSimeiCdLabel.setBounds(12, 434, 150, 25);
//            renrakuAiteSimeiCdLabel.setBounds(12, 484, 150, 25);
//            // CWK2-0021FC 修正終了
//            // CWK2-0079 MA 修正開始
////            renrakuAiteSimeiCdLabel.setText("連絡相手氏名コード :");
//            renrakuAiteSimeiCdLabel.setText("連絡相手ユーザコード :");
//            // CWK2-0079 MA 修正終了
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return renrakuAiteSimeiCdLabel;
      return null;
    }

    /**
     * <p>[概 要] 連絡結果ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡結果ラベル
     */
    private BaseLabel getRenrakuKekkaLabel() {
      // IV-V1-2-1 削除開始
//        if (renrakuKekkaLabel == null) {
//            renrakuKekkaLabel = new BaseLabel();
//            // CWK2-0021FC 修正開始
////            renrakuKekkaLabel.setBounds(12, 403, 150, 25);
//            renrakuKekkaLabel.setBounds(12, 453, 150, 25);
//            // CWK2-0021FC 修正終了
//            renrakuKekkaLabel.setText("連絡結果     :");
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return renrakuKekkaLabel;
      return null;
    }

    /**
     * <p>[概 要] 連絡内容ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡内容ラベル
     */
    private BaseLabel getRenrakuNaiyoLabel() {
      // IV-V1-2-1 削除開始
//        if (renrakuNaiyoLabel == null) {
//            renrakuNaiyoLabel = new BaseLabel();
//            // CWK2-0021FC 修正開始
////            renrakuNaiyoLabel.setBounds(12, 465, 150, 25);
//            renrakuNaiyoLabel.setBounds(12, 515, 150, 25);
//            // CWK2-0021FC 修正終了
//            renrakuNaiyoLabel.setText("連絡内容     :");
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return renrakuNaiyoLabel;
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
//            // CWK2-0225 PT2 修正開始
////            jyoukyouLabel.setBounds(12, 531, 400, 25);
//            jyoukyouLabel.setBounds(12, 581, 400, 25);
//            // CWK2-0225 PT2 修正終了
//            jyoukyouLabel.setText("");
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return jyoukyouLabel;
      return null;
    }

    /**
     * <p>[概 要] ラジオボタン連絡種類1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 駆付連絡ラジオボタン
     */
    private BaseRadioButton getContactKind1RBtn() {
      // IV-V1-2-1 削除開始
//        if (contactKind1RBtn == null) {
//            contactKind1RBtn = new BaseRadioButton();
//            contactKind1RBtn.setText("駆付連絡");
//            // CWK2-0021FC 修正開始
////            contactKind1RBtn.setBounds(12, 372, 100, 25);
//            // CWK2-0079 MA 修正開始
////            contactKind1RBtn.setBounds(12, 422, 100, 25);
//            contactKind1RBtn.setBounds(12, 136, 100, 25);
//            // CWK2-0079 MA 修正終了
//            // CWK2-0021FC 修正終了
//            contactKind1RBtn.addItemListener(new ItemListener() {
//                public void itemStateChanged(ItemEvent e) {
//                        changeContactKind(e);
//                    }
//                });
//            contactKind1RBtn.setSelected(true);
//            groupKind.add(contactKind1RBtn);
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return contactKind1RBtn;
      return null;
    }

    /**
     * <p>[概 要] ラジオボタン連絡種類2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報連絡ラジオボタン
     */
    private BaseRadioButton getContactKind2RBtn() {
      // IV-V1-2-1 削除開始
//        if (contactKind2RBtn == null) {
//            contactKind2RBtn = new BaseRadioButton();
//            contactKind2RBtn.setText("情報連絡");
//            // CWK2-0021FC 修正開始
////            contactKind2RBtn.setBounds(118, 372, 100, 25);
//            // CWK2-0079 MA 修正開始
////            contactKind2RBtn.setBounds(118, 422, 100, 25);
//            contactKind2RBtn.setBounds(118, 136, 100, 25);
//            // CWK2-0079 MA 修正終了
//            // CWK2-0021FC 修正終了
//            contactKind2RBtn.addItemListener(new ItemListener() {
//                public void itemStateChanged(ItemEvent e) {
//                        changeContactKind(e);
//                    }
//                });
//            groupKind.add(contactKind2RBtn);
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return contactKind2RBtn;
      return null;
    }

    /**
     * <p>[概 要] 連絡種別の変更のイベントを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e イベント
     */
    private void changeContactKind(ItemEvent e) {
      // IV-V1-2-1 削除開始
//        // スライドチェックボックスが無い場合は、処理を行いません。
//        if (slideCheckBox == null) {
//            return;
//        }
//        if (e.getStateChange() == ItemEvent.SELECTED) {
//            // CWK2-0079 MA 追加開始
//            entryBtn.setEnabled(false);
//            codeChangeBtn.setEnabled(false);
//            // CWK2-0079 MA 追加終了
//            // チェックボックスをクリアします。
//            clearCheckBox();
//            // スライドのチェックボックスをクリアします。
//            slideCheckBox.setSelected(false);
//            // CWK2-0021FC 修正開始
////            // AWTイベントディスパッチスレッドで非同期的に実行
////            SwingUtilities.invokeLater(new Runnable() {
////                public void run() {
////                    // 明細データを作成します。
////                    createTableData();
////                }
////            });
//            // テーブルの明細行を設定
//            createTableData();
//            // CWK2-0021FC 修正終了
//        }
      // IV-V1-2-1 削除終了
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
//            contactMCompany = new BaseTextField();
//            // 文字数制限を設定します。
//            contactMCompany.setBounds(12, 43, 250, 25);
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
//            contactMPost = new BaseTextField();
//            // 文字数制限を設定します。
//            contactMPost.setBounds(12, 74, 370, 25);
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
//            contactMName = new BaseTextField();
//            // 文字数制限を設定します。
//            contactMName.setBounds(12, 105, 190, 25);
//            contactMName.setLimitLen(30, false);
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return contactMName;
      return null;
    }

    /**
     * <p>[概 要] 連絡先会社テキストエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContactSCompany 連絡先会社名称です。
     * @return 連絡先会社名称テキストエリア
     */
    // CWK2-0021FC 修正開始
//    private BaseTextField getContactSCompany(String newContactSCompany) {
//        // テキストフィールドをセットします。
//        BaseTextField texField = new BaseTextField();
//        texField.setLimitLen(30, false);
//        texField.setSize(194, 25);
//        texField.setText(newContactSCompany);
//        texField.setOpaque(false);
//        return texField;
//    }
    private BaseTextArea getContactSCompany(String newContactSCompany) {
      // IV-V1-2-1 削除開始
//        BaseTextArea texField = new BaseTextArea();
//        texField.setLimitLen(40);
//        texField.getTextArea().setRows(2);
//        texField.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
//        texField.setBorder(BorderFactory.createEmptyBorder());
//        texField.setSize(192, 50);
//        texField.setText(newContactSCompany);
//        texField.setOpaque(false);
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return texField;
      return null;
    }
    // CWK2-0021FC 修正終了

    /**
     * <p>[概 要] 連絡先部署テキストエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContactSPost 連絡先部署名称です。
     * @return 連絡先部署名称テキストエリア
     */
    // CWK2-0021FC 修正開始
//    private BaseTextField getContactSPost(String newContactSPost) {
//        // テキストフィールドをセットします。
//        BaseTextField texField = new BaseTextField();
//        texField.setLimitLen(30, false);
//        texField.setSize(194, 25);
//        texField.setText(newContactSPost);
//        texField.setOpaque(false);
//        return texField;
//    }
    private BaseTextArea getContactSPost(String newContactSPost) {
      // IV-V1-2-1 削除開始
//        BaseTextArea texField = new BaseTextArea();
//        texField.setLimitLen(60);
//        texField.getTextArea().setRows(2);
//        texField.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
//        texField.setBorder(BorderFactory.createEmptyBorder());
//        texField.setSize(192, 50);
//        texField.setText(newContactSPost);
//        texField.setOpaque(false);
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return texField;
      return null;
    }
    // CWK2-0021FC 修正終了

    /**
     * <p>[概 要] 連絡先担当者名称テキストエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContactSName 連絡先担当者名称です。
     * @return 連絡先担当者名称テキストエリア
     */
    // CWK2-0021FC 修正開始
//    private BaseTextField getContactSName(String newContactSName) {
//        // テキストフィールドをセットします。
//        BaseTextField texField = new BaseTextField();
//        texField.setLimitLen(30, false);
//        texField.setSize(194, 25);
//        texField.setText(newContactSName);
//        texField.setOpaque(false);
//        return texField;
//    }
    private BaseTextArea getContactSName(String newContactSName) {
      // IV-V1-2-1 削除開始
//        BaseTextArea texField = new BaseTextArea();
//        texField.setLimitLen(30);
//        texField.getTextArea().setRows(1);
//        texField.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
//        texField.setBorder(BorderFactory.createEmptyBorder());
//        texField.setSize(192, 25);
//        texField.setText(newContactSName);
//        texField.setOpaque(false);
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return texField;
      return null;
    }
    // CWK2-0021FC 修正終了

    /**
     * <p>[概 要] チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return checkBox スライドチェックボックス
     */
    private BaseCheckBox getSlideCheckBox() {
      // IV-V1-2-1 削除開始
//        if (slideCheckBox == null) {
//            slideCheckBox = new BaseCheckBox("スライド");
//            // チェックボックスを透明化に設定します。
//            slideCheckBox.setOpaque(false);
//            // サイズを設定します。
//            slideCheckBox.setSize(120, 20);
//            // CWK2-0079 MA 追加行
//            slideCheckBox.setEnabled(false);
//            // チェックボックスにアクションを追加します。
//            slideCheckBox.addItemListener(new ItemListener() {
//                public void itemStateChanged(ItemEvent e) {
//                    // チェックボックス押下時の処理です。
//                    checkSlideBox(e);
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return slideCheckBox;
      return null;
    }

    /**
     * <p>[概 要] チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return checkBox リトライチェックボックス
     */
    private BaseCheckBox getRetryCheckBox() {
      // IV-V1-2-1 削除開始
//        BaseCheckBox checkBox = new BaseCheckBox("リトライ");
//        // チェックボックスを透明化に設定します。
//        checkBox.setOpaque(false);
//        // サイズを設定します。
//        checkBox.setSize(120, 20);
//        // CWK2-0079 MA 追加行
//        checkBox.setEnabled(false);
//        // チェックボックスにアクションを追加します。
//        checkBox.addItemListener(new ItemListener() {
//            public void itemStateChanged(ItemEvent e) {
//                checkSlideBox(e);
//            }
//        });
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return checkBox;
      return null;
    }

    /**
     * <p>[概 要] チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param label チェックボックスに設定するラベルです。
     * @return checkBox 電話番号チェックボックス
     */
    private BaseCheckBox getTelCheckBox(String label) {
      // IV-V1-2-1 削除開始
//        BaseCheckBox checkBox = new BaseCheckBox(label);
//        // チェックボックスを透明化に設定します。
//        checkBox.setOpaque(false);
//        // サイズを設定します。
//        checkBox.setSize(140, 20);
//        // チェックボックスにアクションを追加します。
//        checkBox.addItemListener(new ItemListener() {
//            public void itemStateChanged(ItemEvent e) {
//                checkSlideBox(e);
//            }
//        });
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return checkBox;
      return null;
    }

    /**
     * <p>[概 要] チェックボックス押下時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e チェックボックスのイベント
     */
    private void checkSlideBox(ItemEvent e) {
      // IV-V1-2-1 削除開始
//        // スライドチェックボックスが押下された場合の処理です。
//        if (e.getItemSelectable() == slideCheckBox) {
//            // チェックボックスが外れた場合、すべてのチェックを解除します。
//            if (e.getStateChange() == ItemEvent.DESELECTED) {
//                // チェックボックスをクリアします。
//                clearCheckBox();
//                // チェックボックスを活性にします。
//                enabledCheckBox(true);
//            } else {
//                // チェックボックスをクリアします。
//                clearCheckBox();
//                // チェックボックスを非活性にします。
//                enabledCheckBox(true);
//            }
//            // 駆付連絡の場合
//            if (contactKind1RBtn.isSelected()) {
//                enabledCheckBox(false);
//            }
//        } else {
//        // スライドチェックボックス以外の処理です。
//            // チェックボックスが選択された場合のチェックをします。
//            if (e.getStateChange() == ItemEvent.SELECTED) {
//                // 複数チェックされてスライドチェックボックスが選択されていない場合の処理です。
//                if (getCheckCount(true) && !slideCheckBox.isSelected()) {
//                    // チェックボックスをクリアします。
//                    //clearCheckBox();
//                    // 状態を戻します。
//                    ((BaseCheckBox)e.getItemSelectable()).setSelected(true);
//                }
//            }
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] チェックボックス押下時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e チェックボックスのイベント
     */
    private void checkBox(ActionEvent e) {
      // IV-V1-2-1 削除開始
//        // チェックボックス選択数格納用です。
//        int checkCnt = 0;
//
//        // チェックされた列番格納用です。
//        int checkClm = 0;
//
//        // チェックボックス格納用です。
//        BaseCheckBox checkbox = null;
//
//        // スライドチェックボックスが選択されていない場合の処理です
//        if (!slideCheckBox.isSelected()) {
//
//            // チェックボックスのチェック数をカウントします(CWK2-0079MAにより1件のみチェックされる仕様に変更)
//            for (int i = 1; i <= tableDataList.size(); i++) {
//                for (int j = 0; j < MAX_DATA_ROWS; j++) {
//                    checkbox = (BaseCheckBox)(
//                                    (HashMap)(tableDataList.get((i - 1)))).get(
//                                    telKey.get(Integer.toString(j)));
//                    // リトライのチェックボックスはカウントしません
//                    if (j != 0 && checkbox.isSelected()) {
//                        checkCnt++;
//                        checkClm = i;
//                    }
//                }
//            }
//            if (MHH.isDebug()) {
//                MHH.debug("トータルチェック数：" + checkCnt);
//            }
//            // チェックボックスの制御を行います
//            for (int i = 1; i <= tableDataList.size(); i++) {
//                for (int j = 0; j < MAX_DATA_ROWS; j++) {
//                    checkbox = (BaseCheckBox)(
//                                    (HashMap)(tableDataList.get((i - 1)))).get(
//                                    telKey.get(Integer.toString(j)));
//                    // どこかにチェックがある場合
//                    if (checkCnt == 1) {
//                        // チェックされている列のリトライ部分
//                        if (j == 0 && i == checkClm) {
//                            // CWK2-0079 MA 修正開始
////                            checkbox.setEnabled(true);
//                            checkbox.setEnabled(false);
//                            // CWK2-0079 MA 修正終了
//                        // チェックされている部分
//                        } else if (checkbox.isSelected() && j != 0) {
//                            checkbox.setEnabled(true);
//                            // CWK2-0079 MA 追加開始
//                            startTelNumber = checkbox.getText();
//                            // CWK2-0079 MA 追加終了
//                        // リトライ以外の部分
//                        } else {
//                            checkbox.setEnabled(false);
//                        }
//                    // どこにもチェックがない状態になった場合
//                    } else if (checkCnt == 0) {
//                        // CWK2-0020FC 修正開始
////                        checkbox.setEnabled(true);
//                        // 電話番号が設定されていない場合
//                        if (checkbox.getText() == null || checkbox.getText().equals("")) {
//                            checkbox.setEnabled(false);
//                        } else {
//                            checkbox.setEnabled(true);
//                        }
//                        // CWK2-0020FC 修正終了
//                    }
//                    // CWK2-0079 MA 追加開始
//                    // リトライチェックボックスは常時非活性とする
//                    if (j == 0) {
//                        checkbox.setEnabled(false);
//                    }
//                    // CWK2-0079 MA 追加終了
//                }
//            }
//        }
//        // 駆付連絡の場合
//        if (contactKind1RBtn.isSelected()) {
//            enabledCheckBox(false);
//        }
//        // CWK2-0079 MA 追加開始
//        // 電話番号がチェックされている場合、コード変換ボタンと登録ボタンを活性化させます。
//        if (checkCnt > 0) {
//            entryBtn.setEnabled(true);
//            codeChangeBtn.setEnabled(true);
//        } else {
//            entryBtn.setEnabled(false);
//            codeChangeBtn.setEnabled(false);
//        }
//        // チェックされている列を格納します。(コード変換時に使用)
//        checkTelColIndex = checkClm;
//        // CWK2-0079 MA 追加終了
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] チェックボックスをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void clearCheckBox() {
      // IV-V1-2-1 削除開始
//        // チェックボックス格納用です。
//        BaseCheckBox checkbox = null;
//        // 電話番号が選択されているかどうかチェックします。
//        for (int i = 1; i <= tableDataList.size(); i++) {
//            for (int j = 0; j < MAX_DATA_ROWS; j++) {
//                checkbox = (BaseCheckBox)(
//                                (HashMap)(tableDataList.get((i - 1)))).get(
//                                telKey.get(Integer.toString(j)));
//                checkbox.setSelected(false);
//                checkbox.setEnabled(true);
//            }
//        }
      // IV-V1-2-1 削除終了
    }

    // CWK2-0079 MA 削除開始
//    /**
//     * <p>[概 要] 画面内の部品の活性・非活性を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param flg 活性/非活性
//     */
//    private void enabledComponent(boolean flg) {
//
//        // CWK2-0079 MA 修正開始
//        // スライドの活性・非活性を設定します。
////        slideCheckBox.setEnabled(flg);
//        slideCheckBox.setEnabled(false);
//        // CWK2-0079 MA 修正終了
//        // 駆付連絡の活性・非活性を設定します。
//        contactKind1RBtn.setEnabled(flg);
//        // 情報連絡の活性・非活性を設定します。
//        contactKind2RBtn.setEnabled(flg);
//
//        // チェックボックスの活性・非活性を設定します。
//        BaseCheckBox checkbox = null;
//        // 電話番号が選択されているかどうかチェックします。
//        for (int i = 1; i <= tableDataList.size(); i++) {
//            for (int j = 0; j < MAX_DATA_ROWS; j++) {
//                checkbox = (BaseCheckBox)(
//                                (HashMap)(tableDataList.get((i - 1)))).get(
//                                telKey.get(Integer.toString(j)));
//                checkbox.setEnabled(flg);
//            }
//        }
//        // CWK2-0021FC 修正開始
////        // AWTイベントディスパッチスレッドで非同期的に実行
////        SwingUtilities.invokeLater(new Runnable() {
////            public void run() {
////                // 明細データを作成します。
////                createTableData();
////            }
////        });
//        // テーブルの明細行を設定
//        createTableData();
//        // CWK2-0021FC 修正終了
//    }
    // CWK2-0079 MA 削除終了

    /**
     * <p>[概 要] 駆付け優先順位がないチェックボックスを制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg 活性/非活性
     */
    private void enabledCheckBox(boolean flg) {
      // IV-V1-2-1 削除開始
//        // チェックボックス格納用です。
//        BaseCheckBox checkbox = null;
//        // 電話番号が選択されているかどうかチェックします。
//        for (int i = 1; i <= tableDataList.size(); i++) {
//            Map map = (Map)tableDataList.get((i - 1));
//            // 駆付け優先順位がないチェックボックスを制御します。
//            if (Integer.parseInt(String.valueOf(map.get(KAKETUKE_KEY))) == KAKETUKE_NOTHING) {
//                for (int j = 0; j < MAX_DATA_ROWS; j++) {
//                    checkbox = (BaseCheckBox)(
//                            (HashMap)(tableDataList.get((i - 1)))).get(
//                            telKey.get(Integer.toString(j)));
//                    if (!flg) {
//                        // 選択を解除して非活性化します。
//                        checkbox.setSelected(false);
//                        checkbox.setEnabled(false);
//                    } else {
//                        // CWK2-0079 MA 修正開始
////                        // 活性化します。
////                        checkbox.setEnabled(true);
//                        // リトライチェックボックスは常時非活性
//                        if (j == 0) {
//                            checkbox.setEnabled(false);
//                        } else {
//                            // 活性化します。
//                            checkbox.setEnabled(true);
//                        }
//                        // CWK2-0079 MA 修正終了
//                    }
//                }
//            }
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] チェックボックスの選択状態取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param retryCheckFlg リトライチェックボックスを数えるかどうか
     * @return 複数チェックされているかどうか
     */
    private boolean getCheckCount(boolean retryCheckFlg) {
      // IV-V1-2-1 削除開始
//        // 返却値です。
//        boolean result = false;
//        // 検索列でチェックされているかどうかです。
//        boolean checkFlg = false;
//        // チェックされている数です。
//        int checkCount = 0;
//        // 検索開始行です。
//        int startRowIndex = 1;
//
//        // リトライもチェックする場合、検索開始行を0に設定します。
//        if (retryCheckFlg) {
//            startRowIndex = 0;
//        }
//
//        // 電話番号が選択されている件数を取得します。
//        for (int i = 0; i < tableDataList.size(); i++) {
//            for (int j = startRowIndex; j < MAX_DATA_ROWS; j++) {
//                if (((BaseCheckBox)(
//                        (HashMap)(tableDataList.get((i)))).get(
//                                telKey.get(Integer.toString(j)))).isSelected()) {
//                    checkFlg = true;
//                    break;
//                }
//            }
//            // チェックされている場合、カウントアップします。
//            if (checkFlg) {
//                checkCount++;
//            }
//
//            // チェックボックス押下時のチェック数確認の場合は、カウント数が２件以上になった場合、trueを返します。
//            // 発信押下時のチェック数確認の場合は、カウント数が１件以上になった場合、trueを返します。
//            if ((retryCheckFlg && checkCount > 1)
//                    || (!retryCheckFlg && checkCount > 0)
//                    ) {
//                result = true;
//                break;
//            } else {
//                // チェックフラグをfalseに設定して次の列を再検索します。
//                checkFlg = false;
//            }
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return result;
      return true;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡相手氏名コードテキストフィールド
     */
    private BaseTextField getContactAiteNameCode() {
      // IV-V1-2-1 削除開始
//        if (contactAiteNameCode == null) {
//            contactAiteNameCode = new BaseTextField();
//            // 文字数制限を設定します。
//            // CWK2-0021FC 修正開始
////            contactAiteNameCode.setBounds(168, 434, 120, 25);
//            contactAiteNameCode.setBounds(168, 484, 120, 25);
//            // CWK2-0021FC 修正終了
//            contactAiteNameCode.setLimitLen(15, false);
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return contactAiteNameCode;
      return null;
    }

    /**
     * <p>[概 要] 連絡結果コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡結果コンボボックス
     */
    protected BaseComboBox getContactResultCBox() {
      // IV-V1-2-1 削除開始
//        if (contactResultCBox == null) {
//            contactResultCBox = new BaseComboBox();
//            // CWK2-0021FC 修正開始
////            contactResultCBox.setBounds(168, 403, 60, 25);
//            contactResultCBox.setBounds(168, 453, 60, 25);
//            // CWK2-0021FC 修正終了
//            // CWK2-0079 MA 追加開始
//            contactResultCBox.addItemListener(new ItemListener() {
//                public void itemStateChanged(ItemEvent e) {
//                    if (e.getStateChange() == ItemEvent.SELECTED) {
//                        contactResultCBoxChangeActionPerformed();
//                    }
//                }
//            });
//
//            // CWK2-0079 MA 追加終了
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return contactResultCBox;
      return null;
    }

    /**
     * <p>[概 要] コンボボックス選択値が変更された場合、呼ばれます。</p>
     * <p>[詳 細] 発信処理後に連絡結果を変更した場合は、正常(空)を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * CWK2-0079 MAにより追加
     */
    protected void contactResultCBoxChangeActionPerformed() {
      // IV-V1-2-1 削除行
      // ngYouinCd = String.valueOf(RenrakuKekaConstants.SUCCESS);
    }

    /**
     * <p>[概 要] 連絡内容テキストエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡内容テキストエリア
     */
    private BaseTextArea getTextAreaContent() {
      // IV-V1-2-1 削除開始
//        if (textAreaContent == null) {
//            textAreaContent = new BaseTextArea();
//            textAreaContent.setLimitLen(200);
//            // CWK2-0021FC 修正開始
////            textAreaContent.setBounds(168, 465, 285, 60);
//            textAreaContent.setBounds(168, 515, 285, 60);
//            // CWK2-0021FC 修正終了
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return textAreaContent;
      return null;
    }


    /**
     * <p>[概 要] テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getTable() {
      // IV-V1-2-1 削除開始
//        if (table == null) {
//            table = new BaseTable();
//            // テーブルを作成します。
//            createTable();
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return table;
      return null;
    }

    /**
     * <p>[概 要] テーブル情報を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createTable() {
      // IV-V1-2-1 削除開始
//        columnWidth = new int[maxColLen];
//        columnWidth[0] = 129;
//        for (int i = 1; i < maxColLen; i++) {
//            columnWidth[i] = 193;
//        }
//
//        // ヘッダ情報を作成します。
//        createTableHeader();
//        // CWK2-0021FC 修正開始
////        // AWTイベントディスパッチスレッドで非同期的に実行
////        SwingUtilities.invokeLater(new Runnable() {
////            public void run() {
////                // 明細データを作成します。
////                createTableData();
////            }
////        });
//        // テーブルの明細行を設定
//        createTableData();
//        // CWK2-0021FC 修正終了
//        table.setEnabled(true);
//        // CWK2-0021FC 修正開始
////        table.setBounds(12, 136, 708, 218);
//        // CWK2-0079 MA 修正開始
////        table.setBounds(12, 136, 708, 262);
//        table.setBounds(12, 167, 708, 262);
//        // CWK2-0079 MA 修正終了
//        // CWK2-0021FC 修正終了
//        table.setSelectionPolicy(JCTableEnum.SELECT_NONE);
//        table.setVertSBDisplay(JCTableEnum.SBDISPLAY_AS_NEEDED);
//
//        table.repaint();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブルのヘッダを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createTableHeader() {
      // IV-V1-2-1 削除開始
//        table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//        // ヘッダ行(複数行のヘッダをグループ化するためにBaseTableRowGroupを用いる)です。
//        BaseTableRowGroup columnHeader = new BaseTableRowGroup(maxColLen);
//        // ボーダーサイドです。
//        int cellBorderSide = 0;
//        // セルスタイルです。
//        BaseCellStyle cellStyle = null;
//        // データ行です。
//        BaseTableRow tablerow = null;
//
//        for (int rowIndex = 0; rowIndex < MAX_HEADER_ROWS; rowIndex++) {
//            // カラム数を指定して、行のインスタンスを作成します。
//            tablerow = new BaseTableRow(maxColLen);
//
//            for (int colIndex = 0; colIndex < maxColLen; colIndex++) {
//                // セルスタイルを作成し以下設定します。
//                cellStyle = new BaseCellStyle();
//                // カラムのボーダー設定変数を初期化します。
//                cellBorderSide = 0;
//                // 水平位置を左寄せに設定します。
//                cellStyle.setHorizontalAlignment(BaseLabel.LEFT);
//
//                // CWK2-0021FC 修正開始
////                // セルの高さを指定します。
////                tablerow.setHeight(ROW_HEIGHT);
//                // セルが連絡先会社名称または連絡先部署名称の場合
//                if ((colIndex != FIX_COL_INDEX)
//                    && (rowIndex == CONTACTS_COMPANY_INDEX || rowIndex == CONTACTS_POST_INDEX)) {
//
//                    // セルの高さを倍に設定
//                    tablerow.setHeight(ROW_HEIGHT * 2);
//                } else {
//
//                    // セルの高さを設定
//                    tablerow.setHeight(ROW_HEIGHT);
//                }
//                // CWK2-0021FC 修正終了
//
//                if (rowIndex == FIX_ROW_INDEX) {
//
//                    // 駆付要請順位行のカラムの表示です。
//                    // 水平位置を中央に設定します。
//                    cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
//                    // 上下左右のボーダー有りに設定します。
//                    cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_LEFT
//                                | JCTableEnum.BORDERSIDE_RIGHT
//                                | JCTableEnum.BORDERSIDE_TOP
//                                | JCTableEnum.BORDERSIDE_BOTTOM;
//
//                    // 最初の列の場合の処理です。
//                    if (colIndex == FIX_COL_INDEX) {
//                        // ラベルをセットします。
//                        tablerow.setValueAt("駆付要請順位", colIndex);
//                    } else {
//                        // 駆付要請順位をセットします。
//                        String kaketuke = ((Integer)(
//                                (HashMap)(tableDataList.get(
//                                        (colIndex - 1)))).get(KAKETUKE_KEY)).toString();
//                        if (Integer.parseInt(kaketuke) == KAKETUKE_NOTHING) {
//                            tablerow.setValueAt("-", colIndex);
//                        } else {
//                            tablerow.setValueAt(kaketuke, colIndex);
//                        }
//                    }
//                    // セルの編集不可に設定します。
//                    cellStyle.setEditable(false);
//
//                } else if (rowIndex == CONTACTS_COMPANY_INDEX && colIndex == FIX_COL_INDEX) {
//
//                    // 連絡先ラベルのカラムの表示です。
//                    // 垂直位置を中央に設定します。
//                    cellStyle.setVerticalAlignment(BaseLabel.CENTER);
//                    // 水平位置を中央に設定
//                    cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
//                    // 上下左右のボーダー有りに設定します。
//                    cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_LEFT
//                                | JCTableEnum.BORDERSIDE_RIGHT;
//                    // ラベルをセットします。
//                    tablerow.setValueAt("連絡先", colIndex);
//                    // セルの編集不可に設定します。
//                    cellStyle.setEditable(false);
//                } else if ((colIndex != FIX_COL_INDEX)
//                             && (rowIndex == CONTACTS_COMPANY_INDEX
//                              || rowIndex == CONTACTS_POST_INDEX
//                              || rowIndex == CONTACTS_NAME_INDEX)) {
//                    // 連絡先テキストボックス表示行の処理です。
//
//                    // セルの編集可に設定します。
//                    cellStyle.setEditable(true);
//                    // 垂直位置を中央に設定します。
//                    cellStyle.setVerticalAlignment(BaseLabel.CENTER);
//                    // 左右のボーダー有りに設定します。
//                    cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_LEFT
//                                | JCTableEnum.BORDERSIDE_RIGHT;
//                    // パネルを作成します。
//                    TableCellPanel panel = new TableCellPanel();
//                    // 水平位置を左に設定します。
//                    panel.setHorizontalAlignment(BaseLabel.CENTER);
//                    // 垂直位置を真ん中に設定します。
//                    panel.setVerticalAlignment(BaseLabel.CENTER);
//                    // CWK2-0021FC 修正開始
//                    // テキストをパネルに設置します。
////                    panel.add((BaseTextField)(
////                            (HashMap)(tableDataList.get((colIndex - 1)))).get(
////                                    renrakuKey.get(Integer.toString(rowIndex))));
//                    panel.add((BaseTextArea)(
//                            (HashMap)(tableDataList.get((colIndex - 1)))).get(
//                                    renrakuKey.get(Integer.toString(rowIndex))));
//                    // CWK2-0021FC 修正終了
//                    // パネルを設定します。
//                    tablerow.setValueAt(panel, colIndex);
//                    cellStyle.setBackground(BaseColorConstants.BACK_WIDGETS_FIELD);
//                } else {
//                    // その他空白行の表示です。
//
//                    // セルの高さを指定します。
//                    tablerow.setHeight(1);
//                    // 上下左右のボーダー有りに設定します。
//                    cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_LEFT
//                                | JCTableEnum.BORDERSIDE_RIGHT;
//                    // カラム名称をセットします。
//                    tablerow.setValueAt(EMPTY_COLUMN_STRING, colIndex);
//                    // セルの編集不可に設定します。
//                    cellStyle.setEditable(false);
//                }
//                // カラムヘッダセルのボーダーサイド設定します。
//                cellStyle.setCellBorderSides(cellBorderSide);
//                // スタイルをセットします。
//                tablerow.setCellStyleAt(cellStyle, colIndex);
//            }
//            // 作成した行をヘッダーに設定します。
//            columnHeader.addTableRow(tablerow);
//        }
//        // テーブルにヘッダを追加します。
//        table.setColumnHeader(columnHeader, columnWidth);
//        // セルを結合します。
//        table.addSpannedRange(new JCCellRange(1, 0, 6, 0));
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブルの明細行を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createTableData() {
      // IV-V1-2-1 削除開始
//        // すべてのデータを削除します。
//        table.removeAllData();
//
//        table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//        table.setFrozenColumns(1);
//
//        // 明細行グループです。
//        // CWK2-0021FC 修正開始
////        BaseTableRowGroup columnData = new BaseTableRowGroup(maxColLen, MAX_DATA_ROWS, INCREMENT_GAP);
//        final BaseTableRowGroup columnData = new BaseTableRowGroup(maxColLen, MAX_DATA_ROWS, INCREMENT_GAP);
//        // CWK2-0021FC 修正終了
//        // ボーダーサイドです。
//        int cellBorderSide = 0;
//        // セルスタイルです。
//        BaseCellStyle cellStyle = null;
//        // データ行です。
//        BaseTableRow tablerow = null;
//
//        for (int rowIndex = 0; rowIndex < MAX_DATA_ROWS; rowIndex++) {
//            // カラム数を指定して、行のインスタンスを作成します。
//            tablerow = new BaseTableRow(maxColLen);
//            tablerow.setHeight(ROW_HEIGHT);
//            for (int colIndex = 0; colIndex < maxColLen; colIndex++) {
//                // セルスタイルを作成し以下設定します。
//                cellStyle = new BaseCellStyle();
//                // カラムのボーダー設定変数です。
//                cellBorderSide = 0;
//                // 左右のボーダー有りです。
//                cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_LEFT
//                                | JCTableEnum.BORDERSIDE_RIGHT;
//                // 3行間隔上ボーダーあり設定します。
//                if (rowIndex % ROW_GROUP_SIZE == 0) {
//                    cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_TOP;
//                // 最後の行は下ボーダーあり設定です。
//                } else if (rowIndex == MAX_DATA_ROWS - 1) {
//                    cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_BOTTOM;
//                }
//                // ボーダーサイドを設定します。
//                cellStyle.setCellBorderSides(cellBorderSide);
//
//                // 各エリアを設定します。
//                if (colIndex == FIX_COL_INDEX && rowIndex == FIX_ROW_INDEX) {
//                    // スライドのチェックボックスを設定します。
//                    tablerow.setValueAt(getSlideCheckBox(), colIndex);
//                    // 使用可否を設定します。
//                    if (contactKind2RBtn.isSelected() || continueBtn.isEnabled()) {
//                        // 情報連絡の場合はスライドを非活性にします。
//                        // 継続ボタンが押下可能の場合は、非活性にします。
//                        slideCheckBox.setEnabled(false);
//                    } else {
//                        // CWK2-0079 MA 修正開始
//                        // 情報連絡の場合はスライドを非活性にします。
////                        slideCheckBox.setEnabled(true);
//                        slideCheckBox.setEnabled(false);
//                        // CWK2-0079 MA 修正終了
//                    }
//                    // １件の場合は非活性にします。
//                    if (maxColLen < 3) {
//                        slideCheckBox.setEnabled(false);
//                    }
//                } else if (colIndex == FIX_COL_INDEX && rowIndex != FIX_ROW_INDEX) {
//                    // 電話番号の固定列の表示をします。
//                    String telTitle = "";
//                    if (rowIndex == TEL_KAISYA_DAY_INDEX) {
//                        telTitle = "電話番号（会社昼間）";
//                    } else if (rowIndex == TEL_KAISYA_NIGHT_INDEX) {
//                        telTitle = "電話番号（会社夜間）";
//                    } else  if (rowIndex == TEL_MOBILE_INDEX) {
//                        telTitle = "電話番号（携帯）    ";
//                    } else {
//                        telTitle = "電話番号（自宅）    ";
//                    }
//                    // 電話番号のタイトルを設定します。
//                    tablerow.setValueAt(telTitle, colIndex);
//                    // セルの編集を不可にします。
//                    cellStyle.setEditable(false);
//                    // 水平位置を真中に設定します。
//                    cellStyle.setHorizontalAlignment(BaseLabel.RIGHT);
//                } else {
//                    // チェックボックスだった場合の処理です。
//                    // パネルを作成します。
//                    TableCellPanel panel = new TableCellPanel();
//                    // 水平位置を真ん中に設定します。
//                    panel.setHorizontalAlignment(BaseLabel.LEFT);
//                    // チェックボックスを取得します。
//                    final BaseCheckBox cb = (BaseCheckBox)((HashMap)(tableDataList.get((colIndex - 1)))).get(
//                                    telKey.get(Integer.toString(rowIndex)));
//                    // チェックボックスにアクションを追加します。
//                    cb.addActionListener(new ActionListener() {
//                        public void actionPerformed(ActionEvent e) {
//                            // チェックボックス押下時の処理です。
//                            checkBox(e);
//                        }
//                    });
//                    // 電話番号が設定されていない場合、非活性にします。
//                    if (cb.getText() == null || cb.getText().equals("")) {
//                        cb.setEnabled(false);
//                    } else {
//                        // 継続ボタンが押下可能の場合は、非活性にします。
//                        if (continueBtn.isEnabled()) {
//                            cb.setEnabled(false);
//                        } else {
//                            cb.setEnabled(true);
//                        }
//                    }
//                    // 駆付連絡の場合
//                    if (contactKind1RBtn.isSelected()) {
//                        enabledCheckBox(false);
//                    }
//                    // CWK2-0079 MA 修正開始
//                    // リトライチェックボックスは常時非活性
//                    if (rowIndex == 0) {
//                        cb.setEnabled(false);
//                    }
//
//                    // チェックボックスをパネルに設置します。
//                    panel.add(cb);
//                    // パネルをアイテムに設置します。
//                    tablerow.setValueAt(panel, colIndex);
//                }
//                // 垂直位置を中央に設定します。
//                cellStyle.setVerticalAlignment(BaseLabel.CENTER);
//                // CWK2-0079 MA 削除開始
//                // 背景色を設定します。
////                if (colIndex != FIX_COL_INDEX
////                        && colIndex == connectTelColIndex
////                        && rowIndex == connectTelRowIndex) {
////                    // 接続された場合は、背景色を変更します。
////                    cellStyle.setBackground(ScreenColorConstants.BACK_CALL_CELL);
////                }
//                // CWK2-0079 MA 削除終了
//                // スタイルをセットします。
//                tablerow.setCellStyleAt(cellStyle, colIndex);
//            }
//            columnData.addTableRow(tablerow);
//        }
//        // CWK2-0021FC 修正開始
////        table.addTableRowGroup(columnData);
//        // 現在のスレッドがAWTイベントディスパッチスレッドの場合
//        if (SwingUtilities.isEventDispatchThread()) {
//
//            table.addTableRowGroup(columnData);
//        } else {
//
//            try {
//
//                // AWTイベントディスパッチスレッドで非同期的に実行
//                SwingUtilities.invokeAndWait(new Runnable() {
//                    public void run() {
//
//                        table.addTableRowGroup(columnData);
//                    }
//                });
//            } catch (InterruptedException e) {
//
//                // 対応する必要はありません
//            } catch (InvocationTargetException e) {
//
//                // 対応する必要はありません
//            }
//        }
//        // CWK2-0021FC 修正終了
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
//            // CWK2-0021FC 修正開始
////            closeBtn.setLocation(612, 555);
//            closeBtn.setLocation(612, 605);
//            // CWK2-0021FC 修正終了
//            // アクションリスナーに規定アダプターを追加します。
//            closeBtn.addActionListener(new CloseButtonActionAdapter(this));
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return closeBtn;
      return null;
    }

    /**
     * <p>[概 要] 発信ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 発信ボタン
     */
    private BaseButton getCallBtn() {
      // IV-V1-2-1 削除開始
//        if (callBtn == null) {
//            callBtn = new BaseButton("発 信");
//            // CWK2-0021FC 修正開始
////            callBtn.setLocation(12, 555);
//            callBtn.setLocation(12, 605);
//            // CWK2-0021FC 修正終了
//            callBtn.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 接続番号を初期化します。
//                    connectTelColIndex = 0;
//                    connectTelRowIndex = 0;
//                    // 発信処理回数を初期化します。
//                    callCount = 1;
//                    // 発信処理を行います。
//                    callTel();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return callBtn;
      return null;
    }

    /**
     * <p>[概 要] 継続ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 継続ボタン
     */
    private BaseButton getContinueBtn() {
      // IV-V1-2-1 削除開始
//        if (continueBtn == null) {
//            continueBtn = new BaseButton("継 続");
//            // CWK2-0021FC 修正開始
////            continueBtn.setLocation(128, 555);
//            continueBtn.setLocation(128, 605);
//            // CWK2-0021FC 修正終了
//            continueBtn.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 発信処理回数を初期化します。
//                    callCount = 1;
//                    // 発信処理を行います。
//                    callTel();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return continueBtn;
      return null;
    }

    /**
     * <p>[概 要] 発信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void callTel() {
      // IV-V1-2-1 削除開始
//        // 状況表示をクリアします。
//        jyoukyouLabel.setText("");
//
//        // 電話番号が接続されている場合、発信処理を開始します。
//        if (getCheckCount(false)) {
//            // 発信電話番号を取得します。
//            String retTelNumber = getTelNumber();
//            // 最初の発信番号を設定します。
//            startTelNumber = retTelNumber;
//            // CWK2-0020FC 削除開始
////            startTelRowIndex = connectTelRowIndex;
//            // CWK2-0020FC 削除終了
//            // CWK2--0079 MA 削除行
////            startTelColIndex = connectTelColIndex;
//            // 最後の電話番号を取得します。
//            getLastTelNumber();
//            // 番号が取得できた場合、発信処理を行います。
//            if (!retTelNumber.equals("")) {
//                connectTelNumber = retTelNumber;
//                // サーバ側の発信処理を呼び出します。
//                callTelServer();
//            }
//        } else {
//            // エラーメッセージを設定します。
//            entryErrMsg = MessageHandlerUtil.getMessage(
//                    INPUT_CHECKBOX_WARNING_DIALOG, new String[]{"連絡先番号"});
//            // エラーダイアログを表示します。
//            errorDialog(INPUT_CHECKBOX_WARNING_DIALOG, entryErrMsg);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 発信電話番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発呼電話番号
     */
    private String getTelNumber() {
      //  IV-V1-2-1 削除開始
//        // 返却用電話番号格納用です。
//        String telNumber = "";
//
//        // 検索チェックボックス格納用です。
//        BaseCheckBox checkbox = null;
//
//        // 検索開始の列インデックスです。
//        int startColIndex = 0;
//        if (connectTelColIndex != 0) {
//            // 継続の場合、現在接続されている電話番号の列番号を設定します。
//            startColIndex = connectTelColIndex;
//        } else {
//            // 初回の場合、現在接続されている電話番号を設定します。
//            startColIndex = 1;
//        }
//
//        // 検索開始の行インデックスです。
//        int startRowIndex = 1;
//        if (connectTelRowIndex != 0) {
//            // 継続の場合、現在接続されている電話番号の次の行番号を検索します。
//            startRowIndex = connectTelRowIndex + 1;
//        } else {
//            // 初回の場合、初期値を設定します。
//            startRowIndex = 1;
//        }
//
//        // 電話番号が選択されているかどうかチェックします。
//        for (int i = startColIndex; i <= tableDataList.size(); i++) {
//            for (int j = startRowIndex; j < MAX_DATA_ROWS; j++) {
//                checkbox = (BaseCheckBox)(
//                                (HashMap)(tableDataList.get((i - 1)))).get(
//                                telKey.get(Integer.toString(j)));
//                // チェックボックスが選択されていた場合の処理です。
//                if (checkbox.isSelected()) {
//                    // 電話番号を取得します。
//                    telNumber = checkbox.getText();
//                    // 接続した電話番号の列番号を設定します。
//                    connectTelColIndex = i;
//                    // 接続した電話番号の行番号を設定します。
//                    connectTelRowIndex = j;
//                    break;
//                }
//            }
//            // 電話番号が発見された場合、ループを抜けます。
//            if (!telNumber.equals("")) {
//                break;
//            } else {
//                // 発見されなかった場合、検索開始の行インデックスを初期化します。
//                startRowIndex = 1;
//            }
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("発信電話番号：" + telNumber);
//        }
//        // 電話番号を返します。
      //  IV-V1-2-1 削除終了
      
      //  IV-V1-2-1 変更行
      // return telNumber;
      return null;
    }

    /**
     * <p>[概 要] 最後の電話番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void getLastTelNumber() {
      //  IV-V1-2-1 削除開始
//        // 返却用電話番号格納用です。
//        String telNumber = "";
//
//        // 検索チェックボックス格納用です。
//        BaseCheckBox checkbox = null;
//
//        // 電話番号が選択されているかどうかチェックします。
//        for (int i = 1; i <= tableDataList.size(); i++) {
//            for (int j = 0; j < MAX_DATA_ROWS; j++) {
//                checkbox = (BaseCheckBox)(
//                                (HashMap)(tableDataList.get((i - 1)))).get(
//                                telKey.get(Integer.toString(j)));
//                // チェックボックスが選択されていた場合の処理です。
//                if (checkbox.isSelected()) {
//                    // 電話番号を取得します。
//                    telNumber = checkbox.getText();
//                }
//            }
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("最後の電話番号：" + telNumber);
//        }
//
//        // CWK2-0079 MA 削除開始
////        // 最後の電話番号を設定します。
////        lastTelNumber = telNumber;
//        // CWK2-0079 MA 削除終了
      //  IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] サーバ側の発信処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void callTelServer() {
      //  IV-V1-2-1 削除開始
//        // リクエストBOを取得します。
//        TelCallReqBO req = new TelCallReqBO();
//
//        // 共通部分を設定します。
//        // 東西ＯＰＣ区分を設定します。
//        req.setOpcSbtCd(opcSbtCd);
//        // 送信元機能名をセットします。
//        req.setSenderFunctionName(FUNCTION_NAME);
//        // メッセージIDを設定します。
//        req.setMessageId(MESSAGE_ID);
//        // デシジョンポイントを設定します。
//        req.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//
//        // 連絡先電話番号を設定します。
//        ArrayList tel = new ArrayList();
//        tel.add(connectTelNumber);
//        req.setRenrakuTel(tel);
//
//        // 連絡元電話番号(内線番号)を設定します。
//        // 内線番号を取得します。
//        String extensionNum = getExtensionNum();
//        if (extensionNum == null || extensionNum.equals("")) {
//            // 電話発信処理を行いません。
//            return;
//        } else {
//            req.setJikkouTel(extensionNum);
//        }
//
//        // サーバ処理実行します。
//        // 電話用のイベントスレッドを起動します。
//        TelCallEventThread thrd = new TelCallEventThread(this, req);
//        thrd.start();
//
//        if (MHH.isDebug()) {
//            MHH.debug("発信番号=" + connectTelNumber + "内戦番号=" + extensionNum);
//        }
//
//        // キャンセルダイアログを表示します。
//        if (cancelFrame == null) {
//            cancelFrame = new TelCancelCL();
//            cancelFrame.receiveParameter(this, req);
//            cancelFrame.setVisible(true);
//            // 発信フラグをtrueにします。
//            callFlg = true;
//            // キャンセルフラグをfalseにします。
//            cancelFlg = false;
//        }
      //  IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 内線番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 内線番号
     */
    private String getExtensionNum() {
      //  IV-V1-2-1 削除開始
//        // 返却値格納用です。
//        String extensionNum = null;
//        // XMLファイルを管理するクラスからの戻り値です。
//        String[][] strs = null;
//
//        try {
//            strs = ReadComboValueManager.getComboValues(this, XMLNAME, "内線番号");
//        } catch (ComwareConfigAccessException e) {
//            // CWK2-0006 FC2 修正開始
////          writeErrorLog(e, EXTENSION_EXCEPTION_MESSAGE);
//            errorDialog(EXTENSION_NUM_MESSAGE);
//            // CWK2-0006 FC2 修正終了
//            return null;
//        }
//
//        if (strs != null && strs[0][1] != null && !strs[0][1].equals("")) {
//            // 内線番号は現状1件しか返しません。
//            extensionNum = strs[0][1];
//        } else {
//            // 内線番号が取得できない場合、エラーメッセージを表示します。
//            errorDialog(EXTENSION_NUM_MESSAGE);
//        }
      //  IV-V1-2-1 削除終了

      //  IV-V1-2-1 変更行
      // return extensionNum;
      return null;
    }

    /**
     * <p>[概 要] 切断ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 切断ボタン
     */
    private BaseButton getDiscnctBtn() {
      // IV-V1-2-1 削除開始
//        if (discnctBtn == null) {
//            discnctBtn = new BaseButton("切 断");
//            // CWK2-0021FC 修正開始
////            discnctBtn.setLocation(244, 555);
//            discnctBtn.setLocation(244, 605);
//            // CWK2-0021FC 修正終了
//            discnctBtn.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    discnctBtnActnPerformed(e);
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return discnctBtn;
      return null;
    }

    /**
     * <p>[概 要] 切断ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    protected void discnctBtnActnPerformed(ActionEvent e) {
      //  IV-V1-2-1 削除開始
//        // 発信されていない場合は、切断処理を行いません。
//        if (!callFlg) {
//            return;
//        }
//        // 状況表示をクリアします。
//        jyoukyouLabel.setText("");
//
//        // リクエストBOを取得します。
//        TelDiscnctReqBO req = new TelDiscnctReqBO();
//        // 東西ＯＰＣ区分を設定します。
//        req.setOpcSbtCd(opcSbtCd);
//        // 送信元機能名をセットします。
//        req.setSenderFunctionName(FUNCTION_NAME);
//        // メッセージIDを設定します。
//        req.setMessageId(MESSAGE_ID);
//        // デシジョンポイントを設定します。
//        req.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
//
//        // 内線番号を設定します。
//        // 内線番号を取得します。
//        String extensionNum = getExtensionNum();
//        if (extensionNum == null || extensionNum.equals("")) {
//            // 電話切断処理を行いません。
//            return;
//        } else {
//            req.setExtensionNum(extensionNum);
//        }
//
//        // サーバ処理実行します。
//        SComEventThread thrd = new SComEventThread(this, req);
//        thrd.start();
      //  IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 登録ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 登録ボタン
     */
    private BaseButton getEntryBtn() {
      //  IV-V1-2-1 削除開始
//        if (entryBtn == null) {
//            entryBtn = new BaseButton("登 録");
//            // CWK2-0021FC 修正開始
////            entryBtn.setLocation(360, 555);
//            entryBtn.setLocation(360, 605);
//            // CWK2-0021FC 修正終了
//            entryBtn.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 激甚フラグチェック
//                    if (isGekijin(opcSbtCd)) {
//                        return;
//                    }
//                    entryBtnActnPerformed(e);
//                }
//            });
//        }
      //  IV-V1-2-1 削除終了
      
      //  IV-V1-2-1 変更行
      // return entryBtn;
      return null;
    }

    /**
     * <p>[概 要] 登録ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    protected void entryBtnActnPerformed(ActionEvent e) {
      // IV-V1-2-1 削除開始
//        // 状況表示をクリアします。
//        jyoukyouLabel.setText("");
//
//        // 発信チェック、入力チェックが問題ない場合は処理を行います。
//        if (inputCheck()) {
//            // リクエストBOを取得します。
//            TelContactEntryReqBO req = getRequest();
//            // 送信元機能名をセットします。
//            req.setSenderFunctionName(FUNCTION_NAME);
//            // メッセージIDを設定します。
//            req.setMessageId(MESSAGE_ID);
//            // デシジョンポイントを設定します。
//            req.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_3);
//
//            // サーバ処理実行します。
//            SComEventThread thrd = new SComEventThread(this, req);
//            thrd.start();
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
//        entryErrMsg = "";
//
//        // 連絡先を取得します。
//        setContactS();
//
//        // 入力チェックをします。
//        if ("".equals(StringUtil.rtrim(contactMName.getText()))) {
//            entryErrMsg = entryErrMsg + MessageHandlerUtil.getMessage(
//                    INDISP_WARNING_DIALOG, new String[]{"連絡者名"}) + ClientUtil.LINE_SEPARATOR;
//        }
//        if ("".equals(StringUtil.rtrim(textAreaContent.getText()))) {
//            entryErrMsg = entryErrMsg + MessageHandlerUtil.getMessage(
//                    INDISP_WARNING_DIALOG, new String[]{"連絡内容"}) + ClientUtil.LINE_SEPARATOR;
//        }
//
//        // エラーがあった場合、エラーダイアログを出力します。
//        if (entryErrMsg != null && !"".equals(StringUtil.rtrim(entryErrMsg))) {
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
     * <p>[概 要] 連絡先を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setContactS() {
      // IV-V1-2-1 削除開始
//        int telColIndex = 0;
//        // CWK2-0079 MA 修正開始
////        if (connectTelColIndex == 0) {
////            // 発信NGの場合は最初の電話番号に設定します。
////            telColIndex = startTelColIndex;
////        } else {
////            // ＯＫの場合は、接続された電話番号に設定します。
////            telColIndex = connectTelColIndex;
////        }
//        telColIndex = checkTelColIndex;
//        // CWK2-0079 MA 修正終了
//        // 連絡先会社名称を設定します。
//        // CWK2-0021FC 修正開始
////        contactSCompany = ((BaseTextField)((HashMap)(
////                tableDataList.get((telColIndex - 1)))).get(KAISYA_NM_KEY)).getText();
//        contactSCompany = ((BaseTextArea)((HashMap)(
//                tableDataList.get((telColIndex - 1)))).get(KAISYA_NM_KEY)).getText();
//        // CWK2-0021FC 修正終了
//        // 連絡先部署名称を設定します。
//        // CWK2-0021FC 修正開始
////        contactSPost = ((BaseTextField)((HashMap)(
////                tableDataList.get((telColIndex - 1)))).get(BUSYO_NM_KEY)).getText();
//        contactSPost = ((BaseTextArea)((HashMap)(
//                tableDataList.get((telColIndex - 1)))).get(BUSYO_NM_KEY)).getText();
//        // CWK2-0021FC 修正終了
//        // 連絡先担当者名称を設定します。
//        // CWK2-0021FC 修正開始
////        contactSName = ((BaseTextField)((HashMap)(
////                tableDataList.get((telColIndex - 1)))).get(TANTO_NM_KEY)).getText();
//        contactSName = ((BaseTextArea)((HashMap)(
//                tableDataList.get((telColIndex - 1)))).get(TANTO_NM_KEY)).getText();
//        // CWK2-0021FC 修正終了
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 連絡先担当者名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ttnm ユーザ名称
     */
    private void setContactSNameText(String ttnm) {
      // IV-V1-2-1 削除開始
//        int telColIndex = 0;
//        // CWK2-0079 MA 修正開始
////        if (connectTelColIndex == 0) {
////            // 発信NGの場合は最初の電話番号に設定します。
////            telColIndex = startTelColIndex;
////        } else {
////            // ＯＫの場合は、接続された電話番号に設定します。
////            telColIndex = connectTelColIndex;
////        }
//        // 電話番号チェックボックスがチェックされている列を設定
//        // (但し、電話番号がチェックされないと、コード変換ボタンは活性化しないので条件文は本来は不要
//        if (checkTelColIndex > 0) {
//            telColIndex = checkTelColIndex;
//        }
//        // CWK2-0079 MA 修正終了
//        // 連絡先担当者名称を設定します。
//        // CWK2-0106 MA 修正行
////        ((BaseTextField)((HashMap)(
//        ((BaseTextArea)((HashMap)(
//                tableDataList.get((telColIndex - 1)))).get(TANTO_NM_KEY)).setText(ttnm);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] リクエストBOに値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リクエストメッセージ
     */
    private TelContactEntryReqBO getRequest() {
      // IV-V1-2-1 削除開始
//        // リクエストＢＯを作成します。
//        TelContactEntryReqBO req = new TelContactEntryReqBO();
//
//        // 共通部分を設定します。
//        // 東西ＯＰＣ区分を設定します。
//        req.setOpcSbtCd(opcSbtCd);
//        // 送信元機能名をセットします。
//
//        // 画面間パラメータより取得します。
//        // 画面IDを設定します。
//        req.setGamenId(paramCp.getGamenId());
//        // 警報IDを設定します。
//        req.setKeihoId(paramCp.getKeihoId());
//        // ビルIDを設定します。
//        req.setBillId(paramCp.getBillId());
//        // 対応基本IDを設定します。
//        req.setTaiouId(paramCp.getTaiouId());
//
//        int telColIndex = 0;
//        // CWK2-0079 MA 修正開始
////        if (connectTelColIndex == 0) {
////            // 発信NGの場合は最初の電話番号に設定します。
////            telColIndex = startTelColIndex;
////        } else {
////            // ＯＫの場合は、接続された電話番号に設定します。
////            telColIndex = connectTelColIndex;
////        }
//        telColIndex = checkTelColIndex;
//        // CWK2-0079 MA 修正終了
//
//        // 連絡先IDを設定します。
//        req.setRenrakuId((String)((HashMap)(
//                tableDataList.get((telColIndex - 1)))).get(RENRAKU_ID_KEY));
//
//        // 連絡先区分を設定します。
//        req.setRenrakuKbn(((Integer)((HashMap)(
//                tableDataList.get((telColIndex - 1)))).get(RENRAKU_KBN_KEY)).intValue());
//
//        // 画面内の情報を格納します。
//        // 連絡先会社名称を設定します。
//        req.setRenrakuCompNm(contactSCompany);
//        // 連絡先部署名称を設定します。
//        req.setRenrakuBumnNm(contactSPost);
//        // 連絡先担当者名称を設定します。
//        req.setRenrakuAiteNm(contactSName);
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
//        req.setJikkouNm(contactMName.getText());
//
//        // 連絡結果を設定します。
//        req.setRenrakuKekka(contactResultCBox.getSelectedIndex());
//        // 連絡内容を設定します。
//        req.setRenrakuText(textAreaContent.getText());
//
//        // 連絡・情報配信識別CDを設定します。
//        int renHaisnSbt = RenHaisnSbtConstants.ZEROHOU_CONTACT;
//        if (contactKind1RBtn.isSelected()) {
//            // 駆付け要請（ＴＥＬ発信時）
//            renHaisnSbt = RenHaisnSbtConstants.KAKETUKE_RE;
//        } else {
//            // 情報連絡（ＴＥＬ発信時）
//            renHaisnSbt = RenHaisnSbtConstants.INFO_CONTACT;
//        }
//        req.setRenHaisnSbt(renHaisnSbt);
//
//        // 電話番号を設定します。
//        String telNum = null;
//        if (connectTelNumber == null || connectTelNumber.equals("")) {
//            // 発信NGの場合は最初の電話番号に設定します。
//            telNum = startTelNumber;
//        } else {
//            // ＯＫの場合は、接続された電話番号に設定します。
//            telNum = connectTelNumber;
//        }
//        req.setTelNumber(telNum);
//
//        // NG要因を設定します。
//        req.setNgYouinCd(ngYouinCd);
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
//        // エリア
//        if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//            req.setSitenCd(paramCp.getSitenCd());
//        }
//        // 県域
//        if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//            req.setEigyoCd(paramCp.getEigyoCd());
//        }
//        // サービスセンタ
//        if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//            req.setScCd(paramCp.getScCd());
//        }
//        // 監視装置ID
//        if (paramCp.getSotiId() != null) {
//            req.setSotiId(paramCp.getSotiId());
//        }
//        // ビル名称
//        if (paramCp.getBillTaNm() != null) {
//            req.setBillTaNm(paramCp.getBillTaNm());
//        }
//        // 設置フロアＣＤ
//        if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
//            req.setFloorCd(paramCp.getFloorCd());
//        }
//        // 設置フロア名称
//        if (paramCp.getFloorTaNm() != null) {
//            req.setFloorTaNm(paramCp.getFloorTaNm());
//        }
//        // 警報内容
//        if (paramCp.getKeihouNm() != null) {
//            req.setKeihouNm(paramCp.getKeihouNm());
//        }
//        // 警報種別
//        if (paramCp.getKeihousbtNm() != null) {
//            req.setKeihousbtNm(paramCp.getKeihousbtNm());
//        }
//        // 資産管理事業所ＣＤ
//        if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//            req.setSisnjgshCd(paramCp.getSisnjgshCd());
//        }
//        // 資産管理会社ＣＤ（ビル）
//        if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//            req.setSisnkaiCd(paramCp.getSisnkaiCd());
//        }
//        // 資産管理会社ＣＤ（混在）
//        if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
//            req.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
//        }
//        // 資産管理会社名称（混在）
//        if (paramCp.getSisnkaiTaNm() != null) {
//            req.setSisnkaiTaNm(paramCp.getSisnkaiTaNm());
//        }
//        // 対応分類名称
//        if (paramCp.getTaioubunruiNm() != null) {
//            req.setTaioubunruiNm(paramCp.getTaioubunruiNm());
//        }
//        // 対応装置名称
//        if (paramCp.getTaiouSotNm() != null) {
//            req.setTaiouSotNm(paramCp.getTaiouSotNm());
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return req;
      return null;
    }

    /**
     * <p>[概 要] コード変換ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton コード変換ボタン
     */
    private BaseButton getCodeChangeBtn() {
      // IV-V1-2-1 削除開始
//        if (codeChangeBtn == null) {
//            codeChangeBtn = new BaseButton("コード変換");
//            // CWK2-0021FC 修正開始
////            codeChangeBtn.setLocation(294, 434);
//            codeChangeBtn.setLocation(294, 484);
//            // CWK2-0021FC 修正終了
//            codeChangeBtn.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    getUserData();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return codeChangeBtn;
      return null;
    }

    /**
     * <p>[概 要] ユーザ検索を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void getUserData() {
      // IV-V1-2-1 削除開始
//        // 端末共通情報を取得します。
//        String uid = "";
//        // ユーザコードを設定します。
//        uid = contactAiteNameCode.getText();
//
//        if (uid == null || uid.trim().length() == 0) {
//            return;
//        }
//
//        // 認証APIを取得します。
//        SSOFacade ssof = SSOFacade.getInstance(clientInfo.getAccessTicket());
//
//        // CWK2-0106 MA 修正開始
////        Map userInf = ssof.getAttribute(uid, clientInfo.getAccessTicket());
////
////        if (userInf != null) {
////            // ユーザ情報を取得を設定します。
////            String ttnm = (String) userInf.get(ClientUtil.ATTR_USER_NAME);
////            // ユーザ区分を取得を設定します。
////            String ttkc = (String) userInf.get(ClientUtil.ATTR_USERKBN_CD);
////
////            if (MHH.isDebug()) {
////                MHH.debug("ユーザ名称 = " + ttnm + ",ユーザ区分 = " + ttkc);
////            }
////
////            // Ｆ社ユーザの場合は、変換結果を表示します。
////            if (ttkc != null
////                    && (Integer.parseInt(ttkc) == UserDivCdConstants.F_CO_USER
////                    || Integer.parseInt(ttkc) == UserDivCdConstants.FE_CO_USER)
////                    ) {
////                // 連絡相手名に設定します。
////                setContactSNameText(ttnm);
////            }
////        }
//        if (ssof != null) {
//            Map userInf = ssof.getAttribute(uid, clientInfo.getAccessTicket());
//
//            if (userInf != null) {
//                // ユーザ情報を取得を設定します。
//                String ttnm = (String) userInf.get(ClientUtil.ATTR_USER_NAME);
//                // ユーザ区分を取得を設定します。
//                String ttkc = (String) userInf.get(ClientUtil.ATTR_USERKBN_CD);
//
//                if (MHH.isDebug()) {
//                    MHH.debug("ユーザ名称 = " + ttnm + ",ユーザ区分 = " + ttkc);
//                }
//
//                // Ｆ社ユーザの場合は、変換結果を表示します。
//                if (ttkc != null
//                        && (Integer.parseInt(ttkc) == UserDivCdConstants.F_CO_USER
//                        || Integer.parseInt(ttkc) == UserDivCdConstants.FE_CO_USER)
//                        ) {
//                    // 連絡相手名に設定します。
//                    setContactSNameText(ttnm);
//                } else {
//                    // 認証API 情報取得エラー時
//                    showApiErrorDialog();
//                }
//            } else {
//                // 認証API 情報取得エラー時
//                showApiErrorDialog();
//            }
//        } else {
//            // 認証API 情報取得エラー時
//            showApiErrorDialog();
//        }
//        // CWK2-0106 MA 修正終了
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] タイマーの初期化処理を行ないます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strTime リトライタイマ値
     */
    protected void initTimer(String strTime) {
      // IV-V1-2-1 削除開始
//        if (strTime != null && strTime.length() > 0) {
//            retryTime = Long.parseLong(strTime) * 1000;
//        }
//        if (retryTimer == null) {
//            retryTimer = new Timer(true);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]一定時間経過するとリトライを実行するタスクを呼びます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void start() {
      // IV-V1-2-1 削除開始
//        if (retryTask != null) {
//            stop();
//            retryTask = new RefreshTask();
//        } else {
//            retryTask = new RefreshTask();
//        }
//        if (MHH.isDebug()) {
//            MHH.debug(this.getTitle() + "：タイマー開始(リトライ処理) = " + retryTime);
//        }
//        retryTimer.schedule(retryTask, retryTime);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]一定時間経過するとリトライを実行するタスクを終了させます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void stop() {
      // IV-V1-2-1 削除開始
//        if (retryTask != null) {
//            retryTask.cancel();
//            retryTask = null;
//        }
//        if (MHH.isDebug()) {
//            MHH.debug(this.getTitle() + "：タイマー終了(リトライ処理)");
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 定間隔リフレッシュ機能を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    class RefreshTask extends TimerTask {

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public RefreshTask() {
        }

        /**
         * <p>[概 要] リトライを行います。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public void run() {
            // サーバ発信処理を呼び出します。
            // IV-V1-2-1 削除行
            // callTelServer();
        }
    }

    // CWK2-0106 MA 追加開始
    /**
     * <p>[概 要] 認証API 情報取得エラー時に表示するダイアログです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0106 MA 対応により追加。</p>
     */
    private void showApiErrorDialog() {
      // IV-V1-2-1 削除開始
//        BaseDialog apiDialog = null;
//        apiDialog = BaseDialog.createDialog(
//                this,
//                this.getTitle(),
//                ClientUtil.getSystemDate(),
//                DialogConstants.BUTTON_KIND_OK,
//                DialogConstants.MESSAGE_KIND_WARNING,
//                API_GETINFOMATION_ERROR);
//        apiDialog.showDialog();
      // IV-V1-2-1 削除終了
    }
    // CWK2-0106 MA 追加終了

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
//            // CWK2-0021FC 修正開始
////            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
////            dialog = BaseDialog.createDialog(this,
////                    this.getTitle(),
////                    sdf.format(new Date()),
////                    DialogConstants.BUTTON_KIND_OK,
////                    DialogConstants.MESSAGE_KIND_ERROR,
////                    "CZ00116");
//            dialog = BaseDialog.createDialog(this,
//                                             this.getTitle(),
//                                             null,
//                                             DialogConstants.BUTTON_KIND_OK,
//                                             DialogConstants.MESSAGE_KIND_ERROR,
//                                             "CZ00116");
//            // CWK2-0021FC 修正終了
//
//            // ダイアログを表示します。
//            dialog.showDialog();
//            return true;
//        }
      // IV-V1-2-1 削除終了
        return false;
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
//        // CWK2-0021FC 修正開始
////        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
////        dialog = BaseDialog.createDialog(this, this.getTitle(),
////                sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
////                DialogConstants.MESSAGE_KIND_WARNING, messageId);
//        dialog = BaseDialog.createDialog(this,
//                                         this.getTitle(),
//                                         null,
//                                         DialogConstants.BUTTON_KIND_OK,
//                                         DialogConstants.MESSAGE_KIND_WARNING,
//                                         messageId);
//        // CWK2-0021FC 修正終了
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
//        // CWK2-0021FC 修正開始
////        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
////        dialog = BaseDialog.createDialog(this, this.getTitle(),
////                sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
////                DialogConstants.MESSAGE_KIND_WARNING, messageId, massage);
//        dialog = BaseDialog.createDialog(this,
//                                         this.getTitle(),
//                                         null,
//                                         DialogConstants.BUTTON_KIND_OK,
//                                         DialogConstants.MESSAGE_KIND_WARNING,
//                                         messageId,
//                                         massage);
//        // CWK2-0021FC 修正終了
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

}

/*
 * $Log: TelContactNTTCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
