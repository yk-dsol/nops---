package jp.co.ntt_f.ops.client.operation.test.systemalarmtest.systemalarmtest;

import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.UserInfoUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFilterPopupMenu;
// IV-V1-2-1 修正開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
//IV-V1-2-1 修正終了
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.gui.menu.BilInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.BilInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.ComknowRgltInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.ComknowRgltInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.IBilInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IBilInfoFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.IComknowRgltInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IComknowRgltInfoFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.IExternalSystemUrlCallBack;
import jp.co.ntt_f.ops.client.common.gui.menu.IWorkPlanListDispCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IWorkPlanListDispFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.WorkPlanListDispCP;
import jp.co.ntt_f.ops.client.common.util.misc.SsoBrowserLauncher;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCP;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.IContactListFilterMenuTarget;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCP;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.IEventHistoryFilterMenuTarget;
import jp.co.ntt_f.ops.common.constants.RenrakuKbnCdConstants;
// III-V1-5-11 追加行
import jp.co.ntt_f.ops.message.cs.common.SsoBrowserGetOpcSbtCdReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.InfoTransEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.ServcntInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttf.sso.common.SSOConst;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellPosition;
//import com.klg.jclass.table.JCTableDataEvent;
//import com.klg.jclass.table.JCTableDataListener;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了


/**
 * <p>[概 要] システム警報試験「テーブル」マウスアダプタです。</p>
 * <p>[詳 細] システム警報試験画面の「テーブル」にマウスで右クリックされたときに
 * ポップアップメニューを表示させます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, JClass 6.3</p>
 * <p>[履 歴] 2006/07/11 CWK2-0309PT2 対応。</p>
 * <p>[履 歴] 2007/11/08 v3_2-365 変更</p>
 * <p>[履 歴] 2012/03/29 II-V1-4 変更。</p>
 * <p>[履 歴] 2017/05/26 III-V1-5-10 変更。</p>
 * <p>[履 歴] 2017/12/06 III-V1-5-11 変更。</p>
 * <p>[履 歴] 2026/02/26 IV-V1-2-1 削除</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 鎌田 佳代子
 * @author 2006/07/11 伊藤 正顕 CWK2-0309 PT2 故障修正
 * @author 2007/11/08 原口 雅則 v3_2-365 変更
 * @author 2012/03/29 尹 喜眞 II-V1-4 変更
 * @author 2017/05/26 鈴木 蒼也 III-V1-5-10 変更
 * @author 2017/12/06 陳 ろ III-V1-5-11 変更
 * @author 2026/02/26 竹村 昇丸 IV-V1-2-1 削除
 */
final class SystemAlarmTestMouseAdapter extends MouseAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestMouseAdapter.java,v 1.3 2017/06/02 05:37:44 soya.suzuki Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(SystemAlarmTestMouseAdapter.class);

    /**
     * システム異常の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    /**
     * ＵＲＬ起動処理で失敗した場合のメッセージＩＤ
     */
    private static final String MESSAGE_ID_URL_ERROR = "CZ00113";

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
     * システム警報試験画面です。
     */
    private SystemAlarmTestCL systemAlarmTestCL = null;

    /**
     * コンテキストメニューです。
     */
    private BaseFilterPopupMenu menu = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSystemAlarmTestCL システム警報試験画面
     */
    SystemAlarmTestMouseAdapter(SystemAlarmTestCL newSystemAlarmTestCL) {

        systemAlarmTestCL = newSystemAlarmTestCL;
        menu = createFilterPopupMenu(systemAlarmTestCL);
    }

    /**
     * <p>[概 要] コンポーネント上でマウスがクリックされると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event マウスイベント
     */
    public void mouseClicked(MouseEvent event) {

      //IV-V1-2-1 削除開始
//        // II-V1-4 変更行
//        // if (event.getButton() == MouseEvent.BUTTON3) {
//        if (event.getModifiers() == MouseEvent.BUTTON3_MASK) {
//            // マウスで右クリックされたとき
//
//            if (event.getComponent() instanceof BaseTable) {
//                BaseTable table = (BaseTable) event.getComponent();
//                // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
//                JCCellPosition cp = table.XYToCell(event.getX(), event.getY());
//                int cpRow = cp.row;
//                int cpColumn = cp.column;
//                if (JCTableEnum.NOTFOUND == cpRow || JCTableEnum.NOTFOUND == cpColumn) {
//                    return;
//                }
//
//                // テーブルからデータソースを取得
//                BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getDataSource();
//                // マウスで右クリックされたテーブル行のインスタンスを取得
//                IBaseTableRow tableRow = tableDataModel.getTableRow(cpRow);
//                // 行が所属する行グループを取得
//                IBaseTableRowGroup group = tableRow.getTableRowGroup();
//                if (group != null && group instanceof SystemAlarmTestTableRow) {
//
//                    SystemAlarmTestTableRow systemAlarmTestTableRow = (SystemAlarmTestTableRow) group;
//                    // 対象オブジェクトを作成
//                    SystemAlarmTestFilterMenuTarget target = new SystemAlarmTestFilterMenuTarget(
//                            systemAlarmTestTableRow);
//                    // コンテキストメニューを表示
//                    menu.show(target, table, event.getX(), event.getY());
//                }
//            }
//        // v3_2-365 追加開始
//        } else if (event.getButton() == MouseEvent.BUTTON1) {
//            // マウスで左クリックされたとき
//
//            // ポップアップメニューが表示されていたら消去する
//            if ((menu != null) && menu.isShowing()) {
//                menu.setVisible(false);
//            }
//
//            if (event.getComponent() instanceof BaseTable) {
//
//                BaseTable table = (BaseTable) event.getComponent();
//
//                // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
//                JCCellPosition cp = table.XYToCell(event.getX(), event.getY());
//                int cpRow = cp.row;
//                int cpColumn = cp.column;
//                if (JCTableEnum.NOTFOUND == cpRow || JCTableEnum.NOTFOUND == cpColumn) {
//                    return;
//                }
//
//                // カーソルが変更されていなければ処理しない
//                if (table.getCursor().getType() != Cursor.HAND_CURSOR) {
//                    return;
//                }
//
//                // テーブルからデータソースを取得
//                BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getDataSource();
//                // マウスで右クリックされたテーブル行のインスタンスを取得
//                IBaseTableRow tableRow = tableDataModel.getTableRow(cpRow);
//                // 行が所属する行グループを取得
//                IBaseTableRowGroup group = tableRow.getTableRowGroup();
//                if ((group != null) && (group instanceof SystemAlarmTestTableRow)) {
//
//                    SystemAlarmTestTableRow systemAlarmTestTableRow = (SystemAlarmTestTableRow) group;
//
//                    if (cpColumn == SystemAlarmTestConstants.INDEX_TOKUI_BILL) {
//                        // 特異情報（ビル）
//
//                        systemAlarmTestCL.clickTokuiMark(systemAlarmTestTableRow,
//                                SystemAlarmTestConstants.INDEX_TOKUI_BILL);
//
//                    } else if (cpColumn == SystemAlarmTestConstants.INDEX_TOKUI_M_KEI) {
//                        // 特異情報（Ｍ系）
//
//                        systemAlarmTestCL.clickTokuiMark(systemAlarmTestTableRow,
//                                SystemAlarmTestConstants.INDEX_TOKUI_M_KEI);
//
//                    } else if (cpColumn == SystemAlarmTestConstants.INDEX_TOKUI_B_KEI) {
//                        // 特異情報（Ｂ系）
//
//                        systemAlarmTestCL.clickTokuiMark(systemAlarmTestTableRow,
//                                SystemAlarmTestConstants.INDEX_TOKUI_B_KEI);
//                    }
//                }
//            }
//        // v3_2-365 追加終了
//        }
      //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] フィルタポップアップメニューを作成します。</p>
     * <p>[詳 細] 下記のアイテム表示をサポートします。
     * <UL>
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
     * <LI>「周知連絡」→「ビル」</LI>
     * </UL></p>
     * <p>[備 考] 特にありません。</p>
     * @param systemAlarmTestCL システム警報試験画面
     * @return 汎用フィルタポップアップメニュー
     */
    private static BaseFilterPopupMenu createFilterPopupMenu(SystemAlarmTestCL systemAlarmTestCL) {

      //IV-V1-2-1 変更開始
//        BaseFilterPopupMenu filterPopupMenu = new BaseFilterPopupMenu();
//
//        // 「連絡・配信」
//        //CWK2-0309PT2 修正開始
////        filterPopupMenu
////            .addFilterPopupMenuItemCreator(new ContactListFilterPopupMenuItemCreator());
//        filterPopupMenu
//            .addFilterPopupMenuItemCreator(new ContactListFilterPopupMenuItemCreator(systemAlarmTestCL));
//        //CWK2-0309PT2 修正終了
//
//        // 「イベント履歴」
//        filterPopupMenu
//            .addFilterPopupMenuItemCreator(new EventHistorySrchFilterPopupMenuItemCreator(systemAlarmTestCL));
//
//        // 「ビル情報」
//        filterPopupMenu.addFilterPopupMenuItemCreator(new BilInfoFilterPopupMenuItemCreator());
//
//        // 「作業計画」
//        // III-V1-5-10 削除行
//        //filterPopupMenu.addFilterPopupMenuItemCreator(new WorkPlanListDispFilterPopupMenuItemCreator());
//
//        // 「周知連絡」
//        filterPopupMenu.addFilterPopupMenuItemCreator(new ComknowRgltInfoFilterPopupMenuItemCreator());
//
//        return filterPopupMenu;
      return null;
      //IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] マウスがクリックされた対象です。</p>
     * <p>[詳 細] マウスクリックされたシステム警報試験「テーブル」の行が対象となります。
     * 「テーブル」の行をラップしています。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JavaSE8, Raspberry 1.4.1, JClass 6.5</p>
     * <p>[履 歴] 2017/12/06 III-V1-5-11 変更。</p>
     * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.3 $</p>
     * @author 鎌田 佳代子
     * @author 2017/12/06 陳 ろ III-V1-5-11 変更
     */
    private final class SystemAlarmTestFilterMenuTarget implements
        IContactListFilterMenuTarget,
        IEventHistoryFilterMenuTarget,
        IBilInfoFilterMenuTarget,
        IWorkPlanListDispFilterMenuTarget,
        IComknowRgltInfoFilterMenuTarget,
        IExternalSystemUrlCallBack {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: SystemAlarmTestMouseAdapter.java,v 1.3 2017/06/02 05:37:44 soya.suzuki Exp $";

        /**
         * マウスクリックされたシステム警報試験「テーブル」の行です。
         */
        private SystemAlarmTestTableRow tableRow;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newTableRow マウスクリックされたシステム警報試験「テーブル」の行
         */
        private SystemAlarmTestFilterMenuTarget(
                SystemAlarmTestTableRow newTableRow) {

            tableRow = newTableRow;
        }


        /**
         * <p>[概 要] 外部システムを URL 起動処理から返却されたコードの通知を受けます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] 2017/12/06 III-V1-5-11 変更</p>
         * @param code 外部システムを URL 起動処理から返却されたコード
         */
        public void callBackExternalSystemUrlCode(int code) {

          //IV-V1-2-1 削除開始
//            if (code != SSOConst.SSO_MSG_GENERAL_SUCCESS) {
//                // III-V1-5-11 追加開始
//                if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.SERVER_ERROR_CD) {
//                    BaseDialog dialog = BaseDialog.createDialog(
//                            systemAlarmTestCL, SystemAlarmTestCL.FUNCTION_NAME,
//                            null, DialogConstants.BUTTON_KIND_OK,
//                            DialogConstants.MESSAGE_KIND_ERROR,
//                            MESSAGE_ID_CONNECT_EXCEPTION, MESSAGE_PARAM);
//
//                    dialog.showDialog();
//                } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.OPC_ERROR_CD) {
//                    BaseDialog dialog = BaseDialog.createDialog(
//                            systemAlarmTestCL, SystemAlarmTestCL.FUNCTION_NAME,
//                            null, DialogConstants.BUTTON_KIND_OK,
//                            DialogConstants.MESSAGE_KIND_ERROR, GET_OPC_ERROR);
//
//                    dialog.showDialog();
//                } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.SYS_ERROR_CD) {
//                    BaseDialog dialog = BaseDialog.createDialog(
//                            systemAlarmTestCL, SystemAlarmTestCL.FUNCTION_NAME,
//                            null, DialogConstants.BUTTON_KIND_OK,
//                            DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);
//
//                    dialog.showDialog();
//                } else {
//                // III-V1-5-11 追加終了
//                    BaseDialog dialog = BaseDialog.createDialog(systemAlarmTestCL,
//                        SystemAlarmTestCL.FUNCTION_NAME, null,
//                        DialogConstants.BUTTON_KIND_OK,
//                        DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_URL_ERROR,
//                        new String[] {String.valueOf(code)});
//    
//                    dialog.showDialog();
//                // III-V1-5-11 追加行
//                }
//                // ログ出力は行われていないがのちに実装が必要になったときは
//                // SsoBrowserLauncher#startupBrowser(String, String) で実装するので
//                // ここでのログ出力はＮＧ。
//
//                // 現在は jp.co.nttf.sso.wrapper.SSOFacade#startupBrowser()
//                // の処理がダミーの処理なので SSO_MSG_GENERAL_SUCCESS しかかえって来ません。
//            }
          //IV-V1-2-1 削除終了
        }

        /**
         * <p>[概 要] 外部システムを URL 起動処理の例外の通知を受けます。</p>
         * <p>[詳 細] このときにログの出力は行っていません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param e 外部システムを URL 起動処理の例外
         */
        public void callBackExternalSystemUrlException(Exception e) {

            // 入らないはず

          //IV-V1-2-1 削除開始
//            BaseDialog dialog = BaseDialog.createDialog(systemAlarmTestCL,
//                SystemAlarmTestCL.FUNCTION_NAME, null,
//                DialogConstants.BUTTON_KIND_OK,
//                DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);
//            dialog.showDialog();
//            // ログ出力
//            ErrorLogHelper logHelper = new ErrorLogHelper();
//            logHelper.setExecutorName(SystemAlarmTestCL.FUNCTION_NAME);
//            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
//            logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
//            // Exception を付与
//            logHelper.setException(e);
//            logHelper.writeLog();
          //IV-V1-2-1 削除終了
        }

        /**
         * <p>[概 要] メニューアイテム「ビル情報」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「ビル情報」の表示可能フラグ
         */
        public boolean canVisibleBilInfo() {

          //IV-V1-2-1 変更開始
            // 端末共通情報を取得
//            ClientCommonInfo cci = ClientCommonInfo.getInstance();
//
//            if (UserInfoUtil.isCustomerUser(cci.getUserKbnCd())) {
//                // お客様端末の場合（ユーザ区分コードが 21 ）
//
//                // メニューアイテム「ビル情報」は表示不可
//                return false;
//            }
//
//            // 監視系端末の場合（上記以外）
//            // メニューアイテム「ビル情報」は表示可
//            return true;
          return false;
          //IV-V1-2-1 変更終了

        }

        /**
         * <p>[概 要] メニューアイテム「作業計画」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「作業計画」の表示可能フラグ
         */
        public boolean canVisibleWorkPlanListDisp() {

          //IV-V1-2-1 変更開始
            // 端末共通情報を取得
//            ClientCommonInfo cci = ClientCommonInfo.getInstance();
//
//            if (UserInfoUtil.isCustomerUser(cci.getUserKbnCd())) {
//                // お客様端末の場合（ユーザ区分コードが 21 ）
//
//                // メニューアイテム「作業計画」は表示不可
//                return false;
//            }
//
//            // 監視系端末の場合（上記以外）
//            // メニューアイテム「作業計画」は表示可
//            return true;
          return false;
          //IV-V1-2-1 変更終了
        }

        /**
         * <p>[概 要] メニューアイテム「周知連絡」のサブメニュー「ビル」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「ビル」の表示可能フラグ
         */
        public boolean canVisibleComknowRgltInfoBil() {

          //IV-V1-2-1 削除開始
            // 端末共通情報を取得
//            ClientCommonInfo cci = ClientCommonInfo.getInstance();
//
//            if (UserInfoUtil.isCustomerUser(cci.getUserKbnCd())) {
//                // お客様端末の場合（ユーザ区分コードが 21 ）
//
//                // メニューアイテム「周知連絡」のサブメニュー「ビル」は表示不可
//                return false;
//            }
//
//            // 監視系端末の場合（上記以外）
//            // メニューアイテム「周知連絡」のサブメニュー「ビル」は表示可
          //IV-V1-2-1 削除終了
            return true;
        }

        /**
         * <p>[概 要] メニューアイテム「周知連絡」のサブメニュー「設備」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return サブメニューアイテム「設備」の表示可能フラグ
         */
        public boolean canVisibleComknowRgltInfoEquip() {

            // メニューアイテム「周知連絡」のサブメニュー「設備」は表示不可
            return false;
        }

        /**
         * <p>[概 要] 保守支援WebB・ビル情報受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・ビル情報受取パラメータ
         */
        public IBilInfoCP getBilInfoCP() {

          //IV-V1-2-1 変更開始
//            BilInfoCP cp = new BilInfoCP();
//            // 結果の呼び戻しを設定
//            cp.setExternalSystemUrlCallBack(this);
//            // 選択行より情報転送装置情報を取得
//            InfoTransEquipInfoBO infoTransEquipInfoBO = tableRow.getInfoTransEquipInfoBO();
//            // 選択行よりサービスセンタ情報を取得
//            ServcntInfoBO servcntInfoBO = tableRow.getServcntInfoBO();
//
//            // ビルＩＤを設定
//            cp.setBillId(infoTransEquipInfoBO.getBillId());
//            // 県域支店ＣＤを設定
//            cp.setEigyoCd(servcntInfoBO.getEigyoCd());
//            return cp;
          return null;
          //IV-V1-2-1 変更終了
        }

        /**
         * <p>[概 要] 保守支援WebA・作業計画一覧表示受取パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・作業計画受取パラメータ
         */
        public IWorkPlanListDispCP getWorkPlanListDispCP() {

          //IV-V1-2-1 変更開始
//            WorkPlanListDispCP cp = new WorkPlanListDispCP();
//            // 結果の呼び戻しを設定
//            cp.setExternalSystemUrlCallBack(this);
//            // 選択行より情報転送装置情報を取得
//            InfoTransEquipInfoBO infoTransEquipInfoBO = tableRow.getInfoTransEquipInfoBO();
//            // ビルＩＤを設定
//            cp.setBillId(infoTransEquipInfoBO.getBillId());
//            // 日付を設定
//            String ymd = WorkPlanListDispCP.toYMD(System.currentTimeMillis());
//            cp.setYmd(ymd);
//            return cp;
          return null;
          //IV-V1-2-1 変更終了
        }

        /**
         * <p>[概 要] 保守支援WebB・周知・規制情報受取パラメータ「ビル」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・周知・規制情報受取パラメータ「ビル」
         */
        public IComknowRgltInfoCP getComknowRgltInfoCPBil() {

          //IV-V1-2-1 変更開始
//            ComknowRgltInfoCP cp = new ComknowRgltInfoCP();
//            // 表示区分にビルを設定
//            cp.setType(SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_BILL);
//            // 結果の呼び戻しを設定
//            cp.setExternalSystemUrlCallBack(this);
//            // 選択行より情報転送装置情報を取得
//            InfoTransEquipInfoBO infoTransEquipInfoBO = tableRow.getInfoTransEquipInfoBO();
//            // 選択行よりサービスセンタ情報を取得
//            ServcntInfoBO servcntInfoBO = tableRow.getServcntInfoBO();
//
//            // ビルＩＤを設定
//            cp.setBillId(infoTransEquipInfoBO.getBillId());
//            // 県域支店ＣＤを設定
//            cp.setEigyoCd(servcntInfoBO.getEigyoCd());
//            return cp;
          return null;
          //IV-V1-2-1 変更終了
        }

        /**
         * <p>[概 要] 保守支援WebB・周知・規制情報受取パラメータ「設備」を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 保守支援WebB・周知・規制情報受取パラメータ「設備」
         */
        public IComknowRgltInfoCP getComknowRgltInfoCPEquip() {

            // 「設備」は表示不可なので何も設定しない
            return null;
        }

        /**
         * <p>[概 要] メニューアイテム「連絡・配信」→「お客様連絡」→「ビル」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「連絡・配信」の表示可能フラグ
         */
        public boolean canVisibleCustomerBill() {

            // 無条件に表示
            return true;
        }

        /**
         * <p>[概 要] 連絡先一覧画面（お客様連絡→ビル）引渡しパラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 連絡先一覧画面引渡しパラメータ
         */
        public Object getCustomerBillCP() {

          //IV-V1-2-1 変更開始
            // 連絡先一覧画面引渡しパラメータを作成
//            ContactListCP contactListCP = getContactListCP(RenrakuKbnCdConstants.CUSTOMER);
//
//            return contactListCP;
          return null;
          //IV-V1-2-1 変更終了
        }

        /**
         * <p>[概 要] メニューアイテム「連絡・配信」→「お客様連絡」→「設備」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「連絡・配信」→「お客様連絡」→「設備」の表示可能フラグ
         */
        public boolean canVisibleCustomerEquip() {

            // 無条件に表示
            return true;
        }

        /**
         * <p>[概 要] 連絡先一覧画面（お客様連絡→設備）引渡しパラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 連絡先一覧画面引渡しパラメータ
         */
        public Object getCustomerEquipCP() {

          //IV-V1-2-1 変更開始
            // 連絡先一覧画面引渡しパラメータを作成
//            ContactListCP contactListCP = getContactListCP(RenrakuKbnCdConstants.CUSTOMER);
//
//            // 選択行の表示装置情報を取得
//            InfoTransEquipInfoBO infoTransEquipInfo = tableRow.getInfoTransEquipInfoBO();
//
//            // 設置フロアＣＤ
//            contactListCP.setFloorCd(infoTransEquipInfo.getFloorCd());
//            // 監視装置ＩＤ
//            contactListCP.setSotiId(infoTransEquipInfo.getXferId());
//            // 号器
//            contactListCP.setGoki(infoTransEquipInfo.getGoki());
//
//            return contactListCP;
          return null;
          //IV-V1-2-1 変更終了
        }

        /**
         * <p>[概 要] メニューアイテム「連絡・配信」→「Ｆ／ＦＥ連絡」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「連絡・配信」→「Ｆ／ＦＥ連絡」の表示可能フラグ
         */
        public boolean canVisibleNttFFe() {

            // 無条件に表示
            return true;
        }

        /**
         * <p>[概 要] 連絡先一覧画面（Ｆ／ＦＥ連絡）引渡しパラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 連絡先一覧画面引渡しパラメータ
         */
        public Object getNttFFeCP() {

          //IV-V1-2-1 変更開始
            // 連絡先一覧画面引渡しパラメータを作成
//            ContactListCP contactListCP = getContactListCP(RenrakuKbnCdConstants.NTTFFE_ORGANIZATION);
//
//            return contactListCP;
          return null;
          //IV-V1-2-1 変更終了
        }

        /**
         * <p>[概 要] メニューアイテム「連絡・配信」→「電力会社連絡」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「連絡・配信」→「電力会社連絡」の表示可能フラグ
         */
        public boolean canVisibleEpc() {

            // 無条件に表示
            return true;
        }

        /**
         * <p>[概 要] 連絡先一覧画面（電力会社連絡）引渡しパラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 連絡先一覧画面引渡しパラメータ
         */
        public Object getEpcCP() {

          //IV-V1-2-1 変更開始
            // 連絡先一覧画面引渡しパラメータを作成
//            ContactListCP contactListCP = getContactListCP(RenrakuKbnCdConstants.EPC);
//
//            return contactListCP;
          return null;
          //IV-V1-2-1 変更終了
        }

        /**
         * <p>[概 要] メニューアイテム「連絡・配信」→「メーカ連絡」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「連絡・配信」→「メーカ連絡」の表示可能フラグ
         */
        public boolean canVisibleMaker() {

            // 無条件に表示
            return true;
        }

        /**
         * <p>[概 要] 連絡先一覧画面（メーカ連絡）引渡しパラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 連絡先一覧画面引渡しパラメータ
         */
        public Object getMakerCP() {

          //IV-V1-2-1 変更開始
//            // 連絡先一覧画面引渡しパラメータを作成
//            ContactListCP contactListCP = getContactListCP(RenrakuKbnCdConstants.MAKER);
//
//            // 選択行の表示装置情報を取得
//            InfoTransEquipInfoBO infoTransEquipInfo = tableRow.getInfoTransEquipInfoBO();
//
//            // 設置フロアＣＤ
//            contactListCP.setFloorCd(infoTransEquipInfo.getFloorCd());
//            // 監視装置ＩＤ
//            contactListCP.setSotiId(infoTransEquipInfo.getXferId());
//            // 号器
//            contactListCP.setGoki(infoTransEquipInfo.getGoki());
//
//
//            return contactListCP;
          return null;
          //IV-V1-2-1 変更終了
        }

        /**
         * <p>[概 要] メニューアイテム「連絡・配信」→「調達先」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「連絡・配信」→「調達先」の表示可能フラグ
         */
        public boolean canVisibleSupplier() {

            // 無条件に表示
            return true;
        }

        /**
         * <p>[概 要] 連絡先一覧画面（調達先）引渡しパラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 連絡先一覧画面引渡しパラメータ
         */
        public ContactListCP getSupplierCP() {

          //IV-V1-2-1 変更開始
//            // 連絡先一覧画面引渡しパラメータを作成
//            ContactListCP contactListCP = getContactListCP(RenrakuKbnCdConstants.SUPPLIER);
//
//            return contactListCP;
          return null;
          //IV-V1-2-1 変更終了
        }

        /**
         * <p>[概 要] メニューアイテム「連絡・配信」→「ビル」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「連絡・配信」→「ビル」の表示可能フラグ
         */
        public boolean canVisibleBill() {

            // 無条件に表示
            return true;
        }

        /**
         * <p>[概 要] 連絡先一覧画面（ビル）引渡しパラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 連絡先一覧画面引渡しパラメータ
         */
        public ContactListCP getBillCP() {

          //IV-V1-2-1 変更開始
//            // 連絡先一覧画面引渡しパラメータを作成
//            ContactListCP contactListCP = getContactListCP(RenrakuKbnCdConstants.BILL);
//
//            return contactListCP;
          return null;
          //IV-V1-2-1 変更終了
        }

        /**
         * <p>[概 要] メニューアイテム「連絡・配信」→「その他」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「連絡・配信」→「その他」の表示可能フラグ
         */
        public boolean canVisibleOther() {

            // 無条件に表示
            return true;
        }

        /**
         * <p>[概 要] 連絡先一覧画面（その他）引渡しパラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 連絡先一覧画面引渡しパラメータ
         */
        public ContactListCP getOtherCP() {

          //IV-V1-2-1 変更開始
//            // 連絡先一覧画面引渡しパラメータを作成
//            ContactListCP contactListCP = getContactListCP(RenrakuKbnCdConstants.OTHER);
//
//            return contactListCP;
          return null;
          //IV-V1-2-1 変更終了
        }

        /**
         * <p>[概 要] 連絡先一覧画面引渡しパラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param renrakuKbn 連絡先区分ＣＤ
         * @return 連絡先一覧画面引渡しパラメータ
         */
        public ContactListCP getContactListCP(int renrakuKbn) {

          //IV-V1-2-1 変更開始
//            // 連絡先一覧画面引渡しパラメータを作成
//            ContactListCP contactListCP = new ContactListCP();
//
//            // 東西ＯＰＣ識別ＣＤ
//            contactListCP.setOpcSbtCd(systemAlarmTestCL.getBilDataCP().getOpssbtCd());
//            // 対応基本ＩＤ   （未設定）
//            // ブロック支店ＣＤ
//            contactListCP.setSitenCd(systemAlarmTestCL.getBilDataCP().getSitenCd());
//            // 県域支店ＣＤ
//            contactListCP.setEigyoCd(systemAlarmTestCL.getBilDataCP().getEigyoCd());
//            // サービスセンタＣＤ
//            contactListCP.setScCd(systemAlarmTestCL.getBilDataCP().getScCd());
//
//            // 選択行の表示装置情報を取得
//            InfoTransEquipInfoBO infoTransEquipInfo = tableRow.getInfoTransEquipInfoBO();
//
//            // ビルＩＤ
//            contactListCP.setBillId(infoTransEquipInfo.getBillId());
//            // 警報ＩＤ （未設定）
//            // 起動元画面ＩＤ  「設備状態比較」画面の画面ＩＤ
//            contactListCP.setGamenId(SystemAlarmTestCL.FUNCTION_ID);
//            // 添付ファイル数（未設定）
//            // PC画面出力用帳票出力イメージXML（未設定）
//            // i-mode出力用帳票出力イメージXML（未設定）
//            // PC画面出力用XSLTファイル名（未設定）
//            // i-mode出力用XSLTファイル名（未設定）
//            // 添付ファイル（未設定）
//            // 連絡先区分ＣＤ
//            contactListCP.setRenrakuKbn(renrakuKbn);
//
//            return contactListCP;
          return null;
          //IV-V1-2-1 変更終了
        }

        /**
         * <p>[概 要] メニューアイテム「イベント履歴」→「ビル」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「イベント履歴」→「ビル」の表示可能フラグ
         */
        public boolean canVisibleEventHistorySrchClOfBill() {

            // 無条件に表示
            return true;
        }

        /**
         * <p>[概 要] イベント履歴検索（ビル）条件設定機能の画面間遷移パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return イベント履歴検索条件設定機能の画面間遷移パラメータ
         */
        public EventHistorySrchCP getEventHistorySrchCpOfBill() {

          //IV-V1-2-1 変更開始
//            // イベント履歴検索条件設定機能の画面間遷移パラメータ
//            EventHistorySrchCP eventHistorySrchCP = new EventHistorySrchCP();
//
//            // 東西ＯＰＣ識別ＣＤ
//            eventHistorySrchCP.setWeOpcFlg(systemAlarmTestCL.getBilDataCP().getOpssbtCd());
//            // 画面フラグ    （未設定）
//            // 対応基本ＩＤ   （未設定）
//            // ブロック支店ＣＤ
//            eventHistorySrchCP.setSitenCd(systemAlarmTestCL.getBilDataCP().getSitenCd());
//            // 県域支店ＣＤ
//            eventHistorySrchCP.setEigyoCd(systemAlarmTestCL.getBilDataCP().getEigyoCd());
//            // サービスセンタＣＤ
//            eventHistorySrchCP.setScCd(systemAlarmTestCL.getBilDataCP().getScCd());
//
//            // 選択行の表示装置情報を取得
//            InfoTransEquipInfoBO infoTransEquipInfo = tableRow.getInfoTransEquipInfoBO();
//
//            // ビルＩＤ
//            eventHistorySrchCP.setBillId(infoTransEquipInfo.getBillId());
//
//            // ログ出力
//            if (MHH.isDebug()) {
//                MHH.debug("画面引渡しパラメータ(「イベント履歴」→「ビル」) [" + eventHistorySrchCP.toString() + "]");
//            }
//
//            return eventHistorySrchCP;
          return null;
          //IV-V1-2-1 変更終了
        }

        /**
         * <p>[概 要] メニューアイテム「イベント履歴」→「設備」の表示可能フラグを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 「イベント履歴」→「設備」の表示可能フラグ
         */
        public boolean canVisibleEventHistorySrchClOfEquip() {

            // 無条件に表示
            return true;
        }

        /**
         * <p>[概 要] イベント履歴検索（設備）条件設定機能の画面間遷移パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return イベント履歴検索条件設定機能の画面間遷移パラメータ
         */
        public EventHistorySrchCP getEventHistorySrchCpOfEquip() {

          //IV-V1-2-1 変更開始
//            // イベント履歴検索条件設定機能の画面間遷移パラメータ
//            EventHistorySrchCP eventHistorySrchCP = new EventHistorySrchCP();
//
//            // 東西ＯＰＣ識別ＣＤ
//            eventHistorySrchCP.setWeOpcFlg(systemAlarmTestCL.getBilDataCP().getOpssbtCd());
//            // 画面フラグ    （未設定）
//            // 対応基本ＩＤ   （未設定）
//            // ブロック支店ＣＤ
//            eventHistorySrchCP.setSitenCd(systemAlarmTestCL.getBilDataCP().getSitenCd());
//            // 県域支店ＣＤ
//            eventHistorySrchCP.setEigyoCd(systemAlarmTestCL.getBilDataCP().getEigyoCd());
//            // サービスセンタＣＤ
//            eventHistorySrchCP.setScCd(systemAlarmTestCL.getBilDataCP().getScCd());
//
//            // 選択行の表示装置情報を取得
//            InfoTransEquipInfoBO infoTransEquipInfo = tableRow.getInfoTransEquipInfoBO();
//
//            // ビルＩＤ
//            eventHistorySrchCP.setBillId(infoTransEquipInfo.getBillId());
//            // 設置フロアＣＤ
//            eventHistorySrchCP.setFloorCd(infoTransEquipInfo.getFloorCd());
//            // 監視装置ＩＤ
//            eventHistorySrchCP.setSotiId(infoTransEquipInfo.getXferId());
//            // 装置群ＣＤ（未設定）
//            // 資産管理会社ＣＤ
//            eventHistorySrchCP.setSisnkaiCd(infoTransEquipInfo.getSisnkaiSoCd());
//            // 資産管理事業所ＣＤ
//            eventHistorySrchCP.setSisnjgshCd(infoTransEquipInfo.getSisnjgshCd());
//
//            // ログ出力
//            if (MHH.isDebug()) {
//                MHH.debug("画面引渡しパラメータ(「イベント履歴」→「設備」) [" + eventHistorySrchCP.toString() + "]");
//            }
//
//            return eventHistorySrchCP;
          return null;
          //IV-V1-2-1 変更終了
        }
    }

    /**
     * <p>[概 要] データモデルアダプタを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データモデルアダプタ
     */
    //IV-V1-2-1 削除開始
//    TableDataAdapter createTableDataListener() {
//
//      //IV-V1-2-1 修正行
//        //return new TableDataAdapter(menu);
//        return null;
//    }
    //IV-V1-2-1 削除終了

}

/**
 * <p>[概 要] データモデルアダプタです。</p>
 * <p>[詳 細] システム警報試験の「テーブル」のデータモデルが変更された時にポップアップメニューが表示されていた場合
 * そのポップアップメニューを非表示にします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 鎌田 佳代子
 */
//IV-V1-2-1 削除開始
//class TableDataAdapter implements JCTableDataListener {
//
//    /**
//     * 履歴情報格納変数です。
//     */
//    private static final String rcsid = "$Id: SystemAlarmTestMouseAdapter.java,v 1.3 2017/06/02 05:37:44 soya.suzuki Exp $";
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
//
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
//
//        // テーブルのデータが変更されたときにポップアップを表示している行と現在表示している行が
//        // 同じとは限らないのでテーブルのデータが変更されたときはポップアップメニューを消去する。
//
//        if (menu != null && menu.isVisible()) {
//            menu.setVisible(false);
//        }
//    }
//}
//IV-V1-2-1 削除終了

/*
 * $Log: SystemAlarmTestMouseAdapter.java,v $
 * Revision 1.3  2017/06/02 05:37:44  soya.suzuki
 * III-V1-5-10 変更 CDレビュー反映（1.不要になったインポート削除　2.環境修正　3.コメントにスペースを挿入　4.JavaDoc修正）
 *
 */