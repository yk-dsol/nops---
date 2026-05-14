package jp.co.ntt_f.ops.client.support.support.supportcontact.nttffecontactlist;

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
// CWK2-0017 MA 追加行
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
// CWK2-0066 FC 追加行
import jp.co.ntt_f.ops.client.common.transitioncontrol.FrameFactory;
// CWK2-0051 PT2 追加行
import jp.co.ntt_f.ops.client.common.transitioncontrol.TransitionException;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
// CWK2-0017 MA 追加行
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
import jp.co.ntt_f.ops.client.support.support.supportcontact.faxcontact.FaxTransmissionInfo;
import jp.co.ntt_f.ops.client.support.support.supportcontact.mailcontact.MailContactCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.mailcontact.MailContactCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.mailcontact.MailTransmissionInfo;
import jp.co.ntt_f.ops.client.support.support.supportcontact.telcontactntt.TelContactNTTCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.telcontactntt.TelContactNTTCP;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.SophiaRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.common.SComContactHeaderGetResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.nttffecontactlist.NTTFFEContactListReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.nttffecontactlist.NTTFFEContactListResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

// IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCCellRange;
// import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了

/**
 * <p>[概 要] NTT-F/FE連絡先一覧画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/04/25 CWK2-0176 SI4 対応。
 *            2006/05/04 CWK2-0058 FC  対応。
 *            2006/05/08 CWK2-0209 SI4 対応。
 *            2006/05/08 CWK2-0214 SI4 対応。
 *            2006/05/09 CWK2-0221 SI4 対応。
 *            2006/05/22 CWK2-0145 SI4 対応。
 *            2006/05/29 CWK2-0067 FC, CWK2-0068 FC  対応。
 *            2006/06/27 CWK2-0066 FC  対応。
 *            2006/07/04 CWK2-0051 PT2 対応。
 *            2006/07/20 CWK2-0017 MA 対応。
 *            2006/08/03 CWK2-0079 MA 対応。
 *            2026/03/11 IV-V1-2-1 削除</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照
 * @author 2006/04/25 辻本 雅章 CWK2-0176 SI4
 * @author 2006/05/04 森 美也子 CWK2-0058 FC
 * @author 2006/05/08 辻本 雅章 CWK2-0209 SI4
 * @author 2006/05/08 辻本 雅章 CWK2-0214 SI4
 * @author 2006/05/09 森 美也子 CWK2-0221 SI4
 * @author 2006/05/22 辻本 雅章 CWK2-0145 SI4
 * @author 2006/05/29 辻本 雅章 CWK2-0067 FC, CWK2-0068 FC
 * @author 2006/06/27 和泉 龍   CWK2-0066 FC
 * @author 2006/07/04 西村 正英 CWK2-0051 PT2
 * @author 2006/07/20 山口 優   CWK2-0017 MA
 * @author 2006/08/03 武正 貴嗣 CWK2-0079 MA
 * @author 2006/02/13 松島 寿   v2_2-25 変更
 * @author 2026/03/11 久保田 萌美 IV-V1-2-1 削除
 */
public class NTTFFEContactListCL extends AbstractSupportFrame implements
// CWK2-0017 MA 修正開始
//ICsMessageListener, IMessageReceiver {
ICsMessageListener, IMessageReceiver, IMsgDialogCallBack {
// CWK2-0017 MA 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NTTFFEContactListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDに画面IDを設定する。
     */
    private static final String FUNCTION_ID = "F020300";

    /**
     * 機能名に画面名を設定する。
     */
    private static final String FUNCTION_NAME = "NTT-F/FE連絡先一覧";

    // CWK2-0066 FC 削除開始
//    /**
//     * 閉じるの確認のダイアログのメッセージＩＤです。
//     */
//    private static final String CLOSE_QUESTION_DIALOG = "CF24002";
    // CWK2-0066 FC 削除終了

    /**
     * Sophiaデータがない場合の結果番号です。
     */
    public static final String RESULT_NO_SOPHIA_DATA = "AE01";

    /**
     * ヘッダデータがない場合の結果番号です。
     */
    public static final String RESULT_NO_HEADER_DATA = "AE02";

    // CWK2-0017 MA 追加開始
    /**
     * システム異常の場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";
    // CWK2-0017 MA 追加終了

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
     * 初期表示フラグです。
     */
    private boolean initFlg = true;

    // CWK2-0209 SI4 修正開始（フラグを追加）
    /**
     * ヘッダ情報検索異常フラグです。
     */
    private boolean errHeaderFlg = false;
    // CWK2-0209 SI4 修正終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(NTTFFEContactListCL.class);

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
     * 改行コードです。
     */
    private static final String NR = ClientUtil.LINE_SEPARATOR;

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
            {"選" + NR + "択",
             "連    絡    先",
             "駆付" + NR + "要請" + NR + "連絡",
             "記事", "", "駆付け要請連絡状況", "", "", "", "", "情報連絡状況", "", "",
             "", "", "情報配信状況", "", "", ""},
            {"", "", "", "", "", "", "", "", "", "", "", "", "", "", "",
                    "", "", "", ""},
            {"", "", "", "", "", "連絡日時", "連絡結果", "連絡相手名", "連絡内容", "",
                    "連絡日時", "連絡結果", "連絡相手名", "連絡内容", "", "配信日時", "配信手段",
            // CWK2-0058 FC 修正開始
//                    "配信結果", "相手先受領"},
                  "配信結果", "メール受領確認日時"},
            // CWK2-0058 FC 修正終了
            {"", "", "", "", "", "", "", "", "", "", "", "", "", "", "",
                    "", "", "", "確認日時"}};

    /**
     * テーブルカラムヘッダの数です。
     */
    public static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    /**
     * テーブルカラムの幅です。
     */
    // CWK2-0067 FC, CWK2-0068 FC 修正開始
//    private int[] columnWidth = {33, 370, 45, 135, 0, 70, 105, 260, 250, 26, 70,
//            // CWK2-0058 FC 修正開始
////            105, 260, 250, 26, 70, 70, 105, 70};
//          105, 260, 250, 26, 70, 70, 105, 130};
//            // CWK2-0058 FC 修正終了
    private int[] columnWidth = {33, 370, 45, 132, 0, 72, 108, 192, 246, 24, 72,
            108, 192, 246, 24, 72, 60, 60, 120};
    // CWK2-0067 FC, CWK2-0068 FC 修正終了

    //  CWK2-0066 FC 削除開始
//    /**
//     * グループのヘッダの行数です。
//     */
//    private static final int DATA_HEADER_ROW = 4;
    //  CWK2-0066 FC 削除終了

    /**
     * グループ化行数です。
     */
    private static final int ROW_GROP_SIZE = 4;

    /**
     * テーブルデータ追加時の改行数です。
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
    private NTTFFEContactListCP paramCp = null;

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
     * メール1格納変数です。
     */
    private String[] mail1;

    /**
     * メール2格納変数です。
     */
    private String[] mail2;

    /**
     * メール3格納変数です。
     */
    private String[] mail3;

    //  CWK2-0066 FC 削除開始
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
    //  CWK2-0066 FC 削除終了

    /**
     * メール・電話用連絡先会社名称格納変数です。
     */
    private String[] kaisyaMailTel;

    /**
     * メール・電話用連絡先部署名称格納変数です。
     */
    private String[] busyoMailTel;

    /**
     * メール用連絡先相手名称格納変数です。
     */
    private String[] renAaiteMailTel;

    // CWK2-0066 FC 削除開始
//    /**
//     * fax用連絡先区分格納変数です。
//     */
//    private int faxRenrakuKubun = 0;
    // CWK2-0066 FC 削除終了

    /**
     * メール・電話用連絡先区分格納変数です。
     */
    private int[] telMailRenrakuKubun;

    // CWK2-0066 FC 削除開始
//    /**
//     * 電話・FAX用駆付け優先度格納変数です。
//     */
//    private String faxKaketuke = null;
    // CWK2-0066 FC 削除終了

    /**
     * メール・電話用駆付け優先度格納変数です。
     */
    private String[] mailTelKaketuke;

    // CWK2-0066 FC 削除開始
//    /**
//     * FAX用連絡先ID格納変数です。
//     */
//    private String faxRenrakuId = null;
    // CWK2-0066 FC 削除終了

    /**
     * メール・電話用連絡先ID格納変数です。
     */
    private String[] mailTelRenrakuId;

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
     * ダイアログです。
     */
    private BaseDialog dialog;

    // CWK2-0017 MA 追加開始
    /**
     * ダイアログ表示フラグです。
     */
    private boolean dialogFlg = false;
    // CWK2-0017 MA 追加終了
    /**
     * スリープ時間です。
     */
    private long sleepTime = 0;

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
     * 警報IDです。
     */
    private long paramKeihoId = NullValueConstants.LONG_NULL;

    /**
     * Timerから一定時間毎に起動されるタスクです。
     */
    private RefreshTask task = null;

    /**
     * 一定時間毎にタスクを起動するTimerです。
     */
    private Timer timer = null;

    // CWK2-0066 FC 削除開始
//    /**
//     * FAX画面間パラメータ削除契機値格納変数です。
//     */
//    private int delete = 0;
    // CWK2-0066 FC 削除終了

    // CWK2-0017 MA 削除開始
//    /**
//     * 電話ボタン非活性契機格納変数です。
//     */
//    private int telEnabledFlag = 0;
    // CWK2-0017 MA 削除終了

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
     * チェックボックスのリストです。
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

    // CWK2-0017 MA 削除開始
//    /**
//     * チェックされた連絡先の先頭行数を格納します。
//     * ここでいう行数とは、連絡先ごとのレコード（4行ひとまとまり）でなく、
//     * 純粋な1行あたりのレコードを示している。
//     * 格納手段として、Hashキーとvalueを同じ値（行数）で格納します。
//     * それにより、チェック有無で何行目がチェックされているか判断できます。
//     *
//     */
//    private Map dataMap = new HashMap();
    // CWK2-0017 MA 削除終了


    //***********************************************************************************************************//

    /**
     * セルの拡張／縮小状態をレコードのキーと関連付けて保持するマップです。
     */
    private Map hiddenCellFlgMap = new HashMap();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public NTTFFEContactListCL() {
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
//        // CWK2-0209 SI4 修正開始
////        } else if (answer == DialogConstants.OK_OPTION && initFlg) {
//        // 初期起動時、或いはヘッダ取得異常の場合画面を閉じます。
//        } else if (answer == DialogConstants.OK_OPTION && (initFlg | errHeaderFlg)) {
//        // CWK2-0209 SI4 修正終了
//            // 画面を閉じます。
//            closeActionPerformed();
//        // CWK2-0017 MA 追加開始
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
//        // CWK2-0017 MA 追加終了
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
//        // CWK2-0066 FC 追加開始
//        // 画面を閉じたことを通知する。
//        FrameFactory.close(this);
//        // CWK2-0066 FC 追加終了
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
//        paramCp = (NTTFFEContactListCP) newParameter;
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
//                checkedRecordKeys.add(record.get(NTTFFEContactListResBO.RENRAKU_KEY));
//            }
//        }
//
//        // リクエストBOを作成
//        NTTFFEContactListReqBO req = new NTTFFEContactListReqBO();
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
//            kaisyaMailTel = null;
//            busyoMailTel = null;
//            renAaiteMailTel = null;
//            mailTelKaketuke = null;
//            mailTelRenrakuId = null;
//
//            // CWK2-0017 MA 削除開始
////            // メンバ変数を初期化します。
////            dataArray.clear();
////            maxRowIndex = 0;
////            tableHaba = null;
//            // CWK2-0017 MA 削除終了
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
//            // 警報ID
//            req.setKeihoId(paramKeihoId);
//
//            // ヘッダ取得フラグをfalseにします。
//            req.setIsSelHeader(false);
//        }
//
//        // 電文ＩＤをセット
//        req.setMessageId(NTTFFEContactListReqBO.NTTFFE_CONTACT_LIST_ID);
//
//        // 共通部分を設定
//        // 東西ＯＰＣ識別ＣＤをセット
//        req.setOpcSbtCd(paramCp.getOpcSbtCd());
//
//        // 送信元機能名をセット
//        req.setSenderFunctionName(FUNCTION_NAME);
//
//        //送信機能IDをセット
//        req.setSenderFunctionId(FUNCTION_ID);
//
//        // 実行区分をセット
//        req.setExecKbn(execKbn);
//
//        // 表示情報取得処理を非同期で行うスレッド
//        SComEventThread thrd;
//        if (execKbn == EXEC_KBN_TIMER) {
//            // CWK2-0214 SI4 修正開始
////            thrd = new SComEventThread(this, req, true, false);
//            thrd = new SComEventThread(this, req, true, false, true);
//            // CWK2-0214 SI4 修正終了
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
//        // CWK2-0017 MA 追加開始
//        try {
//        // CWK2-0017 MA 追加終了
//            // レスポンスBOを取得します。
//            NTTFFEContactListResBO resBo = (NTTFFEContactListResBO) message;
//
//            // 処理結果を取得します
//            if (!resBo.isProcessResultNormal()) {
//                String errCd = resBo.getProcessResult();
//                // システムエラー、ヘッダ情報なしの場合画面を閉じます。
//                // CWK2-0209 SI4 修正開始
//                //            if (errCd.equals(ProcessResultConstants.ERROR)
//                //                    || errCd.equals(RESULT_NO_HEADER_DATA)) {
//                //                // 初期でエラー発生した場合のみ、画面を閉じます。
//                //                return;
//                //            }
//                if (errCd.equals(ProcessResultConstants.ERROR)) {
//                    // 初期でエラー発生した場合、画面を閉じます。
//                    return;
//                } else if (errCd.equals(RESULT_NO_HEADER_DATA)) {
//                    // ヘッダ取得異常の場合、画面を閉じます。
//                    errHeaderFlg = true;
//                    return;
//                }
//                // CWK2-0209 SI4 修正終了
//            }
//
//            // CWK2-0214 SI4 修正開始
//            //        if (headerInfo == null) {
//            if (resBo.getHeaderInfo() != null) {
//                // CWK2-0214 SI4 修正開始
//                // 初期表示フラグ
//                initFlg = false;
//                // ヘッダ情報を変数に格納します。
//                headerInfo = resBo.getHeaderInfo();
//                // ボタン制御
//                buttonController();
//                // エリア
//                areaTxtFid.setText((String) headerInfo
//                        .get(SComContactHeaderGetResBO.SITEN_NM));
//                // 資産管理会社
//                kannrikaisyaTxtFid.setText((String) headerInfo
//                        .get(SComContactHeaderGetResBO.SISNKAI_NM));
//                // 県域
//                kenikiTxtFid.setText((String) headerInfo
//                        .get(SComContactHeaderGetResBO.EIGYO_NM));
//                // サービスセンタ
//                serviceTxtFid.setText((String) headerInfo
//                        .get(SComContactHeaderGetResBO.SC_NM));
//                // 対応番号
//                taioubangouTxtFid.setText((String) headerInfo
//                        .get(SComContactHeaderGetResBO.TAIOU_NO));
//                // ビル
//                bilTxtFid.setText((String) headerInfo
//                        .get(SComContactHeaderGetResBO.BILL_TA_NM));
//                // ビルのツールチップ
//                bilTxtFid.setToolTipText((String) headerInfo
//                        .get(SComContactHeaderGetResBO.BILL_KNM));
//                // 画面間パラメータに対応基本IDを渡す。
//                paramTaiouId = (String) headerInfo
//                        .get(SComContactHeaderGetResBO.TAIOU_ID);
//                if (paramTaiouId != null
//                        && (new Long(paramTaiouId)).longValue() != NullValueConstants.LONG_NULL) {
//                    paramCp.setTaiouId(new Long(paramTaiouId).longValue());
//                }
//            }
//            // 対応番号
//            taioubangouTxtFid.setText((String) headerInfo
//                    .get(SComContactHeaderGetResBO.TAIOU_NO));
//
//            // 画面間パラメータに対応基本IDを渡す。
//            paramTaiouId = (String) headerInfo
//                    .get(SComContactHeaderGetResBO.TAIOU_ID);
//            if (paramTaiouId != null
//                    && (new Long(paramTaiouId)).longValue() != NullValueConstants.LONG_NULL) {
//                paramCp.setTaiouId(new Long(paramTaiouId).longValue());
//            }
//
//            // 設備情報を画面間パラメータに渡す
//            paramCp.setSotiId((String) headerInfo
//                    .get(SComContactHeaderGetResBO.SOTI_ID));
//
//            // CWK2-0017 MA 修正開始
////            // タイマー処理を開始します。
////            initTimer();
//            // メンバ変数を初期化します。
//            dataArray.clear();
//            maxRowIndex = 0;
//            tableHaba = null;
//            // CWK2-0017 MA 修正終了
//
//            // Sophiaデータがない場合は詳細行を作りません。
//            if (!resBo.getProcessResult().equals(RESULT_NO_SOPHIA_DATA)) {
//                // テーブルのデータを生成
//                createTableDate(resBo.getResult());
//            }
//
//            // 画面の再表示フラグを解除します
//            releaseDispLock();
//
//            // 再表示ボタンを活性化
//            getReDispBtn().setEnabled(true);
//
//        // CWK2-0017 MA 修正開始
//            // タイマー処理を開始します。
//            initTimer();
//        } catch (Exception ex) {
//            setErrorMsgDlg(ex);
//            dialog = BaseDialog.createDialog(this,
//                    this.getTitle(),
//                    ClientUtil.getSystemDate(),
//                    DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_ERROR,
//                    SYSTEM_ERROR_DIALOG);
//            dialogFlg = true;
//        }
//        // CWK2-0017 MA 修正終了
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
//            MHH.debug("NTT-F/FE連絡先一覧：タイマー開始 = " + sleepTime);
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
//            MHH.debug("NTT-F/FE連絡先一覧：タイマー終了");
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
//            MHH.debug("NTT-F/FE連絡先一覧：子画面からの再表示開始 = " + 0);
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
//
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
//
//            soHash.clear();
//
//            // 連絡先名登録判断変数
//            int rchek = 0;
//
//            // 既に登録済みかをチェックするための連絡先IDです。
//            soData[i] = (String) soResResult.get(NTTFFEContactListResBO.RENRAKU_KEY);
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
//            // 登録されていない場合
//            if (rchek == 0) {
//                // Sophiaデータ
//                // 連絡先ID
//                if (soResResult.get(NTTFFEContactListResBO.RENRAKU_KEY) != null) {
//                    soHash.put(NTTFFEContactListResBO.RENRAKU_KEY, soResResult.get(NTTFFEContactListResBO.RENRAKU_KEY));
//                }
//                // 会社名称
//                if (soResResult.get(NTTFFEContactListResBO.KAISYA_NM) != null) {
//                    soHash.put(NTTFFEContactListResBO.KAISYA_NM, soResResult.get(NTTFFEContactListResBO.KAISYA_NM));
//                }
//                // 部署名称
//                if (soResResult.get(NTTFFEContactListResBO.RENRAKU_NM) != null) {
//                    soHash.put(NTTFFEContactListResBO.RENRAKU_NM, soResResult.get(NTTFFEContactListResBO.RENRAKU_NM));
//                }
//                // 担当者名称
//                if (soResResult.get(NTTFFEContactListResBO.TANTO_NM) != null) {
//                    soHash.put(NTTFFEContactListResBO.TANTO_NM, soResResult.get(NTTFFEContactListResBO.TANTO_NM));
//                }
//                // 電話番号１
//                if (soResResult.get(NTTFFEContactListResBO.TEL1) != null) {
//                    soHash.put(NTTFFEContactListResBO.TEL1, soResResult.get(NTTFFEContactListResBO.TEL1));
//                }
//                // 電話番号２
//                if (soResResult.get(NTTFFEContactListResBO.TEL2) != null) {
//                    soHash.put(NTTFFEContactListResBO.TEL2, soResResult.get(NTTFFEContactListResBO.TEL2));
//                }
//                // 電話番号３
//                if (soResResult.get(NTTFFEContactListResBO.TEL3) != null) {
//                    soHash.put(NTTFFEContactListResBO.TEL3, soResResult.get(NTTFFEContactListResBO.TEL3));
//                }
//                // 電話番号４自宅
//                if (soResResult.get(NTTFFEContactListResBO.TANTO_TEL) != null) {
//                    soHash.put(NTTFFEContactListResBO.TANTO_TEL, soResResult.get(NTTFFEContactListResBO.TANTO_TEL));
//                }
//                // FAX
//                if (soResResult.get(NTTFFEContactListResBO.FAX) != null) {
//                    soHash.put(NTTFFEContactListResBO.FAX, soResResult.get(NTTFFEContactListResBO.FAX));
//                }
//                // メール
//                if (soResResult.get(NTTFFEContactListResBO.MAIL1) != null) {
//                    soHash.put(NTTFFEContactListResBO.MAIL1, soResResult.get(NTTFFEContactListResBO.MAIL1));
//                }
//                if (soResResult.get(NTTFFEContactListResBO.MAIL2) != null) {
//                    soHash.put(NTTFFEContactListResBO.MAIL2, soResResult.get(NTTFFEContactListResBO.MAIL2));
//                }
//                if (soResResult.get(NTTFFEContactListResBO.MAIL3) != null) {
//                    soHash.put(NTTFFEContactListResBO.MAIL3, soResResult.get(NTTFFEContactListResBO.MAIL3));
//                }
//                // 記事
//                if (soResResult.get(NTTFFEContactListResBO.KIJI) != null) {
//                    soHash.put(NTTFFEContactListResBO.KIJI, soResResult.get(NTTFFEContactListResBO.KIJI));
//                }
//
//                // 記事の配列数を数えます。
//                if (soHash.get(NTTFFEContactListResBO.KIJI) != null) {
//                    String[] kiji = StringSplitter.split((String) soHash
//                            .get(NTTFFEContactListResBO.KIJI), 20, NR);
//                    intKiji = kiji.length;
//                }
//
//                // 要請順位を設定します。
//                if (soResResult.containsKey(NTTFFEContactListResBO.KAKETUKE_PRIORITY)) {
//                    // 要請順位
//                    soHash.put(NTTFFEContactListResBO.KAKETUKE_PRIORITY,
//                            soResResult.get(NTTFFEContactListResBO.KAKETUKE_PRIORITY));
//                }
//
//                // 連絡区分を設定します。
//                if (soResResult.containsKey(NTTFFEContactListResBO.RENRAKU_KBN)) {
//                    // 連絡区分
//                    soHash.put(NTTFFEContactListResBO.RENRAKU_KBN,
//                            soResResult.get(NTTFFEContactListResBO.RENRAKU_KBN));
//                }
//
//                for (int len = 0; 2 >= len; len++) {
//                    // nopsデータ
//                    // 連絡日時
//                    if (noResult.get(NTTFFEContactListResBO.RENRAKU_DT + len) != null) {
//                        soHash.put(NTTFFEContactListResBO.RENRAKU_DT + len, noResult
//                                .get(NTTFFEContactListResBO.RENRAKU_DT + len));
//                    }
//                    // 連絡結果
//                    soHash.put(NTTFFEContactListResBO.RENRAKU_KEKA + len, noResult
//                            .get(NTTFFEContactListResBO.RENRAKU_KEKA + len));
//                    // 連絡相手名称
//                    if (noResult.get(NTTFFEContactListResBO.RENRAKU_AITE_NM + len) != null) {
//                        soHash.put(NTTFFEContactListResBO.RENRAKU_AITE_NM + len,
//                                noResult.get(NTTFFEContactListResBO.RENRAKU_AITE_NM  + len));
//                    }
//                    // 連絡内容
//                    if (noResult.get(NTTFFEContactListResBO.RENRAKU_NAIYO + len) != null) {
//                        soHash.put(NTTFFEContactListResBO.RENRAKU_NAIYO + len, noResult
//                                .get(NTTFFEContactListResBO.RENRAKU_NAIYO + len));
//                    }
//                    // 連絡内容の配列数を数えます。
//                    if (soHash.get(NTTFFEContactListResBO.RENRAKU_NAIYO + len) != null) {
//                        // CWK2-0221 SI4 修正開始
////                        String[] naiyo = StringSplitter.split((String) soHash
////                                .get(NTTFFEContactListResBO.RENRAKU_NAIYO + len),
////                                    40, NR);
//                        String[] naiyo = null;
//                        String renrakuNaiyo = (String)soHash
//                            .get(NTTFFEContactListResBO.RENRAKU_NAIYO + len);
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
//                    // 配信手段
//                    if (noResult.get(NTTFFEContactListResBO.SOSHIN_CD + len) != null) {
//                        soHash.put(NTTFFEContactListResBO.SOSHIN_CD + len, noResult
//                                .get(NTTFFEContactListResBO.SOSHIN_CD + len));
//                    }
//                    // NG要因
//                    soHash.put(NTTFFEContactListResBO.NG_YOUIN + len, noResult
//                            .get(NTTFFEContactListResBO.NG_YOUIN + len));
//                    // 自動・手動区分
//                    if (noResult.get(NTTFFEContactListResBO.AUTO_KBN_CD + len) != null) {
//                        soHash.put(NTTFFEContactListResBO.AUTO_KBN_CD + len, noResult
//                                .get(NTTFFEContactListResBO.AUTO_KBN_CD + len));
//                    }
//                    if (len == 2) {
//                        // 受領確認日時
//                        if (noResult.get(NTTFFEContactListResBO.AUDI_JRYO_DT + len) != null) {
//                            soHash.put(NTTFFEContactListResBO.AUDI_JRYO_DT + len,
//                                    noResult.get(NTTFFEContactListResBO.AUDI_JRYO_DT
//                                        + len));
//                        }
//                    }
//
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
//
//        // CWK2-0017 MA 追加行
//        reInitialize(bufferTable);
//        // 詳細行一時格納変数からNULLを取り除きます。
//        int i = 0;
//        for (int y = 0; array.size() > y; y++) {
//            if ((array.get(y)) != null) {
//                dataArray.add(i, array.get(y));
//                i++;
//            }
//        }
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
//        this.setTitle("NTT-F/FE連絡先一覧  ");
//
//        // 実行時及び本番環境ではコメントアウト(VisualEditor編集用)
//        //this.setBounds(0, 0, 888, 535);
//        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 888, 572));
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
        return label4;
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
        if (label6 == null) {
            label6 = new BaseLabel();
            label6.setBounds(270, 100, 85, 25);
            label6.setText("資産管理会社：");
        }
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
     * @param e アクションイベント
     */
    protected void closeButtonActionPerformed(ActionEvent e) {
      // IV-V1-2-1 削除行
        closeActionPerformed();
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
//                    telBtnActnPerformed(e);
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
     * @param e アクションイベント
     */
    protected void telBtnActnPerformed(ActionEvent e) {
      // IV-V1-2-1 削除開始
//        // CWK2-0017 MA 修正開始
//        // チェックされているレコードを取得します。
//        if (checkBoxList != null) {
//            // 電話画面のパラメータをセットします。
//            TelContactNTTCP telCp = new TelContactNTTCP();
//            // 東西OPC識別CDを設定します。
//            telCp.setOpcSbtCd(paramCp.getOpcSbtCd());
//
//            // 対応基本IDをセットします。
//            telCp.setTaiouId(paramCp.getTaiouId());
//            // ビルIDをセットします。
//            telCp.setBillId(paramCp.getBillId());
//            // 画面IDをセットします。
//            telCp.setGamenId(paramCp.getGamenId());
//            // 警報IDをセットします。
//            telCp.setKeihoId(paramCp.getKeihoId());
//            // エリア
//            if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//                telCp.setSitenCd(paramCp.getSitenCd());
//            }
//            // 県域
//            if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//                telCp.setEigyoCd(paramCp.getEigyoCd());
//            }
//            // サービスセンタ
//            if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//                telCp.setScCd(paramCp.getScCd());
//            }
//            // 監視装置ID
//            if (paramCp.getSotiId() != null) {
//                telCp.setSotiId(paramCp.getSotiId());
//            }
//
//            // 連絡先相手名称
//            String[] paramRenAite = new String[100];
//            // 連絡先部署名称
//            String[] paramBusyo = new String[100];
//            // 連絡先会社名称
//            String[] paramRenKaisya = new String[100];
//            // 連絡先区分
//            int[] paramRenKubun = new int[100];
//            // 電話自宅
//            String[] paramTelHome = new String[100];
//            // 電話携帯
//            String[] paramTelMobile = new String[100];
//            // 電話会社夜
//            String[] paramTelCompyNight = new String[100];
//            // 電話会社昼
//            String[] paramTelCompyDay = new String[100];
//            // 連絡先ID
//            String[] paramRenrakuId = new String[100];
//            // 駆付け順位
//            int[] paramKaketuke = new int[100];
//            // カウンター
//            int cnt = 0;
//            for (int i = 0; i < checkBoxList.size(); i++) {
//                BaseCheckBox wkChkBox = (BaseCheckBox) checkBoxList.get(i);
//                if (wkChkBox.isSelected()) {
//                    Map record = (Map)dataArray.get(i);
//                    // 連絡相手名称をセットします。
//                    paramRenAite[cnt] = SComFomatter.convertToNull(
//                            (String) record.get(NTTFFEContactListResBO.TANTO_NM));
//                    // 連絡部署名をセットします。
//                    paramBusyo[cnt] = SComFomatter.convertToNull(
//                            (String) record.get(NTTFFEContactListResBO.RENRAKU_NM));
//                    // 連絡会社名をセットします。
//                    paramRenKaisya[cnt] = SComFomatter.convertToNull(
//                            (String) record.get(NTTFFEContactListResBO.KAISYA_NM));
//                    // 連絡先IDをセットします。
//                    paramRenrakuId[cnt] = (String) record.get(NTTFFEContactListResBO.RENRAKU_KEY);
//                    // 連絡先区分をセットします。
//                    paramRenKubun[cnt] = getAliceRenrakuKbn(Integer.parseInt(
//                            (String) record.get(NTTFFEContactListResBO.RENRAKU_KBN)));
//                    // 自宅電話番号をセットします。
//                    paramTelHome[cnt] = (String) record.get(NTTFFEContactListResBO.TANTO_TEL);
//                    // 携帯電話番号をセットします。
//                    paramTelMobile[cnt] = (String) record.get(NTTFFEContactListResBO.TEL3);
//                    // 連絡先番号（夜）をセットします。
//                    paramTelCompyNight[cnt] = (String) record.get(NTTFFEContactListResBO.TEL2);
//                    // 連絡先番号（昼）をセットします。
//                    paramTelCompyDay[cnt] = (String) record.get(NTTFFEContactListResBO.TEL1);
//                    // 駆付け順位をセットします。
//                    if (record.containsKey(NTTFFEContactListResBO.KAKETUKE_PRIORITY)) {
//                        paramKaketuke[cnt] = ((Integer)record.get(NTTFFEContactListResBO.KAKETUKE_PRIORITY)).intValue();
//                    } else {
//                        paramKaketuke[cnt] = NullValueConstants.INT_NULL;
//                    }
//
//
//                    cnt++;
//                    if (100 == cnt) {
//                        break;
//                    }
//                }
//            }
//            // 連絡相手名称をセットします。
//            telCp.setRenrakuAiteNm(paramRenAite);
//            // 連絡部署名をセットします。
//            telCp.setRenrakuBumnNm(paramBusyo);
//            // 連絡会社名をセットします。
//            telCp.setRenrakuCompNm(paramRenKaisya);
//            // 連絡先IDをセットします。
//            telCp.setRenrakuId(paramRenrakuId);
//            // 連絡先区分をセットします。
//            telCp.setRenrakuKbn(paramRenKubun);
//            // 自宅電話番号をセットします。
//            telCp.setTelHome(paramTelHome);
//            // 携帯電話番号をセットします。
//            telCp.setTelMobile(paramTelMobile);
//            // 連絡先番号（昼）をセットします。
//            telCp.setTelCompNight(paramTelCompyNight);
//            // 連絡先番号（夜）をセットします。
//            telCp.setTelCompDay(paramTelCompyDay);
//            // 0報連絡優先順をセットします。
//            telCp.setYusenJun(paramKaketuke);
//            if (MHH.isDebug()) {
//                MHH.debug("NTT-F/FE連絡先一覧→電話連絡:" + telCp.toString());
//            }
//
//            // 電話連絡画面を起動します。
//            TelContactNTTCL telCl = new TelContactNTTCL();
//            if (!telCl.isVisible()) {
//                telCl.receiveParameter(telCp);
//                telCl.setVisible(true);
//            }
//        }
//
////        // 連絡先相手名称
////        String[] paramRenAite = new String[100];
////        // 連絡先部署名称
////        String[] paramBusyo = new String[100];
////        // 連絡先会社名称
////        String[] paramRenKaisya = new String[100];
////        // 連絡先区分
////        int[] paramRenKubun = new int[100];
////        // 電話自宅
////        String[] paramTelHome = new String[100];
////        // 電話携帯
////        String[] paramTelMobile = new String[100];
////        // 電話会社夜
////        String[] paramTelCompyNight = new String[100];
////        // 電話会社昼
////        String[] paramTelCompyDay = new String[100];
////        // 連絡先ID
////        String[] paramRenrakuId = new String[100];
////        // 駆付け順位
////        int[] paramKaketuke = new int[100];
////
////        int y = 0;
////        // 電話画面のパラメータをセットします。
////        for (int i = 0; maxRowIndex - 1 > i; i++) {
////
////            if (y == 100) {
////                break;
////            }
////
////            if (mailTelRenrakuId[i] != null) {
////                paramRenAite[y] = SComFomatter.convertToNull(renAaiteMailTel[i]);
////                paramBusyo[y] = SComFomatter.convertToNull(busyoMailTel[i]);
////                paramRenKaisya[y] = SComFomatter.convertToNull(kaisyaMailTel[i]);
////                paramRenKubun[y] = telMailRenrakuKubun[i];
////                paramTelHome[y] = tel4[i];
////                paramTelMobile[y] = tel3[i];
////                paramTelCompyNight[y] = tel2[i];
////                paramTelCompyDay[y] = tel1[i];
////                paramRenrakuId[y] = mailTelRenrakuId[i];
////                paramKaketuke[y] = Integer.parseInt(mailTelKaketuke[i]);
////
////                y++;
////            }
////        }
////
////        if (y != 0) {
////            // 対応基本IDをセットします。
////            TelContactNTTCP telCp = new TelContactNTTCP();
////
////            // 東西OPC識別CDを設定します。
////            telCp.setOpcSbtCd(paramCp.getOpcSbtCd());
////            // 対応基本IDをセットします。
////            telCp.setTaiouId(paramCp.getTaiouId());
////            // 画面IDをセットします。
////            telCp.setGamenId(paramCp.getGamenId());
////            // 警報IDをセットします。
////            telCp.setKeihoId(paramCp.getKeihoId());
////            // 連絡相手名称をセットします。
////            telCp.setRenrakuAiteNm(paramRenAite);
////            // 連絡部署名をセットします。
////            telCp.setRenrakuBumnNm(paramBusyo);
////            // 連絡会社名をセットします。
////            telCp.setRenrakuCompNm(paramRenKaisya);
////            // 連絡先IDをセットします。
////            telCp.setRenrakuId(paramRenrakuId);
////            // 連絡先区分をセットします。
////            telCp.setRenrakuKbn(paramRenKubun);
////            // 添付ファイル数をセットします。
////            telCp.setTempFileCnt(paramCp.getTempFileCnt());
////            // 駆付け要請順位をセットします。
////            telCp.setYusenJun((paramKaketuke));
////            // 自宅電話番号をセットします。
////            telCp.setTelHome(paramTelHome);
////            // 携帯電話番号をセットします。
////            telCp.setTelMobile(paramTelMobile);
////            // 電話会社昼間をセットします。
////            telCp.setTelCompNight(paramTelCompyNight);
////            // 電話会社夜間をセットします。
////            telCp.setTelCompDay(paramTelCompyDay);
////            // エリア
////            if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
////                telCp.setSitenCd(paramCp.getSitenCd());
////            }
////            // 県域
////            if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
////                telCp.setEigyoCd(paramCp.getEigyoCd());
////            }
////            // サービスセンタ
////            if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
////                telCp.setScCd(paramCp.getScCd());
////            }
////            // 監視装置ID
////            if (paramCp.getSotiId() != null) {
////                telCp.setSotiId(paramCp.getSotiId());
////            }
////            // ビル名称
////            if (paramCp.getBillTaNm() != null) {
////                telCp.setBillTaNm(SComFomatter.convertToNull(paramCp.getBillTaNm()));
////            }
////            // 設置フロアＣＤ
////            if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
////                telCp.setFloorCd(paramCp.getFloorCd());
////            }
////            // 設置フロア名称
////            if (paramCp.getFloorTaNm() != null) {
////                telCp.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
////            }
////            // 警報内容
////            if (paramCp.getKeihouTaNm() != null) {
////                telCp.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
////            }
////            // 警報種別
////            if (paramCp.getKeihousbtNm() != null) {
////                telCp.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
////            }
////            // 資産管理事業所ＣＤ
////            if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
////                telCp.setSisnjgshCd(paramCp.getSisnjgshCd());
////            }
////            // 資産管理会社ＣＤ（ビル）
////            if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
////                telCp.setSisnkaiCd(paramCp.getSisnkaiCd());
////            }
////            // 資産管理会社ＣＤ（混在）
////            if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
////                telCp.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
////            }
////            // 資産管理会社名称（混在）
////            if (paramCp.getSisnkaiTaNm() != null) {
////                telCp.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
////            }
////            // 対応分類名称
////            if (paramCp.getTaioubunruiNm() != null) {
////                telCp.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
////            }
////            // 対応装置名称
////            if (paramCp.getTaiouSotNm() != null) {
////                telCp.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
////            }
////            // ビルID
////            if (paramCp.getBillId() != null) {
////                telCp.setBillId(paramCp.getBillId());
////            }
////            if (MHH.isDebug()) {
////                MHH.debug("NTT-F/FE連絡先一覧→電話連絡:" + telCp.toString());
////            }
////
////            TelContactNTTCL telCl = new TelContactNTTCL();
////            telCl.receiveParameter(telCp);
////            if (!telCl.isVisible()) {
////                telCl.setVisible(true);
////            }
////        }
//        // CWK2-0017 MA 修正終了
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
//                    faxBtnActnPerformed(e);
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
     * @param e アクションイベント
     */
    protected void faxBtnActnPerformed(ActionEvent e) {
      // IV-V1-2-1 削除開始
//        // CWK2-0017 MA 修正開始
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
//                            (String) record.get(NTTFFEContactListResBO.TANTO_NM)));
//                    // 連絡部署名をセットします。
//                    faxParam.setRenrakuBumnNm(SComFomatter.convertToNull(
//                            (String) record.get(NTTFFEContactListResBO.RENRAKU_NM)));
//                    // 連絡会社名をセットします。
//                    faxParam.setRenrakuCompNm(SComFomatter.convertToNull(
//                            (String) record.get(NTTFFEContactListResBO.KAISYA_NM)));
//                    // 連絡先IDをセットします。
//                    faxParam.setRenrakuId((String) record.get(NTTFFEContactListResBO.RENRAKU_KEY));
//                    // 連絡先区分をセットします。
//                    faxParam.setRenrakuKbn(getAliceRenrakuKbn(Integer.parseInt(
//                            (String) record.get(NTTFFEContactListResBO.RENRAKU_KBN))));
//                    // FAX番号をセットします。
//                    faxParam.setFaxNum((String) record.get(NTTFFEContactListResBO.FAX));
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
//                        MHH.debug("NTT-F/FE連絡先一覧→FAX送信:" + faxParam.toString());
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
////                // FAX画面のパラメータをセットします。
////                FaxContactCP faxParam = new FaxContactCP();
////
////                // 東西OPC識別CDを設定します。
////                faxParam.setOpcSbtCd(paramCp.getOpcSbtCd());
////                // CWK2-0145 SI4 修正開始
////                // 対応基本IDをセットします。
//////                faxParam.setTaiouId(paramCp.getTaiouId());
////                // 送信情報データ数
////                int dataCnt = 1;
////                // 送信情報
////                faxParam.setTransmitInfo(getFaxTrnsInfo(dataCnt));
////                // CWK2-0145 SI4 修正終了
////                // ビルIDをセットします。
////                faxParam.setBillId(paramCp.getBillId());
////                // 画面IDをセットします。
////                faxParam.setGamenId(paramCp.getGamenId());
////                // 警報IDをセットします。
////                faxParam.setKeihoId(paramCp.getKeihoId());
////                // FAX番号をセットします。
////                faxParam.setFaxNum(fax[i]);
////                // 連絡相手名称をセットします。
////                faxParam.setRenrakuAiteNm(SComFomatter.convertToNull(renAaiteMailTel[i]));
////                // 連絡部署名称をセットします。
////                faxParam.setRenrakuBumnNm(SComFomatter.convertToNull(busyoMailTel[i]));
////                // 連絡会社名称をセットします。
////                faxParam.setRenrakuCompNm(SComFomatter.convertToNull(kaisyaMailTel[i]));
////                // 連絡先IDをセットします。
////                faxParam.setRenrakuId(mailTelRenrakuId[i]);
////                // 連絡先区分をセットします。
////                faxParam.setRenrakuKbn(telMailRenrakuKubun[i]);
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
////                // CWK2-0145 SI4 修正開始
////                // 号器をセットします。
//////                if (headerInfo != null) {
//////                    // 号器をセットします。
//////                    if (headerInfo.get(SComContactHeaderGetResBO.GOKI) != null) {
//////                        faxParam.setGoki(Integer.parseInt((String) headerInfo.get(SComContactHeaderGetResBO.GOKI)));
//////                    }
//////                }
////                // CWK2-0145 SI4 修正終了
////                // 対応画面からの遷移したことを示すフラグをセットします。
////                faxParam.setTaiouGamenFlg(true);
////                // CWK2-0145 SI4 修正開始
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
////                // CWK2-0145 SI4 修正終了
////                // 監視装置ID
////                if (paramCp.getSotiId() != null) {
////                    faxParam.setSotiId(paramCp.getSotiId());
////                }
////                // CWK2-0145 SI4 修正開始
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
////                // CWK2-0145 SI4 修正終了
////
////                if (MHH.isDebug()) {
////                    MHH.debug("NTT-F/FE連絡先一覧→FAX送信:" + faxParam.toString());
////                }
////
////                // FAX画面を起動します。
////                FaxContactCL faxCL = new FaxContactCL();
////                // CWK2-0176 SI4 修正開始
//////                faxCL.receiveParameter(this, faxParam);
////                faxCL.receiveParameter(faxParam);
////                // CWK2-0176 SI4 修正開始
////                if (!faxCL.isVisible()) {
////                    faxCL.setVisible(true);
////                }
////            }
////        }
//        // CWK2-0017 MA 修正終了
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
//                    mailBtnActnPerformed(e);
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
     * @param e アクションイベント
     */
    protected void mailBtnActnPerformed(ActionEvent e) {
      // IV-V1-2-1 削除開始
//        // CWK2-0017 MA 修正開始
//        // チェックされているレコードを取得します。
//        if (checkBoxList != null) {
//            for (int i = 0; i < checkBoxList.size(); i++) {
//                BaseCheckBox wkChkBox = (BaseCheckBox) checkBoxList.get(i);
//                if (wkChkBox.isSelected()) {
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
//                    mailCp.setMailAddress(0, (String) record.get(NTTFFEContactListResBO.MAIL1));
//                    // メールアドレスをセットします。
//                    mailCp.setMailAddress(1, (String) record.get(NTTFFEContactListResBO.MAIL2));
//                    // メールアドレスをセットします。
//                    mailCp.setMailAddress(2, (String) record.get(NTTFFEContactListResBO.MAIL3));
//                    // 連絡相手名称をセットします。
//                   mailCp.setRenrakuAiteNm(SComFomatter.convertToNull(
//                            (String) record.get(NTTFFEContactListResBO.TANTO_NM)));
//                    // 連絡部署名をセットします。
//                    mailCp.setRenrakuBumnNm(SComFomatter.convertToNull(
//                            (String) record.get(NTTFFEContactListResBO.RENRAKU_NM)));
//                    // 連絡会社名をセットします。
//                    mailCp.setRenrakuCompNm(SComFomatter.convertToNull(
//                            (String) record.get(NTTFFEContactListResBO.KAISYA_NM)));
//                    // 連絡先IDをセットします。
//                    mailCp.setRenrakuId((String) record.get(NTTFFEContactListResBO.RENRAKU_KEY));
//                    // 連絡先区分をセットします。
//                    mailCp.setRenrakuKbn(getAliceRenrakuKbn(Integer.parseInt(
//                            (String) record.get(NTTFFEContactListResBO.RENRAKU_KBN))));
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
//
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
//
//                    // 送信情報データ数
//                    int dataCnt = 1;
//                    // 送信情報
//                    mailCp.setTransmitInfo(getMailTrnsInfo(dataCnt));
//
//                    if (MHH.isDebug()) {
//                        MHH.debug("NTT-F/FE連絡先一覧→メール送信:" + mailCp.toString());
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
////                // メール連絡画面のパラメータをセットします。
////                MailContactCP mailCp = new MailContactCP();
////
////                // 東西OPC識別CDを設定します。
////                mailCp.setOpcSbtCd(paramCp.getOpcSbtCd());
////                // CWK2-0145 SI4 修正開始
//////                // 対応基本IDをセットします。
//////                mailCp.setTaiouId(paramCp.getTaiouId());
////                // 送信情報データ数
////                final int dataCnt = 1;
////                // 送信情報
////                mailCp.setTransmitInfo(getMailTrnsInfo(dataCnt));
////                // CWk2-0145 SI4 修正終了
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
////                // 連絡相手名をセットします。
////                mailCp.setRenrakuAiteNm(SComFomatter.convertToNull(renAaiteMailTel[i]));
////                // 連絡部署名をセットします。
////                mailCp.setRenrakuBumnNm(SComFomatter.convertToNull(busyoMailTel[i]));
////                // 連絡会社名をセットします。
////                mailCp.setRenrakuCompNm(SComFomatter.convertToNull(kaisyaMailTel[i]));
////                // 連絡先IDをセットします。
////                mailCp.setRenrakuId(mailTelRenrakuId[i]);
////                // 連絡先区分をセットします。
////                mailCp.setRenrakuKbn(telMailRenrakuKubun[i]);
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
////                // CWK2-0145 SI4 修正開始
////                // 号器をセットします。
//////                if (headerInfo != null) {
//////                    // 号器をセットします。
//////                    if (headerInfo.get(SComContactHeaderGetResBO.GOKI) != null) {
//////                        mailCp.setGoki(Integer.parseInt((String) headerInfo.get(SComContactHeaderGetResBO.GOKI)));
//////                    }
//////                }
////                // CWK2-0145 SI4 修正終了
////                // 対応画面からの遷移したことを示すフラグをセットします。
////                mailCp.setTaiouGamenFlg(true);
////                // CWK2-0145 SI4 修正開始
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
//////                    mailCp.setFloorTaNm(paramCp.getFloorTaNm());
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
////                // CWK2-0145 SI4 修正終了
////                // 監視装置ID
////                if (paramCp.getSotiId() != null) {
////                    mailCp.setSotiId(paramCp.getSotiId());
////                }
////
////                if (MHH.isDebug()) {
////                    MHH.debug("NTT-F/FE連絡先一覧→メール送信:" + mailCp.toString());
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
//        // CWK2-0017 MA 修正終了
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
//                    reDispBtnActnPerformed(e);
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return reDispBtn;
      return null;
    }

    /**
     * <p>[概 要] 再表示ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    protected void reDispBtnActnPerformed(ActionEvent e) {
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
//                    contactListBtnActnPerformed(e);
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
     * @param e アクションイベント
     */
    protected void contactListBtnActnPerformed(ActionEvent e) {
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
//        contactCp.setRenrakuKbn(RenrakuKbnCdConstants.NTTFFE_ORGANIZATION);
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
//            if (headerInfo.get(SComContactHeaderGetResBO.GOKI) != null) {
//                // 号器をセットします。
//                contactCp.setGoki(Integer.parseInt((String) headerInfo.get(SComContactHeaderGetResBO.GOKI)));
//            }
//            if (headerInfo.get(SComContactHeaderGetResBO.FLOOR_CD) != null) {
//                // フロアをセットします。
//                contactCp.setFloorCd(Integer.parseInt((String) headerInfo.get(SComContactHeaderGetResBO.FLOOR_CD)));
//            }
//        }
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
//        // 対応画面からの遷移したことを示すフラグをセットします。
//        contactCp.setTaiouGamenFlg(true);
//
//        if (MHH.isDebug()) {
//            MHH.debug("NTT-F/FE連絡先一覧→連絡先一覧:" + contactCp.toString());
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
//            table.setVertSBDisplay(JCTableEnum.SBDISPLAY_AS_NEEDED);
//            table.setSelectionPolicy(JCTableEnum.SELECT_NONE);
//            table.setEnabled(true);
//            table.setVisible(true);
//            table.setBounds(29, 137, 824, 353);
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
//            table2.setVertSBDisplay(JCTableEnum.SBDISPLAY_AS_NEEDED);
//            table2.setSelectionPolicy(JCTableEnum.SELECT_NONE);
//            table2.setEnabled(true);
//            table2.setVisible(false);
//            table2.setBounds(29, 137, 824, 353);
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
//
//        int rowCnt = 0;
//        long endRow = TABLE_COLUMN_HEDAER.length;
//
//        while (rowCnt <= endRow) {
//            for (int i = 0; i < TABLE_COLUMN_SIZE; i++) {
//                if (rowCnt == 0) {
//                    if (i == 0 || i == 1 || i == 2 || i == 3) {
//                        if (i == 3) {
//                            target.addSpannedRange(new JCCellRange(rowCnt, i, 3, i + 1));
//                        } else {
//                            // セルの結合
//                            target.addSpannedRange(new JCCellRange(rowCnt, i, 3, i));
//                        }
//                    } else if (i == 5) {
//                        // セルの結合
//                        target.addSpannedRange(new JCCellRange(rowCnt, i, 1, 9));
//                    } else if (i == 10) {
//                        // セルの結合
//                        target.addSpannedRange(new JCCellRange(rowCnt, i, 1, 14));
//                    } else if (i == 15) {
//                        // セルの結合
//                        target.addSpannedRange(new JCCellRange(rowCnt, i, 1, 18));
//                    }
//                } else if (rowCnt == 2) {
//                    if ((i < 19) && (i > 4)) {
//                        // 連絡内容は結合します。
//                        if (i == 8 || i == 9 || i == 13 || i == 14) {
//                            if (i == 8 || i == 13) {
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
//        // 初期表示処理を行います。
//        target.repaint();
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
//        // CWK2-0017 MA 削除開始
////        // スパンレンジ（セルの結合情報）をヘッダ以外の場合はセルの結合情報を削除します。
////        Collection con = target.getSpannedRanges();
////        if (con != null) {
////            Iterator itr = con.iterator();
////            while (itr.hasNext()) {
////                JCCellRange range = ( JCCellRange )itr.next();
////                if (range.start_row >= startRow) {
////                    target.removeSpannedRange(range);
////                }
////
////            }
////        }
//        // CWK2-0017 MA 削除終了
//        // 行グループの件数分繰り返す
//        for (int i = 0; i < dataArray.size(); i++) {
//            endRow = startRow + ROW_GROP_SIZE - 1;
//            // 結合を設定します。
//            target.addSpannedRange(new JCCellRange(startRow, 0, endRow, 0));
//            // スタート行数に行グループの行数を加えます。
//            startRow += target.getTableRowGroup(i).getGroupRowCount();
//        }
//        // 初期表示処理を行います。
//        target.repaint();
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
      @param target テーブル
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
//                if ((j == 0 || j == 1 || j == 3 || j == 5 || j == 10 || j == 15)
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
//                    if (j != 4) {
//                        cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_RIGHT;
//                    }
//                } else if (i == 0 || i == 2 && (j == 2 || j == 3)) {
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
//                } else if (i == 2 && ((j < 19) && (j > 4))) {
//                    // 6行目以降なら上下ボーダーあり
//                    cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_BOTTOM
//                            | JCTableEnum.BORDERSIDE_TOP;
//                    // 垂直位置を中央に設定
//                    cellStyle.setVerticalAlignment(BaseLabel.CENTER);
//                    if (j != 4) {
//                        // 左のボーダー有り設定
//                        cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_LEFT;
//                        if (j != 3) {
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
//                if (j == 2 || j == 4) {
//                    cellStyle.setVerticalAlignment(BaseLabel.CENTER);
//                    cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_LEFT
//                            | JCTableEnum.BORDERSIDE_BOTTOM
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

    // CWK2-0017 MA 追加開始
    /**
     * <p>[概 要] テーブルの明細行を初期化します。</p>
     * <p>[詳 細] テーブルデータの初期化、結合の解除を行います。</p>
     * <p>[備 考] 再表示契機で行います。</p>
     * <p>        CWK2-0017 MA対応により追加。</p>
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
    // CWK2-0017 MA 追加終了

    /**
     * <p>[概 要] テーブルの明細行を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target テーブル
     */
    private void createTableData(BaseTable target) {
      // IV-V1-2-1 削除開始
//      
//        // CWK2-0017 MA 削除開始
////        // テーブルのデータを初期化します。
////        target.removeAllData();
////
////        target.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//        // CWK2-0017 MA 削除終了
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
//        // 電話用連絡先区分格納変数のサイズを決めます。
//        telMailRenrakuKubun = new int[Integer.valueOf(
//                String.valueOf(maxRowIndex)).intValue()];
//        // 電話1格納変数のサイズを決めます。
//        tel1 = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//                .intValue()];
//        // 電話2格納変数のサイズを決めます。
//        tel2 = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//                .intValue()];
//        // 電話3格納変数のサイズを決めます。
//        tel3 = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//                .intValue()];
//        // 電話4格納変数のサイズを決めます。
//        tel4 = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//                .intValue()];
//        // メール1格納変数のサイズを決めます。
//        mail1 = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//                .intValue()];
//        // メール2格納変数のサイズを決めます。
//        mail2 = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//                .intValue()];
//        // メール3格納変数のサイズを決めます。
//        mail3 = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//                .intValue()];
//        // メール用会社格納変数のサイズを決めます。
//        kaisyaMailTel = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//                .intValue()];
//        // メール用部署格納変数のサイズを決めます。
//        busyoMailTel = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//                .intValue()];
//        // メール用担当者格納変数のサイズを決めます。
//        renAaiteMailTel = new String[Integer.valueOf(
//                String.valueOf(maxRowIndex)).intValue()];
//        // メール用0報連絡優先順位格納変数のサイズを決めます。
//        mailTelKaketuke = new String[Integer.valueOf(
//                String.valueOf(maxRowIndex)).intValue()];
//        // メール用連絡先ID格納変数のサイズを決めます。
//        mailTelRenrakuId = new String[Integer.valueOf(
//                String.valueOf(maxRowIndex)).intValue()];
//
//        // FAX格納変数のサイズを決めます。
//        fax = new String[Integer.valueOf(String.valueOf(maxRowIndex))
//                .intValue()];
//
//        // 行の広がる幅を決定します。
//        tableHaba = new int[Integer.valueOf(String.valueOf(maxRowIndex))
//                .intValue()];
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
//            // 画面間パラメータにNullをセットします。
//            telMailRenrakuKubun[i] = 0;
//            tel1[i] = null;
//            tel2[i] = null;
//            tel3[i] = null;
//            tel4[i] = null;
//            mail1[i] = null;
//            mail2[i] = null;
//            mail3[i] = null;
//            kaisyaMailTel[i] = null;
//            busyoMailTel[i] = null;
//            renAaiteMailTel[i] = null;
//            mailTelKaketuke[i] = null;
//            mailTelRenrakuId[i] = null;
//            fax[i] = null;
//
//            // データリストからHashMapを取得します。
//            final HashMap soHash = (HashMap) dataArray.get(dataflag);
//
//            // データリストから1行の行数を取り出します。
//            rowGropSize = Integer.parseInt((String) soHash
//                    .get("MAX_ROW_INDEX"));
//
//            // カラム数を指定して、行のインスタンスを作成
//            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//            tablerow.setHeight(ROW_HEIGHT);
//
//            String key = soHash.get(NTTFFEContactListResBO.RENRAKU_KEY).toString();
//            // セルを拡張するか、縮小するかのフラグです。
//            boolean hiddenFlg = true;
//            if (hiddenCellFlgMap.containsKey(key)) {
//                // キーが存在するならばマップに格納されたフラグを設定
//                hiddenFlg = ((Boolean)hiddenCellFlgMap.get(key)).booleanValue();
//            } else {
//                // キーが存在しないならば縮小表示とする
//                hiddenFlg = true;
//            }
//            if (MHH.isDebug()) {
//                MHH.debug("[" + key + "]のレコードは" + (!hiddenFlg ? "拡張" : "縮小") + "表示します。");
//            }
//
//            for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
//
//                // データをセット
//                if (j == 0 && columnData.getGroupRowCount() == 0) {
//                    // チェックボックスだった場合
//                    // チェックボックスを作成。
//                    final BaseCheckBox checkBox = new BaseCheckBox();
//                    // チェックボックスを非選択状態に設定
//                    checkBox.setSelected(false);
//                    // チェックボックスを透明化に設定
//                    checkBox.setOpaque(false);
//                    // サイズを設定
//                    checkBox.setSize(20, 15);
//                    // CWK2-0017 MA 削除開始
////                   // ｊをfinalにする
////                   final int finI = i;
//                    // CWK2-0017 MA 削除終了
//
//                    // チェックボックスにアクションを追加
//                    checkBox.addActionListener(new ActionListener() {
//                        public void actionPerformed(ActionEvent e) {
//                            if (checkBox.isSelected()) {
//                                //選択の場合
//                                checkCount++;
//                            } else {
//                                //選択の場合
//                                checkCount--;
//                            }
//                            // CWK2-0017 MA 修正開始
////                            checkboxAction(soHash, finI, checkBox);
//                            // ボタン制御を行う
//                            buttonController();
//                            // CWK2-0017 MA 修正終了
//                        }
//                    });
//
//                    // チェックボックスのリストに格納
//                    checkBoxList.add(checkBox);
//
//                    // 前回一覧表示されていたときにチェックされていたレコードならば、チェックする
//                    String thisRecordKey = soHash.get(NTTFFEContactListResBO.RENRAKU_KEY).toString();
//                    for (int keyCnt = 0; keyCnt < checkedRecordKeys.size(); keyCnt++) {
//                        String checkKey = checkedRecordKeys.get(keyCnt).toString();
//                        if (thisRecordKey.equals(checkKey)) {
//                            checkBox.setSelected(true);
//                            // CWK2-0017 MA 削除開始
////                            checkboxAction(soHash, finI, checkBox);
//                            // CWK2-0017 MA 削除終了
//                            break;
//                        }
//                    }
//
//                    // パネルをアイテムに設置
//                    tablerow.setValueAt(checkBox, j);
//
//                    // イベントディスパッチ用のアイテムを生成
//                    eventDispatcher = new ActionDispatcher(checkBox);
//
//                } else if (j == 0 && columnData.getGroupRowCount() != 0) {
//
//                    // パネルにチェックボックスディスパッチ用アイテムを設置
//                    tablerow.setValueAt(eventDispatcher, 0);
//
//                } else if (j == 9 && columnData.getGroupRowCount() == 0) {
//
//                    if (soHash.get(NTTFFEContactListResBO.RENRAKU_NAIYO + "0") != null) {
//                        // CWK2-0221 SI4 修正開始
////                        String[] naiyo = StringSplitter
////                                .split(
////                                    (String) soHash
////                                    .get(NTTFFEContactListResBO.RENRAKU_NAIYO
////                                    + "0"), 40, NR);
//                        String[] naiyo = null;
//                        String renrakuNaiyo = (String) soHash
//                        .get(NTTFFEContactListResBO.RENRAKU_NAIYO + "0");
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
//
//                        if (naiyo.length > 4) {
//                            String hiddenBtnText = hiddenFlg ? SComTableRowGroupActionListener.OPEN_UP_TEXT
//                                    : SComTableRowGroupActionListener.NARROW_DOWN_TEXT;
//                            // 全詳細行非表示ボタンを生成
//                            BaseButton buttonAllHidden = new BaseButton(hiddenBtnText);
//                            buttonAllHidden.setBorder(BorderFactory.createEmptyBorder());
//                            buttonAllHidden.setOpaque(false);
//                            // 全詳細行非表示ボタンのアクションを追加
//                            // ボタンのアクションを追加
//                            buttonAllHidden
//                                    .addActionListener(new HiddenButtonActionListener(
//                                        columnData, buttonAllHidden, 4,
//                                        target, 4, 14, false, key));
//
//                            // 全詳細行非表示ボタンのサイズを設定
//                            buttonAllHidden.setSize(26, 20);
//                            // ボタンをアイテムに設置
//                            tablerow.setValueAt(buttonAllHidden, j);
//                        }
//                    }
//
//                } else if (j == 14 && columnData.getGroupRowCount() == 0) {
//                    if (soHash.get(NTTFFEContactListResBO.RENRAKU_NAIYO + "1") != null) {
//                        // CWK2-0221 SI4 修正開始
////                        String[] naiyo = StringSplitter
////                                .split(
////                                    (String) soHash
////                                    .get(NTTFFEContactListResBO.RENRAKU_NAIYO
////                                    + "1"), 40, NR);
//                        String[] naiyo = null;
//                        String renrakuNaiyo = (String)soHash
//                            .get(NTTFFEContactListResBO.RENRAKU_NAIYO + "1");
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
//                        if (naiyo.length > 4) {
//                            String hiddenBtnText = hiddenFlg ? SComTableRowGroupActionListener.OPEN_UP_TEXT
//                                    : SComTableRowGroupActionListener.NARROW_DOWN_TEXT;
//                            // 全詳細行非表示ボタンを生成
//                            BaseButton buttonAllHidden = new BaseButton(hiddenBtnText);
//                            buttonAllHidden.setBorder(BorderFactory.createEmptyBorder());
//                            buttonAllHidden.setOpaque(false);
//                            // 全詳細行非表示ボタンのアクションを追加
//                            // ボタンのアクションを追加
//                            buttonAllHidden
//                                    .addActionListener(new HiddenButtonActionListener(
//                                        columnData, buttonAllHidden, 4,
//                                        target, 4, 9, false, key));
//
//                            // 全詳細行非表示ボタンのサイズを設定
//                            buttonAllHidden.setSize(26, 20);
//                            // ボタンをアイテムに設置
//                            tablerow.setValueAt(buttonAllHidden, j);
//                        }
//                    }
//                    // 取得データ格納
//                } else if (j == 1 && columnData.getGroupRowCount() == 0) {
//                    // 会社名称を表示する。
//                    tablerow.setValueAt(SComFomatter.n2FullDisp(soHash.get(NTTFFEContactListResBO.KAISYA_NM)), j);
//                } else if (j == 1 && columnData.getGroupRowCount() == 1) {
//                    // 部署を表示する。
//                    tablerow.setValueAt(SComFomatter.n2FullDisp(soHash.get(NTTFFEContactListResBO.RENRAKU_NM)), j);
//                } else if (j == 1 && columnData.getGroupRowCount() == 2) {
//                    // 担当者名を表示する。
//                    tablerow.setValueAt(SComFomatter.n2FullDisp(soHash.get(NTTFFEContactListResBO.TANTO_NM)), j);
//                } else if (j == 2 && columnData.getGroupRowCount() == 0) {
//                    // 要請連絡を表示する。
//                    if (soHash.containsKey(NTTFFEContactListResBO.KAKETUKE_PRIORITY)) {
//                        int kaketukePraiority =
//                            ((Integer)soHash.get(NTTFFEContactListResBO.KAKETUKE_PRIORITY)).intValue();
//                        if (kaketukePraiority != NullValueConstants.INT_NULL) {
//                            tablerow.setValueAt(soHash.get(NTTFFEContactListResBO.KAKETUKE_PRIORITY), j);
//                        } else {
//                            // NullValueConstants.INT_NULLの場合は、半角ハイフンを出力します。
//                            tablerow.setValueAt(SComFomatter.n2HalfDisp(null), j);
//                        }
//                    } else {
//                        tablerow.setValueAt(SComFomatter.n2HalfDisp(null), j);
//                    }
//
//                } else if (j == 3) {
//                    // 記事
//                    if (soHash.get(NTTFFEContactListResBO.KIJI) != null) {
//                        String[] kiji = StringSplitter.split((String) soHash
//                                .get(NTTFFEContactListResBO.KIJI), 20, NR);
//
//                        if (kiji.length - 1 >= columnData.getGroupRowCount()) {
//                            tablerow.setValueAt(kiji[columnData
//                                    .getGroupRowCount()], j);
//                        }
//                    }
//                } else if (j == 5
//                        && (columnData.getGroupRowCount() == 0 || columnData
//                                .getGroupRowCount() == 1)) {
//                    // 連絡日時(駆付け要請連絡)
//                    int len = 0;
//
//                    if (soHash.get(NTTFFEContactListResBO.RENRAKU_DT + len) != null) {
//                        String[] dt = StringSplitter.split((String) soHash
//                                .get(NTTFFEContactListResBO.RENRAKU_DT + len),
//                                    10, NR);
//                        if (dt.length - 1 >= columnData.getGroupRowCount()) {
//                            tablerow.setValueAt(SComFomatter.n2HalfDisp(dt[columnData
//                                    .getGroupRowCount()]), j);
//                        }
//                    } else {
//                        tablerow.setValueAt(SComFomatter.n2HalfDisp(null), j);
//                    }
//                } else if (j == 6 && columnData.getGroupRowCount() == 0) {
//                    // 連絡結果（駆付け要請連絡）
//                    int len = 0;
//                    if (soHash.get(NTTFFEContactListResBO.RENRAKU_KEKA + len) != null) {
//                        // 結果格納用
//                        String renrakuKeka = (String)soHash.get(NTTFFEContactListResBO.RENRAKU_KEKA + len);
//                        String ngYouin = (String)soHash.get(NTTFFEContactListResBO.NG_YOUIN + len);
//
//                        // 結果がＮＧの場合、ＮＧ要因を表示します。
//                        if (ngYouin != null && ngYouin.length() > 0) {
//                            if (renrakuKeka != null && renrakuKeka.length() > 0) {
//                                renrakuKeka = renrakuKeka + "：" + ngYouin;
//                            }
//                        }
//                        tablerow.setValueAt(SComFomatter.n2FullDisp(renrakuKeka), j);
//                    } else {
//                        tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
//                    }
//
//                } else if (j == 7 && columnData.getGroupRowCount() == 0) {
//                    // 連絡相手名（駆付け要請連絡）
//                    int len = 0;
//                    tablerow.setValueAt(SComFomatter.n2FullDisp(soHash
//                            .get(NTTFFEContactListResBO.RENRAKU_AITE_NM + len)), j);
//
//                } else if (j == 8) {
//                    // 連絡内容
//                    int len = 0;
//
//                    if (soHash.get(NTTFFEContactListResBO.RENRAKU_NAIYO + len) != null) {
//                        // CWK2-0221 SI4 修正開始
////                        String[] naiyo = StringSplitter
////                                .split(
////                                    (String) soHash
////                                    .get(NTTFFEContactListResBO.RENRAKU_NAIYO
////                                    + len), 40, NR);
//                        String[] naiyo = null;
//                        String renrakuNaiyo = (String) soHash
//                            .get(NTTFFEContactListResBO.RENRAKU_NAIYO + len);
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
//                        if (naiyo.length - 1 >= columnData.getGroupRowCount()) {
//                            // CWK2-0221 SI4 修正開始
////                            tablerow.setValueAt(SComFomatter.n2FullDisp(naiyo[columnData
////                                    .getGroupRowCount()]), j);
//                            tablerow.setValueAt(naiyo[columnData.getGroupRowCount()], j);
//                            // CWK2-0221 SI4 修正終了
//                        }
//                    // CWK2-0067 FC 修正開始
////                    } else {
//                    } else if (columnData.getGroupRowCount() == 0) {
//                    // CWK2-0067 FC 修正開始
//                        tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
//                    }
//                } else if (j == 10
//                        && (columnData.getGroupRowCount() == 0 || columnData
//                                .getGroupRowCount() == 1)) {
//                    // 連絡日時(情報)
//                    int len = 1;
//
//                    if (soHash.get(NTTFFEContactListResBO.RENRAKU_DT + len) != null) {
//                        String[] dt = StringSplitter.split((String) soHash
//                                .get(NTTFFEContactListResBO.RENRAKU_DT + len),
//                                    10, NR);
//                        if (dt.length - 1 >= columnData.getGroupRowCount()) {
//                            tablerow.setValueAt(SComFomatter.n2HalfDisp(dt[columnData
//                                    .getGroupRowCount()]), j);
//                        }
//                    } else {
//                        tablerow.setValueAt(SComFomatter.n2HalfDisp(null), j);
//                    }
//                } else if (j == 11 && columnData.getGroupRowCount() == 0) {
//                    // 連絡結果（情報）
//                    int len = 1;
//                    if (soHash.get(NTTFFEContactListResBO.RENRAKU_KEKA + len) != null) {
//                        // 結果格納用
//                        String renrakuKeka = (String)soHash.get(NTTFFEContactListResBO.RENRAKU_KEKA + len);
//                        String ngYouin = (String)soHash.get(NTTFFEContactListResBO.NG_YOUIN + len);
//
//                        // 結果がＮＧの場合、ＮＧ要因を表示します。
//                        if (ngYouin != null && ngYouin.length() > 0) {
//                            if (renrakuKeka != null && renrakuKeka.length() > 0) {
//                                renrakuKeka = renrakuKeka + "：" + ngYouin;
//                            }
//                        }
//                        tablerow.setValueAt(SComFomatter.n2FullDisp(renrakuKeka), j);
//                    } else {
//                        tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
//                    }
//
//                } else if (j == 12 && columnData.getGroupRowCount() == 0) {
//                    // 連絡相手名（情報）
//                    int len = 1;
//                    tablerow.setValueAt(SComFomatter.n2FullDisp(soHash
//                            .get(NTTFFEContactListResBO.RENRAKU_AITE_NM + len)), j);
//                } else if (j == 13) {
//                    // 連絡内容(情報)
//                    int len = 1;
//
//                    if (soHash.get(NTTFFEContactListResBO.RENRAKU_NAIYO + len) != null) {
//                        // CWK2-0221 SI4 修正開始
////                        String[] naiyo = StringSplitter
////                                .split(
////                                    (String) soHash
////                                    .get(NTTFFEContactListResBO.RENRAKU_NAIYO
////                                    + len), 40, NR);
//                        String[] naiyo = null;
//                        String renrakuNaiyo = (String) soHash
//                            .get(NTTFFEContactListResBO.RENRAKU_NAIYO + len);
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
//                        if (naiyo.length - 1 >= columnData.getGroupRowCount()) {
//                            // CWK2-0221 SI4 修正開始
////                            tablerow.setValueAt(SComFomatter.n2FullDisp(naiyo[columnData
////                                    .getGroupRowCount()]), j);
//                            tablerow.setValueAt(naiyo[columnData.getGroupRowCount()], j);
//                            // CWK2-0221 SI4 修正終了
//                        }
//                    // CWK2-0017 MA 修正行
////                    } else {
//                    } else if (columnData.getGroupRowCount() == 0) {
//                        tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
//                    }
//                } else if (j == 15
//                        && (columnData.getGroupRowCount() == 0 || columnData
//                                .getGroupRowCount() == 1)) {
//                    // 配信日時
//                    int len = 2;
//
//                    if (soHash.get(NTTFFEContactListResBO.RENRAKU_DT + len) != null) {
//                        String[] dt = StringSplitter.split((String) soHash
//                                .get(NTTFFEContactListResBO.RENRAKU_DT + len),
//                                    10, NR);
//                        if (dt.length - 1 >= columnData.getGroupRowCount()) {
//                            tablerow.setValueAt(SComFomatter.n2HalfDisp(dt[columnData
//                                    .getGroupRowCount()]), j);
//                        }
//                    } else {
//                        tablerow.setValueAt(SComFomatter.n2HalfDisp(null), j);
//                    }
//                } else if (j == 16 && columnData.getGroupRowCount() == 1) {
//                    // 配信手段/自動手動区分
//                    int len = 2;
//                    tablerow.setValueAt(SComFomatter.n2FullDisp(soHash
//                            .get(NTTFFEContactListResBO.AUTO_KBN_CD + len)), j);
//                } else if (j == 16 && columnData.getGroupRowCount() == 0) {
//                    // 配信手段/送信手段CD
//                    int len = 2;
//                    tablerow.setValueAt(SComFomatter.n2FullDisp(soHash
//                            .get(NTTFFEContactListResBO.SOSHIN_CD + len)), j);
//                } else if (j == 17 && columnData.getGroupRowCount() == 0) {
//                    // 配信結果
//                    int len = 2;
//                    if (soHash.get(NTTFFEContactListResBO.RENRAKU_KEKA + len) != null) {
//                        // 結果格納用
//                        String renrakuKeka = (String)soHash.get(NTTFFEContactListResBO.RENRAKU_KEKA + len);
//                        String ngYouin = (String)soHash.get(NTTFFEContactListResBO.NG_YOUIN + len);
//
//                        // 結果がＮＧの場合、ＮＧ要因を表示します。
//                        if (ngYouin != null && ngYouin.length() > 0) {
//                            if (renrakuKeka != null && renrakuKeka.length() > 0) {
//                                renrakuKeka = renrakuKeka + "：" + ngYouin;
//                            }
//                        }
//                        tablerow.setValueAt(SComFomatter.n2FullDisp(renrakuKeka), j);
//                    } else {
//                        tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
//                    }
//                } else if (j == 18
//                        && (columnData.getGroupRowCount() == 0 || columnData
//                                .getGroupRowCount() == 1)) {
//                    // 受領確認日時
//                    int len = 2;
//
//                    if (soHash.get(NTTFFEContactListResBO.AUDI_JRYO_DT + len) != null) {
//                        String[] dt = StringSplitter
//                                .split(
//                                    (String) soHash
//                                    .get(NTTFFEContactListResBO.AUDI_JRYO_DT
//                                    + len), 10, NR);
//                        if (dt.length - 1 >= columnData.getGroupRowCount()) {
//                            tablerow.setValueAt(SComFomatter.n2HalfDisp(dt[columnData
//                                    .getGroupRowCount()]), j);
//                        }
//                    } else {
//                        tablerow.setValueAt(SComFomatter.n2HalfDisp(null), j);
//                    }
//                }
//
//                // セルスタイルを作成し以下設定する。
//                cellStyle = new BaseCellStyle();
//                // カラムのボーダー設定変数
//                cellBorderSide = 0;
//
//                if (j != 9 && j != 14) {
//                    // 左のボーダー有り。
//                    cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_LEFT;
//                }
//                if (j != 8 && j != 13) {
//                    // 右のボーダー有り。
//                    cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_RIGHT;
//                }
//
//                if (columnData.getGroupRowCount() == 0) {
//                    // 上のボーダー有り。
//                    cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_TOP;
//                }
//
//                // ボーダーサイド設定
//                cellStyle.setCellBorderSides(cellBorderSide);
//
//                // セルの編集可不可設定
//                if (j == 0) {
//                    // チェックボックスの場合はセルの編集を可能にする
//                    cellStyle.setEditable(true);
//                } else {
//                    // チェックボックス以外の場合はセルの編集を不可にする
//                    cellStyle.setEditable(false);
//                }
//
//                // セル内のレイアウト
//                cellStyle.setVerticalAlignment(BaseLabel.LEFT);
//
//                // 垂直位置を中央に設定
//                cellStyle.setVerticalAlignment(BaseLabel.CENTER);
//
//                // 水平位置の指定
//                if (j == 0 || j == 2) {
//                    // 選択、関連済み、作成完了の場合、水平位置を中央揃え
//                    cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
//                } else {
//                    // その他は左揃え
//                    cellStyle.setHorizontalAlignment(BaseLabel.LEFT);
//                }
//                // スタイルをセット
//                tablerow.setCellStyleAt(cellStyle, j);
//            }
//
//            // 4行目以降を非表示にする
//            if (columnData.getGroupRowCount() >= 4) {
//                tablerow.setHidden(hiddenFlg);
//                target.setRowHidden(4, hiddenFlg);
//                target.setRowHidden(9, hiddenFlg);
//                target.setRowHidden(14, hiddenFlg);
//            }
//
//            columnData.addTableRow(tablerow);
//
//            if (rowGropSize == (columnData.getGroupRowCount())) {
//
//                // テーブルに追加
//                tableRows.add(columnData);
//                // 幅を決定します。
//                tableHaba[dataflag] = columnData.getGroupRowCount() - 1;
//
//                // 明細行グループを初期化
//                columnData = new BaseTableRowGroup(TABLE_COLUMN_SIZE,
//                        rowGropSize, INCREMENT_GAP);
//                // グループした契機にデータ取得位置をずらす。
//                dataflag = dataflag + 1;
//            }
//
//        }
//        target.addTableRowGroups(tableRows);
//        // スクロールバーの位置を設定します。
//        target.getVertSB().setValue(sbVertValue);
//        target.getHorizSB().setValue(sbHorizValue);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ボタンの有効・無効の制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void buttonController() {
      // IV-V1-2-1 削除開始
//
//        // 電話番号ボタンの制御です。
//        if (checkCount >= 1) {
//            getTelBtn().setEnabled(true);
//        } else {
//            getTelBtn().setEnabled(false);
//        }
//
//        // FAX、メールボタンの制御です。
//        if (checkCount >= 1) {
//            getFaxBtn().setEnabled(true);
//            getMailBtn().setEnabled(true);
//        } else {
//            getFaxBtn().setEnabled(false);
//            getMailBtn().setEnabled(false);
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
//            dialog.showDialog();
//            return true;
//        }
      // IV-V1-2-1 削除終了
        return false;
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
//     * <p>[概 要] チェックボックス押下時の処理をします。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] CWK2-0017 MA対応により削除。</p>
//     * @param soHash 設定情報
//     * @param finI 設定値
//     * @param checkBox チェックボックス
//     */
//    private synchronized void checkboxAction(
//            HashMap soHash,
//            int finI,
//            BaseCheckBox checkBox) {
//    // チェック有無判断
//    if (checkBox.isSelected()) {
//        // 削除契機値をインクリメントします。
//        // CWK2-0066 FC 削除行
////        delete++;
//        tel1[finI] = (String) soHash
//                .get(NTTFFEContactListResBO.TEL1);
//        tel2[finI] = (String) soHash
//                .get(NTTFFEContactListResBO.TEL2);
//        tel3[finI] = (String) soHash
//                .get(NTTFFEContactListResBO.TEL3);
//        tel4[finI] = (String) soHash
//                .get(NTTFFEContactListResBO.TANTO_TEL);
//        fax[finI] = (String) soHash.get(NTTFFEContactListResBO.FAX);
//        mail1[finI] = (String) soHash
//                .get(NTTFFEContactListResBO.MAIL1);
//        mail2[finI] = (String) soHash
//                .get(NTTFFEContactListResBO.MAIL2);
//        mail3[finI] = (String) soHash
//                .get(NTTFFEContactListResBO.MAIL3);
//        // CWK2-0066 FC 削除開始
////        kaisya = (String) soHash.get(NTTFFEContactListResBO.KAISYA_NM);
////        busyo = (String) soHash.get(NTTFFEContactListResBO.RENRAKU_NM);
////        renAaite = (String) soHash.get(NTTFFEContactListResBO.TANTO_NM);
//        // CWK2-0066 FC 削除終了
//        kaisyaMailTel[finI] = (String) soHash
//                .get(NTTFFEContactListResBO.KAISYA_NM);
//        busyoMailTel[finI] = (String) soHash
//                .get(NTTFFEContactListResBO.RENRAKU_NM);
//        renAaiteMailTel[finI] = (String) soHash
//                .get(NTTFFEContactListResBO.TANTO_NM);
//        // 連絡先区分を設定します。
//        telMailRenrakuKubun[finI] =
//                getAliceRenrakuKbn(Integer.parseInt((String) soHash.get(NTTFFEContactListResBO.RENRAKU_KBN)));
//        // CWK2-0066 FC 削除行
////        faxRenrakuKubun = telMailRenrakuKubun[finI];
//
//        // 要請連絡を取得します。
//        int kaketukePraiority = NullValueConstants.INT_NULL;
//        if (soHash.containsKey(NTTFFEContactListResBO.KAKETUKE_PRIORITY)) {
//            kaketukePraiority =
//                ((Integer)soHash.get(NTTFFEContactListResBO.KAKETUKE_PRIORITY)).intValue();
//        }
//
//        if (kaketukePraiority != NullValueConstants.INT_NULL) {
//            // CWK2-0066 FC 削除行
////            faxKaketuke = String.valueOf(kaketukePraiority);
//            mailTelKaketuke[finI] = String.valueOf(kaketukePraiority);
//        } else {
//            // 駆付け要請順位がない場合です。
//            // CWK2-0066 FC 削除行
////            faxKaketuke = String.valueOf(kaketukePraiority);
//            mailTelKaketuke[finI] = String.valueOf(kaketukePraiority);
//
//            // 電話ボタン非活性フラグを起てます。
//            telEnabledFlag++;
//        }
//
//        // CWK2-0066 FC 削除行
////        faxRenrakuId = ((String) soHash.get(NTTFFEContactListResBO.RENRAKU_KEY));
//        mailTelRenrakuId[finI] = ((String) soHash
//                .get(NTTFFEContactListResBO.RENRAKU_KEY));
//
//        // どの行が選択されているかを保存します。
//        dataMap.put(new Integer(finI), new Integer(finI));
//
//    } else {
//        // CWK2-0066 FC 削除開始
//        // 削除契機値をデクリメントします。
////        delete--;
////        if (delete == 0) {
////            faxRenrakuKubun = 0;
////            kaisya = null;
////            busyo = null;
////            renAaite = null;
////            faxKaketuke = null;
////            faxRenrakuId = null;
////        }
//        // CWK2-0066 FC 削除終了
//
//        // 要請連絡を取得します。
//        int kaketukePraiority = NullValueConstants.INT_NULL;
//        if (soHash.containsKey(NTTFFEContactListResBO.KAKETUKE_PRIORITY)) {
//            kaketukePraiority =
//                ((Integer)soHash.get(NTTFFEContactListResBO.KAKETUKE_PRIORITY)).intValue();
//        }
//        if (kaketukePraiority == NullValueConstants.INT_NULL) {
//            // 電話ボタン非活性フラグを下げます。
//            telEnabledFlag--;
//        }
//        telMailRenrakuKubun[finI] = 0;
//        tel1[finI] = null;
//        tel2[finI] = null;
//        tel3[finI] = null;
//        tel4[finI] = null;
//        fax[finI] = null;
//        mail1[finI] = null;
//        mail2[finI] = null;
//        mail3[finI] = null;
//        kaisyaMailTel[finI] = null;
//        busyoMailTel[finI] = null;
//        renAaiteMailTel[finI] = null;
//        mailTelKaketuke[finI] = null;
//        mailTelRenrakuId[finI] = null;
//        // チェックが外された行をMapから除去します。
//        dataMap.remove(new Integer(finI));
//    }
//        // ボタン制御を行う
//        buttonController();
//    }

    /**
     * <p>[概 要] sophiaコード体系の連絡区分を aliceコード体系の連絡区分に変換する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sophiaRenrakuKbn 連絡区分(sophia)
     * @return 連絡区分(alice)
     */
    private static int getAliceRenrakuKbn(int sophiaRenrakuKbn) {
      // IV-V1-2-1 削除開始
//        int iReturn = NullValueConstants.INT_NULL;
//
//        if (sophiaRenrakuKbn != NullValueConstants.INT_NULL) {
//            if (sophiaRenrakuKbn == SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION) {
//                // ＮＴＴ－Ｆ／ＦＥ　組織
//                iReturn = RenrakuKbnCdConstants.NTTFFE_ORGANIZATION;
//            } else if (sophiaRenrakuKbn == SophiaRenrakuKbnCdConstants.CUSTOMER) {
//                // お客様
//                iReturn = RenrakuKbnCdConstants.CUSTOMER;
//            } else if (sophiaRenrakuKbn == SophiaRenrakuKbnCdConstants.EPC) {
//                // 電力会社
//                iReturn = RenrakuKbnCdConstants.EPC;
//            } else if (sophiaRenrakuKbn == SophiaRenrakuKbnCdConstants.OTHER) {
//                // その他
//                iReturn = RenrakuKbnCdConstants.OTHER;
//            } else if (sophiaRenrakuKbn == SophiaRenrakuKbnCdConstants.NTTFFE_INDIVIDUAL) {
//                // ＮＴＴ－Ｆ／ＦＥ　個人
//                iReturn = RenrakuKbnCdConstants.NTTFFE_INDIVIDUAL;
//            } else if (sophiaRenrakuKbn == SophiaRenrakuKbnCdConstants.MAKER) {
//                // メーカ
//                iReturn = RenrakuKbnCdConstants.MAKER;
//            } else if (sophiaRenrakuKbn == SophiaRenrakuKbnCdConstants.SUPPLIER) {
//                // 調達先
//                iReturn = RenrakuKbnCdConstants.SUPPLIER;
//            }
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return iReturn;
      return Integer.MIN_VALUE;
    }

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
//         private static final String rcsid = "$Id: NTTFFEContactListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
            dispatchTarget = newDispatchTarget;
            setOpaque(false);
            setFocusable(false);
            addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    eventDispatch();
                }
            });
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

    // CWK2-0017 MA 追加開始
    /**
     * <p>[概 要] クライアントで生じたエラーに対するダイアログを返却します。</p>
     * <p>[詳 細] 予期せぬエラーの場合のみに使用します。</p>
     * <p>[備 考] CWK2-0017 MA対応により追加。</p>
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
     * <p>[概 要] エラーダイアログを出します。</p>
     * <p>[詳 細] Exceptionを受け取りエラーログを出します。</p>
     * <p>[備 考] CWK2-0017 MA対応により追加。</p>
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
    // CWK2-0017 MA 追加終了
}

/*
 * $Log: NTTFFEContactListCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
