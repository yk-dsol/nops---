
package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.macsairconremotectrl;

//IV-V1-2-1 追加行
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;
// CWK2-0168 SI4 追加開始
import java.sql.Timestamp;
// CWK2-0168 SI4 追加終了
import java.text.FieldPosition;
//CWK2-0008MA 追加開始
import java.text.ParsePosition;
//CWK2-0008MA 追加終了
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Timer;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
//IV-V1-2-1 追加開始
import javax.swing.JScrollPane;
import javax.swing.JViewport;
//IV-V1-2-1 追加終了
import javax.swing.SwingConstants;
// v3_2-365 追加行
import javax.swing.SwingUtilities;
import javax.swing.border.BevelBorder;
//IV-V1-2-1 追加行
import javax.swing.border.LineBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.plaf.metal.MetalComboBoxUI;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.adapter.ContentPaneComponentAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
//IV-V1-2-1 修正行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFilterPopupMenu;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
//IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
//IV-V1-2-1 削除終了
//IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
//IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
//IV-V1-2-1 修正行
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.CsvHelper;
import jp.co.ntt_f.ops.client.base.util.CsvHelperException;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// v3_2-365 追加行
import jp.co.ntt_f.ops.client.common.constants.ImageIconConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.common.gui.menu.BilInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.BilInfoFilterPopupMenuItemCreator;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.common.gui.menu.ComknowRgltInfoCP;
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
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.common.util.misc.SsoBrowserLauncher;
import jp.co.ntt_f.ops.client.operation.base.AbstractOperationFrame;
import jp.co.ntt_f.ops.client.operation.common.gui.widgets.OperationSpinner;
import jp.co.ntt_f.ops.client.operation.common.gui.widgets.OperationSpinnerModel;
import jp.co.ntt_f.ops.client.operation.common.text.OperationFormat;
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
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.JotaiCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.common.constants.RenrakuKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.SuHuFlgConstants;
// v3_2-365 追加行
import jp.co.ntt_f.ops.common.constants.TokuiInfoUmConstants;
//CWK2-0041MA 追加開始
import jp.co.ntt_f.ops.common.constants.UketukeCdConstants;
//CWK2-0041MA 追加終了
import jp.co.ntt_f.ops.common.constants.UntnCdConstants;
import jp.co.ntt_f.ops.common.constants.ZoneNoConstants;
// III-V1-5-11 追加行
import jp.co.ntt_f.ops.message.cs.common.SsoBrowserGetOpcSbtCdReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.ChgReqOpeStatInfoGroup;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.ChgReqTemptSetupValInfoGroup;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.DaihyoOndoGroup;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.IBillEquipRelInfo;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.IOpeStatGetInfo;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.IRemoteCtrlStartReplyParam;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.ITemptSetupValGetInfo;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconActButtonPushReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconCtrlOpeStatRsltGroup;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconOpeStatGetStationReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconRemoteCtrlInitScrDispReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconRemoteCtrlInitScrDispReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconRemoteCtrlScrEndReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconRemoteCtrlScrEndReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconTemptSetupValGetStationReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.OpeStatGetGroup;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.OpeStatKomokuGroup;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.SeigyoKomokuGroup;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.TemptSetupManageGroup;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.UnitSetupStatGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttf.sso.common.SSOConst;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了

/**
 * <p>[概 要] 「ＭＡＣＳ空調遠隔制御」画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK21.0.8, Raspberry 1.4.1 </p>
 * <p>[履 歴] 2006/03/27 CWK2-0417 PT 対応</p>
 * <p>[履 歴] 2006/04/10 CWK2-0011 SP 対応</p>
 * <p>[履 歴] 2006/04/14 CWK2-0008 FC 対応</p>
 * <p>[履 歴] 2006/05/09 CWK2-0168 SI4 対応</p>
 * <p>[履 歴] 2006/05/19 CWK2-0083 SP 対応</p>
 * <p>[履 歴] 2006/06/06 CWK2-0095 PT2 対応</p>
 * <p>[履 歴] 2006/06/27 CWK2-0226 PT2 対応</p>
 * <p>[履 歴] 2006/07/11 CWK2-0308 PT2 対応</p>
 * <p>[履 歴] 2006/07/31 CWK2-0219 PT2 対応</p>
 * <p>[履 歴] 2006/08/04 CWK2-0008 MA 対応</p>
 * <p>[履 歴] 2006/08/08 CWK2-0041 MA 対応</p>
 * <p>[履 歴] 2006/08/19 CWK2-0042 MA 対応</p>
 * <p>[履 歴] 2006/08/24 CWK2-0228 PT2 対応</p>
 * <p>[履 歴] 2006/09/04 CWK2-0174 PT2 対応</p>
 * <p>[履 歴] 2007/03/22 故障管理ID:0000103 対応</p>
 * <p>[履 歴] 2007/11/01 v3_2-365 変更</p>
 * <p>[履 歴] 2017/05/26 III-V1-5-10 変更</p>
 * <p>[履 歴] 2017/12/06 III-V1-5-11 変更。</p>
 * <p>[履 歴] 2026/03/06 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 中嶋 崇明
 * @author 2006/3/27 前田 淳子 CWK2-0417 PT 故障対応
 * @author 2006/04/10 伊藤 正顕 CWK2-0011 SP 故障対応
 * @author 2006/04/14 梅崎 聡 CWK2-0008 FC 故障対応
 * @author 2006/05/09 梅崎 聡 CWK2-0168 SI4 故障対応
 * @author 2006/05/19 梅崎 聡 CWK2-0083 SP 故障対応
 * @author 2006/06/06 梅崎 聡 CWK2-0095 PT2 故障対応
 * @author 2006/06/27 伊藤 正顕 CWK2-0226 PT2 故障対応
 * @author 2006/07/11 伊藤 正顕 CWK2-0308 PT2 故障修正
 * @author 2006/07/31 伊藤 正顕 CWK2-0219 PT2 故障対応
 * @author 2006/08/04 伊藤 正顕 CWK2-0008 MA 故障対応
 * @author 2006/08/08 伊藤 正顕 CWK2-0041 MA 故障対応
 * @author 2006/08/19 瀧宮 善正 CWK2-0042 MA 故障対応
 * @author 2006/08/24 瀧宮 善正 CWK2-0228 PT2 故障対応
 * @author 2006/09/04 瀧宮 善正 CWK2-0174 PT2 故障対応
 * @author 2007/03/22 野崎 啓史 故障管理ID:0000103 故障対応
 * @author 2007/11/01 原口 雅則 v3_2-365 変更
 * @author 2017/05/26 鈴木 蒼也 III-V1-5-10 変更
 * @author 2017/12/06 陳 ろ III-V1-5-11 変更
 * @author 2026/03/06 竹村 昇丸 IV-V1-2-1 変更
 */
public final class MACSAirconRemoteCtrlCL
        extends AbstractOperationFrame
        implements ISortCondInputCallBack,
                IRegIntMeasDispFilterMenuTarget,
                IOpeStatInfoFilterMenuTarget,
                IContactListFilterMenuTarget,
                IEventHistoryFilterMenuTarget,
                IBilInfoFilterMenuTarget,
                IEquipInfoFilterMenuTarget, IWorkPlanListDispFilterMenuTarget,
                IComknowRgltInfoFilterMenuTarget, IExternalSystemUrlCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconRemoteCtrlCL.java,v 1.4 2017/06/06 04:54:19 soya.suzuki Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconRemoteCtrlCL.class);

    /**
     * 画面の表示領域の高さです。
     */
    private static final int VIEW_HEIGHT = 644;

    /**
     * 画面の表示領域の幅です。
     */
    private static final int VIEW_WIDTH = 960;

    /**
     * 画面ＩＤです。
     */
    private static final String FUNCTION_ID = "D010600";

    /**
     * 並べ替え条件入力画面に設定する優先されるキーのリスト項目の値です。
     */
    private static final String[][] LIST_ITEM_VALUE = {{"", "00"}, {"ゾーン", "01"},
                    {"ユニット", "02"}};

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
     * 全角スペースです。
     */
    private static final String SPACE_ZEN = "　";

    /**
     * 半角スペースです。
     */
    private static final String SPACE_HAN = " ";

    /**
     * ＣＳＶファイル名称です。
     */
    private static final String CSVFILE_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * 代表点温度が取得できない場合に出力する文字列です。
     */
    private static final String TEMPT_UNDEFINE = "　　－　　";

    /**
     * 「遠隔制御設定」テーブルの行の高さです。
     */
    private static final int TABLE_ROW_HEIGHT = 20;

    /**
     * 「遠隔制御設定」テーブルのカラムサイズです。
     */
    static final int TABLE_COLUMN_SIZE = 11;

    /**
     * 実行機能名です。
     */
    static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * 呼び出し元画面（遠隔制御設定画面）です。
     */
    private RemoteCtrlSetupCL parentCL = null;

    /**
     * 画面起動時の引渡パラメータです。
     */
    private IMACSAirconRemoteCtrlReceParamCP raceCP = null;

    /**
     * 採取時刻の HH:MM フォーマットです。
     */
    private static final SimpleDateFormat TIME_FORMAT =
        new SimpleDateFormat("HH:mm");

//--------------------------------------------------------------------------
    /**
     * コンテントペインです。
     */
    private BasePanel jContentPane = null;

    /**
     * ヘッダパネルです。
     */
    private BasePanel panelHeader = null;

    /**
     * ボディパネル１です。
     */
    private BasePanel panelBody1 = null;

    /**
     * 「遠隔制御設定」テーブルです。
     */
    private BaseTable tableRemoteCtrlSetup = null;

    //IV-V1-2-1 追加開始
    /**
     * 「遠隔制御設定」ヘッダーテーブルです。
     */
    private BaseTable tableRemoteCtrlHeader = null;
    //IV-V1-2-1 追加終了

    /**
     * フッタパネルです。
     */
    private BasePanel panelFooter = null;

    /**
     * 「ビル」パネルです。
     */
    private BasePanel panelBil = null;

    /**
     * 「設備」パネルです。
     */
    private BasePanel panelEquip = null;

    /**
     * 「遠隔制御対象装置」パネルです。
     */
    private BasePanel panelRemoteCtrlTargetEquip = null;

    /**
     * 「代表点温度」パネルです。
     */
    private BasePanel panelTempt = null;

    /**
     * 「エリア」ラベルです。
     */
    private BaseLabel labelArea = null;

    /**
     * 「県域」ラベルです。
     */
    private BaseLabel labelPreRegi = null;

    /**
     * 「サービスセンタ」ラベルです。
     */
    private BaseLabel labelServiceCenter = null;

    /**
     * 「ビル」ラベルです。
     */
    private BaseLabel labelBil = null;

    /**
     * 「設備郡」ラベルです。
     */
    private BaseLabel labelEquipGroup = null;

    /**
     * 「フロア」ラベルです。
     */
    private BaseLabel labelFloor = null;

    /**
     * 「資産管理会社」ラベルです。
     */
    private BaseLabel labelPortManageComp = null;

    /**
     * 「設備・号器」ラベルです。
     */
    private BaseLabel labelGouki = null;

    /**
     * 「資産管理事務所」ラベルです。
     */
    private BaseLabel labelPortManageOffice = null;

    /**
     * 「採取時刻」ラベルです。
     */
    private BaseLabel labelExtrTime = null;

    /**
     * 「ビル状態」ラベルです。
     */
    private BaseLabel labelBilStat = null;

    /**
     * 「ゾーン１」ラベルです。
     */
    private BaseLabel labelZone1 = null;

    /**
     * 「ゾーン２」ラベルです。
     */
    private BaseLabel labelZone2 = null;

    /**
     * 「ゾーン３」ラベルです。
     */
    private BaseLabel labelZone3 = null;

    /**
     * 「ゾーン４」ラベルです。
     */
    private BaseLabel labelZone4 = null;

    /**
     * 「ゾーン５」ラベルです。
     */
    private BaseLabel labelZone5 = null;

    /**
     * 「ビル状態１」ラベルです。
     */
    private BaseLabel labelBilStat1 = null;

    /**
     * 「ビル状態２」ラベルです。
     */
    private BaseLabel labelBilStat2 = null;

    /**
     * 「エリア」テキストフィールドです。
     */
    private BaseTextField textFieldArea = null;

    /**
     * 「県域」テキストフィールドです。
     */
    private BaseTextField textFieldPreRegi = null;

    /**
     * 「サービスセンタ」テキストフィールドです。
     */
    private BaseTextField textFieldServiceCenter = null;

    /**
     * 「ビル」テキストフィールドです。
     */
    private BaseTextField textFieldBil = null;

    /**
     * 「設備郡」テキストフィールドです。
     */
    private BaseTextField textFieldEquipGroup = null;

    /**
     * 「フロア」テキストフィールドです。
     */
    private BaseTextField textFieldFloor = null;

    /**
     * 「資産管理会社」テキストフィールドです。
     */
    private BaseTextField textFieldPortManageComp = null;

    /**
     * 「設備・号器」テキストフィールドです。
     */
    private BaseTextField textFieldGouki = null;

    /**
     * 「資産管理事務所」テキストフィールドです。
     */
    private BaseTextField textFieldPortManageOffice = null;

    /**
     * 「採取時刻」テキストフィールドです。
     */
    private BaseTextField textFieldExtrTime = null;

    /**
     * 「ゾーン１」テキストフィールドです。
     */
    private BaseTextField textFieldZone1 = null;

    /**
     * 「ゾーン２」テキストフィールドです。
     */
    private BaseTextField textFieldZone2 = null;

    /**
     * 「ゾーン３」テキストフィールドです。
     */
    private BaseTextField textFieldZone3 = null;

    /**
     * 「ゾーン４」テキストフィールドです。
     */
    private BaseTextField textFieldZone4 = null;

    /**
     * 「ゾーン５」テキストフィールドです。
     */
    private BaseTextField textFieldZone5 = null;

    /**
     * メッセージテキストフィールドです。
     */
    private BaseLabel textFieldMessage = null;

    /**
     * 「並べ替え」ボタンです。
     */
    private BaseButton buttonSort = null;

    /**
     * 「ファイル出力」ボタンです。
     */
    private BaseButton buttonFileOutput = null;

    /**
     * 「実行」ボタンです。
     */
    private BaseButton buttonExecution = null;

    /**
     * 「閉じる」ボタンです。
     */
    private BaseButton buttonClose = null;

    /**
     * 「実行」ボタン活性有無フラグです。
     */
    private boolean executionBtnEnabledUmFlg = false;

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
    private static final String LABEL_NAME_BILL = "LabelTokuBil";

    /**
     * 設備特異情報有りマークを表示するラベル名です。
     */
    private static final String LABEL_NAME_SOTI = "LabelTokuSoti";
    // v3_2-365 追加終了

    // ▽▽▽ フィールド(C/S間要求電文) ▽▽▽

    /**
     * 実行ボタン押下要求電文です。
     */
    private MACSAirconActButtonPushReqMsgBO actButtonPushReqMsgBO = null;

    /**
     * 画面終了要求電文です。
     */
    private MACSAirconRemoteCtrlScrEndReqMsgBO remoteCtrlScrEndReqMsgBO = null;

    /**
     * 運転状態取得常駐要求電文です。
     */
    private MACSAirconOpeStatGetStationReqMsgBO opeStatGetStationReqMsgBO = null;

    /**
     * 温度設定値取得常駐要求電文です。
     */
    private MACSAirconTemptSetupValGetStationReqMsgBO temptSetupValGetStationReqMsgBO = null;

    // △△△ フィールド(C/S間要求電文) △△△
    // ▽▽▽ フィールド(C/S間応答電文) ▽▽▽

    /**
     * 画面初期表示応答電文です。
     */
    private MACSAirconRemoteCtrlInitScrDispReplyMsgBO remoteCtrlInitScrDispReplyMsgBO = null;

    /**
     * 画面終了応答電文です。
     */
    private MACSAirconRemoteCtrlScrEndReplyMsgBO remoteCtrlScrEndReplyMsgBO = null;

    /**
     * ビル・設備関連情報です。
     */
    private IBillEquipRelInfo billEquipRelInfo = null;

    /**
     * 運転状態取得情報です。
     */
    private IOpeStatGetInfo opeStatGetInfo = null;

    /**
     * 温度設定値取得情報です。
     */
    private ITemptSetupValGetInfo temptSetupValGetInfo = null;

    /**
     * 遠隔制御開始応答パラメータです。
     */
    private IRemoteCtrlStartReplyParam remoteCtrlStartReplyParam = null;

    /**
     * 温度設定値情報です。
     */
    private TemptSetupManageGroup[] temptSetupManageGroup = null;

    /**
     * 遠隔制御項目情報です。
     */
    private SeigyoKomokuGroup[] seigyoKomokuGroup = null;

    /**
     * 運転状態項目情報です。
     */
    private OpeStatKomokuGroup[] opeStatKomokuGroup = null;

    /**
     * ＭＡＣＳ装置判定区分です。
     */
    private String macsSotiKbn = null;

    /**
     * MACS空調制御結果情報（運転状態）です。
     */
    private MACSAirconCtrlOpeStatRsltGroup[] macsAirconCtrlOpeRsltGroup;

    /**
     * MACS空調制御結果情報（温度設定値）です。
     */
    private MACSAirconCtrlOpeStatRsltGroup[] macsAirconCtrlTemptRsltGroup;

    // CWK2-0083 SP 追加開始
    /**
     * MACS空調制御結果情報（温度設定値）です。
     */
    private UnitSetupStatGroup[] unitSetupStatGroup;
    // CWK2-0083 SP 追加終了

    // △△△ フィールド(C/S間応答電文) △△△
    // ▽▽▽ フィールド(タイマー関連情報) ▽▽▽
    /**
     * 運転状態取得のタイマーです。
     */
    private Timer opeStatGetTimer = new Timer();

    /**
     * 運転状態取得のタイマータスクです。
     */
    private MACSAirconOpeStatGetTimerTask opeStatGetTimerTask = null;

    /**
     * 運転状態取得のタイマー間隔です。
     */
    private int opeStatGetTimeInt = 0;

    /**
     * 温度設定値取得のタイマーです。
     */
    private Timer temptSetupValGetTimer = new Timer();

    /**
     * 温度設定値取得のタイマータスクです。
     */
    private MACSAirconTemptSetupValGetTimerTask temptSetupValGetTimerTask = null;

    /**
     * 温度設定値取得のタイマー間隔です。
     */
    private int temptSetupValGetTimeInt = 0;

    /**
     * 遠隔制御設定情報マップ(取得常駐処理用)です。
     */
    private MACSAirconRemoteCtrlSetupInfoMap remoteCtrlSetupInfoGetStationMap = null;

    /**
     * 遠隔制御設定情報マップ(実行ボタン押下処理用)です。
     */
    private MACSAirconRemoteCtrlSetupInfoMap remoteCtrlSetupInfoActBtnPushMap = null;
    // IV-V1-2-1 削除開始
    ///**
    // * スクロールバーの位置情報です。
    // */
    //private int scrollBarValue = 0;
    // IV-V1-2-1 削除終了
    //CWK2-0011SP 追加開始
    /**
     * 要求数制限有無フラグです。
     */
    private boolean requestLimitFlg = false;
    //CWK2-0011SP 追加開始

    // CWK2-0168 SI4 追加開始
    /**
     * 前回取得日時です。
     */
    private Timestamp beforeGetTime = null;
    // CWK2-0168 SI4 追加終了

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
    // IV-V1-2-1 削除開始
    ///**
    // * 連絡・配信画面間パラメータです。
    // */
    //private ContactListCP contactListCP = null;
    // IV-V1-2-1 削除終了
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
    // IV-V1-2-1 削除開始
    ///**
    // * 周知連絡(他システム)画面間パラメータです。
    // */
    //private ComknowRgltInfoCP comknowRgltInfoCP = null;
    // IV-V1-2-1 削除終了
    /**
     * 運転状態画面表示フラグです。
     */
    private boolean opeStatInfoDispFlg = false;

    // △△△ フィールド(画面間パラメータ) △△△
    // ▽▽▽ フィールド(メッセージダイアログ) ▽▽▽
    /**
     * メッセージ表示ダイアログです。
     */
    private MACSAirconRemoteCtrlDialog messageDialog = null;

    /**
     * 表示ダイアログメッセージ格納リストです。
     */
    private List dispDialogMsgList = null;

    /**
     * 表示ダイアログ数です。
     */
    private int dispDialogCnt = 0;

    /**
     * ステータスバーに表示されているメッセージの設定処理区分です。
     */
    private int textFieldMessageKbn = 0;

    //CWK2-0042MA 追加開始
    /**
     * 時計情報格納リストです。
     */
    private List dispDialogTimeList = null;
    //CWK2-0042MA 追加終了

    // △△△ フィールド(メッセージダイアログ) △△△
    // ▽▽▽ フィールド(ソート関連情報) ▽▽▽

    /**
     * 並べ替え条件入力画面です。
     */
    private SortCondInputCL sortCondInputCL = null;

    /**
     * 所有者／並べ替え条件入力画面間の遷移パラメータ情報です。
     */
    private SortCondInputCP sortCondInputCP = null;

    /**
     * 「遠隔制御設定」テーブルの行グループを保持するリストです。
     */
    private LinkedList tableData = new LinkedList();

    // △△△ フィールド(ソート関連情報) △△△
    // ▽▽▽ フィールド(ボタン活性状態) ▽▽▽
    /**
     * 「並べ替え」ボタンの活性状態です。
     */
    private boolean sortBtnEnabledFlg = false;

    /**
     * 「ファイル出力」ボタンの活性状態です。
     */
    private boolean fileOutputBtnEnabledFlg = false;

    /**
     * 「実行」ボタンの活性状態です。
     */
    private boolean executionBtnEnabledFlg = false;

    /**
     * 「閉じる」ボタンの活性状態です。
     */
    private boolean closeBtnEnabledFlg = false;

    // △△△ フィールド(ボタン活性状態) △△△
    // ▽▽▽ フィールド(表示用フォーマット) ▽▽▽
    /**
     * 温度設定値表示用フォーマットです。
     */
    private OperationFormat temptDispFormat = new OperationFormat();

    /**
     * ゾーン表示用フォーマットです。
     */
    private OperationFormat zoneDispFormat = new OperationFormat(null, null, "0", true);


    // △△△ フィールド(表示用フォーマット) △△△

    /**
     * 画面ＩＤです。
     */
    private String gamenId = null;

    // CWK2-0083 SP 追加開始
    /**
     * 制御要求状態です。
     */
    private boolean  ctrlReqStat = false;
    // CWK2-0083 SP 追加終了

    // CWK2-0008MA 追加開始
    /**
     * 実行チェックエラー行のスクロールバー値です。
     */
    private int errorRowScrollVerValue = 0;

    /**
     * スピナーフォーマットのNGフラグです。
     */
    private boolean checkNGFlg = false;
    // CWK2-0008MA 追加終了

    //CWK2-0174PT2 追加開始
    /**
     * 実行ボタン押下フラグです。
     */
    private boolean executionBtnPushFlg = false;
    //CWK2-0174PT2 追加終了

    //IV-V1-2-1 追加開始
    /**
     * 「遠隔制御設定」ヘッダーテーブルペインです。
     */
    private JScrollPane sPaneHeader = null;

    /**
     * 「遠隔制御設定」テーブルペインです。
     */
    private JScrollPane sPane = null;
    //IV-V1-2-1 追加終了

    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MACSAirconRemoteCtrlCL() {

        //IV-V1-2-1 修正行
        //super(true, true, VIEW_WIDTH);
        super(true, true, VIEW_WIDTH + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT);
        this.setFunctionId(FUNCTION_ID);
        //IV-V1-2-1 修正行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, VIEW_WIDTH, VIEW_HEIGHT));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, VIEW_WIDTH + GraphicsUtil.WINDOW_MARGIN_LEFT
             + GraphicsUtil.WINDOW_MARGIN_RIGHT, VIEW_HEIGHT + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        this.gamenId = FUNCTION_ID + ClientUtil.getSequence();

        // 画目の初期処理
        this.initialize();
    }


    //--------------------------------------------------------------------------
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

        if (billNm == null) {
            billNm = "－";
        }
        if (sotNm1 == null) {
            sotNm1 = "－";
        }
        if (sotNm2 == null) {
            sotNm2 = "";
        }
        String strGoki = null;
        if (goki != NullValueConstants.INT_NULL) {
            strGoki = Integer.toString(goki);
        } else {
            strGoki = "-";
        }
        StringBuffer tilteMessage = new StringBuffer();
        tilteMessage.append(FUNCTION_NAME);
        tilteMessage.append(SPACE_ZEN);
        tilteMessage.append(StringUtil.rtrim(billNm));
        tilteMessage.append(SPACE_ZEN);
        tilteMessage.append(StringUtil.rtrim(sotNm1));
        if (!"".equals(sotNm2) && sotNm2 != null && !"null".equals(sotNm2)) {
            tilteMessage.append(SPACE_HAN);
            tilteMessage.append(StringUtil.rtrim(sotNm2));
        }
        tilteMessage.append(SPACE_HAN);
        tilteMessage.append(strGoki);
        this.setTitle(tilteMessage.toString());
    }


    /**
     * <p>[概 要] コンテントペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンテントペイン
     */
    private BasePanel getJContentPane() {

        if (jContentPane == null) {
            // コンテントペイン
            jContentPane = new BasePanel();
            jContentPane.setLayout(null);

            // ヘッダパネル
            jContentPane.add(getPanelHeader(), null);
            // ボディパネル１
            jContentPane.add(getPanelBody1(), null);
            //IV-V1-2-1 追加開始
            
            //テーブル用のスクロールペインを生成
            sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPane.setLocation(10,338);
            sPane.setSize(915,200);
            sPane.setViewport(new JViewport());
            sPane.setViewportView(getTableRemoteCtrlSetup());
            sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPane.setBorder(new LineBorder(Color.BLACK,0));
            sPane.setVisible(true);
            
            tableRemoteCtrlHeader = getTableRemoteCtrlHeader();
            tableRemoteCtrlHeader.setLocation(10,275);
  
            //ヘッダーテーブル用のスクロールペインを生成
            JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER,JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(10,275);
            sPaneHeader.setSize(915,63);
            sPaneHeader.setViewportView(tableRemoteCtrlHeader);
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK,0));
            sPaneHeader.setVisible(true);
            jContentPane.add(sPaneHeader,null);
            getTableRemoteCtrlSetup();
            jContentPane.add(sPane,null);
            //IV-V1-2-1 追加終了

            // 「遠隔制御設定」テーブル
            //IV-V1-2-1 削除行
            //jContentPane.add(getTableRemoteCtrlSetup(), null);
            // フッタパネル
            jContentPane.add(getPanelFooter(), null);

            // リサイズ設定
            ContentPaneComponentAdapter adapter = new ContentPaneComponentAdapter();
            // コンテントペインの高さ
            adapter.setViewHeight(VIEW_HEIGHT);
            // ヘッダ区画の高さ
            adapter.setHeaderHeight(275);
            // リサイズ区画の最低領域の高さ
            adapter.setMinimumResizeHeight(105);
            // リサイズコンポーネントを登録
            adapter.addResizeComponent(getTableRemoteCtrlSetup());
            // フッタ区画の高さを設定
            adapter.setFooterHeight(71);
            // フッターコンポーネントを登録
            adapter.addRelocationComponent(getPanelFooter());
            jContentPane.addComponentListener(adapter);
        }

        return jContentPane;
    }


    /**
     * <p>[概 要] ヘッダパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ヘッダパネル
     */
    private BasePanel getPanelHeader() {

        if (panelHeader == null) {
            // パネル
            panelHeader = new BasePanel();
            panelHeader.setLayout(null);
            panelHeader.setLocation(0, 0);
            panelHeader.setSize(VIEW_WIDTH, 45);

            // 「並べ替え」ボタン
            panelHeader.add(getButtonSort(), null);
            // 「ファイル出力」ボタン
            panelHeader.add(getButtonFileOutput(), null);
        }

        return panelHeader;
    }


    /**
     * <p>[概 要] ボディパネル１を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ボディパネル１
     */
    private BasePanel getPanelBody1() {

        if (panelBody1 == null) {
            // パネル
            panelBody1 = new BasePanel();
            panelBody1.setLayout(null);
            panelBody1.setLocation(0, 45);
            panelBody1.setSize(VIEW_WIDTH, 225);

            // 「ビル」パネル
            panelBody1.add(getPanelBil(), null);
            // 「設備」パネル
            panelBody1.add(getPanelEquip(), null);
            // 「遠隔制御対象装置」パネル
            panelBody1.add(getPanelRemoteCtrlTargetEquip(), null);
            // 「代表点温度」パネル
            panelBody1.add(getPanelTempt(), null);
        }

        return panelBody1;
    }


    //IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 「遠隔制御設定」ヘッダーテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] リサイズ対象のコンポーネントです。</p>
     * @return 「遠隔制御設定」テーブル
     */
    private BaseTable getTableRemoteCtrlHeader() {

        if (tableRemoteCtrlHeader == null) {
            // テーブルの作成
            BaseTableDataModel model = new BaseTableDataModel();

              int[] tableColumnWidth = {50, 145, 95, 120, 45, 90, 75, 90, 75, 85, 45};
              
              tableRemoteCtrlHeader = new BaseTable(model,tableColumnWidth);
              tableRemoteCtrlHeader.setLocation(10, 275);
              tableRemoteCtrlHeader.setSize(915, 63);
            // 最適化サイズ
              tableRemoteCtrlHeader.setPreferredSize(new Dimension(915, 63));

            BaseCellStyle[] cellStyle = new BaseCellStyle[8];
            
            // スタイル
            for(int styleNum = 0; styleNum <= 7; styleNum++) {
                cellStyle[styleNum] = new BaseCellStyle();
                MyBevelBorder cellBorder = null;
                switch(styleNum) {
                  case 0 : 
                      //上左右
                      cellBorder = new MyBevelBorder(BevelBorder.RAISED,
                          true, true, false, true);
                      cellStyle[styleNum].setHorizontalAlignment(SwingConstants.CENTER);
                      cellStyle[styleNum].setVerticalAlignment(SwingConstants.BOTTOM);
                      break;
                  case 1 : 
                      //左右
                      cellBorder = new MyBevelBorder(BevelBorder.RAISED,
                          false, true, false, true);
                      cellStyle[styleNum].setHorizontalAlignment(SwingConstants.CENTER);
                      cellStyle[styleNum].setVerticalAlignment(SwingConstants.CENTER);
                      break;
                  case 2 : 
                      //左右下
                      cellBorder = new MyBevelBorder(BevelBorder.RAISED,
                          false, true, true, true);
                      cellStyle[styleNum].setHorizontalAlignment(SwingConstants.CENTER);
                      cellStyle[styleNum].setVerticalAlignment(SwingConstants.TOP);
                      break;
                  case 3 : 
                      //上左下
                      cellBorder = new MyBevelBorder(BevelBorder.RAISED,
                          true, true, true, false);
                      cellStyle[styleNum].setHorizontalAlignment(SwingConstants.RIGHT);
                      cellStyle[styleNum].setVerticalAlignment(SwingConstants.CENTER);
                      break;
                  case 4 : 
                      //上右下
                      cellBorder = new MyBevelBorder(BevelBorder.RAISED,
                          true, false, true, true);
                      cellStyle[styleNum].setHorizontalAlignment(SwingConstants.LEFT);
                      cellStyle[styleNum].setVerticalAlignment(SwingConstants.CENTER);
                      break;
                  case 5 : 
                      //上下,左寄り
                      cellBorder = new MyBevelBorder(BevelBorder.RAISED,
                          true, false, true, false);
                      cellStyle[styleNum].setHorizontalAlignment(SwingConstants.LEFT);
                      cellStyle[styleNum].setVerticalAlignment(SwingConstants.CENTER);
                      break;
                  case 6 : 
                      //上下,右寄り
                      cellBorder = new MyBevelBorder(BevelBorder.RAISED,
                          true, false, true, false);
                      cellStyle[styleNum].setHorizontalAlignment(SwingConstants.RIGHT);
                      cellStyle[styleNum].setVerticalAlignment(SwingConstants.CENTER);
                      break;
                  case 7 : 
                    //上下左右
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED,
                        true, true, true, true);
                    cellStyle[styleNum].setHorizontalAlignment(SwingConstants.CENTER);
                    cellStyle[styleNum].setVerticalAlignment(SwingConstants.CENTER);
                    break;
                    
                }
                cellStyle[styleNum].setBorder(cellBorder);
                
            }

            // ヘッダ
            BaseTableRowGroup headerGroup = new BaseTableRowGroup(3);
            // １列目
            BaseTableRow row1 = new BaseTableRow(TABLE_COLUMN_SIZE);
            row1.setCellStyleAt(cellStyle[0], 0);
            row1.setCellStyleAt(cellStyle[0], 1);
            row1.setCellStyleAt(cellStyle[3], 2);
            row1.setValueAt("運転状態制御", 3);
            row1.setCellStyleAt(cellStyle[5], 3);
            row1.setCellStyleAt(cellStyle[4], 4);
            row1.setCellStyleAt(cellStyle[3], 5);
            row1.setCellStyleAt(cellStyle[6], 6);
            row1.setValueAt("温度設定値制御", 7);
            row1.setCellStyleAt(cellStyle[5], 7);
            row1.setCellStyleAt(cellStyle[5], 8);
            row1.setCellStyleAt(cellStyle[5], 9);
            row1.setCellStyleAt(cellStyle[4], 10);
            row1.setHeight(21);
            headerGroup.addTableRow(row1);
            // ２列目
            BaseTableRow row2 = new BaseTableRow(TABLE_COLUMN_SIZE);
            row2.setValueAt("ゾーン", 0);
            row2.setValueAt("ユニット", 1);

            row2.setCellStyleAt(cellStyle[1], 0);
            row2.setCellStyleAt(cellStyle[1], 1);
            row2.setValueAt("運転状態", 2);
            row2.setCellStyleAt(cellStyle[0], 2);
            row2.setValueAt("遠隔制御項目", 3);
            row2.setCellStyleAt(cellStyle[0], 3);
            row2.setValueAt("実行", 4);
            row2.setCellStyleAt(cellStyle[0], 4);
            row2.setValueAt("状態情報", 5);
            row2.setCellStyleAt(cellStyle[0], 5);
            row2.setValueAt("吸込", 6);
            row2.setCellStyleAt(cellStyle[3], 6);
            row2.setValueAt("温度", 7);
            row2.setCellStyleAt(cellStyle[4], 7);
            row2.setValueAt("吹出", 8);
            row2.setCellStyleAt(cellStyle[3], 8);
            row2.setValueAt("温度", 9);
            row2.setCellStyleAt(cellStyle[4], 9);
            row2.setValueAt("実行", 10);
            row2.setCellStyleAt(cellStyle[0], 10);
            row2.setHeight(21);
            headerGroup.addTableRow(row2);
            // ３列目
            BaseTableRow row3 = new BaseTableRow(TABLE_COLUMN_SIZE);

            row3.setCellStyleAt(cellStyle[2], 0);
            row3.setCellStyleAt(cellStyle[2], 1);
            row3.setCellStyleAt(cellStyle[2], 2);
            row3.setCellStyleAt(cellStyle[2], 3);
            row3.setValueAt("結果", 4);
            row3.setCellStyleAt(cellStyle[2], 4);
            row3.setCellStyleAt(cellStyle[2], 5);
            row3.setValueAt("設定値", 6);
            row3.setCellStyleAt(cellStyle[7], 6);
            row3.setValueAt("設定", 7);
            row3.setCellStyleAt(cellStyle[7], 7);
            row3.setValueAt("設定値", 8);
            row3.setCellStyleAt(cellStyle[7], 8);
            row3.setValueAt("設定", 9);
            row3.setCellStyleAt(cellStyle[7], 9);
            row3.setValueAt("結果", 10);
            row3.setCellStyleAt(cellStyle[2], 10);
            row3.setHeight(21);
            headerGroup.addTableRow(row3);

            // 列の幅
            tableRemoteCtrlHeader.setColumnHeader(headerGroup);


            tableRemoteCtrlHeader.setBackground(Color.LIGHT_GRAY);

        }

        return tableRemoteCtrlHeader;
    }
    //IV-V1-2-1 追加終了

    /**
     * <p>[概 要] 「遠隔制御設定」テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] リサイズ対象のコンポーネントです。</p>
     * @return 「遠隔制御設定」テーブル
     */
    private BaseTable getTableRemoteCtrlSetup() {

        // テーブルの列幅
        int[] tableColumnWidth = {50, 145, 95, 120, 45, 95, 75, 85, 75, 85, 45};
        BaseTableDataModel model = new BaseTableDataModel();

        if (tableRemoteCtrlSetup == null) {
            // テーブル
            tableRemoteCtrlSetup = new BaseTable(model, tableColumnWidth);
            //IV-V1-2-1 削除開始
            //tableRemoteCtrlSetup.setSelectionPolicy(JCTableEnum.SELECT_NONE);
            //tableRemoteCtrlSetup.setFrameBorderWidth(1);
            //IV-V1-2-1 削除終了
            //IV-V1-2-1 修正開始
            //tableRemoteCtrlSetup.setLocation(10, 275);
            tableRemoteCtrlSetup.setLocation(10, 338);
            //tableRemoteCtrlSetup.setSize(935, 299);
            tableRemoteCtrlSetup.setSize(915, 200);
            // 最適化サイズ
            //tableRemoteCtrlSetup.setPreferredSize(new Dimension(935, 299));
            tableRemoteCtrlSetup.setPreferredSize(new Dimension(915, 200));
            //IV-V1-2-1 修正終了

            // スタイル
            BaseCellStyle cellStyle = new BaseCellStyle();
            cellStyle.setHorizontalAlignment(JLabel.CENTER);
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            cellStyle.setEditable(false);
            //IV-V1-2-1 削除開始
//            // ヘッダ
//            BaseTableRowGroup headerGroup = new BaseTableRowGroup(3);
//            // １列目
//            BaseTableRow row1 = new BaseTableRow(TABLE_COLUMN_SIZE);
//            row1.setValueAt("ゾーン", 0);
//            row1.setCellStyleAt(cellStyle, 0);
//            row1.setValueAt("ユニット", 1);
//            row1.setCellStyleAt(cellStyle, 1);
//            row1.setValueAt("運転状態制御", 2);
//            row1.setCellStyleAt(cellStyle, 2);
//            row1.setValueAt("温度設定値制御", 5);
//            row1.setCellStyleAt(cellStyle, 5);
//            row1.setHeight(21);
//            headerGroup.addTableRow(row1);
//            // ２列目
//            BaseTableRow row2 = new BaseTableRow(TABLE_COLUMN_SIZE);
//            row2.setValueAt("運転状態", 2);
//            row2.setCellStyleAt(cellStyle, 2);
//            row2.setValueAt("遠隔制御項目", 3);
//            row2.setCellStyleAt(cellStyle, 3);
//            row2.setValueAt("実行" + "\n" + "結果", 4);
//            row2.setCellStyleAt(cellStyle, 4);
//            row2.setValueAt("状態情報", 5);
//            row2.setCellStyleAt(cellStyle, 5);
//            row2.setValueAt("吸込温度", 6);
//            row2.setCellStyleAt(cellStyle, 6);
//            row2.setValueAt("吹出温度", 8);
//            row2.setCellStyleAt(cellStyle, 8);
//            row2.setValueAt("実行" + "\n" + "結果", 10);
//            row2.setCellStyleAt(cellStyle, 10);
//            row2.setHeight(21);
//            headerGroup.addTableRow(row2);
//            // ３列目
//            BaseTableRow row3 = new BaseTableRow(TABLE_COLUMN_SIZE);
//            row3.setValueAt("設定値", 6);
//            row3.setCellStyleAt(cellStyle, 6);
//            row3.setValueAt("設定", 7);
//            row3.setCellStyleAt(cellStyle, 7);
//            row3.setValueAt("設定値", 8);
//            row3.setCellStyleAt(cellStyle, 8);
//            row3.setValueAt("設定", 9);
//            row3.setCellStyleAt(cellStyle, 9);
//            row3.setHeight(21);
//            headerGroup.addTableRow(row3);
//
//            // 列の幅
//            tableRemoteCtrlSetup.setColumnHeader(headerGroup, tableColumnWidth);
//
//            // ヘッダ項目のスパン
//            spanndRemoteCtrlTableHeader();
              //IV-V1-2-1 削除終了
              //IV-V1-2-1 追加行
              tableRemoteCtrlSetup.setOpaque(false);

        }

        return tableRemoteCtrlSetup;
    }

    /**
     * <p>[概 要] 「遠隔制御設定」テーブルヘッダーのスパンを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void spanndRemoteCtrlTableHeader() {

        //IV-V1-2-1 削除開始
        // 「ゾーン」
        //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(0, 0, 2, 0));
        // 「ユニット」
        //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(0, 1, 2, 1));
        // 「運転状態制御」
        //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(0, 2, 0, 4));
        // 「温度設定値制御」
        //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(0, 5, 0, 10));
        // 「運転状態」
        //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(1, 2, 2, 2));
        // 「遠隔制御項目」
        //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(1, 3, 2, 3));
        // 「実行結果」
        //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(1, 4, 2, 4));
        // 「状態情報」
        //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(1, 5, 2, 5));
        // 「吸込温度」
        //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(1, 6, 1, 7));
        // 「吹出温度」
        //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(1, 8, 1, 9));
        // 「実行結果」
        //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(1, 10, 2, 10));
        //IV-V1-2-1 削除終了
    }


    /**
     * <p>[概 要] フッタパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フッタパネル
     */
    private BasePanel getPanelFooter() {

        if (panelFooter == null) {
            // パネル
            panelFooter = new BasePanel();
            panelFooter.setLayout(null);
            panelFooter.setLocation(0, 579);
            panelFooter.setSize(VIEW_WIDTH, 71);

            // 「実行」ボタン
            panelFooter.add(getButtonExecution(), null);
            // 「閉じる」ボタン
            panelFooter.add(getButtonClose(), null);
            // 「メッセージ」テキストフィールド
            panelFooter.add(getTextFieldMessage(), null);
        }

        return panelFooter;
    }


    /**
     * <p>[概 要] 「ビル」パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「ビル」パネル
     */
    private BasePanel getPanelBil() {

        if (panelBil == null) {
            // パネル
            panelBil = new BasePanel();
            panelBil.setLayout(null);
            panelBil.setLocation(10, 0);
            // v3_2-365 変更行
            //panelBil.setSize(735, 50);
            panelBil.setSize(770, 50);

            // タイトルボーダー
            BaseTitledBorder titledBorderBil = new BaseTitledBorder("ビル");
            panelBil.setBorder(titledBorderBil);

            // 「エリア」ラベル
            panelBil.add(getLabelArea(), null);
            // 「エリア」テキストフィールド
            panelBil.add(getTextFieldArea(), null);

            // 「県域」ラベル
            panelBil.add(getLabelPreRegi(), null);
            // 「県域」テキストフィールド
            panelBil.add(getTextFieldPreRegi(), null);

            // 「サービスセンタ」ラベル
            panelBil.add(getLabelServiceCenter(), null);
            // 「サービスセンタ」テキストフィールド
            panelBil.add(getTextFieldServiceCenter(), null);

            // 「ビル」ラベル
            panelBil.add(getLabelBil(), null);
            // 「ビル」テキストフィールド
            panelBil.add(getTextFieldBil(), null);

            // v3_2-365 追加開始
            // ビル特異情報有りマーク表示ラベル
            panelBil.add(getLabelBillTokui(), null);
            // v3_2-365 追加終了
        }

        return panelBil;
    }


    /**
     * <p>[概 要] 「設備」パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「設備」パネル
     */
    private BasePanel getPanelEquip() {

        if (panelEquip == null) {
            // パネル
            panelEquip = new BasePanel();
            panelEquip.setLayout(null);
            panelEquip.setLocation(10, 55);
            // v3_2-365 変更行
            //panelEquip.setSize(880, 80);
            panelEquip.setSize(905, 80);

            // タイトルボーダー
            BaseTitledBorder titledBorderEquip = new BaseTitledBorder("設備");
            panelEquip.setBorder(titledBorderEquip);

            // 「設備群」ラベル
            panelEquip.add(getLabelEquipGroup(), null);
            // 「設備群」テキストフィールド
            panelEquip.add(getTextFieldEquipGroup(), null);

            // 「フロア」ラベル
            panelEquip.add(getLabelFloor(), null);
            // 「フロア」テキストフィールド
            panelEquip.add(getTextFieldFloor(), null);

            // 「資産管理会社」ラベル
            panelEquip.add(getLabelPortManageComp(), null);
            // 「資産管理会社」テキストフィールド
            panelEquip.add(getTextFieldPortManageComp(), null);

            // 「設備・号器」ラベル
            panelEquip.add(getLabelGouki(), null);
            // 「設備・号器」テキストフィールド
            panelEquip.add(getTextFieldGouki(), null);

            // 「資産管理事務所」ラベル
            panelEquip.add(getLabelPortManageOffice(), null);
            // 「資産管理事務所」テキストフィールド
            panelEquip.add(getTextFieldPortManageOffice(), null);

            // v3_2-365 追加開始
            // 設備特異情報有りマーク表示ラベル
            panelEquip.add(getLabelSotiTokui(), null);
            // v3_2-365 追加終了
        }

        return panelEquip;
    }


    /**
     * <p>[概 要] 「遠隔制御対象装置」パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「代表点温度」ラベル
     */
    private BasePanel getPanelRemoteCtrlTargetEquip() {

        if (panelRemoteCtrlTargetEquip == null) {
            // パネル
            panelRemoteCtrlTargetEquip = new BasePanel();
            panelRemoteCtrlTargetEquip.setLayout(null);
            panelRemoteCtrlTargetEquip.setLocation(10, 145);
            panelRemoteCtrlTargetEquip.setSize(510, 30);

            // 「採取時刻」ラベル
            panelRemoteCtrlTargetEquip.add(getLabelExtrTime(), null);
            // 「採取時刻」ラベル
            panelRemoteCtrlTargetEquip.add(getTextFieldExtrTime(), null);

            // 「ビル状態」ラベル
            panelRemoteCtrlTargetEquip.add(getLabelBilStat(), null);
            // 「ビル状態１」テキストフィールド
            panelRemoteCtrlTargetEquip.add(getLabelBilStat1(), null);
            // 「ビル状態２」テキストフィールド
            panelRemoteCtrlTargetEquip.add(getLabelBilStat2(), null);
        }

        return panelRemoteCtrlTargetEquip;
    }


    /**
     * <p>[概 要] 「代表点温度」パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「代表点温度」ラベル
     */
    private BasePanel getPanelTempt() {

        if (panelTempt == null) {
            // パネル
            panelTempt = new BasePanel();
            panelTempt.setLayout(null);
            panelTempt.setLocation(10, 175);
            panelTempt.setSize(735, 50);

            // タイトルボーダー
            BaseTitledBorder titledBorderTempt = new BaseTitledBorder("代表点温度");
            panelTempt.setBorder(titledBorderTempt);

            // 「ゾーン１」ラベル
            panelTempt.add(getLabelZone1(), null);
            // 「ゾーン１」テキストフィールド
            panelTempt.add(getTextFieldZone1(), null);

            // 「ゾーン１」ラベル
            panelTempt.add(getLabelZone2(), null);
            // 「ゾーン１」テキストフィールド
            panelTempt.add(getTextFieldZone2(), null);

            // 「ゾーン１」ラベル
            panelTempt.add(getLabelZone3(), null);
            // 「ゾーン１」テキストフィールド
            panelTempt.add(getTextFieldZone3(), null);

            // 「ゾーン１」ラベル
            panelTempt.add(getLabelZone4(), null);
            // 「ゾーン１」テキストフィールド
            panelTempt.add(getTextFieldZone4(), null);

            // 「ゾーン１」ラベル
            panelTempt.add(getLabelZone5(), null);
            // 「ゾーン１」テキストフィールド
            panelTempt.add(getTextFieldZone5(), null);
        }

        return panelTempt;
    }


    /**
     * <p>[概 要] 「エリア」ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「エリア」ラベル
     */
    private BaseLabel getLabelArea() {

        if (labelArea == null) {
            // ラベル
            labelArea = new BaseLabel("エリア：");
            labelArea.setLocation(10, 15);
        }

        return labelArea;
    }


    /**
     * <p>[概 要] 「県域」ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「県域」ラベル
     */
    private BaseLabel getLabelPreRegi() {

        if (labelPreRegi == null) {
            // ラベル
            labelPreRegi = new BaseLabel("県域：");
            labelPreRegi.setLocation(150, 15);
        }

        return labelPreRegi;
    }


    /**
     * <p>[概 要] 「サービスセンタ」ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「サービスセンタ」ラベル
     */
    private BaseLabel getLabelServiceCenter() {

        if (labelServiceCenter == null) {
            // ラベル
            labelServiceCenter = new BaseLabel("サービスセンタ：");
            labelServiceCenter.setLocation(275, 15);
        }

        return labelServiceCenter;
    }


    /**
     * <p>[概 要] 「ビル」ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「ビル」ラベル
     */
    private BaseLabel getLabelBil() {

        if (labelBil == null) {
            // ラベル
            labelBil = new BaseLabel("ビル：");
            labelBil.setLocation(520, 15);
        }

        return labelBil;
    }


    /**
     * <p>[概 要] 「設備郡」ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「設備郡」ラベル
     */
    private BaseLabel getLabelEquipGroup() {

        if (labelEquipGroup == null) {
            // ラベル
            labelEquipGroup = new BaseLabel("設備群：");
            labelEquipGroup.setLocation(10, 15);
        }

        return labelEquipGroup;
    }


    /**
     * <p>[概 要] 「フロア」ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「フロア」ラベル
     */
    private BaseLabel getLabelFloor() {

        if (labelFloor == null) {
            // ラベル
            labelFloor = new BaseLabel("フロア：");
            labelFloor.setLocation(380, 15);
        }

        return labelFloor;
    }


    /**
     * <p>[概 要] 「資産管理会社」ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「資産管理会社」ラベル
     */
    private BaseLabel getLabelPortManageComp() {

        if (labelPortManageComp == null) {
            // ラベル
            labelPortManageComp = new BaseLabel("資産管理会社：");
            // v3_2-365 変更行
            //labelPortManageComp.setLocation(525, 15);
            labelPortManageComp.setLocation(550, 15);
        }

        return labelPortManageComp;
    }


    /**
     * <p>[概 要] 「設備・号器」ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「設備・号器」ラベル
     */
    private BaseLabel getLabelGouki() {

        if (labelGouki == null) {
            // ラベル
            labelGouki = new BaseLabel("設備・号器：");
            labelGouki.setLocation(10, 45);
        }

        return labelGouki;
    }


    /**
     * <p>[概 要] 「資産管理事務所」ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「資産管理事務所」ラベル
     */
    private BaseLabel getLabelPortManageOffice() {

        if (labelPortManageOffice == null) {
            // ラベル
            labelPortManageOffice = new BaseLabel("資産管理事業所：");
            // v3_2-365 変更行
            //labelPortManageOffice.setLocation(513, 45);
            labelPortManageOffice.setLocation(538, 45);
        }

        return labelPortManageOffice;
    }


    /**
     * <p>[概 要] 「採取時刻」ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「採取時刻」ラベル
     */
    private BaseLabel getLabelExtrTime() {

        if (labelExtrTime == null) {
            // ラベル
            labelExtrTime = new BaseLabel("遠隔制御対象装置 採取時刻：");
            labelExtrTime.setLocation(10, 5);
            labelExtrTime.setSize(175, 25);
        }

        return labelExtrTime;
    }


    /**
     * <p>[概 要] 「ビル状態」ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「ビル状態」ラベル
     */
    private BaseLabel getLabelBilStat() {

        if (labelBilStat == null) {
            // ラベル
            labelBilStat = new BaseLabel("ビル状態：");
            labelBilStat.setLocation(235, 5);
        }

        return labelBilStat;
    }


    /**
     * <p>[概 要] 「ゾーン１」ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「ゾーン１」ラベル
     */
    private BaseLabel getLabelZone1() {

        if (labelZone1 == null) {
            // ラベル
            labelZone1 = new BaseLabel("ゾーン１：");
            labelZone1.setLocation(10, 15);
        }

        return labelZone1;
    }


    /**
     * <p>[概 要] 「ゾーン２」ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「ゾーン２」ラベル
     */
    private BaseLabel getLabelZone2() {

        if (labelZone2 == null) {
            // ラベル
            labelZone2 = new BaseLabel("ゾーン２：");
            labelZone2.setLocation(155, 15);
        }

        return labelZone2;
    }


    /**
     * <p>[概 要] 「ゾーン３」ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「ゾーン３」ラベル
     */
    private BaseLabel getLabelZone3() {

        if (labelZone3 == null) {
            // ラベル
            labelZone3 = new BaseLabel("ゾーン３：");
            labelZone3.setLocation(300, 15);
        }

        return labelZone3;
    }


    /**
     * <p>[概 要] 「ゾーン４」ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「ゾーン４」ラベル
     */
    private BaseLabel getLabelZone4() {

        if (labelZone4 == null) {
            // ラベル
            labelZone4 = new BaseLabel("ゾーン４：");
            labelZone4.setLocation(445, 15);
        }

        return labelZone4;
    }


    /**
     * <p>[概 要] 「ゾーン５」ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「ゾーン５」ラベル
     */
    private BaseLabel getLabelZone5() {

        if (labelZone5 == null) {
            // ラベル
            labelZone5 = new BaseLabel("ゾーン５：");
            labelZone5.setLocation(590, 15);
        }

        return labelZone5;
    }


    /**
     * <p>[概 要] 「エリア」テキストフィールドを返します。</p>
     * <p>[詳 細] １０バイト、全角、入力不可です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「エリア」テキストフィールド
     */
    private BaseTextField getTextFieldArea() {

        if (textFieldArea == null) {
            // テキストフィールド
            textFieldArea = new BaseTextField();
            textFieldArea.setLocation(65, 15);
            textFieldArea.setSize(70, 25);
            // 入力可能バイト数（１０バイト、全角）
            textFieldArea.setLimitLen(10, false);
            // 入力状態(入力不可)
            textFieldArea.setEditable(false);
        }

        return textFieldArea;
    }


    /**
     * <p>[概 要] 「県域」テキストフィールドを返します。</p>
     * <p>[詳 細] １０バイト、全角、入力不可です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「県域」テキストフィールド
     */
    private BaseTextField getTextFieldPreRegi() {

        if (textFieldPreRegi == null) {
            // テキストフィールド
            textFieldPreRegi = new BaseTextField();
            textFieldPreRegi.setLocation(190, 15);
            textFieldPreRegi.setSize(70, 25);
            // 入力可能バイト数（１０バイト、全角）
            textFieldPreRegi.setLimitLen(10, false);
            // 入力状態(入力不可)
            textFieldPreRegi.setEditable(false);
        }

        return textFieldPreRegi;
    }


    /**
     * <p>[概 要] 「サービスセンタ」テキストフィールドを返します。</p>
     * <p>[詳 細] ２０バイト、全角、入力不可です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「サービスセンタ」テキストフィールド
     */
    private BaseTextField getTextFieldServiceCenter() {

        if (textFieldServiceCenter == null) {
            // テキストフィールド
            textFieldServiceCenter = new BaseTextField();
            textFieldServiceCenter.setLocation(380, 15);
            textFieldServiceCenter.setSize(130, 25);
            // 入力可能バイト数（２０バイト、全角）
            textFieldServiceCenter.setLimitLen(20, false);
            // 入力状態(入力不可)
            textFieldServiceCenter.setEditable(false);
        }

        return textFieldServiceCenter;
    }


    /**
     * <p>[概 要] 「ビル」テキストフィールドを返します。</p>
     * <p>[詳 細] ２６バイト、全角、入力不可です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「ビル」テキストフィールド
     */
    private BaseTextField getTextFieldBil() {

        if (textFieldBil == null) {
            // テキストフィールド
            textFieldBil = new BaseTextField();
            textFieldBil.setLocation(560, 15);
            textFieldBil.setSize(165, 25);
            // 入力可能バイト数（２６バイト、全角）
            textFieldBil.setLimitLen(26, false);
            // 入力状態(入力不可)
            textFieldBil.setEditable(false);
        }

        return textFieldBil;
    }


    /**
     * <p>[概 要] 「設備郡」テキストフィールドを返します。</p>
     * <p>[詳 細] ４８バイト、全角、入力不可です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「設備郡」テキストフィールド
     */
    private BaseTextField getTextFieldEquipGroup() {

        if (textFieldEquipGroup == null) {
            // テキストフィールド
            textFieldEquipGroup = new BaseTextField();
            textFieldEquipGroup.setLocation(65, 15);
            textFieldEquipGroup.setSize(300, 25);
            // 入力可能バイト数（４８バイト、全角）
            textFieldEquipGroup.setLimitLen(48, false);
            // 入力状態(入力不可)
            textFieldEquipGroup.setEditable(false);
        }

        return textFieldEquipGroup;
    }


    /**
     * <p>[概 要] 「フロア」テキストフィールドを返します。</p>
     * <p>[詳 細] １０バイト、全角、入力不可です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「フロア」テキストフィールド
     */
    private BaseTextField getTextFieldFloor() {

        if (textFieldFloor == null) {
            // テキストフィールド
            textFieldFloor = new BaseTextField();
            textFieldFloor.setLocation(435, 15);
            textFieldFloor.setSize(70, 25);
            // 入力可能バイト数（１０バイト、全角）
            textFieldFloor.setLimitLen(10, false);
            // 入力状態(入力不可)
            textFieldFloor.setEditable(false);
        }

        return textFieldFloor;
    }


    /**
     * <p>[概 要] 「資産管理会社」テキストフィールドを返します。</p>
     * <p>[詳 細] ４０バイト、全角、入力不可です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「資産管理会社」テキストフィールド
     */
    private BaseTextField getTextFieldPortManageComp() {

        if (textFieldPortManageComp == null) {
            // テキストフィールド
            textFieldPortManageComp = new BaseTextField();
            // v3_2-365 変更行
            //textFieldPortManageComp.setLocation(620, 15);
            textFieldPortManageComp.setLocation(645, 15);
            textFieldPortManageComp.setSize(250, 25);
            // 入力可能バイト数（４０バイト、全角）
            textFieldPortManageComp.setLimitLen(40, false);
            // 入力状態(入力不可)
            textFieldPortManageComp.setEditable(false);
        }

        return textFieldPortManageComp;
    }


    /**
     * <p>[概 要] 「設備・号器」テキストフィールドを返します。</p>
     * <p>[詳 細] ６６バイト、全角、入力不可です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「設備・号器」テキストフィールド
     */
    private BaseTextField getTextFieldGouki() {

        if (textFieldGouki == null) {
            // テキストフィールド
            textFieldGouki = new BaseTextField();
            textFieldGouki.setLocation(90, 45);
            textFieldGouki.setSize(405, 25);
            // 入力可能バイト数（６６バイト、全角）
            textFieldGouki.setLimitLen(66, false);
            // 入力状態(入力不可)
            textFieldGouki.setEditable(false);
        }

        return textFieldGouki;
    }


    /**
     * <p>[概 要] 「資産管理事務所」テキストフィールドを返します。</p>
     * <p>[詳 細] ４０バイト、全角、入力不可です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「資産管理事務所」テキストフィールド
     */
    private BaseTextField getTextFieldPortManageOffice() {

        if (textFieldPortManageOffice == null) {
            // テキストフィールド
            textFieldPortManageOffice = new BaseTextField();
            // v3_2-365 変更行
            //textFieldPortManageOffice.setLocation(620, 45);
            textFieldPortManageOffice.setLocation(645, 45);
            textFieldPortManageOffice.setSize(250, 25);
            // 入力可能バイト数（４０バイト、全角）
            textFieldPortManageOffice.setLimitLen(40, false);
            // 入力状態(入力不可)
            textFieldPortManageOffice.setEditable(false);
        }

        return textFieldPortManageOffice;
    }


    /**
     * <p>[概 要] 「採取時刻」テキストフィールドを返します。</p>
     * <p>[詳 細] ５バイト、半角英数字、入力不可です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「採取時刻」テキストフィールド
     */
    private BaseTextField getTextFieldExtrTime() {

        if (textFieldExtrTime == null) {
            // テキストフィールド
            textFieldExtrTime = new BaseTextField();
            textFieldExtrTime.setLocation(180, 5);
            textFieldExtrTime.setSize(40, 25);
            // 入力可能バイト数（５バイト、半角英数字(記号含む)）
            textFieldExtrTime.setLimitLen(5, false);
            // 入力状態(入力不可)
            textFieldExtrTime.setEditable(false);
        }

        return textFieldExtrTime;
    }


    /**
     * <p>[概 要] 「ビル状態１」ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「ビル状態１」ラベル
     */
    private BaseLabel getLabelBilStat1() {

        if (labelBilStat1 == null) {
            labelBilStat1 = new BaseLabel();
            labelBilStat1.setLocation(300, 5);
            labelBilStat1.setSize(95, 25);
            labelBilStat1.setOpaque(true);
            labelBilStat1.setFont(FontFactory.getDefaultBoldFont());
            labelBilStat1.setHorizontalAlignment(SwingConstants.CENTER);
            labelBilStat1.setBorder(new BevelBorder(BevelBorder.LOWERED));
            labelBilStat1.setText("入局中");

            // 背景色設定
            labelBilStat1.setBackground(ScreenColorConstants.BACK_INTO_WORK_OFF);
            // 文字色設定
            labelBilStat1.setForeground(ScreenColorConstants.CHAR_INTO_WORK_OFF);
        }

        return labelBilStat1;
    }


    /**
     * <p>[概 要] 「ビル状態２」ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「ビル状態２」ラベル
     */
    private BaseLabel getLabelBilStat2() {

        if (labelBilStat2 == null) {
            labelBilStat2 = new BaseLabel();
            labelBilStat2.setLocation(400, 5);
            labelBilStat2.setSize(95, 25);
            labelBilStat2.setOpaque(true);
            labelBilStat2.setFont(FontFactory.getDefaultBoldFont());
            labelBilStat2.setHorizontalAlignment(SwingConstants.CENTER);
            labelBilStat2.setBorder(new BevelBorder(BevelBorder.LOWERED));
            labelBilStat2.setText("警報マスク中");

            // 背景色設定
            labelBilStat2.setBackground(ScreenColorConstants.BACK_ALARM_MASK_OFF);
            // 文字色設定
            labelBilStat2.setForeground(ScreenColorConstants.CHAR_ALARM_MASK_OFF);
        }

        return labelBilStat2;
    }


    /**
     * <p>[概 要] 「ゾーン１」テキストフィールドを返します。</p>
     * <p>[詳 細] １２バイト、全角、入力不可です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「ゾーン１」テキストフィールド
     */
    private BaseTextField getTextFieldZone1() {

        if (textFieldZone1 == null) {
            // テキストフィールド
            textFieldZone1 = new BaseTextField();
            textFieldZone1.setLocation(75, 15);
            textFieldZone1.setSize(70, 25);
            // 入力可能バイト数（１２バイト、全角）
            textFieldZone1.setLimitLen(12, false);
            // 入力状態(入力不可)
            textFieldZone1.setEditable(false);
        }

        return textFieldZone1;
    }


    /**
     * <p>[概 要] 「ゾーン２」テキストフィールドを返します。</p>
     * <p>[詳 細] １２バイト、全角、入力不可です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「ゾーン２」テキストフィールド
     */
    private BaseTextField getTextFieldZone2() {

        if (textFieldZone2 == null) {
            // テキストフィールド
            textFieldZone2 = new BaseTextField();
            textFieldZone2.setLocation(220, 15);
            textFieldZone2.setSize(70, 25);
            // 入力可能バイト数（１２バイト、全角）
            textFieldZone2.setLimitLen(12, false);
            // 入力状態(入力不可)
            textFieldZone2.setEditable(false);
        }

        return textFieldZone2;
    }


    /**
     * <p>[概 要] 「ゾーン３」テキストフィールドを返します。</p>
     * <p>[詳 細] １２バイト、全角、入力不可です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「ゾーン３」テキストフィールド
     */
    private BaseTextField getTextFieldZone3() {

        if (textFieldZone3 == null) {
            // テキストフィールド
            textFieldZone3 = new BaseTextField();
            textFieldZone3.setLocation(365, 15);
            textFieldZone3.setSize(70, 25);
            // 入力可能バイト数（１２バイト、全角）
            textFieldZone3.setLimitLen(12, false);
            // 入力状態(入力不可)
            textFieldZone3.setEditable(false);
        }

        return textFieldZone3;
    }


    /**
     * <p>[概 要] 「ゾーン４」テキストフィールドを返します。</p>
     * <p>[詳 細] １２バイト、全角、入力不可です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「ゾーン４」テキストフィールド
     */
    private BaseTextField getTextFieldZone4() {

        if (textFieldZone4 == null) {
            // テキストフィールド
            textFieldZone4 = new BaseTextField();
            textFieldZone4.setLocation(510, 15);
            textFieldZone4.setSize(70, 25);
            // 入力可能バイト数（１２バイト、全角）
            textFieldZone4.setLimitLen(12, false);
            // 入力状態(入力不可)
            textFieldZone4.setEditable(false);
        }

        return textFieldZone4;
    }


    /**
     * <p>[概 要] 「ゾーン５」テキストフィールドを返します。</p>
     * <p>[詳 細] １２バイト、全角、入力不可です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「ゾーン５」テキストフィールド
     */
    private BaseTextField getTextFieldZone5() {

        if (textFieldZone5 == null) {
            // テキストフィールド
            textFieldZone5 = new BaseTextField();
            textFieldZone5.setLocation(655, 15);
            textFieldZone5.setSize(70, 25);
            // 入力可能バイト数（１２バイト、全角）
            textFieldZone5.setLimitLen(12, false);
            // 入力状態(入力不可)
            textFieldZone5.setEditable(false);
        }

        return textFieldZone5;
    }


    /**
     * <p>[概 要] 「メッセージ」テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextField 「メッセージ」テキストフィールド
     */
    private BaseLabel getTextFieldMessage() {

        if (textFieldMessage == null) {
            textFieldMessage = new BaseLabel();
            textFieldMessage.setLocation(5, 35);
            textFieldMessage.setSize(940, 25);
            textFieldMessage.setText("");
            textFieldMessage.setBorder(BorderFactory.createBevelBorder(BevelBorder.LOWERED));
        }
        return textFieldMessage;
    }


    /**
     * <p>[概 要] 「並べ替え」ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「並べ替え」ボタン
     */
    private BaseButton getButtonSort() {

        if (buttonSort == null) {
            // ボタン
            buttonSort = new BaseButton("並べ替え");
            buttonSort.setLocation(10, 10);
            buttonSort.setEnabled(false);

            // リスナ
            buttonSort.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    sortButtonEvent();
                }
            });
        }

        return buttonSort;
    }


    /**
     * <p>[概 要] 「ファイル出力」ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「ファイル出力」ボタン
     */
    private BaseButton getButtonFileOutput() {

        if (buttonFileOutput == null) {
            // ボタン
            buttonFileOutput = new BaseButton("ファイル出力");
            buttonFileOutput.setLocation(130, 10);
            buttonFileOutput.setEnabled(false);

            // リスナ
            buttonFileOutput.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    fileOutputButtonEvent();
                }
            });
        }

        return buttonFileOutput;
    }


    /**
     * <p>[概 要] 「実行」ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「実行」ボタン
     */
    private BaseButton getButtonExecution() {

        if (buttonExecution == null) {
            // ボタン
            buttonExecution = new BaseButton("実行");
            buttonExecution.setLocation(5, 5);
            buttonExecution.setEnabled(false);

            // リスナ
            buttonExecution.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    executionButtonEvent(false);
                }
            });
        }

        return buttonExecution;
    }


    /**
     * <p>[概 要] 「閉じる」ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「閉じる」ボタン
     */
    private BaseButton getButtonClose() {

        if (buttonClose == null) {
            // ボタン
            buttonClose = new BaseButton("閉じる");
            buttonClose.setLocation(835, 5);
            buttonClose.setEnabled(false);

            // 規定アダプターの追加
            buttonClose.addActionListener(new CloseButtonActionAdapter(this));
        }

        return buttonClose;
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
            labelBillTokui.setLocation(732, 15);
            labelBillTokui.setName(LABEL_NAME_BILL);

            // ツールチップを設定すると、マウスアダプタが削除されてしまうようなので
            // ラベルに対しマウスアダプタを登録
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
            labelSotiTokui.setLocation(505, 45);
            labelSotiTokui.setName(LABEL_NAME_SOTI);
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
     * <p>[概 要] 並べ替えボタン押下処理です。</p>
     * <p>[詳 細] 画面表示内容（スプレッドシート部分）の並べ替えを行います。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void sortButtonEvent() {

        if (MHH.isDebug()) {
            MHH.debug("「ＭＡＣＳ空調遠隔制御画面」並べ替えボタン押下処理");
        }

        // 並べ替え条件入力画面を生成
        sortCondInputCL = new SortCondInputCL(this, LIST_ITEM_VALUE);
        // 並べ替え条件入力画面を表示
        sortCondInputCL.displaySortCondInput();
    }


    /**
     * <p>[概 要] 遠隔制御設定情報並び替え処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void sortRemoteCtrlSetupInfo() {

        // テーブルデータの取得
        Object[] group = tableData.toArray();
        // ソートの条件を生成
        Comparator comparator = new TableComparator();
        // 条件でソートを実行
        Arrays.sort(group, comparator);
        // テーブルのスパンマージをクリア
        //IV-V1-2-1 削除行
        //tableRemoteCtrlSetup.clearSpannedRanges();

        // テーブルのデータを削除
        tableRemoteCtrlSetup.removeAllData();
        tableData.clear();

        ArrayList dspJyotaiList = new ArrayList();
        dspJyotaiList.add("遠方");
        dspJyotaiList.add("手元");

        int length = group.length;
        // 情報の再追加
        for (int i = 0; i < length; i++) {
            tableRemoteCtrlSetup.addTableRowGroup((MACSAirconRemoteCtrlTableRowGroup) group[i]);
            tableData.add(group[i]);
        }

        // テーブルヘッダー部のスパンマージを設定
        //IV-V1-2-1 削除行
        //spanndRemoteCtrlTableHeader();

        // テーブルデータ部のスパンマージを設定
        final int untenJyotaiColumn = 2; // 運転状態表示カラム
        final int jyotaiColumn = 5; // 状態情報表示カラム
        for (int i = 0; i < length; i++) {
            //IV-V1-2-1 削除開始
            //int tableDataFirstRow = i * 2 + 3;
            //int tableDataSecondRow = i * 2 + 4;
            //IV-V1-2-1 削除終了
            MACSAirconRemoteCtrlTableRowGroup tableRowGroup = (MACSAirconRemoteCtrlTableRowGroup) group[i];
            IBaseTableRow tableRow = tableRowGroup.getTableRow(0);
            String errorMessage = MessageHandlerUtil.getMessage(MACSAirconRemoteCtrlDialog.NODATA_INFOMATION);
            String opeMessage = MessageHandlerUtil.getMessage(MACSAirconRemoteCtrlDialog.OPESTAT_INVALID_MESSAGE);
            //CWK2-0011SP 行追加
            String requestLimitOverMessage = MessageHandlerUtil.getMessage(
                    MACSAirconRemoteCtrlDialog.REQUEST_LIMIT_OVER_INFOMATION);

            // 運転状態の取得
            String untenJyotai = (String) tableRow.getValueAt(2);
            // 状態情報の取得
            String jyotai = (String) tableRow.getValueAt(5);
            for (int column = 0; column < TABLE_COLUMN_SIZE; column++) {
                switch (column) {
                case untenJyotaiColumn:
                    //CWK2-0011SP 行修正
                    //if (errorMessage.equals(untenJyotai) || opeMessage.equals(untenJyotai)) {
                    if (errorMessage.equals(untenJyotai) || opeMessage.equals(untenJyotai)
                            || requestLimitOverMessage.equals(untenJyotai)) {
                        // 運転状態表示カラムがエラーメッセージの場合
                        //IV-V1-2-1 削除開始
                        //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(
                        //                tableDataFirstRow, untenJyotaiColumn,
                        //                tableDataSecondRow, untenJyotaiColumn + 1));
                        //IV-V1-2-1 削除終了
                    } else {
                        // 運転状態表示カラムがエラーメッセージ以外の場合
                        //IV-V1-2-1 削除開始
                        //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(
                        //                tableDataFirstRow, column, tableDataSecondRow,
                        //                column));
                        //IV-V1-2-1 削除終了
                    }
                    break;

                case untenJyotaiColumn + 1:
                    //CWK2-0011SP 行修正
                    //if (!errorMessage.equals(untenJyotai) && !opeMessage.equals(untenJyotai)) {
                    if (!errorMessage.equals(untenJyotai) && !opeMessage.equals(untenJyotai)
                            && !requestLimitOverMessage.equals(untenJyotai)) {

                        // 運転状態表示カラムがエラーメッセージでない場合
                        //IV-V1-2-1 削除開始
                        //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(
                        //                tableDataFirstRow, column, tableDataSecondRow,
                        //                column));
                        //IV-V1-2-1 削除終了
                    }
                    break;

                case jyotaiColumn:
                    if (errorMessage.equals(jyotai)) {
                        // 状態情報表示カラムがエラーメッセージの場合
                        //IV-V1-2-1 削除開始
                        //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(
                        //                tableDataFirstRow, jyotaiColumn,
                        //                tableDataSecondRow, jyotaiColumn + 4));
                        //IV-V1-2-1 削除終了
                    } else if (!dspJyotaiList.contains(jyotai)) {
                        //IV-V1-2-1 削除開始
                        //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(
                        //        tableDataFirstRow, column, tableDataSecondRow,
                        //        column));
                        //IV-V1-2-1 削除終了
                        // 吸込温度、吹出温度カラムにメッセージを設定
                        tableRow.setValueAt(errorMessage, jyotaiColumn + 1);
                        //IV-V1-2-1 削除開始
                        //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(
                        //                tableDataFirstRow, jyotaiColumn + 1,
                        //                tableDataSecondRow, jyotaiColumn + 4));
                        //IV-V1-2-1 削除終了
                        // セルスタイルを作成
                        BaseCellStyle cellStyle = new BaseCellStyle();
                        // セルの水平位置を左側に設定
                        cellStyle.setHorizontalAlignment(JLabel.LEFT);
                        // セルの垂直位置を中央に設定
                        cellStyle.setVerticalAlignment(JLabel.CENTER);
                        // セルスタイルの設定
                        tableRow.setCellStyleAt(cellStyle, jyotaiColumn + 1);
                    } else {
                        // 状態情報表示カラムがエラーメッセージでない場合
                        //IV-V1-2-1 削除開始
                        //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(
                        //                tableDataFirstRow, column, tableDataSecondRow,
                        //                column));
                        //IV-V1-2-1 削除終了
                    }
                    break;

                case jyotaiColumn + 1:
                    if (!errorMessage.equals(jyotai) && dspJyotaiList.contains(jyotai)) {
                        // 状態情報表示カラムがエラーメッセージでない場合
                        //IV-V1-2-1 削除開始
                        //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(
                        //                tableDataFirstRow, column, tableDataSecondRow,
                        //                column));
                        //IV-V1-2-1 削除終了
                    }
                    break;

                case jyotaiColumn + 2:
                    if (!errorMessage.equals(jyotai) && dspJyotaiList.contains(jyotai)) {
                        // 状態情報表示カラムがエラーメッセージでない場合
                        //IV-V1-2-1 削除開始
                        //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(
                        //                tableDataFirstRow, column, tableDataSecondRow,
                        //                column));
                        //IV-V1-2-1 削除終了
                    }
                    break;

                case jyotaiColumn + 3:
                    if (!errorMessage.equals(jyotai) && dspJyotaiList.contains(jyotai)) {
                        // 状態情報表示カラムがエラーメッセージでない場合
                        //IV-V1-2-1 削除開始
                        //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(
                        //                tableDataFirstRow, column, tableDataSecondRow,
                        //                column));
                        //IV-V1-2-1 削除終了
                        if ("－".equals(tableRow.getValueAt(8))) {
                            // セルスタイルを作成
                            BaseCellStyle cellStyle = new BaseCellStyle();
                            // セルの水平位置を左側に設定
                            cellStyle.setHorizontalAlignment(JLabel.LEFT);
                            // セルの垂直位置を中央に設定
                            cellStyle.setVerticalAlignment(JLabel.CENTER);
                            // セルスタイルの設定
                            tableRow.setCellStyleAt(cellStyle, jyotaiColumn + 3);
                        }
                    }
                    break;

                case jyotaiColumn + 4:
                    if (!errorMessage.equals(jyotai) && dspJyotaiList.contains(jyotai)) {
                        // 状態情報表示カラムがエラーメッセージでない場合
                        //IV-V1-2-1 削除開始
                        //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(
                        //                tableDataFirstRow, column, tableDataSecondRow,
                        //                column));
                        //IV-V1-2-1 削除終了
                    }
                    break;

                default:
                    //IV-V1-2-1 削除開始
                    //tableRemoteCtrlSetup.addSpannedRange(new JCCellRange(
                    //                tableDataFirstRow, column, tableDataSecondRow, column));
                    //IV-V1-2-1 削除終了
                }
            }
        }
    }


    /**
     * <p>[概 要] ファイル出力ボタン押下処理です。</p>
     * <p>[詳 細] 画面表示内容（スプレッドシート部分）をＣＳＶ形式で出力するための要求を行います。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void fileOutputButtonEvent() {

        if (MHH.isDebug()) {
            MHH.debug("「ＭＡＣＳ空調遠隔制御画面」ファイル出力ボタン押下処理");
        }

        MACSAirconRemoteCtrlTableRowGroup tableRowGroup = null;
        List outPutList = null;
        List billSetubiHeaderList = null;
        List billSetubiDataList = null;
        List blankList = null;
        List remoteCtrlSetupTalbeHeaderList = null;

        try {

            outPutList = new ArrayList();

            // ** ビル・設備情報追加 **
            billSetubiHeaderList = new ArrayList();
            // ヘッダ
            //CWK2-0226PT2 修正開始
            //String[] billSetubiHeader = {"エリア", "県域", "サービスセンタ", "ビル", "ビル読み仮名",
            String[] billSetubiHeader = {"エリア", "県域", "サービスセンタ", "ビルランク", "ビル", "ビル読み仮名",
            //CWK2-0226PT2 修正終了
                            "ビル資産管理会社名称", "設備群", "フロア", "設備資産管理会社", "設備名（共有）",
                            "設備名（個別）", "号器", "設備資産管理事業所", "ビル状態（入局）",
                            "マスク状態（警報）", "採取時刻", "代表点温度（ゾーン１）", "代表点温度（ゾーン２）",
                            "代表点温度（ゾーン３）", "代表点温度（ゾーン４）", "代表点温度（ゾーン５）"};
            for (int i = 0; i < billSetubiHeader.length; i++) {
                billSetubiHeaderList.add(billSetubiHeader[i]);
            }
            outPutList.add(billSetubiHeaderList);
            // データ
            billSetubiDataList = new ArrayList();
            // エリア
            billSetubiDataList.add(textFieldArea.getText());
            // 県域
            billSetubiDataList.add(textFieldPreRegi.getText());
            // サービスセンタ
            billSetubiDataList.add(textFieldServiceCenter.getText());
            //CWK2-0226PT2 修正開始
//            // ビル
//            billSetubiDataList.add(textFieldBil.getText());
            // ビルランク
            int blrankCd = billEquipRelInfo.getBlrankCd();
            String blrank = billEquipRelInfo.getBlrank();
            if (blrankCd == NullValueConstants.INT_NULL) {
                // ビルランクCDが未設定の場合、ビルランク記号は"－"とする。
                blrank = "－";
            } else {
                if (blrank == null) {
                    // ビルランク記号が未設定の場合、ビルランク記号は"？"とする。
                    blrank = "？";

                } else if (blrank.equals("　")) {
                    // ビルランク記号が"　"の場合、ビルランク記号は""とする。
                    blrank = "";
                }
            }
            // ビルランク
            billSetubiDataList.add(blrank);
            // ビル
            billSetubiDataList.add(billEquipRelInfo.getBillNm());
            //CWK2-0226PT2 修正終了
            // ビル読み仮名
            billSetubiDataList.add(billEquipRelInfo.getBillKnm());
            // ビル資産管理会社名称
            billSetubiDataList.add(billEquipRelInfo.getSisnkaiBiNm());
            // 設備群
            billSetubiDataList.add(textFieldEquipGroup.getText());
            // フロア
            billSetubiDataList.add(textFieldFloor.getText());
            // 設備資産管理会社
            billSetubiDataList.add(textFieldPortManageComp.getText());
            // 設備名（共有）
            billSetubiDataList.add(billEquipRelInfo.getSotNm1());
            // 設備名（個別）
            billSetubiDataList.add(billEquipRelInfo.getSotNm2());
            // 号器
            billSetubiDataList.add(Integer.toString(billEquipRelInfo.getGoki()));
            // 設備資産管理事業所
            billSetubiDataList.add(textFieldPortManageOffice.getText());
            // ビル状態（入局）
            if (billEquipRelInfo.getBillDisp1() == ReSikenFlgConstants.FLAG_ON) {
                //CWK2-0226PT2 修正開始
                //billSetubiDataList.add("入居中");
                billSetubiDataList.add("有");
                //CWK2-0226PT2 修正終了
            } else {
                billSetubiDataList.add("");
            }
            // マスク状態（警報）
            //CWK2-0226PT2 修正開始
            //if (billEquipRelInfo.getBillDisp1() == KeihoMskcFlgConstants.MASK) {
            if (billEquipRelInfo.getBillDisp2() == KeihoMskcFlgConstants.MASK) {
            //CWK2-0226PT2 修正終了
                //CWK2-0226PT2 修正開始
                //billSetubiDataList.add("警報マスク中");
                billSetubiDataList.add("マスク中");
                //CWK2-0226PT2 修正終了
            } else {
                billSetubiDataList.add("");
            }
            // 採取時刻
            billSetubiDataList.add(textFieldExtrTime.getText());
            // 代表点温度（ゾーン１）
            if (!TEMPT_UNDEFINE.equals(textFieldZone1.getText())) {
                billSetubiDataList.add(textFieldZone1.getText());
            } else {
                billSetubiDataList.add("");
            }
            // 代表点温度（ゾーン２）
            if (!TEMPT_UNDEFINE.equals(textFieldZone2.getText())) {
                billSetubiDataList.add(textFieldZone2.getText());
            } else {
                billSetubiDataList.add("");
            }
            // 代表点温度（ゾーン３）
            if (!TEMPT_UNDEFINE.equals(textFieldZone3.getText())) {
                billSetubiDataList.add(textFieldZone3.getText());
            } else {
                billSetubiDataList.add("");
            }
            // 代表点温度（ゾーン４）
            if (!TEMPT_UNDEFINE.equals(textFieldZone4.getText())) {
                billSetubiDataList.add(textFieldZone4.getText());
            } else {
                billSetubiDataList.add("");
            }
            // 代表点温度（ゾーン５）
            if (!TEMPT_UNDEFINE.equals(textFieldZone5.getText())) {
                billSetubiDataList.add(textFieldZone5.getText());
            } else {
                billSetubiDataList.add("");
            }
            outPutList.add(billSetubiDataList);

            // ** 空リスト追加 **
            blankList = new ArrayList();
            blankList.add("");
            outPutList.add(blankList);

            // ** 遠隔制御設定テーブル情報追加 **
            // ヘッダ
            remoteCtrlSetupTalbeHeaderList = new ArrayList();
            String[] tableHeader = {"ゾーン", "ユニット", "運転状態", "遠隔制御項目", "実行結果", "状態情報",
                            "吸込温度　設定値", "吸込温度　設定", "吹出温度　設定値", "吹出温度　設定", "実行結果"};
            for (int i = 0; i < tableHeader.length; i++) {
                remoteCtrlSetupTalbeHeaderList.add(tableHeader[i]);
            }
            outPutList.add(remoteCtrlSetupTalbeHeaderList);
            // データ
            //IV-V1-2-1 修正行
            //for (int i = 0; i < tableRemoteCtrlSetup.getNumRows(); i++) {
            for (int i = 0; i < tableRemoteCtrlSetup.getRowCount(); i++) {
                tableRowGroup = (MACSAirconRemoteCtrlTableRowGroup) tableRemoteCtrlSetup.getTableRowGroup(i);
                if (tableRowGroup != null) {
                    outPutList.add(tableRowGroup.getTableRowGroupList());
                }
            }

            // ファイル出力
            String fileName = FileNameMaker.makeCsvFileName(CSVFILE_NAME);
            CsvHelper.saveFile(outPutList, this, fileName);

        } catch (CsvHelperException e) {
            // メッセージを作成
            String message = MessageHandlerUtil.getMessage(MACSAirconRemoteCtrlDialog.CSVOUT_WARNING);

            if (!checkDispDialogMsg(message)) {
                // エラーダイアログを生成
                messageDialog = new MACSAirconRemoteCtrlDialog(this, null,
                                DialogConstants.BUTTON_KIND_OK,
                                DialogConstants.MESSAGE_KIND_WARNING,
                                MACSAirconRemoteCtrlDialog.CSVOUT_WARNING, message,
                                MACSAirconRemoteCtrlDialog.EVENTSBTCD_INITVALUE);
                // ダイアログを表示
                messageDialog.showDialog();
                // 表示ダイアログ数を加算
                increaseDispDialog();
            }
        }
    }


    /**
     * <p>[概 要] 画面終了処理です。</p>
     * <p>[詳 細] ＭＡＣＳ空調遠隔制御機能を終了します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reProcFlg 再処理フラグ
     */
    private void finalizeDispScrEvent(boolean reProcFlg) {

        if (MHH.isDebug()) {
            MHH.debug("「ＭＡＣＳ空調遠隔制御画面」画面終了処理");
        }

        if (!reProcFlg) {

            // 画面終了要求電文の生成
            remoteCtrlScrEndReqMsgBO = new MACSAirconRemoteCtrlScrEndReqMsgBO();
            // 機能ＩＤ
            remoteCtrlScrEndReqMsgBO.setSenderFunctionId(FUNCTION_ID);
            // 機能名
            remoteCtrlScrEndReqMsgBO.setSenderFunctionName(FUNCTION_NAME);
            // 東西ＯＰＣ識別ＣＤ「遠隔制御設定画面引渡パラメータ：東西OPC区分」
            remoteCtrlScrEndReqMsgBO.setOpcSbtCd(raceCP.getOpssbtCd());

            // 画面ＩＤ「定数：画面ＩＤ」
            remoteCtrlScrEndReqMsgBO.setGamenId(FUNCTION_ID);
            // 保守Ｗｅｂ識別フラグ「"OFF"」
            remoteCtrlScrEndReqMsgBO.setHwebFlg(HWebFlgConstants.FLAG_OFF);
            // 起動元区分「定数：画面終了」
            remoteCtrlScrEndReqMsgBO.setStartKbn(MACSAirconRemoteCtrlScrEndReqMsgBO.STARTKBN_SCREND);
            // 要求管理ＩＤ「画面初期表示応答電文：要求管理ＩＤ」
            remoteCtrlScrEndReqMsgBO.setYoukyukId(remoteCtrlStartReplyParam.getYoukyukId());
            // 要求管理ＩＤ（運転状態情報収集）「画面初期表示応答電文：要求管理ＩＤ（運転状態情報収集）」
            remoteCtrlScrEndReqMsgBO.setOpeYoukyukId(remoteCtrlInitScrDispReplyMsgBO.getOpeYoukyukId());
            // 運転状態グループＩＤ「画面初期表示応答電文：運転状態グループＩＤ」
            remoteCtrlScrEndReqMsgBO.setUntngId(remoteCtrlInitScrDispReplyMsgBO.getUntngId());
            // 温度情報グループＩＤ「画面初期表示応答電文：温度情報グループＩＤ」
            remoteCtrlScrEndReqMsgBO.setOndgId(remoteCtrlInitScrDispReplyMsgBO.getOndgId());
            // 遠隔制御設定ＩＤ「画面初期表示応答電文：遠隔制御設定ＩＤ」
            remoteCtrlScrEndReqMsgBO.setEnkseId(remoteCtrlStartReplyParam.getEnkseId());
            // 再処理フラグ「１回目：１」
            remoteCtrlScrEndReqMsgBO.setReprocFlg(MACSAirconRemoteCtrlScrEndReqMsgBO.REPROCFLG_FIRST);
            // 制御依頼グループID（未設定）
            remoteCtrlScrEndReqMsgBO.setSeigyogId(NullValueConstants.LONG_NULL);
            //CWK2-0011SP 追加開始
            // 要求数制限有無フラグ
            remoteCtrlScrEndReqMsgBO.setRequestLimitFlg(requestLimitFlg);
            //CWK2-0011SP 追加終了
            //CWK2-0228PT2 追加開始
            // 運転状態項目取得結果
            remoteCtrlScrEndReqMsgBO.setOpeStatKomokuKekka(remoteCtrlInitScrDispReplyMsgBO.getOpeStatKomokuKekka());
            //CWK2-0228PT2 追加終了

        } else {
            // 再処理フラグ「２回目：２」
            remoteCtrlScrEndReqMsgBO.setReprocFlg(MACSAirconRemoteCtrlScrEndReqMsgBO.REPROCFLG_SECOND);
            // 制御依頼グループID
            remoteCtrlScrEndReqMsgBO.setSeigyogId(remoteCtrlScrEndReplyMsgBO.getSeigyogId());
        }

        // 画面終了処理の実行
        MACSAirconRemoteCtrlScrEndEventThread eventThread = new MACSAirconRemoteCtrlScrEndEventThread(
                        this, remoteCtrlScrEndReqMsgBO);
        eventThread.start();
    }


    /**
     * <p>[概 要] 実行ボタン押下処理です。</p>
     * <p>[詳 細] 入力内容のチェックと入力されている内容から、遠隔制御を実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param compulActFlg 強制実行フラグ
     */
    private void executionButtonEvent(boolean compulActFlg) {

        if (MHH.isDebug()) {
            MHH.debug("「ＭＡＣＳ空調遠隔制御画面」実行ボタン押下処理");
        }

        //CWK2-0008MA 追加開始
        if (spinnerFormatNGCheck()) {
            // スピナー設定がフォーマットに適合していない場合

            // タイマーの停止
            stopOpeStatGetTimer();
            stopTemptSetupValGetTimer();

            //スピナーフォーマットのNG
            checkNGFlg = true;

            return;
        }
        //CWK2-0008MA 追加終了

        if (!compulActFlg) {
            // 端末共通情報
            ClientCommonInfo commonInfo = ClientCommonInfo.getInstance();

            // 実行ボタン押下要求電文の生成
            actButtonPushReqMsgBO = new MACSAirconActButtonPushReqMsgBO();
            // 機能ＩＤ
            actButtonPushReqMsgBO.setSenderFunctionId(FUNCTION_ID);
            // 機能名
            actButtonPushReqMsgBO.setSenderFunctionName(FUNCTION_NAME);
            // 東西ＯＰＣ識別ＣＤ「遠隔制御設定画面引渡パラメータ：東西OPC区分」
            actButtonPushReqMsgBO.setOpcSbtCd(raceCP.getOpssbtCd());

            // 制御用ユーザＩＤ
            actButtonPushReqMsgBO.setCtrlUserId(raceCP.getCtrlUserId());
            // 制御用担当者名
            actButtonPushReqMsgBO.setCtrlUserNm(raceCP.getCtrlUserNm());
            // 制御用会社名称
            actButtonPushReqMsgBO.setCtrlCompNm(raceCP.getCtrlCompNm());
            // 制御用部署名称
            actButtonPushReqMsgBO.setCtrlUserBumnNm(raceCP.getCtrlUserBumnNm());
            // 端末種別名称「端末共通情報：端末種別名称」
            actButtonPushReqMsgBO.setTermKindName(commonInfo.getTermKindName());
            // セッションＩＤ「未設定」
            actButtonPushReqMsgBO.setSessionId(null);
            // 画面ＩＤ「定数：画面ＩＤ ＋ 枝番」
            actButtonPushReqMsgBO.setGamenId(gamenId);
            // 保守Ｗｅｂ識別フラグ「"OFF"」
            actButtonPushReqMsgBO.setHwebFlg(HWebFlgConstants.FLAG_OFF);
            // 起動元区分「定数：実行ボタン押下」
            actButtonPushReqMsgBO.setStartKbn(MACSAirconActButtonPushReqMsgBO.STARTKBN_ACTBUTTONPUSH);
            // 監視装置ＩＤ「引渡パラメータ：監視装置ＩＤ」
            actButtonPushReqMsgBO.setSotiId(raceCP.getSotiId());
            // 要求管理ＩＤ「画面初期表示応答電文：要求管理ＩＤ」
            actButtonPushReqMsgBO.setYoukyukId(remoteCtrlStartReplyParam.getYoukyukId());
            // 遠隔制御設定ＩＤ「画面初期表示応答電文：遠隔制御設定ＩＤ」
            actButtonPushReqMsgBO.setEnkseId(remoteCtrlStartReplyParam.getEnkseId());
            // 装置区分ＣＤ「引渡パラメータ：装置区分ＣＤ」
            actButtonPushReqMsgBO.setSotikbnCd(raceCP.getSotikbnCd());
            // 温度情報グループＩＤ「画面初期表示応答電文：温度情報グループＩＤ」
            actButtonPushReqMsgBO.setOndgId(remoteCtrlInitScrDispReplyMsgBO.getOndgId());
            // 運転状態グループＩＤ「画面初期表示応答電文：運転状態グループＩＤ」
            actButtonPushReqMsgBO.setUntngId(remoteCtrlInitScrDispReplyMsgBO.getUntngId());
            //CWK2-0011SP 追加開始
            // 要求数制限有無フラグ
            actButtonPushReqMsgBO.setRequestLimitFlg(requestLimitFlg);
            //CWK2-0011SP 追加終了
            // CWK2-0168 SI4 追加開始
            // 前回取得日時
            actButtonPushReqMsgBO.setBeforeGetTime(beforeGetTime);
            // CWK2-0168 SI4 追加終了
            //CWK2-0228PT2 追加開始
            actButtonPushReqMsgBO.setOpeStatKomokuKekka(remoteCtrlInitScrDispReplyMsgBO.getOpeStatKomokuKekka());
            //CWK2-0228PT2 追加終了

            // 変更要求運転状態情報「画面表示情報：運転状態情報」
            // 変更要求温度設定値情報「画面表示情報：温度設定値情報」
            int tableRowGroupCount = tableData.size();
            if (tableRowGroupCount != 0) {
                // 変更要求運転状態情報(配列宣言)
                List chgReqOpeStatInfoList = new ArrayList();
                // 変更要求温度設定値情報(配列宣言)
                List chgReqTemptSetupValInfoList = new ArrayList();

                for (int i = 0; i < tableRowGroupCount && i < tableData.size(); i++) {
                    MACSAirconRemoteCtrlTableRowGroup group = (MACSAirconRemoteCtrlTableRowGroup) tableData.get(i);

                    // ゾーン番号、ユニット番号を取得
                    String zoneNo = group.getZoneNo();
                    zoneNo = StringUtil.toNull(zoneNo);
                    String unitNo = group.getUnitNo();
                    //CWK2-0174PT2 追加開始
                    String keyNo = zoneNo + unitNo;
                    //CWK2-0174PT2 追加終了

                    // 現在の遠隔制御項目ＣＤを取得
                    String nowSeigyoKomokuCd = group.getSeigyokomokuCd();

                    if (nowSeigyoKomokuCd != null) {
                        // 遠隔制御項目コンボボックスが存在する場合

                        // "初期画面表示時" または "前回実行ボタン押下時" の遠隔制御項目ＣＤを取得
                        //CWK2-0174PT2 修正開始
//                        String pastSeigyoKomokuCd = remoteCtrlSetupInfoActBtnPushMap.getSeigyoKomokuCd(unitNo);
                        String pastSeigyoKomokuCd = remoteCtrlSetupInfoActBtnPushMap.getSeigyoKomokuCd(keyNo);
                        //CWK2-0174PT2 修正終了
                        if (pastSeigyoKomokuCd != null) {
                            // "初期画面表示時" または "前回実行ボタン押下時" に遠隔制御項目コンボボックスが存在していた場合

                            if (!nowSeigyoKomokuCd.equals(pastSeigyoKomokuCd)) {
                                // 変更有りの場合

                                // 変更要求運転状態情報(オブジェクト生成)
                                ChgReqOpeStatInfoGroup chgReqOpeStatInfoGroup = new ChgReqOpeStatInfoGroup();
                                chgReqOpeStatInfoGroup.setZoneNo(zoneNo); // ゾーン番号
                                chgReqOpeStatInfoGroup.setUnitNo(unitNo); // ユニット番号
                                chgReqOpeStatInfoGroup.setSeigyokomoku(group.getSeigyokomoku()); // 遠隔制御項目
                                chgReqOpeStatInfoGroup.setSeigyokomokuCd(group.getSeigyokomokuCd()); // 制御項目CD
                                chgReqOpeStatInfoList.add(chgReqOpeStatInfoGroup);

                            } else if (macsAirconCtrlOpeRsltGroup != null) {

                                // 前回実行処理結果が「NG」の場合
                                for (int j = 0; j < macsAirconCtrlOpeRsltGroup.length; j++) {
                                    if (zoneNo != null && zoneNo.equals(macsAirconCtrlOpeRsltGroup[j].getZoneNo())
                                      && unitNo != null && unitNo.equals(macsAirconCtrlOpeRsltGroup[j].getUnitNo())
                                      && "1".equals(macsAirconCtrlOpeRsltGroup[j].getKekka())) {
                                        // 変更要求運転状態情報(オブジェクト生成)
                                        ChgReqOpeStatInfoGroup chgReqOpeStatInfoGroup = new ChgReqOpeStatInfoGroup();
                                        chgReqOpeStatInfoGroup.setZoneNo(zoneNo); // ゾーン番号
                                        chgReqOpeStatInfoGroup.setUnitNo(unitNo); // ユニット番号
                                        chgReqOpeStatInfoGroup.setSeigyokomoku(group.getSeigyokomoku()); // 遠隔制御項目
                                        chgReqOpeStatInfoGroup.setSeigyokomokuCd(group.getSeigyokomokuCd()); // 制御項目CD
                                        chgReqOpeStatInfoList.add(chgReqOpeStatInfoGroup);
                                    }
                                }
                            }
                        }
                    }

                    // 現在の画面表示温度設定値(フォーマット済み)を取得
                    String nowOndoSetS = group.getFormatOndoSetS();
                    String nowOndoSetH = group.getFormatOndoSetH();

                    //CWK2-0008MA 修正開始
                    String ondoSetS = group.getOndoSetS();
                    String ondoSetH = group.getOndoSetH();
                    if (ondoSetS != null) {
                        // 吸込温度設定のフォーマット
                        ondoSetS = StringUtil.rightPadding(ondoSetS, "0", 3);
                        ondoSetS = ondoSetS.substring(0, 2) + "." + ondoSetS.substring(2, 3);

                        // フォーマットを実行
                        (group.getSuikomiSpinner().getTextField()).setText(temptDispFormat.format(
                                new BigDecimal(ondoSetS), new StringBuffer(), new FieldPosition(0)).toString());
                    }
                    if (ondoSetH != null) {
                        // 吸込温度設定のフォーマット
                        ondoSetH = StringUtil.rightPadding(ondoSetH, "0", 3);
                        ondoSetH = ondoSetH.substring(0, 2) + "." + ondoSetH.substring(2, 3);

                        // フォーマットを実行
                        (group.getHukidashiSpinner().getTextField()).setText(temptDispFormat.format(
                                new BigDecimal(ondoSetH), new StringBuffer(), new FieldPosition(0)).toString());
                    }
                    //CWK2-0008MA 修正終了

                    // 変更要求温度設定値情報(オブジェクト生成)
                    ChgReqTemptSetupValInfoGroup chgReqTemptSetupValInfoGroup = new ChgReqTemptSetupValInfoGroup();
                    chgReqTemptSetupValInfoGroup.setZoneNo(zoneNo); // ゾーン番号
                    chgReqTemptSetupValInfoGroup.setUnitNo(unitNo); // ユニット番号
                    chgReqTemptSetupValInfoGroup.setUntnCd(group.getUntnCd()); // 運転モードCD
                    chgReqTemptSetupValInfoGroup.setOndoSetS(group.getOndoSetS()); // 吸込温度設定値
                    chgReqTemptSetupValInfoGroup.setOndoSetH(group.getOndoSetH()); // 吹出温度設定値

                    // "初期画面表示時" または "前回実行ボタン押下時" の画面表示温度設定値を取得
                    //CWK2-0174PT2 修正開始
//                    String pastOndoSetS = remoteCtrlSetupInfoActBtnPushMap.getOndoSetS(unitNo);
//                    String pastOndoSetH = remoteCtrlSetupInfoActBtnPushMap.getOndoSetH(unitNo);
                    String pastOndoSetS = remoteCtrlSetupInfoActBtnPushMap.getOndoSetS(keyNo);
                    String pastOndoSetH = remoteCtrlSetupInfoActBtnPushMap.getOndoSetH(keyNo);
                    //CWK2-0174PT2 修正終了
                    int ondoSetChgFlg = ChgReqTemptSetupValInfoGroup.ONDOSETFLG_OFF;
                    if (nowOndoSetS != null && pastOndoSetS != null) {
                        // "初期画面表示時" または "前回実行ボタン押下時" に吸込温度設定スピナーが存在していた場合

                        if (!nowOndoSetS.equals(pastOndoSetS)) {
                            // 変更有りの場合
                            ondoSetChgFlg = ChgReqTemptSetupValInfoGroup.ONDOSETFLG_ON;
                        }

                        if (nowOndoSetH != null && pastOndoSetH != null) {
                            // "初期画面表示時" または "前回実行ボタン押下時" に吸込温度設定スピナーが存在し、現在も存在する場合

                            if (!nowOndoSetH.equals(pastOndoSetH)) {
                                // 変更有りの場合
                                ondoSetChgFlg = ChgReqTemptSetupValInfoGroup.ONDOSETFLG_ON;
                            }
                        }

                        // 前回実行処理結果が「NG」の場合
                        if (macsAirconCtrlTemptRsltGroup != null) {
                            for (int j = 0; j < macsAirconCtrlTemptRsltGroup.length; j++) {
                                if (zoneNo.equals(macsAirconCtrlTemptRsltGroup[j].getZoneNo())
                                    && unitNo.equals(macsAirconCtrlTemptRsltGroup[j].getUnitNo())
                                    && "1".equals(macsAirconCtrlTemptRsltGroup[j].getKekka())) {
                                        ondoSetChgFlg = ChgReqTemptSetupValInfoGroup.ONDOSETFLG_ON;
                                }
                            }
                        }
                    }
                    chgReqTemptSetupValInfoGroup.setOndoSetChgFlg(ondoSetChgFlg); // 温度設定値変更フラグ
                    chgReqTemptSetupValInfoList.add(chgReqTemptSetupValInfoGroup);
                }

                // 変更要求運転状態情報件数
                actButtonPushReqMsgBO.setChgReqOpeStatInfoGroupNum(chgReqOpeStatInfoList.size());
                // 変更要求温度設定値情報件数
                actButtonPushReqMsgBO.setChgReqTemptSetupValInfoGroupNum(chgReqTemptSetupValInfoList.size());
                // 変更要求運転状態情報の設定
                actButtonPushReqMsgBO.setChgReqOpeStatInfoGroup((ChgReqOpeStatInfoGroup[])
                                chgReqOpeStatInfoList.toArray(new ChgReqOpeStatInfoGroup[0]));
                // 変更要求温度設定値情報の設定
                actButtonPushReqMsgBO.setChgReqTemptSetupValInfoGroup((ChgReqTemptSetupValInfoGroup[])
                                chgReqTemptSetupValInfoList.toArray(new ChgReqTemptSetupValInfoGroup[0]));
                // CWK2-0083 SP 追加開始
                // MACS空調制御結果情報（温度設定値）の設定
                actButtonPushReqMsgBO.setUnitSetupStatGroup(unitSetupStatGroup);
                // CWK2-0083 SP 追加終了
            }

            // タイマーの停止
            stopOpeStatGetTimer();
            stopTemptSetupValGetTimer();

        }
        // 強制実行フラグ
        actButtonPushReqMsgBO.setCompleActFlg(compulActFlg);

        //CWK2-0174PT2 追加開始
        // 実行ボタン押下フラグを設定
        executionBtnPushFlg = true;
        //CWK2-0174PT2 追加終了

        // 実行ボタン押下処理の実行
        MACSAirconActButtonPushEventThread eventThread = new MACSAirconActButtonPushEventThread(
                        this, actButtonPushReqMsgBO);
        eventThread.start();
    }


    /**
     * <p>[概 要] スピナーフォーマットのNGチェック処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0008MA対応により追加。</p>
     * @return チェック結果
     */
    private boolean spinnerFormatNGCheck() {

        boolean checkFlg = false;
        String errorZone = "";
        String errorUnitNo = "";
        errorRowScrollVerValue = 0;

        for (int i = 0; i < tableData.size(); i++) {
            MACSAirconRemoteCtrlTableRowGroup group = (MACSAirconRemoteCtrlTableRowGroup) tableData.get(i);

            // 現在の画面表示温度設定値(フォーマット済み)を取得
            String nowOndoSetS = group.getFormatOndoSetS();
            String nowOndoSetH = group.getFormatOndoSetH();

            // "初期画面表示時" または "前回実行ボタン押下時" の画面表示温度設定値を取得
            //CWK2-0174PT2 修正開始
//            String pastOndoSetS = remoteCtrlSetupInfoActBtnPushMap.getOndoSetS(group.getUnitNo());
//            String pastOndoSetH = remoteCtrlSetupInfoActBtnPushMap.getOndoSetH(group.getUnitNo());
            String pastOndoSetS = remoteCtrlSetupInfoActBtnPushMap.getOndoSetS(group.getZoneNo() + group.getUnitNo());
            String pastOndoSetH = remoteCtrlSetupInfoActBtnPushMap.getOndoSetH(group.getZoneNo() + group.getUnitNo());
            //CWK2-0174PT2 修正終了
            if (nowOndoSetS != null && pastOndoSetS != null) {
                // "初期画面表示時" または "前回実行ボタン押下時" に吸込温度設定スピナーが存在していた場合

                if (!nowOndoSetS.equals(pastOndoSetS)) {
                    // 変更有りの場合

                    //吸込温度設定値に"0"を補完する。
                    if (nowOndoSetS.indexOf("℃") > 0) {
                        nowOndoSetS = StringUtil.replace(nowOndoSetS, "℃", "");
                    }

                    nowOndoSetS = StringUtil.replace(nowOndoSetS, ".", "．");

                    if (nowOndoSetS.indexOf("．") < 0) {

                        nowOndoSetS = nowOndoSetS + "．０";
                    } else if (nowOndoSetS.endsWith("．")) {

                        nowOndoSetS = nowOndoSetS + "０";
                    }

                    Object parseObject = temptDispFormat.parseObject(nowOndoSetS, new ParsePosition(0));
                    if (parseObject instanceof BigDecimal) {

                        BigDecimal bigNowOndoSetS = (BigDecimal)parseObject;

                        //CWK2-0174PT2 追加開始
                        if (((bigNowOndoSetS.toString()).length() - (bigNowOndoSetS.toString()).indexOf(".") >= 3)) {
                            // 桁数チェックＮＧ
                            checkFlg = true;
                            errorRowScrollVerValue = i * 40;
                            errorZone = group.getZoneNo();
                            errorUnitNo = group.getUnitNo();
                            break;
                        }
                        //CWK2-0174PT2 追加終了

                        BigDecimal entryMinValue =
                            (BigDecimal)((OperationSpinnerModel)(group.getSuikomiSpinner().getModel())).getMinimum();
                        BigDecimal entryMaxValue =
                            (BigDecimal)((OperationSpinnerModel)(group.getSuikomiSpinner().getModel())).getMaximum();
                        if (entryMaxValue != null && 0 < bigNowOndoSetS.compareTo(entryMaxValue)) {
                            // 範囲チェックＮＧ
                            checkFlg = true;
                            errorRowScrollVerValue = i * 40;
                            errorZone = group.getZoneNo();
                            errorUnitNo = group.getUnitNo();
                            break;
                        }
                        if (entryMinValue != null && bigNowOndoSetS.compareTo(entryMinValue) < 0) {
                            // 範囲チェックＮＧ
                            checkFlg = true;
                            errorRowScrollVerValue = i * 40;
                            errorZone = group.getZoneNo();
                            errorUnitNo = group.getUnitNo();
                            break;
                        }
                    } else {
                        // 数字チェックＮＧ
                        checkFlg = true;
                        errorRowScrollVerValue = i * 40;
                        errorZone = group.getZoneNo();
                        errorUnitNo = group.getUnitNo();
                        break;
                    }
                }
            }

            if (nowOndoSetH != null && pastOndoSetH != null) {
                // "初期画面表示時" または "前回実行ボタン押下時" に吹出温度設定スピナーが存在していた場合

                if (!nowOndoSetH.equals(pastOndoSetH)) {
                    // 変更有りの場合

                    //吹出温度設定に"0"を補完する。
                    if (nowOndoSetH.indexOf("℃") > 0) {
                        nowOndoSetH = StringUtil.replace(nowOndoSetH, "℃", "");
                    }

                    nowOndoSetH = StringUtil.replace(nowOndoSetH, ".", "．");

                    if (nowOndoSetH.indexOf("．") < 0) {

                        nowOndoSetH = nowOndoSetH + "．０";
                    } else if (nowOndoSetH.endsWith("．")) {

                        nowOndoSetH = nowOndoSetH + "０";
                    }

                    Object parseObject = temptDispFormat.parseObject(nowOndoSetH, new ParsePosition(0));
                    if (parseObject instanceof BigDecimal) {

                        BigDecimal bigNowOndoSetH = (BigDecimal)parseObject;

                        //CWK2-0174PT2 追加開始
                        if (((bigNowOndoSetH.toString()).length() - (bigNowOndoSetH.toString()).indexOf(".") >= 3)) {
                            // 桁数チェックＮＧ
                            checkFlg = true;
                            errorRowScrollVerValue = i * 40;
                            errorZone = group.getZoneNo();
                            errorUnitNo = group.getUnitNo();
                            break;
                        }
                        //CWK2-0174PT2 追加終了

                        BigDecimal entryMinValue =
                            (BigDecimal)((OperationSpinnerModel)(group.getHukidashiSpinner().getModel())).getMinimum();
                        BigDecimal entryMaxValue =
                            (BigDecimal)((OperationSpinnerModel)(group.getHukidashiSpinner().getModel())).getMaximum();

                        // 範囲チェック
                        if (entryMaxValue != null && 0 < bigNowOndoSetH.compareTo(entryMaxValue)) {
                            checkFlg = true;
                            errorRowScrollVerValue = i * 40;
                            errorZone = group.getZoneNo();
                            errorUnitNo = group.getUnitNo();
                            break;
                        }
                        if (entryMinValue != null && bigNowOndoSetH.compareTo(entryMinValue) < 0) {
                            checkFlg = true;
                            errorRowScrollVerValue = i * 40;
                            errorZone = group.getZoneNo();
                            errorUnitNo = group.getUnitNo();
                            break;
                        }
                    } else {
                        // 数字チェックＮＧ
                        checkFlg = true;
                        errorRowScrollVerValue = i * 40;
                        errorZone = group.getZoneNo();
                        errorUnitNo = group.getUnitNo();
                        break;
                    }
                }
            }
        }

        if (checkFlg) {
            // メッセージを作成
            String message = MessageHandlerUtil.getMessage(
                    MACSAirconRemoteCtrlDialog.ONDO_VALUE_ERROR,
                    new String[]{errorZone, Integer.toString(Integer.parseInt(errorUnitNo))});
            if (!this.checkDispDialogMsg(message)) {
                // ダイアログ生成
                messageDialog = new MACSAirconRemoteCtrlDialog(this, null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        MACSAirconRemoteCtrlDialog.ONDO_VALUE_ERROR, message,
                        MACSAirconRemoteCtrlDialog.EVENTSBTCD_ACTBUTTONPUSH);

                // ダイアログを表示
                messageDialog.showDialog();
                // 表示ダイアログ数を加算
                increaseDispDialog();
            }
        }

        return checkFlg;
    }


    /**
     * <p>[概 要] 右クリックのマウスイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e マウスイベント
     */
    private void mouseRightClickActnPerformed(MouseEvent e) {

        if (MHH.isDebug()) {
            MHH.debug("「ＭＡＣＳ空調遠隔制御画面」右クリックのマウスイベント");
        }

        BaseFilterPopupMenu contextMenu = new BaseFilterPopupMenu();

        // 定間隔計測のアイテムを設定
        contextMenu.addFilterPopupMenuItemCreator(new RegIntMeasDispFilterPopupMenuItemCreator());

        // 運転状態のアイテムを設定
        contextMenu.addFilterPopupMenuItemCreator(new OpeStatInfoFilterPopupMenuItemCreator());

        // 連絡・配信のアイテムを設定
        //CWK2-0308PT2 修正開始
        //contextMenu.addFilterPopupMenuItemCreator(new ContactListFilterPopupMenuItemCreator());
        //IV-V1-2-1 削除行
        //contextMenu.addFilterPopupMenuItemCreator(new ContactListFilterPopupMenuItemCreator(this));
        //CWK2-0308PT2 修正終了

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
        // 東西ＯＰＣ識別ＣＤ
        regIntMeasDispCP.setOpssbtCd(raceCP.getOpssbtCd());
        if (billEquipRelInfo != null) {
            // ブロック支店ＣＤ
            regIntMeasDispCP.setSitenCd(billEquipRelInfo.getSitenCd());
            // 県域支店ＣＤ
            regIntMeasDispCP.setEigyoCd(billEquipRelInfo.getEigyoCd());
            // サービスセンタＣＤ
            regIntMeasDispCP.setScCd(billEquipRelInfo.getScCd());
            // ビルＩＤ
            regIntMeasDispCP.setBillId(billEquipRelInfo.getBillId());
            // 監視装置ＩＤ
            regIntMeasDispCP.setSotiId(billEquipRelInfo.getSotiId());
        }

        // 運転状態画面間パラメータの設定
        opeStatInfoCP = new OpeStatInfoCP();
        // 東西ＯＰＣ識別ＣＤ
        opeStatInfoCP.setOpcSbtCd(raceCP.getOpssbtCd());
        if (billEquipRelInfo != null) {
            // ブロック支店ＣＤ
            opeStatInfoCP.setSitenCd(billEquipRelInfo.getSitenCd());
            // 県域支店ＣＤ
            opeStatInfoCP.setEigyoCd(billEquipRelInfo.getEigyoCd());
            // サービスセンタＣＤ
            opeStatInfoCP.setScCd(billEquipRelInfo.getScCd());
            // ビルＩＤ
            opeStatInfoCP.setBillId(billEquipRelInfo.getBillId());
            // 監視装置ＩＤ
            opeStatInfoCP.setSotiId(billEquipRelInfo.getSotiId());
        }
        // 監視装置ＩＤ
        int opeStatKomokuKekka = opeStatGetInfo.getOpeStatKomokuKekka();
        if (opeStatKomokuKekka == IOpeStatGetInfo.OPESTATKOMOKU_KEKKA_ARI) {
            // 運転状態項目取得結果"有"の場合
            // 運転状態項目名称
            opeStatInfoCP.setSknkomokuNm(opeStatGetInfo.getSknkomokuNm());
            // 処理番号
            opeStatInfoCP.setShoriNo(opeStatGetInfo.getShoriNo());
            opeStatInfoDispFlg = true;
        } else if (opeStatKomokuKekka == IOpeStatGetInfo.OPESTATKOMOKU_KEKKA_NASHI) {
            // 運転状態項目取得結果"無し"の場合
            opeStatInfoDispFlg = false;
        }

        // 連絡・配信画面間パラメータの設定
        //IV-V1-2-1 削除開始
        //contactListCP = new ContactListCP();
        // 起動元画面ID
        //contactListCP.setGamenId(FUNCTION_ID);
        // 東西OPC識別CD
        //contactListCP.setOpcSbtCd(raceCP.getOpssbtCd());
        //if (billEquipRelInfo != null) {
            // ブロック支店CD
            //contactListCP.setSitenCd(billEquipRelInfo.getSitenCd());
            // 県域支店CD
            //contactListCP.setEigyoCd(billEquipRelInfo.getEigyoCd());
            // サ－ビスセンタCD
            //contactListCP.setScCd(billEquipRelInfo.getScCd());
            // ビルID
            //contactListCP.setBillId(billEquipRelInfo.getBillId());
        //}
        //IV-V1-2-1 削除終了

        // イベント履歴画面間パラメータの設定
        eventHistorySrchCP = new EventHistorySrchCP();
        // 東西OPC識別CD
        eventHistorySrchCP.setWeOpcFlg(raceCP.getOpssbtCd());
        // ブロック支店CD
        eventHistorySrchCP.setSitenCd(billEquipRelInfo.getSitenCd());
        // 県域支店CD
        eventHistorySrchCP.setEigyoCd(billEquipRelInfo.getEigyoCd());
        // サ－ビスセンタCD
        eventHistorySrchCP.setScCd(billEquipRelInfo.getScCd());
        // ビルID
        eventHistorySrchCP.setBillId(billEquipRelInfo.getBillId());

        // ビル情報(他システム)画面間パラメータの設定
        bilInfoCP = new BilInfoCP();
        if (billEquipRelInfo != null) {
            // 結果の呼び戻しを設定
            bilInfoCP.setExternalSystemUrlCallBack(this);
            // 県域ＣＤ
            bilInfoCP.setEigyoCd(billEquipRelInfo.getEigyoCd());
            // ビルＩＤ
            bilInfoCP.setBillId(billEquipRelInfo.getBillId());
        }

        // 設備情報(他システム)画面間パラメータの設定
        equipInfoCP = new EquipInfoCP();
        if (billEquipRelInfo != null) {
            // 結果の呼び戻しを設定
            equipInfoCP.setExternalSystemUrlCallBack(this);
            // 県域ＣＤ
            equipInfoCP.setEigyoCd(billEquipRelInfo.getEigyoCd());
            // ビルＩＤ
            equipInfoCP.setBillId(billEquipRelInfo.getBillId());
            // 監視装置ＩＤ
            equipInfoCP.setSotiId(billEquipRelInfo.getSotiId());
        }

        // 作業計画(他システム)画面間パラメータの設定
        workPlanListDispCP = new WorkPlanListDispCP();
        // 結果の呼び戻しを設定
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
        bf.append(StringUtil.leftPadding(Integer.toString(intTodayM), "0", 2));
        bf.append(StringUtil.leftPadding(Integer.toString(intTodayD), "0", 2));
        // 日付
        workPlanListDispCP.setYmd(bf.toString());
        if (billEquipRelInfo != null) {
            // 作業ビルＩＤ
            workPlanListDispCP.setBillId(billEquipRelInfo.getBillId());
        }

        // 周知連絡(他システム)画面間パラメータの設定
        //IV-V1-2-1 削除開始
        //comknowRgltInfoCP = new ComknowRgltInfoCP();
        //if (billEquipRelInfo != null) {
            // 結果の呼び戻しを設定
            //comknowRgltInfoCP.setExternalSystemUrlCallBack(this);
            // 県域ＣＤ
            //comknowRgltInfoCP.setEigyoCd(billEquipRelInfo.getEigyoCd());
            // ビルＩＤ
            //comknowRgltInfoCP.setBillId(billEquipRelInfo.getBillId());
            // 監視装置ＩＤ
            //comknowRgltInfoCP.setSotiId(billEquipRelInfo.getSotiId());
        //}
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

        if (MHH.isDebug()) {
            MHH.debug("「ＭＡＣＳ空調遠隔制御画面」左クリックのマウスイベント");
        }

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
            String opcCd = String.valueOf(raceCP.getOpssbtCd());
            // 表示対象キー１
            String dispTargetKey = null;

            if (LABEL_NAME_BILL.equals(name)) {
                // ビル特異情報有りマークの場合

                // 要求種別 "1"（ビル）
                reqKind = "1";
                // 表示対象キー１（ビルＩＤ）
                dispTargetKey = billEquipRelInfo.getBillId();

            } else if (LABEL_NAME_SOTI.equals(name)) {
                // 設備特異情報有りマークの場合

                // 要求種別 "2"（監視装置）
                reqKind = "2";
                // 表示対象キー１（監視装置ＩＤ）
                dispTargetKey = billEquipRelInfo.getSotiId();
            }

            // 特異情報管理画面呼び出し
            // 実際の起動 + ダイアログ表示
            SpecialtyInfoDispUtil.specialtyInfoDisp(reqKind, opcCd, dispTargetKey);
        }
    }

    /**
     * <p>[概 要] 運転状態取得タイマーの停止処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void stopOpeStatGetTimer() {

        if (opeStatGetTimerTask != null) {
            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** 運転状態取得タイマーの停止 *****");
            }
            opeStatGetTimerTask.cancel();
        }
    }


    /**
     * <p>[概 要] 温度設定値取得タイマーの停止処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void stopTemptSetupValGetTimer() {

        if (temptSetupValGetTimerTask != null) {
            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** 温度設定値取得タイマーの停止 *****");
            }
            temptSetupValGetTimerTask.cancel();
        }
    }


    /**
     * <p>[概 要] 「遠隔制御設定」テーブル行グループを作成し、返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param unitNo ユニット番号
     * @param opeStatMap 運転状態情報マップ
     * @param temptSetupValMap 温度設定値情報マップ
     * @param opeStatCtrlReqSts 制御要求状態（運転状態）
     * @param temptSetupCtrlReqSts 制御要求状態（温度設定値）
     * @return 「遠隔制御設定」テーブル行グループ
     */
// CWK2-0083 SP 修正開始
//  private MACSAirconRemoteCtrlTableRowGroup createRemoteCtrlSetupTableRowGroup(
//                  String unitNo, HashMap opeStatMap, HashMap temptSetupValMap) {
    private MACSAirconRemoteCtrlTableRowGroup createRemoteCtrlSetupTableRowGroup(
                    String unitNo, HashMap opeStatMap, HashMap temptSetupValMap,
                    boolean opeStatCtrlReqSts, boolean temptSetupCtrlReqSts) {
// CWK2-0083 SP 修正終了

        String zoneNo = ""; // ゾーン番号
        String unit = null; // 表示用ユニット番号
        int lTypeSotiFlg = OpeStatGetGroup.LTYPESOTIFLG_OFF; // L型装置識別フラグ
        String opeMessageId = null; // 運転状態メッセージID
        int untnCd = NullValueConstants.INT_NULL; // 運転モードCD
        String opeCtrlResult = ""; // 結果（運転情報）
        String temptCtrlResult = ""; // 結果（温度設定値）

        ArrayList dspJyotaiList = new ArrayList();
        dspJyotaiList.add("遠方");
        dspJyotaiList.add("手元");

        // 温度設定情報
        UnitSetupStatGroup temptSetupValGetGroup = null;
        if (temptSetupValMap.get(unitNo) != null) {
            temptSetupValGetGroup = (UnitSetupStatGroup) temptSetupValMap.get(unitNo);
            zoneNo = temptSetupValGetGroup.getZoneNo();
            if (unitNo.substring(unitNo.length() - 2, unitNo.length()).equals("00")) {
                unitNo = "00";
            } else if (unitNo.length() > 2) {
                unitNo = unitNo.substring(unitNo.length() - 2, unitNo.length());
            }
            unit = temptSetupValGetGroup.getUnit();
            untnCd = temptSetupValGetGroup.getUntn();

            // MACS空調制御結果（温度設定値）
            if (macsAirconCtrlTemptRsltGroup != null) {
                for (int i = 0; i < macsAirconCtrlTemptRsltGroup.length; i++) {
                    if (macsAirconCtrlTemptRsltGroup[i].getZoneNo().equals(zoneNo)
                            && macsAirconCtrlTemptRsltGroup[i].getUnitNo().equals(unitNo)) {
                        // 行に対応するMACS空調制御結果がある場合
                        // CWK2-0083 SP 修正開始
//                      if (macsAirconCtrlTemptRsltGroup[i].getKekka().equals("1")) {
                        if (macsAirconCtrlTemptRsltGroup[i].getKekka().equals("2")) {
                            // 結果が（要求中）の場合
                            temptCtrlResult = "要求中";
                            break;
                        } else if (macsAirconCtrlTemptRsltGroup[i].getKekka().equals("1")) {
                        // CWK2-0083 SP 修正終了
                            // 結果が（ＮＧ）の場合
                            temptCtrlResult = "ＮＧ";
                            break;
                        } else {
                            temptCtrlResult = "ＯＫ";
                            break;
                        }
                    }
                }
            }
        }

        // 運転状態情報
        OpeStatGetGroup opeStatGetGroup = null;
        if (opeStatMap.get(unitNo) != null) {
            opeStatGetGroup = (OpeStatGetGroup) opeStatMap.get(unitNo);
            if ("".equals(zoneNo)
                    && opeStatGetGroup.getZoneNo() != null
                    && !"".equals(opeStatGetGroup.getZoneNo())) {
                zoneNo = String.valueOf(Integer.parseInt(opeStatGetGroup.getZoneNo()));
            }
            //CWK2-0174PT2 追加開始
            if (unitNo.length() > 2) {
                unitNo = unitNo.substring(unitNo.length() - 2, unitNo.length());
            }
            //CWK2-0174PT2 追加終了
            unit = opeStatGetGroup.getUnit();
            lTypeSotiFlg = opeStatGetGroup.getLTypeSotiFlg();
            opeMessageId = opeStatGetGroup.getOpeMessageId();

            // MACS空調制御結果（運転状態）
            if (macsAirconCtrlOpeRsltGroup != null) {
                for (int i = 0; i < macsAirconCtrlOpeRsltGroup.length; i++) {
                    if (macsAirconCtrlOpeRsltGroup[i].getZoneNo().equals(zoneNo)
                            && macsAirconCtrlOpeRsltGroup[i].getUnitNo().equals(unitNo)) {
                        // 行に対応するMACS空調制御結果がある場合
                        // CWK2-0083 SP 修正開始
//                      if (macsAirconCtrlOpeRsltGroup[i].getKekka().equals("1")) {
                        if (macsAirconCtrlOpeRsltGroup[i].getKekka().equals("2")) {
                            // 結果が（要求中）の場合
                            opeCtrlResult = "要求中";
                            break;
                        } else if (macsAirconCtrlOpeRsltGroup[i].getKekka().equals("1")) {
                        // CWK2-0083 SP 修正終了
                            // 結果が（ＮＧ）の場合
                            opeCtrlResult = "ＮＧ";
                            break;
                        } else {
                            opeCtrlResult = "ＯＫ";
                            break;
                        }
                    }
                }
            }
            // CWK2-0174PT2 追加開始
            opeStatMap.remove(unitNo);
            // CWK2-0174PT2 追加終了
        }

        // 運転状態情報：なし、温度設定情報：空調機なし の場合は、行を表示しない
        if (opeStatGetGroup == null
                && (temptSetupValGetGroup != null
                    && "00".equals(temptSetupValGetGroup.getZoneNo())
                    && temptSetupValGetGroup.getJyotaiCd() == 0)) {
            return null;
        }

        //CWK2-0041MA 追加開始
        // 温度設定情報：「ユニット番号」が“00”、「エラーＣＤ」が“正常”以外
        if (temptSetupValGetGroup != null
                && "00".equals(temptSetupValGetGroup.getUnitNo())
                && !"".equals(temptSetupValGetGroup.getZoneKekka())) {
            return null;
        }
        //CWK2-0041MA 追加終了

        MACSAirconRemoteCtrlTableRowGroup tableRowGroup = new MACSAirconRemoteCtrlTableRowGroup(
                        TABLE_COLUMN_SIZE, zoneNo, unitNo, untnCd);

        // ファイル出力する為の、テーブル行グループリストを生成
        List tableRowGroupList = new ArrayList();
        for (int row = 0; row < 2; row++) {
            // 行を生成
            BaseTableRow tableRow = new BaseTableRow(TABLE_COLUMN_SIZE);
            tableRow.setHeight(TABLE_ROW_HEIGHT);
            for (int column = 0; column < TABLE_COLUMN_SIZE; column++) {
                // セルスタイルを作成
                BaseCellStyle cellStyle = new BaseCellStyle();
                //IV-V1-2-1 追加行
                MyBevelBorder cellBorder = null;

                // IV-V1-2-1 削除行
                // セルボーダーサイド
                //int cellBorderSide = 0;

                if (row == 0 && (column == 6 || column == 8)) {
                    // 吸込温度設定値と吹出温度設定値のみ水平位置中央に表示
                    // セルの水平位置を中央に設定
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);
                    // セルの垂直位置を中央に設定
                    cellStyle.setVerticalAlignment(JLabel.CENTER);
                } else {
                    // それ以外は水平位置左詰に表示
                    // セルの水平位置を左側に設定
                    cellStyle.setHorizontalAlignment(JLabel.LEFT);
                    // セルの垂直位置を中央に設定
                    cellStyle.setVerticalAlignment(JLabel.CENTER);
                }

                if (row == 0) {
                    // １行目
                    // 上セルボーダーサイドの設定
                    //IV-V1-2-1 修正行
                    //cellBorderSide = JCTableEnum.BORDERSIDE_TOP;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, false, false, false);
                } else if (row == 1) {
                    // ２行目
                    // 下セルボーダーサイドの設定
                    //IV-V1-2-1 修正行
                    //cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, true, false);
                }
                // 左右セルボーダーサイドの設定
                //IV-V1-2-1 修正開始
                //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
                //                | JCTableEnum.BORDERSIDE_RIGHT;
                cellBorder = new MyBevelBorder(BevelBorder.RAISED, cellBorder.isTopDrawFlag(),
                    false, cellBorder.isBottomDrawFlag(), false);
                //cellStyle.setCellBorderSides(cellBorderSide);
                cellStyle.setBorder(cellBorder);
                //IV-V1-2-1 修正終了

                // セル編集を不可に設定
                cellStyle.setEditable(false);

                tableRow.setCellStyleAt(cellStyle, column);

                if (row == 0) {
                    // １行目
                    switch (column) {

                    case 0:
                        // ゾーン
                        if (!zoneNo.equals("")) {
                            // 半角 ⇒ 全角
                            zoneNo = zoneDispFormat.format(new BigDecimal(zoneNo),
                                            new StringBuffer(), new FieldPosition(0)).toString();
                        }
                        //CWK2-0174PT2 追加開始
                        if (zoneNo.equals("０")) {
                            zoneNo = " ";
                        }
                        //CWK2-0174PT2 追加終了
                        tableRow.setValueAt(zoneNo, column);
                        tableRowGroupList.add(zoneNo);
                        break;

                    case 1:
                        // ユニット
                        if ("00".equals(unitNo)) {
                            // ユニット番号"00"の場合
                            tableRow.setValueAt("", column);
                            tableRowGroupList.add("");
                            break;
                        }
                        if (lTypeSotiFlg == OpeStatGetGroup.LTYPESOTIFLG_ON) {
                            // L型装置の場合
                            // CWK2-0095 PT2 修正開始
//                          if (Integer.parseInt(unitNo) < 10) {
//                              // ユニット番号が1桁の場合
//                              String lTypeUnit1 = unit.substring(0, 10);
//                              String lTypeUnit2 = unit.substring(11, 16);
//                              lTypeUnit2 = StringUtil.leftPadding(lTypeUnit2, SPACE_ZEN, 20);
//                              String lTypeUnit = lTypeUnit1 + "\n" + lTypeUnit2;
//                              tableRow.setValueAt(lTypeUnit, column);
//                          } else {
//                              // ユニット番号が2桁の場合
//                              String lTypeUnit1 = unit.substring(0, 11);
//                              String lTypeUnit2 = unit.substring(12, 17);
//                              lTypeUnit2 = StringUtil.leftPadding(lTypeUnit2, SPACE_ZEN, 22);
//                              String lTypeUnit = lTypeUnit1 + "\n" + lTypeUnit2;
//                              tableRow.setValueAt(lTypeUnit, column);
//                          }
                            String lTypeUnit1 = unit.substring(0, 11);
                            String lTypeUnit2 = unit.substring(12, 17);
                            lTypeUnit2 = StringUtil.leftPadding(lTypeUnit2, SPACE_ZEN, 22);
                            String lTypeUnit = lTypeUnit1 + "\n" + lTypeUnit2;
                            tableRow.setValueAt(lTypeUnit, column);
                            // CWK2-0095 PT2 修正終了
                        } else {
                            // L型装置以外の場合
                            tableRow.setValueAt(unit, column);
                        }
                        tableRowGroupList.add(unit);

                        break;

                    case 2:
                        // 運転状態
                        String untenJyotai = null;
                        //CWK2-0228PT2 修正開始
//                        if (opeStatGetGroup != null) {
//                            if (opeMessageId == null) {
//                                // 運転状態メッセージIDが設定されていない場合
//                                untenJyotai = opeStatGetGroup.getUntenJyotai();
//
//                                if (lTypeSotiFlg == OpeStatGetGroup.LTYPESOTIFLG_ON) {
//                                    // L型装置の場合
//                                    String[] jyotaiArray = untenJyotai.split(SPACE_ZEN);
//                                    String lTypeUntenJyotai = jyotaiArray[0] + "\n" + jyotaiArray[1];
//                                    tableRow.setValueAt(lTypeUntenJyotai, column);
//                                } else {
//                                    // L型装置以外の場合
//                                    tableRow.setValueAt(untenJyotai, column);
//                                }
//                            } else {
//                                // 運転状態メッセージIDが設定されている場合
//                                // エラーメッセージを表示
//                                untenJyotai = MessageHandlerUtil.getMessage(opeMessageId);
//                                tableRow.setValueAt(untenJyotai, column);
//                            }
//                        } else {
//                            // エラーメッセージを表示
//                            //CWK2-0011SP 修正開始
//                            untenJyotai = MessageHandlerUtil.getMessage(MACSAirconRemoteCtrlDialog.NODATA_INFOMATION);
//                            if (requestLimitFlg) {
//                                // 装置要求数制限オーバーの場合
//                                untenJyotai = MessageHandlerUtil.getMessage(
//                                        MACSAirconRemoteCtrlDialog.REQUEST_LIMIT_OVER_INFOMATION);
//                            } else {
//                                untenJyotai = MessageHandlerUtil.getMessage(
//                                        MACSAirconRemoteCtrlDialog.NODATA_INFOMATION);
//                            }
//                            //CWK2-0011SP 修正終了
//                            tableRow.setValueAt(untenJyotai, column);
//                        }

                        if (opeStatGetInfo.getOpeStatKomokuKekka()
                                == IOpeStatGetInfo.OPESTATKOMOKU_KEKKA_ARI
                                && !MACSAirconRemoteCtrlInitScrDispReplyMsgBO.MACSSOTIKBN_3.equals(macsSotiKbn)) {
                            if (opeStatGetGroup != null) {
                                if (opeMessageId == null) {
                                    // 運転状態メッセージIDが設定されていない場合
                                    untenJyotai = opeStatGetGroup.getUntenJyotai();

                                    if (lTypeSotiFlg == OpeStatGetGroup.LTYPESOTIFLG_ON) {
                                        // L型装置の場合
                                        String[] jyotaiArray = untenJyotai.split(SPACE_ZEN);
                                        String lTypeUntenJyotai = jyotaiArray[0] + "\n" + jyotaiArray[1];
                                        tableRow.setValueAt(lTypeUntenJyotai, column);
                                    } else {
                                        // L型装置以外の場合
                                        tableRow.setValueAt(untenJyotai, column);
                                    }
                                } else {
                                    // 運転状態メッセージIDが設定されている場合
                                    // エラーメッセージを表示
                                    untenJyotai = MessageHandlerUtil.getMessage(opeMessageId);
                                    tableRow.setValueAt(untenJyotai, column);
                                }
                            } else {
                                // エラーメッセージを表示
                                //CWK2-0011SP 修正開始
//                              untenJyotai = MessageHandlerUtil.getMessage(
//                                    MACSAirconRemoteCtrlDialog.NODATA_INFOMATION);
                                if (requestLimitFlg) {
                                    // 装置要求数制限オーバーの場合
                                    untenJyotai = MessageHandlerUtil.getMessage(
                                            MACSAirconRemoteCtrlDialog.REQUEST_LIMIT_OVER_INFOMATION);
                                } else {
                                    untenJyotai = MessageHandlerUtil.getMessage(
                                            MACSAirconRemoteCtrlDialog.NODATA_INFOMATION);
                                }
                                //CWK2-0011SP 修正終了
                                tableRow.setValueAt(untenJyotai, column);
                            }
                        }
                        //CWK2-0228PT2 修正終了
                        tableRowGroupList.add(untenJyotai);
                        break;

                    case 3:
                        // 遠隔制御項目(コンボボックス)
                        if (opeStatGetGroup != null) {

                            if (opeMessageId == null
                                    && !MACSAirconRemoteCtrlInitScrDispReplyMsgBO.MACSSOTIKBN_3.equals(macsSotiKbn)) {
                                // 運転状態メッセージIDが設定されていない
                                // かつＭＡＣＳ３装置でない場合
                                int jyotaiCd = NullValueConstants.INT_NULL;
                                if (temptSetupValGetGroup != null) {
                                    // 状態情報ＣＤ
                                    jyotaiCd = temptSetupValGetGroup.getJyotaiCd();
                                }

                                String untenJyotaiKomokuCd = opeStatGetGroup.getUntenJyotaiKomokuCd();
                                String dispTargetSeigyoKomokuCd = null;
                                for (int i = 0; i < opeStatKomokuGroup.length; i++) {
                                    if ((opeStatKomokuGroup[i].getUntenJyotaiKomokuCd()).equals(untenJyotaiKomokuCd)) {
                                        // 運転状態情報.運転状態項目CD = 運転状態項目情報.運転状態項目CD の場合
                                        // 表示対象遠隔制御項目CDの取得
                                        dispTargetSeigyoKomokuCd = opeStatKomokuGroup[i].getDispTargetSeigyoKomokuCd();
                                    }
                                }
                                // L型装置識別フラグ
                                lTypeSotiFlg = opeStatGetGroup.getLTypeSotiFlg();
                                // 遠隔制御項目コンボボックスを生成
                                //CWK2-0174PT2 修正開始
//                                BaseComboBox comboBoxRemoteCtrl = getComboBoxRemoteCtrl(
//                                                unitNo, jyotaiCd, lTypeSotiFlg,
//                                                dispTargetSeigyoKomokuCd);
                                BaseComboBox comboBoxRemoteCtrl = getComboBoxRemoteCtrl(
                                        unitNo, zoneNo, jyotaiCd, lTypeSotiFlg,
                                        dispTargetSeigyoKomokuCd);
                                //CWK2-0174PT2 修正終了

                                // CWK2-0083 SP 追加開始
                                if (opeStatCtrlReqSts || temptSetupCtrlReqSts) {
                                    // 要求中が存在する場合
                                    comboBoxRemoteCtrl.setEnabled(false);
                                }
                                // CWK2-0083 SP 追加終了

                                // パネルの上に配置
                                BasePanel panel = new BasePanel();
                                panel.setLayout(null);
                                panel.setOpaque(false);
                                panel.add(comboBoxRemoteCtrl);
                                tableRow.setValueAt(panel, column);
                                tableRowGroup.setRemoteCtrlComboBox(comboBoxRemoteCtrl);
                                tableRowGroupList.add(comboBoxRemoteCtrl);
                            } else {
                                tableRow.setValueAt("", column);
                                tableRowGroupList.add("");
                            }

                        } else {
                            tableRow.setValueAt("", column);
                            tableRowGroupList.add("");
                        }
                        break;

                    case 4:
                        // 実行結果
                        //CWK2-0228PT2 修正開始
//                        if ("ＮＧ".equals(opeCtrlResult)) {
//                            tableRow.setValueAt(opeCtrlResult, column);
//                        // CWK2-0083 SP 追加開始
//                        } else if ("要求中".equals(opeCtrlResult)) {
//                            tableRow.setValueAt(opeCtrlResult, column);
//                        // CWK2-0083 SP 追加終了
//                        }

                        if (opeStatGetInfo.getOpeStatKomokuKekka()
                                == IOpeStatGetInfo.OPESTATKOMOKU_KEKKA_ARI
                                && !MACSAirconRemoteCtrlInitScrDispReplyMsgBO.MACSSOTIKBN_3.equals(macsSotiKbn)) {
                            if ("ＮＧ".equals(opeCtrlResult)) {
                                tableRow.setValueAt(opeCtrlResult, column);
                            // CWK2-0083 SP 追加開始
                            } else if ("要求中".equals(opeCtrlResult)) {
                                tableRow.setValueAt(opeCtrlResult, column);
                            // CWK2-0083 SP 追加終了
                            }
                        }
                        //CWK2-0228PT2 修正終了
                        tableRowGroupList.add(opeCtrlResult);
                        break;

                    case 5:
                        // 状態情報
                        String jyotai = null;
                        if (temptSetupValGetGroup != null && !"00".equals(unitNo)) {
                            jyotai = temptSetupValGetGroup.getJyotai();
                        } else {
                            // エラーメッセージを表示
                            jyotai = MessageHandlerUtil.getMessage(MACSAirconRemoteCtrlDialog.NODATA_INFOMATION);
                        }
                        tableRow.setValueAt(jyotai, column);
                        tableRowGroupList.add(jyotai);

                        break;

                    case 6:
                        // 吸込温度・設定値
                        String ondoSetS = null;
                        if (temptSetupValGetGroup != null && !"00".equals(unitNo)
                                && dspJyotaiList.contains(temptSetupValGetGroup.getJyotai())) {
                            ondoSetS = StringUtil.toEmptyString(temptSetupValGetGroup.getOndoSetS());
                            if (!ondoSetS.trim().equals("")) {
                                ondoSetS = formatTemptvalue(ondoSetS);
                                ondoSetS = temptDispFormat.format(new BigDecimal(ondoSetS),
                                                new StringBuffer(), new FieldPosition(0)).toString();
                            }
                        }
                        tableRow.setValueAt(ondoSetS, column);
                        tableRowGroupList.add(ondoSetS);
                        break;

                    case 7:
                        // 吸込温度・設定(スピナー)
                        if (temptSetupValGetGroup != null && !"00".equals(unitNo)
                                && dspJyotaiList.contains(temptSetupValGetGroup.getJyotai())) {
                            ondoSetS = StringUtil.toEmptyString(temptSetupValGetGroup.getOndoSetS());
                            if (!ondoSetS.trim().equals("")) {
                                ondoSetS = formatTemptvalue(ondoSetS);
                                String lowlim = null;
                                String higlim = null;
                                if (temptSetupManageGroup != null) {
                                    for (int i = 0; i < temptSetupManageGroup.length; i++) {
                                        if (temptSetupManageGroup[i].getSuHuFlg() == SuHuFlgConstants.IN) {
                                            // 吸込の場合
                                            lowlim = formatTemptvalue(temptSetupManageGroup[i].getLowlim());
                                            higlim = formatTemptvalue(temptSetupManageGroup[i].getHiglim());
                                        }
                                    }
                                } else {
                                    lowlim = ondoSetS;
                                    higlim = ondoSetS;
                                }
                                // 吸込温度・設定スピナーを生成
                                //CWK2-0174PT2 修正開始
//                                OperationSpinner spinnerSuikomi = getSpinnerSuikomi(
//                                                unitNo, ondoSetS, lowlim, higlim, untnCd);
                                OperationSpinner spinnerSuikomi = getSpinnerSuikomi(
                                        unitNo, zoneNo, ondoSetS, lowlim, higlim, untnCd);
                                // 運転モード
                                if (temptSetupValGetGroup.getUntn() != SuHuFlgConstants.IN
                                        // CWK2-0083 SP 修正開始
//                                      || temptSetupValGetGroup.getJyotaiCd() != JotaiCdConstants.REMOTE) {
                                        || temptSetupValGetGroup.getJyotaiCd() != JotaiCdConstants.REMOTE
                                        || opeStatCtrlReqSts
                                        || temptSetupCtrlReqSts) {
                                        // CWK2-0083 SP 修正終了
                                    // （吸込優先モード）以外の場合
                                    spinnerSuikomi.setEnabled(false);
                                }

                                // パネルの上に配置
                                BasePanel panel = new BasePanel();
                                panel.setLayout(null);
                                panel.setOpaque(false);
                                panel.add(spinnerSuikomi);
                                tableRow.setValueAt(panel, column);
                                tableRowGroup.setSuikomiSpinner(spinnerSuikomi);
                                tableRowGroupList.add(spinnerSuikomi);
                            } else {
                                tableRow.setValueAt("", column);
                                tableRowGroupList.add("");
                            }
                        } else {
                            tableRow.setValueAt("", column);
                            tableRowGroupList.add("");
                        }

                        break;

                    case 8:
                        // 吹出温度・設定値
                        String ondoSetH = null;
                        if (temptSetupValGetGroup != null && !"00".equals(unitNo)
                                && dspJyotaiList.contains(temptSetupValGetGroup.getJyotai())) {
                            if (!MACSAirconRemoteCtrlInitScrDispReplyMsgBO.MACSSOTIKBN_3.equals(macsSotiKbn)) {
                                ondoSetH = StringUtil.toEmptyString(temptSetupValGetGroup.getOndoSetH());
                                if (ondoSetH != null && !ondoSetH.trim().equals("")) {
                                    ondoSetH = formatTemptvalue(ondoSetH);
                                    ondoSetH = temptDispFormat.format(
                                                    new BigDecimal(ondoSetH),
                                                    new StringBuffer(), new FieldPosition(0)).toString();
                                } else {
                                    ondoSetH = "";
                                }
                            } else {
                                ondoSetH = "－";
                            }
                        } else {
                            ondoSetH = "";
                        }
                        tableRow.setValueAt(ondoSetH, column);
                        tableRowGroupList.add(ondoSetH);

                        break;

                    case 9:
                        // 吹出温度・設定(スピナー)
                        if (temptSetupValGetGroup != null && !"00".equals(unitNo)
                                && dspJyotaiList.contains(temptSetupValGetGroup.getJyotai())) {
                            if (!MACSAirconRemoteCtrlInitScrDispReplyMsgBO.MACSSOTIKBN_3.equals(macsSotiKbn)) {
                                ondoSetH = StringUtil.toEmptyString(temptSetupValGetGroup.getOndoSetH());
                                if (!ondoSetH.trim().equals("")) {
                                    ondoSetH = formatTemptvalue(ondoSetH);
                                    String lowlim = null;
                                    String higlim = null;
                                    if (temptSetupManageGroup != null) {
                                        for (int i = 0; i < temptSetupManageGroup.length; i++) {
                                            if (temptSetupManageGroup[i].getSuHuFlg() == SuHuFlgConstants.OUT) {
                                                // 吹出の場合
                                                lowlim = formatTemptvalue(temptSetupManageGroup[i].getLowlim());
                                                higlim = formatTemptvalue(temptSetupManageGroup[i].getHiglim());
                                            }
                                        }
                                    } else {
                                        lowlim = ondoSetH;
                                        higlim = ondoSetH;
                                    }

                                    // 吹出温度・設定スピナーを生成
                                    //CWK2-0174PT2 修正開始
//                                    OperationSpinner spinnerHukidashi = getSpinnerHukidashi(
//                                                    unitNo, ondoSetH, lowlim, higlim,
//                                                    untnCd);
                                    OperationSpinner spinnerHukidashi = getSpinnerHukidashi(
                                            unitNo, zoneNo, ondoSetH, lowlim, higlim, untnCd);
                                    //CWK2-0174PT2 修正終了
                                    // 運転モード
                                    if (temptSetupValGetGroup.getUntn() != SuHuFlgConstants.OUT
                                            // CWK2-0083 SP 修正開始
//                                          || temptSetupValGetGroup.getJyotaiCd() != JotaiCdConstants.REMOTE) {
                                            || temptSetupValGetGroup.getJyotaiCd() != JotaiCdConstants.REMOTE
                                            || opeStatCtrlReqSts
                                            || temptSetupCtrlReqSts) {
                                            // CWK2-0083 SP 修正終了
                                        // （吹出優先モード）以外の場合
                                        spinnerHukidashi.setEnabled(false);
                                    }

                                    // パネルの上に配置
                                    BasePanel panel = new BasePanel();
                                    panel.setLayout(null);
                                    panel.setOpaque(false);
                                    panel.add(spinnerHukidashi);
                                    tableRow.setValueAt(panel, column);
                                    tableRowGroup.setHukidashiSpinner(spinnerHukidashi);
                                    tableRowGroupList.add(spinnerHukidashi);
                                } else {
                                    tableRow.setValueAt("", column);
                                    tableRowGroupList.add("");
                                }
                            } else {
                                tableRow.setValueAt("", column);
                                tableRowGroupList.add("");
                            }
                        } else {
                            tableRow.setValueAt("", column);
                            tableRowGroupList.add("");
                        }

                        break;

                    case 10:
                        // 実行結果
                        if ("ＮＧ".equals(temptCtrlResult)) {
                            tableRow.setValueAt(temptCtrlResult, column);
                        // CWK2-0083 SP 追加開始
                        } else if ("要求中".equals(temptCtrlResult)) {
                            tableRow.setValueAt(temptCtrlResult, column);
                        // CWK2-0083 SP 追加終了
                        }
                        tableRowGroupList.add(temptCtrlResult);

                        break;
                    default:
                    }
                }
            }
            // 行グループに行を追加
            tableRowGroup.addTableRow(tableRow);
        }
        // 行グループにテーブル行グループリストを設定
        tableRowGroup.setTableRowGroupList(tableRowGroupList);

        return tableRowGroup;
    }


    /**
     * <p>[概 要] 遠隔制御項目コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param unitNo ユニット番号
     * @param zoneNo ゾーン番号
     * @param jyotaiCd 状態情報ＣＤ
     * @param lTypeSotiFlg L型装置識別フラグ
     * @param dispTargetSeigyoKomokuCd 表示対象遠隔制御項目CD
     * @return 遠隔制御項目コンボボックス
     */
    //CWK2-0174PT2 修正開始
//    private BaseComboBox getComboBoxRemoteCtrl(String unitNo, int jyotaiCd, int lTypeSotiFlg,
//                    String dispTargetSeigyoKomokuCd) {
    private BaseComboBox getComboBoxRemoteCtrl(String unitNo, String zoneNo, int jyotaiCd, int lTypeSotiFlg,
            String dispTargetSeigyoKomokuCd) {
    //CWK2-0174PT2 修正終了

        // 遠隔制御項目コンボボックスの生成
        BaseComboBox comboBoxRemoteCtrl = new BaseComboBox() {

            public void updateUI() {

                setUI(new MetalComboBoxUI());
            }
        };

        //CWK2-0228PT2 修正開始
        if (opeStatGetInfo.getOpeStatKomokuKekka()
                == IOpeStatGetInfo.OPESTATKOMOKU_KEKKA_ARI
                && !MACSAirconRemoteCtrlInitScrDispReplyMsgBO.MACSSOTIKBN_3.equals(macsSotiKbn)) {

            // リスナーの登録
            comboBoxRemoteCtrl.addItemListener(new ItemListener() {

                public void itemStateChanged(ItemEvent e) {

                    // アイテム選択時
                    if (e.getStateChange() == ItemEvent.DESELECTED) {
                        //CWK2-0174PT2 修正開始
//                        // 実行ボタン活性有無フラグ(有)
//                        executionBtnEnabledUmFlg = true;
//                        // 実行ボタン活性有無フラグにより活性制御
//                        buttonExecution.setEnabled(executionBtnEnabledUmFlg);
                        if (executionBtnPushFlg) {
                            // 実行ボタン活性有無フラグ(無)
                            executionBtnEnabledUmFlg = false;
                        } else {
                            // 実行ボタン活性有無フラグ(有)
                            executionBtnEnabledUmFlg = true;
                        }
                        // 実行ボタン活性有無フラグにより活性制御
                        buttonExecution.setEnabled(executionBtnEnabledUmFlg);
                        //CWK2-0174PT2 修正終了
                    }
                }
            });
            // 位置
            comboBoxRemoteCtrl.setLocation(0, 0);
            // サイズ
            comboBoxRemoteCtrl.setSize(120, 40);
            // 背景色(薄黄色)の設定
            comboBoxRemoteCtrl.setBackground(BaseColorConstants.BACK_TABLE_CELL);

            // データ挿入
            comboBoxRemoteCtrl.addBaseComboBoxItem(new BaseComboBoxItem("－"));

            if (lTypeSotiFlg == OpeStatGetGroup.LTYPESOTIFLG_ON) {
                // L型装置の場合
                for (int i = 0; i < seigyoKomokuGroup.length; i++) {
                    if ((seigyoKomokuGroup[i].getSeigyokomokuVal()).equals("3")
                                    || (seigyoKomokuGroup[i].getSeigyokomokuVal()).equals("4")
                                    || (seigyoKomokuGroup[i].getSeigyokomokuVal()).equals("5")) {
                        comboBoxRemoteCtrl.addBaseComboBoxItem(new BaseComboBoxItem(
                                        seigyoKomokuGroup[i].getSeigyokomoku(),
                                        seigyoKomokuGroup[i].getSeigyokomokuVal()));
                    }
                }
            } else {
                // L型装置以外の場合
                for (int i = 0; i < seigyoKomokuGroup.length; i++) {
                    if ((seigyoKomokuGroup[i].getSeigyokomokuVal()).equals(dispTargetSeigyoKomokuCd)) {
                        comboBoxRemoteCtrl.addBaseComboBoxItem(new BaseComboBoxItem(
                                        seigyoKomokuGroup[i].getSeigyokomoku(),
                                        seigyoKomokuGroup[i].getSeigyokomokuVal()));
                    }
                }
          }

            //CWK2-0174PT2 追加開始
            if (zoneNo.equals(" ")) {
                zoneNo = "0";
            }
            Object newZoneNo = zoneDispFormat.parseObject(zoneNo, new ParsePosition(0));
            zoneNo = newZoneNo.toString();
            unitNo = zoneNo + unitNo;
            //CWK2-0174PT2 追加終了

            // データ取得前選択情報を画面に反映
            String beforeSelectSeigyoKomokuCd = remoteCtrlSetupInfoGetStationMap.getSeigyoKomokuCd(unitNo);
            for (int i = 0; i < comboBoxRemoteCtrl.getItemCount() && i < comboBoxRemoteCtrl.getItemCount(); i++) {
                BaseComboBoxItem item = comboBoxRemoteCtrl.getBaseComboBoxItemAt(i);
                String seigyoKomokuCd = item.getCode();
                if (seigyoKomokuCd.equals(beforeSelectSeigyoKomokuCd)) {
                    comboBoxRemoteCtrl.setSelectedItem(item);
                }
            }
        }
        //CWK2-0228PT2 修正終了
        return comboBoxRemoteCtrl;
    }


    /**
     * <p>[概 要] 吸込温度・設定スピナーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param unitNo ユニット番号
     * @param zoneNo ゾーン番号
     * @param ondoSetS 吸込温度設定値
     * @param lowlim 吸込温度最小値
     * @param higlim 吸込温度最大値
     * @param untnCd 運転モード
     * @return 吸込温度・設定スピナー
     */
    //CWK2-0174PT2 修正開始
//    private OperationSpinner getSpinnerSuikomi(String unitNo, String ondoSetS,
//                    String lowlim, String higlim, int untnCd) {
    private OperationSpinner getSpinnerSuikomi(String unitNo, String zoneNo, String ondoSetS,
            String lowlim, String higlim, int untnCd) {
    //CWK2-0174PT2 修正終了

        // スピナーモデルの生成
        OperationSpinnerModel model = new OperationSpinnerModel(new BigDecimal(ondoSetS),
                        new BigDecimal(lowlim), new BigDecimal(higlim), new BigDecimal(
                                        "0.1"));
        // リスナーの登録
        model.addChangeListener(new ChangeListener() {

            public void stateChanged(ChangeEvent e) {
                // 実行ボタン活性有無フラグ(有)
                executionBtnEnabledUmFlg = true;
                // 実行ボタン活性有無フラグにより活性制御
                buttonExecution.setEnabled(executionBtnEnabledUmFlg);
            }
        });
        // スピナーの生成
        OperationSpinner spinnerSuikomi = new OperationSpinner(model);
        //CWK2-0041MA 修正開始
        // 位置
//        spinnerSuikomi.setLocation(0, 0);
        spinnerSuikomi.setLocation(1, 1);
        // サイズ
//        spinnerSuikomi.setSize(85, 40);
        spinnerSuikomi.setSize(84, 39);
        //CWK2-0041MA 修正終了
        spinnerSuikomi.setFormat(new OperationFormat(null, "℃"));
        spinnerSuikomi.getTextField().setBackground(BaseColorConstants.BACK_TABLE_CELL);
        if (macsSotiKbn == MACSAirconRemoteCtrlInitScrDispReplyMsgBO.MACSSOTIKBN_4
                        && untnCd == UntnCdConstants.OUT_SETTING) {
            // MACS装置区分が"MACSⅣ(4)" かつ 運転モードCDが"吹出し温度設定モード(1)"の場合
            // 制御不可、グレーアウト
            spinnerSuikomi.setEnabled(false);
        }

        //CWK2-0174PT2 追加開始
        if (zoneNo.equals(" ")) {
            zoneNo = "0";
        }
        Object newZoneNo = zoneDispFormat.parseObject(zoneNo, new ParsePosition(0));
        zoneNo = newZoneNo.toString();
        unitNo = zoneNo + unitNo;
        //CWK2-0174PT2 追加終了

        // データ取得前選択情報を画面に反映
        String beforeSelectOndoSetS = remoteCtrlSetupInfoGetStationMap.getOndoSetS(unitNo);
        if (beforeSelectOndoSetS != null) {
            spinnerSuikomi.getTextField().setText(beforeSelectOndoSetS);
        }

        return spinnerSuikomi;
    }


    /**
     * <p>[概 要] 吹出温度・設定スピナーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param unitNo ユニット番号
     * @param zoneNo ゾーン番号
     * @param ondoSetH 吹出温度設定値
     * @param lowlim 吹出温度最小値
     * @param higlim 吹出温度最大値
     * @param untnCd 運転モード
     * @return 吹出温度・設定スピナー
     */
    //CWK2-0174PT2 修正開始
//    private OperationSpinner getSpinnerHukidashi(String unitNo, String ondoSetH,
//                    String lowlim, String higlim, int untnCd) {
    private OperationSpinner getSpinnerHukidashi(String unitNo, String zoneNo, String ondoSetH,
            String lowlim, String higlim, int untnCd) {
    //CWK2-0174PT2 修正終了

        // スピナーモデルの生成
        OperationSpinnerModel model = new OperationSpinnerModel(new BigDecimal(ondoSetH),
                        new BigDecimal(lowlim), new BigDecimal(higlim), new BigDecimal(
                                        "0.1"));
        // リスナーの登録
        model.addChangeListener(new ChangeListener() {

            public void stateChanged(ChangeEvent e) {
                // 実行ボタン活性有無フラグ(有)
                executionBtnEnabledUmFlg = true;
                // 実行ボタン活性有無フラグにより活性制御
                buttonExecution.setEnabled(executionBtnEnabledUmFlg);
            }
        });
        // スピナーの生成
        OperationSpinner spinnerHukidashi = new OperationSpinner(model);
        //CWK2-0041MA 修正開始
        // 位置・サイズ
//        spinnerHukidashi.setLocation(0, 0);
//        spinnerHukidashi.setSize(85, 40);
        spinnerHukidashi.setLocation(1, 1);
        spinnerHukidashi.setSize(84, 39);
        //CWK2-0041MA 修正終了
        spinnerHukidashi.setFormat(new OperationFormat(null, "℃"));
        spinnerHukidashi.getTextField().setBackground(BaseColorConstants.BACK_TABLE_CELL);
        if (macsSotiKbn == MACSAirconRemoteCtrlInitScrDispReplyMsgBO.MACSSOTIKBN_4
                        && untnCd == UntnCdConstants.IN_PRIORITY) {
            // MACS装置区分が"MACSⅣ(4)" かつ 運転モードCDが"吸込み温度設定モード(0)"の場合
            // 制御不可、グレーアウト
            spinnerHukidashi.setEnabled(false);
        }

        //CWK2-0174PT2 追加開始
        if (zoneNo.equals(" ")) {
            zoneNo = "0";
        }
        Object newZoneNo = zoneDispFormat.parseObject(zoneNo, new ParsePosition(0));
        zoneNo = newZoneNo.toString();
        unitNo = zoneNo + unitNo;
        //CWK2-0174PT2 追加終了

        // データ取得前選択情報を画面に反映
        String beforeSelectOndoSetH = remoteCtrlSetupInfoGetStationMap.getOndoSetH(unitNo);
        if (beforeSelectOndoSetH != null) {
            spinnerHukidashi.getTextField().setText(beforeSelectOndoSetH);
        }

        return spinnerHukidashi;
    }


    /**
     * <p>[概 要] ボタンの活性制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void controlButtonActivation() {

        this.setEnabledButtonSort(sortBtnEnabledFlg);
        this.setEnabledButtonFileOutput(fileOutputBtnEnabledFlg);
        this.setEnabledButtonExecution(executionBtnEnabledFlg);
        this.setEnabledButtonClose(closeBtnEnabledFlg);
    }

    //故障管理ID:0000103 削除開始
    ////-------------------------------------------------------------------------
    ///**
    // * <p>[概 要] このコンポーネントで発生するウィンドウイベントを処理します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param e イベント
    // */
    //protected void processWindowEvent(WindowEvent e) {

    //    if (e.getID() == WindowEvent.WINDOW_CLOSING) {
    //        if (MHH.isDebug()) {
    //            MHH.debug("「ＭＡＣＳ空調遠隔制御画面」ウィンドウクローズイベント");
    //        }

    //        // 画面終了処理
    //        finalizeDispScrEvent(false);
    //    }

    //}
    //故障管理ID:0000103 削除終了

    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void initialize() {

        if (MHH.isDebug()) {
            MHH.debug("「ＭＡＣＳ空調遠隔制御画面」初期処理");
        }

        // コンテントペイン
        this.setContentPane(getJContentPane());

        // フォーカス設定
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // CWK2-0008FC 修正開始
        // 「閉じる」ボタン
        order.addOrderComponent(getButtonClose());
        // CWK2-0008FC 修正終了
        // 「並べ替え」ボタン
        order.addOrderComponent(getButtonSort());
        // 「ファイル出力」ボタン
        order.addOrderComponent(getButtonFileOutput());
        // 「実行」ボタン
        order.addOrderComponent(getButtonExecution());
        // CWK2-0008FC 修正開始
//      // 「閉じる」ボタン
//      order.addOrderComponent(getButtonClose());
        // CWK2-0008FC 修正終了
        this.setFocusTraversalPolicy(order);

        // マウスリスナー登録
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
        MACSAirconRemoteCtrlMouseMotionAdapter mouseMotionAdapter = new MACSAirconRemoteCtrlMouseMotionAdapter();
        this.addMouseMotionListener(mouseMotionAdapter);
        // v3_2-365 追加終了

        // タイマー起動中の表示ダイアログメッセージ格納リストを生成
        this.dispDialogMsgList = new ArrayList();

        //CWK2-0042MA 追加開始
        // タイマー起動中の時計情報格納リストを生成
        this.dispDialogTimeList = new ArrayList();
        //CWK2-0042MA 追加終了
    }


    /**
     * <p>[概 要] ビル・設備関連情報を表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillEquipRelInfo ビル・設備関連情報
     */
    void dispBilEquipRelInfo(IBillEquipRelInfo newBillEquipRelInfo) {

        billEquipRelInfo = newBillEquipRelInfo;

        // エリア
        textFieldArea.setText(billEquipRelInfo.getSitenNm());
        // 県域
        textFieldPreRegi.setText(billEquipRelInfo.getEigyoNm());
        // サービスセンタ
        textFieldServiceCenter.setText(billEquipRelInfo.getScNm());
        // ビル
        int blrankCd = billEquipRelInfo.getBlrankCd();
        String blrank = billEquipRelInfo.getBlrank();
        String billNm = billEquipRelInfo.getBillNm();
        if (blrankCd == NullValueConstants.INT_NULL) {
            // ビルランクCDが未設定の場合、ビルランク記号は"－"とする。
            blrank = "－";

        } else {
            if (blrank == null) {
                // ビルランク記号が未設定の場合、ビルランク記号は"？"とする。
                blrank = "？";

            } else if (blrank.equals("　")) {
                // ビルランク記号が"　"の場合、ビルランク記号は""とする。
                blrank = "";
            }
        }
        textFieldBil.setText(blrank + billNm);

        if (blrankCd == NullValueConstants.INT_NULL) {
            // ビルランクコードが未設定の場合、ビルランク記号は”－”とする。
            textFieldBil.setText("－" + billNm);

        } else if (("　").equals(blrank)) {
            // ビルランク記号が”　”の場合、ビルランク記号は””とする。
            textFieldBil.setText(billNm);

        } else if (blrank == null || blrank.equals("")) {
            // ビルランク記号が未設定の場合、ビルランク記号は””とする。
            textFieldBil.setText(billNm);

        } else {
            textFieldBil.setText(blrank + billNm);
        }
        // ビルツールチップテキスト
        StringBuffer bilTooltipText = new StringBuffer();
        bilTooltipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);
        bilTooltipText.append("ビル読み仮名　　：");
        String billKnm = null;
        if (billEquipRelInfo.getBillKnm() != null) {
            billKnm = StringUtil.toEmptyString(billEquipRelInfo.getBillKnm());
        } else {
            billKnm = "－";
        }
        bilTooltipText.append(billKnm);
        bilTooltipText.append("<br>ビル資産管理会社：");
        String sisnkaiBiNm = StringUtil.toEmptyString(billEquipRelInfo.getSisnkaiBiNm());
        bilTooltipText.append(sisnkaiBiNm);
        bilTooltipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);
        textFieldBil.setToolTipText(bilTooltipText.toString());
        // 設備郡
        textFieldEquipGroup.setText(billEquipRelInfo.getSotignNm());
        // フロア
        textFieldFloor.setText(billEquipRelInfo.getFloorNm());
        // 資産管理会社(設備)
        textFieldPortManageComp.setText(billEquipRelInfo.getSisnkaiSoNm());
        // 設備・号器
        String sotNm1 = StringUtil.rtrim(billEquipRelInfo.getSotNm1());
        String sotNm2 = "";
        if (billEquipRelInfo.getSotNm2() != null && !"null".equals(billEquipRelInfo.getSotNm2())) {
            sotNm2 = billEquipRelInfo.getSotNm2();
        }
        String setubi = StringUtil.rightPadding((sotNm1 + SPACE_HAN + sotNm2), SPACE_HAN,
                        62);
        String goki = Integer.toString(billEquipRelInfo.getGoki());
        goki = StringUtil.leftPadding(goki, SPACE_HAN, 4);
        textFieldGouki.setText(setubi + goki);
        // 資産管理事業所
        textFieldPortManageOffice.setText(billEquipRelInfo.getSisnjgshNm());

        // ビル状態１
        int reSikenFlg = billEquipRelInfo.getBillDisp1();
        int keihoMskcFlg = billEquipRelInfo.getBillDisp2();
        if (reSikenFlg == ReSikenFlgConstants.FLAG_ON) {
            // 背景色設定
            labelBilStat1.setBackground(ScreenColorConstants.BACK_INTO_WORK);
            // 文字色設定
            labelBilStat1.setForeground(ScreenColorConstants.CHAR_INTO_WORK);
        } else if (reSikenFlg == ReSikenFlgConstants.FLAG_OFF) {
            // 背景色設定
            labelBilStat1.setBackground(ScreenColorConstants.BACK_INTO_WORK_OFF);
            // 文字色設定
            labelBilStat1.setForeground(ScreenColorConstants.CHAR_INTO_WORK_OFF);
        }
        // ビル状態２
        if (keihoMskcFlg == KeihoMskcFlgConstants.MASK) {
            // 背景色設定
            labelBilStat2.setBackground(ScreenColorConstants.BACK_ALARM_MASK);
            // 文字色設定
            labelBilStat2.setForeground(ScreenColorConstants.CHAR_ALARM_MASK);
        } else if (keihoMskcFlg == KeihoMskcFlgConstants.NOMAL) {
            // 背景色設定
            labelBilStat2.setBackground(ScreenColorConstants.BACK_ALARM_MASK_OFF);
            // 文字色設定
            labelBilStat2.setForeground(ScreenColorConstants.CHAR_ALARM_MASK_OFF);
        }

        // タイトルメッセージの表示
        this.setTilteMessage(billEquipRelInfo.getBillNm(), billEquipRelInfo.getSotNm1(),
                        billEquipRelInfo.getSotNm2(), billEquipRelInfo.getGoki());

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
    }


    /**
     * <p>[概 要] 遠隔制御対象装置情報を表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void dispRemoteCtrlTargetEquipInfo() {

        // 温度設定値取得情報より採取時刻を取得
        String dispTime = "";
        if (temptSetupValGetInfo.getTime() != null) {
            dispTime = TIME_FORMAT.format(temptSetupValGetInfo.getTime());
        }

        // 採取時刻を表示
        textFieldExtrTime.setText(dispTime);
    }


    /**
     * <p>[概 要] 代表点温度情報を表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void dispTemptInfo() {

        // 温度設定値取得情報より代表点温度情報を取得
        DaihyoOndoGroup[] daihyoOndoGroup = temptSetupValGetInfo.getDaihyoOndoGroup();
        int daihyoOndoGroupNum = temptSetupValGetInfo.getDaihyoOndoGroupNum();

        String ondo1 = TEMPT_UNDEFINE;
        String ondo2 = TEMPT_UNDEFINE;
        String ondo3 = TEMPT_UNDEFINE;
        String ondo4 = TEMPT_UNDEFINE;
        String ondo5 = TEMPT_UNDEFINE;

        // 代表点温度情報
        for (int i = 0; i < daihyoOndoGroupNum && i < daihyoOndoGroup.length; i++) {
            String zone = daihyoOndoGroup[i].getZone();
            if (zone.equals(ZoneNoConstants.ZONE1)) {
                // ゾーン１
                ondo1 = daihyoOndoGroup[i].getDaihyoOndo();
            } else if (zone.equals(ZoneNoConstants.ZONE2)) {
                // ゾーン２
                ondo2 = daihyoOndoGroup[i].getDaihyoOndo();
            } else if (zone.equals(ZoneNoConstants.ZONE3)) {
                // ゾーン３
                ondo3 = daihyoOndoGroup[i].getDaihyoOndo();
            } else if (zone.equals(ZoneNoConstants.ZONE4)) {
                // ゾーン４
                ondo4 = daihyoOndoGroup[i].getDaihyoOndo();
            } else if (zone.equals(ZoneNoConstants.ZONE5)) {
                // ゾーン５
                ondo5 = daihyoOndoGroup[i].getDaihyoOndo();
            }
        }

        // ゾーン１
        if (!TEMPT_UNDEFINE.equals(ondo1)) {
            ondo1 = formatTemptvalue(ondo1);
            ondo1 = temptDispFormat.format(
                    new BigDecimal(ondo1),
                    new StringBuffer(),
                    new FieldPosition(0)).toString();
            ondo1 = StringUtil.leftPadding(ondo1, "　", 10);
        }
        textFieldZone1.setText(ondo1);
        // ゾーン２
        if (!TEMPT_UNDEFINE.equals(ondo2)) {
            ondo2 = formatTemptvalue(ondo2);
            ondo2 = temptDispFormat.format(
                    new BigDecimal(ondo2),
                    new StringBuffer(),
                    new FieldPosition(0)).toString();
            ondo2 = StringUtil.leftPadding(ondo2, "　", 10);
        }
        textFieldZone2.setText(ondo2);
        // ゾーン３
        if (!TEMPT_UNDEFINE.equals(ondo3)) {
            ondo3 = formatTemptvalue(ondo3);
            ondo3 = temptDispFormat.format(
                    new BigDecimal(ondo3),
                    new StringBuffer(),
                    new FieldPosition(0)).toString();
            ondo3 = StringUtil.leftPadding(ondo3, "　", 10);
        }
        textFieldZone3.setText(ondo3);
        // ゾーン４
        if (!TEMPT_UNDEFINE.equals(ondo4)) {
            ondo4 = formatTemptvalue(ondo4);
            ondo4 = temptDispFormat.format(
                    new BigDecimal(ondo4),
                    new StringBuffer(),
                    new FieldPosition(0)).toString();
            ondo4 = StringUtil.leftPadding(ondo4, "　", 10);
        }
        textFieldZone4.setText(ondo4);
        // ゾーン５
        if (!TEMPT_UNDEFINE.equals(ondo5)) {
            ondo5 = formatTemptvalue(ondo5);
            ondo5 = temptDispFormat.format(
                    new BigDecimal(ondo5),
                    new StringBuffer(),
                    new FieldPosition(0)).toString();
            ondo5 = StringUtil.leftPadding(ondo5, "　", 10);
        }
        textFieldZone5.setText(ondo5);
    }


    /**
     * <p>[概 要] 「遠隔制御設定」テーブル情報を表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatGetInfo 運転状態取得情報
     * @param newTemptSetupValGetInfo 温度設定値取得情報
     */
    void dispRemoteCtrlSetupTableInfo(IOpeStatGetInfo newOpeStatGetInfo,
                    ITemptSetupValGetInfo newTemptSetupValGetInfo) {

        // CWK2-0219PT2 追加開始
        // テーブルデータを取得
        Object[] rowGroups = tableData.toArray();

        int maxCount = rowGroups.length;
        for (int i = 0; i < maxCount; i++) {
            // 行グループ内にあるスピナーのマウスリリースイベントを発行
            MACSAirconRemoteCtrlTableRowGroup rowGroup = (MACSAirconRemoteCtrlTableRowGroup)rowGroups[i];
            rowGroup.spinnerMouseReleased();
        }
        // CWK2-0219PT2 追加終了

        // 表示データの削除
        //IV-V1-2-1 削除行
        //tableRemoteCtrlSetup.removeAllData();
        // 保持データの削除
        tableData.clear();

        // CWK2-0083 SP 追加開始
        boolean  temptSetupCtrlReqSts = false;  // 制御要求状態（温度設定値）
        boolean  opeStatCtrlReqSts = false;     // 制御要求状態（運転状態）
        // CWK2-0083 SP 追加終了

        // 遠隔制御設定情報マップ(取得常駐処理用)
        if (remoteCtrlSetupInfoGetStationMap == null) {
            remoteCtrlSetupInfoGetStationMap = new MACSAirconRemoteCtrlSetupInfoMap();
        }
        // 運転状態取得情報
        if (newOpeStatGetInfo != null) {
            opeStatGetInfo = newOpeStatGetInfo;
        }
        // 温度設定値取得情報
        if (newTemptSetupValGetInfo != null) {
            temptSetupValGetInfo = newTemptSetupValGetInfo;
        }

        // 情報の表示有無、実行ボタン活性有無の判定
        boolean opeStatDispFlg = false; // 運転状態情報表示フラグ
        boolean temptSetupValDispFlg = false; // 温度設定情報表示フラグ
        int untnKekka = opeStatGetInfo.getUntnKekka();
        if (untnKekka == IOpeStatGetInfo.UNTNKEKKA_NORMAL) {
            opeStatDispFlg = true;
        }
        int ondoKekka = temptSetupValGetInfo.getOndoKekka();
        if (ondoKekka == ITemptSetupValGetInfo.ONDOKEKKA_FLGON) {
            temptSetupValDispFlg = true;
        }

        // 「並び替えボタン」、「ファイル出力ボタン」の活性制御
        if (opeStatDispFlg || temptSetupValDispFlg) {
            // 運転状態情報と温度設定情報がどちらか一方でも表示されている場合
            setEnabledButtonSort(true);
            setEnabledButtonFileOutput(true);
        } else {
            // 上記以外の場合
            setEnabledButtonSort(false);
            setEnabledButtonFileOutput(false);
        }

        // ユニット番号リストを生成
        List unitNoList = new ArrayList();
        List checkList = new ArrayList();
        HashMap opeStatMap = new HashMap();
        HashMap temptSetupValMap = new HashMap();
        int opeStatGetGroupNum = opeStatGetInfo.getOpeStatGetGroupNum();
        int temptSetupValGetGroupNum = temptSetupValGetInfo.getUnitSetupStatGroupNum();
        //CWK2-0041MA 追加開始
        String unitZoneNo = "";
        String opeZoneNo = "";
        //CWK2-0041MA 追加終了
        if (opeStatDispFlg && temptSetupValDispFlg) {
            // 表示対象[運転状態情報, 温度設定情報]
            //CWK2-0174PT2 修正開始
            for (int i = 0; i < opeStatGetGroupNum && i < opeStatGetInfo.getOpeStatGetGroup().length; i++) {
                String unitNo = opeStatGetInfo.getOpeStatGetGroup()[i].getUnitNo();
                //CWK2-0174PT2 追加開始
                String zoneNo = opeStatGetInfo.getOpeStatGetGroup()[i].getZoneNo();
                //CWK2-0174PT2 追加終了
                //CWK2-0041MA 追加開始
                unitZoneNo = String.valueOf(Integer.parseInt(zoneNo));
                //CWK2-0041MA 追加終了
                //CWK2-0174PT2 修正開始
//                if ("00".equals(unitNo)) {
                    // ユニット番号"00"の場合はキー項目に(ゾーン番号)+"00"をキー項目とする
//                    unitNo = unitZoneNo + unitNo;
//                }
                //CWK2-0174PT2 修正終了

                // CWK2-0417 PT 修正開始
                //unitNoList.add(unitNo);
                if (!unitNoList.contains(unitNo)) {
                    unitNoList.add(unitNo);
                }
                // CWK2-0417 PT 修正終了

                // ユニット番号をキーに、運転状態情報をマッピング
                opeStatMap.put(unitNo, opeStatGetInfo.getOpeStatGetGroup()[i]);
            }
            for (int i = 0; i < temptSetupValGetGroupNum
                          && i < temptSetupValGetInfo.getUnitSetupStatGroup().length; i++) {
                String unitNo = temptSetupValGetInfo.getUnitSetupStatGroup()[i].getUnitNo();
                //CWK2-0174PT2 追加開始
                String zoneNo = temptSetupValGetInfo.getUnitSetupStatGroup()[i].getZoneNo();
                //CWK2-0174PT2 追加終了
                //CWK2-0041MA 追加開始
                String errorCd  = temptSetupValGetInfo.getUnitSetupStatGroup()[i].getZoneKekka();
                int uketukeCd = temptSetupValGetInfo.getUnitSetupStatGroup()[i].getUketukeCd();
                opeZoneNo = zoneNo;
                //CWK2-0041MA 追加終了

                //CWK2-0041MA 修正開始
//                if ("00".equals(unitNo)) {
                if ("00".equals(unitNo) && "".equals(errorCd) && uketukeCd != UketukeCdConstants.NORMAL
                        && !unitZoneNo.equals(opeZoneNo)
                        || "00".equals(unitNo) && "".equals(errorCd) && uketukeCd == UketukeCdConstants.NORMAL) {
                    // ユニット番号"00"の場合はキー項目に(ゾーン番号)+"00"をキー項目とする
                    unitNo = zoneNo + unitNo;
                }
                //CWK2-0041MA 修正終了
                //CWK2-0174PT2 修正開始
//                if (!unitNoList.contains(unitNo)) {
//                    unitNoList.add(unitNo);
//                }
                if (!checkList.contains(unitNo) && unitNoList.contains(unitNo)) {
                    checkList.add(unitNo);
                } else {
                    unitNo = zoneNo + unitNo;
                    unitNoList.add(unitNo);
                }
                //CWK2-0174PT2 修正終了
                // ユニット番号をキーに、温度設定情報をマッピング
                temptSetupValMap.put(unitNo,
                                temptSetupValGetInfo.getUnitSetupStatGroup()[i]);
            }
        } else if (opeStatDispFlg && !temptSetupValDispFlg) {
            // 表示対象[運転状態情報]
            for (int i = 0; i < opeStatGetGroupNum && i < opeStatGetInfo.getOpeStatGetGroup().length; i++) {
                String unitNo = opeStatGetInfo.getOpeStatGetGroup()[i].getUnitNo();
                //CWK2-0174PT2 追加開始
                String zoneNo = opeStatGetInfo.getOpeStatGetGroup()[i].getZoneNo();
                unitZoneNo = String.valueOf(Integer.parseInt(zoneNo));
                //CWK2-0174PT2 追加終了

                //CWK2-0174PT2 修正開始
//                if ("00".equals(unitNo)) {
//                    // ユニット番号"00"の場合はキー項目に(ゾーン番号)+"00"をキー項目とする
//                    unitNo = opeStatGetInfo.getOpeStatGetGroup()[i].getZoneNo() + unitNo;
//                }
                // キー項目に(ユニット番号+ゾーン番号)をキー項目とする
                unitNo = unitZoneNo + unitNo;
                //CWK2-0174PT2 修正終了

                // CWK2-0417 PT 修正開始
                //unitNoList.add(unitNo);
                if (!unitNoList.contains(unitNo)) {
                    unitNoList.add(unitNo);
                }
                // CWK2-0417 PT 修正終了
                // ユニット番号をキーに、運転状態情報をマッピング
                opeStatMap.put(unitNo, opeStatGetInfo.getOpeStatGetGroup()[i]);
            }
        } else if (!opeStatDispFlg && temptSetupValDispFlg) {
            // 表示対象[温度設定情報]
            for (int i = 0; i < temptSetupValGetGroupNum
                    && i < temptSetupValGetInfo.getUnitSetupStatGroup().length; i++) {
                String unitNo = temptSetupValGetInfo.getUnitSetupStatGroup()[i].getUnitNo();
                //CWK2-0174PT2 追加開始
                String zoneNo = temptSetupValGetInfo.getUnitSetupStatGroup()[i].getZoneNo();
                //CWK2-0174PT2 追加終了
                //CWK2-0174PT2 修正開始
//                if ("00".equals(unitNo)) {
//                    // ユニット番号"00"の場合はキー項目に(ゾーン番号)+"00"をキー項目とする
//                    unitNo = opeStatGetInfo.getOpeStatGetGroup()[i].getZoneNo() + unitNo;
//                }
                if ("00".equals(unitNo)) {
                    // ユニット番号"00"の場合はキー項目に(ゾーン番号)+"00"をキー項目とする
                    unitNo = zoneNo + unitNo;
                } else {
                    // ユニット番号が"00"以外の場合はキー項目に(ゾーン番号+ユニット番号)をキー項目とする
                    unitNo = zoneNo + unitNo;
                }
                //CWK2-0174PT2 修正終了
                // CWK2-0417 PT 修正開始
                //unitNoList.add(unitNo);
                if (!unitNoList.contains(unitNo)) {
                    unitNoList.add(unitNo);
                }
                // CWK2-0417 PT 修正終了
                // ユニット番号をキーに、温度設定情報をマッピング
                temptSetupValMap.put(unitNo,
                                temptSetupValGetInfo.getUnitSetupStatGroup()[i]);
            }
        }
        // リストの整列
        Collections.sort(unitNoList);

        // CWK2-0083 SP 追加開始
        // MACS空調制御結果（温度設定値）
        if (macsAirconCtrlTemptRsltGroup != null) {
            for (int i = 0; i < macsAirconCtrlTemptRsltGroup.length; i++) {
                // MACS空調制御結果がある場合
                //CWK2-0174PT2 修正開始
//                if (macsAirconCtrlTemptRsltGroup[i].getKekka().equals("2")) {
                if (macsAirconCtrlTemptRsltGroup[i].getKekka().equals("2")
                        || macsAirconCtrlTemptRsltGroup[i].getCtrlReqStatFlg()) {
                //CWK2-0174PT2 修正終了
                    // 結果が（要求中）の場合
                    temptSetupCtrlReqSts = true;
                    break;
                }
            }
        }

        // MACS空調制御結果（運転状態）
        if (macsAirconCtrlOpeRsltGroup != null) {
            for (int i = 0; i < macsAirconCtrlOpeRsltGroup.length; i++) {
                // MACS空調制御結果がある場合
                //CWK2-0174PT2 修正開始
//                if (macsAirconCtrlOpeRsltGroup[i].getKekka().equals("2")) {
                if (macsAirconCtrlOpeRsltGroup[i].getKekka().equals("2")
                        || macsAirconCtrlOpeRsltGroup[i].getCtrlReqStatFlg()) {
                //CWK2-0174PT2 修正終了
                    // 結果が（要求中）の場合
                    opeStatCtrlReqSts = true;
                    break;
                }
            }
        }

        if (temptSetupCtrlReqSts || opeStatCtrlReqSts) {
            ctrlReqStat = true;
        } else {
            ctrlReqStat = false;
        }
        // CWK2-0083 SP 追加終了

        // ユニット数分ループ
        //CWK2-0174PT2 修正開始
        for (int group = 0; group < unitNoList.size(); group++) {

            // ユニット番号リストよりユニット番号を取得
            String unitNo = (String) unitNoList.get(group);
            // 行グループを生成
            // CWK2-0083 SP 修正開始
//          MACSAirconRemoteCtrlTableRowGroup tableRowGroup = createRemoteCtrlSetupTableRowGroup(
//                          unitNo, opeStatMap, temptSetupValMap);
            //CWK2-0041MA 修正開始
//            MACSAirconRemoteCtrlTableRowGroup tableRowGroup = createRemoteCtrlSetupTableRowGroup(
//                    unitNo, opeStatMap, temptSetupValMap, opeStatCtrlReqSts, temptSetupCtrlReqSts);
            if (!"00".equals(unitNo)) {
                MACSAirconRemoteCtrlTableRowGroup tableRowGroup = createRemoteCtrlSetupTableRowGroup(
                                unitNo, opeStatMap, temptSetupValMap, opeStatCtrlReqSts, temptSetupCtrlReqSts);
            // CWK2-0083 SP 修正終了


               if (tableRowGroup != null) {
                    // テーブルに行グループを追加
                    tableRemoteCtrlSetup.compareAdditionTableRowGroup(tableRowGroup);
                    // 保持リストに行グループを追加
                    tableData.add(tableRowGroup);

                    //IV-V1-2-1 追加行
                    // スクロールペインを更新
                    sPane.setViewportView(tableRemoteCtrlSetup);
                }
            }
            //CWK2-0041MA 修正終了
        }

        if (unitNoList.size() != 0) {
            // ソート処理の実行
            sortRemoteCtrlSetupInfo();
        }

        // スクロールバーの現在値を設定
        //IV-V1-2-1 削除行
        //tableRemoteCtrlSetup.getVertSB().setValue(scrollBarValue);
    }


    /**
     * <p>[概 要] メッセージテキストフィールド(ステータスバー)に
     *            メッセージを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージＩＤ
     * @param msgKbn メッセージ設定処理区分
     */
    void dispMessageTxtFld(String messageId, int msgKbn) {

        if (messageId != null) {
            if (messageId.equals(MACSAirconRemoteCtrlDialog.TEMPT_NODATA_INFOMATION)) {
                // 温度情報取得不可(CD00019)の場合は空の場合のみステータスバーを更新する
                if ("".equals(textFieldMessage.getText())) {
                    String message = MessageHandlerUtil.getMessage(messageId);
                    textFieldMessage.setText(message);
                    textFieldMessageKbn = msgKbn;
                }
            } else {
                String message = MessageHandlerUtil.getMessage(messageId);
                textFieldMessage.setText(message);
                textFieldMessageKbn = msgKbn;
            }
        } else {
            textFieldMessage.setText("");
            textFieldMessageKbn = msgKbn;
        }
    }


    /**
     * <p>[概 要] メッセージテキストフィールド(ステータスバー)に
     *            メッセージを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージＩＤ
     * @param message メッセージ
     * @param msgKbn メッセージ設定処理区分
     */
    void dispMessageTxtFld(String messageId, String message, int msgKbn) {

        if (messageId != null) {
            if (messageId.equals(MACSAirconRemoteCtrlDialog.TEMPT_NODATA_INFOMATION)) {
                // 温度情報取得不可(CD00019)の場合は空の場合のみステータスバーを更新する
                if ("".equals(textFieldMessage.getText())) {
                    textFieldMessage.setText(message);
                    textFieldMessageKbn = msgKbn;
                }
            } else {
                textFieldMessage.setText(message);
                textFieldMessageKbn = msgKbn;
            }
        } else {
            textFieldMessage.setText("");
            textFieldMessageKbn = msgKbn;
        }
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
     * <p>[概 要] 遠隔制御開始応答パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRemoteCtrlStartReplyParam 遠隔制御開始応答パラメータ
     */
    void setRemoteCtrlStarReplyParam(
                    IRemoteCtrlStartReplyParam newRemoteCtrlStartReplyParam) {

        remoteCtrlStartReplyParam = newRemoteCtrlStartReplyParam;
    }


    /**
     * <p>[概 要] 画面初期表示応答電文を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reply 画面初期表示応答電文
     */
    void setRemoteCtrlInitScrDispReplyMsgBO(
                    MACSAirconRemoteCtrlInitScrDispReplyMsgBO reply) {

        remoteCtrlInitScrDispReplyMsgBO = reply;

        // 温度設定値情報を設定
        temptSetupManageGroup = reply.getTemptSetupManageGroup();
        // 遠隔制御項目情報を設定
        seigyoKomokuGroup = reply.getSeigyoKomokuGroup();
        // 運転状態項目情報を設定
        opeStatKomokuGroup = reply.getOpeStatKomokuGroup();
        // 運転状態取得常駐処理のタイマー間隔を設定
        opeStatGetTimeInt = reply.getUntnJyotaiSyutokuTimer() * 1000;
        // 温度設定値取得常駐処理のタイマー間隔を設定
        temptSetupValGetTimeInt = reply.getOndoJyohoSyutokuTimer() * 1000;
        // ＭＡＣＳ装置判定区分を設定
        macsSotiKbn = reply.getMacsSotiKbn();

    }


    /**
     * <p>[概 要] 画面終了応答電文を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reply 画面終了応答電文
     */
    void setRemoteCtrlEndScrDispReplyMsgBO(
            MACSAirconRemoteCtrlScrEndReplyMsgBO reply) {

        remoteCtrlScrEndReplyMsgBO = reply;
    }


    /**
     * <p>[概 要] 「並べ替え」ボタンを有効または無効にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg ボタンを有効にする場合は true、そうでない場合は false
     */
    void setEnabledButtonSort(boolean flg) {

        if (buttonSort != null) {
            // 変更前状態を取得
            sortBtnEnabledFlg = buttonSort.isEnabled();
            buttonSort.setEnabled(flg);
        }
    }


    /**
     * <p>[概 要] 「ファイル出力」ボタンを有効または無効にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg ボタンを有効にする場合は true、そうでない場合は false
     */
    void setEnabledButtonFileOutput(boolean flg) {

        if (buttonFileOutput != null) {
            // 変更前状態を取得
            fileOutputBtnEnabledFlg = buttonFileOutput.isEnabled();
            buttonFileOutput.setEnabled(flg);
        }
    }


    /**
     * <p>[概 要] 「実行」ボタンを有効または無効にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg ボタンを有効にする場合は true、そうでない場合は false
     */
    void setEnabledButtonExecution(boolean flg) {

        if (buttonExecution != null) {
            // 変更前状態を取得
            executionBtnEnabledFlg = buttonExecution.isEnabled();
            buttonExecution.setEnabled(flg);
        }
    }


    /**
     * <p>[概 要] 「閉じる」ボタンを有効または無効にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg ボタンを有効にする場合は true、そうでない場合は false
     */
    void setEnabledButtonClose(boolean flg) {

        if (buttonClose != null) {
            // 変更前状態を取得
            closeBtnEnabledFlg = buttonClose.isEnabled();
            buttonClose.setEnabled(flg);
        }
    }


    /**
     * <p>[概 要] 運転状態取得タイマーの開始処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param delay 遅延時間
     */
    //CWK2-0008MA 修正開始
    //void startOpeStatGetTimer() {
    void startOpeStatGetTimer(long delay) {
    //CWK2-0008MA 修正終了

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** 運転状態取得タイマーの開始 *****");
        }

        if (remoteCtrlStartReplyParam != null) {

            // 運転状態取得常駐要求電文の生成
            opeStatGetStationReqMsgBO = new MACSAirconOpeStatGetStationReqMsgBO();
            // 機能ＩＤ
            opeStatGetStationReqMsgBO.setSenderFunctionId(FUNCTION_ID);
            // 機能名
            opeStatGetStationReqMsgBO.setSenderFunctionName(FUNCTION_NAME);
            // 東西ＯＰＣ識別ＣＤ「遠隔制御設定画面引渡パラメータ：東西OPC区分」
            opeStatGetStationReqMsgBO.setOpcSbtCd(raceCP.getOpssbtCd());

            // 監視装置ＩＤ「引渡パラメータ：監視装置ＩＤ」
            opeStatGetStationReqMsgBO.setSotiId(raceCP.getSotiId());
            // セッションＩＤ「未設定」
            opeStatGetStationReqMsgBO.setSessionId(null);
            // 画面ＩＤ「定数：画面ＩＤ」
            opeStatGetStationReqMsgBO.setGamenId(FUNCTION_ID);
            // 保守Ｗｅｂ識別フラグ「"OFF"」
            opeStatGetStationReqMsgBO.setHwebFlg(HWebFlgConstants.FLAG_OFF);
            // 起動元区分「定数：運転状態取得常駐」
            opeStatGetStationReqMsgBO.setStartKbn(MACSAirconOpeStatGetStationReqMsgBO.STARTKBN_OPESTATGETSTATION);
            // 要求管理ＩＤ「画面初期表示応答電文：要求管理ＩＤ」
            opeStatGetStationReqMsgBO.setYoukyukId(remoteCtrlStartReplyParam.getYoukyukId());
            // 運転状態グループＩＤ「画面初期表示応答電文：運転状態グループＩＤ」
            opeStatGetStationReqMsgBO.setUntngId(remoteCtrlInitScrDispReplyMsgBO.getUntngId());
            //CWK2-0011SP 追加開始
            // 要求数制限有無フラグ
            opeStatGetStationReqMsgBO.setRequestLimitFlg(requestLimitFlg);
            //CWK2-0011SP 追加終了
            // CWK2-0168 SI4 追加開始
            // 前回取得日時
            opeStatGetStationReqMsgBO.setBeforeGetTime(beforeGetTime);
            // CWK2-0168 SI4 追加終了
            opeStatGetTimerTask = new MACSAirconOpeStatGetTimerTask(this,
                        opeStatGetStationReqMsgBO);
            //CWK2-0008MA 修正開始
            //opeStatGetTimer.schedule(opeStatGetTimerTask, 0, opeStatGetTimeInt);
            opeStatGetTimer.schedule(opeStatGetTimerTask, delay, opeStatGetTimeInt);
            //CWK2-0008MA 修正終了
            //CWK2-0228PT2 追加開始
            opeStatGetStationReqMsgBO.setOpeStatKomokuKekka(remoteCtrlInitScrDispReplyMsgBO.getOpeStatKomokuKekka());
            //CWK2-0228PT2 追加終了
        }
    }


    /**
     * <p>[概 要] 温度設定値取得タイマーの開始処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param delay 遅延時間
     */
    //CWK2-0008MA 修正開始
    //void startTemptSetupValGetTimer() {
    void startTemptSetupValGetTimer(long delay) {
    //CWK2-0008MA 修正終了

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** 温度設定値取得タイマーの開始 *****");
        }

        // CWK2-0083 SP 追加開始
        if (remoteCtrlStartReplyParam != null) {
        // CWK2-0083 SP 追加終了

        // 温度設定設定値取得常駐要求電文の生成
        temptSetupValGetStationReqMsgBO = new MACSAirconTemptSetupValGetStationReqMsgBO();
        // 機能ＩＤ
        temptSetupValGetStationReqMsgBO.setSenderFunctionId(FUNCTION_ID);
        // 機能名
        temptSetupValGetStationReqMsgBO.setSenderFunctionName(FUNCTION_NAME);
        // 東西ＯＰＣ識別ＣＤ「遠隔制御設定画面引渡パラメータ：東西OPC区分」
        temptSetupValGetStationReqMsgBO.setOpcSbtCd(raceCP.getOpssbtCd());

        // 監視装置ＩＤ「引渡パラメータ：監視装置ＩＤ」
        temptSetupValGetStationReqMsgBO.setSotiId(raceCP.getSotiId());
        // 温度情報グループＩＤ「画面初期表示応答電文：温度情報グループＩＤ」
        temptSetupValGetStationReqMsgBO.setOndgId(remoteCtrlInitScrDispReplyMsgBO.getOndgId());

        // CWK2-0083 SP 追加開始
        // セッションＩＤ「未設定」
        temptSetupValGetStationReqMsgBO.setSessionId(null);
        // 画面ＩＤ「定数：画面ＩＤ」
        temptSetupValGetStationReqMsgBO.setGamenId(FUNCTION_ID);
        // 起動元区分「定数：温度設定設定値取得常駐」
        temptSetupValGetStationReqMsgBO.setStartKbn(MACSAirconOpeStatGetStationReqMsgBO.STARTKBN_TEMPTSETUPVALSTATION);
        // 要求管理ＩＤ「画面初期表示応答電文：要求管理ＩＤ」
        temptSetupValGetStationReqMsgBO.setYoukyukId(remoteCtrlStartReplyParam.getYoukyukId());
        // 前回取得日時
        temptSetupValGetStationReqMsgBO.setBeforeGetTime(beforeGetTime);
        // CWK2-0083 SP 追加終了

        temptSetupValGetTimerTask = new MACSAirconTemptSetupValGetTimerTask(this,
                        temptSetupValGetStationReqMsgBO);
        //CWK2-0008MA 修正開始
//        temptSetupValGetTimer.schedule(temptSetupValGetTimerTask, 0,
//                        temptSetupValGetTimeInt);
        temptSetupValGetTimer.schedule(temptSetupValGetTimerTask, delay,
                temptSetupValGetTimeInt);
        //CWK2-0008MA 修正終了

        // CWK2-0083 SP 追加開始
        }
        // CWK2-0083 SP 追加終了

    }


    /**
     * <p>[概 要] タイマー破棄処理です。</p>
     * <p>[詳 細] 本画面で生成されたタイマーをすべて破棄します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void timerDispose() {

        // 運転状態取得タイマーを破棄
        opeStatGetTimer.cancel();
        // 温度設定値取得タイマーを破棄
        temptSetupValGetTimer.cancel();
    }


    /**
     * <p>[概 要] 遠隔制御設定情報(画面情報)を保持します。</p>
     * <p>[詳 細] 取得常駐処理前の画面情報を保持します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void setRemoteCtrlSetupInfoGetStation() {

        if (remoteCtrlSetupInfoGetStationMap == null) {
            // 遠隔制御設定情報マップ(取得常駐処理用)を生成
            remoteCtrlSetupInfoGetStationMap = new MACSAirconRemoteCtrlSetupInfoMap();
        }

        int rowGroupCnt = 0;
        while (tableRemoteCtrlSetup.getTableRowGroup(rowGroupCnt) != null) {
            // 行グループを取得
            MACSAirconRemoteCtrlTableRowGroup tableRowGroup =
                (MACSAirconRemoteCtrlTableRowGroup) tableRemoteCtrlSetup.getTableRowGroup(rowGroupCnt);
            // ユニット番号を取得
            String unitNo = tableRowGroup.getUnitNo();
            //CWK2-0174PT2 追加開始
            // ゾーン番号を取得
            String zoneNo = tableRowGroup.getZoneNo();
            //CWK2-0174PT2 追加終了

            if (!unitNo.equals("")) {
                String seigyoKomokuCd = null;
                String ondoSetS = null;
                String ondoSetH = null;

                // 行を取得
                IBaseTableRow tableRow = tableRowGroup.getTableRow(0);
                for (int column = 0; column < TABLE_COLUMN_SIZE; column++) {
                    if (tableRow.getValueAt(column) instanceof BasePanel) {
                        BasePanel panel = (BasePanel) tableRow.getValueAt(column);
                        if ((panel.getComponent(0)) instanceof BaseComboBox) {
                            // 遠隔制御項目を取得
                            BaseComboBox comboBoxRemoteCtrl = (BaseComboBox) panel.getComponent(0);
                            seigyoKomokuCd = comboBoxRemoteCtrl.getSelectedCode();

                        } else if ((panel.getComponent(0)) instanceof OperationSpinner) {
                            // 温度設定値を取得
                            OperationSpinner spinner = (OperationSpinner) panel.getComponent(0);
                            if (ondoSetS == null) {
                                // 吸込温度設定値
                                ondoSetS = spinner.getTextField().getText();
                                if (MHH.isDebug()) {
                                    MHH.debug("吸込温度：" + ondoSetS);
                                }
                            } else {
                                // 吹出温度設定値
                                ondoSetH = spinner.getTextField().getText();
                                if (MHH.isDebug()) {
                                    MHH.debug("吹出温度：" + ondoSetS);
                                }
                            }
                        }
                    }
                }

                //CWK2-0174PT2 追加開始
                unitNo = zoneNo + unitNo;
                //CWK2-0174PT2 追加終了
                remoteCtrlSetupInfoGetStationMap.setRemoteCtrlSetupInfoItem(unitNo,
                                seigyoKomokuCd, ondoSetS, ondoSetH);
            }
            rowGroupCnt++;
        }
    }


    /**
     * <p>[概 要] 遠隔制御設定情報(画面情報)を保持します。</p>
     * <p>[詳 細] 一番最後に遠隔制御コンボボックスまたは、温度設定スピナーに正常に格納された値
                  をユニットをキーにマッピングします。</p>
     * <p>[備 考] 実行ボタン押下時の画面情報変更判定に使用します。</p>
     * @param exeBtn 実行ボタン押下フラグ
     * @param seigyoKomokuErr 制御項目なしエラーフラグ
     */
    void setRemoteCtrlSetupInfoActBtnPush(boolean exeBtn, boolean seigyoKomokuErr) {

        if (remoteCtrlSetupInfoActBtnPushMap == null) {
            // 遠隔制御設定情報マップ(実行ボタン押下処理用)を生成
            remoteCtrlSetupInfoActBtnPushMap = new MACSAirconRemoteCtrlSetupInfoMap();
        }

        int rowGroupCnt = 0;
        while (tableRemoteCtrlSetup.getTableRowGroup(rowGroupCnt) != null) {
            // 行グループを取得
            MACSAirconRemoteCtrlTableRowGroup tableRowGroup =
                (MACSAirconRemoteCtrlTableRowGroup) tableRemoteCtrlSetup.getTableRowGroup(rowGroupCnt);
            // ユニット番号を取得
            String unitNo = tableRowGroup.getUnitNo();
            //CWK2-0174PT2 追加開始
            // ゾーン番号を取得
            String zoneNo = tableRowGroup.getZoneNo();
            //CWK2-0174PT2 追加終了

            if (!unitNo.equals("")) {
                String seigyoKomokuCd = null;
                String ondoSetS = null;
                String ondoSetH = null;

                //CWK2-0174PT2 追加開始
                unitNo = zoneNo + unitNo;
                //CWK2-0174PT2 追加終了

                // 行を取得
                IBaseTableRow tableRow = tableRowGroup.getTableRow(0);
                for (int column = 0; column < TABLE_COLUMN_SIZE; column++) {
                    if (tableRow.getValueAt(column) instanceof BasePanel) {
                        BasePanel panel = (BasePanel) tableRow.getValueAt(column);

                        if ((panel.getComponent(0)) instanceof BaseComboBox) {
                            // 遠隔制御項目を取得
                            BaseComboBox comboBoxRemoteCtrl = (BaseComboBox) panel.getComponent(0);
                            if (!seigyoKomokuErr) {
                                // 制御項目なしエラー以外の場合
                                seigyoKomokuCd = comboBoxRemoteCtrl.getSelectedCode();
                            } else {
                                // 制御項目なしエラーの場合
                                seigyoKomokuCd = remoteCtrlSetupInfoActBtnPushMap.getSeigyoKomokuCd(unitNo);
                            }
                        } else if ((panel.getComponent(0)) instanceof OperationSpinner) {
                            // 温度設定値を取得
                            OperationSpinner spinner = (OperationSpinner) panel.getComponent(0);
                            if (ondoSetS == null) {
                                // 吸込温度設定値
                                ondoSetS = spinner.getTextField().getText();
                            } else {
                                // 吹出温度設定値
                                ondoSetH = spinner.getTextField().getText();
                            }
                        }
                    }
                }

                String mappingOndoSetS = null;
                String mappingOndoSetH = null;
                String mappingSeigyoKomokuCd = null;

                if (exeBtn) {
                    // 実行ボタン押下時は変更値で上書きする
                    mappingOndoSetS = ondoSetS;
                    mappingOndoSetH = ondoSetH;
                    mappingSeigyoKomokuCd = seigyoKomokuCd;
                } else {
                    // 画面初期表示時、タイマーによる情報取得時
                    // 既にマッピングされている遠隔制御設定情報を取得
                    mappingOndoSetS = remoteCtrlSetupInfoActBtnPushMap.getOndoSetS(unitNo);
                    mappingOndoSetH = remoteCtrlSetupInfoActBtnPushMap.getOndoSetH(unitNo);
                    mappingSeigyoKomokuCd = remoteCtrlSetupInfoActBtnPushMap.getSeigyoKomokuCd(unitNo);

                    // 未設定の場合のみ値を塗り替えマッピング
                    if (mappingOndoSetS == null) {
                        mappingOndoSetS = ondoSetS;
                    }
                    if (mappingOndoSetH == null) {
                        mappingOndoSetH = ondoSetH;
                    }
                    if (mappingSeigyoKomokuCd == null) {
                        mappingSeigyoKomokuCd = seigyoKomokuCd;
                    }
                }

                remoteCtrlSetupInfoActBtnPushMap.setRemoteCtrlSetupInfoItem(unitNo,
                                mappingSeigyoKomokuCd, mappingOndoSetS, mappingOndoSetH);
            }
            rowGroupCnt++;
        }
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
     * <p>[履 歴] CWK2-0042MA対応により追加。</p>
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
     * <p>[概 要] 親画面を有効または無効にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void setEnabledParentCL() {

        // 呼び出し元が存在している場合
        if (parentCL != null) {
                // 呼び出し元画面に制御を戻す
                parentCL.receiveCancel(this,  this.raceCP.getSotiId());
        }
    }


    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 「ＭＡＣＳ空調遠隔制御画面」独自のダイアログです。</p>
     * @param answer ボタン押下結果
     * @param eventSbtCd イベント種別ＣＤ
     */
    void replyDialogAnswer(int answer, int eventSbtCd) {

        // 初期画面表示イベントの場合
        if (eventSbtCd == MACSAirconRemoteCtrlDialog.EVENTSBTCD_INITSCRDISP) {
            if (answer == DialogConstants.OK_OPTION) {
                // 呼び出し元画面に制御を戻す
                this.setEnabledParentCL();
                // 画面を破棄
                this.dispose();
            }
        }
        // 実行ボタン押下イベントの場合
        if (eventSbtCd == MACSAirconRemoteCtrlDialog.EVENTSBTCD_ACTBUTTONPUSH) {
            if (answer == DialogConstants.YES_OPTION) {
                // 実行ボタン押下強制実行
                executionButtonEvent(true);
            } else if (answer == DialogConstants.NO_OPTION) {
                // タイマーの起動
                //CWK2-0008MA 修正開始
                //startOpeStatGetTimer();
                //startTemptSetupValGetTimer();
                startOpeStatGetTimer(0);
                startTemptSetupValGetTimer(0);
                //CWK2-0008MA 修正開始
            //CWK2-0008MA 追加開始
            } else if (checkNGFlg && answer == DialogConstants.OK_OPTION) {
                // スクロールバーの移動
                //IV-V1-2-1 削除行
                //tableRemoteCtrlSetup.getVertSB().setValue(errorRowScrollVerValue);

                // タイマーの起動
                startOpeStatGetTimer(opeStatGetTimeInt);
                startTemptSetupValGetTimer(temptSetupValGetTimeInt);
                checkNGFlg = false;
            //CWK2-0008MA 追加終了
            }
        }
        // 画面終了イベントの場合
        if (eventSbtCd == MACSAirconRemoteCtrlDialog.EVENTSBTCD_SCREND) {

            if (answer == DialogConstants.YES_OPTION) {
                // 画面終了再処理
                finalizeDispScrEvent(true);
            } else if (answer == DialogConstants.NO_OPTION) {
                // ボタンの活性制御
                this.controlButtonActivation();
            } else if (answer == DialogConstants.OK_OPTION) {
                // タイマーを破棄
                this.timerDispose();
                // 呼び出し元画面に制御を戻す
                this.setEnabledParentCL();
                // 画面を破棄
                this.dispose();
            }
        }
    }


    /**
     * <p>[概 要] スクロールバーの位置を保持します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void setScrollBarValue() {

        //IV-V1-2-1 削除行
        //scrollBarValue = tableRemoteCtrlSetup.getVertSB().getValue();
    }

    /**
     * <p>[概 要] 要求数制限有無フラグを保持します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0011SP対応により追加。</p>
     * @param newRequestLimitFlg 上限チェックフラグ
     */
    void setRequestLimitFlg(boolean newRequestLimitFlg) {

        requestLimitFlg = newRequestLimitFlg;
    }

    /**
     * <p>[概 要] 前回取得日時を保持します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0168SI4対応により追加。</p>
     * @param newBeforeGetTime 前回取得日時
     */
    void setBeforeGetTime(Timestamp newBeforeGetTime) {

        beforeGetTime = newBeforeGetTime;
    }

    //-------------------------------------------------------------------------
    /**
     * <p>[概 要] 遠隔制御設定画面引渡パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentCL 遠隔制御設定画面
     * @param newRaceCP 画面起動時の引渡パラメータ
     */
    public void receiveParentParameter(RemoteCtrlSetupCL newParentCL,
                    IMACSAirconRemoteCtrlReceParamCP newRaceCP) {

        // 呼び出し元画面を設定
        this.parentCL = newParentCL;
        // 画面起動時の引渡しパラメータを設定
        this.raceCP = newRaceCP;
        // 画面タイトルを設定
        this.setTilteMessage(raceCP.getBillNm(), raceCP.getSotNm1(), raceCP.getSotNm2(),
                        raceCP.getGoki());
    }


    /**
     * <p>[概 要] 画面初期表示処理です。</p>
     * <p>[詳 細] 「遠隔制御設定」画面から引き継いだユーザ情報と設備情報を基に画面へ情報を表示します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void displayMACSAirconRemoteCtrl() {

        if (MHH.isDebug()) {
            MHH.debug("「ＭＡＣＳ空調遠隔制御画面」画面初期表示処理");
        }

        // 端末共通情報
        ClientCommonInfo commonInfo = ClientCommonInfo.getInstance();

        // 画面初期表示要求電文の生成
        MACSAirconRemoteCtrlInitScrDispReqMsgBO requestBO = new MACSAirconRemoteCtrlInitScrDispReqMsgBO();
        // 機能ＩＤ
        requestBO.setSenderFunctionId(FUNCTION_ID);
        // 機能名
        requestBO.setSenderFunctionName(FUNCTION_NAME);
        // 東西ＯＰＣ識別フラグ「遠隔制御設定画面引渡パラメータ：東西OPC区分」
        requestBO.setOpcSbtCd(raceCP.getOpssbtCd());

        // 制御用ユーザＩＤ
        requestBO.setCtrlUserId(raceCP.getCtrlUserId());
        // 制御用担当者名
        requestBO.setCtrlUserNm(raceCP.getCtrlUserNm());
        // 制御用会社名称
        requestBO.setCtrlCompNm(raceCP.getCtrlCompNm());
        // 制御用部署名称
        requestBO.setCtrlUserBumnNm(raceCP.getCtrlUserBumnNm());
        // 端末種別名称「端末共通情報：端末種別名称」
        requestBO.setTermKindName(commonInfo.getTermKindName());
        // セッションＩＤ「未設定」
        requestBO.setSessionId(null);
        // 画面ＩＤ「定数：画面ＩＤ ＋ 枝番」
        requestBO.setGamenId(gamenId);
        // 保守Ｗｅｂ識別フラグ「"OFF"」
        requestBO.setHwebFlg(HWebFlgConstants.FLAG_OFF);
        // 起動元区分「定数：画面初期表示」
        requestBO.setStartKbn(MACSAirconRemoteCtrlInitScrDispReqMsgBO.STARTKBN_INITSCRDISP);
        // 監視装置ＩＤ「引渡パラメータ：監視装置ＩＤ」
        requestBO.setSotiId(raceCP.getSotiId());
        // ゾーン番号「"全ゾーン"」
        requestBO.setZoneNo(ZoneNoConstants.ALL);
        // 装置区分ＣＤ
        requestBO.setSotikbnCd(raceCP.getSotikbnCd());

        MACSAirconRemoteCtrlInitScrDispEventThread eventThread = new MACSAirconRemoteCtrlInitScrDispEventThread(
                        this, requestBO);
        eventThread.start();
    }


    /**
     * <p>[概 要] 閉じるボタン押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

        if (MHH.isDebug()) {
            MHH.debug("「ＭＡＣＳ空調遠隔制御画面」閉じるボタン押下処理");
        }

        // 画面終了処理
        finalizeDispScrEvent(false);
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
        this.sortCondInputCP = newSortCondInputCP;
        // ソート処理実行
        sortRemoteCtrlSetupInfo();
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
        //IV-V1-2-1 削除開始
        //contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.CUSTOMER);

        // 設備情報を設定
        //contactListCP.setFloorCd(billEquipRelInfo.getFloorCd());
        //contactListCP.setSotiId(billEquipRelInfo.getSotiId());
        //contactListCP.setGoki(billEquipRelInfo.getGoki());
        // ログ出力
        //if (MHH.isDebug()) {
            //MHH.debug("画面引渡しパラメータ(「連絡配信」→「お客様連絡」→「設備」) [" + contactListCP.toString() + "]");
        //}
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return contactListCP;
        return null;
    }


    /**
     * <p>[概 要] 「連絡配信」→「お客様連絡」→「ビル」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public Object getCustomerBillCP() {
        //IV-V1-2-1 削除開始
        //contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.CUSTOMER);

        // 設備情報を未設定へ変更
        //contactListCP.setFloorCd(NullValueConstants.INT_NULL);
        //contactListCP.setSotiId(null);
        //contactListCP.setGoki(NullValueConstants.INT_NULL);
        // ログ出力
        //if (MHH.isDebug()) {
            //MHH.debug("画面引渡しパラメータ(「連絡配信」→「お客様連絡」→「ビル」) [" + contactListCP.toString() + "]");
        //}
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return contactListCP;
        return null;
    }


    /**
     * <p>[概 要] 「連絡配信」→「F/FE連絡」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public Object getNttFFeCP() {
        //IV-V1-2-1 削除開始
        //contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.NTTFFE_ORGANIZATION);

        // 設備情報を未設定へ変更
        //contactListCP.setFloorCd(NullValueConstants.INT_NULL);
        //contactListCP.setSotiId(null);
        //contactListCP.setGoki(NullValueConstants.INT_NULL);
        // ログ出力
        //if (MHH.isDebug()) {
            //MHH.debug("画面引渡しパラメータ(「連絡配信」→「F/FE連絡」) [" + contactListCP.toString() + "]");
        //}
        //IV-V1-2-1 削除開始
        //IV-V1-2-1 修正行
        //return contactListCP;
        return null;
    }


    /**
     * <p>[概 要] 「連絡配信」→「電力会社連絡」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public Object getEpcCP() {
        //IV-V1-2-1 削除開始
        //contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.EPC);

        // 設備情報を未設定へ変更
        //contactListCP.setFloorCd(NullValueConstants.INT_NULL);
        //contactListCP.setSotiId(null);
        //contactListCP.setGoki(NullValueConstants.INT_NULL);
        // ログ出力
        //if (MHH.isDebug()) {
            //MHH.debug("画面引渡しパラメータ(「連絡配信」→「電力会社連絡」) [" + contactListCP.toString() + "]");
        //}
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return contactListCP;
        return null;

    }


    /**
     * <p>[概 要] 「連絡配信」→「メーカ連絡」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public Object getMakerCP() {
        //IV-V1-2-1 削除開始
        //contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.MAKER);

        // 設備情報を設定
        //contactListCP.setFloorCd(billEquipRelInfo.getFloorCd());
        //contactListCP.setSotiId(billEquipRelInfo.getSotiId());
        //contactListCP.setGoki(billEquipRelInfo.getGoki());
        // ログ出力
        //if (MHH.isDebug()) {
            //MHH.debug("画面引渡しパラメータ(「連絡配信」→「メーカ連絡」) [" + contactListCP.toString() + "]");
        //}
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return contactListCP;
        return null;
    }


    /**
     * <p>[概 要] 「連絡配信」→「調達先」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public ContactListCP getSupplierCP() {
        //IV-V1-2-1 削除開始
        //contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.SUPPLIER);

        // 設備情報を未設定へ変更
        //contactListCP.setFloorCd(NullValueConstants.INT_NULL);
        //contactListCP.setSotiId(null);
        //contactListCP.setGoki(NullValueConstants.INT_NULL);
        // ログ出力
        //if (MHH.isDebug()) {
            //MHH.debug("画面引渡しパラメータ(「連絡配信」→「調達先」) [" + contactListCP.toString() + "]");
        //}
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return contactListCP;
        return null;
    }


    /**
     * <p>[概 要] 「連絡配信」→「ビル」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public ContactListCP getBillCP() {
        //IV-V1-2-1 削除開始
        //contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.BILL);

        // 設備情報を未設定へ変更
        //contactListCP.setFloorCd(NullValueConstants.INT_NULL);
        //contactListCP.setSotiId(null);
        //contactListCP.setGoki(NullValueConstants.INT_NULL);
        // ログ出力
        //if (MHH.isDebug()) {
            //MHH.debug("画面引渡しパラメータ(「連絡配信」→「ビル」) [" + contactListCP.toString() + "]");
        //}
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return contactListCP;
        return null;
    }


    /**
     * <p>[概 要] 「連絡配信」→「その他」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public ContactListCP getOtherCP() {
        //IV-V1-2-1 削除開始
        //contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.OTHER);

        // 設備情報を未設定へ変更
        //contactListCP.setFloorCd(NullValueConstants.INT_NULL);
        //contactListCP.setSotiId(null);
        //contactListCP.setGoki(NullValueConstants.INT_NULL);
        // ログ出力
        //if (MHH.isDebug()) {
            //MHH.debug("画面引渡しパラメータ(「連絡配信」→「その他」) [" + contactListCP.toString() + "]");
        //}
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return contactListCP;
        return null;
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
        eventHistorySrchCP.setFloorCd(billEquipRelInfo.getFloorCd());
        eventHistorySrchCP.setSotiId(billEquipRelInfo.getSotiId());
        eventHistorySrchCP.setSotignCd(billEquipRelInfo.getSotignCd());
        eventHistorySrchCP.setSisnkaiCd(billEquipRelInfo.getSisnkaiSoCd());
        eventHistorySrchCP.setSisnjgshCd(billEquipRelInfo.getSisnjgshCd());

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
        //IV-V1-2-1 削除開始
        // 表示区分にビルを設定
        //comknowRgltInfoCP
        //.setType(SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_BILL);

        // 監視装置ＩＤを未設定へ変更
        //comknowRgltInfoCP.setSotiId(null);

        //if (MHH.isDebug()) {
            //MHH.debug("保守支援WebB・周知・規制情報受取パラメータ「ビル」：" + comknowRgltInfoCP);
        //}
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return comknowRgltInfoCP;
        return null;
    }


    /**
     * <p>[概 要] 「周知連絡」→「設備」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public IComknowRgltInfoCP getComknowRgltInfoCPEquip() {
        //IV-V1-2-1 削除開始
        // 表示区分に設備を設定
        //comknowRgltInfoCP
        //.setType(SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_EQUIP);

        //if (MHH.isDebug()) {
            //MHH.debug("保守支援WebB・周知・規制情報受取パラメータ「設備」：" + comknowRgltInfoCP);
        //}
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return comknowRgltInfoCP;
        return null;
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
                    messageDialog = new MACSAirconRemoteCtrlDialog(this, null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR,
                            MESSAGE_ID_CONNECT_EXCEPTION, message,
                            MACSAirconRemoteCtrlDialog.EVENTSBTCD_INITVALUE);
                    // ダイアログを表示
                    messageDialog.showDialog();
                    // 表示ダイアログ数を加算
                    increaseDispDialog();
                }
            } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.OPC_ERROR_CD) {
                // メッセージを作成
                String message = MessageHandlerUtil.getMessage(GET_OPC_ERROR);
                if (!checkDispDialogMsg(message)) {
                    // エラーダイアログを生成
                    messageDialog = new MACSAirconRemoteCtrlDialog(this, null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, GET_OPC_ERROR, message,
                            MACSAirconRemoteCtrlDialog.EVENTSBTCD_INITVALUE);
                    // ダイアログを表示
                    messageDialog.showDialog();
                    // 表示ダイアログ数を加算
                    increaseDispDialog();
                }
            } else {
                // III-V1-5-11 追加終了
                // メッセージを作成
                String message = MessageHandlerUtil.getMessage(MACSAirconRemoteCtrlDialog.MESSAGE_ID_EXCEPTION);
    
                if (!checkDispDialogMsg(message)) {
                    // エラーダイアログを生成
                    messageDialog = new MACSAirconRemoteCtrlDialog(this, null,
                                    DialogConstants.BUTTON_KIND_OK,
                                    DialogConstants.MESSAGE_KIND_ERROR,
                                    MACSAirconRemoteCtrlDialog.MESSAGE_ID_EXCEPTION, message,
                                    MACSAirconRemoteCtrlDialog.EVENTSBTCD_INITVALUE);
                    // ダイアログを表示
                    messageDialog.showDialog();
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
        String message = MessageHandlerUtil.getMessage(MACSAirconRemoteCtrlDialog.MESSAGE_ID_EXCEPTION);

        if (!checkDispDialogMsg(message)) {
            // エラーダイアログを生成
            messageDialog = new MACSAirconRemoteCtrlDialog(this, null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR,
                            MACSAirconRemoteCtrlDialog.MESSAGE_ID_EXCEPTION, message,
                            MACSAirconRemoteCtrlDialog.EVENTSBTCD_INITVALUE);
            // ダイアログを表示
            messageDialog.showDialog();
            // 表示ダイアログ数を加算
            increaseDispDialog();
        }

        // ログ出力
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(MACSAirconRemoteCtrlDialog.MESSAGE_ID_EXCEPTION);
        // Exception を付与
        logHelper.setException(e);
        logHelper.writeLog();
    }
    // ▲▲▲ 汎用ポップアップメニュー関連メソッド(パラメータ) ▲▲▲

    /**
     * <p>[概 要] 「遠隔制御設定」テーブルの行をソートするときの比較するクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] J2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.4 $</p>
     * @author 伊藤 正顕
     */
    private final class TableComparator implements Comparator {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: MACSAirconRemoteCtrlCL.java,v 1.4 2017/06/06 04:54:19 soya.suzuki Exp $";


        /**
         * <p>[概 要] 引数のオブジェクトを比較し結果を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param obj1 比較元行グループ
         * @param obj2 比較先行グループ
         * @return 比較結果
         */
        public int compare(Object obj1, Object obj2) {

            MACSAirconRemoteCtrlTableRowGroup group1 = (MACSAirconRemoteCtrlTableRowGroup) obj1;
            MACSAirconRemoteCtrlTableRowGroup group2 = (MACSAirconRemoteCtrlTableRowGroup) obj2;

            HashMap map1 = new HashMap();
            map1.put("01", group1.getZoneNo());
            map1.put("02", group1.getUnitNo());

            HashMap map2 = new HashMap();
            map2.put("01", group2.getZoneNo());
            map2.put("02", group2.getUnitNo());

            int firstSelectedIndex = 1;
            int secondSelectedIndex = 2;
            boolean firstOrderAscending = true;
            boolean secondOrderAscending = true;
            if (sortCondInputCP != null) {
                firstSelectedIndex = sortCondInputCP.getFirstSelectedIndex();
                secondSelectedIndex = sortCondInputCP.getSecondSelectedIndex();
                firstOrderAscending = sortCondInputCP.isFirstOrderAscending();
                secondOrderAscending = sortCondInputCP.isSecondOrderAscending();
            }

            List compCdList1 = new ArrayList();
            List compCdList2 = new ArrayList();
            if (firstSelectedIndex > 0) {
                // 第一ソートキーの設定
                compCdList1.add(map1.get(LIST_ITEM_VALUE[firstSelectedIndex][1]));
                compCdList2.add(map2.get(LIST_ITEM_VALUE[firstSelectedIndex][1]));
            }
            if (secondSelectedIndex > 0) {
                // 第二ソートキーの設定
                compCdList1.add(map1.get(LIST_ITEM_VALUE[secondSelectedIndex][1]));
                compCdList2.add(map2.get(LIST_ITEM_VALUE[secondSelectedIndex][1]));
            }

            if (compCdList1.size() > 0 && compCdList2.size() > 0) {
                // 第一ソートキーで比較
                String compCd11 = (String) compCdList1.get(0);
                String compCd12 = (String) compCdList2.get(0);
                int compRslt1 = compCd11.compareTo(compCd12);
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
                        String compCd21 = (String) compCdList1.get(1);
                        String compCd22 = (String) compCdList2.get(1);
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
                            return compRslt2;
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
     * <p>[概 要] 温度設定値をフォーマットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 温度設定値
     * @return 温度設定値
     */
    private String formatTemptvalue(String value) {

        String result = null;

        if (value != null && !"".equals(value.trim())) {
            BigDecimal bd = new BigDecimal(value);
           result = bd.movePointLeft(1).toString();
        }

        return result;
    }


    /**
     * <p>[概 要] MACS空調制御結果情報（温度設定値）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacsAirconCtrlTemptRsltGroup MACS空調制御結果情報（温度設定値）
     */
    void setMacsAirconCtrlTemptRsltGroup(
            MACSAirconCtrlOpeStatRsltGroup[] newMacsAirconCtrlTemptRsltGroup) {

        macsAirconCtrlTemptRsltGroup = newMacsAirconCtrlTemptRsltGroup;
    }


    /**
     * <p>[概 要] MACS空調制御結果情報（運転状態）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacsAirconCtrlOpeRsltGroup MACS空調制御結果情報（運転状態）
     */
    void setMacsAirconCtrlOpeRsltGroup(
            MACSAirconCtrlOpeStatRsltGroup[] newMacsAirconCtrlOpeRsltGroup) {

        macsAirconCtrlOpeRsltGroup = newMacsAirconCtrlOpeRsltGroup;
    }


    /**
     * <p>[概 要] ユニット設定値情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newUnitSetupStatGroup ユニット設定値情報
     */
    void setUnitSetupStatGroup(
            UnitSetupStatGroup[] newUnitSetupStatGroup) {

        unitSetupStatGroup = newUnitSetupStatGroup;
    }


    /**
     * <p>[概 要] 制御要求状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return 制御要求状態
     */
    public boolean getCtrlReqStat() {

        return ctrlReqStat;
    }


    /**
     * <p>[概 要] 実行ボタン押下フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0174PT2対応により追加。</p>
     * @param newExecutionBtnPushFlg 実行ボタン押下フラグ
     */
    void setExecutionBtnPushFlg(boolean newExecutionBtnPushFlg) {

        executionBtnPushFlg = newExecutionBtnPushFlg;
    }


    /**
     * <p>[概 要] 実行ボタン押下フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0174PT2対応により追加。</p>
     * @return executionBtnPushFlg 実行ボタン押下フラグ
     */
    public boolean getExecutionBtnPushFlg() {

        return executionBtnPushFlg;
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
}
/*
 * $Log: MACSAirconRemoteCtrlCL.java,v $
 * Revision 1.4  2017/06/06 04:54:19  soya.suzuki
 * III-V1-5-10 変更 CDレビュー反映（1.インポート削除箇所に削除コメントを記載）
 *
 */
