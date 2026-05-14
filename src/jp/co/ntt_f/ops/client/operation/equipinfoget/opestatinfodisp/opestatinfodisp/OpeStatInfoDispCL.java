package jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfodisp;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Timer;
import javax.swing.BorderFactory;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;
import javax.swing.border.BevelBorder;
import javax.swing.JScrollPane;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.base.util.misc.UserInfoUtil;
import jp.co.ntt_f.ops.client.operation.base.AbstractOperationFrame;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFilterPopupMenu;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.base.util.XsltHelper;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.common.util.misc.FileNameMaker;
import jp.co.ntt_f.ops.client.common.util.misc.HtmlUtil;
import jp.co.ntt_f.ops.client.common.gui.menu.BilInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.BilInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.ComknowRgltInfoCP;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.common.gui.menu.ComknowRgltInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.EquipInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.EquipInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.gui.menu.IBilInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IBilInfoFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.IEquipInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IEquipInfoFilterMenuTarget;
// III-V1-5-11 追加行
import jp.co.ntt_f.ops.client.common.gui.menu.IExternalSystemUrlCallBack;
import jp.co.ntt_f.ops.client.common.gui.menu.IComknowRgltInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IComknowRgltInfoFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.IWorkPlanListDispCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IWorkPlanListDispFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.gui.menu.WorkPlanListDispCP;
// III-V1-5-10 削除行
//import jp.co.ntt_f.ops.client.common.gui.menu.WorkPlanListDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.common.util.misc.SsoBrowserLauncher;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCP;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.IContactListFilterMenuTarget;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCP;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.IEventHistoryFilterMenuTarget;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
// III-V1-5-11 追加行
import jp.co.ntt_f.ops.message.cs.common.SsoBrowserGetOpcSbtCdReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.BilEquipInfoSrchRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoItemSrchRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoSrchRsltBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttf.sso.common.SSOConst;


/**
 * <p>[概 要] 運転状態情報表示画面です。</p>
 * <p>[詳 細] このクラスにコールバック機能はありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, JClass 6.5</p>
 * <p>[履 歴] 2005/11/18 CWK2-0078 PT 対応。<br>
 *            2006/02/24 CWK2-0089 SI3 対応。<br>
 *            2006/04/14 CWK2-0009 SP 対応。<br>
 *            2006/07/11 CWK2-0305 PT2 対応。<br>
 *            2006/09/08 CWK2-0132 MA 対応。<br>
 *            2010/12/03 v4-02 対応。<br>
 *            2017/05/26 III-V1-5-10 変更。<br>
 *            2017/12/18 III-V1-5-11 変更。<br>
 *            2026/02/10 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 鎌田 佳代子
 * @author 2006/02/24 伊藤 正顕 CWK2-0089 SI3 JTEST改善
 * @author 2006/03/14 伊藤 正顕 CWK2-0027 SI4 故障修正
 * @author 2006/04/14 伊藤 正顕 CWK2-0009 SP 故障修正
 * @author 2006/07/11 伊藤 正顕 CWK2-0305 PT2 故障修正
 * @author 2006/09/08 野崎 啓史 CWK2-0132 MA 故障対応
 * @author 2010/12/03 宋   正訓 v4-02 対応
 * @author 2017/05/26 鈴木 蒼也 III-V1-5-10 変更
 * @author 2017/12/18 陳 ろ III-V1-5-11 変更
 * @author 2026/02/10 竹村 昇丸 IV-V1-2-1 変更
 */
// III-V1-5-11 変更開始
//public final class OpeStatInfoDispCL extends AbstractOperationFrame implements
        //IContactListFilterMenuTarget, IEventHistoryFilterMenuTarget,
        //IBilInfoFilterMenuTarget, IEquipInfoFilterMenuTarget,
        //IWorkPlanListDispFilterMenuTarget, IComknowRgltInfoFilterMenuTarget {
public final class OpeStatInfoDispCL extends AbstractOperationFrame
        implements IContactListFilterMenuTarget, IEventHistoryFilterMenuTarget,
        IBilInfoFilterMenuTarget, IEquipInfoFilterMenuTarget,
        IWorkPlanListDispFilterMenuTarget, IComknowRgltInfoFilterMenuTarget,
        IExternalSystemUrlCallBack {
// III-V1-5-11 変更終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoDispCL.java,v 1.4 2017/06/06 04:48:41 soya.suzuki Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatInfoDispCL.class);

    /**
     * 機能ＩＤです。
     */
    static final String FUNCTION_ID = "C090200";

    /**
     * 機能名です。
     */
    static final String FUNCTION_NAME = "運転状態情報表示";

    /**
     * 機能ＩＤです。
     */
    static final String PROCESS_ID = "C0902";

    /**
     * XSLT ファイル（印刷用）名称です。
     */
    private static final String XSL_NAME = "OpeStatInfoDisp.xsl";

    //v4-02 追加開始
    /**
     * XSLT ファイル（メール用）名称です。
     */
    private static final String XSL_NAME_MAIL = "MailOpeStatInfoDisp.xsl";
    //v4-02 追加終了

    /**
     * 運転状態情報ラベル XSLT ファイル名称です。
     */
    private static final String LABEL_XSL_NAME = "LabelOpeStatInfoDisp.xsl";

    /**
     * 取得中のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CZ00019 = "CZ00019";

    /**
     * 取得中のメッセージに付与するパラメータです。
     */
    protected static final String[] MESSAGE_PARAM = {"運転状態情報"};

    /**
     * 処理例外の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    /**
     * ファイル出力失敗の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_OUTPUT_EXCEPTION = "CZ00112";

    /**
     * ブラウザ表示失敗の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_SHOWIE_EXCEPTION = "CZ00115";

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
    private static final String[] CONNECT_MESSAGE_PARAM = {"端末", "業務サーバ"};
    // III-V1-5-11 追加終了

    /**
     * 処理結果(該当データなし)です。
     */
    static final String PROCESS_RESULT_NODATA = "0001";

    /**
     * 処理結果(運転情報複数採取中)です。
     */
    static final String PROCESS_RESULT_PLURAL = "0002";

    /**
     * 処理結果(運転状態情報項目該当なし)です。
     */
    static final String PROCESS_RESULT_ITEM_NODATA = "0003";

    /**
     * 処理結果（監視エリア対象外）です。
     */
    static final String RESULT_OUTAREA = "0004";

    /**
     * 処理番号(FF)です。
     */
    static final String SHORINO_FF = "FF";

    /**
     * 閉じるボタンです。
     */
    private BaseButton buttonClose = null;

    /**
     * 印刷ボタンです。
     */
    private BaseButton buttonPrintOut = null;

    // IV-V1-2-1 削除開始
    ///**
    // * 運転状態情報画面です。
    // */
    //private OpeStatInfoDispCL opeStatInfoDispCL = this;
    // IV-V1-2-1 削除終了

    /**
     * 運転状態情報表示画面受取パラメータです。
     */
    private OpeStatInfoCP opeStatInfoCP = null;

    /**
     * 運転状態情報項目コンボボックスです。
     */
    private BaseComboBox comboBoxOpeStatInfoItem = null;

    /**
     * コンボボックスフラグです。
     */
    private boolean comboboxFlag = false;

    /**
     * コンテントペインです。
     */
    private BasePanel jContentPane = null;

    /**
     * ビルラベルです。
     */
    private BaseLabel labelBill = null;

    /**
     * 運転状態情報ラベルです。
     */
    private BaseLabel labelOpeStatInfo = null;

    /**
     * 県域ラベルです。
     */
    private BaseLabel labelEigyo = null;

    /**
     * 設備・号器ラベルです。
     */
    private BaseLabel labelEquipGoki = null;

    /**
     * フロアラベルです。
     */
    private BaseLabel labelFloor = null;

    /**
     * メッセージ表示欄です。
     */
    private BaseLabel labelMessage = null;

    /**
     * サービスセンタラベルです。
     */
    private BaseLabel labelSc = null;

    /**
     * 資産管理事業所ラベルです。
     */
    private BaseLabel labelSisnjgsh = null;

    /**
     * 資産管理会社ラベルです。
     */
    private BaseLabel labelSisnkai = null;

    /**
     * エリアラベルです。
     */
    private BaseLabel labelSiten = null;

    /**
     * 運転状態情報項目ラベルです。
     */
    private BaseLabel labelOpeStatInfoItem = null;

    /**
     * ビル情報パネルです。
     */
    private BasePanel panelBillInfo = null;

    /**
     * 設備情報パネルです。
     */
    private BasePanel panelEquipInfo = null;

    // IV-V1-2-1 削除開始
    ///**
    // * コンテキストメニューです。
    // */
    //private BaseFilterPopupMenu popup = null;
    // IV-V1-2-1 削除終了

    /**
     * ビルテキストフィールドです。
     */
    private BaseTextField textFieldBill = null;

    /**
     * 県域テキストフィールドです。
     */
    private BaseTextField textFieldEigyo = null;

    /**
     * フロアテキストフィールドです。
     */
    private BaseTextField textFieldFloor = null;

    /**
     * サービスセンタテキストフィールドです。
     */
    private BaseTextField textFieldSc = null;

    /**
     * 設備・号器テキストフィールドです。
     */
    private BaseTextField textFieldEquipGoki = null;

    /**
     * 資産管理事業所テキストフィールドです。
     */
    private BaseTextField textFieldSisnjgsh = null;

    /**
     * 資産管理会社テキストフィールドです。
     */
    private BaseTextField textFieldSisnkai = null;

    /**
     * エリアテキストフィールドです。
     */
    private BaseTextField textFieldSiten = null;

    /**
     * 運転状態情報パネルです。
     */
    private BasePanel panelOpeStatInfo = null;

    /**
     * 運転状態情報スクロールペインです。
     */
    private JScrollPane scrollPaneOpeStatInfo = null;

    /**
     * 運転状態取得間隔です。
     */
    private int opeStatGetInterval;

    /**
     * 運転状態情報項目取得の処理結果です。
     */
    private String itemGetProcessResult;

    /**
     * ビル・設備情報検索結果です。
     */
    private BilEquipInfoSrchRsltBO bilEquipInfoSrchRslt;

    /**
     * 運転状態情報項目検索結果です。
     */
    private OpeStatInfoItemSrchRsltBO opeStatInfoItemSrchRslt;

    /**
     * 運転状態グループＩＤです。
     */
    private long untngId;

    /**
     * 要求管理ＩＤです。
     */
    private long youkyukId;

    /**
     * 運転状態情報検索結果です。
     */
    private OpeStatInfoSrchRsltBO opeStatInfoSrchRslt;

    /**
     * 初期フラグです。
     */
    private boolean initFlg = true;

    /**
     * 運転状態情報再表示処理のタイマーです。
     */
    private Timer opeStatInfoRedispCtrlTimer = null;

    /**
     * 運転状態情報再表示処理タイマータスクです。
     */
    private OpeStatInfoRedispCtrlTimerTask opeStatInfoRedispCtrlTimerTask;

    /**
     * 運転状態情報項目コンボボックスの選択アイテムです。
     */
    private OpeStatInfoDispComboBoxItem selectedItem;

    /**
     * 運転状態情報XMLです。
     */
    private String opeStatInfoXML = "";

    /**
     * 連絡・配信画面間パラメータです。
     */
    private ContactListCP contactListCP = null;

    /**
     * イベント履歴画面間パラメータです。
     */
    private EventHistorySrchCP eventHistorySrchCP = null;

    /**
     * ビル情報(他システム)画面間パラメータです。
     */
    private BilInfoCP bilInfoCP = null;

    /**
     * 設備情報(他システム)画面間パラメータです。
     */
    private EquipInfoCP equipInfoCP = null;

    /**
     * 作業計画(他システム)画面間パラメータです。
     */
    private WorkPlanListDispCP workPlanListDispCP = null;

    /**
     * 周知連絡(他システム)画面間パラメータです。
     */
    private ComknowRgltInfoCP comknowRgltInfoCP = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] この機能はコンテキストメニューからのみ遷移するので
     *            可視性をデフォルトにしています。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatInfoDispCL() {

        //IV-V1-2-1 修正行
        //super(true, true, 765);
        super(true, true, 765 + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT);

        initialize();
    }


    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

        //CWK2-0027 SI4 修正開始
        //boolean timerStartFlg = false;
        //if (opeStatInfoRedispCtrlTimerTask != null) {
        //    timerStartFlg = true;
        //}

        // タイマー停止
        resetOpeStatInfoRedispCtrlTimerTask();
        //CWK2-0009SP 修正開始
        //opeStatInfoRedispCtrlTimer.cancel();
        if (opeStatInfoRedispCtrlTimer != null) {
            opeStatInfoRedispCtrlTimer.cancel();
        }
        //CWK2-0009SP 修正終了

        //if (timerStartFlg) {
            ScrEndCtrlEventThread eventThread = new ScrEndCtrlEventThread(this);
            eventThread.start();
        //}
        //CWK2-0027 SI4 修正終了

        this.dispose();
    }


    /**
     * <p>[概 要] ダイアログのボタンが押下されたときのアクションを行います。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {

        if (initFlg) {
            // 初期表示時のみ画面終了
            this.dispose();
        }
    }


    /**
     * <p>[概 要] 画面の初期要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void displayOpeStatInfoDisp() {

        ScrInitCtrlEventThread eventThread = new ScrInitCtrlEventThread(this);
        eventThread.start();
    }


    /**
     * <p>[概 要] 運転状態情報項目コンボボックスの選択変更処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedItem アイテム
     */
    void fireChangedOpeStatInfoItemComboboxItem(OpeStatInfoDispComboBoxItem newSelectedItem) {

        MHH.debug("今回選択アイテム " + newSelectedItem.getOpeStatInfoItem().toString());

        if (selectedItem != null) {

            MHH.debug("前回選択アイテム " + selectedItem.getOpeStatInfoItem().toString());

            String shoriNo = selectedItem.getOpeStatInfoItem().getShoriNo();
            String newShoriNo = newSelectedItem.getOpeStatInfoItem().getShoriNo();

            if (shoriNo.equals(newShoriNo)) {
                // 前回選択したアイテムと同じアイテムを選択した場合

                MHH.debug("前回と同じアイテムが選択された");
                // 処理を終了する
                return;
            }

            if (newShoriNo.equals(SHORINO_FF)) {
                // 選択したアイテムの処理番号が"FF"の場合
                MHH.debug("選択アイテムがFF");

                // 選択前のアイテムに戻す
                comboboxFlag = false;
                comboBoxOpeStatInfoItem.setSelectedItem(selectedItem);
                comboboxFlag = true;
                // 処理を終了する
                return;
            }
        }

        // 選択アイテムを保存
        selectedItem = newSelectedItem;
        comboBoxOpeStatInfoItem.setEnabled(false);

        OpeStatInfoItemChgCtrlEventThread eventThread
                    = new OpeStatInfoItemChgCtrlEventThread(this);
        eventThread.start();
    }


    /**
     * <p>[概 要] 画面引継ぎパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面引継ぎパラメータ
     */
    OpeStatInfoCP getOpeStatInfoCP() {

        return opeStatInfoCP;
    }


    /**
     * <p>[概 要] 選択状態のコンボボックスアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンボボックスアイテム
     */
    OpeStatInfoDispComboBoxItem getSelectedComboBoxItem() {

        return (OpeStatInfoDispComboBoxItem) this.comboBoxOpeStatInfoItem
                        .getSelectedItem();
    }


    /**
     * <p>[概 要] 運転状態情報表示画面受取パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCp 運転状態情報表示画面受取パラメータ
     */
    public void receiveParentParameter(OpeStatInfoCP newCp) {

        this.opeStatInfoCP = newCp;

        if (MHH.isDebug()) {
            MHH.debug("画面引継ぎパラメータ[" + opeStatInfoCP.toString() + "]");
        }
    }


    /**
     * <p>[概 要] メッセージパネル（ステータスパネル）へ表示する文字列を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newText メッセージパネル（ステータスパネル）へ表示する文字列
     */
    void setMessage(String newText) {

        if (newText != null) {
            labelMessage.setText(newText);
        } else {
            labelMessage.setText(MessageHandlerUtil.getMessage(
                    MESSAGE_ID_CZ00019, MESSAGE_PARAM));
        }
    }


    /**
     * <p>[概 要] 印刷ボタンのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void buttonPrintOutActionPerformed(ActionEvent event) {

        // xml → html 変換処理
        String html = null;
        try {
            html = XsltHelper.transform(opeStatInfoXML, XSL_NAME);
        } catch (Exception e) {
            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_OUTPUT_EXCEPTION);
            logHelper.setException(e);
            logHelper.writeLog();

            // ダイアログ表示
            BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
                (String) null, DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_SHOWIE_EXCEPTION);
            dialog.showDialog();
            return;
        }
        MHH.debug(html);

        // html ファイル出力処理
        FileOutputStream fos = null;
        String path = null;
        try {
            // ファイル名の取得
            String filename = FileNameMaker.makeHtmlFileName(FUNCTION_NAME);

            // ファイルを出力するディレクトリのチェック
            File f = new File(ClientCommonPathConstants.HTML_PATH);
            if (!f.exists()) {

                // ディレクトリが存在しなければ作成
                f.mkdirs();
                if (MHH.isDebug()) {
                    MHH.debug("ディレクトリを作成しました[" + f.getAbsolutePath() + "]");
                }
            }

            path = ClientCommonPathConstants.HTML_PATH
                + ClientUtil.FILE_SEPARATOR + filename;
            // FileOutputStream
            fos = new FileOutputStream(path);
            fos.write(html.getBytes());
        } catch (Exception e) {

            // エラーログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_OUTPUT_EXCEPTION);
            logHelper.setException(e);
            logHelper.writeLog();

            // ダイアログ表示
            BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
                (String) null, DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_SHOWIE_EXCEPTION);
            dialog.showDialog();
            return;

        } finally {
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException e) {
                    //CWK2-0089 SI3 追加開始
                    // エラーログを出力
                    ErrorLogHelper logHelper = new ErrorLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                    logHelper.setMessageId(MESSAGE_ID_OUTPUT_EXCEPTION);
                    logHelper.setException(e);
                    logHelper.writeLog();

                    // ダイアログ表示
                    BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
                        (String) null, DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_SHOWIE_EXCEPTION);
                    dialog.showDialog();
                    //CWK2-0089 SI3 追加終了
                }
            }
        }

        // ブラウザ表示処理
        if (path != null) {
            MHH.debug(path);
            try {
                HtmlUtil.showie(path);
            } catch (IOException e) {

                // エラーログを出力
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId((ClientCommonInfo.getInstance())
                    .getUserId());
                logHelper.setMessageId(MESSAGE_ID_SHOWIE_EXCEPTION);
                logHelper.setException(e);
                logHelper.writeLog();

                // ダイアログ表示
                BaseDialog dialog = BaseDialog.createDialog(this,
                    FUNCTION_NAME, (String) null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_SHOWIE_EXCEPTION);
                dialog.showDialog();
            }
        }

    }


    /**
     * <p>[概 要] 画面の情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    // IV-V1-2-1 削除開始
//    private void clearOpeStatInfoDisp() {
//
//        comboboxFlag = false;
//
//        this.textFieldSiten.setText(null);
//        this.textFieldEigyo.setText(null);
//        this.textFieldSc.setText(null);
//        this.textFieldBill.setText(null);
//        this.textFieldBill.setToolTipText(null);
//        this.textFieldFloor.setText(null);
//        this.textFieldEquipGoki.setText(null);
//        this.textFieldSisnkai.setText(null);
//        this.textFieldSisnjgsh.setText(null);
//        this.comboBoxOpeStatInfoItem.removeAllItems();
//        this.labelOpeStatInfo.setText(null);
//        this.labelMessage.setText(null);
//
//        comboboxFlag = true;
//    }
    // IV-V1-2-1 削除終了

    /**
     * <p>[概 要] コンポーネントの活性／非活性を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param enabledFlag 活性／非活性
     */
    void setEnabledComponent(boolean enabledFlag) {

        this.comboBoxOpeStatInfoItem.setEnabled(enabledFlag);
        this.buttonClose.setEnabled(enabledFlag);
        this.buttonPrintOut.setEnabled(enabledFlag);
        this.setEnabled(enabledFlag);
    }


    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    BaseButton getButtonClose() {

        if (buttonClose == null) {
            buttonClose = new BaseButton();
            buttonClose.setLocation(615, 225);
            buttonClose.setText("閉じる");
            buttonClose.addActionListener(new CloseButtonActionAdapter(this));
        }
        return buttonClose;
    }


    /**
     * <p>[概 要] 印刷ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 印刷ボタン
     */
    private BaseButton getButtonPrintOut() {

        if (buttonPrintOut == null) {
            buttonPrintOut = new BaseButton();
            buttonPrintOut.setLocation(10, 10);
            buttonPrintOut.setText("印刷");
            buttonPrintOut.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent event) {

                    buttonPrintOutActionPerformed(event);
                }
            });
        }
        return buttonPrintOut;
    }


    /**
     * <p>[概 要] 運転状態情報項目コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報項目コンボボックス
     */
    private BaseComboBox getComboBoxOpeStatInfoItem() {

        if (comboBoxOpeStatInfoItem == null) {
            comboBoxOpeStatInfoItem = new BaseComboBox();
            comboBoxOpeStatInfoItem.setBounds(130, 190, 260, 25);
            comboBoxOpeStatInfoItem.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    if (comboboxFlag) {
                        MHH.debug("アイテム選択変更");
                        fireChangedOpeStatInfoItemComboboxItem((OpeStatInfoDispComboBoxItem) comboBoxOpeStatInfoItem
                                        .getSelectedItem());
                    }
                }
            });
        }
        return comboBoxOpeStatInfoItem;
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

            labelOpeStatInfoItem = new BaseLabel();
            labelOpeStatInfoItem.setText("運転状態情報項目：");
            labelOpeStatInfoItem.setBounds(20, 190, 110, 25);

            labelMessage = new BaseLabel();
            labelMessage.setBounds(15, 490, 725, 25);
            labelMessage.setPreferredSize(new Dimension(725, 25));
            labelMessage.setText("");
            labelMessage.setBorder(BorderFactory.createBevelBorder(BevelBorder.LOWERED));

            jContentPane.add(getButtonPrintOut());
            jContentPane.add(getPanelBillInfo(), null);
            jContentPane.add(getPanelEquipInfo(), null);
            jContentPane.add(labelOpeStatInfoItem, null);
            jContentPane.add(getComboBoxOpeStatInfoItem(), null);
            jContentPane.add(getPanelOpeStatInfo(), null);
            jContentPane.add(labelMessage, null);

            //******* コンテントペインコンポーネントリスナー登録 *******//
            // コンテントペインコンポーネントリスナーを生成
            OpeStatInfoDispComponentAdapter cpca = new OpeStatInfoDispComponentAdapter(this);
            // 描画する領域の高さを設定
            cpca.setViewHeight(525);
            // ヘッダ区画の高さを設定
            cpca.setHeaderHeight(220);
            // リサイズコンポネント区画の最低描画の高さを設定
            cpca.setMinimumResizeHeight(45);
            // フッタ区画の高さを設定
            cpca.setFooterHeight(45);
            // リサイズと再配置するコンポーネントを登録
            cpca.addResizeComponent(getPanelOpeStatInfo());
            // 再配置するコンポーネントを登録(リサイズしない)
            cpca.addRelocationComponent(labelMessage);

            // コンテントペインコンポーネントリスナーを登録
            jContentPane.addComponentListener(cpca);
            //**********************************************************//

            // マウスリスナーを登録
            jContentPane.addMouseListener(new MouseAdapter() {

                public void mouseClicked(MouseEvent e) {

                    if (e.getButton() == MouseEvent.BUTTON3) {
                        // 右クリックのマウスイベント
                        mouseRightClickActnPerformed(e);
                    }
                }

            });

        }
        return jContentPane;
    }


    /**
     * <p>[概 要] 運転状態情報パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報パネル
     */
    BasePanel getPanelOpeStatInfo() {

        if (panelOpeStatInfo == null) {
            panelOpeStatInfo = new BasePanel();
            panelOpeStatInfo.setLayout(null);
            panelOpeStatInfo.setBounds(10, 225, 725, 250);
            panelOpeStatInfo.setPreferredSize(new Dimension(725, 330));

            panelOpeStatInfo.add(getScrollPaneOpeStatInfo(), null);
            panelOpeStatInfo.add(getButtonClose(), null);
        }
        return panelOpeStatInfo;
    }


    /**
     * <p>[概 要] 運転状態情報スクロールペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報スクロールペイン
     */
    JScrollPane getScrollPaneOpeStatInfo() {

        if (scrollPaneOpeStatInfo == null) {
            scrollPaneOpeStatInfo = new JScrollPane();
            scrollPaneOpeStatInfo.getViewport().add(getLabelOpeStatInfo());
            // CWK2-0132MA 修正行
            //scrollPaneOpeStatInfo.setBounds(70, 0, 515, 248);
            scrollPaneOpeStatInfo.setBounds(5, 0, 515, 248);
            scrollPaneOpeStatInfo.setBorder(BorderFactory.createBevelBorder(BevelBorder.LOWERED));
        }
        return scrollPaneOpeStatInfo;
    }


    /**
     * <p>[概 要] 運転状態情報ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報ラベル
     */
    private BaseLabel getLabelOpeStatInfo() {

        if (labelOpeStatInfo == null) {
            labelOpeStatInfo = new BaseLabel();
            labelOpeStatInfo.setOpaque(true);
            labelOpeStatInfo.setBackground(ScreenColorConstants.BACK_HTML_SPRE);
            labelOpeStatInfo.setVerticalAlignment(SwingConstants.TOP);
        }
        return labelOpeStatInfo;
    }


    /**
     * <p>[概 要] ビル情報パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報パネル
     */
    private BasePanel getPanelBillInfo() {

        if (panelBillInfo == null) {

            panelBillInfo = new BasePanel();
            panelBillInfo.setLayout(null);

            panelBillInfo.setBounds(10, 45, 725, 50);
            panelBillInfo.setBorder(new BaseTitledBorder("ビル"));

            labelSiten = new BaseLabel();
            labelSiten.setText("エリア：");
            labelSiten.setBounds(10, 15, 50, 25);

            labelEigyo = new BaseLabel();
            labelEigyo.setText("県域：");
            labelEigyo.setBounds(140, 15, 40, 25);

            labelSc = new BaseLabel();
            labelSc.setBounds(260, 15, 100, 25);
            labelSc.setText("サービスセンタ：");

            labelBill = new BaseLabel();
            labelBill.setBounds(505, 15, 40, 25);
            labelBill.setText("ビル：");

            panelBillInfo.add(labelSiten);
            panelBillInfo.add(labelEigyo);
            panelBillInfo.add(labelSc, null);
            panelBillInfo.add(labelBill, null);
            panelBillInfo.add(getTextFieldSiten(), null);
            panelBillInfo.add(getTextFieldEigyo(), null);
            panelBillInfo.add(getTextFieldSc(), null);
            panelBillInfo.add(getTextFieldBill(), null);
        }
        return panelBillInfo;
    }


    /**
     * <p>[概 要] 設備情報パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備情報パネル
     */
    private BasePanel getPanelEquipInfo() {

        if (panelEquipInfo == null) {

            panelEquipInfo = new BasePanel();

            panelEquipInfo.setLayout(null);
            panelEquipInfo.setBounds(10, 100, 725, 80);
            panelEquipInfo.setBorder(new BaseTitledBorder("設備"));

            labelFloor = new BaseLabel();
            labelFloor.setText("フロア：");
            labelFloor.setBounds(10, 15, 50, 25);

            labelEquipGoki = new BaseLabel();
            labelEquipGoki.setText("設備・号器：");
            labelEquipGoki.setBounds(135, 14, 80, 25);

            labelSisnkai = new BaseLabel();
            labelSisnkai.setText("資産管理会社：");
            labelSisnkai.setBounds(10, 45, 90, 25);

            labelSisnjgsh = new BaseLabel();
            labelSisnjgsh.setText("資産管理事業所：");
            labelSisnjgsh.setBounds(355, 45, 100, 25);

            panelEquipInfo.add(labelEquipGoki, null);
            panelEquipInfo.add(labelSisnkai, null);
            panelEquipInfo.add(labelSisnjgsh, null);
            panelEquipInfo.add(getTextFieldFloor(), null);
            panelEquipInfo.add(getTextFieldEquipGoki(), null);
            panelEquipInfo.add(getTextFieldSisnkai(), null);
            panelEquipInfo.add(getTextFieldSisnjgsh(), null);

            panelEquipInfo.add(labelFloor, null);
        }
        return panelEquipInfo;
    }


    /**
     * <p>[概 要] ビルテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルテキストフィールド
     */
    private BaseTextField getTextFieldBill() {

        if (textFieldBill == null) {
            textFieldBill = new BaseTextField();
            textFieldBill.setLocation(545, 15);
            textFieldBill.setSize(170, 25);
            textFieldBill.setLimitLen(26, false);
            textFieldBill.setEditable(false);
        }
        return textFieldBill;
    }


    /**
     * <p>[概 要] 県域テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域テキストフィールド
     */
    private BaseTextField getTextFieldEigyo() {

        if (textFieldEigyo == null) {
            textFieldEigyo = new BaseTextField();
            textFieldEigyo.setLocation(180, 15);
            textFieldEigyo.setSize(75, 25);
            textFieldEigyo.setLimitLen(10, false);
            textFieldEigyo.setEditable(false);
        }
        return textFieldEigyo;
    }


    /**
     * <p>[概 要] フロアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアテキストフィールド
     */
    private BaseTextField getTextFieldFloor() {

        if (textFieldFloor == null) {
            textFieldFloor = new BaseTextField();
            textFieldFloor.setLocation(60, 15);
            textFieldFloor.setSize(70, 25);
            textFieldFloor.setLimitLen(10, false);
            textFieldFloor.setEditable(false);
        }
        return textFieldFloor;
    }


    /**
     * <p>[概 要] サービスセンタテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域テキストフィールド
     */
    private BaseTextField getTextFieldSc() {

        if (textFieldSc == null) {
            textFieldSc = new BaseTextField();
            textFieldSc.setLocation(360, 15);
            textFieldSc.setSize(140, 25);
            textFieldSc.setLimitLen(40, false);
            textFieldSc.setEditable(false);
        }
        return textFieldSc;
    }


    /**
     * <p>[概 要] 設備・号器テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器テキストフィールド
     */
    private BaseTextField getTextFieldEquipGoki() {

        if (textFieldEquipGoki == null) {
            textFieldEquipGoki = new BaseTextField();
            textFieldEquipGoki.setLocation(215, 15);
            textFieldEquipGoki.setSize(410, 25);
            textFieldEquipGoki.setLimitLen(66, false);
            textFieldEquipGoki.setEditable(false);
        }
        return textFieldEquipGoki;
    }


    /**
     * <p>[概 要] 資産管理事業所テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所テキストフィールド
     */
    private BaseTextField getTextFieldSisnjgsh() {

        if (textFieldSisnjgsh == null) {
            textFieldSisnjgsh = new BaseTextField();
            textFieldSisnjgsh.setLocation(455, 45);
            textFieldSisnjgsh.setSize(250, 25);
            textFieldSisnjgsh.setLimitLen(40, false);
            textFieldSisnjgsh.setEditable(false);
        }
        return textFieldSisnjgsh;
    }


    /**
     * <p>[概 要] 資産管理会社テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社テキストフィールド
     */
    private BaseTextField getTextFieldSisnkai() {

        if (textFieldSisnkai == null) {
            textFieldSisnkai = new BaseTextField();
            textFieldSisnkai.setLocation(100, 45);
            textFieldSisnkai.setSize(250, 25);
            textFieldSisnkai.setLimitLen(40, false);
            textFieldSisnkai.setEditable(false);
          }
        return textFieldSisnkai;
    }


    /**
     * <p>[概 要] エリアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアテキストフィールド
     */
    private BaseTextField getTextFieldSiten() {

        if (textFieldSiten == null) {
            textFieldSiten = new BaseTextField();
            textFieldSiten.setLocation(60, 15);
            textFieldSiten.setSize(75, 25);
            textFieldSiten.setLimitLen(10, false);
            textFieldSiten.setEditable(false);
        }
        return textFieldSiten;
    }


    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        // ウィンドウクローズ操作を「何も行わない」に設定
        this.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);

        this.setFunctionId(FUNCTION_ID);
        this.setTitle(FUNCTION_NAME);

        //IV-V1-2-1 修正行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 765, 560));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 765 + GraphicsUtil.WINDOW_MARGIN_LEFT
             + GraphicsUtil.WINDOW_MARGIN_RIGHT, 560 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));

        this.setContentPane(getJContentPane());

        BaseFocusTraversalPolicy policy = new BaseFocusTraversalPolicy();
        policy.addOrderComponent(getButtonPrintOut());
        policy.addOrderComponent(getComboBoxOpeStatInfoItem());
        policy.addOrderComponent(getButtonClose());
        this.setFocusTraversalPolicy(policy);

    }


    /**
     * <p>[概 要] 運転状態情報表示画面を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resultNormalFlg 処理結果正常フラグ
     * @param shoriSbt 処理種別
     * @param message メッセージ
     */
    void updateOpeStatInfoDisp(boolean resultNormalFlg, int shoriSbt, String message) {

        if (shoriSbt == 0) {
            // 画面初期表示・再表示の場合

            // 画面タイトル更新
            this.setTitle(createTitleText());
            // ビル情報パネル更新
            updateBillInfo();
            // 設備情報パネル更新
            updateEquipInfo();

            if (itemGetProcessResult != null
                    && (itemGetProcessResult.equals(PROCESS_RESULT_NODATA)
                        || itemGetProcessResult.equals(PROCESS_RESULT_ITEM_NODATA))) {
                // 運転状態情報項目取得の処理結果が該当データなし、
                // または運転状態情報項目該当なしの場合

                // 運転状態情報項目コンボボックス更新
                updateComboBoxOpeStatInfoItem(1);

                // メッセージ表示欄更新
                setMessage(message);
            } else {

                // 運転状態情報項目コンボボックス更新
                updateComboBoxOpeStatInfoItem(0);

                // メッセージ表示欄更新
                setMessage(message);

                // 運転状態情報更新
                updateOpeStatInfo();
            }

            if (initFlg) {
                // 画面初期表示の場合

                opeStatInfoRedispCtrlTimer = new Timer(true);

                if (resultNormalFlg) {
                    // 処理結果正常 の場合

                    // タイマースタート
                    startOpeStatInfoRedispCtrlTimerTask();
                }

                initFlg = false;
            }
        } else {
            // 運転状態情報項目コンボボックス変更、
            // 再表示(正常(継続あり)・監視エリア対象外・異常)の場合

            // メッセージ表示欄更新
            setMessage(message);

            if (shoriSbt == 1) {
                // 運転状態情報項目コンボボックス変更の場合

                // タイマースタート
                startOpeStatInfoRedispCtrlTimerTask();

            } else if (shoriSbt == 3) {
                // 再表示(監視エリア対象外)の場合

                // 印刷ボタン非活性
                buttonPrintOut.setEnabled(false);
                // 運転状態情報項目コンボボックス非活性
                comboBoxOpeStatInfoItem.setEnabled(false);
            }
        }

    }


    /**
     * <p>[概 要] 画面タイトルに表示させるテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面タイトルに表示させるフォーマットに編集作成した文字列
     */
    private String createTitleText() {

        StringBuffer title = new StringBuffer(FUNCTION_NAME);
        title.append("　");
        if (bilEquipInfoSrchRslt.getBillNm() != null) {
            title.append(bilEquipInfoSrchRslt.getBillNm().trim());
        }
        title.append("　");
        if (bilEquipInfoSrchRslt.getSotNm1() != null) {
            title.append(bilEquipInfoSrchRslt.getSotNm1().trim());
        }
        title.append(" ");
        if (bilEquipInfoSrchRslt.getSotNm2() != null) {
            title.append(bilEquipInfoSrchRslt.getSotNm2().trim());
        }
        title.append(" ");
        if (bilEquipInfoSrchRslt.getGoki() != NullValueConstants.INT_NULL) {
            title.append(bilEquipInfoSrchRslt.getGoki());
        }

        return title.toString();
    }


    /**
     * <p>[概 要] ビル情報パネルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void updateBillInfo() {

        // エリアを設定
        textFieldSiten.setText(bilEquipInfoSrchRslt.getSitenNm());

        // 県域を設定
        textFieldEigyo.setText(bilEquipInfoSrchRslt.getEigyoNm());

        // サービスセンタを設定
        textFieldSc.setText(bilEquipInfoSrchRslt.getScNm());

        // ビルを設定
        textFieldBill.setText(createBillText(bilEquipInfoSrchRslt));

        // ビルツールチップを設定
        textFieldBill.setToolTipText(createToolTipText());
    }


    /**
     * <p>[概 要] 設備情報パネルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void updateEquipInfo() {

        // フロアを設定
        textFieldFloor.setText(bilEquipInfoSrchRslt.getFloorNm());

        // 設備・号器を設定
        textFieldEquipGoki.setText(createEquipGokiText(bilEquipInfoSrchRslt));

        // 資産管理会社を設定
        textFieldSisnkai.setText(bilEquipInfoSrchRslt.getEquipSisnkaiNm());

        // 資産管理事業所を設定
        textFieldSisnjgsh.setText(bilEquipInfoSrchRslt.getEquipSisnjgshNm());
    }


    /**
     * <p>[概 要] ビルテキストフィールドに表示させるテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilEquipInfoSrchRsltBO ビル・設備情報検索結果
     * @return ビルテキストフィールドに表示させるテキスト
     */
    static String createBillText(BilEquipInfoSrchRsltBO newBilEquipInfoSrchRsltBO) {

        String blrankText = "";
        String billText = "";

        if (newBilEquipInfoSrchRsltBO.getBillId() == null) {
            blrankText = "？";
        } else {
            if (newBilEquipInfoSrchRsltBO.getBlrankCd() == NullValueConstants.INT_NULL) {
                blrankText = "－";
            } else {
                if (newBilEquipInfoSrchRsltBO.getBlrankNm() == null) {
                    blrankText = "？";
                } else if (newBilEquipInfoSrchRsltBO.getBlrankNm().equals("　")) {
                    blrankText = "";
                } else {
                    blrankText = newBilEquipInfoSrchRsltBO.getBlrankNm();
                }
            }
        }

        if (newBilEquipInfoSrchRsltBO.getBillNm() != null) {
            billText = newBilEquipInfoSrchRsltBO.getBillNm();
        }

        return blrankText + billText;
    }


    /**
     * <p>[概 要] ビルテキストフィールドに表示させるツールチップテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルテキストフィールドに表示させるツールチップテキスト
     */
    private String createToolTipText() {

        StringBuffer tooltipText = new StringBuffer();

        tooltipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);

        tooltipText.append("ビル読み仮名　　：");

        if (bilEquipInfoSrchRslt.getBillKnm() != null) {
            tooltipText.append(bilEquipInfoSrchRslt.getBillKnm());
        } else {
            tooltipText.append("－");
        }
        tooltipText.append("<br>");
        tooltipText.append("ビル資産管理会社：");

        if (bilEquipInfoSrchRslt.getBilSisnkaiNm() != null) {
            tooltipText.append(bilEquipInfoSrchRslt.getBilSisnkaiNm());
        }

        tooltipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        return tooltipText.toString();
    }


    /**
     * <p>[概 要] 設備・号器テキストフィールドに表示させるテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 監視装置名称(共有) + " " + 監視装置名称(固有) + " " + 号器に編集します。
     *            また、号器は63バイト目の ZZZ9 に編集します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilEquipInfoSrchRsltBO ビル・設備情報検索結果
     * @return 設備・号器テキストフィールドに表示させるテキスト
     */
    static String createEquipGokiText(BilEquipInfoSrchRsltBO newBilEquipInfoSrchRsltBO) {

        StringBuffer equip = new StringBuffer();

        if (newBilEquipInfoSrchRsltBO.getSotNm1() != null) {
            equip.append(newBilEquipInfoSrchRsltBO.getSotNm1().trim());
        }
        equip.append(" ");
        if (newBilEquipInfoSrchRsltBO.getSotNm2() != null) {
            equip.append(newBilEquipInfoSrchRsltBO.getSotNm2().trim());
        }
        equip.append(" ");

        String goki;
        if (newBilEquipInfoSrchRsltBO.getGoki() != NullValueConstants.INT_NULL) {

            goki = String.valueOf(newBilEquipInfoSrchRsltBO.getGoki());
        } else {

            goki = "????";
        }

        return StringUtil.rightPadding(equip.toString(), " ", 62)
                        + StringUtil.leftPadding(goki, " ", 4);
    }


    /**
     * <p>[概 要] 運転状態情報項目コンボボックスを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param shoriSbt 処理種別
     */
    private void updateComboBoxOpeStatInfoItem(int shoriSbt) {

        comboboxFlag = false;
        boolean foundSelectedItemFlag = false;

        // コンボボックスの内容をクリア
        comboBoxOpeStatInfoItem.removeAllItems();

        if (opeStatInfoItemSrchRslt != null
                && 0 < opeStatInfoItemSrchRslt.getOpeStatInfoItemNum()) {

            int length = opeStatInfoItemSrchRslt.getOpeStatInfoItemNum();
            for (int i = 0; i < length; i++) {
                OpeStatInfoDispComboBoxItem item = new OpeStatInfoDispComboBoxItem(
                        opeStatInfoItemSrchRslt.getOpeStatInfoItem()[i]);

                comboBoxOpeStatInfoItem.addItem(new OpeStatInfoDispComboBoxItem(
                        opeStatInfoItemSrchRslt.getOpeStatInfoItem()[i]));

                // 選択状態設定
                if (!foundSelectedItemFlag) {
                    if (shoriSbt == 1) {
                        String shoriNo = opeStatInfoItemSrchRslt.getOpeStatInfoItem()[i].getShoriNo();
                        if (shoriNo.equals(SHORINO_FF)) {
                            MHH.debug("選択状態を設定");
                            comboBoxOpeStatInfoItem.setSelectedIndex(i);
                            foundSelectedItemFlag = true;
                        }

                    } else {
                        String shoriNo;
                        if (selectedItem != null) {
                            shoriNo = selectedItem.getOpeStatInfoItem().getShoriNo();
                        } else {
                            shoriNo = opeStatInfoCP.getShoriNo();
                        }

                        if (item.equalOpeStatInfoItemStat(shoriNo)) {
                            MHH.debug("選択状態を設定");
                            comboBoxOpeStatInfoItem.setSelectedIndex(i);
                            foundSelectedItemFlag = true;
                        }
                    }
                }
            }
        }
        selectedItem = (OpeStatInfoDispComboBoxItem) comboBoxOpeStatInfoItem.getSelectedItem();
        comboboxFlag = true;
    }


    /**
     * <p>[概 要] 運転状態情報を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void updateOpeStatInfo() {

        try {
            opeStatInfoXML = OpeStatInfoDispXMLHelper.toOpeStatInfoDispXML(
                bilEquipInfoSrchRslt,
                (OpeStatInfoDispComboBoxItem)comboBoxOpeStatInfoItem.getSelectedItem(),
                opeStatInfoSrchRslt);

            if (MHH.isDebug()) {
                MHH.debug("XML [" + opeStatInfoXML + "]");
            }

            // xml → html 変換
            String setHtml = XsltHelper.transform(opeStatInfoXML, LABEL_XSL_NAME);

            if (MHH.isDebug()) {
                MHH.debug("HTML [" + setHtml + "]");
            }

            this.getLabelOpeStatInfo().setText(setHtml);

        } catch (Exception e) {
            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
            logHelper.setException(e);
            logHelper.writeLog();

            // メッセージ表示欄に表示
            setMessage(MessageHandlerUtil.getMessage(MESSAGE_ID_EXCEPTION, null));
        }

    }


    /**
     * <p>[概 要] ビル・設備情報検索結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル・設備情報検索結果
     */
    BilEquipInfoSrchRsltBO getBilEquipInfoSrchRslt() {

        return bilEquipInfoSrchRslt;
    }


    /**
     * <p>[概 要] 運転状態取得間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態取得間隔
     */
    int getOpeStatGetInterval() {

        return opeStatGetInterval;
    }


    /**
     * <p>[概 要] 運転状態取得間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatGetInterval 運転状態取得間隔
     */
    void setOpeStatGetInterval(int newOpeStatGetInterval) {

        opeStatGetInterval = newOpeStatGetInterval;
    }


    /**
     * <p>[概 要] 運転状態情報項目取得結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newItemGetProcessResult 運転状態情報項目取得の処理結果
     * @param newBilEquipInfoSrchRslt ビル・設備情報検索結果
     * @param newOpeStatInfoItemSrchRslt 運転状態情報項目検索結果
     */
    void setOpeStatInfoItem(String newItemGetProcessResult,
            BilEquipInfoSrchRsltBO newBilEquipInfoSrchRslt,
            OpeStatInfoItemSrchRsltBO newOpeStatInfoItemSrchRslt) {

        itemGetProcessResult = newItemGetProcessResult;
        bilEquipInfoSrchRslt = newBilEquipInfoSrchRslt;
        opeStatInfoItemSrchRslt = newOpeStatInfoItemSrchRslt;
    }


    /**
     * <p>[概 要] 運転状態情報項目取得の処理結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報項目取得の処理結果
     */
    String getItemGetProcessResult() {

        return itemGetProcessResult;
    }


    /**
     * <p>[概 要] 運転状態グループＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態グループＩＤ
     */
    long getUntngId() {

        return untngId;
    }


    /**
     * <p>[概 要] 運転状態グループＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntngId 運転状態グループＩＤ
     */
    void setUntngId(long newUntngId) {

        untngId = newUntngId;
    }


    /**
     * <p>[概 要] 要求管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ＩＤ
     */
    long getYoukyukId() {

        return youkyukId;
    }


    /**
     * <p>[概 要] 要求管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ＩＤ
     */
    void setYoukyukId(long newYoukyukId) {

        youkyukId = newYoukyukId;
    }


    /**
     * <p>[概 要] 運転状態情報検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatInfoSrchRslt 運転状態情報検索結果
     */
    void setOpeStatInfoSrchRslt(OpeStatInfoSrchRsltBO newOpeStatInfoSrchRslt) {

        opeStatInfoSrchRslt = newOpeStatInfoSrchRslt;
    }


    /**
     * <p>[概 要] 運転状態情報再表示処理タイマータスクを開始します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void startOpeStatInfoRedispCtrlTimerTask() {

        if (MHH.isDebug()) {
            MHH.debug("***** 運転状態情報再表示処理タイマーの開始 *****");
        }

        opeStatInfoRedispCtrlTimerTask = new OpeStatInfoRedispCtrlTimerTask(this);
        opeStatInfoRedispCtrlTimer.schedule(opeStatInfoRedispCtrlTimerTask, 0,
                                            opeStatGetInterval * 1000);
    }


    /**
     * <p>[概 要] 運転状態情報再表示処理タイマータスクを停止します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void resetOpeStatInfoRedispCtrlTimerTask() {

        if (opeStatInfoRedispCtrlTimerTask != null) {
            if (MHH.isDebug()) {
                MHH.debug("***** 運転状態情報再表示処理タイマーの停止 *****");
            }
            opeStatInfoRedispCtrlTimerTask.cancel();
            opeStatInfoRedispCtrlTimerTask = null;
        }
    }


    /**
     * <p>[概 要] 右クリックのマウスイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/12/18 III-V1-5-11 変更。</p>
     * @param e マウスイベント
     */
    private void mouseRightClickActnPerformed(MouseEvent e) {

        if (initFlg) {
            return;
        }

        if ((ClientCommonInfo.getInstance()).getUserKbnCd() == UserDivCdConstants.CUSTOMER_USER) {
            // お客様端末の場合

            // 処理終了
            return;
        }

        if (getItemGetProcessResult() != null
                && (getItemGetProcessResult().equals(PROCESS_RESULT_NODATA)
                || getItemGetProcessResult().equals(RESULT_OUTAREA))) {
                // 運転状態情報項目取得の処理結果が該当データなし、または
                // 監視エリア対象外の場合

                // 処理終了
                return;
            }


        BaseFilterPopupMenu popupMenu = new BaseFilterPopupMenu();


        // 連絡・配信のアイテムを設定
        //CWK2-0305PT2 修正開始
        //popupMenu.addFilterPopupMenuItemCreator(new ContactListFilterPopupMenuItemCreator());
        //IV-V1-2-1 削除開始
        //popupMenu.addFilterPopupMenuItemCreator(new ContactListFilterPopupMenuItemCreator(this));
        //IV-V1-2-1 削除終了
        //CWK2-0305PT2 修正終了

        // イベント履歴のアイテムを設定
        popupMenu.addFilterPopupMenuItemCreator(new EventHistorySrchFilterPopupMenuItemCreator(this));

        // ビル情報(保守支援WebBシステム)のアイテムを設定
        popupMenu.addFilterPopupMenuItemCreator(new BilInfoFilterPopupMenuItemCreator());

        // 設備情報(保守支援WebBシステム)のアイテムを設定
        popupMenu.addFilterPopupMenuItemCreator(new EquipInfoFilterPopupMenuItemCreator());

        // 作業計画(保守支援WebAシステム)のアイテムを設定
        // III-V1-5-10 削除行
        //popupMenu.addFilterPopupMenuItemCreator(new WorkPlanListDispFilterPopupMenuItemCreator());

        // 周知連絡(保守支援WebBシステム)のアイテムを設定
        //IV-V1-2-1 削除開始
        //popupMenu.addFilterPopupMenuItemCreator(new ComknowRgltInfoFilterPopupMenuItemCreator());
        //IV-V1-2-1 削除終了

        // 連絡・配信画面間パラメータの設定
        contactListCP = new ContactListCP();
        contactListCP.setOpcSbtCd(opeStatInfoCP.getOpcSbtCd());
        contactListCP.setGamenId(FUNCTION_ID);
        contactListCP.setSitenCd(bilEquipInfoSrchRslt.getSitenCd());
        contactListCP.setEigyoCd(bilEquipInfoSrchRslt.getEigyoCd());
        contactListCP.setScCd(bilEquipInfoSrchRslt.getScCd());
        contactListCP.setBillId(bilEquipInfoSrchRslt.getBillId());
        //v4-02 修正開始
        //contactListCP.setPcXsltFileNm(XSL_NAME);
        contactListCP.setPcXsltFileNm(XSL_NAME_MAIL);
        //v4-02 修正終了
        contactListCP.setPcImageXml(opeStatInfoXML);

        // イベント履歴画面間パラメータの設定
        eventHistorySrchCP = new EventHistorySrchCP();
        eventHistorySrchCP.setWeOpcFlg(opeStatInfoCP.getOpcSbtCd());
        eventHistorySrchCP.setSitenCd(bilEquipInfoSrchRslt.getSitenCd());
        eventHistorySrchCP.setEigyoCd(bilEquipInfoSrchRslt.getEigyoCd());
        eventHistorySrchCP.setScCd(bilEquipInfoSrchRslt.getScCd());
        eventHistorySrchCP.setBillId(bilEquipInfoSrchRslt.getBillId());

        // ビル情報(保守支援WebBシステム)画面間パラメータの設定
        bilInfoCP = new BilInfoCP();
        // III-V1-5-11 追加行
        // 結果の呼び戻しを設定
        bilInfoCP.setExternalSystemUrlCallBack(this);
        bilInfoCP.setEigyoCd(bilEquipInfoSrchRslt.getEigyoCd());
        bilInfoCP.setBillId(bilEquipInfoSrchRslt.getBillId());

        // 設備情報(保守支援WebBシステム)画面間パラメータの設定
        equipInfoCP = new EquipInfoCP();
        // III-V1-5-11 追加行
        // 結果の呼び戻しを設定
        equipInfoCP.setExternalSystemUrlCallBack(this);
        equipInfoCP.setEigyoCd(bilEquipInfoSrchRslt.getEigyoCd());
        equipInfoCP.setBillId(bilEquipInfoSrchRslt.getBillId());
        equipInfoCP.setSotiId(bilEquipInfoSrchRslt.getSotiId());

        // 作業計画(保守支援WebAシステム)画面間パラメータの設定
        workPlanListDispCP = new WorkPlanListDispCP();
        // システム日付の取得
        Calendar calendar = new GregorianCalendar();
        Date trialtime = new Date();
        calendar.setTime(trialtime);
        int intTodayY = calendar.get(Calendar.YEAR);
        int intTodayM = calendar.get(Calendar.MONTH) + 1;
        int intTodayD = calendar.get(Calendar.DAY_OF_MONTH);
        StringBuffer bf = new StringBuffer();
        bf.append(Integer.toString(intTodayY));
        bf.append(StringUtil.leftPadding(Integer.toString(intTodayM), "0", 2));
        bf.append(StringUtil.leftPadding(Integer.toString(intTodayD), "0", 2));

        workPlanListDispCP.setYmd(bf.toString());
        workPlanListDispCP.setBillId(bilEquipInfoSrchRslt.getBillId());

        // 周知連絡(保守支援WebBシステム)画面間パラメータの設定
        comknowRgltInfoCP = new ComknowRgltInfoCP();
        // III-V1-5-11 追加行
        // 結果の呼び戻しを設定
        comknowRgltInfoCP.setExternalSystemUrlCallBack(this);
        comknowRgltInfoCP.setEigyoCd(bilEquipInfoSrchRslt.getEigyoCd());
        comknowRgltInfoCP.setBillId(bilEquipInfoSrchRslt.getBillId());

        // コンテキストメニューを表示
        popupMenu.show(this, (Component) e.getSource(), e.getX(), e.getY());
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
                BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME, null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_CONNECT_EXCEPTION,
                        CONNECT_MESSAGE_PARAM);

                dialog.showDialog();
            } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.OPC_ERROR_CD) {
                BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME, null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR, GET_OPC_ERROR);

                dialog.showDialog();
            } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.SYS_ERROR_CD) {
                BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME, null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);

                dialog.showDialog();
            } else {
                // III-V1-5-11 追加終了
                BaseDialog dialog = BaseDialog.createDialog(this,
                    FUNCTION_NAME, null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_URL_ERROR,
                    new String[] {String.valueOf(code)});
    
                dialog.showDialog();
            // III-V1-5-11 追加行
            }
        }
    }

    /**
     * <p>[概 要] 外部システムを URL 起動処理の例外の通知を受けます。</p>
     * <p>[詳 細] このときにログの出力は行っていません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 外部システムを URL 起動処理の例外
     */
    public void callBackExternalSystemUrlException(Exception e) {

        // 入らないはず

        BaseDialog dialog = BaseDialog.createDialog(this,
            FUNCTION_NAME, null,
            DialogConstants.BUTTON_KIND_OK,
            DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);
        dialog.showDialog();
        // ログ出力
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
        // Exception を付与
        logHelper.setException(e);
        logHelper.writeLog();
    }


    /**
     * <p>[概 要] 「連絡配信」→「お客様連絡」→「設備」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleCustomerEquip() {

        return true;
    }


    /**
     * <p>[概 要] 「連絡配信」→「お客様連絡」→「ビル」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleCustomerBill() {

        return true;
    }


    /**
     * <p>[概 要] 「連絡配信」→「F/FE連絡」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleNttFFe() {

        return true;
    }


    /**
     * <p>[概 要] 「連絡配信」→「電力会社連絡」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleEpc() {

        return true;
    }


    /**
     * <p>[概 要] 「連絡配信」→「メーカ連絡」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleMaker() {

        return true;
    }


    /**
     * <p>[概 要] 「連絡配信」→「調達先」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleSupplier() {

        return true;
    }


    /**
     * <p>[概 要] 「連絡配信」→「ビル」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleBill() {

        return true;
    }


    /**
     * <p>[概 要] 「連絡配信」→「その他」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleOther() {

        return true;
    }


    /**
     * <p>[概 要] 「イベント履歴」→「ビル」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleEventHistorySrchClOfBill() {

        return true;
    }


    /**
     * <p>[概 要] 「イベント履歴」→「設備」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleEventHistorySrchClOfEquip() {

        return true;
    }


    /**
     * <p>[概 要] 「ビル情報」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleBilInfo() {

        return canVisibleMenuItem();
    }


    /**
     * <p>[概 要] 「設備情報」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleEquipInfo() {

        return canVisibleMenuItem();
    }


    /**
     * <p>[概 要] 「作業計画」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleWorkPlanListDisp() {

        return canVisibleMenuItem();
    }


    /**
     * <p>[概 要] 「周知連絡」→「ビル」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleComknowRgltInfoBil() {

        return canVisibleMenuItem();
    }


    /**
     * <p>[概 要] 「周知連絡」→「設備」メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    public boolean canVisibleComknowRgltInfoEquip() {

        return canVisibleMenuItem();
    }


    /**
     * <p>[概 要] メニューアイテム表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示可能フラグ
     */
    private boolean canVisibleMenuItem() {

        // 端末共通情報を取得
        ClientCommonInfo cci = ClientCommonInfo.getInstance();

        if (UserInfoUtil.isCustomerUser(cci.getUserKbnCd())) {
            // お客様端末の場合（ユーザ区分コードが 21 ）

            // メニューアイテムは表示不可
            return false;
        }

        // 監視系端末の場合（上記以外）
        // メニューアイテムは表示可
        return true;
    }


    /**
     * <p>[概 要] 「連絡配信」→「お客様連絡」→「設備」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public Object getCustomerEquipCP() {

        contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.CUSTOMER);

        // 設備情報を設定
        contactListCP.setFloorCd(bilEquipInfoSrchRslt.getFloorCd());
        contactListCP.setSotiId(bilEquipInfoSrchRslt.getSotiId());
        contactListCP.setGoki(bilEquipInfoSrchRslt.getGoki());
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("画面引渡しパラメータ(「連絡配信」→「お客様連絡」→「設備」) [" + contactListCP.toString() + "]");
        }
        return contactListCP;
    }


    /**
     * <p>[概 要] 「連絡配信」→「お客様連絡」→「ビル」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public Object getCustomerBillCP() {

        contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.CUSTOMER);

        // 設備情報を未設定へ変更
        contactListCP.setFloorCd(NullValueConstants.INT_NULL);
        contactListCP.setSotiId(null);
        contactListCP.setGoki(NullValueConstants.INT_NULL);
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("画面引渡しパラメータ(「連絡配信」→「お客様連絡」→「ビル」) [" + contactListCP.toString() + "]");
        }
        return contactListCP;
    }


    /**
     * <p>[概 要] 「連絡配信」→「F/FE連絡」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public Object getNttFFeCP() {

        contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.NTTFFE_ORGANIZATION);

        // 設備情報を未設定へ変更
        contactListCP.setFloorCd(NullValueConstants.INT_NULL);
        contactListCP.setSotiId(null);
        contactListCP.setGoki(NullValueConstants.INT_NULL);
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("画面引渡しパラメータ(「連絡配信」→「F/FE連絡」) [" + contactListCP.toString() + "]");
        }
        return contactListCP;
    }


    /**
     * <p>[概 要] 「連絡配信」→「電力会社連絡」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public Object getEpcCP() {

        contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.EPC);

        // 設備情報を未設定へ変更
        contactListCP.setFloorCd(NullValueConstants.INT_NULL);
        contactListCP.setSotiId(null);
        contactListCP.setGoki(NullValueConstants.INT_NULL);
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("画面引渡しパラメータ(「連絡配信」→「電力会社連絡」) [" + contactListCP.toString() + "]");
        }
        return contactListCP;
    }


    /**
     * <p>[概 要] 「連絡配信」→「メーカ連絡」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public Object getMakerCP() {

        contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.MAKER);

        // 設備情報を設定
        contactListCP.setFloorCd(bilEquipInfoSrchRslt.getFloorCd());
        contactListCP.setSotiId(bilEquipInfoSrchRslt.getSotiId());
        contactListCP.setGoki(bilEquipInfoSrchRslt.getGoki());
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("画面引渡しパラメータ(「連絡配信」→「メーカ連絡」) [" + contactListCP.toString() + "]");
        }
        return contactListCP;
    }


    /**
     * <p>[概 要] 「連絡配信」→「調達先」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public ContactListCP getSupplierCP() {

        contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.SUPPLIER);

        // 設備情報を未設定へ変更
        contactListCP.setFloorCd(NullValueConstants.INT_NULL);
        contactListCP.setSotiId(null);
        contactListCP.setGoki(NullValueConstants.INT_NULL);
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("画面引渡しパラメータ(「連絡配信」→「調達先」) [" + contactListCP.toString() + "]");
        }
        return contactListCP;
    }


    /**
     * <p>[概 要] 「連絡配信」→「ビル」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public ContactListCP getBillCP() {

        contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.BILL);

        // 設備情報を未設定へ変更
        contactListCP.setFloorCd(NullValueConstants.INT_NULL);
        contactListCP.setSotiId(null);
        contactListCP.setGoki(NullValueConstants.INT_NULL);
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("画面引渡しパラメータ(「連絡配信」→「ビル」) [" + contactListCP.toString() + "]");
        }
        return contactListCP;
    }


    /**
     * <p>[概 要] 「連絡配信」→「その他」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public ContactListCP getOtherCP() {

        contactListCP.setRenrakuKbn(RenrakuKbnCdConstants.OTHER);

        // 設備情報を未設定へ変更
        contactListCP.setFloorCd(NullValueConstants.INT_NULL);
        contactListCP.setSotiId(null);
        contactListCP.setGoki(NullValueConstants.INT_NULL);
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("画面引渡しパラメータ(「連絡配信」→「その他」) [" + contactListCP.toString() + "]");
        }
        return contactListCP;
    }


    /**
     * <p>[概 要] 「イベント履歴」→「ビル」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public EventHistorySrchCP getEventHistorySrchCpOfBill() {

        // 設備情報を未設定へ変更
        eventHistorySrchCP.setFloorCd(NullValueConstants.INT_NULL);
        eventHistorySrchCP.setSotiId(null);
        eventHistorySrchCP.setSotignCd(NullValueConstants.INT_NULL);
        eventHistorySrchCP.setSisnkaiCd(NullValueConstants.INT_NULL);
        eventHistorySrchCP.setSisnjgshCd(NullValueConstants.INT_NULL);

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("画面引渡しパラメータ(「イベント履歴」→「ビル」) [" + eventHistorySrchCP.toString() + "]");
        }
        return eventHistorySrchCP;
    }


    /**
     * <p>[概 要] 「イベント履歴」→「設備」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public EventHistorySrchCP getEventHistorySrchCpOfEquip() {

        // 設備情報を設定
        eventHistorySrchCP.setFloorCd(bilEquipInfoSrchRslt.getFloorCd());
        eventHistorySrchCP.setSotiId(bilEquipInfoSrchRslt.getSotiId());
        eventHistorySrchCP.setSotignCd(bilEquipInfoSrchRslt.getSotignCd());
        eventHistorySrchCP.setSisnkaiCd(bilEquipInfoSrchRslt.getEquipSisnkaiCd());
        eventHistorySrchCP.setSisnjgshCd(bilEquipInfoSrchRslt.getEquipSisnjgshCd());

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("画面引渡しパラメータ(「イベント履歴」→「設備」) [" + eventHistorySrchCP.toString() + "]");
        }
        return eventHistorySrchCP;
    }

    /**
     * <p>[概 要] 「ビル情報」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public IBilInfoCP getBilInfoCP() {
        return bilInfoCP;
    }


    /**
     * <p>[概 要] 「設備情報」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public IEquipInfoCP getEquipInfoCP() {
        return equipInfoCP;
    }


    /**
     * <p>[概 要] 「作業計画」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public IWorkPlanListDispCP getWorkPlanListDispCP() {
        return workPlanListDispCP;
    }


    /**
     * <p>[概 要] 「周知連絡」→「ビル」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public IComknowRgltInfoCP getComknowRgltInfoCPBil() {
        comknowRgltInfoCP.setType(SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_BILL);
        return comknowRgltInfoCP;
    }


    /**
     * <p>[概 要] 「周知連絡」→「設備」の受け渡しパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受け渡しパラメータ
     */
    public IComknowRgltInfoCP getComknowRgltInfoCPEquip() {

        comknowRgltInfoCP.setType(SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_EQUIP);
        comknowRgltInfoCP.setSotiId(bilEquipInfoSrchRslt.getSotiId());
        return comknowRgltInfoCP;
    }


}


/*
 * $Log: OpeStatInfoDispCL.java,v $
 * Revision 1.4  2017/06/06 04:48:41  soya.suzuki
 * III-V1-5-10 変更 CDレビュー反映（1.インポート削除箇所に削除コメントを記載）
 *
 */