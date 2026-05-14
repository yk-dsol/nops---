package jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0155 PT2 修正開始
//import jp.co.ntt_f.ops.base.util.misc.StringUtil;
// CWK2-0155 PT2 修正開始
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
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
// IV-V1-2-1 削除開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
// IV-V1-2-1 削除終了
// IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
// IV-V1-2-1 削除行
// import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
// CWK2-0056 PT3 削除行
//import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.CsvHelper;
import jp.co.ntt_f.ops.client.base.util.CsvHelperException;
// CWK2-0019 MA 削除行
//import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// II-V1-5-7 削除開始
//import jp.co.ntt_f.ops.client.common.mapsys.IEmScrDispReqBO;
//import jp.co.ntt_f.ops.client.common.mapsys.IMapSysTarget;
// II-V1-5-7 削除終了
// CWK2-0051 PT2 追加行
import jp.co.ntt_f.ops.client.common.transitioncontrol.FrameFactory;
import jp.co.ntt_f.ops.client.common.util.misc.FileNameMaker;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
// CWK2-0019 MA 追加行
import jp.co.ntt_f.ops.client.support.common.IMsgDialogCallBack;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.SComFomatter;
import jp.co.ntt_f.ops.client.support.common.StringSplitter;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilDataCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCL;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.IBilSrchCallBack;
import jp.co.ntt_f.ops.client.support.support.supportcontact.faxcontact.FaxContactCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.faxcontact.FaxContactCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.faxcontact.FaxTransmissionInfo;
import jp.co.ntt_f.ops.client.support.support.supportcontact.mailcontact.MailContactCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.mailcontact.MailContactCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.mailcontact.MailTransmissionInfo;
import jp.co.ntt_f.ops.client.support.support.supportcontact.telcontactother.TelContactOtherCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.telcontactother.TelContactOtherCP;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.SophiaRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.SupportRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.message.cs.contact.contactlist.contactlist.ContactListKeyGetBO;
import jp.co.ntt_f.ops.message.cs.contact.contactlist.contactlist.ContactListReqBO;
import jp.co.ntt_f.ops.message.cs.contact.contactlist.contactlist.ContactListResBO;
import jp.co.ntt_f.ops.message.cs.contact.contactlist.contactlist.ContactListResDataBO;
import jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch.BilDataReqBO;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

// IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCCellRange;
// import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了

/**
 * <p>[概 要] 連絡先一覧画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/03/15 CWK2-0318 PT  対応。
 *            2006/03/27 CWK2-0006 SI4 対応。
 *            2006/04/07 CWK2-0030 SI4 対応。
 *            2006/05/23 CWK2-0134 SI4 対応。
 *            2006/05/23 CWK2-0105 FC  対応。
 *            2006/05/23 CWK2-0080 FC  対応。
 *            2006/05/23 CWK2-0079 FC  対応。
 *            2006/06/13 CWK2-0155 PT2 対応。
 *            2006/07/06 CWK2-0051 PT2 対応。
 *            2006/07/18 CWK2-0056 PT2 対応。
 *            2006/07/20 CWK2-0276 PT2 対応。
 *            2006/07/26 CWK2-0019 MA  対応。
 *            2006/07/26 CWK2-0038 MA  対応。
 *            2006/08/01 CWK2-0053 MA  対応。
 *            2006/09/27 CWK2-0066 MA  対応。
 *            2006/12/21 v2_2-49 変更。
 *            2007/02/08 v2_2-25 変更。
 *            2012/06/25 II-V1-5-7 変更。
 *            2012/08/27 CWII-1533 SIバグ修正。
 *            2026/03/13 IV-V1-2-1 削除。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照 初版
 * @author 2006/03/15 辻本 雅章 CWK2-0318 PT  対応
 * @author 2006/03/27 辻本 雅章 CWK2-0006 SI4 対応
 * @author 2006/04/07 中村 哲也 CWK2-0030 SI4 対応
 * @author 2006/05/23 武正 貴嗣 CWK2-0134 SI4 対応
 * @author 2006/05/23 武正 貴嗣 CWK2-0105 FC  対応
 * @author 2006/05/23 武正 貴嗣 CWK2-0080 FC  対応
 * @author 2006/05/23 武正 貴嗣 CWK2-0079 FC  対応
 * @author 2006/06/13 武正 貴嗣 CWK2-0155 PT2 対応
 * @author 2006/07/06 西村 正英 CWK2-0051 PT2 対応
 * @author 2006/07/18 武正 貴嗣 CWK2-0056 PT2 対応
 * @author 2006/07/20 武正 貴嗣 CWK2-0276 PT2 対応
 * @author 2006/07/26 山口 優   CWK2-0019 MA  対応
 * @author 2006/07/26 武正 貴嗣 CWK2-0038 MA  対応
 * @author 2006/08/01 山口 優   CWK2-0053 MA  対応
 * @author 2006/09/27 武正 貴嗣 CWK2-0066 MA  対応
 * @author 2006/12/21 松島 寿   v2_2-49 変更
 * @author 2007/02/08 松島 寿   v2_2-25 変更
 * @author 2012/06/25 林 範そく II-V1-5-7 変更
 * @author 2012/08/27 林 範そく CWII-1533 SIバグ修正
 * @author 2026/03/13 西川 徹 IV-V1-2-1 削除
 */
// CWK2-0019 MA 修正開始
//public class ContactListCL extends AbstractSupportFrame implements IMessageReceiver, IMapSysTarget, IBilSrchCallBack {
public class ContactListCL
        extends AbstractSupportFrame
        // II-V1-5-7 変更行
        //implements IMessageReceiver, IMapSysTarget, IBilSrchCallBack, IMsgDialogCallBack {
        implements IMessageReceiver, IBilSrchCallBack, IMsgDialogCallBack {
// CWK2-0019 MA 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ContactListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDに画面IDを設定します。
     */
    private static final String FUNCTION_ID = "G010100";

    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "連絡先一覧";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(ContactListCL.class);

    //*************************************定数**************************************************
    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    /**
     * メールテキストフィールドエラーメッセージIDです。
     */
    private static final String MAIL_ERR = "CZ00023";

    /**
     * 電話FAXテキストフィールドエラーメッセージIDです。
     */
    private static final String TEL_FAX_ERR = "CZ00012";

    // CWK2-0019 MA 追加開始
    /**
     * システム異常の場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * システムエラー用のダイアログです。
     */
    private BaseDialog systemErrorDialog = null;

    /**
     * エラーフラグです。
     */
    private boolean errorFlg = false;
    // CWK2-0019 MA 追加終了

    /**
     * 表示データ件数です。
     */
    int mainMaxSize = 0;

    /**
     * 連絡先区分 ＮＴＴ－Ｆです。
     */
    private static final int CONTACT_NTTF = 0;

    /**
     * 連絡先区分 ビルです。
     */
    private static final int CONTACT_BILL = 1;

    /**
     * 連絡先区分 メーカーです。
     */
    private static final int CONTACT_MAKER = 2;

    // CWK2-0134 SI4 修正開始
//    /**
//     * 検索タイプ コンボボックスの場合です。
//     */
//    private static final int COMBO_SEARCH = 1;
//
//    /**
//     * 検索タイプ 連絡先名称指定の場合です。
//     */
//    private static final int RENSITEI_SEARCH = 2;
//
//    /**
//     * デシジョンタイプ1 コンボ検索です。
//     */
//    private static final int D1_COMBO = 1;
//
//    /**
//     * デシジョンタイプ2 テーブル検索です。
//     */
//    private static final int D2_TABLE = 2;

    /**
     * 検索タイプ コンボボックスの場合です。
     */
    private static final byte COMBO_SEARCH = 1;

    /**
     * 検索タイプ 連絡先名称指定の場合です。
     */
    private static final byte RENSITEI_SEARCH = 2;

    /**
     * デシジョンタイプ1 コンボ検索です。
     */
    private static final int D1_COMBO = 0;

    /**
     * デシジョンタイプ2 テーブル検索です。
     */
    private static final int D2_TABLE = 1;
    // CWK2-0134 SI4 修正終了

    /**
     * テーブルセルの高さです。
     */
    private static final int TABLE_HIGH = 21;

    /**
     * テーブル１グループの行数です。
     */
    private static final int ROW_GROUP_SIZE = 3;

    /**
     * データが存在しない場合の定数です
     */
    private static final String NO_DATA = "";

    /**
     * 定数｢半角スペース｣です
     */
    private static final String HALF_SPACE = " ";

    // CWK2-0051 PT2 削除開始
//    /**
//     * ダブルクォーテーションです。
//     */
//    private static final String DOUBLE = "\"";
    // CWK2-0051 PT2 削除終了

    /**
     * 機能名に画面名を設定します。
     */
    private static final String CSV_SEARCH_NM = "検索条件";

    /**
     * CSV出力時の検索条件項目（コンボ検索時）ヘッダです。
     */
    private static final String[] CSV_CNB_HEAD = {
        "連絡先区分", "対応番号", "エリア", "県域", "サービスセンタ", "ビル", "フロア", "設備・号器", "連絡先名称"
    };

    // CWK2-0051 PT2 削除開始
//    /**
//     * CSV出力時の検索条件項目（連絡先名称検索時）ヘッダです。
//     */
//    private static final String[] CSV_NM_HEAD = {
//        "連絡先区分", "対応番号", "連絡先名称"
//    };
    // CWK2-0051 PT2 削除終了

    /**
     * 改行コードです。
     */
    private static String nR = System.getProperty("line.separator");

    /**
     * テーブルです。
     */
    private BaseTable[] tableList = new BaseTable[3];

    /**
     * バッファテーブルです。
     */
    private BaseTable[] bufferTableList = new BaseTable[3];

    /**
     * 連絡先区分NTT-F/FE用のテーブルカラムヘッダです。
     */
    private static final String[][][] TABLE_COLUMN_HEADER = {

                //NTT-F
                {{"選択", "連絡先", "電話番号" + nR + "（会社昼間）", "電話番号" + nR + "（会社夜間）",
                    "電話番号" + nR + "（携帯）", "電話番号" + nR + "（自宅）", "ポケベル番号", "ＦＡＸ番号",
                    "メールアドレス（会社）", "メールアドレス（携帯）", "メールアドレス（自宅）", "所在地", "記事",
                    "取扱物品", "調達時間", "特記事項"},
                 {"", "", "", "", "", "", "", "", "", "", "", "", "", "", "", ""}},

                // CWK2-0105 FC 修正開始
//                //ビル
//                {{"選択", "エリア", "県域", "サービスセンタ", "ビル", "打ち合わせ" + nR + "電話番号",
//                 "電力室電話番号" + nR + "（自ビル収容）", "電力室電話番号" + nR + "（他ビル収容）", "記事"},
//                 {"", "", "", "", "", "", "", "", ""}},
                 //ビル
                 {{"選択", "エリア", "県域", "サービスセンタ", "ビル", "打ち合わせ" + nR + "電話番号", "記事",
                  "電力室電話番号" + nR + "（自ビル収容）", "電力室電話番号" + nR + "（他ビル収容）"},
                  {"", "", "", "", "", "", "", "", ""}},
                  // CWK2-0105 FC 修正終了


                //メーカ
                {{"選択", "連絡先", "電話番号", "ＦＡＸ番号", "メールアドレス"},
                 {"",       "",         "",           "",               ""}}
            };

    /**
     * 連絡先区分NTT-F/FE用のテーブルカラムヘッダの数です。
     */
    private static final int[] TABLE_COLUMN_SIZE = {TABLE_COLUMN_HEADER[CONTACT_NTTF][0].length,
                                                       TABLE_COLUMN_HEADER[CONTACT_BILL][0].length,
                                                       TABLE_COLUMN_HEADER[CONTACT_MAKER][0].length};
    /**
     * カラム幅です。
     */
    private static final int[][] COLUMN_WIDTH =
        // CWK2-0079 FC 修正開始
//        {{36, 372, 114, 114, 114, 114, 114, 114, 312, 312, 312, 195, 372, 132, 75, 372}, //NTT-F
        {{36, 372, 114, 114, 114, 114, 114, 114, 312, 312, 312, 195, 130, 132, 75, 130}, //NTT-F
        // CWK2-0079 FC 修正終了
        // CWK2-0105 FC 修正開始
//         {36,  72,  72, 144, 174, 114, 114, 114, 202}, //ビル
        {36,  70,  70, 140, 174, 114, 134, 114, 114}, //ビル
        // CWK2-0105 FC 修正終了
        // CWK2-0080 FC 修正開始
//        {36, 372, 114, 114, 312}}; //メーカ
        {36, 190, 114, 114, 312}}; //メーカ
        // CWK2-0080 FC 修正終了

    /**
     * テーブルの幅です。
     */
    // CWK2-0080 FC 修正開始
//    private static final int[] TABLE_WIDTH = {985, 985, 966};
    private static final int[] TABLE_WIDTH = {985, 985, 790};
    // CWK2-0080 FC 修正終了

    // CWK2-0051 PT2 削除開始
//    /**
//     * 表示可能最大行数です。
//     */
//    private static final int MAX_TABLE_ROW  = 100;
    // CWK2-0051 PT2 削除終了

    /**
     * データ追加時の改行数です。
     */
    private static final int INCREMENT_GAP = 3;

    /**
     * 半角ハイフンです。
     */
    public static final String HALF_HYPHEN = "-";

    /**
     * 全角ハイフンです。
     */
    public static final String FULL_HYPHEN = "－";

    /**
     * 半角疑問符です。
     */
    public static final String HALF_QUESTION = "?";

    /**
     * 全角疑問符です。
     */
    public static final String FULL_QUESTION = "？";

    /**
     * 空文字です。
     */
    public static final String EMPTY_STRING = "";

    //*************************************コンポーネント***************************************

    /**
     * 初期表示フラグです。
     */
    private boolean initFlg = true;

    /**
     * コンテントペインです。
     */
    private BasePanel jContentPane = null;
    /**
     * 電話ボタンです。
     */
    private BaseButton telButton = null;
    /**
     * メールボタンです。
     */
    private BaseButton mailButton = null;
    /**
     * ＦＡＸボタンです。
     */
    private BaseButton faxButton = null;
    /**
     * ファイル出力ボタンです。
     */
    private BaseButton fileOutButton = null;
    /**
     * 入力域パネルです。
     */
    private BasePanel comboJPanel = null;
    /**
     * 連絡先名称入力パネルです。
     */
    private BasePanel renNmJPanel = null;
    /**
     * 直接入力設定パネルです。
     */
    private BasePanel tyokuNrJPanel = null;
    /**
     * 連絡先区分ラベルです。
     */
    private BaseLabel renrasakikuKbnLabel = null;
    /**
     * 対応番号ラベルです。
     */
    private BaseLabel taiouBngouLabel = null;
    /**
     * 対応番号テキストフィールドです。
     */
    private BaseTextField taiouBangouTextField = null;
    /**
     * パネル選択ラジオボタン（上）です。
     */
    private BaseRadioButton jyouRadioButton = null;
    /**
     * パネル選択ラジオボタン（下）です。
     */
    private BaseRadioButton geRadioButton = null;
    /**
     * 検索表示ボタンです。
     */
    private BaseButton searchButton = null;
    /**
     * エリアコンボボックスです。
     */
    protected BaseComboBox areaComboBox = null;
    /**
     * 県域コンボボックスです。
     */
    protected BaseComboBox kenikiComboBox = null;
    /**
     * サービスセンタコンボボックスです。
     */
    protected BaseComboBox scComboBox = null;
    /**
     * ビルコンボボックスです。
     */
    protected BaseComboBox billComboBox = null;
    /**
     * フロアコンボボックスです。
     */
    protected BaseComboBox floorComboBox = null;
    /**
     * 設備・号器コンボボックスです。
     */
    protected BaseComboBox setubiGoukiComboBox = null;
    /**
     * ビル検索ボタンです。
     */
    protected BaseButton searchBillButton = null;

    /**
     * クリアボタンです。
     */
    protected BaseButton clearButton = null;
    /**
     * 連絡先区分コンボボックスです。
     */
    private BaseComboBox renrakuKbnComboBox = null;
    /**
     * 連絡先名称ラベルです。
     */
    private BaseLabel renrakuNmLabel = null;
    /**
     * 連絡先名称テキストフィールドです。
     */
    private BaseTextField renrakuNmTextField = null;
    /**
     * 電話番号ラベルです。
     */
    private BaseLabel telLabel = null;
    /**
     * 設備・号器ラベルです。
     */
    private BaseLabel setubiGoukiLabel = null;
    /**
     * フロアラベルです。
     */
    private BaseLabel floorLabel = null;
    /**
     * ビルラベルです。
     */
    private BaseLabel billLabel = null;
    /**
     * サービスセンタラベルです。
     */
    private BaseLabel scLabel = null;
    /**
     * 県域ラベルです。
     */
    private BaseLabel kenikiLabel = null;
    /**
     * エリアラベルです。
     */
    private BaseLabel areaLabel = null;
    /**
     * 電話番号テキストフィールドです。
     */
    private BaseTextField telTextField = null;
    /**
     * メールアドレスラベルです。
     */
    private BaseLabel mailLabel = null;
    /**
     * メールアドレステキストフィールドです。
     */
    private BaseTextField mailTextField = null;
    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;
    /**
     * ビル検索パネルです。
     */
    private BasePanel searchBillPanel = null;
    /**
     * ダイアログです。
     */
    // CWK2-0030SI4 JTEST対応開始
//    private BaseDialog dialog;
    private BaseDialog dialog = null;
    // CWK2-0030SI4 JTEST対応終了

    //**************************************メンバ変数****************************************

    // CWK2-0053 MA 追加開始
    /**
     * ビル検索画面です。
     */
    private BilSrchCL bilCl;
    // CWK2-0053 MA 追加終了

    /**
     * チェックボックス選択個数です。
     */
    private int checkCount = 0;

    /**
     * 連絡先区分格納変数です。
     */
    private int keepRenrakuKbn = NullValueConstants.INT_NULL;

    // CWK2-0006SI4 削除開始
//    /**
//     * 前画面引継ぎ連絡先区分格納変数です。
//     */
//    private int cpRenrakuKbn = NullValueConstants.INT_NULL;
    // CWK2-0006SI4 削除終了

    /**
     * 連絡先区分格納変数です。
     */
    private int comboRenrakuKbn = NullValueConstants.INT_NULL;

    /**
     * 連絡先区分格納変数です。
     */
    private int tmpRenrakuKbn = NullValueConstants.INT_NULL;

    /**
     * 東西ＯＰＣ識別コード格納変数です。
     */
    private int opsSbtCd = NullValueConstants.INT_NULL;

    /**
     * 連絡先一覧パラメータクラスです。
     */
    private ContactListCP paramCp = null;
    /**
     * 連絡先一覧初期情報用判断フラグです。
     */
    private boolean initContcListFlag = false;
//    /**
//     * 対応画面フラグです。
//     */
//    private boolean taiouGamenFlag = false;
    /**
     * (コンボ情報用)リクエストレスポンスビジネスオブジェクトです。
     */
    private ContactListKeyGetBO contactKeyBo = null;
    // CWK2-0134 SI4 修正開始
//    /**
//     * (コンボ情報用)リクエストレスポンスビジネスオブジェクトです。
//     */
//    private ContactListGetBO contactBo = null;
    /**
     * (連絡先情報用)リクエストビジネスオブジェクトです。
     */
    private ContactListReqBO renrakuReq = null;
    /**
     * (連絡先情報用)レスポンスビジネスオブジェクトです。
     */
    private ContactListResBO renrakuRes = null;
    // CWK2-0134 SI4 修正終了
    /**
     * 初期表示フラグです。
     */
    private boolean invalFlg = true;
    /**
     * テーブル表示フラグです。
     */
    private boolean isTable = false;
    // CWK2-0134 SI4 削除開始
//    /**
//     * 電話・FAX画面間パラメータ削除契機値格納変数です。
//     */
//    private int delete = 0;
    // CWK2-0134 SI4 削除終了
    /**
     * デシジョンタイプ値格納変数です。
     * 1:コンボ情報取得 2：テーブルデータ取得
     */
    private int desisionType = D1_COMBO;

    // CWK2-0134 SI4 修正開始
//    /**
//     * 検索条件格納変数です。
//     * 1:コンボ情報値で検索 2：直接入力値で検索
//     */
//    private int searchType = COMBO_SEARCH;
    /**
     * 検索条件格納変数です。
     * 1:コンボ情報値で検索 2：直接入力値で検索
     */
    private byte searchType = COMBO_SEARCH;
    // CWK2-0134 SI4 修正終了
    // CWK2-0134 SI4 追加開始
    /**
     * 次画面遷移パラメータ(チェックボックスで選択された情報)格納変数です。
     */
    private ContactListResDataBO[] rsvRenrakuInfo = null;
    // CWK2-0134 SI4 追加開始
    /**
     * CSV用です。
     */
    private ArrayList csvList = new ArrayList();
    /**
     * エリアコンボボックスのリストです。
     */
    private List areaCmbList = new ArrayList();

    // CWK2-0134 SI4 削除開始
//    //*********************メーカ********************
//    /**
//     * メーカ時 電話用連絡先会社名格納変数です。
//     */
//    private String makerTelRenKaisya = null;
//    /**
//     * メーカ時 FAX用連絡先会社名格納変数です。
//     */
//    private String[] makerFaxRenKaisya = null;
//    /**
//     * メーカ時 メール用連絡先会社名格納変数です。
//     */
//    private String[] makerMailRenKaisya = null;
//    /**
//     * メーカ時 電話用連絡先部署格納変数です。
//     */
//    private String makerTelRenBusyo = null;
//    /**
//     * メーカ時 FAX用連絡先部署格納変数です。
//     */
//    private String[] makerFaxRenBusyo = null;
//    /**
//     * メーカ時 メール用連絡先部署格納変数です。
//     */
//    private String[] makerMailRenBusyo = null;
//    /**
//     * メーカ時 電話番号格納変数です。
//     */
//    private String makerTel = null;
//    /**
//     * メーカ時 FAX番号格納変数です。
//     */
//    private String[] makerFax = null;
//    /**
//     * メーカ時 メールアドレス格納変数です。
//     */
//    private String[] makerMail = null;
//    /**
//     * メーカ時 電話用連絡先ID格納変数です。
//     */
//    private String makerTelRenId = null;
//    /**
//     * メーカ時 電話用メーカCD格納変数です。
//     */
//    private String makerTelRenKaisyaCd = null;
//    /**
//     * メーカ時 FAX用連絡先ID格納変数です。
//     */
//    private String[] makerFaxRenId = null;
//    /**
//     * メーカ時 メール用連絡先ID格納変数です。
//     */
//    private String[] makerMailRenId = null;
//    /**
//     * メーカ時 FAX用メーカCD格納変数です。
//     */
//    private String[] makerFaxRenKaisyaCd = null;
//    /**
//     * メーカ時 メール用メーカCD格納変数です。
//     */
//    private String[] makerMailRenKaisyaCd = null;
//
//    //***************ビル**********************
//    /**
//     * ビル時 電話用連絡先ID格納変数です。
//     */
//    private String billTelRenId = null;
//    /**
//     * ビル時 電話用エリア格納変数です。
//     */
//    private String billTelArea = null;
//    /**
//     * ビル時 電話用県域格納変数です。
//     */
//    private String billTelEigyo = null;
//    /**
//     * ビル時 電話用サービスセンタ格納変数です。
//     */
//    private String billTelSc = null;
//    /**
//     * ビル時 電話用ビル格納変数です。
//     */
//    private String billTelBill = null;
//    /**
//     * ビル時 電話用打ち合わせ番号格納変数です。
//     */
//    private String billTelUTel = null;
//    /**
//     * ビル時 電話用自ビル収容番号格納変数です。
//     */
//    private String billTelJTel = null;
//    /**
//     * ビル時 電話用他ビル収容番号格納変数です。
//     */
//    private String billTelTTel = null;
//
//    //***************NTTF****************************
//    /**
//     * NTTF時 電話用会社名称です。
//     */
//    private String nttTelRenKaisya = null;
//    /**
//     * NTTF時 FAX・メール用会社名称です。
//     */
//    private String[] nttFaxMailRenKaisya = null;
//    /**
//     * NTTF時 電話用部署名称です。
//     */
//    private String nttTelRenBusyo = null;
//    /**
//     * NTTF時 FAX・メール用部署名称です。
//     */
//    private String[] nttFaxMailRenBusyo = null;
//    /**
//     * NTTF時 電話用担当者名称です。
//     */
//    private String nttRenTantousya = null;
//    /**
//     * NTTF時 FAX・メール用担当者名称です。
//     */
//    private String[] nttFaxMailRenTantousya = null;
//    /**
//     * NTTF時 電話番号会社昼です。
//     */
//    private String nttTelKaisyaH = null;
//    /**
//     * NTTF時 電話番号会社夜です。
//     */
//    private String nttTelKaisyaY = null;
//    /**
//     * NTTF時 電話番号携帯です。
//     */
//    private String nttTelKeitai = null;
//    /**
//     * NTTF時 電話番号自宅です。
//     */
//    private String nttTelJitaku = null;
//    /**
//     * NTTF時 FAX番号です。
//     */
//    private String[] nttFax = null;
//    /**
//     * NTTF時 メールアドレスです。
//     */
//    private String[][] nttMail = null;
//    /**
//     * NTTF時 電話用連絡先IDです。
//     */
//    private String nttTelRenId = null;
//    /**
//     * NTTF時 FAX・メール用連絡先IDです。
//     */
//    private String[] nttFaxMailRenId = null;
//    /**
//     * NTTF時 連絡区分です。
//     */
//    private String[] nttRenrakuKbn = null;
    // CWK2-0134 SI4 削除終了

    /**
     * 検索実行中フラグです。
     */
    private boolean searchFlg = false;

    /**
     * CSVファイル用タイトルです。
     */
    private String csvTitle = null;

    /**
     * CSVファイル情報です。
     */
    private ArrayList csvInfo = new ArrayList();

//  ********************************************************************************************
//  ***************************    設備監視画面表示要求受信機能    *****************************
//  ********************************************************************************************
    /**
     * <p>[概 要] 「設備監視画面表示要求」表示対象画面の表示可能フラグを返します。</p>
     * <p>[詳 細] 表示可能フラグに関しては、trueは表示可能となり、falseは表示不可能となります。</p>
     * <p>[備 考] 「設備監視画面表示要求」表示対象画面の表示可能フラグを</p>
     * <p>        決定するためのロジックをここで記述します。</p>
     * <p>[履 歴] 2012/06/25 II-V1-5-7 削除</p>
     * @return 「設備監視画面表示要求」表示対象画面の表示可能フラグ
     */
    //public boolean isCanVisibleMapSys() {
    //    return true;
    //}

    /**
     * <p>[概 要] 「設備監視画面表示要求」表示対象画面表示パラメータを渡すメソッドです。</p>
     * <p>[詳 細] 設備監視画面表示要求接続管理機能のためのリストを引数に渡します。</p>
     * <p>[備 考] reqBOから必要な値取り出すロジックをここで記述します。</p>
     * <p>[履 歴] 2012/06/25 II-V1-5-7 削除</p>
     * @param reqBO 画面表示パラメータ
     */
    //public void receiveMapSysParameter(IEmScrDispReqBO reqBO) {
    //
    //    // 画面間パラメータを作成
    //    paramCp = new ContactListCP();
    //    paramCp.setBillId(reqBO.getBilId());     // ビルID
    //    paramCp.setEigyoCd(reqBO.getEigyoCd());  // 県域支店CD
    //    paramCp.setScCd(reqBO.getScCd());        // サービスセンタCD
    //    paramCp.setSitenCd(reqBO.getSitenCd());  // ブロック支店CD
    //    paramCp.setGamenId(ContactListCP.GAMEN_ID_TIZU);  // 画面ID = 地図
    //    // 添付ファイル設定
    //    List lst = new ArrayList();
    //    lst.add(reqBO.getContactFolder() + "\\" + reqBO.getContactFile());
    //    paramCp.setTempFile(lst);
    //    paramCp.setTempFileCnt(lst.size());
    //
    //    if (MHH.isDebug()) {
    //        MHH.debug("地図名(連絡用フォルダ名)" + reqBO.getContactFolder()
    //                + "地図名(連絡用ファイル名)" + reqBO.getContactFile()
    //                + "地図名(フルパス)" + reqBO.getContactFolder() + "\\" + reqBO.getContactFile());
    //    }
    //}

    /**
     * <p>[概 要] 「設備監視画面表示要求」表示対象画面初期化処理を行います。</p>
     * <p>[詳 細] 画面初期化処理の後、画面が表示されます。</p>
     * <p>[備 考] 画面初期化処理のロジックをここで記述します。</p>
     * <p>[履 歴] 2012/06/25 II-V1-5-7 削除</p>
     */
    //public void dispMapSys() {
    //    // パラメータ受信メソッドを実行し初期処理を行なう
    //    receiveParameter(paramCp);
    //}
//  *********************************************************************************************
//  *********************************************************************************************

    /**
     * <p>[概 要] 子画面から遷移パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ビル検索画面呼び出しに必要です。</p>
     * @param delivList 結果
     */
    public void bilSrchCallBack (List delivList) {
      // IV-V1-2-1 削除開始
//        BilDataCP  bdate = (BilDataCP)delivList.get(0);
//        // リクエストレスポンスBOのインスタンスです。
//        contactKeyBo = null;
//        contactKeyBo = new ContactListKeyGetBO();
//
//        // デシジョンタイプをコンボ情報取得にします。
//        desisionType = D1_COMBO;
//
//        // 連絡先一覧メッセージIDをセットします。
//        contactKeyBo.setMessageId(ContactListKeyGetBO.CONTACT_LIST_ID);
//
//        // 東西OPC区分をセットします。
//        contactKeyBo.setOpcSbtCd(bdate.getOpssbtCd());
//
//        // 東西ＯＰＣ識別ＣＤをセットします。
//        if (ClientCommonInfo.getInstance().isAllAreasClient()) {
//            contactKeyBo.setOpssbtCd(NullValueConstants.INT_NULL);
//        } else {
//            contactKeyBo.setOpssbtCd(opsSbtCd);
//        }
//
//        // 処理区分をセットします。
//        contactKeyBo.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//
//        // 送信元機能名をセットします。
//        contactKeyBo.setSenderFunctionName(FUNCTION_NAME);
//
//        int siten = bdate.getSitenCd();
//        int eigyo = bdate.getEigyoCd();
//        int sc = bdate.getScCd();
//        String billId = bdate.getBillId();
//
//        String srchType = "";
//
//        if (siten != NullValueConstants.INT_NULL) {
//            contactKeyBo.setSitenCd(siten);
//            if (eigyo != NullValueConstants.INT_NULL) {
//                contactKeyBo.setEigyoCd(eigyo);
//                if (sc != NullValueConstants.INT_NULL) {
//                    contactKeyBo.setScCd(sc);
//                    if (billId != null && !billId.equals("")) {
//                        contactKeyBo.setBillId(billId);
//                        srchType = "1111100";
//                    } else {
//                        srchType = "1111000";
//                    }
//                } else {
//                    srchType = "1110000";
//                }
//            } else {
//                srchType = "1100000";
//            }
//        } else {
//            srchType = "1000000"; //エリアのみ取得します。
//        }
//
//        // 取得モードをセットします。
//        contactKeyBo.setSrchType(srchType);
//        // 連絡先区分をセットします。
//        contactKeyBo.setRenrakuKbn(comboRenrakuKbn);
//
//        // 画面再処理を非同期で行うスレッドを呼び出します。
//        SComEventThread thrd = new SComEventThread(this, contactKeyBo, true);
//        thrd.start();
      // IV-V1-2-1 削除終了

    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ContactListCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 画面終了処理の前に、画面生成時に登録した CS 間メッセージのリスナーを削除します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
      // IV-V1-2-1 削除開始
      // フレームを破棄します。
      //dispose();
      // CWK2-0051 PT2 追加開始
      // 画面を閉じたことを通知する。
      //FrameFactory.close(this);
      // CWK2-0051 PT2 追加終了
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
//        paramCp = (ContactListCP)newParameter;
//
//        if (MHH.isDebug()) {
//            MHH.debug("連絡先一覧(ContactListCP):" + paramCp.toString());
//        }
//        if (MHH.isDebug()) {
//            MHH.debug("起動元画面ID:" + paramCp.getGamenId());
//        }
//
//        // 連絡先区分を格納します。
//        comboRenrakuKbn = renrakuKbnNewOpsToSophia(paramCp.getRenrakuKbn());
//
//        if (comboRenrakuKbn == NullValueConstants.INT_NULL) {
//            keepRenrakuKbn = SophiaRenrakuKbnCdConstants.OTHER;
//        } else {
//            // 検索条件連絡区分を設定します。
//            keepRenrakuKbn = comboRenrakuKbn;
//            // CWK2-0006SI4 削除開始
////            cpRenrakuKbn = comboRenrakuKbn;
//            // CWK2-0006SI4 削除終了
//        }
//
//        // CWK2-0134 SI4 削除開始
//        // 対応画面フラグを格納します。
////        taiouGamenFlag = paramCp.isTaiouGamenFlg();
//        // CWK2-0134 SI4 削除終了
//
//        // 東西ＯＰＣ識別コードを格納します。
//        if (paramCp.getOpcSbtCd() != NullValueConstants.INT_NULL) {
//            opsSbtCd = paramCp.getOpcSbtCd();
//        } else {
//            // 端末共通情報オブジェクト
//            ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//            opsSbtCd = Integer.parseInt(clientInfo.getConnOpcKbn());
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("起動元の東西ＯＰＣ識別コード:" + opsSbtCd);
//        }
//
//        // 起動元画面が「お客様連絡先一覧（ビル）」「お客様連絡先一覧（設備）
//        // NTT-F/FE連絡先一覧」「電力会社連絡表」「メーカ連絡一覧」の場合
//        // テーブル情報まで取得
//        // CWK2-0134 SI4 修正開始
////        if (taiouGamenFlag) {
//        if (paramCp.isTaiouGamenFlg()) {
//        // CWK2-0134 SI4 修正終了
//            // エリアに値がある場合
//            if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//
//                initContcListFlag = true;
//
//                // CWK2-0134 SI4 修正開始
//                // リクエストレスポンスBOのインスタンスです。
////                contactBo = new ContactListGetBO();
////
////                contactBo.setSearchMhd(searchType);
////                contactBo.setRenrakuKbn(comboRenrakuKbn);
////                contactBo.setSitenCd(paramCp.getSitenCd());
////                contactBo.setEigyoCd(paramCp.getEigyoCd());
////                contactBo.setScCd(paramCp.getScCd());
////                contactBo.setBillId(paramCp.getBillId());
////                contactBo.setFloor(paramCp.getFloorCd());
////                contactBo.setSetubiId(paramCp.getSotiId());
////                contactBo.setInitFlag(true);
//                renrakuReq = new ContactListReqBO();
//
//                renrakuReq.setSrchTyp(searchType);
//                renrakuReq.setRenrakuKbn(comboRenrakuKbn);
//                renrakuReq.setSitenCd(paramCp.getSitenCd());
//                renrakuReq.setEigyoCd(paramCp.getEigyoCd());
//                renrakuReq.setScCd(paramCp.getScCd());
//                renrakuReq.setBillId(paramCp.getBillId());
//                renrakuReq.setFloorCd(paramCp.getFloorCd());
//                renrakuReq.setSotiId(paramCp.getSotiId());
//                renrakuReq.setInitFlg(true);
//                // CWK2-0134 SI4 修正終了
//            }
//        }
//
//        // リクエストレスポンスBOのインスタンスです。
//        contactKeyBo = new ContactListKeyGetBO();
//
//        // 対応基本IDをセットします。
//        if (paramCp.getTaiouId() != NullValueConstants.LONG_NULL) {
//            contactKeyBo.setTaiouId(String.valueOf(paramCp.getTaiouId()));
//        }
//
//        // 初期処理(コンボ情報取得)を行います。
//        getInitData();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 初期処理(コンボ情報取得)を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getInitData() {
      // IV-V1-2-1 削除開始
//        // デシジョンタイプをコンボ情報取得にします。
//        desisionType = D1_COMBO;
//
//        // 連絡先一覧メッセージIDをセットします。
//        contactKeyBo.setMessageId(ContactListKeyGetBO.CONTACT_LIST_ID);
//
//        // 端末共通情報オブジェクト
//        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//
//        // 接続先東西ＯＰＣ識別ＣＤをセットします。
//        contactKeyBo.setOpcSbtCd(opsSbtCd);
//
//        // 東西ＯＰＣ識別ＣＤをセットします。
//        if (clientInfo.isAllAreasClient()) {
//            contactKeyBo.setOpssbtCd(NullValueConstants.INT_NULL);
//        } else {
//            contactKeyBo.setOpssbtCd(opsSbtCd);
//        }
//
//        // 処理区分をセットします。
//        contactKeyBo.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//
//        // 送信元機能名をセットします。
//        contactKeyBo.setSenderFunctionName(FUNCTION_NAME);
//
//        // 連絡先区分をセットします。
//        contactKeyBo.setRenrakuKbn(comboRenrakuKbn);
//
//        int sitenCd = paramCp.getSitenCd();
//        int eigyoCd = paramCp.getEigyoCd();
//        int scCd = paramCp.getScCd();
//        String billId = paramCp.getBillId();
//        int floorCd = paramCp.getFloorCd();
//        String sotiId = paramCp.getSotiId();
//
//        // 検索タイプです。
//        String srchType = "";
//
//        if (sitenCd != NullValueConstants.INT_NULL) {
//            if (eigyoCd != NullValueConstants.INT_NULL) {
//                if (scCd != NullValueConstants.INT_NULL) {
//                    if (billId != null) {
//                        if (floorCd != NullValueConstants.INT_NULL) {
//                            if (sotiId != null) {
//                                srchType = "1112220"; //エリアを取得します。
//                                                      //県域はエリアで取得します。
//                                                      //サービスセンタはエリアと県域で取得します。
//                                                      //ビルはエリアと県域とサービスセンタとビルIDで取得します。
//                                                      //フロアはフロアCDとビルIDで取得します。
//                                                      //設備号器名称は設備装置IDとビルIDとフロアCDで取得します。
//                                contactKeyBo.setSitenCd(sitenCd);
//                                contactKeyBo.setEigyoCd(eigyoCd);
//                                contactKeyBo.setScCd(scCd);
//                                contactKeyBo.setBillId(billId);
//                                contactKeyBo.setFloor(floorCd);
//                                contactKeyBo.setSotiId(sotiId);
//                            } else {
//                                srchType = "1112210"; //エリアを取得します。
//                                                      //県域はエリアで取得します。
//                                                      //サービスセンタはエリアと県域で取得します。
//                                                      //ビルはエリアと県域とサービスセンタとビルIDで取得します。
//                                                      //フロアはフロアCDとビルIDで取得します。
//                                                      //設備号器名称はビルIDとフロアCDで取得します。
//                                contactKeyBo.setSitenCd(sitenCd);
//                                contactKeyBo.setEigyoCd(eigyoCd);
//                                contactKeyBo.setScCd(scCd);
//                                contactKeyBo.setBillId(billId);
//                                contactKeyBo.setFloor(floorCd);
//                            }
//                        } else {
//                            srchType = "1112100"; //エリアを取得します。
//                                                  //県域はエリアで取得します。
//                                                  //サービスセンタはエリアと県域で取得します。
//                                                  //ビルはエリアと県域とサービスセンタとビルIDで取得します。
//                                                  //フロアはビルIDで取得します。
//                                                  //*********設備号器は検索しません。**********
//                            contactKeyBo.setSitenCd(sitenCd);
//                            contactKeyBo.setEigyoCd(eigyoCd);
//                            contactKeyBo.setScCd(scCd);
//                            contactKeyBo.setBillId(billId);
//                        }
//                    } else {
//                        srchType = "1111000"; //エリアを取得します。
//                                              //県域はエリアで取得します。
//                                              //サービスセンタはエリアと県域で取得します。
//                                              //ビルはエリアと県域とサービスセンタで取得します。
//                                              //***********フロアは検索しません。************
//                                              //***********設備号器は検索しません。**********
//                        contactKeyBo.setSitenCd(sitenCd);
//                        contactKeyBo.setEigyoCd(eigyoCd);
//                        contactKeyBo.setScCd(scCd);
//                    }
//                } else {
//                    srchType = "1110000"; //エリアを取得します。
//                                          //県域はエリアで取得します。
//                                          //サービスセンタはエリアと県域で取得します。
//                                          //***********ビルは検索しません。**************
//                                          //***********フロアは検索しません。************
//                                          //***********設備号器は検索しません。**********
//                    contactKeyBo.setSitenCd(sitenCd);
//                    contactKeyBo.setEigyoCd(eigyoCd);
//                }
//            } else {
//                srchType = "1100000"; //エリアを取得します。
//                                      //県域はエリアで取得します。
//                                      //***********サービスセンタは検索しません。****
//                                      //***********ビルは検索しません。**************
//                                      //***********フロアは検索しません。************
//                                      //***********設備号器は検索しません。**********
//                contactKeyBo.setSitenCd(sitenCd);
//            }
//        } else {
//            srchType = "1000000"; //エリアのみ取得します。
//        }
//
//        // 取得モードをセットします。
//        contactKeyBo.setSrchType(srchType);
//
//        // 画面再処理を非同期で行うスレッドを呼び出します。
//        SComEventThread thrd = new SComEventThread(this, contactKeyBo, true);
//        thrd.start();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 初期処理(テーブル情報取得)を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getInitData2() {
      // IV-V1-2-1 削除開始
//        // デシジョンタイプをテーブル情報取得にします。
//        desisionType = D2_TABLE;
//
//        // CWK2-0134 SI4 修正開始
////        // 連絡先一覧メッセージIDをセットします。
////        contactBo.setMessageId(ContactListGetBO.CONTACT_LIST_ID);
////
////        // 東西ＯＰＣ識別ＣＤをセットします。
////        contactBo.setOpcSbtCd(opsSbtCd);
////
////        // 処理区分をセットします。
////        contactBo.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
////
////        // 送信元機能名をセットします。
////        contactBo.setSenderFunctionName(FUNCTION_NAME);
//        // 連絡先一覧メッセージIDをセットします。
//        renrakuReq.setMessageId(ContactListReqBO.CONTACT_LIST_ID);
//
//        // 東西ＯＰＣ識別ＣＤをセットします。
//        renrakuReq.setOpcSbtCd(opsSbtCd);
//
//        // 処理区分をセットします。
//        renrakuReq.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
//
//        // 送信元機能名をセットします。
//        renrakuReq.setSenderFunctionName(FUNCTION_NAME);
//        // CWK2-0134 SI4 修正終了
//
//        // 画面再処理を非同期で行うスレッド呼び出します。
//        // CWK2-0134 SI4 修正開始
////        SComEventThread thrd = new SComEventThread(this, contactBo, true);
//        SComEventThread thrd = new SComEventThread(this, renrakuReq, true);
//        // CWK2-0134 SI4 修正終了
//        thrd.setPriority(4);
//        thrd.start();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] サーバからのレスポンスメッセージを受信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message レスポンスメッセージ
     */
    public void receiveMessage(ICsMessage message) {
      // IV-V1-2-1 削除開始
//        // CWK2-0134 SI4 修正開始
//        try {
//            // 登録デシジョンタイプで処理判断をします。
//            if (desisionType == D1_COMBO) {
//            // コンボボックス情報取得結果の処理です。
//
//                // 返却メッセージです。
//                contactKeyBo = (ContactListKeyGetBO)message;
//
//                if (!contactKeyBo.getProcessResult().equals(ProcessResultConstants.ERROR)) {
//
//                    // エリアが情報が取得できているか判断します。
//                    if (contactKeyBo.getProcessResult().equals(SEARCH_RESULT_ZERO)) {
//
//                        // エラーメッセージを表示します。
//                        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//                        dialog = BaseDialog.createDialog(this, this.getTitle(), sdf.format(new Date()),
//                                DialogConstants.BUTTON_KIND_OK, DialogConstants.MESSAGE_KIND_ERROR,
//                                contactKeyBo.getDialogMessageId());
//
//                        // ダイアログを表示します。
//                        dialog.showDialog();
//
//                        // すべてのコンボボックスを非活性処理します。
//                        BaseComboBox[] cbx = new BaseComboBox[] {
//                            areaComboBox, kenikiComboBox, scComboBox, billComboBox, floorComboBox, setubiGoukiComboBox};
//
//                        for (int i = 0; i < cbx.length; i++) {
//                            cbx[i].removeAllBaseComboBoxItem();
//                            cbx[i].setEnabled(false);
//                        }
//                        return;
//                    }
//
//                    // 対応番号を画面にセットします。
//                    if (contactKeyBo.getTaiouNo() != null) {
//                        taiouBangouTextField.setText(contactKeyBo.getTaiouNo());
//                    }
//
//                    // AWTイベントディスパッチスレッドで非同期的に実行します。
//                    SwingUtilities.invokeLater(new Runnable() {
//                        public void run() {
//                            //初期表示処理を行います。
//                            doDisplay(contactKeyBo.getSrchType());
//                        }
//                    });
//
//                    // CWK2-0038 MA 追加開始
//                    // 対応連絡系画面から遷移した場合、続けて検索処理を実行できるか判定します。
//                    if (initContcListFlag) {
//                        chkComboInfo();
//                    }
//                    // CWK2-0038 MA 追加終了
//
//                    // 初期処理の場合2つのBTに処理をさせなければならないための判断ロジックです。
//                    if (initContcListFlag) {
//                        initContcListFlag = false;
//                        // 2つ目のBTの処理を行います。
//                        getInitData2();
//                    }
//                    // 初期表示フラグをfalseにします。
//                    initFlg = false;
//                } else {
//                    // コンボボックス情報取得エラーです。
//                    return;
//                }
//
//            // テーブルデータ取得結果の処理です。
//            } else {
//
//                // CWK2-0134 SI4 修正開始
//                // 返却メッセージです。
////                contactBo = (ContactListGetBO)message;
//                renrakuRes = (ContactListResBO) message;
//
//                // 結果がエラーの場合、処理を終了します。
////                if (contactBo.isProcessResultError()) {
//                if (renrakuRes.isProcessResultError()) {
//                // CWK2-0134 SI4 修正終了
//                    return;
//                } else {
//                // 正常の場合の処理です。
//                    // 検索中フラグをfalseにします。
//                    searchFlg = false;
//                    // ファイル出力ボタンを押下可能にします。
//                    fileOutButton.setEnabled(true);
//                    // テーブルを更新します。
//                    updCustSearchListTable();
//                }
//
//                // CSV用出力情報を設定します。
//                // CSV用のタイトルを設定する。
//                BaseComboBoxItem title = (BaseComboBoxItem)renrakuKbnComboBox.getSelectedItem();
//                csvTitle = title.toString();
//                // CSV用の出力情報を設定する。
//                csvInfo = createCSV();
//            }
//        } catch (Exception e) {
//            setErrorMsgDlg(e);
//            // CWK2-0019 MA 追加開始
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            systemErrorDialog = BaseDialog.createDialog(this,
//                    this.getTitle(),
//                    sdf.format(new Date()),
//                    DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_ERROR,
//                    SYSTEM_ERROR_DIALOG);
//            errorFlg = true;
//            // CWK2-0019 MA 追加終了
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンボボックス選択値が変更された場合、呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param idx ウインドウイベント
     */
    protected void combChangeActionPerformed(int idx) {
      // IV-V1-2-1 削除開始
//        // 画面表示中イベントを無効にします。
//        if (invalFlg) {
//            return;
//        }
//
//        // 検索フラグの初期化します。
//        String srchType = "";
//
//        String sitenCd = areaComboBox.getSelectedCode();
//        String eigyoCd = kenikiComboBox.getSelectedCode();
//        String scCd = scComboBox.getSelectedCode();
//        String billId = billComboBox.getSelectedCode();
//        String floorCd = floorComboBox.getSelectedCode();
//
//        // 一時変数です。
//        String wkSitenCd = "";
//        String wkOpcCd   = "";
//        Map wkMap = null;
//        // エリアに対応する東西ＯＰＣコードを取得します。
//        for (int i = 0; i < areaCmbList.size(); i++) {
//            wkMap = (Map)areaCmbList.get(i);
//            wkSitenCd = wkMap.get(ContactListKeyGetBO.SITEN_CD).toString().trim();
//            wkOpcCd = wkMap.get(ContactListKeyGetBO.OPSSBT_CD).toString().trim();
//
//            if (sitenCd.equals(wkSitenCd)) {
//                opsSbtCd = Integer.parseInt(wkOpcCd);
//            }
//        }
//
//        // コンボボックスを生成します。
//        BaseComboBox[] cbx = new BaseComboBox[] {
//            areaComboBox, kenikiComboBox, scComboBox, billComboBox, floorComboBox, setubiGoukiComboBox};
//
//        int selected = cbx[idx].getSelectedIndex();
//
//        // リクエストレスポンスBOのインスタンスです。
//        contactKeyBo = new ContactListKeyGetBO();
//
//        // 連絡先一覧メッセージIDをセットします。
//        contactKeyBo.setMessageId(ContactListKeyGetBO.CONTACT_LIST_ID);
//
//        // 端末共通情報オブジェクト
//        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//
//        // 東西ＯＰＣ識別ＣＤをセットします。
//        contactKeyBo.setOpcSbtCd(opsSbtCd);
//
//        if (MHH.isDebug()) {
//            MHH.debug("エリア選択後の東西ＯＰＣ識別コード:" + opsSbtCd);
//        }
//
//        // 東西ＯＰＣ識別ＣＤをセットします。
//        if (clientInfo.isAllAreasClient()) {
//            contactKeyBo.setOpssbtCd(NullValueConstants.INT_NULL);
//        } else {
//            contactKeyBo.setOpssbtCd(opsSbtCd);
//        }
//
//        // 処理区分をセットします。
//        contactKeyBo.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//        // 連絡先区分をセットします。
//        contactKeyBo.setRenrakuKbn(comboRenrakuKbn);
//
//        // 送信元機能名をセットします。
//        contactKeyBo.setSenderFunctionName(FUNCTION_NAME);
//
//        // エリアを選択した場合です。
//        if (idx == 0) {
//            if (selected == 0) {
//                for (int i = 5; i > idx; i--) {
//                    cbx[i].removeAllBaseComboBoxItem();
//                    cbx[i].setEnabled(false);
//                }
//                // CWK2-0134 SI4 修正開始
//                searchButton.setEnabled(false);
////                ctrlProperty();
//                // CWK2-0134 SI4 修正終了
//                return;
//            } else {
//                srchType = "1100000"; //エリアを取得します。
//                                      //県域はエリアで取得します。
//                                      //***********サービスセンタは検索しません。****
//                                      //***********ビルは検索しません。**************
//                                      //***********フロアは検索しません。************
//                                      //***********設備号器は検索しません。**********
//                contactKeyBo.setSitenCd(Integer.parseInt(sitenCd));
//
//            }
//        }
//
//        // 県域を選択した場合です。
//        if (idx == 1) {
//            if (selected == 0) {
//                for (int i = 5; i > idx; i--) {
//                    cbx[i].removeAllBaseComboBoxItem();
//                    cbx[i].setEnabled(false);
//                }
//                setComboEnabled();
//                return;
//            } else {
//                srchType = "1110000"; //エリアを取得します。
//                                      //県域はエリアで取得します。
//                                      //サービスセンタはエリアと県域で取得します。
//                                      //***********ビルは検索しません。**************
//                                      //***********フロアは検索しません。************
//                                      //***********設備号器は検索しません。**********
//                contactKeyBo.setSitenCd(Integer.parseInt(sitenCd));
//                contactKeyBo.setEigyoCd(Integer.parseInt(eigyoCd));
//            }
//        }
//
//        // サービスセンタを選択した場合です。
//        if (idx == 2) {
//            if (selected == 0) {
//                for (int i = 5; i > idx; i--) {
//                    cbx[i].removeAllBaseComboBoxItem();
//                    cbx[i].setEnabled(false);
//                }
//                setComboEnabled();
//                return;
//            } else {
//                srchType = "1111000"; //エリアを取得します。
//                                      //県域はエリアで取得します。
//                                      //サービスセンタはエリアと県域で取得します。
//                                      //ビルはエリアと県域とサービスセンタで取得します。
//                                      //***********フロアは検索しません。************
//                                      //***********設備号器は検索しません。**********
//                contactKeyBo.setSitenCd(Integer.parseInt(sitenCd));
//                contactKeyBo.setEigyoCd(Integer.parseInt(eigyoCd));
//                contactKeyBo.setScCd(Integer.parseInt(scCd));
//            }
//        }
//
//        // ビルを選択した場合です。
//        if (idx == 3) {
//            if (selected == 0) {
//                for (int i = 5; i > idx; i--) {
//                    cbx[i].removeAllBaseComboBoxItem();
//                    cbx[i].setEnabled(false);
//                }
//                setComboEnabled();
//                return;
//            } else {
//                srchType = "1112100"; //エリアを取得します。
//                //県域はエリアで取得します。
//                //サービスセンタはエリアと県域で取得します。
//                //ビルはエリアと県域とサービスセンタとビルIDで取得します。
//                //フロアはビルIDで取得します。
//                //*********設備号器は検索しません。**********
//                contactKeyBo.setSitenCd(Integer.parseInt(sitenCd));
//                contactKeyBo.setEigyoCd(Integer.parseInt(eigyoCd));
//                contactKeyBo.setScCd(Integer.parseInt(scCd));
//                contactKeyBo.setBillId(billId);
//            }
//        }
//
//        // 連絡先区分がメーカとお客様のとき表示します。
//        if (comboRenrakuKbn == SophiaRenrakuKbnCdConstants.CUSTOMER
//                || comboRenrakuKbn == SophiaRenrakuKbnCdConstants.MAKER) {
//            // フロアを選択した場合です。
//            if (idx == 4) {
//                if (selected == 0) {
//                    for (int i = 5; i > idx; i--) {
//                        cbx[i].removeAllBaseComboBoxItem();
//                        cbx[i].setEnabled(false);
//                    }
//                    setComboEnabled();
//                    return;
//                } else {
//                    srchType = "1112210"; //エリアを取得します。
//                    //県域はエリアで取得します。
//                    //サービスセンタはエリアと県域で取得します。
//                    //ビルはエリアと県域とサービスセンタとビルIDで取得します。
//                    //フロアはフロアCDで取得します。
//                    //設備号器名称はビルIDとフロアCDで取得します。
//                    contactKeyBo.setSitenCd(Integer.parseInt(sitenCd));
//                    contactKeyBo.setEigyoCd(Integer.parseInt(eigyoCd));
//                    contactKeyBo.setScCd(Integer.parseInt(scCd));
//                    contactKeyBo.setBillId(billId);
//                    contactKeyBo.setFloor(Integer.parseInt(floorCd));
//                }
//            }
//        }
//
//        // デシジョンタイプをコンボにします。
//        desisionType = D1_COMBO;
//        // 取得モードをセットします。
//        contactKeyBo.setSrchType(srchType);
//
//        // 画面再処理を非同期で行うスレッドを呼び出します。
//        SComEventThread thrd = new SComEventThread(this, contactKeyBo, true);
//        thrd.start();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 連絡先コンボボックス選択値が変更された場合呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void renrakuKbnCombChangeActionPerformed() {
      // IV-V1-2-1 削除開始
//        // 画面表示中イベントを無効にします。
//        if (invalFlg) {
//            return;
//        }
//
//        BaseComboBoxItem title = (BaseComboBoxItem)renrakuKbnComboBox.getSelectedItem();
//
//        this.setTitle("連絡先一覧 " + title.toString());
//
//        // CWK2-0051 PT2 削除行
////        BaseComboBoxItem areaSelect = (BaseComboBoxItem)areaComboBox.getSelectedItem();
//
//        // 連絡先区分がnullまたは""選択された場合です。
//        if (title == null || title.toString().equals("")) {
//            // 連絡先区分を設定します。
//            comboRenrakuKbn = NullValueConstants.INT_NULL;
//
//            // 検索表示ボタン・ビル検索ボタン・クリアボタンを無効にする。
//            searchButton.setEnabled(false);
//            searchBillButton.setEnabled(false);
//            clearButton.setEnabled(false);
//
//            // 電話番号・メールアドレス入力欄を無効にする。
//            telTextField.setEnabled(false);
//            mailTextField.setEnabled(false);
//
//        } else {
//            // 連絡先区分を設定します。
//            comboRenrakuKbn = Integer.parseInt(renrakuKbnComboBox.getSelectedCode());
//
//            if (jyouRadioButton.isSelected()) {
////                // エリア選択がnullまたは""でないか検索タイプが連絡指定でない場合です。
////                if (areaSelect != null && !areaSelect.toString().equals("") || searchType == RENSITEI_SEARCH) {
////                    searchButton.setEnabled(true);
////                } else {
////                    searchButton.setEnabled(false);
////                }
//
//                // 連絡先がビルの場合です。
//                billSetEnabledChek();
//
//                // ビル検索ボタン・クリアボタンを有効にする。
//                searchBillButton.setEnabled(true);
//                clearButton.setEnabled(true);
//
//                if (checkCount < 1) {
//                    // 電話番号・メールアドレス入力欄を有効にする。
//                    telTextField.setEnabled(true);
//                    mailTextField.setEnabled(true);
//                }
//
//                // 連絡先区分がビルの場合メールアドレス入力欄を無効にします。
//                if (comboRenrakuKbn == SophiaRenrakuKbnCdConstants.BILL) {
//                    // メールアドレス入力欄を無効にする。
//                    mailTextField.setEnabled(false);
//                }
//                setComboEnabled();
//
//            } else {
//                // 連絡先がビルの場合です。
//                billSetEnabledChek();
//                // 連絡先名称検索の場合は連絡先区分が設定されていれば活性です。
//                searchButton.setEnabled(true);
//                // ビル検索ボタン・クリアボタンを無効にする。
//                searchBillButton.setEnabled(false);
//                clearButton.setEnabled(false);
//                if (checkCount < 1) {
//                    // 電話番号・メールアドレス入力欄を有効にする。
//                    telTextField.setEnabled(true);
//                    mailTextField.setEnabled(true);
//                }
//
//                // 連絡先区分がビルの場合メールアドレス入力欄を無効にします。
//                if (comboRenrakuKbn == SophiaRenrakuKbnCdConstants.BILL) {
//                    // メールアドレス入力欄を無効にする。
//                    mailTextField.setEnabled(false);
//                }
//            }
//        }
//
//        // 連絡先区分がメーカとお客様でないとき非表示します。
//        if (comboRenrakuKbn != SophiaRenrakuKbnCdConstants.CUSTOMER
//                && comboRenrakuKbn != SophiaRenrakuKbnCdConstants.MAKER) {
//            // 各コンボボックスをクリアします。
//            BaseComboBox[] cbx = new BaseComboBox[] {floorComboBox, setubiGoukiComboBox};
//            for (int i = 0; i < cbx.length; i++) {
//                cbx[i].removeAllBaseComboBoxItem();
//                cbx[i].setEnabled(false);
//            }
//        } else {
//            if (jyouRadioButton.isSelected()) {
//                // ビルコンボボックスを検索しに行きます。
//                if (billComboBox.getSelectedIndex() > 0
//                        && floorComboBox.getSelectedIndex() < 1) {
//                    combChangeActionPerformed(3);
//                }
//            }
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面初期表示、クリアボタン押下時呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param srchType 検索取得タイプ
     */
    private void doDisplay(String srchType) {
      // IV-V1-2-1 削除開始
//        if ("000000".equals(srchType.substring(0, 6))) {
//            return;
//        }
//
//        int[] idx = {0, 0, 0, 0, 0, 0};
//
//        int sitenCd = contactKeyBo.getSitenCd();
//        int eigyoCd = contactKeyBo.getEigyoCd();
//        int scCd = contactKeyBo.getScCd();
//        String billId = contactKeyBo.getBillId();
//        int floorCd = contactKeyBo.getFloorCd();
//        String sotiId = contactKeyBo.getSotiId();
//        int renrakuKbn = contactKeyBo.getRenrakuKbn();
//
//        String strSitenCd = "";
//        String strEigyoCd = "";
//        String strScCd = "";
//        String strBillId = "";
//        String strFloorCd = "";
//        String strSotiId = "";
//        String strRenrakuKbn = "";
//
//        if (sitenCd != NullValueConstants.INT_NULL) {
//            strSitenCd = Integer.toString(sitenCd).trim();
//        }
//        if (eigyoCd != NullValueConstants.INT_NULL) {
//            strEigyoCd = Integer.toString(eigyoCd).trim();
//        }
//        if (scCd != NullValueConstants.INT_NULL) {
//            strScCd = Integer.toString(scCd).trim();
//        }
//        if (billId != null) {
//            strBillId = billId.trim();
//        }
//        if (floorCd != NullValueConstants.INT_NULL) {
//            strFloorCd = Integer.toString(floorCd).trim();
//        }
//        if (sotiId != null) {
//            strSotiId = sotiId.trim();
//        }
//        if (renrakuKbn != NullValueConstants.INT_NULL) {
//            strRenrakuKbn = Integer.toString(renrakuKbn).trim();
//        }
//
//        // 取得コンボ情報を格納します。
//        List areaList = contactKeyBo.getAreaResultList();
//        List eigyoList = contactKeyBo.getPreRegResultList();
//        List scList = contactKeyBo.getServCntResultList();
//        List billList = contactKeyBo.getBillCntResultList();
//        List floorList = contactKeyBo.getFloorCntResultList();
//        List sotiList = contactKeyBo.getSetubiGoukiCntResultList();
//        List renrakuKbnList = contactKeyBo.getRenrakuKbnCntResultList();
//
//        areaCmbList = contactKeyBo.getAreaResultList();
//
//        // 一時変数です。
//        String wkname = "";
//        String wkcode = "";
//        Map wkMap = null;
//
//        // イベントを無効にします。
//        invalFlg = true;
//
//        // 各コンボボックスをクリアします。
//        BaseComboBox[] cbx = new BaseComboBox[] {
//                areaComboBox, kenikiComboBox, scComboBox, billComboBox, floorComboBox, setubiGoukiComboBox};
//        for (int i = 0; i < cbx.length; i++) {
//            cbx[i].removeAllBaseComboBoxItem();
//            cbx[i].setEnabled(true);
//        }
//
//        // エリアリストが存在すれば、画面に表示します。
//        if (areaList != null && areaList.size() > 0) {
//            areaComboBox.addBaseComboBoxItem(new BaseComboBoxItem("", ""));
//            for (int i = 0; i < areaList.size(); i++) {
//                wkMap = (Map)areaList.get(i);
//                wkname = wkMap.get(ContactListKeyGetBO.SITEN_NM).toString();
//                wkcode = wkMap.get(ContactListKeyGetBO.SITEN_CD).toString();
//                areaComboBox.addBaseComboBoxItem(new BaseComboBoxItem(wkname, wkcode));
//                if (strSitenCd != null && strSitenCd.length() > 0 && strSitenCd.equals(wkcode.trim())) {
//                    idx[0] = i + 1;
//                }
//            }
//            areaComboBox.setSelectedIndex(idx[0]);
//        }
//
//        // エリアの選択はあるかどうか判定します。
//        if (idx[0] == 0) {
//            // 各部品を非活性にします。
//            for (int j = 1; j < cbx.length; j++) {
//                cbx[j].setEnabled(false);
//            }
//
//            // 連絡先コンボボックスです。
//            int[] box = {0};
//            BaseComboBox[] renBox = new BaseComboBox[] {renrakuKbnComboBox};
//            renBox[0].removeAllBaseComboBoxItem();
//            // 連絡先区分リストは存在すれば、画面に表示します。
//            if (renrakuKbnList != null && renrakuKbnList.size() > 0) {
//                renrakuKbnComboBox.addBaseComboBoxItem(new BaseComboBoxItem("", ""));
//                for (int i = 0; i < renrakuKbnList.size(); i++) {
//                    wkMap = (Map)renrakuKbnList.get(i);
//                    wkname = wkMap.get(ContactListKeyGetBO.CODE_PROP1).toString();
//                    wkcode = wkMap.get(ContactListKeyGetBO.CODE_PROP3).toString();
//                    renrakuKbnComboBox.addBaseComboBoxItem(new BaseComboBoxItem(wkname, wkcode));
//                    if (strRenrakuKbn != null && strRenrakuKbn.length() > 0 && strRenrakuKbn.equals(wkcode.trim())) {
//                        box[0] = i + 1;
//                    }
//                }
//                renrakuKbnComboBox.setSelectedIndex(box[0]);
//                // タイトルをセットします。
//                BaseComboBoxItem title = (BaseComboBoxItem)renrakuKbnComboBox.getSelectedItem();
//                this.setTitle("連絡先一覧 " + title.toString());
//
//                // CWK2-0134 SI4 修正開始
////                if (title == null || title.toString().equals("")) {
//                searchButton.setEnabled(false);
////                }
//                // CWK2-0134 SI4 修正終了
//                // 連絡先がビルの場合です。
//                billSetEnabledChek();
//            }
//
//            // CWK2-0134 SI4 修正開始
////            ctrlProperty();
//            searchButton.setEnabled(false);
//            // CWK2-0134 SI4 修正終了
//            invalFlg = false;
//            return;
//        } else {
//            // 各部品を活性化にします。
//            for (int j = 1; j < cbx.length; j++) {
//                cbx[j].setEnabled(true);
//            }
////            searchButton.setEnabled(true);
//        }
//
//        // 県域リストは存在すれば、画面に表示します。
//        // CWK2-0038 MA 修正開始
////        if (eigyoList != null && eigyoList.size() > 0) {
//        if (eigyoList != null && eigyoList.size() > 0
//                && areaComboBox.getSelectedIndex() > 0) {
//        // CWK2-0038 MA 修正終了
//            kenikiComboBox.addBaseComboBoxItem(new BaseComboBoxItem("", ""));
//
//            for (int i = 0; i < eigyoList.size(); i++) {
//                wkMap = (Map)eigyoList.get(i);
//                wkname = wkMap.get(ContactListKeyGetBO.EIGYO_NM).toString();
//                wkcode = wkMap.get(ContactListKeyGetBO.EIGYO_CD).toString();
//                kenikiComboBox.addBaseComboBoxItem(new BaseComboBoxItem(wkname, wkcode));
//                if (strEigyoCd != null && strEigyoCd.length() > 0 && strEigyoCd.equals(wkcode.trim())) {
//                    idx[1] = i + 1;
//                }
//            }
//            kenikiComboBox.setSelectedIndex(idx[1]);
//        }
//
//        // サービスセンタリストは存在すれば、画面に表示します。
//        // CWK2-0038 MA 修正開始
////        if (scList != null && scList.size() > 0) {
//        if (scList != null && scList.size() > 0
//                && kenikiComboBox.getSelectedIndex() > 0) {
//        // CWK2-0038 MA 修正終了
//            scComboBox.addBaseComboBoxItem(new BaseComboBoxItem("", ""));
//            for (int i = 0; i < scList.size(); i++) {
//                wkMap = (Map)scList.get(i);
//                wkname = wkMap.get(ContactListKeyGetBO.SC_NM).toString();
//                wkcode = wkMap.get(ContactListKeyGetBO.SC_CD).toString();
//                scComboBox.addBaseComboBoxItem(new BaseComboBoxItem(wkname, wkcode));
//                if (strScCd != null && strScCd.length() > 0 && strScCd.equals(wkcode.trim())) {
//                    idx[2] = i + 1;
//                }
//            }
//            scComboBox.setSelectedIndex(idx[2]);
//        }
//
//        // ビルリストは存在すれば、画面に表示します。
//        // CWK2-0038 MA 修正開始
//        if (billList != null && billList.size() > 0
//               && scComboBox.getSelectedIndex() > 0) {
//        // CWK2-0038 MA 修正終了
//            billComboBox.addBaseComboBoxItem(new BaseComboBoxItem("", ""));
//            for (int i = 0; i < billList.size(); i++) {
//                wkMap = (Map)billList.get(i);
//                wkname = wkMap.get(ContactListKeyGetBO.BILL_NM).toString();
//                wkcode = wkMap.get(ContactListKeyGetBO.BILL_ID).toString();
//                billComboBox.addBaseComboBoxItem(new BaseComboBoxItem(wkname, wkcode));
//                if (strBillId != null && strBillId.length() > 0 && strBillId.equals(wkcode.trim())) {
//                    idx[3] = i + 1;
//                    // CWK2-0134 SI4 削除開始
////                    if (contactBo != null) {
////                        contactBo.setBillTaNm(wkname);
////                    }
//                    // CWK2-0134 SI4 削除終了
//                }
//            }
//            billComboBox.setSelectedIndex(idx[3]);
//        }
//
//        // 連絡先区分がメーカとお客様のとき表示します。
//        if (comboRenrakuKbn == SophiaRenrakuKbnCdConstants.CUSTOMER
//                || comboRenrakuKbn == SophiaRenrakuKbnCdConstants.MAKER) {
//            // フロアリストはビルリストも存在すれば、画面に表示します。
//            // CWK2-0038 MA 修正開始
////            if (floorList != null && floorList.size() > 0 && billList != null && billList.size() > 0) {
//            if (floorList != null && floorList.size() > 0 && billList != null && billList.size() > 0
//                    && billComboBox.getSelectedIndex() > 0) {
//            // CWK2-0038 MA 修正終了
//                floorComboBox.addBaseComboBoxItem(new BaseComboBoxItem("", ""));
//                for (int i = 0; i < floorList.size(); i++) {
//                    wkMap = (Map)floorList.get(i);
//                    wkname = wkMap.get(ContactListKeyGetBO.FLOOR_NM).toString();
//                    wkcode = wkMap.get(ContactListKeyGetBO.FLOOR_CD).toString();
//                    floorComboBox.addBaseComboBoxItem(new BaseComboBoxItem(wkname, wkcode));
//                    if (strFloorCd != null && strFloorCd.length() > 0 && strFloorCd.equals(wkcode.trim())) {
//                        idx[4] = i + 1;
//                        // CWK2-0134 SI4 削除開始
////                        if (contactBo != null) {
////                            contactBo.setFloorNm(wkname);
////                        }
//                        // CWK2-0134 SI4 削除終了
//                    }
//                }
//                floorComboBox.setSelectedIndex(idx[4]);
//            }
//
//            // 装置リストはビルリストも存在すれば、画面に表示します。
//            // CWK2-0038 MA 修正開始
////            if (sotiList != null && sotiList.size() > 0 && billList != null && billList.size() > 0) {
//            if (sotiList != null && sotiList.size() > 0 && billList != null && billList.size() > 0
//                    && floorComboBox.getSelectedIndex() > 0) {
//            // CWK2-0038 MA 修正終了
//                setubiGoukiComboBox.addBaseComboBoxItem(new BaseComboBoxItem("", ""));
//                for (int i = 0; i < sotiList.size(); i++) {
//                    wkMap = (Map)sotiList.get(i);
//                    wkname = wkMap.get(ContactListKeyGetBO.SETUBI_GOUKI).toString();
//                    wkcode = wkMap.get(ContactListKeyGetBO.SOTI_ID).toString();
//                    setubiGoukiComboBox.addBaseComboBoxItem(new BaseComboBoxItem(wkname, wkcode));
//                    if (strSotiId != null && strSotiId.length() > 0 && strSotiId.equals(wkcode.trim())) {
//                        idx[5] = i + 1;
//                    }
//                }
//                setubiGoukiComboBox.setSelectedIndex(idx[5]);
//            }
//        }
//
//        // 連絡先区分が選択されていない場合のみ実行します。
//        if (renrakuKbnComboBox.getSelectedCode() == null) {
//            // 連絡先コンボボックスです。
//            int[] box = {0};
//            BaseComboBox[] renBox = new BaseComboBox[] {renrakuKbnComboBox};
//            renBox[0].removeAllBaseComboBoxItem();
//
//            // 連絡先区分リストは存在すれば、画面に表示します。
//            if (renrakuKbnList != null && renrakuKbnList.size() > 0) {
//                renrakuKbnComboBox.addBaseComboBoxItem(new BaseComboBoxItem("", ""));
//                for (int i = 0; i < renrakuKbnList.size(); i++) {
//                    wkMap = (Map)renrakuKbnList.get(i);
//                    wkname = wkMap.get(ContactListKeyGetBO.CODE_PROP1).toString();
//                    wkcode = wkMap.get(ContactListKeyGetBO.CODE_PROP3).toString();
//                    renrakuKbnComboBox.addBaseComboBoxItem(new BaseComboBoxItem(wkname, wkcode));
//                    if (strRenrakuKbn != null && strRenrakuKbn.length() > 0 && strRenrakuKbn.equals(wkcode.trim())) {
//                        box[0] = i + 1;
//                    }
//                }
//                renrakuKbnComboBox.setSelectedIndex(box[0]);
//                // タイトルをセットします。
//                BaseComboBoxItem title = (BaseComboBoxItem)renrakuKbnComboBox.getSelectedItem();
//                this.setTitle("連絡先一覧 " + title.toString());
//
//                if (title == null || title.toString().equals("")) {
//                    searchButton.setEnabled(false);
//                }
//                // 連絡先がビルの場合です。
//                // CWK2-0134 SI4 修正開始
//                billSetEnabledChek();
////                ctrlProperty();
//                // CWK2-0134 SI4 修正終了
//            }
//        }
//
//        BaseComboBoxItem title = (BaseComboBoxItem)renrakuKbnComboBox.getSelectedItem();
//        if (renrakuKbnList != null && renrakuKbnList.size() > 0 && title.toString().equals("")) {
//            searchButton.setEnabled(false);
//        }
//
//        // コンボボックスの可否を設定します。
//        setComboEnabled();
//
//        // クリアボタン・ビル検索ボタンの可否を設定します。
//        buttonTextController();
//
//        invalFlg = false;
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンボボックスの使用可否を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setComboEnabled() {
      // IV-V1-2-1 削除開始
//        // CWK2-0134 SI4 修正開始
//        int wkRenrakuKbn = NullValueConstants.INT_NULL;
//        if (renrakuKbnComboBox.getSelectedCode() != null
//         && !EMPTY_STRING.equals(renrakuKbnComboBox.getSelectedCode())) {
//            wkRenrakuKbn = Integer.parseInt(renrakuKbnComboBox.getSelectedCode());
//        }
//        // CWK2-0134 SI4 修正終了
//        // 支店が選択されたら県域を有効化します。
//        if (!isCombo(areaComboBox)) {
//            kenikiComboBox.setEnabled(false);
//        } else {
//            kenikiComboBox.setEnabled(true);
//        }
//        // 県域が選択されたらサービスセンタを有効化します。
//        if (!isCombo(kenikiComboBox)) {
//            scComboBox.setEnabled(false);
//        } else {
//            scComboBox.setEnabled(true);
//        }
//        // CWK2-0134 SI4 追加
//        // サービスセンタが選ばれるまでは検索ボタンは常に非活性です。
//        searchButton.setEnabled(false);
//
//        // サービスセンタが選択されたらビルを有効化します。
//        if (!isCombo(scComboBox)) {
//            billComboBox.setEnabled(false);
//        } else {
//            // CWK2-0134 SI4 修正開始
//            if (SophiaRenrakuKbnCdConstants.NTTFFE_INDIVIDUAL == wkRenrakuKbn
//             || SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION == wkRenrakuKbn) {
//                searchButton.setEnabled(true);
//            } else {
//                searchButton.setEnabled(false);
//            }
//            // CWK2-0134 SI4 修正終了
//            billComboBox.setEnabled(true);
//        }
//
//        //連絡先区分がメーカとお客様のとき表示します。
//        if (comboRenrakuKbn == SophiaRenrakuKbnCdConstants.CUSTOMER
//                || comboRenrakuKbn == SophiaRenrakuKbnCdConstants.MAKER) {
//            // ビルが選択されたらフロアを有効化します。
//            if (!isCombo(billComboBox)) {
//                floorComboBox.setEnabled(false);
//            } else {
//                floorComboBox.setEnabled(true);
//                // CWK2-0134 SI4 修正開始
//                if (SophiaRenrakuKbnCdConstants.CUSTOMER == wkRenrakuKbn) {
//                    searchButton.setEnabled(true);
//                } else {
//                    searchButton.setEnabled(false);
//                }
//            }
//            // フロアが選択されたら設備・号器を有効化します。
//            if (!isCombo(floorComboBox)) {
//                setubiGoukiComboBox.setEnabled(false);
//            } else {
//                setubiGoukiComboBox.setEnabled(true);
//            }
//            //CWK2-0134 SI4 修正開始
//            // 設備・号器が選択された場合
//            if (isCombo(setubiGoukiComboBox)) {
//                searchButton.setEnabled(true);
//            }
//            //CWK2-0134 SI4 修正終了
//        // CWK2-0155 PT2 修正開始
////        } else {
//        } else if (comboRenrakuKbn == NullValueConstants.INT_NULL) {
//            // ビルが選択されていた場合
//            // ビルが選択されたらフロアを有効化します。
//            if (isCombo(billComboBox)) {
//                searchButton.setEnabled(false);
//            }
//
//            if (isCombo(floorComboBox)) {
//                floorComboBox.setEnabled(true);
//            } else {
//                floorComboBox.setEnabled(false);
//            }
//
//            if (isCombo(setubiGoukiComboBox)) {
//                setubiGoukiComboBox.setEnabled(true);
//            } else {
//                setubiGoukiComboBox.setEnabled(false);
//            }
//        // CWK2-0155 PT2 修正終了
//        } else {
//            //CWK2-0134 SI4 修正開始
//            // ビルが選択されていた場合
//            // ビルが選択されたらフロアを有効化します。
//            if (isCombo(billComboBox)) {
//                searchButton.setEnabled(true);
//            }
//
//            //CWK2-0134 SI4 修正終了
//            floorComboBox.setEnabled(false);
//            setubiGoukiComboBox.setEnabled(false);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンボボックスに値が設定されているかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox コンボボックス
     * @return コンボボックスが設定されているかどうか
     */
    private boolean isCombo(BaseComboBox comboBox) {
      // IV-V1-2-1 削除開始
//        boolean result = false;
//        if (comboBox == null || comboBox.getItemCount() < 1
//                || !comboBox.isEnabled() || comboBox.getSelectedCode().equals("")) {
//            result = false;
//        } else {
//            result = true;
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return result;
      return true;
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
      // IV-V1-2-1 削除開始
//        // 検索エラーの場合、テーブルをクリアします。
//        if (searchFlg && answer == JOptionPane.YES_OPTION) {
//            // テーブルを更新します。
//            updCustSearchListTable();
//            // 検索中フラグをfalseにします。
//            searchFlg = false;
//        } else if ((answer == DialogConstants.YES_OPTION || answer == DialogConstants.OK_OPTION)
//                && initFlg) {
//            // 初期表示でエラーの場合、画面を終了します。
//            closeActionPerformed();
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
      // IV-V1-2-1 削除開始
//        // 機能IDを設定します。
//        setFunctionId(FUNCTION_ID);
//        // 実行時及び本番環境ではコメントアウト(VisualEditor編集用)
//        //this.setBounds(0, 0, 1017, 662);
//        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1017, 662));
//        this.setTitle(FUNCTION_NAME);
//        this.setContentPane(getJContentPane());
//
//        // フォーカストラヴァーサルポリシーを生成します。
//        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
//        // フォーカスオーダーを設定します。
//        order.addOrderComponent(renrakuKbnComboBox);
//        order.addOrderComponent(jyouRadioButton);
//        order.addOrderComponent(areaComboBox);
//        order.addOrderComponent(kenikiComboBox);
//        order.addOrderComponent(scComboBox);
//        order.addOrderComponent(billComboBox);
//        order.addOrderComponent(floorComboBox);
//        order.addOrderComponent(setubiGoukiComboBox);
//        order.addOrderComponent(searchBillButton);
//        order.addOrderComponent(clearButton);
//        order.addOrderComponent(geRadioButton);
//        order.addOrderComponent(renrakuNmTextField);
//        order.addOrderComponent(searchButton);
//        order.addOrderComponent(telTextField);
//        order.addOrderComponent(mailTextField);
//        order.addOrderComponent(closeButton);
//        order.addOrderComponent(telButton);
//        order.addOrderComponent(mailButton);
//        order.addOrderComponent(faxButton);
//        order.addOrderComponent(fileOutButton);
//        this.setFocusTraversalPolicy(order);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンテントペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンテントペイン
     */
    private BasePanel getJContentPane() {
      // IV-V1-2-1 削除開始
//        if (jContentPane == null) {
//            jContentPane = new BasePanel();
//            jContentPane.setLayout(null);
//            jContentPane.add(getTelButton(), null);
//            jContentPane.add(getMailButton(), null);
//            jContentPane.add(getFaxButton(), null);
//            jContentPane.add(getFileOutButton(), null);
//            jContentPane.add(getJPanel(), null);
//            jContentPane.add(getCloseButton(), null);
//            jContentPane.add(getTableList(CONTACT_NTTF), null);
//            jContentPane.add(getTableList(CONTACT_MAKER), null);
//            jContentPane.add(getTableList(CONTACT_BILL), null);
//            jContentPane.add(getBufferTableList(CONTACT_NTTF), null);
//            jContentPane.add(getBufferTableList(CONTACT_MAKER), null);
//            jContentPane.add(getBufferTableList(CONTACT_BILL), null);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return jContentPane;
      return null;
    }

    /**
     * <p>[概 要] クリアボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return クリアボタン
     */
    protected BaseButton getClearButton() {
      // IV-V1-2-1 削除開始
//        if (clearButton == null) {
//            clearButton = new BaseButton();
//            clearButton.setBounds(862, 43, 83, 25);
//            clearButton.setText("クリア");
//            clearButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    //ボタン押下時処理です。
//                    clearBtnActionPerformed();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return clearButton;
      return null;
    }

    /**
     * <p>[概 要] クリアボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void clearBtnActionPerformed() {
      // IV-V1-2-1 削除行
      // areaComboBox.setSelectedIndex(0);
    }

    /**
     * <p>[概 要] ビル検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル検索ボタン
     */
    protected BaseButton getSearchBillButton() {
      // IV-V1-2-1 削除開始
//        if (searchBillButton == null) {
//        searchBillButton = new BaseButton();
//            searchBillButton.setBounds(775, 43, 83, 25);
//            searchBillButton.setText("ビル検索");
//            searchBillButton.setHorizontalTextPosition(javax.swing.SwingConstants.TRAILING);
//            searchBillButton.setPreferredSize(new java.awt.Dimension(85, 26));
//            searchBillButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    //ボタン押下時処理です。
//                    searchBillBtnActionPerformed();
//                }
//            });
//
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return searchBillButton;
      return null;
    }

    /**
     * <p>[概 要] ビル検索ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void searchBillBtnActionPerformed() {
      // IV-V1-2-1 削除開始
//        // CWK2-0053 MA 追加開始
//        if (bilCl != null && bilCl.isDisplayable()) {
//            if (MHH.isDebug()) {
//                MHH.debug("ビル検索画面は起動済みです。");
//            }
//            return;
//        }
//        // CWK2-0053 MA 追加終了
//
//        // ビル検索画面間パラメータを作ります。
//        BilSrchCP bilCp = new BilSrchCP();
//        // エリア情報です。
//        if (areaComboBox.isEnabled()) {
//            BaseComboBoxItem siten = (BaseComboBoxItem)areaComboBox.getSelectedItem();
//            if (siten != null && !siten.toString().equals("")) {
//                int sitenCd = Integer.parseInt(areaComboBox.getSelectedCode());
//                // エリアCDを設定します。
//                bilCp.setSitenCd(sitenCd);
//                // エリア名称を設定します。
//                bilCp.setSitenNm(siten.toString());
//            }
//        }
//        // 県域情報です。
//        if (kenikiComboBox.isEnabled()) {
//            BaseComboBoxItem eigyo = (BaseComboBoxItem)kenikiComboBox.getSelectedItem();
//            if (eigyo != null && !eigyo.toString().equals("")) {
//                int eigyoCd = Integer.parseInt(kenikiComboBox.getSelectedCode());
//                // 県域CDを設定します。
//                bilCp.setEigyoCd(eigyoCd);
//                // 県域名称を設定します。
//                bilCp.setEigyoNm(eigyo.toString());
//            }
//        }
//        // サービスセンタ情報です。
//        if (scComboBox.isEnabled()) {
//            BaseComboBoxItem sc = (BaseComboBoxItem)scComboBox.getSelectedItem();
//            if (sc != null && !sc.toString().equals("")) {
//                int scCd = Integer.parseInt(scComboBox.getSelectedCode());
//                // サービスセンタCDを設定します。
//                bilCp.setScCd(scCd);
//                // サービスセンタ名称を設定します。
//                bilCp.setScNm(sc.toString());
//            }
//        }
//        // v2_2-49 削除開始
//        //// ビル情報です。
//        //if (billComboBox.isEnabled()) {
//            //BaseComboBoxItem bill = (BaseComboBoxItem)billComboBox.getSelectedItem();
//            //if (bill != null && !bill.toString().equals("")) {
//                //String billId = billComboBox.getSelectedCode();
//                //// ビルIDを設定します。
//                //bilCp.setBillId(billId);
//                //// ビル名称を設定します。
//                //bilCp.setBillNm(bill.toString());
//            //}
//        //}
//        // v2_2-49 削除終了
//
//        // 端末共通情報オブジェクト
//        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//
//        // 全国監視端末の場合の設定
//        if (clientInfo.isAllAreasClient()) {
//            bilCp.setWeOpcFlg(BilDataReqBO.WEOPC_FLG_ALL);
//        } else {
//            bilCp.setWeOpcFlg(Integer.parseInt(clientInfo.getConnOpcKbn()));
//        }
//
//        // 業拡判断フラグを設定します。
//        bilCp.setGyokakuFlg(BilSrchCP.GYOKAKU_MODE_OFF);
//
//        // v2_2-49 追加開始
//        if (MHH.isDebug()) {
//            MHH.debug("ビル検索引渡しパラメータ:" + bilCp.toString());
//        }
//        // v2_2-49 追加終了
//
//        // ビル検索画面を起動します。
//        final IBilSrchCallBack callBack = this;
//        // CWK2-0053 MA 修正行
////        BilSrchCL bilCl = new BilSrchCL(callBack);
//        bilCl = new BilSrchCL(callBack);
//        bilCl.setVisible(true);
//        bilCl.receiveParentParameter(bilCp);
//        bilCl.displayBilSrch();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 設備･号器コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備･号器コンボボックス
     */
    protected BaseComboBox getSetubiGoukiComboBox() {
      // IV-V1-2-1 削除開始
//        if (setubiGoukiComboBox == null) {
//            setubiGoukiComboBox = new BaseComboBox();
//            // CWII-1533 SI 修正行
//            //setubiGoukiComboBox.setBounds(249, 43, 430, 25);
//            setubiGoukiComboBox.setBounds(269, 43, 430, 25);
//
//            setubiGoukiComboBox.addItemListener(new java.awt.event.ItemListener() {
//                public void itemStateChanged(java.awt.event.ItemEvent e) {
//                        if (e.getStateChange() == ItemEvent.SELECTED) {
//                            if (MHH.isDebug()) {
//                                MHH.debug("設備･号器イベント");
//                            }
//                            setComboEnabled();
//                        }
//                    }
//                });
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更行
      // return setubiGoukiComboBox;
      return null;
    }

    /**
     * <p>[概 要] フロアコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアコンボボックス
     */
    protected BaseComboBox getFloorComboBox() {
      // IV-V1-2-1 削除開始
//        if (floorComboBox == null) {
//            floorComboBox = new BaseComboBox();
//            // CWII-1533 SI 修正行
//            //floorComboBox.setBounds(78, 43, 88, 25);
//            floorComboBox.setBounds(78, 43, 108, 25);
//            floorComboBox.addItemListener(new java.awt.event.ItemListener() {
//                public void itemStateChanged(java.awt.event.ItemEvent e) {
//                        if (e.getStateChange() == ItemEvent.SELECTED) {
//                            combChangeActionPerformed(4);
//                        }
//                    }
//                });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return floorComboBox;
      return null;
    }

    /**
     * <p>[概 要] ビルコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルコンボボックス
     */
    protected BaseComboBox getBillComboBox() {
      // IV-V1-2-1 削除開始
//        if (billComboBox == null) {
//            billComboBox = new BaseComboBox();
//            // CWII-1533 SI 修正行
//            //billComboBox.setBounds(642, 12, 184, 25);
//            billComboBox.setBounds(702, 12, 184, 25);
//
//            billComboBox.addItemListener(new java.awt.event.ItemListener() {
//                public void itemStateChanged(java.awt.event.ItemEvent e) {
//                        if (e.getStateChange() == ItemEvent.SELECTED) {
//                            combChangeActionPerformed(3);
//                        }
//                    }
//                });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return billComboBox;
      return null;
    }

    /**
     * <p>[概 要] サービスセンタコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタコンボボックス
     */
    protected BaseComboBox getScComboBox() {
      // IV-V1-2-1 削除開始
//        if (scComboBox == null) {
//            scComboBox = new BaseComboBox();
//            // CWII-1533 SI 修正行
//            //scComboBox.setBounds(434, 12, 148, 25);
//            scComboBox.setBounds(474, 12, 168, 25);
//
//            scComboBox.addItemListener(new java.awt.event.ItemListener() {
//                public void itemStateChanged(java.awt.event.ItemEvent e) {
//                        if (e.getStateChange() == ItemEvent.SELECTED) {
//                            combChangeActionPerformed(2);
//                        }
//                    }
//                });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return scComboBox;
      return null;
    }

    /**
     * <p>[概 要] 県域コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域コンボボックス
     */
    protected BaseComboBox getKenikiComboBox() {
      // IV-V1-2-1 削除開始
//        if (kenikiComboBox == null) {
//            kenikiComboBox = new BaseComboBox();
//            // CWII-1533 SI 修正行
//            //kenikiComboBox.setBounds(226, 12, 88, 25);
//            kenikiComboBox.setBounds(246, 12, 108, 25);
//
//            kenikiComboBox.addItemListener(new java.awt.event.ItemListener() {
//                public void itemStateChanged(java.awt.event.ItemEvent e) {
//                        if (e.getStateChange() == ItemEvent.SELECTED) {
//                            combChangeActionPerformed(1);
//                        }
//                    }
//                });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return kenikiComboBox;
      return null;
    }

    /**
     * <p>[概 要] エリアコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアコンボボックス
     */
    protected BaseComboBox getAreaComboBox() {
      // IV-V1-2-1 削除開始
//        if (areaComboBox == null) {
//            areaComboBox = new BaseComboBox();
//            // CWII-1533 SI 修正行
//            //areaComboBox.setBounds(78, 12, 88, 25);
//            areaComboBox.setBounds(78, 12, 108, 25);
//
//            areaComboBox.addItemListener(new java.awt.event.ItemListener() {
//                public void itemStateChanged(java.awt.event.ItemEvent e) {
//                        if (e.getStateChange() == ItemEvent.SELECTED) {
//                            combChangeActionPerformed(0);
//                        }
//                    }
//                });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return areaComboBox;
      return null;
    }

    /**
     * <p>[概 要] 連絡先区分コンボボックスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先区分コンボボックス
     */
    private BaseComboBox getRenrakuKbnComboBox() {
      // IV-V1-2-1 削除開始
//        if (renrakuKbnComboBox == null) {
//            renrakuKbnComboBox = new BaseComboBox();
//            renrakuKbnComboBox.setBounds(102, 12, 124, 25);
//
//            renrakuKbnComboBox.addItemListener(new java.awt.event.ItemListener() {
//                public void itemStateChanged(java.awt.event.ItemEvent e) {
//                        if (e.getStateChange() == ItemEvent.SELECTED) {
//                            renrakuKbnCombChangeActionPerformed();
//                        }
//                    }
//                });
//
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return renrakuKbnComboBox;
      return null;
    }

    /**
     * <p>[概 要] 電話ボタンです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話ボタン
     */
    private BaseButton getTelButton() {
      // IV-V1-2-1 削除開始
//        if (telButton == null) {
//            telButton = new BaseButton();
//            telButton.setText("電 話");
//            telButton.setLocation(12, 12);
//            telButton.setEnabled(false);
//            telButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 激甚フラグチェックをします。
//                    if (isGekijin(Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn()))) {
//                        return;
//                    }
//                    telBtnActnPerformed();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return telButton;
      return null;
    }

    /**
     * <p>[概 要] Sophiaの連絡先区分を新OPSの連絡先区分に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param renrakuKbnSophia Sophiaの連絡先区分です。
     * @return renrakuKbnNewOps 新OPSの連絡先区分です。
     */
    protected int renrakuKbnSophiaToNewOps(int renrakuKbnSophia) {
      // IV-V1-2-1 削除開始
//        int renrakuKbnNewOps = NullValueConstants.INT_NULL;
//
//        if (renrakuKbnSophia == SophiaRenrakuKbnCdConstants.CUSTOMER) {
//            renrakuKbnNewOps = SupportRenrakuKbnCdConstants.CUSTOMER;
//        } else if (renrakuKbnSophia == SophiaRenrakuKbnCdConstants.EPC) {
//            renrakuKbnNewOps = SupportRenrakuKbnCdConstants.EPC;
//        } else if (renrakuKbnSophia == SophiaRenrakuKbnCdConstants.MAKER) {
//            renrakuKbnNewOps = SupportRenrakuKbnCdConstants.MAKER;
//        } else if (renrakuKbnSophia == SophiaRenrakuKbnCdConstants.SUPPLIER) {
//            renrakuKbnNewOps = SupportRenrakuKbnCdConstants.SUPPLIER;
//        } else if (renrakuKbnSophia == SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION) {
//            renrakuKbnNewOps = SupportRenrakuKbnCdConstants.NTTFFE_ORGANIZATION;
//        } else if (renrakuKbnSophia == SophiaRenrakuKbnCdConstants.NTTFFE_INDIVIDUAL) {
//            renrakuKbnNewOps = SupportRenrakuKbnCdConstants.NTTFFE_INDIVIDUAL;
//        } else if (renrakuKbnSophia == SophiaRenrakuKbnCdConstants.BILL) {
//            renrakuKbnNewOps = SupportRenrakuKbnCdConstants.BUILDING;
//        } else if (renrakuKbnSophia == SophiaRenrakuKbnCdConstants.OTHER) {
//            renrakuKbnNewOps = SupportRenrakuKbnCdConstants.OTHER;
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("Sophiaの連絡先区分:" + renrakuKbnSophia + "新OPSの連絡先区分:" + renrakuKbnNewOps);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return renrakuKbnNewOps;
      return Integer.MIN_VALUE;
    }

    /**
     * <p>[概 要] 新OPSの連絡先区分をSophiaの連絡先区分に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param renrakuKbnNewOps 新OPSの連絡先区分です。
     * @return renrakuKbnSophia Sophiaの連絡先区分です。
     */
    protected int renrakuKbnNewOpsToSophia(int renrakuKbnNewOps) {
      // IV-V1-2-1 削除開始
//        int renrakuKbnSophia = NullValueConstants.INT_NULL;
//
//        if (renrakuKbnNewOps == RenrakuKbnCdConstants.NTTFFE_ORGANIZATION) {
//            renrakuKbnSophia = SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION;
//        } else if (renrakuKbnNewOps == RenrakuKbnCdConstants.CUSTOMER) {
//            renrakuKbnSophia = SophiaRenrakuKbnCdConstants.CUSTOMER;
//        } else if (renrakuKbnNewOps == RenrakuKbnCdConstants.EPC) {
//            renrakuKbnSophia = SophiaRenrakuKbnCdConstants.EPC;
//        } else if (renrakuKbnNewOps == RenrakuKbnCdConstants.OTHER) {
//            renrakuKbnSophia = SophiaRenrakuKbnCdConstants.OTHER;
//        } else if (renrakuKbnNewOps == RenrakuKbnCdConstants.NTTFFE_INDIVIDUAL) {
//            renrakuKbnSophia = SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION;
//        } else if (renrakuKbnNewOps == RenrakuKbnCdConstants.MAKER) {
//            renrakuKbnSophia = SophiaRenrakuKbnCdConstants.MAKER;
//        } else if (renrakuKbnNewOps == RenrakuKbnCdConstants.SUPPLIER) {
//            renrakuKbnSophia = SophiaRenrakuKbnCdConstants.SUPPLIER;
//        } else if (renrakuKbnNewOps == RenrakuKbnCdConstants.BILL) {
//            renrakuKbnSophia = SophiaRenrakuKbnCdConstants.BILL;
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("新OPSの連絡先区分:" + renrakuKbnNewOps + "Sophiaの連絡先区分:" + renrakuKbnSophia);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return renrakuKbnSophia;
      return Integer.MIN_VALUE;
    }

    /**
     * <p>[概 要] 電話ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void telBtnActnPerformed() {

        // CWK2-0134 SI4 修正開始
//        int workRenrakuKbn = NullValueConstants.INT_NULL;
//        // CWK2-0318PT 修正開始
////        workRenrakuKbn = keepRenrakuKbn;
//        // 直接入力或いはスプレットシート選択の判断
//        if (isDirectInput()) {
//          workRenrakuKbn = Integer.parseInt(renrakuKbnComboBox.getSelectedCode());
//        } else {
//            workRenrakuKbn = keepRenrakuKbn;
//        }
//        // CWK2-0318PT 修正終了
//
//        // NTT、お客様、電力会社、調達先、その他の場合です。
//        // CWK2-0318PT 修正開始
//        if (workRenrakuKbn == SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION
//                || workRenrakuKbn == SophiaRenrakuKbnCdConstants.CUSTOMER
//                || workRenrakuKbn == SophiaRenrakuKbnCdConstants.EPC
//                || workRenrakuKbn == SophiaRenrakuKbnCdConstants.SUPPLIER
//                || workRenrakuKbn == SophiaRenrakuKbnCdConstants.OTHER) {
////        if (keepRenrakuKbn == SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION
////                || keepRenrakuKbn == SophiaRenrakuKbnCdConstants.CUSTOMER
////                || keepRenrakuKbn == SophiaRenrakuKbnCdConstants.EPC
////                || keepRenrakuKbn == SophiaRenrakuKbnCdConstants.SUPPLIER
////                || keepRenrakuKbn == SophiaRenrakuKbnCdConstants.OTHER) {
//        // CWK2-0318PT 修正終了
//            // スプレットシートがチェックされていない場合は直接入力で画面を開きます。
//            if (checkCount < 1) {
//                // 電話画面間パラメータを作成します。
//                // 入力された文字列が番号かチェックします。
//                if (!chkTelNumberValidation(telTextField.getText())) {
//                    // エラーメッセージを表示します。
//                    telTextField.requestFocus();
//                    telTextField.select(0, telTextField.getText().length());
//                    textErrorMsgDlg(TEL_FAX_ERR, telTextField.getText());
//                    return;
//                }
//
//                // 電話画面間パラメータを作ります。
//                TelContactOtherCP telCp = callTEL(telTextField.getText());
//                // 東西OPC識別CDをセットします。
//                // 端末共通情報オブジェクト
//                ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//                telCp.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));
//                // 連絡先区分をセットします。
//                // CWK2-0318PT 修正開始
////                if (cpRenrakuKbn == NullValueConstants.INT_NULL) {
////                    keepRenrakuKbn = SophiaRenrakuKbnCdConstants.OTHER;
////                    keepRenrakuKbn = Integer.parseInt(renrakuKbnComboBox.getSelectedCode());
////                } else {
////                    telCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(cpRenrakuKbn));
////                }
//                // CWK2-0030SI4 修正開始
////                telCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(workRenrakuKbn));
//                // 直接入力の場合、NTT-F/FE連絡先一覧に関しては必ず「個人」として画面遷移します。
//                if (SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION != workRenrakuKbn) {
//                    telCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(workRenrakuKbn));
//                } else {
//                    telCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(SophiaRenrakuKbnCdConstants.NTTFFE_INDIVIDUAL));
//                }
//                // CWK2-0030SI4 修正終了
//
//                // CWK2-0318PT 修正終了
//                // 対応画面フラグを設定します。
//                telCp.setTaiouGamenFlg(taiouGamenFlag);
//                // エリア
//                if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSitenCd(paramCp.getSitenCd());
//                }
//                // 県域
//                if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//                    telCp.setEigyoCd(paramCp.getEigyoCd());
//                }
//                // サービスセンタ
//                if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//                    telCp.setScCd(paramCp.getScCd());
//                }
//                // ビル名称
//                if (paramCp.getBillTaNm() != null) {
//                    telCp.setBillTaNm(SComFomatter.convertToNull(paramCp.getBillTaNm()));
//                }
//                // 設置フロアＣＤ
//                if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
//                    telCp.setFloorCd(paramCp.getFloorCd());
//                }
//                // 設置フロア名称
//                if (paramCp.getFloorTaNm() != null) {
//                    telCp.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
//                }
//                // 警報内容
//                if (paramCp.getKeihouTaNm() != null) {
//                    telCp.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
//                }
//                // 警報種別
//                if (paramCp.getKeihousbtNm() != null) {
//                    telCp.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
//                }
//                // 資産管理事業所ＣＤ
//                if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSisnjgshCd(paramCp.getSisnjgshCd());
//                }
//                // 資産管理会社ＣＤ（ビル）
//                if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSisnkaiCd(paramCp.getSisnkaiCd());
//                }
//                // 資産管理会社ＣＤ（混在）
//                if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
//                }
//                // 資産管理会社名称（混在）
//                if (paramCp.getSisnkaiTaNm() != null) {
//                    telCp.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
//                }
//                // 対応分類名称
//                if (paramCp.getTaioubunruiNm() != null) {
//                    telCp.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
//                }
//                // 対応装置名称
//                if (paramCp.getTaiouSotNm() != null) {
//                    telCp.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
//                }
//                // ビルID
//                if (paramCp.getBillId() != null) {
//                    telCp.setBillId(paramCp.getBillId());
//                }
//                // 監視装置ID
//                if (paramCp.getSotiId() != null) {
//                    telCp.setSotiId(paramCp.getSotiId());
//                }
//
//                // 電話メーカ画面を起動します。
//                TelContactOtherCL telCl = new TelContactOtherCL();
//                telCl.receiveParameter(telCp);
//                if (!telCl.isVisible()) {
//                    telCl.setVisible(true);
//                }
//
//                // CWK2-0318PT バグ修正による削除開始
////                keepRenrakuKbn = workRenrakuKbn;
//                // CWK2-0318PT バグ修正による削除終了
//
//                return;
//            }
//
//            // 選択された連絡先を表示します。
//            if (nttTelRenId != null) {
//                // 電話画面間パラメータを作成します。電話番号昼をセットします。
//                TelContactOtherCP telCp = callTEL(nttTelKaisyaH);
//                // 東西OPC識別CDをセットします。
//                if (searchType == COMBO_SEARCH) {
//                    telCp.setOpcSbtCd(opsSbtCd);
//                } else {
//                    // 端末共通情報オブジェクト
//                    ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//                    telCp.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));
//                }
//                // 番号夜をセットします。
//                telCp.setTelCompNight(nttTelKaisyaY);
//                // 番号携帯をセットします。
//                telCp.setTelMobile(nttTelKeitai);
//                // 番号自宅をセットします。
//                telCp.setTelHome(nttTelJitaku);
//
//                // 連絡先IDをセットします。
//                telCp.setRenrakuId(nttTelRenId);
//                // 連絡先部署名称をセットします。
//                telCp.setRenrakuBumnNm(SComFomatter.convertToNull(nttTelRenBusyo));
//                // 連絡先会社名称をセットします。
//                telCp.setRenrakuCompNm(SComFomatter.convertToNull(nttTelRenKaisya));
//                // 連絡先担当者名称をセットします。
//                telCp.setRenrakuAiteNm(SComFomatter.convertToNull(nttRenTantousya));
//                // 連絡先区分をセットします。
//                // CWK2-0006SI4 削除開始
////                if (cpRenrakuKbn == NullValueConstants.INT_NULL) {
//                // CWK2-0006SI4 削除終了
//                    // CWK2-0318PT 修正開始
////                    telCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(keepRenrakuKbn));
//                    // CWK2-0318PT 修正終了
//
//                // CWK2-0030SI4 修正開始
////                telCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(workRenrakuKbn));
//                for (int i = 0; contactBo.getCustomerResultCount() * ROW_GROUP_SIZE - 1 > i; i++) {
//                    if (nttRenrakuKbn[i] != null) {
//                        telCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(Integer.parseInt(nttRenrakuKbn[i])));
//                    }
//                }
//                // CWK2-0030SI4 修正終了
//
//                // CWK2-0006SI4 削除開始
////                } else {
////                    telCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(cpRenrakuKbn));
////                }
//                // CWK2-0006SI4 削除終了
//                // 対応画面フラグを設定します。
//                telCp.setTaiouGamenFlg(taiouGamenFlag);
//
//                // エリア
//                if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSitenCd(paramCp.getSitenCd());
//                }
//                // 県域
//                if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//                    telCp.setEigyoCd(paramCp.getEigyoCd());
//                }
//                // サービスセンタ
//                if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//                    telCp.setScCd(paramCp.getScCd());
//                }
//                // ビル名称
//                if (paramCp.getBillTaNm() != null) {
//                    telCp.setBillTaNm(SComFomatter.convertToNull(paramCp.getBillTaNm()));
//                }
//                // 設置フロアＣＤ
//                if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
//                    telCp.setFloorCd(paramCp.getFloorCd());
//                }
//                // 設置フロア名称
//                if (paramCp.getFloorTaNm() != null) {
//                    telCp.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
//                }
//                // 警報内容
//                if (paramCp.getKeihouTaNm() != null) {
//                    telCp.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
//                }
//                // 警報種別
//                if (paramCp.getKeihousbtNm() != null) {
//                    telCp.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
//                }
//                // 資産管理事業所ＣＤ
//                if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSisnjgshCd(paramCp.getSisnjgshCd());
//                }
//                // 資産管理会社ＣＤ（ビル）
//                if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSisnkaiCd(paramCp.getSisnkaiCd());
//                }
//                // 資産管理会社ＣＤ（混在）
//                if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
//                }
//                // 資産管理会社名称（混在）
//                if (paramCp.getSisnkaiTaNm() != null) {
//                    telCp.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
//                }
//                // 対応分類名称
//                if (paramCp.getTaioubunruiNm() != null) {
//                    telCp.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
//                }
//                // 対応装置名称
//                if (paramCp.getTaiouSotNm() != null) {
//                    telCp.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
//                }
//                // ビルID
//                if (paramCp.getBillId() != null) {
//                    telCp.setBillId(paramCp.getBillId());
//                }
//                // 監視装置ID
//                if (paramCp.getSotiId() != null) {
//                    telCp.setSotiId(paramCp.getSotiId());
//                }
//
//                // 電話画面を起動します。
//                TelContactOtherCL telCl = new TelContactOtherCL();
//                telCl.receiveParameter(telCp);
//                if (!telCl.isVisible()) {
//                    telCl.setVisible(true);
//                }
//            }
//
//        // メーカの場合
//        // CWK2-0318PT 修正開始
////        } else if (keepRenrakuKbn == SophiaRenrakuKbnCdConstants.MAKER) {
//        } else if (workRenrakuKbn == SophiaRenrakuKbnCdConstants.MAKER) {
//        // CWK2-0318PT 修正終了
//
//            // スプレットシートがチェックされていない場合は直接入力で画面を開きます。
//            if (checkCount < 1) {
//                // 電話画面間パラメータを作成します。
//                // 入力された文字列が番号かチェックします。
//                if (!chkTelNumberValidation(telTextField.getText())) {
//                    // エラーメッセージを表示します。
//                    telTextField.requestFocus();
//                    telTextField.select(0, telTextField.getText().length());
//                    textErrorMsgDlg(TEL_FAX_ERR, telTextField.getText());
//                    return;
//                }
//
//                // 電話画面間パラメータを作ります。
//                TelContactOtherCP telCp = callTEL(telTextField.getText());
//                // 東西OPC識別CDをセットします。
//                // 端末共通情報オブジェクト
//                ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//                telCp.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));
//                // 連絡先区分をセットします。
//                // CWK2-0318PT 修正開始
////                if (cpRenrakuKbn == NullValueConstants.INT_NULL) {
////                    keepRenrakuKbn = SophiaRenrakuKbnCdConstants.OTHER;
////                    telCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(keepRenrakuKbn));
////                } else {
////                    telCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(cpRenrakuKbn));
////                }
//                telCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(workRenrakuKbn));
//                // CWK2-0318PT 修正終了
//                // 対応画面フラグを設定します。
//                telCp.setTaiouGamenFlg(taiouGamenFlag);
//
//                // エリア
//                if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSitenCd(paramCp.getSitenCd());
//                }
//                // 県域
//                if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//                    telCp.setEigyoCd(paramCp.getEigyoCd());
//                }
//                // サービスセンタ
//                if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//                    telCp.setScCd(paramCp.getScCd());
//                }
//                // ビル名称
//                if (paramCp.getBillTaNm() != null) {
//                    telCp.setBillTaNm(SComFomatter.convertToNull(paramCp.getBillTaNm()));
//                }
//                // 設置フロアＣＤ
//                if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
//                    telCp.setFloorCd(paramCp.getFloorCd());
//                }
//                // 設置フロア名称
//                if (paramCp.getFloorTaNm() != null) {
//                    telCp.setFloorTaNm(paramCp.getFloorTaNm());
//                }
//                // 警報内容
//                if (paramCp.getKeihouTaNm() != null) {
//                    telCp.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
//                }
//                // 警報種別
//                if (paramCp.getKeihousbtNm() != null) {
//                    telCp.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
//                }
//                // 資産管理事業所ＣＤ
//                if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSisnjgshCd(paramCp.getSisnjgshCd());
//                }
//                // 資産管理会社ＣＤ（ビル）
//                if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSisnkaiCd(paramCp.getSisnkaiCd());
//                }
//                // 資産管理会社ＣＤ（混在）
//                if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
//                }
//                // 資産管理会社名称（混在）
//                if (paramCp.getSisnkaiTaNm() != null) {
//                    telCp.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
//                }
//                // 対応分類名称
//                if (paramCp.getTaioubunruiNm() != null) {
//                    telCp.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
//                }
//                // 対応装置名称
//                if (paramCp.getTaiouSotNm() != null) {
//                    telCp.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
//                }
//                // ビルID
//                if (paramCp.getBillId() != null) {
//                    telCp.setBillId(paramCp.getBillId());
//                }
//                // 監視装置ID
//                if (paramCp.getSotiId() != null) {
//                    telCp.setSotiId(paramCp.getSotiId());
//                }
//
//                // 電話メーカ画面を起動します。
//                TelContactOtherCL telCl = new TelContactOtherCL();
//                telCl.receiveParameter(telCp);
//                if (!telCl.isVisible()) {
//                    telCl.setVisible(true);
//                }
//
//                // CWK2-0318PT バグ修正による削除開始
////                keepRenrakuKbn = workRenrakuKbn;
//                // CWK2-0318PT バグ修正による削除終了
//
//                return;
//            }
//
//            if (makerTel != null) {
//                // 電話画面間パラメータを作ります。
//                TelContactOtherCP telCp = callTEL(makerTel);
//                // 東西OPC識別CDをセットします。
//                if (searchType == COMBO_SEARCH) {
//                    telCp.setOpcSbtCd(opsSbtCd);
//                } else {
//                    // 端末共通情報オブジェクト
//                    ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//                    telCp.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));
//                }
//                // 連絡先部署名称をセットします。
//                telCp.setRenrakuBumnNm(SComFomatter.convertToNull(makerTelRenBusyo));
//                // 連絡先会社名称をセットします。
//                telCp.setRenrakuCompNm(SComFomatter.convertToNull(makerTelRenKaisya));
//                // 連絡先区分をセットします。
//                // CWK2-0006SI4 削除開始
////                if (cpRenrakuKbn == NullValueConstants.INT_NULL) {
//                // CWK2-0006SI4 削除終了
//                    // CWK2-0318PT 修正開始
////                    telCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(keepRenrakuKbn));
//                telCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(workRenrakuKbn));
//                    // CWK2-0318PT 修正終了
//                // CWK2-0006SI4 削除開始
////                } else {
////                    telCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(cpRenrakuKbn));
////                }
//                // CWK2-0006SI4 削除終了
//                // 対応画面フラグを設定します。
//                telCp.setTaiouGamenFlg(taiouGamenFlag);
//
//                // 連絡先IDをセットします。
//                if (makerTelRenId != null) {
//                    telCp.setMakerrenCd(Integer.parseInt(makerTelRenId));
//                }
//                // 連絡先会社CDをセットします。
//                if (makerTelRenKaisyaCd != null) {
//                    telCp.setMakerCd(Integer.parseInt(makerTelRenKaisyaCd));
//                }
//
//                // エリア
//                if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSitenCd(paramCp.getSitenCd());
//                }
//                // 県域
//                if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//                    telCp.setEigyoCd(paramCp.getEigyoCd());
//                }
//                // サービスセンタ
//                if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//                    telCp.setScCd(paramCp.getScCd());
//                }
//                // ビル名称
//                if (paramCp.getBillTaNm() != null) {
//                    telCp.setBillTaNm(SComFomatter.convertToNull(paramCp.getBillTaNm()));
//                }
//                // 設置フロアＣＤ
//                if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
//                    telCp.setFloorCd(paramCp.getFloorCd());
//                }
//                // 設置フロア名称
//                if (paramCp.getFloorTaNm() != null) {
//                    telCp.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
//                }
//                // 警報内容
//                if (paramCp.getKeihouTaNm() != null) {
//                    telCp.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
//                }
//                // 警報種別
//                if (paramCp.getKeihousbtNm() != null) {
//                    telCp.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
//                }
//                // 資産管理事業所ＣＤ
//                if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSisnjgshCd(paramCp.getSisnjgshCd());
//                }
//                // 資産管理会社ＣＤ（ビル）
//                if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSisnkaiCd(paramCp.getSisnkaiCd());
//                }
//                // 資産管理会社ＣＤ（混在）
//                if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
//                }
//                // 資産管理会社名称（混在）
//                if (paramCp.getSisnkaiTaNm() != null) {
//                    telCp.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
//                }
//                // 対応分類名称
//                if (paramCp.getTaioubunruiNm() != null) {
//                    telCp.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
//                }
//                // 対応装置名称
//                if (paramCp.getTaiouSotNm() != null) {
//                    telCp.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
//                }
//                // ビルID
//                if (paramCp.getBillId() != null) {
//                    telCp.setBillId(paramCp.getBillId());
//                }
//                // 監視装置ID
//                if (paramCp.getSotiId() != null) {
//                    telCp.setSotiId(paramCp.getSotiId());
//                }
//
//                if (MHH.isDebug()) {
//                    MHH.debug("連絡先一覧画面 => 電話（その他）画面" + telCp.toString());
//                }
//
//                // 電話メーカ画面を起動します。
//                TelContactOtherCL telCl = new TelContactOtherCL();
//                telCl.receiveParameter(telCp);
//                if (!telCl.isVisible()) {
//                    telCl.setVisible(true);
//                }
//            }
//
//        // ビルの場合です。
//        // CWK2-0318PT 修正開始
////        } else if (keepRenrakuKbn == SophiaRenrakuKbnCdConstants.BILL) {
//        } else if (workRenrakuKbn == SophiaRenrakuKbnCdConstants.BILL) {
//        // CWK2-0318PT 修正終了
//
//            // スプレットシートがチェックされていない場合は直接入力で画面を開きます。
//            if (checkCount < 1) {
//                // 電話画面間パラメータを作成します。
//                // 入力された文字列が番号かチェックします。
//                if (!chkTelNumberValidation(telTextField.getText())) {
//                    // エラーメッセージを表示します。
//                    telTextField.requestFocus();
//                    telTextField.select(0, telTextField.getText().length());
//                    textErrorMsgDlg(TEL_FAX_ERR, telTextField.getText());
//                    return;
//                }
//
//                // 電話画面間パラメータを作ります。
//                TelContactOtherCP telCp = callTEL(telTextField.getText());
//                // 東西OPC識別CDをセットします。
//                // 端末共通情報オブジェクト
//                ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//                telCp.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));
//                // 打ち合わせ番号をセットします。
//                telCp.setTelIp(telTextField.getText());
//                // ビル名称をセットします。
//                telCp.setBillNm(billTelRenId);
//                // 連絡先IDをセットします。
//                telCp.setRenrakuId(billTelBill);
//                // 連絡先区分をセットします。
//                // CWK2-0318PT 修正開始
////                if (cpRenrakuKbn == NullValueConstants.INT_NULL) {
////                    keepRenrakuKbn = SophiaRenrakuKbnCdConstants.OTHER;
////                    telCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(keepRenrakuKbn));
////                } else {
////                    telCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(cpRenrakuKbn));
////                }
//                telCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(workRenrakuKbn));
//                // CWK2-0318PT 修正終了
//                // 対応画面フラグを設定します。
//                telCp.setTaiouGamenFlg(taiouGamenFlag);
//                // エリア
//                if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSitenCd(paramCp.getSitenCd());
//                }
//                // 県域
//                if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//                    telCp.setEigyoCd(paramCp.getEigyoCd());
//                }
//                // サービスセンタ
//                if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//                    telCp.setScCd(paramCp.getScCd());
//                }
//                // ビル名称
//                if (paramCp.getBillTaNm() != null) {
//                    telCp.setBillTaNm(SComFomatter.convertToNull(paramCp.getBillTaNm()));
//                }
//                // 設置フロアＣＤ
//                if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
//                    telCp.setFloorCd(paramCp.getFloorCd());
//                }
//                // 設置フロア名称
//                if (paramCp.getFloorTaNm() != null) {
//                    telCp.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
//                }
//                // 警報内容
//                if (paramCp.getKeihouTaNm() != null) {
//                    telCp.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
//                }
//                // 警報種別
//                if (paramCp.getKeihousbtNm() != null) {
//                    telCp.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
//                }
//                // 資産管理事業所ＣＤ
//                if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSisnjgshCd(paramCp.getSisnjgshCd());
//                }
//                // 資産管理会社ＣＤ（ビル）
//                if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSisnkaiCd(paramCp.getSisnkaiCd());
//                }
//                // 資産管理会社ＣＤ（混在）
//                if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
//                }
//                // 資産管理会社名称（混在）
//                if (paramCp.getSisnkaiTaNm() != null) {
//                    telCp.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
//                }
//                // 対応分類名称
//                if (paramCp.getTaioubunruiNm() != null) {
//                    telCp.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
//                }
//                // 対応装置名称
//                if (paramCp.getTaiouSotNm() != null) {
//                    telCp.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
//                }
//                // ビルID
//                if (paramCp.getBillId() != null) {
//                    telCp.setBillId(paramCp.getBillId());
//                }
//                // 監視装置ID
//                if (paramCp.getSotiId() != null) {
//                    telCp.setSotiId(paramCp.getSotiId());
//                }
//
//                // 電話メーカ画面を起動します。
//                TelContactOtherCL telCl = new TelContactOtherCL();
//                telCl.receiveParameter(telCp);
//                if (!telCl.isVisible()) {
//                    telCl.setVisible(true);
//                }
//
//                // CWK2-0318PT バグ修正による削除開始
////                keepRenrakuKbn = workRenrakuKbn;
//                // CWK2-0318PT バグ修正による削除終了
//
//                return;
//            }
//
//            // 電話画面間パラメータ
//            if (billTelRenId != null) {
//                // 電話画面間パラメータを作ります。
//                TelContactOtherCP telCp = callTEL(null);
//                // 東西OPC識別CDをセットします。
//                if (searchType == COMBO_SEARCH) {
//                    telCp.setOpcSbtCd(opsSbtCd);
//                } else {
//                    // 端末共通情報オブジェクト
//                    ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//                    telCp.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));
//                }
//                // ビル名称をセットします。
//                telCp.setBillNm(billTelRenId);
//                // 連絡先IDをセットします。
//                telCp.setRenrakuId(billTelBill);
//                // 打ち合わせ番号をセットします。
//                telCp.setTelIp(billTelUTel);
//                // 自ビル収容
//                telCp.setTelBuildingMy(billTelJTel);
//                // 他ビル収容
//                telCp.setTelBuildingOther(billTelTTel);
//                // 連絡先区分をセットします。
//                // CWK2-0006SI4 削除開始
////                if (cpRenrakuKbn == NullValueConstants.INT_NULL) {
//                // CWK2-0006SI4 削除終了
//                    // CWK2-0318PT 修正開始
////                    telCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(keepRenrakuKbn));
//                telCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(workRenrakuKbn));
//                    // CWK2-0318PT 修正終了
//                // CWK2-0006SI4 削除開始
////                } else {
////                    telCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(cpRenrakuKbn));
////                }
//                // CWK2-0006SI4 削除終了
//                // 対応画面フラグを設定します。
//                telCp.setTaiouGamenFlg(taiouGamenFlag);
//                // エリア
//                if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSitenCd(paramCp.getSitenCd());
//                }
//                // 県域
//                if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//                    telCp.setEigyoCd(paramCp.getEigyoCd());
//                }
//                // サービスセンタ
//                if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//                    telCp.setScCd(paramCp.getScCd());
//                }
//                // ビル名称
//                if (paramCp.getBillTaNm() != null) {
//                    telCp.setBillTaNm(SComFomatter.convertToNull(paramCp.getBillTaNm()));
//                }
//                // 設置フロアＣＤ
//                if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
//                    telCp.setFloorCd(paramCp.getFloorCd());
//                }
//                // 設置フロア名称
//                if (paramCp.getFloorTaNm() != null) {
//                    telCp.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
//                }
//                // 警報内容
//                if (paramCp.getKeihouTaNm() != null) {
//                    telCp.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
//                }
//                // 警報種別
//                if (paramCp.getKeihousbtNm() != null) {
//                    telCp.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
//                }
//                // 資産管理事業所ＣＤ
//                if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSisnjgshCd(paramCp.getSisnjgshCd());
//                }
//                // 資産管理会社ＣＤ（ビル）
//                if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSisnkaiCd(paramCp.getSisnkaiCd());
//                }
//                // 資産管理会社ＣＤ（混在）
//                if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
//                    telCp.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
//                }
//                // 資産管理会社名称（混在）
//                if (paramCp.getSisnkaiTaNm() != null) {
//                    telCp.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
//                }
//                // 対応分類名称
//                if (paramCp.getTaioubunruiNm() != null) {
//                    telCp.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
//                }
//                // 対応装置名称
//                if (paramCp.getTaiouSotNm() != null) {
//                    telCp.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
//                }
//                // ビルID
//                if (paramCp.getBillId() != null) {
//                    telCp.setBillId(paramCp.getBillId());
//                }
//                // 監視装置ID
//                if (paramCp.getSotiId() != null) {
//                    telCp.setSotiId(paramCp.getSotiId());
//                }
//
//                // 電話メーカ画面を起動します。
//                TelContactOtherCL telCl = new TelContactOtherCL();
//                telCl.receiveParameter(telCp);
//                if (!telCl.isVisible()) {
//                    telCl.setVisible(true);
//                }
//            }
//        }
      // IV-V1-2-1 削除開始
      
//        // 電話連絡(連絡先一覧)画面へのパラメータを設定します。
//        TelContactOtherCP telCp = null;
//
//        // 直接入力の場合
//        if (checkCount < 1) {
//            // 入力された文字列が番号かチェックします。
//            if (!chkTelNumberValidation(telTextField.getText())) {
//                // エラーメッセージを表示します。
//                telTextField.requestFocus();
//                telTextField.select(0, telTextField.getText().length());
//                textErrorMsgDlg(TEL_FAX_ERR, telTextField.getText());
//                return;
//            }
//
//            // 正しい形式の電話番号の場合、パラメータ(共通)を設定します。
//            telCp = callTEL();
//
//            int wkRenrakuKbn = renrakuKbnSophiaToNewOps(Integer.parseInt(renrakuKbnComboBox.getSelectedCode()));
//
//            // 連絡先区分
//            if (RenrakuKbnCdConstants.NTTFFE_ORGANIZATION == wkRenrakuKbn) {
//                telCp.setRenrakuKbn(RenrakuKbnCdConstants.NTTFFE_INDIVIDUAL);
//            } else {
//                telCp.setRenrakuKbn(wkRenrakuKbn);
//            }
//
//            // 東西OPC識別CD
//            if (paramCp.getOpcSbtCd() != NullValueConstants.INT_NULL) {
//                telCp.setOpcSbtCd(paramCp.getOpcSbtCd());
//            } else {
//                ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//                telCp.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));
//            }
//
//            // 電話番号(会社昼間)を設定します。
//            telCp.setTelCompDay(telTextField.getText());
//            // 電話番号(内線番号)を設定します。
//            telCp.setTelIp(telTextField.getText());
//
//        // コンボ検索および名称検索の場合(スプレッドシート選択)
//        } else {
//            // チェックされた情報を取得します。
//            ContactListResDataBO telData = null;
//            for (int i = 0; i < mainMaxSize; i++) {
//               if (rsvRenrakuInfo[i] != null) {
//                   telData = rsvRenrakuInfo[i];
//                    break;
//                }
//            }
//
//            // パラメータ(共通)を設定します。
//            telCp = callTEL();
//
//            // スプレッドシートで選択されている連絡先を取得します。
//            int wkRenrakuKbn = renrakuKbnSophiaToNewOps(telData.getRenrakuKbn());
//
//            // 連絡先区分(現在選択されている連絡先区分を設定します)
//            telCp.setRenrakuKbn(wkRenrakuKbn);
//
//            // 東西OPC識別CD
//            if (paramCp.getOpcSbtCd() != NullValueConstants.INT_NULL) {
//                telCp.setOpcSbtCd(paramCp.getOpcSbtCd());
//            } else {
//                ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//                telCp.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));
//            }
//
//            // 電話番号を設定します。
//            // 連絡先区分『ビル』の場合
//            if (RenrakuKbnCdConstants.BILL == wkRenrakuKbn) {
//                telCp.setTelIp(telData.getExtTel());
//                telCp.setTelBuildingMy(telData.getRenrakuTel1());
//                telCp.setTelBuildingOther(telData.getRenrakuTel2());
//            } else {
//                telCp.setTelCompDay(telData.getTel1());
//                telCp.setTelCompNight(telData.getTel2());
//                telCp.setTelMobile(telData.getTel3());
//                telCp.setTelHome(telData.getTantoTel());
//            }
//
//            // 連絡先を設定します。
//            // 連絡先区分が『メーカ』の場合
//            if (RenrakuKbnCdConstants.MAKER == wkRenrakuKbn) {
//                // CWK2-0066 MA 修正開始
//                // 連絡先部署名称をセットします。
////                telCp.setRenrakuBumnNm(telData.getBusyoNm());
//                telCp.setRenrakuBumnNm(telData.getRenrakuNm());
//                // 連絡先会社名称をセットします。
////                telCp.setRenrakuCompNm(telData.getCompanyNm());
//                telCp.setRenrakuCompNm(telData.getKaisyaNm());
//                // CWK2-0066 MA 修正終了
//                // 連絡先IDをセットします。
//                telCp.setMakerrenCd(Integer.parseInt(telData.getRenrakuKey()));
//                // 連絡先会社CDをセットします。
//                telCp.setMakerCd(telData.getKaisyaCd());
//            // 連絡先区分が『ビル』の場合
//            } else if (RenrakuKbnCdConstants.BILL == wkRenrakuKbn) {
//                telCp.setBillNm(telData.getBillNm());
//                telCp.setRenrakuId(telData.getRenrakuKey());
//            // 連絡先区分が『お客様』『NTT-F/FE』『電力会社』『調達先』『その他』の場合
//            } else {
//                telCp.setRenrakuId(telData.getRenrakuKey());
//                // CWK2-0066 MA 修正開始
//                // 連絡先部署名称を設定します。
////              telCp.setRenrakuBumnNm(telData.getBusyoNm());
//                telCp.setRenrakuBumnNm(telData.getRenrakuNm());
//                // 連絡先会社名称をセットします。
////                telCp.setRenrakuCompNm(telData.getCompanyNm());
//                telCp.setRenrakuCompNm(telData.getKaisyaNm());
//                // CWK2-0066 MA 修正終了
//                // 連絡先相手名称を設定します。
//                telCp.setRenrakuAiteNm(telData.getTantoNm());
//            }
//        }
//        // 電話連絡(連絡先一覧)画面を起動します。
//        TelContactOtherCL telCl = new TelContactOtherCL();
//        try {
//            telCl.receiveParameter(telCp);
//            if (!telCl.isVisible()) {
//                telCl.setVisible(true);
//            }
//        } catch (Exception e) {
//            // エラーログを出します。
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 直接入力か否かを判定します。</p>
     * <p>[詳 細] スプレットシートを選択していない場合を直接入力とし、
     *            直接入力か否かの判定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0051 PT2 修正により削除。</p>
     * @return 直接入力の場合 true / そうでない場合 false
     * CWK2-0318PT 追加
     */
//    private boolean isDirectInput() {
//        // チェックボックス選択数の判定
//        return this.checkCount < 1;
//    }

    /**
     * <p>[概 要] メールボタンです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メールボタン
     */
    private BaseButton getMailButton() {
      // IV-V1-2-1 削除開始
//        if (mailButton == null) {
//            mailButton = new BaseButton();
//            mailButton.setText("メール");
//            mailButton.setLocation(128, 12);
//            mailButton.setEnabled(false);
//            mailButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 激甚フラグチェックをします。
//                    if (isGekijin(Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn()))) {
//                        return;
//                    }
//                    mailBtnActnPerformed();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return mailButton;
      return null;
    }

    /**
     * <p>[概 要] メールボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void mailBtnActnPerformed() {
        // CWK2-0134 SI4 修正開始
//        int workRenrakuKbn = NullValueConstants.INT_NULL;
//        // CWK2-0318PT 修正開始
////      workRenrakuKbn = keepRenrakuKbn;
//        // 直接入力或いはスプレットシート選択の判断
//        if (isDirectInput()) {
//            workRenrakuKbn = Integer.parseInt(renrakuKbnComboBox.getSelectedCode());
//
//        } else {
//            workRenrakuKbn = keepRenrakuKbn;
//        }
//        // CWK2-0318PT 修正終了
//
//        // NTT、お客様、電力会社、調達先、その他の場合です。
//        // CWK2-0318PT 修正開始
////        if (keepRenrakuKbn == SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION
////                || keepRenrakuKbn == SophiaRenrakuKbnCdConstants.CUSTOMER
////                || keepRenrakuKbn == SophiaRenrakuKbnCdConstants.EPC
////                || keepRenrakuKbn == SophiaRenrakuKbnCdConstants.SUPPLIER
////                || keepRenrakuKbn == SophiaRenrakuKbnCdConstants.OTHER) {
//        if (workRenrakuKbn == SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION
//                || workRenrakuKbn == SophiaRenrakuKbnCdConstants.CUSTOMER
//                || workRenrakuKbn == SophiaRenrakuKbnCdConstants.EPC
//                || workRenrakuKbn == SophiaRenrakuKbnCdConstants.SUPPLIER
//                || workRenrakuKbn == SophiaRenrakuKbnCdConstants.OTHER) {
//        // CWK2-0318PT 修正終了
//            // スプレットシートがチェックされていない場合は直接入力で画面を開きます。
//            if (checkCount < 1) {
//                // メール画面間パラメータを作ります。
//                // 入力された文字列がメールアドレスかチェックします。
//                if (!isMailAddress(mailTextField.getText())) {
//                    // エラーメッセージを表示します。
//                    mailTextField.requestFocus();
//                    mailTextField.select(0, mailTextField.getText().length());
//                    textErrorMsgDlg(MAIL_ERR, mailTextField.getText());
//                    return;
//                }
//
//                // メール画面間パラメータを作ります。
//                MailContactCP mailCp = callMAIL();
//                // 東西OPC識別CDをセットします。
//                // 端末共通情報オブジェクト
//                ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//                mailCp.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));
//                // メールアドレスをセットします。
//                mailCp.setMailAddress(0, mailTextField.getText());
//                // 連絡先区分をセットします。
//                // CWK2-0318PT 修正開始
////                if (cpRenrakuKbn == NullValueConstants.INT_NULL) {
////                    keepRenrakuKbn = SophiaRenrakuKbnCdConstants.OTHER;
////                    keepRenrakuKbn = Integer.parseInt(renrakuKbnComboBox.getSelectedCode());
////                } else {
////                    mailCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(cpRenrakuKbn));
////                }
//
//                // CWK2-0030SI4 修正開始
////                mailCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(workRenrakuKbn));
//                // 直接入力の場合、NTT-F/FE連絡先一覧に関しては必ず「個人」として画面遷移します。
//                if (SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION != workRenrakuKbn) {
//                    mailCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(workRenrakuKbn));
//                } else {
//                    mailCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(SophiaRenrakuKbnCdConstants.NTTFFE_INDIVIDUAL));
//                }
//                // CWK2-0030SI4 修正終了
//             // CWK2-0318PT 修正終了
//                // 対応画面フラグを設定します。
//                mailCp.setTaiouGamenFlg(taiouGamenFlag);
//
//                // エリア
//                if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//                    mailCp.setSitenCd(paramCp.getSitenCd());
//                }
//                // 県域
//                if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//                    mailCp.setEigyoCd(paramCp.getEigyoCd());
//                }
//                // サービスセンタ
//                if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//                    mailCp.setScCd(paramCp.getScCd());
//                }
//                // ビルID
//                if (paramCp.getBillId() != null) {
//                    mailCp.setBillId(paramCp.getBillId());
//                }
//                // 監視装置ID
//                if (paramCp.getSotiId() != null) {
//                    mailCp.setSotiId(paramCp.getSotiId());
//                }
//                // ビル名称
//                if (paramCp.getBillTaNm() != null) {
//                    mailCp.setBillTaNm(SComFomatter.convertToNull(paramCp.getBillTaNm()));
//                }
//                // 設置フロアＣＤ
//                if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
//                    mailCp.setFloorCd(paramCp.getFloorCd());
//                }
//                // 設置フロア名称
//                if (paramCp.getFloorTaNm() != null) {
//                    mailCp.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
//                }
//                // 警報内容
//                if (paramCp.getKeihouTaNm() != null) {
//                    mailCp.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
//                }
//                // 警報種別
//                if (paramCp.getKeihousbtNm() != null) {
//                    mailCp.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
//                }
//                // 資産管理事業所ＣＤ
//                if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//                    mailCp.setSisnjgshCd(paramCp.getSisnjgshCd());
//                }
//                // 資産管理会社ＣＤ（ビル）
//                if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//                    mailCp.setSisnkaiCd(paramCp.getSisnkaiCd());
//                }
//                // 資産管理会社ＣＤ（混在）
//                if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
//                    mailCp.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
//                }
//                // 資産管理会社名称（混在）
//                if (paramCp.getSisnkaiTaNm() != null) {
//                    mailCp.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
//                }
//                // 対応分類名称
//                if (paramCp.getTaioubunruiNm() != null) {
//                    mailCp.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
//                }
//                // 対応装置名称
//                if (paramCp.getTaiouSotNm() != null) {
//                    mailCp.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
//                }
//
//                // メール画面を起動します。
//                MailContactCL mailCl = new MailContactCL();
//                mailCl.receiveParameter(mailCp);
//                if (!mailCl.isVisible()) {
//                    mailCl.setVisible(true);
//                }
//
//                // CWK2-0318PT バグ修正による削除開始
////                keepRenrakuKbn = workRenrakuKbn;
//                // CWK2-0318PT バグ修正による削除終了
//
//                return;
//            }
//
//            // 選択された連絡先情報で表示します。
//            for (int i = 0; contactBo.getCustomerResultCount() * ROW_GROUP_SIZE - 1 > i; i++) {
//                if (nttFaxMailRenId[i] != null) {
//                    // メール画面間パラメータを作成します。
//                    MailContactCP mailCp = callMAIL();
//                    // 東西OPC識別CDをセットします。
//                    if (searchType == COMBO_SEARCH) {
//                        mailCp.setOpcSbtCd(opsSbtCd);
//                    } else {
//                        // 端末共通情報オブジェクト
//                        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//                        mailCp.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));
//                    }
//                    // メールアドレス１をセットします。
//                    if (nttMail[i][0] != null) {
//                        mailCp.setMailAddress(0, SComFomatter.convertToNull(nttMail[i][0]));
//                    }
//                    // メールアドレス２をセットします。
//                    if (nttMail[i][1] != null) {
//                        mailCp.setMailAddress(1, SComFomatter.convertToNull(nttMail[i][1]));
//                    }
//                    // メールアドレス３をセットします。
//                    if (nttMail[i][2] != null) {
//                        mailCp.setMailAddress(2, SComFomatter.convertToNull(nttMail[i][2]));
//                    }
//
//                    // 連絡先部署名称をセットします。
//                    mailCp.setRenrakuBumnNm(SComFomatter.convertToNull(nttFaxMailRenBusyo[i]));
//                    // 連絡先会社名称をセットします。
//                    mailCp.setRenrakuCompNm(SComFomatter.convertToNull(nttFaxMailRenKaisya[i]));
//                    // 連絡先担当者名称をセットします。
//                    mailCp.setRenrakuAiteNm(SComFomatter.convertToNull(nttFaxMailRenTantousya[i]));
//                    // 連絡先IDをセットします。
//                    mailCp.setRenrakuId(nttFaxMailRenId[i]);
//                    // 連絡先区分をセットします。
//                    // CWK2-0006 SI4 修正行
////                    if (cpRenrakuKbn == NullValueConstants.INT_NULL) {
//                        // CWK2-0318PT 修正開始
////                        if (keepRenrakuKbn == SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION) {
////                            if (nttRenrakuKbn[i] != null) {
////                                mailCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(Integer.parseInt(nttRenrakuKbn[i])));
////                            }
////                        } else {
////                            mailCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(keepRenrakuKbn));
////                        }
//                    if (workRenrakuKbn == SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION) {
//                        if (nttRenrakuKbn[i] != null) {
//                            mailCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(Integer.parseInt(nttRenrakuKbn[i])));
//                        }
//                    } else {
//                        mailCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(workRenrakuKbn));
//                    }
//                        // CWK2-0318PT 修正終了
//                    // CWK2-0006 SI4 修正開始
////                    } else {
////                        mailCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(cpRenrakuKbn));
////                    }
//                    // CWK2-0006 SI4 修正終了
//                    // 対応画面フラグを設定します。
//                    mailCp.setTaiouGamenFlg(taiouGamenFlag);
//                    // エリア
//                    if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//                        mailCp.setSitenCd(paramCp.getSitenCd());
//                    }
//                    // 県域
//                    if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//                        mailCp.setEigyoCd(paramCp.getEigyoCd());
//                    }
//                    // サービスセンタ
//                    if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//                        mailCp.setScCd(paramCp.getScCd());
//                    }
//                    // ビルID
//                    if (paramCp.getBillId() != null) {
//                        mailCp.setBillId(paramCp.getBillId());
//                    }
//                    // 監視装置ID
//                    if (paramCp.getSotiId() != null) {
//                        mailCp.setSotiId(paramCp.getSotiId());
//                    }
//                    // ビル名称
//                    if (paramCp.getBillTaNm() != null) {
//                        mailCp.setBillTaNm(SComFomatter.convertToNull(paramCp.getBillTaNm()));
//                    }
//                    // 設置フロアＣＤ
//                    if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
//                        mailCp.setFloorCd(paramCp.getFloorCd());
//                    }
//                    // 設置フロア名称
//                    if (paramCp.getFloorTaNm() != null) {
//                        mailCp.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
//                    }
//                    // 警報内容
//                    if (paramCp.getKeihouTaNm() != null) {
//                        mailCp.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
//                    }
//                    // 警報種別
//                    if (paramCp.getKeihousbtNm() != null) {
//                        mailCp.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
//                    }
//                    // 資産管理事業所ＣＤ
//                    if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//                        mailCp.setSisnjgshCd(paramCp.getSisnjgshCd());
//                    }
//                    // 資産管理会社ＣＤ（ビル）
//                    if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//                        mailCp.setSisnkaiCd(paramCp.getSisnkaiCd());
//                    }
//                    // 資産管理会社ＣＤ（混在）
//                    if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
//                        mailCp.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
//                    }
//                    // 資産管理会社名称（混在）
//                    if (paramCp.getSisnkaiTaNm() != null) {
//                        mailCp.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
//                    }
//                    // 対応分類名称
//                    if (paramCp.getTaioubunruiNm() != null) {
//                        mailCp.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
//                    }
//                    // 対応装置名称
//                    if (paramCp.getTaiouSotNm() != null) {
//                        mailCp.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
//                    }
//
//                    // NTT系のメール画面を起動します。
//                    MailContactCL mailCl = new MailContactCL();
//                    mailCl.receiveParameter(mailCp);
//                    if (!mailCl.isVisible()) {
//                        mailCl.setVisible(true);
//                    }
//                }
//            }
//
//        // メーカの場合です。
//        // CWK2-0318PT 修正開始
////        } else if (keepRenrakuKbn == SophiaRenrakuKbnCdConstants.MAKER) {
//        } else if (workRenrakuKbn == SophiaRenrakuKbnCdConstants.MAKER) {
//        // CWK2-0318PT 修正終了
//            // スプレットシートがチェックされていない場合は直接入力で画面を開きます。
//            if (checkCount < 1) {
//                // メール画面間パラメータを作ります。
//                // 入力された文字列がメールアドレスかチェックします。
//                if (!isMailAddress(mailTextField.getText())) {
//                    // エラーメッセージを表示します。
//                    mailTextField.requestFocus();
//                    mailTextField.select(0, mailTextField.getText().length());
//                    textErrorMsgDlg(MAIL_ERR, mailTextField.getText());
//                    return;
//                }
//
//                // メール画面間パラメータを作ります。
//                MailContactCP mailCp = callMAIL();
//                // 東西OPC識別CDをセットします。
//                // 端末共通情報オブジェクト
//                ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//                mailCp.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));
//                // メールアドレスをセットします。
//                mailCp.setMailAddress(0, mailTextField.getText());
//                // 連絡先区分をセットします。
//                // CWK2-0318PT 修正開始
////                if (cpRenrakuKbn == NullValueConstants.INT_NULL) {
////                    keepRenrakuKbn = SophiaRenrakuKbnCdConstants.OTHER;
////                    mailCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(keepRenrakuKbn));
////                } else {
////                    mailCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(cpRenrakuKbn));
////                }
//                mailCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(workRenrakuKbn));
//                // CWK2-0318PT 修正終了
//                // 対応画面フラグを設定します。
//                mailCp.setTaiouGamenFlg(taiouGamenFlag);
//
//                // エリア
//                if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//                    mailCp.setSitenCd(paramCp.getSitenCd());
//                }
//                // 県域
//                if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//                    mailCp.setEigyoCd(paramCp.getEigyoCd());
//                }
//                // サービスセンタ
//                if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//                    mailCp.setScCd(paramCp.getScCd());
//                }
//                // ビルID
//                if (paramCp.getBillId() != null) {
//                    mailCp.setBillId(paramCp.getBillId());
//                }
//                // 監視装置ID
//                if (paramCp.getSotiId() != null) {
//                    mailCp.setSotiId(paramCp.getSotiId());
//                }
//                // ビル名称
//                if (paramCp.getBillTaNm() != null) {
//                    mailCp.setBillTaNm(SComFomatter.convertToNull(paramCp.getBillTaNm()));
//                }
//                // 設置フロアＣＤ
//                if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
//                    mailCp.setFloorCd(paramCp.getFloorCd());
//                }
//                // 設置フロア名称
//                if (paramCp.getFloorTaNm() != null) {
//                    mailCp.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
//                }
//                // 警報内容
//                if (paramCp.getKeihouTaNm() != null) {
//                    mailCp.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
//                }
//                // 警報種別
//                if (paramCp.getKeihousbtNm() != null) {
//                    mailCp.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
//                }
//                // 資産管理事業所ＣＤ
//                if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//                    mailCp.setSisnjgshCd(paramCp.getSisnjgshCd());
//                }
//                // 資産管理会社ＣＤ（ビル）
//                if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//                    mailCp.setSisnkaiCd(paramCp.getSisnkaiCd());
//                }
//                // 資産管理会社ＣＤ（混在）
//                if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
//                    mailCp.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
//                }
//                // 資産管理会社名称（混在）
//                if (paramCp.getSisnkaiTaNm() != null) {
//                    mailCp.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
//                }
//                // 対応分類名称
//                if (paramCp.getTaioubunruiNm() != null) {
//                    mailCp.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
//                }
//                // 対応装置名称
//                if (paramCp.getTaiouSotNm() != null) {
//                    mailCp.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
//                }
//                // メール画面を起動します。
//                MailContactCL mailCl = new MailContactCL();
//                mailCl.receiveParameter(mailCp);
//                if (!mailCl.isVisible()) {
//                    mailCl.setVisible(true);
//                }
//
//                // CWK2-0318PT バグ修正による削除開始
////                keepRenrakuKbn = workRenrakuKbn;
//                // CWK2-0318PT バグ修正による削除終了
//
//                return;
//            }
//
//            for (int i = 0; contactBo.getMakerResultCount() * ROW_GROUP_SIZE - 1 > i; i++) {
//                // メール画面間パラメータを作成します。
//                if (makerMail[i] != null) {
//                    // メール画面間パラメータを作ります。
//                    MailContactCP mailCp = callMAIL();
//                    // 東西OPC識別CDをセットします。
//                    if (searchType == COMBO_SEARCH) {
//                        mailCp.setOpcSbtCd(opsSbtCd);
//                    } else {
//                        // 端末共通情報オブジェクト
//                        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//                        mailCp.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));
//                    }
//                    // メールアドレスをセットします。
//                    mailCp.setMailAddress(0, SComFomatter.convertToNull(makerMail[i]));
//                    // 連絡先部署名称をセットします。
//                    mailCp.setRenrakuBumnNm(SComFomatter.convertToNull(makerMailRenBusyo[i]));
//                    // 連絡先会社名称をセットします。
//                    mailCp.setRenrakuCompNm(SComFomatter.convertToNull(makerMailRenKaisya[i]));
//                    // 連絡先区分をセットします。
//                    // CWK2-0006SI4 削除開始
////                    if (cpRenrakuKbn == NullValueConstants.INT_NULL) {
//                    // CWK2-0006SI4 削除終了
//                        // CWK2-0318PT 修正開始
////                        mailCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(keepRenrakuKbn));
//                    mailCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(workRenrakuKbn));
//                        // CWK2-0318PT 修正終了
//                    // CWK2-0006SI4 削除開始
////                    } else {
////                        mailCp.setRenrakuKbn(renrakuKbnSophiaToNewOps(cpRenrakuKbn));
////                    }
//                    // CWK2-0006SI4 削除終了
//                    // 対応画面フラグを設定します。
//                    mailCp.setTaiouGamenFlg(taiouGamenFlag);
//
//                    // 連絡先IDをセットします。
//                    if (makerMailRenId[i] != null) {
//                        mailCp.setMakerrenCd(Integer.parseInt(makerMailRenId[i]));
//                    }
//                    // 連絡先会社CDをセットします。
//                    if (makerMailRenKaisyaCd[i] != null) {
//                        mailCp.setMakerCd(Integer.parseInt(makerMailRenKaisyaCd[i]));
//                    }
//
//                    if (MHH.isDebug()) {
//                        MHH.debug("連絡先一覧画面 => メール送信画面" + mailCp.toString());
//                    }
//
//                    // エリア
//                    if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//                        mailCp.setSitenCd(paramCp.getSitenCd());
//                    }
//                    // 県域
//                    if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//                        mailCp.setEigyoCd(paramCp.getEigyoCd());
//                    }
//                    // サービスセンタ
//                    if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//                        mailCp.setScCd(paramCp.getScCd());
//                    }
//                    // ビルID
//                    if (paramCp.getBillId() != null) {
//                        mailCp.setBillId(paramCp.getBillId());
//                    }
//                    // 監視装置ID
//                    if (paramCp.getSotiId() != null) {
//                        mailCp.setSotiId(paramCp.getSotiId());
//                    }
//                    // ビル名称
//                    if (paramCp.getBillTaNm() != null) {
//                        mailCp.setBillTaNm(SComFomatter.convertToNull(paramCp.getBillTaNm()));
//                    }
//                    // 設置フロアＣＤ
//                    if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
//                        mailCp.setFloorCd(paramCp.getFloorCd());
//                    }
//                    // 設置フロア名称
//                    if (paramCp.getFloorTaNm() != null) {
//                        mailCp.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
//                    }
//                    // 警報内容
//                    if (paramCp.getKeihouTaNm() != null) {
//                        mailCp.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
//                    }
//                    // 警報種別
//                    if (paramCp.getKeihousbtNm() != null) {
//                        mailCp.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
//                    }
//                    // 資産管理事業所ＣＤ
//                    if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//                        mailCp.setSisnjgshCd(paramCp.getSisnjgshCd());
//                    }
//                    // 資産管理会社ＣＤ（ビル）
//                    if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//                        mailCp.setSisnkaiCd(paramCp.getSisnkaiCd());
//                    }
//                    // 資産管理会社ＣＤ（混在）
//                    if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
//                        mailCp.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
//                    }
//                    // 資産管理会社名称（混在）
//                    if (paramCp.getSisnkaiTaNm() != null) {
//                        mailCp.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
//                    }
//                    // 対応分類名称
//                    if (paramCp.getTaioubunruiNm() != null) {
//                        mailCp.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
//                    }
//                    // 対応装置名称
//                    if (paramCp.getTaiouSotNm() != null) {
//                        mailCp.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
//                    }
//                    // メーカ画面を起動します。
//                    MailContactCL mailCl = new MailContactCL();
//                    mailCl.receiveParameter(mailCp);
//                    if (!mailCl.isVisible()) {
//                        mailCl.setVisible(true);
//                    }
//                }
//            }
//
//        } // 連絡先区分ビルの場合メール送信はありません。
        // メール送信画面へのパラメータを設定します。
      
      // IV-V1-2-1 削除開始
//      MailContactCP mailCp = null;
//
//        // 直接入力の場合
//        if (checkCount < 1) {
//            // 入力された文字列がメールアドレスかチェックします。
//            if (!isMailAddress(mailTextField.getText())) {
//                // エラーメッセージを表示します。
//                mailTextField.requestFocus();
//                mailTextField.select(0, mailTextField.getText().length());
//                textErrorMsgDlg(MAIL_ERR, mailTextField.getText());
//                return;
//            }
//
//            // 正しい形式のメールアドレスの場合、パラメータ(共通)を設定します。
//            mailCp = callMAIL();
//
//            int wkRenrakuKbn = renrakuKbnSophiaToNewOps(Integer.parseInt(renrakuKbnComboBox.getSelectedCode()));
//
//            // 連絡先区分
//            if (RenrakuKbnCdConstants.NTTFFE_ORGANIZATION == wkRenrakuKbn) {
//                mailCp.setRenrakuKbn(RenrakuKbnCdConstants.NTTFFE_INDIVIDUAL);
//            } else {
//                mailCp.setRenrakuKbn(wkRenrakuKbn);
//            }
//
//            // 東西OPC識別CD
//            if (paramCp.getOpcSbtCd() != NullValueConstants.INT_NULL) {
//                mailCp.setOpcSbtCd(paramCp.getOpcSbtCd());
//            } else {
//                ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//                mailCp.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));
//            }
//
//            // メールアドレスを設定します。
//            mailCp.setMailAddress(0, mailTextField.getText());
//
//            // メール送信画面を起動します。
//            MailContactCL mailCl = new MailContactCL();
//            try {
//                mailCl.receiveParameter(mailCp);
//                if (!mailCl.isVisible()) {
//                    mailCl.setVisible(true);
//                }
//            } catch (Exception e) {
//                // エラーログを出します。
//            }
//
//        // コンボ検索および名称検索の場合(スプレッドシート選択)
//        } else {
//
//            // チェックされている件数分画面を起動します。
//            for (int i = 0; i < rsvRenrakuInfo.length; i++) {
//                if (rsvRenrakuInfo[i] != null) {
//                    ContactListResDataBO mailData = rsvRenrakuInfo[i];
//
//                    // パラメータ(共通)を設定します。
//                    mailCp = callMAIL();
//
//                    // スプレッドシートで選択されている連絡先を取得します。
//                    int wkRenrakuKbn = renrakuKbnSophiaToNewOps(mailData.getRenrakuKbn());
//
//                    // 連絡先区分(現在選択されている連絡先区分を設定します)
//                    mailCp.setRenrakuKbn(wkRenrakuKbn);
//
//                    // 東西OPC識別CD
//                    if (paramCp.getOpcSbtCd() != NullValueConstants.INT_NULL) {
//                        mailCp.setOpcSbtCd(paramCp.getOpcSbtCd());
//                    } else {
//                        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//                        mailCp.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));
//                    }
//
//                    // メールアドレスを設定します。
//                    // 連絡先区分『メーカ』の場合
//                    if (RenrakuKbnCdConstants.MAKER == wkRenrakuKbn) {
//                        // メールアドレス１をセットします。
//                        mailCp.setMailAddress(0, mailData.getMail1());
//                    // 連絡先区分『メーカ』『ビル』以外の場合
//                    } else if (RenrakuKbnCdConstants.BILL != wkRenrakuKbn) {
//                        // メールアドレス１をセットします。
//                        mailCp.setMailAddress(0, mailData.getMail1());
//                        // メールアドレス２をセットします。
//                        mailCp.setMailAddress(1, mailData.getMail2());
//                        // メールアドレス３をセットします。
//                        mailCp.setMailAddress(2, mailData.getMail3());
//                    }
//
//                    // 連絡先を設定します。
//                    // 連絡先区分が『メーカ』の場合
//                    if (RenrakuKbnCdConstants.MAKER == wkRenrakuKbn) {
//                        // CWK2-0066 MA 修正開始
//                        // 連絡先部署名称をセットします。
////                        mailCp.setRenrakuBumnNm(mailData.getBusyoNm());
//                        mailCp.setRenrakuBumnNm(mailData.getRenrakuNm());
//                        // 連絡先会社名称をセットします。
////                        mailCp.setRenrakuCompNm(mailData.getCompanyNm());
//                        mailCp.setRenrakuCompNm(mailData.getKaisyaNm());
//                        // CWK2-0066 MA 修正終了
//                        // 連絡先IDをセットします。
//                        mailCp.setMakerrenCd(Integer.parseInt(mailData.getRenrakuKey()));
//                        // 連絡先会社CDをセットします。
//                        mailCp.setMakerCd(mailData.getKaisyaCd());
//                    // 連絡先区分が『お客様』『NTT-F/FE』『電力会社』『調達先』『その他』の場合
//                    } else {
//                        mailCp.setRenrakuId(mailData.getRenrakuKey());
//                        // CWK2-0066 MA 修正開始
//                        // 連絡先部署名称を設定します。
////                      mailCp.setRenrakuBumnNm(mailData.getBusyoNm());
//                        mailCp.setRenrakuBumnNm(mailData.getRenrakuNm());
//                        // 連絡先会社名称をセットします。
////                        mailCp.setRenrakuCompNm(mailData.getCompanyNm());
//                        mailCp.setRenrakuCompNm(mailData.getKaisyaNm());
//                        // CWK2-0066 MA 修正終了
//                        // 連絡先相手名称を設定します。
//                        mailCp.setRenrakuAiteNm(mailData.getTantoNm());
//                    }
//                    // メール送信画面を起動します。
//                    MailContactCL mailCl = new MailContactCL();
//                    try {
//                        mailCl.receiveParameter(mailCp);
//                        if (!mailCl.isVisible()) {
//                            mailCl.setVisible(true);
//                        }
//                    } catch (Exception e) {
//                        // エラーログを出します。
//                    }
//                }
//            }
//        }
//    // CWK2-0134 SI4 修正終了
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ＦＡＸボタンです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＦＡＸボタン
     */
    private BaseButton getFaxButton() {
      // IV-V1-2-1 削除開始
//        if (faxButton == null) {
//            faxButton = new BaseButton();
//            faxButton.setText("FAX");
//            faxButton.setLocation(244, 12);
//            faxButton.setEnabled(false);
//            faxButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 激甚フラグチェックを行います。
//                    if (isGekijin(Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn()))) {
//                        return;
//                    }
//                    faxBtnActnPerformed();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return faxButton;
      return null;
    }

    /**
     * <p>[概 要] FAXボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void faxBtnActnPerformed() {
        // CWK2-0134 SI4 修正開始
//        int workRenrakuKbn = NullValueConstants.INT_NULL;
//        // CWK2-0318PT 修正開始
////        workRenrakuKbn = keepRenrakuKbn;
//        // 直接入力或いはスプレットシート選択の判断
//        if (isDirectInput()) {
//          workRenrakuKbn = Integer.parseInt(renrakuKbnComboBox.getSelectedCode());
//        } else {
//            workRenrakuKbn = keepRenrakuKbn;
//        }
//        // CWK2-0318PT 修正終了
//        // NTT、お客様、電力会社、調達先、その他の場合です。
//        // CWK2-0318PT 修正開始
////        if (keepRenrakuKbn == SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION
////                || keepRenrakuKbn == SophiaRenrakuKbnCdConstants.CUSTOMER
////                || keepRenrakuKbn == SophiaRenrakuKbnCdConstants.EPC
////                || keepRenrakuKbn == SophiaRenrakuKbnCdConstants.SUPPLIER
////                || keepRenrakuKbn == SophiaRenrakuKbnCdConstants.OTHER) {
//        if (workRenrakuKbn == SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION
//                || workRenrakuKbn == SophiaRenrakuKbnCdConstants.CUSTOMER
//                || workRenrakuKbn == SophiaRenrakuKbnCdConstants.EPC
//                || workRenrakuKbn == SophiaRenrakuKbnCdConstants.SUPPLIER
//                || workRenrakuKbn == SophiaRenrakuKbnCdConstants.OTHER) {
//        // CWK2-0318PT 修正終了
//
//
//            // スプレットシートがチェックされていない場合は直接入力で画面を開きます。
//            if (checkCount < 1) {
//                // FAX画面間パラメータを作成します。
//                // 入力された文字列が番号かチェックします。
//                if (!chkTelNumberValidation(telTextField.getText())) {
//                    // エラーメッセージを表示します。
//                    telTextField.requestFocus();
//                    telTextField.select(0, telTextField.getText().length());
//                    textErrorMsgDlg(TEL_FAX_ERR, telTextField.getText());
//                    return;
//                }
//
//                // FAX画面間パラメータを作成します。
//                FaxContactCP faxParam = callFAX(telTextField.getText());
//                // 東西OPC識別CDをセットします。
//                // 端末共通情報オブジェクト
//                ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//                faxParam.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));
//                // CWK2-0318PT 修正開始
//                // 連絡先区分をセットします。
////                if (cpRenrakuKbn == NullValueConstants.INT_NULL) {
////                    keepRenrakuKbn = SophiaRenrakuKbnCdConstants.OTHER;
////                keepRenrakuKbn = Integer.parseInt(renrakuKbnComboBox.getSelectedCode());
//                // CWK2-0030SI4 修正開始
//                // faxParam.setRenrakuKbn(renrakuKbnSophiaToNewOps(workRenrakuKbn));
//                // 直接入力の場合、NTT-F/FE連絡先一覧に関しては必ず「個人」として画面遷移します。
//                if (SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION != workRenrakuKbn) {
//                    faxParam.setRenrakuKbn(renrakuKbnSophiaToNewOps(workRenrakuKbn));
//                } else {
//                    faxParam.setRenrakuKbn(renrakuKbnSophiaToNewOps(SophiaRenrakuKbnCdConstants.NTTFFE_INDIVIDUAL));
//                }
//                // CWK2-0030SI4 修正終了
//
////                } else {
////                    faxParam.setRenrakuKbn(renrakuKbnSophiaToNewOps(cpRenrakuKbn));
////                }
//                // CWK2-0318PT 修正終了
//
//                // 対応画面フラグを設定します。
//                faxParam.setTaiouGamenFlg(taiouGamenFlag);
//                // エリア
//                if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//                    faxParam.setSitenCd(paramCp.getSitenCd());
//                }
//                // 県域
//                if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//                    faxParam.setEigyoCd(paramCp.getEigyoCd());
//                }
//                // サービスセンタ
//                if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//                    faxParam.setScCd(paramCp.getScCd());
//                }
//                // ビルID
//                if (paramCp.getBillId() != null) {
//                    faxParam.setBillId(paramCp.getBillId());
//                }
//                // 監視装置ID
//                if (paramCp.getSotiId() != null) {
//                    faxParam.setSotiId(paramCp.getSotiId());
//                }
//                // ビル名称
//                if (paramCp.getBillTaNm() != null) {
//                    faxParam.setBillTaNm(SComFomatter.convertToNull(paramCp.getBillTaNm()));
//                }
//                // 設置フロアＣＤ
//                if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
//                    faxParam.setFloorCd(paramCp.getFloorCd());
//                }
//                // 設置フロア名称
//                if (paramCp.getFloorTaNm() != null) {
//                    faxParam.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
//                }
//                // 警報内容
//                if (paramCp.getKeihouTaNm() != null) {
//                    faxParam.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
//                }
//                // 警報種別
//                if (paramCp.getKeihousbtNm() != null) {
//                    faxParam.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
//                }
//                // 資産管理事業所ＣＤ
//                if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//                    faxParam.setSisnjgshCd(paramCp.getSisnjgshCd());
//                }
//                // 資産管理会社ＣＤ（ビル）
//                if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//                    faxParam.setSisnkaiCd(paramCp.getSisnkaiCd());
//                }
//                // 資産管理会社ＣＤ（混在）
//                if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
//                    faxParam.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
//                }
//                // 資産管理会社名称（混在）
//                if (paramCp.getSisnkaiTaNm() != null) {
//                    faxParam.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
//                }
//                // 対応分類名称
//                if (paramCp.getTaioubunruiNm() != null) {
//                    faxParam.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
//                }
//                // 対応装置名称
//                if (paramCp.getTaiouSotNm() != null) {
//                    faxParam.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
//                }
//
//                // FAX画面を起動します。
//                FaxContactCL faxCL = new FaxContactCL();
//                faxCL.receiveParameter(faxParam);
//                if (!faxCL.isVisible()) {
//                    faxCL.setVisible(true);
//                }
//
//                // CWK2-0318PT バグ修正による削除開始
////                keepRenrakuKbn = workRenrakuKbn;
//                // CWK2-0318PT バグ修正による削除終了
//
//                return;
//            }
//
//            // 選択された連絡先上を表示します。
//            for (int i = 0; contactBo.getCustomerResultCount() * ROW_GROUP_SIZE - 1 > i; i++) {
//                // FAX画面間パラメータを作成します。
//                if (nttFax[i] != null) {
//                    // FAX画面間パラメータを作ります。
//                    FaxContactCP faxParam = callFAX(nttFax[i]);
//                    // 東西OPC識別CDをセットします。
//                    if (searchType == COMBO_SEARCH) {
//                        faxParam.setOpcSbtCd(opsSbtCd);
//                    } else {
//                        // 端末共通情報オブジェクト
//                        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//                        faxParam.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));
//                    }
//                    // 連絡先部署をセットします。
//                    faxParam.setRenrakuBumnNm(SComFomatter.convertToNull(nttFaxMailRenBusyo[i]));
//                    // 連絡先会社をセットします。
//                    faxParam.setRenrakuCompNm(SComFomatter.convertToNull(nttFaxMailRenKaisya[i]));
//                    // 連絡先相手名称をセットします。
//                    faxParam.setRenrakuAiteNm(SComFomatter.convertToNull(nttFaxMailRenTantousya[i]));
//                    // 連絡先IDをセットします。
//                    faxParam.setRenrakuId(nttFaxMailRenId[i]);
//                    // 連絡先区分をセットします。
//                    // CWK2-0006SI4 削除開始
////                    if (cpRenrakuKbn == NullValueConstants.INT_NULL) {
//                    // CWK2-0006SI4 削除終了
//                    // CWK2-0318PT 修正開始
////                        if (keepRenrakuKbn == SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION) {
////                            if (nttRenrakuKbn[i] != null) {
////                                faxParam.setRenrakuKbn(renrakuKbnSophiaToNewOps(Integer.parseInt(nttRenrakuKbn[i])));
////                            }
////                        } else {
////                            faxParam.setRenrakuKbn(renrakuKbnSophiaToNewOps(keepRenrakuKbn));
////                        }
//                    if (workRenrakuKbn == SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION) {
//                        if (nttRenrakuKbn[i] != null) {
//                            faxParam.setRenrakuKbn(renrakuKbnSophiaToNewOps(Integer.parseInt(nttRenrakuKbn[i])));
//                        }
//                    } else {
//                        faxParam.setRenrakuKbn(renrakuKbnSophiaToNewOps(workRenrakuKbn));
//                    }
//                    // CWK2-0318PT 修正終了
//                    // CWK2-0006SI4 削除開始
////                    } else {
////                        faxParam.setRenrakuKbn(renrakuKbnSophiaToNewOps(cpRenrakuKbn));
////                    }
//                    // CWK2-0006SI4 削除終了
//                    // 対応画面フラグを設定します。
//                    faxParam.setTaiouGamenFlg(taiouGamenFlag);
//                    // エリア
//                    if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//                        faxParam.setSitenCd(paramCp.getSitenCd());
//                    }
//                    // 県域
//                    if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//                        faxParam.setEigyoCd(paramCp.getEigyoCd());
//                    }
//                    // サービスセンタ
//                    if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//                        faxParam.setScCd(paramCp.getScCd());
//                    }
//                    // ビルID
//                    if (paramCp.getBillId() != null) {
//                        faxParam.setBillId(paramCp.getBillId());
//                    }
//                    // 監視装置ID
//                    if (paramCp.getSotiId() != null) {
//                        faxParam.setSotiId(paramCp.getSotiId());
//                    }
//                    // ビル名称
//                    if (paramCp.getBillTaNm() != null) {
//                        faxParam.setBillTaNm(SComFomatter.convertToNull(paramCp.getBillTaNm()));
//                    }
//                    // 設置フロアＣＤ
//                    if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
//                        faxParam.setFloorCd(paramCp.getFloorCd());
//                    }
//                    // 設置フロア名称
//                    if (paramCp.getFloorTaNm() != null) {
//                        faxParam.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
//                    }
//                    // 警報内容
//                    if (paramCp.getKeihouTaNm() != null) {
//                        faxParam.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
//                    }
//                    // 警報種別
//                    if (paramCp.getKeihousbtNm() != null) {
//                        faxParam.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
//                    }
//                    // 資産管理事業所ＣＤ
//                    if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//                        faxParam.setSisnjgshCd(paramCp.getSisnjgshCd());
//                    }
//                    // 資産管理会社ＣＤ（ビル）
//                    if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//                        faxParam.setSisnkaiCd(paramCp.getSisnkaiCd());
//                    }
//                    // 資産管理会社ＣＤ（混在）
//                    if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
//                        faxParam.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
//                    }
//                    // 資産管理会社名称（混在）
//                    if (paramCp.getSisnkaiTaNm() != null) {
//                        faxParam.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
//                    }
//                    // 対応分類名称
//                    if (paramCp.getTaioubunruiNm() != null) {
//                        faxParam.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
//                    }
//                    // 対応装置名称
//                    if (paramCp.getTaiouSotNm() != null) {
//                        faxParam.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
//                    }
//
//                    // FAX画面を起動します。
//                    FaxContactCL faxCL = new FaxContactCL();
//                    faxCL.receiveParameter(faxParam);
//                    if (!faxCL.isVisible()) {
//                        faxCL.setVisible(true);
//                    }
//
//                }
//            }
//
//        // メーカの場合です。
//        // CWK2-0318PT 修正開始
////        } else if (keepRenrakuKbn == SophiaRenrakuKbnCdConstants.MAKER) {
//        } else if (workRenrakuKbn == SophiaRenrakuKbnCdConstants.MAKER) {
//        // CWK2-0318PT 修正終了
//
//            // スプレットシートがチェックされていない場合は直接入力で画面を開きます。
//            if (checkCount < 1) {
//                // FAX画面間パラメータを作成します。
//                // 直接入力テキストフィールドが番号かチェックです。
//                if (!chkTelNumberValidation(telTextField.getText())) {
//                    // エラーメッセージを表示します。
//                    telTextField.requestFocus();
//                    telTextField.select(0, telTextField.getText().length());
//                    textErrorMsgDlg(TEL_FAX_ERR, telTextField.getText());
//                    return;
//                }
//
//                FaxContactCP faxParam = callFAX(telTextField.getText());
//                // 東西OPC識別CDをセットします。
//                // 端末共通情報オブジェクト
//                ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//                faxParam.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));
//                // 連絡先区分をセットします。
//                // CWK2-0318PT 修正開始
////                if (cpRenrakuKbn == NullValueConstants.INT_NULL) {
////                    keepRenrakuKbn = SophiaRenrakuKbnCdConstants.OTHER;
////                    faxParam.setRenrakuKbn(renrakuKbnSophiaToNewOps(keepRenrakuKbn));
////                } else {
////                    faxParam.setRenrakuKbn(renrakuKbnSophiaToNewOps(cpRenrakuKbn));
////                }
//                faxParam.setRenrakuKbn(renrakuKbnSophiaToNewOps(workRenrakuKbn));
//                // CWK2-0318PT 修正終了
//
//                // 対応画面フラグを設定します。
//                faxParam.setTaiouGamenFlg(taiouGamenFlag);
//
//                // エリア
//                if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//                    faxParam.setSitenCd(paramCp.getSitenCd());
//                }
//                // 県域
//                if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//                    faxParam.setEigyoCd(paramCp.getEigyoCd());
//                }
//                // サービスセンタ
//                if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//                    faxParam.setScCd(paramCp.getScCd());
//                }
//                // ビルID
//                if (paramCp.getBillId() != null) {
//                    faxParam.setBillId(paramCp.getBillId());
//                }
//                // 監視装置ID
//                if (paramCp.getSotiId() != null) {
//                    faxParam.setSotiId(paramCp.getSotiId());
//                }
//                // ビル名称
//                if (paramCp.getBillTaNm() != null) {
//                    faxParam.setBillTaNm(SComFomatter.convertToNull(paramCp.getBillTaNm()));
//                }
//                // 設置フロアＣＤ
//                if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
//                    faxParam.setFloorCd(paramCp.getFloorCd());
//                }
//                // 設置フロア名称
//                if (paramCp.getFloorTaNm() != null) {
//                    faxParam.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
//                }
//                // 警報内容
//                if (paramCp.getKeihouTaNm() != null) {
//                    faxParam.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
//                }
//                // 警報種別
//                if (paramCp.getKeihousbtNm() != null) {
//                    faxParam.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
//                }
//                // 資産管理事業所ＣＤ
//                if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//                    faxParam.setSisnjgshCd(paramCp.getSisnjgshCd());
//                }
//                // 資産管理会社ＣＤ（ビル）
//                if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//                    faxParam.setSisnkaiCd(paramCp.getSisnkaiCd());
//                }
//                // 資産管理会社ＣＤ（混在）
//                if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
//                    faxParam.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
//                }
//                // 資産管理会社名称（混在）
//                if (paramCp.getSisnkaiTaNm() != null) {
//                    faxParam.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
//                }
//                // 対応分類名称
//                if (paramCp.getTaioubunruiNm() != null) {
//                    faxParam.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
//                }
//                // 対応装置名称
//                if (paramCp.getTaiouSotNm() != null) {
//                    faxParam.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
//                }
//                // FAX画面を起動します。
//                FaxContactCL faxCL = new FaxContactCL();
//                faxCL.receiveParameter(faxParam);
//                if (!faxCL.isVisible()) {
//                    faxCL.setVisible(true);
//                }
//
//                // CWK2-0318PT バグ修正による削除開始
////                keepRenrakuKbn = workRenrakuKbn;
//                // CWK2-0318PT バグ修正による削除終了
//
//                return;
//            }
//
//            for (int i = 0; contactBo.getMakerResultCount() * ROW_GROUP_SIZE - 1 > i; i++) {
//                // FAX画面間パラメータを作成します。
//                if (makerFax[i] != null) {
//
//                    // FAX画面間パラメータを作ります。
//                    FaxContactCP faxParam = callFAX(makerFax[i]);
//                    // 東西OPC識別CDをセットします。
//                    if (searchType == COMBO_SEARCH) {
//                        faxParam.setOpcSbtCd(opsSbtCd);
//                    } else {
//                        // 端末共通情報オブジェクト
//                        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//                        faxParam.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));
//                    }
//                    // 連絡先部署をセットします。
//                    faxParam.setRenrakuBumnNm(SComFomatter.convertToNull(makerFaxRenBusyo[i]));
//                    // 連絡先会社をセットします。
//                    faxParam.setRenrakuCompNm(SComFomatter.convertToNull(makerFaxRenKaisya[i]));
//                    // 連絡先区分をセットします。
//                    //  CWK2-0006SI4 削除開始
////                    if (cpRenrakuKbn == NullValueConstants.INT_NULL) {
//                    //  CWK2-0006SI4 削除終了
//                        // CWK2-0318PT 修正開始
////                        faxParam.setRenrakuKbn(renrakuKbnSophiaToNewOps(keepRenrakuKbn));
//                    faxParam.setRenrakuKbn(renrakuKbnSophiaToNewOps(workRenrakuKbn));
//                        // CWK2-0318PT 修正終了
//                    //  CWK2-0006SI4 削除開始
////                    } else {
////                        faxParam.setRenrakuKbn(renrakuKbnSophiaToNewOps(cpRenrakuKbn));
////                    }
//                    //  CWK2-0006SI4 削除終了
//                    // 対応画面フラグを設定します。
//                    faxParam.setTaiouGamenFlg(taiouGamenFlag);
//
//                    // 連絡先IDをセットします。
//                    if (makerFaxRenId[i] != null) {
//                        faxParam.setMakerrenCd(Integer.parseInt(makerFaxRenId[i]));
//                    }
//                    // 連絡先会社CDをセットします。
//                    if (makerFaxRenKaisyaCd[i] != null) {
//                        faxParam.setMakerCd(Integer.parseInt(makerFaxRenKaisyaCd[i]));
//                    }
//
//                    // エリア
//                    if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//                        faxParam.setSitenCd(paramCp.getSitenCd());
//                    }
//                    // 県域
//                    if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//                         faxParam.setEigyoCd(paramCp.getEigyoCd());
//                    }
//                    // サービスセンタ
//                    if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//                        faxParam.setScCd(paramCp.getScCd());
//                    }
//                    // ビルID
//                    if (paramCp.getBillId() != null) {
//                        faxParam.setBillId(paramCp.getBillId());
//                    }
//                    // 監視装置ID
//                    if (paramCp.getSotiId() != null) {
//                        faxParam.setSotiId(paramCp.getSotiId());
//                    }
//                    // ビル名称
//                    if (paramCp.getBillTaNm() != null) {
//                        faxParam.setBillTaNm(SComFomatter.convertToNull(paramCp.getBillTaNm()));
//                    }
//                    // 設置フロアＣＤ
//                    if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
//                        faxParam.setFloorCd(paramCp.getFloorCd());
//                    }
//                    // 設置フロア名称
//                    if (paramCp.getFloorTaNm() != null) {
//                        faxParam.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
//                    }
//                    // 警報内容
//                    if (paramCp.getKeihouTaNm() != null) {
//                        faxParam.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
//                    }
//                    // 警報種別
//                    if (paramCp.getKeihousbtNm() != null) {
//                        faxParam.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
//                    }
//                    // 資産管理事業所ＣＤ
//                    if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//                        faxParam.setSisnjgshCd(paramCp.getSisnjgshCd());
//                    }
//                    // 資産管理会社ＣＤ（ビル）
//                    if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//                        faxParam.setSisnkaiCd(paramCp.getSisnkaiCd());
//                    }
//                    // 資産管理会社ＣＤ（混在）
//                    if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
//                        faxParam.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
//                    }
//                    // 資産管理会社名称（混在）
//                    if (paramCp.getSisnkaiTaNm() != null) {
//                        faxParam.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
//                    }
//                    // 対応分類名称
//                    if (paramCp.getTaioubunruiNm() != null) {
//                        faxParam.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
//                    }
//                    // 対応装置名称
//                    if (paramCp.getTaiouSotNm() != null) {
//                        faxParam.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
//                    }
//                    if (MHH.isDebug()) {
//                        MHH.debug("連絡先一覧画面 => FAX送信画面" + faxParam.toString());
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
//        // ビルの場合FAX送信はありません。
//        }
      
      // IV-V1-2-1 削除開始
//        // メール送信画面へのパラメータを設定します。
//        FaxContactCP faxCp = null;
//
//        // 直接入力の場合
//        if (checkCount < 1) {
//            // 入力された文字列が番号かチェックします。
//            if (!chkTelNumberValidation(telTextField.getText())) {
//                // エラーメッセージを表示します。
//                telTextField.requestFocus();
//                telTextField.select(0, telTextField.getText().length());
//                textErrorMsgDlg(TEL_FAX_ERR, telTextField.getText());
//                return;
//            }
//
//            // 正しい形式のFAX番号の場合、パラメータ(共通)を設定します。
//            faxCp = callFAX();
//
//            int wkRenrakuKbn = renrakuKbnSophiaToNewOps(Integer.parseInt(renrakuKbnComboBox.getSelectedCode()));
//
//            // 連絡先区分
//            if (RenrakuKbnCdConstants.NTTFFE_ORGANIZATION == wkRenrakuKbn) {
//                faxCp.setRenrakuKbn(RenrakuKbnCdConstants.NTTFFE_INDIVIDUAL);
//            } else {
//                faxCp.setRenrakuKbn(wkRenrakuKbn);
//            }
//
//            // 東西OPC識別CD
//            if (paramCp.getOpcSbtCd() != NullValueConstants.INT_NULL) {
//                faxCp.setOpcSbtCd(paramCp.getOpcSbtCd());
//            } else {
//                ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//                faxCp.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));
//            }
//
//            // FAX番号を設定します。
//            faxCp.setFaxNum(telTextField.getText());
//
//            // FAX画面を起動します。
//            FaxContactCL faxCL = new FaxContactCL();
//            try {
//                faxCL.receiveParameter(faxCp);
//                if (!faxCL.isVisible()) {
//                    faxCL.setVisible(true);
//                }
//            } catch (Exception e) {
//                // エラーログを出します。
//            }
//        // コンボ検索および名称検索の場合(スプレッドシート選択)
//        } else {
//
//            // チェックされている件数分画面を起動します。
//            for (int i = 0; i < rsvRenrakuInfo.length; i++) {
//                if (rsvRenrakuInfo[i] != null) {
//                    ContactListResDataBO faxData = rsvRenrakuInfo[i];
//
//                    // パラメータ(共通)を設定します。
//                    faxCp = callFAX();
//
//                    // スプレッドシートで選択されている連絡先を取得します。
//                    int wkRenrakuKbn = renrakuKbnSophiaToNewOps(faxData.getRenrakuKbn());
//
//                    // 連絡先区分(現在選択されている連絡先区分を設定します)
//                    faxCp.setRenrakuKbn(wkRenrakuKbn);
//
//                    // 東西OPC識別CD
//                    if (paramCp.getOpcSbtCd() != NullValueConstants.INT_NULL) {
//                        faxCp.setOpcSbtCd(paramCp.getOpcSbtCd());
//                    } else {
//                        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//                        faxCp.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));
//                    }
//
//                    // メールアドレスを設定します。
//                    faxCp.setFaxNum(faxData.getFax());
//
//                    // 連絡先を設定します。
//                    // 連絡先区分が『メーカ』の場合
//                    if (RenrakuKbnCdConstants.MAKER == wkRenrakuKbn) {
//                        // CWK2-0066 MA 修正開始
//                        // 連絡先部署名称をセットします。
////                        faxCp.setRenrakuBumnNm(faxData.getBusyoNm());
//                        faxCp.setRenrakuBumnNm(faxData.getRenrakuNm());
//                        // 連絡先会社名称をセットします。
////                        faxCp.setRenrakuCompNm(faxData.getCompanyNm());
//                        faxCp.setRenrakuCompNm(faxData.getKaisyaNm());
//                        // CWK2-0066 MA 修正終了
//                        // 連絡先IDをセットします。
//                        faxCp.setMakerrenCd(Integer.parseInt(faxData.getRenrakuKey()));
//                        // 連絡先会社CDをセットします。
//                        faxCp.setMakerCd(faxData.getKaisyaCd());
//                    // 連絡先区分が『お客様』『NTT-F/FE』『電力会社』『調達先』『その他』の場合
//                    } else {
//                        faxCp.setRenrakuId(faxData.getRenrakuKey());
//                        // CWK2-0066 MA 修正開始
//                        // 連絡先部署名称を設定します。
////                      faxCp.setRenrakuBumnNm(faxData.getBusyoNm());
//                        faxCp.setRenrakuBumnNm(faxData.getRenrakuNm());
//                        // 連絡先会社名称をセットします。
////                        faxCp.setRenrakuCompNm(faxData.getCompanyNm());
//                        faxCp.setRenrakuCompNm(faxData.getKaisyaNm());
//                        // CWK2-0066 MA 修正終了
//                        // 連絡先相手名称を設定します。
//                        faxCp.setRenrakuAiteNm(faxData.getTantoNm());
//                    }
//                    // FAX画面を起動します。
//                    FaxContactCL faxCL = new FaxContactCL();
//                    try {
//                        faxCL.receiveParameter(faxCp);
//                        if (!faxCL.isVisible()) {
//                            faxCL.setVisible(true);
//                        }
//                    } catch (Exception e) {
//                        // エラーログを出します。
//                    }
//                }
//            }
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ファイル出力ボタンです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイル出力ボタン
     */
    private BaseButton getFileOutButton() {
      // IV-V1-2-1 削除開始
//        if (fileOutButton == null) {
//            fileOutButton = new BaseButton();
//            fileOutButton.setText("ファイル出力");
//            fileOutButton.setLocation(863, 12);
//            fileOutButton.setEnabled(false);
//            fileOutButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    fileBtnActnPerformed();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return fileOutButton;
      return null;
    }

    /**
     * <p>[概 要] ファイル出力ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void fileBtnActnPerformed() {
      // IV-V1-2-1 削除開始
//        try {
//            // CSVファイル出力します。
//            CsvHelper.saveFile(csvInfo, this, FileNameMaker.makeCsvFileName("連絡先一覧 " + csvTitle));
//        } catch (CsvHelperException err) {
//            setErrorMsgDlg(err);
//        } catch (Exception err) {
//            setErrorMsgDlg(err);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 入力域パネルです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 入力域パネル
     */
    private BasePanel getJPanel() {
      // IV-V1-2-1 削除開始
//        if (comboJPanel == null) {
//            comboJPanel = new BasePanel();
//            comboJPanel.setLayout(null);
//            comboJPanel.setBorder(new BaseTitledBorder(""));
//            comboJPanel.setBounds(12, 42, 987, 248);
//            renrasakikuKbnLabel = new BaseLabel();
//            taiouBngouLabel = new BaseLabel();
//            renrasakikuKbnLabel.setText("連絡先区分：");
//            renrasakikuKbnLabel.setBounds(12, 12, 84, 25);
//            // CWK2-0056 PT2 削除行
////            renrasakikuKbnLabel.setFont(FontFactory.getDefaultBoldFont());
//            taiouBngouLabel.setText("対応番号：");
//            taiouBngouLabel.setBounds(232, 12, 72, 25);
//            comboJPanel.add(getJyouRadioButton(), null);
//            comboJPanel.add(getGeRadioButton(), null);
//            comboJPanel.add(getSearchButton(), null);
//            comboJPanel.add(getSearchBillPanel(), null);
//            comboJPanel.add(getJPanel2(), null);
//            comboJPanel.add(getJPanel3(), null);
//            comboJPanel.add(getRenrakuKbnComboBox(), null);
//            comboJPanel.add(taiouBngouLabel, null);
//            comboJPanel.add(getBaseTextField(), null);
//            comboJPanel.add(renrasakikuKbnLabel, null);
//
//            // ラジオボタンをボタングループに設定します。
//            ButtonGroup group = new ButtonGroup();
//            group.add(jyouRadioButton);
//            group.add(geRadioButton);
//            jyouRadioButton.setSelected(true);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return comboJPanel;
      return null;
    }

    /**
     * <p>[概 要] 設備号器ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備号器ラベル
     */
    private BaseLabel getSetubiGoukiLabel() {
      // IV-V1-2-1 削除開始
//        if (setubiGoukiLabel == null) {
//            setubiGoukiLabel = new BaseLabel();
//            setubiGoukiLabel.setText("設備・号器：");
//            // CWII-1533 SI 修正行
//            //setubiGoukiLabel.setBounds(172, 43, 74, 25);
//            setubiGoukiLabel.setBounds(192, 43, 74, 25);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return setubiGoukiLabel;
      return null;
    }

    /**
     * <p>[概 要] フロアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアラベル
     */
    private BaseLabel getFloorLabel() {
      // IV-V1-2-1 削除開始
//        if (floorLabel == null) {
//            floorLabel = new BaseLabel();
//            floorLabel.setText("フロア：");
//            floorLabel.setBounds(12, 43, 60, 25);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return floorLabel;
      return null;
    }

    /**
     * <p>[概 要] ビルラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルラベル
     */
    private BaseLabel getBillLabel() {
      // IV-V1-2-1 削除開始
//        if (billLabel == null) {
//            billLabel = new BaseLabel();
//            billLabel.setText("ビル：");
//            // CWII-1533 SI 修正行
//            //billLabel.setBounds(588, 12, 48, 25);
//            billLabel.setBounds(648, 12, 48, 25);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return billLabel;
      return null;
    }

    /**
     * <p>[概 要] サービスセンタラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタラベル
     */
    private BaseLabel getScLabel() {
      // IV-V1-2-1 削除開始
//        if (scLabel == null) {
//            scLabel = new BaseLabel();
//            scLabel.setText("サービスセンタ：");
//            // CWII-1533 SI 修正行
//            //scLabel.setBounds(320, 12, 108, 25);
//            scLabel.setBounds(360, 12, 108, 25);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return scLabel;
      return null;
    }

    /**
     * <p>[概 要] 県域ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域ラベル
     */
    private BaseLabel getKenikiLabel() {
      // IV-V1-2-1 削除開始
//        if (kenikiLabel == null) {
//            kenikiLabel = new BaseLabel();
//            kenikiLabel.setText("県域：");
//            // CWII-1533 SI 修正行
//            //kenikiLabel.setBounds(172, 12, 48, 25);
//            kenikiLabel.setBounds(192, 12, 48, 25);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return kenikiLabel;
      return null;
    }

    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアラベル
     */
    private BaseLabel getAreaLabel() {
      // IV-V1-2-1 削除開始
//        if (areaLabel == null) {
//            areaLabel = new BaseLabel();
//            areaLabel.setText("エリア：");
//            areaLabel.setBounds(12, 12, 60, 25);
//            // CWK2-0056 PT2 削除行
////            areaLabel.setFont(FontFactory.getDefaultBoldFont());
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return areaLabel;
      return null;
    }

    /**
     * <p>[概 要] ビル検索パネルです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル検索パネル
     */
    private BasePanel getSearchBillPanel() {
      // IV-V1-2-1 削除開始
//        if (searchBillPanel == null) {
//            searchBillPanel = new BasePanel();
//            searchBillPanel.setLayout(null);
//            searchBillPanel.setBounds(34, 44, 949, 80);
//            searchBillPanel.setBorder(new BaseTitledBorder(""));
//
//            searchBillPanel.add(getSetubiGoukiLabel(), null);
//            searchBillPanel.add(getFloorLabel(), null);
//            searchBillPanel.add(getBillLabel(), null);
//            searchBillPanel.add(getScLabel(), null);
//            searchBillPanel.add(getKenikiLabel(), null);
//            searchBillPanel.add(getAreaLabel(), null);
//
//            searchBillPanel.add(getAreaComboBox(), null);
//            searchBillPanel.add(getKenikiComboBox(), null);
//            searchBillPanel.add(getScComboBox(), null);
//            searchBillPanel.add(getBillComboBox(), null);
//            searchBillPanel.add(getFloorComboBox(), null);
//            searchBillPanel.add(getSetubiGoukiComboBox(), null);
//            searchBillPanel.add(getClearButton(), null);
//            searchBillPanel.add(getSearchBillButton(), null);
//
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return searchBillPanel;
      return null;
    }

    /**
     * <p>[概 要] 連絡先名称入力パネルです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先名称入力パネル
     */
    private BasePanel getJPanel2() {
      // IV-V1-2-1 削除開始
//        if (renNmJPanel == null) {
//
//            renNmJPanel = new BasePanel();
//            renrakuNmLabel = new BaseLabel();
//            renNmJPanel.setLayout(null);
//            renNmJPanel.setBounds(35, 129, 803, 49);
//            renNmJPanel.setBorder(new BaseTitledBorder(""));
//            renrakuNmLabel.setText("連絡先名称：");
//            renrakuNmLabel.setBounds(12, 12, 84, 25);
//            renNmJPanel.add(renrakuNmLabel, null);
//            renNmJPanel.add(getRenrakuNmTextField(), null);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return renNmJPanel;
      return null;
    }

    /**
     * <p>[概 要] 直接入力設定パネルです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 直接入力設定パネル
     */
    private BasePanel getJPanel3() {
      // IV-V1-2-1 削除開始
//        if (tyokuNrJPanel == null) {
//            tyokuNrJPanel = new BasePanel();
//            telLabel = new BaseLabel();
//            mailLabel = new BaseLabel();
//            tyokuNrJPanel.setLayout(null);
//            tyokuNrJPanel.setBounds(12, 181, 648, 55);
//            tyokuNrJPanel.setBorder(new BaseTitledBorder("直接入力設定"));
//            telLabel.setText("電話番号：");
//            telLabel.setBounds(12, 18, 72, 25);
//            mailLabel.setText("メールアドレス：");
//            mailLabel.setBounds(210, 18, 108, 25);
//            tyokuNrJPanel.add(telLabel, null);
//            tyokuNrJPanel.add(getTelTextField(), null);
//            tyokuNrJPanel.add(mailLabel, null);
//            tyokuNrJPanel.add(getMailTextField(), null);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return tyokuNrJPanel;
      return null;
    }

    /**
     * <p>[概 要] 対応番号テキストフィールドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号テキストフィールド
     */
    private BaseTextField getBaseTextField() {
      // IV-V1-2-1 削除開始
//        if (taiouBangouTextField == null) {
//            taiouBangouTextField = new BaseTextField();
//            taiouBangouTextField.setText("");
//            taiouBangouTextField.setLimitLen(11, false);
//            taiouBangouTextField.setBounds(310, 12, 78, 25);
//            taiouBangouTextField.setEditable(false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return taiouBangouTextField;
      return null;
    }

    /**
     * <p>[概 要] パネル選択ラジオボタン（上）です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  パネル選択ラジオボタン（上）
     */
    private BaseRadioButton getJyouRadioButton() {
      // IV-V1-2-1 削除開始
//        if (jyouRadioButton == null) {
//            jyouRadioButton = new BaseRadioButton();
//            jyouRadioButton.setBounds(6, 71, 25, 25);
//            jyouRadioButton.addItemListener(new ItemListener() {
//                public void itemStateChanged(ItemEvent e) {
//                        changeSearchMode(e);
//                    }
//                });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return jyouRadioButton;
      return null;
    }

    /**
     * <p>[概 要] パネル選択ラジオボタン（下）です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  パネル選択ラジオボタン（下）
     */
    private BaseRadioButton getGeRadioButton() {
      // IV-V1-2-1 削除開始
//        if (geRadioButton == null) {
//            geRadioButton = new BaseRadioButton();
//            geRadioButton.setBounds(6, 141, 25, 25);
//            geRadioButton.addItemListener(new ItemListener() {
//                public void itemStateChanged(ItemEvent e) {
//                    changeSearchMode(e);
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return geRadioButton;
      return null;
      
    }

    /**
     * <p>[概 要] 検索表示ボタンです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  検索表示ボタン
     */
    private BaseButton getSearchButton() {
      // IV-V1-2-1 削除開始
//        if (searchButton == null) {
//            searchButton = new BaseButton();
//            searchButton.setText("検索表示");
//            searchButton.setLocation(852, 141);
//            searchButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    searchDisplay();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return searchButton;
      return null;
    }

    /**
     * <p>[概 要] 閉じるボタンです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  閉じるボタン
     */
    private BaseButton getCloseButton() {
      // IV-V1-2-1 削除開始
//        if (closeButton == null) {
//            closeButton = new BaseButton();
//            closeButton.setText("閉じる");
//            closeButton.setLocation(889, 598);
//            closeButton.addActionListener(new CloseButtonActionAdapter(this));
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return closeButton;
      return null;
    }

    /**
     * <p>[概 要] 連絡先名称テキストフィールドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  連絡先名称テキストフィールド
     */
    private BaseTextField getRenrakuNmTextField() {
      // IV-V1-2-1 削除開始
//        if (renrakuNmTextField == null) {
//            renrakuNmTextField = new BaseTextField();
//            renrakuNmTextField.setLimitLen(60, false);
//            renrakuNmTextField.setBounds(102, 12, 372, 25);
//            renrakuNmTextField.setEnabled(true);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return renrakuNmTextField;
      return null;
    }

    /**
     * <p>[概 要] 電話番号テキストフィールドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  電話番号テキストフィールド
     */
    private BaseTextField getTelTextField() {
      // IV-V1-2-1 削除開始
//        if (telTextField == null) {
//            telTextField = new BaseTextField();
//            telTextField.setLimitLen(17, false);
//            telTextField.setBounds(90, 18, 114, 25);
//            telTextField.getDocument().addDocumentListener(new DocumentListener() {
//                public void insertUpdate(DocumentEvent e) {
//                    directEntryTel();
//                }
//                public void removeUpdate(DocumentEvent e) {
//                    directEntryTel();
//                }
//                public void changedUpdate(DocumentEvent e) { }
//            });
//            telTextField.setEnabled(true);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return telTextField;
      return null;
    }

    /**
     * <p>[概 要] メールアドレステキストフィールドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  メールアドレステキストフィールド
     */
    private BaseTextField getMailTextField() {
      // IV-V1-2-1 削除開始
//        if (mailTextField == null) {
//            mailTextField = new BaseTextField();
//            mailTextField.setMailAddressLimitLen(50);
//            mailTextField.setBounds(324, 18, 312, 25);
//            mailTextField.getDocument().addDocumentListener(new DocumentListener() {
//                public void insertUpdate(DocumentEvent e) {
//                    directEntryMail();
//                }
//                public void removeUpdate(DocumentEvent e) {
//                    directEntryMail();
//                }
//                public void changedUpdate(DocumentEvent e) { }
//            });
//
//            mailTextField.setEnabled(true);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return mailTextField;
      return null;
    }

    /**
     * <p>[概 要] テーブルを返します。</p>
     * <p>[詳 細] 連絡先区分により、作成するテーブル切り替えます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param contact 連絡先区分
     * @return テーブル
     */
    private BaseTable getTableList(int contact) {
      // IV-V1-2-1 削除開始
//        if (tableList[contact] == null) {
//
//            int tableHeight = contact == CONTACT_NTTF ? 248 : 248;
//            tableList[contact] = new BaseTable();
//
//            tableList[contact].setVertSBDisplay(JCTableEnum.SBDISPLAY_AS_NEEDED);
//            tableList[contact].setSelectionPolicy(JCTableEnum.SELECT_NONE);
//
//            tableList[contact].getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//            // カラムヘッダーを生成します。
//            IBaseTableRowGroup columnHeader = createTableHeader(contact);
//
//            // カラムの幅を作成します。
//            int[] columnWidth = COLUMN_WIDTH[contact];
//            // テーブルにヘッダを追加します。
//            tableList[contact].setColumnHeader(columnHeader, columnWidth);
//            // ヘッダのマージをします。
//            spannedRangeTableListHeader(contact);
//
//            tableList[contact].setBounds(12, 296, TABLE_WIDTH[contact], tableHeight);
//
//            // 連絡先がビルの場合
//            // CWK2-0105 FC 修正開始
////            if (CONTACT_BILL == contact) {
////                tableList[contact].setFrozenColumns(5);
////            } else if (CONTACT_NTTF == contact) {
//            if (CONTACT_NTTF == contact) {
//                tableList[contact].setFrozenColumns(2);
//            }
//            tableList[contact].setVisible(false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return tableList[contact];
      return null;
    }

    /**
     * <p>[概 要] バッファテーブルを返します。</p>
     * <p>[詳 細] 連絡先区分により、作成するテーブル切り替えます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param contact 連絡先区分
     * @return テーブル
     */
    private BaseTable getBufferTableList(int contact) {
      // IV-V1-2-1 削除開始
//        if (bufferTableList[contact] == null) {
//
//            int tableHeight = contact == CONTACT_NTTF ? 248 : 248;
//            bufferTableList[contact] = new BaseTable();
//
//            bufferTableList[contact].setVertSBDisplay(JCTableEnum.SBDISPLAY_AS_NEEDED);
//            bufferTableList[contact].setSelectionPolicy(JCTableEnum.SELECT_NONE);
//
//            bufferTableList[contact].getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//            // カラムヘッダーを生成します。
//            IBaseTableRowGroup columnHeader = createTableHeader(contact);
//
//            // カラムの幅を作成します。
//            int[] columnWidth = COLUMN_WIDTH[contact];
//            // テーブルにヘッダを追加します。
//            bufferTableList[contact].setColumnHeader(columnHeader, columnWidth);
//            // ヘッダのマージをします。
//            spannedRangeBufferTableListHeader(contact);
//
//            bufferTableList[contact].setBounds(12, 296, TABLE_WIDTH[contact], tableHeight);
//            // 連絡先がビルの場合
//            if (CONTACT_BILL == contact) {
//                bufferTableList[contact].setFrozenColumns(5);
//            } else {
//                bufferTableList[contact].setFrozenColumns(2);
//            }
//            bufferTableList[contact].setVisible(false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return bufferTableList[contact];
      return null;
    }

    /**
     * <p>[概 要] テーブルのヘッダ行を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param contact 連絡先区分
     * @return 生成されたカラムヘッダ
     */
    private IBaseTableRowGroup createTableHeader(int contact) {
      // IV-V1-2-1 削除開始
//        // ヘッダ行(複数行のヘッダをグループ化するためにBaseTableRowGroupを用いる)
//        BaseTableRowGroup headerGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE[contact]);
//
//        // ボーダーサイドです。
//        int cellBorderSide;
//
//        // セルスタイルです。
//        BaseCellStyle cellStyle;
//
//        // データ行です。
//        BaseTableRow tablerow;
//
//        for (int i = 0; i < TABLE_COLUMN_HEADER[contact].length; i++) {
//
//            // カラム数を指定して、行のインスタンスを作成します。
//            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE[contact]);
//            tablerow.setHeight(TABLE_HIGH);
//            for (int j = 0; j < TABLE_COLUMN_SIZE[contact]; j++) {
//                // カラム名称をセットします。
//                tablerow.setValueAt(TABLE_COLUMN_HEADER[contact][i][j], j);
//
//                // セルスタイルを作成し以下を設定します。
//                cellStyle = new BaseCellStyle();
//
//                // カラムのボーダー設定変数を初期化します。
//                cellBorderSide = 0;
//
//                // 左右のボーダー有りです。
//                cellBorderSide = cellBorderSide
//                | JCTableEnum.BORDERSIDE_LEFT
//                | JCTableEnum.BORDERSIDE_RIGHT;
//
//                if (i == 0) {
//                    //１行目なら上下ボーダー有りです。
//                    cellBorderSide = cellBorderSide
//                    | JCTableEnum.BORDERSIDE_TOP
//                    | JCTableEnum.BORDERSIDE_BOTTOM;
//                }
//
//                // 水平位置を中央に設定します。
//                cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
//                // 垂直位置を中央に設定します。
//                cellStyle.setVerticalAlignment(BaseLabel.CENTER);
//                // カラムヘッダセルのボーダーサイドを設定します。
//                cellStyle.setCellBorderSides(cellBorderSide);
//                // セルの編集不可に設定します。
//                cellStyle.setEditable(false);
//                // スタイルをセットします。
//                tablerow.setCellStyleAt(cellStyle, j);
//            }
//            // 作成した行をヘッダーに設定します。
//            headerGroup.addTableRow(tablerow);
//        }

      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // ヘッダーを返します。
      // return headerGroup;
      return null;
    }

    /**
     * <p>[概 要] テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void updCustSearchListTable() {
      // IV-V1-2-1 削除開始
//        // 可視テーブルです。
//        final BaseTable viewTable;
//        // バッファテーブルです。
//        final BaseTable bufferTable;
//
//        // 一時格納用テーブルです。
//        BaseTable tmpTable = null;
//        // rowグループ数です。
//        // CWK2-0134 SI4 修正開始
//        int rowGroupCount = 0;
//        if (renrakuRes.getContactListResDataBO() != null) {
//            rowGroupCount = renrakuRes.getContactListResDataBO().length;
//        }
//        // CWK2-0134 SI4 修正終了
//
//        // 現在表示されているテーブルを取得します。
//        for (int i = 0; i < 3; i++) {
//            if (tableList[i].isVisible()) {
//                tmpTable = tableList[i];
//            }
//            if (bufferTableList[i].isVisible()) {
//                tmpTable = bufferTableList[i];
//            }
//        }
//
//        // 作成されている場合は、可視テーブルに登録します。
//        if (tmpTable != null) {
//            viewTable = tmpTable;
//        } else {
//            viewTable = null;
//        }
//
//        if (keepRenrakuKbn == SophiaRenrakuKbnCdConstants.MAKER) {
//            // メーカの場合です。
//            // メーカ表示テーブルが可視の場合です。
//            if (tableList[CONTACT_MAKER].isVisible()) {
//                bufferTable = bufferTableList[CONTACT_MAKER];
//            } else {
//                bufferTable = tableList[CONTACT_MAKER];
//            }
//            // CWK2-0019 MA 追加行
//            reInitialize(bufferTable);
//            // バッファテーブルに行グループを作成して追加します。
//            bufferTable.addTableRowGroups(createTableMakerData());
//            // 結合対象の列数です。
//            // CWK2-0134 SI4 削除開始
////            rowGroupCount = contactBo.getMakerResultCount();
//            // CWK2-0134 SI4 削除終了
//        } else if (keepRenrakuKbn == SophiaRenrakuKbnCdConstants.BILL) {
//            // ビルの場合です。
//            // ビル表示テーブルが可視の場合です。
//            if (tableList[CONTACT_BILL].isVisible()) {
//                bufferTable = bufferTableList[CONTACT_BILL];
//            } else {
//                bufferTable = tableList[CONTACT_BILL];
//            }
//            // CWK2-0019 MA 追加行
//            reInitialize(bufferTable);
//            // バッファテーブルに行グループを作成して追加します。
//            bufferTable.addTableRowGroups(createTableBillData());
//            // 結合対象の列数です。
//            // CWK2-0134 SI4 削除開始
////            rowGroupCount = contactBo.getBillResultCount();
//            // CWK2-0134 SI4 削除終了
//        } else {
//            // その他の場合です。
//            // NTT-F/FE表示テーブルが可視の場合です。
//            if (tableList[CONTACT_NTTF].isVisible()) {
//                bufferTable = bufferTableList[CONTACT_NTTF];
//            } else {
//                bufferTable = tableList[CONTACT_NTTF];
//            }
//            // CWK2-0019 MA 追加行
//            reInitialize(bufferTable);
//            // バッファテーブルに行グループを作成して追加します。
//            bufferTable.addTableRowGroups(createTableNTTFData());
//            // 結合対象の列数です。
//            // CWK2-0134 SI4 削除開始
////            rowGroupCount = contactBo.getCustomerResultCount();
//            // CWK2-0134 SI4 削除終了
//        }
//
//        // 明細部の結合です。
//        int startRow = 0;
//        int endRow = 0;
//        // ヘッダの行数だけスタート行数に加えます。
//        startRow = TABLE_COLUMN_HEADER[0].length;
//
//        // CWK2-0019 MA 削除開始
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
//        // CWK2-0019 MA 削除終了
//        // 行グループの件数分繰り返す
//        for (int i = 0; i < rowGroupCount; i++) {
//            endRow = startRow + INCREMENT_GAP - 1;
//            // 結合を設定します。
//            bufferTable.addSpannedRange(new JCCellRange(startRow, 0, endRow, 0));
//            // スタート行数に行グループの行数を加えます。
//            startRow += bufferTable.getTableRowGroup(i).getGroupRowCount();
//        }
//
//        // AWTイベントディスパッチスレッドで非同期的に実行します。
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
//                if (viewTable != null) {
//                    viewTable.setVisible(false);
//                }
//                bufferTable.setVisible(true);
//            }
//        });
//
//        // 可視テーブルのカラムヘッダー以外の全行を削除します。
//        if (viewTable != null) {
//            viewTable.removeAllData();
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] NTTFテーブルの明細行を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 生成された行グループ
     */
    private List createTableNTTFData() {
      // IV-V1-2-1 削除開始
//        // CWK2-0134 SI4 削除開始
////      // 連絡先情報です。
////        ArrayList nttList = contactBo.getCustomerResult();
//        // CWK2-0134 SI4 削除終了
//
//        // テーブル表示データ格納用変数を作成します。
//        // CWK2-0134 SI4 修正開始
////        mainMaxSize = contactBo.getCustomerResultCount();
//        if (renrakuRes.getContactListResDataBO() != null) {
//            mainMaxSize = renrakuRes.getContactListResDataBO().length;
//            isTable = true;
//        } else {
//            mainMaxSize = 0;
//            isTable = false;
//        }
//        // CWK2-0134 SI4 修正終了
//        // CWK2-0134 SI4 追加開始
//        rsvRenrakuInfo = new ContactListResDataBO[mainMaxSize];
//        // CWK2-0134 SI4 追加終了
//        ArrayList tableRows = new ArrayList(mainMaxSize);
//
//        // ボーダーサイドです。
//        int cellBorderSide;
//
//        // セルスタイルです。
//        BaseCellStyle cellStyle;
//
//        // 明細行グループです。
//        BaseTableRowGroup rowGroup =
//            new BaseTableRowGroup(TABLE_COLUMN_SIZE[CONTACT_NTTF], ROW_GROUP_SIZE, INCREMENT_GAP);
//
//        // データ行です。
//        BaseTableRow tablerow;
//
//        // データ取得変数です。
//        int dataflag = 0;
//
//        // 連絡先会社名称と連絡先部署格納用です。
//        StringBuffer renKNmPlusBNm = new StringBuffer();
//        renKNmPlusBNm.append("");
//
//        // CSV用Listを宣言します。
//        ArrayList csvCsvList = new ArrayList();
//        ArrayList keepCsvList = new ArrayList();
//
//        // CSV用Listを初期化します。
//        csvList.clear();
//        csvCsvList.add(FUNCTION_NAME);
//        csvList.add(csvCsvList);
//        csvCsvList = new ArrayList();
//
//        // カラム部分をCSVに登録します。
//        for (int i = 1; i < TABLE_COLUMN_HEADER[CONTACT_NTTF][0].length; i++) {
//            csvCsvList.add(TABLE_COLUMN_HEADER[CONTACT_NTTF][0][i]);
//        }
//        csvList.add(csvCsvList);
//        csvCsvList = new ArrayList();
//
//        // CWK2-0134 SI4 削除開始
////        nttFaxMailRenKaisya = new String[contactBo.getCustomerResultCount() * ROW_GROUP_SIZE];
////        nttFaxMailRenBusyo = new String[contactBo.getCustomerResultCount() * ROW_GROUP_SIZE];
////        nttFaxMailRenTantousya = new String[contactBo.getCustomerResultCount() * ROW_GROUP_SIZE];
////        nttFax = new String[contactBo.getCustomerResultCount() * ROW_GROUP_SIZE];
////        nttMail = new String[contactBo.getCustomerResultCount() * ROW_GROUP_SIZE][3];
////        nttFaxMailRenId = new String[contactBo.getCustomerResultCount() * ROW_GROUP_SIZE];
////        nttRenrakuKbn = new String[contactBo.getCustomerResultCount() * ROW_GROUP_SIZE];
//        // CWK2-0134 SI4 削除終了
//
//        // CWK2-0134 SI4 修正開始
////        for (int i = 0; i < contactBo.getCustomerResultCount() * ROW_GROUP_SIZE; i++) {
//        for (int i = 0; i < mainMaxSize * ROW_GROUP_SIZE; i++) {
//        // CWK2-0134 SI4 修正終了
//
//            // CWK2-0134 SI4 修正開始
////            // データリストからHashMapを取得します。
////            final HashMap nttMap = (HashMap)nttList.get(dataflag);
//            // レスポンス情報から連絡先情報を取得します。(3行1まとまりの情報のため)
//            int infoCnt = i / ROW_GROUP_SIZE;
//            final ContactListResDataBO renrakuInfo = renrakuRes.getContactListResDataBO()[infoCnt];
//            // CWK2-0134 SI4 修正終了
//
//            // カラム数を指定して、行のインスタンスを作成します。
//            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE[CONTACT_NTTF]);
//            tablerow.setHeight(TABLE_HIGH);
//
//            // CWK2-0134 SI4 削除開始
////            nttFaxMailRenKaisya[i] = null;
////            nttFaxMailRenBusyo[i] = null;
////            nttFaxMailRenTantousya[i] = null;
////            nttFax[i] = null;
////            nttMail[i][0] = null;
////            nttMail[i][1] = null;
////            nttMail[i][2] = null;
////            nttFaxMailRenId[i] = null;
////            nttRenrakuKbn[i] = null;
//            // CWK2-0134 SI4 削除終了
//
//            for (int j = 0; j < TABLE_COLUMN_SIZE[CONTACT_NTTF]; j++) {
//                // データをセットします。
//                if (j == 0 && rowGroup.getGroupRowCount() == 0) {
//                    // １列目かつ行グループの１番目の行だった場合チェックボックスを配置します。
//
//                    // チェックボックスを作成します。
//                    final BaseCheckBox checkBox = new BaseCheckBox();
//                    // チェックボックスを非選択状態に設定します。
//                    checkBox.setSelected(false);
//                    // チェックボックスを透明化に設定します。
//                    checkBox.setOpaque(false);
//                    // サイズを設定します。
//                    checkBox.setSize(20, 15);
//                    // iをfinalにします。
//                    final int finI = infoCnt;
//                    // チェックボックスにアクションを追加します。
//                    checkBox.addActionListener(new ActionListener() {
//                        public void actionPerformed(ActionEvent e) {
//                            //チェック有無判断です。
//                            if (checkBox.isSelected()) {
//                                checkCount++;
//                                // CWK2-0134 SI4 修正開始
////                                //削除契機値をインクリメントします。
////                                delete++;
////                                //会社名称を格納します。
////                                nttTelRenKaisya = (String)nttMap.get(ContactListGetBO.KAISYA_NM);
////                                nttFaxMailRenKaisya[finI] = (String)nttMap.get(ContactListGetBO.KAISYA_NM);
////                                //部署名称を格納します。
////                                nttTelRenBusyo = (String)nttMap.get(ContactListGetBO.RENRAKU_NM);
////                                nttFaxMailRenBusyo[finI] = (String)nttMap.get(ContactListGetBO.RENRAKU_NM);
////                                //連絡先担当者名称を格納します。
////                                nttRenTantousya = (String)nttMap.get(ContactListGetBO.TANTO_NM);
////                                nttFaxMailRenTantousya[finI] = (String)nttMap.get(ContactListGetBO.TANTO_NM);
////                                //電話番号を格納します。
////                                nttTelKaisyaH = (String)nttMap.get(ContactListGetBO.TEL1);
////                                nttTelKaisyaY = (String)nttMap.get(ContactListGetBO.TEL2);
////                                nttTelKeitai = (String)nttMap.get(ContactListGetBO.TEL3);
////                                nttTelJitaku = (String)nttMap.get(ContactListGetBO.TANTO_TEL);
////                                //FAX番号を格納します。
////                                nttFax[finI] = (String)nttMap.get(ContactListGetBO.FAX);
////                                //メールアドレスを格納します。
////                                nttMail[finI][0] = (String)nttMap.get(ContactListGetBO.MAIL1);
////                                nttMail[finI][1] = (String)nttMap.get(ContactListGetBO.MAIL2);
////                                nttMail[finI][2] = (String)nttMap.get(ContactListGetBO.MAIL3);
////                                //連絡先IDを格納します。
////                                nttTelRenId = (String)nttMap.get(ContactListGetBO.RENRAKU_KEY);
////                                nttFaxMailRenId[finI] = (String)nttMap.get(ContactListGetBO.RENRAKU_KEY);
////                                //連絡区分
////                                nttRenrakuKbn[finI] = (String)nttMap.get(ContactListGetBO.RENRAKU_KBN);
//                                // 連絡情報を次画面引継情報へ設定します。
//                                rsvRenrakuInfo[finI] = renrakuInfo;
//                                // CWK2-0134 SI4 修正終了
//
//                            } else {
//                                // CWK2-0134 SI4 修正開始
////                              //削除契機値をデクリメントします。
////                                delete--;
////                                if (delete == 0) {
////                                    nttTelRenKaisya = null;
////                                    nttTelRenBusyo = null;
////                                    nttRenTantousya = null;
////                                    nttTelKaisyaH = null;
////                                    nttTelKaisyaY = null;
////                                    nttTelKeitai = null;
////                                    nttTelJitaku = null;
////                                    nttTelRenId = null;
////                                }
////
////                                nttFaxMailRenKaisya[finI] = null;
////                                nttFaxMailRenBusyo[finI] = null;
////                                nttFaxMailRenTantousya[finI] = null;
////                                nttFax[finI] = null;
////                                nttMail[finI][0] = null;
////                                nttMail[finI][1] = null;
////                                nttMail[finI][2] = null;
////                                nttFaxMailRenId[finI] = null;
////                                nttRenrakuKbn[finI] = null;
//                                // チェックを外された連絡情報を次画面引継情報から削除します。
//                                rsvRenrakuInfo[finI] = null;
//
//                                //非選択の場合です。
//                                checkCount--;
//
//                            }
//                            //ボタン制御を行います。
//                            // CWK2-0134 SI4 修正開始
////                            buttonController();
//                            ctrlProperty();
//                            // CWK2-0134 SI4 修正終了
//
//                        }
//                    });
//
//                    // チェックボックスをアイテムに設置します。
//                    tablerow.setValueAt(checkBox, j);
//
//                } else {
//                    // データをセルにセットします。
//                    // 連絡先会社をセットします。
//                    if (j == 1 && rowGroup.getGroupRowCount() == 0) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(convertToFullHyphen(nttMap.get(ContactListGetBO.KAISYA_NM)), j);
//                        // CWK2-0134 SI4 修正終了
//                        tablerow.setValueAt(convertToFullHyphen(renrakuInfo.getKaisyaNm()), j);
//                        // CSV用です。
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)nttMap.get(ContactListGetBO.KAISYA_NM), 0, "");
//                            renrakuInfo.getKaisyaNm();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            renKNmPlusBNm.append(strWork);
//                            renKNmPlusBNm.append(HALF_SPACE);
//                        }
//
//                    // 連絡先部署をセットします。
//                    } else if (j == 1 && rowGroup.getGroupRowCount() == 1) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(convertToFullHyphen(nttMap.get(ContactListGetBO.RENRAKU_NM)), j);
//                        tablerow.setValueAt(convertToFullHyphen(renrakuInfo.getRenrakuNm()), j);
//                        // CWK2-0134 SI4 修正終了
//                        // CSV用です。
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)nttMap.get(ContactListGetBO.RENRAKU_NM), 0, "");
//                            renrakuInfo.getRenrakuNm();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            renKNmPlusBNm.append(strWork);
//                            renKNmPlusBNm.append(HALF_SPACE);
//                        }
//
//                    // 連絡先担当者をセットします。
//                    } else if (j == 1 && rowGroup.getGroupRowCount() == 2) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(convertToFullHyphen(nttMap.get(ContactListGetBO.TANTO_NM)), j);
//                        tablerow.setValueAt(convertToFullHyphen(renrakuInfo.getTantoNm()), j);
//                        // CWK2-0134 SI4 修正終了
//                        // CSV用です。
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)nttMap.get(ContactListGetBO.TANTO_NM), 0, "");
//                            renrakuInfo.getTantoNm();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            renKNmPlusBNm.append(strWork);
//                        }
//
//                        if (renKNmPlusBNm != null && !renKNmPlusBNm.toString().equals("")) {
//                            // CSV用変数に追加します。
//                            csvCsvList.add(renKNmPlusBNm.toString());
//                        } else {
//                            // CSV出力時のデータ無しを設定します。
//                            csvCsvList.add(NO_DATA);
//                        }
//
//                    // 電話連絡会社昼をセットします。
//                    } else if (j == 2 && rowGroup.getGroupRowCount() == 0) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(nttMap.get(ContactListGetBO.TEL1), j);
//                        tablerow.setValueAt(renrakuInfo.getTel1(), j);
//                        // CWK2-0134 SI4 修正終了
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)nttMap.get(ContactListGetBO.TEL1), 0, "");
//                            convNoDataFormat(renrakuInfo.getTel1(), 0, "");
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            // CSV用変数に追加します。
//                            keepCsvList.add(strWork);
//                        } else {
//                            // CSV出力時のデータ無しを設定
//                            keepCsvList.add(NO_DATA);
//                        }
//
//                    // 電話連絡会社夜をセットします。
//                    } else if (j == 3 && rowGroup.getGroupRowCount() == 0) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(nttMap.get(ContactListGetBO.TEL2), j);
//                        tablerow.setValueAt(renrakuInfo.getTel2(), j);
//                        // CWK2-0134 SI4 修正終了
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)nttMap.get(ContactListGetBO.TEL2), 0, "");
//                            renrakuInfo.getTel2();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            // CSV用変数に追加します。
//                            keepCsvList.add(strWork);
//                        } else {
//                            // CSV出力時のデータ無しを設定します。
//                            keepCsvList.add(NO_DATA);
//                        }
//
//                    // 電話連携帯をセットします。
//                    } else if (j == 4 && rowGroup.getGroupRowCount() == 0) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(nttMap.get(ContactListGetBO.TEL3), j);
//                        tablerow.setValueAt(renrakuInfo.getTel3(), j);
//                        // CWK2-0134 SI4 修正終了
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)nttMap.get(ContactListGetBO.TEL3), 0, "");
//                            renrakuInfo.getTel3();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            // CSV用変数に追加します。
//                            keepCsvList.add(strWork);
//                        } else {
//                            // CSV出力時のデータ無しを設定します。
//                            keepCsvList.add(NO_DATA);
//                        }
//
//                    // 電話連自宅をセットします。
//                    } else if (j == 5 && rowGroup.getGroupRowCount() == 0) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(nttMap.get(ContactListGetBO.TANTO_TEL), j);
//                        tablerow.setValueAt(renrakuInfo.getTantoTel(), j);
//                        // CWK2-0134 SI4 修正終了
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)nttMap.get(ContactListGetBO.TANTO_TEL), 0, "");
//                            renrakuInfo.getTantoTel();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            // CSV用変数に追加します。
//                            keepCsvList.add(strWork);
//                        } else {
//                            // CSV出力時のデータ無しを設定します。
//                            keepCsvList.add(NO_DATA);
//                        }
//
//                    // ポケベル番号をセットします。
//                    } else if (j == 6 && rowGroup.getGroupRowCount() == 0) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(nttMap.get(ContactListGetBO.POKEBELL_TEL), j);
//                        tablerow.setValueAt(renrakuInfo.getPokebellTel(), j);
//                        // CWK2-0134 SI4 修正終了
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)nttMap.get(ContactListGetBO.POKEBELL_TEL), 0, "");
//                            renrakuInfo.getPokebellTel();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            // CSV用変数に追加します。
//                            keepCsvList.add(strWork);
//                        } else {
//                            // CSV出力時のデータ無しを設定します。
//                            keepCsvList.add(NO_DATA);
//                        }
//
//                    // FAX番号をセットします。
//                    } else if (j == 7 && rowGroup.getGroupRowCount() == 0) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(nttMap.get(ContactListGetBO.FAX), j);
//                        tablerow.setValueAt(renrakuInfo.getFax(), j);
//                        // CWK2-0134 SI4 修正終了
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)nttMap.get(ContactListGetBO.FAX), 0, "");
//                            renrakuInfo.getFax();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            // CSV用変数に追加します。
//                            keepCsvList.add(strWork);
//                        } else {
//                            // CSV出力時のデータ無しを設定します。
//                            keepCsvList.add(NO_DATA);
//                        }
//
//                    // メールアドレス会社をセットします。
//                    } else if (j == 8 && rowGroup.getGroupRowCount() == 0) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(nttMap.get(ContactListGetBO.MAIL1), j);
//                        tablerow.setValueAt(renrakuInfo.getMail1(), j);
//                        // CWK2-0134 SI4 修正終了
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)nttMap.get(ContactListGetBO.MAIL1), 0, "");
//                            renrakuInfo.getMail1();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            // CSV用変数に追加します。
//                            keepCsvList.add(strWork);
//                        } else {
//                            // CSV出力時のデータ無しを設定します。
//                            keepCsvList.add(NO_DATA);
//                        }
//
//                    // メールアドレス携帯をセットします。
//                    } else if (j == 9 && rowGroup.getGroupRowCount() == 0) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(nttMap.get(ContactListGetBO.MAIL2), j);
//                        tablerow.setValueAt(renrakuInfo.getMail2(), j);
//                        // CWK2-0134 SI4 修正終了
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)nttMap.get(ContactListGetBO.MAIL2), 0, "");
//                            renrakuInfo.getMail2();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            // CSV用変数に追加します。
//                            keepCsvList.add(strWork);
//                        } else {
//                            // CSV出力時のデータ無しを設定します。
//                            keepCsvList.add(NO_DATA);
//                        }
//
//                    // メールアドレス自宅をセットします。
//                    } else if (j == 10 && rowGroup.getGroupRowCount() == 0) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(nttMap.get(ContactListGetBO.MAIL3), j);
//                        tablerow.setValueAt(renrakuInfo.getMail3(), j);
//                        // CWK2-0134 SI4 修正終了
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)nttMap.get(ContactListGetBO.MAIL3), 0, "");
//                            renrakuInfo.getMail3();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            // CSV用変数に追加します。
//                            keepCsvList.add(strWork);
//                        } else {
//                            // CSV出力時のデータ無しを設定します。
//                            keepCsvList.add(NO_DATA);
//                        }
//
//                    // 所在地をセットします。
//                    } else if (j == 11) {
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)nttMap.get(ContactListGetBO.ADDRESS), 0, "");
//                            renrakuInfo.getAddress();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            // CWK2-0134 SI4 修正開始
////                            String[] address = StringSplitter.split((String)nttMap.get(ContactListGetBO.ADDRESS), 30);
//                            String[] address = StringSplitter.split(renrakuInfo.getAddress(), 30);
//                            // CWK2-0134 SI4 修正終了
//
//                            if (address.length - 1 >= rowGroup.getGroupRowCount()) {
//                                tablerow.setValueAt(address[rowGroup.getGroupRowCount()], j);
//                            }
//
//                            if (rowGroup.getGroupRowCount() == 0) {
//                                // CSV用変数に追加します。
//                                // CWK2-0134 SI4 修正開始
////                                keepCsvList.add(nttMap.get(ContactListGetBO.ADDRESS));
//                                keepCsvList.add(renrakuInfo.getAddress());
//                                // CWK2-0134 SI4 修正終了
//                            }
//                        } else {
//                            if (rowGroup.getGroupRowCount() == 0) {
//                                tablerow.setValueAt(SComFomatter.FULL_HYPHEN, j);
//                                // CSV出力時のデータ無しを設定します。
//                                keepCsvList.add(NO_DATA);
//                            }
//                        }
//
//                    // 記事をセットします。
//                    } else if (j == 12) {
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)nttMap.get(ContactListGetBO.KIJI), 0, "");
//                            renrakuInfo.getKiji();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            // CWK2-0134 SI4 修正開始
////                            String[] kiji = StringSplitter.split((String)nttMap.get(ContactListGetBO.KIJI), 60, "\n\r");
//                            // CWK2-0079 FC 修正開始
////                          String[] kiji = StringSplitter.split(renrakuInfo.getKiji(), 60, "\n\r");
//                            String[] kiji = StringSplitter.split(renrakuInfo.getKiji(), 20, "\n\r");
//                            // CWK2-0079 FC 修正終了
//                            // CWK2-0134 SI4 修正終了
//
//                            if (kiji.length - 1 >= rowGroup.getGroupRowCount()) {
//                                tablerow.setValueAt(kiji[rowGroup.getGroupRowCount()], j);
//                            }
//
//                            if (rowGroup.getGroupRowCount() == 0) {
//                                // CSV用変数に追加します。
//                                // CWK2-0134 SI4 修正開始
////                                keepCsvList.add(nttMap.get(ContactListGetBO.KIJI));
//                                keepCsvList.add(renrakuInfo.getKiji());
//                                // CWK2-0134 SI4 修正終了
//                            }
//                        } else {
//                            if (rowGroup.getGroupRowCount() == 0) {
//                                tablerow.setValueAt(EMPTY_STRING, j);
//                                // CSV出力時のデータ無しを設定します。
//                                keepCsvList.add(NO_DATA);
//                            }
//                        }
//
//                    // 取り扱い物品をセットします。
//                    } else if (j == 13 && rowGroup.getGroupRowCount() == 0) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(convertToFullHyphen(nttMap.get(ContactListGetBO.GOODS)), j);
//                        tablerow.setValueAt(convertToFullHyphen(renrakuInfo.getGoods()), j);
//                        // CWK2-0134 SI4 修正終了
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)nttMap.get(ContactListGetBO.GOODS), 0, "");
//                            renrakuInfo.getGoods();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            // CSV用変数に追加します。
//                            keepCsvList.add(strWork);
//                        } else {
//                            // CSV出力時のデータ無しを設定します。
//                            keepCsvList.add(NO_DATA);
//                        }
//
//                    // 調達時間をセットします。
//                    } else if (j == 14 && rowGroup.getGroupRowCount() == 0) {
//                        if (keepRenrakuKbn == SophiaRenrakuKbnCdConstants.SUPPLIER) {
//                            // CWK2-0134 SI4 修正開始
////                            tablerow.setValueAt(convertToHalfHyphen(nttMap.get(ContactListGetBO.TYOUTATU_TM)), j);
//                            tablerow.setValueAt(convertToFullHyphen(renrakuInfo.getTyoutatuTm()), j);
//                            // CWK2-0134 SI4 修正終了
//                            String strWork =
//                                // CWK2-0134 SI4 修正開始
////                                convNoDataFormat((String)nttMap.get(ContactListGetBO.TYOUTATU_TM), 0, "");
//                                renrakuInfo.getTyoutatuTm();
//                                // CWK2-0134 SI4 修正終了
//                            if (strWork != null && strWork.length() > 0) {
//                                // CSV用変数に追加します。
//                                keepCsvList.add(strWork);
//                            } else {
//                                // CSV出力時のデータ無しを設定します。
//                                keepCsvList.add(NO_DATA);
//                            }
//                        } else {
//                            tablerow.setValueAt(SComFomatter.HALF_HYPHEN, j);
//                            // CSV用に初期値を設定します。
//                            keepCsvList.add(NO_DATA);
//                        }
//
//                    // 特記事項をセットします。
//                    // CWK2-0079 FC 修正開始
////                    } else if (j == 15 && rowGroup.getGroupRowCount() == 0) {
//                    } else if (j == 15) {
//                    // CWK2-0079 FC 修正終了
//                        if (keepRenrakuKbn == SophiaRenrakuKbnCdConstants.SUPPLIER) {
////                            // CWK2-0134 SI4 修正開始
//////                          tablerow.setValueAt(nttMap.get(ContactListGetBO.TOKKI_KIJI), j);
////                          tablerow.setValueAt(renrakuInfo.getTokkiKiji(), j);
////                          // CWK2-0134 SI4 修正終了
////                          String strWork =
////                              // CWK2-0134 SI4 修正開始
//////                              convNoDataFormat((String)nttMap.get(ContactListGetBO.TOKKI_KIJI), 0, "");
////                              renrakuInfo.getTokkiKiji();
////                              // CWK2-0134 SI4 修正終了
////                          if (strWork != null && strWork.length() > 0) {
////                              // CSV用変数に追加します。
////                              keepCsvList.add(strWork);
////                          } else {
////                              // CSV出力時のデータ無しを設定します。
////                              keepCsvList.add(NO_DATA);
////                          }
//                            String strWork =
//                                renrakuInfo.getTokkiKiji();
//                            if (strWork != null && strWork.length() > 0) {
//                                // CWK2-0079 FC 修正開始
////                              String[] kiji = StringSplitter.split(renrakuInfo.getKiji(), 60, "\n\r");
//                                String[] kiji = StringSplitter.split(renrakuInfo.getTokkiKiji(), 20, "\n\r");
//                                // CWK2-0079 FC 修正開始
//
//                                if (kiji.length - 1 >= rowGroup.getGroupRowCount()) {
//                                    tablerow.setValueAt(kiji[rowGroup.getGroupRowCount()], j);
//                                }
//
//                                if (rowGroup.getGroupRowCount() == 0) {
//                                    // CSV用変数に追加します。
//                                    keepCsvList.add(renrakuInfo.getTokkiKiji());
//                                    // CWK2-0134 SI4 修正終了
//                                }
//                            } else {
//                                if (rowGroup.getGroupRowCount() == 0) {
//                                    tablerow.setValueAt(EMPTY_STRING, j);
//                                    // CSV出力時のデータ無しを設定します。
//                                    keepCsvList.add(NO_DATA);
//                                }
//                            }
//                        } else {
//                            tablerow.setValueAt(EMPTY_STRING, j);
//                            // CSV用に初期値を設定します。
//                            keepCsvList.add(NO_DATA);
//                        }
//                    }
//                }
//
//                // セルスタイルを作成し以下を設定します。
//                cellStyle = new BaseCellStyle();
//
//                // カラムのボーダー設定変数です。
//                cellBorderSide = 0;
//
//                // 左右のボーダー有り。
//                cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_LEFT
//                                | JCTableEnum.BORDERSIDE_RIGHT;
//
//                if (rowGroup.getGroupRowCount() == 0) {
//                    // グループ内の最初の行なら上ボーダー有りを設定します。
//                    cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_TOP;
//
//                } else if (rowGroup.getGroupRowCount() == 2) {
//                    // グループ内の最後の行なら下ボーダー有りを設定します。
//                    cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_BOTTOM;
//                }
//
//                // ボーダーサイド設定します。
//                cellStyle.setCellBorderSides(cellBorderSide);
//
//                // セルの編集可不可設定します。
//                if (j == 0 && rowGroup.getGroupRowCount() == 1) {
//                    // チェックボックスの場合はセルの編集を可能にします。
//                    cellStyle.setEditable(true);
//
//                } else {
//                    // チェックボックス以外の場合はセルの編集を不可にします。
//                    cellStyle.setEditable(false);
//                }
//
//                // セル内のレイアウトを設定します。
//                cellStyle.setVerticalAlignment(BaseLabel.LEFT);
//
//                // 垂直位置を中央に設定します。
//                cellStyle.setVerticalAlignment(BaseLabel.CENTER);
//
//                // 水平位置の指定します。
//                // CWK2-0134 SI4 修正開始
////                if (j == 0 || (j == 14 && nttMap.get(ContactListGetBO.TYOUTATU_TM) != null)) {
//                if (j == 0 || (j == 14 && renrakuInfo.getTyoutatuTm() != null)) {
//                // CWK2-0134 SI4 修正終了
//                    // 水平位置を中央揃えに設定します。
//                    cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
//                } else {
//                    // その他は左揃えに設定します。
//                    cellStyle.setHorizontalAlignment(BaseLabel.LEFT);
//                }
//
//                // スタイルをセットします。
//                tablerow.setCellStyleAt(cellStyle, j);
//            }
//            rowGroup.addTableRow(tablerow);
//
//            if (rowGroup.getGroupRowCount() == ROW_GROUP_SIZE) {
//                // 変数を初期化します。
//                renKNmPlusBNm = new StringBuffer();
//                renKNmPlusBNm.append("");
//
//                // 連絡先以外を追加格納します。
//                csvCsvList.addAll(keepCsvList);
//                // CSVを追加します。
//                csvList.add(csvCsvList);
//                csvCsvList = new ArrayList();
//                keepCsvList = new ArrayList();
//
//                // テーブルに追加します。
//                tableRows.add(rowGroup);
//
//                // 明細行グループを初期化します。
//                rowGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE[CONTACT_NTTF], ROW_GROUP_SIZE, INCREMENT_GAP);
//
//                // グループした契機にデータ取得位置をずらします。
//                dataflag = dataflag + 1;
//            }
//        }
//        // テーブルに追加します。
//        tableRows.add(rowGroup);
//
      // IV-V1-2-1 削除終了

      // 行グループを返却します。
      // IV-V1-2-1 変更行
      // return tableRows;
      return null;
    }

    /**
     * <p>[概 要] メーカテーブルの明細行を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 生成された行グループ
     */
    private List createTableMakerData() {
      // IV-V1-2-1 削除開始
//        // CWK2-0134 SI4 削除開始
////        // 連絡先情報です。
////        ArrayList makerList = contactBo.getMakerResult();
//        // CWK2-0134 SI4 削除終了
//        // テーブル表示データ格納用変数を作成します。
//        // CWK2-0134 SI4 修正開始
//        if (renrakuRes.getContactListResDataBO() != null) {
//            mainMaxSize = renrakuRes.getContactListResDataBO().length;
//            isTable = true;
//        } else {
//            mainMaxSize = 0;
//            isTable = false;
//        }
//        // CWK2-0134 SI4 修正終了
//        ArrayList tableRows = new ArrayList(mainMaxSize);
//        // CWK2-0134 SI4 修正開始
//        rsvRenrakuInfo = new ContactListResDataBO[mainMaxSize];
//        // CWK2-0134 SI4 修正終了
//
//        // ボーダーサイドです。
//        int cellBorderSide;
//
//        // セルスタイルです。
//        BaseCellStyle cellStyle;
//
//        // 明細行グループです。
//        BaseTableRowGroup rowGroup =
//            new BaseTableRowGroup(TABLE_COLUMN_SIZE[CONTACT_MAKER], ROW_GROUP_SIZE, INCREMENT_GAP);
//
//        // データ行です。
//        BaseTableRow tablerow;
//
//        // データ取得変数です。
//        int dataflag = 0;
//
//        // 連絡先会社名称と連絡先部署格納用です。
//        StringBuffer renKNmPlusBNm = new StringBuffer();
//        renKNmPlusBNm.append("");
//
//        // CSV用Listを宣言します。
//        ArrayList csvCsvList = new ArrayList();
//        ArrayList keepCsvList = new ArrayList();
//
//        // CSV用Listを初期化します。
//        csvList.clear();
//        csvCsvList.add(FUNCTION_NAME);
//        csvList.add(csvCsvList);
//        csvCsvList = new ArrayList();
//
//        // カラム部分をCSVに登録します。
//        for (int i = 1; i < TABLE_COLUMN_HEADER[CONTACT_MAKER][0].length; i++) {
//            csvCsvList.add(TABLE_COLUMN_HEADER[CONTACT_MAKER][0][i]);
//        }
//        csvList.add(csvCsvList);
//        csvCsvList = new ArrayList();
//
//        // CWK2-0134 SI4 削除開始
////        makerMailRenKaisya = new String[contactBo.getMakerResultCount() * ROW_GROUP_SIZE];
////        makerMailRenBusyo = new String[contactBo.getMakerResultCount() * ROW_GROUP_SIZE];
////        makerMail = new String[contactBo.getMakerResultCount() * ROW_GROUP_SIZE];
////        makerFaxRenKaisya = new String[contactBo.getMakerResultCount() * ROW_GROUP_SIZE];
////        makerFaxRenBusyo = new String[contactBo.getMakerResultCount() * ROW_GROUP_SIZE];
////        makerFax = new String[contactBo.getMakerResultCount() * ROW_GROUP_SIZE];
////        makerFaxRenId = new String[contactBo.getMakerResultCount() * ROW_GROUP_SIZE];
////        makerMailRenId = new String[contactBo.getMakerResultCount() * ROW_GROUP_SIZE];
////        makerFaxRenKaisyaCd = new String[contactBo.getMakerResultCount() * ROW_GROUP_SIZE];
////        makerMailRenKaisyaCd = new String[contactBo.getMakerResultCount() * ROW_GROUP_SIZE];
//        // CWK2-0134 SI4 削除終了
//
//        // CWK2-0134 SI4 修正開始
////        for (int i = 0; i < contactBo.getMakerResultCount() * ROW_GROUP_SIZE; i++) {
//        for (int i = 0; i < mainMaxSize * ROW_GROUP_SIZE; i++) {
//        // CWK2-0134 SI4 修正終了
//
//            // CWK2-0134 SI4 修正開始
////            // データリストからHashMapを取得します。
////            final HashMap makerMap = (HashMap)makerList.get(dataflag);
//            // レスポンス情報から連絡先情報を取得します。(3行1まとまりの情報のため)
//            int infoCnt = i / ROW_GROUP_SIZE;
//            final ContactListResDataBO renrakuInfo = renrakuRes.getContactListResDataBO()[infoCnt];
//            // CWK2-0134 SI4 修正終了
//
//            // カラム数を指定して、行のインスタンスを作成します。
//            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE[CONTACT_MAKER]);
//            tablerow.setHeight(TABLE_HIGH);
//
//            // CWK2-0134 SI4 削除開始
////            makerMailRenKaisya[i] = null;
////            makerMailRenBusyo[i] = null;
////            makerMail[i] = null;
////            makerFaxRenKaisya[i] = null;
////            makerFaxRenBusyo[i] = null;
////            makerFax[i] = null;
////            makerFaxRenId[i] = null;
////            makerMailRenId[i] = null;
////            makerFaxRenKaisyaCd[i] = null;
////            makerMailRenKaisyaCd[i] = null;
//            // CWK2-0134 SI4 削除終了
//
//            for (int j = 0; j < TABLE_COLUMN_SIZE[CONTACT_MAKER]; j++) {
//                // データをセットします。
//                if (j == 0 && rowGroup.getGroupRowCount() == 0) {
//                    // １列目かつ行グループの１番目の行だった場合チェックボックスを配置します。
//
//                    // チェックボックスを作成します。
//                    final BaseCheckBox checkBox = new BaseCheckBox();
//                    // チェックボックスを非選択状態に設定します。
//                    checkBox.setSelected(false);
//                    // チェックボックスを透明化に設定します。
//                    checkBox.setOpaque(false);
//                    // サイズを設定します。
//                    checkBox.setSize(20, 15);
//                    // iをfinalにします。
//                    final int finI = infoCnt;
//                    // チェックボックスにアクションを追加します。
//                    checkBox.addActionListener(new ActionListener() {
//                        public void actionPerformed(ActionEvent e) {
//                            //チェック有無判断
//                            if (checkBox.isSelected()) {
//                                checkCount++;
//                                // CWK2-0134 SI4 修正開始
////                                //削除契機値をインクリメントします。
////                                delete++;
////                                //会社名称を格納します。
////                                makerTelRenKaisya = (String)makerMap.get(ContactListGetBO.KAISYA_NM);
////                                makerFaxRenKaisya[finI] = (String)makerMap.get(ContactListGetBO.KAISYA_NM);
////                                makerMailRenKaisya[finI] = (String)makerMap.get(ContactListGetBO.KAISYA_NM);
////                                //部署名称を格納します。
////                                makerTelRenBusyo = (String)makerMap.get(ContactListGetBO.RENRAKU_NM);
////                                makerFaxRenBusyo[finI] = (String)makerMap.get(ContactListGetBO.RENRAKU_NM);
////                                makerMailRenBusyo[finI] = (String)makerMap.get(ContactListGetBO.RENRAKU_NM);
////                                //連絡先を格納します。
////                                makerTel = (String)makerMap.get(ContactListGetBO.TEL1);
////                                makerFax[finI] = (String)makerMap.get(ContactListGetBO.FAX);
////                                makerMail[finI] = (String)makerMap.get(ContactListGetBO.MAIL1);
////                                //連絡先IDを格納します。
////                                makerTelRenId = (String)makerMap.get(ContactListGetBO.RENRAKU_KEY);
////                                makerFaxRenId[finI] = (String)makerMap.get(ContactListGetBO.RENRAKU_KEY);
////                                makerMailRenId[finI] = (String)makerMap.get(ContactListGetBO.RENRAKU_KEY);
////                                //会社CDを格納します。
////                                makerTelRenKaisyaCd = (String)makerMap.get(ContactListGetBO.KAISYA_CD);
////                                makerFaxRenKaisyaCd[finI] = (String)makerMap.get(ContactListGetBO.KAISYA_CD);
////                                makerMailRenKaisyaCd[finI] = (String)makerMap.get(ContactListGetBO.KAISYA_CD);
//                                rsvRenrakuInfo[finI] = renrakuInfo;
//                                // CWK2-0134 SI4 修正終了
//
//                            } else {
//                                // CWK2-0134 SI4 修正開始
////                                //削除契機値をデクリメントします。
////                                delete--;
////                                if (delete == 0) {
////                                    makerTelRenKaisya = null;
////                                    makerTelRenBusyo = null;
////                                    makerTel = null;
////                                    makerTelRenId = null;
////                                    makerTelRenKaisyaCd = null;
////                                }
////                                makerFaxRenId[finI] = null;
////                                makerMailRenId[finI] = null;
////                                makerFax[finI] = null;
////                                makerMailRenKaisya[finI] = null;
////                                makerMailRenBusyo[finI] = null;
////                                makerMail[finI] = null;
////                                makerFaxRenKaisyaCd[finI] = null;
////                                makerMailRenKaisyaCd[finI] = null;
//                                rsvRenrakuInfo[finI] = null;
//                                // CWK2-0134 SI4 修正終了
//                                //非選択の場合
//                                checkCount--;
//                            }
//                            //ボタン制御を行う
//                            // CWK2-0134 SI4 修正開始
////                            buttonController();
//                            ctrlProperty();
//                            // CWK2-0134 SI4 修正終了
//
//                        }
//                    });
//
//                    // チェックボックスをアイテムに設置します。
//                    tablerow.setValueAt(checkBox, j);
//
//                } else {
//                    // データをセルにセットします。
//                    // 連絡先をセットします。
//                    if (j == 1 && rowGroup.getGroupRowCount() == 0) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(convertToFullHyphen(makerMap.get(ContactListGetBO.KAISYA_NM)), j);
//                        tablerow.setValueAt(convertToFullHyphen(renrakuInfo.getKaisyaNm()), j);
//                        // CWK2-0134 SI4 修正終了
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)makerMap.get(ContactListGetBO.KAISYA_NM), 0, "");
//                            renrakuInfo.getKaisyaNm();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            // CSV用です。
//                            renKNmPlusBNm.append(strWork);
//                            renKNmPlusBNm.append(HALF_SPACE);
//                        }
//                    } else if (j == 1 && rowGroup.getGroupRowCount() == 1) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(convertToFullHyphen(makerMap.get(ContactListGetBO.RENRAKU_NM)), j);
//                        tablerow.setValueAt(convertToFullHyphen(renrakuInfo.getRenrakuNm()), j);
//                        // CWK2-0134 SI4 修正開始
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)makerMap.get(ContactListGetBO.RENRAKU_NM), 0, "");
//                            renrakuInfo.getRenrakuNm();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            // CSV用です。
//                            renKNmPlusBNm.append(strWork);
//                        }
//
//                        if (renKNmPlusBNm != null && !renKNmPlusBNm.toString().equals("")) {
//                            // CSV用変数に追加します。
//                            csvCsvList.add(renKNmPlusBNm.toString());
//                        } else {
//                            // CSV出力時のデータ無しを設定します。
//                            csvCsvList.add(NO_DATA);
//                        }
//                    } else if (j == 2 && rowGroup.getGroupRowCount() == 0) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(makerMap.get(ContactListGetBO.TEL1), j);
//                        tablerow.setValueAt(renrakuInfo.getTel1(), j);
//                        // CWK2-0134 SI4 修正終了
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)makerMap.get(ContactListGetBO.TEL1), 0, "");
//                            renrakuInfo.getTel1();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            // CSV用変数に追加します。
//                            keepCsvList.add(strWork);
//                        } else {
//                            // CSV出力時のデータ無しを設定します。
//                            keepCsvList.add(NO_DATA);
//                        }
//                    } else if (j == 3 && rowGroup.getGroupRowCount() == 0) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(makerMap.get(ContactListGetBO.FAX), j);
//                        tablerow.setValueAt(renrakuInfo.getFax(), j);
//                        // CWK2-0134 SI4 修正終了
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)makerMap.get(ContactListGetBO.FAX), 0, "");
//                            renrakuInfo.getFax();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            // CSV用変数に追加します。
//                            keepCsvList.add(strWork);
//                        } else {
//                            // CSV出力時のデータ無しを設定します。
//                            keepCsvList.add(NO_DATA);
//                        }
//                    } else if (j == 4 && rowGroup.getGroupRowCount() == 0) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(makerMap.get(ContactListGetBO.MAIL1), j);
//                        tablerow.setValueAt(renrakuInfo.getMail1(), j);
//                        // CWK2-0134 SI4 修正終了
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)makerMap.get(ContactListGetBO.MAIL1), 0, "");
//                            renrakuInfo.getMail1();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            // CSV用変数に追加します。
//                            keepCsvList.add(strWork);
//                        } else {
//                            // CSV出力時のデータ無しを設定します。
//                            keepCsvList.add(NO_DATA);
//                        }
//                    }
//                }
//
//                // セルスタイルを作成し以下設定します。
//                cellStyle = new BaseCellStyle();
//
//                // カラムのボーダー設定変数です。
//                cellBorderSide = 0;
//
//                // 左右のボーダー有りに設定します。
//                cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_LEFT
//                                | JCTableEnum.BORDERSIDE_RIGHT;
//
//                if (rowGroup.getGroupRowCount() == 0) {
//                    // グループ内の最初の行なら上ボーダー有りに設定します。
//                    cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_TOP;
//
//                } else if (rowGroup.getGroupRowCount() == 2) {
//                    // グループ内の最後の行なら下ボーダー有りに設定します。
//                    cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_BOTTOM;
//                }
//
//                // ボーダーサイド設定します。
//                cellStyle.setCellBorderSides(cellBorderSide);
//
//                // セルの編集可不可設定します。
//                if (j == 0 && rowGroup.getGroupRowCount() == 1) {
//                    // チェックボックスの場合はセルの編集を可能にします。
//                    cellStyle.setEditable(true);
//
//                } else {
//                    // チェックボックス以外の場合はセルの編集を不可にします。
//                    cellStyle.setEditable(false);
//                }
//
//                // セル内のレイアウトを設定します。
//                cellStyle.setVerticalAlignment(BaseLabel.LEFT);
//
//                // 垂直位置を中央に設定を設定します。
//                cellStyle.setVerticalAlignment(BaseLabel.CENTER);
//
//                // 水平位置の指定を設定します。
//                if (j == 0) {
//                    // 水平位置を中央揃えにします。
//                    cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
//
//                } else {
//                    // その他は左揃えにします。
//                    cellStyle.setHorizontalAlignment(BaseLabel.LEFT);
//                }
//
//                // スタイルをセットします。
//                tablerow.setCellStyleAt(cellStyle, j);
//            }
//
//            rowGroup.addTableRow(tablerow);
//
//            if (rowGroup.getGroupRowCount() == ROW_GROUP_SIZE) {
//                // 変数を初期化します。
//                renKNmPlusBNm = new StringBuffer();
//                renKNmPlusBNm.append("");
//
//                // 連絡先以外を追加格納します。
//                csvCsvList.addAll(keepCsvList);
//                // CSVを追加します。
//                csvList.add(csvCsvList);
//                csvCsvList = new ArrayList();
//                keepCsvList = new ArrayList();
//
//                // テーブルに追加します。
//                tableRows.add(rowGroup);
//
//                // 明細行グループを初期化します。
//                rowGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE[CONTACT_MAKER], ROW_GROUP_SIZE, INCREMENT_GAP);
//
//                // グループした契機にデータ取得位置をずらします。
//                dataflag = dataflag + 1;
//            }
//        }
//        // テーブルに追加します。
//        tableRows.add(rowGroup);
//
//        // 行グループを返却します。
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return tableRows;
      return null;
    }

    /**
     * <p>[概 要] ビルテーブルの明細行を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 生成された行グループ
     */
    private List createTableBillData() {
      // IV-V1-2-1 削除開始
//        // CWK2-0134 SI4 削除開始
////        // 連絡先情報です。
////        ArrayList billList = contactBo.getBillResult();
//        // CWK2-0134 SI4 削除開始
//
//        // テーブル表示データ格納用変数を作成します。
//        // CWK2-0134 SI4 修正開始
////        mainMaxSize = contactBo.getBillResultCount();
//        if (renrakuRes.getContactListResDataBO() != null) {
//            mainMaxSize = renrakuRes.getContactListResDataBO().length;
//            isTable = true;
//        } else {
//            mainMaxSize = 0;
//            isTable = false;
//        }
//        // CWK2-0134 SI4 修正終了
//        ArrayList tableRows = new ArrayList(mainMaxSize);
//        // CWK2-0134 SI4 修正開始
//        rsvRenrakuInfo = new ContactListResDataBO[mainMaxSize];
//        // CWK2-0134 SI4 修正終了
//
//        // ボーダーサイドです。
//        int cellBorderSide;
//
//        // セルスタイルです。
//        BaseCellStyle cellStyle;
//
//        // 明細行グループです。
//        BaseTableRowGroup rowGroup =
//            new BaseTableRowGroup(TABLE_COLUMN_SIZE[CONTACT_BILL], ROW_GROUP_SIZE, INCREMENT_GAP);
//
//        // データ行です。
//        BaseTableRow tablerow;
//
//        // データ取得変数です。
//        int dataflag = 0;
//
//        // CSV用Listを宣言します。
//        ArrayList csvCsvList = new ArrayList();
//        ArrayList keepCsvList = new ArrayList();
//
//        // CSV用Listを初期化します。
//        csvList.clear();
//        csvCsvList.add(FUNCTION_NAME);
//        csvList.add(csvCsvList);
//        csvCsvList = new ArrayList();
//
//        // メールアドレステキストフィールド非活性にします。
//        mailTextField.setEnabled(false);
//
//        // カラム部分をCSVに登録します。
//        for (int i = 1; i < TABLE_COLUMN_HEADER[CONTACT_BILL][0].length; i++) {
//            csvCsvList.add(TABLE_COLUMN_HEADER[CONTACT_BILL][0][i]);
//        }
//        csvList.add(csvCsvList);
//        csvCsvList = new ArrayList();
//
//        // CWK2-0134 SI4 修正開始
////        for (int i = 0; i < contactBo.getBillResultCount() * ROW_GROUP_SIZE; i++) {
//        for (int i = 0; i < mainMaxSize * ROW_GROUP_SIZE; i++) {
//        // CWK2-0134 SI4 修正終了
//
//            // CWK2-0134 SI4 修正開始
////            // データリストからHashMapを取得します。
////            final HashMap billMap = (HashMap)billList.get(dataflag);
//            // レスポンス情報から連絡先情報を取得します。(3行1まとまりの情報のため)
//            int infoCnt = i / ROW_GROUP_SIZE;
//            final ContactListResDataBO renrakuInfo = renrakuRes.getContactListResDataBO()[infoCnt];
//            // CWK2-0134 SI4 修正終了
//
//            // カラム数を指定して、行のインスタンスを作成します。
//            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE[CONTACT_BILL]);
//            tablerow.setHeight(TABLE_HIGH);
//
//            for (int j = 0; j < TABLE_COLUMN_SIZE[CONTACT_BILL]; j++) {
//                // データをセット
//                if (j == 0 && rowGroup.getGroupRowCount() == 0) {
//                    // １列目かつ行グループの１番目の行だった場合チェックボックスを配置します。
//
//                    // チェックボックスを作成します。
//                    final BaseCheckBox checkBox = new BaseCheckBox();
//                    // チェックボックスを非選択状態に設定します。
//                    checkBox.setSelected(false);
//                    // チェックボックスを透明化に設定します。
//                    checkBox.setOpaque(false);
//                    // サイズを設定します。
//                    checkBox.setSize(20, 15);
//                    // iをfinalにします。
//                    final int finI = infoCnt;
//                    // チェックボックスにアクションを追加します。
//                    checkBox.addActionListener(new ActionListener() {
//                        public void actionPerformed(ActionEvent e) {
//                            //チェック有無判断をします。
//                            if (checkBox.isSelected()) {
//                                checkCount++;
//                                // CWK2-0134 SI4 修正開始
////                                //削除契機値をインクリメントします。
////                                delete++;
////                                //エリアを格納します。
////                                billTelArea = (String)billMap.get(ContactListGetBO.SITEN_NM);
////                                //県域を格納します。
////                                billTelEigyo = (String)billMap.get(ContactListGetBO.EIGYO_NM);
////                                //サービスセンタを格納します。
////                                billTelSc = (String)billMap.get(ContactListGetBO.SC_NM);
////                                //ビルを格納します。
////                                billTelBill = (String)billMap.get(ContactListGetBO.BILL_NM);
////                                //打ち合わせ番号を格納します。
////                                billTelUTel = (String)billMap.get(ContactListGetBO.EXT_TEL);
////                                //自ビル番号を格納します。
////                                billTelJTel = (String)billMap.get(ContactListGetBO.RENRAKU_TEL1);
////                                //他ビル番号を格納します。
////                                billTelTTel = (String)billMap.get(ContactListGetBO.RENRAKU_TEL2);
////                                //連絡先IDを格納します。
////                                billTelRenId = (String)billMap.get(ContactListGetBO.RENRAKU_KEY);
//                                rsvRenrakuInfo[finI] = renrakuInfo;
//                                // CWK2-0134 SI4 修正終了
//
//                            } else {
//                                // CWK2-0134 SI4 修正開始
////                                //削除契機値をデクリメントします。
////                                delete--;
////                                if (delete == 0) {
////                                    billTelArea = null;
////                                    billTelEigyo = null;
////                                    billTelSc = null;
////                                    billTelBill = null;
////                                    billTelUTel = null;
////                                    billTelJTel = null;
////                                    billTelTTel = null;
////                                    billTelRenId = null;
////                                }
//                                rsvRenrakuInfo[finI] = null;
//                                // CWK2-0134 SI4 修正終了
//
//                                //非選択の場合です。
//                                checkCount--;
//
//                            }
//                            //ボタン制御を行います。
//                            // CWK2-0134 SI4 修正開始
////                            buttonController();
//                            ctrlProperty();
//                            // CWK2-0134 SI4 修正修正
//
//                        }
//                    });
//
//                    // パネルをアイテムに設置します。
//                    tablerow.setValueAt(checkBox, j);
//
//                } else {
//                    // データをセルにセットします。
//                    // エリアをセットします。
//                    if (j == 1 && rowGroup.getGroupRowCount() == 0) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(billMap.get(ContactListGetBO.SITEN_NM), j);
//                        tablerow.setValueAt(SComFomatter.n2FullDisp(
//                                convertDispValue(renrakuInfo.getSitenCd(),
//                                                 renrakuInfo.getSitenCdEx(),
//                                                 renrakuInfo.getSitenNm(),
//                                                 FULL_QUESTION, 5)), j);
//                        // CWK2-0134 SI4 修正終了
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)billMap.get(ContactListGetBO.SITEN_NM), 5, FULL_QUESTION);
//                            renrakuInfo.getSitenNm();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            // CSV用です。
//                            keepCsvList.add(strWork);
//                        } else {
//                            // CSV出力時のデータ無しを設定します。
//                            keepCsvList.add(NO_DATA);
//                        }
//                    // 県域をセットします。
//                    } else if (j == 2 && rowGroup.getGroupRowCount() == 0) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(billMap.get(ContactListGetBO.EIGYO_NM), j);
//                        tablerow.setValueAt(SComFomatter.n2FullDisp(
//                                convertDispValue(renrakuInfo.getEigyoCd(),
//                                                 renrakuInfo.getEigyoCdEx(),
//                                                 renrakuInfo.getEigyoNm(),
//                                                 FULL_QUESTION, 5)), j);
//                        // CWK2-0134 SI4 修正終了
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)billMap.get(ContactListGetBO.EIGYO_NM), 5, FULL_QUESTION);
//                            renrakuInfo.getEigyoNm();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            // CSV用です。
//                            keepCsvList.add(strWork);
//                        } else {
//                            // CSV出力時のデータ無しを設定します。
//                            keepCsvList.add(NO_DATA);
//                        }
//                    // サービスセンタをセットします。
//                    } else if (j == 3 && rowGroup.getGroupRowCount() == 0) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(billMap.get(ContactListGetBO.SC_NM), j);
//                        tablerow.setValueAt(SComFomatter.n2FullDisp(
//                                convertDispValue(renrakuInfo.getScCd(),
//                                                 renrakuInfo.getScCdEx(),
//                                                 renrakuInfo.getScNm(),
//                                                 FULL_QUESTION, 10)), j);
//                        // CWK2-0134 SI4 修正終了
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)billMap.get(ContactListGetBO.SC_NM), 10, FULL_QUESTION);
//                            renrakuInfo.getScNm();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            // CSV用変数に追加します。
//                            keepCsvList.add(strWork);
//                        } else {
//                            // CSV出力時のデータ無しを設定します。
//                            keepCsvList.add(NO_DATA);
//                        }
//                    // ビルをセットします。
//                    } else if (j == 4 && rowGroup.getGroupRowCount() == 0) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(billMap.get(ContactListGetBO.BILL_NM), j);
//                        tablerow.setValueAt(convertToFullHyphen(renrakuInfo.getBillNm()), j);
//                        // CWK2-0134 SI4 修正終了
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)billMap.get(ContactListGetBO.BILL_NM), 12, FULL_QUESTION);
//                            renrakuInfo.getBillNm();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            // CSV用変数に追加します。
//                            keepCsvList.add(strWork);
//                        } else {
//                            // CSV出力時のデータ無しを設定します。
//                            keepCsvList.add(NO_DATA);
//                        }
//                    // 打ち合わせ番号をセットします。
//                    } else if (j == 5 && rowGroup.getGroupRowCount() == 0) {
//                        // CWK2-0134 SI4 修正開始
////                        tablerow.setValueAt(billMap.get(ContactListGetBO.EXT_TEL), j);
//                        tablerow.setValueAt(renrakuInfo.getExtTel(), j);
//                        // CWK2-0134 SI4 修正終了
//                        String strWork =
//                            // CWK2-0134 SI4 修正開始
////                            convNoDataFormat((String)billMap.get(ContactListGetBO.EXT_TEL), 17, HALF_QUESTION);
//                            renrakuInfo.getExtTel();
//                            // CWK2-0134 SI4 修正終了
//                        if (strWork != null && strWork.length() > 0) {
//                            // CSV用変数に追加します。
//                            keepCsvList.add(strWork);
//                        } else {
//                            // CSV出力時のデータ無しを設定します。
//                            keepCsvList.add(NO_DATA);
//                        }
//                    // CWK2-0105 FC 修正開始
//                    // 自ビル番号をセットします。
////                    } else if (j == 6 && rowGroup.getGroupRowCount() == 0) {
////                        // CWK2-0134 SI4 修正開始
//////                        tablerow.setValueAt(billMap.get(ContactListGetBO.RENRAKU_TEL1), j);
////                        tablerow.setValueAt(renrakuInfo.getRenrakuTel1(), j);
////                        // CWK2-0134 SI4 修正終了
////                        String strWork =
////                            // CWK2-0134 SI4 修正開始
//////                            convNoDataFormat((String)billMap.get(ContactListGetBO.RENRAKU_TEL1), 17, HALF_QUESTION);
////                            renrakuInfo.getRenrakuTel1();
////                            // CWK2-0134 SI4 修正終了
////                        if (strWork != null && strWork.length() > 0) {
////                            // CSV用変数に追加します。
////                            keepCsvList.add(strWork);
////                        } else {
////                            // CSV出力時のデータ無しを設定します。
////                            keepCsvList.add(NO_DATA);
////                        }
////                    // 他ビル番号をセットします。
////                    } else if (j == 7 && rowGroup.getGroupRowCount() == 0) {
////                        // CWK2-0134 SI4 修正開始
//////                        tablerow.setValueAt(billMap.get(ContactListGetBO.RENRAKU_TEL2), j);
////                        tablerow.setValueAt(renrakuInfo.getRenrakuTel2(), j);
////                        // CWK2-0134 SI4 修正終了
////                        String strWork =
////                            // CWK2-0134 SI4 修正開始
//////                            convNoDataFormat((String)billMap.get(ContactListGetBO.RENRAKU_TEL2), 17, HALF_QUESTION);
////                            renrakuInfo.getRenrakuTel2();
////                            // CWK2-0134 SI4 修正終了
////                        if (strWork != null && strWork.length() > 0) {
////                            // CSV用変数に追加します。
////                            keepCsvList.add(strWork);
////                        } else {
////                            // CSV出力時のデータ無しを設定します。
////                            keepCsvList.add(NO_DATA);
////                        }
////                    // 記事をセットします。
////                    } else if (j == 8 && rowGroup.getGroupRowCount() == 0) {
////                        // CWK2-0134 SI4 修正開始
//////                        tablerow.setValueAt(billMap.get(ContactListGetBO.KIJI), j);
////                        tablerow.setValueAt(renrakuInfo.getKiji(), j);
////                        // CWK2-0134 SI4 修正終了
////                        String strWork =
////                            // CWK2-0134 SI4 修正開始
//////                            convNoDataFormat((String)billMap.get(ContactListGetBO.KIJI), 15, FULL_QUESTION);
////                            renrakuInfo.getKiji();
////                            // CWK2-0134 SI4 修正終了
////                        if (strWork != null && strWork.length() > 0) {
////                            //CSV用変数に追加します。
////                            keepCsvList.add(strWork);
////                        } else {
////                            //CSV出力時のデータ無しを設定します。
////                            keepCsvList.add(NO_DATA);
////                        }
////                    }
//                    // 記事をセットします。
//                    // CWK2-0105 FC 修正開始
////                    } else if (j == 6 && rowGroup.getGroupRowCount() == 0) {
//                    } else if (j == 6) {
//                    // CWK2-0105 FC 修正終了
//                        String strWork =
//                            renrakuInfo.getKiji();
//                        if (strWork != null && strWork.length() > 0) {
//                            String[] kiji = StringSplitter.split(renrakuInfo.getKiji(), 20, "\n\r");
//
//                            if (kiji.length - 1 >= rowGroup.getGroupRowCount()) {
//                                tablerow.setValueAt(kiji[rowGroup.getGroupRowCount()], j);
//                            }
//
//                            if (rowGroup.getGroupRowCount() == 0) {
//                                // CSV用変数に追加します。
//                                keepCsvList.add(renrakuInfo.getKiji());
//                            }
//                        } else {
//                            if (rowGroup.getGroupRowCount() == 0) {
//                                tablerow.setValueAt(EMPTY_STRING, j);
//                                // CSV出力時のデータ無しを設定します。
//                                keepCsvList.add(NO_DATA);
//                            }
//                        }
//                    // 電力室電話番号(自ビル収容)をセットします。
//                    } else if (j == 7 && rowGroup.getGroupRowCount() == 0) {
//                      tablerow.setValueAt(renrakuInfo.getRenrakuTel1(), j);
//                      String strWork =
//                          renrakuInfo.getRenrakuTel1();
//                      if (strWork != null && strWork.length() > 0) {
//                          // CSV用変数に追加します。
//                          keepCsvList.add(strWork);
//                      } else {
//                          // CSV出力時のデータ無しを設定します。
//                          keepCsvList.add(NO_DATA);
//                      }
//                    // 電力室電話番号(他ビル収容)をセットします。
//                    } else if (j == 8 && rowGroup.getGroupRowCount() == 0) {
//                      tablerow.setValueAt(renrakuInfo.getRenrakuTel2(), j);
//                      String strWork =
//                          renrakuInfo.getRenrakuTel2();
//                      if (strWork != null && strWork.length() > 0) {
//                          // CSV用変数に追加します。
//                          keepCsvList.add(strWork);
//                      } else {
//                          // CSV出力時のデータ無しを設定します。
//                          keepCsvList.add(NO_DATA);
//                      }
//                    }
//                }
//
//                // セルスタイルを作成し以下設定します。
//                cellStyle = new BaseCellStyle();
//
//                // カラムのボーダー設定変数
//                cellBorderSide = 0;
//
//                // 左右のボーダー有りに設定します。
//                cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_LEFT
//                                | JCTableEnum.BORDERSIDE_RIGHT;
//
//                if (rowGroup.getGroupRowCount() == 0) {
//                    // グループ内の最初の行なら上ボーダー有りに設定します。
//                    cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_TOP;
//
//                } else if (rowGroup.getGroupRowCount() == 2) {
//                    // グループ内の最後の行なら下ボーダー有りに設定します。
//                    cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_BOTTOM;
//                }
//
//                // ボーダーサイド設定します。
//                cellStyle.setCellBorderSides(cellBorderSide);
//
//                // セルの編集可不可設定します。
//                if (j == 0 && rowGroup.getGroupRowCount() == 1) {
//                    // チェックボックスの場合はセルの編集を可能にします。
//                    cellStyle.setEditable(true);
//
//                } else {
//                    // チェックボックス以外の場合はセルの編集を不可にします。
//                    cellStyle.setEditable(false);
//                }
//
//                // セル内のレイアウトを設定します。
//                cellStyle.setVerticalAlignment(BaseLabel.LEFT);
//
//                // 垂直位置を中央に設定します。
//                cellStyle.setVerticalAlignment(BaseLabel.CENTER);
//
//                // 水平位置の指定です。
//                if (j == 0) {
//                    // 水平位置を中央揃えに設定します。
//                    cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
//
//                } else {
//                    // その他は左揃えに設定します。
//                    cellStyle.setHorizontalAlignment(BaseLabel.LEFT);
//                }
//
//                // スタイルをセットします。
//                tablerow.setCellStyleAt(cellStyle, j);
//            }
//
//            rowGroup.addTableRow(tablerow);
//
//            if (rowGroup.getGroupRowCount() == ROW_GROUP_SIZE) {
//                // 連絡先以外を追加格納します。
//                csvCsvList.addAll(keepCsvList);
//                // CSVを追加します。
//                csvList.add(csvCsvList);
//                csvCsvList = new ArrayList();
//                keepCsvList = new ArrayList();
//
//                // テーブルに追加します。
//                tableRows.add(rowGroup);
//
//                // 明細行グループを初期化します。
//                rowGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE[CONTACT_BILL], ROW_GROUP_SIZE, INCREMENT_GAP);
//
//                // グループした契機にデータ取得位置をずらします。
//                dataflag = dataflag + 1;
//            }
//        }
//        // テーブルに追加します。
//        tableRows.add(rowGroup);
//
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // 行グループを返却します。
      // return tableRows;
      return null;
    }

    /**
     * <p>[概 要] テーブルの明細行を初期化します。</p>
     * <p>[詳 細] テーブルデータの初期化、結合の解除を行います。</p>
     * <p>[備 考] 再表示契機で行います。</p>
     * <p>        CWK2-0019 MA対応により追加。</p>
     * @param target テーブル
     */
    private void reInitialize(BaseTable target) {
      // IV-V1-2-1 削除開始
//        // テーブルデータを初期化します。
//        target.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//        target.removeAllData();
//
//        // 結合を外します。
//        // 明細部の結合です。
//        int startRow = 0;
//        // ヘッダの行数だけスタート行数に加えます。
//        startRow = TABLE_COLUMN_HEADER[0].length;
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
//
//            }
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 検索表示ボタン押下時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void searchDisplay() {
      // IV-V1-2-1 削除開始
//        // 検索中フラグをtrueにします。
//        searchFlg = true;
//
//        // ファイル出力ボタンを押下不可能にします。
//        fileOutButton.setEnabled(false);
//
//        // CWK2-0134 SI4 修正開始
////        if (contactBo == null) {
////            // リクエストレスポンスBOのインスタンスです。
////            contactBo = new ContactListGetBO();
////        } else {
////            // 新しくリクエストレスポンスBOを作ります。
////            contactBo = null;
////            contactBo = new ContactListGetBO();
////        }
//        if (renrakuReq == null) {
//            // リクエストレスポンスBOのインスタンスです。
//            renrakuReq = new ContactListReqBO();
//        } else {
//            // 新しくリクエストレスポンスBOを作ります。
//            renrakuReq = null;
//            renrakuReq = new ContactListReqBO();
//        }
//        // CWK2-0134 SI4 修正終了
//
//        // CWK2-0134 SI4 削除開始
////        boolean chek1 = false;
////        boolean chek2 = false;
//        // CWK2-0134 SI4 削除終了
//
//        if (searchType == COMBO_SEARCH) {
//            // コンボボックスの情報をBOに格納します。
//            // エリア情報です。
//            if (areaComboBox.isEnabled()) {
//                BaseComboBoxItem siten = (BaseComboBoxItem)areaComboBox.getSelectedItem();
//                if (siten != null && !siten.toString().equals("")) {
//                    int sitenCd = Integer.parseInt(areaComboBox.getSelectedCode());
//                    // CWK2-0134 SI4 修正開始
////                    contactBo.setSitenCd(sitenCd);
//                    renrakuReq.setSitenCd(sitenCd);
//                    // CWK2-0134 SI4 修正終了
//                }
//            }
//            // 県域情報です。
//            if (kenikiComboBox.isEnabled()) {
//                BaseComboBoxItem eigyo = (BaseComboBoxItem)kenikiComboBox.getSelectedItem();
//                if (eigyo != null && !eigyo.toString().equals("")) {
//                    int eigyoCd = Integer.parseInt(kenikiComboBox.getSelectedCode());
//                    // CWK2-0134 SI4 修正開始
////                    contactBo.setEigyoCd(eigyoCd);
//                    renrakuReq.setEigyoCd(eigyoCd);
//                    // CWK2-0134 SI4 修正終了
//                }
//            }
//            // サービスセンタ情報です。
//            if (scComboBox.isEnabled()) {
//                BaseComboBoxItem sc = (BaseComboBoxItem)scComboBox.getSelectedItem();
//                if (sc != null && !sc.toString().equals("")) {
//                    int scCd = Integer.parseInt(scComboBox.getSelectedCode());
//                    // CWK2-0134 SI4 修正開始
////                    contactBo.setScCd(scCd);
//                    renrakuReq.setScCd(scCd);
//                    // CWK2-0134 SI4 修正終了
//                }
//            }
//            // ビル情報です。
//            if (billComboBox.isEnabled()) {
//                BaseComboBoxItem bill = (BaseComboBoxItem)billComboBox.getSelectedItem();
//                if (bill != null && !bill.toString().equals("")) {
//                    String billId = billComboBox.getSelectedCode();
//                    // CWK2-0134 SI4 修正開始
////                    contactBo.setBillId(billId);
//                    renrakuReq.setBillId(billId);
//                    // CWK2-0134 SI4 修正終了
//                }
//            }
//            // フロア情報です。
//            if (floorComboBox.isEnabled()) {
//                BaseComboBoxItem floor = (BaseComboBoxItem)floorComboBox.getSelectedItem();
//                if (floor != null && !floor.toString().equals("")) {
//                    int floorCd = Integer.parseInt(floorComboBox.getSelectedCode());
//                    // CWK2-0134 SI4 修正開始
////                    contactBo.setFloor(floorCd);
//                    renrakuReq.setFloorCd(floorCd);
////                    chek1 = true;
//                    // CWK2-0134 SI4 修正終了
//                }
//            }
//            // 設備情報です。
//            if (setubiGoukiComboBox.isEnabled()) {
//                BaseComboBoxItem setubi = (BaseComboBoxItem)setubiGoukiComboBox.getSelectedItem();
//                if (setubi != null && !setubi.toString().equals("")) {
//                    String setubiId = setubiGoukiComboBox.getSelectedCode();
//                    // CWK2-0134 SI4 修正開始
////                    contactBo.setSetubiId(setubiId);
//                    renrakuReq.setSotiId(setubiId);
////                } else {
////                    chek2 = true;
//                    // CWK2-0134 SI4 修正終了
//                }
//            }
//
//            // CWK2-0134 SI4 削除開始
//            // NTT、お客様、電力会社、調達先、その他の場合で設備フロアが選択されていて設備号器が選択されていない場合です。
////            if (comboRenrakuKbn == SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION
////                                      || comboRenrakuKbn == SophiaRenrakuKbnCdConstants.CUSTOMER
////                                      || comboRenrakuKbn == SophiaRenrakuKbnCdConstants.EPC
////                                      || comboRenrakuKbn == SophiaRenrakuKbnCdConstants.SUPPLIER
////                                      || comboRenrakuKbn == SophiaRenrakuKbnCdConstants.OTHER) {
////                if (chek1 && chek2) {
////                    // BOから設備リストを取り出します。
////                    ArrayList setubiList = (ArrayList)contactKeyBo.getSetubiGoukiCntResultList();
////                    ArrayList setubiIdList = new ArrayList();
////
////                    for (int i = 0; i < setubiList.size(); i++) {
////                        Map setubiMap = (Map)setubiList.get(i);
////                        String setubiId = setubiMap.get(ContactListKeyGetBO.SOTI_ID).toString();
////                        setubiIdList.add(setubiId);
////                    }
////                    // BOに設備IDリストをセットします。
////                    contactBo.setSetubiIdList(setubiIdList);
////                }
////            }
//            // CWK2-0134 SI4 削除終了
//        } else {
//            // 連絡先名称をセットします。
//            // CWK2-0134 SI4 修正開始
////            contactBo.setRenrakuName(renrakuNmTextField.getText());
//            renrakuReq.setRenrakuNm(renrakuNmTextField.getText());
//            // CWK2-0134 SI4 修正開始
//        }
//
//        // ボタン活性判定変数を初期化します。
//        checkCount = 0;
//        buttonController();
//
//        // 画面間パラメータ格納変数をクリアします。
//        // CWK2-0134 SI4 修正開始
////        // メーカ関連をクリアします。
////        makerTelRenKaisya = null;
////        makerMailRenKaisya = null;
////        makerTelRenBusyo = null;
////        makerMailRenBusyo = null;
////        makerTel = null;
////        makerFax = null;
////        makerMail = null;
////        makerFaxRenKaisya = null;
////        makerFaxRenBusyo = null;
////        makerTelRenId = null;
////        makerMailRenId = null;
////        makerFaxRenId = null;
////        // ビル関連をクリアします。
////        billTelArea = null;
////        billTelEigyo = null;
////        billTelSc = null;
////        billTelBill = null;
////        billTelUTel = null;
////        billTelJTel = null;
////        billTelTTel = null;
////        billTelRenId = null;
////        // お客様（NTT）をクリアします。
////        nttFaxMailRenKaisya = null;
////        nttFaxMailRenBusyo = null;
////        nttFaxMailRenTantousya = null;
////        nttFax = null;
////        nttMail = null;
////        nttMail = null;
////        nttMail = null;
////        nttFaxMailRenId = null;
////        nttRenrakuKbn = null;
////        nttTelRenKaisya = null;
////        nttTelRenBusyo = null;
////        nttRenTantousya = null;
////        nttTelKaisyaH = null;
////        nttTelKaisyaY = null;
////        nttTelKeitai = null;
////        nttTelJitaku = null;
////        nttTelRenId = null;
//        rsvRenrakuInfo = null;
//        // CWK2-0134 SI4 修正終了
//
//        // 可視テーブルです。
//        BaseTable viewTable = null;
//        // 現在表示されているテーブルを取得します。
//        for (int i = 0; i < 3; i++) {
//            if (tableList[i].isVisible()) {
//                viewTable = tableList[i];
//            }
//            if (bufferTableList[i].isVisible()) {
//                viewTable = bufferTableList[i];
//            }
//        }
//        if (viewTable != null) {
//            // 可視テーブルのカラムヘッダー以外の全行を削除
//            viewTable.removeAllData();
//        }
//
//        // 連絡先区分です。
//        keepRenrakuKbn = comboRenrakuKbn;
//        // CWK2-0134 SI4 修正開始
////        contactBo.setRenrakuKbn(keepRenrakuKbn);
////        // 検索タイプです。
////        contactBo.setSearchMhd(searchType);
////        // 初期表示フラグです。
////        contactBo.setInitFlag(false);
//        renrakuReq.setRenrakuKbn(keepRenrakuKbn);
//        // 検索タイプです。
//        renrakuReq.setSrchTyp(searchType);
//        // 初期表示フラグです。
//        renrakuReq.setInitFlg(false);
//        // CWK2-0134 SI4 修正終了
//
//        // 電話番号入力領域・メールアドレス入力領域を有効にする
//        telTextField.setEnabled(true);
//        mailTextField.setEnabled(true);
//
//        // データ取得処理を行います。
//        getInitData2();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ラジオボタンの押下に応じて、検索方法を切り替えます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e チェックされたラジオボタン
     */
    private void changeSearchMode(ItemEvent e) {
      // IV-V1-2-1 削除開始
//        // パネル選択ラジオボタン（上）が選択された場合です。
//        if (e.getItemSelectable() == jyouRadioButton) {
//            if (e.getStateChange() == ItemEvent.SELECTED) {
//                // 検索タイプをコンボ情報値にします。
//                searchType = COMBO_SEARCH;
//
//                // コンボボックスの可否を設定します。
//                areaComboBox.setEnabled(true);
//                setComboEnabled();
//                // クリアボタン・ビル検索ボタンの可否を設定します。
//                buttonTextController();
//
//                //下部パネル内のコンポーネントを無効化します。
//                renrakuNmTextField.setEnabled(false);
//
//                // 連絡先区分が変更されていた場合、処理を行います。
//                if (tmpRenrakuKbn != comboRenrakuKbn) {
//                    // 連絡先区分の変更処理を行います。
//                    renrakuKbnCombChangeActionPerformed();
//                }
//                // クリアします。
//                tmpRenrakuKbn = NullValueConstants.INT_NULL;
//                // 検索ボタン押下制御を行います。
//                searchButtonMonitoring();
//            }
//        } else if (e.getItemSelectable() == geRadioButton) {
//        // パネル選択ラジオボタン（下）が選択された場合です。
//            if (e.getStateChange() == ItemEvent.SELECTED) {
//                // 検索タイプを直接入力値にします。
//                searchType = RENSITEI_SEARCH;
//
//                if (renrakuKbnComboBox.getSelectedCode() == null || renrakuKbnComboBox.getSelectedCode().equals("")) {
//                    tmpRenrakuKbn = NullValueConstants.INT_NULL;
//                } else {
//                    // 現在選択中の連絡先区分を設定します。
//                    tmpRenrakuKbn = Integer.parseInt(renrakuKbnComboBox.getSelectedCode());
//                }
//
//                // 下部パネル内のコンポーネントを有効化します。
//                areaComboBox.setEnabled(false);
//                billComboBox.setEnabled(false);
//                scComboBox.setEnabled(false);
//                kenikiComboBox.setEnabled(false);
//                floorComboBox.setEnabled(false);
//                setubiGoukiComboBox.setEnabled(false);
//                clearButton.setEnabled(false);
//                searchBillButton.setEnabled(false);
//
//                // 上部パネル内のコンポーネントを無効化します。
//                renrakuNmTextField.setEnabled(true);
//
//                // 検索ボタン押下制御を行います。
//                // CWK2-0038 MA 修正開始
////                searchButtonMonitoring();
//                if (tmpRenrakuKbn == NullValueConstants.INT_NULL) {
//                    searchButton.setEnabled(false);
//                } else {
//                    searchButton.setEnabled(true);
//                }
//                // CWK2-0038 MA 修正終了
//            }
//        }
      // IV-V1-2-1 削除終了
    }

   /**
    * <p>[概 要] 電話番号に直接入力が行われた場合のボタン制御を行います。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
    private void directEntryTel() {
      // IV-V1-2-1 削除開始
//        if (telTextField.getText().length() > 0) {
//            // 電話ボタンを有効化します。
//            telButton.setEnabled(true);
//            if (SophiaRenrakuKbnCdConstants.BILL != comboRenrakuKbn) {
//                // ＦＡＸボタンを有効化します。
//                faxButton.setEnabled(true);
//            } else {
//                // ＦＡＸボタンを有効化します。
//                faxButton.setEnabled(false);
//            }
//        } else {
//            if (checkCount == 1) {
//                // 電話ボタンを有効化します。
//                telButton.setEnabled(true);
//                // 連絡先区分がビル以外の時、有効化にします。
//                if (SophiaRenrakuKbnCdConstants.BILL != comboRenrakuKbn) {
//                    // ＦＡＸボタンを有効化します。
//                    faxButton.setEnabled(true);
//                } else {
//                    // ＦＡＸボタンを無効化します。
//                    faxButton.setEnabled(false);
//                }
//            } else if (checkCount >= 1) {
//                // 電話ボタンを無効化します。
//                telButton.setEnabled(false);
//                // 連絡先区分がビル以外の時、有効化にします。
//                if (SophiaRenrakuKbnCdConstants.BILL != comboRenrakuKbn) {
//                    // ＦＡＸボタンを有効化します。
//                    faxButton.setEnabled(true);
//                } else {
//                    // ＦＡＸボタンを無効化します。
//                    faxButton.setEnabled(false);
//                }
//            } else {
//                // 電話ボタンを無効化します。
//                telButton.setEnabled(false);
//                // ＦＡＸボタンを無効化します。
//                faxButton.setEnabled(false);
//            }
//        }
      // IV-V1-2-1 削除終了
    }

   /**
    * <p>[概 要] メールアドレスに直接入力が行われた場合のボタン制御を行います。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
    private void directEntryMail() {
      // IV-V1-2-1 削除開始
//        if (mailTextField.getText().length() > 0) {
//            // メールボタンを有効化します。
//            mailButton.setEnabled(true);
//
//        } else {
//            if (checkCount == 1) {
//                // メールボタンを有効化します。
//                mailButton.setEnabled(true);
//            } else if (checkCount >= 1) {
//                // メールボタンを有効化します。
//                mailButton.setEnabled(true);
//            } else {
//                // メールボタンを無効化します。
//                mailButton.setEnabled(false);
//            }
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ボタンの有効・無効の制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void buttonController() {
      // IV-V1-2-1 削除開始
//        if (checkCount == 1) {
//            // 電話ボタンを有効化します。
//            telButton.setEnabled(true);
//            // ＦＡＸボタンを有効化します。
//            faxButton.setEnabled(true);
//            // メールボタンを有効化します。
//            mailButton.setEnabled(true);
//        } else if (checkCount > 1) {
//            // メールボタンを有効化します。
//            mailButton.setEnabled(true);
//            if (telTextField.isEnabled()) {
//                // 複数チェックされていても電話テキストに入力があれば活性化します。
//                if (telTextField.getText().length() > 0) {
//                    // 電話ボタンを有効化します。
//                    telButton.setEnabled(true);
//                } else {
//                    // 電話ボタンを無効化します。
//                    telButton.setEnabled(false);
//                }
//            } else {
//                // 電話ボタンを無効化します。
//                telButton.setEnabled(false);
//            }
//            // ＦＡＸボタンを有効化します。
//            faxButton.setEnabled(true);
//        } else {
//            if (telTextField.getText().length() > 0) {
//                // 電話ボタンを有効化します。
//                telButton.setEnabled(true);
//                // ＦＡＸボタンを有効化します。
//                faxButton.setEnabled(true);
//            } else {
//                // 電話ボタンを無効化します。
//                telButton.setEnabled(false);
//                // ＦＡＸボタンを無効化します。
//                faxButton.setEnabled(false);
//            }
//            if (mailTextField.getText().length() > 0  && mailTextField.isEnabled()) {
//                // メールボタンを有効化します。
//                mailButton.setEnabled(true);
//            } else {
//                // メールボタンを無効化します。
//                mailButton.setEnabled(false);
//            }
//        }
//        // 連絡先がビルの場合
//        billSetEnabledChek();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ボタンの有効・無効の制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void buttonTextController() {
      // IV-V1-2-1 削除開始
//        if (!isCombo(renrakuKbnComboBox)) {
//
//            // ビル検索ボタン・クリアボタンを無効にする。
//            searchBillButton.setEnabled(false);
//            clearButton.setEnabled(false);
//
//            // 電話番号・メールアドレス入力欄を無効にする。
//            telTextField.setEnabled(false);
//            mailTextField.setEnabled(false);
//
//        } else {
//
//            // ビル検索ボタン・クリアボタンを無効にする。
//            searchBillButton.setEnabled(true);
//            clearButton.setEnabled(true);
//
//            // 電話番号・メールアドレス入力欄を有効にする。
//            telTextField.setEnabled(true);
//            if (Integer.parseInt(renrakuKbnComboBox.getSelectedCode()) == SophiaRenrakuKbnCdConstants.BILL) {
//                mailTextField.setEnabled(false);
//            } else {
//                mailTextField.setEnabled(true);
//            }
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブルヘッダ行のセル編集をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kubn 連絡先区分
     */
    private void spannedRangeTableListHeader(int kubn) {
      // IV-V1-2-1 削除開始
//        // テーブルのカラムヘッダーのスパン(マージ)を設定します。
//        if (kubn == CONTACT_MAKER) {
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 0, 1, 0));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 1, 1, 1));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 2, 1, 2));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 3, 1, 3));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 4, 1, 4));
//        } else if (kubn == CONTACT_NTTF) {
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 0, 1, 0));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 1, 1, 1));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 2, 1, 2));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 3, 1, 3));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 4, 1, 4));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 5, 1, 5));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 6, 1, 6));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 7, 1, 7));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 8, 1, 8));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 9, 1, 9));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 10, 1, 10));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 11, 1, 11));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 12, 1, 12));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 13, 1, 13));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 14, 1, 14));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 15, 1, 15));
//        } else if (kubn == CONTACT_BILL) {
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 0, 1, 0));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 1, 1, 1));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 2, 1, 2));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 3, 1, 3));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 4, 1, 4));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 5, 1, 5));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 6, 1, 6));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 7, 1, 7));
//            tableList[kubn].addSpannedRange(new JCCellRange(0, 8, 1, 8));
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] バッファテーブルヘッダ行のセル編集をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kubn 連絡先区分
     */
    private void spannedRangeBufferTableListHeader(int kubn) {
      // IV-V1-2-1 削除開始
//        // テーブルのカラムヘッダーのスパン(マージ)を設定します。
//        if (kubn == CONTACT_MAKER) {
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 0, 1, 0));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 1, 1, 1));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 2, 1, 2));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 3, 1, 3));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 4, 1, 4));
//        } else if (kubn == CONTACT_NTTF) {
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 0, 1, 0));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 1, 1, 1));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 2, 1, 2));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 3, 1, 3));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 4, 1, 4));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 5, 1, 5));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 6, 1, 6));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 7, 1, 7));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 8, 1, 8));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 9, 1, 9));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 10, 1, 10));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 11, 1, 11));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 12, 1, 12));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 13, 1, 13));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 14, 1, 14));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 15, 1, 15));
//        } else if (kubn == CONTACT_BILL) {
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 0, 1, 0));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 1, 1, 1));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 2, 1, 2));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 3, 1, 3));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 4, 1, 4));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 5, 1, 5));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 6, 1, 6));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 7, 1, 7));
//            bufferTableList[kubn].addSpannedRange(new JCCellRange(0, 8, 1, 8));
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 連絡先区分がビルの場合メール処理を行えないようにします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void billSetEnabledChek() {
      // IV-V1-2-1 削除開始
//        if (comboRenrakuKbn != NullValueConstants.INT_NULL) {
//            // ビルの場合はメールボタン、テキストフィールド非活性にします。
//            if (Integer.parseInt(renrakuKbnComboBox.getSelectedCode()) == SophiaRenrakuKbnCdConstants.BILL) {
//                // CWK2-0134 SI4 削除開始
////                // メールボタンを非活性にします。
////                mailButton.setEnabled(false);
////                // FAXボタンを非活性にします。
////                faxButton.setEnabled(false);
//                // CWK2-0134 SI4 削除終了
//
//                if (checkCount > 0) {
//                    // 電話番号・メールアドレステキストフィールド非活性にします。
//                    telTextField.setEnabled(false);
//                    mailTextField.setEnabled(false);
//                    // CWK2-0134 SI4 修正開始
//                    // スプレッドシート選択用連絡先区分
//                    int wkSpreadRenrakuKbn = NullValueConstants.INT_NULL;
//                    if (rsvRenrakuInfo != null) {
//                        for (int i = 0; i < rsvRenrakuInfo.length; i++) {
//                            if (rsvRenrakuInfo[i] != null) {
//                                wkSpreadRenrakuKbn = rsvRenrakuInfo[i].getRenrakuKbn();
//                                break;
//                            }
//                        }
//                    }
//                    if (SophiaRenrakuKbnCdConstants.BILL == wkSpreadRenrakuKbn) {
//                        // メールボタンを非活性にします。
//                        mailButton.setEnabled(false);
//                        // FAXボタンを非活性にします。
//                        faxButton.setEnabled(false);
//                    } else {
//                        // メールボタンを非活性にします。
//                        mailButton.setEnabled(true);
//                        // FAXボタンを非活性にします。
//                        faxButton.setEnabled(true);
//                    }
//                } else {
//                    // 電話番号は活性・メールアドレスは非活性にします。
//                    telTextField.setEnabled(true);
//                    mailTextField.setEnabled(false);
//                    // メールボタンを非活性にします。
//                    mailButton.setEnabled(false);
//                    // FAXボタンを非活性にします。
//                    faxButton.setEnabled(false);
//                }
//            } else {
//                if (checkCount > 0) {
//                    // スプレッドシート選択用連絡先区分
//                    int wkSpreadRenrakuKbn = NullValueConstants.INT_NULL;
//                    if (rsvRenrakuInfo != null) {
//                        for (int i = 0; i < rsvRenrakuInfo.length; i++) {
//                            if (rsvRenrakuInfo[i] != null) {
//                                wkSpreadRenrakuKbn = rsvRenrakuInfo[i].getRenrakuKbn();
//                                break;
//                            }
//                        }
//                    }
//                    if (SophiaRenrakuKbnCdConstants.BILL == wkSpreadRenrakuKbn) {
//                        // メールボタンを非活性にします。
//                        mailButton.setEnabled(false);
//                        // FAXボタンを非活性にします。
//                        faxButton.setEnabled(false);
//                    } else {
//                        // メールボタンを非活性にします。
//                        mailButton.setEnabled(true);
//                        // FAXボタンを非活性にします。
//                        faxButton.setEnabled(true);
//                    }
////                    // メールボタンを活性にします。
////                    mailButton.setEnabled(true);
////                    // FAXボタンを活性にします。
////                    faxButton.setEnabled(true);
//                    // CWK2-0134 SI4 修正終了
//                    // CWK2-0134 SI4 修正開始
//                    // 電話番号・メールアドレステキストフィールド非活性にします。
//                    telTextField.setEnabled(false);
//                    mailTextField.setEnabled(false);
//                } else {
//                    if ((mailTextField.getText() != null && !mailTextField.getText().equals(""))) {
//                        // メールボタンを活性にします。
//                        mailButton.setEnabled(true);
//                    }
//                    if ((telTextField.getText() != null && !telTextField.getText().equals(""))) {
//                        // FAXボタンを活性にします。
//                        faxButton.setEnabled(true);
//                    }
//                    telTextField.setEnabled(true);
//                    mailTextField.setEnabled(true);
//                }
//
////                } else if ((mailTextField.getText() != null && !mailTextField.getText().equals(""))) {
////                    // メールボタンを活性にします。
////                    mailButton.setEnabled(true);
////                } else if ((telTextField.getText() != null && !telTextField.getText().equals(""))) {
////                    // FAXボタンを活性にします。
////                    faxButton.setEnabled(true);
////                }
////                if (checkCount > 0) {
////                    // 電話番号・メールアドレステキストフィールド非活性にします。
////                    telTextField.setEnabled(false);
////                    mailTextField.setEnabled(false);
////                } else {
////                    // 電話番号・メールアドレステキストフィールド活性にします。
////                    telTextField.setEnabled(true);
////                    mailTextField.setEnabled(true);
////                }
//                // CWK2-0134 SI4 修正終了
//            }
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 電話番号チェックします。</p>
     * <p>[詳 細] 半角数字、全角数字のチェックが可能です。</p>
     * <p>[備 考] 文字列が数値ならばtrueを返します。</p>
     * @param str チェック対象文字列
     * @return チェック結果
     */
    private boolean chkTelNumberValidation(String str) {
      // IV-V1-2-1 削除開始
//        // CWK2-0155 PT2 修正開始
////        // 前後の空白を削除したものをチェック対象とする
////        String trimStr = StringUtil.ltrim(StringUtil.rtrim(str));
//
//        // トリムチェックは行わず、入力された文字列そのものでチェックを行う。
//        String trimStr = str;
//        // CWK2-0155 PT2 修正終了
//
//        // CWK2-0155 PT2 削除開始
//        // トリムしないため、空文字であればボタンは活性化しないのでチェックの必要なし
////        if (trimStr == null || trimStr.equals("")) {
////            // 入力した文字列が空だった場合はチェックなし
////            return true;
////        }
//        // CWK2-0155 PT2 削除終了
//
//        if (!chkSpacePosition(trimStr)) {
//            // 番号の途中にスペースが入っていた場合はエラー
//            return false;
//        }
//
//        if (!chkHyphenPosition(trimStr)) {
//            // 文字列の先頭と末尾にハイフンがある場合エラー
//            return false;
//        }
//
//        if (!(trimStr.indexOf("--") == -1)) {
//            // 連続したハイフンがある場合エラー
//            return false;
//        }
//
//        if (!chkInvalidString(trimStr)) {
//            // 電話番号として妥当でない文字列がはいている場合はエラー
//            return false;
//        }
      // IV-V1-2-1 削除終了
      
      // 全てのチェックで正常だった場合はtrue
      return true;
    }

    /**
     * <p>[概 要] 文字列にスペースが含まれているかどうかをチェックします。</p>
     * <p>[詳 細] 文字列にスペースが含まれている場合はfalseを返します。
     * 文字列の前後のスペースは判定対象としません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value チェック対象文字列
     * @return チェック結果
     */
    private boolean chkSpacePosition(String value) {
      // IV-V1-2-1 削除開始
//        if (value == null || value.equals("")) {
//
//            return true;
//        }
//
//        // CWK2-0155 修正開始
////        // 前後の空白を削除
////        String trimStr = StringUtil.ltrim(StringUtil.rtrim(value));
//        // 入力文字列そのものを比較対象とする。
//        String trimStr = value;
//
//        // 全角の空白を除きます。
//        String tmp = trimStr.replaceAll("　", "");
//        // 半角の空白を除きます。
//        tmp = tmp.replaceAll(" ", "");
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return tmp.equals(trimStr);
      return true;
    }

    /**
     * <p>[概 要] 電話番号として妥当でない文字列が存在しているかをチェックします。</p>
     * <p>[詳 細] 両端の空白を除いてから、文字列の長さをチェックします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value チェック対象文字列
     * @return ハイフン削除文字列
     */
    private boolean chkInvalidString (String value) {
      // IV-V1-2-1 削除開始
//        // 文字列に入っている半角ハイフンを取り除きます。
//        value = value.replaceAll("-", "");
//
//        // 半角ハイフンを取り除いた結果が数値のみであるかをチェックします。
//        Pattern pattern = Pattern.compile("^[0-9]+$");
//        Matcher matcher = pattern.matcher(value);
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return matcher.matches();
      return true;
        
    }

    /**
     * <p>[概 要] 文字列先頭後尾にハイフンがないかチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 文字先頭後尾にハイフンがなければtrueを返します。</p>
     * @param str チェック対象文字列
     * @return チェック結果
     */
    private boolean chkHyphenPosition(String str) {
      // IV-V1-2-1 削除開始
//        // 先頭の文字をチェックします。
//        if (str.startsWith("-") || str.startsWith("‐")
//                || str.startsWith("－")) {
//            return false;
//        }
//        // 後尾の文字をチェックします。
//        if (str.endsWith("-") || str.endsWith("‐")
//                || str.endsWith("－")) {
//            return false;
//        }
      // IV-V1-2-1 削除終了
        return true;
    }

    /**
     * <p>[概 要] メールアドレスチェックします。</p>
     * <p>[詳 細] 半角数字、全角数字のチェックが可能です。</p>
     * <p>[備 考] 文字列が数値ならばtrueを返します。</p>
     * @param str チェック対象文字列
     * @return チェック結果
     */
    private boolean isMailAddress(String str) {
      // IV-V1-2-1 削除開始
//        // CWK2-0155 PT2 修正開始
////        // 前後の空白を削除したものをチェック対象とする
////        String trimStr = StringUtil.ltrim(StringUtil.rtrim(str));
//
//        // トリムチェックは行わず、入力された文字列そのものでチェックを行う。
//        String trimStr = str;
////        if (trimStr == null || trimStr.equals("")) {
////            // 入力した文字列が空だった場合はチェックなし
////            return true;
////        }
//        // CWK2-0155 PT2 修正終了
//
//        if (!chkSpacePosition(trimStr)) {
//            // 番号の途中にスペースが入っていた場合はエラー
//            return false;
//        }
//
//        if (!chkUnderBarPosition(trimStr)) {
//            // 文字列の先頭と末尾にアンダーバーがある場合エラー
//            return false;
//        }
//
//        if (!(trimStr.indexOf("__") == -1)) {
//            // 連続したアンダーバーがある場合エラー
//            return false;
//        }
//
//        if (!chkInvalidMail(trimStr)) {
//            // メールアドレスとして妥当でない文字列がはいている場合はエラー
//            return false;
//        }
//        if (MHH.isDebug()) {
//            MHH.debug("数値チェックの前");
//        }
//
//        if (!chkNumberPosition(trimStr)) {
//            // 文字列の先頭が数字の場合エラー
//            return false;
//        }
      // IV-V1-2-1 削除終了
      // 全てのチェックで正常だった場合はtrue
      return true;
    }

    /**
     * <p>[概 要] 文字列先頭後尾にアンダーバーがないかチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 文字先頭後尾にアンダーバーがなければtrueを返します。</p>
     * @param str チェック対象文字列
     * @return チェック結果
     */
    private boolean chkUnderBarPosition(String str) {
      // IV-V1-2-1 削除開始
//        // 先頭の文字をチェックします。
//        if (str.startsWith("_")) {
//            return false;
//        }
//
//        // アットマークの前の文字をチェックします。
//        int index = str.indexOf('@');
//        // アットマークが取得できない、または先頭の場合、エラーとします。
//        if (index < 1) {
//            return false;
//        }
//
//        // アットマークの前の文字を取得します。
//        String endStr = str.substring(index - 1, index);
//        // 後尾の文字をチェックします。
//        if (endStr.equals("_")) {
//            return false;
//        }
      // IV-V1-2-1 削除終了

      // 全てのチェックで正常だった場合はtrue
      return true;
    }

    /**
     * <p>[概 要] 文字列先頭が数字でないかチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 文字先頭が数字でなければtrueを返します。</p>
     * @param str チェック対象文字列
     * @return チェック結果
     */
    private boolean chkNumberPosition(String str) {
      // IV-V1-2-1 削除開始
//        String firstStr = str.substring(0, 1);
//
//        // 先頭の文字をチェックします。
//        try {
//            Integer.parseInt(firstStr);
//        } catch (NumberFormatException nfe) {
//            return true;
//        }
      // IV-V1-2-1 削除終了
      return false;
     }

    /**
     * <p>[概 要] メールとして妥当でない文字列が存在しているかをチェックします。</p>
     * <p>[詳 細] 両端の空白を除いてから、文字列の長さをチェックします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value チェック対象文字列
     * @return ハイフン削除文字列
     */
    private boolean chkInvalidMail(String value) {
      // IV-V1-2-1 削除開始
//        // メールアドレスの形式を確認します。
//        Pattern pattern = Pattern.compile("[a-z][\\w\\.\\-]*@([\\w\\-]+\\.)+[\\w\\-]+",
//                Pattern.CASE_INSENSITIVE);
//        Matcher matcher = pattern.matcher(value);
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      //return matcher.matches();
      return true;
    }

    /**
     * <p>[概 要] 文字列先頭後尾にハイフンがないかチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 文字先頭後尾にハイフンがなければtrueを返します。</p>
     * @param str チェック対象文字列
     * @return チェック結果
     */
    public boolean numberHyphenCheck (String str) {
      // IV-V1-2-1 削除開始
//        // 先頭の文字をチェックします。
//        if (str.startsWith("-") || str.startsWith("‐")
//                || str.startsWith("－")) {
//            return false;
//        }
//        // 後尾の文字をチェックします。
//        if (str.endsWith("-") || str.endsWith("‐")
//                || str.endsWith("－")) {
//            return false;
//        }
      // IV-V1-2-1 削除終了
      return true;
    }

    /**
     * <p>[概 要] 直接番号入力時のFAX画面呼び出しを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 直接番号入力時のみです。</p>
     * @return FAX画面間パラメータ
     */
    // CWK2-0134 SI4 修正開始
//    private FaxContactCP callFAX (String faxNumber) {
    private FaxContactCP callFAX () {
      // IV-V1-2-1 削除開始
//    // CWK2-0134 SI4 修正終了
//
//        // FAX画面間パラメータを作成します。
//        FaxContactCP faxParam = new FaxContactCP();
//
//        // CWK2-0134 SI4 削除開始
////        // FAX番号セットします。
////        faxParam.setFaxNum(faxNumber);
//        // CWK2-0134 SI4 削除終了
//        // ビルIDをセットします。
//        faxParam.setBillId(paramCp.getBillId());
//        // 画面IDをセットします。
//        faxParam.setGamenId(paramCp.getGamenId());
//        // CWK2-0134 SI4 削除開始
////        // 号器をセットします。
////        faxParam.setGoki(paramCp.getScCd());
//        // CWK2-0134 SI4 削除終了
//        // 警報IDをセットします。
//        faxParam.setKeihoId(paramCp.getKeihoId());
//        // CWK2-0134 SI4 削除開始
////        // 連絡先区分をセットします。
////        faxParam.setRenrakuKbn(comboRenrakuKbn);
//        // CWK2-0134 SI4 削除終了
//        // 監視装置IDをセットします。
//        faxParam.setSotiId(paramCp.getSotiId());
//        // CWK2-0145 SI4 削除開始
////        // 対応基本IDをセットします。
////        faxParam.setTaiouId(paramCp.getTaiouId());
//        // CWK2-0145 SI4 削除終了
//        // Imode用の帳票イメージをセットします。
//        faxParam.setXmlTextIMode(paramCp.getImImageXml());
//        // Imode用のXSLTファイル名称をセットします。
//        faxParam.setXslFileIMode(paramCp.getImXsltFileNm());
//        // PC用の帳票イメージをセットします。
//        faxParam.setXmlTextMail(paramCp.getPcImageXml());
//        // PC用のXSLTファイル名称をセットします。
//        faxParam.setXslFileMail(paramCp.getPcXsltFileNm());
//
//        // 添付ファイル数をセットします。
//        faxParam.setTempFileCnt(paramCp.getTempFileCnt());
//        // 添付ファイルをセットします。
//        faxParam.setTempFile(paramCp.getTempFile());
//        // CWK2-0134 SI4 追加開始
//        faxParam.setTaiouGamenFlg(paramCp.isTaiouGamenFlg());
//        // CWK2-0134 SI4 追加終了
//
//        // CWK2-0145 SI4 追加開始
//        FaxTransmissionInfo[] aryInfo = new FaxTransmissionInfo[1];
//        FaxTransmissionInfo info = new FaxTransmissionInfo();
//        info.setKeihoId(paramCp.getKeihoId());
//        info.setTaiouId(paramCp.getTaiouId());
//        aryInfo[0] = info;
//        faxParam.setTransmitInfo(aryInfo);
//        // CWK2-0145 SI4 追加終了
//        if (MHH.isDebug()) {
//            MHH.debug("連絡先一覧画面 => FAX送信画面" + faxParam.toString());
//        
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return faxParam;
      return null;

    }

    /**
     * <p>[概 要] 直接番号入力時のTEL画面呼び出しを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 直接番号入力時のみです。</p>
     * @return 電話連絡（その他）画面間パラメータ
     */
    // CWK2-0134 SI4 修正開始
//    private TelContactOtherCP callTEL(String telNumber) {
    private TelContactOtherCP callTEL() {
      // IV-V1-2-1 削除開始
//    // CWK2-0134 SI4 修正開始
//
//        // 電話画面間パラメータを作ります。
//        TelContactOtherCP telCp = new TelContactOtherCP();
//
//        // CWK2-0134 SI4 削除開始
////        // 電話番号をセットします。
////        telCp.setTelCompDay(telNumber);
//        // CWK2-0134 SI4 削除終了
//        // ビルIDをセットします。
//        telCp.setBillId(paramCp.getBillId());
//        // 画面IDをセットします。
//        telCp.setGamenId(paramCp.getGamenId());
//        // CWK2-0134 SI4 削除開始
////        // 号器をセットします。
////        telCp.setGoki(paramCp.getGoki());
//        // CWK2-0134 SI4 削除終了
//        // 警報IDをセットします。
//        telCp.setKeihoId(paramCp.getKeihoId());
//        // CWK2-0134 SI4 削除開始
////        // 連絡区分をセットします。
////        telCp.setRenrakuKbn(comboRenrakuKbn);
//        // CWK2-0134 SI4 削除終了
//        // 装置IDをセットします。
//        telCp.setSotiId(paramCp.getSotiId());
//        // 対応基本IDをセットします。
//        telCp.setTaiouId(paramCp.getTaiouId());
//        // 添付ファイル数をセットします。
//        telCp.setTempFileCnt(paramCp.getTempFileCnt());
//        // 添付ファイルをセットします。
//        telCp.setTempFile(paramCp.getTempFile());
//        // I-Mode用XMLファイルをセットします。
//        telCp.setXmlTextIMode(paramCp.getImImageXml());
//        // I-Mode用XSLTファイルをセットします。
//        telCp.setXslFileIMode(paramCp.getImXsltFileNm());
//        // XMLファイルをセットします。
//        telCp.setXmlTextMail(paramCp.getPcImageXml());
//        // XSLTをセットします。
//        telCp.setXslFileMail(paramCp.getPcXsltFileNm());
//        // CWK2-0276 PT2 削除開始
////        // ０報・終報連絡必要数をセットします。
////        telCp.setZerohouSu(paramCp.getZerohouSu());
//        // CWK2-0276 PT2 削除終了
//        // CWK2-0134 SI4 追加開始
//        telCp.setTaiouGamenFlg(paramCp.isTaiouGamenFlg());
//        // CWK2-0134 SI4 追加終了
//
//        if (MHH.isDebug()) {
//            MHH.debug("連絡先一覧画面 => 電話連絡画面" + telCp.toString());
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return telCp;
      return null;
    }

    /**
     * <p>[概 要] 直接アドレス入力時のMail画面呼び出しを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 直接番号入力時のみです。</p>
     * @return メール画面間パラメータ
     */
    private MailContactCP callMAIL () {
      // IV-V1-2-1 削除開始
//        // メール画面パラメータを作ります。
//        MailContactCP mailCp = new MailContactCP();
//
//        // ビルIDをセットします。
//        mailCp.setBillId(paramCp.getBillId());
//        // 画面IDをセットします。
//        mailCp.setGamenId(paramCp.getGamenId());
//        // CWK2-0134 SI4 削除開始
//        // 号器をセットします。
////        mailCp.setGoki(paramCp.getGoki());
//        // CWK2-0134 SI4 削除終了
//        // 警報IDをセットします。
//        mailCp.setKeihoId(paramCp.getKeihoId());
//        // CWK2-0134 SI4 削除開始
////        // 連絡区分をセットします。
////        mailCp.setRenrakuKbn(comboRenrakuKbn);
//        // CWK2-0134 SI4 削除終了
//        // 装置IDをセットします。
//        mailCp.setSotiId(paramCp.getSotiId());
//        // CWK2-0134 SI4 削除開始
////        // 対応基本IDをセットします。
////        mailCp.setTaiouId(paramCp.getTaiouId());
//        // CWK2-0134 SI4 削除終了
//        // I-Mode用XMLファイルをセットします。
//        mailCp.setXmlTextIMode(paramCp.getImImageXml());
//        // I-Mode用XSLTファイルをセットします。
//        mailCp.setXslFileIMode(paramCp.getImXsltFileNm());
//        // XMLファイルをセットします。
//        mailCp.setXmlTextMail(paramCp.getPcImageXml());
//        // XSLTをセットします。
//        mailCp.setXslFileMail(paramCp.getPcXsltFileNm());
//        // CWK2-0134 SI4 削除開始
////        // メールアドレスとセットします。
////        mailCp.setMailAddress(0, mailTextField.getText());
//        // CWK2-0134 SI4 削除終了
//
//        // 添付ファイル数をセットします。
//        mailCp.setTempFileCnt(paramCp.getTempFileCnt());
//        // 添付ファイルをセットします。
//        mailCp.setTempFile(paramCp.getTempFile());
//        // CWK2-0134 SI4 追加開始
//        mailCp.setTaiouGamenFlg(paramCp.isTaiouGamenFlg());
//        // CWK2-0134 SI4 追加終了
//        // CWK2-0145 SI4 追加開始
//        MailTransmissionInfo[] aryInfo = new MailTransmissionInfo[1];
//        MailTransmissionInfo info = new MailTransmissionInfo();
//        info.setKeihoId(paramCp.getKeihoId());
//        info.setTaiouId(paramCp.getTaiouId());
//
//        // v2_2-25 追加開始
//        // エリア情報です。
//        if (areaComboBox.isEnabled()) {
//            BaseComboBoxItem siten = (BaseComboBoxItem)areaComboBox.getSelectedItem();
//            if (siten != null && !siten.toString().equals("")) {
//                int sitenCd = Integer.parseInt(areaComboBox.getSelectedCode());
//                // エリアCDを設定します。
//                mailCp.setSitenCd(sitenCd);
//            }
//        }
//        // 県域情報です。
//        if (kenikiComboBox.isEnabled()) {
//            BaseComboBoxItem eigyo = (BaseComboBoxItem)kenikiComboBox.getSelectedItem();
//            if (eigyo != null && !eigyo.toString().equals("")) {
//                int eigyoCd = Integer.parseInt(kenikiComboBox.getSelectedCode());
//                // 県域CDを設定します。
//                mailCp.setEigyoCd(eigyoCd);
//            }
//        }
//        // サービスセンタ情報です。
//        if (scComboBox.isEnabled()) {
//            BaseComboBoxItem sc = (BaseComboBoxItem)scComboBox.getSelectedItem();
//            if (sc != null && !sc.toString().equals("")) {
//                int scCd = Integer.parseInt(scComboBox.getSelectedCode());
//                // サービスセンタCDを設定します。
//                mailCp.setScCd(scCd);
//            }
//        }
//        // v2_2-25 追加終了
//
//        aryInfo[0] = info;
//        mailCp.setTransmitInfo(aryInfo);
//        // CWK2-0145 SI4 追加終了
//
//        if (MHH.isDebug()) {
//            MHH.debug("連絡先一覧画面 => メール送信画面" + mailCp.toString());
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return mailCp;
      return null;
    }

    /**
     * <p>[概 要] 検索ボタンの押下制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void searchButtonMonitoring() {
      // IV-V1-2-1 削除開始
//        // 連絡先区分の選択値を取り出します。
//        BaseComboBoxItem title = (BaseComboBoxItem)renrakuKbnComboBox.getSelectedItem();
//        // CWK2-0056 修正開始
////      // エリアの選択値を取り出します。
////      BaseComboBoxItem areaSelect = (BaseComboBoxItem)areaComboBox.getSelectedItem();
//        // 連絡先区分の選択値を取り出します。
//        String renrakuKbnSelect = renrakuKbnComboBox.getSelectedCode();
//        // サービスセンタの選択値を取り出します。
//        String scSelect = scComboBox.getSelectedCode();
//        // ビルの選択値を取り出します。
//        String billSelect = billComboBox.getSelectedCode();
//        // 設備号器の選択値を取り出します。
//        String setubiSelect = setubiGoukiComboBox.getSelectedCode();
//        // CWK2-0056 修正終了
//
//        // CWK2-0056 修正開始s
////        if (title != null && areaSelect != null) {
//        if (title != null) {
//        // CWK2-0056 修正終了
//            // 連絡先区分に""が選択された場合です。
//            if (title.toString().equals("")) {
//                searchButton.setEnabled(false);
//            } else {
//                // CWK2-0056 修正開始
//                // 連絡先区分コンボボックスの値を設定します。
//                int wkRenrakuKbn = NullValueConstants.INT_NULL;
//                if (renrakuKbnSelect != null && !EMPTY_STRING.equals(renrakuKbnSelect)) {
//                    wkRenrakuKbn = Integer.parseInt(renrakuKbnSelect);
//                }
////                 エリア選択が""でないか検索タイプが連絡指定でない場合です。<-×
//                // 連絡先区分が『お客様』『電力会社』『調達先』『ビル』『その他』の場合、ビルコンボまで選択したとき
//                // 連絡先区分が『NTT-F/FE』の場合、サービスセンタコンボまで選択したとき
//                // 連絡先区分が『メーカ』の場合、設備・号器まで選択したとき検索ボタンを活性化させます。
////                if (!areaSelect.toString().equals("") || searchType == RENSITEI_SEARCH) {
//                if ((wkRenrakuKbn == SophiaRenrakuKbnCdConstants.CUSTOMER
//                    || wkRenrakuKbn == SophiaRenrakuKbnCdConstants.EPC
//                    || wkRenrakuKbn == SophiaRenrakuKbnCdConstants.SUPPLIER
//                    || wkRenrakuKbn == SophiaRenrakuKbnCdConstants.BILL
//                    || wkRenrakuKbn == SophiaRenrakuKbnCdConstants.OTHER)
//                    && billSelect != null && !EMPTY_STRING.equals(billSelect)
//                  || (wkRenrakuKbn == SophiaRenrakuKbnCdConstants.NTTFFE_INDIVIDUAL
//                    ||  wkRenrakuKbn == SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION)
//                    && scSelect != null && !EMPTY_STRING.equals(scSelect)
//                  || (wkRenrakuKbn == SophiaRenrakuKbnCdConstants.MAKER)
//                    && setubiSelect != null && !EMPTY_STRING.equals(setubiSelect)) {
//                // CWK2-0056 修正終了
//                    searchButton.setEnabled(true);
//                } else {
//                    searchButton.setEnabled(false);
//                }
//
//                // 連絡先がビルの場合です。
//                billSetEnabledChek();
//            }
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] CSV用のリストを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ArrayList CSV用LIST
     */
    protected ArrayList createCSV() {
      // IV-V1-2-1 削除開始
//        ArrayList perfectCsvList = new ArrayList();
//        ArrayList finalCsvList = new ArrayList();
//
//        // 検索条件ヘッダを追加します。
//        perfectCsvList.add(CSV_SEARCH_NM);
//        finalCsvList.add(perfectCsvList);
//        perfectCsvList = new ArrayList();
//
//        // 検索条件ヘッダ部を追加します。
//        for (int iCnt = 0; iCnt < CSV_CNB_HEAD.length; iCnt++) {
//            perfectCsvList.add(CSV_CNB_HEAD[iCnt]);
//        }
//        // コンボボックス検索の内容をCSVに追加します。
//        finalCsvList.add(perfectCsvList);
//        perfectCsvList = new ArrayList();
//
//        // 連絡先区分です。
//        if (csvTitle != null && !csvTitle.equals("")) {
//            perfectCsvList.add(csvTitle);
//        } else {
//            // CSV出力時のデータ無しを設定します。
//            perfectCsvList.add(NO_DATA);
//        }
//        // 対応番号です。
//        if (getBaseTextField().getText() != null && !getBaseTextField().getText().equals("")) {
//            perfectCsvList.add(getBaseTextField().getText());
//        } else {
//            // CSV出力時のデータ無しを設定します。
//            perfectCsvList.add(NO_DATA);
//        }
//
//        // コンボ検索の場合です。
//        if (searchType == COMBO_SEARCH) {
//            // エリア情報です。
//            if (areaComboBox.isEnabled()) {
//                BaseComboBoxItem siten = (BaseComboBoxItem)areaComboBox.getSelectedItem();
//                if (siten != null && !siten.toString().equals("")) {
//                    perfectCsvList.add(siten.toString());
//                } else {
//                    // CSV出力時のデータ無しを設定します。
//                    perfectCsvList.add(NO_DATA);
//                }
//            } else {
//                // CSV出力時のデータ無しを設定します。
//                perfectCsvList.add(NO_DATA);
//            }
//            // 県域情報です。
//            if (kenikiComboBox.isEnabled()) {
//                BaseComboBoxItem eigyo = (BaseComboBoxItem)kenikiComboBox.getSelectedItem();
//                if (eigyo != null && !eigyo.toString().equals("")) {
//                    perfectCsvList.add(eigyo.toString());
//                } else {
//                    // CSV出力時のデータ無しを設定します。
//                    perfectCsvList.add(NO_DATA);
//                }
//            } else {
//                // CSV出力時のデータ無しを設定します。
//                perfectCsvList.add(NO_DATA);
//            }
//            // サービスセンタ情報です。
//            if (scComboBox.isEnabled()) {
//                BaseComboBoxItem sc = (BaseComboBoxItem)scComboBox.getSelectedItem();
//                if (sc != null && !sc.toString().equals("")) {
//                    perfectCsvList.add(sc.toString());
//                } else {
//                    // CSV出力時のデータ無しを設定します。
//                    perfectCsvList.add(NO_DATA);
//                }
//            } else {
//                // CSV出力時のデータ無しを設定します。
//                perfectCsvList.add(NO_DATA);
//            }
//            // ビル情報です。
//            if (billComboBox.isEnabled()) {
//                BaseComboBoxItem bill = (BaseComboBoxItem)billComboBox.getSelectedItem();
//                if (bill != null && !bill.toString().equals("")) {
//                    perfectCsvList.add(bill.toString());
//                } else {
//                    // CSV出力時のデータ無しを設定します。
//                    perfectCsvList.add(NO_DATA);
//                }
//            } else {
//                // CSV出力時のデータ無しを設定します。
//                perfectCsvList.add(NO_DATA);
//            }
//            // フロア情報です。
//            if (floorComboBox.isEnabled()) {
//                BaseComboBoxItem floor = (BaseComboBoxItem)floorComboBox.getSelectedItem();
//                if (floor != null && !floor.toString().equals("")) {
//                    perfectCsvList.add(floor.toString());
//                }
//            }
//            // 設備情報です。
//            if (setubiGoukiComboBox.isEnabled()) {
//                BaseComboBoxItem setubi = (BaseComboBoxItem)setubiGoukiComboBox.getSelectedItem();
//                if (setubi != null && !setubi.toString().equals("")) {
//                    perfectCsvList.add(setubi.toString());
//                } else {
//                    // CSV出力時のデータ無しを設定します。
//                    perfectCsvList.add(NO_DATA);
//                }
//            } else {
//                // CSV出力時のデータ無しを設定します。
//                perfectCsvList.add(NO_DATA);
//            }
//
//            // 連絡先名称（CSV出力時のデータ無しを設定します。）
//            perfectCsvList.add(NO_DATA);
//
//        // 連絡先名称検索の場合です。
//        } else {
//            // 連絡先名称以外の検索条件をブランクで追加します。
//            for (int iCnt = 0; iCnt < 6; iCnt++) {
//                // 連絡先名称（CSV出力時のデータ無しを設定します。）
//                perfectCsvList.add(NO_DATA);
//            }
//            // 連絡先名称です。
//            perfectCsvList.add(renrakuNmTextField.getText());
//        }
//
//        finalCsvList.add(perfectCsvList);
//
//        // テーブル内のCSVリストです。
//        finalCsvList.addAll(csvList);
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return finalCsvList;
      return null;
    }

    /**
     * <p>[概 要] ボタン、テキストフィールド、コンボボックスの活性/非活性をコントロールします。</p>
     * <p>[詳 細] 一つずつのオブジェクトに対して活性/非活性を設定します。</p>
     * <p>[備 考] メンテナンスを考慮して、一つずつのオブジェクトでの設定にしています。</p>
     */
    private void ctrlProperty() {
      // IV-V1-2-1 削除開始
//        // 現在選択されている連絡先区分
//        int wkRenrakuKbn = NullValueConstants.INT_NULL;
//        if (renrakuKbnComboBox.getSelectedCode() != null
//         && !EMPTY_STRING.equals(renrakuKbnComboBox.getSelectedCode())) {
//            wkRenrakuKbn = Integer.parseInt(renrakuKbnComboBox.getSelectedCode());
//        }
//
//        // コンボボックスの活性/非活性制御を行います。
//        ctrlComboBox(wkRenrakuKbn);
//
//        // テキストフィールドの活性/非活性制御を行います。
//        ctrlTextField(wkRenrakuKbn);
//
//        // ボタンの活性/非活性制御を行います。
//        ctrlButton(wkRenrakuKbn);
      // IV-V1-2-1 削除終了

    }

    /**
     * <p>[概 要] コンボボックスの活性/非活性をコントロールします。</p>
     * <p>[詳 細] 一つずつのオブジェクトに対して活性/非活性を設定します。</p>
     * <p>[備 考] メンテナンスを考慮して、一つずつのオブジェクトでの設定にしています。</p>
     * @param wkRenrakuKbn 連絡区分
     */
    private void ctrlComboBox(int wkRenrakuKbn) {
      // IV-V1-2-1 削除開始
//        // 連絡先区分は常時活性化
//
//        // エリアコンボボックス
//        // ラジオボタンがコンボ検索の場合に活性化する。
//        if (jyouRadioButton.isSelected()) {
//            areaComboBox.setEnabled(true);
//        } else {
//            areaComboBox.setEnabled(false);
//        }
//
//        // 県域コンボボックスT
//        // ラジオボタンがコンボ検索の場合で、エリアコンボボックスが選択されている場合
//        if (jyouRadioButton.isSelected()
//         && renrakuKbnComboBox.getSelectedCode() != null
//         && !EMPTY_STRING.equals(renrakuKbnComboBox.getSelectedCode())
//         && areaComboBox.getSelectedCode() != null
//         && !EMPTY_STRING.equals(areaComboBox.getSelectedCode())) {
//            kenikiComboBox.setEnabled(true);
//        } else {
//            kenikiComboBox.setEnabled(false);
//        }
//
//        // サービスセンタコンボボックス
//        // ラジオボタンがコンボ検索の場合で、県域コンボボックスが選択されている場合
//        if (jyouRadioButton.isSelected()
//         && kenikiComboBox.getSelectedCode() != null
//         && !EMPTY_STRING.equals(kenikiComboBox.getSelectedCode())) {
//            scComboBox.setEnabled(true);
//        } else {
//            scComboBox.setEnabled(false);
//        }
//
//        // ビルコンボボックス
//        // ラジオボタンがコンボ検索の場合で、サービスセンタコンボボックスが選択されている場合
//        if (jyouRadioButton.isSelected()
//         && scComboBox.getSelectedCode() != null
//         && !EMPTY_STRING.equals(scComboBox.getSelectedCode())) {
//            billComboBox.setEnabled(true);
//        } else {
//            billComboBox.setEnabled(false);
//        }
//
//        // フロアコンボボックス
//        /* ラジオボタンがコンボ検索の場合で、ビルコンボボックスが選択されていて、
//           連絡先区分が『お客様』または『メール』の場合 */
//        if (jyouRadioButton.isSelected()
//         && billComboBox.getSelectedCode() != null
//         && !EMPTY_STRING.equals(billComboBox.getSelectedCode())
//         && (SophiaRenrakuKbnCdConstants.CUSTOMER == wkRenrakuKbn
//         || SophiaRenrakuKbnCdConstants.MAKER == wkRenrakuKbn)) {
//            floorComboBox.setEnabled(true);
//        } else {
//            floorComboBox.setEnabled(false);
//        }
//
//        // 設備号器コンボボックス
//        /* ラジオボタンがコンボ検索の場合で、フロアコンボボックスが選択されていて、
//           連絡先区分が『お客様』または『メール』の場合
//           (フロアが選ばれていれば連絡先区分は『お客様』『メーカ』になる。 */
//        if (jyouRadioButton.isSelected()
//         && floorComboBox.getSelectedCode() != null
//         && !EMPTY_STRING.equals(floorComboBox.getSelectedCode())) {
//            setubiGoukiComboBox.setEnabled(true);
//        } else {
//            setubiGoukiComboBox.setEnabled(false);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テキストエリアの活性/非活性をコントロールします。</p>
     * <p>[詳 細] 一つずつのオブジェクトに対して活性/非活性を設定します。</p>
     * <p>[備 考] メンテナンスを考慮して、一つずつのオブジェクトでの設定にしています。</p>]
     * @param wkRenrakuKbn 連絡先区分
     */
    private void ctrlTextField(int wkRenrakuKbn) {
      // IV-V1-2-1 削除開始
//        // 連絡先名称テキストエリア
//        // ラジオボタンが名称検索に設定されている場合
//        if (geRadioButton.isSelected()) {
//            renrakuNmTextField.setEnabled(true);
//        } else {
//            renrakuNmTextField.setEnabled(false);
//        }
//
//        // 電話番号テキストエリア
//        // チェックボックスが選択されていなく、連絡先区分が選択されている場合
//        if (checkCount == 0
//         && wkRenrakuKbn != NullValueConstants.INT_NULL) {
//            telTextField.setEnabled(true);
//        } else {
//            telTextField.setEnabled(false);
//        }
//
//        // メールアドレステキストエリア
//        // チェックボックスが選択されていなく、連絡先区分が『ビル』以外で選択されている場合
//        if (checkCount == 0
//         && wkRenrakuKbn != NullValueConstants.INT_NULL
//         && RenrakuKbnCdConstants.BILL != wkRenrakuKbn) {
//            mailTextField.setEnabled(true);
//        } else {
//            mailTextField.setEnabled(false);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ボタンの活性/非活性をコントロールします。</p>
     * <p>[詳 細] 一つずつのオブジェクトに対して活性/非活性を設定します。</p>
     * <p>[備 考] メンテナンスを考慮して、一つずつのオブジェクトでの設定にしています。</p>
     * @param wkRenrakuKbn 連絡先区分
     */
    private void ctrlButton(int wkRenrakuKbn) {
      // IV-V1-2-1 削除開始
//        // ラジオボタンは常時活性化
//
//        // スプレッドシート選択用連絡先区分
//        int wkSpreadRenrakuKbn = NullValueConstants.INT_NULL;
//        if (rsvRenrakuInfo != null) {
//            for (int i = 0; i < rsvRenrakuInfo.length; i++) {
//                if (rsvRenrakuInfo[i] != null) {
//                    wkSpreadRenrakuKbn = rsvRenrakuInfo[i].getRenrakuKbn();
//                    break;
//                }
//            }
//        }
//
//        // 電話番号テキストエリア
//        String telText = telTextField.getText();
//        // メールアドレステキストエリア
//        String mailText = mailTextField.getText();
//
//        // ビル検索ボタン・クリアボタン
//        // 連絡先区分が選択されていて、ラジオボタンがコンボ検索の場合
//        if (wkRenrakuKbn != NullValueConstants.INT_NULL
//         && jyouRadioButton.isSelected()) {
//            searchBillButton.setEnabled(true);
//            clearButton.setEnabled(true);
//        } else {
//            searchBillButton.setEnabled(false);
//            clearButton.setEnabled(false);
//        }
//
//        // 検索ボタン
//        /* 連絡先区分が選択されていて、コンボ検索で必須条件を満たしている場合
//           または、連絡先区分が選択されていて、名称検索ラジオボタンに設定されている場合 */
//        /* 必須条件：連絡先区分『NTT-F/FE』　　　サービスセンタまで選択
//                     連絡先区分『NTT-F/FE』以外　ビルまで選択 */
//        if (jyouRadioButton.isSelected()
//         && ((((RenrakuKbnCdConstants.NTTFFE_INDIVIDUAL == wkRenrakuKbn
//            || RenrakuKbnCdConstants.NTTFFE_ORGANIZATION == wkRenrakuKbn)
//           && scComboBox.getSelectedCode() != null
//           && !EMPTY_STRING.equals(scComboBox.getSelectedCode()))
//          || ((RenrakuKbnCdConstants.NTTFFE_INDIVIDUAL != wkRenrakuKbn
//           || RenrakuKbnCdConstants.NTTFFE_ORGANIZATION != wkRenrakuKbn)
//           && wkRenrakuKbn != NullValueConstants.INT_NULL
//           && billComboBox.getSelectedCode() != null
////           && !EMPTY_STRING.equals(billComboBox.getSelectedCode()))))
//           // CWK2-0066 MA 修正開始
//           && !EMPTY_STRING.equals(billComboBox.getSelectedCode())))
//          || (RenrakuKbnCdConstants.MAKER == wkRenrakuKbn
//           && setubiGoukiComboBox.getSelectedCode() != null)
//           && !EMPTY_STRING.equals(setubiGoukiComboBox.getSelectedCode()))
//            // CWK2-0066 MA 修正終了
//          || (wkRenrakuKbn != NullValueConstants.INT_NULL
//              && geRadioButton.isSelected())) {
//            searchButton.setEnabled(true);
//        } else {
//            searchButton.setEnabled(false);
//        }
//
//        // 電話連絡ボタン
//        /* スプレッドシートが存在して1件選択されている場合 または
//           コンボの連絡先区分が選択されていて直接入力されている場合 */
//        if (checkCount == 1
//         || wkRenrakuKbn != NullValueConstants.INT_NULL
//          && telText != null
//          // CWK2-0056PT2 追加行
//          && telTextField.isEnabled()
//          && !EMPTY_STRING.equals(telText)) {
//            telButton.setEnabled(true);
//        } else {
//            telButton.setEnabled(false);
//        }
//
//        // FAX送信ボタン
//        /* 連絡先区分が『ビル』以外でスプレッドシートが存在いる場合
//           または、コンボの連絡先区分が『ビル』以外で選択されていて直接入力されている場合 */
//        if (wkSpreadRenrakuKbn != RenrakuKbnCdConstants.BILL
//          && wkSpreadRenrakuKbn != NullValueConstants.INT_NULL
//         || (wkRenrakuKbn != NullValueConstants.INT_NULL
//          && RenrakuKbnCdConstants.BILL != wkRenrakuKbn
//          && telText != null
//          // CWK2-0056PT2 追加行
//          && telTextField.isEnabled()
//          && !EMPTY_STRING.equals(telText))) {
//            faxButton.setEnabled(true);
//        } else {
//            faxButton.setEnabled(false);
//        }
//
//        // メール送信ボタン
//        /* 連絡先区分が『ビル』以外でスプレッドシートが存在いる場合
//           または、コンボの連絡先区分が『ビル』以外で選択されていて直接入力されている場合 */
//        if (wkSpreadRenrakuKbn != RenrakuKbnCdConstants.BILL
//             && wkSpreadRenrakuKbn != NullValueConstants.INT_NULL
//         || (wkRenrakuKbn != NullValueConstants.INT_NULL
//          && RenrakuKbnCdConstants.BILL != wkRenrakuKbn
//          && mailText != null
//          // CWK2-0056PT2 追加行
//          && mailTextField.isEnabled()
//          && !EMPTY_STRING.equals(mailText))) {
//            mailButton.setEnabled(true);
//        } else {
//            mailButton.setEnabled(false);
//        }
//
//        // ファイル出力ボタン
//        if (isTable) {
//            fileOutButton.setEnabled(true);
//        } else {
//            fileOutButton.setEnabled(false);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] エラーダイアログを出します。</p>
     * <p>[詳 細] テキスト入力の判断エラーダイアログを出します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param errKind 電話かメール
     * @param errText エラーメッセージ文
     */
    private void textErrorMsgDlg(String errKind, String errText) {
      // IV-V1-2-1 削除開始
//        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//        dialog = BaseDialog.createDialog(this, this.getTitle(), sdf.format(new Date()),
//                DialogConstants.BUTTON_KIND_OK, DialogConstants.MESSAGE_KIND_WARNING,
//                errKind, new String[]{errText});
//
//        // ダイアログを表示します。
//        dialog.showDialog();
      // IV-V1-2-1 削除終了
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

    /*-------------------------------------------------------------------*/
    /* フィルタポップアップメニューの為の実装                            */
    /*-------------------------------------------------------------------*/
    /**
     * <p>[概 要] 連絡先一覧メニューアイテムクリエイターを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/07/06 CWK2-0051 PT2 対応により削除。</p>
     * @return 連絡先一覧メニューアイテム
     */
//    public static IFilterMenuItemCreation createFilterPopupMenuItemCreator() {
//
//        ContactListFilterPopupMenuItemCreator menuItemCreator =
//            menuItemCreator = new ContactListFilterPopupMenuItemCreator();
//
//        // 連絡先一覧メニューアイテムクリエイタークラスを返します。
//        return menuItemCreator;
//    }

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
     * <p>[概 要] 名称項目が"-"、"？"または"－"の場合、カラを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param text 変換前の文字列
     * @param len 文字列桁数
     * @param strQuestion 置換用疑問符文字
     * @return String 変換後の文字列
     */
    private static String convNoDataFormat(String text, int len, String strQuestion) {
      // IV-V1-2-1 削除開始
//        String tmp = "";
//        String strWk = "";
//        if (text == null) {
//            return tmp;
//        }
//        if (len > 0) {
//            for (int i = 0; i < len; i++) {
//                strWk = strWk + strQuestion;
//            }
//            if (strWk.equals(text)) {
//                return tmp;
//            }
//        }
//        if (text.equals(HALF_HYPHEN) || text.equals(FULL_HYPHEN)) {
//            return tmp;
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return text;
      return null;
    }

    /**
     * <p>[概 要] 指定された文字列がハイフンやハテナだけだった場合、全角ハイフンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param obj 対象文字列
     * @return 空変換後の文字列
     */
    private static String convertToFullHyphen(Object obj) {
      // IV-V1-2-1 削除開始
//        String val = FULL_HYPHEN;
//        if (obj instanceof String) {
//            val = chkString((String)obj) ? FULL_HYPHEN : (String)obj;
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return val;
      return null;
    }

//    /**
//     * <p>[概 要] 指定された文字列がハイフンやハテナだけだった場合、半角ハイフンを返します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param obj 対象文字列
//     * @return 空変換後の文字列
//     * CWK2-0134 SI4 削除
//     */
//    private static String convertToHalfHyphen(Object obj) {
//        String val = HALF_HYPHEN;
//        if (obj instanceof String) {
//            val = chkString((String)obj) ? HALF_HYPHEN : (String)obj;
//        }
//        return val;
//    }

    /**
     * <p>[概 要] 指定された文字列が以下のいずれかに当てはまる場合trueを返します。
     * １．半角ハイフン１文字である。
     * ２．全角ハイフン１文字である。
     * ３．すべての文字が半角ハテナである。
     * ４．すべての文字が全角ハテナである。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val 対象文字列
     * @return チェック結果
     */
    private static boolean chkString(String val) {
      // IV-V1-2-1 削除開始
//        if (val == null) {
//            // nullチェック
//            return false;
//
//        } else if (val.equals(HALF_HYPHEN)) {
//            // 半角ハイフンのチェック
//            return true;
//
//        } else if (val.equals(FULL_HYPHEN)) {
//            // 全角ハイフンチェック
//            return true;
//
//        } else if (replace(val, HALF_QUESTION, EMPTY_STRING).equals(EMPTY_STRING)) {
//            // 半角ハテナチェック
//            return true;
//
//        } else if (replace(val, FULL_QUESTION, EMPTY_STRING).equals(EMPTY_STRING)) {
//            // 全角ハテナチェック
//            return true;
//
//        } else {
//            // 条件にあてはまらなかった場合、そのまま返す
//            return false;
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 追加行
      return true;
    }

    /**
     * <p>[概 要] 文字列内にある全ての oldString を newString に置換した結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 以下の場合は文字列への参照がそのまま返ります。</p>
     * <p><UL>
     * <LI>文字列が null または空文字列の場合</LI>
     * <LI>oldString が null または空文字列の場合</LI>
     * <LI>newString が null の場合</LI>
     * <LI>oldString と newString が同じ内容の場合</LI>
     * <LI>oldString が 文字列内に見つからない場合</LI>
     * </UL>
     * </P>
     * <P>
     * 上記以外の場合は置換した結果を新しい文字列として返します。<BR>
     * </P>
     * <B>例:</B><PRE>
     *     replace("abcabcabc", "bc", "yz") → "ayzayzayz"
     *     replace("abcabcabc", "bc", "")   → "aaa"
     *
     *     replace(null, "bc", "yz")        → null
     *     replace("", "bc", "yz")          → ""
     *     replace("abcabcabc", null, "yz") → "abcabcabc"
     *     replace("abcabcabc", "", "yz")   → "abcabcabc"
     *     replace("abcabcabc", "bc", null) → "abcabcabc"
     *     replace("abcabcabc", "bc", "bc") → "abcabcabc"
     *     replace("abcabcabc", "yz", "bc") → "abcabcabc"</PRE>
     * @param value 対象文字列
     * @param oldString 以前の文字列
     * @param newString 新しい文字列
     * @return 変換結果文字列
     */
    public static String replace(
        String value,
        String oldString,
        String newString
    ) {
      // IV-V1-2-1 削除開始
//        if ((value == null) || (value.length() == 0)) {
//            return value;
//        }
//
//        if ((oldString == null) || (oldString.length() == 0)) {
//            return value;
//        }
//
//        if (newString == null) {
//            return value;
//        }
//
//        if (oldString.equals(newString)) {
//            return value;
//        }
//
//        if (value.indexOf(oldString) == -1) {
//            return value;
//        }
//
//        int baseOffset = 0;
//        int offset = 0;
//        int oldLength = oldString.length();
//        StringBuffer sb = new StringBuffer();
//
//        while ((offset = value.indexOf(oldString, baseOffset)) != -1) {
//            // 検索開始位置 ～ oldString の直前までの文字列を追加
//            sb.append(value.substring(baseOffset, offset));
//            // oldString を newString に置換する
//            sb.append(newString);
//            // oldString の長さ分、検索開始位置をずらす
//            baseOffset = offset + oldLength;
//        }
//
//        // 残りの文字列を追加
//        sb.append(value.substring(baseOffset));
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      //  return new String(sb);
      return null;
    }

    /**
     * <p>[概 要] 親子判定が正しく無い項目に対して、指定文字の繰り返し文字列を返却する。</p>
     * <p>[詳 細] 取得情報が外部結合の場合用の親子判定。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strKey1 親キー項目値
     * @param strKey2 子キー項目値
     * @param strVal1 子設定値
     * @param strVal2 繰り返し文字
     * @param iStrCnt 繰り返し文字数
     * @return 判定結果
     */
    private static final String convertDispValue(int strKey1,
                                                    int strKey2,
                                                    String strVal1,
                                                    String strVal2,
                                                    int iStrCnt) {
      // IV-V1-2-1 削除開始
//        if ((strKey1 != NullValueConstants.INT_NULL)
//                && (strKey2 == NullValueConstants.INT_NULL)) {
//            // 設定値が異常な場合は対象外。
//            if ((strVal2 == null || strVal2.equals(""))
//                    || (iStrCnt <= 0)) {
//                return null;
//            }
//            // 繰り返し文字を繰り返し文字数分 連結する。
//            StringBuffer strbWork = new StringBuffer();
//            for (int i = 0; i < iStrCnt; i++) {
//                strbWork.append(strVal2);
//            }
//            return strbWork.toString();
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return strVal1;
      return null;
    }

    // CWK2-0019 MA 追加開始
    /**
     * <p>[概 要] 処理完了時のダイアログを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0019 MA 対応により追加。</p>
     * @return ダイアログ
     */
    public BaseDialog resultDialog() {
      // IV-V1-2-1 削除開始
//        if (errorFlg) {
//            errorFlg = false;
//            return systemErrorDialog;
//        }
//        errorFlg = false;
      // IV-V1-2-1 削除終了
      return null;
    }
    // CWK2-0019 MA 追加終了

    /**
     * <p>[概 要] 指定されたパラメータでコンボ情報が取得できているかチェックします。</p>
     * <p>[詳 細] チェックNGの場合は、検索処理を続けて行いません。</p>
     * <p>[備 考] CWK2-0038 MA 対応により追加。</p>
     */
    private void chkComboInfo() {
      // IV-V1-2-1 削除開始
//        // ワーク変数を設定します。
//        String sitenCd = null;
//        String eigyoCd = null;
//        String scCd = null;
//        String billId = null;
//        String floorCd = null;
//        String sotiId = contactKeyBo.getSotiId();
//        boolean comboFlg = false;
//
//        // ブロック支店コンボに該当する情報があるかチェックします。
//        if (contactKeyBo.getSitenCd() != NullValueConstants.INT_NULL) {
//            sitenCd = Integer.toString(contactKeyBo.getSitenCd());
//        }
//        comboFlg = chkList(contactKeyBo.getAreaResultList(), sitenCd.trim(), ContactListKeyGetBO.SITEN_CD);
//
//        // 県域支店コンボに該当する情報があるかチェックします。
//        if (contactKeyBo.getEigyoCd() != NullValueConstants.INT_NULL) {
//            eigyoCd = Integer.toString(contactKeyBo.getEigyoCd());
//        }
//        if (comboFlg) {
//            comboFlg = chkList(contactKeyBo.getPreRegResultList(), eigyoCd.trim(), ContactListKeyGetBO.EIGYO_CD);
//        }
//
//        // サービスセンタコンボに該当する情報があるかチェックします。
//        if (contactKeyBo.getScCd() != NullValueConstants.INT_NULL) {
//            scCd = Integer.toString(contactKeyBo.getScCd());
//        }
//        if (comboFlg) {
//            comboFlg = chkList(contactKeyBo.getServCntResultList(), scCd.trim().trim(), ContactListKeyGetBO.SC_CD);
//        }
//
//        // ビルコンボに該当する情報があるかチェックします。
//        if (contactKeyBo.getBillId() != null) {
//            billId = contactKeyBo.getBillId();
//        }
//        if (comboFlg) {
//            comboFlg = chkList(contactKeyBo.getBillCntResultList(), billId.trim(), ContactListKeyGetBO.BILL_ID);
//        }
//
//        // お客様連絡先一覧（設備）およびメーカ連絡先一覧からの遷移以外の場合は
//        // ここでチェックを行います。
//        if (comboRenrakuKbn == SophiaRenrakuKbnCdConstants.CUSTOMER && paramCp.getSotiId() == null
//          || comboRenrakuKbn == SophiaRenrakuKbnCdConstants.NTTFFE_INDIVIDUAL
//          || comboRenrakuKbn == SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION
//          || comboRenrakuKbn == SophiaRenrakuKbnCdConstants.EPC) {
//            if (comboFlg) {
//                return;
//            } else {
//                initContcListFlag = false;
//                return;
//            }
//        }
//        // フロアコンボに該当する情報があるかチェックします。
//        if (contactKeyBo.getFloorCd() != NullValueConstants.INT_NULL) {
//            floorCd = Integer.toString(contactKeyBo.getFloorCd());
//        }
//        if (comboFlg) {
//            comboFlg = chkList(contactKeyBo.getFloorCntResultList(), floorCd.trim(), ContactListKeyGetBO.FLOOR_CD);
//        }
//
//        // 設備・号器コンボに該当する情報があるかチェックします。
//        if (contactKeyBo.getSotiId() != null) {
//            sotiId = contactKeyBo.getSotiId();
//        }
//        if (comboFlg) {
//            comboFlg = chkList(contactKeyBo.getSetubiGoukiCntResultList(), sotiId.trim(), ContactListKeyGetBO.SOTI_ID);
//        }
//
//        // お客様連絡先一覧（設備）およびメーカ連絡先一覧からの遷移の場合は
//        // ここでチェックを行います。
//        if ((comboRenrakuKbn == SophiaRenrakuKbnCdConstants.CUSTOMER && paramCp.getSotiId() != null
//          || comboRenrakuKbn == SophiaRenrakuKbnCdConstants.MAKER)
//          && !comboFlg) {
//            initContcListFlag = false;
//            return;
//        }
//        return;
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 指定されたパラメータがコンボ情報に存在するかチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0038 MA 対応により追加。</p>
     * @param comboLst コンボ情報
     * @param dispCd パラメータで指定されたコンボにデフォルト表示する情報
     * @param mapKey マップ情報を検索するキー
     * @return デフォルトで表示する情報が存在するか判定するフラグ
     */
    private boolean chkList(List comboLst, String dispCd, String mapKey) {
      // IV-V1-2-1 削除開始
//        // 戻り値
//        boolean comboFlg = false;
//
//        // コンボ情報に該当情報が存在するかチェックします。
//        if (comboLst != null && comboLst.size() > 0) {
//            for (int i = 0; i < comboLst.size(); i++) {
//                Map wkMap = (Map)comboLst.get(i);
//                String wkcode = wkMap.get(mapKey).toString();
//                if (dispCd != null && dispCd.length() > 0 && dispCd.equals(wkcode.trim())) {
//                    comboFlg = true;
//                    break;
//                }
//            }
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return comboFlg;
      return true;
    }
}

/*
 * $Log: ContactListCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
