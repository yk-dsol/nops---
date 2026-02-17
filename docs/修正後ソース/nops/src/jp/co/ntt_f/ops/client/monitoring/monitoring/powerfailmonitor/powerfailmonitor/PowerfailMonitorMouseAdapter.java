package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import java.awt.Cursor;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowEvent;
import java.awt.event.WindowFocusListener;

import javax.swing.JButton;

import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// II-V1-5-7 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFilterPopupMenu;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseJTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseJTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.SpecialtyInfoReqKindCdConstants;
import jp.co.ntt_f.ops.client.common.gui.menu.AlarmMaskCP;
import jp.co.ntt_f.ops.client.common.gui.menu.AlarmMaskFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.BilInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.BilInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.CADInfoDispCP;
import jp.co.ntt_f.ops.client.common.gui.menu.CADInfoDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.ComknowRgltInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.ComknowRgltInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.EmergencyMachineListCP;
import jp.co.ntt_f.ops.client.common.gui.menu.EmergencyMachineListFilterPopupMenuItemCreator;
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
import jp.co.ntt_f.ops.client.common.gui.menu.IEmergencyMachineListCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IEmergencyMachineListFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.IEquipInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IEquipInfoFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.IExternalSystemUrlCallBack;
import jp.co.ntt_f.ops.client.common.gui.menu.IFixtimeMeasDispFuncCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IFixtimeMeasDispFuncFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.IMapSysCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IMapSysFilterMenuTarget;
//III-V2-1 追加開始
import jp.co.ntt_f.ops.client.common.gui.menu.IWorkAlarmJudgeCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IWorkAlarmJudgeFilterMenuTarget;
//III-V2-1 追加終了
import jp.co.ntt_f.ops.client.common.gui.menu.IWorkPlanListDispCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IWorkPlanListDispFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.MapSysCP;
import jp.co.ntt_f.ops.client.common.gui.menu.MapSysFilterPopupMenuItemCreator;
//III-V2-1 追加開始
import jp.co.ntt_f.ops.client.common.gui.menu.WorkAlarmJudgeCP;
import jp.co.ntt_f.ops.client.common.gui.menu.WorkAlarmJudgeFilterPopupMenuItemCreator;
//III-V2-1 追加終了
import jp.co.ntt_f.ops.client.common.gui.menu.WorkPlanListDispCP;
// III-V1-5-10 削除行
//import jp.co.ntt_f.ops.client.common.gui.menu.WorkPlanListDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.util.misc.SpecialtyInfoDispUtil;
import jp.co.ntt_f.ops.client.common.util.misc.SsoBrowserLauncher;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonOpcInfoMap;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.FunctionNumCheck;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.OpeStatBO;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.OpeStatInfoGetUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.MonitoringRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp.EngManageInfoDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp.EngManageInfoDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp.IEngManageInfoDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp.IEngManageInfoDispFilterMenuTarget;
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
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailinfodisp.powerfailinfodisp.PowerfailInfoDispCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailinfodisp.powerfailinfodisp.PowerfailInfoDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailinfodisp.powerfailinfodisp.PowerfailInfoDispFilterPopupMenuItemCreator;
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
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCL;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCP;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.IEventHistoryFilterMenuTarget;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportEntryCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.seblexbizmonitortarget.SeBlExbizMonitorTarget1CL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.seblexbizmonitortarget.SeBlExbizMonitorTarget2CL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup.ISupportSituationFilterMenuTarget;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup.SupportInfoSearchCondSetupCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup.SupportSituationOnChkFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.support.supportcontact.common.IContactListCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.custcontactlistofbill.CustContactListOfBillCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.epccontactlist.EPCContactListInitCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.nttffecontactlist.NTTFFEContactListCP;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.constants.XslFileNameConstants;
// III-V1-5-11 追加行
import jp.co.ntt_f.ops.message.cs.common.SsoBrowserGetOpcSbtCdReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttf.sso.common.SSOConst;

//TODO JTable 削除
//import com.klg.jclass.table.JCCellPosition;
//import com.klg.jclass.table.JCTableEnum;

/**
 * <p>[概 要] 停電監視「テーブル」マウスアダプタです。</p>
 * <p>[詳 細] 停電監視画面の「テーブル」にマウスで右クリックされたときに
 *            ポップアップメニューを表示させます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2007/01/23 v2_2-18 新規<br>
 *            2007/12/03 v3_2-365 変更<br>
 *            2012/03/29 II-V1-4 変更。<br>
 *            2012/06/18 II-V1-5-7 変更。<br>
 *            2017/05/26 III-V1-5-10 変更。<br>
 *            2017/12/06 III-V1-5-11 変更。<br>
 *            2020/02/04 III-V2-1 変更</p>
 * <p>Copyright(c) 2007,2020 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 2007/01/23 浅野 智博 初版
 * @author 2007/12/03 方 頴慧 v3_2-365 変更
 * @author 2012/03/29 尹 喜眞 II-V1-4 変更
 * @author 2012/06/18 林 範そく II-V1-5-7 変更
 * @author 2017/05/26 鈴木 蒼也 III-V1-5-10 変更
 * @author 2017/12/06 陳 ろ III-V1-5-11 変更
 * @author 2020/02/04 鈴木 蒼也 III-V2-1 変更
 */
final class PowerfailMonitorMouseAdapter extends MouseAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorMouseAdapter.java,v 1.4 2017/06/06 04:46:37 soya.suzuki Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(PowerfailMonitorMouseAdapter.class);

    /**
     * システム異常の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    /**
     * ログ用のシステムエラーの際に使用するメッセージ ＩＤ です。
     */
    private static final String MESSAGE_ID_EXCEPTION_LOG = "LZ00104";

    /**
     * ＵＲＬ起動処理で失敗した場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_URL_ERROR = "CZ00113";

    // II-V1-5-7 追加開始
    /**
     * ＵＲＬ起動処理で失敗した場合の警告ログのメッセージＩＤです。
     */
    private static final String MESSAGE_ID_URL_WARN_LOG = "LZ00124";
    // II-V1-5-7 追加終了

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
     * 停電監視画面です。
     */
    private PowerfailMonitorCL powerfailMonitorCL = null;

    /**
     * コンテキストメニューです。
     */
    private PowerfailMonitorPopupMenu menu = null;
    
    // TODO JTable 追加
    /**
     * 行列の境界値です。
     */
    private static final int ROW_COLUMN_ERROR = -999;

    /**
     * ダイアログです。
     */
    MonitoringDialog monitoringDialog = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerfailMonitorCL 停電監視画面
     */
    PowerfailMonitorMouseAdapter(PowerfailMonitorCL newPowerfailMonitorCL) {

        this.powerfailMonitorCL = newPowerfailMonitorCL;
        // フィルタポップアップメニュー作成
        menu = createFilterPopupMenu(powerfailMonitorCL);
        // windowフォーカスリスナーを登録
        newPowerfailMonitorCL.addWindowFocusListener(new WindowFocusAdapter(menu));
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
        if (event.getModifiers() == MouseEvent.BUTTON3_MASK) {
            // マウスで右クリックされたとき

            // TODO JTable 修正
//            if (event.getComponent() instanceof BaseTable) {
            if (event.getComponent() instanceof BaseJTable) {

                // TODO JTable 修正
//                BaseTable table = (BaseTable) event.getComponent();
                BaseJTable table = (BaseJTable) event.getComponent();
                
                // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
                // TODO JTable 修正開始
//                JCCellPosition cp = table.XYToCell(event.getX(), event.getY());
//                int cpRow = cp.row;
//                int cpColumn = cp.column;
                Point pt = event.getPoint();
                int cpRow = table.rowAtPoint(pt);
                int cpColumn = table.columnAtPoint(pt);
                // 修正終了
                
                // TODO JTable 修正
//                if ((JCTableEnum.NOTFOUND == cpRow) || (JCTableEnum.NOTFOUND == cpColumn)) {
                if ((ROW_COLUMN_ERROR == cpRow) || (ROW_COLUMN_ERROR == cpColumn)) {
                    if ((menu != null) && menu.isShowing()) {
                        menu.setVisible(false);
                    }
                    return;
                }
                
                // テーブルからデータソースを取得
                // TODO JTable 修正
//                BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getDataSource();
                BaseJTableDataModel tableDataModel = (BaseJTableDataModel) table.getBaseTableDataModel();
                // マウスで右クリックされたテーブル行のインスタンスを取得
                // TODO JTable 修正
//                IBaseTableRow tableRowGroup = tableDataModel.getTableRow(cpRow);
                IBaseTableRow tableRowGroup = tableDataModel.getTableRowView(cpRow);
                // 行が所属する行グループを取得
                IBaseTableRowGroup group = tableRowGroup.getTableRowGroup();

                if ((group != null) && (group instanceof PowerfailMonitorRowGroup)) {
                    
                    // TODO JTable 修正
                    table.setSelection(group);

                    PowerfailMonitorRowGroup rowGroup = (PowerfailMonitorRowGroup) group;
                    // 対象オブジェクトを作成
                    PowerfailMonitorMenuTarget target = new PowerfailMonitorMenuTarget(
                            rowGroup.getAlarmInfo());
                    // コンテキストメニューを表示
                    menu.show(target, table, event.getX(), event.getY());
                }
            }
        } else if (event.getButton() == MouseEvent.BUTTON1) {
            // マウスで左クリックされたとき

            // ポップアップメニューが表示されていたら消去する
            if ((menu != null) && menu.isShowing()) {
                menu.setVisible(false);
            }

            // TODO JTable 修正
//            if (event.getComponent() instanceof BaseTable) {
            if (event.getComponent() instanceof BaseJTable) {

                // TODO JTable 修正
//                BaseTable table = (BaseTable) event.getComponent();
                BaseJTable table = (BaseJTable) event.getComponent();
                
                // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
                // TODO JTable 修正開始
//                JCCellPosition cp = table.XYToCell(event.getX(), event.getY());
//                int cpRow = cp.row;
//                int cpColumn = cp.column;
                Point pt = event.getPoint();
                int cpRow = table.rowAtPoint(pt);
                int cpColumn = table.columnAtPoint(pt);
                // TODO JTable もう一つのクリック箇所の取り方
//                int cpRow = table.getSelectedRow();
//                int cpColumn = table.getSelectedColumn();
                // 修正終了
                
                // TODO JTable 修正
//                if ((JCTableEnum.NOTFOUND == cpRow) || (JCTableEnum.NOTFOUND == cpColumn)) {
                if ((ROW_COLUMN_ERROR == cpRow) || (ROW_COLUMN_ERROR == cpColumn)) {
                    return;
                }
                
                // TODO JTable 追加開始
                // JTableにマウスクリックを通知する処理
//                if (cpRow < table.getRowCount() && cpRow >= 0 &&
                if (cpRow < table.getRowCount() && cpRow >= 0 &&
                        cpColumn < table.getColumnCount() && cpColumn >= 0) {
                    
                    // テーブルからデータソースを取得
                    BaseJTableDataModel tableDataModel1 = (BaseJTableDataModel) table.getBaseTableDataModel();
                    // マウスでクリックされたテーブル行のインスタンスを取得
                    IBaseTableRow tableRowGroup1 = tableDataModel1.getTableRowView(cpRow);
                    // 行が所属する行グループを取得
                    IBaseTableRowGroup group1 = tableRowGroup1.getTableRowGroup();

                    if ((group1 != null) && (group1 instanceof PowerfailMonitorRowGroup)) {
                        table.setSelection(group1);
                    }
                    
                }
                // 追加終了
                
                // カーソルが変更されていなければ処理しない
                if (table.getCursor().getType() != Cursor.HAND_CURSOR) {
                    return;
                }

                // テーブルからデータソースを取得
                // TODO JTable 修正
//                BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getDataSource();
                BaseJTableDataModel tableDataModel = (BaseJTableDataModel) table.getBaseTableDataModel();
                // マウスでクリックされたテーブル行のインスタンスを取得
                // TODO JTable 修正
//                IBaseTableRow tableRowGroup = tableDataModel.getTableRow(cpRow);
                IBaseTableRow tableRowGroup = tableDataModel.getTableRowView(cpRow);
                // 行が所属する行グループを取得
                IBaseTableRowGroup group = tableRowGroup.getTableRowGroup();

                if ((group != null) && (group instanceof PowerfailMonitorRowGroup)) {

                    // 端末共通情報を取得
                    ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

                    PowerfailMonitorRowGroup rowGroup = (PowerfailMonitorRowGroup) group;
                    PowerfailMonitorMenuTarget target = new PowerfailMonitorMenuTarget(
                            rowGroup.getAlarmInfo());
                    // 更新
                    if (cpColumn == PowerfailMonitorRowGroup.UPDATE_COL) {

                        powerfailMonitorCL.powerfailConfirmActionPerformed(rowGroup.getAlarmInfo());
                    // ビル
                    } else if ((cpColumn == PowerfailMonitorRowGroup.BILL_COL)
                            && !clientCommonInfo.isCustomerUser()) {

                        billInfoActionPerformed(target);
                    //v3_2-365 追加開始
                    //特異情報
                    } else if ((cpColumn == PowerfailMonitorRowGroup.TOKUI_COL)
                            && !clientCommonInfo.isCustomerUser()) {

                        tokuiInfoActionPerformed(rowGroup.getAlarmInfo());
                    //v3_2-365 追加終了
                    // 受電形態
                    } else if ((cpColumn == PowerfailMonitorRowGroup.JUD_COL)
                            && !clientCommonInfo.isCustomerUser()) {

                        powerfailInfoDispActionPerformed(target);
                    // 入局
                    // III-V1-5-10 変更開始
                    //} else if ((cpColumn == PowerfailMonitorRowGroup.RE_COL)
                            //&& !clientCommonInfo.isCustomerUser()) {

                        //workPlanListDispActionPerformed(target);
                    //}
                    }
                    // III-V1-5-10 変更終了
                }
            }
        } else {
            if ((menu != null) && menu.isShowing()) {
                menu.setVisible(false);
            }
        }
    }

    /**
     * <p>[概 要] 保守支援WebB・ビル情報の呼び出し処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target 左クリックされた対象オブジェクト
     */
    public void billInfoActionPerformed(PowerfailMonitorMenuTarget target) {

        IBilInfoCP bilInfoCP = target.getBilInfoCP();
        IExternalSystemUrlCallBack callBack = bilInfoCP
                        .getExternalSystemUrlCallBack();
        try {
            int code = SsoBrowserLauncher.launchBilInfo(
                 bilInfoCP.getBillId(),
                 bilInfoCP.getEigyoCd());
            if (callBack != null) {
                // 返却されたコードを通知
                callBack
                    .callBackExternalSystemUrlCode(code);
            }
        } catch (Exception e) {
            if (callBack != null) {
                // 例外を通知
                callBack
                    .callBackExternalSystemUrlException(e);
            }
        }
    }

    /**
     * <p>[概 要] 特異情報管理機能の呼び出し処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_2-365 新規。</p>
     * @param alarmInfo 停電情報
     */
    public void tokuiInfoActionPerformed(PowerfailMonitorAlarmInfo alarmInfo) {

        // 要求種別に４（ビル（停電））
        String reqKind = SpecialtyInfoReqKindCdConstants.POWERFAIL_REQCD;
        //東西ＯＰＣ識別ＣＤ
        String opcCd = null;
        int opcDistingCd = CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd());
        if (opcDistingCd != NullValueConstants.INT_NULL) {
            opcCd = String.valueOf(opcDistingCd);
        }
        // 表示対象キービルＩＤ
        String dispTargetKey = alarmInfo.getBillId();
        // 特異情報管理機能の呼び出し処理
        SpecialtyInfoDispUtil.specialtyInfoDisp(reqKind, opcCd, dispTargetKey);
    }

    /**
     * <p>[概 要] 受電形態情報表示の呼び出し処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target 左クリックされた対象オブジェクト
     */
    public void powerfailInfoDispActionPerformed(PowerfailMonitorMenuTarget target) {

        PowerfailInfoDispCL frame = new PowerfailInfoDispCL();
        frame.setVisible(true);
        frame.receiveParentParameter(target.getPowerfailInfoDispReqCP());
        frame.displayPowerfailInfoDisp();
    }

    /**
     * <p>[概 要] 保守支援WebA・作業計画一覧表示の呼び出し処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/26 III-V1-5-10 削除</p>
     * @param target 左クリックされた対象オブジェクト
     */
    //public void workPlanListDispActionPerformed(PowerfailMonitorMenuTarget target) {

    //    IWorkPlanListDispCP workPlanListDispCP = target
    //    .getWorkPlanListDispCP();
    //    IExternalSystemUrlCallBack callBack = workPlanListDispCP
    //    .getExternalSystemUrlCallBack();
    //    try {
    //        int code = SsoBrowserLauncher
    //        .launchWorkPlanListDisp(
    //            workPlanListDispCP.getBillId(),
    //            workPlanListDispCP.getYmd());
    //        if (callBack != null) {
    //            // 返却されたコードを通知
    //            callBack
    //            .callBackExternalSystemUrlCode(code);
    //         }
    //    } catch (Exception e) {
    //        if (callBack != null) {
    //        // 例外を通知
    //        callBack
    //            .callBackExternalSystemUrlException(e);
    //        }
    //    }
    //}

    /**
     * <p>[概 要] フィルタポップアップメニューを作成します。</p>
     * <p>[詳 細] 下記のアイテム表示をサポートします。
     * <ul>
     * <li>「定間隔計測」→ビル</li>
     * <li>「定間隔計測」→蓄電池(ビル)</li>
     * <li>「定間隔計測」→ＥＮＧ(ビル)</li>
     * <li>「運転状態」</li>
     * <li>「ビル状況詳細」</li>
     * <li>「地図情報」</li>
     * <li>「受電形態情報」</li>
     * <li>「ＥＮＧ情報」</li>
     * <li>「マクロ警報情報」</li>
     * <li>「対応状況」→「対応情報表示」</li>
     * <li>「対応状況」→「対応情報発行」</li>
     * <li>「連絡・配信」→「お客様連絡」→「ビル」</li>
     * <li>「連絡・配信」→「社内連絡」</li>
     * <li>「連絡・配信」→「電力会社連絡」</li>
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
     * <li>「Ｐ－ＣＡＤ」</li>
     * <li>「災対情報」</li>
     * <li>「作業警報判別」</li>
     * <li>「消去」</li>
     * </ul></p>
     * <p>[備 考] 特にありません。</p>
     * @param frame 親フレーム
     * @return 汎用フィルタポップアップメニュー
     */
    private static PowerfailMonitorPopupMenu createFilterPopupMenu(AbstractFrame frame) {

        PowerfailMonitorPopupMenu filterPopupMenu = new PowerfailMonitorPopupMenu();

        // 「定間隔計測」
        filterPopupMenu.addFilterPopupMenuItemCreator(new RegIntMeasDispFilterPopupMenuItemCreator());

        // 「運転状態」
        filterPopupMenu.addFilterPopupMenuItemCreator(new OpeStatInfoFilterPopupMenuItemCreator());

        // 「ビル状況詳細」
        filterPopupMenu.addFilterPopupMenuItemCreator(new BilSttnDetailFilterPopupMenuItemCreator());

        // 「地図情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new MapSysFilterPopupMenuItemCreator());

        // 「受電形態情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new PowerfailInfoDispFilterPopupMenuItemCreator());

        // 「ＥＮＧ情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new EngManageInfoDispFilterPopupMenuItemCreator());

        // 「マクロ警報情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new MacroAlarmCondDispFilterPopupMenuItemCreator());

        // 「対応状況」
        filterPopupMenu.addFilterPopupMenuItemCreator(new SupportSituationOnChkFilterPopupMenuItemCreator(frame));

        // 「連絡・配信」
        filterPopupMenu.addFilterPopupMenuItemCreator(new ContactListFilterPopupMenuItemCreator(frame));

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

        // 「周知連絡」
        filterPopupMenu.addFilterPopupMenuItemCreator(new ComknowRgltInfoFilterPopupMenuItemCreator());

        // 「定時計測」
        filterPopupMenu.addFilterPopupMenuItemCreator(new FixtimeMeasDispFuncFilterPopupMenuItemCreator());

        // 「Ｐ－ＣＡＤ」
        filterPopupMenu.addFilterPopupMenuItemCreator(new CADInfoDispFilterPopupMenuItemCreator());

        // 「災対情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new EmergencyMachineListFilterPopupMenuItemCreator());
        
        // III-V2-1 追加開始
        // 「作業警報判別」
        filterPopupMenu.addFilterPopupMenuItemCreator(new WorkAlarmJudgeFilterPopupMenuItemCreator());
        // III-V2-1 追加終了

        // 「消去」
        filterPopupMenu.addFilterPopupMenuItemCreator(new PowerfailMonitorErasePopupMenuItemCreator());

        return filterPopupMenu;
    }

    /**
     * <p>[概 要] マウスがクリックされた対象です。</p>
     * <p>[詳 細] マウスクリックされた停電監視画面「テーブル」の行が対象となります。
     *            「テーブル」の行をラップしています。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2007/01/23 v2_2-18 新規<br>
     *            2017/12/06 III-V1-5-11 変更。<br>
     *            2020/02/04 III-V2-1 変更。</p>
     * <p>Copyright(c) 2007,2020 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.4 $</p>
     * @author 2007/01/23 浅野 智博 初版
     * @author 2017/12/06 陳 ろ III-V1-5-11 変更
     * @author 2020/02/04 鈴木 蒼也 III-V2-1 変更
     */
    private final class PowerfailMonitorMenuTarget implements
        IRegIntMeasDispFilterMenuTarget,
        IOpeStatInfoFilterMenuTarget,
        IBilSttnDetailFilterMenuTarget,
        IPowerfailInfoDispFilterMenuTarget,
        IEngManageInfoDispFilterMenuTarget,
        IMacroAlarmCondDispFilterMenuTarget,
        ISupportSituationFilterMenuTarget,
        IContactListFilterMenuTarget,
        IEventHistoryFilterMenuTarget,
        IMapSysFilterMenuTarget,
        IBilInfoFilterMenuTarget,
        IEquipInfoFilterMenuTarget,
        IWorkPlanListDispFilterMenuTarget,
        IAlarmMaskFilterMenuTarget,
        IComknowRgltInfoFilterMenuTarget,
        IFixtimeMeasDispFuncFilterMenuTarget,
        ICADInfoDispFilterMenuTarget,
        IEmergencyMachineListFilterMenuTarget,
        // III-V2-1 追加開始
        IWorkAlarmJudgeFilterMenuTarget,
        // III-V2-1 追加終了
        IPowerfailMonitorEraseFilterMenuTarget,
        IExternalSystemUrlCallBack {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: PowerfailMonitorMouseAdapter.java,v 1.4 2017/06/06 04:46:37 soya.suzuki Exp $";

        /**
         * マウスクリックされた停電監視画面「テーブル」の行です。
         */
        private PowerfailMonitorAlarmInfo alarmInfo;

        /**
         * 設備運転状況項目クラスです。
         */
        OpeStatBO opeStatBO = null;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newAlarmInfo マウスクリックされた停電監視画面「テーブル」の行
         */
        private PowerfailMonitorMenuTarget(PowerfailMonitorAlarmInfo newAlarmInfo) {

            alarmInfo = newAlarmInfo;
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
         * <p>[概 要] メニューアイテム「定間隔計測」のサブメニューアイテム「設備」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 常に「表示不可」を返します。</p>
         * @return サブメニューアイテム「設備」の表示可能フラグ
         */
        public boolean canVisibleRegIntMeasDispEquip() {

            // 常時表示不可
            return false;
        }

        /**
         * <p>[概 要] 定間隔計測表示画面受取パラメータ「設備」を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 常にnullを返します。</p>
         * @return 定間隔計測表示画面受取パラメータ「設備」
         */
        public IRegIntMeasDispCP getCheckInfoDispCPEquip() {

            // 常時表示不可
            return null;
        }

        /**
         * <p>[概 要] メニューアイテム「定間隔計測」のサブメニューアイテム「蓄電池（ビル）」の表示可能フラグを返します。</p>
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
         * <p>[概 要] メニューアイテム「定間隔計測」のサブメニューアイテム「ＥＮＧ（ビル）」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「ＥＮＧ（ビル）」の表示可能フラグ
         */
        public boolean canVisibleRegIntMeasDispEng() {

            return isVisibleRegIntMeasDisp();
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

            // 設備I/F種別ＣＤが「SNMP装置」の場合
            if (alarmInfo.getSotiIfCd() == SotiIfCdConstants.SNMP) {
                return true;
            }

            // 設備運転状況項目クラスを取得
            opeStatBO = createOpeStatInfo();
            if (opeStatBO == null) {
                return false;
            }
            if (opeStatBO.getInfoRsltCnt() <= 0) {
                return false;
            }
            // 設備状態取得項目がある場合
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

            // 東西ＯＰＣ識別ＣＤ
            opeStatInfoCP.setOpcSbtCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // ブロック支店ＣＤ
            opeStatInfoCP.setSitenCd(alarmInfo.getSitenCd());
            // 県域支店ＣＤ
            opeStatInfoCP.setEigyoCd(alarmInfo.getEigyoCd());
            // サービスセンタＣＤ
            opeStatInfoCP.setScCd(alarmInfo.getScCd());
            // ビルＩＤ
            opeStatInfoCP.setBillId(alarmInfo.getBillId());

            // 設備 I/F 種別がＳＮＭＰ装置の場合
            if (alarmInfo.getSotiIfCd() == SotiIfCdConstants.SNMP) {
                // 監視装置ＩＤ
                opeStatInfoCP.setSotiId(alarmInfo.getSotiId());
                // 運転状態項目名称（全項目）
                opeStatInfoCP.setSknkomokuNm(OPESTATINFO_ALL_ITEMS);
                // 処理番号
                opeStatInfoCP.setShoriNo(OPESTATINFO_SHORI_NO);

            // 設備 I/F 種別がＳＮＭＰ装置以外の場合
            } else {
                // 設備運転状態の取得結果が１件の場合
                if (opeStatBO.getInfoRsltCnt() == 1) {
                    // 監視装置ＩＤ
                    opeStatInfoCP.setSotiId(opeStatBO.getSotiId());
                    // 運転状態項目名称
                    opeStatInfoCP.setSknkomokuNm(opeStatBO.getSknKomokuNm());
                    // 処理番号
                    opeStatInfoCP.setShoriNo(opeStatBO.getShoriNo());

                // 設備運転状態の取得結果が０件の場合
                } else {
                    // 監視装置ＩＤ
                    opeStatInfoCP.setSotiId(opeStatBO.getSotiId());
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("運転状態情報画面受取パラメータ：" + opeStatInfoCP);
            }
            return opeStatInfoCP;
        }

        /**
         * <p>[概 要] メニューアイテム「ビル状況詳細」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「ビル状況詳細」の表示可能フラグ
         */
        public boolean canVisibleBilID() {

            // ビル状況詳細は常時選択可能
            return true;
        }

        /**
         * <p>[概 要] ビル状況詳細情報受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return ビル状況詳細情報受取パラメータ
         */
        public IBilSttnDetailCP getBilSttnDetailCp() {

            // ビル状況詳細表示画面受取パラメータを作成
            BilSttnDetailCP bilSttnDetailCP = new BilSttnDetailCP();

            // 東西ＯＰＣ識別ＣＤ
            bilSttnDetailCP.seteandwOpcDistingCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // ブロック支店ＣＤ
            bilSttnDetailCP.setblockBranchCd(alarmInfo.getSitenCd());
            // 県域支店ＣＤ
            bilSttnDetailCP.setkenikiBranchCd(alarmInfo.getEigyoCd());
            // サービスセンタＣＤ
            bilSttnDetailCP.setscCd(alarmInfo.getScCd());
            // ビルＩＤ
            bilSttnDetailCP.setbilId(alarmInfo.getBillId());

            return bilSttnDetailCP;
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

            // II-V1-5-7 変更開始
            //// お客様端末でなく、かつ
            //// 端末に地図システムがインストールされている場合は表示可
            // お客様端末以外の場合表示可能
            return !clientCommonInfo.isCustomerUser();
            //&& clientCommonInfo.isMapSystemFlag();
        }

        /**
         * <p>[概 要] 地図システム・地図情報受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 地図システム・地図情報受取パラメータ
         */
        public IMapSysCP getMapInfoCP() {

            // 地図情報表示システムの受取パラメータを生成
            MapSysCP mapSysCP = new MapSysCP();

            // II-V1-5-7 追加行
            mapSysCP.setExternalSystemUrlCallBack(this);

            // ビルＩＤ
            mapSysCP.setBillId(alarmInfo.getBillId());

            return mapSysCP;
        }

        /**
         * <p>[概 要] メニューアイテム「受電形態情報」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「受電形態情報」の表示可能フラグ true:表示可能/false:表示不可
         */
        public boolean canVisibleA040100() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            // お客様端末の場合は表示不可
            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 受電形態情報表示画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 停電情報表示画面受取パラメータ
         */
        public IPowerfailInfoDispCP getPowerfailInfoDispReqCP() {

            // 受電形態情報表示画面受取パラメータを作成
            PowerfailInfoDispCP powerfailInfoDispCP = new PowerfailInfoDispCP();

            // 東西ＯＰＣ識別ＣＤ
            powerfailInfoDispCP.seteandwOpcDistingCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // ブロック支店ＣＤ
            powerfailInfoDispCP.setblockBranchCd(alarmInfo.getSitenCd());
            // 県域支店ＣＤ
            powerfailInfoDispCP.setkenikiBranchCd(alarmInfo.getEigyoCd());
            // サービスセンタＣＤ
            powerfailInfoDispCP.setscCd(alarmInfo.getScCd());
            // ビルＩＤ
            powerfailInfoDispCP.setbilId(alarmInfo.getBillId());

            return powerfailInfoDispCP;
        }

        /**
         * <p>[概 要] メニューアイテム「ＥＮＧ情報」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「ＥＮＧ情報」の表示可能フラグ true:表示可能/false:表示不可
         */
        public boolean canVisibleA030100() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            // お客様端末の場合は表示不可
            return !clientCommonInfo.isCustomerUser();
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

            // 東西ＯＰＣ識別ＣＤ
            engManageInfoDispCP.setA030100eandwOpcDistingCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // ブロック支店ＣＤ
            engManageInfoDispCP.setblockBranchCd(alarmInfo.getSitenCd());
            // 県域支店ＣＤ
            engManageInfoDispCP.setkenikiBranchCd(alarmInfo.getEigyoCd());
            // サービスセンタＣＤ
            engManageInfoDispCP.setscCd(alarmInfo.getScCd());
            // ビルＩＤ
            engManageInfoDispCP.setA030100bilId(alarmInfo.getBillId());

            return engManageInfoDispCP;
        }

        /**
         * <p>[概 要] メニューアイテム「マクロ警報情報」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「マクロ警報情報」の表示可能フラグ
         */
        public boolean canVisibleA070100() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            // お客様端末の場合は表示不可。かつ、
            // 対象設備にマクロ警報が発生中の場合は表示可
            return !clientCommonInfo.isCustomerUser()
            && (alarmInfo.getKeihoSibtCd() == KeihoSibtCdConstants.MACRO);
        }

        /**
         * <p>[概 要] マクロ警報条件表示画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return マクロ警報条件表示画面受取パラメータ
         */
        public IMacroAlarmCondDispCP[] getMacroAlarmCondDispReqCP() {

            // マクロ警報条件表示画面受取パラメータを作成
            MacroAlarmCondDispCP[] macroAlarmCondDispCP = new MacroAlarmCondDispCP[1];

            macroAlarmCondDispCP[0] = new  MacroAlarmCondDispCP();

            // 東西ＯＰＣ識別ＣＤ
            macroAlarmCondDispCP[0].setA070100eandwOpCDistingCD(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // ブロック支店ＣＤ
            macroAlarmCondDispCP[0].setBlockBranchCD(alarmInfo.getSitenCd());
            // 県域支店ＣＤ
            macroAlarmCondDispCP[0].setkenikiBranchCD(alarmInfo.getEigyoCd());
            // サービスセンタＣＤ
            macroAlarmCondDispCP[0].setscCD(alarmInfo.getScCd());
            // ビルＩＤ
            macroAlarmCondDispCP[0].setA070100BillID(alarmInfo.getBillId());
            // 警報履歴ＩＤ
            if (alarmInfo.getHeHuFlg() == GenRestDistingConstants.GENERATING) {
                // 最新発生警報ＩＤを設定
                macroAlarmCondDispCP[0].setA070100AlarmHistoryID(alarmInfo.getLatestGenId());
            } else {
                // 最新復旧警報ＩＤを設定
                macroAlarmCondDispCP[0].setA070100AlarmHistoryID(alarmInfo.getLatestRestId());
            }

            return macroAlarmCondDispCP;
        }

        /**
         * <p>[概 要] メニューアイテム「対応状況」のサブメニュー「対応発行・表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「対応発行・表示」の表示可能フラグ
         */
        public boolean canVisibleSeBlExbizMonitorTarget1CL() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            // お客様端末の場合は表示不可。かつ、
            // 対応情報登録(ＢＬ・業拡[監視対象])1/2画面 および、
            // 対応情報登録(ＢＬ・業拡[監視対象])2/2画面 が表示されていない場合は表示可
            return !clientCommonInfo.isCustomerUser()
            && !SeBlExbizMonitorTarget1CL.isExistInstance()
            && !SeBlExbizMonitorTarget2CL.isExistInstance();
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

            // 画面ＩＤ（未設定）
            // 東西ＯＰＣ識別ＣＤ
            supportEntryCP.setOpcSbtCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // 対応基本ＩＤ（未設定）
            // 初回発生警報ＩＤ
            supportEntryCP.setKeihoId(alarmInfo.getFirstGenId());

            // 対応基本TBL登録・更新,対応履歴登録・更新用BO
            SupportEntryBO supportEntryBO = new SupportEntryBO();

            // 東西ＯＰＣ識別ＣＤ
            supportEntryBO.setOpcSbtCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // 対応基本ＩＤ    （未設定）
            // 初回発生警報ＩＤ
            supportEntryBO.setKeihoId(alarmInfo.getFirstGenId());
            // 対応履歴ＩＤ    （未設定）
            // 情報区分ＣＤ("ＢＬ（監視対象）")（未設定）
            // 情報種別ＣＤ    （未設定）
            // ブロック支店ＣＤ（未設定）
            // 県域支店ＣＤ（未設定）
            // サービスセンタＣＤ（未設定）
            // ビルＩＤ        （未設定）
            // 設置フロアＣＤ  （未設定）
            // 監視装置ＩＤ    （未設定）
            // 資産管理会社ＣＤ（未設定）
            // 会社名(対応発行)（未設定）
            // 部署名(対応発行)（未設定）
            // 担当者(対応発行)（未設定）
            // 発生日時        （未設定）
            // 復旧日時        （未設定）
            // 資産管理事業所ＣＤ（未設定）
            // 警報種別ＣＤ（未設定）
            // 警報内容ＣＤ（未設定）
            // 対応分類ＣＤ（未設定）

            supportEntryCP.setEntryData(supportEntryBO);

            if (MHH.isDebug()) {
                MHH.debug("「対応状況」→「対応情報発行」画面間パラメータ：" + supportEntryCP.toString()
                    + ", supportEntryBO={" + supportEntryBO.toString() + "}");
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

            // お客様端末の場合は表示不可
            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 対応情報検索条件設定の画面間パラメータを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 対応情報検索条件設定の画面間パラメータ
         */
        public SupportInfoSearchCondSetupCP getSupportInfoSearchCondSetupCP() {

            // 画面間パラメータ生成
            SupportInfoSearchCondSetupCP supportCP = new SupportInfoSearchCondSetupCP();

            // 東西ＯＰＣ識別ＣＤ
            supportCP.setOpcSbtCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // 情報区分ＣＤ        （未設定）
            // ブロック支店ＣＤ
            supportCP.setSitenCd(alarmInfo.getSitenCd());
            // ブロック支店名称    （未設定）
            // 県域支店ＣＤ
            supportCP.setEigyoCd(alarmInfo.getEigyoCd());
            // 県域支店名称        （未設定）
            // サービスセンタＣＤ
            supportCP.setScCd(alarmInfo.getScCd());
            // サービスセンタ名称  （未設定）
            // ビルＩＤ
            supportCP.setBillId(alarmInfo.getBillId());
            // ビル名称(混在)      （未設定）
            // 設置フロアＣＤ      （未設定）
            // 設置フロア名称(混在)（未設定）
            // 対応装置種別ＣＤ    （未設定）
            // 監視装置ＩＤ
            supportCP.setSotiId(alarmInfo.getSotiId());
            // 対応装置名称        （未設定）
            // 監視装置名称(個別)  （未設定）
            // 号器                （未設定）
            // 資産管理会社ＣＤ(装置・混在)（未設定）
            // 資産管理会社名称(設備)  （未設定）
            // 資産管理事業所ＣＤ      （未設定）
            // 資産管理事業所名称(設備)（未設定）
            // 警報ＩＤ(初回発生警報ＩＤ)
            supportCP.setKeihoId(alarmInfo.getFirstGenId());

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

            // お客様端末の場合は表示不可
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

            // 連絡先区分（未設定）

            if (MHH.isDebug()) {
                MHH.debug("「連絡・配信」→「お客様連絡」→「ビル」画面間パラメータ：" + contactListCP);
            }
            return contactListCP;
        }

        /**
         * <p>[概 要] メニューアイテム「連絡・配信」のサブメニュー「お客様連絡（設備）」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 常に「表示不可」を返します。</p>
         * @return サブメニューアイテム「お客様連絡（設備）」の表示可能フラグ
         */
        public boolean canVisibleCustomerEquip() {

            // 常時表示不可
            return false;
        }

        /**
         * <p>[概 要] 連絡先一覧画面受取パラメータ「お客様連絡（設備）」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 常にnullを返します。</p>
         * @return 連絡先一覧画面受取パラメータ「お客様連絡（設備）」
         */
        public Object getCustomerEquipCP() {

            // 常時表示不可
            return null;
        }

        /**
         * <p>[概 要] メニューアイテム「連絡・配信」のサブメニュー「社内連絡」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「社内連絡」の表示可能フラグ
         */
        public boolean canVisibleNttFFe() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            // お客様端末の場合は表示不可
            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 連絡先一覧画面受取パラメータ「社内連絡」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 連絡先一覧画面受取パラメータ「社内連絡」
         */
        public Object getNttFFeCP() {

            // 連絡先一覧画面引渡しパラメータを作成
            NTTFFEContactListCP contactListCP = new NTTFFEContactListCP();

            contactListCP = (NTTFFEContactListCP) createContactListCP(contactListCP);

            // 連絡先区分（未設定）

            if (MHH.isDebug()) {
                MHH.debug("「連絡・配信」→「社内連絡」画面間パラメータ：" + contactListCP);
            }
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

            // お客様端末の場合は表示不可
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

            // 連絡先区分（未設定）

            if (MHH.isDebug()) {
                MHH.debug("「連絡・配信」→「電力会社連絡」画面間パラメータ：" + contactListCP);
            }
            return contactListCP;
        }

        /**
         * <p>[概 要] メニューアイテム「連絡・配信」のサブメニュー「メーカ連絡」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 常に「表示不可」を返します。</p>
         * @return サブメニューアイテム「メーカ連絡」の表示可能フラグ
         */
        public boolean canVisibleMaker() {

            // 常時表示不可
            return false;
        }

        /**
         * <p>[概 要] 連絡先一覧画面受取パラメータ「メーカ連絡」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 常にnullを返します。</p>
         * @return 連絡先一覧画面受取パラメータ「メーカ連絡」
         */
        public Object getMakerCP() {

            // 常時表示不可
            return null;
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

            // お客様端末の場合は表示不可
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

            // お客様端末の場合は表示不可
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

            // お客様端末の場合は表示不可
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

            // お客様端末の場合は表示不可。
            // かつ、イベント履歴検索設定画面が表示されていない場合は表示可
            return !clientCommonInfo.isCustomerUser()
            && !EventHistorySrchCL.isExistInstance();
        }

        /**
         * <p>[概 要] イベント履歴検索条件設定機能受取パラメータ「ビル」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return イベント履歴検索条件設定機能受取パラメータ「ビル」
         */
        public EventHistorySrchCP getEventHistorySrchCpOfBill() {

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

            // お客様端末の場合は表示不可。
            // かつ、イベント履歴検索設定画面が表示されていない場合は表示可
            return !clientCommonInfo.isCustomerUser()
            && !EventHistorySrchCL.isExistInstance();
        }

        /**
         * <p>[概 要] イベント履歴検索条件設定機能受取パラメータ「設備」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return イベント履歴検索条件設定機能受取パラメータ「設備」
         */
        public EventHistorySrchCP getEventHistorySrchCpOfEquip() {

            // イベント履歴検索条件設定機能の画面間遷移パラメータ
            EventHistorySrchCP eventHistorySrchCP = createEventHistorySrchCP();

            // 設置フロアＣＤ
            eventHistorySrchCP.setFloorCd(alarmInfo.getFloorCd());
            // 監視装置ＩＤ
            eventHistorySrchCP.setSotiId(alarmInfo.getSotiId());
            // 装置群ＣＤ（未設定）
            // 資産管理会社ＣＤ
            eventHistorySrchCP.setSisnkaiCd(alarmInfo.getSSisnkaiCd());
            // 資産管理事業所ＣＤ
            eventHistorySrchCP.setSisnjgshCd(alarmInfo.getSisnjgshCd());

            if (MHH.isDebug()) {
                MHH.debug("「イベント履歴」→「設備」画面間パラメータ：" + eventHistorySrchCP);
            }
            return eventHistorySrchCP;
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

            // お客様端末の場合は表示不可
            return !clientCommonInfo.isCustomerUser();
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
            // 県域支店ＣＤ
            bilInfoCP.setEigyoCd(alarmInfo.getEigyoCd());
            // ビルＩＤ
            bilInfoCP.setBillId(alarmInfo.getBillId());

            return bilInfoCP;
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

            // お客様端末の場合は表示不可
            return !clientCommonInfo.isCustomerUser();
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

            // 県域支店ＣＤ
            equipInfoCP.setEigyoCd(alarmInfo.getEigyoCd());
            // ビルＩＤ
            equipInfoCP.setBillId(alarmInfo.getBillId());
            // 監視装置ＩＤ
            equipInfoCP.setSotiId(alarmInfo.getSotiId());

            return equipInfoCP;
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

            // お客様端末の場合は表示不可
            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 保守支援WebA・作業計画一覧表示受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebA・作業計画受取パラメータ
         */
        public IWorkPlanListDispCP getWorkPlanListDispCP() {

            WorkPlanListDispCP workPlanListDispCP = new WorkPlanListDispCP();

            // 結果の呼び戻しを設定
            workPlanListDispCP.setExternalSystemUrlCallBack(this);
            // ビルＩＤ
            workPlanListDispCP.setBillId(alarmInfo.getBillId());
            // システム日付を設定
            String ymd = WorkPlanListDispCP.toYMD(System.currentTimeMillis());
            workPlanListDispCP.setYmd(ymd);

            return workPlanListDispCP;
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

            // お客様端末の場合は表示不可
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
            // 県域支店ＣＤ
            alarmMaskCP.setEigyoCd(alarmInfo.getEigyoCd());
            // ビルＩＤ
            alarmMaskCP.setBillId(alarmInfo.getBillId());

            return alarmMaskCP;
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

            // お客様端末の場合は表示不可
            return !clientCommonInfo.isCustomerUser();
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
            comknowRgltInfoCP.setType(SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_BILL);
            // 結果の呼び戻しを設定
            comknowRgltInfoCP.setExternalSystemUrlCallBack(this);
            // 県域支店ＣＤ
            comknowRgltInfoCP.setEigyoCd(alarmInfo.getEigyoCd());
            // ビルＩＤ
            comknowRgltInfoCP.setBillId(alarmInfo.getBillId());
            // 監視装置ＩＤ（未設定）

            return comknowRgltInfoCP;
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

            // お客様端末の場合は表示不可
            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 保守支援WebB・周知・規制情報受取パラメータ「設備」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・周知・規制情報受取パラメータ「設備」
         */
        public IComknowRgltInfoCP getComknowRgltInfoCPEquip() {

            ComknowRgltInfoCP comknowRgltInfoCP = new ComknowRgltInfoCP();

            // 表示区分に設備を設定
            comknowRgltInfoCP.setType(SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_EQUIP);
            // 結果の呼び戻しを設定
            comknowRgltInfoCP.setExternalSystemUrlCallBack(this);
            // 県域支店ＣＤ
            comknowRgltInfoCP.setEigyoCd(alarmInfo.getEigyoCd());
            // ビルＩＤ
            comknowRgltInfoCP.setBillId(alarmInfo.getBillId());
            // 監視装置ＩＤ
            comknowRgltInfoCP.setSotiId(alarmInfo.getSotiId());

            return comknowRgltInfoCP;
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

            // お客様端末の場合は表示不可
            return !clientCommonInfo.isCustomerUser();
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

            // 東西ＯＰＣ識別ＣＤ
            fixtimeMeasDispFuncCP.setOpcsbtCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));

            // ビルＩＤ
            fixtimeMeasDispFuncCP.setBillId(alarmInfo.getBillId());

            return fixtimeMeasDispFuncCP;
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

            // お客様端末の場合は表示不可
            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] Ｐ－ＣＡＤ・ＣＡＤ情報受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return Ｐ－ＣＡＤ・ＣＡＤ情報受取パラメータ
         */
        public ICADInfoDispCP getCADInfoDispCP() {

            CADInfoDispCP cADInfoDispCP = new CADInfoDispCP();

            // 結果の呼び戻しを設定
            cADInfoDispCP.setExternalSystemUrlCallBack(this);

            return cADInfoDispCP;
        }

        /**
         * <p>[概 要] メニューアイテム「災対情報」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「災対情報」の表示可能フラグ
         */
        public boolean canVisibleEmergencyMachineList() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            // お客様端末の場合は表示不可
            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] 保守支援WebA・災対装置情報受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebA・災対装置情報受取パラメータ
         */
        public IEmergencyMachineListCP getEmergencyMachineListCP() {

            EmergencyMachineListCP emergencyMachineListCP = new EmergencyMachineListCP();

            // 結果の呼び戻しを設定
            emergencyMachineListCP.setExternalSystemUrlCallBack(this);
            // ブロック支店ＣＤ
            emergencyMachineListCP.setSitenCd(alarmInfo.getSitenCd());
            // 県域支店ＣＤ      （未設定）
            // サービスセンタＣＤ（未設定）
            // 装置群ＣＤ        （未設定）
            // 装置種別群ＣＤ    （未設定）
            // 資産管理会社ＣＤ  （未設定）

            return emergencyMachineListCP;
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

            // お客様端末の場合は表示不可
            return !clientCommonInfo.isCustomerUser();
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
            cp.setOpcsbtCd(CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));

            // 警報IDを設定
            cp.setKeihoId(alarmInfo.getLatestGenId());

            return cp;
        }
        // III-V2-1 追加終了

        /**
         * <p>[概 要] メニューアイテム「消去」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「消去」の表示可能フラグ
         */
        public boolean canVisiblePowerfailMonitorErase() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            // お客様端末の場合
            if (clientCommonInfo.isCustomerUser()) {
                return false;
            }

            // 停電警報が発生以外(復旧または発生復旧)で、かつ、確認済の場合
            return (alarmInfo.getHeHuFlg() != GenRestDistingConstants.GENERATING)
            && !alarmInfo.getUpdateFlg();

        }

        /**
         * <p>[概 要] 停電監視消去の受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 停電監視消去受取パラメータ
         */
        public IPowerfailMonitorEraseCP getPowerfailMonitorEraseCP() {

            PowerfailMonitorEraseCP cp = new PowerfailMonitorEraseCP();

            // 処理対象画面クラスのインスタンス
            cp.setParentFrame(powerfailMonitorCL);
            // 処理対象行の警報情報
            cp.setAlarmInfo(alarmInfo);
            return cp;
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

                // 停電監視画面の画面終了フラグを未終了に設定
                powerfailMonitorCL.setFrameEndFlag(false);

                // III-V1-5-11 追加開始
                if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.SERVER_ERROR_CD) {
                    MonitoringDialog dialog = MonitoringDialog.createDialog(
                            powerfailMonitorCL, powerfailMonitorCL.getTitle(),
                            null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR,
                            MESSAGE_ID_CONNECT_EXCEPTION, MESSAGE_PARAM);

                    dialog.showDialog();
                } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.OPC_ERROR_CD) {
                    MonitoringDialog dialog = MonitoringDialog.createDialog(
                            powerfailMonitorCL, powerfailMonitorCL.getTitle(),
                            null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, GET_OPC_ERROR);

                    dialog.showDialog();
                } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.SYS_ERROR_CD) {
                    MonitoringDialog dialog = MonitoringDialog.createDialog(
                            powerfailMonitorCL, powerfailMonitorCL.getTitle(),
                            null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);

                    dialog.showDialog();
                } else {
                // III-V1-5-11 追加終了
                    MonitoringDialog dialog = MonitoringDialog.createDialog(powerfailMonitorCL,
                            powerfailMonitorCL.getTitle(), null,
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
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] このときにログの出力は行っていません。</p>
         * @param e 外部システムを URL 起動処理の例外
         */
        public void callBackExternalSystemUrlException(Exception e) {

            // 停電監視画面の画面終了フラグを未終了に設定
            powerfailMonitorCL.setFrameEndFlag(false);

            MonitoringDialog dialog = MonitoringDialog.createDialog(powerfailMonitorCL,
                    powerfailMonitorCL.getTitle(), null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);
            dialog.showDialog();
            // ログ出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(powerfailMonitorCL.getTitle());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_EXCEPTION_LOG);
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
            logHelper.setExecutorName(powerfailMonitorCL.getTitle());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(messageId);
            logHelper.setMessageValues(messageValues);
            logHelper.writeLog();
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
            // 監視系端末の場合は常に表示可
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

            // 東西ＯＰＣ識別ＣＤ
            regIntMeasDispCP.setOpssbtCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // ブロック支店ＣＤ  （未設定）
            // 県域支店ＣＤ      （未設定）
            // サービスセンタＣＤ（未設定）
            // ビルＩＤ
            regIntMeasDispCP.setBillId(alarmInfo.getBillId());
            // 監視装置ＩＤ      （未設定）
            // 表示区分
            regIntMeasDispCP.setType(type);

            return regIntMeasDispCP;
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

            // 東西ＯＰＣ識別ＣＤ
            contactListCP.setOpcSbtCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // 対応基本ＩＤ  （未設定）
            // ブロック支店ＣＤ
            contactListCP.setSitenCd(alarmInfo.getSitenCd());
            // 県域支店ＣＤ
            contactListCP.setEigyoCd(alarmInfo.getEigyoCd());
            // サービスセンタＣＤ
            contactListCP.setScCd(alarmInfo.getScCd());
            // ビルＩＤ
            contactListCP.setBillId(alarmInfo.getBillId());
            // 監視装置ＩＤ  （未設定）
            // 警報ＩＤ(初回発生警報ＩＤ)
            contactListCP.setKeihoId(alarmInfo.getFirstGenId());
            // 起動元画面ＩＤ
            contactListCP.setGamenId(PowerfailMonitorCL.FUNCTION_ID);
            // 添付ファイル数（未設定）

            String xml = null;
            try {

                // ＸＭＬ形式の文字列生成
                xml = PowerfailMonitorXMLCreator.createXML(
                        new PowerfailMonitorXMLCreatorParameters(alarmInfo));

            } catch (Exception e) {
                // システム異常ログを出力
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(PowerfailMonitorCL.FUNCTION_NAME);
                logHelper.setUserId((ClientCommonInfo.getInstance())
                    .getUserId());
                logHelper.setMessageId(MESSAGE_ID_EXCEPTION_LOG);
                logHelper.setException(e);
                logHelper.writeLog();

                // 停電監視画面の画面終了フラグを未終了に設定
                powerfailMonitorCL.setFrameEndFlag(false);

                // ダイアログ出力
                if (monitoringDialog == null) {

                    monitoringDialog = MonitoringDialog.createDialog(powerfailMonitorCL,
                            powerfailMonitorCL.getTitle(), null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR,
                        MESSAGE_ID_EXCEPTION);
                    monitoringDialog.showDialog();
                }
            }
            // PC画面出力用帳票出力イメージXML
            contactListCP.setPcImageXml(xml);
            // i-mode出力用帳票出力イメージXML（未設定）
            // PC画面出力用XSLTファイル名
            contactListCP.setPcXsltFileNm(XslFileNameConstants.MAIL_XSL_SUPPORT_01);
            // i-mode出力用XSLTファイル名（未設定）
            // 添付ファイル              （未設定）
            // 号器          （未設定）
            // 設置フロアＣＤ（未設定）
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

            // 東西ＯＰＣ識別ＣＤ
            eventHistorySrchCP.setWeOpcFlg(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // 画面フラグ  （未設定）
            // 対応基本ＩＤ（未設定）
            // ブロック支店ＣＤ
            eventHistorySrchCP.setSitenCd(alarmInfo.getSitenCd());
            // 県域支店ＣＤ
            eventHistorySrchCP.setEigyoCd(alarmInfo.getEigyoCd());
            // サービスセンタＣＤ
            eventHistorySrchCP.setScCd(alarmInfo.getScCd());
            // ビルＩＤ
            eventHistorySrchCP.setBillId(alarmInfo.getBillId());
            // 装置群ＣＤ  （未設定）

            return eventHistorySrchCP;
        }

        /**
         * <p>[概 要] 設備運転状況項目クラスを作成し、件数、試験項目名称、処理番号を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 設備運転状況項目クラス
         */
        private OpeStatBO createOpeStatInfo() {

            OpeStatBO opeStatBOWork = new OpeStatBO();

            // 機能 ＩＤ
            opeStatBOWork.setSenderFunctionId(powerfailMonitorCL.getFunctionId());
            // 機能名
            opeStatBOWork.setSenderFunctionName(powerfailMonitorCL.getTitle());
            // 東西ＯＰＣ識別ＣＤ
            opeStatBOWork.setEandwOpcDistingCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // 監視装置 ＩＤ
            opeStatBOWork.setSotiId(alarmInfo.getSotiId());
            // 呼び出しＩＤ設定
            opeStatBOWork.setFunctionCallId(OpeStatBO.OPESTATINFO_CALL);

            try {
                // 設備運転状況項目取得処理を呼び出す
                OpeStatInfoGetUtil.getOpeStatInfo(opeStatBOWork);
            } catch (Exception e) {
                return null;
            }
            return opeStatBOWork;
        }
    }
}

/**
 * <p>[概 要] 画面のフォーカス変更を受け取るアダプタです。</p>
 * <p>[詳 細] 停電監視画面が最前面でなくなった時コンテキストメニューが
 *            表示されていた場合にそのコンテキストメニューを非表示にします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/23 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 2007/01/23 浅野 智博 初版
 */
class WindowFocusAdapter implements WindowFocusListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorMouseAdapter.java,v 1.4 2017/06/06 04:46:37 soya.suzuki Exp $";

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

        if ((menu != null) && menu.isShowing()) {
            menu.setVisible(false);
        }
    }
}

/*
 * $Log: PowerfailMonitorMouseAdapter.java,v $
 * Revision 1.4  2017/06/06 04:46:37  soya.suzuki
 * III-V1-5-10 変更 CDレビュー反映（1.インポート削除箇所に削除コメントを記載）
 *
 */
