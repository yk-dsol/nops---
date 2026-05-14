package jp.co.ntt_f.ops.client.support.support.supportbasic.scexbizmonitorouttarget;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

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
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
// IV-V1-2-1 修正行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCalendarPanel;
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
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.transitioncontrol.FrameFactory;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IMsgDialogCallBack;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.SComMonitoringAreaParamSetter;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportEntryCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.custsearch.CustSearchCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.custsearch.CustSearchinfoCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.custsearch.ICustSearchCallBack;
import jp.co.ntt_f.ops.client.support.support.supportbasic.exbizequipsrch.ExbizEquipSrchCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.exbizequipsrch.ExbizEquipSrchDelivCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.exbizequipsrch.ExbizEquipSrchTransferCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.exbizequipsrch.IExbizEquipSrchCallBack;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfolist.SupportInfoListCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosrchlist.SupportInfoSrchListCL;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnNmConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouYusenCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryComboBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryResBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応情報変更(業拡[監視対象外])1/2画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/2/20 CWK2-0089 SI3 リソース改善 対応。
 *            2006/5/21 CWK2-0103 FC バグ修正。
 *            2006/05/23 CWK2-0060FC 対応。
 *            2006/06/01 CWK2-0147FC 対応。
 *            2006/06/15 CWK2-0112PT2 対応。
 *            2006/06/28 CWK2-0019 FC 対応。
 *            2006/08/03 CWK2-0028MA 対応。
 *            2006/08/21 CWK2-0030FC2 対応。
 *            2006/09/07 CWK2-0143MA 対応。
 *            2008/01/23 v3_2-35 削除。
 *            2012/04/02 II-V1-4 変更。
 *            2016/12/06 故障管理ID：0002506 対応。
 *            2026/02/20 IV-V1-2-1 削除。</p></p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/2/20 千葉 哲也 CWK2-0089 SI3 リソース改善対応
 * @author 2006/5/21 相原 淳二 CWK2-0103 FC バグ修正
 * @author 2006/05/23 内海 淳 CWK2-0060FC 対応
 * @author 2006/06/01 山中 泉 CWK2-0147FC 対応
 * @author 2006/06/15 内海 淳 CWK2-0112PT2 対応
 * @author 2006/06/28 相原 淳二 CWK2-0019 FC 対応
 * @author 2006/08/03 内海 淳 CWK2-0028MA 対応
 * @author 2006/08/21 内海 淳 CWK2-0030FC2 対応
 * @author 2006/09/07 内海 淳 CWK2-0143MA 対応
 * @author 2008/01/23 阿部 雄太 v3_2-35 削除
 * @author 2012/04/02 水野 陽一 II-V1-4 変更
 * @author 2016/12/06 李 恵真 故障管理ID：0002506 対応
 * @author 2026/02/20 久保田 萌実 IV-V1-2-1 削除
 */
public class ScExbizMonitorOutTarget1CL extends AbstractSupportFrame
            implements IMessageReceiver, ICustSearchCallBack, IExbizEquipSrchCallBack,
            IParameterReceiver, IMsgDialogCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ScExbizMonitorOutTarget1CL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 対応情報変更(業拡[監視対象外])1/2 の機能 ID です。
     */
    private static final String FUNCTION_ID = "F010611";

    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "対応情報変更(業拡[監視対象外])1/2 ";
    /**
     * メッセージIDです。
     */
    private static final String MESSAGE_ID = "BF0511";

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
     * 停電原因リストです。
     */
    private List teidenGeninList = null;

    /**
     * 初期データBOです。
     */
    private SupportEntryBO initDataBO = null;

    /**
     * 東西端末区分です。
     */
    private int opcKbn = NullValueConstants.INT_NULL;

    /**
     * 終了フラグです。
     */
    private boolean endFlg = true;

    /**
     * 対応情報変更(業拡[監視対象外])2/2画面です。
     */
    private ScExbizMonitorOutTarget2CL nextPage = null;

    /**
     * イベント有効・無効フラグです。
     */
    private boolean invalFlg = true;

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
    // IV-V1-2-1 削除開始
    ///**
    // * 登録が正常に完了のメッセージＩＤです。
    // */
    //private static final String REGIST_FINISHED_DIALOG = "CZ00015";
    // IV-V1-2-1 削除終了
    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    /**
     * データが削除されました場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_DELETED = "CZ00121";

    /**
     * 指定されたデータ存在しない場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_NOTEXIST = "CZ00014";

    /**
     * 業拡設備検索の子画面から受け取った遷移パラメータです。
     */
    private ExbizEquipSrchDelivCP delivCp = null;

    /**
     * お客様検索の子画面から遷移パラメータを受けるためのインターフェースです。
     */
    final ICustSearchCallBack callBackCust = this;

    /**
     * 業拡設備検索の子画面から遷移パラメータを受けるためのインターフェースです。
     */
    final IExbizEquipSrchCallBack callBackExbiz = this;

    /**
     * 業拡設備検索の子画面です。
     */
    private ExbizEquipSrchCL exbizEquipSrchCL = null;

    /**
     * お客様検索の子画面から受け取った遷移パラメータです。
     */
    private List delivListCust = null;

    /**
     * お客様検索の子画面です。
     */
    private CustSearchCL custSearchCL = null;

    /**
     * ダイアログ表示フラグです。
     */
    private boolean dialogShowFlag = false;

    /**
     * ダイアログです。
     */
    private BaseDialog theDialog;

    /**
     * ダイアログの処理種別コードです。
     */
    private int dialogKind = 0;
    // IV-V1-2-1 削除開始
    ///**
    // * ダイアログの処理種別コード（変更完了OK）です。
    // */
   //private static final int DIALOG_KIND_REGOK = 1;
    // IV-V1-2-1 削除終了
    /**
     * ダイアログの処理種別コード（変更情報取得失敗）です。
     */
    private static final int DIALOG_KIND_NODATA = 2;

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 情報種別パネルです。
     */
    private BasePanel johosbtPanel = null;

    /**
     * 情報種別パネルです。
     */
    private BasePanel userPanel = null;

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
     * ビルテキストフィールドです。
     */
    private BaseTextField billText = null;

    /**
     * フロアラベルです。
     */
    private BaseLabel floorLabel = null;

    /**
     * フロアテキストフィールドです。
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

    // CWK2-0103 FC 追加開始
    /**
     * 号器ラベルです。
     */
    private BaseLabel goukiLabel = null;

    /**
     * 号器コンボボックスです。
     */
    private BaseTextField goukiText = null;
    // CWK2-0103 FC 追加終了

    /**
     * お客様会社ラベルです。
     */
    private BaseLabel userKaiLabel = null;

    /**
     * お客様会社テキストフィールドです。
     */
    private BaseTextField userKaiText = null;

    /**
     * お客様部署ラベルです。
     */
    private BaseLabel userBusyoLabel = null;

    /**
     * お客様部署テキストフィールドです。
     */
    private BaseTextField userBusyoText = null;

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
     * 対応番号ラベルです。
     */
    private BaseLabel taioNumbLabel = null;

    /**
     * 対応番号テキストフィールドです。
     */
    private BaseTextField taioNumbText = null;

    /**
     * お客様設備検索ボタンです。
     */
    private BaseButton userSearchButton = null;

    /**
     * 業拡設備検索ボタンです。
     */
    private BaseButton gyokakuSearchButton = null;

    /**
     * クリアボタンです。
     */
    private BaseButton clearButton = null;

    /**
     * 更新ボタンです。
     */
    private BaseButton renewButton = null;

    /**
     * 次へボタンです。
     */
    private BaseButton nextButton = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * Calendarインスタンスです。
     */
    private Calendar gCalendar = Calendar.getInstance();

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(ScExbizMonitorOutTarget1CL.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ScExbizMonitorOutTarget1CL() {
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
        // IV-V1-2-1 変更行
        // this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 835, 615));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 835 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT,  615 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        this.setContentPane(getMainPanel());
        // フォーカスのセット
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 情報種別コンボボックスフォーカスのセット
        order.addOrderComponent(getJohosbtComboBox());
        // 情報区分コンボボックスフォーカスのセット
        order.addOrderComponent(getJohokbnComboBox());
        // 対応優先度コンボボックスフォーカスのセット
        order.addOrderComponent(getTaioPriorityComboBox());
        // お客様テキストフィールドフォーカスのセット
        order.addOrderComponent(getUserKaiText());
        // お客様部署テキストフィールドフォーカスのセット
        order.addOrderComponent(getUserBusyoText());
        // お客様検索ボタンフォーカスのセット
        order.addOrderComponent(getUserSearchButton());
        // エリアコンボボックスフォーカスのセット
        order.addOrderComponent(getAreaComboBox());
        // 県域コンボボックスフォーカスのセット
        order.addOrderComponent(getKenikiComboBox());
        // 業拡設備検索ボタンフォーカスのセット
        order.addOrderComponent(getGyokakuSearchButton());
        // サービスセンタコンボボックスフォーカスのセット
        order.addOrderComponent(getScComboBox());
        // クリアボタンフォーカスのセット
        order.addOrderComponent(getClearButton());
        // フロアテキストフィールドフォーカスのセット
        order.addOrderComponent(getFloorText());
        // 設備テキストフィールドフォーカスのセット
        order.addOrderComponent(getSetubiText());
        // CWK2-0103 FC 追加開始
        // 号器テキストフィールドフォーカスのセット
        order.addOrderComponent(getGoukiText());
        // CWK2-0103 FC 追加終了
        // 警報種別コンボボックスフォーカスのセット
        order.addOrderComponent(getKeihousbtComboBox());
        // 警報内容テキストフィールドフォーカスのセット
        order.addOrderComponent(getKeihouNaiyoText());
        // v3_2-35 削除開始
        // 対応分類コンボボックスフォーカスのセット
        //order.addOrderComponent(getTaioBunruiComboBox());
        // v3_2-35 削除終了
        // 発生日時フォーカスのセット
        order.addOrderComponent(getGenerationDateCalendarPanel());
        // 復旧日時フォーカスのセット
        order.addOrderComponent(getRestorationDateCalendarPanel());
        // 更新ボタンフォーカスのセット
        order.addOrderComponent(getRenewButton());
        // 次へボタンフォーカスのセット
        order.addOrderComponent(getNextButton());
        // 閉じるボタンフォーカスのセット
        order.addOrderComponent(getCloseButton());
        // コンボボックスの非活性
        areaComboBox.setEnabled(false);
        kenikiComboBox.setEnabled(false);
        scComboBox.setEnabled(false);

        // ボタンの非活性
        clearButton.setEnabled(false);
        nextButton.setEnabled(false);
        userSearchButton.setEnabled(false);
        gyokakuSearchButton.setEnabled(false);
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
    public void receiveParameter(AbstractFrame newParentFrame, Object newParameter) {
        parentFrame = newParentFrame;
        if (newParameter != null) {
            // 画面間パラメータを取得します。
            cp = (SupportEntryCP) newParameter;
            // 東西識別区分を取得します。
            if (cp.getOpcSbtCd() != NullValueConstants.INT_NULL) {
                opcKbn = cp.getOpcSbtCd();
            } else {
                opcKbn = Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn());
            }
            // 激甚フラグが「切り替え・引渡し中」の場合、登録画面を閉じる。
            if (isGekijin(opcKbn)) {
                closeActionPerformed();
            }

            // 画面固定項目の生成
            doInitDisplay();

            // サーバから初期情報を取得し、画面に表示します。
            getInitData();

            // ボタンを解除します
            userSearchButton.setEnabled(true);
            gyokakuSearchButton.setEnabled(true);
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
        // 東西ＯＰＣ識別ＣＤをセット
        requestBO.setOpcSbtCd(opcKbn);
        // 送信元機能名をセット
        requestBO.setSenderFunctionId(FUNCTION_ID);
        requestBO.setSenderFunctionName(FUNCTION_NAME);
        // 呼び出し元をセットする。
        requestBO.setCallOrigin(SupportEntryReqBO.CALL_ORIGIN_INDIVIDUAL);
        // 対応要求種別CDをセット
        requestBO.setReqSbtCd(SupportInfoReqSbtCdConstants.UPDATE);
        // 処理区分をセット
        requestBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);

        // 端末情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
        // 端末区分を設定します。
        requestBO.setTermId(clientInfo.getTermId());
        // ユーザ区分を設定します。
        requestBO.setUserKbnCd(clientInfo.getUserKbnCd());
        // 激甚フラグを設定します。
        requestBO.setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());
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
        // 個別監視フラグセットします。ユーザ指摘：基本監視エリアに固定 2005/7/16 唐
        requestBO.setKansiFlg(KansiFlagConstants.BASIC);

        return requestBO;
    }

    /**
     * <p>[概 要] 画面中固定項目の表示（初期のみ）を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void doInitDisplay() {
        // 情報区分コンボボックス
        johokbnComboBox.addBaseComboBoxItem(new BaseComboBoxItem("", ""));
        BaseComboBoxItem item = new BaseComboBoxItem(JohoKbnNmConstants.STR_BL
                + "（" + JohoKbnNmConstants.STR_MONITOR_OFF + "）",
                String.valueOf(JohoKbnCdConstants.BL_MONITOR_OFF));
        johokbnComboBox.addBaseComboBoxItem(item);
        item = new BaseComboBoxItem(JohoKbnNmConstants.STR_EXBIZ
                + "（" + JohoKbnNmConstants.STR_MONITOR_OFF + "）",
                String.valueOf(JohoKbnCdConstants.EXBIZ_MONITOR_OFF));
        johokbnComboBox.addBaseComboBoxItem(item);
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        if (dialogKind != 0) {
            if (dialogKind == DIALOG_KIND_NODATA && answer == DialogConstants.OK_OPTION) {
                // 画面を閉じます。
                closeActionPerformed();
                // 対応一覧画面の再表示
                if (parentFrame != null && parentFrame.isDisplayable()) {
                    if (parentFrame instanceof SupportInfoListCL) {
                        ((SupportInfoListCL) parentFrame).doRefreshAction();
                    } else if (parentFrame instanceof SupportInfoSrchListCL) {
                        ((SupportInfoSrchListCL) parentFrame).doRefreshAction();
                    }
                }
            }
        } else {
            if (answer == DialogConstants.OK_OPTION && endFlg) {
                // ＯＫが押されたとき処理を終了する。
                closeActionPerformed();
            }
        }
        dialogKind = 0;
    }

    /**
     * <p>[概 要] 処理完了ダイアログを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ダイアログ
     */
    public BaseDialog resultDialog() {
        if (dialogShowFlag) {
            dialogShowFlag = false;
            return theDialog;
        }
        dialogShowFlag = false;
        return null;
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
        }
        dispose();

        // CWK2-0019 FC 追加開始
        // 画面を閉じたことを通知する。
        FrameFactory.close(this);
        // CWK2-0019 FC 追加終了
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
            String errMsgId = resBO.getDialogMessageId();
            if (resBO.isProcessResultError()) {
                if (resBO.getProcessResult().equals(
                        ProcessResultConstants.ERROR)) {
                    endFlg = reqBO.getInitFlg();
                    if (SEARCH_RESULT_DELETED.equals(errMsgId)
                            || SEARCH_RESULT_ZERO.equals(errMsgId)
                            || SEARCH_RESULT_NOTEXIST.equals(errMsgId)) {
                        dialogKind = DIALOG_KIND_NODATA;
                    }
                    return;
                }
            }
            // 画面表示します
            if (reqBO.getDesisionType() == AbstractSupportRequestMsgBO.DESISION_TYPE_P_1) {
                // 画面表示します。
                doResultDisplay();
                endFlg = false;
            } else if (reqBO.getDesisionType() == AbstractSupportRequestMsgBO.DESISION_TYPE_P_2) {
                endFlg = true;
                // 画面を閉じます。
                closeActionPerformed();
                // 対応一覧画面の再表示
                if (parentFrame != null && parentFrame.isDisplayable()) {
                    if (parentFrame instanceof SupportInfoListCL) {
                        ((SupportInfoListCL) parentFrame).doRefreshAction();
                    } else if (parentFrame instanceof SupportInfoSrchListCL) {
                        ((SupportInfoSrchListCL) parentFrame).doRefreshAction();
                    }
                }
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
        SupportEntryComboBO comboBO = new SupportEntryComboBO();
        if (resBO.getComboData() != null) {
            comboBO = resBO.getComboData();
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
        List wkList = comboBO.getAreaResultList();
        if (wkList != null && wkList.size() > 0) {
            selCode = "";
            if (dataBO.getSitenCd() != NullValueConstants.INT_NULL) {
                selCode = Integer.toString(dataBO.getSitenCd());
            }
            //CWK2-0028MA 追加開始
            if (selCode != null && selCode.length() > 0) {
                // 現在選択されているエリアと異なるOPS区分のエリア情報を取得情報リストから除去する。
                String selectOps = null;
                // 選択エリアのOPS区分を取得する。
                for (int i = 0; i < wkList.size(); i++) {
                    String code = null;
                    Map row = (Map) wkList.get(i);
                    if (row.get(SupportEntryComboBO.SITEN_CD) != null) {
                        code = row.get(SupportEntryComboBO.SITEN_CD).toString();
                    }
                    if (code != null && code.equals(selCode)) {
                        selectOps = row.get(SupportEntryComboBO.OPSSBT_CD).toString();
                        break;
                    }
                }
                // 選択エリアのOPS区分と異なるOPS区分のエリア情報の除去を行う。
                if (selectOps != null) {
                    for (int i = wkList.size(); i > 0; i--) {
                        Map row = (Map) wkList.get(i - 1);
                        String ops = row.get(SupportEntryComboBO.OPSSBT_CD).toString();
                        if (!selectOps.equals(ops)) {
                            wkList.remove(i - 1);
                        }
                    }
                }
            }
            //CWK2-0028MA 追加終了
            setComboboxList(areaComboBox, wkList, SupportEntryComboBO.SITEN_NM,
                    SupportEntryComboBO.SITEN_CD, selCode, SupportEntryComboBO.OPSSBT_CD);
        }
        oyaFlg = (areaComboBox.getSelectedIndex() > 0);
        // 県域コンボボックス
        wkList = comboBO.getPreRegResultList();
        if (oyaFlg && wkList != null && wkList.size() > 0) {
            selCode = "";
            if (dataBO.getEigyoCd() != NullValueConstants.INT_NULL) {
                selCode = Integer.toString(dataBO.getEigyoCd());
            }
            setComboboxList(kenikiComboBox, wkList, SupportEntryComboBO.EIGYO_NM,
                    SupportEntryComboBO.EIGYO_CD, selCode);
        }
        oyaFlg = (kenikiComboBox.getSelectedIndex() > 0);
        // サービスセンタコンボボックス
        wkList = comboBO.getServCntResultList();
        if (oyaFlg && wkList != null && wkList.size() > 0) {
            selCode = "";
            if (dataBO.getScCd() != NullValueConstants.INT_NULL) {
                selCode = Integer.toString(dataBO.getScCd());
            }
            setComboboxList(scComboBox, wkList, SupportEntryComboBO.SC_NM,
                    SupportEntryComboBO.SC_CD, selCode);
        }
        // 初期データの画面表示
        if (reqBO.getInitFlg()) {
            // 初期の場合、データBOを退避します。
            initDataBO = dataBO;
            // 対応番号を存在する場合
            if (dataBO.getTaiouNo() != null) {
                taioNumbText.setText(dataBO.getTaiouNo());
            }
            // 停電原因リストの退避
            teidenGeninList = comboBO.getTeidenResultList();
            //CWK2-0143MA 修正開始
            //// ビル名称のみ存在する場合
            //if (dataBO.getBillTaNm() != null) {
            //    billText.setText(dataBO.getBillTaNm());
            //    if (dataBO.getBillId() != null) {
            //        delivCp = new ExbizEquipSrchDelivCP();
            //        delivCp.setBillNm(dataBO.getBillTaNm());
            //        delivCp.setBillId(dataBO.getBillId());
            //    }
            //}
            //// フロア名称存在する場合
            //if (dataBO.getFloorTaNm() != null) {
            //    floorText.setText(dataBO.getFloorTaNm());
            //}
            //// 設備名称存在する場合
            //if (dataBO.getTaiouSotNm() != null) {
            //    setubiText.setText(dataBO.getTaiouSotNm());
            //    if (dataBO.getSotiId() != null) {
            //        if (delivCp == null) {
            //            delivCp = new ExbizEquipSrchDelivCP();
            //        }
            //        delivCp.setHontaiSotiId(dataBO.getSotiId());
            //        delivCp.setSotiNm(dataBO.getTaiouSotNm());
            //    }
            //}
            // ビル名称のみ存在する場合
            if (dataBO.getBillTaNm() != null) {
                billText.setText(dataBO.getBillTaNm());
            }
            // フロア名称存在する場合
            if (dataBO.getFloorTaNm() != null) {
                floorText.setText(dataBO.getFloorTaNm());
            }
            // 設備名称存在する場合
            if (dataBO.getTaiouSotNm() != null) {
                setubiText.setText(dataBO.getTaiouSotNm());
            }
            if (dataBO.getBillId() != null || dataBO.getTaiouSotNm() != null) {
                if (delivCp == null) {
                    delivCp = new ExbizEquipSrchDelivCP();
                }
                delivCp.setBillNm(dataBO.getBillTaNm());
                delivCp.setBillId(dataBO.getBillId());
                delivCp.setBasyo(dataBO.getFloorTaNm());
                delivCp.setHontaiSotiId(dataBO.getSotiId());
                delivCp.setSotiNm(dataBO.getTaiouSotNm());
            }
            //CWK2-0143MA 修正終了
            // CWK2-0103 FC 追加開始
            // 号器存在する場合
            if (dataBO.getGoki() != NullValueConstants.INT_NULL) {
                goukiText.setText(String.valueOf(dataBO.getGoki()));
            }
            // CWK2-0103 FC 追加終了
            // お客様会社（資産管理会社）
            if (dataBO.getSisnkaiTaNm() != null) {
                userKaiText.setText(dataBO.getSisnkaiTaNm());
            }
            // 資産管理事務所（お客様部署）のセット
            if (dataBO.getSisnjgshNm() != null) {
                userBusyoText.setText(dataBO.getSisnjgshNm());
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
            wkList = comboBO.getJyohoSbtResultList();
            if (wkList != null && wkList.size() > 0) {
                selCode = "";
                if (dataBO.getJohosbtCd() != NullValueConstants.INT_NULL) {
                    selCode = Integer.toString(dataBO.getJohosbtCd());
                }
                setComboboxList(johosbtComboBox, wkList, SupportEntryComboBO.JOHOSBT_NM,
                        SupportEntryComboBO.JOHOSBT_CD, selCode);
            }
            // 情報区分コンボボックス
            if (dataBO.getJohokbnCd() != NullValueConstants.INT_NULL) {
                if (dataBO.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_OFF) {
                    johokbnComboBox.setSelectedIndex(1);
                } else if (dataBO.getJohokbnCd() == JohoKbnCdConstants.EXBIZ_MONITOR_OFF) {
                    johokbnComboBox.setSelectedIndex(2);
                }
            }
            // 対応優先度コンボボックス
            wkList = comboBO.getTaiouUsenResultList();
            if (wkList != null && wkList.size() > 0) {
                selCode = "";
                if (dataBO.getTaiouYusenCd() != NullValueConstants.INT_NULL) {
                    selCode = Integer.toString(dataBO.getTaiouYusenCd());
                }
                int taiouYusenCd = dataBO.getTaiouYusenCd();
                List wkList2 = new ArrayList();
                for (int i = 0; i < wkList.size(); i++) {
                    Map wkMap = (Map)wkList.get(i);
                    int code = Integer.parseInt(wkMap.get(SupportEntryComboBO.TAIOU_YUSEN_CD).toString());
                    if (taiouYusenCd == TaiouYusenCdConstants.PRESERVATION && code == taiouYusenCd) {
                        wkList2.add(wkMap);
                        break;
                    } else if (taiouYusenCd == TaiouYusenCdConstants.IMPORTANT
                            || taiouYusenCd == TaiouYusenCdConstants.GENERAL) {
                        if (code == TaiouYusenCdConstants.IMPORTANT
                                || code == TaiouYusenCdConstants.GENERAL) {
                            wkList2.add(wkMap);
                        }
                    }
                }
                setComboboxList(taioPriorityComboBox,
                        wkList2, SupportEntryComboBO.TAIOU_YUSEN_NM,
                        SupportEntryComboBO.TAIOU_YUSEN_CD, selCode);
            }
            // v3_2-35 削除開始
            // 対応分類コンボボックス
            //wkList = comboBO.getTaiouBnriResultList();
            //if (wkList != null && wkList.size() > 0) {
            //    selCode = "";
            //    if (dataBO.getTaioubunruiCd() != NullValueConstants.INT_NULL) {
            //        selCode = Integer.toString(dataBO.getTaioubunruiCd());
            //    }
            //    setComboboxList(taioBunruiComboBox, wkList, SupportEntryComboBO.TAIOUBUNRUI_NM,
            //            SupportEntryComboBO.TAIOUBUNRUI_CD, selCode);
            //}
            // v3_2-35 削除終了
            // 警報種別コンボボックス
            wkList = comboBO.getKeihouSbtResultList();
            if (wkList != null && wkList.size() > 0) {
                selCode = "";
                if (dataBO.getKeihousbtCd() != NullValueConstants.INT_NULL) {
                    selCode = Integer.toString(dataBO.getKeihousbtCd());
                }
                setComboboxList(keihousbtComboBox, wkList, SupportEntryComboBO.KEIHOUSBT_NM,
                        SupportEntryComboBO.KEIHOUSBT_CD, selCode);
            }
            // ２ページ目を初期化します。
            if (nextPage == null) {
                nextPage = new ScExbizMonitorOutTarget2CL();
                // 次の画面へ渡すCPを生成します。
                nextPage.receiveParameter(this, dataBO);
                nextPage.setOlderParentFrame(parentFrame);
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
    private void combAreaChangeActionPerformed(int idx) {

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
        //CWK2-0112PT2 削除
        //String scCd = scComboBox.getSelectedCode();

        // コンボボックスの配列を生成する
        BaseComboBox[] cbx = new BaseComboBox[] {areaComboBox, kenikiComboBox,
                scComboBox};

        // リクエストＢＯを作成
        reqBO = getRequestBO();
        SupportEntryBO dataBO = new SupportEntryBO();

        // エリアを選択した場合
        if (idx == 0) {
            // エリア以下のコンボボックスをクリア、サービスセンタまで不活性
            for (int i = 2; i > 0; i--) {
                cbx[i].removeAllItems();
                cbx[i].setEnabled(false);
            }
            if (areaComboBox.getSelectedIndex() <= 0) {
                return;
            }
            // 検索フラグをタイプ１でセットします。
            dataBO.setSitenCd(Integer.parseInt(sitendCd.substring(1)));
            srchFlg[1] = SupportEntryReqBO.SEARCH_TYPE_ON;
        }

        // 県域を選択した場合
        if (idx == 1) {
            // 県域以下のコンボボックスをクリア、サービスセンタまで不活性
            for (int i = 2; i > 1; i--) {
                cbx[i].removeAllItems();
                cbx[i].setEnabled(false);
            }
            if (kenikiComboBox.getSelectedIndex() <= 0) {
                return;
            }
            // 検索フラグをタイプ１でセットします。
            dataBO.setSitenCd(Integer.parseInt(sitendCd.substring(1)));
            dataBO.setEigyoCd(Integer.parseInt(eigyoCd));
            srchFlg[2] = SupportEntryReqBO.SEARCH_TYPE_ON;
        }

        // 初期フラグをセットする
        reqBO.setInitFlg(false);
        // データBOをセット
        reqBO.setEntryData(dataBO);
        // 東西ＯＰＣ識別ＣＤをセット
        if (sitendCd != null && sitendCd.length() > 0) {
            // エリアを選択した場合
            reqBO.setOpcSbtCd(Integer.parseInt(sitendCd.substring(0, 1)));
        } else {
            reqBO.setOpcSbtCd(opcKbn);
        }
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
     * <p>[概 要] 更新ボタン押下時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void entryBtnActionPerformed() {
        // 入力チェックを行います。
        if (!isInputChkOk()) {
            return;
        }
        // リクエストBO
        reqBO = new SupportEntryReqBO();
        // 入力情報をセットします。
        setInputInfoToDataBO();
        reqBO.setEntryData(initDataBO);
        // 呼び出し元をセットする。
        reqBO.setCallOrigin(SupportEntryReqBO.CALL_ORIGIN_INDIVIDUAL);
        // 対応要求種別CDをセット
        reqBO.setReqSbtCd(SupportInfoReqSbtCdConstants.UPDATE);
        // 電文IDセット
        reqBO.setMessageId(MESSAGE_ID);
        // 初期表示フラグ
        reqBO.setInitFlg(false);
        // 東西ＯＰＣ識別ＣＤをセット
        String sitendCd = areaComboBox.getSelectedCode();
        if (sitendCd != null && sitendCd.length() > 0) {
            // エリアを選択した場合
            reqBO.setOpcSbtCd(Integer.parseInt(sitendCd.substring(0, 1)));
        } else {
            reqBO.setOpcSbtCd(opcKbn);
        }
        // 送信元機能名をセット
        reqBO.setSenderFunctionName(FUNCTION_NAME);
        // 送信元機能IDをセット
        reqBO.setSenderFunctionId(FUNCTION_ID);

        // 処理区分をセット
        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
        // 登録スレッド起動
        SComEventThread thrd = new SComEventThread(this, reqBO, true);
        thrd.start();
    }

    /**
     * <p>[概 要] 画面入力項目の入力チェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return チェック結果
     */
    private boolean isInputChkOk() {
        // 必須チェック
        BaseComboBox[] cbx = new BaseComboBox[] {johosbtComboBox, johokbnComboBox,
                taioPriorityComboBox, areaComboBox, kenikiComboBox};
        final String[] itemName = {"情報種別", "情報区分", "対応優先度",
                "エリア", "県域", "発生日時", "復旧日時"};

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
            hissuErrorMsgDlg(INDISP_WARNING_DIALOG, new String[] {itemName[5]});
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
     * <p>[概 要] 次へボタン押下時の処理です。</p>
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

        //CWK2-0143MA 修正開始
        //// ビル情報セット
        //String wkStr = trimAll(billText.getText());
        //initDataBO.setBillTaNm(wkStr);
        //
        //// 業拡設備検索した場合
        //String bkBillNm = "";
        //if (delivCp != null && delivCp.getBillNm() != null) {
        //    bkBillNm = trimAll(delivCp.getBillNm());
        //}
        //initDataBO.setBillId(null);
        //if (isStrEquals(bkBillNm, wkStr)) {
        //    if (delivCp != null && delivCp.getBillId() != null) {
        //        initDataBO.setBillId(delivCp.getBillId());
        //    }
        //}
        //
        //// フロア情報セット
        //wkStr = trimAll(floorText.getText());
        //initDataBO.setFloorCd(NullValueConstants.INT_NULL);
        //initDataBO.setFloorTaNm(wkStr);
        //
        //// 設備情報セット
        //wkStr = trimAll(setubiText.getText());
        //initDataBO.setTaiouSotNm(wkStr);
        //
        ////CWK2-0060FC 削除開始
        ////// CWK2-0103 FC 追加開始
        ////wkStr = trimAll(goukiText.getText());
        ////initDataBO.setGoki(NullValueConstants.INT_NULL);
        ////if (wkStr != null) {
        ////    initDataBO.setGoki(Integer.parseInt(wkStr));
        ////} else {
        ////    initDataBO.setGoki(NullValueConstants.INT_NULL);
        ////}
        ////// CWK2-0103 FC 追加終了
        ////CWK2-0060FC 削除終了
        //
        //// 業拡設備検索した場合
        //String bkSotNm = "";
        //if (delivCp != null && delivCp.getSotiNm() != null) {
        //    bkSotNm = trimAll(delivCp.getSotiNm());
        //}
        //initDataBO.setSotiId(null);
        ////CWK2-0060FC 修正開始
        ////if (isStrEquals(bkSotNm, wkStr)) {
        //if (isStrEquals(bkSotNm, wkStr)
        //        && initDataBO.getBillId() != null) {
        ////CWK2-0060FC 修正終了
        //    if (delivCp != null && delivCp.getHontaiSotiId() != null) {
        //        initDataBO.setSotiId(delivCp.getHontaiSotiId());
        //    }
        //}
        String wkStr = null;
        if (delivCp != null) {
            // ビル情報セット
            initDataBO.setBillTaNm(trimAll(billText.getText()));
            // フロア情報セット
            initDataBO.setFloorCd(NullValueConstants.INT_NULL);
            initDataBO.setFloorTaNm(trimAll(floorText.getText()));
            // 設備情報セット
            initDataBO.setTaiouSotNm(trimAll(setubiText.getText()));
            // 業拡設備検索画面からの情報を引き継いでいる場合
            if (isStrEquals(trimAll(delivCp.getBillNm()), initDataBO.getBillTaNm())
                    && isStrEquals(trimAll(delivCp.getBasyo()), initDataBO.getFloorTaNm())
                    && isStrEquals(trimAll(delivCp.getSotiNm()), initDataBO.getTaiouSotNm())) {
                initDataBO.setBillId(delivCp.getBillId());
                initDataBO.setSotiId(delivCp.getHontaiSotiId());
            } else {
                initDataBO.setBillId(null);
                initDataBO.setSotiId(null);
            }
        } else {
            // ビル情報セット
            initDataBO.setBillTaNm(trimAll(billText.getText()));
            initDataBO.setBillId(null);
            // フロア情報セット
            initDataBO.setFloorCd(NullValueConstants.INT_NULL);
            initDataBO.setFloorTaNm(trimAll(floorText.getText()));
            // 設備情報セット
            initDataBO.setTaiouSotNm(trimAll(setubiText.getText()));
            initDataBO.setSotiId(null);
        }
        //CWK2-0143MA 修正終了

        // 資産管理会社（お客様会社）のセット
        wkStr = trimAll(userKaiText.getText());
        initDataBO.setSisnkaiSotaCd(NullValueConstants.INT_NULL);
        initDataBO.setSisnkaiTaNm(wkStr);

        // 資産管理事務所（お客様部署）のセット
        wkStr = trimAll(userBusyoText.getText());
        initDataBO.setSisnjgshCd(NullValueConstants.INT_NULL);
        if (wkStr != null && wkStr.trim().length() > 0) {
            initDataBO.setSisnjgshNm(wkStr.trim());
        } else {
            initDataBO.setSisnjgshNm(null);
        }

        //CWK2-0060FC 追加開始
        wkStr = trimAll(goukiText.getText());
        initDataBO.setGoki(NullValueConstants.INT_NULL);
        if (wkStr != null) {
            initDataBO.setGoki(Integer.parseInt(wkStr));
        } else {
            initDataBO.setGoki(NullValueConstants.INT_NULL);
        }
        //CWK2-0060FC 追加終了

        // 情報種別情報セット
        initDataBO.setJohosbtCd(getComboSelCode(johosbtComboBox));

        // 情報区分セット
        initDataBO.setJohokbnCd(getComboSelCode(johokbnComboBox));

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
        if (wkStr != null) {
            initDataBO.setKeihouTaNm(wkStr.trim());
        } else {
            initDataBO.setKeihouTaNm(null);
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
                    //故障管理ID：0002506 修正行
                    //0);
                    59);
            gCalendar.set(Calendar.MILLISECOND, 0);
            endMdt = new Timestamp(gCalendar.getTimeInMillis());
        }
        initDataBO.setHatuDt(startMdt);
        initDataBO.setHukuDt(endMdt);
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
        BaseDialog dialog = BaseDialog.createDialog(this, this.getTitle(), sdf.format(new Date()),
                            DialogConstants.BUTTON_KIND_OK, DialogConstants.MESSAGE_KIND_ERROR,
                            errKind, errText);

        // ダイアログを表示します。
        dialog.showDialog();
    }

    /**
     * <p>[概 要] 確認ダイアログを出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param errKind エラーの種類
     * @param errText エラーメッセージ文
     */
    // IV-V1-2-1 削除開始
//    private void showInformMsgDlg(String errKind, String[] errText) {
//
//        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//        BaseDialog dialog = BaseDialog.createDialog(this,
//                this.getTitle(),
//                sdf.format(new Date()),
//                DialogConstants.BUTTON_KIND_OK,
//                DialogConstants.MESSAGE_KIND_INFORMATION,
//                errKind,
//                errText);
//
//        // ダイアログを表示します。
//        dialog.showDialog();
//    }
    // IV-V1-2-1 削除終了
    /**
     * <p>[概 要] 対応番号ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号ラベル
     */
    private BaseLabel getTaioNumbLabel() {
        if (taioNumbLabel == null) {
            taioNumbLabel = new BaseLabel();
            taioNumbLabel.setBounds(10, 10, 65, 25);
            taioNumbLabel.setText("対応番号：");
        }
        return taioNumbLabel;
    }

    /**
     * <p>[概 要] 対応番号テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号テキストフィールド
     */
    private BaseTextField getTaioNumbText() {
        if (taioNumbText == null) {
            taioNumbText = new BaseTextField();
            taioNumbText.setBounds(90, 10, 80, 25);
            taioNumbText.setEditable(false);
            taioNumbText.setLimitLen(11, false);
            taioNumbText.setFocusable(false);
        }
        return taioNumbText;
    }
    /**
     * <p>[概 要] 情報種別ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報種別ラベル
     */
    private BaseLabel getJohosbtLabel() {
        if (johosbtLabel == null) {
            johosbtLabel = new BaseLabel();
            johosbtLabel.setBounds(10, 45, 65, 25);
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
            johosbtComboBox.setBounds(90, 45, 95, 25);
            johosbtComboBox.setLimitLen(10, false);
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
            johokbnLabel.setBounds(240, 45, 65, 25);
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
            // johokbnComboBox.setBounds(310, 45, 135, 25);
            johokbnComboBox.setBounds(310, 45, 137, 25);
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
            taioPriorityLabel.setBounds(495, 45, 80, 25);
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
            taioPriorityComboBox.setBounds(580, 45, 95, 25);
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
            areaComboBox.setBounds(90, 10, 90, 25);
            areaComboBox.setLimitLen(10, false);
            areaComboBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combAreaChangeActionPerformed(0);
                        //CWK2-0143MA 削除開始
                        ////CWK2-0060FC 追加開始
                        //if (initDataBO != null) {
                        //    initDataBO.setBillId("");
                        //    initDataBO.setBillTaNm("");
                        //    initDataBO.setFloorTaNm("");
                        //    initDataBO.setSotiId("");
                        //    initDataBO.setTaiouSotNm("");
                        //    initDataBO.setSotNm2("");
                        //}
                        //if (billText != null) {
                        //    billText.setText("");
                        //}
                        //if (floorText != null) {
                        //    floorText.setText("");
                        //}
                        //if (setubiText != null) {
                        //    setubiText.setText("");
                        //}
                        //if (goukiText != null) {
                        //    goukiText.setText("");
                        //}
                        ////CWK2-0060FC 追加終了
                        //CWK2-0143MA 削除終了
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
            kenikiLabel.setBounds(205, 10, 50, 25);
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
            kenikiComboBox.setBounds(260, 10, 90, 25);
            kenikiComboBox.setLimitLen(10, false);
            kenikiComboBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combAreaChangeActionPerformed(1);
                    }
                    //CWK2-0143MA 削除開始
                    ////CWK2-0060FC 追加開始
                    //if (initDataBO != null) {
                    //    initDataBO.setBillId("");
                    //    initDataBO.setBillTaNm("");
                    //    initDataBO.setFloorTaNm("");
                    //    initDataBO.setSotiId("");
                    //    initDataBO.setTaiouSotNm("");
                    //    initDataBO.setSotNm2("");
                    //}
                    //if (billText != null) {
                    //    billText.setText("");
                    //}
                    //if (floorText != null) {
                    //    floorText.setText("");
                    //}
                    //if (setubiText != null) {
                    //    setubiText.setText("");
                    //}
                    //if (goukiText != null) {
                    //    goukiText.setText("");
                    //}
                    ////CWK2-0060FC 追加終了
                    //CWK2-0143MA 削除終了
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
            scLabel.setBounds(370, 10, 110, 25);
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
            scComboBox.setBounds(470, 10, 150, 25);
            scComboBox.setLimitLen(20, false);
            //CWK2-0143MA 削除開始
            ////CWK2-0060FC 追加開始
            //scComboBox.addItemListener(new ItemListener() {
            //    public void itemStateChanged(ItemEvent e) {
            //        if (e.getStateChange() == ItemEvent.SELECTED) {
            //            if (initDataBO != null) {
            //                initDataBO.setBillId("");
            //                initDataBO.setBillTaNm("");
            //                initDataBO.setFloorTaNm("");
            //                initDataBO.setSotiId("");
            //                initDataBO.setTaiouSotNm("");
            //                initDataBO.setSotNm2("");
            //            }
            //            if (billText != null) {
            //                billText.setText("");
            //            }
            //            if (floorText != null) {
            //                floorText.setText("");
            //            }
            //            if (setubiText != null) {
            //                setubiText.setText("");
            //            }
            //            if (goukiText != null) {
            //                goukiText.setText("");
            //            }
            //        }
            //    }
            //});
            ////CWK2-0060FC 追加終了
            //CWK2-0143MA 削除終了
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
            billLabel.setBounds(10, 45, 45, 25);
            billLabel.setText("ビル：");
        }
        return billLabel;
    }

    /**
     * <p>[概 要] ビルテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルテキストフィールド
     */
    private BaseTextField getBillText() {
        if (billText == null) {
            billText = new BaseTextField();
            // CWK2-0147 FC 修正開始
//            billText.setBounds(90, 45, 184, 25);
//            billText.setLimitLen(26, false);
            billText.setBounds(90, 45, 252, 25);
            billText.setLimitLen(40, false);
            // CWK2-0147 FC 修正終了
            billText.setEditable(true);
        }
        return billText;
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
            floorText.setBounds(90, 80, 255, 25);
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
            setubiText.setBounds(90, 115, 495, 25);
            setubiText.setLimitLen(80, false);
            setubiText.setEditable(true);
        }
        return setubiText;
    }

    // CWK2-0103 FC 追加開始
    /**
     * <p>[概 要] 号器ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0103 FC 修正により追加</p>
     * @return 号器ラベル
     */
    private BaseLabel getGoukiLabel() {
        if (goukiLabel == null) {
            goukiLabel = new BaseLabel();
            goukiLabel.setBounds(620, 115, 50, 25);
            goukiLabel.setText("号器：");
        }
        return goukiLabel;
    }

    /**
     * <p>[概 要] 号器テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0103 FC 修正により追加</p>
     * @return 号器テキストフィールド
     */
    private BaseTextField getGoukiText() {
        if (goukiText == null) {
            goukiText = new BaseTextField();
            goukiText.setBounds(660, 115, 38, 25);
            goukiText.setLimitLen(4, true);
            goukiText.setEditable(true);
        }
        return goukiText;
    }
    // CWK2-0103 FC 追加終了

    /**
     * <p>[概 要] お客様会社ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return お客様会社ラベル
     */
    private BaseLabel getUserKaiLabel() {
        if (userKaiLabel == null) {
            userKaiLabel = new BaseLabel();
            userKaiLabel.setBounds(10, 10, 80, 25);
            userKaiLabel.setText("お客様会社：");
        }
        return userKaiLabel;
    }

    /**
     * <p>[概 要] お客様会社テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return お客様会社テキストフィールド
     */
    private BaseTextField getUserKaiText() {
        if (userKaiText == null) {
            userKaiText = new BaseTextField();
            userKaiText.setBounds(90, 10, 375, 25);
            userKaiText.setLimitLen(60, false);
            userKaiText.setEditable(true);
        }
        return userKaiText;
    }

    /**
     * <p>[概 要] お客様部署ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return お客様部署ラベル
     */
    private BaseLabel getUserBusyoLabel() {
        if (userBusyoLabel == null) {
            userBusyoLabel = new BaseLabel();
            userBusyoLabel.setBounds(10, 45, 80, 25);
            userBusyoLabel.setText("お客様部署：");
        }
        return userBusyoLabel;
    }

    /**
     * <p>[概 要] お客様部署テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return お客様部署テキストフィールド
     */
    private BaseTextField getUserBusyoText() {
        if (userBusyoText == null) {
            userBusyoText = new BaseTextField();
            userBusyoText.setBounds(90, 45, 255, 25);
            userBusyoText.setLimitLen(40, false);
            userBusyoText.setEditable(true);
        }
        return userBusyoText;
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
            keihousbtComboBox.setBounds(90, 10, 90, 25);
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
            keihouNaiyoText.setBounds(90, 45, 195, 25);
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
    //        taioBunruiLabel.setBounds(350, 45, 65, 25);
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
    //        taioBunruiComboBox.setBounds(420, 45, 220, 25);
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
            restorationDateLabel.setBounds(410, 10, 65, 25);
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
            generationDateHHLabel.setBounds(305, 10, 20, 25);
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
            generationDateMMLabel.setBounds(385, 10, 20, 25);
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
            restorationDateHHLabel.setBounds(695, 10, 20, 25);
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
            restorationDateMMLabel.setBounds(770, 10, 20, 25);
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
            generationDateHHSpinner.setBounds(250, 12, 45, 26);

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
            generationDateMMSpinner.setBounds(330, 12, 45, 26);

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
            restorationDateHHSpinner.setBounds(640, 12, 45, 26);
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
            restorationDateMMSpinner.setBounds(725, 12, 45, 26);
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
            generationDateCalendarPanel.setBounds(90, 12, 160, 28);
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
            restorationDateCalendarPanel.setBounds(480, 12, 160, 28);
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
            generationDate2Label.setBounds(100, 38, 65, 20);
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
            restorationDate2Label.setBounds(490, 38, 65, 20);
            restorationDate2Label.setText("YYYY/MM/DD");
        }
        return restorationDate2Label;
    }

    /**
     * <p>[概 要] お客様検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return お客様検索ボタン
     */
    private BaseButton getUserSearchButton() {
        if (userSearchButton == null) {
            userSearchButton = new BaseButton();
            userSearchButton.setBounds(660, 10, 110, 25);
            userSearchButton.setText("お客様検索");
            userSearchButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent newE) {
                    callCustSearch();
                }
            });
        }
        return userSearchButton;
    }

    /**
     * <p>[概 要] 業拡設備検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業拡設備検索ボタン
     */
    private BaseButton getGyokakuSearchButton() {
        if (gyokakuSearchButton == null) {
            gyokakuSearchButton = new BaseButton();
            gyokakuSearchButton.setBounds(660, 15, 110, 25);
            gyokakuSearchButton.setText("業拡設備検索");
            gyokakuSearchButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent newE) {
                    callExbizEquipSrch();
                }
            });
        }
        return gyokakuSearchButton;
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
            clearButton.setBounds(660, 65, 110, 25);
            clearButton.setText("クリア");
            clearButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent newE) {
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
            closeButton.setLocation(710, 545);
            closeButton.addActionListener(new CloseButtonActionAdapter(this));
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
            nextButton.setBounds(515, 545, 110, 25);
            nextButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent newE) {
                    toNextPage();
                }
            });
        }
        return nextButton;
    }

    /**
     * <p>[概 要] 更新ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新ボタン
     */
    private BaseButton getRenewButton() {

        if (renewButton == null) {
            renewButton = new BaseButton();
            renewButton.setText("更新");
            renewButton.setBounds(10, 545, 110, 25);
            renewButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent newE) {
                    // 激甚フラグチェック
                    if (isGekijin(opcKbn)) {
                        return;
                    }
                    entryBtnActionPerformed();
                }
            });
        }
        return renewButton;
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
            mainPanel.add(getUserPanel(), null);
            mainPanel.add(getAreaPanel(), null);
            mainPanel.add(getExbizKeihousbtPanel(), null);
            mainPanel.add(getGenerationDatePanel(), null);
            mainPanel.add(getCloseButton(), null);
            mainPanel.add(getNextButton(), null);
            mainPanel.add(getRenewButton(), null);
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
            //パネルセット
            johosbtPanel = new BasePanel();
            johosbtPanel.setLayout(null);
            BaseTitledBorder tb = new BaseTitledBorder("");
            johosbtPanel.setBorder(tb);
            johosbtPanel.setBounds(10, 15, 810, 80);
            johosbtPanel.add(getTaioNumbLabel(), null);
            johosbtPanel.add(getTaioNumbText(), null);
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
     * <p>[概 要] 情報種別パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報種別パネル
     */
    private BasePanel getUserPanel() {
        if (userPanel == null) {
            // パネルをセット
            userPanel = new BasePanel();
            userPanel.setLayout(null);
            BaseTitledBorder tb = new BaseTitledBorder("");
            userPanel.setBorder(tb);
            userPanel.setBounds(10, 110, 810, 80);

            userPanel.add(getUserKaiLabel(), null);
            userPanel.add(getUserBusyoLabel(), null);
            userPanel.add(getUserKaiText(), null);
            userPanel.add(getUserBusyoText(), null);
            // IV-V1-2-1 削除開始
            //userPanel.add(getUserSearchButton(), null);
            // IV-V1-2-1 削除終了
        }
        return userPanel;
    }
    /**
     * <p>[概 要] エリアパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアパネル
     */
    private BasePanel getAreaPanel() {
        if (areaPanel == null) {
            //パネルをセット
            areaPanel = new BasePanel();
            areaPanel.setLayout(null);
            BaseTitledBorder tb = new BaseTitledBorder("");
            areaPanel.setBorder(tb);
            areaPanel.setBounds(10, 205, 810, 150);

            areaPanel.add(getAreaLabel(), null);
            areaPanel.add(getKenikiLabel(), null);
            areaPanel.add(getScLabel(), null);
            areaPanel.add(getBillLabel(), null);
            areaPanel.add(getFloorLabel(), null);
            areaPanel.add(getSetubiLabel(), null);
            // CWK2-0103 FC 追加開始
            areaPanel.add(getGoukiLabel(), null);
            // CWK2-0103 FC 追加終了

            areaPanel.add(getAreaComboBox(), null);
            areaPanel.add(getKenikiComboBox(), null);
            areaPanel.add(getScComboBox(), null);
            areaPanel.add(getBillText(), null);
            areaPanel.add(getFloorText(), null);

            areaPanel.add(getSetubiText(), null);
            // CWK2-0103 FC 追加開始
            areaPanel.add(getGoukiText(), null);
            // CWK2-0103 FC 追加終了
            // IV-V1-2-1 削除開始           
            //areaPanel.add(getGyokakuSearchButton(), null);
            // IV-V1-2-1 削除終了
            areaPanel.add(getClearButton(), null);
        }
        return areaPanel;
    }

    /**
     * <p>[概 要] 業拡_警報種別パネルを返します。</p>
     * <p>[詳 細] 警報種別コンボボックス、警報内容テキストフィールド、 <br>
     * 対応分類コンボボックスを表示します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業拡_警報種別パネル
     */
    private BasePanel getExbizKeihousbtPanel() {
        if (exbizKeihousbtPanel == null) {
            exbizKeihousbtPanel = new BasePanel();
            BaseTitledBorder tb = new BaseTitledBorder("");
            exbizKeihousbtPanel.setBorder(tb);
            exbizKeihousbtPanel.setLayout(null);
            exbizKeihousbtPanel.setBounds(10, 370, 810, 85);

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
     * <p>[備 考] こ</p>
     * @return 発生日時パネル
     */
    protected BasePanel getGenerationDatePanel() {
        if (generationDatePanel == null) {
            generationDatePanel = new BasePanel();
            BaseTitledBorder tb = new BaseTitledBorder("");
            generationDatePanel.setBorder(tb);
            generationDatePanel.setLayout(null);
            generationDatePanel.setBounds(10, 470, 810, 63);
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
    private void setComboboxList(BaseComboBox comboBox, List dataList,
            String keyView, String keyCode, String selCode, String addCode) {

        //CWK2-0112PT2 追加開始
        // 一旦、ItemListenerを削除する。
        ItemListener[] il = removeItemListener(comboBox);
        //CWK2-0112PT2 追加終了

        // 一旦すべて削除
        comboBox.setEnabled(true);
        comboBox.removeAllItems();

        // 空の要素を追加
        BaseComboBoxItem empty = new BaseComboBoxItem("");
        comboBox.addBaseComboBoxItem(empty);

        int idx = 0;
        //CWK2-0112PT2 削除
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
        //CWK2-0112PT2 追加開始
        // 削除したItemListenerを追加しなおす。
        addItemListener(comboBox, il);
        //CWK2-0112PT2 追加終了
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
    private void setComboboxList(BaseComboBox comboBox, List dataList,
            String keyView, String keyCode, String selCode) {
        setComboboxList(comboBox, dataList, keyView, keyCode, selCode, null);
    }

    /**
     * <p>[概 要] 停電原因を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電原因リスト
     */
    public List  getTeidenGeninList() {
        return teidenGeninList;
    }

    /**
     * <p>[概 要] 画面初期表示データBOを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面初期表示データBO
     */
    public SupportEntryBO  getInitDataBO() {
        return initDataBO;
    }

    /**
     * <p>[概 要] 子画面から遷移パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] お客様検索画面呼び出しに必要です。</p>
     * @param newDelivListCust 結果
     */
    public void custSearchCallBack(List newDelivListCust) {
        this.delivListCust = newDelivListCust;

        // 戻り値が取得できた場合、戻り値を設定します。
        if (delivListCust.size() > 0) {
            CustSearchinfoCP custDataCp = (CustSearchinfoCP) delivListCust.get(0);
            if (MHH.isDebug()) {
                MHH.debug("お客様検索戻りパラメータ:" + custDataCp.toString());
            }
            // 会社名称のセット
            if (custDataCp.getCostomerNm() != null) {
                userKaiText.setText(custDataCp.getCostomerNm().trim());
            } else {
                userKaiText.setText("");
            }
            // 部署名称のセット
            if (custDataCp.getBusyoNm() != null) {
                userBusyoText.setText(custDataCp.getBusyoNm().trim());
            } else {
                userBusyoText.setText("");
            }
        }
    }
    /**
     * <p>[概 要] お客様検索画面を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void callCustSearch() {
        if (custSearchCL != null) {
            if (custSearchCL.isDisplayable()) {
                return;
            }
        }
        // 子画面から遷移パラメータです。
        if (delivListCust == null) {
            delivListCust = new ArrayList();
        }
        CustSearchinfoCP newCp = new CustSearchinfoCP();
        String wkStr = trimAll(userKaiText.getText());
        if (wkStr != null) {
            // お客様会社名称を設定します。
            newCp.setCostomerNm(wkStr);
        }

        wkStr = trimAll(userBusyoText.getText());
        if (wkStr != null) {
            // お客様部署名称を設定します。
            newCp.setBusyoNm(wkStr);
        }
        // お客様検索画面を生成
        custSearchCL = new CustSearchCL(callBackCust, newCp);

        // お客様検索画面を表示
        custSearchCL.setVisible(true);
    }

    /**
     * <p>[概 要] 業拡設備検索画面を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void callExbizEquipSrch() {
        if (exbizEquipSrchCL != null) {
            if (exbizEquipSrchCL.isDisplayable()) {
                return;
            }
        }
        if (delivCp == null) {
            delivCp = new ExbizEquipSrchDelivCP();
        }
        exbizEquipSrchCL = new ExbizEquipSrchCL();
        ExbizEquipSrchTransferCP newCp = new ExbizEquipSrchTransferCP();

        // 支店の東西OPC識別CDを取得します。
        String sitendCdSel = areaComboBox.getSelectedCode();
        String opcCd = "";
        if (sitendCdSel != null && sitendCdSel.length() > 0) {
            opcCd = sitendCdSel.substring(0, 1);
        }

        // 東西OPC判別フラグを設定します。
        if (opcCd.length() > 0) {
            // エリアが選択されている場合
            newCp.setOpcCd(Integer.parseInt(opcCd));
        } else {
            newCp.setOpcCd(opcKbn);
        }
        if (areaComboBox.getItemCount() > 0 && areaComboBox.getSelectedIndex() > 0) {
            // ブロック支店CDを設定します。
            String sitenCd = areaComboBox.getSelectedCode();
            if (sitenCd != null && sitenCd.length() > 0) {
                newCp.setSitenCd(parseInt(sitenCd.substring(1)));
            }
            // ブロック支店名称
            newCp.setSitenNm(areaComboBox.getSelectedItem().toString());
        }
        if (kenikiComboBox.getItemCount() > 0 && kenikiComboBox.getSelectedIndex() > 0) {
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

        String wkStr = trimAll(billText.getText());
        if (wkStr != null) {
            // ビル名称を設定します。
            newCp.setBillNm(wkStr);
        }

        wkStr = trimAll(userKaiText.getText());
        if (wkStr != null) {
            // お客様会社名称を設定します。
            newCp.setSisnkaiNm(wkStr);
        }

        // 顧客IDをセットします。
        if (delivListCust != null && delivListCust.size() > 0) {
            CustSearchinfoCP custDataCp = (CustSearchinfoCP) delivListCust.get(0);
            if (isStrEquals(wkStr, trimAll(custDataCp.getCostomerNm()))) {
                newCp.setKkkId(custDataCp.getKokyakuId());
            }
        }

        // 画面IDをセットします。
        newCp.setGamenId(FUNCTION_ID);

        exbizEquipSrchCL.receiveParentParameter(callBackExbiz, newCp);
        exbizEquipSrchCL.setVisible(true);
    }

    /**
     * <p>[概 要] 子画面から遷移パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 業拡設備検索呼び出しに必要です。</p>
     * @param newDelivCp 結果
     */
    public void exbizEquipSrchCallBack(ExbizEquipSrchDelivCP newDelivCp) {
        this.delivCp = newDelivCp;

        // 戻り値が取得できた場合、戻り値を設定します。
        if (delivCp != null) {
            if (MHH.isDebug()) {
                MHH.debug("業拡設備検索戻りパラメータ:" + delivCp.toString());
            }
            // エリア～サービスセンタをクリアします。
            // データBOを作成
            SupportEntryBO srchBo = new SupportEntryBO();
            srchBo.setSitenCd(delivCp.getSitenCd());
            srchBo.setEigyoCd(delivCp.getEigyoCd());
            srchBo.setScCd(delivCp.getScCd());
            srchBo.setBillId(delivCp.getBillId());
            //CWK2-0060FC 追加
            srchBo.setSotiId(delivCp.getHontaiSotiId());

            // 検索フラグを取得する
            String srchType = getNewSrchType(srchBo);
            // ビル～設備までの名称をセットします。
            if (delivCp.getBillNm() != null) {
                billText.setText(delivCp.getBillNm().trim());
            } else {
                billText.setText(null);
            }
            // フロア名称のセット
            if (delivCp.getBasyo() != null) {
                floorText.setText(delivCp.getBasyo().trim());
            } else {
                floorText.setText(null);
            }
            // 設備名称のセット
            if (delivCp.getSotiNm() != null) {
                setubiText.setText(delivCp.getSotiNm().trim());
            } else {
                setubiText.setText(null);
            }

            // 画面設定情報が変わったかどうかを判断する
            if (srchType.equals("00000000")) {
                return;
            }

            // 東西ＯＰＣ識別ＣＤをセット
            reqBO.setOpcSbtCd(opcKbn);
            // 激甚フラグを設定します。
            reqBO.setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());
            // 検索タイプをセットします。
            reqBO.setSrchType(srchType);
            // 初期処理フラグをセットします
            reqBO.setInitFlg(false);
            //CWK2-0060FC 追加
            reqBO.setEntryData(srchBo);
            // 初期表示処理を非同期で行うスレッド
            endFlg = true;
            SComEventThread thrd = new SComEventThread(this, reqBO);
            thrd.start();
        }
    }

    /**
     * <p>[概 要] StringをInteger.parseIntして返します。</p>
     * <p>[詳 細] parseIntに失敗した場合はNullValueConstants.INT_NULLを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param string int変換したいString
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

            // 警告ログを出力
            //CWK2-0030FC2 修正開始
            //WarningLogHelper warningLogHelper = new WarningLogHelper();
            //warningLogHelper.setExecutorName(FUNCTION_NAME);
            //warningLogHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            //warningLogHelper.setMessageId("LF16001");
            //warningLogHelper.setMessageValues(new String[] {string});
            //warningLogHelper.setException(nfe);
            //warningLogHelper.writeLog();
            //// エラーログを出力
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
     * <p>[概 要] クリアボタン押下時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void doClearBtn() {
        // エリアコンボボックス～サービスセンタコンボボックス
        // コンボボックスの配列を生成する
        BaseComboBox[] cbx = new BaseComboBox[] {areaComboBox,
                kenikiComboBox, scComboBox};
        for (int i = 1; i < cbx.length; i++) {
            cbx[i].removeAllItems();
            cbx[i].setEnabled(false);
        }

        // 業拡データをクリアします。
        delivCp = null;
        // ビル名称をクリアします。
        billText.setText("");
        // フロア名称をクリアします。
        floorText.setText("");
        // 設備名称をクリアします。
        setubiText.setText("");
        // CWK2-0103 FC 追加開始
        goukiText.setText("");
        // CWK2-0103 FC 追加終了

        if (areaComboBox.getSelectedIndex() > 0) {
            areaComboBox.setSelectedIndex(0);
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

            // ダイアログを表示します。
            dialog.showDialog();
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 検索条件ＢＯと画面設定情報比較し、変更したかどうかを判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param srchBo 検索条件BO
     * @return 検索タイプ
     */
    private String getNewSrchType(SupportEntryBO srchBo) {
        //CWK2-0112PT2 追加開始
        // 一旦、ItemListenerを削除する。
        ItemListener[] il1 = removeItemListener(areaComboBox);
        ItemListener[] il2 = removeItemListener(kenikiComboBox);
        ItemListener[] il3 = removeItemListener(scComboBox);
        //CWK2-0112PT2 追加終了
        // 検索フラグ
        String[] srchFlg = {"", "", "", "", "", "", "", ""};
        for (int i = 0; i < srchFlg.length; i++) {
            srchFlg[i] = SupportEntryReqBO.SEARCH_TYPE_OFF;
        }
        int startClear = NullValueConstants.INT_NULL;
        String srchType = "";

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
                startClear = 2;
            } else {
                // サービスセンタが変更された場合
                if (srchBo.getScCd() != getComboSelCode(scComboBox)) {
                    // サービスセンタの選択状態を変更します。
                    chgComboSelectedIndex(scComboBox, intToString(srchBo.getScCd()));
                }
            }
        }
        // コンボボックスをクリアします。
        clearComboBox(srchFlg, startClear);

        // 検索タイプを生成します。
        for (int j = 0; j < srchFlg.length; j++) {
            srchType = srchType + srchFlg[j];
        }
        //CWK2-0112PT2 追加開始
        // 削除したItemListenerを追加しなおす。
        addItemListener(areaComboBox, il1);
        addItemListener(kenikiComboBox, il2);
        addItemListener(scComboBox, il3);
        //CWK2-0112PT2 追加終了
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
                scComboBox};
        // クリア開始フラグ
        for (int i = startClear; i < 3; i++) {
            cbx[i].removeAllItems();
            if (srchFlg[i] == SupportInfoReqBO.SEARCH_TYPE_ON) {
                cbx[i].setEnabled(true);
            } else {
                cbx[i].setEnabled(false);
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
        //CWK2-0112PT2 削除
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
     * <p>[概 要] ItemListenerを削除し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0112 PT2対応により追加。</p>
     * @param box ItemListenerを削除するコンボボックス
     * @return 削除したItemListenerの配列
     */
    private ItemListener[] removeItemListener(BaseComboBox box) {

        ItemListener[] il = box.getItemListeners();
        for (int i = 0; i < il.length; i++) {
            box.removeItemListener(il[i]);
        }
        return il;
    }

    /**
     * <p>[概 要] ItemListenerを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0112 PT2対応により追加。</p>
     * @param box ItemListenerを追加するコンボボックス
     * @param il 追加するItemListenerの配列
     */
    private void addItemListener(BaseComboBox box, ItemListener[] il) {
        for (int i = 0; i < il.length; i++) {
            box.addItemListener(il[i]);
        }
    }

}

/*
 * $Log: ScExbizMonitorOutTarget1CL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
