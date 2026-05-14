package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

//IV-V1-2-1 追加行
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowEvent;
import java.awt.event.WindowFocusListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JScrollPane;

//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellPosition;
//import com.klg.jclass.table.JCTableDataEvent;
//import com.klg.jclass.table.JCTableDataListener;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了
// v3_2-35 追加行
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// II-V1-5-7 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.UserInfoUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFilterPopupMenu;
//IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
//IV-V1-2-1 削除終了
//IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
//IV-V1-2-1 追加終了
// v3_2-35 追加開始
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
// v3_2-35 追加終了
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
import jp.co.ntt_f.ops.client.common.gui.menu.IComknowRgltInfoFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.IEquipInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IEquipInfoFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.IExternalSystemUrlCallBack;
import jp.co.ntt_f.ops.client.common.gui.menu.IFixtimeMeasDispFuncCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IFixtimeMeasDispFuncFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.IMapSysCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IMapSysFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.IWorkPlanListDispCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IWorkPlanListDispFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.MapSysCP;
import jp.co.ntt_f.ops.client.common.gui.menu.MapSysFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.WorkPlanListDispCP;
// III-V1-5-10 削除行
//import jp.co.ntt_f.ops.client.common.gui.menu.WorkPlanListDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.util.misc.SsoBrowserLauncher;
import jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.accominfodetail.AccomInfoDetailCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.accominfodetail.AccomInfoDetailFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.accominfodetail.IAccomInfoDetailCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.accominfodetail.IAccomInfoDetailFilterMenuTarget;
import jp.co.ntt_f.ops.client.monitoring.monitoring.bkupequipinfo.bkupequipinfo.BkupEquipInfoCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.bkupequipinfo.bkupequipinfo.BkupEquipInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.bkupequipinfo.bkupequipinfo.IBkupEquipInfoCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.bkupequipinfo.bkupequipinfo.IBkupEquipInfoFilterMenuTarget;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp.EngManageInfoDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp.EngManageInfoDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp.IEngManageInfoDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp.IEngManageInfoDispFilterMenuTarget;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail.BilSttnDetailCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail.BilSttnDetailCP;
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
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCP;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.IContactListFilterMenuTarget;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCP;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.IEventHistoryFilterMenuTarget;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportEntryCP;
//CWK2-0059S後 追加開始
import jp.co.ntt_f.ops.client.support.support.supportbasic.seblexbizmonitortarget.SeBlExbizMonitorTarget1CL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.seblexbizmonitortarget.SeBlExbizMonitorTarget2CL;
//CWK2-0059S後 追加終了
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup.SupportInfoSearchCondSetupCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup.ISupportSituationFilterMenuTarget;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup.SupportSituationFilterPopupMenuItemCreator;
// v3_2-35 追加開始
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.kannithrhldwiz.IKanniThrhldMenuTarget;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.kannithrhldwiz.IKanniThrhldWizCP;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizCP;
// v3_2-35 追加終了
import jp.co.ntt_f.ops.common.constants.EngineFlgConstants;
import jp.co.ntt_f.ops.common.constants.FunctionNumConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.constants.SotiKbnCdConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.AlarmInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.DispEquipInfoBO;
//CWK2-0075SP 修正開始
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EquipDetailInfoBO;
//CWK2-0075SP 修正終了
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.InstBilInfoBO;
// III-V1-5-11 追加行
import jp.co.ntt_f.ops.message.cs.common.SsoBrowserGetOpcSbtCdReplyMsgBO;
// v3_2-35 追加開始
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.AbstractRegIntMeasDispReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.MeasInfoGetReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.MeasInfoGetReqMsgBO;
// v3_2-35 追加終了
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ReceptEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttf.sso.common.SSOConst;

/**
 * <p>[概 要] 定間隔計測「テーブル」マウスアダプタです。</p>
 * <p>[詳 細] 定間隔計測画面の「テーブル」にマウスで右クリックされたときに
 * ポップアップメニューを表示させます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2005/11/28 CWK2-0165PT 対応。</p>
 * <p>[履 歴] 2006/04/25 CWK2-0075SP 対応。</p>
 * <p>[履 歴] 2006/05/12 CWK2-0145FC 対応。</p>
 * <p>[履 歴] 2006/06/01 CWK2-0299SI4 対応。</p>
 * <p>[履 歴] 2006/07/11 CWK2-0303PT2 対応。</p>
 * <p>[履 歴] 2006/09/06 CWK2-0140MA 対応。</p>
 * <p>[履 歴] 2007/01/22 v2_2-5 変更</p>
 * <p>[履 歴] 2007/02/26 CWK2-0059S後 対応。</p>
 * <p>[履 歴] 2007/12/10 v3_2-35 変更</p>
 * <p>[履 歴] 2010/12/03 v4-02 対応</p>
 * <p>[履 歴] 2012/03/29 II-V1-4 変更。</p>
 * <p>[履 歴] 2012/06/18 II-V1-5-7 変更。</p>
 * <p>[履 歴] 2017/05/26 III-V1-5-10 変更。</p>
 * <p>[履 歴] 2017/12/06 III-V1-5-11 変更。</p>
 * <p>[履 歴] 2026/02/24 IV-V1-2-1 変更</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 福井 紀隆
 * @author 2006/04/25 伊藤 正顕 CWK2-0075 SP 故障改修
 * @author 2006/05/12 伊藤 正顕 CWK2-0145 FC 故障改修
 * @author 2006/06/01 伊藤 正顕 CWK2-0299 SI4 故障改修
 * @author 2006/07/11 伊藤 正顕 CWK2-0303 PT2 故障修正
 * @author 2006/09/06 野崎 啓史 CWK2-0140 MA 故障対応
 * @author 2007/01/22 重井 真 v2_2-5 変更
 * @author 2007/02/26 重井 真 CWK2-0059S後 故障対応
 * @author 2007/12/10 原口 雅則 v3_2-35 変更
 * @author 2010/12/03 宋   正訓 v4-02 対応
 * @author 2012/03/29 尹 喜眞 II-V1-4 変更
 * @author 2012/06/18 林 範そく II-V1-5-7 変更
 * @author 2017/05/26 鈴木 蒼也 III-V1-5-10 変更
 * @author 2017/12/06 陳 ろ III-V1-5-11 変更
 * @author 2012/06/25 竹村 昇丸 IV-V1-2-1 変更
 */
final class RegIntMeasDispMouseAdapter extends MouseAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasDispMouseAdapter.java,v 1.4 2017/06/06 04:50:23 soya.suzuki Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(RegIntMeasDispMouseAdapter.class);

    /**
     * システム異常の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    // v3_2-35 削除開始
    ///**
    // * 地図情報表示システムの呼び出のインフォメーションメッセージＩＤです。
    // */
    //private static final String MESSAGE_ID_MAP_SYS_INFORMATION = "CZ00110";
    //
    ///**
    // * 地図情報表示システムの呼び出のワーニングメッセージＩＤです。
    // */
    //private static final String MESSAGE_ID_MAP_SYS_WARNING = "CZ00111";
    //
    ///**
    // * 地図情報表示システムの呼び出しのエラーメッセージＩＤです。
    // */
    //private static final String MESSAGE_ID_MAP_SYS_ERROR = "CZ00109";
    // v3_2-35 削除終了

    /**
     * ＵＲＬ起動処理で失敗した場合のメッセージＩＤ
     */
    private static final String MESSAGE_ID_URL_ERROR = "CZ00113";

    // II-V1-5-7 追加開始
    /**
     * ＵＲＬ起動処理で失敗した場合の警告ログのメッセージＩＤです。
     */
    private static final String MESSAGE_ID_URL_WARN_LOG = "LZ00124";
    // II-V1-5-7 追加終了

    // v3_2-35 追加開始
    /**
     * 接続の取得に失敗した場合のログ出力用メッセージＩＤです。
     */
    private static final String LOG_MESSAGE_ID_CONNECT_EXCEPTION = "LZ00102";

    /**
     * 接続時タイムアウトの場合のログ出力用メッセージＩＤです。
     */
    private static final String LOG_MESSAGE_ID_CONNECT_TIMEOUT = "LZ00103";

    /**
     * 処理例外の場合のログ出力用メッセージＩＤです。
     */
    private static final String LOG_MESSAGE_ID_EXCEPTION = "LZ00104";
    // v3_2-35 追加終了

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
    
    //IV-V1-2-1 追加開始
    /**
     * 行列の境界値です。
     */
    private static final int ROW_COLUMN_ERROR = -999;
    //IV-V1-2-1 追加終了 

    /**
     * 定間隔計測表示画面です。
     */
    private final RegIntMeasDispCL regIntMeasDispCL;

    /**
     * コンテキストメニューです。
     */
    private final BaseFilterPopupMenu menu;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasDispCL 定間隔計測表示画面
     */
    RegIntMeasDispMouseAdapter(RegIntMeasDispCL newRegIntMeasDispCL) {

        regIntMeasDispCL = newRegIntMeasDispCL;
        menu = createFilterPopupMenu(regIntMeasDispCL);
        newRegIntMeasDispCL
            .addWindowFocusListener(new WindowFocusAdapter(menu));
    }

    /**
     * <p>[概 要] コンポーネント上でマウスがクリックされると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event マウスイベント
     */
    public void mouseClicked(MouseEvent event) {

        // II-V1-4 変更行
        // if (event.getButton() == MouseEvent.BUTTON3) {
        if (event.getButton() == MouseEvent.BUTTON3 || event.getButton() == MouseEvent.BUTTON1) {
            // マウスで右クリックされたとき

            if (event.getComponent() instanceof BaseTable) {
                BaseTable table = (BaseTable) event.getComponent();
                // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
                //IV-V1-2-1 修正開始
                //JCCellPosition cp = table.XYToCell(event.getX(), event.getY());
                Point pt = event.getPoint();
                //int cpRow = cp.row;
                int cpRow = table.rowAtPoint(pt);
                //int cpColumn = cp.column;
                int cpColumn = table.columnAtPoint(pt);
                //if (JCTableEnum.NOTFOUND == cpRow
                //    || JCTableEnum.NOTFOUND == cpColumn) {
                if (ROW_COLUMN_ERROR == cpRow || ROW_COLUMN_ERROR == cpColumn) {
                //IV-V1-2-1 修正終了
                    return;
                }

                Object value = table.getValueAt(cpRow, cpColumn);
                if (value instanceof BaseButton) {
                    ((BaseButton) value).doClick();
                }

                // テーブルからデータソースを取得
                //IV-V1-2-1 修正行
                //BaseTableDataModel tableDataModel = (BaseTableDataModel) table
                //    .getDataSource();
                BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getBaseTableDataModel();

                if(cpRow < table.getRowCount() && cpRow >= 0 &&
                    cpColumn < table.getColumnCount() && cpColumn >= 0) {
                    List tableData = table.getSnapShotGroupRowList();
                    ArrayList<IBaseTableRow> tableViewData = new ArrayList<>();
                    int rowCount = 0;
                    for (int viewRowGroupCount = 0; viewRowGroupCount < tableData.size(); viewRowGroupCount++){
                        RegIntMeasDispTableRow viewGroup = (RegIntMeasDispTableRow) tableData.get(viewRowGroupCount);
                        rowCount = viewGroup.getGroupRowCount();
                        for (int rowNum = 0; rowNum < rowCount; rowNum++) {
                            IBaseTableRow tableViewRow = viewGroup.getTableRow(rowNum);
                            if (!tableViewRow.isHidden()) {
                                tableViewData.add(tableViewRow);
                            }
                        }
                    }
                    // マウスで右クリックされたテーブル行のインスタンスを取得
                    //IBaseTableRow tableRow = tableDataModel.getTableRow(cpRow);
                    IBaseTableRow tableRow = (IBaseTableRow) tableViewData.get(cpRow);
                    // 選択行のカウントを行グループの１行目に合わせる
                    if (!(tableRow.getGroupRowIndex() == 0)) {
                        cpRow = cpRow - (tableRow.getGroupRowIndex());
                    }
                    // 行が所属する行グループを取得
                    IBaseTableRowGroup group = tableRow.getTableRowGroup();
                    if (group != null && group instanceof RegIntMeasDispTableRow) {
                        //IV-V1-2-1 追加行
                        table.setSelectionFilter(group);

                        RegIntMeasDispTableRow regIntMeasDispTableRow = (RegIntMeasDispTableRow) group;
                        // 対象オブジェクトを作成
                        RegIntMeasDispFilterMenuTarget target = new RegIntMeasDispFilterMenuTarget(
                        table, regIntMeasDispTableRow);

                        JScrollPane regIntMeasDispSPane = regIntMeasDispCL.getSPane();
                        regIntMeasDispSPane.setViewportView(table);

                        if (event.getModifiers() == MouseEvent.BUTTON3_MASK) {
                        // コンテキストメニューを表示
                        menu.show(target, table, event.getX(), event.getY());
                        }
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] フィルタポップアップメニューを作成します。</p>
     * <p>[詳 細] 下記のアイテム表示をサポートします。
     * <UL>
     * <LI>「運転状態」</LI>
     * <LI>「簡易しきい値設定」</LI>
     * <LI>「診断情報」</LI>
     * <LI>「ビル状況詳細」</LI>
     * <LI>「地図情報」</LI>
     * <LI>「収容情報詳細」</LI>
     * <LI>「受電形態情報」</LI>
     * <LI>「ＥＮＧ情報」</LI>
     * <LI>「Ｂ系装置情報」</LI>
     * <LI>「マクロ警報情報」</LI>
     * <LI>「対応状況」→「対応情報表示」</LI>
     * <LI>「対応状況」→「対応情報発行」</LI>
     * <LI>「連絡・配信」→「お客様連絡」→「ビル」</LI>
     * <LI>「連絡・配信」→「お客様連絡」→「設備」</LI>
     * <LI>「連絡・配信」→「Ｆ／ＦＥ連絡」</LI>
     * <LI>「連絡・配信」→「電力会社連絡」</LI>
     * <LI>「連絡・配信」→「メーカ連絡」</LI>
     * <LI>「連絡・配信」→「調達先」</LI>
     * <LI>「連絡・配信」→「ビル」</LI>
     * <LI>「連絡・配信」→「その他」</LI>
     * <LI>「イベント履歴」→「ビル」</LI>
     * <LI>「イベント履歴」→「設備」</LI>
     * <LI>「ビル情報」</LI>
     * <LI>「設備情報」</LI>
     * <LI>「警報マスク一覧」</LI>
     * <LI>「周知連絡」→「ビル」</LI>
     * <LI>「周知連絡」→「設備」</LI>
     * <LI>「定時計測」</LI>
     * </UL></p>
     * <p>[備 考] 特にありません。</p>
     * @param regIntMeasDispCL 定間隔計測表示画面
     * @return 汎用フィルタポップアップメニュー
     */
    private static BaseFilterPopupMenu createFilterPopupMenu(RegIntMeasDispCL regIntMeasDispCL) {

        BaseFilterPopupMenu filterPopupMenu = new BaseFilterPopupMenu();
        // 「運転状態」
        filterPopupMenu
            .addFilterPopupMenuItemCreator(new OpeStatInfoFilterPopupMenuItemCreator());

        // v3_2-35 追加開始
        // 「簡易しきい値設定」
        filterPopupMenu
            .addFilterPopupMenuItemCreator(new KanniThrhldPopupMenuItemCreator());
        // v3_2-35 追加終了

        // 「診断情報」
        filterPopupMenu
            .addFilterPopupMenuItemCreator(new CheckInfoDispFilterPopupMenuItemCreator());

        // 「地図情報」
        filterPopupMenu
            .addFilterPopupMenuItemCreator(new MapSysFilterPopupMenuItemCreator());

        // 「収容情報詳細」
        filterPopupMenu
            .addFilterPopupMenuItemCreator(new AccomInfoDetailFilterPopupMenuItemCreator());

        // 「受電形態情報」
        filterPopupMenu
            .addFilterPopupMenuItemCreator(new PowerfailInfoDispFilterPopupMenuItemCreator());

        //「ＥＮＧ情報」
        filterPopupMenu
            .addFilterPopupMenuItemCreator(new EngManageInfoDispFilterPopupMenuItemCreator());

        // 「Ｂ系装置情報」
        filterPopupMenu
            .addFilterPopupMenuItemCreator(new BkupEquipInfoFilterPopupMenuItemCreator());

        // 「マクロ警報情報」
        filterPopupMenu
            .addFilterPopupMenuItemCreator(new MacroAlarmCondDispFilterPopupMenuItemCreator());

        // 「対応状況」
        //CWK2-0145FC 修正開始
        //filterPopupMenu
        //    .addFilterPopupMenuItemCreator(new SupportSituationFilterPopupMenuItemCreator());
        filterPopupMenu
              .addFilterPopupMenuItemCreator(new SupportSituationFilterPopupMenuItemCreator(regIntMeasDispCL));
        //CWK2-0145FC 修正終了

        // 「連絡・配信」
        //CWK2-0305PT2 修正開始
//        filterPopupMenu
//            .addFilterPopupMenuItemCreator(new ContactListFilterPopupMenuItemCreator());
        //IV-V1-2-1 削除行
        //filterPopupMenu
        //    .addFilterPopupMenuItemCreator(new ContactListFilterPopupMenuItemCreator(regIntMeasDispCL));
        //CWK2-0305PT2 修正終了

        // 「イベント履歴」
        filterPopupMenu
            .addFilterPopupMenuItemCreator(new EventHistorySrchFilterPopupMenuItemCreator(regIntMeasDispCL));

        // 「ビル情報」
        filterPopupMenu
            .addFilterPopupMenuItemCreator(new BilInfoFilterPopupMenuItemCreator());

        // 「設備情報」
        filterPopupMenu
            .addFilterPopupMenuItemCreator(new EquipInfoFilterPopupMenuItemCreator());

        // 「作業計画」
        // III-V1-5-10 削除行
        //filterPopupMenu
        //    .addFilterPopupMenuItemCreator(new WorkPlanListDispFilterPopupMenuItemCreator());

        // 「警報マスク一覧」
        filterPopupMenu
            .addFilterPopupMenuItemCreator(new AlarmMaskFilterPopupMenuItemCreator());

        // 「周知連絡」
        //IV-V1-2-1 削除行
        //filterPopupMenu
        //    .addFilterPopupMenuItemCreator(new ComknowRgltInfoFilterPopupMenuItemCreator());

        // 「定時計測」
        filterPopupMenu
            .addFilterPopupMenuItemCreator(new FixtimeMeasDispFuncFilterPopupMenuItemCreator());

        // 「Ｐ－ＣＡＤ」
        filterPopupMenu
            .addFilterPopupMenuItemCreator(new CADInfoDispFilterPopupMenuItemCreator());
        return filterPopupMenu;
    }

    /**
     * <p>[概 要] マウスがクリックされた対象です。</p>
     * <p>[詳 細] マウスクリックされた定間隔計測表示画面「テーブル」の行が対象となります。
     * 「テーブル」の行をラップしています。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JavaSE8, Raspberry 1.4.1, JClass 6.5</p>
     * <p>[履 歴] 2017/12/06 III-V1-5-11 変更。</p>
     * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.4 $</p>
     * @author 福井 紀隆
     * @author 2017/12/06 陳 ろ III-V1-5-11 変更
     */
    private final class RegIntMeasDispFilterMenuTarget implements
        IOpeStatInfoFilterMenuTarget, ICheckInfoFilterMenuTarget,
        // v3_2-35 追加開始
        IKanniThrhldMenuTarget,
        // v3_2-35 追加終了
        IBilSttnDetailFilterMenuTarget, IAccomInfoDetailFilterMenuTarget,
        IPowerfailInfoDispFilterMenuTarget, IEngManageInfoDispFilterMenuTarget,
        IBkupEquipInfoFilterMenuTarget, IMacroAlarmCondDispFilterMenuTarget,
        ISupportSituationFilterMenuTarget, IContactListFilterMenuTarget,
        IEventHistoryFilterMenuTarget, IMapSysFilterMenuTarget,
        IBilInfoFilterMenuTarget, IEquipInfoFilterMenuTarget,
        IWorkPlanListDispFilterMenuTarget, IAlarmMaskFilterMenuTarget,
        IComknowRgltInfoFilterMenuTarget, IFixtimeMeasDispFuncFilterMenuTarget,
        ICADInfoDispFilterMenuTarget, IExternalSystemUrlCallBack {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: RegIntMeasDispMouseAdapter.java,v 1.4 2017/06/06 04:50:23 soya.suzuki Exp $";

        /**
         * テーブルです。
         */
        private final BaseTable table;

        /**
         * マウスクリックされた定間隔計測表示画面「テーブル」の行です。
         */
        private final RegIntMeasDispTableRow tableRow;

        //CWK2-0075SP 修正開始
        ///**
        // * 設備状態情報です。
        // */
        //private EquipStatInfoBO equipStatInfo;
        /**
         * 設備詳細情報です。
         */
        private EquipDetailInfoBO equipDetailInfo = null;
        //CWK2-0075SP 修正終了

        /**
         * マクロ警報情報です。
         */
        private ArrayList macroAlarm;

        /**
         * XML文字列です。
         */
        private String xmlForPrint;

        /**
         * XML文字列です。
         */
        private String xmlForImode;

        /**
         * コンテキストメニューの「連絡・配信」が表示可能かどうかのフラグです。
         */
        private final boolean isVisbleContactList;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newTable テーブル
         * @param newTableRow マウスクリックされた定間隔計測表示画面「テーブル」の行
         */
        private RegIntMeasDispFilterMenuTarget(BaseTable newTable,
            RegIntMeasDispTableRow newTableRow) {

            table = newTable;
            tableRow = newTableRow;
            isVisbleContactList = canShowContactList();
        }

        /**
         * <p>[概 要] メニューアイテム「ビル状況詳細表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「ビル状況詳細表示」の表示可能フラグ
         */
        public boolean canVisibleBilID() {

            // 監視画面管理でビル状況詳細が登録されている場合は、二重でビル状況詳細を表示しない。
            if (MonitoringScreenManager.getInstance().isValid(
                BilSttnDetailCL.FUNCTION_ID)) {
                return false;
            }
            return true;
        }

        /**
         * <p>[概 要] ビル状況詳細表示画面受取パラメータを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return ビル状況詳細表示画面受取パラメータ
         */
        public IBilSttnDetailCP getBilSttnDetailCp() {

            // 画面のビル情報を取得
            InstBilInfoBO instBilInfoBO = regIntMeasDispCL.getInstBilInfoBO();
            // ビル状況詳細表示画面受取パラメータを作成
            BilSttnDetailCP bilSttnDetailCP = new BilSttnDetailCP();
            // 画面表示しているビルの東西ＯＰＣ識別ＣＤ
            bilSttnDetailCP.seteandwOpcDistingCd(instBilInfoBO.getOpssbtCd());
            // 画面表示しているビルのブロック支店ＣＤ
            bilSttnDetailCP.setblockBranchCd(instBilInfoBO.getSitenCd());
            // 画面表示しているビルの県域支店ＣＤ
            bilSttnDetailCP.setkenikiBranchCd(instBilInfoBO.getEigyoCd());
            // 画面表示しているビルのサービスセンタＣＤ
            bilSttnDetailCP.setscCd(instBilInfoBO.getScCd());
            // 画面表示しているビルのビルＩＤ
            bilSttnDetailCP.setbilId(instBilInfoBO.getBillId());
            if (MHH.isDebug()) {
                MHH.debug("「ビル状況詳細」画面間パラメータ：" + bilSttnDetailCP);
            }
            return bilSttnDetailCP;
        }

        /**
         * <p>[概 要] メニューアイテム「収容情報詳細」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「収容情報詳細」の表示可能フラグ
         */
        public boolean canVisibleA050100() {

            if (UserInfoUtil.isCustomerUser(ClientCommonInfo.getInstance()
                .getUserKbnCd())) {
                // お客様端末の場合（ユーザ区分コードが 21 ）

                // 表示しない
                return false;
            }
            // 選択行が簡易REの場合は表示させない

            // 階層区分 0 の行は表示装置が簡易RE
            return (this.tableRow.getReceptEquipInfoBO().getClassType() != 0);
        }

        /**
         * <p>[概 要] 収容情報詳細画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 収容情報詳細画面受取パラメータ
         */
        public IAccomInfoDetailCP getAccomInfoDetailReqCP() {

            // 収容情報詳細メニュー押下処理のパラメータを作成
            AccomInfoDetailCP accomInfoDetailCP = new AccomInfoDetailCP();
            // 画面のビル情報を取得
            InstBilInfoBO instBilInfoBO = regIntMeasDispCL.getInstBilInfoBO();
            // 画面表示しているビルの東西ＯＰＣ識別ＣＤ
            accomInfoDetailCP.seteandwOpcDistingCd(instBilInfoBO.getOpssbtCd());
            // 画面表示しているビルのブロック支店ＣＤ
            accomInfoDetailCP.setblockBranchCd(instBilInfoBO.getSitenCd());
            // 画面表示しているビルの県域支店ＣＤ
            accomInfoDetailCP.setkenikiBranchCd(instBilInfoBO.getEigyoCd());
            // 画面表示しているビルのサービスセンタＣＤ
            accomInfoDetailCP.setscCd(instBilInfoBO.getScCd());
            // 画面表示しているビルのビルＩＤ
            accomInfoDetailCP.setbilId(instBilInfoBO.getBillId());
            // 一覧より選択した表示装置の装置ＩＤ
            accomInfoDetailCP.setSotiId(this.tableRow.getReceptEquipInfoBO()
                .getDispEquipInfoBO().getDivId());
            // 警報履歴
            accomInfoDetailCP.setAlarmId(NullValueConstants.LONG_NULL);
            if (MHH.isDebug()) {
                MHH.debug("「収容情報詳細」画面間パラメータ：" + accomInfoDetailCP);
            }
            return accomInfoDetailCP;
        }

        /**
         * <p>[概 要] メニューアイテム「受電形態情報表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「受電形態情報表示」の表示可能フラグ
         */
        public boolean canVisibleA040100() {

            //v2_2-5 変更開始
            //if (UserInfoUtil.isCustomerUser(ClientCommonInfo.getInstance()
            //    .getUserKbnCd())) {
            //    // お客様端末の場合（ユーザ区分コードが 21 ）
            //
            //    // 表示しない
            //    return false;
            //}
            //
            //ComAlarmBilStatInfo comAlarmBilStatInfo = regIntMeasDispCL
            //    .getComAlarmBilStatInfo();
            //if (comAlarmBilStatInfo != null
            //    && comAlarmBilStatInfo.getComAlarmPowerfailExistThisBil() == 1) {
            //    // 対象ビルに停電警報が発生中の場合
            //
            //    // ・共有警報・ビル状態取得パラメータの共有警報（停電・自ビル）が１：有り
            //    return true;
            //}
            //return false;
            return !(ClientCommonInfo.getInstance().isCustomerUser());
            //v2_2-5 変更終了
        }

        /**
         * <p>[概 要] 受電形態情報表示画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 受電形態情報表示画面受取パラメータ
         */
        public IPowerfailInfoDispCP getPowerfailInfoDispReqCP() {

            // 受電形態情報表示画面受取パラメータを作成
            PowerfailInfoDispCP powerfailInfoDispCP = new PowerfailInfoDispCP();
            // 画面のビル情報を取得
            InstBilInfoBO instBilInfoBO = regIntMeasDispCL.getInstBilInfoBO();
            // 画面表示しているビルの東西ＯＰＣ識別ＣＤ
            powerfailInfoDispCP.seteandwOpcDistingCd(instBilInfoBO
                .getOpssbtCd());
            // 画面表示しているビルのブロック支店ＣＤ
            powerfailInfoDispCP.setblockBranchCd(instBilInfoBO.getSitenCd());
            // 画面表示しているビルの県域支店ＣＤ
            powerfailInfoDispCP.setkenikiBranchCd(instBilInfoBO.getEigyoCd());
            // 画面表示しているビルのサービスセンタＣＤ
            powerfailInfoDispCP.setscCd(instBilInfoBO.getScCd());
            // 画面表示しているビルのビルＩＤ
            powerfailInfoDispCP.setbilId(instBilInfoBO.getBillId());
            if (MHH.isDebug()) {
                MHH.debug("「受電形態情報」画面間パラメータ：" + powerfailInfoDispCP);
            }
            return powerfailInfoDispCP;
        }

        /**
         * <p>[概 要] メニューアイテム「ＥＮＧ管理情報表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「ＥＮＧ管理情報」の表示可能フラグ
         */
        public boolean canVisibleA030100() {

            // 端末共通情報を取得
            ClientCommonInfo cci = ClientCommonInfo.getInstance();

            if (UserInfoUtil.isCustomerUser(cci.getUserKbnCd())) {
                // お客様端末の場合（ユーザ区分コードが 21 ）

                // メニューアイテム「ＥＮＧ管理情報表示」は表示不可
                return false;
            } else {
                // 監視系端末の場合（上記以外）

                // 対象ビルにＥＮＧ設備がある場合
                //  ・収容設備情報取得パラメータ・エンジン有無が０（エンジンなし）以外

                // 画面より最新の設置ビル情報を取得
                InstBilInfoBO billInfo = regIntMeasDispCL.getInstBilInfoBO();

                if (billInfo.getEngineFlg() == EngineFlgConstants.EXIST
                        || billInfo.getEngineFlg() == EngineFlgConstants.EXIST_COMMON) {
                    // メニューアイテム「ＥＮＧ管理情報表示」は表示可能
                    return true;
                }
            }
            return false;
        }

        /**
         * <p>[概 要] ＥＮＧ管理情報表示画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return ＥＮＧ管理情報表示画面受取パラメータ
         */
        public IEngManageInfoDispCP getEngManageInfoDispReqCP() {

            // ＥＮＧ管理情報表示画面受取パラメータを作成
            EngManageInfoDispCP engManageInfoDispCP = new EngManageInfoDispCP();
            // 画面のビル情報を取得
            InstBilInfoBO instBilInfoBO = regIntMeasDispCL.getInstBilInfoBO();
            // 画面表示しているビルの東西ＯＰＣ識別ＣＤ
            engManageInfoDispCP.setA030100eandwOpcDistingCd(instBilInfoBO
                .getOpssbtCd());
            // 画面表示しているビルのブロック支店ＣＤ
            engManageInfoDispCP.setblockBranchCd(instBilInfoBO.getSitenCd());
            // 画面表示しているビルの県域支店ＣＤ
            engManageInfoDispCP.setkenikiBranchCd(instBilInfoBO.getEigyoCd());
            // 画面表示しているビルのサービスセンタＣＤ
            engManageInfoDispCP.setscCd(instBilInfoBO.getScCd());
            // 画面表示しているビルのビルＩＤ
            engManageInfoDispCP.setA030100bilId(instBilInfoBO.getBillId());
            if (MHH.isDebug()) {
                MHH.debug("「ＥＮＧ情報」画面間パラメータ：" + engManageInfoDispCP);
            }
            return engManageInfoDispCP;
        }

        /**
         * <p>[概 要] メニューアイテム「Ｂ系装置情報表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「Ｂ系装置情報」の表示可能フラグ
         */
        public boolean canVisibleA020900() {

            // 端末共通情報を取得
            ClientCommonInfo cci = ClientCommonInfo.getInstance();

            if (UserInfoUtil.isCustomerUser(cci.getUserKbnCd())) {
                // お客様端末の場合（ユーザ区分コードが 21 ）

                // メニューアイテム「Ｂ系装置情報表示」は表示不可
                return false;
            }
            // 監視系端末の場合（上記以外）
            ReceptEquipInfoBO receptEquipInfo = this.tableRow
                .getReceptEquipInfoBO();
            if (receptEquipInfo.getClassType() == 0) {
                // 対象設備の階層種別が 0（簡易ＲＥ） の場合

                // 対象設備が簡易ＲＥである場合・収容設備情報取得パラメータのＢ系階層種別が０：簡易ＲＥ
                return true;
            }
            return false;
        }

        /**
         * <p>[概 要] Ｂ系装置情報表示画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return Ｂ系装置情報表示画面受取パラメータ
         */
        public IBkupEquipInfoCP getBkupEquipInfoReqCP() {

            DispEquipInfoBO dispEquipInfo = this.tableRow
                .getReceptEquipInfoBO().getDispEquipInfoBO();
            // Ｂ系装置情報表示画面受取パラメータ
            BkupEquipInfoCP bkupEquipInfoCP = new BkupEquipInfoCP();
            // 画面のビル情報を取得
            InstBilInfoBO instBilInfoBO = regIntMeasDispCL.getInstBilInfoBO();
            // 画面表示しているビルの東西ＯＰＣ識別ＣＤ
            bkupEquipInfoCP.setA020900eandwOpcDistingCd(instBilInfoBO
                .getOpssbtCd());
            // 画面表示しているビルのブロック支店ＣＤ
            bkupEquipInfoCP.setblockBranchCd(instBilInfoBO.getSitenCd());
            // 画面表示しているビルの県域支店ＣＤ
            bkupEquipInfoCP.setkenikiBranchCd(instBilInfoBO.getEigyoCd());
            // 画面表示しているビルのサービスセンタＣＤ
            bkupEquipInfoCP.setscCd(instBilInfoBO.getScCd());
            // 画面表示しているビルのビルＩＤ
            bkupEquipInfoCP.setbilId(instBilInfoBO.getBillId());
            // 一覧より選択した装置の監視装置ＩＤ(表示可能条件で簡易 RE 装置のみ, よって簡易ＲＥＩＤが設定される)
            bkupEquipInfoCP.setA020900SotiId(dispEquipInfo.getDivId());
            if (MHH.isDebug()) {
                MHH.debug("「Ｂ系装置情報」画面間パラメータ：" + bkupEquipInfoCP);
            }
            return bkupEquipInfoCP;
        }

        /**
         * <p>[概 要] メニューアイテム「マクロ警報情報」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「マクロ警報情報」の表示可能フラグ
         */
        public boolean canVisibleA070100() {

            macroAlarm = new ArrayList();
            if (UserInfoUtil.isCustomerUser(ClientCommonInfo.getInstance()
                .getUserKbnCd())) {
                // お客様端末の場合（ユーザ区分コードが 21 ）

                // 表示しない
                return false;
            }
            ArrayList alarmInfoList = this.tableRow.getAlarmInfoList();
            int size = alarmInfoList.size();
            for (int i = 0; i < size; i++) {
                AlarmInfoBO alarmInfo = (AlarmInfoBO) alarmInfoList.get(i);
                if (KeihoSibtCdConstants.MACRO == alarmInfo.getKeihoSibtCd()) {
                    // 対象設備にマクロ警報が発生中の場合発生中警報Ｅ・警報識別ＣＤ（４：マクロ）

                    macroAlarm.add(alarmInfo);
                }
            }
            return !macroAlarm.isEmpty();
        }

        /**
         * <p>[概 要] マクロ警報条件表示画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return マクロ警報条件表示画面受取パラメータ
         */
        public IMacroAlarmCondDispCP[] getMacroAlarmCondDispReqCP() {

            // 画面のビル情報を取得
            InstBilInfoBO instBilInfoBO = regIntMeasDispCL.getInstBilInfoBO();
            int size = macroAlarm.size();
            // マクロ警報条件表示画面受取パラメータを作成
            MacroAlarmCondDispCP[] macroAlarmCondDispCP = new MacroAlarmCondDispCP[size];
            for (int i = 0; i < size; i++) {
                macroAlarmCondDispCP[i] = new MacroAlarmCondDispCP();
                // 画面表示しているビルの東西ＯＰＣ識別ＣＤ
                macroAlarmCondDispCP[i]
                    .setA070100eandwOpCDistingCD(instBilInfoBO.getOpssbtCd());
                // 画面表示しているビルのブロック支店ＣＤ
                macroAlarmCondDispCP[i].setBlockBranchCD(instBilInfoBO
                    .getSitenCd());
                // 画面表示しているビルの県域支店ＣＤ
                macroAlarmCondDispCP[i].setkenikiBranchCD(instBilInfoBO
                    .getEigyoCd());
                // 画面表示しているビルのサービスセンタＣＤ
                macroAlarmCondDispCP[i].setscCD(instBilInfoBO.getScCd());
                // 画面表示しているビルのビルＩＤ
                macroAlarmCondDispCP[i].setA070100BillID(instBilInfoBO
                    .getBillId());
                // 一覧より選択した装置に発生中の警報ＩＤを設定
                AlarmInfoBO alarmInfo = (AlarmInfoBO) macroAlarm.get(i);
                macroAlarmCondDispCP[i].setA070100AlarmHistoryID(alarmInfo
                    .getKeihoId());
            }
            if (MHH.isDebug()) {
                StringBuffer sb = new StringBuffer("「マクロ警報情報」画面間パラメータ：");
                int len = macroAlarmCondDispCP.length;
                for (int i = 0; i < len; i++) {
                    if (0 < i) {
                        sb.append(", ");
                    }
                    sb.append("[");
                    sb.append(i);
                    sb.append("] = {");
                    sb.append(macroAlarmCondDispCP[i].toString());
                    sb.append("}");
                }
                MHH.debug(sb.toString());
            }
            return macroAlarmCondDispCP;
        }

        /**
         * <p>[概 要] 対応情報登録（BL・業拡[監視対象]）1/2の表示可能フラグを返します。</p>
         * <p>[詳 細] 対応情報登録（BL・業拡[監視対象]）1/2の表示判定ロジックを組み込んでください。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public boolean canVisibleSeBlExbizMonitorTarget1CL() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            //CWK2-0059S後 修正開始
            //return !clientCommonInfo.isCustomerUser();
            return !clientCommonInfo.isCustomerUser()
                && !SeBlExbizMonitorTarget1CL.isExistInstance()
                && !SeBlExbizMonitorTarget2CL.isExistInstance();
            //CWK2-0059S後 修正終了
        }

        /**
         * <p>[概 要] 対応情報登録（BL・業拡[監視対象]）1/2の画面間パラメータを返します。</p>
         * <p>[詳 細] 対応情報登録（BL・業拡[監視対象]）1/2への画面間パラメータを作成してください。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 画面間パラメータ
         * @see SupportEntryCP
         */
        public SupportEntryCP getSupportEntryCP() {

            InstBilInfoBO instBilInfo = regIntMeasDispCL.getInstBilInfoBO();
            DispEquipInfoBO dispEquipInfo = this.tableRow
                .getReceptEquipInfoBO().getDispEquipInfoBO();
            SupportEntryCP supportEntryCP = new SupportEntryCP();
            SupportEntryBO supportEntryBO = new SupportEntryBO();
            supportEntryCP.setEntryData(supportEntryBO);
            // 東西ＯＰＣ識別ＣＤ
            supportEntryCP.setOpcSbtCd(instBilInfo.getOpssbtCd());

            // 画面ＩＤ(未設定)
            // 対応基本ＩＤ(未設定)
            // 情報区分ＣＤ(“ＢＬ（監視対象）”)
            supportEntryBO.setJohokbnCd(JohoKbnCdConstants.BL_MONITOR_ON);
            // 情報種別ＣＤ(未設定)
            // ブロック支店ＣＤ
            supportEntryBO.setSitenCd(instBilInfo.getSitenCd());
            // 県域支店ＣＤ
            supportEntryBO.setEigyoCd(instBilInfo.getEigyoCd());
            // サービスセンタＣＤ
            supportEntryBO.setScCd(instBilInfo.getScCd());
            // ビルＩＤ
            supportEntryBO.setBillId(instBilInfo.getBillId());
            // 設置フロアＣＤ
            supportEntryBO.setFloorCd(dispEquipInfo.getFloorCd());
            // 監視装置ＩＤ
            supportEntryBO.setSotiId(dispEquipInfo.getDivId());
            // 資産管理会社ＣＤ
            supportEntryBO.setSisnkaiSotaCd(dispEquipInfo.getSisnkaiCd());
            // CWK2-0140MA 追加開始
            // 資産管理事業所ＣＤ
            supportEntryBO.setSisnjgshCd(dispEquipInfo.getSisnjgshCd());
            // CWK2-0140MA 追加終了
            // 新規登録になり以下の設定は (対応発行)の方へ設定
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();
            // 会社名(対応発行)
            supportEntryBO.setTaiouHakkouKnm(clientCommonInfo.getCompanyNm());
            // 部署名(対応発行)
            supportEntryBO.setTaiouHakkouBnm(clientCommonInfo.getBusyoNm());
            // 担当者(対応発行)
            supportEntryBO.setTaiouHakkouNm(clientCommonInfo
                .getPersonalUserName());
            if (MHH.isDebug()) {
                MHH.debug("「対応状況」→「対応情報発行」画面間パラメータ：" + supportEntryCP
                    + ", supportEntryBO={" + supportEntryBO + "}");
            }
            return supportEntryCP;
        }

        /**
         * <p>[概 要] 対応情報検索条件設定の表示可能フラグを返します。</p>
         * <p>[詳 細] 対応情報検索条件設定画面の表示判定ロジックを組み込んでください。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public boolean canVisibleSupportInfoSearchCondSetupCL() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();
            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 対応情報検索条件設定の画面間パラメータを返します。</p>
         * <p>[詳 細] 対応情報検索条件設定への画面間パラメータを作成してください。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 画面間パラメータ
         * @see SupportInfoSearchCondSetupCP
         */
        public SupportInfoSearchCondSetupCP getSupportInfoSearchCondSetupCP() {

            InstBilInfoBO instBilInfo = regIntMeasDispCL.getInstBilInfoBO();
            DispEquipInfoBO dispEquipInfo = this.tableRow
            .getReceptEquipInfoBO().getDispEquipInfoBO();
            // 対応情報検索設定一覧の画面間パラメータを作成
            SupportInfoSearchCondSetupCP supportInfoSearchCondSetupCP = new SupportInfoSearchCondSetupCP();
            // 東西ＯＰＣ識別ＣＤ
            supportInfoSearchCondSetupCP.setOpcSbtCd(instBilInfo.getOpssbtCd());
            // ブロック支店ＣＤ
            supportInfoSearchCondSetupCP.setSitenCd(instBilInfo.getSitenCd());
            // 県域支店ＣＤ
            supportInfoSearchCondSetupCP.setEigyoCd(instBilInfo.getEigyoCd());
            // サービスセンタＣＤ
            supportInfoSearchCondSetupCP.setScCd(instBilInfo.getScCd());
            // ビルＩＤ
            supportInfoSearchCondSetupCP.setBillId(instBilInfo.getBillId());
            // 監視装置ＩＤ
            supportInfoSearchCondSetupCP.setSotiId(dispEquipInfo.getDivId());
            // 設置フロアＣＤ
            supportInfoSearchCondSetupCP.setFloorCd(dispEquipInfo.getFloorCd());
            // 資産管理会社ＣＤ（設備）
            supportInfoSearchCondSetupCP.setSisnkaiSotaCd(dispEquipInfo
                .getSisnkaiCd());
            // 資産管理事業所ＣＤ（設備）
            supportInfoSearchCondSetupCP.setSisnjgshCd(dispEquipInfo
                .getSisnjgshCd());


            if (MHH.isDebug()) {
                MHH.debug("「対応状況」→「対応情報表示」画面間パラメータ："
                    + supportInfoSearchCondSetupCP);
            }
            return supportInfoSearchCondSetupCP;
        }

        /**
         * <p>[概 要] お客様連絡（ビル）の表示可能フラグを返します。</p>
         * <p>[詳 細] フレームの表示判定ロジックを組み込んでください。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public boolean canVisibleCustomerBill() {

            return isVisbleContactList;
        }

        /**
         * <p>[概 要] 次画面への画面間パラメータを返します。</p>
         * <p>[詳 細] 連絡先区分は「お客様（ビル）」を設定します。</p>
         * <p>[備 考] 制御系画面からの呼び出しの場合は、ContactListCPを返却してください。<br>
         *            監視系画面からの呼び出しの場合は、CustContactListOfBillCPを返却してください。</p>
         * @return 画面間パラメータ
         * @see ContactListCP
         * @see jp.co.ntt_f.ops.client.support.support.supportcontact.custcontactlistofbill.CustContactListOfBillCP
         */
        public Object getCustomerBillCP() {

            ContactListCP contactListCP = createContactListCP(RenrakuKbnCdConstants.CUSTOMER);
            if (MHH.isDebug()) {
                MHH.debug("「連絡・配信」→「お客様連絡」→「ビル」画面間パラメータ：" + contactListCP);
            }
            return contactListCP;
        }

        /**
         * <p>[概 要] お客様連絡（設備）の表示可能フラグを返します。</p>
         * <p>[詳 細] フレームの表示判定ロジックを組み込んでください。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public boolean canVisibleCustomerEquip() {

            return isVisbleContactList;
        }

        /**
         * <p>[概 要] 次画面への画面間パラメータを返します。</p>
         * <p>[詳 細] 連絡先区分は「お客様（設備）」を設定します。</p>
         * <p>[備 考] 制御系画面からの呼び出しの場合は、ContactListCPを返却してください。<br>
         *            監視系画面からの呼び出しの場合は、CustContactListOfEquipCPを返却してください。</p>
         * @return 画面間パラメータ
         * @see ContactListCP
         * @see jp.co.ntt_f.ops.client.support.support.supportcontact.custcontactlistofequip.CustContactListOfEquipCP
         */
        public Object getCustomerEquipCP() {

            DispEquipInfoBO dispEquipInfo = this.tableRow
                .getReceptEquipInfoBO().getDispEquipInfoBO();
            ContactListCP contactListCP = createContactListCP(RenrakuKbnCdConstants.CUSTOMER);
            contactListCP.setSotiId(dispEquipInfo.getDivId());
            contactListCP.setGoki(dispEquipInfo.getGoki());
            contactListCP.setFloorCd(dispEquipInfo.getFloorCd());
            if (MHH.isDebug()) {
                MHH.debug("「連絡・配信」→「お客様連絡」→「設備」画面間パラメータ：" + contactListCP);
            }
            return contactListCP;
        }

        /**
         * <p>[概 要] NTT-F/FEの表示可能フラグを返します。</p>
         * <p>[詳 細] フレームの表示判定ロジックを組み込んでください。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public boolean canVisibleNttFFe() {

            return isVisbleContactList;
        }

        /**
         * <p>[概 要] 次画面への画面間パラメータを返します。</p>
         * <p>[詳 細] 連絡先区分は「NTT-F/FE」を設定します。</p>
         * <p>[備 考] 制御系画面からの呼び出しの場合は、ContactListCPを返却してください。<br>
         *            監視系画面からの呼び出しの場合は、NTTFFEContactListCPを返却してください。</p>
         * @return 画面間パラメータ
         * @see ContactListCP
         * @see jp.co.ntt_f.ops.client.support.support.supportcontact.nttffecontactlist.NTTFFEContactListCP
         */
        public Object getNttFFeCP() {

            ContactListCP contactListCP = createContactListCP(RenrakuKbnCdConstants.NTTFFE_ORGANIZATION);
            if (MHH.isDebug()) {
                MHH.debug("「連絡・配信」→「Ｆ／ＦＥ連絡」画面間パラメータ：" + contactListCP);
            }
            return contactListCP;
        }

        /**
         * <p>[概 要] 電力会社連絡の表示可能フラグを返します。</p>
         * <p>[詳 細] フレームの表示判定ロジックを組み込んでください。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public boolean canVisibleEpc() {

            return isVisbleContactList;
        }

        /**
         * <p>[概 要] 次画面への画面間パラメータを返します。</p>
         * <p>[詳 細] 連絡先区分は「電力会社連絡」を設定します。</p>
         * <p>[備 考] 制御系画面からの呼び出しの場合は、ContactListCPを返却してください。<br>
         *            監視系画面からの呼び出しの場合は、EPCContactListInitCPを返却してください。</p>
         * @return 画面間パラメータ
         * @see ContactListCP
         * @see jp.co.ntt_f.ops.client.support.support.supportcontact.epccontactlist.EPCContactListInitCP
         */
        public Object getEpcCP() {

            ContactListCP contactListCP = createContactListCP(RenrakuKbnCdConstants.EPC);
            if (MHH.isDebug()) {
                MHH.debug("「連絡・配信」→「電力会社連絡」画面間パラメータ：" + contactListCP);
            }
            return contactListCP;
        }

        /**
         * <p>[概 要] メーカの表示可能フラグを返します。</p>
         * <p>[詳 細] フレームの表示判定ロジックを組み込んでください。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public boolean canVisibleMaker() {

            return isVisbleContactList;
        }

        /**
         * <p>[概 要] 次画面への画面間パラメータを返します。</p>
         * <p>[詳 細] 連絡先区分は「メーカ」を設定します。</p>
         * <p>[備 考] 制御系画面からの呼び出しの場合は、ContactListCPを返却してください。<br>
         *            監視系画面からの呼び出しの場合は、MakerContactListInitCPを返却してください。</p>
         * @return 画面間パラメータ
         * @see ContactListCP
         * @see jp.co.ntt_f.ops.client.support.support.supportcontact.makercontactlist.MakerContactListInitCP
         */
        public Object getMakerCP() {
            DispEquipInfoBO dispEquipInfo = this.tableRow
            .getReceptEquipInfoBO().getDispEquipInfoBO();
            ContactListCP contactListCP = createContactListCP(RenrakuKbnCdConstants.MAKER);
            contactListCP.setSotiId(dispEquipInfo.getDivId());
            contactListCP.setGoki(dispEquipInfo.getGoki());
            contactListCP.setFloorCd(dispEquipInfo.getFloorCd());
            if (MHH.isDebug()) {
                MHH.debug("「連絡・配信」→「メーカ連絡」画面間パラメータ：" + contactListCP);
            }
            return contactListCP;
        }

        /**
         * <p>[概 要] 調達先の表示可能フラグを返します。</p>
         * <p>[詳 細] フレームの表示判定ロジックを組み込んでください。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public boolean canVisibleSupplier() {

            return isVisbleContactList;
        }

        /**
         * <p>[概 要] 次画面への画面間パラメータを返します。</p>
         * <p>[詳 細] 連絡先区分は「調達先」を設定します。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 画面間パラメータ
         * @see ContactListCP
         */
        public ContactListCP getSupplierCP() {

            ContactListCP contactListCP = createContactListCP(RenrakuKbnCdConstants.SUPPLIER);
            if (MHH.isDebug()) {
                MHH.debug("「連絡・配信」→「調達先」画面間パラメータ：" + contactListCP);
            }
            return contactListCP;
        }

        /**
         * <p>[概 要] ビルの表示可能フラグを返します。</p>
         * <p>[詳 細] フレームの表示判定ロジックを組み込んでください。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public boolean canVisibleBill() {

            return isVisbleContactList;
        }

        /**
         * <p>[概 要] 次画面への画面間パラメータを返します。</p>
         * <p>[詳 細] 連絡先区分は「ビル」を設定します。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 画面間パラメータ
         * @see ContactListCP
         */
        public ContactListCP getBillCP() {

            ContactListCP contactListCP = createContactListCP(RenrakuKbnCdConstants.BILL);
            if (MHH.isDebug()) {
                MHH.debug("「連絡・配信」→「ビル」画面間パラメータ：" + contactListCP);
            }
            return contactListCP;
        }

        /**
         * <p>[概 要] その他の表示可能フラグを返します。</p>
         * <p>[詳 細] フレームの表示判定ロジックを組み込んでください。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public boolean canVisibleOther() {

            return isVisbleContactList;
        }

        /**
         * <p>[概 要] 次画面への画面間パラメータを返します。</p>
         * <p>[詳 細] 連絡先区分は「その他」を設定します。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 画面間パラメータ
         * @see ContactListCP
         */
        public ContactListCP getOtherCP() {

            ContactListCP contactListCP = createContactListCP(RenrakuKbnCdConstants.OTHER);
            if (MHH.isDebug()) {
                MHH.debug("「連絡・配信」→「その他」画面間パラメータ：" + contactListCP);
            }
            return contactListCP;
        }

        /**
         * <p>[概 要] 「ビル」の表示可能フラグを返します。</p>
         * <p>[詳 細] フレームの表示判定ロジックを組み込んでください。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public boolean canVisibleEventHistorySrchClOfBill() {

            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();
            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 次画面への画面間パラメータを返します。</p>
         * <p>[詳 細] 「ビル」用のパラメータを作成してください。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 画面間パラメータ
         * @see EventHistorySrchCP
         */
        public EventHistorySrchCP getEventHistorySrchCpOfBill() {

            EventHistorySrchCP eventHistorySrchCP = createEventHistorySrchCP();
            if (MHH.isDebug()) {
                MHH.debug("「イベント履歴」→「ビル」画面間パラメータ：" + eventHistorySrchCP);
            }
            return eventHistorySrchCP;
        }

        /**
         * <p>[概 要] 「設備」の表示可能フラグを返します。</p>
         * <p>[詳 細] フレームの表示判定ロジックを組み込んでください。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public boolean canVisibleEventHistorySrchClOfEquip() {

            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();
            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 次画面への画面間パラメータを返します。</p>
         * <p>[詳 細] 「設備」用のパラメータを作成してください。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 画面間パラメータ
         * @see EventHistorySrchCP
         */
        public EventHistorySrchCP getEventHistorySrchCpOfEquip() {

            DispEquipInfoBO dispEquipInfo = this.tableRow
                .getReceptEquipInfoBO().getDispEquipInfoBO();
            EventHistorySrchCP eventHistorySrchCP = createEventHistorySrchCP();
            eventHistorySrchCP.setSotiId(dispEquipInfo.getDivId());
            eventHistorySrchCP.setSotignCd(dispEquipInfo.getSotignCd());
            eventHistorySrchCP.setFloorCd(dispEquipInfo.getFloorCd());
            eventHistorySrchCP.setSisnkaiCd(dispEquipInfo.getSisnkaiCd());
            eventHistorySrchCP.setSisnjgshCd(dispEquipInfo.getSisnjgshCd());
            if (MHH.isDebug()) {
                MHH.debug("「イベント履歴」→「設備」画面間パラメータ：" + eventHistorySrchCP);
            }
            return eventHistorySrchCP;
        }

        /**
         * <p>[概 要] イベント履歴検索条件設定機能の画面間遷移パラメータを
         *            作成しビル情報までを設定したパラメータを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return イベント履歴検索条件設定機能の画面間遷移パラメータ
         */
        private EventHistorySrchCP createEventHistorySrchCP() {

            InstBilInfoBO instBilInfoBO = regIntMeasDispCL.getInstBilInfoBO();
            // イベント履歴検索条件設定機能の画面間遷移パラメータ
            EventHistorySrchCP eventHistorySrchCP = new EventHistorySrchCP();

            // 東西ＯＰＣ識別ＣＤ
            eventHistorySrchCP.setWeOpcFlg(instBilInfoBO.getOpssbtCd());
            // 画面フラグ    （未設定）
            // 対応基本ＩＤ   （未設定）
            // ブロック支店ＣＤ
            eventHistorySrchCP.setSitenCd(instBilInfoBO.getSitenCd());
            // 県域支店ＣＤ
            eventHistorySrchCP.setEigyoCd(instBilInfoBO.getEigyoCd());
            // サービスセンタＣＤ
            eventHistorySrchCP.setScCd(instBilInfoBO.getScCd());
            // ビルＩＤ
            eventHistorySrchCP.setBillId(instBilInfoBO.getBillId());

            return eventHistorySrchCP;
        }

        /**
         * <p>[概 要] コンテキストメニューの「連絡・配信」が表示可能かどうか判定しその結果を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示可能な場合は true そうでない場合は false
         */
        private boolean canShowContactList() {

            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            if (!clientCommonInfo.isCustomerUser()) {
                try {
                    List snapShot = table.getSnapShotGroupRowList();
                    InstBilInfoBO instBilInfoBO = regIntMeasDispCL
                        .getInstBilInfoBO();
                    TextHelper textHelper = regIntMeasDispCL.getTextHelper();
                    ComAlarmBilStatInfo comAlarmBilStatInfo = regIntMeasDispCL
                        .getComAlarmBilStatInfo();
                    xmlForPrint = RegIntMeasDispXMLCreator
                        .createRegIntMeasDispXML(instBilInfoBO, textHelper,
                            comAlarmBilStatInfo, snapShot);

                    //CWK2-0299SI4 修正開始
//                    xmlForImode = RegIntMeasDispXMLCreator
//                        .createRegIntMeasDispXMLforImode(instBilInfoBO,
//                            textHelper, comAlarmBilStatInfo, snapShot);
                    xmlForImode = RegIntMeasDispXMLCreator
                    .createRegIntMeasDispXMLforImode(instBilInfoBO,
                        textHelper, comAlarmBilStatInfo, tableRow);
                    //CWK2-0299SI4 修正終了
                } catch (Exception e) {
                    // システム異常ログを出力
                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
                    logHelper.setUserId((ClientCommonInfo.getInstance())
                        .getUserId());
                    logHelper.setMessageId("CZ00102");
                    logHelper.setException(e);
                    logHelper.writeLog();
                }
                return true;
            }
            return false;
        }

        /**
         * <p>[概 要] 指定された連絡先区分ＣＤの連絡先一覧画面引渡しパラメータを
         *            作成しビル情報までを設定したパラメータを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param renrakuKbn 連絡先区分ＣＤ
         * @return 連絡先一覧画面引渡しパラメータ
         */
        private ContactListCP createContactListCP(int renrakuKbn) {

            InstBilInfoBO instBilInfoBO = regIntMeasDispCL.getInstBilInfoBO();
            // 連絡先一覧画面引渡しパラメータ
            ContactListCP contactListCP = new ContactListCP();
            contactListCP.setOpcSbtCd(instBilInfoBO.getOpssbtCd());
            contactListCP.setSitenCd(instBilInfoBO.getSitenCd());
            contactListCP.setEigyoCd(instBilInfoBO.getEigyoCd());
            contactListCP.setScCd(instBilInfoBO.getScCd());
            contactListCP.setBillId(instBilInfoBO.getBillId());
            contactListCP.setGamenId(RegIntMeasDispCL.FUNCTION_ID);
            contactListCP.setPcImageXml(xmlForPrint);
            contactListCP.setImImageXml(xmlForImode);
            //v4-02 修正開始
            //contactListCP.setPcXsltFileNm("RegIntMeasDisp.xsl");
            contactListCP.setPcXsltFileNm("MailRegIntMeasDisp.xsl");
            //v4-02 修正終了
            contactListCP.setImXsltFileNm("ImodeXslCtrl01.xsl");
            contactListCP.setRenrakuKbn(renrakuKbn);
            return contactListCP;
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
                    BaseDialog dialog = BaseDialog.createDialog(regIntMeasDispCL,
                            RegIntMeasDispCL.FUNCTION_NAME, null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR,
                            MESSAGE_ID_CONNECT_EXCEPTION, MESSAGE_PARAM);

                    dialog.showDialog();
                } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.OPC_ERROR_CD) {
                    BaseDialog dialog = BaseDialog.createDialog(regIntMeasDispCL,
                            RegIntMeasDispCL.FUNCTION_NAME, null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, GET_OPC_ERROR);

                    dialog.showDialog();
                } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.SYS_ERROR_CD) {
                    BaseDialog dialog = BaseDialog.createDialog(regIntMeasDispCL,
                            RegIntMeasDispCL.FUNCTION_NAME, null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);

                    dialog.showDialog();
                } else {
                    // III-V1-5-11 追加終了
                    BaseDialog dialog = BaseDialog.createDialog(regIntMeasDispCL,
                        RegIntMeasDispCL.FUNCTION_NAME, null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_URL_ERROR,
                        new String[] {String.valueOf(code)});
    
                    dialog.showDialog();
    
                // II-V1-5-7 変更開始
                    writeWarningLog(MESSAGE_ID_URL_WARN_LOG, new String[] {String.valueOf(code)});
                // III-V1-5-11 追加行
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("他システム連携機能（Ｗｅｂ起動処理）からの返却値は正常です。"
                            + "返却値：" + code);
                }
            }
            // II-V1-5-7 変更終了
        }

        /**
         * <p>[概 要] 外部システムを URL 起動処理の例外の通知を受けます。</p>
         * <p>[詳 細] このときにログの出力は行っていません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param e 外部システムを URL 起動処理の例外
         */
        public void callBackExternalSystemUrlException(Exception e) {

            // 入らないはず

            BaseDialog dialog = BaseDialog.createDialog(regIntMeasDispCL,
                RegIntMeasDispCL.FUNCTION_NAME, null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);
            dialog.showDialog();
            // ログ出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            // II-V1-5-7 変更行
            //logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
            logHelper.setMessageId(LOG_MESSAGE_ID_EXCEPTION);
            // Exception を付与
            logHelper.setException(e);
            logHelper.writeLog();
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
            logHelper.setExecutorName(regIntMeasDispCL.getTitle());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(messageId);
            logHelper.setMessageValues(messageValues);
            logHelper.writeLog();
        }

        /**
         * <p>[概 要] メニューアイテム「警報マスク一覧」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「警報マスク一覧」の表示可能フラグ
         */
        public boolean canVisibleAlarmMask() {

            MHH.debug("canVisibleAlarmMask()");
            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            return !clientCommonInfo.isCustomerUser();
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
         * <p>[概 要] メニューアイテム「診断情報」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「診断情報」の表示可能フラグ
         */
        public boolean canVisibleCheckInfo() {

            // 端末共通情報を取得
            ClientCommonInfo cci = ClientCommonInfo.getInstance();

            if (UserInfoUtil.isCustomerUser(cci.getUserKbnCd())) {
                // お客様端末の場合（ユーザ区分コードが 21 ）

                // 端末共通情報・機能番号を取得
                int[] functionNumber = cci.getFunctionNo();
                if (functionNumber != null) {
                    int length = functionNumber.length;
                    for (int i = 0; i < length; i++) {
                        if (FunctionNumConstants.CHECKUP_INFORMATION == functionNumber[i]) {

                            // *1：端末共通情報・機能番号に診断情報表示機能存在する場合
                            DispEquipInfoBO dispEquipInfo = tableRow
                                .getReceptEquipInfoBO().getDispEquipInfoBO();

                            //CWK2-0075SP 修正開始
                            //// 設備状態情報
                            //EquipStatInfoBO[] equipStatInfoBO = regIntMeasDispCL
                            //    .getEquipStatInfoBO();
                            //length = 0;
                            //if (equipStatInfoBO != null) {
                            //    length = equipStatInfoBO.length;
                            //    for (int j = 0; j < length; j++) {
                            //        if (equipStatInfoBO[j].getSotiId().equals(
                            //            dispEquipInfo.getDivId())) {

                            //            equipStatInfo = equipStatInfoBO[j];

                            //            // *2：診断機能付き装置である場合
                            //            //  ・設備情報取得パラメータ・装置区分ＣＤ（1、5、11以外）
                            //            //    ※子装置の場合は親装置で判断する
                            //            int sotikbnCd = equipStatInfo
                            //               .getSotikbnCd();

                            // 設備詳細情報
                            EquipDetailInfoBO[] equipDetailInfoBO = regIntMeasDispCL
                                .getEquipDetailInfoBO();
                            length = 0;
                            if (equipDetailInfoBO != null) {
                                length = equipDetailInfoBO.length;
                                for (int j = 0; j < length; j++) {
                                    if (equipDetailInfoBO[j].getSotiId().equals(
                                        dispEquipInfo.getDivId())) {

                                        equipDetailInfo = equipDetailInfoBO[j];

                                        // *2：診断機能付き装置である場合
                                        //  ・設備情報取得パラメータ・装置区分ＣＤ（1、5、11以外）
                                        //    ※子装置の場合は親装置で判断する
                                        int sotikbnCd = equipDetailInfo.getSotikbnCd();
                            //CWK2-0075SP 修正終了

                                        if (sotikbnCd != NullValueConstants.INT_NULL
                                            && sotikbnCd != SotiKbnCdConstants.OLD_ELECTRIC_POWER
                                            && sotikbnCd != SotiKbnCdConstants.ADDITION_UNIT
                                            && sotikbnCd != SotiKbnCdConstants.OTHER) {
                                            // メニューアイテム「診断情報」表示可能
                                            return true;
                                        }
                                    }
                                }
                            }
                            break;
                        }
                    }
                }
            } else {
                // 監視系端末の場合（上記以外）

                DispEquipInfoBO dispEquipInfo = tableRow.getReceptEquipInfoBO()
                    .getDispEquipInfoBO();
                //CWK2-0075SP 修正開始
                //// 設備状態情報
                //EquipStatInfoBO[] equipStatInfoBO = regIntMeasDispCL
                //    .getEquipStatInfoBO();
                //int length = 0;
                //if (equipStatInfoBO != null) {
                //    length = equipStatInfoBO.length;
                //    for (int i = 0; i < length; i++) {
                //        if (equipStatInfoBO[i].getSotiId().equals(
                //            dispEquipInfo.getDivId())) {
                //            equipStatInfo = equipStatInfoBO[i];
                //            //                EquipStatInfoBO equipStatInfoBO = tableRow.getEquipStatInfoBO();
                //            // *2：診断機能付き装置である場合
                //            //  ・設備情報取得パラメータ・装置区分ＣＤ（1、5、11以外）
                //            //    ※子装置の場合は親装置で判断する
                //            int sotikbnCd = equipStatInfo.getSotikbnCd();

                // 設備詳細情報
                EquipDetailInfoBO[] equipDetailInfoBO = regIntMeasDispCL
                    .getEquipDetailInfoBO();
                int length = 0;
                if (equipDetailInfoBO != null) {
                    length = equipDetailInfoBO.length;
                    for (int i = 0; i < length; i++) {
                        if (equipDetailInfoBO[i].getSotiId().equals(
                            dispEquipInfo.getDivId())) {
                            equipDetailInfo = equipDetailInfoBO[i];

                            // *2：診断機能付き装置である場合
                            //  ・設備情報取得パラメータ・装置区分ＣＤ（1、5、11以外）
                            //    ※子装置の場合は親装置で判断する
                            int sotikbnCd = equipDetailInfo.getSotikbnCd();

                            if (sotikbnCd != NullValueConstants.INT_NULL
                                && sotikbnCd != SotiKbnCdConstants.OLD_ELECTRIC_POWER
                                && sotikbnCd != SotiKbnCdConstants.ADDITION_UNIT
                                && sotikbnCd != SotiKbnCdConstants.OTHER) {
                //CWK2-0075SP 修正終了

                                return true;
                            }
                        }
                    }
                }
            }
            return false;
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
         * <p>[概 要] メニューアイテム「地図情報」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「地図情報」の表示可能フラグ
         */
        public boolean canVisibleMapInfo() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            if (clientCommonInfo.isCustomerUser()) {
                // お客様端末の場合（ユーザ区分コードが 21 ）

                // メニューアイテム「地図情報」は表示不可
                return false;
            // II-V1-5-7 変更開始
            //} else {
            // 監視系端末の場合（上記以外）
                //// 端末共通情報の地図情報表示システムフラグが true の場合表示可能
                //return clientCommonInfo.isMapSystemFlag();
            }
            return true;
            // II-V1-5-7 変更終了
        }

        /**
         * <p>[概 要] メニューアイテム「運転状態」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「運転状態」の表示可能フラグ
         */
        public boolean canVisibleOpeStatInfo() {

            ClientCommonInfo cci = ClientCommonInfo.getInstance();
            if (UserInfoUtil.isCustomerUser(cci.getUserKbnCd())) {
                // お客様端末の場合（ユーザ区分コードが 21 ）

                // 端末共通情報・機能番号を取得
                int[] functionNumber = cci.getFunctionNo();
                if (functionNumber != null) {
                    int length = functionNumber.length;
                    for (int i = 0; i < length; i++) {
                        if (FunctionNumConstants.OPERATION_SITUATION == functionNumber[i]) {
                            // *1：端末共通情報・機能番号に運転状況設定機能存在する場合

                            DispEquipInfoBO dispEquipInfo = tableRow
                                .getReceptEquipInfoBO().getDispEquipInfoBO();

                            if (dispEquipInfo.getSotiIfCd() == SotiIfCdConstants.SNMP) {
                                // ＳＮＭＰ装置の場合
                                return true;
                            }

                            //CWK2-0075SP 修正開始
                            //// 設備状態情報
                            //EquipStatInfoBO[] equipStatInfoBO = regIntMeasDispCL
                            //    .getEquipStatInfoBO();
                            //length = 0;
                            //if (equipStatInfoBO != null) {
                            //    length = equipStatInfoBO.length;
                            //    for (int j = 0; j < length; j++) {
                            //        if (equipStatInfoBO[j].getSotiId().equals(
                            //            dispEquipInfo.getDivId())) {
                            //            // ②運転状態情報項目がある場合
                            //            // ・設備情報取得パラメータ・処理番号（最小）設定あり
                            //            if (equipStatInfoBO[j].getShoriNoMin() != null) {
                            //               equipStatInfo = equipStatInfoBO[j];

                            // 設備詳細情報
                            EquipDetailInfoBO[] equipDetailInfoBO = regIntMeasDispCL
                                .getEquipDetailInfoBO();
                            length = 0;
                            if (equipDetailInfoBO != null) {
                                length = equipDetailInfoBO.length;
                                for (int j = 0; j < length; j++) {
                                    if (equipDetailInfoBO[j].getSotiId().equals(
                                        dispEquipInfo.getDivId())) {
                                        // ②運転状態情報項目がある場合
                                        // ・設備情報取得パラメータ・処理番号（最小）設定あり
                                        if (equipDetailInfoBO[j].getShoriNoMin() != null) {
                                            equipDetailInfo = equipDetailInfoBO[j];
                            //CWK2-0075SP 修正終了

                                            return true;
                                        }
                                    }
                                }
                            }
                            break;
                        }
                    }
                }

            } else {
                // 監視系端末の場合（上記以外）

                // 収容設備情報
                ReceptEquipInfoBO receptEquipInfoBO = tableRow
                    .getReceptEquipInfoBO();

                // 表示装置情報
                DispEquipInfoBO dispEquipInfo = receptEquipInfoBO
                    .getDispEquipInfoBO();

                if (dispEquipInfo.getSotiIfCd() == SotiIfCdConstants.SNMP) {
                    // ＳＮＭＰ装置の場合
                    return true;
                }

                //CWK2-0075SP 修正開始
                //// 設備状態情報
                //EquipStatInfoBO[] equipStatInfoBO = regIntMeasDispCL
                //    .getEquipStatInfoBO();
                //int length = 0;
                //if (equipStatInfoBO != null) {
                //    length = equipStatInfoBO.length;
                //    for (int j = 0; j < length; j++) {
                //        if (equipStatInfoBO[j].getSotiId().equals(
                //            dispEquipInfo.getDivId())) {
                //            // ②運転状態情報項目がある場合
                //            // ・設備情報取得パラメータ・処理番号（最小）設定あり
                //            if (equipStatInfoBO[j].getShoriNoMin() != null) {
                //                equipStatInfo = equipStatInfoBO[j];

                // 設備詳細情報
                EquipDetailInfoBO[] equipDetailInfoBO = regIntMeasDispCL
                    .getEquipDetailInfoBO();
                int length = 0;
                if (equipDetailInfoBO != null) {
                    length = equipDetailInfoBO.length;
                    for (int j = 0; j < length; j++) {
                        if (equipDetailInfoBO[j].getSotiId().equals(
                            dispEquipInfo.getDivId())) {
                            // ②運転状態情報項目がある場合
                            // ・設備情報取得パラメータ・処理番号（最小）設定あり
                            if (equipDetailInfoBO[j].getShoriNoMin() != null) {
                                equipDetailInfo = equipDetailInfoBO[j];
                //CWK2-0075SP 修正終了

                                return true;
                            }
                        }
                    }
                }
            }
            return false;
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
         * <p>[概 要] 保守支援WebB・警報マスク受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・警報マスク受取パラメータ
         */
        public IAlarmMaskCP getAlarmMaskCP() {

            AlarmMaskCP alarmMaskCP = new AlarmMaskCP();
            // 結果の呼び戻しを設定
            alarmMaskCP.setExternalSystemUrlCallBack(this);
            // 画面のビル情報を取得
            InstBilInfoBO instBilInfoBO = regIntMeasDispCL.getInstBilInfoBO();
            // 画面表示しているビルのビルＩＤを設定
            alarmMaskCP.setBillId(instBilInfoBO.getBillId());
            // 画面表示しているビルの県域支店ＣＤを設定
            alarmMaskCP.setEigyoCd(instBilInfoBO.getEigyoCd());

            //IV-V1-2-1 追加開始
            // 画面表示しているビルのＯＰＣ識別ＣＤを設定
            alarmMaskCP.setOpcsbtCd(instBilInfoBO.getOpssbtCd());
            //IV-V1-2-1 追加終了
            if (MHH.isDebug()) {
                MHH.debug("保守支援WebB・警報マスク受取パラメータ：" + alarmMaskCP);
            }
            return alarmMaskCP;
        }

        /**
         * <p>[概 要] 保守支援WebB・ビル情報受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・ビル情報受取パラメータ
         */
        public IBilInfoCP getBilInfoCP() {

            BilInfoCP bilInfoCP = new BilInfoCP();
            // 結果の呼び戻しを設定
            bilInfoCP.setExternalSystemUrlCallBack(this);
            // 画面のビル情報を取得
            InstBilInfoBO instBilInfoBO = regIntMeasDispCL.getInstBilInfoBO();
            // 画面表示しているビルのビルＩＤを設定
            bilInfoCP.setBillId(instBilInfoBO.getBillId());
            // 画面表示しているビルの県域支店ＣＤを設定
            bilInfoCP.setEigyoCd(instBilInfoBO.getEigyoCd());
            if (MHH.isDebug()) {
                MHH.debug("保守支援WebB・ビル情報受取パラメータ：" + bilInfoCP);
            }
            return bilInfoCP;
        }

        /**
         * <p>[概 要] Ｐ－ＣＡＤ・ＣＡＤ情報表示受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return Ｐ－ＣＡＤ・ＣＡＤ情報表示受取パラメータ
         */
        public ICADInfoDispCP getCADInfoDispCP() {

            CADInfoDispCP cADInfoDispCP = new CADInfoDispCP();
            cADInfoDispCP.setExternalSystemUrlCallBack(this);
            if (MHH.isDebug()) {
                MHH.debug("Ｐ－ＣＡＤ・ＣＡＤ情報表示受取パラメータ：" + cADInfoDispCP);
            }
            return cADInfoDispCP;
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

            // 画面表示形式の文字列作成クラスを取得
            InstBilInfoBO instBilInfoBO = regIntMeasDispCL.getInstBilInfoBO();

            // 現在画面に表示しているビル情報を取得
            TextHelper textHelper = regIntMeasDispCL.getTextHelper();

            // ブロック支店ＣＤを設定
            checkInfoDispCP.setSitenCd(instBilInfoBO.getSitenCd());
            // ブロック支店名称を設定
            checkInfoDispCP.setSitenNm(instBilInfoBO.getSitenNm());
            // 東西ＯＰＣ識別ＣＤを設定
            checkInfoDispCP.setOpssbtCd(instBilInfoBO.getOpssbtCd());
            // 県域支店ＣＤを設定
            checkInfoDispCP.setEigyoCd(instBilInfoBO.getEigyoCd());
            // 県域支店名称を設定
            checkInfoDispCP.setEigyoNm(instBilInfoBO.getEigyoNm());
            // サービスセンタＣＤを設定
            checkInfoDispCP.setScCd(instBilInfoBO.getScCd());
            // サービスセンタ名称を設定
            checkInfoDispCP.setScNm(instBilInfoBO.getScNm());
            // 資産管理会社ＣＤを設定
            checkInfoDispCP.setSisnkaiCd(instBilInfoBO.getSisnkaiCd());
            // 資産管理会社名称を設定
            checkInfoDispCP.setSisnkaiNm(instBilInfoBO.getSisnkaiNm());
            // ビルＩＤを設定
            checkInfoDispCP.setBillId(instBilInfoBO.getBillId());
            // ビル名称を設定
            checkInfoDispCP.setBillNm(instBilInfoBO.getBillNm());
            // ビル読み仮名を設定
            checkInfoDispCP.setBillKnm(instBilInfoBO.getBillKnm());
            // ビルランクＣＤを設定
            checkInfoDispCP.setBlrankCd(instBilInfoBO.getBlrankCd());
            // ビルランクを設定
            checkInfoDispCP.setBlrankNm(textHelper.getBlrank(instBilInfoBO
                .getBlrankCd()));

            //CWK2-0075SP 修正開始
            // 監視装置ＩＤを設定
            //checkInfoDispCP.setSotiId(equipStatInfo.getOyaSotiId());
            // 子監視装置ＩＤを設定
            //checkInfoDispCP.setKoSotiId(equipStatInfo.getKoSotiId());

            // 監視装置ＩＤを設定
            checkInfoDispCP.setSotiId(equipDetailInfo.getOyaSotiId());

            // 子監視装置ＩＤを設定
            checkInfoDispCP.setKoSotiId(equipDetailInfo.getKoSotiId());
            //CWK2-0075SP 修正終了

            // 選択行の表示装置情報を取得
            DispEquipInfoBO dispEquipInfo = tableRow.getReceptEquipInfoBO()
                .getDispEquipInfoBO();

            // 設置フロアＣＤを設定
            checkInfoDispCP.setFloorCd(dispEquipInfo.getFloorCd());

            // 設置フロア名称を設定
            checkInfoDispCP.setFloorNm(dispEquipInfo.getFloorNm());

            // 監視装置名称（共有）を設定
            checkInfoDispCP.setSotNm1(dispEquipInfo.getDivNm1());

            // 監視装置名称（個別）を設定
            checkInfoDispCP.setSotNm2(dispEquipInfo.getDivNm2());

            // 号器を設定
            checkInfoDispCP.setGoki(dispEquipInfo.getGoki());

            // 設備資産管理会社ＣＤを設定
            checkInfoDispCP.setSisnkaiCd2(dispEquipInfo.getSisnkaiCd());

            // 設備資産管理会社名称を設定
            checkInfoDispCP.setSisnkaiNm2(dispEquipInfo.getSisnkaiNm());

            // 設備資産管理事業所ＣＤを設定
            checkInfoDispCP.setSisnjgshCd(dispEquipInfo.getSisnjgshCd());

            // 設備資産管理事業所名称を設定
            checkInfoDispCP.setSisnjgshNm(dispEquipInfo.getSisnjgshNm());

            // 診断グループ識別を設定
            checkInfoDispCP.setShindanG(null);
            if (MHH.isDebug()) {
                MHH.debug("診断情報表示画面受取パラメータ：" + checkInfoDispCP);
            }
            return checkInfoDispCP;
        }

        /**
         * <p>[概 要] 保守支援WebB・周知・規制情報受取パラメータ「ビル」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・周知・規制情報受取パラメータ「ビル」
         */
        public IComknowRgltInfoCP getComknowRgltInfoCPBil() {

            ComknowRgltInfoCP comknowRgltInfoCP = new ComknowRgltInfoCP();
            // 表示区分にビルを設定
            comknowRgltInfoCP
                .setType(SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_BILL);
            // 結果の呼び戻しを設定
            comknowRgltInfoCP.setExternalSystemUrlCallBack(this);
            // 選択行より収容装置情報を取得
            ReceptEquipInfoBO receptEquipInfo = tableRow.getReceptEquipInfoBO();
            // 収容装置情報より表示装置情報を取得
            DispEquipInfoBO dispEquipInfo = receptEquipInfo
                .getDispEquipInfoBO();
            // 監視装置ＩＤを設定
            comknowRgltInfoCP.setSotiId(dispEquipInfo.getDivId());
            // 画面のビル情報を取得
            InstBilInfoBO instBilInfoBO = regIntMeasDispCL.getInstBilInfoBO();
            // 画面表示しているビルのビルＩＤを設定
            comknowRgltInfoCP.setBillId(instBilInfoBO.getBillId());
            // 画面表示しているビルの県域支店ＣＤを設定
            comknowRgltInfoCP.setEigyoCd(instBilInfoBO.getEigyoCd());
            if (MHH.isDebug()) {
                MHH.debug("保守支援WebB・周知・規制情報受取パラメータ「ビル」：" + comknowRgltInfoCP);
            }
            return comknowRgltInfoCP;
        }

        /**
         * <p>[概 要] 保守支援WebB・周知・規制情報受取パラメータ「設備」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・周知・規制情報受取パラメータ「設備」
         */
        public IComknowRgltInfoCP getComknowRgltInfoCPEquip() {

            ComknowRgltInfoCP comknowRgltInfoCP = new ComknowRgltInfoCP();
            // 表示区分にビルを設定
            comknowRgltInfoCP
                .setType(SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_EQUIP);
            // 結果の呼び戻しを設定
            comknowRgltInfoCP.setExternalSystemUrlCallBack(this);
            // 選択行より収容装置情報を取得
            ReceptEquipInfoBO receptEquipInfo = tableRow.getReceptEquipInfoBO();
            // 収容装置情報より表示装置情報を取得
            DispEquipInfoBO dispEquipInfo = receptEquipInfo
                .getDispEquipInfoBO();
            // 監視装置ＩＤを設定
            comknowRgltInfoCP.setSotiId(dispEquipInfo.getDivId());
            // 画面のビル情報を取得
            InstBilInfoBO instBilInfoBO = regIntMeasDispCL.getInstBilInfoBO();
            // 画面表示しているビルのビルＩＤを設定
            comknowRgltInfoCP.setBillId(instBilInfoBO.getBillId());
            // 画面表示しているビルの県域支店ＣＤを設定
            comknowRgltInfoCP.setEigyoCd(instBilInfoBO.getEigyoCd());
            if (MHH.isDebug()) {
                MHH.debug("保守支援WebB・周知・規制情報受取パラメータ「設備」：" + comknowRgltInfoCP);
            }
            return comknowRgltInfoCP;
        }

        /**
         * <p>[概 要] 保守支援WebB・設備情報受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・設備情報受取パラメータ
         */
        public IEquipInfoCP getEquipInfoCP() {

            EquipInfoCP equipInfoCP = new EquipInfoCP();
            // 結果の呼び戻しを設定
            equipInfoCP.setExternalSystemUrlCallBack(this);
            // 選択行より収容装置情報を取得
            ReceptEquipInfoBO receptEquipInfo = tableRow.getReceptEquipInfoBO();
            // 収容装置情報より表示装置情報を取得
            DispEquipInfoBO dispEquipInfo = receptEquipInfo
                .getDispEquipInfoBO();
            // 監視装置ＩＤを設定
            equipInfoCP.setSotiId(dispEquipInfo.getDivId());
            // 画面のビル情報を取得
            InstBilInfoBO instBilInfoBO = regIntMeasDispCL.getInstBilInfoBO();
            // 画面表示しているビルのビルＩＤを設定
            equipInfoCP.setBillId(instBilInfoBO.getBillId());
            // 画面表示しているビルの県域支店ＣＤを設定
            equipInfoCP.setEigyoCd(instBilInfoBO.getEigyoCd());
            if (MHH.isDebug()) {
                MHH.debug("保守支援WebB・設備情報受取パラメータ：" + equipInfoCP);
            }
            return equipInfoCP;
        }

        /**
         * <p>[概 要] 保守支援WebA・定時計測表示機能受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebA・定時計測表示機能受取パラメータ
         */
        public IFixtimeMeasDispFuncCP getFixtimeMeasDispFuncCP() {

            FixtimeMeasDispFuncCP fixtimeMeasDispFuncCP = new FixtimeMeasDispFuncCP();
            // 結果の呼び戻しを設定
            fixtimeMeasDispFuncCP.setExternalSystemUrlCallBack(this);
            // 画面のビル情報を取得
            InstBilInfoBO instBilInfoBO = regIntMeasDispCL.getInstBilInfoBO();
            // 画面表示しているビルの東西OPC識別CDを設定
            fixtimeMeasDispFuncCP.setOpcsbtCd(instBilInfoBO.getOpssbtCd());
            // 画面表示しているビルのビルＩＤを設定
            fixtimeMeasDispFuncCP.setBillId(instBilInfoBO.getBillId());
            if (MHH.isDebug()) {
                MHH.debug("保守支援WebA・定時計測表示受取パラメータ：" + fixtimeMeasDispFuncCP);
            }
            return fixtimeMeasDispFuncCP;
        }

        /**
         * <p>[概 要] 地図システム・地図情報受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 地図システム・地図情報受取パラメータ
         */
        public IMapSysCP getMapInfoCP() {

            MapSysCP mapSysCP = new MapSysCP();

            // II-V1-5-7 追加行
            mapSysCP.setExternalSystemUrlCallBack(this);

            // 画面のビル情報を取得
            InstBilInfoBO instBilInfoBO = regIntMeasDispCL.getInstBilInfoBO();
            // 画面表示しているビルのビルＩＤを設定
            mapSysCP.setBillId(instBilInfoBO.getBillId());
            if (MHH.isDebug()) {
                MHH.debug("地図システム・地図情報受取パラメータ：" + mapSysCP);
            }
            return mapSysCP;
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

            // 画面表示形式の文字列作成クラスを取得
            InstBilInfoBO instBilInfoBO = regIntMeasDispCL.getInstBilInfoBO();

            // ブロック支店ＣＤを設定
            opeStatInfoCP.setSitenCd(instBilInfoBO.getSitenCd());
            // 東西ＯＰＣ識別ＣＤを設定
            opeStatInfoCP.setOpcSbtCd(instBilInfoBO.getOpssbtCd());
            // 県域支店ＣＤを設定
            opeStatInfoCP.setEigyoCd(instBilInfoBO.getEigyoCd());
            // サービスセンタＣＤを設定
            opeStatInfoCP.setScCd(instBilInfoBO.getScCd());
            // ビルＩＤを設定
            opeStatInfoCP.setBillId(instBilInfoBO.getBillId());

            // 選択行の表示装置情報を取得
            DispEquipInfoBO dispEquipInfo = tableRow.getReceptEquipInfoBO()
                .getDispEquipInfoBO();

            // 運転状態情報表示画面
            if (dispEquipInfo.getSotiIfCd() == SotiIfCdConstants.SNMP) {
                // 設備Ｉ／Ｆ種別が“ＳＮＭＰ装置”の場合、“全項目” を設定

                // 表示装置の監視装置ＩＤを設定
                opeStatInfoCP.setSotiId(dispEquipInfo.getDivId());
                // 運転状態情報項目名称を設定
                opeStatInfoCP.setSknkomokuNm("全項目");
                // 処理番号を設定
                opeStatInfoCP.setShoriNo("00");

            } else {
                //CWK2-0075SP 修正開始
                //if (equipStatInfo.getShoriNoMin() != null
                //    && (equipStatInfo.getShoriNoMax() == null || equipStatInfo
                //        .getShoriNoMax().equals(equipStatInfo.getShoriNoMin()))) {
                if (equipDetailInfo.getShoriNoMin() != null
                    && (equipDetailInfo.getShoriNoMax() == null || equipDetailInfo
                        .getShoriNoMax().equals(equipDetailInfo.getShoriNoMin()))) {
                    // 運転状態情報項目＝１件 の場合

                    //// 設備状態情報の親装置ＩＤを設定
                    //opeStatInfoCP.setSotiId(equipStatInfo.getOyaSotiId());
                    //// 運転状態情報項目名称を設定
                    //opeStatInfoCP.setSknkomokuNm(equipStatInfo.getSknkomokuNm());
                    //// 処理番号を設定
                    //opeStatInfoCP.setShoriNo(equipStatInfo.getShoriNoMax());

                    // 設備詳細情報の親装置ＩＤを設定
                    opeStatInfoCP.setSotiId(equipDetailInfo.getOyaSotiId());
                    // 運転状態情報項目名称を設定
                    opeStatInfoCP.setSknkomokuNm(equipDetailInfo.getSknkomokuNm());
                    // 処理番号を設定
                    opeStatInfoCP.setShoriNo(equipDetailInfo.getShoriNoMax());
                //CWK2-0075SP 修正終了
                } else {
                    // 運転状態情報項目＞１件 の場合

                    // 設備状態情報の親装置ＩＤを設定
                    //CWK2-0075SP 修正開始
                    //opeStatInfoCP.setSotiId(equipStatInfo.getOyaSotiId());
                    opeStatInfoCP.setSotiId(equipDetailInfo.getOyaSotiId());
                    //CWK2-0075SP 修正終了

                    // 運転状態情報項目名称を設定
                    opeStatInfoCP.setSknkomokuNm(null);
                    // 処理番号を設定
                    opeStatInfoCP.setShoriNo(null);
                }
            }
            if (MHH.isDebug()) {
                MHH.debug("運転状態情報画面受取パラメータ" + opeStatInfoCP);
            }
            return opeStatInfoCP;
        }

        /**
         * <p>[概 要] 保守支援WebA・作業計画一覧表示受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・作業計画受取パラメータ
         */
        public IWorkPlanListDispCP getWorkPlanListDispCP() {

            WorkPlanListDispCP workPlanListDispCP = new WorkPlanListDispCP();
            // 結果の呼び戻しを設定
            workPlanListDispCP.setExternalSystemUrlCallBack(this);
            // 画面のビル情報を取得
            InstBilInfoBO instBilInfoBO = regIntMeasDispCL.getInstBilInfoBO();
            // 画面表示しているビルのビルＩＤを設定
            workPlanListDispCP.setBillId(instBilInfoBO.getBillId());

            // システム日付を設定
            String ymd = WorkPlanListDispCP.toYMD(System.currentTimeMillis());
            workPlanListDispCP.setYmd(ymd);
            if (MHH.isDebug()) {
                MHH.debug("保守支援WebB・作業計画受取パラメータ：" + workPlanListDispCP);
            }
            return workPlanListDispCP;
        }

        /**
         * <p>[概 要] メニューアイテム「簡易しきい値設定」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] 2007/12/10 v3_2-35 追加</p>
         * @return 「簡易しきい値設定」の表示可能フラグ
         */
        public boolean canVisibleKanniThrhld() {

            // 監視端末・統制端末以外では表示しない
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();
            if (!clientCommonInfo.isMonitoringTerminalUser()
                    && !clientCommonInfo.isRegulationTerminalUser()) {

                return false;
            }

            // しきい値設定がない場合は表示しない
            return isExistMeasInfo();
        }

        /**
         * <p>[概 要] 簡易しきい値設定画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] 2007/12/10 v3_2-35 追加</p>
         * @return 簡易しきい値設定画面受取パラメータ
         */
        public IKanniThrhldWizCP getKanniThrhldWizReqCP() {

            // 簡易しきい値ウィザードの起動パラメータを生成
            KanniThrhldWizCP kanniThrhldWizCP = new KanniThrhldWizCP();
            // 画面のビル情報を取得
            InstBilInfoBO instBilInfoBO = regIntMeasDispCL.getInstBilInfoBO();

            // 起動元種別（定間隔計測表示）
            kanniThrhldWizCP.setStartUpSbt(KanniThrhldWizCP.STARTUPSBT_REGINTMEASDISP_ADD);
            // 選択ＯＰＣ
            kanniThrhldWizCP.setSelectOpcSbtCd(instBilInfoBO.getOpssbtCd());
            // 一覧より選択した表示装置の装置ＩＤ
            kanniThrhldWizCP.setSotiId(this.tableRow.getReceptEquipInfoBO()
                .getDispEquipInfoBO().getDivId());

            return kanniThrhldWizCP;
        }

        /**
         * <p>[概 要] 計測情報が存在するかどうかを返却します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] 2007/12/10 v3_2-35 追加</p>
         * @return 計測情報が存在する場合 true、存在しない場合 false
         */
        private boolean isExistMeasInfo() {

            // 画面のビル情報を取得
            InstBilInfoBO instBilInfoBO = regIntMeasDispCL.getInstBilInfoBO();

            // 要求電文を生成
            MeasInfoGetReqMsgBO requestMessage = new MeasInfoGetReqMsgBO();

            // メッセージＩＤを設定
            requestMessage.setMessageId(AbstractRegIntMeasDispReqMsgBO.MESSAGE_ID);

            // 東西ＯＰＣ識別ＣＤを設定
            requestMessage.setOpcSbtCd(instBilInfoBO.getOpssbtCd());

            // 送信元機能ＩＤを設定
            requestMessage.setSenderFunctionId(RegIntMeasDispCL.FUNCTION_ID);

            // 送信元機能名を設定
            requestMessage.setSenderFunctionName(RegIntMeasDispCL.FUNCTION_NAME);

            // 分岐タイプの設定
            requestMessage.setDesisionType(AbstractRegIntMeasDispReqMsgBO.DESISION_TYPE_P_11);

            // 監視装置ＩＤを設定
            requestMessage.setSotiId(this.tableRow.getReceptEquipInfoBO()
                    .getDispEquipInfoBO().getDivId());

            if (MHH.isDebug()) {
                MHH.debug("計測情報取得要求電文：" + requestMessage.toString());
            }

            MeasInfoGetReplyMsgBO responseMessage = null;

            try {

                // 非常駐パスの同期処理
                ICsMessage csMessage = CommunicationClient.getInstance()
                    .sendReceiveByTempraryPath(requestMessage);

                // 計測情報取得結果電文を取得
                responseMessage = (MeasInfoGetReplyMsgBO) csMessage;

                if (MHH.isDebug()) {
                    MHH.debug("計測情報取得結果電文：" + responseMessage.toString());
                }

                // メッセージＩＤを判定
                if (!AbstractRegIntMeasDispReqMsgBO.MESSAGE_ID.equals(responseMessage.getMessageId())) {
                    throw new ConnectException("no such message id ["
                            + csMessage.getMessageId() + "]");
                }

                // 処理結果を判定
                if (!responseMessage.isProcessResultNormal()) {
                    return false;
                }

            } catch (ClientTimeoutException e) {
                // タイムアウトの場合

                writeErrorLog(LOG_MESSAGE_ID_CONNECT_TIMEOUT, new String[]{"端末～業務サーバ"}, e);
                return false;

            } catch (ConnectException e) {
                // 接続異常の場合

                writeErrorLog(LOG_MESSAGE_ID_CONNECT_EXCEPTION, new String[]{"端末～業務サーバ"}, e);
                return false;

            } catch (Exception e) {
                // 上記以外の例外の場合

                writeFatalLog(LOG_MESSAGE_ID_EXCEPTION, e);
                return false;
            }

            // 取得結果を返却
            return responseMessage.isResult();
        }
    }

    /**
     * <p>[概 要] 処理異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージＩＤ
     * @param messageValue メッセージに埋め込むプレースホルダー
     * @param e 発生した例外
     */
    private void writeErrorLog(String messageId, String[] messageValue, Exception e) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageId);
        if (messageValue != null) {
            logHelper.setMessageValues(messageValue);
        }
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージＩＤ
     * @param e 発生した例外
     */
    private void writeFatalLog(String messageId, Exception e) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] データモデルアダプタを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データモデルアダプタ
     */
    //IV-V1-2-1 削除開始
    //TableDataAdapter createTableDataListener() {

        //return new TableDataAdapter(menu);
    //}
    //IV-V1-2-1 削除終了

}

/**
 * <p>[概 要] 画面のフォーカス変更を受け取るアダプタです。</p>
 * <p>[詳 細] 定間隔計測画面が最前面でなくなった時コンテキストメニューが
 *            表示されていた場合にそのコンテキストメニューを非表示にします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 福井 紀隆
 */

class WindowFocusAdapter implements WindowFocusListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasDispMouseAdapter.java,v 1.4 2017/06/06 04:50:23 soya.suzuki Exp $";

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
 * <p>[詳 細] 定間隔計測画面の「テーブル」のデータソースが非同期処理により
 *            変更された時にコンテキストメニューは表示されたままとなり、
 *            コンテキストメニューを表示させた対象行が現在存在するかどうかの
 *            判断にかなりのコストが掛かるためこの場合に
 *            コンテキストメニューを非表示にします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 福井 紀隆
 */
//IV-V1-2-1 削除開始
//class TableDataAdapter implements JCTableDataListener {

    /**
     * 履歴情報格納変数です。
     */
    //private static final String rcsid = "$Id: RegIntMeasDispMouseAdapter.java,v 1.4 2017/06/06 04:50:23 soya.suzuki Exp $";

    /**
     * コンテキストメニューです。
     */
    //private final BaseFilterPopupMenu menu;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMenu コンテキストメニュー
     */
    //TableDataAdapter(BaseFilterPopupMenu newMenu) {

        //menu = newMenu;
    //}

    /**
     * <p>[概 要] テーブルデータモデルが変更されたことをリスナーに通知します。</p>
     * <p>[詳 細] コンテキストメニューが表示されている場合は
     *            コンテキストメニューを非表示にします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableDataEvent テーブルデータイベント
     */
    //public void dataChanged(JCTableDataEvent tableDataEvent) {

        // テーブルのデータが変更されたときにポップアップを表示している行と現在表示している行が
        // 同じとは限らないのでテーブルのデータが変更されたときはポップアップメニューを消去する。

        //if (menu != null && menu.isShowing()) {
        //    menu.setVisible(false);
        //}
    //}
//}
//IV-V1-2-1 削除終了
/*
 * $Log: RegIntMeasDispMouseAdapter.java,v $
 * Revision 1.4  2017/06/06 04:50:23  soya.suzuki
 * III-V1-5-10 変更 CDレビュー反映（1.インポート削除箇所に削除コメントを記載）
 *
 */