package jp.co.ntt_f.ops.client.support.support.supportcontact.epccontactlist;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// CWK2-0018 MA 追加行
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 修正行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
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
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
// IV-V1-2-1 修正行
// import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// CWK2-0051 PT2 追加行
import jp.co.ntt_f.ops.client.common.transitioncontrol.AlreadyCreatedException;
// CWK2-0049 PT2 追加行
import jp.co.ntt_f.ops.client.common.transitioncontrol.FrameFactory;
// CWK2-0051 PT2 追加行
import jp.co.ntt_f.ops.client.common.transitioncontrol.TransitionException;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IAllAreaMessageReceiver;
// CWK2-0018 MA 追加行
import jp.co.ntt_f.ops.client.support.common.IMsgDialogCallBack;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.SComAllAreaEventThread;
import jp.co.ntt_f.ops.client.support.common.SComFomatter;
import jp.co.ntt_f.ops.client.support.common.SComMonitoringAreaParamSetter;
import jp.co.ntt_f.ops.client.support.common.SComTableRowGroupActionListener;
import jp.co.ntt_f.ops.client.support.common.SortUtil;
import jp.co.ntt_f.ops.client.support.common.StringSplitter;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCL;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.faxcontact.FaxContactCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.faxcontact.FaxContactCP;
// CWK2-0145 SI4 追加開始
import jp.co.ntt_f.ops.client.support.support.supportcontact.faxcontact.FaxTransmissionInfo;
// CWK2-0145 SI4 追加終了
import jp.co.ntt_f.ops.client.support.support.supportcontact.mailcontact.MailContactCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.mailcontact.MailContactCP;
// CWK2-0145 SI4 追加開始
import jp.co.ntt_f.ops.client.support.support.supportcontact.mailcontact.MailTransmissionInfo;
// CWK2-0145 SI4 追加終了
import jp.co.ntt_f.ops.client.support.support.supportcontact.telcontactepc.TelContactEPCCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.telcontactepc.TelContactEPCCP;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.SupportRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.common.SComContactHeaderGetResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.epccontactlist.EPCContactListReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.epccontactlist.EPCContactListResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

// IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCCellBorder;
// import com.klg.jclass.table.JCCellRange;
// import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了

/**
 * <p>[概 要] 電力会社連絡先一覧画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/03/31 CWK2-0343 PT  対応。
 *            2006/04/25 CWK2-0176 SI4 対応。
 *            2006/05/09 CWK2-0206 SI4 対応。
 *            2006/05/09 CWK2-0211 SI4 対応。
 *            2006/05/09 CWK2-0221 SI4 対応。
 *            2006/05/18 CWK2-0069 FC  対応。
 *            2006/05/23 CWK2-0145 SI4 対応。
 *            2006/05/30 CWK2-0070 FC  対応。
 *            2006/05/30 CWK2-0182 SI4 対応。
 *            2006/06/27 CWK2-0049 PT2 対応。
 *            2006/07/04 CWK2-0051 PT2 対応。
 *            2006/07/20 CWK2-0018 MA  対応。
 *            2006/08/31 CWK2-0077 MA  対応。
 *            2007/02/05 v2_2-18,25 変更。
 *            2026/03/12 IV-V1-2-1 削除</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/03/31 内海 淳   CWK2-0343 PT  対応
 * @author 2006/04/25 辻本 雅章 CWK2-0176 SI4 対応
 * @author 2006/05/09 武正 貴嗣 CWK2-0206 SI4 対応
 * @author 2006/05/09 武正 貴嗣 CWK2-0211 SI4 対応
 * @author 2006/05/09 武正 貴嗣 CWK2-0221 SI4 対応
 * @author 2006/05/18 武正 貴嗣 CWK2-0069 FC  対応
 * @author 2006/05/23 森 美也子 CWK2-0145 SI4 対応
 * @author 2006/05/30 辻本 雅章 CWK2-0070 FC  対応
 * @author 2006/05/30 相原 淳二 CWK2-0182 SI4 対応
 * @author 2006/06/27 和泉 龍   CWK2-0049 PT2 対応
 * @author 2006/07/04 西村 正英 CWK2-0051 PT2 対応
 * @author 2006/07/20 山口 優   CWK2-0018 MA  対応
 * @author 2006/08/31 武正 貴嗣 CWK2-0077 MA  対応
 * @author 2007/02/05 田中 正晃 v2_2-18,25 変更
 * @author 2026/03/12 久保田 萌美 IV-V1-2-1 削除
 */
public class EPCContactListCL extends AbstractSupportFrame implements
// CWK2-0018 MA 修正開始
//        IAllAreaMessageReceiver, IParameterReceiver {
    IAllAreaMessageReceiver, IParameterReceiver, IMsgDialogCallBack {
// CWK2-0018 MA 修正終了
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EPCContactListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDに画面IDを設定します。
     */
    private static final String FUNCTION_ID = "F020400";

    // CWK2-0145 SI4 削除開始
//    /**
//     * 閉じるの確認のダイアログのメッセージＩＤです。
//     */
//    private static final String CLOSE_QUESTION_DIALOG = "CF24002";

//    /**
//     * 検索結果がゼロ件だった場合のメッセージIDです。
//     */
//    private static final String SEARCH_RESULT_ZERO = "CZ00013";
    // CWK2-0145 SI4 削除終了

    // CWK2-0206 SI4 CWK2-0211 SI4 修正開始
    /**
     * 対応情報が他端末に削除されたときのメッセージID です。
     */
    private static final String DEL_TAIOU = "CZ00121";
    // CWK2-0206 SI4 CWK2-0211 SI4 修正終了

    // CWK2-0018 MA 追加開始
    /**
     * システム異常の場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * システムエラー用のダイアログです。
     */
    private BaseDialog systemErrorDialog = null;

    /**
     * エラーフラグです。
     */
    private boolean errorFlg = false;
    // CWK2-0018 MA 追加終了

    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "電力会社連絡先一覧";

    /**
     * メッセージIDです。
     */
    private static final String MESSAGE_ID = "BF2103";

    /**
     * テーブルカラムヘッダ名称です。
     */
    public static final String[][] TABLE_COLUMN_HEDAER = {
            {"選" + ClientUtil.LINE_SEPARATOR + "択",
             "連　　絡　　先", "記事", "", "県域", "停電発生"
             + ClientUtil.LINE_SEPARATOR + "日時", "停電復旧"
             + ClientUtil.LINE_SEPARATOR + "日時", "受電引込１", "", "", "受電引込２",
                    "", "", "情報連絡状況", "", "", "", "", "", "情報配信状況", "", ""},
            {"", "", "", "", "サービスセンタ", "", "", "契約種別／電力／", "変電所／幹線",
                    "お客様番号", "契約種別／電力／", "変電所／幹線", "お客様番号", "連絡日時", "連絡結果",
                    "連絡相手名", "停電原因", "連絡内容", "", "配信日時", "配信手段", "配信結果"},

            {"", "", "", "", "ビル", "", "", "引込電圧", "／引込柱番号", "", "引込電圧",
                    "／引込柱番号", "", "", "", "", "", "", "", "", "", ""}};

    /**
     * テーブルカラムヘッダの数です。
     */
    private static final int TABLE_COLUMN_SIZE = 22;

    // CWK2-0049 PT2 削除開始
//    /**
//     * 表示可能最大行数です。
//     */
//    private static final int MAX_TABLE_ROW = 100;
    // CWK2-0049 PT2 削除終了

    /**
     * データ追加時の改行数です。
     */
    private static final int INCREMENT_GAP = 3;

    /**
     * カラムの幅です。
     */
    // CWK2-0070 FC 修正開始
//    private static final int[] COLUMN_WIDTH = {30, 380, 250, 0, 150, 90, 90, 130, 130, 90, 130,
//        130, 90, 90, 105, 250, 120, 250, 26, 90, 90, 105};
    private static final int[] COLUMN_WIDTH = {30, 370, 250, 0, 168, 90, 90,
            130, 130, 90, 130, 130, 90, 72, 108, 192, 132, 246, 24, 72, 60, 60};
    // CWK2-0070 FC 修正終了

    /**
     * １行の高さです。
     */
    private static final int ROW_HEIGHT = 21;

    /**
     * ヘッダ部の１行の高さです。
     */
    private static final int HEADER_ROW_HEIGHT = 21;

    // CWK2-0145 SI4 削除開始
//    /**
//     * ビル情報を取得するキーです。
//     */
//    private static final String BILL_LIST_KEY = "BILL_INFO_LIST";
    // CWK2-0145 SI4 削除終了

    /**
     * 東西ＯＰＣ識別ＣＤを取得するキーです。
     */
    public static final String OPSSBT_CD = "OPSSBT_CD";

    // CWK2-0049 PT2 削除開始
//    /**
//     * 親画面です。
//     */
//    private AbstractFrame parentFrame = null;
    // CWK2-0049 PT2 削除終了

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 対応番号ラベルです。
     */
    private BaseLabel labelTaiouNo = null;

    /**
     * 対応番号テキストフィールドです。
     */
    private BaseTextField textTaiouNo = null;

    /**
     * エリアラベルです。
     */
    private BaseLabel labelArea = null;

    /**
     * エリアテキストフィールドです。
     */
    private BaseTextField textArea = null;

    /**
     * 県域ラベルです。
     */
    private BaseLabel labelPrereg = null;

    /**
     * 県域テキストフィールドです。
     */
    private BaseTextField textPrereg = null;

    /**
     * サービスセンタラベルです。
     */
    private BaseLabel labelServCnt = null;

    /**
     * サービスセンタテキストフィールドです。
     */
    private BaseTextField textServCnt = null;

    /**
     * ビルラベルです。
     */
    private BaseLabel labelBil = null;

    /**
     * ビルテキストフィールドです。
     */
    private BaseTextField textBil = null;

    /**
     * 資産管理会社ラベルです。
     */
    private BaseLabel labelMngComp = null;

    /**
     * 資産管理会社テキストフィールドです。
     */
    private BaseTextField textMngComp = null;

    /**
     * 電話ボタンです。
     */
    private BaseButton telButton = null;

    /**
     * メールボタンです。
     */
    private BaseButton mailButton = null;

    /**
     * FAXボタンです。
     */
    private BaseButton faxButton = null;

    /**
     * 再表示ボタンです。
     */
    private BaseButton refleshButton = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * 確定ボタンです。
     */
    private BaseButton contactListButton = null;

    /**
     * テーブルです。
     */
    private BaseTable tableList;

    /**
     * バッファテーブルです。
     */
    private BaseTable bufferTableList;

    /**
     * ダイアログです。
     */
    private BaseDialog dialog;

    // CWK2-0049 PT2 削除開始
//    /**
//     * ダイアログ回答です。
//     */
//    private int dialogAnswer;
    // CWK2-0049 PT2 削除終了

    /**
     * 改行コードです。
     */
    private static final String NR = System.getProperty("line.separator");

    /**
     * 自動再表示タイマーです。
     */
    private Timer myTimer;

    /**
     * 自動再表示タイマータスクです。
     */
    private TimerTask refreshDisp = null;

    /**
     * スリープ時間です。
     */
    private long sleepTime = 0;

    /**
     * 電力会社連絡先一覧画面の受取情報です。
     */
    private EPCContactListInitCP paramCp;

    /**
     * チェックボックスのリストです。
     */
    private List checkBoxList = new ArrayList();

    /**
     * チェックボックスのリストに対応するキーです。
     */
    private List checkBoxKeyList = new ArrayList();

    /**
     * 他画面へ遷移するため、詳細情報リスト（退避）です。
     */
    private List selDataList = new ArrayList();

    /**
     * 他画面へ遷移するため、連絡先Keyリスト（退避）です。
     */
    private List selRenrakuKeyList = new ArrayList();

    /**
     * 選択されたチェックボックスのINDEXです。
     */
    private int selCheckBoxIndex = 0;

    /**
     * チェックボックス選択個数です。
     */
    private int checkCount = 0;

    /**
     * リクエスト情報配列です。
     */
    private EPCContactListReqBO[] reqs;

    /**
     * 結果情報配列です。
     */
    private EPCContactListResBO[] resBOs;

    /**
     * 画面表示データリストです。
     */
    private List dispDataList = new ArrayList();

    /**
     * 画面表示ヘッダ情報です。
     */
    private Map headerInfo = new HashMap();

    // CWK2-0049 PT2 削除開始
//    /**
//     * 端末ユーザ区分CD
//     */
//    private final int userKbn = ClientCommonInfo.getInstance().getUserKbnCd();
    // CWK2-0049 PT2 削除終了

    /**
     * 全国端末かどうかの判断フラグです。
     */
    private boolean isZenKoku = false;

    /**
     * 初期表示フラグです。
     */
    private boolean initFlg = true;

    /**
     * 実行区分（初期処理）です。
     */
    private static final int EXEC_KBN_INIT = 0;

    /**
     * 実行区分（タイマーによる更新）です。
     */
    private static final int EXEC_KBN_TIMER = 1;

    /**
     * 実行区分（再表示ボタン押下）です。
     */
    private static final int EXEC_KBN_USER = 2;

    /**
     * 実行区分です。
     */
    private int execKbn = EXEC_KBN_INIT;

    // CWK2-0206 SI4 CWK2-0211 SI4 修正開始
    /**
     * 対応基本情報(ヘッダ)削除フラグです。
     */
    private boolean headDelFlg = false;
    // CWK2-0206 SI4 CWK2-0211 SI4 修正終了

    /**
     * スクロールバーの垂直位置保存用です。
     */
    protected int sbVertValue = 0;

    /**
     * スクロールバーの水平位置保存用です。
     */
    protected int sbHorizValue = 0;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(EPCContactListCL.class);

    /**
     * チェックされたレコードを識別するためのキー項目です。
     */
    private List checkedRecordKeys = new ArrayList();

    /**
     * 画面の表示を抑止する為のロックフラグです。
     */
    private boolean dispLock = false;

    /**
     * セルの拡張／縮小状態をレコードのキーと関連付けて保持するマップです。
     */
    private Map hiddenCellFlgMap = new HashMap();

    /**
     * 端末情報の接続先OPC区分です。
     */
    private final int clientOpcKbn = Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn());

    /**
     * ディスパッチ用オブジェクト
     */
    private ActionDispatcher eventDispatcher = null;

    // CWK2-0069 FC 修正開始
    /**
     * 半角空白です。
     */
    private static final String LC_HALF_SPACE = " ";

    /**
     * 電力用単位(kW)です。
     */
    private static final String LC_ELEC_POW = "kW";

    /**
     * 引込電圧用単位(V)です。
     */
    private static final String LC_VOLT = "V";
    // CWK2-0069 FC 修正終了

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
      // IV-V1-2-1 削除開始
//        if ((answer == DialogConstants.YES_OPTION || answer == DialogConstants.OK_OPTION)
//                && initFlg) {
//            // 画面を閉じます。
//            closeActionPerformed();
//
//        } else if ((answer == DialogConstants.YES_OPTION || answer == DialogConstants.OK_OPTION)
//                    && headDelFlg) {
//            // 画面を閉じます。
//            closeActionPerformed();
//
//        // CWK2-0018 MA 追加開始
//        } else if ((answer == DialogConstants.YES_OPTION
//                || answer == DialogConstants.OK_OPTION)
//                && errorFlg) {
//            // 画面を閉じます。
//            closeActionPerformed();
//        // CWK2-0018 MA 追加終了
//        //CWK2-0077MA 修正開始
//        //} else if (answer == DialogConstants.NO_OPTION) {
//        } else {
//        //CWK2-0077MA 修正終了
//            // リフレッシュ機能を呼びます。
//            doRefreshDisplay();
//        }
//        refleshButton.setEnabled(true);
//        releaseDispLock();
//        initFlg = false;
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
      // IV-V1-2-1 削除開始
//        // スレッドを終了させます。
//        if (refreshDisp != null) {
//            refreshDisp.cancel();
//            refreshDisp = null;
//        }
//        // タイマーを終了させます。
//        if (myTimer != null) {
//            myTimer.cancel();
//            myTimer = null;
//        }
//        dispose();
//        // CWK2-0049 PT2 追加開始
//        // 画面を閉じたことを通知する。
//        FrameFactory.close(this);
//        // CWK2-0049 PT2 追加終了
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
     * @param newParentFrame 親画面
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame,
            Object newParameter) {
      // IV-V1-2-1 削除開始
//        // CWK2-0049 PT2 削除行
////        parentFrame = newParentFrame;
//        if (newParameter != null) {
//            // 画面間パラメータを格納
//            paramCp = (EPCContactListInitCP) newParameter;
//            initFlg = true;
//            execKbn = EXEC_KBN_INIT;
//
//            // 情報表示処理実行
//            getInitData();
//
//            // 連絡先ボタン活性化
//            contactListButton.setEnabled(true);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0049 PT2 対応により削除</p>
     * @param iconifiedFlag フラグ
     */
//    protected EPCContactListCL(boolean iconifiedFlag) {
//        super(iconifiedFlag);
//    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EPCContactListCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0049 PT2 対応により削除</p>
     * @param parameters 画面間パラメータ
     */
//    public EPCContactListCL(EPCContactListInitCP parameters) {
//        super(true);
//        initialize();
//        receiveParameter(parameters);
//    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
      // IV-V1-2-1 削除開始
//        // 機能IDを設定
//        this.setFunctionId(FUNCTION_ID);
//
//        // タイトル
//        this.setTitle(FUNCTION_NAME);
//
//
//        // 実行時及び本番環境ではコメントアウト(VisualEditor編集用)
//        //this.setBounds(0, 0, 950, 580);
//        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 950, 605));
//
//        this.setContentPane(getMainPanel());
//
//        // フォーカストラヴァーサルポリシーを生成
//        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
//        // フォーカスオーダーを設定
//        // 連絡先ボタン
//        order.addOrderComponent(getContactListButton());
//        // 再表示ボタン
//        order.addOrderComponent(getRefleshButton());
//        // 閉じるボタン
//        order.addOrderComponent(getCloseButton());
//        // 電話ボタン
//        order.addOrderComponent(getTelButton());
//        // メールボタン
//        order.addOrderComponent(getMailButton());
//        // FAXボタン
//        order.addOrderComponent(getFaxButton());
//        this.setFocusTraversalPolicy(order);
//
//        // ボタン非活性
//        // メールボタン非活性
//        mailButton.setEnabled(false);
//        // 電話ボタン非活性
//        telButton.setEnabled(false);
//        // FAXボタン非活性
//        faxButton.setEnabled(false);
//        // 連絡先ボタン非活性
//        contactListButton.setEnabled(false);
//        // 再表示ボタン活性
//        refleshButton.setEnabled(true);
      // IV-V1-2-1 削除終了

    }

    /**
     * <p>[概 要] 画面間パラメータからリクエストBOに初期情報をセットしサーバからデータ取得を行います。</p>
     * <p>[詳 細] 東／西端末である場合は、該当のOPCからデータの取得を行います。
     * 全国監視端末だった場合は、端末共通情報のOPCから先にデータをお取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DBアクセスを実行したかをあらわすフラグ
     */
    private boolean getInitData() {
      // IV-V1-2-1 削除開始
//        // 全国端末かどうかを判断します。
//        isZenKoku = ClientCommonInfo.getInstance().isAllAreasClient();
//
//        // 画面の再表示フラグを設定します
//        if (!getDispLock()) {
//            return false;
//        }
//
//        // タイマー抑制の場合、実行せず、タイマー再設定のみを行います。
//        if (execKbn == EXEC_KBN_TIMER && !isEnabled()) {
//            doRefreshDisplay();
//            return false;
//        }
//
//        /*
//         * 一覧データがある場合、チェックされているレコードのキー情報を保存
//         */
//        if (!checkBoxList.isEmpty()) {
//            checkedRecordKeys.clear();
//            // チェックされているレコードのキー項目を取得
//            for (int i = 0; i < checkBoxList.size(); i++) {
//                BaseCheckBox checkBox  = (BaseCheckBox)checkBoxList.get(i);
//                if (checkBox.isSelected()) {
//                    checkedRecordKeys.add(checkBoxKeyList.get(i));
//                }
//            }
//        }
//
//        // 可視化テーブルの取得
//        BaseTable viewTable;
//        if (tableList.isVisible()) {
//            viewTable = tableList;
//        } else {
//            viewTable = bufferTableList;
//        }
//
//        // スクロールバーの値を取得します。
//        sbVertValue = viewTable.getVertSB().getValue();
//        sbHorizValue = viewTable.getHorizSB().getValue();
//
//        // リクエストBOを作成
//        // 画面表示データの初期化します。
//        // CWK2-0077 MA 削除開始
////        dispDataList = null;
////        headerInfo = null;
//        // CWK2-0077 MA 削除終了
//        resBOs = null;
//
//
//        // 端末情報を取得
//        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//
//        /*
//         * 全国端末の場合、端末共通情報のOPCへ先にアクセスします。
//         */
//        if (isZenKoku) {
//            if (MHH.isDebug()) {
//                MHH.debug("電力会社連絡先一覧：全国端末");
//            }
//            // リクエストメッセージの作成
//            reqs = new EPCContactListReqBO[2];
//            EPCContactListReqBO req0 = new EPCContactListReqBO();
//            EPCContactListReqBO req1 = new EPCContactListReqBO();
//
//            // 端末共通情報に格納されているOPC識別CDで先に検索します。
//            req0.setOpcSbtCd(clientOpcKbn);
//            req1.setOpcSbtCd(getInvOpcSbtCd(clientOpcKbn));
//
//            // リクエストメッセージに保持するOPC識別CDです。
//            int reqOpcKbn = NullValueConstants.INT_NULL;
//            // 受取るパラメータからOPC区分を取得します。
//            if (paramCp.getOpcSbtCd() != NullValueConstants.INT_NULL) {
//                reqOpcKbn = paramCp.getOpcSbtCd();
//            } else {
//                // 端末の接続OPC区分でセットします。
//                reqOpcKbn = Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn());
//            }
//            // ヘッダ情報を検索するかどうかを設定します。
//            if (reqOpcKbn == clientOpcKbn) {
//                req0.setIsSelHeader(true);
//                req1.setIsSelHeader(false);
//
//                // 対応基本IDをBOにセット
//                long taiouId = paramCp.getTaiouId();
//                if (taiouId != NullValueConstants.LONG_NULL) {
//                    req0.setTaiouId(paramCp.getTaiouId());
//                    req1.setTaiouId(NullValueConstants.LONG_NULL);
//                }
//
//                // ビルID
//                req0.setBillId(paramCp.getBillId());
//                req1.setBillId(null);
//
//                // 装置ID
//                req0.setSotiId(paramCp.getSotiId());
//                req1.setSotiId(null);
//
//                // 警報IDをBOにセット
//                req0.setKeihoId(paramCp.getKeihoId());
//                req1.setKeihoId(NullValueConstants.LONG_NULL);
//
//                // ブロック支店CDをBOにセット
//                req0.setSitenCd(paramCp.getSitenCd());
//                req1.setSitenCd(NullValueConstants.INT_NULL);
//
//                // 県域支店CDをBOにセット
//                req0.setEigyoCd(paramCp.getEigyoCd());
//                req1.setEigyoCd(NullValueConstants.INT_NULL);
//
//                // サービスセンタCDをBOにセット
//                req0.setScCd(paramCp.getScCd());
//                req1.setScCd(NullValueConstants.INT_NULL);
//
//            } else {
//                req0.setIsSelHeader(false);
//                req1.setIsSelHeader(true);
//
//                // 対応基本IDをBOにセット
//                long taiouId = paramCp.getTaiouId();
//                if (taiouId != NullValueConstants.LONG_NULL) {
//                    req0.setTaiouId(NullValueConstants.LONG_NULL);
//                    req1.setTaiouId(paramCp.getTaiouId());
//                }
//
//                // ビルID
//                req0.setBillId(null);
//                req1.setBillId(paramCp.getBillId());
//
//                // 装置ID
//                req0.setSotiId(null);
//                req1.setSotiId(paramCp.getSotiId());
//
//                // 警報IDをBOにセット
//                req0.setKeihoId(NullValueConstants.LONG_NULL);
//                req1.setKeihoId(paramCp.getKeihoId());
//
//                // ブロック支店CDをBOにセット
//                req0.setSitenCd(NullValueConstants.INT_NULL);
//                req1.setSitenCd(paramCp.getSitenCd());
//
//                // 県域支店CDをBOにセット
//                req0.setEigyoCd(NullValueConstants.INT_NULL);
//                req1.setEigyoCd(paramCp.getEigyoCd());
//
//                // サービスセンタCDをBOにセット
//                req0.setScCd(NullValueConstants.INT_NULL);
//                req1.setScCd(paramCp.getScCd());
//            }
//
//            // 起動元画面IDをセット
//            req0.setGamenId(paramCp.getGamenId());
//            req1.setGamenId(paramCp.getGamenId());
//
//            // タイマー値は０の場合、タイマー値取得フラグを０でセットします。
//            if (sleepTime == 0) {
//                req0.setTimerFlg(0);
//                req1.setTimerFlg(0);
//            } else {
//                req0.setTimerFlg(1);
//                req1.setTimerFlg(1);
//            }
//
//            // 電文ＩＤをセット
//            req0.setMessageId(MESSAGE_ID);
//            req1.setMessageId(MESSAGE_ID);
//
//            // 激甚フラグの設定
//            req0.setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());
//            req1.setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());
//
//            if (MHH.isDebug()) {
//                MHH.debug("電力会社連絡先一覧：激甚フラグ");
//                MHH.debug("req0:" + req0.getGekijinFlg());
//                MHH.debug("req1:" + req1.getGekijinFlg());
//            }
//            // 端末区分を設定します。
//            req0.setTermId(ClientCommonInfo.getInstance().getTermId());
//            req1.setTermId(ClientCommonInfo.getInstance().getTermId());
//            // ユーザ区分を設定します。
//            req0.setUserKbnCd(ClientCommonInfo.getInstance().getUserKbnCd());
//            req1.setUserKbnCd(ClientCommonInfo.getInstance().getUserKbnCd());
//            // 送信元機能名をセット
//            req0.setSenderFunctionName(FUNCTION_NAME);
//            req1.setSenderFunctionName(FUNCTION_NAME);
//            // 送信機能IDをセット
//            req0.setSenderFunctionId(FUNCTION_ID);
//            req1.setSenderFunctionId(FUNCTION_ID);
//            // 端末区分を設定します。
//            req0.setTermId(clientInfo.getTermId());
//            req1.setTermId(clientInfo.getTermId());
//            // ユーザ区分を設定します。
//            req0.setUserKbnCd(clientInfo.getUserKbnCd());
//            req1.setUserKbnCd(clientInfo.getUserKbnCd());
//            // ブロック支店存在フラグ
//            if (clientInfo.getSitenCd() != null && clientInfo.getSitenCd().length > 0) {
//                req0.setSitenFlg(1);
//                req1.setSitenFlg(1);
//            } else {
//                req0.setSitenFlg(0);
//                req1.setSitenFlg(0);
//            }
//            // 実行区分をセット
//            req0.setExecKbn(execKbn);
//            req1.setExecKbn(execKbn);
//
//            // 激甚フラグをセット
//            req0.setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());
//            req1.setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());
//
//            // エラーダイアログ出力フラグにtrueを設定します。
//            req0.setShowDialog(true);
//            req0.setShowDialog(true);
//
//            reqs[0] = req0;
//            reqs[1] = req1;
//
//            // 表示情報取得処理を非同期で行うスレッド
//            SComAllAreaEventThread thrd;
//            if (execKbn == EXEC_KBN_TIMER) {
//                thrd = new SComAllAreaEventThread(this, reqs, true, false, false);
//            } else {
//                thrd = new SComAllAreaEventThread(this, reqs, true, false, true);
//            }
//            thrd.setPriority(4);
//            thrd.start();
//
//        } else {
//            if (MHH.isDebug()) {
//                MHH.debug("電力会社連絡先一覧：片OPCの場合です。");
//            }
//            /* ADD START */
//            // リクエストメッセージの作成
//            reqs = new EPCContactListReqBO[1];
//            EPCContactListReqBO req0 = new EPCContactListReqBO();
//
//            // 全国端末以外の場合
//            int opcCd = 0;
//            // 受取るパラメータからOPC区分を取得します。
//            if (paramCp.getOpcSbtCd() != NullValueConstants.INT_NULL) {
//                opcCd = paramCp.getOpcSbtCd();
//            } else {
//                // 端末の接続OPC区分でセットします。
//                opcCd = Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn());
//            }
//
//            // 端末共通情報に格納されているOPC識別CDで先に検索します。
//            req0.setOpcSbtCd(opcCd);
//            req0.setIsSelHeader(true);
//
//            // 対応基本IDをBOにセット
//            long taiouId = paramCp.getTaiouId();
//            if (taiouId != NullValueConstants.LONG_NULL) {
//                req0.setTaiouId(paramCp.getTaiouId());
//            }
//
//            // ビルID
//            req0.setBillId(paramCp.getBillId());
//
//            // 装置ID
//            req0.setSotiId(paramCp.getSotiId());
//
//            // 警報IDをBOにセット
//            req0.setKeihoId(paramCp.getKeihoId());
//
//            // ブロック支店CDをBOにセット
//            req0.setSitenCd(paramCp.getSitenCd());
//
//            // 県域支店CDをBOにセット
//            req0.setEigyoCd(paramCp.getEigyoCd());
//
//            // サービスセンタCDをBOにセット
//            req0.setScCd(paramCp.getScCd());
//
//            // 起動元画面IDをセット
//            req0.setGamenId(paramCp.getGamenId());
//
//            // タイマー値は０の場合、タイマー値取得フラグを０でセットします。
//            if (sleepTime == 0) {
//                req0.setTimerFlg(0);
//            } else {
//                req0.setTimerFlg(1);
//            }
//
//            // 電文ＩＤをセット
//            req0.setMessageId(MESSAGE_ID);
//
//            // 激甚フラグの設定
//            req0.setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());
//            if (MHH.isDebug()) {
//                MHH.debug("電力会社連絡先一覧：激甚フラグ");
//                MHH.debug("req0:" + req0.getGekijinFlg());
//            }
//
//            // 端末区分を設定します。
//            req0.setTermId(ClientCommonInfo.getInstance().getTermId());
//            // ユーザ区分を設定します。
//            req0.setUserKbnCd(ClientCommonInfo.getInstance().getUserKbnCd());
//            // 送信元機能名をセット
//            req0.setSenderFunctionName(FUNCTION_NAME);
//            // 送信機能IDをセット
//            req0.setSenderFunctionId(FUNCTION_ID);
//            // 端末区分を設定します。
//            req0.setTermId(clientInfo.getTermId());
//            // ユーザ区分を設定します。
//            req0.setUserKbnCd(clientInfo.getUserKbnCd());
//            // ブロック支店存在フラグ
//            if (clientInfo.getSitenCd() != null && clientInfo.getSitenCd().length > 0) {
//                req0.setSitenFlg(1);
//            } else {
//                req0.setSitenFlg(0);
//            }
//            // 実行区分をセット
//            req0.setExecKbn(execKbn);
//
//            // エラーダイアログ出力フラグにtrueを設定します。
//            req0.setShowDialog(true);
//
//            reqs[0] = req0;
//
//            // 表示情報取得処理を非同期で行うスレッド
//            SComAllAreaEventThread thrd;
//            if (execKbn == EXEC_KBN_TIMER) {
//                thrd = new SComAllAreaEventThread(this, reqs, true, false, false);
//            } else {
//                thrd = new SComAllAreaEventThread(this, reqs, true, false, true);
//            }
//            thrd.setPriority(4);
//            thrd.start();
//        }
      // IV-V1-2-1 削除終了
        return true;
    }

    /**
     * <p>[概 要] 渡されたOPC識別コードと逆のOPC識別コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd OPC種別コード
     * @return OPC種別コード
     */
    public int getInvOpcSbtCd(int newOpcSbtCd) {
      // IV-V1-2-1 削除開始
//        if (newOpcSbtCd == OpsSbtCdConstants.EAST) {
//            return OpsSbtCdConstants.WEST;
//        } else {
//            return OpsSbtCdConstants.EAST;
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 追加行
      return Integer.MIN_VALUE;
    }

    /**
     * <p>[概 要] コンポーネントを初期化します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initializeComponent() {
      // IV-V1-2-1 削除開始
//        // メールボタン非活性
//        mailButton.setEnabled(false);
//        // 電話ボタン非活性
//        telButton.setEnabled(false);
//        // FAXボタン非活性
//        faxButton.setEnabled(false);
//        // 連絡先ボタン非活性
//        contactListButton.setEnabled(true);
//        // 再表示ボタン活性
//        refleshButton.setEnabled(true);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メインパネル
     */
    private BasePanel getMainPanel() {
      // IV-V1-2-1 削除開始
//        if (mainPanel == null) {
//
//            mainPanel = new BasePanel();
//            mainPanel.setLayout(null);
//            mainPanel.setSize(950, 500);
//
//            // 対応番号テキストフィールドを追加します。
//            mainPanel.add(getTextTaiouNo(), null);
//            // エリアテキストフィールドを追加します。
//            mainPanel.add(getTextArea(), null);
//            // 県域テキストフィールドを追加します。
//            mainPanel.add(getTextPrereg(), null);
//            // サービスセンタテキストフィールドを追加します。
//            mainPanel.add(getTextServCnt(), null);
//            // ビル名称テキストフィールドを追加します。
//            mainPanel.add(getTextBil(), null);
//            // 資産管理会社テキストフィールドを追加します。
//            mainPanel.add(getTextMngComp(), null);
//
//            // 対応番号ラベルを追加します。
//            mainPanel.add(getLabelTaiouNo(), null);
//            // エリアラベルを追加します。
//            mainPanel.add(getLabelArea(), null);
//            // 県域ラベルを追加します。
//            mainPanel.add(getLabelPrereg(), null);
//            // サービスセンタラベルを追加します。
//            mainPanel.add(getLabelServCnt(), null);
//            // ビル名称ラベルを追加します。
//            mainPanel.add(getLabelBil(), null);
//            // 資産管理会社ラベルを追加します。
//            mainPanel.add(getLabelMngComp(), null);
//
//            // テーブルを追加します。
//            mainPanel.add(getTableList(), null);
//            // バッファテーブルを追加します。
//            mainPanel.add(getBufferTableList(), null);
//
//            // 閉じるボタンを追加します。
//            mainPanel.add(getCloseButton(), null);
//            // 電話ボタンを追加します。
//            mainPanel.add(getTelButton(), null);
//            // FAXボタンを追加します。
//            mainPanel.add(getFaxButton(), null);
//            // メールボタンを追加します。
//            mainPanel.add(getMailButton(), null);
//            // 再表示ボタンを追加します。
//            mainPanel.add(getRefleshButton(), null);
//            // 連絡ボタンを追加します。
//            mainPanel.add(getContactListButton(), null);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return mainPanel;
      return null;
    }

    /**
     * <p>[概 要] 対応番号ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号ラベル
     */
    private BaseLabel getLabelTaiouNo() {
      // IV-V1-2-1 削除開始
//        if (labelTaiouNo == null) {
//            labelTaiouNo = new BaseLabel();
//            labelTaiouNo.setBounds(23, 50, 61, 25);
//            labelTaiouNo.setText("対応番号：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return labelTaiouNo;
      return null;
    }

    /**
     * <p>[概 要] 対応番号テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号テキストフィールド
     */
    private BaseTextField getTextTaiouNo() {
      // IV-V1-2-1 削除開始
//        if (textTaiouNo == null) {
//            textTaiouNo = new BaseTextField();
//            textTaiouNo.setBounds(91, 50, 76, 25);
//            textTaiouNo.setEditable(false);
//            textTaiouNo.setLimitLen(11, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return textTaiouNo;
      return null;
    }

    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアラベル
     */
    private BaseLabel getLabelArea() {
      // IV-V1-2-1 削除開始
//        if (labelArea == null) {
//            labelArea = new BaseLabel();
//            labelArea.setBounds(182, 50, 50, 25);
//            labelArea.setText("エリア：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return labelArea;
      return null;
    }

    /**
     * <p>[概 要] エリアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアテキストフィールド
     */
    private BaseTextField getTextArea() {
      // IV-V1-2-1 削除開始
//        if (textArea == null) {
//            textArea = new BaseTextField();
//            textArea.setEditable(false);
//            textArea.setBounds(237, 50, 70, 25);
//            textArea.setEditable(false);
//            textArea.setLimitLen(10, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return textArea;
      return null;
    }

    /**
     * <p>[概 要] 県域ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域ラベル
     */
    private BaseLabel getLabelPrereg() {
      // IV-V1-2-1 削除開始
//        if (labelPrereg == null) {
//            labelPrereg = new BaseLabel();
//            labelPrereg.setBounds(320, 50, 45, 25);
//            labelPrereg.setText("県域：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return labelPrereg;
      return null;
    }

    /**
     * <p>[概 要] 県域テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域テキストフィールド
     */
    private BaseTextField getTextPrereg() {
      // IV-V1-2-1 削除開始
//        if (textPrereg == null) {
//            textPrereg = new BaseTextField();
//            textPrereg.setBounds(367, 50, 70, 25);
//            textPrereg.setEditable(false);
//            textPrereg.setLimitLen(10, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return textPrereg;
      return null;
    }

    /**
     * <p>[概 要] サービスセンタラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタラベル
     */
    private BaseLabel getLabelServCnt() {
      // IV-V1-2-1 削除開始
//        if (labelServCnt == null) {
//            labelServCnt = new BaseLabel();
//            labelServCnt.setBounds(455, 50, 100, 25);
//            labelServCnt.setText("サービスセンタ：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return labelServCnt;
      return null;
    }

    /**
     * <p>[概 要] サービスセンタテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタテキストフィールド
     */
    private BaseTextField getTextServCnt() {
      // IV-V1-2-1 削除開始
//        if (textServCnt == null) {
//            textServCnt = new BaseTextField();
//            textServCnt.setBounds(558, 50, 130, 25);
//            textServCnt.setEditable(false);
//            textServCnt.setLimitLen(20, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return textServCnt;
      return null;
    }

    /**
     * <p>[概 要] ビルラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルラベル
     */
    private BaseLabel getLabelBil() {
      // IV-V1-2-1 削除開始
//        if (labelBil == null) {
//            labelBil = new BaseLabel();
//            labelBil.setBounds(23, 85, 40, 25);
//            labelBil.setText("ビル：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return labelBil;
      return null;
      
    }

    /**
     * <p>[概 要] ビルテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルテキストフィールド
     */
    private BaseTextField getTextBil() {
      // IV-V1-2-1 削除開始
//        if (textBil == null) {
//            textBil = new BaseTextField();
//            textBil.setBounds(66, 85, 184, 25);
//            textBil.setEditable(false);
//            textBil.setLimitLen(26, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return textBil;
      return null;
    }

    /**
     * <p>[概 要] 資産管理会社ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ラベル
     */
    private BaseLabel getLabelMngComp() {
      // IV-V1-2-1 削除開始
//        if (labelMngComp == null) {
//            labelMngComp = new BaseLabel();
//            labelMngComp.setBounds(270, 85, 85, 25);
//            labelMngComp.setText("資産管理会社：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return labelMngComp;
      return null;
    }

    /**
     * <p>[概 要] 資産管理会社テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社テキストフィールド
     */
    private BaseTextField getTextMngComp() {
      // IV-V1-2-1 削除開始
//        if (textMngComp == null) {
//            textMngComp = new BaseTextField();
//            textMngComp.setBounds(360, 85, 250, 25);
//            textMngComp.setEditable(false);
//            textMngComp.setLimitLen(40, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return textMngComp;
      return null;
    }

    /**
     * <p>[概 要] 電話ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話ボタン
     */
    private BaseButton getTelButton() {
      // IV-V1-2-1 削除開始
//        if (telButton == null) {
//            telButton = new BaseButton();
//            telButton.setLocation(12, 10);
//            telButton.setText("電　話");
//            telButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 激甚フラグチェック
//                    if (isGekijin()) {
//                        return;
//                    }
//                    // 電話送信画面へ遷移します
//                    goToTelContact();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return telButton;
      return null;
    }

    /**
     * <p>[概 要] 電話送信画面へ遷移します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void goToTelContact() {
      // IV-V1-2-1 削除開始
//        // 連絡先のキーを取得します。
//        String renrakuKey = (String) selRenrakuKeyList.get(selCheckBoxIndex);
//        // 電話送信画面インスタンスを生成します。
//        TelContactEPCCL frame = new TelContactEPCCL();
//        TelContactEPCCP telCp = new TelContactEPCCP();
//
//        // 連絡情報が設定されたかどうか
//        boolean isSetted = false;
//        // 連絡先情報
//        List dataList = dispDataList;
//
//        // 次の画面へ渡すビル情報リスト
//        List billList = new ArrayList();
//        for (int j = 0; j < dataList.size(); j++) {
//            Map selDataMap = (Map)dataList.get(j);
//            String keyCode = selDataMap.get(EPCContactListResBO.RENRAKU_KEY).toString();
//            if (renrakuKey.equals(keyCode)) {
//                if (!isSetted) {
//                    // 東西OPC区分をセットします。
//                    telCp.setOpcSbtCd(Integer.parseInt((String) selDataMap.get(OPSSBT_CD)));
//                    // TEL1をセットします。
//                    telCp.setTel1((String) selDataMap.get(EPCContactListResBO.TEL1));
//                    // TEL2をセットします。
//                    telCp.setTel2((String) selDataMap.get(EPCContactListResBO.TEL2));
//                    // TEL3をセットします。
//                    telCp.setTel3((String) selDataMap.get(EPCContactListResBO.TEL3));
//                    // TEL4をセットします。
//                    telCp.setTel4((String) selDataMap.get(EPCContactListResBO.TEL4));
//                    // 画面IDをセットします。（親の画面IDを渡す）
//                    telCp.setGamenId(paramCp.getGamenId());
//                    // 連絡先(会社）をセットします。
//                    telCp.setRenrakuCompNm(SComFomatter.convertToNull(
//                            (String) selDataMap.get(EPCContactListResBO.KAISYA_NM)));
//                    // 連絡先(部署）をセットします。
//                    telCp.setRenrakuBumnNm(SComFomatter.convertToNull(
//                            (String) selDataMap.get(EPCContactListResBO.RENRAKU_NM)));
//                    // 連絡先相手名称をセットします。
//                    telCp.setRenrakuAiteNm(SComFomatter.convertToNull(
//                            (String) selDataMap.get(EPCContactListResBO.TANTO_NM)));
//                    // 電力会社IDをセットします。
//                    telCp.setEpcCompanyId(renrakuKey);
//                    isSetted = true;
//                }
//                // ビル情報マップ
//                billList.add(selDataList.get(j));
//            }
//        }
//        // ビル情報リストをCPにセットします。
//        telCp.setBillInfo(billList);
//
//        // エリア
//        if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//            telCp.setSitenCd(paramCp.getSitenCd());
//        }
//        // 県域
//        if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//            telCp.setEigyoCd(paramCp.getEigyoCd());
//        }
//        // サービスセンタ
//        if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//            telCp.setScCd(paramCp.getScCd());
//        }
//        // ビルＩＤ
//        if (paramCp.getBillId() != null) {
//            telCp.setBillId(paramCp.getBillId());
//        }
//        // ビル名称
//        if (paramCp.getBillTaNm() != null) {
//            telCp.setBillTaNm(SComFomatter.convertToNull(paramCp.getBillTaNm()));
//        }
//        // 監視装置ＩＤ
//        if (paramCp.getSotiId() != null) {
//            telCp.setSotiId(paramCp.getSotiId());
//        }
//        // 設置フロアＣＤ
//        if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
//            telCp.setFloorCd(paramCp.getFloorCd());
//        }
//        // 設置フロア名称
//        if (paramCp.getFloorTaNm() != null) {
//            telCp.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
//        }
//        // 警報内容
//        if (paramCp.getKeihouTaNm() != null) {
//            telCp.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
//        }
//        // 警報種別
//        if (paramCp.getKeihousbtNm() != null) {
//            telCp.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
//        }
//        // 資産管理事業所ＣＤ
//        if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//            telCp.setSisnjgshCd(paramCp.getSisnjgshCd());
//        }
//        // 資産管理会社ＣＤ（ビル）
//        if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//            telCp.setSisnkaiCd(paramCp.getSisnkaiCd());
//        }
//        // 資産管理会社ＣＤ（混在）
//        if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
//            telCp.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
//        }
//        // 資産管理会社名称（混在）
//        if (paramCp.getSisnkaiTaNm() != null) {
//            telCp.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
//        }
//        // 対応分類名称
//        if (paramCp.getTaioubunruiNm() != null) {
//            telCp.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
//        }
//        // 対応装置名称
//        if (paramCp.getTaiouSotNm() != null) {
//            telCp.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
//        }
//
//        // デバッグログを出力します。
//        if (MHH.isDebug()) {
//            MHH.debug("電力会社連絡先一覧→電話連絡:" + telCp.toString());
//        }
//        // 電話送信画面を起動します。
//        frame.receiveParameter(telCp);
//        if (!frame.isVisible()) {
//            frame.setVisible(true);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] メールボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メールボタン
     */
    private BaseButton getMailButton() {
      // IV-V1-2-1 削除開始
//        if (mailButton == null) {
//            mailButton = new BaseButton();
//            mailButton.setLocation(128, 10);
//            mailButton.setText("メール");
//            mailButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 激甚フラグチェック
//                    if (isGekijin()) {
//                        return;
//                    }
//                    // メール送信画面へ遷移します
//                    goToMailContact();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return mailButton;
      return null;
    }

    /**
     * <p>[概 要] メール送信画面へ遷移します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void goToMailContact() {
      // IV-V1-2-1 削除開始
//        // メール送信画面インスタンスを生成します。
//        for (int i = 0; i < checkBoxList.size(); i++) {
//            BaseCheckBox checkBox = (BaseCheckBox) checkBoxList.get(i);
//            if (checkBox.isSelected()) {
//                // 連絡先のキーを取得します。
//                String renrakuKey = (String) selRenrakuKeyList.get(i);
//                // メール送信画面インスタンスを生成します。
//                MailContactCL mailContact = new MailContactCL();
//                MailContactCP mailCp = new MailContactCP();
//
//                // 連絡情報が設定されたかどうか
//                boolean isSetted = false;
//                // 連絡先情報
//                List dataList = dispDataList;
//                // CWK2-0145 SI4 修正開始
////                // 次の画面へ渡すビル情報リスト
////                List billList = new ArrayList();
//
//                // 連絡先情報のうち、連絡先ＩＤが一致するデータ数の取得
//                int dataCnt = getDataCnt(dataList, renrakuKey);
//                // 画面受取パラメータ項目の送信情報
//                MailTransmissionInfo[] mailTrnsInfo = new MailTransmissionInfo[dataCnt];
//
//                // 送信情報インデックス
//                int dataIndex = 0;
//                // CWK2-0145 SI4 修正終了
//
//                for (int j = 0; j < dataList.size(); j++) {
//                    Map selDataMap = (Map)dataList.get(j);
//                    String keyCode = selDataMap.get(EPCContactListResBO.RENRAKU_KEY).toString();
//                    if (renrakuKey.equals(keyCode)) {
//                        if (!isSetted) {
//                            // 東西OPC区分をセットします。
//                            mailCp.setOpcSbtCd(Integer.parseInt((String) selDataMap.get(OPSSBT_CD)));
//
//                            // CWK2-0145 SI4 削除開始
////                            // 対応基本IDをセットします。
////                            if (paramCp.getTaiouId() != NullValueConstants.LONG_NULL) {
////                                mailCp.setTaiouId(paramCp.getTaiouId());
////                            }
//                            // CWK2-0145 SI4 削除終了
//
//                            // 画面IDをセットします。
//                            mailCp.setGamenId(paramCp.getGamenId());
//                            // 連絡先IDをセットします。
//                            mailCp.setRenrakuId((String)selDataMap.get(EPCContactListResBO.RENRAKU_KEY));
//                            // 連絡先区分をセットします。
//                            mailCp.setRenrakuKbn(SupportRenrakuKbnCdConstants.EPC);
//                            // 警報IDをセットします。
//                            mailCp.setKeihoId(paramCp.getKeihoId());
//                            // ビルIDをセットします。
//                            mailCp.setBillId(paramCp.getBillId());
//
//                            // CWK2-0145 SI4 削除開始
////                            // ビル名称
////                            if (paramCp.getBillTaNm() != null) {
////                                mailCp.setBillTaNm(paramCp.getBillTaNm());
////                            }
////                            if (headerInfo != null) {
////                                // 号器をセットします。
////                                if (headerInfo.get(SComContactHeaderGetResBO.GOKI) != null) {
////                                    mailCp.setGoki(Integer.parseInt(
////                                            (String) headerInfo.get(SComContactHeaderGetResBO.GOKI)));
////                                }
////                            }
//                            // CWK2-0145 SI4 削除終了
//
//                            // 連絡先会社名称をセットします。
//                            mailCp.setRenrakuCompNm(SComFomatter.convertToNull(
//                                    (String) selDataMap.get(EPCContactListResBO.KAISYA_NM)));
//                            // 連絡先部署名称をセットします。
//                            mailCp.setRenrakuBumnNm(SComFomatter.convertToNull(
//                                    (String) selDataMap.get(EPCContactListResBO.RENRAKU_NM)));
//                            // 連絡先相手名称をセットします。
//                            mailCp.setRenrakuAiteNm(SComFomatter.convertToNull(
//                                    (String) selDataMap.get(EPCContactListResBO.TANTO_NM)));
//                            // メールアドレスをセットします。
//                            mailCp.setMailAddress(0, SComFomatter.convertToNull(
//                                    (String) selDataMap.get(EPCContactListResBO.MAIL1)));
//                            // 添付ファイル数をセットします。
//                            mailCp.setTempFileCnt(paramCp.getTempFileCnt());
//                            // XMLファイル内容（iモード用）をセットします。
//                            mailCp.setXmlTextIMode(paramCp.getImImageXml());
//                            // XMLファイル内容（通常メール用）をセットします。
//                            mailCp.setXmlTextMail(paramCp.getPcImageXml());
//                            // XSLTファイル名（iモード用）をセットします。
//                            mailCp.setXslFileIMode(paramCp.getImXsltFileNm());
//                            // XSLTファイル名（通常メール用）をセットします。
//                            mailCp.setXslFileMail(paramCp.getPcXsltFileNm());
//                            // v2_2-25 追加開始
//                            // ブロック支店コードをセットします。
//                            mailCp.setSitenCd(paramCp.getSitenCd());
//                            // 県域支店コードをセットします。
//                            mailCp.setEigyoCd(paramCp.getEigyoCd());
//                            // サービスセンタをセットします。
//                            mailCp.setScCd(paramCp.getScCd());
//                            // v2_2-25 追加終了
//                            // CWK2-0145 SI4 追加行（コメントのみ）
//                            // 対応画面フラグ
//                            mailCp.setTaiouGamenFlg(true);
//                            isSetted = true;
//                        }
//                        // CWK2-0145 SI4 修正開始
////                        // ビル情報マップ
////                        billList.add(selDataList.get(j));
//
//                        // 送信情報の生成
//                        mailTrnsInfo[dataIndex] = new MailTransmissionInfo();
//
//                        // 送信情報.対応基本IDをセットします。
//                        String taiouId = (String)((Map)selDataList.get(j))
//                            .get(EPCContactListResBO.TAIOU_ID);
//                        if (taiouId != null) {
//                            mailTrnsInfo[dataIndex].setTaiouId(Long.parseLong(taiouId));
//                        }
//
//                        // 送信情報.警報IDをセットします。
//                        String keihoId = (String)((Map)selDataList.get(j))
//                            .get(EPCContactListResBO.KEIHO_ID);
//                        if (keihoId != null) {
//                            mailTrnsInfo[dataIndex].setKeihoId(Long.parseLong(keihoId));
//                        }
//
//                        // 送信情報のインデックスのカウントアップ
//                        dataIndex++;
//                        // CWK2-0145 SI4 修正終了
//                    }
//                }
//                // CWK2-0145 SI4 修正開始
////                // ビル情報リストをCPにセットします。
////                mailCp.setBillInfo(billList);
//
//                // 送信情報をCPにセットします。
//                mailCp.setTransmitInfo(mailTrnsInfo);
//                // CWK2-0145 SI4 修正終了
//
//                // CWK2-0145 SI4 削除開始
////                // エリア
////                if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
////                    mailCp.setSitenCd(paramCp.getSitenCd());
////                }
////                // 県域
////                if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
////                    mailCp.setEigyoCd(paramCp.getEigyoCd());
////                }
////                // サービスセンタ
////                if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
////                    mailCp.setScCd(paramCp.getScCd());
////                }
//                // CWK2-0145 SI4 削除終了
//
//                // 監視装置ＩＤ
//                if (paramCp.getSotiId() != null) {
//                    mailCp.setSotiId(paramCp.getSotiId());
//                }
//
//                // CWK2-0145 SI4 削除開始
////                // 設置フロアＣＤ
////                if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
////                    mailCp.setFloorCd(paramCp.getFloorCd());
////                }
////                // 設置フロア名称
////                if (paramCp.getFloorTaNm() != null) {
////                    mailCp.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
////                }
////                // 警報内容
////                if (paramCp.getKeihouTaNm() != null) {
////                    mailCp.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
////                }
////                // 警報種別
////                if (paramCp.getKeihousbtNm() != null) {
////                    mailCp.setKeihousbtNm(paramCp.getKeihousbtNm());
////                }
////                // 資産管理事業所ＣＤ
////                if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
////                    mailCp.setSisnjgshCd(paramCp.getSisnjgshCd());
////                }
////                // 資産管理会社ＣＤ（ビル）
////                if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
////                    mailCp.setSisnkaiCd(paramCp.getSisnkaiCd());
////                }
////                // 資産管理会社ＣＤ（混在）
////                if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
////                    mailCp.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
////                }
////                // 資産管理会社名称（混在）
////                if (paramCp.getSisnkaiTaNm() != null) {
////                    mailCp.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
////                }
////                // 対応分類名称
////                if (paramCp.getTaioubunruiNm() != null) {
////                    mailCp.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
////                }
////                // 対応装置名称
////                if (paramCp.getTaiouSotNm() != null) {
////                    mailCp.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
////                }
//                // CWK2-0145 SI4 削除終了
//
//                // デバッグログを出力します。
//                if (MHH.isDebug()) {
//                    MHH.debug("電力会社連絡先一覧→メール送信:" + mailCp.toString());
//                }
//
//                // メール送信画面を表示します。
//                // CWK2-0176 SI4 修正開始
////                mailContact.receiveParameter(this, mailCp);
//                mailContact.receiveParameter(mailCp);
//                // CWK2-0176 SI4 修正終了
//                if (!mailContact.isVisible()) {
//                    mailContact.setVisible(true);
//                }
//            }
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] FAXボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return FAXボタン
     */
    private BaseButton getFaxButton() {
      // IV-V1-2-1 削除開始
//        if (faxButton == null) {
//            faxButton = new BaseButton();
//            faxButton.setLocation(244, 10);
//            faxButton.setText("FAX");
//            faxButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 激甚フラグチェック
//                    if (isGekijin()) {
//                        return;
//                    }
//                    // FAX送信画面へ遷移します
//                    goToFaxContact();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return faxButton;
      return null;
    }

    /**
     * <p>[概 要] FAX送信画面へ遷移します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void goToFaxContact() {
      // IV-V1-2-1 削除開始
//        // 連絡先キーを取得します。
//        for (int i = 0; i < checkBoxList.size(); i++) {
//            BaseCheckBox checkBox = (BaseCheckBox) checkBoxList.get(i);
//            if (checkBox.isSelected()) {
//                // 連絡先のキーを取得します。
//                String renrakuKey = (String) selRenrakuKeyList.get(i);
//                // FAX送信画面インスタンスを生成します。
//                FaxContactCL faxCL = new FaxContactCL();
//                FaxContactCP faxCp = new FaxContactCP();
//
//                // 連絡情報が設定されたかどうか
//                boolean isSetted = false;
//                // 連絡先情報
//                List dataList = dispDataList;
//                // CWK2-0145 SI4 修正開始
////                // 次の画面へ渡すビル情報リスト
////                List billList = new ArrayList();
//
//                // 連絡先情報のうち、連絡先ＩＤが一致するデータ数の取得
//                int dataCnt = getDataCnt(dataList, renrakuKey);
//                // 画面受取パラメータ項目の送信情報
//                FaxTransmissionInfo[] faxTrnsInfo = new FaxTransmissionInfo[dataCnt];
//
//                // 送信情報インデックス
//                int dataIndex = 0;
//                // CWK2-0145 SI4 修正終了
//
//                for (int j = 0; j < dataList.size(); j++) {
//                    Map selDataMap = (Map)dataList.get(j);
//                    String keyCode = selDataMap.get(EPCContactListResBO.RENRAKU_KEY).toString();
//                    if (renrakuKey.equals(keyCode)) {
//                        if (!isSetted) {
//                            // 東西OPC区分をセットします。
//                            faxCp.setOpcSbtCd(Integer.parseInt((String) selDataMap.get(OPSSBT_CD)));
//
//                            // CWK2-0145 SI4 削除開始
//                            // 対応基本IDをセットします。
////                            if (paramCp.getTaiouId() != NullValueConstants.LONG_NULL) {
////                                faxCp.setTaiouId(paramCp.getTaiouId());
////                            }
//                            // CWK2-0145 SI4 削除終了
//
//                            // 画面IDをセットします。
//                            faxCp.setGamenId(paramCp.getGamenId());
//                            // 連絡先IDをセットします。
//                            faxCp.setRenrakuId((String)selDataMap.get(EPCContactListResBO.RENRAKU_KEY));
//                            // 連絡先区分をセットします。
//                            faxCp.setRenrakuKbn(SupportRenrakuKbnCdConstants.EPC);
//                            // 警報IDをセットします。
//                            faxCp.setKeihoId(paramCp.getKeihoId());
//                            // ビルIDをセットします。
//                            faxCp.setBillId(paramCp.getBillId());
//
//                            // CWK2-0145 SI4 削除開始
////                            // ビル名称
////                            if (paramCp.getBillTaNm() != null) {
////                                faxCp.setBillTaNm(paramCp.getBillTaNm());
////                            }
////                            if (headerInfo != null) {
////                                // 号器をセットします。
////                                if (headerInfo.get(SComContactHeaderGetResBO.GOKI) != null) {
////                                    faxCp.setGoki(Integer.parseInt((String)
////                                            headerInfo.get(SComContactHeaderGetResBO.GOKI)));
////                                }
////                            }
//                            // CWK2-0145 SI4 削除終了
//
//                            // 連絡先会社名称をセットします。
//                            faxCp.setRenrakuCompNm(SComFomatter.convertToNull(
//                                    (String) selDataMap.get(EPCContactListResBO.KAISYA_NM)));
//                            // 連絡先部署名称をセットします。
//                            faxCp.setRenrakuBumnNm(SComFomatter.convertToNull(
//                                    (String) selDataMap.get(EPCContactListResBO.RENRAKU_NM)));
//                            // 連絡先相手名称をセットします。
//                            faxCp.setRenrakuAiteNm(SComFomatter.convertToNull(
//                                    (String) selDataMap.get(EPCContactListResBO.TANTO_NM)));
//                            // ファクス番号をセットします。
//                            faxCp.setFaxNum((String) selDataMap.get(EPCContactListResBO.FAX));
//                            // 添付ファイル数をセットします。
//                            faxCp.setTempFileCnt(paramCp.getTempFileCnt());
//                            // XMLファイル内容（iモード用）をセットします。
//                            faxCp.setXmlTextIMode(paramCp.getImImageXml());
//                            // XMLファイル内容（通常メール用）をセットします。
//                            faxCp.setXmlTextMail(paramCp.getPcImageXml());
//                            // XSLTファイル名（iモード用）をセットします。
//                            faxCp.setXslFileIMode(paramCp.getImXsltFileNm());
//                            // XSLTファイル名（通常メール用）をセットします。
//                            faxCp.setXslFileMail(paramCp.getPcXsltFileNm());
//                            // CWK2-0145 SI4 追加行（コメントのみ）
//                            // 対応画面フラグ
//                            faxCp.setTaiouGamenFlg(true);
//                            isSetted = true;
//                        }
//                        // CWK2-0145 SI4 修正開始
////                        // ビル情報マップ
////                        billList.add(selDataList.get(j));
//
//                        // 送信情報の生成
//                        faxTrnsInfo[dataIndex] = new FaxTransmissionInfo();
//
//                        // 送信情報.対応基本IDをセットします。
//                        String taiouId = (String)((Map)selDataList.get(j))
//                            .get(EPCContactListResBO.TAIOU_ID);
//                        if (taiouId != null) {
//                            faxTrnsInfo[dataIndex].setTaiouId(Long.parseLong(taiouId));
//                        }
//
//                        // 送信情報.警報IDをセットします。
//                        String keihoId = (String)((Map)selDataList.get(j))
//                        .get(EPCContactListResBO.KEIHO_ID);
//                        if (keihoId != null) {
//                            faxTrnsInfo[dataIndex].setKeihoId(Long.parseLong(keihoId));
//                        }
//
//                        // 送信情報のインデックスのカウントアップ
//                        dataIndex++;
//                        // CWK2-0145 SI4 修正終了
//                    }
//                }
//                // CWK2-0145 SI4 修正開始
////                // ビル情報リストをCPにセットします。
////                faxCp.setBillInfo(billList);
//
//                // 送信情報をCPにセットします。
//                faxCp.setTransmitInfo(faxTrnsInfo);
//                // CWK2-0145 SI4 修正終了
//
//                // CWK2-0145 SI4 削除開始
////                // エリア
////                if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
////                    faxCp.setSitenCd(paramCp.getSitenCd());
////                }
////                // 県域
////                if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
////                    faxCp.setEigyoCd(paramCp.getEigyoCd());
////                }
////                // サービスセンタ
////                if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
////                    faxCp.setScCd(paramCp.getScCd());
////                }
//                // CWK2-0145 SI4 削除終了
//
//                // 監視装置ＩＤ
//                if (paramCp.getSotiId() != null) {
//                    faxCp.setSotiId(paramCp.getSotiId());
//                }
//                // CWK2-0145 SI4 削除開始
////                // ビルＩＤ
////                if (paramCp.getBillId() != null) {
////                    faxCp.setBillId(paramCp.getBillId());
////                }
////                // 設置フロアＣＤ
////                if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
////                    faxCp.setFloorCd(paramCp.getFloorCd());
////                }
////                // 設置フロア名称
////                if (paramCp.getFloorTaNm() != null) {
////                    faxCp.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
////                }
////                // 警報内容
////                if (paramCp.getKeihouTaNm() != null) {
////                    faxCp.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
////                }
////                // 警報種別
////                if (paramCp.getKeihousbtNm() != null) {
////                    faxCp.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
////                }
////                // 資産管理事業所ＣＤ
////                if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
////                    faxCp.setSisnjgshCd(paramCp.getSisnjgshCd());
////                }
////                // 資産管理会社ＣＤ（ビル）
////                if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
////                    faxCp.setSisnkaiCd(paramCp.getSisnkaiCd());
////                }
////                // 資産管理会社ＣＤ（混在）
////                if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
////                    faxCp.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
////                }
////                // 資産管理会社名称（混在）
////                if (paramCp.getSisnkaiTaNm() != null) {
////                    faxCp.setSisnkaiTaNm(paramCp.getSisnkaiTaNm());
////                }
////                // 対応分類名称
////                if (paramCp.getTaioubunruiNm() != null) {
////                    faxCp.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
////                }
////                // 対応装置名称
////                if (paramCp.getTaiouSotNm() != null) {
////                    faxCp.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
////                }
//                // CWK2-0145 SI4 削除終了
//
//                // デバッグログを出力します。
//                if (MHH.isDebug()) {
//                    MHH.debug("電力会社連絡先一覧→FAX送信:" + faxCp.toString());
//                }
//
//                // FAX画面を起動します。
//                // CWK2-0176 SI4 修正開始
////                faxCL.receiveParameter(this, faxCp);
//                faxCL.receiveParameter(faxCp);
//                // CWK2-0176 SI4 修正終了
//                if (!faxCL.isVisible()) {
//                    faxCL.setVisible(true);
//                }
//            }
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 再表示ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 再表示ボタン
     */
    private BaseButton getRefleshButton() {
      // IV-V1-2-1 削除開始
//        if (refleshButton == null) {
//            refleshButton = new BaseButton();
//            refleshButton.setLocation(820, 10);
//            refleshButton.setText("再表示");
//            refleshButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 再表示実行
//                    execKbn = EXEC_KBN_USER;
//                    getInitData();
//
//                    if (refreshDisp != null) {
//                        refreshDisp.cancel();
//                    }
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return refleshButton;
      return null;
    }

    /**
     * <p>[概 要] 連絡先一覧ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先一覧ボタン
     */
    private BaseButton getContactListButton() {
      // IV-V1-2-1 削除開始
//        if (contactListButton == null) {
//            contactListButton = new BaseButton();
//            contactListButton.setText("連絡先一覧");
//            contactListButton.setLocation(704, 10);
//            contactListButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 連絡先一覧画面へ遷移します
//                    goToContactList();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactListButton;
      return null;
    }

    /**
     * <p>[概 要] 連絡先一覧ボタン押下する時の処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void goToContactList() {
      // IV-V1-2-1 削除開始
//        ContactListCP contactCp = new ContactListCP();
//
//        // 東西OPC識別CDを設定します。
//        contactCp.setOpcSbtCd(paramCp.getOpcSbtCd());
//        // 対応基本IDをセットします。
//        contactCp.setTaiouId(paramCp.getTaiouId());
//        // 画面IDをセットします。
//        contactCp.setGamenId(paramCp.getGamenId());
//        // 連絡先区分をセットします。
//        contactCp.setRenrakuKbn(RenrakuKbnCdConstants.EPC);
//        // 警報IDをセットします。
//        contactCp.setKeihoId(paramCp.getKeihoId());
//        // エリアCDをセットします。
//        contactCp.setSitenCd(paramCp.getSitenCd());
//        // 県域支店CDをセットします。
//        contactCp.setEigyoCd(paramCp.getEigyoCd());
//        // サービスセンタをセットします。
//        contactCp.setScCd(paramCp.getScCd());
//        // ビルIDをセットします。
//        contactCp.setBillId(paramCp.getBillId());
//        if (headerInfo != null) {
//            // 号器をセットします。
//            if (headerInfo.get(SComContactHeaderGetResBO.GOKI) != null) {
//                contactCp.setGoki(Integer.parseInt((String) headerInfo.get(SComContactHeaderGetResBO.GOKI)));
//            }
//            // フロアをセットします。
//            if (headerInfo.get(SComContactHeaderGetResBO.FLOOR_CD) != null) {
//                contactCp.setFloorCd(Integer.parseInt((String) headerInfo.get(SComContactHeaderGetResBO.FLOOR_CD)));
//            }
//        }
//        // 添付ファイル数をセットします。
//        contactCp.setTempFileCnt(paramCp.getTempFileCnt());
//        // i-mode出力用帳票出力イメージXMLをセットします。
//        contactCp.setImImageXml(paramCp.getImImageXml());
//        // PC画面出力用XMLファイル内容をセットします。
//        contactCp.setPcImageXml(paramCp.getPcImageXml());
//        // i-mode出力用XSLTファイル名をセットします。
//        contactCp.setImXsltFileNm(paramCp.getImXsltFileNm());
//        // PC画面出力用XSLTファイル名をセットします。
//        contactCp.setPcXsltFileNm(paramCp.getPcXsltFileNm());
//        contactCp.setTaiouGamenFlg(true);
//
//        if (MHH.isDebug()) {
//            MHH.debug("電力会社連絡先一覧→連絡先一覧:" + contactCp.toString());
//        }
//
//        // CWK2-0051 PT2 修正開始
//        // 連絡先一覧画面を起動します。
////        ContactListCL contactCl = new ContactListCL();
//        ContactListCL contactCl = null;
//        try {
//            contactCl = (ContactListCL)FrameFactory.createOrShow(this, ContactListCL.class, contactCp);
//        } catch (AlreadyCreatedException e1) {
//            // 他で既に開かれている。
//            return;
//        } catch (TransitionException e1) {
//            // ログ出力、ダイアログ表示は共通部品で実施。
//            return;
//        }
//        // CWK2-0051 PT2 修正終了
//        contactCl.receiveParameter(contactCp);
//        contactCl.setVisible(true);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getCloseButton() {
      // IV-V1-2-1 削除開始
//        if (closeButton == null) {
//            closeButton = new BaseButton();
//            closeButton.setText("閉じる");
//            closeButton.setLocation(820, 535);
//            closeButton.addActionListener(new CloseButtonActionAdapter(this));
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return closeButton;
      return null;
    }

    /**
     * <p>[概 要] 閉じるボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void closeButtonActionPerformed() {
      // IV-V1-2-1 削除開始
//        // 画面を閉じます。
//        closeActionPerformed();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブルを返します。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getTableList() {
      // IV-V1-2-1 削除開始
//        if (tableList == null) {
//            tableList = createTable();
//            tableList.setVisible(true);
//            tableList.setBounds(12, 120, 900, 398);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return tableList;
      return null;
    }

    /**
     * <p>[概 要] バッファテーブルを返します。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return バッファテーブル
     */
    private BaseTable getBufferTableList() {
      // IV-V1-2-1 削除開始
//        if (bufferTableList == null) {
//            bufferTableList = createTable();
//            bufferTableList.setVisible(false);
//            bufferTableList.setBounds(12, 120, 900, 398);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return bufferTableList;
      return null;
    }


    /**
     * <p>[概 要] テーブルを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable createTable() {
      // IV-V1-2-1 削除開始
//        // テーブルを生成
//        BaseTable tmpTable = new BaseTable();
//
//        // 行選択不可
//        tmpTable.setSelectionPolicy(JCTableEnum.SELECT_NONE);
//        tmpTable.setLocation(12, 130);
//        tmpTable.setSize(776, 275);
//        // 連絡先まで固定
//        tmpTable.setFrozenColumns(2);
//
//        tmpTable.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//        // カラムヘッダーを生成
//        IBaseTableRowGroup columnHeader = createTableHeader();
//        // テーブルにヘッダを追加。
//        tmpTable.setColumnHeader(columnHeader, COLUMN_WIDTH);
//
//        // テーブルのカラムヘッダーのスパン(マージ)を設定
//        tmpTable.addSpannedRange(new JCCellRange(0, 0, 2, 0));
//        tmpTable.addSpannedRange(new JCCellRange(0, 1, 2, 1));
//        tmpTable.addSpannedRange(new JCCellRange(0, 2, 2, 3));
//        tmpTable.addSpannedRange(new JCCellRange(0, 5, 2, 5));
//        tmpTable.addSpannedRange(new JCCellRange(0, 6, 2, 6));
//        tmpTable.addSpannedRange(new JCCellRange(0, 7, 0, 9));
//        tmpTable.addSpannedRange(new JCCellRange(0, 10, 0, 12));
//        tmpTable.addSpannedRange(new JCCellRange(0, 13, 0, 18));
//        tmpTable.addSpannedRange(new JCCellRange(0, 19, 0, 21));
//        tmpTable.addSpannedRange(new JCCellRange(1, 9, 2, 9));
//        tmpTable.addSpannedRange(new JCCellRange(1, 12, 2, 12));
//        tmpTable.addSpannedRange(new JCCellRange(1, 13, 2, 13));
//        tmpTable.addSpannedRange(new JCCellRange(1, 14, 2, 14));
//        tmpTable.addSpannedRange(new JCCellRange(1, 15, 2, 15));
//        tmpTable.addSpannedRange(new JCCellRange(1, 16, 2, 16));
//        tmpTable.addSpannedRange(new JCCellRange(1, 17, 2, 18));
//        tmpTable.addSpannedRange(new JCCellRange(1, 19, 2, 19));
//        tmpTable.addSpannedRange(new JCCellRange(1, 20, 2, 20));
//        tmpTable.addSpannedRange(new JCCellRange(1, 21, 2, 21));
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return tmpTable;
      return null;
    }

    /**
     * <p>[概 要] テーブルのヘッダをセットします。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 生成されたカラムヘッダ
     */
    private IBaseTableRowGroup createTableHeader() {
      // IV-V1-2-1 削除開始
//        // ヘッダ行(複数行のヘッダをグループ化するためにBaseTableRowGroupを用いる)
//        BaseTableRowGroup columnHeader = new BaseTableRowGroup(
//                TABLE_COLUMN_SIZE);
//
//        // ボーダーサイド。
//        int cellBorderSide;
//
//        // セルスタイル
//        BaseCellStyle cellStyle;
//
//        // データ行
//        BaseTableRow tablerow = null;
//
//        for (int i = 0; i < TABLE_COLUMN_HEDAER.length; i++) {
//            // カラム数を指定して、行のインスタンスを作成
//            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//            // 高さを決定
//            tablerow.setHeight(HEADER_ROW_HEIGHT);
//
//            for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
//
//                // 行オブジェクトにテキストを設定
//                tablerow.setValueAt(TABLE_COLUMN_HEDAER[i][j], j);
//
//                // セルスタイルを作成し以下設定する。
//                cellStyle = new BaseCellStyle();
//
//                // カラムのボーダー設定変数
//                cellBorderSide = 0;
//
//                // セルの左右側ボーダの設定
//                cellBorderSide = cellBorderSide
//                | JCTableEnum.BORDERSIDE_LEFT
//                | JCTableEnum.BORDERSIDE_RIGHT;
//
//                // セルの上下のボーダーの設定
//                if (j == 0 || j == 5 || j == 6) {
//                    if (i == 0) {
//                        cellBorderSide = cellBorderSide
//                        | JCTableEnum.BORDERSIDE_TOP
//                        | JCTableEnum.BORDERSIDE_BOTTOM;
//                    }
//                } else if (j == 4) {
//                    if (i == 0) {
//                        cellBorderSide = cellBorderSide
//                        | JCTableEnum.BORDERSIDE_TOP;
//                    }
//                    if (i == 2) {
//                        cellBorderSide = cellBorderSide
//                        | JCTableEnum.BORDERSIDE_BOTTOM;
//                    }
//                } else {
//                    if (i == 1) {
//                        if (j == 7 || j == 8 || j == 10 || j == 11) {
//                            cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_TOP;
//                        } else {
//                            cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_TOP
//                            | JCTableEnum.BORDERSIDE_BOTTOM;
//                        }
//                    } else if (i == 2) {
//                        if (j == 7 || j == 8 || j == 10 || j == 11) {
//                            cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_BOTTOM;
//                        } else {
//                            cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_TOP
//                            | JCTableEnum.BORDERSIDE_BOTTOM;
//                        }
//                    } else {
//                        cellBorderSide = cellBorderSide
//                        | JCTableEnum.BORDERSIDE_TOP
//                        | JCTableEnum.BORDERSIDE_BOTTOM;
//                    }
//                }
//
//                // セルスタイルにセルボーダーサイドを設定
//                cellStyle.setCellBorderSides(cellBorderSide);
//                // セルスタイルにセルの編集不可を設定
//                cellStyle.setEditable(false);
//
//                // タイトルの位置を中央に設定。
//                cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
//                cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
//
//                // カラムヘッダのボーダーを設定。
//                cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
//
//                // スタイルをセット
//                tablerow.setCellStyleAt(cellStyle, j);
//            }
//            // 作成した行をヘッダーに設定
//            columnHeader.addTableRow(tablerow);
//        }
//        // ヘッダーを返します。
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return columnHeader;
      return null;
    }

    /**
     * <p>[概 要] テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void updEPCContactListTable() {
      // IV-V1-2-1 削除開始
//        // 可視テーブル
//        final BaseTable viewTable;
//        // バッファテーブル
//        final BaseTable bufferTable;
//
//        // 表示テーブルが可視の場合
//        if (tableList.isVisible()) {
//            viewTable = tableList;
//            bufferTable = bufferTableList;
//        } else {
//            viewTable = bufferTableList;
//            bufferTable = tableList;
//        }
//
//        // CWK2-0018 MA 追加開始
//        // テーブルデータを初期化します。
//        bufferTable.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//        bufferTable.removeAllData();
//        checkBoxList.clear();
//
//        // 結合を外します。
//        // 明細部の結合です。
//        int startRow = 0;
//        int endRow = 0;
//        List dataList = dispDataList;
//
//        // ヘッダの行数だけスタート行数に加えます。
//        startRow = TABLE_COLUMN_HEDAER.length;
//
//        // スパンレンジ（セルの結合情報）をヘッダ以外の場合はセルの結合情報を削除します。
//        Collection con = bufferTable.getSpannedRanges();
//        if (con != null) {
//            Iterator itr = con.iterator();
//            while (itr.hasNext()) {
//                JCCellRange range = ( JCCellRange )itr.next();
//                if (range.start_row >= startRow) {
//                    bufferTable.removeSpannedRange(range);
//                }
//
//            }
//        }
//        // CWK2-0018 MA 追加終了
//
//        // メインデータのリストの数だけループ
//        int mainMaxSize = dispDataList.size();
//
//        if (MHH.isDebug()) {
//            MHH.debug("テーブルの論理行数[" + bufferTable.getNumRows() + "]");
//        }
//
//        // テーブルデータの取得です。
//        bufferTable.addTableRowGroups(showTableData());
//
//        if (MHH.isDebug()) {
//            MHH.debug("テーブルの論理行数[" + bufferTable.getNumRows() + "]");
//        }
//
//        // CWK2-0018 MA 削除開始
////        // 明細部の結合です。
////        int startRow = 0;
////        int endRow = 0;
////        List dataList = dispDataList;
////
////        // ヘッダの行数だけスタート行数に加えます。
////        startRow = TABLE_COLUMN_HEDAER.length;
////
////        // スパンレンジ（セルの結合情報）をヘッダ以外の場合はセルの結合情報を削除します。
////        Collection con = bufferTable.getSpannedRanges();
////        if (con != null) {
////            Iterator itr = con.iterator();
////            while (itr.hasNext()) {
////                JCCellRange range = ( JCCellRange )itr.next();
////                if (range.start_row >= startRow) {
////                    bufferTable.removeSpannedRange(range);
////                }
////
////            }
////        }
//        // CWK2-0018 MA 削除終了
//
//        // 行グループの件数分繰り返す
//        for (int i = 0; i < dataList.size(); i++) {
//            endRow = startRow + INCREMENT_GAP - 1;
//            // 結合を設定します。
//            bufferTable.addSpannedRange(new JCCellRange(startRow, 0, endRow, 0));
//            // スタート行数に行グループの行数を加えます。
//            startRow += bufferTable.getTableRowGroup(i).getGroupRowCount();
//        }
//
//        // AWTイベントディスパッチスレッドで非同期的に実行
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
//                viewTable.setVisible(false);
//                bufferTable.setVisible(true);
//            }
//        });
//
//        // 可視テーブルのカラムヘッダー以外の全行を削除
//        viewTable.removeAllData();
//        if (mainMaxSize > 0) {
//            // スクロールバーの位置を設定します。
//            bufferTable.getVertSB().setValue(sbVertValue);
//            bufferTable.getHorizSB().setValue(sbHorizValue);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 一覧テーブルをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void clearTable() {
      // IV-V1-2-1 削除開始
//        // 可視テーブル
//        final BaseTable viewTable;
//        // バッファテーブル
//        final BaseTable bufferTable;
//
//        // 表示テーブルが可視の場合
//        if (tableList.isVisible()) {
//            viewTable = tableList;
//            bufferTable = bufferTableList;
//        } else {
//            viewTable = bufferTableList;
//            bufferTable = tableList;
//        }
//        bufferTable.removeAllData();
//        viewTable.removeAllData();
//
//        checkBoxList.clear();
//        checkBoxKeyList.clear();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブルの詳細データを設定します。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル明細行のリストです。
     */
    private List showTableData() {
      // IV-V1-2-1 削除開始
//        // チェックボックスのリストを初期化します。
//        checkBoxList.clear();
//        checkBoxKeyList.clear();
//        // 退避データリストを初期化します。
//        selRenrakuKeyList.clear();
//        selDataList.clear();
//
//        // 連絡先KEYの退避
//        String bkrenKey = "";
//        // 表示タイプ
//        int idx = 0;
//        List dataList = dispDataList;
//
//        // メインデータのリストの数だけループ
//        int mainMaxSize = dataList.size();
//        ArrayList tableRows = new ArrayList(mainMaxSize);
//
//        if (dataList != null && dataList.size() > 0) {
//            if (MHH.isDebug()) {
//                MHH.debug("dataList =    " + dataList.size());
//            }
//            String renrakuKey = "";
//
//            for (int i = 0; i < dataList.size(); i++) {
//                // 連絡先情報マップ
//                Map wkMap = (Map) dataList.get(i);
//                renrakuKey = wkMap.get(EPCContactListResBO.RENRAKU_KEY).toString();
//                // 連絡先KEYが変わった場合、次の行となります。
//                if (!bkrenKey.equals(renrakuKey)) {
//                    // データの表示をします。
//                    if (i == 0) {
//                        // 連絡先情報を表示するタイプ（上のボーダーなし）
//                        idx = 0;
//                    } else {
//                        // 連絡先情報を表示するタイプ（上のボーダーあり）
//                        idx = 1;
//                    }
//                    bkrenKey = renrakuKey;
//                } else {
//                    // 連絡先情報を表示しないタイプ
//                    idx = 2;
//                }
//
//                // 詳細データをテーブルに表示します。
//                tableRows.add(getGroupRows(wkMap, idx));
//            }
//
//            // 線を引くため、空の行を作成します。
//            // カラム数を指定して、行のインスタンスを作成
//            BaseTableRow tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//            BaseTableRowGroup columnData = new BaseTableRowGroup(
//                    TABLE_COLUMN_SIZE, 1);
//            tablerow.setHeight(1);
//
//            for (int l = 0; l < TABLE_COLUMN_SIZE; l++) {
//                // セルスタイルを作成し以下設定する。
//                BaseCellStyle cellStyle = new BaseCellStyle();
//                int cellBorderSide = 0;
//                // 記事、連絡内容のカラム
//                if (l != 2 && l != 17) {
//                    cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_RIGHT;
//                }
//                // チェックボックスのカラム
//                if (l == 0) {
//                    cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_LEFT;
//                }
//                cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_BOTTOM;
//
//                // カラムのボーダーをセルスタイルに反映します。
//                cellStyle.setCellBorderSides(cellBorderSide);
//
//                cellStyle.setCellBorder(new JCCellBorder(
//                                    JCTableEnum.BORDER_PLAIN));
//                // セルの編集不可設定
//                cellStyle.setEditable(false);
//                tablerow.setCellStyleAt(cellStyle, l);
//            }
//            columnData.addTableRow(tablerow);
//            tableRows.add(columnData);
//        }
//        // テーブルのリストを返却します。
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return tableRows;
      return null;
    }

    /**
     * <p>[概 要] ヘッダ情報を画面に表示します。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void showHeadInfo() {
      // IV-V1-2-1 削除開始
//        // スリープ時間をセットします。
//        String strTime = (String) headerInfo
//                .get(SComContactHeaderGetResBO.TIMER);
//        if (strTime != null && strTime.length() > 0) {
//            sleepTime = Long.parseLong(strTime) * 1000;
//        }
//
//        // 画面間パラメータに対応基本IDを渡す。
//        if (headerInfo.containsKey(SComContactHeaderGetResBO.TAIOU_ID)) {
//            String paramTaiouId = (String) headerInfo.get(SComContactHeaderGetResBO.TAIOU_ID);
//            if (paramTaiouId != null && (new Long(paramTaiouId)).longValue() != NullValueConstants.LONG_NULL) {
//                paramCp.setTaiouId(new Long(paramTaiouId).longValue());
//            }
//        }
//        // 対応番号
//        textTaiouNo.setText((String)headerInfo.get(SComContactHeaderGetResBO.TAIOU_NO));
//
//        // エリア
//        textArea.setText((String)headerInfo.get(SComContactHeaderGetResBO.SITEN_NM));
//
//        // 資産管理会社（ビル）
//        textMngComp.setText((String)headerInfo.get(SComContactHeaderGetResBO.SISNKAI_NM));
//
//        // 県域
//        textPrereg.setText((String) headerInfo.get(SComContactHeaderGetResBO.EIGYO_NM));
//
//        // ビル名称
//        textBil.setText((String) headerInfo.get(SComContactHeaderGetResBO.BILL_TA_NM));
//
//        // ビル名称ツールチップ
//        textBil.setToolTipText((String) headerInfo.get(SComContactHeaderGetResBO.BILL_KNM));
//
//        // サービスセンタ
//        textServCnt.setText((String) headerInfo.get(SComContactHeaderGetResBO.SC_NM));
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param message メッセージ。
     */
    public void receiveMessage(ICsMessage[] message) {
      // IV-V1-2-1 削除開始
//        // CWK2-0018 MA 追加開始
//        try {
//        // CWK2-0018 MA 追加終了
//            // 全国端末の場合
//            if (isZenKoku) {
//                // CWK2-0182 SI4 追加開始
//                if (MHH.isDebug()) {
//                    MHH.debug("全国端末の場合");
//                }
//                // CWK2-0182 SI4 追加終了
//                resBOs = new EPCContactListResBO[2];
//                if (message[0] == null || message[1] == null) {
//                    return;
//                }
//                if (MESSAGE_ID.equals(message[0].getMessageId())
//                        && MESSAGE_ID.equals(message[1].getMessageId())) {
//                    resBOs[0] = (EPCContactListResBO) message[0];
//                    resBOs[1] = (EPCContactListResBO) message[1];
//                } else {
//                    return;
//                }
//
//                buttonController();
//
//                if (MHH.isDebug()) {
//                    MHH.debug("１回目のエラーコード：" + resBOs[0].isProcessResultNormal());
//                    MHH.debug("２回目のエラーコード：" + resBOs[1].isProcessResultNormal());
//                }
//                // エラーの場合
//                if (!resBOs[0].isProcessResultNormal() && !resBOs[1].isProcessResultNormal()) {
//                    // CWK2-0206 SI4 CWK2-0211 SI4 修正開始
////                    // 初期の場合は画面を閉じます。
////                    if (resBOs[0].getHeaderInfo() == null && resBOs[1].getHeaderInfo() == null) {
////                        return;
////                    }
//                    // 対応基本IDが存在しているが、ヘッダ情報が取得できていない場合
//                    if (DEL_TAIOU.equals(resBOs[0].getDialogMessageId())
//                            && paramCp.getOpcSbtCd() == reqs[0].getOpcSbtCd()
//                            || DEL_TAIOU.equals(resBOs[1].getDialogMessageId())
//                            && paramCp.getOpcSbtCd() == reqs[1].getOpcSbtCd()) {
//                        headDelFlg = true;
//                        return;
//                    }
//                    // CWK2-0206 SI4 CWK2-0211 SI4 修正終了
//                // どちらかが正常またはともに正常の場合
//                } else {
//                    // CWK2-0077 MA 追加開始
//                    // 画面表示データの初期化します。
//                    dispDataList = null;
//                    headerInfo = null;
//                    // CWK2-0077 MA 追加終了
//                    // CWK2-0206 SI4 CWK2-0211 SI4 修正開始
//                    // 対応基本IDが存在しているが、ヘッダ情報が取得できていない場合
//                    if (DEL_TAIOU.equals(resBOs[0].getDialogMessageId())
//                            && paramCp.getOpcSbtCd() == reqs[0].getOpcSbtCd()
//                            || DEL_TAIOU.equals(resBOs[1].getDialogMessageId())
//                            && paramCp.getOpcSbtCd() == reqs[1].getOpcSbtCd()) {
//                        headDelFlg = true;
//                        return;
//                    }
//                    // CWK2-0206 SI4 CWK2-0211 SI4 修正終了
//                    // ヘッダ情報をセットします。
//                    if (reqs[0].getIsSelHeader()) {
//                        headerInfo = resBOs[0].getHeaderInfo();
//                    } else if (reqs[1].getIsSelHeader()) {
//                        headerInfo = resBOs[1].getHeaderInfo();
//                    }
//                    // データをマージします。
//                    mergeDetailData();
//
//                    // 初期表示フラグ
//                    initFlg = false;
//                    // ヘッダ情報を表示します。
//                    showHeadInfo();
//
//                    // 明細行がある場合、明細行を表示します。
//                    if (!resBOs[0].getProcessResult().equals(EPCContactListResBO.RESULT_NO_LIST_DATA)
//                      || !resBOs[1].getProcessResult().equals(EPCContactListResBO.RESULT_NO_LIST_DATA)) {
//                        // テーブルの更新を行います。
//                        updEPCContactListTable();
//                    } else {
//                        clearTable();
//                    }
//                    // コンポーネントの初期化
//                    initializeComponent();
//                    // ボタン制御
//                    buttonController();
//                }
//                //CWK2-0077MA 追加開始
//                if (resBOs[0].isProcessResultNormal() && resBOs[1].isProcessResultNormal()) {
//                    // 画面の再表示フラグを解除します
//                    releaseDispLock();
//                    // 再表示ボタンを活性化
//                    getRefleshButton().setEnabled(true);
//                    // 自動再表示処理を起動します。
//                    doRefreshDisplay();
//                } else {
//                    // 片側で異常がある場合は、警告ダイアログが出力される為、タイマを終了する。
//                    // タイマーを終了させます。
//                    if (myTimer != null) {
//                        myTimer.cancel();
//                        myTimer = null;
//                    }
//                }
//                //CWK2-0077MA 追加終了
//
//            // 片OPCのみの場合
//            } else {
//                // CWK2-0182 SI4 追加開始
//                if (MHH.isDebug()) {
//                    MHH.debug("片OPCのみの場合");
//                }
//                // CWK2-0182 SI4 追加終了
//                resBOs = new EPCContactListResBO[1];
//
//                if (message[0] == null) {
//                    return;
//                }
//                if (MESSAGE_ID.equals(message[0].getMessageId())) {
//                    resBOs[0] = (EPCContactListResBO) message[0];
//                } else {
//                    return;
//                }
//
//                if (DEL_TAIOU.equals(resBOs[0].getDialogMessageId())) {
//                    headDelFlg = true;
//                    return;
//                }
//                if (resBOs[0].isProcessResultError()) {
//                    return;
//                }
//
//                // CWK2-0077 MA 追加開始
//                // 画面表示データの初期化します。
//                dispDataList = null;
//                headerInfo = null;
//                // CWK2-0077 MA 追加終了
//                buttonController();
//
//                // 全国端末以外の場合
//                headerInfo = resBOs[0].getHeaderInfo();
//                // データをマージします。
//                setDetailData();
//                // 初期表示フラグ
//                initFlg = false;
//                // ヘッダ情報を表示します。
//                showHeadInfo();
//                // 明細行がある場合、明細行を表示します。
//                if (!resBOs[0].getProcessResult().equals(EPCContactListResBO.RESULT_NO_LIST_DATA)) {
//                    // テーブルの更新を行います。
//                    updEPCContactListTable();
//                } else {
//                    clearTable();
//                }
//                // コンポーネントの初期化
//                initializeComponent();
//                // ボタン制御
//                buttonController();
//                //CWK2-0077MA 追加開始
//                // 画面の再表示フラグを解除します
//                releaseDispLock();
//                // 再表示ボタンを活性化
//                getRefleshButton().setEnabled(true);
//                // 自動再表示処理を起動します。
//                doRefreshDisplay();
//                //CWK2-0077MA 追加終了
//            }
//
//            //CWK2-0077MA 削除開始
//            //// 画面の再表示フラグを解除します
//            //releaseDispLock();
//            //// 再表示ボタンを活性化
//            //getRefleshButton().setEnabled(true);
//            //// 自動再表示処理を起動します。
//            //doRefreshDisplay();
//            //CWK2-0077MA 削除終了
//        // CWK2-0018 MA 追加開始
//        } catch (Exception e) {
//            setErrorMsgDlg(e);
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            systemErrorDialog = BaseDialog.createDialog(this,
//                    this.getTitle(),
//                    sdf.format(new Date()),
//                    DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_ERROR,
//                    SYSTEM_ERROR_DIALOG);
//            errorFlg = true;
//        }
//        // CWK2-0018 MA 追加終了
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ボタンの有効・無効の制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void buttonController() {
      // IV-V1-2-1 削除行
      // buttonController(0, false);
    }

    /**
     * <p>[概 要] ボタンの有効・無効の制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param idx ボタン選択
     * @param addOrDelFlg ボタン制御有効・無効フラグ
     */
    private void buttonController(int idx, boolean addOrDelFlg) {
      // IV-V1-2-1 削除開始
//        checkCount = 0;
//        // チェックボックスの件数をカウント
//        for (int i = 0; i < checkBoxList.size(); i++) {
//            BaseCheckBox checkBox = (BaseCheckBox) checkBoxList.get(i);
//            if (checkBox.isSelected()) {
//                checkCount++;
//            }
//        }
//
//        // １件のみの場合、チェックされているデータを特定します。
//        if (checkCount == 1) {
//            for (int i = 0; i < checkBoxList.size(); i++) {
//                BaseCheckBox checkBox = (BaseCheckBox) checkBoxList.get(i);
//                if (checkBox.isSelected()) {
//                    selCheckBoxIndex = i;
//                    break;
//                }
//            }
//        } else {
//            // チェックボックスが複数件または０件の場合
//            selCheckBoxIndex = -1;
//        }
//
//        if (checkCount == 1) {
//            // １件データが選択されていた場合
//            // 電話ボタンボタン活性化
//            getTelButton().setEnabled(true);
//            // FAXボタン活性化
//            getFaxButton().setEnabled(true);
//            // 電話ボタン、FAXボタン、メールボタン活性化
//            getMailButton().setEnabled(true);
//        } else if (checkCount > 1) {
//            // 複数件データが選択されていた場合
//            // メールボタン活性化
//            getMailButton().setEnabled(true);
//            // 電話ボタン非活性化
//            getTelButton().setEnabled(false);
//            // FAXボタン非活性化
//            getFaxButton().setEnabled(true);
//        } else if (checkCount < 1) {
//            // データが選択されていない場合
//            // メールボタン非活性化
//            getMailButton().setEnabled(false);
//            // 電話ボタン非活性化
//            getTelButton().setEnabled(false);
//            // FAXボタン非活性化
//            getFaxButton().setEnabled(false);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]表示情報をテーブルデータに加工します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param dataMap 詳細データ
     * @param idx 行番号
     * @return 詳細データ行
     */
    private BaseTableRowGroup getGroupRows(Map dataMap, int idx) {
      // IV-V1-2-1 削除開始
//        BaseTable bufferTable;
//        // 表示テーブルが可視の場合
//        if (tableList.isVisible()) {
//            bufferTable = bufferTableList;
//        } else {
//            bufferTable = tableList;
//        }
//
//        // セルスタイル
//        BaseCellStyle cellStyle;
//        BaseTableRowGroup columnData = null;
//        // ビルIDを取得します。
//        String billID = dataMap.get(EPCContactListResBO.BILL_ID).toString();
//        // ビル情報（停電）
//        Map billData = (Map) dataMap.get(billID);
//        // 連絡情報データ
//        Map renrakuData = (Map) dataMap.get(EPCContactListResBO.RENRAKU);
//        // 配信情報データ
//        Map haishinData = (Map) dataMap.get(EPCContactListResBO.HAISHIN);
//        // ビル情報を退避するためのマップです。
//        Map bkBillInfo = new HashMap();
//        bkBillInfo.put(EPCContactListResBO.BILL_ID, billID);
//
//        // 記事を取得します。
//        String[] strkiji = null;
//        String kiji = (String) dataMap.get(EPCContactListResBO.KIJI);
//        if (kiji != null && kiji.length() > 0) {
//            strkiji = StringSplitter.split(kiji, 40, NR);
//        }
//        int lenKiji = (strkiji == null) ? 0 : strkiji.length;
//
//        // CWK2-0221 SI4 修正開始
//        // 連絡内容を取得します。
////        String[] naiyo = null;
////        if (renrakuData != null && !renrakuData.isEmpty()) {
////            String renrakuNaiyo = (String) renrakuData.get(EPCContactListResBO.RENRAKU_NAIYO);
////            if (renrakuNaiyo != null && renrakuNaiyo.length() > 0) {
////                naiyo = StringSplitter.split(renrakuNaiyo, 40, NR);
////            }
////        }
//        String[] naiyo = null;
//        if (renrakuData != null && !renrakuData.isEmpty()) {
//            String renrakuNaiyo = (String) renrakuData.get(EPCContactListResBO.RENRAKU_NAIYO);
//            if (renrakuNaiyo != null && renrakuNaiyo.length() > 0) {
//                String[] temp = renrakuNaiyo.split("\n", -1);
//                List naiyoList = new ArrayList();
//                for (int i = 0; i < temp.length; i++) {
//                    String[] temp2 = StringSplitter.split(temp[i], 40);
//                    for (int j = 0; j < temp2.length; j++) {
//                        naiyoList.add(temp2[j]);
//                    }
//                }
//                naiyo = (String[]) naiyoList.toArray(new String[0]);
//            }
//        }
//        // CWK2-0221 SI4 修正終了
//        // 連絡内容の行数
//        int lenNaiyo = (naiyo == null) ? 0 : naiyo.length;
//
//        String key = dataMap.get(EPCContactListResBO.RENRAKU_KEY).toString()
//                        + dataMap.get(EPCContactListResBO.BILL_ID).toString();
//        // セルを拡張するか、縮小するかのフラグです。
//        boolean hiddenFlg = true;
//        if (hiddenCellFlgMap.containsKey(key)) {
//            // キーが存在するならばマップに格納されたフラグを設定
//            hiddenFlg = ((Boolean)hiddenCellFlgMap.get(key)).booleanValue();
//        } else {
//            // キーが存在しないならば縮小表示とする
//            hiddenFlg = true;
//        }
//        if (MHH.isDebug()) {
//            MHH.debug("[" + key + "]のレコードは" + (!hiddenFlg ? "拡張" : "縮小") + "表示します。");
//        }
//
//        // 表示できる行数を決めます。
//        int rowGroupSize = (lenNaiyo > INCREMENT_GAP) ? lenNaiyo : INCREMENT_GAP;
//
//        // 詳細データ行を生成します。
//        columnData = new BaseTableRowGroup(TABLE_COLUMN_SIZE, rowGroupSize);
//
//        // １行目を生成します。
//        BaseTableRow tablerow1 = new BaseTableRow(TABLE_COLUMN_SIZE);
//        // 高さを決定
//        tablerow1.setHeight(ROW_HEIGHT);
//        // ２行目を生成します。
//        BaseTableRow tablerow2 = new BaseTableRow(TABLE_COLUMN_SIZE);
//        // 高さを決定
//        tablerow2.setHeight(ROW_HEIGHT);
//        // ３行目を生成します。
//        BaseTableRow tablerow3 = new BaseTableRow(TABLE_COLUMN_SIZE);
//        // 高さを決定
//        tablerow3.setHeight(ROW_HEIGHT);
//
//        if (idx == 0 || idx == 1) {
//            // チェックボックスを作成
//            final BaseCheckBox checkBox = new BaseCheckBox();
//
//            // チェックボックスを非選択状態に設定
//            checkBox.setSelected(false);
//            // チェックボックスを透明化に設定
//            checkBox.setOpaque(false);
//            final int checkIdx = idx;
//
//            // サイズを設定
//            checkBox.setSize(20, 15);
//
//            // チェックボックスにアクションを追加
//            checkBox.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // ボタン制御を行う
//                    buttonController(checkIdx, checkBox.isSelected());
//                }
//            });
//
//            // チェックボックスのリストに格納
//            checkBoxList.add(checkBox);
//            checkBoxKeyList.add(dataMap.get(EPCContactListResBO.RENRAKU_KEY).toString());
//
//            // 前回一覧表示されていたときにチェックされていたレコードならば、チェックする
//            String thisRecordKey = dataMap.get(EPCContactListResBO.RENRAKU_KEY).toString();
//            for (int keyCnt = 0; keyCnt < checkedRecordKeys.size(); keyCnt++) {
//                String checkKey = checkedRecordKeys.get(keyCnt).toString();
//                if (thisRecordKey.equals(checkKey)) {
//                    checkBox.setSelected(true);
//                    break;
//                }
//            }
//
//            // チェックボックスをアイテムに設置
//            tablerow1.setValueAt(checkBox, 0);
//
//            // イベントディスパッチ用のアイテムを生成
//            eventDispatcher = new ActionDispatcher(checkBox);
//
//            // 連絡先をセットします。
//            tablerow1.setValueAt(SComFomatter.n2FullDisp(dataMap.get(EPCContactListResBO.KAISYA_NM)), 1);
//            tablerow2.setValueAt(SComFomatter.n2FullDisp(dataMap.get(EPCContactListResBO.RENRAKU_NM)), 1);
//            tablerow3.setValueAt(SComFomatter.n2FullDisp(dataMap.get(EPCContactListResBO.TANTO_NM)), 1);
//
//            if (kiji != null) {
//                if (lenKiji > 0) {
//                    tablerow1.setValueAt(strkiji[0], 2);
//                }
//                if (lenKiji > 1) {
//                    tablerow2.setValueAt(strkiji[1], 2);
//                }
//                if (lenKiji > 2) {
//                    tablerow3.setValueAt(strkiji[2], 2);
//                }
//            } else {
//                tablerow1.setValueAt(SComFomatter.n2FullDisp(null), 2);
//            }
//
//            // 連絡先キーを退避します。
//            String renrakuKey = dataMap.get(EPCContactListResBO.RENRAKU_KEY).toString();
//            selRenrakuKeyList.add(renrakuKey);
//            bkBillInfo.put(EPCContactListResBO.RENRAKU_KEY, renrakuKey);
//        }
//
//        // 連絡内容の▼ボタン
//        if (lenNaiyo > INCREMENT_GAP) {
//            String hiddenBtnText = hiddenFlg ? SComTableRowGroupActionListener.OPEN_UP_TEXT
//                    : SComTableRowGroupActionListener.NARROW_DOWN_TEXT;
//            // 全詳細行非表示ボタンを生成
//            BaseButton buttonAllHidden = new BaseButton(hiddenBtnText);
//            buttonAllHidden.setBorder(BorderFactory.createEmptyBorder());
//            buttonAllHidden.setOpaque(false);
//            // 全詳細行非表示ボタンのアクションを追加
//            // ボタンのアクションを追加
//            buttonAllHidden
//                    .addActionListener(new HiddenButtonActionListener(
//                            columnData, buttonAllHidden, INCREMENT_GAP,
//                            bufferTable, 3, 18, false, key));
//
//            // 全詳細行非表示ボタンのサイズを設定
//            buttonAllHidden.setSize(26, 19);
//            // ボタンをアイテムに設置
//            tablerow1.setValueAt(buttonAllHidden, 18);
//        }
//
//        // 情報連絡情報をセットします。
//        // 対応IDです。
//        String taiouId = null;
//        if (renrakuData != null) {
//            // 連絡相手名
//            tablerow1.setValueAt(renrakuData
//                    .get(SComFomatter.n2FullDisp(EPCContactListResBO.RENRAKU_AITE_NM)), 15);
//
//            // 連絡結果、連絡日時
//            String keka = (String) renrakuData
//                    .get(EPCContactListResBO.RENRAKU_KEKA_NM);
//            String ngyoyin = (String) renrakuData
//                    .get(EPCContactListResBO.NG_YOUIN_NM);
//            if (ngyoyin != null && ngyoyin.length() > 0) {
//                if (keka != null && keka.length() > 0) {
//                    keka = keka + "：" + ngyoyin;
//                }
//            }
//            tablerow1.setValueAt(SComFomatter.n2FullDisp(keka), 14);
//
//            if (renrakuData
//                    .get(EPCContactListResBO.RENRAKU_DT) != null) {
//                String dt1 = convTimeStamp(renrakuData
//                        .get(EPCContactListResBO.RENRAKU_DT));
//                tablerow1.setValueAt(dt1.substring(0, 10), 13);
//                tablerow2.setValueAt(dt1.substring(11), 13);
//            } else {
//                tablerow1.setValueAt(SComFomatter.n2HalfDisp(null), 13);
//            }
//
//            // 停電原因
//            tablerow1.setValueAt(SComFomatter.n2FullDisp(renrakuData
//                    .get(EPCContactListResBO.TIDEN_GEIN)), 16);
//            // 退避のため、対応IDを取得します。
//            if (renrakuData.get(EPCContactListResBO.TAIOU_ID) != null) {
//                taiouId = renrakuData.get(EPCContactListResBO.TAIOU_ID).toString();
//            }
//        } else {
//            tablerow1.setValueAt(SComFomatter.n2FullDisp(null), 15);
//            tablerow1.setValueAt(SComFomatter.n2FullDisp(null), 14);
//            tablerow1.setValueAt(SComFomatter.n2FullDisp(null), 13);
//            tablerow1.setValueAt(SComFomatter.n2FullDisp(null), 16);
//        }
//
//        // 情報配信情報をセットします。
//        if (haishinData != null) {
//            // 配信結果、配信日時
//            if (haishinData.get(EPCContactListResBO.RENRAKU_DT) != null) {
//                String dt2 = convTimeStamp(haishinData.get(EPCContactListResBO.RENRAKU_DT));
//                tablerow1.setValueAt(dt2.substring(0, 10), 19);
//                tablerow2.setValueAt(dt2.substring(11), 19);
//            } else {
//                tablerow1.setValueAt(SComFomatter.n2HalfDisp(null), 19);
//            }
//
//            String keka = (String) haishinData.get(EPCContactListResBO.RENRAKU_KEKA_NM);
//            String ngyoyin = (String) haishinData.get(EPCContactListResBO.NG_YOUIN_NM);
//            if (ngyoyin != null && ngyoyin.length() > 0) {
//                if (keka != null && keka.length() > 0) {
//                    keka = keka + "：" + ngyoyin;
//                }
//            }
//            tablerow1.setValueAt(SComFomatter.n2FullDisp(keka), 21);
//
//            // 配信手段
//            tablerow1.setValueAt(SComFomatter.n2FullDisp(haishinData
//                    .get(EPCContactListResBO.SOSHIN_NM)), 20);
//
//            tablerow2.setValueAt(SComFomatter.n2FullDisp(haishinData
//                    .get(EPCContactListResBO.AUTO_KBN_NM)), 20);
//
//            // 退避のため、対応IDを取得します。
//            if (haishinData.get(EPCContactListResBO.TAIOU_ID) != null
//                    && (taiouId == null || taiouId.length() <= 0)) {
//                taiouId = haishinData.get(EPCContactListResBO.TAIOU_ID).toString();
//            }
//        } else {
//            tablerow1.setValueAt(SComFomatter.n2FullDisp(null), 19);
//            tablerow1.setValueAt(SComFomatter.n2FullDisp(null), 21);
//            tablerow1.setValueAt(SComFomatter.n2FullDisp(null), 20);
//            tablerow2.setValueAt(SComFomatter.n2FullDisp(null), 20);
//        }
//
//        // 受電引込１情報をセットします。
//        tablerow1.setValueAt(SComFomatter.n2FullDisp(dataMap.get(
//                EPCContactListResBO.DKYKSBT_NM1)), 7);
//
//        // CWK2-0069 FC 修正開始
////        tablerow2.setValueAt(SComFomatter.n2FullDisp(dataMap.get(
////                EPCContactListResBO.KEIDENRYOKU1)), 7);
//        if (dataMap.get(EPCContactListResBO.KEIDENRYOKU1) != null) {
//
//            tablerow2.setValueAt(
//                  dataMap.get(EPCContactListResBO.KEIDENRYOKU1).toString()
//                  + LC_HALF_SPACE
//                  + LC_ELEC_POW, 7);
//        } else {
//            tablerow2.setValueAt(dataMap.get(
//                    EPCContactListResBO.KEIDENRYOKU1), 7);
//        }
//
//        if (dataMap.get(EPCContactListResBO.HIKIDENATU1) != null) {
////            tablerow3.setValueAt(dataMap.get(
////                    EPCContactListResBO.HIKIDENATU1).toString(), 7);
//            tablerow3.setValueAt(
//                  dataMap.get(EPCContactListResBO.HIKIDENATU1).toString()
//                  + LC_HALF_SPACE
//                  + LC_VOLT, 7);
//        }
//        // CWK2-0069 FC 修正終了
//        tablerow1.setValueAt(SComFomatter.n2FullDisp(dataMap.get(
//                EPCContactListResBO.HENDEN_NM1)), 8);
//
//        if (dataMap.get(EPCContactListResBO.KANSEN1) != null) {
//            tablerow2.setValueAt(dataMap
//                    .get(EPCContactListResBO.KANSEN1).toString(), 8);
//        }
//        if (dataMap.get(EPCContactListResBO.HIKIKOMI_NO1) != null) {
//            tablerow3.setValueAt(dataMap.get(
//                    EPCContactListResBO.HIKIKOMI_NO1).toString(), 8);
//        }
//
//        // お客様番号
//        if (dataMap.get(EPCContactListResBO.CUSTOMER_NO1) != null) {
//            String custno = dataMap
//                    .get(EPCContactListResBO.CUSTOMER_NO1).toString();
//            // 指定バイトで改行
//            String[] clmnData = StringSplitter.split(custno, 10);
//            if (clmnData.length == 4) {
//                tablerow1.setValueAt(clmnData[0], 9);
//                tablerow2.setValueAt(clmnData[1], 9);
//                tablerow3.setValueAt(clmnData[2] + clmnData[3], 9);
//            } else if (clmnData.length == 3) {
//                tablerow1.setValueAt(clmnData[0], 9);
//                tablerow2.setValueAt(clmnData[1], 9);
//                tablerow3.setValueAt(clmnData[2], 9);
//            } else if (clmnData.length == 2) {
//                tablerow1.setValueAt(clmnData[0], 9);
//                tablerow2.setValueAt(clmnData[1], 9);
//            } else {
//                tablerow1.setValueAt(clmnData[0], 9);
//            }
//        } else {
//            tablerow1.setValueAt(SComFomatter.n2HalfDisp(null), 9);
//        }
//
//        // 受電引込２情報をセットします。
//        tablerow1.setValueAt(SComFomatter.n2FullDisp(dataMap.get(
//                EPCContactListResBO.DKYKSBT_NM2)), 10);
//        // CWK2-0069 FC 修正開始
//        if (dataMap.get(EPCContactListResBO.KEIDENRYOKU2) != null) {
////            tablerow2.setValueAt(dataMap.get(
////                    EPCContactListResBO.KEIDENRYOKU2).toString(), 10);
//            tablerow2.setValueAt(
//                    dataMap.get(EPCContactListResBO.KEIDENRYOKU2).toString()
//                    + LC_HALF_SPACE
//                    + LC_ELEC_POW, 10);
//        }
//        if (dataMap.get(EPCContactListResBO.HIKIDENATU2) != null) {
////            tablerow3.setValueAt(dataMap.get(
////                    EPCContactListResBO.HIKIDENATU2).toString(), 10);
//            tablerow3.setValueAt(
//                    dataMap.get(EPCContactListResBO.HIKIDENATU2).toString()
//                    + LC_HALF_SPACE
//                    + LC_VOLT, 10);
//        }
//        // CWK2-0069 FC 修正開始
//        tablerow1.setValueAt(SComFomatter.n2FullDisp(dataMap.get(
//                EPCContactListResBO.HENDEN_NM2)), 11);
//        if (dataMap.get(EPCContactListResBO.KANSEN2) != null) {
//            tablerow2.setValueAt(dataMap
//                    .get(EPCContactListResBO.KANSEN2).toString(), 11);
//        }
//        if (dataMap.get(EPCContactListResBO.HIKIKOMI_NO2) != null) {
//            tablerow3.setValueAt(dataMap.get(
//                    EPCContactListResBO.HIKIKOMI_NO2).toString(), 11);
//        }
//
//        // お客様番号
//        if (dataMap.get(EPCContactListResBO.CUSTOMER_NO2) != null) {
//            String custno = dataMap
//                    .get(EPCContactListResBO.CUSTOMER_NO2).toString();
//            // 指定バイトで改行
//            String[] clmnData = StringSplitter.split(custno, 10);
//            if (clmnData.length == 4) {
//                tablerow1.setValueAt(clmnData[0], 12);
//                tablerow2.setValueAt(clmnData[1], 12);
//                tablerow3.setValueAt(clmnData[2] + clmnData[3], 12);
//            } else if (clmnData.length == 3) {
//                tablerow1.setValueAt(clmnData[0], 12);
//                tablerow2.setValueAt(clmnData[1], 12);
//                tablerow3.setValueAt(clmnData[2], 12);
//            } else if (clmnData.length == 2) {
//                tablerow1.setValueAt(clmnData[0], 12);
//                tablerow2.setValueAt(clmnData[1], 12);
//            } else {
//                tablerow1.setValueAt(clmnData[0], 12);
//            }
//        } else {
//            tablerow1.setValueAt(SComFomatter.n2HalfDisp(null), 12);
//        }
//
//        // ビル情報をセットします。
//        if (billData != null) {
//            // 県域、サービスセンタ
//            tablerow1.setValueAt(SComFomatter.n2FullDisp(billData
//                    .get(EPCContactListResBO.EIGYO_NM)), 4);
//
//            tablerow2.setValueAt(SComFomatter.n2FullDisp(billData
//                    .get(EPCContactListResBO.SC_NM)), 4);
//
//            // ビル
//            String billknm = (String) billData
//                    .get(EPCContactListResBO.BILL_KNM);
//            String billnm = (String) billData
//                    .get(EPCContactListResBO.BILL_NM);
//            String billRnm = (String) billData
//                    .get(EPCContactListResBO.BLRANK_NM);
//
//            int billRcd = 0;
//            if (billData.get(EPCContactListResBO.BLRANK_CD) != null) {
//                billRcd = ((Integer) billData
//                        .get(EPCContactListResBO.BLRANK_CD)).intValue();
//            }
//            // ビル名称
//            if (billnm != null && billnm.length() > 0) {
//                if (billRcd < 2 && billRnm != null) {
//                    billnm = billRnm + billnm;
//                }
//            } else {
//                billnm = "";
//            }
//            // ビル名称退避
//            bkBillInfo.put(EPCContactListResBO.BILL_NM, billnm);
//
//            // 警報ID退避
//            String keihoId = null;
//            if (billData.get(EPCContactListResBO.KEIHO_ID) != null) {
//                keihoId = billData.get(EPCContactListResBO.KEIHO_ID).toString();
//            }
//            bkBillInfo.put(EPCContactListResBO.KEIHO_ID, keihoId);
//
//            // 対応IDを退避します。
//            if (billData.get(EPCContactListResBO.TAIOU_ID) != null) {
//                taiouId = billData.get(EPCContactListResBO.TAIOU_ID).toString();
//            }
//            bkBillInfo.put(EPCContactListResBO.TAIOU_ID, taiouId);
//
//            // ビル仮称名
//            if (billknm != null && billknm.length() > 0) {
//                columnData.addToolTipText(2, 4, ClientUtil.TOOL_TIP_HEAD_TEXT
//                        + billknm + ClientUtil.TOOL_TIP_FOOT_TEXT);
//            }
//            tablerow3.setValueAt(SComFomatter.n2FullDisp(billnm), 4);
//
//            //CWK2-0343PT 追加開始
//            //// 停電発生日時、停電復旧日時
//            //String dt2 = (String) billData.get(EPCContactListResBO.HATU_DT);
//            //int dtflg = 0;
//            //if (billData.get(EPCContactListResBO.KEIHODT_SBT) != null) {
//            //    dtflg = ((Integer) billData
//            //            .get(EPCContactListResBO.KEIHODT_SBT)).intValue();
//            //}
//            //
//            //// 警報日時識別が0の場合、括弧をつけます。
//            //String leftKk = "";
//            //String rigtKk = "";
//            //if (dtflg == KeihoDtSbtFlgConstants.INIT_INFO) {
//            //    leftKk = "(";
//            //    rigtKk = ")";
//            //}
//            //if (dt2 != null && dt2.length() > 0) {
//            //    tablerow1.setValueAt(leftKk + dt2.substring(0, 10) + rigtKk, 5);
//            //    tablerow2.setValueAt(leftKk + dt2.substring(11) + rigtKk, 5);
//            //} else {
//            //    tablerow1.setValueAt(SComFomatter.n2FullDisp(null), 5);
//            //    tablerow2.setValueAt(SComFomatter.n2FullDisp(null), 5);
//            //}
//            //
//            //dt2 = (String) billData.get(EPCContactListResBO.HUKU_DT);
//            //
//            //if (dt2 != null && dt2.length() > 0) {
//            //    tablerow1.setValueAt(
//            //            leftKk + dt2.substring(0, 10) + rigtKk, 6);
//            //    tablerow2
//            //            .setValueAt(leftKk + dt2.substring(11) + rigtKk, 6);
//            //} else {
//            //    tablerow1.setValueAt(SComFomatter.n2FullDisp(null), 6);
//            //    tablerow2.setValueAt(SComFomatter.n2FullDisp(null), 6);
//            //}
//            // v2_2-18 変更開始
//            // 停電発生日時、停電復旧日時
//            String hatuDt = (String)billData.get(EPCContactListResBO.SAI_HAT_DAT);
//            //String hatuDt = (String)billData.get(EPCContactListResBO.HATU_DT);
//            String hukuDt = (String)billData.get(EPCContactListResBO.SAI_FUK_DAT);
//            //String hukuDt = (String)billData.get(EPCContactListResBO.HUKU_DT);
//            // v2_2-18 変更終了
//            int hatuDtFlg = KeihoDtSbtFlgConstants.INIT_INFO;
//            int hukuDtFlg = KeihoDtSbtFlgConstants.INIT_INFO;
//            String leftKk = "(";
//            String rigtKk = ")";
//
//            // 発生日時＋警報発生日時識別
//            if (hatuDt != null && hatuDt.length() > 0) {
//                // v2_2-18 変更開始
//                if (billData.get(EPCContactListResBO.SAI_HAT_DAT_SBT) != null) {
//                    hatuDtFlg = ((Integer) billData.get(EPCContactListResBO.SAI_HAT_DAT_SBT)).intValue();
//                }
//                //if (billData.get(EPCContactListResBO.KEIHODT_HA_SBT) != null) {
//                    //hatuDtFlg = ((Integer) billData.get(EPCContactListResBO.KEIHODT_HA_SBT)).intValue();
//                //}
//                // v2_2-18 変更終了
//                if (hatuDtFlg == KeihoDtSbtFlgConstants.INIT_INFO) {
//                    // 警報日時識別が0の場合、括弧をつけます。
//                    tablerow1.setValueAt(leftKk + hatuDt.substring(0, 10) + rigtKk, 5);
//                    tablerow2.setValueAt(leftKk + hatuDt.substring(11) + rigtKk, 5);
//                } else {
//                    // 警報日時識別が0以外の場合、括弧をつけません。
//                    tablerow1.setValueAt(hatuDt.substring(0, 10), 5);
//                    tablerow2.setValueAt(hatuDt.substring(11), 5);
//                }
//            } else {
//                tablerow1.setValueAt(SComFomatter.n2FullDisp(null), 5);
//                tablerow2.setValueAt(SComFomatter.n2FullDisp(null), 5);
//            }
//
//            // 復旧日時＋警報復旧日時識別
//            if (hukuDt != null && hukuDt.length() > 0) {
//                // v2_2-18 変更開始
//                if (billData.get(EPCContactListResBO.SAI_FUK_DAT_SBT) != null) {
//                    hukuDtFlg = ((Integer) billData.get(EPCContactListResBO.SAI_FUK_DAT_SBT)).intValue();
//                }
//                //if (billData.get(EPCContactListResBO.KEIHODT_FU_SBT) != null) {
//                    //hukuDtFlg = ((Integer) billData.get(EPCContactListResBO.KEIHODT_FU_SBT)).intValue();
//                //}
//                // v2_2-18 変更終了
//                if (hukuDtFlg == KeihoDtSbtFlgConstants.INIT_INFO) {
//                    // 警報日時識別が0の場合、括弧をつけます。
//                    tablerow1.setValueAt(leftKk + hukuDt.substring(0, 10) + rigtKk, 6);
//                    tablerow2.setValueAt(leftKk + hukuDt.substring(11) + rigtKk, 6);
//                } else {
//                    // 警報日時識別が0以外の場合、括弧をつけません。
//                    tablerow1.setValueAt(hukuDt.substring(0, 10), 6);
//                    tablerow2.setValueAt(hukuDt.substring(11), 6);
//                }
//            } else {
//                tablerow1.setValueAt(SComFomatter.n2FullDisp(null), 6);
//                tablerow2.setValueAt(SComFomatter.n2FullDisp(null), 6);
//            }
//            //CWK2-0343PT 追加終了
//        }
//
//        // 連絡内容
//        if (naiyo != null) {
//            if (lenNaiyo > 0) {
//                tablerow1.setValueAt(naiyo[0], 17);
//            }
//            if (lenNaiyo > 1) {
//                tablerow2.setValueAt(naiyo[1], 17);
//            }
//            if (lenNaiyo > 2) {
//                tablerow3.setValueAt(naiyo[2], 17);
//            }
//        } else {
//            tablerow1.setValueAt(SComFomatter.n2FullDisp(null), 17);
//        }
//
//        // チェックボックス表示部分の設定
//        if (idx > 1) {
//            // １列目空白でセットします。
//            tablerow1.setValueAt(eventDispatcher, 0);
//        }
//        tablerow2.setValueAt(eventDispatcher, 0);
//        tablerow3.setValueAt(eventDispatcher, 0);
//
//        // １行目のスタイルをセットします。
//        for (int n = 0; n < TABLE_COLUMN_SIZE; n++) {
//
//            // 上のボーダーあるかどうか
//            cellStyle = getDataRowStyle(n, idx, false);
//
//            // スタイルをセット
//            tablerow1.setCellStyleAt(cellStyle, n);
//        }
//
//        // ２行目のスタイルをセットします。
//        for (int n = 0; n < TABLE_COLUMN_SIZE; n++) {
//            if (n == 0 && (idx == 0 || idx == 1)) {
//                // 選択チェックボックスだけ編集可能
//                cellStyle = getDataRowStyle(n, 0, true);
//            } else {
//                cellStyle = getDataRowStyle(n, 0, false);
//            }
//            // スタイルをセット
//            tablerow2.setCellStyleAt(cellStyle, n);
//        }
//
//        // ３行目のスタイルをセットします。
//        for (int n = 0; n < TABLE_COLUMN_SIZE; n++) {
//            // スタイルをセット
//            if (rowGroupSize == 3) {
//                cellStyle = getDataRowStyle(n, 0, false);
//            } else {
//                cellStyle = getDataRowStyle(n, 0, false);
//            }
//            tablerow3.setCellStyleAt(cellStyle, n);
//        }
//        // １～３行目をグループに追加します。
//        columnData.addTableRow(tablerow1);
//        columnData.addTableRow(tablerow2);
//        columnData.addTableRow(tablerow3);
//
//        if (idx == 0 || idx == 1) {
//            // 記事が３行以上の場合
//            if (lenKiji > INCREMENT_GAP || lenNaiyo > INCREMENT_GAP) {
//
//                int maxrow = 0;
//                // 記事と連絡内容（1件目のビル対応情報）を連動させる
//                if (lenKiji > lenNaiyo) {
//                    maxrow = lenKiji;
//                } else {
//                    maxrow = lenNaiyo;
//                }
//
//                for (int len = INCREMENT_GAP; len < maxrow; len++) {
//                    BaseTableRow tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//
//                    tablerow.setHidden(hiddenFlg);
//                    bufferTable.setRowHidden(3, hiddenFlg);
//                    bufferTable.setRowHidden(18, hiddenFlg);
//
//                    if (lenKiji > 0 && len < lenKiji) {
//                        tablerow.setValueAt(strkiji[len], 2);
//                    } else {
//                        tablerow.setValueAt("", 2);
//                    }
//                    if (len > 0 && len < lenNaiyo) {
//                        tablerow.setValueAt(naiyo[len], 17);
//                    } else {
//                        tablerow.setValueAt("", 17);
//                    }
//
//                    // スタイルをセットします。
//                    for (int n = 0; n < TABLE_COLUMN_SIZE; n++) {
//                        if (len == rowGroupSize - 1) {
//                            cellStyle = getDataRowStyle(n, 0, false);
//                        } else {
//                            cellStyle = getDataRowStyle(n, 0, false);
//                        }
//                        // スタイルをセット
//                        tablerow.setCellStyleAt(cellStyle, n);
//                    }
//                    tablerow.setValueAt(eventDispatcher, 0);
//                    columnData.addTableRow(tablerow);
//                }
//            }
//        }
//
//        if (idx == 2) {
//            // 連絡内容が３行以上の場合
//            if (lenNaiyo > INCREMENT_GAP) {
//                for (int len = INCREMENT_GAP; len < lenNaiyo; len++) {
//                    BaseTableRow tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//                    tablerow.setHidden(hiddenFlg);
//                    bufferTable.setRowHidden(18, hiddenFlg);
//
//                    tablerow.setValueAt(naiyo[len], 17);
//
//                    // スタイルをセットします。
//                    for (int n = 0; n < TABLE_COLUMN_SIZE; n++) {
//                        if (len == rowGroupSize - 1) {
//                            cellStyle = getDataRowStyle(n, 0, false);
//                        } else {
//                            cellStyle = getDataRowStyle(n, 0, false);
//                        }
//                        // スタイルをセット
//                        tablerow.setCellStyleAt(cellStyle, n);
//                    }
//                    tablerow.setValueAt(eventDispatcher, 0);
//                    columnData.addTableRow(tablerow);
//                }
//            }
//        }
//
//        // ビルの対応情報をリストに追加します。
//        selDataList.add(bkBillInfo);
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return columnData;
      return null;
    }

    /**
     * <p>[概 要] セルスタイルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clumNo カラム番号
     * @param style 表示タイプ
     * @param editable 編集可能か
     * @return セルスタイル
     */
    private BaseCellStyle getDataRowStyle(int clumNo, int style, boolean editable) {
      // IV-V1-2-1 削除開始
//        // セルスタイル
//        BaseCellStyle cellStyle = new BaseCellStyle();
//
//        // カラムのボーダー設定変数
//        int cellBorderSide = 0;
//
//        // 左右のボーダー
//        if (clumNo != 17) {
//            cellBorderSide = cellBorderSide
//                    | JCTableEnum.BORDERSIDE_RIGHT;
//        }
//        if (clumNo != 18) {
//            cellBorderSide = cellBorderSide
//            | JCTableEnum.BORDERSIDE_LEFT;
//        }
//
//        // 上下のボーダーをセットします。
//        if (style == 1) {
//            // 上のボーダーがあり（全てのセル対象）
//            cellBorderSide = cellBorderSide
//            | JCTableEnum.BORDERSIDE_TOP;
//        } else if (style == 2) {
//            // 上のボーダーがあり（連絡先のセル対象外）
//            if (clumNo > 3) {
//                cellBorderSide = cellBorderSide
//                        | JCTableEnum.BORDERSIDE_TOP;
//            }
//        } else if (style == 3) {
//            cellBorderSide = cellBorderSide
//            | JCTableEnum.BORDERSIDE_BOTTOM;
//        } else if (style == 4) {
//            // したのボーダーがあり（連絡先のセル対象外）
//            if (clumNo > 3) {
//                cellBorderSide = cellBorderSide
//                        | JCTableEnum.BORDERSIDE_BOTTOM;
//            }
//        }
//
//        // カラムのボーダーをセルスタイルに反映します。
//        cellStyle.setCellBorderSides(cellBorderSide);
//        // セルの編集可不可設定
//        cellStyle.setEditable(editable);
//        // 垂直位置を中央に設定
//        cellStyle.setVerticalAlignment(BaseLabel.CENTER);
//        // 水平位置の指定
//        if (clumNo == 0) {
//            // 選択が水平位置を中央揃え
//            cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
//        } else {
//            // その他は左揃え
//            cellStyle.setHorizontalAlignment(BaseLabel.LEFT);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return cellStyle;
      return null;
    }

    /**
     * <p>[概 要] リフレッシュ機能を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void doRefreshDisplay() {
      // IV-V1-2-1 削除開始
//        // リフレッシュ機能を開始します。
//        if (myTimer == null) {
//            myTimer = new Timer(true);
//        }
//
//        refreshDisp = new TimerTask() {
//            public void run() {
//                execKbn = EXEC_KBN_TIMER;
//                // 再表示ボタンを制御
//                getRefleshButton().setEnabled(!getInitData());
//            }
//        };
//
//        myTimer.schedule(refreshDisp, sleepTime);
     // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] すぐにリフレッシュを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履歴]CWK2-0176SI4対応により削除。</p>
     */
//    public void reflesh() {
//        // リフレッシュ機能を開始します。
//        if (myTimer == null) {
//            myTimer = new Timer(true);
//        }
//
//        refreshDisp = new TimerTask() {
//            public void run() {
//                execKbn = EXEC_KBN_TIMER;
//                // 再表示ボタンを制御
//                getRefleshButton().setEnabled(!getInitData());
//            }
//        };
//
//        myTimer.schedule(refreshDisp, 0);
//    }

    /**
     * <p>[概 要] 東OPCと西OPCから取得した詳細データをマージします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void mergeDetailData() {
      // IV-V1-2-1 削除開始
//        // ワークリスト
//        List wkList = new ArrayList();
//        // CWK2-0182 SI4 追加開始
//        List wkList1 = new ArrayList();
//        // CWK2-0182 SI4 追加終了
//        // ワークマップ
//        Map wkMap = null;
//        // 画面表示データリスト
//        dispDataList = new ArrayList();
//        // ソート実行フラグ
//        boolean sortFlg = true;
//        // 指定ビル情報格納レコード
//        Map selectBillRecord = null;
//
//        if (MHH.isDebug()) {
//            MHH.debug("全国端末の処理です。");
//        }
//
//        /*
//         * 指定ビルの情報があるかどうか
//         */
//        if (resBOs[0] != null && resBOs[0].getBillInfo() != null) {
//            wkMap = resBOs[0].getBillInfo();
//            wkMap.put(OPSSBT_CD, String.valueOf(clientOpcKbn));
//            selectBillRecord = wkMap;
//        } else if (resBOs[1] != null && resBOs[1].getBillInfo() != null) {
//            wkMap = resBOs[1].getBillInfo();
//            wkMap.put(OPSSBT_CD, String.valueOf(getInvOpcSbtCd(clientOpcKbn)));
//            selectBillRecord = wkMap;
//        }
//
//        // 1回目に取得したOPCのデータ
//        if (resBOs[0] != null && resBOs[0].getResult() != null) {
//            if (resBOs[0].getResult().size() > 0) {
//                for (int i = 0; i < resBOs[0].getResult().size(); i++) {
//                    wkMap = (Map) resBOs[0].getResult().get(i);
//                    wkMap.put(OPSSBT_CD, String.valueOf(clientOpcKbn));
//                    wkList.add(wkMap);
//                }
//            }
//        } else {
//            sortFlg = false;
//        }
//
//        // 2回目に取得したOPCのデータ
//        if (resBOs[1] != null && resBOs[1].getResult() != null) {
//            if (resBOs[1].getResult().size() > 0) {
//                for (int i = 0; i < resBOs[1].getResult().size(); i++) {
//                    wkMap = (Map) resBOs[1].getResult().get(i);
//                    wkMap.put(OPSSBT_CD, String.valueOf(getInvOpcSbtCd(clientOpcKbn)));
//                    wkList.add(wkMap);
//                }
//            }
//        } else {
//            sortFlg = false;
//        }
//
//        /*
//         * 東西のデータをソートする。
//         */
//        if (wkList != null && wkList.size() > 0 && sortFlg) {
//            // ソートオブジェクトを作成する
//            SortUtil sort = new SortUtil();
//            // 最優先するキーを指定する。（連絡先キー）
//            // CWK2-0182 SI4 追加開始
//            //sort.addDescOrder(EPCContactListResBO.RENRAKU_KEY);
//            sort.addAscOrder(EPCContactListResBO.RENRAKU_KEY);
//            // CWK2-0182 SI4 追加終了
//            // 2番目に優先するキーを指定する。（ビルID）
//            sort.addAscOrder(EPCContactListResBO.BILL_ID);
//            // ソートを実行
//            wkList = sort.sort(wkList);
//        }
//
//        /*
//         * 指定ビルの情報と同じ連絡先のビルを取得
//         */
//        // CWK2-0182 SI4 追加開始
//        if (selectBillRecord != null) {
//            // ソートされたリストの中から指定ビルの情報と同じ連絡先を持つレコードを検索
//
//            // 指定ビルは最上段に表示する。
//            dispDataList.add(selectBillRecord);
//            // 指定ビル情報から連絡先キーを取得
//            String renrakuKeyBase = selectBillRecord.get(EPCContactListResBO.RENRAKU_KEY).toString();
//            for (int i = 0; i < wkList.size(); i++) {
//                // 対象レコードの連絡先キーを取得
//                String renrakuKeyTarget = ((Map)wkList.get(i)).get(EPCContactListResBO.RENRAKU_KEY).toString();
//                // 連絡先を比較
//                if (renrakuKeyTarget.equals(renrakuKeyBase)) {
//                    // ソート済みリストから対象のレコードを取り出し、最上段表示用レコードリストに格納
//                    dispDataList.add(wkList.get(i));
//                } else {
//                    wkList1.add(wkList.get(i));
//                }
//            }
//            // 表示対象リストの後ろにソート済リスト1を追加する
//            dispDataList.addAll(wkList1);
//        } else {
//            // 表示対象リストの後ろにソート済リストを追加する
//            dispDataList.addAll(wkList);
//        }
////        if (selectBillRecord != null) {
////            // ソートされたリストの中から指定ビルの情報と同じ連絡先を持つレコードを検索
////
////            // 指定ビルは最上段に表示する。
////            dispDataList.add(selectBillRecord);
////            // 指定ビル情報から連絡先キーを取得
////            String renrakuKeyBase = selectBillRecord.get(EPCContactListResBO.RENRAKU_KEY).toString();
////            for (int i = 0; i < wkList.size(); i++) {
////                // 対象レコードの連絡先キーを取得
////                String renrakuKeyTarget = ((Map)wkList.get(i)).get(EPCContactListResBO.RENRAKU_KEY).toString();
////                // 連絡先を比較
////                if (renrakuKeyTarget.equals(renrakuKeyBase)) {
////                    // ソート済みリストから対象のレコードを取り出し、最上段表示用レコードリストに格納
////                    dispDataList.add(wkList.remove(i));
////                }
////            }
////        }
////        // 表示対象リストの後ろにソート済リストを追加する
////        dispDataList.addAll(wkList);
//        // CWK2-0182 SI4 追加終了
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 東OPCまたは西OPCから取得した詳細データを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setDetailData() {
      // IV-V1-2-1 削除開始
//        // ワークリスト
//        List wkList = new ArrayList();
//        // ワークマップ
//        Map wkMap = null;
//        // 画面表示データリスト
//        dispDataList = new ArrayList();
//        // ソートフラグ
//        boolean sortFlg = true;
//
//        // 全国端末以外の場合
//        int opcCd = Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn());
//        // 受取るパラメータからOPC区分を取得します。
//        if (paramCp.getOpcSbtCd() != NullValueConstants.INT_NULL) {
//            opcCd = paramCp.getOpcSbtCd();
//        } else {
//            // 端末の接続OPC区分でセットします。
//            opcCd = Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn());
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("全国端末以外の処理です：接続OPC区分 = " + opcCd);
//        }
//
//        // 指定ビルの情報があるかどうか
//        String renrakuKey1 = null;
//        if (resBOs[0] != null && resBOs[0].getBillInfo() != null) {
//            wkMap = resBOs[0].getBillInfo();
//            wkMap.put(OPSSBT_CD, String.valueOf(opcCd));
//            dispDataList.add(wkMap);
//            renrakuKey1 = (String)wkMap.get(EPCContactListResBO.RENRAKU_KEY);
//            // 指定ビルと同様の連絡先のビルがあるかどうか判断します。
//            if (resBOs[0] != null && resBOs[0].getResult() != null) {
//                if (resBOs[0].getResult().size() > 0) {
//                    for (int i = 0; i < resBOs[0].getResult().size(); i++) {
//                        wkMap = (Map) resBOs[0].getResult().get(i);
//                        String renrakuKey2 = (String)wkMap.get(EPCContactListResBO.RENRAKU_KEY);
//                        if (renrakuKey1 != null && renrakuKey1.equals(renrakuKey2)) {
//                            wkMap.put(OPSSBT_CD, String.valueOf(opcCd));
//                            dispDataList.add(wkMap);
//                        }
//                    }
//                }
//            }
//        }
//
//        // 指定ビル以外の連絡先があるかどうか判断します。
//        if (resBOs[0] != null && resBOs[0].getResult() != null) {
//            if (resBOs[0].getResult().size() > 0) {
//                for (int i = 0; i < resBOs[0].getResult().size(); i++) {
//                    wkMap = (Map) resBOs[0].getResult().get(i);
//                    String renrakuKey2 = (String)wkMap.get(EPCContactListResBO.RENRAKU_KEY);
//                    if (renrakuKey1 == null || !renrakuKey1.equals(renrakuKey2)) {
//                        wkMap.put(OPSSBT_CD, String.valueOf(opcCd));
//                        wkList.add(wkMap);
//                    }
//                }
//            }
//        }
//
//        // CWK2-0182 SI4 削除開始
//        // ソート処理は行いません。
//        // sortFlg = false;
//        // CWK2-0182 SI4 削除終了
//        // 詳細データをソートします。
//        if (wkList != null && wkList.size() > 0) {
//            if (sortFlg) {
//                // ソートオブジェクトを作成する
//                SortUtil sort = new SortUtil();
//                // 最優先するキーを指定する。（連絡先キー）
//                sort.addAscOrder(EPCContactListResBO.RENRAKU_KEY);
//                // 2番目に優先するキーを指定する。（ビルID）
//                sort.addAscOrder(EPCContactListResBO.BILL_ID);
//                // ソートを実行
//                wkList = sort.sort(wkList);
//                dispDataList.addAll(wkList);
//            } else {
//                dispDataList.addAll(wkList);
//            }
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 激甚フラグチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 激甚フラグ
     */
    private boolean isGekijin() {
      // IV-V1-2-1 削除開始
//        boolean gekijinFlg = false;
//        boolean isEast = false;
//        boolean isWest = false;
//        for (int i = 0; i < checkBoxList.size(); i++) {
//            BaseCheckBox checkBox = (BaseCheckBox) checkBoxList.get(i);
//            if (checkBox.isSelected()) {
//                String renrakuKey = (String) selRenrakuKeyList.get(i);
//                for (int j = 0; j < dispDataList.size(); j++) {
//                    Map selDataMap = (Map)dispDataList.get(j);
//                    String keyCode = selDataMap.get(EPCContactListResBO.RENRAKU_KEY).toString();
//                    if (renrakuKey.equals(keyCode)) {
//                        int opsSbtCd = Integer.parseInt((String) selDataMap.get(OPSSBT_CD));
//                        if (!gekijinFlg && !isEast && opsSbtCd == OpsSbtCdConstants.EAST) {
//                            gekijinFlg = isGekijin(OpsSbtCdConstants.EAST);
//                            isEast = true;
//                        } else if (!gekijinFlg && !isWest && opsSbtCd == OpsSbtCdConstants.WEST) {
//                            gekijinFlg = isGekijin(OpsSbtCdConstants.WEST);
//                            isWest = true;
//                        }
//                    }
//                }
//            }
//        }
      // IV-V1-2-1 削除開始
      // return gekijinFlg;
      return true;
    }

    /**
     * <p>[概 要] 激甚フラグチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西OPC識別コード
     * @return チェック結果
     */
    private boolean isGekijin(int opcSbtCd) {
      // IV-V1-2-1 削除開始
//        if ((opcSbtCd == OpsSbtCdConstants.EAST
//            && ClientCommonInfo.getInstance().getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)
//            || (opcSbtCd == OpsSbtCdConstants.WEST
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
     * <p>[概 要] タイムスタンプをYYYY/MM/DD HH:mmの形で返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ts 変換前の日付
     * @return String 変換後の日付
     */
    private String convTimeStamp(Object ts) {
      // IV-V1-2-1 削除開始
//        String tmp = "";
//        if (ts != null) {
//            if (ts instanceof String) {
//                tmp = (String) ts;
//            } else {
//                tmp = ts.toString();
//            }
//        }
//        String ret = tmp.replaceAll("-", "/");
//        if (ret.length() > 16) {
//            ret = ret.substring(0, 16);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return ret;
      return null;
    }

    /**
     * <p>[概 要] 画面をロックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ロックできたらtrue, 既にロックされていた場合はfalse
     */
    private synchronized boolean getDispLock() {
      // IV-V1-2-1 削除開始
//        if (dispLock) {
//            // 既にロックされていた場合
//            return false;
//        } else {
//            // ロックできた場合
//            dispLock = true;
//            return true;
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 追加行
      return true;
    }

    /**
     * <p>[概 要] 画面のロックを開放します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private synchronized void releaseDispLock() {
      // IV-V1-2-1 削除行
      // dispLock = false;
    }

    /**
     * <p>[概 要] 連絡先ＩＤが一致するデータ件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param dataList 連絡先情報
     * @param renrakuKey 連絡先ＩＤ
     * @return データ件数
     */
    private int getDataCnt(List dataList, String renrakuKey) {
      // IV-V1-2-1 削除開始
//        // データ件数
//        int dataCnt = 0;
//
//        // 連絡先情報の件数分ループし、連絡先ＩＤが一致するデータ件数をもとめる
//        for (int i = 0; i < dataList.size(); i++) {
//            Map selDataMap = (Map)dataList.get(i);
//            // 連絡先ＩＤ
//            String keyCode = selDataMap.get(EPCContactListResBO.RENRAKU_KEY).toString();
//
//            // 連絡先ＩＤが一致する場合
//            if (renrakuKey.equals(keyCode)) {
//                dataCnt++;
//            }
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return dataCnt;
      return Integer.MIN_VALUE;
    }

    // CWK2-0018 MA 追加開始
    /**
     * <p>[概 要] エラーダイアログを出します。</p>
     * <p>[詳 細] Exceptionを受け取りエラーログを出します。</p>
     * <p>[備 考] CWK2-0018 MA 対応により追加。</p>
     * @param e Exception（エラー）
     */
    private void setErrorMsgDlg(Exception e) {
      // IV-V1-2-1 削除開始
//        // ログ出力します。
//        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
//        logHelper.setExecutorName(this.getTitle());
//        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
//        logHelper.setMessageId(SYSTEM_ERROR_LOG);
//        logHelper.setException(e);
//        logHelper.writeLog();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 処理完了時のダイアログを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0018 MA 対応により追加。</p>
     * @return ダイアログ
     */
    public BaseDialog resultDialog() {
      // IV-V1-2-1 削除開始
//        if (errorFlg) {
//            return systemErrorDialog;
//        }
//        errorFlg = false;
      // IV-V1-2-1 削除終了
        return null;
    }
    // CWK2-0018 MA 追加終了

//     /**
//      * <p>[概 要] セルに埋め込むボタンのアクションリスナのクラスです。</p>
//      * <p>[詳 細] セル拡張、縮小の状態をキーに紐付けて保存します。</p>
//      * <p>[備 考] 明細行の一番左側に選択チェックボックスがあるテーブルのみ使用して下さい。</p>
//      * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
//      * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
//      * <p>$Revision: 1.1.1.1 $</p>
//      * @author 千葉 哲也
//      */
//     private class HiddenButtonActionListener extends SComTableRowGroupActionListener {

//         /**
//          * 履歴情報格納変数です。
//          */
//         private static final String rcsid = "$Id: EPCContactListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

//         /**
//          * 拡張状態を保持するためのキーオブジェクトです。
//          */
//         private Object key = null;
//         /**
//          * <p>[概 要] コンストラクタです。</p>
//          * <p>[詳 細] 変更したいボタンのインデックスを指定します。</p>
//          * <p>[備 考] 行にボタンが2つの場合です。</p>
//          * @param group 明細行グループ
//          * @param button ボタンを設定した行グループ
//          * @param pointInt group行のポイント位置
//          * @param table テーブル
//          * @param intJ ボタン位置
//          * @param intJ2 ボタン位置2
//          * @param panelFlg パネルがあるかどうか。
//          * @param key レコードのキー
//          */
//         public HiddenButtonActionListener(IBaseTableRowGroup group, BaseButton button, int pointInt,
//                                                 BaseTable table, int intJ, int intJ2, boolean panelFlg, String key) {
//             super(group, button, pointInt, table, intJ, intJ2, panelFlg);
//             this.key = key;
//         }

//         /**
//          * <p>[概 要] セルに埋め込むボタンのアクションを実行します。</p>
//          * <p>[詳 細] 特にありません。</p>
//          * <p>[備 考] 特にありません。</p>
//          * @param event アクションイベント
//          */
//         public void actionPerformed(ActionEvent event) {
//           // IV-V1-2-1 削除開始
// //            super.actionPerformed(event);
// //
// //            // セル状態フラグを取得
// //            boolean hiddenFlg = group.getTableRow(pointInt).isHidden();
// //            // 拡張表示中の場合
// //            hiddenCellFlgMap
// //                .put(key, new Boolean(hiddenFlg));
// //
// //            if (MHH.isDebug()) {
// //                MHH.debug("[" + key + "]のレコードが" + (!hiddenFlg ? "拡張" : "縮小") + "表示になりました。");
// //            }
//           // IV-V1-2-1 削除終了
//         }
//     }

    /**
     * <p>[概 要] セルに埋め込むボタンのアクションリスナのクラスです。</p>
     * <p>[詳 細] チェックボックスの選択状態を変更します。</p>
     * <p>[備 考] 選択チェックボックスがあるテーブルのみ使用して下さい。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 平田 幸士
     */
    private final class ActionDispatcher extends JButton {

        /**
         * ディスパッチ先オブジェクトです。
         */
        private BaseCheckBox dispatchTarget = null;

        /**
         * <p>[概 要] セルに埋め込むボタンのアクションを実行します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newDispatchTarget ディスパッチ対象ボタン
         */
        private ActionDispatcher(BaseCheckBox newDispatchTarget) {
            // IV-V1-2-1 削除開始
            // dispatchTarget = newDispatchTarget;
            // setOpaque(false);
            // setFocusable(false);
            // addActionListener(new ActionListener() {
            //     public void actionPerformed(ActionEvent e) {
            //         eventDispatch();
            //     }
            // });
            // IV-V1-2-1 削除終了
        }

        /**
         * <p>[概 要] ディスパッチ処理を実行します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private void eventDispatch() {
          // IV-V1-2-1 削除開始
//            dispatchTarget.doClick();
//            if (MHH.isDebug()) {
//                MHH.debug("ディスパッチ処理実行。");
//            }
          // IV-V1-2-1 削除終了
        }
    }
}

/*
 * $Log: EPCContactListCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
