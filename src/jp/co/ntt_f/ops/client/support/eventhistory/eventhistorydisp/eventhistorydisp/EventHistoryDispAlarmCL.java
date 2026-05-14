package jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp;

//IV-V1-2-1 追加開始
import java.awt.Color;
import java.awt.Point;
//IV-V1-2-1 追加終了
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
//IV-V1-2-1 追加開始
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;
//IV-V1-2-1 追加終了
// CWK2-0066SI4 修正行
//import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
// CWK2-0040SI4 修正開始
//import java.util.Arrays;
//import java.util.Comparator;
// CWK2-0040SI4 修正終了
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.swing.BorderFactory;
//IV-V1-2-1 追加開始
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
//IV-V1-2-1 追加終了

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// CWK2-0074SP 追加開始
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
// CWK2-0074SP 追加終了
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.control.ICsMessageListener;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
// CWK2-0143 FC 追加行
import jp.co.ntt_f.ops.client.base.gui.IParentFrameIconifiedControl;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
// CWK2-0248 SI4 追加行
import jp.co.ntt_f.ops.client.base.gui.adapter.ContentPaneComponentAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
//IV-V1-2-1 修正行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
//IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataView;
//IV-V1-2-1 削除終了
//IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
//IV-V1-2-1 削除終了
//IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellRange;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
//IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
//IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
//IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// CWK2-0051PT2 修正行
// IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.common.transitioncontrol.AlreadyCreatedException;
//import jp.co.ntt_f.ops.client.common.transitioncontrol.FrameFactory;
//import jp.co.ntt_f.ops.client.common.transitioncontrol.TransitionException;
//IV-V1-2-1 削除終了
//import jp.co.ntt_f.ops.client.common.util.misc.MenuIndicatorUtil;
// CWK2-0051PT2 修正行
// CWK2-0040SI4 追加開始
import jp.co.ntt_f.ops.client.operation.equipinfoget.checkinfodisp.checkinfodisp.CheckInfoDispCL;
import jp.co.ntt_f.ops.client.operation.equipinfoget.checkinfodisp.checkinfodisp.CheckInfoDispCP;
// CWK2-0040SI4 追加終了
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IMsgDialogCallBack;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
// IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCL;
//import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCP;
// IV-V1-2-1 削除終了
// CWK2-0051PT2 削除行
//import jp.co.ntt_f.ops.client.support.control.SupportCsMessageDispatcher;
import jp.co.ntt_f.ops.client.support.eventhistory.common.EventHistoryComProcess;
import jp.co.ntt_f.ops.client.support.eventhistory.common.EventHistoryDispFormat;
import jp.co.ntt_f.ops.client.support.eventhistory.common.SupportHistoryAddEdit;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistoryFileOutput;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfo.SupportInfoCL;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
// CWK2-0250PT2 追加開始
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
// CWK2-0250PT2 追加終了
// CWK2-0040SI4 修正行
//import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorydisp.eventhistorydisp.SupportInfoEntryChgBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventAlarmConfirmInfoGetBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchDataBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellBorder;
//import com.klg.jclass.table.JCCellRange;
// CWK2-0025FC 追加開始
//import com.klg.jclass.table.JCSelectAdapter;
//import com.klg.jclass.table.JCSelectEvent;
// CWK2-0025FC 追加終了
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了

/**
 * <p>[概 要] イベント履歴情報表示画面（警報）です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/02/08 CWK2-0052PT、CWK2-0574SI2 対応。
 *            2006/03/27 CWK2-0071SI4 対応。
 *            2006/04/05 CWK2-0066SI4 対応。
 *            2006/04/17 CWK2-0074SP 対応。
 *            2006/04/20 CWK2-0024FC 対応。
 *            2006/04/20 CWK2-0025FC 対応。
 *            2006/04/20 CWK2-0026FC 対応。
 *            2006/04/20 CWK2-0039SI4 対応。
 *            2006/05/01 CWK2-0083FC、CWK2-0141FC 対応。
 *            2006/05/08 CWK2-0251SI4 対応。
 *            2006/05/10 CWK2-0040SI4 対応。
 *            2006/06/05 CWK2-0082PT2 対応。
 *            2006/06/06 CWK2-0248SI4 対応。
 *            2006/06/06 CWK2-0143FC 対応。
 *            2006/07/04 CWK2-0051PT2 対応。
 *            2006/07/05 CWK2-0250PT2 対応。
 *            2026/03/13 IV-V1-2-1 対応。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信 初版
 * @author 2006/02/08 千葉 哲也 CWK2-0052PT、CWK2-0574SI2 バグ修正
 * @author 2006/03/27 千葉 哲也 CWK2-0071SI4 バグ修正
 * @author 2006/04/05 千葉 哲也 CWK2-0066SI4 バグ修正
 * @author 2006/04/17 山口 優 CWK2-0074SP 対応
 * @author 2006/04/20 山口 優 CWK2-0024FC 対応
 * @author 2006/04/20 山口 優 CWK2-0025FC 対応
 * @author 2006/04/20 山口 優 CWK2-0026FC 対応
 * @author 2006/04/20 山口 優 CWK2-0039SI4 対応
 * @author 2006/05/01 山口 優 CWK2-0083FC 対応
 * @author 2006/05/01 山口 優 CWK2-0141FC 対応
 * @author 2006/05/08 山口 優 CWK2-0251SI4 対応
 * @author 2006/05/10 千葉 哲也 CWK2-0040SI4 診断情報表示部分修正
 * @author 2006/06/05 山口 優 CWK2-0082PT2 警報確認取得項目変更
 * @author 2006/06/06 相原 淳二 CWK2-0248SI4 対応
 * @author 2006/06/06 相原 淳二 CWK2-0143FC 対応
 * @author 2006/07/04 西村 正英 CWK2-0051PT2 対応
 * @author 2006/07/05 山口 優 CWK2-0250PT2 警報画面表示日時対応
 * @author 2026/03/13 竹村 昇丸 IV-V1-2-1 変更
 */
public class EventHistoryDispAlarmCL extends AbstractSupportFrame
// CWK2-0143 FC 追加開始
//        implements ICsMessageListener, IParameterReceiver, IMessageReceiver, IMsgDialogCallBack {
        implements ICsMessageListener, IParameterReceiver, IMessageReceiver, IMsgDialogCallBack, IParentFrameIconifiedControl {
// CWK2-0143 FC 追加終了
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryDispAlarmCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDにイベント履歴情報表示画面の画面IDを設定します。
     */
    private static final String FUNCTION_ID = "H010200";

    /**
     * 機能名にEventHistoryDispAlarmCLの画面名を設定します。
     */
    private static final String FUNCTION_NAME = "イベント履歴情報表示画面（警報）";

    /**
     * 機能名にEventHistoryDispAlarmCLの画面名を設定します。
     */
    private static final String TITLE = "イベント履歴情報表示";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EventHistoryDispAlarmCL.class);

    /**
     * コンテントペインです。
     */
    private BasePanel jContentPane = null;

    /**
     * 再検索ボタンです。
     */
    private BaseButton searchButton = null;
    // IV-V1-2-1 削除開始
    ///**
    // * 連絡・配信ボタンです。
    // */
    //private BaseButton reportButton = null;
    // IV-V1-2-1 削除終了
    /**
     * 対応発行/対応履歴追加ボタンです。
     */
    private BaseButton supportButton = null;

    /**
     * ファイル出力ボタンです。
     */
    private BaseButton outputButton = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * 行が選択されていない場合のメッセージＩＤです。
     */
    private static final String ERROR_SELECT_ROWS = "CH00005";

    /**
     * 登録処理結果のメッセージＩＤです。
     */
    private static final String RESULT_MESSAGE = "CH00006";

    /**
     * ファイル出力が失敗した場合のメッセージＩＤです。
     */
    private static final String ERROR_CSV_OUT = "CZ00112";

    // CWK2-0074SP 追加開始
    /**
     * 選択数上限値エラーのメッセージＩＤです。
     */
    private static final String SELECT_UPPER_LIMIT_ERROR = "CH00010";
    // CWK2-0074SP 追加終了

    // CWK2-0039SI4 追加開始
    /**
     * 東西OPC識別CD不正エラーのメッセージＩＤです。
     */
    private static final String OPC_SBT_CD_ERROR = "CH00011";
    // CWK2-0039SI4 追加終了

    /**
     * ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * イベント履歴情報表示テーブルです。
     */
    private BaseTable tableEventHistoryDisp = null;

    /**
     * イベント履歴情報表示バッファテーブルです。
     */
    private BaseTable bufferTableEventHistoryDisp = null;

    /**
     * テーブルカラムヘッダのデータです。
     */
    private static final String[][] TABLE_COLUMN_HEDAER = {
    	    //IV-V1-2-1 修正開始
            //{"", "エリア"
            //    + ClientUtil.LINE_SEPARATOR + "県域"  + ClientUtil.LINE_SEPARATOR + "サービスセンタ",
            //  "ビル",
            //  "設備・号器"
            //  + ClientUtil.LINE_SEPARATOR + "資産管理会社"  + ClientUtil.LINE_SEPARATOR + "設備状態",
            //  "警報種別", "詳細情報", "", "", "", "", "", "", "", "", "停電原因",
            //    "", "警報確認１", "", "", "警報確認２", "", "", "警報確認３", "", "", "警報確認４", "", "", "警報確認５", "", ""},
            {"", "エリア",
                "ビル", "設備・号器","警報種別", "", "", "", "", "", "", "", "", "", "",
                    "", "", "", "警報確認１", "", "", "警報確認２", "", "", "警報確認３", "", "", "警報確認４", "", "", "警報確認５"},
            //{"イベント", "", "資産管理会社", "", "警報内容", "", "", "診断", "遠隔", "警報", "停電", "放電中", "通信異常", "Ｂ系", "",
            //        "警報画面", "確認日時",
            {"イベント", "県域", "資産管理会社", "資産管理会社", "警報内容", "詳細情報", "", "診断", "遠隔", "警報", "停電", "放電中", "通信異常", "Ｂ系", "停電原因",
                    "警報画面", "",
                    // CWK2-0082PT2 修正開始
//                    "端末名称"  + ClientUtil.LINE_SEPARATOR + "ＩＰアドレス", "会社", "確認日時",
//                    "端末名称"  + ClientUtil.LINE_SEPARATOR + "ＩＰアドレス", "会社", "確認日時",
//                    "端末名称"  + ClientUtil.LINE_SEPARATOR + "ＩＰアドレス", "会社", "確認日時",
//                    "端末名称"  + ClientUtil.LINE_SEPARATOR + "ＩＰアドレス", "会社", "確認日時",
//                    "端末名称"  + ClientUtil.LINE_SEPARATOR + "ＩＰアドレス", "会社"},
                    //"端末種別"  + ClientUtil.LINE_SEPARATOR + "ＩＰアドレス", "会社", "確認日時",
                    //"端末種別"  + ClientUtil.LINE_SEPARATOR + "ＩＰアドレス", "会社", "確認日時",
                    //"端末種別"  + ClientUtil.LINE_SEPARATOR + "ＩＰアドレス", "会社", "確認日時",
                    //"端末種別"  + ClientUtil.LINE_SEPARATOR + "ＩＰアドレス", "会社", "確認日時",
                    //"端末種別"  + ClientUtil.LINE_SEPARATOR + "ＩＰアドレス", "会社"},
                    "端末種別", "会社", "",
                    "端末種別", "会社", "",
                    "端末種別", "会社", "",
                    "端末種別", "会社", "",
                    "端末種別", "会社"},
                    // CWK2-0082PT2 修正終了
            //{"日時", "", "フロア", "", "対応分類", "", "", "情報", "試験", "マスク", "マスク", "マスク", "マスク", "マスク", "", "表示日時",
            //        "", "", "部署", "", "", "部署", "", "", "部署", "",
            //        "", "部署", "", "", "部署"},
            {"日時", "サービスセンタ", "フロア", "設備状態", "対応分類", "", "", "情報", "試験", "マスク", "マスク", "マスク", "マスク", "マスク", "", "表示日時",
                      "確認日時", "ＩＰアドレス", "部署", "確認日時", "ＩＰアドレス", "部署", "確認日時", "ＩＰアドレス", "部署", "確認日時",
                      "ＩＰアドレス", "部署", "確認日時", "ＩＰアドレス", "部署"},
    	    //IV-V1-2-1 修正終了
            {"", "", "ＲＥ状態", "", "発生／復旧", "", "", "", "", "", "", "", "", "", "", "",
                    "", "", "担当者", "", "", "担当者", "", "", "担当者", "", "", "担当者", "", "", "担当者"}
    };

    // CWK2-0026FC 修正開始
//    /**
//     * テーブルカラムの幅です。
//     */
//    private static final int[] COLUMN_WIDTH = {85, 126, 370, 250, 190, 790, 26,
//                                                60, 70, 60, 60, 60, 60, 60, 140, 85,
//                                                85, 250, 370, 85, 250, 370, 85, 250,
//                                                370, 85, 250, 370, 85, 250, 370};
    /**
     * テーブルカラムの幅です。
     */
    private static final int[] COLUMN_WIDTH = {85, 126, 260, 250, 190, 790, 26,
                                                60, 70, 60, 60, 60, 60, 60, 140, 85,
                                                85, 250, 370, 85, 250, 370, 85, 250,
                                                370, 85, 250, 370, 85, 250, 370};
    // CWK2-0026FC 修正終了

    /**
     * テーブルカラムデータデータです。
     */
    private ArrayList tableColumnDataList = null;

    /**
     * テーブルカラムヘッダの数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    /**
     * 表示可能最大行数です。
     */
    private static final int MAX_TABLE_ROW  = 22;

    /**
     * データ追加時の改行数です。
     */
    private static final int INCREMENT_GAP = 1;

    /**
     * １行の高さ(ヘッダ）です。
     */
    private static final int ROW_HEIGHT_HEADER = 21;

    // CWK2-0051PT2 削除開始
//    /**
//     * 1行の最大文字数です。
//     */
//    private static final int MAX_ROW_STR_LEN = 130;
    // CWK2-0051PT2 削除終了

    /**
     * 親画面です。
     */
    private AbstractFrame parentFrame = null;

    /**
     * 前画面からのパラメータです。
     */
    private EventHistoryDispCP cp = null;

    /**
     * イベント履歴データ格納用リストです。
     * BOが格納されます。
     */
    private ArrayList evnetHistoryDataList = null;

    // 列の定数です。
    /**
     * イベント日時の列インデックスです。
     */
    private static final int COL_EVENT_DT = 0;

    /**
     * エリアの列インデックスです。
     */
    private static final int COL_EREA = 1;

    /**
     * ビルの列インデックスです。
     */
    private static final int COL_BILL = 2;

    /**
     * 設備の列インデックスです。
     */
    private static final int COL_SETSUBI = 3;

    /**
     * 警報種別の列インデックスです。
     */
    private static final int COL_ALARM = 4;

    /**
     * 詳細情報の列インデックスです。
     */
    private static final int COL_DETAILS = 5;

    /**
     * セルボタンの列インデックスです。
     */
    private static final int COL_CELL_BUTTON = 6;

    /**
     * 診断情報の列インデックスです。
     */
    private static final int COL_SINDAN = 7;

    /**
     * 遠隔試験の列インデックスです。
     */
    private static final int COL_ENSIKEN = 8;

    /**
     * 警報マスクの列インデックスです。
     */
    private static final int COL_KEIHO_MSK = 9;

    /**
     * 停電マスクの列インデックスです。
     */
    private static final int COL_TIDEN_MSK = 10;

    /**
     * 放電中マスクの列インデックスです。
     */
    private static final int COL_HOUDEN_MSK = 11;

    /**
     * 通信異常診断マスクの列インデックスです。
     */
    private static final int COL_TUSHINC_MSK = 12;

    /**
     * Ｂ系マスクの列インデックスです。
     */
    private static final int COL_BKEI_MSK = 13;

    /**
     * 停電原因の列インデックスです。
     */
    private static final int COL_TIDENGEIN = 14;

    /**
     * 警報画面表示日時の列インデックスです。
     */
    private static final int COL_YOKUKAI_MDT = 15;

    /**
     * 警報確認１(確認日時)の列インデックスです。
     */
    private static final int COL_KAKUNIN_MDT1 = 16;

    //IV-V1-2-1 追加開始
    /**
     * 警報確認１(端末種別)の列インデックスです。
     */
    private static final int COL_KAKU_SYUBETSU_NM1 = 17;
    //IV-V1-2-1 追加終了

    /**
     * 警報確認１(会社)の列インデックスです。
     */
    private static final int COL_KAKU_COMP_NM1 = 18;

    /**
     * 警報確認２(確認日時)の列インデックスです。
     */
    private static final int COL_KAKUNIN_MDT2 = 19;

    //IV-V1-2-1 追加開始
    /**
     * 警報確認２(端末種別)の列インデックスです。
     */
    private static final int COL_KAKU_SYUBETSU_NM2 = 20;
    //IV-V1-2-1 追加終了

    /**
     * 警報確認２(会社)の列インデックスです。
     */
    private static final int COL_KAKU_COMP_NM2 = 21;

    /**
     * 警報確認３(確認日時)の列インデックスです。
     */
    private static final int COL_KAKUNIN_MDT3 = 22;

    //IV-V1-2-1 追加開始
    /**
     * 警報確認３(端末種別)の列インデックスです。
     */
    private static final int COL_KAKU_SYUBETSU_NM3 = 23;
    //IV-V1-2-1 追加終了

    /**
     * 警報確認３(会社)の列インデックスです。
     */
    private static final int COL_KAKU_COMP_NM3 = 24;

    /**
     * 警報確認４(確認日時)の列インデックスです。
     */
    private static final int COL_KAKUNIN_MDT4 = 25;

    //IV-V1-2-1 追加開始
    /**
     * 警報確認４(端末種別)の列インデックスです。
     */
    private static final int COL_KAKU_SYUBETSU_NM4 = 26;
    //IV-V1-2-1 追加終了

    /**
     * 警報確認５(会社)の列インデックスです。
     */
    private static final int COL_KAKU_COMP_NM4 = 27;

    /**
     * 警報確認５(確認日時)の列インデックスです。
     */
    private static final int COL_KAKUNIN_MDT5 = 28;

    //IV-V1-2-1 追加開始
    /**
     * 警報確認５(端末種別)の列インデックスです。
     */
    private static final int COL_KAKU_SYUBETSU_NM5 = 29;
    //IV-V1-2-1 追加終了

    /**
     * 警報確認５(会社)の列インデックスです。
     */
    private static final int COL_KAKU_COMP_NM5 = 30;

    // 行の定数です。
    /**
     * １行目のインデックスです。
     */
    private static final int ROW_0 = 0;

    /**
     * ２行目のインデックスです。
     */
    private static final int ROW_1 = 1;

    /**
     * ３行目のインデックスです。
     */
    private static final int ROW_2 = 2;

    /**
     * ４行目のインデックスです。
     */
    private static final int ROW_3 = 3;

    /**
     * デフォルトの行数です。
     */
    private static final int DEF_MIN_ROW = 3;

    /**
     * デフォルトの行数です。
     */
    private static final int DEF_MAX_ROW = 4;

    // CWK2-0251SI4 削除開始
//    /**
//     * 定数０です。
//     */
//    private static final int ZERO = 0;
    // CWK2-0251SI4 削除終了

    // 詳細情報表示用変数です。
    /**
     * ヘッダーの区切り文字です。
     */
    private static final String SEPARATOR_HEADER = ":";

    /**
     * 定数「-（半角）」です。
     */
    private static final String STR_NULL_HALF = "-";

    /**
     * 定数「－（全角）」です。
     */
    private static final String STR_NULL = "－";

    /**
     * 発生・復旧フラグの表示項目です。
     */
    private static final String[] HE_HU_FLG_STR = {"復旧", "発生"};

    // CWK2-0141FC 修正開始
//    /**
//     * 試験中フラグの表示項目です。
//     */
//    private static final String[] SIKEN_FLG_STR = {"未試験", "試験中"};
//
//    /**
//     * 遠隔試験中フラグの表示項目です。
//     */
//    private static final String[] ENK_SIKEN_FLG_STR = {"試験未実施", "試験実施中"};
//
//    /**
//     * マスク中フラグの表示項目です。
//     */
//    private static final String[] MASK_FLG_STR = {"通常", "マスク中"};
//
//    /**
//     * 停電マスク中フラグの表示項目です。
//     */
//    private static final String[] TIDEN_MASK_FLG_STR = {"通常", "マスク中"};
//
//    /**
//     * 放電マスク中フラグの表示項目です。
//     */
//    private static final String[] HOUDEN_MASK_FLG_STR = {"通常", "マスク中"};
    /**
     * 試験中フラグの表示項目です。
     */
    private static final String[] SIKEN_FLG_STR = {STR_NULL, "試験中"};

    /**
     * 遠隔試験中フラグの表示項目です。
     */
    private static final String[] ENK_SIKEN_FLG_STR = {STR_NULL, "試験中"};

    /**
     * マスク中フラグの表示項目です。
     */
    private static final String[] MASK_FLG_STR = {STR_NULL, "マスク中"};

    /**
     * 停電マスク中フラグの表示項目です。
     */
    private static final String[] TIDEN_MASK_FLG_STR = {STR_NULL, "マスク中", "判断前"};

    /**
     * 放電マスク中フラグの表示項目です。
     */
    private static final String[] HOUDEN_MASK_FLG_STR = {STR_NULL, "マスク中", "判断前"};
    // CWK2-0141FC 修正終了

    /**
     * 警報マスク設定の表示項目です。
     */
    private static final String[] KEIHO_MASK_STR = {"対象外", "対象", "中断"};

    /**
     * 停電マスク設定の表示項目です。
     */
    private static final String[] TIDEN_MASK_STR = {"対象外", "対象", "解除"};

    /**
     * エンジンの表示項目です。
     */
    private static final String[] ENGINE_FLG_STR = {"無", "有", "有（共有）", "無（共有）"};

    /**
     * CSV処理区分の警報です。
     */
    private static final int CSV_SYORI_ALARM = 1;

    /**
     * メイン行のヘッダー行数です。
     */
    private static final int MAIN_HEADER_ROW = 4;

    // CWK2-0074SP 追加開始
    /**
     * 選択できる上限値(デフォルト値:500)です。
     */
    private static int selectUpperLimit = 500;
    // CWK2-0074SP 追加終了

    /**
     * 前画面を消すかどうかのフラグです。
     */
    private boolean parentFrameDelFlg = true;

    /**
     * ダイアログ表示フラグです。
     */
    protected boolean dialogShowFlag = false;

    /**
     * ダイアログです。
     */
    protected BaseDialog theDialog;

    //IV-V1-2-1 追加開始
    /**
     * テーブル用スクロールペインです。
     */
    private JScrollPane sPane;
    
    /**
     * テーブルヘッダです。
     */
    private BaseTable headerTable = null;

    /**
     * 行列の境界値です。
     */
    private static final int ROW_COLUMN_ERROR = -999;
    //IV-V1-2-1 追加終了

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) { }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親画面
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame,
            Object newParameter) {
        // 画面間パラメータを格納します。
        parentFrame = newParentFrame;
        // 親画面を使用不可にします。
        parentFrame.setEnabled(false);
        // フレームを取得する以外は同様の処理です。
        receiveParameter(newParameter);
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(Object newParameter) {

        cp = (EventHistoryDispCP)newParameter;
        // テーブルの選択方法、表示を設定します
        setEventTableSelectionPolicy();
        // ボタンの活性／非活性
        if (cp.getGamenFlg() == EventHistoryDispCP.GAMEN_FLG_BASIC
                || cp.getGamenFlg() == EventHistoryDispCP.GAMEN_FLG_HISTORY) {
            //IV-V1-2-1 削除行
            //getReportButton().setEnabled(false);
            getOutputButton().setEnabled(false);
        } else {
            //IV-V1-2-1 削除行
            //getReportButton().setEnabled(true);
            getOutputButton().setEnabled(true);
        }

        // イベント履歴情報表示テーブルの更新を非同期で行う為のスレッドを生成
        EventHistoryDispTableUpdThread thread = new EventHistoryDispTableUpdThread(this);
        thread.setPriority(4);
        // イベント履歴情報表示テーブルの更新を非同期で行う為のスレッドを開始
        thread.start();
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 画面終了処理の前に、画面生成時に登録した CS 間メッセージのリスナーを削除します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

        if (parentFrame != null && parentFrameDelFlg) {
            // 閉じる時
            // 親画面を消します。
            parentFrame.setVisible(false);
            parentFrame.closeActionPerformed();
        } else {
            // 再検索時
            // 検索条件設定画面のロックを解除
            parentFrame.setEnabled(true);
            parentFrame.toFront();
            this.toBack();
            // CWK2-0040SI4 修正行
            ((EventHistorySrchCL)parentFrame).releaseDispCL(EventHistorySrchDataBO.LIST_PTN_ALARM);
        }
        // フレームを破棄
        dispose();
    }

    /**
     * <p>[概要]サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param message メッセージ受信通知
     */
    public void csMessageArrived(ICsMessage message) { }

    /**
     * <p>[概 要] サーバからのレスポンスメッセージを受信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message レスポンスメッセージ
     */
    public void receiveMessage(ICsMessage message) {
        // 登録処理が正常に行われた場合、メッセージを表示します。
        if (message.isProcessResultNormal()) {
            SupportInfoEntryChgBO res = (SupportInfoEntryChgBO)message;
            String successCount = String.valueOf(res.getSuccessCount());
            String failureCount = String.valueOf(res.getFailureCount());
            errorDialog(RESULT_MESSAGE, new String[]{successCount, failureCount});

            // 対応情報詳細画面の再表示
            if (parentFrame instanceof EventHistorySrchCL) {
                if (((EventHistorySrchCL) parentFrame).getParentFrame() instanceof SupportInfoCL) {
                    ((SupportInfoCL) ((EventHistorySrchCL) parentFrame).getParentFrame()).doRefreshAction(false);
                }
            }
        }
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EventHistoryDispAlarmCL() {
        //IV-V1-2-1 修正行
        //super(true, true, 1024);
        super(true, true, 1024 + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT);
        initialize();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i 引数
     */
    public EventHistoryDispAlarmCL(int i) {
        //IV-V1-2-1 修正行
        //super(true, true, 1024);
        super(true, true, 1024 + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT);
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        // 機能IDを設定します。
        this.setFunctionId(FUNCTION_ID);
        // タイトルを設定します。
        this.setTitle(TITLE);
        // 実行時及び本番環境ではコメントアウト(VisualEditor編集用)
        //this.setBounds(0, 0, 1024, 690);
        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
        //IV-V1-2-1 修正行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1024, 700));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1024 + GraphicsUtil.WINDOW_MARGIN_LEFT
             + GraphicsUtil.WINDOW_MARGIN_RIGHT, 700 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        // CS間メッセージのリスナーを登録します。
//        SupportCsMessageDispatcher.getInstance().addCsMessageListener(this);

        this.setContentPane(getJContentPane());
        // フォーカストラヴァーサルポリシーを生成します。
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();

        // フォーカスオーダーを設定
        order.addOrderComponent(searchButton);
        //IV-V1-2-1 削除行
        //order.addOrderComponent(reportButton);
        order.addOrderComponent(outputButton);
        order.addOrderComponent(supportButton);
        order.addOrderComponent(closeButton);
        this.setFocusTraversalPolicy(order);

        // CWK2-0025FC 追加開始
        // 対応発行/対応履歴追加ボタン不活性
        supportButton.setEnabled(false);
        // CWK2-0025FC 追加終了

    }

    /**
     * <p>[概 要] コンテントペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンテントペイン
     */
    private BasePanel getJContentPane() {
        if (jContentPane == null) {
            jContentPane = new BasePanel();
            jContentPane.setLayout(null);
            jContentPane.add(getSearchButton(), null);
            //IV-V1-2-1 削除開始
            //jContentPane.add(getReportButton(), null);
            jContentPane.add(getOutputButton(), null);
            jContentPane.add(getSupportButton(), null);
            jContentPane.add(getCloseButton(), null);
    	      //IV-V1-2-1 削除開始
            //jContentPane.add(getTableEventHistoryDisp(), null);
            //jContentPane.add(getBufferTableEventHistoryDisp(), null);
            //IV-V1-2-1 削除終了
            
            //IV-V1-2-1 追加開始
            //テーブル用のスクロールペインを生成
            sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
            sPane.setLocation(12, 97);
            sPane.setSize(992,525);
            sPane.setViewport(new JViewport());
            sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPane.setBorder(new LineBorder(Color.BLACK,0));
            sPane.setVisible(true);

            //ヘッダーテーブル作成
            headerTable = createHeaderTable();
            headerTable.setLocation(12, 12);
            
            //ヘッダーテーブル用のスクロールペインを生成
            JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(12, 12);
            sPaneHeader.setSize(975, 85);
            sPaneHeader.setViewportView(headerTable);
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK,0));
            sPaneHeader.setVisible(true);
            jContentPane.add(sPaneHeader,null);

            //テーブルを作成
            getTableEventHistoryDisp();
            getBufferTableEventHistoryDisp();
            sPane.getHorizontalScrollBar().addAdjustmentListener(e->{
              headerTable.setLocation(-e.getValue(), headerTable.getLocation().y);
          });
            jContentPane.add(sPane,null);
            //IV-V1-2-1 追加終了

            // CWK2-0248 SI4 追加開始
            // コンテントペインコンポーネントリスナーを生成
            ContentPaneComponentAdapter cpca = new ContentPaneComponentAdapter();
            // 描画する領域の高さを設定
            cpca.setViewHeight(670);
            // ヘッダ区画の高さを設定
            //IV-V1-2-1 修正行
            //cpca.setHeaderHeight(12);
            cpca.setHeaderHeight(97);
            // リサイズコンポネント区画の最低描画の高さを設定
            cpca.setMinimumResizeHeight(0);
            // フッタ区画の高さを設定
            cpca.setFooterHeight(40);
            // リサイズと再配置するコンポーネントを登録
            cpca.addResizeComponent(getTableEventHistoryDisp());
            cpca.addResizeComponent(getBufferTableEventHistoryDisp());
            //IV-V1-2-1 追加行
            cpca.addResizeComponent(sPane);
            // 再配置するコンポーネントを登録(リサイズしない)
            cpca.addRelocationComponent(getSearchButton());
            //IV-V1-2-1 削除開始
            //cpca.addRelocationComponent(getReportButton());
            cpca.addRelocationComponent(getOutputButton());
            cpca.addRelocationComponent(getSupportButton());
            cpca.addRelocationComponent(getCloseButton());
            // メインパネルにコンテントペインコンポーネントリスナーを登録
            jContentPane.addComponentListener(cpca);
            // CWK2-0248 SI4 追加終了
        }
        return jContentPane;
    }

    /**
     * <p>[概 要] テーブルの選択方法を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setEventTableSelectionPolicy() {
        // 画面フラグ (０：他画面 １：対応基本 ２：対応履歴)により選択行を制御します。
        if (cp.getGamenFlg() == EventHistoryDispCP.GAMEN_FLG_BASIC) {
            // 単行選択を設定します。
            //IV-V1-2-1 修正開始
            //tableEventHistoryDisp.setSelectionPolicy(JCTableEnum.SELECT_SINGLE);
            tableEventHistoryDisp.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            //bufferTableEventHistoryDisp.setSelectionPolicy(JCTableEnum.SELECT_SINGLE);
            bufferTableEventHistoryDisp.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            //IV-V1-2-1 修正終了
            // ボタンの文言を設定します。
            supportButton.setText("対応発行");
        } else if (cp.getGamenFlg() == EventHistoryDispCP.GAMEN_FLG_HISTORY) {
            // 複数範囲選択を設定します。
            //IV-V1-2-1 修正開始
            //tableEventHistoryDisp.setSelectionPolicy(JCTableEnum.SELECT_MULTIRANGE);
            tableEventHistoryDisp.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
            //bufferTableEventHistoryDisp.setSelectionPolicy(JCTableEnum.SELECT_MULTIRANGE);
            bufferTableEventHistoryDisp.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
            //IV-V1-2-1 修正終了
            // ボタンの文言を設定します。
            supportButton.setText("対応履歴追加");
        } else {
            // 選択なしを設定します。
            //IV-V1-2-1 修正開始
            //tableEventHistoryDisp.setSelectionPolicy(JCTableEnum.SELECT_NONE);
            tableEventHistoryDisp.setRowSelectionAllowed(false);
            //bufferTableEventHistoryDisp.setSelectionPolicy(JCTableEnum.SELECT_NONE);
            bufferTableEventHistoryDisp.setColumnSelectionAllowed(false);
            //IV-V1-2-1 修正終了
            supportButton.setVisible(false);
        }

        // CWK2-0025FC 追加開始
        if (!supportButton.isVisible()) {
            return;
        }
        //IV-V1-2-1 削除開始
        // リスナー追加処理
        //bufferTableEventHistoryDisp.addSelectListener(new JCSelectAdapter() {
        //    public void select(JCSelectEvent e) {
        //        if (bufferTableEventHistoryDisp.isVisible()) {
        //            // 対応発行/対応履歴追加の活性制御をします。
        //            boolean supportBtnFlg = false;
        //            if (e.getAction() == JCSelectEvent.ADD || e.getAction() == JCSelectEvent.EXTEND) {
        //                supportBtnFlg = true;
        //
        //            } else if (e.getAction() == JCSelectEvent.DESELECT) {
        //                List selectRowList = getSelectRow();
        //                if (!selectRowList.isEmpty() && selectRowList.size() > 0) {
        //                    supportBtnFlg = true;
        //                }
        //            }
        //            supportButton.setEnabled(supportBtnFlg);
        //        }
        //    }
        //});
        //IV-V1-2-1 削除終了
        // CWK2-0025FC 追加終了
    }

    /**
     * <p>[概 要] 各画面パラメータを画面表示用、他画面よびだし用のListに格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果をマージソートした結果
     */
    public ArrayList setEvnetHistoryDataList() {
        // CWK2-0066SI4 修正開始
        // イベント履歴一時格納用リストです。
//        ArrayList tmpEventList = new ArrayList();
        // 警報一時格納用リストです。
        ArrayList tmpKeihoList = new ArrayList();
        // CWK2-0066SI4 修正終了
        // 警告（復旧）一時格納用リストです。
        ArrayList restorationList = null;

        // CWK2-0066SI4 修正開始
        // 警報（発生）一時格納用リストです。
        ArrayList outbreakList = null;
        // 診断情報（親監視装置）一時格納用リストです。
        ArrayList sindanTempList = null;
        // 警報マスク一時格納用リストです。
        ArrayList maskTempList = null;
        // CWK2-0066SI4 修正終了

        // 診断情報（子監視装置）一時格納用リストです。
        // CWK2-0040SI4 修正行
        ArrayList sindanKoTempList = null;

        // イベント履歴のBOです。
        EventHistorySrchDataBO dataBo = null;
        // 一時格納用リストです。
        ArrayList alDataBoTmp = null;

        // 出力条件を取得します。
        int outputCondition = cp.getOutputCondition();

        // 警報履歴項目です。
        alDataBoTmp = (ArrayList)cp.getEventAlarmHistoryGetList();
        if (alDataBoTmp != null) {
            // CWK2-0066SI4 修正開始
            // 発生警報一時格納用リストです。
            outbreakList = new ArrayList();
            // 復旧警報一時格納用リストです。
            restorationList = new ArrayList();
            // CWK2-0066SI4 修正終了

            for (int i = 0; i < alDataBoTmp.size(); i++) {

                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);

                // 警報履歴項目のイベント区分を設定します
                setAlarmHistoryEventKbn(dataBo);

                // CWK2-0066SI4 修正開始
//                // 出力条件（③発生・復旧ペアで発生時間による時系列）の場合。
//                if (outputCondition == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
//                    // 発生の場合は通常のListに格納します。
//                    if (dataBo.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
//                        // CWK2-0066SI4 修正行
//                        // ソートキーを設定
//                        dataBo.setSortKey(getSortKey(dataBo.getEventDt(), dataBo.getHeHuFlg()));
//                        // Listに格納します。
//                        tmpEventList.add(dataBo);
//                    // 復旧の場合は、復旧のリストに格納します。
//                    } else if (dataBo.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
//                        // Listに格納します。
//                        restorationList.add(dataBo);
//                    } else {
//                        // 発生復旧エラーです。
//                        if (MHH.isDebug()) {
//                            MHH.debug("発生／復旧フラグエラーです。" + dataBo.getKeihoId());
//                        }
//                    }
//                // 出力条件がペア以外の場合です。
//                } else {
//                    // Listに格納します。
//                    tmpEventList.add(dataBo);
//                }

                // 出力条件が出力条件（①発生・復旧時間での時系列）の場合。
                if (outputCondition == EventHistoryDispCP.OUTPUT_HAHUDT_TIME_SERIES) {

                    // ソートキーを設定
                    // CWK2-0040SI4 修正開始
//                    dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
//                            dataBo.getEventDt(), dataBo.getKeihoId(),
//                                EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg()));
                    dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
                            dataBo.getEventDt(), dataBo.getKeihoId(),
                                EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg(),
                                EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                                EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                    // CWK2-0040SI4 修正終了
                    // Listに格納します。
                    outbreakList.add(dataBo);
                // 出力条件が出力条件（②警報画面表示時間での時系列）の場合。
                } else if (outputCondition == EventHistoryDispCP.OUTPUT_DISPDT_TIME_SERIES) {

                    // ソートキーを設定
                    // CWK2-0250PT2 修正開始
//                    if (dataBo.getYokukaiMdt() == null) {
                    if (dataBo.getYokukaiMdt() == null
                            || (dataBo.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE
                            && dataBo.getKeihoSistCd() == KeihoSistCdConstants.BIZ_RGLT)
                            || dataBo.getKeihousbtCd() == KeihouSbtCdConstants.DT
                            || dataBo.getKeihousbtCd() == KeihouSbtCdConstants.US
                            || dataBo.getKeihousbtCd() == KeihouSbtCdConstants.RE_TESTING) {
                    // CWK2-0250PT2 修正終了
                        // CWK2-0040SI4 修正開始
//                        dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
//                                dataBo.getEventDt(), dataBo.getKeihoId(),
//                                    EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg()));
                        dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
                                dataBo.getEventDt(), dataBo.getKeihoId(),
                                    EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg(),
                                    EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                                    EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                        // CWK2-0040SI4 修正終了
                    } else {
                        // CWK2-0040SI4 修正開始
//                        dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
//                                dataBo.getYokukaiMdt(), dataBo.getKeihoId(),
//                                    EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg()));
                        dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
                                dataBo.getYokukaiMdt(), dataBo.getKeihoId(),
                                    EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg(),
                                    EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                                    EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                        // CWK2-0040SI4 修正終了
                    }
                    // Listに格納します。
                    outbreakList.add(dataBo);
                } else {

                    // 発生の場合は通常のListに格納します。
                    if (dataBo.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                        // ソートキーを設定
                        // CWK2-0040SI4 修正開始
//                        dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
//                                dataBo.getEventDt(), dataBo.getKeihoId(),
//                                    EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg()));
                        dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
                                dataBo.getEventDt(), dataBo.getKeihoId(),
                                    EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg(),
                                    EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                                    EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                        // CWK2-0040SI4 修正終了
                        // Listに格納します。
                        outbreakList.add(dataBo);
                    // 復旧の場合は、復旧のリストに格納します。
                    } else if (dataBo.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                        // Listに格納します。
                        restorationList.add(dataBo);
                    }
                }
                // CWK2-0066SI4 修正終了
            }
        }

        // 警報マスク履歴項目です。
        alDataBoTmp = (ArrayList)cp.getEventAlarmMaskHistoryGetList();
        if (alDataBoTmp != null) {
            // CWK2-0066SI4 修正行
            // 警報マスク一時格納用リストです。
            maskTempList = new ArrayList();
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // 警報マスク履歴項目のイベント区分を設定します
                setAlarmMaskHistoryEventKbn(dataBo);
                // CWK2-0066SI4 修正開始
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
//                        dataBo.getEventDt(), dataBo.getKeihoId(),
//                            EventHistorySrchDataBO.S_KBN_BRN_MASK, dataBo.getHeHuFlg()));
                dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_KEIHO_ID,
                            EventHistorySrchDataBO.S_KBN_BRN_MASK, HeHuFlgConstants.RESTORATION,
                            EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                            EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
                // Listに格納します。
//                tmpEventList.add(dataBo);
                maskTempList.add(dataBo);
                // CWK2-0066SI4 修正終了
            }
        }

        // 診断情報のリストを画面間パラメータから取得します。
        alDataBoTmp = (ArrayList)cp.getSindanInfoGetList();
        if (alDataBoTmp != null) {
            // CWK2-0066SI4 修正行
            // 診断情報一時格納用リストです。
            // CWK2-0040SI4 修正開始
            sindanTempList   = new ArrayList();
            sindanKoTempList = new ArrayList();
            // CWK2-0040SI4 修正終了

            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // 診断項目のイベント区分を設定します
                setSindanInfoHistoryEventKbn(dataBo);
                // CWK2-0066SI4 修正開始
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
//                        dataBo.getEventDt(), dataBo.getKeihoId(),
//                            EventHistorySrchDataBO.S_KBN_BRN_SINDAN, dataBo.getHeHuFlg()));
                dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_KEIHO_ID,
                            EventHistorySrchDataBO.S_KBN_BRN_SINDAN, HeHuFlgConstants.RESTORATION,
                            dataBo.getShindanG(), dataBo.getSotiId(), dataBo.getKoSotiId()));
                // CWK2-0040SI4 修正終了

                // Listに格納します。
//                tmpEventList.add(dataBo);
                // CWK2-0040SI4 修正行
//                sindanTempList.add(dataBo);
                // CWK2-0066SI4 修正終了

                // CWK2-0040SI4 修正開始
                // 親監視装置の場合
                if (dataBo.getSotiId().equals(dataBo.getKoSotiId())) {
                    sindanTempList.add(dataBo);
                } else {
                    sindanKoTempList.add(dataBo);
                }
                // CWK2-0040SI4 修正終了
            }
        }

        // CWK2-0066SI4 修正開始
        // 画面表示情報がある場合、ソート処理を実行します。
//        if (tmpEventList != null && tmpEventList.size() > 0) {

            // CWK2-0066SI4 修正開始
//          // 発生警報リスト（警報マスク、診断情報含む）のソート処理を行います。
//          tmpEventList = sortDataList(tmpEventList, outputCondition);
//
//          // 出力条件（③発生・復旧ペアで発生時間による時系列）の場合の処理です。
//          if (outputCondition == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
//              // 警報（復旧）処理です。
//              if (restorationList != null && restorationList.size() > 0) {
//                  // 復旧警報リストのソート処理を行います。
//                  restorationList = sortDataList(restorationList, outputCondition);
//                  // 発生に紐づくように復旧を画面表示用のリストに設定します。
//                  tmpEventList = addRestorationDataList(tmpEventList, restorationList);
//              }
//          // 出力条件（②警報画面表示時間での時系列）の場合は、確認決定日時で並べ替えします。
//          } else if (outputCondition == EventHistoryDispCP.OUTPUT_DISPDT_TIME_SERIES) {
//              // 確認決定日時がNullのデータは、表示対象外とする。
//              tmpEventList = dellNullYokukaiMdtDataList(tmpEventList);
//          }

       // 検索結果が存在する場合
       // CWK2-0040SI4 修正行
       if ((restorationList != null && restorationList.size() > 0)
            || (outbreakList != null && outbreakList.size() > 0)
            || (sindanTempList != null && sindanTempList.size() > 0)
            || (sindanKoTempList != null && sindanKoTempList.size() > 0)
            || (maskTempList != null && maskTempList.size() > 0)) {

            // 警報のリストを設定
            // CWK2-0040SI4 修正行
            tmpKeihoList = EventHistoryComProcess.setKeihoList(
//                    outbreakList, restorationList, sindanTempList, maskTempList);
                            outbreakList, restorationList, sindanTempList, sindanKoTempList,
                                        maskTempList, EventHistorySrchDataBO.LIST_PTN_ALARM);

            // ソート処理を行います。
            tmpKeihoList = EventHistoryComProcess.sortDataList(tmpKeihoList);

            // 開放
            outbreakList    = null;
            restorationList = null;
            sindanTempList  = null;
            maskTempList    = null;
            // CWK2-0066SI4 修正終了
       }
       // CWK2-0066SI4 修正行
//       return tmpEventList;
       return tmpKeihoList;
    }

    /**
     * <p>[概 要] 確認決定日時がNullのデータを表示対象からはずします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0066SI4対応により削除。</p>
     * @param eventList イベント履歴のリスト
     * @return 確認決定日時がNullのデータを除いたリスト
     */
//    public ArrayList dellNullYokukaiMdtDataList(ArrayList eventList) {
//        // 返却用です。
//        ArrayList resultList = new ArrayList();
//
//        // 対応基本の情報を取得します。
//        for (int i = 0; i < eventList.size(); i++) {
//            EventHistorySrchDataBO dataBo = (EventHistorySrchDataBO)eventList.get(i);
//            // 確認決定日時がNullのデータは、表示対象外とする。
//            if (dataBo.getYokukaiMdt() != null) {
//                // イベント履歴のリストを格納します。
//                resultList.add(dataBo);
//            }
//        }
//        return resultList;
//    }

    /**
     * <p>[概 要] 発生に紐づく復旧のリストを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0066SI4対応により削除。</p>
     * @param eventList イベント履歴のリスト
     * @param restorationList 復旧のリスト
     * @return イベント履歴に復旧を追加したリスト
     */
//    public ArrayList addRestorationDataList(ArrayList eventList, ArrayList restorationList) {
//
//        int i = 0;
//        int j = 0;
//        ArrayList resultList = new ArrayList();
//        EventHistorySrchDataBO dataBo = null;
//        EventHistorySrchDataBO restorationBo = null;
//
//        // 対応基本の情報を取得します。
//        for (i = 0; i < eventList.size(); i++) {
//            dataBo = (EventHistorySrchDataBO)eventList.get(i);
//            // イベント履歴のリストを格納します。
//            resultList.add(dataBo);
//            for (j = 0; j < restorationList.size(); j++) {
//                restorationBo = (EventHistorySrchDataBO)restorationList.get(j);
//                // 発生の復旧警報IDがNULLの場合でなく、復旧の警報IDと合致するデータ
//                if (dataBo.getRecvId() != NullValueConstants.LONG_NULL
//                    && dataBo.getRecvId() == restorationBo.getKeihoId()) {
//                    // イベント履歴のリストを格納します。
//                   resultList.add(restorationBo);
//                }
//            }
//        }
//        return resultList;
//    }

    /**
     * <p>[概 要] リストをイベント日付で並び替えします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0066SI4対応により削除。</p>
     * @param list 並び替えをするリスト
     * @param outputCondition 出力条件
     * @return 並び替え後のリスト
     */
//    public ArrayList sortDataList(ArrayList list, int outputCondition) {
//        int length = list.size();
//        Object[][] array = new Object[length][2];
//
//        // ソート用に配列に格納します。
//        for (int i = 0; i < length; i++) {
//            EventHistorySrchDataBO dataBo = (EventHistorySrchDataBO)list.get(i);
//
//            // 出力条件（②警報画面表示時間での時系列）の場合は、確認決定日時で並べ替えします。
//            if (outputCondition == EventHistoryDispCP.OUTPUT_DISPDT_TIME_SERIES) {
//                array[i][0] = EventHistoryDispFormat.getDateFormat(dataBo.getYokukaiMdt());
//            // その他の場合は、発生・復旧時間で並べ替えします。
//            } else {
//                array[i][0] = EventHistoryDispFormat.getDateFormat(dataBo.getEventDt());
//            }
//
//            // BOを２番目に格納する。
//            array[i][1] = dataBo;
//        }
//
//        EventComparator comparator = new EventComparator();
//        // ソート実施
//        Arrays.sort(array, comparator);
//
//        // ソート結果をリストに設定します。
//        list = new ArrayList();
//        for (int i = 0; i < array.length; i++) {
//            list.add(array[i][1]);
//        }
//        return list;
//    }

    /**
     * <p>[概 要] 警報履歴項目のイベント区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 警報履歴項目のBO
     */
    public void setAlarmHistoryEventKbn(EventHistorySrchDataBO dataBo) {

        // イベント履歴大区分に「警報」を設定
        dataBo.setEventLCd(EventHistorySrchDataBO.L_CD_KEIHO);
        dataBo.setEventLNm("警報");

        // 警報パターンが故障「1」の場合
        if (dataBo.getAlarmPattern() == EventHistorySrchDataBO.M_CD_TROUBLE) {

            // イベント履歴中区分に「故障」を設定
            dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_TROUBLE);
            dataBo.setEventMNm("故障");

        // 警報パターンが停電「2」の場合
        } else if (dataBo.getAlarmPattern() == EventHistorySrchDataBO.M_CD_TEIDEN) {

            // イベント履歴中区分に「停電」を設定
            dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_TEIDEN);
            dataBo.setEventMNm("停電");

        // 警報パターンがしきい値「3」の場合
        } else if (dataBo.getAlarmPattern() == EventHistorySrchDataBO.M_CD_SIKI) {

            // イベント履歴中区分に「しきい値」を設定
            dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_SIKI);
            dataBo.setEventMNm("しきい値");

        // 警報パターンが通信異常「4」の場合
        } else if (dataBo.getAlarmPattern() == EventHistorySrchDataBO.M_CD_COMMERR) {

            // イベント履歴中区分に「通信異常」を設定
            dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_COMMERR);
            dataBo.setEventMNm("通信異常");

        // 警報パターンが診断情報「5」の場合
        } else if (dataBo.getAlarmPattern() == EventHistorySrchDataBO.M_CD_SINDAN) {

            // イベント履歴中区分に「診断情報」を設定
            dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_SINDAN);
            dataBo.setEventMNm("診断情報");

        // 警報パターンが試験情報（警報履歴）「6」の場合
        } else {

            // イベント履歴中区分に「試験情報（警報履歴）」を設定
            dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_TESTRIREKI);
            dataBo.setEventMNm("試験情報");
        }
        // イベント履歴小区分に｢ー｣を設定
        dataBo.setEventSNm(STR_NULL);
    }

    /**
     * <p>[概 要] 警報マスク履歴項目のイベント区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 警報マスク履歴項目のBO
     */
    public void setAlarmMaskHistoryEventKbn(EventHistorySrchDataBO dataBo) {

        // イベント履歴大区分に「警報」を設定
        dataBo.setEventLCd(EventHistorySrchDataBO.L_CD_KEIHO);
        dataBo.setEventLNm("警報");

        // イベント履歴中区分に「試験情報（警報マスク履歴）」を設定
        dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_TESTMASK);
        dataBo.setEventMNm("試験情報");

        // イベント履歴小区分に空文字を設定
        dataBo.setEventSNm("");

        // 警報マスク履歴のフラグを設定
        dataBo.setKeihoMskrFlg(true);
    }

    /**
     * <p>[概 要] 診断情報項目のイベント区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo イベント履歴検索設定機能用データ BO
     */
    public void setSindanInfoHistoryEventKbn(EventHistorySrchDataBO dataBo) {

        // イベント履歴大区分に「警報」を設定
        dataBo.setEventLCd(EventHistorySrchDataBO.L_CD_KEIHO);
        dataBo.setEventLNm("警報");

        // イベント履歴中区分に「試験情報（警報マスク履歴）」を設定
        dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_SINDAN);
        dataBo.setEventMNm("診断情報");

        // イベント履歴小区分に空文字を設定
        dataBo.setEventSNm("");
    }

    /**
     * <p>[概 要] テーブルデータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setTableData() {

        // イベント履歴データ格納用Listのインスタンスを生成します。
        evnetHistoryDataList = new ArrayList();
        // 画面間パラメータをListに設定します。
        evnetHistoryDataList = setEvnetHistoryDataList();

        // Listが設定されている場合、テーブル表示用のデータに格納します。
        if (evnetHistoryDataList != null) {
            // 詳細情報格納用です。

            // テーブル表示用リストを初期化します。
            tableColumnDataList = new ArrayList();

            // 件数確認用です。
            int rowGrpCount = 0;
            EventHistorySrchDataBO dataBo = null;

            // 件数分テーブル明細データを設定します。
            for (rowGrpCount = 0; rowGrpCount < evnetHistoryDataList.size(); rowGrpCount++) {
                // イベント履歴の項目を表示します。
                dataBo = (EventHistorySrchDataBO)evnetHistoryDataList.get(rowGrpCount);

                // テーブル表示用のリストに格納します。
                tableColumnDataList.add(getTableData(dataBo, EventHistoryComProcess.getDetails(dataBo)));
            }

            // 件数を表示します。
            if (MHH.isDebug()) {
                MHH.debug("イベント履歴情報表示（警報）:件数" + rowGrpCount);
            }
        }
    }

    /**
     * <p>[概 要] テーブルデータ表示用の配列を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo イベント履歴確認項目を格納したBO
     * @param altDetails 詳細情報
     * @return テーブルデータ表示用の配列
     */
    public String[][] getTableData(EventHistorySrchDataBO dataBo, List altDetails) {
        String[][] tableColumnData = null;

        // 行数を取得します。
        int rowSize = DEF_MAX_ROW;
        // 内容の行数を取得します。
        int naiyoSize = altDetails.size();
        // 詳細情報の行数がデフォルトより大きい場合、詳細情報の行数を総行数として設定します。
        if (naiyoSize > DEF_MIN_ROW) {
            rowSize = naiyoSize;
        }
        // テーブル表示用のデータを初期化します。
        tableColumnData = new String[rowSize][TABLE_COLUMN_SIZE];

//        // 詳細情報分の空行を設定します。
//        for (int i = DEF_MIN_ROW; i < naiyoSize; i++) {
//            for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
//                tableColumnData[i][j] = "";
//            }
//        }

        // イベント履歴中区分が診断情報「5」及び試験情報（警報履歴）「6」及び試験情報（警報マスク履歴）「7」以外の場合
        if (dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_SINDAN
            && dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_TESTRIREKI
            && dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_TESTMASK) {

            // イベント日時を設定
            tableColumnData[ROW_0][COL_EVENT_DT] = EventHistoryDispFormat.getEventDate(dataBo.getEventDt(),
                                                                            dataBo.getKeihodtSbt());
            tableColumnData[ROW_1][COL_EVENT_DT] = EventHistoryDispFormat.getEventTime(dataBo.getEventDt(),
                                                                            dataBo.getKeihodtSbt());
        } else {
            // イベント日時を設定（括弧の表示はしない）
            tableColumnData[ROW_0][COL_EVENT_DT] = EventHistoryDispFormat.getEventDate(dataBo.getEventDt(),
                                                                        KeihoDtSbtFlgConstants.CHG_INFO);
            tableColumnData[ROW_1][COL_EVENT_DT] = EventHistoryDispFormat.getEventTime(dataBo.getEventDt(),
                                                                        KeihoDtSbtFlgConstants.CHG_INFO);
        }

        // エリア、県域、サービスセンタを設定します。
        tableColumnData[ROW_0][COL_EREA] = EventHistoryDispFormat.replaceFull(dataBo.getSitenNm(), 5);
        tableColumnData[ROW_1][COL_EREA] = EventHistoryDispFormat.replaceFull(dataBo.getEigyoNm(), 5);
        tableColumnData[ROW_2][COL_EREA] = EventHistoryDispFormat.replaceFull(dataBo.getScNm(), 10);

        // ビル、資産管理会社、フロア、ＲＥ状態を設定します。
        // CWK2-0026FC 修正開始
//        tableColumnData[ROW_0][COL_BILL] = EventHistoryDispFormat.getDispBillNm(
//                                                                dataBo.getBlrankNm(), dataBo.getBillNm(), 12);
//        tableColumnData[ROW_1][COL_BILL] = EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmBil(), 30);
        tableColumnData[ROW_0][COL_BILL] = EventHistoryDispFormat.getDispBillNm(
                                                                dataBo.getBlrankNm(), dataBo.getBillNm(), 13);
        tableColumnData[ROW_1][COL_BILL] = EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmBil(), 20);
        // CWK2-0026FC 修正終了
        tableColumnData[ROW_2][COL_BILL] = EventHistoryDispFormat.replaceFull(dataBo.getFloorNm(), 5);
        tableColumnData[ROW_3][COL_BILL] = EventHistoryDispFormat.replaceFlg(dataBo.getResikenFlg(),
                EventHistoryDispFormat.getConstValue(SIKEN_FLG_STR,
                                        EventHistoryDispFormat.replaceZero(dataBo.getResikenFlg())), 3);

        // CWK2-0040SI4 修正開始
//        // 設備・号器、資産管理会社、設備状態を設定します。
//        tableColumnData[ROW_0][COL_SETSUBI] = new StringBuffer(StringUtil.rightPadding(
//                EventHistoryDispFormat.replaceFull(dataBo.getSotNm1(), 15), " ", 30))
//                                                   .append("　　　")
//                                                   .append(StringUtil.leftPadding(
//                                                     EventHistoryDispFormat.replaceInt(dataBo.getGoki()), " ", 4))
//                                                   .toString();
//        tableColumnData[ROW_1][COL_SETSUBI] = EventHistoryDispFormat.replaceFull(dataBo.getSotNm2(), 15);
//        // CWK2-0083FC 修正行
////        tableColumnData[ROW_2][COL_SETSUBI] = EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmSet(), 40);
//        tableColumnData[ROW_2][COL_SETSUBI] = EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmSet(), 20);
//        tableColumnData[ROW_3][COL_SETSUBI] = EventHistoryDispFormat.getDispSetsubijyotaiNm(
//                                                                dataBo.getSikenFlg(), dataBo.getSinsetuFlg());

        // 設備・号器、資産管理会社、設備状態を設定します。
        // 診断情報でないもしくは、診断情報で親監視装置の場合
        if (dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_SINDAN
               || (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_SINDAN
                    && dataBo.getSotiId().equals(dataBo.getKoSotiId()))) {

            tableColumnData[ROW_0][COL_SETSUBI] = new StringBuffer(StringUtil.rightPadding(
                    EventHistoryDispFormat.replaceFull(dataBo.getSotNm1(), 15), " ", 30))
                                                       .append("　　　")
                                                       .append(StringUtil.leftPadding(
                                                         EventHistoryDispFormat.replaceInt(dataBo.getGoki()), " ", 4))
                                                       .toString();
            tableColumnData[ROW_1][COL_SETSUBI] = EventHistoryDispFormat.replaceFull(dataBo.getSotNm2(), 15);
        } else {

            tableColumnData[ROW_0][COL_SETSUBI] = new StringBuffer(StringUtil.rightPadding(
                    EventHistoryDispFormat.replaceFull(dataBo.getKoSotiNm1(), 15), " ", 30))
                                                       .append("　　　")
                                                       .append(StringUtil.leftPadding(
                                                         EventHistoryDispFormat.replaceInt(dataBo.getKoGoki()), " ", 4))
                                                       .toString();
            tableColumnData[ROW_1][COL_SETSUBI] = EventHistoryDispFormat.replaceFull(dataBo.getKoSotiNm2(), 15);
        }
        // CWK2-0040SI4 修正終了

        // CWK2-0083FC 修正行
//        tableColumnData[ROW_2][COL_SETSUBI] = EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmSet(), 40);
        tableColumnData[ROW_2][COL_SETSUBI] = EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmSet(), 20);
        tableColumnData[ROW_3][COL_SETSUBI] = EventHistoryDispFormat.getDispSetsubijyotaiNm(
                                                                dataBo.getSikenFlg(), dataBo.getSinsetuFlg());

        // イベント履歴中区分が診断情報「5」の場合
        if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_SINDAN) {
            // 警報種別、警報内容、対応区分、発生／復旧を設定します。
            tableColumnData[ROW_0][COL_ALARM] = "診断情報";
            tableColumnData[ROW_1][COL_ALARM] = STR_NULL;
            tableColumnData[ROW_2][COL_ALARM] = STR_NULL;
            tableColumnData[ROW_3][COL_ALARM] = STR_NULL;
        // イベント履歴中区分が試験情報（警報マスク履歴）「7」の場合
        } else if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_TESTMASK) {
            // 警報種別、警報内容、対応区分、発生／復旧を設定します。
            tableColumnData[ROW_0][COL_ALARM] = "試験情報";
            tableColumnData[ROW_1][COL_ALARM] = STR_NULL;
            tableColumnData[ROW_2][COL_ALARM] = STR_NULL;
            tableColumnData[ROW_3][COL_ALARM] = STR_NULL;
        } else {
            // 警報種別、警報内容、対応区分、発生／復旧を設定します。
            tableColumnData[ROW_0][COL_ALARM] = EventHistoryDispFormat.replaceFull(dataBo.getKeihousbtNm(), 10);
            tableColumnData[ROW_1][COL_ALARM] = EventHistoryDispFormat.replaceFull(dataBo.getKeihouNm(), 5);
            tableColumnData[ROW_2][COL_ALARM] = EventHistoryDispFormat.replaceFull(dataBo.getTaioubunruiNm(), 15);
            tableColumnData[ROW_3][COL_ALARM] = EventHistoryDispFormat.replaceFlg(dataBo.getHeHuFlg(),
                            EventHistoryDispFormat.getConstValue(HE_HU_FLG_STR,
                                    EventHistoryDispFormat.replaceZero(dataBo.getHeHuFlg())), 2);
        }

        // 詳細情報を設定します。
        tableColumnData[ROW_0][COL_DETAILS] = STR_NULL;

        // 詳細情報を設定します。
        for (int i = 0; i < altDetails.size(); i++) {
            tableColumnData[i][COL_DETAILS] = altDetails.get(i).toString();
        }

        // 診断情報を設定します。
        tableColumnData[ROW_0][COL_SINDAN] = EventHistoryDispFormat.checkShindanDisp(dataBo.getShindanG());

        // 遠隔試験を設定します。
        tableColumnData[ROW_0][COL_ENSIKEN] = EventHistoryDispFormat.replaceFlg(dataBo.getEnsikenFlg(),
                EventHistoryDispFormat.getConstValue(ENK_SIKEN_FLG_STR,
                                EventHistoryDispFormat.replaceZero(dataBo.getEnsikenFlg())), 3);

        // 警報マスクを設定します。
        tableColumnData[ROW_0][COL_KEIHO_MSK] = EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMskFlg(),
                EventHistoryDispFormat.getConstValue(KEIHO_MASK_STR,
                                EventHistoryDispFormat.replaceZero(dataBo.getKeihoMskFlg())), 3);
        tableColumnData[ROW_1][COL_KEIHO_MSK] = EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMskcFlg(),
                    EventHistoryDispFormat.getConstValue(MASK_FLG_STR,
                                EventHistoryDispFormat.replaceZero(dataBo.getKeihoMskcFlg())), 3);

        // 停電マスクを設定します。
        tableColumnData[ROW_0][COL_TIDEN_MSK] = EventHistoryDispFormat.replaceFlg(dataBo.getTidenmskFlg(),
                    EventHistoryDispFormat.getConstValue(TIDEN_MASK_STR,
                                EventHistoryDispFormat.replaceZero(dataBo.getTidenmskFlg())), 3);
        tableColumnData[ROW_1][COL_TIDEN_MSK] = EventHistoryDispFormat.replaceFlg(dataBo.getTidenmskcFlg(),
                    EventHistoryDispFormat.getConstValue(TIDEN_MASK_FLG_STR,
                                EventHistoryDispFormat.replaceZero(dataBo.getTidenmskcFlg())), 3);

        // 放電中マスクを設定します。
        tableColumnData[ROW_0][COL_HOUDEN_MSK] = EventHistoryDispFormat.replaceFlg(dataBo.getHoudenFlg(),
                    EventHistoryDispFormat.getConstValue(HOUDEN_MASK_FLG_STR,
                                EventHistoryDispFormat.replaceZero(dataBo.getHoudenFlg())), 3);

        // 通信異常診断マスクを設定します。
        tableColumnData[ROW_0][COL_TUSHINC_MSK] = EventHistoryDispFormat.replaceFlg(dataBo.getTushincFlg(),
                        EventHistoryDispFormat.getConstValue(MASK_FLG_STR,
                                EventHistoryDispFormat.replaceZero(dataBo.getTushincFlg())), 3);

        // Ｂ系マスクを設定します。
        tableColumnData[ROW_0][COL_BKEI_MSK] = EventHistoryDispFormat.replaceFlg(dataBo.getBkeiFlg(),
                        EventHistoryDispFormat.getConstValue(MASK_FLG_STR,
                                EventHistoryDispFormat.replaceZero(dataBo.getBkeiFlg())), 3);

        // 停電原因を設定します。
        tableColumnData[ROW_0][COL_TIDENGEIN] = EventHistoryDispFormat.replaceFull(dataBo.getTidenGein(), 10);

        // 警報画面表示日時を設定します。
        // CWK2-0250PT2 修正開始
//        // CWK2-0251SI4 修正開始
////        tableColumnData[ROW_0][COL_YOKUKAI_MDT] = EventHistoryDispFormat.getEventDate(
////                                                        dataBo.getYokukaiMdt(), dataBo.getKeihodtSbt());
////        if (dataBo.getYokukaiMdt() != null) {
////            tableColumnData[ROW_1][COL_YOKUKAI_MDT] = EventHistoryDispFormat.getEventTime(
////                                                        dataBo.getYokukaiMdt(), dataBo.getKeihodtSbt());
////        }
//        tableColumnData[ROW_0][COL_YOKUKAI_MDT] = EventHistoryDispFormat.getEventDate(dataBo.getYokukaiMdt());
//        if (dataBo.getYokukaiMdt() != null) {
//            tableColumnData[ROW_1][COL_YOKUKAI_MDT] = EventHistoryDispFormat.getEventTime(dataBo.getYokukaiMdt());
//        }
//        // CWK2-0251SI4 修正終了
        if ((dataBo.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE
                && dataBo.getKeihoSistCd() == KeihoSistCdConstants.BIZ_RGLT)
                || dataBo.getKeihousbtCd() == KeihouSbtCdConstants.DT
                || dataBo.getKeihousbtCd() == KeihouSbtCdConstants.US
                || dataBo.getKeihousbtCd() == KeihouSbtCdConstants.RE_TESTING) {
            tableColumnData[ROW_0][COL_YOKUKAI_MDT] = STR_NULL_HALF;
        } else {
            tableColumnData[ROW_0][COL_YOKUKAI_MDT] = EventHistoryDispFormat.getEventDate(dataBo.getYokukaiMdt());
            if (dataBo.getYokukaiMdt() != null) {
                tableColumnData[ROW_1][COL_YOKUKAI_MDT] = EventHistoryDispFormat.getEventTime(dataBo.getYokukaiMdt());
            }
        }
        // CWK2-0250PT2 修正終了

        // 警報確認確認インデックスです。
        int currentRow = COL_KAKUNIN_MDT1;

        // 警報確認項目を初期化します。
        for (int i = 1; i <= 5; i++) {
           tableColumnData[ROW_0][currentRow] = STR_NULL_HALF;
           // 列番号をカウントアップします。
           currentRow++;
           tableColumnData[ROW_0][currentRow] = STR_NULL;
           tableColumnData[ROW_1][currentRow] = STR_NULL;
           // 列番号をカウントアップします。
           currentRow++;
           tableColumnData[ROW_0][currentRow] = STR_NULL;
           tableColumnData[ROW_1][currentRow] = STR_NULL;
           tableColumnData[ROW_2][currentRow] = STR_NULL;
           // 列番号をカウントアップします。
           currentRow++;
        }

        // 警報確認項目を表示します。
        if (dataBo.getAlarmConfirmInfoList() != null && dataBo.getAlarmConfirmInfoList().size() > 0) {
            // 警報確認インデックスを初期化。
            currentRow = COL_KAKUNIN_MDT1;
            Iterator itrAlarmConf = dataBo.getAlarmConfirmInfoList().iterator();
            while (itrAlarmConf.hasNext()) {
                EventAlarmConfirmInfoGetBO alarmConfBo = (EventAlarmConfirmInfoGetBO)itrAlarmConf.next();

                // CWK2-0251SI4 修正開始
//                // 警報確認日時を設定します。
//                tableColumnData[ROW_0][currentRow] = EventHistoryDispFormat.getEventDate(
//                                                                                alarmConfBo.getKakuninMdt(), ZERO);
//                // CWK2-0024FC 修正開始
////                tableColumnData[ROW_1][currentRow] = EventHistoryDispFormat.getEventTime(
////                                                                              alarmConfBo.getKakuninMdt(), ZERO);
//                if (alarmConfBo.getKakuninMdt() != null) {
//                    tableColumnData[ROW_1][currentRow] = EventHistoryDispFormat.getEventTime(
//                                                                                alarmConfBo.getKakuninMdt(), ZERO);
//                }
//                // CWK2-0024FC 修正終了
                // 警報確認日時を設定します。
                tableColumnData[ROW_0][currentRow] = EventHistoryDispFormat.getEventDate(alarmConfBo.getKakuninMdt());
                if (alarmConfBo.getKakuninMdt() != null) {
                    tableColumnData[ROW_1][currentRow] = EventHistoryDispFormat.getEventTime(
                            alarmConfBo.getKakuninMdt());
                }
                // CWK2-0251SI4 修正終了

                // 列番号をカウントアップします。
                currentRow++;
                // 警報確認端末名称、IPアドレスを設定します。
                // CWK2-0082PT2 修正行
//              tableColumnData[ROW_0][currentRow] = EventHistoryDispFormat.replaceFullHyphen(alarmConfBo.getTermNm());
                tableColumnData[ROW_0][currentRow] =
                    EventHistoryDispFormat.replaceFullHyphen(alarmConfBo.getUserKbnNm());
                tableColumnData[ROW_1][currentRow] = EventHistoryDispFormat.replaceHalf(alarmConfBo.getIpAddress(), 19);

                // 列番号をカウントアップします。
                currentRow++;
                // 会社名、部門名、担当者を設定します。
                tableColumnData[ROW_0][currentRow] = EventHistoryDispFormat.replaceFull(
                                                                                    alarmConfBo.getKakuCompNm(), 30);
                tableColumnData[ROW_1][currentRow] = EventHistoryDispFormat.replaceFull(
                                                                                    alarmConfBo.getKakuBumnNm(), 30);
                tableColumnData[ROW_2][currentRow] = EventHistoryDispFormat.replaceFull(alarmConfBo.getKakuninNm(), 20);

                // 列番号をカウントアップします。
                currentRow++;
            }
        }
        return tableColumnData;
    }

    /**
     * <p>[概 要] 再検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 再検索ボタン
     */
    private BaseButton getSearchButton() {
        if (searchButton == null) {
            searchButton = new BaseButton();
            searchButton.setText("再検索");
            searchButton.setLocation(12, 635);
            searchButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                    searchButtonActionPerformed();
                }
            });
        }
        return searchButton;
    }

    /**
     * <p>[概 要] 再検索ボタン押下時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void searchButtonActionPerformed() {
        // CWK2-0248 SI4 追加開始
        ClientUtil.setKeepRectangle(FUNCTION_ID, this.getBounds());
        // CWK2-0248 SI4 追加終了
        // 親画面を使用可能にします。
        parentFrameDelFlg = false;
        // 画面を終了します。
        closeActionPerformed();
    }

    /**
     * <p>[概 要] 連絡・配信ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡・配信ボタン
     */
    //IV-V1-2-1 削除開始
    //private BaseButton getReportButton() { 
        //if (reportButton == null) {
        //    reportButton = new BaseButton();
        //    reportButton.setText("連絡・配信");
        //    reportButton.setLocation(125, 635);
        //    reportButton.addActionListener(new ActionListener() {
        //        public void actionPerformed(ActionEvent event) {
        //            reportButtonActionPerformed();
        //        }
        //    });
        //}
        //return reportButton;
    //}
    // IV-V1-2-1 削除終了

    /**
     * <p>[概 要] 連絡・配信ボタン押下時に押されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    //IV-V1-2-1 削除開始
    //private void reportButtonActionPerformed() {
        // CWK2-0051PT2 修正開始
        // 連絡先一覧画面を呼び出します。
//        ContactListCL frame = new ContactListCL();
        //ContactListCP clcp = new ContactListCP();
        //ContactListCL frame = null;
        //try {
        //    frame = (ContactListCL)FrameFactory.createOrShow(this, ContactListCL.class, clcp);
        //} catch (AlreadyCreatedException e1) {
            // 他で既に開かれている。
        //    return;
        //} catch (TransitionException e1) {
            // ログ出力、ダイアログ表示は共通部品で実施。
        //    return;
        //}
        // CWK2-0051PT2 修正終了
        //frame.receiveParameter(clcp);
        //frame.setVisible(true);
    //}
    //IV-V1-2-1 削除終了

    /**
     * <p>[概 要] ファイル出力ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイル出力ボタン
     */
    private BaseButton getOutputButton() {
        if (outputButton == null) {
            outputButton = new BaseButton();
            outputButton.setText("ファイル出力");
            //IV-V1-2-1 修正行
            //outputButton.setLocation(238, 635);
            outputButton.setLocation(125, 635);
            outputButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                    outputCsvHandler(cp, CSV_SYORI_ALARM);
                }
            });
        }
        return outputButton;
    }

    /**
     * <p>[概 要] 条件に応じてＣＳＶ出力処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCp            メインデータ
     * @param csvflg           CSV処理フラグ
     */
    private void outputCsvHandler(EventHistoryDispCP newCp, int csvflg) {
        try {
            // CSV出力 イベント履歴情報表示画面（警報のみ or 複合）を行います。
            (new EventHistoryFileOutput()).outputCsv(newCp, this, csvflg);
        } catch (Exception exception) {

            // 処理異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(ERROR_CSV_OUT);
            logHelper.setException(exception);
            logHelper.writeLog();

            // ダイアログを生成
            dialog = BaseDialog.createDialog(this,
                                             FUNCTION_NAME,
                                             null,
                                             DialogConstants.BUTTON_KIND_OK,
                                             DialogConstants.MESSAGE_KIND_ERROR,
                                             ERROR_CSV_OUT);
            // ダイアログを表示
            dialog.showDialog();
        }
    }

    /**
     * <p>[概 要] 対応発行/対応履歴追加ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応発行ボタン
     */
    private BaseButton getSupportButton() {
        if (supportButton == null) {
            supportButton = new BaseButton();
            supportButton.setText("対応発行/対応履歴追加");
            //IV-V1-2-1 修正行
            //supportButton.setLocation(351, 635);
            supportButton.setLocation(238, 635);
            supportButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                    supportButtonActionPerformed();
                }
            });
        }
        return supportButton;
    }

    /**
     * <p>[概 要] 対応発行/対応履歴追加ボタン押下時に押されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void supportButtonActionPerformed() {
        // 画面フラグ (０：他画面 １：対応基本 ２：対応履歴)により選択行を制御します。
        if (cp.getGamenFlg() == EventHistoryDispCP.GAMEN_FLG_BASIC) {
            // 対応発行の処理です。
            basicButtonActionPerformed();
        } else if (cp.getGamenFlg() == EventHistoryDispCP.GAMEN_FLG_HISTORY) {
            // 対応履歴登録の処理です。
            historyButtonActionPerformed();
        }
    }

    /**
     * <p>[概 要] 対応発行ボタン押下時に押されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void basicButtonActionPerformed() {
        ArrayList selectRowgroupList = null;

        // 選択されている行番号を取得します。
        selectRowgroupList = getSelectRow();
        // 選択されていない場合は、エラーを出力します。
        if (selectRowgroupList == null || selectRowgroupList.size() <= 0) {
            errorDialog(ERROR_SELECT_ROWS);
        } else {

            // 複数選択されることはないので１行目だけ取得します。
            int rowGroupIndex = ((Integer)selectRowgroupList.get(0)).intValue();
            // BOを取得します。
            EventHistorySrchDataBO dataBo = (EventHistorySrchDataBO)evnetHistoryDataList.get(rowGroupIndex);

            int opsSbtCd = dataBo.getOpsSbtCd();
            long keihoId = dataBo.getKeihoId();
            if (keihoId > 0 && cp != null && parentFrame != null) {
                if (cp.getGamenFlg() ==  EventHistoryDispCP.GAMEN_FLG_BASIC
                        && parentFrame instanceof IAlarmHistorySelCallBack) {
                    // 自画面を非表示
                    this.setVisible(false);
                    // 親画面を使用可能にします。
                    parentFrameDelFlg = false;
                    // コールバック処理を呼出
                    ((IAlarmHistorySelCallBack)parentFrame).alarmHistorySelCallBack(opsSbtCd, keihoId);
                    // 自画面を閉じる
                    closeActionPerformed();
                }
            }
        }
    }

    /**
     * <p>[概 要] 選択された行番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択された行のリスト番号
     */
    private ArrayList getSelectRow() {
        // 可視テーブル
        BaseTable viewTable;
        // 選択された行のリストです。
        ArrayList selectRowgroupList = new ArrayList();

        // イベント履歴情報表示テーブルが可視の場合
        if (tableEventHistoryDisp.isVisible()) {
            viewTable = tableEventHistoryDisp;
        } else {
            viewTable = bufferTableEventHistoryDisp;
        }

        //IV-V1-2-1 修正開始
        //Iterator itr = viewTable.getSelectedTableRowGroup().iterator();
        int[] selectedNum = viewTable.getSelectedRows();
        // 選択されている行を取得します。
        //while (itr.hasNext()) {
        for (int count = 0; selectedNum.length >= count; count++) {

            //EventTableRowGroup group = (EventTableRowGroup)itr.next();
            EventTableRowGroup group 
            = (EventTableRowGroup)viewTable.getSelectedTableRowGroup(selectedNum[count]);
            //IV-V1-2-1 修正終了
            // グループのインデックスを取得します。
            int rowGroupCnt = group.getRowGroupCnt();
            if (MHH.isDebug()) {
                MHH.debug("選択された行:" + group.getRowGroupCnt());
            }
            // 選択行番号を設定します。
            selectRowgroupList.add(new Integer(rowGroupCnt));
        }

        return selectRowgroupList;
    }

    /**
     * <p>[概 要] 対応履歴登録ボタン押下時に押されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void historyButtonActionPerformed() {
        ArrayList selectRowgroupList = null;

        // 選択されている行番号を取得します。
        selectRowgroupList = getSelectRow();
        // 選択されていない場合は、エラーを出力します。
        if (selectRowgroupList == null || selectRowgroupList.size() <= 0) {
            errorDialog(ERROR_SELECT_ROWS);

        // CWK2-0074SP 追加開始
        } else if (!checkUpperLimitValue(selectRowgroupList)) {
            String[] limit = {String.valueOf(selectUpperLimit)};
            showLimitErrorDialog(SELECT_UPPER_LIMIT_ERROR, limit);
        // CWK2-0074SP 追加開始

        } else {
            // CWK2-0039SI4 修正開始
            for (int i = 0; i < selectRowgroupList.size(); i++) {
                int rowGroupIndex = ((Integer)selectRowgroupList.get(i)).intValue();
                EventHistorySrchDataBO dataBo = (EventHistorySrchDataBO)evnetHistoryDataList.get(rowGroupIndex);

                if (MHH.isDebug()) {
                    MHH.debug("前画面OPCFLG[" + cp.getWeOpcFlg() + "]：データOPCFLG[" + dataBo.getOpsSbtCd() + "]");
                }

                // 東西OPC識別CDチェック
                if (cp.getWeOpcFlg() != dataBo.getOpsSbtCd()) {
                    informationDialog(OPC_SBT_CD_ERROR);
                    return;
                }
            }
            // CWK2-0039SI4 修正終了

            SupportInfoEntryChgBO bo = getSupportInfoEntryChgBO(selectRowgroupList);
            // 激甚フラグチェック
            if (isGekijin(bo.getOpcSbtCd())) {
                return;
            }

            // サーバ処理実行します。
            SComEventThread thrd =
                new SComEventThread(this, bo);
            thrd.start();
        }
    }

    /**
     * <p>[概 要] 対応履歴登録のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selectRowgroupList 選択された行番号のリスト
     * @return 対応履歴登録のBO
     */
    private SupportInfoEntryChgBO getSupportInfoEntryChgBO(ArrayList selectRowgroupList) {
        // 対応履歴登録のBOを取得します。
        SupportInfoEntryChgBO chgBo = new SupportInfoEntryChgBO();

        // 対応履歴登録用のBOに値を設定します。
        (new SupportHistoryAddEdit()).setSupportInfoEntryChgBO(selectRowgroupList, evnetHistoryDataList, cp, chgBo);

        // CWK2-0052PT、CWK2-0574SI2 修正行
        // 東西ＯＰＣ区分を設定します。
        // chgBo.setOpcSbtCd(Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn()));
        chgBo.setOpcSbtCd(cp.getWeOpcFlg());
        // 送信元機能名をセットします。
        chgBo.setSenderFunctionName(FUNCTION_ID);

        return chgBo;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getCloseButton() {
        if (closeButton == null) {
            closeButton = new BaseButton();
            closeButton.setText("閉じる");
            closeButton.setLocation(890, 635);
            // アクションリスナーに規定アダプターを追加します。
            closeButton.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeButton;
    }

    /**
     * <p>[概 要] イベント履歴情報表示テーブルのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getTableEventHistoryDisp() {
        if (tableEventHistoryDisp == null) {
            // テーブルを作成します。
            //IV-V1-2-1 修正行
            //tableEventHistoryDisp = createTable();
            tableEventHistoryDisp = createTable(this);
            // テーブルの位置を設定します。
            //IV-V1-2-1 修正開始
            //tableEventHistoryDisp.setLocation(12, 12);
            tableEventHistoryDisp.setLocation(12, 97);
            // テーブルの高さを設定します。
            //tableEventHistoryDisp.setSize(1000, 610);
            tableEventHistoryDisp.setSize(5907, 505);
            tableEventHistoryDisp.setBounds(12, 97, 5907, 505);
            //IV-V1-2-1 修正終了
        }
        tableEventHistoryDisp.setVisible(true);
        return tableEventHistoryDisp;
    }

    /**
     * <p>[概 要] イベント履歴情報表示バッファテーブルのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getBufferTableEventHistoryDisp() {
        if (bufferTableEventHistoryDisp == null) {
            // テーブルを作成します。
            //IV-V1-2-1 修正行
            //bufferTableEventHistoryDisp = createTable();
            bufferTableEventHistoryDisp = createTable(this);
            // テーブルの位置を設定します。
            //IV-V1-2-1 修正開始
            //bufferTableEventHistoryDisp.setLocation(12, 12);
            bufferTableEventHistoryDisp.setLocation(12, 97);
            // テーブルの高さを設定します。
            //bufferTableEventHistoryDisp.setSize(1000, 610);
            bufferTableEventHistoryDisp.setSize(5907, 505);
            bufferTableEventHistoryDisp.setBounds(12, 97, 5907, 505);
            //IV-V1-2-1 修正終了
        }
        bufferTableEventHistoryDisp.setVisible(false);
        return bufferTableEventHistoryDisp;
    }

    //IV-V1-2-1 追加開始
    /**
     * <p>[概 要] テーブルヘッダを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 生成されたテーブル
     */
    private BaseTable createHeaderTable() {

        // テーブルを生成
        BaseTableDataModel model = new BaseTableDataModel();
        BaseTable table = new BaseTable(model, COLUMN_WIDTH);
        table.setRowHeight(ROW_HEIGHT_HEADER);

        // カラムヘッダーを生成
        IBaseTableRowGroup columnHeader = createColumnHeader();

        // テーブルにカラムヘッダーを設定
        table.setColumnHeader(columnHeader);
        table.setBackground(Color.LIGHT_GRAY);

        return table;
    }
    //IV-V1-2-1 追加終了

    /**
     * <p>[概 要] テーブルを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 生成されたテーブル
     */
    //IV-V1-2-1 修正開始
    //private BaseTable createTable(EventHistoryDispAlarmCL newEventHistoryDispAlarmCL) {
    private BaseTable createTable(EventHistoryDispAlarmCL newEventHistoryDispAlarmCL) {

        // テーブルを生成
        //BaseTable table = new BaseTable();
        BaseTableDataModel model = new BaseTableDataModel();
        BaseTable table = new BaseTable(model, COLUMN_WIDTH);

        table.setRowHeight(ROW_HEIGHT_HEADER);
        //IV-V1-2-1 修正終了

        // セルタイプを設定
        //IV-V1-2-1 削除開始
        //table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());

        // カラムヘッダーを生成
        //IBaseTableRowGroup columnHeader = createColumnHeader();

        // テーブルにカラムヘッダーを設定
        //table.setColumnHeader(columnHeader, COLUMN_WIDTH);
        //table.setColumnHeader(columnHeader);

        //table.addSpannedRange(new JCCellRange(0, 1, 3, 1));
        //table.addSpannedRange(new JCCellRange(0, 3, 3, 3));
        //table.addSpannedRange(new JCCellRange(0, 5, 3, 5));
        //table.addSpannedRange(new JCCellRange(0, 14, 3, 14));
        //table.addSpannedRange(new JCCellRange(1, 16, 3, 16));
        //table.addSpannedRange(new JCCellRange(1, 17, 3, 17));
        //table.addSpannedRange(new JCCellRange(1, 19, 3, 19));
        //table.addSpannedRange(new JCCellRange(1, 20, 3, 20));
        //table.addSpannedRange(new JCCellRange(1, 22, 3, 22));
        //table.addSpannedRange(new JCCellRange(1, 23, 3, 23));
        //table.addSpannedRange(new JCCellRange(1, 25, 3, 25));
        //table.addSpannedRange(new JCCellRange(1, 26, 3, 26));
        //table.addSpannedRange(new JCCellRange(1, 28, 3, 28));
        //table.addSpannedRange(new JCCellRange(1, 29, 3, 29));
        // 警報確認１～５のカラムは結合します。
        //table.addSpannedRange(new JCCellRange(0, COL_KAKUNIN_MDT1, 0, COL_KAKU_COMP_NM1));
        //table.addSpannedRange(new JCCellRange(0, COL_KAKUNIN_MDT2, 0, COL_KAKU_COMP_NM2));
        //table.addSpannedRange(new JCCellRange(0, COL_KAKUNIN_MDT3, 0, COL_KAKU_COMP_NM3));
        //table.addSpannedRange(new JCCellRange(0, COL_KAKUNIN_MDT4, 0, COL_KAKU_COMP_NM4));
        //table.addSpannedRange(new JCCellRange(0, COL_KAKUNIN_MDT5, 0, COL_KAKU_COMP_NM5));
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 追加開始
        // マウスリスナーを登録
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent event) {
                if(event.getButton() == MouseEvent.BUTTON1) {
                    newEventHistoryDispAlarmCL.mouseLeftClickActnPerformed(event, newEventHistoryDispAlarmCL);
                }
            }
        });
        //IV-V1-2-1 追加終了
      

        return table;
    }

    /**
     * <p>[概 要] カラムヘッダーを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 生成されたカラムヘッダー
     */
    private IBaseTableRowGroup createColumnHeader() {

        // ヘッダ行(複数行のヘッダをグループ化するためにBaseTableRowGroupを用いる)
        BaseTableRowGroup headerGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE);

        // カウンタ変数
        int i = 0;
        int j = 0;

        // ボーダーサイド。
        //IV-V1-2-1 修正行
        //int cellBorderSide;
        MyBevelBorder cellBorder = null;

        // セルスタイル
        BaseCellStyle cellStyle;

        // データ行
        BaseTableRow tablerow;

        for (i = 0; i < TABLE_COLUMN_HEDAER.length; i++) {

            // カラム数を指定して、行のインスタンスを作成
            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
            for (j = 0; j < TABLE_COLUMN_SIZE; j++) {

                // 高さを決定
                tablerow.setHeight(ROW_HEIGHT_HEADER);

                // カラム名称をセット
                tablerow.setValueAt(TABLE_COLUMN_HEDAER[i][j], j);

                // セルスタイルを作成し以下設定する。
                cellStyle = new BaseCellStyle();

                // カラムのボーダー設定変数を初期化
                //IV-V1-2-1 削除行
                //cellBorderSide = 0;

                // 2行5列目の場合("▲")
                if (i == 1 && j == COL_CELL_BUTTON) {

                    // 全詳細行非表示ボタンを生成
                    BaseButton buttonAllHidden = new BaseButton("▲");
                    buttonAllHidden.setSize(20, 19);
                    // 透過プロパティを設定
                    buttonAllHidden.setContentAreaFilled(false);
                    // 空のボーダを設定
                    buttonAllHidden.setBorder(BorderFactory.createEmptyBorder());
                    // 全詳細行非表示ボタンのアクションを登録
                    buttonAllHidden.addActionListener(new ActionListener() {
                        public void actionPerformed(ActionEvent e) {
                            // 全詳細行非表示実行処理
                            buttonAllHiddenChangedActionPerformed(e, true);
                        }
                    });
                    // 行オブジェクトに全詳細行非表示ボタンを設定
                    tablerow.setValueAt(buttonAllHidden, j);
                // 3行5列目の場合("▼")
                } else if (i == 2 && j == COL_CELL_BUTTON) {

                    // 全詳細行表示ボタンを生成
                    BaseButton buttonAllShow = new BaseButton("▼");
                    buttonAllShow.setSize(20, 19);
                    // 透過プロパティを設定
                    buttonAllShow.setContentAreaFilled(false);
                    // 空のボーダを設定
                    buttonAllShow.setBorder(BorderFactory.createEmptyBorder());
                    // 全詳細行表示ボタンのアクションを登録
                    buttonAllShow.addActionListener(new ActionListener() {
                        public void actionPerformed(ActionEvent e) {
                            // 全詳細行表示実行処理
                            buttonAllHiddenChangedActionPerformed(e, false);
                        }
                    });
                    // 行オブジェクトに全詳細行表示ボタンを設定
                    tablerow.setValueAt(buttonAllShow, j);
                }
                // 左右のボーダー有り。
                //IV-V1-2-1 修正開始
                if (j == COL_DETAILS || i == 0 && (j == COL_KAKUNIN_MDT1 
                    || j == COL_KAKUNIN_MDT2 || j == COL_KAKUNIN_MDT3 || j == COL_KAKUNIN_MDT4
                    || j == COL_KAKUNIN_MDT5)) {
                    // 詳細情報の場合の場合は右のボーダーは無しです。
                    //cellBorderSide = JCTableEnum.BORDERSIDE_LEFT;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, false);
                } else if (j == COL_CELL_BUTTON || i == 0 && (j == COL_KAKU_COMP_NM1 
                    || j == COL_KAKU_COMP_NM2 || j == COL_KAKU_COMP_NM3 || j == COL_KAKU_COMP_NM4
                    || j == COL_KAKU_COMP_NM5)) {
                    // セルボタンの場合は左のボーダーは無しです。
                    //cellBorderSide = JCTableEnum.BORDERSIDE_RIGHT;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, false, true);
                } else if (i == 0 && (j == COL_KAKU_SYUBETSU_NM1 || j == COL_KAKU_SYUBETSU_NM2 
                    || j == COL_KAKU_SYUBETSU_NM3 || j == COL_KAKU_SYUBETSU_NM4
                    || j == COL_KAKU_SYUBETSU_NM5)) {
                    //cellBorderSide = JCTableEnum.BORDERSIDE_RIGHT
                    //        | JCTableEnum.BORDERSIDE_LEFT;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, false, false);
                } else {
                  //cellBorderSide = JCTableEnum.BORDERSIDE_RIGHT
                  //        | JCTableEnum.BORDERSIDE_LEFT;
                  cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);
              }

                // 上下のボーダー有り。
                if (i == 0 && j < COL_KAKUNIN_MDT1) {
                    //cellBorderSide = cellBorderSide
                    //        | JCTableEnum.BORDERSIDE_TOP;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, 
                        cellBorder.isLeftDrawFlag(), false, cellBorder.isRightDrawFlag());
                    //if (j == 1 || j == 3 || j == 5 || j == 14) {
                        //cellBorderSide = cellBorderSide
                        //        | JCTableEnum.BORDERSIDE_BOTTOM;
                } else if (i == 0 && j >= COL_KAKUNIN_MDT1) {
                    // 警報確認１～５のカラムは上下のボーダーを設定します。
                    //cellBorderSide = cellBorderSide
                    //        | JCTableEnum.BORDERSIDE_TOP
                    //        | JCTableEnum.BORDERSIDE_BOTTOM;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, 
                        cellBorder.isLeftDrawFlag(), true, cellBorder.isRightDrawFlag());
                //} else if (i == 1 && (j == 16 || j == 17 || j == 19 ||  j == 20 || j == 22
                //            || j == 23 || j == 25 || j == 26 || j == 28 || j == 29)) {
                    //cellBorderSide = cellBorderSide
                    //        | JCTableEnum.BORDERSIDE_BOTTOM;
                } else if (i == 3) {
                    //cellBorderSide = cellBorderSide
                    //        | JCTableEnum.BORDERSIDE_BOTTOM;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, 
                        cellBorder.isLeftDrawFlag(), true, cellBorder.isRightDrawFlag());
                }

                // カラムヘッダセルのボーダーサイド設定
                //cellStyle.setCellBorderSides(cellBorderSide);
                cellStyle.setBorder(cellBorder);

                // 水平位置を中央に設定
                if (i == 0 && ((j == COL_KAKU_COMP_NM1) || (j == COL_KAKU_COMP_NM2)
                    || (j == COL_KAKU_COMP_NM3) || (j == COL_KAKU_COMP_NM4)
                    || (j == COL_KAKU_COMP_NM5))) {
                    cellStyle.setHorizontalAlignment(BaseLabel.LEFT);
                } else {
                    cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
                }
                //IV-V1-2-1 修正終了

                // 垂直位置を中央に設定
                cellStyle.setVerticalAlignment(BaseLabel.CENTER);

                // カラムヘッダセルのボーダーサイド設定
                //IV-V1-2-1 削除行
                //cellStyle.setCellBorderSides(cellBorderSide);

                // セルの編集不可に設定。
                cellStyle.setEditable(false);

                // カラムヘッダのボーダーを設定。
                //IV-V1-2-1 削除行
                //cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));

                // スタイルをセット
                tablerow.setCellStyleAt(cellStyle, j);
            }

            // 作成した行をヘッダーに設定
            headerGroup.addTableRow(tablerow);
        }
        return headerGroup;
    }

    /**
     * <p>[概 要] イベント履歴情報表示テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void updEventHistoryDispTable() {
        // 可視テーブル
        final BaseTable viewTable;
        // バッファテーブル
        final BaseTable bufferTable;

        // 検索したデータを画面に設定します。
        setTableData();

        // イベント履歴情報表示テーブルが可視の場合
        if (tableEventHistoryDisp.isVisible()) {
            viewTable = tableEventHistoryDisp;
            bufferTable = bufferTableEventHistoryDisp;
            //IV-V1-2-1 追加行
            sPane.setViewportView(bufferTable);
        } else {
            viewTable = bufferTableEventHistoryDisp;
            bufferTable = tableEventHistoryDisp;
            //IV-V1-2-1 追加行
            sPane.setViewportView(bufferTable);
        }

        if (MHH.isDebug()) {
            //IV-V1-2-1 修正行
            //MHH.debug("１行の論理行数[" + bufferTable.getNumRows() + "]");
            MHH.debug("１行の論理行数[" + bufferTable.getRowCount() + "]");
        }

        // メインデータのリストの数だけループ
        int mainMaxSize = tableColumnDataList.size();
        ArrayList tableRows = new ArrayList(mainMaxSize);

        for (int rowGroupCnt = 0; rowGroupCnt < mainMaxSize; rowGroupCnt++) {
            // バッファテーブルに行グループを作成して追加
            tableRows.add(createTableRowGroup(rowGroupCnt));
        }

        bufferTable.addTableRowGroups(tableRows);
        if (MHH.isDebug()) {
            //IV-V1-2-1 修正行
            //MHH.debug("テーブルの論理行数[" + bufferTable.getNumRows() + "]");
            MHH.debug("テーブルの論理行数[" + bufferTable.getRowCount() + "]");
        }

        // AWTイベントディスパッチスレッドで非同期的に実行
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                viewTable.setVisible(false);
                bufferTable.setVisible(true);
            }
        });

        // 可視テーブルのカラムヘッダー以外の全行を削除
        viewTable.removeAllData();

        // 実行ログ出力
        writeInformationLog("LZ00107", new String[]{"EventHistoryDispAlarmCL：画面描画"});
    }

    /**
     * <p>[概 要] 行グループを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroupCnt      行数
     * @return 生成された行グループ
     */
    protected BaseTableRowGroup createTableRowGroup(int rowGroupCnt) {

        // カウンタ変数
        int i = 0;
        int j = 0;

        // ボーダーサイド。
        //IV-V1-2-1 修正行
        //int cellBorderSide = 0;
        MyBevelBorder cellBorder = null;
        // セルスタイル
        BaseCellStyle cellStyle = null;
        // 明細行グループ
        EventTableRowGroup rowGroup = null;
        // データ行
        BaseTableRow tablerow = null;

        // テーブル表示用のリストから取得します。
        String[][] tableColumnData = (String[][])tableColumnDataList.get(rowGroupCnt);

        // 明細行グループ
        rowGroup = new EventTableRowGroup(TABLE_COLUMN_SIZE, MAX_TABLE_ROW, INCREMENT_GAP, rowGroupCnt);

        // CWK2-0040SI4 修正行
        // BOを取得します。
        EventHistorySrchDataBO dataBo = (EventHistorySrchDataBO)evnetHistoryDataList.get(rowGroupCnt);

        for (i = 0; i < tableColumnData.length; i++) {

            // カラム数を指定して、行のインスタンスを作成
            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
            // 4行目移行の場合なら非表示設定
            if (i > ROW_3) {
                tablerow.setHidden(true);
            }
            for (j = 0; j < TABLE_COLUMN_SIZE; j++) {

                // 高さを決定
                tablerow.setHeight(ROW_HEIGHT_HEADER);

                // セルボタン列の表示制御です。
                if (tableColumnData.length > DEF_MAX_ROW && j == COL_CELL_BUTTON && i == ROW_0) {
                    // 全文表示用のボタンを生成
                    BaseButton buttonAllShow = new BaseButton("▼");
                    buttonAllShow.setBorder(BorderFactory.createEmptyBorder());
                    buttonAllShow.setOpaque(false);
                    // サイズを設定
                    buttonAllShow.setSize(30, 20);
                    // ボタン名を設定
                    buttonAllShow.setName(Integer.toString(i));
                    // ボタンのアクションを追加
                    buttonAllShow.addActionListener(new CellButtonActionListener(rowGroup, buttonAllShow));

                    // ボタンをアイテムに設置
                    tablerow.setValueAt(buttonAllShow, j);

                // CWK2-0040SI4 修正開始
                // 診断情報列の表示制御です。
                } else if (dataBo.getAlarmPattern() == EventHistorySrchDataBO.M_CD_SINDAN
                            && j == COL_SINDAN && i == ROW_0
                            && tableColumnData[i][j] == EventHistoryDispFormat.SINDAN_STR[1]) {

                    // 全文表示用のボタンを生成
                    BaseButton buttonRelated = new BaseButton(EventHistoryDispFormat.SINDAN_STR[1]);
                    buttonRelated.setBorder(BorderFactory.createEmptyBorder());
                    buttonRelated.setOpaque(false);
                    // サイズを設定
                    buttonRelated.setSize(30, 20);
                    // ボタン名を設定
                    buttonRelated.setName(Integer.toString(i));

                    // ボタンのアクションを追加
                    buttonRelated.addActionListener(new SindanButtonActionListener(rowGroupCnt));

                    // ボタンをアイテムに設置
                    tablerow.setValueAt(buttonRelated, j);

                // CWK2-0040SI4 修正終了
                // 上記以外の列の表示
                } else {
                    tablerow.setValueAt(tableColumnData[i][j], j);
                }

                // セルスタイルを作成し以下設定する。
                cellStyle = new BaseCellStyle();

                // カラムのボーダー設定変数
                //IV-V1-2-1 修正開始
                //cellBorderSide = 0;

                // 左右のボーダー設定です。
                if (j == COL_DETAILS) {
                    // 詳細情報の場合の場合は右のボーダーは無しです。
                    //cellBorderSide = JCTableEnum.BORDERSIDE_LEFT;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, false);
                } else if (j == COL_CELL_BUTTON) {
                    // セルボタンの場合は左のボーダーは無しです。
                    //cellBorderSide = JCTableEnum.BORDERSIDE_RIGHT;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, false, true);
                } else {
                    //cellBorderSide = JCTableEnum.BORDERSIDE_RIGHT
                    //    | JCTableEnum.BORDERSIDE_LEFT;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);
                }

                // 上下のボーダー設定です。
                if (i == 0) {
                    //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, 
                        cellBorder.isLeftDrawFlag(), false, cellBorder.isRightDrawFlag());
                //} else if (i == tableColumnData.length - 1) {
                } else if (i == ROW_3) {
                    //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_BOTTOM;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, 
                        cellBorder.isLeftDrawFlag(), true, cellBorder.isRightDrawFlag());
                }

                // ボーダーサイド設定
                //cellStyle.setCellBorderSides(cellBorderSide);
                cellStyle.setBorder(cellBorder);
                //IV-V1-2-1 修正終了

                // セルの編集可不可設定
                cellStyle.setEditable(false);

                // セル内のレイアウト
                if (j >= COL_SINDAN && j <= COL_BKEI_MSK) {
                    // 水平位置を中央に設定
                    cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
                } else if (i == tableColumnData.length - 1) {
                    // 水平位置を左に設定
                    cellStyle.setHorizontalAlignment(BaseLabel.LEFT);
                }

                // 垂直位置を上に設定
                cellStyle.setVerticalAlignment(BaseLabel.NORTH);

                // カラムのボーダーを設定。
                //IV-V1-2-1 削除行
                //cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_IN));

                // スタイルをセット
                tablerow.setCellStyleAt(cellStyle, j);
            }
            // グループに追加します。
            rowGroup.addTableRow(tablerow);
        }

        // BOを取得します。
        // CWK2-0040SI4 修正行
//        EventHistorySrchDataBO dataBo = (EventHistorySrchDataBO)evnetHistoryDataList.get(rowGroupCnt);

        // CWK2-0071SI4 修正開始
        // 列の4行目までに設定する
        int intSelRowLen = 4;

        // エリアにツールチップを設定します。
//        rowGroup.addToolTipText(
//                new JCCellRange(ZERO, COL_EREA, tableColumnData.length, COL_EREA),
//                getToolTipTextBill(dataBo));
        // CWK2-0071SI4 修正終了

        // ビルにツールチップを設定します。
        rowGroup.addToolTipText(
                // CWK2-0071SI4 修正行
//                new JCCellRange(ROW_0, COL_BILL, ROW_0, COL_BILL),
                //IV-V1-2-1 修正行
                //new JCCellRange(ROW_0, COL_BILL, intSelRowLen, COL_BILL),
                new BaseTableCellRange(ROW_0, COL_BILL, intSelRowLen, COL_BILL),
                getToolTipTextBill(dataBo));

        // CWK2-0071SI4 修正開始
        // フロアにツールチップを設定します。
//        rowGroup.addToolTipText(
//                new JCCellRange(ROW_2, COL_BILL, ROW_2, COL_BILL),
//                getToolTipTextSetsubi(dataBo));
        // CWK2-0071SI4 修正終了

        // 設備にツールチップを設定します。
        rowGroup.addToolTipText(
                // CWK2-0071SI4 修正行
//                new JCCellRange(ROW_0, COL_SETSUBI, ROW_1, COL_SETSUBI),
                //IV-V1-2-1 修正行
                //new JCCellRange(ROW_0, COL_SETSUBI, intSelRowLen, COL_SETSUBI),
                new BaseTableCellRange(ROW_0, COL_SETSUBI, intSelRowLen, COL_SETSUBI),
                getToolTipTextSetsubi(dataBo));

        // rowGroupを返却します。
        return rowGroup;
    }

    /**
     * <p>[概 要] ビルの列にツールチップを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo  イベント履歴検索設定機能用データ BO
     * @return ツールチップに表示する文字列
     */
    private String getToolTipTextBill(EventHistorySrchDataBO dataBo) {
        // 返却値格納用です。
        StringBuffer toolTipText = new StringBuffer();
        // ビル読み仮名です。
        String billKnm = null;

        // ビル読み仮名です。
        billKnm = EventHistoryDispFormat.repBillKnm(dataBo.getBillKnm(), dataBo.getEventMCd());

        toolTipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT).append("<font>");
        // ビル読み仮名を設定します。
        toolTipText.append("ビル読み仮名").append(SEPARATOR_HEADER).append(billKnm);
        // エンジン有無を設定します。
        toolTipText.append("<BR>").append("ＥＮＧ設置　").append(SEPARATOR_HEADER)
                                    .append(EventHistoryDispFormat.replaceFlg(dataBo.getEngineFlg(),
                                          EventHistoryDispFormat.getConstValue(ENGINE_FLG_STR,
                                            EventHistoryDispFormat.replaceZero(dataBo.getEngineFlg())), 5));
        toolTipText.append("</font>").append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        return toolTipText.toString();
    }

    /**
     * <p>[概 要] 設備の列にツールチップを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo  イベント履歴検索設定機能用データ BO
     * @return ツールチップに表示する文字列
     */
    private String getToolTipTextSetsubi(EventHistorySrchDataBO dataBo) {
        // 返却値格納用です。
        StringBuffer toolTipText = new StringBuffer();
        // 資産管理事業所です。
        String sisnjgshNm = null;
        // 設備群です。
        String sotignNm = null;
        // 設備種別群です。
        String sotisbtNm = null;

        toolTipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT).append("<font>");
        // 資産管理事業所です。
        sisnjgshNm = EventHistoryDispFormat.replaceFull(dataBo.getSisnjgshNm(), 20);

        // CWK2-0040SI4 修正開始
//        // 設備群です。
//        sotignNm = EventHistoryDispFormat.replaceFull(dataBo.getSotignNm(), 12);
//        // 設備種別群です。
//        sotisbtNm = EventHistoryDispFormat.replaceFull(dataBo.getSotisbtNm(), 24);

        // 診断情報でないもしくは、診断情報で親監視装置の場合
        if (dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_SINDAN
               || (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_SINDAN
                    && dataBo.getSotiId().equals(dataBo.getKoSotiId()))) {

            // 設備群です。
            sotignNm = EventHistoryDispFormat.replaceFull(dataBo.getSotignNm(), 12);
            // 設備種別群です。
            sotisbtNm = EventHistoryDispFormat.replaceFull(dataBo.getSotisbtNm(), 24);
        } else {

            // 設備群(子装置群名称）です。
            sotignNm = EventHistoryDispFormat.replaceFull(dataBo.getKoSotignNm(), 12);
            // 設備種別群（子設備種別郡名称）です。
            sotisbtNm = EventHistoryDispFormat.replaceFull(dataBo.getKoSotisbtNm(), 24);
        }
        // CWK2-0040SI4 修正終了

        // 資産管理事業所を設定します。
        toolTipText.append("設備資産管理事業所").append(SEPARATOR_HEADER).append(sisnjgshNm).append("<BR>");
        // ユニット数取得日時に値がセットされている場合のみ、ユニット数をツールチップに表示します。
        if (dataBo.getUnitSyuMdt() != null && !dataBo.getUnitSyuMdt().equals("")) {
        // ユニット台数を設定します。
            toolTipText.append("ユニット台数　　　")
                                .append(SEPARATOR_HEADER)
                                .append(EventHistoryDispFormat.replaceInt(dataBo.getUnitSu())).append("<BR>");
        }

        // 設備群を設定します。
        toolTipText.append("設備群　　　　　　").append(SEPARATOR_HEADER).append(sotignNm).append("<BR>");
        // 設備種別群を設定します。
        toolTipText.append("設備種別群　　　　").append(SEPARATOR_HEADER).append(sotisbtNm);
        toolTipText.append("</font>").append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        return toolTipText.toString();
    }

    /**
     * <p>[概 要] Errorダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     */
    public void errorDialog(String messageId) {
        // ダイアログを生成します。
        SimpleDateFormat sdf = ClientUtil.SYSTEM_DATE_FORMAT;
        dialog = BaseDialog.createDialog(this, this.getTitle(),
                sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_WARNING, messageId);

        // ダイアログを表示します。
        dialog.showDialog();
    }

    /**
     * <p>[概 要] Informationダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0039SI4 対応により追加。</p>
     * @param messageId メッセージID
     */
    public void informationDialog(String messageId) {
        // ダイアログを生成します。
        SimpleDateFormat sdf = ClientUtil.SYSTEM_DATE_FORMAT;
        dialog = BaseDialog.createDialog(this, this.getTitle(),
                sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_INFORMATION, messageId);

        // ダイアログを表示します。
        dialog.showDialog();
    }

    /**
     * <p>[概 要] Errorダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param massage メッセージに埋め込む文字列
     */
    public void errorDialog(String messageId, String[] massage) {
        // ダイアログを生成します。
        SimpleDateFormat sdf = ClientUtil.SYSTEM_DATE_FORMAT;
        theDialog = BaseDialog.createDialog(this, this.getTitle(),
                sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_INFORMATION, messageId, massage);

        // ダイアログを表示します。
        dialogShowFlag = true;
    }

    /**
     * <p>[概 要] 上限値チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0074SP 対応により追加。</p>
     * @param dataList 選択リスト
     * @return チェック結果
     */
    private boolean checkUpperLimitValue(List dataList) {

        int selection = dataList.size();

        // 選択数の上限値を取得
        String str = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
        if (str != null) {
            selectUpperLimit = Integer.parseInt(str);
        }

        if (MHH.isDebug()) {
            MHH.debug("選択数 = " + selection);
            MHH.debug("選択数の上限値 = " + selectUpperLimit);
        }

        // 選択数が上限値を超えた場合
        if (selection > selectUpperLimit) {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 上限値エラーダイアログの表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0074SP 対応により追加。</p>
     * @param messageId メッセージID
     * @param massage メッセージに埋め込む文字列
     */
    private void showLimitErrorDialog(String messageId, String[] massage) {
        // ダイアログを生成します。
        SimpleDateFormat sdf = ClientUtil.SYSTEM_DATE_FORMAT;

        dialog = BaseDialog.createDialog(this,
                this.getTitle(),
                sdf.format(new Date()),
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_WARNING,
                messageId, massage);

        dialog.showDialog();
    }

    /**
     * <p>[概 要] 激甚フラグチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西OPC識別コード
     * @return チェック結果
     */
    private boolean isGekijin(int opcSbtCd) {
        if ((opcSbtCd == OpsSbtCdConstants.EAST
            && ClientCommonInfo.getInstance().getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)
            || (opcSbtCd == OpsSbtCdConstants.WEST
                && ClientCommonInfo.getInstance().getWestOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)) {
            SimpleDateFormat sdf = ClientUtil.SYSTEM_DATE_FORMAT;
            dialog = BaseDialog.createDialog(this,
                    this.getTitle(),
                    sdf.format(new Date()),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    "CZ00116");

            // ダイアログを表示します。
            dialog.showDialog();
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 処理完了時のダイアログを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ダイアログ
     */
    public BaseDialog resultDialog() {
        if (dialogShowFlag) {
            dialogShowFlag = false;
            return theDialog;
        }
        dialogShowFlag = false;
        return null;
    }

    /**
     * <p>[概 要] 行グループを拡張したクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] J2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 田尻 秀信
     */
    private class EventTableRowGroup extends BaseTableRowGroup {
        /**
         * グループのインデックスです。
         */
        private int rowGroupCnt = 0;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param columnSize カラムサイズ
         * @param rowCapcety 行の容量
         * @param rowCapcetyIncrement 使いません
         * @param rowGroupCnt 行のインデックスです。
         */
        public EventTableRowGroup(int columnSize, int rowCapcety,
                int rowCapcetyIncrement, int rowGroupCnt) {
            super(columnSize, rowCapcety, rowCapcetyIncrement);
            // 行のインデックスを設定します。
            this.rowGroupCnt = rowGroupCnt;
        }

        /**
         * <p>[概 要] グループのインデックスを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newRowGroupCnt グループのインデックス
         */
        // IV-V1-2-1 削除開始
//        public void setRowGroupCnt(int newRowGroupCnt) {
//            rowGroupCnt = newRowGroupCnt;
//        }
        // IV-V1-2-1 削除終了

        /**
         * <p>[概 要] グループのインデックスを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return グループのインデックス
         */
        public int getRowGroupCnt() {
            return rowGroupCnt;
        }

    }

    /**
     * <p>[概 要] セルに埋め込むボタンのアクションリスナのクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] J2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 田尻 秀信
     */
    private class CellButtonActionListener implements ActionListener {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: EventHistoryDispAlarmCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * セルに埋め込むボタンです。
         */
        private BaseButton button;

        /**
         * ボタンを設定した行グループです。
         */
        private IBaseTableRowGroup group;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param group セルに埋め込むボタン
         * @param button ボタンを設定した行グループ
         */
        public CellButtonActionListener(IBaseTableRowGroup group, BaseButton button) {
            this.group = group;
            this.button = button;
        }

        /**
         * <p>[概 要] セルに埋め込むボタンのアクションを実行します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param event アクションイベント
         */
        public void actionPerformed(ActionEvent event) {
            // 可視テーブル
            BaseTable viewTable;

            // イベント履歴情報表示テーブルが可視の場合
            if (tableEventHistoryDisp.isVisible()) {
                viewTable = tableEventHistoryDisp;
            } else {
                viewTable = bufferTableEventHistoryDisp;
           }

            // 表示状態フラグを取得。
            // IV-V1-2-1 修正開始
            //boolean hidden = !group.getTableRow(4).isHidden();
            boolean hidden = group.getTableRow(4).isHidden();

            int rowCount = group.getGroupRowCount();

            // 詳細行があるとき。
            if (DEF_MAX_ROW <= rowCount) {

                //if (!hidden) {
                if (hidden) {
                    button.setText("▲");
                } else {
                    button.setText("▼");
                }

                //BaseTableDataView view = (BaseTableDataView) viewTable.getDataView();
                // IV-V1-2-1 削除開始
                //BaseTableDataModel model = (BaseTableDataModel) viewTable.getBaseTableDataModel();
                // IV-V1-2-1 削除終了
                //int viewRowIndex = view.getViewRowIndex(group);
                int viewRowIndex = viewTable.getRowIndexView(group);

                if (0 <= viewRowIndex) {
                    if (hidden) {
                        for (int i = DEF_MAX_ROW; i < rowCount; i++) {
                            int index = viewRowIndex + i;
                            IBaseTableRow tablerow = group.getTableRow(i);
                            if (i == (DEF_MAX_ROW - 1)) {
                                setVisibleBorder(viewTable, group, i);
                            }
                            IBaseTableRowGroup rowGroup = tablerow.getTableRowGroup();
                            tablerow.setHidden(!hidden);
                            viewTable.setRowHidden(index, !hidden, rowGroup, tablerow);
                        }
                    } else {
                        for (int i = (rowCount - 1); i >= DEF_MAX_ROW; i--) {
                            int index = viewRowIndex + i;
                            //IBaseTableRow tablerow = group.getTableRow(i);
                            IBaseTableRow tablerow = group.getTableRow(i);
                            if (i == (DEF_MAX_ROW - 1)) {
                                setVisibleBorder(viewTable, group, i);
                            }
                            //IBaseTableRow tablerow = model.getTableRow(index);
                            IBaseTableRowGroup rowGroup = tablerow.getTableRowGroup();
                            tablerow.setHidden(!hidden);
                            viewTable.setRowHidden(index, !hidden, rowGroup, tablerow);
                        }
                    }
                    setVisibleBorder(viewTable, group, ROW_3);
                }
            }
        }
        // IV-V1-2-1 修正終了
    }

    /**
     * <p>[概 要] ソート処理のためにComparatorクラスを拡張したクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0066SI4対応により削除。</p>
     */
//    private class EventComparator implements Comparator {
//
//        /** ソート対象のカラムの位置 */
//        private int index = 0;
//
//        /**
//         * <p>[概 要] 操作履歴項目のイベント区分を設定します。</p>
//         * <p>[詳 細] 特にありません。</p>
//         * <p>[備 考] 特にありません。</p>
//         * @param newIndex ソート対象のインデックス
//         */
//        public void setIndex(int newIndex) {
//            this.index = newIndex;
//        }
//
//        /**
//         * <p>[概 要] 操作履歴項目のイベント区分を設定します。</p>
//         * <p>[詳 細] 特にありません。</p>
//         * <p>[備 考] 特にありません。</p>
//         * @param o1 比較対象の最初のオブジェクト
//         * @param o2 比較対象の2番目のオブジェクト
//         * @return 最初の引数が2番目の引数より小さい場合は負の整数、両方が等しい場合は 0、
//         * 最初の引数が 2 番目の引数より大きい場合は正の整数
//         */
//        public int compare(Object o1 , Object o2) {
//            Object[] obj1 = (Object[]) o1;
//            Object[] obj2 = (Object[]) o2;
//
//            String str1 = (String)obj1[index];
//            String str2 = (String)obj2[index];
//            return (str1.compareTo(str2));
//        }
//    }

    /**
     * <p>[概 要] カラムヘッダーの全詳細行表示ボタン又は全詳細行非表示ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e          アクションイベント
     * @param hiddenFlag 非表示の場合は true、そうでなければ false
     */
    private void buttonAllHiddenChangedActionPerformed(ActionEvent e, boolean hiddenFlag) {

        // 可視テーブル
        BaseTable viewTable;

        // 故障発生状況一覧テーブルが可視の場合
        if (tableEventHistoryDisp.isVisible()) {
            viewTable = tableEventHistoryDisp;
        } else {
            viewTable = bufferTableEventHistoryDisp;
        }

        // スナップショットを取得
        List snapshot = viewTable.getSnapShotGroupRowList();

        int maxSize = snapshot.size();
        for (int i = 0; i < maxSize; i++) {

            // 行グループを取得
            IBaseTableRowGroup tableRowGroup = (IBaseTableRowGroup) snapshot.get(i);
            // 行グループの行数を取得
            int rowCount = tableRowGroup.getGroupRowCount();
            // 行グループの行数を判定(3行以上の場合は、詳細行有り)
            if (MAIN_HEADER_ROW < rowCount) {

                // 行グループより1番目の行を取得
                IBaseTableRow tablerow = tableRowGroup.getTableRow(0);
                // 1番目の行に詳細行表示ボタン又は詳細行非表示ボタンがある場合
                if (!tablerow.getValueAt(COL_CELL_BUTTON).equals("")) {

                    // 1番目の行より詳細行表示ボタン又は詳細行非表示ボタンを取得
                    BaseButton button = (BaseButton) tablerow.getValueAt(COL_CELL_BUTTON);

                    // 詳細行表示の場合
                    if (!hiddenFlag) {

                        button.setText("▲");
                    } else {

                        button.setText("▼");
                    }
                }

                // データヴューを取得
                //IV-V1-2-1 修正開始
                //BaseTableDataView dataView = (BaseTableDataView) viewTable.getDataView();
                //int viewRowIndex = dataView.getViewRowIndex(tableRowGroup);
                int viewRowIndex = viewTable.getRowIndexView(tableRowGroup);
                //IV-V1-2-1 修正終了
                if (0 <= viewRowIndex) {

                    for (int j = MAIN_HEADER_ROW; j < rowCount; j++) {

                        int index = viewRowIndex + j;
                        // 行グループより行を取得
                        tablerow = tableRowGroup.getTableRow(j);
                        // 行の表示フラグを設定
                        tablerow.setHidden(hiddenFlag);
                        // 行グループの表示フラグを設定
                        //IV-V1-2-1 修正開始
                        //viewTable.setRowHidden(index, tablerow.isHidden());
                        viewTable.setRowHidden(index, tablerow.isHidden(), tableRowGroup, tablerow);
                        sPane.setViewportView(viewTable);
                        //IV-V1-2-1 修正終了
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     */
    private void writeInformationLog(String messageId, String[] messageValues) {

        InformationLogHelper logHelper = new InformationLogHelper();

        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);

        logHelper.writeLog();

    }

    /**
     * <p>[概 要] セルに埋め込むボタンのアクションリスナのクラスです。</p>
     * <p>[詳 細] 診断情報のボタンのリスナークラス。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
     * <p>[履 歴] 2006/04/28 CWK2-0040SI4対応により追加
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 千葉 哲也 初版
     */
    private class SindanButtonActionListener implements ActionListener {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: EventHistoryDispAlarmCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * ボタンが設定されたグループのインデックスです。
         */
        private int rowGroupCnt = 0;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param rowGroupCnt セルに埋め込むボタン
         */
        public SindanButtonActionListener(int rowGroupCnt) {
            this.rowGroupCnt = rowGroupCnt;
        }

        /**
         * <p>[概 要] セルに埋め込むボタンのアクションを実行します。</p>
         * <p>[詳 細] 診断情報有りボタン押下時のアクションです。</p>
         * <p>[備 考] 特にありません。</p>
         * @param event アクションイベント
         */
        public void actionPerformed(ActionEvent event) {
            CheckInfoDispCL frame = new CheckInfoDispCL();

            frame.setVisible(true);
            frame.receiveParentParameter(getParameter());
            frame.displayCheckInfoDisp();
        }
        /**
         * <p>[概 要] 診断情報へ渡すパラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 診断情報画面パラメータ
         */
        public CheckInfoDispCP getParameter() {
            // 診断情報パラメータのインスタンスを生成します。
            CheckInfoDispCP checkInfoCp = new CheckInfoDispCP();
            // BOを取得します。
            EventHistorySrchDataBO dataBo = (EventHistorySrchDataBO)evnetHistoryDataList.get(rowGroupCnt);

            // ブロック支店ＣＤ
            checkInfoCp.setSitenCd(dataBo.getSitenCd());
            // ブロック支店名称
            checkInfoCp.setSitenNm(dataBo.getSitenNm());
            // 東西ＯＰＣ識別ＣＤ
            checkInfoCp.setOpssbtCd(dataBo.getOpsSbtCd());
            // 県域支店ＣＤ
            checkInfoCp.setEigyoCd(dataBo.getEigyoCd());
            // 県域支店名称
            checkInfoCp.setEigyoNm(dataBo.getEigyoNm());
            // サービスセンタＣＤ
            checkInfoCp.setScCd(dataBo.getScCd());
            // サービスセンタ名称
            checkInfoCp.setScNm(dataBo.getScNm());
            // 資産管理会社ＣＤ
            checkInfoCp.setSisnkaiCd(dataBo.getSisnkaiBiCd());
            // 資産管理会社名称
            checkInfoCp.setSisnkaiNm(dataBo.getSisnkaiNmBil());
            // ビルＩＤ
            checkInfoCp.setBillId(dataBo.getBillId());
            // ビル名称
            checkInfoCp.setBillNm(dataBo.getBillNm());
            // ビル読み仮名
            checkInfoCp.setBillKnm(dataBo.getBillKnm());
            // ビルランクＣＤ
            checkInfoCp.setBlrankCd(dataBo.getBlrankCd());
            // ビルランク名称
            checkInfoCp.setBlrankNm(dataBo.getBlrankNm());
            // 監視装置ＩＤ
            checkInfoCp.setSotiId(dataBo.getSotiId());
            // 子監視装置ＩＤ
            checkInfoCp.setKoSotiId(dataBo.getKoSotiId());
            // 設置フロアＣＤ
            checkInfoCp.setFloorCd(dataBo.getFloorCd());
            // 設置フロア名称
            checkInfoCp.setFloorNm(dataBo.getFloorNm());
            // 監視装置名称（共有）
            checkInfoCp.setSotNm1(dataBo.getSotNm1());
            // 監視装置名称（個別）
            checkInfoCp.setSotNm2(dataBo.getSotNm2());
            // 号器
            checkInfoCp.setGoki(dataBo.getGoki());
            // 設備資産管理会社ＣＤ
            checkInfoCp.setSisnkaiCd2(dataBo.getSisnkaiSoCd());
            // 設備資産管理会社名称
            checkInfoCp.setSisnkaiNm2(dataBo.getSisnkaiNmSet());
            // 設備資産管理事業所ＣＤ
            checkInfoCp.setSisnjgshCd(dataBo.getSisnjgshCd());
            // 設備資産管理事業所名称
            checkInfoCp.setSisnjgshNm(dataBo.getSisnjgshNm());
            // 診断グループ識別
            checkInfoCp.setShindanG(dataBo.getShindanG());

            if (MHH.isDebug()) {
                MHH.debug("checkInfoCp = " + checkInfoCp.toString());
            }

            return checkInfoCp;
        }
    }

    /**
     * <p>[概 要] 親画面を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0143FC 対応により追加。</p>
     * @return 親画面
     */
    public AbstractFrame getParentFrame() {
        return parentFrame;
    }

    //IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 左クリックのマウスイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e マウスイベント
     */
    private void mouseLeftClickActnPerformed(MouseEvent e, EventHistoryDispAlarmCL eventHistoryDispAlarmCL) {
        if (e.getComponent() instanceof BaseTable) {
          BaseTable table = (BaseTable) e.getComponent();
            // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
            Point pt = e.getPoint();
            int cpRow = table.rowAtPoint(pt);
            int cpColumn = table.columnAtPoint(pt);
            // テーブル外を選択していた場合は処理を終了
            if (ROW_COLUMN_ERROR == cpRow || ROW_COLUMN_ERROR == cpColumn) {
                return;
            }
            if(cpRow < table.getRowCount() && cpRow >= 0 &&
                   cpColumn < table.getColumnCount() && cpColumn >= 0) {
               Object value = table.getValueAt(cpRow, cpColumn);
               if (value instanceof BaseButton) {
                   ((BaseButton) value).doClick();
               }
            }
        }
    }
    /**
     * <p>[概 要] 折り返し行のボーダーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param table 表示テーブル
     * @return 
     * @return テーブルデータ行
     */
    public void setVisibleBorder(BaseTable table, IBaseTableRowGroup group, int rowNum) {
        int viewRowIndex = (table.getRowIndexView(group) + rowNum);
        //IBaseTableRowGroup tableGroup = table.getTableRowGroup(viewRowIndex);
        //IBaseTableRow tablerow = tableGroup.getTableRow(rowNum);
        IBaseTableRow tablerow = table.getTableRow(viewRowIndex);
        for (int j = 0; j < COLUMN_WIDTH.length; j++) {
            MyBevelBorder cellBorder;
            BaseCellStyle cellStyle;
            cellStyle = tablerow.getCellStyleAt(j);
            cellBorder = cellStyle.getBorder();
            cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, 
                cellBorder.isLeftDrawFlag(), false, cellBorder.isRightDrawFlag());
            cellStyle.setBorder(cellBorder);
            tablerow.setCellStyleAt(cellStyle, j);
        }
    }
    //IV-V1-2-1 追加終了
}

/*
 * $Log: EventHistoryDispAlarmCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
