package jp.co.ntt_f.ops.client.support.support.supportcontact.custcontactlistofbill;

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
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
// CWK2-0217 PT2, CWK2-0010 PT3 追加行
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.control.ICsMessageListener;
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
// CWK2-0048 PT2 追加行
import jp.co.ntt_f.ops.client.common.transitioncontrol.FrameFactory;
// CWK2-0051 PT2 追加行
import jp.co.ntt_f.ops.client.common.transitioncontrol.TransitionException;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
// CWK2-0217 PT2, CWK2-0010 PT3 追加行
import jp.co.ntt_f.ops.client.support.common.IMsgDialogCallBack;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.SComFomatter;
import jp.co.ntt_f.ops.client.support.common.SComTableRowGroupActionListener;
import jp.co.ntt_f.ops.client.support.common.StringSplitter;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCL;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCP;
import jp.co.ntt_f.ops.client.support.control.SupportCsMessageDispatcher;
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
import jp.co.ntt_f.ops.client.support.support.supportcontact.telcontactcust.TelContactCustCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.telcontactcust.TelContactCustCP;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuKbnCdConstants;
// CWK2-0011 PT3, CWK2-0012 PT3, CWK3-0013 PT3 追加行
import jp.co.ntt_f.ops.common.constants.RenrakuKekaConstants;
import jp.co.ntt_f.ops.common.constants.SupportRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.common.SComContactHeaderGetResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.custcontactlistofbill.CustContactListOfBillReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.custcontactlistofbill.CustContactListOfBillResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.custcontactlistofequip.CustContactListOfEquipResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

// IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCCellRange;
// import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了

/**
 * <p>[概 要] お客様連絡先一覧（ビル）画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/04/25 CWK2-0176 SI4 対応。
 *            2006/05/03 CWK2-0207 SI4 対応。
 *            2006/05/08 CWK2-0212 SI4 対応。
 *            2006/05/09 CWK2-0221 SI4 対応。
 *            2006/05/23 CWK2-0145 SI4 対応。
 *            2006/05/29 CWK2-0065 FC  対応。
 *            2006/05/31 CWK2-0074 PT2 対応。
 *            2006/06/19 CWK2-0048 PT2 対応。
 *            2006/07/04 CWK2-0051 PT2 対応。
 *            2006/07/12 CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 対応。
 *            2006/07/19 CWK2-0217 PT2, CWK2-0010 PT3 対応。
 *            2006/07/20 CWK2-0276 PT2 対応。
 *            2007/02/08 v2_2-25 変更。
 *            2026/03/12 IV-V1-2-1 削除</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照 初版
 * @author 2006/04/25 辻本 雅章 CWK2-0176 SI4
 * @author 2006/05/08 辻本 雅章 CWK2-0207 SI4
 * @author 2006/05/08 辻本 雅章 CWK2-0212 SI4
 * @author 2006/05/09 森 美也子 CWK2-0221 SI4
 * @author 2006/05/23 森 美也子 CWK2-0145 SI4
 * @author 2006/05/29 辻本 雅章 CWK2-0065 FC
 * @author 2006/05/31 武正 貴嗣 CWK2-0074 PT2
 * @author 2006/06/19 和泉 龍   CWK2-0048 PT2
 * @author 2006/07/04 西村 正英 CWK2-0051 PT2
 * @author 2006/07/12 山口 優   CWK2-0011 PT3
 * @author 2006/07/12 山口 優   CWK2-0012 PT3
 * @author 2006/07/12 山口 優   CWK2-0013 PT3
 * @author 2006/07/19 武正 貴嗣 CWK2-0217 PT2, CWK2-0010 PT3
 * @author 2006/07/20 武正 貴嗣 CWK2-0276 PT2
 * @author 2007/02/08 松島 寿   v2_2-25 変更
 * @author 2026/03/12 久保田 萌美 IV-V1-2-1 削除
 */
public class CustContactListOfBillCL extends AbstractSupportFrame implements
// CWK2-0217 PT2, CWK2-0010 PT3 修正開始
//        ICsMessageListener, IMessageReceiver {
        ICsMessageListener, IMessageReceiver, IMsgDialogCallBack {
// CWK2-0217 PT2, CWK2-0010 PT3 修正終了

    //****************************************************パネル********************************//
    /**
     * パネルです。
     */
    private BasePanel jContentPane = null;

    //****************************************************ラベル*******************************//
    /**
     * 対応番号ラベルです。
     */
    private BaseLabel label1 = null;

    /**
     * エリアラベルです。
     */
    private BaseLabel label2 = null;

    /**
     * 県域ラベルです。
     */
    private BaseLabel label3 = null;

    /**
     * サービスセンタラベルです。
     */
    private BaseLabel label4 = null;

    /**
     * ビルラベルです。
     */
    private BaseLabel label5 = null;

    /**
     * 資産管理会社ラベルです。
     */
    private BaseLabel label6 = null;

    //***************************************************テキストフィールド*************************************//
    /**
     * 対応番号テキストフィールドです。
     */
    private BaseTextField taioubangouTxtFid = null;

    /**
     * エリアテキストフィールドです。
     */
    private BaseTextField areaTxtFid = null;

    /**
     * 県域テキストフィールドです。
     */
    private BaseTextField kenikiTxtFid = null;

    /**
     * サービスセンタテキストフィールドです。
     */
    private BaseTextField serviceTxtFid = null;

    /**
     * ビルテキストフィールドです。
     */
    private BaseTextField bilTxtFid = null;

    /**
     * 資産管理会社テキストフィールドです。
     */
    private BaseTextField kannrikaisyaTxtFid = null;

    //**********************************************ボタン*****************************************************//
    /**
     * 閉じるボタンです。
     */
    private BaseButton closeBtn = null;

    /**
     * 電話ボタンです。
     */
    private BaseButton telBtn = null;

    /**
     * FAXボタンです。
     */
    private BaseButton faxBtn = null;

    /**
     * メールボタンです。
     */
    private BaseButton mailBtn = null;

    /**
     * 連絡先一覧ボタンです。
     */
    private BaseButton contactListBtn = null;

    /**
     * 再表示ボタンです。
     */
    private BaseButton reDispBtn = null;

    //******************************************************テーブル***************************************//
    /**
     * テーブルです。
     */
    private BaseTable table = null;

    /**
     * テーブルです。
     */
    private BaseTable table2 = null;

    /**
     * テーブルカラムヘッダです。
     */
    public static final String[][] TABLE_COLUMN_HEDAER = {
            {"選" + System.getProperty("line.separator") + "択", "連    絡    先",
                    "０報", "停電時", "入室時", "記事", "", "０報連絡状況", "", "", "", "",
                    "情報連絡状況", "", "", "", "", "", "情報配信状況", "", ""},
            {"", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "",
                    "", "", "", "", ""},
            {"", "", "連絡", "連絡", "連絡", "", "", "連絡日時", "連絡結果", "連絡相手名",
                    "連絡内容", "", "連絡日時", "連絡結果", "連絡相手名", "連絡内容", "", "終報連絡",
                    "配信日時", "配信手段", "配信結果"},
            {"", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "",
                    "", "", "", "", ""}};

    /**
     * テーブルカラムヘッダの数です。
     */
    public static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    /**
     * テーブルカラムの幅です。
     */
    // CWK2-0065 FC 修正開始
//    private int[] columnWidth = {33, 370, 35, 45, 45, 135, 0, 70, 105, 260, 250, 26,
//            70, 105, 260, 250, 26, 105, 70, 70, 54};
    private int[] columnWidth = {33, 370, 35, 45, 45, 132, 0, 72, 105, 192, 246,
            24, 72, 105, 192, 246, 24, 60, 72, 60, 60};
    // CWK2-0065 FC 修正終了

    // CWK2-0051 PT2 削除開始
//    /**
//     * グループのヘッダの行数です。
//     */
//    private static final int DATA_HEADER_ROW = 4;
    // CWK2-0051 PT2 削除終了

    /**
     * グループ化行数です。
     */
    private static final int ROW_GROP_SIZE = 4;

    /**
     * テーブルデータ追加時の改行数
     */
    private static final int INCREMENT_GAP = 4;

    /**
     * １行の高さです。
     */
    private static final int ROW_HEIGHT = 21;

    //*******************************************************その他************************************************//
    /**
     * 画面間パラメータです。
     */
    private CustContactListOfBillCP paramCp = null;

    /**
     * 明細行グループです。
     */
    private BaseTableRowGroup columnData = new BaseTableRowGroup(TABLE_COLUMN_SIZE,
            ROW_GROP_SIZE, INCREMENT_GAP);

    /**
     * チェックボックス選択個数です。
     */
    private int checkCount = 0;

    /**
     * ヘッダ情報格納変数です。
     */
    private Map headerInfo = null;

    /**
     * 電話番号1(会社昼間)格納変数です。
     */
    private String[] tel1 = null;

    /**
     * 電話番号2(会社夜間)格納変数です。
     */
    private String[] tel2 = null;

    /**
     * 電話番号3(会社携帯)格納変数です。
     */
    private String[] tel3 = null;

    /**
     * 電話番号4(自宅)格納変数です。
     */
    private String[] tel4 = null;

    /**
     * ＦＡＸ番号格納変数です。
     */
    private String[] fax = null;

    /**
     * メール(会社)格納変数です。
     */
    private String[] mail1 = null;

    /**
     * メール(携帯)格納変数です。
     */
    private String[] mail2 = null;

    /**
     * メール(自宅)格納変数です。
     */
    private String[] mail3 = null;

    // CWK2-0051 PT2 削除開始
//    /**
//     * 連絡先会社名称格納変数です。
//     */
//    private String kaisya = null;
//
//    /**
//     * 連絡先部署名称格納変数です。
//     */
//    private String busyo = null;
//
//    /**
//     * 連絡先相手名称格納変数です。
//     */
//    private String renAaite = null;
    // CWK2-0051 PT2 削除終了

    /**
     * メール用連絡先会社名称格納変数です。
     */
    private String[] kaisyaMail;

    /**
     * メール用連絡先部署名称格納変数です。
     */
    private String[] busyoMail;

    /**
     * メール用連絡先相手名称格納変数です。
     */
    private String[] renAaiteMail;

    // CWK2-0217 PT2, CWK2-0010 PT3 削除開始
//    /**
//     * 電話・FAX用0報連絡優先順位格納変数です。
//     */
//    private String telFax0hou = null;
    // CWK2-0217 PT2, CWK2-0010 PT3 削除終了

    /**
     * メール用0報連絡先優先順位格納変数です。
     */
    private String[] mail0hou;

    // CWK2-0051 PT2 削除開始
//    /**
//     * 電話FAX用連絡先ID格納変数です。
//     */
//    private String telRenrakuId = null;
    // CWK2-0051 PT2 削除終了

    /**
     * メール用連絡先ID格納変数です。
     */
    private String[] mailRenrakuId;

    /**
     * グループの幅変数です。
     */
    private int[] tableHaba = null;

    /**
     * 最大行数格納変数です。
     */
    private long maxRowIndex = 0;

    /**
     * 詳細行格納変数です。
     */
    private ArrayList dataArray = new ArrayList();

    /**
     * 改行コードです。
     */
    private static final String NR = System.getProperty("line.separator");

    // CWK2-0051 PT2 削除開始
//    /**
//     * 閉じるの確認のダイアログのメッセージＩＤです。
//     */
//    private static final String CLOSE_QUESTION_DIALOG = "CF24002";
    // CWK2-0051 PT2 削除終了

    // CWK2-0217 PT2, CWK2-0010 PT3 追加開始
    /**
     * システム異常の場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";
    // CWK2-0217 PT2, CWK2-0010 PT3 追加終了

    /**
     * パラメータ不正の場合、ダイアログのメッセージＩＤです。
     */
    private static final String PARAM_ERROR_DIALOG = "CF25003";

    /**
     * タイマー不正の場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String TIMER_ERROR_DIALOG = "CZ00114";

    /**
     * タイマー不正の場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String TIMER_ERROR_LOG = "LZ00113";

    /**
     * Sophiaデータがない場合の結果番号です。
     */
    public static final String RESULT_NO_SOPHIA_DATA = "AE01";

    /**
     * ヘッダデータがない場合の結果番号です。
     */
    public static final String RESULT_NO_HEADER_DATA = "AE02";

    /**
     * 終報連絡（ＴＥＬ発信時）を表します。
     */
    public static final String REN_END_CONTACT = "6";

    /**
     * 未実施（初期状態）を表します。
     */
    public static final String YET = "0";

    /**
     * 連絡中（終報が１件連絡完了した時点）を表します。
     */
    public static final String EXECUTING = "1";

    /**
     * 連絡完了（終報の全てが連絡完了した時点）を表します。
     */
    public static final String FIN = "2";

    // CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 追加開始
    /**
     * 連絡結果ＣＤです。
     */
    private static final String RENRAKU_KEKA_CD = "A_RENRAKU_KEKA_CD";
    // CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 追加終了

    /**
     * 初期表示フラグです。
     */
    private boolean initFlg = true;

    // CWK2-0207 SI4 修正開始（フラグを追加）
    /**
     * ヘッダ情報検索異常フラグです。
     */
    private boolean errHeaderFlg = false;
    // CWK2-0207 SI4 修正終了

    /**
     * ダイアログです。
     */
    private BaseDialog dialog;

    // CWK2-0217 PT3, CWK2-0010 PT2 追加開始
    /**
     * ダイアログ表示フラグです。
     */
    private boolean dialogFlg = false;
    // CWK2-0217 PT3, CWK2-0010 PT2 追加終了

    /**
     * スリープ時間です。
     */
    private long sleepTime = 0;

    // CWK2-0217 PT3, CWK2-0010 PT2 追加開始
    /**
     * サーバからのレスポンス情報です。
     */
    private CustContactListOfBillResBO resBo = null;
    // CWK2-0217 PT3, CWK2-0010 PT2 追加終了

    /**
     * 対応基本IDです。
     */
    private String paramTaiouId = null;

    /**
     * ブロック支店です。
     */
    private int paramBlock = NullValueConstants.INT_NULL;

    /**
     * 県域です。
     */
    private int paramKeniki = NullValueConstants.INT_NULL;

    /**
     * サービスセンタです。
     */
    private int paramSc = NullValueConstants.INT_NULL;

    /**
     * ビルIDです。
     */
    private String paramBill = null;

    /**
     * 監視装置IDです。
     */
    private String paramSoti = null;

    /**
     * 警報IDです。
     */
    private long paramKeihoId = NullValueConstants.LONG_NULL;

    // CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 削除開始
//    /**
//     * 終報連絡状態ＣＤです。
//     */
//    private String renEndCd = null;
    // CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 削除終了

    /**
     * Timerから一定時間毎に起動されるタスク
     */
    private RefreshTask task = null;

    /**
     * 一定時間毎にタスクを起動するTimerです。
     */
    private Timer timer = null;

    // CWK2-0217 PT2, CWK2-0010 PT3 削除開始
//    /**
//     * 電話・FAX画面間パラメータ削除契機値格納変数です。
//     */
//    private int delete = 0;
    // CWK2-0217 PT2, CWK2-0010 PT3 削除終了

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

    /**
     * スクロールバーの垂直位置保存用です。
     */
    protected int sbVertValue = 0;

    /**
     * スクロールバーの水平位置保存用です。
     */
    protected int sbHorizValue = 0;

    /**
     * ０報連絡数です。
     */
    private int zerohouCount = NullValueConstants.INT_NULL;

    //***********************************************************************************************************//
    /**
     * 機能IDに画面IDを設定する。
     */
    private static final String FUNCTION_ID = "F020200";

    /**
     * 機能名に画面名を設定する。
     */
    private static final String FUNCTION_NAME = "お客様連絡先一覧（ビル）";

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CustContactListOfBillCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(CustContactListOfBillCL.class);

    /**
     * チェックボックスのリスト
     */
    private List checkBoxList = new ArrayList();

    /**
     * チェックされたレコードを識別するためのキー項目です。
     */
    private List checkedRecordKeys = new ArrayList();

    /**
     * 画面の表示を抑止する為のロックフラグです。
     */
    private boolean dispLock = false;

    // CWK2-0217 PT2, CWK2-0010 PT3 削除開始
//    /**
//     * チェックされた連絡先の先頭行数を格納します。
//     * ここでいう行数とは、連絡先ごとのレコード（4行ひとまとまり）でなく、
//     * 純粋な1行あたりのレコードを示している。
//     * 格納手段として、Hashキーとvalueを同じ値（行数）で格納します。
//     * それにより、チェック有無で何行目がチェックされているか判断できます。
//     *
//     */
//    private Map dataMap = new HashMap();
    // CWK2-0217 PT2, CWK2-0010 PT3 削除終了

    /**
     * セルの拡張／縮小状態をレコードのキーと関連付けて保持するマップです。
     */
    private Map hiddenCellFlgMap = new HashMap();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CustContactListOfBillCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message サーバから受信したメッセージ
     */
    public void csMessageArrived(ICsMessage message) {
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
//        // CWK2-0207 SI4 修正開始
////        } else if (answer == DialogConstants.OK_OPTION && initFlg) {
//        // 初期表示、或いはヘッダ情報検索異常ならば画面を閉じる。
//        } else if (answer == DialogConstants.OK_OPTION && (initFlg || errHeaderFlg)) {
//        // CWK2-0207 SI4 修正終了
//            // 画面を閉じます。
//            closeActionPerformed();
//        // CWK2-0217 PT2, CWK2-0010 PT3 追加開始
//        } else if (dialogFlg) {
//            // テーブル情報が壊れてしまっているため画面を閉じます。
//            // (本来は、連絡先一覧ボタンだけ使用できるようにすべきか？)
//            closeActionPerformed();
//        } else {
//            // 画面の再表示フラグを解除します
//            releaseDispLock();
//            // 再表示ボタンを活性化させます。
//            reDispBtn.setEnabled(true);
//            // タイマー処理を開始します。
//            initTimer();
//        }
//        // CWK2-0217 PT2, CWK2-0010 PT3 追加終了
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
//
//        // タイマータスクを終了させます。
//        stop();
//        dispose();
//
//        // CWK2-0048 PT2 追加開始
//        // 画面を閉じたことを通知する。
//        FrameFactory.close(this);
//        // CWK2-0048 PT2 追加終了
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
//        // 画面間パラメータを格納
//        paramCp = (CustContactListOfBillCP) newParameter;
//        // 情報表示処理実行
//        dbAccessThreadStart(0);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 現在表示されているテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTable 現在表示されているテーブル
     */
    private BaseTable getActiveTable() {
      // IV-V1-2-1 削除開始
//        if (table.isVisible()) {
//            return table;
//        } else {
//            return table2;
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 追加行
      return null;
    }

    /**
     * <p>[概 要] データベースにアクセスし表示情報をするスレッドを呼びます。</p>
     * <p>[詳 細] テーブル再表示のために、一覧情報を再取得します。
     * このメソッドをコールした時、既に情報取得処理が実行中の場合処理は行いません。
     * 情報取得処理が実行されたならばtrue、実行されなかったならばfalseを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param re スレッドから呼ばれたかを判断
     * @return DBアクセスを実行したかをあらわすフラグ
     */
    private boolean dbAccessThreadStart(int re) {
      // IV-V1-2-1 削除開始
//        // CWK2-0217 PT2, CWK2-0010 PT3 追加開始
//        dialog = null;
//        if (1 == re) {
//            // 初期表示フラグ
//            initFlg = false;
//        }
//        // CWK2-0217 PT2, CWK2-0010 PT3 追加終了
//
//        // 画面の再表示フラグを設定します
//        if (!getDispLock()) {
//            return false;
//        }
//
//        // スクロールバーの値を取得します。
//        sbVertValue = getActiveTable().getVertSB().getValue();
//        sbHorizValue = getActiveTable().getHorizSB().getValue();
//
//        // 既存のチェック済みレコード
//        checkedRecordKeys.clear();
//        // チェックされているレコードのキー項目を取得
//        for (int i = 0; i < dataArray.size(); i++) {
//            BaseCheckBox checkBox  = (BaseCheckBox)checkBoxList.get(i);
//            if (checkBox.isSelected()) {
//                // 選択されているチェックボックスだったら、該当レコードのキー項目を取得
//                Map record = (Map)dataArray.get(i);
//                checkedRecordKeys.add(record.get(CustContactListOfBillResBO.RENRAKU_KEY));
//            }
//        }
//
//        // リクエストBOを作成
//        CustContactListOfBillReqBO req = new CustContactListOfBillReqBO();
//
//        if (re == 0) {
//            // 画面間パラメータチェック（エリア～ビルが必須項目）
//            if (paramCp.getSitenCd() == NullValueConstants.INT_NULL
//                    || paramCp.getEigyoCd() == NullValueConstants.INT_NULL
//                    || paramCp.getScCd() == NullValueConstants.INT_NULL
//                    || paramCp.getBillId() == null
//                    || paramCp.getBillId().length() <= 0) {
//
//                // エラーメッセージを表示します。
//                SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//                dialog = BaseDialog.createDialog(this,
//                        this.getTitle(),
//                        sdf.format(new Date()),
//                        DialogConstants.BUTTON_KIND_OK,
//                        DialogConstants.MESSAGE_KIND_ERROR,
//                        PARAM_ERROR_DIALOG);
//
//                // ダイアログを表示します。
//                dialog.showDialog();
//                return false;
//            }
//            // ブロック支店CDをBOにセット
//            req.setSitenCd(paramCp.getSitenCd());
//            paramBlock = paramCp.getSitenCd();
//
//            // 県域支店CDをBOにセット
//            req.setEigyoCd(paramCp.getEigyoCd());
//            paramKeniki = paramCp.getEigyoCd();
//
//            // サービスセンタCDをBOにセット
//            req.setScCd(paramCp.getScCd());
//            paramSc = paramCp.getScCd();
//
//            // ビルIDをBOにセット
//            req.setBillId(paramCp.getBillId());
//            paramBill = paramCp.getBillId();
//
//            // 対応基本IDをBOにセット
//            if (paramCp.getTaiouId() != NullValueConstants.LONG_NULL) {
//                req.setTaiouId(String.valueOf(paramCp.getTaiouId()));
//            }
//
//            // 警報IDをBOにセット
//            req.setKeihoId(paramCp.getKeihoId());
//            paramKeihoId = paramCp.getKeihoId();
//
//            // 監視装置IDをBOにセット
//            req.setSotiId(paramCp.getSotiId());
//            paramSoti = paramCp.getSotiId();
//
//            // ヘッダ取得フラグをtrueにします。
//            req.setIsSelHeader(true);
//        } else {
//            // 選択項目保存リストを初期化します。
//            tel1 = null;
//            tel2 = null;
//            tel3 = null;
//            tel4 = null;
//            mail1 = null;
//            mail2 = null;
//            mail3 = null;
//            kaisyaMail = null;
//            busyoMail = null;
//            renAaiteMail = null;
//            mail0hou = null;
//            mailRenrakuId = null;
//
//            // CWK2-0217 PT2, CWK2-0010PT3 削除開始
////            // メンバ変数を初期化します。
////            dataArray.clear();
////            maxRowIndex = 0;
////            tableHaba = null;
//            // CWK2-0217 PT2, CWK2-0010PT3 削除終了
//
//            // 対応基本ID
//            req.setTaiouId(paramTaiouId);
//            // ブロック支店
//            req.setSitenCd(paramBlock);
//            // 県域
//            req.setEigyoCd(paramKeniki);
//            // サービスセンタ
//            req.setScCd(paramSc);
//            // ビルID
//            req.setBillId(paramBill);
//            // 監視装置
//            req.setSotiId(paramSoti);
//            // 警報ID
//            req.setKeihoId(paramKeihoId);
//
//            // ヘッダ取得フラグをfalseにします。
//            req.setIsSelHeader(false);
//        }
//
//        // 電文ＩＤをセット
//        req.setMessageId(CustContactListOfBillReqBO.CUST_CONTACT_LIST_BILL_ID);
//
//        // 東西ＯＰＣ識別ＣＤをセット
//        req.setOpcSbtCd(paramCp.getOpcSbtCd());
//
//        // 送信元機能名をセット
//        req.setSenderFunctionName(FUNCTION_NAME);
//
//        // 送信機能IDをセット
//        req.setSenderFunctionId(FUNCTION_ID);
//
//        // 実行区分をセット
//        req.setExecKbn(execKbn);
//
//        // 表示情報取得処理を非同期で行うスレッド
//        SComEventThread thrd;
//        if (execKbn == EXEC_KBN_TIMER) {
//            // CWK2-0212 SI4 修正開始
////            thrd = new SComEventThread(this, req, true, false);
//            thrd = new SComEventThread(this, req, true, false, true);
//            // CWK2-0212 SI4 修正終了
//        } else {
//            thrd = new SComEventThread(this, req);
//        }
//        thrd.start();
      // IV-V1-2-1 削除終了
        return true;
    }

    /**
     * <p>[概要]サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param message 受信メッセージ
     */
    public void receiveMessage(ICsMessage message) {
      // IV-V1-2-1 削除開始
//        // CWK2-0217 PT2, CWK2-0010 PT3 追加開始
//        try {
//        // CWK2-0217 PT2, CWK2-0010 PT3 追加終了
//            // CWK2-0217 PT2, CWK2-0010 PT3 修正開始
//            // レスポンスBOを取得します。
//            //        CustContactListOfBillResBO resBo =
//            // (CustContactListOfBillResBO)message;
//            resBo = (CustContactListOfBillResBO) message;
//            // CWK2-0217 PT2, CWK2-0010 PT3 修正終了
//
//            // 処理結果を取得します
//            if (!resBo.isProcessResultNormal()) {
//                String errCd = resBo.getProcessResult();
//                // CWK2-0207 SI4 修正開始
//                // システムエラー、ヘッダ情報なしの場合画面を閉じます。
////            if (errCd.equals(ProcessResultConstants.ERROR)
////                    || errCd.equals(RESULT_NO_HEADER_DATA)) {
////                // 初期でエラー発生した場合のみ、画面を閉じます。
////                return;
////            }
//                if (errCd.equals(ProcessResultConstants.ERROR)) {
//                    // 初期でエラー発生した場合画面を閉じます。
//                    return;
//                } else if (errCd.equals(RESULT_NO_HEADER_DATA)) {
//                    // ヘッダ検索異常発生だった場合画面を閉じます。
//                    errHeaderFlg = true;
//                    return;
//                }
//                // CWK2-0207 SI4 修正終了
//            }
//
//            // CWK2-0212 SI4 修正開始
////        if (headerInfo == null) {
//            if (resBo.getHeaderInfo() != null) {
//                // CWK2-0212 SI4 修正終了
//                // ヘッダ情報を変数に格納します。
//                headerInfo = resBo.getHeaderInfo();
//                // ボタン制御
//                buttonController();
//
//                areaTxtFid.setText(SComFomatter.n2FullDisp(headerInfo
//                        .get(SComContactHeaderGetResBO.SITEN_NM)));
//                kannrikaisyaTxtFid.setText(SComFomatter.n2FullDisp(headerInfo
//                        .get(SComContactHeaderGetResBO.SISNKAI_NM)));
//                kenikiTxtFid.setText(SComFomatter.n2FullDisp(headerInfo
//                        .get(SComContactHeaderGetResBO.EIGYO_NM)));
//                serviceTxtFid.setText(SComFomatter.n2FullDisp(headerInfo
//                        .get(SComContactHeaderGetResBO.SC_NM)));
//
//                // 監視画面から遷移の場合、対応番号は設定しない。
//                if (headerInfo.get(SComContactHeaderGetResBO.TAIOU_NO) != null) {
//                    taioubangouTxtFid.setText((String) headerInfo
//                            .get(SComContactHeaderGetResBO.TAIOU_NO));
//                } else {
//                    // CWK2-0207 SI4 修正開始
////                taioubangouTxtFid.setText(SComFomatter.n2FullDisp(null));
//                    taioubangouTxtFid.setText(null);
//                    // CWK2-0207 SI4 修正終了
//                }
//
//                bilTxtFid.setText(SComFomatter.n2FullDisp(headerInfo
//                        .get(SComContactHeaderGetResBO.BILL_TA_NM)));
//                bilTxtFid.setToolTipText(SComFomatter.n2FullDisp(headerInfo
//                        .get(SComContactHeaderGetResBO.BILL_KNM)));
//
//                // 画面間パラメータに対応基本IDを渡す。
//                paramTaiouId = (String) headerInfo
//                        .get(SComContactHeaderGetResBO.TAIOU_ID);
//                if (paramTaiouId != null
//                        && SComFomatter.convertToNull(paramTaiouId) != null) {
//                    paramCp.setTaiouId(new Long(paramTaiouId).longValue());
//                }
//
//                // CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 削除開始
////                // 終報連絡状態ＣＤを取得します。
////                renEndCd = (String) headerInfo.get(SComContactHeaderGetResBO.REN_END_CD);
//                // CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 削除終了
//
//                // 監視装置がパラメータでわたってきた場合
//                if (headerInfo.get(SComContactHeaderGetResBO.SOTI_ID) != null) {
//                    paramCp.setSotiId((String) headerInfo
//                            .get(SComContactHeaderGetResBO.SOTI_ID));
//                }
//            }
//
//            // 画面間パラメータに対応基本IDを渡す。
//            paramTaiouId = (String) headerInfo
//                    .get(SComContactHeaderGetResBO.TAIOU_ID);
//            if (paramTaiouId != null
//                    && SComFomatter.convertToNull(paramTaiouId) != null) {
//                if ((new Long(paramTaiouId)).longValue() != NullValueConstants.LONG_NULL) {
//                    paramCp.setTaiouId(new Long(paramTaiouId).longValue());
//                } else {
//                    paramCp.setTaiouId(NullValueConstants.LONG_NULL);
//                }
//            } else {
//                paramCp.setTaiouId(NullValueConstants.LONG_NULL);
//            }
//            // 監視装置がパラメータでわたってきた場合
//            if (headerInfo.get(SComContactHeaderGetResBO.SOTI_ID) != null) {
//                paramCp.setSotiId((String) headerInfo
//                        .get(SComContactHeaderGetResBO.SOTI_ID));
//            }
//
//            // 監視画面から遷移の場合、対応番号は設定しない。
//            if (headerInfo.get(SComContactHeaderGetResBO.TAIOU_NO) != null) {
//                taioubangouTxtFid.setText((String) headerInfo
//                        .get(SComContactHeaderGetResBO.TAIOU_NO));
//            } else {
//                // CWK2-0145 SI4 修正開始
////            taioubangouTxtFid.setText(SComFomatter.n2FullDisp(null));
//                taioubangouTxtFid.setText(null);
//                // CWK2-0145 SI4 修正終了
//            }
//
//            // CWK2-0217 PT2, CWK2-0010 PT3 追加開始
//            // メンバ変数を初期化します。
//            dataArray.clear();
//            maxRowIndex = 0;
//            tableHaba = null;
//            // CWK2-0217 PT2, CWK2-0010 PT3 追加終了
//
//            // CWK2-0217 PT2, CWK2-0010 PT3 削除開始
////            // タイマー処理を開始します。
////            initTimer();
//            // CWK2-0217 PT2, CWK2-0010 PT3 削除開始
//
//            // Sophiaデータがない場合は詳細行を作りません。
//            if (!resBo.getProcessResult().equals(RESULT_NO_SOPHIA_DATA)) {
//                // テーブルのデータを生成します。
//                createTableDate(resBo.getResult());
//                // ０報件数を設定します。
//                zerohouCount = resBo.getZerohouCount();
//            }
//
//            // 画面の再表示フラグを解除します
//            releaseDispLock();
//
//            // 再表示ボタンを活性化
//            getReDispBtn().setEnabled(true);
//
//            // CWK2-0217 PT2, CWK2-0010 PT3 追加開始
//            // タイマー処理を開始します。
//            initTimer();
//
//        } catch (Exception ex) {
//            setErrorMsgDlg(ex);
//            dialog = BaseDialog.createDialog(this,
//                                             this.getTitle(),
//                                             ClientUtil.getSystemDate(),
//                                             DialogConstants.BUTTON_KIND_OK,
//                                             DialogConstants.MESSAGE_KIND_ERROR,
//                                             SYSTEM_ERROR_DIALOG);
//            dialogFlg = true;
//        }
//        // CWK2-0217 PT2, CWK2-0010 PT3 追加終了
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] タイマーの初期化処理を行ないます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initTimer() {
      // IV-V1-2-1 削除開始
//        if (MHH.isDebug()) {
//            MHH.debug("タイマー値を取得します");
//        }
//        getTimerValue();
//        if (timer == null) {
//            timer = new Timer(true);
//        }
//        // 定間隔リフレッシュをスタートさせます。
//        start();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] タイマー値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void getTimerValue() {
      // IV-V1-2-1 削除開始
//        try {
//            sleepTime = Long.parseLong((String) headerInfo
//                    .get(SComContactHeaderGetResBO.TIMER)) * 1000;
//        } catch (Exception e) {
//            writeErrorLog(e , TIMER_ERROR_LOG);
//            dialog = BaseDialog.createDialog(this,
//                                             this.getTitle(),
//                                             null,
//                                             DialogConstants.BUTTON_KIND_OK,
//                                             DialogConstants.MESSAGE_KIND_ERROR,
//                                             TIMER_ERROR_DIALOG);
//            dialog.showDialog();
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]一定時間経過するとリフレッシュを実行するタスクを呼びます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void start() {
      // IV-V1-2-1 削除開始
//        if (task != null) {
//            stop();
//            task = new RefreshTask();
//        } else {
//            task = new RefreshTask();
//        }
//        if (MHH.isDebug()) {
//            MHH.debug("お客様連絡先一覧（ビル）：タイマー開始 = " + sleepTime);
//        }
//        execKbn = EXEC_KBN_TIMER;
//        timer.schedule(task, sleepTime);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]一定時間経過するとリフレッシュを実行するタスクを終了させます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void stop() {
      // IV-V1-2-1 削除開始
//        if (task != null) {
//            task.cancel();
//            task = null;
//        }
//        if (MHH.isDebug()) {
//            MHH.debug("お客様連絡先一覧（ビル）：タイマー終了");
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]すぐにリフレッシュを実行するタスクを呼びます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * <p>[履歴]CWK2-0176SI4対応により削除。</p>
     */
//    public void reflesh() {
//        if (task != null) {
//            stop();
//            task = new RefreshTask();
//        } else {
//            task = new RefreshTask();
//        }
//        if (MHH.isDebug()) {
//            MHH.debug("お客様連絡先一覧（ビル）：子画面からの再表示開始 = " + 0);
//        }
//        execKbn = EXEC_KBN_TIMER;
//        timer.schedule(task, 0);
//    }

    /**
     * <p>[概要]表示情報をテーブルデータに加工します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param list 表示情報リスト
     */
    public void createTableDate(ArrayList list) {
      // IV-V1-2-1 削除開始
//        // 記事の行数を格納する配列です。(最低行数を初期値にします。)
//        int intKiji = 4;
//        // 連絡内容の行数を格納する配列です。（最低行数を初期値にします。）
//        int intNaiyo = 4;
//        // 連絡先IDが登録されているか判断する配列変数です。
//        String[] soData = new String[list.size()];
//        // 詳細行一時格納変数です。
//        ArrayList array = new ArrayList();
//
//        // リストから結果セットの内容を取得します。
//        for (int i = 0; list.size() - 1 >= i; i++) {
//            // 整理したデータを格納する変数です。
//            HashMap soHash = new HashMap();
//            // nopsのデータを取得します。
//            HashMap noResult = (HashMap) list.get(i);
//            // Sophiaデータを取得します。
//            HashMap soResResult = (HashMap) noResult.get("SOPHIA_DATA" + i);
//            soHash.clear();
//
//            // 連絡先名登録判断変数
//            int rchek = 0;
//
//            // 既に登録済みかをチェックするための連絡先IDです。
//            soData[i] = (String) soResResult.get(CustContactListOfEquipResBO.RENRAKU_KEY);
//
//            for (int t = 0; list.size() - 1 >= t; t++) {
//                if (soData[t] == null) {
//                    soData[t] = "";
//                }
//                if (soData[t].equals(soData[i]) && t != i) {
//                    // 登録されていたらフラグを立てる。
//                    rchek = 1;
//                }
//            }
//
//            // 登録されていない場合
//            if (rchek == 0) {
//                // Sophiaデータ
//                // 連絡先ID
//                soHash.put(CustContactListOfBillResBO.RENRAKU_KEY,
//                        soResResult.get(CustContactListOfBillResBO.RENRAKU_KEY));
//                if (MHH.isDebug()) {
//                    MHH.debug("ソート後の連絡先ＩＤ：" + soHash.get(CustContactListOfBillResBO.RENRAKU_KEY));
//                }
//                // 会社名称
//                soHash.put(CustContactListOfBillResBO.KAISYA_NM, soResResult.get(CustContactListOfBillResBO.KAISYA_NM));
//                // 部署名称
//                soHash.put(CustContactListOfBillResBO.RENRAKU_NM,
//                        soResResult.get(CustContactListOfBillResBO.RENRAKU_NM));
//                // 担当者名称
//                soHash.put(CustContactListOfBillResBO.TANTO_NM, soResResult.get(CustContactListOfBillResBO.TANTO_NM));
//                // 電話番号１
//                soHash.put(CustContactListOfBillResBO.TEL1, soResResult.get(CustContactListOfBillResBO.TEL1));
//                // 電話番号２
//                soHash.put(CustContactListOfBillResBO.TEL2, soResResult.get(CustContactListOfBillResBO.TEL2));
//                // 電話番号３
//                soHash.put(CustContactListOfBillResBO.TEL3, soResResult.get(CustContactListOfBillResBO.TEL3));
//                // 電話番号４自宅
//                soHash.put(CustContactListOfBillResBO.TANTO_TEL, soResResult.get(CustContactListOfBillResBO.TANTO_TEL));
//                // FAX
//                soHash.put(CustContactListOfBillResBO.FAX, soResResult.get(CustContactListOfBillResBO.FAX));
//                // メール(会社)
//                soHash.put(CustContactListOfBillResBO.MAIL1, soResResult.get(CustContactListOfBillResBO.MAIL1));
//                // メール(携帯)
//                soHash.put(CustContactListOfBillResBO.MAIL2, soResResult.get(CustContactListOfBillResBO.MAIL2));
//                // メール(自宅)
//                soHash.put(CustContactListOfBillResBO.MAIL3, soResResult.get(CustContactListOfBillResBO.MAIL3));
//                // 入退室
//                soHash.put(CustContactListOfBillResBO.NYUTAI_FLG,
//                        soResResult.get(CustContactListOfBillResBO.NYUTAI_FLG));
//                // 停電
//                soHash.put(CustContactListOfBillResBO.TEIDEN_FLG,
//                        soResResult.get(CustContactListOfBillResBO.TEIDEN_FLG));
//                // 記事
//                soHash.put(CustContactListOfBillResBO.KIJI, soResResult.get(CustContactListOfBillResBO.KIJI));
//
//                // 記事の配列数を数えます。
//                if (soHash.get(CustContactListOfBillResBO.KIJI) != null) {
//                    String[] kiji = StringSplitter.split((String) soHash
//                            .get(CustContactListOfBillResBO.KIJI), 20, NR);
//                    intKiji = kiji.length;
//                }
//
//                // 0報
//                soHash.put(CustContactListOfBillResBO.ZERO_PRIORITY,
//                        soResResult.get(CustContactListOfBillResBO.ZERO_PRIORITY));
//
//                for (int len = 0; 3 >= len; len++) {
//                    // nopsデータ
//                    // 連絡日時
//                    soHash.put(CustContactListOfBillResBO.RENRAKU_DT + len,
//                            noResult.get(CustContactListOfBillResBO.RENRAKU_DT
//                                    + len));
//
//                    // CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 追加開始
//                    // 連絡結果ＣＤ
//                    soHash.put(RENRAKU_KEKA_CD + len, noResult.get(RENRAKU_KEKA_CD + len));
//                    // CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 追加終了
//
//                    // 連絡結果
//                    soHash.put(CustContactListOfBillResBO.RENRAKU_KEKA + len,
//                            noResult.get(CustContactListOfBillResBO.RENRAKU_KEKA
//                                    + len));
//
//                    // 連絡相手名称
//                    soHash.put(CustContactListOfBillResBO.RENRAKU_AITE_NM + len,
//                            noResult.get(CustContactListOfBillResBO.RENRAKU_AITE_NM
//                                    + len));
//                    // 連絡内容
//                    soHash.put(CustContactListOfBillResBO.RENRAKU_NAIYO + len,
//                            noResult.get(CustContactListOfBillResBO.RENRAKU_NAIYO
//                                    + len));
//
//                    // 連絡内容の配列数を数えます。
//                    if (soHash.get(CustContactListOfBillResBO.RENRAKU_NAIYO + len) != null) {
//                        // CWK2-0221 SI4 修正開始
////                        String[] naiyo = StringSplitter
////                                .split(
////                                        (String) soHash
////                                                .get(CustContactListOfBillResBO.RENRAKU_NAIYO
////                                                        + len), 40, NR);
//                        String[] naiyo = null;
//                        String renrakuNaiyo = (String)soHash
//                            .get(CustContactListOfBillResBO.RENRAKU_NAIYO + len);
//                        String[] temp = renrakuNaiyo.split("\n", -1);
//                        List naiyoList = new ArrayList();
//                        for (int loop1 = 0; loop1 < temp.length; loop1++) {
//                            String[] temp2 = StringSplitter.split(temp[loop1], 40);
//                            for (int loop2 = 0; loop2 < temp2.length; loop2++) {
//                                naiyoList.add(temp2[loop2]);
//                            }
//                        }
//                        naiyo = (String[]) naiyoList.toArray(new String[0]);
//                        // CWK2-0221 SI4 修正終了
//                        if (intNaiyo < naiyo.length) {
//                            intNaiyo = naiyo.length;
//                        }
//                    }
//
//                    // 配信手段
//                    soHash.put(CustContactListOfBillResBO.SOSHIN_CD + len, noResult
//                            .get(CustContactListOfBillResBO.SOSHIN_CD + len));
//                    // NG要因
//                    soHash.put(CustContactListOfBillResBO.NG_YOUIN + len, noResult
//                            .get(CustContactListOfBillResBO.NG_YOUIN + len));
//                    // 自動・手動区分
//                    soHash.put(CustContactListOfBillResBO.AUTO_KBN_CD + len,
//                            noResult.get(CustContactListOfBillResBO.AUTO_KBN_CD
//                                    + len));
//
//                    // 終報連絡のための情報配信識別コード取得
//                    soHash.put(CustContactListOfBillResBO.REN_HAISN_SBT + len,
//                            noResult.get(CustContactListOfBillResBO.REN_HAISN_SBT
//                                    + len));
//                }
//
//                // その1行の表示させる行数です。
//                int rowIndex = 0;
//
//                // 1データの行数を確定します。
//                if (intKiji > intNaiyo) {
//                    maxRowIndex = maxRowIndex + intKiji;
//                    rowIndex = rowIndex + intKiji;
//                } else {
//                    maxRowIndex = maxRowIndex + intNaiyo;
//                    rowIndex = rowIndex + intNaiyo;
//                }
//
//                // 初期値にします。
//                intKiji = 4;
//                // 初期値にします。
//                intNaiyo = 4;
//
//                // 確定した行数をPUTします。
//                soHash.put("MAX_ROW_INDEX", String.valueOf(rowIndex));
//                array.add(i, soHash);
//            } else {
//                soData[i] = null;
//                array.add(i, null);
//            }
//        }
//
//        // 可視テーブル
//        final BaseTable viewTable;
//        // バッファテーブル
//        final BaseTable bufferTable;
//
//        // 表示テーブルが可視の場合
//        if (table.isVisible()) {
//            viewTable = table;
//            bufferTable = table2;
//        } else {
//            viewTable = table2;
//            bufferTable = table;
//        }
//        // 詳細行一時格納変数からNULLを取り除きます。
//        int i = 0;
//        for (int y = 0; array.size() > y; y++) {
//            if ((array.get(y)) != null) {
//                dataArray.add(i, array.get(y));
//                i++;
//            }
//        }
//
//        // CWK2-0217 PT2, CWK2-0010 PT3 追加開始
//        reInitialize(bufferTable);
//        // CWK2-0217 PT2, CWK2-0010 PT3 追加終了
//
//        // テーブル詳細行を作ります。
//        createTableData(bufferTable);
//        spannedRangeData(bufferTable);
//
//        // AWTイベントディスパッチスレッドで非同期的に実行
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
//                bufferTable.setVisible(true);
//                viewTable.setVisible(false);
//            }
//        });
//        viewTable.removeAllData();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]初期処理を実行します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void initialize() {
      // IV-V1-2-1 削除開始
//        super.setFunctionId(FUNCTION_ID);
//        //this.setSize(888, 535);
//        this.setTitle("お客様連絡先一覧（ビル）");
//
//        // 実行時及び本番環境ではコメントアウト(VisualEditor編集用)
//        //this.setBounds(0, 0, 888, 535);
//        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 888, 570));
//
//        // 選択セルカウンタ変数を初期化します。
//        checkCount = 0;
//        // 画面作成
//        this.setContentPane(getJContentPane());
//        // ボタン制御
//        buttonController();
//        // フォーカストラヴァーサルポリシーを生成
//        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
//        // フォーカスオーダーを設定
//        order.addOrderComponent(getContactListBtn());
//        order.addOrderComponent(getReDispBtn());
//        order.addOrderComponent(getCloseBtn());
//        order.addOrderComponent(getTelBtn());
//        order.addOrderComponent(getMailBtn());
//        order.addOrderComponent(getFaxBtn());
//        this.setFocusTraversalPolicy(order);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 対応番号ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号ラベル
     */
    private BaseLabel getLabelTaiouNo() {
      // IV-V1-2-1 削除開始
//        if (label1 == null) {
//            label1 = new BaseLabel();
//            label1.setBounds(23, 61, 61, 25);
//            label1.setText("対応番号:");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return label1;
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
//        if (label2 == null) {
//            label2 = new BaseLabel();
//            label2.setBounds(182, 61, 50, 25);
//            label2.setText("エリア：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return label2;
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
//        if (label3 == null) {
//            label3 = new BaseLabel();
//            label3.setBounds(325, 61, 40, 25);
//            label3.setText("県域：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return label3;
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
//        if (label4 == null) {
//            label4 = new BaseLabel();
//            label4.setBounds(455, 61, 100, 25);
//            label4.setText("サービスセンタ：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return label4;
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
//        if (label5 == null) {
//            label5 = new BaseLabel();
//            label5.setBounds(23, 100, 40, 25);
//            label5.setText("ビル：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return label5;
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
//        if (label6 == null) {
//            label6 = new BaseLabel();
//            label6.setBounds(270, 100, 85, 25);
//            label6.setText("資産管理会社：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return label6;
      return null;
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return JPanel メインパネル
     */
    private BasePanel getJContentPane() {
      // IV-V1-2-1 削除開始
//        if (jContentPane == null) {
//            // メインパネル
//            jContentPane = new BasePanel();
//            jContentPane.setLayout(null);
//            // ラベル
//            jContentPane.add(getLabelTaiouNo(), null);
//            jContentPane.add(getLabelArea(), null);
//            jContentPane.add(getLabelPrereg(), null);
//            jContentPane.add(getLabelServCnt(), null);
//            jContentPane.add(getLabelBil(), null);
//            jContentPane.add(getLabelMngComp(), null);
//            // テキストフィールド
//            jContentPane.add(getTaioubangouTxtFid(), null);
//            jContentPane.add(getAreaTxtFid(), null);
//            jContentPane.add(getKenikiTxtFid(), null);
//            jContentPane.add(getServiceTxtFid(), null);
//            jContentPane.add(getBilTxtFid(), null);
//            jContentPane.add(getKannrikaisyaTxtFid(), null);
//            // ボタン
//            jContentPane.add(getMailBtn(), null);
//            jContentPane.add(getTelBtn(), null);
//            jContentPane.add(getFaxBtn(), null);
//            jContentPane.add(getCloseBtn(), null);
//            jContentPane.add(getContactListBtn(), null);
//            jContentPane.add(getReDispBtn(), null);
//            // テーブル
//            jContentPane.add(getTable(), null);
//            jContentPane.add(getTable2(), null);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return jContentPane;
      return null;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号テキストフィールド
     */
    private BaseTextField getTaioubangouTxtFid() {
      // IV-V1-2-1 削除開始
//        if (taioubangouTxtFid == null) {
//            taioubangouTxtFid = new BaseTextField();
//            taioubangouTxtFid.setEditable(false);
//            taioubangouTxtFid.setBounds(91, 61, 76, 25);
//            taioubangouTxtFid.setLimitLen(11, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return taioubangouTxtFid;
      return null;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアテキストフィールド
     */
    private BaseTextField getAreaTxtFid() {
      // IV-V1-2-1 削除開始
//        if (areaTxtFid == null) {
//            areaTxtFid = new BaseTextField();
//            areaTxtFid.setEditable(false);
//            areaTxtFid.setBounds(237, 61, 70, 25);
//            areaTxtFid.setLimitLen(10, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return areaTxtFid;
      return null;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域テキストフィールド
     */
    private BaseTextField getKenikiTxtFid() {
      // IV-V1-2-1 削除開始
//        if (kenikiTxtFid == null) {
//            kenikiTxtFid = new BaseTextField();
//            kenikiTxtFid.setEditable(false);
//            kenikiTxtFid.setBounds(367, 61, 70, 25);
//            kenikiTxtFid.setLimitLen(10, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return kenikiTxtFid;
      return null;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタテキストフィールド
     */
    private BaseTextField getServiceTxtFid() {
      // IV-V1-2-1 削除開始
//        if (serviceTxtFid == null) {
//            serviceTxtFid = new BaseTextField();
//            serviceTxtFid.setEditable(false);
//            serviceTxtFid.setBounds(558, 61, 130, 25);
//            serviceTxtFid.setLimitLen(20, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return serviceTxtFid;
      return null;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルテキストフィールド
     */
    private BaseTextField getBilTxtFid() {
      // IV-V1-2-1 削除開始
//        if (bilTxtFid == null) {
//            bilTxtFid = new BaseTextField();
//            bilTxtFid.setEditable(false);
//            bilTxtFid.setBounds(66, 100, 184, 25);
//            bilTxtFid.setLimitLen(26, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return bilTxtFid;
      return null;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社テキストフィールド
     */
    private BaseTextField getKannrikaisyaTxtFid() {
      // IV-V1-2-1 削除開始
//        if (kannrikaisyaTxtFid == null) {
//            kannrikaisyaTxtFid = new BaseTextField();
//            kannrikaisyaTxtFid.setEditable(false);
//            kannrikaisyaTxtFid.setBounds(360, 100, 250, 25);
//            kannrikaisyaTxtFid.setLimitLen(40, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return kannrikaisyaTxtFid;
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
//            closeBtn.setLocation(752, 502);
//            closeBtn.addActionListener(new CloseButtonActionAdapter(this));
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return closeBtn;
      return null;
    }

    /**
     * <p>[概 要] 閉じるボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void closeButtonActionPerformed() {
      // IV-V1-2-1 削除行
      // closeActionPerformed();
    }

    /**
     * <p>[概 要] 電話ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 電話ボタン
     */
    private BaseButton getTelBtn() {
      // IV-V1-2-1 削除開始
//        if (telBtn == null) {
//            telBtn = new BaseButton("電 話");
//            telBtn.setEnabled(true);
//            telBtn.setLocation(12, 16);
//            telBtn.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 激甚フラグチェック
//                    if (isGekijin(paramCp.getOpcSbtCd())) {
//                        return;
//                    }
//                    telBtnActnPerformed();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return telBtn;
      return null;
    }

    /**
     * <p>[概 要] 電話ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void telBtnActnPerformed() {
      // IV-V1-2-1 削除開始
//        // CWK2-0217 PT2, CWK2-0010 PT3 修正開始
//        // チェックされているレコードを取得します。
//        if (checkBoxList != null) {
//            for (int i = 0; i < checkBoxList.size(); i++) {
//                BaseCheckBox wkChkBox = (BaseCheckBox) checkBoxList.get(i);
//                if (wkChkBox.isSelected()) {
//                    Map record = (Map)dataArray.get(i);
//                    // 電話画面のパラメータをセットします。
//                    TelContactCustCP telCp = new TelContactCustCP();
//                    // 東西OPC識別CDを設定します。
//                    telCp.setOpcSbtCd(paramCp.getOpcSbtCd());
//
//                    // 対応基本IDをセットします。
//                    telCp.setTaiouId(paramCp.getTaiouId());
//                    // ビルIDをセットします。
//                    telCp.setBillId(paramCp.getBillId());
//                    // 画面IDをセットします。
//                    telCp.setGamenId(paramCp.getGamenId());
//                    // 警報IDをセットします。
//                    telCp.setKeihoId(paramCp.getKeihoId());
//                    // 連絡相手名称をセットします。
//                    telCp.setRenrakuAiteNm(SComFomatter.convertToNull(
//                            (String) record.get(CustContactListOfBillResBO.TANTO_NM)));
//                    // 連絡部署名をセットします。
//                    telCp.setRenrakuBumnNm(SComFomatter.convertToNull(
//                            (String) record.get(CustContactListOfBillResBO.RENRAKU_NM)));
//                    // 連絡会社名をセットします。
//                    telCp.setRenrakuCompNm(SComFomatter.convertToNull(
//                            (String) record.get(CustContactListOfBillResBO.KAISYA_NM)));
//                    // 連絡先IDをセットします。
//                    telCp.setRenrakuId((String) record.get(CustContactListOfBillResBO.RENRAKU_KEY));
//                    // 連絡先区分をセットします。
//                    telCp.setRenrakuKbn(SupportRenrakuKbnCdConstants.CUSTOMER);
//                    // 自宅電話番号をセットします。
//                    telCp.setTelHome((String) record.get(CustContactListOfBillResBO.TANTO_TEL));
//                    // 携帯電話番号をセットします。
//                    telCp.setTelMobile((String) record.get(CustContactListOfBillResBO.TEL3));
//                    // 連絡先番号（昼）をセットします。
//                    telCp.setTelCompNight((String) record.get(CustContactListOfBillResBO.TEL2));
//                    // 連絡先番号（夜）をセットします。
//                    telCp.setTelCompDay((String) record.get(CustContactListOfBillResBO.TEL1));
//                    // 0報連絡優先順をセットします。
//                    telCp.setYusenJun(((Integer)record.get(CustContactListOfBillResBO.ZERO_PRIORITY)).intValue());
//                    // 号器をセットします。
//                    if (headerInfo != null) {
//                        // 号器をセットします。
//                        if (headerInfo.get(SComContactHeaderGetResBO.GOKI) != null) {
//                            telCp.setGoki(Integer.parseInt((String) headerInfo.get(SComContactHeaderGetResBO.GOKI)));
//                        }
//                    }
//                    // ０報・終報連絡必要数をセットします。
//                    telCp.setZerohouSu(zerohouCount);
//
//                    // エリア
//                    if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//                        telCp.setSitenCd(paramCp.getSitenCd());
//                    }
//                    // 県域
//                    if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//                        telCp.setEigyoCd(paramCp.getEigyoCd());
//                    }
//                    // サービスセンタ
//                    if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//                        telCp.setScCd(paramCp.getScCd());
//                    }
//                    // 監視装置ID
//                    if (paramCp.getSotiId() != null) {
//                        telCp.setSotiId(paramCp.getSotiId());
//                    }
//                    if (MHH.isDebug()) {
//                        MHH.debug("お客様連絡先一覧（ビル）→ 電話連絡:" + telCp.toString());
//                    }
//
//                    // 電話連絡画面を起動します。
//                    TelContactCustCL telCl = new TelContactCustCL();
//                    if (!telCl.isVisible()) {
//                        telCl.receiveParameter(telCp);
//                        telCl.setVisible(true);
//                    }
//                    break;
//                }
//            }
//        }
////        for (int i = 0; maxRowIndex - 1 > i; i++) {
////
////            if (dataMap.get(new Integer(i)) != null) {
////                // 電話画面のパラメータをセットします。
////                TelContactCustCP telCp = new TelContactCustCP();
////                // 東西OPC識別CDを設定します。
////                telCp.setOpcSbtCd(paramCp.getOpcSbtCd());
////
////                if (!isFromKansi(paramCp.getGamenId())) {
////                    // 対応基本IDをセットします。
////                    telCp.setTaiouId(paramCp.getTaiouId());
////                }
////                // ビルIDをセットします。
////                telCp.setBillId(paramCp.getBillId());
////                // 画面IDをセットします。
////                telCp.setGamenId(paramCp.getGamenId());
////                // 警報IDをセットします。
////                telCp.setKeihoId(paramCp.getKeihoId());
////                // 連絡相手名称をセットします。
////                telCp.setRenrakuAiteNm(SComFomatter.convertToNull(renAaiteMail[i]));
////                // 連絡部署名をセットします。
////                telCp.setRenrakuBumnNm(SComFomatter.convertToNull(busyoMail[i]));
////                // 連絡会社名をセットします。
////                telCp.setRenrakuCompNm(SComFomatter.convertToNull(kaisyaMail[i]));
////                // 連絡先IDをセットします。
////                telCp.setRenrakuId(mailRenrakuId[i]);
////                // 連絡先区分をセットします。
////                telCp.setRenrakuKbn(SupportRenrakuKbnCdConstants.CUSTOMER);
////                // 自宅電話番号をセットします。
////                telCp.setTelHome(tel4[i]);
////                // 携帯電話番号をセットします。
////                telCp.setTelMobile(tel3[i]);
////                // 連絡先番号（昼）をセットします。
////                telCp.setTelCompNight(tel2[i]);
////                // 連絡先番号（夜）をセットします。
////                telCp.setTelCompDay(tel1[i]);
////                // 0報連絡優先順をセットします。
////                telCp.setYusenJun(Integer.parseInt(telFax0hou));
////                // 号器をセットします。
////                if (headerInfo != null) {
////                    // 号器をセットします。
////                    if (headerInfo.get(SComContactHeaderGetResBO.GOKI) != null) {
////                        telCp.setGoki(Integer.parseInt((String) headerInfo.get(SComContactHeaderGetResBO.GOKI)));
////                    }
////                }
////                // ０報・終報連絡必要数をセットします。
////                telCp.setZerohouSu(zerohouCount);
////
////                // エリア
////                if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
////                    telCp.setSitenCd(paramCp.getSitenCd());
////                }
////                // 県域
////                if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
////                    telCp.setEigyoCd(paramCp.getEigyoCd());
////                }
////                // サービスセンタ
////                if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
////                    telCp.setScCd(paramCp.getScCd());
////                }
////                // 監視装置ID
////                if (paramCp.getSotiId() != null) {
////                    telCp.setSotiId(paramCp.getSotiId());
////                }
////                // CWK2-0207 SI4 修正開始
////                // ビル名称
////                if (paramCp.getBillTaNm() != null) {
////                    telCp.setBillTaNm(SComFomatter.convertToNull(paramCp.getBillTaNm()));
////                }
////                // 設置フロアＣＤ
////                if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
////                    telCp.setFloorCd(paramCp.getFloorCd());
////                }
////                // 設置フロア名称
////                if (paramCp.getFloorTaNm() != null) {
////                    telCp.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
////                }
////                // 警報内容
////                if (paramCp.getKeihouTaNm() != null) {
////                    telCp.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
////                }
////                // 警報種別
////                if (paramCp.getKeihousbtNm() != null) {
////                    telCp.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
////                }
////                // 資産管理事業所ＣＤ
////                if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
////                    telCp.setSisnjgshCd(paramCp.getSisnjgshCd());
////                }
////                // 資産管理会社ＣＤ（ビル）
////                if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
////                    telCp.setSisnkaiCd(paramCp.getSisnkaiCd());
////                }
////                // 資産管理会社ＣＤ（混在）
////                if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
////                    telCp.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
////                }
////                // 資産管理会社名称（混在）
////                if (paramCp.getSisnkaiTaNm() != null) {
////                    telCp.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
////                }
////                // 対応分類名称
////                if (paramCp.getTaioubunruiNm() != null) {
////                    telCp.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
////                }
////                // 対応装置名称
////                if (paramCp.getTaiouSotNm() != null) {
////                    telCp.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
////                }
//                // CWK2-0207 SI4 修正終了
////
////                if (MHH.isDebug()) {
////                    MHH.debug("お客様連絡先一覧（ビル）→ 電話連絡:" + telCp.toString());
////                }
////
////                // 電話連絡画面を起動します。
////                TelContactCustCL telCl = new TelContactCustCL();
////                if (!telCl.isVisible()) {
////                    telCl.receiveParameter(telCp);
////                    telCl.setVisible(true);
////                }
////            }
////        }
//        // CWK2-0217 PT2, CWK2-0010 PT3 修正終了
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] FAXボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton FAXボタン
     */
    private BaseButton getFaxBtn() {
      // IV-V1-2-1 削除開始
//        if (faxBtn == null) {
//            faxBtn = new BaseButton("FAX");
//            faxBtn.setEnabled(true);
//            faxBtn.setLocation(244, 16);
//            faxBtn.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 激甚フラグチェック
//                    if (isGekijin(paramCp.getOpcSbtCd())) {
//                        return;
//                    }
//                    faxBtnActnPerformed();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return faxBtn;
      return null;
    }

    /**
     * <p>[概 要] FAXボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void faxBtnActnPerformed() {
      // IV-V1-2-1 削除開始
//        // CWK2-0217 PT2, CWK2-0010 PT3 修正開始
//        // チェックされているレコードを取得します。
//        if (checkBoxList != null) {
//            for (int i = 0; i < checkBoxList.size(); i++) {
//                BaseCheckBox wkChkBox = (BaseCheckBox) checkBoxList.get(i);
//                if (wkChkBox.isSelected()) {
//                    Map record = (Map)dataArray.get(i);
//                    // FAX画面のパラメータをセットします。
//                    FaxContactCP faxParam = new FaxContactCP();
//                    // 東西OPC識別CDを設定します。
//                    faxParam.setOpcSbtCd(paramCp.getOpcSbtCd());
//
//                    // ビルIDをセットします。
//                    faxParam.setBillId(paramCp.getBillId());
//                    // 画面IDをセットします。
//                    faxParam.setGamenId(paramCp.getGamenId());
//                    // 警報IDをセットします。
//                    faxParam.setKeihoId(paramCp.getKeihoId());
//                    // 連絡相手名称をセットします。
//                    faxParam.setRenrakuAiteNm(SComFomatter.convertToNull(
//                            (String) record.get(CustContactListOfBillResBO.TANTO_NM)));
//                    // 連絡部署名をセットします。
//                    faxParam.setRenrakuBumnNm(SComFomatter.convertToNull(
//                            (String) record.get(CustContactListOfBillResBO.RENRAKU_NM)));
//                    // 連絡会社名をセットします。
//                    faxParam.setRenrakuCompNm(SComFomatter.convertToNull(
//                            (String) record.get(CustContactListOfBillResBO.KAISYA_NM)));
//                    // 連絡先IDをセットします。
//                    faxParam.setRenrakuId((String) record.get(CustContactListOfBillResBO.RENRAKU_KEY));
//                    // 連絡先区分をセットします。
//                    faxParam.setRenrakuKbn(SupportRenrakuKbnCdConstants.CUSTOMER);
//                    // FAX番号をセットします。
//                    faxParam.setFaxNum((String) record.get(CustContactListOfBillResBO.FAX));
//                    // 添付ファイル数をセットします。
//                    faxParam.setTempFileCnt(paramCp.getTempFileCnt());
//                    // 添付ファイルをセットします。
//                    faxParam.setTempFile(paramCp.getTempFile());
//                    // XMLファイル内容(iモード用)をセットします。
//                    faxParam.setXmlTextIMode(paramCp.getImImageXml());
//                    // XMLファイル内容(通常メール用)をセットします。
//                    faxParam.setXmlTextMail(paramCp.getPcImageXml());
//                    // XSLTファイル名(iモード用)をセットします。
//                    faxParam.setXslFileIMode(paramCp.getImXsltFileNm());
//                    // XSLTファイル名(通常メール用)をセットします。
//                    faxParam.setXslFileMail(paramCp.getPcXsltFileNm());
//                    // 監視装置ID
//                    if (paramCp.getSotiId() != null) {
//                        faxParam.setSotiId(paramCp.getSotiId());
//                    }
//                    // 対応画面フラグをセットします。
//                    faxParam.setTaiouGamenFlg(true);
//                    // 送信情報データ数
//                    int dataCnt = 1;
//                    // 送信情報
//                    faxParam.setTransmitInfo(getFaxTrnsInfo(dataCnt));
//
//                    if (MHH.isDebug()) {
//                        MHH.debug("お客様連絡先一覧（ビル）→FAX送信:" + faxParam.toString());
//                    }
//
//                    // FAX画面を起動します。
//                    FaxContactCL faxCL = new FaxContactCL();
//                    faxCL.receiveParameter(faxParam);
//                    if (!faxCL.isVisible()) {
//                        faxCL.setVisible(true);
//                    }
//                }
//            }
//        }
////        for (int i = 0; maxRowIndex - 1 > i; i++) {
////
////            if (dataMap.get(new Integer(i)) != null) {
////
////                // FAX画面のパラメータをセットします。
////                FaxContactCP faxParam = new FaxContactCP();
////
////                // 東西OPC識別CDを設定します。
////                faxParam.setOpcSbtCd(paramCp.getOpcSbtCd());
////
////                // 対応基本IDをセットします。
////                // CWK2-0145 SI4 削除行
//////                faxParam.setTaiouId(paramCp.getTaiouId());
////
////                // ビルIDをセットします。
////                faxParam.setBillId(paramCp.getBillId());
////                // 画面IDをセットします。
////                faxParam.setGamenId(paramCp.getGamenId());
////                // 警報IDをセットします。
////                faxParam.setKeihoId(paramCp.getKeihoId());
////                // FAX番号をセットします。
////                faxParam.setFaxNum(fax[i]);
////                // 連絡相手名称をセットします。
////                faxParam.setRenrakuAiteNm(SComFomatter.convertToNull(renAaiteMail[i]));
////                // 連絡部署名称をセットします。
////                faxParam.setRenrakuBumnNm(SComFomatter.convertToNull(busyoMail[i]));
////                // 連絡会社名称をセットします。
////                faxParam.setRenrakuCompNm(SComFomatter.convertToNull(kaisyaMail[i]));
////                // 連絡先IDをセットします。
////                faxParam.setRenrakuId(mailRenrakuId[i]);
////                // 連絡先区分をセットします。
////                faxParam.setRenrakuKbn(SupportRenrakuKbnCdConstants.CUSTOMER);
////                // 添付ファイル数をセットします。
////                faxParam.setTempFileCnt(paramCp.getTempFileCnt());
////                // 添付ファイルをセットします。
////                faxParam.setTempFile(paramCp.getTempFile());
////                // XMLファイル内容(iモード用)をセットします。
////                faxParam.setXmlTextIMode(paramCp.getImImageXml());
////                // XMLファイル内容(通常メール用)をセットします。
////                faxParam.setXmlTextMail(paramCp.getPcImageXml());
////                // XSLTファイル名(iモード用)をセットします。
////                faxParam.setXslFileIMode(paramCp.getImXsltFileNm());
////                // XSLTファイル名(通常メール用)をセットします。
////                faxParam.setXslFileMail(paramCp.getPcXsltFileNm());
////                // CWK2-0145 SI4 削除開始
//////                // 号器をセットします。
//////                if (headerInfo != null) {
//////                    // 号器をセットします。
//////                    if (headerInfo.get(SComContactHeaderGetResBO.GOKI) != null) {
//////                        faxParam.setGoki(Integer.parseInt((String) headerInfo.get(SComContactHeaderGetResBO.GOKI)));
//////                    }
//////                }
////                // CWK2-0145 SI4 削除終了
////                // 対応画面フラグをセットします。
////                faxParam.setTaiouGamenFlg(true);
////
////                // CWK2-0145 SI4 削除開始
//////                // エリア
//////                if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//////                    faxParam.setSitenCd(paramCp.getSitenCd());
//////                }
//////                // 県域
//////                if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//////                    faxParam.setEigyoCd(paramCp.getEigyoCd());
//////                }
//////                // サービスセンタ
//////                if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//////                    faxParam.setScCd(paramCp.getScCd());
//////                }
//////                // ビルID
//////                if (paramCp.getBillId() != null) {
//////                    faxParam.setBillId(paramCp.getBillId());
//////                }
////                // CWK2-0145 SI4 削除終了
////                // 監視装置ID
////                if (paramCp.getSotiId() != null) {
////                    faxParam.setSotiId(paramCp.getSotiId());
////                }
////
////                // CWK2-0145 SI4 追加開始
////                // 送信情報データ数
////                int dataCnt = 1;
////                // 送信情報
////                faxParam.setTransmitInfo(getFaxTrnsInfo(dataCnt));
////                // CWK2-0145 SI4 追加終了
////
////                // CWK2-0207 SI4 修正開始
//////                // ビル名称
//////                if (paramCp.getBillTaNm() != null) {
//////                    faxParam.setBillTaNm(SComFomatter.convertToNull(paramCp.getBillTaNm()));
//////                }
//////                // 設置フロアＣＤ
//////                if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
//////                    faxParam.setFloorCd(paramCp.getFloorCd());
//////                }
//////                // 設置フロア名称
//////                if (paramCp.getFloorTaNm() != null) {
//////                    faxParam.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
//////                }
//////                // 警報内容
//////                if (paramCp.getKeihouTaNm() != null) {
//////                    faxParam.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
//////                }
//////                // 警報種別
//////                if (paramCp.getKeihousbtNm() != null) {
//////                    faxParam.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
//////                }
//////                // 資産管理事業所ＣＤ
//////                if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//////                    faxParam.setSisnjgshCd(paramCp.getSisnjgshCd());
//////                }
//////                // 資産管理会社ＣＤ（ビル）
//////                if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//////                    faxParam.setSisnkaiCd(paramCp.getSisnkaiCd());
//////                }
//////                // 資産管理会社ＣＤ（混在）
//////                if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
//////                    faxParam.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
//////                }
//////                // 資産管理会社名称（混在）
//////                if (paramCp.getSisnkaiTaNm() != null) {
//////                    faxParam.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
//////                }
//////                // 対応分類名称
//////                if (paramCp.getTaioubunruiNm() != null) {
//////                    faxParam.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
//////                }
//////                // 対応装置名称
//////                if (paramCp.getTaiouSotNm() != null) {
//////                    faxParam.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
//////                }
////                // CWK2-0207 SI4 修正終了
////
////                if (MHH.isDebug()) {
////                    MHH.debug("お客様連絡先一覧（ビル）→FAX送信:" + faxParam.toString());
////                }
////
////                // FAX画面を起動します。
////                FaxContactCL faxCL = new FaxContactCL();
////                // CWK2-0176 SI4 修正開始
//////                faxCL.receiveParameter(this, faxParam);
////                faxCL.receiveParameter(faxParam);
////                // CWK2-0176 SI4 修正終了
////                if (!faxCL.isVisible()) {
////                    faxCL.setVisible(true);
////                }
////            }
////        }
//        // CWK2-0217 PT2, CWK2-0010 PT3 修正終了
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] メールボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton メールボタン
     */
    private BaseButton getMailBtn() {
      // IV-V1-2-1 削除開始
//        if (mailBtn == null) {
//            mailBtn = new BaseButton("メール");
//            mailBtn.setEnabled(true);
//            mailBtn.setLocation(128, 16);
//            mailBtn.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 激甚フラグチェック
//                    if (isGekijin(paramCp.getOpcSbtCd())) {
//                        return;
//                    }
//                    mailBtnActnPerformed();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return mailBtn;
      return null;
    }

    /**
     * <p>[概 要] メールボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void mailBtnActnPerformed() {
      // IV-V1-2-1 削除開始
//        // CWK2-0217 PT2, CWK2-0010 PT3 修正開始
//        // チェックされているレコードを取得します。
//        if (checkBoxList != null) {
//            for (int i = 0; i < checkBoxList.size(); i++) {
//                BaseCheckBox wkChkBox = (BaseCheckBox) checkBoxList.get(i);
//               if (wkChkBox.isSelected()) {
//                    Map record = (Map)dataArray.get(i);
//                    // メール画面のパラメータをセットします。
//                    MailContactCP mailCp = new MailContactCP();
//                    // 東西OPC識別CDを設定します。
//                    mailCp.setOpcSbtCd(paramCp.getOpcSbtCd());
//
//                    // ビルIDをセットします。
//                    mailCp.setBillId(paramCp.getBillId());
//                    // 画面IDをセットします。
//                    mailCp.setGamenId(paramCp.getGamenId());
//                    // 警報IDをセットします。
//                    mailCp.setKeihoId(paramCp.getKeihoId());
//                    // メールアドレスをセットします。
//                    mailCp.setMailAddress(0, (String) record.get(CustContactListOfBillResBO.MAIL1));
//                    // メールアドレスをセットします。
//                    mailCp.setMailAddress(1, (String) record.get(CustContactListOfBillResBO.MAIL2));
//                    // メールアドレスをセットします。
//                    mailCp.setMailAddress(2, (String) record.get(CustContactListOfBillResBO.MAIL3));
//                    // 連絡相手名称をセットします。
//                    mailCp.setRenrakuAiteNm(SComFomatter.convertToNull(
//                            (String) record.get(CustContactListOfBillResBO.TANTO_NM)));
//                    // 連絡部署名をセットします。
//                    mailCp.setRenrakuBumnNm(SComFomatter.convertToNull(
//                            (String) record.get(CustContactListOfBillResBO.RENRAKU_NM)));
//                    // 連絡会社名をセットします。
//                    mailCp.setRenrakuCompNm(SComFomatter.convertToNull(
//                            (String) record.get(CustContactListOfBillResBO.KAISYA_NM)));
//                    // 連絡先IDをセットします。
//                    mailCp.setRenrakuId((String) record.get(CustContactListOfBillResBO.RENRAKU_KEY));
//                    // 連絡先区分をセットします。
//                    mailCp.setRenrakuKbn(SupportRenrakuKbnCdConstants.CUSTOMER);
//                    // 添付ファイル数をセットします。
//                    mailCp.setTempFileCnt(paramCp.getTempFileCnt());
//                    // 添付ファイルをセットします。
//                    mailCp.setTempFile(paramCp.getTempFile());
//                    // XMLファイル内容(iモード用)をセットします。
//                    mailCp.setXmlTextIMode(paramCp.getImImageXml());
//                    // XMLファイル内容(通常メール用)をセットします。
//                    mailCp.setXmlTextMail(paramCp.getPcImageXml());
//                    // XSLTファイル名(iモード用)をセットします。
//                    mailCp.setXslFileIMode(paramCp.getImXsltFileNm());
//                    // XSLTファイル名(通常メール用)をセットします。
//                    mailCp.setXslFileMail(paramCp.getPcXsltFileNm());
//                    // 監視装置ID
//                    if (paramCp.getSotiId() != null) {
//                        mailCp.setSotiId(paramCp.getSotiId());
//                    }
//                    // 対応画面フラグをセットします。
//                    mailCp.setTaiouGamenFlg(true);
//                    // v2_2-25 追加開始
//                    // ブロック支店ＣＤをセットします。
//                    if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//                        mailCp.setSitenCd(paramCp.getSitenCd());
//                    }
//                    // 県域支店ＣＤをセットします。
//                    if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//                        mailCp.setEigyoCd(paramCp.getEigyoCd());
//                    }
//                    // サービスセンタＣＤをセットします。
//                    if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//                        mailCp.setScCd(paramCp.getScCd());
//                    }
//                    // v2_2-25 追加終了
//                    // 送信情報データ数
//                    int dataCnt = 1;
//                    // 送信情報
//                    mailCp.setTransmitInfo(getMailTrnsInfo(dataCnt));
//
//                    if (MHH.isDebug()) {
//                        MHH.debug("お客様連絡先一覧（ビル）→メール送信:" + mailCp.toString());
//                    }
//
//                    // メール送信画面を起動します。
//                    MailContactCL mailCl = new MailContactCL();
//                    mailCl.receiveParameter(mailCp);
//                    if (!mailCl.isVisible()) {
//                        mailCl.setVisible(true);
//                    }
//                }
//            }
//        }
//
////        for (int i = 0; maxRowIndex - 1 > i; i++) {
////
////            if (dataMap.get(new Integer(i)) != null) {
////
////                // メール画面のパラメータをセットします。
////                MailContactCP mailCp = new MailContactCP();
////
////                // 東西OPC識別CDを設定します。
////                mailCp.setOpcSbtCd(paramCp.getOpcSbtCd());
////
////                // CWK2-0145 SI4 削除開始
//////                if (!isFromKansi(paramCp.getGamenId())) {
//////                    // 対応基本IDをセットします。
//////                    mailCp.setTaiouId(paramCp.getTaiouId());
//////                }
////                // CWK2-0145 SI4 削除終了
////                // ビルIDをセットします。
////                mailCp.setBillId(paramCp.getBillId());
////                // 画面IDをセットします。
////                mailCp.setGamenId(paramCp.getGamenId());
////                // 警報IDをセットします。
////                mailCp.setKeihoId(paramCp.getKeihoId());
////                // メールアドレスをセットします。
////                mailCp.setMailAddress(0, mail1[i]);
////                // メールアドレスをセットします。
////                mailCp.setMailAddress(1, mail2[i]);
////                // メールアドレスをセットします。
////                mailCp.setMailAddress(2, mail3[i]);
////                // 連絡相手名称をセットします。
////                mailCp.setRenrakuAiteNm(SComFomatter.convertToNull(renAaiteMail[i]));
////                // 連絡部署名称をセットします。
////                mailCp.setRenrakuBumnNm(SComFomatter.convertToNull(busyoMail[i]));
////                // 連絡会社名称をセットします。
////                mailCp.setRenrakuCompNm(SComFomatter.convertToNull(kaisyaMail[i]));
////                // 連絡先IDをセットします。
////                mailCp.setRenrakuId(mailRenrakuId[i]);
////                // 連絡先区分をセットします。
////                mailCp.setRenrakuKbn(SupportRenrakuKbnCdConstants.CUSTOMER);
////                // 添付ファイル数をセットします。
////                mailCp.setTempFileCnt(paramCp.getTempFileCnt());
////                // 添付ファイルをセットします。
////                mailCp.setTempFile(paramCp.getTempFile());
////                // XMLファイル内容(iモード用)をセットします。
////                mailCp.setXmlTextIMode(paramCp.getImImageXml());
////                // XMLファイル内容(通常メール用)をセットします。
////                mailCp.setXmlTextMail(paramCp.getPcImageXml());
////                // XSLTファイル名(iモード用)をセットします。
////                mailCp.setXslFileIMode(paramCp.getImXsltFileNm());
////                // XSLTファイル名(通常メール用)をセットします。
////                mailCp.setXslFileMail(paramCp.getPcXsltFileNm());
////                // CWK2-0145 SI4 削除開始
//////                // 号器をセットします。
//////                // 号器をセットします。
//////                if (headerInfo != null) {
//////                    // 号器をセットします。
//////                    if (headerInfo.get(SComContactHeaderGetResBO.GOKI) != null) {
//////                        mailCp.setGoki(Integer.parseInt((String) headerInfo.get(SComContactHeaderGetResBO.GOKI)));
//////                    }
//////                }
////                // CWK2-0145 SI4 削除終了
////                // 対応画面フラグをセットします。
////                mailCp.setTaiouGamenFlg(true);
////
////                // CWK2-0145 SI4 削除開始
//////                // エリア
//////                if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//////                    mailCp.setSitenCd(paramCp.getSitenCd());
//////                }
//////                // 県域
//////                if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//////                    mailCp.setEigyoCd(paramCp.getEigyoCd());
//////                }
//////                // サービスセンタ
//////                if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//////                    mailCp.setScCd(paramCp.getScCd());
//////                }
////                // CWK2-0145 SI4 削除終了
////                // 監視装置ID
////                if (paramCp.getSotiId() != null) {
////                    mailCp.setSotiId(paramCp.getSotiId());
////                }
////
////                // CWK2-0145 SI4 追加開始
////                // 送信情報データ数
////                int dataCnt = 1;
////                // 送信情報
////                mailCp.setTransmitInfo(getMailTrnsInfo(dataCnt));
////                // CWK2-0145 SI4 追加終了
////
////                // CWK2-0207 SI4 修正開始
//////                // ビル名称
//////                if (paramCp.getBillTaNm() != null) {
//////                    mailCp.setBillTaNm(SComFomatter.convertToNull(paramCp.getBillTaNm()));
//////                }
//////                // 設置フロアＣＤ
//////                if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
//////                    mailCp.setFloorCd(paramCp.getFloorCd());
//////                }
//////                // 設置フロア名称
//////                if (paramCp.getFloorTaNm() != null) {
//////                    mailCp.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
//////                }
//////                // 警報内容
//////                if (paramCp.getKeihouTaNm() != null) {
//////                    mailCp.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
//////                }
//////                // 警報種別
//////                if (paramCp.getKeihousbtNm() != null) {
//////                    mailCp.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
//////                }
//////                // 資産管理事業所ＣＤ
//////                if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//////                    mailCp.setSisnjgshCd(paramCp.getSisnjgshCd());
//////                }
//////                // 資産管理会社ＣＤ（ビル）
//////                if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//////                    mailCp.setSisnkaiCd(paramCp.getSisnkaiCd());
//////                }
//////                // 資産管理会社ＣＤ（混在）
//////                if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
//////                    mailCp.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
//////                }
//////                // 資産管理会社名称（混在）
//////                if (paramCp.getSisnkaiTaNm() != null) {
//////                    mailCp.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
//////                }
//////                // 対応分類名称
//////                if (paramCp.getTaioubunruiNm() != null) {
//////                    mailCp.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
//////                }
//////                // 対応装置名称
//////                if (paramCp.getTaiouSotNm() != null) {
//////                    mailCp.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
//////                }
////                // CWK2-0207 SI4 修正終了
////
////                if (MHH.isDebug()) {
////                    MHH.debug("お客様連絡先一覧（ビル）→メール送信:" + mailCp.toString());
////                }
////
////                // メール送信画面を起動します。
////                MailContactCL mailCl = new MailContactCL();
////                // CWK2-0176 SI4 修正開始
//////                mailCl.receiveParameter(this, mailCp);
////                mailCl.receiveParameter(mailCp);
////                // CWK2-0176 SI4 修正終了
////                if (!mailCl.isVisible()) {
////                    mailCl.setVisible(true);
////                }
////            }
////        }
//        // CWK2-0217 PT2, CWK2-0010 PT3 修正終了
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 再表示ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 再表示ボタン
     */
    private BaseButton getReDispBtn() {
      // IV-V1-2-1 削除開始
//        if (reDispBtn == null) {
//            reDispBtn = new BaseButton("再表示");
//            reDispBtn.setEnabled(true);
//            reDispBtn.setLocation(752, 16);
//            reDispBtn.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    reDispBtnActnPerformed();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      // return reDispBtn;
      return null;
    }

    /**
     * <p>[概 要] 再表示ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void reDispBtnActnPerformed() {
      // IV-V1-2-1 削除開始
//        // 定間隔リフレッシュを停止させます。
//        if (task != null) {
//            stop();
//            task = new RefreshTask();
//        }
//        execKbn = EXEC_KBN_USER;
//        // 再表示を行います。
//        dbAccessThreadStart(1);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 連絡先一覧ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 連絡先一覧ボタン
     */
    private BaseButton getContactListBtn() {
      // IV-V1-2-1 削除開始
//        if (contactListBtn == null) {
//            contactListBtn = new BaseButton("連絡先一覧");
//            contactListBtn.setEnabled(true);
//            contactListBtn.setLocation(636, 16);
//            contactListBtn.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    contactListBtnActnPerformed();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactListBtn;
      return null;
    }

    /**
     * <p>[概 要] 連絡先一覧ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void contactListBtnActnPerformed() {
      // IV-V1-2-1 削除開始
//        ContactListCP contactCp = new ContactListCP();
//
//        // 東西OPC識別CDを設定します。
//        contactCp.setOpcSbtCd(paramCp.getOpcSbtCd());
//
//        // 対応基本IDをセットします。
//        contactCp.setTaiouId(paramCp.getTaiouId());
//
//        // 画面IDをセットします。
//        contactCp.setGamenId(paramCp.getGamenId());
//        // 連絡先区分をセットします。
//        contactCp.setRenrakuKbn(RenrakuKbnCdConstants.CUSTOMER);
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
//        // 添付ファイル数をセットします。
//        contactCp.setTempFileCnt(paramCp.getTempFileCnt());
//        // 添付ファイルをセットします。
//        contactCp.setTempFile(paramCp.getTempFile());
//        // i-mode出力用帳票出力イメージXMLをセットします。
//        contactCp.setImImageXml(paramCp.getImImageXml());
//        // PC画面出力用XMLファイル内容をセットします。
//        contactCp.setPcImageXml(paramCp.getPcImageXml());
//        // i-mode出力用XSLTファイル名をセットします。
//        contactCp.setImXsltFileNm(paramCp.getImXsltFileNm());
//        // PC画面出力用XSLTファイル名をセットします。
//        contactCp.setPcXsltFileNm(paramCp.getPcXsltFileNm());
//        // 対応画面フラグをセットします。
//        contactCp.setTaiouGamenFlg(true);
//        // CWK2-0276 PT2 削除開始
////        // ０報・終報連絡必要数をセットします。
////        contactCp.setZerohouSu(zerohouCount);
//        // CWK2-0276 PT2 削除終了
//
//        if (MHH.isDebug()) {
//            MHH.debug("お客様連絡先一覧（ビル）→連絡先一覧:" + contactCp.toString());
//        }
//
//        // CWK2-0051 PT2 修正開始
//        //連絡先一覧画面を起動します。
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
     * <p>[概 要] テーブルを返します。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getTable() {
      // IV-V1-2-1 削除開始
//        if (table == null) {
//            table = new BaseTable();
//
//            createTableHeader();
//            spannedRangeHeader();
//
//            // スクロールバーの制御です。
//            table.setVertSBDisplay(JCTableEnum.SBDISPLAY_AS_NEEDED);
//            table.setSelectionPolicy(JCTableEnum.SELECT_NONE);
//            table.setEnabled(true);
//            table.setVisible(true);
//            table.setBounds(28, 137, 824, 354);
//            // セル固定を設定します。
//            table.setFrozenColumns(2);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return table;
      return null;
    }

    /**
     * <p>[概 要] テーブルを返します。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getTable2() {
      // IV-V1-2-1 削除開始
//        if (table2 == null) {
//            table2 = new BaseTable();
//
//            createTableHeader(table2);
//            spannedRangeHeader(table2);
//
//            // スクロールバーの制御です。
//            table2.setVertSBDisplay(JCTableEnum.SBDISPLAY_AS_NEEDED);
//            table2.setSelectionPolicy(JCTableEnum.SELECT_NONE);
//            table2.setEnabled(true);
//            table2.setVisible(false);
//            table2.setBounds(28, 137, 824, 354);
//            // セル固定を設定します。
//            table2.setFrozenColumns(2);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return table2;
      return null;
    }
    /**
     * <p>[概 要] ヘッダのセル編集をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void spannedRangeHeader() {
      // IV-V1-2-1 削除行
      // spannedRangeHeader(table);
    }

    /**
     * <p>[概 要] ヘッダのセル編集をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target テーブル
     */
    private void spannedRangeHeader(BaseTable target) {
      // IV-V1-2-1 削除開始
//        int rowCnt = 0;
//        long endRow = TABLE_COLUMN_HEDAER.length;
//
//        while (rowCnt <= endRow) {
//            for (int i = 0; i < TABLE_COLUMN_SIZE; i++) {
//                if (rowCnt == 0) {
//                    if (i == 0 || i == 1 || i == 5) {
//                        if (i == 5) {
//                            target.addSpannedRange(new JCCellRange(rowCnt, i, 3,
//                                    i + 1));
//                        } else {
//                            // セルの結合
//                            target.addSpannedRange(new JCCellRange(rowCnt, i, 3,
//                                    i));
//                        }
//                    } else if (i == 2 || i == 3 || i == 4) {
//                        // セルの結合
//                        target.addSpannedRange(new JCCellRange(rowCnt, i, 1, i));
//                    } else if (i == 7) {
//                        // セルの結合
//                        target
//                                .addSpannedRange(new JCCellRange(rowCnt, i, 1,
//                                        11));
//                    } else if (i == 12) {
//                        // セルの結合
//                        target
//                                .addSpannedRange(new JCCellRange(rowCnt, i, 1,
//                                        17));
//                    } else if (i == 18) {
//                        // セルの結合
//                        target
//                                .addSpannedRange(new JCCellRange(rowCnt, i, 1,
//                                        20));
//                    }
//                } else if (rowCnt == 2) {
//                    if (i == 2 || i == 3 || i == 4 || ((i < 21) && (i > 6))) {
//                        // 連絡内容は結合します。
//                        if (i == 10 || i == 11 || i == 15 || i == 16) {
//                            if (i == 10 || i == 15) {
//                                target.addSpannedRange(new JCCellRange(rowCnt, i, 3, i + 1));
//                            }
//                        } else {
//                            target.addSpannedRange(new JCCellRange(rowCnt, i, 3, i));
//                        }
//                    }
//                }
//            }
//            rowCnt += 1;
//        }
////        // 初期表示処理を行います。
////        target.repaint();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] データ行のセル編集をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target テーブル
     */
    private void spannedRangeData(BaseTable target) {
      // IV-V1-2-1 削除開始
//        // 明細部の結合です。
//        int startRow = 0;
//        int endRow = 0;
//        // ヘッダの行数だけスタート行数に加えます。
//        startRow = TABLE_COLUMN_HEDAER.length;
//
//        // CWK2-0217 PT2, CWK2-0010 PT3 削除開始
////        // スパンレンジ（セルの結合情報）をヘッダ以外の場合はセルの結合情報を削除します。
////        Collection con = target.getSpannedRanges();
////        if (con != null) {
////            Iterator itr = con.iterator();
////            while (itr.hasNext()) {
////                JCCellRange range = ( JCCellRange )itr.next();
////                if (range.start_row >= startRow) {
////                    target.removeSpannedRange(range);
////                }
////            }
////        }
//        // CWK2-0217 PT2, CWK2-0010 PT3 削除終了
//        // 行グループの件数分繰り返す
//        for (int i = 0; i < dataArray.size(); i++) {
//            endRow = startRow + ROW_GROP_SIZE - 1;
//            // 結合を設定します。
//            target.addSpannedRange(new JCCellRange(startRow, 0, endRow, 0));
//            // スタート行数に行グループの行数を加えます。
//            startRow += target.getTableRowGroup(i).getGroupRowCount();
//        }
////        // 初期表示処理を行います。
////        target.repaint();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブルのヘッダ行を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createTableHeader() {
      // IV-V1-2-1 削除行
      // createTableHeader(table);
    }

    /**
     * <p>[概 要] テーブルのヘッダ行を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target テーブル
     */
    private void createTableHeader(BaseTable target) {
      // IV-V1-2-1 削除開始
//        target.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//        // ヘッダ行(複数行のヘッダをグループ化するためにBaseTableRowGroupを用いる)
//        BaseTableRowGroup columnHeader = new BaseTableRowGroup(
//                TABLE_COLUMN_SIZE);
//        // ボーダーサイド。
//        int cellBorderSide;
//        // セルスタイル
//        BaseCellStyle cellStyle;
//        // データ行
//        BaseTableRow tablerow;
//
//        // 行作成
//        for (int i = 0; i < TABLE_COLUMN_HEDAER.length; i++) {
//
//            // カラム数を指定して、行のインスタンスを作成
//            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//            tablerow.setHeight(ROW_HEIGHT);
//
//            // 列作成
//            for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
//                // カラム名称をセット
//                tablerow.setValueAt(TABLE_COLUMN_HEDAER[i][j], j);
//                // セルスタイルを作成し以下設定する
//                cellStyle = new BaseCellStyle();
//                // カラムのボーダー設定変数を初期化
//                cellBorderSide = 0;
//
//                if ((j == 0 || j == 1 || j == 5 || j == 7 || j == 12 || j == 18)
//                        && i == 0) {
//                    // １行目なら上ボーダーあり
//                    cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_BOTTOM
//                            | JCTableEnum.BORDERSIDE_TOP;
//                    // 垂直位置を中央に設定
//                    cellStyle.setVerticalAlignment(BaseLabel.CENTER);
//                    cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_LEFT;
//                    // 左右のボーダー有り設定
//                    if (j != 5) {
//                        cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_RIGHT;
//                    }
//                } else if (i == 0 || i == 2 && (j == 2 || j == 3 || j == 4)) {
//                    if (i == 0) {
//                        // 1行目の2,3,4列目なら上下ボーダーあり
//                        cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_TOP;
//                        // 垂直位置を中央に設定
//                        cellStyle.setVerticalAlignment(BaseLabel.BOTTOM);
//                        // 3列目の2,3,4列目
//                    } else {
//                        // 垂直位置を中央に設定
//                        cellStyle.setVerticalAlignment(BaseLabel.TOP);
//                        // 下ボーダ有り
//                        cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_BOTTOM;
//                    }
//                    // 左右のボーダー有り設定
//                    cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_LEFT
//                            | JCTableEnum.BORDERSIDE_RIGHT;
//                } else if (i == 2 && ((j < 21) && (j > 5))) {
//                    // 6行目以降なら上下ボーダーあり
//                    cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_BOTTOM
//                            | JCTableEnum.BORDERSIDE_TOP;
//                    // 垂直位置を中央に設定
//                    cellStyle.setVerticalAlignment(BaseLabel.CENTER);
//                    if (j != 6) {
//                        // 左のボーダー有り設定
//                        cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_LEFT;
//                        if (j != 5) {
//                            // 右のボーダー有り設定
//                            cellBorderSide = cellBorderSide
//                                    | JCTableEnum.BORDERSIDE_RIGHT;
//                        }
//                    } else {
//                        // 右のボーダー有り設定
//                        cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_RIGHT;
//                    }
//                } else if (i == TABLE_COLUMN_HEDAER.length - 1) {
//                    // 最終行のときは下側にセルボーダーを設定
//                    cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_BOTTOM;
//                    // 左右のボーダー有り設定
//                    cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_LEFT
//                            | JCTableEnum.BORDERSIDE_RIGHT;
//                }
//
//                if (j == 5) {
//                    cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_LEFT
//                            | JCTableEnum.BORDERSIDE_RIGHT;
//                }
//
//                // 水平位置を中央に設定
//                cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
//
//                // カラムヘッダセルのボーダーサイド設定
//                cellStyle.setCellBorderSides(cellBorderSide);
//                // セルの編集不可に設定
//                cellStyle.setEditable(false);
//                // スタイルをセット
//                tablerow.setCellStyleAt(cellStyle, j);
//            }
//            // 作成した行をヘッダーに設定
//            columnHeader.addTableRow(tablerow);
//        }
//        // テーブルにヘッダを追加
//        target.setColumnHeader(columnHeader, columnWidth);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブルの明細行を初期化します。</p>
     * <p>[詳 細] テーブルデータの初期化、結合の解除を行います。</p>
     * <p>[備 考] 再表示契機で行います。</p>
     * CWK2-0217PT2, CWK2-0010PT3追加
     * @param target テーブル
     */
    private void reInitialize(BaseTable target) {
      // IV-V1-2-1 削除開始
//        // テーブルデータを初期化します。
//        target.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//        target.removeAllData();
//        checkBoxList.clear();
//
//        // 結合を外します。
//        // 明細部の結合です。
//        int startRow = 0;
//        // ヘッダの行数だけスタート行数に加えます。
//        startRow = TABLE_COLUMN_HEDAER.length;
//
//        // スパンレンジ（セルの結合情報）をヘッダ以外の場合はセルの結合情報を削除します。
//        Collection con = target.getSpannedRanges();
//        if (con != null) {
//            Iterator itr = con.iterator();
//            while (itr.hasNext()) {
//                JCCellRange range = ( JCCellRange )itr.next();
//                if (range.start_row >= startRow) {
//                    target.removeSpannedRange(range);
//                }
//            }
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブルの明細行を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target テーブル
     */
    private void createTableData(BaseTable target) {
      // IV-V1-2-1 削除開始 
//        // CWK2-0217 PT2, CWK2-0010 PT3 削除開始
//        // テーブルのデータを初期化します。
//        // target.removeAllData();
//        //
//        // target.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//        // CWK2-0217 PT2, CWK2-0010 PT3 削除終了
//        
//        // ボーダーサイド。
//        int cellBorderSide;
//        
//        // グループ化行数
//        int rowGropSize = 0;
//        
//        // セルスタイル
//        BaseCellStyle cellStyle;
//        
//        // データ行
//        BaseTableRow tablerow;
//        
//        // データ取得変数
//        int dataflag = 0;
//        //メール格納変数のサイズを決めます。
//        tel1 = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//        .intValue()];
//        //メール格納変数のサイズを決めます。
//        tel2 = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//        .intValue()];
//        //メール格納変数のサイズを決めます。
//        tel3 = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//        .intValue()];
//        //メール格納変数のサイズを決めます。
//        tel4 = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//        .intValue()];
//        // メール格納変数のサイズを決めます。
//        mail1 = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//        .intValue()];
//        // メール格納変数のサイズを決めます。
//        mail2 = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//        .intValue()];
//        // メール格納変数のサイズを決めます。
//        mail3 = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//        .intValue()];
//        // メール用会社格納変数のサイズを決めます。
//        kaisyaMail = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//        .intValue()];
//        // メール用部署格納変数のサイズを決めます。
//        busyoMail = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//        .intValue()];
//        // メール用担当者格納変数のサイズを決めます。
//        renAaiteMail = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//        .intValue()];
//        // メール用0報連絡優先順位格納変数のサイズを決めます。
//        mail0hou = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//        .intValue()];
//        // メール用連絡先ID格納変数のサイズを決めます。
//        mailRenrakuId = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//        .intValue()];
//        
//        // FAX格納変数のサイズを決めます。
//        fax = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//        .intValue()];
//        
//        // 行の広がる幅を決定します。
//        tableHaba = new int[Integer.valueOf(String.valueOf(maxRowIndex))
//        .intValue()];
//        
//        // チェックボックスリストのクリア
//        checkBoxList.clear();
//        
//        ArrayList tableRows = new ArrayList();
//        
//        // イベントディスパッチオブジェクトの生成
//        ActionDispatcher eventDispatcher = null;
//        
//        for (int i = 0; i < maxRowIndex; i++) {
//        // 画面間パラメータにNullをセットします。
//        tel1[i] = null;
//        tel2[i] = null;
//        tel3[i] = null;
//        tel4[i] = null;
//        mail1[i] = null;
//        mail2[i] = null;
//        mail3[i] = null;
//        kaisyaMail[i] = null;
//        busyoMail[i] = null;
//        renAaiteMail[i] = null;
//        mail0hou[i] = null;
//        mailRenrakuId[i] = null;
//        fax[i] = null;
//        
//        // データリストからHashMapを取得します。
//        final HashMap soHash = (HashMap) dataArray.get(dataflag);
//        // データリストから1行の行数を取り出します。
//        rowGropSize = Integer.parseInt((String) soHash
//        .get("MAX_ROW_INDEX"));
//        
//        // カラム数を指定して、行のインスタンスを作成
//        tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//        tablerow.setHeight(ROW_HEIGHT);
//        String key = soHash.get(CustContactListOfBillResBO.RENRAKU_KEY).toString();
//        // セルを拡張するか、縮小するかのフラグです。
//        boolean hiddenFlg = true;
//        if (hiddenCellFlgMap.containsKey(key)) {
//        // キーが存在するならばマップに格納されたフラグを設定
//        hiddenFlg = ((Boolean)hiddenCellFlgMap.get(key)).booleanValue();
//        } else {
//        // キーが存在しないならば縮小表示とする
//        hiddenFlg = true;
//        }
//        if (MHH.isDebug()) {
//        MHH.debug("[" + key + "]のレコードは" + (!hiddenFlg ? "拡張" : "縮小") + "表示します。");
//        }
//        
//        for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
//        
//        // データをセット
//        if (j == 0 && columnData.getGroupRowCount() == 0) {
//        // チェックボックスだった場合
//        // チェックボックスを作成
//        final BaseCheckBox checkBox = new BaseCheckBox();
//        // チェックボックスを非選択状態に設定
//        checkBox.setSelected(false);
//        // チェックボックスを透明化に設定
//        checkBox.setOpaque(false);
//        // サイズを設定
//        checkBox.setSize(20, 15);
//        // CWK2-0217 PT2, CWK2-0010 PT3 削除開始
//        // // ｊをfinalにする
//        // final int finI = i;
//        // CWK2-0217 PT2, CWK2-0010 PT3 削除終了
//        
//        // チェックボックスにアクションを追加
//        checkBox.addActionListener(new ActionListener() {
//        public void actionPerformed(ActionEvent e) {
//        if (checkBox.isSelected()) {
//        // 選択の場合
//        checkCount++;
//        } else {
//        // 選択の場合
//        checkCount--;
//        }
//        // CWK2-0217 PT2, CWK2-0010 PT3 修正開始
//        // checkboxAction(soHash, finI, checkBox);
//        // ボタン制御を行う
//        buttonController();
//        // CWK2-0217 PT2, CWK2-0010 PT3 修正終了
//        
//        }
//        });
//        
//        // チェックボックスのリストに格納
//        checkBoxList.add(checkBox);
//        
//        // 前回一覧表示されていたときにチェックされていたレコードならば、チェックする
//        String thisRecordKey =
//        soHash.get(CustContactListOfBillResBO.RENRAKU_KEY).toString();
//        for (int keyCnt = 0; keyCnt < checkedRecordKeys.size(); keyCnt++) {
//        String checkKey = checkedRecordKeys.get(keyCnt).toString();
//        if (thisRecordKey.equals(checkKey)) {
//        checkBox.setSelected(true);
//        // checkboxAction(soHash, finI, checkBox);
//        break;
//        }
//        }
//        
//        // パネルをアイテムに設置
//        tablerow.setValueAt(checkBox, j);
//        
//        // イベントディスパッチ用のアイテムを生成
//        eventDispatcher = new ActionDispatcher(checkBox);
//        
//        } else if (j == 0 && columnData.getGroupRowCount() != 0) {
//        
//        // パネルにチェックボックスディスパッチ用アイテムを設置
//        tablerow.setValueAt(eventDispatcher, 0);
//        
//        } else if (j == 11 && columnData.getGroupRowCount() == 0) {
//        
//        if (soHash.get(CustContactListOfBillResBO.RENRAKU_NAIYO
//        + "0") != null) {
//        // CWK2-0221 SI4 修正開始
//        // String[] naiyo = StringSplitter.split((String) soHash
//        // .get(CustContactListOfBillResBO.RENRAKU_NAIYO
//        // + "0"), 40, NR);
//        String[] naiyo = null;
//        String renrakuNaiyo = (String)soHash
//        .get(CustContactListOfBillResBO.RENRAKU_NAIYO + "0");
//        String[] temp = renrakuNaiyo.split("\n", -1);
//        List naiyoList = new ArrayList();
//        for (int loop1 = 0; loop1 < temp.length; loop1++) {
//        String[] temp2 = StringSplitter.split(temp[loop1], 40);
//        for (int loop2 = 0; loop2 < temp2.length; loop2++) {
//        naiyoList.add(temp2[loop2]);
//        }
//        }
//        naiyo = (String[]) naiyoList.toArray(new String[0]);
//        // CWK2-0221 SI4 修正終了
//        if (naiyo.length > 4) {
//        String hiddenBtnText = hiddenFlg ? SComTableRowGroupActionListener.OPEN_UP_TEXT
//        : SComTableRowGroupActionListener.NARROW_DOWN_TEXT;
//        // 全詳細行非表示ボタンを生成
//        BaseButton buttonAllHidden = new BaseButton(hiddenBtnText);
//        buttonAllHidden.setBorder(BorderFactory.createEmptyBorder());
//        buttonAllHidden.setOpaque(false);
//        // 全詳細行非表示ボタンのアクションを追加
//        // ボタンのアクションを追加
//        buttonAllHidden
//        .addActionListener(new HiddenButtonActionListener(
//        columnData, buttonAllHidden, 4,
//        target, 6, 16, false, key));
//        
//        // 全詳細行非表示ボタンのサイズを設定
//        buttonAllHidden.setSize(26, 20);
//        // ボタンをアイテムに設置
//        tablerow.setValueAt(buttonAllHidden, j);
//        }
//        }
//        
//        } else if (j == 16 && columnData.getGroupRowCount() == 0) {
//        if (soHash.get(CustContactListOfBillResBO.RENRAKU_NAIYO
//        + "1") != null) {
//        // CWK2-0221 SI4 修正開始
//        // String[] naiyo = StringSplitter.split((String) soHash
//        // .get(CustContactListOfBillResBO.RENRAKU_NAIYO
//        // + "1"), 40, NR);
//        String[] naiyo = null;
//        String renrakuNaiyo = (String)soHash
//        .get(CustContactListOfBillResBO.RENRAKU_NAIYO + "1");
//        String[] temp = renrakuNaiyo.split("\n", -1);
//        List naiyoList = new ArrayList();
//        for (int loop1 = 0; loop1 < temp.length; loop1++) {
//        String[] temp2 = StringSplitter.split(temp[loop1], 40);
//        for (int loop2 = 0; loop2 < temp2.length; loop2++) {
//        naiyoList.add(temp2[loop2]);
//        }
//        }
//        naiyo = (String[]) naiyoList.toArray(new String[0]);
//        // CWK2-0221 SI4 修正終了
//        if (naiyo.length > 4) {
//        String hiddenBtnText = hiddenFlg ? SComTableRowGroupActionListener.OPEN_UP_TEXT
//        : SComTableRowGroupActionListener.NARROW_DOWN_TEXT;
//        // 全詳細行非表示ボタンを生成
//        BaseButton buttonAllHidden = new BaseButton(hiddenBtnText);
//        buttonAllHidden.setBorder(BorderFactory.createEmptyBorder());
//        buttonAllHidden.setOpaque(false);
//        // 全詳細行非表示ボタンのアクションを追加
//        // ボタンのアクションを追加
//        buttonAllHidden
//        .addActionListener(new HiddenButtonActionListener(
//        columnData, buttonAllHidden, 4,
//        target, 6, 11, false, key));
//        
//        // 全詳細行非表示ボタンのサイズを設定
//        buttonAllHidden.setSize(26, 20);
//        // ボタンをアイテムに設置
//        tablerow.setValueAt(buttonAllHidden, j);
//        }
//        }
//        // 取得データ格納
//        } else if (j == 1 && columnData.getGroupRowCount() == 0) {
//        // 会社名称を表示する。
//        tablerow.setValueAt(SComFomatter.n2FullDisp(soHash.get(CustContactListOfBillResBO
//        .KAISYA_NM)), j);
//        } else if (j == 1 && columnData.getGroupRowCount() == 1) {
//        // 部署を表示する。
//        tablerow.setValueAt(SComFomatter.n2FullDisp(soHash.get(CustContactListOfBillResBO
//        .RENRAKU_NM)), j);
//        } else if (j == 1 && columnData.getGroupRowCount() == 2) {
//        // 担当者名を表示する。
//        tablerow.setValueAt(SComFomatter.n2FullDisp(soHash.get(CustContactListOfBillResBO
//        .TANTO_NM)), j);
//        } else if (j == 2 && columnData.getGroupRowCount() == 0) {
//        // 0報を表示する。
//        int zeroPriority =
//        ((Integer)soHash.get(CustContactListOfBillResBO.ZERO_PRIORITY)).intValue();
//        if (zeroPriority != NullValueConstants.INT_NULL) {
//        tablerow.setValueAt(soHash
//        .get(CustContactListOfBillResBO.ZERO_PRIORITY), j);
//        } else {
//        tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
//        }
//        } else if (j == 3 && columnData.getGroupRowCount() == 0) {
//        // 入退室フラグ
//        if (soHash.get(CustContactListOfBillResBO.TEIDEN_FLG).equals("1")) {
//        tablerow.setValueAt("○", j);
//        } else {
//        tablerow.setValueAt("－", j);
//        }
//        } else if (j == 4 && columnData.getGroupRowCount() == 0) {
//        // 停電フラグ
//        if (soHash.get(CustContactListOfBillResBO.NYUTAI_FLG).equals("1")) {
//        tablerow.setValueAt("○", j);
//        } else {
//        tablerow.setValueAt("－", j);
//        }
//        } else if (j == 5) {
//        // 記事
//        if (soHash.get(CustContactListOfBillResBO.KIJI) != null) {
//        
//        String[] kiji = StringSplitter.split((String) soHash
//        .get(CustContactListOfBillResBO.KIJI), 20, NR);
//        
//        if (kiji.length - 1 >= columnData.getGroupRowCount()) {
//        tablerow.setValueAt(kiji[columnData
//        .getGroupRowCount()], j);
//        }
//        } else if (soHash.get(CustContactListOfBillResBO.KIJI) == null
//        && columnData.getGroupRowCount() == 0) {
//        tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
//        }
//        } else if (j == 7
//        && (columnData.getGroupRowCount() == 0 || columnData
//        .getGroupRowCount() == 1)) {
//        // 連絡日時(0報)
//        int len = 0;
//        
//        if (soHash.get(CustContactListOfBillResBO.RENRAKU_DT + len) != null) {
//        String[] dt = StringSplitter.split((String) soHash
//        .get(CustContactListOfBillResBO.RENRAKU_DT
//        + len), 10, NR);
//        if (dt.length - 1 >= columnData.getGroupRowCount()) {
//        tablerow.setValueAt(dt[columnData
//        .getGroupRowCount()], j);
//        }
//        } else if (soHash.get(CustContactListOfBillResBO.RENRAKU_DT + len) == null
//        && columnData.getGroupRowCount() == 0) {
//        tablerow.setValueAt(SComFomatter.n2HalfDisp(null), j);
//        }
//        } else if (j == 8 && columnData.getGroupRowCount() == 0) {
//        // 連絡結果（0報）
//        int len = 0;
//        if (soHash.get(CustContactListOfBillResBO.RENRAKU_KEKA + len) != null) {
//        // 結果格納用
//        String renrakuKeka = (String)soHash.get(CustContactListOfBillResBO.RENRAKU_KEKA +
//        len);
//        String ngYouin = (String)soHash.get(CustContactListOfBillResBO.NG_YOUIN + len);
//        
//        // 結果がＮＧの場合、ＮＧ要因を表示します。
//        if (ngYouin != null && ngYouin.length() > 0) {
//        if (renrakuKeka != null && renrakuKeka.length() > 0) {
//        renrakuKeka = renrakuKeka + "：" + ngYouin;
//        }
//        }
//        tablerow.setValueAt(SComFomatter.n2FullDisp(renrakuKeka), j);
//        } else {
//        tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
//        }
//        } else if (j == 9 && columnData.getGroupRowCount() == 0) {
//        // 連絡相手名（0報）
//        int len = 0;
//        if (soHash.get(CustContactListOfBillResBO.RENRAKU_AITE_NM
//        + len) != null) {
//        tablerow.setValueAt(SComFomatter.n2FullDisp(soHash
//        .get(CustContactListOfBillResBO.RENRAKU_AITE_NM
//        + len)), j);
//        } else {
//        tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
//        }
//        } else if (j == 10) {
//        // 連絡内容
//        int len = 0;
//        
//        if (soHash.get(CustContactListOfBillResBO.RENRAKU_NAIYO
//        + len) != null) {
//        // CWK2-0221 SI4 修正開始
//        // String[] naiyo = StringSplitter.split((String) soHash
//        // .get(CustContactListOfBillResBO.RENRAKU_NAIYO
//        // + len), 40, NR);
//        String[] naiyo = null;
//        String renrakuNaiyo = (String)soHash
//        .get(CustContactListOfBillResBO.RENRAKU_NAIYO + len);
//        String[] temp = renrakuNaiyo.split("\n", -1);
//        List naiyoList = new ArrayList();
//        for (int loop1 = 0; loop1 < temp.length; loop1++) {
//        String[] temp2 = StringSplitter.split(temp[loop1], 40);
//        for (int loop2 = 0; loop2 < temp2.length; loop2++) {
//        naiyoList.add(temp2[loop2]);
//        }
//        }
//        naiyo = (String[]) naiyoList.toArray(new String[0]);
//        // CWK2-0221 SI4 修正終了
//        
//        if (naiyo.length - 1 >= columnData.getGroupRowCount()) {
//        // CWK2-0221 SI4 修正開始
//        // tablerow.setValueAt(SComFomatter.n2FullDisp(naiyo[columnData
//        // .getGroupRowCount()]), j);
//        tablerow.setValueAt(naiyo[columnData.getGroupRowCount()], j);
//        // CWK2-0221 SI4 修正終了
//        }
//        } else if (soHash.get(CustContactListOfBillResBO.RENRAKU_NAIYO
//        + len) == null && columnData.getGroupRowCount() == 0) {
//        tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
//        }
//        } else if (j == 12
//        && (columnData.getGroupRowCount() == 0 || columnData
//        .getGroupRowCount() == 1)) {
//        // 連絡日時(情報)
//        // CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 修正開始
//        // int len = 1;
//        //
//        // if (soHash.get(CustContactListOfBillResBO.RENRAKU_DT + len) != null) {
//        // String[] dt = StringSplitter.split((String) soHash
//        // .get(CustContactListOfBillResBO.RENRAKU_DT
//        // + len), 10, NR);
//        // if (dt.length - 1 >= columnData.getGroupRowCount()) {
//        // tablerow.setValueAt(dt[columnData
//        // .getGroupRowCount()], j);
//        // }
//        // } else if (soHash.get(CustContactListOfBillResBO.RENRAKU_DT + len) == null
//        // && columnData.getGroupRowCount() == 0) {
//        // tablerow.setValueAt(SComFomatter.n2HalfDisp(null), j);
//        // }
//        int len = chkRenrakuDt(soHash);
//        
//        if (len != NullValueConstants.INT_NULL
//        && soHash.get(CustContactListOfBillResBO.RENRAKU_DT + len) != null) {
//        String[] dt = StringSplitter.split((String) soHash
//        .get(CustContactListOfBillResBO.RENRAKU_DT
//        + len), 10, NR);
//        if (dt.length - 1 >= columnData.getGroupRowCount()) {
//        tablerow.setValueAt(dt[columnData
//        .getGroupRowCount()], j);
//        }
//        } else if ((len == NullValueConstants.INT_NULL
//        && columnData.getGroupRowCount() == 0)
//        || (soHash.get(CustContactListOfBillResBO.RENRAKU_DT + len) == null
//        && columnData.getGroupRowCount() == 0)) {
//        tablerow.setValueAt(SComFomatter.n2HalfDisp(null), j);
//        }
//        // CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 修正終了
//        } else if (j == 13 && columnData.getGroupRowCount() == 0) {
//        // 連絡結果（情報）
//        // CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 修正開始
//        // int len = 1;
//        // if (soHash.get(CustContactListOfBillResBO.RENRAKU_KEKA + len) != null) {
//        // // 結果格納用
//        // String renrakuKeka =
//        (String)soHash.get(CustContactListOfBillResBO.RENRAKU_KEKA + len);
//        // String ngYouin = (String)soHash.get(CustContactListOfBillResBO.NG_YOUIN +
//        len);
//        //
//        // // 結果がＮＧの場合、ＮＧ要因を表示します。
//        // if (ngYouin != null && ngYouin.length() > 0) {
//        // if (renrakuKeka != null && renrakuKeka.length() > 0) {
//        // renrakuKeka = renrakuKeka + "：" + ngYouin;
//        // }
//        // }
//        // tablerow.setValueAt(SComFomatter.n2FullDisp(renrakuKeka), j);
//        // } else {
//        // tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
//        // }
//        int len = chkRenrakuDt(soHash);
//        if (len != NullValueConstants.INT_NULL
//        && soHash.get(CustContactListOfBillResBO.RENRAKU_KEKA + len) != null) {
//        // 結果格納用
//        String renrakuKeka = (String)soHash.get(CustContactListOfBillResBO.RENRAKU_KEKA +
//        len);
//        String ngYouin = (String)soHash.get(CustContactListOfBillResBO.NG_YOUIN + len);
//        
//        // 結果がＮＧの場合、ＮＧ要因を表示します。
//        if (ngYouin != null && ngYouin.length() > 0) {
//        if (renrakuKeka != null && renrakuKeka.length() > 0) {
//        renrakuKeka = renrakuKeka + "：" + ngYouin;
//        }
//        }
//        tablerow.setValueAt(SComFomatter.n2FullDisp(renrakuKeka), j);
//        } else {
//        tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
//        }
//        // CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 修正終了
//        } else if (j == 14 && columnData.getGroupRowCount() == 0) {
//        // 連絡相手名（情報）
//        // CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 修正開始
//        // int len = 1;
//        // if (soHash.get(CustContactListOfBillResBO.RENRAKU_AITE_NM
//        // + len) != null) {
//        // tablerow.setValueAt(SComFomatter.n2FullDisp(soHash
//        // .get(CustContactListOfBillResBO.RENRAKU_AITE_NM
//        // + len)), j);
//        // } else {
//        // tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
//        // }
//        int len = chkRenrakuDt(soHash);
//        if (len != NullValueConstants.INT_NULL
//        && soHash.get(CustContactListOfBillResBO.RENRAKU_AITE_NM + len) != null) {
//        tablerow.setValueAt(SComFomatter.n2FullDisp(soHash.get(
//        CustContactListOfBillResBO.RENRAKU_AITE_NM + len)), j);
//        } else {
//        tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
//        }
//        // CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 修正終了
//        } else if (j == 15) {
//        // 連絡内容(情報)
//        // CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 修正開始
//        // int len = 1;
//        //
//        // if (soHash.get(CustContactListOfBillResBO.RENRAKU_NAIYO
//        // + len) != null) {
//        // // CWK2-0221 SI4 修正開始
//        //// String[] naiyo = StringSplitter.split((String) soHash
//        //// .get(CustContactListOfBillResBO.RENRAKU_NAIYO
//        //// + len), 40, NR);
//        // String[] naiyo = null;
//        // String renrakuNaiyo = (String)soHash
//        // .get(CustContactListOfBillResBO.RENRAKU_NAIYO + len);
//        // String[] temp = renrakuNaiyo.split("\n", -1);
//        // List naiyoList = new ArrayList();
//        // for (int loop1 = 0; loop1 < temp.length; loop1++) {
//        // String[] temp2 = StringSplitter.split(temp[loop1], 40);
//        // for (int loop2 = 0; loop2 < temp2.length; loop2++) {
//        // naiyoList.add(temp2[loop2]);
//        // }
//        // }
//        // naiyo = (String[]) naiyoList.toArray(new String[0]);
//        // // CWK2-0221 SI4 修正終了
//        //
//        // if (naiyo.length - 1 >= columnData.getGroupRowCount()) {
//        // // CWK2-0221 SI4 修正開始
//        //// tablerow.setValueAt(SComFomatter.n2FullDisp(naiyo[columnData
//        //// .getGroupRowCount()]), j);
//        // tablerow.setValueAt(naiyo[columnData.getGroupRowCount()], j);
//        // // CWK2-0221 SI4 修正終了
//        // }
//        // } else if (soHash.get(CustContactListOfBillResBO.RENRAKU_NAIYO
//        // + len) == null && columnData.getGroupRowCount() == 0) {
//        // tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
//        // }
//        int len = chkRenrakuDt(soHash);
//        
//        if (len != NullValueConstants.INT_NULL
//        && soHash.get(CustContactListOfBillResBO.RENRAKU_NAIYO + len) != null) {
//        
//        String[] naiyo = null;
//        String renrakuNaiyo = (String)soHash.get(CustContactListOfBillResBO.RENRAKU_NAIYO
//        + len);
//        String[] temp = renrakuNaiyo.split("\n", -1);
//        List naiyoList = new ArrayList();
//        for (int loop1 = 0; loop1 < temp.length; loop1++) {
//        String[] temp2 = StringSplitter.split(temp[loop1], 40);
//        for (int loop2 = 0; loop2 < temp2.length; loop2++) {
//        naiyoList.add(temp2[loop2]);
//        }
//        }
//        naiyo = (String[]) naiyoList.toArray(new String[0]);
//        
//        if (naiyo.length - 1 >= columnData.getGroupRowCount()) {
//        tablerow.setValueAt(naiyo[columnData.getGroupRowCount()], j);
//        }
//        } else if ((len == NullValueConstants.INT_NULL
//        && columnData.getGroupRowCount() == 0)
//        || (soHash.get(CustContactListOfBillResBO.RENRAKU_NAIYO + len) == null
//        && columnData.getGroupRowCount() == 0)) {
//        tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
//        }
//        // CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 修正終了
//        } else if (j == 17 && columnData.getGroupRowCount() == 0) {
//        // 終報連絡
//        int len = 3;
//        String haisnSbt = (String)soHash.get(CustContactListOfBillResBO.REN_HAISN_SBT +
//        len);
//        
//        // CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 修正行
//        // if (haisnSbt != null && renEndCd != null) {
//        if (haisnSbt != null) {
//        if (haisnSbt.equals(REN_END_CONTACT)) {
//        // CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 修正開始
//        // // 終報連絡状態ＣＤ:未実施（初期状態）
//        // // CWK2-0074 PT2 修正開始
//        //// if (renEndCd == YET) {
//        // if (YET.equals(renEndCd)) {
//        // // CWK2-0074 PT2 修正終了
//        // tablerow.setValueAt("", j);
//        //
//        // // 終報連絡状態ＣＤ:連絡中（終報が１件連絡完了した時点）
//        // // CWK2-0074 PT2 修正開始
//        //// } else if (renEndCd == EXECUTING) {
//        // } else if (EXECUTING.equals(renEndCd)) {
//        //// tablerow.setValueAt("連絡中", j);
//        // tablerow.setValueAt("完了", j);
//        // // CWK2-0074 PT2 修正終了
//        //
//        // // 終報連絡状態ＣＤ:連絡完了（終報の全てが連絡完了した時点）
//        // // CWK2-0074 PT2 修正開始
//        //// } else if (renEndCd == FIN) {
//        // } else if (FIN.equals(renEndCd)) {
//        // // CWK2-0074 PT2 修正終了
//        // tablerow.setValueAt("完了", j);
//        // }
//        String renrakuKekaStr = (String)soHash.get(RENRAKU_KEKA_CD + len);
//        if (renrakuKekaStr != null) {
//        int renrakuKeka = Integer.parseInt(renrakuKekaStr);
//        if (RenrakuKekaConstants.SUCCESS == renrakuKeka) {
//        // 連絡結果がＯＫの場合
//        tablerow.setValueAt("完了", j);
//        } else if (RenrakuKekaConstants.ERROR == renrakuKeka) {
//        // 連絡結果がＮＧの場合
//        tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
//        }
//        }
//        // CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 修正終了
//        } else {
//        tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
//        }
//        } else {
//        tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
//        }
//        } else if (j == 18
//        && (columnData.getGroupRowCount() == 0 || columnData
//        .getGroupRowCount() == 1)) {
//        // 配信日時
//        int len = 2;
//        
//        if (soHash.get(CustContactListOfBillResBO.RENRAKU_DT + len) != null) {
//        String[] dt = StringSplitter.split((String) soHash
//        .get(CustContactListOfBillResBO.RENRAKU_DT
//        + len), 10, NR);
//        if (dt.length - 1 >= columnData.getGroupRowCount()) {
//        tablerow.setValueAt(dt[columnData
//        .getGroupRowCount()], j);
//        }
//        } else if (columnData.getGroupRowCount() == 0) {
//        tablerow.setValueAt(SComFomatter.n2HalfDisp(null), j);
//        }
//        } else if (j == 19 && columnData.getGroupRowCount() == 1) {
//        // 配信手段/自動手動区分
//        int len = 2;
//        if (soHash
//        .get(CustContactListOfBillResBO.AUTO_KBN_CD + len) != null) {
//        tablerow.setValueAt(SComFomatter.n2FullDisp(soHash
//        .get(CustContactListOfBillResBO.AUTO_KBN_CD
//        + len)), j);
//        } else {
//        tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
//        }
//        } else if (j == 19 && columnData.getGroupRowCount() == 0) {
//        // 配信手段/送信手段CD
//        int len = 2;
//        if (soHash.get(CustContactListOfBillResBO.SOSHIN_CD + len) != null) {
//        tablerow
//        .setValueAt(SComFomatter.n2FullDisp(soHash
//        .get(CustContactListOfBillResBO.SOSHIN_CD
//        + len)), j);
//        } else {
//        tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
//        }
//        } else if (j == 20 && columnData.getGroupRowCount() == 0) {
//        // 配信結果
//        int len = 2;
//        // 結果格納用
//        if (soHash.get(CustContactListOfBillResBO.RENRAKU_KEKA + len) != null) {
//        String renrakuKeka = (String)soHash.get(CustContactListOfBillResBO.RENRAKU_KEKA +
//        len);
//        String ngYouin = (String)soHash.get(CustContactListOfBillResBO.NG_YOUIN + len);
//        
//        // 結果がＮＧの場合、ＮＧ要因を表示します。
//        if (ngYouin != null && ngYouin.length() > 0) {
//        if (renrakuKeka != null && renrakuKeka.length() > 0) {
//        renrakuKeka = renrakuKeka + "：" + ngYouin;
//        }
//        }
//        tablerow.setValueAt(SComFomatter.n2FullDisp(renrakuKeka), j);
//        } else {
//        tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
//        }
//        }
//        
//        // セルスタイルを作成し以下設定する。
//        cellStyle = new BaseCellStyle();
//        // カラムのボーダー設定変数
//        cellBorderSide = 0;
//        
//        if (j != 11 && j != 16) {
//        // 左のボーダー有り。
//        cellBorderSide = cellBorderSide
//        | JCTableEnum.BORDERSIDE_LEFT;
//        }
//        if (j != 10 && j != 15) {
//        // 右のボーダー有り。
//        cellBorderSide = cellBorderSide
//        | JCTableEnum.BORDERSIDE_RIGHT;
//        }
//        
//        if (columnData.getGroupRowCount() == 0) {
//        // 上のボーダー有り。
//        cellBorderSide = cellBorderSide
//        | JCTableEnum.BORDERSIDE_TOP;
//        }
//        
//        // ボーダーサイド設定
//        cellStyle.setCellBorderSides(cellBorderSide);
//        
//        // セルの編集可不可設定
//        if (j == 0) {
//        // チェックボックスの場合はセルの編集を可能にする
//        cellStyle.setEditable(true);
//        } else {
//        // チェックボックス以外の場合はセルの編集を不可にする
//        cellStyle.setEditable(false);
//        }
//        
//        // セル内のレイアウト
//        cellStyle.setVerticalAlignment(BaseLabel.LEFT);
//        
//        // 垂直位置を中央に設定
//        cellStyle.setVerticalAlignment(BaseLabel.CENTER);
//        
//        // 水平位置の指定
//        if (j == 0 || j == 2 || j == 3 || j == 4) {
//        // 選択、関連済み、作成完了の場合、水平位置を中央揃え
//        cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
//        } else {
//        //その他は左揃え
//        cellStyle.setHorizontalAlignment(BaseLabel.LEFT);
//        }
//        
//        // スタイルをセット
//        tablerow.setCellStyleAt(cellStyle, j);
//        }
//        
//        // 4行目以降を非表示にする
//        if (columnData.getGroupRowCount() >= 4) {
//        tablerow.setHidden(hiddenFlg);
//        target.setRowHidden(6, hiddenFlg);
//        target.setRowHidden(11, hiddenFlg);
//        target.setRowHidden(16, hiddenFlg);
//        }
//        
//        columnData.addTableRow(tablerow);
//        
//        if (rowGropSize == (columnData.getGroupRowCount())) {
//        
//        // テーブルに追加
//        tableRows.add(columnData);
//        // 幅を決定します。
//        tableHaba[dataflag] = columnData.getGroupRowCount() - 1;
//        
//        // 明細行グループを初期化
//        columnData = new BaseTableRowGroup(TABLE_COLUMN_SIZE,
//        rowGropSize, INCREMENT_GAP);
//        // グループした契機にデータ取得位置をずらす。
//        dataflag = dataflag + 1;
//        }
//        
//        }
//        
//        target.addTableRowGroups(tableRows);
//        // スクロールバーの位置を設定します。
//        target.getVertSB().setValue(sbVertValue);
//        target.getHorizSB().setValue(sbHorizValue);
      // IV-V1-2-1 削除終了

    }

    // CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 追加開始
    /**
     * <p>[概 要] 情報連絡日時と終報連絡日時の比較を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 対応により追加</p>
     * @param soHash 比較データ
     * @return 比較結果
     */
    private int chkRenrakuDt(Map soHash) {
      // IV-V1-2-1 削除開始
//        int ret = NullValueConstants.INT_NULL;
//        int lenInfo = 1;
//        int lenEnd = 3;
//
//        String renrakuDtInfo = (String) soHash.get(CustContactListOfBillResBO.RENRAKU_DT + lenInfo);
//        String renrakuDtEnd = (String) soHash.get(CustContactListOfBillResBO.RENRAKU_DT + lenEnd);
//
//        if (renrakuDtInfo != null && renrakuDtEnd != null) {
//            // 連絡日時比較
//            if (renrakuDtInfo.compareTo(renrakuDtEnd) > 0) {
//                // 情報
//                ret = lenInfo;
//            } else {
//                // 終報
//                ret = lenEnd;
//            }
//        } else if (renrakuDtInfo != null && renrakuDtEnd == null) {
//            // 情報
//            ret = lenInfo;
//        } else if (renrakuDtInfo == null && renrakuDtEnd != null) {
//            // 終報
//            ret = lenEnd;
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return ret;
      return Integer.MIN_VALUE;
    }
    // CWK2-0011 PT3, CWK2-0012 PT3, CWK2-0013 PT3 追加終了

    /**
     * <p>[概 要] ボタンの有効・無効の制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void buttonController() {
      // IV-V1-2-1 削除開始
//        if (checkCount == 1) {
//            telBtn.setEnabled(true);
//            mailBtn.setEnabled(true);
//            faxBtn.setEnabled(true);
//        } else if (checkCount > 1) {
//            telBtn.setEnabled(false);
//            mailBtn.setEnabled(true);
//            faxBtn.setEnabled(true);
//        } else {
//            telBtn.setEnabled(false);
//            mailBtn.setEnabled(false);
//            faxBtn.setEnabled(false);
//        }
      // IV-V1-2-1 削除終了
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
     * <p>[概 要] クライアントで生じたエラーに対するダイアログを返却します。</p>
     * <p>[詳 細] 予期せぬエラーの場合のみに使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * CWK2-0217 PT2, CWK2-0010 PT3 追加
     * @return チェック結果
     */
    public BaseDialog resultDialog() {
      // IV-V1-2-1 削除開始
//        if (dialogFlg) {
//            return dialog;
//        }
      // IV-V1-2-1 削除終了
        return null;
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
         * <p>[概 要] リフレッシュを行います。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public void run() {
          // IV-V1-2-1 削除行
          // getReDispBtn().setEnabled(!dbAccessThreadStart(1));
        }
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
      // IV-V1-2-1 削除開始
//        dispLock = false;
//        buttonController();
      // IV-V1-2-1 削除終了
    }

//    /**
//     * <p>[概 要] 監視画面からの遷移かを判断します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * CWK2-0217 PT2, CWK2-0010 PT3 削除
//     * @param newGamenID 画面ID
//     * @return 監視画面からの遷移の場合：true
//     */
//    private boolean isFromKansi(String newGamenID) {
//        if (newGamenID == null) {
//            return false;
//        }
//
//        if (newGamenID.equals("A010200")
//                || newGamenID.equals("A020100")
//                || newGamenID.equals("A020300")
//                || newGamenID.equals("A020500")
//                || newGamenID.equals("A020700")
//                || newGamenID.equals("A021000")
//                || newGamenID.equals("A021200")) {
//            return true;
//        }
//        return false;
//    }
//    /**
//     * <p>[概 要] チェックボックス押下時の処理をします。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * CWK2-0217 PT2, CWK2-0010 PT3 削除
//     * @param soHash データ
//     * @param finI インデックス
//     * @param checkBox チェックボックス
//     */
//    private synchronized void checkboxAction(
//            HashMap soHash,
//            int finI,
//            BaseCheckBox checkBox) {
//        // チェック有無判断
//        if (checkBox.isSelected()) {
//            // 削除契機値をインクリメントします。
//            delete++;
//            tel1[finI] = (String) soHash.get(CustContactListOfBillResBO.TEL1);
//            tel2[finI] = (String) soHash.get(CustContactListOfBillResBO.TEL2);
//            tel3[finI] = (String) soHash.get(CustContactListOfBillResBO.TEL3);
//            tel4[finI] = (String) soHash.get(CustContactListOfBillResBO.TANTO_TEL);
//            fax[finI] = (String) soHash.get(CustContactListOfBillResBO.FAX);
//            mail1[finI] = (String) soHash.get(CustContactListOfBillResBO.MAIL1);
//            mail2[finI] = (String) soHash.get(CustContactListOfBillResBO.MAIL2);
//            mail3[finI] = (String) soHash.get(CustContactListOfBillResBO.MAIL3);
//            // CWK2-0051 PT2 削除開始
////            kaisya = (String) soHash.get(CustContactListOfBillResBO.KAISYA_NM);
////            busyo = (String) soHash.get(CustContactListOfBillResBO.RENRAKU_NM);
////            renAaite = (String) soHash.get(CustContactListOfBillResBO.TANTO_NM);
//            // CWK2-0051 PT2 削除終了
//            kaisyaMail[finI] = (String) soHash
//                    .get(CustContactListOfBillResBO.KAISYA_NM);
//            busyoMail[finI] = (String) soHash
//                    .get(CustContactListOfBillResBO.RENRAKU_NM);
//            renAaiteMail[finI] = (String) soHash
//                    .get(CustContactListOfBillResBO.TANTO_NM);
//            int zeroPriority =
//                ((Integer)soHash.get(CustContactListOfBillResBO.ZERO_PRIORITY)).intValue();
//            telFax0hou = String.valueOf(zeroPriority);
//            mail0hou[finI] = String.valueOf(zeroPriority);
//            // CWK2-0051 PT2 削除行
////            telRenrakuId = ((String) soHash.get(CustContactListOfBillResBO.RENRAKU_KEY));
//            mailRenrakuId[finI] = ((String) soHash
//                    .get(CustContactListOfBillResBO.RENRAKU_KEY));
//
//            // どの行が選択されているかを保存します。
//            dataMap.put(new Integer(finI), new Integer(finI));
//
//        } else {
//            // 削除契機値をデクリメントします。
//            delete--;
//            if (delete == 0) {
//                // CWK2-0051 PT2 削除開始
////                kaisya = null;
////                busyo = null;
////                renAaite = null;
//                // CWK2-0051 PT2 削除終了
//                telFax0hou = null;
//                // CWK2-0051 PT2 削除行
////                telRenrakuId = null;
//            }
//            tel1[finI] = null;
//            tel2[finI] = null;
//            tel3[finI] = null;
//            tel4[finI] = null;
//            mail1[finI] = null;
//            mail2[finI] = null;
//            mail3[finI] = null;
//            kaisyaMail[finI] = null;
//            busyoMail[finI] = null;
//            renAaiteMail[finI] = null;
//            mail0hou[finI] = null;
//            mailRenrakuId[finI] = null;
//            fax[finI] = null;
//
//            // チェックが外された行をMapから除去します。
//            dataMap.remove(new Integer(finI));
//        }
//
//        // ボタン制御を行う
//        buttonController();
//    }

    /**
     * <p>[概 要] FAXボタン押下時の画面受取パラメータの送信情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param dataCnt 送信情報データ数
     * @return FAX送信画面の画面受取パラメータ項目の送信情報
     */
    private FaxTransmissionInfo[] getFaxTrnsInfo(int dataCnt) {
      // IV-V1-2-1 削除開始
//        // 画面受取パラメータ項目の送信情報
//        FaxTransmissionInfo[] faxTrnsInfo = new FaxTransmissionInfo[dataCnt];
//
//        // 送信情報の生成
//        faxTrnsInfo[0] = new FaxTransmissionInfo();
//
//        // 送信情報.対応基本IDをセットします。
//        faxTrnsInfo[0].setTaiouId(paramCp.getTaiouId());
//
//        // 送信情報.警報IDをセットします。
//        faxTrnsInfo[0].setKeihoId(paramCp.getKeihoId());
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return faxTrnsInfo;
      return null;
    }

    /**
     * <p>[概 要] メールボタン押下時の画面受取パラメータの送信情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param dataCnt 送信情報データ数
     * @return メール送信画面の画面受取パラメータ項目の送信情報
     */
    private MailTransmissionInfo[] getMailTrnsInfo(int dataCnt) {
      // IV-V1-2-1 削除開始
//        // 画面受取パラメータ項目の送信情報
//        MailTransmissionInfo[] mailTrnsInfo = new MailTransmissionInfo[dataCnt];
//
//        // 送信情報の生成
//        mailTrnsInfo[0] = new MailTransmissionInfo();
//
//        // 送信情報.対応基本IDをセットします。
//        mailTrnsInfo[0].setTaiouId(paramCp.getTaiouId());
//
//        // 送信情報.警報IDをセットします。
//        mailTrnsInfo[0].setKeihoId(paramCp.getKeihoId());
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return mailTrnsInfo;
      return null;
    }

    /**
     * <p>[概 要] エラーダイアログを出します。</p>
     * <p>[詳 細] Exceptionを受け取りエラーログを出します。</p>
     * <p>[備 考] 特にありません。</p>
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

// IV-V1-2-1 削除開始
//     /**
//      * <p>[概 要] セルに埋め込むボタンのアクションリスナのクラスです。</p>
//      * <p>[詳 細] セル拡張、縮小の状態をキーに紐付けて保存します。</p>
//      * <p>[備 考] 明細行の一番左側に選択チェックボックスがあるテーブルのみ使用して下さい。</p>
//      * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
//      * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
//      * <p>$Revision: 1.1.1.1 $</p>
//      * @author 遠藤 充浩
//      */
//     private class HiddenButtonActionListener extends SComTableRowGroupActionListener {

//         /**
//          * 履歴情報格納変数です。
//          */
//         private static final String rcsid = "$Id: CustContactListOfBillCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
//         // public HiddenButtonActionListener(IBaseTableRowGroup group, BaseButton button, int pointInt,
//         //                                         BaseTable table, int intJ, int intJ2, boolean panelFlg, String key) {
//         //     //super(group, button, pointInt, table, intJ, intJ2, panelFlg);
//         //     this.key = key;
//         // }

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
// IV-V1-2-1 削除終了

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
 * $Log: CustContactListOfBillCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
