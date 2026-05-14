package jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator;

// CWK2-0002SP 追加行
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
// CWK2-0002SP 削除行
//import java.text.SimpleDateFormat;
// CWK2-0084MA 追加行
import java.lang.reflect.InvocationTargetException;
import java.util.Date;
// CWK2-0002SP 追加行
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
// CWK2-0004S後 追加開始
import java.util.regex.Matcher;
import java.util.regex.Pattern;
// CWK2-0004S後 追加終了
//CWK2-0084MA 削除行
//import java.util.Timer;
//CWK2-0084MA 削除行
//import java.util.TimerTask;
import javax.swing.Icon;
import javax.swing.ImageIcon;
// CWK2-0084MA 追加行
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
// CWK2-0002SP 追加行
import javax.swing.border.BevelBorder;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// CWK2-0002SP 追加行
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
// CWK2-0002SP 追加行
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
// II-V1-5-7 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// CWK2-0002SP 追加行
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.UserInfoUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.control.ICsMessageListener;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenu;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePopupMenu;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
// IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
// IV-V1-2-1 削除開始
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
// IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.base.net.IStationedPathDisconnectEvent;
import jp.co.ntt_f.ops.client.base.net.IStationedPathDisconnectListener;
import jp.co.ntt_f.ops.client.base.net.IStationedPathReconnectEvent;
import jp.co.ntt_f.ops.client.base.net.IStationedPathReconnectListener;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// II-V1-5-7 削除行
//import jp.co.ntt_f.ops.client.common.util.misc.MapSysUtil;
import jp.co.ntt_f.ops.client.common.util.misc.MenuIndicatorUtil;
// II-V1-5-7 追加行
import jp.co.ntt_f.ops.client.common.util.misc.SsoBrowserLauncher;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringEvent;
//v2_2-18 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonAlarmTermKindInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.ManyAlarmMaskInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.UdgenAlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.UnconfirmedArmInfo;
//v2_2-02 削除行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmlist.ConfirmAlarmListCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttnlist.BilSttnListCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlist.BkupAlarmGenSttnListCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.commtrblgensttnlist.CommTrblGenSttnListCL;
//v2_2-18 削除行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.powerfailgensttnlist.PowerfailGenSttnListCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlist.TrblGenSttnListCL;
//v2_2-18 追加開始
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor.PowerfailMonitorCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor.PowerfailMonitorCP;
//v2_2-18 追加終了
import jp.co.ntt_f.ops.client.monitoring.termmanage.setuptarget.dispmonitorareamesrinfocustterm.DispMonitorAreaMesrInfoCustTermCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.setuptarget.setupalarmconfirmctrlterm.SetupAlarmConfirmCtrlTermCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorarea.DispMonitorAreaCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorsetupsttncustterm.DispMonitorSetupSttnCustTermCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorsttnmonitorterm.DispMonitorSttnMonitorTermCL;
import jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfosetup.OpeStatInfoSetupCL;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispCL;
import jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.remotectrlpswdinput.RemoteCtrlPswdInputCL;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.operation.test.systemalarmtest.systemalarmtest.SystemAlarmTestCL;
//CWK2-0084MA 追加行
import jp.co.ntt_f.ops.client.support.common.IDialogCallBack;
//CWK2-0084MA 追加行
import jp.co.ntt_f.ops.client.support.common.SComCallBackDialog;
// IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCL;
//import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCP;
// IV-V1-2-1 削除終了
import jp.co.ntt_f.ops.client.support.control.MenuIndicatorCsMessageDispatcher;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCL;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCP;

//v3_2-035 追加行
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListCL;
//CWK2-0146SP 削除行
//import jp.co.ntt_f.ops.client.support.support.alarm.alarmnotice.AlarmNoticeCL;
//CWK2-0146SP 追加行
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.client.support.support.alarm.alarmnotice.AlarmNoticeHistoryManage;
//v3_2-035 削除行
//import jp.co.ntt_f.ops.client.support.support.alarm.systemalarmsetuplist.SystemAlarmSetupListCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfolist.SupportInfoListCL;
// CWK2-0019 SP 追加行
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup.SupportInfoSearchCondSetupCL;
import jp.co.ntt_f.ops.common.constants.FunctionNumConstants;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
// CWK2-0051 SP,CWK2-0052 SP 追加行
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.general.menuindicator.menuindicator.MenuIndicatorBO;
// CWK2-0051 SP,CWK2-0052 SP 追加行
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.InitialLoadingStartBO;
// III-V1-5-1 削除開始
//import jp.co.ntt_f.ops.sysutil.dr.change.DRChangeCL;
//import jp.co.ntt_f.ops.sysutil.dr.recover.DRRecoverCL;
// III-V1-5-1 削除終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//CWK2-0007FC2 削除行
//import jp.co.nttf.sso.common.SSOConst;
// II-V1-5-7 追加行
import jp.co.nttf.sso.common.SSOConst;
import jp.co.nttf.sso.wrapper.SSOFacade;
// IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除開始
// v3_2-35 追加開始
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo.NoticeInfoManage;
// v3_2-35 追加終了

/**
 * <p>[概 要] メニューインジケータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/01/11 CWK2-0167PT  対応。
 *            2006/01/24 CWK2-0529SI2 対応。
 *            2006/02/14 CWK2-0259PT  対応。
 *            2006/03/22 CWK2-0226PT  対応。
 *            2006/04/10 CWK2-0002SP  対応。
 *            2006/04/19 CWK2-0051SP,CWK2-0052SP 対応。
 *            2006/04/25 CWK2-0019SP  対応。
 *            2006/05/01 CWK2-0027FC,CWK2-0039FC,CWK2-0113FC,CWK2-0136SP 対応。
 *            2006/07/12 CWK2-0135PT2 対応。
 *            2006/07/21 CWK2-0146SP  対応。
 *            2006/08/03 CWK2-0084MA  対応。
 *            2006/08/03 CWK2-0007FC2 対応。
 *            2006/08/10 CWK2-0252PT2 対応。
 *            2006/12/22 CWK2-0004S後 対応。
 *            2007/01/16 v2_2-02 変更
 *            2007/02/03 v2_2-18 変更
 *            2007/03/30 CW22-0224SI 変更
 *            2007/12/19 v3_2-35 変更
 *            2008/01/23 v3_2-035 変更
 *            2012/06/18 II-V1-5-7 変更
 *            2017/06/06 III-V1-5-1 変更
 *            2022/12/06 CWIII-2060 対応
 *            2026/03/16 IV-V1-2-1 対応</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.9 $</p>
 * @author 李 昭連  初版
 * @author 2006/01/24 鈴木 崇夫 CWK2-0529SI2 対応
 * @author 2006/02/14 千葉 哲也 CWK2-0259PT  対応
 * @author 2006/03/22 千葉 哲也 CWK2-0226PT  対応
 * @author 2006/04/10 西村 正英 CWK2-0002SP  対応
 * @author 2006/04/19 原口 雅則 CWK2-0051SP,CWK2-0052SP 対応
 * @author 2006/04/25 原口 雅則 CWK2-0019SP  対応
 * @author 2006/05/01 西村 正英 CWK2-0027FC,CWK2-0039FC,CWK2-0113FC,CWK2-0136SP 対応
 * @author 2006/07/12 西村 正英 CWK2-0135PT2 対応
 * @author 2006/07/21 藤本 勇人 CWK2-0146SP  対応
 * @author 2006/08/03 藤本 勇人 CWK2-0084MA  対応
 * @author 2006/08/03 藤本 勇人 CWK2-0007FC2 対応
 * @author 2006/08/10 西村 正英 CWK2-0252PT2 対応
 * @author 2006/12/22 梶村 健太 CWK2-0004S後 対応
 * @author 2007/01/16 中嶋 善夫 v2_2-02 変更
 * @author 2007/02/03 中嶋 善夫 v2_2-18 変更
 * @author 2007/03/30 方 頴慧 CW22-0224SI 変更
 * @author 2007/12/19 井堀 亮佑 v3_2-35 変更
 * @author 2008/01/23 胡　佳平　v3_2-035 変更
 * @author 2012/06/18 林 範そく II-V1-5-7 変更
 * @author 2017/06/06 田頭 翼 III-V1-5-1 変更
 * @author 2022/12/06 松山 勝彦 CWIII-2060 対応
 * @author 2026/03/16 久保田 萌実 IV-V1-2-1 対応
 */
public final class MenuIndicatorCL extends AbstractAsyncFrame
// CWK2-0084MA 修正開始
//    implements ICsMessageListener, IStationedPathDisconnectListener, IStationedPathReconnectListener {
    implements ICsMessageListener, IStationedPathDisconnectListener, IStationedPathReconnectListener, IDialogCallBack {
//  CWK2-0084MA 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MenuIndicatorCL.java,v 1.9 2017/07/25 06:31:36 t.tagashira Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MenuIndicatorCL.class);

    /**
     * 機能名に画面IDを設定します。
     */
    public static final String FUNCTION_ID = "I010100";

    /**
     * 機能名にログインの画面名を設定します。
     */
    public static final String FUNCTION_NAME = "メニューインジケータ";

    /**
     * ユーザ選択時、該当ユーザが存在しなかった場合のメッセージIDです。
     */
    private static final String NO_SUCH_USER = "CI01007";

    /**
     * 認証APIでユーザ情報取得失敗したときに出力するメッセージIDです。
     */
    private static final String API_GETINFOMATION_ERROR = "CI01001";

    // CWK2-0007FC2 削除開始
//    /**
//     * 認証APIでユーザ属性取得失敗したときに出力するメッセージIDです。
//     */
//    private static final String API_ATTRIBUTE_ERROR = "CI01005";
    // CWK2-0007FC2 削除終了

    // CWK2-0007FC2 削除開始
    ///**
    // * ログアウトに失敗した場合に出力するメッセージＩＤです。
    // */
    //private static final String INITIALIZED_ERROR = "CI01004";
    //
    ///**
    // * ログアウトに失敗した場合に出力するメッセージＩＤです。
    // */
    //private static final String UNEXPECTED_ERROR = "CI01004";
    //
    ///**
    // * ログアウトに失敗した場合に出力するメッセージＩＤです。
    // */
    //private static final String NULL_ACCESS_TICKET_ERROR = "CI01004";
    //
    ///**
    // * ログアウトに失敗した場合に出力するメッセージＩＤです。
    // */
    //private static final String BAD_ACCESS_TICKET_ERROR = "CI01004";
    //
    ///**
    // * ログアウトに失敗した場合に出力するメッセージＩＤです。
    // */
    //private static final String LOGOUT_ERROR = "CI01004";
    // CWK2-0007FC2 削除終了

    // CWK2-0027FC,CWK2-0039FC 削除開始
//    /**
//     * 処理例外の場合のメッセージＩＤです。
//     */
//    private static final String MESSAGE_ID_EXCEPTION = "CZ00102";
//
//    /**
//     * システム異常エラーのログメッセージＩＤです。
//     */
//    private static final String SYSTEM_ERROR_MESSAGE = "LZ00104";
//
//    /**
//     * 地図情報エラー時(ERROR)のメッセージＩＤです。
//     */
//    private static final String MAP_ERROR_MESSAGE_C = "CZ00109";
//
//    /**
//     * 地図情報エラー時(INFORMATION)のメッセージＩＤです。
//     */
//    private static final String MAP_INFORMATION_MESSAGE_C = "CZ00110";
//
//    /**
//     * 地図情報エラー時(WARNING)のメッセージＩＤです。
//     */
//    private static final String MAP_WARNING_MESSAGE_C = "CZ00111";
//
//    /**
//     * 地図情報エラー時(ERROR)のログメッセージＩＤです。
//     */
//    private static final String MAP_ERROR_MESSAGE_L = "LZ00115";
//
//    /**
//     * 地図情報エラー時(INFORMATION)のログメッセージＩＤです。
//     */
//    private static final String MAP_INFORMATION_MESSAGE_L = "LZ00116";
//
//    /**
//     * 地図情報エラー時(WARNING)のログメッセージＩＤです。
//     */
//    private static final String MAP_WARNING_MESSAGE_L = "LZ00117";
    // CWK2-0027FC,CWK2-0039FC 削除終了

    // CWK2-0002SP 追加開始
    /**
     * メモリしきい値の取得に失敗した場合にログ出力するメッセージ ID です。
     */
    private static final String ID_MEMORY_THRESHOLD_ERROR = "LI01009";

    /**
     * リソース監視間隔の取得に失敗した場合にログ出力するメッセージ ID です。
     */
    private static final String ID_PERIOD_TIME_ERROR = "LI01010";

    // CWK2-0136SP 追加開始
    /**
     * メモリ使用率がメモリしきい値を超えた場合にログ出力するメッセージ ID です。
     */
    private static final String ID_MEMORY_THRESHOLD_OVER = "LI01011";

    /**
     * メモリ状態が通常復帰した場合にログ出力するメッセージ ID です。
     */
    private static final String ID_MEMORY_STATE_RETURN = "LI01012";
    // CWK2-0136SP 追加終了

    /**
     * Hashtable からメモリしきい値を取得するためのキーです。
     */
    private static final String KEY_MEMORY_THRESHOLD = "MEMORY_THRESHOLD";

    /**
     * Hashtable からリソース監視間隔を取得するためのキーです。
     */
    private static final String KEY_PERIOD_TIME = "PERIOD_TIME";
    // CWK2-0002SP 追加終了

    // CWK2-0004S後 追加開始
    /**
     * Hashtable からメモリ閾値逸脱チェック回数を取得するためのキーです。
     */
    private static final String KEY_MEMORY_DEVIATE_CHECK_COUNT = "MEMORY_DEVIATE_CHECK_COUNT";
    // CWK2-0004S後 追加終了

    // CWK2-0052 SP 追加開始
    /**
     * 監視端末で監視対象外の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_OUTOFMONITOR = "CI01015";

    /**
     * 災対・情報表示・お客様監視端末で監視対象外の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_OUTOFMONITOR_NOAREA = "CI01016";
    // CWK2-0052 SP 追加終了

    // CWK2-0019 SP 追加開始
    /**
     * 対応検索画面の二重起動のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_DUPLICATION_ERROR = "CF11005";
    // CWK2-0019 SP 追加終了

    // II-V1-5-7 追加開始
    /**
     * ＵＲＬ起動処理で失敗した場合のメッセージＩＤ
     */
    private static final String MESSAGE_ID_URL_ERROR = "CZ00113";

    /**
     * ＵＲＬ起動処理で失敗した場合の警告ログのメッセージＩＤです。
     */
    private static final String MESSAGE_ID_URL_WARN_LOG = "LZ00124";

    /**
     * システム異常の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    /**
     * システム異常の場合のログメッセージＩＤです。
     */
    private static final String MESSAGE_LOG_ID_EXCEPTION = "LZ00104";
    // II-V1-5-7 追加終了

    /**
     * メニューインジケータで使用するボタンのサイズ定義です。
     */
    private static final Dimension BUTTON_SIZE = new Dimension(100, 18);

    /**
     * メニューインジケータで使用するアイコンのサイズ定義です。
     */
    private static final Dimension ICON_SIZE = new Dimension(30, 30);

/*----- アイコン定義 -----*/
    /**
     * 監視状態インジケータ正常のアイコンです。
     */
    private static final Icon ICON_KANSHI_NORMAL =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_n.gif");

    /**
     * 監視状態インジケータ一方が接続、もう一方が初期ロードの時のアイコンです。
     */
    private static final Icon[] ICON_KANSHI_EITHER_LOAD =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_cl.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_cl.gif")};

    /**
     * 監視状態インジケータ東パス切断中、西パス初期ロード中のアイコンです。
     */
    private static final Icon[] ICON_KANSHI_WL_ED =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_wled.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_wled.gif")};

    /**
     * 監視状態インジケータ西パス切断中、東パス初期ロード中のアイコンです。
     */
    private static final Icon[] ICON_KANSHI_WD_EL =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_wdel.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_wdel.gif")};

    /**
     * 監視状態インジケータ西パス切断中、東パス接続中のアイコンです。
     */
    private static final Icon[] ICON_KANSHI_WD_EC =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_wdec.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_wdec.gif")};

    /**
     * 監視状態インジケータ東パス切断中、西パス接続中のアイコンです。
     */
    private static final Icon[] ICON_KANSHI_WC_ED =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_wced.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_wced.gif")};

    /**
     * 監視状態インジケータ両パス切断中のアイコンです。
     */
    private static final Icon[] ICON_KANSHI_WD_ED =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_wded.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_wded.gif")};

    /**
     * 監視状態インジケータ西パス接続中のアイコンです。
     */
    private static final Icon ICON_KANSHI_WC =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_wc.gif");

    /**
     * 監視状態インジケータ西パス初期ロード中のアイコンです。
     */
    private static final Icon[] ICON_KANSHI_WL =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_wl.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_wl.gif")};

    /**
     * 監視状態インジケータ西パス切断中のアイコンです。
     */
    private static final Icon[] ICON_KANSHI_WD =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_wd.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_wd.gif")};

    /**
     * 監視状態インジケータ東パス接続中のアイコンです。
     */
    private static final Icon ICON_KANSHI_EC =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_ec.gif");

    /**
     * 監視状態インジケータ東パス初期ロード中のアイコンです。
     */
    private static final Icon[] ICON_KANSHI_EL =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_el.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_el.gif")};

    /**
     * 監視状態インジケータ東パス切断中のアイコンです。
     */
    private static final Icon[] ICON_KANSHI_ED =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_ed.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "kansi_ed.gif")};

    /**
     * 警報確認詳細待ちインジケータ正常のアイコンです。
     */
    private static final Icon ICON_NCONFIRM_NORMAL =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "nconfirm_1.gif");

    /**
     * 警報確認詳細待ちインジケータ異常・重要警報発生のアイコンです。
     */
    private static final Icon[] ICON_NCONFIRM_SMJ =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "nconfirm_2_1.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "nconfirm_2_2.gif")};

    /**
     * 警報確認詳細待ちインジケータ異常・一般警報発生のアイコンです。
     */
    private static final Icon[] ICON_NCONFIRM_OTHER =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "nconfirm_3_1.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "nconfirm_3_1.gif")};

    /**
     * 非表示時用アイコンです。
     */
    private static final Icon ICON_NON_DISP =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "non_disp.gif");

    /**
     * 故障発生通知インジケータ正常のアイコンです。
     */
    private static final Icon ICON_TRBLISSUE_NORMAL =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "trblissue_1.gif");

    /**
     * 故障発生通知インジケータ異常・ＳＭＪ警報発生のアイコンです。
     */
    private static final Icon[] ICON_TRBLISSUE_SMJ =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "trblissue_2_1.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "trblissue_2_2.gif")};

    /**
     * 故障発生通知インジケータ異常・ＭＪ警報発生のアイコンです。
     */
    private static final Icon[] ICON_TRBLISSUE_MJ =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "trblissue_5_1.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "trblissue_5_1.gif")};

    /**
     * 故障発生通知インジケータ異常・ＭＮ警報発生のアイコンです。
     */
    private static final Icon[] ICON_TRBLISSUE_MN =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "trblissue_3_1.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "trblissue_3_1.gif")};

    /**
     * 故障発生通知インジケータ異常・多発マスク設定発生のアイコンです。
     */
    private static final Icon[] ICON_TRBLISSUE_MASK =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "trblissue_4_1.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "trblissue_4_1.gif")};

    /**
     * 停電発生通知インジケータ正常のアイコンです。
     */
    private static final Icon ICON_POWERFAIL_NORMAL =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "powerfail_1.gif");

    /**
     * 停電発生通知インジケータ異常・停電警報発生のアイコンです。
     */
    private static final Icon[] ICON_POWERFAIL_TROUBLE =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "powerfail_2_1.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "powerfail_2_1.gif")};
    // IV-V1-2-1 削除開始
    ///**
    // * 停電発生通知インジケータ異常・一般警報発生のアイコンです。
    // */
    //private static final Icon[] ICON_POWERFAIL_MASK =
        //{new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "powerfail_3_1.gif"),
         //new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "powerfail_3_1.gif")};
    // IV-V1-2-1 削除開始
    /**
     * 通信異常発生通知インジケータ正常のアイコンです。
     */
    private static final Icon ICON_COMM_NORMAL =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "alarmtrbl_1.gif");

    /**
     * 通信異常発生通知インジケータ異常・一般警報発生のアイコンです。
     */
    private static final Icon[] ICON_COMM_TROUBLE =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "alarmtrbl_2_1.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "alarmtrbl_2_1.gif")};

    /**
     * 蓄電池放電・充電インジケータ正常のアイコンです。
     */
    private static final Icon ICON_STRGBAT_1 =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "strgbat_1.gif");

    /**
     * 蓄電池放電・充電インジケータ異常・蓄電池放電中発生のアイコンです。
     */
    private static final Icon[] ICON_STRGBAT_DISCHARGE =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "strgbat_2_1.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "strgbat_2_1.gif")};

    /**
     * 蓄電池放電・充電インジケータ異常・蓄電池充電中発生のアイコンです。
     */
    private static final Icon[] ICON_STRGBAT_CHARGE =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "strgbat_3_1.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "strgbat_3_1.gif")};

    /**
     * 警報マスクインジケータ正常のアイコンです。
     */
    private static final Icon ICON_ALARM_MASK_NORMAL =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "alarmmask_1.gif");

    /**
     * 警報マスクインジケータ異常のアイコンです。
     */
    private static final Icon[] ICON_ALARM_MASK_TROUBLE =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "alarmmask_2_1.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "alarmmask_2_1.gif")};

    /**
     * エンジン運転インジケータ正常のアイコンです。
     */
    private static final Icon ICON_ENGOPE_NORMAL =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "engope_1.gif");

    /**
     * エンジン運転インジケータ異常・エンジン故障警報発生のアイコンです。
     */
    private static final Icon[] ICON_ENGINE_TROUBLE =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "engope_2_1.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "engope_2_1.gif")};

    /**
     * エンジン運転インジケータ異常・エンジン運転警報発生のアイコンです。
     */
    private static final Icon[] ICON_ENGINE_OPERATION =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "engope_3_1.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "engope_3_1.gif")};

    /**
     * Ｂ系警報インジケータ正常のアイコンです。
     */
    private static final Icon ICON_BK_NORMAL =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "bkupre_1.gif");

    /**
     * Ｂ系警報インジケータ異常・ＭＪ発生中のアイコンです。
     */
    private static final Icon[] ICON_BK_MJ =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "bkupre_2_1.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "bkupre_2_1.gif")};

    /**
     * Ｂ系警報インジケータ異常・通信異常発生中のアイコンです。
     */
    private static final Icon[] ICON_BK_COMM =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "bkupre_2_1.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "bkupre_2_1.gif")};

    /**
     * Ｂ系警報インジケータ異常・停電発生中のアイコンです。
     */
    private static final Icon[] ICON_BK_POWERFAIL =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "bkupre_5_1.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "bkupre_5_1.gif")};

    /**
     * Ｂ系警報インジケータ異常・ＭＮ警報発生のアイコンです。
     */
    private static final Icon[] ICON_BK_MN =
        {new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "bkupre_4_1.gif"),
         new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "bkupre_4_1.gif")};

    /**
     * ログアウトのアイコンです。
     */
    private static final Icon ICON_LOGOUT =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "logout.gif");

    /**
     * パトランプのアイコンです。
     */
    private static final Icon ICON_PATLIGHT =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "patlight.gif");
/*------------------------------*/

    // CWK2-0136SP 追加開始
    /**
     * 前回のメモリ状態が逸脱である事を示します。
     */
    private static final int MEMORY_STATE_DEVIATING = 1;

    /**
     * 前回のメモリ状態が通常である事を示します。
     */
    private static final int MEMORY_STATE_USUALLY = 2;
    // CWK2-0136SP 追加終了

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static MenuIndicatorCL thisInstance = null;

    /**
     * ユーザIDの格納される要素番号です。
     */
    private static final int ARRAYNUM_ID = 0;

    /**
     * ユーザ名称(漢字)の格納される要素番号です。
     */
    private static final int ARRAYNUM_NAME = 1;

    /**
     * ユーザ名称(ふりがな)の格納される要素番号です。
     */
    private static final int ARRAYNUM_FURIGANA = 2;

    /**
     * メニューインジケータのデフォルトの x 座標です。
     */
    private final int defaultX = 0;

    /**
     * メニューインジケータのデフォルトの y 座標です。
     */
    private final int defaultY = 0;

    /**
     * メニューインジケータのデフォルトの幅です。
     */
    private final int defaultWidth = 1024;

    /**
     * メニューインジケータのデフォルトの高さです。
     */
    private final int defaultHeight = 40;

/*----- 監視状態インジケータの状態変化を起こす元となったイベントを表す区分 -----*/
    /**
     * 動作契機が初期表示である事を表す定数です。
     */
    private static final int CALLED_INITIALIZE = 0;

    /**
     * 動作契機が初期ロード開始である事を表す定数です。
     */
    private static final int CALLED_LOAD_START = 1;

    /**
     * 動作契機が初期ロード終了である事を表す定数です。
     */
    private static final int CALLED_LOAD_END = 2;

    /**
     * 動作契機が常駐パス切断である事を表す定数です。
     */
    private static final int CALLED_DISCONNECT = 3;

    /**
     * 動作契機が常駐パス再接続である事を表す定数です。
     */
    private static final int CALLED_CONNECT = 4;

    /**
     * 動作契機が激甚切替である事を表す定数です。
     */
    private static final int CALLED_GEKIJIN = 5;
/*------------------------------*/

/*----- OPC識別 -----*/
    /**
     * 東西への接続を表す区分です。
     */
    private static final int OPC_KBN_ALL  = 0;

    /**
     * 東への接続を表す区分です。
     */
    private static final int OPC_KBN_EAST = OpsSbtCdConstants.EAST;

    /**
     * 西への接続を表す区分です。
     */
    private static final int OPC_KBN_WEST = OpsSbtCdConstants.WEST;
/*------------------------------*/

/*----- 警報キャッシュ取得情報 -----*/
    /**
     * 警報キャッシュから取得したデータの中のビル情報が格納されているインデックスです。
     */
    private static final int BILL_INFO_INDEX = 0;

    /**
     * 警報キャッシュから取得したデータの中の多発マスク情報が格納されているインデックスです。
     */
    private static final int MANY_MASK_INFO_INDEX = 1;

/*----- 監視状態インジケータの状態判定に用いる区分 -----*/
    /**
     * 監視状態インジケータに非表示である事を表します。
     */
    private static final int PATH_NONDISP = 0;

    /**
     * 監視状態インジケータに接続の状態で表示する事を表します。
     */
    private static final int PATH_CONNECT = 1;

    /**
     * 監視状態インジケータに初期ロードの状態で表示する事を表します。
     */
    private static final int PATH_LOAD = 2;

    /**
     * 監視状態インジケータに未接続の状態で表示する事を表します。
     */
    private static final int PATH_DISCONNECT = 3;

    /**
     * 監視状態インジケータのツールチップに通常運用中（非表示）で表示する事を表します。
     */
    private static final int GEKIJIN_NORMAL = 0;

    /**
     * 監視状態インジケータのツールチップに激甚切替え中で表示する事を表します。
     */
    private static final int GEKIJIN_CHANGE = 1;

    /**
     * 監視状態インジケータのツールチップに切戻し中で表示する事を表します。
     */
    private static final int GEKIJIN_RETURN = 2;

    // CWK2-0084MA 追加開始
    /**
     * ダイアログＩＤ：内部音鳴動させたダイアログのＩＤ
     */
    private static final String DIALOG_ID_ALARM_ON = "ALARM_ON";
    // CWK2-0084MA 追加終了

    /**
     * 現在の東パス接続状態です。
     */
    private int eastPathState = 0;

    /**
     * 現在の西パス接続状態です。
     */
    private int westPathState = 0;

    /**
     * 現在の西OPCの激甚状態です。
     */
    private int westGekijinSbt = GEKIJIN_NORMAL;

    /**
     * 現在の東OPCの激甚状態です。
     */
    private int eastGekijinSbt = GEKIJIN_NORMAL;
/*------------------------------*/

// CWK2-0259PTバグ削除開始
/*----- 初期ロード中フラグ -----*/
//    /**
//     * 東パスの初期ロードです。
//     */
//    private boolean eastInitialLoadFlg = false;
//
//    /**
//     * 西パスの初期ロードフラグです。
//     */
//    private boolean westInitialLoadFlg = false;
/*------------------------------*/
// CWK2-0259PTバグ削除終了

/*----- 激甚フラグ -----*/
    /**
     * 前回の東OPC激甚状態です。
     */
    private int lastEastGekijinFlg = NullValueConstants.INT_NULL;

    /**
     * 前回の西OPC激甚状態です。
     */
    private int lastWestGekijinFlg = NullValueConstants.INT_NULL;
/*------------------------------*/

    // CWK2-0002SP 追加開始
    /**
     * メモリしきい値です。
     */
    private int memoryThreshold = NullValueConstants.INT_NULL;
    // CWK2-0002SP 追加終了

    // CWK2-0004S後 追加開始
    /**
     * メモリ閾値逸脱チェック回数です。（通常はClientInitFin.xmlで指定します。取得できなかった場合、デフォルト値（５回）になります。）
     */
    private int memoryDeviateCheckCount = 5;

    /**
     * メモリ閾値連続逸脱回数です（デフォルト値：０回）。
     */
    private int memoryStateDeviatingCnt = 0;
    // CWK2-0004S後 追加終了

    // CWK2-0136SP 追加開始
    /**
     * 前回のメモリ状態です。
     */
    private int oldMemoryState = NullValueConstants.INT_NULL;
    // CWK2-0136SP 追加終了

    /**
     * タイマーイベントの点滅間隔です。
     */
    private final long blinkInterval = 1000;

    /**
     * タイマーイベントの点滅遅延値です。
     */
    private final long blinkDelay = 0;

    /**
     * 初期会社名称です。
     */
    private String beginCompanyName = null;

    /**
     * 初期部署名称です。
     */
    private String beginBusyoName = null;

    /**
     * ユーザIDです。
     */
    private String userId = null;

    /**
     * ユーザ名称です。
     */
    private String userName = null;

    /**
     * ユーザ名称(ふりがな)です。
     */
    private String userFurigana = null;

    /**
     * お客様端末時の機能番号による未確認警報インジケータの表示フラグです。
     */
    private boolean confirmInfoDispFlg = true;

    // CWK2-0084MA 削除開始
    ///**
    // * ダイアログです。
    // */
    //private BaseDialog dialog = null;
    // CWK2-0084MA 削除終了

    /**
     * パネルです。
     */
    private BasePanel jContentPane = null;

    /**
     * 端末種別名称のテキストフィールドです。
     */
    private static BaseTextField termKindNameTextField = null;

    /**
     * ユーザ名称のテキストフィールドです。
     */
    private BaseTextField userNameTextField = null;

    /**
     * メニューボタンです。
     */
    private BaseButton menuButton = null;

    // CWK2-0002SP 追加開始
    /**
     * メモリ状況ラベルです。
     */
    private BaseLabel memorySituationLbl = null;
    // CWK2-0002SP 追加終了

    /**
     *  ユーザ識別ボタンです。
     */
    private BlinkButton userDistingButton = null;

    /**
     *  クリアボタンです。
     */
    private BaseButton clearButton = null;

    /**
     *  監視状態インジケータです。
     */
    private BlinkIndicator monitoringStateIndicator = null;

    /**
     *  未確認情報インジケータです。
     */
    private BlinkIndicator unConfirmedIndicator = null;

    /**
     *  故障発生通知インジケータです。
     */
    private BlinkIndicator troubleIndicator = null;

    /**
     *  停電発生通知インジケータです。
     */
    private BlinkIndicator powerfailIndicator = null;

    /**
     *  通信異常発生インジケータです。
     */
    private BlinkIndicator commIndicator = null;

    /**
     *  蓄電池放電・充電インジケータです。
     */
    private BlinkIndicator accumIndicator = null;

    /**
     *  警報マスクインジケータです。
     */
    private BlinkIndicator maskIndicator = null;

    /**
     *  エンジン運転インジケータです。
     */
    private BlinkIndicator engIndicator = null;

    /**
     *  簡易RE警報インジケータです。
     */
    private BlinkIndicator bkIndicator = null;

    /**
     *  パトランプ・ブザーアイコンのボタンです。
     */
    private BaseButton buzzerButton = null;

    /**
     *  ログアウトアイコンのボタンです。
     */
    private BaseButton logoutButton = null;

    /**
     * 発生状況一覧のメニューです。
     */
    private static BaseMenu issueSttnMenu = null;

    //v2_2-02 削除開始
    ///**
    // * 警報確認一覧のメニューです。
    // */
    //private static BaseMenuItem alarmConfirmMenu = null;
    //v2_2-02 削除終了

    //v2_2-18 追加開始
    /**
     * 停電監視のメニューアイテムです。
     */
    private static BaseMenuItem powerfailMonitorMenu = null;
    //v2_2-18 追加終了

    /**
     * ビル状況一覧のメニューです。
     */
    private static BaseMenuItem billSttnListMenu = null;

    /**
     * 対応状況のメニューです。
     */
    private static BaseMenuItem supportSttnMenu = null;

    // CWK2-0019 SP 追加開始
    /**
     * 対応検索のメニューです。
     */
    private static BaseMenuItem supportSrchMenu = null;
    // CWK2-0019 SP 追加終了

    /**
     * 定間隔計測のメニューです。
     */
    private static BaseMenuItem regIntMeasMenu = null;

    /**
     * 運転状態のメニューです。
     */
    private static BaseMenuItem opeStatMenu = null;

    /**
     * 遠隔制御のメニューです。
     */
    private static BaseMenuItem remoteCtrlMenu = null;
    // IV-V1-2-1 削除開始
    ///**
    // * 連絡先一覧のメニューです。
    // */
    //private static BaseMenuItem contactListMenu = null;
    // IV-V1-2-1 削除終了
    /**
     * 地図情報のメニューです。
     */
    private static BaseMenuItem mapInfoMenu = null;

    /**
     * イベント履歴のメニューです。
     */
    private static BaseMenuItem eventHistoryMenu = null;

    /**
     * 監視端末管理のメニューです。
     */
    private static BaseMenu monitorTermManageMenu = null;

    /**
     * 監視対象設定:監視区域表示（監視端末)のメニューです。
     */
    private static BaseMenuItem monitorTargetSetupMenu1 = null;

    /**
     * 監視対象設定:警報確認設定（統制)のメニューです。
     */
    private static BaseMenuItem monitorTargetSetupMenu2 = null;

    /**
     * 監視対象設定:監視区域表示（災対・お客様監視）のメニューです。
     */
    private static BaseMenuItem monitorTargetSetupMenu3 = null;
    // v3_2-035　変更開始
//    /**
//     * アラーム設定のメニューです。
//     */
//    private static BaseMenuItem alarmSetupMenu = null;
    /**
     * オペレータ初動サポートです。
     */
    private static BaseMenuItem opsfstactsptlistSetupMenu = null;
    // v3_2-035  変更終了
    // IV-V1-2-1 削除開始
    ///**
    // * システム警報試験のメニューです。
    // */
    //private static BaseMenuItem systemConfirmTestMenu = null;
    // IV-V1-2-1 削除終了
    /**
     * 激甚切替/切戻しのメニューです。
     */
    private static BaseMenuItem svreChangeMenu = null;

    /**
     * 切戻しのメニューです。
     */
    private static BaseMenuItem reChangeMenu = null;

    /**
     * 故障のメニューアイテムです。
     */
    private static BaseMenuItem trblMenuItem = null;

    /**
     * 通信異常のメニューアイテムです。
     */
    private static BaseMenuItem commTrblMenuItem = null;

    //v2_2-18 削除開始
    ///**
    // * 停電のメニューアイテムです。
    // */
    //private static BaseMenuItem powerfailMenuItem = null;
    //v2_2-18 削除終了

    /**
     * B系のメニューアイテムです。
     */
    private static BaseMenuItem bkupMenuItem = null;

    /**
     * 監視端末のメニューアイテムです。
     */
    private static BaseMenuItem monitorTermMenuItem = null;

    /**
     * お客様端末のメニューアイテムです。
     */
    private static BaseMenuItem custTermMenuItem = null;

    /**
     * ユーザ識別の直近１のメニューアイテムです。
     */
    private BaseMenuItem userDistingCyokkin1 = null;

    /**
     * ユーザ識別の直近２のメニューアイテムです。
     */
    private BaseMenuItem userDistingCyokkin2 = null;

    /**
     * ユーザ識別の直近３のメニューアイテムです。
     */
    private BaseMenuItem userDistingCyokkin3 = null;

    /**
     * ユーザ識別の直近４のメニューアイテムです。
     */
    private BaseMenuItem userDistingCyokkin4 = null;

    /**
     * ユーザ識別の直近５のメニューアイテムです。
     */
    private BaseMenuItem userDistingCyokkin5 = null;

    /**
     * ユーザ識別の直近６のメニューアイテムです。
     */
    private BaseMenuItem userDistingCyokkin6 = null;

    /**
     * ユーザ識別の直近７のメニューアイテムです。
     */
    private BaseMenuItem userDistingCyokkin7 = null;

    /**
     * ユーザ識別の直近８のメニューアイテムです。
     */
    private BaseMenuItem userDistingCyokkin8 = null;

    /**
     * ユーザ識別の直近９のメニューアイテムです。
     */
    private BaseMenuItem userDistingCyokkin9 = null;

    /**
     * ユーザ識別の直近10のメニューアイテムです。
     */
    private BaseMenuItem userDistingCyokkin10 = null;

    /**
     * ユーザ識別のあ行のメニューです。
     */
    private BaseMenu userDistingInitialMenu = null;

    /**
     * ユーザ識別のあ行「あ」メニューアイテムです。
     */
    private BaseMenuItem userDistingAgyoItem1 = null;

    /**
     * ユーザ識別のか行「か」メニューアイテムです。
     */
    private BaseMenuItem userDistingKagyoItem1 = null;

    /**
     * ユーザ識別のさ行「さ」メニューアイテムです。
     */
    private BaseMenuItem userDistingSagyoItem1 = null;

    /**
     * ユーザ識別のた行「た」メニューアイテムです。
     */
    private BaseMenuItem userDistingTagyoItem1 = null;

    /**
     * ユーザ識別のな行「な」メニューアイテムです。
     */
    private BaseMenuItem userDistingNagyoItem1 = null;

    /**
     * ユーザ識別のは行「は」メニューアイテムです。
     */
    private BaseMenuItem userDistingHagyoItem1 = null;

    /**
     * ユーザ識別のま行「ま」メニューアイテムです。
     */
    private BaseMenuItem userDistingMagyoItem1 = null;

    /**
     * ユーザ識別のや行「や」メニューアイテムです。
     */
    private BaseMenuItem userDistingYagyoItem1 = null;

    /**
     * ユーザ識別のら行「ら」メニューアイテムです。
     */
    private BaseMenuItem userDistingRagyoItem1 = null;

    /**
     * ユーザ識別のわ行「わ」メニューアイテムです。
     */
    private BaseMenuItem userDistingWagyoItem1 = null;

    /**
     * ユーザ識別の「英数」のメニューアイテムです。
     */
    private BaseMenuItem userDistingAlphabetItem = null;

    /**
     * ユーザ情報表示のパネルです。
     */
    private BasePanel userDistingPanel = null;

    /**
     * インジケータのパネルです。
     */
    private BasePanel indicatorPanel = null;

    /**
     * パトランプ・ブザーのパネルです。
     */
    private BasePanel buzzerPanel = null;

    /**
     * ログアウトボタンのパネルです。
     */
    private BasePanel logoutPanel = null;

    /**
     * 監視端末情報表示パネルです。
     */
    private BasePanel kanshitanmatsuPanel = null;

    /**
     * メニューのポップアップメニューです。
     */
    private BasePopupMenu popupMenu = null;

    /**
     * ユーザ識別のポップアップメニューです。
     */
    private BasePopupMenu popupUser = null;

    /**
     * ユーザ識別のユーザ選択ダイアログです。
     */
    private UserDistingDialog userDistingDialog = null;

    /**
     * ユーザ識別のユーザリスト格納テーブルです。
     */
    private BaseTable userDistingTable = null;

    /**
     *  端末共通情報を取得です。
     */
    private ClientCommonInfo comInfo = ClientCommonInfo.getInstance();

    /**
     *  属性情報の取得です。
     */
    private SSOFacade ssof = null;

    /**
     * ユーザ名称のラベルです。
     */
    private BaseLabel userDistingLbl = null;

    /**
     * 監視端末のラベルです。
     */
    private BaseLabel kanshitanmatsuLbl = null;

    // CWK2-0027FC,CWK2-0039FC 削除開始
//    /**
//     * 初期処理パス接続有無フラグです。
//     */
//    private boolean passConnectionFlg = false;
    // CWK2-0027FC,CWK2-0039FC 削除終了

    /**
     * 直近ユーザ情報格納変数です。
     */
    private String[][] selectedCyokkinUserData = new String[10][3];

    /**
     * ユーザ一覧格納二次元配列です。
     */
    private String[][] userList = null;

    /**
     * ダイアログ識別用の文字列格納変数です。
     */
    private String dialogType = "";

    // CWK2-0027FC,CWK2-0039FC 削除開始
//    /**
//     * ユーザ識別ボタンの文字の点滅タイマーです。
//     */
//    private Timer blinkUserNameTimer = null;
//
//    /**
//     * ユーザ識別ボタンの文字の点滅フラグです。
//     */
//    private int userNameBlinkFlg = 0;
    // CWK2-0027FC,CWK2-0039FC 削除終了

    /**
     * 激甚発生中の判断フラグです。
     */
    private boolean gekijinFlg = false;

    /**
     * イベント通知によるタスクが実行中であるかどうかを表すフラグです。
     */
    private boolean runningFlg = false;

    /**
     * 激甚切り替え画面が開いているかを判断するフラグです。
     */
    boolean isOpenGekijinChange = false;

    /**
     * 激甚切り戻し画面が開いているかを判断するフラグです。
     */
    boolean isOpenGekijinReturn = false;

    /**
     * 警報キャッシュから取得したビル情報リストです。
     */
    private List alarmCacheBillInfoList = null;

    /**
     * 警報キャッシュから取得した多発警報マスク情報リストです。
     */
    private List alarmCacheManyMaskInfoList = null;

    /**
     * 多発警報マスクの集計情報です。
     */
    private int[] manyMaskSummary = {0, 0, 0, 0};

    /**
     * 「SMJ」の多発マスク設定件数が格納されるインデックスです。
     */
    private static final int MASK_INDEX_SMJ = 0;

    /**
     * 「MJ」の多発マスク設定件数が格納されるインデックスです。
     */
    private static final int MASK_INDEX_MJ = 1;

    /**
     * 「停電」の多発マスク設定件数が格納されるインデックスです。
     */
    private static final int MASK_INDEX_POW = 2;

    /**
     * 「MN」の多発マスク設定件数が格納されるインデックスです。
     */
    private static final int MASK_INDEX_MN = 3;

    /**
     * 前回の未確認警報情報です。
     */
    private long[] oldAlarmCacheData = {0, 0, 0, 0, 0, 0, 0};

    /**
     * インジケータの点灯動作を制御するオブジェクトです。
     */
    private final BlinkSynchronizer synchronizer = new BlinkSynchronizer(blinkDelay, blinkInterval);

    // CWK2-0084MA 追加開始
    /**
     * システムエラー鳴動・停止の排他制御用オブジェクト
     */
    private final Object sysErrorMutex = new Object();
    // CWK2-0084MA 追加終了

    // CWK2-0084MA 追加開始
    /**
     * システムエラー鳴動の２重起動制御用オブジェクト
     */
    private boolean sysErrorControlFlg = false;

    /**
     * システムエラー停止の２重起動制御用オブジェクト
     */
    private boolean sysErrorStopControlFlg = false;
    // CWK2-0084MA 追加終了

    /**
     * 警報確認詳細画面に表示されているビルIDです。
     */
    private String popUpBillId = null;

    // III-V1-5-1 削除開始
    ///**
    // * 激甚切替画面です。
    // */
    //private DRChangeCL drChangeWindow = null;
    //
    ///**
    // * 激甚切戻し画面です。
    // */
    //private DRRecoverCL drRecoverWindow = null;
    // III-V1-5-1 削除終了

    // CWK2-0084MA 削除開始
    ///**
    // * MACS空調アラーム鳴動管理用タイマーです。
    // */
    //private Timer macsManageTimer = null;
    // CWK2-0084MA 削除終了

    /**
     * MACS空調アラーム鳴動中フラグです。
     */
    private boolean macsAlarmSound = false;

    // CWK2-0051 SP,CWK2-0052 SP 追加開始
    /**
     * 個別監視フラグです。
     */
    private int kansiFlg = NullValueConstants.INT_NULL;

    /**
     * 基本監視時に表示するダイアログです。
     */
    BaseDialog basicMonitorDialog = null;
    // CWK2-0051 SP,CWK2-0052 SP 追加終了

    // CWK2-0004S後 追加開始
    /**
     * 空文字です。
     */
    private static final String EMPTY_STRING = "";

    /**
     * 数値判定用の正規表現です。
     */
    private static final String MATCH_NUMERIC = "(|-)\\d+";
    // CWK2-0004S後 追加終了

    //v2_2-18 追加開始
    /**
     * 警報キャッシュから取得した停電設定有無です。
     */
    private boolean powerFailureFlgBuff = false;
    //v2_2-18 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private MenuIndicatorCL() {
        super(false);
        // メニューインジケータディスパッチャーにCS間メッセージのリスナーを登録
        MenuIndicatorCsMessageDispatcher.getInstance().addCsMessageListener(this);

        // 監視の画面管理クラスへ登録
        Object[] param = {this.getMonitoringEventHook(), null};
        MonitoringScreenManager.getInstance().putAlarmListener(FUNCTION_ID, param);

        initialize();
     }

    /**
     * <p>[概 要] メニューインジケータ画面の初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        // このクラスのインスタンスを格納します
        MenuIndicatorCL.thisInstance = this;

        // タイトルバーを消去
        this.setUndecorated(true);
        // 位置とサイズを設定
        // IV-V1-2-1 変更行        
        //this.setBounds(getDefaultX(), getDefaultY(), getDefaultWidth(), getDefaultHeight());
        this.setBounds(getDefaultX(), getDefaultY(), getDefaultWidth() + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT, getDefaultHeight() + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM);
        // タイトルを設定
        this.setTitle(FUNCTION_NAME);
        // メインパネルをコンテンツに設定
        this.setContentPane(getJContentPane());
        // 画面初期表示処理
        this.setInitializeListener();
        // フォーカスオーダの設定
        this.setFocusOrder();
        // ログアウト確認ダイアログを表示するため、
        // ウィンドウクローズ操作を「何も行わない」に設定
        this.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
    }

    /**
     * <p>[概 要] フォーカスオーダーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setFocusOrder() {
        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「 メニューのボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(menuButton);
        // 「 ユーザ識別のボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(userDistingButton);
        // 「 クリアのボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(clearButton);
        // 「 パトランプ・ブザーのボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(buzzerButton);
        //  フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(order);
    }

    /**
     * <p>[概 要] デフォルトの x 座標を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return デフォルトの x 座標
     */
    public int getDefaultX() {
        return defaultX;
    }

    /**
     * <p>[概 要] デフォルトの y 座標を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return デフォルトの y 座標
     */
    public int getDefaultY() {
        return defaultY;
    }

    /**
     * <p>[概 要] デフォルトの幅を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return デフォルトの幅
     */
    public int getDefaultWidth() {
        return defaultWidth;
    }

    /**
     * <p>[概 要] デフォルトの高さを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return デフォルトの高さ
     */
    public int getDefaultHeight() {
        return defaultHeight;
    }

    /**
     * <p>[概 要] ダイアログ識別用の文字列を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0084MA 対応により追加。</p>
     * @param newDialogType ダイアログ識別用の文字列
     */
    void setDialogType(String newDialogType) {
        this.dialogType = newDialogType;
    }

    /**
     * <p>[概 要] 画面初期処理を実行します。</p>
     * <p>[詳 細] リスナー登録処理を実行します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setInitializeListener() {

        if (MHH.isDebug()) {
            MHH.debug("リスナー登録処理を実行 ");
        }
        // 通信クライアントのインスタンスを取得
        CommunicationClient commClient = CommunicationClient.getInstance();
        // 常駐パスの切断通知リスナーを登録
        commClient.addStationedPathDisconnectListener(this);
        // 再接続通知リスナーを登録
        commClient.addStationedPathReconnectListener(this);
    }

    /**
     * <p>[概 要] 画面初期表示処理を実行します。</p>
     * <p>[詳 細] ユーザ区分でインジケータを非活性化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     */
    // CWK2-0002SP 修正開始
//    public void setInitializeProcess() {
    public void setInitializeProcess(Hashtable args) {
    // CWK2-0002SP 修正終了

        /*
         * 初期情報の取得
         */
        // 属性情報の取得します。
        ssof = SSOFacade.getInstance(comInfo.getAccessTicket());
        // 激甚状態を設定します
        lastEastGekijinFlg = comInfo.getEastOpcSvreFlag();
        lastWestGekijinFlg = comInfo.getWestOpcSvreFlag();
        // 初期情報を設定
        beginCompanyName = comInfo.getCompanyNm();
        beginBusyoName = comInfo.getBusyoNm();
        clearUserData();

        /*
         * ユーザー区分によるコンポーネントの活性制御
         */
        // CWK2-0113FC 修正開始
//        if (comInfo.getUserKbnCd() == UserDivCdConstants.CUSTOMER_USER) {
//            // お客様端末の場合
//            getUserDistingButton().setEnabled(false);
//            getClearButton().setEnabled(false);
//            getUserNameTextField().setEnabled(false);
//        }

        if (MHH.isDebug()) {
            MHH.debug(" 画面初期表示処理：ユーザ区分 CD[" + comInfo.getUserKbnCd() + "]");
        }

        // ユーザ区分 CD を判定
        switch (comInfo.getUserKbnCd()) {
            // 災害対策端末の場合
            case UserDivCdConstants.RESCUE_TERMINAL_USER:
            // 情報表示端末の場合
            case UserDivCdConstants.INFO_TERMINAL_USER:
            // お客様監視端末の場合
            case UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER:
            // お客様端末の場合
            case UserDivCdConstants.CUSTOMER_USER:

                // ユーザ識別ボタンを非活性化
                getUserDistingButton().setEnabled(false);
                // クリアボタンを非活性化
                getClearButton().setEnabled(false);
                // ユーザ名称テキストフィールドを非活性化
                getUserNameTextField().setEnabled(false);
                break;

            default:

                // 何も行わない
                break;
        }
        // CWK2-0113FC 修正終了

        /*
         * 監視状態インジケータの初期アイコンを設定
         */
        // III-V1-5-1 修正開始
        // if (getTermOpcKbn() == OPC_KBN_EAST) {
        // 現用サイトに接続中の場合
        if(CommunicationClient.getInstance().isConnected(OPC_KBN_EAST)) {
        // III-V1-5-1 修正終了
            // 東監視端末だった場合

            // デフォルト表示アイコンを「東接続」にを設定
            getMonitoringStateIndicator().setDefaultIcon(ICON_KANSHI_EC);
            // パス接続状態を設定
            chkPathState(CALLED_INITIALIZE, OPC_KBN_EAST);

        // III-V1-5-1 修正開始
        // } else if (getTermOpcKbn() == OPC_KBN_WEST) {
        // 予備サイトに接続中の場合
        } else if(CommunicationClient.getInstance().isConnected(OPC_KBN_WEST)) {
        // III-V1-5-1 修正終了
            // 西監視端末だった場合

            // デフォルト表示アイコンを「西接続」にを設定
            getMonitoringStateIndicator().setDefaultIcon(ICON_KANSHI_WC);
            // パス接続状態を設定
            chkPathState(CALLED_INITIALIZE, OPC_KBN_WEST);
        } else {
            // 全国監視端末だった場合

            // デフォルト表示アイコンを「全国接続」にを設定
            getMonitoringStateIndicator().setDefaultIcon(ICON_KANSHI_NORMAL);
            // パス接続状態を設定
            chkPathState(CALLED_INITIALIZE, OPC_KBN_ALL);
        }

        /*
         * 点滅動作するコンポーネントの同期化設定
         */
        if (comInfo.getUserKbnCd() != UserDivCdConstants.CUSTOMER_USER) {
            // ユーザ識別ボタン
            synchronizer.addBlinkObject(getUserDistingButton());
        }
        // 故障発生インジケータ
        synchronizer.addBlinkObject(getTroubleIndicator());
        if (comInfo.getUserKbnCd() != UserDivCdConstants.CUSTOMER_USER) {
            // お客様端末でない場合
            synchronizer.addBlinkObject(getUnConfirmedIndicator());
        } else {
            // お客様端末の場合、機能番号により未確認インジケータの表示／非表示を判断する

            // 機能番号の警報確認機能がオプション設定されている場合は表示
            // CWK2-0146SP 追加行
            confirmInfoDispFlg = false;
            for (int i = 0; i < comInfo.getFunctionNo().length; i++) {
                if (comInfo.getFunctionNo()[i] == FunctionNumConstants.ALARM_CONFIRM) {
                    confirmInfoDispFlg = true;
                    synchronizer.addBlinkObject(getUnConfirmedIndicator());
                    if (MHH.isDebug()) {
                        MHH.debug(" お客様端末時の機能番号により警報確認詳細待ち待ちインジケータ表示 ");
                    }
                    break;
                // CWK2-0146SP 削除開始
                //} else {
                //    confirmInfoDispFlg = false;
                // CWK2-0146SP 削除終了
                }
            }

            getBkIndicator().setIcon(ICON_NON_DISP);
        }

        /*
         * 端末管理IDの有無により活性・非活性を切替
         */
        if (comInfo.getTermId() == null || comInfo.getTermId().trim().equals("")) {
            // 端末管理IDが設定されていない場合はボタン押下不可。
            getMenuButton().setEnabled(false);
            getClearButton().setEnabled(false);
            getUserDistingButton().setEnabled(false);
            getUserDistingButton().setBlinkFlg(false);

        } else {
            // 端末管理IDが設定されている場合はボタン押下可とする。
            // CWK2-0113FC 修正開始
//            // お客様端末の場合
//            if (comInfo.getUserKbnCd() != UserDivCdConstants.CUSTOMER_USER) {
//                getUserDistingButton().setEnabled(true);
//                getUserDistingButton().setBlinkFlg(true);
//                getClearButton().setEnabled(true);
//            }
            // ユーザ区分 CD を判定
            switch (comInfo.getUserKbnCd()) {
                // 災害対策端末の場合
                case UserDivCdConstants.RESCUE_TERMINAL_USER:
                // 情報表示端末の場合
                case UserDivCdConstants.INFO_TERMINAL_USER:
                // お客様監視端末の場合
                case UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER:
                // お客様端末の場合
                case UserDivCdConstants.CUSTOMER_USER:

                    // 何も行わない
                    break;
                default:

                    // ユーザ識別ボタンを活性化
                    getUserDistingButton().setEnabled(true);
                    // ユーザ識別ボタンのブリンクを開始
                    getUserDistingButton().setBlinkFlg(true);
                    // クリアボタンを活性化
                    getClearButton().setEnabled(true);
                    break;
            }
            // CWK2-0113FC 修正終了
        }
        synchronizer.startBlinking();
        // CWK2-0002SP 追加開始
        // メモリしきい値が取得できなかった場合
        // CWK2-0004S後 修正開始
        //if (!args.containsKey(KEY_MEMORY_THRESHOLD)) {
        if (!args.containsKey(KEY_MEMORY_THRESHOLD) || !this.isNumeric(args.get(KEY_MEMORY_THRESHOLD).toString())) {
        // CWK2-0004S後 修正終了

            // 情報ログを出力
            InformationLogHelper infoLogHelper = new InformationLogHelper();
            infoLogHelper.setExecutorName(FUNCTION_NAME);
            infoLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
            infoLogHelper.setMessageId(ID_MEMORY_THRESHOLD_ERROR);
            infoLogHelper.writeLog();
        // CWK2-0135PT2 修正開始
//            return;
//        }
        } else {
        // CWK2-0135PT2 修正終了

            // リソース監視間隔が取得できなかった場合
            // CWK2-0004S後 修正開始
            if (!args.containsKey(KEY_PERIOD_TIME) || !this.isNumeric(args.get(KEY_PERIOD_TIME).toString())) {
            // CWK2-0004S後 修正終了

                // 情報ログを出力
                InformationLogHelper infoLogHelper = new InformationLogHelper();
                infoLogHelper.setExecutorName(FUNCTION_NAME);
                infoLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
                infoLogHelper.setMessageId(ID_PERIOD_TIME_ERROR);
                infoLogHelper.writeLog();
            // CWK2-0135PT2 修正開始
//                return;
//            }
            } else {
            // CWK2-0135PT2 修正終了

                // メモリしきい値を取得
                memoryThreshold = Integer.parseInt(args.get(KEY_MEMORY_THRESHOLD).toString());
                // リソース監視間隔を取得
                long periodTime = Long.parseLong(args.get(KEY_PERIOD_TIME).toString());

                if (MHH.isDebug()) {

                    MHH.debug("初期処理パラメータより取得したメモリしきい値は【 " + memoryThreshold + "% 】です。");
                    MHH.debug("初期処理パラメータより取得したリソース監視間隔は【 " + periodTime + "ミリ秒 】です。");
                }

                // リソース監視を開始
                ResourceMonitor.getInstance().initialize(periodTime);
                // CWK2-0002SP 追加終了
                // CWK2-0004S後 追加開始
                // メモリ閾値逸脱チェック回数を取得できなかった場合
                if (!args.containsKey(KEY_MEMORY_DEVIATE_CHECK_COUNT)
                        || !this.isNumeric(args.get(KEY_MEMORY_DEVIATE_CHECK_COUNT).toString())) {

                    if (MHH.isDebug()) {
                        MHH.debug("初期処理パラメータよりメモリ閾値逸脱チェック回数を取得できません。");
                        MHH.debug("メモリ閾値逸脱チェック回数はデフォルトの【 " + this.memoryDeviateCheckCount + "回 】です。");
                    }
                } else {

                    // メモリ閾値逸脱チェック回数を取得
                    this.memoryDeviateCheckCount
                        = Integer.parseInt(args.get(KEY_MEMORY_DEVIATE_CHECK_COUNT).toString());
                    if (MHH.isDebug()) {

                        if (this.memoryDeviateCheckCount <= 0) {
                            MHH.debug("初期処理パラメータより取得したメモリ閾値逸脱チェック回数は【 " + this.memoryDeviateCheckCount + "回 】です。チェックを行いません。");
                        } else {
                            MHH.debug("初期処理パラメータより取得したメモリ閾値逸脱チェック回数は【 " + this.memoryDeviateCheckCount + "回 】です。");
                        }
                    }
                }
                // CWK2-0004S後 追加終了
            }
        }
        // CWK2-0135PT2 追加終了
        // CWK2-0051 SP 追加開始
        // 監視端末
        // 災害対策用端末・情報表示端末・お客様監視端末 かつ 全国端末では
        // 初期状態はメニューをグレーアウト
        if (checkTerminal()) {
            menuItemDisabled();
        }
        // CWK2-0051 SP 追加終了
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
            jContentPane.add(getUserDistingPanel(), null);
            jContentPane.add(getIndicatorPanel(), null);
            jContentPane.add(getBuzzerPanel(), null);
            jContentPane.add(getLogoutPanel(), null);
            jContentPane.add(getKanshitanmatsuPanel(), null);
            jContentPane.add(getMenuButton(), null);
            // CWK2-0002SP 追加行
            jContentPane.add(getMemorySituationLbl(), null);
        }
        return jContentPane;
    }

    /**
     * <p>[概 要] ユーザ情報表示パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ情報表示パネル
     */
    private BasePanel getUserDistingPanel() {
        if (userDistingPanel == null) {
            userDistingPanel = new BasePanel();
            BaseTitledBorder tb = new BaseTitledBorder("");
            userDistingPanel.setBorder(tb);
            userDistingPanel.setLayout(null);
            userDistingPanel.setBounds(244, 0, 355, 40);
            userDistingPanel.add(getUserNameTextField(), null);
            userDistingPanel.add(getUserDistingButton(), null);
            userDistingPanel.add(getClearButton(), null);
            userDistingPanel.add(getUserDistingLbl(), null);
        }
        return userDistingPanel;
    }

    /**
     * <p>[概 要] インジケータパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return インジケータパネル
     */
    private BasePanel getIndicatorPanel() {
        if (indicatorPanel == null) {
            indicatorPanel = new BasePanel();
            BaseTitledBorder tb = new BaseTitledBorder("");
            indicatorPanel.setBorder(tb);
            indicatorPanel.setLayout(null);
            indicatorPanel.setBounds(673, 0, 280, 40);
            indicatorPanel.add(getMonitoringStateIndicator(), null);
            indicatorPanel.add(getUnConfirmedIndicator(), null);
            indicatorPanel.add(getTroubleIndicator(), null);
            indicatorPanel.add(getPowerfailIndicator(), null);
            indicatorPanel.add(getCommIndicator(), null);
            indicatorPanel.add(getAccumIndicator(), null);
            indicatorPanel.add(getMaskIndicator(), null);
            indicatorPanel.add(getEngIndicator(), null);
            indicatorPanel.add(getBkIndicator(), null);
        }
        return indicatorPanel;
    }

    /**
     * <p>[概 要] パトランプ・ブザーのパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パトランプ・ブザーのパネル
     */
    private BasePanel getBuzzerPanel() {
        if (buzzerPanel == null) {
            buzzerPanel = new BasePanel();
            BaseTitledBorder tb = new BaseTitledBorder("");
            buzzerPanel.setBorder(tb);
            buzzerPanel.setLayout(null);
            buzzerPanel.setBounds(970, 0, 40, 40);
            buzzerPanel.add(getBuzzerButton(), null);
        }
        return buzzerPanel;
    }

    /**
     * <p>[概 要] ログアウトボタンのパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ログアウトボタンのパネル
     */
    private BasePanel getLogoutPanel() {
        if (logoutPanel == null) {
            logoutPanel = new BasePanel();
            BaseTitledBorder tb = new BaseTitledBorder("");
            logoutPanel.setBorder(tb);
            logoutPanel.setLayout(null);
            logoutPanel.setBounds(616, 0, 40, 40);
            logoutPanel.add(getLogoutButton(), null);
        }
        return logoutPanel;
    }

    /**
     * <p>[概 要] 監視端末表示パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視端末表示パネル
     */
    private BasePanel getKanshitanmatsuPanel() {
        if (kanshitanmatsuPanel == null) {
            kanshitanmatsuPanel = new BasePanel();
            BaseTitledBorder tb = new BaseTitledBorder("");
            kanshitanmatsuPanel.setBorder(tb);
            kanshitanmatsuPanel.setLayout(null);
            kanshitanmatsuPanel.setBounds(17, 0, 210, 22);
            kanshitanmatsuPanel.add(getTermKindNameTextField(), null);
            kanshitanmatsuPanel.add(getKanshitanmatsuLbl(), null);
        }
        return kanshitanmatsuPanel;
    }

    /**
     * <p>[概 要] 監視端末ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視端末ラベル
     */
    private BaseLabel getKanshitanmatsuLbl() {
        if (kanshitanmatsuLbl == null) {
            kanshitanmatsuLbl = new BaseLabel();
            kanshitanmatsuLbl.setText("端末種別：");
            kanshitanmatsuLbl.setBounds(14, 1, 64, 18);
        }
        return kanshitanmatsuLbl;
    }

    /**
     * <p>[概 要] ユーザ識別ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別ラベル
     */
    private BaseLabel getUserDistingLbl() {
        if (userDistingLbl == null) {
            userDistingLbl = new BaseLabel();
            userDistingLbl.setText("ユーザ名称：");
            userDistingLbl.setBounds(14, 1, 76, 18);
        }
        return userDistingLbl;
    }

    /**
     * <p>[概 要] 端末種別名称のテキストフィールドを返します。</p>
     * <p>[詳 細] 入力文字20バイト制限です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末種別名称テキストフィールド
     */
    private BaseTextField getTermKindNameTextField() {
        if (termKindNameTextField == null) {
            termKindNameTextField = new BaseTextField();
            termKindNameTextField.setLimitLen(20, false);
            termKindNameTextField.setEditable(false);
            termKindNameTextField.setBorder(javax.swing.BorderFactory.createBevelBorder(
                    javax.swing.border.BevelBorder.LOWERED));
            termKindNameTextField.setBounds(80, 2, 125, 18);
            termKindNameTextField.setPreferredSize(new java.awt.Dimension(4, 20));
            termKindNameTextField.setMinimumSize(new java.awt.Dimension(4, 20));
        }
        return termKindNameTextField;
    }

    /**
     * <p>[概 要] ユーザ名称テキストフィールドを返します。</p>
     * <p>[詳 細] 入力文字40バイト制限です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ名称テキストフィールド
     */
    private BaseTextField getUserNameTextField() {
        if (userNameTextField == null) {
            userNameTextField = new BaseTextField();
            userNameTextField.setLimitLen(40, false);
            userNameTextField.setEditable(false);
            userNameTextField.setBounds(92, 2, 258, 18);
            userNameTextField.setBorder(javax.swing.BorderFactory.createBevelBorder(
                    javax.swing.border.BevelBorder.LOWERED));
        }
        return userNameTextField;
    }

    /**
     * <p>[概 要] 監視端末テキストフィールドに監視端末名とユーザ名を設定します。</p>
     * <p>[詳 細] 他画面から呼び出され、各種ボタンの活性化制御を行います。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setTermKindNameTextField() {
        if (MHH.isDebug()) {
            MHH.debug(" 外部からの呼び出しで監視端末名を設定");
        }
        getTermKindNameTextField().setText(comInfo.getTermKindName());

        // ボタンを活性化する。
        getMenuButton().setEnabled(true);
        // CWK2-0113FC 修正開始
//        // お客様端末でない場合は、ユーザ識別ボタンとクリアボタンを活性化
//        if (comInfo.getUserKbnCd() != UserDivCdConstants.CUSTOMER_USER) {
//            getUserDistingButton().setEnabled(true);
//            getUserDistingButton().setBlinkFlg(true);
//            getClearButton().setEnabled(true);
//        }
        // ユーザ区分 CD を判定
        switch (comInfo.getUserKbnCd()) {
            // 災害対策端末の場合
            case UserDivCdConstants.RESCUE_TERMINAL_USER:
            // 情報表示端末の場合
            case UserDivCdConstants.INFO_TERMINAL_USER:
            // お客様監視端末の場合
            case UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER:
            // お客様端末の場合
            case UserDivCdConstants.CUSTOMER_USER:

                // 何も行わない
                break;
            default:

                // ユーザ識別ボタンを活性化
                getUserDistingButton().setEnabled(true);
                // ユーザ識別ボタンのブリンクを開始
                getUserDistingButton().setBlinkFlg(true);
                // クリアボタンを活性化
                getClearButton().setEnabled(true);
                break;
        }
        // CWK2-0113FC 修正終了
    }

    /**
     * <p>[概 要] 監視状態インジケータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視状態インジケータ
     */
    private BlinkIndicator getMonitoringStateIndicator() {
        if (monitoringStateIndicator == null) {
            monitoringStateIndicator = new BlinkIndicator();
            monitoringStateIndicator.setSize(ICON_SIZE);
            monitoringStateIndicator.setLocation(5, 5);
        }
        return monitoringStateIndicator;
    }

    /**
     * <p>[概 要] 故障発生通知インジケータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 故障発生通知インジケータ
     */
    private BlinkIndicator getTroubleIndicator() {
        if (troubleIndicator == null) {
            troubleIndicator = new BlinkIndicator();
            troubleIndicator.setSize(ICON_SIZE);
            troubleIndicator.setLocation(35, 5);
            troubleIndicator.setDefaultIcon(ICON_TRBLISSUE_NORMAL);
            troubleIndicator.stop();
        }
       return troubleIndicator;
    }

    /**
     * <p>[概 要] 停電発生通知インジケータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電発生通知インジケータ
     */
    private BlinkIndicator getPowerfailIndicator() {
        if (powerfailIndicator == null) {
            powerfailIndicator = new BlinkIndicator();
            powerfailIndicator.setSize(ICON_SIZE);
            powerfailIndicator.setLocation(65, 5);
            powerfailIndicator.setDefaultIcon(ICON_POWERFAIL_NORMAL);
            powerfailIndicator.stop();
        }
        return powerfailIndicator;
    }

    /**
     * <p>[概 要] 通知異常発生インジケータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知異常発生インジケータ
     */
    private BlinkIndicator getCommIndicator() {
        if (commIndicator == null) {
            commIndicator = new BlinkIndicator();
            commIndicator.setSize(ICON_SIZE);
            commIndicator.setLocation(95, 5);
            commIndicator.setDefaultIcon(ICON_COMM_NORMAL);
            commIndicator.stop();
        }
        return commIndicator;
    }

    /**<p>[概 要] 簡易RE警報インジケータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易RE警報インジケータ
     */
    private BlinkIndicator getBkIndicator() {
        if (bkIndicator == null) {
            bkIndicator = new BlinkIndicator();
            bkIndicator.setSize(ICON_SIZE);
            bkIndicator.setLocation(125, 5);
            bkIndicator.setDefaultIcon(ICON_BK_NORMAL);
            bkIndicator.stop();
        }
        return bkIndicator;
    }

    /**
     * <p>[概 要] 蓄電池放電・充電インジケータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池放電・充電インジケータ
     */
    private BlinkIndicator getAccumIndicator() {
        if (accumIndicator == null) {
            accumIndicator = new BlinkIndicator();
            accumIndicator.setSize(ICON_SIZE);
            accumIndicator.setLocation(155, 5);
            accumIndicator.setDefaultIcon(ICON_STRGBAT_1);
            accumIndicator.stop();
        }
        return accumIndicator;
    }

    /**
     * <p>[概 要] 警報マスクインジケータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスクインジケータ
     */
    private BlinkIndicator getMaskIndicator() {
        if (maskIndicator == null) {
            maskIndicator = new BlinkIndicator();
            maskIndicator.setSize(ICON_SIZE);
            maskIndicator.setLocation(185, 5);
            maskIndicator.setDefaultIcon(ICON_ALARM_MASK_NORMAL);
            maskIndicator.stop();
        }
        return maskIndicator;
    }

    /**
     * <p>[概 要] エンジン運転インジケータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン運転インジケータ
     */
    private BlinkIndicator getEngIndicator() {
        if (engIndicator == null) {
            engIndicator = new BlinkIndicator();
            engIndicator.setSize(ICON_SIZE);
            engIndicator.setLocation(215, 5);
            engIndicator.setDefaultIcon(ICON_ENGOPE_NORMAL);
            engIndicator.stop();
        }
        return engIndicator;
    }

    /**
     * <p>[概 要] 警報確認詳細待ちインジケータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報確認詳細待ちインジケータ
     */
    private BlinkIndicator getUnConfirmedIndicator() {
        if (unConfirmedIndicator == null) {
            unConfirmedIndicator = new BlinkIndicator();
            unConfirmedIndicator.setSize(ICON_SIZE);
            unConfirmedIndicator.setLocation(245, 5);
            unConfirmedIndicator.setDefaultIcon(ICON_NCONFIRM_NORMAL);
            unConfirmedIndicator.stop();
        }
        return unConfirmedIndicator;
    }

    /**
     * <p>[概 要] パトランプ・ブザーのボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パトランプ・ブザーのボタン
     */
    private BaseButton getBuzzerButton() {
        if (buzzerButton == null) {
            buzzerButton = new BaseButton();
            buzzerButton.setSize(ICON_SIZE);
            buzzerButton.setLocation(5, 5);
            buzzerButton.setIcon(ICON_PATLIGHT);
            buzzerButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // パトランプ・ブザー停止処理呼び出し
                    stopBuzzerBtnActionPerformed();
                }
            });
        }
        return buzzerButton;
    }

    /**
     * <p>[概 要] ログアウトのボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ログアウトのボタン
     */
    private BaseButton getLogoutButton() {
        if (logoutButton == null) {
            logoutButton = new BaseButton();
            logoutButton.setSize(ICON_SIZE);
            logoutButton.setLocation(5, 5);
            logoutButton.setIcon(ICON_LOGOUT);
            logoutButton.addActionListener(new CloseButtonActionAdapter(this));
        }
        return logoutButton;
    }

    /**
     * <p>[概 要] メニューのボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メニューのボタン
     */
    private BaseButton getMenuButton() {
        if (menuButton == null) {
            menuButton = new BaseButton("メニュー");
            menuButton.setSize(BUTTON_SIZE);
            menuButton.setLocation(21, 22);
            menuButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    getPopupMenu();
                    chkGekijin();
                }
            });
        }
        return menuButton;
    }

    /**
     * <p>[概 要] メモリ状況ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0002SP 対応により追加。</p>
     * @return メモリ状況ラベル
     */
    private BaseLabel getMemorySituationLbl() {
        if (memorySituationLbl == null) {
            memorySituationLbl = new BaseLabel();
            memorySituationLbl.setText("メモリ状況");
            memorySituationLbl.setSize(BUTTON_SIZE);
            memorySituationLbl.setLocation(135, 22);
            memorySituationLbl.setHorizontalAlignment(BaseLabel.CENTER);
            memorySituationLbl.setVerticalAlignment(BaseLabel.CENTER);
            memorySituationLbl.setBorder(new BevelBorder(BevelBorder.RAISED));
            memorySituationLbl.setOpaque(true);
        }
        return memorySituationLbl;
    }

    /**
     * <p>[概 要] ユーザ識別のボタンを返します。</p>
     * <p>[詳 細] ボタン押下でポップアップメニューを表示する。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別のボタン
     */
    private BlinkButton getUserDistingButton() {
        if (userDistingButton == null) {
            userDistingButton = new BlinkButton();
            userDistingButton.setBlackoutText("");
            userDistingButton.setLightupText("ユーザ識別");
            userDistingButton.setDefaultText("ユーザ識別");
            userDistingButton.setSize(BUTTON_SIZE);
            userDistingButton.setLocation(1, 20);
            userDistingButton.setEnabled(true);
            userDistingButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // CWK2-0084MA 修正開始
//                    getPopupUser();
                    if (popupUser == null) {
                        // ユーザ識別ポップアップメニューを生成
                        popupUser = new BasePopupMenu();
                    }

                    popupUser.removeAll();
                    // ユーザ識別ポップアップメニューの生成を非同期で行う為のスレッド開始
                    CreateUserDistingPopupMenuThread thread = new CreateUserDistingPopupMenuThread(getInstance());
                    thread.start();
                    // CWK2-0084MA 修正終了
                }
            });
        }
        return userDistingButton;
    }

    /**
     * <p>[概 要] クリアボタンを返します。</p>
     * <p>[詳 細] 初期表示状態に戻す。</p>
     * <p>[備 考] 特にありません。</p>
     * @return クリアボタン
     */
    private BaseButton getClearButton() {
        if (clearButton == null) {
            clearButton = new BaseButton();
            clearButton.setText("クリア");
            clearButton.setSize(BUTTON_SIZE);
            clearButton.setLocation(101, 20);
            clearButton.setEnabled(true);
            clearButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // クリアボタン押下処理
                    clearUserData();
                    // 個人ユーザ登録
                    updPersonalUser();
                }
            });
        }
        return clearButton;
    }

    /**
     * <p>[概 要] メニューのポップアップメニューを返します。</p>
     * <p>[詳 細] ユーザ区分コードで表示メニューを変更します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メニューのポップアップメニュー
     */
    private BasePopupMenu getPopupMenu() {
        if (popupMenu == null) {

            boolean opeStatDispFlg = true;
            boolean regIntMeasDispFlg = true;
            if (MHH.isDebug()) {
                MHH.debug("端末ユーザ区分=" + comInfo.getUserKbnCd());
            }
            popupMenu = new BasePopupMenu();
            // 発生状況一覧の表示
            popupMenu.add(getIssueSttnMenu());
            popupMenu.addSeparator();

            //v2_2-02 削除開始
            ////警報確認一覧表示フラグが立っているとき
            //if (confirmInfoDispFlg) {
            //    // 警報確認一覧の表示
            //    popupMenu.add(getAlarmConfirmMenu());
            //    popupMenu.addSeparator();
            //}
            //v2_2-02 削除終了

            //v2_2-18 追加開始
            // 停電監視の表示
            if (comInfo.getUserKbnCd() != UserDivCdConstants.CUSTOMER_USER) {
                // ユーザ区分がお客様端末でない場合
                popupMenu.add(getPowerfailMonitorMenu());
                popupMenu.addSeparator();
            } else {
                // ユーザ区分がお客様端末の場合、警報種別判定
                // 警報・端子種別設定情報を取得
                CommonAlarmTermKindInfo comAlarmTermInfo = CommonAlarmTermKindInfo.getInstance();
                powerFailureFlgBuff = comAlarmTermInfo.isPowerFailureFlg();
                if (powerFailureFlgBuff) {
                    // 停電監視の場合、メニュー表示
                    popupMenu.add(getPowerfailMonitorMenu());
                    popupMenu.addSeparator();
                }
            }
            //v2_2-18 追加終了

            // ビル状況一覧の表示
            popupMenu.add(getBillSttnListMenu());
            popupMenu.addSeparator();

            //ユーザ区分がお客様端末で無い時
            if (comInfo.getUserKbnCd() != UserDivCdConstants.CUSTOMER_USER) {
                // 対応状況の表示
                popupMenu.add(getSupportSttnMenu());
                popupMenu.addSeparator();
                // CWK2-0019 SP 追加開始
                popupMenu.add(getSupportSrchMenu());
                popupMenu.addSeparator();
                // CWK2-0019 SP 追加終了
            }

            // 定間隔計測と運転状態の表示判断
            if (comInfo.getUserKbnCd() == UserDivCdConstants.CUSTOMER_USER) {
                opeStatDispFlg = false;
                regIntMeasDispFlg = false;
                for (int i = 0; i < comInfo.getFunctionNo().length; i++) {
                    // 機能番号が定間隔計測表示の番号の場合
                    if (comInfo.getFunctionNo()[i] == FunctionNumConstants.REGULAR_INTERVALS) {
                        // 定間隔計測表示フラグをtrueにする
                        regIntMeasDispFlg = true;
                        if (MHH.isDebug()) {
                            MHH.debug(" お客様端末時の機能番号により定間隔計測表示 ");
                        }
                    // 機能番号が運転状態表示の番号の場合
                    } else if (comInfo.getFunctionNo()[i] == FunctionNumConstants.OPERATION_SITUATION) {
                        // 運転状態表示フラグをtrueにする
                        opeStatDispFlg = true;
                        if (MHH.isDebug()) {
                            MHH.debug(" お客様端末時の機能番号により運転状態表示 ");
                        }
                    }
                }
            }

            // 定間隔計測表示フラグがtrueとき
            if (regIntMeasDispFlg) {
                // 定間隔計測の表示
                popupMenu.add(getRegIntMeasMenu());
                popupMenu.addSeparator();
            }
            // 運転状態表示フラグがtrueとき
            if (opeStatDispFlg) {
                // 運転状況の表示
                popupMenu.add(getOpeStatMenu());
                popupMenu.addSeparator();
            }
            //ユーザ区分がお客様端末で無い時
            if (comInfo.getUserKbnCd() != UserDivCdConstants.CUSTOMER_USER) {
                // 遠隔制御の表示
                popupMenu.add(getRemoteCtrMenu());
                popupMenu.addSeparator();
                // 連絡情報配信の表示
                // IV-V1-2-1 削除開始
                //popupMenu.add(getContactListMenu());
                //popupMenu.addSeparator();
                // IV-V1-2-1 削除終了
                // 地図情報の表示
                // II-V1-5-7 変更開始
                //if (comInfo.isMapSystemFlag()) {
                popupMenu.add(getMapInfoMenu());
                popupMenu.addSeparator();
                //}
                // II-V1-5-7 変更終了
                // イベント履歴
                popupMenu.add(getEventHistorytMenu());
                popupMenu.addSeparator();
            }

            //監視対象設定と監視端末管理区分
            // ユーザ区分が監視端末の場合
            if (UserInfoUtil.isMonitoringTerminalUser(comInfo.getUserKbnCd())) {
                // 監視区域表示(監視端末)
                popupMenu.add(getMonitorTargetSetupMenu1());
                popupMenu.addSeparator();
                // v3_2-035　変更開始
//                // アラーム設定
//                popupMenu.add(getAlarmSetupMenu());
                // オペレータ初動サポート
                popupMenu.add(getOpsfstactsptlistSetupMenu());
                // v3_2-035  変更終了
                // IV-V1-2-1 削除開始
                //popupMenu.addSeparator();
                // システム警報試験
                //popupMenu.add(getSystemConfirmTestMenu());
                // IV-V1-2-1 削除終了
            // ユーザ区分が統制措置者端末の場合
            } else if (UserInfoUtil.isRegulationTerminalUser(comInfo.getUserKbnCd())) {
                // 監視端末管理
                popupMenu.add(getMonitorTermManageMenu());
                popupMenu.addSeparator();
                // 警報確認設定(統制)
                popupMenu.add(getMonitorTargetSetupMenu2());
                popupMenu.addSeparator();
                // v3_2-035　変更開始
//                // アラーム設定
//                popupMenu.add(getAlarmSetupMenu());
                // オペレータ初動サポート
                popupMenu.add(getOpsfstactsptlistSetupMenu());
                // v3_2-035  変更終了
                // IV-V1-2-1 削除開始
//                popupMenu.addSeparator();
//                // システム警報試験
//                popupMenu.add(getSystemConfirmTestMenu());
//                popupMenu.addSeparator();
                // IV-V1-2-1 削除終了
                // III-V1-5-1 削除開始
                //// 激甚切替
                //popupMenu.add(getSvreChangeMenu());
                //popupMenu.addSeparator();
                //// 激甚切り戻し
                //popupMenu.add(getReChangeMenu());
                // III-V1-5-1 削除終了
                // ユーザ区分が災対/情報表示端末 or お客様監視端末の場合
            } else if (comInfo.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                    || comInfo.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                    || comInfo.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER) {
                // 監視区域表示（災対・お客様監視)
                popupMenu.add(getMonitorTargetSetupMenu3());
                // IV-V1-2-1 削除開始
//                popupMenu.addSeparator();
//                // システム警報試験
//                popupMenu.add(getSystemConfirmTestMenu());
                // IV-V1-2-1 削除終了
            }
        //v2_2-18 追加開始
        } else {
            // 停電監視の表示
            // ユーザ区分がお客様端末の場合、警報種別判定
            if (comInfo.getUserKbnCd() == UserDivCdConstants.CUSTOMER_USER) {
                if (MHH.isDebug()) {
                    MHH.debug("お客様端末の場合、警報・端子種別設定情報確認");
                }
                // ユーザ区分がお客様端末の場合、警報種別判定
                // 警報・端子種別設定情報を取得
                CommonAlarmTermKindInfo comAlarmTermInfo = CommonAlarmTermKindInfo.getInstance();
                if (comAlarmTermInfo.isPowerFailureFlg() != powerFailureFlgBuff) {

                    if (MHH.isDebug()) {
                        MHH.debug("停電有無変更の場合、メニュー再構築");
                        MHH.debug("前回停電有無情報[" + powerFailureFlgBuff + "]");
                        MHH.debug("今回停電有無情報[" + comAlarmTermInfo.isPowerFailureFlg() + "]");
                    }

                    //前回保管値停電有無情報更新
                    powerFailureFlgBuff = comAlarmTermInfo.isPowerFailureFlg();

                    // メニューアイテム初期化
                    popupMenu = null;
                    popupMenu = new BasePopupMenu();
                    // 発生状況一覧の表示
                    popupMenu.add(getIssueSttnMenu());
                    popupMenu.addSeparator();

                    // 停電監視の表示
                    // ユーザ区分がお客様端末の場合、警報種別判定
                    if (powerFailureFlgBuff) {
                        // 停電監視の場合、メニュー表示
                        popupMenu.add(getPowerfailMonitorMenu());
                        popupMenu.addSeparator();
                    }

                    // ビル状況一覧の表示
                    popupMenu.add(getBillSttnListMenu());
                    popupMenu.addSeparator();

                    // 定間隔計測と運転状態の表示判断
                    boolean opeStatDispFlg = false;
                    boolean regIntMeasDispFlg = false;

                    for (int i = 0; i < comInfo.getFunctionNo().length; i++) {
                        // 機能番号が定間隔計測表示の番号の場合
                        if (comInfo.getFunctionNo()[i] == FunctionNumConstants.REGULAR_INTERVALS) {
                            // 定間隔計測表示フラグをtrueにする
                            regIntMeasDispFlg = true;
                            if (MHH.isDebug()) {
                                MHH.debug(" お客様端末時の機能番号により定間隔計測表示 ");
                            }
                        // 機能番号が運転状態表示の番号の場合
                        } else if (comInfo.getFunctionNo()[i] == FunctionNumConstants.OPERATION_SITUATION) {
                            // 運転状態表示フラグをtrueにする
                            opeStatDispFlg = true;
                            if (MHH.isDebug()) {
                                MHH.debug(" お客様端末時の機能番号により運転状態表示 ");
                            }
                        }
                    }

                    // 定間隔計測表示フラグがtrueとき
                    if (regIntMeasDispFlg) {
                        // 定間隔計測の表示
                        popupMenu.add(getRegIntMeasMenu());
                        popupMenu.addSeparator();
                    }
                    // 運転状態表示フラグがtrueとき
                    if (opeStatDispFlg) {
                        // 運転状況の表示
                        popupMenu.add(getOpeStatMenu());
                        popupMenu.addSeparator();
                    }
                }
            }
        //v2_2-18 追加終了
        }
        popupMenu.show(getMenuButton(), 0, getMenuButton().getHeight());
        return popupMenu;
    }

    /**
     * <p>[概 要] ユーザ識別のポップアップメニューを返します。</p>
     * <p>[詳 細] 直近のユーザ最大10人と五十音のメニューを表示します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0084MA 対応により削除。</p>
     * @return ユーザ識別のポップアップメニュー
     */
//    private BasePopupMenu  getPopupUser() {
//        if (popupUser == null) {
//            popupUser = new BasePopupMenu();
//        }
//        popupUser.removeAll();
//
//        if (setCyokkinUser()) {
//            // 認証APIから正常にユーザ情報を取得できたとき
//            if (selectedCyokkinUserData[0][0] != null) {
//                popupUser.add(getUserDistingCyokkin1());
//                popupUser.addSeparator();
//            }
//            if (selectedCyokkinUserData[1][0] != null) {
//                popupUser.add(getUserDistingCyokkin2());
//                popupUser.addSeparator();
//            }
//            if (selectedCyokkinUserData[2][0] != null) {
//                popupUser.add(getUserDistingCyokkin3());
//                popupUser.addSeparator();
//            }
//            if (selectedCyokkinUserData[3][0] != null) {
//                popupUser.add(getUserDistingCyokkin4());
//                popupUser.addSeparator();
//            }
//            if (selectedCyokkinUserData[4][0] != null) {
//                popupUser.add(getUserDistingCyokkin5());
//                popupUser.addSeparator();
//            }
//            if (selectedCyokkinUserData[5][0] != null) {
//                popupUser.add(getUserDistingCyokkin6());
//                popupUser.addSeparator();
//            }
//            if (selectedCyokkinUserData[6][0] != null) {
//                popupUser.add(getUserDistingCyokkin7());
//                popupUser.addSeparator();
//            }
//            if (selectedCyokkinUserData[7][0] != null) {
//                popupUser.add(getUserDistingCyokkin8());
//                popupUser.addSeparator();
//            }
//            if (selectedCyokkinUserData[8][0] != null) {
//                popupUser.add(getUserDistingCyokkin9());
//                popupUser.addSeparator();
//            }
//            if (selectedCyokkinUserData[9][0] != null) {
//                popupUser.add(getUserDistingCyokkin10());
//                popupUser.addSeparator();
//            }
//            popupUser.add(getUserDistingInitialMenu());
//            popupUser.show(getUserDistingButton(), 0, getUserDistingButton().getHeight());
//        }
//        return popupUser;
//    }

    /**
     * <p>[概 要] ユーザ識別ポップアップメニューを生成します。</p>
     * <p>[詳 細] 直近ユーザ（最大 10 人）及び五十音のメニューを表示します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0084MA 対応により追加。</p>
     */
    void createUserDistingPopupMenu() {

        if (selectedCyokkinUserData[0][0] != null) {
            // 直近ユーザ 1 のメニューを登録
            popupUser.add(getUserDistingCyokkin1());
            popupUser.addSeparator();
        }

        if (selectedCyokkinUserData[1][0] != null) {
            // 直近ユーザ 2 のメニューを登録
            popupUser.add(getUserDistingCyokkin2());
            popupUser.addSeparator();
        }

        if (selectedCyokkinUserData[2][0] != null) {
            // 直近ユーザ 3 のメニューを登録
            popupUser.add(getUserDistingCyokkin3());
            popupUser.addSeparator();
        }

        if (selectedCyokkinUserData[3][0] != null) {
            // 直近ユーザ 4 のメニューを登録
            popupUser.add(getUserDistingCyokkin4());
            popupUser.addSeparator();
        }

        if (selectedCyokkinUserData[4][0] != null) {
            // 直近ユーザ 5 のメニューを登録
            popupUser.add(getUserDistingCyokkin5());
            popupUser.addSeparator();
        }

        if (selectedCyokkinUserData[5][0] != null) {
            // 直近ユーザ 6 のメニューを登録
            popupUser.add(getUserDistingCyokkin6());
            popupUser.addSeparator();
        }

        if (selectedCyokkinUserData[6][0] != null) {
            // 直近ユーザ 7 のメニューを登録
            popupUser.add(getUserDistingCyokkin7());
            popupUser.addSeparator();
        }

        if (selectedCyokkinUserData[7][0] != null) {
            // 直近ユーザ 8 のメニューを登録
            popupUser.add(getUserDistingCyokkin8());
            popupUser.addSeparator();
        }

        if (selectedCyokkinUserData[8][0] != null) {
            // 直近ユーザ 9 のメニューを登録
            popupUser.add(getUserDistingCyokkin9());
            popupUser.addSeparator();
        }

        if (selectedCyokkinUserData[9][0] != null) {
            // 直近ユーザ 10 のメニューを登録
            popupUser.add(getUserDistingCyokkin10());
            popupUser.addSeparator();
        }

        // 五十音順のメニューを登録
        popupUser.add(getUserDistingInitialMenu());
    }

    /**
     * <p>[概 要] ユーザ識別ポップアップメニューを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0084MA 対応により追加。</p>
     */
    void showUserDistingPopupMenu() {

        if (popupUser != null) {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        // ユーザ識別ポップアップメニューを表示
                        popupUser.show(getUserDistingButton(), 0, getUserDistingButton().getHeight());
                    }
                });
            } catch (InterruptedException e) {

                // 対応する必要はありません
            } catch (InvocationTargetException e) {

                // 対応する必要はありません
            }
        }
    }

    /**
     * <p>[概 要] 発生状況一覧のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生状況一覧のメニュー
     */
    private BaseMenu getIssueSttnMenu() {
        if (issueSttnMenu == null) {
            issueSttnMenu = new BaseMenu();
            issueSttnMenu.setText("発生状況一覧");
            issueSttnMenu.add(getTrblMenuItem());
            //ユーザ区分がお客様端末で無い時
            if (comInfo.getUserKbnCd() != UserDivCdConstants.CUSTOMER_USER) {
                issueSttnMenu.addSeparator();
                issueSttnMenu.add(getCommTrblMenuItem());
                //v2_2-18 削除開始
                //issueSttnMenu.addSeparator();
                //issueSttnMenu.add(getPowerfailMenuItem());
                //v2_2-18 削除終了
                issueSttnMenu.addSeparator();
                issueSttnMenu.add(getBkupMenuItem());
            }

        }
        return issueSttnMenu;
    }

    /**
     * <p>[概 要] 故障のメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 故障のメニューアイテム
     */
    private BaseMenuItem getTrblMenuItem() {
        if (trblMenuItem == null) {
            trblMenuItem = new BaseMenuItem();
            trblMenuItem.setText("故障");
            trblMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                     // メニューボタンを非活性化
                     trblMenuItem.setEnabled(false);
                     TrblGenSttnListCL frame = new TrblGenSttnListCL();
                     frame.setVisible(true);
                     frame.displayTrblGenSttnList();
                }
            });
        }
        return trblMenuItem;
    }

    /**
     * <p>[概 要] 通信異常のメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常のメニューアイテム
     */
    private BaseMenuItem getCommTrblMenuItem() {
        if (commTrblMenuItem == null) {
            commTrblMenuItem = new BaseMenuItem();
            commTrblMenuItem.setText("通信異常");
            commTrblMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // メニューボタンを非活性化
                    commTrblMenuItem.setEnabled(false);
                    CommTrblGenSttnListCL frame = new CommTrblGenSttnListCL();
                    frame.setVisible(true);
                    frame.displayCommTrblGenSttnList();
                }
            });
        }
        return commTrblMenuItem;
    }

    /**
     * <p>[概 要] 停電のメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/02/03 v2_2-18 削除
     * @return 停電のメニューアイテム
     */
    //private BaseMenuItem getPowerfailMenuItem() {
    //    if (powerfailMenuItem == null) {
    //        powerfailMenuItem = new BaseMenuItem();
    //        powerfailMenuItem.setText("停電");
    //        powerfailMenuItem.addActionListener(new ActionListener() {
    //            public void actionPerformed(ActionEvent e) {
    //                 // メニューボタンを非活性化
    //                 powerfailMenuItem.setEnabled(false);
    //                 PowerfailGenSttnListCL frame = new PowerfailGenSttnListCL();
    //                 frame.setVisible(true);
    //                 frame.displayPowerfailGenSttnList();
    //            }
    //        });
    //    }
    //    return powerfailMenuItem;
    //}

    /**
     * <p>[概 要] B系のメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  B系のメニューアイテム
     */
    private BaseMenuItem getBkupMenuItem() {
         if (bkupMenuItem == null) {
             bkupMenuItem = new BaseMenuItem();
             bkupMenuItem.setText("B系");
             bkupMenuItem.addActionListener(new ActionListener() {
                 public void actionPerformed(ActionEvent e) {
                     // メニューボタンを非活性化
                     bkupMenuItem.setEnabled(false);
                     BkupAlarmGenSttnListCL frame = new BkupAlarmGenSttnListCL();
                     frame.setVisible(true);
                     frame.displayBkupAlarmGenSttnList();
                 }
             });
         }
         return bkupMenuItem;
    }

    /**
     * <p>[概 要] 停電監視のメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/02/03 v2_2-18 追加
     * @return 停電監視のメニューアイテム
     */
    private BaseMenuItem getPowerfailMonitorMenu() {
        if (powerfailMonitorMenu == null) {
            powerfailMonitorMenu = new BaseMenuItem();
            powerfailMonitorMenu.setText("停電監視");
            powerfailMonitorMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    PowerfailMonitorCL frame = PowerfailMonitorCL.getInstance();
                    PowerfailMonitorCP cp = new PowerfailMonitorCP();
                    cp.setType(PowerfailMonitorCP.TYPE_MENU);
                    frame.show(cp);
                }
            });
        }
        return powerfailMonitorMenu;
    }

    /**
     * <p>[概 要] 警報確認一覧のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/16 v2_2-02 削除
     * @return 警報確認一覧のメニュー
     */
    //private BaseMenuItem getAlarmConfirmMenu() {
    //    if (alarmConfirmMenu == null) {
    //        alarmConfirmMenu = new BaseMenuItem();
    //        alarmConfirmMenu.setText("警報確認一覧");
    //        alarmConfirmMenu.addActionListener(new ActionListener() {
    //            public void actionPerformed(ActionEvent e) {
    //                alarmConfirmMenu.setEnabled(false);
    //                ConfirmAlarmListCL frame = new ConfirmAlarmListCL();
    //                frame.setVisible(true);
    //                frame.displayConfirmAlarmListCL();
    //            }
    //        });
    //    }
    //    return alarmConfirmMenu;
    //}

    /**
     * <p>[概 要] ビル状況一覧のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状況一覧のメニュー
     */
    private BaseMenuItem getBillSttnListMenu() {
        if (billSttnListMenu == null) {
            billSttnListMenu = new BaseMenuItem();
            billSttnListMenu.setText("ビル状況一覧");
            billSttnListMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                     // メニューボタンを非活性化
                     billSttnListMenu.setEnabled(false);
                     BilSttnListCL frame = new BilSttnListCL();
                     frame.setVisible(true);
                     frame.displayBilSttnListCL();
                }
            });
        }
        return billSttnListMenu;
    }

    /**
     * <p>[概 要] 対応情報一覧のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応情報一覧のメニュー
     */
    private BaseMenuItem getSupportSttnMenu() {
        if (supportSttnMenu == null) {
            supportSttnMenu = new BaseMenuItem();
            supportSttnMenu.setText("対応情報一覧");
            supportSttnMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    SupportInfoListCL frame = new SupportInfoListCL();
                    frame.setVisible(true);
                    supportSttnMenu.setEnabled(false);
                }
            });
        }
        return supportSttnMenu;
    }

    /**
     * <p>[概 要] 対応検索のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0019 SP 対応により追加。</p>
     * @return 対応検索のメニュー
     */
    private BaseMenuItem getSupportSrchMenu() {
        if (supportSrchMenu == null) {
            supportSrchMenu = new BaseMenuItem();
            supportSrchMenu.setText("対応検索");
            supportSrchMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    showSupportInfoSearchCondSetupCL();
                }
            });
        }
        return supportSrchMenu;
    }

    /**
     * <p>[概 要] 定間隔計測のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測のメニュー
     */
    private BaseMenuItem getRegIntMeasMenu() {
        if (regIntMeasMenu == null) {
            regIntMeasMenu = new BaseMenuItem();
            regIntMeasMenu.setText("定間隔計測");
            regIntMeasMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    RegIntMeasDispCL frame = new RegIntMeasDispCL();
                    frame.setVisible(true);
                    frame.displayRegIntMeasDisp();
                }
            });
        }
        return regIntMeasMenu;
    }

    /**
     * <p>[概 要] 運転状態のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態のメニュー
     */
    private BaseMenuItem getOpeStatMenu() {
        if (opeStatMenu == null) {
            opeStatMenu = new BaseMenuItem();
            opeStatMenu.setText("運転状態");
            opeStatMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    OpeStatInfoSetupCL frame = new OpeStatInfoSetupCL();
                    frame.setVisible(true);
                }
            });
        }
        return opeStatMenu;
    }

    /**
     * <p>[概 要] 遠隔制御のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御のメニュー
     */
    private BaseMenuItem getRemoteCtrMenu() {
        if (remoteCtrlMenu == null) {
            remoteCtrlMenu = new BaseMenuItem();
            remoteCtrlMenu.setText("遠隔制御");
            remoteCtrlMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // メニューボタンを非活性化
                    remoteCtrlMenu.setEnabled(false);
                    RemoteCtrlPswdInputCL frame = new RemoteCtrlPswdInputCL();
                    frame.setVisible(true);
                }
            });
        }
        return remoteCtrlMenu;
    }

    /**
     * <p>[概 要] 連絡情報配信のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡情報配信のメニュー
     */
    // IV-V1-2-1 削除開始
//    private BaseMenuItem getContactListMenu() {
//        if (contactListMenu == null) {
//            contactListMenu = new BaseMenuItem();
//            contactListMenu.setText("連絡情報配信");
//            contactListMenu.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    ContactListCL frame = new ContactListCL();
//                    ContactListCP cp = new ContactListCP();
//                    frame.receiveParameter(cp);
//                    frame.setVisible(true);
//                }
//            });
//        }
//        return contactListMenu;
//    }
    // IV-V1-2-1 削除終了
    /**
     * <p>[概 要] 地図情報表示のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地図情報表示のメニュー
     */
    private BaseMenuItem getMapInfoMenu() {
        if (mapInfoMenu == null) {
            mapInfoMenu = new BaseMenuItem();
            mapInfoMenu.setText("地図情報表示");
            mapInfoMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    // II-V1-5-7 変更開始
                    ////地図情報画面呼び出しメソッドへ
                    //mapBtnActionPerformed();
                    if (MHH.isDebug()) {
                        MHH.debug("保守支援Web・地域設定画面（ポータルメニュー）"
                                + "起動要求処理開始（他システム連携機能 Ｗｅｂ起動処理）");
                    }
                    try {
                        int code = SsoBrowserLauncher.launchMoveSetArea();
                        callBackExternalSystemUrlCode(code);
                    } catch (Exception ex) {
                        // 例外を通知
                        callBackExternalSystemUrlException(ex);
                    }
                    if (MHH.isDebug()) {
                        MHH.debug("保守支援Web・地域設定画面（ポータルメニュー）"
                                + "起動要求処理終了（他システム連携機能 Ｗｅｂ起動処理）");
                    }
                    // II-V1-5-7 変更終了
                }
            });
        }
        return mapInfoMenu;
    }

    /**
     * <p>[概 要] 外部システムを URL 起動処理から返却されたコードの通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/18 II-V1-5-7 追加
     * @param code 外部システムを URL 起動処理から返却されたコード
     */
    public void callBackExternalSystemUrlCode(int code) {

        if (code != SSOConst.SSO_MSG_GENERAL_SUCCESS) {
            // エラーダイアログを表示します。
            createAndShowDialog(MESSAGE_ID_URL_ERROR, new String[] {String.valueOf(code)});

            // ログを出力します。
            writeWarningLog(MESSAGE_ID_URL_WARN_LOG, new String[] {String.valueOf(code)});
        } else {
            if (MHH.isDebug()) {
                MHH.debug("他システム連携機能（Ｗｅｂ起動処理）からの返却値は正常です。"
                        + "返却値：" + code);
            }
        }
    }

    /**
     * <p>[概 要] 外部システムを URL 起動処理の例外の通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/18 II-V1-5-7 追加
     * @param e 外部システムを URL 起動処理の例外
     */
    public void callBackExternalSystemUrlException(Exception e) {

        // エラーダイアログを表示します。
        createAndShowDialog(MESSAGE_ID_EXCEPTION, null);

        // ログを出力します。
        writeErrorLog(MESSAGE_LOG_ID_EXCEPTION, e);
    }

    /**
     * <p>[概 要] ダイアログを生成し表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/18 II-V1-5-7 追加
     * @param messageId     メッセージID
     * @param messageValues メッセージに埋め込む文字列
     */
    private void createAndShowDialog(String messageId, String[] messageValues) {

        BaseDialog dialog = BaseDialog.createDialog(
                                            this,
                                            this.getTitle(),
                                            null,
                                            DialogConstants.BUTTON_KIND_OK,
                                            DialogConstants.MESSAGE_KIND_ERROR,
                                            messageId,
                                            messageValues);
        // 画面の中央に移動
        dialog.setBounds(ClientUtil.getCenterRectangle(
                                            dialog.getWidth(), dialog.getHeight()));
        // ダイアログを表示
        dialog.showDialog();
    }

    /**
     * <p>[概 要] 警告ログメッセージを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/18 II-V1-5-7 追加
     * @param messageId     メッセージID
     * @param messageValues メッセージに埋め込む文字列
     */
    private void writeWarningLog(String messageId, String[] messageValues) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] ログメッセージを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/18 II-V1-5-7 追加
     * @param messageId    メッセージ ID
     * @param newException 処理異常ログの出力原因となった例外
     */
    private void writeErrorLog(String messageId, Throwable newException) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setException(newException);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] イベント履歴のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベント履歴のメニュー
     */
    private BaseMenuItem getEventHistorytMenu() {
        if (eventHistoryMenu == null) {
            eventHistoryMenu = new BaseMenuItem();
            eventHistoryMenu.setText("イベント履歴");
            eventHistoryMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    EventHistorySrchCP param = new EventHistorySrchCP();
                    param.setGamenFlg(EventHistorySrchCP.FROM_OTHERS);
                    doDisplayEventHistoryCL(param);
                }
            });
        }
        return eventHistoryMenu;
    }

    /**
     * <p>[概 要] イベント履歴検索設定画面を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 画面間遷移パラメータ
     */
    private void doDisplayEventHistoryCL(EventHistorySrchCP param) {
        final AbstractFrame thisFrame = this;
        String[] msgId = EventHistorySrchCL.getAlarmMessageId(param.getGamenFlg());
        if (msgId[0].length() > 0) {
            BaseDialog alarmDialog = BaseDialog.createDialog(this, FUNCTION_NAME, ClientUtil.SYSTEM_DATE_FORMAT
                    .format(new Date()), DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_WARNING, msgId[0], new String[]{msgId[1]});
            // CWK2-0027FC,CWK2-0039FC 追加開始
            // 画面の中央に移動
            alarmDialog.setBounds(ClientUtil.getCenterRectangle(alarmDialog.getWidth(), alarmDialog.getHeight()));
            // CWK2-0027FC,CWK2-0039FC 追加終了
            // ダイアログを表示します。
            alarmDialog.showDialog();
        } else {
            if (!EventHistorySrchCL.isExistInstance()) {
                EventHistorySrchCL cl = EventHistorySrchCL.getInstance();
                cl.receiveParameter(thisFrame, param);
                cl.setVisible(true);
            } else {
                EventHistorySrchCL cl = EventHistorySrchCL.getInstance();
                cl.setVisible(true);
            }
        }
    }

    /**
     * <p>[概 要] 監視端末管理のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視端末管理のメニュー
     */
    private BaseMenu getMonitorTermManageMenu() {
         if (monitorTermManageMenu == null) {
             monitorTermManageMenu = new BaseMenu();
             monitorTermManageMenu.setText("監視端末管理");
             if (UserInfoUtil.isRegulationTerminalUser(comInfo.getUserKbnCd())) {
                monitorTermManageMenu.add(getMonitorTermMenuItem());
                monitorTermManageMenu.addSeparator();
                monitorTermManageMenu.add(getCustTermMenuItem());
             }
         }
         return monitorTermManageMenu;
    }

    /**
     * <p>[概 要] 監視端末のメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  監視端末のメニューアイテム
     */
    private BaseMenuItem getMonitorTermMenuItem() {
        if (monitorTermMenuItem == null) {
            monitorTermMenuItem = new BaseMenuItem();
            monitorTermMenuItem.setText("監視端末");
            monitorTermMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // メニューボタンを非活性化
                    monitorTermMenuItem.setEnabled(false);
                    DispMonitorSttnMonitorTermCL frame = new DispMonitorSttnMonitorTermCL();
                    frame.getInitInfomation();
                    frame.setVisible(true);
                }
            });
        }
        return monitorTermMenuItem;
    }

    /**
     * <p>[概 要] お客様端末のメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  お客様端末のメニューアイテム
     */
    private BaseMenuItem getCustTermMenuItem() {
        if (custTermMenuItem == null) {
            custTermMenuItem = new BaseMenuItem();
            custTermMenuItem.setText("お客様端末");
            custTermMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // メニューボタンを非活性化
                    custTermMenuItem.setEnabled(false);
                    DispMonitorSetupSttnCustTermCL frame = new DispMonitorSetupSttnCustTermCL();
                    frame.getInitInfomation();
                    frame.setVisible(true);
                }
            });
        }
        return custTermMenuItem;
    }

    /**
     * <p>[概 要] 監視区域表示（監視端末)のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視区域表示（監視端末)のメニュー
     */
    private BaseMenuItem getMonitorTargetSetupMenu1() {
        if (monitorTargetSetupMenu1 == null) {
            monitorTargetSetupMenu1 = new BaseMenuItem();
            monitorTargetSetupMenu1.setText("監視対象設定");
            monitorTargetSetupMenu1.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // メニューボタンを非活性化
                    monitorTargetSetupMenu1.setEnabled(false);
                    DispMonitorAreaCL frame = new DispMonitorAreaCL();
                    frame.getInitInfomation();
                    frame.setVisible(true);
                }
            });
        }
        return monitorTargetSetupMenu1;
    }

    /**
     * <p>[概 要] 警報確認設定（統制)のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  警報確認設定（統制)のメニュー
     */
    private BaseMenuItem getMonitorTargetSetupMenu2() {
        if (monitorTargetSetupMenu2 == null) {
            monitorTargetSetupMenu2 = new BaseMenuItem();
            monitorTargetSetupMenu2.setText("監視対象設定");
            monitorTargetSetupMenu2.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // メニューボタンを非活性化
                    monitorTargetSetupMenu2.setEnabled(false);
                    SetupAlarmConfirmCtrlTermCL frame = new SetupAlarmConfirmCtrlTermCL();
                    frame.getInitInfomation();
                    frame.setVisible(true);
                }
            });
        }
        return monitorTargetSetupMenu2;
    }

    /**
     * <p>[概 要] 監視区域表示（災対・お客様監視)のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  監視区域表示（災対・お客様監視)のメニュー
     */
    private BaseMenuItem getMonitorTargetSetupMenu3() {
        if (monitorTargetSetupMenu3 == null) {
            monitorTargetSetupMenu3 = new BaseMenuItem();
            monitorTargetSetupMenu3.setText("監視対象設定");
            monitorTargetSetupMenu3.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // メニューボタンを非活性化
                    monitorTargetSetupMenu3.setEnabled(false);
                    DispMonitorAreaMesrInfoCustTermCL frame = new DispMonitorAreaMesrInfoCustTermCL();
                    frame.getInitInfomation();
                    frame.setVisible(true);
                }
            });
        }
        return monitorTargetSetupMenu3;
    }

    // v3_2-035　変更開始
//    /**
//     * <p>[概 要] アラーム設定のメニューを返します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return アラーム設定のメニュー
//     */
//    private BaseMenuItem getAlarmSetupMenu() {
//        if (alarmSetupMenu == null) {
//            alarmSetupMenu = new BaseMenuItem();
//            alarmSetupMenu.setText("アラーム設定");
//            alarmSetupMenu.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    SystemAlarmSetupListCL frame = new SystemAlarmSetupListCL();
//                    frame.receiveParameter(null);
//                    frame.setVisible(true);
//                    alarmSetupMenu.setEnabled(false);
//                }
//            });
//        }
//        return alarmSetupMenu;
//    }

    /**
     * <p>[概 要] オペレータ初動サポートのメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return オペレータ初動サポートのメニュー
     */
    private BaseMenuItem getOpsfstactsptlistSetupMenu() {
        if (opsfstactsptlistSetupMenu == null) {
            opsfstactsptlistSetupMenu = new BaseMenuItem();
            opsfstactsptlistSetupMenu.setText("オペレータ初動サポート");
            opsfstactsptlistSetupMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    OpeFstActSptListCL.getInstance().setVisible(true);
                    opsfstactsptlistSetupMenu.setEnabled(false);
                }
            });
        }
        return opsfstactsptlistSetupMenu;
    }
    // v3_2-035  変更終了

    /**
     * <p>[概 要] システム警報試験のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム警報試験のメニュー
     */
    // IV-V1-2-1 削除開始
//    private BaseMenuItem getSystemConfirmTestMenu() {
//        if (systemConfirmTestMenu == null) {
//            systemConfirmTestMenu = new BaseMenuItem();
//            systemConfirmTestMenu.setText("システム警報試験");
//            systemConfirmTestMenu.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    SystemAlarmTestCL frame = new SystemAlarmTestCL();
//                    frame.setVisible(true);
//                    frame.displaySystemAlarmTest();
//                }
//            });
//        }
//        return systemConfirmTestMenu;
//    }
    // IV-V1-2-1 削除終了
    /**
     * <p>[概 要] 激甚切替のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 激甚切替のメニュー
     */
    private BaseMenuItem getSvreChangeMenu() {
        if (svreChangeMenu == null) {
            svreChangeMenu = new BaseMenuItem();
            svreChangeMenu.setText("激甚切替");
            svreChangeMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    svreChangeMenu.setEnabled(false);
                    isOpenGekijinChange = true;
                    // III-V1-5-1 削除行
                    //drChangeWindow = new DRChangeCL();
                }
            });
        }
        return svreChangeMenu;
    }

    /**
     * <p>[概 要] 激甚切戻しのメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 激甚切戻しのメニュー
     */
    private BaseMenuItem getReChangeMenu() {
        if (reChangeMenu == null) {
            reChangeMenu = new BaseMenuItem();
            reChangeMenu.setText("激甚切戻し");
            reChangeMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    reChangeMenu.setEnabled(false);
                    isOpenGekijinReturn = true;
                    // III-V1-5-1 削除行
                    //drRecoverWindow = new DRRecoverCL();
                }
            });
        }
        return reChangeMenu;
    }

    /**
     * <p>[概 要] メニューボタンを活性化させます。</p>
     * <p>[詳 細] 取得した画面IDに対応するメニューボタンを活性化させます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionId 活性化させるメニューの画面ID
     */
    public void menuReturn(String functionId) {
        // 画面IDのメニューボタンを活性化させます

        // 故障画面の画面ID
        final String trblMenu = "A020100";
        // 通信異常画面の画面ID
        final String commTrblMenu = "A020500";
        //v2_2-18 削除開始
        //// 停電画面の画面ID
        //final String powerfailMenu = "A020300";
        //v2_2-18 削除終了
        // B系画面の画面ID
        final String bkupMenu = "A020700";
        //v2_2-18 追加開始
        // 停電監視画面の画面ID
        final String powerfailMonitorMenu = "A280100";
        //v2_2-18 追加終了
        // ビル状況一覧画面の画面ID
        final String billSttnList = "A021000";
        //v2_2-02 削除開始
        //// 警報確認一覧の画面ID
        //final String alarmConf = "A010100";
        //v2_2-02 削除終了
        // 遠隔制御画面の画面ID
        final String remoteCtr = "D0101";
        // 監視端末画面の画面ID
        final String monitorTermMenu = "B020100";
        // お客様端末画面の画面ID
        final String custTermMenu = "B021400";
        // 監視区域表示（監視端末)画面の画面ID
        final String monitorTargetSetup1 = "B020300";
        // 警報確認設定（統制)画面の画面ID
        final String monitorTargetSetup2 = "B030100";
        // 監視区域表示（災対・お客様監視)画面の画面ID
        final String monitorTargetSetup3 = "B030200";
        // 対応情報一覧
        final String supportInfoCl = "F010300";
        // v3_2-035　変更開始
//        // アラーム設定一覧
//        final String alarmSetupListCL = "F040200";
        // オペレータ初動サポート
        final String opsfstactsptlist = "M010101";
        // v3_2-035  変更終了
        // 激甚切り替え画面
        final String gekijinChange = "Y010100";
        // 激甚切り戻し画面
        final String gekijinReturn = "Y010200";

        // CWK2-0051 SP 追加開始
        boolean target = checkTerminal();
        // CWK2-0051 SP 追加終了

        if (trblMenu.equals(functionId)) {
            // CWK2-0051 SP 追加開始
            // 基本監視のときはメニュー活性化制御を行わない
            if (target && kansiFlg == KansiFlagConstants.BASIC) {
                return;
            }
            // CWK2-0051 SP 追加終了
            // 故障
            getTrblMenuItem().setEnabled(true);
        } else if (commTrblMenu.equals(functionId)) {
            // CWK2-0051 SP 追加開始
            // 基本監視のときはメニュー活性化制御を行わない
            if (target && kansiFlg == KansiFlagConstants.BASIC) {
                return;
            }
            // CWK2-0051 SP 追加終了
            // 通信異常
            getCommTrblMenuItem().setEnabled(true);
        //v2_2-18 削除開始
        //} else if (powerfailMenu.equals(functionId)) {
        //    // CWK2-0051 SP 追加開始
        //    // 基本監視のときはメニュー活性化制御を行わない
        //    if (target && kansiFlg == KansiFlagConstants.BASIC) {
        //        return;
        //    }
        //    // CWK2-0051 SP 追加終了
        //    // 停電
        //    getPowerfailMenuItem().setEnabled(true);
        //v2_2-18 削除終了
        } else if (bkupMenu.equals(functionId)) {
            // CWK2-0051 SP 追加開始
            // 基本監視のときはメニュー活性化制御を行わない
            if (target && kansiFlg == KansiFlagConstants.BASIC) {
                return;
            }
            // CWK2-0051 SP 追加終了
            // B系
            getBkupMenuItem().setEnabled(true);
        //v2_2-18 追加開始
        } else if (powerfailMonitorMenu.equals(functionId)) {
            // CWK2-0051 SP 追加開始
            // 基本監視のときはメニュー活性化制御を行わない
            if (target && kansiFlg == KansiFlagConstants.BASIC) {
                return;
            }
            // 停電監視
            getPowerfailMonitorMenu().setEnabled(true);
        //v2_2-18 追加終了
        } else if (billSttnList.equals(functionId)) {
            // CWK2-0051 SP 追加開始
            // 基本監視のときはメニュー活性化制御を行わない
            if (target && kansiFlg == KansiFlagConstants.BASIC) {
                return;
            }
            // CWK2-0051 SP 追加終了
            // ビル状況一覧
            getBillSttnListMenu().setEnabled(true);
        //v2_2-02 削除開始
        //} else if (alarmConf.equals(functionId)) {
        //    // CWK2-0051 SP 追加開始
        //    // 基本監視のときはメニュー活性化制御を行わない
        //    if (target && kansiFlg == KansiFlagConstants.BASIC) {
        //        return;
        //    }
        //    // CWK2-0051 SP 追加終了
        //    // 警報確認一覧
        //    getAlarmConfirmMenu().setEnabled(true);
        //v2_2-02 削除終了
        } else if (remoteCtr.equals(functionId)) {
            // 遠隔制御
            getRemoteCtrMenu().setEnabled(true);
        } else if (monitorTermMenu.equals(functionId)) {
            // 監視端末画面
            getMonitorTermMenuItem().setEnabled(true);
        } else if (custTermMenu.equals(functionId)) {
            // お客様端末画面
            getCustTermMenuItem().setEnabled(true);
        } else if (monitorTargetSetup1.equals(functionId)) {
            // 監視区域表示（監視端末)
            getMonitorTargetSetupMenu1().setEnabled(true);
        } else if (monitorTargetSetup2.equals(functionId)) {
            // 警報確認設定（統制)
            getMonitorTargetSetupMenu2().setEnabled(true);
        } else if (monitorTargetSetup3.equals(functionId)) {
            // 監視区域表示（災対・お客様監視)
            getMonitorTargetSetupMenu3().setEnabled(true);
        } else if (supportInfoCl.equals(functionId)) {
            // 対応情報一覧
            getSupportSttnMenu().setEnabled(true);
        // v3_2-035　変更開始
//        } else if (alarmSetupListCL.equals(functionId)) {
//            // アラーム設定一覧
//            getAlarmSetupMenu().setEnabled(true);
        } else if (opsfstactsptlist.equals(functionId)) {
            // オペレータ初動サポート
            getOpsfstactsptlistSetupMenu().setEnabled(true);
        // v3_2-035  変更終了
        } else if (gekijinChange.equals(functionId)) {
            // 激甚切り替え
            isOpenGekijinChange = false;
            chkGekijin();
        } else if (gekijinReturn.equals(functionId)) {
            // 激甚切り戻し
            isOpenGekijinReturn = false;
            chkGekijin();
        }

        if (MHH.isDebug()) {
            MHH.debug("メニューボタン活性化  functionId:" + functionId);
        }
    }

    /**
     * <p>[概 要] ユーザ識別の50音のメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別の50音のメニュー
     */
    private BaseMenu getUserDistingInitialMenu() {
        if (userDistingInitialMenu == null) {
            userDistingInitialMenu = new BaseMenu();
            userDistingInitialMenu.setText("五十音順");
            userDistingInitialMenu.add(getUserDistingAgyoItem1());
            userDistingInitialMenu.addSeparator();
            userDistingInitialMenu.add(getUserDistingKagyoItem1());
            userDistingInitialMenu.addSeparator();
            userDistingInitialMenu.add(getUserDistingSagyoItem1());
            userDistingInitialMenu.addSeparator();
            userDistingInitialMenu.add(getUserDistingTagyoItem1());
            userDistingInitialMenu.addSeparator();
            userDistingInitialMenu.add(getUserDistingNagyoItem1());
            userDistingInitialMenu.addSeparator();
            userDistingInitialMenu.add(getUserDistingHagyoItem1());
            userDistingInitialMenu.addSeparator();
            userDistingInitialMenu.add(getUserDistingMagyoItem1());
            userDistingInitialMenu.addSeparator();
            userDistingInitialMenu.add(getUserDistingYagyoItem1());
            userDistingInitialMenu.addSeparator();
            userDistingInitialMenu.add(getUserDistingRagyoItem1());
            userDistingInitialMenu.addSeparator();
            userDistingInitialMenu.add(getUserDistingWagyoItem1());
            userDistingInitialMenu.addSeparator();
            userDistingInitialMenu.add(getUserDistingAlphabetItem());
        }
        return userDistingInitialMenu;
    }

    /**
     * <p>[概 要] ユーザ識別の直近１のメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別の直近１のメニューアイテム
     */
    private BaseMenuItem getUserDistingCyokkin1() {
        if (userDistingCyokkin1 == null) {
            userDistingCyokkin1 = new BaseMenuItem();
            userDistingCyokkin1.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    userSelectedActionPerformed(selectedCyokkinUserData[0]);
                }
            });
        }
        return userDistingCyokkin1;
    }

    /**
     * <p>[概 要] ユーザ識別の直近２のメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別の直近２のメニューアイテム
     */
    private BaseMenuItem getUserDistingCyokkin2() {
        if (userDistingCyokkin2 == null) {
            userDistingCyokkin2 = new BaseMenuItem();
            userDistingCyokkin2.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    userSelectedActionPerformed(selectedCyokkinUserData[1]);
                }
            });
        }
        return userDistingCyokkin2;
    }

    /**
     * <p>[概 要] ユーザ識別の直近３のメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別の直近３のメニューアイテム
     */
    private BaseMenuItem getUserDistingCyokkin3() {
        if (userDistingCyokkin3 == null) {
            userDistingCyokkin3 = new BaseMenuItem();
            userDistingCyokkin3.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    userSelectedActionPerformed(selectedCyokkinUserData[2]);
                }
            });
        }
        return userDistingCyokkin3;
    }

    /**
     * <p>[概 要] ユーザ識別の直近４のメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別の直近４のメニューアイテム
     */
    private BaseMenuItem getUserDistingCyokkin4() {
        if (userDistingCyokkin4 == null) {
            userDistingCyokkin4 = new BaseMenuItem();
            userDistingCyokkin4.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    userSelectedActionPerformed(selectedCyokkinUserData[3]);
                }
            });
        }
        return userDistingCyokkin4;
    }

    /**
     * <p>[概 要] ユーザ識別の直近５のメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別の直近５のメニューアイテム
     */
    private BaseMenuItem getUserDistingCyokkin5() {
        if (userDistingCyokkin5 == null) {
            userDistingCyokkin5 = new BaseMenuItem();
            userDistingCyokkin5.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    userSelectedActionPerformed(selectedCyokkinUserData[4]);
                }
            });
        }
        return userDistingCyokkin5;
    }

    /**
     * <p>[概 要] ユーザ識別の直近６のメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別の直近６のメニューアイテム
     */
    private BaseMenuItem getUserDistingCyokkin6() {
        if (userDistingCyokkin6 == null) {
            userDistingCyokkin6 = new BaseMenuItem();
            userDistingCyokkin6.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    userSelectedActionPerformed(selectedCyokkinUserData[5]);
                }
            });
        }
        return userDistingCyokkin6;
    }

    /**
     * <p>[概 要] ユーザ識別の直近７のメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別の直近７のメニューアイテム
     */
    private BaseMenuItem getUserDistingCyokkin7() {
        if (userDistingCyokkin7 == null) {
            userDistingCyokkin7 = new BaseMenuItem();
            userDistingCyokkin7.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    userSelectedActionPerformed(selectedCyokkinUserData[6]);
                }
            });
        }
        return userDistingCyokkin7;
    }

    /**
     * <p>[概 要] ユーザ識別の直近８のメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別の直近８のメニューアイテム
     */
    private BaseMenuItem getUserDistingCyokkin8() {
        if (userDistingCyokkin8 == null) {
            userDistingCyokkin8 = new BaseMenuItem();
            userDistingCyokkin8.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    userSelectedActionPerformed(selectedCyokkinUserData[7]);
                }
            });
        }
        return userDistingCyokkin8;
    }

    /**
     * <p>[概 要] ユーザ識別の直近９のメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別の直近９のメニューアイテム
     */
    private BaseMenuItem getUserDistingCyokkin9() {
        if (userDistingCyokkin9 == null) {
            userDistingCyokkin9 = new BaseMenuItem();
            userDistingCyokkin9.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    userSelectedActionPerformed(selectedCyokkinUserData[8]);
                }
            });
        }
        return userDistingCyokkin9;
    }

    /**
     * <p>[概 要] ユーザ識別の直近10のメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別の直近10のメニューアイテム
     */
    private BaseMenuItem getUserDistingCyokkin10() {
        if (userDistingCyokkin10 == null) {
            userDistingCyokkin10 = new BaseMenuItem();
            userDistingCyokkin10.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    userSelectedActionPerformed(selectedCyokkinUserData[9]);
                }
            });
        }
        return userDistingCyokkin10;
    }

    /**
     * <p>[概 要] ユーザ識別の「あ」メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別の「あ」メニューアイテム
     */
    private BaseMenuItem getUserDistingAgyoItem1() {
        if (userDistingAgyoItem1 == null) {
            userDistingAgyoItem1 = new BaseMenuItem();
            userDistingAgyoItem1.setText("あ");
            userDistingAgyoItem1.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //CWIII-2060 変更行
                    //selectUserDisting("あ,い,う,え,お");
                    selectUserDisting("あ,い,う,え,お,ぁ,ぃ,ぅ,ぇ,ぉ");
                }
            });
        }
        return userDistingAgyoItem1;
    }

    /**
     * <p>[概 要] ユーザ識別の「か」メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別の「か」メニューアイテム
     */
    private BaseMenuItem getUserDistingKagyoItem1() {
        if (userDistingKagyoItem1 == null) {
            userDistingKagyoItem1 = new BaseMenuItem();
            userDistingKagyoItem1.setText("か");
            userDistingKagyoItem1.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                  //CWIII-2060 変更行
                  //selectUserDisting("か,き,く,け,こ");
                  selectUserDisting("か,き,く,け,こ,が,ぎ,ぐ,げ,ご");
                }
            });
        }
        return userDistingKagyoItem1;
    }

    /**
     * <p>[概 要] ユーザ識別の「さ」メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別の「さ」メニューアイテム
     */
    private BaseMenuItem getUserDistingSagyoItem1() {
        if (userDistingSagyoItem1 == null) {
            userDistingSagyoItem1 = new BaseMenuItem();
            userDistingSagyoItem1.setText("さ");
            userDistingSagyoItem1.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                  //CWIII-2060 変更行
                  //selectUserDisting("さ,し,す,せ,そ");
                  selectUserDisting("さ,し,す,せ,そ,ざ,じ,ず,ぜ,ぞ");
                }
            });
        }
        return userDistingSagyoItem1;
    }

    /**
     * <p>[概 要] ユーザ識別の「た」メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別の「た」メニューアイテム
     */
    private BaseMenuItem getUserDistingTagyoItem1() {
        if (userDistingTagyoItem1 == null) {
            userDistingTagyoItem1 = new BaseMenuItem();
            userDistingTagyoItem1.setText("た");
            userDistingTagyoItem1.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                  //CWIII-2060 変更行
                  //selectUserDisting("た,ち,つ,て,と");
                  selectUserDisting("た,ち,つ,て,と,だ,ぢ,づ,で,ど");
                }
            });
        }
        return userDistingTagyoItem1;
    }

    /**
     * <p>[概 要] ユーザ識別の「な」メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別の「な」メニューアイテム
     */
    private BaseMenuItem getUserDistingNagyoItem1() {
        if (userDistingNagyoItem1 == null) {
            userDistingNagyoItem1 = new BaseMenuItem();
            userDistingNagyoItem1.setText("な");
            userDistingNagyoItem1.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                  selectUserDisting("な,に,ぬ,ね,の");
                }
            });
        }
        return userDistingNagyoItem1;
    }

    /**
     * <p>[概 要] ユーザ識別の「は」メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別の「は」メニューアイテム
     */
    private BaseMenuItem getUserDistingHagyoItem1() {
        if (userDistingHagyoItem1 == null) {
            userDistingHagyoItem1 = new BaseMenuItem();
            userDistingHagyoItem1.setText("は");
            userDistingHagyoItem1.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                  //CWIII-2060 変更行
                  //selectUserDisting("は,ひ,ふ,へ,ほ");
                  selectUserDisting("は,ひ,ふ,へ,ほ,ば,び,ぶ,べ,ぼ,ぱ,ぴ,ぷ,ぺ,ぽ");
                }
            });
        }
        return userDistingHagyoItem1;
    }

    /**
     * <p>[概 要] ユーザ識別の「ま」メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別の「ま」メニューアイテム
     */
    private BaseMenuItem getUserDistingMagyoItem1() {
        if (userDistingMagyoItem1 == null) {
            userDistingMagyoItem1 = new BaseMenuItem();
            userDistingMagyoItem1.setText("ま");
            userDistingMagyoItem1.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                  selectUserDisting("ま,み,む,め,も");
                }
            });
        }
        return userDistingMagyoItem1;
    }

    /**
     * <p>[概 要] ユーザ識別の「や」メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別の「や」メニューアイテム
     */
    private BaseMenuItem getUserDistingYagyoItem1() {
        if (userDistingYagyoItem1 == null) {
            userDistingYagyoItem1 = new BaseMenuItem();
            userDistingYagyoItem1.setText("や");
            userDistingYagyoItem1.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                  //CWIII-2060 変更行
                  //selectUserDisting("や,ゆ,よ");
                  selectUserDisting("や,ゆ,よ,ゃ,ゅ,ょ");
                }
            });
        }
        return userDistingYagyoItem1;
    }

    /**
     * <p>[概 要] ユーザ識別の「ら」メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別の「ら」メニューアイテム
     */
    private BaseMenuItem getUserDistingRagyoItem1() {
        if (userDistingRagyoItem1 == null) {
            userDistingRagyoItem1 = new BaseMenuItem();
            userDistingRagyoItem1.setText("ら");
            userDistingRagyoItem1.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                  selectUserDisting("ら,り,る,れ,ろ");
                }
            });
        }
        return userDistingRagyoItem1;
    }

    /**
     * <p>[概 要] ユーザ識別の「わ」メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別の「わ」メニューアイテム
     */
    private BaseMenuItem getUserDistingWagyoItem1() {
        if (userDistingWagyoItem1 == null) {
            userDistingWagyoItem1 = new BaseMenuItem();
            userDistingWagyoItem1.setText("わ");
            userDistingWagyoItem1.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                  selectUserDisting("わ,を,ん");
                }
            });
        }
        return userDistingWagyoItem1;
    }

    /**
     * <p>[概 要] ユーザ識別の「その他」メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ識別の「その他」メニューアイテム
     */
    private BaseMenuItem getUserDistingAlphabetItem() {
        if (userDistingAlphabetItem == null) {
            userDistingAlphabetItem = new BaseMenuItem();
            userDistingAlphabetItem.setText("その他");
            userDistingAlphabetItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                  selectUserDisting("その他");
                }
            });
        }
        return userDistingAlphabetItem;
    }

    /**
     * <p>[概 要] ユーザ識別直近ユーザのメニューアイテムを設定します。</p>
     * <p>[詳 細] 直近ユーザのマッチングをして存在しないものは削除します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザリスト取得フラグ
     */
    // CWK2-0084MA 修正開始
//    private boolean setCyokkinUser() {
    boolean setCyokkinUser() {
    // CWK2-0084MA 修正終了

        // 現在激甚発生中 or 東西OPC区分か判定する
        if (gekijinFlg || (Integer.parseInt(comInfo.getConnOpcKbn()) != OpsSbtCdConstants.EAST
                && Integer.parseInt(comInfo.getConnOpcKbn()) != OpsSbtCdConstants.WEST)) {
            if (MHH.isDebug()) {
                MHH.debug("全国ユーザ取得");
            }
            // 激甚発生中
            String[][] userListEast = ssof.getInformation(Integer.toString(OpsSbtCdConstants.EAST),
                    comInfo.getAccessTicket());
            String[][] userListWest = ssof.getInformation(Integer.toString(OpsSbtCdConstants.WEST),
                    comInfo.getAccessTicket());
            if (userListEast == null || userListEast == null) {
                // 認証API 情報取得エラー時
                userList = null;
            } else {
                // 認証API 情報取得成功
                String[][] userListAll = new String[userListEast.length + userListWest.length][3];
                System.arraycopy(userListEast, 0, userListAll, 0, userListEast.length);
                System.arraycopy(userListWest, 0, userListAll, userListEast.length, userListWest.length);
                userList = userListAll;
            }

        } else {
            // 激甚未発生中 or 東OPCか西OPC区分の場合
            // ユーザリストを取得する
            userList = ssof.getInformation(comInfo.getConnOpcKbn(), comInfo.getAccessTicket());
        }
        if (userList != null) {

            int cyokkinNumber = 0;
            boolean matchingCyokkin = false;
            // ユーザリストから選択頭文字と一致するユーザの抜き出し
            while ((cyokkinNumber < selectedCyokkinUserData.length)
                    && (selectedCyokkinUserData[cyokkinNumber][0] != null)) {
                // 選択文字数分繰り返し
                matchingCyokkin = false;
                for (int i = 0; i < userList.length; i++) {
                    if (userList[i][0].equals(selectedCyokkinUserData[cyokkinNumber][0].toString())) {
                        // ふりがなが空白でない場合一文字目を取得します。
                        matchingCyokkin = true;
                        break;
                    }
                }
                if (matchingCyokkin) {
                    // ユーザ一覧に存在した場合
                    cyokkinNumber++;
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("直近ユーザ: " + selectedCyokkinUserData[cyokkinNumber][1] + "が存在しませんでした。");
                    }
                    // ユーザ一覧に存在しなかった場合1つずつずらす。
                    for (int j = cyokkinNumber; j < selectedCyokkinUserData.length - 1; j++) {
                        selectedCyokkinUserData[j][0] = selectedCyokkinUserData[j + 1][0];
                        selectedCyokkinUserData[j][1] = selectedCyokkinUserData[j + 1][1];
                        selectedCyokkinUserData[j][2] = selectedCyokkinUserData[j + 1][2];
                    }
                    selectedCyokkinUserData[9][0] = null;
                }
            }
            // 直近の各メニューアイテムに表示文字列をセットします
            if (selectedCyokkinUserData[0][0] != null) {
                getUserDistingCyokkin1().setText(selectedCyokkinUserData[0][1]);
            }
            if (selectedCyokkinUserData[1][0] != null) {
                getUserDistingCyokkin2().setText(selectedCyokkinUserData[1][1]);
            }
            if (selectedCyokkinUserData[2][0] != null) {
                getUserDistingCyokkin3().setText(selectedCyokkinUserData[2][1]);
            }
            if (selectedCyokkinUserData[3][0] != null) {
                getUserDistingCyokkin4().setText(selectedCyokkinUserData[3][1]);
            }
            if (selectedCyokkinUserData[4][0] != null) {
                getUserDistingCyokkin5().setText(selectedCyokkinUserData[4][1]);
            }
            if (selectedCyokkinUserData[5][0] != null) {
                getUserDistingCyokkin6().setText(selectedCyokkinUserData[5][1]);
            }
            if (selectedCyokkinUserData[6][0] != null) {
                getUserDistingCyokkin7().setText(selectedCyokkinUserData[6][1]);
            }
            if (selectedCyokkinUserData[7][0] != null) {
                getUserDistingCyokkin8().setText(selectedCyokkinUserData[7][1]);
            }
            if (selectedCyokkinUserData[8][0] != null) {
                getUserDistingCyokkin9().setText(selectedCyokkinUserData[8][1]);
            }
            if (selectedCyokkinUserData[9][0] != null) {
                getUserDistingCyokkin10().setText(selectedCyokkinUserData[9][1]);
            }
            return true;
        } else {
            // CWK2-0084MA 削除開始
//            // 認証API 情報取得エラー
//            apiError();
            // CWK2-0084MA 削除終了
            return false;
        }
    }

    /**
     * <p>[概 要] ユーザ選択のダイアログを表示します。</p>
     * <p>[詳 細] 一覧からユーザを選択します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selectUserInitial ユーザ識別の頭文字
     */
    private void selectUserDisting(String selectUserInitial) {

        // ユーザ一覧テーブルにデータが1件以上存在するか
        // IV-V1-2-1 変更開始
        //if (getUserDistingTable(selectUserInitial).getNumRows() > 0) {
        if (getUserDistingTable(selectUserInitial).getBaseTableDataModel().getNumRows() > 0) {
        // IV-V1-2-1 変更終了

            // ユーザ識別ボタンを非活性化
            getUserDistingButton().setEnabled(false);
            // ダイアログ生成
            userDistingDialog = new UserDistingDialog(this);
            // テーブルを配置
            userDistingDialog.setUserListTable(getUserDistingTable(null));
            // CWK2-0027FC,CWK2-0039FC 追加開始
            // 画面の中央に移動
            userDistingDialog.setBounds(ClientUtil.getCenterRectangle(userDistingDialog.getWidth(),
                                                                      userDistingDialog.getHeight()));
            // CWK2-0027FC,CWK2-0039FC 追加終了
            // ダイアログ表示
            userDistingDialog.showDialog();

        } else {

            // CWK2-0084MA 追加行
            BaseDialog dialog = null;
            // ユーザー属性情報の取得に失敗した事を通知
            dialog = BaseDialog.createDialog(this,
                                             FUNCTION_NAME,
                                             null,
                                             DialogConstants.BUTTON_KIND_OK,
                                             DialogConstants.MESSAGE_KIND_WARNING,
                                             NO_SUCH_USER);
            // CWK2-0027FC,CWK2-0039FC 追加開始
            // 画面の中央に移動
            dialog.setBounds(ClientUtil.getCenterRectangle(dialog.getWidth(), dialog.getHeight()));
            // CWK2-0027FC,CWK2-0039FC 追加終了
            // ダイアログを表示
            dialog.showDialog();
        }
    }

    /**
     * <p>[概 要] ユーザ識別テーブルを返します。</p>
     * <p>[詳 細] 選択頭文字のテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selectUserInitial ユーザ識別の頭文字
     * @return ユーザ識別テーブル
     */
    private BaseTable getUserDistingTable(String selectUserInitial) {
        if (userDistingTable == null) {
            // IV-V1-2-1 削除開始
            //userDistingTable = new BaseTable();
            // IV-V1-2-1 削除終了
            // IV-V1-2-1 追加開始
            BaseTableDataModel model = new BaseTableDataModel();
            int[] columnWidth = {0, 250, 0};
            userDistingTable = new BaseTable(model, columnWidth);
            // IV-V1-2-1 追加終了
            // 位置とサイズを指定
            userDistingTable.setBounds(20, 30, 280, 210);
            // IV-V1-2-1 削除開始
            //userDistingTable.setSelectionPolicy(JCTableEnum.SELECT_SINGLE);
            // IV-V1-2-1 削除終了
            userDistingTable.addMouseListener(new MouseAdapter() {
                // マウスをリリース時に動作
                public void mouseReleased(MouseEvent mouseEvent) {
                    // 選択行が1以上の時 = 行が選択されているとき
                    // IV-V1-2-1 削除開始
                    //if (getUserDistingTable(null).getSelectedTableRowGroup().size() >= 1) {
                    // IV-V1-2-1 削除終了
                    // IV-V1-2-1 追加開始
                    int selectedRow = getUserDistingTable(null).getSelectedRow();
                    if (selectedRow >= 0) {
                    // IV-V1-2-1 追加終了
                        // 選択テーブルグループを文字列で取得
                        // IV-V1-2-1 削除開始
                        //String selectUserStr = getUserDistingTable(null)
                                               //.getSelectedTableRowGroup().get(0).toString();
                        // IV-V1-2-1 削除終了
                        // IV-V1-2-1 追加開始
                        IBaseTableRow row = getUserDistingTable(null).getTableRow(selectedRow);
                        String selectUserStr = row.toString();
                        // IV-V1-2-1 追加終了
                        // デバッグログ出力
                        if (MHH.isDebug()) {
                            MHH.debug(selectUserStr.substring(1, selectUserStr.length() - 2));
                        }

                        // 「[]」を取り除いて「,」で分割して渡す
                        userSelectedActionPerformed(
                                (selectUserStr.substring(1, selectUserStr.length() - 2)).split(","));

                        // CWK2-0084MA 削除開始
//                        // ユーザ選択ダイアログクローズ
//                        userDistingDialog.closeProcess();
                        // CWK2-0084MA 削除終了
                    }
                }
            });
        }
        if (selectUserInitial != null) {
            createUserDistingTableData(userDistingTable, selectUserInitial);
        }
        return userDistingTable;
    }

    /**
     * <p>[概 要] ユーザ情報をテーブルにセットします。</p>
     * <p>[詳 細] 選択頭文字のユーザのみを格納したテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userListTable ユーザ識別一覧テーブル
     * @param selectUserInitial ユーザ識別の頭文字
     */
    private void createUserDistingTableData(BaseTable userListTable, String selectUserInitial) {

        // 認証API 情報取得成功時
        if (userList != null) {
            // ふりがなリスト。
            final String hiraganaList = "あいうえおかきくけこさしすせそたちつてと"
                        + "なにぬねのはひふへほまみむめもやゆよらりるれろわをんがぎぐげご"
                        + "ざじずぜぞだぢづでどばびぶべぼぱぴぷぺぽぁぃぅぇぉゃゅょ";

            // ふりがなでないときのindexOfの戻り値
            final int notFurigana = -1;

            // 対象ユーザリストのふりがな1文字目を格納
            String listInitial = null;
            // IV-V1-2-1 削除開始
            //userListTable.setVertSBAttachment(JCTableEnum.SIZE_TO_CELLS);
            //userListTable.setSelectionPolicy(JCTableEnum.SELECT_SINGLE);
            //userListTable.setColumnHeader(null, new int[] {0, 250, 0});
            // IV-V1-2-1 削除終了
            // IV-V1-2-1 追加開始
            int[] columnWidth = {0, 250, 0};
            for (int i = 0; i < columnWidth.length; i++) {
              userListTable.getColumnModel().getColumn(i).setPreferredWidth(columnWidth[i]);
            }
            // IV-V1-2-1 追加終了

            // 1文字ずつに分割
            String[] userInitials = selectUserInitial.split(",");

            // ユーザリストから選択頭文字と一致するユーザの抜き出し
            for (int j = 0; j < userInitials.length; j++) {
                // ユーザリスト全件繰り返し
                for (int i = 0; i < userList.length; i++) {
                    // i番目のユーザが空白かチェック
                    if (userList[i][ARRAYNUM_FURIGANA].trim().length() != 0) {
                        // i番目のユーザがひらがなかチェック
                        if (hiraganaList.indexOf((userList[i][ARRAYNUM_FURIGANA].substring(0, 1))) != notFurigana) {
                            // ふりがながひらがな場合一文字目を取得します。
                            listInitial = userList[i][ARRAYNUM_FURIGANA].substring(0, 1);
                        } else {
                            // ひらがな以外
                            listInitial = "その他";
                        }
                    } else {
                        // ひらがな以外
                        listInitial = "その他";
                    }
                    if (userInitials[j].equals(listInitial)) {
                        // ユーザリストのふりがな1文字目と選択頭文字が同じとき
                        int k = 0;
                        // 追加するデータが空白か判定
                        if (userList[i][ARRAYNUM_FURIGANA].trim().length() != 0) {
                            // 現在のテーブル内で次のデータの方が前か調べる
                            // IV-V1-2-1 変更開始
                            //for (k = 0; k < userListTable.getNumRows(); k++) {
                            for (k = 0; k < userListTable.getBaseTableDataModel().getNumRows(); k++) {
                            // IV-V1-2-1 変更終了
                                // 空白かどうか判定
                                if (userListTable.getTableRowGroup(k).getTableRow(0).toString().
                                        split(",")[ARRAYNUM_FURIGANA].toString().trim().length() != 0) {
                                    if (userList[i][ARRAYNUM_FURIGANA].compareToIgnoreCase(
                                            userListTable.getTableRowGroup(k).getTableRow(0).
                                            toString().split(",")[ARRAYNUM_FURIGANA].toString()) < 0) {
                                        // データが前だったときループを抜ける
                                        break;
                                    }
                                } else {
                                    // 空白の場合は前に追加する
                                    break;
                                }
                            }
                        } else {
                            // 空白の場合はテーブルの最後に追加
                            // IV-V1-2-1 変更開始
                            //k = userListTable.getNumRows();
                            k = userListTable.getBaseTableDataModel().getNumRows();
                            // IV-V1-2-1 変更終了
                        }
                        BaseTableRowGroup userListTableRowGroup = new BaseTableRowGroup(1);
                        BaseTableRow userListTableRow = new BaseTableRow(3);
                        // テーブルにデータをセット。[0]ユーザID、[1]ユーザ名、[2]ふりがな
                        userListTableRow.setValueAt(userList[i][ARRAYNUM_ID], ARRAYNUM_ID);
                        userListTableRow.setValueAt(userList[i][ARRAYNUM_NAME], ARRAYNUM_NAME);
                        userListTableRow.setValueAt(userList[i][ARRAYNUM_FURIGANA], ARRAYNUM_FURIGANA);
                        userListTableRowGroup.addTableRow(userListTableRow);
                        // 検索件数kとテーブル件数が同じか判定
                        // IV-V1-2-1 変更開始
                        //if (k == userListTable.getNumRows()) {
                        if (k == userListTable.getBaseTableDataModel().getNumRows()) {
                        // IV-V1-2-1 変更終了
                            // 最後の行に追加
                            userListTable.addTableRowGroup(userListTableRowGroup);
                        } else {
                            // テーブルのk番目にデータを挿入
                            userListTable.insertTableRowGroup(userListTableRowGroup, k);
                        }
                    }
                }
            }
        } else {
            // 認証API 情報取得エラー
            apiError();
        }
    }

    /**
     * <p>[概 要] 認証API 情報取得エラー時に表示するダイアログです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void apiError() {
        // 認証API 情報取得エラー
        //ダイアログを生成
        // CWK2-0084MA 追加行
        BaseDialog dialog = null;
        dialog = BaseDialog.createDialog(this,
                FUNCTION_NAME,
                null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_WARNING,
                API_GETINFOMATION_ERROR);
        dialogType = "apiInfomation";
        // CWK2-0027FC,CWK2-0039FC 追加開始
        // 画面の中央に移動
        dialog.setBounds(ClientUtil.getCenterRectangle(dialog.getWidth(), dialog.getHeight()));
        // CWK2-0027FC,CWK2-0039FC 追加終了
        // ダイアログを表示
        dialog.showDialog();
        if (MHH.isDebug()) {
            MHH.debug(" 認証API 情報取得エラー  東西OPC区分:" + Integer.parseInt(comInfo.getConnOpcKbn()));
            MHH.debug(" 認証API 情報取得エラー  アクセスチケット:" + comInfo.getAccessTicket());
        }
        // エラーログ出力
        setErrorLog("LI01006");
    }

    /**
     * <p>[概 要] ユーザ選択時に呼び出されます</p>
     * <p>[詳 細] 選択したユーザのID,名称,ふりがなを取得してユーザ名テキストフィールドにセットします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selectUserStr 選択ユーザの情報の文字列
     */
    private void userSelectedActionPerformed(String[] selectUserStr) {
        // 選択した直近ユーザ情報を格納
        userId = selectUserStr[ARRAYNUM_ID];
        userName = selectUserStr[ARRAYNUM_NAME];
        if (selectUserStr.length <= ARRAYNUM_FURIGANA) {
            userFurigana = "";
        } else {
            userFurigana = selectUserStr[ARRAYNUM_FURIGANA];
        }
        // ユーザ識別ボタンのテキストフィールドに選択ユーザ名をセット
        getUserNameTextField().setText(userName);
        // CWK2-0084MA 修正開始
//        // 選択した直近ユーザの情報を格納します。
//        getUserProperty();
        // ユーザ選択ダイアログが表示中の場合
        if (userDistingDialog != null && userDistingDialog.isVisible()) {
            // ユーザ選択ダイアログを破棄
            userDistingDialog.closeDialog();
        }
        // 個人ユーザ設定処理を非同期で行う為のスレッド開始
        UserPersonalizationThread thread = new UserPersonalizationThread(this, userId, userFurigana);
        thread.start();
        // CWK2-0084MA 修正終了
    }

    /**
     * <p>[概 要] 個人ユーザ更新機能を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void updPersonalUser() {
        MenuIndicatorBO req = new MenuIndicatorBO();
        // 個人ユーザ読み仮名を設定
        req.setPersonalUserKm(userFurigana);
        // 送信元機能名
        req.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能ID
        req.setSenderFunctionName(FUNCTION_NAME);
        // 東西OPC識別CDを設定
        req.setOpcSbtCd(Integer.parseInt(comInfo.getConnOpcKbn()));

        // サーバアクセスを非同期で行なうためのスレッド
        PersonalUserEntryEventThread thrd = new PersonalUserEntryEventThread(this, req);
        thrd.start();
    }

    /**
     * <p>[概 要] 個人情報を初期状態に戻します</p>
     * <p>[詳 細] 初期状態に戻し、ユーザ識別のボタンを点滅させます。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void clearUserData() {

        userId = null;
        userName = null;
        userFurigana = null;

        // ユーザ名称,端末種別を初期状態に戻す
        getUserNameTextField().setText(comInfo.getUserName());
        getTermKindNameTextField().setText(comInfo.getTermKindName());
        // 個人ユーザIDを初期化
        comInfo.setPersonalUserId(comInfo.getUserId());
        // 個人氏名（漢字）を初期化
        comInfo.setPersonalUserName(null);
        // 個人氏名（ふりがな）を初期化
        comInfo.setPersonalFurigana(null);

        // 会社を初期化
        comInfo.setCompanyNm(beginCompanyName);
        // 部署を初期化
        comInfo.setBusyoNm(beginBusyoName);

        // ユーザ識別ボタンを点滅させる
        getUserDistingButton().setBlinkFlg(true);
    }

    /**
     * <p>[概 要] 選択されたユーザの属性情報を取得します。</p>
     * <p>[詳 細] 選択されたユーザ属性情報の端末共通情報への格納します。
     *            また、このユーザを直近ユーザとして設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0084MA 対応により削除。</p>
     */
//    private void getUserProperty() {
//        if (MHH.isDebug()) {
//            MHH.debug("端末共通情報 元：" + comInfo.toString());
//        }
//        final int userMax = 10;
//
//        // ユーザを選択したとき
//        if (userId != null) {
//            // 属性情報を取得
//            Map ssofMap = ssof.getAttribute(userId, comInfo.getAccessTicket());
//            // 属性情報を判定
//            if (ssofMap != null) {
//                // 個人ユーザIDを設定
//                comInfo.setPersonalUserId(userId);
//                // 個人氏名（漢字）を設定
//                comInfo.setPersonalUserName(userName);
//                // 個人氏名（ふりがな）を設定
//                comInfo.setPersonalFurigana(userFurigana);
//                // 会社を設定
//                comInfo.setCompanyNm((String) ssofMap.get(ClientUtil.ATTR_COMPANY_NM));
//                // 部署を設定
//                comInfo.setBusyoNm((String) ssofMap.get(ClientUtil.ATTR_BUSYO_NM));
//                if (MHH.isDebug()) {
//                    MHH.debug("端末共通情報 新：" + comInfo.toString());
//                }
//                int equalDataNum = userMax;
//                // 直近ユーザに選択したユーザが存在しているかチェック
//                for (int j = 0; j < selectedCyokkinUserData.length; j++) {
//                    if (userId.equals(selectedCyokkinUserData[j][0])) {
//                        // ユーザIDが同じの場合
//                        equalDataNum = j;
//                    }
//                }
//                // 直近ユーザに選択したユーザが存在しないとき
//                if (equalDataNum == userMax) {
//                    for (int i = (selectedCyokkinUserData.length - 1); i >= 1; i--) {
//                        // 直近ユーザーを１つずつずらす
//                        selectedCyokkinUserData[i][0] = selectedCyokkinUserData[i - 1][0];
//                        selectedCyokkinUserData[i][1] = selectedCyokkinUserData[i - 1][1];
//                        selectedCyokkinUserData[i][2] = selectedCyokkinUserData[i - 1][2];
//                    }
//                    // 今選択したユーザを最新直近ユーザに登録する
//                    selectedCyokkinUserData[0][0] = userId;
//                    selectedCyokkinUserData[0][1] = userName;
//                    selectedCyokkinUserData[0][2] = userFurigana;
//                } else {
//                    // 存在した場合は1番上に持ってくる
//                    for (int i = equalDataNum; i > 0; i--) {
//                        // 選択したユーザが格納されていた項番まで１つずつずらす
//                        selectedCyokkinUserData[i][0] = selectedCyokkinUserData[i - 1][0];
//                        selectedCyokkinUserData[i][1] = selectedCyokkinUserData[i - 1][1];
//                        selectedCyokkinUserData[i][2] = selectedCyokkinUserData[i - 1][2];
//                    }
//                    // 今選択したユーザを最新直近ユーザに登録する
//                    selectedCyokkinUserData[0][0] = userId;
//                    selectedCyokkinUserData[0][1] = userName;
//                    selectedCyokkinUserData[0][2] = userFurigana;
//                }
//
//                // ユーザー識別ボタンの点滅を停止
//                getUserDistingButton().stop();
//                // 選択されたユーザをDBに書き込みます。
//                updPersonalUser();
//
//            } else {
//                // ユーザー属性情報の取得に失敗した事を通知
//                //ダイアログを生成
//                dialog = BaseDialog.createDialog(this,
//                                                 FUNCTION_NAME,
//                                                 null,
//                                                 DialogConstants.BUTTON_KIND_OK,
//                                                 DialogConstants.MESSAGE_KIND_WARNING,
//                                                 API_ATTRIBUTE_ERROR);
//                dialogType = "apiAttribute";
//                // CWK2-0027FC,CWK2-0039FC 追加開始
//                // 画面の中央に移動
//                dialog.setBounds(ClientUtil.getCenterRectangle(dialog.getWidth(), dialog.getHeight()));
//                // CWK2-0027FC,CWK2-0039FC 追加終了
//                // ダイアログを表示
//                dialog.showDialog();
//                // 属性取得できないためユーザ名称をテキストフィールドに設定する
//                getUserNameTextField().setText(comInfo.getUserName());
//                if (MHH.isDebug()) {
//                    MHH.debug(" 認証API ユーザー属性取得エラー  ユーザID:" + comInfo.getUserId());
//                    MHH.debug(" 認証API ユーザー属性取得エラー  アクセスチケット:" + comInfo.getAccessTicket());
//                }
//                // エラーログ出力 ユーザID
//                setErrorLog("LI01007");
//            }
//        }
//    }

    /**
     * <p>[概 要] 個人ユーザを設定します。</p>
     * <p>[詳 細] 取得した属性情報を使用し、ユーザ情報を端末共通情報に設定します。
     *            また、ユーザ情報は直近ユーザとして設定されます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0084MA 対応により追加。</p>
     * @param newSsoMap 取得した属性情報
     */
    void userPersonalizationProcess(Map newSsoMap) {

        // 個人ユーザ ID を設定
        comInfo.setPersonalUserId(userId);
        // 個人氏名（漢字）を設定
        comInfo.setPersonalUserName(userName);
        // 個人氏名（ふりがな）を設定
        comInfo.setPersonalFurigana(userFurigana);
        // 会社を設定
        comInfo.setCompanyNm((String) newSsoMap.get(ClientUtil.ATTR_COMPANY_NM));
        // 部署を設定
        comInfo.setBusyoNm((String) newSsoMap.get(ClientUtil.ATTR_BUSYO_NM));

        int correspondingUserIdNumber = NullValueConstants.INT_NULL;

        for (int i = 0; i < selectedCyokkinUserData.length; i++) {

            // 選択されたユーザと直近ユーザが一致した場合
            if (userId.equals(selectedCyokkinUserData[i][0])) {

                correspondingUserIdNumber = i;
            }
        }

        // 直近ユーザ内に選択されたユーザが存在しない場合
        if (correspondingUserIdNumber < 0) {

            // 直近ユーザを一つずつずらす
            for (int i = (selectedCyokkinUserData.length - 1); i >= 1; i--) {

                // 一つ手前の直近ユーザを設定
                selectedCyokkinUserData[i][0] = selectedCyokkinUserData[i - 1][0];
                selectedCyokkinUserData[i][1] = selectedCyokkinUserData[i - 1][1];
                selectedCyokkinUserData[i][2] = selectedCyokkinUserData[i - 1][2];
            }

            // 直近ユーザの最上段に選択されたユーザを設定
            selectedCyokkinUserData[0][0] = userId;
            selectedCyokkinUserData[0][1] = userName;
            selectedCyokkinUserData[0][2] = userFurigana;
        // 上記以外の場合(直近ユーザ内に選択されたユーザが存在した場合)
        } else {

            // 一致したユーザが格納されていた項番まで一つずつずらす
            for (int i = correspondingUserIdNumber; i > 0; i--) {

                // 一つ手前の直近ユーザを設定
                selectedCyokkinUserData[i][0] = selectedCyokkinUserData[i - 1][0];
                selectedCyokkinUserData[i][1] = selectedCyokkinUserData[i - 1][1];
                selectedCyokkinUserData[i][2] = selectedCyokkinUserData[i - 1][2];
            }
            // 直近ユーザの最上段に選択されたユーザを設定
            selectedCyokkinUserData[0][0] = userId;
            selectedCyokkinUserData[0][1] = userName;
            selectedCyokkinUserData[0][2] = userFurigana;
        }

        try {

            // AWTイベントディスパッチスレッドで非同期的に実行
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    // ユーザー識別ボタンの点滅を停止
                    getUserDistingButton().stop();
                }
            });
        } catch (InterruptedException e) {

            // 対応する必要はありません
        } catch (InvocationTargetException e) {

            // 対応する必要はありません
        }
    }

    /**
     * <p>[概 要] 地図情報画面を表示します。</p>
     * <p>[詳 細] メニューの地図情報を押下すると呼び出されます。</p>
     * <p>[履 歴] 2012/06/18 II-V1-5-7 削除
     * <p>[備 考] 特にありません。</p>
     */
    //private void mapBtnActionPerformed() {
    //
    //    MapSysUtil.mapSystemDisp("");
    //}

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] ERRログを出します。</p>
     * <p>[備 考] 処理にエラーが起きた時間を出します。</p>
     * @param errId エラーログに出力するID
     */
    private void setErrorLog(String errId) {
        // ログ出力
        setErrorLog(errId, null, null);
    }

    // CWK2-0027FC,CWK2-0039FC 削除開始
//    /**
//     * <p>[概 要] エラーログを出力します。</p>
//     * <p>[詳 細] ERRログを出します。</p>
//     * <p>[備 考] 処理にエラーが起きた時間を出します。</p>
//     * @param errId エラーログに出力するID
//     * @param retcode メッセージ埋め込み文字列
//     */
//    private void setErrorLog(String errId, String[] retcode) {
//        setErrorLog(errId, null, retcode);
//    }
    // CWK2-0027FC,CWK2-0039FC 削除終了

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] ERRログを出します。</p>
     * <p>[備 考] 処理にエラーが起きた時間を出します。</p>
     * @param errId エラーログに出力するID
     * @param ex 例外
     */
    private void setErrorLog(String errId, Exception ex) {
        setErrorLog(errId, ex, null);
    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] ERRログを出します。</p>
     * <p>[備 考] 処理にエラーが起きた時間を出します。</p>
     * @param errId エラーログに出力するID
     * @param ex 例外
     * @param retcode メッセージ埋め込み文字列
     */
    private void setErrorLog(String errId, Exception ex, String[] retcode) {
        // ログ出力ヘルパーオブジェクト
        ErrorLogHelper logHelper = new ErrorLogHelper();

        // 必須出力部
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((comInfo).getUserId());
        logHelper.setMessageId(errId);

        // 埋め込み文字列
        if (retcode != null) {
            logHelper.setMessageValues(retcode);
        }

        // エラー出力原因例外
        if (ex != null) {
            logHelper.setException(ex);
        }

        // ログ出力
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 処理にエラーが起きた時間を出します。</p>
     * @param errId エラーメッセージID
     * @param e 例外
     */
    private void writeFatalErrorLog(String errId, Exception e) {
        // システム異常ログを出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((comInfo).getUserId());
        logHelper.setMessageId(errId);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 遠隔制御用アラーム音を鳴らします。</p>
     * <p>[詳 細] VBのメソッドをコールし内部音を鳴らします。</p>
     * <p>[備 考] 呼び出し元にて、停止イベントが先に発生する可能性を排除してください。
     *            ダイアログ表示を当処理の後に呼び出すことで防止できます。</p>
     */
    private void startMacsAlarm() {
        // CWK2-0084MA 修正開始
        //// 実行プログラムID
        //final String programId = "VBControl.clsRmtControl";
        //// 実行メソッド名
        //final String methodName = "fncRmtControl_Main";
        //// VB実行戻り値定数
        //final String timerMode = "3";
        //
        //try {
        //    if (MHH.isDebug()) {
        //        MHH.debug("遠隔制御用アラーム鳴動を開始");
        //    }
        //    String[] retcode = jp.co.ntt_f.ops.client.support.common.ComJacob.call(
        //            programId, methodName, null);
        //    // アラーム再生中フラグを変更
        //    macsAlarmSound = true;
        //    if (retcode[0].equals(timerMode)) {
        //        // 定間隔鳴動モードの場合
        //        setMacsAlarmStopSchedule();
        //    }
        //} catch (Exception ex) {
        //    setErrorLog("LI01002", ex);
        //}

        // VBコントロール負荷低減のため、２重起動チェックを行なう。
        if (sysErrorControlFlg) {
            // 処理中であれば、鳴動処理はキャンセルする。
            if (MHH.isDebug()) {
                MHH.debug("別スレッドにてシステムエラー鳴動処理中なので、処理キャンセルします。");
            }
            // 処理はキャンセルするが、追い越しはしない。
            // （先にダイアログが表示され、停止イベントの追い越しが発生するため）
            synchronized (sysErrorMutex) {
                return;
            }
        } else {
            // 処理中に設定
            sysErrorControlFlg = true;
        }

        // 実行プログラムID
        final String programId = "RmtControl.clsRmtControl";
        // 実行メソッド名
        final String methodName = "fncRmtControl_Main";

        synchronized (sysErrorMutex) {
            try {
                if (!sysErrorControlFlg) {
                    if (MHH.isDebug()) {
                        MHH.debug("別スレッドにてシステムエラー鳴動されたので、処理キャンセルします。");
                    }
                    return;
                }

                if (MHH.isDebug()) {
                    MHH.debug("システムエラー鳴動を開始");
                }

                // 一定間隔停止はVBコントロールするため戻り値判定は不要です。
                jp.co.ntt_f.ops.client.support.common.ComJacob.call(
                        programId, methodName, null);
                // アラーム再生中フラグを変更
                macsAlarmSound = true;

            } catch (Exception ex) {
                setErrorLog("LI01005", ex);
            } finally {
                // 処理の最後に必ず２重起動フラグをOFFにする。
                sysErrorControlFlg = false;
            }
        }
        // CWK2-0084MA 修正終了
    }

    /**
     * <p>[概 要] 遠隔制御用アラーム音を停止します。</p>
     * <p>[詳 細] VBのメソッドをコールし内部音を停止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void stopMacsAlarm() {
        // CWK2-0084MA 修正開始
        //// 実行プログラムID
        //final String rmtStopProgramId = "VBControl.clsRmtStopControl";
        //// 実行メソッド名
        //final String rmtStopMethodName = "fncRmtStopControl_Main";
        //
        //try {
        //    if (MHH.isDebug()) {
        //        MHH.debug("遠隔制御用アラーム鳴動を停止");
        //    }
        //    jp.co.ntt_f.ops.client.support.common.ComJacob.call(
        //            rmtStopProgramId, rmtStopMethodName, null);
        //    // アラーム再生中フラグを変更
        //    macsAlarmSound = false;
        //} catch (Exception ex) {
        //    // ログ出力
        //    setErrorLog("LI01002", ex);
        //}
        // VBコントロール負荷低減のため、２重起動チェックを行なう。
        if (sysErrorStopControlFlg) {
            // 処理中であれば、停止処理はキャンセルする。
            if (MHH.isDebug()) {
                MHH.debug("別スレッドにてシステムエラー停止処理中なので、処理キャンセルします。");
            }
            // 停止処理はすぐにキャンセルして処理続行
            return;
        } else {
            // 処理中に設定
            sysErrorStopControlFlg = true;
        }

        // 実行プログラムID
        final String rmtStopProgramId = "RmtControl.clsRmtStopControl";
        // 実行メソッド名
        final String rmtStopMethodName = "fncRmtStopControl_Main";

        synchronized (sysErrorMutex) {
            try {
                if (!sysErrorStopControlFlg) {
                    if (MHH.isDebug()) {
                        MHH.debug("別スレッドにてシステムエラー停止されたので、処理キャンセルします。");
                    }
                    return;
                }

                if (MHH.isDebug()) {
                    MHH.debug("システムエラー鳴動を停止");
                }

                jp.co.ntt_f.ops.client.support.common.ComJacob.call(
                        rmtStopProgramId, rmtStopMethodName, null);

                // アラーム再生中フラグを変更
                macsAlarmSound = false;

            } catch (Exception ex) {
                // ログ出力
                setErrorLog("LI01002", ex);
            } finally {
                // 処理の最後に必ず２重起動フラグをOFFにする。
                sysErrorStopControlFlg = false;
            }
        }
        // CWK2-0084MA 修正終了
    }

// CWK2-0084MA 削除開始
//    /**
//     * <p>[概 要] タイマーを設定し、遠隔制御用アラーム音を停止します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     */
//    private void setMacsAlarmStopSchedule() {
//        try {
//            /*
//             * アラーム鳴動時間を決定
//             */
//            // セクション名："BUZZERTIME" キー名："BUZZERTIME"
//            final String[] timerGetParam = {"BUZZERTIME", "BUZZERTIME"};
//            // プログラムID
//            final String timerGetProgramId = "VBControl.clsIniFileControl";
//            // メソッド名
//            final String timerGetMethodName = "fncGetIni_Main";
//
//            String[] getAlarmDelayStr = jp.co.ntt_f.ops.client.support.common.ComJacob.call(
//                                            timerGetProgramId, timerGetMethodName, timerGetParam);
//            // 再生時間を数値化
//            long alarmDelay = Integer.parseInt(getAlarmDelayStr[0]) * 1000;
//
//            /*
//             * アラーム停止タスクをスケジュール
//             */
//            if (MHH.isDebug()) {
//                MHH.debug(alarmDelay + "ミリ秒後に遠隔制御用アラーム音の停止命令を出します。");
//            }
//            getMacsManageTimer().schedule(new TimerTask() {
//                public void run() {
//                    // アラーム停止命令
//                    stopMacsAlarm();
//                }
//            }, alarmDelay);
//
//        } catch (NumberFormatException e) {
//            if (MHH.isDebug()) {
//                MHH.debug("タイマー値の数値変換に失敗しました。iniファイルの[BUZZERTIME]を確認してください。");
//            }
//
//        } catch (Exception ex) {
//            // ログ出力
//            setErrorLog("LI01005", ex);
//        }
//    }
//  CWK2-0084MA 削除終了

//  CWK2-0084MA 削除開始
//    /**
//     * <p>[概 要] 遠隔制御アラーム管理用タイマーです。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 現在のタイマー
//     */
//    private Timer getMacsManageTimer() {
//
//        if (macsManageTimer == null) {
//            macsManageTimer = new Timer();
//        } else {
//            macsManageTimer.cancel();
//            macsManageTimer = null;
//            macsManageTimer = new Timer();
//        }
//        return macsManageTimer;
//    }
//  CWK2-0084MA 削除終了

    /**
     * <p>[概 要] パトランプ・ブザーボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] パトランプ・ブザーを停止させます。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void stopBuzzerBtnActionPerformed() {
        //パトランプ・ブザー停止処理

        if (runningFlg) {
            if (MHH.isDebug()) {
                MHH.debug("イベント通知によるタスクが実行中のため、ランプ・ブザーの停止処理を中断します。");
            }
            return;
        }

        // CWK2-0135PT2 修正開始
//        // iniファイル情報処理のプログラムID
//        final String vbPatliteStopID = "VBControl.clsF11Control";
//
//        /*
//         * iniファイル情報取得処理のメソッド名
//         * Public Function fncPatliteStop_Main() As Boolean
//         */
//        final String vbPatliteStopMethod = "fncPatliteStop_Main";
//
//        // 渡すパラメータにnullを設定
//        String[] param = null;
//
//        try {
//            String[] retcode = jp.co.ntt_f.ops.client.support.common.ComJacob.call(
//                    vbPatliteStopID, vbPatliteStopMethod, param);
//            if (MHH.isDebug()) {
//                MHH.debug(" ブザー停止処理実行結果 = " + retcode[0].toString());
//            }
//        } catch (Exception ex) {
//            setErrorLog("LI01002", ex);
//        }
        // ランプ・ブザーの停止処理を非同期で行う為のスレッド開始
        BuzzerStopProcessingThread thread = new BuzzerStopProcessingThread(this);
        thread.start();
        // CWK2-0135PT2 修正終了
    }

    /**
     * <p>[概 要] ログアウトボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] ログアウトダイアログを表示します。
     * このメソッドはダイアログ多重起動を抑止する実装が含まれます。
     * これにより、ログアウト処理が実行不可能と判断された場合、メソッドは何もせずに終了します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void logoutBtnActionPerformed() {
        // ログアウト処理実行可能状態の判定
        if (MHH.isDebug()) {
            MHH.debug("ログアウト確認ダイアログ表示");
        }

        // CWK2-0084MA 追加行
        BaseDialog dialog = null;
        dialogType = "logoutConfirm";
        dialog = BaseDialog.createDialog(this,
                                         FUNCTION_NAME,
                                         null,
                                         DialogConstants.BUTTON_KIND_YESNO,
                                         DialogConstants.MESSAGE_KIND_QUESTION,
                                         "CI01002");
        // CWK2-0027FC,CWK2-0039FC 追加開始
        // 画面の中央に移動
        dialog.setBounds(ClientUtil.getCenterRectangle(dialog.getWidth(), dialog.getHeight()));
        // CWK2-0027FC,CWK2-0039FC 追加終了
        // ダイアログを表示
        dialog.showDialog();
    }

    /**
     * <p>[概 要] ログアウト処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void logoutProcess() {
        if (MHH.isDebug()) {
            MHH.debug(" ログアウト処理を行ないます ");
        }

        // タイマー処理停止
        synchronizer.stopBlinking();

//CWK2-0007FC2 修正開始
//        int logoutState = ssof.logout(comInfo.getAccessTicket());
//        dialogType = "logout";
//        if (logoutState == SSOConst.SSO_MSG_GENERAL_SUCCESS) {
//            if (MHH.isDebug()) {
//                MHH.debug(" ログアウト成功  return:" + logoutState);
//            }
//            // ログアウトした結果が正常の場合
//            exitSystem();
//
//        } else if (logoutState == SSOConst.SSO_MSG_GENERAL_NOT_INITIALIZED) {
//            // 認証APIが未初期化の場合
//            // ダイアログを生成
//            dialog = BaseDialog.createDialog(this,
//                                             FUNCTION_NAME,
//                                             null,
//                                             DialogConstants.BUTTON_KIND_OK,
//                                             DialogConstants.MESSAGE_KIND_WARNING,
//                                             INITIALIZED_ERROR);
//            // CWK2-0027FC,CWK2-0039FC 追加開始
//            // 画面の中央に移動
//            dialog.setBounds(ClientUtil.getCenterRectangle(dialog.getWidth(), dialog.getHeight()));
//            // CWK2-0027FC,CWK2-0039FC 追加終了
//            // ダイアログを表示
//            dialog.showDialog();
//            if (MHH.isDebug()) {
//                MHH.debug(" ログアウト失敗  return:" + logoutState);
//            }
//            // エラーログ出力 ログアウトAPI戻り値
//            setErrorLog("LI01001");
//        } else if (logoutState == SSOConst.SSO_MSG_GENERAL_UNEXPECTED_ERROR) {
//            // 予期しないエラーが発生した場合
//            // ダイアログを生成
//            dialog = BaseDialog.createDialog(this,
//                                             FUNCTION_NAME,
//                                             null,
//                                             DialogConstants.BUTTON_KIND_OK,
//                                             DialogConstants.MESSAGE_KIND_WARNING,
//                                             UNEXPECTED_ERROR);
//            // CWK2-0027FC,CWK2-0039FC 追加開始
//            // 画面の中央に移動
//            dialog.setBounds(ClientUtil.getCenterRectangle(dialog.getWidth(), dialog.getHeight()));
//            // CWK2-0027FC,CWK2-0039FC 追加終了
//            // ダイアログを表示
//            dialog.showDialog();
//            if (MHH.isDebug()) {
//                MHH.debug(" ログアウト失敗  return:" + logoutState);
//            }
//            // エラーログ出力 ログアウトAPI戻り値
//            setErrorLog("LI01001");
//        } else if (logoutState == SSOConst.SSO_MSG_GENERAL_NULL_ACCESS_TICKET) {
//            // アクセスチケット未設定の場合
//            // ダイアログを生成
//            dialog = BaseDialog.createDialog(this,
//                                             FUNCTION_NAME,
//                                             null,
//                                             DialogConstants.BUTTON_KIND_OK,
//                                             DialogConstants.MESSAGE_KIND_WARNING,
//                                             NULL_ACCESS_TICKET_ERROR);
//            // CWK2-0027FC,CWK2-0039FC 追加開始
//            // 画面の中央に移動
//            dialog.setBounds(ClientUtil.getCenterRectangle(dialog.getWidth(), dialog.getHeight()));
//            // CWK2-0027FC,CWK2-0039FC 追加終了
//            // ダイアログを表示
//            dialog.showDialog();
//            if (MHH.isDebug()) {
//                MHH.debug(" ログアウト失敗  return:" + logoutState);
//            }
//            // エラーログ出力 ログアウトAPI戻り値
//            setErrorLog("LI01001");
//        } else if (logoutState == SSOConst.SSO_MSG_GENERAL_BAD_ACCESS_TICKET) {
//            // アクセスチケットが不正の場合
//            // ダイアログを生成
//            dialog = BaseDialog.createDialog(this,
//                                             FUNCTION_NAME,
//                                             null,
//                                             DialogConstants.BUTTON_KIND_OK,
//                                             DialogConstants.MESSAGE_KIND_WARNING,
//                                             BAD_ACCESS_TICKET_ERROR);
//            // CWK2-0027FC,CWK2-0039FC 追加開始
//            // 画面の中央に移動
//            dialog.setBounds(ClientUtil.getCenterRectangle(dialog.getWidth(), dialog.getHeight()));
//            // CWK2-0027FC,CWK2-0039FC 追加終了
//            // ダイアログを表示
//            dialog.showDialog();
//            if (MHH.isDebug()) {
//                MHH.debug(" ログアウト失敗  return:" + logoutState);
//            }
//            // エラーログ出力 ログアウトAPI戻り値
//            setErrorLog("LI01001");
//        } else if (logoutState == SSOConst.SSO_MSG_GENERAL_ERROR) {
//            // ログアウトが失敗した場合
//            // ダイアログを生成
//            dialog = BaseDialog.createDialog(this,
//                                             FUNCTION_NAME,
//                                             null,
//                                             DialogConstants.BUTTON_KIND_OK,
//                                             DialogConstants.MESSAGE_KIND_WARNING,
//                                             LOGOUT_ERROR);
//            // CWK2-0027FC,CWK2-0039FC 追加開始
//            // 画面の中央に移動
//            dialog.setBounds(ClientUtil.getCenterRectangle(dialog.getWidth(), dialog.getHeight()));
//            // CWK2-0027FC,CWK2-0039FC 追加終了
//            // ダイアログを表示
//            dialog.showDialog();
//            if (MHH.isDebug()) {
//                MHH.debug(" ログアウト失敗  return:" + logoutState);
//            }
//            // エラーログ出力 ログアウトAPI戻り値
//            setErrorLog("LI01001");
//        } else {
//            // ダイアログを生成
//            dialog = BaseDialog.createDialog(this,
//                                             FUNCTION_NAME,
//                                             null,
//                                             DialogConstants.BUTTON_KIND_OK,
//                                             DialogConstants.MESSAGE_KIND_WARNING,
//                                             LOGOUT_ERROR);
//            // CWK2-0027FC,CWK2-0039FC 追加開始
//            // 画面の中央に移動
//            dialog.setBounds(ClientUtil.getCenterRectangle(dialog.getWidth(), dialog.getHeight()));
//            // CWK2-0027FC,CWK2-0039FC 追加終了
//            // ダイアログを表示
//            dialog.showDialog();
//            if (MHH.isDebug()) {
//                MHH.debug(" ログアウト失敗  return:" + logoutState);
//            }
//            // エラーログ出力
//            setErrorLog("LI01001");
//        }
        // SSOの結果に関わらずシステムは終了させる。ダイアログは表示させない。
        ssof.logout(comInfo.getAccessTicket());
        exitSystem();
//      CWK2-0007FC2 修正終了
    }

    /**
     * <p>[概 要] パスの接続状態を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param eventKbn イベント発生契機
     * @param changedOpcKbn 状態変化が起こったパスの区分
     */
    private void chkPathState(int eventKbn, int changedOpcKbn) {
        // 通信クライアントオブジェクト
        CommunicationClient comClient = CommunicationClient.getInstance();
        // CWK2-0259 PT 追加行
        // 初期ロードフラグ取得用オブジェクト
        MenuIndicatorUtil menuUtil = MenuIndicatorUtil.getInstance();

        /*
         * 接続状態保持領域を初期化します。
         */
        // このメソッドの呼び出し契機となるイベントを判定
        switch(eventKbn) {
        case CALLED_INITIALIZE:
            // 初期表示の場合

            // 接続状態
            westPathState = PATH_NONDISP;
            eastPathState = PATH_NONDISP;

            // CWK2-0259 PT 修正開始
            // 初期ロード中フラグ
            //westInitialLoadFlg = false;
            //eastInitialLoadFlg = false;
            menuUtil.setWestInitialLoadFlg(false);
            menuUtil.setEastInitialLoadFlg(false);
            // CWK2-0259 PT 修正終了

            // 激甚区分
            westGekijinSbt = GEKIJIN_NORMAL;
            eastGekijinSbt = GEKIJIN_NORMAL;

            if (changedOpcKbn == OPC_KBN_WEST) {
                // 西OPCの場合

                /*
                 * パス接続状態の設定
                 */
                // 西OPCの接続状態を判定
                westPathState = comClient.isConnected(OpsSbtCdConstants.WEST)
                                ? PATH_CONNECT : PATH_DISCONNECT;

                /*
                 * 激甚判定
                 */
                // 西OPC激甚状態の判断
                if (comInfo.getWestOpcSvreFlag() == GekijinFlgConstants.RETURN_RECEIPT) {
                    // 切戻し引き取り中の場合、激甚状態を激甚切戻しに設定
                    westGekijinSbt = GEKIJIN_RETURN;
                }

                // 監視状態インジケータ表示処理
                chgMonitoringState();

            } else if (changedOpcKbn == OPC_KBN_EAST) {
                // 東OPCの場合

                /*
                 * パス接続状態の設定
                 */
                // 東OPCの接続状態の判定
                eastPathState = comClient.isConnected(OpsSbtCdConstants.EAST)
                                ? PATH_CONNECT : PATH_DISCONNECT;

                /*
                 * 激甚判定
                 */
                // 東OPCの激甚状態の判断
                if (comInfo.getEastOpcSvreFlag() == GekijinFlgConstants.RETURN_RECEIPT) {
                    // 切戻し引き取り中の場合、激甚状態を激甚切戻しに設定
                    eastGekijinSbt = GEKIJIN_RETURN;
                }

                // 監視状態インジケータ表示処理
                chgMonitoringState();
            } else if (changedOpcKbn == OPC_KBN_ALL) {
                // 全国の場合

                /*
                 * パス接続状態の設定
                 */
                // 西OPCの接続状態を判定
                westPathState = comClient.isConnected(OpsSbtCdConstants.WEST)
                                ? PATH_CONNECT : PATH_DISCONNECT;

                // 東OPCの接続状態の判定
                eastPathState = comClient.isConnected(OpsSbtCdConstants.EAST)
                                ? PATH_CONNECT : PATH_DISCONNECT;

                /*
                 * 激甚判定
                 */
                // 東西の激甚判断
                setAllAreaGekijinState();

                // 監視状態インジケータ表示処理
                chgMonitoringState();
            }
            break;
        case CALLED_LOAD_START:
            // 初期ロード開始の場合

            /*
             * パス接続状態の設定
             */
            if (changedOpcKbn == OPC_KBN_WEST) {
                // 西初期ロード開始フラグをON
                // CWK2-0259 PT 修正行
                //westInitialLoadFlg = true;
                menuUtil.setWestInitialLoadFlg(true);
                westPathState = PATH_LOAD;

            } else if (changedOpcKbn == OPC_KBN_EAST) {
                // 東初期ロード開始フラグをON
                // CWK2-0259 PT 修正行
                //eastInitialLoadFlg = true;
                menuUtil.setEastInitialLoadFlg(true);
                eastPathState = PATH_LOAD;
            }
            // 監視状態インジケータ表示処理
            chgMonitoringState();
            break;

        case CALLED_LOAD_END:
            // 初期ロード終了の場合

            /*
             * パス接続状態の設定
             */
            if (changedOpcKbn == OPC_KBN_WEST) {
                // 西初期ロード開始フラグをOFF
                // CWK2-0259 PT 修正行
                //westInitialLoadFlg = false;
                menuUtil.setWestInitialLoadFlg(false);
                westPathState = PATH_CONNECT;

            } else if (changedOpcKbn == OPC_KBN_EAST) {
                // 東初期ロード開始フラグをOFF
                // CWK2-0259 PT 修正行
                //eastInitialLoadFlg = false;
                menuUtil.setEastInitialLoadFlg(false);
                eastPathState = PATH_CONNECT;
            }
            // 監視状態インジケータ表示処理
            chgMonitoringState();
            break;

        case CALLED_CONNECT:
            // 常駐パス再接続の場合

            // 激甚区分
            westGekijinSbt = GEKIJIN_NORMAL;
            eastGekijinSbt = GEKIJIN_NORMAL;

            /*
             * パス接続状態の設定
             */
            if (changedOpcKbn == OPC_KBN_WEST) {
                // 西が初期ロード中なら、接続状態は初期ロード中、そうでないなら接続中にする
                // CWK2-0259 PT 修正行
                //westPathState = westInitialLoadFlg ? PATH_LOAD : PATH_CONNECT;
                westPathState = menuUtil.getWestInitialLoadFlg() ? PATH_LOAD : PATH_CONNECT;
            } else if (changedOpcKbn == OPC_KBN_EAST) {
                // 東が初期ロード中なら、接続状態は初期ロード中、そうでないなら接続中にする
                // CWK2-0259 PT 修正行
                //eastPathState = eastInitialLoadFlg ? PATH_LOAD : PATH_CONNECT;
                eastPathState = menuUtil.getEastInitialLoadFlg() ? PATH_LOAD : PATH_CONNECT;
            }

            /*
             * 激甚判定
             */
            // CWK2-0226PT 修正行
//            if (changedOpcKbn == OPC_KBN_WEST) {
            if (changedOpcKbn == OPC_KBN_WEST
                && !isAllPathConnect()) {
                if (comInfo.getWestOpcSvreFlag() == GekijinFlgConstants.RETURN_RECEIPT) {
                    // 西OPCパスの激甚フラグ = 5 （切戻し：引き取り中）　の場合
                    westGekijinSbt = GEKIJIN_RETURN;
                }

            // CWK2-0226PT 修正行
//            } else if (changedOpcKbn == OPC_KBN_EAST) {
            } else if (changedOpcKbn == OPC_KBN_EAST
                    && !isAllPathConnect()) {
                // 東OPCパスの激甚フラグ = 5 （切戻し：引き取り中）　の場合
                if (comInfo.getEastOpcSvreFlag() == GekijinFlgConstants.RETURN_RECEIPT) {
                    // 東OPCパスの激甚フラグ = 5 （切戻し：引き取り中）　の場合
                    eastGekijinSbt = GEKIJIN_RETURN;
                }
            // CWK2-0226PT 修正行
//            } else if (changedOpcKbn == OPC_KBN_ALL) {
            } else if (isAllPathConnect()) {
                // 東西の激甚判断
                setAllAreaGekijinState();
            }
            // 監視状態インジケータ表示処理
            chgMonitoringState();
            break;

        case CALLED_DISCONNECT:
            // 常駐パス切断の場合
            /*
             * パス接続状態の設定
             */
            if (changedOpcKbn == OPC_KBN_WEST) {
                // 西OPCの場合
                westPathState = PATH_DISCONNECT;
            } else if (changedOpcKbn == OPC_KBN_EAST) {
                // 東OPCの場合
                eastPathState = PATH_DISCONNECT;
            }

            /*
             * 激甚判定
             */
            // CWK2-0226PT 修正行
//            if (changedOpcKbn == OPC_KBN_WEST) {
            if (changedOpcKbn == OPC_KBN_WEST
                && !isAllPathConnect()) {
                // 西OPCの場合
                westGekijinSbt = GEKIJIN_NORMAL;

            // CWK2-0226PT 修正行
//            } else if (changedOpcKbn == OPC_KBN_EAST) {
            } else if (changedOpcKbn == OPC_KBN_EAST
                        && !isAllPathConnect()) {
                // 東OPCの場合
                eastGekijinSbt = GEKIJIN_NORMAL;

            // CWK2-0226PT 修正行
//            } else if (changedOpcKbn == OPC_KBN_ALL) {
            } else if (isAllPathConnect()) {
                // 東西の激甚判断
                setAllAreaGekijinState();
            }

            // 監視状態インジケータ表示処理
            chgMonitoringState();

            break;
        case CALLED_GEKIJIN:
            // 激甚通知の場合

            // 激甚区分
            westGekijinSbt = GEKIJIN_NORMAL;
            eastGekijinSbt = GEKIJIN_NORMAL;

            /*
             * 激甚判定
             */
            if (changedOpcKbn == OPC_KBN_WEST) {
                if (comInfo.getWestOpcSvreFlag() == GekijinFlgConstants.RETURN_RECEIPT) {
                    // 西OPCパスの激甚フラグ = 5 （切戻し：引き取り中）　の場合
                    westGekijinSbt = GEKIJIN_RETURN;
                }

            // 東OPCパスの激甚フラグ = 5 （切戻し：引き取り中）　の場合
            } else if (changedOpcKbn == OPC_KBN_EAST) {
                if (comInfo.getEastOpcSvreFlag() == GekijinFlgConstants.RETURN_RECEIPT) {
                    // 東OPCパスの激甚フラグ = 5 （切戻し：引き取り中）　の場合
                    eastGekijinSbt = GEKIJIN_RETURN;
                }

            } else if (changedOpcKbn == OPC_KBN_ALL) {
                // 東西の激甚判断
                setAllAreaGekijinState();
            }

            // 監視状態インジケータ表示処理
            chgMonitoringState();
            break;
        default:
        }
    }

    /**
     * <p>[概 要] 全国監視端末における、東西の激甚状態を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setAllAreaGekijinState() {

        // 通信クライアントオブジェクト
        CommunicationClient comClient = CommunicationClient.getInstance();

        if (comClient.isConnected(OpsSbtCdConstants.WEST)) {
            if (comInfo.getWestOpcSvreFlag() == GekijinFlgConstants.SEVERE_OPERATION) {
                // 西OPC激甚運用中の場合
                eastPathState = PATH_NONDISP;

            } else if (comInfo.getWestOpcSvreFlag() == GekijinFlgConstants.CHANGE_RECEIPT
                    && eastPathState == PATH_DISCONNECT) {
                // 西OPC激甚切替引取り中、東接続状態が未接続の場合
                eastGekijinSbt = GEKIJIN_CHANGE;

            } else if (comInfo.getWestOpcSvreFlag() == GekijinFlgConstants.RETURN_DELIVERY
                    && eastPathState == PATH_DISCONNECT) {
                // 西OPC激甚切戻し引渡し中、東接続状態が未接続の場合
                eastPathState = PATH_NONDISP;

            } else if (comInfo.getWestOpcSvreFlag() == GekijinFlgConstants.RETURN_DELIVERY
                    && eastPathState == PATH_CONNECT) {
                // 西OPC激甚切戻し引渡し中、東接続状態が接続中の場合
                eastGekijinSbt = GEKIJIN_RETURN;

            } else if (comInfo.getWestOpcSvreFlag() == GekijinFlgConstants.RETURN_DELIVERY
                    && eastPathState == PATH_LOAD) {
                // 西OPC激甚切戻し引渡し中、東接続状態が初期ロードの場合
                eastGekijinSbt = GEKIJIN_RETURN;
            }
        }


        if (comClient.isConnected(OpsSbtCdConstants.EAST)) {
            if (comInfo.getEastOpcSvreFlag() == GekijinFlgConstants.SEVERE_OPERATION) {
                // 東OPC激甚運用中の場合
                westPathState = PATH_NONDISP;

            } else if (comInfo.getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_RECEIPT
                    && westPathState == PATH_DISCONNECT) {
                // 東OPC激甚切替引取り中、西接続状態が未接続の場合
                westGekijinSbt = GEKIJIN_CHANGE;

            } else if (comInfo.getEastOpcSvreFlag() == GekijinFlgConstants.RETURN_DELIVERY
                    && westPathState == PATH_DISCONNECT) {
                // 東OPC激甚切戻し引渡し中、西接続状態が未接続の場合
                westPathState = PATH_NONDISP;

            } else if (comInfo.getEastOpcSvreFlag() == GekijinFlgConstants.RETURN_DELIVERY
                    && westPathState == PATH_CONNECT) {
                // 東OPC激甚切戻し引渡し中、西接続状態が接続中の場合
                westGekijinSbt = GEKIJIN_RETURN;
            } else if (comInfo.getEastOpcSvreFlag() == GekijinFlgConstants.RETURN_DELIVERY
                    && westPathState == PATH_LOAD) {
                // 東OPC激甚切戻し引渡し中、西接続状態が初期ロードの場合
                westGekijinSbt = GEKIJIN_RETURN;
            }
        }
    }

    /**
     * <p>[概 要] 監視状態インジケータの表示状態を変更します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void chgMonitoringState() {

        if (MHH.isDebug()) {
            MHH.debug("東接続状態：" + getPathStateText(eastPathState));
            MHH.debug("東激甚状態：" + getGekijinStateText(eastGekijinSbt));
            MHH.debug("西接続状態：" + getPathStateText(westPathState));
            MHH.debug("西激甚状態：" + getGekijinStateText(westGekijinSbt));
        }
        // インジケータ点灯状態を更新
        blinkMonitoringStateIndicator();

        // ツールチップの設定
        setTooltipText();
    }

    /**
     * <p>[概 要] 接続状態に対応した文字列を返します。</p>
     * <p>[詳 細] 全国監視端末、東監視端末、西監視端末を判定して区分を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 接続区分
     */
    // IV-V1-2-1 削除開始
//    private int getTermOpcKbn() {
//
//        // CWK2-0226PT 修正行
////        if (UserInfoUtil.isAllAreasClient(comInfo.getSitenCd(),
////                                          comInfo.getEastOpcSvreFlag(),
////                                          comInfo.getWestOpcSvreFlag(),
////                                          comInfo.getUserKbnCd())) {
//        if (UserInfoUtil.isAllAreasClient(comInfo.getSitenCd(),
//                comInfo.getEastOpcSvreFlag(),
//                comInfo.getWestOpcSvreFlag(),
//                comInfo.getUserKbnCd())
//                || (comInfo.getEastOpcSvreFlag() == GekijinFlgConstants.SEVERE_OPERATION
//                    || comInfo.getWestOpcSvreFlag() == GekijinFlgConstants.SEVERE_OPERATION)) {
//            // 全国もしくは、激甚中の場合
//            return OPC_KBN_ALL;
//        } else if (Integer.parseInt(comInfo.getConnOpcKbn()) == OpsSbtCdConstants.EAST) {
//            // 東OPC接続
//            return  OPC_KBN_EAST;
//
//        } else if (Integer.parseInt(comInfo.getConnOpcKbn()) == OpsSbtCdConstants.WEST) {
//            // 西OPC接続
//            return OPC_KBN_WEST;
//
//        } else {
//            return -1;
//        }
//    }
    // IV-V1-2-1 削除終了

    /**
     * <p>[概 要] 監視状態インジケータのツールチップテキストを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setTooltipText() {

        StringBuffer easttext = new StringBuffer("");
        StringBuffer westtext = new StringBuffer("");

        final String startFontTag = "<FONT COLOR=\"#FF0000\">";
        final String endFontTag = "</FONT>";

        /*
         * 西OPCのツールチップ更新
         */
        if (westPathState != PATH_NONDISP) {
            // III-V1-5-1 修正行
            //westtext.append("西OPC");
            westtext.append("予備サイト");
            westtext.append(getPathStateText(westPathState));
            if (westPathState != PATH_LOAD) {
                westtext.append(getGekijinStateText(westGekijinSbt));
                if (!getGekijinStateText(westGekijinSbt).equals("")) {
                    // 激甚状態が正常でないならテキストを赤色にする
                    westtext.insert(0, startFontTag);
                    westtext.append(endFontTag);
                }
            }
        }

        /*
         * 東OPCのツールチップ更新
         */
        if (eastPathState != PATH_NONDISP) {
            if (!westtext.toString().equals("")) {
                easttext.append("<BR>");
            }
            // III-V1-5-1 修正行
            //easttext.append("東OPC");
            easttext.append("現用サイト");
            easttext.append(getPathStateText(eastPathState));
            if (eastPathState != PATH_LOAD) {
                easttext.append(getGekijinStateText(eastGekijinSbt));
                if (!getGekijinStateText(eastGekijinSbt).equals("")) {
                    // 激甚状態が正常でないならテキストを赤色にする
                    easttext.insert(0, startFontTag);
                    easttext.append(endFontTag);
                }
            }
        }

        /*
         * ツールチップ書き換え
         */
        getMonitoringStateIndicator().setToolTipText(
                ClientUtil.TOOL_TIP_HEAD_TEXT
                + westtext.toString()
                + easttext.toString()
                + ClientUtil.TOOL_TIP_FOOT_TEXT);
    }

    /**
     * <p>[概 要] 接続状態を表すツールチップテキストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathState 接続状態
     * @return 接続状態に対応した文字列
     */
    private String getPathStateText(int pathState) {
        switch (pathState) {
            case PATH_DISCONNECT:
                return " 未接続";

            case PATH_LOAD:
                return " 初期ロード中";

            case PATH_CONNECT:
                return " 接続中";

            case PATH_NONDISP:
            default:
                return "";
        }
    }

    /**
     * <p>[概 要] 現在の接続先OPCのと激甚状態を判断し、激甚状態を表すツールチップテキストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param gekijinState 激甚状態
     * @return 激甚状態に対応した文字列
     */
    private String getGekijinStateText(int gekijinState) {

        switch(gekijinState) {
            case GEKIJIN_RETURN:
                return " 激甚切戻し中";

            case GEKIJIN_CHANGE:
                return " 激甚切替中";

            case GEKIJIN_NORMAL:
            default:
                return "";
        }
    }

    /**
     * <p>[概 要] 監視状態インジケータのアイコンの状態を変更します。</p>
     * <p>[詳 細] パス接続状態と激甚状態を判定し、監視状態インジケータのアイコンと点滅状態を変更します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void blinkMonitoringStateIndicator() {

        if (westPathState == PATH_CONNECT && eastPathState == PATH_NONDISP
                && westGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：接続中、東パス：非表示、西激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WC);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：接続中、東パス：非表示、西激甚：正常]");
            }

        } else if (westPathState == PATH_CONNECT && eastPathState == PATH_NONDISP
                && westGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：接続中、東パス：非表示、西激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WD[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：接続中、東パス：非表示、西激甚：正常以外]");
            }


        } else if (westPathState == PATH_LOAD && eastPathState == PATH_NONDISP
                && westGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：初期ロード中、東パス：非表示、西激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WL[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：初期ロード中、東パス：非表示、西激甚：正常]");
            }


        } else if (westPathState == PATH_LOAD && eastPathState == PATH_NONDISP
                && westGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：初期ロード中、東パス：非表示、西激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WL[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：初期ロード中、東パス：非表示、西激甚：正常以外]");
            }


        } else if (westPathState == PATH_DISCONNECT && eastPathState == PATH_NONDISP
                && westGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：未接続、東パス：非表示、西激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WD[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：未接続、東パス：非表示、西激甚：正常]");
            }


        } else if (westPathState == PATH_DISCONNECT && eastPathState == PATH_NONDISP
                && westGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：未接続、東パス：非表示、西激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WD[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：未接続、東パス：非表示、西激甚：正常以外]");
            }


        } else if (westPathState == PATH_NONDISP && eastPathState == PATH_CONNECT
                && eastGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：非表示、東パス：接続中、東激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_EC);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：非表示、東パス：接続中、東激甚：正常]");
            }


        } else if (westPathState == PATH_NONDISP && eastPathState == PATH_CONNECT
                && eastGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：非表示、東パス：接続中、東激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_ED[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：非表示、東パス：接続中、東激甚：正常以外]");
            }


        } else if (westPathState == PATH_NONDISP && eastPathState == PATH_LOAD
                && eastGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：非表示、東パス：初期ロード中、東激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_EL[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：非表示、東パス：初期ロード中、東激甚：正常]");
            }


        } else if (westPathState == PATH_NONDISP && eastPathState == PATH_LOAD
                && eastGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：非表示、東パス：初期ロード中、東激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_EL[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：非表示、東パス：初期ロード中、東激甚：正常以外]");
            }


        } else if (westPathState == PATH_NONDISP && eastPathState == PATH_DISCONNECT
                && eastGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：非表示、東パス：未接続、東激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_ED[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：非表示、東パス：未接続、東激甚：正常]");
            }


        } else if (westPathState == PATH_NONDISP && eastPathState == PATH_DISCONNECT
                && eastGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：非表示、東パス：未接続、東激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_ED[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：非表示、東パス：未接続、東激甚：正常以外]");
            }


        } else if (westPathState == PATH_CONNECT && eastPathState == PATH_CONNECT
                && westGekijinSbt == GEKIJIN_NORMAL && eastGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：接続中、東パス：接続中、西激甚：正常、東激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_NORMAL);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：接続中、東パス：接続中、西激甚：正常、東激甚：正常]");
            }


        } else if (westPathState == PATH_CONNECT && eastPathState == PATH_CONNECT
                && westGekijinSbt == GEKIJIN_NORMAL && eastGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：接続中、東パス：接続中、西激甚：正常、東激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WC_ED[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：接続中、東パス：接続中、西激甚：正常、東激甚：正常以外]");
            }


        } else if (westPathState == PATH_CONNECT && eastPathState == PATH_CONNECT
                && westGekijinSbt != GEKIJIN_NORMAL && eastGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：接続中、東パス：接続中、西激甚：正常以外、東激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WD_EC[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：接続中、東パス：接続中、西激甚：正常以外、東激甚：正常]");
            }


        } else if (westPathState == PATH_CONNECT && eastPathState == PATH_CONNECT
                && westGekijinSbt != GEKIJIN_NORMAL && eastGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：接続中、東パス：接続中、西激甚：正常以外、東激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WD_ED[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：接続中、東パス：接続中、西激甚：正常以外、東激甚：正常以外]");
            }


        } else if (westPathState == PATH_CONNECT && eastPathState == PATH_LOAD
                && westGekijinSbt == GEKIJIN_NORMAL && eastGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：接続中、東パス：初期ロード中、西激甚：正常、東激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_EITHER_LOAD[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：接続中、東パス：初期ロード中、西激甚：正常、東激甚：正常]");
            }


        } else if (westPathState == PATH_CONNECT && eastPathState == PATH_LOAD
                && westGekijinSbt == GEKIJIN_NORMAL && eastGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：接続中、東パス：初期ロード中、西激甚：正常、東激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_EITHER_LOAD[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：接続中、東パス：初期ロード中、西激甚：正常、東激甚：正常以外]");
            }


        } else if (westPathState == PATH_CONNECT && eastPathState == PATH_LOAD
                && westGekijinSbt != GEKIJIN_NORMAL && eastGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：接続中、東パス：初期ロード中、西激甚：正常以外、東激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WD_EL[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：接続中、東パス：初期ロード中、西激甚：正常以外、東激甚：正常]");
            }


        } else if (westPathState == PATH_CONNECT && eastPathState == PATH_LOAD
                && westGekijinSbt != GEKIJIN_NORMAL && eastGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：接続中、東パス：初期ロード中、西激甚：正常以外、東激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WD_EL[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：接続中、東パス：初期ロード中、西激甚：正常以外、東激甚：正常以外]");
            }


        } else if (westPathState == PATH_CONNECT && eastPathState == PATH_DISCONNECT
                && westGekijinSbt == GEKIJIN_NORMAL && eastGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：接続中、東パス：未接続、西激甚：正常、東激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WC_ED[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：接続中、東パス：未接続、西激甚：正常、東激甚：正常]");
            }


        } else if (westPathState == PATH_CONNECT && eastPathState == PATH_DISCONNECT
                && westGekijinSbt == GEKIJIN_NORMAL && eastGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：接続中、東パス：未接続、西激甚：正常、東激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WC_ED[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：接続中、東パス：未接続、西激甚：正常、東激甚：正常以外]");
            }


        } else if (westPathState == PATH_CONNECT && eastPathState == PATH_DISCONNECT
                && westGekijinSbt != GEKIJIN_NORMAL && eastGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：接続中、東パス：未接続、西激甚：正常以外、東激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WD_ED[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：接続中、東パス：未接続、西激甚：正常以外、東激甚：正常]");
            }


        } else if (westPathState == PATH_CONNECT && eastPathState == PATH_DISCONNECT
                && westGekijinSbt != GEKIJIN_NORMAL && eastGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：接続中、東パス：未接続、西激甚：正常以外、東激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WD_ED[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：接続中、東パス：未接続、西激甚：正常以外、東激甚：正常以外]");
            }


        } else if (westPathState == PATH_LOAD && eastPathState == PATH_CONNECT
                && westGekijinSbt == GEKIJIN_NORMAL && eastGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：初期ロード中、東パス：接続中、西激甚：正常、東激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_EITHER_LOAD[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：初期ロード中、東パス：接続中、西激甚：正常、東激甚：正常]");
            }


        } else if (westPathState == PATH_LOAD && eastPathState == PATH_CONNECT
                && westGekijinSbt == GEKIJIN_NORMAL && eastGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：初期ロード中、東パス：接続中、西激甚：正常、東激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WL_ED[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：初期ロード中、東パス：接続中、西激甚：正常、東激甚：正常以外]");
            }


        } else if (westPathState == PATH_LOAD && eastPathState == PATH_CONNECT
                && westGekijinSbt != GEKIJIN_NORMAL && eastGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：初期ロード中、東パス：接続中、西激甚：正常以外、東激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_EITHER_LOAD[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：初期ロード中、東パス：接続中、西激甚：正常以外、東激甚：正常]");
            }


        } else if (westPathState == PATH_LOAD && eastPathState == PATH_CONNECT
                && westGekijinSbt != GEKIJIN_NORMAL && eastGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：初期ロード中、東パス：接続中、西激甚：正常以外、東激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WL_ED[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：初期ロード中、東パス：接続中、西激甚：正常以外、東激甚：正常以外]");
            }


        } else if (westPathState == PATH_LOAD && eastPathState == PATH_LOAD
                && westGekijinSbt == GEKIJIN_NORMAL && eastGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：初期ロード中、東パス：初期ロード中、西激甚：正常、東激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_EITHER_LOAD[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：初期ロード中、東パス：初期ロード中、西激甚：正常、東激甚：正常]");
            }


        } else if (westPathState == PATH_LOAD && eastPathState == PATH_LOAD
                && westGekijinSbt == GEKIJIN_NORMAL && eastGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：初期ロード中、東パス：初期ロード中、西激甚：正常、東激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_EITHER_LOAD[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：初期ロード中、東パス：初期ロード中、西激甚：正常、東激甚：正常以外]");
            }


        } else if (westPathState == PATH_LOAD && eastPathState == PATH_LOAD
                && westGekijinSbt != GEKIJIN_NORMAL && eastGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：初期ロード中、東パス：初期ロード中、西激甚：正常以外、東激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_EITHER_LOAD[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：初期ロード中、東パス：初期ロード中、西激甚：正常以外、東激甚：正常]");
            }


        } else if (westPathState == PATH_LOAD && eastPathState == PATH_LOAD
                && westGekijinSbt != GEKIJIN_NORMAL && eastGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：初期ロード中、東パス：初期ロード中、西激甚：正常以外、東激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_EITHER_LOAD[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：初期ロード中、東パス：初期ロード中、西激甚：正常以外、東激甚：正常以外]");
            }


        } else if (westPathState == PATH_LOAD && eastPathState == PATH_DISCONNECT
                && westGekijinSbt == GEKIJIN_NORMAL && eastGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：初期ロード中、東パス：未接続、西激甚：正常、東激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WL_ED[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：初期ロード中、東パス：未接続、西激甚：正常、東激甚：正常]");
            }


        } else if (westPathState == PATH_LOAD && eastPathState == PATH_DISCONNECT
                && westGekijinSbt == GEKIJIN_NORMAL && eastGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：初期ロード中、東パス：未接続、西激甚：正常、東激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WL_ED[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：初期ロード中、東パス：未接続、西激甚：正常、東激甚：正常以外]");
            }


        } else if (westPathState == PATH_LOAD && eastPathState == PATH_DISCONNECT
                && westGekijinSbt != GEKIJIN_NORMAL && eastGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：初期ロード中、東パス：未接続、西激甚：正常以外、東激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WL_ED[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：初期ロード中、東パス：未接続、西激甚：正常以外、東激甚：正常]");
            }


        } else if (westPathState == PATH_LOAD && eastPathState == PATH_DISCONNECT
                && westGekijinSbt != GEKIJIN_NORMAL && eastGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：初期ロード中、東パス：未接続、西激甚：正常以外、東激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WL_ED[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：初期ロード中、東パス：未接続、西激甚：正常以外、東激甚：正常以外]");
            }


        } else if (westPathState == PATH_DISCONNECT && eastPathState == PATH_CONNECT
                && westGekijinSbt == GEKIJIN_NORMAL && eastGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：未接続、東パス：接続中、西激甚：正常、東激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WD_EC[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：未接続、東パス：接続中、西激甚：正常、東激甚：正常]");
            }


        } else if (westPathState == PATH_DISCONNECT && eastPathState == PATH_CONNECT
                && westGekijinSbt == GEKIJIN_NORMAL && eastGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：未接続、東パス：接続中、西激甚：正常、東激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WD_ED[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：未接続、東パス：接続中、西激甚：正常、東激甚：正常以外]");
            }


        } else if (westPathState == PATH_DISCONNECT && eastPathState == PATH_CONNECT
                && westGekijinSbt != GEKIJIN_NORMAL && eastGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：未接続、東パス：接続中、西激甚：正常以外、東激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WD_EC[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：未接続、東パス：接続中、西激甚：正常以外、東激甚：正常]");
            }


        } else if (westPathState == PATH_DISCONNECT && eastPathState == PATH_CONNECT
                && westGekijinSbt != GEKIJIN_NORMAL && eastGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：未接続、東パス：接続中、西激甚：正常以外、東激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WD_ED[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：未接続、東パス：接続中、西激甚：正常以外、東激甚：正常以外]");
            }


        } else if (westPathState == PATH_DISCONNECT && eastPathState == PATH_LOAD
                && westGekijinSbt == GEKIJIN_NORMAL && eastGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：未接続、東パス：初期ロード中、西激甚：正常、東激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WD_EL[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：未接続、東パス：初期ロード中、西激甚：正常、東激甚：正常]");
            }


        } else if (westPathState == PATH_DISCONNECT && eastPathState == PATH_LOAD
                && westGekijinSbt == GEKIJIN_NORMAL && eastGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：未接続、東パス：初期ロード中、西激甚：正常、東激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WD_EL[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：未接続、東パス：初期ロード中、西激甚：正常、東激甚：正常以外]");
            }


        } else if (westPathState == PATH_DISCONNECT && eastPathState == PATH_LOAD
                && westGekijinSbt != GEKIJIN_NORMAL && eastGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：未接続、東パス：初期ロード中、西激甚：正常以外、東激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WD_EL[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：未接続、東パス：初期ロード中、西激甚：正常以外、東激甚：正常]");
            }


        } else if (westPathState == PATH_DISCONNECT && eastPathState == PATH_LOAD
                && westGekijinSbt != GEKIJIN_NORMAL && eastGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：未接続、東パス：初期ロード中、西激甚：正常以外、東激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WD_EL[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：未接続、東パス：初期ロード中、西激甚：正常以外、東激甚：正常以外]");
            }


        } else if (westPathState == PATH_DISCONNECT && eastPathState == PATH_DISCONNECT
                && westGekijinSbt == GEKIJIN_NORMAL && eastGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：未接続、東パス：未接続、西激甚：正常、東激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WD_ED[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：未接続、東パス：未接続、西激甚：正常、東激甚：正常]");
            }


        } else if (westPathState == PATH_DISCONNECT && eastPathState == PATH_DISCONNECT
                && westGekijinSbt == GEKIJIN_NORMAL && eastGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：未接続、東パス：未接続、西激甚：正常、東激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WD_ED[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：未接続、東パス：未接続、西激甚：正常、東激甚：正常以外]");
            }


        } else if (westPathState == PATH_DISCONNECT && eastPathState == PATH_DISCONNECT
                && westGekijinSbt != GEKIJIN_NORMAL && eastGekijinSbt == GEKIJIN_NORMAL) {
            // 西パス：未接続、東パス：未接続、西激甚：正常以外、東激甚：正常
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WD_ED[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：未接続、東パス：未接続、西激甚：正常以外、東激甚：正常]");
            }


        } else if (westPathState == PATH_DISCONNECT && eastPathState == PATH_DISCONNECT
                && westGekijinSbt != GEKIJIN_NORMAL && eastGekijinSbt != GEKIJIN_NORMAL) {
            // 西パス：未接続、東パス：未接続、西激甚：正常以外、東激甚：正常以外
            getMonitoringStateIndicator().setIcon(ICON_KANSHI_WD_ED[0]);
            if (MHH.isDebug()) {
                MHH.debug("アイコンパターン[西パス：未接続、東パス：未接続、西激甚：正常以外、東激甚：正常以外]");
            }

        }
    }

    /**
     * <p>[概 要] メモリ状況を通知します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0002SP 対応により追加。</p>
     * @param rate メモリ使用率
     */
    void memorySituationNotified(int rate) {

        // CWK2-0136SP 修正開始
//        // メモリ使用率がメモリしきい値以上の場合
//        if (memoryThreshold < rate) {
//
//            // メモリ状況を橙色に設定
//            memorySituationLbl.setBackground(Color.ORANGE);
//            memorySituationLbl.setBorder(new BevelBorder(BevelBorder.RAISED));
//        } else {
//
//            // メモリ状況を緑色に設定(斜影色が解りづらい為、斜影色も設定)
//            memorySituationLbl.setBackground(Color.GREEN);
//            memorySituationLbl.setBorder(new BevelBorder(BevelBorder.RAISED,
//                                         new Color(153, 255, 81),
//                                         new Color(0, 125, 0)));
//        }
        // メモリ使用率がメモリしきい値以上の場合
        if (memoryThreshold < rate) {

            // 前回のメモリ状態が逸脱以外の場合
            if (oldMemoryState != MEMORY_STATE_DEVIATING) {

                // メモリ状況を橙色に設定
                memorySituationLbl.setBackground(Color.ORANGE);
                memorySituationLbl.setBorder(new BevelBorder(BevelBorder.RAISED));

                // パトランプ・ブザー制御機能 遠隔制御アラーム鳴動を起動
                startMacsAlarm();

                // 情報ログを出力
                InformationLogHelper infoLogHelper = new InformationLogHelper();
                infoLogHelper.setExecutorName(FUNCTION_NAME);
                infoLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
                infoLogHelper.setMessageId(ID_MEMORY_THRESHOLD_OVER);
                infoLogHelper.writeLog();

                // 前回のメモリ状態を逸脱に設定
                oldMemoryState = MEMORY_STATE_DEVIATING;
            }

            // CWK2-0004S後 追加開始
            if (this.memoryDeviateCheckCount <= 0) {

                // メモリ閾値逸脱チェック回数が０以下の場合には処理を行わない。
                if (MHH.isDebug()) {
                    MHH.debug("メモリ使用率逸脱 設定によりＧＣを実行しません。");
                }
            } else {

                //  メモリ閾値連続逸脱回数インクリメント
                this.memoryStateDeviatingCnt++;
                if (MHH.isDebug()) {
                    MHH.debug("メモリ使用率逸脱 メモリ閾値連続逸脱回数は【" + this.memoryStateDeviatingCnt + "】回です。");
                }
                // メモリ閾値連続逸脱回数がメモリ閾値逸脱チェック回数以上の場合
                if (this.memoryStateDeviatingCnt >= this.memoryDeviateCheckCount) {

                    // ＧＣ実行
                    System.gc();
                    //  メモリ閾値連続逸脱回数に０を設定
                    this.memoryStateDeviatingCnt = 0;
                    if (MHH.isDebug()) {
                        MHH.debug("メモリ使用率逸脱 メモリ閾値連続逸脱回数が規定回数を超えた為ＧＣを実行します。");
                    }
                }
            }
            // CWK2-0004S後 追加終了
        } else {

            // 前回のメモリ状態が通常以外の場合
            if (oldMemoryState != MEMORY_STATE_USUALLY) {

                // メモリ状況を緑色に設定(斜影色が解りづらい為、斜影色も設定)
                memorySituationLbl.setBackground(Color.GREEN);
                memorySituationLbl.setBorder(new BevelBorder(BevelBorder.RAISED,
                                             new Color(153, 255, 81),
                                             new Color(0, 125, 0)));

                // 前回のメモリ状態が初期値以外の場合
                if (oldMemoryState != NullValueConstants.INT_NULL) {

                    // 情報ログを出力
                    InformationLogHelper infoLogHelper = new InformationLogHelper();
                    infoLogHelper.setExecutorName(FUNCTION_NAME);
                    infoLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
                    infoLogHelper.setMessageId(ID_MEMORY_STATE_RETURN);
                    infoLogHelper.writeLog();
                }

                // 前回のメモリ状態を通常に設定
                oldMemoryState = MEMORY_STATE_USUALLY;
            }
            // CWK2-0004S後 追加開始
            //  メモリ閾値連続逸脱回数に０を設定
            this.memoryStateDeviatingCnt = 0;
            if (MHH.isDebug()) {
                MHH.debug("メモリ使用率正常 メモリ閾値連続逸脱回数は【" + this.memoryStateDeviatingCnt + "】回です。");
            }
            // CWK2-0004S後 追加終了
        }
        // CWK2-0136SP 修正終了
    }

    // v3_2-35 変更開始
    ///**
    // * <p>[概 要] 受信した電文の内容から、呼び出されるアラーム画面表示処理です。</p>
    // * <p>[詳 細] 取得したメッセージを元にアラーム通知画面を表示します。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param alarmMessage     電文情報
    // */
    //public void getAlarmWindow(ICsMessage alarmMessage) {
    //    // アラーム通知画面を起動
    //    // CWK2-0146SP 修正開始
    //    AlarmNoticeHistoryManage.getInstance().receiveParameter(alarmMessage);
    //    //AlarmNoticeCL frame = new AlarmNoticeCL();
    //    //frame.receiveParameter(alarmMessage);
    //    //frame.setVisible(true);
    //    // CWK2-0146SP 修正終了
    //}
    /**
     * <p>[概 要] 受信したアラーム配信電文の内容から、
     *            呼び出されるアラーム通知管理機能呼出処理です。</p>
     * <p>[詳 細] 取得したメッセージを元にアラーム通知知管理機機能を呼び出します。</p>
     * <p>[備 考] アラーム配信電文受信時</p>
     * @param alarmMessage     アラーム配信電文情報
     */
    public void getNoticeInfoPublishWindow(ICsMessage alarmMessage) {
        // アラーム通知管理機能を起動
        NoticeInfoManage.getInstance().receiveParameter(alarmMessage);
    }

    /**
     * <p>[概 要] 受信した簡易しきい値配信電文の内容から、
     *            呼び出されるアラーム通知管理機能呼出処理です。</p>
     * <p>[詳 細] 取得したメッセージを元にアラーム通知管理機能を呼び出します。</p>
     * <p>[備 考] 簡易しきい値配信電文受信</p>
     * @param alarmMessage     簡易しきい値配信電文情報
     */
    public void getThrhldPublishWindow(ICsMessage alarmMessage) {
        // アラーム通知管理機能を起動
        NoticeInfoManage.getInstance().receiveParameter(alarmMessage);
    }
    // v3_2-35 変更終了

    /**
     * <p>[概 要] 受信した電文の内容から、呼び出される初期ロード開始処理です。</p>
     * <p>[詳 細] 取得したメッセージを元に初期ロード開始処理を実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param csMessage 電文情報
     */
    public void startInitialLoad(ICsMessage csMessage) {
        // III-V1-5-1 修正開始
        //if (csMessage.getOpcSbtCd() == OpsSbtCdConstants.EAST) {
        if(CommunicationClient.getInstance().isConnected(OPC_KBN_EAST)) {
            // 東OPCの初期ロード開始
            chkPathState(CALLED_LOAD_START, OPC_KBN_EAST);
        //} else if (csMessage.getOpcSbtCd() == OpsSbtCdConstants.WEST) {
        } else if(CommunicationClient.getInstance().isConnected(OPC_KBN_WEST)) {
            // 西OPCの初期ロード開始
            chkPathState(CALLED_LOAD_START, OPC_KBN_WEST);
        }
        // III-V1-5-1 修正終了
    }

    /**
     * <p>[概 要] 受信した電文の内容から、呼び出される初期ロード終了処理です。</p>
     * <p>[詳 細] 取得したメッセージを元に初期ロード終了処理を実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param csMessage 電文情報
     */
    public void endInitialLoad(ICsMessage csMessage) {
        // 警報キャッシュ処理
        executeAlarmCacheProcess();
        // III-V1-5-1 修正開始
        //if (csMessage.getOpcSbtCd() == OpsSbtCdConstants.EAST) {
        if(CommunicationClient.getInstance().isConnected(OPC_KBN_EAST)) {
            // 東OPCの初期ロード開始
            chkPathState(CALLED_LOAD_END, OPC_KBN_EAST);
        //} else if (csMessage.getOpcSbtCd() == OpsSbtCdConstants.WEST) {
        } else if(CommunicationClient.getInstance().isConnected(OPC_KBN_WEST)) {
            // 西OPCの初期ロード開始
            chkPathState(CALLED_LOAD_END, OPC_KBN_WEST);
        }
        // III-V1-5-1 修正終了
    }

    /**
     * <p>[概 要] 受信した電文の内容から、呼び出される激甚フラグ対応処理です。</p>
     * <p>[詳 細] 取得したメッセージを元に激甚フラグ対応処理します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void startGekijinProcess() {

        // CWK2-0226PT 修正開始
//        chkPathState(CALLED_GEKIJIN, getTermOpcKbn());
        // 激甚通知に表示するダイアログです。
//        showGekijinDialog(opcKbn);

        int opcKbn = getPathConnectKbn();
        // 接続状態判定処理
        chkPathState(CALLED_GEKIJIN, opcKbn);
        // 激甚通知に表示するダイアログです。
        showGekijinDialog(opcKbn);
        // CWK2-0226PT 修正終了
    }

    /**
     * <p>[概 要] 受信した電文の内容から、呼び出される激甚フラグ対応処理です。</p>
     * <p>[詳 細] 取得したメッセージを元に激甚フラグ対応処理します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcKbn 接続パス区分
     */
    // CWK2-0226PT 修正行
//    private void showGekijinDialog() {
    private void showGekijinDialog(int opcKbn) {

        // CWK2-0226PT 修正行
//        int opcKbn = getTermOpcKbn();
        int newEastGekijinFlg = 0;
        int newWestGekijinFlg = 0;
        int messageKind = 0;

        String messageId = null;
        String[] bindStr = null;

        // メッセージID
        final String ci01008 = "CI01008";
        final String ci01009 = "CI01009";
        final String ci01010 = "CI01010";
        final String ci01011 = "CI01011";
        final String ci01012 = "CI01012";
        final String ci01013 = "CI01013";
        final String ci01014 = "CI01014";

        /*
         * 最新の激甚フラグを取得
         */
        newEastGekijinFlg = comInfo.getEastOpcSvreFlag();
        newWestGekijinFlg = comInfo.getWestOpcSvreFlag();

        /*
         * 激甚状態に応じたメッセージの作成
         */
        if (opcKbn == OPC_KBN_EAST) {
            // 東端末の場合

            if (newEastGekijinFlg == GekijinFlgConstants.USUALLY_OPERATION
                    && lastEastGekijinFlg == GekijinFlgConstants.RETURN_DELIVERY) {
                // 最新激甚状態が0：通常運用中かつ前回激甚状態が4:切戻し・引渡し中の場合

                messageId = ci01014;
                bindStr = new String[2];
                bindStr[0] = "西";
                bindStr[1] = "西";
                messageKind = DialogConstants.MESSAGE_KIND_WARNING;

            } else if (newEastGekijinFlg == GekijinFlgConstants.SEVERE_OPERATION
                    && lastEastGekijinFlg == GekijinFlgConstants.CHANGE_RECEIPT) {
                // 最新激甚状態が1：激甚運用中かつ前回激甚状態が2:切り替え・引き取り中の場合

                messageId = ci01010;
                bindStr = new String[2];
                bindStr[0] = "東";
                bindStr[1] = "西";
                messageKind = DialogConstants.MESSAGE_KIND_INFORMATION;

            } else if (newEastGekijinFlg == GekijinFlgConstants.CHANGE_DELIVERY
                    && lastEastGekijinFlg == GekijinFlgConstants.USUALLY_OPERATION) {
                // 最新激甚状態が3：切り替え・引き渡し中かつ前回激甚状態が0:通常運用中の場合

                messageId = ci01008;
                bindStr = new String[1];
                bindStr[0] = "西";
                messageKind = DialogConstants.MESSAGE_KIND_WARNING;

            } else if (newEastGekijinFlg == GekijinFlgConstants.RETURN_DELIVERY
                    && lastEastGekijinFlg == GekijinFlgConstants.SEVERE_OPERATION) {
                // 最新激甚状態が4：切り戻し・引き渡し中かつ前回激甚状態が1:激甚運用中の場合

                messageId = ci01012;
                bindStr = new String[2];
                bindStr[0] = "西";
                bindStr[1] = "西";
                messageKind = DialogConstants.MESSAGE_KIND_WARNING;

            } else if (newWestGekijinFlg == GekijinFlgConstants.RETURN_DELIVERY
                    && lastWestGekijinFlg == GekijinFlgConstants.SEVERE_OPERATION) {
                // 最新激甚状態が4：切り戻し・引き渡し中かつ前回激甚状態が1:激甚運用中の場合

                messageId = ci01011;
                bindStr = new String[1];
                bindStr[0] = "東";
                messageKind = DialogConstants.MESSAGE_KIND_WARNING;
            }

        } else if (opcKbn == OPC_KBN_WEST) {
            // 西端末の場合

            if (newWestGekijinFlg == GekijinFlgConstants.USUALLY_OPERATION
                    && lastWestGekijinFlg == GekijinFlgConstants.RETURN_DELIVERY) {
                // 最新激甚状態が0：通常運用中かつ前回激甚状態が4:切戻し・引渡し中の場合

                messageId = ci01014;
                bindStr = new String[2];
                bindStr[0] = "東";
                bindStr[1] = "東";
                messageKind = DialogConstants.MESSAGE_KIND_WARNING;

            } else if (newWestGekijinFlg == GekijinFlgConstants.SEVERE_OPERATION
                    && lastWestGekijinFlg == GekijinFlgConstants.CHANGE_RECEIPT) {
                // 最新激甚状態が1：激甚運用中かつ前回激甚状態が2:切り替え・引き取り中の場合

                messageId = ci01010;
                bindStr = new String[2];
                bindStr[0] = "西";
                bindStr[1] = "東";
                messageKind = DialogConstants.MESSAGE_KIND_INFORMATION;

            } else if (newWestGekijinFlg == GekijinFlgConstants.CHANGE_DELIVERY
                    && lastWestGekijinFlg == GekijinFlgConstants.USUALLY_OPERATION) {
                // 最新激甚状態が3：切り替え・引き渡し中かつ前回激甚状態が0:通常運用中の場合

                messageId = ci01008;
                bindStr = new String[1];
                bindStr[0] = "東";
                messageKind = DialogConstants.MESSAGE_KIND_WARNING;

            } else if (newWestGekijinFlg == GekijinFlgConstants.RETURN_DELIVERY
                    && lastWestGekijinFlg == GekijinFlgConstants.SEVERE_OPERATION) {
                // 最新激甚状態が4：切り戻し・引き渡し中かつ前回激甚状態が1:激甚運用中の場合

                messageId = ci01012;
                bindStr = new String[2];
                bindStr[0] = "東";
                bindStr[1] = "東";
                messageKind = DialogConstants.MESSAGE_KIND_WARNING;

            } else if (newEastGekijinFlg == GekijinFlgConstants.RETURN_DELIVERY
                    && lastEastGekijinFlg == GekijinFlgConstants.SEVERE_OPERATION) {
                // 最新激甚状態が4：切り戻し・引き渡し中かつ前回激甚状態が1:激甚運用中の場合

                messageId = ci01011;
                bindStr = new String[1];
                bindStr[0] = "西";
                messageKind = DialogConstants.MESSAGE_KIND_WARNING;
            }


        } else if (opcKbn == OPC_KBN_ALL) {
            // 全国監視端末の場合

            if (newEastGekijinFlg == GekijinFlgConstants.USUALLY_OPERATION
                    && lastEastGekijinFlg == GekijinFlgConstants.RETURN_DELIVERY) {
                // 最新激甚状態が0：通常運用中かつ前回激甚状態が4:切戻し・引渡し中の場合

                messageId = ci01013;
                bindStr = new String[2];
                bindStr[0] = "西";
                bindStr[1] = "西";
                messageKind = DialogConstants.MESSAGE_KIND_INFORMATION;

            } else if (newEastGekijinFlg == GekijinFlgConstants.SEVERE_OPERATION
                    && lastEastGekijinFlg == GekijinFlgConstants.CHANGE_RECEIPT) {
                // 最新激甚状態が1：激甚運用中かつ前回激甚状態が2:切り替え・引き取り中の場合

                messageId = ci01010;
                bindStr = new String[2];
                bindStr[0] = "東";
                bindStr[1] = "西";
                messageKind = DialogConstants.MESSAGE_KIND_INFORMATION;

            } else if (newEastGekijinFlg == GekijinFlgConstants.CHANGE_RECEIPT
                    && lastEastGekijinFlg == GekijinFlgConstants.USUALLY_OPERATION) {
                // 最新激甚状態が2：切り替え・引き取り中かつ前回激甚状態が0:通常運用中の場合

                messageId = ci01009;
                bindStr = new String[2];
                bindStr[0] = "東";
                bindStr[1] = "西";
                messageKind = DialogConstants.MESSAGE_KIND_WARNING;

            } else if (newEastGekijinFlg == GekijinFlgConstants.RETURN_DELIVERY
                    && lastEastGekijinFlg == GekijinFlgConstants.SEVERE_OPERATION) {
                // 最新激甚状態が4：切り戻し・引き渡し中かつ前回激甚状態が1:激甚運用中の場合

                messageId = ci01012;
                bindStr = new String[2];
                bindStr[0] = "西";
                bindStr[1] = "西";
                messageKind = DialogConstants.MESSAGE_KIND_WARNING;
            }

            if (newWestGekijinFlg == GekijinFlgConstants.USUALLY_OPERATION
                    && lastWestGekijinFlg == GekijinFlgConstants.RETURN_DELIVERY) {
                // 最新激甚状態が0：通常運用中かつ前回激甚状態が4:切戻し・引渡し中の場合

                messageId = ci01013;
                bindStr = new String[2];
                bindStr[0] = "東";
                bindStr[1] = "東";
                messageKind = DialogConstants.MESSAGE_KIND_INFORMATION;

            } else if (newWestGekijinFlg == GekijinFlgConstants.SEVERE_OPERATION
                    && lastWestGekijinFlg == GekijinFlgConstants.CHANGE_RECEIPT) {
                // 最新激甚状態が1：激甚運用中かつ前回激甚状態が2:切り替え・引き取り中の場合

                messageId = ci01010;
                bindStr = new String[2];
                bindStr[0] = "西";
                bindStr[1] = "東";
                messageKind = DialogConstants.MESSAGE_KIND_INFORMATION;

            } else if (newWestGekijinFlg == GekijinFlgConstants.CHANGE_RECEIPT
                    && lastWestGekijinFlg == GekijinFlgConstants.USUALLY_OPERATION) {
                // 最新激甚状態が2：切り替え・引き取り中かつ前回激甚状態が0:通常運用中の場合

                messageId = ci01009;
                bindStr = new String[2];
                bindStr[0] = "西";
                bindStr[1] = "東";
                messageKind = DialogConstants.MESSAGE_KIND_WARNING;

            } else if (newWestGekijinFlg == GekijinFlgConstants.RETURN_DELIVERY
                    && lastWestGekijinFlg == GekijinFlgConstants.SEVERE_OPERATION) {
                // 最新激甚状態が4：切り戻し・引き渡し中かつ前回激甚状態が1:激甚運用中の場合

                messageId = ci01012;
                bindStr = new String[2];
                bindStr[0] = "東";
                bindStr[1] = "東";
                messageKind = DialogConstants.MESSAGE_KIND_WARNING;
            }
        }


        /*
         * 前回激甚状態を最新に更新
         */
        lastEastGekijinFlg = newEastGekijinFlg;
        lastWestGekijinFlg = newWestGekijinFlg;

        /*
         * ダイアログ表示
         */
        if (messageId != null) {
            // CWK2-0252PT2 修正開始
//            // ダイアログを出力
//            // ユーザー属性情報の取得に失敗した事を通知
//            // CWK2-0084MA 修正開始
////            InfoDispDialog gekiinDialog = InfoDispDialog.createDialog(this,
////                                                                 FUNCTION_NAME,
////                                                                 null,
////                                                                 messageKind,
////                                                                 messageId,
////                                                                 bindStr);
//            SComCallBackDialog gekiinDialog = SComCallBackDialog.createDialog(this,
//                    null,
//                    null,
//                    FUNCTION_NAME,
//                    null,
//                    DialogConstants.BUTTON_KIND_OK,
//                    messageKind,
//                    messageId,
//                    bindStr);
//            // CWK2-0084MA 修正終了
//            // CWK2-0027FC,CWK2-0039FC 追加開始
//            // 画面の中央に移動
//            gekiinDialog.setBounds(ClientUtil.getCenterRectangle(gekiinDialog.getWidth(), gekiinDialog.getHeight()));
//            // CWK2-0027FC,CWK2-0039FC 追加終了
//            // ダイアログを表示
//            gekiinDialog.showDialog();
            String alarmControl = null;

            // ダイアログ鳴動処理を起動する場合
            if (DialogRumblingManager.getInstance().isRumbling(messageId)) {
                // 鳴動処理を起動
                startMacsAlarm();
                alarmControl = DIALOG_ID_ALARM_ON;
            }

            // ダイアログを生成
            SComCallBackDialog dialog = SComCallBackDialog.createDialog(this,
                                                                        this,
                                                                        alarmControl,
                                                                        FUNCTION_NAME,
                                                                        null,
                                                                        DialogConstants.BUTTON_KIND_OK,
                                                                        messageKind,
                                                                        messageId,
                                                                        bindStr);
            // 画面の中央に移動
            dialog.setBounds(ClientUtil.getCenterRectangle(dialog.getWidth(), dialog.getHeight()));
            // ダイアログを表示
            dialog.showDialog();
            // CWK2-0252PT2 修正終了
        }
    }

    /**
     * <p>[概 要] 常駐パスの切断通知イベントが発生すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 常駐パスの切断時に通知されるイベント
     */
    public void stationedPathDisconnected(IStationedPathDisconnectEvent event) {
        // 東西OPC切断CDを判定
        if (event.getOpcDisconnectCd() == IStationedPathDisconnectEvent.DISCONNECT_WEST) {
            if (MHH.isDebug()) {
                    MHH.debug("西OPC常駐パスの切断通知を検出しました");
            }
            chkPathState(CALLED_DISCONNECT, OPC_KBN_WEST);

        } else {
            if (MHH.isDebug()) {
                    MHH.debug("東OPC常駐パスの切断通知を検出しました");
            }
            chkPathState(CALLED_DISCONNECT, OPC_KBN_EAST);
        }
    }

    /**
     * <p>[概 要] 常駐パスの再接続通知イベントが発生すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 常駐パスの再接続時に通知されるイベント
     */
    public void stationedPathReconnected(IStationedPathReconnectEvent event) {
        // 東西OPC再接続CDを判定
        if (event.getOpcReconnectCd() == IStationedPathReconnectEvent.RECONNECT_WEST) {
            if (MHH.isDebug()) {
                MHH.debug("西OPC常駐パスの再接続通知を検出しました 接続先OPC区分 = " + Integer.parseInt(comInfo.getConnOpcKbn()));
            }
            chkPathState(CALLED_CONNECT, OPC_KBN_WEST);

        } else {
            if (MHH.isDebug()) {
                MHH.debug("東OPC常駐パスの再接続通知を検出しました 接続先OPC区分 = " + Integer.parseInt(comInfo.getConnOpcKbn()));
            }
            chkPathState(CALLED_CONNECT, OPC_KBN_EAST);
        }
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        if (logoutButton.isEnabled()) {
            logoutButton.setEnabled(false);
            if (MHH.isDebug()) {
                MHH.debug(" 画面終了要求");
            }
            logoutBtnActionPerformed();
        }
    }

    /**
     * <p>[概 要] 画面を消去し、システムを終了します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void exitSystem() {

        if (MHH.isDebug()) {
            MHH.debug(" システムを終了します ");
        }
        // 監視画面管理より故障発生状況一覧画面を削除
        MonitoringScreenManager.getInstance().removeAlarmListener(FUNCTION_ID);

        // III-V1-5-1 削除開始
        //if (drChangeWindow != null && DRChangeCL.visibleFlg) {
        //    drChangeWindow.closeActionPerformed();
        //}
        //if (drRecoverWindow != null && DRRecoverCL.visibleFlg) {
        //    drRecoverWindow.closeActionPerformed();
        //}
        // III-V1-5-1 削除終了

        this.dispose();
        System.exit(1);
    }

    /**
     * <p>[概 要] ダイアログのボタンが押下されたときのアクションを行います。</p>
     * <p>[詳 細] 何もしません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAnswer ボタン押下結果
     */
    public void receiveDialogAnswer(int newAnswer) {

        // CWK2-0084MA 削除開始
//        // MACS空調用アラームがなっている場合停止します。
//        if (macsAlarmSound) {
//            stopMacsAlarm();
//        }
        // CWK2-0084MA 削除終了

        if (dialogType.equals("logoutConfirm")) {

            // ログアウト処理実行可能フラグを更新
            logoutButton.setEnabled(true);

            if (newAnswer == DialogConstants.YES_OPTION) {
                /*
                 * ログアウト確認ダイアログで「YES」が押下された場合ログアウト処理を実行する
                 */
                logoutProcess();
            }

        } else if (dialogType.equals("logout")
                && (newAnswer == DialogConstants.YES_OPTION || newAnswer == DialogConstants.OK_OPTION)) {
            /*
             * ログアウト処理が正常に終了しなかった場合に表示するダイアログで
             * YESボタンやOKボタンが押下された場合、システムを終了
             */
            exitSystem();
        // CWK2-0084MA 追加開始
        } else if (dialogType.equals("apiAttribute")) {

            if (newAnswer == DialogConstants.OK_OPTION) {
                // ユーザ名称テキストフィールドに端末共通情報のユーザ名称を設定
                getUserNameTextField().setText(comInfo.getUserName());
            }
        // CWK2-0084MA 追加終了
        }
    }

    /**
     * <p>[概 要] インジケータ、パトランプの動作を実行します。</p>
     * <p>[詳 細] 警報キャッシュからビル情報を取得し、この情報をもとにして
     * 各インジケータの点滅制御及びパトランプ始動処理を開始します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void executeAlarmCacheProcess() {

        // タスク実行中フラグを更新
        runningFlg = true;

        /*
         * 警報キャッシュからビル情報を取得
         */
        getBillInfoFromAlarmCache();

        /*
         * 多発マスク設定の集計
         */
        getManyMaskSummary();

        /*
         * パトランプ始動
         */
        executePatlite();

        /*
         * インジケータの動作フラグ設定
         */
        // 故障発生通知インジケータ
        setTroubleIndicatorBlinkDiv();
        // 停電発生通知インジケータ
        setPowerFailIndicatorBlinkDiv();
        // 通信異常発生通知インジケータ
        setCommIndicatorBlinkDiv();
        // Ｂ系（簡易ＲＥ）警報インジケータ
        setBkIndicatorBlinkDiv();
        // 蓄電池放電・充電警報インジケータ
        setAccumuIndicatorBlinkDiv();
        // 警報マスクインジケータ
        setMaskIndicatorBlinkDiv();
        // エンジン状態インジケータ
        setEngIndicatorBlinkDiv();
        // 未確認情報インジケータ
        setUnconfirmedIndicatorBlinkDiv();

        // タスク実行中フラグを更新
        runningFlg = false;
    }

    /**
     * <p>[概 要] サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message サーバから受信したメッセージ
     */
    public void csMessageArrived(ICsMessage message) {

        //配信ＳＶメッセージ通知電文
        final String dialogSvMes = "AB0026";
        //ＭＡＣＳ空調設定値異常配信電文
        final String dialogMacsMes = "AD0101";

        // v3_2-35 変更開始
        // // アラーム通知画面起動電文
        // final String alarmMes = "AF4106";
        // アラーム配信電文
        final String NoticeInfoPublishMes = "AM0001";
        // 簡易しきい値配信電文
        final String thrhldPublishMes = "AM0002";
        // v3_2-35 変更終了

        // 初期ロード開始電文
        final String loadStartMes = "AB0029";
        // 初期ロード終了電文
        final String loadEndMes = "AB0030";
        // 激甚フラグ対応電文
        final String gekijinMes = "AB0024";

        if (MHH.isDebug()) {
            MHH.debug(" 電文受信しました :" + message);
        }

        // 配信ＳＶメッセージ通知電文
        if (message.getMessageId().equals(dialogSvMes)) {
            if (MHH.isDebug()) {
                MHH.debug(" 配信ＳＶメッセージ通知電文です。:" + message);
            }
            // CWK2-0252PT2 修正開始
//            // CWK2-0084MA 修正開始
////            BaseDialog dialog = null;
////            // ダイアログを生成
////            dialog = BaseDialog.createDialog(this,
////                                             "配信ＳＶメッセージ",
////                                             null,
////                                             DialogConstants.BUTTON_KIND_OK,
////                                             DialogConstants.MESSAGE_KIND_WARNING,
////                                             ((AbstractCsMessage)message).getDialogMessageId(),
////                                             ((AbstractCsMessage)message).getDialogMessage());
//            SComCallBackDialog dialog = null;
//            dialog = SComCallBackDialog.createDialog(this,
//                    null,
//                    null,
//                    "配信ＳＶメッセージ",
//                    null,
//                    DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_WARNING,
//                    ((AbstractCsMessage)message).getDialogMessageId(),
//                    ((AbstractCsMessage)message).getDialogMessage());
//            // CWK2-0084MA 修正終了
//            // CWK2-0027FC,CWK2-0039FC 追加開始
////            // ダイアログを表示
////            dialog.show();
//            // 画面の中央に移動
//            dialog.setBounds(ClientUtil.getCenterRectangle(dialog.getWidth(), dialog.getHeight()));
//            // ダイアログを表示
//            dialog.showDialog();
//            // CWK2-0027FC,CWK2-0039FC 追加終了
            AbstractCsMessage responseMessage = (AbstractCsMessage)message;
            String alarmControl = null;

            // ダイアログ鳴動処理を起動する場合
            if (DialogRumblingManager.getInstance().isRumbling(responseMessage.getDialogMessageId())) {
                // 鳴動処理を起動
                startMacsAlarm();
                alarmControl = DIALOG_ID_ALARM_ON;
            }

            // ダイアログを生成
            SComCallBackDialog dialog = SComCallBackDialog.createDialog(this,
                                                                        this,
                                                                        alarmControl,
                                                                        "配信ＳＶメッセージ",
                                                                        null,
                                                                        DialogConstants.BUTTON_KIND_OK,
                                                                        DialogConstants.MESSAGE_KIND_WARNING,
                                                                        responseMessage.getDialogMessageId(),
                                                                        responseMessage.getDialogMessage());
            // 画面の中央に移動
            dialog.setBounds(ClientUtil.getCenterRectangle(dialog.getWidth(), dialog.getHeight()));
            // ダイアログを表示
            dialog.showDialog();
            // CWK2-0252PT2 修正終了

        //ＭＡＣＳ空調設定値異常配信電文
        } else if (message.getMessageId().equals(dialogMacsMes)) {
            if (MHH.isDebug()) {
                MHH.debug(" ＭＡＣＳ空調設定値異常配信電文です。:" + message);
            }
            // CWK2-0252PT2 修正開始
//            // 内部音を鳴らす
//            startMacsAlarm();
//            // CWK2-0084MA 修正開始
//            // ダイアログを生成
////            dialog = BaseDialog.createDialog(this,
////                                             "ＭＡＣＳ空調遠隔制御",
////                                             null,
////                                             DialogConstants.BUTTON_KIND_OK,
////                                             DialogConstants.MESSAGE_KIND_ERROR,
////                                             ((AbstractCsMessage)message).getDialogMessageId(),
////                                             ((AbstractCsMessage)message).getDialogMessage());
//            SComCallBackDialog dialog = null;
//            dialog = SComCallBackDialog.createDialog(this,
//                    this,
//                    DIALOG_ID_ALARM_ON,
//                    "ＭＡＣＳ空調遠隔制御",
//                    null,
//                    DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_ERROR,
//                    ((AbstractCsMessage)message).getDialogMessageId(),
//                    ((AbstractCsMessage)message).getDialogMessage());
//            // CWK2-0084MA 修正終了
//          // CWK2-0027FC,CWK2-0039FC 追加開始
////          // ダイアログを表示
////          dialog.show();
//          // 画面の中央に移動
//          dialog.setBounds(ClientUtil.getCenterRectangle(dialog.getWidth(), dialog.getHeight()));
//          // ダイアログを表示
//          dialog.showDialog();
//          // CWK2-0027FC,CWK2-0039FC 追加終了
          AbstractCsMessage responseMessage = (AbstractCsMessage)message;
          String alarmControl = null;

          // ダイアログ鳴動処理を起動する場合
          if (DialogRumblingManager.getInstance().isRumbling(responseMessage.getDialogMessageId())) {
              // 鳴動処理を起動
              startMacsAlarm();
              alarmControl = DIALOG_ID_ALARM_ON;
          }

          // ダイアログを生成
          SComCallBackDialog dialog = SComCallBackDialog.createDialog(this,
                                                                      this,
                                                                      alarmControl,
                                                                      "ＭＡＣＳ空調遠隔制御",
                                                                      null,
                                                                      DialogConstants.BUTTON_KIND_OK,
                                                                      DialogConstants.MESSAGE_KIND_ERROR,
                                                                      responseMessage.getDialogMessageId(),
                                                                      responseMessage.getDialogMessage());
          // 画面の中央に移動
          dialog.setBounds(ClientUtil.getCenterRectangle(dialog.getWidth(), dialog.getHeight()));
          // ダイアログを表示
          dialog.showDialog();
          // CWK2-0252PT2 修正終了

        // v3_2-35 変更開始
        // アラーム通知画面起動電文の場合
        //} else if (message.getMessageId().equals(alarmMes)) {
        //    if (MHH.isDebug()) {
        //        MHH.debug(" アラーム通知画面起動電文です。:" + message);
        //    }
        //    // アラーム通知画面起動処理を行います。
        //    getAlarmWindow(message);

        //  アラーム配信電文の場合
        } else if (message.getMessageId().equals(NoticeInfoPublishMes)) {
            if (MHH.isDebug()) {
                MHH.debug(" アラーム配信電文です。:" + message);
            }
            // アラーム通知管理起動処理を行います。
            getNoticeInfoPublishWindow(message);

            //  簡易しきい値配信電文の場合
        } else if (message.getMessageId().equals(thrhldPublishMes)) {
            if (MHH.isDebug()) {
                MHH.debug(" 簡易しきい値配信電文です。:" + message);
            }
            // アラーム通知管理起動処理を行います。
            getThrhldPublishWindow(message);

        // v3_2-35 変更開始

        } else if (message.getMessageId().equals(loadStartMes)) {
            if (MHH.isDebug()) {
                MHH.debug(" 初期ロード開始電文です。:" + message);
            }
            // 初期ロード対応電文処理を行います。
            startInitialLoad(message);
            // CWK2-0051 SP,CWK2-0052 SP 追加開始
            // 基本監視フラグが変更されたかどうかのチェックを行う
            if (checkKansiFlg(message)) {
                // メニューとダイアログの制御
                controlMenu();
                controlDialog();
            }
            // CWK2-0051 SP,CWK2-0052 SP 追加終了

        } else if (message.getMessageId().equals(loadEndMes)) {
            if (MHH.isDebug()) {
                MHH.debug(" 初期ロード終了電文です。:" + message);
            }
            // 初期ロード対応電文処理を行います。
            endInitialLoad(message);

        } else if (message.getMessageId().equals(gekijinMes)) {
            if (MHH.isDebug()) {
                MHH.debug(" 激甚フラグ対応電文です。:" + message);
            }
            // 激甚フラグ対応電文処理を行います。
            startGekijinProcess();
        } else {
          // 必要のない電文は使用しない。
            return;
        }

        message = null;
    }

    /**
     * <p>[概 要] 発生した監視イベント配列の通知を受けます。</p>
     * <p>[詳 細] 監視イベント配列で null または length = 0 を通知することはありません。
     *            必ず 0 < length となります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 監視イベント
     */
    public void monitoringEventDispatched(MonitoringEvent[] event) {

        if (MHH.isDebug()) {
            MHH.debug("監視情報管理からのイベントの通知 start");
        }
        for (int i = 0; i < event.length; i++) {
            if (MHH.isDebug()) {
                MHH.debug(i + "件目のイベントID = " + event[i].getId());
            }
            try {

                // イベントIDを判定
                switch (event[i].getId()) {

                    // 非同期警報受信通知の場合
                    case MonitoringEvent.ASYNC_ALARM:

                    // 状態変化受信イベント通知の場合
                    case MonitoringEvent.STATE_CHANGE_ALARM:

                    // 警報マスク設定フラグ変更通知の場合
                    case MonitoringEvent.KEIHO_MSK_CHANGE:

                    // 多発マスク設定イベント通知の場合
                    case MonitoringEvent.MASK_ON:

                    // 多発マスク解除イベント通知の場合
                    case MonitoringEvent.MASK_OFF:

                    // 共有警報受信イベント通知の場合
                    case MonitoringEvent.COMMON_ALARM:

                    // 警報確認通知の場合
                    case MonitoringEvent.ALARM_CONFIRMED:

                    //CW22-0224SI 追加開始
                    // 非同期ビル停電管理電文受信通知の場合
                    case MonitoringEvent.ASYNC_POWERFAIL:

                    // 停電確認通知の場合
                    case MonitoringEvent.POWERFAIL_CONFIRMED:
                    //CW22-0224SI 追加終了
                        executeAlarmCacheProcess();
                        return;

                    default:
                    break;
                }
            } catch (Exception e) {
                writeFatalErrorLog("LZ00104", e);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("監視情報管理からのイベントの通知 end");
        }
    }

    /**
     * <p>[概 要] 監視情報管理よりメッセージ受信通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 監視情報管理から送られてくる非同期警報
     */
    public void monitoringEventDispatched(MonitoringEvent event) {

        long startTime = 0;
        long endTime = startTime;

        if (MHH.isDebug()) {
            startTime = new Date().getTime();
            MHH.debug("監視情報管理からのイベントの通知 start");
            MHH.debug("イベントID = " + event.getId());
        }
        try {
            // イベントIDを判定
            switch (event.getId()) {

                // 非同期警報受信通知の場合
                case MonitoringEvent.ASYNC_ALARM:

                // 状態変化受信イベント通知の場合
                case MonitoringEvent.STATE_CHANGE_ALARM:

                // 警報マスク設定フラグ変更通知の場合
                case MonitoringEvent.KEIHO_MSK_CHANGE:

                // 多発マスク設定イベント通知の場合
                case MonitoringEvent.MASK_ON:

                // 多発マスク解除イベント通知の場合
                case MonitoringEvent.MASK_OFF:

                // 共有警報受信イベント通知の場合
                case MonitoringEvent.COMMON_ALARM:

                // 警報確認通知の場合
                case MonitoringEvent.ALARM_CONFIRMED:
                    executeAlarmCacheProcess();
                    break;

                default:
            }
        } catch (Exception e) {
            writeFatalErrorLog("LZ00104", e);
        } finally {
            if (MHH.isDebug()) {
                endTime = new Date().getTime();
                MHH.debug("監視情報管理からのイベントの通知 end");
                MHH.debug("処理時間: " + (endTime - startTime) + "(ms)");
            }
        }
    }

    /**
     * <p>[概 要] ユーザー識別ダイアログが閉じられると実行されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void closeUserDistingDialog() {
        // CWK2-0084MA 修正開始
//        // ユーザ識別ボタンを活性化
//        getUserDistingButton().setEnabled(true);
        if (SwingUtilities.isEventDispatchThread()) {

            // ユーザ識別ボタンを活性化
            getUserDistingButton().setEnabled(true);
        } else {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        // ユーザ識別ボタンを活性化
                        getUserDistingButton().setEnabled(true);
                    }
                });
            } catch (InterruptedException e) {

                // 対応する必要はありません
            } catch (InvocationTargetException e) {

                // 対応する必要はありません
            }
        }
        // CWK2-0084MA 修正終了
        // ユーザ一覧テーブルのデータの消去
        getUserDistingTable(null).removeAllData();
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static MenuIndicatorCL getInstance() {

        // インスタンスが作成されていなければ新たに作成する。
        if (thisInstance == null) {
            MenuIndicatorCL.thisInstance = new MenuIndicatorCL();
        }
        return thisInstance;
    }

    /**
     * <p>[概 要] 警報キャッシュからビル情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void getBillInfoFromAlarmCache() {

        try {
            if (MHH.isDebug()) {
                MHH.debug("警報キャッシュ取得処理 start");
            }
            // 全ビルの発生中警報情報を取得する警報キャッシュの参照処理のオブジェクトを生成
            MenuIndicatorAlarmCacheReader reader = new MenuIndicatorAlarmCacheReader();

            // 警報キャッシュマネージャを取得
            AlarmCacheManager manager = AlarmCacheManager.getInstance();

            // 警報キャッシュから情報取得
            List alarmCacheInfo = (List) manager.readCache(reader, null);
            // 警報キャッシュからビル情報を取得の参照処理を実行
            alarmCacheBillInfoList = (List)alarmCacheInfo.get(BILL_INFO_INDEX);
            // 警報キャッシュから多発マスクフラグ情報を取得の参照処理を実行
            alarmCacheManyMaskInfoList = (List)alarmCacheInfo.get(MANY_MASK_INFO_INDEX);

        } catch (AlarmCacheException e) {
            writeFatalErrorLog("LZ00104", e);

        } finally {
            if (MHH.isDebug()) {
                MHH.debug("警報キャッシュ取得処理 end");
            }
        }
    }


    /**
     * <p>[概 要] 多発マスク設定件数を警報種別ごとに集計します。</p>
     * <p>[詳 細] 集計する警報種別は、SMJ・MJ・停電・MNです。<br>
     * <p>[備 考] 特にありません。</p>
     */
    private void getManyMaskSummary() {

        // 現在の多発警報マスク情報を初期化
        manyMaskSummary[MASK_INDEX_SMJ] = 0;
        manyMaskSummary[MASK_INDEX_MJ]  = 0;
        manyMaskSummary[MASK_INDEX_POW] = 0;
        manyMaskSummary[MASK_INDEX_MN]  = 0;

        if (!alarmCacheManyMaskInfoList.isEmpty()) {
            // ビルの数だけループ
            for (int i = 0; i < alarmCacheManyMaskInfoList.size(); i++) {

                // 多発警報マスク情報
                ManyAlarmMaskInfo maskInfo = (ManyAlarmMaskInfo) alarmCacheManyMaskInfoList.get(i);

                // 警報種別ごとに集計する
                if (maskInfo.getKeihousbtCd() == KeihouSbtCdConstants.SMJ) {
                    // SMJの場合
                    manyMaskSummary[MASK_INDEX_SMJ] += 1;

                } else if (maskInfo.getKeihousbtCd() == KeihouSbtCdConstants.MJ) {
                    // MJの場合
                    manyMaskSummary[MASK_INDEX_MJ] += 1;

                } else if (maskInfo.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
                    // 停電の場合
                    manyMaskSummary[MASK_INDEX_POW] += 1;

                } else if (maskInfo.getKeihousbtCd() == KeihouSbtCdConstants.MN) {
                    // MNの場合
                    manyMaskSummary[MASK_INDEX_MN] += 1;
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("多発警報マスク集計結果：ＳＭＪ = " + manyMaskSummary[MASK_INDEX_SMJ]
                                             + ",ＭＪ = " + manyMaskSummary[MASK_INDEX_MJ]
                                             + ",停電 = " + manyMaskSummary[MASK_INDEX_POW]
                                             + ",ＭＮ = " + manyMaskSummary[MASK_INDEX_MN]);
        }
    }

    /**
     * <p>[概 要] 故障発生通知インジケータの点灯状態を決定するための、異常パターンを返します。</p>
     * <p>[詳 細] 点灯状態を表す戻り値は以下のようになります。<br>
     * 異常１：ＳＭＪ警報発生中<br>
     * 異常２：ＭＪ警報発生中<br>
     * 異常３：ＭＮ警報発生中<br>
     * 異常４：多発マスク設定警報のみ発生<br>
     * 正常：異常発生なし<br>
     * 優先度は次のとおりです<br>
     * 異常１＞異常２＞異常３＞正常</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setTroubleIndicatorBlinkDiv() {

        // 異常１発生フラグ
        boolean trouble1 = false;
        // 異常２発生フラグ
        boolean trouble2 = false;
        // 異常３発生フラグ
        boolean trouble3 = false;

        // 発生中警報の集計情報
        int smjCnt = 0;
        int mjCnt = 0;
        int mnCnt = 0;

        if (!alarmCacheBillInfoList.isEmpty()) {
            // ビルの数だけループ
            for (int i = 0; i < alarmCacheBillInfoList.size(); i++) {

                // ビル情報
                BillInfo billInfo = (BillInfo) alarmCacheBillInfoList.get(i);
                // 発生中警報情報
                UdgenAlarmInfo udgenAlarmInfo = billInfo.getUdgenAlarmInfo();

                // 集計
                smjCnt += udgenAlarmInfo.getSmjMnCnt();
                mjCnt  += udgenAlarmInfo.getMjMnCnt();
                mnCnt  += udgenAlarmInfo.getMnMnCnt();

                /*
                 * 異常１発生の判定
                 */
                if (smjCnt > manyMaskSummary[MASK_INDEX_SMJ]) {
                    // SMJの発生警報件数が多発警報マスクのSMJより多い場合
                    trouble1 = true;
                    break;
                }

                /*
                 * 異常２発生の判定
                 */
                if (!trouble2 && mjCnt > manyMaskSummary[MASK_INDEX_MJ]) {
                    // 異常２発生フラグがたっていない場合
                    trouble2 = true;
                }

                /*
                 * 異常３発生の判定
                 */
                if (!trouble3 && mnCnt > manyMaskSummary[MASK_INDEX_MN]) {
                    // 異常３発生フラグがたっていない場合
                    trouble3 = true;
                }
            }
        }


        /*
         * アイコンの設定
         */
        if (trouble1) {
            // 異常１発生
            getTroubleIndicator().setLightupIcon(ICON_TRBLISSUE_SMJ[0]);
            getTroubleIndicator().setBlackoutIcon(ICON_TRBLISSUE_SMJ[1]);
            getTroubleIndicator().setBlinkFlg(true);

        } else if (trouble2) {
            // 異常２発生
            getTroubleIndicator().setBlinkFlg(false);
            getTroubleIndicator().setIcon(ICON_TRBLISSUE_MJ[0]);

        } else if (trouble3) {
            // 異常３発生
            getTroubleIndicator().setBlinkFlg(false);
            getTroubleIndicator().setIcon(ICON_TRBLISSUE_MN[0]);

        } else if ((manyMaskSummary[MASK_INDEX_SMJ]
                   + manyMaskSummary[MASK_INDEX_MJ]
                   + manyMaskSummary[MASK_INDEX_MN]) > 0) {
            // 異常４発生
            getTroubleIndicator().setBlinkFlg(false);
            getTroubleIndicator().setIcon(ICON_TRBLISSUE_MASK[0]);

        } else {
            // 正常
            getTroubleIndicator().stop();
        }
    }

    /**
     * <p>[概 要] 停電発生通知インジケータの点灯状態を決定するための、異常パターンを返します。</p>
     * <p>[詳 細] 点灯状態を表す戻り値は以下のようになります。<br>
     * 異常１：停電警報発生中<br>
     * 異常２：多発マスク設定警報のみ発生<br>
     * 正常：異常発生なし<br>
     * 優先度は次のとおりです<br>
     * 異常１＞異常２＞正常</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setPowerFailIndicatorBlinkDiv() {

        // 異常１発生フラグ
        boolean trouble1 = false;

        // 発生中警報の集計情報
        int powFailCnt = 0;

        if (!alarmCacheBillInfoList.isEmpty()) {
            // ビルの数だけループ
            for (int i = 0; i < alarmCacheBillInfoList.size(); i++) {

                // ビル情報
                BillInfo billInfo = (BillInfo) alarmCacheBillInfoList.get(i);
                // 発生中警報情報
                UdgenAlarmInfo udgenAlarmInfo = billInfo.getUdgenAlarmInfo();

                powFailCnt += udgenAlarmInfo.getPowerFailMnCnt();
                powFailCnt += udgenAlarmInfo.getPowerFailComCnt();

                /*
                 * 異常１発生の判定
                 */
                if (powFailCnt > manyMaskSummary[MASK_INDEX_POW]) {
                    // 最優先警報フラグがたった場合

                    trouble1 = true;
                    break;
                }
            }
        }

        /*
         * アイコンの設定
         */
        if (trouble1) {
            // 異常１発生
            getPowerfailIndicator().setIcon(ICON_POWERFAIL_TROUBLE[0]);

        //v2_2-18 削除開始
        //} else if (manyMaskSummary[MASK_INDEX_POW] > 0) {
        //    // 異常２発生
        //    getPowerfailIndicator().setIcon(ICON_POWERFAIL_MASK[0]);
        //v2_2-18 削除終了

        } else {
            // 正常
            getPowerfailIndicator().stop();
        }
    }

    /**
     * <p>[概 要] 通信異常発生通知インジケータの点灯状態を決定するための、異常パターンを返します。</p>
     * <p>[詳 細] 点灯状態を表す戻り値は以下のようになります。<br>
     * 異常：通信異常警報発生中<br>
     * 正常：異常発生なし<br>
     * 優先度は次のとおりです<br>
     * 異常＞正常</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setCommIndicatorBlinkDiv() {

        // 異常発生フラグ
        boolean trouble = false;

        if (!alarmCacheBillInfoList.isEmpty()) {
            // ビルの数だけループ
            for (int i = 0; i < alarmCacheBillInfoList.size(); i++) {

                // ビル情報
                BillInfo billInfo = (BillInfo) alarmCacheBillInfoList.get(i);
                // 発生中警報情報
                UdgenAlarmInfo udgenAlarmInfo = billInfo.getUdgenAlarmInfo();

                /*
                 * 異常発生の判定
                 */
                if (udgenAlarmInfo.getCommTrblMnCnt() >= 1
                        || udgenAlarmInfo.getCommTrblComCnt() >= 1) {
                    // 最優先警報フラグがたった場合

                    trouble = true;
                    break;
                }
            }
        }

        /*
         * アイコンの設定
         */
        if (trouble) {
            // 異常発生
            getCommIndicator().setIcon(ICON_COMM_TROUBLE[0]);

        } else {
            // 正常
            getCommIndicator().stop();
        }
    }

    /**
     * <p>[概 要] Ｂ系（簡易ＲＥ）警報発生通知インジケータの点灯状態を決定するための、異常パターンを返します。</p>
     * <p>[詳 細] 点灯状態を表す戻り値は以下のようになります。<br>
     * 異常１：ＳＭＪ（Ｂ系）警報発生中<br>
     * 異常２：ＭＪ（Ｂ系）警報発生中<br>
     * 異常３：停電警報（Ｂ系）警報発生中<br>
     * 異常４：ＭＮ（Ｂ系）警報発生中<br>
     * 正常：異常発生なし<br>
     * 優先度は次のとおりです<br>
     * 異常１＞異常２＞異常３＞異常４＞正常</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setBkIndicatorBlinkDiv() {

        // Ｂ系（簡易ＲＥ）警報インジケータが動作可能か判定
        if (comInfo.getUserKbnCd() != UserDivCdConstants.CUSTOMER_USER) {
            // 区分コードがお客様端末でないときのみ実行

            // 異常１発生フラグ
            boolean trouble1 = false;
            // 異常２発生フラグ
            boolean trouble2 = false;
            // 異常３発生フラグ
            boolean trouble3 = false;
            // 異常４発生フラグ
            boolean trouble4 = false;

            if (!alarmCacheBillInfoList.isEmpty()) {
                // ビルの数だけループ
                for (int i = 0; i < alarmCacheBillInfoList.size(); i++) {

                    // ビル情報
                    BillInfo billInfo = (BillInfo) alarmCacheBillInfoList.get(i);
                    // 発生中警報情報
                    UdgenAlarmInfo udgenAlarmInfo = billInfo.getUdgenAlarmInfo();

                    /*
                     * 異常１発生の判定
                     */
                    if (udgenAlarmInfo.getMjBCnt() >= 1) {
                        // 最優先警報フラグがたった場合

                        trouble1 = true;
                        break;
                    }

                    /*
                     * 異常２発生の判定
                     */
                    if (!trouble2 && (udgenAlarmInfo.getCommTrblBCnt() >= 1)) {
                        // 異常２発生フラグがたっていない場合

                        trouble2 = true;
                    }

                    /*
                     * 異常３発生の判定
                     */
                    if (!trouble3 && !trouble2 && (udgenAlarmInfo.getPowerFailBCnt() >= 1)) {
                        // 異常３発生フラグがたっていない、及び優先度の高い警報が発生していない場合

                        trouble3 = true;
                    }

                    /*
                     * 異常４発生の判定
                     */
                    if (!trouble4 && !trouble3 && !trouble2 && (udgenAlarmInfo.getMnBCnt() >= 1)) {
                        // 異常４発生フラグがたっていない、及び優先度の高い警報が発生していない場合

                        trouble4 = true;
                    }
                }
            }

            /*
             * アイコンの設定
             */
            if (trouble1) {
                // 異常１発生
                getBkIndicator().setIcon(ICON_BK_MJ[0]);

            } else if (trouble2) {
                // 異常２発生
                getBkIndicator().setIcon(ICON_BK_COMM[0]);

            } else if (trouble3) {
                // 異常３発生
                getBkIndicator().setIcon(ICON_BK_POWERFAIL[0]);

            } else if (trouble4) {
                // 異常４発生
                getBkIndicator().setIcon(ICON_BK_MN[0]);
            } else {
                // 正常
                getBkIndicator().stop();
            }
        }
    }


    /**
     * <p>[概 要] 蓄電池放電・充電警報発生通知インジケータの点灯状態を決定するための、異常パターンを返します。</p>
     * <p>[詳 細] 点灯状態を表す戻り値は以下のようになります。<br>
     * 異常１：蓄電池放電警報発生中<br>
     * 異常２：蓄電池充電警報発生中<br>
     * 正常：異常発生なし<br>
     * 優先度は次のとおりです<br>
     * 異常１＞異常２＞正常</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setAccumuIndicatorBlinkDiv() {

        // 異常１発生フラグ
        boolean trouble1 = false;
        // 異常２発生フラグ
        boolean trouble2 = false;

        if (!alarmCacheBillInfoList.isEmpty()) {
            // ビルの数だけループ
            for (int i = 0; i < alarmCacheBillInfoList.size(); i++) {

                // ビル情報
                BillInfo billInfo = (BillInfo) alarmCacheBillInfoList.get(i);
                // 発生中警報情報
                UdgenAlarmInfo udgenAlarmInfo = billInfo.getUdgenAlarmInfo();

                /*
                 * 異常１発生の判定
                 */
                if (udgenAlarmInfo.getAccumuDischgCnt() >= 1) {
                    // 最優先警報フラグがたった場合

                    trouble1 = true;
                    break;
                }

                /*
                 * 異常２発生の判定
                 */
                if (!trouble2 && (udgenAlarmInfo.getAccumuChgCnt() >= 1)) {
                    // 異常２発生フラグがたっていない場合

                    trouble2 = true;
                }
            }
        }

        /*
         * アイコンの設定
         */
        if (trouble1) {
            // 異常１発生
            getAccumIndicator().setIcon(ICON_STRGBAT_DISCHARGE[0]);

        } else if (trouble2) {
            // 異常２発生
            getAccumIndicator().setIcon(ICON_STRGBAT_CHARGE[0]);

        } else {
            // 正常
            getAccumIndicator().stop();
        }
    }

    /**
     * <p>[概 要] 警報マスク設定インジケータの点灯状態を決定するための、異常パターンを返します。</p>
     * <p>[詳 細] 点灯状態を表す戻り値は以下のようになります。<br>
     * 異常：警報マスク設定あり<br>
     * 正常：異常発生なし<br>
     * 優先度は次のとおりです<br>
     * 異常＞正常</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setMaskIndicatorBlinkDiv() {

        // ユーザ区分コード が お客様ユーザ の場合は 処理を行わない
        if (comInfo.getUserKbnCd() == UserDivCdConstants.CUSTOMER_USER) {
            return;
        }

        // 警報マスク設定フラグ
        boolean trouble = false;

        if (!alarmCacheBillInfoList.isEmpty()) {
            // ビルの数だけループ
            for (int i = 0; i < alarmCacheBillInfoList.size(); i++) {

                // ビル情報
                BillInfo billInfo = (BillInfo) alarmCacheBillInfoList.get(i);

                /*
                 * 警報マスク設定の判定
                 */
                if (billInfo.getKeihoMskSetupFlg() > 0) {
                    // 警報マスク設定フラグがたった場合

                    trouble = true;
                    break;
                }
            }
        }

        /*
         * アイコンの設定
         */
        if (trouble) {
            // 異常発生
            getMaskIndicator().setIcon(ICON_ALARM_MASK_TROUBLE[0]);

        } else {
            // 正常
            getMaskIndicator().stop();
        }
    }

    /**
     * <p>[概 要] エンジン状態インジケータの点灯状態を決定するための、異常パターンを返します。</p>
     * <p>[詳 細] 点灯状態を表す戻り値は以下のようになります。<br>
     * 異常１：エンジン運転警報発生中<br>
     * 異常２：エンジン故障警報発生中<br>
     * 正常：異常発生なし<br>
     * 優先度は次のとおりです<br>
     * 異常１＞異常２＞正常</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setEngIndicatorBlinkDiv() {

        // 異常１発生フラグ
        boolean trouble1 = false;
        // 異常２発生フラグ
        boolean trouble2 = false;

        if (!alarmCacheBillInfoList.isEmpty()) {
            // ビルの数だけループ
            for (int i = 0; i < alarmCacheBillInfoList.size(); i++) {

                // ビル情報
                BillInfo billInfo = (BillInfo) alarmCacheBillInfoList.get(i);
                // 発生中警報情報
                UdgenAlarmInfo udgenAlarmInfo = billInfo.getUdgenAlarmInfo();

                /*
                 * 異常１発生の判定
                 */
                if (udgenAlarmInfo.getEngTrblCnt() >= 1
                        || udgenAlarmInfo.getEngTrblComCnt() >= 1) {
                    // 最優先警報フラグがたった場合

                    trouble1 = true;
                    break;
                }

                /*
                 * 異常２発生の判定
                 */
                if (!trouble2 && (udgenAlarmInfo.getEngOpeCnt() >= 1
                        || udgenAlarmInfo.getEngOpeComCnt() >= 1)) {
                    // 異常２発生フラグがたっていない場合

                    trouble2 = true;
                }
            }
        }

        /*
         * アイコンの設定
         */
        if (trouble1) {
            // 異常１発生
            getEngIndicator().setIcon(ICON_ENGINE_TROUBLE[0]);

        } else if (trouble2) {
            // 異常２発生
            getEngIndicator().setIcon(ICON_ENGINE_OPERATION[0]);

        } else {
            // 正常
            getEngIndicator().stop();
        }
    }

    /**
     * <p>[概 要] 警報確認詳細待ちインジケータの点灯状態を決定するための、異常パターンを返します。</p>
     * <p>[詳 細] 点灯状態を表す戻り値は以下のようになります。<br>
     * 異常１：ＳＭＪ警報の未確認警報詳細画面表示待ち発生<br>
     * 異常２：ＳＭＪ警報以外の未確認警報詳細画面表示待ち発生<br>
     * 正常：異常発生なし<br>
     * 優先度は次のとおりです<br>
     * 異常１＞異常２＞正常</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setUnconfirmedIndicatorBlinkDiv() {

        // 未確認情報インジケータが動作可能であるかを判定
        if (confirmInfoDispFlg) {
            // 未確認情報インジケータが動作可能である場合のみ実行

            // 異常１発生フラグ
            boolean trouble1 = false;
            // 異常２発生フラグ
            boolean trouble2 = false;

            if (!alarmCacheBillInfoList.isEmpty()) {
                // ビルの数だけループ
                for (int i = 0; i < alarmCacheBillInfoList.size(); i++) {

                    // ビル情報リストからビル１件分の情報を取得
                    BillInfo billInfo = (BillInfo)alarmCacheBillInfoList.get(i);

                    if (billInfo.getBillId().equals(popUpBillId)) {

                        // デバッグログ出力
                        if (MHH.isDebug()) {
                            MHH.debug("未確認警報の集計中に除外対象ビルIDを検出しました ビルID => " + popUpBillId);
                        }
                        // 警報確認詳細画面に表示されている情報は対象外とする。
                        continue;
                    }

                    // 未確認警報情報を取得
                    UnconfirmedArmInfo unConfirmAlarm = billInfo.getUnconfirmedArmInfo();

                    /*
                     * 異常１発生の判定
                     */
                    if (unConfirmAlarm.getSmjGenCnt() >= 1
                            || unConfirmAlarm.getSmjRestCnt() >= 1) {
                        // 最優先警報フラグがたった場合

                        trouble1 = true;
                        break;
                    }

                    /*
                     * 異常２発生の判定
                     */
                    //CW22-0224SI 変更終了
                    //if (!trouble2
                    //        && (unConfirmAlarm.getMjGenCnt() >= 1
                    //                || unConfirmAlarm.getMnGenCnt() >= 1
                    //                || unConfirmAlarm.getStGenCnt() >= 1
                    //                || unConfirmAlarm.getCommtrblGenCnt() >= 1
                    //                || unConfirmAlarm.getPowerfailGenCnt() >= 1
                    //                || unConfirmAlarm.getMjRestCnt() >= 1
                    //                || unConfirmAlarm.getMnRestCnt() >= 1
                    //                || unConfirmAlarm.getStRestCnt() >= 1
                    //                || unConfirmAlarm.getCommtrblRestCnt() >= 1
                    //                || unConfirmAlarm.getPowerfailRestCnt() >= 1)) {
                    if (!trouble2
                                && (unConfirmAlarm.getMjGenCnt() >= 1
                                        || unConfirmAlarm.getMnGenCnt() >= 1
                                        || unConfirmAlarm.getStGenCnt() >= 1
                                        || unConfirmAlarm.getCommtrblGenCnt() >= 1
                                        || unConfirmAlarm.getMjRestCnt() >= 1
                                        || unConfirmAlarm.getMnRestCnt() >= 1
                                        || unConfirmAlarm.getStRestCnt() >= 1
                                        || unConfirmAlarm.getCommtrblRestCnt() >= 1)) {
                     //CW22-0224SI 変更終了
                        // 異常２発生フラグがたっていない場合

                        trouble2 = true;
                    }
                }
            }
            /*
             * アイコンの設定
             */
            if (trouble1) {
                // 異常１発生
                getUnConfirmedIndicator().setLightupIcon(ICON_NCONFIRM_SMJ[0]);
                getUnConfirmedIndicator().setBlackoutIcon(ICON_NCONFIRM_SMJ[1]);
                getUnConfirmedIndicator().setBlinkFlg(true);

            } else if (trouble2) {
                // 異常２発生
                getUnConfirmedIndicator().setBlinkFlg(false);
                getUnConfirmedIndicator().setIcon(ICON_NCONFIRM_OTHER[0]);

            } else {
                // 正常
                getUnConfirmedIndicator().stop();
            }
        }
    }

    /**
     * <p>[概 要] パトランプを点灯させるための未確認情報の集計データを返します。</p>
     * <p>[詳 細] 未確認警報情報の合計を警報情報ごとに合計を計算します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認情報集計データ
     */
    private long[] getUnconfirmedSummary() {
        // 未確認警報情報一時格納配列
        long[] patliteData = {0, 0, 0, 0, 0, 0, 0};

        if (!alarmCacheBillInfoList.isEmpty()) {
            // ビルの数だけループ
            for (int i = 0; i < alarmCacheBillInfoList.size(); i++) {

                // ビル情報リストからビル１件分の情報を取得
                BillInfo billInfo = (BillInfo)alarmCacheBillInfoList.get(i);
                // 未確認警報情報を取得
                UnconfirmedArmInfo unConfirmAlarm = billInfo.getUnconfirmedArmInfo();

                // SMJ(発生)です。0
                patliteData[0] += unConfirmAlarm.getSmjGenCnt();
                // MJ(発生)です。 1
                patliteData[1] += unConfirmAlarm.getMjGenCnt();
                // MN(発生)です。 2
                patliteData[2] += unConfirmAlarm.getMnGenCnt();
                // ST(発生)です。 3
                patliteData[3] += unConfirmAlarm.getStGenCnt();
                // 通信異常(発生)です。 4
                patliteData[4] += unConfirmAlarm.getCommtrblGenCnt();
                // 停電(発生)です。 5
                patliteData[5] += unConfirmAlarm.getPowerfailGenCnt();
                // SMJ(復旧)です。 6
                patliteData[6] += unConfirmAlarm.getSmjRestCnt();
                // MJ(復旧)です。 6
                patliteData[6] += unConfirmAlarm.getMjRestCnt();
                // MN(復旧)です。 6
                patliteData[6] += unConfirmAlarm.getMnRestCnt();
                // ST(復旧)です。 6
                patliteData[6] += unConfirmAlarm.getStRestCnt();
                // 通信異常(復旧)です。 6
                patliteData[6] += unConfirmAlarm.getCommtrblRestCnt();
                // 停電(復旧)です。 6
                patliteData[6] += unConfirmAlarm.getPowerfailRestCnt();
            }

            if (MHH.isDebug()) {
                StringBuffer sb = new StringBuffer();
                sb.append("【未確認警報情報の件数】：");
                sb.append("SMJ(発生) = ").append(patliteData[0]).append(", ");
                sb.append("MJ(発生) = ").append(patliteData[1]).append(", ");
                sb.append("MN(発生) = ").append(patliteData[2]).append(", ");
                sb.append("ST(発生) = ").append(patliteData[3]).append(", ");
                sb.append("通信異常(発生) = ").append(patliteData[4]).append(", ");
                sb.append("停電(発生) = ").append(patliteData[5]).append(", ");
                sb.append("復旧 = ").append(patliteData[6]).append(", ");
                MHH.debug(sb.toString());
            }

        }
        return patliteData;
    }

    /**
     * <p>[概 要] パトランプ動作命令を作成し、ＶＢアプリケーションにパトランプの動作を依頼します。</p>
     * <p>[詳 細] 前回実行時の警報キャッシュ情報と新しい警報キャッシュ情報の要素ごとの差分を取ります。<br>
     * 最新情報から前回情報を引いた結果が正であればＶＢ引渡しパラメータには"1"を設定します。負であれば"0"を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void executePatlite() {

        if (MHH.isDebug()) {
            MHH.debug("パトランプ点灯処理 start");
        }
        // 最新の情報を取得
        long[] newAlarmCacheData = getUnconfirmedSummary();
        // 最新情報と前回情報の差分を求める
        StringBuffer vbParam = new StringBuffer();
        for (int i = 0; i < newAlarmCacheData.length; i++) {
            // 最新の情報から前回の情報を引く
            vbParam.append((newAlarmCacheData[i] - oldAlarmCacheData[i]) >= 1 ? "1" : "0");
        }

        // 情報を更新
        oldAlarmCacheData = newAlarmCacheData;

        // 電文格納領域に設定します。
        String[] param = {vbParam.toString()};
        TelegramBuffer.getInstance().putValue(param);

        if (MHH.isDebug()) {
            StringBuffer sb = new StringBuffer();
            sb.append("パラメータ={")
              .append(param[0]).append("}");
            MHH.debug(sb.toString());
            MHH.debug("パトランプ点灯処理 end");
        }
    }

    /**
     * <p>[概 要] 激甚フラグをチェックしボタンの活性化／非活性化を制御します。</p>
     * <p>[詳 細] 接続先OPC区分を判断し、激甚切り替えメニューアイテム及び、激甚切り戻しメニューアイテムの活性化制御を行ないます</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void chkGekijin() {

        int iGekijinFlg = -1;
        // OPC識別CDを判断し激甚フラグを返す
        switch (Integer.parseInt(comInfo.getConnOpcKbn())) {

            // 東の場合は東OPC激甚フラグを返す。
            case OpsSbtCdConstants.EAST:
                iGekijinFlg =  comInfo.getEastOpcSvreFlag();
                break;

            // 西の場合は西OPC激甚フラグを返す。
            case OpsSbtCdConstants.WEST:
                iGekijinFlg =  comInfo.getWestOpcSvreFlag();
                break;

            // 東西のどちらでもない場合、-1を返す。
            default:
        }
        getSvreChangeMenu().setEnabled(iGekijinFlg == GekijinFlgConstants.USUALLY_OPERATION && !isOpenGekijinChange);
        getReChangeMenu().setEnabled(iGekijinFlg == GekijinFlgConstants.RETURN_RECEIPT && !isOpenGekijinReturn);
    }

    /**
     * <p>[概 要] 内部音変更通知ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void showBuzzerDialog() {
        // ダイアログを生成
       InfoDispDialog infoDialog = InfoDispDialog.createDialog(this,
                                                               FUNCTION_NAME,
                                                               null,
                                                               DialogConstants.MESSAGE_KIND_INFORMATION,
                                                               "LI01004");
       // CWK2-0027FC,CWK2-0039FC 追加開始
       // 画面の中央に移動
       infoDialog.setBounds(ClientUtil.getCenterRectangle(infoDialog.getWidth(), infoDialog.getHeight()));
       // CWK2-0027FC,CWK2-0039FC 追加終了
       // ダイアログを表示
       infoDialog.showDialog();
    }

    /**
     * <p>[概 要] 指定されたビルID以外の情報で未確認警報インジケータを点滅させます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 警報確認詳細画面の起動／終了、ビルの変更の契機で実行されます。</p>
     * @param billId 警報キャッシュからの取得対象外とするビルID
     */
    public void receiveAlarmConfirmDispNotice(String billId) {

        // デバッグログ出力
        if (MHH.isDebug()) {
            MHH.debug("警報確認詳細から受け取ったビルID：" + billId);
        }

        // 警報確認詳細画面で表示されているビルのビルIDを更新
        popUpBillId = billId;

        // 警報キャッシュからビル情報を取得します。
        getBillInfoFromAlarmCache();

        // 未確認情報インジケータの動作フラグ設定
        setUnconfirmedIndicatorBlinkDiv();
    }

    /**
     * <p>[概 要] パス接続判定用の区分を返します。</p>
     * <p>[詳 細] 両パス接続、片パス接続の東監視端末、片パス接続の西監視端末を判定して区分を返します。</p>
     * <p>[備 考] 条件に合致しない場合は、接続先OPC区分を返します。</p>
     * <p>[履 歴] CWK2-0226PT対応により追加。</p>
     * @return 接続区分
     */
    private int getPathConnectKbn() {

        // 通信クライアントオブジェクト
        CommunicationClient comClient = CommunicationClient.getInstance();

        if (isAllPathConnect()) {
            // 両パス
            return OPC_KBN_ALL;

        } else if (!isAllPathConnect() && comClient.isConnected(OpsSbtCdConstants.EAST)) {
            // 片パス東OPC接続
            return  OPC_KBN_EAST;

        } else if (!isAllPathConnect() && comClient.isConnected(OpsSbtCdConstants.WEST)) {
            // 片パス西OPC接続
            return OPC_KBN_WEST;

        } else {
            return Integer.parseInt(comInfo.getConnOpcKbn());
        }
    }

    /**
     * <p>[概 要] 東西両側パス接続端末であるかを返します。</p>
     * <p>[詳 細] ユーザー区分、県域支店コードを元に判断します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0226PT対応により追加。</p>
     * @return 両側パス接続である場合 true 片側パス接続である場合 false
     */
    private boolean isAllPathConnect() {

        // 両パス接続の場合
        if (((comInfo.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                || comInfo.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                || comInfo.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                && comInfo.getSitenCd() == null)
            || comInfo.getUserKbnCd() == UserDivCdConstants.CUSTOMER_USER) {

            return true;
        // （東・西）片パス接続の場合
        } else {
            return false;
        }
    }

    /**
     * <p>[概 要] 個別監視フラグが変更されたかどうかの判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0051 SP,CWK2-0052 SP 対応により追加。</p>
     * @param csMessage 電文情報
     * @return 個別監視フラグが変更された場合 true, 変更されなかった場合 false
     */
    private boolean checkKansiFlg(ICsMessage csMessage) {

        boolean checker = false;
        InitialLoadingStartBO bo = (InitialLoadingStartBO) csMessage;

        int oldKansiFlg = kansiFlg;
        int newKansiFlg = bo.getKansiFlg();

        setKansiFlg(newKansiFlg);

        if (oldKansiFlg != newKansiFlg) {
            checker = true;
        }

        if (MHH.isDebug()) {
            MHH.debug("個別監視フラグの状態（旧） = " + oldKansiFlg);
            MHH.debug("個別監視フラグの状態（新） = " + newKansiFlg);
            MHH.debug("監視フラグ変更の状態       = " + checker);
        }

        return checker;
    }

    /**
     * <p>[概 要] 個別監視フラグの設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0051 SP,CWK2-0052 SP 対応により追加。</p>
     * @param newKansiFlg 個別監視フラグ
     */
    private void setKansiFlg(int newKansiFlg) {
        kansiFlg = newKansiFlg;
    }

    /**
     * <p>[概 要] メニューの制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0051 SP 対応により追加。</p>
     */
    private void controlMenu() {

        boolean target = checkTerminal();

        if (MHH.isDebug()) {
            MHH.debug("判定結果   = " + target);
        }

        // 基本監視の場合
        if (target && kansiFlg == KansiFlagConstants.BASIC) {

            // MenuItem を非活性化する
            menuItemDisabled();

        } else {

            // MenuItem を活性化する
            menuItemEnabled();
        }
    }

    /**
     * <p>[概 要] ダイアログの制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0052 SP 対応により追加。</p>
     */
    private void controlDialog() {

        boolean target = checkTerminal();

        // ダイアログ表示対象の端末の場合
        if (target && kansiFlg == KansiFlagConstants.BASIC) {

            // ダイアログを開く
            openDialog();

        } else {

            // ダイアログが開いていたら閉じる
            closeDialog();
        }
    }

    /**
     * <p>[概 要] 基本監視/個別監視を判断する必要がある端末種別かどうかの判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0051 SP,CWK2-0052 SP 対応により追加。</p>
     * @return 基本監視/個別監視を判断する端末の場合 true 判断しない端末の場合 false
     */
    private boolean checkTerminal() {

        // 監視端末
        if (comInfo.isMonitoringTerminalUser()) {
            return true;
        }

        // 災害対策用端末 or 情報表示端末 or お客様監視端末 でかつ全国端末
        if ((comInfo.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                || comInfo.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                || comInfo.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                && comInfo.getSitenCd() == null) {
            return true;
        }

        // 上記以外
        return false;
    }

    /**
     * <p>[概 要] メニューをグレーアウトします。</p>
     * <p>[詳 細] 個別監視から基本監視へ変更された場合に呼び出されます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0051 SP 対応により追加。</p>
     */
    private void menuItemDisabled() {

        // 発生状況一覧
        getIssueSttnMenu().setEnabled(false);
        // 故障
        getTrblMenuItem().setEnabled(false);
        // 通信異常
        getCommTrblMenuItem().setEnabled(false);
        //v2_2-18 削除開始
        //// 停電
        //getPowerfailMenuItem().setEnabled(false);
        //v2_2-18 削除終了
        // Ｂ系
        getBkupMenuItem().setEnabled(false);
        // ビル状況一覧
        getBillSttnListMenu().setEnabled(false);
        //v2_2-02 削除開始
        //// 警報確認一覧
        //getAlarmConfirmMenu().setEnabled(false);
        //v2_2-02 削除終了
    }

    /**
     * <p>[概 要] メニューを活性化します。</p>
     * <p>[詳 細] 基本監視から個別監視へ変更された場合に、画面が起動中ならメニューを活性化しません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0051 SP 対応により追加。</p>
     */
    private void menuItemEnabled() {

        MonitoringScreenManager monitoringScreenManager = MonitoringScreenManager.getInstance();

        // 発生状況一覧
        getIssueSttnMenu().setEnabled(true);
        // 故障
        if (!monitoringScreenManager.isValid(TrblGenSttnListCL.FUNCTION_ID)) {
            getTrblMenuItem().setEnabled(true);
        }
        // 通信異常
        if (!monitoringScreenManager.isValid(CommTrblGenSttnListCL.FUNCTION_ID)) {
            getCommTrblMenuItem().setEnabled(true);
        }
        //v2_2-18 削除開始
        //// 停電
        //if (!monitoringScreenManager.isValid(PowerfailGenSttnListCL.FUNCTION_ID)) {
        //    getPowerfailMenuItem().setEnabled(true);
        //}
        //v2_2-18 削除終了
        // Ｂ系
        if (!monitoringScreenManager.isValid(BkupAlarmGenSttnListCL.FUNCTION_ID)) {
            getBkupMenuItem().setEnabled(true);
        }
        //v2_2-18 追加開始
        // 停電監視
        if (!monitoringScreenManager.isValid(PowerfailMonitorCL.FUNCTION_ID)) {
            getPowerfailMonitorMenu().setEnabled(true);
        }
        //v2_2-18 追加終了
        // ビル状況一覧
        if (!monitoringScreenManager.isValid(BilSttnListCL.FUNCTION_ID)) {
            getBillSttnListMenu().setEnabled(true);
        }
        //v2_2-02 削除開始
        // 警報確認一覧
        //if (!monitoringScreenManager.isValid(ConfirmAlarmListCL.FUNCTION_ID)) {
        //    getAlarmConfirmMenu().setEnabled(true);
        //}
        //v2_2-02 削除終了
    }

    /**
     * <p>[概 要] ダイアログ画面の表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0052 SP 対応により追加。</p>
     */
    private void openDialog() {

        if (basicMonitorDialog == null) {
            basicMonitorDialog = createDialog();
            // CWK2-0027FC,CWK2-0039FC 追加開始
            // 画面の中央に移動
            basicMonitorDialog.setBounds(ClientUtil.getCenterRectangle(basicMonitorDialog.getWidth(),
                                                                       basicMonitorDialog.getHeight()));
            // CWK2-0027FC,CWK2-0039FC 追加終了
            basicMonitorDialog.showDialog();
        }
    }

    /**
     * <p>[概 要] ダイアログ画面を終了します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0052 SP 対応により追加。</p>
     */
    private void closeDialog() {

        if (basicMonitorDialog != null) {
            basicMonitorDialog.closeDialog();
            basicMonitorDialog = null;
        }
    }

    /**
     * <p>[概 要] ダイアログ画面を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0052 SP 対応により追加。</p>
     * @return ダイアログ画面
     */
    private BaseDialog createDialog() {

        String messageId = null;

        // 監視端末
        if (comInfo.isMonitoringTerminalUser()) {
            messageId = MESSAGE_ID_OUTOFMONITOR;
        } else {
            messageId = MESSAGE_ID_OUTOFMONITOR_NOAREA;
        }

        // ダイアログを生成
        BaseDialog baseDialog = BaseDialog.createDialog(null,
                FUNCTION_NAME,
                "",
                DialogConstants.BUTTON_KIND_NOTHING,
                DialogConstants.MESSAGE_KIND_INFORMATION,
                messageId);

        return baseDialog;
    }

    /**
     * <p>[概 要] 対応検索条件設定画面を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0019 SP 対応により追加。</p>
     */
    private void showSupportInfoSearchCondSetupCL() {

        // 画面が既に起動されていればエラーメッセージを表示後に終了
        if (SupportInfoSearchCondSetupCL.existInstance()) {

            // ダイアログ出力
            BaseDialog baseDialog = BaseDialog.createDialog(this,
                    FUNCTION_NAME,
                    ClientUtil.SYSTEM_DATE_FORMAT.format(new Date()),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_WARNING,
                    MESSAGE_ID_DUPLICATION_ERROR);

            baseDialog.setBounds(ClientUtil.getCenterRectangle(
                    baseDialog.getWidth(), baseDialog.getHeight()));
            baseDialog.showDialog();
            return;
        }

        SupportInfoSearchCondSetupCL frame = SupportInfoSearchCondSetupCL.getInstance();
        frame.receiveParameter(this, null);
        frame.setVisible(true);
    }

    /**
     * <p>[概 要] ダイアログからのコールバックメッセージを受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/08/03 CWK2-0084MA 追加。</p>
     * @param answer ボタン押下結果
     * @param dialogInfo ダイアログ情報
     */
    public void receiveDialogAnswer(int answer, Object dialogInfo) {

        // 表示抑止のダイアログからの戻り
        if (DIALOG_ID_ALARM_ON.equals(dialogInfo)) {
            // システムエラーがなっている場合停止します。
            if (macsAlarmSound) {
                stopMacsAlarm();
            }
        }
    }

    /**
     * <p>[概 要] 指定文字列が数値型かどうかを判定します。</p>
     * <p>[詳 細] 指定文字列が数値型に変換可能かどうかを判定します。</p>
     * <p>[備 考] true :数値変換可
     *            false:数値変換不可</p>
     * <p>[履 歴] 2006/12/26 CWK2-0004S後 追加。</p>
     * @param strValue 指定文字列
     * @return 判定結果
     */
    private boolean isNumeric(String strValue) {
        if (strValue == null ||  EMPTY_STRING.equals(strValue)) {
            return false;
        }
        Pattern pattern = Pattern.compile(MATCH_NUMERIC);
        Matcher matcher = pattern.matcher(strValue);
        return matcher.matches();
    }
}

/*
 * $Log: MenuIndicatorCL.java,v $
 * Revision 1.9  2017/07/25 06:31:36  t.tagashira
 * 激甚処理の削除
 *
 */