package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlistfilter;

//IV-V1-2-1 追加行
import javax.swing.JButton;
//IV-V1-2-3 追加開始
import java.awt.Cursor;
import java.awt.Point;
//IV-V1-2-3 追加終了
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowEvent;
import java.awt.event.WindowFocusListener;
// CWK2-0047 PT3 追加行
import java.sql.Timestamp;
import java.util.ArrayList;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// v4-3-2追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFilterPopupMenu;
//IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
//IV-V1-2-1 変更終了
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
//IV-V1-2-3 追加行
import jp.co.ntt_f.ops.client.common.constants.SpecialtyInfoReqKindCdConstants;
import jp.co.ntt_f.ops.client.common.gui.menu.AlarmMaskCP;
import jp.co.ntt_f.ops.client.common.gui.menu.AlarmMaskFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.BilInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.BilInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.CADInfoDispCP;
import jp.co.ntt_f.ops.client.common.gui.menu.CADInfoDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.ComknowRgltInfoCP;
// IV-V1-2-3 削除行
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
// IV-V1-2-3 追加行
import jp.co.ntt_f.ops.client.common.gui.menu.ISupportInfoSearchCondSetupFilterMenuTarget;
// v4-3-2追加開始
import jp.co.ntt_f.ops.client.common.gui.menu.ITrblSupportCP;
import jp.co.ntt_f.ops.client.common.gui.menu.ITrblSupportFilterMenuTarget;
// v4-3-2追加終了
import jp.co.ntt_f.ops.client.common.gui.menu.IWorkPlanListDispCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IWorkPlanListDispFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.MapSysCP;
import jp.co.ntt_f.ops.client.common.gui.menu.MapSysFilterPopupMenuItemCreator;
// IV-V1-2-3 追加行
import jp.co.ntt_f.ops.client.common.gui.menu.SupportInfoSearchCondSetupFilterPopupMenuItemCreator;
// v4-3-2追加開始
import jp.co.ntt_f.ops.client.common.gui.menu.TrblSupportCP;
import jp.co.ntt_f.ops.client.common.gui.menu.TrblSupportFilterPopupMenuItemCreator;
// v4-3-2追加終了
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
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonOpcInfoMap;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.FunctionNumCheck;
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
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListPrinter;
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
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.IContactListFilterMenuTarget;
// CWK2-0292 PT2 追加行
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCL;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCP;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.IEventHistoryFilterMenuTarget;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportEntryCP;
// CWK2-0209 PT2 追加開始
import jp.co.ntt_f.ops.client.support.support.supportbasic.seblexbizmonitortarget.SeBlExbizMonitorTarget1CL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.seblexbizmonitortarget.SeBlExbizMonitorTarget2CL;
// CWK2-0209 PT2 追加終了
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
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//v2_2-22 追加行
import jp.co.ntt_f.ops.common.constants.ShindanStateFlgConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
// CWK2-0209 PT2 削除行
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
 * <p>[概 要] 故障発生状況一覧（フィルタ）「テーブル」マウスアダプタです。</p>
 * <p>[詳 細] 故障発生状況一覧（フィルタ）画面の「テーブル」にマウスで右クリックされたときに
 *            ポップアップメニューを表示させます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/04/13 CWK2-0152 SI4 対応。<br>
 *            2006/07/06 CWK2-0209 PT2 対応。<br>
 *            2006/07/07 CWK2-0292 PT2 対応。<br>
 *            2006/08/10 CWK2-0047 PT3 対応。<br>
 *            2006/08/24 CWK2-0087 FC2 対応。<br>
 *            2006/09/07 CWK2-0050 PT3 対応。<br>
 *            2006/12/22 v2_2-04,22 変更。<br>
 *            2007/02/02 v2_2-05 変更。<br>
 *            2009/08/19 v4-3-2 追加。<br>
 *            2012/03/29 II-V1-4 変更。<br>
 *            2012/03/29 II-V1-5-7 変更。<br>
 *            2017/05/26 III-V1-5-10 変更。<br>
 *            2017/12/06 III-V1-5-11 変更。<br>
 *            2026/04/13 IV-V1-2-1 変更。
 *            2026/04/20 IV-V1-2-3 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 武藤 達彦
 * @author 2006/04/13 橋本 浩一 CWK2-0152 SI4 バグ修正
 * @author 2006/07/06 原口 雅則 CWK2-0209 PT2 バグ修正
 * @author 2006/07/07 原口 雅則 CWK2-0292 PT2 バグ修正
 * @autholr 2006/08/10 原口 雅則 CWK2-0047 PT3 バグ修正
 * @author 2006/08/24 鈴木 加奈 CWK2-0087 FC2 メッセージ変更
 * @author 2006/09/07 西村 正英 CWK2-0050 PT3 バグ修正
 * @author 2006/12/22 李 可 v2_2-04,22 変更
 * @author 2007/02/02 李 可 v2_2-05 変更
 * @author 2009/08/19 阿部 雄太 v4-3-2 追加
 * @author 2012/03/29 尹 喜眞 II-V1-4 変更
 * @author 2012/06/18 林 範そく II-V1-5-7 変更
 * @author 2017/05/26 鈴木 蒼也 III-V1-5-10 変更
 * @author 2017/12/06 陳 ろ III-V1-5-11 変更
 * @author 2026/04/13 曹 卓卿 IV-V1-2-1 変更
 * @author 2026/04/20 曹 卓卿 IV-V1-2-3 変更
 */
final class TrblGenSttnListFilterMouseAdapter extends MouseAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TrblGenSttnListFilterMouseAdapter.java,v 1.4 2017/06/06 04:44:34 soya.suzuki Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(TrblGenSttnListFilterMouseAdapter.class);

    /**
     * システム異常の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    // CWK2-0087 FC2 追加開始
    /**
     * ログ用のシステム異常の場合のメッセージIDです。
     */
    private static final String MESSAGE_ID_EXCEPTION_LOG = "LZ00104";
    // CWK2-0087 FC2 追加終了

    /**
     * ＵＲＬ起動処理で失敗した場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_URL_ERROR = "CZ00113";

    // v4-3-2追加開始
    /**
     * ＵＲＬ起動処理で失敗した場合の警告ログのメッセージＩＤです。
     */
    private static final String MESSAGE_ID_URL_WARN_LOG = "LZ00124";
    // v4-3-2追加終了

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

    // IV-V1-2-3 追加開始
    /**
     * ビル指定を表します。
     */
    static final int BILL_REQCD = 1;

    /**
     * 監視装置指定を表します。
     */
    static final int EQUIP_REQCD = 2;

    /**
     * 警報指定を表します。
     */
    static final int KEIHO_REQCD = 3;
    // IV-V1-2-3 追加終了

    /**
     * 故障発生状況一覧（フィルタ）画面です。
     */
    private TrblGenSttnListFilterCL trblGenSttnListFilterCL = null;

    /**
     * コンテキストメニューです。
     */
    private BaseFilterPopupMenu menu = null;

    /**
     * ダイアログです。
     */
    MonitoringDialog monitoringDialog;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTrblGenSttnListFilterCL 故障発生状況一覧（フィルタ）画面
     */
    TrblGenSttnListFilterMouseAdapter(TrblGenSttnListFilterCL newTrblGenSttnListFilterCL) {

        this.trblGenSttnListFilterCL = newTrblGenSttnListFilterCL;
        menu = createFilterPopupMenu(trblGenSttnListFilterCL);
        newTrblGenSttnListFilterCL.addWindowFocusListener(new WindowFocusAdapter(menu));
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
                if(cpRow == -1) {
                    return;
                }
                // IV-V1-2-1 追加終了
                // CWK2-0050 PT3 修正開始
//                if (JCTableEnum.NOTFOUND == cpRow
//                        || JCTableEnum.NOTFOUND == cpColumn) {
//
//                        return;
//                }
                // IV-V1-2-1 削除開始
                //if (JCTableEnum.NOTFOUND == cpRow || JCTableEnum.NOTFOUND == cpColumn) {
                //    if (menu != null && menu.isShowing()) {
                //        menu.setVisible(false);
                //    }
                //    return;
                //}
                // CWK2-0050 PT3 修正終了
                // IV-V1-2-1 削除終了
                // テーブルからデータソースを取得
                // IV-V1-2-1 変更開始
                //BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getDataSource();
                BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getBaseTableDataModel();
                // マウスで右クリックされたテーブル行のインスタンスを取得
                //IBaseTableRow tableRowGroup = tableDataModel.getTableRow(cpRow);
                IBaseTableRow tableRowGroup = tableDataModel.getTableRowView(cpRow);
                // IV-V1-2-1 変更終了
                // 行が所属する行グループを取得
                IBaseTableRowGroup group = tableRowGroup.getTableRowGroup();

                if (group != null && group instanceof TrblGenSttnListFilterRowGroup) {

                    TrblGenSttnListFilterRowGroup rowGroup = (TrblGenSttnListFilterRowGroup) group;
                    // 対象オブジェクトを作成
                    TrblGenSttnListFilterMenuTarget target = new TrblGenSttnListFilterMenuTarget(
                            (TrblGenSttnListFilterAlarmInfo) rowGroup.getAlarmInfo());
                    // コンテキストメニューを表示
                    menu.show(target, table, event.getX(), event.getY());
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

                    if ((group1 != null) && (group1 instanceof TrblGenSttnListFilterRowGroup)) {
                        table.setSelectionFilter(group1);
                    }
                
                }
            
                // カーソルが変更されていなければ処理しない
                if (table.getCursor().getType() != Cursor.HAND_CURSOR) {
                    return;
                }
                // IV-V1-2-1 追加終了

                // IV-V1-2-3 追加開始
                // テーブルからデータソースを取得
                BaseTableDataModel tableDataModel = (BaseTableDataModel)table.getBaseTableDataModel();
                // マウスでクリックされたテーブル行のインスタンスを取得
                IBaseTableRow tableRowGroup = tableDataModel.getTableRowView(cpRow);
                // 行が所属する行グループを取得
                IBaseTableRowGroup group = tableRowGroup.getTableRowGroup();

                if ((group != null) && (group instanceof TrblGenSttnListFilterRowGroup)) {

                    // 端末共通情報を取得
                    ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

                    TrblGenSttnListFilterRowGroup rowGroup = (TrblGenSttnListFilterRowGroup) group;

                    if ((cpColumn == TrblGenSttnListFilterRowGroup.CELL_BILL_TOKUI)
                        && !clientCommonInfo.isCustomerUser()) {
                        // 特異情報管理機能を呼び出す
                        tokuiInfoActionPerformed((TrblGenSttnListFilterAlarmInfo) rowGroup.getAlarmInfo(), BILL_REQCD);
                    }

                    //装置特異情報
                    if ((cpColumn == TrblGenSttnListFilterRowGroup.CELL_EQUIP_TOKUI)
                            && !clientCommonInfo.isCustomerUser()) {
                        // 特異情報管理機能を呼び出す
                        tokuiInfoActionPerformed((TrblGenSttnListFilterAlarmInfo) rowGroup.getAlarmInfo(), EQUIP_REQCD);
                    } 
                    //警報特異情報
                    if ((cpColumn == TrblGenSttnListFilterRowGroup.CELL_ALARM_TOKUI)
                            && !clientCommonInfo.isCustomerUser()) {
                        // 特異情報管理機能を呼び出す
                        tokuiInfoActionPerformed((TrblGenSttnListFilterAlarmInfo) rowGroup.getAlarmInfo(), KEIHO_REQCD);
                    }
                }
            }
        // IV-V1-2-3 追加終了
        // CWK2-0050 PT3 追加開始
        } else {
            if (menu != null && menu.isShowing()) {
                menu.setVisible(false);
            }
        // CWK2-0050 PT3 追加終了
        }
    }

    // IV-V1-2-3 追加開始
    /**
     * <p>[概 要] 特異情報管理機能の呼び出し処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] IV-V1-2-3 新規。</p>
     * @param alarmInfo 警報情報
     * @param type 呼び出し種別
     */
    public void tokuiInfoActionPerformed(TrblGenSttnListFilterAlarmInfo alarmInfo, int type) {
        // 要求種別
        String reqKind = null;
        // ビル指定
        if (type == Integer.parseInt(SpecialtyInfoReqKindCdConstants.BILL_REQCD)) {
            reqKind = SpecialtyInfoReqKindCdConstants.BILL_REQCD;
        // 監視装置指定
        } else if (type == Integer.parseInt(SpecialtyInfoReqKindCdConstants.EQUIP_REQCD)) {
            reqKind = SpecialtyInfoReqKindCdConstants.EQUIP_REQCD;
        // 警報指定
        } else if (type == Integer.parseInt(SpecialtyInfoReqKindCdConstants.KEIHO_REQCD)) {
            reqKind = SpecialtyInfoReqKindCdConstants.KEIHO_REQCD;
        }
        //東西ＯＰＣ識別ＣＤ
        String opcCd = null;
        int opcDistingCd = CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd());
        if (opcDistingCd != NullValueConstants.INT_NULL) {
            opcCd = String.valueOf(opcDistingCd);
        }
        //表示対象キー
        String dispTargetKey = null;
        long diTargetKey = 1L;
        if(reqKind == SpecialtyInfoReqKindCdConstants.BILL_REQCD) {
            dispTargetKey = alarmInfo.getBillId();
        } else if (reqKind == SpecialtyInfoReqKindCdConstants.EQUIP_REQCD) {
            dispTargetKey = alarmInfo.getSotiId();
        } else if (reqKind == SpecialtyInfoReqKindCdConstants.KEIHO_REQCD) {
            diTargetKey = alarmInfo.getGenId();
            dispTargetKey = Long.toString(diTargetKey);
        }
        // 特異情報管理機能の呼び出し処理
        SpecialtyInfoDispUtil.specialtyInfoDisp(reqKind, opcCd, dispTargetKey);
    }
    // IV-V1-2-3 追加終了

    /**
     * <p>[概 要] フィルタポップアップメニューを作成します。</p>
     * <p>[詳 細] 下記のアイテム表示をサポートします。
     * <ul>
     * <li>「定間隔計測」→ビル</li>
     * <li>「定間隔計測」→設備</li>
     * <li>「定間隔計測」→蓄電池(ビル)</li>
     * <li>「定間隔計測」→ＥＮＧ(ビル)</li>
     * <li>「運転状態」</li>
     * <li>「診断情報」</li>
     * <li>「ビル状況詳細」</li>
     * <li>「地図情報」</li>
     * <li>「収容情報詳細」</li>
     * <li>「停電情報」</li>
     * <li>「ＥＮＧ情報」</li>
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

        // 「ビル状況詳細」
        filterPopupMenu.addFilterPopupMenuItemCreator(new BilSttnDetailFilterPopupMenuItemCreator());

        // 「地図情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new MapSysFilterPopupMenuItemCreator());

        // 「収容情報詳細」
        filterPopupMenu.addFilterPopupMenuItemCreator(new AccomInfoDetailFilterPopupMenuItemCreator());

        // 「停電情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new PowerfailInfoDispFilterPopupMenuItemCreator());

        // 「ＥＮＧ情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new EngManageInfoDispFilterPopupMenuItemCreator());

        // 「マクロ警報情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new MacroAlarmCondDispFilterPopupMenuItemCreator());

        // 「多発警報一覧」
        filterPopupMenu.addFilterPopupMenuItemCreator(new ManyAlarmMaskListFilterPopupMenuItemCreator());

        // 「対応状況」
        // CWK2-0209 PT2 修正開始
        //filterPopupMenu.addFilterPopupMenuItemCreator(new SupportSituationFilterPopupMenuItemCreator());
        // CWK2-0047 PT3 修正開始
        //filterPopupMenu.addFilterPopupMenuItemCreator(new SupportSituationFilterPopupMenuItemCreator(frame));
        filterPopupMenu.addFilterPopupMenuItemCreator(new SupportSituationOnChkFilterPopupMenuItemCreator(frame));
        // CWK2-0047 PT3 修正終了
        // CWK2-0209 PT2 修正終了

        // IV-V1-2-1 削除行
        // 「連絡・配信」
        // CWK2-0292 PT2 修正開始
        //filterPopupMenu.addFilterPopupMenuItemCreator(new ContactListFilterPopupMenuItemCreator());
        //filterPopupMenu.addFilterPopupMenuItemCreator(new ContactListFilterPopupMenuItemCreator(frame));
        // CWK2-0292 PT2 修正終了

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

        // IV-V1-2-1 削除行
        // 「周知連絡」
        //filterPopupMenu.addFilterPopupMenuItemCreator(new ComknowRgltInfoFilterPopupMenuItemCreator());

        // 「定時計測」
        filterPopupMenu.addFilterPopupMenuItemCreator(new FixtimeMeasDispFuncFilterPopupMenuItemCreator());

        // 「Ｐ－ＣＡＤ」
        filterPopupMenu.addFilterPopupMenuItemCreator(new CADInfoDispFilterPopupMenuItemCreator());

        // v4-3-2追加開始
        // 「故障対応サポート」
        filterPopupMenu.addFilterPopupMenuItemCreator(new TrblSupportFilterPopupMenuItemCreator());
        // v4-3-2追加終了

        // IV-V1-2-3 追加行
        // 「対応情報検索」
        filterPopupMenu.addFilterPopupMenuItemCreator(new SupportInfoSearchCondSetupFilterPopupMenuItemCreator());

        return filterPopupMenu;
    }

    /**
     * <p>[概 要] マウスがクリックされた対象です。</p>
     * <p>[詳 細] マウスクリックされた故障発生状況一覧（フィルタ）画面「テーブル」の行が対象となります。
     * 「テーブル」の行をラップしています。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2017/12/06 III-V1-5-11 変更。
     *            2026/04/13 IV-V1-2-1 変更対応。
     *            2026/04/20 IV-V1-2-3 変更対応。</p>
     * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.4 $</p>
     * @author 武藤 達彦
     * @author 2017/12/06 陳 ろ III-V1-5-11 変更
     * @author 2026/04/13 曹 卓卿 IV-V1-2-1 変更
     * @author 2026/04/20 曹 卓卿 IV-V1-2-3 変更
     */
    private final class TrblGenSttnListFilterMenuTarget implements
        IRegIntMeasDispFilterMenuTarget,
        IOpeStatInfoFilterMenuTarget,
        ICheckInfoFilterMenuTarget,
        IBilSttnDetailFilterMenuTarget,
        IAccomInfoDetailFilterMenuTarget,
        IPowerfailInfoDispFilterMenuTarget,
        IEngManageInfoDispFilterMenuTarget,
        IMacroAlarmCondDispFilterMenuTarget,
        IManyAlarmMaskListFilterMenuTarget,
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
        // v4-3-2追加行
        ITrblSupportFilterMenuTarget,
        IExternalSystemUrlCallBack,
        // IV-V1-2-3 追加行
        // 対応情報検索
        ISupportInfoSearchCondSetupFilterMenuTarget {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: TrblGenSttnListFilterMouseAdapter.java,v 1.4 2017/06/06 04:44:34 soya.suzuki Exp $";

        /**
         * マウスクリックされた故障発生状況一覧（フィルタ）画面「テーブル」の行です。
         */
        private TrblGenSttnListFilterAlarmInfo alarmInfo;

        /**
         * 設備運転状況項目クラスです。
         */
        OpeStatBO opeStatBO = null;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newAlarmInfo マウスクリックされた故障発生状況一覧（フィルタ）画面「テーブル」の行
         */
        private TrblGenSttnListFilterMenuTarget(TrblGenSttnListFilterAlarmInfo newAlarmInfo) {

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
            // 監視装置ＩＤ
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
            return alarmInfo.getEngFlag() == EngineFlgConstants.EXIST
                    || alarmInfo.getEngFlag() == EngineFlgConstants.EXIST_COMMON;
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
         * <p>[概 要] メニューアイテム「診断情報」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「診断情報」の表示可能フラグ
         */
        public boolean canVisibleCheckInfo() {

            //v2_2-22 修正開始
            // 診断グループ識別が null の場合、または
            // 診断情報採取状態フラグが未設定の場合は表示しない
            //// 診断グループ識別が null の場合は表示しない
            //if (alarmInfo.getShindanG() == null) {
            if (alarmInfo.getGenShindanG() == null
                    || (alarmInfo.getGenShindanG() != null && alarmInfo.getShindanStateFlag() == ShindanStateFlgConstants.DURING)) {
            //v2_2-22 修正終了
                return false;
            } else {
                switch(alarmInfo.getShindanStateFlag()){
                    case ShindanStateFlgConstants.DURING :
                    case NullValueConstants.INT_NULL :
                        return false;
                    case ShindanStateFlgConstants.FINISHED :
                    case ShindanStateFlgConstants.OTHER :
                        return true;
                }
            }

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            // お客様端末の場合
            if (clientCommonInfo.isCustomerUser()) {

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

            // 東西ＯＰＣ識別ＣＤを設定
            checkInfoDispCP.setOpssbtCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // ブロック支店ＣＤを設定
            checkInfoDispCP.setSitenCd(alarmInfo.getSitenCd());
            // ブロック支店名称を設定
            checkInfoDispCP.setSitenNm(alarmInfo.getSitenNm());
            // 県域支店ＣＤを設定
            checkInfoDispCP.setEigyoCd(alarmInfo.getEigyoCd());
            // 県域支店名称を設定
            checkInfoDispCP.setEigyoNm(alarmInfo.getEigyoNm());
            // サービスセンタＣＤを設定
            checkInfoDispCP.setScCd(alarmInfo.getScCd());
            // サービスセンタ名称を設定
            checkInfoDispCP.setScNm(alarmInfo.getScNm());
            // 資産管理会社ＣＤを設定
            checkInfoDispCP.setSisnkaiCd(alarmInfo.getKSisnkaiCd());
            // 資産管理会社名称を設定
            checkInfoDispCP.setSisnkaiNm(alarmInfo.getKSisnkaiNm());
            // ビルＩＤを設定
            checkInfoDispCP.setBillId(alarmInfo.getBillId());
            // ビル名称を設定
            checkInfoDispCP.setBillNm(alarmInfo.getBillNm());
            // ビル読み仮名を設定
            checkInfoDispCP.setBillKnm(alarmInfo.getBillKnm());
            // ビルランクＣＤを設定
            checkInfoDispCP.setBlrankCd(alarmInfo.getBlrankCd());
            // ビルランクを設定
            checkInfoDispCP.setBlrankNm(alarmInfo.getBillRk());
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
            checkInfoDispCP.setShindanG(alarmInfo.getGenShindanG());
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
         * <p>[概 要] メニューアイテム「ビル状況詳細」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「ビル状況詳細」の表示可能フラグ
         */
        public boolean canVisibleBilID() {

            // 監視画面管理でビル状況詳細が登録されている場合は、二重でビル状況詳細を表示しない。
            //v2_2-04 変更行
            //return !MonitoringScreenManager.getInstance().isValid(BilSttnDetailCL.FUNCTION_ID);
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

            // お客様端末の場合
            if (clientCommonInfo.isCustomerUser()) {
                return false;
            }
            // 監視系端末の場合（上記以外）
            // II-V1-5-7 変更開始
            //// 端末共通情報の地図情報表示システムフラグが true の場合表示可能
            //return clientCommonInfo.isMapSystemFlag();
            return true;
            // II-V1-5-7 変更終了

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

            // 収容情報詳細メニュー押下処理のパラメータを作成
            AccomInfoDetailCP accomInfoDetailCP = new AccomInfoDetailCP();
            // 東西ＯＰＣ識別ＣＤ
            accomInfoDetailCP.seteandwOpcDistingCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // ブロック支店ＣＤ
            accomInfoDetailCP.setblockBranchCd(alarmInfo.getSitenCd());
            // 県域支店ＣＤ
            accomInfoDetailCP.setkenikiBranchCd(alarmInfo.getEigyoCd());
            // サービスセンタＣＤ
            accomInfoDetailCP.setscCd(alarmInfo.getScCd());
            // ビルＩＤ
            accomInfoDetailCP.setbilId(alarmInfo.getBillId());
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

        //    // 端末共通情報を取得
        //    ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

        //    // お客様端末の場合
        //    if (clientCommonInfo.isCustomerUser()) {
        //        return false;
        //    }

        //    // 警報キャッシュの発生中警報情報にある停電(Ｍ系)、停電(Ｂ系)が1以上の場合
        //    return (alarmInfo.getPowerFailM() > 0 || alarmInfo.getPowerFailB() > 0);
        //}
        /**
         * <p>[概 要] メニューアイテム「受電形態情報表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] v2_2-05 追加。<p>
         * @return 「受電形態情報表示」の表示可能フラグ true:表示可能/false:表示不可
         */
        public boolean canVisibleA040100() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            // お客様端末の場合
            if (clientCommonInfo.isCustomerUser()) {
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
            // 停電情報表示画面受取パラメータを作成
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
                return false;
            }

            // エンジン有無が有ないしは有(共有)の場合、「ＥＮＧ管理情報表示」は表示可能
            return alarmInfo.getEngFlag() == EngineFlgConstants.EXIST
                    || alarmInfo.getEngFlag() == EngineFlgConstants.EXIST_COMMON;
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
                return false;
            }

            // 対象設備にマクロ警報が発生中の場合
            return alarmInfo.getKeihoSibtCd() == KeihoSibtCdConstants.MACRO;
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
            // お客様端末の場合（ユーザ区分コードが 21 ）
            // 監視系端末の場合（上記以外）
            // ともにtrueを返す
            return true;
        }

        /**
         * <p>[概 要] 多発警報マスク一覧表示画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 多発警報マスク一覧表示画面受取パラメータ
         */
        public IManyAlarmMaskListCP getManyAlarmMaskListReqCP() {

            // 多発警報マスク一覧表示画面受取パラメータを作成
            ManyAlarmMaskListCP manyAlarmMaskListCP = new ManyAlarmMaskListCP();

            // 東西ＯＰＣ識別ＣＤ
            manyAlarmMaskListCP.setA060100eandwOpcDistingCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // ブロック支店ＣＤ
            manyAlarmMaskListCP.setA060100blockBranchCd(alarmInfo.getSitenCd());
            // 県域支店ＣＤ
            manyAlarmMaskListCP.setA060100kenikiBranchCd(alarmInfo.getEigyoCd());
            // サービスセンタＣＤ
            manyAlarmMaskListCP.setA060100scCd(alarmInfo.getScCd());
            // ビルＩＤ
            manyAlarmMaskListCP.setA060100bilId(alarmInfo.getBillId());

            return manyAlarmMaskListCP;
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

            // CWK2-0209 PT2 修正開始
            //// お客様端末の場合
            //if (clientCommonInfo.isCustomerUser()) {
            //    return false;
            //}
            //
            //// 最新対応中フラグが「対応前」の場合
            //return alarmInfo.getNewestTaiocyuFlg() == TaiocyuFlgConstants.FLG_BEFORE;

            return !clientCommonInfo.isCustomerUser()
            && !SeBlExbizMonitorTarget1CL.isExistInstance()
            && !SeBlExbizMonitorTarget2CL.isExistInstance();
            // CWK2-0209 PT2 修正終了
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
            supportEntryBO.setSitenCd(alarmInfo.getSitenCd());
            // 県域支店ＣＤ
            supportEntryBO.setEigyoCd(alarmInfo.getEigyoCd());
            // サービスセンタＣＤ
            supportEntryBO.setScCd(alarmInfo.getScCd());
            // ビルＩＤ
            supportEntryBO.setBillId(alarmInfo.getBillId());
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
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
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

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            return !clientCommonInfo.isCustomerUser();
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
            supportCP.setSitenCd(alarmInfo.getSitenCd());
            // ブロック支店名称
            supportCP.setSitenNm(alarmInfo.getSitenNm());
            // 県域支店CD
            supportCP.setEigyoCd(alarmInfo.getEigyoCd());
            // 県域支店名称
            supportCP.setEigyoNm(alarmInfo.getEigyoNm());
            // サービスセンタCD
            supportCP.setScCd(alarmInfo.getScCd());
            // サービスセンタ名称
            supportCP.setScNm(alarmInfo.getScNm());
            // ビルID
            supportCP.setBillId(alarmInfo.getBillId());
            // ビル名称
            supportCP.setBillTaNm(alarmInfo.getBillNm());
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
            supportCP.setOpcSbtCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // CWK2-0152 SI4 追加開始
            // 警報ID
            // 発生系なので発生警報IDを設定する
            supportCP.setKeihoId(alarmInfo.getGenId());
            // CWK2-0152 SI4 追加終了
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
            if (MHH.isDebug()) {
                MHH.debug("「連絡・配信」→「お客様連絡」→「ビル」画面間パラメータ：" + contactListCP);
            }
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

            // 監視装置ＩＤ
            contactListCP.setSotiId(alarmInfo.getSotiId());

            if (MHH.isDebug()) {
                MHH.debug("「連絡・配信」→「お客様連絡」→「設備」画面間パラメータ：" + contactListCP);
            }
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

            if (MHH.isDebug()) {
                MHH.debug("「連絡・配信」→「Ｆ／ＦＥ連絡」画面間パラメータ：" + contactListCP);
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

            if (MHH.isDebug()) {
                MHH.debug("「連絡・配信」→「電力会社連絡」画面間パラメータ：" + contactListCP);
            }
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

            // 監視装置ＩＤ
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

            // CWK2-0292 PT2 修正開始
            //return !clientCommonInfo.isCustomerUser();
            return !clientCommonInfo.isCustomerUser() && !EventHistorySrchCL.isExistInstance();
            // CWK2-0292 PT2 修正終了
        }

        /**
         * <p>[概 要] イベント履歴検索条件設定機能受取パラメータ「ビル」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return イベント履歴検索条件設定機能受取パラメータ「ビル」
         */
        public EventHistorySrchCP getEventHistorySrchCpOfBill() {

            // CWK2-0292 PT2 削除開始
            //// 故障発生状況一覧（フィルタ）画面の画面終了フラグを未終了に設定
            //trblGenSttnListFilterCL.setFrameEndFlag(false);
            // CWK2-0292 PT2 削除終了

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

            // CWK2-0292 PT2 修正開始
            //return !clientCommonInfo.isCustomerUser();
            return !clientCommonInfo.isCustomerUser() && !EventHistorySrchCL.isExistInstance();
            // CWK2-0292 PT2 修正終了
        }

        /**
         * <p>[概 要] イベント履歴検索条件設定機能受取パラメータ「設備」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return イベント履歴検索条件設定機能受取パラメータ「設備」
         */
        public EventHistorySrchCP getEventHistorySrchCpOfEquip() {

            // CWK2-0292 PT2 削除開始
            //// 故障発生状況一覧（フィルタ）画面の画面終了フラグを未終了に設定
            //trblGenSttnListFilterCL.setFrameEndFlag(false);
            // CWK2-0292 PT2 削除終了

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
            // IV-V1-2-1 追加行
            // 東西ＯＰＣ識別ＣＤ
            alarmMaskCP.setOpcsbtCd(
                CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));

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
            // 監視装置ＩＤ
            comknowRgltInfoCP.setSotiId(alarmInfo.getSotiId());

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
            // 表示区分にビルを設定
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
            // ビルＩＤ
            fixtimeMeasDispFuncCP.setBillId(alarmInfo.getBillId());
            // 東西ＯＰＣ識別ＣＤ
            fixtimeMeasDispFuncCP.setOpcsbtCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));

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

            return !clientCommonInfo.isCustomerUser();
        }

        /**
         * <p>[概 要] メニューアイテム「故障対応サポート」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] 2009/08/19 v4-3-2 追加</p>
         * @return 「ビル情報」の表示可能フラグ
         */
        public boolean canVisibleTrblSupport() {

            // 端末共通情報を取得
            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

            // お客様端末以外のの場合に表示する。
            return !clientCommonInfo.isCustomerUser();
        }


        /**
         * <p>[概 要] 保守支援Web・故障対応サポート受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] 2009/08/19 v4-3-2 追加</p>
         * @return 保守支援Web・故障対応サポート受取パラメータ
         */
        public ITrblSupportCP getTrblSupportCP() {

            TrblSupportCP trblSupportCP = new TrblSupportCP();

            // 結果の呼び戻しを設定
            trblSupportCP.setExternalSystemUrlCallBack(this);
            // 監視装置ＩＤ
            trblSupportCP.setSotiId(alarmInfo.getSotiId());
            // 警報ＩＤ
            // IV-V1-2-1 削除行
            //trblSupportCP.setKeihoId(alarmInfo.getGenId());
            // 東西ＯＰＣ識別ＣＤ
            // ブロック支店ＣＤをキーに東西ＯＰＣ識別マップから東西ＯＰＣ識別を取得する。
            trblSupportCP.setOpssbtCd(
                            CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));

            return trblSupportCP;
        }

        /**
         * <p>[概 要] 保守支援WebB・周知・規制情報受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・周知・規制情報受取パラメータ
         */
        public ICADInfoDispCP getCADInfoDispCP() {

            CADInfoDispCP cADInfoDispCP = new CADInfoDispCP();

            cADInfoDispCP.setExternalSystemUrlCallBack(this);

            return cADInfoDispCP;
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

                // 故障発生状況一覧（フィルタ）画面の画面終了フラグを未終了に設定
                trblGenSttnListFilterCL.setFrameEndFlag(false);

                // III-V1-5-11 追加開始
                if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.SERVER_ERROR_CD) {
                    MonitoringDialog dialog = MonitoringDialog.createDialog(
                            trblGenSttnListFilterCL, trblGenSttnListFilterCL.getTitle(),
                            null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR,
                            MESSAGE_ID_CONNECT_EXCEPTION, MESSAGE_PARAM);

                    dialog.showDialog();
                } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.OPC_ERROR_CD) {
                    MonitoringDialog dialog = MonitoringDialog.createDialog(
                            trblGenSttnListFilterCL, trblGenSttnListFilterCL.getTitle(),
                            null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, GET_OPC_ERROR);

                    dialog.showDialog();
                } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.SYS_ERROR_CD) {
                    MonitoringDialog dialog = MonitoringDialog.createDialog(
                            trblGenSttnListFilterCL, trblGenSttnListFilterCL.getTitle(),
                            null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);

                    dialog.showDialog();
                } else {
                // III-V1-5-11 追加終了
                    MonitoringDialog dialog = MonitoringDialog.createDialog(trblGenSttnListFilterCL,
                            trblGenSttnListFilterCL.getTitle(), null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_URL_ERROR,
                        new String[] {String.valueOf(code)});
    
                    dialog.showDialog();
    
                    //  v4-3-2追加開始
                    // ログ出力
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(trblGenSttnListFilterCL.getTitle());
                    logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                    logHelper.setMessageId(MESSAGE_ID_URL_WARN_LOG);
                    logHelper.setMessageValues(new String[] {String.valueOf(code)});
                    logHelper.writeLog();
                    // v4-3-2追加終了
                // III-V1-5-11 追加行
                }
            // v4-3-2変更終了
            //}
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("他システム連携機能（Ｗｅｂ起動処理）からの返却値は正常です。返却値：" + code);
                }
            }
        // v4-3-2変更終了
        }

        /**
         * <p>[概 要] 外部システムを URL 起動処理の例外の通知を受けます。</p>
         * <p>[詳 細] このときにログの出力は行っていません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param e 外部システムを URL 起動処理の例外
         */
        public void callBackExternalSystemUrlException(Exception e) {
            // 入らないはず

            // 故障発生状況一覧（フィルタ）画面の画面終了フラグを未終了に設定
            trblGenSttnListFilterCL.setFrameEndFlag(false);

            MonitoringDialog dialog = MonitoringDialog.createDialog(trblGenSttnListFilterCL,
                    trblGenSttnListFilterCL.getTitle(), null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);
            dialog.showDialog();
            // ログ出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(trblGenSttnListFilterCL.getTitle());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            // CWK2-0087 FC2 修正行
            //logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
            logHelper.setMessageId(MESSAGE_ID_EXCEPTION_LOG);
            // Exception を付与
            logHelper.setException(e);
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
            // ビルＩＤ
            regIntMeasDispCP.setBillId(alarmInfo.getBillId());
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

            // PC画面出力用帳票出力イメージXML取得用
            ArrayList rowGroupList = new ArrayList();
            TrblGenSttnListFilterRowGroup rowGroup =
                new TrblGenSttnListFilterRowGroup(trblGenSttnListFilterCL, alarmInfo);
            rowGroupList.add(rowGroup);

            // 東西ＯＰＣ識別ＣＤ
            contactListCP.setOpcSbtCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // 対応基本ＩＤ   （未設定）
            // ブロック支店ＣＤ
            contactListCP.setSitenCd(alarmInfo.getSitenCd());
            // 県域支店ＣＤ
            contactListCP.setEigyoCd(alarmInfo.getEigyoCd());
            // サービスセンタＣＤ
            contactListCP.setScCd(alarmInfo.getScCd());
            // ビルＩＤ
            contactListCP.setBillId(alarmInfo.getBillId());
            // 警報ＩＤ
            contactListCP.setKeihoId(alarmInfo.getGenId());
            // 起動元画面ＩＤ
            contactListCP.setGamenId(TrblGenSttnListFilterCL.FUNCTION_ID);
            // 添付ファイル数（未設定）
            try {
                // PC画面出力用帳票出力イメージXML
                contactListCP.setPcImageXml(GenSttnListPrinter
                        .getXml(rowGroupList, TrblGenSttnListFilterCL.FUNCTION_ID));
                // i-mode出力用帳票出力イメージXML
                contactListCP.setImImageXml(XMLCreator
                        .createiModeXML(new XMLCreatorParameters(alarmInfo)));
            } catch (Exception e) {
                // システム異常ログを出力
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(TrblGenSttnListFilterCL.FUNCTION_NAME);
                logHelper.setUserId((ClientCommonInfo.getInstance())
                    .getUserId());
                // CWK2-0087 FC2 修正行
                //logHelper.setMessageId("CZ00102");
                logHelper.setMessageId(MESSAGE_ID_EXCEPTION_LOG);
                logHelper.setException(e);
                logHelper.writeLog();

                // 故障発生状況一覧（フィルタ）画面の画面終了フラグを未終了に設定
                trblGenSttnListFilterCL.setFrameEndFlag(false);

                // ダイアログ出力
                if (monitoringDialog == null) {
                    monitoringDialog = MonitoringDialog.createDialog(trblGenSttnListFilterCL,
                            trblGenSttnListFilterCL.getTitle(), null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        // CWK2-0087 FC2 修正行
                        //"CZ00102");
                        MESSAGE_ID_EXCEPTION);
                    monitoringDialog.showDialog();
                }
            }
            // PC画面出力用XSLTファイル名
            contactListCP.setPcXsltFileNm(XslFileNameConstants.PC_XSL_MONITOR_02);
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
            eventHistorySrchCP.setWeOpcFlg(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // 画面フラグ    （未設定）
            // 対応基本ＩＤ   （未設定）
            // ブロック支店ＣＤ
            eventHistorySrchCP.setSitenCd(alarmInfo.getSitenCd());
            // 県域支店ＣＤ
            eventHistorySrchCP.setEigyoCd(alarmInfo.getEigyoCd());
            // サービスセンタＣＤ
            eventHistorySrchCP.setScCd(alarmInfo.getScCd());
            // ビルＩＤ
            eventHistorySrchCP.setBillId(alarmInfo.getBillId());

            return eventHistorySrchCP;
        }

        /**
         * <p>[概 要] 設備運転状況項目クラスを作成し、件数、試験項目名称、処理番号を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param infoCall 呼び出しID :診断情報親装置判定呼出,設備運転状況項目取得情報呼出
         * @return 設備運転状況項目クラス
         */
        private OpeStatBO createOpeStatInfo(String infoCall) {

            OpeStatBO opeStatBOWork = new OpeStatBO();
            // 機能 ID
            opeStatBOWork.setSenderFunctionId(trblGenSttnListFilterCL.getFunctionId());
            // 機能名
            opeStatBOWork.setSenderFunctionName(trblGenSttnListFilterCL.getTitle());
            // 東西ＯＰＣ識別ＣＤ
            opeStatBOWork.setEandwOpcDistingCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // 監視装置 ID
            opeStatBOWork.setSotiId(alarmInfo.getSotiId());
            // 呼び出しID設定
            opeStatBOWork.setFunctionCallId(infoCall);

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
         * <p>[履 歴] IV-V1-2-3 追加。</p>
         * @return 「対応情報検索」の表示可能フラグ
         */
        public boolean canVisibleSupportInfoSearchCondSetupFilter() {
            return true;
        }
        
        /**
         * <p>[概 要] 対応情報検索条件設定の画面間パラメータを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] IV-V1-2-3 追加。</p>
         * @return 対応情報検索条件設定の画面間パラメータを返します
         */
        public SupportInfoSearchCondSetupCP getSupportInfoSearchCondSetupFilterCP() {
          
            SupportInfoSearchCondSetupCP supportFilterCP = new SupportInfoSearchCondSetupCP();
          
            // 東西OPC識別CD
            supportFilterCP.setOpcSbtCd(CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // ブロック支店CD
            supportFilterCP.setSitenCd(alarmInfo.getSitenCd());
            // 県域支店CD
            supportFilterCP.setEigyoCd(alarmInfo.getEigyoCd());
            // サービスセンタCD
            supportFilterCP.setScCd(alarmInfo.getScCd());
            // ビルID
            supportFilterCP.setBillId(alarmInfo.getBillId());
            // 設置フロアCD
            supportFilterCP.setFloorCd(alarmInfo.getFloorCd());
            // 監視装置ID
            supportFilterCP.setSotiId(alarmInfo.getSotiId());
          
            return supportFilterCP;
        }
        // IV-V1-2-3 追加終了

    }

    /**
     * <p>[概 要] データモデルアダプタを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/09/07 CWK2-0050 PT3 対応により削除。</p>
     * @return データモデルアダプタ
     */
//    TableDataAdapter createTableDataListener() {
//        return new TableDataAdapter(menu);
//    }
}

/**
 * <p>[概 要] 画面のフォーカス変更を受け取るアダプタです。</p>
 * <p>[詳 細] 故障発生状況一覧(フィルタ)画面が最前面でなくなった時コンテキストメニューが
 *            表示されていた場合にそのコンテキストメニューを非表示にします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 武藤 達彦
 */
class WindowFocusAdapter implements WindowFocusListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TrblGenSttnListFilterMouseAdapter.java,v 1.4 2017/06/06 04:44:34 soya.suzuki Exp $";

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
 * <p>[詳 細] 故障発生状況一覧（フィルタ）画面の「テーブル」のデータモデルが変更された時に
 *            ポップアップメニューが表示されていた場合、そのポップアップメニューを非表示にします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/07 CWK2-0050 PT3 対応により削除。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 武藤 達彦
 * @author 2006/09/07 西村 正英 CWK2-0050 PT3 バグ修正
 */
//class TableDataAdapter implements JCTableDataListener {
//
//    /**
//     * 履歴情報格納変数です。
//     */
//    private static final String rcsid = "$Id: TrblGenSttnListFilterMouseAdapter.java,v 1.4 2017/06/06 04:44:34 soya.suzuki Exp $";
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
//     * <p>[詳 細] コンテキストメニューが表示されている場合は
//     *            コンテキストメニューを非表示にします。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param tableDataEvent テーブルデータイベント
//     */
//    public void dataChanged(JCTableDataEvent tableDataEvent) {
//
//        // テーブルのデータが変更されたときにポップアップを表示している行と現在表示している行が
//        // 同じとは限らないのでテーブルのデータが変更されたときはポップアップメニューを消去する。
//
//        if (menu != null && menu.isShowing()) {
//            menu.setVisible(false);
//        }
//    }
//}

/*
 * $Log: TrblGenSttnListFilterMouseAdapter.java,v $
 * Revision 1.4  2017/06/06 04:44:34  soya.suzuki
 * III-V1-5-10 変更 CDレビュー反映（1.インポート削除箇所に削除コメントを記載）
 *
 */
