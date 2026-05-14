package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

//CW22-0184SI 追加行
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// CW22-0184SI 追加行
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
//CWK2-0061 S後 追加行
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
// IV-V1-2-1 追加開始
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
// IV-V1-2-1 追加終了

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
// CWK2-0290SI4 追加行
import jp.co.ntt_f.ops.base.util.misc.XMLUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
// IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
// IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataView;
// IV-V1-2-1 削除終了
// IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
// IV-V1-2-1 変更終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
// IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
// IV-V1-2-1 変更終了

import jp.co.ntt_f.ops.client.base.util.ClientUtil;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.base.util.ComUtilException;
import jp.co.ntt_f.ops.client.base.util.CsvHelper;
import jp.co.ntt_f.ops.client.base.util.CsvHelperException;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.base.util.XsltHelper;
import jp.co.ntt_f.ops.client.base.util.XsltHelperException;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.common.util.misc.FileNameMaker;
import jp.co.ntt_f.ops.client.common.util.misc.HtmlUtil;
import jp.co.ntt_f.ops.client.monitoring.common.OpcDefaultSort;
import jp.co.ntt_f.ops.client.monitoring.common.OpcSortParameters;
import jp.co.ntt_f.ops.client.monitoring.common.constants.DateFormatConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
// III-V2-2 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AlarmErasedEventParameters;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IDoubleBufferedTableOwner;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IDoubleBufferedTableOwner;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IMonitoringEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.ManyAlrmMskUnLockEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringEvent;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.TokuteiFlgEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.DoubleBufferingJuge;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.KeihoSibtJudge;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.TextHelper;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ChngShowBtnConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmDispFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;
import jp.co.ntt_f.ops.client.support.general.sort.sort.ISortCondInputCallBack;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCL;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCP;
import jp.co.ntt_f.ops.common.constants.EngineFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
// IV-V1-2-3 追加行
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ManyMaskFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
// IV-V1-2-1 追加行
import java.awt.Color;
// v3_2-365 追加開始
import java.awt.Cursor;
// IV-V1-2-1 削除行
//import java.awt.Image;

import javax.swing.ImageIcon;
// IV-V1-2-1 追加行
import javax.swing.JScrollPane;

import jp.co.ntt_f.ops.common.constants.TokuiFlgConstants;
import jp.co.ntt_f.ops.client.common.util.misc.SpecialtyInfoDispUtil;
import jp.co.ntt_f.ops.client.common.constants.SpecialtyInfoReqKindCdConstants;
// IV-V1-2-1 削除行
//import com.klg.jclass.table.JCCellPosition;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
//v3_2-365 追加開始
import jp.co.ntt_f.ops.common.constants.TokuteiOnFlgConstants;
import jp.co.ntt_f.ops.common.constants.XslFileNameConstants;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorymanage.eventhistorymanage.MoniterinigEventHistoryBO;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmBO;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailBO;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ManyAlarmMaskBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellBorder;
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了

/**
 * <p>[概 要] 警報確認詳細です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2005/12/28 CWK2-0283 PT  対応。
 *            2006/01/10 CWK2-0405 PT  対応。
 *            2006/02/17 CWK2-0089 SI3 対応。
 *            2006/05/02 CWK2-0147 SP  対応。
 *            2006/05/29 CWK2-0086 SP  対応。
 *            2006/06/05 CWK2-0290 SI4 対応。
 *            2006/06/12 CWK2-0107 PT2 対応。
 *            2006/08/04 CWK2-0061 MA  対応。
 *            2006/08/23 CWK2-0087 FC2 対応。
 *            2006/09/06 CWK2-0050 PT3 対応。
 *            2006/10/13 CWK2-0136 MA  対応。
 *            2007/01/15 v2_2-25,27 変更。
 *            2007/03/20 CW22-0184SI バグ修正。
 *            2007/03/15 CWK2-0061 S後 対応。
 *            2008/01/29 v3_2-365 変更。
 *            2008/03/06 CW32-0329SI 修正。
 *            2008/03/28 CW32-0408SI 修正
 *            2008/05/19 故障管理ID:0000047 対応。
 *            2012/08/09 CWII-1529SI バグ修正。
 *            2013/02/21 CWII-1831 修正。
 *            2020/12/25 III-V2-2 変更。
 *            2026/02/13 IV-V1-2-1 変更。
 *            2026/02/13 IV-V1-2-3 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 久保 崇
 * @author 2006/02/17 梶村 健太 CWK2-0089 SI3 バグ修正
 * @author 2006/05/02 橋本 浩一 CWK2-0147 SP  バグ修正
 * @author 2006/05/29 梶村 健太 CWK2-0086 SP  バグ修正
 * @author 2006/06/05 梶村 健太 CWK2-0290 SI4 バグ修正
 * @author 2006/06/12 梶村 健太 CWK2-0107 PT2 バグ修正
 * @author 2006/08/04 原口 雅則 CWK2-0061 MA  バグ修正
 * @author 2006/08/23 鈴木 加奈 CWK2-0087 FC2 メッセージ変更
 * @author 2006/09/06 西村 正英 CWK2-0050 PT3 バグ修正
 * @author 2006/10/13 原口 雅則 CWK2-0136 MA  バグ修正
 * @author 2007/01/15 李 可 v2_2-25,27 変更
 * @author 2007/04/04 田中 壮一 CW22-0262SI バグ修正
 * @author 2007/03/15 梶村 健太 CWK2-0061 S後 バグ修正
 * @author 2008/01/29 方 頴慧 v3_2-365 変更
 * @author 2008/03/06 方 頴慧 CW32-0329SI 修正
 * @author 2008/03/28 方 頴慧 CW32-0408SI 修正
 * @author 2008/05/19 阿部 雄太 故障管理ID:0000047 対応
 * @author 2012/08/09 水野 陽一 CWII-1529SI バグ改修
 * @author 2013/02/21 水野 陽一 CWII-1831 修正
 * @author 2020/12/25 鈴木 蒼也 III-V2-2 変更
 * @author 2026/02/13 金 スヒョン IV-V1-2-1 変更
 * @author 2026/02/13 金 スヒョン IV-V1-2-3 変更
 * @author 2026/04/30 彭 淮靖 IV-V1-2-1 削除
 */
public final class ConfirmAlarmDetailCL extends AbstractAsyncFrame
    implements ISortCondInputCallBack, IDoubleBufferedTableOwner {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(ConfirmAlarmDetailCL.class);
    
    // IV-V1-2-1 追加開始
    /**
     * スクロールペインです。
     */
    private JScrollPane sPane;
    // IV-V1-2-1 追加終了

    /**
     * 画面IDです。
     */
    public static final String FUNCTION_ID = "A010200";

    /**
     * 画面名称です。
     */
    public static final String FUNCTION_NAME = "警報確認詳細";

    /**
     * 多発警報マスク設定を行う場合に出力する確認ダイアログのメッセージIDです。
     */
    private static final String MANY_ALARM_SET_DIALOG = "CA01001";
    
    // IV-V1-2-3 追加開始
    /**
     * SMJ警報に対して多発警報マスク設定を行う場合に出力する確認ダイアログのメッセージIDです。
     */
    private static final String MANY_ALARM_SMJ_SET_DIALOG = "CA01023";
    // IV-V1-2-3 追加終了

    /**
     * ファイル出力エラーの場合に出力する際に使用するメッセージIDです。
     */
    private static final String OUTPUT_FILE_ERROR = "CZ00112";

    /**
     * ブラウザの表示に失敗した際に使用するメッセージID です。
     */
    private static final String DISP_BROWSER_ERROR = "CZ00115";

    /**
     * 処理例外の場合のメッセージIDです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * システムエラーの場合に出力する異常ログのメッセージIDです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * 警報確認詳細・イベント操作履歴のイベント内容です。
     */
    private static final String CONFIRMALARMDETAILCL_EVENT_MESSAGE = "警報確認";

    /**
     * テーブルカラムヘッダのデータです。
     */
    // v3_2-365 変更開始
    //private static final String[][] TABLE_COLUMN_HEADER = {
    //    {"フロア\nＲＥ状態\n",
    //     "設備・号器\n資産管理会社\n設備状態",
    //     "警報種別\n警報内容\n対応分類",
    //     "詳細情報\n\n",
    //     "",
    //     "",
    //     "",
    //     "診\n\n断",
    //     "解除\n情報\n",
    //     "確\n\n認"},
    //    {"", "", "", "", "▲", "", "", "", "", ""},
    //    {"", "", "", "", "▼", "発生情報", "復旧情報", "", "", ""}
    //};
    // v3_2-365 変更終了
    
    // IV-V1-2-1 変更開始
    // private static final String[][] TABLE_COLUMN_HEADER = {
    // {"フロア\nＲＥ状態\n",
    // "設備・号器\n資産管理会社\n設備状態",
    // "",
    // "警報種別\n警報内容\n対応分類",
    // "",
    // "詳細情報\n\n",
    // "",
    // "",
    // "",
    // "診\n\n断",
    // "解除\n情報\n",
    // "確\n\n認"},
    // {"", "", "", "", "", "", "▲", "", "", "", "", ""},
    // {"", "", "", "", "", "", "▼", "発生情報", "復旧情報", "", "", ""}
    // };
    private static final String[][] TABLE_COLUMN_HEADER = {
            {"フロア",
             "設備・号器",
             "",
             "警報種別",
             "",
             "詳細情報",
             "",
             "",
             "",
             "診",
             "解除",
             "確"},
            {"ＲＥ状態", "資産管理会社", "", "警報内容", "", "", "▲", "", "", "", "情報", ""},
            {"", "設備状態", "", "対応分類", "", "", "▼", "発生情報", "復旧情報", "断", "", "認"}
        };
    // IV-V1-2-1 変更終了
    /**
     * テーブルカラムヘッダグループの列数です。
     */
    public static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEADER[0].length;

    /**
     * テーブルの行の表示、非表示の境界となる行数を表します。
     */
    public static final int DISP_ROW_BOUND = 4;

    /**
     * ブロック支店名称(エリア)の文字列長です。
     */
    private static final int LEN_SITEN_NM = 10;

    /**
     * 県域支店名称の文字列長です。
     */
    private static final int LEN_EIGYO_NM = 10;

    /**
     * サービスセンタ名称の文字列長です。
     */
    private static final int LEN_SC_NM = 20;

    /**
     * ビルランク名称の文字列長です。
     */
    private static final int LEN_BLRANK_NM = 2;

    /**
     * ビル名称の文字列長です。
     */
    private static final int LEN_BILL_NM = 24;

    /**
     * ビル読み仮名の文字列長です。
     */
    private static final int LEN_BILL_KNM = 60;

    /**
     * 資産管理会社名称の文字列長です。
     */
    private static final int LEN_SISNKAI_NM = 40;

    /**
     * ENG設置の文字列長です。
     */
    private static final int LEN_ENG_NM = 10;

    /**
     * キャッシュリーダーからビル情報を取得する際の列番です。
     */
    private static final int CACHE_BILL_INFO = 0;

    /**
     * キャッシュリーダーから特定作業中フラグを取得する際の列番です。
     */
    private static final int CACHE_SPECIFIC_WORK_FLG = 0;

    /**
     * キャッシュリーダーから警報情報を取得する際の列番です。
     */
    private static final int CACHE_ALARM_INFO = 0;

    /**
     * キャッシュリーダーから警報情報を取得する際の列番です。
     */
    private static final int FIRST_CACHE_ALARM_INFO = 0;

    /**
     * キャッシュリーダーから警報情報を取得する際の列番です。
     */
    private static final int SECOND_CACHE_ALARM_INFO = 1;

    /**
     * 多発警報マスク設定の種別です。
     */
    private static final int DIALOG_MANY_ALARM_MASK = 0;

    /**
     * ボタン押下時の行インデックスです。
     */
    private int clickRowIndex = -1;
    // v3_2-365 変更開始
    ///**
    // * 詳細情報内容項目の列番です。
    // */
    //private static final int SELL_DETAILITEM = 3;
    //
    ///**
    // * 詳細情報ボタン項目の列番です。
    // */
    //private static final int SELL_DETAILBUTTONITEM = 4;
    //
    ///**
    // * 発生情報項目の列番です。
    // */
    //private static final int SELL_DETAILGENITEM = 5;
    //
    ///**
    // * 診断項目の列番です。
    // */
    //private static final int SELL_CHECKITEM = 7;
    /**
     * 設備情報内容項目の列番です。
     */
    private static final int SELL_SETUBIITEM = 1;
    /**
     * 設備特異情報内容項目の列番です。
     */
    private static final int SELL_SETUBITOKUIITEM = 2;
    /**
     * 警報種別内容項目の列番です。
     */
    private static final int SELL_KEIHOSBITEM = 3;
    /**
     * 警報種別特異情報内容項目の列番です。
     */
    private static final int SELL_KEIHOSBTOKUIITEM = 4;
    /**
     * 詳細情報内容項目の列番です。
     */
    private static final int SELL_DETAILITEM = 5;

    /**
     * 詳細情報ボタン項目の列番です。
     */
    private static final int SELL_DETAILBUTTONITEM = 6;

    /**
     * 発生情報項目の列番です。
     */
    private static final int SELL_DETAILGENITEM = 7;

    /**
     * 診断項目の列番です。
     */
    // IV-V1-2-1 削除行    
    //private static final int SELL_CHECKITEM = 8;
    // v3_2-365 変更開始
    /**
     * CSV出力時に使用する入局の「有」状態です。
     */
    private static final String ON_ENTER_STAT = "有";

    /**
     * CSV出力時に使用する入局の「無」状態です。
     */
    private static final String OFF_ENTER_STAT = "";

    /**
     * CSV出力時に使用する特定作業中の「有」状態です。
     */
    private static final String ON_SP_WORK = "有";

    /**
     * CSV出力時に使用する特定作業中の「無」状態です。
     */
    private static final String OFF_SP_WORK = "";

    /**
     * テーブルカラムヘッダーのサイズです。
     */
    // CWK2-0061 MA 修正開始
    //private static final int[] TABLE_COLUMN_WIDTH = {66, 246, 256, 102, 20, 112, 112, 20, 30, 20};
    // v3_2-365 変更開始
    //private static final int[] TABLE_COLUMN_WIDTH = {66, 246, 244, 102, 20, 118, 118, 20, 30, 20};
    private static final int[] TABLE_COLUMN_WIDTH = {66, 246, 25, 244, 25, 102, 20, 118, 118, 20, 30, 20};
    // v3_2-365 変更終了
    // CWK2-0061 MA 修正終了
    
    // IV-V1-2-1 追加開始
    /**
     * テーブル行のサイズです。
     */
    private static final int TABLE_HEADER_ROW_HEIGHT = 23;
    // IV-V1-2-1 追加終了

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static ConfirmAlarmDetailCL thisInstance = new ConfirmAlarmDetailCL();

    // CWK2-0050 PT3 追加開始
    /**
     * マウスアダプターです。
     */
    private ConfirmAlarmDetailMouseAdapter mouseAdapter = new ConfirmAlarmDetailMouseAdapter(this);
    // CWK2-0050 PT3 追加終了

    /**
     * ヘッダーパネルです。
     */
    private BasePanel panelHeader;

    /**
     * メインパネルです。
     */
    private BasePanel panelMain = null;

    /**
     * フッターパネルです。
     */
    private BasePanel panelFooter;

    /**
     * エリアを表示するラベルです。
     */
    private BaseLabel labelArea = null;

    /**
     * サービルセンタを表示するラベルです。
     */
    private BaseLabel labelServiceCenter = null;

    /**
     * 県域を表示するラベルです。
     */
    private BaseLabel labelPrefecture = null;

    /**
     * ビルを表示するラベルです。
     */
    private BaseLabel labelBil = null;

    /**
     * 資産管理会社を表示するラベルです。
     */
    private BaseLabel labelAsstManageCmpy = null;
    // v3_2-365 追加開始
    /**
     * 特異情報を表示するラベルです。
     */
    private BaseLabel labelBillTokui = null;

    /**
     * 特異情報マークです。
     */
    private static final ImageIcon IMAGE_ICON_UPDATE =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
                                + ClientUtil.FILE_SEPARATOR
                                + "tokui_mark_l.gif");
    // v3_2-365 追加終了

    /**
     * エンジン設置を表示するラベルです。
     */
    private BaseLabel labelENGEquip = null;

    /**
     * ビル状態を表示するラベルです。
     */
    private BaseLabel labelBilStat = null;
    
    // IV-V1-2-3 追加開始
    /**
     * Ｂ系警報発生状態を表示するラベルです。
     */
    private BaseLabel bkupAlarmGenStat = null;
    
    // IV-V1-2-3 追加終了

    /**
     * エリアを表示するテキストボックスです。
     */
    private BaseTextField textFieldArea = null;

    /**
     * 県域を表示するテキストボックスです。
     */
    private BaseTextField textFieldPrefecture = null;

    /**
     * サービスセンタを表示するテキストボックスです。
     */
    private BaseTextField textFieldServiceCenter = null;

    /**
     * ビルを表示するテキストボックスです。
     */
    private BaseTextField textFieldBil = null;

    /**
     * ビル読み仮名を表示するテキストボックスです。
     */
    private BaseTextField textFieldBilKana = null;

    /**
     * 資産管理会社を表示するテキストボックスです。
     */
    private BaseTextField textFieldAsstManageCmpy = null;

    /**
     * ENG設置を表示するテキストボックスです。
     */
    private BaseTextField textFieldENGEquip = null;

    /**
     * 入局中を表示するテキストボックスです。
     */
    private BaseTextField textFieldBilStatEnter = null;

    /**
     * 特定作業中を表示するテキストボックスです。
     */
    private BaseTextField textFieldBilStatSpecifyWork = null;
    
    // IV-V1-2-3 追加開始
    /**
     * Ｂ系警報発生状態（ＭＪ）を表示するテキストボックスです。
     */
    private BaseTextField textFieldbkupAlarmGenStatMJ = null;
    
    /**
     * Ｂ系警報発生状態（ＭＮ）を表示するテキストボックスです。
     */
    private BaseTextField textFieldbkupAlarmGenStatMN = null;
    
    /**
     * Ｂ系警報発生状態（通信異常）を表示するテキストボックスです。
     */
    private BaseTextField textFieldbkupAlarmGenStatCommTrouble = null;
    // IV-V1-2-3 追加終了

    /**
     * 並ベ替えボタンです。
     */
    private BaseButton buttonSort = null;

    /**
     * 印刷ボタンです。
     */
    private BaseButton buttonPrint = null;

    /**
     * ファイル出力ボタンです。
     */
    private BaseButton buttonOutPut = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton buttonClose = null;

    /**
     * 一括確認ボタンです。
     */
    private BaseButton buttonConfirm = null;

    /**
     * 最小表示ボタンです。
     */
    private BaseButton buttonAllHidden = null;

    /**
     * 最大表示ボタンです。
     */
    private BaseButton buttonAllShow = null;

    /**
     * テーブルです。
     */
    private BaseTable tableAlarmDetail = null;

    /**
     * バッファーテーブルです。
     */
    private BaseTable tableBufferAlarmDetail = null;
    
    // IV-V1-2-1 追加開始
    /**
     * ヘッダーテーブルです。
     */
    private BaseTable headerTable = null;
    // IV-V1-2-1 追加終了

    /**
     * 並べ替え条件の受け取り情報です。"00"で初期化します。
     */
    private String[] sortItem = {TableRowComparator.LIST_ITEM_VALUE[0][1],
                                 TableRowComparator.LIST_ITEM_VALUE[0][1],
                                 TableRowComparator.LIST_ITEM_VALUE[0][1],
                                 TableRowComparator.LIST_ITEM_VALUE[0][1]};

    /**
     * 昇順・降順の引渡し情報です。
     */
    private boolean[] orderList = {true, true, true, true};

    /**
     * 所有者／並べ替え条件入力画面間の遷移パラメータ情報です。
     */
    private SortCondInputCP sortCP = null;

    /**
     * 画面遷移パラメータの東西OPC識別CDです。
     */
    private int eandwOpcDistingCd = NullValueConstants.INT_NULL;

    /**
     * 画面遷移パラメータのビルIDです。
     */
    private String billId = null;

    /**
     * 画面遷移パラメータのブロック支店CDです。
     */
    private int blockBranchCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店名称です。
     */
    private String blockBranchNm = null;

    /**
     * 画面遷移パラメータの県域支店CDです。
     */
    private int kenikiBranchCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店名称です。
     */
    private String eigyoNm;

    /**
     * 画面遷移パラメータのサービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタ名称です。
     */
    private String scNm;

    /**
     * 監視資産管理会社CDです。
     */
    private int kSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 監視資産管理会社名称です。
     */
    private String kSisnkaiNm;

    /**
     * ビルランクCDです。
     */
    private int blrankCd = NullValueConstants.INT_NULL;

    /**
     * ビル状態情報のビルランク名称です。
     */
    private String billRankNm = null;

    /**
     * ビル状態情報のビル名称です。
     */
    private String billNm = null;

    /**
     * ビル状態情報のビル読み仮名です。
     */
    private String billKNm = null;

    /**
     * ビル状態情報の入局です。
     */
    private int enterStat = NullValueConstants.INT_NULL;

    /**
     * ビル状態情報のENG有無です。
     */
    private int engStat = NullValueConstants.INT_NULL;

    /**
     * CSV出力用に編集したビル状態情報の特定作業です。
     */
    private String csvSpWork = null;

    /**
     * CSV出力用に編集した入局です。
     */
    private String csvEnterStat = null;

    /**
     * 特定作業中フラグです。
     */
    private int tokuteiOnFlg = NullValueConstants.INT_NULL;
    
    // IV-V1-2-3 追加開始
    /**
     * Ｂ系ＭＪ警報（共有）件数です。
     */
    private int mjBComCnt = NullValueConstants.INT_NULL;
    
    /**
     * Ｂ系ＭＮ警報（共有）件数です。
     */
    private int mnBComCnt = NullValueConstants.INT_NULL;
    
    /**
     * Ｂ系通信異常警報（共有）件数です。
     */
    private int commTrblBComCnt = NullValueConstants.INT_NULL;
    
    /**
     * Ｂ系ＭＪ警報件数です。
     */
    private int mjBCnt = NullValueConstants.INT_NULL;
    
    /**
     * Ｂ系ＭＮ警報件数です。
     */
    private int mnBCnt = NullValueConstants.INT_NULL;
    
    /**
     * Ｂ系通信異常警報件数です。
     */
    private int commTrblBCnt = NullValueConstants.INT_NULL;
    // IV-V1-2-3 追加終了

    /**
     * 端末共通情報を取得します。
     */
    private ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

    /**
     * ダイアログです。
     */
    private MonitoringDialog dialog;

    /**
     * 並べ替え条件入力画面です。
     */
    private SortCondInputCL sortCondInputCL = null;

    //v2_2-27 追加開始
    /**
     * 警報確認詳細画面の警報復旧定数です。
     */
    private static final int FLG_FUKUKYUU = 0;
    //v2_2-27 追加終了

    /**
     * CSV出力時のビル詳細項目です。
     */
    private static final String[] CSV_BILL_DETAILS = {
        "エリア",
        "県域",
        "サービスセンタ",
        "ビルランク",
        "ビル",
        "ビル読み仮名",
        "ビル資産管理会社",
        "ＥＮＧ設置",
        "ビル状態（入局）",
        "ビル状態（特定作業）"
    };

    /**
     * CSV出力時の警報詳細項目です。
     */

    private static final String[] CSV_ALARM_DETAILS = {
        "フロア", "ＲＥ状態（試験中）",
        "設備名（共有）", "設備名（個別）", "号器", "ユニット台数", "設備資産管理会社",
        "設備資産管理事務所", "設備状態（試験中）", "設備状態（対応中）", "設備状態（新設中）",
        //v2_2-25 変更開始
        //"警報種別", "警報内容", "対応分類",
        //"警報種別", "警報内容", "対応分類", "自動情報配信有無",
        "警報種別", "警報内容", "対応分類", "自動情報配信",
        //v2_2-25 変更終了
        "警報発生日時", "発生情報",
        "警報復旧日時", "復旧情報",
        "診断",
        "解除情報"
    };

    /**
     * ボタン押下時の処理種別(ボタン種別)です。
     */
    private int dialogAnswer = NullValueConstants.INT_NULL;

    /**
     * 画面終了フラグです。
     */
    private boolean frameEndFlg = false;

    /**
     * 多発警報マスク設定処理を実行する行の警報情報です。
     */
    private ConfirmAlarmDetailAlarmInfo maskAlarmInfo = null;

    /**
     * 発生保持する警報の警報情報です。
     */
    private ConfirmAlarmDetailAlarmInfo maskTargetAlarmInfo = null;

    // CWK2-0136 MA 追加開始
    /**
     * １頁の規定行数です。
     */
    private static final int PAGE_LINE = 32;

    /**
     * 全角スペースです。
     */
    private static final String FULLSPACE = "　";
    // CWK2-0136 MA 追加終了

    /**
     * <p>[概 要] 画面遷移パラメータの東西OPC識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面遷移パラメータの東西OPC識別CD
     */
    public int getEandwOpcDistingCd() {
        return eandwOpcDistingCd;
    }

    /**
     * <p>[概 要] 画面遷移パラメータの東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param neweandwOpcDistingCd 画面遷移パラメータの東西OPC識別CD
     */
    public void setEandwOpcDistingCd(int neweandwOpcDistingCd) {
        eandwOpcDistingCd = neweandwOpcDistingCd;
    }

    /**
     * <p>[概 要] 画面遷移パラメータのビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面遷移パラメータのビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] 画面遷移パラメータのビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId 画面遷移パラメータのビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] 画面遷移パラメータのブロック支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面遷移パラメータのブロック支店CD
     */
    public int getBlockBranchCd() {
        return blockBranchCd;
    }

    /**
     * <p>[概 要] 画面遷移パラメータのブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newblockBranchCd 画面遷移パラメータのブロック支店CD
     */
    public void setBlockBranchCd(int newblockBranchCd) {
        blockBranchCd = newblockBranchCd;
    }

    /**
     * <p>[概 要] ビル状態情報のブロック支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状態情報のブロック支店名称
     */
    public String getSitenNm() {
        return blockBranchNm;
    }

    /**
     * <p>[概 要] ビル状態情報のブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newblockBranchNm ビル状態情報のブロック支店名称
     */
    public void setSitenNm(String newblockBranchNm) {
        blockBranchNm = newblockBranchNm;
    }

    /**
     * <p>[概 要] 画面遷移パラメータの県域支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面遷移パラメータの県域支店CD
     */
    public int getKenikiBranchCd() {
        return kenikiBranchCd;
    }

    /**
     * <p>[概 要] ビル状態情報の県域支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状態情報の県域支店名称
     */
    public String getEigyoNm() {
        return this.eigyoNm;
    }

    /**
     * <p>[概 要] ビル状態情報の県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNm ビル状態情報の県域支店名称
     */
    public void setEigyoNm(String newEigyoNm) {
        this.eigyoNm = newEigyoNm;
    }

    /**
     * <p>[概 要] 画面遷移パラメータの県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newkenikiBranchCd 画面遷移パラメータの県域支店CD
     */
    public void setKenikiBranchCd(int newkenikiBranchCd) {
        kenikiBranchCd = newkenikiBranchCd;
    }

    /**
     * <p>[概 要] 画面遷移パラメータのサービスセンタCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面遷移パラメータのサービスセンタCD
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] 画面遷移パラメータのサービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newscCd 画面遷移パラメータのサービスセンタCD
     */
    public void setScCd(int newscCd) {
        scCd = newscCd;
    }

    /**
     * <p>[概 要] サービスセンタ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    public String getScNm() {
        return this.scNm;
    }

    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNm サービスセンタ名称
     */
    public void setScNm(String newScNm) {
        this.scNm = newScNm;
    }

    /**
     * <p>[概 要] ビル状態情報の監視資産管理会社CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状態情報の監視資産管理会社CD
     */
    public int getKSisnkaiCd() {
        return this.kSisnkaiCd;
    }

    /**
     * <p>[概 要] ビル状態情報の監視資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd ビル状態情報の監視資産管理会社CD
     */
    public void setKSisnkaiCd(int newSisnkaiCd) {
        this.kSisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] 監視資産管理会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視資産管理会社名称
     */
    public String getKSisnkaiNm() {
        return this.kSisnkaiNm;
    }

    /**
     * <p>[概 要] 監視資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNm 監視資産管理会社名称
     */
    public void setKSisnkaiNm(String newSisnkaiNm) {
        this.kSisnkaiNm = newSisnkaiNm;
    }

    /**
     * <p>[概 要] ビルランクCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankCd ビルランクCD
     */
    public void setBlrankCd(int newBlrankCd) {
        this.blrankCd = newBlrankCd;
    }

    /**
     * <p>[概 要] ビルランクCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクCD
     */
    public int getBlrankCd() {
        return this.blrankCd;
    }

    /**
     * <p>[概 要] ビル状態情報のビルランク名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状態情報のビルランク名称
     */
    public String getBillRankNm() {
        return billRankNm;
    }

    /**
     * <p>[概 要] ビル状態情報のビルランク名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRankNm ビル状態情報のビルランク名称
     */
    public void setBillRankNm(String newBillRankNm) {
        billRankNm = newBillRankNm;
    }

    /**
     * <p>[概 要] ビル状態情報のビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状態情報のビル名称
     */
    public String getBillNm() {
        return billNm;
    }

    /**
     * <p>[概 要] CSV出力用ビル状態情報のビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力用ビル状態情報のビル名称
     */
    public String getCsvBillNm() {
        if (billNm == null) {
            return StringUtil.rightPadding(StringUtil.toEmptyString(billNm),
                    PaddingCharConstants.DOUBLE_QUEST,
                    LEN_BILL_NM);
        }
        return billNm;
    }

    /**
     * <p>[概 要] ビル状態情報のビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル状態情報のビル名称
     */
    public void setBillNm(String newBillNm) {
        billNm = newBillNm;
    }

    /**
     * <p>[概 要] ビル状態情報のビル読み仮名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状態情報のビル読み仮名
     */
    public String getBillKNm() {
        return billKNm;
    }

    /**
     * <p>[概 要] ビル状態情報のビル読み仮名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKNm ビル状態情報のビル読み仮名
     */
    public void setBillKNm(String newBillKNm) {
        billKNm = newBillKNm;
    }

    /**
     * <p>[概 要] ビル状態情報の入局を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状態情報の入局
     */
    public int getEnterStat() {
        return enterStat;
    }

    /**
     * <p>[概 要] ビル状態情報の入局を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnterStat ビル状態情報の入局
     */
    public void setEnterStat(int newEnterStat) {
        if (newEnterStat == NullValueConstants.INT_NULL) {
            // 入局が論理nullだった場合

            enterStat = 0;
        } else {
            enterStat = newEnterStat;
        }
    }

    /**
     * <p>[概 要] ビル状態情報のENG有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状態情報のENG有無
     */
    public int getEngStat() {
        return engStat;
    }

    /**
     * <p>[概 要] ビル状態情報のENG有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngStat ビル状態情報のENG有無
     */
    public void setEngStat(int newEngStat) {
        engStat = newEngStat;
    }

    /**
     * <p>[概 要] ビル状態情報の特定作業中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状態情報の特定作業中フラグ
     */
    public int getTokuteiOnFlg() {
        return this.tokuteiOnFlg;
    }

    /**
     * <p>[概 要] ビル状態情報の特定作業中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTokuteiOnFlg ビル状態情報の特定作業中フラグ
     */
    public void setTokuteiOnFlg(int newTokuteiOnFlg) {

        if (newTokuteiOnFlg == NullValueConstants.INT_NULL) {
            // 特定作業中フラグが論理nullだった場合

            this.tokuteiOnFlg = TokuteiOnFlgConstants.FLAG_OFF;
        } else {
            this.tokuteiOnFlg = newTokuteiOnFlg;
        }
    }
    
    // IV-V1-2-3 追加開始
    /**
     * <p>[概 要] Ｂ系ＭＪ警報（共有）件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系ＭＪ警報（共有）件数
     */
    int getMjBComCnt() {
        return this.mjBComCnt;
    }

    /**
     * <p>[概 要] Ｂ系ＭＪ警報（共有）件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMjBComCnt Ｂ系ＭＪ警報（共有）件数
     */
    void setMjBComCnt(int newMjBComCnt) {
        this.mjBComCnt = newMjBComCnt;
    }
    
    /**
     * <p>[概 要] Ｂ系ＭＮ警報（共有）件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系ＭＮ警報（共有）件数
     */
    int getMnBComCnt() {
        return this.mnBComCnt;
    }

    /**
     * <p>[概 要] Ｂ系ＭＮ警報（共有）件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMnBComCnt Ｂ系ＭＮ警報（共有）件数
     */
    void setMnBComCnt(int newMnBComCnt) {
        this.mnBComCnt = newMnBComCnt;
    }
    
    /**
     * <p>[概 要] Ｂ系通信異常警報（共有）件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系通信異常警報（共有）件数
     */
    int getCommTrblBComCnt() {
        return this.commTrblBComCnt;
    }

    /**
     * <p>[概 要] Ｂ系通信異常警報（共有）件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTrblComCnt Ｂ系通信異常警報（共有）件数
     */
    void setCommTrblBComCnt(int newCommTrblBComCnt) {
        this.commTrblBComCnt = newCommTrblBComCnt;
    }
    
    /**
     * <p>[概 要] Ｂ系ＭＪ警報件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系ＭＪ警報件数
     */
    int getMjBCnt() {
        return this.mjBCnt;
    }

    /**
     * <p>[概 要] Ｂ系ＭＪ警報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMjBCnt Ｂ系ＭＪ警報件数
     */
    void setMjBCnt(int newMjBCnt) {
        this.mjBCnt = newMjBCnt;
    }
    
    /**
     * <p>[概 要] Ｂ系ＭＮ警報件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系ＭＮ警報件数
     */
    int getMnBCnt() {
        return this.mnBCnt;
    }

    /**
     * <p>[概 要] Ｂ系ＭＮ警報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMnBCnt Ｂ系ＭＮ警報件数
     */
    void setMnBCnt(int newMnBCnt) {
        this.mnBCnt = newMnBCnt;
    }
    
    /**
     * <p>[概 要] Ｂ系通信異常警報件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系通信異常警報件数
     */
    int getCommTrblBCnt() {
        return this.commTrblBCnt;
    }

    /**
     * <p>[概 要] Ｂ系通信異常警報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTrblBCnt Ｂ系通信異常警報件数
     */
    void setCommTrblBCnt(int newCommTrblBCnt) {
        this.commTrblBCnt = newCommTrblBCnt;
    }
    // IV-V1-2-3 追加終了

    /**
     * <p>[概 要] CSV出力用に編集した特定作業を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力用に編集した特定作業
     */
    public String getSpWork() {
        return csvSpWork;
    }

    /**
     * <p>[概 要] CSV出力用に編集した特定作業を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSpWork CSV出力用に編集した特定作業
     */
    public void setSpWork(String newSpWork) {
        csvSpWork = newSpWork;
    }

    /**
     * <p>[概 要] CSV出力用に編集した入局を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力用に編集した入局
     */
    public String getCsvEnterStat() {
        return csvEnterStat;
    }

    /**
     * <p>[概 要] CSV出力用に編集した入局を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCsvEnterStat CSV出力用に編集した入局
     */
    public void setCsvEnterStat(String newCsvEnterStat) {
        csvEnterStat = newCsvEnterStat;
    }

    /**
     * <p>[概 要] 画面終了フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 多発警報マスク設定時に他クラスから使用するため、アクセス修飾子を付与していません。</p>
     * @param newFrameEndFlg 画面終了フラグ
     */
    void setFrameEndFlg(boolean newFrameEndFlg) {
        frameEndFlg = newFrameEndFlg;
    }

    /**
     * <p>[概 要] 多発警報マスク設定処理を実行する行の警報情報を取得します。</p>
     * <p>[詳 細] 多発警報マスク設定時に使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 多発警報マスク設定処理を実行する行の警報情報
     */
    ConfirmAlarmDetailAlarmInfo getMaskAlarmInfo() {
        return maskAlarmInfo;
    }

    /**
     * <p>[概 要] 多発警報マスク設定処理を実行する行の警報情報を設定します。</p>
     * <p>[詳 細] 多発警報マスク設定時に使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMaskAlarmInfo 多発警報マスク設定処理を実行する行の警報情報
     */
    void setMaskAlarmInfo(ConfirmAlarmDetailAlarmInfo newMaskAlarmInfo) {
        maskAlarmInfo = newMaskAlarmInfo;
    }

    /**
     * <p>[概 要] 発生保持する警報の警報情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生保持する警報の警報情報
     */
    ConfirmAlarmDetailAlarmInfo getTargetMaskAlarmInfo() {
        return maskTargetAlarmInfo;
    }

    /**
     * <p>[概 要] 発生保持する警報の警報情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMaskTargetAlarmInfo 発生保持する警報の警報情報
     */
    void setTargetMaskAlarmInfo(ConfirmAlarmDetailAlarmInfo newMaskTargetAlarmInfo) {
        maskTargetAlarmInfo = newMaskTargetAlarmInfo;
    }

    /**
     * <p>[概 要] このクラスの唯一のインスタンスを返します。</p>
     * <p>[詳 細] 特に有りません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 唯一のインスタンス
     */
    public static ConfirmAlarmDetailCL getInstance() {
        return thisInstance;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private ConfirmAlarmDetailCL() {
        // v3_2-365 変更行
        //super(false, false, 1024);
        // IV-V1-2-1 変更行
        //super(false, false, 1074);
        super(false, false, 1074 + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <P>[履 歴] CW22-0184SI バグ修正。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        // 機能ID設定
        this.setFunctionId(FUNCTION_ID);
        // タイトル設定
        this.setTitle(FUNCTION_NAME);

        //CW22-0184SI 削除開始
        //// 位置とサイズを設定
        //setLocation(0, 40);
        //setSize(1024, 700);
        //CW22-0184SI 削除終了
        // 画面クローズイベント設定
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        // コンテントペインを設定
        this.setContentPane(getPanelMain());
        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「並べ替えボタン」をフォーカスオーダーに設定
        order.addOrderComponent(buttonSort);
        // 「印刷ボタン」をフォーカスオーダーに設定
        order.addOrderComponent(buttonPrint);
        // 「ファイル出力ボタン」をフォーカスオーダーに設定
        order.addOrderComponent(buttonOutPut);
        // 「一括確認ボタン」をフォーカスオーダーに設定
        order.addOrderComponent(buttonConfirm);
        // 「閉じるボタン」をフォーカスオーダーに設定
        order.addOrderComponent(buttonClose);
        // フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(order);
    }

    /**
     * <p>[概 要] 警報確認詳細画面表示処理を実行します。</p>
     * <p>[詳 細] 警報確認詳細画面は監視情報管理からの自動起動、警報確認一覧から
     *            手動での起動で1つの画面インスタンスに対して同時に操作が行われる可能
                  性があるため、このメソッドにて同期を取り画面を起動します。</p>
     * <P>[履 歴] CW22-0184SI バグ修正。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cp 警報確認詳細画面間パラメータ
     */
    public void show(ConfirmAlarmDetailCpIF cp) {

        //CW22-0184SI 追加開始
        // 画面位置と画面サイズを復元する
        // v3_2-365 変更行
        //setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1024, 700, 0, 40));
        //故障管理ID:0000047 変更開始
        //setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1074, 700, 0, 40));
        if (!thisInstance.isVisible()) {
            // IV-V1-2-1 変更行
            //setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1074, 700, 0, 40));
            setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1074 + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT,
            700 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM, 0, 40));
        }
        //故障管理ID:0000047 変更終了
        //CW22-0184SI 追加終了
        // 画面可視化
        setVisible(true);
        // 警報確認詳細画面初期表示処理実行
        displayConfirmAlarmDetail(cp);
    }

    /**
     * <p>[概 要] メインパネルを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel メインパネル
     */
    private BasePanel getPanelMain() {

        if (panelMain == null) {
            // メインパネル作成
            panelMain = new BasePanel();
            panelMain.setLayout(null);
            panelMain.add(getPanelHeader(), null);
            // IV-V1-2-1 削除開始
            // panelMain.add(getTableAlarmDetail(), null);
            // panelMain.add(getTableBufferAlarmDetail(), null);
            // IV-V1-2-1 削除終了
            
            // IV-V1-2-1 追加開始
            // スクロールバーの表示設定を垂直は必要になったら表示、水平も必要になったら表示に設定して生成
            sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
            sPane.setLocation(8, 189);
            sPane.setSize(1052, 435);
            sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPane.setBorder(new LineBorder(Color.BLACK, 0));
            sPane.setVisible(true);

            // ヘッダーテーブル作成
            headerTable = createTable();
            
            // カラムヘッダーを生成
            IBaseTableRowGroup columnHeader = createColumnHeader();
            
            // ヘッダーテーブルにカラムヘッダーを設定
            headerTable.setColumnHeader(columnHeader);
            headerTable.setLocation(8,120);
            headerTable.setSize(1052, 69);
            
            // ヘッダーテーブル用のスクロールペインを生成
            // これをしないと警報情報表示用のテーブルとサイズがずれてしまうため
            JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(8, 120);
            sPaneHeader.setSize(1052, 69);
            sPaneHeader.setVisible(true);
            sPaneHeader.setViewportView(headerTable);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK, 0));
            // スクロールペインのスクロールバー表示領域の背景色を設定
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            panelMain.add(sPaneHeader,null);
            
            // テーブル作成
            getTableAlarmDetail();
            
            // バッファーテーブル作成
            getTableBufferAlarmDetail();
            
            panelMain.add(sPane,null);
            // IV-V1-2-1 追加終了
            panelMain.add(getPanelFooter(), null);
        }
        return panelMain;
    }

    /**
     * <p>[概 要] ヘッダーパネルを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ヘッダーパネル
     */
    protected BasePanel getPanelHeader() {

        if (panelHeader == null) {

            // ヘッダーパネル作成
            panelHeader = new BasePanel();
            panelHeader.setLayout(null);
            panelHeader.setLocation(8, 5);
            // v3_2-365 変更行
            //panelHeader.setSize(1002, 115);
            panelHeader.setSize(1052, 115);
            panelHeader.add(getButtonSort(), null);
            panelHeader.add(getButtonPrint(), null);
            panelHeader.add(getButtonOutPut(), null);
            panelHeader.add(getButtonClose(), null);
            panelHeader.add(getLabelArea(), null);
            panelHeader.add(getLabelServiceCenter(), null);
            panelHeader.add(getLabelPrefecture(), null);
            panelHeader.add(getLabelBil(), null);
            panelHeader.add(getLabelAsstManageCmpy(), null);
            panelHeader.add(getLabelENGEquip(), null);
            panelHeader.add(getLabelBilStat(), null);
            // IV-V1-2-3 追加開始
            panelHeader.add(getBkupAlarmGenStat(), null);
            panelHeader.add(getTextFieldbkupAlarmGenStatMJ(), null);
            panelHeader.add(getTextFieldbkupAlarmGenStatMN(), null);
            panelHeader.add(getTextFieldbkupAlarmGenStatCommTrouble(), null);
            // IV-V1-2-3 追加終了
            panelHeader.add(getTextFieldArea(), null);
            panelHeader.add(getTextFieldPrefecture(), null);
            panelHeader.add(getTextFieldServiceCenter(), null);
            panelHeader.add(getTextFieldBil(), null);
            panelHeader.add(getTextFieldBilKana(), null);
            // v3_2-365 追加開始
            panelHeader.add(getLabelBillTokui(), null);
            // v3_2-365 追加終了
            panelHeader.add(getTextFieldAsstManageCmpy(), null);
            panelHeader.add(getTextFieldENGEquip(), null);
            panelHeader.add(getTextFieldBilStatEnter(), null);
            panelHeader.add(getTextFieldBilStatSpecifyWork(), null);
        }
        return panelHeader;
    }

    /**
     * <p>[概 要] フッターパネルを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フッターパネル
     */
    protected BasePanel getPanelFooter() {

        if (panelFooter == null) {
            panelFooter = new BasePanel();
            panelFooter.setLayout(null);
            panelFooter.setLocation(8, 630);
            // v3_2-365 変更行
            //panelFooter.setSize(1002, 30);
            panelFooter.setSize(1052, 30);
            panelFooter.add(getButtonLumpSumConfirm(), null);
        }
        return panelFooter;
    }

    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアラベル
     */
    private BaseLabel getLabelArea() {

        if (labelArea == null) {

            labelArea = new BaseLabel();
            labelArea.setText("エリア ：");
            labelArea.setLocation(10, 35);
            labelArea.setSize(90, 20);
        }
        return labelArea;
    }

    /**
     * <p>[概 要] エリアテキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアテキストボックス
     */
    private BaseTextField getTextFieldArea() {

        if (textFieldArea == null) {
            textFieldArea = new BaseTextField();
            textFieldArea.setLimitLen(LEN_SITEN_NM, false);
            textFieldArea.setEditable(false);
            textFieldArea.setLocation(100, 35);
            textFieldArea.setSize(68, 20);
        }
        return textFieldArea;
    }

    /**
     * <p>[概 要] 県域ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域ラベル
     */
    private BaseLabel getLabelPrefecture() {

        if (labelPrefecture == null) {

            labelPrefecture = new BaseLabel();
            labelPrefecture.setText("県域 ：");
            labelPrefecture.setLocation(180, 35);
            labelPrefecture.setSize(50, 20);
        }
        return labelPrefecture;
    }

    /**
     * <p>[概 要] 県域テキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域テキストボックス
     */
    private BaseTextField getTextFieldPrefecture() {

        if (textFieldPrefecture == null) {
            textFieldPrefecture = new BaseTextField();
            textFieldPrefecture.setLimitLen(LEN_EIGYO_NM, false);
            textFieldPrefecture.setEditable(false);
            textFieldPrefecture.setLocation(230, 35);
            textFieldPrefecture.setSize(68, 20);
        }
        return textFieldPrefecture;
    }

    /**
     * <p>[概 要] サービスセンタラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタラベル
     */
    private BaseLabel getLabelServiceCenter() {

        if (labelServiceCenter == null) {

            labelServiceCenter = new BaseLabel();
            labelServiceCenter.setText("サービスセンタ ：");
            labelServiceCenter.setLocation(310, 35);
            labelServiceCenter.setSize(110, 20);
        }
        return labelServiceCenter;
    }

    /**
     * <p>[概 要] サービスセンタテキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタテキストボックス
     */
    private BaseTextField getTextFieldServiceCenter() {

        if (textFieldServiceCenter == null) {
            textFieldServiceCenter = new BaseTextField();
            textFieldServiceCenter.setLimitLen(LEN_SC_NM, false);
            textFieldServiceCenter.setEditable(false);
            textFieldServiceCenter.setLocation(420, 35);
            textFieldServiceCenter.setSize(128, 20);
        }
        return textFieldServiceCenter;
    }

    /**
     * <p>[概 要] ビルラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルラベル
     */
    private BaseLabel getLabelBil() {

        if (labelBil == null) {

            labelBil = new BaseLabel();
            labelBil.setText("ビル ：");
            labelBil.setLocation(10, 60);
            labelBil.setSize(90, 20);
        }
        return labelBil;
    }

    /**
     * <p>[概 要] ビル名テキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/08/09 CWII-1529SIバグ修正。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルテキストボックス
     */
    private BaseTextField getTextFieldBil() {

        if (textFieldBil == null) {
            textFieldBil = new BaseTextField();
            // CWII-1529 SI 修正行
            // textFieldBil.setLimitLen(LEN_BILL_NM, false);
            textFieldBil.setLimitLen(LEN_BLRANK_NM + LEN_BILL_NM, false);
            textFieldBil.setEditable(false);
            textFieldBil.setLocation(100, 60);
            textFieldBil.setSize(164, 20);
        }
        return textFieldBil;
    }

    /**
     * <p>[概 要] ビル読み仮名テキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名テキストボックス
     */
    private BaseTextField getTextFieldBilKana() {

        if (textFieldBilKana == null) {
            textFieldBilKana = new BaseTextField();
            textFieldBilKana.setLimitLen(LEN_BILL_KNM, false);
            textFieldBilKana.setEditable(false);
            textFieldBilKana.setLocation(265, 60);
            textFieldBilKana.setSize(368, 20);
        }
        return textFieldBilKana;
    }

    /**
     * <p>[概 要] ビル特異情報ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_2-365 新規。</p>
     * @return ビル特異情報ラベル
     */
    private BaseLabel getLabelBillTokui() {

        if (labelBillTokui == null) {

            labelBillTokui = new BaseLabel();
            labelBillTokui.setLocation(638, 55);
            labelBillTokui.setSize(30, 30);
            labelBillTokui.addMouseMotionListener(new MouseMotionListener() {

                public void mouseDragged(MouseEvent event) {
                }

                public void mouseMoved(MouseEvent event) {
                    int cursorType = Cursor.getDefaultCursor().getType();
                    BaseLabel label = (BaseLabel) event.getComponent();
                    Object o = label.getIcon();

                    if (o instanceof ImageIcon) {

                        cursorType = Cursor.HAND_CURSOR;
                    }
                    label.setCursor(Cursor.getPredefinedCursor(cursorType));
                }
            });
            labelBillTokui.addMouseListener(new MouseListener() {

                public void mouseClicked(MouseEvent e) {
                    // CW32-0329SI 追加開始
                    if (e.getButton() == MouseEvent.BUTTON1) {
                    // CW32-0329SI 追加終了
                        // マウスで左クリックされたとき
                        BaseLabel label = (BaseLabel) e.getComponent();
                        Object o = label.getIcon();

                        if (o instanceof ImageIcon) {

                            String opcDistingCd = null;
                            if (getEandwOpcDistingCd() != NullValueConstants.INT_NULL) {
                                opcDistingCd = String.valueOf(getEandwOpcDistingCd());
                            }
                            // 特異情報管理機能の呼び出し処理
                            SpecialtyInfoDispUtil.specialtyInfoDisp(SpecialtyInfoReqKindCdConstants.BILL_REQCD,
                                    opcDistingCd, getBillId());
                        }
                    // CW32-0329SI 追加開始
                    }
                    // CW32-0329SI 追加終了
                }

                public void mouseEntered(MouseEvent e) {
                }

                public void mouseExited(MouseEvent e) {
                }

                public void mousePressed(MouseEvent e) {
                }

                public void mouseReleased(MouseEvent e) {
                }

            });
        }
        return labelBillTokui;
    }

    /**
     * <p>[概 要] 資産管理会社ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ラベル
     */
    private BaseLabel getLabelAsstManageCmpy() {

        if (labelAsstManageCmpy == null) {

            labelAsstManageCmpy = new BaseLabel();
            labelAsstManageCmpy.setText("資産管理会社 ：");
            labelAsstManageCmpy.setLocation(10, 85);
            labelAsstManageCmpy.setSize(90, 20);
        }
        return labelAsstManageCmpy;
    }

    /**
     * <p>[概 要] 資産管理会社テキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社テキストボックス
     */
    private BaseTextField getTextFieldAsstManageCmpy() {

        if (textFieldAsstManageCmpy == null) {
            textFieldAsstManageCmpy = new BaseTextField();
            textFieldAsstManageCmpy.setLimitLen(LEN_SISNKAI_NM, false);
            textFieldAsstManageCmpy.setEditable(false);
            textFieldAsstManageCmpy.setLocation(100, 85);
            textFieldAsstManageCmpy.setSize(248, 20);
        }
        return textFieldAsstManageCmpy;
    }

    /**
     * <p>[概 要] ＥＮＧ設置ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＥＮＧ設置ラベル
     */
    private BaseLabel getLabelENGEquip() {

        if (labelENGEquip == null) {

            labelENGEquip = new BaseLabel();
            labelENGEquip.setText("ＥＮＧ設置：");
            // v3_2-365 変更行
            //labelENGEquip.setLocation(734, 35);
            labelENGEquip.setLocation(774, 35);
            labelENGEquip.setSize(75, 20);
        }
        return labelENGEquip;
    }

    /**
     * <p>[概 要] ENG設置テキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG設置テキストボックス
     */
    private BaseTextField getTextFieldENGEquip() {

        if (textFieldENGEquip == null) {
            textFieldENGEquip = new BaseTextField();
            textFieldENGEquip.setLimitLen(LEN_ENG_NM, false);
            textFieldENGEquip.setEditable(false);
            textFieldENGEquip.setHorizontalAlignment(BaseTextField.LEFT);
            // v3_2-365 変更行
            //textFieldENGEquip.setLocation(809, 35);
            textFieldENGEquip.setLocation(859, 35);
            textFieldENGEquip.setSize(90, 20);
        }
        return textFieldENGEquip;
    }

    /**
     * <p>[概 要] ビル状態ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状態ラベル
     */
    private BaseLabel getLabelBilStat() {

        if (labelBilStat == null) {

            labelBilStat = new BaseLabel();
            labelBilStat.setText("ビル状態：");
            // v3_2-365 変更行
            //labelBilStat.setLocation(738, 60);
            labelBilStat.setLocation(788, 60);
            labelBilStat.setSize(71, 20);
        }
        return labelBilStat;
    }

    /**
     * <p>[概 要] 入局中テキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 入局中テキストボックス
     */
    private BaseTextField getTextFieldBilStatEnter() {

        if (textFieldBilStatEnter == null) {
            textFieldBilStatEnter = new BaseTextField();
            textFieldBilStatEnter.setHorizontalAlignment(BaseTextField.CENTER);
            textFieldBilStatEnter.setEnabled(false);
            textFieldBilStatEnter.setValue("入局中");
            textFieldBilStatEnter.setFont(FontFactory.getDefaultBoldFont());
            // v3_2-365 変更行
            //textFieldBilStatEnter.setLocation(809, 60);
            textFieldBilStatEnter.setLocation(859, 60);
            textFieldBilStatEnter.setSize(90, 20);
            textFieldBilStatEnter.setBackground(ScreenColorConstants.BACK_INTO_WORK_OFF);
            textFieldBilStatEnter.setDisabledTextColor(ScreenColorConstants.CHAR_INTO_WORK_OFF);
        }
        return textFieldBilStatEnter;
    }

    /**
     * <p>[概 要] 特定作業中テキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特定作業中テキストボックス
     */
    private BaseTextField getTextFieldBilStatSpecifyWork() {

        if (textFieldBilStatSpecifyWork == null) {
            textFieldBilStatSpecifyWork = new BaseTextField();
            textFieldBilStatSpecifyWork.setHorizontalAlignment(BaseTextField.CENTER);
            textFieldBilStatSpecifyWork.setEnabled(false);
            textFieldBilStatSpecifyWork.setValue("特定作業");
            textFieldBilStatSpecifyWork.setFont(FontFactory.getDefaultBoldFont());
            // v3_2-365 変更行
            //textFieldBilStatSpecifyWork.setLocation(904, 60);
            textFieldBilStatSpecifyWork.setLocation(954, 60);
            textFieldBilStatSpecifyWork.setSize(90, 20);
            textFieldBilStatSpecifyWork.setBackground(ScreenColorConstants.BACK_SPE_WORK_OFF);
            textFieldBilStatSpecifyWork.setDisabledTextColor(ScreenColorConstants.CHAR_SPE_WORK_OFF);
        }
        return textFieldBilStatSpecifyWork;
    }
    
    // IV-V1-2-3 追加開始
    /**
     * <p>[概 要] Ｂ系警報発生状態ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系警報発生状態ラベル
     */
    private BaseLabel getBkupAlarmGenStat() {

        if (bkupAlarmGenStat == null) {

          bkupAlarmGenStat = new BaseLabel();
          bkupAlarmGenStat.setText("Ｂ系警報発生状態：");
          bkupAlarmGenStat.setLocation(740, 85);
          bkupAlarmGenStat.setSize(150, 20);
        }
        return bkupAlarmGenStat;
    }
    
    /**
     * <p>[概 要] ＭＪテキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＪテキストボックス
     */
    private BaseTextField getTextFieldbkupAlarmGenStatMJ() {

      if (textFieldbkupAlarmGenStatMJ == null) {
        textFieldbkupAlarmGenStatMJ = new BaseTextField();
        textFieldbkupAlarmGenStatMJ.setHorizontalAlignment(BaseTextField.CENTER);
        textFieldbkupAlarmGenStatMJ.setEnabled(false);
        textFieldbkupAlarmGenStatMJ.setText("ＭＪ");
        textFieldbkupAlarmGenStatMJ.setFont(FontFactory.getDefaultBoldFont());
        textFieldbkupAlarmGenStatMJ.setLocation(859, 85);
        textFieldbkupAlarmGenStatMJ.setSize(50, 20);
        textFieldbkupAlarmGenStatMJ.setBackground(ScreenColorConstants.BACK_INTO_WORK_OFF);
        textFieldbkupAlarmGenStatMJ.setDisabledTextColor(ScreenColorConstants.CHAR_INTO_WORK_OFF);
      }
      return textFieldbkupAlarmGenStatMJ;
    }
    
    /**
     * <p>[概 要] ＭＮテキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＮテキストボックス
     */
    private BaseTextField getTextFieldbkupAlarmGenStatMN() {

      if (textFieldbkupAlarmGenStatMN == null) {
        textFieldbkupAlarmGenStatMN = new BaseTextField();
        textFieldbkupAlarmGenStatMN.setHorizontalAlignment(BaseTextField.CENTER);
        textFieldbkupAlarmGenStatMN.setEnabled(false);
        textFieldbkupAlarmGenStatMN.setText("ＭＮ");
        textFieldbkupAlarmGenStatMN.setFont(FontFactory.getDefaultBoldFont());
        textFieldbkupAlarmGenStatMN.setLocation(915, 85);
        textFieldbkupAlarmGenStatMN.setSize(50, 20);
        textFieldbkupAlarmGenStatMN.setBackground(ScreenColorConstants.BACK_INTO_WORK_OFF);
        textFieldbkupAlarmGenStatMN.setDisabledTextColor(ScreenColorConstants.CHAR_INTO_WORK_OFF);
      }
      return textFieldbkupAlarmGenStatMN;
    }
    
    /**
     * <p>[概 要] 通信異常テキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常テキストボックス
     */
    private BaseTextField getTextFieldbkupAlarmGenStatCommTrouble() {

      if (textFieldbkupAlarmGenStatCommTrouble == null) {
        textFieldbkupAlarmGenStatCommTrouble = new BaseTextField();
        textFieldbkupAlarmGenStatCommTrouble.setHorizontalAlignment(BaseTextField.CENTER);
        textFieldbkupAlarmGenStatCommTrouble.setEnabled(false);
        textFieldbkupAlarmGenStatCommTrouble.setText("通信異常");
        textFieldbkupAlarmGenStatCommTrouble.setFont(FontFactory.getDefaultBoldFont());
        textFieldbkupAlarmGenStatCommTrouble.setLocation(971, 85);
        textFieldbkupAlarmGenStatCommTrouble.setSize(73, 20);
        textFieldbkupAlarmGenStatCommTrouble.setBackground(ScreenColorConstants.BACK_INTO_WORK_OFF);
        textFieldbkupAlarmGenStatCommTrouble.setDisabledTextColor(ScreenColorConstants.CHAR_INTO_WORK_OFF);
      }
      return textFieldbkupAlarmGenStatCommTrouble;
    }
    // IV-V1-2-3 追加終了

    /**
     * <p>[概 要] 警報詳細テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報詳細テーブル
     */
    private BaseTable getTableAlarmDetail() {

        if (tableAlarmDetail == null) {
            // テーブル作成処理呼び出し
            tableAlarmDetail = createTable();

            // テーブルのサイズと位置を設定
            // IV-V1-2-1 変更行
            //tableAlarmDetail.setLocation(8, 120);
            tableAlarmDetail.setLocation(0, 0);
            // v3_2-365 変更行
            //tableAlarmDetail.setSize(1002, 505);
            tableAlarmDetail.setSize(1052, 505);

            // テーブルを表示に設定
            tableAlarmDetail.setVisible(true);
        }
        return tableAlarmDetail;
    }

    /**
     * <p>[概 要] 警報詳細バッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報詳細バッファテーブル
     */
    private BaseTable getTableBufferAlarmDetail() {

        if (tableBufferAlarmDetail == null) {
            // テーブル作成処理呼び出し
            tableBufferAlarmDetail = createTable();

            // バッファテーブルのサイズと位置を設定
            // IV-V1-2-1 変更行
            //tableBufferAlarmDetail.setLocation(8, 120);
            tableBufferAlarmDetail.setLocation(0, 0);
            // v3_2-365 変更行
            //tableBufferAlarmDetail.setSize(1002, 505);
            tableBufferAlarmDetail.setSize(1052, 505);

            // バッファテーブルを非表示に設定
            tableBufferAlarmDetail.setVisible(false);
        }
        return tableBufferAlarmDetail;
    }

    /**
     * <p>[概 要] テーブルを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 生成されたテーブル
     */
    private BaseTable createTable() {

        // IV-V1-2-1 変更開始
        // テーブルを生成
        //BaseTable table = new BaseTable();
        // テーブルのデータモデルを生成
        BaseTableDataModel model = new BaseTableDataModel();
        BaseTable table = new BaseTable(model, TABLE_COLUMN_WIDTH);
        // IV-V1-2-1 変更終了
        
        // IV-V1-2-1 削除開始
        // テーブルの行の高さを23ピクセルで設定
        //table.setPixelHeight(JCTableEnum.ALL, ChngShowBtnConstants.HEAD_ROW_HEIGHT);
        // セルタイプを設定
        //table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());

        // カラムヘッダーを生成
        //IBaseTableRowGroup columnHeader = createColumnHeader();
        // テーブルにカラムヘッダーを設定
        //table.setColumnHeader(columnHeader, TABLE_COLUMN_WIDTH);
        // カラムヘッダのスパン(マージ)を設定。
        //v3_2-365 変更開始
        //table.addSpannedRange(new JCCellRange(0,  0, 2,  0));
        //table.addSpannedRange(new JCCellRange(0,  1, 2,  1));
        //table.addSpannedRange(new JCCellRange(0,  2, 2,  2));
        //table.addSpannedRange(new JCCellRange(0,  3, 2,  3));
        //table.addSpannedRange(new JCCellRange(0,  5, 1,  6));
        //table.addSpannedRange(new JCCellRange(0,  7, 2,  7));
        //table.addSpannedRange(new JCCellRange(0,  8, 2,  8));
        //table.addSpannedRange(new JCCellRange(0,  9, 2,  9));
        //table.addSpannedRange(new JCCellRange(0, 10, 2, 10));
        //table.addSpannedRange(new JCCellRange(0, 11, 2, 11));

        //table.addSpannedRange(new JCCellRange(0, 0, 2, 0));
        //table.addSpannedRange(new JCCellRange(0, 1, 2, 1));
        //table.addSpannedRange(new JCCellRange(0, 3, 2, 3));
        //table.addSpannedRange(new JCCellRange(0, 5, 2, 5));
        //table.addSpannedRange(new JCCellRange(0, 7, 1, 8));
        //table.addSpannedRange(new JCCellRange(0, 9, 2, 9));
        //table.addSpannedRange(new JCCellRange(0, 10, 2, 10));
        //table.addSpannedRange(new JCCellRange(0, 11, 2, 11));
        //v3_2-365 変更終了
        // IV-V1-2-1 削除終了
        
        // マウスリスナを登録
        // CWK2-0050 PT3 削除行
//        ConfirmAlarmDetailMouseAdapter mouseAdapter = new ConfirmAlarmDetailMouseAdapter(this);
        table.addMouseListener(mouseAdapter);
        // v3_2-365 追加開始
        table.addMouseMotionListener(new MouseMotionListener() {

            public void mouseDragged(MouseEvent event) {
            }

            public void mouseMoved(MouseEvent event) {
                // IV-V1-2-1 変更開始
                BaseTable table = (BaseTable) event.getComponent();
                // マウスのポイントされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
                //JCCellPosition cp = table.XYToCell(event.getX(), event.getY());
                //int cpRow = cp.row;
                //int cpColumn = cp.column;
                //if ((JCTableEnum.NOTFOUND == cpRow)
                //    || (JCTableEnum.NOTFOUND == cpColumn)) {
                //    table.setCursor(Cursor.getDefaultCursor().getType());
                //    return;
                //}
                
                int cpRow = table.rowAtPoint(event.getPoint());
                int cpColumn = table.columnAtPoint(event.getPoint());
                
                if(cpRow == -1) {
                    return;
                }
                // IV-V1-2-1 変更終了

                // テーブルからデータソースを取得
                // IV-V1-2-1 変更行
                //BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getDataSource();
                BaseTableDataModel tableDataModel = table.getBaseTableDataModel();
                // マウスでポイントされたテーブル行のインスタンスを取得
                // IV-V1-2-1 変更行
                //IBaseTableRow tableRowGroup = tableDataModel.getTableRow(cpRow);
                IBaseTableRow tableRowGroup = tableDataModel.getTableRowView(cpRow);
                // 行が所属する行グループを取得
                IBaseTableRowGroup group = tableRowGroup.getTableRowGroup();

                // デフォルトのカーソルタイプを設定
                int cursorType = Cursor.getDefaultCursor().getType();

                // テーブルのヘッダ行の場合は除外
                if (group instanceof ConfirmAlarmDetailRowGroup) {

                    // 端末共通情報を取得
                    ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

                    // 装置特異情報
                    if (cpColumn == ConfirmAlarmDetailRowGroup.CELL_EQUIP_TOKUI
                            && !clientCommonInfo.isCustomerUser()) {

                        // IV-V1-2-1 変更行
                        //Object o = table.getTableRow(cpRow).getValueAt(ConfirmAlarmDetailRowGroup.CELL_EQUIP_TOKUI);
                        Object o = table.getBaseTableDataModel().getTableRowView(cpRow).getValueAt(ConfirmAlarmDetailRowGroup.CELL_EQUIP_TOKUI);
                        // 特異情報有りマークが表示されている場合
                        // IV-V1-2-1 変更行
                        //if (o instanceof Image) {
                        if (o instanceof ImageIcon) {

                            cursorType = Cursor.HAND_CURSOR;
                        }
                    // 警報特異情報
                    } else if ((cpColumn == ConfirmAlarmDetailRowGroup.CELL_ALARM_TOKUI)
                            && !clientCommonInfo.isCustomerUser()) {
                        // IV-V1-2-1 変更行
                        //Object o = table.getTableRow(cpRow).getValueAt(ConfirmAlarmDetailRowGroup.CELL_ALARM_TOKUI);
                        Object o = table.getBaseTableDataModel().getTableRowView(cpRow).getValueAt(ConfirmAlarmDetailRowGroup.CELL_ALARM_TOKUI);
                        // JIV-V1-2-1 変更行
                        //if (o instanceof Image) {
                        if (o instanceof ImageIcon) {

                            cursorType = Cursor.HAND_CURSOR;
                        }
                    }
                }
                // マウスカーソルを設定
                // IV-V1-2-1 変更行
                //table.setCursor(cursorType);
                table.setCursor(new Cursor(cursorType));
            }
        });
        //  v3_2-365 追加終了
        // CWK2-0050 PT3 削除行
//        table.getDataSource().addTableDataListener(mouseAdapter.createTableDataListener());

        return table;
    }
    
    /**
     * <p>[概 要] カラムヘッダーを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 生成されたカラムヘッダー
     */
    private IBaseTableRowGroup createColumnHeader() {

        // カラムヘッダー行グループを生成
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);

        // ボーダーサイド変数を生成
        // IV-V1-2-1 削除行
        //int cellBorderSide;
        
        // IV-V1-2-1 追加行
        // ボーダー情報変数を生成
        MyBevelBorder cellBorder = null;
        
        // テーブルヘッダーの行数分ループ
        for (int rowLoop = 0; rowLoop < TABLE_COLUMN_HEADER.length; rowLoop++) {
            // ヘッダーの1行を表す行オブジェクトを生成
            BaseTableRow headerRow = new BaseTableRow(TABLE_COLUMN_SIZE);
            
            // IV-V1-2-1 追加行
            // 行の高さを設定
            headerRow.setHeight(TABLE_HEADER_ROW_HEIGHT);

            // テーブルヘッダー作成(rowloop:列)
            for (int colLoop = 0; colLoop < TABLE_COLUMN_SIZE; colLoop++) {

                // カラムヘッダー項目名称の設定
                headerRow.setValueAt(TABLE_COLUMN_HEADER[rowLoop][colLoop], colLoop);

                // セルスタイルの設定
                BaseCellStyle cellStyle = new BaseCellStyle();
                // IV-V1-2-1 削除行
                //cellBorderSide = 0; // ボーダサイド変数の初期化
                // IV-V1-2-1 削除行
                //cellStyle.setEditable(false);    // 編集不可設定
                // v3_2-365 変更開始
                //// ４列目
                //if (colLoop == SELL_DETAILITEM) {
                //    // 上、左、右にボーダ設定
                //    cellBorderSide = JCTableEnum.BORDERSIDE_TOP
                //                     | JCTableEnum.BORDERSIDE_LEFT
                //                     | JCTableEnum.BORDERSIDE_BOTTOM;
                //
                //// ▲▼ボタン(５列目)
                //} else if (colLoop == SELL_DETAILBUTTONITEM) {
                //    // １段(行)目
                //    if (rowLoop == 0) {
                //        // 上にボーダ設定
                //        cellBorderSide = JCTableEnum.BORDERSIDE_TOP;
                //    // ２段(行)目
                //    } else if (rowLoop == 1) {
                //        // 最小表示ボタン作成処理
                //        headerRow.setValueAt(getButtonAllHidden(), colLoop)//;
                //
                //    // ３段(行)目
                //    } else if (rowLoop == 2) {
                //        // 最大表示ボタン作成処理
                //        headerRow.setValueAt(getButtonAllShow(), colLoop);
                //
                //        // セルの下、右にボーダ設定
                //        cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM
                //                       | JCTableEnum.BORDERSIDE_RIGHT;
                //    }
                //
                //// 発生情報(６列目)３段(行)目のみ左側線あり。
                //} else if (colLoop == SELL_DETAILGENITEM) {
                //    // 上、右、下にボーダ設定
                //    cellBorderSide = JCTableEnum.BORDERSIDE_TOP
                //                   | JCTableEnum.BORDERSIDE_RIGHT
                //                   | JCTableEnum.BORDERSIDE_BOTTOM;
                //    // ３段(行)目
                //    if (rowLoop == 2) {
                //        // 周り全体にボーダ設定
                //        cellBorderSide = JCTableEnum.BORDERSIDE_ALL;
                //    }
                //
                //// 診断(８列目)枠線あり。
                //} else if (colLoop == SELL_CHECKITEM) {
                //    // 全体にボーダ設定
                //    cellBorderSide = JCTableEnum.BORDERSIDE_ALL;
                //} else {
                //    // 上記以外は周り全体にボーダ設定
                //    cellBorderSide = JCTableEnum.BORDERSIDE_ALL;
                //}
                // IV-V1-2-1 変更開始
                // 1列目：フロア・ＲＥ状態
                //if (colLoop == SELL_SETUBIITEM || colLoop == SELL_KEIHOSBITEM) {
                if(colLoop == 0){

                  // cellBorderSide = JCTableEnum.BORDERSIDE_TOP
                  // | JCTableEnum.BORDERSIDE_LEFT
                  // | JCTableEnum.BORDERSIDE_BOTTOM;
                    
                    if(rowLoop == 0){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);
 
                    }else if(rowLoop == 1){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);

                    }else if(rowLoop == 2){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                        
                    }
                    
                //} else if (colLoop == SELL_SETUBITOKUIITEM || colLoop == SELL_KEIHOSBTOKUIITEM) {
                // 2列目：設備・号器
                }else if(colLoop == SELL_SETUBIITEM){
                    
                    //if (rowLoop == 0) {
                    //    cellBorderSide = JCTableEnum.BORDERSIDE_TOP
                    //    | JCTableEnum.BORDERSIDE_RIGHT;
                    //} else if (rowLoop == 1) {
                    //    cellBorderSide = JCTableEnum.BORDERSIDE_RIGHT;

                    //} else if (rowLoop == 2) {
                    //    cellBorderSide = JCTableEnum.BORDERSIDE_RIGHT | JCTableEnum.BORDERSIDE_BOTTOM;
                    //}
                    
                    if(rowLoop == 0){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, false);
 
                    }else if(rowLoop == 1){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, false);

                    }else if(rowLoop == 2){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, false);
                        
                    }
                    
                //} else if (colLoop == SELL_DETAILITEM) {
                // 3列目：設備特異情報
                }else if(colLoop == SELL_SETUBITOKUIITEM){
                    // 上、左、右にボーダ設定
                    // cellBorderSide = JCTableEnum.BORDERSIDE_TOP
                    // | JCTableEnum.BORDERSIDE_LEFT
                    // | JCTableEnum.BORDERSIDE_BOTTOM;
                    
                    if(rowLoop == 0){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, false, false, true);
 
                    }else if(rowLoop == 1){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, false, true);

                    }else if(rowLoop == 2){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, true, true);
                        
                    }
                    
                // 4列目：警報種別内容
                }else if(colLoop == SELL_KEIHOSBITEM){
                    
                    if(rowLoop == 0){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, false);
 
                    }else if(rowLoop == 1){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, false);

                    }else if(rowLoop == 2){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, false);
                        
                    }

                // ▲▼ボタン(５列目)
                // } else if (colLoop == SELL_DETAILBUTTONITEM) {
                // // １段(行)目
                // if (rowLoop == 0) {
                // // 上にボーダ設定
                // cellBorderSide = JCTableEnum.BORDERSIDE_TOP;
                // // ２段(行)目
                // } else if (rowLoop == 1) {
                // // 最小表示ボタン作成処理
                // headerRow.setValueAt(getButtonAllHidden(), colLoop);
                //
                // // ３段(行)目
                // } else if (rowLoop == 2) {
                // // 最大表示ボタン作成処理
                // headerRow.setValueAt(getButtonAllShow(), colLoop);
                //
                // // セルの下、右にボーダ設定
                // cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM
                // | JCTableEnum.BORDERSIDE_RIGHT;
                // }
                    
                // 5列目：警報種別特異情報
                }else if(colLoop == SELL_KEIHOSBTOKUIITEM){
                    
                    if(rowLoop == 0){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, false, false, true);
 
                    }else if(rowLoop == 1){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, false, true);

                    }else if(rowLoop == 2){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, true, true);
                        
                    }
                    
                // 6列目：詳細情報
                }else if(colLoop == SELL_DETAILITEM){
                    
                    if(rowLoop == 0){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, false);
 
                    }else if(rowLoop == 1){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, false);

                    }else if(rowLoop == 2){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, false);
                        
                    }

                // 7列目：▲▼ボタン
                }else if(colLoop == SELL_DETAILBUTTONITEM){
                    
                    if(rowLoop == 0){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, false, false, false);
 
                    }else if(rowLoop == 1){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, false, false);
                        
                        // 最小表示ボタン作成処理
                        headerRow.setValueAt(getButtonAllHidden(), colLoop);

                    }else if(rowLoop == 2){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, true, true);
                        
                        // 最大表示ボタン作成処理
                        headerRow.setValueAt(getButtonAllShow(), colLoop);
                        
                    }
                    
                    // // 発生情報(６列目)３段(行)目のみ左側線あり。
                    // } else if (colLoop == SELL_DETAILGENITEM) {
                    // // 上、右、下にボーダ設定
                    // cellBorderSide = JCTableEnum.BORDERSIDE_TOP
                    // | JCTableEnum.BORDERSIDE_RIGHT
                    // | JCTableEnum.BORDERSIDE_BOTTOM;
                    // // ３段(行)目
                    // if (rowLoop == 2) {
                    // // 周り全体にボーダ設定
                    // cellBorderSide = JCTableEnum.BORDERSIDE_ALL;
                    // }
                    
                // 8列目：発生情報
                }else if(colLoop == SELL_DETAILGENITEM){
                    
                    if(rowLoop == 0){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, false, false, false);
 
                    }else if(rowLoop == 1){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, true, false);

                    }else if(rowLoop == 2){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, true, true);
                        
                    }
                    
                // 9列目：復旧情報
                }else if(colLoop == 8){
                    
                    if(rowLoop == 0){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, false, false, true);
 
                    }else if(rowLoop == 1){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, true, true);

                    }else if(rowLoop == 2){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, true, true);
                        
                    }

                    // // 診断(８列目)枠線あり。
                    // } else if (colLoop == SELL_CHECKITEM) {
                    // // 全体にボーダ設定
                    // cellBorderSide = JCTableEnum.BORDERSIDE_ALL;
                    
                // 10列目：診断
                }else if(colLoop == 9){
                    
                    if(rowLoop == 0){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);
 
                    }else if(rowLoop == 1){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);

                    }else if(rowLoop == 2){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                        
                    }
                    
                // 11列目：解除情報
                }else if(colLoop == 10){
                    
                    if(rowLoop == 0){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);
 
                    }else if(rowLoop == 1){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);

                    }else if(rowLoop == 2){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                        
                    }
                    
                // 12列目：確認
                }else if(colLoop == 11){
                    
                    if(rowLoop == 0){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);
 
                    }else if(rowLoop == 1){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);

                    }else if(rowLoop == 2){
                        
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                        
                    }
                    
                    // } else {
                    // // 上記以外は周り全体にボーダ設定
                    // cellBorderSide = JCTableEnum.BORDERSIDE_ALL;
                    // }
                // v3_2-365 変更終了
                }
                // IV-V1-2-1 変更終了

                // 1セルに対する共通設定処理
                cellStyle.setHorizontalAlignment(SwingConstants.CENTER);    // 水平位置を中央に設定
                cellStyle.setVerticalAlignment(SwingConstants.CENTER);      // 垂直位置を中央に設定
                // IV-V1-2-1 変更行
                //cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_ETCHED_OUT));    // セルボーダを設定
                cellStyle.setBorder(cellBorder);       // 枠線を設定
                cellStyle.setBackground(BaseColorConstants.BACK_TABLE_COLUMN);       // 背景色を設定
                // IV-V1-2-1 削除行
                //cellStyle.setCellBorderSides(cellBorderSide);       // セルボーダサイドを設定
                headerRow.setCellStyleAt(cellStyle, colLoop);       // セルにセルスタイルを設定
            }
            // カラムヘッダ行グループに追加する
            columnHeader.addTableRow(headerRow);
        }
        return columnHeader;
    }

    /**
     * <p>[概 要] ビル情報に値を設定します。</p>
     * <p>[詳 細] 画面初期表示処理で呼び出されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     */
    private void setBillInfo(ConfirmAlarmDetailBillInfo billInfo) {

        // エリア
        setSitenNm(billInfo.getSitenNm());
        // 県域
        setEigyoNm(billInfo.getEigyoNm());
        // サービスセンタ
        setScNm(billInfo.getScNm());
        // ビルランクＣＤ
        setBlrankCd(billInfo.getBlrankCd());
        // ビルランク名称
        setBillRankNm(billInfo.getBillRk());
        // ビル名称
        setBillNm(billInfo.getBillNm());
        // ビル読み仮名
        setBillKNm(billInfo.getBillKnm());
        // 監視資産管理会社CD
        setKSisnkaiCd(billInfo.getKSisnkaiCd());
        // 監視資産管理会社名称(資産管理会社)
        setKSisnkaiNm(billInfo.getKSisnkaiNm());
        // ＥＮＧ設置
        setEngStat(billInfo.getEngFlag());
        // 入局中
        setEnterStat(billInfo.getEnterStat());
        // 特定作業中
        setTokuteiOnFlg(billInfo.getTokuteiOnFlg());
        // IV-V1-2-3 追加開始
        // Ｂ系ＭＪ警報（共有）件数
        setMjBComCnt(billInfo.getMjBComCnt());
        // Ｂ系ＭＮ警報（共有）件数
        setMnBComCnt(billInfo.getMnBComCnt());
        // Ｂ系通信異常警報（共有）件数
        setCommTrblBComCnt(billInfo.getCommTrblBComCnt());
        // Ｂ系ＭＪ警報件数
        setMjBCnt(billInfo.getMjBCnt());
        // Ｂ系ＭＮ警報件数
        setMnBCnt(billInfo.getMnBCnt());
        // Ｂ系通信異常警報件数
        setCommTrblBCnt(billInfo.getCommTrblBCnt());
        // IV-V1-2-3 追加終了

        if (MHH.isDebug()) {
            MHH.debug("ビル情報設定値："
                    + "blockBranchNm = " + blockBranchNm
                    + ", eigyoNm = " + eigyoNm
                    + ", scNm = " + scNm
                    + ", blrankCd = " + blrankCd
                    + ", billRankNm = " + billRankNm
                    + ", billNm = " + billNm
                    + ", billKNm = " + billKNm
                    + ", kSisnkaiCd = " + kSisnkaiCd
                    + ", kSisnkaiNm = " + kSisnkaiNm
                    + ", engStat = " + engStat
                    + ", enterStat = " + enterStat
                    + ", tokuteiOnFlg = " + tokuteiOnFlg
                    // IV-V1-2-3 追加開始
                    + ", mjBComCnt = " + mjBComCnt
                    + ", mnBComCnt = " + mnBComCnt
                    + ", commTrblBComCnt = " + commTrblBComCnt
                    + ", mjBCnt = " + mjBCnt
                    + ", mnBCnt = " + mnBCnt
                    + ", commTrblBCnt = " + commTrblBCnt);
                    // IV-V1-2-3 追加終了
        }

        // ビル情報更新
        updateBillInfo(billInfo);
    }

    /**
     * <p>[概 要] 画面上部ビル情報を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     */
    private void updateBillInfo(ConfirmAlarmDetailBillInfo billInfo) {

        // エリア
        textFieldArea.setText(nullToQuestion(billInfo.getSitenNm(), LEN_SITEN_NM));
        // 県域
        textFieldPrefecture.setText(nullToQuestion(billInfo.getEigyoNm(), LEN_EIGYO_NM));
        // サービスセンタ
        textFieldServiceCenter.setText(nullToQuestion(billInfo.getScNm(), LEN_SC_NM));
        // ビル
        textFieldBil.setText(createBillText(billInfo.getBillRk(), billInfo.getBillNm()));
        // ビル読み仮名
        textFieldBilKana.setText(nullToHyphen(billInfo.getBillKnm()));
        // 資産管理会社
        textFieldAsstManageCmpy.setText(nullToQuestion(billInfo.getKSisnkaiNm(), LEN_SISNKAI_NM));
        // ＥＮＧ設置
        textFieldENGEquip.setText(createEngText(billInfo.getEngFlag()));

        // 入局中の場合
        if (billInfo.getEnterStat() > 0) {

            // CSV出力用に画面クラス内で画面クラス内で入局状態「有」を保持
            this.setCsvEnterStat(ON_ENTER_STAT);
            // 文字色を青緑色に設定
            textFieldBilStatEnter.setDisabledTextColor(ScreenColorConstants.CHAR_INTO_WORK);
            // 背景色を淡白色に設定
            textFieldBilStatEnter.setBackground(ScreenColorConstants.BACK_INTO_WORK);

        // 入局中ではない場合
        } else {

            // CSV出力用に画面クラス内で画面クラス内で入局状態「""」を保持
            this.setCsvEnterStat(OFF_ENTER_STAT);
            // 文字色を灰色に設定
            textFieldBilStatEnter.setDisabledTextColor(ScreenColorConstants.CHAR_INTO_WORK_OFF);
            // 背景色を小麦色に設定
            textFieldBilStatEnter.setBackground(ScreenColorConstants.BACK_INTO_WORK_OFF);
        }

        // お客様端末の場合、あるいは特定作業無しの場合
        if (clientInfo.isCustomerUser()
                || billInfo.getTokuteiOnFlg() == TokuteiOnFlgConstants.FLAG_OFF) {

            // CSV出力用に画面クラス内で特定作業中状態「""」を保持
            this.setSpWork(OFF_SP_WORK);
            // 文字色を灰色に設定
            textFieldBilStatSpecifyWork.setDisabledTextColor(ScreenColorConstants.CHAR_SPE_WORK_OFF);
            // 背景色を小麦色に設定
            textFieldBilStatSpecifyWork.setBackground(ScreenColorConstants.BACK_SPE_WORK_OFF);

        // 特定作業中の場合
        } else if (billInfo.getTokuteiOnFlg() == TokuteiOnFlgConstants.FLAG_ON) {

            // CSV出力用に画面クラス内で特定作業中状態「有」を保持
            this.setSpWork(ON_SP_WORK);
            // 文字色を赤色に設定
            textFieldBilStatSpecifyWork.setDisabledTextColor(ScreenColorConstants.CHAR_SPE_WORK);
            // 背景色を淡白色に設定
            textFieldBilStatSpecifyWork.setBackground(ScreenColorConstants.BACK_SPE_WORK);
        }
        
        // IV-V1-2-3 追加開始
        // Ｂ系通信異常警報（共有）件数が０件の場合
        if(billInfo.getCommTrblBCnt() + billInfo.getCommTrblBComCnt() == 0) {
            // 背景色を小麦色に設定
            textFieldbkupAlarmGenStatCommTrouble.setBackground(ScreenColorConstants.BACK_COMMTROUBLE_ALARM_OFF);
            // 文字色を灰色に設定
            textFieldbkupAlarmGenStatCommTrouble.setDisabledTextColor(ScreenColorConstants.CHAR_COMMTROUBLE_ALARM_OFF);
          
            // Ｂ系ＭＪ警報（共有）件数が０件の場合
            if(billInfo.getMjBCnt() + billInfo.getMjBComCnt() == 0) {
                // 背景色を小麦色に設定
                textFieldbkupAlarmGenStatMJ.setBackground(ScreenColorConstants.BACK_MJ_ALARM_OFF);
                // 文字色を灰色に設定
                textFieldbkupAlarmGenStatMJ.setDisabledTextColor(ScreenColorConstants.CHAR_MJ_ALARM_OFF);
            
            // Ｂ系ＭＪ警報（共有）件数が１件以上の場合
            }else if(billInfo.getMjBCnt() + billInfo.getMjBComCnt() >= 1) {
                // 背景色を赤色に設定
                textFieldbkupAlarmGenStatMJ.setBackground(ScreenColorConstants.BACK_MJ_ALARM_ON);
                // 文字色を黒色に設定
                textFieldbkupAlarmGenStatMJ.setDisabledTextColor(ScreenColorConstants.CHAR_MJ_ALARM_ON);
            }
          
            // Ｂ系ＭＮ警報（共有）件数が０件の場合
            if(billInfo.getMnBCnt() + billInfo.getMnBComCnt() == 0) {
                // 背景色を小麦色に設定
                textFieldbkupAlarmGenStatMN.setBackground(ScreenColorConstants.BACK_MN_ALARM_OFF);
                // 文字色を灰色に設定
                textFieldbkupAlarmGenStatMN.setDisabledTextColor(ScreenColorConstants.CHAR_MN_ALARM_OFF);
            
            // Ｂ系ＭＮ警報（共有）件数が１件以上の場合
            }else if(billInfo.getMnBCnt() + billInfo.getMnBComCnt() >= 1) {
                // 背景色を橙色に設定
                textFieldbkupAlarmGenStatMN.setBackground(ScreenColorConstants.BACK_MN_ALARM_ON);
                // 文字色を黒色に設定
                textFieldbkupAlarmGenStatMN.setDisabledTextColor(ScreenColorConstants.CHAR_MN_ALARM_ON);
            }
          
        // Ｂ系通信異常警報（共有）件数が１件の場合
        } else if(billInfo.getCommTrblBCnt() + billInfo.getCommTrblBComCnt() >= 1) {
          
            // 背景色を灰色に設定
            textFieldbkupAlarmGenStatMJ.setBackground(ScreenColorConstants.BACK_MJ_ALARM_OTHER);
            // 文字色を黒色に設定
            textFieldbkupAlarmGenStatMJ.setDisabledTextColor(ScreenColorConstants.CHAR_MJ_ALARM_ON);
          
            // 背景色を灰色に設定
            textFieldbkupAlarmGenStatMN.setBackground(ScreenColorConstants.BACK_MN_ALARM_OTHER);
            // 文字色を黒色に設定
            textFieldbkupAlarmGenStatMN.setDisabledTextColor(ScreenColorConstants.CHAR_MN_ALARM_ON);
          
            // 背景色を赤色に設定
            textFieldbkupAlarmGenStatCommTrouble.setBackground(ScreenColorConstants.BACK_COMMTROUBLE_ALARM_ON);
            // 文字色を黒色に設定
            textFieldbkupAlarmGenStatCommTrouble.setDisabledTextColor(ScreenColorConstants.CHAR_COMMTROUBLE_ALARM_ON);
        }
        // IV-V1-2-3 追加終了
        
        // v3_2-365 追加開始
        // お客様端末以外の場合、かつ、ビル特異情報有りの場合
        if (!clientInfo.isCustomerUser()
                && billInfo.getBillTokuiFlg() == TokuiFlgConstants.FLG_ON) {

            // ビル特異情報有無マーク有りに設定
            labelBillTokui.setIcon(IMAGE_ICON_UPDATE);
            // ビル特異情報有無マークのツール設定
            labelBillTokui.setToolTipText(TextHelper.createTokuiInfoToolTipText());

        // お客様端末、またビル特異情報無しの場合
        } else {
            // ビル特異情報有無マーク無しに設定
            labelBillTokui.setIcon(null);
            // ビル特異情報有無マークのツール設定
            labelBillTokui.setToolTipText(null);

        }
        // v3_2-365 追加終了
    }

    /**
     * <p>[概 要] 並べ替えボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並べ替えボタン
     */
    private BaseButton getButtonSort() {

        if (buttonSort == null) {

            buttonSort = new BaseButton("並べ替え");
            buttonSort.setLocation(0, 5);
            buttonSort.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    try {

                        //並べ替え処理実行
                        buttonSortActionPerformed(e);
                    } catch (Exception exception) {

                        // システム異常ログを出力
                        writeFatalErroLog(SYSTEM_ERROR_LOG, exception);

                        // 画面終了フラグを終了に設定
                        setFrameEndFlg(true);

                        // エラーダイアログを表示
                        showErrorDialog(SYSTEM_ERROR_DIALOG);
                    }
                }
            });
        }
        return buttonSort;
    }

    /**
     * <p>[概 要] 印刷ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 印刷ボタン
     */
    private BaseButton getButtonPrint() {

        if (buttonPrint == null) {
            buttonPrint = new BaseButton("印刷");
            buttonPrint.setLocation(120, 5);
            buttonPrint.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    try {

                        // 印刷ボタン押下処理呼び出し
                        buttonPrintActionPerformed(e);
                    } catch (Exception exception) {

                        // システム異常ログを出力
                        writeFatalErroLog(SYSTEM_ERROR_LOG, exception);

                        // 画面終了フラグを終了に設定
                        setFrameEndFlg(true);

                        // エラーダイアログを表示
                        showErrorDialog(SYSTEM_ERROR_DIALOG);
                    }

                }
            });
        }
        return buttonPrint;
    }

    /**
     * <p>[概 要] ファイル出力ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイル出力ボタン
     */
    private BaseButton getButtonOutPut() {

        if (buttonOutPut == null) {

            buttonOutPut = new BaseButton("ファイル出力");
            buttonOutPut.setLocation(240, 5);
            buttonOutPut.setSize(110, 25);
            buttonOutPut.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    try {

                        // ファイル出力実行処
                        buttonOutPutActionPerformed(e);
                    } catch (Exception exception) {

                        // システム異常ログを出力
                        writeFatalErroLog(SYSTEM_ERROR_LOG, exception);

                        // 画面終了フラグを終了に設定
                        setFrameEndFlg(true);

                        // エラーダイアログを表示
                        showErrorDialog(SYSTEM_ERROR_DIALOG);
                    }
                }
            });
        }
        return buttonOutPut;
    }

    /**
     * <p>[概 要] ファイル出力ボタン押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void buttonOutPutActionPerformed(ActionEvent e) {

        try {

            //ファイル名の取得
            String fileName = FileNameMaker.makeCsvFileName(FUNCTION_NAME);
            CsvHelper.saveFile(createCsvList(), this, fileName);

        } catch (CsvHelperException exception) {

            // システム異常ログを出力
            writeFatalErroLog(OUTPUT_FILE_ERROR, exception);

            // 画面終了フラグを未終了に設定
            setFrameEndFlg(false);

            // エラーダイアログを表示
            showErrorDialog(OUTPUT_FILE_ERROR);
        }
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getButtonClose() {

        if (buttonClose == null) {

            buttonClose = new BaseButton("閉じる");
            // v3_2-365 変更行
            //buttonClose.setLocation(885, 5);
            buttonClose.setLocation(935, 5);

            // 閉じるボタンのアダプター設定(必須)
            buttonClose.addActionListener(new CloseButtonActionAdapter(this));

        }
        return buttonClose;
    }

    /**
     * <p>[概 要] 一括確認ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 一括確認ボタン
     */
    private BaseButton getButtonLumpSumConfirm() {

        if (buttonConfirm == null) {
            buttonConfirm = new BaseButton();
            // v3_2-365 変更行
            //buttonConfirm.setLocation(885, 5);
            buttonConfirm.setLocation(935, 5);
            buttonConfirm.setText("一括確認");
            buttonConfirm.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 一括確認実行処理
                    lumpSumConfirmBtnActionPerformed(e);
                }
            });
        }
        return buttonConfirm;
    }

    /**
     * <p>[概 要] 最小表示ボタンを返します。</p>
     * <p>[詳 細] テーブルヘッダのセル内に表示されるボタンです。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最小表示ボタン
     */
    private BaseButton getButtonAllHidden() {

        if (buttonAllHidden == null) {
            // "▲"をテキストに設定し作成
            buttonAllHidden = new BaseButton(ChngShowBtnConstants.TEXT_HIDDEN);
            // サイズ設定
            buttonAllHidden.setSize(ChngShowBtnConstants.HEAD_BTN_WIDTH,
                                    ChngShowBtnConstants.HEAD_BTN_HEIGHT);
            // 透過プロパティを設定
            buttonAllHidden.setContentAreaFilled(false);
            // 空のボーダを設定
            buttonAllHidden.setBorder(BorderFactory.createEmptyBorder());
            buttonAllHidden.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    buttonAllHiddenChangedActionPerformed(e, true);
                }
            });

        }
        return buttonAllHidden;
    }

    /**
     * <p>[概 要] 最大表示ボタンを返します。</p>
     * <p>[詳 細] テーブルヘッダのセル内に表示されるボタンです。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最大表示ボタン
     */
    private BaseButton getButtonAllShow() {

        if (buttonAllShow == null) {
            // "▼"をテキストに設定し作成
            buttonAllShow = new BaseButton(ChngShowBtnConstants.TEXT_SHOW);
            // サイズ設定
            buttonAllShow.setSize(ChngShowBtnConstants.HEAD_BTN_WIDTH,
                                  ChngShowBtnConstants.HEAD_BTN_HEIGHT);
            // 透過プロパティを設定
            buttonAllShow.setContentAreaFilled(false);
            // 空のボーダを設定
            buttonAllShow.setBorder(BorderFactory.createEmptyBorder());
            buttonAllShow.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    buttonAllHiddenChangedActionPerformed(e, false);
                }
            });

        }
        return buttonAllShow;
    }

    /**
     * <p>[概 要] 呼び出し画面から画面間遷移パラメータを受け取ります。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cpIF 画面遷移パラメータ
     */
    void receiveParentParameter(ConfirmAlarmDetailCpIF cpIF) {

        if (MHH.isDebug()) {
            MHH.debug("警報確認詳細画面引渡パラメータ[" + cpIF.toString() + "]");
        }

        // 東西OPC識別CD
        this.setEandwOpcDistingCd(cpIF.getA010200eandwOpcDistingCd());
        // ビルID取得
        this.setBillId(cpIF.getA010200bilId());
        // ブロック支店CD
        this.setBlockBranchCd(cpIF.getA010200blockBranchCd());
        // 県域支店CD
        this.setKenikiBranchCd(cpIF.getA010200kenikiBranchCd());
        // サービスセンタCD
        this.setScCd(cpIF.getA010200scCd());
    }

    /**
     * <p>[概 要] 画面の初期表示要求処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cp 画面遷移パラメータ
     */
    private void displayConfirmAlarmDetail(ConfirmAlarmDetailCpIF cp) {

        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailCL.displayConfirmAlarmDetail: Start");
        }

        // 画面終了フラグを終了に設定
        setFrameEndFlg(true);

        // 警報確認詳細情報取得処理を非同期で行うスレッド呼出
        new ConfirmAlarmDetailFrameInitThread(this, cp).start();

        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailCL.displayConfirmAlarmDetail: End");
        }
    }

    /**
     * <p>[概 要] 初期ロードイベント実行後の表示処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void displayInitRoadConfirmAlarmDetail() {

        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailCL.displayInitRoadConfirmAlarmDetail: Start");
        }

        // 画面終了フラグを終了に設定
        setFrameEndFlg(true);

        // 警報確認詳細情報取得処理を非同期で行うスレッド呼出
        new ConfirmAlarmDetailFrameInitRoadThread(this).start();

        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailCL.displayInitRoadConfirmAlarmDetail: End");
        }
    }

    /**
     * <p>[概 要] 初期表示処理、初期ロードイベント実行後の表示処理を行います。</p>
     * <p>[詳 細] ソート処理においては、初期表示処理時ではOPCデフォルトソート、
     *            もしくはシステムソートを実行し、初期ロードイベント実行後の表示処理では、
     *            初期ロードイベント実行前のソート条件で実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param confirmAlarmDetailList 警報情報保持クラスリスト
     * @param initFlag 初期表示時ソート判定フラグ
     */
    public void executeInitDisp(List confirmAlarmDetailList, boolean initFlag) {

        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailCL.executeInitDisp: Start");
        }

        // テーブルの行グループ格納用リスト
        List rowGroupList = new ArrayList();

        // ビル情報の取り出し
        if (confirmAlarmDetailList.size() > 0) {
            ConfirmAlarmDetailBillInfo billInfo =
                (ConfirmAlarmDetailBillInfo)confirmAlarmDetailList.get(CACHE_BILL_INFO);

            // 画面上部ビル情報に値を設定
            setBillInfo(billInfo);

            // 警報情報の取得
            List alarmInfoList = billInfo.getAlarmInfoList();
            // 警報情報の件数を取得
            int alarmSize = alarmInfoList.size();
            // 警報数分ループ
            for (int i = 0; i < alarmSize; i++) {
                // 警報確認詳細画面行グループを作成しながら、リストに格納
                rowGroupList.add(
                        new ConfirmAlarmDetailRowGroup(this,
                                                       TABLE_COLUMN_SIZE,
                                                       (ConfirmAlarmDetailAlarmInfo) alarmInfoList.get(i)));

                // 警報確認詳細画面ポップアップ要否判定フラグにＯＮ設定
                ConfirmAlarmDetailPopupJudge.getInstance().setConfirmAlarmDetailPopupFlg(true);
            }

            // ソート処理
            rowGroupList = executeInitSort(rowGroupList, initFlag);
        }

        // 可視テーブル
        final BaseTable viewTable;
        // バッファテーブル
        final BaseTable bufferTable;

        // 可視テーブル反転処理
        if (tableAlarmDetail.isVisible()) {
            viewTable = tableAlarmDetail;
            bufferTable = tableBufferAlarmDetail;
        } else {
            viewTable = tableBufferAlarmDetail;
            bufferTable = tableAlarmDetail;
        }

        // バッファテーブルにソート済みの行グループリストを格納
        bufferTable.addTableRowGroups(rowGroupList);

        try {
            // 表示処理
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    viewTable.setVisible(false);
                    bufferTable.setVisible(true);
                    // IV-V1-2-1 追加行
                    sPane.setViewportView(bufferTable);
                }
            });

        } catch (InterruptedException e) {

            // 対応する必要はありません
        } catch (InvocationTargetException e) {

            // 対応する必要はありません
        }

        // 可視テーブルのカラムヘッダー以外の全行を削除
        viewTable.removeAllData();
        // 画面を最前面に表示
        formDisplay();
        // メニューインジケータ呼び出し
        MenuIndicatorCL.getInstance().receiveAlarmConfirmDispNotice(this.getBillId());

        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailCL.executeInitDisp: End");
        }
    }

    /**
     * <p>[概 要] 警報確認詳細テーブルの並べ替え処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList 警報確認詳細機能で使用する行グループリスト
     */
    public void sortTable(List newRowGroupList) {

        // テーブルの更新
        updTableAlarmDetail(newRowGroupList);
    }

    /**
     * <p>[概 要] 警報確認詳細テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList 警報確認詳細機能で使用する行グループリスト
     */
    private void updTableAlarmDetail(List newRowGroupList) {

        // 表示されているテーブル
        final BaseTable visibleTable;
        // バッファテーブル
        final BaseTable bufferTable;

        // 警報確認詳細テーブルが表示されている場合
        if (getTableAlarmDetail().isVisible()) {

            visibleTable = getTableAlarmDetail();
            bufferTable = getTableBufferAlarmDetail();
        } else {

            visibleTable = getTableBufferAlarmDetail();
            bufferTable = getTableAlarmDetail();
        }

        // バッファテーブルに行グループを全て追加
        bufferTable.addTableRowGroups(newRowGroupList);
        // IV-V1-2-1 追加開始
        bufferTable.revalidate();
        bufferTable.repaint();
        // IV-V1-2-1 追加終了

        try {
            // AWTイベントディスパッチスレッドで非同期的に実行
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    visibleTable.setVisible(false);
                    bufferTable.setVisible(true);
                    // IV-V1-2-1 追加行
                    ((BaseTableDataModel)bufferTable.getModel()).fireTableDataChanged();
                }
            });
        } catch (InterruptedException e) {

            // 対応する必要はありません
        } catch (InvocationTargetException e) {

            // 対応する必要はありません
        }

        // 表示されているテーブルのカラムヘッダー以外の全行を削除
        visibleTable.removeAllData();
    }

    /**
     * <p>[概 要] 発生した複数の監視イベントの通知を受けます。</p>
     * <p>[詳 細] テーブルの描画に関する処理をダブルバッファリングで実装します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 監視イベント
     */
    protected void monitoringEventDispatched(MonitoringEvent[] event) {

        if (MHH.isDebug()) {
            MHH.debug("警報確認詳細画面(複数イベント) monitoringEventDispatched:Start");
        }

        // 表示されているテーブル
        final BaseTable viewTable;
        // バッファテーブル
        final BaseTable bufferTable;

        // バッファテーブルを不可視に設定
        if (tableAlarmDetail.isVisible()) {
            viewTable = tableAlarmDetail;
            bufferTable = tableBufferAlarmDetail;
        } else {
            viewTable = tableBufferAlarmDetail;
            bufferTable = tableAlarmDetail;
        }

        // IV-V1-2-1 変更行
        // 表示されているテーブル行数
        //int visibleTableRowCount = viewTable.getSnapShotGroupRowList().size();
        int visibleTableRowCount = viewTable.getSnapShotGroupRowViewList().size();
        // 全イベントの警報情報数
        int allEventAlarmInfoCount = 0;
        for (int i = 0; i < event.length; i++) {

            if (event[i].getEventParameters() != null
                && event[i].getEventParameters().getGenIdList() != null) {

                allEventAlarmInfoCount += event[i].getEventParameters().getGenIdList().length;
            }
        }

        if (!DoubleBufferingJuge.isDoubleBuffering(visibleTableRowCount, allEventAlarmInfoCount)) {
            // ダブルバッファリングを行わない場合

            for (int i = 0; i < event.length; i++) {

                // イベント処理実行
                monitoringEventDispatched(event[i]);
            }

            // ボタンの非活性判別処理
            setEnabledButtons(null);
            return;
        }

        // IV-V1-2-1 変更行
        // 表示されているテーブルよりスナップショットを取得
        //List tableDataList = viewTable.getSnapShotGroupRowList();
        List tableDataList = viewTable.getSnapShotGroupRowViewList();

        // テーブル更新フラグ
        boolean tableUpdateFlag = false;

        // CWK2-0089 SI3 修正開始
        //for (int i = 0; i < event.length; i++) {
        //
        //    try {
        //
        //        // イベントIDを判定
        //        switch (event[i].getId()) {
        //
        //            // イベントIDが初期ロード情報表示通知の場合
        //            case MonitoringEvent.INITIAL_LOAD_DISP:
        //
        //                if (MHH.isDebug()) {
        //                    MHH.debug("初期ロード情報表示通知受信");
        //                }
        //                if (MHH.isInfo()) {
        //                    MHH.info("CA00099", new String[]{"高負荷モード初期ロード", "開始"});
        //                }
        //                // 初期ロード情報開始通知
        //                displayInitRoadConfirmAlarmDetail();
        //                if (MHH.isInfo()) {
        //                    MHH.info("CA00099", new String[]{"高負荷モード初期ロード", "終了"});
        //                }
        //                // ボタンの非活性判別処理
        //                setEnabledButtons(null);
        //                return;
        //
        //            // イベントIDが非同期警報受信通知の場合
        //            case MonitoringEvent.ASYNC_ALARM:
        //
        //                if (MHH.isInfo()) {
        //                    MHH.info("CA00099", new String[]{"高負荷モード非同期イベント", "開始"});
        //                }
        //                // 非同期警報受信通知
        //                evtAsyncAlarmOrStatChg(event[i].getEventParameters(), tableDataList);
        //                if (MHH.isInfo()) {
        //                    MHH.info("CA00099", new String[]{"高負荷モード非同期イベント", "終了"});
        //                }
        //                // テーブル更新フラグを更新に設定
        //                tableUpdateFlag = true;
        //                break;
        //
        //            // イベントIDが状態変化受信通知の場合
        //            case MonitoringEvent.STATE_CHANGE_ALARM:
        //
        //                // 状態変化受信通知
        //                evtAsyncAlarmOrStatChg(event[i].getEventParameters(), tableDataList);
        //                // テーブル更新フラグを更新に設定
        //                tableUpdateFlag = true;
        //                break;
        //
        //            // イベントIDがマスク解除通知の場合
        //            case MonitoringEvent.MASK_OFF:
        //
        //                // マスク解除通知
        //                evtMaskOff(event[i].getEventParameters(), tableDataList);
        //                // テーブル更新フラグを更新に設定
        //                tableUpdateFlag = true;
        //                break;
        //
        //            // イベントIDが特定作業中フラグ更新通知の場合
        //            case MonitoringEvent.TOKUTEI_FLG_UPDATE:
        //
        //                // 特定作業中フラグ更新通知
        //                evtUpdSpecifyWork(event[i].getEventParameters());
        //                // テーブル更新フラグを更新に設定
        //                tableUpdateFlag = true;
        //                break;
        //
        //            // イベントIDが警報確認通知の場合
        //            case MonitoringEvent.ALARM_CONFIRMED:
        //
        //                // 警報確認詳細通知
        //                evtAlarmConfirmed(event[i].getEventParameters());
        //                break;
        //
        //            default:
        //
        //                break;
        //        }
        //    } catch (AlarmCacheException e) {
        //
        //        // 例外が存在しない場合及びインスタンスが InterruptedException 以外の場合
        //        if (!(e.getCause() != null && e.getCause() instanceof InterruptedException)) {
        //
        //            // システム異常ログを出力
        //            writeFatalErroLog(SYSTEM_ERROR_DIALOG, e);
        //
        //            // 画面終了フラグを終了に設定
        //            setFrameEndFlg(true);
        //
        //            // エラーダイアログを表示
        //            showErrorDialog(SYSTEM_ERROR_DIALOG);
        //        }
        //    }
        //}
        try {
            for (int i = 0; i < event.length; i++) {

                // イベントIDを判定
                switch (event[i].getId()) {

                    // イベントIDが初期ロード情報表示通知の場合
                    case MonitoringEvent.INITIAL_LOAD_DISP:

                        if (MHH.isDebug()) {
                            MHH.debug("初期ロード情報表示通知受信");
                        }
                        // CWK2-0147 SP 削除開始
                        // if (MHH.isInfo()) {
                        //     MHH.info("CA00099", new String[]{"高負荷モード初期ロード", "開始"});
                        // }
                        // CWK2-0147 SP 削除終了
                        // 初期ロード情報開始通知
                        displayInitRoadConfirmAlarmDetail();
                        // CWK2-0147 SP 削除開始
                        // if (MHH.isInfo()) {
                        //     MHH.info("CA00099", new String[]{"高負荷モード初期ロード", "終了"});
                        // }
                        // CWK2-0147 SP 削除終了
                        // ボタンの非活性判別処理
                        setEnabledButtons(null);
                        return;

                    // イベントIDが非同期警報受信通知の場合
                    case MonitoringEvent.ASYNC_ALARM:

                        // CWK2-0147 SP 削除開始
                        // if (MHH.isInfo()) {
                        //     MHH.info("CA00099", new String[]{"高負荷モード非同期イベント", "開始"});
                        // }
                        // CWK2-0147 SP 削除終了
                        // 非同期警報受信通知
                        evtAsyncAlarmOrStatChg(event[i].getEventParameters(), tableDataList);
                        // CWK2-0147 SP 削除開始
                        // if (MHH.isInfo()) {
                        //     MHH.info("CA00099", new String[]{"高負荷モード非同期イベント", "終了"});
                        // }
                        // CWK2-0147 SP 削除終了
                        // テーブル更新フラグを更新に設定
                        tableUpdateFlag = true;
                        break;

                    // イベントIDが状態変化受信通知の場合
                    case MonitoringEvent.STATE_CHANGE_ALARM:

                        // 状態変化受信通知
                        evtAsyncAlarmOrStatChg(event[i].getEventParameters(), tableDataList);
                        // テーブル更新フラグを更新に設定
                        tableUpdateFlag = true;
                        break;

                    // イベントIDがマスク解除通知の場合
                    case MonitoringEvent.MASK_OFF:

                        // マスク解除通知
                        evtMaskOff(event[i].getEventParameters(), tableDataList);
                        // テーブル更新フラグを更新に設定
                        tableUpdateFlag = true;
                        break;

                    // イベントIDが特定作業中フラグ更新通知の場合
                    case MonitoringEvent.TOKUTEI_FLG_UPDATE:

                        // 特定作業中フラグ更新通知
                        evtUpdSpecifyWork(event[i].getEventParameters());
                        // テーブル更新フラグを更新に設定
                        tableUpdateFlag = true;
                        break;

                    // イベントIDが警報確認通知の場合
                    case MonitoringEvent.ALARM_CONFIRMED:

                        // 警報確認詳細通知
                        evtAlarmConfirmed(event[i].getEventParameters());
                        break;
                        
                    // IV-V1-2-3 追加開始
                    // イベントIDが共有警報受信通知の場合
                    case MonitoringEvent.COMMON_ALARM:

                        // 共有警報受信通知
                        eventReceiveCommonAlarm(event[i].getEventParameters());
                        break;
                    // IV-V1-2-3 追加終了

                    // III-V2-2 追加開始
                    // イベントIDが警報消込通知の場合
                    case MonitoringEvent.ALARM_ERASED:
                        
                        // 警報消込通知
                        evtAlarmErased(event[i].getEventParameters(), true);
                        break;
                    // III-V2-2 追加終了
                    default:

                        break;
                }
            }
        } catch (AlarmCacheException e) {

            // 例外が存在しない場合及びインスタンスが InterruptedException 以外の場合
            if (!(e.getCause() instanceof InterruptedException)) {

                // システム異常ログを出力
                // CWK2-0087 FC2 修正行
                //writeFatalErroLog(SYSTEM_ERROR_DIALOG, e);
                writeFatalErroLog(SYSTEM_ERROR_LOG, e);

                // 画面終了フラグを終了に設定
                setFrameEndFlg(true);

                // エラーダイアログを表示
                showErrorDialog(SYSTEM_ERROR_DIALOG);
            }
        }
        // CWK2-0089 SI3 修正終了

        // テーブル更新フラグが更新以外の場合
        if (!tableUpdateFlag) {
            return;
        }

        // 並べ替え実行
        Collections.sort(tableDataList, new TableRowComparator(sortItem, orderList));
        // バッファテーブルに書き込み
        bufferTable.addTableRowGroups(tableDataList);
        
        try {
            // 表示処理
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    // CWK2-0147 SP 削除開始
                    // if (MHH.isInfo()) {
                    //     MHH.info("CA00099", new String[]{"リフレッシュ", "開始"});
                    // }
                    // CWK2-0147 SP 削除終了
                    viewTable.setVisible(false);
                    bufferTable.setVisible(true);
                    // IV-V1-2-1 追加行
                    sPane.setViewportView(bufferTable);
                    
                    // スクロールバーの制御
                    // IV-V1-2-1 削除行
                    //bufferTable.getVertSB().setValue(viewTable.getVertSB().getValue());
                    // ボタン非活性判別処理
                    setEnabledButtons(bufferTable);
                    // CWK2-0147 SP 削除開始
                    // if (MHH.isInfo()) {
                    //     MHH.info("CA00099", new String[]{"リフレッシュ", "終了"});
                    // }
                    // CWK2-0147 SP 削除終了
                }
            });

        } catch (InterruptedException e) {

            // 対応する必要はありません
        } catch (InvocationTargetException e) {

            // 対応する必要はありません
        }

        // 可視テーブルのカラムヘッダー以外の全行を削除
        viewTable.removeAllData();
        // 画面を最前面に表示
        formDisplay();

        if (MHH.isDebug()) {
            MHH.debug("警報確認詳細画面(複数イベント) monitoringEventDispatched:End");
        }
    }
    
    // III-V2-2 追加開始
    private void evtAlarmErased(IMonitoringEventParameters readHelper, boolean doubleBufferFlg) {
        
        // イベントパラメータを取得
        AlarmErasedEventParameters parameters = (AlarmErasedEventParameters)readHelper;
        
        // 警報確認情報オブジェクトを生成
        ConfirmAlarmBO reqMessage = new ConfirmAlarmBO();
        reqMessage.setBuildID(parameters.getBillId());
        reqMessage.setDetailList(parameters.getDetailList());
        reqMessage.setProcessResult(ProcessResultConstants.NORMAL);
        
        // 警報消込イベント処理を非同期で行うスレッド
        new AlarmEraseEventThread(this, reqMessage, doubleBufferFlg).start();
        
    }
    // III-V2-2 追加終了

    /**
     * <p>[概 要] 監視情報管理よりメッセージ受信通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 監視情報管理から送られてくる非同期警報
     */
    public void monitoringEventDispatched(MonitoringEvent event) {

        if (MHH.isDebug()) {
            MHH.debug("警報確認詳細画面 monitoringEventDispatched:Start");
        }

        try {

            // イベントIDを判定
            switch (event.getId()) {

                // イベントIDが初期ロード情報表示通知の場合
                case MonitoringEvent.INITIAL_LOAD_DISP:

                    if (MHH.isDebug()) {
                        MHH.debug("初期ロード情報表示通知受信");
                    }
                    // CWK2-0147 SP 削除開始
                    // if (MHH.isInfo()) {
                    //     MHH.info("CA00099", new String[]{"通常モード初期ロード", "開始"});
                    // }
                    // CWK2-0147 SP 削除終了
                    displayInitRoadConfirmAlarmDetail();
                    // CWK2-0147 SP 削除開始
                    // if (MHH.isInfo()) {
                    //     MHH.info("CA00099", new String[]{"通常モード初期ロード", "終了"});
                    // }
                    // CWK2-0147 SP 削除終了
                    break;

                // イベントIDが非同期警報受信通知の場合
                case MonitoringEvent.ASYNC_ALARM:

                    // 非同期警報受信イベントパラメータの取得
                    // CWK2-0147 SP 削除開始
                    // if (MHH.isInfo()) {
                    //     MHH.info("CA00099", new String[]{"通常モード非同期イベント", "開始"});
                    // }
                    // CWK2-0147 SP 削除終了
                    evtAsyncAlarmOrStatChg(event.getEventParameters());
                    // CWK2-0147 SP 削除開始
                    // if (MHH.isInfo()) {
                    //     MHH.info("CA00099", new String[]{"通常モード非同期イベント", "終了"});
                    // }
                    // CWK2-0147 SP 削除終了
                    break;

                // イベントIDが状態変化受信通知の場合
                case MonitoringEvent.STATE_CHANGE_ALARM:

                    // 状態変化受信イベントパラメータの取得
                    evtAsyncAlarmOrStatChg(event.getEventParameters());
                    break;

                // イベントIDが多発マスク解除通知の場合
                case MonitoringEvent.MASK_OFF:

                    evtMaskOff(event.getEventParameters());
                    break;

                // イベントIDが特定作業中フラグ更新通知の場合
                case MonitoringEvent.TOKUTEI_FLG_UPDATE:

                    // 特定作業中更新イベントのパラメータ情報を取得
                    evtUpdSpecifyWork(event.getEventParameters());
                    break;

                // イベントIDが警報確認通知の場合
                case MonitoringEvent.ALARM_CONFIRMED:

                    // 警報確認通知
                    evtAlarmConfirmed(event.getEventParameters());
                    break;
                    
                // IV-V1-2-3 追加開始
                // イベントIDが共有警報受信通知の場合
                case MonitoringEvent.COMMON_ALARM:

                    // 共有警報受信通知
                    eventReceiveCommonAlarm(event.getEventParameters());
                    break;
                // IV-V1-2-3 追加終了

                // III-V2-2 追加開始
                // イベントIDが警報消込通知の場合
                case MonitoringEvent.ALARM_ERASED:
                    
                    // 警報消込通知
                    evtAlarmErased(event.getEventParameters(), false);
                    break;
                // III-V2-2 追加終了
                // 上記以外
                default:
                    break;
            }
        } catch (AlarmCacheException e) {

            // 例外が存在しない場合及びインスタンスが InterruptedException 以外の場合
            if (!(e.getCause() != null && e.getCause() instanceof InterruptedException)) {

                // システム異常ログを出力
                // CWK2-0087 FC2 修正行
                //writeFatalErroLog(SYSTEM_ERROR_DIALOG, e);
                writeFatalErroLog(SYSTEM_ERROR_LOG, e);

                // 画面終了フラグを終了に設定
                setFrameEndFlg(true);

                // エラーダイアログを表示
                showErrorDialog(SYSTEM_ERROR_DIALOG);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("警報確認詳細画面 monitoringEventDispatched:End");
        }
    }

    /**
     * <p>[概 要] 非同期イベントのビルIDと画面遷移時のビルIDが等しいかをチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @return 等しい場合 true / そうでない場合 false
     */
    private boolean checkBillId(IMonitoringEventParameters readHelper) {

        // 非同期イベントのビルIDと画面遷移時のビルIDが等しいかをチェックする
        return this.getBillId().equals(readHelper.getBillId());
    }

    /**
     * <p>[概 要] 非同期警報受信イベント、状態変化受信イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] テーブルデータの発生警報IDと警報キャッシュから取得した発生警報IDが一致した際
     *            データを更新します。一致しなかった際は、追加します。</p>
     * <p>[備 考] ダブルバッファを用いないでテーブルの更新、追加を行うときに使用します。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtAsyncAlarmOrStatChg(IMonitoringEventParameters readHelper) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("evtAsyncAlarmOrStatChg(readHelper):Start");
        }

        if (!checkBillId(readHelper)) {
            // 画面上で保持しているビルIDと受信したビルIDが一致しなかった場合
            return;
        }

        // 表示されているテーブルを取得
        final BaseTable viewTable = getVisibleTable();
        // 表示されているテーブルデータを取得
        List tableDataList = viewTable.getSnapShotGroupRowList();

        // 警報確認詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        ConfirmAlarmDetailEventCacheReader reader = new ConfirmAlarmDetailEventCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        List confirmAlarmDetailList = (List) manager.readCache(reader, readHelper);

        if (confirmAlarmDetailList.size() > 0) {
            // 警報キャッシュからビル情報が取得出来た場合

            // 警報キャッシュからデータの取得
            ConfirmAlarmDetailBillInfo billInfo =
                (ConfirmAlarmDetailBillInfo)confirmAlarmDetailList.get(CACHE_BILL_INFO);
            // ビル情報の更新
            this.setBillInfo(billInfo);
            // ビル情報に紐づく警報情報の取得
            List cacheAlarmInfoList = billInfo.getAlarmInfoList();

            for (Iterator it = cacheAlarmInfoList.iterator(); it.hasNext();) {
                // 取得した警報情報とテーブルデータを比較し、更新処理を実行

                // 警報キャッシュの警報情報より行グループを作成
                final ConfirmAlarmDetailRowGroup updRowGroup
                    = new ConfirmAlarmDetailRowGroup(this,
                                                      TABLE_COLUMN_SIZE,
                                                      (ConfirmAlarmDetailAlarmInfo) it.next());

                // この行グループに紐付く警報情報を取得
                ConfirmAlarmDetailAlarmInfo alarmInfo = updRowGroup.getAlarmInfo();
                for (int i = 0; i < tableDataList.size(); i++) {

                    // テーブルデータの警報情報の取得
                    ConfirmAlarmDetailRowGroup tableRowGroup = (ConfirmAlarmDetailRowGroup)tableDataList.get(i);
                    ConfirmAlarmDetailAlarmInfo tableAlarmInfo = tableRowGroup.getAlarmInfo();
                    if (alarmInfo.getGenId() == tableAlarmInfo.getGenId()) {
                        // テーブルの発生警報IDと非同期イベントで取得した発生警報IDが一致した場合

                        // カウンタ更新
                        it.remove();
                        // 添え字の宣言
                        final int index = i;
                        // テーブルデータの更新
                        final IBaseTableRowGroup removeTarget = (IBaseTableRowGroup)tableDataList.remove(index);
                        tableDataList.add(index, updRowGroup);

                        // 表示データの更新
                        try {
                            // 表示処理
                            SwingUtilities.invokeAndWait(new Runnable() {
                                public void run() {
                                    viewTable.removeTableRowGroup(removeTarget);
                                    viewTable.insertTableRowGroup(updRowGroup, index);

                                    if (!(updRowGroup.getAlarmInfo().getRestId() != NullValueConstants.LONG_NULL
                                            && (updRowGroup.getAlarmInfo().getRestConfirmDispFlg()
                                                    == NullValueConstants.INT_NULL
                                                || updRowGroup.getAlarmInfo().getRestConfirmDispFlg()
                                                    == ConfirmDispFlgConstants.DISP_NONE))) {
                                        // 非同期復旧警報を受信した際に、抑止状態のため確認画面表示フラグ（復旧）が
                                        // "表示しない"場合以外に警報確認詳細自動ポップアップ処理を行なう

                                        // 警報確認詳細画面ポップアップ要否判定フラグにＯＮ設定
                                        ConfirmAlarmDetailPopupJudge.getInstance().setConfirmAlarmDetailPopupFlg(true);
                                    }
                                }
                            });

                        } catch (InterruptedException e) {

                            // 対応する必要はありません
                        } catch (InvocationTargetException e) {

                            // 対応する必要はありません
                        }
                        break;
                    }
                }
            }

            for (Iterator it = cacheAlarmInfoList.iterator(); it.hasNext();) {
                // 更新対象にならなかった警報情報を追加

                // 警報情報より行グループを作成
                ConfirmAlarmDetailRowGroup addRowGroup
                    = new ConfirmAlarmDetailRowGroup(this,
                                                      TABLE_COLUMN_SIZE,
                                                      (ConfirmAlarmDetailAlarmInfo) it.next());

                // ソートをしながら追加
                viewTable.compareAdditionTableRowGroup(addRowGroup);
                // 警報確認詳細画面ポップアップ要否判定フラグにＯＮ設定
                ConfirmAlarmDetailPopupJudge.getInstance().setConfirmAlarmDetailPopupFlg(true);
            }

            // 画面を最前面に表示
            formDisplay();
        }

        if (MHH.isDebug()) {
            MHH.debug("evtAsyncAlarmOrStatChg(readHelper):End");
        }
    }

    /**
     * <p>[概 要] 非同期警報受信イベント、状態変化受信イベントを受信した際に呼ばれます。</p>
     * <p>[詳 細] テーブルデータの発生警報IDと警報キャッシュから取得した発生警報IDが一致した際
     *            データを更新します。一致しなかった際は、追加します。</p>
     * <p>[備 考] ダブルバッファを用いてテーブルの更新、追加を行うときに使用します。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @param tableDataList テーブルデータのスナップショット
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtAsyncAlarmOrStatChg(IMonitoringEventParameters readHelper,
                                          List tableDataList) throws AlarmCacheException {
        if (MHH.isDebug()) {
            MHH.debug("evtAsyncAlarmOrStatChg(readHelper, tableDataList):Start");
        }

        if (!checkBillId(readHelper)) {
            // 画面上で保持しているビルIDと受信したビルIDが一致しなかった場合
            return;
        }

        // 警報確認詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        ConfirmAlarmDetailEventCacheReader reader = new ConfirmAlarmDetailEventCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        List confirmAlarmDetailList = (List) manager.readCache(reader, readHelper);

        if (confirmAlarmDetailList.size() > 0) {
            // 警報キャッシュからビル情報が取得出来た場合

            // 警報キャッシュからデータの取得
            ConfirmAlarmDetailBillInfo billInfo =
                (ConfirmAlarmDetailBillInfo)confirmAlarmDetailList.get(CACHE_BILL_INFO);
            // ビル情報の更新
            this.setBillInfo(billInfo);
            // ビル情報に紐づく警報情報の取得
            List cacheAlarmInfoList = billInfo.getAlarmInfoList();

            // 警報確認詳細機能で使用する行グループ
            ConfirmAlarmDetailRowGroup rowGroup;
            for (Iterator it = cacheAlarmInfoList.iterator(); it.hasNext();) {
                // 取得した警報情報とテーブルデータを比較し、更新処理を実行

                // 警報情報より行グループを作成
                rowGroup = new ConfirmAlarmDetailRowGroup(this,
                                                          TABLE_COLUMN_SIZE,
                                                          (ConfirmAlarmDetailAlarmInfo) it.next());
                // この行グループに紐付く警報情報を取得
                ConfirmAlarmDetailAlarmInfo alarmInfo = rowGroup.getAlarmInfo();
                for (int i = 0; i < tableDataList.size(); i++) {

                    // テーブルデータの警報情報の取得
                    ConfirmAlarmDetailRowGroup tableRowGroup = (ConfirmAlarmDetailRowGroup)tableDataList.get(i);
                    ConfirmAlarmDetailAlarmInfo tableAlarmInfo = tableRowGroup.getAlarmInfo();
                    if (alarmInfo.getGenId() == tableAlarmInfo.getGenId()) {
                        // テーブルの発生警報IDと非同期イベントで取得した発生警報IDが一致した場合

                        // カウンタ更新
                        it.remove();
                        // テーブルデータの更新
                        tableDataList.set(i, rowGroup);

                        if (!(alarmInfo.getRestId() != NullValueConstants.LONG_NULL
                                && (alarmInfo.getRestConfirmDispFlg() == NullValueConstants.INT_NULL
                                        || alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_NONE))) {
                            // 非同期復旧警報を受信した際に、抑止状態のため確認画面表示フラグ（復旧）が
                            // "表示しない"場合以外に警報確認詳細自動ポップアップ処理を行なう

                            // 警報確認詳細画面ポップアップ要否判定フラグにＯＮ設定
                            ConfirmAlarmDetailPopupJudge.getInstance().setConfirmAlarmDetailPopupFlg(true);
                        }
                        break;
                    }
                }
            }

            for (Iterator it = cacheAlarmInfoList.iterator(); it.hasNext();) {
                // 更新対象にならなかった警報情報を追加

                // 警報情報より行グループを作成
                tableDataList.add(new ConfirmAlarmDetailRowGroup(this,
                                                                 TABLE_COLUMN_SIZE,
                                                                 (ConfirmAlarmDetailAlarmInfo) it.next()));
                // 警報確認詳細画面ポップアップ要否判定フラグにＯＮ設定
                ConfirmAlarmDetailPopupJudge.getInstance().setConfirmAlarmDetailPopupFlg(true);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("evtAsyncAlarmOrStatChg(readHelper, tableDataList):End");
        }
    }

    /**
     * <p>[概 要] 多発マスク解除イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtMaskOff(IMonitoringEventParameters readHelper) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("evtMaskOff:Start");
        }

        if (!checkBillId(readHelper)) {
            // 画面上で保持しているビルIDと受信したビルIDが一致しなかった場合
            return;
        }

        // 表示されているテーブルを取得
        final BaseTable viewTable = getVisibleTable();
        // 表示されているテーブルデータを取得
        List tableDataList = viewTable.getSnapShotGroupRowList();

        //CWK2-0061 S後 追加開始
        // テーブルに表示されている警報情報の発生警報ＩＤセット生成
        HashSet tableDataListCheck = new HashSet();
        for (int i = 0; i < tableDataList.size(); i++) {
            tableDataListCheck.add(
                    new Long(((ConfirmAlarmDetailRowGroup)tableDataList.get(i)).getAlarmInfo().getGenId()));
        }
        // CWK2-0061 S後 追加終了

        // 多発マスク解除イベントのパラメータ情報を取得
        ManyAlrmMskUnLockEventParameters eventParameters = (ManyAlrmMskUnLockEventParameters) readHelper;
        // イベントパラメータの発生警報IDの取得
        long cacheGenId = eventParameters.getGenIdList()[0];
        // 警報確認詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        ManyAlrmMskUnLockCacheReader reader = new ManyAlrmMskUnLockCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();

        // テーブルに表示されている行グループ
        ConfirmAlarmDetailRowGroup tableRowGroup;
        // 警報キャッシュから取得した警報情報を格納する変数
        ConfirmAlarmDetailAlarmInfo latestAlarmInfo;

        // ソート用比較オブジェクトを設定
        viewTable.setComparator(new TableRowComparator(sortItem, orderList));
        // イベントパラメータの発生警報IDと一致するテーブルの警報情報を検索
        for (int i = 0; i < tableDataList.size(); i++) {

            // テーブルに表示されている警報情報の取得
            tableRowGroup = (ConfirmAlarmDetailRowGroup)tableDataList.get(i);
            ConfirmAlarmDetailAlarmInfo tableAlarmInfo = tableRowGroup.getAlarmInfo();

            if (tableAlarmInfo.getGenId() == cacheGenId) {
                // テーブルに表示されている発生警報IDとイベントパラメータの発生警報IDが一致した場合

                // 警報キャッシュの参照処理を実行
                List confirmAlarmDetailList = (List) manager.readCache(reader, eventParameters);
                if (confirmAlarmDetailList.size() > 0) {
                    // 最新の警報情報が存在した場合

                    latestAlarmInfo =
                        (ConfirmAlarmDetailAlarmInfo) confirmAlarmDetailList.get(FIRST_CACHE_ALARM_INFO);

                    // 最新の警報情報より行グループを作成
                    final ConfirmAlarmDetailRowGroup rowGroup
                        = new ConfirmAlarmDetailRowGroup(this,
                                                          TABLE_COLUMN_SIZE,
                                                          latestAlarmInfo);

                    if (latestAlarmInfo.getGenId() == cacheGenId) {
                        // 取得した発生警報IDがイベントパラメータの発生警報IDと同じ場合

                        if (MHH.isDebug()) {
                            MHH.debug("既存行の表示更新");
                        }

                        // 添え字の宣言
                        final int index = i;
                        // テーブルデータの既存行を更新
                        final IBaseTableRowGroup removeTarget = (IBaseTableRowGroup)tableDataList.remove(index);
                        tableDataList.add(index, rowGroup);

                        // 表示データの更新
                        try {
                            // 表示処理
                            SwingUtilities.invokeAndWait(new Runnable() {
                                public void run() {
                                    viewTable.removeTableRowGroup(removeTarget);
                                    viewTable.insertTableRowGroup(rowGroup, index);
                                    // 警報確認詳細画面ポップアップ要否判定フラグにＯＮ設定
                                    ConfirmAlarmDetailPopupJudge.getInstance().setConfirmAlarmDetailPopupFlg(true);
                                }
                            });

                        } catch (InterruptedException e) {

                            // 対応する必要はありません
                        } catch (InvocationTargetException e) {

                            // 対応する必要はありません
                        }
                    } else if (latestAlarmInfo.getGenId() != cacheGenId) {
                        // 最新の警報情報が取得出来た場合

                        if (MHH.isDebug()) {
                            MHH.debug("新規警報の追加");
                        }
                        // ソートを行いながらテーブルに行グループを追加
                        viewTable.compareAdditionTableRowGroup(rowGroup);
                        // 警報確認詳細画面ポップアップ要否判定フラグにＯＮ設定
                        ConfirmAlarmDetailPopupJudge.getInstance().setConfirmAlarmDetailPopupFlg(true);

                        return;
                    }

                    if (confirmAlarmDetailList.size() > 1) {
                        // 警報キャッシュから取得した警報情報が2つある場合

                        if (MHH.isDebug()) {
                            MHH.debug("新規警報の追加");
                        }
                        latestAlarmInfo =
                            (ConfirmAlarmDetailAlarmInfo) confirmAlarmDetailList.get(SECOND_CACHE_ALARM_INFO);

                        // CWK2-0061 S後 追加開始
                        // テーブルに既に表示中の警報であるかチェック
                        if (tableDataListCheck.contains(new Long(latestAlarmInfo.getGenId()))) {
                            return;
                        }
                        tableDataListCheck.add(new Long(latestAlarmInfo.getGenId()));
                        // CWK2-0061 S後 追加終了

                        // 最新の警報情報を取得
                        ConfirmAlarmDetailRowGroup latestRowGroup
                            = new ConfirmAlarmDetailRowGroup(this,
                                                              TABLE_COLUMN_SIZE,
                                                              latestAlarmInfo);

                        // ソートを行いながらテーブルに行グループを追加
                        viewTable.compareAdditionTableRowGroup(latestRowGroup);
                        // 警報確認詳細画面ポップアップ要否判定フラグにＯＮ設定
                        ConfirmAlarmDetailPopupJudge.getInstance().setConfirmAlarmDetailPopupFlg(true);
                    }
                } else {
                    // 最新の警報情報が存在しなかった場合

                    if (MHH.isDebug()) {
                        MHH.debug("既存警報の多発マスク中フラグ解除");
                    }
                    // 既存の警報情報の多発警報マスク中フラグの設定を解除する
                    tableAlarmInfo.setNewestManyMaskFlg(ManyMaskFlgConstants.NOT_MANY_MASK);
                }

                // 画面を最前面に表示
                formDisplay();
                return;
            }
        }


        // マスク設定してからマスク解除するまでの間に対象警報を確認した場合
        // 警報キャッシュの参照処理を実行
        List confirmAlarmDetailList = (List) manager.readCache(reader, eventParameters);

        for (int i = 0; i < confirmAlarmDetailList.size(); i++) {

            // 警報情報の取得
            latestAlarmInfo =
                (ConfirmAlarmDetailAlarmInfo) confirmAlarmDetailList.get(i);

            // CWK2-0061 S後 追加開始
            // テーブルに既に表示中の警報であるかチェック
            if (tableDataListCheck.contains(new Long(latestAlarmInfo.getGenId()))) {
                return;
            }
            tableDataListCheck.add(new Long(latestAlarmInfo.getGenId()));
            // CWK2-0061 S後 追加終了

            // 最新の警報情報より行グループを作成
            ConfirmAlarmDetailRowGroup rowGroup
                = new ConfirmAlarmDetailRowGroup(this,
                                                  TABLE_COLUMN_SIZE,
                                                  latestAlarmInfo);

            // ソートを行いながらテーブルに行グループを追加
            viewTable.compareAdditionTableRowGroup(rowGroup);
            // 警報確認詳細画面ポップアップ要否判定フラグにＯＮ設定
            ConfirmAlarmDetailPopupJudge.getInstance().setConfirmAlarmDetailPopupFlg(true);
        }

        // 画面を最前面に表示
        formDisplay();

        if (MHH.isDebug()) {
            MHH.debug("evtMaskOff:End");
        }
    }

    /**
     * <p>[概 要] 多発マスク解除イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @param tableDataList テーブルデータのスナップショット
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtMaskOff(IMonitoringEventParameters readHelper,
                              List tableDataList) throws AlarmCacheException {
        if (MHH.isDebug()) {
            MHH.debug("evtMaskOff(readHelper, tableDataList, bufferTable)):Start");
        }

        if (!checkBillId(readHelper)) {
            // 画面上で保持しているビルIDと受信したビルIDが一致しなかった場合
            return;
        }

        // CWK2-0061 S後 追加開始
        // テーブルに表示されている警報情報の発生警報ＩＤセット生成
        HashSet tableDataListCheck = new HashSet();
        for (int i = 0; i < tableDataList.size(); i++) {
            tableDataListCheck.add(
                    new Long(((ConfirmAlarmDetailRowGroup)tableDataList.get(i)).getAlarmInfo().getGenId()));
        }
        // CWK2-0061 S後 追加終了

        // 多発マスク解除イベントのパラメータ情報を取得
        ManyAlrmMskUnLockEventParameters eventParameters = (ManyAlrmMskUnLockEventParameters) readHelper;
        // イベントパラメータの発生警報IDの取得
        long cacheGenId = eventParameters.getGenIdList()[0];
        // 警報確認詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        ManyAlrmMskUnLockCacheReader reader = new ManyAlrmMskUnLockCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();

        // 警報キャッシュから取得した警報情報を格納する行グループ
        ConfirmAlarmDetailRowGroup rowGroup;
        // テーブルに表示されている行グループ
        ConfirmAlarmDetailRowGroup tableRowGroup;
        // 警報キャッシュから取得した警報情報を格納する変数
        ConfirmAlarmDetailAlarmInfo latestAlarmInfo;

        // イベントパラメータの発生警報IDと一致するテーブルの警報情報を検索
        for (int i = 0; i < tableDataList.size(); i++) {

            // テーブルに表示されている警報情報の取得
            tableRowGroup = (ConfirmAlarmDetailRowGroup)tableDataList.get(i);
            ConfirmAlarmDetailAlarmInfo tableAlarmInfo = tableRowGroup.getAlarmInfo();

            if (tableAlarmInfo.getGenId() == cacheGenId) {
                // テーブルに表示されている発生警報IDとイベントパラメータの発生警報IDが一致した場合

                if (MHH.isDebug()) {
                    MHH.debug("テーブル上に解除対象警報有り");
                }

                // 警報キャッシュの参照処理を実行
                List confirmAlarmDetailList = (List) manager.readCache(reader, eventParameters);
                if (confirmAlarmDetailList.size() > 0) {
                    // 最新の警報情報が存在した場合

                    latestAlarmInfo =
                        (ConfirmAlarmDetailAlarmInfo) confirmAlarmDetailList.get(CACHE_ALARM_INFO);

                    // 最新の警報情報より行グループを作成
                    rowGroup = new ConfirmAlarmDetailRowGroup(this,
                                                              TABLE_COLUMN_SIZE,
                                                              latestAlarmInfo);

                    if (latestAlarmInfo.getGenId() == cacheGenId) {
                        // 取得した発生警報IDがイベントパラメータの発生警報IDと同じ場合

                        if (MHH.isDebug()) {
                            MHH.debug("既存行の表示更新");
                        }
                        // テーブルデータの既存行を更新
                        tableDataList.set(i, rowGroup);
                        // 警報確認詳細画面ポップアップ要否判定フラグにＯＮ設定
                        ConfirmAlarmDetailPopupJudge.getInstance().setConfirmAlarmDetailPopupFlg(true);

                    } else if (latestAlarmInfo.getGenId() != cacheGenId) {
                        // 最新の警報情報が取得出来た場合

                        if (MHH.isDebug()) {
                            MHH.debug("新規警報の追加");
                        }
                        // 新規警報の追加
                        tableDataList.add(rowGroup);
                        // 警報確認詳細画面ポップアップ要否判定フラグにＯＮ設定
                        ConfirmAlarmDetailPopupJudge.getInstance().setConfirmAlarmDetailPopupFlg(true);

                        return;
                    }

                    if (confirmAlarmDetailList.size() > 1) {
                        // 警報キャッシュから取得した警報情報が2つある場合

                        if (MHH.isDebug()) {
                            MHH.debug("新規警報の追加");
                        }
                        latestAlarmInfo =
                            (ConfirmAlarmDetailAlarmInfo) confirmAlarmDetailList.get(SECOND_CACHE_ALARM_INFO);

                        //CWK2-0061 S後 追加開始
                        // テーブルに既に表示中の警報であるかチェック
                        if (tableDataListCheck.contains(new Long(latestAlarmInfo.getGenId()))) {
                            return;
                        }
                        tableDataListCheck.add(new Long(latestAlarmInfo.getGenId()));
                        // CWK2-0061 S後 追加終了

                        // 最新の警報情報を取得
                        ConfirmAlarmDetailRowGroup latestRowGroup
                            = new ConfirmAlarmDetailRowGroup(this,
                                                              TABLE_COLUMN_SIZE,
                                                              latestAlarmInfo);

                        // 新規警報の追加
                        tableDataList.add(latestRowGroup);
                        // 警報確認詳細画面ポップアップ要否判定フラグにＯＮ設定
                        ConfirmAlarmDetailPopupJudge.getInstance().setConfirmAlarmDetailPopupFlg(true);
                    }
                } else {
                    // 最新の警報情報が存在しなかった場合

                    if (MHH.isDebug()) {
                        MHH.debug("既存警報の多発マスク中フラグ解除");
                    }
                    // 既存の警報情報の多発警報マスク中フラグの設定を解除する
                    tableAlarmInfo.setNewestManyMaskFlg(ManyMaskFlgConstants.NOT_MANY_MASK);
                }
                return;
            }
        }

        // マスク設定してからマスク解除するまでの間に対象警報を確認した場合
        // 警報キャッシュの参照処理を実行
        List confirmAlarmDetailList = (List) manager.readCache(reader, eventParameters);

        for (int i = 0; i < confirmAlarmDetailList.size(); i++) {

            // 警報情報の取得
            latestAlarmInfo =
                (ConfirmAlarmDetailAlarmInfo) confirmAlarmDetailList.get(i);

            // CWK2-0061 S後 追加開始
            // テーブルに既に表示中の警報であるかチェック
            if (tableDataListCheck.contains(new Long(latestAlarmInfo.getGenId()))) {
                return;
            }
            tableDataListCheck.add(new Long(latestAlarmInfo.getGenId()));
            // CWK2-0061 S後 追加終了

            // 最新の警報情報より行グループを作成
            rowGroup = new ConfirmAlarmDetailRowGroup(this,
                                                      TABLE_COLUMN_SIZE,
                                                      latestAlarmInfo);

            // 行グループの追加
            tableDataList.add(rowGroup);
            // 警報確認詳細画面ポップアップ要否判定フラグにＯＮ設定
            ConfirmAlarmDetailPopupJudge.getInstance().setConfirmAlarmDetailPopupFlg(true);
        }

        if (MHH.isDebug()) {
            MHH.debug("evtMaskOff(readHelper, tableDataList, bufferTable):End");
        }
    }

    /**
     * <p>[概 要] 特定作業中更新イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtUpdSpecifyWork(Object readHelper) throws AlarmCacheException {
        if (MHH.isDebug()) {
            MHH.debug("evtUpdSpecifyWork:Start");
        }

        // 警報確認詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        UpdSpecificWorkCacheReader reader = new UpdSpecificWorkCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 特定作業中更新イベントパラメータの取得
        TokuteiFlgEventParameters parameters = (TokuteiFlgEventParameters)readHelper;
        // ビルIDの取得
        String[] billIdList = parameters.getBillIdList();

        for (int i = 0; i < billIdList.length; i++) {

            // イベントパラメータのビルIDと画面上で保持しているのビルIDが一致した場合
            if (this.getBillId().equals(billIdList[i])) {

                // 警報キャッシュの参照処理を実行
                List specificWorkFlgList = (List) manager.readCache(reader, this.getBillId());

                // 特定作業中リストが取得出来た場合
                if (specificWorkFlgList.size() > 0) {

                    // 特定作業中フラグの取得
                    this.setTokuteiOnFlg(Integer.parseInt(
                            specificWorkFlgList.get(CACHE_SPECIFIC_WORK_FLG).toString()));

                    // 特定作業中設定
                    if (this.getTokuteiOnFlg() == TokuteiOnFlgConstants.FLAG_OFF) {
                        // 特定作業無しの場合

                        // 画面クラス内で特定作業中状態「""」を保持
                        this.setSpWork(OFF_SP_WORK);
                        // 文字色を灰色に設定
                        textFieldBilStatSpecifyWork.setDisabledTextColor(ScreenColorConstants.CHAR_SPE_WORK_OFF);
                        // 背景色を小麦色に設定
                        textFieldBilStatSpecifyWork.setBackground(ScreenColorConstants.BACK_SPE_WORK_OFF);

                        // 画面を最前面に表示
                        formDisplay();
                    } else if (this.getTokuteiOnFlg() == TokuteiOnFlgConstants.FLAG_ON) {
                        // 特定作業中の場合

                        // 画面クラス内で特定作業中状態「有」を保持
                        this.setSpWork(ON_SP_WORK);
                        // 文字色を赤色に設定
                        textFieldBilStatSpecifyWork.setDisabledTextColor(ScreenColorConstants.CHAR_SPE_WORK);
                        // 背景色を淡白色に設定
                        textFieldBilStatSpecifyWork.setBackground(ScreenColorConstants.BACK_SPE_WORK);

                        // 画面を最前面に表示
                        formDisplay();
                    }
                }
                break;
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("evtUpdSpecifyWork:End");
        }
    }

    /**
     * <p>[概 要] 警報確認通知イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtAlarmConfirmed(Object readHelper) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("evtAlarmConfirmed:Start");
        }

        // 表示テーブル取得処理
        BaseTable viewTable = getVisibleTable();
        // 表示対象テーブルの行グループが取得出来ない場合
        if (viewTable.getSnapShotGroupRowList().isEmpty()) {

            // 閉じるボタン押下処理
            // CW22-0184SI 修正開始
            // closeActionPerformed();
            Toolkit.getDefaultToolkit().getSystemEventQueue().postEvent(
                    new WindowEvent(this, WindowEvent.WINDOW_CLOSING));
            // CW22-0184SI 修正終了
        }

        if (MHH.isDebug()) {
            MHH.debug("evtAlarmConfirmed:End");
        }
    }
    
    /**
     * <p>[概 要] 共有警報受信イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2026/03/06 IV-V1-2-3 追加</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void eventReceiveCommonAlarm(IMonitoringEventParameters readHelper) throws AlarmCacheException {
      
        if (MHH.isDebug()) {
            MHH.debug("eventReceiveCommonAlarm(readHelper):Start");
        }

        if (!checkBillId(readHelper)) {
            // 画面上で保持しているビルIDと受信したビルIDが一致しなかった場合
            return;
        }

        // 警報確認詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        ConfirmAlarmDetailEventCacheReader reader = new ConfirmAlarmDetailEventCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        List confirmAlarmDetailList = (List) manager.readCache(reader, readHelper);

        // 警報キャッシュからビル情報が取得出来た場合
        if (confirmAlarmDetailList.size() > 0) {

            // 警報キャッシュからデータの取得
            ConfirmAlarmDetailBillInfo billInfo = (ConfirmAlarmDetailBillInfo)confirmAlarmDetailList.get(CACHE_BILL_INFO);
            
            // ビル情報の更新
            this.setBillInfo(billInfo);
        }

        if (MHH.isDebug()) {
            MHH.debug("eventReceiveCommonAlarm(readHelper):End");
        }
    }

    /**
     * <p>[概 要] 画面表示処理です。</p>
     * <p>[詳 細] 表示処理実行後、警報確認詳細画面を最前面に表示します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void formDisplay() {

        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailCL.formDisplay: Start");
        }

        // 警報確認詳細画面ポップアップ要否判定
        if (!ConfirmAlarmDetailPopupJudge.getInstance().isConfirmAlarmDetailPopupFlg()) {
            // ポップアップ処理不要の場合
            return;
        }

        // CWII-1831 修正開始
        // jacob呼出しからJavaAPIでの処理へ修正
        // try {
        //     String programID = new String("SetWinPos.clsSetPos");
        //     String method = new String("clsSetPosMain");
        //     String title = new String("警報確認詳細");
        //     String[] args = {title};
        //     jp.co.ntt_f.ops.client.base.util.ComUtil.call(programID, method, args);
        // } catch (ComUtilException ex) {
        //     if (MHH.isDebug()) {
        //         MHH.error(ex);
        //     }
        // }
        // 警報確認詳細画面の常時最前面化を行い最前面に表示
        this.setAlwaysOnTop(true);

        // 常時最前面化を解除
        this.setAlwaysOnTop(false);
        // CWII-1831 修正終了

        // 警報確認詳細画面ポップアップ要否判定フラグにＯＦＦ設定
        ConfirmAlarmDetailPopupJudge.getInstance().setConfirmAlarmDetailPopupFlg(false);

        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailCL.formDisplay: End");
        }
    }

    /**
     * <p>[概 要] 初期表示時、初期ロードイベント時のソートを実行します。</p>
     * <p>[詳 細] 判定フラグがtrueのときはOPCデフォルトソート、もしくはシステムソートを実行し、
     *            falseのときは初期ロードイベント実行前のソート条件でソートを実行します</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroupList ソート対象のデータリスト
     * @param initFlag 初期表示時ソート判定フラグ
     * @return ソート後のデータリスト
     */
    private List executeInitSort(List rowGroupList, boolean initFlag) {

        if (MHH.isDebug()) {
            MHH.debug("executeInitSort:Start");
        }

        OpcDefaultSort opcDS = OpcDefaultSort.getInstance();
        if (initFlag) {
            // 初期表示時

            // OPCデフォルトソート判定処理
            if (opcDS.getAttribute(OpcDefaultSort.GYOUMU_ID_MONITORING)) {
                // OPCソートの場合

                // ソート情報、並び順情報を格納
                OpcSortParameters parameters = OpcSortParameters.getInstance();
                sortItem  = parameters.getKey();
                orderList = parameters.getOrder();

                // OPCソート実行
                Collections.sort(rowGroupList, new TableRowComparator(sortItem, orderList));
            } else {
                // システムデフォルトソートの場合

                // システムデフォルトソートの発生情報(警報発生日時)を設定
                sortItem[0] = TableRowComparator.LIST_ITEM_VALUE[6][1];
                // システムデフォルトソート実行
                Collections.sort(rowGroupList, new TableRowComparator(sortItem, orderList));
            }
        } else {
            // 初期ロードイベント実行時

            Collections.sort(rowGroupList, new TableRowComparator(sortItem, orderList));
        }

        if (MHH.isDebug()) {
            MHH.debug("executeInitSort:End");
        }
        return rowGroupList;
    }

    /**
     * <p>[概 要] 並べ替えボタン押下処理です。</p>
     * <p>[詳 細] 並べ替え画面表示を表示。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  e アクションイベント
     */
    private void buttonSortActionPerformed(ActionEvent e) {

        // 並べ替え条件入力画面を生成
        sortCondInputCL = new SortCondInputCL(this, TableRowComparator.LIST_ITEM_VALUE);
        // 並べ替え条件入力画面を表示
        sortCondInputCL.displaySortCondInput();
    }

    /**
     * <p>[概 要] 並べ替え条件入力画面から遷移パラメータ情報を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSortCondInputCP 並べ替え条件入力画面から受け取った遷移パラメータ情報
     */
    public void sortCondInputCallBack(SortCondInputCP newSortCondInputCP) {

        // 前回の遷移パラメータ情報と同じ場合
        if (!newSortCondInputCP.hasChanged()) {

            return;
        }

        // 並べ替え条件入力画面から受け取った遷移パラメータ情報を設定
        this.sortCP = newSortCondInputCP;

        // これより以下は、機能により異なる
        sortItem[0] = TableRowComparator.LIST_ITEM_VALUE[sortCP.getFirstSelectedIndex()][1];
        sortItem[1] = TableRowComparator.LIST_ITEM_VALUE[sortCP.getSecondSelectedIndex()][1];
        sortItem[2] = TableRowComparator.LIST_ITEM_VALUE[sortCP.getThirdSelectedIndex()][1];
        sortItem[3] = "00";
        orderList[0] = sortCP.isFirstOrderAscending();
        orderList[1] = sortCP.isSecondOrderAscending();
        orderList[2] = sortCP.isThirdOrderAscending();
        orderList[3] = true;

        // 画面終了フラグを未終了に設定
        setFrameEndFlg(false);

        // 警報確認詳細テーブルの更新を非同期で行う為のスレッドを生成
        SortEventThread thread = new SortEventThread(this,
                                                     sortItem,
                                                     orderList);
        // 警報確認詳細テーブルの更新を非同期で行う為のスレッドを開始
        thread.start();
    }

    /**
     * <p>[概 要] 並べ替え条件入力画面へ譲渡する遷移パラメータ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並べ替え条件入力画面へ譲渡する遷移パラメータ情報
     */
    public SortCondInputCP getSortCondInputCP() {
        if (sortCP == null) {
            sortCP = new SortCondInputCP();
        }
        return sortCP;
    }

    /**
     * <p>[概 要] 選択行のHTMLを書き込みをしてそのパスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e イベント
     */
    private void buttonPrintActionPerformed(ActionEvent e) {

        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailCL.buttonPrintActionPerformed():Start");
        }

        // 可視テーブルを取得
        final BaseTable viewTable = getVisibleTable();
        // XMLファイル格納用変数
        String xmlFile = null;
        // HTMLファイル格納用変数
        String htmlFile = null;

        // テーブルからデータを取得
        List rowGroupList = viewTable.getSnapShotGroupRowList();

        // XMLファイル作成処理
        xmlFile = createXmlFile(rowGroupList);

        try {
            // XMLファイルをHTMLファイルに変換処理
            htmlFile = XsltHelper.transform(xmlFile, XslFileNameConstants.PC_XSL_MONITOR_01);
        } catch (XsltHelperException ex) {
            // システム異常ログを出力
            writeFatalErroLog(OUTPUT_FILE_ERROR, ex);

            // 画面終了フラグを未終了に設定
            setFrameEndFlg(false);

            // エラーダイアログを表示
            showErrorDialog(OUTPUT_FILE_ERROR);
            return;
        }

        // HTMLファイル出力処理
        FileOutputStream fos = null;
        String path = null;
        try {
            //ファイル名の取得
            String fileName = FileNameMaker.makeHtmlFileName(FUNCTION_NAME);

            // ファイルを出力するディレクトリのチェック
            File file = new File(ClientCommonPathConstants.HTML_PATH);
            if (!file.exists()) {
                // ディレクトリが存在しなければ作成
                file.mkdirs();
            }
            // htmlディレクトリパス取得
            path = ClientCommonPathConstants.HTML_PATH + ClientUtil.FILE_SEPARATOR + fileName;
            // FileOutputStream
            fos = new FileOutputStream(path);
            fos.write(htmlFile.getBytes());
        } catch (FileNotFoundException ex) {

            // システム異常ログを出力
            writeFatalErroLog(OUTPUT_FILE_ERROR, ex);

            // 画面終了フラグを未終了に設定
            setFrameEndFlg(false);

            // エラーダイアログを表示
            showErrorDialog(OUTPUT_FILE_ERROR);
        } catch (IOException ex) {

            // システム異常ログを出力
            writeFatalErroLog(OUTPUT_FILE_ERROR, ex);

            // 画面終了フラグを未終了に設定
            setFrameEndFlg(false);

            // エラーダイアログを表示
            showErrorDialog(OUTPUT_FILE_ERROR);
        } finally {

            if (fos != null) {

                try {

                    fos.close();
                } catch (IOException ex) {

                    // システム異常ログを出力
                    writeFatalErroLog(OUTPUT_FILE_ERROR, ex);

                    // 画面終了フラグを未終了に設定
                    setFrameEndFlg(false);

                    // エラーダイアログを表示
                    showErrorDialog(OUTPUT_FILE_ERROR);
                }
            }
        }

        // ブラウザ表示処理
        if (path != null) {

            try {

                HtmlUtil.showie(path);
            } catch (IOException ex) {

                // システム異常ログを出力
                writeFatalErroLog(DISP_BROWSER_ERROR, ex);

                // 画面終了フラグを未終了に設定
                setFrameEndFlg(false);

                // エラーダイアログを表示
                showErrorDialog(DISP_BROWSER_ERROR);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailCL.buttonPrintActionPerformed():End");
        }
    }

    /**
     * <p>[概 要] XMLを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ConfirmAlarmDetailMouseAdapterにて使用するため、
     *            アクセス修飾子をpublicにしています。</p>
     * @param xmlDataList テーブルデータ
     * @return xml
     */
    String createXmlFile(List xmlDataList) {

        if (MHH.isDebug()) {
            MHH.debug("createXmlFile:Start");
        }

        // CWK2-0136 MA 削除開始
        //// 発生計測値情報保持クラス変数定義
        //ConfirmAlarmDetailMeasValInfo genMeasValInfo = null;
        //// 復旧計測値情報保持クラス変数定義
        //ConfirmAlarmDetailMeasValInfo restMeasValInfo = null;
        // CWK2-0136 MA 削除終了

        // XML出力用変数
        StringBuffer sbXml = new StringBuffer();

        // CWK2-0290 SI4 修正開始
        //sbXml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        //sbXml.append("<syousai>");
        //sbXml.append("<bil>");
        //// エリア
        //sbXml.append("<area>");
        //sbXml.append(textFieldArea.getText());
        //sbXml.append("</area>");
        //// 県域
        //sbXml.append("<keniki>");
        //sbXml.append(textFieldPrefecture.getText());
        //sbXml.append("</keniki>");
        //// サービスセンタ
        //sbXml.append("<sc>");
        //sbXml.append(textFieldServiceCenter.getText());
        //sbXml.append("</sc>");
        //// エンジン設置
        //sbXml.append("<eng>");
        //sbXml.append(textFieldENGEquip.getText());
        //sbXml.append("</eng>");
        //// ビル名称
        //sbXml.append("<bild>");
        //sbXml.append(textFieldBil.getText());
        //sbXml.append("</bild>");
        //// ビル読み仮名
        //sbXml.append("<yomi>");
        //sbXml.append(textFieldBilKana.getText());
        //sbXml.append("</yomi>");
        //// 資産管理会社
        //sbXml.append("<sisan>");
        //sbXml.append(textFieldAsstManageCmpy.getText());
        //sbXml.append("</sisan>");
        //
        //// 特定作業中、入局状態
        //if (this.getTokuteiOnFlg() == TokuteiOnFlgConstants.FLAG_OFF
        //    && this.getEnterStat() == 0) {
        //    // 特定作業中状態、入局状態が共に設定されてない場合
        //
        //    sbXml.append("<tokutei>");
        //    sbXml.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
        //    sbXml.append("</tokutei>");
        //    sbXml.append("<nyukyoku>");
        //    sbXml.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
        //    sbXml.append("</nyukyoku>");
        //} else if (this.getTokuteiOnFlg() == TokuteiOnFlgConstants.FLAG_OFF
        //    && this.getEnterStat() > 0) {
        //    // 特定作業中状態が設定されていなくてかつ、入局状態が設定されている場合
        //
        //    sbXml.append("<tokutei>");
        //    sbXml.append(textFieldBilStatEnter.getText());
        //    sbXml.append("</tokutei>");
        //    sbXml.append("<nyukyoku>");
        //    sbXml.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
        //    sbXml.append("</nyukyoku>");
        //} else if (this.getTokuteiOnFlg() == TokuteiOnFlgConstants.FLAG_ON
        //    && this.getEnterStat() == 0) {
        //    // 特定作業中状態が設定されていてかつ、入局状態が設定されていない場合
        //
        //    sbXml.append("<tokutei>");
        //    sbXml.append(textFieldBilStatSpecifyWork.getText());
        //    sbXml.append("</tokutei>");
        //    sbXml.append("<nyukyoku>");
        //    sbXml.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
        //    sbXml.append("</nyukyoku>");
        //} else {
        //    // 特定作業中状態、入局が共に設定されている場合
        //
        //    sbXml.append("<tokutei>");
        //    sbXml.append(textFieldBilStatEnter.getText());
        //    sbXml.append("</tokutei>");
        //    sbXml.append("<nyukyoku>");
        //    sbXml.append(textFieldBilStatSpecifyWork.getText());
        //    sbXml.append("</nyukyoku>");
        //}
        //sbXml.append("</bil>");
        //
        //// テーブルデータから１行分のデータを取得し、XMLファイルに格納
        //for (int i = 0; i < xmlDataList.size(); i++) {
        //    ConfirmAlarmDetailRowGroup alarmRowGroup = ((ConfirmAlarmDetailRowGroup)xmlDataList.get(i));
        //    ConfirmAlarmDetailAlarmInfo alarmInfo = alarmRowGroup.getAlarmInfo();
        //
        //    // 計測値情報の行サイズ(発生、復旧情報を並べて表示する際、デクリメントする。)
        //    int measInfoSize = 0;
        //
        //    // 発生計測値情報リストの取得
        //    List genMeasList = new ArrayList();
        //    if (alarmInfo.getGenMeasValInfoList() != null) {
        //        genMeasList.addAll(alarmInfo.getGenMeasValInfoList());
        //        measInfoSize = alarmInfo.getGenMeasValInfoList().size();
        //    }
        //    // 復旧計測値情報リストの取得
        //    List restMeasList = new ArrayList();
        //    if (alarmInfo.getRestMeasValInfoList() != null) {
        //        restMeasList.addAll(alarmInfo.getRestMeasValInfoList());
        //        measInfoSize = alarmInfo.getRestMeasValInfoList().size();
        //    }
        //
        //    // 計測内容CD一時格納用変数
        //    int tempKeisokuCd = 0;
        //
        //    // 警報詳細データ
        //    sbXml.append("<keihou>");
        //
        //    // フロア
        //    sbXml.append("<floor>");
        //    sbXml.append(alarmInfo.getXmlFloorNm());
        //    sbXml.append("</floor>");
        //    // RE状態（試験中）
        //    sbXml.append("<re>");
        //    sbXml.append(alarmInfo.getXmlResikenFlg());
        //    sbXml.append("</re>");
        //    // 設備名（共有）
        //    sbXml.append("<kyouyou>");
        //    sbXml.append(alarmInfo.getXmlSotNm1());
        //    sbXml.append("</kyouyou>");
        //    // 号器
        //    sbXml.append("<gouki>");
        //    sbXml.append(alarmInfo.getXmlGoki());
        //    sbXml.append("</gouki>");
        //    // 設備名称(個別)
        //    sbXml.append("<kobetu>");
        //    sbXml.append(alarmInfo.getXmlSotNm2());
        //    sbXml.append("</kobetu>");
        //    // ユニット台数
        //    sbXml.append("<yunitto>");
        //    sbXml.append(alarmInfo.getXmlUnitSu());
        //    sbXml.append("</yunitto>");
        //    // 資産管理会社名称
        //    sbXml.append("<kaisya>");
        //    sbXml.append(alarmInfo.getXmlSSisnkaiNm());
        //    sbXml.append("</kaisya>");
        //    // 資産管理事業所名称
        //    sbXml.append("<jigyousyo>");
        //    sbXml.append(alarmInfo.getXmlSisnjgshNm());
        //    sbXml.append("</jigyousyo>");
        //    // 設備状態(試験中)
        //    sbXml.append("<siken>");
        //    sbXml.append(alarmInfo.getXmlSikenFlg());
        //    sbXml.append("</siken>");
        //    // 設備状態(対応中)
        //    sbXml.append("<taiou>");
        //    sbXml.append(alarmInfo.getXmlTaiocyuFlg());
        //    sbXml.append("</taiou>");
        //    // 設備状態(新設中)
        //    sbXml.append("<sinsetu>");
        //    sbXml.append(alarmInfo.getXmlSinsetuFlg());
        //    sbXml.append("</sinsetu>");
        //    // 警報種別名称
        //    sbXml.append("<syubetu>");
        //    sbXml.append(alarmInfo.getXmlKeihousbtNm());
        //    sbXml.append("</syubetu>");
        //    // 警報内容名称
        //    sbXml.append("<naiyou>");
        //    sbXml.append(alarmInfo.getXmlKeihouNm());
        //    sbXml.append("</naiyou>");
        //    // 対応分類名称
        //    sbXml.append("<bunnrui>");
        //    sbXml.append(alarmInfo.getXmlTaioubunruiNm());
        //    sbXml.append("</bunnrui>");
        //    sbXml.append("<jyouhou><jyouhou_s>日時</jyouhou_s></jyouhou>");
        //    // 警報発生日時
        //    sbXml.append("<hassei><hassei_s>");
        //    sbXml.append(alarmInfo.getXmlAlarmGenDt());
        //    sbXml.append("</hassei_s></hassei>");
        //    // 警報復旧日時
        //    sbXml.append("<fukkyuu><fukkyuu_s>");
        //    sbXml.append(alarmInfo.getXmlAlarmRestDt());
        //    sbXml.append("</fukkyuu_s></fukkyuu>");
        //
        //    // 計測値情報
        //    while (genMeasList.size() >= 1
        //            || restMeasList.size() >= 1) {
        //
        //        if (genMeasList.size() >= 1
        //                && restMeasList.size() >= 1) {
        //            // 発生、復旧の計測値情報が共に存在する場合
        //
        //            // 前行で一致した計測内容CDの検索処理終了フラグ
        //            int srcEndFlg = 0;
        //
        //            for (int j = 0; j < restMeasList.size(); j++) {
        //
        //                // 復旧計測値情報取得
        //                restMeasValInfo = (ConfirmAlarmDetailMeasValInfo)restMeasList.get(j);
        //
        //                if (tempKeisokuCd == restMeasValInfo.getKeisokuCd()
        //                        && srcEndFlg == 0) {
        //                    // 前行で一致した計測内容CDと復旧の計測内容CDが一致する場合
        //
        //                    for (int k = 0; k < genMeasList.size(); k++) {
        //                        // 発生情報の計測内容CDから前行の計測内容CDを検索
        //
        //                        // リストから発生計測情報を取得
        //                        genMeasValInfo = (ConfirmAlarmDetailMeasValInfo)genMeasList.get(k);
        //                        if (tempKeisokuCd == genMeasValInfo.getKeisokuCd()) {
        //                            // 前行の一致した計測内容CDと発生、復旧の計測内容CDが一致した場合
        //
        //                            // 検索終了
        //                            srcEndFlg = 1;
        //
        //                            // 計測値情報サイズのデクリメント
        //                            measInfoSize--;
        //
        //                            // 発生、復旧の計測値情報をならべて表示
        //                            // 計測内容名称設定(復旧の計測値名称優先)
        //                            sbXml.append("<jyouhou><jyouhou_s>");
        //                            sbXml.append(restMeasValInfo.getXmlKeisokuNm());
        //                            sbXml.append("</jyouhou_s></jyouhou>");
        //                            // 発生の計測値
        //                            sbXml.append("<hassei><hassei_s>");
        //                            sbXml.append(genMeasValInfo.getXmlKeisoku());
        //                            sbXml.append("</hassei_s></hassei>");
        //                            // 復旧の計測値
        //                            sbXml.append("<fukkyuu><fukkyuu_s>");
        //                            sbXml.append(restMeasValInfo.getXmlKeisoku());
        //                            sbXml.append("</fukkyuu_s></fukkyuu>");
        //
        //                            // 一致した計測値情報をリストから削除
        //                            genMeasList.remove(k);
        //                            restMeasList.remove(j);
        //                            break;
        //                        }
        //
        //                        if (k == genMeasList.size() - 1) {
        //                            // 前行の一致した計測値内容CDが復旧の計測内容CDのみの場合
        //
        //                            // 検索終了
        //                            srcEndFlg = 1;
        //
        //                            // 計測値名称
        //                            sbXml.append("<jyouhou><jyouhou_s>");
        //                            sbXml.append(restMeasValInfo.getXmlKeisokuNm());
        //                            sbXml.append("</jyouhou_s></jyouhou>");
        //                            // 発生の計測値
        //                            sbXml.append("<hassei><hassei_s></hassei_s></hassei>");
        //                            // 復旧の計測値
        //                            sbXml.append("<fukkyuu><fukkyuu_s>");
        //                            sbXml.append(restMeasValInfo.getXmlKeisoku());
        //                            sbXml.append("</fukkyuu_s></fukkyuu>");
        //
        //                            // 設定した計測値情報をリストから削除
        //                            restMeasList.remove(j);
        //                            break;
        //                        }
        //                    }
        //                } else if (j == restMeasList.size() - 1
        //                        && srcEndFlg == 0) {
        //                    // 前行一致した計測内容CDが復旧の計測内容CDと一致しなかった場合
        //
        //                    for (int k = 0; k < genMeasList.size(); k++) {
        //
        //                        // リストから発生計測値情報を取得
        //                        genMeasValInfo = (ConfirmAlarmDetailMeasValInfo)genMeasList.get(k);
        //                        if (tempKeisokuCd == genMeasValInfo.getKeisokuCd()) {
        //
        //                            // 検索終了
        //                            srcEndFlg = 1;
        //                            // 一時格納用計測内容CDのクリア
        //                            tempKeisokuCd = 0;
        //
        //                            // 計測値名称
        //                            sbXml.append("<jyouhou><jyouhou_s>");
        //                            sbXml.append(genMeasValInfo.getXmlKeisokuNm());
        //                            sbXml.append("</jyouhou_s></jyouhou>");
        //                            // 発生の計測値
        //                            sbXml.append("<hassei><hassei_s>");
        //                            sbXml.append(genMeasValInfo.getXmlKeisoku());
        //                            sbXml.append("</hassei_s></hassei>");
        //                            // 復旧の計測値
        //                            sbXml.append("<fukkyuu><fukkyuu_s></fukkyuu_s></fukkyuu>");
        //
        //                            // 設定した計測値情報をリストから削除
        //                            genMeasList.remove(j);
        //                            break;
        //                        }
        //
        //                        if (k == genMeasList.size() - 1
        //                                && srcEndFlg == 0) {
        //                            // 前行の計測内容CDと一致した計測内容CDが発生、復旧情報になかった場合
        //
        //                            // 検索終了
        //                            srcEndFlg = 2;
        //                            // 一時格納用計測内容CDのクリア
        //                            tempKeisokuCd = 0;
        //                        }
        //                    }
        //                }
        //            }
        //
        //            if (srcEndFlg == 2) {
        //                // 前行の計測内容CDが検索出来なかった場合
        //
        //                // リストから1件発生計測値情報を取得
        //                genMeasValInfo = (ConfirmAlarmDetailMeasValInfo)genMeasList.get(0);
        //                for (int j = 0; j < restMeasList.size(); j++) {
        //
        //                    // 復旧計測値情報を取得
        //                    restMeasValInfo = (ConfirmAlarmDetailMeasValInfo)restMeasList.get(j);
        //                    if (genMeasValInfo.getKeisokuCd() == restMeasValInfo.getKeisokuCd()) {
        //                        // 発生の計測内容CDと復旧の計測内容CDが一致した場合
        //
        //                        // 計測内容CDを一時格納用変数に設定
        //                        tempKeisokuCd = genMeasValInfo.getKeisokuCd();
        //
        //                        // 計測値情報サイズのデクリメント
        //                        measInfoSize--;
        //
        //                        // 発生、復旧の計測値情報をならべて表示
        //                        // 計測内容名称設定(復旧の計測値名称優先)
        //                        sbXml.append("<jyouhou><jyouhou_s>");
        //                        sbXml.append(restMeasValInfo.getXmlKeisokuNm());
        //                        sbXml.append("</jyouhou_s></jyouhou>");
        //                        // 発生の計測値
        //                        sbXml.append("<hassei><hassei_s>");
        //                        sbXml.append(genMeasValInfo.getXmlKeisoku());
        //                        sbXml.append("</hassei_s></hassei>");
        //                        // 復旧の計測値
        //                        sbXml.append("<fukkyuu><fukkyuu_s>");
        //                        sbXml.append(restMeasValInfo.getXmlKeisoku());
        //                        sbXml.append("</fukkyuu_s></fukkyuu>");
        //
        //                        // 一致した計測値情報をリストから削除
        //                        genMeasList.remove(0);
        //                        restMeasList.remove(j);
        //                        break;
        //                    }
        //
        //                    if (j == restMeasList.size() - 1
        //                            && genMeasValInfo.getKeisokuCd() != restMeasValInfo.getKeisokuCd()) {
        //                        // 発生、復旧の計測内容CDが一致しなかった場合
        //
        //                        // 一時格納用計測内容CDのクリア
        //                        tempKeisokuCd = 0;
        //
        //                        // 計測値名称
        //                        sbXml.append("<jyouhou><jyouhou_s>");
        //                        sbXml.append(genMeasValInfo.getXmlKeisokuNm());
        //                        sbXml.append("</jyouhou_s></jyouhou>");
        //                        // 発生の計測値
        //                        sbXml.append("<hassei><hassei_s>");
        //                        sbXml.append(genMeasValInfo.getXmlKeisoku());
        //                        sbXml.append("</hassei_s></hassei>");
        //                        // 復旧の計測値
        //                        sbXml.append("<fukkyuu><fukkyuu_s></fukkyuu_s></fukkyuu>");
        //
        //                        // 設定した計測値情報をリストから削除
        //                        genMeasList.remove(0);
        //                        break;
        //                    }
        //                }
        //            }
        //        } else if (genMeasList.size() >= 1
        //                && restMeasList.size() < 1) {
        //            // 発生の計測値情報のみ存在する場合
        //
        //            // リストから１件発生計測値を取得
        //            genMeasValInfo = (ConfirmAlarmDetailMeasValInfo)genMeasList.get(0);
        //
        //            // 一時格納用計測内容CDのクリア
        //            tempKeisokuCd = 0;
        //
        //            // 計測値名称
        //            sbXml.append("<jyouhou><jyouhou_s>");
        //            sbXml.append(genMeasValInfo.getXmlKeisokuNm());
        //            sbXml.append("</jyouhou_s></jyouhou>");
        //            // 発生の計測値
        //            sbXml.append("<hassei><hassei_s>");
        //            sbXml.append(genMeasValInfo.getXmlKeisoku());
        //            sbXml.append("</hassei_s></hassei>");
        //            // 復旧の計測値
        //            sbXml.append("<fukkyuu><fukkyuu_s></fukkyuu_s></fukkyuu>");
        //
        //            // 設定した計測値情報をリストから削除
        //            genMeasList.remove(0);
        //        } else if (genMeasList.size() < 1 && restMeasList.size() >= 1) {
        //            // 復旧の計測値情報のみ存在する場合
        //
        //            // リストから1件復旧計測値取得
        //            restMeasValInfo = (ConfirmAlarmDetailMeasValInfo)restMeasList.get(0);
        //
        //            // 一時格納用計測内容CDのクリア
        //            tempKeisokuCd = 0;
        //
        //            // 計測値名称
        //            sbXml.append("<jyouhou><jyouhou_s>");
        //            sbXml.append(restMeasValInfo.getXmlKeisokuNm());
        //            sbXml.append("</jyouhou_s></jyouhou>");
        //            // 発生の計測値
        //            sbXml.append("<hassei><hassei_s></hassei_s></hassei>");
        //            // 復旧の計測値
        //            sbXml.append("<fukkyuu><fukkyuu_s>");
        //            sbXml.append(restMeasValInfo.getXmlKeisoku());
        //            sbXml.append("</fukkyuu_s></fukkyuu>");
        //
        //            // 設定した計測値情報をリストから削除
        //            restMeasList.remove(0);
        //        }
        //    }
        //
        //    // 行数設定
        //    sbXml.append("<rownum>");
        //    sbXml.append(measInfoSize <= 5 ? 6 : measInfoSize + 1);
        //    sbXml.append("</rownum>");
        //    // 診断
        //    sbXml.append("<sindan>");
        //    sbXml.append(alarmInfo.getXmlShindanG());
        //    sbXml.append("</sindan>");
        //    // 解除情報
        //    sbXml.append("<kaijyo1>");
        //    sbXml.append(alarmInfo.getXmlFirstYokukaiNm());
        //    sbXml.append("</kaijyo1>");
        //    sbXml.append("<kaijyo2>");
        //    sbXml.append(alarmInfo.getXmlSecondYokukaiNm());
        //    sbXml.append("</kaijyo2>");
        //
        //    sbXml.append("</keihou>");
        //}
        //sbXml.append("</syousai>");

        // CWK2-0136 MA 修正開始
        //// XML作成
        //sbXml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        //sbXml.append("<syousai>");
        //sbXml.append("<bil>");
        //// エリア
        //sbXml.append("<area>");
        //sbXml.append(XMLUtil.createCDATASection(textFieldArea.getText()));
        //sbXml.append("</area>");
        //// 県域
        //sbXml.append("<keniki>");
        //sbXml.append(XMLUtil.createCDATASection(textFieldPrefecture.getText()));
        //sbXml.append("</keniki>");
        //// サービスセンタ
        //sbXml.append("<sc>");
        //sbXml.append(XMLUtil.createCDATASection(textFieldServiceCenter.getText()));
        //sbXml.append("</sc>");
        //// エンジン設置
        //sbXml.append("<eng>");
        //sbXml.append(XMLUtil.createCDATASection(textFieldENGEquip.getText()));
        //sbXml.append("</eng>");
        //// ビル名称
        //sbXml.append("<bild>");
        //sbXml.append(XMLUtil.createCDATASection(textFieldBil.getText()));
        //sbXml.append("</bild>");
        //// ビル読み仮名
        //sbXml.append("<yomi>");
        //sbXml.append(XMLUtil.createCDATASection(textFieldBilKana.getText()));
        //sbXml.append("</yomi>");
        //// 資産管理会社
        //sbXml.append("<sisan>");
        //sbXml.append(XMLUtil.createCDATASection(textFieldAsstManageCmpy.getText()));
        //sbXml.append("</sisan>");
        //
        //// 特定作業中、入局状態
        //if (this.getTokuteiOnFlg() == TokuteiOnFlgConstants.FLAG_OFF
        //    && this.getEnterStat() == 0) {
        //    // 特定作業中状態、入局状態が共に設定されてない場合
        //
        //    sbXml.append("<tokutei>");
        //    sbXml.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
        //    sbXml.append("</tokutei>");
        //    sbXml.append("<nyukyoku>");
        //    sbXml.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
        //    sbXml.append("</nyukyoku>");
        //} else if (this.getTokuteiOnFlg() == TokuteiOnFlgConstants.FLAG_OFF
        //    && this.getEnterStat() > 0) {
        //    // 特定作業中状態が設定されていなくてかつ、入局状態が設定されている場合
        //
        //    sbXml.append("<tokutei>");
        //    sbXml.append(XMLUtil.createCDATASection(textFieldBilStatEnter.getText()));
        //    sbXml.append("</tokutei>");
        //    sbXml.append("<nyukyoku>");
        //    sbXml.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
        //    sbXml.append("</nyukyoku>");
        //} else if (this.getTokuteiOnFlg() == TokuteiOnFlgConstants.FLAG_ON
        //    && this.getEnterStat() == 0) {
        //    // 特定作業中状態が設定されていてかつ、入局状態が設定されていない場合
        //
        //    sbXml.append("<tokutei>");
        //    sbXml.append(XMLUtil.createCDATASection(textFieldBilStatSpecifyWork.getText()));
        //    sbXml.append("</tokutei>");
        //    sbXml.append("<nyukyoku>");
        //    sbXml.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
        //    sbXml.append("</nyukyoku>");
        //} else {
        //    // 特定作業中状態、入局が共に設定されている場合
        //
        //    sbXml.append("<tokutei>");
        //    sbXml.append(XMLUtil.createCDATASection(textFieldBilStatEnter.getText()));
        //    sbXml.append("</tokutei>");
        //    sbXml.append("<nyukyoku>");
        //    sbXml.append(XMLUtil.createCDATASection(textFieldBilStatSpecifyWork.getText()));
        //    sbXml.append("</nyukyoku>");
        //}
        //sbXml.append("</bil>");
        //
        //// テーブルデータから１行分のデータを取得し、XMLファイルに格納
        //for (int i = 0; i < xmlDataList.size(); i++) {
        //    ConfirmAlarmDetailRowGroup alarmRowGroup = ((ConfirmAlarmDetailRowGroup)xmlDataList.get(i));
        //    ConfirmAlarmDetailAlarmInfo alarmInfo = alarmRowGroup.getAlarmInfo();
        //
        //    // 計測値情報の行サイズ(発生、復旧情報を並べて表示する際、デクリメントする。)
        //    int measInfoSize = 0;
        //
        //    // 発生計測値情報リストの取得
        //    List genMeasList = new ArrayList();
        //    if (alarmInfo.getGenMeasValInfoList() != null) {
        //        genMeasList.addAll(alarmInfo.getGenMeasValInfoList());
        //        measInfoSize = alarmInfo.getGenMeasValInfoList().size();
        //    }
        //    // 復旧計測値情報リストの取得
        //    List restMeasList = new ArrayList();
        //    if (alarmInfo.getRestMeasValInfoList() != null) {
        //        restMeasList.addAll(alarmInfo.getRestMeasValInfoList());
        //        measInfoSize = alarmInfo.getRestMeasValInfoList().size();
        //    }
        //
        //    // 計測内容CD一時格納用変数
        //    int tempKeisokuCd = 0;
        //
        //    // 警報詳細データ
        //    sbXml.append("<keihou>");
        //
        //    // フロア
        //    sbXml.append("<floor>");
        //    sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlFloorNm()));
        //    sbXml.append("</floor>");
        //    // RE状態（試験中）
        //    sbXml.append("<re>");
        //    sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlResikenFlg()));
        //    sbXml.append("</re>");
        //    // 設備名（共有）
        //    sbXml.append("<kyouyou>");
        //    // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //    sbXml.append(alarmInfo.getXmlSotNm1());
        //    sbXml.append("</kyouyou>");
        //    // 号器
        //    sbXml.append("<gouki>");
        //    // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //    sbXml.append(alarmInfo.getXmlGoki());
        //    sbXml.append("</gouki>");
        //    // 設備名称(個別)
        //    sbXml.append("<kobetu>");
        //    sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlSotNm2()));
        //    sbXml.append("</kobetu>");
        //    // ユニット台数
        //    sbXml.append("<yunitto>");
        //    sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlUnitSu()));
        //    sbXml.append("</yunitto>");
        //    // 資産管理会社名称
        //    sbXml.append("<kaisya>");
        //    sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlSSisnkaiNm()));
        //    sbXml.append("</kaisya>");
        //    // 資産管理事業所名称
        //    sbXml.append("<jigyousyo>");
        //    sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlSisnjgshNm()));
        //    sbXml.append("</jigyousyo>");
        //    // 設備状態(試験中)
        //    sbXml.append("<siken>");
        //    sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlSikenFlg()));
        //    sbXml.append("</siken>");
        //    // 設備状態(対応中)
        //    sbXml.append("<taiou>");
        //    sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlTaiocyuFlg()));
        //    sbXml.append("</taiou>");
        //    // 設備状態(新設中)
        //    sbXml.append("<sinsetu>");
        //    sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlSinsetuFlg()));
        //    sbXml.append("</sinsetu>");
        //    // 警報種別名称
        //    sbXml.append("<syubetu>");
        //    sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlKeihousbtNm()));
        //    sbXml.append("</syubetu>");
        //    // 警報内容名称
        //    sbXml.append("<naiyou>");
        //    sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlKeihouNm()));
        //    sbXml.append("</naiyou>");
        //    // 対応分類名称
        //    sbXml.append("<bunnrui>");
        //    sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlTaioubunruiNm()));
        //    sbXml.append("</bunnrui>");
        //    sbXml.append("<jyouhou><jyouhou_s>日時</jyouhou_s></jyouhou>");
        //    // 警報発生日時
        //    sbXml.append("<hassei><hassei_s>");
        //    // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //    sbXml.append(alarmInfo.getXmlAlarmGenDt());
        //    sbXml.append("</hassei_s></hassei>");
        //    // 警報復旧日時
        //    sbXml.append("<fukkyuu><fukkyuu_s>");
        //    // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //    sbXml.append(alarmInfo.getXmlAlarmRestDt());
        //    sbXml.append("</fukkyuu_s></fukkyuu>");
        //
        //    // 計測値情報
        //    while (genMeasList.size() >= 1
        //            || restMeasList.size() >= 1) {
        //
        //        if (genMeasList.size() >= 1
        //                && restMeasList.size() >= 1) {
        //            // 発生、復旧の計測値情報が共に存在する場合
        //
        //            // 前行で一致した計測内容CDの検索処理終了フラグ
        //            int srcEndFlg = 0;
        //
        //            for (int j = 0; j < restMeasList.size(); j++) {
        //
        //                // 復旧計測値情報取得
        //                restMeasValInfo = (ConfirmAlarmDetailMeasValInfo)restMeasList.get(j);
        //
        //                if (tempKeisokuCd == restMeasValInfo.getKeisokuCd()
        //                        && srcEndFlg == 0) {
        //                    // 前行で一致した計測内容CDと復旧の計測内容CDが一致する場合
        //
        //                    for (int k = 0; k < genMeasList.size(); k++) {
        //                        // 発生情報の計測内容CDから前行の計測内容CDを検索
        //
        //                        // リストから発生計測情報を取得
        //                        genMeasValInfo = (ConfirmAlarmDetailMeasValInfo)genMeasList.get(k);
        //                        if (tempKeisokuCd == genMeasValInfo.getKeisokuCd()) {
        //                            // 前行の一致した計測内容CDと発生、復旧の計測内容CDが一致した場合
        //
        //                            // 検索終了
        //                            srcEndFlg = 1;
        //
        //                            // 計測値情報サイズのデクリメント
        //                            measInfoSize--;
        //
        //                            // 発生、復旧の計測値情報をならべて表示
        //                            // 計測内容名称設定(復旧の計測値名称優先)
        //                            sbXml.append("<jyouhou><jyouhou_s>");
        //                            // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //                            sbXml.append(restMeasValInfo.getXmlKeisokuNm());
        //                            sbXml.append("</jyouhou_s></jyouhou>");
        //                            // 発生の計測値
        //                            sbXml.append("<hassei><hassei_s>");
        //                            // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //                            sbXml.append(genMeasValInfo.getXmlKeisoku());
        //                            sbXml.append("</hassei_s></hassei>");
        //                            // 復旧の計測値
        //                            sbXml.append("<fukkyuu><fukkyuu_s>");
        //                            // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //                            sbXml.append(restMeasValInfo.getXmlKeisoku());
        //                            sbXml.append("</fukkyuu_s></fukkyuu>");
        //
        //                            // 一致した計測値情報をリストから削除
        //                            genMeasList.remove(k);
        //                            restMeasList.remove(j);
        //                            break;
        //                        }
        //
        //                        if (k == genMeasList.size() - 1) {
        //                            // 前行の一致した計測値内容CDが復旧の計測内容CDのみの場合
        //
        //                            // 検索終了
        //                            srcEndFlg = 1;
        //
        //                            // 計測値名称
        //                            sbXml.append("<jyouhou><jyouhou_s>");
        //                            // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //                            sbXml.append(restMeasValInfo.getXmlKeisokuNm());
        //                            sbXml.append("</jyouhou_s></jyouhou>");
        //                            // 発生の計測値
        //                            sbXml.append("<hassei><hassei_s></hassei_s></hassei>");
        //                            // 復旧の計測値
        //                            sbXml.append("<fukkyuu><fukkyuu_s>");
        //                            // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //                            sbXml.append(restMeasValInfo.getXmlKeisoku());
        //                            sbXml.append("</fukkyuu_s></fukkyuu>");
        //
        //                            // 設定した計測値情報をリストから削除
        //                            restMeasList.remove(j);
        //                            break;
        //                        }
        //                    }
        //                } else if (j == restMeasList.size() - 1
        //                        && srcEndFlg == 0) {
        //                    // 前行一致した計測内容CDが復旧の計測内容CDと一致しなかった場合
        //
        //                    for (int k = 0; k < genMeasList.size(); k++) {
        //
        //                        // リストから発生計測値情報を取得
        //                        genMeasValInfo = (ConfirmAlarmDetailMeasValInfo)genMeasList.get(k);
        //                        if (tempKeisokuCd == genMeasValInfo.getKeisokuCd()) {
        //
        //                            // 検索終了
        //                            srcEndFlg = 1;
        //                            // 一時格納用計測内容CDのクリア
        //                            tempKeisokuCd = 0;
        //
        //                            // 計測値名称
        //                            sbXml.append("<jyouhou><jyouhou_s>");
        //                            // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //                            sbXml.append(genMeasValInfo.getXmlKeisokuNm());
        //                            sbXml.append("</jyouhou_s></jyouhou>");
        //                            // 発生の計測値
        //                            sbXml.append("<hassei><hassei_s>");
        //                            // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //                            sbXml.append(genMeasValInfo.getXmlKeisoku());
        //                            sbXml.append("</hassei_s></hassei>");
        //                            // 復旧の計測値
        //                            sbXml.append("<fukkyuu><fukkyuu_s></fukkyuu_s></fukkyuu>");
        //
        //                            // 設定した計測値情報をリストから削除
        //                            genMeasList.remove(j);
        //                            break;
        //                        }
        //
        //                        if (k == genMeasList.size() - 1
        //                                && srcEndFlg == 0) {
        //                            // 前行の計測内容CDと一致した計測内容CDが発生、復旧情報になかった場合
        //
        //                            // 検索終了
        //                            srcEndFlg = 2;
        //                            // 一時格納用計測内容CDのクリア
        //                            tempKeisokuCd = 0;
        //                        }
        //                    }
        //                }
        //            }
        //
        //            if (srcEndFlg == 2) {
        //                // 前行の計測内容CDが検索出来なかった場合
        //
        //                // リストから1件発生計測値情報を取得
        //                genMeasValInfo = (ConfirmAlarmDetailMeasValInfo)genMeasList.get(0);
        //                for (int j = 0; j < restMeasList.size(); j++) {
        //
        //                    // 復旧計測値情報を取得
        //                    restMeasValInfo = (ConfirmAlarmDetailMeasValInfo)restMeasList.get(j);
        //                    if (genMeasValInfo.getKeisokuCd() == restMeasValInfo.getKeisokuCd()) {
        //                        // 発生の計測内容CDと復旧の計測内容CDが一致した場合
        //
        //                        // 計測内容CDを一時格納用変数に設定
        //                        tempKeisokuCd = genMeasValInfo.getKeisokuCd();
        //
        //                        // 計測値情報サイズのデクリメント
        //                        measInfoSize--;
        //
        //                        // 発生、復旧の計測値情報をならべて表示
        //                        // 計測内容名称設定(復旧の計測値名称優先)
        //                        sbXml.append("<jyouhou><jyouhou_s>");
        //                        // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //                        sbXml.append(restMeasValInfo.getXmlKeisokuNm());
        //                        sbXml.append("</jyouhou_s></jyouhou>");
        //                        // 発生の計測値
        //                        sbXml.append("<hassei><hassei_s>");
        //                        // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //                        sbXml.append(genMeasValInfo.getXmlKeisoku());
        //                        sbXml.append("</hassei_s></hassei>");
        //                        // 復旧の計測値
        //                        sbXml.append("<fukkyuu><fukkyuu_s>");
        //                        // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //                        sbXml.append(restMeasValInfo.getXmlKeisoku());
        //                        sbXml.append("</fukkyuu_s></fukkyuu>");
        //
        //                        // 一致した計測値情報をリストから削除
        //                        genMeasList.remove(0);
        //                        restMeasList.remove(j);
        //                        break;
        //                    }
        //
        //                    if (j == restMeasList.size() - 1
        //                            && genMeasValInfo.getKeisokuCd() != restMeasValInfo.getKeisokuCd()) {
        //                        // 発生、復旧の計測内容CDが一致しなかった場合
        //
        //                        // 一時格納用計測内容CDのクリア
        //                        tempKeisokuCd = 0;
        //
        //                        // 計測値名称
        //                        sbXml.append("<jyouhou><jyouhou_s>");
        //                        // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //                        sbXml.append(genMeasValInfo.getXmlKeisokuNm());
        //                        sbXml.append("</jyouhou_s></jyouhou>");
        //                        // 発生の計測値
        //                        sbXml.append("<hassei><hassei_s>");
        //                        // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //                        sbXml.append(genMeasValInfo.getXmlKeisoku());
        //                        sbXml.append("</hassei_s></hassei>");
        //                        // 復旧の計測値
        //                        sbXml.append("<fukkyuu><fukkyuu_s></fukkyuu_s></fukkyuu>");
        //
        //                        // 設定した計測値情報をリストから削除
        //                        genMeasList.remove(0);
        //                        break;
        //                    }
        //                }
        //            }
        //        } else if (genMeasList.size() >= 1
        //                && restMeasList.size() < 1) {
        //            // 発生の計測値情報のみ存在する場合
        //
        //            // リストから１件発生計測値を取得
        //            genMeasValInfo = (ConfirmAlarmDetailMeasValInfo)genMeasList.get(0);
        //
        //            // 一時格納用計測内容CDのクリア
        //            tempKeisokuCd = 0;
        //
        //            // 計測値名称
        //            sbXml.append("<jyouhou><jyouhou_s>");
        //            // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //            sbXml.append(genMeasValInfo.getXmlKeisokuNm());
        //            sbXml.append("</jyouhou_s></jyouhou>");
        //            // 発生の計測値
        //            sbXml.append("<hassei><hassei_s>");
        //            // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //            sbXml.append(genMeasValInfo.getXmlKeisoku());
        //            sbXml.append("</hassei_s></hassei>");
        //            // 復旧の計測値
        //            sbXml.append("<fukkyuu><fukkyuu_s></fukkyuu_s></fukkyuu>");
        //
        //            // 設定した計測値情報をリストから削除
        //            genMeasList.remove(0);
        //        } else if (genMeasList.size() < 1 && restMeasList.size() >= 1) {
        //            // 復旧の計測値情報のみ存在する場合
        //
        //            // リストから1件復旧計測値取得
        //            restMeasValInfo = (ConfirmAlarmDetailMeasValInfo)restMeasList.get(0);
        //
        //            // 一時格納用計測内容CDのクリア
        //            tempKeisokuCd = 0;
        //
        //            // 計測値名称
        //            sbXml.append("<jyouhou><jyouhou_s>");
        //            // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //            sbXml.append(restMeasValInfo.getXmlKeisokuNm());
        //            sbXml.append("</jyouhou_s></jyouhou>");
        //            // 発生の計測値
        //            sbXml.append("<hassei><hassei_s></hassei_s></hassei>");
        //            // 復旧の計測値
        //            sbXml.append("<fukkyuu><fukkyuu_s>");
        //            // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //            sbXml.append(restMeasValInfo.getXmlKeisoku());
        //            sbXml.append("</fukkyuu_s></fukkyuu>");
        //
        //            // 設定した計測値情報をリストから削除
        //            restMeasList.remove(0);
        //        }
        //    }
        //
        //    // 行数設定
        //    sbXml.append("<rownum>");
        //    sbXml.append(measInfoSize <= 5 ? 6 : measInfoSize + 1);
        //    sbXml.append("</rownum>");
        //    // 診断
        //    sbXml.append("<sindan>");
        //    sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlShindanG()));
        //    sbXml.append("</sindan>");
        //    // 解除情報
        //    sbXml.append("<kaijyo1>");
        //    sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlFirstYokukaiNm()));
        //    sbXml.append("</kaijyo1>");
        //    sbXml.append("<kaijyo2>");
        //    sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlSecondYokukaiNm()));
        //    sbXml.append("</kaijyo2>");
        //
        //    sbXml.append("</keihou>");
        //}
        //sbXml.append("</syousai>");
        // CWK2-0290 SI4 修正終了

        sbXml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        sbXml.append("<syousai>");
        sbXml.append("<page>");
        setBillTag(sbXml);
        sbXml.append("<keiho>");
        sbXml.append("<keihou_header/>");
        sbXml.append("<keihou_detail>");

        int rowSize = xmlDataList.size();
        int addRowCnt = 0;
        ConfirmAlarmDetailAlarmInfo alarmInfo;

        // 警報情報の編集処理の警報情報分処理を行う
        for (int i = 0; i < rowSize; i++) {

            // １レコード当たりの行数
            int rowLineCnt = 0;
            // １レコードで規定行数を超えているかを判定するフラグ
            boolean lineOverFlg = false;

            // 警報情報を取得
            alarmInfo = ((ConfirmAlarmDetailRowGroup) xmlDataList.get(i)).getAlarmInfo();

            // 計測値を表示するための編集処理
            List measValueList = getMeasureValue(alarmInfo);

            // 計測情報の件数取得
            int measValLineCnt = measValueList.size();

           // １レコードの行数取得
//            rowLineCnt = getRowCnt(alarmInfo);
            rowLineCnt = getRowCnt(measValueList);

            // １レコードで１頁を超えていないかチェックする
            if (rowLineCnt > PAGE_LINE) {
                if (MHH.isDebug()) {
                    MHH.debug("頁越：" + (i + 1) + "頁");
                }
                lineOverFlg = true;
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("頁内：" + (i + 1) + "頁");
                }
                lineOverFlg = false;
            }
            // 行数を加算
            addRowCnt += rowLineCnt;

            // 加算後の行数が規定行数を超えている場合は改頁し、次頁から始める。
            if (addRowCnt > PAGE_LINE && rowLineCnt < PAGE_LINE) {

                if (MHH.isDebug()) {
                    MHH.debug("頁：" + (i + 1) + "頁");
                }
                // 改頁処理
                pageBreak(sbXml);
                // 行数設定
                addRowCnt = rowLineCnt;

            // 加算する行数も規定行を超えている場合は規定行以下になるまで減算する。
            } else if (addRowCnt > PAGE_LINE && rowLineCnt >= PAGE_LINE) {

                // 初回頁以外は警報詳細情報タグを開く。
                if (i != 0) {
                    if (MHH.isDebug()) {
                        MHH.debug("開始頁" + (i + 1) + "頁");
                    }
                    // 改頁処理
                    pageBreak(sbXml);
                }

                // 加算する行数が規定行以下になるまで減算する。
                int divCnt = rowLineCnt / PAGE_LINE;
                addRowCnt = rowLineCnt * divCnt;

            } else {
                // 初回頁以外は警報詳細情報タグを開く。
                if (i != 0) {

                    if (MHH.isDebug()) {
                        MHH.debug("開始頁" + (i + 1) + "頁");
                    }
                    sbXml.append("<keihou_detail>");
                }
            }

            // 1レコードが規定行数を超えている場合
            if (lineOverFlg) {
                // 変数の宣言
                int retryCnt = rowLineCnt / PAGE_LINE + 1;  // 1レコードが跨る頁数(少なくとも1以上の値になる)
                int holdCnt = 0;                            // 頁跨りが生じたときのループ開始位置

                // 行数が１頁分ちょうどの場合は減算します。
                int wkCnt = rowLineCnt % PAGE_LINE;
                if (wkCnt == 0) {
                    retryCnt--;
                }
                // 頁跨り分繰り返す
                for (int j = 0; j < retryCnt; j++) {
                    // 単一階層タグを設定
                    if (j == 0) {
                        // 1レコードの初回頁のみ単一階層タグを設定する。
                        setSingleTag(true, sbXml, alarmInfo);
                        // 複数階層タグを設定
                        holdCnt = setMultiTagOver(sbXml, measValueList, measValLineCnt, holdCnt, PAGE_LINE - 1);

                    } else {
                        if (MHH.isDebug()) {
                            MHH.debug("頁跨り2ページ目以降");
                            MHH.debug("ホールド値" + holdCnt);
                            MHH.debug("件数" + holdCnt);
                        }
                        sbXml.append("</keihou_detail>");
                        // 改頁処理
                        pageBreak(sbXml);
                        // 1レコードの2頁以降はタグのみ設定する。
                        setSingleTag(false, sbXml, alarmInfo);
                        // 複数階層タグを設定
                        holdCnt = setMultiTagOver(sbXml, measValueList, measValLineCnt, holdCnt, PAGE_LINE);
                    }
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("規定行以内");
                }
                // 編集処理
                // 単一階層タグ設定
                setSingleTag(true, sbXml, alarmInfo);
                // 複数階層タグ設定
                setMultiTagIn(sbXml, measValueList, measValLineCnt);
            }

            // 最終頁以外は警報詳細情報タグを閉じる。
            if (i != rowSize - 1) {
                if (MHH.isDebug()) {
                    MHH.debug("〆頁" + (i + 1) + "頁");
                }

                sbXml.append("</keihou_detail>");
            }
        }

        sbXml.append("</keihou_detail>");
        sbXml.append("</keiho>");
        sbXml.append("</page>");
        sbXml.append("</syousai>");

        if (MHH.isDebug()) {
            MHH.debug("警報確認詳細XML情報 = " + sbXml.toString());
        }
        // CWK2-0136 MA 修正終了

        if (MHH.isDebug()) {
            MHH.debug("createXmlFile:End");
        }

        return sbXml.toString();
    }

    /**
     * <p>[概 要] 計測値情報のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0136 MA 対応により追加</p>
     * @param alarmInfo 警報情報
     * @return 計測値情報リスト
     */
    private List getMeasureValue(ConfirmAlarmDetailAlarmInfo alarmInfo) {

        // 発生計測値情報保持クラス変数定義
        ConfirmAlarmDetailMeasValInfo genMeasValInfo = null;
        // 復旧計測値情報保持クラス変数定義
        ConfirmAlarmDetailMeasValInfo restMeasValInfo = null;
        // 計測値情報の行サイズ
        int measInfoSize = 0;

        // 発生計測値情報リストの取得
        List genMeasList = new ArrayList();
        if (alarmInfo.getGenMeasValInfoList() != null) {
            genMeasList.addAll(alarmInfo.getGenMeasValInfoList());
            measInfoSize = alarmInfo.getGenMeasValInfoList().size();
        }
        // 復旧計測値情報リストの取得
        List restMeasList = new ArrayList();
        if (alarmInfo.getRestMeasValInfoList() != null) {
            restMeasList.addAll(alarmInfo.getRestMeasValInfoList());
            measInfoSize = alarmInfo.getRestMeasValInfoList().size();
        }
        // 計測値情報
        List ret = new ArrayList();

        // 計測内容CD一時格納用変数
        int tempKeisokuCd = 0;

        // 計測値情報
        while (genMeasList.size() >= 1
                || restMeasList.size() >= 1) {

            // 計測値情報格納クラス
            MeasValueInfo info = new MeasValueInfo();

            if (genMeasList.size() >= 1
                    && restMeasList.size() >= 1) {
                // 発生、復旧の計測値情報が共に存在する場合

                // 前行で一致した計測内容CDの検索処理終了フラグ
                int srcEndFlg = 0;

                for (int j = 0; j < restMeasList.size(); j++) {

                    // 復旧計測値情報取得
                    restMeasValInfo = (ConfirmAlarmDetailMeasValInfo)restMeasList.get(j);

                    if (tempKeisokuCd == restMeasValInfo.getKeisokuCd()
                            && srcEndFlg == 0) {
                        // 前行で一致した計測内容CDと復旧の計測内容CDが一致する場合

                        for (int k = 0; k < genMeasList.size(); k++) {
                            // 発生情報の計測内容CDから前行の計測内容CDを検索

                            // リストから発生計測情報を取得
                            genMeasValInfo = (ConfirmAlarmDetailMeasValInfo)genMeasList.get(k);
                            if (tempKeisokuCd == genMeasValInfo.getKeisokuCd()) {
                                // 前行の一致した計測内容CDと発生、復旧の計測内容CDが一致した場合

                                // 検索終了
                                srcEndFlg = 1;

                                // 計測値情報サイズのデクリメント
                                measInfoSize--;

                                info.setKeisokuNm(restMeasValInfo.getXmlKeisokuNm());
                                info.setGenKeisoku(genMeasValInfo.getXmlKeisoku());
                                info.setRestKeisoku(restMeasValInfo.getXmlKeisoku());

                                // 一致した計測値情報をリストから削除
                                genMeasList.remove(k);
                                restMeasList.remove(j);
                                break;
                            }

                            if (k == genMeasList.size() - 1) {
                                // 前行の一致した計測値内容CDが復旧の計測内容CDのみの場合

                                // 検索終了
                                srcEndFlg = 1;

                                info.setKeisokuNm(restMeasValInfo.getXmlKeisokuNm());
                                info.setRestKeisoku(restMeasValInfo.getXmlKeisoku());

                                // 設定した計測値情報をリストから削除
                                restMeasList.remove(j);
                                break;
                            }
                        }
                    } else if (j == restMeasList.size() - 1
                            && srcEndFlg == 0) {
                        // 前行一致した計測内容CDが復旧の計測内容CDと一致しなかった場合

                        for (int k = 0; k < genMeasList.size(); k++) {

                            // リストから発生計測値情報を取得
                            genMeasValInfo = (ConfirmAlarmDetailMeasValInfo)genMeasList.get(k);
                            if (tempKeisokuCd == genMeasValInfo.getKeisokuCd()) {

                                // 検索終了
                                srcEndFlg = 1;
                                // 一時格納用計測内容CDのクリア
                                tempKeisokuCd = 0;

                                // 計測値名称
                                info.setKeisokuNm(genMeasValInfo.getXmlKeisokuNm());
                                info.setGenKeisoku(genMeasValInfo.getXmlKeisoku());

                                // 設定した計測値情報をリストから削除
                                genMeasList.remove(j);
                                break;
                            }

                            if (k == genMeasList.size() - 1
                                    && srcEndFlg == 0) {
                                // 前行の計測内容CDと一致した計測内容CDが発生、復旧情報になかった場合

                                // 検索終了
                                srcEndFlg = 2;
                                // 一時格納用計測内容CDのクリア
                                tempKeisokuCd = 0;
                            }
                        }
                    }
                }

                if (srcEndFlg == 2) {
                    // 前行の計測内容CDが検索出来なかった場合

                    // リストから1件発生計測値情報を取得
                    genMeasValInfo = (ConfirmAlarmDetailMeasValInfo)genMeasList.get(0);
                    for (int j = 0; j < restMeasList.size(); j++) {

                        // 復旧計測値情報を取得
                        restMeasValInfo = (ConfirmAlarmDetailMeasValInfo)restMeasList.get(j);
                        if (genMeasValInfo.getKeisokuCd() == restMeasValInfo.getKeisokuCd()) {
                            // 発生の計測内容CDと復旧の計測内容CDが一致した場合

                            // 計測内容CDを一時格納用変数に設定
                            tempKeisokuCd = genMeasValInfo.getKeisokuCd();

                            // 計測値情報サイズのデクリメント
                            measInfoSize--;

                            info.setKeisokuNm(restMeasValInfo.getXmlKeisokuNm());
                            info.setGenKeisoku(genMeasValInfo.getXmlKeisoku());
                            info.setRestKeisoku(restMeasValInfo.getXmlKeisoku());

                            // 一致した計測値情報をリストから削除
                            genMeasList.remove(0);
                            restMeasList.remove(j);
                            break;
                        }

                        if (j == restMeasList.size() - 1
                                && genMeasValInfo.getKeisokuCd() != restMeasValInfo.getKeisokuCd()) {
                            // 発生、復旧の計測内容CDが一致しなかった場合

                            // 一時格納用計測内容CDのクリア
                            tempKeisokuCd = 0;

                            info.setKeisokuNm(genMeasValInfo.getXmlKeisokuNm());
                            info.setGenKeisoku(genMeasValInfo.getXmlKeisoku());

                            // 設定した計測値情報をリストから削除
                            genMeasList.remove(0);
                            break;
                        }
                    }
                }
            } else if (genMeasList.size() >= 1
                    && restMeasList.size() < 1) {
                // 発生の計測値情報のみ存在する場合

                // リストから１件発生計測値を取得
                genMeasValInfo = (ConfirmAlarmDetailMeasValInfo)genMeasList.get(0);

                // 一時格納用計測内容CDのクリア
                tempKeisokuCd = 0;

                info.setKeisokuNm(genMeasValInfo.getXmlKeisokuNm());
                info.setGenKeisoku(genMeasValInfo.getXmlKeisoku());

                // 設定した計測値情報をリストから削除
                genMeasList.remove(0);
            } else if (genMeasList.size() < 1 && restMeasList.size() >= 1) {
                // 復旧の計測値情報のみ存在する場合

                // リストから1件復旧計測値取得
                restMeasValInfo = (ConfirmAlarmDetailMeasValInfo)restMeasList.get(0);

                // 一時格納用計測内容CDのクリア
                tempKeisokuCd = 0;

                info.setKeisokuNm(restMeasValInfo.getXmlKeisokuNm());
                info.setRestKeisoku(restMeasValInfo.getXmlKeisoku());

                // 設定した計測値情報をリストから削除
                restMeasList.remove(0);
            }
            ret.add(info);
        }
        return ret;
    }

    /**
     * <p>[概 要] 計測情報から１レコード分の行数を返します。</p>
     * <p>[詳 細] 規定行数より計測情報の行数が多い場合は計測情報の行数を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0136 MA 対応により追加</p>
     * @param measValueList 計測情報
     * @return 1レコード当たりの行数
     */
    private int getRowCnt(List measValueList) {

        int rowNumSize = measValueList.size();

        return rowNumSize <= 5 ? 6 : rowNumSize + 1;
    }

    /**
     * <p>[概 要] 改頁処理のXML情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0136 MA 対応により追加</p>
     * @param sbXml XML
     */
    private void pageBreak(StringBuffer sbXml) {

        sbXml.append("</keiho>");
        sbXml.append("<pagebreak1/>");
        sbXml.append("</page>");
        sbXml.append("<page>");
        setBillTag(sbXml);
        sbXml.append("<keiho>");
        sbXml.append("<keihou_header/>");
        sbXml.append("<keihou_detail>");
    }

    /**
     * <p>[概 要] ビルタグの設定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0136 MA 対応により追加</p>
     * @param sbXml XML
     */
    private void setBillTag(StringBuffer sbXml) {

        sbXml.append("<bil>");
        // エリア
        sbXml.append("<area>");
        sbXml.append(XMLUtil.createCDATASection(textFieldArea.getText()));
        sbXml.append("</area>");
        // 県域
        sbXml.append("<keniki>");
        sbXml.append(XMLUtil.createCDATASection(textFieldPrefecture.getText()));
        sbXml.append("</keniki>");
        // サービスセンタ
        sbXml.append("<sc>");
        sbXml.append(XMLUtil.createCDATASection(textFieldServiceCenter.getText()));
        sbXml.append("</sc>");
        // エンジン設置
        sbXml.append("<eng>");
        sbXml.append(XMLUtil.createCDATASection(textFieldENGEquip.getText()));
        sbXml.append("</eng>");
        // ビル名称
        sbXml.append("<bild>");
        sbXml.append(XMLUtil.createCDATASection(textFieldBil.getText()));
        sbXml.append("</bild>");
        // ビル読み仮名
        sbXml.append("<yomi>");
        sbXml.append(XMLUtil.createCDATASection(textFieldBilKana.getText()));
        sbXml.append("</yomi>");
        // 資産管理会社
        sbXml.append("<sisan>");
        sbXml.append(XMLUtil.createCDATASection(textFieldAsstManageCmpy.getText()));
        sbXml.append("</sisan>");

        // 特定作業中、入局状態
        if (this.getTokuteiOnFlg() == TokuteiOnFlgConstants.FLAG_OFF
            && this.getEnterStat() == 0) {
            // 特定作業中状態、入局状態が共に設定されてない場合

            sbXml.append("<tokutei>");
            sbXml.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
            sbXml.append("</tokutei>");
            sbXml.append("<nyukyoku>");
            sbXml.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
            sbXml.append("</nyukyoku>");
        } else if (this.getTokuteiOnFlg() == TokuteiOnFlgConstants.FLAG_OFF
            && this.getEnterStat() > 0) {
            // 特定作業中状態が設定されていなくてかつ、入局状態が設定されている場合

            sbXml.append("<tokutei>");
            sbXml.append(XMLUtil.createCDATASection(textFieldBilStatEnter.getText()));
            sbXml.append("</tokutei>");
            sbXml.append("<nyukyoku>");
            sbXml.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
            sbXml.append("</nyukyoku>");
        } else if (this.getTokuteiOnFlg() == TokuteiOnFlgConstants.FLAG_ON
            && this.getEnterStat() == 0) {
            // 特定作業中状態が設定されていてかつ、入局状態が設定されていない場合

            sbXml.append("<tokutei>");
            sbXml.append(XMLUtil.createCDATASection(textFieldBilStatSpecifyWork.getText()));
            sbXml.append("</tokutei>");
            sbXml.append("<nyukyoku>");
            sbXml.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
            sbXml.append("</nyukyoku>");
        } else {
            // 特定作業中状態、入局が共に設定されている場合

            sbXml.append("<tokutei>");
            sbXml.append(XMLUtil.createCDATASection(textFieldBilStatEnter.getText()));
            sbXml.append("</tokutei>");
            sbXml.append("<nyukyoku>");
            sbXml.append(XMLUtil.createCDATASection(textFieldBilStatSpecifyWork.getText()));
            sbXml.append("</nyukyoku>");
        }
        sbXml.append("</bil>");
    }

    /**
     * <p>[概 要] 単一階層タグの設定をします。</p>
     * <p>[詳 細] 1レコードが2頁に跨る場合は、2頁以降はタグのみ設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0136 MA 対応により追加</p>
     * @param setFlg 1レコードが複数頁にまたがったときに、2頁以降か判定するフラグ
     * @param sbXml XML
     * @param alarmInfo 警報情報
     */
    private void setSingleTag(
            boolean setFlg,
            StringBuffer sbXml,
            ConfirmAlarmDetailAlarmInfo alarmInfo) {

        if (setFlg) {
            // フロア
            sbXml.append("<floor>");
            sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlFloorNm()));
            sbXml.append("</floor>");
            // RE状態（試験中）
            sbXml.append("<re>");
            sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlResikenFlg()));
            sbXml.append("</re>");
            // 設備名（共有）
            sbXml.append("<kyouyou>");
            sbXml.append(alarmInfo.getXmlSotNm1());
            sbXml.append("</kyouyou>");
            // 号器
            sbXml.append("<gouki>");
            sbXml.append(alarmInfo.getXmlGoki());
            sbXml.append("</gouki>");
            // 設備名称(個別)
            sbXml.append("<kobetu>");
            sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlSotNm2()));
            sbXml.append("</kobetu>");
            // ユニット台数
            sbXml.append("<unit>");
            sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlUnitSu()));
            sbXml.append("</unit>");
            // 資産管理会社名称
            sbXml.append("<kaisya>");
            sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlSSisnkaiNm()));
            sbXml.append("</kaisya>");
            // 資産管理事業所名称
            sbXml.append("<jigyousyo>");
            sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlSisnjgshNm()));
            sbXml.append("</jigyousyo>");
            // 設備状態(試験中)
            sbXml.append("<siken>");
            sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlSikenFlg()));
            sbXml.append("</siken>");
            // 設備状態(対応中)
            sbXml.append("<taiou>");
            sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlTaiocyuFlg()));
            sbXml.append("</taiou>");
            // 設備状態(新設中)
            sbXml.append("<sinsetu>");
            sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlSinsetuFlg()));
            sbXml.append("</sinsetu>");
            // 警報種別名称
            sbXml.append("<syubetu>");
            sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlKeihousbtNm()));
            sbXml.append("</syubetu>");
            // 警報内容名称
            sbXml.append("<naiyou>");
            sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlKeihouNm()));
            sbXml.append("</naiyou>");
            // 対応分類名称
            sbXml.append("<bunnrui>");
            sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlTaioubunruiNm()));
            sbXml.append("</bunnrui>");
            //v2_2-25 追加開始
            // 自動配信対象フラグ
            sbXml.append("<jidouhaisin>");
            sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlJidouHaisinFlg()));
            sbXml.append("</jidouhaisin>");
            //v2_2-25 追加終了
            sbXml.append("<jyouhou><jyouhou_s>日時</jyouhou_s></jyouhou>");
            // 警報発生日時
            sbXml.append("<hassei><hassei_s>");
            sbXml.append(alarmInfo.getXmlAlarmGenDt());
            sbXml.append("</hassei_s></hassei>");
            // 警報復旧日時
            sbXml.append("<fukkyuu><fukkyuu_s>");
            sbXml.append(alarmInfo.getXmlAlarmRestDt());
            sbXml.append("</fukkyuu_s></fukkyuu>");
            // 診断
            sbXml.append("<sindan>");
            sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlShindanG()));
            sbXml.append("</sindan>");
            // 解除情報
            sbXml.append("<kaijyo1>");
            sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlFirstYokukaiNm()));
            sbXml.append("</kaijyo1>");
            sbXml.append("<kaijyo2>");
            sbXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlSecondYokukaiNm()));
            sbXml.append("</kaijyo2>");

        } else {
            // フロア
            sbXml.append("<floor/>");
            // RE状態（試験中）
            sbXml.append("<re/>");
            // 設備名（共有）
            sbXml.append("<kyouyou/>");
            // 号器
            sbXml.append("<gouki/>");
            // 設備名称(個別)
            sbXml.append("<kobetu/>");
            // ユニット台数
            sbXml.append("<unit/>");
            // 資産管理会社名称
            sbXml.append("<kaisya/>");
            // 資産管理事業所名称
            sbXml.append("<jigyousyo/>");
            // 設備状態(試験中)
            sbXml.append("<siken/>");
            // 設備状態(対応中)
            sbXml.append("<taiou/>");
            // 設備状態(新設中)
            sbXml.append("<sinsetu/>");
            // 警報種別名称
            sbXml.append("<syubetu/>");
            // 警報内容名称
            sbXml.append("<naiyou/>");
            // 対応分類名称
            sbXml.append("<bunnrui/>");
            // 自動配信対象フラグ
            //v2_2-25 追加行
            sbXml.append("<jidouhaisin/>");
            // 診断
            sbXml.append("<sindan>");
            sbXml.append(XMLUtil.createCDATASection(FULLSPACE));
            sbXml.append("</sindan>");
            // 解除情報
            sbXml.append("<kaijyo1>");
            sbXml.append(XMLUtil.createCDATASection(FULLSPACE));
            sbXml.append("</kaijyo1>");
            sbXml.append("<kaijyo2/>");
        }
    }

    /**
     * <p>[概 要] 計測情報をXMLタグ情報に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] １頁に収まるレコード情報のみ設定します。</p>
     * <p>[履 歴] CWK2-0136 MA 対応により追加</p>
     * @param strXml XML
     * @param measValueList 計測値情報
     * @param measValueListCount 計測情報件数
     * @param holdCnt 頁跨りが生じたときのループ開始位置
     * @param breakCount 改ページ行数
     * @return 頁跨りが生じたときのループ開始位置
     */
    private int setMultiTagOver(StringBuffer strXml,
            List measValueList,
            int measValueListCount,
            int holdCnt,
            int breakCount) {

        // 件数カウント
        int rowNumSize = 0;

        // 繰り返し分の文字列の設定
        if (measValueListCount > 0) {

            for (int i = holdCnt; i < measValueListCount; i++) {

                MeasValueInfo measValueInfo
                        = (MeasValueInfo) measValueList.get(i);

                // 計測内容
                strXml.append("<jyouhou><jyouhou_s>");
                strXml.append(measValueInfo.getKeisokuNm());
                strXml.append("</jyouhou_s></jyouhou>");
                // 発生の計測値
                strXml.append("<hassei><hassei_s>");
                strXml.append(StringUtil.toEmptyString(measValueInfo.getGenKeisoku()));
                strXml.append("</hassei_s></hassei>");
                // 復旧の計測値
                strXml.append("<fukkyuu><fukkyuu_s>");
                strXml.append(StringUtil.toEmptyString(measValueInfo.getRestKeisoku()));
                strXml.append("</fukkyuu_s></fukkyuu>");

                rowNumSize++;

                if (rowNumSize >= breakCount) {
                    holdCnt = i + 1;
                    break;
                }
            }
        }
        return holdCnt;
    }

    /**
     * <p>[概 要] 計測情報をXMLタグ情報に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 1頁に収まるレコード情報のみ設定します。</p>
     * <p>[履 歴] CWK2-0136 MA 対応により追加</p>
     * @param strXml XML
     * @param measValueList 計測値リスト
     * @param measValueListCount 計測情報件数
     */
    private void setMultiTagIn(StringBuffer strXml,
            List measValueList,
            int measValueListCount) {

        // 繰り返し分の文字列の設定
        if (measValueListCount > 0) {

            for (int i = 0; i < measValueListCount; i++) {

                MeasValueInfo measValueInfo
                = (MeasValueInfo) measValueList.get(i);

                // 計測内容
                strXml.append("<jyouhou><jyouhou_s>");
                strXml.append(measValueInfo.getKeisokuNm());
                strXml.append("</jyouhou_s></jyouhou>");
                // 発生の計測値
                strXml.append("<hassei><hassei_s>");
                strXml.append(StringUtil.toEmptyString(measValueInfo.getGenKeisoku()));
                strXml.append("</hassei_s></hassei>");
                // 復旧の計測値
                strXml.append("<fukkyuu><fukkyuu_s>");
                strXml.append(StringUtil.toEmptyString(measValueInfo.getRestKeisoku()));
                strXml.append("</fukkyuu_s></fukkyuu>");
            }
        }
    }

    /**
     * <p>[概 要] CSVに使うLISTを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSVリスト
     */
    private List createCsvList() {

        if (MHH.isDebug()) {
            MHH.debug("createCsvList:Start");
        }

        // 出力するCSVファイル
        List csvListFile = new ArrayList();
        // CSVファイル１行分のリスト
        List csvList    = new ArrayList();

        // 計測値情報保持クラス変数定義(発生情報、復旧情報の両方で使用。)
        ConfirmAlarmDetailMeasValInfo measValInfo = null;
        // 計測値情報(発生情報、復旧情報の両方で使用。)
        StringBuffer measContent  = new StringBuffer();

        // 画面名
        csvList.add(FUNCTION_NAME);
        csvListFile.add(csvList);

        csvList = new ArrayList();
        // ビル詳細項目
        for (int i = 0; i < CSV_BILL_DETAILS.length; i++) {
            csvList.add(CSV_BILL_DETAILS[i]);
        }
        csvListFile.add(csvList);

        // ビル詳細データ
        csvList = new ArrayList();
        // エリア
        csvList.add(textFieldArea.getText());
        // 県域
        csvList.add(textFieldPrefecture.getText());
        // サービスセンタ
        csvList.add(textFieldServiceCenter.getText());
        // ビルランク
        csvList.add(this.getBillRankNm());
        // ビル
        csvList.add(this.getCsvBillNm());
        // ビル読み仮名
        csvList.add(textFieldBilKana.getText());
        // 資産管理会社
        csvList.add(textFieldAsstManageCmpy.getText());
        // ＥＮＧ設置
        csvList.add(textFieldENGEquip.getText());
        // 入局
        csvList.add(this.getCsvEnterStat());
        // 特定作業計画
        csvList.add(this.getSpWork());

        // ビル情報の格納
        csvListFile.add(csvList);

        // 警報詳細項目
        csvList = new ArrayList();
        for (int i = 0; i < CSV_ALARM_DETAILS.length; i++) {
            csvList.add(CSV_ALARM_DETAILS[i]);
        }
        csvListFile.add(csvList);

        // 可視テーブルを取得
        final BaseTable viewTable = getVisibleTable();

        // 警報詳細データリスト
        List csvDataList = viewTable.getSnapShotGroupRowList();

        // 警報詳細データリストから１レコードづつを取得し、リストに設定
        for (int i = 0; i < csvDataList.size(); i++) {
            csvList = new ArrayList();
            ConfirmAlarmDetailRowGroup alarmRowGroup = (ConfirmAlarmDetailRowGroup)csvDataList.get(i);
            ConfirmAlarmDetailAlarmInfo alarmInfo = alarmRowGroup.getAlarmInfo();
            // フロア
            csvList.add(alarmInfo.getCsvFloorNm());
            // ＲＥ状態（試験中）
            csvList.add(alarmInfo.getCsvResikenFlg());
            // 設備名称(共有)
            csvList.add(alarmInfo.getCsvSotNm1());
            // 設備（個別）
            csvList.add(alarmInfo.getCsvSotNm2());
            // 号器
            csvList.add(alarmInfo.getCsvGoki());
            // ユニット台数
            csvList.add(alarmInfo.getCsvUnitSu());
            // 資産管理会社
            csvList.add(alarmInfo.getCsvSSisnkaiNm());
            // 資産管理事務所
            csvList.add(alarmInfo.getCsvSisnjgshNm());
            // 設備状態（試験中）
            csvList.add(alarmInfo.getCsvSikenFlg());
            // 設備状態（対応中）
            csvList.add(alarmInfo.getCsvTaiocyuFlg());
            // 設備状態（新設中）
            csvList.add(alarmInfo.getCsvSinsetuFlg());
            // 警報種別
            csvList.add(alarmInfo.getCsvKeihousbtNm());
            // 警報内容
            csvList.add(alarmInfo.getCsvKeihouNm());
            // 対応分類
            csvList.add(alarmInfo.getCsvTaioubunruiNm());
            // 自動配信対象フラグ
            //v2_2-25 追加行
            csvList.add(alarmInfo.getCsvJidouHaisinFlg());
            // 発生日時
            csvList.add(alarmInfo.getCsvAlarmGenDt());
            // 発生情報
            if (alarmInfo.getGenMeasValInfoList() != null) {

                // 計測値情報文字列格納オブジェクトのクリア
                measContent.setLength(0);
                // 発生の計測値情報のリストサイズ
                int measGenSize = alarmInfo.getGenMeasValInfoList().size();

                // 発生の計測値情報
                for (int j = 0; j < measGenSize; j++) {
                    measValInfo = (ConfirmAlarmDetailMeasValInfo)alarmInfo.getGenMeasValInfoList().get(j);
                    measContent.append(measValInfo.getCsvKeisokuNm());
                    measContent.append(PaddingCharConstants.DOUBLE_COLON_CHAR);
                    measContent.append(measValInfo.getCsvKeisoku());
                    measContent.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
                }
                csvList.add(measContent.toString());
            } else {

                // 計測値情報文字列格納オブジェクトのクリア
                measContent.setLength(0);
                csvList.add(measContent.toString());
            }

            // 復旧日時
            csvList.add(alarmInfo.getCsvAlarmRestDt());
            // 復旧情報
            if (alarmInfo.getRestMeasValInfoList() != null) {

                // 計測値情報文字列格納オブジェクトのクリア
                measContent.setLength(0);
                // 復旧の計測値情報のリストサイズ
                int measRestSize = alarmInfo.getRestMeasValInfoList().size();

                // 復旧の計測情報
                for (int k = 0; k < measRestSize; k++) {
                    measValInfo = (ConfirmAlarmDetailMeasValInfo)alarmInfo.getRestMeasValInfoList().get(k);
                    measContent.append(measValInfo.getCsvKeisokuNm());
                    measContent.append(PaddingCharConstants.DOUBLE_COLON_CHAR);
                    measContent.append(measValInfo.getCsvKeisoku());
                    measContent.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
                }
                csvList.add(measContent.toString());
            } else {

                // 計測値情報文字列格納オブジェクトのクリア
                measContent.setLength(0);
                csvList.add(measContent);
            }

            // 診断
            csvList.add(alarmInfo.getCsvShindanG());
            // 解除情報
            csvList.add(alarmInfo.getCsvYokukaiNm());

            // 警報情報の格納
            csvListFile.add(csvList);
        }

        if (MHH.isDebug()) {
            MHH.debug("createCsvList:Start");
        }

        return csvListFile;
    }

    /**
     * <p>[概 要] カラムヘッダーの全詳細行表示ボタン又は全詳細行非表示ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     * @param hiddenFlag 非表示の場合は true、そうでなければ false
     */
    private void buttonAllHiddenChangedActionPerformed(ActionEvent e, boolean hiddenFlag) {

        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailCL.buttonAllHiddenActionPerformed: Start");
        }

        // 可視テーブルの判別
        final BaseTable viewTable = getVisibleTable();

        // IV-V1-2-1 削除行
        // テーブルデータを取得
        //List tableDataList = viewTable.getSnapShotGroupRowList();

        // IV-V1-2-1 変更行
        // テーブルデータのサイズを取得
        //int maxSize = tableDataList.size();
        int maxSize = viewTable.getBaseTableDataModel().getNumRows();
        
        for (int i = 0; i < maxSize; i++) {

            // 行グループを取得
            IBaseTableRowGroup tableRowGroup = viewTable.getTableRowGroup(i);

            // 取得した行グループの行数を取得
            int rowCount = tableRowGroup.getGroupRowCount();

            // 行グループの行数を判定(4行以上の場合は、詳細行有り)
            if (ConfirmAlarmDetailCL.DISP_ROW_BOUND < rowCount) {

                // 行グループより1番目の行を取得
                IBaseTableRow tablerow = tableRowGroup.getTableRow(0);
                // CW32-0408SI 修正開始
                // 1番目の行に詳細行表示ボタン又は詳細行非表示ボタンがある場合
                //if (!tablerow.getValueAt(4).equals("")) {
                if (!tablerow.getValueAt(SELL_DETAILBUTTONITEM).equals("")) {
                // CW32-0408SI 修正終了
                    // CW32-0408SI 修正開始
                    // 1番目の行より詳細行表示ボタン又は詳細行非表示ボタンを取得
                    //BaseButton button = (BaseButton) tablerow.getValueAt(4);
                    BaseButton button = (BaseButton) tablerow.getValueAt(SELL_DETAILBUTTONITEM);
                    // CW32-0408SI 修正終了
                    // IV-V1-2-1 変更開始
                    // 詳細行表示の場合
                    if (!hiddenFlag) {

                        button.setText("▲");
                        
                        // 展開
                        
                        // 行格納処理呼び出し
                        ((ConfirmAlarmDetailRowGroup)tableRowGroup).rowOpenAction(rowCount, hiddenFlag, viewTable);
                        
                        i += (rowCount - 1);
                        
                    } else {

                        button.setText("▼");
                        
                        // 格納
                        
                        // 行展開処理呼び出し
                        ((ConfirmAlarmDetailRowGroup)tableRowGroup).rowCloseAction(rowCount, hiddenFlag, viewTable);
                        
                        i += (rowCount - 1);

                    }
                    // IV-V1-2-1 変更終了
                }

                // IV-V1-2-1 削除開始
                // データヴューを取得
                //BaseTableDataView dataView = (BaseTableDataView) viewTable.getDataView();
                //int viewRowIndex = dataView.getViewRowIndex(tableRowGroup);
                //if (0 <= viewRowIndex) {

                //    for (int j = ConfirmAlarmDetailCL.DISP_ROW_BOUND; j < rowCount; j++) {

                //        int index = viewRowIndex + j;
                //        // 行グループより行を取得
                //        tablerow = tableRowGroup.getTableRow(j);
                //        // 行の表示フラグを設定
                //        tablerow.setHidden(hiddenFlag);
                //        // 行グループの表示フラグを設定
                //        viewTable.setRowHidden(index, tablerow.isHidden());
                //    }
                //}
                // IV-V1-2-1 削除終了
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailCL.buttonAllHiddenActionPerformed: End");
        }
    }

    /**
     * <p>[概 要] 閉じるボタン押下処理です</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailCL.closeActionPerformed: Start");
        }

        // フレームを破棄
        dispose();

        // 監視画面管理の登録削除
        MonitoringScreenManager.getInstance().removeAlarmListener(FUNCTION_ID);

        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailCL.closeActionPerformed: End");
        }
    }

    /**
     * <p>[概 要] 一括確認ボタン押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void lumpSumConfirmBtnActionPerformed(ActionEvent e) {

        // 一括警報確認処理
        lumpSumConfirmActionPerformed();
    }

    /**
     * <p>[概 要] 確認ボタン押下処理です。</p>
     * <p>[詳 細] ConfirmAlarmDetailRowGroupクラスから各行のインスタンスを受け取り
     *            確認処理を実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroup 行のインスタンス
     */
    void confirmBtnActionPerformed(ConfirmAlarmDetailRowGroup rowGroup) {

        // 可視テーブルの判別
        final BaseTable viewTable = getVisibleTable();
        // 行のインデックスの設定
        // IV-V1-2-1 変更行
        //clickRowIndex = viewTable.getRowIndex(rowGroup);
        clickRowIndex = viewTable.getRowIndexView(rowGroup);
        // 警報確認処理
        confirmActionPerformed(clickRowIndex);
    }

    /**
     * <p>[概 要] 多発警報マスク設定処理確認ダイアログを表示します。</p>
     * <p>[詳 細] コンテキストメニューで「多発警報設定」押下時に呼び出されます。
     *            ダイアログの「はい」ボタンを選択されることにより、多発警報マスク設定処理を開始します。</p>
     * <p>[備 考] 同じパッケージのManyAlarmMaskSetFilterPopupMenuItemCreatorより呼び出されます。</p>
     * @param mouseClicedAlarmInfo 多発警報マスク設定対象の警報情報
     */
    void showMnyAlrmMskSetDialog(ConfirmAlarmDetailAlarmInfo mouseClicedAlarmInfo) {

        // ダイアログ処理種別の設定
        dialogAnswer = DIALOG_MANY_ALARM_MASK;
        // 多発警報マスク設定対象の警報情報を設定
        this.setMaskAlarmInfo(mouseClicedAlarmInfo);
        
        // IV-V1-2-3 変更開始
        // SMJ警報の場合
        if(mouseClicedAlarmInfo.getKeihousbtCd() == KeihouSbtCdConstants.SMJ) {
            // ダイアログを生成
            dialog = MonitoringDialog.createDialog(this,
                                           "多発警報マスク設定",
                                           null,
                                           DialogConstants.BUTTON_KIND_YESNO,
                                           DialogConstants.MESSAGE_KIND_QUESTION,
                                           MANY_ALARM_SMJ_SET_DIALOG);
        // SMJ警報以外の場合
        }else {
            // ダイアログを生成
            dialog = MonitoringDialog.createDialog(this,
                                           "多発警報マスク設定",
                                           null,
                                           DialogConstants.BUTTON_KIND_YESNO,
                                           DialogConstants.MESSAGE_KIND_QUESTION,
                                           MANY_ALARM_SET_DIALOG);
        }
        // IV-V1-2-3 変更終了
        
        // ダイアログを表示
        dialog.showDialog();
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] テーブルの更新処理で表示したエラーダイアログに関しては、
     *            OK ボタン押下または閉じるボタン押下の際に所有者画面を閉じます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {

        if (answer == DialogConstants.YES_OPTION
                && dialogAnswer == DIALOG_MANY_ALARM_MASK) {
            // 「はい」ボタン押下時

            // 多発警報マスク設定処理
            setManyMaskActionPerformed();
            return;
        }

        if (frameEndFlg) {
            // 画面表示フラグが終了設定の場合

            // 画面を閉じる
            // CW22-0184SI 修正開始
            // closeActionPerformed();
            Toolkit.getDefaultToolkit().getSystemEventQueue().postEvent(
                    new WindowEvent(this, WindowEvent.WINDOW_CLOSING));
            // CW22-0184SI 修正終了
        }

        // 上記以外は何もせずリターン
        return;
    }

    /**
     * <p>[概 要] 一括確認処理を実行します。</p>
     * <p>[詳 細] SMJ以外の警報確認を実行します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void lumpSumConfirmActionPerformed() {

        if (MHH.isDebug()) {
            MHH.debug("lumpSumConfirmActionPerformed: Start");
        }

        //メッセージを生成
        ConfirmAlarmBO reqMessage = new ConfirmAlarmBO();

        // ビルIDをCS間パラメータに設定
        reqMessage.setBuildID(this.getBillId());
        // 一括確認ボタン押下日時
        reqMessage.setSysDate(new SimpleDateFormat(DateFormatConstants.DATE_FORMAT)
                                                .format(Calendar.getInstance().getTime()));

        // 画面終了フラグを未終了に設定
        setFrameEndFlg(false);

        // 可視テーブルを取得
        final BaseTable viewTable = getVisibleTable();

        // 警報詳細データリスト
        List tableDataList = viewTable.getSnapShotGroupRowList();

        // 確認対象行データ格納
        ArrayList confirmList = new ArrayList();
        // 行イベント履歴格納ビジネスオブジェクト
        ArrayList confirmEventHistory = new ArrayList();
        for (int i = 0; i < tableDataList.size(); i++) {
            ConfirmAlarmDetailRowGroup alarmRowGroup = ((ConfirmAlarmDetailRowGroup)tableDataList.get(i));
            ConfirmAlarmDetailAlarmInfo alarmInfo = alarmRowGroup.getAlarmInfo();

            // 警報種別CDがSMJ(1)以外のものを処理対象とし、CS間パラメータに設定します。
            if (!KeihoSibtJudge.isSMJ(alarmInfo.getKeihousbtCd())) {

                // 行データ格納ビジネスオブジェクト
                ConfirmAlarmDetailBO detailBO = null;
                MoniterinigEventHistoryBO bo = new MoniterinigEventHistoryBO();
                if (alarmInfo.getGenConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {
                    // 確認画面表示フラグ（発生）を判定

                    // 発生データ格納ビジネスオブジェクト
                    detailBO = new ConfirmAlarmDetailBO();
                    // 発生警報ID（警報キャッシュ更新時に使用）
                    detailBO.setGenId(alarmInfo.getGenId());
                    // 発生警報ID
                    detailBO.setAlarmID(alarmInfo.getGenId());
                    // 発生・復旧フラグ（発生）
                    detailBO.setGenRestFlg(HeHuFlgConstants.GENERATING);
                    // 警報種別名称
                    detailBO.setAlarmKindNM(alarmInfo.getKeihousbtNm());
                    // 監視装置ID
                    detailBO.setSotiId(alarmInfo.getSotiId());
                    // 発行者ブロック支店CD
                    if (ClientCommonInfo.getInstance().getSitenCd() == null) {
                        detailBO.setSitenCd(NullValueConstants.INT_NULL);
                    } else {
                        detailBO.setSitenCd(ClientCommonInfo.getInstance().getSitenCd()[0]);
                    }
                    confirmList.add(detailBO);
                }
                //CW22-0262SI 修正開始
                //if (alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {
                if (alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES
                        && alarmInfo.getRestId() >= FLG_FUKUKYUU) {
                    if (MHH.isDebug()) {
                        MHH.debug("lumpSumConfirmActionPerformed:復旧(自動復旧警報以外)");
                    }
                //CW22-0262SI 修正終了
                    // 確認画面表示フラグ（復旧）を判定

                    // 復旧データ格納ビジネスオブジェクト
                    detailBO = new ConfirmAlarmDetailBO();
                    // 発生警報ID（警報キャッシュ更新時に使用）
                    detailBO.setGenId(alarmInfo.getGenId());
                    // 復旧警報ID
                    detailBO.setAlarmID(alarmInfo.getRestId());
                    // 発生・復旧フラグ（復旧）
                    detailBO.setGenRestFlg(HeHuFlgConstants.RESTORATION);
                    // 警報種別名称
                    detailBO.setAlarmKindNM(alarmInfo.getKeihousbtNm());
                    // 監視装置ID
                    detailBO.setSotiId(alarmInfo.getSotiId());
                    // 発行者ブロック支店CD
                    if (ClientCommonInfo.getInstance().getSitenCd() == null) {
                        detailBO.setSitenCd(NullValueConstants.INT_NULL);
                    } else {
                        detailBO.setSitenCd(ClientCommonInfo.getInstance().getSitenCd()[0]);
                    }
                    confirmList.add(detailBO);
                }

                // イベント履歴情報の格納
                setEventHistoryBO(alarmInfo, bo);
                confirmEventHistory.add(bo);
            }
        }

        // 一括確認するデータ件数が1件以上の場合
        if (confirmList.size() > 0) {

            reqMessage.setDetailList(confirmList);
            reqMessage.setEventList(confirmEventHistory);

            if (MHH.isDebug()) {
                MHH.debug("警報確認要求電文：" + reqMessage.toString());
            }

            // 登録ボタンのイベント処理を非同期で行うスレッド
            // CWK2-0086 SP 修正開始
            //new AlarmConfirmEventThread(this, reqMessage).start();
            new AlarmConfirmEventThread(this, reqMessage, false).start();
            // CWK2-0086 SP 修正終了
        }

        if (MHH.isDebug()) {
            MHH.debug("lumpSumConfirmActionPerformed: End");
        }
    }

    /**
     * <p>[概 要] 警報確認処理を実行します。</p>
     * <p>[詳 細] 対象行の確認処理を実行します。</p>
     * <P>[履 歴] CW22-0184SI バグ修正。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 対象行インデックス
     */
    private void confirmActionPerformed(int index) {

        if (MHH.isDebug()) {
            MHH.debug("confirmActionPerformed:Start");
        }

        //メッセージを生成
        ConfirmAlarmBO reqMessage = new ConfirmAlarmBO();

        if (index < 0) {
            return;
        }
        // ビルIDをCS間パラメータを設定
        reqMessage.setBuildID(this.getBillId());
        // 確認ボタン押下日時
        reqMessage.setSysDate(new SimpleDateFormat(DateFormatConstants.DATE_FORMAT)
                                                .format(Calendar.getInstance().getTime()));

        // 画面終了フラグを未終了に設定
        setFrameEndFlg(false);

        // 可視テーブル
        final BaseTable viewTable = getVisibleTable();

        // 選択行の情報を取得
        // IV-V1-2-1 変更行
        //ConfirmAlarmDetailRowGroup alarmRowGroup = (ConfirmAlarmDetailRowGroup)viewTable.getTableRowGroup(index);
        ConfirmAlarmDetailRowGroup alarmRowGroup = (ConfirmAlarmDetailRowGroup)viewTable.getTableRowGroupView(index);
        ConfirmAlarmDetailAlarmInfo alarmInfo = alarmRowGroup.getAlarmInfo();

        // 行データ格納ビジネスオブジェクト
        ArrayList confirmList = new ArrayList();
        // 行イベント履歴格納ビジネスオブジェクト
        ArrayList confirmEventHistory = new ArrayList();
        ConfirmAlarmDetailBO detailBO = null;
        MoniterinigEventHistoryBO bo = new MoniterinigEventHistoryBO();

        if (alarmInfo.getGenConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {
            // 確認画面表示フラグ（発生）を判定

            // 発生データ格納ビジネスオブジェクト
            detailBO = new ConfirmAlarmDetailBO();
            // 発生警報ID（警報キャッシュ更新時に使用）
            detailBO.setGenId(alarmInfo.getGenId());
            // 発生警報ID
            detailBO.setAlarmID(alarmInfo.getGenId());
            // 発生・復旧フラグ（発生）
            detailBO.setGenRestFlg(HeHuFlgConstants.GENERATING);
            // 警報種別名称
            detailBO.setAlarmKindNM(alarmInfo.getKeihousbtNm());
            // 監視装置名称
            detailBO.setSotiId(alarmInfo.getSotiId());
            // 発行者ブロック支店CD
            if (ClientCommonInfo.getInstance().getSitenCd() == null) {
                detailBO.setSitenCd(NullValueConstants.INT_NULL);
            } else {
                detailBO.setSitenCd(ClientCommonInfo.getInstance().getSitenCd()[0]);
            }
            confirmList.add(detailBO);
        }

        //CW22-0184SI 修正開始
        if (alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES
                && alarmInfo.getRestId() >= FLG_FUKUKYUU) {
        //if (alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {
        //CW22-0184SI 修正終了
            // 確認画面表示フラグ（復旧）を判定

            // 復旧データ格納ビジネスオブジェクト
            detailBO = new ConfirmAlarmDetailBO();
            // 発生警報ID（警報キャッシュ更新時に使用）
            detailBO.setGenId(alarmInfo.getGenId());
            // 復旧警報ID
            detailBO.setAlarmID(alarmInfo.getRestId());
            // 発生・復旧フラグ（復旧）
            detailBO.setGenRestFlg(HeHuFlgConstants.RESTORATION);
            // 警報種別名称
            detailBO.setAlarmKindNM(alarmInfo.getKeihousbtNm());
            // 監視装置ID
            detailBO.setSotiId(alarmInfo.getSotiId());
            // 発行者ブロック支店CD
            if (ClientCommonInfo.getInstance().getSitenCd() == null) {
                detailBO.setSitenCd(NullValueConstants.INT_NULL);
            } else {
                detailBO.setSitenCd(ClientCommonInfo.getInstance().getSitenCd()[0]);
            }
            confirmList.add(detailBO);

        }

        // イベント履歴情報の格納
        setEventHistoryBO(alarmInfo, bo);
        confirmEventHistory.add(bo);

        reqMessage.setDetailList(confirmList);
        reqMessage.setEventList(confirmEventHistory);

        //CW22-0184SI 削除開始
        ////v2_2-27 追加開始
        //if (alarmInfo.getRestId() >= FLG_FUKUKYUU
        //        || FLG_FUKUKYUU != alarmInfo.getGenRestDisting()) {
        ////v2_2-27 追加終了
        //CW22-0184SI 削除終了
            if (MHH.isDebug()) {
                MHH.debug("警報確認要求電文：" + reqMessage.toString());
            }
            // 登録ボタンのイベント処理を非同期で行うスレッド
            // CWK2-0086 SP 修正開始
            //new AlarmConfirmEventThread(this, reqMessage).start();
            new AlarmConfirmEventThread(this, reqMessage, true).start();
            // CWK2-0086 SP 修正終了
        //CW22-0184SI 削除開始
        ////v2_2-27 追加開始
        //} else {
        //    // 自動復旧された場合は、選択行をクリアして、電文をそうしんしないです。
        //    new AlarmConfirmAutoRestEventThread(this, reqMessage).start();
        //}
        ////v2_2-27 追加終了
        //CW22-0184SI 削除終了
        if (MHH.isDebug()) {
            MHH.debug("confirmActionPerformed:End");
        }
    }
    
    /**
     * <p>[概 要] 多発警報マスク設定処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setManyMaskActionPerformed() {

        if (MHH.isDebug()) {
            MHH.debug("setManyMaskActionPerformed: Start");
        }

        //メッセージを生成
        ManyAlarmMaskBO reqMessage = new ManyAlarmMaskBO();

        // ビルIDをCS間パラメータを設定
        reqMessage.setBuildID(this.getBillId());
        // 確認ボタン押下日時
        reqMessage.setSysDate(new SimpleDateFormat(DateFormatConstants.DATE_FORMAT)
                                                .format(Calendar.getInstance().getTime()));

        // 画面終了フラグを未終了に設定
        setFrameEndFlg(false);

        // 最新の警報
        ConfirmAlarmDetailAlarmInfo newestAlarmInfo = getTargetAlarmInfo(this.getMaskAlarmInfo());
        // 発生警報ID (同じ警報種別の最新の警報IDを取得し設定する)
        reqMessage.setGenID(newestAlarmInfo.getGenId());
        // 復旧警報ID
        reqMessage.setRestID(newestAlarmInfo.getRestId());
        // 警報内容CD
        reqMessage.setAlarmContentCD(getMaskAlarmInfo().getKeihouCd());
        // 警報内容名称
        reqMessage.setAlarmContentNM(getMaskAlarmInfo().getKeihouNm());
        // 警報種別CD
        reqMessage.setAlarmKindCD(getMaskAlarmInfo().getKeihousbtCd());
        // 警報種別名称
        reqMessage.setKeihousbtNm(getMaskAlarmInfo().getKeihousbtNm());
        // 警報識別CD
        reqMessage.setAlarmJudgeCD(getMaskAlarmInfo().getKeihoSibtCd());
        // 警報識別詳細CD
        reqMessage.setAlarmJudgeDetail(getMaskAlarmInfo().getKeihoSistCd());
        // 監視装置ID
        reqMessage.setMonitorEquipID(getMaskAlarmInfo().getSotiId());
        // 発行者ブロック支店ＣＤ
        if (ClientCommonInfo.getInstance().getSitenCd() == null) {
            reqMessage.setSitenCd(NullValueConstants.INT_NULL);
        } else {
            reqMessage.setSitenCd(ClientCommonInfo.getInstance().getSitenCd()[0]);
        }

        // イベント処理を非同期で行うスレッド
        new ManyAlarmMaskSetEventThread(this, reqMessage).start();

        if (MHH.isDebug()) {
            MHH.debug("setManyMaskActionPerformed: End");
        }
    }

    /**
     * <p>[概 要] イベント履歴登録を行うための値を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 確認対象行データ
     * @param bo 操作履歴登録パラメータ
     */
    private void setEventHistoryBO(ConfirmAlarmDetailAlarmInfo alarmInfo,
            MoniterinigEventHistoryBO bo) {

        // イベント内容を設定
        bo.setEventNaiyo(CONFIRMALARMDETAILCL_EVENT_MESSAGE);
        // 項番IDを設定
        bo.setItemNumId(MoniterinigEventHistoryBO.ITEMNUMID_SELECT);
        // ブロック支店CDを設定
        bo.setSitenCd(this.getBlockBranchCd());
        // 県域支店CDを設定
        bo.setEigyoCd(this.getKenikiBranchCd());
        // サービスセンタCDを設定
        bo.setScCd(this.getScCd());
        // ビルIDを設定
        bo.setBillId(this.getBillId());
        // ビル名称
        bo.setBillTaNm(this.getBillNm());
        // 資産管理会社CD(ビル)
        bo.setSisnkaiBiCd(this.getKSisnkaiCd());
        // CWK2-0107 PT2 修正開始
        // 資産管理会社CD(装置・混在)
        bo.setSisnkaiSotaCd(alarmInfo.getSSisnkaiCd());
        // 資産管理会社名称(混在)
        //bo.setSisnkaiTaNm(this.getKSisnkaiNm());
        bo.setSisnkaiTaNm(alarmInfo.getSSisnkaiNm());
        // 資産管理事業所CD
        bo.setSisnjgshCd(alarmInfo.getSisnjgshCd());
        // CWK2-0107 PT2 修正終了
        // 設置フロアCD
        bo.setFloorCd(alarmInfo.getFloorCd());
        // 設置フロア名称
        bo.setFloorNm(alarmInfo.getFloorNm());
        // 監視装置IDを設定
        bo.setSotiId(alarmInfo.getSotiId());
        // 警報種別名称
        bo.setKeihousbtNm(alarmInfo.getKeihousbtNm());
        // 警報内容名称
        bo.setKeihouNm(alarmInfo.getKeihouNm());
        // 対応分類名称
        bo.setTaioubunruiNm(alarmInfo.getTaioubunruiNm());

    }

    /**
     * <p>[概 要] 多発警報マスク設定対象の警報情報からテーブル上に保持する
     *            最新の同類警報を取得し、その警報の警報情報を返します。</p>
     * <p>[備 考] 多発警報マスク設定処理時に利用されます。</p>
     * @param maskSetAlarmInfo 多発警報マスク設定対象の警報情報
     * @return 発生保持する警報情報
     */
    private ConfirmAlarmDetailAlarmInfo getTargetAlarmInfo(ConfirmAlarmDetailAlarmInfo maskSetAlarmInfo) {

        // 発生保持する警報情報を取得
        GenHoldAlarmCreator creator = new GenHoldAlarmCreator(billId, maskSetAlarmInfo);
        ConfirmAlarmDetailAlarmInfo targetAlarmInfo = creator.getNewestSetsubiStatAlarmInfo(billId);

        // 可視テーブルの判別
        final BaseTable viewTable = getVisibleTable();

        // テーブルからデータを取得
        List rowGroupList = viewTable.getSnapShotGroupRowList();

        boolean isFound = false;

        // 警報キャッシュ上の全てのデータと警報の種類が一致する
        // 最新の警報を特定し、取得する
        for (int i = 0; i < rowGroupList.size(); i++) {

            // テーブルデータから行データを取得
            ConfirmAlarmDetailRowGroup detailRowGroup = (ConfirmAlarmDetailRowGroup)rowGroupList.get(i);
            ConfirmAlarmDetailAlarmInfo alarmInfo = detailRowGroup.getAlarmInfo();

            // 発生保持する警報情報がテーブル上に存在する場合
            if (alarmInfo.getGenId() == targetAlarmInfo.getGenId()) {
                // 最新の警報を設定
                this.setTargetMaskAlarmInfo(alarmInfo);
                isFound = true;
                break;
            }
        }

        // 発生保持する警報情報がテーブル上に存在しない場合はダミーデータを設定
        if (!isFound) {
            this.setTargetMaskAlarmInfo(new ConfirmAlarmDetailAlarmInfo());
        }

        // 最新の警報を返却
        return targetAlarmInfo;
    }

    ///**
    // * <p>[概 要] 警報確認処理結果電文取得情報の表示処理です。</p>
    // * <p>[詳 細] 正常結果の出力が行われます。</p>
    // * <p>[備 考] スレッドから呼ばれます。</p>
    // * <P>[履 歴] CWK2-0086 SP バグ修正により削除
    // * @param csMessage 警報確認処理結果電文
    // */
    //public void executeInfoDisp(ICsMessage csMessage) {
    //
    //    if (MHH.isDebug()) {
    //        MHH.debug("ConfirmAlarmDetailCL.executeInfoDisp: Start");
    //    }
    //
    //    ConfirmAlarmBO confAlmBO = (ConfirmAlarmBO) csMessage;
    //    if (confAlmBO.getProcessResult().equals(ProcessResultConstants.NORMAL)) {
    //
    //        // 可視テーブルの判別
    //        final BaseTable viewTable = getVisibleTable();
    //        // 警報詳細データリスト
    //        List tableDataList = viewTable.getSnapShotGroupRowList();
    //
    //        for (int i = 0; i < confAlmBO.getDetailList().size(); i++) {
    //            // 詳細データを取得
    //            ConfirmAlarmDetailBO detailBO = (ConfirmAlarmDetailBO)confAlmBO.getDetailList().get(i);
    //
    //            for (int j = 0; j < tableDataList.size(); j++) {
    //                ConfirmAlarmDetailRowGroup alarmRowGroup = ((ConfirmAlarmDetailRowGroup)tableDataList.get(j));
    //                ConfirmAlarmDetailAlarmInfo alarmInfo = alarmRowGroup.getAlarmInfo();
    //                // 発生・復旧フラグが"0"(復旧)の場合
    //                if (detailBO.getGenRestFlg() == HeHuFlgConstants.RESTORATION) {
    //                    if (detailBO.getAlarmID() == alarmInfo.getRestId()) {
    //                        // 表示処理
    //                        IBaseTableRowGroup removeTarget = (IBaseTableRowGroup)tableDataList.remove(j);
    //                        viewTable.removeTableRowGroup(removeTarget);
    //                    }
    //                // 警報フラグが"1"(発生)の場合
    //                } else if (detailBO.getGenRestFlg() == HeHuFlgConstants.GENERATING) {
    //                    if (detailBO.getAlarmID() == alarmInfo.getGenId()) {
    //                        // 表示処理
    //                        IBaseTableRowGroup removeTarget = (IBaseTableRowGroup)tableDataList.remove(j);
    //                        viewTable.removeTableRowGroup(removeTarget);
    //                    }
    //                }
    //            }
    //        }
    //
    //        // ボタン非活性判別処理
    //        setEnabledButtons(viewTable);
    //    }
    //
    //    if (MHH.isDebug()) {
    //        MHH.debug("ConfirmAlarmDetailCL.executeInfoDisp: End");
    //    }
    //}

    /**
     * <p>[概 要] 選択行をクリア処理です。</p>
     * <p>[詳 細] 警報確認詳細の確認ボタン押下より、自動復旧された場合の処理。</p>
     * <p>[備 考] スレッドから呼ばれます。</p>
     * <P>[履 歴] v2_2-27 追加。</p>
     * @param alarmBO 現在選択した行の情報
     */
    public void deleteSelectRow(ConfirmAlarmBO alarmBO) {

        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailCL.deleteSelectRow: Start");
        }
            // 可視テーブルの判別
            final BaseTable viewTable = getVisibleTable();
            // 表示されているテーブルよりスナップショットを取得
            List tableDataList = viewTable.getSnapShotGroupRowList();

            for (int i = 0; i < alarmBO.getDetailList().size(); i++) {
                // 警報確認を行った警報をテーブルから削除
                ConfirmAlarmDetailBO detailBO = (ConfirmAlarmDetailBO)alarmBO.getDetailList().get(i);
                // 表示されているテーブル情報リスト件数分処理繰返し
                for (int j = 0; j < tableDataList.size(); j++) {
                    // 行グループ取得
                    ConfirmAlarmDetailRowGroup alarmRowGroup = (ConfirmAlarmDetailRowGroup)tableDataList.get(j);
                    // 行グループに関連付く警報情報取得
                    ConfirmAlarmDetailAlarmInfo alarmInfo = alarmRowGroup.getAlarmInfo();
                    if (detailBO.getGenRestFlg() == alarmInfo.getGenRestDisting()
                            && detailBO.getAlarmID() == alarmInfo.getRestId()) {
                        // 削除処理
                        IBaseTableRowGroup removeTarget = (IBaseTableRowGroup)tableDataList.remove(j);
                        viewTable.removeTableRowGroup(removeTarget);
                    }
                }
            }

            // ボタン非活性判別処理
            setEnabledButtons(viewTable);

        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailCL.deleteSelectRow: End");
        }
    }

    /**
     * <p>[概 要] 警報確認処理結果電文取得情報の表示処理です。</p>
     * <p>[詳 細] 正常結果の出力が行われます。</p>
     * <p>[備 考] スレッドから呼ばれます。</p>
     * <P>[履 歴] CWK2-0086 SP バグ修正により追加
     * @param csMessage 警報確認処理結果電文
     */
    public void executeInfoSingleDisp(ICsMessage csMessage) {

        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailCL.executeInfoSingleDisp: Start");
        }

        ConfirmAlarmBO confAlmBO = (ConfirmAlarmBO) csMessage;
        if (confAlmBO.getProcessResult().equals(ProcessResultConstants.NORMAL)) {

            // 可視テーブルの判別
            final BaseTable viewTable = getVisibleTable();
            // 表示されているテーブルよりスナップショットを取得
            // IV-V1-2-1 変更行
            //List tableDataList = viewTable.getSnapShotGroupRowList();
            List tableDataList = viewTable.getSnapShotGroupRowViewList();

            // 警報確認を行った警報をテーブルから削除
            // 警報確認詳細リスト件数分処理繰返し
            for (int i = 0; i < confAlmBO.getDetailList().size(); i++) {

                // 警報確認詳細データを取得
                ConfirmAlarmDetailBO detailBO = (ConfirmAlarmDetailBO)confAlmBO.getDetailList().get(i);

                // 表示されているテーブル情報リスト件数分処理繰返し
                for (int j = 0; j < tableDataList.size(); j++) {

                    // 行グループ取得
                    ConfirmAlarmDetailRowGroup alarmRowGroup = (ConfirmAlarmDetailRowGroup)tableDataList.get(j);
                    // 行グループに関連付く警報情報取得
                    ConfirmAlarmDetailAlarmInfo alarmInfo = alarmRowGroup.getAlarmInfo();

                    // 発生・復旧フラグが"0"(復旧)の場合
                    if (detailBO.getGenRestFlg() == HeHuFlgConstants.RESTORATION) {
                        if (detailBO.getAlarmID() == alarmInfo.getRestId()) {
                            // 削除処理
                            IBaseTableRowGroup removeTarget = (IBaseTableRowGroup)tableDataList.remove(j);
                            viewTable.removeTableRowGroup(removeTarget);
                        }
                    // 警報フラグが"1"(発生)の場合
                    } else if (detailBO.getGenRestFlg() == HeHuFlgConstants.GENERATING) {
                        // III-V2-2 変更行
                        //if (detailBO.getAlarmID() == alarmInfo.getGenId()) {
                        if (detailBO.getAlarmID() == alarmInfo.getGenId() && alarmInfo.getRestConfirmDispFlg() != ConfirmDispFlgConstants.DISP_YES) {
                            // 削除処理
                            IBaseTableRowGroup removeTarget = (IBaseTableRowGroup)tableDataList.remove(j);
                            viewTable.removeTableRowGroup(removeTarget);
                        }
                    }
                }
            }
            // ボタン非活性判別処理
            setEnabledButtons(viewTable);
        }

        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailCL.executeInfoSingleDisp: End");
        }
    }

    /**
     * <p>[概 要] 警報確認処理結果電文取得情報の表示処理です。</p>
     * <p>[詳 細] 正常結果の出力がダブルバッファリングで行われます。</p>
     * <p>[備 考] スレッドから呼ばれます。</p>
     * <P>[履 歴] CWK2-0086 SP バグ修正により追加
     * @param csMessage 警報確認処理結果電文
     */
    public void executeInfoDoubleDisp(ICsMessage csMessage) {

        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailCL.executeInfoDoubleDisp: Start");
        }

        // 表示されているテーブル
        final BaseTable viewTable;
        // バッファテーブル
        final BaseTable bufferTable;

        // バッファテーブルを不可視に設定
        if (tableAlarmDetail.isVisible()) {
            viewTable = tableAlarmDetail;
            bufferTable = tableBufferAlarmDetail;
        } else {
            viewTable = tableBufferAlarmDetail;
            bufferTable = tableAlarmDetail;
        }

        // 表示されているテーブルよりスナップショットを取得
        // IV-V1-2-1 変更行
        //List tableDataList = viewTable.getSnapShotGroupRowList();
        List tableDataList = viewTable.getSnapShotGroupRowViewList();

        ConfirmAlarmBO confAlmBO = (ConfirmAlarmBO) csMessage;
        if (confAlmBO.getProcessResult().equals(ProcessResultConstants.NORMAL)) {

            // 警報確認を行った警報をテーブルから削除
            // 警報確認詳細リスト件数分処理繰返し
            for (int i = 0; i < confAlmBO.getDetailList().size(); i++) {

                // 警報確認詳細データを取得
                ConfirmAlarmDetailBO detailBO = (ConfirmAlarmDetailBO)confAlmBO.getDetailList().get(i);

                // 表示されているテーブル情報リスト件数分処理繰返し
                for (int j = 0; j < tableDataList.size(); j++) {

                    // 行グループ取得
                    ConfirmAlarmDetailRowGroup alarmRowGroup = (ConfirmAlarmDetailRowGroup)tableDataList.get(j);
                    // 行グループに関連付く警報情報取得
                    ConfirmAlarmDetailAlarmInfo alarmInfo = alarmRowGroup.getAlarmInfo();

                    // 発生・復旧フラグが"0"(復旧)の場合
                    if (detailBO.getGenRestFlg() == HeHuFlgConstants.RESTORATION) {
                        if (detailBO.getAlarmID() == alarmInfo.getRestId()) {
                            // 削除処理
                            tableDataList.remove(j);
                        }
                    // 警報フラグが"1"(発生)の場合
                    } else if (detailBO.getGenRestFlg() == HeHuFlgConstants.GENERATING) {
                        // III-V2-2 変更行
                        //if (detailBO.getAlarmID() == alarmInfo.getGenId()) {
                        if (detailBO.getAlarmID() == alarmInfo.getGenId() && alarmInfo.getRestConfirmDispFlg() != ConfirmDispFlgConstants.DISP_YES) {
                            // 削除処理
                            tableDataList.remove(j);
                        }
                    }
                }
            }
        }

        // バッファテーブルに書き込み
        bufferTable.addTableRowGroups(tableDataList);

        try {
            // 表示処理
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    viewTable.setVisible(false);
                    bufferTable.setVisible(true);
                    // スクロールバーの制御
                    // IV-V1-2-1 削除行
                    //bufferTable.getVertSB().setValue(viewTable.getVertSB().getValue());
                    // ボタン非活性判別処理
                    setEnabledButtons(bufferTable);
                }
            });
        } catch (InterruptedException e) {

            // 対応する必要はありません
        } catch (InvocationTargetException e) {

            // 対応する必要はありません
        }
        // 可視テーブルのカラムヘッダー以外の全行を削除
        viewTable.removeAllData();

        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailCL.executeInfoDoubleDisp: End");
        }
    }

    /**
     * <p>[概 要] 可視テーブルの判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 可視テーブル
     */
    public BaseTable getVisibleTable() {

        // 可視テーブル
        BaseTable visibleTable;

        // 警報確認詳細テーブルが可視の場合
        if (tableAlarmDetail.isVisible()) {
            visibleTable = tableAlarmDetail;
        } else {
            visibleTable = tableBufferAlarmDetail;
        }

        return visibleTable;
    }

    /**
     * <p>[概 要] ヘッダ部のボタン活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param viewTable 表示対象テーブル
     */
    void setEnabledButtons(BaseTable viewTable) {

        if (viewTable == null) {

            // 表示テーブル取得処理
            viewTable = getVisibleTable();
        }
        if (viewTable.getSnapShotGroupRowList().isEmpty()) {
            // 表示対象テーブルの行グループが取得出来ない場合

            // 並べ替えボタン
            getButtonSort().setEnabled(false);
            // 印刷ボタン
            getButtonPrint().setEnabled(false);
            // ファイルボタン
            getButtonOutPut().setEnabled(false);
            // 一括確認ボタン
            getButtonLumpSumConfirm().setEnabled(false);
        } else {
            // 表示対象テーブルの行グループが取得出来る場合

            // 並べ替えボタン
            getButtonSort().setEnabled(true);
            // 印刷ボタン
            getButtonPrint().setEnabled(true);
            // ファイルボタン
            getButtonOutPut().setEnabled(true);
            // 一括確認ボタン
            getButtonLumpSumConfirm().setEnabled(true);
        }
    }

    /**
     * <p>[概 要] 表示対象テーブルに行が表示されていなければ画面を閉じます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void checkWindowClose() {

        if (MHH.isDebug()) {
            MHH.debug("checkWindowClose:Start");
        }

        // 表示テーブル取得処理
        BaseTable viewTable = getVisibleTable();
        // 表示対象テーブルの行グループが取得出来ない場合
        if (viewTable.getSnapShotGroupRowList().isEmpty()) {

            // 閉じるボタン押下処理
            // CW22-0184SI 修正開始
            // closeActionPerformed();
            Toolkit.getDefaultToolkit().getSystemEventQueue().postEvent(
                    new WindowEvent(this, WindowEvent.WINDOW_CLOSING));
            // CW22-0184SI 修正終了
        }

        if (MHH.isDebug()) {
            MHH.debug("checkWindowClose:End");
        }
    }

    /**
     * <p>[概 要] ビルテキストフィールドに表示させるテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param blrankNm ビルランク名称
     * @param billName ビル名称
     * @return ビルテキストフィールドに表示させるテキスト
     */
    private String createBillText(String blrankNm, String billName) {

        StringBuffer billText = new StringBuffer();
        billText.append(nullToQuestion(blrankNm, LEN_BLRANK_NM));
        billText.append(nullToQuestion(billName, LEN_BILL_NM));

        return billText.toString();
    }

    /**
     * <p>[概 要] ＥＮＧ設置テキストフィールドに表示させるテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param engFlag エンジン有無フラグ
     * @return ＥＮＧ設置テキストフィールドに表示させるテキスト
     */
    private String createEngText(int engFlag) {

        String engText = null;

        switch(engFlag) {
        case EngineFlgConstants.NONE:
            engText = "無";
            break;
        case EngineFlgConstants.EXIST:
            engText = "有";
            break;
        case EngineFlgConstants.EXIST_COMMON:
            engText = "有（共有）";
            break;
        case EngineFlgConstants.NONE_COMMON:
            engText = "無（共有）";
            break;
        default:
            engText = "";
            break;
        }
        return engText;
    }

    /**
     * <p>[概 要] 文字列がnullの場合、桁数分の「？」に変換します。
     *            文字列の後方にスペースが含まれている場合、空白を削除した文字列に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 入力値
     * @param length 文字列長
     * @return 変換後文字列
     */
    private String nullToQuestion(String value, int length) {

        return StringUtil.rtrim(TextHelper.nullToQuestion(value, length));
    }

    /**
     * <p>[概 要] 文字列がnullの場合、「－」に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 入力値
     * @return 変換後文字列
     */
    private String nullToHyphen(String value) {

        if (value == null) {
            return PaddingCharConstants.DOUBLE_HYPHEN;
        }
        return value;
    }

    /**
     * <p>[概 要] エラーダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     */
    private void showErrorDialog(String messageId) {

        // エラーダイアログを表示
        dialog = MonitoringDialog.createDialog(this,
                                               FUNCTION_NAME,
                                               null,
                                               DialogConstants.BUTTON_KIND_OK,
                                               DialogConstants.MESSAGE_KIND_ERROR,
                                               messageId);

        // エラーダイアログを表示
        dialog.showDialog();
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @param exception 例外
     */
    private void writeFatalErroLog(String messageId, Exception exception) {

        // システム異常ログを出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setException(exception);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 計測内容と計測値を格納する内部クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[履 歴] CWK2-0136 MA 対応により追加。</p>
     * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision$</p>
     * @author 2006/10/13 原口 雅則 初版
     */
    private final class MeasValueInfo {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id$";

        /**
         * 計測内容名称です。
         */
        private String keisokuNm;

        /**
         * 発生の計測情報です。
         */
        private String genKeisoku;

        /**
         * 復旧の計測情報です。
         */
        private String restKeisoku;

        /**
         * <p>[概 要] 計測内容を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 計測内容
         */
        public String getKeisokuNm() {
            return keisokuNm;
        }

        /**
         * <p>[概 要] 計測内容を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeisokuNm 計測内容
         */
        public void setKeisokuNm(String newKeisokuNm) {
            keisokuNm = newKeisokuNm;
        }

        /**
         * <p>[概 要] 発生の計測値を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 発生の計測値
         */
        public String getGenKeisoku() {
            return genKeisoku;
        }

        /**
         * <p>[概 要] 発生の計測値を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newGenKeisoku 発生の計測値
         */
        public void setGenKeisoku(String newGenKeisoku) {
            genKeisoku = newGenKeisoku;
        }

        /**
         * <p>[概 要] 復旧の計測値を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 復旧の計測値
         */
        public String getRestKeisoku() {
            return restKeisoku;
        }

        /**
         * <p>[概 要] 復旧の計測値を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newRestKeisoku 復旧の計測値
         */
        public void setRestKeisoku(String newRestKeisoku) {
            restKeisoku = newRestKeisoku;
        }

        /**
         * <p>[概 要] オブジェクトの文字列表現を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return このオブジェクトの文字列表現
         */
        public String toString() {

            StringBuffer sb = new StringBuffer();

            // 計測内容
            sb.append("keisokuNm = ");
            sb.append(keisokuNm);
            // 発生の計測値
            sb.append(", genKeisoku = ");
            sb.append(genKeisoku);
            // 復旧の計測値
            sb.append(", restKeisoku = ");
            sb.append(restKeisoku);

            return sb.toString();
        }
    }
}

/*
 * $Log$
 */
