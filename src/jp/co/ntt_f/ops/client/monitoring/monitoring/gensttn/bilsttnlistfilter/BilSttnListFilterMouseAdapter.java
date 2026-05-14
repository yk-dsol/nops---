package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttnlistfilter;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowEvent;
import java.awt.event.WindowFocusListener;
// IV-V1-2-1 追加開始
import java.awt.Cursor;
import java.awt.Point;
import javax.swing.JButton;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
// II-V1-5-7 追加開始
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// II-V1-5-7 追加終了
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
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.common.constants.SpecialtyInfoReqKindCdConstants;
import jp.co.ntt_f.ops.client.common.gui.menu.AlarmMaskCP;
import jp.co.ntt_f.ops.client.common.gui.menu.AlarmMaskFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.BilInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.BilInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.CADInfoDispCP;
import jp.co.ntt_f.ops.client.common.gui.menu.CADInfoDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.ComknowRgltInfoCP;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.common.gui.menu.ComknowRgltInfoFilterPopupMenuItemCreator;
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
import jp.co.ntt_f.ops.client.common.gui.menu.IExternalSystemUrlCallBack;
import jp.co.ntt_f.ops.client.common.gui.menu.IFixtimeMeasDispFuncCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IFixtimeMeasDispFuncFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.IMapSysCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IMapSysFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.ISupportInfoSearchCondSetupFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.SupportInfoSearchCondSetupFilterPopupMenuItemCreator;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.common.gui.menu.IWorkPlanListDispCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IWorkPlanListDispFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.MapSysCP;
import jp.co.ntt_f.ops.client.common.gui.menu.MapSysFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.WorkPlanListDispCP;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.common.util.misc.SpecialtyInfoDispUtil;
// III-V1-5-10 削除行
//import jp.co.ntt_f.ops.client.common.gui.menu.WorkPlanListDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.util.misc.SsoBrowserLauncher;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonOpcInfoMap;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.FunctionNumCheck;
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
import jp.co.ntt_f.ops.client.monitoring.monitoring.manyalarmmasklist.manyalarmmasklist.IManyAlarmMaskListCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.manyalarmmasklist.manyalarmmasklist.IManyAlarmMaskListFilterMenuTarget;
import jp.co.ntt_f.ops.client.monitoring.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailinfodisp.powerfailinfodisp.IPowerfailInfoDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailinfodisp.powerfailinfodisp.IPowerfailInfoDispFilterMenuTarget;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailinfodisp.powerfailinfodisp.PowerfailInfoDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailinfodisp.powerfailinfodisp.PowerfailInfoDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.IRegIntMeasDispCP;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.IRegIntMeasDispFilterMenuTarget;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispCP;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCP;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.IContactListFilterMenuTarget;
// CWK2-0301 PT2 追加行
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCL;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCP;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.IEventHistoryFilterMenuTarget;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup.SupportInfoSearchCondSetupCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.common.IContactListCP;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// CWK2-0029 PT2 削除開始
//import jp.co.ntt_f.ops.client.support.support.supportcontact.custcontactlistofbill.CustContactListOfBillCP;
//import jp.co.ntt_f.ops.client.support.support.supportcontact.epccontactlist.EPCContactListInitCP;
//import jp.co.ntt_f.ops.client.support.support.supportcontact.nttffecontactlist.NTTFFEContactListCP;
// CWK2-0029 PT2 削除終了
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.XslFileNameConstants;
// III-V1-5-11 追加行
import jp.co.ntt_f.ops.message.cs.common.SsoBrowserGetOpcSbtCdReplyMsgBO;
// II-V1-5-7 追加行
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttf.sso.common.SSOConst;
//IV-V1-2-1 削除行
//import com.klg.jclass.table.JCCellPosition;
// CWK2-0050 PT3 削除行
//import com.klg.jclass.table.JCTableDataEvent;
// CWK2-0050 PT3 削除行
//import com.klg.jclass.table.JCTableDataListener;

/**
 * <p>[概 要] ビル状況一覧「テーブル」マウスアダプタです。</p>
 * <p>[詳 細] ビル状況一覧画面の「テーブル」にマウスで右クリックされたときに
 *            ポップアップメニューを表示させます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/05/26 CWK2-0029 PT2 対応。<br>
 *            2006/05/26 CWK2-0061 PT2 対応。<br>
 *            2006/07/07 CWK2-0301 PT2 対応。<br>
 *            2006/08/23 CWK2-0087 FC2 対応。<br>
 *            2006/09/07 CWK2-0050 PT3 対応。<br>
 *            2006/12/21 v2_2-04 変更。<br>
 *            2007/01/25 v2_2-05 変更<br>
 *            2012/03/29 II-V1-4 変更<br>
 *            2012/06/18 II-V1-5-7 変更<br>
 *            2017/05/26 III-V1-5-10 変更<br>
 *            2017/12/06 III-V1-5-11 変更<br>
 *            2026/02/09 IV-V1-2-1 変更<br>
 *            2026/02/09 IV-V1-2-3 変更</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 服部 真一
 * @author 2006/05/26 梶村 健太 CWK2-0029 PT2 バグ修正
 * @author 2006/05/26 梶村 健太 CWK2-0061 PT2 バグ修正
 * @author 2006/07/07 原口 雅則 CWK2-0301 PT2 バグ修正
 * @author 2006/08/23 鈴木 加奈 CWK2-0087 FC2 メッセージ変更
 * @author 2006/09/07 西村 正英 CWK2-0050 PT3 バグ修正
 * @author 2006/12/21 鄭林琳 v2_2-04 変更
 * @author 2007/01/25 李 可 v2_2-05 変更
 * @author 2012/03/29 水野 陽一 II-V1-4 変更
 * @author 2012/06/18 林 範そく II-V1-5-7 変更
 * @author 2017/05/26 鈴木 蒼也 III-V1-5-10 変更
 * @author 2017/12/06 陳 ろ III-V1-5-11 変更
 * @author 2026/02/09 金 スヒョン IV-V1-2-1 変更
 * @author 2026/02/09 金 スヒョン IV-V1-2-3 変更
 */
final class BilSttnListFilterMouseAdapter extends MouseAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnListFilterMouseAdapter.java,v 1.4 2017/06/06 04:31:25 soya.suzuki Exp $";

    // II-V1-5-7 追加開始
    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(BilSttnListFilterMouseAdapter.class);
    // II-V1-5-7 追加終了

    /**
     * システム異常の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    // CWK2-0087 FC2 追加開始
    /**
     * ログ用のシステムエラーの際に使用するメッセージ ID です。
     */
    private static final String MESSAGE_ID_EXCEPTION_LOG = "LZ00104";
    // CWK2-0087 FC2 追加終了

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
     * 行列の境界値です。
     */
    private static final int ROW_COLUMN_ERROR = -999;

    /**
     * ビル状況一覧表示画面です。
     */
    private BilSttnListFilterCL bilSttnListFilterCL = null;

    /**
     * コンテキストメニューです。
     */
    private BaseFilterPopupMenu menu = null;

    /**
     * 行のインデックスです。
     */
    private int rowIndexNum = 0;

    /**
     * ダイアログです。
     */
    private MonitoringDialog dialog;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilSttnListFilterCL ビル状況一覧表示画面
     */
    public BilSttnListFilterMouseAdapter(BilSttnListFilterCL newBilSttnListFilterCL) {
        this.bilSttnListFilterCL = newBilSttnListFilterCL;
        this.menu = createFilterPopupMenu(bilSttnListFilterCL);
        this.bilSttnListFilterCL.addWindowFocusListener(new WindowFocusAdapter(menu));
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
                // IV-V1-2-1 変更開始
                //JCCellPosition cp = table.XYToCell(event.getX(), event.getY());
                //int cpRow = cp.row;
                //int cpColumn = cp.column;
                //if (ROW_COLUMN_ERROR == cpRow || cpColumn == ROW_COLUMN_ERROR) {
                //    // CWK2-0050 PT3 追加開始
                //    if (menu != null && menu.isShowing()) {
                //        menu.setVisible(false);
                //    }
                //    // CWK2-0050 PT3 追加終了
                //    return;
                //}
                
                Point pt = event.getPoint();
                int cpRow = table.rowAtPoint(pt);
                
                if(cpRow == -1) {
                    return;
                }

                // テーブルからデータソースを取得
                //BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getDataSource();
                BaseTableDataModel tableDataModel = table.getBaseTableDataModel();
                // マウスで右クリックされたテーブル行のインスタンスを取得
                //IBaseTableRow tableRow = tableDataModel.getTableRow(cpRow);
                IBaseTableRow tableRow = tableDataModel.getTableRowView(cpRow);
                // IV-V1-2-1 変更終了
                // 行が所属する行グループを取得
                IBaseTableRowGroup group = tableRow.getTableRowGroup();
                //行のインデックスに書き込み
                rowIndexNum = table.getRowIndex(group);

                // ヘッダ行の場合
                if (rowIndexNum < 0) {

                    // ヘッダではメニューを出さない
                    return;
                }
                if (group != null && group instanceof BilSttnListFilterRowGroup) {

                    BilSttnListFilterRowGroup rowGroup = (BilSttnListFilterRowGroup) group;
                    // 対象オブジェクトを作成
                    BilSttnListFilterMenuTarget target
                        = new BilSttnListFilterMenuTarget(rowGroup.getAlarmInfo());
                    // コンテキストメニューを表示
                    menu.show(target, table, event.getX(), event.getY());
                }
            }
            // IV-V1-2-3 追加開始
            // マウスで左クリックされたとき
        } else if(event.getButton() == MouseEvent.BUTTON1) {
            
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
                // マウスクリックを通知する処理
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

                  if ((group1 != null) && (group1 instanceof BilSttnListFilterRowGroup)) {
                      table.setSelection(group1);
                  }
                }
                // カーソルが変更されていなければ処理しない
                if (table.getCursor().getType() != Cursor.HAND_CURSOR) {
                    return;
                }

                // テーブルからデータソースを取得
                BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getBaseTableDataModel();
                // マウスでクリックされたテーブル行のインスタンスを取得
                IBaseTableRow tableRowGroup = tableDataModel.getTableRowView(cpRow);
                // 行が所属する行グループを取得
                IBaseTableRowGroup group = tableRowGroup.getTableRowGroup();

                if ((group != null) && (group instanceof BilSttnListFilterRowGroup)) {

                    // 端末共通情報を取得
                    ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

                    BilSttnListFilterRowGroup rowGroup = (BilSttnListFilterRowGroup) group;

                    //ビル特異情報
                    if ((cpColumn == BilSttnListFilterRowGroup.BLINM_COL_TOKUI)
                            && !clientCommonInfo.isCustomerUser()) {
                        // 特異情報管理機能を呼び出す
                        tokuiInfoActionPerformed(rowGroup.getAlarmInfo(), BilSttnListFilterRowGroup.BLINM_COL_TOKUI);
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
    public void tokuiInfoActionPerformed(BilSttnListFilterAlarmInfo alarmInfo, int type) {
        // 要求種別
        String reqKind = SpecialtyInfoReqKindCdConstants.BILL_REQCD;
        //東西ＯＰＣ識別ＣＤ
        String opcCd = null;
        int opcDistingCd = CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd());
        if (opcDistingCd != NullValueConstants.INT_NULL) {
            opcCd = String.valueOf(opcDistingCd);
        }
        //表示対象キー
        String dispTargetKey = null;
        if(reqKind == SpecialtyInfoReqKindCdConstants.BILL_REQCD) {
            dispTargetKey = alarmInfo.getBillId();
        }
        // 特異情報管理機能の呼び出し処理
        SpecialtyInfoDispUtil.specialtyInfoDisp(reqKind, opcCd, dispTargetKey);
    }
    // IV-V1-2-3 追加終了

    /**
     * <p>[概 要] フィルタポップアップメニューを作成します。</p>
     * <p>[詳 細] 下記のアイテム表示をサポートします。
     * <ul>
     * <li>「定間隔計測」→「ビル」</li>
     * <li>「定間隔計測」→「蓄電池（ビル）」</li>
     * <li>「定間隔計測」→「ENG(ビル）」</li>
     * <li>「ビル状況詳細」</li>
     * <li>「地図情報」</li>
     * <li>「停電情報」</li>
     * <li>「ＥＮＧ情報」</li>
     * <li>「多発警報一覧」</li>
     * <li>「連絡・配信」→「お客様連絡」→「ビル」</li>
     * <li>「連絡・配信」→「Ｆ／ＦＥ連絡」</li>
     * <li>「連絡・配信」→「電力会社連絡」</li>
     * <li>「連絡・配信」→「調達先」</li>
     * <li>「連絡・配信」→「ビル」</li>
     * <li>「連絡・配信」→「その他」</li>
     * <li>「イベント履歴」→「ビル」</li>
     * <li>「ビル情報」</li>
     * <li>「警報マスク一覧」</li>
     * <li>「周知連絡」→「ビル」</li>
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

        // 「ビル状況詳細」
        filterPopupMenu.addFilterPopupMenuItemCreator(new BilSttnDetailFilterPopupMenuItemCreator());

        // 「地図情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new MapSysFilterPopupMenuItemCreator());

        // 「停電情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new PowerfailInfoDispFilterPopupMenuItemCreator());

        //「ＥＮＧ情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new EngManageInfoDispFilterPopupMenuItemCreator());

        // 「多発警報一覧」
        filterPopupMenu.addFilterPopupMenuItemCreator(new ManyAlarmMaskListFilterPopupMenuItemCreator());

        // IV-V1-2-3 削除開始
        // 「連絡・配信」
        // CWK2-0301 PT2 修正開始
        //filterPopupMenu.addFilterPopupMenuItemCreator(new ContactListFilterPopupMenuItemCreator());
        //filterPopupMenu.addFilterPopupMenuItemCreator(new ContactListFilterPopupMenuItemCreator(frame));
        // CWK2-0301 PT2 修正終了
        // IV-V1-2-3 削除終了

        // 「イベント履歴」
        filterPopupMenu.addFilterPopupMenuItemCreator(new EventHistorySrchFilterPopupMenuItemCreator(frame));

        // 「ビル情報」
        filterPopupMenu.addFilterPopupMenuItemCreator(new BilInfoFilterPopupMenuItemCreator());

        // 「作業計画」
        // III-V1-5-10 削除行
        //filterPopupMenu.addFilterPopupMenuItemCreator(new WorkPlanListDispFilterPopupMenuItemCreator());

        // 「警報マスク一覧」
        filterPopupMenu.addFilterPopupMenuItemCreator(new AlarmMaskFilterPopupMenuItemCreator());

        // IV-V1-2-3 削除開始
        // 「周知連絡」
        //filterPopupMenu.addFilterPopupMenuItemCreator(new ComknowRgltInfoFilterPopupMenuItemCreator());
        // IV-V1-2-3 削除終了

        // 「定時計測」
        filterPopupMenu.addFilterPopupMenuItemCreator(new FixtimeMeasDispFuncFilterPopupMenuItemCreator());

        // 「Ｐ－ＣＡＤ」
        filterPopupMenu.addFilterPopupMenuItemCreator(new CADInfoDispFilterPopupMenuItemCreator());
        
        // IV-V1-2-3 追加行
        // 「対応情報検索」
        filterPopupMenu.addFilterPopupMenuItemCreator(new SupportInfoSearchCondSetupFilterPopupMenuItemCreator());
        return filterPopupMenu;

    }

    /**
     * <p>[概 要] マウスがクリックされた対象です。</p>
     * <p>[詳 細] マウスクリックされたビル状況一覧表示画面「テーブル」の行が対象となります。
     *            「テーブル」の行をラップしています。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2017/12/06 III-V1-5-11 変更。
     *              2026/02/09 IV-V1-2-3 変更。</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.4 $</p>
     * @author 服部 真一
     * @author 2017/12/06 陳 ろ III-V1-5-11 変更
     * @author 2026/02/09 金 スヒョン IV-V1-2-3 変更
     */
    private final class BilSttnListFilterMenuTarget implements

            // 定間隔計測
            IRegIntMeasDispFilterMenuTarget,
            // ビル状況詳細
            IBilSttnDetailFilterMenuTarget,
            // 地図情報
            IMapSysFilterMenuTarget,
            // 停電情報
            IPowerfailInfoDispFilterMenuTarget,
            // ＥＮＧ情報
            IEngManageInfoDispFilterMenuTarget,
            // 多発警報一覧
            IManyAlarmMaskListFilterMenuTarget,
            // 連絡・配信
            IContactListFilterMenuTarget,
            // イベント履歴(ビル）
            IEventHistoryFilterMenuTarget,
            // ビル情報
            IBilInfoFilterMenuTarget,
            // 作業計画
            IWorkPlanListDispFilterMenuTarget,
            // 警報マスク一覧
            IAlarmMaskFilterMenuTarget,
            // 周知連絡
            IComknowRgltInfoFilterMenuTarget,
            // 定時計測
            IFixtimeMeasDispFuncFilterMenuTarget,
            // Ｐ－ＣＡＤ
            ICADInfoDispFilterMenuTarget,
            // IV-V1-2-3 追加行
            // 対応情報検索
            ISupportInfoSearchCondSetupFilterMenuTarget,
            IExternalSystemUrlCallBack {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BilSttnListFilterMouseAdapter.java,v 1.4 2017/06/06 04:31:25 soya.suzuki Exp $";

        /**
         * マウスクリックされたビル状況一覧表示画面「テーブル」の行です。
         */
        private BilSttnListFilterAlarmInfo alarmInfo;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newAlarmInfo マウスクリックされたビル状況一覧表示画面「テーブル」の行
         */
        private BilSttnListFilterMenuTarget(BilSttnListFilterAlarmInfo newAlarmInfo) {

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

            // 定間隔計測表示画面受取パラメータを生成し返す
            return createRegIntMeasDispCP(IRegIntMeasDispCP.TYPE_BILL);
        }

        /**
         * <p>[概 要] メニューアイテム「定間隔計測」のサブメニュー「設備」の表示可能フラグを返します。</p>
         * <p>[詳 細] ビル状況一覧画面では、「設備」は、表示しません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「設備」の表示可能フラグ
         */
        public boolean canVisibleRegIntMeasDispEquip() {

            return false;
        }

        /**
         * <p>[概 要] 定間隔計測表示画面受取パラメータ「設備」を返します。</p>
         * <p>[詳 細] ビル状況一覧画面では、「設備」は、表示しません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 定間隔計測表示画面受取パラメータ「設備」
         */
        public IRegIntMeasDispCP getCheckInfoDispCPEquip() {

            return null;
        }

        /**
         * <p>[概 要] メニューアイテム「定間隔計測」のサブメニュー「蓄電池（ビル）」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「蓄電池（ビル）」の表示可能フラグ
         */
        public boolean canVisibleRegIntMeasDispStrgbat() {

            // 蓄電池台数が0台より上の場合
            if (alarmInfo.getBatCnt() > 0) {

                return isVisibleRegIntMeasDisp();
            }
            return false;
        }

        /**
         * <p>[概 要] 定間隔計測表示画面受取パラメータ「蓄電池（ビル）」を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 定間隔計測表示画面受取パラメータ「蓄電池（ビル）」
         */
        public IRegIntMeasDispCP getCheckInfoDispCPStrgbat() {

            // 定間隔計測表示画面受取パラメータを生成し返す
            return createRegIntMeasDispCP(IRegIntMeasDispCP.TYPE_BAT);
        }

        /**
         * <p>[概 要] メニューアイテム「定間隔計測」のサブメニュー「ＥＮＧ（ビル）」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「ＥＮＧ（ビル）」の表示可能フラグ
         */
        public boolean canVisibleRegIntMeasDispEng() {

            // ENG台数が0台より上の場合
            if (alarmInfo.getEngCnt() > 0) {

                return isVisibleRegIntMeasDisp();
            }
            return false;
        }

        /**
         * <p>[概 要] 定間隔計測表示画面受取パラメータ「ＥＮＧ（ビル）」を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 定間隔計測表示画面受取パラメータ「ＥＮＧ（ビル）」
         */
        public IRegIntMeasDispCP getCheckInfoDispCPEng() {

            // 定間隔計測表示画面受取パラメータを生成し返す
            return createRegIntMeasDispCP(IRegIntMeasDispCP.TYPE_ENG);
        }

        /**
         * <p>[概 要] 定間隔計測表示画面受取パラメータを生成します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param dispDiv 表示区分
         * @return 定間隔計測表示画面受取パラメータ
         */
        private RegIntMeasDispCP createRegIntMeasDispCP(int dispDiv) {

            RegIntMeasDispCP cp = new RegIntMeasDispCP();

            // 表示区分
            cp.setType(dispDiv);
            // 東西ＯＰＣ識別ＣＤ
            cp.setOpssbtCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // ビルID
            cp.setBillId(alarmInfo.getBillId());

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
            if (ClientCommonInfo.getInstance().isCustomerUser()) {

                // 定間隔計測機能の使用可否を返却
                return FunctionNumCheck.getInstance().isRegularIntervalsCheck();
            }

            return true;
        }

        /**
         * <p>[概 要] メニューアイテム「ビル状況詳細」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「ビル状況詳細」の表示可能フラグ
         */
        public boolean canVisibleBilID() {

            // 監視画面管理でビル状況詳細が登録されている場合は、二重でビル状況詳細を表示しない。
            //v2_2-04変更行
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

            BilSttnDetailCP cp = new BilSttnDetailCP();

            // 東西ＯＰＣ識別ＣＤ
            cp.seteandwOpcDistingCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // エリア
            cp.setblockBranchCd(alarmInfo.getSitenCd());
            // 県域
            cp.setkenikiBranchCd(alarmInfo.getEigyoCd());
            // サービスセンタ
            cp.setscCd(alarmInfo.getScCd());
            // ビルID
            cp.setbilId(alarmInfo.getBillId());

            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「地図情報」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「地図情報」の表示可能フラグ
         */
        public boolean canVisibleMapInfo() {

            // お客様端末の場合
            if (ClientCommonInfo.getInstance().isCustomerUser()) {

                // メニューアイテム「地図情報」は表示不可
                return false;
            }
            // II-V1-5-7 変更開始
            //// 監視系端末の場合（上記以外）
            //// 端末共通情報の地図情報表示システムフラグが true の場合表示可能
            //return ClientCommonInfo.getInstance().isMapSystemFlag();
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
            MapSysCP cp = new MapSysCP();

            // II-V1-5-7 追加行
            cp.setExternalSystemUrlCallBack(this);

            // IV-V1-2-1 削除行
            //// ビルID
            //cp.setBillId(alarmInfo.getBillId());

            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「停電情報表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] v2_2-05 削除。<p>
         * @return 「停電情報表示」の表示可能フラグ true:表示可能/false:表示不可
         */
        //public boolean canVisibleA040100() {

        //    // お客様端末の場合
        //    if (ClientCommonInfo.getInstance().isCustomerUser()) {

        //        // メニューアイテム「停電情報表示」は表示不可
        //        return false;
        //    }

        //    // 監視系端末の場合（上記以外）
        //    // 停電(M系)件数が0件以上
        //    // または停電(B系)件数が0件以上の場合
        //    return (alarmInfo.getPowerFailMnCnt() > 0 || alarmInfo.getPowerFailBCnt() > 0);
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

            // 停電情報表示画面受取パラメータ
            PowerfailInfoDispCP cp = new PowerfailInfoDispCP();

            // 東西OPC識別CD
            cp.seteandwOpcDistingCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // エリア
            cp.setblockBranchCd(alarmInfo.getSitenCd());
            // 県域
            cp.setkenikiBranchCd(alarmInfo.getEigyoCd());
            // サービスセンタ
            cp.setscCd(alarmInfo.getScCd());
            // ビルID
            cp.setbilId(alarmInfo.getBillId());

            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「ＥＮＧ管理情報表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「ＥＮＧ管理情報」の表示可能フラグ true:表示可能/false:表示不可
         */
        public boolean canVisibleA030100() {

            // お客様端末の場合
            if (ClientCommonInfo.getInstance().isCustomerUser()) {

                // メニューアイテム「ＥＮＧ管理情報表示」は表示不可
                return false;
            }

            // 監視系端末の場合（上記以外）
            // ENG台数が0台より上の場合
            return alarmInfo.getEngCnt() > 0;
        }

        /**
         * <p>[概 要] ＥＮＧ管理情報表示画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return ＥＮＧ管理情報表示画面受取パラメータ
         */
        public IEngManageInfoDispCP getEngManageInfoDispReqCP() {

            // ＥＮＧ管理情報表示画面受取パラメータ設定
            EngManageInfoDispCP cp = new EngManageInfoDispCP();

            // 東西OPC識別CD
            cp.setA030100eandwOpcDistingCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // エリア
            cp.setblockBranchCd(alarmInfo.getSitenCd());
            // 県域
            cp.setkenikiBranchCd(alarmInfo.getEigyoCd());
            // サービスセンタ
            cp.setscCd(alarmInfo.getScCd());
            // ビルID
            cp.setA030100bilId(alarmInfo.getBillId());

            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「多発警報一覧表示」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「多発警報一覧表示」の表示可能フラグ
         */
        public boolean canVisibleA060100() {

            return !ClientCommonInfo.getInstance().isCustomerUser();
        }

        /**
         * <p>[概 要] 多発警報一覧表示画面受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 多発警報一覧表示画面受取パラメータ
         */
        public IManyAlarmMaskListCP getManyAlarmMaskListReqCP() {

            ManyAlarmMaskListCP cp = new ManyAlarmMaskListCP();

            // 東西OPC識別CD
            cp.setA060100eandwOpcDistingCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // エリア
            cp.setA060100blockBranchCd(alarmInfo.getSitenCd());
            // 県域
            cp.setA060100kenikiBranchCd(alarmInfo.getEigyoCd());
            // サービスセンタ
            cp.setA060100scCd(alarmInfo.getScCd());
            // ビルID
            cp.setA060100bilId(alarmInfo.getBillId());

            return cp;
        }

        /**
         * <p>[概 要] 「連絡・配信」のお客様連絡（ビル）の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public boolean canVisibleCustomerBill() {

            return !ClientCommonInfo.getInstance().isCustomerUser();
        }

        /**
         * <p>[概 要] 「連絡・配信」のお客様連絡（ビル）の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public Object getCustomerBillCP() {

            // CWK2-0029 PT2 修正開始
            //CustContactListOfBillCP cp = new CustContactListOfBillCP();
            //
            //// パラメータ設定
            //cp = (CustContactListOfBillCP) createContactListCP(cp);

            ContactListCP cp = new ContactListCP();
            // パラメータ設定
            cp = (ContactListCP) createContactListCP(cp);
            // 連絡先区分 お客様
            cp.setRenrakuKbn(RenrakuKbnCdConstants.CUSTOMER);
            // CWK2-0029 PT2 修正終了

            return cp;
        }

        /**
         * <p>[概 要] 「連絡・配信」のお客様連絡（設備）の表示可能フラグを返します。</p>
         * <p>[詳 細] ビル状況一覧は、お客様連絡（設備）を、表示しません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public boolean canVisibleCustomerEquip() {

            return false;
        }

        /**
         * <p>[概 要] 「連絡・配信」のお客様連絡（設備）の表示可能フラグを返します。</p>
         * <p>[詳 細] ビル状況一覧は、お客様連絡（設備）を、表示しないため、取得できません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public Object getCustomerEquipCP() {

            return null;
        }

        /**
         * <p>[概 要] 「連絡・配信」のF/FE連絡（ビル）の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public boolean canVisibleNttFFe() {

            return !ClientCommonInfo.getInstance().isCustomerUser();
        }

        /**
         * <p>[概 要] 「連絡・配信」のF/FE連絡（ビル）の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public Object getNttFFeCP() {

            // CWK2-0029 PT2 修正開始
            //NTTFFEContactListCP cp = new NTTFFEContactListCP();
            //
            //// パラメータ設定
            //cp = (NTTFFEContactListCP) createContactListCP(cp);

            ContactListCP cp = new ContactListCP();
            // パラメータ設定
            cp = (ContactListCP) createContactListCP(cp);
            // 連絡先区分 ＮＴＴ－Ｆ／ＦＥ組織
            cp.setRenrakuKbn(RenrakuKbnCdConstants.NTTFFE_ORGANIZATION);
            // CWK2-0029 PT2 修正終了

            return cp;
        }

        /**
         * <p>[概 要] 「連絡・配信」の電力会社連絡（ビル）の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public boolean canVisibleEpc() {

            return !ClientCommonInfo.getInstance().isCustomerUser();
        }

        /**
         * <p>[概 要] 「連絡・配信」の電力会社連絡（ビル）の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public Object getEpcCP() {

            // CWK2-0029 PT2 修正開始
            //EPCContactListInitCP cp = new EPCContactListInitCP();
            //
            //// パラメータ設定
            //cp = (EPCContactListInitCP) createContactListCP(cp);

            ContactListCP cp = new ContactListCP();
            // パラメータ設定
            cp = (ContactListCP) createContactListCP(cp);
            // 連絡先区分 電力会社
            cp.setRenrakuKbn(RenrakuKbnCdConstants.EPC);
            // CWK2-0029 PT2 修正終了

            return cp;
        }

        /**
         * <p>[概 要] 「連絡・配信」のメーカ連絡（設備）の表示可能フラグを返します。</p>
         * <p>[詳 細] ビル状況一覧は、メーカ連絡（設備）を、表示しません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public boolean canVisibleMaker() {

            return false;
        }

        /**
         * <p>[概 要] 「連絡・配信」のメーカ連絡（設備）の表示可能フラグを返します。</p>
         * <p>[詳 細] ビル状況一覧は、メーカ連絡（設備）を、表示しないため取得しません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
       public Object getMakerCP() {

            return null;
        }

        /**
         * <p>[概 要] 「連絡・配信」の調達先（ビル）の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public boolean canVisibleSupplier() {

            return !ClientCommonInfo.getInstance().isCustomerUser();
        }

        /**
         * <p>[概 要] 「連絡・配信」の調達先（ビル）の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public ContactListCP getSupplierCP() {

            ContactListCP cp = new ContactListCP();

            // パラメータ設定
            cp = (ContactListCP) createContactListCP(cp);
            // 連絡先区分 調達先
            cp.setRenrakuKbn(RenrakuKbnCdConstants.SUPPLIER);

            return cp;
        }

        /**
         * <p>[概 要] 「連絡・配信」のビル（ビル）の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
         public boolean canVisibleBill() {

             return !ClientCommonInfo.getInstance().isCustomerUser();
        }

         /**
          * <p>[概 要] 「連絡・配信」のビル（ビル）の表示可能フラグを返します。</p>
          * <p>[詳 細] 特にありません。</p>
          * <p>[備 考] 特にありません。</p>
          * @return 表示 可／不可フラグ
          */
        public ContactListCP getBillCP() {

            ContactListCP cp = new ContactListCP();

            // パラメータ設定
            cp = (ContactListCP) createContactListCP(cp);
            // 連絡先区分 調達先
            cp.setRenrakuKbn(RenrakuKbnCdConstants.BILL);

            return cp;
        }

        /**
         * <p>[概 要] 「連絡・配信」のその他（ビル）の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public boolean canVisibleOther() {

            return !ClientCommonInfo.getInstance().isCustomerUser();
        }

        /**
         * <p>[概 要] 「連絡・配信」のパラメータ「その他（ビル）」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「連絡・配信」のパラメータ「その他（ビル）」
         */
        public ContactListCP getOtherCP() {

            ContactListCP cp = new ContactListCP();

            // パラメータ設定
            cp = (ContactListCP) createContactListCP(cp);
            // 連絡先区分 調達先
            cp.setRenrakuKbn(RenrakuKbnCdConstants.OTHER);

            return cp;
        }

        /**
         * <p>[概 要] 連絡先一覧画面引渡しパラメータを作成し、ビル情報までを設定した
         *            パラメータを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param cp 連絡先一覧画面引渡しパラメータ
         * @return 連絡先一覧画面引渡しパラメータ
         */
        private IContactListCP createContactListCP(IContactListCP cp) {

            // 東西ＯＰＣ識別ＣＤ
            cp.setOpcSbtCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // ブロック支店CD
            cp.setSitenCd(alarmInfo.getSitenCd());
            // 県域CD
            cp.setEigyoCd(alarmInfo.getEigyoCd());
            // サービスセンタCD
            cp.setScCd(alarmInfo.getScCd());
            // ビルID
            cp.setBillId(alarmInfo.getBillId());
            // 起動元画面ID
            cp.setGamenId(BilSttnListFilterCL.FUNCTION_ID);
            try {

                // PC画面出力用帳票出力イメージXML
                cp.setPcImageXml(this.getXml(alarmInfo));
            } catch (Exception e) {

                // システム異常ログを出力
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(bilSttnListFilterCL.getTitle());
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                // CWK2-0087 FC2 修正行
                //logHelper.setMessageId("CZ00102");
                logHelper.setMessageId(MESSAGE_ID_EXCEPTION_LOG);
                logHelper.setException(e);
                logHelper.writeLog();

                // ダイアログ出力
                if (dialog == null) {

                    // ビル状況一覧画面の画面終了フラグを未終了に設定
                    bilSttnListFilterCL.setFrameEndFlag(false);

                    dialog = MonitoringDialog.createDialog(bilSttnListFilterCL,
                                                           bilSttnListFilterCL.getTitle(),
                                                           null,
                                                           DialogConstants.BUTTON_KIND_OK,
                                                           DialogConstants.MESSAGE_KIND_ERROR,
                                                           // CWK2-0087 FC2 修正行
                                                           //"CZ00102");
                                                           MESSAGE_ID_EXCEPTION);
                    dialog.showDialog();
                }
            }
            // PC画面出力用XLTファイル名
            cp.setPcXsltFileNm(XslFileNameConstants.PC_XSL_MONITOR_06);

            return cp;
        }

        /**
         * <p>[概 要] 「イベント履歴」のビルの表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public boolean canVisibleEventHistorySrchClOfBill() {

            // CWK2-0301 PT2 修正開始
            //return !ClientCommonInfo.getInstance().isCustomerUser();
            return !ClientCommonInfo.getInstance().isCustomerUser() && !EventHistorySrchCL.isExistInstance();
            // CWK2-0301 PT2 修正終了
        }

        /**
         * <p>[概 要] 「イベント履歴」のパラメータ「ビル」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「イベント履歴」のパラメータ「ビル」
         */
        public EventHistorySrchCP getEventHistorySrchCpOfBill() {

            // CWK2-0301 PT2 削除開始
            //// ビル状況一覧画面の画面終了フラグを未終了に設定
            //bilSttnListFilterCL.setFrameEndFlag(false);
            // CWK2-0301 PT2 削除終了

            EventHistorySrchCP cp = new EventHistorySrchCP();

            // 東西ＯＰＣ識別ＣＤ
            cp.setWeOpcFlg(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // ブロック支店CD
            cp.setSitenCd(alarmInfo.getSitenCd());
            // 県域CD
            cp.setEigyoCd(alarmInfo.getEigyoCd());
            // サービスセンタCD
            cp.setScCd(alarmInfo.getScCd());
            // ビルID
            cp.setBillId(alarmInfo.getBillId());
            // 資産管理会社CD未設定
            // CWK2-0061 PT2 削除開始
            //cp.setSisnkaiCd(alarmInfo.getKSisnkaiCd());
            // CWK2-0061 PT2 削除終了

            return cp;
        }

        /**
         * <p>[概 要] 「イベント履歴」の設備の表示可能フラグを返します。</p>
         * <p>[詳 細] ビル状況一覧は、イベント履歴・設備を、表示しません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示 可／不可フラグ
         */
        public boolean canVisibleEventHistorySrchClOfEquip() {

            return false;
        }

        /**
         * <p>[概 要] 「イベント履歴」のパラメータ「設備」を取得します。</p>
         * <p>[詳 細] ビル状況一覧は、イベント履歴・設備を、表示しないため、取得できません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「イベント履歴」のパラメータ「設備」
         */
        public EventHistorySrchCP getEventHistorySrchCpOfEquip() {

            return null;
        }

        /**
         * <p>[概 要] メニューアイテム「ビル情報」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「ビル情報」の表示可能フラグ
         */
        public boolean canVisibleBilInfo() {

            return !ClientCommonInfo.getInstance().isCustomerUser();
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
            // 県域
            cp.setEigyoCd(alarmInfo.getEigyoCd());
            // ビルID
            cp.setBillId(alarmInfo.getBillId());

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

                // ビル状況一覧画面の画面終了フラグを未終了に設定
                bilSttnListFilterCL.setFrameEndFlag(false);

                // III-V1-5-11 追加開始
                if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.SERVER_ERROR_CD) {
                    dialog = MonitoringDialog.createDialog(
                            bilSttnListFilterCL, bilSttnListFilterCL.getTitle(),
                            null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR,
                            MESSAGE_ID_CONNECT_EXCEPTION, MESSAGE_PARAM);

                    dialog.showDialog();
                } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.OPC_ERROR_CD) {
                    dialog = MonitoringDialog.createDialog(
                            bilSttnListFilterCL, bilSttnListFilterCL.getTitle(),
                            null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, GET_OPC_ERROR);

                    dialog.showDialog();
                } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.SYS_ERROR_CD) {
                    dialog = MonitoringDialog.createDialog(
                            bilSttnListFilterCL, bilSttnListFilterCL.getTitle(),
                            null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);

                    dialog.showDialog();
                } else {
                // III-V1-5-11 追加終了
                    dialog = MonitoringDialog.createDialog(bilSttnListFilterCL,
                                                           bilSttnListFilterCL.getTitle(),
                                                           null,
                                                           DialogConstants.BUTTON_KIND_OK,
                                                           DialogConstants.MESSAGE_KIND_ERROR,
                                                           MESSAGE_ID_URL_ERROR,
                                                           new String[]{String.valueOf(code)});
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

            // ビル状況一覧画面の画面終了フラグを未終了に設定
            bilSttnListFilterCL.setFrameEndFlag(false);

            dialog = MonitoringDialog.createDialog(bilSttnListFilterCL,
                                                   bilSttnListFilterCL.getTitle(),
                                                   null,
                                                   DialogConstants.BUTTON_KIND_OK,
                                                   DialogConstants.MESSAGE_KIND_ERROR,
                                                   MESSAGE_ID_EXCEPTION);
            dialog.showDialog();

            // ログ出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(bilSttnListFilterCL.getTitle());
            logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
            // CWK2-0087 FC2 修正行
            //logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
            logHelper.setMessageId(MESSAGE_ID_EXCEPTION_LOG);
            logHelper.setException(e);
            logHelper.writeLog();
        }

        /**
         * <p>[概 要] メニューアイテム「作業計画」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「作業計画」の表示可能フラグ
         */
        public boolean canVisibleWorkPlanListDisp() {

            return !ClientCommonInfo.getInstance().isCustomerUser();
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
            // 日付（YYYYMMDD）
            cp.setYmd(WorkPlanListDispCP.toYMD(System.currentTimeMillis()));
            // ビルID
            cp.setBillId(alarmInfo.getBillId());

            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「警報マスク一覧」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「警報マスク一覧」の表示可能フラグ
         */
        public boolean canVisibleAlarmMask() {

            return !ClientCommonInfo.getInstance().isCustomerUser();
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
            // 県域
            cp.setEigyoCd(alarmInfo.getEigyoCd());
            // ビルID
            cp.setBillId(alarmInfo.getBillId());
            // IV-V1-2-1 追加行
            // 東西ＯＰＣ識別ＣＤ
            cp.setOpcsbtCd(CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));

            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「周知連絡」のサブメニュー「ビル」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「ビル」の表示可能フラグ
         */
        public boolean canVisibleComknowRgltInfoBil() {

            return !ClientCommonInfo.getInstance().isCustomerUser();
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
            // 県域
            cp.setEigyoCd(alarmInfo.getEigyoCd());
            // ビルID
            cp.setBillId(alarmInfo.getBillId());

            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「周知連絡」のサブメニュー「設備」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「設備」の表示可能フラグ
         */
        public boolean canVisibleComknowRgltInfoEquip() {

            return false;
        }

        /**
         * <p>[概 要] 保守支援WebB・周知・規制情報受取パラメータ「設備」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・周知・規制情報受取パラメータ「設備」
         */
        public IComknowRgltInfoCP getComknowRgltInfoCPEquip() {

            return null;
        }

        /**
         * <p>[概 要] メニューアイテム「定時計測」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「定時計測」の表示可能フラグ
         */
        public boolean canVisibleFixtimeMeasDispFunc() {

            return !ClientCommonInfo.getInstance().isCustomerUser();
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
            // 東西ＯＰＣ識別ＣＤ
            cp.setOpcsbtCd(
                    CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // ビルID
            cp.setBillId(alarmInfo.getBillId());

            return cp;
        }

        /**
         * <p>[概 要] メニューアイテム「Ｐ－ＣＡＤ」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「Ｐ－ＣＡＤ」の表示可能フラグ
         */
        public boolean canVisibleCADInfoDisp() {

            return !ClientCommonInfo.getInstance().isCustomerUser();
        }

        /**
         * <p>[概 要] Ｐ－ＣＡＤ・ＣＡＤ情報表示受取パラメータを取得します。</p>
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
         * <p>[概 要] 対応情報検索情報表示受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 対応情報条件設定機能受取パラメータ
         */
          public SupportInfoSearchCondSetupCP getSupportInfoSearchCondSetupFilterCP() {
            
            SupportInfoSearchCondSetupCP cp = new SupportInfoSearchCondSetupCP();
            
            // 東西ＯＰＣ識別ＣＤ
            cp.setOpcSbtCd(CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
            // ブロック支店ＣＤ
            cp.setSitenCd(alarmInfo.getSitenCd());
            // 県域支店ＣＤ
            cp.setEigyoCd(alarmInfo.getEigyoCd());
            // サービスセンタＣＤ
            cp.setScCd(alarmInfo.getScCd());
            // ビルＩＤ
            cp.setBillId(alarmInfo.getBillId());
            // 設置フロアＣＤ（未設定）
            // 監視装置ＩＤ（未設定）
            return cp;
        }
        // IV-V1-2-3 追加終了

        /**
         * <p>[概 要] XMLをString型にして返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newAlarmInfo ビル状況一覧機能で使用する警報情報
         * @return setxmlstring
         */
        private String getXml(BilSttnListFilterAlarmInfo newAlarmInfo) {

            StringBuffer setxmlstring = new StringBuffer();

            setxmlstring.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
            setxmlstring.append("<syousai>");

            setxmlstring.append("<keihou>");
            // エリア
            setxmlstring.append("<area>");
            setxmlstring.append(newAlarmInfo.getTableSitenNm());
            setxmlstring.append("</area>");
            // 県域
            setxmlstring.append("<keniki>");
            setxmlstring.append(newAlarmInfo.getTableEigyoNm());
            setxmlstring.append("</keniki>");
            // サービスセンタ
            setxmlstring.append("<serviceCenter>");
            setxmlstring.append(newAlarmInfo.getTableScNm());
            setxmlstring.append("</serviceCenter>");
            // ビル読み仮名
            setxmlstring.append("<bildnmkana>");
            setxmlstring.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
            setxmlstring.append(newAlarmInfo.getTableBillKnm());
            setxmlstring.append("</bildnmkana>");
            // ビルランク記号 + ビル名称
            setxmlstring.append("<bild>");
            setxmlstring.append(newAlarmInfo.getTableBillRk());
            setxmlstring.append(newAlarmInfo.getTableBillNm());
            setxmlstring.append("</bild>");
            // 資産管理会社
            setxmlstring.append("<sisan>");
            setxmlstring.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
            setxmlstring.append(newAlarmInfo.getTableKSisnkaiNm());
            setxmlstring.append("</sisan>");
            // 特定作業中
            setxmlstring.append("<tokutei>");
            setxmlstring.append(newAlarmInfo.getTableTokuteiOnFlg());
            setxmlstring.append("</tokutei>");
            // 入局
            setxmlstring.append("<nyuukyoku>");
            setxmlstring.append(newAlarmInfo.getTableEnterStat());
            setxmlstring.append("</nyuukyoku>");
            // 警報マスク
            setxmlstring.append("<alarmmask>");
            setxmlstring.append(newAlarmInfo.getTableKeihoMskSetupFlg());
            setxmlstring.append("</alarmmask>");
            // 故障M
            setxmlstring.append("<trblm>M</trblm>");
            // 故障B
            setxmlstring.append("<trblb>");
            // 簡易RE有無が有の場合
            if (newAlarmInfo.isBkupREFlag()) {

                setxmlstring.append("B");
            }
            setxmlstring.append("</trblb>");
            // SMJ(M系)
            setxmlstring.append("<smjm>");
            setxmlstring.append(newAlarmInfo.getTableSmjMnCnt());
            setxmlstring.append("</smjm>");
            // SMJ(B系)
            setxmlstring.append("<smjb>");
            setxmlstring.append(newAlarmInfo.getTableSmjBCnt());
            setxmlstring.append("</smjb>");
            // MJ(M系)
            setxmlstring.append("<mjm>");
            setxmlstring.append(newAlarmInfo.getTableMjMnCnt());
            setxmlstring.append("</mjm>");
            // MJ(B系)
            setxmlstring.append("<mjb>");
            setxmlstring.append(newAlarmInfo.getTableMjBCnt());
            setxmlstring.append("</mjb>");
            // MN(M系)
            setxmlstring.append("<mnm>");
            setxmlstring.append(newAlarmInfo.getTableMnMnCnt());
            setxmlstring.append("</mnm>");
            // MN(B系)
            setxmlstring.append("<mnb>");
            setxmlstring.append(newAlarmInfo.getTableMnBCnt());
            setxmlstring.append("</mnb>");
            // 通信異常(M系)
            setxmlstring.append("<commtrblm>");
            setxmlstring.append(newAlarmInfo.getTableCommTrblMnCnt());
            setxmlstring.append("</commtrblm>");
            // 通信異常(B系)
            setxmlstring.append("<commtrblb>");
            setxmlstring.append(newAlarmInfo.getTableCommTrblBCnt());
            setxmlstring.append("</commtrblb>");
            // 停電(M系)
            setxmlstring.append("<powerm>");
            setxmlstring.append(newAlarmInfo.getTablePowerFailMnCnt());
            setxmlstring.append("</powerm>");
            // 停電(B系)
            setxmlstring.append("<powerb>");
            setxmlstring.append(newAlarmInfo.getTablePowerFailBCnt());
            setxmlstring.append("</powerb>");
            // 停電(M系)発生日時
            setxmlstring.append("<maingentim>");
            setxmlstring.append(newAlarmInfo.getTablePowerFailMnGenDt());
            setxmlstring.append("</maingentim>");
            // 停電(M系)経過時間
            setxmlstring.append("<maingentib>");
            setxmlstring.append(newAlarmInfo.getTablePowerFailMnTm());
            setxmlstring.append("</maingentib>");
            // ENG台数
            setxmlstring.append("<engnum>");
            setxmlstring.append(newAlarmInfo.getTableEngCnt());
            setxmlstring.append("</engnum>");
            // ENG運転
            setxmlstring.append("<engopt>");
            setxmlstring.append(newAlarmInfo.getTableEngOpeCnt());
            setxmlstring.append("</engopt>");
            // ENG故障
            setxmlstring.append("<engtbl>");
            setxmlstring.append(newAlarmInfo.getTableEngTrblCnt());
            setxmlstring.append("</engtbl>");
            // 運転可能時間
            setxmlstring.append("<engtbltim>");
            setxmlstring.append(newAlarmInfo.getTableEngOpeEnableTm());
            setxmlstring.append("</engtbltim>");
            // 充電
            setxmlstring.append("<discharge>");
            setxmlstring.append(newAlarmInfo.getTableAccumuChgCnt());
            setxmlstring.append("</discharge>");
            // 放電残時間V48系
            setxmlstring.append("<dischartim>");
            setxmlstring.append(newAlarmInfo.getTableDischargeRemainderTmV48());
            setxmlstring.append("</dischartim>");
            // 放電残時間その他
            setxmlstring.append("<dischartie>");
            setxmlstring.append(newAlarmInfo.getTableDischargeRemainderTmOther());
            setxmlstring.append("</dischartie>");

            setxmlstring.append("</keihou>");

            setxmlstring.append("</syousai>");

            return setxmlstring.toString();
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
            logHelper.setExecutorName(bilSttnListFilterCL.getTitle());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(messageId);
            logHelper.setMessageValues(messageValues);
            logHelper.writeLog();
        }
    }

    /**
     * <p>[概 要] データモデルアダプタを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/09/07 CWK2-0050 PT3 対応により削除。</p>
     * @return データモデルアダプタ
     */
//    public TableDataAdapter createTableDataListener() {
//        return new TableDataAdapter(menu);
//    }

    /**
     * <p>[概 要] 画面のフォーカス変更を受け取るアダプタです。</p>
     * <p>[詳 細] 警報確認詳細画面が最前面でなくなった時コンテキストメニューが
     *            表示されていた場合にそのコンテキストメニューを非表示にします。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.4 $</p>
     * @author 服部 真一
     */
    class WindowFocusAdapter implements WindowFocusListener {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BilSttnListFilterMouseAdapter.java,v 1.4 2017/06/06 04:31:25 soya.suzuki Exp $";

        /**
         * コンテキストメニューです。
         */
        private final BaseFilterPopupMenu popupMenu;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newPopupMenu コンテキストメニュー
         */
        WindowFocusAdapter(BaseFilterPopupMenu newPopupMenu) {

            popupMenu = newPopupMenu;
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

            if (popupMenu != null && popupMenu.isShowing()) {
                popupMenu.setVisible(false);
            }
        }
    }

    /**
     * <p>[概 要] データモデルアダプタです。</p>
     * <p>[詳 細] 定間隔計測画面の「テーブル」のデータモデルが変更された時にポップアップメニューが表示されていた場合
     *            そのポップアップメニューを非表示にします。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[履 歴] 2006/09/07 CWK2-0050 PT3 対応により削除。</p>
     * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.4 $</p>
     * @author 服部 真一
     * @author 2006/09/07 西村 正英 CWK2-0050 PT3 バグ修正
     */
//    class TableDataAdapter implements JCTableDataListener {
//
//        /**
//         * 履歴情報格納変数です。
//         */
//        private static final String rcsid = "$Id: BilSttnListFilterMouseAdapter.java,v 1.4 2017/06/06 04:31:25 soya.suzuki Exp $";
//
//        /**
//         * コンテキストメニューです。
//         */
//        private BaseFilterPopupMenu popupMenu = null;
//
//        /**
//         * <p>[概 要] コンストラクタです。</p>
//         * <p>[詳 細] 特にありません。</p>
//         * <p>[備 考] 特にありません。</p>
//         * @param newPopupMenu コンテキストメニュー
//         */
//        public TableDataAdapter(BaseFilterPopupMenu newPopupMenu) {
//            popupMenu = newPopupMenu;
//        }
//
//        /**
//         * <p>[概 要] テーブルデータモデルが変更されたことをリスナーに通知します。</p>
//         * <p>[詳 細] 特にありません。</p>
//         * <p>[備 考] 特にありません。</p>
//         * @param tableDataEvent テーブルデータイベント
//         */
//        public void dataChanged(JCTableDataEvent tableDataEvent) {
//
//            // テーブルのデータが変更されたときにポップアップを表示している行と現在表示している行が
//            // 同じとは限らないのでテーブルのデータが変更されたときはポップアップメニューを消去する。
//            if (popupMenu != null && popupMenu.isVisible()) {
//
//                popupMenu.setVisible(false);
//            }
//        }
//    }
}

/*
 * $Log: BilSttnListFilterMouseAdapter.java,v $
 * Revision 1.4  2017/06/06 04:31:25  soya.suzuki
 * III-V1-5-10 変更 CDレビュー反映（1.インポート削除箇所に削除コメントを記載）
 *
 */
