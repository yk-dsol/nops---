package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;


import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowEvent;
import java.awt.event.WindowFocusListener;
// CWK2-0047 PT3 追加行
import java.sql.Timestamp;
import java.util.ArrayList;
// IV-V1-2-1 追加開始
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.SwingUtilities;
// IV-V1-2-1 追加終了
//CWK2-0087 FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0259 PT 追加行
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFilterPopupMenu;
// IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
// IV-V1-2-1 変更終了
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.gui.menu.AlarmMaskCP;
import jp.co.ntt_f.ops.client.common.gui.menu.AlarmMaskFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.BilInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.BilInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.CADInfoDispCP;
import jp.co.ntt_f.ops.client.common.gui.menu.CADInfoDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.ComknowRgltInfoCP;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.common.gui.menu.ComknowRgltInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.EquipInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.EquipInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.FixtimeMeasDispFuncCP;
import jp.co.ntt_f.ops.client.common.gui.menu.FixtimeMeasDispFuncFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.IAlarmMaskCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IAlarmMaskFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.IBilInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IBilInfoFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.ICADInfoDispCP;
import jp.co.ntt_f.ops.client.common.gui.menu.ICADInfoDispFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.IComknowRgltInfoCP;
//IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.common.gui.menu.IComknowRgltInfoFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.IEquipInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IEquipInfoFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.IExternalSystemUrlCallBack;
import jp.co.ntt_f.ops.client.common.gui.menu.IFixtimeMeasDispFuncCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IFixtimeMeasDispFuncFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.ISupportInfoSearchCondSetupFilterMenuTarget;
// IV-V1-2-1 追加終了
//III-V2-1 追加開始
import jp.co.ntt_f.ops.client.common.gui.menu.IWorkAlarmJudgeCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IWorkAlarmJudgeFilterMenuTarget;
//III-V2-1 追加終了
import jp.co.ntt_f.ops.client.common.gui.menu.IWorkPlanListDispCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IWorkPlanListDispFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.SupportInfoSearchCondSetupFilterPopupMenuItemCreator;
// IV-V1-2-1 追加終了
//III-V2-1 追加開始
import jp.co.ntt_f.ops.client.common.gui.menu.WorkAlarmJudgeCP;
import jp.co.ntt_f.ops.client.common.gui.menu.WorkAlarmJudgeFilterPopupMenuItemCreator;
//III-V2-1 追加終了
import jp.co.ntt_f.ops.client.common.gui.menu.WorkPlanListDispCP;
//III-V1-5-10 削除行
//import jp.co.ntt_f.ops.client.common.gui.menu.WorkPlanListDispFilterPopupMenuItemCreator;
// CWK2-0259 PT 追加行
import jp.co.ntt_f.ops.client.common.util.misc.MenuIndicatorUtil;
import jp.co.ntt_f.ops.client.common.util.misc.SsoBrowserLauncher;
import jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.accominfodetail.AccomInfoDetailCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.accominfodetail.AccomInfoDetailFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.accominfodetail.IAccomInfoDetailCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.accominfodetail.IAccomInfoDetailFilterMenuTarget;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.bkupequipinfo.bkupequipinfo.BkupEquipInfoCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.bkupequipinfo.bkupequipinfo.BkupEquipInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.bkupequipinfo.bkupequipinfo.IBkupEquipInfoCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.bkupequipinfo.bkupequipinfo.IBkupEquipInfoFilterMenuTarget;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.FunctionNumCheck;
// CWK2-0100 SI4 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonAlarmTermKindInfo;
// CWK2-0173 SI4 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
// CWK2-0259 PT 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.InitialLoadUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.KeihoSibtJudge;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.OpeStatBO;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.OpeStatInfoGetUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.XMLCreator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.XMLCreatorParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.MonitoringRenrakuKbnCdConstants;
//v2_2-04 削除行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp.EngManageInfoDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp.EngManageInfoDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp.IEngManageInfoDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp.IEngManageInfoDispFilterMenuTarget;
//v2_2-04 削除行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail.BilSttnDetailCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail.BilSttnDetailCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail.BilSttnDetailFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail.IBilSttnDetailCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail.IBilSttnDetailFilterMenuTarget;
import jp.co.ntt_f.ops.client.monitoring.monitoring.macroalarmconddisp.macroalarmconddisp.IMacroAlarmCondDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.macroalarmconddisp.macroalarmconddisp.IMacroAlarmCondDispFilterMenuTarget;
import jp.co.ntt_f.ops.client.monitoring.monitoring.macroalarmconddisp.macroalarmconddisp.MacroAlarmCondDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.macroalarmconddisp.macroalarmconddisp.MacroAlarmCondDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailinfodisp.powerfailinfodisp.IPowerfailInfoDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailinfodisp.powerfailinfodisp.IPowerfailInfoDispFilterMenuTarget;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailinfodisp.powerfailinfodisp.PowerfailInfoDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailinfodisp.powerfailinfodisp.PowerfailInfoDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.operation.equipinfoget.checkinfodisp.checkinfodisp.CheckInfoDispCP;
import jp.co.ntt_f.ops.client.operation.equipinfoget.checkinfodisp.checkinfodisp.CheckInfoDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.operation.equipinfoget.checkinfodisp.checkinfodisp.ICheckInfoDispCP;
import jp.co.ntt_f.ops.client.operation.equipinfoget.checkinfodisp.checkinfodisp.ICheckInfoFilterMenuTarget;
import jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfodisp.IOpeStatInfoFilterMenuTarget;
import jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoCP;
import jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.IRegIntMeasDispCP;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.IRegIntMeasDispFilterMenuTarget;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispCP;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCP;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.IContactListFilterMenuTarget;
// CWK2-0290 PT2 追加行
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCL;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCP;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.IEventHistoryFilterMenuTarget;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportEntryCP;
// CWK2-0207 PT2 追加開始
import jp.co.ntt_f.ops.client.support.support.supportbasic.seblexbizmonitortarget.SeBlExbizMonitorTarget1CL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.seblexbizmonitortarget.SeBlExbizMonitorTarget2CL;
// CWK2-0207 PT2 追加終了
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup.ISupportSituationFilterMenuTarget;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup.SupportInfoSearchCondSetupCP;
// CWK2-0047 PT3 修正開始
//import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup.SupportSituationFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup.SupportSituationOnChkFilterPopupMenuItemCreator;
// CWK2-0047 PT3 修正終了
import jp.co.ntt_f.ops.client.support.support.supportcontact.common.IContactListCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.custcontactlistofbill.CustContactListOfBillCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.custcontactlistofequip.CustContactListOfEquipCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.epccontactlist.EPCContactListInitCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.makercontactlist.MakerContactListInitCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.nttffecontactlist.NTTFFEContactListCP;
import jp.co.ntt_f.ops.common.constants.EngineFlgConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
// IV-V1-2-3 追加行
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.ManyMaskFlgConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//v2_2-22 追加行
import jp.co.ntt_f.ops.common.constants.ShindanStateFlgConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
// CWK2-0207 PT2 削除行
//import jp.co.ntt_f.ops.common.constants.TaiocyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.XslFileNameConstants;
// III-V1-5-11 追加行
import jp.co.ntt_f.ops.message.cs.common.SsoBrowserGetOpcSbtCdReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttf.sso.common.SSOConst;
// IV-V1-2-1 削除行
//import com.klg.jclass.table.JCCellPosition;
// v3_2-365 追加開始
// IV-V1-2-1 削除行
//import com.klg.jclass.table.JCTableEnum;
import java.awt.Cursor;
// IV-V1-2-1 追加行
import java.awt.Point;
import jp.co.ntt_f.ops.client.common.constants.SpecialtyInfoReqKindCdConstants;
import jp.co.ntt_f.ops.client.common.util.misc.SpecialtyInfoDispUtil;
//v3_2-365 追加終了
// CWK2-0050 PT3 削除行
//import com.klg.jclass.table.JCTableDataEvent;
// CWK2-0050 PT3 削除行
//import com.klg.jclass.table.JCTableDataListener;

// CWK2-0050 PT3 削除行
//import com.klg.jclass.table.JCTableDataEvent;
// CWK2-0050 PT3 削除行
//import com.klg.jclass.table.JCTableDataListener;

// CWK2-0050 PT3 削除行
//import com.klg.jclass.table.JCTableDataEvent;
// CWK2-0050 PT3 削除行
//import com.klg.jclass.table.JCTableDataListener;

/**
 * <p>[概 要] 警報確認詳細画面の「テーブル」マウスアダプタです。</p>
 * <p>[詳 細] 警報確認詳細画面の「テーブル」でマウスを右クリックされたときにポップアップメニューを表示させます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/03/13 CWK2-0259 PT  対応。<br>
 *            2006/04/13 CWK2-0150 SI4 対応。<br>
 *            2006/04/20 CWK2-0100 SI4 対応。<br>
 *            2006/04/26 CWK2-0090 FC  対応。<br>
 *            2006/04/28 CWK2-0173 SI4 対応。<br>
 *            2006/05/26 CWK2-0054 PT2 対応。<br>
 *            2006/07/06 CWK2-0207 PT2 対応。<br>
 *            2006/07/11 CWK2-0290 PT2 対応。<br>
 *            2006/08/10 CWK2-0047 PT3 対応。<br>
 *            2006/08/24 CWK2-0144 PT2 対応。<br>
 *            2006/08/24 CWK2-0084 FC2 対応。<br>
 *            2006/08/29 CWK2-0087 FC2 対応。<br>
 *            2006/09/06 CWK2-0050 PT3 対応。<br>
 *            2006/12/26 v2_2-04,22 変更。<br>
 *            2007/01/26 v2_2-05 変更。<br>
 *            2007/03/08 SI064 バグ修正。<br>
 *            2008/01/30 v3_2-365 変更。<br>
 *            2012/03/29 II-V1-4 変更。<br>
 *            2017/05/26 III-V1-5-10 変更。<br>
 *            2017/12/06 III-V1-5-11 変更。<br>
 *            2020/02/04 III-V2-1 変更 <br>
 *            2026/02/13 IV-V1-2-1 変更。<br>
 *            2026/02/13 IV-V1-2-3 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 久保 崇
 * @author 2006/03/13 橋本 浩一 CWK2-0259 PT  バグ修正
 * @author 2006/04/13 橋本 浩一 CWK2-0150 SI4 バグ修正
 * @author 2006/04/20 橋本 浩一 CWK2-0100 SI4 バグ修正
 * @author 2006/04/26 橋本 浩一 CWK2-0090 FC  バグ修正
 * @author 2006/04/28 原口 雅則 CWK2-0173 SI4 バグ修正
 * @author 2006/05/26 梶村 健太 CWK2-0054 PT2 バグ修正
 * @author 2006/07/06 原口 雅則 CWK2-0207 PT2 バグ修正
 * @author 2006/07/11 原口 雅則 CWK2-0290 PT2 バグ修正
 * @author 2006/08/10 原口 雅則 CWK2-0047 PT3 バグ修正
 * @author 2006/08/24 原口 雅則 CWK2-0144 PT2 バグ修正
 * @author 2006/08/24 鈴木 加奈 CWK2-0084 FC2 メッセージ変更
 * @author 2006/08/29 鈴木 加奈 CWK2-0087 FC2 メッセージ変更
 * @author 2006/09/06 西村 正英 CWK2-0050 PT3 バグ修正
 * @author 2006/12/26 李 可 v2_2-04,22 変更
 * @author 2007/01/26 李 可 v2_2-05 変更
 * @author 2007/03/08 李 可 SI064 バグ修正
 * @author 2008/01/30 方 頴慧 v3_2-365 変更
 * @author 2012/03/29 水野 陽一 II-V1-4 変更
 * @author 2017/05/26 鈴木 蒼也 III-V1-5-10 変更
 * @author 2017/12/06 陳 ろ III-V1-5-11 変更
 * @author 2020/02/04 鈴木 蒼也 III-V2-1 変更
 * @author 2026/02/13 金 スヒョン IV-V1-2-1 変更
 * @author 2026/02/13 金 スヒョン IV-V1-2-3 変更
 */
final class ConfirmAlarmDetailMouseAdapter extends MouseAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmDetailMouseAdapter.java,v 1.4 2017/06/06 04:12:49 soya.suzuki Exp $";

    /**
     * システム異常の場合のメッセージIDです。
     */
    private static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    // CWK2-0087 FC2 追加開始
    /**
     * ログ用のシステム異常の場合のメッセージIDです。
     */
    private static final String MESSAGE_ID_EXCEPTION_LOG = "LZ00104";
    // CWK2-0087 FC2 追加終了

    /**
     * ＵＲＬ起動処理で失敗した場合のメッセージID
     */
    private static final String MESSAGE_ID_URL_ERROR = "CZ00113";

    // CWK2-0259 PT 追加開始
    /**
     * ログ用のエラーメッセージＩＤ（初期ロード中）です。
     */
    // CWK2-0084 FC2 修正行
    //private static final String MASK_INITIALLOAD_LOG = "CA01013";
    private static final String MASK_INITIALLOAD_LOG = "LA01013";
    // CWK2-0259 PT 追加終了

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
     * 運転状態情報項目名称です。
     */
    private static final String OPESTATINFO_ALL_ITEMS = "全項目";

    /**
     * 処理番号です。
     */
    private static final String OPESTATINFO_SHORI_NO = "00";

    /**
     * 行列の境界値です。
     */
    private static final int ROW_COLUMN_ERROR = -999;

    /**
     * 警報確認詳細画面のインスタンスです。
     */
    ConfirmAlarmDetailCL confirmAlarmDetailCL = null;

    /**
     * コンテキストメニューです。
     */
    private BaseFilterPopupMenu menu = null;

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(ConfirmAlarmDetailMouseAdapter.class);

    // CWK2-0144 PT2 削除開始
    // CWK2-0100 SI4 追加開始
    ///**
    // * 共通の警報・端子種別設定情報を取得します。
    // */
    //private CommonAlarmTermKindInfo comAlarmTermInfo =
    //    CommonAlarmTermKindInfo.getInstance();
    // CWK2-0100 SI4 追加終了
    // CWK2-0144 PT2 削除終了

    /**
     * ダイアログです。
     */
    MonitoringDialog monitoringDialog;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newConfirmAlarmDetailCL 警報確認詳細画面
     */
    ConfirmAlarmDetailMouseAdapter(ConfirmAlarmDetailCL newConfirmAlarmDetailCL) {
        this.confirmAlarmDetailCL = newConfirmAlarmDetailCL;
        this.menu = createFilterPopupMenu(confirmAlarmDetailCL);
        newConfirmAlarmDetailCL
            .addWindowFocusListener(new WindowFocusAdapter(menu));
    }

    /**
     * <p>[概 要] コンポーネント上でマウスがクリックされると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event マウスイベント
     */
    public void mouseClicked(MouseEvent event) {
        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailMouseAdapter.mouseClicked(MouseEvent event): Start");
        }

        // II-V1-4 変更行
        // if (event.getButton() == MouseEvent.BUTTON3) {
        if (event.getModifiers() == MouseEvent.BUTTON3_MASK) {
            // マウスで右クリックされたとき

            if (event.getComponent() instanceof BaseTable) {
                BaseTable table = (BaseTable) event.getComponent();
                // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
                // IV-V1-2-1 変更開始
                // JCCellPosition cp = table.XYToCell(event.getX(), event.getY());
                // int cpRow = cp.row;
                // int cpColumn = cp.column;
                Point pt = event.getPoint();
                int cpRow = table.rowAtPoint(pt);
                int cpColumn = table.columnAtPoint(pt);
                // IV-V1-2-1 変更終了
                if (ROW_COLUMN_ERROR == cpRow || ROW_COLUMN_ERROR == cpColumn) {
                    // CWK2-0050 PT3 追加開始
                    if (menu != null && menu.isShowing()) {
                        menu.setVisible(false);
                    }
                    // CWK2-0050 PT3 追加終了
                    return;
                }
                
                // IV-V1-2-1 追加行
                // JTableにマウスクリックを通知する処理
                if (cpRow < table.getRowCount() && cpRow >= 0 &&
                        cpColumn < table.getColumnCount() && cpColumn >= 0) {
                    
                    // テーブルからデータソースを取得
                    // IV-V1-2-1 変更行
                    // BaseTableDataModel tableDataModel = (BaseTableDataModel) table
                    // .getDataSource();
                    BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getBaseTableDataModel();
                    // マウスで右クリックされたテーブル行のインスタンスを取得
                    // IV-V1-2-1 変更行
                    //IBaseTableRow tableRow = tableDataModel.getTableRow(cpRow);
                    IBaseTableRow tableRow = tableDataModel.getTableRowView(cpRow);
                    // 行が所属する行グループを取得
                    IBaseTableRowGroup group = tableRow.getTableRowGroup();
                    
                    // IV-V1-2-1 追加開始
                    JScrollPane scrollPane = (JScrollPane) SwingUtilities.getAncestorOfClass(JScrollPane.class, table);
                    
                    if(scrollPane != null) {
                        JViewport vp = scrollPane.getViewport();
                        Point pos = vp.getViewPosition();
                    // IV-V1-2-1 追加終了
                        if (group != null && group instanceof ConfirmAlarmDetailRowGroup) {
                            // IV-V1-2-1 追加行
                            table.setSelection(group);
    
                            ConfirmAlarmDetailRowGroup rowGroup = (ConfirmAlarmDetailRowGroup) group;
                            // 対象オブジェクトを作成
                            ConfirmAlarmDetailFilterMenuTarget target = new ConfirmAlarmDetailFilterMenuTarget(rowGroup);
                            // コンテキストメニューを表示
                            menu.show(target, table, event.getX(), event.getY());
                        }
                        // IV-V1-2-1 追加開始
                        SwingUtilities.invokeLater(() ->{
                            vp.setViewPosition(pos);
                        });
                        // IV-V1-2-1 変更終了
                    }
                }
            }
        // v3_2-365 追加開始
        } else if (event.getButton() == MouseEvent.BUTTON1) {
            // マウスで左クリックされたとき

            // ポップアップメニューが表示されていたら消去する
            if ((menu != null) && menu.isShowing()) {
                menu.setVisible(false);
            }

            if (event.getComponent() instanceof BaseTable) {

                BaseTable table = (BaseTable) event.getComponent();
                // IV-V1-2-1 変更開始
                // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
                // JCCellPosition cp = table.XYToCell(event.getX(), event.getY());
                // int cpRow = cp.row;
                // int cpColumn = cp.column;
                Point pt = event.getPoint();
                int cpRow = table.rowAtPoint(pt);
                int cpColumn = table.columnAtPoint(pt);
                // IV-V1-2-1 変更終了
                // IV-V1-2-1 変更行
                //if ((JCTableEnum.NOTFOUND == cpRow) || (JCTableEnum.NOTFOUND == cpColumn)) {
                if (ROW_COLUMN_ERROR == cpRow || ROW_COLUMN_ERROR == cpColumn) {
                    return;
                }
                // IV-V1-2-1 追加開始
                // JTableにマウスクリックを通知する処理
                if (cpRow < table.getRowCount() && cpRow >= 0 &&
                        cpColumn < table.getColumnCount() && cpColumn >= 0) {
                    Object value = table.getValueAt(cpRow, cpColumn);
                    
                    // クリックされたオブジェクトがボタンか否かを判定
                    if (value instanceof JButton) {
                        if(((JButton)value).isVisible()) {
                            ((JButton)value).doClick();
                        }
                    }
                    
                    // テーブルからデータソースを取得
                    BaseTableDataModel tableDataModel1 = (BaseTableDataModel) table.getBaseTableDataModel();
                    // マウスでクリックされたテーブル行のインスタンスを取得
                    IBaseTableRow tableRowGroup1 = tableDataModel1.getTableRowView(cpRow);
                    // 行が所属する行グループを取得
                    IBaseTableRowGroup group1 = tableRowGroup1.getTableRowGroup();

                    JScrollPane scrollPane = (JScrollPane) SwingUtilities.getAncestorOfClass(JScrollPane.class, table);
                  
                    if(scrollPane != null) {
                        JViewport vp = scrollPane.getViewport();
                        Point pos = vp.getViewPosition();
                    
                        if ((group1 != null) && (group1 instanceof ConfirmAlarmDetailRowGroup)) {
                            table.setSelection(group1);
                        }
                        SwingUtilities.invokeLater(() ->{
                            vp.setViewPosition(pos);
                        });
                    }
                }
                // IV-V1-2-1 追加終了
                
                // カーソルが変更されていなければ処理しない
                if (table.getCursor().getType() != Cursor.HAND_CURSOR) {
                    return;
                }

                // テーブルからデータソースを取得
                // IV-V1-2-1 変更行
                //BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getDataSource();
                BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getBaseTableDataModel();
                // マウスでクリックされたテーブル行のインスタンスを取得
                // IV-V1-2-1 変更行
                //IBaseTableRow tableRowGroup = tableDataModel.getTableRow(cpRow);
                IBaseTableRow tableRowGroup = tableDataModel.getTableRowView(cpRow);
                // 行が所属する行グループを取得
                IBaseTableRowGroup group = tableRowGroup.getTableRowGroup();

                if ((group != null) && (group instanceof ConfirmAlarmDetailRowGroup)) {

                    // 端末共通情報を取得
                    ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

                    ConfirmAlarmDetailRowGroup rowGroup = (ConfirmAlarmDetailRowGroup) group;

                    //装置特異情報
                    if ((cpColumn == ConfirmAlarmDetailRowGroup.CELL_EQUIP_TOKUI)
                            && !clientCommonInfo.isCustomerUser()) {
                        // 特異情報管理機能を呼び出す
                        tokuiInfoActionPerformed(rowGroup.getAlarmInfo(), ConfirmAlarmDetailRowGroup.CELL_EQUIP_TOKUI);
                    // 警報特異情報
                    } else if ((cpColumn == ConfirmAlarmDetailRowGroup.CELL_ALARM_TOKUI)
                            && !clientCommonInfo.isCustomerUser()) {
                        // 特異情報管理機能を呼び出す
                        tokuiInfoActionPerformed(rowGroup.getAlarmInfo(), ConfirmAlarmDetailRowGroup.CELL_ALARM_TOKUI);
                    }
                }
            }
        // v3_2-365 追加終了
        // CWK2-0050 PT3 追加開始
        } else {
            if (menu != null && menu.isShowing()) {
                menu.setVisible(false);
            }
        // CWK2-0050 PT3 追加終了
        }
        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailMouseAdapter.mouseClicked(MouseEvent event): End");
        }
    }

    /**
     * <p>[概 要] 特異情報管理機能の呼び出し処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_2-365 新規。</p>
     * @param alarmInfo 警報情報
     * @param type 呼び出し種別
     */
    public void tokuiInfoActionPerformed(ConfirmAlarmDetailAlarmInfo alarmInfo, int type) {
        // 要求種別
        String reqKind = null;
        //東西ＯＰＣ識別ＣＤ
        String opcCd = null;
        int opcDistingCd = confirmAlarmDetailCL.getEandwOpcDistingCd();
        if (opcDistingCd != NullValueConstants.INT_NULL) {
            opcCd = String.valueOf(opcDistingCd);
        }
        //表示対象キー
        String dispTargetKey = null;
        if (type == ConfirmAlarmDetailRowGroup.CELL_EQUIP_TOKUI) {
            //要求種別に2（装置））
            reqKind = SpecialtyInfoReqKindCdConstants.EQUIP_REQCD;
            // 表示対象キー装置ＩＤ
            dispTargetKey = alarmInfo.getSotiId();
        }  else {
           // 要求種別に3（警報)
            reqKind = SpecialtyInfoReqKindCdConstants.KEIHO_REQCD;
            // 表示対象キー発生警報ＩＤ
            dispTargetKey = String.valueOf(alarmInfo.getGenId());
        }
        // 特異情報管理機能の呼び出し処理
        SpecialtyInfoDispUtil.specialtyInfoDisp(reqKind, opcCd, dispTargetKey);
    }

    /**
     * <p>[概 要] フィルタポップアップメニューを作成します。</p>
     * <p>[詳 細] 下記のアイテム表示をサポートします。
     * <ul>
     * <li>「定間隔計測」</li>
     * <li>「運転状態」</li>
     * <li>「診断情報」</li>
     * <li>「ビル状況詳細」</li>
     * <li>「収容情報詳細」</li>
     * <li>「停電情報」</li>
     * <li>「ＥＮＧ情報」</li>
     * <li>「Ｂ系装置情報」</li>
     * <li>「マクロ警報情報」</li>
     * <li>「多発警報設定」</li>
     * <li>「対応状況」→「対応情報表示」</li>
     * <li>「対応状況」→「対応情報発行」</li>
     * <li>「連絡・配信」→「お客様連絡」→「ビル」</li>
     * <li>「連絡・配信」→「お客様連絡」→「設備」</li>
     * <li>「連絡・配信」→「Ｆ／ＦＥ連絡」</li>
     * <li>「連絡・配信」→「電力会社連絡」</li>
     * <li>「連絡・配信」→「メーカ連絡」</li>
     * <li>「連絡・配信」→「調達先」</li>
     * <li>「連絡・配信」→「ビル」</li>
     * <li>「連絡・配信」→「その他」</li>
     * <li>「イベント履歴」→「ビル」</li>
     * <li>「イベント履歴」→「設備」</li>
     * <li>「ビル情報」</li>
     * <li>「設備情報」</li>
     * <li>「警報マスク一覧」</li>
     * <li>「周知連絡」→「ビル」</li>
     * <li>「周知連絡」→「設備」</li>
     * <li>「定時計測」</li>
     * <li>「P-CAD」</li>
     * <li>「作業警報判別」</li>
     * <li>「対応情報検索」</li>
     * </ul>
     * <p>[備 考] 特にありません。</p>
     * @param frame 親フレーム
     * @return 汎用フィルタポップアップメニュー
     */
    private static BaseFilterPopupMenu createFilterPopupMenu(AbstractFrame frame) {

        BaseFilterPopupMenu filterPopupMenu = new BaseFilterPopupMenu();

        // 「定間隔計測」
        filterPopupMenu.addFilterPopupMenuItemCreator(new RegIntMeasDispFilterPopupMenuItemCreator());
        // 「運転状態」
        filterPopupMenu.addFilterPopupMenuItemCreator(new OpeStatInfoFilterPopupMenuItemCreator());
        // 「診断情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new CheckInfoDispFilterPopupMenuItemCreator());
        // 「ビル状況詳細」
        filterPopupMenu.addFilterPopupMenuItemCreator(new BilSttnDetailFilterPopupMenuItemCreator());
        // 「収容情報詳細」
        filterPopupMenu.addFilterPopupMenuItemCreator(new AccomInfoDetailFilterPopupMenuItemCreator());
        // 「停電情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new PowerfailInfoDispFilterPopupMenuItemCreator());
        // 「ＥＮＧ情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new EngManageInfoDispFilterPopupMenuItemCreator());
        // 「Ｂ系装置情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new BkupEquipInfoFilterPopupMenuItemCreator());
        // 「マクロ警報情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new MacroAlarmCondDispFilterPopupMenuItemCreator());
        // 「多発警報設定」
        filterPopupMenu.addFilterPopupMenuItemCreator(new ManyAlarmMaskSetFilterPopupMenuItemCreator());
        // 「対応状況」
        // CWK2-0207 PT2 修正開始
        //filterPopupMenu.addFilterPopupMenuItemCreator(new SupportSituationFilterPopupMenuItemCreator());
        // CWK2-0047 PT3 修正開始
        //filterPopupMenu.addFilterPopupMenuItemCreator(new SupportSituationFilterPopupMenuItemCreator(frame));
        filterPopupMenu.addFilterPopupMenuItemCreator(new SupportSituationOnChkFilterPopupMenuItemCreator(frame));
        // CWK2-0047 PT3 修正終了
        // CWK2-0207 PT2 修正終了
        // IV-V1-2-1 削除開始
        // 「連絡・配信」
        // CWK2-0290 PT2 修正開始
        //filterPopupMenu.addFilterPopupMenuItemCreator(new ContactListFilterPopupMenuItemCreator());
        //filterPopupMenu.addFilterPopupMenuItemCreator(new ContactListFilterPopupMenuItemCreator(frame));
        // CWK2-0290 PT2 修正終了
        // IV-V1-2-1 削除終了
        // 「イベント履歴」
        filterPopupMenu.addFilterPopupMenuItemCreator(new EventHistorySrchFilterPopupMenuItemCreator(frame));
        // 「ビル情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new BilInfoFilterPopupMenuItemCreator());
        // 「設備情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new EquipInfoFilterPopupMenuItemCreator());
        // 「作業計画」
        // III-V1-5-10 削除行
        //filterPopupMenu.addFilterPopupMenuItemCreator(new WorkPlanListDispFilterPopupMenuItemCreator());
        // 「警報マスク一覧」
        filterPopupMenu.addFilterPopupMenuItemCreator(new AlarmMaskFilterPopupMenuItemCreator());
        // IV-V1-2-1 削除開始
        // 「周知連絡」
        //filterPopupMenu.addFilterPopupMenuItemCreator(new ComknowRgltInfoFilterPopupMenuItemCreator());
        // IV-V1-2-1 削除終了
        // 「定時計測」
        filterPopupMenu.addFilterPopupMenuItemCreator(new FixtimeMeasDispFuncFilterPopupMenuItemCreator());
        // 「P-CAD」
        filterPopupMenu.addFilterPopupMenuItemCreator(new CADInfoDispFilterPopupMenuItemCreator());
        // III-V2-1 追加開始
        // 「作業警報判別」
        filterPopupMenu.addFilterPopupMenuItemCreator(new WorkAlarmJudgeFilterPopupMenuItemCreator());
        // III-V2-1 追加終了
        // IV-V1-2-3 追加開始
        // 「対応情報検索」
        filterPopupMenu.addFilterPopupMenuItemCreator(new SupportInfoSearchCondSetupFilterPopupMenuItemCreator());
        // IV-V1-2-3 追加終了

        return filterPopupMenu;
    }

    /**
     * <p>[概 要] データモデルアダプタを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/09/06 CWK2-0050 PT3 対応により削除。</p>
     * @return データモデルアダプタ
     */
//    TableDataAdapter createTableDataListener() {
//        return new TableDataAdapter(this.menu);
//    }

    /**
     * <p>[概 要] マウスがクリックされた対象です。</p>
     * <p>[詳 細] マウスクリックされた警報確認詳細画面の「テーブル」の行が対象となります。<br>
     *            「テーブル」の行をラップしています。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2017/12/06 III-V1-5-11 変更。<br>
     *            2020/02/04 III-V2-1 変更。<br>
     *            2026/02/13 IV-V1-2-3 変更。</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.4 $</p>
     * @author 久保 崇
     * @author 2017/12/06 陳 ろ III-V1-5-11 変更
     * @author 2020/02/04 鈴木 蒼也 III-V2-1 変更
     * @author 2026/02/13 金 スヒョン IV-V1-2-3 変更
     */
    private final class ConfirmAlarmDetailFilterMenuTarget implements
                                    IRegIntMeasDispFilterMenuTarget,        // 定間隔計測
                                    IOpeStatInfoFilterMenuTarget,           // 運転状態
                                    ICheckInfoFilterMenuTarget,             // 診断情報
                                    IBilSttnDetailFilterMenuTarget,         // ビル状況詳細
                                    IAccomInfoDetailFilterMenuTarget,       // 収容情報詳細
                                    IPowerfailInfoDispFilterMenuTarget,     // 停電情報
                                    IEngManageInfoDispFilterMenuTarget,     // ＥＮＧ情報
                                    IBkupEquipInfoFilterMenuTarget,         // Ｂ系装置情報
                                    IMacroAlarmCondDispFilterMenuTarget,    // マクロ警報情報
                                    IManyAlarmMaskSetFilterMenuTarget,      // 多発警報設定
                                    ISupportSituationFilterMenuTarget,      // 対応状況
                                    // IV-V1-2-1 削除行
                                    //IContactListFilterMenuTarget,           // 連絡・配信
                                    IEventHistoryFilterMenuTarget,          // イベント履歴
                                    IBilInfoFilterMenuTarget,               // ビル情報
                                    IEquipInfoFilterMenuTarget,             // 設備情報
                                    IWorkPlanListDispFilterMenuTarget,      // 作業計画
                                    IAlarmMaskFilterMenuTarget,             // 警報マスク一覧
                                    // IV-V1-2-1 削除行
                                    //IComknowRgltInfoFilterMenuTarget,       // 周知連絡
                                    IFixtimeMeasDispFuncFilterMenuTarget,   // 定時計測
                                    ICADInfoDispFilterMenuTarget,           // Ｐ－ＣＡＤ
                                    // III-V2-1 追加開始
                                    IWorkAlarmJudgeFilterMenuTarget,        // 作業警報判別
                                    // III-V2-1 追加終了
                                    IExternalSystemUrlCallBack,              // 他シス連携時コールバック
                                    // IV-V1-2-3 追加行
                                    // 対応情報検索
                                    ISupportInfoSearchCondSetupFilterMenuTarget
                                    {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: ConfirmAlarmDetailMouseAdapter.java,v 1.4 2017/06/06 04:12:49 soya.suzuki Exp $";

        /**
         * 警報確認詳細画面におけるマウスクリックされた行情報です。
         */
        private ConfirmAlarmDetailRowGroup detailRowGroup = null;

        /**
         * 警報確認詳細画面におけるマウスクリックされた行の警報情報です。
         */
        private ConfirmAlarmDetailAlarmInfo alarmInfo = null;

        /**
         * 設備運転状況項目クラスです。
         */
        OpeStatBO opeStatBO = null;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 選択された行のインスタンスから行が保持する警報情報を取得します。</p>
         * @param newDetailRowGroup マウスクリックされた警報確認詳細画面「テーブル」の行
         */
        private ConfirmAlarmDetailFilterMenuTarget(ConfirmAlarmDetailRowGroup newDetailRowGroup) {
            this.detailRowGroup = newDetailRowGroup;
            this.alarmInfo = detailRowGroup.getAlarmInfo();
        }

        /**
         * <p>[概 要] メニューアイテム「定間隔計測」のサブメニューアイテム「ビル」表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「ビル」の表示可能フラグ
         */
        public boolean canVisibleRegIntMeasDispBil() {

            return isVisibleRegIntMeasDisp();
        }

        /**
         * <p>[概 要] 定間隔計測表示画面受取パラメータ「ビル」を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 定間隔計測表示画面受取パラメータ「ビル」
         */
        public IRegIntMeasDispCP getCheckInfoDispCPBil() {

            return createRegIntMeasDispCP(IRegIntMeasDispCP.TYPE_BILL);
        }

        /**
         * <p>[概 要] メニューアイテム「定間隔計測」のサブメニュー「設備」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「設備」の表示可能フラグ
         */
        public boolean canVisibleRegIntMeasDispEquip() {

            return isVisibleRegIntMeasDisp();
        }

        /**
         * <p>[概 要] 定間隔計測表示画面受取パラメータ「設備」を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 定間隔計測表示画面受取パラメータ「設備」
         */
        public IRegIntMeasDispCP getCheckInfoDispCPEquip() {

            // 定間隔計測表示画面の画面間遷移パラメータを作成
            RegIntMeasDispCP regIntMeasDispCP = createRegIntMeasDispCP(IRegIntMeasDispCP.TYPE_EQUIP);
            // 監視装置ID
            regIntMeasDispCP.setSotiId(alarmInfo.getSotiId());
            return regIntMeasDispCP;
        }

        /**
         * <p>[概 要] メニューアイテム「定間隔計測」のサブメニュー「蓄電池（ビル）」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「蓄電池（ビル）」の表示可能フラグ
         */
        public boolean canVisibleRegIntMeasDispStrgbat() {

            return isVisibleRegIntMeasDisp();
        }

        /**
         * <p>[概 要] 定間隔計測表示画面受取パラメータ「蓄電池（ビル）」を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 定間隔計測表示画面受取パラメータ「蓄電池（ビル）」
         */
        public IRegIntMeasDispCP getCheckInfoDispCPStrgbat() {

            return createRegIntMeasDispCP(IRegIntMeasDispCP.TYPE_BAT);
        }

        /**
         * <p>[概 要] メニューアイテム「定間隔計測」のサブメニュー「ＥＮＧ（ビル）」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「ＥＮＧ（ビル）」の表示可能フラグ
         */
        public boolean canVisibleRegIntMeasDispEng() {

            if (!isVisibleRegIntMeasDisp()) {
                return false;
            }

            // エンジン有無が有ないしは有(共有)の場合、「ＥＮＧ管理情報表示」は表示可能
            return confirmAlarmDetailCL.getEngStat() == EngineFlgConstants.EXIST
                    || confirmAlarmDetailCL.getEngStat() == EngineFlgConstants.EXIST_COMMON;
        }

        /**
         * <p>[概 要] 定間隔計測表示画面受取パラメータ「ＥＮＧ（ビル）」を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 定間隔計測表示画面受取パラメータ「ＥＮＧ（ビル）」
         */
        public IRegIntMeasDispCP getCheckInfoDispCPEng() {

            return createRegIntMeasDispCP(IRegIntMeasDispCP.TYPE_ENG);
        }

        /**
         * <p>[概 要] 定間隔計測表示画面機能のメニューの表示可否を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 定間隔計測表示画面の表示可否
         */
        private boolean isVisibleRegIntMeasDisp() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            // お客様端末の場合
            if (clientCommonInfo.isCustomerUser()) {

                FunctionNumCheck functionNumCheck = FunctionNumCheck.getInstance();
                return functionNumCheck.isRegularIntervalsCheck();
            }

            return true;
        }

        /**
         * <p>[概 要] 定間隔計測表示画面機能の画面間遷移パラメータを作成します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param type 表示区分
         * @return 定間隔計測表示画面機能の画面間遷移パラメータ
         */
        private RegIntMeasDispCP createRegIntMeasDispCP(int type) {

            // 定間隔計測表示画面の画面間遷移パラメータ
            RegIntMeasDispCP regIntMeasDispCP = new RegIntMeasDispCP();

            // 東西OPC識別CD
            regIntMeasDispCP.setOpssbtCd(confirmAlarmDetailCL.getEandwOpcDistingCd());
            // ビルID
            regIntMeasDispCP.setBillId(confirmAlarmDetailCL.getBillId());
            // 表示区分
            regIntMeasDispCP.setType(type);

            return regIntMeasDispCP;
        }

        /**
         * <p>[概 要] メニューアイテム「運転状態」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「運転状態」の表示可能フラグ
         */
        public boolean canVisibleOpeStatInfo() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            // お客様端末の場合
            if (clientCommonInfo.isCustomerUser()) {

                FunctionNumCheck functionNumCheck = FunctionNumCheck.getInstance();
                // 端末共通情報・機能番号に運転状態の機能番号が存在しない場合
                if (!functionNumCheck.isOperationSituationCheck()) {
                    return false;
                }
            }

            // SNMP 装置の場合
            if (alarmInfo.getSotiIfCd() == SotiIfCdConstants.SNMP) {
                return true;
            }

            // 設備運転状況項目クラスを取得
            opeStatBO = createOpeStatInfo(OpeStatBO.OPESTATINFO_CALL);
            if (opeStatBO == null) {
                return false;
            }
            if (opeStatBO.getInfoRsltCnt() <= 0) {
                return false;
            }
            return true;
        }

        /**
         * <p>[概 要] 運転状態情報画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 運転状態情報画面受取パラメータ
         */
        public OpeStatInfoCP getOpeStatInfoCP() {

            // 運転状態情報画面受取パラメータを作成
            OpeStatInfoCP opeStatInfoCP = new OpeStatInfoCP();

            // 東西OPC識別CD
            opeStatInfoCP.setOpcSbtCd(confirmAlarmDetailCL.getEandwOpcDistingCd());
            // ブロック支店CD
            opeStatInfoCP.setSitenCd(confirmAlarmDetailCL.getBlockBranchCd());
            // 県域支店CD
            opeStatInfoCP.setEigyoCd(confirmAlarmDetailCL.getKenikiBranchCd());
            // サービスセンタCD
            opeStatInfoCP.setScCd(confirmAlarmDetailCL.getScCd());
            // ビルID
            opeStatInfoCP.setBillId(confirmAlarmDetailCL.getBillId());

            // 設備 I/F 種別の判定
            if (alarmInfo.getSotiIfCd() == SotiIfCdConstants.SNMP) {
                // 監視装置ID
                opeStatInfoCP.setSotiId(alarmInfo.getSotiId());
                // 運転状態項目名称（全項目）
                opeStatInfoCP.setSknkomokuNm(OPESTATINFO_ALL_ITEMS);
                // 処理番号
                opeStatInfoCP.setShoriNo(OPESTATINFO_SHORI_NO);
            } else {
                if (opeStatBO.getInfoRsltCnt() == 1) {
                    // 監視装置 ID
                    opeStatInfoCP.setSotiId(opeStatBO.getSotiId());
                    // 運転状態項目名称
                    opeStatInfoCP.setSknkomokuNm(opeStatBO.getSknKomokuNm());
                    // 処理番号
                    opeStatInfoCP.setShoriNo(opeStatBO.getShoriNo());
                } else {
                    // 監視装置 ID
                    opeStatInfoCP.setSotiId(opeStatBO.getSotiId());
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("運転状態情報画面受取パラメータ" + opeStatInfoCP);
            }
            return opeStatInfoCP;
        }

        /**
         * <p>[概 要] メニューアイテム「診断情報」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「診断情報」の表示可能フラグ
         */
        public boolean canVisibleCheckInfo() {

            // 診断グループ識別が null の場合、または
            // 診断情報採取状態フラグが未設定の場合は表示しない
            // CWK2-0144 PT2 修正開始
            //if (alarmInfo.getShindanG() == null) {
            if (alarmInfo.getShindanG() == null
                    //v2_2-22 変更行
                    //&& alarmInfo.getShindanStateFlg() == NullValueConstants.INT_NULL) {
                    || (alarmInfo.getShindanG() != null && alarmInfo.getShindanStateFlg() == ShindanStateFlgConstants.DURING)) {
            // CWK2-0144 PT2 修正終了
                return false;
            }

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            // お客様端末の場合
            if (clientCommonInfo.isCustomerUser()) {

                // CWK2-0144 PT2 追加開始
                // 警報・端子種別設定情報を取得
                CommonAlarmTermKindInfo comAlarmTermInfo = CommonAlarmTermKindInfo.getInstance();
                // CWK2-0144 PT2 追加終了

                // CWK2-0100 SI4 追加開始
                if (!comAlarmTermInfo.isDiFlg()) {
                    // DI設定有無が無の場合falseを返す
                    return false;
                }
                // CWK2-0100 SI4 追加終了

                FunctionNumCheck functionNumCheck = FunctionNumCheck.getInstance();
                return functionNumCheck.isCheckupInformationCheck();
            }

            return true;
        }

        /**
         * <p>[概 要] 診断情報表示画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 診断情報表示画面受取パラメータ
         */
        public ICheckInfoDispCP getCheckInfoDispReqCP() {

            // 診断情報表示画面受取パラメータを作成
            CheckInfoDispCP checkInfoDispCP = new CheckInfoDispCP();

            // ブロック支店CDを設定
            checkInfoDispCP.setSitenCd(confirmAlarmDetailCL.getBlockBranchCd());
            // ブロック支店名称を設定
            checkInfoDispCP.setSitenNm(confirmAlarmDetailCL.getSitenNm());
            // 東西OPC識別CDを設定
            checkInfoDispCP.setOpssbtCd(confirmAlarmDetailCL.getEandwOpcDistingCd());
            // 県域支店CDを設定
            checkInfoDispCP.setEigyoCd(confirmAlarmDetailCL.getKenikiBranchCd());
            // 県域支店名称を設定
            checkInfoDispCP.setEigyoNm(confirmAlarmDetailCL.getEigyoNm());
            // サービスセンタCDを設定
            checkInfoDispCP.setScCd(confirmAlarmDetailCL.getScCd());
            // サービスセンタ名称を設定
            checkInfoDispCP.setScNm(confirmAlarmDetailCL.getScNm());
            // 資産管理会社CDを設定
            checkInfoDispCP.setSisnkaiCd(confirmAlarmDetailCL.getKSisnkaiCd());
            // 資産管理会社名称を設定
            checkInfoDispCP.setSisnkaiNm(confirmAlarmDetailCL.getKSisnkaiNm());
            // ビルIDを設定
            checkInfoDispCP.setBillId(confirmAlarmDetailCL.getBillId());
            // ビル名称を設定
            checkInfoDispCP.setBillNm(confirmAlarmDetailCL.getBillNm());
            // ビル読み仮名を設定
            checkInfoDispCP.setBillKnm(confirmAlarmDetailCL.getBillKNm());
            // ビルランクCDを設定
            checkInfoDispCP.setBlrankCd(confirmAlarmDetailCL.getBlrankCd());
            // ビルランクを設定
            checkInfoDispCP.setBlrankNm(confirmAlarmDetailCL.getBillRankNm());
            // 監視装置IDを設定
            checkInfoDispCP.setSotiId(alarmInfo.getSotiId());
            // 設置フロアCDを設定
            checkInfoDispCP.setFloorCd(alarmInfo.getFloorCd());
            // 設置フロア名称を設定
            checkInfoDispCP.setFloorNm(alarmInfo.getFloorNm());
            // 監視装置名称（共有）を設定
            checkInfoDispCP.setSotNm1(alarmInfo.getSotNm1());
            // 監視装置名称（個別）を設定
            checkInfoDispCP.setSotNm2(alarmInfo.getSotNm2());
            // 号器を設定
            checkInfoDispCP.setGoki(alarmInfo.getGoki());
            // 設備資産管理会社CDを設定
            checkInfoDispCP.setSisnkaiCd2(alarmInfo.getSSisnkaiCd());
            // 設備資産管理会社名称を設定
            checkInfoDispCP.setSisnkaiNm2(alarmInfo.getSSisnkaiNm());
            // 設備資産管理事業所CDを設定
            checkInfoDispCP.setSisnjgshCd(alarmInfo.getSisnjgshCd());
            // 設備資産管理事業所名称を設定
            checkInfoDispCP.setSisnjgshNm(alarmInfo.getSisnjgshNm());
            // 診断グループ識別を設定
            // CWK2-0144 PT2 修正開始
            //checkInfoDispCP.setShindanG(alarmInfo.getShindanG());
            if (alarmInfo.getShindanG() != null) {
                checkInfoDispCP.setShindanG(alarmInfo.getShindanG());
            }
            // CWK2-0144 PT2 修正終了
            // 設備運転状況項目クラスを取得
            OpeStatBO bo = createOpeStatInfo(OpeStatBO.CHECKINFO_CALL);
            // 取得に失敗した場合は null を返却
            if (bo == null) {
                return null;
            }

            // 単独の場合
            if (bo.getInfoRsltCnt() < 1) {
                // 監視装置 ID を設定
                checkInfoDispCP.setSotiId(alarmInfo.getSotiId());
            } else {
                // 監視装置 ID を設定
                checkInfoDispCP.setSotiId(bo.getSotiId());
                // 子監視装置 ID を設定
                checkInfoDispCP.setKoSotiId(bo.getChildSotiId());
            }

            return checkInfoDispCP;
        }

        /**
         * <p>[概 要] メニューアイテム「対応状況」のサブメニュー「対応情報発行」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「対応情報発行」の表示可能フラグ
         */
        public boolean canVisibleSeBlExbizMonitorTarget1CL() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            // CWK2-0207 PT2 修正開始
            //// お客様端末の場合
            //if (clientCommonInfo.isCustomerUser()) {
            //    return false;
            //}
            //
            //// 対応中フラグが「対応前」の場合のみ表示する
            //return alarmInfo.getTaiocyuFlg() == TaiocyuFlgConstants.FLG_BEFORE;

            return !clientCommonInfo.isCustomerUser()
            && !SeBlExbizMonitorTarget1CL.isExistInstance()
            && !SeBlExbizMonitorTarget2CL.isExistInstance();
            // CWK2-0207 PT2 修正終了
        }

        /**
         * <p>[概 要] 対応情報登録（BL・業拡[監視対象]）1/2の画面間パラメータを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 対応情報登録（BL・業拡[監視対象]）1/2の画面間パラメータ
         */
        public SupportEntryCP getSupportEntryCP() {

            // 対応情報登録・変更画面の共通引継ぎパラメータ
            SupportEntryCP supportEntryCP = new SupportEntryCP();
            // CWK2-0090 FC 修正開始
            // // 発生警報ＩＤ
            // supportEntryCP.setKeihoId(alarmInfo.getGenId());
            // 警報ID
            //if (alarmInfo.getRestId() != NullValueConstants.LONG_NULL) {
                // 復旧警報IDが論理NULL値でなければ復旧警報IDを設定する
                // 復旧のみの場合と発生復旧の場合が該当する
            //    supportEntryCP.setKeihoId(alarmInfo.getRestId());
            //} else {
                // 発生警報IDを設定する
            //    supportEntryCP.setKeihoId(alarmInfo.getGenId());
            //}
            if (alarmInfo.getGenId() != NullValueConstants.LONG_NULL) {
                // 復旧警報IDが論理NULL値でなければ復旧警報IDを設定する
                // 復旧のみの場合と発生復旧の場合が該当する
                supportEntryCP.setKeihoId(alarmInfo.getGenId());
            } else {
                // 発生警報IDを設定する
                supportEntryCP.setKeihoId(alarmInfo.getRestId());
            }
            // CWK2-0090 FC 修正終了
            // 対応基本TBL登録・更新,対応履歴登録・更新用BO
            SupportEntryBO supportEntryBO = new SupportEntryBO();
            // 情報区分CD(“ＢＬ（監視対象）”)
            supportEntryBO.setJohokbnCd(JohoKbnCdConstants.BL_MONITOR_ON);
            // 情報種別CD(未設定)
            // ブロック支店CD
            supportEntryBO.setSitenCd(confirmAlarmDetailCL.getBlockBranchCd());
            // 県域支店CD
            supportEntryBO.setEigyoCd(confirmAlarmDetailCL.getKenikiBranchCd());
            // サービスセンタCD
            supportEntryBO.setScCd(confirmAlarmDetailCL.getScCd());
            // ビルID
            supportEntryBO.setBillId(confirmAlarmDetailCL.getBillId());
            // 設置フロアCD
            supportEntryBO.setFloorCd(alarmInfo.getFloorCd());
            // 監視装置ID
            supportEntryBO.setSotiId(alarmInfo.getSotiId());
            // 監視資産管理会社CD
            supportEntryBO.setSisnkaiSotaCd(alarmInfo.getSSisnkaiCd());
            // 新規登録になり以下の設定は (対応発行)の方へ設定
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();
            // 会社名(対応発行)
            supportEntryBO.setTaiouHakkouKnm(clientCommonInfo.getCompanyNm());
            // 部署名(対応発行)
            supportEntryBO.setTaiouHakkouBnm(clientCommonInfo.getBusyoNm());
            // 担当者(対応発行)
            supportEntryBO.setTaiouHakkouNm(clientCommonInfo
                .getPersonalUserName());

            // CWK2-0047 PT3 追加開始
            //SI064 修正開始
            // 警報ＩＤ
            //if (alarmInfo.getRestId() != NullValueConstants.LONG_NULL) {
            //    supportEntryBO.setKeihoId(alarmInfo.getRestId());
            //} else {
            //    supportEntryBO.setKeihoId(alarmInfo.getGenId());
            //}
            if (alarmInfo.getGenId() != NullValueConstants.LONG_NULL) {
                supportEntryBO.setKeihoId(alarmInfo.getGenId());
            } else {
                supportEntryBO.setKeihoId(alarmInfo.getRestId());
            }
            //SI064 修正終了
            // 警報発生日時
            if (alarmInfo.getAlarmRestDt() != null) {
                supportEntryBO.setHukuDt(new Timestamp(alarmInfo.getAlarmRestDt().getTime()));
            } else {
                supportEntryBO.setHatuDt(new Timestamp(alarmInfo.getAlarmGenDt().getTime()));
            }
            // 資産管理事業所ＣＤ
            supportEntryBO.setSisnjgshCd(alarmInfo.getSisnjgshCd());
            // 警報種別ＣＤ
            supportEntryBO.setKeihousbtCd(alarmInfo.getKeihousbtCd());
            // 警報内容ＣＤ
            supportEntryBO.setKeihouCd(alarmInfo.getKeihouCd());
            // 対応分類ＣＤ
            supportEntryBO.setTaioubunruiCd(alarmInfo.getTaioubunruiCd());
            // 東西ＯＰＣ識別ＣＤ
            supportEntryBO.setOpcSbtCd(confirmAlarmDetailCL.getEandwOpcDistingCd());
            // CWK2-0047 PT3 追加終了

            supportEntryCP.setEntryData(supportEntryBO);

            if (MHH.isDebug()) {
                MHH.debug("「対応状況」→「対応情報発行」画面間パラメータ：" + supportEntryCP
                    + ", supportEntryBO={" + supportEntryBO + "}");
            }
            return supportEntryCP;
        }

        /**
         * <p>[概 要] メニューアイテム「対応状況」のサブメニュー「対応情報表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「対応情報表示」の表示可能フラグ
         */
        public boolean canVisibleSupportInfoSearchCondSetupCL() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 対応情報検索条件設定の画面間パラメータを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 対応情報検索条件設定の画面間パラメータを返します
         */
        public SupportInfoSearchCondSetupCP getSupportInfoSearchCondSetupCP() {

            SupportInfoSearchCondSetupCP supportCP = new SupportInfoSearchCondSetupCP();
            // 画面間パラメータ
            // ブロック支店CD
            supportCP.setSitenCd(confirmAlarmDetailCL.getBlockBranchCd());
            // ブロック支店名称
            supportCP.setSitenNm(confirmAlarmDetailCL.getSitenNm());
            // 県域支店CD
            supportCP.setEigyoCd(confirmAlarmDetailCL.getKenikiBranchCd());
            // 県域支店名称
            supportCP.setEigyoNm(confirmAlarmDetailCL.getEigyoNm());
            // サービスセンタCD
            supportCP.setScCd(confirmAlarmDetailCL.getScCd());
            // サービスセンタ名称
            supportCP.setScNm(confirmAlarmDetailCL.getScNm());
            // ビルID
            supportCP.setBillId(confirmAlarmDetailCL.getBillId());
            // ビル名称
            supportCP.setBillTaNm(confirmAlarmDetailCL.getBillNm());
            // 設置フロアCD
            supportCP.setFloorCd(alarmInfo.getFloorCd());
            // 設置フロア名称
            supportCP.setFloorTaNm(alarmInfo.getFloorNm());
            // 監視装置ID
            supportCP.setSotiId(alarmInfo.getSotiId());
            // 資産管理事業所CD
            supportCP.setSisnjgshCd(alarmInfo.getSisnjgshCd());
            // 資産管理事業所名称
            supportCP.setSisnjgshNm(alarmInfo.getSisnjgshNm());
            // 号器
            supportCP.setGoki(alarmInfo.getGoki());
            // 資産管理会社CD
            supportCP.setSisnkaiSotaCd(alarmInfo.getSSisnkaiCd());
            // 資産管理会社名称
            supportCP.setSisnkaiNm(alarmInfo.getSSisnkaiNm());
            // 東西OPC区分
            supportCP.setOpcSbtCd(confirmAlarmDetailCL.getEandwOpcDistingCd());
            // CWK2-0150 SI4 追加開始
            //SI064 修正開始
            // 警報ID
            //if (alarmInfo.getRestId() != NullValueConstants.LONG_NULL) {
            //    // 復旧警報IDが論理NULL値でなければ復旧警報IDを設定する
            //    // 復旧のみの場合と発生復旧の場合が該当する
            //    supportCP.setKeihoId(alarmInfo.getRestId());
            //} else {
            //    // 発生警報IDを設定する
            //    supportCP.setKeihoId(alarmInfo.getGenId());
            //}
            if (alarmInfo.getGenId() != NullValueConstants.LONG_NULL) {
                // 発生警報IDが論理NULL値でなければ発生警報IDを設定する
                // 発生のみの場合と発生復旧の場合が該当する
                supportCP.setKeihoId(alarmInfo.getGenId());
            } else {
                // 復旧警報IDを設定する
                supportCP.setKeihoId(alarmInfo.getRestId());
            }
            //SI064 修正終了
            // CWK2-0150 SI4 追加終了
            if (MHH.isDebug()) {
                MHH.debug("「対応情報表示」受取パラメータ：" + supportCP.toString());
            }
            return supportCP;
        }

        /**
         * <p>[概 要] メニューアイテム「連絡・配信」のサブメニュー「お客様連絡（ビル）」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「お客様連絡（ビル）」の表示可能フラグ
         */
        public boolean canVisibleCustomerBill() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 連絡先一覧画面受取パラメータ「お客様連絡（ビル）」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 連絡先一覧画面受取パラメータ「お客様連絡（ビル）」
         */
        public Object getCustomerBillCP() {

            // 連絡先一覧画面引渡しパラメータを作成
            CustContactListOfBillCP contactListCP = new CustContactListOfBillCP();
            contactListCP = (CustContactListOfBillCP) createContactListCP(contactListCP);
            return contactListCP;
        }

        /**
         * <p>[概 要] メニューアイテム「連絡・配信」のサブメニュー「お客様連絡（設備）」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「お客様連絡（設備）」の表示可能フラグ
         */
        public boolean canVisibleCustomerEquip() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 連絡先一覧画面受取パラメータ「お客様連絡（設備）」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 連絡先一覧画面受取パラメータ「お客様連絡（設備）」
         */
        public Object getCustomerEquipCP() {

            // 連絡先一覧画面引渡しパラメータを作成
            CustContactListOfEquipCP contactListCP = new CustContactListOfEquipCP();
            contactListCP = (CustContactListOfEquipCP) createContactListCP(contactListCP);

            // 監視装置ID
            contactListCP.setSotiId(alarmInfo.getSotiId());

            return contactListCP;
        }

        /**
         * <p>[概 要] メニューアイテム「連絡・配信」のサブメニュー「Ｆ／ＦＥ連絡」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「Ｆ／ＦＥ連絡」の表示可能フラグ
         */
        public boolean canVisibleNttFFe() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 連絡先一覧画面受取パラメータ「Ｆ／ＦＥ連絡」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 連絡先一覧画面受取パラメータ「Ｆ／ＦＥ連絡」
         */
        public Object getNttFFeCP() {

            // 連絡先一覧画面引渡しパラメータを作成
            NTTFFEContactListCP contactListCP = new NTTFFEContactListCP();
            contactListCP = (NTTFFEContactListCP) createContactListCP(contactListCP);

            return contactListCP;
        }

        /**
         * <p>[概 要] メニューアイテム「連絡・配信」のサブメニュー「電力会社連絡」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「電力会社連絡」の表示可能フラグ
         */
        public boolean canVisibleEpc() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 連絡先一覧画面受取パラメータ「電力会社連絡」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 連絡先一覧画面受取パラメータ「電力会社連絡」
         */
        public Object getEpcCP() {

            // 連絡先一覧画面引渡しパラメータを作成
            EPCContactListInitCP contactListCP = new EPCContactListInitCP();
            contactListCP = (EPCContactListInitCP) createContactListCP(contactListCP);

            return contactListCP;
        }

        /**
         * <p>[概 要] メニューアイテム「連絡・配信」のサブメニュー「メーカ連絡」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「メーカ連絡」の表示可能フラグ
         */
        public boolean canVisibleMaker() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 連絡先一覧画面受取パラメータ「メーカ連絡」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 連絡先一覧画面受取パラメータ「メーカ連絡」
         */
        public Object getMakerCP() {

            // 連絡先一覧画面引渡しパラメータを作成
            MakerContactListInitCP contactListCP = new MakerContactListInitCP();
            contactListCP = (MakerContactListInitCP) createContactListCP(contactListCP);

            // 監視装置ID
            contactListCP.setSotiId(alarmInfo.getSotiId());

            if (MHH.isDebug()) {
                MHH.debug("「連絡・配信」→「メーカ連絡」画面間パラメータ：" + contactListCP);
            }
            return contactListCP;
        }

        /**
         * <p>[概 要] メニューアイテム「連絡・配信」のサブメニュー「調達先」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「調達先」の表示可能フラグ
         */
        public boolean canVisibleSupplier() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 連絡先一覧画面受取パラメータ「調達先」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 連絡先一覧画面受取パラメータ「調達先」
         */
        public ContactListCP getSupplierCP() {

            // 連絡先一覧画面引渡しパラメータを作成
            ContactListCP contactListCP = new ContactListCP();
            contactListCP = (ContactListCP) createContactListCP(contactListCP);

            // 連絡先区分
            contactListCP.setRenrakuKbn(MonitoringRenrakuKbnCdConstants.SUPPLIER);

            return contactListCP;
        }

        /**
         * <p>[概 要] メニューアイテム「連絡・配信」のサブメニュー「ビル」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「ビル」の表示可能フラグ
         */
        public boolean canVisibleBill() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 連絡先一覧画面受取パラメータ「ビル」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 連絡先一覧画面受取パラメータ「ビル」
         */
        public ContactListCP getBillCP() {

            // 連絡先一覧画面引渡しパラメータを作成
            ContactListCP contactListCP = new ContactListCP();
            contactListCP = (ContactListCP) createContactListCP(contactListCP);

            // 連絡先区分
            contactListCP.setRenrakuKbn(MonitoringRenrakuKbnCdConstants.BILL);

            return contactListCP;
        }

        /**
         * <p>[概 要] メニューアイテム「連絡・配信」のサブメニュー「その他」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「その他」の表示可能フラグ
         */
        public boolean canVisibleOther() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 連絡先一覧画面受取パラメータ「その他」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 連絡先一覧画面受取パラメータ「その他」
         */
        public ContactListCP getOtherCP() {

            // 連絡先一覧画面引渡しパラメータを作成
            ContactListCP contactListCP = new ContactListCP();
            contactListCP = (ContactListCP) createContactListCP(contactListCP);

            // 連絡先区分
            contactListCP.setRenrakuKbn(MonitoringRenrakuKbnCdConstants.OTHER);

            return contactListCP;
        }

        /**
         * <p>[概 要] メニューアイテム「イベント履歴」のサブメニュー「ビル」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「ビル」の表示可能フラグ
         */
        public boolean canVisibleEventHistorySrchClOfBill() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            // CWK2-0290 PT2 修正開始
            //return !clientCommonInfo.isCustomerUser();
            return !clientCommonInfo.isCustomerUser() && !EventHistorySrchCL.isExistInstance();
            // CWK2-0290 PT2 修正終了
        }

        /**
         * <p>[概 要] イベント履歴検索条件設定機能受取パラメータ「ビル」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return イベント履歴検索条件設定機能受取パラメータ「ビル」
         */
        public EventHistorySrchCP getEventHistorySrchCpOfBill() {

            // CWK2-0290 PT2 削除開始
            //// 画面終了フラグを未終了に設定
            //confirmAlarmDetailCL.setFrameEndFlg(false);
            // CWK2-0290 PT2 削除終了

            // イベント履歴検索条件設定機能の画面間遷移パラメータ
            EventHistorySrchCP eventHistorySrchCP = createEventHistorySrchCP();
            if (MHH.isDebug()) {
                MHH.debug("「イベント履歴」→「ビル」画面間パラメータ：" + eventHistorySrchCP);
            }
            return eventHistorySrchCP;
        }

        /**
         * <p>[概 要] メニューアイテム「イベント履歴」のサブメニュー「設備」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「ビル」の表示可能フラグ
         */
        public boolean canVisibleEventHistorySrchClOfEquip() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            // CWK2-0290 PT2 修正開始
            //return !clientCommonInfo.isCustomerUser();
            return !clientCommonInfo.isCustomerUser() && !EventHistorySrchCL.isExistInstance();
            // CWK2-0290 PT2 修正終了
        }

        /**
         * <p>[概 要] イベント履歴検索条件設定機能受取パラメータ「設備」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return イベント履歴検索条件設定機能受取パラメータ「設備」
         */
        public EventHistorySrchCP getEventHistorySrchCpOfEquip() {

            // CWK2-0290 PT2 削除開始
            //// 画面終了フラグを未終了に設定
            //confirmAlarmDetailCL.setFrameEndFlg(false);
            // CWK2-0290 PT2 削除終了

            // イベント履歴検索条件設定機能の画面間遷移パラメータ
            EventHistorySrchCP eventHistorySrchCP = createEventHistorySrchCP();

            // 設置フロアCD
            eventHistorySrchCP.setFloorCd(alarmInfo.getFloorCd());
            // 監視装置ID
            eventHistorySrchCP.setSotiId(alarmInfo.getSotiId());
            // 装置群CD（未設定）
            // 設備資産管理会社CD
            // CWK2-0054 PT2 修正開始
            //eventHistorySrchCP.setSisnkaiCd(confirmAlarmDetailCL.getKSisnkaiCd());
            eventHistorySrchCP.setSisnkaiCd(alarmInfo.getSSisnkaiCd());
            // CWK2-0054 PT2 修正終了

            // 資産管理事業所CD
            eventHistorySrchCP.setSisnjgshCd(alarmInfo.getSisnjgshCd());
            if (MHH.isDebug()) {
                MHH.debug("「イベント履歴」→「設備」画面間パラメータ：" + eventHistorySrchCP);
            }
            return eventHistorySrchCP;
        }


        /**
         * <p>[概 要] メニューアイテム「ビル状況詳細」の表示可能フラグを返します。</p>
         * <p>[詳 細] 警報確認詳細画面からビル状況詳細を呼ぶ際、表示条件はありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「ビル状況詳細」の表示可能フラグ true:表示可能/false:表示不可
         */
        public boolean canVisibleBilID() {

            // 監視画面管理でビル状況詳細が登録されている場合は、二重でビル状況詳細を表示しない。
            // v2_2-04 変更行
            //return !MonitoringScreenManager.getInstance().isValid(BilSttnDetailCL.FUNCTION_ID);
            return true;
        }

        /**
         * <p>[概 要] ビル状況詳細表示画面受取パラメータを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return ビル状況詳細表示画面受取パラメータ
         */
        public IBilSttnDetailCP getBilSttnDetailCp() {

            // 遷移パラメータの設定
            BilSttnDetailCP cp = new BilSttnDetailCP();
            // 東西OPC識別CD
            cp.seteandwOpcDistingCd(confirmAlarmDetailCL.getEandwOpcDistingCd());
            // ブロック支店CD
            cp.setblockBranchCd(confirmAlarmDetailCL.getBlockBranchCd());
            //県域支店CD
            cp.setkenikiBranchCd(confirmAlarmDetailCL.getKenikiBranchCd());
            //サービスセンタCD
            cp.setscCd(confirmAlarmDetailCL.getScCd());
            //ビルID
            cp.setbilId(confirmAlarmDetailCL.getBillId());

            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「収容情報詳細表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「収容情報詳細表示」の表示可能フラグ true:表示可能/false:表示不可
         */
        public boolean canVisibleA050100() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 収容情報詳細表示画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 収容情報詳細表示画面受取パラメータ
         */
        public IAccomInfoDetailCP getAccomInfoDetailReqCP() {

            // 遷移パラメータの設定
            AccomInfoDetailCP cp = new AccomInfoDetailCP();
            // 東西OPC識別CD
            cp.seteandwOpcDistingCd(confirmAlarmDetailCL.getEandwOpcDistingCd());
            // ブロック支店CD
            cp.setblockBranchCd(confirmAlarmDetailCL.getBlockBranchCd());
            //県域支店CD
            cp.setkenikiBranchCd(confirmAlarmDetailCL.getKenikiBranchCd());
            //サービスセンタCD
            cp.setscCd(confirmAlarmDetailCL.getScCd());
            //ビルID
            cp.setbilId(confirmAlarmDetailCL.getBillId());
            // 監視装置ID
            cp.setSotiId(alarmInfo.getSotiId());
            // 警報履歴ID
            cp.setAlarmId(NullValueConstants.LONG_NULL);

            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「停電情報表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] v2_2-05 削除。</p>
         * @return 「停電情報表示」の表示可能フラグ true:表示可能/false:表示不可
         */
        //public boolean canVisibleA040100() {

            // 端末共通情報を取得
            //ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            // お客様端末の場合
            //if (clientCommonInfo.isCustomerUser()) {
            //    // メニューアイテム「停電情報表示」は表示不可
            //    return false;
            //}

            //v2_2-05 変更開始
            // 監視系端末（上記以外）で対象行の警報種別CDが「4（停電）」の場合
            //return KeihoSibtJudge.isPowerFailure(alarmInfo.getKeihousbtCd());
            //return true;
            //v2_2-05 変更終了
        //}
        /**
         * <p>[概 要] メニューアイテム「受電形態情報表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] v2_2-05 追加。</p>
         * @return 「受電形態情報表示」の表示可能フラグ true:表示可能/false:表示不可
         */
        public boolean canVisibleA040100() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            // お客様端末の場合
            if (clientCommonInfo.isCustomerUser()) {
                // メニューアイテム「受電形態情報表示」は表示不可
                return false;
            }

            return true;
        }

        /**
         * <p>[概 要] 停電情報表示画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 停電情報表示画面受取パラメータ
         */
        public IPowerfailInfoDispCP getPowerfailInfoDispReqCP() {

            // 遷移パラメータの設定
            PowerfailInfoDispCP cp = new PowerfailInfoDispCP();
            // 東西OPC識別CD
            cp.seteandwOpcDistingCd(confirmAlarmDetailCL.getEandwOpcDistingCd());
            // ブロック支店CD
            cp.setblockBranchCd(confirmAlarmDetailCL.getBlockBranchCd());
            //県域支店CD
            cp.setkenikiBranchCd(confirmAlarmDetailCL.getKenikiBranchCd());
            //サービスセンタCD
            cp.setscCd(confirmAlarmDetailCL.getScCd());
            //ビルID
            cp.setbilId(confirmAlarmDetailCL.getBillId());

            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「ＥＮＧ管理情報表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「ＥＮＧ管理情報」の表示可能フラグ true:表示可能/false:表示不可
         */
        public boolean canVisibleA030100() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            // お客様端末の場合
            if (clientCommonInfo.isCustomerUser()) {
                // メニューアイテム「ＥＮＧ管理情報表示」は表示不可
                return false;
            }

            // 監視系端末（上記以外）で、エンジン有無が「有」ないしは「有(共有)」だった場合
            return confirmAlarmDetailCL.getEngStat() == EngineFlgConstants.EXIST
                        || confirmAlarmDetailCL.getEngStat() == EngineFlgConstants.EXIST_COMMON;
        }

        /**
         * <p>[概 要] ＥＮＧ管理情報表示画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return ＥＮＧ管理情報表示画面受取パラメータ
         */
        public IEngManageInfoDispCP getEngManageInfoDispReqCP() {

            // 遷移パラメータの設定
            EngManageInfoDispCP cp = new EngManageInfoDispCP();
            // 東西OPC識別CD
            cp.setA030100eandwOpcDistingCd(confirmAlarmDetailCL.getEandwOpcDistingCd());
            // ブロック支店CD
            cp.setblockBranchCd(confirmAlarmDetailCL.getBlockBranchCd());
            // 県域支店CD
            cp.setkenikiBranchCd(confirmAlarmDetailCL.getKenikiBranchCd());
            // サービスセンタCD
            cp.setscCd(confirmAlarmDetailCL.getScCd());
            // ビルID
            cp.setA030100bilId(confirmAlarmDetailCL.getBillId());

            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「Ｂ系装置情報表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「Ｂ系装置情報」の表示可能フラグ
         */
        public boolean canVisibleA020900() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            // お客様端末の場合
            if (clientCommonInfo.isCustomerUser()) {
                // メニューアイテム「Ｂ系装置情報表示」は表示不可
                return false;
            }

            // 監視系端末（上記以外）で簡易ＲＥ有無フラグが「1」の場合
            return alarmInfo.getMbFlg() == MbFlgConstants.BKUPRE;
        }

        /**
         * <p>[概 要] Ｂ系装置情報表示画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return Ｂ系装置情報表示画面受取パラメータ
         */
        public IBkupEquipInfoCP getBkupEquipInfoReqCP() {
            // 遷移パラメータの設定
            BkupEquipInfoCP cp = new BkupEquipInfoCP();
            // 東西OPC識別CD
            cp.setA020900eandwOpcDistingCd(confirmAlarmDetailCL.getEandwOpcDistingCd());
            // ブロック支店CD
            cp.setblockBranchCd(confirmAlarmDetailCL.getBlockBranchCd());
            //県域支店CD
            cp.setkenikiBranchCd(confirmAlarmDetailCL.getKenikiBranchCd());
            //サービスセンタCD
            cp.setscCd(confirmAlarmDetailCL.getScCd());
            //ビルID
            cp.setbilId(confirmAlarmDetailCL.getBillId());
            // 監視装置ID
            cp.setA020900SotiId(alarmInfo.getSotiId());
            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「マクロ警報条件表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「マクロ警報条件表示」の表示可能フラグ
         */
        public boolean canVisibleA070100() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            // お客様端末の場合
            if (clientCommonInfo.isCustomerUser()) {
                // メニューアイテム「マクロ警報条件表示」は表示不可
                return false;
            }

            // 監視系端末（上記以外）で、警報識別CDが「4（マクロ警報）」だった場合
            return alarmInfo.getKeihoSibtCd() == KeihoSibtCdConstants.MACRO;
        }

        /**
         * <p>[概 要] マクロ警報条件表示画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return マクロ警報条件表示画面受取パラメータ
         */
        public IMacroAlarmCondDispCP[] getMacroAlarmCondDispReqCP() {

            // 遷移パラメータの設定
            IMacroAlarmCondDispCP[] cpBox = new IMacroAlarmCondDispCP[1];
            MacroAlarmCondDispCP cp = new MacroAlarmCondDispCP();

            // マクロ警報条件表示画面受取パラメータ設定
            // 東西OPC識別CD
            cp.setA070100eandwOpCDistingCD(confirmAlarmDetailCL.getEandwOpcDistingCd());
            // CWK2-0090 FC 修正開始
            // // 警報履歴ID
            // cp.setA070100AlarmHistoryID(alarmInfo.getGenId());
            //SI064 修正開始
            //// 警報履歴ID
            //if (alarmInfo.getRestId() != NullValueConstants.LONG_NULL) {
            //    // 復旧警報IDが論理NULL値でなければ復旧警報IDを設定する
            //    // 復旧のみの場合と発生復旧の場合が該当する
            //    cp.setA070100AlarmHistoryID(alarmInfo.getRestId());
            //} else {
            //    // 発生警報IDを設定する
            //    cp.setA070100AlarmHistoryID(alarmInfo.getGenId());
            //}
            if (alarmInfo.getGenId() != NullValueConstants.LONG_NULL) {
                // 発生警報IDが論理NULL値でなければ発生警報IDを設定する
                // 発生のみの場合と発生復旧の場合が該当する
                cp.setA070100AlarmHistoryID(alarmInfo.getGenId());
            } else {
                // 復旧警報IDを設定する
                cp.setA070100AlarmHistoryID(alarmInfo.getRestId());
            }
            //SI064 修正終了
            // CWK2-0090 FC 修正終了
            // ビルID
            cp.setA070100BillID(confirmAlarmDetailCL.getBillId());

            cpBox[0] = cp;
            return cpBox;
        }

        /**
         * <p>[概 要] メニューアイテム「多発警報設定」の表示可能フラグを返します。</p>
         * <p>[詳 細] 選択行の警報種別が"1"(SMJ)、"3"(通信異常)以外なら表示可能となります。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「多発警報設定」の表示可能フラグ true:表示可能/false:表示不可
         */
        public boolean canVisibleManyAlarmMaskSet() {

            // CWK2-0173 SI4 追加開始
            if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.RESTORATION) {
                return false;
            }
            // CWK2-0173 SI4 追加終了

            // CWK2-0259 PT 追加開始
            // 初期ロード中判定処理呼び出し
            if (isInitialLoad()) {
                // インフォメーションログを出力する
                setInformationMsgLog();
                // 初期ロード中の場合は表示しない
                return false;
            }
            // CWK2-0259 PT 追加終了

            // IV-V1-2-3 変更開始
            // 選択行の警報種別CDの判定
            // 多発警報マスク中、警報識別詳細ＣＤがＭＵＲＥ／ＩＭＲＥ通信異常、ＲＥ通信異常、簡易ＲＥ通信異常の場合は表示しない
            // return !(alarmInfo.getNewestManyMaskFlg() == ManyMaskFlgConstants.MANY_MASK
            // || (KeihoSibtJudge.isSMJ(alarmInfo.getKeihousbtCd())
            // || KeihoSibtJudge.isCommTrouble(alarmInfo.getKeihousbtCd())));
            return !(alarmInfo.getNewestManyMaskFlg() == ManyMaskFlgConstants.MANY_MASK
                || (isMureCommError(alarmInfo.getKeihoSistCd()))
                || (isReCommError(alarmInfo.getKeihoSistCd()))
                || (isBkupreCommError(alarmInfo.getKeihoSistCd())));
            // IV-V1-2-3 変更終了
        }
        
        // IV-V1-2-3 追加開始
        /**
         * <p>[概 要] ＭＵＲＥ／ＩＭＲＥ通信異常の判定をします。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param keihoSibtDetailCd 警報識別詳細ＣＤ
         * @return true:通信異常 false:通信異常以外
         */
        public boolean isMureCommError(int keihoSibtDetailCd) {
            return KeihoSistCdConstants.MURE_COMM_ERROR == keihoSibtDetailCd;
        }
        
        /**
         * <p>[概 要] ＲＥ通信異常の判定をします。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param keihoSibtDetailCd 警報識別詳細ＣＤ
         * @return true:通信異常 false:通信異常以外
         */
        public boolean isReCommError(int keihoSibtDetailCd) {
            return KeihoSistCdConstants.RE_COMM_ERROR == keihoSibtDetailCd;
        }
        
        /**
         * <p>[概 要] 簡易ＲＥ通信異常の判定をします。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param keihoSibtDetailCd 警報識別詳細ＣＤ
         * @return true:通信異常 false:通信異常以外
         */
        public boolean isBkupreCommError(int keihoSibtDetailCd) {
            return KeihoSistCdConstants.BKUPRE_COMM_ERROR == keihoSibtDetailCd;
        }
        // IV-V1-2-3 追加終了

        /**
         * <p>[概 要] 初期ロード中判定処理を行います。</p>
         * <p>[詳 細] false:初期ロード中でない場合に多発警報設定メニューの表示を行います。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] CWK2-0259 PT対応により追加。</p>
         * @return true:初期ロード中である false:初期ロード中でない
         */
        private boolean isInitialLoad() {
            return InitialLoadUtil.getInstance().isInitialLoad(
                    ClientCommonInfo.getInstance(),
                    MenuIndicatorUtil.getInstance());
        }

        /**
         * <p>[概 要] インフォメーションログを出します。</p>
         * <p>[詳 細] 初期ロード中にインフォメーションログを出します。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] CWK2-0259 PT対応により追加。</p>
         */
        private void setInformationMsgLog() {
            // ログ出力
            InformationLogHelper logHelper = new InformationLogHelper();
            logHelper.setExecutorName(confirmAlarmDetailCL.getTitle());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MASK_INITIALLOAD_LOG);
            logHelper.writeLog();
        }

        /**
         * <p>[概 要] 多発警報設定受取パラメータを取得します。</p>
         * <p>[詳 細] 多発警報設定では処理実行の前にダイアログの表示があるため、
         *            画面のインスタンスを設定します。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 警報確認詳細画面多発警報設定受取パラメータ
         */
        public ManyAlarmMaskSetCP getManyAlarmMaskSetCP() {

            // 多発警報設定パラメータクラス生成
            ManyAlarmMaskSetCP cp = new ManyAlarmMaskSetCP();
            // 警報確認詳細画面のインスタンスを設定
            cp.setParentFrame(confirmAlarmDetailCL);
            // 処理対象行の警報情報を設定
            cp.setAlarmInfo(alarmInfo);
            // 画面終了フラグを未終了に設定
            confirmAlarmDetailCL.setFrameEndFlg(false);

            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「ビル情報」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「ビル情報」の表示可能フラグ
         */
        public boolean canVisibleBilInfo() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 保守支援WebB・ビル情報受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・ビル情報受取パラメータ
         */
        public IBilInfoCP getBilInfoCP() {

            // 遷移パラメータの設定
            BilInfoCP cp = new BilInfoCP();

            // 結果の呼び戻しを設定
            cp.setExternalSystemUrlCallBack(this);
            // 県域支店CDを設定
            cp.setEigyoCd(confirmAlarmDetailCL.getKenikiBranchCd());
            // ビルIDを設定
            cp.setBillId(confirmAlarmDetailCL.getBillId());

            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「設備情報」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「設備情報」の表示可能フラグ
         */
        public boolean canVisibleEquipInfo() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 保守支援WebB・設備情報受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・設備情報受取パラメータ
         */
        public IEquipInfoCP getEquipInfoCP() {

            EquipInfoCP cp = new EquipInfoCP();
            // 結果の呼び戻しを設定
            cp.setExternalSystemUrlCallBack(this);

            // 県域支店CDを設定
            cp.setEigyoCd(confirmAlarmDetailCL.getKenikiBranchCd());
            // ビルIDを設定
            cp.setBillId(confirmAlarmDetailCL.getBillId());
            // 監視装置ID
            cp.setSotiId(alarmInfo.getSotiId());

            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「作業計画」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「作業計画」の表示可能フラグ
         */
       public boolean canVisibleWorkPlanListDisp() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 保守支援WebA・作業計画一覧表示受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebA・作業計画受取パラメータ
         */
        public IWorkPlanListDispCP getWorkPlanListDispCP() {

            // 遷移パラメータの設定
            WorkPlanListDispCP cp = new WorkPlanListDispCP();
            // 結果の呼び戻しを設定
            cp.setExternalSystemUrlCallBack(this);
            // システム日付を設定
            String ymd = WorkPlanListDispCP.toYMD(System.currentTimeMillis());
            cp.setYmd(ymd);
            if (MHH.isDebug()) {
                MHH.debug("保守支援WebA・作業計画一覧表示受取パラメータ設定");
            }
            // ビルID
            cp.setBillId(confirmAlarmDetailCL.getBillId());

            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「警報マスク一覧」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「警報マスク一覧」の表示可能フラグ
         */
        public boolean canVisibleAlarmMask() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 保守支援WebB・警報マスク受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・警報マスク受取パラメータ
         */
        public IAlarmMaskCP getAlarmMaskCP() {

            // 遷移パラメータの設定
            AlarmMaskCP cp = new AlarmMaskCP();
            // 結果の呼び戻しを設定
            cp.setExternalSystemUrlCallBack(this);

            // 県域支店CDを設定
            cp.setEigyoCd(confirmAlarmDetailCL.getKenikiBranchCd());
            // ビルIDを設定
            cp.setBillId(confirmAlarmDetailCL.getBillId());
            // IV-V1-2-1 追加行
            // 東西OPC識別CDを設定
            cp.setOpcsbtCd(confirmAlarmDetailCL.getEandwOpcDistingCd());

            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「周知連絡」のサブメニュー「ビル」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「ビル」の表示可能フラグ
         */
        public boolean canVisibleComknowRgltInfoBil() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 保守支援WebB・周知・規制情報受取パラメータ「ビル」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・周知・規制情報受取パラメータ「ビル」
         */
        public IComknowRgltInfoCP getComknowRgltInfoCPBil() {

            ComknowRgltInfoCP cp = new ComknowRgltInfoCP();
            // 表示区分にビルを設定
            cp.setType(SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_BILL);
            // 結果の呼び戻しを設定
            cp.setExternalSystemUrlCallBack(this);

            // 県域支店CDを設定
            cp.setEigyoCd(confirmAlarmDetailCL.getKenikiBranchCd());
            // ビルIDを設定
            cp.setBillId(confirmAlarmDetailCL.getBillId());
            // 監視装置ID
            cp.setSotiId(alarmInfo.getSotiId());

            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「周知連絡」のサブメニュー「設備」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「設備」の表示可能フラグ
         */
        public boolean canVisibleComknowRgltInfoEquip() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 保守支援WebB・周知・規制情報受取パラメータ「設備」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・周知・規制情報受取パラメータ「設備」
         */
        public IComknowRgltInfoCP getComknowRgltInfoCPEquip() {

            ComknowRgltInfoCP cp = new ComknowRgltInfoCP();
            // 表示区分に設備を設定
            cp.setType(SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_EQUIP);
            // 結果の呼び戻しを設定
            cp.setExternalSystemUrlCallBack(this);

            // 県域支店CDを設定
            cp.setEigyoCd(confirmAlarmDetailCL.getKenikiBranchCd());
            // ビルIDを設定
            cp.setBillId(confirmAlarmDetailCL.getBillId());
            // 監視装置ID
            cp.setSotiId(alarmInfo.getSotiId());

            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「定時計測」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「定時計測」の表示可能フラグ
         */
        public boolean canVisibleFixtimeMeasDispFunc() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 保守支援WebA・定時計測表示機能受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebA・定時計測表示機能受取パラメータ
         */
        public IFixtimeMeasDispFuncCP getFixtimeMeasDispFuncCP() {

            FixtimeMeasDispFuncCP cp = new FixtimeMeasDispFuncCP();
            // 結果の呼び戻しを設定
            cp.setExternalSystemUrlCallBack(this);

            // 東西OPC識別CD
            cp.setOpcsbtCd(confirmAlarmDetailCL.getEandwOpcDistingCd());
            // ビルIDを設定
            cp.setBillId(confirmAlarmDetailCL.getBillId());

            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「Ｐ－ＣＡＤ」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「Ｐ－ＣＡＤ」の表示可能フラグ
         */
        public boolean canVisibleCADInfoDisp() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 保守支援WebB・周知・規制情報受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・周知・規制情報受取パラメータ
         */
        public ICADInfoDispCP getCADInfoDispCP() {

            CADInfoDispCP cp = new CADInfoDispCP();
            // 結果の呼び戻しを設定
            cp.setExternalSystemUrlCallBack(this);
            return cp;
        }

        // III-V2-1 追加開始
        /**
         * <p>[概 要] メニューアイテム「作業警報判別」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「作業警報判別」の表示可能フラグ
         */
        public boolean canVisibleWorkAlarmJudge() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();
            
            // 端末種別がお客様端末以外且つ
            // 警報種別がSMJ、MJ、通信異常、停電、MNのいずれかだった場合
            if(!clientCommonInfo.isCustomerUser()
               && (KeihoSibtJudge.isSMJ(alarmInfo.getKeihousbtCd())
               || KeihoSibtJudge.isMJ(alarmInfo.getKeihousbtCd())
               || KeihoSibtJudge.isCommTrouble(alarmInfo.getKeihousbtCd())
               || KeihoSibtJudge.isMN(alarmInfo.getKeihousbtCd()))){
                
                return true;
            }

            return false;
        }

        /**
         * <p>[概 要] 作業警報判別機能受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 作業警報判別機能受取パラメータ
         */
        public IWorkAlarmJudgeCP getWorkAlarmJudgeCP() {

            WorkAlarmJudgeCP cp = new WorkAlarmJudgeCP();
            
            // 結果の呼び戻しを設定
            cp.setExternalSystemUrlCallBack(this);
            
            // 東西OPC識別CD
            cp.setOpcsbtCd(confirmAlarmDetailCL.getEandwOpcDistingCd());
            
            // 警報IDを設定
            cp.setKeihoId(alarmInfo.getGenId());
            
            return cp;
        }
        // III-V2-1 追加終了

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
                    MonitoringDialog dialog = MonitoringDialog.createDialog(
                            confirmAlarmDetailCL, ConfirmAlarmDetailCL.FUNCTION_NAME,
                            null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR,
                            MESSAGE_ID_CONNECT_EXCEPTION, MESSAGE_PARAM);

                    dialog.showDialog();
                } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.OPC_ERROR_CD) {
                    MonitoringDialog dialog = MonitoringDialog.createDialog(
                            confirmAlarmDetailCL, ConfirmAlarmDetailCL.FUNCTION_NAME,
                            null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, GET_OPC_ERROR);

                    dialog.showDialog();
                } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.SYS_ERROR_CD) {
                    MonitoringDialog dialog = MonitoringDialog.createDialog(
                            confirmAlarmDetailCL, ConfirmAlarmDetailCL.FUNCTION_NAME,
                            null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);

                    dialog.showDialog();
                } else {
                // III-V1-5-11 追加終了
                    MonitoringDialog dialog = MonitoringDialog.createDialog(confirmAlarmDetailCL,
                        ConfirmAlarmDetailCL.FUNCTION_NAME, null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_URL_ERROR,
                        new String[] {String.valueOf(code)});

                    dialog.showDialog();
                // III-V1-5-11 追加行
                }
                // ログ出力は行われていないがのちに実装が必要になったときは
                // SsoBrowserLauncher#startupBrowser(String, String) で実装するので
                // ここでのログ出力はＮＧ。

                // 現在は jp.co.nttf.sso.wrapper.SSOFacade#startupBrowser()
                // の処理がダミーの処理なので SSO_MSG_GENERAL_SUCCESS しかかえって来ません。
            }
        }

        /**
         * <p>[概 要] 外部システムを URL 起動処理の例外の通知を受けます。</p>
         * <p>[詳 細] このときにログの出力は行っていません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param e 外部システムを URL 起動処理の例外
         */
        public void callBackExternalSystemUrlException(Exception e) {
            // 入らないはず

            MonitoringDialog dialog = MonitoringDialog.createDialog(confirmAlarmDetailCL,
                ConfirmAlarmDetailCL.FUNCTION_NAME, null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);
            dialog.showDialog();

            // ログ出力
            // CWK2-0087 FC2 修正開始
            //ErrorLogHelper logHelper = new ErrorLogHelper();
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            // CWK2-0087 FC2 修正終了
            logHelper.setExecutorName(ConfirmAlarmDetailCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            // CWK2-0087 FC2 修正行
            //logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
            logHelper.setMessageId(MESSAGE_ID_EXCEPTION_LOG);
            // Exception を付与
            logHelper.setException(e);
            logHelper.writeLog();
        }

        /**
         * <p>[概 要] 連絡先一覧画面引渡しパラメータを作成し、ビル情報までを設定した
         *            パラメータを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param contactListCP 連絡先一覧画面引渡しパラメータ
         * @return 連絡先一覧画面引渡しパラメータ
         */
        private IContactListCP createContactListCP(IContactListCP contactListCP) {

            // PC画面出力用帳票出力イメージXML取得用
            ArrayList rowGroupList = new ArrayList();
            ConfirmAlarmDetailRowGroup rowGroup =
                new ConfirmAlarmDetailRowGroup(confirmAlarmDetailCL,
                                                ConfirmAlarmDetailCL.TABLE_COLUMN_SIZE,
                                                alarmInfo);
            rowGroupList.add(rowGroup);

            // 東西OPC識別CD
            contactListCP.setOpcSbtCd(confirmAlarmDetailCL.getEandwOpcDistingCd());
            // 対応基本ID   （未設定）
            // ブロック支店CD
            contactListCP.setSitenCd(confirmAlarmDetailCL.getBlockBranchCd());
            // 県域支店CD
            contactListCP.setEigyoCd(confirmAlarmDetailCL.getKenikiBranchCd());
            // サービスセンタCD
            contactListCP.setScCd(confirmAlarmDetailCL.getScCd());
            // ビルID
            contactListCP.setBillId(confirmAlarmDetailCL.getBillId());
            // 警報ID
            contactListCP.setKeihoId(alarmInfo.getGenId());
            // 起動元画面ID
            contactListCP.setGamenId(ConfirmAlarmDetailCL.FUNCTION_ID);
            // 添付ファイル数（未設定）
            try {

                // PC画面出力用帳票出力イメージXML
                contactListCP.setPcImageXml(
                        confirmAlarmDetailCL.createXmlFile(rowGroupList));

                // i-mode出力用帳票出力イメージXML
                contactListCP.setImImageXml(XMLCreator.createiModeXML(
                        new XMLCreatorParameters(confirmAlarmDetailCL, alarmInfo)));

            } catch (Exception e) {

                // システム異常ログを出力
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(ConfirmAlarmDetailCL.FUNCTION_NAME);
                logHelper.setUserId((ClientCommonInfo.getInstance())
                    .getUserId());
                // CWK2-0087 FC2 修正行
                //logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
                logHelper.setMessageId(MESSAGE_ID_EXCEPTION_LOG);
                logHelper.setException(e);
                logHelper.writeLog();

                // ダイアログ出力
                if (monitoringDialog == null) {
                    monitoringDialog = MonitoringDialog.createDialog(confirmAlarmDetailCL,
                                                                     confirmAlarmDetailCL.getTitle(), null,
                                                                     DialogConstants.BUTTON_KIND_OK,
                                                                     DialogConstants.MESSAGE_KIND_ERROR,
                                                                     MESSAGE_ID_EXCEPTION);
                    monitoringDialog.showDialog();
                }
            }

            // PC画面出力用XSLTファイル名
            contactListCP.setPcXsltFileNm(XslFileNameConstants.PC_XSL_MONITOR_01);
            // i-mode出力用XSLTファイル名
            contactListCP.setImXsltFileNm(XslFileNameConstants.I_MODE_XSL_MONITOR_01);
            // 添付ファイル（未設定）

            return contactListCP;
        }

        /**
         * <p>[概 要] イベント履歴検索条件設定機能の画面間遷移パラメータを
         *            作成しビル情報までを設定したパラメータを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return イベント履歴検索条件設定機能の画面間遷移パラメータ
         */
        private EventHistorySrchCP createEventHistorySrchCP() {

            // イベント履歴検索条件設定機能の画面間遷移パラメータ
            EventHistorySrchCP eventHistorySrchCP = new EventHistorySrchCP();

            // 東西OPC識別CD
            eventHistorySrchCP.setWeOpcFlg(confirmAlarmDetailCL.getEandwOpcDistingCd());
            // 画面フラグ    （未設定）
            // 対応基本ID   （未設定）
            // ブロック支店CD
            eventHistorySrchCP.setSitenCd(confirmAlarmDetailCL.getBlockBranchCd());
            // 県域支店CD
            eventHistorySrchCP.setEigyoCd(confirmAlarmDetailCL.getKenikiBranchCd());
            // サービスセンタCD
            eventHistorySrchCP.setScCd(confirmAlarmDetailCL.getScCd());
            // ビルID
            eventHistorySrchCP.setBillId(confirmAlarmDetailCL.getBillId());

            return eventHistorySrchCP;
        }

        /**
         * <p>[概 要] 設備運転状況項目クラスを作成し、件数、試験項目名称、処理番号を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param functionCallId 呼び出しID
         * @return 設備運転状況項目クラス
         */
        private OpeStatBO createOpeStatInfo(String functionCallId) {

            // 設備運転状況項目
            OpeStatBO opeStatBOWork = new OpeStatBO();
            // 機能ID
            opeStatBOWork.setSenderFunctionId(confirmAlarmDetailCL.getFunctionId());
            // 機能名
            opeStatBOWork.setSenderFunctionName(confirmAlarmDetailCL.getTitle());
            // 東西OPC識別CD
            opeStatBOWork.setEandwOpcDistingCd(confirmAlarmDetailCL.getEandwOpcDistingCd());
            // 監視装置ID
            opeStatBOWork.setSotiId(alarmInfo.getSotiId());
            // 呼び出しID
            opeStatBOWork.setFunctionCallId(functionCallId);

            try {
                // 設備運転状況項目取得処理を呼び出す
                OpeStatInfoGetUtil.getOpeStatInfo(opeStatBOWork);
            } catch (Exception e) {
                return null;
            }
            return opeStatBOWork;
        }

        // IV-V1-2-3 追加開始
        /**
         * <p>[概 要] メニューアイテム「対応情報検索」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「対応情報検索」の表示可能フラグ
         */
        public boolean canVisibleSupportInfoSearchCondSetupFilter() {
            return true;
        }
        
        /**
         * <p>[概 要] 対応情報検索条件設定の画面間パラメータを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 対応情報検索条件設定の画面間パラメータを返します
         */
        public SupportInfoSearchCondSetupCP getSupportInfoSearchCondSetupFilterCP() {
          
          SupportInfoSearchCondSetupCP supportFilterCP = new SupportInfoSearchCondSetupCP();
          
          // 東西OPC識別CD
          supportFilterCP.setOpcSbtCd(confirmAlarmDetailCL.getEandwOpcDistingCd());
          // ブロック支店CD
          supportFilterCP.setSitenCd(confirmAlarmDetailCL.getBlockBranchCd());
          // 県域支店CD
          supportFilterCP.setEigyoCd(confirmAlarmDetailCL.getKenikiBranchCd());
          // サービスセンタCD
          supportFilterCP.setScCd(confirmAlarmDetailCL.getScCd());
          // ビルID
          supportFilterCP.setBillId(confirmAlarmDetailCL.getBillId());
          // 設置フロアCD
          supportFilterCP.setFloorCd(alarmInfo.getFloorCd());
          // 監視装置ID
          supportFilterCP.setSotiId(alarmInfo.getSotiId());
          
          return supportFilterCP;
        }
        // IV-V1-2-3 追加終了
    }
}

/**
 * <p>[概 要] 画面のフォーカス変更を受け取るアダプタです。</p>
 * <p>[詳 細] 警報確認詳細画面が最前面でなくなった時コンテキストメニューが
 *            表示されていた場合にそのコンテキストメニューを非表示にします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 久保 崇
 */
class WindowFocusAdapter implements WindowFocusListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmDetailMouseAdapter.java,v 1.4 2017/06/06 04:12:49 soya.suzuki Exp $";

    /**
     * コンテキストメニューです。
     */
    private final BaseFilterPopupMenu menu;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMenu コンテキストメニュー
     */
    WindowFocusAdapter(BaseFilterPopupMenu newMenu) {

        menu = newMenu;
    }

    /**
     * <p>[概 要] Window がフォーカスされた Window に設定されたときに呼び出されます。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e ウィンドイベント
     */
    public void windowGainedFocus(WindowEvent e) {

    }

    /**
     * <p>[概 要] Window がフォーカスされた Window ではなくなったときに呼び出されます。</p>
     * <p>[詳 細] コンテキストメニューが表示されている場合は
     *            コンテキストメニューを非表示にします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e ウィンドイベント
     */
    public void windowLostFocus(WindowEvent e) {

        if (menu != null && menu.isShowing()) {
            menu.setVisible(false);
        }
    }
}

/**
 * <p>[概 要] データモデルアダプタです。</p>
 * <p>[詳 細] 定間隔計測画面の「テーブル」のデータモデルが変更された時にポップアップメニューが表示されていた場合
 *            そのポップアップメニューを非表示にします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/06 CWK2-0050 PT3 対応により削除。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 久保 崇
 * @author 2006/09/06 西村 正英 CWK2-0050 PT3 バグ修正
 */
//class TableDataAdapter implements JCTableDataListener {
//
//    /**
//     * 履歴情報格納変数です。
//     */
//    private static final String rcsid = "$Id: ConfirmAlarmDetailMouseAdapter.java,v 1.4 2017/06/06 04:12:49 soya.suzuki Exp $";
//
//    /**
//     * コンテキストメニューです。
//     */
//    private BaseFilterPopupMenu menu = null;
//
//    /**
//     * <p>[概 要] コンストラクタです。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newMenu コンテキストメニュー
//     */
//    TableDataAdapter(BaseFilterPopupMenu newMenu) {
//        menu = newMenu;
//    }
//
//    /**
//     * <p>[概 要] テーブルデータモデルが変更されたことをリスナーに通知します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param tableDataEvent テーブルデータイベント
//     */
//    public void dataChanged(JCTableDataEvent tableDataEvent) {
//        // テーブルのデータが変更されたときにポップアップを表示している行と現在表示している行が
//        // 同じとは限らないのでテーブルのデータが変更されたときはポップアップメニューを消去する。
//        if (menu != null && menu.isVisible()) {
//            menu.setVisible(false);
//        }
//    }
//}

/*
 * $Log: ConfirmAlarmDetailMouseAdapter.java,v $
 * Revision 1.4  2017/06/06 04:12:49  soya.suzuki
 * III-V1-5-10 変更 CDレビュー反映（1.インポート削除箇所に削除コメントを記載）
 *
 */
