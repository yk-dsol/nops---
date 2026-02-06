package jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist;

import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;

/**
 * <p>[概 要] ポップアップ表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public interface IContactListFilterMenuTarget extends IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IContactListFilterMenuTarget.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] お客様連絡（ビル）の表示可能フラグを返します。</p>
     * <p>[詳 細] フレームの表示判定ロジックを組み込んでください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示 可／不可フラグ
     */
    boolean canVisibleCustomerBill();

    /**
     * <p>[概 要] 次画面への画面間パラメータを返します。</p>
     * <p>[詳 細] 連絡先区分は「お客様（ビル）」を設定します。</p>
     * <p>[備 考] 制御系画面からの呼び出しの場合は、ContactListCPを返却してください。<br>
     * 監視系画面からの呼び出しの場合は、CustContactListOfBillCPを返却してください。</p>
     * @return 画面間パラメータ
     * @see ContactListCP
     * @see jp.co.ntt_f.ops.client.support.support.supportcontact.custcontactlistofbill.CustContactListOfBillCP
     */
    Object getCustomerBillCP();

    /**
     * <p>[概 要] お客様連絡（設備）の表示可能フラグを返します。</p>
     * <p>[詳 細] フレームの表示判定ロジックを組み込んでください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示 可／不可フラグ
     */
    boolean canVisibleCustomerEquip();

    /**
     * <p>[概 要] 次画面への画面間パラメータを返します。</p>
     * <p>[詳 細] 連絡先区分は「お客様（設備）」を設定します。</p>
     * <p>[備 考] 制御系画面からの呼び出しの場合は、ContactListCPを返却してください。<br>
     * 監視系画面からの呼び出しの場合は、CustContactListOfEquipCPを返却してください。</p>
     * @return 画面間パラメータ
     * @see ContactListCP
     * @see jp.co.ntt_f.ops.client.support.support.supportcontact.custcontactlistofequip.CustContactListOfEquipCP
     */
    Object getCustomerEquipCP();

    /**
     * <p>[概 要] NTT-F/FEの表示可能フラグを返します。</p>
     * <p>[詳 細] フレームの表示判定ロジックを組み込んでください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示 可／不可フラグ
     */
    boolean canVisibleNttFFe();

    /**
     * <p>[概 要] 次画面への画面間パラメータを返します。</p>
     * <p>[詳 細] 連絡先区分は「NTT-F/FE」を設定します。</p>
     * <p>[備 考] 制御系画面からの呼び出しの場合は、ContactListCPを返却してください。<br>
     * 監視系画面からの呼び出しの場合は、NTTFFEContactListCPを返却してください。</p>
     * @return 画面間パラメータ
     * @see ContactListCP
     * @see jp.co.ntt_f.ops.client.support.support.supportcontact.nttffecontactlist.NTTFFEContactListCP
     */
    Object getNttFFeCP();

    /**
     * <p>[概 要] 電力会社連絡の表示可能フラグを返します。</p>
     * <p>[詳 細] フレームの表示判定ロジックを組み込んでください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示 可／不可フラグ
     */
    boolean canVisibleEpc();

    /**
     * <p>[概 要] 次画面への画面間パラメータを返します。</p>
     * <p>[詳 細] 連絡先区分は「電力会社連絡」を設定します。</p>
     * <p>[備 考] 制御系画面からの呼び出しの場合は、ContactListCPを返却してください。<br>
     * 監視系画面からの呼び出しの場合は、EPCContactListInitCPを返却してください。</p>
     * @return 画面間パラメータ
     * @see ContactListCP
     * @see jp.co.ntt_f.ops.client.support.support.supportcontact.epccontactlist.EPCContactListInitCP
     */
    Object getEpcCP();

    /**
     * <p>[概 要] メーカの表示可能フラグを返します。</p>
     * <p>[詳 細] フレームの表示判定ロジックを組み込んでください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示 可／不可フラグ
     */
    boolean canVisibleMaker();

    /**
     * <p>[概 要] 次画面への画面間パラメータを返します。</p>
     * <p>[詳 細] 連絡先区分は「メーカ」を設定します。</p>
     * <p>[備 考] 制御系画面からの呼び出しの場合は、ContactListCPを返却してください。<br>
     * 監視系画面からの呼び出しの場合は、MakerContactListInitCPを返却してください。</p>
     * @return 画面間パラメータ
     * @see ContactListCP
     * @see jp.co.ntt_f.ops.client.support.support.supportcontact.makercontactlist.MakerContactListInitCP
     */
    Object getMakerCP();

    /**
     * <p>[概 要] 調達先の表示可能フラグを返します。</p>
     * <p>[詳 細] フレームの表示判定ロジックを組み込んでください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示 可／不可フラグ
     */
    boolean canVisibleSupplier();

    /**
     * <p>[概 要] 次画面への画面間パラメータを返します。</p>
     * <p>[詳 細] 連絡先区分は「調達先」を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面間パラメータ
     * @see ContactListCP
     */
    ContactListCP getSupplierCP();

    /**
     * <p>[概 要] ビルの表示可能フラグを返します。</p>
     * <p>[詳 細] フレームの表示判定ロジックを組み込んでください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示 可／不可フラグ
     */
    boolean canVisibleBill();

    /**
     * <p>[概 要] 次画面への画面間パラメータを返します。</p>
     * <p>[詳 細] 連絡先区分は「ビル」を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面間パラメータ
     * @see ContactListCP
     */
    ContactListCP getBillCP();

    /**
     * <p>[概 要] その他の表示可能フラグを返します。</p>
     * <p>[詳 細] フレームの表示判定ロジックを組み込んでください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示 可／不可フラグ
     */
    boolean canVisibleOther();

    /**
     * <p>[概 要] 次画面への画面間パラメータを返します。</p>
     * <p>[詳 細] 連絡先区分は「その他」を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面間パラメータ
     * @see ContactListCP
     */
    ContactListCP getOtherCP();
}

/*
 * $Log: IContactListFilterMenuTarget.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */