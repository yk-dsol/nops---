package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail;

//IV-V1-2-1 追加開始
import javax.swing.JButton;
import java.awt.Cursor;
import java.awt.Point;
//IV-V1-2-1 追加終了
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
// CWK2-0047 PT3 追加行
import java.sql.Timestamp;
import java.util.ArrayList;

//v2_2-05 削除行
//import java.util.List;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// II-V1-5-7 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFilterPopupMenu;
//IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
//IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
//IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
//IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.common.constants.SpecialtyInfoReqKindCdConstants;
import jp.co.ntt_f.ops.client.common.gui.menu.AlarmMaskCP;
import jp.co.ntt_f.ops.client.common.gui.menu.AlarmMaskFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.BilInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.BilInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.CADInfoDispCP;
import jp.co.ntt_f.ops.client.common.gui.menu.CADInfoDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.ComknowRgltInfoCP;
// II-V1-5-7 削除行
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
// II-V1-5-7 削除行
//import jp.co.ntt_f.ops.client.common.gui.menu.IComknowRgltInfoFilterMenuTarget;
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
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.common.util.misc.SpecialtyInfoDispUtil;
// III-V1-5-10 削除行
//import jp.co.ntt_f.ops.client.common.gui.menu.WorkPlanListDispFilterPopupMenuItemCreator;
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
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonOpcInfoMap;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.FunctionNumCheck;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.OpeStatBO;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.OpeStatInfoGetUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.XMLCreator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.XMLCreatorParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.MonitoringRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp.EngManageInfoDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp.EngManageInfoDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp.IEngManageInfoDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp.IEngManageInfoDispFilterMenuTarget;
import jp.co.ntt_f.ops.client.monitoring.monitoring.macroalarmconddisp.macroalarmconddisp.IMacroAlarmCondDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.macroalarmconddisp.macroalarmconddisp.IMacroAlarmCondDispFilterMenuTarget;
import jp.co.ntt_f.ops.client.monitoring.monitoring.macroalarmconddisp.macroalarmconddisp.MacroAlarmCondDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.macroalarmconddisp.macroalarmconddisp.MacroAlarmCondDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.manyalarmmasklist.manyalarmmasklist.IManyAlarmMaskListCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.manyalarmmasklist.manyalarmmasklist.IManyAlarmMaskListFilterMenuTarget;
import jp.co.ntt_f.ops.client.monitoring.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListFilterPopupMenuItemCreator;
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
//IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListFilterPopupMenuItemCreator;
//import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.IContactListFilterMenuTarget;
// CWK2-0299 PT2 追加行
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCL;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCP;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.IEventHistoryFilterMenuTarget;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportEntryCP;
// CWK2-0216 PT2 追加開始
import jp.co.ntt_f.ops.client.support.support.supportbasic.seblexbizmonitortarget.SeBlExbizMonitorTarget1CL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.seblexbizmonitortarget.SeBlExbizMonitorTarget2CL;
// CWK2-0216 PT2 追加終了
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
//v2_2-05 削除行
//import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
// CWK2-0216 PT2 削除行
//import jp.co.ntt_f.ops.common.constants.TaiocyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.XslFileNameConstants;
// III-V1-5-11 追加行
import jp.co.ntt_f.ops.message.cs.common.SsoBrowserGetOpcSbtCdReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttf.sso.common.SSOConst;
//IV-V1-2-1 削除行
//import com.klg.jclass.table.JCCellPosition;
// CWK2-0050 PT3 削除行
//import com.klg.jclass.table.JCTableDataEvent;
// CWK2-0050 PT3 削除行
//import com.klg.jclass.table.JCTableDataListener;
//IV-V1-2-1 削除行
//import com.klg.jclass.table.JCTableEnum;


/**
 * <p>[概 要] ビル状況詳細「テーブル」マウスアダプタです。</p>
 * <p>[詳 細] ビル状況詳細画面の「テーブル」にマウスで右クリックされたときに
 *            ポップアップメニューを表示させます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/04/13 CWK2-0159 SI4 対応。<br>
 *            2006/07/06 CWK2-0216 PT2 対応。<br>
 *            2006/07/07 CWK2-0299 PT2 対応。<br>
 *            2006/08/10 CWK2-0047 PT3 対応。<br>
 *            2006/08/23 CWK2-0087 FC2 対応。<br>
 *            2006/09/06 CWK2-0050 PT3 対応。<br>
 *            2007/1/09　v2_2-22変更。<br>
 *            2007/02/05 v2_2-05 変更。<br>
 *            2012/03/29 II-V1-4 変更。<br>
 *            2012/06/18 II-V1-5-7 変更。<br>
 *            2017/05/26 III-V1-5-10 変更。<br>
 *            2017/12/06 III-V1-5-11 変更。</p>
 *            2026/02/09 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 辻本 雅章
 * @author 2006/04/13 橋本 浩一 CWK2-0159 SI4 バグ修正
 * @author 2006/07/06 原口 雅則 CWK2-0216 PT2 バグ修正
 * @author 2006/07/07 原口 雅則 CWK2-0299 PT2 バグ修正
 * @author 2006/08/10 原口 雅則 CWK2-0047 PT3 バグ修正
 * @author 2006/08/23 鈴木 加奈 CWK2-0087 FC2 メッセージ変更
 * @author 2006/09/06 西村 正英 CWK2-0050 PT3 バグ修正
 * @author 2007/1/09 田中 久夫 v2_2-22変更
 * @author 2007/02/05 李 可 v2_2-05 変更
 * @author 2012/03/29 水野 陽一 II-V1-4 変更
 * @author 2012/06/18 林 範そく II-V1-5-7 変更
 * @author 2017/05/26 鈴木 蒼也 III-V1-5-10 変更
 * @author 2017/12/06 陳 ろ III-V1-5-11 変更
 * @author 2026/02/09 申 晙燮 IV-V1-2-1 変更
 */
final class BilSttnDetailMouseAdapter extends MouseAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnDetailMouseAdapter.java,v 1.4 2017/06/06 04:27:14 soya.suzuki Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(BilSttnDetailMouseAdapter.class);

    /**
     * 端末共通情報です。
     */
    private ClientCommonInfo cci = ClientCommonInfo.getInstance();

    /**
     * システム異常の場合のログメッセージＩＤです。
     */
    // CWK2-0087 FC2 修正行
    //private static final String MESSAGE_LOG_ID_EXCEPTION = "CZ00102";
    private static final String MESSAGE_LOG_ID_EXCEPTION = "LZ00104";

    /**
     * システム異常の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_EXCEPTION = "CZ00102";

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

    // IV-V1-2-1 追加行
    /**
     * 行列の境界値です。
     */
    private static final int ROW_COLUMN_ERROR = -999;

    /**
     * お客様ユーザであるかどうかを表すフラグです。
     */
    private final boolean cUserFlg = ClientCommonInfo.getInstance().isCustomerUser();

    /**
     * 端末共通情報．機能番号ユーティリティクラスです。
     */
    private FunctionNumCheck funcNumChk = FunctionNumCheck.getInstance();

    /**
     * ビル状況詳細表示画面です。
     */
    private BilSttnDetailCL bilSttnDetailCL = null;

    /**
     * コンテキストメニューです。
     */
    private BaseFilterPopupMenu menu = null;

    /**
     * ダイアログです。
     */
    private MonitoringDialog monitoringDialog;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilSttnDetailCL ビル状況詳細表示画面
     */
    BilSttnDetailMouseAdapter(BilSttnDetailCL newBilSttnDetailCL) {
        bilSttnDetailCL = newBilSttnDetailCL;
        menu = createFilterPopupMenu(bilSttnDetailCL);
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

            if (event.getComponent() instanceof BaseTable) {

                BaseTable table = (BaseTable) event.getComponent();
                // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
                // IV-V1-2-1 削除開始
                //JCCellPosition cp = table.XYToCell(event.getX(), event.getY());
                //int cpRow = cp.row;
                //int cpColumn = cp.column;
                // IV-V1-2-1 削除終了
                // IV-V1-2-1 追加開始
                Point pt = event.getPoint();
                int cpRow = table.rowAtPoint(pt);
                int cpColumn = table.columnAtPoint(pt);
                // IV-V1-2-1 追加終了
                  
                // CWK2-0050 PT3 修正開始
//                if (JCTableEnum.NOTFOUND == cpRow
//                        || JCTableEnum.NOTFOUND == cpColumn) {
//
//                        return;
//                }
                // IV-V1-2-1 変更行
                //if (JCTableEnum.NOTFOUND == cpRow || JCTableEnum.NOTFOUND == cpColumn) {
                if (ROW_COLUMN_ERROR == cpRow || ROW_COLUMN_ERROR == cpColumn) {
                    if (menu != null && menu.isShowing()) {
                        menu.setVisible(false);
                    }
                    return;
                }
                // IV-V1-2-1 追加行
                // JTableにマウスクリックを通知する処理
                if (cpRow < table.getRowCount() && cpRow >= 0 && cpColumn < table.getColumnCount() && cpColumn >= 0) {
                // CWK2-0050 PT3 修正終了
                // テーブルからデータソースを取得
                    // IV-V1-2-1 変更行
                    //BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getDataSource();
                    BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getBaseTableDataModel();
                    // マウスで右クリックされたテーブル行のインスタンスを取得
                    // IV-V1-2-1 変更行
                    //IBaseTableRow tableRowGroup = tableDataModel.getTableRow(cpRow);
                    IBaseTableRow tableRowGroup = tableDataModel.getTableRowView(cpRow);
                    // 行が所属する行グループを取得
                    IBaseTableRowGroup group = tableRowGroup.getTableRowGroup();

                    if (group != null && group instanceof BilSttnDetailRowGroup) {

                        BilSttnDetailRowGroup rowGroup = (BilSttnDetailRowGroup) group;
                        // 対象オブジェクトを作成
                        BilSttnDetailFilterMenuTarget target
                            = new BilSttnDetailFilterMenuTarget(rowGroup.getAlarmInfo());
                        // コンテキストメニューを表示
                        menu.show(target, table, event.getX(), event.getY());
                    }
                }
            }
        // IV-V1-2-1 追加開始
        } else if (event.getButton() == MouseEvent.BUTTON1) {
            // マウスで左クリックされたとき
            // ポップアップメニューが表示されていたら消去する
            if ((menu != null) && menu.isShowing()) {
                menu.setVisible(false);
            }
            if (event.getComponent() instanceof BaseTable) {

                BaseTable table = (BaseTable) event.getComponent();
                // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
                Point pt = event.getPoint();
                int cpRow = table.rowAtPoint(pt);
                int cpColumn = table.columnAtPoint(pt);
            
                if (ROW_COLUMN_ERROR == cpRow || ROW_COLUMN_ERROR == cpColumn) {
                    return;
                }
                // JTableにマウスクリックを通知する処理
                if (cpRow < table.getRowCount() && cpRow >= 0 && cpColumn < table.getColumnCount() && cpColumn >= 0) {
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

                    if ((group1 != null) && (group1 instanceof BilSttnDetailRowGroup)) {
                        table.setSelection(group1);
                    }
                
                }
            
                // カーソルが変更されていなければ処理しない
                if (table.getCursor().getType() != Cursor.HAND_CURSOR) {
                    return;
                }

                // テーブルからデータソースを取得
                BaseTableDataModel tableDataModel = (BaseTableDataModel)table.getBaseTableDataModel();
                // マウスでクリックされたテーブル行のインスタンスを取得
                IBaseTableRow tableRowGroup = tableDataModel.getTableRowView(cpRow);
                // 行が所属する行グループを取得
                IBaseTableRowGroup group = tableRowGroup.getTableRowGroup();

                if ((group != null) && (group instanceof BilSttnDetailRowGroup)) {

                    // 端末共通情報を取得
                    ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

                    BilSttnDetailRowGroup rowGroup = (BilSttnDetailRowGroup) group;

                    if ((cpColumn == BilSttnDetailRowGroup.CELL_ALARM)
                        // 特異情報管理機能を呼び出す
                        && !clientCommonInfo.isCustomerUser()) {
                        tokuiInfoActionPerformed(rowGroup.getAlarmInfo(), BilSttnDetailRowGroup.CELL_ALARM);
                    }
                }
            }
        // IV-V1-2-1 追加終了
        // CWK2-0050 PT3 追加開始
        } else {
            if (menu != null && menu.isShowing()) {
                menu.setVisible(false);
            }
        // CWK2-0050 PT3 追加終了
        }
    }

    // IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 特異情報管理機能の呼び出し処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] IV-V1-2-1 新規。</p>
     * @param alarmInfo 警報情報
     * @param type 呼び出し種別
     */
    public void tokuiInfoActionPerformed(BilSttnDetailAlarmInfo alarmInfo, int type) {
        // 要求種別
        String reqKind = null;
        //東西ＯＰＣ識別ＣＤ
        String opcCd = null;
        int opcDistingCd = bilSttnDetailCL.getEandwOpcDistingCd();
        if (opcDistingCd != NullValueConstants.INT_NULL) {
            opcCd = String.valueOf(opcDistingCd);
        }
        //表示対象キー
        String dispTargetKey = null;
        if (type == BilSttnDetailRowGroup.CELL_ALARM) {
           // 要求種別に3（警報)
            reqKind = SpecialtyInfoReqKindCdConstants.KEIHO_REQCD;
            // 表示対象キー発生警報ＩＤ
            dispTargetKey = String.valueOf(alarmInfo.getGenId());
        }
        // 特異情報管理機能の呼び出し処理
        SpecialtyInfoDispUtil.specialtyInfoDisp(reqKind, opcCd, dispTargetKey);
    }
    // IV-V1-2-1 追加終了

    /**
     * <p>[概 要] フィルタポップアップメニューを作成します。</p>
     * <p>[詳 細] 下記のアイテム表示をサポートします。
     * <ul>
     * <li>「定間隔計測」→「ビル」</li>
     * <li>「定間隔計測」→「設備」</li>
     * <li>「定間隔計測」→「蓄電池（ビル）」</li>
     * <li>「定間隔計測」→「ENG(ビル）」</li>
     * <li>「運転状態」</li>
     * <li>「診断情報」</li>
     * <li>「地図情報」</li>
     * <li>「収容情報詳細」</li>
     * <li>「停電情報」</li>
     * <li>「ＥＮＧ情報」</li>
     * <li>「Ｂ系装置情報」</li>
     * <li>「マクロ警報情報」</li>
     * <li>「多発警報一覧」</li>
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
     * <li>「Ｐ－ＣＡＤ」</li>
     * </ul></p>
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
        // 「地図情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new MapSysFilterPopupMenuItemCreator());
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
        // 「多発警報一覧」
        filterPopupMenu.addFilterPopupMenuItemCreator(new ManyAlarmMaskListFilterPopupMenuItemCreator());
        // 「対応状況」
        // CWK2-0216 PT2 修正開始
        //filterPopupMenu.addFilterPopupMenuItemCreator(new SupportSituationFilterPopupMenuItemCreator());
        // CWK2-0047 PT3 修正開始
        //filterPopupMenu.addFilterPopupMenuItemCreator(new SupportSituationFilterPopupMenuItemCreator(frame));
        filterPopupMenu.addFilterPopupMenuItemCreator(new SupportSituationOnChkFilterPopupMenuItemCreator(frame));
        // CWK2-0047 PT3 修正終了
        // CWK2-0216 PT2 修正終了
        // 「連絡・配信」
        // CWK2-0299 PT2 修正開始
        //filterPopupMenu.addFilterPopupMenuItemCreator(new ContactListFilterPopupMenuItemCreator());
        // IV-V1-2-1 削除行
        //filterPopupMenu.addFilterPopupMenuItemCreator(new ContactListFilterPopupMenuItemCreator(frame));
        // CWK2-0299 PT2 修正終了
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
        // IV-V1-2-1 削除行
        //filterPopupMenu.addFilterPopupMenuItemCreator(new ComknowRgltInfoFilterPopupMenuItemCreator());
        // 「定時計測」
        filterPopupMenu.addFilterPopupMenuItemCreator(new FixtimeMeasDispFuncFilterPopupMenuItemCreator());
        // 「Ｐ－ＣＡＤ」
        filterPopupMenu.addFilterPopupMenuItemCreator(new CADInfoDispFilterPopupMenuItemCreator());
        return filterPopupMenu;
    }

    /**
     * <p>[概 要] マウスがクリックされた対象です。</p>
     * <p>[詳 細] マウスクリックされたビル状況詳細表示画面「テーブル」の行が対象となります。
     *           「テーブル」の行をラップしています。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2017/12/06 III-V1-5-11 変更。</p>
     *            2026/02/09 IV-V1-2-1 変更。</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.4 $</p>
     * @author 辻本 雅章
     * @author 2017/12/06 陳 ろ III-V1-5-11 変更
     * @author 2026/02/09 申 晙燮 IV-V1-2-1 変更
     */
    private final class BilSttnDetailFilterMenuTarget implements
            IRegIntMeasDispFilterMenuTarget,
            IOpeStatInfoFilterMenuTarget,
            ICheckInfoFilterMenuTarget,
            IMapSysFilterMenuTarget,
            IAccomInfoDetailFilterMenuTarget,
            IPowerfailInfoDispFilterMenuTarget,
            IEngManageInfoDispFilterMenuTarget,
            IBkupEquipInfoFilterMenuTarget,
            IMacroAlarmCondDispFilterMenuTarget,
            IManyAlarmMaskListFilterMenuTarget,
            ISupportSituationFilterMenuTarget,
            // IV-V1-2-1 削除行
            //IContactListFilterMenuTarget,
            IEventHistoryFilterMenuTarget,
            IBilInfoFilterMenuTarget,
            IEquipInfoFilterMenuTarget,
            IWorkPlanListDispFilterMenuTarget,
            IAlarmMaskFilterMenuTarget,
            // IV-V1-2-1 削除行
            //IComknowRgltInfoFilterMenuTarget,
            IFixtimeMeasDispFuncFilterMenuTarget,
            ICADInfoDispFilterMenuTarget,
            IExternalSystemUrlCallBack {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BilSttnDetailMouseAdapter.java,v 1.4 2017/06/06 04:27:14 soya.suzuki Exp $";

        /**
         * マウスクリックされたビル状況詳細表示画面「テーブル」の行です。
         */
        private BilSttnDetailAlarmInfo alarmInfo;

        /**
         * 画面が保持しているビル情報です。
         */
        private BilSttnDetailBillInfo bilInfo;

        /**
         * 接続先 OPC 区分です。
         */
        private int connOpcKbn = NullValueConstants.INT_NULL;

        /**
         * 設備運転状況項目クラスです。
         */
        OpeStatBO opeStatBO = null;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newTableAlarmInfo マウスクリックされたビル状況詳細表示画面「テーブル」の行
         */
        private BilSttnDetailFilterMenuTarget(
                BilSttnDetailAlarmInfo newTableAlarmInfo) {

            // 選択した行の警報情報をセットします。
            alarmInfo = newTableAlarmInfo;

            // 画面が保持するビル情報をセットします。
            bilInfo = bilSttnDetailCL.getBilSttnDetailBillInfo();

            // 東西ＯＰＣ識別ＣＤ
            connOpcKbn = bilSttnDetailCL.getEandwOpcDistingCd();
        }

        /**
         * <p>[概 要] メニューアイテム「収容情報詳細表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「収容情報詳細表示」の表示可能フラグ true:表示可能/false:表示不可
         */
        public boolean canVisibleA050100() {

            // お客様ユーザ以外
            return !cUserFlg;
        }

        /**
         * <p>[概 要] 収容情報詳細表示画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 収容情報詳細表示画面受取パラメータ
         */
        public IAccomInfoDetailCP getAccomInfoDetailReqCP() {

            // 収容情報詳細メニュー押下処理のパラメータを作成
            AccomInfoDetailCP accomInfoDetailCP = new AccomInfoDetailCP();
            // 東西ＯＰＣ識別ＣＤ
            accomInfoDetailCP.seteandwOpcDistingCd(connOpcKbn);
            // ブロック支店ＣＤ
            accomInfoDetailCP.setblockBranchCd(bilInfo.getSitenCd());
            // 県域支店ＣＤ
            accomInfoDetailCP.setkenikiBranchCd(bilInfo.getEigyoCd());
            // サービスセンタＣＤ
            accomInfoDetailCP.setscCd(bilInfo.getScCd());
            // ビルＩＤ
            accomInfoDetailCP.setbilId(bilInfo.getBillId());
            // 監視装置ＩＤ
            accomInfoDetailCP.setSotiId(alarmInfo.getSotiId());
            // 警報履歴ＩＤ
            accomInfoDetailCP.setAlarmId(NullValueConstants.LONG_NULL);

            return accomInfoDetailCP;
        }

        /**
         * <p>[概 要] メニューアイテム「停電情報表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] v2_2-05 削除。<p>
         * @return 「停電情報表示」の表示可能フラグ true:表示可能/false:表示不可
         */
        //public boolean canVisibleA040100() {

        //    // 表示されているテーブルを取得
        //    BaseTable visibleTable = bilSttnDetailCL.getVisibleTable();
        //    // 表示されているテーブルから行グループリストを取得
        //    List rowGroupList = visibleTable.getSnapShotGroupRowList();

        //    int rowGroupListCount = rowGroupList.size();
        //    for (int i = 0; i < rowGroupListCount; i++) {

        //        // 行グループリストより行グループを取得
        //        BilSttnDetailRowGroup rowGroup = (BilSttnDetailRowGroup) rowGroupList.get(i);
        //        // 行グループより行の警報情報を取得
        //        BilSttnDetailAlarmInfo tableAlarmInfo = rowGroup.getAlarmInfo();
        //        // 警報種別が「停電」の場合
        //        if (tableAlarmInfo.getKeihousbtCd()
        //                == KeihouSbtCdConstants.POWER_FAILURE) {

        //            // お客様端末でない場合
        //            return !cUserFlg;
        //        }
        //    }

        //    return false;
        //}

        /**
         * <p>[概 要] メニューアイテム「受電形態情報表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] v2_2-05 追加。<p>
         * @return 「受電形態情報表示」の表示可能フラグ true:表示可能/false:表示不可
         */
        public boolean canVisibleA040100() {
            // お客様端末でない場合
            return !cUserFlg;
        }

        /**
         * <p>[概 要] 停電情報表示画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 停電情報表示画面受取パラメータ
         */
        public IPowerfailInfoDispCP getPowerfailInfoDispReqCP() {
            PowerfailInfoDispCP cp = new PowerfailInfoDispCP();
            // 東西ＯＰＣ識別ＣＤ
            cp.seteandwOpcDistingCd(connOpcKbn);
            // ブロック支店ＣＤ
            cp.setblockBranchCd(bilInfo.getSitenCd());
            // 県域支店ＣＤ
            cp.setkenikiBranchCd(bilInfo.getEigyoCd());
            // サービスセンタＣＤ
            cp.setscCd(bilInfo.getScCd());
            // ビルＩＤ
            cp.setbilId(bilInfo.getBillId());
            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「ＥＮＧ管理情報表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「ＥＮＧ管理情報」の表示可能フラグ true:表示可能/false:表示不可
         */
        public boolean canVisibleA030100() {

            // １．お客様端末でない
            // ２．エンジン有無が有ないしは有(共有)
            return !cUserFlg
                    && (bilInfo.getEngFlag() == EngineFlgConstants.EXIST
                            || bilInfo.getEngFlag() == EngineFlgConstants.EXIST_COMMON);
        }

        /**
         * <p>[概 要] ＥＮＧ管理情報表示画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return ＥＮＧ管理情報表示画面受取パラメータ
         */
        public IEngManageInfoDispCP getEngManageInfoDispReqCP() {
            EngManageInfoDispCP cp = new EngManageInfoDispCP();

            //接続先ＯＰＣ識別ＣＤ
            cp.setA030100eandwOpcDistingCd(connOpcKbn);
            //ビルＩＤ
            cp.setA030100bilId(bilInfo.getBillId());
            //ブロック支店ＣＤ
            cp.setblockBranchCd(bilInfo.getSitenCd());
            //県域支店ＣＤ
            cp.setkenikiBranchCd(bilInfo.getEigyoCd());
            //サービスセンタＣＤ
            cp.setscCd(bilInfo.getScCd());

            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「Ｂ系装置情報表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「Ｂ系装置情報」の表示可能フラグ
         */
        public boolean canVisibleA020900() {

            // １．お客様端末以外の場合
            // ２．Ｂ系の場合
            return !cUserFlg
                    && alarmInfo.getMbFlg() == MbFlgConstants.BKUPRE;
        }

        /**
         * <p>[概 要] Ｂ系装置情報表示画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return Ｂ系装置情報表示画面受取パラメータ
         */
        public IBkupEquipInfoCP getBkupEquipInfoReqCP() {
            BkupEquipInfoCP cp = new BkupEquipInfoCP();

            //接続先ＯＰＣ識別ＣＤ
            cp.setA020900eandwOpcDistingCd(connOpcKbn);
            //ブロック支店ＣＤ
            cp.setblockBranchCd(bilInfo.getSitenCd());
            //県域支店ＣＤ
            cp.setkenikiBranchCd(bilInfo.getEigyoCd());
            //サービスセンタＣＤ
            cp.setscCd(bilInfo.getScCd());
            //ビルＩＤ
            cp.setbilId(bilInfo.getBillId());
            //監視装置ＩＤ
            cp.setA020900SotiId(StringUtil.toEmptyString(alarmInfo.getSotiId()));
            if (MHH.isDebug()) {
                MHH.debug("Ｂ系装置情報メニューデータ：" + cp.toString());
            }

            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「マクロ警報条件表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「マクロ警報条件表示」の表示可能フラグ
         */
        public boolean canVisibleA070100() {

            // １．お客様端末以外の場合
            // ２．警報種別CDがマクロ警報の場合
            return !cUserFlg
                    && alarmInfo.getKeihoSibtCd() == KeihoSibtCdConstants.MACRO;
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
            macroAlarmCondDispCP[0].setA070100eandwOpCDistingCD(connOpcKbn);
            // ブロック支店ＣＤ
            macroAlarmCondDispCP[0].setBlockBranchCD(bilInfo.getSitenCd());
            // 県域支店ＣＤ
            macroAlarmCondDispCP[0].setkenikiBranchCD(bilInfo.getEigyoCd());
            // サービスセンタＣＤ
            macroAlarmCondDispCP[0].setscCD(bilInfo.getScCd());
            // ビルＩＤ
            macroAlarmCondDispCP[0].setA070100BillID(bilInfo.getBillId());
            // 発生警報ＩＤ
            macroAlarmCondDispCP[0].setA070100AlarmHistoryID(alarmInfo.getGenId());

            return macroAlarmCondDispCP;
        }

        /**
         * <p>[概 要] メニューアイテム「多発警報マスク一覧表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「多発警報マスク一覧表示」の表示可能フラグ
         */
        public boolean canVisibleA060100() {

            // 常に表示
            return true;
        }

        /**
         * <p>[概 要] 多発警報マスク一覧表示画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 多発警報マスク一覧表示画面受取パラメータ
         */
        public IManyAlarmMaskListCP getManyAlarmMaskListReqCP() {

            ManyAlarmMaskListCP cp = new ManyAlarmMaskListCP();
            //接続先ＯＰＣ識別ＣＤ
            cp.setA060100eandwOpcDistingCd(connOpcKbn);
            //ブロック支店ＣＤ
            cp.setA060100blockBranchCd(bilInfo.getSitenCd());
            //県域支店ＣＤ
            cp.setA060100kenikiBranchCd(bilInfo.getEigyoCd());
            //サービスセンタＣＤ
            cp.setA060100scCd(bilInfo.getScCd());
            //ビルＩＤ
            cp.setA060100bilId(bilInfo.getBillId());
            if (MHH.isDebug()) {
                MHH.debug("多発警報マスク一覧表示画面受取パラメータ：" + cp.toString());
            }
            return cp;
        }

        /**
         * <p>[概 要] 外部システムを URL 起動処理から返却されたコードの通知を受けます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param code 外部システムを URL 起動処理から返却されたコード
         */
        public void callBackExternalSystemUrlCode(int code) {

            if (code != SSOConst.SSO_MSG_GENERAL_SUCCESS) {

                // ビル状況詳細画面の画面終了フラグを未終了に設定
                bilSttnDetailCL.setFrameEndFlag(false);

                // III-V1-5-11 追加開始
                if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.SERVER_ERROR_CD) {
                    createAndShowDialog(MESSAGE_ID_CONNECT_EXCEPTION, MESSAGE_PARAM);
                } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.OPC_ERROR_CD) {
                    if (monitoringDialog == null) {
                        monitoringDialog = MonitoringDialog.createDialog(
                                bilSttnDetailCL, bilSttnDetailCL.getTitle(),
                                null, DialogConstants.BUTTON_KIND_OK,
                                DialogConstants.MESSAGE_KIND_ERROR, GET_OPC_ERROR);
    
                        monitoringDialog.showDialog();
                    }
                } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.SYS_ERROR_CD) {
                    if (monitoringDialog == null) {
                        monitoringDialog = MonitoringDialog.createDialog(
                                bilSttnDetailCL, bilSttnDetailCL.getTitle(),
                                null, DialogConstants.BUTTON_KIND_OK,
                                DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);
    
                        monitoringDialog.showDialog();
                    }
                } else {
                // III-V1-5-11 追加終了
                    createAndShowDialog(MESSAGE_ID_URL_ERROR, new String[] {String.valueOf(code)});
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

            // ビル状況詳細画面の画面終了フラグを未終了に設定
            bilSttnDetailCL.setFrameEndFlag(false);

            // ダイアログ表示
            createAndShowDialog(MESSAGE_ID_EXCEPTION, null);

            // ログ出力
            writeErrorLog(MESSAGE_LOG_ID_EXCEPTION, e);
        }

        /**
         * <p>[概 要] メニューアイテム「警報マスク一覧」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「警報マスク一覧」の表示可能フラグ
         */
        public boolean canVisibleAlarmMask() {

            // お客様端末以外の場合
            return !cUserFlg;
        }

        /**
         * <p>[概 要] メニューアイテム「ビル情報」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「ビル情報」の表示可能フラグ
         */
        public boolean canVisibleBilInfo() {

            // お客様端末以外の場合
            return !cUserFlg;
        }

        /**
         * <p>[概 要] メニューアイテム「Ｐ－ＣＡＤ」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「Ｐ－ＣＡＤ」の表示可能フラグ
         */
        public boolean canVisibleCADInfoDisp() {

            // お客様端末以外の場合
            return !cUserFlg;
        }

        /**
         * <p>[概 要] メニューアイテム「周知連絡」のサブメニュー「ビル」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「ビル」の表示可能フラグ
         */
        public boolean canVisibleComknowRgltInfoBil() {

            // お客様端末以外の場合
            return !cUserFlg;
        }

        /**
         * <p>[概 要] メニューアイテム「周知連絡」のサブメニュー「設備」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「設備」の表示可能フラグ
         */
        public boolean canVisibleComknowRgltInfoEquip() {

            // お客様端末以外の場合
            return !cUserFlg;
        }

        /**
         * <p>[概 要] メニューアイテム「設備情報」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「設備情報」の表示可能フラグ
         */
        public boolean canVisibleEquipInfo() {

            // お客様端末以外の場合
            return !cUserFlg;
        }

        /**
         * <p>[概 要] メニューアイテム「定時計測」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「定時計測」の表示可能フラグ
         */
        public boolean canVisibleFixtimeMeasDispFunc() {

            // お客様端末以外の場合
            return !cUserFlg;
        }

        /**
         * <p>[概 要] メニューアイテム「地図情報」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「地図情報」の表示可能フラグ
         */
        public boolean canVisibleMapInfo() {

            // II-V1-5-7 変更開始
            // １．お客様端末以外の場合
            //// ２．端末共通情報の地図情報表示システムフラグが true の場合表示可能
            return !cUserFlg;
            //        && cci.isMapSystemFlag();
            // II-V1-5-7 変更終了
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
         * <p>[概 要] メニューアイテム「定間隔計測」のサブメニュー「設備」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「設備」の表示可能フラグ
         */
        public boolean canVisibleRegIntMeasDispEquip() {

            return isVisibleRegIntMeasDisp();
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
         * <p>[概 要] メニューアイテム「定間隔計測」のサブメニュー「ＥＮＧ（ビル）」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「ＥＮＧ（ビル）」の表示可能フラグ
         */
        public boolean canVisibleRegIntMeasDispEng() {

            if (!isVisibleRegIntMeasDisp()) {
                return false;
            }

            // メニューアイテム「定間隔計測」のサブメニューアイテム「ＥＮＧ（ビル）」は
            // フラグが true の場合表示可能
            return bilInfo.getEngFlag() == EngineFlgConstants.EXIST
                    || bilInfo.getEngFlag() == EngineFlgConstants.EXIST_COMMON;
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
         * <p>[概 要] 定間隔計測表示画面受取パラメータ「設備」を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 定間隔計測表示画面受取パラメータ「設備」
         */
        public IRegIntMeasDispCP getCheckInfoDispCPEquip() {

            // 定間隔計測表示画面の画面間遷移パラメータを作成
            RegIntMeasDispCP regIntMeasDispCP = createRegIntMeasDispCP(IRegIntMeasDispCP.TYPE_EQUIP);
            // 監視装置ＩＤ
            regIntMeasDispCP.setSotiId(alarmInfo.getSotiId());
            return regIntMeasDispCP;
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
         * <p>[概 要] 定間隔計測表示画面受取パラメータ「ＥＮＧ（ビル）」を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 定間隔計測表示画面受取パラメータ「ＥＮＧ（ビル）」
         */
        public IRegIntMeasDispCP getCheckInfoDispCPEng() {

            return createRegIntMeasDispCP(IRegIntMeasDispCP.TYPE_ENG);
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
            opeStatInfoCP.setOpcSbtCd(connOpcKbn);
            // ブロック支店ＣＤ
            opeStatInfoCP.setSitenCd(bilInfo.getSitenCd());
            // 県域支店ＣＤ
            opeStatInfoCP.setEigyoCd(bilInfo.getEigyoCd());
            // サービスセンタＣＤ
            opeStatInfoCP.setScCd(bilInfo.getScCd());
            // ビルＩＤ
            opeStatInfoCP.setBillId(bilInfo.getBillId());

            // 設備 I/F 種別の判定
            if (alarmInfo.getSotiIfCd() == SotiIfCdConstants.SNMP) {
                // 監視装置ＩＤ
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
                MHH.debug("運転状態情報画面受取パラメータ：" + opeStatInfoCP);
            }
            return opeStatInfoCP;
        }

        /**
         * <p>[概 要] 診断情報表示画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] v2_2-22 変更</p>
         * @return 診断情報表示画面受取パラメータ
         */
        public ICheckInfoDispCP getCheckInfoDispReqCP() {

            // 診断情報表示画面受取パラメータを作成
            CheckInfoDispCP checkInfoDispCP = new CheckInfoDispCP();

            // 東西ＯＰＣ識別ＣＤを設定
            checkInfoDispCP.setOpssbtCd(connOpcKbn);
            // ブロック支店ＣＤを設定
            checkInfoDispCP.setSitenCd(bilInfo.getSitenCd());
            // ブロック支店名称を設定
            checkInfoDispCP.setSitenNm(bilInfo.getSitenNm());
            // 県域支店ＣＤを設定
            checkInfoDispCP.setEigyoCd(bilInfo.getEigyoCd());
            // 県域支店名称を設定
            checkInfoDispCP.setEigyoNm(bilInfo.getEigyoNm());
            // サービスセンタＣＤを設定
            checkInfoDispCP.setScCd(bilInfo.getScCd());
            // サービスセンタ名称を設定
            checkInfoDispCP.setScNm(bilInfo.getScNm());
            // 資産管理会社ＣＤを設定
            checkInfoDispCP.setSisnkaiCd(bilInfo.getKSisnkaiCd());
            // 資産管理会社名称を設定
            checkInfoDispCP.setSisnkaiNm(bilInfo.getKSisnkaiNm());
            // ビルＩＤを設定
            checkInfoDispCP.setBillId(bilInfo.getBillId());
            // ビル名称を設定
            checkInfoDispCP.setBillNm(bilInfo.getBillNm());
            // ビル読み仮名を設定
            checkInfoDispCP.setBillKnm(bilInfo.getBillKnm());
            // ビルランクＣＤを設定
            checkInfoDispCP.setBlrankCd(bilInfo.getBlrankCd());
            // ビルランクを設定
            checkInfoDispCP.setBlrankNm(bilInfo.getBillRkMark());
            // 設置フロアＣＤを設定
            checkInfoDispCP.setFloorCd(alarmInfo.getFloorCd());
            // 設置フロア名称を設定
            checkInfoDispCP.setFloorNm(alarmInfo.getNewestFloorNm());
            // 監視装置名称（共有）を設定
            checkInfoDispCP.setSotNm1(alarmInfo.getNewestSotNm1());
            // 監視装置名称（個別）を設定
            checkInfoDispCP.setSotNm2(alarmInfo.getNewestSotNm2());
            // 号器を設定
            checkInfoDispCP.setGoki(alarmInfo.getNewestGoki());
            // 設備資産管理会社ＣＤを設定
            checkInfoDispCP.setSisnkaiCd2(alarmInfo.getSSisnkaiCd());
            // 設備資産管理会社名称を設定
            checkInfoDispCP.setSisnkaiNm2(alarmInfo.getNewestSSisnkaiNm());
            // 設備資産管理事業所ＣＤを設定
            checkInfoDispCP.setSisnjgshCd(alarmInfo.getSisnjgshCd());
            // 設備資産管理事業所名称を設定
            checkInfoDispCP.setSisnjgshNm(alarmInfo.getNewestSisnjgshNm());
            // 診断グループ識別を設定
            //v2_2-22 変更開始
            //checkInfoDispCP.setShindanG(alarmInfo.getGenShindanG());
            if (alarmInfo.getGenShindanG() != null) {
                checkInfoDispCP.setShindanG(alarmInfo.getGenShindanG());
            }
            //v2_2-22 変更終了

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
         * <p>[概 要] メニューアイテム「運転状態」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「運転状態」の表示可能フラグ
         */
        public boolean canVisibleOpeStatInfo() {

            // お客様端末の場合
            if (cUserFlg) {

                // 端末共通情報・機能番号に運転状態の機能番号が存在しない場合
                if (!funcNumChk.isOperationSituationCheck()) {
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
         * <p>[概 要] メニューアイテム「診断情報」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「診断情報」の表示可能フラグ
         */
        public boolean canVisibleCheckInfo() {

             //診断グループ識別が null の場合は表示しない
             if (alarmInfo.getGenShindanG() == null) {
                    return false;
             }

            // お客様端末の場合
            if (cUserFlg) {

                return funcNumChk.isCheckupInformationCheck();
            }

            return true;
        }

        /**
         * <p>[概 要] メニューアイテム「作業計画」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「作業計画」の表示可能フラグ
         */
        public boolean canVisibleWorkPlanListDisp() {

            // お客様端末以外の場合
            return !cUserFlg;
        }

        /**
         * <p>[概 要] 地図システム・地図情報受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 地図システム・地図情報受取パラメータ
         */
        public IMapSysCP getMapInfoCP() {

            // 地図情報表示システムの受取パラメータを生成
            MapSysCP cp = new MapSysCP();

            // II-V1-5-7 追加行
            cp.setExternalSystemUrlCallBack(this);

            // 地図システム・地図情報受取パラメータ設定
            cp.setBillId(bilInfo.getBillId());

            if (MHH.isDebug()) {
                MHH.debug("地図システム・地図情報受取パラメータ設定 : " + cp.toString());
            }
            return cp;
        }

        /**
         * <p>[概 要] 保守支援WebB・ビル情報受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・ビル情報受取パラメータ
         */
        public IBilInfoCP getBilInfoCP() {

            BilInfoCP cp = new BilInfoCP();
            // 結果の呼び戻しを設定
            cp.setExternalSystemUrlCallBack(this);
            if (MHH.isDebug()) {
                MHH.debug("保守支援WebB・ビル情報受取パラメータ設定");
            }

            // 県域支店ＣＤを設定
            cp.setEigyoCd(bilInfo.getEigyoCd());
            // ビルＩＤを設定
            cp.setBillId(bilInfo.getBillId());
            if (MHH.isDebug()) {
                MHH.debug("ビル情報受取パラメータ：" + cp.toString());
            }
            return cp;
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

            // ビルＩＤを設定
            cp.setBillId(bilInfo.getBillId());
            // 県域支店ＣＤを設定
            cp.setEigyoCd(bilInfo.getEigyoCd());
            // 監視装置ＩＤ
            cp.setSotiId(StringUtil.toEmptyString(alarmInfo.getSotiId()));

            if (MHH.isDebug()) {
                MHH.debug("設備情報受取パラメータ：" + cp.toString());
            }
            return cp;
        }

        /**
         * <p>[概 要] 保守支援WebA・作業計画一覧表示受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebA・作業計画受取パラメータ
         */
        public IWorkPlanListDispCP getWorkPlanListDispCP() {

            WorkPlanListDispCP cp = new WorkPlanListDispCP();
            // 結果の呼び戻しを設定
            cp.setExternalSystemUrlCallBack(this);

            // ビルＩＤ
            cp.setBillId(bilInfo.getBillId());
            // システム日付を設定
            String ymd = WorkPlanListDispCP.toYMD(System.currentTimeMillis());
            cp.setYmd(ymd);

            return cp;
        }

        /**
         * <p>[概 要] 保守支援WebB・警報マスク受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・警報マスク受取パラメータ
         */
        public IAlarmMaskCP getAlarmMaskCP() {

            AlarmMaskCP cp = new AlarmMaskCP();
            // 結果の呼び戻しを設定
            cp.setExternalSystemUrlCallBack(this);
            // 県域支店ＣＤを設定
            cp.setEigyoCd(bilInfo.getEigyoCd());
            // ビルＩＤを設定
            cp.setBillId(bilInfo.getBillId());
            // IV-V1-2-1 追加行
            // 東西OPC識別CD
            cp.setOpcsbtCd(connOpcKbn);
            
            if (MHH.isDebug()) {
                MHH.debug("警報マスク受取パラメータ：" + cp.toString());
            }
            return cp;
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
            comknowRgltInfoCP.setEigyoCd(bilInfo.getEigyoCd());
            // ビルＩＤ
            comknowRgltInfoCP.setBillId(bilInfo.getBillId());
            // 監視装置ＩＤ
            comknowRgltInfoCP.setSotiId(alarmInfo.getSotiId());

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
            comknowRgltInfoCP.setType(SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_EQUIP);
            // 結果の呼び戻しを設定
            comknowRgltInfoCP.setExternalSystemUrlCallBack(this);
            // 県域支店ＣＤ
            comknowRgltInfoCP.setEigyoCd(bilInfo.getEigyoCd());
            // ビルＩＤ
            comknowRgltInfoCP.setBillId(bilInfo.getBillId());
            // 監視装置ＩＤ
            comknowRgltInfoCP.setSotiId(alarmInfo.getSotiId());

            return comknowRgltInfoCP;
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
            fixtimeMeasDispFuncCP.setOpcsbtCd(connOpcKbn);
            // ビルＩＤ
            fixtimeMeasDispFuncCP.setBillId(bilInfo.getBillId());

            if (MHH.isDebug()) {
                MHH.debug("定時計測表示機能受取パラメータ：" + fixtimeMeasDispFuncCP.toString());
            }

            return fixtimeMeasDispFuncCP;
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

        /**
         * <p>[概 要] メニューアイテム「対応状況」のサブメニュー「対応情報発行」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「対応情報発行」の表示可能フラグ
         */
        public boolean canVisibleSeBlExbizMonitorTarget1CL() {

            // CWK2-0216 PT2 修正開始
            //// １．お客様端末でない
            //// ２．対応中フラグが「対応前」
            //return !cUserFlg && alarmInfo.getNewestTaiocyuFlg() == TaiocyuFlgConstants.FLG_BEFORE;
            // お客様端末の場合
            return !cUserFlg
            && !SeBlExbizMonitorTarget1CL.isExistInstance()
            && !SeBlExbizMonitorTarget2CL.isExistInstance();
            // CWK2-0216 PT2 修正終了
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
            // 発生警報ＩＤ
            supportEntryCP.setKeihoId(alarmInfo.getGenId());
            // 対応基本TBL登録・更新,対応履歴登録・更新用BO
            SupportEntryBO supportEntryBO = new SupportEntryBO();
            // 情報区分ＣＤ(“ＢＬ（監視対象）”)
            supportEntryBO.setJohokbnCd(JohoKbnCdConstants.BL_MONITOR_ON);
            // ブロック支店ＣＤ
            supportEntryBO.setSitenCd(bilInfo.getSitenCd());
            // 県域支店ＣＤ
            supportEntryBO.setEigyoCd(bilInfo.getEigyoCd());
            // サービスセンタＣＤ
            supportEntryBO.setScCd(bilInfo.getScCd());
            // ビルＩＤ
            supportEntryBO.setBillId(bilInfo.getBillId());
            // 設置フロアＣＤ
            supportEntryBO.setFloorCd(alarmInfo.getFloorCd());
            // 監視装置ＩＤ
            supportEntryBO.setSotiId(alarmInfo.getSotiId());
            // 資産管理会社ＣＤ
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
            // 発生警報ＩＤ
            supportEntryBO.setKeihoId(alarmInfo.getGenId());
            // 警報発生日時
            supportEntryBO.setHatuDt(new Timestamp(alarmInfo.getAlarmGenDt().getTime()));
            // 資産管理事業所ＣＤ
            supportEntryBO.setSisnjgshCd(alarmInfo.getSisnjgshCd());
            // 警報種別ＣＤ
            supportEntryBO.setKeihousbtCd(alarmInfo.getKeihousbtCd());
            // 警報内容ＣＤ
            supportEntryBO.setKeihouCd(alarmInfo.getKeihouCd());
            // 対応分類ＣＤ
            supportEntryBO.setTaioubunruiCd(alarmInfo.getTaioubunruiCd());
            // 東西ＯＰＣ識別ＣＤ
            supportEntryBO.setOpcSbtCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(bilInfo.getSitenCd()));
            // CWK2-0047 PT3 追加終了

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

            // お客様ユーザ以外
            return !cUserFlg;
        }

        /**
         * <p>[概 要] 対応情報検索条件設定の画面間パラメータを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 対応情報検索条件設定の画面間パラメータ
         */
        public SupportInfoSearchCondSetupCP getSupportInfoSearchCondSetupCP() {
            SupportInfoSearchCondSetupCP supportCP = new SupportInfoSearchCondSetupCP();
            // 画面間パラメータ
            // ブロック支店CD
            supportCP.setSitenCd(bilInfo.getSitenCd());
            // ブロック支店名称
            supportCP.setSitenNm(bilInfo.getSitenNm());
            // 県域支店CD
            supportCP.setEigyoCd(bilInfo.getEigyoCd());
            // 県域支店名称
            supportCP.setEigyoNm(bilInfo.getEigyoNm());
            // サービスセンタCD
            supportCP.setScCd(bilInfo.getScCd());
            // サービスセンタ名称
            supportCP.setScNm(bilInfo.getScNm());
            // ビルID
            supportCP.setBillId(bilInfo.getBillId());
            // ビル名称
            supportCP.setBillTaNm(bilInfo.getBillNm());
            // 設置フロアCD
            supportCP.setFloorCd(alarmInfo.getFloorCd());
            // 設置フロア名称
            supportCP.setFloorTaNm(alarmInfo.getNewestFloorNm());
            // 監視装置ID
            supportCP.setSotiId(alarmInfo.getSotiId());
            // 資産管理事業所CD
            supportCP.setSisnjgshCd(alarmInfo.getSisnjgshCd());
            // 資産管理事業所名称
            supportCP.setSisnjgshNm(alarmInfo.getNewestSisnjgshNm());
            // 号器
            supportCP.setGoki(alarmInfo.getNewestGoki());
            // 資産管理会社CD
            supportCP.setSisnkaiSotaCd(alarmInfo.getSSisnkaiCd());
            // 資産管理会社名称
            supportCP.setSisnkaiNm(alarmInfo.getNewestSSisnkaiNm());
            // 東西OPC区分
            supportCP.setOpcSbtCd(CommonOpcInfoMap.getInstance().getOpssbtCd(bilInfo.getSitenCd()));
            // CWK2-0159 SI4 追加開始
            // 警報ID
            // 発生系なので発生警報IDを設定する
            supportCP.setKeihoId(alarmInfo.getGenId());
            // CWK2-0159 SI4 追加終了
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

            // お客様ユーザ以外
            return !cUserFlg;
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

            // お客様ユーザ以外
            return !cUserFlg;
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

            // 監視装置ＩＤ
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

            // お客様ユーザ以外
            return !cUserFlg;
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

            // お客様ユーザ以外
            return !cUserFlg;
        }

        /**
         * <p>[概 要] メニューアイテム「連絡・配信」のサブメニュー「メーカ連絡」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「メーカ連絡」の表示可能フラグ
         */
        public boolean  canVisibleMaker() {

            // お客様ユーザ以外
            return !cUserFlg;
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

            // 監視装置ＩＤ
            contactListCP.setSotiId(alarmInfo.getSotiId());

            return contactListCP;
        }

        /**
         * <p>[概 要] メニューアイテム「連絡・配信」のサブメニュー「調達先」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「調達先」の表示可能フラグ
         */
        public boolean canVisibleSupplier() {

            // お客様ユーザ以外
            return !cUserFlg;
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

            // お客様ユーザ以外
            return !cUserFlg;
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

            // お客様ユーザ以外
            return !cUserFlg;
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

            // CWK2-0299 PT2 修正開始
            //// お客様ユーザ以外
            //return !cUserFlg;
            return !cUserFlg && !EventHistorySrchCL.isExistInstance();
            // CWK2-0299 PT2 修正終了
        }

        /**
         * <p>[概 要] イベント履歴検索条件設定機能受取パラメータ「ビル」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return イベント履歴検索条件設定機能受取パラメータ「ビル」
         */
        public EventHistorySrchCP getEventHistorySrchCpOfBill() {

            // CWK2-0299 PT2 削除開始
            //// ビル状況詳細画面の画面終了フラグを未終了に設定
            //bilSttnDetailCL.setFrameEndFlag(false);
            // CWK2-0299 PT2 削除終了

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

            // CWK2-0299 PT2 修正開始
            //// お客様ユーザ以外
            //return !cUserFlg;
            return !cUserFlg && !EventHistorySrchCL.isExistInstance();
            // CWK2-0299 PT2 修正終了
        }

        /**
         * <p>[概 要] イベント履歴検索条件設定機能受取パラメータ「設備」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return イベント履歴検索条件設定機能受取パラメータ「設備」
         */
        public EventHistorySrchCP getEventHistorySrchCpOfEquip() {

            // CWK2-0299 PT2 削除開始
            //// ビル状況詳細画面の画面終了フラグを未終了に設定
            //bilSttnDetailCL.setFrameEndFlag(false);
            // CWK2-0299 PT2 削除終了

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
         * <p>[概 要] ダイアログを生成し表示します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param messageId     メッセージID
         * @param messageValues メッセージに埋め込む文字列
         */
        private void createAndShowDialog(String messageId, String[] messageValues) {

            // ダイアログ出力
            if (monitoringDialog == null) {
                monitoringDialog = MonitoringDialog.createDialog(
                        bilSttnDetailCL,
                        bilSttnDetailCL.getTitle(),
                        null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        messageId,
                        messageValues);
                // ダイアログを表示する
                monitoringDialog.showDialog();
            }
        }

        /**
         * <p>[概 要] ログメッセージを出力します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param messageId    メッセージ ID
         * @param newException 処理異常ログの出力原因となった例外
         */
        private void writeErrorLog(String messageId, Throwable newException) {
            // ログ出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(bilSttnDetailCL.getTitle());
            logHelper.setUserId(cci.getUserId());
            logHelper.setMessageId(messageId);
            logHelper.setException(newException);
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
            logHelper.setExecutorName(bilSttnDetailCL.getTitle());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(messageId);
            logHelper.setMessageValues(messageValues);
            logHelper.writeLog();
        }

        /**
         * <p>[概 要] 定間隔計測表示画面受取パラメータを生成します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param type 表示区分
         * @return 定間隔計測表示画面受取パラメータ
         */
        private RegIntMeasDispCP createRegIntMeasDispCP(int type) {
            RegIntMeasDispCP cp = new RegIntMeasDispCP();
            // ビルＩＤ
            cp.setBillId(bilInfo.getBillId());
            // 県域支店ＣＤ
            cp.setEigyoCd(bilInfo.getEigyoCd());
            // 東西ＯＰＣ識別ＣＤ
            cp.setOpssbtCd(connOpcKbn);
            // サービスセンタＣＤ
            cp.setScCd(bilInfo.getScCd());
            // ブロック支店ＣＤ
            cp.setSitenCd(bilInfo.getSitenCd());
            // 監視装置ＩＤ
            cp.setSotiId(alarmInfo.getSotiId());
            // 表示区分（ビル）
            cp.setType(type);

            if (MHH.isDebug()) {
                MHH.debug("定間隔計測「ビル」:" + cp.toString());
            }
            return cp;
        }

        /**
         * <p>[概 要] 定間隔計測表示画面機能のメニューの表示可否を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 定間隔計測表示画面の表示可否
         */
        private boolean isVisibleRegIntMeasDisp() {

            // お客様端末の場合
            if (cUserFlg) {

                return funcNumChk.isRegularIntervalsCheck();
            }
            return true;
        }

        /**
         * <p>[概 要] 設備運転状況項目クラスを作成し、件数、試験項目名称、処理番号を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param functionCallId 呼び出しＩD
         * @return 設備運転状況項目クラス
         */
        private OpeStatBO createOpeStatInfo(String functionCallId) {

            // 設備運転状況項目
            OpeStatBO opeStatBOWork = new OpeStatBO();
            // 機能 ID
            opeStatBOWork.setSenderFunctionId(bilSttnDetailCL.getFunctionId());
            // 機能名
            opeStatBOWork.setSenderFunctionName(bilSttnDetailCL.getTitle());
            // 東西ＯＰＣ識別ＣＤ
            opeStatBOWork.setEandwOpcDistingCd(connOpcKbn);
            // 監視装置 ID
            opeStatBOWork.setSotiId(alarmInfo.getSotiId());
            // 呼び出しＩD
            opeStatBOWork.setFunctionCallId(functionCallId);

            try {
                // 設備運転状況項目取得処理を呼び出す
                OpeStatInfoGetUtil.getOpeStatInfo(opeStatBOWork);
            } catch (Exception e) {
                return null;
            }
            return opeStatBOWork;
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
            BilSttnDetailRowGroup rowGroup =
                new BilSttnDetailRowGroup(bilSttnDetailCL, alarmInfo);
            rowGroupList.add(rowGroup);

            // 東西ＯＰＣ識別ＣＤ
            contactListCP.setOpcSbtCd(connOpcKbn);
            // 対応基本ＩＤ   （未設定）
            // ブロック支店ＣＤ
            contactListCP.setSitenCd(bilInfo.getSitenCd());
            // 県域支店ＣＤ
            contactListCP.setEigyoCd(bilInfo.getEigyoCd());
            // サービスセンタＣＤ
            contactListCP.setScCd(bilInfo.getScCd());
            // ビルＩＤ
            contactListCP.setBillId(bilInfo.getBillId());
            // 警報ＩＤ
            contactListCP.setKeihoId(alarmInfo.getGenId());
            // 起動元画面ＩＤ
            contactListCP.setGamenId(BilSttnDetailCL.FUNCTION_ID);
            // 添付ファイル数（未設定）
            try {
                // PC画面出力用帳票出力イメージXML
                contactListCP.setPcImageXml(bilSttnDetailCL.getXml(bilInfo, rowGroupList));
                // i-mode出力用帳票出力イメージXML
                contactListCP.setImImageXml(XMLCreator
                        .createiModeXML(new XMLCreatorParameters(bilInfo, alarmInfo)));
            } catch (Exception e) {
                // システム異常ログを出力
                writeErrorLog(MESSAGE_LOG_ID_EXCEPTION, e);

                // ビル状況詳細画面の画面終了フラグを未終了に設定
                bilSttnDetailCL.setFrameEndFlag(false);

                // ダイアログ出力
                // CWK2-0087 FC2 修正行
                //createAndShowDialog(MESSAGE_LOG_ID_EXCEPTION, null);
                createAndShowDialog(MESSAGE_ID_EXCEPTION, null);
            }
            // PC画面出力用XSLTファイル名
            contactListCP.setPcXsltFileNm(XslFileNameConstants.PC_XSL_MONITOR_07);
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

            // 東西ＯＰＣ識別ＣＤ
            eventHistorySrchCP.setWeOpcFlg(connOpcKbn);
            // 画面フラグ    （未設定）
            // 対応基本ＩＤ   （未設定）
            // ブロック支店ＣＤ
            eventHistorySrchCP.setSitenCd(bilInfo.getSitenCd());
            // 県域支店ＣＤ
            eventHistorySrchCP.setEigyoCd(bilInfo.getEigyoCd());
            // サービスセンタＣＤ
            eventHistorySrchCP.setScCd(bilInfo.getScCd());
            // ビルＩＤ
            eventHistorySrchCP.setBillId(bilInfo.getBillId());

            return eventHistorySrchCP;
        }
    }

    /**
     * <p>[概 要] データモデルアダプタを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/09/06 CWK2-0050 PT3 対応により削除。</p>
     * @return データモデルアダプタ
     */
//    TableDataAdapter createTableDataListener() {
//        return new TableDataAdapter(menu);
//    }
}

/**
 * <p>[概 要] データモデルアダプタです。</p>
 * <p>[詳 細] ビル状況詳細画面「テーブル」のデータモデルが変更された時にポップアップメニューが表示されていた場合
 *            そのポップアップメニューを非表示にします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/06 CWK2-0050 PT3 対応により削除。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 辻本 雅章
 * @author 2006/09/06 西村 正英 CWK2-0050 PT3 バグ修正
 */
//class TableDataAdapter implements JCTableDataListener {
//
//    /**
//     * 履歴情報格納変数です。
//     */
//    private static final String rcsid = "$Id: BilSttnDetailMouseAdapter.java,v 1.4 2017/06/06 04:27:14 soya.suzuki Exp $";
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
//        this.menu = newMenu;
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
 * $Log: BilSttnDetailMouseAdapter.java,v $
 * Revision 1.4  2017/06/06 04:27:14  soya.suzuki
 * III-V1-5-10 変更 CDレビュー反映（1.インポート削除箇所に削除コメントを記載）
 *
 */
