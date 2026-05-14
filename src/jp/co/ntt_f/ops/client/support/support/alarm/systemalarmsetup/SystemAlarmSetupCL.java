package jp.co.ntt_f.ops.client.support.support.alarm.systemalarmsetup;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.swing.ButtonGroup;
import javax.swing.JTextField;
import javax.swing.plaf.basic.BasicComboBoxEditor;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
//CWK2-0030FC2 追加開始
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//CWK2-0030FC2 追加終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0089 SI3 リソース改善 対応により追加
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
//IV-V1-2-1 修正行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCalendarPanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCalendarPanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseRadioButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseSpinner;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.ReadComboValueManager;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.SComMonitoringAreaParamSetter;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilDataCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCL;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.IBilSrchCallBack;
import jp.co.ntt_f.ops.client.support.support.alarm.systemalarmsetuplist.SystemAlarmSetupListCL;
import jp.co.ntt_f.ops.common.constants.AlmKidoFlgConstants;
import jp.co.ntt_f.ops.common.constants.AlmStEdFlgConstants;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch.BilDataReqBO;
import jp.co.ntt_f.ops.message.cs.support.alarm.systemalarmsetup.SystemAlarmSetupReqBO;
import jp.co.ntt_f.ops.message.cs.support.alarm.systemalarmsetup.SystemAlarmSetupResBO;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.nttcom.parts.io.ComwareConfigAccessException;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] システムアラーム設定の画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して 使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/02/17 CWK2-0089 SI3 リソース改善 対応。
 *            2006/06/08 CWK2-0156 FC  対応。
 *            2006/08/04 CWK2-0055 MA  対応。
 *            2006/08/17 CWK2-0030 MA  対応。
 *            2006/08/21 CWK2-0030FC2 対応。
 *            2006/12/20 v2_2-49 変更
 *            2026/02/13 IV-V1-2-1 変更</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/02/17 千葉 哲也 CWK2-0089 SI3 リソース改善対応
 * @author 2006/06/08 山中 泉   CWK2-0156 FC 対応
 * @author 2006/08/04 山口 優   CWK2-0055 MA 対応
 * @author 2006/08/17 藤本 勇人 CWK2-0030 MA 対応
 * @author 2006/08/21 内海 淳 CWK2-0030FC2 対応
 * @author 2006/12/20 小西仁志 v2_2-49 変更
 * @author 2026/02/13 久保田 萌実 IV-V1-2-1 変更
 */
public class SystemAlarmSetupCL extends AbstractSupportFrame implements
        IParameterReceiver, IMessageReceiver, IBilSrchCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmSetupCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDに画面IDを設定します。
     */
    private static final String FUNCTION_ID = "F040100";

    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "システムアラーム設定";

    /**
     * メッセージIDです。
     */
    private static final String MESSAGE_ID = "BF4100";

    /**
     * 必須チェックダイアログのメッセージＩＤです。
     */
    private static final String INPUT_REQUIRED_ERROR = "CZ00001";

    /**
     * 開始日時>終了日時の警告メッセージＩＤです。
     */
    private static final String NOT_RIGHTTIME_ERROR = "CF41011";

    /**
     * 現在日時>終了日時の警告メッセージＩＤです。
     */
    private static final String NOTRIGHT_ENDTIME_ERROR = "CZ00022";

    /**
     * 通知内容>１００文字の警告メッセージＩＤです。
     */
    private static final String TOO_MUCH_INFO_ERROR = "CF41001";

    /**
     * 対応進捗条件の開始／完了の必須チェックメッセージＩＤです。
     */
    private static final String START_END_REQUIRED_ERROR = "CF41005";

    /**
     * アラーム通知間隔の必須チェックメッセージＩＤです。
     */
    private static final String INTVAL_REQUIRED_ERROR = "CF41006";

    /**
     * アラーム通知間隔の入力制限チェックメッセージＩＤです。
     */
    private static final String INTVAL_OVER_ERROR = "CF41010";

    /**
     * 登録済みのメッセージIDです。
     */
    private static final String TOUROKU_ZUMI = "CF41008";

    /**
     * 設定対象１から３のうち一件以上の項目を設定メッセージＩＤです。
     */
    private static final String NOT_SELECT_ERROR = "CF41007";

    /**
     * フロア設定時に設備・号器設定必須のメッセージＩＤです。
     */
    private static final String FLR_EQU_REQUIRED_ERROR = "CF41009";

    /**
     * アラーム起動契機の設定種別に紐づく設定項目の必須メッセージＩＤです。
     */
    private static final String NOT_ITEM_REQUIRED_ERROR = "CF41012";

    /**
     * ０報連絡を表します。
     */
    public static final int ZEROHOU_CONTACT = 0;

    /**
     * 電力会社連絡を表します。
     */
    public static final int REN_DEN = 1;

    /**
     * 駆付け要請を表します。
     */
    public static final int KAKETUKE_RE = 2;

    /**
     * 駆付けを表します。
     */
    public static final int KAKETUKE = 3;

    /**
     * 修理・措置を表します。
     */
    public static final int SYUURI = 4;

    /**
     * 終報連絡を表します。
     */
    public static final int REN_END_CONTACT = 5;

    /**
     * 最終検査を表します。
     */
    public static final int EKNSA = 6;

    // CWK2-0030MA 追加開始
    /**
     * 監視上限の編集値
     */
    private static final String KN_UP = "上限";

    /**
     * 監視下限の編集値
     */
    private static final String KN_DN = "下限";

    /**
     * 全角スペース
     */
    private static final String FULL_HALF = "　";
    // CWK2-0030MA 追加終了
    /**
     * 受取情報です。
     */
    private SystemAlarmSetupCP cp;

    /**
     * リクエスト情報です。
     */
    private SystemAlarmSetupReqBO reqBO;

    /**
     * 結果情報です。
     */
    private SystemAlarmSetupResBO resultBo;

    /**
     * 初期結果情報です。
     */
    private SystemAlarmSetupResBO initResultBo;

    /**
     * ダイアログです。
     */
    private BaseDialog dialog;

    /**
     * ダイアログ回答です。
     */
    private int dialogAnswer;

    /**
     * 終了フラグです。
     */
    private boolean endFlg = false;

    /**
     * コンテントペインです。
     */
    private BasePanel baseContentPane = null;

    /**
     * アラーム名称画面ラベルです。
     */
    private BaseLabel baseLabel = null;

    /**
     * 通知端末画面ラベルです。
     */
    private BaseLabel baseLabel1 = null;

    /**
     * エリア画面ラベルです。
     */
    private BaseLabel baseLabel2 = null;

    /**
     * 県域画面ラベルです。
     */
    private BaseLabel baseLabel3 = null;

    /**
     * サービスセンタ画面ラベルです。
     */
    private BaseLabel baseLabel4 = null;

    /**
     * ビル画面ラベルです。
     */
    private BaseLabel baseLabel5 = null;

    /**
     * フロア画面ラベルです。
     */
    private BaseLabel baseLabel6 = null;

    /**
     * 設備・号器画面ラベルです。
     */
    private BaseLabel baseLabel7 = null;

    /**
     * 設備群画面ラベルです。
     */
    private BaseLabel baseLabel8 = null;

    /**
     * 設備種別群(設備・号器)画面ラベルです。
     */
    private BaseLabel baseLabel9 = null;

    /**
     * 設備資産管理会社画面ラベルです。
     */
    private BaseLabel baseLabel10 = null;

    /**
     * 設定種別画面ラベルです。
     */
    private BaseLabel baseLabel11 = null;

    /**
     * 設定項目１画面ラベルです。
     */
    private BaseLabel baseLabel12 = null;

    /**
     * 設定項目２画面ラベルです。
     */
    private BaseLabel baseLabel13 = null;

    /**
     * 設定項目３画面ラベルです。
     */
    private BaseLabel baseLabel14 = null;

    /**
     * 対応進捗画面ラベルです。
     */
    private BaseLabel baseLabel15 = null;

    /**
     * 終了日時ラベルです。
     */
    private BaseLabel baseLabel17 = null;

    /**
     * 開始日時ラベルです。
     */
    private BaseLabel baseLabel18 = null;

    /**
     * 終了画面ラベルです。
     */
    private BaseLabel baseLabel19 = null;

    /**
     * ～画面ラベルです。
     */
    private BaseLabel baseLabel20 = null;

    /**
     * 通知内容画面ラベルです。
     */
    private BaseLabel baseLabel21 = null;

    /**
     * ビル検索ボタンです。
     */
    private BaseButton baseButton = null;

    /**
     * クリアボタンです。
     */
    private BaseButton baseButton1 = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton buttonClose = null;

    /**
     * 実行ボタンです。
     */
    private BaseButton executeButton = null;

    /**
     * 設定対象１パネルです。
     */
    private BasePanel panelInput = null;

    /**
     * 設定対象２パネルです。
     */
    private BasePanel panelInput1 = null;

    /**
     * 入力項目３パネルです。
     */
    private BasePanel panelInput2 = null;

    /**
     * アラーム起動契機パネルです。
     */
    private BasePanel panelInput3 = null;

    /**
     * アラーム解除契機パネルです。
     */
    private BasePanel panelInput4 = null;

    /**
     * 通知時間パネルです。
     */
    private BasePanel panelInput5 = null;

    /**
     * 効果期間パネルです。
     */
    private BasePanel yukoKikanPanel = null;

    /**
     * 効果期間のカレンダパネルです。
     */
    private BasePanel panelInput6 = null;

    /**
     * 通知内容コンボボックスです。
     */
    private BaseComboBox baseComboBox16 = null;

    /**
     * アラーム名称テキストフィールドです。
     */
    private BaseTextField baseTextField = null;

    /**
     * アラーム起動契機の開始ラジオボタンです。
     */
    private BaseRadioButton baseRadiobuttonStart = null;

    /**
     * アラーム起動契機の完了ラジオボタンです。
     */
    private BaseRadioButton baseRadiobuttonStop = null;

    /**
     * アラーム解除の開始ラジオボタンです。
     */
    private BaseRadioButton baseRadiobuttonStart1 = null;

    /**
     * アラーム解除の完了ラジオボタンです。
     */
    private BaseRadioButton baseRadiobuttonStop1 = null;

    /**
     * 後ラジオボタンです。
     */
    private BaseRadioButton baseRadiobuttonAfter = null;

    /**
     * 毎ラジオボタンです。
     */
    private BaseRadioButton baseRadiobuttonDay = null;

    /**
     * 期間設定無しラジオボタンです。
     */
    private BaseRadioButton termSetupNoRadButton = null;

    /**
     * カレンダラジオボタンです。
     */
    private BaseRadioButton calendarRadButton = null;

    /**
     * 開始日時カレンダパネルです。
     */
    private BaseCalendarPanel baseCalendarDialog = null;

    /**
     * 終了日時カレンダパネルです。
     */
    private BaseCalendarPanel baseCalendarDialog1 = null;

    /**
     * 開始日時の日付表示ラベルです。
     */
    private BaseLabel startTextField = null;

    /**
     * 終了日時の日付表示ラベルです。
     */
    private BaseLabel endTextField = null;

    /**
     * 通知時間スピンボタンです。
     */
    private BaseSpinner spinnerHour = null;

    /**
     * 開始日時間スピンボタンです。
     */
    private BaseSpinner spinnerHour1 = null;

    /**
     * 終了日時間スピンボタンです。
     */
    private BaseSpinner spinnerHour2 = null;

    /**
     * 通知時間日時の分スピンボタンです。
     */
    private BaseSpinner spinnerMinute = null;

    /**
     * 開始日時の分スピンボタンです。
     */
    private BaseSpinner spinnerMinute1 = null;

    /**
     * 終了日時の分スピンボタンです。
     */
    private BaseSpinner spinnerMinute2 = null;

    /**
     * 通知時間の時間ラベルです。
     */
    private BaseLabel baseLabelHour = null;

    /**
     * 開始日時の時ラベルです。
     */
    private BaseLabel baseLabelHour1 = null;

    /**
     * 終了日時の時ラベルです。
     */
    private BaseLabel baseLabelHour2 = null;

    /**
     * 通知時間の分ラベルです。
     */
    private BaseLabel baseLabelMinute = null;

    /**
     * 開始日時の分ラベルです。
     */
    private BaseLabel baseLabelMinute1 = null;

    /**
     * 終了日時の分ラベルです。
     */
    private BaseLabel baseLabelMinute2 = null;

    /**
     * 通知端末コンボボックスです。
     */
    private BaseComboBox baseComboBox = null;

    /**
     * エリアコンボボックスです。
     */
    private BaseComboBox baseComboBox2 = null;

    /**
     * 県域コンボボックスです。
     */
    private BaseComboBox baseComboBox3 = null;

    /**
     * サービスセンタコンボボックスです。
     */
    private BaseComboBox baseComboBox4 = null;

    /**
     * ビルコンボボックスです。
     */
    private BaseComboBox baseComboBox5 = null;

    /**
     * フロアコンボボックスです。
     */
    private BaseComboBox baseComboBox6 = null;

    /**
     * 設備・号器コンボボックスです。
     */
    private BaseComboBox baseComboBox7 = null;

    /**
     * 設備群コンボボックスです。
     */
    private BaseComboBox baseComboBox8 = null;

    /**
     * 設備種別群コンボボックスです。
     */
    private BaseComboBox baseComboBox9 = null;

    /**
     * 設備資産管理会社コンボボックスです。
     */
    private BaseComboBox baseComboBox10 = null;

    /**
     * 設定種別コンボボックスです。
     */
    private BaseComboBox baseComboBox11 = null;

    /**
     * 設定項目１コンボボックスです。
     */
    private BaseComboBox baseComboBox12 = null;

    /**
     * 設定項目２コンボボックスです。
     */
    private BaseComboBox baseComboBox13 = null;

    /**
     * 設定項目３コンボボックスです。
     */
    private BaseComboBox baseComboBox14 = null;

    /**
     * 対応進捗コンボボックスです。
     */
    private BaseComboBox baseComboBox15 = null;

    /**
     * 親画面です。
     */
    private SystemAlarmSetupListCL parentFrame = null;

    // CWK2-0055 MA 追加開始
    /**
     * ビル検索画面です。
     */
    private BilSrchCL bilSrchCL = null;
    // CWK2-0055 MA 追加終了

    /**
     * イベント有効・無効フラグです。
     */
    private boolean invalFlg = true;

    /**
     * ビル検索の子画面から遷移パラメータを受けるためのインターフェースです。
     */
    final IBilSrchCallBack callBackBil = this;

    /**
     * ビル検索の子画面から受け取った遷移パラメータです。
     */
    private List delivListBil = null;

    /**
     * Calendarインスタンスです。
     */
    private Calendar gCalendar = Calendar.getInstance();

    /**
     * 対応設備種別CDです。
     */
    private int taiouKindCd = NullValueConstants.INT_NULL;

    /**
     * 設備・号器コンボボックス選択値です。
     */
    private int seleIndex = NullValueConstants.INT_NULL;

    /**
     * 東西端末区分
     */
    private final int opcKbn = Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn());

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SystemAlarmSetupCL.class);

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ダイアログのボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
      // IV-V1-2-1 削除開始
//        dialogAnswer = answer;
//        if ((answer == DialogConstants.YES_OPTION || answer == DialogConstants.OK_OPTION)
//                && endFlg) {
//            // 画面を閉じます。
//            closeActionPerformed();
//        }
      // IV-V1-2-1 削除終了
        endFlg = false;
    }

    /**
     * <p>概 要] 画面終了時に呼ばれます。</p>
     * <p>詳 細] 特にありません。</p>
     * <p>備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
      // IV-V1-2-1 削除開始
//         フレームを破棄します。
//        if (parentFrame != null) {
//            // 所有者を使用可能に設定します。
//            parentFrame.setEnabled(true);
//            // 所有者を最前面に移動します。
//            parentFrame.toFront();
//            parentFrame.receiveParameter(null);
//        }
//        dispose();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(Object newParameter) {
      // IV-V1-2-1 削除開始
//        receiveParameter(null, newParameter);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親画面
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame,
            Object newParameter) {
      // IV-V1-2-1 削除開始
//        parentFrame = (SystemAlarmSetupListCL) newParentFrame;
//        if (newParameter != null) {
//
//            cp = (SystemAlarmSetupCP) newParameter;
//            // 所有者を判定します。
//            if (parentFrame != null) {
//                // 所有者を使用不可能に設定します。
//                parentFrame.setEnabled(false);
//            }
//            getInitData();
//
//            // ボタン不活性解除します。
//            executeButton.setEnabled(true);
//            baseButton.setEnabled(true);
//            baseButton1.setEnabled(true);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param iconifiedFlag フラグです。
     */
    protected SystemAlarmSetupCL(boolean iconifiedFlag) {
        super(iconifiedFlag);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SystemAlarmSetupCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
      // IV-V1-2-1 削除開始
//        // 機能IDを設定します。
//        this.setFunctionId(FUNCTION_ID);
//
//        // タイトルを設定します。
//        this.setTitle("システムアラーム設定");
//
//        // 位置とサイズを設定(VisualEditorでは動的な処理を認識しない為、下記を規約とする)
//        // 実行時及び商用環境にはコメントアウト(VisualEditor編集用)
//        //this.setSize(1020, 680);
//
//        // 実行時及び商用環境ではコメント解除(実行時及び商用環境用)
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1020, 680));
//
//        // コンテントペインを設定します。
//        this.setContentPane(getJContentPane());
//
//        // アラーム解除ラジオボタンをボタングループに設定します。
//        ButtonGroup group = new ButtonGroup();
//        group.add(getBaseRadiobuttonStop1());
//        group.add(getBaseRadiobuttonStart1());
//
//        // 通知時間ラジオボタンをボタングループに設定します。
//        ButtonGroup group2 = new ButtonGroup();
//        group2.add(getBaseRadiobuttonAfter());
//        group2.add(getBaseRadiobuttonDay());
//
//        // 有効期間ラジオボタンをボタングループに設定します。
//        ButtonGroup group3 = new ButtonGroup();
//        group3.add(getTermSetupNoRadButton());
//        group3.add(getCalendarRadButton());
//
//        // 設定項目３のラジオボタンをボタングループに設定します。
//        ButtonGroup group4 = new ButtonGroup();
//        group4.add(getBaseRadiobuttonStart());
//        group4.add(getBaseRadiobuttonStop());
//
//        // エリア～設備種別群コンボボックスを不活性にします。
//        baseComboBox2.setEnabled(false);
//        baseComboBox3.setEnabled(false);
//        baseComboBox4.setEnabled(false);
//        baseComboBox5.setEnabled(false);
//        baseComboBox6.setEnabled(false);
//        baseComboBox7.setEnabled(false);
//        baseComboBox8.setEnabled(false);
//        baseComboBox9.setEnabled(false);
//        baseComboBox10.setEnabled(false);
//
//        // 項目１～項目３コンボボックスを不活性にします。
//        baseComboBox11.setEnabled(false);
//        baseComboBox12.setEnabled(false);
//        baseComboBox13.setEnabled(false);
//        baseComboBox14.setEnabled(false);
//
//        // 実行ボタン不活性にします。
//        executeButton.setEnabled(false);
//        // ビル検索ボタン、クリア不活性にします。
//        baseButton.setEnabled(false);
//        baseButton1.setEnabled(false);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>概 要] サーバから初期データを取得します。</p>
     * <p>詳 細] 特にありません。</p>
     * <p>備 考] 特にありません。</p>
     */
    private void getInitData() {
      // IV-V1-2-1 削除開始
//        // リクエストＢＯを作成します。
//        reqBO = new SystemAlarmSetupReqBO();
//
//        // メッセージIDをセットします。
//        reqBO.setMessageId(MESSAGE_ID);
//        // 全国端末フラグの設定
//        reqBO.setAllAreasClientFlg((ClientCommonInfo.getInstance()).isAllAreasClient());
//
//        // 受け取るCPにOPCコードが設定している場合します。
//        if (cp != null && cp.getWeOpcFlg() != NullValueConstants.INT_NULL) {
//            // 東西ＯＰＣ識別ＣＤをセットします。
//            reqBO.setOpcSbtCd(cp.getWeOpcFlg());
//            // エリア検索範囲ＯＰＣ識別ＣＤをセットします。
//            reqBO.setOpssbtCd(cp.getWeOpcFlg());
//        } else {
//            // 東西ＯＰＣ識別ＣＤをセットします。
//            reqBO.setOpcSbtCd(opcKbn);
//            // エリア検索範囲ＯＰＣ識別ＣＤをセットします。
//            if ((ClientCommonInfo.getInstance()).isAllAreasClient()) {
//                // 全国端末の場合
//                reqBO.setOpssbtCd(opcKbn);
//            }
//        }
//
//        // 処理区分をセットします。
//        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//
//        // 送信元機能名をセットします。
//        reqBO.setSenderFunctionId(FUNCTION_ID);
//        reqBO.setSenderFunctionName(FUNCTION_NAME);
//
//        String srchType = getInitSrchType(reqBO, cp);
//        reqBO.setSrchType(srchType);
//        reqBO.setInitFlg(0);
//
//        // 初期表示処理を非同期で行うスレッドを生成します。
//        endFlg = true;
//
//        // 共通情報の設定
//        setCilentInfo();
//
//        SComEventThread thrd = new SComEventThread(this, reqBO);
//        thrd.start();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>概 要] 検索タイプを取得します。</p>
     * <p>詳 細] 特にありません。</p>
     * <p>備 考] 特にありません。</p>
     * @param req リクエスト
     * @param newCp 画面間パラメータです
     * @return 検索タイプ
     */
    private String getInitSrchType(SystemAlarmSetupReqBO req,
            SystemAlarmSetupCP newCp) {
      // IV-V1-2-1 削除開始
//        // 検索フラグです。
//        String[] srchFlg = {"", "", "", "", "", "", "", "", ""};
//        String srchType = "";
//        for (int i = 0; i < srchFlg.length; i++) {
//            srchFlg[i] = SystemAlarmSetupReqBO.SEARCH_TYPE_0;
//        }
//
//        // ブロック支店CDを設定します。
//        int wkInt = newCp.getSitenCd();
//        req.setSitenCd(wkInt);
//        srchFlg[0] = SystemAlarmSetupReqBO.SEARCH_TYPE_1;
//        if (wkInt != NullValueConstants.INT_NULL) {
//            srchFlg[1] = SystemAlarmSetupReqBO.SEARCH_TYPE_1;
//        }
//
//        // 県域支店CDを設定します。
//        wkInt = newCp.getEigyoCd();
//        if (!srchFlg[1].equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
//            if (wkInt != NullValueConstants.INT_NULL) {
//                req.setEigyoCd(wkInt);
//                srchFlg[2] = SystemAlarmSetupReqBO.SEARCH_TYPE_1;
//            }
//        }
//
//        // サービスセンタCDを設定します。
//        wkInt = newCp.getScCd();
//        if (!srchFlg[2].equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
//            if (wkInt != NullValueConstants.INT_NULL) {
//                req.setScCd(wkInt);
//                srchFlg[3] = SystemAlarmSetupReqBO.SEARCH_TYPE_1;
//            }
//        }
//
//        // ビルIDを設定します。
//        String wkStr = newCp.getBillId();
//        if (!srchFlg[3].equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
//            if (wkStr != null && wkStr.length() > 0) {
//                req.setBillId(wkStr);
//                srchFlg[4] = SystemAlarmSetupReqBO.SEARCH_TYPE_1;
//            }
//        }
//
//        // フロアCDを設定します。
//        wkInt = newCp.getFloorCd();
//        if (!srchFlg[4].equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
//            if (wkInt != NullValueConstants.INT_NULL) {
//                req.setFloorCd(wkInt);
//                srchFlg[5] = SystemAlarmSetupReqBO.SEARCH_TYPE_1;
//            }
//        }
//
//        // 資産管理会社CDを設定します。
//        wkInt = newCp.getSisnkaiCd();
//        // 資産管理会社の検索タイプをセットします。
//        srchFlg[6] = SystemAlarmSetupReqBO.SEARCH_TYPE_1;
//        if (wkInt != NullValueConstants.INT_NULL) {
//            req.setSisnkaiCd(wkInt);
//        }
//
//        // 設備群CDを設定します。
//        wkInt = newCp.getSotignCd();
//        // 設備群の検索タイプをセットします。
//        srchFlg[7] = SystemAlarmSetupReqBO.SEARCH_TYPE_1;
//        if (wkInt != NullValueConstants.INT_NULL) {
//            req.setSotignCd(wkInt);
//            srchFlg[8] = SystemAlarmSetupReqBO.SEARCH_TYPE_1;
//        }
//
//        // 設備種別群CDを設定します。
//        wkInt = newCp.getSotisbtCd();
//        if (wkInt != NullValueConstants.INT_NULL) {
//            req.setSotisbtCd(wkInt);
//        }
//
//        // 設備IDを設定します。
//        wkStr = newCp.getSotiId();
//        if (!srchFlg[5].equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
//            if (wkStr != null) {
//                req.setSotiId(wkStr);
//                // 資産管理会社の検索タイプをセットします。
//                srchFlg[6] = SystemAlarmSetupReqBO.SEARCH_TYPE_2;
//                // 設備群の検索タイプをセットします。
//                srchFlg[7] = SystemAlarmSetupReqBO.SEARCH_TYPE_2;
//            }
//        }
//
//        // 検索タイプを生成します。
//        for (int j = 0; j < srchFlg.length; j++) {
//            srchType = srchType + srchFlg[j];
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return srchType;
          return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概要]サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param message メッセージ。
     */
    public void receiveMessage(ICsMessage message) {
      // IV-V1-2-1 削除開始
//        if (message.getMessageId().equals(MESSAGE_ID)) {
//
//            resultBo = (SystemAlarmSetupResBO) message;
//
//            if (MHH.isDebug()) {
//                MHH.debug("SystemAlarmSetupResBO = " + resultBo);
//            }
//
//            if (resultBo.isProcessResultError()) {
//                if (resultBo.getProcessResult().equals(ProcessResultConstants.ERROR)) {
//                    // 登録済みエラーの場合は、画面を終了しません。
//                    if (resultBo.getDialogMessageId().equals(TOUROKU_ZUMI)) {
//                        endFlg = false;
//                    } else {
//                        endFlg = true;
//                    }
//                    return;
//                }
//            }
//
//            // ダイヤログボックスの終了フラグ初期値に設定します。
//            endFlg = false;
//
//            // 更新系か、画面表示系か判断します。
//            int desType = reqBO.getDesisionType();
//            if (desType == AbstractSupportRequestMsgBO.DESISION_TYPE_P_1) {
//                String srchType = reqBO.getSrchType();
//                int initFlg = reqBO.getInitFlg();
//                if (initFlg == 0) {
//                    // 初期結果退避します。
//                    initResultBo = resultBo;
//                }
//                // 画面表示します。
//                doDisplay(srchType);
//            } else {
//                // 更新処理の場合は画面を閉じます。
//                closeActionPerformed();
//            }
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面表示（検索条件）を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param srchType 検索種別
     */
    private void doDisplay(String srchType) {
      // IV-V1-2-1 削除開始
//        // 検索種別を取得します。
//        String sitenFlg = srchType.substring(0, 1);
//        String eigyoFlg = srchType.substring(1, 2);
//        String scFlg = srchType.substring(2, 3);
//        String billFlg = srchType.substring(3, 4);
//        String floorFlg = srchType.substring(4, 5);
//        String setubiFlg = srchType.substring(5, 6);
//        String sisanFlg = srchType.substring(6, 7);
//        String sotiGnFlg = srchType.substring(7, 8);
//        String sotiKndGnFlg = srchType.substring(8, 9);
//
//        // イベントを無効にします。
//        invalFlg = true;
//        String selCode = "";
//        boolean oyaFlg = false;
//
//        // エリアコンボボックスを設定します。
//        if (!sitenFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
//            selCode = "";
//            if (reqBO.getSitenCd() != NullValueConstants.INT_NULL) {
//                selCode = Integer.toString(reqBO.getSitenCd());
//            }
//            setComboboxList(baseComboBox2, resultBo.getAreaResultList(),
//                    SystemAlarmSetupResBO.SITEN_NM,
//                    SystemAlarmSetupResBO.SITEN_CD, selCode,
//                    SystemAlarmSetupResBO.OPSSBT_CD);
//        }
//        oyaFlg = (baseComboBox2.getSelectedIndex() > 0);
//
//        // 県域コンボボックスを設定します。
//        if (oyaFlg && !eigyoFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
//            selCode = "";
//            if (reqBO.getEigyoCd() != NullValueConstants.INT_NULL) {
//                selCode = Integer.toString(reqBO.getEigyoCd());
//            }
//            setComboboxList(baseComboBox3, resultBo.getPreRegResultList(),
//                    SystemAlarmSetupResBO.EIGYO_NM,
//                    SystemAlarmSetupResBO.EIGYO_CD, selCode);
//        }
//        oyaFlg = (baseComboBox3.getSelectedIndex() > 0);
//
//        // サービスセンタコンボボックスを設定します。
//        if (oyaFlg && !scFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
//            selCode = "";
//            if (reqBO.getScCd() != NullValueConstants.INT_NULL) {
//                selCode = Integer.toString(reqBO.getScCd());
//            }
//            setComboboxList(baseComboBox4, resultBo.getServCntResultList(),
//                    SystemAlarmSetupResBO.SC_NM, SystemAlarmSetupResBO.SC_CD,
//                    selCode);
//        }
//        oyaFlg = (baseComboBox4.getSelectedIndex() > 0);
//
//        // ビルコンボボックスを設定します。
//        if (oyaFlg && !billFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
//            selCode = "";
//            if (reqBO.getBillId() != null) {
//                selCode = reqBO.getBillId();
//            }
//            setComboboxList(baseComboBox5, resultBo.getBilResultList(),
//                    SystemAlarmSetupResBO.BILL_NM,
//                    SystemAlarmSetupResBO.BILL_ID, selCode);
//        }
//        oyaFlg = (baseComboBox5.getSelectedIndex() > 0);
//
//        // フロアコンボボックスを設定します。
//        if (oyaFlg && !floorFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
//            selCode = "";
//            if (reqBO.getFloorCd() != NullValueConstants.INT_NULL) {
//                selCode = Integer.toString(reqBO.getFloorCd());
//            }
//            setComboboxList(baseComboBox6, resultBo.getFloorResultList(),
//                    SystemAlarmSetupResBO.FLOOR_NM,
//                    SystemAlarmSetupResBO.FLOOR_CD, selCode);
//        }
//        oyaFlg = (baseComboBox6.getSelectedIndex() > 0);
//
//        // 設備・号器コンボボックスを設定します。
//        if (oyaFlg && !setubiFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
//            selCode = "";
//            if (reqBO.getSotiId() != null) {
//                selCode = reqBO.getSotiId().trim();
//            }
//            setComboboxList(baseComboBox7, resultBo.getSetubiResultList(),
//                    SystemAlarmSetupResBO.SOTI_GOKI,
//                    SystemAlarmSetupResBO.SOTI_ID, selCode,
//                    SystemAlarmSetupResBO.TAIOU_SOTI_SHUBETU_CODE);
//        }
//
//        // 資産管理会社コンボボックスを設定します。
//        if (!sisanFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
//            selCode = "";
//            if (reqBO.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//                selCode = Integer.toString(reqBO.getSisnkaiCd());
//            }
//            setComboboxList(baseComboBox10, resultBo.getMngCompResultList(),
//                    SystemAlarmSetupResBO.SISNKAI_NM,
//                    SystemAlarmSetupResBO.SISNKAI_CD, selCode);
//        }
//
//        // 設備群コンボボックスを設定します。
//        if (!sotiGnFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
//            selCode = "";
//            if (reqBO.getSotignCd() != NullValueConstants.INT_NULL) {
//                selCode = Integer.toString(reqBO.getSotignCd());
//            }
//            setComboboxList(baseComboBox8, resultBo.getEquiGroupResultList(),
//                    SystemAlarmSetupResBO.SOTIGN_NM,
//                    SystemAlarmSetupResBO.SOTIGN_CD, selCode);
//        }
//
//        // 設備種別群コンボボックスを設定します。
//        if (!sotiKndGnFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
//            selCode = "";
//            if (reqBO.getSotisbtCd() != NullValueConstants.INT_NULL) {
//                selCode = Integer.toString(reqBO.getSotisbtCd());
//            }
//            setComboboxList(baseComboBox9,
//                    resultBo.getEquiKndGroupResultList(),
//                    SystemAlarmSetupResBO.SOTISBT_NM,
//                    SystemAlarmSetupResBO.SOTISBT_CD, selCode);
//        }
//
//        // 初期表示のみ、下記のコンボボックスを作成します。
//        int initFlg = reqBO.getInitFlg();
//        if (initFlg == 0) {
//            // 通知端末を設定します。
//            selCode = "";
//            if (cp.getTermTuchi() != NullValueConstants.INT_NULL) {
//                selCode = Integer.toString(cp.getTermTuchi());
//            }
//            setComboboxList(baseComboBox, resultBo.getTermIdResultList(),
//                    SystemAlarmSetupResBO.NM, SystemAlarmSetupResBO.CD, selCode);
//
//            // 進捗状況区分CD(解除)を設定します。
//            selCode = "";
//            if (cp.getSincyokuECd() != NullValueConstants.INT_NULL) {
//                selCode = Integer.toString(cp.getSincyokuECd());
//            }
//            setComboboxList(baseComboBox15, resultBo
//                    .getTaiouSyintyokuResultList(), SystemAlarmSetupResBO.NM,
//                    SystemAlarmSetupResBO.CD, selCode);
//
//            // 開始・完了フラグ(解除)を設定します。
//            if (cp.getStEdEFlg() != NullValueConstants.INT_NULL) {
//                if (cp.getStEdEFlg() == AlmStEdFlgConstants.FLG_KAISHI) {
//                    baseRadiobuttonStart1.setSelected(true);
//                    baseRadiobuttonStop1.setSelected(false);
//                } else {
//                    baseRadiobuttonStart1.setSelected(false);
//                    baseRadiobuttonStop1.setSelected(true);
//                }
//            }
//
//            // 通知時間を設定します。
//            String wkstr = "";
//            wkstr = cp.getTuchiIntval();
//            if (wkstr != null && wkstr.length() > 0) {
//                spinnerHour.setValue(new Integer(wkstr.substring(0, 2)));
//                spinnerMinute.setValue(new Integer(wkstr.substring(2, 4)));
//            }
//
//            // 繰り返し有効時間フラグ(通知時間)を設定します。
//            if (cp.getOrikaeFlg() != NullValueConstants.INT_NULL) {
//                if (cp.getOrikaeFlg() == AlmStEdFlgConstants.FLG_KAISHI) {
//                    baseRadiobuttonAfter.setSelected(true);
//                    baseRadiobuttonDay.setSelected(false);
//                } else {
//                    baseRadiobuttonAfter.setSelected(false);
//                    baseRadiobuttonDay.setSelected(true);
//                }
//            }
//
//            // 設定種別を設定します。
//            selCode = "";
//            if (cp.getAlmKidoFlg() != NullValueConstants.INT_NULL) {
//                selCode = Integer.toString(cp.getAlmKidoFlg());
//            }
//            setComboboxList(baseComboBox11, resultBo
//                    .getSeteiSyubetuResultList(), SystemAlarmSetupResBO.NM,
//                    SystemAlarmSetupResBO.CD, selCode);
//
//            // 設定項目１から３を設定します。
//            String code = "";
//            int intCode = NullValueConstants.INT_NULL;
//            if (baseComboBox11.getSelectedIndex() > 0) {
//                code = baseComboBox11.getSelectedCode();
//            }
//            // 設定種別の種類によって、設定項目１から３の内容が違います。
//            if (code != null && code.length() > 0) {
//                intCode = Integer.parseInt(code);
//            }
//
//            if (intCode == AlmKidoFlgConstants.FLG_KEHO) {
//                // 警報種別CDを設定します。
//                selCode = "";
//                if (cp.getKeihousbtCd() != NullValueConstants.INT_NULL) {
//                    selCode = Integer.toString(cp.getKeihousbtCd());
//                }
//                setComboboxList(baseComboBox12, resultBo
//                        .getSetItem11ResultList(), SystemAlarmSetupResBO.NM,
//                        SystemAlarmSetupResBO.CD, selCode);
//
//                // 警報内容CDを設定します。
//                selCode = "";
//                if (cp.getKeihouCd() != NullValueConstants.INT_NULL) {
//                    selCode = Integer.toString(cp.getKeihouCd());
//                }
//                setComboboxList(baseComboBox13, resultBo
//                        .getSetItem21ResultList(), SystemAlarmSetupResBO.NM,
//                        SystemAlarmSetupResBO.CD, selCode);
//
//                // 設定項目３を設定します。
//                baseComboBox14.setEnabled(false);
//                // 開始・終了フラグを設定します。
//                baseRadiobuttonStart.setSelected(false);
//                baseRadiobuttonStop.setSelected(false);
//                baseRadiobuttonStart.setEnabled(false);
//                baseRadiobuttonStop.setEnabled(false);
//            } else if (intCode == AlmKidoFlgConstants.FLG_KEISOKU) {
//                // 警報種別CDを設定します。
//                selCode = "";
//                if (cp.getKeihousbtCd() != NullValueConstants.INT_NULL) {
//                    selCode = Integer.toString(cp.getKeihousbtCd());
//                }
//                setComboboxList(baseComboBox12, resultBo
//                        .getSetItem11ResultList(), SystemAlarmSetupResBO.NM,
//                        SystemAlarmSetupResBO.CD, selCode);
//
//                // 計測内容CDを設定します。
//                selCode = "";
//                if (cp.getKeihouCd() != NullValueConstants.INT_NULL) {
//                    selCode = Integer.toString(cp.getKeihouCd());
//                }
//                setComboboxList(baseComboBox13, resultBo
//                        .getSetItem22ResultList(), SystemAlarmSetupResBO.NM,
//                        SystemAlarmSetupResBO.CD, selCode);
//
//                // 警報識別詳細CDを設定します。
//                selCode = "";
//                if (cp.getKeihoSistCd() != NullValueConstants.INT_NULL) {
//                    selCode = Integer.toString(cp.getKeihoSistCd());
//                }
//                setComboboxList(baseComboBox14, resultBo
//                        .getSetItem3ResultList(), SystemAlarmSetupResBO.NM,
//                        SystemAlarmSetupResBO.CD, selCode);
//
//                // 開始・終了フラグを設定します。
//                baseRadiobuttonStart.setSelected(false);
//                baseRadiobuttonStop.setSelected(false);
//                baseRadiobuttonStart.setEnabled(false);
//                baseRadiobuttonStop.setEnabled(false);
//            } else if (intCode == AlmKidoFlgConstants.FLG_MAKRO) {
//                // 警報種別CDを設定します。
//                selCode = "";
//                if (cp.getKeihousbtCd() != NullValueConstants.INT_NULL) {
//                    selCode = Integer.toString(cp.getKeihousbtCd());
//                }
//                setComboboxList(baseComboBox12, resultBo
//                        .getSetItem11ResultList(), SystemAlarmSetupResBO.NM,
//                        SystemAlarmSetupResBO.CD, selCode);
//
//                // 警報内容CD（マクロ）を設定します。
//                selCode = "";
//                if (cp.getKeihouCd() != NullValueConstants.INT_NULL) {
//                    selCode = Integer.toString(cp.getKeihouCd());
//                }
//                setComboboxList(baseComboBox13, resultBo
//                        .getSetItem23ResultList(), SystemAlarmSetupResBO.NM,
//                        SystemAlarmSetupResBO.CD, selCode);
//
//                // 設定項目３を設定します。
//                baseComboBox14.setEnabled(false);
//                // 開始・終了フラグを設定します。
//                baseRadiobuttonStart.setSelected(false);
//                baseRadiobuttonStop.setSelected(false);
//                baseRadiobuttonStart.setEnabled(false);
//                baseRadiobuttonStop.setEnabled(false);
//
//            } else if (intCode == AlmKidoFlgConstants.FLG_TAIYO) {
//                // 進捗状況区分CD(起動)を設定します。
//                selCode = "";
//                if (cp.getSincyokuSCd() != NullValueConstants.INT_NULL) {
//                    selCode = Integer.toString(cp.getSincyokuSCd());
//                }
//                setComboboxList(baseComboBox12, resultBo
//                        .getSetItem14ResultList(), SystemAlarmSetupResBO.NM,
//                        SystemAlarmSetupResBO.CD, selCode);
//
//                // 開始･完了フラグ(起動)を設定します。
//                baseRadiobuttonStart.setEnabled(true);
//                baseRadiobuttonStop.setEnabled(true);
//
//                // 進捗状況区分ＣＤ（起動）が3(駆付け)または4(修理・措置)
//                if (cp.getSincyokuSCd() == KAKETUKE || cp.getSincyokuSCd() == SYUURI) {
//                    if (cp.getStEdSFlg() != NullValueConstants.INT_NULL) {
//                        if (cp.getStEdSFlg() == AlmStEdFlgConstants.FLG_KAISHI) {
//                            baseRadiobuttonStart.setSelected(true);
//                            baseRadiobuttonStop.setSelected(false);
//                        } else {
//                            baseRadiobuttonStart.setSelected(false);
//                            baseRadiobuttonStop.setSelected(true);
//                        }
//                    }
//                } else {
//                    combItem1ChangeActionPerformed();
//                }
//
//                // 設定項目２、３不活性を設定します。
//                baseComboBox13.setEnabled(false);
//                baseComboBox14.setEnabled(false);
//            }
//
//            // 有効期間の設定を設定します。
//            Timestamp fromTime = cp.getYukoFromMdt();
//            Timestamp endTime = cp.getYukoEndMdt();
//            if (fromTime != null && endTime != null) {
//
//                gCalendar.setTime(fromTime);
//                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
//
//                // 開始日時（年月日）を設定します。
//                baseCalendarDialog.setDate(dateFormat.format(fromTime));
//
//                // 開始日時（時）を設定します。
//                spinnerHour1.setValue(new Integer(gCalendar
//                        .get(Calendar.HOUR_OF_DAY)));
//                // 開始日時（分）を設定します。
//                spinnerMinute1.setValue(new Integer(gCalendar
//                        .get(Calendar.MINUTE)));
//
//                // 終了日時（年月日）を設定します。
//                gCalendar.setTime(endTime);
//                baseCalendarDialog1.setDate(dateFormat.format(endTime));
//
//                // 終了日時（時）を設定します。
//                spinnerHour2.setValue(new Integer(gCalendar
//                        .get(Calendar.HOUR_OF_DAY)));
//                // 終了日時（分）を設定します。
//                spinnerMinute2.setValue(new Integer(gCalendar
//                        .get(Calendar.MINUTE)));
//
//                termSetupNoRadButton.setSelected(false);
//                calendarRadButton.setSelected(true);
//            } else {
//                // 有効期間を不活性に設定します。
//                baseCalendarDialog.getCalendarBtn().setEnabled(false);
//                baseCalendarDialog.getDateTxtFld().setEnabled(false);
//                spinnerHour1.setEnabled(false);
//                spinnerMinute1.setEnabled(false);
//                baseCalendarDialog1.getCalendarBtn().setEnabled(false);
//                baseCalendarDialog1.getDateTxtFld().setEnabled(false);
//                spinnerHour2.setEnabled(false);
//                spinnerMinute2.setEnabled(false);
//
//                termSetupNoRadButton.setSelected(true);
//                calendarRadButton.setSelected(false);
//            }
//
//            // アラーム名称の設定を設定します。
//            baseTextField.setText(cp.getAlmNm());
//
//            // 通知内容の設定を設定します。
//            setCombNoticeInfo(cp.getTuchiNm());
//
//            // 実行ボタンの活性判定します。
//            changeExecuteBtnState();
//        }
//
//        // 現在資産管理会社、設備群の対応装置種別CDを設定します。
//        int sotiIdx = baseComboBox7.getSelectedIndex();
//        // 設備・号器が変更されたかを判断する為の変数に変更値を設定する。
//        seleIndex = sotiIdx;
//        if (sotiIdx > 0) {
//            String code = baseComboBox7.getSelectedCode();
//            taiouKindCd = Integer.parseInt(code.substring(0, 1));
//            if (baseComboBox10.getSelectedIndex() == 0
//                    && (resultBo.getMngCompResultList() != null
//                        && resultBo.getMngCompResultList().size() == 1)) {
//                baseComboBox10.setSelectedIndex(1);
//            }
//
//        } else {
//            taiouKindCd = NullValueConstants.INT_NULL;
//        }
//
//        invalFlg = false;
//
//        // イベント有効後に設定
//        if (baseComboBox8.getSelectedIndex() == 0
//                && taiouKindCd == SystemAlarmSetupReqBO.TAIOU_SOUTI_SHUBETU_EQUIP
//                && resultBo.getEquiGroupResultList().size() == 1) {
//            baseComboBox8.setSelectedIndex(1);
//        }
//        setEquipmentsGroupEnable();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 通知内容ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知内容ラベル
     */
    private BaseLabel getLabel21() {
      // IV-V1-2-1 削除開始
//        if (baseLabel21 == null) {
//            baseLabel21 = new BaseLabel();
//            baseLabel21.setBounds(12, 533, 72, 25);
//            baseLabel21.setText("通知内容：");
//            Font font = new Font(baseLabel21.getFont().getFontName(),
//                    Font.BOLD, baseLabel21.getFont().getSize() + 1);
//            baseLabel21.setFont(font);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabel21;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] コンテントペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンテントペイン
     */
    private BasePanel getJContentPane() {

      // IV-V1-2-1 削除開始
//        if (baseContentPane == null) {
//            baseContentPane = new BasePanel();
//            baseContentPane.setLayout(null);
//            baseContentPane.setSize(966, 788);
//
//            baseContentPane.add(getBaseLabel(), null);
//            baseContentPane.add(getBaseLabel1(), null);
//            baseContentPane.add(getPanelInput(), null);
//            baseContentPane.add(getPanelInput1(), null);
//            baseContentPane.add(getPanelInput2(), null);
//            baseContentPane.add(getPanelInput3(), null);
//            baseContentPane.add(getPanelInput4(), null);
//            baseContentPane.add(getPanelInput5(), null);
//            baseContentPane.add(getYukoKikanPanel(), null);
//            baseContentPane.add(getBaseComboBox16(), null);
//            baseContentPane.add(getBaseTextField(), null);
//            baseContentPane.add(getComboBox(), null);
//            baseContentPane.add(getButtonClose(), null);
//            baseContentPane.add(getExecuteButton(), null);
//
//            baseContentPane.add(getLabel21(), null);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseContentPane;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 必須項目が入力されているかチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 必須項目入力済みの場合にtrue
     */
    private boolean checkRequireInput() {
      // IV-V1-2-1 削除開始
//        // インスタンスチェック
//        if (baseTextField == null
//                || baseComboBox == null
//                || baseComboBox11 == null
//                || baseComboBox12 == null
//                ) {
//            return false;
//        }
//
//        // 入力チェックをします。
//        // アラーム名称の必須チェックをします。
//        String wkStr = baseTextField.getText();
//        if (wkStr == null || StringUtil.rtrim(wkStr).length() <= 0) {
//            return false;
//        }
//
//        // 通知端末の必須チェックをします。
//        int selIdx = baseComboBox.getSelectedIndex();
//        if (selIdx <= 0) {
//            return false;
//        }
//
//        // 設定種別の必須チェックをします。
//        selIdx = baseComboBox11.getSelectedIndex();
//        if (selIdx <= 0) {
//            return false;
//        }
//
//        // 設定種別が対応進捗、かつ対応進捗区分が選択されている場合、開始・完了フラグが必須です。
//        int sbtCd = Integer.parseInt(baseComboBox11.getSelectedCode());
//        if (sbtCd == AlmKidoFlgConstants.FLG_TAIYO) {
//            selIdx = baseComboBox12.getSelectedIndex();
//            if (selIdx > 0 && !baseRadiobuttonStart.isSelected()
//                    && !baseRadiobuttonStop.isSelected()) {
//                return false;
//            }
//        }
//
//        // 有効期間の関連チェックをします。
//        // BaseCalendarPanel の性能上できないのでチェックしません。
      // IV-V1-2-1 削除終了
        return true;
    }

    /**
     * <p>[概 要] 入力チェックし、実行ボタンの活性変更をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void changeExecuteBtnState() {
      // IV-V1-2-1 削除開始
//        if (executeButton != null) {
//            executeButton.setEnabled(checkRequireInput());
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 設定項目２のコンポーネントの活性変更をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setEquipmentsGroupEnable() {
      // IV-V1-2-1 削除開始
//        setCmb8Enable();
//        setCmb9Enable();
//        setCmb10Enable();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 設備群の編集モードを変更します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setCmb8Enable() {
      // IV-V1-2-1 削除開始
//        if (baseComboBox7 == null || baseComboBox8 == null) {
//            return;
//        }
//
//        // 選択の余地がない場合falseとします。
//        int selIdx = baseComboBox7.getSelectedIndex();
//        if (selIdx > 0) {
//            selIdx = baseComboBox8.getSelectedIndex();
//            int itemCount = baseComboBox8.getItemCount();
//            if (itemCount <= 2 && selIdx == 1) {
//                baseComboBox8.setEnabled(false);
//                return;
//            }
//        }
//        baseComboBox8.setEnabled(true);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 設備種別群の編集モードを変更します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setCmb9Enable() {
      // IV-V1-2-1 削除開始
//        if (baseComboBox8 == null || baseComboBox9 == null) {
//            return;
//        }
//
//        // 設備群未選択の場合falseとします。
//        int selIdx = baseComboBox8.getSelectedIndex();
//        if (selIdx <= 0) {
//            baseComboBox9.setEnabled(false);
//            return;
//        }
//        baseComboBox9.setEnabled(true);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 設備資産管理会社の編集モードを変更します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setCmb10Enable() {
      // IV-V1-2-1 削除開始
//        if (baseComboBox7 == null || baseComboBox10 == null) {
//            return;
//        }
//
//        // 選択の余地がない場合falseとします。
//        int selIdx = baseComboBox7.getSelectedIndex();
//        if (selIdx > 0) {
//            selIdx = baseComboBox10.getSelectedIndex();
//            int itemCount = baseComboBox10.getItemCount();
//            if (itemCount <= 2 && selIdx == 1) {
//                baseComboBox10.setEnabled(false);
//                return;
//            }
//        }
//        baseComboBox10.setEnabled(true);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] アラーム名称ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム名称ラベル
     */
    private BaseLabel getBaseLabel() {
      // IV-V1-2-1 削除開始
//        if (baseLabel == null) {
//            baseLabel = new BaseLabel();
//            baseLabel.setText("アラーム名称：");
//            baseLabel.setBounds(12, 12, 100, 25);
//            Font font = new Font(baseLabel.getFont().getFontName(), Font.BOLD,
//                    baseLabel.getFont().getSize() + 1);
//            baseLabel.setFont(font);
//
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabel;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 通知端末ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知端末ラベル
     */
    private BaseLabel getBaseLabel1() {
      // IV-V1-2-1 削除開始
//        if (baseLabel1 == null) {
//            baseLabel1 = new BaseLabel();
//            baseLabel1.setText("通知端末：");
//            baseLabel1.setBounds(312, 12, 72, 25);
//            Font font = new Font(baseLabel1.getFont().getFontName(), Font.BOLD,
//                    baseLabel1.getFont().getSize() + 1);
//            baseLabel1.setFont(font);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabel1;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getButtonClose() {

      // IV-V1-2-1 削除開始
//        if (buttonClose == null) {
//            buttonClose = new BaseButton();
//            buttonClose.setText("閉じる");
//            buttonClose.setLocation(896, 615);
//            buttonClose.addActionListener(new CloseButtonActionAdapter(this));
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return buttonClose;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 実行ボタン押下時のアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void executeActionPerformed(ActionEvent event) {
      // IV-V1-2-1 削除開始
//        // 入力チェックをします。
//        // アラーム名称の必須チェックをします。
//        String wkStr = baseTextField.getText();
//        if (wkStr == null || wkStr.trim().length() <= 0) {
//            // 確認メッセージを表示します。
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            dialog = BaseDialog.createDialog(this, this.getTitle(), sdf
//                    .format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_WARNING, INPUT_REQUIRED_ERROR,
//                    new String[] {"アラーム名称"});
//            endFlg = false;
//
//            // ダイアログを表示します。
//            dialog.showDialog();
//            return;
//        }
//
//        // 通知端末の必須チェックをします。
//        int selIdx = baseComboBox.getSelectedIndex();
//
//        if (selIdx <= 0) {
//            // 確認メッセージを表示します。
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            dialog = BaseDialog.createDialog(this, this.getTitle(), sdf
//                    .format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_WARNING, INPUT_REQUIRED_ERROR,
//                    new String[] {"通知端末"});
//            endFlg = false;
//
//            // ダイアログを表示します。
//            dialog.showDialog();
//            return;
//        }
//
//        // フロア選択時に、設備・号器の必須チェックをします。
//        selIdx = baseComboBox6.getSelectedIndex();
//        if (selIdx > 0) {
//            selIdx = baseComboBox7.getSelectedIndex();
//            if (selIdx <= 0) {
//                // メッセージを表示します。
//                SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//                dialog = BaseDialog
//                        .createDialog(this, this.getTitle(), sdf
//                                .format(new Date()),
//                                DialogConstants.BUTTON_KIND_OK,
//                                DialogConstants.MESSAGE_KIND_WARNING,
//                                FLR_EQU_REQUIRED_ERROR);
//                endFlg = false;
//                // ダイアログを表示します。
//                dialog.showDialog();
//                return;
//            }
//        }
//
//        // 設定種別の必須チェックをします。
//        selIdx = baseComboBox11.getSelectedIndex();
//        if (selIdx <= 0) {
//            // 確認メッセージを表示します。
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            dialog = BaseDialog.createDialog(this, this.getTitle(), sdf
//                    .format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_WARNING, INPUT_REQUIRED_ERROR,
//                    new String[] {"設定種別"});
//            endFlg = false;
//
//            // ダイアログを表示します。
//            dialog.showDialog();
//            return;
//        }
//
//        // 設定種別および設定項目のコードを取得します。（下記必須処理時に利用）
//        int sbtCd = Integer.parseInt(baseComboBox11.getSelectedCode()); // 設定種別
//        int item1Index = baseComboBox12.getSelectedIndex();             // 設定項目１
//        int item2Index = baseComboBox13.getSelectedIndex();             // 設定項目２
//        int item3Index = baseComboBox14.getSelectedIndex();             // 設定項目３
//
//        // 設定種別が警報種別で、設定項目１、設定項目２にパラメータが設定されていない場合
//        // 設定種別が計測しきい値で、設定項目１、設定項目２、設定項目３にパラメータが設定されていない場合
//        // 設定種別がマクロ警報で、設定項目１、設定項目２にパラメータが設定されていない場合
//        // 設定種別が対応進捗で、設定項目１パラメータが設定されていない、開始完了ラジオボタンが設定されていない場合
//        if (sbtCd == AlmKidoFlgConstants.FLG_KEHO && (item1Index <= 0 || item2Index <= 0)
//         || sbtCd == AlmKidoFlgConstants.FLG_KEISOKU && (item1Index <= 0 || item2Index <= 0 || item3Index <= 0)
//         || sbtCd == AlmKidoFlgConstants.FLG_MAKRO && (item1Index <= 0 || item2Index <= 0)
//         || sbtCd == AlmKidoFlgConstants.FLG_TAIYO
//         && (item1Index <= 0 || (!baseRadiobuttonStart.isSelected() && !baseRadiobuttonStop.isSelected()))) {
//            // メッセージを表示します。
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            dialog = BaseDialog
//                    .createDialog(this, this.getTitle(), sdf
//                            .format(new Date()),
//                            DialogConstants.BUTTON_KIND_OK,
//                            DialogConstants.MESSAGE_KIND_WARNING,
//                            NOT_ITEM_REQUIRED_ERROR);
//            endFlg = false;
//            // ダイアログを表示します。
//            dialog.showDialog();
//            return;
//        }
//
//        // 設定種別が対応進捗、かつ対応進捗区分が選択されている場合、開始・完了フラグが必須です。
////        int sbtCd = Integer.parseInt(baseComboBox11.getSelectedCode());
//        if (sbtCd == AlmKidoFlgConstants.FLG_TAIYO) {
//            selIdx = baseComboBox12.getSelectedIndex();
//            if (selIdx > 0 && !baseRadiobuttonStart.isSelected()
//                    && !baseRadiobuttonStop.isSelected()) {
//                // 確認メッセージを表示します。
//                SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//                dialog = BaseDialog.createDialog(this, this.getTitle(), sdf
//                        .format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                        DialogConstants.MESSAGE_KIND_WARNING,
//                        START_END_REQUIRED_ERROR);
//                endFlg = false;
//                // ダイアログを表示します。
//                dialog.showDialog();
//                return;
//            }
//        }
//
//        // 対応進捗（解除）が選択されている場合、開始・完了フラグが必須です。
//        selIdx = baseComboBox15.getSelectedIndex();
//        if (selIdx > 0 && !baseRadiobuttonStart1.isSelected()
//                && !baseRadiobuttonStop1.isSelected()) {
//            // 確認メッセージを表示します。
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            dialog = BaseDialog.createDialog(this, this.getTitle(), sdf
//                    .format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_WARNING,
//                    START_END_REQUIRED_ERROR);
//            endFlg = false;
//            // ダイアログを表示します。
//            dialog.showDialog();
//            return;
//        }
//
//        // 通知時間の必須チェックをします。
//        int noticeHour = ((Integer) spinnerHour.getValue()).intValue();
//        int noticeMinute = ((Integer) spinnerMinute.getValue()).intValue();
//        if (noticeMinute <= 0 && noticeHour <= 0) {
//            // 確認メッセージを表示します。
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            dialog = BaseDialog.createDialog(this, this.getTitle(), sdf
//                    .format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_WARNING, INPUT_REQUIRED_ERROR,
//                    new String[] {"通知時間"});
//            endFlg = false;
//
//            // ダイアログを表示します。
//            dialog.showDialog();
//            return;
//        }
//
//        // 通知時間の入力制限チェックをします。
//        if (noticeMinute > 0 && noticeHour == 24) {
//            // 確認メッセージを表示します。
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            dialog = BaseDialog.createDialog(this, this.getTitle(), sdf
//                    .format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_WARNING, INTVAL_OVER_ERROR,
//                    new String[] {"通知時間"});
//            endFlg = false;
//
//            // ダイアログを表示します。
//            dialog.showDialog();
//            return;
//        }
//
//        // 通知頻度の必須チェックをします。
//        if (!baseRadiobuttonAfter.isSelected()
//                && !baseRadiobuttonDay.isSelected()) {
//            // 確認メッセージを表示します。
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            dialog = BaseDialog.createDialog(this, this.getTitle(), sdf
//                    .format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_WARNING, INTVAL_REQUIRED_ERROR);
//            endFlg = false;
//
//            // ダイアログを表示します。
//            dialog.showDialog();
//            return;
//        }
//
//        // 有効期間の関連チェックをします。
//        String startTime = baseCalendarDialog.getDate();
//        String endTime = baseCalendarDialog1.getDate();
//        Timestamp startMdt = null;
//        Timestamp endMdt = null;
//
//        if (calendarRadButton.isSelected()) {
//            if (startTime == null || startTime.length() <= 0) {
//                // 確認メッセージを表示します。
//                SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//                dialog = BaseDialog.createDialog(this, this.getTitle(), sdf
//                        .format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                        DialogConstants.MESSAGE_KIND_WARNING,
//                        INPUT_REQUIRED_ERROR, new String[] {"開始日時"});
//                endFlg = false;
//
//                // ダイアログを表示します。
//                dialog.showDialog();
//                return;
//            }
//            if (endTime == null || endTime.length() <= 0) {
//                // 確認メッセージを表示します。
//                SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//                dialog = BaseDialog.createDialog(this, this.getTitle(), sdf
//                        .format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                        DialogConstants.MESSAGE_KIND_WARNING,
//                        INPUT_REQUIRED_ERROR, new String[] {"終了日時"});
//                endFlg = false;
//
//                // ダイアログを表示します。
//                dialog.showDialog();
//                return;
//            }
//
//            // 開始日時を取得します。
//            gCalendar.set(Integer.parseInt(startTime.substring(0, 4)), Integer
//                    .parseInt(startTime.substring(5, 7)) - 1, Integer
//                    .parseInt(startTime.substring(8, 10)),
//                    ((Integer) spinnerHour1.getValue()).intValue(),
//                    ((Integer) spinnerMinute1.getValue()).intValue(), 0);
//            startMdt = new Timestamp(gCalendar.getTimeInMillis());
//
//            // 終了日時を取得します。
//            gCalendar.set(Integer.parseInt(endTime.substring(0, 4)), Integer
//                    .parseInt(endTime.substring(5, 7)) - 1, Integer
//                    .parseInt(endTime.substring(8, 10)),
//                    ((Integer) spinnerHour2.getValue()).intValue(),
//                    ((Integer) spinnerMinute2.getValue()).intValue(), 0);
//            endMdt = new Timestamp(gCalendar.getTimeInMillis());
//
//            // 現在日時を取得します。
//            gCalendar.setTime(new Date());
//            Timestamp nowMdt = new Timestamp(gCalendar.getTimeInMillis());
//
//            // 終了日時 > 現在日時の場合です。
//            if (endMdt.before(nowMdt)) {
//                // 確認メッセージを表示します。
//                SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//                dialog = BaseDialog.createDialog(this, this.getTitle(), sdf
//                        .format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                        DialogConstants.MESSAGE_KIND_WARNING,
//                        NOTRIGHT_ENDTIME_ERROR, new String[] {"終了日時"});
//                endFlg = false;
//
//                // ダイアログを表示します。
//                dialog.showDialog();
//                return;
//            }
//
//            // 終了日時 > 開始日時の場合です。
//            if (endMdt.before(startMdt)) {
//                // 確認メッセージを表示します。
//                SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//                dialog = BaseDialog.createDialog(this, this.getTitle(), sdf
//                        .format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                        DialogConstants.MESSAGE_KIND_WARNING,
//                        NOT_RIGHTTIME_ERROR, new String[] {"有効期間"});
//                endFlg = false;
//
//                // ダイアログを表示します。
//                dialog.showDialog();
//                return;
//            }
//        }
//
//        // 通知内容の必須チェックをします。
//        BasicComboBoxEditor editor = (BasicComboBoxEditor) baseComboBox16
//                .getEditor();
//        JTextField txtFld = (JTextField) editor.getEditorComponent();
//        wkStr = txtFld.getText();
//        if (wkStr == null || wkStr.trim().length() == 0) {
//            // 確認メッセージを表示します。
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            dialog = BaseDialog.createDialog(this, this.getTitle(), sdf
//                    .format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_WARNING, INPUT_REQUIRED_ERROR,
//                    new String[] {"通知内容"});
//            endFlg = false;
//
//            // ダイアログを表示します。
//            dialog.showDialog();
//            return;
//        } else {
//            wkStr = wkStr.trim();
//            if (wkStr.getBytes().length > 200) {
//                // メッセージを表示します。
//                SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//                dialog = BaseDialog
//                        .createDialog(this, this.getTitle(), sdf
//                                .format(new Date()),
//                                DialogConstants.BUTTON_KIND_OK,
//                                DialogConstants.MESSAGE_KIND_WARNING,
//                                TOO_MUCH_INFO_ERROR);
//                endFlg = false;
//
//                // ダイアログを表示します。
//                dialog.showDialog();
//                return;
//            }
//        }
//
//        // 送信BOの生成します。
//        reqBO = new SystemAlarmSetupReqBO();
//
//        // アラーム名称を設定します。
//        reqBO.setAlmNm(baseTextField.getText());
//
//        // 通知端末を設定します。
//        reqBO.setTermTuchi(Integer.parseInt(baseComboBox.getSelectedCode()));
//
//        // エリアを設定します。
//        int selIdx0 = baseComboBox2.getSelectedIndex();
//        if (selIdx0 > 0) {
//            wkStr = baseComboBox2.getSelectedCode();
//            reqBO.setSitenCd(Integer.parseInt(wkStr.substring(1)));
//        }
//
//        // 県域を設定します。
//        int selIdx1 = baseComboBox3.getSelectedIndex();
//        if (selIdx1 > 0) {
//            wkStr = baseComboBox3.getSelectedCode();
//            reqBO.setEigyoCd(Integer.parseInt(wkStr));
//        }
//
//        // サービスセンタを設定します。
//        int selIdx2 = baseComboBox4.getSelectedIndex();
//        if (selIdx2 > 0) {
//            wkStr = baseComboBox4.getSelectedCode();
//            reqBO.setScCd(Integer.parseInt(wkStr));
//        }
//
//        // ビルIDを設定します。
//        int selIdx3 = baseComboBox5.getSelectedIndex();
//        if (selIdx3 > 0) {
//            wkStr = baseComboBox5.getSelectedCode();
//            reqBO.setBillId(wkStr);
//            // ビル名称を設定します。
//            if (baseComboBox5.getSelectedItem() != null) {
//                reqBO.setBillTaNm(baseComboBox5.getSelectedItem().toString());
//            }
//        }
//
//        // フロアを設定します。
//        int selIdx4 = baseComboBox6.getSelectedIndex();
//        if (selIdx4 > 0) {
//            wkStr = baseComboBox6.getSelectedCode();
//            reqBO.setFloorCd(Integer.parseInt(wkStr));
//            if (baseComboBox6.getSelectedItem() != null) {
//                reqBO.setFloorNm(baseComboBox6.getSelectedItem().toString());
//            }
//        }
//
//        // 設備・号器を設定します。
//        int selIdx5 = baseComboBox7.getSelectedIndex();
//        if (selIdx5 > 0) {
//            wkStr = baseComboBox7.getSelectedCode();
//            reqBO.setSotiId(wkStr.substring(1));
//        }
//
//        // 設備群を設定します。
//        int selIdx6 = baseComboBox8.getSelectedIndex();
//        if (selIdx6 > 0) {
//            wkStr = baseComboBox8.getSelectedCode();
//            reqBO.setSotignCd(Integer.parseInt(wkStr));
//        }
//
//        // 設備種別群を設定します。
//        int selIdx7 = baseComboBox9.getSelectedIndex();
//        if (selIdx7 > 0) {
//            wkStr = baseComboBox9.getSelectedCode();
//            reqBO.setSotisbtCd(Integer.parseInt(wkStr));
//        }
//
//        // 資産管理会社を設定します。
//        int selIdx8 = baseComboBox10.getSelectedIndex();
//        if (selIdx8 > 0) {
//            wkStr = baseComboBox10.getSelectedCode();
//            reqBO.setSisnkaiCd(Integer.parseInt(wkStr));
//            // 資産管理会社名称
//            if (baseComboBox10.getSelectedItem() != null) {
//                reqBO.setSisnkaiTaNm(baseComboBox10.getSelectedItem().toString());
//            }
//        }
//
//        // 設定対象１，２，３で何も選択しない場合の処理です。
//        if (selIdx0 <= 0 && selIdx1 <= 0 && selIdx2 <= 0
//                && selIdx3 <= 0 && selIdx4 <= 0 && selIdx5 <= 0
//                && selIdx6 <= 0 && selIdx7 <= 0 && selIdx8 <= 0) {
//
//            // メッセージを表示します。
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            dialog = BaseDialog
//                    .createDialog(this, this.getTitle(), sdf
//                            .format(new Date()),
//                            DialogConstants.BUTTON_KIND_OK,
//                            DialogConstants.MESSAGE_KIND_WARNING,
//                            NOT_SELECT_ERROR);
//            endFlg = false;
//
//            // ダイアログを表示します。
//            dialog.showDialog();
//            return;
//
//        }
//
//        // 設定種別の設定をします。
//        wkStr = baseComboBox11.getSelectedCode();
//        int setupKind = Integer.parseInt(wkStr);
//        reqBO.setAlmKidoFlg(setupKind);
//        // CWK2-0030MA 削除開始
////        if (baseComboBox11.getSelectedItem() != null) {
////            reqBO.setKeihouNm(baseComboBox11.getSelectedItem().toString());
////        }
//        // CWK2-0030MA 削除終了
//
//        // 設定項目１～３です。
//        int item1 = NullValueConstants.INT_NULL;
//        int item2 = NullValueConstants.INT_NULL;
//        int item3 = NullValueConstants.INT_NULL;
//        selIdx = baseComboBox12.getSelectedIndex();
//        if (selIdx > 0) {
//            wkStr = baseComboBox12.getSelectedCode();
//            item1 = Integer.parseInt(wkStr);
//            // CWK2-0030MA 削除開始
////            if (baseComboBox12.getSelectedItem() != null) {
////                reqBO.setKeihousbtNm(baseComboBox12.getSelectedItem().toString());
////            }
//            // CWK2-0030MA 削除終了
//        }
//
//        selIdx = baseComboBox13.getSelectedIndex();
//        if (selIdx > 0) {
//            wkStr = baseComboBox13.getSelectedCode();
//            item2 = Integer.parseInt(wkStr);
//        }
//
//        selIdx = baseComboBox14.getSelectedIndex();
//        if (selIdx > 0) {
//            wkStr = baseComboBox14.getSelectedCode();
//            item3 = Integer.parseInt(wkStr);
//        }
//
//        // 起動の開始・完了フラグをセットします。
//        int kaisiFlg = NullValueConstants.INT_NULL;
//        if (baseRadiobuttonStart.isSelected()) {
//            kaisiFlg = AlmStEdFlgConstants.FLG_KAISHI;
//        } else if (baseRadiobuttonStop.isSelected()) {
//            kaisiFlg = AlmStEdFlgConstants.FLG_KANRYO;
//        }
//
//        // 設定種別によって、データをセットします。
//        if (setupKind == AlmKidoFlgConstants.FLG_KEHO) {
//            reqBO.setKeihousbtCd(item1);
//            reqBO.setKeihouCd(item2);
//        } else if (setupKind == AlmKidoFlgConstants.FLG_KEISOKU) {
//            reqBO.setKeihousbtCd(item1);
//            reqBO.setKeihouCd(item2);
//            reqBO.setKeihoSistCd(item3);
//        } else if (setupKind == AlmKidoFlgConstants.FLG_MAKRO) {
//            reqBO.setKeihousbtCd(item1);
//            reqBO.setKeihouCd(item2);
//        } else if (setupKind == AlmKidoFlgConstants.FLG_TAIYO) {
//            reqBO.setSincyokuSCd(item1);
//            if (item1 != NullValueConstants.INT_NULL) {
//                reqBO.setStEdSFlg(kaisiFlg);
//            }
//        }
//
//        // CWK2-0030MA 追加開始
//        // 対応進捗以外の場合、警報内容名称・警報種別名称の編集を行なう。
//        if (setupKind != AlmKidoFlgConstants.FLG_TAIYO) {
//            // 警報種別名称
//            if (baseComboBox12.getSelectedItem() != null) {
//                reqBO.setKeihousbtNm(baseComboBox12.getSelectedItem().toString());
//            }
//            // 警報内容名称
//            if (setupKind == AlmKidoFlgConstants.FLG_KEISOKU) {
//                // 計測しきい値の場合、上限・下限の編集も行なう。
//                if (baseComboBox13.getSelectedItem() != null && baseComboBox14.getSelectedCode() != null) {
//                    if (Integer.toString(KeihoSistCdConstants.MONITOR_MAX).equals(baseComboBox14.getSelectedCode())) {
//                        // 監視上限
//                        reqBO.setKeihouNm(baseComboBox13.getSelectedItem().toString()
//                                + FULL_HALF + KN_UP);
//                    } else {
//                        // 監視下限
//                        reqBO.setKeihouNm(baseComboBox13.getSelectedItem().toString()
//                                + FULL_HALF + KN_DN);
//                    }
//                }
//            } else {
//                if (baseComboBox13.getSelectedItem() != null) {
//                    reqBO.setKeihouNm(baseComboBox13.getSelectedItem().toString());
//                }
//            }
//        }
//        // CWK2-0030MA 追加終了
//
//        // 対応進捗（解除）の設定をします。
//        selIdx = baseComboBox15.getSelectedIndex();
//        if (selIdx > 0) {
//            wkStr = baseComboBox15.getSelectedCode();
//            reqBO.setSincyokuECd(Integer.parseInt(wkStr));
//
//            // 開始・完了フラグ（解除）の設定をします。
//            if (baseRadiobuttonStart1.isSelected()) {
//                reqBO.setStEdEFlg(AlmStEdFlgConstants.FLG_KAISHI);
//            } else if (baseRadiobuttonStop1.isSelected()) {
//                reqBO.setStEdEFlg(AlmStEdFlgConstants.FLG_KANRYO);
//            }
//        }
//
//        // 通知時間の設定をします。
//        String tutiKankaku = "";
//        if (noticeHour < 10) {
//            tutiKankaku = tutiKankaku + "0" + Integer.toString(noticeHour);
//        } else {
//            tutiKankaku = tutiKankaku + Integer.toString(noticeHour);
//        }
//        if (noticeMinute < 10) {
//            tutiKankaku = tutiKankaku + "0" + Integer.toString(noticeMinute);
//        } else {
//            tutiKankaku = tutiKankaku + Integer.toString(noticeMinute);
//        }
//        reqBO.setTuchiIntval(tutiKankaku);
//
//        // 繰り返しフラグの設定をします。
//        if (baseRadiobuttonAfter.isSelected()) {
//            reqBO.setOrikaeFlg(0);
//        } else if (baseRadiobuttonDay.isSelected()) {
//            reqBO.setOrikaeFlg(1);
//        }
//
//        // 有効期間の設定をします。
//        if (!calendarRadButton.isSelected()) {
//            reqBO.setYukoFromMdt(null);
//            reqBO.setYukoEndMdt(null);
//        } else {
//            reqBO.setYukoFromMdt(startMdt);
//            reqBO.setYukoEndMdt(endMdt);
//        }
//
//        // 通知内容の設定をします。
//        reqBO.setTuchiNm(txtFld.getText().trim());
//
//        // *****ここから通信します。*********
//        // システムアラームIDをセットします。
//        reqBO.setSysAlmRid(cp.getSysAlmRid());
//
//        // 初期フラグをセットします。
//        reqBO.setInitFlg(1);
//
//        // メッセージIDをセットします。
//        reqBO.setMessageId(MESSAGE_ID);
//
//        // 支店の東西OPC識別CDを取得します。
//        String sitendCdSel = baseComboBox2.getSelectedCode();
//        String opcCd = "";
//        if (sitendCdSel != null && sitendCdSel.length() > 0) {
//            opcCd = sitendCdSel.substring(0, 1);
//        }
//
//        // 東西ＯＰＣ識別ＣＤをセットします。
//        if (opcCd.length() > 0) {
//            // エリアの選択がありの場合です。
//            reqBO.setOpcSbtCd(Integer.parseInt(opcCd));
//        } else {
//            // エリアの選択がなし
//            // 受け取るCPに東西ＯＰＣフラグが設定している場合です。
//            if (cp.getWeOpcFlg() != NullValueConstants.INT_NULL) {
//                // 東西ＯＰＣ識別ＣＤをセットします。
//                reqBO.setOpcSbtCd(cp.getWeOpcFlg());
//            } else {
//                // 東西ＯＰＣ識別ＣＤをセットします。
//                reqBO.setOpcSbtCd(opcKbn);
//            }
//        }
//
//        // 処理区分をセットします。
//        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
//
//        // 送信元機能名をセットします。
//        reqBO.setSenderFunctionId(FUNCTION_ID);
//        reqBO.setSenderFunctionName(FUNCTION_NAME);
//
//        // 共通情報の設定
//        setCilentInfo();
//
//        // 画面再処理を非同期で行うスレッドを生成します。
//        endFlg = true;
//        SComEventThread thrd = new SComEventThread(this, reqBO, true);
//        thrd.start();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 実行ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行ボタン
     * @see ButtonGroup
     */
    private BaseButton getExecuteButton() {
      // IV-V1-2-1 削除開始
//        if (executeButton == null) {
//            executeButton = new BaseButton();
//            executeButton.setBounds(12, 615, 96, 24);
//            executeButton.setText("実　行");
//            executeButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 激甚フラグのチェックをします。
//                    if (isGekijin(cp.getWeOpcFlg())) {
//                        return;
//                    }
//                    executeActionPerformed(e);
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return executeButton;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアラベル
     */
    private BaseLabel getLabel2() {
      // IV-V1-2-1 削除開始
//        if (baseLabel2 == null) {
//            baseLabel2 = new BaseLabel();
//            baseLabel2.setBounds(12, 24, 60, 25);
//            baseLabel2.setText("エリア：");
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabel2;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 県域ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域ラベル
     */
    private BaseLabel getLabel3() {
      // IV-V1-2-1 削除開始
//        if (baseLabel3 == null) {
//            baseLabel3 = new BaseLabel();
//            baseLabel3.setBounds(172, 24, 48, 25);
//            baseLabel3.setText("県域：");
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabel3;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] サービスセンタラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタラベル
     */
    private BaseLabel getLabel4() {
      // IV-V1-2-1 削除開始
//        if (baseLabel4 == null) {
//            baseLabel4 = new BaseLabel();
//            baseLabel4.setBounds(320, 24, 108, 25);
//            baseLabel4.setText("サービスセンタ：");
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabel4;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ビルラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルラベル
     */
    private BaseLabel getLabel5() {
      // IV-V1-2-1 削除開始
//        if (baseLabel5 == null) {
//            baseLabel5 = new BaseLabel();
//            baseLabel5.setBounds(588, 24, 48, 25);
//            baseLabel5.setText("ビル：");
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabel5;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] フロアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアラベル
     */
    private BaseLabel getLabel6() {
      // IV-V1-2-1 削除開始
//        if (baseLabel6 == null) {
//            baseLabel6 = new BaseLabel();
//            baseLabel6.setBounds(12, 55, 60, 25);
//            baseLabel6.setText("フロア：");
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabel6;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設備・号器ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器ラベル
     */
    private BaseLabel getLabel7() {
      // IV-V1-2-1 削除開始
//        if (baseLabel7 == null) {
//            baseLabel7 = new BaseLabel();
//            baseLabel7.setBounds(172, 55, 84, 25);
//            baseLabel7.setText("設備・号器：");
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabel7;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設定対象1パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定対象1パネル
     */
    private BasePanel getPanelInput() {

      // IV-V1-2-1 削除開始
//        if (panelInput == null) {
//
//            panelInput = new BasePanel();
//            panelInput.setLayout(null);
//            panelInput.setLocation(12, 49);
//            panelInput.setSize(954, 92);
//
//            panelInput.add(getLabel2(), null); // エリアラベルをセットします。
//            panelInput.add(getLabel3(), null); // 県域ラベルをセットします。
//            panelInput.add(getLabel4(), null); // サービスセンタラベルをセットします。
//            panelInput.add(getLabel5(), null); // 県域ラベルをセットします。
//            panelInput.add(getLabel6(), null); // フロアラベルをセットします。
//            panelInput.add(getLabel7(), null); // 設備・号器ラベルをセットします。
//
//            panelInput.add(getComboBox2(), null);
//            panelInput.add(getComboBox3(), null);
//            panelInput.add(getComboBox4(), null);
//            panelInput.add(getComboBox5(), null);
//            panelInput.add(getComboBox6(), null);
//            panelInput.add(getComboBox7(), null);
//
//            panelInput.add(getBaseButton(), null);  // ビル検索ボタンをセットします。
//            panelInput.add(getBaseButton1(), null); // クリアボタンをセットします。
//
//            // タイトルボーダーをセットします。
//            BaseTitledBorder tb = new BaseTitledBorder("設定対象１");
//            panelInput.setBorder(tb);
//
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return panelInput;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設備群ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群ラベル
     */
    private BaseLabel getLabel8() {
      // IV-V1-2-1 削除開始
//        if (baseLabel8 == null) {
//            baseLabel8 = new BaseLabel();
//            baseLabel8.setBounds(12, 24, 60, 25);
//            baseLabel8.setText("設備群：");
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabel8;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設備種別群ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備種別群ラベル
     */
    private BaseLabel getLabel9() {
      // IV-V1-2-1 削除開始
//        if (baseLabel9 == null) {
//            baseLabel9 = new BaseLabel();
//            baseLabel9.setBounds(12, 55, 84, 25);
//            baseLabel9.setText("設備種別群：");
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabel9;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設定対象２パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定対象２パネル
     */
    private BasePanel getPanelInput1() {

      // IV-V1-2-1 削除開始
//        if (panelInput1 == null) {
//
//            panelInput1 = new BasePanel();
//            panelInput1.setLayout(null);
//            panelInput1.setLocation(12, 153);
//            panelInput1.setSize(455, 92);
//
//            panelInput1.add(getLabel8(), null);
//            panelInput1.add(getLabel9(), null);
//
//            panelInput1.add(getComboBox8(), null); // 設備群コンボをセットします。
//            panelInput1.add(getComboBox9(), null); // 設備種別群(設備・号県)コンボをセットします。
//
//            BaseTitledBorder tb1 = new BaseTitledBorder("設定対象２");
//            panelInput1.setBorder(tb1);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return panelInput1;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 資産管理会社ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ラベル
     */
    private BaseLabel getLabel10() {
      // IV-V1-2-1 削除開始
//        if (baseLabel10 == null) {
//            baseLabel10 = new BaseLabel();
//            baseLabel10.setBounds(12, 24, 120, 25);
//            baseLabel10.setText("設備資産管理会社：");
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabel10;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設定対象３パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定対象３パネル
     */
    private BasePanel getPanelInput2() {

      // IV-V1-2-1 削除開始
//        if (panelInput2 == null) {
//            panelInput2 = new BasePanel();
//            panelInput2.setLayout(null);
//            panelInput2.setLocation(479, 153);
//            panelInput2.setSize(436, 60);
//
//            panelInput2.add(getLabel10(), null);    // 設備資産管理社会ラベルをセットします。
//            panelInput2.add(getComboBox10(), null); // 設備資産管理社会コンボをセットします。
//
//            BaseTitledBorder tb1 = new BaseTitledBorder("設定対象３");
//            panelInput2.setBorder(tb1);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return panelInput2;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設定種別ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定種別ラベル
     */
    private BaseLabel getLabel11() {
      // IV-V1-2-1 削除開始
//        if (baseLabel11 == null) {
//            baseLabel11 = new BaseLabel();
//            baseLabel11.setBounds(12, 42, 72, 25);
//            baseLabel11.setText("設定種別：");
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabel11;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設定項目１ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定項目１ラベル
     */
    private BaseLabel getLabel12() {
      // IV-V1-2-1 削除開始
//        if (baseLabel12 == null) {
//            baseLabel12 = new BaseLabel();
//            baseLabel12.setBounds(200, 42, 84, 25);
//            baseLabel12.setText("設定項目１：");
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabel12;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設定項目２ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定項目２ラベル
     */
    private BaseLabel getLabel13() {
      // IV-V1-2-1 削除開始
//        if (baseLabel13 == null) {
//            baseLabel13 = new BaseLabel();
//            baseLabel13.setBounds(440, 42, 84, 25);
//            baseLabel13.setText("設定項目２：");
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabel13;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設定項目３ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定項目３ラベル
     */
    private BaseLabel getLabel14() {
      // IV-V1-2-1 削除開始
//        if (baseLabel14 == null) {
//            baseLabel14 = new BaseLabel();
//            baseLabel14.setBounds(744, 42, 84, 25);
//            baseLabel14.setText("設定項目３：");
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabel14;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] アラーム起動契機パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム起動契機パネル
     */
    private BasePanel getPanelInput3() {

      // IV-V1-2-1 削除開始
//        if (panelInput3 == null) {
//
//            panelInput3 = new BasePanel();
//            panelInput3.setLayout(null);
//            panelInput3.setLocation(12, 257);
//            panelInput3.setSize(990, 92);
//
//            panelInput3.add(getBaseRadiobuttonStart(), null); // 設備種別コンボをセットします。
//            panelInput3.add(getBaseRadiobuttonStop(), null);  // 設備種別コンボをセットします。
//
//            panelInput3.add(getLabel11(), null); // 設備種別ラベルをセットします。
//            panelInput3.add(getLabel12(), null); // 設備項目１ラベルをセットします。
//            panelInput3.add(getLabel13(), null); // 設備項目２ラベルをセットします。
//            panelInput3.add(getLabel14(), null); // 設備項目３ラベルをセットします。
//
//            panelInput3.add(getComboBox11(), null); // 設備種別コンボをセットします。
//            panelInput3.add(getComboBox12(), null); // 設備項目１コンボをセットします。
//            panelInput3.add(getComboBox13(), null); // 設備項目２コンボをセットします。
//            panelInput3.add(getComboBox14(), null); // 設備項目３コンボをセットします。
//
//            BaseTitledBorder tb3 = new BaseTitledBorder("アラーム起動契機");
//            panelInput3.setBorder(tb3);
//
//            Font font = new Font(tb3.getTitleFont().getFontName(), Font.BOLD,
//                    tb3.getTitleFont().getSize() + 1);
//            tb3.setTitleFont(font);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return panelInput3;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 対応進捗ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応進捗ラベル
     */
    private BaseLabel getLabel15() {
      // IV-V1-2-1 削除開始
//        if (baseLabel15 == null) {
//            baseLabel15 = new BaseLabel();
//            baseLabel15.setBounds(12, 24, 72, 25);
//            baseLabel15.setText("対応進捗：");
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabel15;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] アラーム起動契機パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム起動契機パネル
     */
    private BasePanel getPanelInput4() {

      // IV-V1-2-1 削除開始
//        if (panelInput4 == null) {
//            panelInput4 = new BasePanel();
//            panelInput4.setLayout(null);
//            panelInput4.setLocation(12, 361);
//            panelInput4.setSize(317, 70);
//
//            panelInput4.add(getLabel15(), null);    // 対応進捗ラベルをセットします。
//            panelInput4.add(getComboBox15(), null); // 対応進捗コンボをセットします。
//            panelInput4.add(getBaseRadiobuttonStart1(), null);
//            panelInput4.add(getBaseRadiobuttonStop1(), null);
//
//            BaseTitledBorder tb1 = new BaseTitledBorder("アラーム解除契機");
//            panelInput4.setBorder(tb1);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return panelInput4;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 通知時間パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知時間パネル
     */
    private BasePanel getPanelInput5() {
      // IV-V1-2-1 削除開始
//        if (panelInput5 == null) {
//            baseLabel15 = new BaseLabel();
//            panelInput5 = new BasePanel();
//            panelInput5.setLocation(341, 361);
//            panelInput5.setSize(258, 70);
//
//            panelInput5.setLayout(null);
//            panelInput5.add(getSpinnerHour(), null);
//            panelInput5.add(getBaseLabelHour(), null);
//            panelInput5.add(getSpinnerMinute(), null);
//            panelInput5.add(getBaseLabelMinute(), null);
//            panelInput5.add(getBaseRadiobuttonAfter(), null);
//            panelInput5.add(getBaseRadiobuttonDay(), null);
//
//            // タイトルボーダーをセットします。
//            BaseTitledBorder tb1 = new BaseTitledBorder("通知時間");
//            panelInput5.setBorder(tb1);
//
//            Font font = new Font(tb1.getTitleFont().getFontName(), Font.BOLD,
//                    tb1.getTitleFont().getSize() + 1);
//            tb1.setTitleFont(font);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return panelInput5;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 有効期間パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 有効期間パネル
     */
    private BasePanel getYukoKikanPanel() {
      // IV-V1-2-1 削除開始
//        if (yukoKikanPanel == null) {
//            yukoKikanPanel = new BasePanel();
//            yukoKikanPanel.setBounds(12, 437, 996, 90);
//
//            yukoKikanPanel.setLayout(null);
//
//            yukoKikanPanel.add(getTermSetupNoRadButton(), null);
//            yukoKikanPanel.add(getPanelInput6(), null);
//            yukoKikanPanel.add(getCalendarRadButton(), null);
//
//            // タイトルボーダー期間をセットします。
//            BaseTitledBorder tb1 = new BaseTitledBorder("有効期間");
//            yukoKikanPanel.setBorder(tb1);
//
//            Font font = new Font(tb1.getTitleFont().getFontName(), Font.BOLD,
//                    tb1.getTitleFont().getSize() + 1);
//            tb1.setTitleFont(font);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return yukoKikanPanel;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 開始日時ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 開始日時ラベル
     */
    private BaseLabel getLabel18() {
      // IV-V1-2-1 削除開始
//        if (baseLabel18 == null) {
//            baseLabel18 = new BaseLabel();
//            baseLabel18.setBounds(12, 12, 72, 25);
//            baseLabel18.setText("開始日時：");
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabel18;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 終了日時ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終了日時ラベル
     */
    private BaseLabel getLabel19() {
      // IV-V1-2-1 削除開始
//        if (baseLabel19 == null) {
//            baseLabel19 = new BaseLabel();
//            baseLabel19.setBounds(436, 12, 72, 25);
//            baseLabel19.setText("終了日時：");
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabel19;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 「～」ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「～」ラベル
     */
    private BaseLabel getLabel20() {
      // IV-V1-2-1 削除開始
//        if (baseLabel20 == null) {
//            baseLabel20 = new BaseLabel();
//            baseLabel20.setBounds(410, 12, 20, 25);
//            baseLabel20.setText("～");
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return baseLabel20;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 有効期間のカレンダパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 有効期間のカレンダパネル
     */
    private BasePanel getPanelInput6() {
      // IV-V1-2-1 削除開始
//        if (panelInput6 == null) {
//            panelInput6 = new BasePanel();
//            panelInput6.setBounds(152, 15, 838, 64);
//            panelInput6.setLayout(null);
//
//            panelInput6.add(getLabel18(), null);
//            panelInput6.add(getLabel19(), null);
//            panelInput6.add(getLabel20(), null);
//
//            panelInput6.add(getBaseCalendarDialog(), null);
//            panelInput6.add(getBaseCalendarDialog1(), null);
//
//            panelInput6.add(getSpinnerHour1(), null);
//            panelInput6.add(getSpinnerHour2(), null);
//
//            panelInput6.add(getStartTextField(), null);
//            panelInput6.add(getEndTextField(), null);
//
//            panelInput6.add(getBaseLabelHour1(), null);
//            panelInput6.add(getBaseLabelHour2(), null);
//
//            panelInput6.add(getSpinnerMinute1(), null);
//            panelInput6.add(getSpinnerMinute2(), null);
//
//            panelInput6.add(getBaseLabelMinute1(), null);
//            panelInput6.add(getBaseLabelMinute2(), null);
//
//            // タイトルボーダー期間をセットします。
//            BaseTitledBorder tb1 = new BaseTitledBorder("");
//            panelInput6.setBorder(tb1);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return panelInput6;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 期間設定ラジオボタンクリックより呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param idx 順番です。
     */
    private void clickTimeRadBtn(int idx) {
      // IV-V1-2-1 削除開始
//        if (idx == 1) {
//            // 有効期間を不活性に設定します。
//            baseCalendarDialog.getCalendarBtn().setEnabled(true);
//            baseCalendarDialog.getDateTxtFld().setEnabled(true);
//            spinnerHour1.setEnabled(true);
//            spinnerMinute1.setEnabled(true);
//
//            baseCalendarDialog1.getCalendarBtn().setEnabled(true);
//            baseCalendarDialog1.getDateTxtFld().setEnabled(true);
//            spinnerHour2.setEnabled(true);
//            spinnerMinute2.setEnabled(true);
//        } else {
//            // 有効期間を不活性に設定します。
//            baseCalendarDialog.getCalendarBtn().setEnabled(false);
//            baseCalendarDialog.getDateTxtFld().setEnabled(false);
//            spinnerHour1.setEnabled(false);
//            spinnerMinute1.setEnabled(false);
//
//            baseCalendarDialog1.getCalendarBtn().setEnabled(false);
//            baseCalendarDialog1.getDateTxtFld().setEnabled(false);
//            spinnerHour2.setEnabled(false);
//            spinnerMinute2.setEnabled(false);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 期間設定無しのラジオボタンです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 期間設定無しラジオボタン
     */
    private BaseRadioButton getTermSetupNoRadButton() {

      // IV-V1-2-1 削除開始
//        if (termSetupNoRadButton == null) {
//            termSetupNoRadButton = new BaseRadioButton();
//            termSetupNoRadButton.setBounds(12, 27, 100, 25);
//            termSetupNoRadButton.setText("期間設定無し");
//            termSetupNoRadButton.setSelected(true);
//            termSetupNoRadButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    clickTimeRadBtn(0);
//                }
//            });
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return termSetupNoRadButton;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] カレンダパネル選択のラジオボタンです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カレンダパネル選択ラジオボタン
     */
    private BaseRadioButton getCalendarRadButton() {
      // IV-V1-2-1 削除開始
//        if (calendarRadButton == null) {
//            calendarRadButton = new BaseRadioButton();
//            calendarRadButton.setBounds(121, 27, 25, 25);
//            calendarRadButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    clickTimeRadBtn(1);
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return calendarRadButton;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 通知内容のコンボボックスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知内容コンボボックス
     */
    private BaseComboBox getBaseComboBox16() {
      // IV-V1-2-1 削除開始
//        if (baseComboBox16 == null) {
//            baseComboBox16 = new BaseComboBox();
//            baseComboBox16.setBounds(12, 564, 820, 25);
//            baseComboBox16.setEditable(true);
//            baseComboBox16.setLimitLen(200, false);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseComboBox16;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ビル検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton ビル検索ボタン
     */
    private BaseButton getBaseButton() {
      // IV-V1-2-1 削除開始
//        if (baseButton == null) {
//            baseButton = new BaseButton();
//            baseButton.setLocation(716, 55);
//            baseButton.setText("ビル検索");
//            baseButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    callBilSrch();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseButton;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ビル検索画面を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void callBilSrch() {
      // IV-V1-2-1 削除開始
//        // CWK2-0055 MA 追加開始
//        if (bilSrchCL != null && bilSrchCL.isDisplayable()) {
//            if (MHH.isDebug()) {
//                MHH.debug("ビル検索画面は起動済みです。");
//            }
//            return;
//        }
//        // CWK2-0055 MA 追加終了
//
//        // 子画面から遷移パラメータです。
//        if (delivListBil == null) {
//            delivListBil = new ArrayList();
//        }
//
//        // ビル検索画面を生成します。
//        // CWK2-0055 MA 修正行
////        BilSrchCL bilSrchCL = new BilSrchCL(callBackBil);
//        bilSrchCL = new BilSrchCL(callBackBil);
//
//        // ビル検索画面を表示します。
//        bilSrchCL.setVisible(true);
//
//        // ビル検索画面に遷移パラメータ情報を譲渡します。
//        bilSrchCL.receiveParentParameter(getBilSrchCp());
//
//        // ビル検索画面の初期情報表示処理を実行します。
//        bilSrchCL.displayBilSrch();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ビル検索画面への引渡しパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BilSrchCP ビル検索引渡しパラメータ
     */
    private BilSrchCP getBilSrchCp() {
      // IV-V1-2-1 削除開始
//        // ビル検索引渡しパラメータを設定します。
//        BilSrchCP newCp = new BilSrchCP();
//
//        // 支店の東西OPC識別CDを取得します。
//        String sitendCdSel = baseComboBox2.getSelectedCode();
//        String opcCd = "";
//        if (sitendCdSel != null && sitendCdSel.length() > 0) {
//            opcCd = sitendCdSel.substring(0, 1);
//        }
//
//        // 東西OPC判別フラグを設定します。
//        newCp.setWeOpcFlg(BilDataReqBO.WEOPC_FLG_BASIC);
//
//        // 選択数判別フラグ(選択数判別フラグ（単一行選択）)を設定します。
//        newCp.setChoiceSelectedFlg(BilSrchCP.SELECTION_MODE_SINGLE);
//        if (baseComboBox2.getItemCount() > 0 && baseComboBox2.getSelectedIndex() > 0) {
//            // ブロック支店CDを設定します。
//            newCp.setSitenCd(parseInt(sitendCdSel.substring(1)));
//            // ブロック支店名称を設定します。
//            newCp.setSitenNm(baseComboBox2.getSelectedItem().toString());
//        }
//        if (baseComboBox3.getItemCount() > 0 && baseComboBox3.getSelectedIndex() > 0) {
//            // 県域支店CDを設定します。
//            newCp.setEigyoCd(parseInt(baseComboBox3.getSelectedCode()));
//            // 県域支店名称を設定します。
//            newCp.setEigyoNm(baseComboBox3.getSelectedItem().toString());
//        }
//        if (baseComboBox4.getItemCount() > 0 && baseComboBox4.getSelectedIndex() > 0) {
//            // サービスセンタCDを設定します。
//            newCp.setScCd(parseInt(baseComboBox4.getSelectedCode()));
//            // サービスセンタ名称を設定します。
//            newCp.setScNm(baseComboBox4.getSelectedItem().toString());
//        }
//
//        //v2_2-49削除開始
//        //if (baseComboBox5.getItemCount() > 0 && baseComboBox5.getSelectedIndex() > 0) {
//            // ビルIDを設定します。
//            //newCp.setBillId(baseComboBox5.getSelectedCode());
//            // ビル名称を設定します。
//            //newCp.setBillNm(baseComboBox5.getSelectedItem().toString());
//        //}
//        //v2_2-49削除終了
//
//        // 業拡判断フラグを設定します。
//        newCp.setGyokakuFlg(BilSrchCP.GYOKAKU_MODE_OFF);
//
//        if (MHH.isDebug()) {
//            MHH.debug("ビル検索引渡しパラメータ:" + newCp.toString());
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return newCp;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ビル検索子画面から遷移パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelivListBil 結果
     */
    public void bilSrchCallBack(List newDelivListBil) {
      // IV-V1-2-1 削除開始
//        this.delivListBil = newDelivListBil;
//
//        // 戻り値が取得できた場合、戻り値を設定します。
//        if (delivListBil.size() > 0) {
//            BilDataCP bilDataCp = (BilDataCP) delivListBil.get(0);
//            if (MHH.isDebug()) {
//                MHH.debug("ビル検索戻りパラメータ:" + bilDataCp.toString());
//            }
//
//            // エリア～設備種別群をクリアします。
//            // コンボボックスの配列を生成します。
//            BaseComboBox[] cbx = new BaseComboBox[] {baseComboBox2,
//                    baseComboBox3, baseComboBox4, baseComboBox5, baseComboBox6,
//                    baseComboBox7, baseComboBox8, baseComboBox9, baseComboBox10};
//            for (int i = 0; i < cbx.length; i++) {
//                cbx[i].removeAllItems();
//                cbx[i].setEnabled(false);
//            }
//
//            // リクエストＢＯを作成します。
//            reqBO = new SystemAlarmSetupReqBO();
//            SystemAlarmSetupCP newCp = new SystemAlarmSetupCP();
//            newCp.setSitenCd(bilDataCp.getSitenCd());
//            newCp.setEigyoCd(bilDataCp.getEigyoCd());
//            newCp.setScCd(bilDataCp.getScCd());
//            newCp.setBillId(bilDataCp.getBillId());
//
//            // 検索タイプを作成します。
//            String srchType = getInitSrchType(reqBO, newCp);
//            reqBO.setSrchType(srchType);
//            reqBO.setInitFlg(1);
//
//            // メッセージIDをセットします。
//            reqBO.setMessageId(MESSAGE_ID);
//
//            // 東西ＯＰＣ識別ＣＤをセットします。
//            reqBO.setOpcSbtCd(bilDataCp.getOpssbtCd());
//            // 受け取るCPにOPCコードが設定している場合です。
//            if (cp != null && cp.getWeOpcFlg() != NullValueConstants.INT_NULL) {
//                // エリア検索範囲ＯＰＣ識別ＣＤをセットします。
//                reqBO.setOpssbtCd(cp.getWeOpcFlg());
//            } else {
//                // エリア検索範囲ＯＰＣ識別ＣＤをセットします。
//                if ((ClientCommonInfo.getInstance()).isAllAreasClient()) {
//                    // 全国端末の場合
//                    reqBO.setOpssbtCd(opcKbn);
//                }
//            }
//
//            // 処理区分をセットします。
//            reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//
//            // 送信元機能名をセットします。
//            reqBO.setSenderFunctionId(FUNCTION_ID);
//            reqBO.setSenderFunctionName(FUNCTION_NAME);
//
//            // 端末共通情報の設定
//            setCilentInfo();
//
//            // 初期表示処理を非同期で行うスレッドを生成します。
//            endFlg = true;
//            SComEventThread thrd = new SComEventThread(this, reqBO);
//            thrd.start();
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] クリアボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return クリアボタン
     */
    private BaseButton getBaseButton1() {
      // IV-V1-2-1 削除開始
//        if (baseButton1 == null) {
//            baseButton1 = new BaseButton();
//            baseButton1.setLocation(832, 55);
//            baseButton1.setText("クリア");
//            baseButton1.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    doClearBtn();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseButton1;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] クリアボタン押下時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void doClearBtn() {
      // IV-V1-2-1 削除開始
//        // エリア～設備種別群をクリアします。
//        // コンボボックスの配列を生成します。
//        BaseComboBox[] cbx = new BaseComboBox[] {baseComboBox2, baseComboBox3,
//                baseComboBox4, baseComboBox5, baseComboBox6, baseComboBox7,
//                baseComboBox8, baseComboBox9, baseComboBox10};
//        for (int i = 0; i < cbx.length; i++) {
//            cbx[i].removeAllItems();
//            cbx[i].setEnabled(false);
//        }
//
//        // リクエストＢＯを作成します。
//        reqBO = new SystemAlarmSetupReqBO();
//
//        // 検索タイプを作成します。
//        String srchType = getInitSrchType(reqBO, cp);
//        reqBO.setSrchType(srchType);
//        reqBO.setInitFlg(1);
//
//        // メッセージIDをセットします。
//        reqBO.setMessageId(MESSAGE_ID);
//
//        // 東西ＯＰＣ識別ＣＤをセットします。
//        // 受け取るCPにOPCコードが設定している場合です。
//        if (cp != null && cp.getWeOpcFlg() != NullValueConstants.INT_NULL) {
//            // 東西ＯＰＣ識別ＣＤをセットします。
//            reqBO.setOpcSbtCd(cp.getWeOpcFlg());
//            // エリア検索範囲ＯＰＣ識別ＣＤをセットします。
//            reqBO.setOpssbtCd(cp.getWeOpcFlg());
//        } else {
//            // 東西ＯＰＣ識別ＣＤをセットします。
//            reqBO.setOpcSbtCd(opcKbn);
//            // エリア検索範囲ＯＰＣ識別ＣＤをセットします。
//            if ((ClientCommonInfo.getInstance()).isAllAreasClient()) {
//                // 全国端末の場合
//                reqBO.setOpssbtCd(opcKbn);
//            }
//        }
//
//        // 処理区分をセットします。
//        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//
//        // 送信元機能名をセットします。
//        reqBO.setSenderFunctionId(FUNCTION_ID);
//        reqBO.setSenderFunctionName(FUNCTION_NAME);
//
//        // 共通情報の設定
//        setCilentInfo();
//
//        // 初期表示処理を非同期で行うスレッドを生成します。
//        endFlg = true;
//        SComEventThread thrd = new SComEventThread(this, reqBO);
//        thrd.start();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 開始ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 開始ラジオボタン
     */
    private BaseRadioButton getBaseRadiobuttonStart() {

      // IV-V1-2-1 削除開始
//        if (baseRadiobuttonStart == null) {
//            baseRadiobuttonStart = new BaseRadioButton();
//            baseRadiobuttonStart.setBounds(920, 25, 60, 25);
//            baseRadiobuttonStart.setText("開始");
//            baseRadiobuttonStart.setSelected(true);
//            baseRadiobuttonStart.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    changeExecuteBtnState();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseRadiobuttonStart;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 完了ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 完了ラジオボタン
     */
    private BaseRadioButton getBaseRadiobuttonStop() {

      // IV-V1-2-1 削除開始
//        if (baseRadiobuttonStop == null) {
//            baseRadiobuttonStop = new BaseRadioButton();
//            baseRadiobuttonStop.setBounds(920, 55, 60, 25);
//            baseRadiobuttonStop.setText("完了");
//            baseRadiobuttonStop.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    changeExecuteBtnState();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseRadiobuttonStop;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 開始ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 開始ラジオボタン
     */
    private BaseRadioButton getBaseRadiobuttonStart1() {

      // IV-V1-2-1 削除開始
//        if (baseRadiobuttonStart1 == null) {
//            baseRadiobuttonStart1 = new BaseRadioButton();
//            baseRadiobuttonStart1.setBounds(220, 15, 60, 25);
//            baseRadiobuttonStart1.setText("開始");
//            baseRadiobuttonStart1.setSelected(true);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseRadiobuttonStart1;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 完了ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 完了ラジオボタン
     */
    private BaseRadioButton getBaseRadiobuttonStop1() {

      // IV-V1-2-1 削除開始
//        if (baseRadiobuttonStop1 == null) {
//            baseRadiobuttonStop1 = new BaseRadioButton();
//            baseRadiobuttonStop1.setBounds(220, 40, 60, 25);
//            baseRadiobuttonStop1.setText("完了");
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseRadiobuttonStop1;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 後ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 後ラジオボタン
     */
    private BaseRadioButton getBaseRadiobuttonAfter() {

      // IV-V1-2-1 削除開始
//        if (baseRadiobuttonAfter == null) {
//            baseRadiobuttonAfter = new BaseRadioButton();
//            baseRadiobuttonAfter.setBounds(189, 15, 60, 25);
//            baseRadiobuttonAfter.setText("後");
//            baseRadiobuttonAfter.setSelected(true);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseRadiobuttonAfter;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 毎ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 毎ラジオボタン
     */
    private BaseRadioButton getBaseRadiobuttonDay() {

      // IV-V1-2-1 削除開始
//        if (baseRadiobuttonDay == null) {
//            baseRadiobuttonDay = new BaseRadioButton();
//            baseRadiobuttonDay.setBounds(189, 37, 60, 25);
//            baseRadiobuttonDay.setText("毎");
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseRadiobuttonDay;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] アラーム名称テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム名称テキストフィールド
     */
    private BaseTextField getBaseTextField() {
      // IV-V1-2-1 削除開始
//        if (baseTextField == null) {
//            baseTextField = new BaseTextField();
//            baseTextField.setBounds(114, 12, 192, 25);
//            baseTextField.setEditable(true);
//            baseTextField.setLimitLen(30, false);
//            baseTextField.addKeyListener(new KeyListener() {
//                public void keyPressed(KeyEvent newE) {
//                }
//                public void keyReleased(KeyEvent newE) {
//                    changeExecuteBtnState();
//                }
//                public void keyTyped(KeyEvent newE) {
//                }
//            });
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return baseTextField;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 開始日時カレンダパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 開始日時カレンダパネル
     */
    private BaseCalendarPanel getBaseCalendarDialog() {

      // IV-V1-2-1 削除開始
//        if (baseCalendarDialog == null) {
//            baseCalendarDialog = new BaseCalendarPanel();
//            baseCalendarDialog.setBounds(90, 12, 166, 26);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseCalendarDialog;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 終了日時カレンダパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終了日時カレンダパネル
     */
    private BaseCalendarPanel getBaseCalendarDialog1() {

      // IV-V1-2-1 削除開始
//        if (baseCalendarDialog1 == null) {
//            baseCalendarDialog1 = new BaseCalendarPanel();
//            baseCalendarDialog1.setBounds(514, 12, 166, 26);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseCalendarDialog1;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 通知時間スピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知時間スピンボタン
     */
    private BaseSpinner getSpinnerHour() {

      // IV-V1-2-1 削除開始
//        if (spinnerHour == null) {
//            spinnerHour = new BaseSpinner();
//            // スピンボタンの範囲を設定します。
//            spinnerHour.setDefinition(0, 0, 24, 1, "#00");
//            spinnerHour.setBounds(12, 24, 48, 25);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return spinnerHour;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 開始時間スピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 開始時間スピンボタン
     */
    private BaseSpinner getSpinnerHour1() {

      // IV-V1-2-1 削除開始
//        if (spinnerHour1 == null) {
//            spinnerHour1 = new BaseSpinner();
//            // スピンボタンの範囲を設定
//            spinnerHour1.setDefinition(0, 0, 23, 1, "#00");
//            spinnerHour1.setBounds(262, 12, 48, 25);
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return spinnerHour1;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] YYYY/MM/DD（開始）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return YYYY/MM/DD（開始）ラベル
     */
    private BaseLabel getStartTextField() {

      // IV-V1-2-1 削除開始
//        if (startTextField == null) {
//            startTextField = new BaseLabel();
//
//            startTextField.setBounds(90, 38, 84, 25);
//            startTextField.setText("(YYYY/MM/DD)");
//        }
      // IV-V1-2-1 削除終了 
      // IV-V1-2-1 変更開始
//        return startTextField;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] YYYY/MM/DD（完了）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return YYYY/MM/DD（完了）ラベル
     */
    private BaseLabel getEndTextField() {

      // IV-V1-2-1 削除開始
//        if (endTextField == null) {
//            endTextField = new BaseLabel();
//
//            endTextField.setBounds(514, 38, 84, 25);
//            endTextField.setText("(YYYY/MM/DD)");
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return endTextField;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 時スピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時スピンボタン
     */
    private BaseSpinner getSpinnerHour2() {

      // IV-V1-2-1 削除開始
//        if (spinnerHour2 == null) {
//            spinnerHour2 = new BaseSpinner();
//            spinnerHour2.setDefinition(0, 0, 23, 1, "#00");
//            spinnerHour2.setBounds(686, 12, 48, 25);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return spinnerHour2;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 分スピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 分スピンボタン
     */
    private BaseSpinner getSpinnerMinute() {

      // IV-V1-2-1 削除開始
//        if (spinnerMinute == null) {
//            spinnerMinute = new BaseSpinner();
//            // スピンボタンの範囲を設定します。
//            spinnerMinute.setDefinition(0, 0, 59, 1, "#00");
//            spinnerMinute.setBounds(104, 24, 48, 25);
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return spinnerMinute;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 開始日時の分スピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 開始日時の分スピンボタン
     */
    private BaseSpinner getSpinnerMinute1() {

      // IV-V1-2-1 削除開始
//        if (spinnerMinute1 == null) {
//            spinnerMinute1 = new BaseSpinner();
//            // スピンボタンの範囲を設定します。
//            spinnerMinute1.setDefinition(0, 0, 59, 1, "#00");
//            spinnerMinute1.setBounds(336, 12, 48, 25);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return spinnerMinute1;
      return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 終了日時の分スピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終了日時の分スピンボタン
     */
    private BaseSpinner getSpinnerMinute2() {

      // IV-V1-2-1 削除開始
//        if (spinnerMinute2 == null) {
//            spinnerMinute2 = new BaseSpinner();
//            // スピンボタンの範囲を設定します。
//            spinnerMinute2.setDefinition(0, 0, 59, 1, "#00");
//            spinnerMinute2.setBounds(760, 12, 48, 25);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return spinnerMinute2;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 分ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 分ラベル
     */
    private BaseLabel getBaseLabelMinute() {

      // IV-V1-2-1 削除開始
//        if (baseLabelMinute == null) {
//            baseLabelMinute = new BaseLabel();
//            baseLabelMinute.setText("分");
//            baseLabelMinute.setBounds(162, 24, 24, 25);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabelMinute;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 分ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 分ラベル
     */
    private BaseLabel getBaseLabelMinute1() {

      // IV-V1-2-1 削除開始
//        if (baseLabelMinute1 == null) {
//            baseLabelMinute1 = new BaseLabel();
//            baseLabelMinute1.setText("分");
//            baseLabelMinute1.setBounds(390, 12, 24, 25);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabelMinute1;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 終了日時の分ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終了日時の分ラベル
     */
    private BaseLabel getBaseLabelMinute2() {

      // IV-V1-2-1 削除開始
//        if (baseLabelMinute2 == null) {
//            baseLabelMinute2 = new BaseLabel();
//            baseLabelMinute2.setText("分");
//            baseLabelMinute2.setBounds(814, 12, 24, 25);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabelMinute2;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 開始日時の時ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 開始日時の時ラベル
     */
    private BaseLabel getBaseLabelHour() {

      // IV-V1-2-1 削除開始
//        if (baseLabelHour == null) {
//            baseLabelHour = new BaseLabel();
//            baseLabelHour.setText("時間");
//            baseLabelHour.setBounds(66, 24, 36, 25);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabelHour;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 時ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時ラベル
     */
    private BaseLabel getBaseLabelHour1() {

      // IV-V1-2-1 削除開始
//        if (baseLabelHour1 == null) {
//            baseLabelHour1 = new BaseLabel();
//            baseLabelHour1.setText("時");
//            baseLabelHour1.setBounds(316, 12, 24, 25);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabelHour1;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 終了日時の時ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時ラベル
     */
    private BaseLabel getBaseLabelHour2() {

      // IV-V1-2-1 削除開始
//        if (baseLabelHour2 == null) {
//            baseLabelHour2 = new BaseLabel();
//            baseLabelHour2.setText("時");
//            baseLabelHour2.setBounds(740, 12, 24, 25);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseLabelHour2;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 通知端末コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知端末コンボボックス
     */
    private BaseComboBox getComboBox() {

      // IV-V1-2-1 削除開始
//        if (baseComboBox == null) {
//            baseComboBox = new BaseComboBox();
//            baseComboBox.setBounds(390, 12, 88, 25);
//            baseComboBox.addItemListener(new ItemListener() {
//                public void itemStateChanged(ItemEvent e) {
//                    if (e.getStateChange() == ItemEvent.SELECTED) {
//                        changeExecuteBtnState();
//                    }
//                }
//            });
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return baseComboBox;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] エリアコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアコンボボックス
     */
    private BaseComboBox getComboBox2() {
      // IV-V1-2-1 削除開始
//        if (baseComboBox2 == null) {
//            baseComboBox2 = new BaseComboBox();
//            baseComboBox2.setBounds(78, 24, 88, 25);
//            baseComboBox2.addItemListener(new ItemListener() {
//                public void itemStateChanged(ItemEvent e) {
//                    if (e.getStateChange() == ItemEvent.SELECTED) {
//                        combAreaChangeActionPerformed(0);
//                    }
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseComboBox2;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 県域コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域コンボボックス
     */
    private BaseComboBox getComboBox3() {

      // IV-V1-2-1 削除開始
//        if (baseComboBox3 == null) {
//            baseComboBox3 = new BaseComboBox();
//            baseComboBox3.setBounds(226, 24, 88, 25);
//            baseComboBox3.addItemListener(new ItemListener() {
//                public void itemStateChanged(ItemEvent e) {
//                    if (e.getStateChange() == ItemEvent.SELECTED) {
//                        combAreaChangeActionPerformed(1);
//                    }
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseComboBox3;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] サービスセンタコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタコンボボックス
     */
    private BaseComboBox getComboBox4() {

      // IV-V1-2-1 削除開始
//        if (baseComboBox4 == null) {
//            baseComboBox4 = new BaseComboBox();
//            baseComboBox4.setBounds(434, 24, 148, 25);
//            baseComboBox4.addItemListener(new ItemListener() {
//                public void itemStateChanged(ItemEvent e) {
//                    if (e.getStateChange() == ItemEvent.SELECTED) {
//                        combAreaChangeActionPerformed(2);
//                    }
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseComboBox4;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ビルコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルコンボボックス
     */
    private BaseComboBox getComboBox5() {

      // IV-V1-2-1 削除開始
//        if (baseComboBox5 == null) {
//            baseComboBox5 = new BaseComboBox();
//            baseComboBox5.setBounds(642, 24, 184, 25);
//            baseComboBox5.addItemListener(new ItemListener() {
//                public void itemStateChanged(ItemEvent e) {
//                    if (e.getStateChange() == ItemEvent.SELECTED) {
//                        combAreaChangeActionPerformed(3);
//                    }
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseComboBox5;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] フロアコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアコンボボックス
     */
    private BaseComboBox getComboBox6() {

      // IV-V1-2-1 削除開始
//        if (baseComboBox6 == null) {
//            baseComboBox6 = new BaseComboBox();
//            baseComboBox6.setBounds(78, 55, 88, 25);
//            baseComboBox6.addItemListener(new ItemListener() {
//                public void itemStateChanged(ItemEvent e) {
//                    if (e.getStateChange() == ItemEvent.SELECTED) {
//                        combAreaChangeActionPerformed(4);
//                    }
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseComboBox6;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設備・号器コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器コンボボックス
     */
    private BaseComboBox getComboBox7() {

      // IV-V1-2-1 削除開始
//        if (baseComboBox7 == null) {
//            baseComboBox7 = new BaseComboBox();
//            // CWK2-0156 FC 修正開始
////            baseComboBox7.setBounds(262, 55, 448, 25);
//            baseComboBox7.setBounds(262, 55, 426, 25);
//            // CWK2-0156 FC 修正終了
//            baseComboBox7.addItemListener(new ItemListener() {
//                public void itemStateChanged(ItemEvent e) {
//                    if (e.getStateChange() == ItemEvent.SELECTED) {
//                        combSotiChangeActionPerformed();
//                    }
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseComboBox7;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設備群コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群コンボボックス
     */
    private BaseComboBox getComboBox8() {

      // IV-V1-2-1 削除開始
//        if (baseComboBox8 == null) {
//            baseComboBox8 = new BaseComboBox();
//            baseComboBox8.setBounds(102, 24, 172, 25);
//            baseComboBox8.addItemListener(new ItemListener() {
//                public void itemStateChanged(ItemEvent e) {
//                    if (e.getStateChange() == ItemEvent.SELECTED) {
//                        combSotiGnChangeActionPerformed();
//                    }
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseComboBox8;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設備種別群コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備種別群コンボボックス
     */
    private BaseComboBox getComboBox9() {

      // IV-V1-2-1 削除開始
//        if (baseComboBox9 == null) {
//            baseComboBox9 = new BaseComboBox();
//            baseComboBox9.setBounds(102, 55, 325, 25);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseComboBox9;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設備資産管理会社コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備資産管理会社コンボボックス
     */
    private BaseComboBox getComboBox10() {

      // IV-V1-2-1 削除開始
//        if (baseComboBox10 == null) {
//            baseComboBox10 = new BaseComboBox();
//            baseComboBox10.setBounds(138, 24, 268, 25);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseComboBox10;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設定種別コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定種別コンボボックス
     */
    private BaseComboBox getComboBox11() {

      // IV-V1-2-1 削除開始
//        if (baseComboBox11 == null) {
//            baseComboBox11 = new BaseComboBox();
//            baseComboBox11.setLocation(88, 42);
//            baseComboBox11.setSize(100, 25);
//            baseComboBox11.addItemListener(new ItemListener() {
//                public void itemStateChanged(ItemEvent e) {
//                    if (e.getStateChange() == ItemEvent.SELECTED) {
//                        combItemChangeActionPerformed();
//                        changeExecuteBtnState();
//                    }
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseComboBox11;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設定項目１コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定項目１コンボボックス
     */
    private BaseComboBox getComboBox12() {

      // IV-V1-2-1 削除開始
//        if (baseComboBox12 == null) {
//            baseComboBox12 = new BaseComboBox();
//            baseComboBox12.setLocation(275, 42);
//
//            // コンボボックスを短くしたい為、サイズを変更しています。
//            // 基本的にはデフォルトサイズを使用して下さい。
//            baseComboBox12.setSize(148, 25);
//            baseComboBox12.addItemListener(new ItemListener() {
//                public void itemStateChanged(ItemEvent e) {
//                    if (e.getStateChange() == ItemEvent.SELECTED) {
//                        combItem1ChangeActionPerformed();
//                        changeExecuteBtnState();
//                    }
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseComboBox12;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設定項目２コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定項目２コンボボックス
     */
    private BaseComboBox getComboBox13() {

      // IV-V1-2-1 削除開始
//        if (baseComboBox13 == null) {
//            baseComboBox13 = new BaseComboBox();
//            baseComboBox13.setLocation(520, 42);
//
//            // コンボボックスを短くしたい為、サイズを変更しています。
//            // 基本的にはデフォルトサイズを使用して下さい。
//            baseComboBox13.setSize(208, 25);
//            baseComboBox13.addItemListener(new ItemListener() {
//                public void itemStateChanged(ItemEvent e) {
//                    if (e.getStateChange() == ItemEvent.SELECTED) {
//                        changeExecuteBtnState();
//                    }
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseComboBox13;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設定項目３コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定項目３コンボボックス
     */
    private BaseComboBox getComboBox14() {

      // IV-V1-2-1 削除開始
//        if (baseComboBox14 == null) {
//            baseComboBox14 = new BaseComboBox();
//            baseComboBox14.setLocation(820, 42);
//            // 基本的にはデフォルトサイズを使用して下さい。
//            baseComboBox14.setSize(100, 25);
//            baseComboBox14.addItemListener(new ItemListener() {
//                public void itemStateChanged(ItemEvent e) {
//                    if (e.getStateChange() == ItemEvent.SELECTED) {
//                        changeExecuteBtnState();
//                    }
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseComboBox14;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 対応進捗コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応進捗コンボボックス
     */
    private BaseComboBox getComboBox15() {

      // IV-V1-2-1 削除開始
//        if (baseComboBox15 == null) {
//            baseComboBox15 = new BaseComboBox();
//            baseComboBox15.setBounds(102, 24, 112, 25);
//        }
//        baseComboBox15.addItemListener(new ItemListener() {
//            public void itemStateChanged(ItemEvent e) {
//                if (e.getStateChange() == ItemEvent.SELECTED) {
//                    combItem15ChangeActionPerformed();
//                }
//            }
//        });
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return baseComboBox15;
        return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] コンボボックス選択値が変更された場合、呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param idx ウインドウイベント
     */
    protected void combAreaChangeActionPerformed(int idx) {

      // IV-V1-2-1 削除開始
//        // 画面表示中イベントを無効にします。
//        if (invalFlg) {
//            return;
//        }
//
//        // 検索フラグです。
//        String[] srchFlg = {"", "", "", "", "", "", "", "", ""};
//        String srchType = "";
//
//        // 検索フラグの初期化をします。
//        for (int i = 0; i < srchFlg.length; i++) {
//            srchFlg[i] = SystemAlarmSetupReqBO.SEARCH_TYPE_0;
//        }
//
//        // 画面検索条件の取得をします。
//        String sitendCd = baseComboBox2.getSelectedCode();
//        String eigyoCd = baseComboBox3.getSelectedCode();
//        String scCd = baseComboBox4.getSelectedCode();
//        String billId = baseComboBox5.getSelectedCode();
//        String floorCd = baseComboBox6.getSelectedCode();
//
//        // コンボボックスの配列を生成します。
//        BaseComboBox[] cbx = new BaseComboBox[] {baseComboBox2, baseComboBox3,
//                baseComboBox4, baseComboBox5, baseComboBox6, baseComboBox7};
//
//        // インディクスを取得します。
//        int selected = cbx[idx].getSelectedIndex();
//        // 設備・号器の選択状態を取得します。
//        int sotiIdx = baseComboBox7.getSelectedIndex();
//        for (int i = 5; i > idx; i--) {
//            cbx[i].removeAllItems();
//        }
//
//        // 選択なしの場合、サーバへ送信しません。
//        if (selected <= 0) {
//            // 下位のコンボボックスを不活性化します。
//            for (int i = 5; i > idx; i--) {
//                cbx[i].setEnabled(false);
//            }
//
//            // 設備・号器が選択されていない状態の場合です。
//            if (sotiIdx <= 0) {
//                return;
//            }
//        } else {
//            // 下位のコンボボックスを不活性化します。
//            for (int j = 5; j > idx + 1; j--) {
//                cbx[j].setEnabled(false);
//            }
//        }
//
//        // リクエストＢＯを作成します。
//        reqBO = new SystemAlarmSetupReqBO();
//
//        // エリアを選択した場合です。
//        if (idx == 0 && selected > 0) {
//            // 検索フラグをタイプ１でセットします。
//            srchFlg[1] = SystemAlarmSetupReqBO.SEARCH_TYPE_1;
//            reqBO.setSitenCd(Integer.parseInt(sitendCd.substring(1)));
//            reqBO.setOpcSbtCd(Integer.parseInt(sitendCd.substring(0, 1)));
//        }
//
//        // 県域を選択した場合です。
//        if (idx == 1 && selected > 0) {
//            // 検索フラグをタイプ１でセットします。
//            srchFlg[2] = SystemAlarmSetupReqBO.SEARCH_TYPE_1;
//            reqBO.setSitenCd(Integer.parseInt(sitendCd.substring(1)));
//            reqBO.setEigyoCd(Integer.parseInt(eigyoCd));
//        }
//
//        // サービスセンタを選択した場合です。
//        if (idx == 2 && selected > 0) {
//            // 検索フラグをタイプ１でセットします。
//            srchFlg[3] = SystemAlarmSetupReqBO.SEARCH_TYPE_1;
//            reqBO.setSitenCd(Integer.parseInt(sitendCd.substring(1)));
//            reqBO.setEigyoCd(Integer.parseInt(eigyoCd));
//            reqBO.setScCd(Integer.parseInt(scCd));
//        }
//
//        // ビルを選択した場合です。
//        if (idx == 3 && selected > 0) {
//            // 検索フラグをタイプ１でセットします。
//            srchFlg[4] = SystemAlarmSetupReqBO.SEARCH_TYPE_1;
//            reqBO.setSitenCd(Integer.parseInt(sitendCd.substring(1)));
//            reqBO.setEigyoCd(Integer.parseInt(eigyoCd));
//            reqBO.setScCd(Integer.parseInt(scCd));
//            reqBO.setBillId(billId);
//        }
//
//        // フロアを選択した場合です。
//        if (idx == 4 && selected > 0) {
//            // 検索フラグをタイプ１でセットします。
//            srchFlg[5] = SystemAlarmSetupReqBO.SEARCH_TYPE_1;
//            reqBO.setSitenCd(Integer.parseInt(sitendCd.substring(1)));
//            reqBO.setEigyoCd(Integer.parseInt(eigyoCd));
//            reqBO.setScCd(Integer.parseInt(scCd));
//            reqBO.setBillId(billId);
//            reqBO.setFloorCd(Integer.parseInt(floorCd));
//        }
//
//        // 設備・号器がすでに選択される状態の場合です。
//        if (sotiIdx > 0) {
//            // 装置種別群を不活性に設定します。
//            baseComboBox8.removeAllItems();
//            baseComboBox9.removeAllItems();
//            baseComboBox10.removeAllItems();
//            baseComboBox9.setEnabled(false);
//            srchFlg[6] = SystemAlarmSetupReqBO.SEARCH_TYPE_1;
//            srchFlg[7] = SystemAlarmSetupReqBO.SEARCH_TYPE_1;
//        }
//
//        // 初期フラグをセットします。
//        reqBO.setInitFlg(1);
//
//        // メッセージIDをセットします。
//        reqBO.setMessageId(MESSAGE_ID);
//
//        // 東西ＯＰＣ識別ＣＤをセットします。
//        // エリアを選択した場合です。
//        if (sitendCd != null && sitendCd.length() > 0) {
//            reqBO.setOpcSbtCd(Integer.parseInt(sitendCd.substring(0, 1)));
//        } else {
//            // 受け取るCPにOPCコードが設定している場合です。
//            if (cp != null && cp != null && cp.getWeOpcFlg() != NullValueConstants.INT_NULL) {
//                // 東西ＯＰＣ識別ＣＤをセットします。
//                reqBO.setOpcSbtCd(cp.getWeOpcFlg());
//            } else {
//                // 東西ＯＰＣ識別ＣＤをセットします。
//                reqBO.setOpcSbtCd(opcKbn);
//            }
//        }
//
//        // 処理区分をセットします。
//        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//
//        // 送信元機能名をセットします。
//        reqBO.setSenderFunctionId(FUNCTION_ID);
//        reqBO.setSenderFunctionName(FUNCTION_NAME);
//
//        // 検索タイプを生成します。
//        for (int j = 0; j < srchFlg.length; j++) {
//            srchType = srchType + srchFlg[j];
//        }
//
//        // 検索タイプをセットします。
//        reqBO.setSrchType(srchType);
//
//        // 共通情報の設定
//        setCilentInfo();
//
//        // 画面再処理を非同期で行うスレッドを生成します。
//        endFlg = true;
//        SComEventThread thrd = new SComEventThread(this, reqBO, true);
//        thrd.start();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 設備・号器コンボボックス選択値が変更された場合、呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void combSotiChangeActionPerformed() {

      // IV-V1-2-1 削除開始
//        // 画面表示中イベントを無効にします。
//        if (invalFlg) {
//            return;
//        }
//
//        // 画面中現在の条件によって、動きが違います。
//        int newTaiouCd = NullValueConstants.INT_NULL;
//        String newSotiId = null;
//        int selectedIdx = baseComboBox7.getSelectedIndex();
//        if (selectedIdx > 0) {
//            String slCode = baseComboBox7.getSelectedCode().trim();
//            newTaiouCd = Integer.parseInt(slCode.substring(0, 1));
//            newSotiId = slCode.substring(1);
//        }
//
//        // 対応装置種別がまったく変わっていない場合です。
//        if (seleIndex == selectedIdx) {
//            return;
//        }
//
//        // 検索フラグです。
//        String[] srchFlg = {"", "", "", "", "", "", "", "", ""};
//        String srchType = "";
//
//        // 検索フラグの初期化をします。
//        for (int i = 0; i < srchFlg.length; i++) {
//            srchFlg[i] = SystemAlarmSetupReqBO.SEARCH_TYPE_0;
//        }
//
//        // リクエストＢＯを作成します。
//        reqBO = new SystemAlarmSetupReqBO();
//
//        baseComboBox8.removeAllItems();
//        srchFlg[6] = SystemAlarmSetupReqBO.SEARCH_TYPE_1;
//
//        // 対応種別が１→１以外、または１以外→１へ変更された場合です。
//        if (taiouKindCd == SystemAlarmSetupReqBO.TAIOU_SOUTI_SHUBETU_EQUIP
//                || newTaiouCd == SystemAlarmSetupReqBO.TAIOU_SOUTI_SHUBETU_EQUIP) {
//            baseComboBox9.removeAllItems();
//            baseComboBox10.removeAllItems();
//            baseComboBox9.setEnabled(false);
//
//        } else {
//            newTaiouCd = NullValueConstants.INT_NULL;
//            newSotiId = null;
//        }
//        srchFlg[7] = SystemAlarmSetupReqBO.SEARCH_TYPE_1;
//        reqBO.setTaiouKind(newTaiouCd);
//        reqBO.setSotiId(newSotiId);
//
//        // 初期フラグをセットします。
//        reqBO.setInitFlg(1);
//
//        // メッセージIDをセットします。
//        reqBO.setMessageId(MESSAGE_ID);
//
//        // 東西ＯＰＣ識別ＣＤをセットします。
//        // エリアを選択した場合です。
//        String sitendCd = baseComboBox2.getSelectedCode();
//        if (sitendCd != null && sitendCd.length() > 0) {
//            reqBO.setOpcSbtCd(Integer.parseInt(sitendCd.substring(0, 1)));
//        } else {
//            // 受け取るCPにOPCコードが設定している場合です。
//            if (cp != null && cp.getWeOpcFlg() != NullValueConstants.INT_NULL) {
//                // 東西ＯＰＣ識別ＣＤをセットします。
//                reqBO.setOpcSbtCd(cp.getWeOpcFlg());
//            } else {
//                // 東西ＯＰＣ識別ＣＤをセットします。
//                reqBO.setOpcSbtCd(opcKbn);
//            }
//        }
//
//        // 処理区分をセットします。
//        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//
//        // 送信元機能名をセットします。
//        reqBO.setSenderFunctionId(FUNCTION_ID);
//        reqBO.setSenderFunctionName(FUNCTION_NAME);
//
//        // 検索タイプを生成します。
//        for (int j = 0; j < srchFlg.length; j++) {
//            srchType = srchType + srchFlg[j];
//        }
//
//        // 検索タイプをセットします。
//        reqBO.setSrchType(srchType);
//
//        // 共通情報の設定
//        setCilentInfo();
//
//        // 画面再処理を非同期で行うスレッドを生成します。
//        endFlg = true;
//        SComEventThread thrd = new SComEventThread(this, reqBO, true);
//        thrd.start();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 設備群コンボボックス選択値が変更された場合、呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void combSotiGnChangeActionPerformed() {

      // IV-V1-2-1 削除開始
//        // 画面表示中イベントを無効にします。
//        if (invalFlg) {
//            return;
//        }
//
//        int selectedIdx = baseComboBox8.getSelectedIndex();
//        if (selectedIdx <= 0) {
//            baseComboBox9.removeAllItems();
//            baseComboBox9.setEnabled(false);
//            return;
//        }
//
//        // 検索フラグです。
//        String[] srchFlg = {"", "", "", "", "", "", "", "", ""};
//        String srchType = "";
//
//        // 検索フラグの初期化をします。
//        for (int i = 0; i < srchFlg.length; i++) {
//            srchFlg[i] = SystemAlarmSetupReqBO.SEARCH_TYPE_0;
//        }
//
//        // リクエストＢＯを作成します。
//        reqBO = new SystemAlarmSetupReqBO();
//        srchFlg[8] = SystemAlarmSetupReqBO.SEARCH_TYPE_1;
//
//        // 設備群コードをセットします。
//        String code = baseComboBox8.getSelectedCode();
//        reqBO.setSotignCd(Integer.parseInt(code));
//
//        // 初期フラグをセットします。
//        reqBO.setInitFlg(1);
//
//        // メッセージIDをセットします。
//        reqBO.setMessageId(MESSAGE_ID);
//
//        // 東西ＯＰＣ識別ＣＤをセットします。
//        // エリアを選択した場合です。
//        String sitendCd = baseComboBox2.getSelectedCode();
//        if (sitendCd != null && sitendCd.length() > 0) {
//            reqBO.setOpcSbtCd(Integer.parseInt(sitendCd.substring(0, 1)));
//        } else {
//            // 受け取るCPにOPCコードが設定している場合です。
//            if (cp != null && cp.getWeOpcFlg() != NullValueConstants.INT_NULL) {
//                // 東西ＯＰＣ識別ＣＤをセットします。
//                reqBO.setOpcSbtCd(cp.getWeOpcFlg());
//            } else {
//                // 東西ＯＰＣ識別ＣＤをセットします。
//                reqBO.setOpcSbtCd(opcKbn);
//            }
//        }
//
//        // 処理区分をセットします。
//        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//
//        // 送信元機能名をセットします。
//        reqBO.setSenderFunctionId(FUNCTION_ID);
//        reqBO.setSenderFunctionName(FUNCTION_NAME);
//
//        // 検索タイプを生成します。
//        for (int j = 0; j < srchFlg.length; j++) {
//            srchType = srchType + srchFlg[j];
//        }
//
//        // 検索タイプをセットします。
//        reqBO.setSrchType(srchType);
//
//        // 共通情報の設定
//        setCilentInfo();
//
//        // 画面再処理を非同期で行うスレッドを生成します。
//        endFlg = true;
//        SComEventThread thrd = new SComEventThread(this, reqBO, true);
//        thrd.start();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 設定種別コンボボックスの選択値が変更された場合、呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void combItemChangeActionPerformed() {

      // IV-V1-2-1 削除開始
//        // コンボボックスの配列を生成します。
//        BaseComboBox[] cbx = new BaseComboBox[] {baseComboBox12,
//                baseComboBox13, baseComboBox14};
//        int selected = baseComboBox11.getSelectedIndex();
//        for (int i = 0; i < 3; i++) {
//            cbx[i].removeAllItems();
//            cbx[i].setEnabled(false);
//        }
//
//        // 開始・完了フラグ不活性化します。
//        baseRadiobuttonStart.setEnabled(false);
//        baseRadiobuttonStop.setEnabled(false);
//        baseRadiobuttonStart.setSelected(false);
//        baseRadiobuttonStop.setSelected(false);
//
//        // 選択なしの場合です。
//        if (selected <= 0) {
//            return;
//        }
//        String code = baseComboBox11.getSelectedCode();
//        // 警報種別です。
//        int intCode = Integer.parseInt(code);
//        if (intCode == AlmKidoFlgConstants.FLG_KEHO) {
//            // 項目１、項目２を設定します。
//            setComboboxList(baseComboBox12, initResultBo
//                    .getSetItem11ResultList(), SystemAlarmSetupResBO.NM,
//                    SystemAlarmSetupResBO.CD, null);
//            setComboboxList(baseComboBox13, initResultBo
//                    .getSetItem21ResultList(), SystemAlarmSetupResBO.NM,
//                    SystemAlarmSetupResBO.CD, null);
//
//        } else if (intCode == AlmKidoFlgConstants.FLG_KEISOKU) {
//            // 項目１、項目２と項目３を設定します。
//            setComboboxList(baseComboBox12, initResultBo
//                    .getSetItem11ResultList(), SystemAlarmSetupResBO.NM,
//                    SystemAlarmSetupResBO.CD, null);
//            setComboboxList(baseComboBox13, initResultBo
//                    .getSetItem22ResultList(), SystemAlarmSetupResBO.NM,
//                    SystemAlarmSetupResBO.CD, null);
//            setComboboxList(baseComboBox14, initResultBo
//                    .getSetItem3ResultList(), SystemAlarmSetupResBO.NM,
//                    SystemAlarmSetupResBO.CD, null);
//        } else if (intCode == AlmKidoFlgConstants.FLG_MAKRO) {
//            // 項目１、項目２を設定します。
//            setComboboxList(baseComboBox12, initResultBo
//                    .getSetItem11ResultList(), SystemAlarmSetupResBO.NM,
//                    SystemAlarmSetupResBO.CD, null);
//            setComboboxList(baseComboBox13, initResultBo
//                    .getSetItem23ResultList(), SystemAlarmSetupResBO.NM,
//                    SystemAlarmSetupResBO.CD, null);
//        } else if (intCode == AlmKidoFlgConstants.FLG_TAIYO) {
//            // 項目１を設定します。
//            setComboboxList(baseComboBox12, initResultBo
//                    .getSetItem14ResultList(), SystemAlarmSetupResBO.NM,
//                    SystemAlarmSetupResBO.CD, null);
//
//            // 開始・完了フラグ活性化します。
//            baseRadiobuttonStart.setEnabled(true);
//            baseRadiobuttonStop.setEnabled(true);
//            baseRadiobuttonStart.setSelected(false);
//            baseRadiobuttonStop.setSelected(false);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 設定種別コンボボックスが対応進捗の場合、設定項目１の選択値が変更された場合、呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void combItem1ChangeActionPerformed() {

      // IV-V1-2-1 削除開始
//        int sbtSelected = baseComboBox11.getSelectedIndex();
//        int itemSelected = baseComboBox12.getSelectedIndex();
//
//        // 開始・完了フラグ不活性化します。
//        baseRadiobuttonStart.setEnabled(false);
//        baseRadiobuttonStop.setEnabled(false);
//        baseRadiobuttonStart.setSelected(false);
//        baseRadiobuttonStop.setSelected(false);
//
//        // 選択なしの場合です。
//        if (sbtSelected <= 0) {
//            return;
//        }
//
//        int intCode = Integer.parseInt(baseComboBox11.getSelectedCode());   // 設定種別
//
//        // 設定種別が対応進捗で設定項目１が選択されている場合、ラジオボタンの設定を変更します。
//        if (intCode == AlmKidoFlgConstants.FLG_TAIYO && itemSelected > 0) {
//
//            int intItem = Integer.parseInt(baseComboBox12.getSelectedCode());   // 設定項目１
//
//            if (ZEROHOU_CONTACT == intItem      // 0:0報連絡の場合
//             || REN_DEN == intItem              // 1:電力会社連絡の場合
//             || KAKETUKE_RE == intItem          // 2:駆付け要請の場合
//             || REN_END_CONTACT == intItem      // 5:終報連絡の場合
//             || EKNSA == intItem) {             // 6:最終検査の場合
//                baseRadiobuttonStart.setEnabled(false);
//                baseRadiobuttonStop.setEnabled(true);
//                baseRadiobuttonStart.setSelected(false);
//                baseRadiobuttonStop.setSelected(true);
//
//            // 上記以外の場合
//            } else {
//                baseRadiobuttonStart.setEnabled(true);
//                baseRadiobuttonStop.setEnabled(true);
//                baseRadiobuttonStart.setSelected(false);
//                baseRadiobuttonStop.setSelected(false);
//
//            }
//        // 設定種別が対応進捗で設定項目１が空白（初期値）の場合
//        } else if (intCode == AlmKidoFlgConstants.FLG_TAIYO && itemSelected == 0) {
//            baseRadiobuttonStart.setEnabled(true);
//            baseRadiobuttonStop.setEnabled(true);
//            baseRadiobuttonStart.setSelected(false);
//            baseRadiobuttonStop.setSelected(false);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 対応進捗コンボボックスの選択値が変更された場合、呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void combItem15ChangeActionPerformed() {

      // IV-V1-2-1 削除開始
//        int itemSelected = baseComboBox15.getSelectedIndex();
//
//        // 開始・完了フラグ不活性化します。
//        baseRadiobuttonStart1.setEnabled(false);
//        baseRadiobuttonStop1.setEnabled(false);
//        baseRadiobuttonStart1.setSelected(false);
//        baseRadiobuttonStop1.setSelected(false);
//
//        // ラジオボタンの設定を変更します。
//        if (itemSelected > 0) {
//
//            int intItem = Integer.parseInt(baseComboBox15.getSelectedCode());   // 対応進捗コンボボックス
//
//            if (ZEROHOU_CONTACT == intItem      // 0:0報連絡の場合
//             || REN_DEN == intItem              // 1:電力会社連絡の場合
//             || KAKETUKE_RE == intItem          // 2:駆付け要請の場合
//             || REN_END_CONTACT == intItem      // 5:終報連絡の場合
//             || EKNSA == intItem) {             // 6:最終検査の場合
//                baseRadiobuttonStart1.setEnabled(false);
//                baseRadiobuttonStop1.setEnabled(true);
//                baseRadiobuttonStart1.setSelected(false);
//                baseRadiobuttonStop1.setSelected(true);
//
//            // 上記以外の場合
//            } else {
//                baseRadiobuttonStart1.setEnabled(true);
//                baseRadiobuttonStop1.setEnabled(true);
//                baseRadiobuttonStart1.setSelected(false);
//                baseRadiobuttonStop1.setSelected(false);
//
//            }
//        }
      // IV-V1-2-1 削除終了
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
      // IV-V1-2-1 削除開始
//        // 一旦すべて削除します。
//        comboBox.setEnabled(true);
//        comboBox.removeAllItems();
//
//        // 空の要素を追加します。
//        BaseComboBoxItem empty = new BaseComboBoxItem("");
//        comboBox.addBaseComboBoxItem(empty);
//
//        int idx = 0;
//        if (dataList != null) {
//            for (int i = 0; i < dataList.size(); i++) {
//                Map row = (Map) dataList.get(i);
//                String code = null;
//                if (row.get(keyCode) != null) {
//                    code = row.get(keyCode).toString();
//                }
//                String view = null;
//                if (row.get(keyView) != null) {
//                    view = row.get(keyView).toString();
//                }
//
//                // 選択状態を判断します。
//                if (idx == 0 && selCode != null && code != null
//                        && (selCode.trim()).equals(code.trim())) {
//                    idx = i + 1;
//                }
//
//                // 付加情報をコードに追加します。
//                String addStr = "";
//                if (addCode != null) {
//                    if (row.get(addCode) != null) {
//                        addStr = row.get(addCode).toString();
//                    }
//                }
//                if (code != null) {
//                    code = addStr + code;
//                }
//
//                if (MHH.isDebug()) {
//                    MHH.debug("code=" + code + ",view=" + view);
//                }
//                BaseComboBoxItem item = new BaseComboBoxItem(view, code);
//                comboBox.addBaseComboBoxItem(item);
//
//            }
//        }
//        comboBox.setSelectedIndex(idx);
      // IV-V1-2-1 削除終了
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
      // IV-V1-2-1 削除開始
//        setComboboxList(comboBox, dataList, keyView, keyCode, selCode, null);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] StringをInteger.parseIntして返します。</p>
     * <p>[詳 細] 引数がNullの場合はNullValueConstants.INT_NULLを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param string int変換するString
     * @return n int値
     */
    private int parseInt(String string) {
      // IV-V1-2-1 削除開始
//        int n = NullValueConstants.INT_NULL;
//
//        // CWK2-0089 SI3 リソース改善 修正開始
////      try {
////          n = Integer.parseInt(string);
////      } catch (NumberFormatException nfe) {
////
////      }
//
//        try {
//            if  (string != null && !string.equals("")) {
//                n = Integer.parseInt(string);
//            }
//        }  catch (NumberFormatException nfe) {
//
//            //CWK2-0030FC2 修正開始
//            //// 警告ログを出力
//            //WarningLogHelper warningLogHelper = new WarningLogHelper();
//            //warningLogHelper.setExecutorName(FUNCTION_NAME);
//            //warningLogHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
//            //warningLogHelper.setMessageId("LF16001");
//            //warningLogHelper.setMessageValues(new String[] {string});
//            //warningLogHelper.setException(nfe);
//            //warningLogHelper.writeLog();
//            // エラーログを出力
//            ErrorLogHelper errorLogHelper = new ErrorLogHelper();
//            errorLogHelper.setExecutorName(FUNCTION_NAME);
//            errorLogHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
//            errorLogHelper.setMessageId("LF16001");
//            errorLogHelper.setMessageValues(new String[] {string});
//            errorLogHelper.setException(nfe);
//            errorLogHelper.writeLog();
//            //CWK2-0030FC2 修正終了
//        }
//        // CWK2-0089 SI3 リソース改善 修正終了
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更開始
//        return n;
        return Integer.MIN_VALUE;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 通知内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tutiNm 通知内容
     */
    private void setCombNoticeInfo(String tutiNm) {

      // IV-V1-2-1 削除開始
//        // XMLファイルを管理するクラスからの戻り値です。
//        String[][] strs = null;
//
//        try {
//            strs = ReadComboValueManager
//                    .getComboValues(this, "alarmNotice.xml");
//        } catch (ComwareConfigAccessException e) {
//            // CWK2-0089 SI3 リソース改善 追加開始
//            // 警告ログを出力
//            WarningLogHelper warningLogHelper = new WarningLogHelper();
//            warningLogHelper.setExecutorName(FUNCTION_NAME);
//            warningLogHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
//            warningLogHelper.setMessageId("LF16002");
//            warningLogHelper.setMessageValues(new String[] {"通知内容コンボボックス作成"});
//            warningLogHelper.setException(e);
//            warningLogHelper.writeLog();
//            // CWK2-0089 SI3 リソース改善 追加終了
//        }
//
//        int selectIndex = 0;
//        if (tutiNm != null) {
//            // 設定変更 and 通知内容(画面間パラメータ)設定有
//
//            // 通知内容(画面間パラメータ)をコンボボックスに設定
//            baseComboBox16.addBaseComboBoxItem(new BaseComboBoxItem(tutiNm));
//
//            if (strs != null) {
//                for (int i = 0; i < strs.length; i++) {
//                    // XML保持データをコンボボックスに設定
//                    BaseComboBoxItem item = new BaseComboBoxItem(strs[i][1], strs[i][0]);
//                    baseComboBox16.addBaseComboBoxItem(item);
//                    if (tutiNm.equals(strs[i][1])) {
//                        // XML保持データ == 通知内容(画面間パラメータ)
//
//                        selectIndex = i;
//
//                        // 通知内容(画面間パラメータ)をコンボボックスから削除
//                        baseComboBox16.removeItemAt(selectIndex);
//                    }
//                }
//            }
//        } else {
//            // 空要素の追加
//            baseComboBox16.addBaseComboBoxItem(new BaseComboBoxItem(""));
//            if (strs != null) {
//                for (int i = 0; i < strs.length; i++) {
//                    // XML保持データをコンボボックスに設定
//                    BaseComboBoxItem item = new BaseComboBoxItem(strs[i][1], strs[i][0]);
//                    baseComboBox16.addBaseComboBoxItem(item);
//                }
//            }
//        }
//
//        baseComboBox16.setSelectedIndex(selectIndex);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 激甚フラグチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西OPC識別コード
     * @return チェック結果
     */
    private boolean isGekijin(int opcSbtCd) {
      // IV-V1-2-1 削除開始
//        if ((opcSbtCd == OpsSbtCdConstants.EAST
//            && ClientCommonInfo.getInstance().getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)
//            || (opcSbtCd == OpsSbtCdConstants.WEST
//                && ClientCommonInfo.getInstance().getWestOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)) {
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            dialog = BaseDialog.createDialog(this,
//                    this.getTitle(),
//                    sdf.format(new Date()),
//                    DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_ERROR,
//                    "CZ00116");
//            endFlg = false;
//
//            // ダイアログを表示します。
//            dialog.showDialog();
//            return true;
//        }
      // IV-V1-2-1 削除終了
        return false;
    }

    /**
     * <p>[概 要] 端末共通情報を設定します。</p>
     * <p>[詳 細] コンボボックスの値検索のために設定します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setCilentInfo() {

      // IV-V1-2-1 削除開始
//        //端末共通情報オブジェクト
//        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//
//        // 全国端末区分
//        reqBO.setAllAreasClientFlg(clientInfo.isAllAreasClient());
//        // ブロック支店存在フラグ
//        if (clientInfo.getSitenCd() != null && clientInfo.getSitenCd().length > 0) {
//            reqBO.setSitenFlg(SystemAlarmSetupReqBO.SITEN_FLG_EXIST);
//        } else {
//            reqBO.setSitenFlg(SystemAlarmSetupReqBO.SITEN_FLG_NO);
//        }
//        // 激甚フラグを設定します。
//        reqBO.setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());
      // IV-V1-2-1 削除終了
    }
}

/*
 * $Log: SystemAlarmSetupCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
