package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.generalequipremotectrl;

// IV-V1-2-1 追加開始
import java.awt.Color;
// IV-V1-2-1 追加終了
import java.awt.Component;
// v3_2-365 追加行
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
// CWK2-0151 SP 追加開始
import java.sql.Timestamp;
// CWK2-0151 SP 追加終了
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Timer;

import javax.swing.BorderFactory;
// IV-V1-2-1 削除行
//import javax.swing.JLabel;
import javax.swing.JScrollBar;
// IV-V1-2-1 追加開始
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
// IV-V1-2-1 追加終了
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
//CWK2-0227PT2 削除開始
//import javax.swing.ToolTipManager;
//CWK2-0227PT2 削除終了
import javax.swing.border.BevelBorder;
// IV-V1-2-1 追加行
import javax.swing.table.TableColumn;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 修正行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFilterPopupMenu;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
// IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
// IV-V1-2-1 削除終了
// IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellRange;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
// IV-V1-2-1 修正開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
// IV-V1-2-1 修正終了
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.CsvHelper;
import jp.co.ntt_f.ops.client.base.util.CsvHelperException;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// v3_2-365 追加行
import jp.co.ntt_f.ops.client.common.constants.ImageIconConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.common.gui.menu.BilInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.BilInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.ComknowRgltInfoCP;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.common.gui.menu.ComknowRgltInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.EquipInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.EquipInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.IBilInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IBilInfoFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.IComknowRgltInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IComknowRgltInfoFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.IEquipInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IEquipInfoFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.IExternalSystemUrlCallBack;
import jp.co.ntt_f.ops.client.common.gui.menu.IWorkPlanListDispCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IWorkPlanListDispFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.WorkPlanListDispCP;
// III-V1-5-10 削除行
//import jp.co.ntt_f.ops.client.common.gui.menu.WorkPlanListDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.util.misc.FileNameMaker;
// v3_2-365 追加行
import jp.co.ntt_f.ops.client.common.util.misc.SpecialtyInfoDispUtil;
import jp.co.ntt_f.ops.client.common.util.misc.SsoBrowserLauncher;
import jp.co.ntt_f.ops.client.operation.base.AbstractOperationFrame;
import jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfodisp.IOpeStatInfoFilterMenuTarget;
import jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoCP;
import jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.IRegIntMeasDispCP;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.IRegIntMeasDispFilterMenuTarget;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispCP;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.remotectrlsetup.RemoteCtrlSetupCL;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCP;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.IContactListFilterMenuTarget;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCP;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.IEventHistoryFilterMenuTarget;
import jp.co.ntt_f.ops.client.support.general.sort.sort.ISortCondInputCallBack;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCL;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCP;
import jp.co.ntt_f.ops.common.constants.EngBatSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuKbnCdConstants;
// v3_1-99 削除行
//import jp.co.ntt_f.ops.common.constants.SouchiCondConstants;
// v3_2-365 追加行
import jp.co.ntt_f.ops.common.constants.TokuiInfoUmConstants;
// III-V1-5-11 追加行
import jp.co.ntt_f.ops.message.cs.common.SsoBrowserGetOpcSbtCdReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.AbstractGeneralEquipRemoteCtrlReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.AlarmHistoryGetStationReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.AlarmHistoryGetStationReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.BillAlarmDispInfo;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.BillEquipRelInfo;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.EngStrgbatUntenTmInfo;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GenDuringAlarmInfo;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipActButtonPushReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipActButtonPushReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlDialogMsgSetter;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlScrEndReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlScrEndReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlScrInitDispReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlScrInitDispReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReplyAlarmHistoryGetParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReplyRegIntMeasResultGetParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReplyRegIntMeasStartParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReplyRemoteCtrlEndParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReplyRemoteCtrlStartParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReplyScrInitInfoGetParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReqGeneralEquipRemoteCtrlParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReqRemoteCtrlEndParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.OpeStatInfoKomoku;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.RegIntMeasGetStationReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.RegIntMeasGetStationReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.RegIntMeasResultInfo;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.SeigyoKomokuInfo;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.StrgbatNmInfo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttf.sso.common.SSOConst;
// IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了

/**
 * <p>[概 要] 一般設備遠隔制御画面クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK21.0.8 WebLogic14.1.2</p>
 * <p>[履 歴] 2005/11/16 CWK2-0101 PT 対応</p>
 * <p>[履 歴] 2006/04/11 CWK2-0012 PT 対応</p>
 * <p>[履 歴] 2006/05/02 CWK2-0230 SI4 対応</p>
 * <p>[履 歴] 2006/05/26 CWK2-0151 SP 対応</p>
 * <p>[履 歴] 2006/06/19 CWK2-0184 PT2 対応</p>
 * <p>[履 歴] 2006/06/27 CWK2-0226 PT2 対応</p>
 * <p>[履 歴] 2006/06/29 CWK2-0227 PT2 対応</p>
 * <p>[履 歴] 2006/07/11 CWK2-0307 PT2 対応</p>
 * <p>[履 歴] 2006/08/19 CWK2-0087 MA 対応</p>
 * <p>[履 歴] 2007/01/30 v2_2-15 変更</p>
 * <p>[履 歴] 2007/03/22 故障管理ID:0000103 対応</p>
 * <p>[履 歴] 2007/11/01 v3_1-99,v3_2-365 変更</p>
 * <p>[履 歴] 2017/05/26 III-V1-5-10 変更</p>
 * <p>[履 歴] 2017/12/06 III-V1-5-11 変更。</p>
 * <p>[履 歴] 2026/03/06 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 伊藤 正顕
 * @author 2006/04/11 伊藤 正顕 CWK2-0012 SP 故障改修
 * @author 2006/05/02 伊藤 正顕 CWK2-0230 SI4 故障改修
 * @author 2006/05/26 梅崎 聡 CWK2-0151 SP 故障対応
 * @author 2006/06/19 伊藤 正顕 CWK2-0184 PT2 故障改修
 * @author 2006/06/27 伊藤 正顕 CWK2-0226 PT2 故障改修
 * @author 2006/06/29 伊藤 正顕 CWK2-0227 PT2 故障改修
 * @author 2006/07/11 伊藤 正顕 CWK2-0307 PT2 故障修正
 * @author 2006/08/19 瀧宮 善正 CWK2-0087 MA 故障対応
 * @author 2007/01/30 服部 俊平 v2_2-15 変更
 * @author 2007/03/22 野崎 啓史 故障管理ID:0000103 故障対応
 * @author 2007/11/01 原口 雅則 v3_1-99,v3_2-365 変更
 * @author 2017/05/26 鈴木 蒼也 III-V1-5-10 変更
 * @author 2017/12/06 陳 ろ III-V1-5-11 変更
 * @author 2026/03/06 竹村 昇丸 IV-V1-2-1 変更
 */
public final class GeneralEquipRemoteCtrlCL extends AbstractOperationFrame implements
IContactListFilterMenuTarget, IEventHistoryFilterMenuTarget, ISortCondInputCallBack,
IRegIntMeasDispFilterMenuTarget, IOpeStatInfoFilterMenuTarget, IBilInfoFilterMenuTarget,
IEquipInfoFilterMenuTarget, IWorkPlanListDispFilterMenuTarget, IComknowRgltInfoFilterMenuTarget,
IExternalSystemUrlCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlCL.java,v 1.4 2017/06/06 04:53:02 soya.suzuki Exp $";

    /**
     * 呼び出し元画面（遠隔制御設定画面）です。
     */
    private RemoteCtrlSetupCL parentCL = null;

    // ▽▽▽ 静的フィールド ▽▽▽
    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(GeneralEquipRemoteCtrlCL.class);

    /**
     * ビル警報表示テーブルのカラム数です。
     */
    private static final int BILLKEIHOTABLE_COLUMN_SIZE = 16;

    /**
     * ビル警報表示テーブルの行スパン数です。
     */
    private static final int BILLKEIHOTABLE_ROWSPAN_SIZE = 2;

    /**
     * 遠隔制御装置情報CSV出力ファイル名称です。
     */
    private static final String CSV_REMOTECTRLEQUIP_FILENAME = "一般設備遠隔制御（遠隔制御装置）";

    /**
     * ビル警報表示情報CSV出力ファイル名称です。
     */
    private static final String CSV_BILLALARMDISP_FILENAME = "一般設備遠隔制御（ビル警報表示）";

    /**
     * CSV出力 ビル・設備情報ヘッダーです。
     */
    private static final String[] CSV_BILLEQUIP_HEADER = {"エリア", "県域", "サービスセンタ", "ビルランク", "ビル",
                    "ビル読み仮名", "ビル資産管理会社名称", "設備群", "フロア", "設備資産管理会社", "設備名（共有）",
                    //CWK2-0226PT2 修正開始
                    //"設備名（個別）", "号器", "設備資産管理事業所", "ビル状態（入居）", "マスク情報（警報）"};
                    "設備名（個別）", "号器", "設備資産管理事業所", "ビル状態（入局）", "マスク情報（警報）"};
                    //CWK2-0226PT2 修正終了

    /**
     * CSV出力 遠隔制御装置情報ヘッダーです。
     */
    private static final String[] CSV_REMOTECTRLEQUIP_HEADER = {"警報発生日時", "警報種別", "警報内容", "対応分類",
                    // v3_1-99 変更開始
                    //"共有フラグ", "計測値名称", "計測値", "検出値/設定値", "ENG運転可能時間", "蓄電池放電残時間",
                    "共有フラグ", "計測値名称", "計測値", "検出値/設定値", "ENG運転可能時間", "蓄電池耐用保持時間",
                    // v3_1-99 変更終了
                    "蓄電池名称"};

    /**
     * CSV出力 遠隔制御装置実施前情報ヘッダーです。
     */
    private static final String[] CSV_REMOTECTRLEQUIP_BEFOREACT_HEADER = {"遠隔制御装置実施前"};

    /**
     * CSV出力 遠隔制御装置実施前情報ヘッダーです。
     */
    private static final String[] CSV_REMOTECTRLEQUIP_AFTERACT_HEADER = {"遠隔制御装置実施後"};

    /**
     * CSV出力 ビル警報表示情報ヘッダーです。
     */
    private static final String[] CSV_BILLARARMDISP_HEADER = {"フロア", "設備名（共有）", "設備名（個別）", "号器",
                    "設備資産管理会社", "警報発生日時", "警報内容", "警報種別", "対応分類", "区分", "制御対象"};

    /**
     * システム異常の場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    /**
     * CSV出力エラーの場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String CSVOUT_ERROR_DIALOG = "CZ00112";

    // III-V1-5-11 追加開始
    /**
     * 通信異常の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CONNECT_EXCEPTION = "CZ00103";

    /**
     * 東西OPC識別CDの取得が異常の場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String GET_OPC_ERROR = "CZ00132";

    /**
     * 接続時タイムアウト、通信異常の時にメッセージに付与するパラメータです。
     */
    private static final String[] MESSAGE_PARAM = {"端末", "業務サーバ"};
    // III-V1-5-11 追加終了

    /**
     * 並べ替え条件入力画面に設定する優先されるキーのリスト項目の値です。
     */
    private static final String[][] LIST_ITEM_VALUE = {{"", "00"}, {"警報発生日時", "09"}, {"区分", "15"},
                    {"フロア", "10"}, {"設備", "11"}, {"号器", "12"}, {"警報種別", "13"}, {"警報内容・対応分類", "14"}};

    /**
     * 実行機能ＩＤ（画面ＩＤ）です。
     */
    private static final String FUNCTION_ID = "D010400";

    /**
     * 実行機能名です。
     */
    public static final String FUNCTION_NAME = "一般設備遠隔制御";

    /**
     * イベント種別ＣＤ（初期値）です。
     */
    public static final int EVENTSBTCD_INITVALUE = 0;

    /**
     * イベント種別ＣＤ（画面初期表示）です。
     */
    public static final int EVENTSBTCD_SCRINITDISP = 1;

    /**
     * イベント種別ＣＤ（実行ボタン押下）です。
     */
    public static final int EVENTSBTCD_ACTBUTTONPUSH = 2;

    /**
     * イベント種別ＣＤ（画面表示終了）です。
     */
    public static final int EVENTSBTCD_SCRDISPEND = 3;

    /**
     * イベント種別ＣＤ（定間隔計測取得タイマタスク）です。
     */
    public static final int EVENTSBTCD_REGINTMEAS_TIMERTASK = 4;

    /**
     * イベント種別ＣＤ（ビル警報表示取得タイマタスク）です。
     */
    public static final int EVENTSBTCD_ALARMHISTORY_TIMERTASK = 5;

    /**
     * スレッド排他です。
     */
    private final SingleThreadLock lock = new SingleThreadLock();

    // △△△ 静的フィールド △△△
    // ▽▽▽ フィールド(汎用部品) ▽▽▽
    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * ヘッダーパネルです。
     */
    private BasePanel headerPanel = null;

    /**
     * サブパネル（ビル）です。
     */
    private BasePanel billSubPanel = null;

    /**
     * サブパネル（設備）です。
     */
    private BasePanel setubiSubPanel = null;

    /**
     * エリアラベルです。
     */
    private BaseLabel sitenLbl = null;

    /**
     * 県域ラベルです。
     */
    private BaseLabel eigyoLbl = null;

    /**
     * サービスセンタラベルです。
     */
    private BaseLabel scLbl = null;

    /**
     * ビルラベルです。
     */
    private BaseLabel billLbl = null;

    /**
     * 設備群ラベルです。
     */
    private BaseLabel setubignLbl = null;

    /**
     * フロアラベルです。
     */
    private BaseLabel floorLbl = null;

    /**
     * 資産管理会社ラベルです。
     */
    private BaseLabel sisnkaiLbl = null;

    /**
     * 設備・号器ラベルです。
     */
    private BaseLabel setubiGokiLbl = null;

    /**
     * 資産管理事業所ラベルです。
     */
    private BaseLabel sisnJgshLbl = null;

    /**
     * 遠隔制御項目ラベルです。
     */
    private BaseLabel seigyoKomokuLbl = null;

    /**
     * ビル状態ラベルです。
     */
    private BaseLabel billJotaiLbl = null;

    /**
     * ビル状態１ラベルです。
     */
    private BaseLabel billJotai1Lbl = null;

    /**
     * ビル状態２ラベルです。
     */
    private BaseLabel billJotai2Lbl = null;

    /**
     * ビル警報表示ラベルです。
     */
    private BaseLabel billKeihoLbl = null;

    /**
     * エリアテキストフィールドです。
     */
    private BaseTextField sitenTxtFld = null;

    /**
     * 県域テキストフィールドです。
     */
    private BaseTextField eigyoTxtFld = null;

    /**
     * サービスセンタテキストフィールドです。
     */
    private BaseTextField scTxtFld = null;

    /**
     * ビルテキストフィールドです。
     */
    private BaseTextField billTxtFld = null;

    /**
     * 設備群テキストフィールドです。
     */
    private BaseTextField setubignTxtFld = null;

    /**
     * フロアテキストフィールドです。
     */
    private BaseTextField floorTxtFld = null;

    /**
     * 資産管理会社テキストフィールドです。
     */
    private BaseTextField sisnkaiTxtFld = null;

    /**
     * 設備・号器テキストフィールドです。
     */
    private BaseTextField setubiGokiTxtFld = null;

    /**
     * 資産管理事業所テキストフィールドです。
     */
    private BaseTextField sisnJgshTxtFld = null;

    /**
     * メッセージテキストフィールドです。
     */
    private BaseLabel messageTxtFld = null;

    /**
     * ステータスバーに表示されているメッセージの設定処理区分です。
     */
    private int textFieldMessageKbn = 0;

    /**
     * 遠隔制御項目コンボボックスです。
     */
    private BaseComboBox seigyoKomokuCmbbx = null;

    /**
     * 並び替えボタンです。
     */
    private BaseButton rowChangeBtn = null;

    /**
     * ファイル出力ボタンです。
     */
    private BaseButton fileOutputBtn = null;

    /**
     * 一時停止ボタンです。
     */
    private BaseButton oneStopBtn = null;

    /**
     * 実行ボタンです。
     */
    private BaseButton executeBtn = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeBtn = null;

    /**
     * メッセージ表示ダイアログです。
     */
    private GeneralEquipRemoteCtrlDialog dialog = null;

    // IV-V1-2-1 追加開始
    /**
     * ビル警報表示テーブルヘッダです。
     */
    private SeigyoEquipExecuteMultiScrollTable billKeihoTableHeader = null;
    // IV-V1-2-1 追加終了

    /**
     * ビル警報表示テーブルです。
     */
    private BaseTable billKeihoTable1 = null;

    /**
     * ビル警報表示テーブル(ダブルバッファリング用)です。
     */
    private BaseTable billKeihoTable2 = null;

    /**
     * 並べ替え条件入力画面です。
     */
    private SortCondInputCL sortCondInputCL = null;

    // v3_2-365 追加開始
    /**
     * ビル特異情報有りマークを表示するためのラベルです。
     */
    private BaseLabel labelBillTokui = null;

    /**
     * 設備特異情報有りマークを表示するためのラベルです。
     */
    private BaseLabel labelSotiTokui = null;

    /**
     * ビル特異情報有りマークを表示するラベル名です。
     */
    private static final String LABEL_NAME_BILL = "LabelBillTokui";

    /**
     * 設備特異情報有りマークを表示するラベル名です。
     */
    private static final String LABEL_NAME_SOTI = "LabelSotiTokui";
    // v3_2-365 追加終了

    /**
     * 所有者／並べ替え条件入力画面間の遷移パラメータ情報です。
     */
    SortCondInputCP sortCondInputCP = null;

    // △△△ フィールド(汎用部品) △△△
    // ▽▽▽ フィールド(個別部品) ▽▽▽
    // IV-V1-2-1 追加開始
    /**
     * 遠隔制御装置実施前テーブルヘッダです。
     */
    private SeigyoEquipExecuteMultiScrollTable beforeSeigyoEquipExecuteTableHeader = null;
    // IV-V1-2-1 追加終了

    /**
     * 遠隔制御装置実施前テーブルです。
     */
    private SeigyoEquipExecuteMultiScrollTable beforeSeigyoEquipExecuteTable1 = null;

    /**
     * 遠隔制御装置実施前テーブル(ダブルバッファリング用)です。
     */
    private SeigyoEquipExecuteMultiScrollTable beforeSeigyoEquipExecuteTable2 = null;

    /**
     * CSV出力用に遠隔制御装置実施前情報を格納するマップです。
     */
    private HashMap remoteCtrlEquipBeforeActMap = new HashMap();
    
    // IV-V1-2-1 追加開始
    /**
     * 遠隔制御装置実施後テーブルヘッダです。
     */
    private SeigyoEquipExecuteMultiScrollTable afterSeigyoEquipExecuteTableHeader = null;
    // IV-V1-2-1 追加終了

    /**
     * 遠隔制御装置実施後テーブルです。
     */
    private SeigyoEquipExecuteMultiScrollTable afterSeigyoEquipExecuteTable1 = null;

    /**
     * 遠隔制御装置実施後テーブル(ダブルバッファリング用)です。
     */
    private SeigyoEquipExecuteMultiScrollTable afterSeigyoEquipExecuteTable2 = null;

    /**
     * CSV出力用に遠隔制御装置実施後情報を格納するマップです。
     */
    private HashMap remoteCtrlEquipAfterActMap = new HashMap();

    /**
     * 遠隔制御装置実施テーブルのスクロールバーです。
     */
    private JScrollBar seigyoEquipExecuteScrollBar = null;

    // △△△ フィールド(個別部品) △△△
    // ▽▽▽ フィールド(パラメータ、電文) ▽▽▽
    /**
     * 一般設備実行ボタン押下要求電文の生成
     */
    private GeneralEquipActButtonPushReqMsgBO generalEquipActButtonPushReqMsgBO = null;

    /**
     * 一般設備遠隔制御画面終了要求電文の生成
     */
    private GeneralEquipRemoteCtrlScrEndReqMsgBO generalEquipRemoteCtrlScrEndReqMsgBO = null;

    /**
     * 一般設備遠隔制御受取パラメータです。
     */
    private IGeneralEquipRemoteCtrlReceParamCP receParamCP = null;

    /**
     * 遠隔制御開始応答パラメータです。
     */
    private IReplyRemoteCtrlStartParamBO replyRemoteCtrlStartParam = null;

    /**
     * 定間隔計測開始応答パラメータです。
     */
    private IReplyRegIntMeasStartParamBO replyRegIntMeasStartParam = null;

    /**
     * 定間隔計測結果取得応答パラメータです。
     */
    private IReplyRegIntMeasResultGetParamBO replyRegIntMeasResultGetParam = null;

    /**
     * 画面初期情報取得応答パラメータです。
     */
    private IReplyScrInitInfoGetParamBO replyScrInitInfoGetParam = null;

    /**
     * 警報履歴取得応答パラメータです。
     */
    private IReplyAlarmHistoryGetParamBO replyAlarmHistoryGetParam = null;

    /**
     * 遠隔制御終了応答パラメータです。
     */
    private IReplyRemoteCtrlEndParamBO replyRemoteCtrlEndParam = null;

    /**
     * ビル・設備関連情報です。
     */
    private BillEquipRelInfo billEquipRelInfo = null;

    // △△△ フィールド(パラメータ、電文) △△△
    // ▽▽▽ フィールド(タイマー関連情報) ▽▽▽

    /**
     * 定間隔計測取得常駐要求電文です。
     */
    private RegIntMeasGetStationReqMsgBO regIntMeasGetStationReqMsgBO = null;

    /**
     * 定間隔計測取得のタイマーです。
     */
    private Timer regIntMeasGetTimer = null;

    /**
     * 定間隔計測取得のタイマータスクです。
     */
    private GeneralEquipRemoteCtrlTimerTask regIntMeasGetTimerTask = null;

    /**
     * 定間隔計測取得のタイマー間隔です。
     */
    private int regIntMeasGetTimeInt = 0;

    /**
     * 定間隔計測取得のタイマーフラグです。
     */
    private int regIntMeasGetTimerFlg = GeneralEquipRemoteCtrlTimerTask.GENERALEQUIPREMOTECTRL_TIMERFLG_INIT;

    /**
     * 実行ボタン押下前の定間隔計測取得タイマーフラグです。
     */
    private int regIntMeasGetTimerFlgBeforeActBtnPush =
        GeneralEquipRemoteCtrlTimerTask.GENERALEQUIPREMOTECTRL_TIMERFLG_INIT;

    /**
     * 警報履歴取得常駐要求電文です。
     */
    private AlarmHistoryGetStationReqMsgBO alarmHistoryGetStationReqMsgBO = null;

    /**
     * 警報履歴取得のタイマーです。
     */
    private Timer alarmHistoryGetTimer = null;

    /**
     * 警報履歴取得のタイマータスクです。
     */
    private GeneralEquipRemoteCtrlTimerTask alarmHistoryGetTimerTask = null;

    /**
     * 警報履歴取得のタイマー間隔です。
     */
    private int alarmHistoryGetTimeInt = 0;

    /**
     * 警報履歴取得のタイマーフラグです。
     */
    private int alarmHistoryGetTimerFlg = GeneralEquipRemoteCtrlTimerTask.GENERALEQUIPREMOTECTRL_TIMERFLG_INIT;

    /**
     * 実行ボタン押下前の警報履歴取得タイマーフラグです。
     */
    private int alarmHistoryGetTimerFlgBeforeActBtnPush =
        GeneralEquipRemoteCtrlTimerTask.GENERALEQUIPREMOTECTRL_TIMERFLG_INIT;

    /**
     * 一般設備遠隔制御イベントスレッドです。
     */
    private GeneralEquipRemoteCtrlEventThread eventThrd = null;

    /**
     * 実行ボタン押下フラグです。
     */
    private boolean executeBtnPushFlg = false;

    /**
     * 実行ボタン活性フラグです。
     */
    private boolean executeBtnActFlg = false;

    /**
     * 遠隔制御装置実施テーブルのスクロールバーの位置情報です。
     */
    private int seigyoEquipExecuteScrollBarValue = 0;

    /**
     * 警報表示テーブルのスクロールバーの位置情報です。
     */
    private int billKeihoScrollBarValue = 0;

    // v3_1-99 削除開始
    ///**
    // * 運転時間表示更新タイマーフラグ（エンジン）です。
    // */
    //private int engUntenTmUpdTimerFlg = UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_INIT;
    // v3_1-99 削除終了

    // v3_1-99 削除開始
    ///**
    // * 運転時間表示更新タイマーフラグ（蓄電池）です。
    // */
    //private int battUntenTmUpdTimerFlg = UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_INIT;
    // v3_1-99 削除終了

    // v3_1-99 削除開始
    ///**
    // * 運転時間表示更新のタイマー（エンジン）です。
    // */
    //private Timer engUntenTmUpdTimer = null;
    // v3_1-99 削除終了

    // v3_1-99 削除開始
    //**
    // * 運転時間表示更新のタイマー（蓄電池）です。
    // */
    //private Timer battUntenTmUpdTimer = null;
    // v3_1-99 削除終了

    // v3_1-99 削除開始
    ///**
    // * 運転時間表示更新のタイマータスク（エンジン）です。
    // */
    //private UntenTmUpdTimerTask engUntenTmUpdTimerTask = null;
    // v3_1-99 削除終了

    // v3_1-99 削除開始
    ///**
    // * 運転時間表示更新のタイマータスク（蓄電池）です。
    // */
    //private UntenTmUpdTimerTask battUntenTmUpdTimerTask = null;
    // v3_1-99 削除終了

    // v3_1-99 削除開始
    ///**
    // * CL運転可能時間（エンジン）です。
    // */
    //private long engClientMaintainUntenTm = NullValueConstants.LONG_NULL;
    // v3_1-99 削除終了

    // v3_1-99 削除開始
    ///**
    // * CL運転可能時間（蓄電池）です。
    // */
    //private long battClientMaintainUntenTm = NullValueConstants.LONG_NULL;
    // v3_1-99 削除終了

    // v3_1-99 削除開始
    ///**
    // * CL運転経過計測開始時間（エンジン）です。
    // */
    //private long engUntenStartTm = NullValueConstants.LONG_NULL;
    // v3_1-99 削除終了

    // v3_1-99 削除開始
    ///**
    // * CL運転経過計測開始時間（蓄電池）です。
    // */
    //private long battUntenStartTm = NullValueConstants.LONG_NULL;
    // v3_1-99 削除終了

    // v3_1-99 削除開始
    ///**
    // * CL運転経過計測開始時間（エンジン）です。
    // */
    //private long engUntenPassTm = NullValueConstants.LONG_NULL;
    // v3_1-99 削除終了

    // v3_1-99 削除開始
    ///**
    // * CL運転経過計測開始時間（蓄電池）です。
    // */
    //private long battUntenPassTm = NullValueConstants.LONG_NULL;
    // v3_1-99 削除終了

    //CWK2-0184PT2 追加開始
    /**
     * CL警報ID（エンジン）です。
     */
    private long engClientMaintainKeihoId = NullValueConstants.LONG_NULL;

    /**
     * CL警報ID（蓄電池）です。
     */
    private long battClientMaintainKeihoId = NullValueConstants.LONG_NULL;
    //CWK2-0184PT2 追加終了

    // v3_1-99 削除開始
    ///**
    // * エンジン・蓄電池運転時間更新行インデックスです。
    // */
    //private int engStrgbatUpdateRow = 0;
    // v3_1-99 削除終了

    /**
     * 表示ダイアログメッセージ格納リストです。
     */
    private List dispDialogMsgList = null;

    /**
     * 表示ダイアログ数です。
     */
    private int dispDialogCnt = 0;

    /**
     * 実行ボタン最終押下時刻です。
     */
    private String lastGenDate = null;

    //CWK2-0012SP 追加開始
    /**
     * 要求制限有無フラグです。
     */
    private boolean requestLimitFlg = false;
    //CWK2-0012SP 追加終了

    //CWK2-0087MA 追加開始
    /**
     * 時計情報格納リストです。
     */
    private List dispDialogTimeList = null;
    //CWK2-0087MA 追加終了

    // △△△ フィールド(タイマー関連情報) △△△

    // ▽▽▽ フィールド(画面間パラメータ) ▽▽▽
    /**
     * 定間隔計測画面間パラメータです。
     */
    private RegIntMeasDispCP regIntMeasDispCP = null;

    /**
     * 運転状態画面間パラメータです。
     */
    private OpeStatInfoCP opeStatInfoCP = null;

    /**
     * 連絡・配信画面間パラメータです。
     */
    private ContactListCP contactListCP = null;

    /**
     * イベント履歴画面間パラメータです。
     */
    private EventHistorySrchCP eventHistorySrchCP = null;

    /**
     * ビル情報(他システム)画面間パラメータです。
     */
    private BilInfoCP bilInfoCP = null;

    /**
     * 設備情報(他システム)画面間パラメータです。
     */
    private EquipInfoCP equipInfoCP = null;

    /**
     * 作業計画(他システム)画面間パラメータです。
     */
    private WorkPlanListDispCP workPlanListDispCP = null;

    /**
     * 周知連絡(他システム)画面間パラメータです。
     */
    private ComknowRgltInfoCP comknowRgltInfoCP = null;

    // △△△ フィールド(画面間パラメータ) △△△
    /**
     * 運転状態画面表示フラグです。
     */
    private boolean opeStatInfoDispFlg = false;

    /**
     * 画面IDです。
     */
    private String gamenId = null;

    /**
     * ステータスバー表示メッセージＩＤ(一時エリア)です。
     */
    private String tmpMessageId = "";

    // CWK2-0151 SP 追加開始
    /**
     * 前回取得日時です。
     */
    private Timestamp beforeGetTime = null;
    // CWK2-0151 SP 追加終了
    //CWk2-0227PT2 追加開始
    /**
     * 遠隔制御装置実施リストです。
     */
    private List seigyoEquipExecuteTableList = new ArrayList();
    //CWk2-0227PT2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GeneralEquipRemoteCtrlCL() {

        //IV-V1-2-1 削除行
        //super(false, true, 1000);
        super(false, true, 1000 + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT);
        // 画目の初期処理
        this.initialize();
    }


    /**
     * <p>[概 要] タイトルメッセージを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billNm ビル名称
     * @param sotNm1 監視装置名称(共有)
     * @param sotNm2 監視装置名称(個別)
     * @param goki 号器
     */
    private void setTilteMessage(String billNm, String sotNm1, String sotNm2, int goki) {

        billNm = this.toZenHyphen(billNm);
        sotNm1 = this.toZenHyphen(sotNm1);
        String strGoki = this.toHanHyphen(goki);

        StringBuffer tilteMessage = new StringBuffer();
        tilteMessage.append(FUNCTION_NAME);
        tilteMessage.append(RegIntMeasInfoDisp.SPACE_ZEN);
        tilteMessage.append(StringUtil.rtrim(billNm));
        tilteMessage.append(RegIntMeasInfoDisp.SPACE_ZEN);
        tilteMessage.append(StringUtil.rtrim(sotNm1));
        if (sotNm2 != null) {
            // 監視装置名称(個別)が存在する場合
            tilteMessage.append(RegIntMeasInfoDisp.SPACE_HAN);
            tilteMessage.append(StringUtil.rtrim(sotNm2));
        }
        tilteMessage.append(RegIntMeasInfoDisp.SPACE_HAN);
        tilteMessage.append(strGoki);
        this.setTitle(tilteMessage.toString());
    }


    /**
     * <p>[概 要] String オブジェクトの null を全角ハイフンに変換します。</p>
     * <p>[詳 細] String オブジェクトの内容が null の場合は全角ハイフンを返します。</p>
     * <p>[備 考] null でない場合は String オブジェクトへの参照を返します。</p>
     * @param value 変換対象となる String オブジェクト
     * @return 上記メソッド説明を参照
     */
    private String toZenHyphen(String value) {

        return (value == null) ? RegIntMeasInfoDisp.HYPHEN_ZEN : value;
    }


    /**
     * <p>[概 要] int 型 の 論理的 NULL を半角ハイフンに変換します。</p>
     * <p>[詳 細] int 型 の内容が 論理的 NULL の場合は半角ハイフンを返します。</p>
     * <p>[備 考] 論理的 NULL でない場合は String オブジェクトへの変換値を返します。</p>
     * @param value 変換対象となる String オブジェクト
     * @return 上記メソッド説明を参照
     */
    private String toHanHyphen(int value) {

        return (value == NullValueConstants.INT_NULL) ? RegIntMeasInfoDisp.HYPHEN_HAN : Integer.toString(value);
    }


    /**
     * <p>[概 要] 右クリックのマウスイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e マウスイベント
     */
    private void mouseRightClickActnPerformed(MouseEvent e) {

        BaseFilterPopupMenu contextMenu = new BaseFilterPopupMenu();

        // 定間隔計測のアイテムを設定
        contextMenu.addFilterPopupMenuItemCreator(new RegIntMeasDispFilterPopupMenuItemCreator());

        // 運転状態のアイテムを設定
        contextMenu.addFilterPopupMenuItemCreator(new OpeStatInfoFilterPopupMenuItemCreator());

        // 連絡・配信のアイテムを設定
        //CWK2-0307PT2 修正開始
        //contextMenu.addFilterPopupMenuItemCreator(new ContactListFilterPopupMenuItemCreator());
        //IV-V1-2-1 削除行
        //contextMenu.addFilterPopupMenuItemCreator(new ContactListFilterPopupMenuItemCreator(this));
        //CWK2-0307PT2 修正終了

        // イベント履歴のアイテムを設定
        contextMenu.addFilterPopupMenuItemCreator(new EventHistorySrchFilterPopupMenuItemCreator(this));

        // ビル情報(他システム)のアイテムを設定
        contextMenu.addFilterPopupMenuItemCreator(new BilInfoFilterPopupMenuItemCreator());

        // 設備情報(他システム)のアイテムを設定
        contextMenu.addFilterPopupMenuItemCreator(new EquipInfoFilterPopupMenuItemCreator());

        // 作業計画(他システム)のアイテムを設定
        // III-V1-5-10 削除行
        //contextMenu.addFilterPopupMenuItemCreator(new WorkPlanListDispFilterPopupMenuItemCreator());

        // 周知連絡(他システム)のアイテムを設定
        //IV-V1-2-1 削除行
        //contextMenu.addFilterPopupMenuItemCreator(new ComknowRgltInfoFilterPopupMenuItemCreator());

        // 定間隔計測画面間パラメータの設定
        regIntMeasDispCP = new RegIntMeasDispCP();
        regIntMeasDispCP.setOpssbtCd(receParamCP.getOpssbtCd());
        regIntMeasDispCP.setSitenCd(billEquipRelInfo.getSitenCdKikiBill());
        regIntMeasDispCP.setEigyoCd(billEquipRelInfo.getEigyoCdKikiBill());
        regIntMeasDispCP.setScCd(billEquipRelInfo.getScCdKikiBill());
        regIntMeasDispCP.setBillId(billEquipRelInfo.getBillIdKikiBill());
        regIntMeasDispCP.setSotiId(billEquipRelInfo.getSotiIdSoti());

        // 運転状態画面間パラメータの設定
        opeStatInfoCP = new OpeStatInfoCP();
        opeStatInfoCP.setOpcSbtCd(receParamCP.getOpssbtCd());
        opeStatInfoCP.setSitenCd(billEquipRelInfo.getSitenCdKikiBill());
        opeStatInfoCP.setEigyoCd(billEquipRelInfo.getEigyoCdKikiBill());
        opeStatInfoCP.setScCd(billEquipRelInfo.getScCdKikiBill());
        opeStatInfoCP.setBillId(billEquipRelInfo.getBillIdKikiBill());
        opeStatInfoCP.setSotiId(billEquipRelInfo.getSotiIdSoti());
        // 画面初期情報取得応答パラメータから運転状態情報項目を取得
        OpeStatInfoKomoku[] opeStatInfoKomoku = replyScrInitInfoGetParam.getOpeStatInfoKomoku();
        if (opeStatInfoKomoku == null) {
            opeStatInfoDispFlg = false;
        } else if (opeStatInfoKomoku.length == 1) {
            opeStatInfoCP.setSknkomokuNm(opeStatInfoKomoku[0].getSknkomokuNm());
            opeStatInfoCP.setShoriNo(opeStatInfoKomoku[0].getShoriNo());
            opeStatInfoDispFlg = true;
        } else {
            opeStatInfoDispFlg = true;
        }

        // 連絡・配信画面間パラメータの設定
        //IV-V1-2-1 削除開始
        //contactListCP = new ContactListCP();
        //contactListCP.setOpcSbtCd(receParamCP.getOpssbtCd());
        //contactListCP.setGamenId(FUNCTION_ID);
        //contactListCP.setSitenCd(billEquipRelInfo.getSitenCdKikiBill());
        //contactListCP.setEigyoCd(billEquipRelInfo.getEigyoCdKikiBill());
        //contactListCP.setScCd(billEquipRelInfo.getScCdKikiBill());
        //contactListCP.setBillId(billEquipRelInfo.getBillIdKikiBill());
        //IV-V1-2-1 削除終了

        // イベント履歴画面間パラメータの設定
        eventHistorySrchCP = new EventHistorySrchCP();
        eventHistorySrchCP.setWeOpcFlg(receParamCP.getOpssbtCd());
        eventHistorySrchCP.setSitenCd(billEquipRelInfo.getSitenCdKikiBill());
        eventHistorySrchCP.setEigyoCd(billEquipRelInfo.getEigyoCdKikiBill());
        eventHistorySrchCP.setScCd(billEquipRelInfo.getScCdKikiBill());
        eventHistorySrchCP.setBillId(billEquipRelInfo.getBillIdKikiBill());

        // ビル情報(他システム)画面間パラメータの設定
        bilInfoCP = new BilInfoCP();
        bilInfoCP.setExternalSystemUrlCallBack(this);
        bilInfoCP.setEigyoCd(billEquipRelInfo.getEigyoCdKikiBill());
        bilInfoCP.setBillId(billEquipRelInfo.getBillIdKikiBill());

        // 設備情報(他システム)画面間パラメータの設定
        equipInfoCP = new EquipInfoCP();
        equipInfoCP.setExternalSystemUrlCallBack(this);
        equipInfoCP.setEigyoCd(billEquipRelInfo.getEigyoCdKikiBill());
        equipInfoCP.setBillId(billEquipRelInfo.getBillIdKikiBill());
        equipInfoCP.setSotiId(billEquipRelInfo.getSotiIdSoti());

        // 作業計画(他システム)画面間パラメータの設定
        workPlanListDispCP = new WorkPlanListDispCP();
        workPlanListDispCP.setExternalSystemUrlCallBack(this);
        // システム日付の取得
        Calendar calendar = new GregorianCalendar();
        Date trialtime = new Date();
        calendar.setTime(trialtime);
        int intTodayY = calendar.get(Calendar.YEAR);
        int intTodayM = calendar.get(Calendar.MONTH) + 1;
        int intTodayD = calendar.get(Calendar.DAY_OF_MONTH);
        StringBuffer bf = new StringBuffer();
        bf.append(Integer.toString(intTodayY));
        bf.append(StringUtil.leftPadding(Integer.toString(intTodayM), RegIntMeasInfoDisp.ZERO, 2));
        bf.append(StringUtil.leftPadding(Integer.toString(intTodayD), RegIntMeasInfoDisp.ZERO, 2));
        workPlanListDispCP.setYmd(bf.toString());
        workPlanListDispCP.setBillId(billEquipRelInfo.getBillIdKikiBill());

        // 周知連絡(他システム)画面間パラメータの設定
        //IV-V1-2-1 削除開始
        //comknowRgltInfoCP = new ComknowRgltInfoCP();
        //comknowRgltInfoCP.setExternalSystemUrlCallBack(this);
        //comknowRgltInfoCP.setEigyoCd(billEquipRelInfo.getEigyoCdKikiBill());
        //comknowRgltInfoCP.setBillId(billEquipRelInfo.getBillIdKikiBill());
        //comknowRgltInfoCP.setSotiId(billEquipRelInfo.getSotiIdSoti());
        //IV-V1-2-1 削除終了

        // コンテキストメニューを表示
        contextMenu.show(this, (Component) e.getSource(), e.getX(), e.getY());
    }

    /**
     * <p>[概 要] 左クリックのマウスイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/01 v3_2-365 追加。</p>
     * @param e マウスイベント
     */
    private void mouseLeftClickActionPerformed(MouseEvent e) {

        // マウスカーソル位置のコンポーネントを取得
        Component c = SwingUtilities.getDeepestComponentAt(e.getComponent(), e.getX(), e.getY());

        if (c instanceof BaseLabel) {

            BaseLabel label = (BaseLabel) c;

            // カーソルが変更されていなければ処理しない
            if (label.getCursor().getType() != Cursor.HAND_CURSOR) {
                return;
            }

            // アイコンが設定されていなければ処理しない
            if (label.getIcon() == null) {
                return;
            }

            // ラベル名称を取得
            String name = label.getName();
            // パラメータ生成
            // 要求種別
            String reqKind = null;
            // 東西ＯＰＣ識別
            String opcCd = String.valueOf(receParamCP.getOpssbtCd());
            // 表示対象キー１
            String dispTargetKey = null;

            if (LABEL_NAME_BILL.equals(name)) {
                // ビル特異情報有りマークの場合

                // 要求種別 "1"（ビル）
                reqKind = "1";
                // 表示対象キー１（ビルＩＤ）
                dispTargetKey = billEquipRelInfo.getBillIdKikiBill();

            } else if (LABEL_NAME_SOTI.equals(name)) {
                // 設備特異情報有りマークの場合

                // 要求種別 "2"（監視装置）
                reqKind = "2";
                // 表示対象キー１（監視装置ＩＤ）
                dispTargetKey = billEquipRelInfo.getSotiIdSoti();
            }

            // 特異情報管理機能呼び出し
            SpecialtyInfoDispUtil.specialtyInfoDisp(reqKind, opcCd, dispTargetKey);
        }
    }

    /**
     * <p>[概 要] フォーカスオーダを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setFocusOrder() {

        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        order.addOrderComponent(seigyoKomokuCmbbx);
        order.addOrderComponent(rowChangeBtn);
        order.addOrderComponent(fileOutputBtn);
        order.addOrderComponent(executeBtn);
        order.addOrderComponent(oneStopBtn);
        order.addOrderComponent(closeBtn);
        super.setFocusTraversalPolicy(order);
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メインパネル
     */
    private BasePanel getMainPanel() {

        if (mainPanel == null) {
            // メインパネル
            mainPanel = new BasePanel();
            mainPanel.setLayout(null);
            mainPanel.add(getHeaderPanel(), null);
            mainPanel.add(getJScrollBar(), null);
            //CWK2-0227PT2 修正開始
//          mainPanel.add(getBeforeSeigyoEquipExecuteTable1(), null);
//          mainPanel.add(getBeforeSeigyoEquipExecuteTable2(), null);
//          mainPanel.add(getAfterSeigyoEquipExecuteTable1(), null);
//          mainPanel.add(getAfterSeigyoEquipExecuteTable2(), null);
            //IV-V1-2-1 追加行
            mainPanel.add(getAfterSeigyoEquipExecuteTableHeader(), null);
            mainPanel.add(getAfterSeigyoEquipExecuteTable1(), null);
            mainPanel.add(getAfterSeigyoEquipExecuteTable2(), null);
            //IV-V1-2-1 追加行
            mainPanel.add(getBeforeSeigyoEquipExecuteTableHeader(), null);
            mainPanel.add(getBeforeSeigyoEquipExecuteTable1(), null);
            mainPanel.add(getBeforeSeigyoEquipExecuteTable2(), null);
            //CWK2-0227PT2 修正終了
            mainPanel.add(getBillKeihoLbl(), null);
            //IV-V1-2-1 追加行
            mainPanel.add(getBillKeihoTableHeader(), null);
            mainPanel.add(getBillKeihoTable1(), null);
            mainPanel.add(getBillKeihoTable2(), null);
            mainPanel.add(getCloseBtn(), null);
            mainPanel.add(getMessageTxtFld(), null);

            // コンテントペインコンポーネントリスナーを生成
            GeneralEquipRemoteCtrlComponentAdapter cpca = new GeneralEquipRemoteCtrlComponentAdapter();
            // 描画する領域の高さを設定
            cpca.setViewHeight(669);
            // ヘッダ区画の高さを設定
            cpca.setHeaderHeight(210);
            // リサイズコンポネント区画の最低描画の高さを設定
            cpca.setMinimumResizeHeight(192);
            // コンポーネントを登録
            cpca.addComponent(getJScrollBar(), GeneralEquipRemoteCtrlComponentAdapter.SEIGYOSCROLLBAR);
            cpca.addComponent(getBeforeSeigyoEquipExecuteTable1(),
                            GeneralEquipRemoteCtrlComponentAdapter.BEFORESEIGYOTABLE1);
            cpca.addComponent(getBeforeSeigyoEquipExecuteTable2(),
                            GeneralEquipRemoteCtrlComponentAdapter.BEFORESEIGYOTABLE2);
            cpca.addComponent(getAfterSeigyoEquipExecuteTable1(),
                            GeneralEquipRemoteCtrlComponentAdapter.AFTERSEIGYOTABLE1);
            cpca.addComponent(getAfterSeigyoEquipExecuteTable2(),
                            GeneralEquipRemoteCtrlComponentAdapter.AFTERSEIGYOTABLE2);
            cpca.addComponent(getBillKeihoLbl(), GeneralEquipRemoteCtrlComponentAdapter.BILLKEIHOLBL);
            cpca.addComponent(getBillKeihoTable1(), GeneralEquipRemoteCtrlComponentAdapter.BILLKEIHOTABLE1);
            cpca.addComponent(getBillKeihoTable2(), GeneralEquipRemoteCtrlComponentAdapter.BILLKEIHOTABLE2);
            cpca.addComponent(getCloseBtn(), GeneralEquipRemoteCtrlComponentAdapter.CLOSEBTN);
            cpca.addComponent(getMessageTxtFld(), GeneralEquipRemoteCtrlComponentAdapter.MSGTXTFLD);
            //IV-V1-2-1 追加開始
            cpca.addComponent(getAfterSeigyoEquipExecuteTableHeader(),
                GeneralEquipRemoteCtrlComponentAdapter.AFTERSEIGYOTABLEHEADER);
            cpca.addComponent(getBeforeSeigyoEquipExecuteTableHeader(),
                GeneralEquipRemoteCtrlComponentAdapter.BEFORESEIGYOTABLEHEADER);
            cpca.addComponent(getBillKeihoTableHeader(),GeneralEquipRemoteCtrlComponentAdapter.BILLKEIHOTABLEHEADER);
            //IV-V1-2-1 追加終了
            // コンテントペインコンポーネントリスナーを登録
            mainPanel.addComponentListener(cpca);
        }
        return mainPanel;
    }


    /**
     * <p>[概 要] ヘッダパネルを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ヘッダパネル
     */
    private BasePanel getHeaderPanel() {

        if (headerPanel == null) {
            // ヘッダパネル
            headerPanel = new BasePanel();
            headerPanel.setBounds(0, 0, 1000, 210);
            headerPanel.setLayout(null);
            // サブパネル
            headerPanel.add(getBillSubPanel(), null);
            headerPanel.add(getSetubiSubPanel(), null);
            // ラベル
            headerPanel.add(getSeigyoKomokuLbl(), null);
            headerPanel.add(getBillJotaiLbl(), null);
            headerPanel.add(getBillKeihoLbl(), null);
            // テキストフィールド
            headerPanel.add(getBillJotai1Lbl(), null);
            headerPanel.add(getBillJotai2Lbl(), null);
            // コンボボックス
            headerPanel.add(getSeigyoKomokuCmbbx(), null);
            // ボタン
            headerPanel.add(getRowChangeBtn(), null);
            headerPanel.add(getFileOutputBtn(), null);
            headerPanel.add(getOneStopBtn(), null);
            headerPanel.add(getExecuteBtn(), null);
        }
        return headerPanel;
    }


    /**
     * <p>[概 要] サブパネル（ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return JPanel サブパネル（ビル）
     */
    private BasePanel getBillSubPanel() {

        if (billSubPanel == null) {
            // サブパネル（ビル）
            billSubPanel = new BasePanel();
            billSubPanel.setBounds(12, 40, 797, 50);
            billSubPanel.setLayout(null);
            billSubPanel.setBorder(new BaseTitledBorder("ビル"));
            // ラベル
            billSubPanel.add(getSitenLbl(), null);
            billSubPanel.add(getEigyoLbl(), null);
            billSubPanel.add(getScLbl(), null);
            billSubPanel.add(getBillLbl(), null);
            // テキストフィールド
            billSubPanel.add(getSitenTxtFld(), null);
            billSubPanel.add(getEigyoTxtFld(), null);
            billSubPanel.add(getScTxtFld(), null);
            billSubPanel.add(getBillTxtFld(), null);

            // v3_2-365 追加開始
            // ビル特異情報有りマーク表示ラベル
            billSubPanel.add(getLabelBillTokui(), null);
            // v3_2-365 追加終了
        }
        return billSubPanel;
    }


    /**
     * <p>[概 要] サブパネル（設備）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return JPanel サブパネル（設備）
     */
    private BasePanel getSetubiSubPanel() {

        if (setubiSubPanel == null) {
            // サブパネル（設備選択）
            setubiSubPanel = new BasePanel();
            // v3_2-365 変更行
            //setubiSubPanel.setBounds(12, 90, 905, 83);
            setubiSubPanel.setBounds(12, 90, 915, 83);
            setubiSubPanel.setLayout(null);
            setubiSubPanel.setBorder(new BaseTitledBorder("設備"));
            // ラベル
            setubiSubPanel.add(getSetubignLbl(), null);
            setubiSubPanel.add(getFloorLbl(), null);
            setubiSubPanel.add(getSisnkaiLbl(), null);
            setubiSubPanel.add(getSetubiGokiLbl(), null);
            setubiSubPanel.add(getSisnJgshLbl(), null);
            // テキストフィールド
            setubiSubPanel.add(getSetubignTxtFld(), null);
            setubiSubPanel.add(getFloorTxtFld(), null);
            setubiSubPanel.add(getSisnkaiTxtFld(), null);
            setubiSubPanel.add(getSetubiGokiTxtFld(), null);
            setubiSubPanel.add(getSisnJgshTxtFld(), null);

            // v3_2-365 追加開始
            // 設備特異情報有りマーク表示ラベル
            setubiSubPanel.add(getLabelSotiTokui(), null);
            // v3_2-365 追加終了

        }
        return setubiSubPanel;
    }


    /**
     * <p>[概 要] ビル・設備関連情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillEquipRelInfo ビル・設備関連情報
     */
    private void setBillEquipRelInfo(BillEquipRelInfo newBillEquipRelInfo) {
        this.billEquipRelInfo = newBillEquipRelInfo;
    }


    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel エリアラベル
     */
    private BaseLabel getSitenLbl() {

        if (sitenLbl == null) {
            sitenLbl = new BaseLabel();
            sitenLbl.setLocation(13, 15);
            sitenLbl.setSize(56, 25);
            sitenLbl.setText("エリア：");
        }
        return sitenLbl;
    }


    /**
     * <p>[概 要] 県域ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel 県域ラベル
     */
    private BaseLabel getEigyoLbl() {

        if (eigyoLbl == null) {
            eigyoLbl = new BaseLabel();
            eigyoLbl.setLocation(155, 15);
            eigyoLbl.setSize(46, 25);
            eigyoLbl.setText("県域：");
        }
        return eigyoLbl;
    }


    /**
     * <p>[概 要] サービスセンタラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel サービスセンタラベル
     */
    private BaseLabel getScLbl() {

        if (scLbl == null) {
            scLbl = new BaseLabel();
            scLbl.setLocation(285, 15);
            scLbl.setSize(109, 25);
            scLbl.setText("サービスセンタ：");
        }
        return scLbl;
    }


    /**
     * <p>[概 要] ビルラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel ビルラベル
     */
    private BaseLabel getBillLbl() {

        if (billLbl == null) {
            billLbl = new BaseLabel();
            billLbl.setLocation(535, 15);
            billLbl.setSize(46, 25);
            billLbl.setText("ビル：");
        }
        return billLbl;
    }


    /**
     * <p>[概 要] 設備群ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel 設備群ラベル
     */
    private BaseLabel getSetubignLbl() {

        if (setubignLbl == null) {
            setubignLbl = new BaseLabel();
            setubignLbl.setLocation(13, 15);
            setubignLbl.setSize(56, 25);
            setubignLbl.setText("設備群：");
        }
        return setubignLbl;
    }


    /**
     * <p>[概 要] フロアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel フロアラベル
     */
    private BaseLabel getFloorLbl() {

        if (floorLbl == null) {
            floorLbl = new BaseLabel();
            floorLbl.setLocation(390, 15);
            floorLbl.setSize(83, 25);
            floorLbl.setText("フロア：");
        }
        return floorLbl;
    }


    /**
     * <p>[概 要] 資産管理会社ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel 資産管理会社ラベル
     */
    private BaseLabel getSisnkaiLbl() {

        if (sisnkaiLbl == null) {
            sisnkaiLbl = new BaseLabel();
            // v3_2-365 変更行
            //sisnkaiLbl.setLocation(537, 15);
            sisnkaiLbl.setLocation(557, 15);
            sisnkaiLbl.setSize(96, 25);
            sisnkaiLbl.setText("資産管理会社：");
        }
        return sisnkaiLbl;
    }


    /**
     * <p>[概 要] 設備・号器ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel 設備・号器ラベル
     */
    private BaseLabel getSetubiGokiLbl() {

        if (setubiGokiLbl == null) {
            setubiGokiLbl = new BaseLabel();
            setubiGokiLbl.setLocation(13, 48);
            setubiGokiLbl.setSize(123, 25);
            setubiGokiLbl.setText("設備・号器：");
        }
        return setubiGokiLbl;
    }


    /**
     * <p>[概 要] 資産管理事業所ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel 資産管理事業所ラベル
     */
    private BaseLabel getSisnJgshLbl() {

        if (sisnJgshLbl == null) {
            sisnJgshLbl = new BaseLabel();
            // v3_2-365 変更行
            //sisnJgshLbl.setLocation(525, 48);
            sisnJgshLbl.setLocation(545, 48);
            sisnJgshLbl.setSize(123, 25);
            sisnJgshLbl.setText("資産管理事業所：");
        }
        return sisnJgshLbl;
    }


    /**
     * <p>[概 要] 遠隔制御項目ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel 遠隔制御項目ラベル
     */
    private BaseLabel getSeigyoKomokuLbl() {

        if (seigyoKomokuLbl == null) {
            seigyoKomokuLbl = new BaseLabel();
            seigyoKomokuLbl.setLocation(22, 178);
            seigyoKomokuLbl.setSize(123, 25);
            seigyoKomokuLbl.setText("遠隔制御項目：");
        }
        return seigyoKomokuLbl;
    }


    /**
     * <p>[概 要] ビル状態ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel ビル状態ラベル
     */
    private BaseLabel getBillJotaiLbl() {

        if (billJotaiLbl == null) {
            billJotaiLbl = new BaseLabel();
            billJotaiLbl.setLocation(645, 178);
            billJotaiLbl.setSize(123, 25);
            billJotaiLbl.setText("ビル状態：");
        }
        return billJotaiLbl;
    }


    /**
     * <p>[概 要] ビル警報表示ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel ビル警報表示ラベル
     */
    private BaseLabel getBillKeihoLbl() {

        if (billKeihoLbl == null) {
            billKeihoLbl = new BaseLabel();
            billKeihoLbl.setLocation(22, 460);
            billKeihoLbl.setSize(123, 25);
            // 最適化サイズを設定
            billKeihoLbl.setPreferredSize(new Dimension(123, 25));
            billKeihoLbl.setText("ビル警報表示");
        }
        return billKeihoLbl;
    }


    /**
     * <p>[概 要] エリアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextField エリアテキストフィールド
     */
    private BaseTextField getSitenTxtFld() {

        if (sitenTxtFld == null) {
            sitenTxtFld = new BaseTextField();
            sitenTxtFld.setLocation(65, 16);
            sitenTxtFld.setSize(75, 25);
            sitenTxtFld.setEditable(false);
            sitenTxtFld.setLimitLen(100, false);
        }
        return sitenTxtFld;
    }


    /**
     * <p>[概 要] 県域テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextField 県域テキストフィールド
     */
    private BaseTextField getEigyoTxtFld() {

        if (eigyoTxtFld == null) {
            eigyoTxtFld = new BaseTextField();
            eigyoTxtFld.setLocation(195, 16);
            eigyoTxtFld.setSize(75, 25);
            eigyoTxtFld.setEditable(false);
            eigyoTxtFld.setLimitLen(100, false);
        }
        return eigyoTxtFld;
    }


    /**
     * <p>[概 要] サービスセンタテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextField サービスセンタテキストフィールド
     */
    private BaseTextField getScTxtFld() {

        if (scTxtFld == null) {
            scTxtFld = new BaseTextField();
            scTxtFld.setLocation(385, 16);
            scTxtFld.setSize(135, 25);
            scTxtFld.setEditable(false);
            scTxtFld.setLimitLen(100, false);
        }
        return scTxtFld;
    }


    /**
     * <p>[概 要] ビルテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextField ビルテキストフィールド
     */
    private BaseTextField getBillTxtFld() {

        if (billTxtFld == null) {
            billTxtFld = new BaseTextField();
            billTxtFld.setLocation(575, 16);
            billTxtFld.setSize(170, 25);
            billTxtFld.setEditable(false);
            billTxtFld.setLimitLen(100, false);
        }
        return billTxtFld;
    }


    /**
     * <p>[概 要] 設備群テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextField 設備群テキストフィールド
     */
    private BaseTextField getSetubignTxtFld() {

        if (setubignTxtFld == null) {
            setubignTxtFld = new BaseTextField();
            setubignTxtFld.setLocation(65, 16);
            setubignTxtFld.setSize(305, 25);
            setubignTxtFld.setEditable(false);
            setubignTxtFld.setLimitLen(100, false);
        }
        return setubignTxtFld;
    }


    /**
     * <p>[概 要] フロアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextField フロアテキストフィールド
     */
    private BaseTextField getFloorTxtFld() {

        if (floorTxtFld == null) {
            floorTxtFld = new BaseTextField();
            floorTxtFld.setLocation(443, 16);
            floorTxtFld.setSize(75, 25);
            floorTxtFld.setEditable(false);
            floorTxtFld.setLimitLen(100, false);
        }
        return floorTxtFld;
    }


    /**
     * <p>[概 要] 資産管理会社テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextField 資産管理会社テキストフィールド
     */
    private BaseTextField getSisnkaiTxtFld() {

        if (sisnkaiTxtFld == null) {
            sisnkaiTxtFld = new BaseTextField();
            // v3_2-365 変更行
            //sisnkaiTxtFld.setLocation(626, 16);
            sisnkaiTxtFld.setLocation(646, 16);
            sisnkaiTxtFld.setSize(255, 25);
            sisnkaiTxtFld.setEditable(false);
            sisnkaiTxtFld.setLimitLen(100, false);
        }
        return sisnkaiTxtFld;
    }


    /**
     * <p>[概 要] 設備・号器テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextField 設備・号器テキストフィールド
     */
    private BaseTextField getSetubiGokiTxtFld() {

        if (setubiGokiTxtFld == null) {
            setubiGokiTxtFld = new BaseTextField();
            setubiGokiTxtFld.setLocation(88, 48);
            setubiGokiTxtFld.setSize(412, 25);
            setubiGokiTxtFld.setEditable(false);
            setubiGokiTxtFld.setLimitLen(100, false);
        }
        return setubiGokiTxtFld;
    }


    /**
     * <p>[概 要] 資産管理事業所テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextField 資産管理事業所テキストフィールド
     */
    private BaseTextField getSisnJgshTxtFld() {

        if (sisnJgshTxtFld == null) {
            sisnJgshTxtFld = new BaseTextField();
            // v3_2-365 変更行
            //sisnJgshTxtFld.setLocation(626, 48);
            sisnJgshTxtFld.setLocation(646, 48);
            sisnJgshTxtFld.setSize(255, 25);
            sisnJgshTxtFld.setEditable(false);
            sisnJgshTxtFld.setLimitLen(100, false);
        }
        return sisnJgshTxtFld;
    }

    /**
     * <p>[概 要] ビル特異情報有りマークを表示するラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/01 v3_2-365 追加。</p>
     * @return ビル特異情報有りマークを表示するラベル
     */
    private BaseLabel getLabelBillTokui() {

        if (labelBillTokui == null) {
            labelBillTokui = new BaseLabel();
            labelBillTokui.setSize(24, 24);
            labelBillTokui.setLocation(755, 16);
            labelBillTokui.setName(LABEL_NAME_BILL);
            // マウスリスナーの登録
            labelBillTokui.addMouseListener(new MouseAdapter() {

                public void mouseClicked(MouseEvent e) {

                    if (e.getButton() == MouseEvent.BUTTON3) {
                        // 右クリックのマウスイベント
                        mouseRightClickActnPerformed(e);
                    } else if (e.getButton() == MouseEvent.BUTTON1) {
                        // 左クリックのマウスイベント
                        mouseLeftClickActionPerformed(e);
                    }
                }

            });
       }
        return labelBillTokui;
    }

    /**
     * <p>[概 要] 設備特異情報有りマークを表示するラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/01 v3_2-365 追加。</p>
     * @return 設備特異情報有りマークを表示するラベル
     */
    private BaseLabel getLabelSotiTokui() {

        if (labelSotiTokui == null) {
            labelSotiTokui = new BaseLabel();
            labelSotiTokui.setSize(24, 24);
            labelSotiTokui.setLocation(510, 48);
            labelSotiTokui.setName(LABEL_NAME_SOTI);
            // マウスリスナーの登録
            labelSotiTokui.addMouseListener(new MouseAdapter() {

                public void mouseClicked(MouseEvent e) {

                    if (e.getButton() == MouseEvent.BUTTON3) {
                        // 右クリックのマウスイベント
                        mouseRightClickActnPerformed(e);
                    } else if (e.getButton() == MouseEvent.BUTTON1) {
                        // 左クリックのマウスイベント
                        mouseLeftClickActionPerformed(e);
                    }
                }

            });
        }
        return labelSotiTokui;
    }

    /**
     * <p>[概 要] ビル状態１ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextField ビル状態１ラベル
     */
    private BaseLabel getBillJotai1Lbl() {

        if (billJotai1Lbl == null) {
            billJotai1Lbl = new BaseLabel();
            billJotai1Lbl.setLocation(710, 178);
            billJotai1Lbl.setSize(102, 25);
            billJotai1Lbl.setOpaque(true);
            billJotai1Lbl.setFont(FontFactory.getDefaultBoldFont());
            billJotai1Lbl.setHorizontalAlignment(SwingConstants.CENTER);
            billJotai1Lbl.setBorder(new BevelBorder(BevelBorder.LOWERED));
            billJotai1Lbl.setText("入局中");

            // 背景色設定
            billJotai1Lbl.setBackground(ScreenColorConstants.BACK_INTO_WORK_OFF);
            // 文字色設定
            billJotai1Lbl.setForeground(ScreenColorConstants.CHAR_INTO_WORK_OFF);
        }
        return billJotai1Lbl;
    }


    /**
     * <p>[概 要] ビル状態２ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextField ビル状態２ラベル
     */
    private BaseLabel getBillJotai2Lbl() {

        if (billJotai2Lbl == null) {
            billJotai2Lbl = new BaseLabel();
            billJotai2Lbl.setLocation(813, 178);
            billJotai2Lbl.setSize(102, 25);
            billJotai2Lbl.setOpaque(true);
            billJotai2Lbl.setFont(FontFactory.getDefaultBoldFont());
            billJotai2Lbl.setHorizontalAlignment(SwingConstants.CENTER);
            billJotai2Lbl.setBorder(new BevelBorder(BevelBorder.LOWERED));
            billJotai2Lbl.setText("警報マスク中");

            // 背景色設定
            billJotai2Lbl.setBackground(ScreenColorConstants.BACK_ALARM_MASK_OFF);
            // 文字色設定
            billJotai2Lbl.setForeground(ScreenColorConstants.CHAR_ALARM_MASK_OFF);
        }
        return billJotai2Lbl;
    }


    /**
     * <p>[概 要] メッセージテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextField メッセージテキストフィールド
     */
    private BaseLabel getMessageTxtFld() {

        if (messageTxtFld == null) {
            messageTxtFld = new BaseLabel();
            messageTxtFld.setLocation(23, 640);
            messageTxtFld.setSize(953, 25);
            // 最適化サイズを設定
            messageTxtFld.setPreferredSize(new Dimension(953, 25));
            messageTxtFld.setText("");
            messageTxtFld.setBorder(BorderFactory.createBevelBorder(BevelBorder.LOWERED));
        }
        return messageTxtFld;
    }


    /**
     * <p>[概 要] 遠隔制御項目コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseComboBox 遠隔制御項目コンボボックス
     */
    private BaseComboBox getSeigyoKomokuCmbbx() {

        if (seigyoKomokuCmbbx == null) {
            seigyoKomokuCmbbx = new BaseComboBox();
            seigyoKomokuCmbbx.setBounds(110, 178, 275, 25);
            seigyoKomokuCmbbx.setEnabled(true);
            seigyoKomokuCmbbx.addItemListener(new ItemListener() {

                public void itemStateChanged(ItemEvent e) {

                    seigyoKomokuCmbbxActnPerformed(e);
                }
            });
        }
        return seigyoKomokuCmbbx;
    }


    /**
     * <p>[概 要] 遠隔制御項目コンボボックスのアイテムイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アイテムイベント
     */
    private void seigyoKomokuCmbbxActnPerformed(ItemEvent e) {

        // アイテム選択時
        if (e.getStateChange() == ItemEvent.SELECTED) {
            // 選択中の遠隔制御項目コンボボックスアイテムを取得
            SeigyoKomokuComboBoxItem selectedItem = (SeigyoKomokuComboBoxItem) seigyoKomokuCmbbx.getSelectedItem();
            // 実行ボタン押下時の遠隔制御項目名称を取得
            String btnPushSeigyoKomokuNm = "";
            if (generalEquipActButtonPushReqMsgBO != null) {
                btnPushSeigyoKomokuNm = generalEquipActButtonPushReqMsgBO.getSeigyoKomoku();
            }
            // 選択中の遠隔制御項目名称を取得
            String selectSeigyoKomokuNm = selectedItem.getSeigyoKomokuNm();

            /*
             * 実行ボタンの活性・非活性制御
             */
            if (selectSeigyoKomokuNm.equals("")
                    || (executeBtnPushFlg && selectSeigyoKomokuNm.equals(btnPushSeigyoKomokuNm))) {
                // 選択項目が空、あるいは前回実行時と同じ選択項目の場合は実行ボタンを非活性化
                executeBtn.setEnabled(false);
            } else {
                // 上記以外は実行ボタン活性化フラグをもとに活性制御
                executeBtn.setEnabled(executeBtnActFlg);
            }

            if (executeBtnPushFlg) {
                // 実行ボタン押下後の場合

                if (!selectSeigyoKomokuNm.equals("") && !selectSeigyoKomokuNm.equals(btnPushSeigyoKomokuNm)) {
                    // 表示に変更があった場合

                    if ((oneStopBtn.getText()).equals("再開")) {
                        // 定間隔計測取得タイマーの開始
                        if (regIntMeasGetTimerFlg
                                        == GeneralEquipRemoteCtrlTimerTask.GENERALEQUIPREMOTECTRL_TIMERFLG_STOP) {
                            regIntMeasGetTimerStart();
                        }
                        // ボタンラベルの塗り替え
                        oneStopBtn.setText("一時停止");
                    }

                    // 警報履歴取得タイマーの停止
                    if (alarmHistoryGetTimerFlg
                                    == GeneralEquipRemoteCtrlTimerTask.GENERALEQUIPREMOTECTRL_TIMERFLG_START) {
                        alarmHistoryGetTimerStop();
                    }
                    // v3_1-99 削除開始
                    //// 運転時間更新タイマー（エンジン）の停止
                    //if (engUntenTmUpdTimerFlg == UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_START) {
                    //    engUntenTmUpdTimerStop(true);
                    //}
                    //// 運転時間更新タイマー（蓄電池）の停止
                    //if (battUntenTmUpdTimerFlg == UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_START) {
                    //    battUntenTmUpdTimerStop(true);
                    //}
                    // v3_1-99 削除終了

                    // ビル警報テーブルのデータ削除
                    getVisibleKeihoTable().removeAllData();
                    // メッセージ表示欄の削除
                    dispMessageTxtFld(null, GeneralEquipRemoteCtrlCL.EVENTSBTCD_INITVALUE);

                    // ボタンの活性制御
                    rowChangeBtn.setEnabled(false); // 並べ替えボタン
                    oneStopBtn.setEnabled(false); // 一時停止ボタン

                    // 実行ボタン押下フラグＯＦＦ
                    executeBtnPushFlg = false;
                    // v3_1-99 削除開始
                    //// 更新タイマーフラグの初期化
                    //engUntenTmUpdTimerFlg = UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_INIT;
                    //battUntenTmUpdTimerFlg = UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_INIT;
                    // v3_1-99 削除終了

                    if (regIntMeasGetTimerFlg == GeneralEquipRemoteCtrlTimerTask.GENERALEQUIPREMOTECTRL_TIMERFLG_INIT) {
                        // 定間隔計測取得タイマーが初期状態

                        // 遠隔制御実施後テーブル情報のクリア
                        this.clearRemoteCtrlEquipTableInfo(getVisibleAfterExeTable(),
                                remoteCtrlEquipAfterActMap);
                        this.getVisibleAfterExeTable().setViewScrollBar(new JScrollBar());

                        // 遠隔制御実施前テーブル行数の取得
                        int beforeTableRowCount = getVisibleBeforeExeTable().getTableRowCount();
                        if (beforeTableRowCount == 0) {
                            // 遠隔制御実施前テーブル行が0行の場合
                            // ファイル出力ボタンの非活性化
                            fileOutputBtn.setEnabled(false);
                        }
                    } else {
                        // 定間隔計測取得タイマーが初期状態以外

                        // テーブル情報のクリア
                        this.clearRemoteCtrlEquipTableInfo(getVisibleBeforeExeTable(),
                                remoteCtrlEquipBeforeActMap);
                        // テーブル情報のクリア
                        this.clearRemoteCtrlEquipTableInfo(getVisibleAfterExeTable(),
                                remoteCtrlEquipAfterActMap);
                        this.getVisibleAfterExeTable().setViewScrollBar(new JScrollBar());
                        // 計測中メッセージの表示
                        String dialogMessage = RegIntMeasInfoDisp.SPACE_ZEN
                                               + RegIntMeasInfoDisp.SPACE_ZEN
                                               + RegIntMeasInfoDisp.SPACE_ZEN
                                               + RegIntMeasInfoDisp.SPACE_ZEN
                                               + RegIntMeasInfoDisp.SPACE_HAN
                           + MessageHandlerUtil.getMessage(GeneralEquipRemoteCtrlDialogMsgSetter.MEASURE_ERROR);
                        //CWK2-0227PT2 修正開始
//                        RegIntMeasInfoDisp.regIntMeasInfoErrDisp(dialogMessage,
//                                getVisibleBeforeExeTable());
                        RegIntMeasInfoDisp.regIntMeasInfoErrDisp(dialogMessage,
                                getVisibleBeforeExeTable(), seigyoEquipExecuteTableList);
                        //CWK2-0227PT2 修正終了

                        // 実行ボタン押下活性フラグの非活性化
                        executeBtnActFlg = false;
                        // 実行ボタンの非活性化
                        executeBtn.setEnabled(false);
                        // ファイル出力ボタンの非活性化
                        fileOutputBtn.setEnabled(false);
                    }
                }
            }
        }
    }


    //IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 遠隔制御装置実施前テーブルヘッダを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御装置実施前テーブル
     */
    private SeigyoEquipExecuteMultiScrollTable getBeforeSeigyoEquipExecuteTableHeader() {

        if (beforeSeigyoEquipExecuteTableHeader == null) {
            // テーブル生成
            BaseTableDataModel model = new BaseTableDataModel();
            // テーブルヘッダー情報
            String[] tableHeader = {"遠隔制御装置実施前"};
            // テーブルヘッダー列幅
            int[] columnWidth = {465};
            beforeSeigyoEquipExecuteTableHeader = new SeigyoEquipExecuteMultiScrollTable(model,columnWidth);
            beforeSeigyoEquipExecuteTableHeader.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            // スクロールバーを非活性に設定
            beforeSeigyoEquipExecuteTableHeader.setVertSBDisplay(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
            // テーブルヘッダー初期化
            BaseTableRow columnHeader = null;
            // セルスタイル初期化
            BaseCellStyle cellStyle = null;
            //セルボーダー
            MyBevelBorder cellBorder = null;
            // テーブルヘッダー生成
            columnHeader = new BaseTableRow(tableHeader.length);
            columnHeader.setHeight(21);

            for (int i = 0; i < tableHeader.length; i++) {
                // テーブルヘッダーに値を設定
                columnHeader.setValueAt(tableHeader[i], i);
                // セルスタイル生成
                cellStyle = new BaseCellStyle();
                // セル編集を不可に設定
                cellStyle.setEditable(false);
                // セルボーダーを設定
                cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, true, true);
                cellStyle.setBorder(cellBorder);
                // セルの水平位置を右側に設定
                cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
                // セルの垂直位置を中央に設定
                cellStyle.setVerticalAlignment(SwingConstants.CENTER);

                // セルスタイルの反映
                columnHeader.setCellStyleAt(cellStyle, i);
            }
            // カラムヘッダをテーブルへ追加
            beforeSeigyoEquipExecuteTableHeader.setColumnHeader(columnHeader);
            beforeSeigyoEquipExecuteTableHeader.setBackground(Color.LIGHT_GRAY);
            beforeSeigyoEquipExecuteTableHeader.setBounds(23, 210, 465, 21);
            // 最適化サイズを設定
            beforeSeigyoEquipExecuteTableHeader.setPreferredSize(new Dimension(465, 21));

        }
        // テーブルの再描画
        beforeSeigyoEquipExecuteTableHeader.repaint();
        beforeSeigyoEquipExecuteTableHeader.setVisible(true);
        return beforeSeigyoEquipExecuteTableHeader;
    }
    //IV-V1-2-1 追加終了

    /**
     * <p>[概 要] 遠隔制御装置実施前テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御装置実施前テーブル
     */
    private SeigyoEquipExecuteMultiScrollTable getBeforeSeigyoEquipExecuteTable1() {

        if (beforeSeigyoEquipExecuteTable1 == null) {
            //IV-V1-2-1 修正開始
            // テーブル生成
            //beforeSeigyoEquipExecuteTable1 = new SeigyoEquipExecuteMultiScrollTable();
            BaseTableDataModel model = new BaseTableDataModel();
            // テーブルヘッダー列幅
            int[] columnWidth = {465};
            beforeSeigyoEquipExecuteTable1 = new SeigyoEquipExecuteMultiScrollTable(model,columnWidth);
            
            // 選択情報の設定
            //beforeSeigyoEquipExecuteTable1.setSelectionPolicy(JCTableEnum.SELECT_NONE);
            beforeSeigyoEquipExecuteTable1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            // スクロールバーを非活性に設定
            //beforeSeigyoEquipExecuteTable1.setVertSBDisplay(JCTableEnum.SCROLLBAR_NEVER);
            beforeSeigyoEquipExecuteTable1.setVertSBDisplay(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
            //IV-V1-2-1 修正終了
            //IV-V1-2-1 削除開始
            // セル情報を設定
            //beforeSeigyoEquipExecuteTable1.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
            // テーブルヘッダー情報
            //String[] tableHeader = {"遠隔制御装置実施前"};
            // テーブルヘッダー列幅
            //int[] columnWidth = {465};

            // テーブルヘッダー初期化
            //BaseTableRow columnHeader = null;
            // セルスタイル初期化
            //IV-V1-2-1 削除終了
            // IV-V1-2-1 削除行
            //BaseCellStyle cellStyle = null;
            //IV-V1-2-1 追加行
            //セルボーダー
            MyBevelBorder cellBorder = null;
            //IV-V1-2-1 削除開始
            // テーブルヘッダー生成
            //columnHeader = new BaseTableRow(tableHeader.length);

            //for (int i = 0; i < tableHeader.length; i++) {
                // テーブルヘッダーに値を設定
                //columnHeader.setValueAt(tableHeader[i], i);
                // セルスタイル生成
                //cellStyle = new BaseCellStyle();
                // セル編集を不可に設定
                //cellStyle.setEditable(false);
                // セルボーダーを設定
                //cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, true, true);
                //cellStyle.setBorder(cellBorder);
                // セルの水平位置を右側に設定
                //cellStyle.setHorizontalAlignment(JLabel.CENTER);
                //cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
                // セルの垂直位置を中央に設定
                //cellStyle.setVerticalAlignment(JLabel.CENTER);
                //cellStyle.setVerticalAlignment(SwingConstants.CENTER);

                // セルスタイルの反映
                //columnHeader.setCellStyleAt(cellStyle, i);
            //}
            // カラムヘッダをテーブルへ追加
            //beforeSeigyoEquipExecuteTable1.setColumnHeader(columnHeader, columnWidth);
            //beforeSeigyoEquipExecuteTable1.setColumnHeader(columnHeader);
            //IV-V1-2-1 削除終了
            //IV-V1-2-1 修正開始
            //beforeSeigyoEquipExecuteTable1.setBounds(23, 210, 485, 249);
            beforeSeigyoEquipExecuteTable1.setBounds(23, 231, 465, 228);
            // 最適化サイズを設定
            //beforeSeigyoEquipExecuteTable1.setPreferredSize(new Dimension(485, 249));
            beforeSeigyoEquipExecuteTable1.setPreferredSize(new Dimension(465, 228));
            //IV-V1-2-1 修正終了

            //CWK2-0227PT2 削除開始
//            // ToolTipManagerに登録
//            ToolTipManager ttm = ToolTipManager.sharedInstance();
//            ttm.registerComponent(beforeSeigyoEquipExecuteTable1);
            //CWK2-0227PT2 削除終了
        }
        // マウスホイールリスナーの登録
        beforeSeigyoEquipExecuteTable1.addMouseWheelListener(new WheelListener());
        // テーブルの再描画
        beforeSeigyoEquipExecuteTable1.repaint();
        beforeSeigyoEquipExecuteTable1.setVisible(true);
        return beforeSeigyoEquipExecuteTable1;
    }

    /**
     * <p>[概 要] 遠隔制御装置実施前テーブル(バッファリング用)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御装置実施前テーブル(バッファリング用)
     */
    private SeigyoEquipExecuteMultiScrollTable getBeforeSeigyoEquipExecuteTable2() {

        if (beforeSeigyoEquipExecuteTable2 == null) {
            // テーブル生成
            //IV-V1-2-1 修正開始
            BaseTableDataModel model = new BaseTableDataModel();
            // テーブルヘッダー列幅
            int[] columnWidth = {465};
            //beforeSeigyoEquipExecuteTable2 = new SeigyoEquipExecuteMultiScrollTable();
            beforeSeigyoEquipExecuteTable2 = new SeigyoEquipExecuteMultiScrollTable(model, columnWidth);
            // 選択情報の設定
            //beforeSeigyoEquipExecuteTable2.setSelectionPolicy(JCTableEnum.SELECT_NONE);
            beforeSeigyoEquipExecuteTable2.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            // スクロールバーを非活性に設定
            //beforeSeigyoEquipExecuteTable2.setVertSBDisplay(JCTableEnum.SCROLLBAR_NEVER);
            beforeSeigyoEquipExecuteTable2.setVertSBDisplay(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
            //IV-V1-2-1 修正終了
            //IV-V1-2-1 削除開始
            // セル情報を設定
            //beforeSeigyoEquipExecuteTable2.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
            // テーブルヘッダー情報
            //String[] tableHeader = {"遠隔制御装置実施前"};
            // テーブルヘッダー列幅
            //int[] columnWidth = {465};

            // テーブルヘッダー初期化
            //BaseTableRow columnHeader = null;
            // セルスタイル初期化
            //BaseCellStyle cellStyle = null;
            // テーブルヘッダー生成
            //columnHeader = new BaseTableRow(tableHeader.length);

            //for (int i = 0; i < tableHeader.length; i++) {
                // テーブルヘッダーに値を設定
                //columnHeader.setValueAt(tableHeader[i], i);
                // セルスタイル生成
                //cellStyle = new BaseCellStyle();
                // セル編集を不可に設定
                //cellStyle.setEditable(false);
                // セルの水平位置を右側に設定
                //cellStyle.setHorizontalAlignment(JLabel.CENTER);
                // セルの垂直位置を中央に設定
                //cellStyle.setVerticalAlignment(JLabel.CENTER);

                // セルスタイルの反映
                //columnHeader.setCellStyleAt(cellStyle, i);
            //}
            // カラムヘッダをテーブルへ追加
            //beforeSeigyoEquipExecuteTable2.setColumnHeader(columnHeader, columnWidth);
            //IV-V1-2-1 削除終了
            //IV-V1-2-1 修正開始
            //beforeSeigyoEquipExecuteTable2.setBounds(23, 210, 485, 249);
            beforeSeigyoEquipExecuteTable2.setBounds(23, 231, 485, 228);
            // 最適化サイズを設定
            //beforeSeigyoEquipExecuteTable2.setPreferredSize(new Dimension(485, 249));
            beforeSeigyoEquipExecuteTable2.setPreferredSize(new Dimension(485, 228));
            //IV-V1-2-1 修正終了

            //CWK2-0227PT2 削除開始
//          // ToolTipManagerに登録
//          ToolTipManager ttm = ToolTipManager.sharedInstance();
//          ttm.registerComponent(beforeSeigyoEquipExecuteTable2);
            //CWK2-0227PT2 削除終了
        }
        // マウスホイールリスナーの登録
        beforeSeigyoEquipExecuteTable2.addMouseWheelListener(new WheelListener());
        // テーブルの再描画
        beforeSeigyoEquipExecuteTable2.repaint();
        beforeSeigyoEquipExecuteTable2.setVisible(false);
        return beforeSeigyoEquipExecuteTable2;
    }

    /**
     * <p>[概 要] 表示している遠隔制御装置実施前テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SeigyoEquipExecuteMultiScrollTable 遠隔制御装置実施前テーブル
     */
    SeigyoEquipExecuteMultiScrollTable getVisibleBeforeExeTable() {

        if (beforeSeigyoEquipExecuteTable1.isVisible()) {
            return beforeSeigyoEquipExecuteTable1;
        } else {
            return beforeSeigyoEquipExecuteTable2;
        }
    }

    /**
     * <p>[概 要] 表示していない遠隔制御装置実施前テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SeigyoEquipExecuteMultiScrollTable 遠隔制御装置実施前テーブル
     */
    SeigyoEquipExecuteMultiScrollTable getHiddenBeforeExeTable() {

        if (!beforeSeigyoEquipExecuteTable1.isVisible()) {
            return beforeSeigyoEquipExecuteTable1;
        } else {
            return beforeSeigyoEquipExecuteTable2;
        }
    }

    //IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 遠隔制御装置実施後テーブルヘッダを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御装置実施後テーブル
     */
    private SeigyoEquipExecuteMultiScrollTable getAfterSeigyoEquipExecuteTableHeader() {

        if (afterSeigyoEquipExecuteTableHeader == null) {
            // テーブル生成
            BaseTableDataModel model = new BaseTableDataModel();
            // テーブルヘッダー列幅
            int[] columnWidth = {465};
            afterSeigyoEquipExecuteTableHeader = new SeigyoEquipExecuteMultiScrollTable(model,columnWidth);
            // 選択情報の設定
            afterSeigyoEquipExecuteTableHeader.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            // スクロールバーを非活性に設定
            afterSeigyoEquipExecuteTableHeader.setVertSBDisplay(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
            // テーブルヘッダー情報
            String[] tableHeader = {"遠隔制御装置実施後"};

            // テーブルヘッダー初期化
            BaseTableRow columnHeader = null;
            // セルスタイル初期化
            BaseCellStyle cellStyle = null;
            //セルボーダー
            MyBevelBorder cellBorder = null;
            // テーブルヘッダー生成
            columnHeader = new BaseTableRow(tableHeader.length);
            columnHeader.setHeight(21);

            for (int i = 0; i < tableHeader.length; i++) {
                // テーブルヘッダーに値を設定
                columnHeader.setValueAt(tableHeader[i], i);
                // セルスタイル生成
                cellStyle = new BaseCellStyle();
                // セル編集を不可に設定
                cellStyle.setEditable(false);
                // セルボーダーを設定
                cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, true, true);
                cellStyle.setBorder(cellBorder);
                // セルの水平位置を右側に設定
                cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
                // セルの垂直位置を中央に設定
                cellStyle.setVerticalAlignment(SwingConstants.CENTER);

                // セルスタイルの反映
                columnHeader.setCellStyleAt(cellStyle, i);
            }

            // カラムヘッダをテーブルへ追加
            afterSeigyoEquipExecuteTableHeader.setColumnHeader(columnHeader);
            afterSeigyoEquipExecuteTableHeader.setBackground(Color.LIGHT_GRAY);
            afterSeigyoEquipExecuteTableHeader.setBounds(488, 210, 485, 21);
            // 最適化サイズを設定
            afterSeigyoEquipExecuteTableHeader.setPreferredSize(new Dimension(485, 21));
        }
        // マウスホイールリスナーの登録
        afterSeigyoEquipExecuteTableHeader.addMouseWheelListener(new WheelListener());
        // テーブルの再描画
        afterSeigyoEquipExecuteTableHeader.repaint();
        afterSeigyoEquipExecuteTableHeader.setVisible(true);
        return afterSeigyoEquipExecuteTableHeader;
    }
    //IV-V1-2-1 追加終了

    /**
     * <p>[概 要] 遠隔制御装置実施後テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御装置実施後テーブル
     */
    private SeigyoEquipExecuteMultiScrollTable getAfterSeigyoEquipExecuteTable1() {

        if (afterSeigyoEquipExecuteTable1 == null) {
            // テーブル生成
            //IV-V1-2-1 修正開始
            BaseTableDataModel model = new BaseTableDataModel();
            // テーブルヘッダー列幅
            int[] columnWidth = {465};
            //afterSeigyoEquipExecuteTable1 = new SeigyoEquipExecuteMultiScrollTable();
            afterSeigyoEquipExecuteTable1 = new SeigyoEquipExecuteMultiScrollTable(model,columnWidth);
            // 選択情報の設定
            //afterSeigyoEquipExecuteTable1.setSelectionPolicy(JCTableEnum.SELECT_NONE);
            afterSeigyoEquipExecuteTable1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            // スクロールバーを非活性に設定
            //afterSeigyoEquipExecuteTable1.setVertSBDisplay(JCTableEnum.SCROLLBAR_NEVER);
            afterSeigyoEquipExecuteTable1.setVertSBDisplay(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
            //IV-V1-2-1 修正終了
            //IV-V1-2-1 削除開始
            // セル情報を設定
            //afterSeigyoEquipExecuteTable1.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
            // テーブルヘッダー情報
            //String[] tableHeader = {"遠隔制御装置実施後"};
            // テーブルヘッダー列幅
            //int[] columnWidth = {465};
            //IV-V1-2-1 削除終了

            // テーブルヘッダー初期化
            // IV-V1-2-1 削除行
            //BaseTableRow columnHeader = null;
            // セルスタイル初期化
            // IV-V1-2-1 削除行
            //BaseCellStyle cellStyle = null;
            //セルボーダー
            // テーブルヘッダー生成
            //IV-V1-2-1 削除開始
            //columnHeader = new BaseTableRow(tableHeader.length);

            //for (int i = 0; i < tableHeader.length; i++) {
                // テーブルヘッダーに値を設定
                //columnHeader.setValueAt(tableHeader[i], i);
                // セルスタイル生成
                //cellStyle = new BaseCellStyle();
                // セル編集を不可に設定
                //cellStyle.setEditable(false);
                // セルの水平位置を右側に設定
                //cellStyle.setHorizontalAlignment(JLabel.CENTER);
                // セルの垂直位置を中央に設定
                //cellStyle.setVerticalAlignment(JLabel.CENTER);

                // セルスタイルの反映
                //columnHeader.setCellStyleAt(cellStyle, i);
            //}

            // カラムヘッダをテーブルへ追加
            //afterSeigyoEquipExecuteTable1.setColumnHeader(columnHeader, columnWidth);
            //IV-V1-2-1 削除終了
            //IV-V1-2-1 修正開始
            //afterSeigyoEquipExecuteTable1.setBounds(488, 210, 485, 249);
            afterSeigyoEquipExecuteTable1.setBounds(488, 231, 485, 228);
            // 最適化サイズを設定
            //afterSeigyoEquipExecuteTable1.setPreferredSize(new Dimension(485, 249));
            afterSeigyoEquipExecuteTable1.setPreferredSize(new Dimension(485, 228));
            //IV-V1-2-1 修正終了
            //CWK2-0227PT2 削除開始
//          // ToolTipManagerに登録
//          ToolTipManager ttm = ToolTipManager.sharedInstance();
//          ttm.registerComponent(beforeSeigyoEquipExecuteTable1);
            //CWK2-0227PT2 削除終了
        }
        // マウスホイールリスナーの登録
        afterSeigyoEquipExecuteTable1.addMouseWheelListener(new WheelListener());
        // テーブルの再描画
        afterSeigyoEquipExecuteTable1.repaint();
        afterSeigyoEquipExecuteTable1.setVisible(true);
        return afterSeigyoEquipExecuteTable1;
    }

    /**
     * <p>[概 要] 遠隔制御装置実施後テーブル(バッファリング用)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御装置実施後テーブル(バッファリング用)
     */
    private SeigyoEquipExecuteMultiScrollTable getAfterSeigyoEquipExecuteTable2() {

        if (afterSeigyoEquipExecuteTable2 == null) {
            // テーブル生成
            //IV-V1-2-1 修正開始
            BaseTableDataModel model = new BaseTableDataModel();
            // テーブルヘッダー列幅
            int[] columnWidth = {465};
            //afterSeigyoEquipExecuteTable2 = new SeigyoEquipExecuteMultiScrollTable();
            afterSeigyoEquipExecuteTable2 = new SeigyoEquipExecuteMultiScrollTable(model,columnWidth);
            // 選択情報の設定
            //afterSeigyoEquipExecuteTable2.setSelectionPolicy(JCTableEnum.SELECT_NONE);
            afterSeigyoEquipExecuteTable2.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            // スクロールバーを非活性に設定
            //afterSeigyoEquipExecuteTable2.setVertSBDisplay(JCTableEnum.SCROLLBAR_NEVER);
            afterSeigyoEquipExecuteTable2.setVertSBDisplay(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
            //IV-V1-2-1 修正終了
            // セル情報を設定
            //IV-V1-2-1 削除開始
            //afterSeigyoEquipExecuteTable2.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
            // テーブルヘッダー情報
            //String[] tableHeader = {"遠隔制御装置実施後"};
            // テーブルヘッダー列幅
            //int[] columnWidth = {465};
            //IV-V1-2-1 削除終了

            // テーブルヘッダー初期化
            // IV-V1-2-1 削除行
            //BaseTableRow columnHeader = null;
            // セルスタイル初期化
            // IV-V1-2-1 削除行
            //BaseCellStyle cellStyle = null;
            // テーブルヘッダー生成
            //IV-V1-2-1 削除開始
            //columnHeader = new BaseTableRow(tableHeader.length);

            //for (int i = 0; i < tableHeader.length; i++) {
                // テーブルヘッダーに値を設定
                //columnHeader.setValueAt(tableHeader[i], i);
                // セルスタイル生成
                //cellStyle = new BaseCellStyle();
                // セル編集を不可に設定
                //cellStyle.setEditable(false);
                // セルの水平位置を右側に設定
                //cellStyle.setHorizontalAlignment(JLabel.CENTER);
                // セルの垂直位置を中央に設定
                //cellStyle.setVerticalAlignment(JLabel.CENTER);

                // セルスタイルの反映
                //columnHeader.setCellStyleAt(cellStyle, i);
            //}

            // カラムヘッダをテーブルへ追加
            //afterSeigyoEquipExecuteTable2.setColumnHeader(columnHeader, columnWidth);
            //IV-V1-2-1 削除終了
            //IV-V1-2-1 修正開始
            //afterSeigyoEquipExecuteTable2.setBounds(488, 210, 485, 249);
            afterSeigyoEquipExecuteTable2.setBounds(488, 231, 485, 228);
            // 最適化サイズを設定
            //afterSeigyoEquipExecuteTable2.setPreferredSize(new Dimension(485, 249));
            afterSeigyoEquipExecuteTable2.setPreferredSize(new Dimension(485, 228));
            //IV-V1-2-1 修正終了

            //CWK2-0227PT2 削除開始
//          // ToolTipManagerに登録
//          ToolTipManager ttm = ToolTipManager.sharedInstance();
//          ttm.registerComponent(beforeSeigyoEquipExecuteTable2);
            //CWK2-0227PT2 削除終了
        }
        // マウスホイールリスナーの登録
        afterSeigyoEquipExecuteTable2.addMouseWheelListener(new WheelListener());
        // テーブルの再描画
        afterSeigyoEquipExecuteTable2.repaint();
        afterSeigyoEquipExecuteTable2.setVisible(false);
        return afterSeigyoEquipExecuteTable2;
    }

    /**
     * <p>[概 要] 表示している遠隔制御装置実施後テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SeigyoEquipExecuteMultiScrollTable 遠隔制御装置実施後テーブル
     */
    SeigyoEquipExecuteMultiScrollTable getVisibleAfterExeTable() {

        if (afterSeigyoEquipExecuteTable1.isVisible()) {
            return afterSeigyoEquipExecuteTable1;
        } else {
            return afterSeigyoEquipExecuteTable2;
        }
    }

    /**
     * <p>[概 要] 表示していない遠隔制御装置実施後テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SeigyoEquipExecuteMultiScrollTable 遠隔制御装置実施後テーブル
     */
    SeigyoEquipExecuteMultiScrollTable getHiddenAfterExeTable() {

        if (!afterSeigyoEquipExecuteTable1.isVisible()) {
            return afterSeigyoEquipExecuteTable1;
        } else {
            return afterSeigyoEquipExecuteTable2;
        }
    }

    /**
     * <p>[概 要] 遠隔制御装置実施テーブルのスイッチ処理します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void switchExeTable() {

        if (MHH.isDebug()) {
            MHH.debug("遠隔制御装置実施テーブルスイッチ処理");
        }
        // 実行ボタン押下判定
        if (executeBtnPushFlg) {
            // 遠隔制御装置実施後テーブルのスイッチ
            if (afterSeigyoEquipExecuteTable1.isVisible()) {
                afterSeigyoEquipExecuteTable1.setVisible(false);
                afterSeigyoEquipExecuteTable2.setVisible(true);
            } else {
                afterSeigyoEquipExecuteTable1.setVisible(true);
                afterSeigyoEquipExecuteTable2.setVisible(false);
            }
        } else {
            // 遠隔制御装置実施前テーブルのスイッチ
            if (beforeSeigyoEquipExecuteTable1.isVisible()) {
                beforeSeigyoEquipExecuteTable1.setVisible(false);
                beforeSeigyoEquipExecuteTable2.setVisible(true);
            } else {
                beforeSeigyoEquipExecuteTable1.setVisible(true);
                beforeSeigyoEquipExecuteTable2.setVisible(false);
            }
        }

        // マルチスクロールテーブルの設定
        this.getVisibleBeforeExeTable().setMultiScrollTable(getVisibleAfterExeTable());
        this.getVisibleBeforeExeTable().setViewScrollBar(seigyoEquipExecuteScrollBar);
        this.getVisibleAfterExeTable().setMultiScrollTable(getVisibleBeforeExeTable());
        this.getVisibleAfterExeTable().setViewScrollBar(seigyoEquipExecuteScrollBar);
        this.getHiddenBeforeExeTable().setViewScrollBar(new JScrollBar());
        this.getHiddenAfterExeTable().setViewScrollBar(new JScrollBar());

        // スクロールバーの位置を調整
        getVisibleBeforeExeTable().adjustmentValueChanged(null);
        getVisibleAfterExeTable().adjustmentValueChanged(null);

        // スクロールバーの可視量を設定
        Rectangle scrollRect = seigyoEquipExecuteScrollBar.getBounds();
        double doubleScrollHeight = scrollRect.getHeight();
        int intScrollHeight = (int) Math.ceil(doubleScrollHeight);
        seigyoEquipExecuteScrollBar.setVisibleAmount(intScrollHeight);

        // スクロールバーの現在値を設定
        seigyoEquipExecuteScrollBar.setValue(seigyoEquipExecuteScrollBarValue - 1);
        seigyoEquipExecuteScrollBar.setValue(seigyoEquipExecuteScrollBarValue);

    }

    /**
     * <p>[概 要] 遠隔制御装置テーブル情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param table 遠隔制御装置テーブル
     * @param map 遠隔制御装置情報マップ
     */
    private void clearRemoteCtrlEquipTableInfo(SeigyoEquipExecuteMultiScrollTable table,
                                                     HashMap map) {
        table.removeAllData();
        //CWK2-0227PT2 削除開始
        //table.setToolTipText(null);
        //CWK2-0227PT2 削除終了
        table.setTableRowCount(NullValueConstants.INT_NULL);
        map.clear();
        //CWK2-0227PT2 追加開始
        seigyoEquipExecuteTableList.clear();
        //CWK2-0227PT2 追加終了
    }

    //IV-V1-2-1 追加開始
    /**
     * <p>[概 要] ビル警報表示テーブルヘッダを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTable ビル警報表示テーブル
     */
    private SeigyoEquipExecuteMultiScrollTable getBillKeihoTableHeader() {

        if (billKeihoTableHeader == null) {
            // テーブル生成
            BaseTableDataModel model = new BaseTableDataModel();
            // テーブルヘッダー列幅
            int[] columnWidth = {70, 252, 30, 70, 335, 138, 35, 0, 0, 0, 0, 0, 0, 0, 0};
            billKeihoTableHeader = new SeigyoEquipExecuteMultiScrollTable(model,columnWidth);
            // 選択情報の設定
            billKeihoTableHeader.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            // スクロールバーを非活性に設定
            billKeihoTableHeader.setVertSBDisplay(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
            
            // テーブルヘッダー情報
            String[] tableHeader = {"フロア", "設備・号器", "号器", "警報種別", "警報内容・対応分類", "警報発生日時", "区分", "資産管理会社", "制御対象",
                            "警報発生日時", "設置フロアＣＤ", "機器品名ＣＤ", "号器", "警報種別ＣＤ", "警報内容ＣＤ", "発生復旧フラグ"};
            // テーブルヘッダー初期化
            BaseTableRow columnHeader = null;
            // セルスタイル初期化
            BaseCellStyle cellStyle = null;
            // ボーダーサイド初期化
            // IV-V1-2-1 削除行
            //int cellBorderSide = 0;
            MyBevelBorder cellBorder = null;

            // テーブルヘッダー生成
            columnHeader = new BaseTableRow(tableHeader.length);

            for (int i = 0; i < tableHeader.length; i++) {
                // テーブルヘッダーに値を設定
                columnHeader.setValueAt(tableHeader[i], i);
                columnHeader.setHeight(21);
                // セルスタイル生成
                cellStyle = new BaseCellStyle();
                // セル編集を不可に設定
                cellStyle.setEditable(false);
                // セルボーダーを設定
                cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, true, true);
                cellStyle.setBorder(cellBorder);

                // セルの水平位置を右側に設定
                cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
                // セルの垂直位置を中央に設定
                cellStyle.setVerticalAlignment(SwingConstants.CENTER);

                // セルスタイルの反映
                columnHeader.setCellStyleAt(cellStyle, i);
                
                int[] array = {2, 7, 8, 9, 10, 11, 12, 13, 14};
                for(int k : array) {
                    if(k == i) {
                        TableColumn column = billKeihoTableHeader.getColumnModel().getColumn(i);
                        column.setMinWidth(0);
                        column.setMaxWidth(0);
                        column.setPreferredWidth(0);
                    }
                }
            }
            // カラムヘッダをテーブルへ追加
            billKeihoTableHeader.setColumnHeader(columnHeader);
            billKeihoTableHeader.setBackground(Color.LIGHT_GRAY);
            // カラムヘッダのスパン(マージ)を設定
            billKeihoTableHeader.setBounds(23, 440, 950, 21);
            // 最適化サイズを設定
            billKeihoTableHeader.setPreferredSize(new Dimension(950, 21));
        }
        // テーブルの再描画
        billKeihoTableHeader.repaint();
        billKeihoTableHeader.setVisible(true);
        return billKeihoTableHeader;
    }
    //IV-V1-2-1 追加終了

    /**
     * <p>[概 要] ビル警報表示テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTable ビル警報表示テーブル
     */
    private BaseTable getBillKeihoTable1() {

        if (billKeihoTable1 == null) {
            // テーブル生成
            //IV-V1-2-1 修正開始
            BaseTableDataModel model = new BaseTableDataModel();
            // テーブルヘッダー列幅
            int[] columnWidth = {70, 252, 30, 70, 335, 138, 35, 0, 0, 0, 0, 0, 0, 0, 0};
            //billKeihoTable1 = new BaseTable();
            billKeihoTable1 = new BaseTable(model,columnWidth);
            // 選択情報の設定
            //billKeihoTable1.setSelectionPolicy(JCTableEnum.SELECT_NONE);
            billKeihoTable1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            //IV-V1-2-1 修正終了
            // セル情報を設定
            //IV-V1-2-1 削除開始
            //billKeihoTable1.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
            // テーブルヘッダー情報
            //String[] tableHeader = {"フロア", "設備・号器", "号器", "警報種別", "警報内容・対応分類", "警報発生日時", "区分", "資産管理会社", "制御対象",
            //                "警報発生日時", "設置フロアＣＤ", "機器品名ＣＤ", "号器", "警報種別ＣＤ", "警報内容ＣＤ", "発生復旧フラグ"};
            // テーブルヘッダー列幅
            //v2_2-15 変更行
            //int[] columnWidth = {70, 252, 30, 70, 368, 105, 35, 0, 0, 0, 0, 0, 0, 0, 0};
            //int[] columnWidth = {70, 252, 30, 70, 335, 138, 35, 0, 0, 0, 0, 0, 0, 0, 0};

            // テーブルヘッダー初期化
            //BaseTableRow columnHeader = null;
            //IV-V1-2-1 削除終了
            // セルスタイル初期化
            // IV-V1-2-1 削除行
            //BaseCellStyle cellStyle = null;
            // ボーダーサイド初期化
            // IV-V1-2-1 削除行
            //int cellBorderSide = 0;

            // テーブルヘッダー生成
            //columnHeader = new BaseTableRow(tableHeader.length);

            //for (int i = 0; i < tableHeader.length; i++) {
                // テーブルヘッダーに値を設定
                //columnHeader.setValueAt(tableHeader[i], i);
                // セルスタイル生成
                //cellStyle = new BaseCellStyle();
                // セル編集を不可に設定
                //cellStyle.setEditable(false);
                // ボーダーサイドを設定
                //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT | JCTableEnum.BORDERSIDE_RIGHT;
                //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_BOTTOM;
                //cellStyle.setCellBorderSides(cellBorderSide);

                // セルの水平位置を右側に設定
                //cellStyle.setHorizontalAlignment(JLabel.CENTER);
                // セルの垂直位置を中央に設定
                //cellStyle.setVerticalAlignment(JLabel.CENTER);

                // セルスタイルの反映
                //columnHeader.setCellStyleAt(cellStyle, i);
            //}
            // カラムヘッダをテーブルへ追加
            //billKeihoTable1.setColumnHeader(columnHeader, columnWidth);
            // カラムヘッダのスパン(マージ)を設定
            //billKeihoTable1.addSpannedRange(new JCCellRange(0, 1, 0, 2));
            //IV-V1-2-1 削除終了
            //IV-V1-2-1 修正開始
            //billKeihoTable1.setBounds(23, 484, 950, 123);
            billKeihoTable1.setBounds(23, 506, 950, 102);
            // 最適化サイズを設定
            //billKeihoTable1.setPreferredSize(new Dimension(950, 123));
            billKeihoTable1.setPreferredSize(new Dimension(950, 102));
            //IV-V1-2-1 修正終了
        }
        // テーブルの再描画
        billKeihoTable1.repaint();
        billKeihoTable1.setVisible(true);
        return billKeihoTable1;
    }


    /**
     * <p>[概 要] ビル警報表示テーブル(ダブルバッファリング用)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTable ビル警報表示テーブル
     */
    private BaseTable getBillKeihoTable2() {

        if (billKeihoTable2 == null) {
            // テーブル生成
            //IV-V1-2-1 修正開始
            BaseTableDataModel model = new BaseTableDataModel();
            // テーブルヘッダー列幅
            int[] columnWidth = {70, 252, 30, 70, 335, 138, 35, 0, 0, 0, 0, 0, 0, 0, 0};
            //billKeihoTable2 = new BaseTable();
            billKeihoTable2 = new BaseTable(model,columnWidth);
            // 選択情報の設定
            //billKeihoTable2.setSelectionPolicy(JCTableEnum.SELECT_NONE);
            billKeihoTable2.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            //IV-V1-2-1 修正終了
            // セル情報を設定
            //IV-V1-2-1 削除開始
            //billKeihoTable2.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
            // テーブルヘッダー情報
            //String[] tableHeader = {"フロア", "設備・号器", "号器", "警報種別", "警報内容・対応分類", "警報発生日時", "区分", "資産管理会社", "制御対象",
            //                "警報発生日時", "設置フロアＣＤ", "機器品名ＣＤ", "号器", "警報種別ＣＤ", "警報内容ＣＤ", "発生復旧フラグ"};
            // テーブルヘッダー列幅
            //v2_2-15 変更行
            //int[] columnWidth = {70, 252, 30, 70, 368, 105, 35, 0, 0, 0, 0, 0, 0, 0, 0};
            //int[] columnWidth = {70, 252, 30, 70, 335, 138, 35, 0, 0, 0, 0, 0, 0, 0, 0};

            // テーブルヘッダー初期化
            //BaseTableRow columnHeader = null;
            //IV-V1-2-1 削除終了
            // セルスタイル初期化
            // IV-V1-2-1 削除行
            //BaseCellStyle cellStyle = null;
            // ボーダーサイド初期化
            // IV-V1-2-1 削除行
            //int cellBorderSide = 0;
            
            //IV-V1-2-1 削除開始
            // テーブルヘッダー生成
            //columnHeader = new BaseTableRow(tableHeader.length);

            //for (int i = 0; i < tableHeader.length; i++) {
                // テーブルヘッダーに値を設定
                //columnHeader.setValueAt(tableHeader[i], i);
                // セルスタイル生成
                //cellStyle = new BaseCellStyle();
                // セル編集を不可に設定
                //cellStyle.setEditable(false);
                // ボーダーサイドを設定
                //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT | JCTableEnum.BORDERSIDE_RIGHT;
                //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_BOTTOM;
                //cellStyle.setCellBorderSides(cellBorderSide);

                // セルの水平位置を右側に設定
                //cellStyle.setHorizontalAlignment(JLabel.CENTER);
                // セルの垂直位置を中央に設定
                //cellStyle.setVerticalAlignment(JLabel.CENTER);

                // セルスタイルの反映
                //columnHeader.setCellStyleAt(cellStyle, i);
            //}
            // カラムヘッダをテーブルへ追加
            //billKeihoTable2.setColumnHeader(columnHeader, columnWidth);
            // カラムヘッダのスパン(マージ)を設定
            //billKeihoTable2.addSpannedRange(new JCCellRange(0, 1, 0, 2));
            //IV-V1-2-1 削除終了
            //IV-V1-2-1 修正開始
            //billKeihoTable2.setBounds(23, 484, 950, 102);
            billKeihoTable2.setBounds(23, 506, 950, 102);
            // 最適化サイズを設定
            //billKeihoTable2.setPreferredSize(new Dimension(950, 123));
            billKeihoTable2.setPreferredSize(new Dimension(950, 102));
            //IV-V1-2-1 修正終了
        }
        // テーブルの再描画
        billKeihoTable2.repaint();
        billKeihoTable2.setVisible(false);
        return billKeihoTable2;
    }

    /**
     * <p>[概 要] 表示しているビル警報表示テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTable ビル警報表示テーブル
     */
    BaseTable getVisibleKeihoTable() {

        if (billKeihoTable1.isVisible()) {
            return billKeihoTable1;
        } else {
            return billKeihoTable2;
        }
    }

    /**
     * <p>[概 要] 表示していないビル警報表示テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTable ビル警報表示テーブル
     */
    BaseTable getHiddenKeihoTable() {

        if (!billKeihoTable1.isVisible()) {
            return billKeihoTable1;
        } else {
            return billKeihoTable2;
        }
    }

    /**
     * <p>[概 要] ビル警報テーブルのスイッチ処理します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void switchKeihoTable() {

        if (MHH.isDebug()) {
            MHH.debug("ビル警報テーブルスイッチ処理");
        }

        if (billKeihoTable1.isVisible()) {
            billKeihoTable1.setVisible(false);
            billKeihoTable2.setVisible(true);
        } else {
            billKeihoTable1.setVisible(true);
            billKeihoTable2.setVisible(false);
        }
    }

    /**
     * <p>[概 要] 遠隔制御実施テーブルのスクロールバーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return JScrollBar スクロールバー
     */
    private JScrollBar getJScrollBar() {

        if (seigyoEquipExecuteScrollBar == null) {
            // スクロールバー生成
            seigyoEquipExecuteScrollBar = new JScrollBar();
            seigyoEquipExecuteScrollBar.setBounds(953, 230, 16, 229);
            // 最適化サイズを設定
            seigyoEquipExecuteScrollBar.setPreferredSize(new Dimension(16, 229));
            // 初期状態を非表示に設定
            seigyoEquipExecuteScrollBar.setVisible(false);
        }
        // マウスホイールリスナーの登録
        seigyoEquipExecuteScrollBar.addMouseWheelListener(new WheelListener());

        return seigyoEquipExecuteScrollBar;
    }


    /**
     * <p>[概 要] 定間隔計測取得タイマーの停止処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void regIntMeasGetTimerStop() {

        if (regIntMeasGetTimerTask != null) {
            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** 定間隔計測取得タイマーの停止 *****");
            }
            regIntMeasGetTimerTask.cancel();
            regIntMeasGetTimerFlg = GeneralEquipRemoteCtrlTimerTask.GENERALEQUIPREMOTECTRL_TIMERFLG_STOP;
        }
    }


    /**
     * <p>[概 要] 警報履歴取得タイマーの停止処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void alarmHistoryGetTimerStop() {

        if (alarmHistoryGetTimerTask != null) {
            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** 警報履歴取得タイマーの停止 *****");
            }
            alarmHistoryGetTimerTask.cancel();
            alarmHistoryGetTimerFlg = GeneralEquipRemoteCtrlTimerTask.GENERALEQUIPREMOTECTRL_TIMERFLG_STOP;
        }
    }

    /**
     * <p>[概 要] 画面初期情報の表示処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param replyParam 画面初期情報取得応答パラメータ
     */
    private void scrInitInfoDisp(IReplyScrInitInfoGetParamBO replyParam) {

        /*
         * ビル情報の表示
         */
        String sitenNm = billEquipRelInfo.getSitenNmSiten();
        String eigyoNm = billEquipRelInfo.getEigyoNmEigyo();
        String scNm = billEquipRelInfo.getScNmSc();
        String billNm = billEquipRelInfo.getBillNmKikiBill();
        String billSisnkaiNm = billEquipRelInfo.getSisnkaiNmSisnKaiA();

        String billKnm = billEquipRelInfo.getBillKnmKikiBill();
        billKnm = this.toZenHyphen(billKnm);

        // ビルランク記号の編集
        int blrankCd = billEquipRelInfo.getBlrankCdKikiBill();
        String blrankNm = billEquipRelInfo.getBlrankNmMultipurpCode();
        blrankNm = this.editBlrankNm(blrankCd, blrankNm);

        sitenTxtFld.setText(sitenNm); // エリア
        eigyoTxtFld.setText(eigyoNm); // 県域
        scTxtFld.setText(scNm); // サービスセンタ
        billTxtFld.setText(blrankNm + billNm); // ビル

        // ビルツールチップテキストを設定
        StringBuffer billTooltipText = new StringBuffer();
        billTooltipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);
        billTooltipText.append("ビル読み仮名　　：");
        billTooltipText.append(billKnm);
        billTooltipText.append(RegIntMeasInfoDisp.BREAK_TAG);
        billTooltipText.append("ビル資産管理会社：");
        billTooltipText.append(billSisnkaiNm);
        billTooltipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);
        billTxtFld.setToolTipText(billTooltipText.toString());

        /*
         * 設備情報の表示
         */
        String sotignNm = billEquipRelInfo.getSotignNmSotign();
        String floorNm = billEquipRelInfo.getFloorNmStFoor();
        String sisnkaiNm = billEquipRelInfo.getSisnkaiNmSisnKaiB();
        String sisnjgshNm = billEquipRelInfo.getSisnjgshNmSisnJgsh();

        setubignTxtFld.setText(sotignNm); // 設備群
        floorTxtFld.setText(floorNm); // フロア
        sisnkaiTxtFld.setText(sisnkaiNm); // 資産管理会社
        sisnJgshTxtFld.setText(sisnjgshNm); // 資産管理事業所

        // 設備・号器を設定
        String sotNm1Soti = billEquipRelInfo.getSotNm1Soti();
        String sotNm2Soti = billEquipRelInfo.getSotNm2Soti();
        int goki = billEquipRelInfo.getGokiSoti();
        sotNm1Soti = this.toZenHyphen(sotNm1Soti);
        sotNm2Soti = StringUtil.toEmptyString(sotNm2Soti);
        String strGoki = this.toHanHyphen(goki);
        sotNm1Soti = StringUtil.rtrim(sotNm1Soti);
        sotNm2Soti = StringUtil.rtrim(sotNm2Soti);

        String setubi = StringUtil.rightPadding((sotNm1Soti + RegIntMeasInfoDisp.SPACE_HAN + sotNm2Soti),
                        RegIntMeasInfoDisp.SPACE_HAN, 62);
        strGoki = StringUtil.leftPadding(strGoki, RegIntMeasInfoDisp.SPACE_HAN, 4);
        setubiGokiTxtFld.setText(setubi + strGoki);

        // v3_2-365 追加開始
        int billTokuiUm = billEquipRelInfo.getBillTokuiUmFlg();
        int sotiTokuiUm = billEquipRelInfo.getSotiTokuiUmFlg();
        // ビル特異情報
        if (billTokuiUm == TokuiInfoUmConstants.NASI) {
            labelBillTokui.setIcon(null);
            labelBillTokui.setToolTipText(null);
        } else if (billTokuiUm == TokuiInfoUmConstants.ARI) {
            labelBillTokui.setIcon(ImageIconConstants.IMAGE_TOKUI_L);
            labelBillTokui.setToolTipText(createToolTipText());
        }
        // 設備特異情報
        if (sotiTokuiUm == TokuiInfoUmConstants.NASI) {
            labelSotiTokui.setIcon(null);
            labelSotiTokui.setToolTipText(null);
        } else if (sotiTokuiUm == TokuiInfoUmConstants.ARI) {
            labelSotiTokui.setIcon(ImageIconConstants.IMAGE_TOKUI_L);
            labelSotiTokui.setToolTipText(createToolTipText());
        }
        // v3_2-365 追加終了

        /*
         * 遠隔制御項目の表示
         */
        SeigyoKomokuInfo[] seigyoKomokuInfo = replyParam.getSeigyoKomokuInfo();
        if (seigyoKomokuInfo != null) {
            String seigyoKomokuNm = null;
            int contlKbn = 0;
            int seigyoRelayNo = 0;
            // コンボボックスに値をセット
            seigyoKomokuCmbbx.addBaseComboBoxItem(new SeigyoKomokuComboBoxItem(""));
            for (int i = 0; i < seigyoKomokuInfo.length; i++) {
                seigyoKomokuNm = seigyoKomokuInfo[i].getSeigyoKomokuNm();
                contlKbn = seigyoKomokuInfo[i].getContlKbn();
                seigyoRelayNo = seigyoKomokuInfo[i].getSeigyoRelayNo();
                seigyoKomokuCmbbx.addBaseComboBoxItem(new SeigyoKomokuComboBoxItem(seigyoKomokuNm, contlKbn,
                                seigyoRelayNo));
            }
        }

        /*
         * ビル状態の表示
         */
        int reSikenFlg = replyParam.getBillDisp1();
        int keihoMskcFlg = replyParam.getBillDisp2();
        if (reSikenFlg == ReSikenFlgConstants.FLAG_ON) {
            // 背景色設定
            billJotai1Lbl.setBackground(ScreenColorConstants.BACK_INTO_WORK);
            // 文字色設定
            billJotai1Lbl.setForeground(ScreenColorConstants.CHAR_INTO_WORK);
        } else if (reSikenFlg == ReSikenFlgConstants.FLAG_OFF) {
            // 背景色設定
            billJotai1Lbl.setBackground(ScreenColorConstants.BACK_INTO_WORK_OFF);
            // 文字色設定
            billJotai1Lbl.setForeground(ScreenColorConstants.CHAR_INTO_WORK_OFF);
        }
        if (keihoMskcFlg == KeihoMskcFlgConstants.MASK) {
            // 背景色設定
            billJotai2Lbl.setBackground(ScreenColorConstants.BACK_ALARM_MASK);
            // 文字色設定
            billJotai2Lbl.setForeground(ScreenColorConstants.CHAR_ALARM_MASK);
        } else if (keihoMskcFlg == KeihoMskcFlgConstants.NOMAL) {
            // 背景色設定
            billJotai2Lbl.setBackground(ScreenColorConstants.BACK_ALARM_MASK_OFF);
            // 文字色設定
            billJotai2Lbl.setForeground(ScreenColorConstants.CHAR_ALARM_MASK_OFF);
        }

        // タイトルメッセージの表示
        setTilteMessage(billNm, sotNm1Soti, sotNm2Soti, goki);
    }


    /**
     * <p>[概 要] ビルランク記号の編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param blrankCd ビルランクCD
     * @param blrankNm ビルランク記号
     * @return ビルランク記号
     */
    private String editBlrankNm(int blrankCd, String blrankNm) {

        if (blrankCd == NullValueConstants.INT_NULL) {
            // ビルランクCDが未設定の場合、ビルランク記号は"－"とする。
            blrankNm = RegIntMeasInfoDisp.HYPHEN_ZEN;

        } else {
            if (blrankNm == null) {
                // ビルランク記号が未設定の場合、ビルランク記号は"？"とする。
                blrankNm = RegIntMeasInfoDisp.QUESTION;

            } else if (blrankNm.equals(RegIntMeasInfoDisp.SPACE_ZEN)) {
                // ビルランク記号が"　"の場合、ビルランク記号は""とする。
                blrankNm = "";
            }
        }

        return blrankNm;
    }

    /**
     * <p>[概 要] 特異情報有りアイコンに表示するツールチップテキストを編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/10 v3_2-365 追加</p>
     * @return 特異情報有りアイコンに表示させるツールチップテキスト
     */
    private String createToolTipText() {

        StringBuffer tooltipText = new StringBuffer();

        tooltipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);
        tooltipText.append("特異情報有り");
        tooltipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        return tooltipText.toString();
    }

    /**
     * <p>[概 要] 警報履歴情報の表示処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param replyParam 警報履歴取得応答パラメータ
     */
    private void alarmHistoryInfoDisp(IReplyAlarmHistoryGetParamBO replyParam) {

        // ビル警報テーブルのデータ削除
        getHiddenKeihoTable().removeAllData();

        // 画面表示設備の監視装置ＩＤを取得
        String sotiId = billEquipRelInfo.getSotiIdSoti();

        // ビル警報表示テーブルのレコードを作成
        int billAlarmDispCount = replyParam.getBillAlarmDispCount();
        BillAlarmDispInfo[] billAlarmDispInfo = replyParam.getBillAlarmDispInfo();
        List billKeihoList = new ArrayList();
        for (int i = 0; i < billAlarmDispCount; i++) {

            BaseCellStyle cellStyle = null; // セルスタイル
            BaseTableRow tableRow = null; // 行
            // IV-V1-2-1 削除行
            //int cellBorderSide = 0; // セルボーダーサイド
            //IV-V1-2-1 追加行
            MyBevelBorder cellBorder = null;
            // テーブルの行グループを作成
            BaseTableRowGroup tableRowGroup = new BaseTableRowGroup(BILLKEIHOTABLE_COLUMN_SIZE,
                            BILLKEIHOTABLE_ROWSPAN_SIZE, 0) {
                    public BaseTableDataModel getBaseTableDataModel() {
                        return null;
                    }
                };

            // 資産管理会社ツールチップテキストを設定
            StringBuffer sisnkaiTooltipText = new StringBuffer();
            sisnkaiTooltipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);
            sisnkaiTooltipText.append("設備資産管理会社：");
            sisnkaiTooltipText.append(billAlarmDispInfo[i].getSisnkaiNm());
            sisnkaiTooltipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);
            //IV-V1-2-1 修正行
            //tableRowGroup.addToolTipText(new JCCellRange(0, 1, 1, 2), sisnkaiTooltipText.toString());
            tableRowGroup.addToolTipText(new BaseTableCellRange(0, 1, 1, 2), sisnkaiTooltipText.toString());

            // 制御対象装置の判定
            boolean ctrlTargetSotiFlg = sotiId.equals(billAlarmDispInfo[i].getSotiId());

            for (int row = 0; row < BILLKEIHOTABLE_ROWSPAN_SIZE; row++) {
                // 行を生成
                tableRow = new BaseTableRow(BILLKEIHOTABLE_COLUMN_SIZE);
                for (int column = 0; column < BILLKEIHOTABLE_COLUMN_SIZE; column++) {
                    // セルスタイルを作成
                    cellStyle = new BaseCellStyle();
                    // 背景色、文字色の設定
                    if (column == 3) {
                        // 警報種別カラムの場合
                        cellStyle.setForeground(RegIntMeasInfoDisp.getKeihousbtCharClolor(
                                        billAlarmDispInfo[i].getKeihousbtCd()));
                        cellStyle.setBackground(RegIntMeasInfoDisp.getKeihousbtBackClolor(
                                        billAlarmDispInfo[i].getKeihousbtCd()));
                    }
                    if (column != 3 && ctrlTargetSotiFlg) {
                        // 制御対象装置である場合
                        cellStyle.setBackground(ScreenColorConstants.BACK_CTRL_TARGET);
                    }

                    // セルスタイルにセルの水平位置を設定
                    if (column == 2) {
                    	//IV-V1-2-1 修正行
                        //cellStyle.setHorizontalAlignment(JLabel.RIGHT);
                        cellStyle.setHorizontalAlignment(SwingConstants.RIGHT);
                    } else {
                    	//IV-V1-2-1 修正行
                        //cellStyle.setHorizontalAlignment(JLabel.LEFT);
                        cellStyle.setHorizontalAlignment(SwingConstants.LEFT);
                    }
                    // セルスタイルにセルの垂直位置を設定
                    //IV-V1-2-1 修正行
                    //cellStyle.setVerticalAlignment(JLabel.CENTER);
                    cellStyle.setVerticalAlignment(SwingConstants.CENTER);
                    // 編集不可の設定
                    cellStyle.setEditable(false);

                    // 上下のセルボーダーサイドの設定
                    if (row == 0) {
                    	//IV-V1-2-1 修正行
                        //cellBorderSide = JCTableEnum.BORDERSIDE_TOP;
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, false, false, false);
                    } else {
                    	//IV-V1-2-1 修正行
                        //cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, true, false);
                    }
                    // 左右のセルボーダーサイドの設定
                    if (column == 1) {
                    	//IV-V1-2-1 修正行
                        //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT;
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, cellBorder.isTopDrawFlag(),
                            true, cellBorder.isBottomDrawFlag(), false);
                    } else if (column == 2) {
                    	//IV-V1-2-1 修正行
                        //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_RIGHT;
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, cellBorder.isTopDrawFlag(),
                            false, cellBorder.isBottomDrawFlag(), true);
                    } else {
                    	//IV-V1-2-1 修正行
                        //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT | JCTableEnum.BORDERSIDE_RIGHT;
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, cellBorder.isTopDrawFlag(),
                            true, cellBorder.isBottomDrawFlag(), true);
                    }
                    // セルボーダーサイドを設定
                    //IV-V1-2-1 修正行
                    //cellStyle.setCellBorderSides(cellBorderSide);
                    cellStyle.setBorder(cellBorder);

                    // ビル警報情報を挿入
                    if (row == 0) {
                        if (column == 0) {
                            // フロア
                            tableRow.setValueAt(billAlarmDispInfo[i].getFloorNm(), column);
                        } else if (column == 1) {
                            // 監視装置名称（共有）
                            String sotNm1Soti = billAlarmDispInfo[i].getSotNm1();
                            sotNm1Soti = this.toZenHyphen(sotNm1Soti);
                            tableRow.setValueAt(sotNm1Soti, column);
                        } else if (column == 2) {
                            // 号器
                            int goki = billAlarmDispInfo[i].getGoki();
                            String strGoki = this.toHanHyphen(goki);
                            tableRow.setValueAt(strGoki, column);
                        } else if (column == 3) {
                            // 警報種別
                            tableRow.setValueAt(billAlarmDispInfo[i].getKeihousbtNm(), column);
                        } else if (column == 4) {
                            // 警報内容
                            tableRow.setValueAt(billAlarmDispInfo[i].getKeihouNm(), column);
                        } else if (column == 5) {
                            // 警報発生日時
                            String khafuDt = billAlarmDispInfo[i].getKhafuDt();
                            khafuDt = RegIntMeasInfoDisp.toFormatKeihoDate(khafuDt);
                            //v2_2-15 追加開始
                            // 警報日時識別
                            int keihodtSbt = billAlarmDispInfo[i].getKeihodtSbt();
                            if (keihodtSbt == KeihoDtSbtFlgConstants.INIT_INFO) {
                                khafuDt = RegIntMeasInfoDisp.LEFT_KAKKO + khafuDt + RegIntMeasInfoDisp.RIGHT_KAKKO;
                            }
                            //v2_2-15 追加終了
                            tableRow.setValueAt(khafuDt, column);
                        } else if (column == 6) {
                            // 区分
                            tableRow.setValueAt(billAlarmDispInfo[i].getHeHuKbn(), column);
                        } else if (column == 7) {
                            // 資産管理会社
                            tableRow.setValueAt(billAlarmDispInfo[i].getSisnkaiNm(), column);
                        } else if (column == 8) {
                            // 制御対象
                            if (ctrlTargetSotiFlg) {
                                tableRow.setValueAt(RegIntMeasInfoDisp.MARU, column);
                            } else {
                                tableRow.setValueAt("", column);
                            }
                        } else if (column == 9) {
                            // 警報発生日時(ソートキー用)
                            String khafuDt = billAlarmDispInfo[i].getKhafuDt();
                            khafuDt = StringUtil.replace(khafuDt, RegIntMeasInfoDisp.SLASH_HAN, "");
                            khafuDt = StringUtil.replace(khafuDt, RegIntMeasInfoDisp.COLON, "");
                            khafuDt = StringUtil.replace(khafuDt, RegIntMeasInfoDisp.SPACE_HAN, "");
                            tableRow.setValueAt(new Long(khafuDt), column);
                        } else if (column == 10) {
                            // 設置フロアＣＤ(ソートキー用)
                            tableRow.setValueAt(new Long(billAlarmDispInfo[i].getFloorCd()), column);
                        } else if (column == 11) {
                            // 機器品名ＣＤ(ソートキー用)
                            tableRow.setValueAt(new Long(billAlarmDispInfo[i].getKikiCd()), column);
                        } else if (column == 12) {
                            // 号器(ソートキー用)
                            tableRow.setValueAt(new Long(billAlarmDispInfo[i].getGoki()), column);
                        } else if (column == 13) {
                            // 警報種別ＣＤ(ソートキー用)
                            tableRow.setValueAt(new Long(billAlarmDispInfo[i].getKeihousbtCd()), column);
                        } else if (column == 14) {
                            // 警報内容ＣＤ(ソートキー用)
                            tableRow.setValueAt(new Long(billAlarmDispInfo[i].getKeihouCd()), column);
                        } else if (column == 15) {
                            // 発生復旧フラグ(ソートキー用)
                            tableRow.setValueAt(new Long(billAlarmDispInfo[i].getHeHuFlg()), column);
                        }
                    } else if (row == 1) {
                        if (column == 1) {
                            // 監視装置名称（個別）
                            String sotNm2Soti = billAlarmDispInfo[i].getSotNm2();
                            sotNm2Soti = this.toZenHyphen(sotNm2Soti);
                            tableRow.setValueAt(sotNm2Soti, column);
                        } else if (column == 3) {
                            // 共有フラグ名称
                            tableRow.setValueAt(billAlarmDispInfo[i].getCommonFlgNm(), column);
                        } else if (column == 4) {
                            // 対応分類
                            tableRow.setValueAt(billAlarmDispInfo[i].getTaioubunruiNm(), column);
                        }
                    }
                    tableRow.setCellStyleAt(cellStyle, column);
                }
                tableRowGroup.addTableRow(tableRow);
            }
            billKeihoList.add(tableRowGroup);
        }
        getHiddenKeihoTable().addTableRowGroups(billKeihoList);
    }


    /**
     * <p>[概 要] 警報履歴情報並び替え処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sortTable ソート対象テーブル
     */
    void sortAlarmHistoryInfo(BaseTable sortTable) {

        List group = sortTable.getSnapShotGroupRowList();
        // ソートの条件を生成
        Comparator comparator = new BillKeihoTableComparator();
        // 条件でソートを行います
        Collections.sort(group, comparator);
        // テーブルのデータを削除します
        sortTable.removeAllData();

        // 情報の再追加
        sortTable.addTableRowGroups(group);
    }


    /**
     * <p>[概 要] 定間隔計測情報の表示処理です。</p>
     * <p>[詳 細] ダブルバッファ用テーブルを更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param replyParam 定間隔計測結果取得応答パラメータ
     */
    private void regIntMeasInfoDisp(IReplyRegIntMeasResultGetParamBO replyParam) {

        SeigyoEquipExecuteMultiScrollTable seigyoEquipExecuteTable = null;
        HashMap remoteCtrlEquipActMap = null;

        // 実行ボタン押下判定
        if (executeBtnPushFlg) {
            // 遠隔制御装置実施後テーブル
            seigyoEquipExecuteTable = getHiddenAfterExeTable();
            remoteCtrlEquipActMap = remoteCtrlEquipAfterActMap;
        } else {
            // 遠隔制御装置実施前テーブル
            seigyoEquipExecuteTable = getHiddenBeforeExeTable();
            remoteCtrlEquipActMap = remoteCtrlEquipBeforeActMap;
        }
        // テーブル情報のクリア
        this.clearRemoteCtrlEquipTableInfo(seigyoEquipExecuteTable,
                                           remoteCtrlEquipActMap);

        /*
         * 警報情報行の生成
         */
        // 発生中警報情報の取得
        GenDuringAlarmInfo[] genDuringAlarmInfo = replyParam.getGenDuringAlarmInfo();
        int genDuringAlarmFlg = replyParam.getGenDuringAlarmFlg();

        // 警報ありの場合
        if (genDuringAlarmFlg == IReplyRegIntMeasResultGetParamBO.FLG_ON) {
            // 警報情報の表示処理
            //CWK2-0227PT2 修正開始
//            RegIntMeasInfoDisp.genDuringAlarmInfoDisp(replyScrInitInfoGetParam, genDuringAlarmInfo,
//                            seigyoEquipExecuteTable, remoteCtrlEquipActMap);
            RegIntMeasInfoDisp.genDuringAlarmInfoDisp(replyScrInitInfoGetParam, genDuringAlarmInfo,
                    seigyoEquipExecuteTable, remoteCtrlEquipActMap, seigyoEquipExecuteTableList);
            //CWK2-0227PT2 修正終了
        }

        /*
         * 計測情報行の生成(計測端子が有る場合のみ)
         */
        int keisokuTansiFlg = replyRegIntMeasStartParam.getKeisokuTansiFlg();
        //CWK2-0012SP 修正開始
//        if (keisokuTansiFlg == IReplyRegIntMeasStartParamBO.KEISOKUTANSI_FLG_ON) {
//
//            // 定間隔計測値情報の取得
//            RegIntMeasResultInfo[] regIntMeasResultInfo = replyParam.getRegIntMeasResultInfo();
//            for (int i = 0; i < regIntMeasResultInfo.length; i++) {
//                int keisokuErrCd = regIntMeasResultInfo[i].getKeisokuErrCd();
//                // 結果に通信異常があった場合
//                if (keisokuErrCd == KeisokuErrCdConstants.COMMUNICATION_TROUBLE) {
//                    tmpMessageId = GeneralEquipRemoteCtrlDialogMsgSetter.INFO_GET_ERROR;
//                } else if (keisokuErrCd == KeisokuErrCdConstants.REGULATION_DURING) {
//                    tmpMessageId = GeneralEquipRemoteCtrlDialogMsgSetter.REGULATION_DURING;
//                }
//            }
//            // 計測情報の表示処理
//            RegIntMeasInfoDisp.regIntMeasResultInfoDisp(replyScrInitInfoGetParam, regIntMeasResultInfo,
//                            seigyoEquipExecuteTable, remoteCtrlEquipActMap);
//        }
        if (requestLimitFlg) {
            // 要求制限エラーメッセージの表示処理
            //CWK2-0227PT2 修正開始
//            RegIntMeasInfoDisp.requestLimitErrorMessageDisp(replyRegIntMeasStartParam.getRequestLimitErrorNaiyo(),
//                    seigyoEquipExecuteTable, remoteCtrlEquipActMap);
            RegIntMeasInfoDisp.requestLimitErrorMessageDisp(replyRegIntMeasStartParam.getRequestLimitErrorNaiyo(),
                            seigyoEquipExecuteTable, remoteCtrlEquipActMap, seigyoEquipExecuteTableList);
            //CWK2-0227PT2 修正終了
        } else {
            if (keisokuTansiFlg == IReplyRegIntMeasStartParamBO.KEISOKUTANSI_FLG_ON) {
                // 定間隔計測値情報の取得
                RegIntMeasResultInfo[] regIntMeasResultInfo = replyParam.getRegIntMeasResultInfo();
                for (int i = 0; i < regIntMeasResultInfo.length; i++) {
                    int keisokuErrCd = regIntMeasResultInfo[i].getKeisokuErrCd();
                    // 結果に通信異常があった場合
                    if (keisokuErrCd == KeisokuErrCdConstants.COMMUNICATION_TROUBLE) {
                        tmpMessageId = GeneralEquipRemoteCtrlDialogMsgSetter.INFO_GET_ERROR;
                    } else if (keisokuErrCd == KeisokuErrCdConstants.REGULATION_DURING) {
                        tmpMessageId = GeneralEquipRemoteCtrlDialogMsgSetter.REGULATION_DURING;
                    }
                }
                // 計測情報の表示処理
                //CWK2-0227PT2 修正開始
//                RegIntMeasInfoDisp.regIntMeasResultInfoDisp(replyScrInitInfoGetParam, regIntMeasResultInfo,
//                        seigyoEquipExecuteTable, remoteCtrlEquipActMap);
                RegIntMeasInfoDisp.regIntMeasResultInfoDisp(replyScrInitInfoGetParam, regIntMeasResultInfo,
                                seigyoEquipExecuteTable, remoteCtrlEquipActMap, seigyoEquipExecuteTableList);
                //CWK2-0227PT2 修正終了
            }
        }
        //CWK2-0012SP 修正終了

        /*
         * エンジン・蓄電池情報行の生成
         */
        // エンジン・蓄電池運転時間情報の取得
        EngStrgbatUntenTmInfo[] engStrgbatUntenTmInfo = replyParam.getEngStrgbatUntenTmInfo();
        // 蓄電池名称情報の取得
        StrgbatNmInfo[] strgbatNmInfo = replyParam.getStrgbatNmInfo();
        // エンジン・蓄電池情報行の表示処理
        engStrgbatUntenInfoDisp(engStrgbatUntenTmInfo,
                                strgbatNmInfo,
                                seigyoEquipExecuteTable,
                                remoteCtrlEquipActMap);

        //CWK2-0227PT2 追加開始
        // テーブルに情報を追加
        seigyoEquipExecuteTable.addTableRowGroups(seigyoEquipExecuteTableList);
        //CWK2-0227PT2 追加終了

        // ファイル出力ボタン、ツールチップの活性制御
        // テーブル行数の取得
        int beforeTableRowCount = getVisibleBeforeExeTable().getTableRowCount();
        int afterTableRowCount = getVisibleAfterExeTable().getTableRowCount();
        //CWK2-0227PT2 削除開始
//        if (beforeTableRowCount == 0) {
//            // ツールチップを非活性化
//            getVisibleBeforeExeTable().setToolTipText(null);
//        }
//        if (afterTableRowCount == 0) {
//            // ツールチップを非活性化
//            getVisibleAfterExeTable().setToolTipText(null);
//        }
        //CWK2-0227PT2 削除終了

        if (beforeTableRowCount > 0
                || afterTableRowCount > 0
                || getVisibleKeihoTable().getSnapShotGroupRowList().size() > 0) {
            // 実施前情報、実施後情報、警報履歴情報のいずれかが1行以上ある場合

            // ファイル出力ボタンの活性化
            fileOutputBtn.setEnabled(true);
        } else {
            // 実施前情報、実施後情報、警報履歴情報が共に0行の場合

            // ファイル出力ボタンの非活性化
            fileOutputBtn.setEnabled(false);
        }
    }


    /**
     * <p>[概 要] エンジン・蓄電池名称情報行の表示処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param engStrgbatUntenTmInfo エンジン・蓄電池運転時間情報
     * @param strgbatNmInfo 蓄電池名称情報
     * @param seigyoEquipExecuteTable 遠隔制御装置実施テーブル
     * @param remoteCtrlEquipActMap 遠隔制御装置実施マップ
     */
    private void engStrgbatUntenInfoDisp(EngStrgbatUntenTmInfo[] engStrgbatUntenTmInfo,
                                              StrgbatNmInfo[] strgbatNmInfo,
                                              SeigyoEquipExecuteMultiScrollTable seigyoEquipExecuteTable,
                                              HashMap remoteCtrlEquipActMap) {
        //CWK2-0227PT2 追加開始
        // エンジン・蓄電池運転時間情報行数
        int engStrgbatUntenTmInfoRowCount = 0;
        // 蓄電池名称情報行数
        int strgbatNmInfoRowCount = 0;
        //CWK2-0227PT2 追加終了

        // エンジン・蓄電池運転時間情報有無、蓄電池名称情報有無をフラグに設定
        boolean engStrgbatUntenTmInfoUmFlg = false;
        boolean strgbatNmInfoUmFlg = false;

        if (engStrgbatUntenTmInfo != null) {
            engStrgbatUntenTmInfoUmFlg = true;
            //CWK2-0227PT2 追加開始
            // テーブル行数の追加
            engStrgbatUntenTmInfoRowCount = engStrgbatUntenTmInfo.length;
            //CWK2-0227PT2 追加終了
        }
        if (strgbatNmInfo != null) {
            strgbatNmInfoUmFlg = true;
            //CWK2-0227PT2 追加開始
            // テーブル行数の追加
            strgbatNmInfoRowCount = strgbatNmInfo.length;
            //CWK2-0227PT2 追加終了
        }

        if (engStrgbatUntenTmInfoUmFlg || strgbatNmInfoUmFlg) {
            // 行の初期化
            BaseTableRow tableRow = null;
            // セルスタイルの初期化
            BaseCellStyle cellStyle = null;

            //CWK2-0227PT2 修正開始
            // 行グループを生成
//            BaseTableRowGroup tableRowGroup =
//                new BaseTableRowGroup(RegIntMeasInfoDisp.SEIGYOEQUIPEXECUTETABLE_COLUMN_SIZE, 1, 0);
            BaseTableRowGroup tableRowGroup = new BaseTableRowGroup(
                    RegIntMeasInfoDisp.SEIGYOEQUIPEXECUTETABLE_COLUMN_SIZE,
                    (engStrgbatUntenTmInfoRowCount + strgbatNmInfoRowCount),
                    0);
            //CWK2-0227PT2 修正終了

            if (engStrgbatUntenTmInfoUmFlg) {

                /* エンジン・蓄電池運転時間情報 */

                //CWK2-0227PT2 削除開始
//                // エンジン・蓄電池運転時間情報行数を取得
//                int engStrgbatUntenTmInfoRowCount = engStrgbatUntenTmInfo.length;
                //CWK2-0227PT2 削除終了

                for (int i = 0; i < engStrgbatUntenTmInfoRowCount; i++) {

                    // エンジン･蓄電池種別CD
                    String engbatsbtCd = (engStrgbatUntenTmInfo[i].getEngbatsbtCd()).substring(0, 3);

                    // ログ出力
                    if (MHH.isDebug()) {
                        MHH.debug("エンジン･蓄電池種別CD [" + engbatsbtCd + "]");
                    }

                    String engStrgbatUntenTmInfoRow = null;
                    if (engbatsbtCd.equals(EngBatSbtCdConstants.ENGINE)) {

                        /* エンジン運転時間情報行の編集 */
                        // 行を生成
                        tableRow = new BaseTableRow(RegIntMeasInfoDisp.SEIGYOEQUIPEXECUTETABLE_COLUMN_SIZE);
                        // セルスタイルの取得
                        cellStyle = RegIntMeasInfoDisp.getCellStyle(true, true);
                        // 編集処理
                        engStrgbatUntenTmInfoRow = editEngineUntenTm(engStrgbatUntenTmInfo[i]);

                        // 遠隔制御装置実施情報マップの設定
                        remoteCtrlEquipActMap.put(RegIntMeasInfoDisp.CSVMAPKEY_ENGUNTENTM,
                                        engStrgbatUntenTmInfoRow.substring(16)); // ENG運転可能時間
                    } else {

                        /* 蓄電池放電残時間情報行の編集 */
                        // 行を生成
                        tableRow = new BaseTableRow(RegIntMeasInfoDisp.SEIGYOEQUIPEXECUTETABLE_COLUMN_SIZE);
                        // セルスタイルの取得
                        if (strgbatNmInfoUmFlg) {
                            cellStyle = RegIntMeasInfoDisp.getCellStyle(true, false);
                        } else {
                            cellStyle = RegIntMeasInfoDisp.getCellStyle(true, true);
                        }
                        // 編集処理
                        engStrgbatUntenTmInfoRow = editStrgbatRemainTm(engStrgbatUntenTmInfo[i]);

                        // 遠隔制御装置実施情報マップの設定
                        remoteCtrlEquipActMap.put(RegIntMeasInfoDisp.CSVMAPKEY_BATTREMAINTM,
                                        engStrgbatUntenTmInfoRow.substring(16)); // 蓄電池放電残時間
                    }

                    // 文字列の設定
                    tableRow.setValueAt(engStrgbatUntenTmInfoRow, 0);
                    // セルスタイルの設定
                    tableRow.setCellStyleAt(cellStyle, 0);

                    // エンジン・蓄電池運転時間情報行を行グループへ追加
                    tableRowGroup.addTableRow(tableRow);
                }
                // エンジン・蓄電池運転時間情報行数を遠隔制御実行テーブル行数へ設定
                seigyoEquipExecuteTable.setTableRowCount(engStrgbatUntenTmInfoRowCount);
            }

            if (strgbatNmInfoUmFlg) {

                /* 蓄電池名称情報 */

                //CWK2-0227PT2 削除開始
//                // 蓄電池名称情報行数を取得
//                int strgbatNmInfoRowCount = strgbatNmInfo.length;
                //CWK2-0227PT2 削除終了

                for (int i = 0; i < strgbatNmInfoRowCount; i++) {

                    // 行を生成
                    tableRow = new BaseTableRow(RegIntMeasInfoDisp.SEIGYOEQUIPEXECUTETABLE_COLUMN_SIZE);
                    // セルスタイルの取得
                    if (i == (strgbatNmInfoRowCount - 1)) {
                        // 最終行の場合
                        cellStyle = RegIntMeasInfoDisp.getCellStyle(false, true);
                    } else {
                        cellStyle = RegIntMeasInfoDisp.getCellStyle(false, false);
                    }

                    // 編集処理
                    String strgbatNmInfoRow = editStrgbatNm(strgbatNmInfo[i]);

                    // 文字列の設定
                    tableRow.setValueAt(strgbatNmInfoRow, 0);
                    // セルスタイルの設定
                    tableRow.setCellStyleAt(cellStyle, 0);

                    // 蓄電池名称情報行を行グループへ追加
                    tableRowGroup.addTableRow(tableRow);
                }
                // 蓄電池名称情報行数を遠隔制御実行テーブル行数へ設定
                seigyoEquipExecuteTable.setTableRowCount(strgbatNmInfoRowCount);
            }

            // 蓄電池名称(1)ツールチップテキスト、(2)マッピング用文字列を設定
            StringBuffer tooltipText = new StringBuffer();
            StringBuffer strgbatNmBf = new StringBuffer();

            tooltipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);
            if (strgbatNmInfoUmFlg) {
                for (int i = 0; i < strgbatNmInfo.length; i++) {
                    if (i == 0) {
                        // 先頭行の場合
                        tooltipText.append("蓄電池名称：");
                    } else {
                        // 先頭行以外の場合
                        tooltipText.append(RegIntMeasInfoDisp.SPACE_ZEN);
                        tooltipText.append(RegIntMeasInfoDisp.SPACE_ZEN);
                        tooltipText.append(RegIntMeasInfoDisp.SPACE_ZEN);
                        tooltipText.append(RegIntMeasInfoDisp.SPACE_ZEN);
                        tooltipText.append(RegIntMeasInfoDisp.SPACE_ZEN);
                        tooltipText.append(RegIntMeasInfoDisp.SPACE_ZEN);
                    }
                    // 蓄電池名称
                    String battNm = this.toZenHyphen(strgbatNmInfo[i].getBattNm());
                    // 蓄電池号器
                    String battGoki = this.toHanHyphen(strgbatNmInfo[i].getBattGoki());

                    // (1)ツールチップ
                    tooltipText.append(battNm);
                    tooltipText.append(RegIntMeasInfoDisp.SPACE_HAN);
                    tooltipText.append(battGoki);

                    // (2)マッピング用文字列
                    strgbatNmBf.append(battNm);
                    strgbatNmBf.append(RegIntMeasInfoDisp.SPACE_HAN);
                    strgbatNmBf.append(battGoki);

                    if (i != (strgbatNmInfo.length - 1)) {
                        // 最終行以外の場合 ⇒ 改行を挿入
                        // (1)ツールチップ
                        tooltipText.append(RegIntMeasInfoDisp.BREAK_TAG);
                        // (2)マッピング用文字列
                        strgbatNmBf.append(RegIntMeasInfoDisp.CSV_NEWLINECODE);
                    }
                }
            //CWK2-0227PT2 修正開始
//            } else {
//                tooltipText.append("蓄電池名称：");
//                tooltipText.append(RegIntMeasInfoDisp.HYPHEN_ZEN);
//            }
//            tooltipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);
//            // (1)ツールチップテキストの設定
//            seigyoEquipExecuteTable.setToolTipText(tooltipText.toString());
//
//            // (2)遠隔制御装置実施情報マップの設定
//            remoteCtrlEquipActMap.put(RegIntMeasInfoDisp.CSVMAPKEY_STRGBATTNM, strgbatNmBf.toString());
//
//            // エンジン・蓄電池運転時間情報をテーブルへ追加
//            seigyoEquipExecuteTable.compareAdditionTableRowGroup(tableRowGroup);

              tooltipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);
            }

            // 遠隔制御装置実施リストの追加
            seigyoEquipExecuteTableList.add(tableRowGroup);

            if (strgbatNmInfoUmFlg) {
                // ツールチップテキストの設定
                for (int i = 0; i < seigyoEquipExecuteTableList.size(); i++) {
                    BaseTableRowGroup group = (BaseTableRowGroup)seigyoEquipExecuteTableList.get(i);
                    //IV-V1-2-1 修正行
                    //group.addToolTipText(new JCCellRange(0, 0, Integer.MAX_VALUE, 1), tooltipText.toString());
                    group.addToolTipText(new BaseTableCellRange(0, 0, Integer.MAX_VALUE, 1), tooltipText.toString());
                }
            }
            // 遠隔制御装置実施情報マップの設定
            remoteCtrlEquipActMap.put(RegIntMeasInfoDisp.CSVMAPKEY_STRGBATTNM, strgbatNmBf.toString());
            //CWK2-0227PT2 修正終了

            // v3_1-99 削除開始
            //// エンジン・蓄電池運転時間情報の表示行(減算タイマー対象)を設定
            //engStrgbatUpdateRow = seigyoEquipExecuteTable.getSnapShotGroupRowList().size() - 1;
            // v3_1-99 削除終了
        }
    }


    /**
     * <p>[概 要] エンジン運転時間の編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param engStrgbatUntenTmInfo エンジン・蓄電池運転時間情報
     * @return 編集文字列
     */
    private String editEngineUntenTm(EngStrgbatUntenTmInfo engStrgbatUntenTmInfo) {

        // v3_1-99 削除開始
        //// 装置状態
        //int souchiCond = engStrgbatUntenTmInfo.getSouchiCond();
        // v3_1-99 削除終了
        // 時間名称
        String timeNm = engStrgbatUntenTmInfo.getTimeNm();
        timeNm = StringUtil.rightPadding(timeNm, RegIntMeasInfoDisp.SPACE_ZEN, 20);
        // v3_1-99 削除開始
        // 運転時間(残時間)
        //long dateDiff = engStrgbatUntenTmInfo.getDateDiff();
        // v3_1-99 削除終了

        // 運転可能初期時間
        long untenImTm = engStrgbatUntenTmInfo.getUntenImTm();
        // v3_1-99 削除開始
        //// 算出不能名称
        //String calculateImpNm = engStrgbatUntenTmInfo.getCalculateImpNm();
        // v3_1-99 削除終了
        //CWK2-0184PT2 追加開始
        long keihoId = engStrgbatUntenTmInfo.getKeihoId();
        //CWK2-0184PT2 追加終了

        // ログ出力
        if (MHH.isDebug()) {
            // v3_1-99 削除行
            //MHH.debug("エンジン　運転時間(残時間(ミリ秒)) [" + dateDiff + "]");
            MHH.debug("エンジン　運転可能初期時間(ミリ秒) [" + untenImTm * 60 * 1000 + "]");
            // v3_1-99 削除開始
            //MHH.debug("エンジン　CL運転可能時間(ミリ秒) [" + engClientMaintainUntenTm + "]");
            //MHH.debug("エンジン　CL運転経過計測時間(ミリ秒) [" + engUntenPassTm + "]");
            // v3_1-99 削除終了
            //CWK2-0184PT2 追加開始
            MHH.debug("エンジン　警報ID [" + keihoId + "]");
            MHH.debug("エンジン　CL警報ID [" + engClientMaintainKeihoId + "]");
            //CWK2-0184PT2 追加終了
        }

        // エンジン運転時間情報文字列の編集
        StringBuffer engineUntenInfo = new StringBuffer();
        engineUntenInfo.append(RegIntMeasInfoDisp.SPACE_ZEN);
        engineUntenInfo.append(RegIntMeasInfoDisp.SPACE_ZEN);
        engineUntenInfo.append(RegIntMeasInfoDisp.SPACE_ZEN);
        engineUntenInfo.append(RegIntMeasInfoDisp.SPACE_ZEN);
        engineUntenInfo.append(RegIntMeasInfoDisp.SPACE_HAN);
        engineUntenInfo.append(timeNm);
        engineUntenInfo.append(RegIntMeasInfoDisp.SPACE_HAN);

        if (untenImTm != NullValueConstants.INT_NULL) {
            /* 1. 運転時間の編集 */

            // v3_1-99 削除開始
            //if (souchiCond == SouchiCondConstants.STOP) {
            //
            //    /*
            //     * ・装置状態が 停止中 の場合
            //     */
            //    if (MHH.isDebug()) {
            //        MHH.debug("装置状態[停止中](残時間ＭＡＸ)を表示");
            //    }
            //    engineUntenInfo.append(editUntnTm(untenImTm * 60 * 1000));
            //
            //    if (engUntenTmUpdTimerFlg == UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_START) {
            //        if (MHH.isDebug()) {
            //            MHH.debug("タイマ：停止、CL運転経過時間：クリア");
            //        }
            //        // 運転時間更新タイマーが起動中の場合 ⇒ タイマー停止
            //        engUntenTmUpdTimerStop(true);
            //    }
            //
            //} else if (souchiCond == SouchiCondConstants.RUNNING) {
            //
            //    /*
            //     * ・装置状態が 運転中 の場合
            //     */
            //    if (engUntenTmUpdTimerFlg == UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_START) {
            //        //CWK2-0184PT2 修正開始
//          //          // ログ出力
//          //          if (MHH.isDebug()) {
//          //              MHH.debug("装備状態[運転中] かつ タイマ起動中 ⇒ (CL運転可能時間 - CL運転経過計測時間)を表示");
//          //          }
//          //          dateDiff = engClientMaintainUntenTm - engUntenPassTm;
            //
            //        if (keihoId == NullValueConstants.LONG_NULL
            //                || engClientMaintainKeihoId == NullValueConstants.LONG_NULL) {
            //            // ログ出力
            //            if (MHH.isDebug()) {
            //                MHH.debug("装備状態[運転中] かつ (警報ID未設定 または CL警報ID未設定)"
            //                        + " ⇒ SV取得運転可能時間を表示");
            //            }
            //            dateDiff = (dateDiff < 0) ? 0 : dateDiff;
            //            engClientMaintainUntenTm = dateDiff;
            //            engClientMaintainKeihoId = keihoId;
            //            engUntenTmUpdTimerStop(true);
            //        } else {
            //            if (keihoId == engClientMaintainKeihoId) {
            //                // ログ出力
            //                if (MHH.isDebug()) {
            //                    MHH.debug("装備状態[運転中] かつ タイマ起動中 かつ 警報IDの変更無"
            //                            + " ⇒ (CL運転可能時間 - CL運転経過計測時間)を表示");
            //                }
            //                dateDiff = engClientMaintainUntenTm - engUntenPassTm;
            //
            //            } else {
            //                // ログ出力
            //                if (MHH.isDebug()) {
            //                    MHH.debug("装備状態[運転中] かつ タイマ起動中 かつ 警報IDの変更有"
            //                            + " ⇒ SV取得運転可能時間を表示");
            //                }
            //                dateDiff = (dateDiff < 0) ? 0 : dateDiff;
            //                engClientMaintainUntenTm = dateDiff;
            //                engClientMaintainKeihoId = keihoId;
            //                engUntenTmUpdTimerStop(true);
            //            }
            //        }
            //        //CWK2-0184PT2 修正終了
            //
            //    } else {
            //        // 運転時間更新タイマーが起動していない場合 ⇒ クライアント保持運転時間に取得データを設定
            //        // ログ出力
            //        if (MHH.isDebug()) {
            //            MHH.debug("装備状態[運転中] かつ タイマ初期・停止 ⇒ SV取得運転可能時間を表示");
            //        }
            //        dateDiff = (dateDiff < 0) ? 0 : dateDiff;
            //        engClientMaintainUntenTm = dateDiff;
            //        //CWK2-0184PT2 追加開始
            //        engClientMaintainKeihoId = keihoId;
            //        //CWK2-0184PT2 追加終了
            //    }
            //    // 取得データを編集
            //    engineUntenInfo.append(editUntnTm(dateDiff));
            //
            //    if (engUntenTmUpdTimerFlg != UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_START) {
            //        // 運転時間更新タイマーが起動していない場合 ⇒ タイマー起動
            //        if (MHH.isDebug()) {
            //            MHH.debug("タイマ：運転、運転経過時間：起動時のみクリア");
            //        }
            //        engUntenTmUpdTimerStart(true);
            //    }
            //} else if (souchiCond == SouchiCondConstants.RUNNING_UNKNOWN) {
            //
            //    /*
            //     * ・装置状態が 時刻不明 の場合
            //     */
            //    if (MHH.isDebug()) {
            //        MHH.debug("装置状態[時刻不明]");
            //    }
            //    // 算出不能名称の編集
            //    engineUntenInfo.append(calculateImpNm);
            //    if (engUntenTmUpdTimerFlg == UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_START) {
            //        // 運転時間更新タイマーが起動中の場合 ⇒ タイマー停止
            //        engUntenTmUpdTimerStop(true);
            //    }
            //}
            // v3_1-99 削除終了
            /* 2. 運転可能初期時間の編集 */
            // v3_1-99 削除開始
            //engineUntenInfo.append(RegIntMeasInfoDisp.SPACE_HAN);
            //engineUntenInfo.append(RegIntMeasInfoDisp.SLASH_ZEN);
            //engineUntenInfo.append(RegIntMeasInfoDisp.SPACE_HAN);
            // v3_1-99 削除終了
            engineUntenInfo.append(editUntnTm(untenImTm * 60 * 1000));

        } else {
            // 運転可能初期時間が未設定の場合

            // v3_1-99 削除開始
            //if (souchiCond == SouchiCondConstants.STOP) {
            //    // 装置状態が停止中の場合
            //    if (engUntenTmUpdTimerFlg == UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_START) {
            //        if (MHH.isDebug()) {
            //            MHH.debug("タイマ：停止、CL経過時間：クリア");
            //        }
            //        // 運転時間更新タイマーが起動中の場合 ⇒ タイマー停止
            //        engUntenTmUpdTimerStop(true);
            //    }
            //    //CWK2-0184PT2 追加開始
            //    engineUntenInfo.append(RegIntMeasInfoDisp.HYPHEN_ZEN);
            //    //CWK2-0184PT2 追加開始
            //
            ////CWK2-0184PT2 削除開始
//          //  } else if (souchiCond == SouchiCondConstants.RUNNING) {
//          //      // 装置状態が運転中の場合
//          //      if (engUntenTmUpdTimerFlg != UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_START) {
//          //          // 運転時間更新タイマーが起動していない場合 ⇒ タイマー起動
//          //          if (MHH.isDebug()) {
//          //              MHH.debug("タイマ：運転、運転経過時間：起動時のみクリア");
//          //          }
//          //          dateDiff = (dateDiff < 0) ? 0 : dateDiff;
//          //          engClientMaintainUntenTm = dateDiff;
//          //          engUntenTmUpdTimerStart(true);
//          //      }
            ////CWK2-0184PT2 削除終了
            //} else if (souchiCond == SouchiCondConstants.RUNNING_UNKNOWN) {
            //    // 装置状態が時刻不明の場合
            //    if (engUntenTmUpdTimerFlg == UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_START) {
            //        // 運転時間更新タイマーが起動中の場合 ⇒ タイマー停止
            //        engUntenTmUpdTimerStop(true);
            //    }
            //    //CWK2-0184PT2 追加開始
            //    engineUntenInfo.append(calculateImpNm);
            //    //CWK2-0184PT2 追加開始
            //}
            ////CWK2-0184PT2 削除開始
            ////engineUntenInfo.append(RegIntMeasInfoDisp.HYPHEN_ZEN);
            ////CWK2-0184PT2 削除終了
            //engineUntenInfo.append(RegIntMeasInfoDisp.SPACE_HAN);
            //engineUntenInfo.append(RegIntMeasInfoDisp.SLASH_ZEN);
            //engineUntenInfo.append(RegIntMeasInfoDisp.SPACE_HAN);
            // v3_1-99 削除終了
            engineUntenInfo.append(RegIntMeasInfoDisp.HYPHEN_ZEN);
        }

        return engineUntenInfo.toString();
    }


    /**
     * <p>[概 要] 蓄電池放電残時間の編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param engStrgbatUntenTmInfo エンジン・蓄電池運転時間情報
     * @return 編集文字列
     */
    private String editStrgbatRemainTm(EngStrgbatUntenTmInfo engStrgbatUntenTmInfo) {

        // v3_1-99 削除開始
        //// 装置状態
        //int souchiCond = engStrgbatUntenTmInfo.getSouchiCond();
        // v3_1-99 削除終了
        // 時間名称
        String timeNm = engStrgbatUntenTmInfo.getTimeNm();
        timeNm = StringUtil.rightPadding(timeNm, RegIntMeasInfoDisp.SPACE_ZEN, 20);
        // v3_1-99 削除開始
        //// 運転時間(残時間)
        //long dateDiff = engStrgbatUntenTmInfo.getDateDiff();
        //if (dateDiff == NullValueConstants.LONG_NULL) {
        //    dateDiff = 0;
        //}
        // v3_1-99 削除終了
        // 運転可能初期時間
        long untenImTm = engStrgbatUntenTmInfo.getUntenImTm();
        // v3_1-99 削除開始
        //// 算出不能名称
        //String calculateImpNm = engStrgbatUntenTmInfo.getCalculateImpNm();
        // v3_1-99 削除終了
        //CWK2-0184PT2 追加開始
        long keihoId = engStrgbatUntenTmInfo.getKeihoId();
        //CWK2-0184PT2 追加終了

        // ログ出力
        if (MHH.isDebug()) {
            // v3_1-99 削除行
            //MHH.debug("蓄電池　運転時間(残時間(ミリ秒)) [" + dateDiff + "]");
            MHH.debug("蓄電池　運転可能初期時間(ミリ秒) [" + untenImTm * 60 * 1000 + "]");
            // v3_1-99 削除開始
            //MHH.debug("蓄電池　CL運転可能時間(ミリ秒) [" + battClientMaintainUntenTm + "]");
            //MHH.debug("蓄電池　CL運転経過計測時間(ミリ秒) [" + battUntenPassTm + "]");
            // v3_1-99 削除終了
            //CWK2-0184PT2 追加開始
            MHH.debug("蓄電池　警報ID [" + keihoId + "]");
            MHH.debug("蓄電池　CL警報ID [" + battClientMaintainKeihoId + "]");
            //CWK2-0184PT2 追加終了
        }

        // 蓄電池放電残時間情報文字列の編集
        StringBuffer strgbatRemainInfo = new StringBuffer();
        strgbatRemainInfo.append(RegIntMeasInfoDisp.SPACE_ZEN);
        strgbatRemainInfo.append(RegIntMeasInfoDisp.SPACE_ZEN);
        strgbatRemainInfo.append(RegIntMeasInfoDisp.SPACE_ZEN);
        strgbatRemainInfo.append(RegIntMeasInfoDisp.SPACE_ZEN);
        strgbatRemainInfo.append(RegIntMeasInfoDisp.SPACE_HAN);
        strgbatRemainInfo.append(timeNm);
        strgbatRemainInfo.append(RegIntMeasInfoDisp.SPACE_HAN);

        if (untenImTm != NullValueConstants.INT_NULL) {
            /* 1. 放電残時間の編集 */

            // v3_1-99 削除開始
            //if (souchiCond == SouchiCondConstants.STOP) {
            //
            //    /*
            //     * ・装置状態が 停止中 の場合
            //     */
            //    if (MHH.isDebug()) {
            //        MHH.debug("装置状態[停止中](残時間ＭＡＸ)を表示");
            //    }
            //    strgbatRemainInfo.append(editUntnTm(untenImTm * 60 * 1000));
            //
            //    if (battUntenTmUpdTimerFlg == UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_START) {
            //        if (MHH.isDebug()) {
            //            MHH.debug("タイマ：停止、CL運転経過計測開始時間：クリア");
            //        }
            //        // 放電残時間更新タイマーが起動中の場合 ⇒ タイマー停止
            //        battUntenTmUpdTimerStop(true);
            //    }
            //
            //} else if (souchiCond == SouchiCondConstants.RUNNING) {
            //
            //    /*
            //     * ・装置状態が 運転中 の場合
            //     */
            //    if (battUntenTmUpdTimerFlg == UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_START) {
            //        //CWK2-0184PT2 修正開始
//          //          // ログ出力
//          //          if (MHH.isDebug()) {
//          //              MHH.debug("装備状態[運転中] かつ タイマ起動中 ⇒ (CL運転可能時間 - CL運転経過計測時間)を表示");
//          //          }
//          //          dateDiff = battClientMaintainUntenTm - battUntenPassTm;
            //
            //        if (keihoId == NullValueConstants.LONG_NULL
            //                || battClientMaintainKeihoId == NullValueConstants.LONG_NULL) {
            //            // ログ出力
            //            if (MHH.isDebug()) {
            //                MHH.debug("装備状態[運転中] かつ (警報ID未設定 または CL警報ID未設定)"
            //                        + " ⇒ SV取得運転可能時間を表示");
            //            }
            //            dateDiff = (dateDiff < 0) ? 0 : dateDiff;
            //            battClientMaintainUntenTm = dateDiff;
            //            battClientMaintainKeihoId = keihoId;
            //            battUntenTmUpdTimerStop(true);
            //        } else {
            //            if (keihoId == battClientMaintainKeihoId) {
            //                // ログ出力
            //                if (MHH.isDebug()) {
            //                    MHH.debug("装備状態[運転中] かつ タイマ起動中 かつ 警報IDの変更無"
            //                            + " ⇒ (CL運転可能時間 - CL運転経過計測時間)を表示");
            //                }
            //                dateDiff = battClientMaintainUntenTm - battUntenPassTm;
            //
            //            } else {
            //                // ログ出力
            //                if (MHH.isDebug()) {
            //                    MHH.debug("装備状態[運転中] かつ タイマ起動中 かつ 警報IDの変更有"
            //                            + " ⇒ SV取得運転可能時間を表示");
            //                }
            //                dateDiff = (dateDiff < 0) ? 0 : dateDiff;
            //                battClientMaintainUntenTm = dateDiff;
            //                battClientMaintainKeihoId = keihoId;
            //                battUntenTmUpdTimerStop(true);
            //            }
            //        }
            //        //CWK2-0184PT2 修正終了
            //
            //    } else {
            //        // 運転時間更新タイマーが起動していない場合 ⇒ クライアント保持運転時間に取得データを設定
            //        // ログ出力
            //        if (MHH.isDebug()) {
            //            MHH.debug("装備状態[運転中] かつ タイマ初期・停止 ⇒ SV運転可能時間を表示");
            //        }
            //        dateDiff = (dateDiff < 0) ? 0 : dateDiff;
            //        battClientMaintainUntenTm = dateDiff;
            //        //CWK2-0184PT2 追加開始
            //        battClientMaintainKeihoId = keihoId;
            //        //CWK2-0184PT2 追加終了
            //    }
            //    // 取得データを編集
            //    strgbatRemainInfo.append(editUntnTm(dateDiff));
            //
            //    if (battUntenTmUpdTimerFlg != UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_START) {
            //        if (MHH.isDebug()) {
            //            MHH.debug("タイマ：運転、CL運転経過計測開始時間：運転開始時のみクリア");
            //        }
            //        // 運転時間更新タイマーが起動していない場合 ⇒ タイマー起動
            //        battUntenTmUpdTimerStart(true);
            //    }
            //
            //} else if (souchiCond == SouchiCondConstants.RUNNING_UNKNOWN) {
            //    // ログ出力
            //    if (MHH.isDebug()) {
            //        MHH.debug("装置状態[時刻不明]");
            //    }
            //
            //    /*
            //     * ・装置状態が 時刻不明中 の場合
            //     */
            //    // 算出不能名称の編集
            //    strgbatRemainInfo.append(calculateImpNm);
            //    if (battUntenTmUpdTimerFlg == UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_START) {
            //        if (MHH.isDebug()) {
            //            MHH.debug("タイマ：停止、CL運転経過計測開始時間：クリア");
            //        }
            //        // 放電残時間更新タイマーが起動中の場合 ⇒ タイマー停止
            //        battUntenTmUpdTimerStop(true);
            //    }
            //}
            // v3_1-99 削除終了

            /* 2. 運転可能初期時間の編集 */
            // v3_1-99 削除開始
            //strgbatRemainInfo.append(RegIntMeasInfoDisp.SPACE_HAN);
            //strgbatRemainInfo.append(RegIntMeasInfoDisp.SLASH_ZEN);
            //strgbatRemainInfo.append(RegIntMeasInfoDisp.SPACE_HAN);
            // v3_1-99 削除終了
            strgbatRemainInfo.append(editUntnTm(untenImTm * 60 * 1000));

        } else {
            // 運転可能初期時間が未設定の場合

            // v3_1-99 削除開始
            //if (souchiCond == SouchiCondConstants.STOP) {
            //    // 装置状態が停止中の場合
            //    if (battUntenTmUpdTimerFlg == UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_START) {
            //        if (MHH.isDebug()) {
            //            MHH.debug("タイマ：停止、CL運転経過計測開始時間：保持");
            //        }
            //        // 放電残時間更新タイマーが起動中の場合 ⇒ タイマー停止
            //        battUntenTmUpdTimerStop(true);
            //    }
            //    //CWK2-0184PT2 追加開始
            //    strgbatRemainInfo.append(RegIntMeasInfoDisp.HYPHEN_ZEN);
            //    //CWK2-0184PT2 追加終了
            //
            ////CWK2-0184PT2 削除開始
//          //  } else if (souchiCond == SouchiCondConstants.RUNNING) {
//          //      // 装置状態が運転中の場合
//          //      if (battUntenTmUpdTimerFlg != UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_START) {
//          //          if (MHH.isDebug()) {
//          //              MHH.debug("タイマ：運転、CL運転経過計測開始時間：運転開始時のみクリア");
//          //          }
//          //          dateDiff = (dateDiff < 0) ? 0 : dateDiff;
//          //          battClientMaintainUntenTm = dateDiff;
//          //          // 運転時間更新タイマーが起動していない場合 ⇒ タイマー起動
//          //          battUntenTmUpdTimerStart(true);
//          //      }
            ////CWK2-0184PT2 削除終了
            //} else if (souchiCond == SouchiCondConstants.RUNNING_UNKNOWN) {
            //    // 装置状態が時刻不明の場合
            //    if (battUntenTmUpdTimerFlg == UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_START) {
            //        if (MHH.isDebug()) {
            //            MHH.debug("タイマ：停止、CL運転経過計測開始時間：クリア");
            //        }
            //        // 放電残時間更新タイマーが起動中の場合 ⇒ タイマー停止
            //        battUntenTmUpdTimerStop(true);
            //    }
            //    //CWK2-0184PT2 追加開始
            //    strgbatRemainInfo.append(calculateImpNm);
            //    //CWK2-0184PT2 追加終了
            //}
            ////CWK2-0184PT2 削除開始
            ////strgbatRemainInfo.append(RegIntMeasInfoDisp.HYPHEN_ZEN);
            ////CWK2-0184PT2 削除終了
            //strgbatRemainInfo.append(RegIntMeasInfoDisp.SPACE_HAN);
            //strgbatRemainInfo.append(RegIntMeasInfoDisp.SLASH_ZEN);
            //strgbatRemainInfo.append(RegIntMeasInfoDisp.SPACE_HAN);
            // v3_1-99 削除終了
            strgbatRemainInfo.append(RegIntMeasInfoDisp.HYPHEN_ZEN);
        }

        return strgbatRemainInfo.toString();
    }


    /**
     * <p>[概 要] 運転時間(残時間)の編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param untenImTm 運転時間(残時間(ミリ秒))
     * @return 編集文字列
     */
    private String editUntnTm(long untenImTm) {

        // 負の場合は０を設定
        double dblUntenImTm = (untenImTm < 0) ? 0 : untenImTm;
        // ミリ秒を分単位に変換(秒以下を切り上げ)
        untenImTm = (long)Math.ceil(dblUntenImTm / (60 * 1000));

        StringBuffer bf = new StringBuffer();
        String hours = Long.toString(untenImTm / 60);
        String minutes = Long.toString(untenImTm % 60);
        minutes = StringUtil.leftPadding(minutes, RegIntMeasInfoDisp.ZERO, 2);
        bf.append(hours);
        bf.append(RegIntMeasInfoDisp.STR_JIKAN);
        bf.append(minutes);
        bf.append(RegIntMeasInfoDisp.STR_HUN);

        return bf.toString();
    }


    /**
     * <p>[概 要] 蓄電池名称情報の編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strgbatNmInfo 蓄電池名称情報
     * @return 編集文字列
     */
    private String editStrgbatNm(StrgbatNmInfo strgbatNmInfo) {

        // 蓄電池名称の編集
        String battNm = this.toZenHyphen(strgbatNmInfo.getBattNm());
        // 蓄電池名称のバイト数取得
        int battNmlength = (battNm.getBytes()).length;

        // 蓄電池号器の編集
        String battGoki = null;
        if (battNmlength > 60) {
            // 蓄電池名称が60バイトより大きい場合
            battNm = battNm.substring(0, 30);
            battGoki = RegIntMeasInfoDisp.THREE_DOT_LEADER;

        } else {
            // 蓄電池名称が60バイト以下の場合
            battNm = StringUtil.rightPadding(battNm, RegIntMeasInfoDisp.SPACE_HAN, 60);
            battGoki = this.toHanHyphen(strgbatNmInfo.getBattGoki());
            if (!battGoki.equals(RegIntMeasInfoDisp.HYPHEN_HAN)) {
                battGoki = StringUtil.leftPadding(battGoki, RegIntMeasInfoDisp.SPACE_HAN, 4);
            }
        }

        // 蓄電池名称情報文字列
        StringBuffer strgbatNmInfoRow = new StringBuffer();
        strgbatNmInfoRow.append(RegIntMeasInfoDisp.SPACE_ZEN);
        strgbatNmInfoRow.append(RegIntMeasInfoDisp.SPACE_ZEN);
        strgbatNmInfoRow.append(RegIntMeasInfoDisp.SPACE_ZEN);
        strgbatNmInfoRow.append(RegIntMeasInfoDisp.SPACE_ZEN);
        strgbatNmInfoRow.append(RegIntMeasInfoDisp.SPACE_HAN);
        strgbatNmInfoRow.append(battNm);
        strgbatNmInfoRow.append(RegIntMeasInfoDisp.SPACE_HAN);
        strgbatNmInfoRow.append(battGoki);

        return strgbatNmInfoRow.toString();
    }


    /**
     * <p>[概 要] 並び替えボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 並び替えボタン
     */
    private BaseButton getRowChangeBtn() {

        if (rowChangeBtn == null) {
            //CWK2-0230SI4 修正開始
            //rowChangeBtn = new BaseButton("並び替え");
            rowChangeBtn = new BaseButton("並べ替え");
            //CWK2-0230SI4 修正終了
            rowChangeBtn.setLocation(12, 12);
            rowChangeBtn.setSize(110, 25);
            rowChangeBtn.setEnabled(false);
            rowChangeBtn.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    rowChangeBtnActnPerformed(e);
                }
            });
        }
        return rowChangeBtn;
    }


    /**
     * <p>[概 要] 並び替えボタンのアクションイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void rowChangeBtnActnPerformed(ActionEvent e) {

        // 並べ替え条件入力画面を生成
        sortCondInputCL = new SortCondInputCL(this, LIST_ITEM_VALUE);
        // 並べ替え条件入力画面を表示
        sortCondInputCL.displaySortCondInput();
    }


    /**
     * <p>[概 要] ファイル出力ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton ファイル出力ボタン
     */
    private BaseButton getFileOutputBtn() {

        if (fileOutputBtn == null) {
            fileOutputBtn = new BaseButton("ファイル出力");
            fileOutputBtn.setLocation(135, 12);
            fileOutputBtn.setSize(110, 25);
            fileOutputBtn.setEnabled(false);
            fileOutputBtn.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    fileOutputBtnActnPerformed(e);
                }
            });

        }
        return fileOutputBtn;
    }


    /**
     * <p>[概 要] ファイル出力ボタンのアクションイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void fileOutputBtnActnPerformed(ActionEvent event) {

        try {
            /* 1. 遠隔制御装置情報 */

            List remoteCtrlEquipList = new ArrayList();

            // (1). ビル・設備情報の追加
            remoteCtrlEquipList.add(Arrays.asList(CSV_BILLEQUIP_HEADER));

            // ビルランクの編集
            int blrankCd = billEquipRelInfo.getBlrankCdKikiBill();
            String blrankNm = billEquipRelInfo.getBlrankNmMultipurpCode();
            String blrank = this.editBlrankNm(blrankCd, blrankNm);

            // ビル読み仮名の編集
            String billKnm = toZenHyphen(billEquipRelInfo.getBillKnmKikiBill());

            // 設備名・号器の編集
            String sotNm1 = this.toZenHyphen(billEquipRelInfo.getSotNm1Soti());
            String sotNm2 = StringUtil.toEmptyString(billEquipRelInfo.getSotNm2Soti());
            String goki = this.toHanHyphen(billEquipRelInfo.getGokiSoti());

            // ビル状態の編集
            int reSikenFlg = replyScrInitInfoGetParam.getBillDisp1();
            int keihoMskcFlg = replyScrInitInfoGetParam.getBillDisp2();
            String billDisp1 = "";
            String billDisp2 = "";
            if (reSikenFlg == ReSikenFlgConstants.FLAG_ON) {
                billDisp1 = "有";
            }
            if (keihoMskcFlg == KeihoMskcFlgConstants.MASK) {
                billDisp2 = "マスク中";
            }

            List billEquipDataList = new ArrayList();
            billEquipDataList.add(billEquipRelInfo.getSitenNmSiten()); // エリア
            billEquipDataList.add(billEquipRelInfo.getEigyoNmEigyo()); // 県域
            billEquipDataList.add(billEquipRelInfo.getScNmSc()); // サービスセンタ
            billEquipDataList.add(blrank); // ビルランク
            billEquipDataList.add(billEquipRelInfo.getBillNmKikiBill()); // ビル
            billEquipDataList.add(billKnm); // ビル読み仮名
            billEquipDataList.add(billEquipRelInfo.getSisnkaiNmSisnKaiA()); // ビル資産管理会社名称
            billEquipDataList.add(billEquipRelInfo.getSotignNmSotign()); // 設備群
            billEquipDataList.add(billEquipRelInfo.getFloorNmStFoor()); // フロア
            billEquipDataList.add(billEquipRelInfo.getSisnkaiNmSisnKaiB()); // 設備資産管理会社
            billEquipDataList.add(sotNm1); // 設備名（共有）
            billEquipDataList.add(sotNm2); // 設備名（個別）
            billEquipDataList.add(goki); // 号器
            billEquipDataList.add(billEquipRelInfo.getSisnjgshNmSisnJgsh()); // 設備資産管理事業所
            billEquipDataList.add(billDisp1); // ビル状態（入居）
            billEquipDataList.add(billDisp2); // マスク情報（警報）

            remoteCtrlEquipList.add(billEquipDataList);

            // (2). 遠隔制御装置実施前情報の追加
            remoteCtrlEquipList.add(Arrays.asList(new String[]{""}));
            remoteCtrlEquipList.add(Arrays.asList(CSV_REMOTECTRLEQUIP_BEFOREACT_HEADER));
            remoteCtrlEquipList.add(Arrays.asList(CSV_REMOTECTRLEQUIP_HEADER));

            if (remoteCtrlEquipBeforeActMap.size() > 0) {
                List remoteCtrlEquipBeforeActList = new ArrayList();

                remoteCtrlEquipBeforeActList.add(StringUtil.toEmptyString(
                   (String)remoteCtrlEquipBeforeActMap.get(RegIntMeasInfoDisp.CSVMAPKEY_KHATUDT))); // 警報発生日時
                remoteCtrlEquipBeforeActList.add(StringUtil.toEmptyString(
                   (String)remoteCtrlEquipBeforeActMap.get(RegIntMeasInfoDisp.CSVMAPKEY_KEIHOSBTNM))); // 警報種別
                remoteCtrlEquipBeforeActList.add(StringUtil.toEmptyString(
                   (String)remoteCtrlEquipBeforeActMap.get(RegIntMeasInfoDisp.CSVMAPKEY_KEIHOUNM))); // 警報内容
                remoteCtrlEquipBeforeActList.add(StringUtil.toEmptyString(
                   (String)remoteCtrlEquipBeforeActMap.get(RegIntMeasInfoDisp.CSVMAPKEY_TAIOUBUNRUINM))); // 対応分類
                remoteCtrlEquipBeforeActList.add(StringUtil.toEmptyString(
                   (String)remoteCtrlEquipBeforeActMap.get(RegIntMeasInfoDisp.CSVMAPKEY_COMMONALARMVAL))); // 共有フラグ
                remoteCtrlEquipBeforeActList.add(StringUtil.toEmptyString(
                   (String)remoteCtrlEquipBeforeActMap.get(RegIntMeasInfoDisp.CSVMAPKEY_KEISOKUNM))); // 計測値名称
                remoteCtrlEquipBeforeActList.add(StringUtil.toEmptyString(
                   (String)remoteCtrlEquipBeforeActMap.get(RegIntMeasInfoDisp.CSVMAPKEY_KEISOKU))); // 計測値
                remoteCtrlEquipBeforeActList.add(StringUtil.toEmptyString(
                   (String)remoteCtrlEquipBeforeActMap.get(RegIntMeasInfoDisp.CSVMAPKEY_SETTEIVAL))); // 検出値/設定値
                remoteCtrlEquipBeforeActList.add(StringUtil.toEmptyString(
                   (String)remoteCtrlEquipBeforeActMap.get(RegIntMeasInfoDisp.CSVMAPKEY_ENGUNTENTM))); // ENG運転可能時間
                remoteCtrlEquipBeforeActList.add(StringUtil.toEmptyString(
                   (String)remoteCtrlEquipBeforeActMap.get(RegIntMeasInfoDisp.CSVMAPKEY_BATTREMAINTM))); // 蓄電池放電残時間
                remoteCtrlEquipBeforeActList.add(StringUtil.toEmptyString(
                   (String)remoteCtrlEquipBeforeActMap.get(RegIntMeasInfoDisp.CSVMAPKEY_STRGBATTNM))); // 蓄電池名称

                remoteCtrlEquipList.add(remoteCtrlEquipBeforeActList);
            }

            // (3). 遠隔制御装置実施後情報の追加
            remoteCtrlEquipList.add(Arrays.asList(new String[]{""}));
            remoteCtrlEquipList.add(Arrays.asList(CSV_REMOTECTRLEQUIP_AFTERACT_HEADER));
            remoteCtrlEquipList.add(Arrays.asList(CSV_REMOTECTRLEQUIP_HEADER));

            if (remoteCtrlEquipAfterActMap.size() > 0) {
                List remoteCtrlEquipAfterActList = new ArrayList();

                remoteCtrlEquipAfterActList.add(StringUtil.toEmptyString(
                   (String)remoteCtrlEquipAfterActMap.get(RegIntMeasInfoDisp.CSVMAPKEY_KHATUDT))); // 警報発生日時
                remoteCtrlEquipAfterActList.add(StringUtil.toEmptyString(
                   (String)remoteCtrlEquipAfterActMap.get(RegIntMeasInfoDisp.CSVMAPKEY_KEIHOSBTNM))); // 警報種別
                remoteCtrlEquipAfterActList.add(StringUtil.toEmptyString(
                   (String)remoteCtrlEquipAfterActMap.get(RegIntMeasInfoDisp.CSVMAPKEY_KEIHOUNM))); // 警報内容
                remoteCtrlEquipAfterActList.add(StringUtil.toEmptyString(
                   (String)remoteCtrlEquipAfterActMap.get(RegIntMeasInfoDisp.CSVMAPKEY_TAIOUBUNRUINM))); // 対応分類
                remoteCtrlEquipAfterActList.add(StringUtil.toEmptyString(
                   (String)remoteCtrlEquipAfterActMap.get(RegIntMeasInfoDisp.CSVMAPKEY_COMMONALARMVAL))); // 共有フラグ
                remoteCtrlEquipAfterActList.add(StringUtil.toEmptyString(
                   (String)remoteCtrlEquipAfterActMap.get(RegIntMeasInfoDisp.CSVMAPKEY_KEISOKUNM))); // 計測値名称
                remoteCtrlEquipAfterActList.add(StringUtil.toEmptyString(
                   (String)remoteCtrlEquipAfterActMap.get(RegIntMeasInfoDisp.CSVMAPKEY_KEISOKU))); // 計測値
                remoteCtrlEquipAfterActList.add(StringUtil.toEmptyString(
                   (String)remoteCtrlEquipAfterActMap.get(RegIntMeasInfoDisp.CSVMAPKEY_SETTEIVAL))); // 検出値/設定値
                remoteCtrlEquipAfterActList.add(StringUtil.toEmptyString(
                   (String)remoteCtrlEquipAfterActMap.get(RegIntMeasInfoDisp.CSVMAPKEY_ENGUNTENTM))); // ENG運転可能時間
                remoteCtrlEquipAfterActList.add(StringUtil.toEmptyString(
                   (String)remoteCtrlEquipAfterActMap.get(RegIntMeasInfoDisp.CSVMAPKEY_BATTREMAINTM))); // 蓄電池放電残時間
                remoteCtrlEquipAfterActList.add(StringUtil.toEmptyString(
                   (String)remoteCtrlEquipAfterActMap.get(RegIntMeasInfoDisp.CSVMAPKEY_STRGBATTNM))); // 蓄電池名称

                remoteCtrlEquipList.add(remoteCtrlEquipAfterActList);
            }

            // ファイル出力
            String remoteCtrlEquipFileName = FileNameMaker.makeCsvFileName(CSV_REMOTECTRLEQUIP_FILENAME);
            CsvHelper.saveFile(remoteCtrlEquipList, this, remoteCtrlEquipFileName);

            /* 2. ビル表示情報 */

            List billDispList = new ArrayList();

            // (1). ビル・設備情報の追加
            billDispList.add(Arrays.asList(CSV_BILLEQUIP_HEADER));
            billDispList.add(billEquipDataList);

            // (2). ビル警報情報の追加
            billDispList.add(Arrays.asList(new String[]{""}));
            billDispList.add(Arrays.asList(CSV_BILLARARMDISP_HEADER));

            for (int group = 0; group < getVisibleKeihoTable().getSnapShotGroupRowList().size(); group++) {
                List billAlarmList = new ArrayList();
                IBaseTableRowGroup tableRowGroup
                    = (IBaseTableRowGroup) getVisibleKeihoTable().getSnapShotGroupRowList().get(group);
                IBaseTableRow tableRow1 = tableRowGroup.getTableRow(0);
                IBaseTableRow tableRow2 = tableRowGroup.getTableRow(1);

                // 警報種別の編集
                String keihoSbt = (String)tableRow1.getValueAt(3) + (String)tableRow2.getValueAt(3);

                billAlarmList.add(tableRow1.getValueAt(0)); // フロア
                billAlarmList.add(tableRow1.getValueAt(1)); // 設備名（共有）
                billAlarmList.add(tableRow2.getValueAt(1)); // 設備名（個別）
                billAlarmList.add(tableRow1.getValueAt(2)); // 号器
                billAlarmList.add(tableRow1.getValueAt(7)); // 設備資産管理会社
                billAlarmList.add(tableRow1.getValueAt(5)); // 警報発生日時
                billAlarmList.add(tableRow1.getValueAt(4)); // 警報内容
                billAlarmList.add(keihoSbt); // 警報種別
                billAlarmList.add(tableRow2.getValueAt(4)); // 対応分類
                billAlarmList.add(tableRow1.getValueAt(6)); // 区分
                billAlarmList.add(tableRow1.getValueAt(8)); // 制御対象

                billDispList.add(billAlarmList);
            }

            // ファイル出力
            String billAlarmDispFileName = FileNameMaker.makeCsvFileName(CSV_BILLALARMDISP_FILENAME);
            CsvHelper.saveFile(billDispList, this, billAlarmDispFileName);

        } catch (CsvHelperException e) {
            // メッセージを作成
            String message = MessageHandlerUtil.getMessage(CSVOUT_ERROR_DIALOG);

            if (!checkDispDialogMsg(message)) {
                // エラーダイアログを生成
                dialog = new GeneralEquipRemoteCtrlDialog(this, null, DialogConstants.BUTTON_KIND_OK,
                                DialogConstants.MESSAGE_KIND_WARNING, CSVOUT_ERROR_DIALOG, message,
                                EVENTSBTCD_INITVALUE);
                // ダイアログを表示
                dialog.showDialog();
                // 表示ダイアログ数を加算
                increaseDispDialog();
            }
        }
    }


    /**
     * <p>[概 要] 実行ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 実行ボタン
     */
    private BaseButton getExecuteBtn() {

        if (executeBtn == null) {
            executeBtn = new BaseButton("実行");
            executeBtn.setLocation(400, 178);
            executeBtn.setSize(110, 25);
            executeBtn.setEnabled(false);
            executeBtn.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    executeBtnActnPerformed(e);
                }
            });
        }
        return executeBtn;
    }


    /**
     * <p>[概 要] 実行ボタンのアクションイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void executeBtnActnPerformed(ActionEvent e) {

        // 実行ボタンを非活性化
        executeBtn.setEnabled(false);

        // 一般設備実行ボタン押下要求電文の生成
        generalEquipActButtonPushReqMsgBO = new GeneralEquipActButtonPushReqMsgBO();
        // 共通ヘッダ部の設定
        generalEquipActButtonPushReqMsgBO.setMessageId(GeneralEquipActButtonPushReqMsgBO.MESSAGE_ID);
        generalEquipActButtonPushReqMsgBO.setSenderFunctionId(FUNCTION_ID);
        generalEquipActButtonPushReqMsgBO.setSenderFunctionName(FUNCTION_NAME);
        generalEquipActButtonPushReqMsgBO.setOpcSbtCd(receParamCP.getOpssbtCd());
        generalEquipActButtonPushReqMsgBO.setDesisionType(GeneralEquipRemoteCtrlScrInitDispReqMsgBO.DESISION_TYPE_P_2);
        generalEquipActButtonPushReqMsgBO.setGamenId(gamenId);

        // 遠隔制御開始応答パラメータから要求管理ＩＤを取得
        long youkyukId = replyRemoteCtrlStartParam.getYoukyukId();
        // 定間隔計測開始応答パラメータから定間隔計測ＩＤを取得
        long teikankId = replyRegIntMeasStartParam.getTeikankId();
        // 定間隔計測開始応答パラメータから計測端子フラグを取得
        int keisokuTansiFlg = replyRegIntMeasStartParam.getKeisokuTansiFlg();
        // ビル・設備関連情報からビルＩＤを取得
        String billId = billEquipRelInfo.getBillIdKikiBill();

        // 選択中の遠隔制御項目コンボボックスアイテムを取得
        SeigyoKomokuComboBoxItem selectedItem = (SeigyoKomokuComboBoxItem) seigyoKomokuCmbbx.getSelectedItem();

        // 個別部の設定
        generalEquipActButtonPushReqMsgBO.setJissiId(receParamCP.getCtrlUserId());
        generalEquipActButtonPushReqMsgBO.setJissiNm(receParamCP.getCtrlUserNm());
        generalEquipActButtonPushReqMsgBO.setJissiKaiNm(receParamCP.getCtrlCompNm());
        generalEquipActButtonPushReqMsgBO.setJissiBunmNm(receParamCP.getCtrlUserBumnNm());
        generalEquipActButtonPushReqMsgBO.setTermSbtNm((ClientCommonInfo.getInstance()).getTermKindName());
        generalEquipActButtonPushReqMsgBO.setYoukyukId(youkyukId);
        generalEquipActButtonPushReqMsgBO.setTeikankId(teikankId);
        generalEquipActButtonPushReqMsgBO.setSotiId(receParamCP.getSotiId());
        generalEquipActButtonPushReqMsgBO.setStartKbn(AbstractGeneralEquipRemoteCtrlReqMsgBO.STARTKBN_ACTBUTTONPUSH);
        generalEquipActButtonPushReqMsgBO.setBillId(billId);
        generalEquipActButtonPushReqMsgBO.setSeigyoKomoku(selectedItem.getSeigyoKomokuNm());
        generalEquipActButtonPushReqMsgBO.setContlKbn(selectedItem.getContlKbn());
        generalEquipActButtonPushReqMsgBO.setSeigyoRelayNo(selectedItem.getSeigyoRelayNo());
        generalEquipActButtonPushReqMsgBO.setKeisokuTansiFlg(keisokuTansiFlg);
        //CWK2-0012SP 行追加
        generalEquipActButtonPushReqMsgBO.setRequestLimitFlg(requestLimitFlg);
        // CWK2-0151SP 行追加
        generalEquipActButtonPushReqMsgBO.setBeforeGetTime(beforeGetTime);

        // 現在時刻を実行ボタン押下時刻へ設定
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        generalEquipActButtonPushReqMsgBO.setLastGenDate(sdf.format(new Date()));

        // 強制実行フラグＯＦＦ
        generalEquipActButtonPushReqMsgBO.setCompulActFlg(IReqGeneralEquipRemoteCtrlParamBO.COMPULACTFLAG_NORMAL);

        // 実行ボタン押下前のタイマー状態を保持
        regIntMeasGetTimerFlgBeforeActBtnPush = regIntMeasGetTimerFlg;
        alarmHistoryGetTimerFlgBeforeActBtnPush = alarmHistoryGetTimerFlg;

        // タイマーの停止
        if (alarmHistoryGetTimerFlg == GeneralEquipRemoteCtrlTimerTask.GENERALEQUIPREMOTECTRL_TIMERFLG_START) {
            alarmHistoryGetTimerStop();
        }
        if (regIntMeasGetTimerFlg == GeneralEquipRemoteCtrlTimerTask.GENERALEQUIPREMOTECTRL_TIMERFLG_START) {
            regIntMeasGetTimerStop();
        }

        // 一般設備実行ボタン押下処理の実行
        eventThrd = new GeneralEquipRemoteCtrlEventThread(this, generalEquipActButtonPushReqMsgBO,
                        EVENTSBTCD_ACTBUTTONPUSH);
        eventThrd.start();
    }


    /**
     * <p>[概 要] 一時停止ボタンのアクションイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void oneStopBtnActnPerformed(ActionEvent e) {

        // ボタンによる判定
        if ((oneStopBtn.getText()).equals("一時停止")) {

            // タイマーの停止
            if (regIntMeasGetTimerFlg == GeneralEquipRemoteCtrlTimerTask.GENERALEQUIPREMOTECTRL_TIMERFLG_START) {
                regIntMeasGetTimerStop();
            }
            if (alarmHistoryGetTimerFlg == GeneralEquipRemoteCtrlTimerTask.GENERALEQUIPREMOTECTRL_TIMERFLG_START) {
                alarmHistoryGetTimerStop();
            }
            // ボタンラベルの塗り替え
            oneStopBtn.setText("再開");

        } else if ((oneStopBtn.getText()).equals("再開")) {

            // タイマーの開始
            if (regIntMeasGetTimerFlg == GeneralEquipRemoteCtrlTimerTask.GENERALEQUIPREMOTECTRL_TIMERFLG_STOP) {
                regIntMeasGetTimerStart();
            }
            if (alarmHistoryGetTimerFlg == GeneralEquipRemoteCtrlTimerTask.GENERALEQUIPREMOTECTRL_TIMERFLG_STOP) {
                alarmHistoryGetTimerStart();
            }
            // ボタンラベルの塗り替え
            oneStopBtn.setText("一時停止");
        }
    }


    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 閉じるボタン
     */
    private BaseButton getCloseBtn() {

        if (closeBtn == null) {
            closeBtn = new BaseButton("閉じる");
            closeBtn.setLocation(845, 601);
            closeBtn.setSize(110, 25);
            closeBtn.setEnabled(true);
            // 最適化サイズを設定
            closeBtn.setPreferredSize(new Dimension(110, 25));
            closeBtn.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeBtn;
    }


    /**
     * <p>[概 要] 一般設備遠隔制御画面終了処理です。</p>
     * <p>[詳 細] closeActionPerformed、processWindowEventから呼ばれるメソッドです。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void generalEquipRemoteCtrlScrEndProc() {

        // 一般設備遠隔制御画面終了要求電文の生成
        generalEquipRemoteCtrlScrEndReqMsgBO = new GeneralEquipRemoteCtrlScrEndReqMsgBO();

        // 共通ヘッダ部の設定
        generalEquipRemoteCtrlScrEndReqMsgBO.setMessageId(GeneralEquipActButtonPushReqMsgBO.MESSAGE_ID);
        generalEquipRemoteCtrlScrEndReqMsgBO.setSenderFunctionId(FUNCTION_ID);
        generalEquipRemoteCtrlScrEndReqMsgBO.setSenderFunctionName(FUNCTION_NAME);
        generalEquipRemoteCtrlScrEndReqMsgBO.setOpcSbtCd(receParamCP.getOpssbtCd());
        generalEquipRemoteCtrlScrEndReqMsgBO.setDesisionType(
                        GeneralEquipRemoteCtrlScrInitDispReqMsgBO.DESISION_TYPE_P_5);
        generalEquipRemoteCtrlScrEndReqMsgBO.setGamenId(gamenId);

        // 遠隔制御開始応答パラメータから遠隔制御設定ＩＤ、要求管理ＩＤを取得
        long enkseId = replyRemoteCtrlStartParam.getEnkseId();
        long youkyukId = replyRemoteCtrlStartParam.getYoukyukId();
        // 定間隔計測開始応答パラメータから定間隔計測ＩＤ、計測端子フラグを取得
        long teikankId = replyRegIntMeasStartParam.getTeikankId();
        int keisokuTansiFlg = replyRegIntMeasStartParam.getKeisokuTansiFlg();

        // 個別部の設定
        generalEquipRemoteCtrlScrEndReqMsgBO.setEnkseId(enkseId);
        generalEquipRemoteCtrlScrEndReqMsgBO.setYoukyukId(youkyukId);
        generalEquipRemoteCtrlScrEndReqMsgBO.setReProcFlg(IReqRemoteCtrlEndParamBO.REPROCFLG_FIRST);
        generalEquipRemoteCtrlScrEndReqMsgBO.setTeikankId(teikankId);
        generalEquipRemoteCtrlScrEndReqMsgBO.setKeisokuTansiFlg(keisokuTansiFlg);

        // 一般設備遠隔制御画面終了制御処理の実行
        eventThrd = new GeneralEquipRemoteCtrlEventThread(this, generalEquipRemoteCtrlScrEndReqMsgBO,
                        EVENTSBTCD_SCRDISPEND);
        eventThrd.start();
    }


    /**
     * <p>[概 要] 運転時間更新タイマー（エンジン）の開始処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/01 v3_1-99 削除</p>
     * @param reset 運転経過時間初期化フラグ
     */
    //private void engUntenTmUpdTimerStart(boolean reset) {
    //
    //    // ログ出力
    //    if (MHH.isDebug()) {
    //        MHH.debug("***** 運転時間更新タイマー（エンジン）の開始 *****");
    //    }
    //    engUntenTmUpdTimerTask = new UntenTmUpdTimerTask(this, UntenTmUpdTimerTask.TIMERSBTCD_ENG);
    //    // スケジュールを起動（定間計測タイマ間隔が取得できている場合はそれを使用する）
    //    if (regIntMeasGetTimeInt == 0) {
    //        engUntenTmUpdTimer.schedule(engUntenTmUpdTimerTask, UntenTmUpdTimerTask.UNTENTMUPD_TIMEINT,
    //                    UntenTmUpdTimerTask.UNTENTMUPD_TIMEINT);
    //    } else {
    //        engUntenTmUpdTimer.schedule(engUntenTmUpdTimerTask, regIntMeasGetTimeInt,
    //                regIntMeasGetTimeInt);
    //    }
    //    engUntenTmUpdTimerFlg = UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_START;
    //    if (reset) {
    //        if (MHH.isDebug()) {
    //            MHH.debug("エンジン　CL運転経過計測開始時間とCL経過時間のクリア");
    //        }
    //        // CL運転経過計測開始時間の初期化
    //        engUntenStartTm = (new Date()).getTime();
    //        engUntenPassTm = 0L;
    //    }
    //}


    /**
     * <p>[概 要] 運転時間更新タイマー（蓄電池）の開始処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/01 v3_1-99 削除</p>
     * @param reset 運転経過時間初期化フラグ
     */
    //private void battUntenTmUpdTimerStart(boolean reset) {
    //
    //    // ログ出力
    //    if (MHH.isDebug()) {
    //        MHH.debug("***** 運転時間更新タイマー（蓄電池）の開始 *****");
    //    }
    //    battUntenTmUpdTimerTask = new UntenTmUpdTimerTask(this, UntenTmUpdTimerTask.TIMERSBTCD_BATT);
    //    // スケジュールを起動（定間計測タイマ間隔が取得できている場合はそれを使用する）
    //    if (regIntMeasGetTimeInt == 0) {
    //        battUntenTmUpdTimer.schedule(battUntenTmUpdTimerTask, UntenTmUpdTimerTask.UNTENTMUPD_TIMEINT,
    //                    UntenTmUpdTimerTask.UNTENTMUPD_TIMEINT);
    //    } else {
    //        battUntenTmUpdTimer.schedule(battUntenTmUpdTimerTask, regIntMeasGetTimeInt,
    //                regIntMeasGetTimeInt);
    //    }
    //    battUntenTmUpdTimerFlg = UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_START;
    //    if (reset) {
    //        if (MHH.isDebug()) {
    //            MHH.debug("蓄電池　CL運転経過計測開始時間とCL経過時間のクリア");
    //        }
    //        // CL運転経過計測開始時間の初期化
    //        battUntenStartTm = (new Date()).getTime();
    //        battUntenPassTm = 0L;
    //    }
    //}


    /**
     * <p>[概 要] 運転時間更新タイマー（エンジン）の停止処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/01 v3_1-99 削除</p>
     * @param reset 経過時間初期化フラグ
     */
    //private void engUntenTmUpdTimerStop(boolean reset) {
    //
    //    if (engUntenTmUpdTimerTask != null) {
    //        // ログ出力
    //        if (MHH.isDebug()) {
    //            MHH.debug("***** 運転時間更新タイマー（エンジン）の停止 *****");
    //        }
    //        engUntenTmUpdTimerTask.cancel();
    //        engUntenTmUpdTimerFlg = UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_STOP;
    //        if (reset) {
    //            if (MHH.isDebug()) {
    //                MHH.debug("エンジン　CL運転経過計測開始時間とCL経過時間のクリア");
    //            }
    //            // CL運転経過計測開始時間の初期化
    //            engUntenStartTm = (new Date()).getTime();
    //            engUntenPassTm = 0L;
    //        }
    //    }
    //}


    /**
     * <p>[概 要] 運転時間更新タイマー（蓄電池）の停止処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/01 v3_1-99 削除</p>
     * @param reset 経過時間初期化フラグ
     */
    //private void battUntenTmUpdTimerStop(boolean reset) {
    //
    //    if (battUntenTmUpdTimerTask != null) {
    //        // ログ出力
    //        if (MHH.isDebug()) {
    //            MHH.debug("***** 運転時間更新タイマー（蓄電池）の停止 *****");
    //        }
    //        battUntenTmUpdTimerTask.cancel();
    //        battUntenTmUpdTimerFlg = UntenTmUpdTimerTask.UNTENTMUPD_TIMERFLG_STOP;
    //        if (reset) {
    //            if (MHH.isDebug()) {
    //                MHH.debug("蓄電池　CL運転経過計測開始時間とCL経過時間のクリア");
    //            }
    //            // CL運転経過計測開始時間の初期化
    //            battUntenStartTm = (new Date()).getTime();
    //            battUntenPassTm = 0L;
    //        }
    //    }
    //}


    /**
     * <p>[概 要] 一般設備実行ボタン押下強制実行処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void compulActGeneralEquipActButtonPush() {

        // 強制実行フラグＯＮ
        generalEquipActButtonPushReqMsgBO.setCompulActFlg(IReqGeneralEquipRemoteCtrlParamBO.COMPULACTFLAG_COMPUL);

        // 一般設備実行ボタン押下処理の実行
        eventThrd = new GeneralEquipRemoteCtrlEventThread(this, generalEquipActButtonPushReqMsgBO,
                        EVENTSBTCD_ACTBUTTONPUSH);
        eventThrd.start();

    }


    /**
     * <p>[概 要] 一般設備遠隔制御画面終了再処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void reActGeneralEquipRemoteCtrlScrEnd() {

        // 再処理フラグ（２回目）を設定
        generalEquipRemoteCtrlScrEndReqMsgBO.setReProcFlg(IReqRemoteCtrlEndParamBO.REPROCFLG_SECOND);
        // 制御依頼グループＩＤを設定
        generalEquipRemoteCtrlScrEndReqMsgBO.setSeigyoGid(replyRemoteCtrlEndParam.getSeigyoGid());
        // 一般設備遠隔制御画面終了制御処理の実行
        eventThrd = new GeneralEquipRemoteCtrlEventThread(this, generalEquipRemoteCtrlScrEndReqMsgBO,
                        EVENTSBTCD_SCRDISPEND);
        eventThrd.start();
    }


    /**
     * <p>[概 要] 一般設備遠隔制御画面の初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        // 画面ＩＤの発行
        this.gamenId = FUNCTION_ID + ClientUtil.getSequence();

        // 機能ＩＤの設定
        this.setFunctionId(FUNCTION_ID);

        // 画面サイズの設定
        //IV-V1-2-1 修正行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1000, 669));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1000 + GraphicsUtil.WINDOW_MARGIN_LEFT
             + GraphicsUtil.WINDOW_MARGIN_RIGHT, 669 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));

        // メインパネルをコンテンツに設定
        this.setContentPane(getMainPanel());

        // フォーカスオーダの設定
        this.setFocusOrder();

        // 定間隔計測取得のタイマーを生成
        this.regIntMeasGetTimer = new Timer(true);

        // 警報履歴取得のタイマーを生成
        this.alarmHistoryGetTimer = new Timer(true);

        // v3_1-99 削除開始
        //// 運転時間（エンジン）表示更新のタイマーを生成
        //this.engUntenTmUpdTimer = new Timer(true);
        //
        //// 運転時間（蓄電池）表示更新のタイマーを生成
        //this.battUntenTmUpdTimer = new Timer(true);
        // v3_1-99 削除終了

        // タイマー起動中の表示ダイアログメッセージ格納リストを生成
        this.dispDialogMsgList = new ArrayList();

        //CWK2-0087MA 追加開始
        // タイマー起動中の時計情報格納リストを生成
        this.dispDialogTimeList = new ArrayList();
        //CWK2-0087MA 追加終了

        // マウスリスナーの登録
        this.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {

                if (e.getButton() == MouseEvent.BUTTON3) {
                    // 右クリックのマウスイベント
                    mouseRightClickActnPerformed(e);
                // v3_2-365 追加開始
                } else if (e.getButton() == MouseEvent.BUTTON1) {
                    // 左クリックのマウスイベント
                    mouseLeftClickActionPerformed(e);
                // v3_2-365 追加終了
                }
            }

        });

        // v3_2-365 追加開始
        // MouseMotionAdapterの登録
        GeneralEquipRemoteCtrlMouseMotionAdapter mouseMotionAdapter = new GeneralEquipRemoteCtrlMouseMotionAdapter();
        this.addMouseMotionListener(mouseMotionAdapter);
        // v3_2-365 追加終了
    }


    /**
     * <p>[概 要] 一時停止ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 一時停止ボタン
     */
    BaseButton getOneStopBtn() {

        if (oneStopBtn == null) {
            oneStopBtn = new BaseButton("一時停止");
            oneStopBtn.setLocation(520, 178);
            oneStopBtn.setSize(110, 25);
            oneStopBtn.setEnabled(false);
            oneStopBtn.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    oneStopBtnActnPerformed(e);
                }

            });
        }
        return oneStopBtn;
    }


    /**
     * <p>[概 要] 定間隔計測取得タイマーの開始処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void regIntMeasGetTimerStart() {

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** 定間隔計測取得タイマーの開始 *****");
        }
        // 定間隔計測取得常駐要求電文の生成
        regIntMeasGetStationReqMsgBO = new RegIntMeasGetStationReqMsgBO();
        // 共通ヘッダ部の設定
        regIntMeasGetStationReqMsgBO.setMessageId(GeneralEquipActButtonPushReqMsgBO.MESSAGE_ID);
        regIntMeasGetStationReqMsgBO.setSenderFunctionId(FUNCTION_ID);
        regIntMeasGetStationReqMsgBO.setSenderFunctionName(FUNCTION_NAME);
        regIntMeasGetStationReqMsgBO.setOpcSbtCd(receParamCP.getOpssbtCd());
        regIntMeasGetStationReqMsgBO.setDesisionType(GeneralEquipRemoteCtrlScrInitDispReqMsgBO.DESISION_TYPE_P_3);
        regIntMeasGetStationReqMsgBO.setGamenId(gamenId);
        // CWK2-0151SP 行追加
        regIntMeasGetStationReqMsgBO.setBeforeGetTime(beforeGetTime);

        regIntMeasGetTimerTask = new GeneralEquipRemoteCtrlTimerTask(this, EVENTSBTCD_REGINTMEAS_TIMERTASK);
        regIntMeasGetTimer.schedule(regIntMeasGetTimerTask, 0, regIntMeasGetTimeInt);
        regIntMeasGetTimerFlg = GeneralEquipRemoteCtrlTimerTask.GENERALEQUIPREMOTECTRL_TIMERFLG_START;
    }


    /**
     * <p>[概 要] 警報履歴取得タイマーの開始処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void alarmHistoryGetTimerStart() {

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** 警報履歴取得タイマーの開始 *****");
        }
        // 警報履歴取得常駐要求電文の生成
        alarmHistoryGetStationReqMsgBO = new AlarmHistoryGetStationReqMsgBO();
        // 共通ヘッダ部の設定
        alarmHistoryGetStationReqMsgBO.setMessageId(GeneralEquipActButtonPushReqMsgBO.MESSAGE_ID);
        alarmHistoryGetStationReqMsgBO.setSenderFunctionId(FUNCTION_ID);
        alarmHistoryGetStationReqMsgBO.setSenderFunctionName(FUNCTION_NAME);
        alarmHistoryGetStationReqMsgBO.setOpcSbtCd(receParamCP.getOpssbtCd());
        alarmHistoryGetStationReqMsgBO.setDesisionType(GeneralEquipRemoteCtrlScrInitDispReqMsgBO.DESISION_TYPE_P_4);
        alarmHistoryGetStationReqMsgBO.setGamenId(gamenId);

        alarmHistoryGetTimerTask = new GeneralEquipRemoteCtrlTimerTask(this, EVENTSBTCD_ALARMHISTORY_TIMERTASK);
        alarmHistoryGetTimer.schedule(alarmHistoryGetTimerTask, 0, alarmHistoryGetTimeInt);
        alarmHistoryGetTimerFlg = GeneralEquipRemoteCtrlTimerTask.GENERALEQUIPREMOTECTRL_TIMERFLG_START;
    }


    /**
     * <p>[概 要] 定間隔計測取得タイマーフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測取得タイマーフラグ
     */
    int getRegIntMeasGetTimerFlg() {

        return regIntMeasGetTimerFlg;
    }


    /**
     * <p>[概 要] 実行ボタン押下前の定間隔計測取得タイマーフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測取得タイマーフラグ
     */
    int getRegIntMeasGetTimerFlgBeforeActBtnPush() {

        return regIntMeasGetTimerFlgBeforeActBtnPush;
    }


    /**
     * <p>[概 要] 警報履歴取得タイマーフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報履歴取得タイマーフラグ
     */
    int getAlarmHistoryGetTimerFlg() {

        return alarmHistoryGetTimerFlg;
    }


    /**
     * <p>[概 要] 実行ボタン押下前の警報履歴取得タイマーフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報履歴取得タイマーフラグ
     */
    int getAlarmHistoryGetTimerFlgBeforeActBtnPush() {

        return alarmHistoryGetTimerFlgBeforeActBtnPush;
    }


    /**
     * <p>[概 要] 応答電文振分け処理です。</p>
     * <p>[詳 細] 応答電文を各処理へ振分けます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 応答電文
     */
    void replyMsgDistribution(AbstractCsMessage message) {

        tmpMessageId = "";

        if (message instanceof GeneralEquipRemoteCtrlScrInitDispReplyMsgBO) {
            // 一般設備遠隔制御画面初期表示応答電文の場合
            GeneralEquipRemoteCtrlScrInitDispReplyMsgBO reply = (GeneralEquipRemoteCtrlScrInitDispReplyMsgBO) message;

            // 遠隔制御開始応答パラメータの取得
            replyRemoteCtrlStartParam = reply;
            // 定間隔計測結果取得応答パラメータの取得
            replyRegIntMeasResultGetParam = reply;
            // 画面初期情報取得応答パラメータの取得
            replyScrInitInfoGetParam = reply;
            // 定間隔計測開始応答パラメータの取得
            replyRegIntMeasStartParam = reply;

            // タイマー間隔の取得
            regIntMeasGetTimeInt = replyScrInitInfoGetParam.getRegIntMeasGetTimeInt();
            regIntMeasGetTimeInt = regIntMeasGetTimeInt * 1000;
            alarmHistoryGetTimeInt = replyScrInitInfoGetParam.getAlarmHistoryGetTimeInt();
            alarmHistoryGetTimeInt = alarmHistoryGetTimeInt * 1000;

            // ビル・設備情報の設定
            setBillEquipRelInfo(replyScrInitInfoGetParam.getBillEquipRelInfo());

            //CWK2-0012SP 追加開始
            // 要求制限有無フラグの取得
            requestLimitFlg = reply.getRequestLimitFlg();
            //CWK2-0012SP 追加終了

            // 定間隔計測情報の表示処理
            String dialogMessage = RegIntMeasInfoDisp.SPACE_ZEN
                                      + RegIntMeasInfoDisp.SPACE_ZEN
                                      + RegIntMeasInfoDisp.SPACE_ZEN
                                      + RegIntMeasInfoDisp.SPACE_ZEN
                                      + RegIntMeasInfoDisp.SPACE_HAN
                                      + reply.getDialogMessage();
            String dialogMessageId = reply.getDialogMessageId();
            if (dialogMessageId != null) {
                if (dialogMessageId.equals(GeneralEquipRemoteCtrlDialogMsgSetter.MEASURE_ERROR)) {
                    // 採取中(CD0308)

                    // テーブル情報のクリア
                    this.clearRemoteCtrlEquipTableInfo(getVisibleBeforeExeTable(),
                            remoteCtrlEquipBeforeActMap);
                    this.clearRemoteCtrlEquipTableInfo(getVisibleAfterExeTable(),
                            remoteCtrlEquipAfterActMap);

                    // 遠隔制御装置実施テーブルへメッセージを表示
                    //CWK2-0227PT2 修正開始
//                    RegIntMeasInfoDisp.regIntMeasInfoErrDisp(dialogMessage,
//                            getVisibleBeforeExeTable());
                    RegIntMeasInfoDisp.regIntMeasInfoErrDisp(dialogMessage,
                            getVisibleBeforeExeTable(), seigyoEquipExecuteTableList);
                    //CWK2-0227PT2 修正終了
                }
            } else {
                // 定間隔計測情報のバッファリングテーブル更新処理
                regIntMeasInfoDisp(replyRegIntMeasResultGetParam);
            }

            // AWTイベントディスパッチスレッドで非同期的に実行
            SwingUtilities.invokeLater(new Runnable() {

                public void run() {
                    // 画面初期情報の表示処理
                    scrInitInfoDisp(replyScrInitInfoGetParam);

                    // 遠隔制御装置実施テーブルのスイッチ処理
                    switchExeTable();

                    int keisokuTansiFlg = replyRegIntMeasStartParam.getKeisokuTansiFlg();
                    int regIntMeasResultFlg = replyRegIntMeasResultGetParam.getRegIntMeasResultFlg();
                    if (keisokuTansiFlg == IReplyRegIntMeasStartParamBO.KEISOKUTANSI_FLG_ON) {
                        // 計測端子有の場合

                        //CWK2-0012SP 修正開始
//                        if (regIntMeasResultFlg == IReplyRegIntMeasResultGetParamBO.FLG_ON) {
//                            // 定間隔計測結果取得有の場合
//                            // 実行ボタン活性フラグＯＮ
//                            executeBtnActFlg = true;
//                        } else if (regIntMeasResultFlg == IReplyRegIntMeasResultGetParamBO.FLG_OFF) {
//                            // 定間隔計測結果取得無の場合
//                            // 実行ボタン活性フラグＯＦＦ
//                            executeBtnActFlg = false;
//                        }
                        if (requestLimitFlg) {
                            // 要求数制限有りの場合

                            // 実行ボタン活性フラグＯＮ
                            executeBtnActFlg = true;
                        } else {
                            // 要求数制限無しの場合

                            if (regIntMeasResultFlg == IReplyRegIntMeasResultGetParamBO.FLG_ON) {
                                // 定間隔計測結果取得有の場合
                                // 実行ボタン活性フラグＯＮ
                                executeBtnActFlg = true;
                            } else if (regIntMeasResultFlg == IReplyRegIntMeasResultGetParamBO.FLG_OFF) {
                                // 定間隔計測結果取得無の場合
                                // 実行ボタン活性フラグＯＦＦ
                                executeBtnActFlg = false;
                            }
                        }
                        //CWK2-0012SP 修正終了
                    } else if (keisokuTansiFlg == IReplyRegIntMeasStartParamBO.KEISOKUTANSI_FLG_OFF) {
                        // 計測端子無の場合

                        // 実行ボタン活性フラグＯＮ
                        executeBtnActFlg = true;
                    }
                }
            });

        } else if (message instanceof GeneralEquipActButtonPushReplyMsgBO) {
            // 一般設備実行ボタン押下応答電文の場合
            GeneralEquipActButtonPushReplyMsgBO reply = (GeneralEquipActButtonPushReplyMsgBO) message;

            // 画面初期情報取得応答パラメータの取得
            replyScrInitInfoGetParam = reply;
            // 警報履歴取得応答パラメータの取得
            replyAlarmHistoryGetParam = reply;
            // 定間隔計測結果取得応答パラメータの取得
            replyRegIntMeasResultGetParam = reply;

            // ビル・設備情報の設定
            setBillEquipRelInfo(replyScrInitInfoGetParam.getBillEquipRelInfo());

            //CWK2-0012SP 追加開始
            // 要求制限有無フラグの取得
            requestLimitFlg = reply.getRequestLimitFlg();
            //CWK2-0012SP 追加終了

            // CWK2-0151SP 追加開始
            // 前回取得日時の取得
            beforeGetTime = reply.getBeforeGetTime();
            // CWK2-0151SP 追加終了

            // 応答電文と画面保持遠隔制御開始応答パラメータの「遠隔制御設定ID」を比較
            long newEnkseId = reply.getEnkseId();
            long enkseId = replyRemoteCtrlStartParam.getEnkseId();
            if (newEnkseId != enkseId) {
                // 遠隔制御開始要求が実行された場合 ⇒ 遠隔制御開始応答パラメータの取得
                replyRemoteCtrlStartParam = reply;
            }

            // 警報履歴情報(ダブルバッファリング用テーブル)の更新処理
            alarmHistoryInfoDisp(replyAlarmHistoryGetParam);
            if (getHiddenKeihoTable().getSnapShotGroupRowList().size() > 0) {
                // ビル警報表示テーブルが1行以上の場合
                // ソート
                sortAlarmHistoryInfo(getHiddenKeihoTable());
            }

            // 定間隔計測情報の表示処理
            String dialogMessage = RegIntMeasInfoDisp.SPACE_ZEN
                                      + RegIntMeasInfoDisp.SPACE_ZEN
                                      + RegIntMeasInfoDisp.SPACE_ZEN
                                      + RegIntMeasInfoDisp.SPACE_ZEN
                                      + RegIntMeasInfoDisp.SPACE_HAN
                                      + reply.getDialogMessage();
            String dialogMessageId = reply.getDialogMessageId();
            if (dialogMessageId != null) {
                if (dialogMessageId.equals(GeneralEquipRemoteCtrlDialogMsgSetter.MEASURE_ERROR)) {
                    // 採取中(CD0308)

                    // 遠隔制御実施後
                    // テーブル情報のクリア
                    this.clearRemoteCtrlEquipTableInfo(getVisibleAfterExeTable(),
                            remoteCtrlEquipAfterActMap);
                    // 遠隔制御装置実施後テーブルへメッセージを表示
                    //CWK2-0227PT2 修正開始
//                  RegIntMeasInfoDisp.regIntMeasInfoErrDisp(dialogMessage,
//                          getVisibleAfterExeTable());
                    RegIntMeasInfoDisp.regIntMeasInfoErrDisp(dialogMessage,
                            getVisibleAfterExeTable(), seigyoEquipExecuteTableList);
                    //CWK2-0227PT2 修正終了
                }
            } else {
                // 定間隔計測情報の表示処理
                regIntMeasInfoDisp(replyRegIntMeasResultGetParam);
            }

            // AWTイベントディスパッチスレッドで非同期的に実行
            SwingUtilities.invokeLater(new Runnable() {

                public void run() {
                    // 実行ボタン押下フラグＯＮ
                    executeBtnPushFlg = true;
                    // 実行ボタン最終押下時刻の設定
                    lastGenDate = generalEquipActButtonPushReqMsgBO.getLastGenDate();

                    // 画面初期情報の表示処理
                    scrInitInfoDisp(replyScrInitInfoGetParam);

                    // 遠隔制御装置実施テーブルのスイッチ処理
                    switchExeTable();

                    // スクロールバー位置の初期化
                    seigyoEquipExecuteScrollBarValue = 0;
                    billKeihoScrollBarValue = 0;

                    // ビル警報テーブルのスイッチ処理
                    switchKeihoTable();
                    if (getVisibleKeihoTable().getSnapShotGroupRowList().size() > 0) {
                        // ビル警報表示テーブルが1行以上の場合
                        // 並び替えボタンの活性化
                        rowChangeBtn.setEnabled(true);
                    } else {
                        // ビル警報表示テーブルが0行の場合
                        // 並び替えボタンの非活性化
                        rowChangeBtn.setEnabled(false);
                    }

                    // 一時停止ボタンの活性化
                    oneStopBtn.setEnabled(true);
                }
            });

        } else if (message instanceof RegIntMeasGetStationReplyMsgBO) {
            // 定間隔計測取得常駐応答電文の場合
            final RegIntMeasGetStationReplyMsgBO reply = (RegIntMeasGetStationReplyMsgBO) message;

            // 定間隔計測結果取得応答パラメータの取得
            replyRegIntMeasResultGetParam = reply;
            // 画面初期情報取得応答パラメータの取得
            replyScrInitInfoGetParam = reply;

            // ビル・設備情報の設定
            setBillEquipRelInfo(replyScrInitInfoGetParam.getBillEquipRelInfo());

            //CWK2-0012SP 追加開始
            // 要求制限有無フラグの取得
            requestLimitFlg = reply.getRequestLimitFlg();
            //CWK2-0012SP 追加終了

            // CWK2-0151SP 追加開始
            // 前回取得日時の取得
            beforeGetTime = reply.getBeforeGetTime();
            // CWK2-0151SP 追加終了

            // 定間隔計測情報の表示処理
            if (dispDialogCnt == 0) {

                // 定間隔計測情報の表示処理
                String dialogMessage = RegIntMeasInfoDisp.SPACE_ZEN
                                          + RegIntMeasInfoDisp.SPACE_ZEN
                                          + RegIntMeasInfoDisp.SPACE_ZEN
                                          + RegIntMeasInfoDisp.SPACE_ZEN
                                          + RegIntMeasInfoDisp.SPACE_HAN
                                          + reply.getDialogMessage();
                String dialogMessageId = reply.getDialogMessageId();
                if (dialogMessageId != null) {
                    if (dialogMessageId.equals(GeneralEquipRemoteCtrlDialogMsgSetter.MEASURE_ERROR)) {
                        // 採取中(CD0308)

                        // 実行ボタン押下判定
                        if (!executeBtnPushFlg) {
                            // 遠隔制御実施前
                            // テーブル情報のクリア
                            this.clearRemoteCtrlEquipTableInfo(getVisibleBeforeExeTable(),
                                    remoteCtrlEquipBeforeActMap);
                            // 遠隔制御装置実施前テーブルへメッセージを表示
                            //CWK2-0227PT2 修正開始
//                          RegIntMeasInfoDisp.regIntMeasInfoErrDisp(dialogMessage,
//                                  getVisibleBeforeExeTable());
                            RegIntMeasInfoDisp.regIntMeasInfoErrDisp(dialogMessage,
                                    getVisibleBeforeExeTable(), seigyoEquipExecuteTableList);
                            //CWK2-0227PT2 修正終了
                        } else {
                            // 遠隔制御実施後
                            // テーブル情報のクリア
                            this.clearRemoteCtrlEquipTableInfo(getVisibleAfterExeTable(),
                                    remoteCtrlEquipAfterActMap);
                            // 遠隔制御装置実施後テーブルへメッセージを表示
                            //CWK2-0227PT2 修正開始
//                          RegIntMeasInfoDisp.regIntMeasInfoErrDisp(dialogMessage,
//                                  getVisibleAfterExeTable());
                            RegIntMeasInfoDisp.regIntMeasInfoErrDisp(dialogMessage,
                                    getVisibleAfterExeTable(), seigyoEquipExecuteTableList);
                            //CWK2-0227PT2 修正終了
                        }
                    }
                } else {
                    // 定間隔計測情報の表示処理
                    regIntMeasInfoDisp(replyRegIntMeasResultGetParam);
                }

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeLater(new Runnable() {

                    public void run() {
                        // 計測端子フラグの取得
                        int keisokuTansiFlg = reply.getKeisokuTansiFlg();
                        if (keisokuTansiFlg == IReplyRegIntMeasStartParamBO.KEISOKUTANSI_FLG_ON) {
                            // 計測端子フラグ有りの場合
                            // 定間隔計測開始応答パラメータの取得
                            replyRegIntMeasStartParam = reply;
                        }
                        keisokuTansiFlg = replyRegIntMeasStartParam.getKeisokuTansiFlg();

                        // 画面初期情報の表示処理
                        scrInitInfoDisp(replyScrInitInfoGetParam);

                        // 遠隔制御装置実施テーブルのスイッチ処理
                        switchExeTable();

                        int regIntMeasResultFlg = replyRegIntMeasResultGetParam.getRegIntMeasResultFlg();
                        if (keisokuTansiFlg == IReplyRegIntMeasStartParamBO.KEISOKUTANSI_FLG_ON) {
                            // 計測端子有の場合

                            //CWK2-0012SP 修正開始
//                            if (regIntMeasResultFlg == IReplyRegIntMeasResultGetParamBO.FLG_ON) {
//                                // 定間隔計測結果取得有の場合
//                                // 実行ボタン活性フラグＯＮ
//                                executeBtnActFlg = true;
//                            } else if (regIntMeasResultFlg == IReplyRegIntMeasResultGetParamBO.FLG_OFF) {
//                                // 定間隔計測結果取得無の場合
//                                // 実行ボタン活性フラグＯＦＦ
//                                executeBtnActFlg = false;
//                            }
                            if (requestLimitFlg) {
                                // 要求数制限有りの場合

                                // 実行ボタン活性フラグＯＮ
                                executeBtnActFlg = true;
                            } else {
                                // 要求数制限無しの場合

                                if (regIntMeasResultFlg == IReplyRegIntMeasResultGetParamBO.FLG_ON) {
                                    // 定間隔計測結果取得有の場合
                                    // 実行ボタン活性フラグＯＮ
                                    executeBtnActFlg = true;
                                } else if (regIntMeasResultFlg == IReplyRegIntMeasResultGetParamBO.FLG_OFF) {
                                    // 定間隔計測結果取得無の場合
                                    // 実行ボタン活性フラグＯＦＦ
                                    executeBtnActFlg = false;
                                }
                            }
                            //CWK2-0012SP 修正終了
                        } else if (keisokuTansiFlg == IReplyRegIntMeasStartParamBO.KEISOKUTANSI_FLG_OFF) {
                            // 計測端子無の場合

                            // 実行ボタン活性フラグＯＮ
                            executeBtnActFlg = true;
                        }

                        // 選択中の遠隔制御項目コンボボックスアイテムを取得
                        SeigyoKomokuComboBoxItem selectedItem
                            = (SeigyoKomokuComboBoxItem) seigyoKomokuCmbbx.getSelectedItem();
                        String seigyoKomokuNm = selectedItem.getSeigyoKomokuNm();
                        if (!seigyoKomokuNm.equals("") && !executeBtnPushFlg) {
                            // 選択されている かつ 遠隔制御実施前の場合

                            // 実行ボタン活性フラグに応じて活性制御
                            executeBtn.setEnabled(executeBtnActFlg);
                        } else {
                            // 実行ボタン非活性化
                            executeBtn.setEnabled(false);
                        }
                    }
                });
            }
        } else if (message instanceof AlarmHistoryGetStationReplyMsgBO) {
            // 警報履歴取得常駐応答電文の場合
            AlarmHistoryGetStationReplyMsgBO alarmHistoryGetStationReplyMsgBO =
                (AlarmHistoryGetStationReplyMsgBO) message;

            // 警報履歴取得応答パラメータの取得
            replyAlarmHistoryGetParam = alarmHistoryGetStationReplyMsgBO;

            if (dispDialogCnt == 0) {
                // 警報履歴情報(ダブルバッファリング用テーブル)の更新処理
                alarmHistoryInfoDisp(replyAlarmHistoryGetParam);
                if (getHiddenKeihoTable().getSnapShotGroupRowList().size() > 0) {
                    // ビル警報表示テーブルが1行以上の場合
                    // ソート
                    sortAlarmHistoryInfo(getHiddenKeihoTable());
                }

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeLater(new Runnable() {

                    public void run() {
                        // ビル警報テーブルのスイッチ処理
                        switchKeihoTable();
                        if (getVisibleKeihoTable().getSnapShotGroupRowList().size() > 0) {
                            // ビル警報表示テーブルが1行以上の場合
                            // 並び替えボタンの活性化
                            rowChangeBtn.setEnabled(true);
                            // スクロールバーの現在値を設定
                            //IV-V1-2-1 削除行
                            //getVisibleKeihoTable().getVertSB().setValue(billKeihoScrollBarValue);
                        } else {
                            // ビル警報表示テーブルが0行の場合
                            // 並び替えボタンの非活性化
                            rowChangeBtn.setEnabled(false);
                        }
                    }
                });
            }
        } else if (message instanceof GeneralEquipRemoteCtrlScrEndReplyMsgBO) {
            // 一般設備遠隔制御画面終了応答電文の場合
            GeneralEquipRemoteCtrlScrEndReplyMsgBO generalEquipRemoteCtrlScrEndReplyMsgBO =
                (GeneralEquipRemoteCtrlScrEndReplyMsgBO) message;

            // 遠隔制御終了応答パラメータの取得
            replyRemoteCtrlEndParam = generalEquipRemoteCtrlScrEndReplyMsgBO;
        }
    }


    /**
     * <p>[概 要] 定間隔計測取得常駐要求電文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測取得常駐要求電文
     */
    RegIntMeasGetStationReqMsgBO getRegIntMeasGetStationReqMsg() {

        // ビル・設備関連情報から監視装置ＩＤを取得
        String sotiId = billEquipRelInfo.getSotiIdSoti();
        // 定間隔計測開始応答パラメータから定間隔管理ＩＤを取得
        long teikankId = replyRegIntMeasStartParam.getTeikankId();
        // 定間隔計測開始応答パラメータから計測端子フラグを取得
        int keisokuTansiFlg = replyRegIntMeasStartParam.getKeisokuTansiFlg();
        // 遠隔制御開始応答パラメータから要求管理ＩＤを取得
        long youkyukId = replyRemoteCtrlStartParam.getYoukyukId();

        // 個別部の設定
        regIntMeasGetStationReqMsgBO.setStartKbn(AbstractGeneralEquipRemoteCtrlReqMsgBO.STARTKBN_REGINTMEASGETSTATION);
        regIntMeasGetStationReqMsgBO.setSotiId(sotiId);
        regIntMeasGetStationReqMsgBO.setTeikankId(teikankId);
        regIntMeasGetStationReqMsgBO.setYoukyukId(youkyukId);
        regIntMeasGetStationReqMsgBO.setKeisokuTansiFlg(keisokuTansiFlg);
        //CWK2-0012SP 行追加
        regIntMeasGetStationReqMsgBO.setRequestLimitFlg(requestLimitFlg);
        // CWK2-0151SP 行追加
        regIntMeasGetStationReqMsgBO.setBeforeGetTime(beforeGetTime);

        return regIntMeasGetStationReqMsgBO;
    }


    /**
     * <p>[概 要] 警報履歴取得常駐要求電文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報履歴取得常駐要求電文
     */
    AlarmHistoryGetStationReqMsgBO getAlarmHistoryGetStationReqMsg() {

        // ビル・設備関連情報からビルＩＤを取得
        String billId = billEquipRelInfo.getBillIdKikiBill();

        // 個別部の設定
        alarmHistoryGetStationReqMsgBO.setBillId(billId);
        if (lastGenDate != null) {
            alarmHistoryGetStationReqMsgBO.setLastGenDate(lastGenDate);
        }

        return alarmHistoryGetStationReqMsgBO;
    }


    /**
     * <p>[概 要] 運転時間情報（エンジン)を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/01 v3_1-99 削除</p>
     */
    //void updEngUntenTmInfo() {
    //
    //    // 遠隔制御装置実施テーブルデータ
    //    List seigyoEquipExecuteTableData = null;
    //    //CWK2-0184PT2 追加開始
    //    // CSV出力用格納マップ
    //    HashMap remoteCtrlEquipActMap = null;
    //    //CWK2-0184PT2 追加終了
    //
    //    if (executeBtnPushFlg) {
    //        // 実行ボタン押下後 ⇒ 実施後へ表示
    //        seigyoEquipExecuteTableData = getVisibleAfterExeTable().getSnapShotGroupRowList();
    //        //CWK2-0184PT2 追加開始
    //        remoteCtrlEquipActMap = remoteCtrlEquipAfterActMap;
    //        //CWK2-0184PT2 追加終了
    //    } else {
    //        // 実行ボタン押下前 ⇒ 実施前へ表示
    //        seigyoEquipExecuteTableData = getVisibleBeforeExeTable().getSnapShotGroupRowList();
    //        //CWK2-0184PT2 追加開始
    //        remoteCtrlEquipActMap = remoteCtrlEquipBeforeActMap;
    //        //CWK2-0184PT2 追加終了
    //    }
    //
    //    IBaseTableRowGroup tableRowGroup = null; // 行グループ
    //    IBaseTableRow tableRow = null; // 行
    //
    //    // エンジン・蓄電池運転時間情報行の取得
    //    EngStrgbatUntenTmInfo[] engStrgbatUntenTmInfo = replyRegIntMeasResultGetParam.getEngStrgbatUntenTmInfo();
    //    if (engStrgbatUntenTmInfo != null
    //            && engStrgbatUpdateRow < seigyoEquipExecuteTableData.size()) {
    //        for (int i = 0; i < engStrgbatUntenTmInfo.length; i++) {
    //            // エンジン･蓄電池CD
    //            String engbatsbtCd = (engStrgbatUntenTmInfo[i].getEngbatsbtCd()).substring(0, 3);
    //            // 装置状態
    //            int souchiCond = engStrgbatUntenTmInfo[i].getSouchiCond();
    //            // 運転可能初期時間(分)
    //            int untenImTm = engStrgbatUntenTmInfo[i].getUntenImTm();
    //
    //            if (engbatsbtCd.equals(EngBatSbtCdConstants.ENGINE)
    //                            && souchiCond == SouchiCondConstants.RUNNING
    //                            && untenImTm != NullValueConstants.INT_NULL) {
    //                // ログ出力
    //                if (MHH.isDebug()) {
    //                    MHH.debug("エンジン運転時間の減算");
    //                }
    //
    //                // 更新対象行の取得
    //                tableRowGroup = (IBaseTableRowGroup) seigyoEquipExecuteTableData.get(engStrgbatUpdateRow);
    //                tableRow = tableRowGroup.getTableRow(0);
    //                String updRowBeforeInfo = (String) tableRow.getValueAt(0);
    //                String firstStr = updRowBeforeInfo.substring(0, 16);
    //                String lastStr = updRowBeforeInfo.substring(
    //                                updRowBeforeInfo.indexOf(RegIntMeasInfoDisp.SLASH_ZEN) - 1);
    //
    //                // ログ出力
    //                if (MHH.isDebug()) {
    //                    MHH.debug("更新前時間 [" + updRowBeforeInfo + "]");
    //                }
    //
    //                // エンジン運転時間の減算(CL運転可能時間 - CL運転経過計測時間)
    //                long engUntenTm = engClientMaintainUntenTm - engUntenPassTm;
    //
    //                // エンジン運転時間の編集
    //                String updRowAfterInfo = firstStr
    //                                       + editUntnTm(engUntenTm)
    //                                       + lastStr;
    //                // ログ出力
    //                if (MHH.isDebug()) {
    //                    MHH.debug("更新後時間 [" + updRowAfterInfo + "]");
    //                }
    //
    //                // 表示更新
    //                tableRow.setValueAt(updRowAfterInfo, 0);
    //                ((BaseTableRowGroup) tableRowGroup).addTableRow(tableRow);
    //
    //                //CWK2-0184PT2 追加開始
    //                // CSV出力用格納マップ更新
    //                remoteCtrlEquipActMap.put(RegIntMeasInfoDisp.CSVMAPKEY_ENGUNTENTM, updRowAfterInfo.substring(16));
    //                //CWK2-0184PT2 追加終了
    //            }
    //        }
    //    }
    //}


    /**
     * <p>[概 要] 運転時間情報（蓄電池）を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/01 v3_1-99 削除</p>
     */
    //void updBattUntenTmInfo() {
    //
    //    // 遠隔制御装置実施テーブルデータ
    //    List seigyoEquipExecuteTableData = null;
    //    //CWK2-0184PT2 追加開始
    //    // CSV出力用格納マップ
    //    HashMap remoteCtrlEquipActMap = null;
    //    //CWK2-0184PT2 追加終了
    //
    //    if (executeBtnPushFlg) {
    //        // 実行ボタン押下後 ⇒ 実施後へ表示
    //        seigyoEquipExecuteTableData = getVisibleAfterExeTable().getSnapShotGroupRowList();
    //        //CWK2-0184PT2 追加開始
    //        remoteCtrlEquipActMap = remoteCtrlEquipAfterActMap;
    //        //CWK2-0184PT2 追加終了
    //    } else {
    //        // 実行ボタン押下前 ⇒ 実施前へ表示
    //        seigyoEquipExecuteTableData = getVisibleBeforeExeTable().getSnapShotGroupRowList();
    //        //CWK2-0184PT2 追加開始
    //        remoteCtrlEquipActMap = remoteCtrlEquipBeforeActMap;
    //        //CWK2-0184PT2 追加終了
    //    }
    //
    //    IBaseTableRowGroup tableRowGroup = null; // 行グループ
    //    IBaseTableRow tableRow = null; // 行
    //
    //    // エンジン・蓄電池運転時間情報行の取得
    //    EngStrgbatUntenTmInfo[] engStrgbatUntenTmInfo = replyRegIntMeasResultGetParam.getEngStrgbatUntenTmInfo();
    //    if (engStrgbatUntenTmInfo != null
    //            && engStrgbatUpdateRow < seigyoEquipExecuteTableData.size()) {
    //        for (int i = 0; i < engStrgbatUntenTmInfo.length; i++) {
    //            // エンジン･蓄電池CD
    //            String engbatsbtCd = (engStrgbatUntenTmInfo[i].getEngbatsbtCd()).substring(0, 3);
    //            // 装置状態
    //            int souchiCond = engStrgbatUntenTmInfo[i].getSouchiCond();
    //            // 運転可能初期時間(分)
    //            int untenImTm = engStrgbatUntenTmInfo[i].getUntenImTm();
    //
    //            if (!engbatsbtCd.equals(EngBatSbtCdConstants.ENGINE)
    //                            && souchiCond == SouchiCondConstants.RUNNING
    //                            && untenImTm != NullValueConstants.INT_NULL) {
    //                // ログ出力
    //                if (MHH.isDebug()) {
    //                    MHH.debug("蓄電池放電残時間の減算");
    //                }
    //
    //                // 更新対象行の取得
    //                tableRowGroup = (IBaseTableRowGroup) seigyoEquipExecuteTableData.get(engStrgbatUpdateRow);
    //                tableRow = tableRowGroup.getTableRow(1);
    //                String updRowBeforeInfo = (String) tableRow.getValueAt(0);
    //                String firstStr = updRowBeforeInfo.substring(0, 16);
    //                String lastStr = updRowBeforeInfo.substring(
    //                                updRowBeforeInfo.indexOf(RegIntMeasInfoDisp.SLASH_ZEN) - 1);
    //
    //                // ログ出力
    //                if (MHH.isDebug()) {
    //                    MHH.debug("更新前時間 [" + updRowBeforeInfo + "]");
    //                }
    //
    //                // 蓄電池放電残時間の減算(CL運転可能時間 - CL運転経過計測時間)
    //                long battUntenTm = battClientMaintainUntenTm - battUntenPassTm;
    //
    //                // 蓄電池放電残時間の編集
    //                String updRowAfterInfo = firstStr
    //                                       + editUntnTm(battUntenTm)
    //                                       + lastStr;
    //                // ログ出力
    //                if (MHH.isDebug()) {
    //                    MHH.debug("更新後時間 [" + updRowAfterInfo + "]");
    //                }
    //
    //                // 表示更新
    //                tableRow.setValueAt(updRowAfterInfo, 0);
    //                ((BaseTableRowGroup) tableRowGroup).addTableRow(tableRow);
    //
    //                //CWK2-0184PT2 追加開始
    //                // CSV出力用格納マップ更新
    //                remoteCtrlEquipActMap.put(RegIntMeasInfoDisp.CSVMAPKEY_BATTREMAINTM, updRowAfterInfo.substring(16));
    //                //CWK2-0184PT2 追加終了
    //            }
    //        }
    //    }
    //}


    /**
     * <p>[概 要] 運転経過時間（エンジン）を計算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/01 v3_1-99 削除</p>
     * @param nowDateTime 現在時刻(ミリ秒)
     */
    //void setEngUntenPassTm(long nowDateTime) {
    //
    //    engUntenPassTm = nowDateTime - engUntenStartTm;
    //    if (MHH.isDebug()) {
    //        MHH.debug("運転経過時間（エンジン）計算 [" + engUntenPassTm + "]");
    //    }
    //}


    /**
     * <p>[概 要] 運転経過時間（蓄電池）を計算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/01 v3_1-99 削除</p>
     * @param nowDateTime 現在時刻(ミリ秒)
     */
    //void setBattUntenPassTm(long nowDateTime) {
    //
    //    battUntenPassTm = nowDateTime - battUntenStartTm;
    //    if (MHH.isDebug()) {
    //        MHH.debug("運転経過時間（蓄電池）計算 [" + battUntenPassTm + "]");
    //    }
    //}


    /**
     * <p>[概 要] スクロールバーの位置を保持します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void setScrollBarValue() {

        seigyoEquipExecuteScrollBarValue = seigyoEquipExecuteScrollBar.getValue();
        //IV-V1-2-1 削除行
        //billKeihoScrollBarValue = getVisibleKeihoTable().getVertSB().getValue();
    }


    /**
     * <p>[概 要] メッセージテキストフィールドを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージＩＤ
     * @param msgKbn メッセージ設定処理区分
     */
    void dispMessageTxtFld(String messageId, int msgKbn) {

        if (messageId != null) {
            String message = MessageHandlerUtil.getMessage(messageId);
            messageTxtFld.setText(message);
            if (messageId.equals(GeneralEquipRemoteCtrlDialogMsgSetter.BILLEQUIPRELINFO_NODATA_ERROR2)) {
                // ビル・関連情報の該当データが無い場合(CD03016)

                executeBtn.setEnabled(false); // 実行ボタン非活性
            }
        } else {
            messageTxtFld.setText("");
        }
        textFieldMessageKbn = msgKbn;
    }


    /**
     * <p>[概 要] メッセージテキストフィールドを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージＩＤ
     * @param message メッセージ
     * @param msgKbn メッセージ設定処理区分
     */
    void dispMessageTxtFld(String messageId, String message, int msgKbn) {

        messageTxtFld.setText(message);
        textFieldMessageKbn = msgKbn;
    }


    /**
     * <p>[概 要] メッセージ設定処理区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージ設定処理区分
     */
    public int getTextFieldMessageKbn() {

        return textFieldMessageKbn;
    }


    /**
     * <p>[概 要] 表示ダイアログ数を減算し、その結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示ダイアログ件数
     */
    int decreaseDispDialog() {

        return --dispDialogCnt;

    }


    /**
     * <p>[概 要] 表示ダイアログ数を加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示ダイアログ件数
     */
    int increaseDispDialog() {

        return dispDialogCnt++;

    }


    /**
     * <p>[概 要] 表示ダイアログのメッセージを消去します。</p>
     * <p>[詳 細] 表示ダイアログメッセージ格納リストから指定メッセージを消去します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message メッセージ
     */
    void removeDispDialogMsg(String message) {

        if (dispDialogMsgList != null) {
            dispDialogMsgList.remove(message);
        }
    }


    /**
     * <p>[概 要] 表示ダイアログのメッセージチェックします。</p>
     * <p>[詳 細] 表示ダイアログメッセージ格納リストに、指定メッセージが存在するかどうかをチェックします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message メッセージ
     * @return チェック結果
     */
    boolean checkDispDialogMsg(String message) {

        if (dispDialogMsgList != null) {
            if (dispDialogMsgList.contains(message)) {
                return true;
            } else {
                dispDialogMsgList.add(message);
                return false;
            }
        }
        return false;
    }


    /**
     * <p>[概 要] 表示ダイアログのメッセージチェックします。</p>
     * <p>[詳 細] 表示ダイアログメッセージ格納リストに、指定メッセージが存在するか、
     *            メッセージの時計情報が同時刻かどうかをチェックします。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0087MA対応により追加。</p>
     * @param message メッセージ
     * @param time 時計情報
     * @return チェック結果
     */
    boolean checkDispDialogMsgTime(String message, Timestamp time) {

        if (dispDialogMsgList != null) {
            if (dispDialogMsgList.contains(message) && dispDialogTimeList.contains(time)) {
                return true;
            } else {
                dispDialogMsgList.add(message);
                dispDialogTimeList.add(time);
                return false;
            }
        }
        return false;
    }


    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     * @param eventSbtCd イベント種別ＣＤ
     */
    void replyDialogAnswer(int answer, int eventSbtCd) {

        // 画面初期表示イベントの場合
        if (eventSbtCd == EVENTSBTCD_SCRINITDISP) {
            if (answer == DialogConstants.OK_OPTION) {
                // 親画面の活性制御
                this.setCtrlParentCL();
                // 画面を破棄
                this.dispose();
            }
        }
        // 実行ボタン押下イベントの場合
        if (eventSbtCd == EVENTSBTCD_ACTBUTTONPUSH) {
            if (answer == DialogConstants.YES_OPTION) {
                // 一般設備実行ボタン押下強制実行
                compulActGeneralEquipActButtonPush();

            } else if (answer == DialogConstants.NO_OPTION) {
                // タイマー起動制御
                if (alarmHistoryGetTimerFlgBeforeActBtnPush
                                == GeneralEquipRemoteCtrlTimerTask.GENERALEQUIPREMOTECTRL_TIMERFLG_START) {
                    // 実行ボタン押下前に起動している場合、警報履歴取得タイマーを起動
                    this.alarmHistoryGetTimerStart();
                }
                if (regIntMeasGetTimerFlgBeforeActBtnPush
                                == GeneralEquipRemoteCtrlTimerTask.GENERALEQUIPREMOTECTRL_TIMERFLG_START) {
                    // 実行ボタン押下前に起動している場合、定間隔計測取得タイマーの起動
                    this.regIntMeasGetTimerStart();
                }
            }
        }
        // 画面表示終了イベントの場合
        if (eventSbtCd == EVENTSBTCD_SCRDISPEND) {

            if (answer == DialogConstants.YES_OPTION) {
                // 『はい』ボタン押下

                // 一般設備遠隔制御画面終了再処理
                reActGeneralEquipRemoteCtrlScrEnd();
            } else if (answer == DialogConstants.OK_OPTION) {
                // 『OK』ボタン押下

                // タイマーを破棄
                this.timerDispose();
                // 親画面の活性制御
                this.setCtrlParentCL();
                // 画面を破棄
                this.dispose();
            }
        }
    }


    /**
     * <p>[概 要] 親(遠隔制御設定)画面の活性制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void setCtrlParentCL() {

        if (parentCL != null) {
            // 呼び出し元が存在している場合
            parentCL.receiveCancel(this, receParamCP.getSotiId());
        }
    }


    /**
     * <p>[概 要] タイマー破棄処理です。</p>
     * <p>[詳 細] 本画面で生成されたタイマーをすべて破棄します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void timerDispose() {

        // 定間隔計測取得タイマーを破棄
        regIntMeasGetTimer.cancel();
        // 警報履歴取得タイマーを破棄
        alarmHistoryGetTimer.cancel();
        // v3_1-99 削除開始
        //// 運転時間（エンジン）表示更新タイマーを破棄
        //engUntenTmUpdTimer.cancel();
        //// 運転時間（蓄電池）表示更新タイマーを破棄
        //battUntenTmUpdTimer.cancel();
        // v3_1-99 削除終了
    }

    //故障管理ID:0000103 削除開始
    ///**
    // * <p>[概 要] 「×（閉じる）ボタン」、「ALT + F4」のイベントです。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param e イベント
    // */
    //protected void processWindowEvent(WindowEvent e) {

    //    if (e.getID() == WindowEvent.WINDOW_CLOSING) {
    //        // 一般設備遠隔制御画面終了処理の実行
    //        generalEquipRemoteCtrlScrEndProc();
    //    }
    //}
    //故障管理ID:0000103 削除開始

    /**
     * <p>[概 要] 終了実行処理です。</p>
     * <p>[詳 細] 終了時に呼ばれるメソッドです。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

        // 一般設備遠隔制御画面終了処理の実行
        generalEquipRemoteCtrlScrEndProc();
    }


    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {

        // nothing to do
    }


    // ▼▼▼ 汎用ポップアップメニュー関連メソッド(表示可能フラグ) ▼▼▼
    /**
     * <p>[概 要] 「定間隔計測」→「ビル」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleRegIntMeasDispBil() {

        return true;
    }


    /**
     * <p>[概 要] 「定間隔計測」→「設備」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleRegIntMeasDispEquip() {

        return true;
    }


    /**
     * <p>[概 要] 「定間隔計測」→「蓄電池管理(ビル)」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleRegIntMeasDispStrgbat() {

        return true;
    }


    /**
     * <p>[概 要] 「定間隔計測」→「ENG(ビル)」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleRegIntMeasDispEng() {

        return true;
    }


    /**
     * <p>[概 要] 「運転状態」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleOpeStatInfo() {

        return opeStatInfoDispFlg;
    }


    /**
     * <p>[概 要] 「連絡配信」→「お客様連絡」→「設備」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleCustomerEquip() {

        return true;
    }


    /**
     * <p>[概 要] 「連絡配信」→「お客様連絡」→「ビル」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleCustomerBill() {

        return true;
    }


    /**
     * <p>[概 要] 「連絡配信」→「F/FE連絡」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleNttFFe() {

        return true;
    }


    /**
     * <p>[概 要] 「連絡配信」→「電力会社連絡」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleEpc() {

        return true;
    }


    /**
     * <p>[概 要] 「連絡配信」→「メーカ連絡」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleMaker() {

        return true;
    }


    /**
     * <p>[概 要] 「連絡配信」→「調達先」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleSupplier() {

        return true;
    }


    /**
     * <p>[概 要] 「連絡配信」→「ビル」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleBill() {

        return true;
    }


    /**
     * <p>[概 要] 「連絡配信」→「その他」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleOther() {

        return true;
    }


    /**
     * <p>[概 要] 「イベント履歴」→「ビル」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleEventHistorySrchClOfBill() {

        return true;
    }


    /**
     * <p>[概 要] 「イベント履歴」→「設備」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleEventHistorySrchClOfEquip() {

        return true;
    }


    /**
     * <p>[概 要] 「ビル情報」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleBilInfo() {

        return true;
    }


    /**
     * <p>[概 要] 「設備情報」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleEquipInfo() {

        return true;
    }


    /**
     * <p>[概 要] 「作業計画」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleWorkPlanListDisp() {

        return true;
    }


    /**
     * <p>[概 要] 「周知連絡」→「ビル」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleComknowRgltInfoBil() {

        return true;
    }


    /**
     * <p>[概 要] 「周知連絡」→「設備」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleComknowRgltInfoEquip() {

        return true;
    }


    // ▲▲▲ 汎用ポップアップメニュー関連メソッド(表示可能フラグ) ▲▲▲
    // ▼▼▼ 汎用ポップアップメニュー関連メソッド(パラメータ) ▼▼▼
    /**
     * <p>[概 要] 「定間隔計測」→「ビル」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public IRegIntMeasDispCP getCheckInfoDispCPBil() {

        regIntMeasDispCP.setType(IRegIntMeasDispCP.TYPE_BILL);
        return regIntMeasDispCP;
    }


    /**
     * <p>[概 要] 「定間隔計測」→「設備」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public IRegIntMeasDispCP getCheckInfoDispCPEquip() {

        regIntMeasDispCP.setType(IRegIntMeasDispCP.TYPE_EQUIP);
        return regIntMeasDispCP;
    }


    /**
     * <p>[概 要] 「定間隔計測」→「蓄電池管理(ビル)」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public IRegIntMeasDispCP getCheckInfoDispCPStrgbat() {

        regIntMeasDispCP.setType(IRegIntMeasDispCP.TYPE_BAT);
        return regIntMeasDispCP;
    }


    /**
     * <p>[概 要] 「定間隔計測」→「ENG(ビル)」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public IRegIntMeasDispCP getCheckInfoDispCPEng() {

        regIntMeasDispCP.setType(IRegIntMeasDispCP.TYPE_ENG);
        return regIntMeasDispCP;
    }


    /**
     * <p>[概 要] 「運転状態」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public OpeStatInfoCP getOpeStatInfoCP() {

        return opeStatInfoCP;
    }


    /**
     * <p>[概 要] 「連絡配信」→「お客様連絡」→「設備」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public Object getCustomerEquipCP() {

        contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.CUSTOMER);

        // 設備情報を設定
        contactListCP.setFloorCd(billEquipRelInfo.getFloorCdSoti());
        contactListCP.setSotiId(billEquipRelInfo.getSotiIdSoti());
        contactListCP.setGoki(billEquipRelInfo.getGokiSoti());
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("画面引渡しパラメータ(「連絡配信」→「お客様連絡」→「設備」) [" + contactListCP.toString() + "]");
        }
        return contactListCP;
    }


    /**
     * <p>[概 要] 「連絡配信」→「お客様連絡」→「ビル」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public Object getCustomerBillCP() {

        contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.CUSTOMER);

        // 設備情報を未設定へ変更
        contactListCP.setFloorCd(NullValueConstants.INT_NULL);
        contactListCP.setSotiId(null);
        contactListCP.setGoki(NullValueConstants.INT_NULL);
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("画面引渡しパラメータ(「連絡配信」→「お客様連絡」→「ビル」) [" + contactListCP.toString() + "]");
        }
        return contactListCP;
    }


    /**
     * <p>[概 要] 「連絡配信」→「F/FE連絡」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public Object getNttFFeCP() {

        contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.NTTFFE_ORGANIZATION);

        // 設備情報を未設定へ変更
        contactListCP.setFloorCd(NullValueConstants.INT_NULL);
        contactListCP.setSotiId(null);
        contactListCP.setGoki(NullValueConstants.INT_NULL);
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("画面引渡しパラメータ(「連絡配信」→「F/FE連絡」) [" + contactListCP.toString() + "]");
        }
        return contactListCP;
    }


    /**
     * <p>[概 要] 「連絡配信」→「電力会社連絡」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public Object getEpcCP() {

        contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.EPC);

        // 設備情報を未設定へ変更
        contactListCP.setFloorCd(NullValueConstants.INT_NULL);
        contactListCP.setSotiId(null);
        contactListCP.setGoki(NullValueConstants.INT_NULL);
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("画面引渡しパラメータ(「連絡配信」→「電力会社連絡」) [" + contactListCP.toString() + "]");
        }
        return contactListCP;
    }


    /**
     * <p>[概 要] 「連絡配信」→「メーカ連絡」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public Object getMakerCP() {

        contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.MAKER);

        // 設備情報を設定
        contactListCP.setFloorCd(billEquipRelInfo.getFloorCdSoti());
        contactListCP.setSotiId(billEquipRelInfo.getSotiIdSoti());
        contactListCP.setGoki(billEquipRelInfo.getGokiSoti());
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("画面引渡しパラメータ(「連絡配信」→「メーカ連絡」) [" + contactListCP.toString() + "]");
        }
        return contactListCP;
    }


    /**
     * <p>[概 要] 「連絡配信」→「調達先」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public ContactListCP getSupplierCP() {

        contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.SUPPLIER);

        // 設備情報を未設定へ変更
        contactListCP.setFloorCd(NullValueConstants.INT_NULL);
        contactListCP.setSotiId(null);
        contactListCP.setGoki(NullValueConstants.INT_NULL);
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("画面引渡しパラメータ(「連絡配信」→「調達先」) [" + contactListCP.toString() + "]");
        }
        return contactListCP;
    }


    /**
     * <p>[概 要] 「連絡配信」→「ビル」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public ContactListCP getBillCP() {

        contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.BILL);

        // 設備情報を未設定へ変更
        contactListCP.setFloorCd(NullValueConstants.INT_NULL);
        contactListCP.setSotiId(null);
        contactListCP.setGoki(NullValueConstants.INT_NULL);
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("画面引渡しパラメータ(「連絡配信」→「ビル」) [" + contactListCP.toString() + "]");
        }
        return contactListCP;
    }


    /**
     * <p>[概 要] 「連絡配信」→「その他」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public ContactListCP getOtherCP() {

        contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.OTHER);

        // 設備情報を未設定へ変更
        contactListCP.setFloorCd(NullValueConstants.INT_NULL);
        contactListCP.setSotiId(null);
        contactListCP.setGoki(NullValueConstants.INT_NULL);
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("画面引渡しパラメータ(「連絡配信」→「その他」) [" + contactListCP.toString() + "]");
        }
        return contactListCP;
    }


    /**
     * <p>[概 要] 「イベント履歴」→「ビル」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public EventHistorySrchCP getEventHistorySrchCpOfBill() {

        // 設備情報を未設定へ変更
        eventHistorySrchCP.setFloorCd(NullValueConstants.INT_NULL);
        eventHistorySrchCP.setSotiId(null);
        eventHistorySrchCP.setSotignCd(NullValueConstants.INT_NULL);
        eventHistorySrchCP.setSisnkaiCd(NullValueConstants.INT_NULL);
        eventHistorySrchCP.setSisnjgshCd(NullValueConstants.INT_NULL);

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("画面引渡しパラメータ(「イベント履歴」→「ビル」) [" + eventHistorySrchCP.toString() + "]");
        }
        return eventHistorySrchCP;
    }


    /**
     * <p>[概 要] 「イベント履歴」→「設備」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public EventHistorySrchCP getEventHistorySrchCpOfEquip() {

        // 設備情報を設定
        eventHistorySrchCP.setFloorCd(billEquipRelInfo.getFloorCdSoti());
        eventHistorySrchCP.setSotiId(billEquipRelInfo.getSotiIdSoti());
        eventHistorySrchCP.setSotignCd(billEquipRelInfo.getSotignCdSoti());
        eventHistorySrchCP.setSisnkaiCd(billEquipRelInfo.getSisnkaiCdSoti());
        eventHistorySrchCP.setSisnjgshCd(billEquipRelInfo.getSisnjgshCdSoti());

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("画面引渡しパラメータ(「イベント履歴」→「設備」) [" + eventHistorySrchCP.toString() + "]");
        }
        return eventHistorySrchCP;
    }


    /**
     * <p>[概 要] 「ビル情報」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public IBilInfoCP getBilInfoCP() {

        if (MHH.isDebug()) {
            MHH.debug("保守支援WebB・ビル情報受取パラメータ：" + bilInfoCP);
        }
        return bilInfoCP;
    }


    /**
     * <p>[概 要] 「設備情報」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public IEquipInfoCP getEquipInfoCP() {

        if (MHH.isDebug()) {
            MHH.debug("保守支援WebB・設備情報受取パラメータ：" + equipInfoCP);
        }
        return equipInfoCP;
    }


    /**
     * <p>[概 要] 「作業計画」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public IWorkPlanListDispCP getWorkPlanListDispCP() {

        if (MHH.isDebug()) {
            MHH.debug("保守支援WebB・作業計画受取パラメータ：" + workPlanListDispCP);
        }
        return workPlanListDispCP;
    }


    /**
     * <p>[概 要] 「周知連絡」→「ビル」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public IComknowRgltInfoCP getComknowRgltInfoCPBil() {

        // 表示区分にビルを設定
        comknowRgltInfoCP
        .setType(SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_BILL);

        // 設備情報を未設定へ変更
        comknowRgltInfoCP.setSotiId(null);

        if (MHH.isDebug()) {
            MHH.debug("保守支援WebB・周知・規制情報受取パラメータ「ビル」：" + comknowRgltInfoCP);
        }
        return comknowRgltInfoCP;
    }


    /**
     * <p>[概 要] 「周知連絡」→「設備」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public IComknowRgltInfoCP getComknowRgltInfoCPEquip() {

        // 表示区分に設備を設定
        comknowRgltInfoCP
        .setType(SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_EQUIP);

        if (MHH.isDebug()) {
            MHH.debug("保守支援WebB・周知・規制情報受取パラメータ「設備」：" + comknowRgltInfoCP);
        }
        return comknowRgltInfoCP;
    }


    /**
     * <p>[概 要] 外部システムを URL 起動処理から返却されたコードの通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/12/06 III-V1-5-11 変更</p>
     * @param code 外部システムを URL 起動処理から返却されたコード
     */
    public void callBackExternalSystemUrlCode(int code) {

        if (code != SSOConst.SSO_MSG_GENERAL_SUCCESS) {
            // III-V1-5-11 追加開始
            if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.SERVER_ERROR_CD) {
                // メッセージを作成
                String message = MessageHandlerUtil
                        .getMessage(MESSAGE_ID_CONNECT_EXCEPTION, MESSAGE_PARAM);
                if (!checkDispDialogMsg(message)) {
                    // エラーダイアログを生成
                    dialog = new GeneralEquipRemoteCtrlDialog(this, null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR,
                            MESSAGE_ID_CONNECT_EXCEPTION, message, EVENTSBTCD_INITVALUE);
                    // ダイアログを表示
                    dialog.showDialog();
                    // 表示ダイアログ数を加算
                    increaseDispDialog();
                }
            } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.OPC_ERROR_CD) {
                // メッセージを作成
                String message = MessageHandlerUtil.getMessage(GET_OPC_ERROR);
                if (!checkDispDialogMsg(message)) {
                    // エラーダイアログを生成
                    dialog = new GeneralEquipRemoteCtrlDialog(this, null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, GET_OPC_ERROR, message,
                            EVENTSBTCD_INITVALUE);
                    // ダイアログを表示
                    dialog.showDialog();
                    // 表示ダイアログ数を加算
                    increaseDispDialog();
                }
            } else {
                // III-V1-5-11 追加終了
                // メッセージを作成
                String message = MessageHandlerUtil.getMessage(MESSAGE_ID_EXCEPTION);
    
                if (!checkDispDialogMsg(message)) {
                    // エラーダイアログを生成
                    dialog = new GeneralEquipRemoteCtrlDialog(this, null, DialogConstants.BUTTON_KIND_OK,
                                    DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION, message,
                                    EVENTSBTCD_INITVALUE);
                    // ダイアログを表示
                    dialog.showDialog();
                    // 表示ダイアログ数を加算
                    increaseDispDialog();
                }
            // III-V1-5-11 追加行
            }
        }
    }


    /**
     * <p>[概 要] 外部システムを URL 起動処理の例外の通知を受けます。</p>
     * <p>[詳 細] このときにログの出力は行っていません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 外部システムを URL 起動処理の例外
     */
    public void callBackExternalSystemUrlException(Exception e) {

        // メッセージを作成
        String message = MessageHandlerUtil.getMessage(MESSAGE_ID_EXCEPTION);

        if (!checkDispDialogMsg(message)) {
            // エラーダイアログを生成
            dialog = new GeneralEquipRemoteCtrlDialog(this, null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION, message,
                            EVENTSBTCD_INITVALUE);
            // ダイアログを表示
            dialog.showDialog();
            // 表示ダイアログ数を加算
            increaseDispDialog();
        }

        // ログ出力
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
        // Exception を付与
        logHelper.setException(e);
        logHelper.writeLog();
    }
    // ▲▲▲ 汎用ポップアップメニュー関連メソッド(パラメータ) ▲▲▲

    /**
     * <p>[概 要] 一般設備遠隔制御画面の表示処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void displayGeneralEquipRemoteCtrl() {

        // 一般設備遠隔制御画面初期表示要求電文を生成
        GeneralEquipRemoteCtrlScrInitDispReqMsgBO req = new GeneralEquipRemoteCtrlScrInitDispReqMsgBO();

        // 共通ヘッダ部の設定
        req.setMessageId(AbstractGeneralEquipRemoteCtrlReqMsgBO.MESSAGE_ID);
        req.setSenderFunctionId(FUNCTION_ID);
        req.setSenderFunctionName(FUNCTION_NAME);
        req.setOpcSbtCd(receParamCP.getOpssbtCd());
        req.setDesisionType(AbstractGeneralEquipRemoteCtrlReqMsgBO.DESISION_TYPE_P_1);
        req.setGamenId(gamenId);

        // 個別部の設定
        req.setJissiId(receParamCP.getCtrlUserId());
        req.setJissiNm(receParamCP.getCtrlUserNm());
        req.setJissiKaiNm(receParamCP.getCtrlCompNm());
        req.setJissiBunmNm(receParamCP.getCtrlUserBumnNm());
        req.setTermSbtNm((ClientCommonInfo.getInstance()).getTermKindName());
        req.setSotiId(receParamCP.getSotiId());
        req.setStartKbn(AbstractGeneralEquipRemoteCtrlReqMsgBO.STARTKBN_SCRINITDISP);
        req.setGamenId(gamenId);

        // 一般設備遠隔制御画面初期表示処理の実行
        eventThrd = new GeneralEquipRemoteCtrlEventThread(this, req, EVENTSBTCD_SCRINITDISP);
        eventThrd.start();
    }


    /**
     * <p>[概 要] 遠隔制御設定画面から遷移パラメータ受け取ります。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentCL 遠隔制御設定画面
     * @param newReceParamCP 一般設備遠隔制御受取パラメータ
     */
    public void receiveParentParameter(RemoteCtrlSetupCL newParentCL,
                    IGeneralEquipRemoteCtrlReceParamCP newReceParamCP) {

        this.receParamCP = newReceParamCP;
        // 呼び出し元画面を設定
        this.parentCL = newParentCL;
        // 画面起動時の引渡しパラメータを設定
        this.receParamCP = newReceParamCP;
        // 画面タイトルを設定
        this.setTilteMessage(receParamCP.getBillNm(), receParamCP.getSotNm1(), receParamCP.getSotNm2(),
                        receParamCP.getGoki());

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** " + FUNCTION_NAME + "(画面間パラメータ) ***** [" + receParamCP.toString() + "]");
        }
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
        SortEventThread sortEventThread = new SortEventThread(this, newSortCondInputCP);
        sortEventThread.start();

    }


    /**
     * <p>[概 要] 並べ替え条件入力画面へ譲渡する遷移パラメータ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並べ替え条件入力画面へ譲渡する遷移パラメータ情報
     */
    public SortCondInputCP getSortCondInputCP() {

        // 遷移パラメータ情報がない場合
        if (sortCondInputCP == null) {
            // 遷移パラメータ情報を生成
            sortCondInputCP = new SortCondInputCP();
        }
        return sortCondInputCP;
    }


    /**
     * <p>[概 要] ビル警報テーブルの行をソートするときの比較するクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] J2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.4 $</p>
     * @author 伊藤 正顕
     */
    class BillKeihoTableComparator implements Comparator {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: GeneralEquipRemoteCtrlCL.java,v 1.4 2017/06/06 04:53:02 soya.suzuki Exp $";


        /**
         * <p>[概 要] 引数のオブジェクトを比較し結果を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param obj1 比較元行グループ
         * @param obj2 比較先行グループ
         * @return 比較結果
         */
        public int compare(Object obj1, Object obj2) {

            IBaseTableRowGroup group1 = (IBaseTableRowGroup) obj1;
            IBaseTableRowGroup group2 = (IBaseTableRowGroup) obj2;

            IBaseTableRow row1 = group1.getTableRow(0);
            IBaseTableRow row2 = group2.getTableRow(0);

            int firstSelectedIndex = 1;
            int secondSelectedIndex = 2;
            int thirdSelectedIndex = 3;
            boolean firstOrderAscending = false;
            boolean secondOrderAscending = true;
            boolean thirdOrderAscending = true;
            if (sortCondInputCP != null) {
                firstSelectedIndex = sortCondInputCP.getFirstSelectedIndex();
                secondSelectedIndex = sortCondInputCP.getSecondSelectedIndex();
                thirdSelectedIndex = sortCondInputCP.getThirdSelectedIndex();
                firstOrderAscending = sortCondInputCP.isFirstOrderAscending();
                secondOrderAscending = sortCondInputCP.isSecondOrderAscending();
                thirdOrderAscending = sortCondInputCP.isThirdOrderAscending();
            }

            List compCdList1 = new ArrayList();
            List compCdList2 = new ArrayList();

            if (firstSelectedIndex > 0) {
                // 第一ソートキーの設定
                compCdList1.add(row1.getValueAt(Integer.parseInt(LIST_ITEM_VALUE[firstSelectedIndex][1])));
                compCdList2.add(row2.getValueAt(Integer.parseInt(LIST_ITEM_VALUE[firstSelectedIndex][1])));
            }
            if (secondSelectedIndex > 0) {
                // 第二ソートキーの設定
                compCdList1.add(row1.getValueAt(Integer.parseInt(LIST_ITEM_VALUE[secondSelectedIndex][1])));
                compCdList2.add(row2.getValueAt(Integer.parseInt(LIST_ITEM_VALUE[secondSelectedIndex][1])));
            }
            if (thirdSelectedIndex > 0) {
                // 第三ソートキーの設定
                compCdList1.add(row1.getValueAt(Integer.parseInt(LIST_ITEM_VALUE[thirdSelectedIndex][1])));
                compCdList2.add(row2.getValueAt(Integer.parseInt(LIST_ITEM_VALUE[thirdSelectedIndex][1])));
            }

            if (compCdList1.size() > 0 && compCdList2.size() > 0) {
                // 第一ソートキーで比較
                Long compCd11 = (Long) compCdList1.get(0);
                Long compCd12 = (Long) compCdList2.get(0);
                int compRslt1 = (compCd11).compareTo(compCd12);
                if (compRslt1 != 0) {
                    // 比較結果を返す
                    if (firstOrderAscending) {
                        // 昇順の場合
                        return compRslt1;
                    } else {
                        // 降順の場合
                        return -compRslt1;
                    }
                } else {
                    if (compCdList1.size() > 1 && compCdList2.size() > 1) {
                        // 第二ソートキーが設定されている場合
                        // 第二ソートキーで比較
                        Long compCd21 = (Long) compCdList1.get(1);
                        Long compCd22 = (Long) compCdList2.get(1);
                        int compRslt2 = compCd21.compareTo(compCd22);
                        if (compRslt2 != 0) {
                            // 比較結果を返す
                            if (secondOrderAscending) {
                                // 昇順の場合
                                return compRslt2;
                            } else {
                                // 降順の場合
                                return -compRslt2;
                            }
                        } else {
                            if (compCdList1.size() > 2 && compCdList2.size() > 2) {
                                // 第三ソートキーが設定されている場合
                                // 第三ソートキーで比較
                                Long compCd31 = (Long) compCdList1.get(2);
                                Long compCd32 = (Long) compCdList2.get(2);
                                int compRslt3 = compCd31.compareTo(compCd32);
                                if (compRslt3 != 0) {
                                    // 比較結果を返す
                                    if (thirdOrderAscending) {
                                        // 昇順の場合
                                        return compRslt3;
                                    } else {
                                        // 降順の場合
                                        return -compRslt3;
                                    }
                                } else {
                                    return compRslt3;
                                }
                            } else {
                                // 第三ソートキーが設定されていない場合
                                return compRslt2;
                            }
                        }
                    } else {
                        // 第二ソートキーが設定されていない場合
                        return compRslt1;
                    }
                }
            } else {
                // ソートキーが設定されていない場合
                return 0;
            }
        }
    }


    /**
     * <p>[概 要] マウスがホイールされたことを通知するクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] J2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.4 $</p>
     * @author 伊藤 正顕
     */
    private class WheelListener implements MouseWheelListener {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: GeneralEquipRemoteCtrlCL.java,v 1.4 2017/06/06 04:53:02 soya.suzuki Exp $";


        /**
         * <p>[概 要] マウスホイールが回転すると呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param event イベント
         */
        public void mouseWheelMoved(MouseWheelEvent event) {

            // ホイール回転数
            int wheelRotation = event.getWheelRotation();
            // スクロールタイプ
            int scrollType = event.getScrollType();
            // 現在のスクロール値
            int currentScrollBarValue = seigyoEquipExecuteScrollBar.getValue();

            if (scrollType == MouseWheelEvent.WHEEL_UNIT_SCROLL) {

                // ホイール回転後のスクロール値
                int changeScrollBarValue = currentScrollBarValue
                                + (wheelRotation * SeigyoEquipExecuteMultiScrollTable.TABLE_ROW_HEIGHT);
                // スクロール値を設定
                seigyoEquipExecuteScrollBar.setValue(changeScrollBarValue);
            }
        }
    }

    /**
     * <p>[概 要] ステータスバー用メッセージＩＤ(一時エリア)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ステータスバー用メッセージＩＤ(一時エリア)
     */
    String getTmpMessageId() {

        return tmpMessageId;
    }

    /**
     * <p>[概 要] スレッド排他を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スレッド排他
     */
    SingleThreadLock getLock() {

        return lock;
    }

    /**
     * <p>[概 要] スレッド排他制御です。</p>
     * <p>[詳 細] 非同期スレッドを 1 Thread ずつ処理を行わせる為の排他制御を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.4 $</p>
     * @author 平田 幸士
     */
    static final class SingleThreadLock {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: GeneralEquipRemoteCtrlCL.java,v 1.4 2017/06/06 04:53:02 soya.suzuki Exp $";

        /**
         * 排他フラグです。
         */
        private boolean locked;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        SingleThreadLock() {
        }

        /**
         * <p>[概 要] 排他を獲得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @throws InterruptedException スレッドのロックを獲得中に割り込まれた場合
         */
        synchronized void acquire() throws InterruptedException {

            while (locked) {

                super.wait();
            }
            locked = true;
        }

        /**
         * <p>[概 要] 排他を開放します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        synchronized void release() {
            locked = false;
            super.notifyAll();
        }
    }
}

/*
 * $Log: GeneralEquipRemoteCtrlCL.java,v $
 * Revision 1.4  2017/06/06 04:53:02  soya.suzuki
 * III-V1-5-10 変更 CDレビュー反映（1.インポート削除箇所に削除コメントを記載）
 *
 */