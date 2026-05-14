package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.equipstatcompare;

//IV-V1-2-1 追加行
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JScrollPane;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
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
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
//IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCP;
//IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.IContactListFilterMenuTarget;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCP;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.IEventHistoryFilterMenuTarget;
import jp.co.ntt_f.ops.common.constants.RenrakuKbnCdConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.EquipInfoGetRsltBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellPosition;
//import com.klg.jclass.table.JCTableDataEvent;
//import com.klg.jclass.table.JCTableDataListener;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了

/**
 * <p>[概 要] 設備状態比較「テーブル」マウスアダプタです。</p>
 * <p>[詳 細] 設備状態比較画面の「テーブル」にマウスで右クリックされたときに
 * ポップアップメニューを表示させます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, JClass 6.4</p>
 * <p>[履 歴] 2006/07/11 CWK2-0304PT2 対応。
 *                  2012/03/29 II-V1-4 変更。
 *                  2026/02/10 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/07/11 伊藤正顕 CWK2-0304 PT2 故障修正
 * @author 2012/03/29 尹 喜眞 II-V1-4 変更
 * @author 2026/02/10 竹村 昇丸 IV-V1-2-1 変更
 */
final class EquipStatCompareMouseAdapter extends MouseAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatCompareMouseAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(EquipStatCompareMouseAdapter.class);

    /**
     * 設備状態比較画面です。
     */
    private EquipStatCompareCL equipStatCompareCL = null;

    /**
     * コンテキストメニューです。
     */
    private BaseFilterPopupMenu menu = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipStatCompareCL 設備状態比較
     */
    EquipStatCompareMouseAdapter(EquipStatCompareCL newEquipStatCompareCL) {

        equipStatCompareCL = newEquipStatCompareCL;
        menu = createFilterPopupMenu(equipStatCompareCL);
    }


    /**
     * <p>[概 要] コンポーネント上でマウスがクリックされると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event マウスイベント
     */
    public void mouseClicked(MouseEvent event) {

        // マウスで右クリックされたとき
        // II-V1-4 変更行
        // if (event.getButton() == MouseEvent.BUTTON3) {
        if (event.getButton() == MouseEvent.BUTTON3 || event.getButton() == MouseEvent.BUTTON1) {

            //IV-V1-2-1 変更開始
            //if (event.getComponent() instanceof BaseTable) {
            //    BaseTable table = (BaseTable) event.getComponent();
            if (event.getComponent() instanceof BaseTable) {
                BaseTable table = (BaseTable) event.getComponent();
                // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
                //JCCellPosition cp = table.XYToCell(event.getX(), event.getY());
                Point pt = event.getPoint();
                //int cpRow = cp.row;
                int cpRow = table.rowAtPoint(pt);
                //int cpColumn = cp.column;
                int cpColumn = table.columnAtPoint(pt);
            //IV-V1-2-1 変更終了
                //IV-V1-2-1 削除開始
                //if (JCTableEnum.NOTFOUND == cpRow
                //    || JCTableEnum.NOTFOUND == cpColumn) {
                    //return;
                //}
                //IV-V1-2-1 削除終了

                // テーブルからデータソースを取得
                //IV-V1-2-1 削除開始
                //BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getDataSource();

                // マウスで右クリックされたテーブル行のインスタンスを取得
                // IBaseTableRow tableRow = tableDataModel.getTableRow(cpRow);
                // // 行が所属する行グループを取得
                // IBaseTableRowGroup group = tableRow.getTableRowGroup();
                // if (group != null && group instanceof EquipStatCompareTableRow) {
                //   //IV-V1-2-1 追加行
                //   table.setSelection(group);

                //     EquipStatCompareTableRow equipStatCompareTableRow =
                //         (EquipStatCompareTableRow) group;
                //     // 対象オブジェクトを作成
                //     EquipStatCompareFilterMenuTarget target =
                //         new EquipStatCompareFilterMenuTarget(equipStatCompareTableRow);
                //     // コンテキストメニューを表示
                //     menu.show(target, table, event.getX(), event.getY());
                // }
                //IV-V1-2-1 削除終了
                if(cpRow < table.getRowCount() && cpRow >= 0 &&
                       cpColumn < table.getColumnCount() && cpColumn >= 0) {
                    List tableData = table.getSnapShotGroupRowList();
                    ArrayList<IBaseTableRow> tableViewData = new ArrayList<>();
                    int rowCount = 0;
                    for (int viewRowGroupCount = 0; viewRowGroupCount < tableData.size(); viewRowGroupCount++){
                        EquipStatCompareTableRow viewGroup = (EquipStatCompareTableRow) tableData.get(viewRowGroupCount);
                        rowCount = viewGroup.getGroupRowCount();
                        for (int rowNum = 0; rowNum < rowCount; rowNum++) {
                            IBaseTableRow tableViewRow = viewGroup.getTableRow(rowNum);
                            if (!tableViewRow.isHidden()) {
                                tableViewData.add(tableViewRow);
                            }
                        }
                    }
                
                    // マウスでクリックされたテーブル行のインスタンスを取得
                    IBaseTableRow tableRow = (IBaseTableRow) tableViewData.get(cpRow);
                    // 選択行のカウントを行グループの１行目に合わせる
                    if (!(tableRow.getGroupRowIndex() == 0)) {
                        cpRow = cpRow - (tableRow.getGroupRowIndex());
                    }
                    // 行が所属する行グループを取得
                    EquipStatCompareTableRow group = (EquipStatCompareTableRow) tableRow.getTableRowGroup();
                    EquipStatCompareFilterMenuTarget target =
                    new EquipStatCompareFilterMenuTarget(group);
                    table.setSelectionFilter(group,cpRow);
                    JScrollPane equipStatCompareSPane = equipStatCompareCL.getSPane();
                    equipStatCompareSPane.setViewportView(table);
                    // コンテキストメニューを表示
                    if (event.getModifiers() == MouseEvent.BUTTON3_MASK) {
                    menu.show(target, table, event.getX(), event.getY());
                    }
                }
            }
        }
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
     * </UL></p>
     * <p>[備 考] 特にありません。</p>
     * @param equipStatCompareCL 設備状態比較画面
     * @return 汎用フィルタポップアップメニュー
     */
    private static BaseFilterPopupMenu createFilterPopupMenu(EquipStatCompareCL equipStatCompareCL) {

        BaseFilterPopupMenu filterPopupMenu = new BaseFilterPopupMenu();

        // 「連絡・配信」
        //CWK2-0304PT2 修正開始
//        filterPopupMenu
//            .addFilterPopupMenuItemCreator(new ContactListFilterPopupMenuItemCreator());
        // IV-V1-2-1 削除開始
        //filterPopupMenu
        //    .addFilterPopupMenuItemCreator(new ContactListFilterPopupMenuItemCreator(equipStatCompareCL));
        // IV-V1-2-1 削除終了
        //CWK2-0304PT2 修正終了

        // 「イベント履歴」
        filterPopupMenu
            .addFilterPopupMenuItemCreator(new EventHistorySrchFilterPopupMenuItemCreator(equipStatCompareCL));

        return filterPopupMenu;
    }


    /**
     * <p>[概 要] マウスがクリックされた対象です。</p>
     * <p>[詳 細] マウスクリックされた設備状態比較画面「テーブル」の行が対象となります。
     * 「テーブル」の行をラップしています。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 原口 雅則
     */
    private final class EquipStatCompareFilterMenuTarget implements
        IContactListFilterMenuTarget, IEventHistoryFilterMenuTarget {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: EquipStatCompareMouseAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * マウスクリックされた設備状態比較画面「テーブル」の行です。
         */
        private EquipStatCompareTableRow tableRow;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newTableRow マウスクリックされた設備状態比較画面「テーブル」の行
         */
        private EquipStatCompareFilterMenuTarget(
            EquipStatCompareTableRow newTableRow) {

            tableRow = newTableRow;
        }

        /**
         * <p>[概 要] 連絡先一覧画面引渡しパラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param renrakuKbn 連絡先区分ＣＤ
         * @return 連絡先一覧画面引渡しパラメータ
         */
        public ContactListCP getContactListCP(int renrakuKbn) {

            // 連絡先一覧画面引渡しパラメータを作成
            ContactListCP contactListCP = new ContactListCP();

            // 東西ＯＰＣ識別ＣＤ
            contactListCP.setOpcSbtCd(equipStatCompareCL.getEquipStatCompareCP().getOpcSbtCd());
            // 対応基本ＩＤ   （未設定）
            // ブロック支店ＣＤ
            contactListCP.setSitenCd(equipStatCompareCL.getEquipStatCompareCP().getSitenCd());
            // 県域支店ＣＤ
            contactListCP.setEigyoCd(equipStatCompareCL.getEquipStatCompareCP().getEigyoCd());
            // サービスセンタＣＤ
            contactListCP.setScCd(equipStatCompareCL.getEquipStatCompareCP().getScCd());
            // ビルＩＤ
            contactListCP.setBillId(equipStatCompareCL.getEquipStatCompareCP().getBillId());
            // 警報ＩＤ （未設定）
            // 起動元画面ＩＤ  「設備状態比較」画面の画面ＩＤ
            contactListCP.setGamenId(EquipStatCompareCL.FUNCTION_ID);
            // 添付ファイル数（未設定）
            // PC画面出力用帳票出力イメージXML（未設定）
            // i-mode出力用帳票出力イメージXML（未設定）
            // PC画面出力用XSLTファイル名（未設定）
            // i-mode出力用XSLTファイル名（未設定）
            // 添付ファイル（未設定）
            // 連絡先区分ＣＤ
            contactListCP.setRenrakuKbn(renrakuKbn);

            return contactListCP;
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

            // 連絡先一覧画面引渡しパラメータを作成
            ContactListCP contactListCP = getContactListCP(RenrakuKbnCdConstants.CUSTOMER);

            return contactListCP;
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

            // 連絡先一覧画面引渡しパラメータを作成
            ContactListCP contactListCP = getContactListCP(RenrakuKbnCdConstants.CUSTOMER);

            // 選択行の表示装置情報を取得
            EquipInfoGetRsltBO equipInfo = tableRow.getEquipInfoGetRsltBO();

            // 設置フロアＣＤ
            contactListCP.setFloorCd(equipInfo.getFloorCd());
            // 監視装置ＩＤ
            contactListCP.setSotiId(equipInfo.getSotiId());
            // 号器
            contactListCP.setGoki(equipInfo.getGoki());

            return contactListCP;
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

            // 連絡先一覧画面引渡しパラメータを作成
            ContactListCP contactListCP = getContactListCP(RenrakuKbnCdConstants.NTTFFE_ORGANIZATION);

            return contactListCP;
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

            // 連絡先一覧画面引渡しパラメータを作成
            ContactListCP contactListCP = getContactListCP(RenrakuKbnCdConstants.EPC);

            return contactListCP;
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

            // 連絡先一覧画面引渡しパラメータを作成
            ContactListCP contactListCP = getContactListCP(RenrakuKbnCdConstants.MAKER);

            // 選択行の表示装置情報を取得
            EquipInfoGetRsltBO equipInfo = tableRow.getEquipInfoGetRsltBO();

            // 設置フロアＣＤ
            contactListCP.setFloorCd(equipInfo.getFloorCd());
            // 監視装置ＩＤ
            contactListCP.setSotiId(equipInfo.getSotiId());
            // 号器
            contactListCP.setGoki(equipInfo.getGoki());

            return contactListCP;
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

            // 連絡先一覧画面引渡しパラメータを作成
            ContactListCP contactListCP = getContactListCP(RenrakuKbnCdConstants.SUPPLIER);

            return contactListCP;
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

            // 連絡先一覧画面引渡しパラメータを作成
            ContactListCP contactListCP = getContactListCP(RenrakuKbnCdConstants.BILL);

            return contactListCP;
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

            // 連絡先一覧画面引渡しパラメータを作成
            ContactListCP contactListCP = getContactListCP(RenrakuKbnCdConstants.OTHER);

            return contactListCP;
        }

        /**
         * <p>[概 要] イベント履歴検索条件設定機能の画面間遷移パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return イベント履歴検索条件設定機能の画面間遷移パラメータ
         */
        public EventHistorySrchCP getEventHistorySrchCP() {

            // イベント履歴検索条件設定機能の画面間遷移パラメータ
            EventHistorySrchCP eventHistorySrchCP = new EventHistorySrchCP();

            // 東西ＯＰＣ識別ＣＤ
            eventHistorySrchCP.setWeOpcFlg(equipStatCompareCL.getEquipStatCompareCP().getOpcSbtCd());
            // 画面フラグ    （未設定）
            // 対応基本ＩＤ   （未設定）
            // ブロック支店ＣＤ
            eventHistorySrchCP.setSitenCd(equipStatCompareCL.getEquipStatCompareCP().getSitenCd());
            // 県域支店ＣＤ
            eventHistorySrchCP.setEigyoCd(equipStatCompareCL.getEquipStatCompareCP().getEigyoCd());
            // サービスセンタＣＤ
            eventHistorySrchCP.setScCd(equipStatCompareCL.getEquipStatCompareCP().getScCd());
            // ビルＩＤ
            eventHistorySrchCP.setBillId(equipStatCompareCL.getEquipStatCompareCP().getBillId());

            return eventHistorySrchCP;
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
         * <p>[概 要] イベント履歴検索条件設定機能の画面間遷移パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return イベント履歴検索条件設定機能の画面間遷移パラメータ
         */
        public EventHistorySrchCP getEventHistorySrchCpOfBill() {

            // イベント履歴検索条件設定機能の画面間遷移パラメータ
            EventHistorySrchCP eventHistorySrchCP = getEventHistorySrchCP();

            if (MHH.isDebug()) {
                MHH.debug("イベント履歴検索条件設定画面引渡パラメータ（ビル）：" + eventHistorySrchCP);
            }
            return eventHistorySrchCP;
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
         * <p>[概 要] イベント履歴検索条件設定機能の画面間遷移パラメータを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return イベント履歴検索条件設定機能の画面間遷移パラメータ
         */
        public EventHistorySrchCP getEventHistorySrchCpOfEquip() {

            // イベント履歴検索条件設定機能の画面間遷移パラメータ
            EventHistorySrchCP eventHistorySrchCP = getEventHistorySrchCP();

            // 選択行の表示装置情報を取得
            EquipInfoGetRsltBO equipInfo = tableRow.getEquipInfoGetRsltBO();

            // 設置フロアＣＤ
            eventHistorySrchCP.setFloorCd(equipInfo.getFloorCd());
            // 監視装置ＩＤ
            eventHistorySrchCP.setSotiId(equipInfo.getSotiId());
            // 装置群ＣＤ
            eventHistorySrchCP.setSotignCd(equipInfo.getSotignCd());
            // 資産管理会社ＣＤ
            eventHistorySrchCP.setSisnkaiCd(equipInfo.getSisnkaiCd());
            // 資産管理事業所ＣＤ
            eventHistorySrchCP.setSisnjgshCd(equipInfo.getSisnjgshCd());

            if (MHH.isDebug()) {
                MHH.debug("イベント履歴検索条件設定画面引渡パラメータ（設備）：" + eventHistorySrchCP);
            }
            return eventHistorySrchCP;
        }
    }


    /**
     * <p>[概 要] データモデルアダプタを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データモデルアダプタ
     */
    // IV-V1-2-1 削除開始
    //TableDataAdapter createTableDataListener() {

        //return new TableDataAdapter(menu);
    //}
    // IV-V1-2-1 削除終了
}

/**
 * <p>[概 要] データモデルアダプタです。</p>
 * <p>[詳 細] 設備状態比較画面の「テーブル」のデータモデルが変更された時にポップアップメニューが表示されていた場合
 * そのポップアップメニューを非表示にします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2026/02/10 IV-V1-2-1 対応。
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2026/02/10 竹村 昇丸 IV-V1-2-1 変更
 */

// IV-V1-2-1 削除開始
//class TableDataAdapter implements JCTableDataListener {

    /**
     * 履歴情報格納変数です。
     */
    //private static final String rcsid = "$Id: EquipStatCompareMouseAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * コンテキストメニューです。
     */
    //private BaseFilterPopupMenu menu = null;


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
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableDataEvent テーブルデータイベント
     */
    //public void dataChanged(JCTableDataEvent tableDataEvent) {

        // テーブルのデータが変更されたときにポップアップを表示している行と現在表示している行が
        // 同じとは限らないのでテーブルのデータが変更されたときはポップアップメニューを消去する。

        //if (menu != null && menu.isVisible()) {
            //menu.setVisible(false);
        //}
    //}
//}
// IV-V1-2-1 削除終了

/*
 * $Log: EquipStatCompareMouseAdapter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
