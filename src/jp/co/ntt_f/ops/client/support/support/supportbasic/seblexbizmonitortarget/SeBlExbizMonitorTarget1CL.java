package jp.co.ntt_f.ops.client.support.support.supportbasic.seblexbizmonitortarget;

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
// IV-V1-2-1 修正行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCalendarPanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCalendarPanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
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
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.SComMonitoringAreaParamSetter;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp.IAlarmHistorySelCallBack;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCL;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilDataCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCL;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.IBilSrchCallBack;
import jp.co.ntt_f.ops.client.support.support.makeropen.makeropensetuplist.IMakerOpenSetupListCallBack;
import jp.co.ntt_f.ops.client.support.support.makeropen.makeropensetuplist.MakerOpenSetupListCL;
import jp.co.ntt_f.ops.client.support.support.makeropen.makeropensetuplist.MakerOpenSetupListCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportBasicMakerRelatedCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportBasicTroubleRelatedCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportEntryCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfoentrydivsel.SupportInfoEntryDivSelCL;
import jp.co.ntt_f.ops.client.support.support.troublecard.troublecardlist.ITroubleCardListCallBack;
import jp.co.ntt_f.ops.client.support.support.troublecard.troublecardlist.TroubleCardListCL;
import jp.co.ntt_f.ops.client.support.support.troublecard.troublecardlist.TroubleCardListCP;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
//CWK2-0112PT2 削除
//import jp.co.ntt_f.ops.common.constants.GykFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnNmConstants;
import jp.co.ntt_f.ops.common.constants.JohosbtCdConstants;
//CWK2-0060FC 削除
//import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouYusenCdConstants;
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
 * <p>[概 要] 対応情報登録(ＢＬ・業拡[監視対象])1/2です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/2/8 CWK2-0052PT 対応。
 *            2006/2/20 CWK2-0089 SI3 リソース改善 対応。
 *            2006/5/9 CWK2-0181 SI4 対応。
 *            2006/05/23 CWK2-0060FC 対応。
 *            2006/06/01 CWK2-0147FC 対応。
 *            2006/06/05 CWK2-0076 PT2 対応。
 *            2006/06/23 CWK2-0112PT2 対応。
 *            2006/06/28 CWK2-0176PT2 対応。
 *            2006/08/02 CWK2-0028MA 対応。
 *            2006/08/21 CWK2-0030FC2 対応。
 *            2007/01/24 v2_2-49 変更。
 *            2008/01/23 v3_2-35 削除。
 *            2009/09/01 v4-3-3 削除。
 *            2012/04/02 II-V1-4 変更。
 *            2012/08/08 CWII-1528SI バグ修正。
 *            2012/08/27 CWII-1533 SIバグ修正。
 *            2026/03/06 IV-V1-2-1 削除。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/2/8 千葉 哲也 CWK2-0052PT、CWK2-0574SI2 バグ修正
 * @author 2006/2/20 千葉 哲也 CWK2-0089 SI3 リソース改善対応
 * @author 2006/5/9 山中 泉   CWK2-0181 SI4 対応
 * @author 2006/05/23 内海 淳 CWK2-0060FC 対応
 * @author 2006/06/01 山中 泉 CWK2-0147FC 対応
 * @author 2006/06/05 相原 淳二 CWK2-0076 PT2 バグ修正
 * @author 2006/06/23 内海 淳 CWK2-0112PT2 対応
 * @author 2006/06/28 内海 淳 CWK2-0176PT2 対応
 * @author 2006/08/02 内海 淳 CWK2-0028MA 対応
 * @author 2006/08/21 内海 淳 CWK2-0030FC2 対応
 * @author 2007/01/24 田中 正晃 v2_2-49 変更
 * @author 2008/01/23 阿部 雄太 v3_2-35 削除
 * @author 2009/09/01 阿部 雄太 v4-3-3 削除
 * @author 2012/04/02 水野 陽一 II-V1-4 変更
 * @author 2012/08/09 水野 陽一 CWII-1528SI バグ改修
 * @author 2012/08/27 林 範そく CWII-1533 SIバグ修正
 * @author 2026/03/06 西川 徹   IV-V1-2-1 削除
 */
public class SeBlExbizMonitorTarget1CL extends AbstractSupportFrame
        implements IMessageReceiver, IBilSrchCallBack, IParameterReceiver,
        IAlarmHistorySelCallBack, IMakerOpenSetupListCallBack, ITroubleCardListCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SeBlExbizMonitorTarget1CL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SeBlExbizMonitorTarget1CL.class);

    /**
     * コンボ情報取得時電文ID です。
     */
    private static final String MESSAGE_ID = "BF0501";
    // IV-V1-2-1 削除開始
    ///**
    // * 対応区分設定画面ID です。
    // */
    //private static final String TAIOU_KUBN_ID = "F010600";
    // IV-V1-2-1 削除終了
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
    // * システムエラーメッセージIDです。
    // */
    //private static final String SIS_ERROR = "CZ00102";
    // IV-V1-2-1 削除開始
    /**
     * メーカ公開情報、FDC情報をクリアする場合のメッセージIDです。
     */
    private static final String CLEAR_FDC_MAKER_MSGID = "CF16008";

    /**
     * 対応情報登録(ＢＬ・業拡[監視対象])1/2の機能 ID です。
     */
    private static final String FUNCTION_ID = "F010601";

    //CWK2-0060FC 削除開始
    ///**
    // * 発生警報データがゼロ件だった場合のメッセージIDです。
    // */
    //private static final String SEARCH_RESULT_NO_KEIHOU = "CF16012";
    //CWK2-0060FC 削除終了

    /**
     * 設定情報がクリアされた時の警告メッセージＩＤです。
     */
    private static final String AREA_SELECT_ERROR = "CF16008";

    // CWK2-0076 PT2 追加開始
    /**
     * 複数画面が起動された時の警告メッセージＩＤです。
     */
    private static final String DIFFERENT_ERROR = "CF16017";

    /**
     * このクラスの唯一のインスタンスを格納する変数です。
     */
    private static SeBlExbizMonitorTarget1CL thisInstance = null;

    // CWK2-0076 PT2 追加終了
    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "対応情報登録(ＢＬ・業拡[監視対象])1/2 ";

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

    // v4-3-3 削除開始
    /**
     * FDCボタンです。
     */
    //private BaseButton fdcButton = null;
    // v4-3-3 削除終了

    // IV-V1-2-1 削除開始
    /**
     * メーカ公開ボタンです。
     */
    // private BaseButton makerKoukaiButton = null;
    // IV-V1-2-1 削除終了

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

    /**
     * 警報履歴検索ボタンです。
     */
    private BaseButton searchKeihoRButton = null;

    /**
     * 警報履歴検索有効化チェックボックスです。
     */
    private BaseCheckBox searchKeihoREffectiveCheckBox = null;

    /**
     * 対応情報登録(ＢＬ[監視対象外])2/2画面です。
     */
    private SeBlExbizMonitorTarget2CL nextPage = null;

    /**
     * 停電原因リストです。
     */
    private List teidenGeninList = null;

    // v3_2-35 削除開始
    /**
     * 対応分類リストです。
     */
    //private List taiouBunruiList = null;
    // v3_2-35 削除終了

    /**
     * 警報種別リストです。
     */
    private List keihouSbtList = null;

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
     * 警報IDで検索したデータBOのです。
     */
    private SupportEntryBO keihouData = null;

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
     * 警報履歴検索の子画面から遷移パラメータを受けるためのインターフェースです。
     */
    final IAlarmHistorySelCallBack callBackAlarm = this;

    /**
     * 故障カードの子画面から受け取った遷移パラメータです。
     */
    private SupportBasicTroubleRelatedCP troubleCardCallBackCp = null;

    /**
     * メーカ公開の子画面から受け取った遷移パラメータです。
     */
    private SupportBasicMakerRelatedCP makerCallBackCp = null;

    /**
     * 終了フラグです。
     */
    private boolean endFlg = true;

    /**
     * 故障カード画面です。
     */
    TroubleCardListCL troubleCardListCL = null;

    /**
     * メーカ公開画面です。
     */
    MakerOpenSetupListCL makerOpenSetupListCL = null;

    //CWK2-0112PT2 削除開始
    ///**
    // * 資産管理会社の内容を保持します。
    // */
    //private List sisnKaiItems = new ArrayList();
    //CWK2-0112PT2 削除終了

    /**
     * 故障カード遷移パラメータです。
     */
    private TroubleCardListCP fdcCp = null;

    /**
     * 故障カード遷移パラメータ（ワーク）です。
     */
    private TroubleCardListCP fdcCpWork = null;

    /**
     * メーカ公開遷移パラメータです。
     */
    private MakerOpenSetupListCP makerCp = null;

    /**
     * メーカ公開遷移パラメータ（ワーク）です。
     */
    private MakerOpenSetupListCP makerCpWork = null;

    /**
     * ダイアログの処理種別コードです。
     */
    private int dialogKind = 0;

    /**
     * ダイアログの処理種別コード（ＦＤＣ、メーカ公開確認）です。
     */
    private static final int DIALOG_KIND_FDC_MAKER = 1;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SeBlExbizMonitorTarget1CL() {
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
        floorComboBox.setEnabled(false);
        setubiComboBox.setEnabled(false);
        sisnkaiComboBox.setEnabled(false);
        sisnjgshComboBox.setEnabled(false);
        // ボタンの非活性
        searchBillButton.setEnabled(false);
        clearButton.setEnabled(false);
        nextButton.setEnabled(false);
        // 戻るボタンが不活性にします。
        contrlItemsEnabled(backButton, false);
        // 警報履歴検索有効化チェックボックス不活性にします。
        searchKeihoREffectiveCheckBox.setEnabled(false);
        searchKeihoREffectiveCheckBox.setSelected(false);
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
            setJohokbnComboBox();

            // サーバから初期情報を取得し、画面に表示します。
            getInitData();

            // ボタンを解除します
            searchBillButton.setEnabled(true);
            clearButton.setEnabled(true);
            nextButton.setEnabled(true);
            // 戻るボタンが活性にします。
            if (cp.getDivSel() != null) {
                contrlItemsEnabled(backButton, true);
            } else {
                backButton.setVisible(false);
            }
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

        // 設備情報ある場合、データBOをセットします。
        if (cp.getEntryData() != null) {
            reqBO.setEntryData(cp.getEntryData());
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
     * <p>[概 要] 情報区分コンボボックスの表示を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setJohokbnComboBox() {
        // 情報区分コンボボックス
        BaseComboBoxItem item = new BaseComboBoxItem("");
        johokbnComboBox.addBaseComboBoxItem(item);

        item = new BaseComboBoxItem(JohoKbnNmConstants.STR_BL
                + "（" + JohoKbnNmConstants.STR_MONITOR_ON + "）",
                String.valueOf(JohoKbnCdConstants.BL_MONITOR_ON));
        johokbnComboBox.addBaseComboBoxItem(item);

        item = new BaseComboBoxItem(JohoKbnNmConstants.STR_EXBIZ
                + "（" + JohoKbnNmConstants.STR_MONITOR_ON + "）",
                String.valueOf(JohoKbnCdConstants.EXBIZ_MONITOR_ON));
        johokbnComboBox.addBaseComboBoxItem(item);

        // 情報区分選択画面から遷移した場合
        if (cp.getDivSel() != null) {
            int selDiv = Integer.parseInt(cp.getDivSel());
            if (selDiv == SupportInfoEntryDivSelCL.JYOUHOU_BL_SETUBI_TAISYO
                    || selDiv == SupportInfoEntryDivSelCL.JYOUHOU_BL_TEIDEN_TAISYO) {
                johokbnComboBox.setSelectedIndex(1);
            } else {
                johokbnComboBox.setSelectedIndex(2);
            }
        }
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
     * <p>[概 要] 対応優先度をセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setTaioPriorityComboBox() {
        // 対応優先CDで一般（初期値）を表します
        int usendo = TaiouYusenCdConstants.GENERAL;

        //CWK2-0060FC 修正開始
        //if (resBO.getEntryData().getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
        if (resBO.getEntryData().getKeihousbtCd() == KeihouSbtCdConstants.US
        //CWK2-0060FC 修正終了
                && (resBO.getEntryData().getKeihoSistCd() == KeihoSistCdConstants.MAINTENANCE_MAX
                    || resBO.getEntryData().getKeihoSistCd() == KeihoSistCdConstants.MAINTENANCE_MIN)) {
            // 保全（保全ＵＳしきい値警報の時）を表します。
            usendo = TaiouYusenCdConstants.PRESERVATION;
        } else if (resBO.getEntryData().getKeihousbtCd() == KeihouSbtCdConstants.SMJ
                || resBO.getEntryData().getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
            // 重要（停電警報、ＳＭＪ）を表します。
            usendo = TaiouYusenCdConstants.IMPORTANT;
        }

        int count = taioPriorityComboBox.getItemCount();
        if (count > 1) {
            for (int i = 1; i < count; i++) {
                taioPriorityComboBox.setSelectedIndex(i);
                if (!taioPriorityComboBox.getSelectedCode().equals(String.valueOf(usendo))) {
                    taioPriorityComboBox.setSelectedIndex(0);
                } else {
                    break;
                }
            }
        }
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        if (dialogKind == DIALOG_KIND_FDC_MAKER) {
            combAreaChangeReSearch();
        } else {
            if (answer == DialogConstants.OK_OPTION && endFlg) {
                // ＯＫが押されたとき処理を終了する。
                closeActionPerformed();
            }
        }
        dialogKind = 0;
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
            // CWK2-0076 PT2 追加開始
            // 対応情報登録(ＢＬ・業拡[監視対象])2/2画面のインスタンスを開放
            SeBlExbizMonitorTarget2CL.disposeInstance();
            // CWK2-0076 PT2 追加終了
        }
        dispose();
        // CWK2-0076 PT2 追加開始
        // 対応情報登録(ＢＬ・業拡[監視対象])1/2画面のインスタンスを開放
        SeBlExbizMonitorTarget1CL.disposeInstance();
        // CWK2-0076 PT2 追加終了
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
                    // IV-V1-2-1 削除行
                    //String msgId = resBO.getDialogMessageId();
                    return;
                }
            }

            // 画面表示します
            if (reqBO.getDesisionType() == AbstractSupportRequestMsgBO.DESISION_TYPE_P_1) {
                // 画面表示します。
                doResultDisplay();
                endFlg = false;
                // FDC、メーカ公開クリア
                checkFdcMakerCleared(0);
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
        // 警報検索の場合、画面情報をクリアします。
        if (!reqBO.getInitFlg() && reqBO.getKeihoId() != NullValueConstants.LONG_NULL) {
            clearSelectedData();
        }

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

        oyaFlg = (scComboBox.getSelectedIndex() > 0);
        // ビルコンボボックス
        wkList = combBO.getBillCntResultList();
        if (oyaFlg && wkList != null && wkList.size() > 0) {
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
        oyaFlg = (billComboBox.getSelectedIndex() > 0);
        // フロアコンボボックス
        wkList = combBO.getFloorCntResultList();
        if (oyaFlg && wkList != null && wkList.size() > 0) {
            selCode = "";
            if (dataBO.getFloorCd() != NullValueConstants.INT_NULL) {
                selCode = String.valueOf(dataBO.getFloorCd());
            }
            setComboboxList(floorComboBox,
                    wkList,
                    SupportEntryComboBO.FLOOR_NM,
                    SupportEntryComboBO.FLOOR_CD,
                    selCode);
        }
        oyaFlg = (floorComboBox.getSelectedIndex() > 0);
        // 設備コンボボックス
        wkList = combBO.getSetubiGoukiCntResultList();
        if (oyaFlg && wkList != null && wkList.size() > 0) {
            selCode = "";
            if (dataBO.getSotiId() != null) {
                selCode = dataBO.getSotiId();
            }
            setComboboxList(setubiComboBox,
                    wkList,
                    SupportEntryComboBO.SOT_NM1,
                    SupportEntryComboBO.SOTI_ID,
                    selCode, null, 1);
        }
        oyaFlg = (setubiComboBox.getSelectedIndex() > 0);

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
        } else {
            if (dataBO.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
                selCode = Integer.toString(dataBO.getSisnkaiSotaCd());
                chgComboSelectedIndex(sisnkaiComboBox, selCode);
            }
        }

        // 資産事務所コンボボックス
        oyaFlg = (sisnkaiComboBox.getSelectedIndex() > 0);
        wkList = combBO.getSisanJResultList();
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

        // 初期表示の場合、下記の項目を作成します。
        if (reqBO.getInitFlg()) {
            // 初期の場合、データBOを退避します。
            initDataBO = dataBO;

            // 停電原因リストの退避
            teidenGeninList = combBO.getTeidenResultList();
            // v3_2-35 削除開始
            // 対応分類リストの退避
            //taiouBunruiList = combBO.getTaiouBnriResultList();
            // v3_2-35 削除終了
            // 警報種別リストの退避
            keihouSbtList = combBO.getKeihouSbtResultList();
            //CWK2-0112PT2 削除開始
            //// 資産管理会社リストの退避
            //sisankanList = combBO.getSisanKResultList();
            //CWK2-0112PT2 削除終了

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

            // 情報種別コンボボックス
            wkList = combBO.getJyohoSbtResultList();
            if (wkList != null && wkList.size() > 0) {
                selCode = "";
                // 監視画面から遷移きた場合
                if (reqBO.getKeihoId() != NullValueConstants.LONG_NULL) {
                    selCode = Integer.toString(JohosbtCdConstants.ALARM);
                } else {
                    if (dataBO.getJohosbtCd() != NullValueConstants.INT_NULL) {
                        selCode = Integer.toString(dataBO.getJohosbtCd());
                    }
                }
                // 情報種別コンボボックスを作成します。
                setComboboxList(johosbtComboBox,
                        wkList,
                        SupportEntryComboBO.JOHOSBT_NM,
                        SupportEntryComboBO.JOHOSBT_CD,
                        selCode);
            }

            // ２ページ目を初期化します。
            if (nextPage == null) {
                nextPage = new SeBlExbizMonitorTarget2CL();
                // 次の画面へ渡すBOを生成します。
                nextPage.receiveParameter(this, dataBO);
                nextPage.setVisible(false);
            }
        }
        // 初期表示または警報検索の場合、下記の項目を作成します。
        if (reqBO.getInitFlg() || reqBO.getKeihoId() != NullValueConstants.LONG_NULL) {
            // 警報内容存在する場合
            if (dataBO.getKeihouTaNm() != null) {
                keihouNaiyoText.setText(dataBO.getKeihouTaNm());
            }
            // 発生日時
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
            Timestamp hatuDt = dataBO.getHatuDt();
            if (hatuDt == null) {
                hatuDt = new Timestamp((new Date()).getTime());
            }
            gCalendar.setTime(hatuDt);
            // 発生日時（年月日）
            generationDateCalendarPanel.setDate(dateFormat.format(gCalendar.getTime()));
            // 発生日時（時）
            generationDateHHSpinner.setValue(new Integer(gCalendar.get(Calendar.HOUR_OF_DAY)));
            // 発生日時（分）
            generationDateMMSpinner.setValue(new Integer(gCalendar.get(Calendar.MINUTE)));

            // 復旧日時
            if (dataBO.getHukuDt() != null) {
                gCalendar.setTime(dataBO.getHukuDt());
                // 復旧日時（時）
                restorationDateHHSpinner.setValue(new Integer(gCalendar.get(Calendar.HOUR_OF_DAY)));
                // 復旧日時（分）
                restorationDateMMSpinner.setValue(new Integer(gCalendar.get(Calendar.MINUTE)));
                // 復旧日時（年月日）
                restorationDateCalendarPanel.setDate(dateFormat.format(gCalendar.getTime()));
            } else {
                // 復旧日時の年、月、日を設定します。
                restorationDateCalendarPanel.setDate(null);
                // 復旧日時の時を設定します。
                restorationDateHHSpinner.setValue(new Integer("00"));
                // 復旧日時の分を設定します。
                restorationDateMMSpinner.setValue(new Integer("00"));
            }

            // 警報種別コンボボックス
            wkList = keihouSbtList;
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

            // v3_2-35 削除開始
            // 対応分類コンボボックス
            //wkList = taiouBunruiList;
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

            //CWK2-0176PT2 追加開始
            if (dataBO.getJohokbnCd() != NullValueConstants.INT_NULL) {
                if (dataBO.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_ON) {
                    johokbnComboBox.setSelectedIndex(1);
                } else if (dataBO.getJohokbnCd() == JohoKbnCdConstants.EXBIZ_MONITOR_ON) {
                    johokbnComboBox.setSelectedIndex(2);
                }
            }
            //CWK2-0176PT2 追加終了
        }

        //CWK2-0112PT2 削除開始
        //// 情報区分コンボボックスの設定
        //chgJohokbnComboBox();
        //CWK2-0112PT2 削除終了

        // 警報IDが設定されている場合
        if (reqBO.getKeihoId() != NullValueConstants.LONG_NULL) {
            // 対応優先度をセットします。
            setTaioPriorityComboBox();
            // 警報情報を退避します。
            keihouData = copyBackUpKeihoData(dataBO);
            initDataBO = dataBO;
        }
        //CWK2-0176PT2 修正開始
        //// CWK2-0181 SI4 修正開始
        ////// 警報履歴検索有効化チェックボックス
        ////contrlItemsEnabled(searchKeihoREffectiveCheckBox,
        ////        getComboSelCode(johosbtComboBox) == JohosbtCdConstants.ALARM);
        //// 警報履歴検索有効化チェックボックス
        //contrlItemsEnabled(searchKeihoREffectiveCheckBox,
        //        (getComboSelCode(johosbtComboBox) == JohosbtCdConstants.ALARM
        //                && reqBO.getKeihoId() == NullValueConstants.LONG_NULL));
        //// CWK2-0181 SI4 修正終了
        contrlItemsEnabled(searchKeihoREffectiveCheckBox,
                (getComboSelCode(johosbtComboBox) == JohosbtCdConstants.ALARM
                        && (reqBO.getKeihoId() == NullValueConstants.LONG_NULL
                                || searchKeihoREffectiveCheckBox.isSelected())));
        //CWK2-0176PT2 修正終了

        // IV-V1-2-1 削除開始
//        // FDC、メーカ公開ボタンの活性・非活性を制御します。
//        contrlItemsEnabled(makerKoukaiButton, setubiComboBox.getSelectedIndex() > 0);
        // IV-V1-2-1 削除終了

        // v4-3-3 削除開始
        //contrlItemsEnabled(fdcButton, setubiComboBox.getSelectedIndex() > 0
        //        && johosbtComboBox.getSelectedIndex() > 0);
        // v4-3-3 削除終了
        invalFlg = false;
    }

    /**
     * <p>[概 要] 警報情報の退避を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBO 警報情報
     * @return 警報情報退避
     */
    private SupportEntryBO copyBackUpKeihoData(SupportEntryBO dataBO) {
        SupportEntryBO rtnDataBO = new SupportEntryBO();
        rtnDataBO.setSitenCd(dataBO.getSitenCd());
        rtnDataBO.setEigyoCd(dataBO.getEigyoCd());
        rtnDataBO.setScCd(dataBO.getScCd());
        rtnDataBO.setBillId(dataBO.getBillId());
        rtnDataBO.setFloorCd(dataBO.getFloorCd());
        rtnDataBO.setSotiId(dataBO.getSotiId());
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
            gCalendar.set(Calendar.SECOND, 0);
            gCalendar.set(Calendar.MILLISECOND, 0);
            hukuDt = new Timestamp(gCalendar.getTimeInMillis());
        }
        rtnDataBO.setHukuDt(hukuDt);
        //CWK2-0176PT2 追加終了
        return rtnDataBO;
    }

    /**
     * <p>[概 要] コンボボックス選択値が変更された場合、サーバへ送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void combAreaChangeReSearch() {
        // 画面再処理を非同期で行うスレッド
        SComEventThread thrd = new SComEventThread(this, reqBO, true);
        thrd.start();
    }

    /**
     * <p>[概 要] コンボボックス選択値が変更された場合に呼ばれます。</p>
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

        // コンボボックスの配列を生成する
        BaseComboBox[] cbx = new BaseComboBox[] {areaComboBox, kenikiComboBox, scComboBox,
                billComboBox, floorComboBox, setubiComboBox};

        // 画面検索条件の取得
        int selected = cbx[idx].getSelectedIndex();
        String sitendCd = areaComboBox.getSelectedCode();
        String billId = billComboBox.getSelectedCode();
        // IV-V1-2-1 削除行
        //String sotiId = setubiComboBox.getSelectedCode();

        // 画面入力値をリクエストBOへセットします。
        SupportEntryBO dataBO = new SupportEntryBO();
        if (sitendCd != null && sitendCd.length() > 0) {
            dataBO.setSitenCd(parseInt(sitendCd.substring(1)));
        }
        if (idx > 0) {
            dataBO.setEigyoCd(getComboSelCode(kenikiComboBox));
        }
        if (idx > 1) {
            dataBO.setScCd(getComboSelCode(scComboBox));
        }
        if (idx > 2) {
            dataBO.setBillId(billId);
        }
        if (idx > 3) {
            dataBO.setFloorCd(getComboSelCode(floorComboBox));
        }

        // サーバへ送信するかどうかを判断する
        if (selected > 0) {
            srchFlg[idx + 1] = SupportInfoReqBO.SEARCH_TYPE_ON;
        }

        // 現在情報をクリアします。
        clearComboBox(srchFlg, idx + 1);

        // IV-V1-2-1 削除開始
//        // FDC、メーカ公開ボタンの活性・非活性を制御します。
//        contrlItemsEnabled(makerKoukaiButton, setubiComboBox.getSelectedIndex() > 0);
        // IV-V1-2-1 削除終了
        
        // v4-3-3 削除開始
        //contrlItemsEnabled(fdcButton, setubiComboBox.getSelectedIndex() > 0
        //        && johosbtComboBox.getSelectedIndex() > 0);
        // v4-3-3 削除終了

        // 空白を選択した場合、下位のコンボボックスを不活性にしておわり、再検索しない。
        if (selected <= 0) {
            // FDC、メーカ公開情報をクリアします。
            checkFdcMakerCleared(0);
            return;
        }

        // リクエストＢＯを作成
        reqBO = getRequestBO();

        // 初期フラグをセットする
        reqBO.setInitFlg(false);
        // データBOをセット
        reqBO.setEntryData(dataBO);
        // 東西ＯＰＣ識別ＣＤをセット
        int opcSbtCd = opcKbn;
        if (sitendCd != null && sitendCd.length() > 0) {
            opcSbtCd = Integer.parseInt(sitendCd.substring(0, 1));
        }
        reqBO.setOpcSbtCd(opcSbtCd);
        // 激甚フラグを設定します。
        reqBO.setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());

        // 検索タイプを生成します。
        for (int j = 0; j < srchFlg.length; j++) {
            srchType = srchType + srchFlg[j];
        }
        reqBO.setSrchType(srchType);

        // FDC、メーカ公開情報をクリアメッセージを表示します。
        if (checkFdcMakerCleared(DIALOG_KIND_FDC_MAKER)) {
            combAreaChangeReSearch();
        }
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

        sisnjgshComboBox.removeAllItems();
        // コンボボックスが入力されている場合は、事業所をクリアします。
        if (sisnkaiComboBox.getSelectedIndex() <= 0) {
            // コンボの使用可否を設定します。
            sisnjgshComboBox.setEnabled(false);
            return;
        } else {
            sisnjgshComboBox.setEnabled(true);
            // リクエストＢＯを作成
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
            String sitendCd = areaComboBox.getSelectedCode();
            if (sitendCd != null && sitendCd.length() > 0) {
                // エリアを選択した場合
                opcSbtCd = Integer.parseInt(sitendCd.substring(0, 1));
            }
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

    /**
     * <P>[概 要] 設備コンボボックス選択値が変更された場合、呼ばれます。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     */
    protected void combEquipChangeActionPerformed() {
        // 画面表示中イベントを無効にする
        if (invalFlg) {
            return;
        }

        // 設備・号器
        int selectIndex = setubiComboBox.getSelectedIndex();
        // IV-V1-2-1 削除開始
//        // FDC、メーカ公開ボタンの活性・非活性を制御します。
//        contrlItemsEnabled(makerKoukaiButton, setubiComboBox.getSelectedIndex() > 0);
        // IV-V1-2-1 削除終了
        
        // v4-3-3 削除開始
        //contrlItemsEnabled(fdcButton, setubiComboBox.getSelectedIndex() > 0
        //        && johosbtComboBox.getSelectedIndex() > 0);
        // v4-3-3 削除終了

        if (selectIndex <= 0) {
            if (sisnkaiComboBox != null && sisnkaiComboBox.getItemCount() > 0) {
                sisnkaiComboBox.setSelectedIndex(0);
            }
            // FDC、メーカ公開情報をクリアします。
            checkFdcMakerCleared(0);
            return;
        }
        // 設備、フロア、ビルＩＤを取得する
        String sotiId = setubiComboBox.getSelectedCode();

        // 画面入力値をリクエストBOへセットします。
        SupportEntryBO srchBo = new SupportEntryBO();
        srchBo.setSotiId(sotiId);
        if (sotiId != null && sotiId.length() > 0) {
            srchBo.setTaiouSotiSbtCd(Integer.parseInt(sotiId.substring(0, 1)));
        }
        String srchType = "00000011";

        // リクエストＢＯを作成
        reqBO = getRequestBO();
        // 初期フラグをセットする
        reqBO.setInitFlg(false);
        // データBOをセット
        reqBO.setEntryData(srchBo);
        // 東西ＯＰＣ識別ＣＤをセット
        int opcSbtCd = Integer.parseInt(areaComboBox.getSelectedCode().substring(0, 1));
        reqBO.setOpcSbtCd(opcSbtCd);

        // 激甚フラグを設定します。
        reqBO.setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());

        // 検索タイプを生成します。
        reqBO.setSrchType(srchType);

        // FDC、メーカ公開情報をクリアメッセージを表示します。
        if (checkFdcMakerCleared(DIALOG_KIND_FDC_MAKER)) {
            combAreaChangeReSearch();
        }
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
        final String[] itemName = {"情報種別", "情報区分", "対応優先度", "エリア", "県域",
                "サービスセンタ", "ビル", "フロア", "設備・号器", "資産管理会社"};

        BaseComboBox[] cbx = new BaseComboBox[] {johosbtComboBox, johokbnComboBox,
                taioPriorityComboBox, areaComboBox, kenikiComboBox, scComboBox,
                billComboBox, floorComboBox, setubiComboBox, sisnkaiComboBox};

        // 未入力項目名称
        String notIputItem = "";
        for (int i = 0; i < cbx.length; i++) {
            if (cbx[i].getSelectedIndex() <= 0) {
                notIputItem = itemName[i];
                break;
            }
        }
        // 情報種別が警報の場合、警報種別と警報内容の必須チェックをします。
        if (StringUtil.rtrim(notIputItem).length() == 0 && getComboSelCode(johosbtComboBox) == JohosbtCdConstants.ALARM) {
            // 警報種別の必須チェック
            if (keihousbtComboBox.getSelectedIndex() <= 0) {
                notIputItem = "警報種別";
            } else {
                // 警報内容の必須チェック
                String wkStr = trimAll(keihouNaiyoText.getText());
                if (wkStr == null || StringUtil.rtrim(wkStr).length() == 0) {
                    notIputItem = "警報内容";
                }
            }
        }

        String startTime = generationDateCalendarPanel.getDate();
        if (notIputItem.length() == 0) {
            // 発生日時の必須チェック
            if (startTime == null || startTime.length() <= 0) {
                notIputItem = "発生日時";
            }
        }

        // 未入力項目があれば、エラーメッセージを表示します。
        if (notIputItem.length() > 0) {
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
        if (endTime != null && endTime.length() > 0) {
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

        // ビル情報セット
        if (billComboBox.getSelectedIndex() > 0) {
            initDataBO.setBillId(billComboBox.getSelectedCode());
        } else {
            initDataBO.setBillId(null);
        }
        initDataBO.setBillTaNm(getComboSelName(billComboBox));

        // フロア情報セット
        initDataBO.setFloorCd(getComboSelCode(floorComboBox));
        initDataBO.setFloorTaNm(getComboSelName(floorComboBox));

        // 設備情報セット
        if (setubiComboBox.getSelectedIndex() > 0) {
            String selectCd = setubiComboBox.getSelectedCode();
            // 設備コード
            initDataBO.setSotiId(selectCd.substring(1));
            String[] sotiNms = getSetubiNames();
            initDataBO.setTaiouSotNm(sotiNms[0]);
            //CWK2-0028MA 削除開始
            //initDataBO.setSotNm2(sotiNms[1]);
            //CWK2-0028MA 削除終了
            if (sotiNms[2] != null && sotiNms[2].length() > 0) {
                initDataBO.setGoki(Integer.parseInt(sotiNms[2]));
            } else {
                initDataBO.setGoki(NullValueConstants.INT_NULL);
            }
        } else {
            initDataBO.setSotiId(null);
            initDataBO.setTaiouSotNm(null);
            initDataBO.setSotNm2(null);
            initDataBO.setGoki(NullValueConstants.INT_NULL);
        }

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
     * <p>[概 要] 情報種別ラベルを返します。</p>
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
            johosbtComboBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combJohosbtChangeActionPerformed();
                    }
                }
            });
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
            areaComboBox.setBounds(120, 10, 90, 25);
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
            kenikiLabel.setBounds(235, 10, 50, 25);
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
            kenikiComboBox.setBounds(290, 10, 90, 25);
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
            scLabel.setFont(FontFactory.getDefaultBoldFont());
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
            scComboBox.setBounds(120, 45, 150, 25);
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
            billLabel.setBounds(280, 45, 45, 25);
            billLabel.setFont(FontFactory.getDefaultBoldFont());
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
            billComboBox.setBounds(325, 45, 184, 25);
            billComboBox.setLimitLen(40, false);
            billComboBox.setEditable(false);
            billComboBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combAreaChangeActionPerformed(3);
                    }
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
            floorLabel.setBounds(10, 80, 55, 25);
            floorLabel.setFont(FontFactory.getDefaultBoldFont());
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
            // CWK2-0147 FC 修正開始
//            floorComboBox.setBounds(120, 80, 72, 25);
            // CWII-1533 SI 修正行
            //floorComboBox.setBounds(120, 80, 72, 25);
            floorComboBox.setBounds(120, 80, 90, 25);
            // CWK2-0147 FC 修正終了
            floorComboBox.setLimitLen(40, false);
            floorComboBox.setEditable(false);
            floorComboBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combAreaChangeActionPerformed(4);
                    }
                }
            });
        }
        return floorComboBox;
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
            setubiLabel.setBounds(10, 115, 80, 25);
            setubiLabel.setFont(FontFactory.getDefaultBoldFont());
            setubiLabel.setText("設備・号器：");
        }
        return setubiLabel;
    }

    /**
     * <p>[概 要] 設備テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備テキストフィールド
     */
    private BaseComboBox getSetubiComboBox() {
        if (setubiComboBox == null) {
            setubiComboBox = new BaseComboBox();
            setubiComboBox.setBounds(120, 115, 425, 25);
            setubiComboBox.setEditable(false);
            setubiComboBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combEquipChangeActionPerformed();
                    }
                }
            });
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
            sisnkaiLabel.setBounds(10, 150, 95, 25);
            sisnkaiLabel.setFont(FontFactory.getDefaultBoldFont());
            sisnkaiLabel.setText("資産管理会社：");
        }
        return sisnkaiLabel;
    }

    /**
     * <p>[概 要] 資産管理会社コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/08/09 CWII-1528SIバグ修正。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社コンボボックス
     */
    private BaseComboBox getSisnkaiComboBox() {
        if (sisnkaiComboBox == null) {
            sisnkaiComboBox = new BaseComboBox();
            // CWK2-0147 FC 修正開始
//            sisnkaiComboBox.setBounds(120, 150, 405, 25);
//            sisnkaiComboBox.setLimitLen(60, false);
            // CWII-1528 SI 修正行
            // sisnkaiComboBox.setBounds(120, 150, 252, 25);
            sisnkaiComboBox.setBounds(120, 150, 275, 25);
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
            sisnjgshComboBox.setBounds(120, 185, 275, 25);
            sisnjgshComboBox.setLimitLen(40, false);
            sisnjgshComboBox.setEditable(false);
        }
        return sisnjgshComboBox;
    }

    /**
     * <p>[概 要] 警報履歴検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報履歴検索ボタン
     */
    private BaseButton getSearchKeihoRButton() {
        if (searchKeihoRButton == null) {
            searchKeihoRButton = new BaseButton();
            searchKeihoRButton.setText("警報履歴検索");
            searchKeihoRButton.setEnabled(false); //初期表示時非活性
            searchKeihoRButton.setBounds(390, 8, 110, 25);
            searchKeihoRButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // ボタン押下時処理
                    searchKeihoRBtnActionPerformed(e);
                }
            });

        }
        return searchKeihoRButton;
    }

    /**
     * <p>[概 要] 警報履歴検索有効化チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報履歴検索有効化チェックボックス
     */
    private BaseCheckBox getSearchKeihoREffectiveCheckBox() {
        if (searchKeihoREffectiveCheckBox == null) {
            searchKeihoREffectiveCheckBox = new BaseCheckBox();
            searchKeihoREffectiveCheckBox.setText("警報履歴検索有効化");
            searchKeihoREffectiveCheckBox.setBounds(520, 10, 150, 25);
            searchKeihoREffectiveCheckBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    searchKeihoREffectiveCheckBoxActionPerformed();
                        }
                });
        }
        return searchKeihoREffectiveCheckBox;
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
            generationDate2Label.setBounds(90, 35, 65, 20);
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
            restorationDate2Label.setBounds(480, 35, 65, 20);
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
            searchBillButton.setBounds(610, 42, 85, 25);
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
            clearButton.setBounds(710, 42, 85, 25);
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
     * <p>[概 要] ＦＤＣボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *  <p>[履 歴] 2009/09/01 v4-3-3 削除。</p>
     * @return ＦＤＣボタン
     */
    //private BaseButton getFdcButton() {
    //    if (fdcButton == null) {
    //        fdcButton = new BaseButton();
    //        fdcButton.setBounds(90, 490, 110, 25);
    //        fdcButton.setText("ＦＤＣ");
    //        final AbstractFrame frame = this;
    //        fdcButton.addActionListener(new ActionListener() {
    //            public void actionPerformed(ActionEvent e) {
    //                // ボタン押下時処理
    //                fdcButtonActionPerformed(frame, e);
    //            }
    //        });
    //    }
    //    return fdcButton;
    //}

    /**
     * <p>[概 要] メーカ公開ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ公開ボタン
     */
    // IV-V1-2-1 削除終了
//    private BaseButton getMakerKoukaiButton() {
//        if (makerKoukaiButton == null) {
//            makerKoukaiButton = new BaseButton();
//            makerKoukaiButton.setBounds(220, 490, 110, 25);
//            makerKoukaiButton.setText("メーカ公開");
//            final AbstractFrame frame = this;
//            makerKoukaiButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // ボタン押下時処理
//                    makerKoukaiButtonActionPerformed(frame, e);
//                }
//            });
//        }
//      return makerKoukaiButton;
//    }
    // IV-V1-2-1 削除終了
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
            // CWK2-0076 PT2 追加開始
            //closeButton.addActionListener(new CloseButtonActionAdapter(this));
            closeButton.addActionListener(new CloseButtonActionAdapter(this) {
                public void actionPerformed(ActionEvent newE) {
                    // 対応情報登録(ＢＬ・業拡[監視対象])1/2画面のインスタンスを開放
                    SeBlExbizMonitorTarget1CL.disposeInstance();
                    // 対応情報登録(ＢＬ・業拡[監視対象])2/2画面のインスタンスを開放
                    SeBlExbizMonitorTarget2CL.disposeInstance();
                    super.actionPerformed(newE);
                }
            });
            // CWK2-0076 PT2 追加終了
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
            nextButton.setBounds(540, 490, 110, 25);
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
            backButton.setBounds(410, 490, 110, 25);
            backButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent newE) {
                    backToMenu();
                }
            });
        }
        return backButton;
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
            // v4-3-3 削除行
            //mainPanel.add(getFdcButton(), null);
            // IV-V1-2-1 削除行
            // mainPanel.add(getMakerKoukaiButton(), null);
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
            areaPanel.add(getSearchKeihoRButton(), null);
            areaPanel.add(getSearchKeihoREffectiveCheckBox(), null);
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
     * <p>[備 考] 特にありません。</p>
     * @return 発生日時パネル
     */
    private BasePanel getGenerationDatePanel() {
        if (generationDatePanel == null) {
            generationDatePanel = new BasePanel();
            BaseTitledBorder tb = new BaseTitledBorder("");
            generationDatePanel.setBorder(tb);
            generationDatePanel.setLayout(null);
            generationDatePanel.setBounds(10, 410, 810, 60);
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

        // 業拡判断フラグ（
        newCp.setGyokakuFlg(BilSrchCP.GYOKAKU_MODE_OFF);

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

            // エリア～資産管理事業所をクリアします。
            SupportEntryBO srchBo = new SupportEntryBO();
            srchBo.setSitenCd(bilDataCp.getSitenCd());
            srchBo.setEigyoCd(bilDataCp.getEigyoCd());
            srchBo.setScCd(bilDataCp.getScCd());
            srchBo.setBillId(bilDataCp.getBillId());

            String srchType = getNewSrchType(srchBo);
            // 画面設定情報が変わったかどうかを判断する
            if (srchType.equals("00000000")) {
                return;
            }

            // リクエストＢＯを作成
            reqBO = getRequestBO();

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
     * <p>[概 要] クリアボタン押下時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void doClearBtn() {
        clearSelectedData();
        // イベントを有効にします。
        invalFlg = false;

        // IV-V1-2-1 削除開始
//        // FDC、メーカ公開ボタンの活性・非活性を制御します。
//        contrlItemsEnabled(makerKoukaiButton, setubiComboBox.getSelectedIndex() > 0);
        // IV-V1-2-1 削除終了

        // v4-3-3 削除開始
        //contrlItemsEnabled(fdcButton, setubiComboBox.getSelectedIndex() > 0
        //        && johosbtComboBox.getSelectedIndex() > 0);
        // v4-3-3 削除開
        // FDC、メーカ公開情報クリア
        checkFdcMakerCleared(0);
    }

    /**
     * <p>[概 要] クリアボタン押下時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void clearSelectedData() {
        // エリア～資産管理事業所をクリアします。
        areaComboBox.setEnabled(true);
        areaComboBox.setSelectedIndex(0);

        //CWK2-0176PT2 削除開始
        //// ビル検索ボタンを活性化します。
        //searchBillButton.setEnabled(true);
        //CWK2-0176PT2 削除終了

        // 資産管理会社、資産事業所をクリアします。
        sisnkaiComboBox.setSelectedIndex(0);
    }

    /**
     * <p>[概 要] FDCボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/09/01 v4-3-3 削除。</p>
     * @param frame イベントアクションOBJ
     * @param e イベントアクション
     */
    //protected void fdcButtonActionPerformed(AbstractFrame frame, ActionEvent e) {
    //    if (troubleCardListCL != null && troubleCardListCL.isDisplayable()) {
    //        return;
    //    }
    //    // 自画面への受け渡しパラメータ編集
    //    fdcCpWork = new TroubleCardListCP();
    //    // 情報種別セット
    //    fdcCpWork.setJohosbtCd(getComboSelCode(johosbtComboBox));
    //    fdcCpWork.setReturnCallBackCP(getTroubleCardCallBackCp());
    //
    //    // 画面にセットされた情報をBOに格納します。
    //    // エリア情報セット
    //    if (areaComboBox.getSelectedIndex() > 0) {
    //        fdcCpWork.setSitenCd(Integer.parseInt(areaComboBox.getSelectedCode().substring(1)));
    //        fdcCpWork.setArea(getComboSelName(areaComboBox));
    //        fdcCpWork.setOpcSbtCd(Integer.parseInt(areaComboBox.getSelectedCode().substring(0, 1)));
    //    }
    //
    //    // 県域情報セット
    //    fdcCpWork.setEigyoCd(getComboSelCode(kenikiComboBox));
    //    fdcCpWork.setKeniki(getComboSelName(kenikiComboBox));
    //
    //    // サービスセンタ情報セット
    //    fdcCpWork.setScCd(getComboSelCode(scComboBox));
    //    fdcCpWork.setSc(getComboSelName(scComboBox));
    //
    //    // ビル情報セット
    //    if (billComboBox.getSelectedIndex() > 0) {
    //        fdcCpWork.setBillId(billComboBox.getSelectedCode());
    //    }
    //    fdcCpWork.setBill(getComboSelName(billComboBox));
    //
    //    // フロア情報セット
    //    fdcCpWork.setFloorCd(getComboSelCode(floorComboBox));
    //    fdcCpWork.setFloor(getComboSelName(floorComboBox));
    //
    //    // 設備情報セット
    //    if (setubiComboBox.getSelectedIndex() > 0) {
    //        String selectCd = setubiComboBox.getSelectedCode();
    //        // 監視装置ID
    //        fdcCpWork.setKanshiSetubiId(selectCd.substring(1));
    //        // 対応装置種別CD
    //        fdcCpWork.setTaiouSotiSbtCd(Integer.parseInt(selectCd.substring(0, 1)));
    //
    //        // 設備１セット＋設備２セット
    //        String[] sotiNms = getSetubiNames();
    //        //CWK2-0028MA 修正開始
    //        //fdcCpWork.setSetubi(sotiNms[0] + " " + sotiNms[1]);
    //        fdcCpWork.setSetubi(sotiNms[0]);
    //        //CWK2-0028MA 修正終了
    //
    //        // 号器セット
    //        if (sotiNms[2] != null && sotiNms[2].length() > 0) {
    //            fdcCpWork.setGoki(Integer.parseInt(sotiNms[2]));
    //        }
    //    }
    //
    //    // 起動モード ２を設定   １：発行修正モード ２：関連付けモード
    //    fdcCpWork.setFdcKidoFlg(TroubleCardListCP.FDC_KIDO_FLG_RELATION);
    //    // 画面生成とオープン
    //    troubleCardListCL = new TroubleCardListCL();
    //    troubleCardListCL.receiveParameter(frame, fdcCpWork);
    //    troubleCardListCL.setVisible(true);
    //}

    /**
     * <p>[概 要] 子画面（故障カード）から遷移パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 故障カード検索画面呼び出しに必要です。</p>
     * @param newCallBackCp 故障カード一覧の画面間パラメータ
     */
    public void troubleCardListCallBack(SupportBasicTroubleRelatedCP newCallBackCp) {
        if (newCallBackCp != null) {
            fdcCp = fdcCpWork;
            troubleCardCallBackCp = newCallBackCp;
        }
    }

    /**
     * <p>[概 要] メーカ公開ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frame イベントアクションOBJ
     * @param e イベントアクション
     */
    protected void makerKoukaiButtonActionPerformed(AbstractFrame frame, ActionEvent e) {
      // IV-V1-2-1 削除開始
//        if (makerOpenSetupListCL != null && makerOpenSetupListCL.isDisplayable()) {
//            return;
//        }
//
//        // 自画面への受け渡しパラメータ編集
//        makerCpWork = new MakerOpenSetupListCP();
//        makerCpWork.setReturnCallBackCP(getMakerCallBackCp());
//
//        // 画面にセットされた情報をBOに格納します。
//        // エリア情報セット
//        if (areaComboBox.getSelectedIndex() > 0) {
//            makerCpWork.setSitenCd(Integer.parseInt(areaComboBox.getSelectedCode().substring(1)));
//            makerCpWork.setArea(getComboSelName(areaComboBox));
//            makerCpWork.setOpcSbtCd(Integer.parseInt(areaComboBox.getSelectedCode().substring(0, 1)));
//        }
//
//        // 県域情報セット
//        makerCpWork.setEigyoCd(getComboSelCode(kenikiComboBox));
//        makerCpWork.setKeniki(getComboSelName(kenikiComboBox));
//
//        // サービスセンタ情報セット
//        makerCpWork.setScCd(getComboSelCode(scComboBox));
//        makerCpWork.setSc(getComboSelName(scComboBox));
//
//        // ビル情報セット
//        if (billComboBox.getSelectedIndex() > 0) {
//            makerCpWork.setBillId(billComboBox.getSelectedCode());
//        }
//        makerCpWork.setBill(getComboSelName(billComboBox));
//
//        // フロア情報セット
//        makerCpWork.setFloorCd(getComboSelCode(floorComboBox));
//        makerCpWork.setFloor(getComboSelName(floorComboBox));
//
//        // 設備情報セット
//        if (setubiComboBox.getSelectedIndex() > 0) {
//            String selectCd = setubiComboBox.getSelectedCode();
//            // 監視装置ID
//            makerCpWork.setKanshiSetubiId(selectCd.substring(1));
//            // 対応装置種別CD
//            makerCpWork.setTaiouSotiSbtCd(Integer.parseInt(selectCd.substring(0, 1)));
//
//            // 設備１セット＋設備２セット
//            String[] sotiNms = getSetubiNames();
//            //CWK2-0028MA 修正開始
//            //makerCpWork.setSetubi(sotiNms[0] + " " + sotiNms[1]);
//            makerCpWork.setSetubi(sotiNms[0]);
//            //CWK2-0028MA 修正終了
//
//            // 号器セット
//            if (sotiNms[2] != null && sotiNms[2].length() > 0) {
//                makerCpWork.setGoki(Integer.parseInt(sotiNms[2]));
//            }
//        }
//
//       // 起動モード
//        makerCpWork.setKidoMode(MakerOpenSetupListCP.KIDO_FLG_RELATION);
//       // 画面生成とオープン
//       makerOpenSetupListCL = new MakerOpenSetupListCL();
//       makerOpenSetupListCL.receiveParameter(frame, makerCpWork);
//       makerOpenSetupListCL.setVisible(true);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 子画面（メーカ公開）から遷移パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] メーカ公開検索画面呼び出しに必要です。</p>
     * @param newCallBackCp メーカ公開一覧の画面間パラメータ
     */
    public void makerOpenSetupListCallBack(SupportBasicMakerRelatedCP newCallBackCp) {
        if (newCallBackCp != null) {
            makerCp = makerCpWork;
            makerCallBackCp = newCallBackCp;
        }
    }

    /**
     * <p>[概 要] 警報履歴検索チェックボックスの処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void searchKeihoREffectiveCheckBoxActionPerformed() {
        if (searchKeihoREffectiveCheckBox.isSelected()) {
            // 警報履歴ボタンの制御（チェックが入って活性）
            searchKeihoRButton.setEnabled(true);
            // CWK2-0181 SI4 追加開始
            // ビル検索ボタンとクリアボタンを非活性にする
            searchBillButton.setEnabled(false);
            clearButton.setEnabled(false);
            // CWK2-0181 SI4 追加終了

        } else {
            // 警報履歴ボタンの制御（チェックが外れて非活性）
            searchKeihoRButton.setEnabled(false);
            // CWK2-0181 SI4 追加開始
            // ビル検索ボタンとクリアボタンを活性にする
            searchBillButton.setEnabled(true);
            clearButton.setEnabled(true);
            // CWK2-0181 SI4 追加終了
        }
    }

    /**
     * <p>[概 要] イベント履歴検索設定画面を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 画面間遷移パラメータ
     */
    private void doDisplayEventHistoryCL(EventHistorySrchCP param) {
        final AbstractFrame thisFrame = this;
        String[] msgId = EventHistorySrchCL.getAlarmMessageId(param.getGamenFlg());
        if (msgId[0].length() > 0) {
            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            BaseDialog alarmDialog = BaseDialog.createDialog(this, this.getTitle(), sdf
                    .format(new Date()), DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_WARNING, msgId[0], new String[]{msgId[1]});

            // ダイアログを表示します。
            alarmDialog.showDialog();
        } else {
            if (!EventHistorySrchCL.isExistInstance()) {
                EventHistorySrchCL cl = EventHistorySrchCL.getInstance();
                cl.receiveParameter(thisFrame, param);
                cl.setVisible(true);
            } else {
                EventHistorySrchCL cl = EventHistorySrchCL.getInstance();
                cl.setVisible(true);
            }
        }
    }

    /**
     * <p>[概 要] 警報履歴検索ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void searchKeihoRBtnActionPerformed(ActionEvent e) {
        // パラメータ編集
        EventHistorySrchCP param = new EventHistorySrchCP();
        // 画面フラグ １：対応情報登録画面に固定。
        param.setGamenFlg(EventHistorySrchCP.FROM_SUPPORT_INFO);

        // 画面にセットされた情報をBOに格納します。
        // エリアが選択されている場合
        if (areaComboBox.getSelectedIndex() > 0) {
            // エリアセット
            param.setSitenCd(Integer.parseInt(areaComboBox.getSelectedCode().substring(1)));
            // 東西OPC区分セット
            param.setWeOpcFlg(Integer.parseInt(areaComboBox.getSelectedCode().substring(0, 1)));
        }

        // 県域情報セット
        param.setEigyoCd(getComboSelCode(kenikiComboBox));

        // サービスセンタ情報セット
        param.setScCd(getComboSelCode(scComboBox));

        // ビル情報セット
        if (billComboBox.getSelectedIndex() > 0) {
            param.setBillId(billComboBox.getSelectedCode());
        }

        // フロア情報セット
        param.setFloorCd(getComboSelCode(floorComboBox));

        // 設備情報セット
        if (setubiComboBox.getSelectedIndex() > 0) {
            String selectCd = setubiComboBox.getSelectedCode();
            param.setSotiId(selectCd.substring(1));
        }

        // 資産管理会社情報セット
        param.setSisnkaiCd(getComboSelCode(sisnkaiComboBox));

        // 資産管理事業所情報セット
        param.setSisnjgshCd(getComboSelCode(sisnjgshComboBox));

        // 画面生成とオープン
        doDisplayEventHistoryCL(param);
    }

    /**
     * <p>[概 要] 子画面（警報履歴検索）から遷移パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 警報履歴検索画面呼び出しに必要です。</p>
     * @param opcSbtKbn 東西識別区分
     * @param newKeihoId 警報ID
     */
    public void alarmHistorySelCallBack(int opcSbtKbn, long newKeihoId) {
        if (MHH.isDebug()) {
            MHH.debug("警報IDパラメータ:" + newKeihoId);
        }
        if (newKeihoId != NullValueConstants.LONG_NULL) {
            // リクエストＢＯを作成
            reqBO = getRequestBO();
            // 検索タイプをセットします。
            reqBO.setSrchType(null);
            // 初期処理フラグをセットします
            reqBO.setInitFlg(false);
            // 東西識別区分をセットする
            reqBO.setOpcSbtCd(opcSbtKbn);

            // 激甚フラグを設定します。
            reqBO.setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());

            // 警報IDをセットする
            reqBO.setKeihoId(newKeihoId);

            // 初期表示処理を非同期で行うスレッド
            SComEventThread thrd = new SComEventThread(this, reqBO);
            thrd.start();
        }
    }

    /**
     * <p>[概 要] 情報種別コンボボックス選択値が変更された場合、呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void combJohosbtChangeActionPerformed() {
        // 画面表示中イベントを無効にする
        if (invalFlg) {
            return;
        }

        // 警報を選択した場合
        // CWK2-0181 SI4 修正開始
//        if (getComboSelCode(johosbtComboBox) == JohosbtCdConstants.ALARM) {
        if (getComboSelCode(johosbtComboBox) == JohosbtCdConstants.ALARM
                && reqBO.getKeihoId() == NullValueConstants.LONG_NULL) {
        // CWK2-0181 SI4 修正終了
            searchKeihoREffectiveCheckBox.setEnabled(true);
            keihousbtLabel.setFont(FontFactory.getDefaultBoldFont());
            keihouNaiyoLabel.setFont(FontFactory.getDefaultBoldFont());

        } else {
            searchKeihoREffectiveCheckBox.setSelected(false);
            searchKeihoREffectiveCheckBox.setEnabled(false);
            keihousbtLabel.setFont(FontFactory.getDefaultPlainFont());
            keihouNaiyoLabel.setFont(FontFactory.getDefaultPlainFont());
        }

        //  v4-3-3 削除開始
        // FDCボタンの活性・非活性を制御します。
        //contrlItemsEnabled(fdcButton, setubiComboBox.getSelectedIndex() > 0
        //        && johosbtComboBox.getSelectedIndex() > 0);
        // ２ページ目のFDCボタンの活性・非活性を制御します。
        //nextPage.controlEnabledFDC(johosbtComboBox.getSelectedIndex() > 0);
        // FDC、メーカ公開クリア
        checkFdcMakerCleared(0);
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
     * @param addLength 付加情報桁数
     */
    private void setComboboxList(BaseComboBox comboBox,
            List dataList,
            String keyView,
            String keyCode,
            String selCode,
            String addCode, int addLength) {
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
                if (idx == 0 && selCode != null && code != null) {
                    String tmpStr = code.trim();
                    if (addLength > 0) {
                        tmpStr = tmpStr.substring(addLength);
                    }
                    if (selCode.trim().equals(tmpStr)) {
                        idx = i + 1;
                    }
                }

                // 付加情報をコードに追加します。
                String addStr = "";
                if (addCode != null) {
                    if (row.get(addCode) != null) {
                        addStr = row.get(addCode).toString();
                    }
                    code = addStr + code;
                }

                BaseComboBoxItem item = new BaseComboBoxItem(view, code);
                comboBox.addBaseComboBoxItem(item);
            }
        }
        comboBox.setSelectedIndex(idx);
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
     * <p>[概 要] FDC、故障カードの設定有り、エリア情報が変更された場合呼び出します</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param checkType チェックタイプ
     * @return FDC、故障カード設定情報
     */
    private boolean checkFdcMakerCleared(int checkType) {
        // エラーメッセージを編集のため
        String [] msg = new String[] {null, null};
        SupportEntryBO bo = new SupportEntryBO();

        // 画面にセットされた情報をBOに格納します。
        // エリア情報セット
        int sitenCd = getComboSelCode(areaComboBox);
        if (sitenCd != NullValueConstants.INT_NULL) {
            sitenCd = Integer.parseInt(areaComboBox.getSelectedCode().substring(1));
        }
        bo.setSitenCd(sitenCd);

        // 県域情報セット
        bo.setEigyoCd(getComboSelCode(kenikiComboBox));

        // サービスセンタ情報セット
        bo.setScCd(getComboSelCode(scComboBox));

        // ビル情報セット
        if (billComboBox.getSelectedIndex() > 0) {
            bo.setBillId(billComboBox.getSelectedCode());
        } else {
            bo.setBillId(null);
        }
        // フロア情報セット
        bo.setFloorCd(getComboSelCode(floorComboBox));

        // 設備情報セット
        if (setubiComboBox.getSelectedIndex() > 0) {
            String selectCd = setubiComboBox.getSelectedCode();
            bo.setSotiId(selectCd.substring(1));
        } else {
            bo.setSotiId(null);
        }

        // 情報種別情報セット
        bo.setJohosbtCd(getComboSelCode(johosbtComboBox));

        SupportBasicTroubleRelatedCP dataFDC = getTroubleCardCallBackCp();
        TroubleCardListCP cpFDC = getFdcCp();

        if (cpFDC != null && dataFDC != null) {
            if (bo.getSitenCd() != cpFDC.getSitenCd()
                    || bo.getJohosbtCd() != cpFDC.getJohosbtCd()
                    || bo.getEigyoCd() != cpFDC.getEigyoCd()
                    || bo.getScCd() != cpFDC.getScCd()
                    || bo.getBillId() == null
                    || !bo.getBillId().equals(cpFDC.getBillId())
                    || bo.getFloorCd() != cpFDC.getFloorCd()
                    || bo.getSotiId() == null
                    || !bo.getSotiId().equals(cpFDC.getKanshiSetubiId())) {
                msg[0] = "FDC情報";
                setTroubleCardCallBackCp(null);
            }
        }

        // メーカチェック
        SupportBasicMakerRelatedCP dataMaker = getMakerCallBackCp();
        MakerOpenSetupListCP cpMaker = getMakerCp();

        if (cpMaker != null && dataMaker != null) {
            if (bo.getSitenCd() != cpMaker.getSitenCd()
                    || bo.getEigyoCd() != cpMaker.getEigyoCd()
                    || bo.getScCd() != cpMaker.getScCd()
                    || bo.getBillId() == null
                    || !bo.getBillId().equals(cpMaker.getBillId())
                    || bo.getFloorCd() != cpMaker.getFloorCd()
                    || bo.getSotiId() == null
                    || !bo.getSotiId().equals(cpMaker.getKanshiSetubiId())) {
                msg[1] = "メーカ公開情報";
                setMakerCallBackCp(null);
            }
        }

        if (msg[0] != null || msg[1] != null) {
            String txt = null;
            if (msg[0] != null && msg[1] != null) {
                txt = msg[0] + "、" + msg[1];
            } else if (msg[0] != null && msg[1] == null) {
                txt = msg[0];
            } else if (msg[0] == null && msg[1] != null) {
                txt = msg[1];
            }
            showInformMsgDlg(CLEAR_FDC_MAKER_MSGID, new String[] {txt}, checkType);
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 画面項目の活性・非活性制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param obj 対象項目
     * @param isDisabled 非活性フラグ
     */
    private void contrlItemsEnabled(Object obj, boolean isDisabled) {
        if (obj != null) {
            if (obj instanceof BaseCalendarPanel) {
                BaseCalendarPanel calPanel = (BaseCalendarPanel) obj;
                calPanel.getDateTxtFld().setEnabled(isDisabled);
                calPanel.getDateTxtFld().setEditable(isDisabled);
                calPanel.getCalendarBtn().setEnabled(isDisabled);
            } else if (obj instanceof BaseComboBox) {
                BaseComboBox combo = (BaseComboBox)obj;
                combo.setEnabled(isDisabled);
            } else if (obj instanceof BaseTextField) {
                BaseTextField textField = (BaseTextField)obj;
                textField.setEnabled(isDisabled);
                textField.setEditable(isDisabled);
            } else if (obj instanceof BaseSpinner) {
                BaseSpinner spinner = (BaseSpinner)obj;
                spinner.setEnabled(isDisabled);
            } else if (obj instanceof BaseButton) {
                BaseButton btn = (BaseButton)obj;
                btn.setEnabled(isDisabled);
            } else if (obj instanceof BaseCheckBox) {
                BaseCheckBox chk = (BaseCheckBox)obj;
                chk.setEnabled(isDisabled);
            } else {
               return;
            }
        }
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
        setComboboxList(comboBox, dataList, keyView, keyCode, selCode, null, 0);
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
            String selCode, String addCode) {
        setComboboxList(comboBox, dataList, keyView, keyCode, selCode, addCode, 0);
    }

    /**
     * <p>[概 要] 設備号器の設備名称１、名称２、号器を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備号器の設備名称１、名称２、号器
     */
    private String[] getSetubiNames() {
        String[] rtnStr = new String[] {"", "", ""};
        int selectedIdx = setubiComboBox.getSelectedIndex();
        if (selectedIdx > 0) {
            String setubiGoki = setubiComboBox.getSelectedItem().toString();
            //CWK2-0028MA 修正開始
            //// 設備１セット
            //int idxSp = setubiGoki.indexOf(" ");
            //rtnStr[0] = setubiGoki.substring(0, idxSp);
            //// 設備２セット
            //String leftStr = setubiGoki.substring(idxSp + 1, setubiGoki.length());
            //idxSp = leftStr.indexOf(" ");
            //rtnStr[1] = leftStr.substring(0, idxSp);
            //// 号器セット
            //String goki = leftStr.substring(idxSp, leftStr.length());
            //rtnStr[2] = goki.trim();
            // 号器セット
            int idxSp = setubiGoki.lastIndexOf(" ");
            String goki = setubiGoki.substring(idxSp + 1, setubiGoki.length());
            rtnStr[2] = goki.trim();
            // 設備１セット
            rtnStr[0] = setubiGoki.substring(0, idxSp).trim();
            //CWK2-0028MA 修正終了
        }
        return rtnStr;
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
     * <p>[概 要] 確認ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param errKind エラーの種類
     * @param errText エラーメッセージ文
     * @param checkType チェックタイプ
     */
    private void showInformMsgDlg(String errKind, String[] errText, int checkType) {

        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
        BaseDialog dialog = BaseDialog.createDialog(this,
                this.getTitle(),
                sdf.format(new Date()),
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_INFORMATION,
                errKind,
                errText);

        // ダイアログを表示します。
        dialogKind = checkType;
        dialog.showDialog();
    }

    /**
     * <p>[概 要] 故障カード一覧の画面間パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 故障カード一覧の画面間パラメータ
     */
    protected TroubleCardListCP getFdcCp() {
        return fdcCp;
    }

    /**
     * <p>[概 要] 故障カード一覧の画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFdcCp 故障カード一覧の画面間パラメータ
     */
    protected void setFdcCp(TroubleCardListCP newFdcCp) {
        fdcCp = newFdcCp;
    }

    /**
     * <p>[概 要] 故障カード一覧の画面間パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 故障カード一覧の画面間パラメータ
     */
    protected SupportBasicMakerRelatedCP getMakerCallBackCp() {
        return makerCallBackCp;
    }

    /**
     * <p>[概 要] 故障カード一覧の画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMakerCallBackCp 故障カード一覧の画面間パラメータ
     */
    protected void setMakerCallBackCp(SupportBasicMakerRelatedCP newMakerCallBackCp) {
        makerCallBackCp = newMakerCallBackCp;
    }

    /**
     * <p>[概 要] メーカ公開一覧の画面間パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ公開一覧の画面間パラメータ
     */
    protected MakerOpenSetupListCP getMakerCp() {
        return makerCp;
    }

    /**
     * <p>[概 要] メーカ公開一覧の画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMakerCp メーカ公開一覧の画面間パラメータ
     */
    protected void setMakerCp(MakerOpenSetupListCP newMakerCp) {
        makerCp = newMakerCp;
    }

    /**
     * <p>[概 要] 故障カード一覧の画面間パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 故障カード一覧の画面間パラメータ
     */
    protected SupportBasicTroubleRelatedCP getTroubleCardCallBackCp() {
        return troubleCardCallBackCp;
    }

    /**
     * <p>[概 要] 故障カード一覧の画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTroubleCardCallBackCp 故障カード一覧の画面間パラメータ
     */
    protected void setTroubleCardCallBackCp(SupportBasicTroubleRelatedCP newTroubleCardCallBackCp) {
        troubleCardCallBackCp = newTroubleCardCallBackCp;
    }

    /**
     * <p>[概 要] エリア～復旧日時までの設定が変更された場合警報IDをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void clearKeihouId() {
        // 警報IDの設定
        if (initDataBO.getKeihoId() != NullValueConstants.LONG_NULL) {
            if (keihouData != null) {
                if (initDataBO.getSitenCd() != keihouData.getSitenCd()
                        || initDataBO.getEigyoCd() != keihouData.getEigyoCd()
                        || initDataBO.getScCd() != keihouData.getScCd()
                        || !isStrEquals(initDataBO.getBillId(), keihouData.getBillId())
                        || initDataBO.getFloorCd() != keihouData.getFloorCd()
                        || !isStrEquals(initDataBO.getSotiId(), keihouData.getSotiId())
                        || initDataBO.getSisnkaiSotaCd() != keihouData.getSisnkaiSotaCd()
                        || initDataBO.getSisnjgshCd() != keihouData.getSisnjgshCd()
                        || initDataBO.getKeihousbtCd() != keihouData.getKeihousbtCd()
                        || !isStrEquals(trimAll(initDataBO.getKeihouTaNm()), trimAll(keihouData.getKeihouTaNm()))
                        || initDataBO.getTaioubunruiCd() != keihouData.getTaioubunruiCd()
                        || (initDataBO.getHatuDt() == null && keihouData.getHatuDt() != null)
                        || (initDataBO.getHatuDt() != null && keihouData.getHatuDt() == null)
                        //CWK2-0176PT2 修正開始
                        //|| initDataBO.getHatuDt().compareTo(keihouData.getHatuDt()) != 0) {
                        || initDataBO.getHatuDt().compareTo(keihouData.getHatuDt()) != 0
                        || (initDataBO.getHukuDt() == null && keihouData.getHukuDt() != null)
                        || (initDataBO.getHukuDt() != null && keihouData.getHukuDt() == null)
                        || (initDataBO.getHukuDt() != null
                            && keihouData.getHukuDt() != null
                            && initDataBO.getHukuDt().compareTo(keihouData.getHukuDt()) != 0)) {
                        //CWK2-0176PT2 修正終了
                    // 警報ＩＤクリア
                    initDataBO.setKeihoId(NullValueConstants.LONG_NULL);
                    // 警報識別ＣＤクリア
                    initDataBO.setKeihoSibtCd(NullValueConstants.INT_NULL);
                    // 警報識別詳細ＣＤクリア
                    initDataBO.setKeihoSistCd(NullValueConstants.INT_NULL);
                    // 警報内容ＣＤをクリア
                    initDataBO.setKeihouCd(NullValueConstants.INT_NULL);
                    // 対応中フラグ
                    initDataBO.setTaiocyuFlg(NullValueConstants.INT_NULL);
                    // 発生復旧フラグ
                    initDataBO.setHeHuFlg(HeHuFlgConstants.GENERATING);
                    keihouData = null;
                }
            }
        } else {
            // 警報IDがない場合、下記の項目を初期化します。
            // 発生復旧フラグ
            initDataBO.setHeHuFlg(HeHuFlgConstants.GENERATING);
        }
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
            if (srchBo.getBillId() != null && srchBo.getBillId().trim().length() > 0) {
                srchFlg[4] = SupportEntryReqBO.SEARCH_TYPE_ON;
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
                if (srchBo.getBillId() != null && srchBo.getBillId().trim().length() > 0) {
                    srchFlg[4] = SupportEntryReqBO.SEARCH_TYPE_ON;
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
                    if (srchBo.getBillId() != null && srchBo.getBillId().trim().length() > 0) {
                        srchFlg[4] = SupportEntryReqBO.SEARCH_TYPE_ON;
                    }
                    startClear = 3;
                } else {
                    // ビルが変更された場合
                    if (!isStrEquals(srchBo.getBillId(), billId)) {
                        // ビルの選択状態を変更します。
                        chgComboSelectedIndex(billComboBox, srchBo.getBillId());

                        // フロアが検索必要の場合
                        if (srchBo.getBillId() != null && srchBo.getBillId().trim().length() > 0) {
                            srchFlg[4] = SupportEntryReqBO.SEARCH_TYPE_ON;
                            startClear = 4;
                        }
                        startClear = 4;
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
                scComboBox, billComboBox, floorComboBox, setubiComboBox};
        // クリア開始フラグ
        for (int i = startClear; i < 6; i++) {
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
     * <p> [備 考] CWK2-0076 PT2 対応により追加。</p>
     * @return このクラスのインスタンス
     */
    public static SeBlExbizMonitorTarget1CL getInstance() {
        // インスタンスが作成されていなければ新たに作成する。
        if (!isExistInstance()) {
            SeBlExbizMonitorTarget1CL.thisInstance = new SeBlExbizMonitorTarget1CL();
        }

        return thisInstance;
    }

    /**
     * <p> [概 要] このクラスのインスタンスが作成されているかどうかを判定します。</p>
     * <p> [詳 細] 特にありません。</p>
     * <p> [備 考] CWK2-0076 PT2 対応により追加。</p>
     * @return このクラスのインスタンスが作成されているかを表すフラグ
     */
    public static boolean isExistInstance() {
        return thisInstance == null ? false : true;
    }

    /**
     * <p> [概 要] このクラスのインスタンスが作成されている場合、警告メッセージを返します。</p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] CWK2-076 PT2 対応により追加。 </p>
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
     * <p> [備 考] CWK2-0076 PT2 対応により追加。</p>
     */
    public static void disposeInstance() {
        thisInstance = null;
    }
}

/*
 * $Log: SeBlExbizMonitorTarget1CL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
