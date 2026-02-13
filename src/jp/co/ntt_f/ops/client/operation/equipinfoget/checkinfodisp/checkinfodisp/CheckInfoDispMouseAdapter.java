package jp.co.ntt_f.ops.client.operation.equipinfoget.checkinfodisp.checkinfodisp;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowEvent;
import java.awt.event.WindowFocusListener;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFilterPopupMenu;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCP;
// IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListFilterPopupMenuItemCreator;
// IV-V1-2-1 削除終了
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.IContactListFilterMenuTarget;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCP;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.IEventHistoryFilterMenuTarget;
import jp.co.ntt_f.ops.common.constants.RenrakuKbnCdConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.SubordntCheckInfo;
//import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.SubordntCheckInfo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 診断情報表示「画面」マウスアダプタです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/07/11 CWK2-0306PT2 対応</p>
 * <p>[履 歴] 2006/08/24 CWK2-0115MA 対応</p>
 * <p>[履 歴] 2007/01/23 v2_2-22 変更</p>
 * <p>[履 歴] 2007/02/22 CW22-0041 SI 修正</p>
 * <p>[履 歴] 2010/12/03 v4-02 対応</p>
 * <p>[履 歴] 2026/02/13 IV-V1-2-1 変更</p>
 * <p>Copyright(c) 2005,2026 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆 初版
 * @author 2006/07/11 伊藤 正顕 CWK2-0306 PT2 故障修正
 * @author 2006/08/24 瀧宮 善正 CWK2-0115 MA 故障対応
 * @author 2007/01/23 野崎 啓史 v2_2-22 変更
 * @author 2007/02/22 野崎 啓史 CW22-0041 SI 修正
 * @author 2010/12/03 宋   正訓 v4-02 対応
 * @author 2026/02/13 竹村 昇丸 IV-V1-2-1 変更
 */
final class CheckInfoDispMouseAdapter extends MouseAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoDispMouseAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(CheckInfoDispMouseAdapter.class);

    /**
     * 診断情報表示画面です。
     */
    private final CheckInfoDispCL checkInfoDispCL;

    /**
     * コンテキストメニューです。
     */
    private final BaseFilterPopupMenu menu;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCheckInfoDispCL 診断情報表示画面
     */
    CheckInfoDispMouseAdapter(CheckInfoDispCL newCheckInfoDispCL) {

        checkInfoDispCL = newCheckInfoDispCL;
        menu = createFilterPopupMenu(checkInfoDispCL);
        checkInfoDispCL.addWindowFocusListener(new WindowFocusAdapter(menu));
    }

    /**
     * <p>[概 要] コンポーネント上でマウスがクリックされると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event マウスイベント
     */
    public void mouseClicked(MouseEvent event) {

        if (event.getButton() == MouseEvent.BUTTON3) {
            // マウスで右クリックされた場合

            CheckInfoDispComboBoxItem selection = checkInfoDispCL
                .getSelectedComboBoxItem();
            if (selection != null && selection.getSubordntCheckInfo() != null) {
                // コンボボックスの選択がある場合

                CheckInfoDispFilterMenuTarget target = new CheckInfoDispFilterMenuTarget(
                    //v2_2-22 変更行
                    //checkInfoDispCL.getCheckInfoDispReqCP(), selection);
                    checkInfoDispCL.getCheckInfoDispReqCP(), selection, checkInfoDispCL.subordntCheckInfo);
                // コンテキストメニューを表示
                menu.show(target, event.getComponent(), event.getX(), event
                    .getY());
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
     * @param checkInfoDispCL 診断情報表示画面
     * @return 汎用フィルタポップアップメニュー
     */
    private static BaseFilterPopupMenu createFilterPopupMenu(CheckInfoDispCL checkInfoDispCL) {

        BaseFilterPopupMenu filterPopupMenu = new BaseFilterPopupMenu();
        
        // 「連絡・配信」
        //           →連絡先一覧「画面」
    	// IV-V1-2-1 削除開始
        //filterPopupMenu
        //    .addFilterPopupMenuItemCreator(new ContactListFilterPopupMenuItemCreator(checkInfoDispCL));
        // IV-V1-2-1 削除終了
        // 「イベント履歴」
        //           →イベント履歴検索設定「画面」
        filterPopupMenu
            .addFilterPopupMenuItemCreator(new EventHistorySrchFilterPopupMenuItemCreator(checkInfoDispCL));
        return filterPopupMenu;
    }

    /**
     * <p>[概 要] マウスがクリックされた対象です。</p>
     * <p>[詳 細] マウスクリックされた診断情報表示「画面」が対象となります。
     *            「画面」にある選択されているコンボボックスアイテムをラップしています。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 福井 紀隆
     */
    private static final class CheckInfoDispFilterMenuTarget implements
        IContactListFilterMenuTarget, IEventHistoryFilterMenuTarget {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: CheckInfoDispMouseAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * 診断情報表示画面受取パラメータです。
         */
        private final ICheckInfoDispCP checkInfoDispCP;

        /**
         * 選択状態のコンボボックスアイテムです。
         */
        private final CheckInfoDispComboBoxItem selection;

        /**
         * XML文字列です。
         */
        private String xmlForPrint;

        /**
         * コンテキストメニューの「連絡・配信」が表示可能かどうかのフラグです。
         */
        private final boolean isVisbleContactList;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] 2007/02/03 v2_2-22 変更</p>
         * @param newCheckInfoDispCP 診断情報表示画面受取パラメータ
         * @param newSelection 選択状態のコンボボックスアイテム
         * @param subInfo 従属診断情報
         */
        private CheckInfoDispFilterMenuTarget(
            ICheckInfoDispCP newCheckInfoDispCP,
            CheckInfoDispComboBoxItem newSelection,
            SubordntCheckInfo[] subInfo) {

            checkInfoDispCP = newCheckInfoDispCP;
            selection = newSelection;
            isVisbleContactList = canShowContactList(subInfo);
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

            //v2_2-22 削除開始
            //SubordntCheckInfo subordntCheckInfo = selection
            //    .getSubordntCheckInfo();
            //v2_2-22 削除終了
            ContactListCP contactListCP = createContactListCP(RenrakuKbnCdConstants.CUSTOMER);
            //v2_2-22 変更開始
            //contactListCP.setSotiId(subordntCheckInfo.getKoSotiId());
            //contactListCP.setGoki(subordntCheckInfo.getGoki());
            //// 設置フロアCD
            //contactListCP.setFloorCd(subordntCheckInfo.getFloorCd());
            contactListCP.setSotiId(getSotiId());
            contactListCP.setGoki(checkInfoDispCP.getGoki());
            contactListCP.setFloorCd(checkInfoDispCP.getFloorCd());
            //v2_2-22 変更終了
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

            //v2_2-22 削除開始
            //SubordntCheckInfo subordntCheckInfo = selection
            //    .getSubordntCheckInfo();
            //v2_2-22 削除終了
            ContactListCP contactListCP = createContactListCP(RenrakuKbnCdConstants.MAKER);
            //v2_2-22 変更開始
            //contactListCP.setSotiId(subordntCheckInfo.getKoSotiId());
            //contactListCP.setGoki(subordntCheckInfo.getGoki());
            //// 設置フロアCD
            //contactListCP.setFloorCd(subordntCheckInfo.getFloorCd());
            contactListCP.setSotiId(getSotiId());
            contactListCP.setGoki(checkInfoDispCP.getGoki());
            contactListCP.setFloorCd(checkInfoDispCP.getFloorCd());
            //v2_2-22 変更終了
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

            EventHistorySrchCP eventHistorySrchCP = createEventHistorySrchCP();
            //v2_2-22 変更開始
            //SubordntCheckInfo subordntCheckInfo = selection
            //    .getSubordntCheckInfo();
            //eventHistorySrchCP.setSotiId(subordntCheckInfo.getKoSotiId());
            //eventHistorySrchCP.setSisnkaiCd(subordntCheckInfo.getSisnkaiCd());
            //eventHistorySrchCP.setSisnjgshCd(subordntCheckInfo.getSisnjgshCd());
            //eventHistorySrchCP.setFloorCd(subordntCheckInfo.getFloorCd());
            eventHistorySrchCP.setSotiId(getSotiId());
            eventHistorySrchCP.setSisnkaiCd(checkInfoDispCP.getSisnkaiCd());
            eventHistorySrchCP.setSisnjgshCd(checkInfoDispCP.getSisnjgshCd());
            eventHistorySrchCP.setFloorCd(checkInfoDispCP.getFloorCd());
            //v2_2-22 変更終了
            if (MHH.isDebug()) {
                MHH.debug("「イベント履歴」→「設備」画面間パラメータ：" + eventHistorySrchCP);
            }
            return eventHistorySrchCP;
        }

        /**
         * <p>[概 要] コンテキストメニューの「連絡・配信」が表示可能かどうか判定しその結果を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] 2007/02/03 v2_2-22 変更</p>
         * @param subordntCheckInfo 従属診断情報
         * @return 表示可能な場合は true そうでない場合は false
         */
        private boolean canShowContactList(SubordntCheckInfo[] subordntCheckInfo) {

            ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();
            if (!clientCommonInfo.isCustomerUser()) {
                try {
                    //v2_2-22 変更開始
                    //xmlForPrint = CheckInfoDispXMLHelper
                    //    .toCheckInfoDispXML(selection);

                    //CW22-0041SI 削除行
                    //SubordntCheckInfo subInfo = selection.getSubordntCheckInfo();
                    String textEquipGoki = CheckInfoDispCL.createEquipGokiText(
                            checkInfoDispCP.getSotNm1(), checkInfoDispCP.getSotNm2(), checkInfoDispCP.getGoki());

                    //CW22-0041SI 修正開始
                    //if (CheckInfoDispCL.ALL_SELECT.equals(subInfo.getSotNm1())) {
                    //    xmlForPrint = CheckInfoDispXMLHelper.toCheckInfoDispXML(
                    //            subordntCheckInfo, checkInfoDispCP, textEquipGoki);
                    //} else {
                    //    xmlForPrint = CheckInfoDispXMLHelper.toCheckInfoDispXML(
                    //            selection.getSubordntCheckInfo(), selection.getShindan2(), checkInfoDispCP,
                    //            textEquipGoki, selection.toString(), true);
                    //}
                    xmlForPrint = CheckInfoDispXMLHelper.toCheckInfoDispXML(subordntCheckInfo, checkInfoDispCP,
                            textEquipGoki, selection);
                    //CW22-0041SI 修正終了
                    //v2_2-22 変更終了
                } catch (Exception e) {
                    // システム異常ログを出力
                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setExecutorName(CheckInfoDispCL.FUNCTION_NAME);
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
         * <p>[概 要] イベント履歴検索条件設定機能の画面間遷移パラメータを
         *            作成しビル情報までを設定したパラメータを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return イベント履歴検索条件設定機能の画面間遷移パラメータ
         */
        private EventHistorySrchCP createEventHistorySrchCP() {

            //v2_2-22 削除開始
            //SubordntCheckInfo subordntCheckInfo = selection
            //    .getSubordntCheckInfo();
            //v2_2-22 削除終了
            // イベント履歴検索条件設定機能の画面間遷移パラメータ
            EventHistorySrchCP eventHistorySrchCP = new EventHistorySrchCP();

            // 東西ＯＰＣ識別ＣＤ
            eventHistorySrchCP.setWeOpcFlg(checkInfoDispCP.getOpssbtCd());
            // 画面フラグ    （未設定）
            // 対応基本ＩＤ   （未設定）
            //v2_2-22 変更開始
            //// ブロック支店ＣＤ
            //eventHistorySrchCP.setSitenCd(subordntCheckInfo.getSitenCd());
            //// 県域支店ＣＤ
            //eventHistorySrchCP.setEigyoCd(subordntCheckInfo.getEigyoCd());
            //// サービスセンタＣＤ
            //eventHistorySrchCP.setScCd(subordntCheckInfo.getScCd());
            //// ビルＩＤ
            //eventHistorySrchCP.setBillId(subordntCheckInfo.getBillId());

            // ブロック支店ＣＤ
            eventHistorySrchCP.setSitenCd(checkInfoDispCP.getSitenCd());
            // 県域支店ＣＤ
            eventHistorySrchCP.setEigyoCd(checkInfoDispCP.getEigyoCd());
            // サービスセンタＣＤ
            eventHistorySrchCP.setScCd(checkInfoDispCP.getScCd());
            // ビルＩＤ
            eventHistorySrchCP.setBillId(checkInfoDispCP.getBillId());
            //v2_2-22 変更終了
            return eventHistorySrchCP;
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

            //v2_2-22 削除開始
            //SubordntCheckInfo subordntCheckInfo = selection
            //    .getSubordntCheckInfo();
            //v2_2-22 削除終了
            // 連絡先一覧画面引渡しパラメータ
            ContactListCP contactListCP = new ContactListCP();
            contactListCP.setOpcSbtCd(checkInfoDispCP.getOpssbtCd());
            //v2_2-22 変更開始
            //contactListCP.setSitenCd(subordntCheckInfo.getSitenCd());
            //contactListCP.setEigyoCd(subordntCheckInfo.getEigyoCd());
            //contactListCP.setScCd(subordntCheckInfo.getScCd());
            //contactListCP.setBillId(subordntCheckInfo.getBillId());
            contactListCP.setSitenCd(checkInfoDispCP.getSitenCd());
            contactListCP.setEigyoCd(checkInfoDispCP.getEigyoCd());
            contactListCP.setScCd(checkInfoDispCP.getScCd());
            contactListCP.setBillId(checkInfoDispCP.getBillId());
            //v2_2-22 変更終了
            contactListCP.setGamenId(CheckInfoDispCL.FUNCTION_ID);
            contactListCP.setPcImageXml(xmlForPrint);
            //v4-02 修正開始
            //contactListCP.setPcXsltFileNm("CheckInfoDisp.xsl");
            contactListCP.setPcXsltFileNm("MailCheckInfoDisp.xsl");
            //v4-02 修正終了
            contactListCP.setRenrakuKbn(renrakuKbn);
            return contactListCP;
        }

        /**
         * <p>[概 要] 監視装置IDを取得します。</p>
         * <p>[詳 細] 子監視装置IDが未設定の場合は監視装置ID、
         *            子監視装置IDが設定されている場合は子監視装置IDを返します。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] 2007/01/23 v2_2-22 変更</p>
         * @return 監視装置ID
         */
        private String getSotiId() {
            String koSotiId = checkInfoDispCP.getKoSotiId();
            if (koSotiId != null) {
                return koSotiId;
            } else {
                return checkInfoDispCP.getSotiId();
            }
        }
    }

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
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
class WindowFocusAdapter implements WindowFocusListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoDispMouseAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
/*
 * $Log: CheckInfoDispMouseAdapter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */