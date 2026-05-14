package jp.co.ntt_f.ops.client.support.support.supportbasic.scblexbizmonitortarget;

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
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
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
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfolist.SupportInfoListCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosrchlist.SupportInfoSrchListCL;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
//CWK2-0112PT2 削除
//import jp.co.ntt_f.ops.common.constants.GykFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnNmConstants;
import jp.co.ntt_f.ops.common.constants.JohosbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouYusenCdConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryComboBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryResBO;
// IV-V1-2-1 削除行
//import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応情報変更(ＢＬ・業拡[監視対象])1/2です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/2/20 CWK2-0089 SI3 リソース改善 対応。
 *            2006/05/23 CWK2-0060FC 対応。
 *            2006/06/01 CWK2-0147FC 対応。
 *            2006/06/19 CWK2-0076PT2 対応。
 *            2006/06/23 CWK2-0112PT2 対応。
 *            2006/06/28 CWK2-0176PT2 対応。
 *            2006/06/28 CWK2-0019 FC 対応。
 *            2008/01/23 v3_2-35 削除。
 *            2012/08/27 CWII-1533 SIバグ修正。
 *            2016/12/06 故障管理ID：0002506 対応。
 *            2018/06/04 CWIII-0927 修正。
 *            2026/04/15 IV-V1-2-1 対応。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/2/20 千葉 哲也 CWK2-0089 SI3 リソース改善対応
 * @author 2006/05/23 内海 淳 CWK2-0060FC 対応
 * @author 2006/06/01 山中 泉 CWK2-0147FC 対応
 * @author 2006/06/19 内海 淳 CWK2-0076PT2 対応
 * @author 2006/06/23 内海 淳 CWK2-0112PT2 対応
 * @author 2006/06/28 内海 淳 CWK2-0176PT2 対応
 * @author 2006/06/28 相原 淳二 CWK2-0019 FC 対応
 * @author 2008/01/23 阿部 雄太 v3_2-35 削除
 * @author 2012/08/27 林 範そく CWII-1533 SIバグ修正
 * @author 2016/12/06 李 恵真 故障管理ID：0002506 対応
 * @author 2018/06/04 鈴木 蒼也 CWIII-0927 修正
 * @author 2026/04/15 久保田 萌実 IV-V1-2-1 変更
 */
public class ScBlExbizMonitorTarget1CL
            extends AbstractSupportFrame
            implements IMessageReceiver, IParameterReceiver, IMsgDialogCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ScBlExbizMonitorTarget1CL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    // IV-V1-2-1 削除開始
    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    //private static final MessageHandlingHelper MHH = MessageHandlerUtil
    //                .getMessageHandlingHelper(ScBlExbizMonitorTarget1CL.class);
    /**
     * 必須入力チェック です。
     */
    private static final String HISS_ERROR_MESSAGE_ID = "CF16002";
    // IV-V1-2-1 削除終了
    /**
     * 電文ID です。
     */
    private static final String MESSAGE_ID = "BF0507";
    // IV-V1-2-1 削除開始
    ///**
    // * 対応区分設定画面ID です。
    // */
    //private static final String TAIOU_KUBN_ID = "F010600";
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
    // IV-V1-2-1 削除開始
    ///**
    // * SQLエラーメッセージIDです。
    // */
    //private static final String SQL_ERROR = "CZ00101";
    // IV-V1-2-1 削除終了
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
     * 対応情報変更(ＢＬ・業拡[監視対象])1/2の機能 ID です。
     */
    private static final String FUNCTION_ID = "F010607";

    /**
     * 対応情報変更(ＢＬ・業拡[監視対象])1/2の画面名 です。
     */
    private static final String FUNCTION_NAME = "対応情報変更(ＢＬ・業拡[監視対象])1/2";
    // IV-V1-2-1 削除開始
    ///**
    // * ビル検索の子画面から受け取った遷移パラメータです。
    // */
    //private List delivListBil = null;
    // IV-V1-2-1 削除終了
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
     * 警報ID存在する場合、警報データBOの退避です。
     */
    private SupportEntryBO keihouData = null;

    /**
     * 東西端末区分
     */
    private int opcKbn = NullValueConstants.INT_NULL;

    /**
     * 終了フラグです。
     */
    private boolean endFlg = true;

    /**
     * 対応情報登録(ＢＬ[監視対象外])2/2画面です。
     */
    private ScBlExbizMonitorTarget2CL nextPage = null;
    // IV-V1-2-1 削除開始
    ///**
    // * 更新が正常に完了のメッセージＩＤです。
    // */
    //private static final String REGIST_FINISHED_DIALOG = "CZ00015";
    // IV-V1-2-1 削除終了
    /**
     * イベント有効・無効フラグです。
     */
    private boolean invalFlg = true;

    /**
     * 停電原因リストです。
     */
    private List teidenGeninList = null;

    //CWK2-0112PT2 削除開始
    ///**
    // * 資産管理会社リストです。
    // */
    //private List sisankanList = null;
    //CWK2-0112PT2 削除終了

    /**
     * 初期データBOです。
     */
    private SupportEntryBO initDataBO = null;

    /**
     * 入力必須チェックに失敗した場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String INDISP_WARNING_DIALOG = "CZ00001";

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
    private BaseComboBox floorComboBox = null;

    /**
     * 設備・号器ラベルです。
     */
    private BaseLabel setubiLabel = null;

    /**
     * 設備・号器コンボボックスです。
     */
    private BaseComboBox setubiComboBox = null;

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

    //v3_2-35 削除開始
    /**
     * 対応分類ラベルです。
     */
    //private BaseLabel taioBunruiLabel = null;

    /**
     * 対応分類コンボボックスです。
     */
    //private BaseComboBox taioBunruiComboBox = null;
    //v3_2-35 削除終了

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
     * ビル検索ボタンです。
     */
    private BaseButton searchBillButton = null;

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
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ScBlExbizMonitorTarget1CL() {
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
        // 実行時及び本番環境ではコメントアウト(VisualEditor編集用)
        // this.setBounds(0, 0, 835, 540);
        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
        // IV-V1-2-1 変更行
        // this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 835, 595));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 835 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT, 595 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        this.setContentPane(getMainPanel());
        // 画面項目のフォーカスを設定します。
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 情報種別コンボボックスフォーカスのセット
        order.addOrderComponent(getJohosbtComboBox());
        // 情報区分コンボボックスフォーカスのセット
        order.addOrderComponent(getJohokbnComboBox());
        // 対応優先検索コンボボックスフォーカスのセット
        order.addOrderComponent(getTaioPriorityComboBox());
        // エリアコンボボックスフォーカスのセット
        order.addOrderComponent(getAreaComboBox());
        // 県域コンボボックスフォーカスのセット
        order.addOrderComponent(getKenikiComboBox());
        // サービスセンタコンボボックスフォーカスのセット
        order.addOrderComponent(getScComboBox());
        // ビルコンボボックスフォーカスのセット
        order.addOrderComponent(getBillComboBox());
        // ビル検索ボタンフォーカスのセット
        order.addOrderComponent(getSearchBillButton());
        // クリアボタンフォーカスのセット
        order.addOrderComponent(getClearButton());
        // フロアテキストフィールドフォーカスのセット
        order.addOrderComponent(getFloorComboBox());
        // 設備・号器テキストフィールドフォーカスのセット
        order.addOrderComponent(getSetubiComboBox());
        // 資産管理会社コンボボックスフォーカスのセット
        order.addOrderComponent(getSisnkaiComboBox());
        // 資産管理事務所コンボボックスフォーカスのセット
        order.addOrderComponent(getSisnjgshComboBox());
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
        // コンボボックスの不活性
        areaComboBox.setEnabled(false);
        kenikiComboBox.setEnabled(false);
        scComboBox.setEnabled(false);
        billComboBox.setEnabled(false);
        floorComboBox.setEnabled(false);
        setubiComboBox.setEnabled(false);
        sisnkaiComboBox.setEnabled(false);
        sisnjgshComboBox.setEnabled(false);

        // ボタンの不活性
        searchBillButton.setEnabled(false);
        clearButton.setEnabled(false);
        renewButton.setEnabled(false);
        nextButton.setEnabled(false);
        closeButton.setEnabled(false);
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
            if (cp.getOpcSbtCd() != NullValueConstants.INT_NULL) {
                opcKbn = cp.getOpcSbtCd();
            } else {
                opcKbn = Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn());
            }
            // 激甚フラグが「切り替え・引渡し中」の場合、登録画面を閉じる。
            if (isGekijin(opcKbn)) {
                closeActionPerformed();
            }
        }

        // 画面固定項目の生成
        doInitDisplay();

        // サーバから初期情報を取得し、画面に表示します。
        getInitData();

        // ボタン活性を復旧します。
        renewButton.setEnabled(true);
        nextButton.setEnabled(true);
        closeButton.setEnabled(true);
    }

    /**
     * <p>[概 要] 初期データを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void getInitData() {
        // リクエストBOを作成します。
        reqBO = getRequestBO();
        // コンボボックス検索テープをセットする
        reqBO.setSrchType(null);
        // 初期表示フラグをセット
        reqBO.setInitFlg(true);
        // 対応IDをセット
        reqBO.setTaiouId(cp.getTaiouId());
        // 警報IDをセットする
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
        //呼び出し元をセットする。
        requestBO.setCallOrigin(SupportEntryReqBO.CALL_ORIGIN_INDIVIDUAL);
        //対応要求種別CDをセット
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
                + "（" + JohoKbnNmConstants.STR_MONITOR_ON + "）",
                String.valueOf(JohoKbnCdConstants.BL_MONITOR_ON));
        johokbnComboBox.addBaseComboBoxItem(item);
        item = new BaseComboBoxItem(JohoKbnNmConstants.STR_EXBIZ
                + "（" + JohoKbnNmConstants.STR_MONITOR_ON + "）",
                String.valueOf(JohoKbnCdConstants.EXBIZ_MONITOR_ON));
        johokbnComboBox.addBaseComboBoxItem(item);
    }

    //CWK2-0112PT2 削除開始
    ///**
    // * <p>[概 要] 情報区分コンボボックスの表示を変更します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // */
    //private void chgJohokbnComboBox() {
    //    if (sisankanList != null && sisankanList.size() > 0) {
    //        int selSisan = getComboSelCode(sisnkaiComboBox);
    //        for (int i = 0; i < sisankanList.size(); i++) {
    //            Map wkMap = (Map) sisankanList.get(i);
    //            int sisanCd = transObj2Int(wkMap.get(SupportEntryComboBO.SISNKAI_CD));
    //            if (sisanCd == selSisan) {
    //                int gykFlg = transObj2Int(wkMap.get(SupportEntryComboBO.GYK_FLG));
    //                if (gykFlg == GykFlgConstants.FLAG_ON) {
    //                    johokbnComboBox.setSelectedIndex(2);
    //                } else if (gykFlg == GykFlgConstants.FLAG_OFF) {
    //                    johokbnComboBox.setSelectedIndex(1);
    //                }
    //                break;
    //            }
    //        }
    //    }
    //}
    //CWK2-0112PT2 削除終了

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
                // 更新が成功してＯＫが押されたとき処理を終了する。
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
        // サーバから検索結果を返します。
        if (message != null) {
            resBO = (SupportEntryResBO) message;
            String errMsgId = resBO.getDialogMessageId();
            if (resBO.isProcessResultError()) {
                if (resBO.getProcessResult()
                        .equals(ProcessResultConstants.ERROR)) {
                    endFlg = reqBO.getInitFlg();
                    if (SEARCH_RESULT_DELETED.equals(errMsgId)
                            || SEARCH_RESULT_ZERO.equals(errMsgId)
                            || SEARCH_RESULT_NOTEXIST.equals(errMsgId)) {
                        dialogKind = DIALOG_KIND_NODATA;
                    }
                    return;
                }
            }
            // 更新系か、画面表示系か
            if (reqBO.getDesisionType() == AbstractSupportRequestMsgBO.DESISION_TYPE_P_1) {
                // 画面表示します。
                doResultDisplay();
                endFlg = false;
            } else if (reqBO.getDesisionType() == AbstractSupportRequestMsgBO.DESISION_TYPE_P_2) {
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
     * <p>[概 要] 画面表示（検索条件）を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void doResultDisplay() {
        // コンボボックスデータBOを作成します。
        SupportEntryComboBO comboBO = new SupportEntryComboBO();
        if (resBO.getEntryData() != null) {
            comboBO = resBO.getComboData();
        }
        // データBOを取得する
        SupportEntryBO dataBO = new SupportEntryBO();
        if (resBO.getEntryData() != null) {
            dataBO = resBO.getEntryData();
        }

        // 警報ID存在する場合、警報関連情報の退避
        if (dataBO.getKeihoId() != NullValueConstants.LONG_NULL) {
            keihouData = copyBackUpKeihoData(dataBO);
        }

        // イベントが無効にセット
        invalFlg = true;
        String selCode = "";
        boolean oyaFlg = false;

        // エリアコンボボックス
        if (dataBO.getSitenCd() != NullValueConstants.INT_NULL) {
            setDisableCombobox(areaComboBox, dataBO.getSitenNm(),
                    Integer.toString(dataBO.getSitenCd()));
        }

        // 県域コンボボックス
        if (dataBO.getEigyoCd() != NullValueConstants.INT_NULL) {
            setDisableCombobox(kenikiComboBox, dataBO.getEigyoNm(),
                    Integer.toString(dataBO.getEigyoCd()));
        }

        // サービスセンタコンボボックス
        if (dataBO.getScCd() != NullValueConstants.INT_NULL) {
            setDisableCombobox(scComboBox, dataBO.getScNm(),
                    Integer.toString(dataBO.getScCd()));
        }

        // ビルコンボボックス
        if (dataBO.getBillId() != null && dataBO.getBillId().trim().length() > 0) {
            setDisableCombobox(billComboBox, dataBO.getBillTaNm(),
                    dataBO.getBillId());
        }

        // フロアコンボボックス
        if (dataBO.getFloorCd() != NullValueConstants.INT_NULL) {
            setDisableCombobox(floorComboBox, dataBO.getFloorTaNm(),
                    Integer.toString(dataBO.getFloorCd()));
        }

        // 設備・号器コンボボックス
        if (dataBO.getSotiId() != null && dataBO.getSotiId().trim().length() > 0) {
            String sotNm1 = (dataBO.getTaiouSotNm() == null) ? "" : dataBO.getTaiouSotNm();
            String sotNm2 = (dataBO.getSotNm2() == null) ? "" : dataBO.getSotNm2();
            String sotNmGoki = sotNm1 + " " + sotNm2;
            String goki = (dataBO.getGoki() == NullValueConstants.INT_NULL)
                    ? "" : String.valueOf(dataBO.getGoki());
            //CWK2-0076PT2 修正開始
            //sotNmGoki = StringUtil.rightPadding(sotNmGoki, " ", 65 - goki.length()) + goki;
            sotNmGoki = StringUtil.rightPadding(sotNmGoki, " ", 65 - goki.length()) + " " + goki;
            //CWK2-0076PT2 修正終了
            setDisableCombobox(setubiComboBox, sotNmGoki, dataBO.getSotiId());
        }
        oyaFlg = (setubiComboBox.getSelectedIndex() > 0);

        // 資産管理会社コンボボックス
        List wkList = comboBO.getSisanKResultList();
        if (oyaFlg && wkList != null && wkList.size() > 0) {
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

        // 資産管理事務所コンボボックス
        wkList = comboBO.getSisanJResultList();
        oyaFlg = (sisnkaiComboBox.getSelectedIndex() > 0);
        if (oyaFlg && wkList != null && wkList.size() > 0) {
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

        if (reqBO.getInitFlg()) {
            // 初期の場合、データBOを退避します。
            initDataBO = dataBO;

            // 対応番号を存在する場合
            if (dataBO.getTaiouNo() != null) {
                taioNumbText.setText(dataBO.getTaiouNo());
            }
            // 停電原因リストの退避
            teidenGeninList = comboBO.getTeidenResultList();
            //CWK2-0112PT2 削除開始
            //// 資産管理会社リストの退避
            //sisankanList = comboBO.getSisanKResultList();
            //CWK2-0112PT2 削除終了
            // 警報内容存在する場合
            if (dataBO.getKeihouTaNm() != null) {
                keihouNaiyoText.setText(dataBO.getKeihouTaNm());
            }
            // 発生日時、復旧日時
            SimpleDateFormat dataFormat = new SimpleDateFormat("yyyy/MM/dd");
            if (dataBO.getHatuDt() != null) {
                gCalendar.setTime(dataBO.getHatuDt());
                // 発生日時の年、月、日を設定します。
                generationDateCalendarPanel.setDate(dataFormat.format(gCalendar.getTime()));
                // 発生日時の時を設定します。
                generationDateHHSpinner.setValue(new Integer(gCalendar.get(Calendar.HOUR_OF_DAY)));
                // 発生日時の分を設定します。
                generationDateMMSpinner.setValue(new Integer(gCalendar.get(Calendar.MINUTE)));
            }
            if (dataBO.getHukuDt() != null) {
                gCalendar.setTime(dataBO.getHukuDt());
                // 復旧日時の年、月、日を設定します。
                restorationDateCalendarPanel.setDate(dataFormat.format(gCalendar.getTime()));
                // 復旧日時の時を設定します。
                restorationDateHHSpinner.setValue(new Integer(gCalendar.get(Calendar.HOUR_OF_DAY)));
                // 復旧日時の分を設定します。
                restorationDateMMSpinner.setValue(new Integer(gCalendar.get(Calendar.MINUTE)));
            }

            // 情報種別コンボボックス
            wkList = comboBO.getJyohoSbtResultList();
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
                if (dataBO.getJohosbtCd() == JohosbtCdConstants.ALARM) {
                    keihousbtLabel.setFont(FontFactory.getDefaultBoldFont());
                    keihouNaiyoLabel.setFont(FontFactory.getDefaultBoldFont());
                } else {
                    keihousbtLabel.setFont(FontFactory.getDefaultPlainFont());
                    keihouNaiyoLabel.setFont(FontFactory.getDefaultPlainFont());
                }
            }
            // 情報区分コンボボックス
            if (dataBO.getJohokbnCd() != NullValueConstants.INT_NULL) {
                if (dataBO.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_ON) {
                    johokbnComboBox.setSelectedIndex(1);
                } else if (dataBO.getJohokbnCd() == JohoKbnCdConstants.EXBIZ_MONITOR_ON) {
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
                        wkList2,
                        SupportEntryComboBO.TAIOU_YUSEN_NM,
                        SupportEntryComboBO.TAIOU_YUSEN_CD,
                        selCode);
            }
            // v3_2-35 削除開始
            // 対応分類コンボボックス
            //wkList = comboBO.getTaiouBnriResultList();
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
            wkList = comboBO.getKeihouSbtResultList();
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
                nextPage = new ScBlExbizMonitorTarget2CL();
                // 次の画面へ渡すCPを生成します。
                nextPage.receiveParameter(this, dataBO);
                nextPage.setOlderParentFrame(parentFrame);
                nextPage.setVisible(false);
            }
        //CWK2-0112PT2 削除開始
        //} else {
        //    // 情報区分の変更
        //    chgJohokbnComboBox();
        //CWK2-0112PT2 削除終了
        }

        invalFlg = false;
    }

    /**
     * <p>[概 要] コンボボックス選択値が変更された場合、呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void combAreaChangeActionPerformed() {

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

        // 空白を選択した場合、資産管理事業所をクリア
        int selCd = sisnkaiComboBox.getSelectedIndex();
        sisnjgshComboBox.removeAllItems();
        if (selCd <= 0) {
            sisnjgshComboBox.setEnabled(false);
            return;
        }

        // 画面検索条件の取得
        // IV-V1-2-1 削除行
        //String sisanCd = sisnkaiComboBox.getSelectedCode();

        // リクエストＢＯを作成
        reqBO = getRequestBO();
        SupportEntryBO dataBO = new SupportEntryBO();

        // 資産管理会社を選択した場合
        // 検索フラグをタイプ１でセットします。
        dataBO.setSisnkaiSotaCd(getComboSelCode(sisnkaiComboBox));
        srchFlg[7] = SupportEntryReqBO.SEARCH_TYPE_ON;

        // 初期フラグをセットする
        reqBO.setInitFlg(false);
        // メッセージIDをセットする
        reqBO.setMessageId(MESSAGE_ID);
        // 東西OPC区分
        reqBO.setOpcSbtCd(opcKbn);
        // データBOをセット
        reqBO.setEntryData(dataBO);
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
     * <P>[概 要] 資産管理会社のコンボボックス選択値が変更された場合、呼ばれます。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     */
    protected void combSisnkaiChangeActionPerformed() {
        // 画面表示中イベントを無効にする
        if (invalFlg) {
            return;
        }

        // 会社が選択されていない場合
        sisnjgshComboBox.removeAllItems();
        // コンボの使用可否を設定します。
        sisnjgshComboBox.setEnabled(false);
        // コンボボックスが入力されている場合は、事業所をクリアします。
        if (sisnkaiComboBox.getSelectedIndex() <= 0) {
            return;
        } else {
            // リクエストＢＯを作成
            sisnjgshComboBox.setEnabled(true);
            reqBO = getRequestBO();
            SupportEntryBO srchBo = new SupportEntryBO();

            // 画面入力値をリクエストBOへセットします。
            srchBo.setSisnkaiSotaCd(getComboSelCode(sisnkaiComboBox));

            // 初期フラグをセットする
            reqBO.setInitFlg(false);
            // データBOをセット
            reqBO.setEntryData(srchBo);
            // 東西ＯＰＣ識別ＣＤをセット
            int opcSbtCd = opcKbn;
            reqBO.setOpcSbtCd(opcSbtCd);
            // 激甚フラグを設定します。
            reqBO.setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());
            reqBO.setSrchType("00000001");

            // 処理区分をセット
            reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);

            // 初期表示処理を非同期で行うスレッド
            SComEventThread thrd = new SComEventThread(this, reqBO);
            thrd.start();
        }
    }

    //CWK2-0112PT2 削除開始
    ///**
    // * <p>[概 要] 確認ダイアログを出します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param errKind エラーの種類
    // * @param errText エラーメッセージ文
    // */
    //private void showInformMsgDlg(String errKind, String[] errText) {
    //
    //    SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
    //    BaseDialog dialog = BaseDialog.createDialog(this,
    //            this.getTitle(),
    //            sdf.format(new Date()),
    //            DialogConstants.BUTTON_KIND_OK,
    //            DialogConstants.MESSAGE_KIND_INFORMATION,
    //            errKind,
    //            errText);
    //
    //    // ダイアログを表示します。
    //    dialog.showDialog();
    //}
    //CWK2-0112PT2 削除終了

    /**
     * <p>[概 要] 画面入力項目の入力チェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return チェック結果
     */
    private boolean isInputChkOk() {
        // 画面の必須チェック
        // コンボボックスの配列を作成します。
        BaseComboBox[] cbx = new BaseComboBox[] {johosbtComboBox, johokbnComboBox,
                taioPriorityComboBox,  sisnkaiComboBox};
        final String[] itemName = {"情報種別", "情報区分", "対応優先度", "資産管理会社", "発生日時", "復旧日時"};
        // 未入力項目名称
        // チェックフラグです。
        String notIputItem = "";
        for (int i = 0; i < cbx.length; i++) {
            if (cbx[i].getSelectedIndex() <= 0) {
                notIputItem = itemName[i];
                break;
            }
        }
        // 情報種別が警報の場合、警報種別と警報内容の必須チェックをします。
        if (notIputItem.length() == 0 && getComboSelCode(johosbtComboBox) == JohosbtCdConstants.ALARM) {
            // 警報種別の必須チェック
            if (keihousbtComboBox.getSelectedIndex() <= 0) {
                notIputItem = "警報種別";
            } else {
                // 警報内容の必須チェック
                String wkStr = trimAll(keihouNaiyoText.getText());
                if (wkStr == null) {
                    notIputItem = "警報内容";
                }
            }
        }
        // 発生日時の必須チェック
        String startTime = generationDateCalendarPanel.getDate();
        if (startTime == null || StringUtil.rtrim(startTime).length() <= 0) {
            hissuErrorMsgDlg(INDISP_WARNING_DIALOG, new String[] {itemName[4]});
            return false;
        }
        // 未入力項目があれば、エラーメッセージを表示します。
        if (StringUtil.rtrim(notIputItem).length() > 0) {
            hissuErrorMsgDlg(INDISP_WARNING_DIALOG, new String[] {notIputItem});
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
        // 東西OPC区分セット
        initDataBO.setOpcSbtCd(opcKbn);

        // 資産管理会社情報セット
        initDataBO.setSisnkaiSotaCd(getComboSelCode(sisnkaiComboBox));
        initDataBO.setSisnkaiTaNm(getComboSelName(sisnkaiComboBox));

        // 資産管理事業所情報セット
        initDataBO.setSisnjgshCd(getComboSelCode(sisnjgshComboBox));
        initDataBO.setSisnjgshNm(getComboSelName(sisnjgshComboBox));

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
        String wkStr = trimAll(keihouNaiyoText.getText());
        initDataBO.setKeihouTaNm(wkStr);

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
     * <p>[概 要] 子画面から遷移パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ビル検索画面呼び出しに必要です。</p>
     * @param newDelivListBil 結果
     */
    public void bilSrchCallBack(List newDelivListBil) {
    }

    /******************************************画面layout実装********************************************/

    /**
     * <p>[概 要] 次へボタンの押下処理です。</p>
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
            johosbtComboBox.setBounds(80, 45, 95, 25);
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
            johokbnLabel.setBounds(230, 45, 65, 25);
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
            johokbnComboBox.setBounds(300, 45, 135, 25);
            johokbnComboBox.setLimitLen(20, false);
            johosbtComboBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combJohosbtChangeActionPerformed();
                    }
                }
            });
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
            taioPriorityLabel.setBounds(485, 45, 80, 25);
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
            taioPriorityComboBox.setBounds(570, 45, 95, 25);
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
            kenikiLabel.setBounds(215, 10, 50, 25);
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
            scLabel.setBounds(380, 10, 110, 25);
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
            scComboBox.setBounds(480, 10, 150, 25);
            scComboBox.setLimitLen(20, false);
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
     * <p>[概 要] ビルコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルコンボボックス
     */
    private BaseComboBox getBillComboBox() {
        if (billComboBox == null) {
            billComboBox = new BaseComboBox();
            billComboBox.setBounds(110, 45, 184, 25);
            billComboBox.setLimitLen(40, false);
            billComboBox.setEditable(false);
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
    private BaseComboBox getFloorComboBox() {
        if (floorComboBox == null) {
            floorComboBox = new BaseComboBox();
//          CWK2-0147 FC 修正開始
//            floorComboBox.setBounds(110, 80, 275, 25);
//            floorComboBox.setLimitLen(40, false);
            // CWII-1533 SI 修正行
            //floorComboBox.setBounds(110, 80, 72, 25);
            floorComboBox.setBounds(110, 80, 90, 25);
            floorComboBox.setLimitLen(10, false);
            // CWK2-0147 FC 修正終了
            floorComboBox.setEditable(false);
        }
        return floorComboBox;
    }

    /**
     * <p>[概 要] 設備・号器ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器ラベル
     */
    private BaseLabel getSetubiLabel() {
        if (setubiLabel == null) {
            setubiLabel = new BaseLabel();
            setubiLabel.setBounds(10, 115, 80, 25);
            setubiLabel.setText("設備・号器：");
        }
        return setubiLabel;
    }

    /**
     * <p>[概 要] 設備・号器コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器コンボボックス
     */
    private BaseComboBox getSetubiComboBox() {
        if (setubiComboBox == null) {
            setubiComboBox = new BaseComboBox();
            setubiComboBox.setBounds(110, 115, 425, 25);
            setubiComboBox.setLimitLen(85, false);
            setubiComboBox.setEditable(false);
        }
        return setubiComboBox;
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
            sisnkaiLabel.setBounds(10, 150, 100, 25);
            sisnkaiLabel.setText("資産管理会社：");
            sisnkaiLabel.setFont(FontFactory.getDefaultBoldFont());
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
            // CWK2-0147 FC 修正開始
//            sisnkaiComboBox.setBounds(110, 150, 405, 25);
//            sisnkaiComboBox.setLimitLen(60, false);
            // CWII-1533 SI 修正行
            //sisnkaiComboBox.setBounds(110, 150, 252, 25);
            sisnkaiComboBox.setBounds(110, 150, 275, 25);
            sisnkaiComboBox.setLimitLen(40, false);
            // CWK2-0147 FC 修正終了
            sisnkaiComboBox.setEditable(false);
            sisnkaiComboBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combSisnkaiChangeActionPerformed();
                    }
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
            sisnjgshComboBox.setEditable(false);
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
     * <p>[備 考]  v3_2-35 削除</p>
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
            generationDateHHSpinner.setBounds(240, 12, 45, 28);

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
            generationDateMMSpinner.setBounds(320, 12, 45, 28);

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
            restorationDateHHSpinner.setBounds(630, 12, 45, 28);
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
            restorationDateMMSpinner.setBounds(715, 12, 45, 28);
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
            generationDateCalendarPanel.setBounds(80, 12, 160, 30);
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
            restorationDateCalendarPanel.setBounds(470, 12, 160, 30);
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
            generationDate2Label.setBounds(90, 40, 65, 20);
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
            restorationDate2Label.setBounds(480, 40, 65, 20);
            restorationDate2Label.setText("YYYY/MM/DD");
        }
        return restorationDate2Label;
    }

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
            taioNumbText.setBounds(80, 10, 80, 25);
            taioNumbText.setEditable(false);
            taioNumbText.setLimitLen(11, false);
            taioNumbText.setFocusable(false);
        }
        return taioNumbText;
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
            closeButton.setLocation(710, 525);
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
            nextButton.setBounds(515, 525, 110, 25);
            nextButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent newE) {
                    // 次の画面へ遷移します。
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
            renewButton.setBounds(10, 525, 110, 25);
            renewButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 激甚フラグチェック
                    if (isGekijin(opcKbn)) {
                        return;
                    }
                    // 画面遷移処理
                    entryBtnActionPerformed(e);
                }
            });
        }
        return renewButton;
    }

    /**
     * <p>[概 要] 変更ボタン押下時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void entryBtnActionPerformed(ActionEvent e) {
        // 入力チェックを行います。
        if (!isInputChkOk()) {
            return;
        }
        // リクエストBO
        reqBO = new SupportEntryReqBO();
        // 入力情報をセットします。
        setInputInfoToDataBO();
        // 警報IDのクリア
        clearKeihouId(initDataBO);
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
        reqBO.setOpcSbtCd(opcKbn);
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
            johosbtPanel.add(getJohosbtLabel(), null);
            johosbtPanel.add(getJohosbtComboBox(), null);
            johosbtPanel.add(getJohokbnLabel(), null);
            johosbtPanel.add(getJohokbnComboBox(), null);
            johosbtPanel.add(getTaioPriorityLabel(), null);
            johosbtPanel.add(getTaioPriorityComboBox(), null);
            johosbtPanel.add(getTaioNumbLabel(), null);
            johosbtPanel.add(getTaioNumbText(), null);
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
            //パネルをセット
            areaPanel = new BasePanel();
            areaPanel.setLayout(null);
            BaseTitledBorder tb = new BaseTitledBorder("");
            areaPanel.setBorder(tb);
            areaPanel.setBounds(10, 110, 810, 223);

            areaPanel.add(getAreaLabel(), null);
            areaPanel.add(getKenikiLabel(), null);
            areaPanel.add(getScLabel(), null);
            areaPanel.add(getBillLabel(), null);
            areaPanel.add(getFloorLabel(), null);
            areaPanel.add(getSisnkaiLabel(), null);
            areaPanel.add(getSisnjgshLabel(), null);
            areaPanel.add(getSetubiLabel(), null);

            areaPanel.add(getAreaComboBox(), null);
            areaPanel.add(getKenikiComboBox(), null);
            areaPanel.add(getScComboBox(), null);
            areaPanel.add(getBillComboBox(), null);
            areaPanel.add(getFloorComboBox(), null);
            areaPanel.add(getSisnkaiComboBox(), null);
            areaPanel.add(getSisnjgshComboBox(), null);

            areaPanel.add(getSetubiComboBox(), null);
            areaPanel.add(getSearchBillButton(), null);
            areaPanel.add(getClearButton(), null);
        }
        return areaPanel;
    }

    /**
     * <p>[概 要] 業拡_警報種別パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業拡_警報種別パネル
     */
    private BasePanel getExbizKeihousbtPanel() {
        if (exbizKeihousbtPanel == null) {
            exbizKeihousbtPanel = new BasePanel();
            BaseTitledBorder tb = new BaseTitledBorder("");
            exbizKeihousbtPanel.setBorder(tb);
            exbizKeihousbtPanel.setLayout(null);
            exbizKeihousbtPanel.setBounds(10, 350, 810, 85);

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
     * <p>[備 考] 特にありません。</p>
     * @return 発生日時パネル
     */
    protected BasePanel getGenerationDatePanel() {
        if (generationDatePanel == null) {
            generationDatePanel = new BasePanel();
            BaseTitledBorder tb = new BaseTitledBorder("");
            generationDatePanel.setBorder(tb);
            generationDatePanel.setLayout(null);
            generationDatePanel.setBounds(10, 450, 810, 65);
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
     */
    private void setComboboxList(BaseComboBox comboBox,
            List dataList,
            String keyView,
            String keyCode,
            String selCode) {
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
     * @param view 表示内容キー
     * @param code コードキー
     */
    private void setDisableCombobox(BaseComboBox comboBox,
            String view, String code) {
        // 一旦すべて削除
        comboBox.setEnabled(false);
        comboBox.removeAllItems();

        // 空の要素を追加
        BaseComboBoxItem item = new BaseComboBoxItem("");
        comboBox.addBaseComboBoxItem(item);
        // 名称、コードをセットします。
        item = new BaseComboBoxItem(view, code);
        comboBox.addBaseComboBoxItem(item);
        comboBox.setSelectedIndex(1);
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
     * <p>[概 要] 情報種別コンボボックス選択値が変更された場合、呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void combJohosbtChangeActionPerformed() {
        // 画面表示中イベントを無効にする
        if (invalFlg) {
            return;
        }
        // 警報を選択した場合
        if (getComboSelCode(johosbtComboBox) == JohosbtCdConstants.ALARM) {
            keihousbtLabel.setFont(FontFactory.getDefaultBoldFont());
            keihouNaiyoLabel.setFont(FontFactory.getDefaultBoldFont());
        } else {
            keihousbtLabel.setFont(FontFactory.getDefaultPlainFont());
            keihouNaiyoLabel.setFont(FontFactory.getDefaultPlainFont());
        }
    }

    /**
     * <p>[概 要] StringをInteger.parseIntして返します。</p>
     * <p>[詳 細] parseIntに失敗した場合はNullValueConstants.INT_NULLを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] リソース改善対応により削除。</p>
     * @param string int変換したいString
     * @return n int値
     */
//    private int parseInt(String string) {
//        int n = NullValueConstants.INT_NULL;
//        try {
//            n = Integer.parseInt(string);
//        } catch (NumberFormatException nfe) {
//        }
//        return n;
//    }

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

    //CWK2-0112PT2 削除開始
    ///**
    // * <p>[概 要] Objectからintへ変換する関数です。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param obj 編集元データ
    // * @return 編集済みデータ
    // */
    //private int transObj2Int(Object obj) {
    //    int rtnInt = NullValueConstants.INT_NULL;
    //    if (obj != null) {
    //        rtnInt = Integer.parseInt(obj.toString());
    //    }
    //    return rtnInt;
    //}
    //CWK2-0112PT2 削除終了

    /**
     * <p>[概 要] 警報情報の退避を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBO 警報情報
     * @return 警報情報退避
     */
    private SupportEntryBO copyBackUpKeihoData(SupportEntryBO dataBO) {
        SupportEntryBO rtnDataBO = new SupportEntryBO();
        rtnDataBO.setSisnkaiSotaCd(dataBO.getSisnkaiSotaCd());
        rtnDataBO.setSisnjgshCd(dataBO.getSisnjgshCd());
        rtnDataBO.setKeihousbtCd(dataBO.getKeihousbtCd());
        rtnDataBO.setKeihouTaNm(dataBO.getKeihouTaNm());
        rtnDataBO.setTaioubunruiCd(dataBO.getTaioubunruiCd());
        Timestamp hatuDt = dataBO.getHatuDt();
        if (hatuDt != null) {
            gCalendar.setTime(hatuDt);
            gCalendar.set(Calendar.SECOND, 0);
            gCalendar.set(Calendar.MILLISECOND, 0);
            hatuDt = new Timestamp(gCalendar.getTimeInMillis());
        }
        rtnDataBO.setHatuDt(hatuDt);
        //CWK2-0176PT2 追加開始
        Timestamp hukuDt = dataBO.getHukuDt();
        if (hukuDt != null) {
            gCalendar.setTime(hukuDt);
            // CWIII-0927 修正行
            //gCalendar.set(Calendar.SECOND, 0);
            gCalendar.set(Calendar.SECOND, 59);
            gCalendar.set(Calendar.MILLISECOND, 0);
            hukuDt = new Timestamp(gCalendar.getTimeInMillis());
        }
        rtnDataBO.setHukuDt(hukuDt);
        //CWK2-0176PT2 追加終了
        return rtnDataBO;
    }

    /**
     * <p>[概 要] エリア～復旧日時までの設定が変更された場合警報IDをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param inputDataBO 入力後のデータBO
     */
    protected void clearKeihouId(SupportEntryBO inputDataBO) {
        // 警報IDの設定
        if (keihouData != null) {
            if (inputDataBO.getSisnkaiSotaCd() != keihouData.getSisnkaiSotaCd()
                    || inputDataBO.getSisnjgshCd() != keihouData.getSisnjgshCd()
                    || inputDataBO.getKeihousbtCd() != keihouData.getKeihousbtCd()
                    || !isStrEquals(trimAll(inputDataBO.getKeihouTaNm()), trimAll(keihouData.getKeihouTaNm()))
                    || inputDataBO.getTaioubunruiCd() != keihouData.getTaioubunruiCd()
                    || (inputDataBO.getHatuDt() == null && keihouData.getHatuDt() != null)
                    || (inputDataBO.getHatuDt() != null && keihouData.getHatuDt() == null)
                    //CWK2-0176PT2 修正開始
                    //|| inputDataBO.getHatuDt().compareTo(keihouData.getHatuDt()) != 0) {
                    || inputDataBO.getHatuDt().compareTo(keihouData.getHatuDt()) != 0
                    || (inputDataBO.getHukuDt() == null && keihouData.getHukuDt() != null)
                    || (inputDataBO.getHukuDt() != null && keihouData.getHukuDt() == null)
                    || (inputDataBO.getHukuDt() != null
                        && keihouData.getHukuDt() != null
                        && inputDataBO.getHukuDt().compareTo(keihouData.getHukuDt()) != 0)) {
                    //CWK2-0176PT2 修正終了
                // 警報ＩＤクリア
                inputDataBO.setKeihoId(NullValueConstants.LONG_NULL);
                // 警報識別ＣＤクリア
                initDataBO.setKeihoSibtCd(NullValueConstants.INT_NULL);
                // 警報識別詳細ＣＤクリア
                initDataBO.setKeihoSistCd(NullValueConstants.INT_NULL);
                // 警報内容ＣＤをクリア
                initDataBO.setKeihouCd(NullValueConstants.INT_NULL);
                keihouData = null;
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

            // ダイアログを表示します。
            dialog.showDialog();
            return true;
        }
        return false;
    }
}

/*
 * $Log: ScBlExbizMonitorTarget1CL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
