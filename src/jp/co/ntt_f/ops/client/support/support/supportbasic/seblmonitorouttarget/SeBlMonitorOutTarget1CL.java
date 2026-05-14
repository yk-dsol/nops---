package jp.co.ntt_f.ops.client.support.support.supportbasic.seblmonitorouttarget;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.swing.JTextField;
import javax.swing.plaf.basic.BasicComboBoxEditor;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
//CWK2-0030FC2 追加開始
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//CWK2-0030FC2 追加終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0030FC2 削除開始
////CWK2-0089 SI3 リソース改善 対応により追加
//import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
//CWK2-0030FC2 削除終了
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 修正行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCalendarPanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCalendarPanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseSpinner;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.SComMonitoringAreaParamSetter;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilDataCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCL;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.IBilSrchCallBack;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportEntryCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfoentrydivsel.SupportInfoEntryDivSelCL;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnNmConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch.BilDataReqBO;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryComboBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryResBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応情報登録(ＢＬ[監視対象外])1/2です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/2/21 リソース改善 対応。
 *            2006/5/12 CWK2-0012 FC バグ修正。
 *            2006/5/16 CWK2-0011FC バグ修正。
 *            2006/05/23 CWK2-0060FC 対応。
 *            2006/06/01 CWK2-0147FC 対応。
 *            2006/06/20 CWK2-0076 PT2 対応。
 *            2006/08/21 CWK2-0030FC2 対応。
 *            2008/01/24 v2_2-49 変更。</p>
 *            2008/01/23 v3_2-35 削除。</p>
 *            2012/03/30 II-V1-4 変更。</p>
 *            2012/08/31 CWII-1562 SIバグ修正。</p>
 *            2026/03/31 IV-V1-2-1 修正。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/2/21 千葉 哲也 CWK2-0089 SI3 リソース改善対応
 * @author 2006/5/12 相原 淳二 CWK2-0012 FC バグ修正
 * @author 2006/5/16 相原 淳二 CWK2-0011 FC バグ修正
 * @author 2006/05/23 内海 淳 CWK2-0060FC 対応
 * @author 2006/06/01 山中 泉 CWK2-0147FC 対応
 * @author 2006/06/20 相原 淳二 CWK2-0076 PT2 対応
 * @author 2006/08/21 内海 淳 CWK2-0030FC2 対応
 * @author 2007/01/24 田中 正晃 v2_2-49 変更
 * @author 2008/01/23 阿部 雄太 v3_2-35 削除
 * @author 2012/03/30 水野 陽一 II-V1-4 変更
 * @author 2012/08/31 林 範そく CWII-1562 SIバグ修正
 * @author 2026/03/31 西川 徹 IV-V1-2-1 修正
 */
public class SeBlMonitorOutTarget1CL
        extends AbstractSupportFrame
        implements IMessageReceiver, IBilSrchCallBack, IParameterReceiver {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SeBlMonitorOutTarget1CL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 対応情報登録(ＢＬ[監視対象外])1/2 の機能 ID です。
     */
    private static final String FUNCTION_ID = "F010603";

    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "対応情報登録(ＢＬ[監視対象外])1/2";

    /**
     * メッセージIDです。
     */
    private static final String MESSAGE_ID = "BF0503";

    /**
     * 入力必須チェックに失敗した場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String INDISP_WARNING_DIALOG = "CZ00001";

    /**
     * 警報発生日時>警報復旧日時の警告メッセージＩＤです。
     */
    //CWK2-0060FC 修正開始
    //private static final String NOT_RIGHTTIME_ERROR = "CF16012";
    private static final String NOT_RIGHTTIME_ERROR = "CF16013";
    //CWK2-0060FC 修正終了

    /**
     * 未来日時警告メッセージＩＤです。
     */
    private static final String IS_FUTURETIME_ERROR = "CZ00118";

    /**
     * 設定情報がクリアされた時の警告メッセージＩＤです。
     */
    private static final String AREA_SELECT_ERROR = "CF16008";

    // CWK2-0011 FC 追加開始
    /**
     * 複数画面が起動された時の警告メッセージＩＤです。
     */
    private static final String DIFFERENT_ERROR = "CF16014";

    /**
     * このクラスの唯一のインスタンスを格納する変数です。
     */
    private static SeBlMonitorOutTarget1CL thisInstance = null;

    // CWK2-0011 FC 追加終了
    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 情報種別パネルです。
     */
    private BasePanel johosbtPanel = null;

    /**
     * エリアパネルです。
     */
    private BasePanel areaPanel = null;

    /**
     * 発生日時パネルです。
     */
    private BasePanel generationDatePanel = null;

    /**
     * 業拡_警報種別パネルパネルです。
     */
    private BasePanel exbizKeihousbtPanel = null;

    /**
     * 情報種別ラベルです。
     */
    private BaseLabel johosbtLabel = null;

    /**
     * 情報種別コンボボックスです。
     */
    private BaseComboBox johosbtComboBox = null;

    /**
     * 情報区分ラベルです。
     */
    private BaseLabel johokbnLabel = null;

    /**
     * 情報区分コンボボックスです。
     */
    private BaseComboBox johokbnComboBox = null;

    /**
     * 対応優先度ラベルです。
     */
    private BaseLabel taioPriorityLabel = null;

    /**
     * 対応優先度コンボボックスです。
     */
    private BaseComboBox taioPriorityComboBox = null;

    /**
     * エリアラベルです。
     */
    private BaseLabel areaLabel = null;

    /**
     * エリアコンボボックスです。
     */
    private BaseComboBox areaComboBox = null;

    /**
     * 県域ラベルです。
     */
    private BaseLabel kenikiLabel = null;

    /**
     * 県域コンボボックスです。
     */
    private BaseComboBox kenikiComboBox = null;

    /**
     * サービスセンタラベルです。
     */
    private BaseLabel scLabel = null;

    /**
     * サービスセンタコンボボックスです。
     */
    private BaseComboBox scComboBox = null;

    /**
     * ビルラベルです。
     */
    private BaseLabel billLabel = null;

    /**
     * ビルコンボボックスです。
     */
    private BaseComboBox billComboBox = null;

    /**
     * フロアラベルです。
     */
    private BaseLabel floorLabel = null;

    /**
     * フロアコンボボックスです。
     */
    private BaseTextField floorText = null;

    /**
     * 設備ラベルです。
     */
    private BaseLabel setubiLabel = null;

    /**
     * 設備テキストフィールド。
     */
    private BaseTextField setubiText = null;

    /**
     * 号器ラベルです。
     */
    private BaseLabel goukiLabel = null;

    /**
     * 号器コンボボックスです。
     */
    private BaseTextField goukiText = null;

    /**
     * 資産管理会社ラベルです。
     */
    private BaseLabel sisnkaiLabel = null;

    /**
     * 資産管理会社コンボボックスです。
     */
    private BaseComboBox sisnkaiComboBox = null;

    /**
     * 資産管理事務所ラベルです。
     */
    private BaseLabel sisnjgshLabel = null;

    /**
     * 資産管理事務所コンボボックスです。
     */
    private BaseComboBox sisnjgshComboBox = null;

    /**
     * 警報種別ラベルです。
     */
    private BaseLabel keihousbtLabel = null;

    /**
     * 警報種別コンボボックスです。
     */
    private BaseComboBox keihousbtComboBox = null;

    /**
     * 警報内容ラベルです。
     */
    private BaseLabel keihouNaiyoLabel = null;

    /**
     * 警報内容テキストフィールドです。
     */
    private BaseTextField keihouNaiyoText = null;

    // v3_2-35 削除開始
    /**
     * 対応分類ラベルです。
     */
    //private BaseLabel taioBunruiLabel = null;

    /**
     * 対応分類コンボボックスです。
     */
    //private BaseComboBox taioBunruiComboBox = null;
    // v3_2-35 削除終了

    /**
     * 発生日時ラベルです。
     */
    private BaseLabel generationDateLabel = null;

    /**
     * 復旧日時ラベルです。
     */
    private BaseLabel restorationDateLabel = null;

    /**
     * 発生日時（時）ラベルです。
     */
    private BaseLabel generationDateHHLabel = null;

    /**
     * 発生日時（分）ラベルです。
     */
    private BaseLabel generationDateMMLabel = null;

    /**
     * 復旧日時（時）ラベルです。
     */
    private BaseLabel restorationDateHHLabel = null;

    /**
     * 復旧日時（分）ラベルです。
     */
    private BaseLabel restorationDateMMLabel = null;

    /**
     * 発生日時（時）スピンボタンです。
     */
    private BaseSpinner generationDateHHSpinner = null;

    /**
     * 発生日時（分）スピンボタンです。
     */
    private BaseSpinner generationDateMMSpinner = null;

    /**
     * 復旧日時（時）スピンボタンです。
     */
    private BaseSpinner restorationDateHHSpinner = null;

    /**
     * 復旧日時（分)スピンボタンです。
     */
    private BaseSpinner restorationDateMMSpinner = null;

    /**
     * 発生日時(日)パネルです。
     */
    private BaseCalendarPanel generationDateCalendarPanel = null;

    /**
     * 復旧日時（日）パネルです。
     */
    private BaseCalendarPanel restorationDateCalendarPanel = null;

    /**
     * 復旧日時ラベル(YYYY/MM/DD)です。
     */
    private BaseLabel restorationDate2Label = null;

    /**
     * 発生日時ラベル(YYYY/MM/DD)です。
     */
    private BaseLabel generationDate2Label = null;

    /**
     * ビル検索ボタンです。
     */
    private BaseButton searchBillButton = null;

    /**
     * クリアボタンです。
     */
    private BaseButton clearButton = null;

    /**
     * 戻るボタンです。
     */
    private BaseButton backButton = null;

    /**
     * 次へボタンです。
     */
    private BaseButton nextButton = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    // ****************************************************************************
    /**
     * 対応情報登録(ＢＬ[監視対象外])2/2画面です。
     */
    private SeBlMonitorOutTarget2CL nextPage = null;

    /**
     * 停電原因リストです。
     */
    private List teidenGeninList = null;

    /**
     * 初期データBOです。
     */
    private SupportEntryBO initDataBO = null;

    /**
     * イベント有効・無効フラグです。
     */
    private boolean invalFlg = true;

    /**
     * 親画面です。
     */
    private AbstractFrame parentFrame = null;

    /**
     * 受取情報です。
     */
    private SupportEntryCP cp;

    /**
     * レスポンス情報です。
     */
    private SupportEntryResBO resBO;

    /**
     * リクエスト情報です。
     */
    private SupportEntryReqBO reqBO;

    /**
     * Calendarインスタンスです。
     */
    private Calendar gCalendar = Calendar.getInstance();

    /**
     * 東西端末区分です。
     */
    private int opcKbn = Integer.parseInt(ClientCommonInfo.getInstance()
            .getConnOpcKbn());

    /**
     * 選択＆手入力できる項目の手入力値（退避）です。
     */
    private String[] comboInput = {"", "", ""};

    /**
     * ビル検索の子画面から遷移パラメータを受けるためのインターフェースです。
     */
    final IBilSrchCallBack callBackBil = this;

    /**
     * ビル検索の子画面から受け取った遷移パラメータです。
     */
    private List delivListBil = null;

    /**
     * ビル検索の子画面です。
     */
    private BilSrchCL bilSrchCL = null;

    /**
     * 終了フラグです。
     */
    private boolean endFlg = true;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(SeBlMonitorOutTarget1CL.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SeBlMonitorOutTarget1CL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // 機能IDを設定
        this.setFunctionId(FUNCTION_ID);

        // タイトル
        this.setTitle(FUNCTION_NAME);
        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
        //IV-V1-2-1 修正行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 835, 560));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 835 + GraphicsUtil.WINDOW_MARGIN_LEFT
             + GraphicsUtil.WINDOW_MARGIN_RIGHT, 560 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        this.setContentPane(getMainPanel());
        // 画面項目フォーカスを設定します。
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 情報種別コンボボックスフォーカスを設定します。
        order.addOrderComponent(getJohosbtComboBox());
        // 情報区分コンボボックスフォーカスを設定します。
        order.addOrderComponent(getJohokbnComboBox());
        // 対応優先コンボボックスフォーカスを設定します。
        order.addOrderComponent(getTaioPriorityComboBox());
        // エリアコンボボックスフォーカスを設定します。
        order.addOrderComponent(getAreaComboBox());
        // 県域コンボボックスフォーカスを設定します。
        order.addOrderComponent(getKenikiComboBox());
        // サービスセンタコンボボックスフォーカスを設定します。
        order.addOrderComponent(getScComboBox());
        // ビルコンボボックスフォーカスを設定します。
        order.addOrderComponent(getBillComboBox());
        // ビル検索ボタンフォーカスを設定します。
        order.addOrderComponent(getSearchBillButton());
        // クリアボタンフォーカスを設定します。
        order.addOrderComponent(getClearButton());
        // フロアテキストフィールドフォーカスを設定します。
        order.addOrderComponent(getFloorText());
        // 設備テキストフィールドフォーカスを設定します。
        order.addOrderComponent(getSetubiText());
        // 号器テキストフィールドフォーカスを設定します。
        order.addOrderComponent(getGoukiText());
        // 資産管理会社コンボボックスフォーカスを設定します。
        order.addOrderComponent(getSisnkaiComboBox());
        // 資産管理事務所コンボボックスフォーカスを設定します。
        order.addOrderComponent(getSisnjgshComboBox());
        // 警報種別コンボボックスフォーカスを設定します。
        order.addOrderComponent(getKeihousbtComboBox());
        // 警報内容コンボボックスフォーカスを設定します。
        order.addOrderComponent(getKeihouNaiyoText());
        // v3_2-35 削除開始
        // 対応分類コンボボックスフォーカスを設定します。
        //order.addOrderComponent(getTaioBunruiComboBox());
        // v3_2-35 削除終了
        // 発生日時フォーカスを設定します。
        order.addOrderComponent(getGenerationDateCalendarPanel());
        // 復旧日時フォーカスを設定します。
        order.addOrderComponent(getRestorationDateCalendarPanel());
        // 戻るボタンフォーカスを設定します。
        order.addOrderComponent(getBackButton());
        // 次へボタンフォーカスを設定します。
        order.addOrderComponent(getNextButton());
        // 閉じるボタンフォーカスを設定します。
        order.addOrderComponent(getCloseButton());
        // コンボボックスの非活性
        areaComboBox.setEnabled(false);
        kenikiComboBox.setEnabled(false);
        scComboBox.setEnabled(false);
        billComboBox.setEnabled(false);
        sisnkaiComboBox.setEnabled(false);
        // ボタンの非活性
        searchBillButton.setEnabled(false);
        clearButton.setEnabled(false);
        nextButton.setEnabled(false);
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(Object newParameter) {
        receiveParameter(null, newParameter);
    }

    /**
     * <p>[概 要] 1/2の画面からパラメータを受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame フレーム
     * @param newParameter パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame,
            Object newParameter) {
        parentFrame = newParentFrame;
        if (newParameter != null) {
            // 画面間パラメータを取得します。
            cp = (SupportEntryCP) newParameter;

            // 画面固定項目の生成
            doInitDisplay();

            // サーバから初期情報を取得し、画面に表示します。
            getInitData();
            // コンボボックスの解除
            billComboBox.setEnabled(true);
            sisnkaiComboBox.setEnabled(true);
            // ボタンを解除します
            searchBillButton.setEnabled(true);
            clearButton.setEnabled(true);
            nextButton.setEnabled(true);
        }
    }

    /**
     * <p>概 要] 初期データを取得します。</p>
     * <p>詳 細] 特にありません。</p>
     * <p>備 考] 特にありません。</p>
     */
    private void getInitData() {
        // リクエストＢＯを作成
        reqBO = getRequestBO();
        // コンボボックスの検索タイプをセットします。
        reqBO.setSrchType(null);
        // 初期表示フラグ
        reqBO.setInitFlg(true);
        // 対応IDをセット
        reqBO.setTaiouId(cp.getTaiouId());
        // 警報IDをセット
        reqBO.setKeihoId(cp.getKeihoId());
        // 東西ＯＰＣ識別ＣＤをセット
        opcKbn = getPocSbtCl(cp.getOpcSbtCd(), NullValueConstants.INT_NULL, true);
        reqBO.setOpcSbtCd(opcKbn);
        // 激甚フラグを設定します。
        reqBO.setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());
        // 激甚フラグが「切り替え・引渡し中」の場合、登録画面を閉じる。
        if (isGekijin(opcKbn)) {
            closeActionPerformed();
        }

        // 初期表示処理を非同期で行うスレッド
        SComEventThread thrd = new SComEventThread(this, reqBO);
        thrd.start();
    }

    /**
     * <p>概 要] リクエストBOの共通項目をセットします。</p>
     * <p>詳 細] 特にありません。</p>
     * <p>備 考] 特にありません。</p>
     * @return リクエストBO
     */
    private SupportEntryReqBO getRequestBO() {
        SupportEntryReqBO requestBO = new SupportEntryReqBO();
        // メッセージIDをセットする
        requestBO.setMessageId(MESSAGE_ID);

        // 処理区分をセット
        requestBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
        // 端末情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
        // 端末区分を設定します。
        requestBO.setTermId(clientInfo.getTermId());
        // ユーザ区分を設定します。
        requestBO.setUserKbnCd(clientInfo.getUserKbnCd());
        // 全国OPCフラグをセットします。
        boolean allOpcFlg = true;
        if (clientInfo.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                || clientInfo.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
            allOpcFlg = clientInfo.isAllAreasClient();
        }
        requestBO.setAllOpcFlg(allOpcFlg);

        // ブロック支店存在フラグ
        if (clientInfo.getSitenCd() != null && clientInfo.getSitenCd().length > 0) {
            requestBO.setSitenFlg(1);
        } else {
            requestBO.setSitenFlg(0);
        }

        // 送信元機能名をセット
        requestBO.setSenderFunctionId(FUNCTION_ID);
        requestBO.setSenderFunctionName(FUNCTION_NAME);
        // 呼び出し元をセットする。
        requestBO.setCallOrigin(SupportEntryReqBO.CALL_ORIGIN_INDIVIDUAL);
        // 対応要求種別CDをセット
        requestBO.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT);
        return requestBO;
    }

    /**
     * <p>[概 要] 画面中固定項目の表示（初期のみ）を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void doInitDisplay() {
        // 情報区分コンボボックス
        BaseComboBoxItem item = new BaseComboBoxItem(JohoKbnNmConstants.STR_BL
                + "（" + JohoKbnNmConstants.STR_MONITOR_OFF + "）",
                String.valueOf(JohoKbnCdConstants.BL_MONITOR_OFF));
        johokbnComboBox.addBaseComboBoxItem(item);

        // 発生日時（初期表示はシステム日時で表示します 2005/07/16 唐）
        gCalendar.setTime(new Date());
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
        // 発生日時（年月日）
        generationDateCalendarPanel.setDate(dateFormat.format(gCalendar.getTime()));
        // 発生日時（時）
        generationDateHHSpinner.setValue(new Integer(gCalendar.get(Calendar.HOUR_OF_DAY)));
        // 発生日時（分）
        generationDateMMSpinner.setValue(new Integer(gCalendar.get(Calendar.MINUTE)));
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        if (answer == DialogConstants.OK_OPTION && endFlg) {
            // ＯＫが押されたとき処理を終了する。
            closeActionPerformed();
        }
    }

    /**
     * <p>概 要] 画面終了時に呼ばれます。</p>
     * <p>詳 細] 特にありません。</p>
     * <p>備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // フレームを破棄
        if (nextPage != null) {
            nextPage.dispose();
            // CWK2-0011 FC 追加開始
            // 対応情報登録(ＢＬ[監視対象外])2/2画面のインスタンスを開放
            SeBlMonitorOutTarget2CL.disposeInstance();
            // CWK2-0011 FC 追加終了
        }

        dispose();
        // CWK2-0011 FC 追加開始
        // 対応情報登録(ＢＬ[監視対象外])1/2画面のインスタンスを開放
        SeBlMonitorOutTarget1CL.disposeInstance();
        // CWK2-0011 FC 追加終了
    }

    /**
     * <p>[概 要] サーバからのレスポンスメッセージを受信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message レスポンスメッセージ
     */
    public void receiveMessage(ICsMessage message) {
        if (message != null) {
            resBO = (SupportEntryResBO) message;

            if (resBO.isProcessResultError()) {
                if (resBO.getProcessResult()
                        .equals(ProcessResultConstants.ERROR)) {
                    endFlg = reqBO.getInitFlg();
                    return;
                }
            }

            // 画面表示します
            if (reqBO.getDesisionType() == AbstractSupportRequestMsgBO.DESISION_TYPE_P_1) {
                // 画面表示します。
                doResultDisplay();
                endFlg = false;
            }
        }
    }

    /**
     * <p>[概 要] 画面表示です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void doResultDisplay() {
        // コンボボックスBOの取得
        SupportEntryComboBO combBO = new SupportEntryComboBO();
        if (resBO.getComboData() != null) {
            combBO = resBO.getComboData();
        }
        // データBOの取得
        SupportEntryBO dataBO = new SupportEntryBO();
        if (resBO.getEntryData() != null) {
            dataBO = resBO.getEntryData();
        }

        // イベントを無効にする
        invalFlg = true;
        String selCode = "";
        boolean oyaFlg = false;
        // エリアコンボボックス
        List wkList = combBO.getAreaResultList();
        if (wkList != null && wkList.size() > 0) {
            selCode = "";
            if (dataBO.getSitenCd() != NullValueConstants.INT_NULL) {
                selCode = Integer.toString(dataBO.getSitenCd());
            }
            setComboboxList(areaComboBox,
                    wkList,
                    SupportEntryComboBO.SITEN_NM,
                    SupportEntryComboBO.SITEN_CD,
                    selCode,
                    SupportEntryComboBO.OPSSBT_CD);
        }
        oyaFlg = (areaComboBox.getSelectedIndex() > 0);
        // 県域コンボボックス
        wkList = combBO.getPreRegResultList();
        if (oyaFlg && wkList != null && wkList.size() > 0) {
            selCode = "";
            if (dataBO.getEigyoCd() != NullValueConstants.INT_NULL) {
                selCode = Integer.toString(dataBO.getEigyoCd());
            }
            setComboboxList(kenikiComboBox,
                    wkList,
                    SupportEntryComboBO.EIGYO_NM,
                    SupportEntryComboBO.EIGYO_CD,
                    selCode);
        }
        oyaFlg = (kenikiComboBox.getSelectedIndex() > 0);
        // サービスセンタコンボボックス
        wkList = combBO.getServCntResultList();
        if (oyaFlg && wkList != null && wkList.size() > 0) {
            selCode = "";
            if (dataBO.getScCd() != NullValueConstants.INT_NULL) {
                selCode = Integer.toString(dataBO.getScCd());
            }
            setComboboxList(scComboBox,
                    wkList,
                    SupportEntryComboBO.SC_NM,
                    SupportEntryComboBO.SC_CD,
                    selCode);
        }
        // ビルコンボボックス
        wkList = combBO.getBillCntResultList();
        if (wkList != null && wkList.size() > 0) {
            selCode = "";
            if (dataBO.getBillId() != null) {
                selCode = dataBO.getBillId();
            }
            setComboboxList(billComboBox,
                    wkList,
                    SupportEntryComboBO.BILL_NM,
                    SupportEntryComboBO.BILL_ID,
                    selCode);
        }
        // 資産管理会社コンボボックス
        wkList = combBO.getSisanKResultList();
        if (wkList != null && wkList.size() > 0) {
            selCode = "";
            if (dataBO.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
                selCode = Integer.toString(dataBO.getSisnkaiSotaCd());
            }
            setComboboxList(sisnkaiComboBox,
                    wkList,
                    SupportEntryComboBO.SISNKAI_NM,
                    SupportEntryComboBO.SISNKAI_CD,
                    selCode);
        }

        // 資産事務所コンボボックス
        wkList = combBO.getSisanJResultList();
        if (wkList != null && wkList.size() > 0) {
            selCode = "";
            if (dataBO.getSisnjgshCd() != NullValueConstants.INT_NULL) {
                selCode = Integer.toString(dataBO.getSisnjgshCd());
            }
            setComboboxList(sisnjgshComboBox,
                    wkList,
                    SupportEntryComboBO.SISNJGSH_NM,
                    SupportEntryComboBO.SISNJGSH_CD,
                    selCode);
        }

        // コンボボックスの選択を変わった場合、手入力値を復活
        if (!reqBO.getInitFlg()) {
            // ビル手入力値
            if (comboInput[0].length() != 0) {
                setComboboxText(billComboBox, comboInput[0]);
            }
            // 資産管理会社手入力値
            if (comboInput[1].length() != 0) {
                setComboboxText(sisnkaiComboBox, comboInput[1]);
            }
            // 資産事務所手入力値
            if (comboInput[2].length() != 0) {
                setComboboxText(sisnjgshComboBox, comboInput[2]);
            }
        } else {
            // 初期の場合、データBOを退避します。
            initDataBO = dataBO;

            // 停電原因リストの退避
            teidenGeninList = combBO.getTeidenResultList();
            // ビル名称のみ存在する場合
            if (billComboBox.getSelectedIndex() <= 0
                    && dataBO.getBillTaNm() != null) {
                setComboboxText(billComboBox, dataBO.getBillTaNm());
            }
            // 資産管理会社名称のみ存在する場合
            if (sisnkaiComboBox.getSelectedIndex() <= 0
                    && dataBO.getSisnkaiTaNm() != null) {
                setComboboxText(sisnkaiComboBox, dataBO.getSisnkaiTaNm());
            }
            // 資産事務所名称のみ存在する場合
            if (sisnjgshComboBox.getSelectedIndex() <= 0
                    && dataBO.getSisnjgshNm() != null) {
                setComboboxText(sisnjgshComboBox, dataBO.getSisnjgshNm());
            }
            // フロア名称存在する場合
            if (dataBO.getFloorTaNm() != null) {
                floorText.setText(dataBO.getFloorTaNm());
            }
            // 設備名称存在する場合
            if (dataBO.getTaiouSotNm() != null) {
                setubiText.setText(dataBO.getTaiouSotNm());
            }
            // 号器存在する場合
            if (dataBO.getGoki() != NullValueConstants.INT_NULL) {
                goukiText.setText(String.valueOf(dataBO.getGoki()));
            }
            // 警報内容存在する場合
            if (dataBO.getKeihouTaNm() != null) {
                keihouNaiyoText.setText(dataBO.getKeihouTaNm());
            }
            // 発生日時、復旧日時
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
            if (dataBO.getHatuDt() != null) {
                gCalendar.setTime(dataBO.getHatuDt());
                // 発生日時（年月日）
                generationDateCalendarPanel.setDate(dateFormat.format(gCalendar.getTime()));
                // 発生日時（時）
                generationDateHHSpinner.setValue(new Integer(gCalendar.get(Calendar.HOUR_OF_DAY)));
                // 発生日時（分）
                generationDateMMSpinner.setValue(new Integer(gCalendar.get(Calendar.MINUTE)));
            }
            if (dataBO.getHukuDt() != null) {
                gCalendar.setTime(dataBO.getHukuDt());
                // 復旧日時（時）
                restorationDateHHSpinner.setValue(new Integer(gCalendar.get(Calendar.HOUR_OF_DAY)));
                // 復旧日時（分）
                restorationDateMMSpinner.setValue(new Integer(gCalendar.get(Calendar.MINUTE)));
                // 復旧日時（年月日）
                restorationDateCalendarPanel.setDate(dateFormat.format(gCalendar.getTime()));
            }

            // 情報種別コンボボックス
            wkList = combBO.getJyohoSbtResultList();
            if (wkList != null && wkList.size() > 0) {
                selCode = "";
                if (dataBO.getJohosbtCd() != NullValueConstants.INT_NULL) {
                    selCode = Integer.toString(dataBO.getJohosbtCd());
                }
                setComboboxList(johosbtComboBox,
                        wkList,
                        SupportEntryComboBO.JOHOSBT_NM,
                        SupportEntryComboBO.JOHOSBT_CD,
                        selCode);
            }
            // 対応優先度コンボボックス
            wkList = combBO.getTaiouUsenResultList();
            if (wkList != null && wkList.size() > 0) {
                selCode = "";
                if (dataBO.getTaiouYusenCd() != NullValueConstants.INT_NULL) {
                    selCode = Integer.toString(dataBO.getTaiouYusenCd());
                }
                setComboboxList(taioPriorityComboBox,
                        wkList,
                        SupportEntryComboBO.TAIOU_YUSEN_NM,
                        SupportEntryComboBO.TAIOU_YUSEN_CD,
                        selCode);
            }
            // v3_2-35 削除開始
            // 対応分類コンボボックス
            //wkList = combBO.getTaiouBnriResultList();
            //if (wkList != null && wkList.size() > 0) {
            //    selCode = "";
            //    if (dataBO.getTaioubunruiCd() != NullValueConstants.INT_NULL) {
            //        selCode = Integer.toString(dataBO.getTaioubunruiCd());
            //    }
            //    setComboboxList(taioBunruiComboBox,
            //            wkList,
            //            SupportEntryComboBO.TAIOUBUNRUI_NM,
            //            SupportEntryComboBO.TAIOUBUNRUI_CD,
            //            selCode);
            //}
            // v3_2-35 削除終了
            // 警報種別コンボボックス
            wkList = combBO.getKeihouSbtResultList();
            if (wkList != null && wkList.size() > 0) {
                selCode = "";
                if (dataBO.getKeihousbtCd() != NullValueConstants.INT_NULL) {
                    selCode = Integer.toString(dataBO.getKeihousbtCd());
                }
                setComboboxList(keihousbtComboBox,
                        wkList,
                        SupportEntryComboBO.KEIHOUSBT_NM,
                        SupportEntryComboBO.KEIHOUSBT_CD,
                        selCode);
            }
            // ２ページ目を初期化します。
            if (nextPage == null) {
                nextPage = new SeBlMonitorOutTarget2CL();
                // 次の画面へ渡すCPを生成します。
                nextPage.receiveParameter(this, dataBO);
                nextPage.setVisible(false);
            }
        }
        invalFlg = false;
    }

    /**
     * <p>[概 要] コンボボックス選択値が変更された場合、呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param idx ウインドウイベント
     */
    protected void combAreaChangeActionPerformed(int idx) {

        // 画面表示中イベントを無効にする
        if (invalFlg) {
            return;
        }
        // 検索フラグ
        String[] srchFlg = {"", "", "", "", "", "", "", ""};
        String srchType = "";
        for (int i = 0; i < srchFlg.length; i++) {
            srchFlg[i] = SupportEntryReqBO.SEARCH_TYPE_OFF;
        }

        // 画面検索条件の取得
        String sitendCd = areaComboBox.getSelectedCode();
        String eigyoCd = kenikiComboBox.getSelectedCode();
        String scCd = scComboBox.getSelectedCode();
        // IV-V1-2-1 削除行
        //String billId = billComboBox.getSelectedCode();
        String sisanCd = sisnkaiComboBox.getSelectedCode();

        // コンボボックスの配列を生成する
        BaseComboBox[] cbx = new BaseComboBox[] {areaComboBox, kenikiComboBox,
                scComboBox, billComboBox};

        // リクエストＢＯを作成
        reqBO = getRequestBO();
        SupportEntryBO dataBO = new SupportEntryBO();

        // エリアを選択した場合
        if (idx == 0) {
            // エリア以下のコンボボックスをクリア、サービスセンタまで不活性
            for (int i = 3; i > 0; i--) {
                cbx[i].removeAllItems();
                if (i < 3) {
                    cbx[i].setEnabled(false);
                }
            }
            if (areaComboBox.getSelectedIndex() <= 0) {
                // ビル手入力値
                if (comboInput[0].length() != 0) {
                    setComboboxText(billComboBox, comboInput[0]);
                }
                return;
            }
            // 検索フラグをタイプ１でセットします。
            dataBO.setSitenCd(Integer.parseInt(sitendCd.substring(1)));
            srchFlg[1] = SupportEntryReqBO.SEARCH_TYPE_ON;
        }

        // 県域を選択した場合
        if (idx == 1) {
            // 県域以下のコンボボックスをクリア、サービスセンタまで不活性
            for (int i = 3; i > 1; i--) {
                cbx[i].removeAllItems();
                if (i < 3) {
                    cbx[i].setEnabled(false);
                }
            }
            if (kenikiComboBox.getSelectedIndex() <= 0) {
                // ビル手入力値
                if (comboInput[0].length() != 0) {
                    setComboboxText(billComboBox, comboInput[0]);
                }
                return;
            }
            // 検索フラグをタイプ１でセットします。
            dataBO.setSitenCd(Integer.parseInt(sitendCd.substring(1)));
            dataBO.setEigyoCd(Integer.parseInt(eigyoCd));
            srchFlg[2] = SupportEntryReqBO.SEARCH_TYPE_ON;
        }

        // サービスセンタを選択した場合
        if (idx == 2) {
            // ビルコンボボックスをクリア
            billComboBox.removeAllItems();
            if (scComboBox.getSelectedIndex() <= 0) {
                // ビル手入力値
                if (comboInput[0].length() != 0) {
                    setComboboxText(billComboBox, comboInput[0]);
                }
                return;
            }
            // 検索フラグをタイプ１でセットします。
            dataBO.setSitenCd(Integer.parseInt(sitendCd.substring(1)));
            dataBO.setEigyoCd(Integer.parseInt(eigyoCd));
            dataBO.setScCd(Integer.parseInt(scCd));
            srchFlg[3] = SupportEntryReqBO.SEARCH_TYPE_ON;
        }

        // 資産管理会社を選択した場合
        if (idx == 3) {
            // ビルコンボボックスをクリア
            sisnjgshComboBox.removeAllItems();
            if (sisnkaiComboBox.getSelectedIndex() <= 0) {
                // 資産事務所手入力値
                if (comboInput[2].length() != 0) {
                    setComboboxText(sisnjgshComboBox, comboInput[2]);
                }
                return;
            }
            // 検索フラグをタイプ１でセットします。
            dataBO.setSisnkaiSotaCd(Integer.parseInt(sisanCd));
            srchFlg[7] = SupportEntryReqBO.SEARCH_TYPE_ON;
        }

        // 初期フラグをセットする
        reqBO.setInitFlg(false);
        // データBOをセット
        reqBO.setEntryData(dataBO);
        // 東西ＯＰＣ識別ＣＤをセット
        int opcSbtCd = opcKbn;
        if (sitendCd != null && sitendCd.length() > 0) {
            // エリアを選択した場合
            opcSbtCd = Integer.parseInt(sitendCd.substring(0, 1));
        }
        // 東西ＯＰＣ識別ＣＤをセット
        reqBO.setOpcSbtCd(opcSbtCd);

        // 激甚フラグを設定します。
        reqBO.setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());

        // 検索タイプを生成します。
        for (int j = 0; j < srchFlg.length; j++) {
            srchType = srchType + srchFlg[j];
        }
        reqBO.setSrchType(srchType);

        // 画面再処理を非同期で行うスレッド
        SComEventThread thrd = new SComEventThread(this, reqBO, true);
        thrd.start();
    }

    /**
     * <p>[概 要] 次へボタン押下時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void toNextPage() {
        // 入力チェックをします。
        if (!isInputChkOk()) {
            return;
        }
        // 画面入力情報をセットします。
        setInputInfoToDataBO();
        // 次の画面へ遷移します。
        nextPage.setVisible(true);
        // 該当画面が隠します。
        this.setVisible(false);
    }

    /**
     * <p>[概 要] 戻るボタン押下時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void backToMenu() {
        // メニュー画面を生成します。
        // CWK2-0076 PT2 修正開始
        SupportInfoEntryDivSelCL frame = SupportInfoEntryDivSelCL.getInstance();
//        SupportInfoEntryDivSelCL frame = new SupportInfoEntryDivSelCL();
        // CWK2-0076 PT2 修正終了
        // 情報区分をセットします。
        frame.receiveParameter(parentFrame, cp.getDivSel());
        // メニュー画面へ遷移します。
        frame.setVisible(true);

        // 該当画面を消去します。
        closeActionPerformed();
    }

    /**
     * <p>[概 要] 画面入力項目の入力チェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return チェック結果
     */
    private boolean isInputChkOk() {
        // 必須チェック
        BaseComboBox[] cbx = new BaseComboBox[] {johosbtComboBox,
                taioPriorityComboBox, areaComboBox, kenikiComboBox};
        final String[] itemName = {"情報種別", "対応優先度", "エリア", "県域", "発生日時", "復旧日時"};

        // 未入力項目名称
        String notIputItem = "";
        for (int i = 0; i < cbx.length; i++) {
            if (cbx[i].getSelectedIndex() <= 0) {
                notIputItem = itemName[i];
                break;
            }
        }
        // 未入力項目があれば、エラーメッセージを表示します。
        if (StringUtil.rtrim(notIputItem).length() > 0) {
            hissuErrorMsgDlg(INDISP_WARNING_DIALOG, new String[] {notIputItem});
            return false;
        }

        // 発生日時の必須チェック
        String startTime = generationDateCalendarPanel.getDate();
        if (startTime == null || StringUtil.rtrim(startTime).length() <= 0) {
            hissuErrorMsgDlg(INDISP_WARNING_DIALOG, new String[] {itemName[4]});
            return false;
        }

        // 発生日時と復旧日時の前後チェックします。
        Timestamp startMdt = null;
        Timestamp endMdt = null;
        String[] startDt = startTime.split("/");

        // 発生日時
        gCalendar.set(Integer.parseInt(startDt[0]),
                Integer.parseInt(startDt[1]) - 1,
                Integer.parseInt(startDt[2]),
                ((Integer) generationDateHHSpinner.getValue()).intValue(),
                ((Integer) generationDateMMSpinner.getValue()).intValue(),
                0);
        gCalendar.set(Calendar.MILLISECOND, 0);
        startMdt = new Timestamp(gCalendar.getTimeInMillis());
        // 未来日時チェック
        Timestamp nowTime = new Timestamp((new Date()).getTime());
        if (startMdt.after(nowTime)) {
            hissuErrorMsgDlg(IS_FUTURETIME_ERROR, new String[] {
                    "発生日時"});
            return false;
        }

        String endTime = restorationDateCalendarPanel.getDate();
        if (endTime != null && StringUtil.rtrim(endTime).length() > 0) {
                String[] endDt = endTime.split("/");
            // 復旧日時
            gCalendar.set(Integer.parseInt(endDt[0]),
                    Integer.parseInt(endDt[1]) - 1,
                    Integer.parseInt(endDt[2]),
                    ((Integer) restorationDateHHSpinner.getValue()).intValue(),
                    ((Integer) restorationDateMMSpinner.getValue()).intValue(),
                    0);
            gCalendar.set(Calendar.MILLISECOND, 0);
            endMdt = new Timestamp(gCalendar.getTimeInMillis());

            // 未来日時チェック
            if (endMdt.after(nowTime)) {
                hissuErrorMsgDlg(IS_FUTURETIME_ERROR, new String[] {
                        "復旧日時"});
                return false;
            }

            // 発生日時 > 復旧日時の場合
            if (startMdt.after(endMdt)) {
                hissuErrorMsgDlg(NOT_RIGHTTIME_ERROR, new String[] {
                        "発生日時", "復旧日時"});
                return false;
            }
        }
        return true;
    }

    /**
     * <p>[概 要] 次へボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 画面へ入力した値とコンボボックスの値を次の画面へ渡します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setInputInfoToDataBO() {
        // 画面にセットされた情報をBOに格納します。
        // エリア情報セット
        int sitenCd = getComboSelCode(areaComboBox);
        if (sitenCd != NullValueConstants.INT_NULL) {
            sitenCd = Integer.parseInt(areaComboBox.getSelectedCode().substring(1));
        }
        initDataBO.setSitenCd(sitenCd);
        initDataBO.setSitenNm(getComboSelName(areaComboBox));
        // エリアの東西OPC識別コード
        initDataBO.setOpcSbtCd(Integer
                .parseInt(areaComboBox.getSelectedCode().substring(0, 1)));

        // 県域情報セット
        initDataBO.setEigyoCd(getComboSelCode(kenikiComboBox));
        initDataBO.setEigyoNm(getComboSelName(kenikiComboBox));

        // サービスセンタ情報セット
        initDataBO.setScCd(getComboSelCode(scComboBox));
        initDataBO.setScNm(getComboSelName(scComboBox));

        // ビル情報セット
        if (comboInput[0].length() > 0) {
            initDataBO.setBillTaNm(comboInput[0]);
            initDataBO.setBillId(null);
        } else {
            if (billComboBox.getSelectedIndex() > 0) {
                initDataBO.setBillId(billComboBox.getSelectedCode());
                initDataBO.setBillTaNm(billComboBox.getSelectedItem()
                        .toString());
            } else {
                initDataBO.setBillTaNm(null);
                initDataBO.setBillId(null);
            }
        }

        // フロア情報セット
        String wkStr = trimAll(floorText.getText());
        initDataBO.setFloorCd(NullValueConstants.INT_NULL);
        if (wkStr == null || wkStr.trim().length() == 0) {
            initDataBO.setFloorTaNm(null);
        } else {
            initDataBO.setFloorTaNm(wkStr.trim());
        }

        // 設備情報セット
        wkStr = trimAll(setubiText.getText());
        initDataBO.setSotiId(null);
        if (wkStr == null || wkStr.trim().length() == 0) {
            initDataBO.setTaiouSotNm(null);
        } else {
            initDataBO.setTaiouSotNm(wkStr.trim());
        }

        // 号器情報セット
        wkStr = trimAll(goukiText.getText());
        initDataBO.setGoki(NullValueConstants.INT_NULL);
        if (wkStr == null || wkStr.trim().length() == 0) {
            initDataBO.setGoki(NullValueConstants.INT_NULL);
        } else {
            initDataBO.setGoki(Integer.parseInt(wkStr.trim()));
        }

        // 資産管理会社情報セット
        if (comboInput[1].length() > 0) {
            initDataBO.setSisnkaiTaNm(comboInput[1]);
            initDataBO.setSisnkaiSotaCd(NullValueConstants.INT_NULL);
        } else {
            if (sisnkaiComboBox.getSelectedIndex() > 0) {
                initDataBO.setSisnkaiSotaCd(Integer.parseInt(sisnkaiComboBox.getSelectedCode()));
                initDataBO.setSisnkaiTaNm(sisnkaiComboBox.getSelectedItem()
                        .toString());
            } else {
                initDataBO.setSisnkaiTaNm(null);
                initDataBO.setSisnkaiSotaCd(NullValueConstants.INT_NULL);
            }
        }

        // 資産管理事業所情報セット
        if (comboInput[2].length() > 0) {
            initDataBO.setSisnjgshNm(comboInput[2]);
            initDataBO.setSisnjgshCd(NullValueConstants.INT_NULL);
        } else {
            if (sisnjgshComboBox.getSelectedIndex() > 0) {
                initDataBO.setSisnjgshCd(Integer.parseInt(sisnjgshComboBox.getSelectedCode()));
                initDataBO.setSisnjgshNm(sisnjgshComboBox.getSelectedItem()
                        .toString());
            } else {
                initDataBO.setSisnjgshNm(null);
                initDataBO.setSisnjgshCd(NullValueConstants.INT_NULL);
            }
        }

        // 情報種別情報セット
        initDataBO.setJohosbtCd(getComboSelCode(johosbtComboBox));

        // 情報区分セット
        initDataBO.setJohokbnCd(JohoKbnCdConstants.BL_MONITOR_OFF);

        // 対応優先度セット
        initDataBO.setTaiouYusenCd(getComboSelCode(taioPriorityComboBox));

        // 警報種別セット
        initDataBO.setKeihousbtCd(getComboSelCode(keihousbtComboBox));

        // v3_2-35 削除開始
        // 対応分類
        //initDataBO.setTaioubunruiCd(getComboSelCode(taioBunruiComboBox));
        // v3_2-35 削除終了

        // 警報内容
        wkStr = trimAll(keihouNaiyoText.getText());
        if (wkStr == null || wkStr.trim().length() == 0) {
            initDataBO.setKeihouTaNm(null);
        } else {
            initDataBO.setKeihouTaNm(wkStr.trim());
        }

        // 発生日時と復旧日時を取得します。
        String startTime = generationDateCalendarPanel.getDate();
        String endTime = restorationDateCalendarPanel.getDate();
        Timestamp startMdt = null;
        Timestamp endMdt = null;
        // 発生日時
        if (startTime != null && startTime.length() > 0) {
            String[] startDt = startTime.split("/");
            gCalendar.set(Integer.parseInt(startDt[0]),
                    Integer.parseInt(startDt[1]) - 1,
                    Integer.parseInt(startDt[2]),
                    ((Integer) generationDateHHSpinner.getValue()).intValue(),
                    ((Integer) generationDateMMSpinner.getValue()).intValue(),
                    0);
            gCalendar.set(Calendar.MILLISECOND, 0);
            startMdt = new Timestamp(gCalendar.getTimeInMillis());
        }
        // 復旧日時
        if (endTime != null && endTime.length() > 0) {
            String[] endDt = endTime.split("/");
            gCalendar.set(Integer.parseInt(endDt[0]),
                    Integer.parseInt(endDt[1]) - 1,
                    Integer.parseInt(endDt[2]),
                    ((Integer) restorationDateHHSpinner.getValue()).intValue(),
                    ((Integer) restorationDateMMSpinner.getValue()).intValue(),
                    0);
            gCalendar.set(Calendar.MILLISECOND, 0);
            endMdt = new Timestamp(gCalendar.getTimeInMillis());
        }
        initDataBO.setHatuDt(startMdt);
        initDataBO.setHukuDt(endMdt);

        // 発生復旧フラグ
        initDataBO.setHeHuFlg(HeHuFlgConstants.GENERATING);
        // 端末情報からセット
        // 発行支店コード
        int[] sitenhCd = ClientCommonInfo.getInstance().getSitenCd();
        if (sitenhCd != null) {
            initDataBO.setHaSitenCd(sitenhCd[0]);
        }
        // 発行者ユーザ区分
        initDataBO.setHaUserkbnCd(ClientCommonInfo.getInstance().getUserKbnCd());
    }

    /**
     * <p>[概 要] コンボボックスの選択値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param combBox エラーの種類
     * @return 選択されたコード値
     */
    private int getComboSelCode(BaseComboBox combBox) {
        int selectedIdx = combBox.getSelectedIndex();
        int wkSelCd = NullValueConstants.INT_NULL;
        if (selectedIdx > 0) {
            wkSelCd = Integer.parseInt(combBox.getSelectedCode());
        }
        return wkSelCd;
    }

    /**
     * <p>[概 要] コンボボックスの選択名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param combBox エラーの種類
     * @return 選択されたコード値
     */
    private String getComboSelName(BaseComboBox combBox) {
        int selectedIdx = combBox.getSelectedIndex();
        String wkSelNm = null;
        if (selectedIdx > 0) {
            wkSelNm = combBox.getSelectedItem().toString();
        }
        return wkSelNm;
    }


    /**
     * <p>[概 要] エラーダイアログを出します。</p>
     * <p>[詳 細] 必須入力エラーダイアログを出します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param errKind エラーの種類
     * @param errText エラーメッセージ文
     */
    private void hissuErrorMsgDlg(String errKind, String[] errText) {

        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
        BaseDialog dialog = BaseDialog.createDialog(this,
                this.getTitle(),
                sdf.format(new Date()),
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR,
                errKind,
                errText);

        // ダイアログを表示します。
        dialog.showDialog();
    }

    /**
     * <p>[概 要] 選択＆手入力できるコンボボックスの手入力値を退避します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param idx 項目の順番
     */
    private void setComboInputData(int idx) {
        if (invalFlg) {
            return;
        }
        // コンボボックスの配列を生成する
        BaseComboBox[] cbx = new BaseComboBox[] {billComboBox, sisnkaiComboBox,
                sisnjgshComboBox};
        String selectCd = cbx[idx].getSelectedCode();
        String selectNm = cbx[idx].getSelectedItem().toString();
        // 手入力値が選択されたコードに対しての名称と違った場合
        if (selectCd.equals(selectNm)) {
            comboInput[idx] = getComboboxText(cbx[idx]);
        } else {
            comboInput[idx] = "";
        }
    }

    /**
     * <p>[概 要] 子画面から遷移パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ビル検索画面呼び出しに必要です。</p>
     * @param newDelivListBil 結果
     */
    public void bilSrchCallBack(List newDelivListBil) {
        this.delivListBil = newDelivListBil;

        // 戻り値が取得できた場合、戻り値を設定します。
        if (delivListBil.size() > 0) {
            BilDataCP bilDataCp = (BilDataCP) delivListBil.get(0);
            if (MHH.isDebug()) {
                MHH.debug("ビル検索戻りパラメータ:" + bilDataCp.toString());
            }

            // エリア～設備種別群をクリアします。
            SupportEntryBO srchBo = new SupportEntryBO();
            srchBo.setSitenCd(bilDataCp.getSitenCd());
            srchBo.setEigyoCd(bilDataCp.getEigyoCd());
            srchBo.setScCd(bilDataCp.getScCd());
            srchBo.setBillId(bilDataCp.getBillId());

            String srchType = getNewSrchType(srchBo);
            // 画面設定情報が変わったかどうかを判断する
            if (srchType.equals("00000000")) {
                if (comboInput[0].length() != 0) {
                    setComboboxText(billComboBox, comboInput[0]);
                }
                return;
            }
            // データBOを作成
            reqBO.setEntryData(srchBo);
            // 検索タイプをセットします。
            reqBO.setSrchType(srchType);
            // 初期処理フラグをセットします
            reqBO.setInitFlg(false);
            // 東西ＯＰＣ識別ＣＤをセット
            int opcSbtCd = bilDataCp.getOpssbtCd();
            reqBO.setOpcSbtCd(opcSbtCd);
            // 激甚フラグを設定します。
            reqBO.setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());

            // 初期表示処理を非同期で行うスレッド
            SComEventThread thrd = new SComEventThread(this, reqBO);
            thrd.start();
        }
    }

    /**
     * <p>[概 要] 情報種別ラベルを返します。</p>*
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報種別ラベル
     */
    private BaseLabel getJohosbtLabel() {
        if (johosbtLabel == null) {
            johosbtLabel = new BaseLabel();
            johosbtLabel.setBounds(10, 10, 65, 25);
            johosbtLabel.setFont(FontFactory.getDefaultBoldFont());
            johosbtLabel.setText("情報種別：");
        }
        return johosbtLabel;
    }

    /**
     * <p>[概 要] 情報種別コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報種別コンボボックス
     */
    private BaseComboBox getJohosbtComboBox() {
        if (johosbtComboBox == null) {
            johosbtComboBox = new BaseComboBox();
            johosbtComboBox.setBounds(80, 10, 95, 25);
            johosbtComboBox.setLimitLen(20, false);
        }
        return johosbtComboBox;
    }

    /**
     * <p>[概 要] 情報区分ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報区分ラベル
     */
    private BaseLabel getJohokbnLabel() {
        if (johokbnLabel == null) {
            johokbnLabel = new BaseLabel();
            johokbnLabel.setBounds(230, 10, 65, 25);
            johokbnLabel.setFont(FontFactory.getDefaultBoldFont());
            johokbnLabel.setText("情報区分：");
        }
        return johokbnLabel;
    }

    /**
     * <p>[概 要] 情報区分コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報区分コンボボックス
     */
    private BaseComboBox getJohokbnComboBox() {
        if (johokbnComboBox == null) {
            johokbnComboBox = new BaseComboBox();
            // II-V1-4 変更行
            // johokbnComboBox.setBounds(300, 10, 135, 25);
            johokbnComboBox.setBounds(300, 10, 137, 25);
            johokbnComboBox.setLimitLen(20, false);
        }
        return johokbnComboBox;
    }

    /**
     * <p>[概 要] 対応優先度ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応優先度ラベル
     */
    private BaseLabel getTaioPriorityLabel() {
        if (taioPriorityLabel == null) {
            taioPriorityLabel = new BaseLabel();
            taioPriorityLabel.setBounds(495, 10, 80, 25);
            taioPriorityLabel.setFont(FontFactory.getDefaultBoldFont());
            taioPriorityLabel.setText("対応優先度：");
        }
        return taioPriorityLabel;
    }

    /**
     * <p>[概 要] 対応優先度コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応優先度コンボボックス
     */
    private BaseComboBox getTaioPriorityComboBox() {
        if (taioPriorityComboBox == null) {
            taioPriorityComboBox = new BaseComboBox();
            taioPriorityComboBox.setBounds(580, 10, 95, 25);
            taioPriorityComboBox.setLimitLen(10, false);
        }
        return taioPriorityComboBox;
    }

    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアラベル
     */
    private BaseLabel getAreaLabel() {
        if (areaLabel == null) {
            areaLabel = new BaseLabel();
            areaLabel.setBounds(10, 10, 60, 25);
            areaLabel.setFont(FontFactory.getDefaultBoldFont());
            areaLabel.setText("エリア：");

        }
        return areaLabel;
    }

    /**
     * <p>[概 要] エリアコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアコンボボックス
     */
    private BaseComboBox getAreaComboBox() {
        if (areaComboBox == null) {
            areaComboBox = new BaseComboBox();
            areaComboBox.setBounds(110, 10, 90, 25);
            areaComboBox.setLimitLen(10, false);
            areaComboBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combAreaChangeActionPerformed(0);
                    }
                }
            });
        }
        return areaComboBox;
    }

    /**
     * <p>[概 要] 県域ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域ラベル
     */
    private BaseLabel getKenikiLabel() {
        if (kenikiLabel == null) {
            kenikiLabel = new BaseLabel();
            kenikiLabel.setBounds(225, 10, 50, 25);
            kenikiLabel.setFont(FontFactory.getDefaultBoldFont());
            kenikiLabel.setText("県域：");
        }
        return kenikiLabel;
    }

    /**
     * <p>[概 要] 県域コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域コンボボックス
     */
    private BaseComboBox getKenikiComboBox() {
        if (kenikiComboBox == null) {
            kenikiComboBox = new BaseComboBox();
            kenikiComboBox.setBounds(280, 10, 90, 25);
            kenikiComboBox.setLimitLen(10, false);
            kenikiComboBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combAreaChangeActionPerformed(1);
                    }
                }
            });
        }
        return kenikiComboBox;
    }

    /**
     * <p>[概 要] サービスセンタラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタラベル
     */
    private BaseLabel getScLabel() {
        if (scLabel == null) {
            scLabel = new BaseLabel();
            scLabel.setBounds(10, 45, 110, 25);
            scLabel.setText("サービスセンタ：");
        }
        return scLabel;
    }

    /**
     * <p>[概 要] サービスセンタコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタコンボボックス
     */
    private BaseComboBox getScComboBox() {
        if (scComboBox == null) {
            scComboBox = new BaseComboBox();
            scComboBox.setBounds(110, 45, 150, 25);
            scComboBox.setLimitLen(20, false);
            scComboBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combAreaChangeActionPerformed(2);
                    }
                }
            });
        }
        return scComboBox;
    }

    /**
     * <p>[概 要] ビルラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルラベル
     */
    private BaseLabel getBillLabel() {
        if (billLabel == null) {
            billLabel = new BaseLabel();
            billLabel.setBounds(270, 45, 45, 25);
            billLabel.setText("ビル：");
        }
        return billLabel;
    }

    /**
     * <p>[概 要] ビルコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルコンボボックス
     */
    private BaseComboBox getBillComboBox() {
        if (billComboBox == null) {
            billComboBox = new BaseComboBox();
            // CWK2-0147 FC 修正開始
//            billComboBox.setBounds(315, 45, 184, 25);
            // CWII-1562 SI 修正行
            //billComboBox.setBounds(315, 45, 270, 25);
            billComboBox.setBounds(315, 45, 275, 25);
            // CWK2-0147 FC 修正開始
            billComboBox.setLimitLen(40, false);
            billComboBox.setEditable(true);
            BasicComboBoxEditor editor = (BasicComboBoxEditor) billComboBox.getEditor();
            JTextField txtFld = (JTextField) editor.getEditorComponent();
            txtFld.addFocusListener(new FocusListener() {
                public void focusGained(FocusEvent e) {
                }

                public void focusLost(FocusEvent e) {
                    setComboInputData(0);
                }
            });
        }
        return billComboBox;
    }

    /**
     * <p>[概 要] フロアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアラベル
     */
    private BaseLabel getFloorLabel() {
        if (floorLabel == null) {
            floorLabel = new BaseLabel();
            floorLabel.setBounds(10, 80, 50, 25);
            floorLabel.setText("フロア：");
        }
        return floorLabel;
    }

    /**
     * <p>[概 要] フロアコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアコンボボックス
     */
    private BaseTextField getFloorText() {
        if (floorText == null) {
            floorText = new BaseTextField();
            floorText.setBounds(110, 80, 255, 25);
            floorText.setLimitLen(40, false);
            floorText.setEditable(true);
        }
        return floorText;
    }

    /**
     * <p>[概 要] 設備ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備ラベル
     */
    private BaseLabel getSetubiLabel() {
        if (setubiLabel == null) {
            setubiLabel = new BaseLabel();
            setubiLabel.setBounds(10, 115, 50, 25);
            setubiLabel.setText("設備：");
        }
        return setubiLabel;
    }

    /**
     * <p>[概 要] 設備テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備テキストフィールド
     */
    private BaseTextField getSetubiText() {
        if (setubiText == null) {
            setubiText = new BaseTextField();
            setubiText.setBounds(110, 115, 495, 25);
            setubiText.setLimitLen(80, false);
            setubiText.setEditable(true);
        }
        return setubiText;
    }

    /**
     * <p>[概 要] 号器ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器ラベル
     */
    private BaseLabel getGoukiLabel() {
        if (goukiLabel == null) {
            goukiLabel = new BaseLabel();
            goukiLabel.setBounds(640, 115, 50, 25);
            goukiLabel.setText("号器：");
        }
        return goukiLabel;
    }

    /**
     * <p>[概 要] 号器テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器テキストフィールド
     */
    private BaseTextField getGoukiText() {
        if (goukiText == null) {
            goukiText = new BaseTextField();
            goukiText.setBounds(680, 115, 38, 25);
            goukiText.setLimitLen(4, true);
            goukiText.setEditable(true);
        }
        return goukiText;
    }

    /**
     * <p>[概 要] 資産管理会社ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ラベル
     */
    private BaseLabel getSisnkaiLabel() {
        if (sisnkaiLabel == null) {
            sisnkaiLabel = new BaseLabel();
            sisnkaiLabel.setBounds(10, 150, 90, 25);
            sisnkaiLabel.setText("資産管理会社：");
        }
        return sisnkaiLabel;
    }

    /**
     * <p>[概 要] 資産管理会社コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社コンボボックス
     */
    private BaseComboBox getSisnkaiComboBox() {
        if (sisnkaiComboBox == null) {
            sisnkaiComboBox = new BaseComboBox();
            sisnkaiComboBox.setBounds(110, 150, 400, 25);
            sisnkaiComboBox.setLimitLen(60, false);
            sisnkaiComboBox.setEditable(true);
            sisnkaiComboBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combAreaChangeActionPerformed(3);
                    }
                }
            });
            BasicComboBoxEditor editor = (BasicComboBoxEditor) sisnkaiComboBox.getEditor();
            JTextField txtFld = (JTextField) editor.getEditorComponent();
            txtFld.addFocusListener(new FocusListener() {
                public void focusGained(FocusEvent e) {
                }

                public void focusLost(FocusEvent e) {
                    setComboInputData(1);
                }
            });
        }
        return sisnkaiComboBox;
    }

    /**
     * <p>[概 要] 資産管理事務所ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事務所ラベル
     */
    private BaseLabel getSisnjgshLabel() {
        if (sisnjgshLabel == null) {
            sisnjgshLabel = new BaseLabel();
            sisnjgshLabel.setBounds(10, 185, 110, 25);
            sisnjgshLabel.setText("資産管理事業所：");
        }
        return sisnjgshLabel;
    }

    /**
     * <p>[概 要] 資産管理事務所コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事務所コンボボックス
     */
    private BaseComboBox getSisnjgshComboBox() {
        if (sisnjgshComboBox == null) {
            sisnjgshComboBox = new BaseComboBox();
            sisnjgshComboBox.setBounds(110, 185, 275, 25);
            sisnjgshComboBox.setLimitLen(40, false);
            sisnjgshComboBox.setEditable(true);
            BasicComboBoxEditor editor = (BasicComboBoxEditor) sisnjgshComboBox.getEditor();
            JTextField txtFld = (JTextField) editor.getEditorComponent();
            txtFld.addFocusListener(new FocusListener() {
                public void focusGained(FocusEvent e) {
                }

                public void focusLost(FocusEvent e) {
                    setComboInputData(2);
                }
            });
        }
        return sisnjgshComboBox;
    }

    /**
     * <p>[概 要] 警報種別ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別ラベル
     */
    private BaseLabel getKeihousbtLabel() {
        if (keihousbtLabel == null) {
            keihousbtLabel = new BaseLabel();
            keihousbtLabel.setBounds(10, 10, 65, 25);
            keihousbtLabel.setText("警報種別：");
        }
        return keihousbtLabel;
    }

    /**
     * <p>[概 要] 警報種別コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別コンボボックス
     */
    private BaseComboBox getKeihousbtComboBox() {
        if (keihousbtComboBox == null) {
            keihousbtComboBox = new BaseComboBox();
            keihousbtComboBox.setBounds(80, 10, 90, 25);
            keihousbtComboBox.setLimitLen(10, false);
        }
        return keihousbtComboBox;
    }

    /**
     * <p>[概 要] 警報内容ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容ラベル
     */
    private BaseLabel getKeihouNaiyoLabel() {
        if (keihouNaiyoLabel == null) {
            keihouNaiyoLabel = new BaseLabel();
            keihouNaiyoLabel.setBounds(10, 45, 65, 25);
            keihouNaiyoLabel.setText("警報内容：");
        }
        return keihouNaiyoLabel;
    }

    /**
     * <p>[概 要] 警報内容テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容テキストフィールド
     */
    private BaseTextField getKeihouNaiyoText() {
        if (keihouNaiyoText == null) {
            keihouNaiyoText = new BaseTextField();
            keihouNaiyoText.setEditable(true);
            keihouNaiyoText.setBounds(80, 45, 195, 25);
            keihouNaiyoText.setLimitLen(30, false);
        }
        return keihouNaiyoText;
    }

    /**
     * <p>[概 要] 対応分類ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] v3_2-35 削除</p>
     * @return 対応分類ラベル
     */
    //private BaseLabel getTaioBunruiLabel() {
    //    if (taioBunruiLabel == null) {
    //        taioBunruiLabel = new BaseLabel();
    //        taioBunruiLabel.setBounds(340, 45, 65, 25);
    //        taioBunruiLabel.setText("対応分類：");
    //    }
    //    return taioBunruiLabel;
    //}

    /**
     * <p>[概 要] 対応分類コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] v3_2-35 削除</p>
     * @return 対応分類コンボボックス
     */
    //private BaseComboBox getTaioBunruiComboBox() {
    //    if (taioBunruiComboBox == null) {
    //        taioBunruiComboBox = new BaseComboBox();
    //        taioBunruiComboBox.setBounds(410, 45, 220, 25);
    //    }
    //    return taioBunruiComboBox;
    //}

    /**
     * <p>[概 要] 発生日時ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生日時ラベル
     */
    private BaseLabel getGenerationDateLabel() {
        if (generationDateLabel == null) {
            generationDateLabel = new BaseLabel();
            generationDateLabel.setBounds(10, 10, 65, 25);
            generationDateLabel.setFont(FontFactory.getDefaultBoldFont());
            generationDateLabel.setText("発生日時：");
        }
        return generationDateLabel;
    }

    /**
     * <p>[概 要] 復旧日時ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧日時ラベル
     */
    private BaseLabel getRestorationDateLabel() {
        if (restorationDateLabel == null) {
            restorationDateLabel = new BaseLabel();
            restorationDateLabel.setBounds(400, 10, 65, 25);
            restorationDateLabel.setText("復旧日時：");
        }
        return restorationDateLabel;
    }

    /**
     * <p>[概 要] 発生日時（時）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生日時（時）ラベル
     */
    private BaseLabel getGenerationDateHHLabel() {
        if (generationDateHHLabel == null) {
            generationDateHHLabel = new BaseLabel();
            generationDateHHLabel.setBounds(295, 10, 20, 25);
            generationDateHHLabel.setText("時");
        }
        return generationDateHHLabel;
    }

    /**
     * <p>[概 要] 発生日時（分）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生日時（分）ラベル
     */
    private BaseLabel getGenerationDateMMLabel() {
        if (generationDateMMLabel == null) {
            generationDateMMLabel = new BaseLabel();
            generationDateMMLabel.setBounds(375, 10, 20, 25);
            generationDateMMLabel.setText("分");
        }
        return generationDateMMLabel;
    }

    /**
     * <p>[概 要] 復旧日時（時）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧日時（時）ラベル
     */
    private BaseLabel getRestorationDateHHLabel() {
        if (restorationDateHHLabel == null) {
            restorationDateHHLabel = new BaseLabel();
            restorationDateHHLabel.setBounds(685, 10, 20, 25);
            restorationDateHHLabel.setText("時");
        }
        return restorationDateHHLabel;
    }

    /**
     * <p>[概 要] 復旧日時（分）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧日時（分）ラベル
     */
    private BaseLabel getRestorationDateMMLabel() {
        if (restorationDateMMLabel == null) {
            restorationDateMMLabel = new BaseLabel();
            restorationDateMMLabel.setBounds(760, 10, 20, 25);
            restorationDateMMLabel.setText("分");
        }
        return restorationDateMMLabel;
    }

    /**
     * <p>[概 要] 発生日時（時）スピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生日時（時）スピンボタン
     */
    private BaseSpinner getGenerationDateHHSpinner() {
        if (generationDateHHSpinner == null) {
            generationDateHHSpinner = new BaseSpinner();
            generationDateHHSpinner.setDefinition(0, 0, 23, 1, "#00");
            generationDateHHSpinner.setBounds(240, 12, 45, 26);

        }
        return generationDateHHSpinner;
    }

    /**
     * <p>[概 要] 発生日時（分）スピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生日時（分）スピンボタン
     */
    private BaseSpinner getGenerationDateMMSpinner() {
        if (generationDateMMSpinner == null) {
            generationDateMMSpinner = new BaseSpinner();
            generationDateMMSpinner.setDefinition(0, 0, 59, 1, "#00");
            generationDateMMSpinner.setBounds(320, 12, 45, 26);

        }
        return generationDateMMSpinner;
    }

    /**
     * <p>[概 要] 復旧日時（時）スピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧日時（時）スピンボタン
     */
    private BaseSpinner getRestorationDateHHSpinner() {
        if (restorationDateHHSpinner == null) {
            restorationDateHHSpinner = new BaseSpinner();
            restorationDateHHSpinner.setDefinition(0, 0, 23, 1, "#00");
            restorationDateHHSpinner.setBounds(630, 12, 45, 26);
        }
        return restorationDateHHSpinner;
    }

    /**
     * <p>[概 要] 復旧日時（分)スピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧日時（分)スピンボタン
     */
    private BaseSpinner getRestorationDateMMSpinner() {
        if (restorationDateMMSpinner == null) {
            restorationDateMMSpinner = new BaseSpinner();
            restorationDateMMSpinner.setDefinition(0, 0, 59, 1, "#00");
            restorationDateMMSpinner.setBounds(715, 12, 45, 26);
        }
        return restorationDateMMSpinner;
    }

    /**
     * <p>[概 要] 発生日時カレンダーパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生日時カレンダーパネル
     */
    private BaseCalendarPanel getGenerationDateCalendarPanel() {
        if (generationDateCalendarPanel == null) {
            generationDateCalendarPanel = new BaseCalendarPanel();
            generationDateCalendarPanel.setBounds(80, 12, 160, 28);
        }
        return generationDateCalendarPanel;
    }

    /**
     * <p>[概 要] 復旧日時カレンダーパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧日時カレンダーパネル
     */
    private BaseCalendarPanel getRestorationDateCalendarPanel() {
        if (restorationDateCalendarPanel == null) {
            restorationDateCalendarPanel = new BaseCalendarPanel();
            restorationDateCalendarPanel.setBounds(470, 12, 160, 28);
        }
        return restorationDateCalendarPanel;
    }

    /**
     * <p>[概 要] 発生日時(YYYY/MM/DD)ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生日時(YYYY/MM/DD)ラベル
     */
    private BaseLabel getGenerationDate2Label() {
        if (generationDate2Label == null) {
            generationDate2Label = new BaseLabel();
            generationDate2Label.setBounds(90, 38, 65, 25);
            generationDate2Label.setText("YYYY/MM/DD");
        }
        return generationDate2Label;
    }

    /**
     * <p>[概 要] 復旧日時(YYYY/MM/DD)ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧日時(YYYY/MM/DD)ラベル
     */
    private BaseLabel getRestorationDate2Label() {
        if (restorationDate2Label == null) {
            restorationDate2Label = new BaseLabel();
            restorationDate2Label.setBounds(480, 38, 65, 25);
            restorationDate2Label.setText("YYYY/MM/DD");
        }
        return restorationDate2Label;
    }

    /**
     * <p>[概 要] ビル検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル検索ボタン
     */
    private BaseButton getSearchBillButton() {
        if (searchBillButton == null) {
            searchBillButton = new BaseButton();
            searchBillButton.setBounds(600, 42, 85, 25);
            searchBillButton.setText("ビル検索");
            searchBillButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    callBilSrch();
                }
            });
        }
        return searchBillButton;
    }

    /**
     * <p>[概 要] クリアボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return クリアボタン
     */
    private BaseButton getClearButton() {
        if (clearButton == null) {
            clearButton = new BaseButton();
            clearButton.setBounds(705, 42, 85, 25);
            clearButton.setText("クリア");
            clearButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    doClearBtn();
                }
            });
        }
        return clearButton;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 閉じるボタン専用のアクションリスナーを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getCloseButton() {
        if (closeButton == null) {
            closeButton = new BaseButton("閉じる");
            closeButton.setLocation(710, 490);
            // CWK2-0011 FC 追加開始
            //closeButton.addActionListener(new CloseButtonActionAdapter(this));
            closeButton.addActionListener(new CloseButtonActionAdapter(this) {
                public void actionPerformed(ActionEvent newE) {
                    // 対応情報登録(ＢＬ[監視対象外])1/2画面のインスタンスを開放
                    SeBlMonitorOutTarget1CL.disposeInstance();
                    // 対応情報登録(ＢＬ[監視対象外])2/2画面のインスタンスを開放
                    SeBlMonitorOutTarget2CL.disposeInstance();
                    super.actionPerformed(newE);
                }
            });
            // CWK2-0011 FC 追加終了
        }
        return closeButton;
    }

    /**
     * <p>[概 要] 次へボタンを返します。</p>
     * <p>[詳 細] 次へボタン専用のアクションリスナーを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 次へボタン
     */
    private BaseButton getNextButton() {
        if (nextButton == null) {
            nextButton = new BaseButton();
            nextButton.setText("次へ");
            nextButton.setBounds(545, 490, 110, 25);
            nextButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent newE) {
                    toNextPage();
                }
            });
        }
        return nextButton;
    }

    /**
     * <p>[概 要] 戻るボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 戻るボタン
     */
    private BaseButton getBackButton() {

        if (backButton == null) {
            backButton = new BaseButton();
            backButton.setText("戻る");
            backButton.setBounds(420, 490, 110, 25);
            backButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent newE) {
                    backToMenu();
                }
            });
        }
        return backButton;
    }

    /**
     * <p>[概 要] ビル検索画面を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void callBilSrch() {
        if (bilSrchCL != null) {
            if (bilSrchCL.isDisplayable()) {
                return;
            }
        }
        // 子画面から遷移パラメータです。
        if (delivListBil == null) {
            delivListBil = new ArrayList();
        }

        // ビル検索画面を生成
        bilSrchCL = new BilSrchCL(callBackBil);

        // ビル検索画面を表示
        bilSrchCL.setVisible(true);

        // ビル検索画面に遷移パラメータ情報を譲渡
        bilSrchCL.receiveParentParameter(getBilSrchCp());

        // ビル検索画面の初期情報表示処理を実行
        bilSrchCL.displayBilSrch();
    }

    /**
     * <p>[概 要] ビル検索画面への引渡しパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BilSrchCP ビル検索引渡しパラメータ
     */
    private BilSrchCP getBilSrchCp() {
        // ビル検索引渡しパラメータを設定します。
        BilSrchCP newCp = new BilSrchCP();

        // 東西OPC判別フラグを設定します。
        newCp.setWeOpcFlg(BilDataReqBO.WEOPC_FLG_BASIC);

        // 選択数判別フラグ(選択数判別フラグ（単一行選択）)を設定します。
        newCp.setChoiceSelectedFlg(BilSrchCP.SELECTION_MODE_SINGLE);

        // 業拡判断フラグ
        newCp.setGyokakuFlg(BilSrchCP.GYOKAKU_MODE_ON);

        if (areaComboBox.getItemCount() > 0
                && areaComboBox.getSelectedIndex() > 0) {
            // ブロック支店CDを設定します。
            String sitenCd = areaComboBox.getSelectedCode();
            if (sitenCd != null && sitenCd.length() > 0) {
                newCp.setSitenCd(parseInt(sitenCd.substring(1)));
            }
            // ブロック支店名称
            newCp.setSitenNm(areaComboBox.getSelectedItem().toString());
        }
        if (kenikiComboBox.getItemCount() > 0
                && kenikiComboBox.getSelectedIndex() > 0) {
            // 県域支店CDを設定します。
            newCp.setEigyoCd(parseInt(kenikiComboBox.getSelectedCode()));
            // 県域支店名称を設定します。
            newCp.setEigyoNm(kenikiComboBox.getSelectedItem().toString());
        }
        if (scComboBox.getItemCount() > 0 && scComboBox.getSelectedIndex() > 0) {
            // サービスセンタCDを設定します。
            newCp.setScCd(parseInt(scComboBox.getSelectedCode()));
            // サービスセンタ名称を設定します。
            newCp.setScNm(scComboBox.getSelectedItem().toString());
        }
        // v2_2-49 削除開始
        //if (billComboBox.getItemCount() > 0
        //        && billComboBox.getSelectedIndex() > 0) {
        //    // ビルIDを設定します。
        //    newCp.setBillId(billComboBox.getSelectedCode());
        //    // ビル名称を設定します。
        //    newCp.setBillNm(billComboBox.getSelectedItem().toString());
        //}
        // v2_2-49 削除終了

        if (MHH.isDebug()) {
            MHH.debug("ビル検索引渡しパラメータ:" + newCp.toString());
        }
        return newCp;
    }

    /**
     * <p>[概 要] クリアボタン押下時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void doClearBtn() {
        // エリアコンボボックス～サービスセンタコンボボックス
        // コンボボックスの配列を生成する
        BaseComboBox[] cbx = new BaseComboBox[] {areaComboBox, kenikiComboBox,
                scComboBox, billComboBox};
        for (int i = 1; i < cbx.length; i++) {
            cbx[i].removeAllItems();
            // ビルコンボボックス以外、不活性化します。
            if (i < 3) {
                cbx[i].setEnabled(false);
            }
        }
        // ビル名称手入力値をクリアします。
        comboInput[0] = "";
        // エリアをクリアします。
        if (areaComboBox.getSelectedIndex() > 0) {
            areaComboBox.setSelectedIndex(0);
        }
        //CWK2-0012 FC 追加開始
        // フロアをクリアします。
        floorText.setText("");
        // 設備をクリアします。
        setubiText.setText("");
        // 号器をクリアします。
        goukiText.setText("");
        // 資産管理会社をクリアします。
        sisnkaiComboBox.setSelectedIndex(0);
        // 資産管理事務所の手入力値をクリアします。
        comboInput[2] = "";
        // 資産管理事務所をクリアします。
        sisnjgshComboBox.removeAllItems();
        //CWK2-0012 FC 追加終了
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メインパネル
     */
    private BasePanel getMainPanel() {
        if (mainPanel == null) {
            mainPanel = new BasePanel();
            mainPanel.setLayout(null);

            mainPanel.add(getJohosbtPanel(), null);
            mainPanel.add(getAreaPanel(), null);
            mainPanel.add(getExbizKeihousbtPanel(), null);
            mainPanel.add(getGenerationDatePanel(), null);
            mainPanel.add(getCloseButton(), null);
            mainPanel.add(getNextButton(), null);
            mainPanel.add(getBackButton(), null);
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] 情報種別パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報種別パネル
     */
    private BasePanel getJohosbtPanel() {
        if (johosbtPanel == null) {
            // パネルセット
            johosbtPanel = new BasePanel();
            johosbtPanel.setLayout(null);
            BaseTitledBorder tb = new BaseTitledBorder("");
            johosbtPanel.setBorder(tb);
            johosbtPanel.setBounds(10, 15, 810, 45);
            johosbtPanel.add(getJohosbtLabel(), null);
            johosbtPanel.add(getJohosbtComboBox(), null);
            johosbtPanel.add(getJohokbnLabel(), null);
            johosbtPanel.add(getJohokbnComboBox(), null);
            johosbtPanel.add(getTaioPriorityLabel(), null);
            johosbtPanel.add(getTaioPriorityComboBox(), null);

        }
        return johosbtPanel;
    }

    /**
     * <p>[概 要] エリアパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアパネル
     */
    private BasePanel getAreaPanel() {
        if (areaPanel == null) {
            // パネルをセット
            areaPanel = new BasePanel();
            areaPanel.setLayout(null);
            BaseTitledBorder tb = new BaseTitledBorder("");
            areaPanel.setBorder(tb);
            areaPanel.setBounds(10, 75, 810, 225);

            areaPanel.add(getAreaLabel(), null);
            areaPanel.add(getKenikiLabel(), null);
            areaPanel.add(getScLabel(), null);
            areaPanel.add(getBillLabel(), null);
            areaPanel.add(getFloorLabel(), null);
            areaPanel.add(getSisnkaiLabel(), null);
            areaPanel.add(getSisnjgshLabel(), null);
            areaPanel.add(getSetubiLabel(), null);
            areaPanel.add(getGoukiLabel(), null);

            areaPanel.add(getAreaComboBox(), null);
            areaPanel.add(getKenikiComboBox(), null);
            areaPanel.add(getScComboBox(), null);
            areaPanel.add(getBillComboBox(), null);
            areaPanel.add(getFloorText(), null);
            areaPanel.add(getSisnkaiComboBox(), null);
            areaPanel.add(getSisnjgshComboBox(), null);

            areaPanel.add(getSetubiText(), null);
            areaPanel.add(getGoukiText(), null);
            areaPanel.add(getGoukiText(), null);
            areaPanel.add(getSearchBillButton(), null);
            areaPanel.add(getClearButton(), null);
        }
        return areaPanel;
    }

    /**
     * <p>[概 要] BL_警報種別パネルを返します。</p>
     * <p>[詳 細] 警報種別コンボボックス、警報内容テキストフィールド、 <br>
     * 対応分類コンボボックスを表示します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BL_警報種別パネル
     */
    private BasePanel getExbizKeihousbtPanel() {
        if (exbizKeihousbtPanel == null) {
            exbizKeihousbtPanel = new BasePanel();
            BaseTitledBorder tb = new BaseTitledBorder("");
            exbizKeihousbtPanel.setBorder(tb);
            exbizKeihousbtPanel.setLayout(null);
            exbizKeihousbtPanel.setBounds(10, 315, 810, 85);

            exbizKeihousbtPanel.add(getKeihousbtLabel(), null);
            exbizKeihousbtPanel.add(getKeihousbtComboBox(), null);
            exbizKeihousbtPanel.add(getKeihouNaiyoLabel(), null);
            exbizKeihousbtPanel.add(getKeihouNaiyoText(), null);
            // v3_2-35 削除開始
            //exbizKeihousbtPanel.add(getTaioBunruiLabel(), null);
            //exbizKeihousbtPanel.add(getTaioBunruiComboBox(), null);
            // v3_2-35 削除終了
        }
        return exbizKeihousbtPanel;
    }

    /**
     * <p>[概 要] 発生日時パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このパネルと同じフィールドを使用しているので メール受領確認日時パネル,対応日時パネルは同時に使用しないでください。
     * もし同時に使用したい場合はメール受領確認日時パネル,対応日時パネルで 新たなフィールドを使用するように変更してください。</p>
     * @return 発生日時パネル
     */
    protected BasePanel getGenerationDatePanel() {
        if (generationDatePanel == null) {
            generationDatePanel = new BasePanel();
            BaseTitledBorder tb = new BaseTitledBorder("");
            generationDatePanel.setBorder(tb);
            generationDatePanel.setLayout(null);
            generationDatePanel.setBounds(10, 410, 810, 65);
            generationDatePanel.add(getGenerationDateLabel(), null);
            generationDatePanel.add(getRestorationDateLabel(), null);
            generationDatePanel.add(getGenerationDateHHLabel(), null);
            generationDatePanel.add(getGenerationDateMMLabel(), null);
            generationDatePanel.add(getRestorationDateHHLabel(), null);
            generationDatePanel.add(getRestorationDateMMLabel(), null);
            generationDatePanel.add(getGenerationDateHHSpinner(), null);
            generationDatePanel.add(getGenerationDateMMSpinner(), null);
            generationDatePanel.add(getRestorationDateHHSpinner(), null);
            generationDatePanel.add(getRestorationDateMMSpinner(), null);
            generationDatePanel.add(getGenerationDateCalendarPanel(), null);
            generationDatePanel.add(getRestorationDateCalendarPanel(), null);
            generationDatePanel.add(getGenerationDate2Label(), null);
            generationDatePanel.add(getRestorationDate2Label(), null);
        }
        return generationDatePanel;
    }

    /**
     * <p>[概 要] コンボボックスの選択肢リストを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox コンボボックス
     * @param dataList データリスト
     * @param keyView 表示内容キー
     * @param keyCode コードキー
     * @param selCode 選択状態
     * @param addCode 付加情報
     */
    private void setComboboxList(BaseComboBox comboBox,
            List dataList,
            String keyView,
            String keyCode,
            String selCode,
            String addCode) {
        // 一旦すべて削除
        comboBox.setEnabled(true);
        comboBox.removeAllItems();

        // 空の要素を追加
        BaseComboBoxItem empty = new BaseComboBoxItem("");
        comboBox.addBaseComboBoxItem(empty);

        int idx = 0;
        // IV-V1-2-1 削除行
        //String bkcode = "";
        if (dataList != null) {
            for (int i = 0; i < dataList.size(); i++) {
                Map row = (Map) dataList.get(i);
                String code = null;
                if (row.get(keyCode) != null) {
                    code = row.get(keyCode).toString();
                }
                // 表示名称を取得します。
                String view = null;
                if (row.get(keyView) != null) {
                    view = row.get(keyView).toString();
                }

                // 選択状態を判断します。
                if (idx == 0 && selCode != null && code != null
                        && (selCode.trim()).equals(code.trim())) {
                    idx = i + 1;
                }

                // 付加情報をコードに追加します。
                String addStr = "";
                if (addCode != null) {
                    if (row.get(addCode) != null) {
                        addStr = row.get(addCode).toString();
                    }
                }
                if (code != null) {
                    code = addStr + code;
                }
                BaseComboBoxItem item = new BaseComboBoxItem(view, code);
                comboBox.addBaseComboBoxItem(item);
            }
        }
        comboBox.setSelectedIndex(idx);
    }

    /**
     * <p>[概 要] コンボボックスの選択肢リストを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox コンボボックス
     * @param dataList データリスト
     * @param keyView 表示内容キー
     * @param keyCode コードキー
     * @param selCode 選択状態
     */
    private void setComboboxList(BaseComboBox comboBox,
            List dataList,
            String keyView,
            String keyCode,
            String selCode) {
        setComboboxList(comboBox, dataList, keyView, keyCode, selCode, null);
    }

    /**
     * <p>[概 要] コンボボックスの手入力値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox コンボボックス
     * @return 手入力値
     */
    private String getComboboxText(BaseComboBox comboBox) {
        String wkStr = "";
        BasicComboBoxEditor editor = (BasicComboBoxEditor) comboBox.getEditor();
        JTextField txtFld = (JTextField) editor.getEditorComponent();
        wkStr = txtFld.getText();
        return wkStr;
    }

    /**
     * <p>[概 要] コンボボックスの手入力値をセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox コンボボックス
     * @param inputText 手入力値
     */
    private void setComboboxText(BaseComboBox comboBox, String inputText) {
        BasicComboBoxEditor editor = (BasicComboBoxEditor) comboBox.getEditor();
        JTextField txtFld = (JTextField) editor.getEditorComponent();
        txtFld.setText(inputText);
    }

    /**
     * <p>[概 要] 停電原因を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電原因リスト
     */
    public List getTeidenGeninList() {
        return teidenGeninList;
    }

    /**
     * <p>[概 要] 画面初期表示データBOを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面初期表示データBO
     */
    public SupportEntryBO getInitDataBO() {
        return initDataBO;
    }

    /**
     * <p>[概 要] StringをInteger.parseIntして返します。</p>
     * <p>[詳 細] 引数がNullの場合はNullValueConstants.INT_NULLを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param string int変換するString
     * @return n int値
     */
    private int parseInt(String string) {
        int n = NullValueConstants.INT_NULL;

        // CWK2-0089 SI3 リソース改善 修正開始
//      try {
//          n = Integer.parseInt(string);
//      } catch (NumberFormatException nfe) {
//
//      }

        try {
            if  (string != null && !string.equals("")) {
                n = Integer.parseInt(string);
            }
        }  catch (NumberFormatException nfe) {

            //CWK2-0030FC2 修正開始
            //// 警告ログを出力
            //WarningLogHelper warningLogHelper = new WarningLogHelper();
            //warningLogHelper.setExecutorName(FUNCTION_NAME);
            //warningLogHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            //warningLogHelper.setMessageId("LF16001");
            //warningLogHelper.setMessageValues(new String[] {string});
            //warningLogHelper.setException(nfe);
            //warningLogHelper.writeLog();
            // エラーログを出力
            ErrorLogHelper errorLogHelper = new ErrorLogHelper();
            errorLogHelper.setExecutorName(FUNCTION_NAME);
            errorLogHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            errorLogHelper.setMessageId("LF16001");
            errorLogHelper.setMessageValues(new String[] {string});
            errorLogHelper.setException(nfe);
            errorLogHelper.writeLog();
            //CWK2-0030FC2 修正終了
        }
        // CWK2-0089 SI3 リソース改善 修正終了

        return n;
    }

    /**
     * <p>[概 要] 検索条件ＢＯと画面設定情報比較し、変更したかどうかを判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param srchBo 検索条件BO
     * @return 検索タイプ
     */
    private String getNewSrchType(SupportEntryBO srchBo) {
        // 検索フラグ
        String[] srchFlg = {"", "", "", "", "", "", "", ""};
        for (int i = 0; i < srchFlg.length; i++) {
            srchFlg[i] = SupportEntryReqBO.SEARCH_TYPE_OFF;
        }
        int startClear = NullValueConstants.INT_NULL;
        String srchType = "";
        String billId = billComboBox.getSelectedCode();

        if (srchBo.getSitenCd() != getSitenSelCode()) {
            // エリアの選択状態を調整します。
            setSitenSelCode(intToString(srchBo.getSitenCd()));

            // 県域が検索必要の場合
            if (srchBo.getSitenCd() != NullValueConstants.INT_NULL) {
                srchFlg[1] = SupportEntryReqBO.SEARCH_TYPE_ON;
            }
            if (srchBo.getEigyoCd() != NullValueConstants.INT_NULL) {
                srchFlg[2] = SupportEntryReqBO.SEARCH_TYPE_ON;
            }
            if (srchBo.getScCd() != NullValueConstants.INT_NULL) {
                srchFlg[3] = SupportEntryReqBO.SEARCH_TYPE_ON;
            }
            startClear = 1;
        } else {
            // 県域が変更された場合
            if (srchBo.getEigyoCd() != getComboSelCode(kenikiComboBox)) {
                // 県域の選択状態を変更します。
                chgComboSelectedIndex(kenikiComboBox, intToString(srchBo.getEigyoCd()));
                // サービスセンタが検索必要の場合
                if (srchBo.getEigyoCd() != NullValueConstants.INT_NULL) {
                    srchFlg[2] = SupportEntryReqBO.SEARCH_TYPE_ON;
                }
                if (srchBo.getScCd() != NullValueConstants.INT_NULL) {
                    srchFlg[3] = SupportEntryReqBO.SEARCH_TYPE_ON;
                }
                startClear = 2;
            } else {
                // サービスセンタが変更された場合
                if (srchBo.getScCd() != getComboSelCode(scComboBox)) {
                    // サービスセンタの選択状態を変更します。
                    chgComboSelectedIndex(scComboBox, intToString(srchBo.getScCd()));

                    // ビルが検索必要の場合
                    if (srchBo.getScCd() != NullValueConstants.INT_NULL) {
                        srchFlg[3] = SupportEntryReqBO.SEARCH_TYPE_ON;
                    }
                    startClear = 3;
                } else {
                    // ビルが変更された場合
                    if (!isStrEquals(srchBo.getBillId(), billId)) {
                        // ビルの選択状態を変更します。
                        chgComboSelectedIndex(billComboBox, srchBo.getBillId());
                        comboInput[0] = "";
                    }
                }
            }
        }
        // コンボボックスをクリアします。
        clearComboBox(srchFlg, startClear);

        // 検索タイプを生成します。
        for (int j = 0; j < srchFlg.length; j++) {
            srchType = srchType + srchFlg[j];
        }
        return srchType;
    }

    /**
     * <p>[概 要] 数字から文字列への変換を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param intCode 変換前の数字
     * @return 変換後の文字列
     */
    private String intToString(int intCode) {
        String str = "";
        if (intCode != NullValueConstants.INT_NULL) {
            str = String.valueOf(intCode);
        }
        return str;
    }

    /**
     * <p>[概 要] エリアコンボボックスの選択値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択されたコード値
     */
    private int getSitenSelCode() {
        int selectedIdx = areaComboBox.getSelectedIndex();
        int wkSelCd = NullValueConstants.INT_NULL;
        if (selectedIdx > 0) {
            wkSelCd = Integer.parseInt(areaComboBox.getSelectedCode().substring(1));
        }
        return wkSelCd;
    }

    /**
     * <p>[概 要] コンボボックスの選択状態を変更します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param combBox エラーの種類
     * @param selCode 選択コード値
     */
    private void chgComboSelectedIndex(BaseComboBox combBox, String selCode) {
        if (!combBox.isEnabled()) {
            return;
        }
        invalFlg = true;
        int selCount = combBox.getItemCount();
        for (int i = 0; i < selCount; i++) {
            combBox.setSelectedIndex(i);
            String strSel = combBox.getSelectedCode();
            if (strSel != null && strSel.equals(selCode)) {
                break;
            } else {
                combBox.setSelectedIndex(-1);
            }
        }
        invalFlg = false;
    }

    /**
     * <p>[概 要] エリアコンボボックスの選択値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selSitenCd 支店コード
     */
    private void setSitenSelCode(String selSitenCd) {
        invalFlg = true;
        int selCount = areaComboBox.getItemCount();
        for (int i = 0; i < selCount; i++) {
            areaComboBox.setSelectedIndex(i);
            String strSel = areaComboBox.getSelectedCode();
            if (strSel != null && strSel.length() > 0) {
                strSel = strSel.substring(1);
                if (strSel.equals(selSitenCd)) {
                    break;
                } else {
                    areaComboBox.setSelectedIndex(-1);
                }
            } else {
                areaComboBox.setSelectedIndex(-1);
            }
        }
        invalFlg = false;
    }

    /**
     * <p>[概 要] コンボボックスの選択状態をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param srchFlg 検索フラグ
     * @param startClear クリア開始フラグ
     */
    private void clearComboBox(String[] srchFlg, int startClear) {
        if (startClear == NullValueConstants.INT_NULL) {
            return;
        }
        invalFlg = true;
        // コンボボックスの配列を生成する（エリア～設備・号器）
        BaseComboBox[] cbx = new BaseComboBox[] {areaComboBox, kenikiComboBox,
                scComboBox, billComboBox};
        // クリア開始フラグ
        for (int i = startClear; i < 4; i++) {
            cbx[i].removeAllItems();
            if (srchFlg[i] == SupportInfoReqBO.SEARCH_TYPE_ON) {
                cbx[i].setEnabled(true);
            } else {
                if (i != 3) {
                    cbx[i].setEnabled(false);
                }
            }
        }
        invalFlg = false;
    }

    /**
     * <p>[概 要] 文字列の比較を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param str1 文字列１
     * @param str2 文字列２
     * @return 比較結果値
     */
    private boolean isStrEquals(String str1, String str2) {
        // IV-V1-2-1 削除行
        //boolean isEquals = false;
        str1 = str1 == null ? "" : str1;
        str2 = str2 == null ? "" : str2;
        return str2.equals(str1);
    }

    /**
     * <p>[概 要] Stringの半角、全角スペースをTrimして返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param string Trim変換したいString
     * @return Trim後値
     */
    private String trimAll(String string) {
        String rtn = null;
        if (string != null) {
            rtn = StringUtil.rtrim(StringUtil.ltrim(string));
            if (rtn == null || rtn.length() == 0) {
                rtn = null;
            }
        }
        return rtn;
    }

    /**
     * @return parentFrame を戻します。
     */
    public AbstractFrame getParentFrame() {
        return parentFrame;
    }

    /**
     * <p>[概 要] 呼び出し画面パラメータ情報から、処理対象となる OPC識別を取得する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param iOpcSbtCd OPC識別CD
     * @param iBlockSitenCd ブロック支店CD
     * @param isUserOpcFlg ユーザ情報のOPC識別CDを使用するかどうかを判定。
     * @return int OPC識別CD
     */
    private final int getPocSbtCl(int iOpcSbtCd, int iBlockSitenCd, boolean isUserOpcFlg) {

        if (iOpcSbtCd == OpsSbtCdConstants.EAST
                || iOpcSbtCd == OpsSbtCdConstants.WEST) {
            // OPC識別が東西どちらかが設定されていれば、そのまま返却する。
            return iOpcSbtCd;
        }
        // 指定されたブロック支店CDにより、OPC識別CDの判定を行う。
        if (iBlockSitenCd == 1
                || iBlockSitenCd == 9
                || iBlockSitenCd == 10) {
            return OpsSbtCdConstants.EAST;
        } else if (iBlockSitenCd == 3
                || iBlockSitenCd == 5
                || iBlockSitenCd == 6
                || iBlockSitenCd == 8) {
            return OpsSbtCdConstants.WEST;
        } else {
            if (isUserOpcFlg) {
                return Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn());
            } else {
                hissuErrorMsgDlg(AREA_SELECT_ERROR, new String[] {"エリア"});
                return NullValueConstants.INT_NULL;
            }
        }
    }

    /**
     * <p>[概 要] 激甚フラグチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西OPC識別コード
     * @return チェック結果
     */
    private boolean isGekijin(int opcSbtCd) {
        if ((opcSbtCd == OpsSbtCdConstants.EAST
            && ClientCommonInfo.getInstance().getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)
            || (opcSbtCd == OpsSbtCdConstants.WEST
                && ClientCommonInfo.getInstance().getWestOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)) {
            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            BaseDialog dialog = BaseDialog.createDialog(this,
                    this.getTitle(),
                    sdf.format(new Date()),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    "CZ00116");

            dialog.showDialog();
            return true;
        }
        return false;
    }

    /**
     * <p> [概 要] このクラスのインスタンスを返します。</p>
     * <p> [詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p> [備 考] CWK2-0011 FC 対応により追加。</p>
     * @return このクラスのインスタンス
     */
    public static SeBlMonitorOutTarget1CL getInstance() {
        // インスタンスが作成されていなければ新たに作成する。
        if (!isExistInstance()) {
            SeBlMonitorOutTarget1CL.thisInstance = new SeBlMonitorOutTarget1CL();
        }

        return thisInstance;
    }

    /**
     * <p> [概 要] このクラスのインスタンスが作成されているかどうかを判定します。</p>
     * <p> [詳 細] 特にありません。</p>
     * <p> [備 考] CWK2-0011 FC 対応により追加。</p>
     * @return このクラスのインスタンスが作成されているかを表すフラグ
     */
    public static boolean isExistInstance() {
        return thisInstance == null ? false : true;
    }

    /**
     * <p> [概 要] このクラスのインスタンスが作成されている場合、警告メッセージを返します。</p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] CWK2-0011 FC 対応により追加。 </p>
     * @return 警告メッセージId
     */
    public static String[] getAlarmMessageId() {
        String[] msgId = new String[] {"", ""};
        if (isExistInstance()) {

            msgId[0] = DIFFERENT_ERROR;
        }
        return msgId;
    }

    /**
     * <p> [概 要] このクラスのインスタンスを開放します。</p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] CWK2-0011 FC 対応により追加。</p>
     */
    public static void disposeInstance() {
        thisInstance = null;
    }
}

/*
 * $Log: SeBlMonitorOutTarget1CL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
