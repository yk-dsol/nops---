package jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.Graphics;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JSpinner;
import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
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
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.base.util.XsltHelperException;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IAllAreaMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IMsgDialogCallBack;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.SComMonitoringAreaParamSetter;
import jp.co.ntt_f.ops.client.support.eventhistory.common.IEventMsgDialogCallBack;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp.EventHistoryDispAlarmCL;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp.EventHistoryDispCP;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp.EventHistoryDispMultiCL;
// v2_2-33 追加行
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp.EventHistoryDispPairCL;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp.IAlarmHistorySelCallBack;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilDataCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCL;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.IBilSrchCallBack;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfo.SupportInfoCL;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch.BilDataReqBO;
// CWK2-0040 SI4 により追加
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchDataBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchReqBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchResBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchTeisuuBO;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;

/**
 * <P>[概 要] イベント履歴検索設定画面です。</P>
 * <P>[詳 細] 特にありません。 </P>
 * <P>[備 考] 特にありません。 </P>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/02/09 CWK2-0069PT 対応。
 *            2006/04/17 CWK2-0067SI4 対応。
 *            2006/04/27CWK2-0107FC 対応。
 *            2006/05/02 CWK2-0246SI4 対応。
 *            2006/05/22 CWK2-0109SP 対応。
 *            2006/06/01 CWK2-0088PT2 対応。
 *            2006/06/13 CWK2-0153FC 対応。
 *            2006/07/31 CWK2-0059MA対応。
 *            2006/12/26 v2_2-33,49 変更。
 *            2007/03/14 CW22-0182SI 変更。
 *            2012/02/16 故障管理ID:0001405 対応。
 *            2026/03/23 IV-V1-2-1 対応。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p> $Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/02/09 千葉 哲也 CWK2-0069PT バグ修正
 * @author 2006/04/17 千葉 哲也 CWK2-0067SI4 検索実行時の画面非活性化のバグ修正
 * @author 2006/04/27 山口 優 CWK2-0107FC 対応
 * @author 2006/05/02 千葉 哲也 CWK2-0246SI4 対応
 * @author 2006/05/22 山口 優 CWK2-0109SP 画面表示件数閾値対応
 * @author 2006/06/01 山口 優 CWK2-0088PT2 画面表示項目変更対応
 * @author 2006/06/13 山口 優 CWK2-0153FC 2重起動抑制対応
 * @author 2006/07/31 山口 優 CWK2-0059MA 5000件随時読込み対応
 * @author 2006/12/26 松島 寿 v2_2-33,49 変更
 * @author 2007/03/14 松島 寿 CW22-0182SI 変更
 * @author 2012/02/16 方 頴慧 故障管理ID:0001405 対応
 * @author 2026/03/23 竹村 昇丸 IV-V1-2-1 変更
 */
public class EventHistorySrchCL extends AbstractSupportFrame implements
        IParameterReceiver, IMessageReceiver, IBilSrchCallBack,
        IAllAreaMessageReceiver, IAlarmHistorySelCallBack, IMsgDialogCallBack,
        IEventMsgDialogCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistorySrchCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDに画面IDを設定します。
     */
    private static final String FUNCTION_ID = "H010100";

    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "イベント履歴検索設定";

    /**
     * メッセージIDです。
     */
    private static final String MESSAGE_ID = "BH0001";

    /**
     * 必須チェックダイアログのメッセージＩＤです。
     */
    private static final String INPUT_REQUIRED_ERROR = "CZ00001";

    /**
     * 開始日時>終了日時の警告メッセージＩＤです。
     */
    private static final String NOT_RIGHTTIME_ERROR = "CH00009";

    // CWK2-0059MA 削除開始
    //    /**
    //     * 詳細データ件数が指定件を超えた場合のメッセージIDです。
    //     */
    //    private static final String OVER_MAXCOUNT_INFO_MSG = "CH00007";
    // CWK2-0059MA 削除終了

    /**
     * 単一画面表示するためのメッセージＩＤです（対応基本登録、対応履歴登録から呼ばれている場合）。
     */
    private static final String DIFFERENT_BASHIS_ERROR = "CH00003";

    /**
     * 単一画面表示するためのメッセージＩＤです（その他画面から呼ばれている場合）。
     */
    private static final String DIFFERENT_OTHERS_ERROR = "CH00004";

    // CWK2-0059MA 削除開始
    //    /**
    //     * 検索結果データ０件の場合のメッセージIDです。
    //     */
    //    private static final String DATA_ZERO_ERROR = "CZ00013";
    // CWK2-0059MA 削除終了

    /**
     * ファイル出力が失敗した場合のメッセージＩＤです。
     */
    private static final String FAILED_CSVOUT_ERROR = "CZ00112";

    /**
     * XSLT出力が失敗した場合のメッセージＩＤです。
     */
    private static final String FAILED_XSLT_ERROR = "CZ00112";

    /**
     * 帳票出力が失敗した場合のメッセージＩＤです。
     */
    private static final String FAILED_PRINT_ERROR = "CZ00115";

    /**
     * 現在日より未来の日付を指定した場合のメッセージＩＤです。
     */
    private static final String FUTURE_DATE_ERROR = "CZ00118";

    // CWK2-0067SI4 修正開始
    //    /**
    //     * 東西アクセスの場合に東西でエラーが発生した場合に出力するメッセージ ID です。
    //     */
    //    private static final String ALLAREA_ERROR_LOG = "CZ00125";
    //
    //    /**
    //     * 東西アクセスの場合に東でエラーが発生した場合に出力するメッセージ ID です。
    //     */
    //    private static final String EAST_ERROR_LOG = "CZ00124";
    //
    //    /**
    //     * 東西アクセスの場合に西でエラーが発生した場合に出力するメッセージ ID です。
    //     */
    //    private static final String WEST_ERROR_LOG = "CZ00123";
    // CWK2-0067SI4 修正終了

    /**
     * 定数「－」です。
     */
    private static final String STR_NULL = "－";

    // v2_2-33 追加開始
    /**
     * 警報種別（故障）です。
     */
    private static final int ALARM_KIND_TROUBLE = 1;

    /**
     * 警報種別（しきい値）です。
     */
    private static final int ALARM_KIND_SIKI = 2;
    // v2_2-33 追加終了

    /**
     * このクラスの唯一のインスタンスを格納する変数です。
     */
    private static EventHistorySrchCL thisInstance = null;

    /**
     * 遷移元フラグです。
     */
    private static int gamenFlg = EventHistorySrchCP.FROM_OTHERS;

    /**
     * 親画面です。
     */
    private AbstractFrame parentFrame = null;

    /**
     * 受取情報です。
     */
    private EventHistorySrchCP cp;

    /**
     * リクエスト情報です。
     */
    private EventHistorySrchReqBO[] reqBO;

    /**
     * 結果情報です。
     */
    private EventHistorySrchResBO[] resBO;

    /**
     * 対応中、小区分リスト（退避）です。
     */
    private List supportMSKbnList = null;

    /**
     * ダイアログです。
     */
    private BaseDialog dialog;

    /**
     * ダイアログ回答です。
     */
    private int dialogAnswer = NullValueConstants.INT_NULL;

    /**
     * 終了フラグです。
     */
    private boolean endFlg = false;

    /**
     * メインパネルです。
     */
    private DrowLineBasePanel mainPanel = null;

    /**
     * パネル1です。
     */
    private BasePanel panel1 = null;

    /**
     * パネル2です。
     */
    private BasePanel panel2 = null;

    /**
     * パネル3です。
     */
    private BasePanel panel3 = null;

    /**
     * パネル4です。
     */
    private BasePanel panel4 = null;

    /**
     * パネル5です。
     */
    private BasePanel panel5 = null;

    /**
     * パネル1です。
     */
    private BasePanel panel6 = null;

    /**
     * エリア：ラベルです。
     */
    private BaseLabel label1 = null;

    /**
     * エリア：コンボボックスです。
     */
    private BaseComboBox baseComboBox1 = null;

    /**
     * 県域：ラベルです。
     */
    private BaseLabel label2 = null;

    /**
     * 県域：コンボボックスです。
     */
    private BaseComboBox baseComboBox2 = null;

    /**
     * サービスセンタ：ラベルです。
     */
    private BaseLabel label3 = null;

    /**
     * サービスセンタ：コンボボックスです。
     */
    private BaseComboBox baseComboBox3 = null;

    /**
     * ビル：ラベルです。
     */
    private BaseLabel label4 = null;

    /**
     * ビル：コンボボックスです。
     */
    private BaseComboBox baseComboBox4 = null;

    /**
     * 設置フロア：ラベルです。
     */
    private BaseLabel label5 = null;

    /**
     * 設置フロア：コンボボックスです。
     */
    private BaseComboBox baseComboBox5 = null;

    /**
     * 設備・号器：ラベルです。
     */
    private BaseLabel label6 = null;

    /**
     * 設備・号器：コンボボックスです。
     */
    private BaseComboBox baseComboBox6 = null;

    /**
     * 設備資産管理会社：ラベルです。
     */
    private BaseLabel label7 = null;

    /**
     * 設備資産管理会社：コンボボックスです。
     */
    private BaseComboBox baseComboBox7 = null;

    /**
     * 設備資産管理事業所：ラベルです。
     */
    private BaseLabel label8 = null;

    /**
     * 設備資産管理事業所：コンボボックスです。
     */
    private BaseComboBox baseComboBox8 = null;

    /**
     * 設備群ラベルです。
     */
    private BaseLabel label9 = null;

    /**
     * 設備群コンボボックスです。
     */
    private BaseComboBox baseComboBox9 = null;

    /**
     * 大区分(右)ラベルです。
     */
    private BaseLabel label10 = null;

    // v2_2-33 削除開始
    ///**
    // * 故障コンボボックスです。
    // */
    // private BaseComboBox baseComboBox10 = null;
    // v2_2-33 削除終了

    // v2_2-33 削除開始
    ///**
    // * しきい値コンボボックスです。
    // */
    // private BaseComboBox baseComboBox11 = null;
    // v2_2-33 削除終了

    /**
     * 通信異常コンボボックスです。
     */
    private BaseComboBox baseComboBox12 = null;

    /**
     * 対応 中区分：ラベルです。
     */
    private BaseLabel label13 = null;

    /**
     * 対応 中区分：コンボボックスです。
     */
    private BaseComboBox baseComboBox13 = null;

    /**
     * 対応 小区分：ラベルです。
     */
    private BaseLabel label14 = null;

    /**
     * 対応 小区分：コンボボックスです。
     */
    private BaseComboBox baseComboBox14 = null;

    /**
     * 連絡・情報配信コンボボックスです。
     */
    private BaseComboBox baseComboBox15 = null;

    /**
     * 出力条件：ラベルです。
     */
    private BaseLabel label16 = null;

    /**
     * 出力条件：コンボボックスです。
     */
    private BaseComboBox baseComboBox16 = null;

    /**
     * 遠隔制御コンボボックスです。
     */
    private BaseComboBox baseComboBox17 = null;

    /**
     * 中区分：ラベルです。
     */
    private BaseLabel label19 = null;

    /**
     * 小区分：ラベルです。
     */
    private BaseLabel label20 = null;

    /**
     * 大区分：ラベルです。
     */
    private BaseLabel label21 = null;

    /**
     * 開始日時(時)ラベルです。
     */
    private BaseLabel label31 = null;

    /**
     * 開始日時(分)ラベルです。
     */
    private BaseLabel label32 = null;

    /**
     * 終了日時(時)ラベルです。
     */
    private BaseLabel label33 = null;

    /**
     * 終了日時(分)ラベルです。
     */
    private BaseLabel label34 = null;

    /**
     * 開始日時(YYYY/MM/DD)ラベルです。
     */
    private BaseLabel label35 = null;

    /**
     * 終了日時(YYYY/MM/DD)ラベルです。
     */
    private BaseLabel label36 = null;

    /**
     * クリアボタンです。
     */
    private BaseButton button1 = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton button2 = null;

    /**
     * ビル検索ボタンです。
     */
    private BaseButton button3 = null;

    /**
     * 実行ボタンです。
     */
    private BaseButton button4 = null;

    /**
     * 印刷ボタンです。
     */
    private BaseButton button5 = null;

    /**
     * ファイル出力ボタンです。
     */
    private BaseButton button6 = null;

    // v2_2-33 追加開始
    /**
     * 警報種別ボタン（故障）です。
     */
    private BaseButton button7 = null;
    // v2_2-33 追加終了

    // v2_2-33 追加開始
    /**
     * 警報種別ボタン（しきい値）です。
     */
    private BaseButton button8 = null;
    // v2_2-33 追加終了

    /**
     * 警報チェックボックスです。
     */
    private BaseCheckBox checkBox1 = null;

    /**
     * 故障チェックボックスです。
     */
    private BaseCheckBox checkBox2 = null;

    /**
     * 停電チェックボックスです。
     */
    private BaseCheckBox checkBox3 = null;

    /**
     * 故障・停電にＢ系含むチェックボックスです。
     */
    private BaseCheckBox checkBox4 = null;

    /**
     * しきい値チェックボックスです。
     */
    private BaseCheckBox checkBox5 = null;

    /**
     * 通信異常チェックボックスです。
     */
    private BaseCheckBox checkBox6 = null;

    /**
     * 通信異常に業務規制含むチェックボックスです。
     */
    private BaseCheckBox checkBox7 = null;

    /**
     * 診断情報チェックボックスです。
     */
    private BaseCheckBox checkBox8 = null;

    /**
     * 試験情報チェックボックスです。
     */
    private BaseCheckBox checkBox9 = null;

    /**
     * 対応チェックボックスです。
     */
    private BaseCheckBox checkBox10 = null;

    /**
     * 連絡・情報配信チェックボックスです。
     */
    private BaseCheckBox checkBox11 = null;

    /**
     * 遠隔制御チェックボックスです。
     */
    private BaseCheckBox checkBox12 = null;

    /**
     * 操作チェックボックスです。
     */
    private BaseCheckBox checkBox13 = null;

    /**
     * システム警報試験チェックボックスです。
     */
    //IV-V1-2-1 削除行
    //private BaseCheckBox checkBox14 = null;

    /**
     * 開始日時です。
     */
    private BaseCalendarPanel calendarPanel1 = null;

    /**
     * 終了日時です。
     */
    private BaseCalendarPanel calendarPanel2 = null;

    /**
     * Calendarインスタンスです。
     */
    private Calendar gCalendar = Calendar.getInstance();

    /**
     * 開始日時(時)スピンボタンです。
     */
    private BaseSpinner spinner1 = null;

    /**
     * 開始日時(分)スピンボタンです。
     */
    private BaseSpinner spinner2 = null;

    /**
     * 終了日時(時)スピンボタンです。
     */
    private BaseSpinner spinner3 = null;

    /**
     * 終了日時(分)スピンボタンです。
     */
    private BaseSpinner spinner4 = null;

    /**
     * 操作コンボボックスです。
     */
    private BaseComboBox baseComboBox18 = null;

    /**
     * 電話、FAX、メールテキストフィールドです。
     */
    private BaseTextField textField1 = null;

    /**
     * ビル検索の子画面から遷移パラメータを受けるためのインターフェースです。
     */
    final IBilSrchCallBack callBackBil = this;

    /**
     * ビル検索の子画面から受け取った遷移パラメータです。
     */
    private List delivListBil = null;

    /**
     * イベント有効・無効フラグです。
     */
    private boolean invalFlg = true;

    /**
     * 東西端末区分です。
     */
    private final int opcKbn = Integer.parseInt(ClientCommonInfo.getInstance()
            .getConnOpcKbn());

    /**
     * 処理区分（実行か、印刷か、ファイル出力か）です。
     */
    private int syoriKbn = 0;

    /**
     * CSV処理区分の警報です。
     */
    private static final int CSV_SYORI_ALARM = 1;

    /**
     * CSV処理区分の複合です。
     */
    private static final int CSV_SYORI_MULTI = 2;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(EventHistorySrchCL.class);

    /**
     * ダイアログ表示フラグです。
     */
    protected boolean dialogShowFlag = false;

    /**
     * ダイアログです。
     */
    protected BaseDialog theDialog;
    // 故障管理ID:0001405 削除開始
    ///**
    // * 処理件数オーバー時のダイアログ表示フラグです。
    // */
    //protected boolean overdialogShowFlag = false;
    // 故障管理ID:0001405 削除終了

    // CWK2-0109SP 追加開始
    /**
     * 画面表示件数オーバー時のダイアログ表示フラグです。
     */
    protected boolean dispLimitFlag = false;

    // CWK2-0109SP 追加終了
    // 故障管理ID:0001405 削除開始
    ///**
    // * 処理件数オーバー時のダイアログです。
    // */
    //protected EventHistorySrchDialog overDialog;
    // 故障管理ID:0001405 削除終了
    /**
     * 東西サーバー接続エラー時のダイアログ表示フラグです。
     */
    protected boolean opcErrorFlag = false;

    // v2_2-33 追加開始
    /**
     * 警報種別選択ダイアログです。
     */
    protected EventHistorySelectAlarmKindDialogCL selectAlarmKindDialog = null;

    /**
     * 警報種別選択ダイアログ表示フラグです。
     */
    private int selectAlarmKindDialogFlag = 0;
    // v2_2-33 追加終了

    /**
     * クライアントエラー発生フラグです。
     */
    protected boolean clErrorFlag = false;

    /**
     * イベント履歴表示（警報）です。
     */
    protected EventHistoryDispAlarmCL newAlForm;

    /**
     * イベント履歴表示（複合）です。
     */
    protected EventHistoryDispMultiCL newMlForm;

    // v2_2-33 追加開始
    /**
     * イベント履歴表示（発生・復旧ペア）です。
     */
    protected EventHistoryDispPairCL newPrForm = null;
    // v2_2-33 追加終了

    // CWK2-0059MA 追加開始
    /**
     * ビル検索画面
     */
    private BilSrchCL bilSrchCL;

    // CWK2-0059MA 追加終了

    /**
     * 検索用最大件数です。
     */
    private int iAllCount = 0;

    /**
     * ダイアログメッセージIDです。
     */
    private String[] dialogMessageId = { null, null };

    /**
     * ダイアログメッセージです。
     */
    private String[] dialogMessage = { null, null };

    /**
     * 東西OPC識別CDです。
     */
    private int[] opcSbtCd = { NullValueConstants.INT_NULL,
            NullValueConstants.INT_NULL };

    // CWK2-0059MA 削除開始
    //    /**
    //     * 検索表示閾値です。
    //     */
    //    private int maxSearchCnt = 0;
    //
    //    // CWK2-0109SP 追加開始
    //    /**
    //     * 画面表示閾値です。
    //     */
    //    private int dispLimitCnt = 0;
    //    // CWK2-0109SP 追加終了
    // CWK2-0059MA 削除終了

    // CWK2-0067SI4 修正開始
    /**
     * 一覧画面遷移フラグです。
     */
    private boolean transListFlg = false;

    // CWK2-0067SI4 修正終了

    // CWK2-0109SP 追加開始
    /**
     * ボタン押下処理区分のデフォルト値です。
     */
    public static final int SYORI_KBN_DEFAULT = 0;

    /**
     * ボタン押下処理区分の検索です。
     */
    public static final int SYORI_KBN_SEARCH = 1;

    /**
     * ボタン押下処理区分の印刷・ファイル出力です。
     */
    public static final int SYORI_KBN_PRINTFILE = 2;

    // v2_2-33 追加開始
    /**
     * 警報種別値初期値です。
     */
    private static final int SRCH_TYPE_SHOKI = 31;
    // v2_2-33 追加終了

    /**
     * ボタン押下処理区分です。
     */
    private int syoriButtonKbn = SYORI_KBN_DEFAULT;

    // CWK2-0109SP 追加開始

    // v2_2-33 追加開始
    /**
     * 警報種別値（故障）です。
     */
    private int troubleSrchType = SRCH_TYPE_SHOKI;

    /**
     * 警報種別値（しきい値）です。
     */
    private int sikiSrchType = SRCH_TYPE_SHOKI;
    // v2_2-33 追加終了

    // 故障管理ID:0001405 追加開始
    /**
     * 画面表示必要データ総件数です。
     */
    private int[] dipDataMax = {NullValueConstants.INT_NULL, NullValueConstants.INT_NULL};
    // 故障管理ID:0001405 追加終了

    /**
     * <p>
     * [概 要] 一覧画面から再検索時に生成したインスタンスを開放します。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * <p>
     * [履 歴] 2006/05/30 CWK2-0040SI4対応により追加。
     * </p>
     * 
     * @param dispPtn
     *            一覧表示パターン 警報、複合
     */
    public void releaseDispCL(String dispPtn) {

        if ((EventHistorySrchDataBO.LIST_PTN_ALARM).equals(dispPtn)) {

            // 警報フォーマット
            newAlForm = null;
        } else if ((EventHistorySrchDataBO.LIST_PTN_MULTI).equals(dispPtn)) {

            // 複合フォーマット
            newMlForm = null;
        // v2_2-33 変更開始
        // }
        } else if ((EventHistorySrchDataBO.LIST_PTN_PAIR).equals(dispPtn)) {
            newPrForm = null;
        }
        // v2_2-33 変更終了
    }

    /**
     * <p>
     * [概 要] 共通パネルクラスを拡張したクラスです。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * <p>
     * [環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J
     * </p>
     * <p>
     * Copyright(c) 2005 NTT FACILITIES. All rights reserved.
     * </p>
     * <P>
     * $Revision: 1.1.1.1 $
     * </P>
     * 
     * @author 千葉 哲也
     */
    public class DrowLineBasePanel extends BasePanel {

        /**
         * <P>
         * [概 要] コンストラクタです。
         * </P>
         * <P>
         * [詳 細] 特にありません。
         * </P>
         * <P>
         * [備 考] 特にありません。
         * </P>
         */
        public DrowLineBasePanel() {
        }

        /**
         * <p>
         * [概 要] パネルに線を引くクラスです。
         * </p>
         * <p>
         * [詳 細] 特にありません。
         * </p>
         * <p>
         * [備 考] 特にありません。
         * </p>
         * 
         * @param grf
         *            グラフィッククラス
         */
        public void paint(Graphics grf) {
            super.paint(grf);
            grf.setClip(null);
            grf.drawLine(90, 291, 140, 291); // 故障
            grf.drawLine(115, 291, 115, 501); // 縦線
            grf.drawLine(115, 321, 140, 321); // 停電
            grf.drawLine(115, 381, 140, 381); // しきい値
            grf.drawLine(115, 411, 140, 411); // 通信異常
            grf.drawLine(115, 471, 140, 471); // 診断情報
            grf.drawLine(115, 501, 140, 501); // 試験情報
            grf.drawLine(499, 291, 570, 291); // 対応
            grf.drawLine(556, 321, 570, 321); // 連絡・配信
            grf.drawLine(523, 351, 570, 351); // 遠隔制御
            grf.drawLine(499, 381, 570, 381); // 操作
        }
    }

    /**
     * <P>
     * [概 要] ダイアログのボタン押下結果を受けます。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @param answer
     *            ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        dialogAnswer = answer;
        // 故障管理ID:0001405 修正開始
        // 件数オーバー時の処理確認ダイアログの場合
        //if (overdialogShowFlag && !endFlg) {
        //    receiveOverDialogAnswer(dialogAnswer);
        //    // 東西サーバー接続エラー時
        //} else if (opcErrorFlag) {
        if (opcErrorFlag) {
        // 故障管理ID:0001405  修正終了    
            // ０件のエラー時以外再検索する
            // CWK2-0109SP 修正行
            //            if (iAllCount > 0) {
            if (iAllCount > 0 && !dispLimitFlag) {
                receiveOpcErrorDialogAnswer(dialogAnswer);
            }
            opcErrorFlag = false;
        } else {
            if ((answer == DialogConstants.YES_OPTION || answer == DialogConstants.OK_OPTION)
                    && endFlg) {

                // 一覧画面が表示されている時は破棄します。
                if (newAlForm != null) {
                    newAlForm.dispose();
                    newAlForm = null;
                } else if (newMlForm != null) {
                    newMlForm.dispose();
                    newMlForm = null;
                // v2_2-33 変更開始
                // }
                } else if (newPrForm != null) {
                    newPrForm.dispose();
                    newPrForm = null;
                }
                // v2_2-33 変更終了

                // 画面を閉じます。
                closeActionPerformed();
            }
        }
        endFlg = false;
    }

    /**
     * <P>[概 要] 件数オーバー時のダイアログのボタン押下結果を受けます。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * <P>[履 歴] 故障管理ID:0001405 削除</P>
     * @param dialogAnswer
     *            ボタン押下結果
     */
    //public void receiveOverDialogAnswer(int dialogAnswer) {
    //
    //    // 件数オーバーダイアログ
    //    overdialogShowFlag = true;
    //
    //    // 再検索を選んだ場合です。
    //    if (dialogAnswer == DialogConstants.YES_OPTION) {
    //        // 処理継続用のフラグをクリア
    //        overdialogShowFlag = false;
    //        opcErrorFlag = false;
    //        return;
    //        // 継続、ファイル出力の場合です。
    //    } else if (dialogAnswer == DialogConstants.NO_OPTION
    //            || dialogAnswer == DialogConstants.OK_OPTION) {
    //
    //        // 例外が発生したOPCには接続しない
    //        unAccessErrorOpc(reqBO);
    //        // 検索区分に検索実行を設定
    //        setSearchKbn(reqBO);
    //
    //        // ファイル出力の場合
    //        if (dialogAnswer == DialogConstants.OK_OPTION) {
    //            syoriKbn = EventHistorySrchReqBO.SYORI_FILE;
    //        }
    //        // 検索実行処理を非同期で行うスレッド
    //        EventHistorySrchExecThread thrd = new EventHistorySrchExecThread(
    //                this, reqBO, true, true, false);
    //        thrd.start();
    //    }
    //}

    /**
     * <P>
     * [概 要] 警報種別選択ダイアログの押下結果を受けます。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * <P>
     * [履 歴]  V2_2-33 追加
     * </P>
     *
     * @param answer ボタン押下結果
     * @param srchType 検索条件
     */
    public void receiveAlarmKindDialogAnswer(int answer, int srchType) {

        if (answer == DialogConstants.OK_OPTION) {
            // ＯＫボタンの場合
            if (selectAlarmKindDialogFlag == ALARM_KIND_TROUBLE) {
                // 警報種別（故障）から起動されていた場合
                troubleSrchType = srchType;
            } else if (selectAlarmKindDialogFlag == ALARM_KIND_SIKI) {
                // 警報種別（しきい値）から起動されていた場合
                sikiSrchType = srchType;
            }
        }
    }

    /**
     * <P>
     * [概 要] イベントスレッドからパラメータ取得を行いエラー判断を行います。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @param ewCount
     *            東西カウント
     * @param maxSearchCnt
     *            画面表示必要な総件数
     * @param dispLimitCnt
     *            画面表示制限件数
     * @param recAllCnt
     *            東西合計取得件数
     * @param dialogMessageId
     *            エラーID
     * @param dialogMessage
     *            エラーメッセージ
     * @param blnMsgFlg
     *            ダイアログ有無フラグ
     */
    // 故障管理ID:0001405 修正開始
    // CWK2-0059MA 修正開始
    //    public void receiveParamSet(int ewCount, int recAllCnt,
    //public void receiveParamSet(int ewCount, int maxSearchCnt,
    //        int dispLimitCnt, int recAllCnt, String[] dialogMessageId,
    //        String[] dialogMessage, boolean blnMsgFlg) {
    public void receiveParamSet(int ewCount,int[] maxSearchCnt,
                int dispLimitCnt, int recAllCnt, String[] dialogMessageId,
                String[] dialogMessage, boolean blnMsgFlg) {
    // 故障管理ID:0001405 修正終了
        // 故障管理ID:0001405 削除行
        //int srchKbn = 0;
        dialogShowFlag = false;
        // 故障管理ID:0001405 削除行
        //overdialogShowFlag = false;
        opcErrorFlag = false;

        // 片OPC接続の場合
        if (ewCount == 1) {
            // 故障管理ID:0001405 削除開始
            //if (reqBO[0] != null) {
            //    srchKbn = reqBO[0].getSrchKbn();
            //}
            // 故障管理ID:0001405 削除終了
            // CWK2-0067SI4 修正開始
            // エラーメッセージが存在する場合
            if (blnMsgFlg) {
                this.dialogMessageId[0] = dialogMessageId[0];
                opcErrorFlag = true;
            }
            // CWK2-0067SI4 修正終了
            // 故障管理ID:0001405 追加開始
            // 画面表示必要な件数を設定
            this.dipDataMax[0] = maxSearchCnt[0];
            // 故障管理ID:0001405 追加終了
            // 東西（全国）処理の場合
        } else if (ewCount == 2) {
            // 故障管理ID:0001405 削除開始
            //if (reqBO[0] != null) {
            //    srchKbn = reqBO[0].getSrchKbn();
            //} else if (reqBO[1] != null) {
            //    srchKbn = reqBO[1].getSrchKbn();
            //}
            // 故障管理ID:0001405 削除終了
            // エラー有りでダイアログ有りの場合
            if ((dialogMessageId[0] != null || dialogMessageId[1] != null)
                    && blnMsgFlg) {
                this.dialogMessageId[0] = dialogMessageId[0];
                this.dialogMessageId[1] = dialogMessageId[1];
                opcErrorFlag = true;
            }
            // 故障管理ID:0001405 追加開始
            // 画面表示必要な件数を設定
            this.dipDataMax[0] = maxSearchCnt[0];
            this.dipDataMax[1] = maxSearchCnt[1];
            // 故障管理ID:0001405 追加終了
        }

        // 0件エラーの場合
        if (recAllCnt == 0) {
            dialogShowFlag = true;
            // 閾値超過エラーの場合（件数カウント時）
            // CWK2-0109SP 修正開始
            //        } else if (recAllCnt > maxSearchCnt
        // 故障管理ID:0001405 修正開始
        //} else if ((recAllCnt >= maxSearchCnt && recAllCnt <= dispLimitCnt)
        //        && srchKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT
        //        && syoriButtonKbn == EventHistorySrchCL.SYORI_KBN_SEARCH) {
        //    // CWK2-0109SP 修正終了
        //    overdialogShowFlag = true;
         }
        //  故障管理ID:0001405 修正終了

        // CWK2-0109SP 追加開始
        if (recAllCnt > dispLimitCnt) {
            dispLimitFlag = true;
        }
        // CWK2-0109SP 追加終了
    }

    /**
     * <P>
     * [概 要] 東西サーバー接続エラー時のダイアログのボタン押下結果を受けます。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @param dialogAnswer
     *            ボタン押下結果
     */
    public void receiveOpcErrorDialogAnswer(int dialogAnswer) {

        // ＯＫボタン押下時
        if (dialogAnswer == DialogConstants.OK_OPTION) {

            // 例外が発生したOPCには接続しない
            unAccessErrorOpc(reqBO);
            // 検索区分に検索実行を設定
            setSearchKbn(reqBO);

            // CWK2-0109SP 修正開始
            //            if (syoriKbn == EventHistorySrchReqBO.SYORI_JIKKO) {
            //                // 検索実行処理を非同期で行うスレッド
            //                EventHistorySrchExecThread thrd = new
            // EventHistorySrchExecThread(this, reqBO, true, true, false);
            //                thrd.start();
            //            } else if (syoriKbn == EventHistorySrchReqBO.SYORI_FILE
            //                    || syoriKbn == EventHistorySrchReqBO.SYORI_PRINT) {
            //                // 画面表示処理を非同期で行うスレッド
            //                EventHistoryOutPutThread thrd = new
            // EventHistoryOutPutThread(this, resBO, true);
            //                thrd.start();
            //            }
            // 検索実行処理を非同期で行うスレッド
            EventHistorySrchExecThread thrd = new EventHistorySrchExecThread(
                    this, reqBO, true, true, false);
            thrd.start();
            // CWK2-0109SP 修正終了
        }
    }

    /**
     * <P>
     * [概 要] 画面終了時に呼ばれます。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     */
    public void closeActionPerformed() {
        // インスタンスをクリアします。
        thisInstance = null;

        if (cp != null && parentFrame != null) {
            if (cp.getGamenFlg() == EventHistorySrchCP.FROM_SUPPORT_INFO
                    && parentFrame instanceof IAlarmHistorySelCallBack) {
                // 親画面を活性化
                parentFrame.setEnabled(true);
            }
        }

        // フレームを破棄
        dispose();
    }

    /**
     * <P>
     * [概 要] 画面間パラメータを設定します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @param newParameter
     *            画面間パラメータ
     */
    public void receiveParameter(Object newParameter) {
        receiveParameter(null, newParameter);
    }

    /**
     * <P>
     * [概 要] 画面間パラメータを設定します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @param newParentFrame
     *            親画面
     * @param newParameter
     *            画面間パラメータ 4
     */
    public void receiveParameter(AbstractFrame newParentFrame,
            Object newParameter) {

        parentFrame = newParentFrame;
        if (newParameter != null) {
            // 画面間パラメータを取得します。
            cp = (EventHistorySrchCP) newParameter;
            // パラメータの整合性をチェックします。
            gamenFlg = cp.getGamenFlg();
            // 遷移元画面フラグが０，１，２以外の場合、０とします。
            if (gamenFlg != EventHistorySrchCP.FROM_OTHERS
                    && gamenFlg != EventHistorySrchCP.FROM_SUPPORT_HISTORY
                    && gamenFlg != EventHistorySrchCP.FROM_SUPPORT_INFO) {
                cp.setGamenFlg(EventHistorySrchCP.FROM_OTHERS);
                gamenFlg = EventHistorySrchCP.FROM_OTHERS;
            }
            // 基本登録の場合、モーダルにする
            if (cp != null && parentFrame != null) {
                if (cp.getGamenFlg() == EventHistorySrchCP.FROM_SUPPORT_INFO
                        && parentFrame instanceof IAlarmHistorySelCallBack) {
                    // 親画面を活性化
                    parentFrame.setEnabled(false);
                }
            }

            // 画面固定項目の生成
            doInitDisplay();

            // サーバから初期情報を取得し、画面に表示します。
            getInitData();

            // クリア、ビル検索 、実行、印刷、ファイル出力ボタン不活性解除
            button1.setEnabled(true);
            button3.setEnabled(true);
            button4.setEnabled(true);
            button5.setEnabled(true);
            button6.setEnabled(true);
        }
    }

    /**
     * <P>
     * [概 要] コンストラクタです。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @param iconifiedFlag
     *            フラグです。
     */
    protected EventHistorySrchCL(boolean iconifiedFlag) {
        super(iconifiedFlag);
    }

    /**
     * <P>
     * [概 要] コンストラクタです。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     */
    public EventHistorySrchCL() {
        super(true);
        initialize();
    }

    /**
     * <p>
     * [概 要] このクラスのインスタンスを返します。
     * </p>
     * <p>
     * [詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @return このクラスのインスタンス
     */
    public static EventHistorySrchCL getInstance() {

        // インスタンスが作成されていなければ新たに作成する。
        if (!isExistInstance()) {
            EventHistorySrchCL.thisInstance = new EventHistorySrchCL();
        }

        return thisInstance;
    }

    /**
     * <p>
     * [概 要] このクラスのインスタンスが作成されているかどうかを判定します。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @return このクラスのインスタンスが作成されているかを表すフラグ
     */
    public static boolean isExistInstance() {
        return thisInstance == null ? false : true;
    }

    /**
     * <p>
     * [概 要] このクラスのインスタンスが作成されている場合警告メッセージを返します。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @param newGamenFlg
     *            遷移元画面フラグ
     * @return 警告メッセージId
     */
    public static String[] getAlarmMessageId(int newGamenFlg) {
        String[] msgId = new String[] { "", "" };
        if (isExistInstance()) {
            // 対応基本系とその他の画面で表示している場合
            if (gamenFlg != newGamenFlg
                    || (newGamenFlg == EventHistorySrchCP.FROM_SUPPORT_INFO && newGamenFlg == gamenFlg)
                    || newGamenFlg == EventHistorySrchCP.FROM_SUPPORT_HISTORY) {
                if (gamenFlg == EventHistorySrchCP.FROM_SUPPORT_INFO) {
                    if (gamenFlg != newGamenFlg) {
                        // CWK2-0153FC 修正行
                        //                        msgId[0] = DIFFERENT_OTHERS_ERROR;
                        msgId[0] = DIFFERENT_BASHIS_ERROR;
                        msgId[1] = "対応基本登録";
                    } else {
                        msgId[0] = DIFFERENT_OTHERS_ERROR;
                    }
                } else if (gamenFlg == EventHistorySrchCP.FROM_SUPPORT_HISTORY) {
                    msgId[0] = DIFFERENT_BASHIS_ERROR;
                    msgId[1] = "対応履歴登録";
                } else {
                    msgId[0] = DIFFERENT_OTHERS_ERROR;
                }
                // その他
            } else if (newGamenFlg == EventHistorySrchCP.FROM_OTHERS) {
                msgId[0] = DIFFERENT_OTHERS_ERROR;
            }
        }
        return msgId;
    }

    /**
     * <P>
     * [概 要] 初期処理を実行します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     */
    private void initialize() {
        // 機能IDを設定
        this.setFunctionId(FUNCTION_ID);

        // タイトル
        this.setTitle(FUNCTION_NAME);

        // 実行時及び本番環境ではコメントアウト(VisualEditor編集用)
        //this.setBounds(0, 0, 1000, 700);
        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
        //IV-V1-2-1 修正行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1000, 700));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1000 + GraphicsUtil.WINDOW_MARGIN_LEFT
             + GraphicsUtil.WINDOW_MARGIN_RIGHT, 700 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        this.setContentPane(getMainPanel());

        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();

        // 「エリアコンボボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(baseComboBox1);
        // 「県域コンボボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(baseComboBox2);
        // 「サービスセンタコンボボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(baseComboBox3);
        // 「クリアボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(button1);
        // 「ビルコンボボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(baseComboBox4);
        // 「ビルボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(button3);
        // 「設備フロアコンボボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(baseComboBox5);
        // 「設備・号器コンボボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(baseComboBox6);
        // 「資産管理会社」をフォーカスオーダー次に設定
        order.addOrderComponent(baseComboBox7);
        // 「資産管理事業所」をフォーカスオーダー次に設定
        order.addOrderComponent(baseComboBox8);
        // 「設備群」をフォーカスオーダー次に設定
        order.addOrderComponent(baseComboBox9);
        // 「警報チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(checkBox1);
        // 「故障チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(checkBox2);
        // v2_2-33 削除開始
        // 「故障コンボボックス」をフォーカスオーダー次に設定
        // order.addOrderComponent(baseComboBox10);
        // v2_2-33 削除終了

        // v2_2-33 追加開始
        // 「警報種別ボタン（故障）」をフォーカスオーダー次に設定
        order.addOrderComponent(button7);
        // v2_2-33 追加終了

        // 「停電チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(checkBox3);
        // 「故障・停電にＢ系含むチェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(checkBox4);
        // 「しきい値チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(checkBox5);
        // v2_2-33 削除開始
        // 「しきい値コンボボックス」をフォーカスオーダー次に設定
        // order.addOrderComponent(baseComboBox11);
        // v2_2-33 削除終了

        // v2_2-33 追加開始
        // 「警報種別ボタン（しきい値）」をフォーカスオーダー次に設定
        order.addOrderComponent(button8);
        // v2_2-33 追加終了

        // 「通信異常チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(checkBox6);
        // 「通信異常コンボボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(baseComboBox12);
        // 「通信異常に業務規制含むチェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(checkBox7);
        // 「診断情報チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(checkBox8);
        // 「試験情報チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(checkBox9);
        // 「対応チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(checkBox10);
        // 「対応中区分コンボボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(baseComboBox13);
        // 「対応小区分コンボボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(baseComboBox14);
        // 「連絡・情報配信チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(checkBox11);
        // 「連絡・情報小区分コンボボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(baseComboBox15);
        // 「遠隔制御チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(checkBox12);
        // 「遠隔制御コンボボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(baseComboBox17);
        // 「操作チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(checkBox13);
        // 「操作中区分コンボボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(baseComboBox18);
        // 「システム警報試験チェックボックス」をフォーカスオーダー次に設定
        //IV-V1-2-1 削除行
        //order.addOrderComponent(checkBox14);
        // 「開始日時テキスト」をフォーカスオーダー次に設定
        order.addOrderComponent(calendarPanel1.getDateTxtFld());
        // 「開始日時ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(calendarPanel1.getCalendarBtn());
        // 「開始日時(時)スピンボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(((JSpinner.NumberEditor) spinner1.getEditor())
                .getTextField());
        // 「開始日時(分)スピンボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(((JSpinner.NumberEditor) spinner2.getEditor())
                .getTextField());
        // 「終了日時テキスト」をフォーカスオーダー次に設定
        order.addOrderComponent(calendarPanel2.getDateTxtFld());
        // 「終了日時ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(calendarPanel2.getCalendarBtn());
        // 「終了日時(時)スピンボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(((JSpinner.NumberEditor) spinner3.getEditor())
                .getTextField());
        // 「終了日時(分)スピンボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(((JSpinner.NumberEditor) spinner4.getEditor())
                .getTextField());
        // 「出力条件コンボボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(baseComboBox16);
        // 「実行ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(button4);
        // 「印刷ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(button5);
        // 「ファイル出力ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(button6);
        // 「閉じるボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(button2);

        // フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(order);

        // コンボボックス非活性（サーバへ送信不可）
        baseComboBox1.setEnabled(false);
        baseComboBox2.setEnabled(false);
        baseComboBox3.setEnabled(false);
        baseComboBox4.setEnabled(false);
        baseComboBox5.setEnabled(false);
        baseComboBox6.setEnabled(false);
        baseComboBox7.setEnabled(false);
        baseComboBox8.setEnabled(false);

        // クリア、ビル検索 、実行、印刷、ファイル出力ボタン不活性
        button1.setEnabled(false);
        button3.setEnabled(false);
        button4.setEnabled(false);
        button5.setEnabled(false);
        button6.setEnabled(false);

    }

    /**
     * <P>
     * [概 要] 画面中固定項目の表示（初期のみ）を実行します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     */
    private void doInitDisplay() {
        // 開始日付、終了日付
        Date dt = new Date();
        gCalendar.setTime(dt);
        gCalendar.add(Calendar.DATE, -1);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");

        // 開始日時（年月日）
        calendarPanel1.setDate(dateFormat.format(gCalendar.getTime()));

        // 開始日時（時）
        spinner1.setValue(new Integer(gCalendar.get(Calendar.HOUR_OF_DAY)));
        // 開始日時（分）
        spinner2.setValue(new Integer(gCalendar.get(Calendar.MINUTE)));
        // 終了日時（時）
        spinner3.setValue(new Integer(gCalendar.get(Calendar.HOUR_OF_DAY)));
        // 終了日時（分）
        spinner4.setValue(new Integer(gCalendar.get(Calendar.MINUTE)));
        // 終了日時（年月日）
        gCalendar.add(Calendar.DATE, 1);
        calendarPanel2.setDate(dateFormat.format(gCalendar.getTime()));

        // 出力条件
        BaseComboBoxItem item;
        item = new BaseComboBoxItem("発生・復旧時間", Integer
                .toString(EventHistoryDispCP.OUTPUT_HAHUDT_TIME_SERIES));
        baseComboBox16.addBaseComboBoxItem(item);
        item = new BaseComboBoxItem("警報画面表示時間", Integer
                .toString(EventHistoryDispCP.OUTPUT_DISPDT_TIME_SERIES));
        baseComboBox16.addBaseComboBoxItem(item);
        item = new BaseComboBoxItem("発生・復旧ペア", Integer
                .toString(EventHistoryDispCP.OUTPUT_HAHUDT_PAIR));
        baseComboBox16.addBaseComboBoxItem(item);
    }

    /**
     * <P>
     * [概 要] 初期データを取得します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     */
    private void getInitData() {
        // リクエストＢＯを作成
        reqBO = new EventHistorySrchReqBO[1];
        reqBO[0] = new EventHistorySrchReqBO();

        // メッセージIDをセットする
        reqBO[0].setMessageId(MESSAGE_ID);

        // 東西OPC区分を設定
        setParamOpcKbn(reqBO[0]);

        // エリア検索範囲ＯＰＣ識別ＣＤをセット
        if (!(ClientCommonInfo.getInstance()).isAllAreasClient()) {
            reqBO[0].setOpssbtCd(opcKbn);
        }

        // 処理区分をセット
        reqBO[0].setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);

        // 送信元機能名をセット
        reqBO[0].setSenderFunctionId(FUNCTION_ID);
        reqBO[0].setSenderFunctionName(FUNCTION_NAME);

        // コンボボックスの検索タイプをセットします。
        String srchType = getInitSrchType(reqBO[0], cp, false);
        reqBO[0].setSrchType(srchType);
        // 初期表示フラグ
        reqBO[0].setInitFlg(0);

        // 端末共通情報をリクエスト情報に設定します。
        setCilentInfo(reqBO[0]);
        // 初期表示処理を非同期で行うスレッド
        endFlg = true;
        SComEventThread thrd = new SComEventThread(this, reqBO[0]);
        thrd.start();
    }

    /**
     * <P>
     * [概 要] 検索タイプ（初期表示画面用）を取得します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @param req
     *            リクエスト
     * @param newCp
     *            画面間パラメータです
     * @param isClear
     *            クリア時を表すフラグです
     * @return 検索タイプ
     */
    private String getInitSrchType(EventHistorySrchReqBO req,
            EventHistorySrchCP newCp, boolean isClear) {

        // 検索フラグ
        String[] srchFlg = { "", "", "", "", "", "", "", "", "" };
        String srchType = "";
        for (int i = 0; i < srchFlg.length; i++) {
            srchFlg[i] = EventHistorySrchReqBO.SEARCH_TYPE_0;
        }
        String wkStr = null;

        // 検索条件１
        // ブロック支店CDです。
        int wkInt = newCp.getSitenCd();
        req.setSitenCd(wkInt);
        srchFlg[0] = EventHistorySrchReqBO.SEARCH_TYPE_1;
        if (wkInt != NullValueConstants.INT_NULL) {
            srchFlg[1] = EventHistorySrchReqBO.SEARCH_TYPE_1;
        }

        // 県域支店CDです。
        wkInt = newCp.getEigyoCd();
        if (!srchFlg[1].equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
            if (wkInt != NullValueConstants.INT_NULL) {
                req.setEigyoCd(wkInt);
                srchFlg[2] = EventHistorySrchReqBO.SEARCH_TYPE_1;
            }
        }

        // サービスセンタCDです。
        wkInt = newCp.getScCd();
        if (!srchFlg[2].equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
            if (wkInt != NullValueConstants.INT_NULL) {
                req.setScCd(wkInt);
                srchFlg[3] = EventHistorySrchReqBO.SEARCH_TYPE_1;
            }
        }

        // ビルIDです。
        wkStr = newCp.getBillId();
        if (!srchFlg[3].equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
            if (wkStr != null && wkStr.length() > 0) {
                req.setBillId(wkStr);
                srchFlg[4] = EventHistorySrchReqBO.SEARCH_TYPE_1;
            }
        }

        // フロアCDの設定
        wkInt = newCp.getFloorCd();
        if (!srchFlg[4].equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
            if (wkInt != NullValueConstants.INT_NULL) {
                req.setFloorCd(wkInt);
                srchFlg[5] = EventHistorySrchReqBO.SEARCH_TYPE_1;
            }
        }

        // 設備IDの設定
        wkStr = newCp.getSotiId();
        if (!srchFlg[5].equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
            if (wkStr != null) {
                wkStr = wkStr.trim();
                req.setSotiId(wkStr);
            }
        }

        // 検索条件２
        // クリアボタン押下時に検索条件２はクリアしません。
        if (!isClear) {
            // 資産管理会社CDの設定
            wkInt = newCp.getSisnkaiCd();
            // 資産管理会社の検索タイプをセットします。
            srchFlg[6] = EventHistorySrchReqBO.SEARCH_TYPE_1;
            if (wkInt != NullValueConstants.INT_NULL) {
                req.setSisnkaiCd(wkInt);
                srchFlg[7] = EventHistorySrchReqBO.SEARCH_TYPE_1;
                // 資産管理事業所CDをセットします。
                if (newCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
                    req.setSisnjgshCd(newCp.getSisnjgshCd());
                }
            }

            // 設備群CDの設定
            wkInt = newCp.getSotignCd();
            // 設備群の検索タイプをセットします。
            srchFlg[8] = EventHistorySrchReqBO.SEARCH_TYPE_1;
            if (wkInt != NullValueConstants.INT_NULL) {
                req.setSotignCd(wkInt);
            }
        }

        // 検索タイプを生成します。
        for (int j = 0; j < srchFlg.length; j++) {
            srchType = srchType + srchFlg[j];
        }
        return srchType;
    }

    /**
     * <p>
     * [概 要] サーバからのメッセージ受信通知を受けます。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @param message
     *            メッセージ。
     */
    public void receiveMessage(ICsMessage message) {

        // 電文のチェック
        if (message.getMessageId().equals(MESSAGE_ID)) {
            // デシジョンタイプの取得
            int desType = reqBO[0].getDesisionType();

            resBO = new EventHistorySrchResBO[1];
            resBO[0] = new EventHistorySrchResBO();

            resBO[0] = (EventHistorySrchResBO) message;
            // 電文結果チェック
            if (resBO[0].isProcessResultError()) {
                if (resBO[0].getProcessResult().equals(
                        ProcessResultConstants.ERROR)) {
                    return;
                }
            }

            // ダイヤログボックスの終了フラグ初期値に設定します。
            dialogShowFlag = false;
            // 故障管理ID:0001405 削除行
            //overdialogShowFlag = false;

            // 初期表示、コンボボックス選択時。
            if (desType == AbstractSupportRequestMsgBO.DESISION_TYPE_P_1) {
                // CWK2-0059MA 削除開始
                //                // 閾値移送
                //                if (resBO.length >= 1
                //                    && resBO[0].getCountDataMax() != NullValueConstants.INT_NULL)
                // {
                //                    resBO[0].setCountDataMax(resBO[0].getCountDataMax());
                //                    maxSearchCnt = resBO[0].getCountDataMax();
                //                    // CWK2-0109SP 追加開始
                //                    if (resBO[0].getCountDispLimit() !=
                // NullValueConstants.INT_NULL) {
                //                        resBO[0].setCountDispLimit(resBO[0].getCountDispLimit());
                //                        dispLimitCnt = resBO[0].getCountDispLimit();
                //                    }
                //                    // CWK2-0109SP 追加終了
                //                } else if (resBO.length == 2
                //                            && resBO[1].getCountDataMax() != NullValueConstants.INT_NULL)
                // {
                //                    resBO[1].setCountDataMax(resBO[1].getCountDataMax());
                //                    maxSearchCnt = resBO[1].getCountDataMax();
                //                    // CWK2-0109SP 追加開始
                //                    if (resBO[1].getCountDispLimit() !=
                // NullValueConstants.INT_NULL) {
                //                        resBO[1].setCountDispLimit(resBO[1].getCountDispLimit());
                //                        dispLimitCnt = resBO[1].getCountDispLimit();
                //                    }
                //                    // CWK2-0109SP 追加終了
                //                }
                // CWK2-0059MA 削除終了
                SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        String srchType = reqBO[0].getSrchType();
                        // 下位のコンボボックスが１件の場合に連動させる為の値を取得します。
                        if (resBO[0].getSrchType() != null
                                && !reqBO[0].getSrchType().equals("")) {
                            srchType = resBO[0].getSrchType();
                        }

                        // 画面（検索条件１、検索条件２）表示します。
                        doSrchConditionDisplay(srchType);
                        // 初期化
                        resBO[0].setSrchType(null);

                        if (reqBO[0].getInitFlg() == 0) {
                            // 画面（イベント区分）表示します。
                            doEventKbnDisplay();
                        }
                    }
                });
            }
        }
    }

    /**
     * <p>
     * [概 要] サーバからのメッセージ受信通知を受けます。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @param message
     *            サーバーからの結果電文。
     */
    public void receiveMessage(ICsMessage[] message) {
        // 受信電文のエラーチェック
        if (!chkMessage(message)) {
            // OPCエラー発生時
            opcErrorFlag = false;
            dialogShowFlag = false;
            // 故障管理ID:0001405 削除行
            //overdialogShowFlag = false;
            return;
        }

        int desType = 0;
        // デシジョンタイプの取得
        if (reqBO[0] != null) {
            desType = reqBO[0].getDesisionType();
        } else if (reqBO.length == 2 && reqBO[1] != null) {
            desType = reqBO[1].getDesisionType();
        } else {
            // デシジョンタイプ取得不可により終了
            return;
        }

        // サーバーからの結果電文を設定＆電文エラーチェック
        if (setReceiveParam(message)) {
            // エラー時はダイアログ作成後に処理終了
            return;
        }

        // 初期表示、コンボボックス選択時。
        if (desType == AbstractSupportRequestMsgBO.DESISION_TYPE_P_1) {
            // CWK2-0059MA 削除開始
            //            // 閾値移送
            //            if (resBO.length >= 1
            //                && resBO[0].getCountDataMax() != NullValueConstants.INT_NULL) {
            //                resBO[0].setCountDataMax(resBO[0].getCountDataMax());
            //                maxSearchCnt = resBO[0].getCountDataMax();
            //                // CWK2-0109SP 追加開始
            //                if (resBO[0].getCountDispLimit() != NullValueConstants.INT_NULL)
            // {
            //                    resBO[0].setCountDispLimit(resBO[0].getCountDispLimit());
            //                    dispLimitCnt = resBO[0].getCountDispLimit();
            //                }
            //                // CWK2-0109SP 追加終了
            //            } else if (resBO.length == 2
            //                        && resBO[1].getCountDataMax() != NullValueConstants.INT_NULL) {
            //                resBO[1].setCountDataMax(resBO[1].getCountDataMax());
            //                maxSearchCnt = resBO[1].getCountDataMax();
            //                // CWK2-0109SP 追加開始
            //                if (resBO[1].getCountDispLimit() != NullValueConstants.INT_NULL)
            // {
            //                    resBO[1].setCountDispLimit(resBO[1].getCountDispLimit());
            //                    dispLimitCnt = resBO[1].getCountDispLimit();
            //                }
            //                // CWK2-0109SP 追加終了
            //            }
            // CWK2-0059MA 削除終了
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    String srchType = reqBO[0].getSrchType();
                    // 下位のコンボボックスが１件の場合に連動させる為の値を取得します。
                    if (resBO[0].getSrchType() != null
                            && !reqBO[0].getSrchType().equals("")) {
                        srchType = resBO[0].getSrchType();
                    }

                    // 画面（検索条件１、検索条件２）表示します。
                    doSrchConditionDisplay(srchType);
                    // 初期化
                    resBO[0].setSrchType(null);

                    if (reqBO[0].getInitFlg() == 0) {
                        // 画面（イベント区分）表示します。
                        doEventKbnDisplay();
                    }
                }
            });
            // 検索ボタン押下して抽出件数を取得した後の処理です。
        } else if (desType == AbstractSupportRequestMsgBO.DESISION_TYPE_P_2) {
            // 検索実行時
            // 東西のデータを元に表示画面へ遷移します。
            showEventHistoryDisp(resBO);
        }
    }

    /**
     * <p>
     * [概 要] サーバーからの電文のチェックを行います。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @param message
     *            サーバーからの結果電文。
     * @return boolean 処理続行可能
     */
    public boolean chkMessage(ICsMessage[] message) {

        // 受信電文エラー時
        if (message == null
                || (message.length == 1 && message[0] == null)
                || (message.length == 2 && (message[0] == null && message[1] == null))) {
            return false;
        }

        // 電文メッセージ判断
        if (message.length == 1) {
            if (!(message[0].getMessageId().equals(MESSAGE_ID))) {
                return false;
            }
        } else if (message.length == 2) {
            if (message[0] != null) {
                if (!(message[0].getMessageId().equals(MESSAGE_ID))) {
                    return false;
                }
            }
            if (message[1] != null) {
                if (!(message[1].getMessageId().equals(MESSAGE_ID))) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * <p>
     * [概 要] 処理に必要なパラメータの設定を行います。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @param message
     *            サーバーからの結果電文。
     * @return 電文エラーの有無
     */
    public boolean setReceiveParam(ICsMessage[] message) {

        // 片OPC接続時
        if (message.length == 1) {
            resBO = new EventHistorySrchResBO[1];
            resBO[0] = new EventHistorySrchResBO();
            resBO[0] = (EventHistorySrchResBO) message[0];
            opcSbtCd[0] = resBO[0].getOpcSbtCd();
            dialogMessageId[0] = resBO[0].getDialogMessageId();
            dialogMessage[0] = resBO[0].getDialogMessage();
            iAllCount = resBO[0].getCount();

            // 電文結果エラーチェック
            if (resBO[0].isProcessResultError()) {
                if ((resBO[0].getProcessResult()
                        .equals(ProcessResultConstants.ERROR))) {
                    return true;
                }
                // CWK2-0067SI4 修正開始
            // 故障管理ID:0001405 修正開始
                // エラー（ワーニング）ダイアログが表示される場合
            //} else if (dialogShowFlag || overdialogShowFlag || opcErrorFlag) {
            } else if (dialogShowFlag || opcErrorFlag) {
            // 故障管理ID:0001405 修正終了
                return true;
                // CWK2-0067SI4 修正終了
            }
            // 東西OPC接続時
        } else if (message.length == 2) {
            // 片OPCがエラーの為、エラー側に接続しない為
            if (message[0] == null || message[1] == null) {
                // クライアントエラー発生フラグ
                clErrorFlag = true;
                resBO = new EventHistorySrchResBO[1];
                resBO[0] = new EventHistorySrchResBO();

                int srchKbn = 0;
                // 検索タイプの取得
                if (reqBO[0] != null) {
                    srchKbn = reqBO[0].getSrchKbn();
                } else if (reqBO[1] != null) {
                    srchKbn = reqBO[1].getSrchKbn();
                }

                if (message[0] != null) {
                    resBO[0] = (EventHistorySrchResBO) message[0];
                    reqBO[1] = null;
                } else if (message[1] != null) {
                    resBO[0] = (EventHistorySrchResBO) message[1];
                    // CWK2-0109SP 修正開始
                    //                    reqBO[0] = null;
                    reqBO[0] = reqBO[1];
                    reqBO[1] = null;
                    // CWK2-0109SP 修正終了
                }
                opcSbtCd[0] = resBO[0].getOpcSbtCd();
                dialogMessageId[0] = resBO[0].getDialogMessageId();
                dialogMessage[0] = resBO[0].getDialogMessage();
                iAllCount = resBO[0].getCount();

                // 電文結果エラーチェック
                if (resBO[0].isProcessResultError()) {
                    if ((resBO[0].getProcessResult()
                            .equals(ProcessResultConstants.ERROR))) {
                        return true;
                    }
                } else if (srchKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
                    return true;

                    // CWK2-0067SI4 修正開始
                // 故障管理ID:0001405 修正開始
                    // エラー（ワーニング）ダイアログが表示される場合
                //} else if (dialogShowFlag || overdialogShowFlag || opcErrorFlag) {
                } else if (dialogShowFlag || opcErrorFlag) {
                // 故障管理ID:0001405 修正終了
                    return true;
                    // CWK2-0067SI4 修正終了
                }

            } else {
                resBO = new EventHistorySrchResBO[2];
                resBO[0] = new EventHistorySrchResBO();
                resBO[1] = new EventHistorySrchResBO();
                resBO[0] = (EventHistorySrchResBO) message[0];
                resBO[1] = (EventHistorySrchResBO) message[1];
                opcSbtCd[0] = resBO[0].getOpcSbtCd();
                opcSbtCd[1] = resBO[1].getOpcSbtCd();
                dialogMessageId[0] = resBO[0].getDialogMessageId();
                dialogMessageId[1] = resBO[1].getDialogMessageId();
                dialogMessage[0] = resBO[0].getDialogMessage();
                dialogMessage[1] = resBO[0].getDialogMessage();
                iAllCount = resBO[0].getCount();
                iAllCount += resBO[1].getCount();

                // 電文結果エラーチェック
                if (resBO[0].isProcessResultError()
                        || resBO[1].isProcessResultError()) {
                    if ((resBO[0].getProcessResult().equals(
                            ProcessResultConstants.ERROR) && resBO[1]
                            .getProcessResult().equals(
                                    ProcessResultConstants.ERROR))) {

                        // 両OPCでエラー発生時は処理しない
                        return true;
                    // 故障管理ID:0001405 修正開始
                        // エラー（ワーニング）ダイアログが表示される場合
                    //} else if (dialogShowFlag || overdialogShowFlag
                    //        || opcErrorFlag) {
                    } else if (dialogShowFlag || opcErrorFlag) {
                    // 故障管理ID:0001405 修正終了
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * <p>
     * [概 要] 処理区分の設定を行います。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @param message
     *            サーバーからの結果電文。
     * @return 電文エラーの有無
     */
    public boolean setReceiveParam(ICsMessage message) {

        // 東西OPCパラメータ設定
        resBO = new EventHistorySrchResBO[1];
        resBO[0] = new EventHistorySrchResBO();
        resBO[0] = (EventHistorySrchResBO) message;
        opcSbtCd[0] = resBO[0].getOpcSbtCd();
        dialogMessageId[0] = resBO[0].getDialogMessageId();
        dialogMessage[0] = resBO[0].getDialogMessage();
        iAllCount = resBO[0].getCount();

        // 電文結果エラーチェック
        if (resBO[0].isProcessResultError()) {
            if ((resBO[0].getProcessResult()
                    .equals(ProcessResultConstants.ERROR))) {
                return true;
            }
        }

        return false;
    }

    /**
     * <p>
     * [概 要] 処理区分に検索実行の設定を行います。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @param reqBO
     *            リクエスト情報
     */
    public void setSearchKbn(EventHistorySrchReqBO[] reqBO) {

        // 検索区分に検索実行を設定
        if ((ClientCommonInfo.getInstance()).isAllAreasClient()
                && baseComboBox1.getSelectedIndex() == 0) {
            // 実行処理を設定します。
            if (reqBO[0] != null) {
                reqBO[0].setSrchKbn(EventHistorySrchReqBO.SEARCH_KBN_DETAIL);
                // 故障管理ID:0001405 追加開始
                // 画面表示必要な件数を設定
                reqBO[0].setCountDataMax(dipDataMax[0]);
                // 故障管理ID:0001405 追加終了
            }
            if (reqBO[1] != null) {
                reqBO[1].setSrchKbn(EventHistorySrchReqBO.SEARCH_KBN_DETAIL);
                // 故障管理ID:0001405 追加開始
                // 画面表示必要な件数を設定
                reqBO[1].setCountDataMax(dipDataMax[1]);
                // 故障管理ID:0001405 追加終了
            }
        } else {
            if (reqBO[0] != null) {
                // 実行処理を設定します。
                reqBO[0].setSrchKbn(EventHistorySrchReqBO.SEARCH_KBN_DETAIL);
                // 故障管理ID:0001405 追加開始
                // 画面表示必要な件数を設定
                reqBO[0].setCountDataMax(dipDataMax[0]);
                // 故障管理ID:0001405 追加終了
            }
        }
    }

    /**
     * <p>
     * [概 要] 接続できないOPCへの接続をしない制御を行います。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @param reqBO
     *            リクエスト情報
     */
    public void unAccessErrorOpc(EventHistorySrchReqBO[] reqBO) {

        // 通常の検索時の場合
        if (dialogMessageId[0] != null) {
            // CWK2-0067SI4 修正開始
            //            if (reqBO[0] != null
            //                && reqBO[0].getSrchKbn() ==
            // EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
            //                reqBO[0] = null;
            //            }
            if (reqBO[0] != null) {
                reqBO[0] = null;
            }
            // CWK2-0067SI4 修正終了
        }
        if (dialogMessageId[1] != null) {
            // CWK2-0067SI4 修正開始
            //            if (reqBO[1] != null
            //                && reqBO[1].getSrchKbn() ==
            // EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
            //                reqBO[1] = null;
            //            }
            if (reqBO[1] != null) {
                reqBO[1] = null;
            }
            // CWK2-0067SI4 修正終了
        }
    }

    /**
     * <P>
     * [概 要] イベント区分部分画面表示（初期のみ）。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     */
    private void doEventKbnDisplay() {
        // 遷移元画面ID
        int fromType = cp.getGamenFlg();

        // v2_2-33 削除開始
        // 警報、故障の小区分
        //setComboboxList(baseComboBox10, resBO[0].getTroubleSKbnResultList(),
        //        EventHistorySrchResBO.EVENT_S_NM,
        //        EventHistorySrchResBO.EVENT_S_CD, null);
        // 警報、閾値の小区分
        //setComboboxList(baseComboBox11, resBO[0].getSikiSKbnResultList(),
        //        EventHistorySrchResBO.EVENT_S_NM,
        //        EventHistorySrchResBO.EVENT_S_CD, null);
        // v2_2-33 削除終了

        // 警報、通信異常の小区分
        setComboboxList(baseComboBox12, resBO[0].getCommErrSKbnResultList(),
                EventHistorySrchResBO.EVENT_S_NM,
                EventHistorySrchResBO.EVENT_S_CD, null);
        // 対応中、小区分リストの退避
        supportMSKbnList = resBO[0].getSupportMSKbnResultList();

        if (fromType == EventHistorySrchCP.FROM_SUPPORT_HISTORY) {
            // 対応履歴登録画面から遷移した場合
            // 対応（中区分）
            List newList = new ArrayList();
            for (int i = 0; i < supportMSKbnList.size(); i++) {
                Map wkmap = (Map) supportMSKbnList.get(i);
                String mcode = wkmap.get(EventHistorySrchResBO.EVENT_M_CD)
                        .toString();
                // 中区分が対応履歴のデータのみリストにセット
                if (EventHistorySrchTeisuuBO.SUPPORT_HIST.equals(mcode)) {
                    newList.add(wkmap);
                }
            }
            setComboboxList(baseComboBox13, newList,
                    EventHistorySrchResBO.EVENT_M_NM,
                    EventHistorySrchResBO.EVENT_M_CD, null);

            // 連絡・情報配信（小区分)
            setComboboxList(baseComboBox15,
                    resBO[0].getContactSKbnResultList(),
                    EventHistorySrchResBO.EVENT_S_NM,
                    EventHistorySrchResBO.EVENT_S_CD, null);
            // 遠隔制御（中区分)
            setComboboxList(baseComboBox17, resBO[0].getRemoteMKbnResultList(),
                    EventHistorySrchResBO.EVENT_M_NM,
                    EventHistorySrchResBO.EVENT_M_CD, null);

            // 操作（中区分)
            List eventList = new ArrayList();
            List eventMKbnList = resBO[0].getEventMKbnResultList();
            for (int i = 0; i < eventMKbnList.size(); i++) {
                Map wkmap = (Map) eventMKbnList.get(i);
                String mcode = wkmap.get(EventHistorySrchResBO.EVENT_M_CD)
                        .toString();
                // 中区分が警報確認のデータのみリストにセット
                if (EventHistorySrchTeisuuBO.ALARM_CONFIRM_M.equals(mcode)) {
                    eventList.add(wkmap);
                }
            }
            setComboboxList(baseComboBox18, eventList,
                    EventHistorySrchResBO.EVENT_M_NM,
                    EventHistorySrchResBO.EVENT_M_CD, null);

            // 表示データが１件の場合の処理（ブランクを合わせて２件）
            if (baseComboBox18.getItemCount() == 2) {
                baseComboBox18.setSelectedIndex(-1);
            }
            // システム警報試験
            //IV-V1-2-1 削除行
            //checkBox14.setEnabled(false);
        } else if (fromType == EventHistorySrchCP.FROM_SUPPORT_INFO) {
            // 対応情報登録画面から遷移した場合
            // 対応（中区分）
            checkBox10.setEnabled(false);
            baseComboBox13.setEnabled(false);
            baseComboBox14.setEnabled(false);

            // 連絡・情報配信（小区分)
            checkBox11.setEnabled(false);
            baseComboBox15.setEnabled(false);

            // 遠隔制御（中区分)
            checkBox12.setEnabled(false);
            baseComboBox17.setEnabled(false);

            // 操作（中区分)
            checkBox13.setEnabled(false);
            baseComboBox18.setEnabled(false);

            // システム警報試験
            //IV-V1-2-1 削除行
            //checkBox14.setEnabled(false);
        } else {
            // 対応履歴登録、対応情報登録以外の画面から遷移した場合
            // 対応（中区分）
            setComboboxList(baseComboBox13, resBO[0]
                    .getSupportMSKbnResultList(),
                    EventHistorySrchResBO.EVENT_M_NM,
                    EventHistorySrchResBO.EVENT_M_CD, null);
            // 連絡・情報配信（小区分)
            setComboboxList(baseComboBox15,
                    resBO[0].getContactSKbnResultList(),
                    EventHistorySrchResBO.EVENT_S_NM,
                    EventHistorySrchResBO.EVENT_S_CD, null);
            // 遠隔制御（中区分)
            setComboboxList(baseComboBox17, resBO[0].getRemoteMKbnResultList(),
                    EventHistorySrchResBO.EVENT_M_NM,
                    EventHistorySrchResBO.EVENT_M_CD, null);
            // 操作（中区分)
            setComboboxList(baseComboBox18, resBO[0].getEventMKbnResultList(),
                    EventHistorySrchResBO.EVENT_M_NM,
                    EventHistorySrchResBO.EVENT_M_CD, null);
        }

        // 活性・不活性の設定
        checkBox1.setSelected(true);

        // v2_2-33 削除開始
        //baseComboBox10.setEnabled(false);
        //baseComboBox11.setEnabled(false);
        // v2_2-33 削除終了

        // v2_2-33 追加開始
        // 警報種別ボタンを不活性にする。
        button7.setEnabled(false);
        button8.setEnabled(false);
        // v2_2-33 追加終了

        baseComboBox12.setEnabled(false);
        baseComboBox13.setEnabled(false);
        baseComboBox14.setEnabled(false);
        baseComboBox15.setEnabled(false);
        baseComboBox16.setEnabled(false);
        baseComboBox17.setEnabled(false);
        baseComboBox18.setEnabled(false);

        // 警告チェックボックス
        checkBox1ActionPerformed();
    }

    /**
     * <P>
     * [概 要] 画面表示（検索条件１、検索条件２部分の画面表示）です。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @param srchType
     *            検索種別
     */
    private void doSrchConditionDisplay(String srchType) {
        // 検索種別
        String sitenFlg = srchType.substring(0, 1);
        String eigyoFlg = srchType.substring(1, 2);
        String scFlg = srchType.substring(2, 3);
        String billFlg = srchType.substring(3, 4);
        String floorFlg = srchType.substring(4, 5);
        String setubiFlg = srchType.substring(5, 6);
        String sisanFlg = srchType.substring(6, 7);
        String sisjmFlg = srchType.substring(7, 8);
        String sotiGnFlg = srchType.substring(8, 9);

        // イベントを無効にする
        invalFlg = true;
        String selCode = "";
        boolean oyaFlg = false;

        // エリアコンボボックス
        if (!sitenFlg.equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
            selCode = "";
            if (reqBO[0].getSitenCd() != NullValueConstants.INT_NULL) {
                selCode = Integer.toString(reqBO[0].getSitenCd());
            }
            setComboboxList(baseComboBox1, resBO[0].getAreaResultList(),
                    EventHistorySrchResBO.SITEN_NM,
                    EventHistorySrchResBO.SITEN_CD, selCode,
                    EventHistorySrchResBO.OPSSBT_CD);

        }
        oyaFlg = (baseComboBox1.getSelectedIndex() > 0);

        // 県域コンボボックス
        if (oyaFlg && !eigyoFlg.equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
            selCode = "";
            if (reqBO[0].getEigyoCd() != NullValueConstants.INT_NULL) {
                selCode = Integer.toString(reqBO[0].getEigyoCd());
            }
            baseComboBox2.setEnabled(true);
            setComboboxList(baseComboBox2, resBO[0].getPreRegResultList(),
                    EventHistorySrchResBO.EIGYO_NM,
                    EventHistorySrchResBO.EIGYO_CD, selCode);

        }
        oyaFlg = (baseComboBox2.getSelectedIndex() > 0);

        // サービスセンタコンボボックス
        if (oyaFlg && !scFlg.equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
            selCode = "";
            if (reqBO[0].getScCd() != NullValueConstants.INT_NULL) {
                selCode = Integer.toString(reqBO[0].getScCd());
            }
            baseComboBox3.setEnabled(true);
            setComboboxList(baseComboBox3, resBO[0].getServCntResultList(),
                    EventHistorySrchResBO.SC_NM, EventHistorySrchResBO.SC_CD,
                    selCode);

        }
        oyaFlg = (baseComboBox3.getSelectedIndex() > 0);

        // ビルコンボボックス
        if (oyaFlg && !billFlg.equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
            selCode = "";
            if (reqBO[0].getBillId() != null) {
                selCode = reqBO[0].getBillId();
            }
            baseComboBox4.setEnabled(true);
            setComboboxList(baseComboBox4, resBO[0].getBilResultList(),
                    EventHistorySrchResBO.BILL_NM,
                    EventHistorySrchResBO.BILL_ID, selCode);

        }
        oyaFlg = (baseComboBox4.getSelectedIndex() > 0);

        // フロアコンボボックス
        if (oyaFlg && !floorFlg.equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
            selCode = "";
            if (reqBO[0].getFloorCd() != NullValueConstants.INT_NULL) {
                selCode = Integer.toString(reqBO[0].getFloorCd());
            }
            baseComboBox5.setEnabled(true);
            setComboboxList(baseComboBox5, resBO[0].getFloorResultList(),
                    EventHistorySrchResBO.FLOOR_NM,
                    EventHistorySrchResBO.FLOOR_CD, selCode);

        }
        oyaFlg = (baseComboBox5.getSelectedIndex() > 0);

        // 設備・号器コンボボックス
        if (oyaFlg && !setubiFlg.equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
            selCode = "";
            if (reqBO[0].getSotiId() != null) {
                selCode = reqBO[0].getSotiId().trim();
            }
            baseComboBox6.setEnabled(true);
            setComboboxList(baseComboBox6, resBO[0].getSetubiResultList(),
                    EventHistorySrchResBO.SOTI_NM1,
                    EventHistorySrchResBO.SOTI_ID, selCode);

        }

        // 資産管理会社コンボボックス
        if (!sisanFlg.equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
            selCode = "";
            if (reqBO[0].getSisnkaiCd() != NullValueConstants.INT_NULL) {
                selCode = Integer.toString(reqBO[0].getSisnkaiCd());
            }
            baseComboBox7.setEnabled(true);
            setComboboxList(baseComboBox7, resBO[0].getMngCompResultList(),
                    EventHistorySrchResBO.SISNKAI_NM,
                    EventHistorySrchResBO.SISNKAI_CD, selCode);

        }
        oyaFlg = (baseComboBox7.getSelectedIndex() > 0);

        // 資産管理事業所コンボボックス
        if (oyaFlg && !sisjmFlg.equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
            selCode = "";
            if (reqBO[0].getSisnjgshCd() != NullValueConstants.INT_NULL) {
                selCode = Integer.toString(reqBO[0].getSisnjgshCd());
            }
            baseComboBox8.setEnabled(true);
            setComboboxList(baseComboBox8, resBO[0]
                    .getEquipMngOfficeResultList(),
                    EventHistorySrchResBO.SISNJGSH_NM,
                    EventHistorySrchResBO.SISNJGSH_CD, selCode);

        }

        // 設備群コンボボックス
        if (!sotiGnFlg.equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
            selCode = "";
            if (reqBO[0].getSotignCd() != NullValueConstants.INT_NULL) {
                selCode = Integer.toString(reqBO[0].getSotignCd());
            }
            baseComboBox9.setEnabled(true);
            setComboboxList(baseComboBox9, resBO[0].getEquiGroupResultList(),
                    EventHistorySrchResBO.SOTIGN_NM,
                    EventHistorySrchResBO.SOTIGN_CD, selCode);

        }

        invalFlg = false;
    }

    /**
     * <P>
     * [概 要] チェックボックス選択状態変更時に呼ばれます。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     */
    public void checkBox1ActionPerformed() {
        // 警報チェックボックス選択時
        // チェックボックスの配列を生成する
        BaseCheckBox[] cbx = new BaseCheckBox[] { checkBox2, checkBox3,
                checkBox4, checkBox5, checkBox6, checkBox7, checkBox8,
                checkBox9 };

        // v2_2-33 変更開始
        // コンボボックスの配列を生成する
        //BaseComboBox[] cmx = new BaseComboBox[] { baseComboBox10,
        //        baseComboBox11, baseComboBox12 };
        // コンボボックスの配列を生成する
        BaseComboBox[] cmx = new BaseComboBox[] {baseComboBox12 };
        // v2_2-33 変更終了

        // コンボボックスの不活性
        for (int j = 0; j < cmx.length; j++) {
            cmx[j].setSelectedIndex(-1);
            cmx[j].setEnabled(false);
        }

        // v2_2-33 追加開始
        // ボタンの配列を生成する。
        BaseButton[] bts = new BaseButton[] {button7, button8 };

        for (int k = 0; k < bts.length; k++) {
            bts[k].setEnabled(false);
        }
        // v2_2-33 追加終了

        // チェックボックスの活性、不活性制御
        if (checkBox1.isSelected()) {
            for (int i = 0; i < cbx.length; i++) {
                cbx[i].setSelected(false);
                if (i == 2 || i == 5) {
                    cbx[i].setEnabled(false);
                } else {
                    cbx[i].setEnabled(true);
                }
            }

            // 対応情報登録画面からの場合、診断情報と試験情報が不活性
            if (cp != null
                    && cp.getGamenFlg() == EventHistorySrchCP.FROM_SUPPORT_INFO) {
                checkBox9.setEnabled(false);
                checkBox8.setEnabled(false);
            } else if (cp != null
                    && cp.getGamenFlg() == EventHistorySrchCP.FROM_SUPPORT_HISTORY) {
                checkBox8.setEnabled(false);
            }

            // 警告以外の大区分が選択されていない場合、出力条件コンボボックスが活性
            if (!checkBox10.isSelected() && !checkBox11.isSelected()
            //IV-V1-2-1 修正開始
            //        && !checkBox12.isSelected() && !checkBox13.isSelected()
            //        && !checkBox14.isSelected()) {
                      && !checkBox12.isSelected() && !checkBox13.isSelected()) {
            //IV-V1-2-1 修正終了
                // 出力条件活性
                baseComboBox16.setEnabled(true);
                // 印刷ボタン活性
                button5.setEnabled(true);
            } else {
                // 出力条件不活性
                baseComboBox16.setEnabled(false);
                // 印刷ボタン不活性
                button5.setEnabled(false);
            }
            // CWK2-0107FC 修正開始
            // 実行ボタン
            button4.setEnabled(true);
            // ファイル出力ボタン
            button6.setEnabled(true);
            // CWK2-0107FC 修正終了

        } else {
            // 警報チェックボックス釈放時
            for (int i = 0; i < cbx.length; i++) {
                cbx[i].setSelected(false);
                cbx[i].setEnabled(false);
            }
            // 出力条件不活性
            baseComboBox16.setEnabled(false);
            // 印刷ボタン不活性
            button5.setEnabled(false);
        }
    }

    /**
     * <P>
     * [概 要] チェックボックス選択状態変更時に呼ばれます。
     * </P>
     * <P>
     * 大区分未選択時、ボタンの不活性化を行います。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] CWK2-0107FC 対応により追加。
     * </P>
     */
    public void unSelectChkBoxActionPerformed() {
        if (!(checkBox1.isSelected() || checkBox10.isSelected()
                || checkBox11.isSelected() || checkBox12.isSelected()
        //IV-V1-2-1 修正行
        //        || checkBox13.isSelected() || checkBox14.isSelected())) {
                || checkBox13.isSelected())) {

            // 実行ボタン不活性化
            button4.setEnabled(false);
            // 印刷ボタン不活性化
            button5.setEnabled(false);
            // ファイル出力ボタン不活性化
            button6.setEnabled(false);
        }
    }

    /**
     * <P>
     * [概 要] 警報チェックボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 警報チェックボックス
     */
    private BaseCheckBox getCheckBox1() {
        if (checkBox1 == null) {
            checkBox1 = new BaseCheckBox();
            checkBox1.setBounds(5, 35, 50, 17);
            checkBox1.setText("警報");
            checkBox1.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    checkBox1ActionPerformed();
                    // CWK2-0107FC 追加行
                    unSelectChkBoxActionPerformed();
                }
            });
        }
        return checkBox1;
    }

    /**
     * <P>
     * [概 要] 故障チェックボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * @return 故障チェックボックス
     */
    private BaseCheckBox getCheckBox2() {
        if (checkBox2 == null) {
            checkBox2 = new BaseCheckBox();
            checkBox2.setBounds(105, 35, 50, 17);
            checkBox2.setText("故障");
            checkBox2.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 故障の小区分を活性化します。
                    if (checkBox2.isSelected()) {
                        // v2_2-33 変更開始
                        //baseComboBox10.setEnabled(true);
                        button7.setEnabled(true);
                        // v2_2-33 変更終了
                        checkBox4.setEnabled(true);
                    } else {
                        // 故障の小区分を不活性にします。
                        // v2_2-33 変更開始
                        //baseComboBox10.setSelectedIndex(-1);
                        //baseComboBox10.setEnabled(false);
                        button7.setEnabled(false);
                        // v2_2-33 変更終了

                        if (!checkBox3.isSelected()) {
                            checkBox4.setSelected(false);
                            checkBox4.setEnabled(false);
                        }
                    }
                }
            });
        }
        return checkBox2;
    }

    /**
     * <P>
     * [概 要] 停電チェックボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 停電チェックボックス
     */
    private BaseCheckBox getCheckBox3() {
        if (checkBox3 == null) {
            checkBox3 = new BaseCheckBox();
            checkBox3.setBounds(105, 65, 50, 17);
            checkBox3.setText("停電");
            checkBox3.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    if (checkBox3.isSelected()) {
                        checkBox4.setEnabled(true);
                    } else {
                        if (!checkBox2.isSelected()) {
                            checkBox4.setSelected(false);
                            checkBox4.setEnabled(false);
                        }
                    }
                }
            });
        }
        return checkBox3;
    }

    /**
     * <P>
     * [概 要] 故障・停電にＢ系含むチェックボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 故障・停電にＢ系含むチェックボックス
     */
    private BaseCheckBox getCheckBox4() {
        if (checkBox4 == null) {
            checkBox4 = new BaseCheckBox();
            checkBox4.setBounds(105, 95, 160, 17);
            checkBox4.setText("故障・停電にＢ系含む");
        }
        return checkBox4;
    }

    /**
     * <P>
     * [概 要] しきい値チェックボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * @return しきい値チェックボックス
     */
    private BaseCheckBox getCheckBox5() {
        if (checkBox5 == null) {
            checkBox5 = new BaseCheckBox();
            checkBox5.setBounds(105, 125, 80, 17);
            checkBox5.setText("しきい値");
            checkBox5.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    if (checkBox5.isSelected()) {
                        // v2_2-33 変更開始
                        //baseComboBox11.setEnabled(true);
                        button8.setEnabled(true);
                        // v2_2-33 変更終了
                    } else {
                        // v2_2-33 変更開始
                        //baseComboBox11.setSelectedIndex(-1);
                        //baseComboBox11.setEnabled(false);
                        button8.setEnabled(false);
                        // v2_2-33 変更終了
                    }
                }
            });
        }
        return checkBox5;
    }

    /**
     * <P>
     * [概 要] 通信異常チェックボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 通信異常チェックボックス
     */
    private BaseCheckBox getCheckBox6() {
        if (checkBox6 == null) {
            checkBox6 = new BaseCheckBox();
            checkBox6.setBounds(105, 155, 80, 17);
            checkBox6.setText("通信異常");
            checkBox6.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    if (checkBox6.isSelected()) {
                        baseComboBox12.setEnabled(true);
                        checkBox7.setEnabled(true);
                    } else {
                        baseComboBox12.setSelectedIndex(-1);
                        baseComboBox12.setEnabled(false);
                        checkBox7.setSelected(false);
                        checkBox7.setEnabled(false);
                    }
                }
            });
        }
        return checkBox6;
    }

    /**
     * <P>
     * [概 要] 通信異常に業務規制含むチェックボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 通信異常に業務規制含むチェックボックス
     */
    private BaseCheckBox getCheckBox7() {
        if (checkBox7 == null) {
            checkBox7 = new BaseCheckBox();
            // CWK2-0088PT2 修正開始
            //            checkBox7.setBounds(105, 185, 100, 17);
            //            checkBox7.setText("業務規制含む");
            checkBox7.setBounds(105, 185, 180, 17);
            checkBox7.setText("通信異常に業務規制含む");
            // CWK2-0088PT2 修正終了
        }
        return checkBox7;
    }

    /**
     * <P>
     * [概 要] 診断情報チェックボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 診断情報チェックボックス
     */
    private BaseCheckBox getCheckBox8() {
        if (checkBox8 == null) {
            checkBox8 = new BaseCheckBox();
            checkBox8.setBounds(105, 215, 80, 17);
            checkBox8.setText("診断情報");

            // v2_2-33 追加開始
            checkBox8.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    if (checkBox8.isSelected()) {
                        // 出力条件コンボボックス不活性
                        baseComboBox16.setEnabled(false);
                    } else {
                        // 試験チェックボックス、警報以外大区分チェックボックスにチェックが付いていない場合
                        if (!checkBox9.isSelected()
                                && !checkBox10.isSelected()
                                && !checkBox11.isSelected()
                                && !checkBox12.isSelected()
                        //IV-V1-2-1 修正開始
                        //        && !checkBox13.isSelected()
                        //        && !checkBox14.isSelected()) {
                                && !checkBox13.isSelected()) {
                        //IV-V1-2-1 修正終了
                            // 出力条件コンボボックス活性
                            baseComboBox16.setEnabled(true);
                        }
                    }
                }
            });
            // v2_2-33 追加終了
        }

        return checkBox8;
    }

    /**
     * <P>
     * [概 要] 試験情報チェックボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 試験情報チェックボックス
     */
    private BaseCheckBox getCheckBox9() {
        if (checkBox9 == null) {
            checkBox9 = new BaseCheckBox();
            checkBox9.setBounds(105, 245, 80, 17);
            checkBox9.setText("試験情報");

            // v2_2-33 追加開始
            checkBox9.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    if (checkBox9.isSelected()) {
                        // 出力条件コンボボックス不活性
                        baseComboBox16.setEnabled(false);
                    } else {
                        // 試験チェックボック、警報以外の大区分チェックボックスにチェックが付いていない場合
                        if (!checkBox8.isSelected()
                                && !checkBox10.isSelected()
                                && !checkBox11.isSelected()
                                && !checkBox12.isSelected()
                        //IV-V1-2-1 修正開始
                        //        && !checkBox13.isSelected()
                        //        && !checkBox14.isSelected()) {
                                && !checkBox13.isSelected()) {
                        //IV-V1-2-1 修正終了
                            // 出力条件コンボボックス活性
                            baseComboBox16.setEnabled(true);
                        }
                    }
                }
            });
            // v2_2-33 追加終了
        }
        return checkBox9;
    }

    /**
     * <P>
     * [概 要] 対応チェックボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 対応チェックボックス
     */
    private BaseCheckBox getCheckBox10() {
        if (checkBox10 == null) {
            checkBox10 = new BaseCheckBox();
            checkBox10.setBounds(10, 35, 50, 17);
            checkBox10.setText("対応");
            checkBox10.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    if (checkBox10.isSelected()) {
                        // 対応基本中区分コンボボックスが１件の場合（ブランクがあるので２件で判定）
                        if (baseComboBox13.getItemCount() == 2) {
                            baseComboBox13.setEnabled(true);
                            baseComboBox13.setSelectedIndex(1);
                            combSupportMChangeActionPerformed();
                            baseComboBox14.setEnabled(true);
                        } else {
                            baseComboBox13.setEnabled(true);
                        }
                        // 出力条件活性
                        baseComboBox16.setEnabled(false);
                        // 印刷ボタン不活性
                        button5.setEnabled(false);

                        // CWK2-0107FC 修正開始
                        // 実行ボタン
                        button4.setEnabled(true);
                        // ファイル出力ボタン
                        button6.setEnabled(true);
                        // CWK2-0107FC 修正終了

                    } else {
                        baseComboBox13.setSelectedIndex(-1);
                        baseComboBox13.setEnabled(false);
                        baseComboBox14.setSelectedIndex(-1);
                        baseComboBox14.setEnabled(false);

                        // CW22-0182SI 変更開始
                        // v2_2-33 変更開始
                        //if (checkBox1.isSelected() && !checkBox11.isSelected()
                        //        && !checkBox12.isSelected()
                        //        && !checkBox13.isSelected()
                        //        && !checkBox14.isSelected()) {
                        //if (checkBox1.isSelected() && !checkBox11.isSelected()
                        //        && !checkBox12.isSelected()
                        //        && !checkBox13.isSelected()
                        //        && !checkBox14.isSelected()
                        //        && !checkBox8.isSelected()
                        //        && !checkBox9.isSelected()) {
                        // v2_2-33 変更終了
                        if (checkBox1.isSelected() && !checkBox11.isSelected()
                                && !checkBox12.isSelected()
                        //IV-V1-2-1 修正開始
                        //        && !checkBox13.isSelected()
                        //        && !checkBox14.isSelected()) {
                                && !checkBox13.isSelected()) {
                        //IV-V1-2-1 修正終了
                            // 出力条件活性
                            //baseComboBox16.setEnabled(true);
                            if (!checkBox8.isSelected() && !checkBox9.isSelected()){
                                baseComboBox16.setEnabled(true);
                            }
                            // CW22-0182SI 変更終了
                            // 印刷ボタン活性
                            button5.setEnabled(true);
                        }
                    }
                    // CWK2-0107FC 追加行
                    unSelectChkBoxActionPerformed();
                }
            });
        }
        return checkBox10;
    }

    /**
     * <P>
     * [概 要] 連絡・情報配信チェックボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 連絡・情報配信チェックボックス
     */
    private BaseCheckBox getCheckBox11() {
        if (checkBox11 == null) {
            checkBox11 = new BaseCheckBox();
            checkBox11.setBounds(10, 65, 110, 17);
            checkBox11.setText("連絡・情報配信");
            checkBox11.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    if (checkBox11.isSelected()) {
                        baseComboBox15.setEnabled(true);
                        // 出力条件不活性
                        baseComboBox16.setEnabled(false);
                        // 印刷ボタン不活性
                        button5.setEnabled(false);

                        // CWK2-0107FC 修正開始
                        // 実行ボタン
                        button4.setEnabled(true);
                        // ファイル出力ボタン
                        button6.setEnabled(true);
                        // CWK2-0107FC 修正終了

                    } else {
                        baseComboBox15.setSelectedIndex(-1);
                        baseComboBox15.setEnabled(false);

                        // CW22-0182SI 変更開始
                        // v2_2-33 変更開始
                        //if (checkBox1.isSelected() && !checkBox10.isSelected()
                        //        && !checkBox12.isSelected()
                        //        && !checkBox13.isSelected()
                        //        && !checkBox14.isSelected()) {
                        //if (checkBox1.isSelected() && !checkBox10.isSelected()
                        //        && !checkBox12.isSelected()
                        //        && !checkBox13.isSelected()
                        //        && !checkBox14.isSelected()
                        //        && !checkBox8.isSelected()
                        //        && !checkBox9.isSelected()) {
                        // v2_2-33 変更終了
                        if (checkBox1.isSelected() && !checkBox10.isSelected()
                                && !checkBox12.isSelected()
                        //IV-V1-2-1 修正開始
                        //        && !checkBox13.isSelected()
                        //        && !checkBox14.isSelected()) {
                                && !checkBox13.isSelected()) {
                        //IV-V1-2-1 修正終了
                            // 出力条件活性
                            //baseComboBox16.setEnabled(true);
                            if (!checkBox8.isSelected() && !checkBox9.isSelected()){
                                baseComboBox16.setEnabled(true);
                            }
                            // CW22-0182SI 変更終了
                            // 印刷ボタン活性
                            button5.setEnabled(true);
                        }
                    }
                    // CWK2-0107FC 追加行
                    unSelectChkBoxActionPerformed();
                }
            });
        }
        return checkBox11;
    }

    /**
     * <P>
     * [概 要] 遠隔制御チェックボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 遠隔制御チェックボックス
     */
    private BaseCheckBox getCheckBox12() {
        if (checkBox12 == null) {
            checkBox12 = new BaseCheckBox();
            checkBox12.setBounds(10, 95, 73, 17);
            checkBox12.setText("遠隔制御");
            checkBox12.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    if (checkBox12.isSelected()) {
                        baseComboBox17.setEnabled(true);
                        // 出力条件不活性
                        baseComboBox16.setEnabled(false);
                        // 印刷ボタン不活性
                        button5.setEnabled(false);

                        // CWK2-0107FC 修正開始
                        // 実行ボタン
                        button4.setEnabled(true);
                        // ファイル出力ボタン
                        button6.setEnabled(true);
                        // CWK2-0107FC 修正終了

                    } else {
                        baseComboBox17.setSelectedIndex(-1);
                        baseComboBox17.setEnabled(false);

                        // CW22-0182SI 変更開始
                        // v2_2-33 変更開始
                        //if (checkBox1.isSelected() && !checkBox11.isSelected()
                        //        && !checkBox10.isSelected()
                        //        && !checkBox13.isSelected()
                        //        && !checkBox14.isSelected()) {
                        //if (checkBox1.isSelected() && !checkBox11.isSelected()
                        //        && !checkBox10.isSelected()
                        //        && !checkBox13.isSelected()
                        //        && !checkBox14.isSelected()
                        //        && !checkBox8.isSelected()
                        //        && !checkBox9.isSelected()) {
                        // v2_2-33 変更終了
                        if (checkBox1.isSelected() && !checkBox11.isSelected()
                                && !checkBox10.isSelected()
                        //IV-V1-2-1 修正開始
                        //        && !checkBox13.isSelected()
                        //        && !checkBox14.isSelected()) {
                                && !checkBox13.isSelected()) {
                        //IV-V1-2-1 修正終了
                            // 出力条件活性
                            //baseComboBox16.setEnabled(true);
                            if (!checkBox8.isSelected() && !checkBox9.isSelected()){
                                baseComboBox16.setEnabled(true);
                            }
                            // CW22-0182SI 変更終了
                            // 印刷ボタン活性
                            button5.setEnabled(true);
                        }
                    }
                    // CWK2-0107FC 追加行
                    unSelectChkBoxActionPerformed();
                }
            });
        }
        return checkBox12;
    }


    /**
     * <P>
     * [概 要] 操作チェックボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 操作チェックボックス
     */
    private BaseCheckBox getCheckBox13() {
        if (checkBox13 == null) {
            checkBox13 = new BaseCheckBox();
            checkBox13.setBounds(10, 125, 50, 17);
            checkBox13.setText("操作");
            checkBox13.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    if (checkBox13.isSelected()) {
                        // 操作中区分コンボボックスが１件の場合（ブランクがあるので２件で判定）
                        if (baseComboBox18.getItemCount() == 2) {
                            baseComboBox18.setSelectedIndex(1);
                        }
                        baseComboBox18.setEnabled(true);
                        // 出力条件不活性
                        baseComboBox16.setEnabled(false);
                        // 印刷ボタン不活性
                        button5.setEnabled(false);

                        // CWK2-0107FC 修正開始
                        // 実行ボタン
                        button4.setEnabled(true);
                        // ファイル出力ボタン
                        button6.setEnabled(true);
                        // CWK2-0107FC 修正終了

                    } else {
                        baseComboBox18.setSelectedIndex(-1);
                        baseComboBox18.setEnabled(false);

                        // CW22-0182SI 変更開始
                        // v2_2-33 変更開始
                        //if (checkBox1.isSelected() && !checkBox11.isSelected()
                        //        && !checkBox12.isSelected()
                        //        && !checkBox10.isSelected()
                        //        && !checkBox14.isSelected()) {
                        //if (checkBox1.isSelected() && !checkBox11.isSelected()
                        //        && !checkBox12.isSelected()
                        //        && !checkBox10.isSelected()
                        //        && !checkBox14.isSelected()
                        //        && !checkBox8.isSelected()
                        //        && !checkBox9.isSelected()) {
                        // v2_2-33 変更終了
                        if (checkBox1.isSelected() && !checkBox11.isSelected()
                                && !checkBox12.isSelected()
                       //IV-V1-2-1 修正開始
                       //         && !checkBox10.isSelected()
                       //         && !checkBox14.isSelected()) {
                                && !checkBox10.isSelected()) {
                       //IV-V1-2-1 修正終了
                            // 出力条件活性
                            //baseComboBox16.setEnabled(true);
                            if (!checkBox8.isSelected() && !checkBox9.isSelected()){
                                baseComboBox16.setEnabled(true);
                            }
                            // CW22-0182SI 変更終了
                            // 印刷ボタン活性
                            button5.setEnabled(true);
                        }
                    }
                    // CWK2-0107FC 追加行
                    unSelectChkBoxActionPerformed();
                }
            });
        }
        return checkBox13;
    }

    /**
     * <P>
     * [概 要] システム警報試験チェックボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return システム警報試験チェックボックス
     */
    //IV-V1-2-1 削除開始
    //private BaseCheckBox getCheckBox14() {
        //if (checkBox14 == null) {
        //    checkBox14 = new BaseCheckBox();
            // CWK2-0088PT2修正開始
            //            checkBox14.setBounds(10, 155, 80, 17);
            //            checkBox14.setText("警報試験");
        //    checkBox14.setBounds(10, 155, 130, 17);
        //    checkBox14.setText("システム警報試験");
            // CWK2-0088PT2修正終了
        //    checkBox14.addActionListener(new ActionListener() {
        //        public void actionPerformed(ActionEvent e) {
        //            if (checkBox14.isSelected()) {
                        // 出力条件不活性
        //                baseComboBox16.setEnabled(false);
                        // 印刷ボタン不活性
        //                button5.setEnabled(false);

                        // CWK2-0107FC 修正開始
                        // 実行ボタン
        //                button4.setEnabled(true);
                        // ファイル出力ボタン
        //                button6.setEnabled(true);
                        // CWK2-0107FC 修正終了

        //            } else {
                        // CW22-0182SI 変更開始
                        // v2_2-33 変更開始
                        //if (checkBox1.isSelected() && !checkBox11.isSelected()
                        //        && !checkBox12.isSelected()
                        //        && !checkBox13.isSelected()
                        //        && !checkBox10.isSelected()) {
                        //if (checkBox1.isSelected() && !checkBox11.isSelected()
                        //        && !checkBox12.isSelected()
                        //        && !checkBox13.isSelected()
                        //        && !checkBox10.isSelected()
                        //        && !checkBox8.isSelected()
                        //        && !checkBox9.isSelected()) {
                        // v2_2-33 変更終了
        //                if (checkBox1.isSelected() && !checkBox11.isSelected()
        //                        && !checkBox12.isSelected()
        //                        && !checkBox13.isSelected()
        //                        && !checkBox10.isSelected()) {
                            // 出力条件活性
                            //baseComboBox16.setEnabled(true);
        //                    if (!checkBox8.isSelected() && !checkBox9.isSelected()){
        //                        baseComboBox16.setEnabled(true);
        //                    }
                            // CW22-0182SI 変更終了
                            // 印刷ボタン活性
        //                    button5.setEnabled(true);
        //                }
        //            }
                    // CWK2-0107FC 追加行
        //            unSelectChkBoxActionPerformed();
        //        }
        //    });
        //}
        //return checkBox14;
    //}
    //IV-V1-2-1 削除終了

    /**
     * <P>
     * [概 要] エリア：ラベルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return エリア：ラベル
     */
    private BaseLabel getLabel1() {
        if (label1 == null) {
            label1 = new BaseLabel();
            label1.setBounds(15, 17, 80, 25);
            label1.setText("エリア　　：");
        }
        return label1;
    }

    /**
     * <P>
     * [概 要] エリア：コンボボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return エリア：コンボボックス
     */
    private BaseComboBox getBaseComboBox1() {
        if (baseComboBox1 == null) {
            baseComboBox1 = new BaseComboBox();
            baseComboBox1.setBounds(90, 20, 150, 20);
            baseComboBox1.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combAreaChangeActionPerformed(0);
                    }
                }
            });
        }
        return baseComboBox1;
    }

    /**
     * <P>
     * [概 要] 県域：ラベルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 県域：ラベル
     */
    private BaseLabel getLabel2() {
        if (label2 == null) {
            label2 = new BaseLabel();
            label2.setBounds(260, 17, 50, 25);
            label2.setText("県域：");
        }
        return label2;
    }

    /**
     * <P>
     * [概 要] 県域：コンボボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 県域：コンボボックス
     */
    private BaseComboBox getBaseComboBox2() {
        if (baseComboBox2 == null) {
            baseComboBox2 = new BaseComboBox();
            baseComboBox2.setBounds(300, 20, 150, 20);
            baseComboBox2.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combAreaChangeActionPerformed(1);
                    }
                }
            });
        }
        return baseComboBox2;
    }

    /**
     * <P>
     * [概 要] サービスセンタ：ラベルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return サービスセンタ：ラベル
     */
    private BaseLabel getLabel3() {
        if (label3 == null) {
            label3 = new BaseLabel();
            label3.setBounds(470, 17, 100, 25);
            label3.setText("サービスセンタ：");
        }
        return label3;
    }

    /**
     * <P>
     * [概 要] サービスセンタ：コンボボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return サービスセンタ：コンボボックス
     */
    private BaseComboBox getBaseComboBox3() {
        if (baseComboBox3 == null) {
            baseComboBox3 = new BaseComboBox();
            baseComboBox3.setBounds(570, 20, 180, 20);
            baseComboBox3.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combAreaChangeActionPerformed(2);
                    }
                }
            });
        }
        return baseComboBox3;
    }

    /**
     * <P>
     * [概 要] ビル：ラベルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return ビル：ラベル
     */
    private BaseLabel getLabel4() {
        if (label4 == null) {
            label4 = new BaseLabel();
            label4.setBounds(15, 47, 80, 25);
            label4.setText("ビル　　　：");
        }
        return label4;
    }

    /**
     * <P>
     * [概 要] ビル：コンボボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return ビル：コンボボックス
     */
    private BaseComboBox getBaseComboBox4() {
        if (baseComboBox4 == null) {
            baseComboBox4 = new BaseComboBox();
            baseComboBox4.setBounds(90, 50, 184, 20);
            baseComboBox4.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combAreaChangeActionPerformed(3);
                    }
                }
            });
        }
        return baseComboBox4;
    }

    /**
     * <P>
     * [概 要] 設置フロア：ラベルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 設置フロア：ラベル
     */
    private BaseLabel getLabel5() {
        if (label5 == null) {
            label5 = new BaseLabel();
            label5.setBounds(15, 77, 80, 25);
            label5.setText("設置フロア：");
        }
        return label5;
    }

    /**
     * <P>
     * [概 要] 設置フロア：コンボボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 設置フロア：コンボボックス
     */
    private BaseComboBox getBaseComboBox5() {
        if (baseComboBox5 == null) {
            baseComboBox5 = new BaseComboBox();
            baseComboBox5.setBounds(90, 80, 140, 20);
            baseComboBox5.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combAreaChangeActionPerformed(4);
                    }
                }
            });
        }
        return baseComboBox5;
    }

    /**
     * <P>
     * [概 要] 設備・号器：ラベルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 設備・号器：ラベル
     */
    private BaseLabel getLabel6() {
        if (label6 == null) {
            label6 = new BaseLabel();
            label6.setBounds(250, 77, 85, 25);
            label6.setText("設備・号器：");
        }
        return label6;
    }

    /**
     * <P>
     * [概 要] 設備・号器：コンボボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 設備・号器：コンボボックス
     */
    private BaseComboBox getBaseComboBox6() {
        if (baseComboBox6 == null) {
            baseComboBox6 = new BaseComboBox();
            baseComboBox6.setBounds(325, 80, 570, 20);
        }
        return baseComboBox6;
    }

    /**
     * <P>
     * [概 要] 設備資産管理会社：ラベルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 設備資産管理会社：ラベル
     */
    private BaseLabel getLabel7() {
        if (label7 == null) {
            label7 = new BaseLabel();
            label7.setBounds(15, 17, 110, 25);
            label7.setText("設備資産管理会社：");
        }
        return label7;
    }

    /**
     * <P>
     * [概 要] 設備資産管理会社：コンボボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 設備資産管理会社：コンボボックス
     */
    private BaseComboBox getBaseComboBox7() {
        if (baseComboBox7 == null) {
            baseComboBox7 = new BaseComboBox();
            baseComboBox7.setBounds(127, 20, 280, 20);
            baseComboBox7.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combMngCompChangeActionPerformed();
                    }
                }
            });
        }
        return baseComboBox7;
    }

    /**
     * <P>
     * [概 要] 設備資産管理事業所：ラベルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 設備資産管理事業所：ラベル
     */
    private BaseLabel getLabel8() {
        if (label8 == null) {
            label8 = new BaseLabel();
            label8.setBounds(430, 17, 120, 25);
            label8.setText("設備資産管理事業所：");
        }
        return label8;
    }

    /**
     * <P>
     * [概 要] 設備資産管理事業所：コンボボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 設備資産管理事業所：コンボボックス
     */
    private BaseComboBox getBaseComboBox8() {
        if (baseComboBox8 == null) {
            baseComboBox8 = new BaseComboBox();
            baseComboBox8.setBounds(553, 20, 280, 20);
        }
        return baseComboBox8;
    }

    /**
     * <P>
     * [概 要] 設備群ラベルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 設備群ラベル
     */
    private BaseLabel getLabel9() {
        if (label9 == null) {
            label9 = new BaseLabel();
            label9.setBounds(15, 47, 110, 25);
            label9.setText("設備群　　　　　：");
        }
        return label9;
    }

    /**
     * <P>
     * [概 要] 設備群コンボボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 設備群コンボボックス
     */
    private BaseComboBox getBaseComboBox9() {
        if (baseComboBox9 == null) {
            baseComboBox9 = new BaseComboBox();
            baseComboBox9.setBounds(127, 50, 180, 20);
        }
        return baseComboBox9;
    }

    /**
     * <P>
     * [概 要] 大区分(右)：ラベルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 小区分(右)：ラベル
     */
    private BaseLabel getLabel10() {
        if (label10 == null) {
            label10 = new BaseLabel();
            label10.setBounds(10, 10, 65, 25);
            label10.setText("大区分：");
        }
        return label10;
    }

    /**
     * <P>
     * [概 要] 小区分：コンボボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * <P>
     * [履 歴] v2_2-33 削除
     * </P>
     *
     * @return 小区分：コンボボックス
     */
    //private BaseComboBox getBaseComboBox10() {
    //    if (baseComboBox10 == null) {
    //        baseComboBox10 = new BaseComboBox();
    //        baseComboBox10.setBounds(190, 33, 205, 20);
    //    }
    //    return baseComboBox10;
    //}

    /**
     * <P>
     * [概 要] しきい値コンボボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * <P>
     * [履 歴] v2_2-33 削除
     * </P>
     *
     * @return しきい値コンボボックス
     */
    //private BaseComboBox getBaseComboBox11() {
    //    if (baseComboBox11 == null) {
    //        baseComboBox11 = new BaseComboBox();
    //        baseComboBox11.setBounds(190, 123, 205, 20);
    //    }
    //    return baseComboBox11;
    //}

    /**
     * <P>
     * [概 要] 通信異常コンボボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 通信異常コンボボックス
     */
    private BaseComboBox getBaseComboBox12() {
        if (baseComboBox12 == null) {
            baseComboBox12 = new BaseComboBox();
            baseComboBox12.setBounds(190, 153, 205, 20);
        }
        return baseComboBox12;
    }

    /**
     * <P>
     * [概 要] 中区分(右)：ラベルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 中区分(右)：ラベル
     */
    private BaseLabel getLabel13() {
        if (label13 == null) {
            label13 = new BaseLabel();
            label13.setBounds(135, 10, 65, 25);
            label13.setText("中区分：");
        }
        return label13;
    }

    /**
     * <P>
     * [概 要] 対応中区分コンボボックスの選択値が変更された場合、呼ばれます。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     */
    protected void combSupportMChangeActionPerformed() {

        // コンボボックスの初期化します。
        baseComboBox14.removeAllItems();
        baseComboBox14.setEnabled(false);

        // 対応中区分の選択情報を取得します。
        int selected = baseComboBox13.getSelectedIndex();

        // 選択なしの場合
        if (selected <= 0) {
            return;
        }

        String code = baseComboBox13.getSelectedCode();
        // 対応中区分
        if (code.equals(EventHistorySrchTeisuuBO.SUPPORT_HIST)) {
            // 対応履歴の小区分リストを設定します。
            if (supportMSKbnList != null && supportMSKbnList.size() > 0) {
                List newList = new ArrayList();
                for (int i = 0; i < supportMSKbnList.size(); i++) {
                    Map wkmap = (Map) supportMSKbnList.get(i);
                    String mcode = wkmap.get(EventHistorySrchResBO.EVENT_M_CD)
                            .toString();
                    // 中区分が対応履歴のデータのみリストにセット
                    if (EventHistorySrchTeisuuBO.SUPPORT_HIST.equals(mcode)) {
                        newList.add(wkmap);
                    }
                }
                // 対応小区分コンボボックスを作成します。
                setComboboxList(baseComboBox14, newList,
                        EventHistorySrchResBO.EVENT_S_NM,
                        EventHistorySrchResBO.EVENT_S_CD, null);
                baseComboBox14.setEnabled(true);
            }
        } else if (code.equals(EventHistorySrchTeisuuBO.ALARM_NOTICE)) {
            return;
        } else {
            // 対応基本の小区分リストを設定します。
            if (supportMSKbnList != null && supportMSKbnList.size() > 0) {
                List newList = new ArrayList();
                for (int i = 0; i < supportMSKbnList.size(); i++) {
                    Map wkmap = (Map) supportMSKbnList.get(i);
                    String mcode = wkmap.get(EventHistorySrchResBO.EVENT_M_CD)
                            .toString();
                    // 中区分が対応履歴のデータのみリストにセット
                    if (EventHistorySrchTeisuuBO.SUPPORT_BASIC.equals(mcode)) {
                        newList.add(wkmap);
                    }
                }
                // 対応小区分コンボボックスを作成します。
                setComboboxList(baseComboBox14, newList,
                        EventHistorySrchResBO.EVENT_S_NM,
                        EventHistorySrchResBO.EVENT_S_CD, null);
                baseComboBox14.setEnabled(true);
            }
        }
    }

    /**
     * <P>
     * [概 要] 中区分(右)：コンボボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 中区分(右)：コンボボックス
     */
    private BaseComboBox getBaseComboBox13() {
        if (baseComboBox13 == null) {
            baseComboBox13 = new BaseComboBox();
            baseComboBox13.setBounds(135, 33, 205, 20);
            baseComboBox13.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combSupportMChangeActionPerformed();
                    }
                }
            });
        }
        return baseComboBox13;
    }

    /**
     * <P>
     * [概 要] 小区分(右)：ラベルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 小区分(右)：ラベル
     */
    private BaseLabel getLabel14() {
        if (label14 == null) {
            label14 = new BaseLabel();
            label14.setBounds(355, 10, 65, 25);
            label14.setText("小区分：");
        }
        return label14;
    }

    /**
     * <P>
     * [概 要] 小区分(右)：コンボボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 小区分(右)：コンボボックス
     */
    private BaseComboBox getBaseComboBox14() {
        if (baseComboBox14 == null) {
            baseComboBox14 = new BaseComboBox();
            baseComboBox14.setBounds(355, 33, 150, 20);
        }
        return baseComboBox14;
    }

    /**
     * <P>
     * [概 要] 連絡・情報配信コンボボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 連絡・情報配信コンボボックス
     */
    private BaseComboBox getBaseComboBox15() {
        if (baseComboBox15 == null) {
            baseComboBox15 = new BaseComboBox();
            baseComboBox15.setBounds(355, 63, 150, 20);
        }
        return baseComboBox15;
    }

    /**
     * <P>
     * [概 要] 出力条件：ラベルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 出力条件：ラベル
     */
    private BaseLabel getLabel16() {
        if (label16 == null) {
            label16 = new BaseLabel();
            label16.setBounds(25, 597, 65, 25);
            label16.setText("出力条件：");
        }
        return label16;
    }

    /**
     * <P>
     * [概 要] 出力条件：コンボボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 出力条件：コンボボックス
     */
    private BaseComboBox getBaseComboBox16() {
        if (baseComboBox16 == null) {
            baseComboBox16 = new BaseComboBox();
            baseComboBox16.setBounds(90, 600, 250, 20);
        }
        return baseComboBox16;
    }

    /**
     * <P>
     * [概 要] 遠隔制御コンボボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 遠隔制御コンボボックス
     */
    private BaseComboBox getBaseComboBox17() {
        if (baseComboBox17 == null) {
            baseComboBox17 = new BaseComboBox();
            baseComboBox17.setBounds(135, 93, 205, 20);
        }
        return baseComboBox17;
    }

    /**
     * <P>
     * [概 要] 中区分ラベルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 中区分ラベル
     */
    private BaseLabel getLabel19() {
        if (label19 == null) {
            label19 = new BaseLabel();
            label19.setBounds(105, 10, 65, 25);
            label19.setText("中区分：");
        }
        return label19;
    }

    /**
     * <P>
     * [概 要] 小区分ラベルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 小区分ラベル
     */
    private BaseLabel getLabel20() {
        if (label20 == null) {
            label20 = new BaseLabel();
            label20.setBounds(210, 10, 65, 25);
            label20.setText("小区分：");
        }
        return label20;
    }

    /**
     * <P>
     * [概 要] 大区分ラベルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 大区分ラベル
     */
    private BaseLabel getLabel21() {
        if (label21 == null) {
            label21 = new BaseLabel();
            label21.setBounds(10, 10, 65, 25);
            label21.setText("大区分：");
        }
        return label21;
    }

    /**
     * <P>
     * [概 要] 開始日時(時)ラベルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 開始日時(時)ラベル
     */
    private BaseLabel getLabel31() {
        if (label31 == null) {
            label31 = new BaseLabel();
            label31.setBounds(225, 535, 30, 25);
            label31.setText("時");
        }
        return label31;
    }

    /**
     * <P>
     * [概 要] 開始日時(分)ラベルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 開始日時(分)ラベル
     */
    private BaseLabel getLabel32() {
        if (label32 == null) {
            label32 = new BaseLabel();
            label32.setBounds(305, 535, 60, 25);
            label32.setText("分　～");
        }
        return label32;
    }

    /**
     * <P>
     * [概 要] 終了日時(時)ラベルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 終了日時(時)ラベル
     */
    private BaseLabel getLabel33() {
        if (label33 == null) {
            label33 = new BaseLabel();
            label33.setBounds(585, 535, 30, 25);
            label33.setText("時");
        }
        return label33;
    }

    /**
     * <P>
     * [概 要] 終了日時(分)ラベルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 終了日時(分)ラベル
     */
    private BaseLabel getLabel34() {
        if (label34 == null) {
            label34 = new BaseLabel();
            label34.setBounds(670, 535, 30, 25);
            label34.setText("分");
        }
        return label34;
    }

    /**
     * <P>
     * [概 要] 開始日時(YYYY/MM/DD)ラベルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 開始日時(YYYY/MM/DD)ラベル
     */
    private BaseLabel getLabel35() {
        if (label35 == null) {
            label35 = new BaseLabel();
            label35.setBounds(25, 558, 90, 25);
            label35.setText("(YYYY/MM/DD)");
        }
        return label35;
    }

    /**
     * <P>
     * [概 要] 終了日時(YYYY/MM/DD)ラベルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 終了日時(YYYY/MM/DD)ラベル
     */
    private BaseLabel getLabel36() {
        if (label36 == null) {
            label36 = new BaseLabel();
            label36.setBounds(380, 558, 90, 25);
            label36.setText("(YYYY/MM/DD)");
        }
        return label36;
    }

    /**
     * <P>
     * [概 要] 操作コンボボックスを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 操作コンボボックス
     */
    private BaseComboBox getBaseComboBox18() {
        if (baseComboBox18 == null) {
            baseComboBox18 = new BaseComboBox();
            baseComboBox18.setBounds(135, 123, 205, 20);
        }
        return baseComboBox18;
    }

    /**
     * <P>
     * [概 要] 開始日時カレンダーボタンを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 開始日時カレンダーボタン
     */
    private BaseCalendarPanel getCalendarPanel1() {
        if (calendarPanel1 == null) {
            calendarPanel1 = new BaseCalendarPanel();
            calendarPanel1.setBounds(15, 535, 160, 30);
            calendarPanel1.setEnabled(false);
        }
        return calendarPanel1;
    }

    /**
     * <P>
     * [概 要] 終了日時カレンダーボタンを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 終了日時カレンダーボタン
     */
    private BaseCalendarPanel getCalendarPanel2() {
        if (calendarPanel2 == null) {
            calendarPanel2 = new BaseCalendarPanel();
            calendarPanel2.setBounds(370, 535, 160, 30);

        }
        return calendarPanel2;
    }

    /**
     * <P>
     * [概 要] 開始日時(時)スピンボタンを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return スピンボタン
     */
    private BaseSpinner getSpinner1() {
        if (spinner1 == null) {
            spinner1 = new BaseSpinner();
            spinner1.setDefinition(0, 0, 23, 1, "#00");
            spinner1.setBounds(175, 536, 50, 25);
        }
        return spinner1;
    }

    /**
     * <P>
     * [概 要] 開始日時(分)スピンボタンを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return スピンボタン
     */
    private BaseSpinner getSpinner2() {
        if (spinner2 == null) {
            spinner2 = new BaseSpinner();
            spinner2.setDefinition(0, 0, 59, 1, "#00");
            spinner2.setBounds(250, 536, 50, 25);

        }
        return spinner2;
    }

    /**
     * <P>
     * [概 要] 終了日時(時)スピンボタンを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 終了日時(時)スピンボタン
     */
    private BaseSpinner getSpinner3() {
        if (spinner3 == null) {
            spinner3 = new BaseSpinner();
            spinner3.setDefinition(0, 0, 23, 1, "#00");
            spinner3.setBounds(535, 536, 50, 25);
        }
        return spinner3;
    }

    /**
     * <P>
     * [概 要] 終了日時(分)スピンボタンを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 終了日時(分)スピンボタン
     */
    private BaseSpinner getSpinner4() {
        if (spinner4 == null) {
            spinner4 = new BaseSpinner();
            spinner4.setDefinition(0, 0, 59, 1, "#00");
            spinner4.setBounds(615, 536, 50, 25);
        }
        return spinner4;
    }

    /**
     * <P>
     * [概 要] クリアボタンを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return BaseButton クリアボタン
     */
    private BaseButton getButton1() {
        if (button1 == null) {
            button1 = new BaseButton("クリア");
            button1.setBounds(810, 20, 120, 25);
            button1.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    doClearBtn();
                }
            });
        }
        return button1;
    }

    /**
     * <P>
     * [概 要] 閉じるボタンを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return BaseButton 閉じるボタン
     */
    private BaseButton getButton2() {
        if (button2 == null) {
            button2 = new BaseButton("閉じる");
            button2.setLocation(850, 630);
            button2.addActionListener(new CloseButtonActionAdapter(this));
        }
        return button2;
    }

    /**
     * <P>
     * [概 要] ビル検索ボタンを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return BaseButton ビル検索ボタン
     */
    private BaseButton getButton3() {
        if (button3 == null) {
            button3 = new BaseButton("ビル検索");
            button3.setBounds(400, 48, 120, 25);
            button3.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    callBilSrch();
                }
            });
        }
        return button3;
    }

    /**
     * <P>
     * [概 要] 実行ボタン押下時のアクションを行います。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     */
    private void executeActionPerformed() {
        writeInformationLog("LZ00106",
                new String[] { "EventHistorySrchCL：実行ボタン押下" });

        // 入力チェックを行います。
        if (!chkInputInfo()) {
            return;
        }

        // 実行時のパラメータ設定
        reqBO = setExecParam();
        // 処理区分を設定
        syoriKbn = EventHistorySrchReqBO.SYORI_JIKKO;
        // CWK2-0109SP 追加行
        setSyoriButtonKbn(SYORI_KBN_SEARCH);
        // サーバーへのリクエストパラメータの設定
        // 全国検索の場合
        if ((ClientCommonInfo.getInstance()).isAllAreasClient()
                && baseComboBox1.getSelectedIndex() == 0) {
            // 実行処理を設定します。
            reqBO[0].setSrchKbn(EventHistorySrchReqBO.SEARCH_KBN_COUNT);
            reqBO[1].setSrchKbn(EventHistorySrchReqBO.SEARCH_KBN_COUNT);
        } else {
            // 実行処理を設定します。
            reqBO[0].setSrchKbn(EventHistorySrchReqBO.SEARCH_KBN_COUNT);
        }

        // ボタン押下後の共通処理を実行します。
        execBtnInit(EventHistorySrchReqBO.SEARCH_KBN_COUNT, reqBO);

        // 検索実行処理を非同期で行うスレッド
        EventHistorySrchExecThread thrd = new EventHistorySrchExecThread(this,
                reqBO, true, false, true);
        thrd.start();

        writeInformationLog("LZ00107",
                new String[] { "EventHistorySrchCL：実行ボタン押下" });
    }

    /**
     * <P>
     * [概 要] 画面入力項目のチェックを行います。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return チェック結果
     */
    private boolean chkInputInfo() {
        // 関連チェック
        // 警報チェックボックスの必須チェック
        if (!checkBox1.isSelected() && !checkBox10.isSelected()
                && !checkBox11.isSelected() && !checkBox12.isSelected()
        //IV-V1-2-1 修正行
        //        && !checkBox13.isSelected() && !checkBox14.isSelected()) {
                && !checkBox13.isSelected()) {

            // 確認メッセージを表示します。
            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            dialog = BaseDialog.createDialog(this, this.getTitle(), sdf
                    .format(new Date()), DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR, INPUT_REQUIRED_ERROR,
                    new String[] { "大区分" });

            endFlg = false;

            // ダイアログを表示します。
            dialog.showDialog();
            return false;
        }
        // 日付の必須チェック
        String startTime = calendarPanel1.getDate();
        String endTime = calendarPanel2.getDate();
        Timestamp startMdt = null;
        Timestamp endMdt = null;
        // 開始日時チェック
        if (startTime == null || StringUtil.rtrim(startTime).length() <= 0) {
            // 確認メッセージを表示します。
            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            dialog = BaseDialog.createDialog(this, this.getTitle(), sdf
                    .format(new Date()), DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR, INPUT_REQUIRED_ERROR,
                    new String[] { "開始日時" });
            endFlg = false;

            // ダイアログを表示します。
            dialog.showDialog();
            return false;
        }
        // 終了日時チェック
        if (endTime == null || StringUtil.rtrim(endTime).length() <= 0) {
            // 確認メッセージを表示します。
            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            dialog = BaseDialog.createDialog(this, this.getTitle(), sdf
                    .format(new Date()), DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR, INPUT_REQUIRED_ERROR,
                    new String[] { "終了日時" });
            endFlg = false;

            // ダイアログを表示します。
            dialog.showDialog();
            return false;
        }
        // 開始日時
        gCalendar.set(Integer.parseInt(startTime.substring(0, 4)), Integer
                .parseInt(startTime.substring(5, 7)) - 1, Integer
                .parseInt(startTime.substring(8, 10)), ((Integer) spinner1
                .getValue()).intValue(), ((Integer) spinner2.getValue())
                .intValue(), 0);
        startMdt = new Timestamp(gCalendar.getTimeInMillis());

        // 終了日時
        gCalendar.set(Integer.parseInt(endTime.substring(0, 4)), Integer
                .parseInt(endTime.substring(5, 7)) - 1, Integer
                .parseInt(endTime.substring(8, 10)), ((Integer) spinner3
                .getValue()).intValue(), ((Integer) spinner4.getValue())
                .intValue(), 0);
        endMdt = new Timestamp(gCalendar.getTimeInMillis());

        // 終了日時 > 開始日時
        if (endMdt.before(startMdt)) {
            // 確認メッセージを表示します。
            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            dialog = BaseDialog.createDialog(this, this.getTitle(), sdf
                    .format(new Date()), DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR, NOT_RIGHTTIME_ERROR,
                    new String[] { "開始時間と終了時間" });
            endFlg = false;

            // ダイアログを表示します。
            dialog.showDialog();
            return false;
        }

        Date dt = new Date();
        gCalendar.setTime(dt);
        gCalendar.add(Calendar.DATE, 0);

        // 現在日時（年月日）
        Timestamp sysMdt = new Timestamp(gCalendar.getTimeInMillis());

        // 終了日時 > システム日付
        if (sysMdt.before(endMdt)) {
            // 確認メッセージを表示します。
            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            dialog = BaseDialog.createDialog(this, this.getTitle(), sdf
                    .format(new Date()), DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR, FUTURE_DATE_ERROR,
                    new String[] { "終了日時" });
            endFlg = false;

            // ダイアログを表示します。
            dialog.showDialog();
            return false;
        }
        return true;
    }

    /**
     * <P>
     * [概 要] 画面情報をリクエストBOにセットします。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return リクエストBO
     */
    private EventHistorySrchReqBO setInputInfoToBO() {
        // 送信BOの生成
        EventHistorySrchReqBO req = new EventHistorySrchReqBO();

        int selIdx = baseComboBox1.getSelectedIndex();
        String stkStr = new String();

        // エリアの設定
        selIdx = baseComboBox1.getSelectedIndex();
        if (selIdx > 0) {
            stkStr = baseComboBox1.getSelectedCode();
            req.setSitenCd(Integer.parseInt(stkStr.substring(1)));
        }

        // 県域の設定
        selIdx = baseComboBox2.getSelectedIndex();
        if (selIdx > 0) {
            stkStr = baseComboBox2.getSelectedCode();
            req.setEigyoCd(Integer.parseInt(stkStr));
        }

        // サービスセンタの設定
        selIdx = baseComboBox3.getSelectedIndex();
        if (selIdx > 0) {
            stkStr = baseComboBox3.getSelectedCode();
            req.setScCd(Integer.parseInt(stkStr));
        }

        // ビルの設定
        selIdx = baseComboBox4.getSelectedIndex();
        if (selIdx > 0) {
            stkStr = baseComboBox4.getSelectedCode();
            req.setBillId(stkStr);
            req.setBillTaNm((baseComboBox4.getBaseComboBoxItemAt(selIdx))
                    .toString());
        }

        // 設置フロアの設定
        selIdx = baseComboBox5.getSelectedIndex();
        if (selIdx > 0) {
            stkStr = baseComboBox5.getSelectedCode();
            req.setFloorCd(Integer.parseInt(stkStr));
            req.setFloorNm((baseComboBox5.getBaseComboBoxItemAt(selIdx))
                    .toString());
        }

        // 設備・号器の設定
        selIdx = baseComboBox6.getSelectedIndex();
        if (selIdx > 0) {
            stkStr = baseComboBox6.getSelectedCode();
            req.setSotiId(stkStr);
        }

        // 設備資産管理会社の設定
        selIdx = baseComboBox7.getSelectedIndex();
        if (selIdx > 0) {
            stkStr = baseComboBox7.getSelectedCode();
            req.setSisnkaiCd(Integer.parseInt(stkStr));
            req.setSisnkaiTaNm((baseComboBox7.getBaseComboBoxItemAt(selIdx))
                    .toString());
        }

        // 設備資産管理事業所の設定
        selIdx = baseComboBox8.getSelectedIndex();
        if (selIdx > 0) {
            stkStr = baseComboBox8.getSelectedCode();
            req.setSisnjgshCd(Integer.parseInt(stkStr));
        }

        // 設備群の設定
        selIdx = baseComboBox9.getSelectedIndex();
        if (selIdx > 0) {
            stkStr = baseComboBox9.getSelectedCode();
            req.setSotignCd(Integer.parseInt(stkStr));
        }

        // イベント区分検索条件の設定
        setEventSrchCondition(req);
        // 検索条件のコンボボックスの名称を設定
        setSearchConditionConbNM(req);

        // v2_2-33 追加開始
        // 故障・しきい値の警報種別の名称を設定
        setSearchConditionAlarmKindNM(req);
        // v2_2-33 追加終了

        // 出力条件をセットします。
        // v2_2-33 変更開始
        // req.setOutJoken(Integer.parseInt(baseComboBox16.getSelectedCode()));
        // 診断情報または試験情報にチェックが付いている場合、出力条件を発生・復旧時間に設定する
        if (checkBox8.isSelected() || checkBox9.isSelected()) {
            req.setOutJoken(EventHistoryDispCP.OUTPUT_HAHUDT_TIME_SERIES);
        } else {
            req.setOutJoken(Integer.parseInt(baseComboBox16.getSelectedCode()));
        }
        // v2_2-33 変更終了

        // 対象期間の設定
        // 開始日時
        String startTime = calendarPanel1.getDate();
        String endTime = calendarPanel2.getDate();
        gCalendar.set(Integer.parseInt(startTime.substring(0, 4)), Integer
                .parseInt(startTime.substring(5, 7)) - 1, Integer
                .parseInt(startTime.substring(8, 10)), ((Integer) spinner1
                .getValue()).intValue(), ((Integer) spinner2.getValue())
                .intValue(), 0);
        gCalendar.set(Calendar.MILLISECOND, 0);

        // 開始日時をBOに設定します。
        req.setStartDt(new Timestamp(gCalendar.getTimeInMillis()));

        // 終了日時
        gCalendar.set(Integer.parseInt(endTime.substring(0, 4)), Integer
                .parseInt(endTime.substring(5, 7)) - 1, Integer
                .parseInt(endTime.substring(8, 10)), ((Integer) spinner3
                .getValue()).intValue(), ((Integer) spinner4.getValue())
                .intValue(), 59);
        gCalendar.set(Calendar.MILLISECOND, 999);

        // 終了日時をBOに設定します。
        req.setOverDt(new Timestamp(gCalendar.getTimeInMillis()));

        return req;
    }

    /**
     * <p>
     * [概 要] 選択されている警報種別の名称を設定します。
     * </p>
     * <p>
     * [詳 細] 検索条件で選択されている警報種別の名称を設定します。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * <p>
     * [履 歴] v2_2-33 追加
     *
     * @param reqBONm  検索条件リクエストパラメータ
     * @return Hashmap 警報種別名称
     */
    private HashMap setSearchConditionAlarmKindNM(EventHistorySrchReqBO reqBONm) {
        String srchNm = new String();
        HashMap hmpAlKindNm = new HashMap();

        // 大区分が警報のみで中区分が選択されていない場合
        if (checkBox1.isSelected() && !checkBox2.isSelected()
                && !checkBox3.isSelected() && !checkBox4.isSelected()
                && !checkBox5.isSelected() && !checkBox6.isSelected()
                && !checkBox7.isSelected() && !checkBox8.isSelected() && !checkBox9.isSelected()) {
            srchNm = "ＳＭＪ，ＭＪ，ＭＮ，ＳＴ，ＵＳ";
            // 故障検索名称を設定
            if (reqBONm == null) {
                // 印刷の場合
                hmpAlKindNm.put(EventHistorySrchResBO.TROUBLESKBN_NM, srchNm);
                hmpAlKindNm.put(EventHistorySrchResBO.SIKISKBN_NM, srchNm);
            } else {
                // ファイル出力の場合
                reqBONm.setTroubleSSrchNm(srchNm);
                reqBONm.setSikiSSrchNm(srchNm);
            }
            return hmpAlKindNm;
        }


        // 故障検索名称を作成
        if ((troubleSrchType & EventHistorySelectAlarmKindDialogCL.SRCH_TYPE_SMJ)
                == EventHistorySelectAlarmKindDialogCL.SRCH_TYPE_SMJ) {
            srchNm = "ＳＭＪ，";
        }
        if ((troubleSrchType & EventHistorySelectAlarmKindDialogCL.SRCH_TYPE_MJ)
                == EventHistorySelectAlarmKindDialogCL.SRCH_TYPE_MJ) {
            srchNm = srchNm + "ＭＪ，";
        }
        if ((troubleSrchType & EventHistorySelectAlarmKindDialogCL.SRCH_TYPE_MN)
                == EventHistorySelectAlarmKindDialogCL.SRCH_TYPE_MN) {
            srchNm = srchNm + "ＭＮ，";
        }
        if ((troubleSrchType & EventHistorySelectAlarmKindDialogCL.SRCH_TYPE_ST)
                == EventHistorySelectAlarmKindDialogCL.SRCH_TYPE_ST) {
            srchNm = srchNm + "ＳＴ，";
        }
        if ((troubleSrchType & EventHistorySelectAlarmKindDialogCL.SRCH_TYPE_US)
                == EventHistorySelectAlarmKindDialogCL.SRCH_TYPE_US) {
            srchNm = srchNm + "ＵＳ，";
        }

        srchNm = srchNm.substring(0, srchNm.length() - 1);

        // 故障検索名称を設定
        if (reqBONm == null) {
            // 印刷の場合
            hmpAlKindNm.put(EventHistorySrchResBO.TROUBLESKBN_NM, srchNm);
        } else {
            // ファイル出力の場合
            reqBONm.setTroubleSSrchNm(srchNm);
        }

        srchNm = "";

        // しきい値検索名称を作成
        if ((sikiSrchType & EventHistorySelectAlarmKindDialogCL.SRCH_TYPE_SMJ)
                == EventHistorySelectAlarmKindDialogCL.SRCH_TYPE_SMJ) {
            srchNm = "ＳＭＪ，";
        }
        if ((sikiSrchType & EventHistorySelectAlarmKindDialogCL.SRCH_TYPE_MJ)
                == EventHistorySelectAlarmKindDialogCL.SRCH_TYPE_MJ) {
            srchNm = srchNm + "ＭＪ，";
        }
        if ((sikiSrchType & EventHistorySelectAlarmKindDialogCL.SRCH_TYPE_MN)
                == EventHistorySelectAlarmKindDialogCL.SRCH_TYPE_MN) {
            srchNm = srchNm + "ＭＮ，";
        }
        if ((sikiSrchType & EventHistorySelectAlarmKindDialogCL.SRCH_TYPE_ST)
                == EventHistorySelectAlarmKindDialogCL.SRCH_TYPE_ST) {
            srchNm = srchNm + "ＳＴ，";
        }
        if ((sikiSrchType & EventHistorySelectAlarmKindDialogCL.SRCH_TYPE_US)
                == EventHistorySelectAlarmKindDialogCL.SRCH_TYPE_US) {
            srchNm = srchNm + "ＵＳ，";
        }

        srchNm = srchNm.substring(0, srchNm.length() - 1);

        // しきい値検索名称を設定
        if (reqBONm == null) {
            hmpAlKindNm.put(EventHistorySrchResBO.SIKISKBN_NM, srchNm);
        } else {
            reqBONm.setSikiSSrchNm(srchNm);
        }

        return hmpAlKindNm;
    }

    /**
     * <P>
     * [概 要] 実行ボタンを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return BaseButton 実行ボタン
     */
    private BaseButton getButton4() {
        if (button4 == null) {
            button4 = new BaseButton("実　行");
            button4.setBounds(13, 630, 120, 25);
            button4.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    executeActionPerformed();
                }
            });
        }
        return button4;
    }

    /**
     * <P>
     * [概 要] 印刷ボタンを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return BaseButton 印刷ボタン
     */
    private BaseButton getButton5() {
        if (button5 == null) {
            button5 = new BaseButton("印　刷");
            button5.setBounds(138, 630, 120, 25);
            button5.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    outputBtnActnPerformed(e, EventHistorySrchReqBO.SYORI_PRINT);
                }
            });
        }
        return button5;
    }

    /**
     * <P>
     * [概 要] ファイル出力ボタンを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return BaseButton ファイル出力ボタン
     */
    private BaseButton getButton6() {
        if (button6 == null) {
            button6 = new BaseButton("ファイル出力");
            button6.setBounds(263, 630, 120, 25);
            button6.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    outputBtnActnPerformed(e, EventHistorySrchReqBO.SYORI_FILE);
                }
            });
        }
        return button6;
    }

    /**
     * <P>
     * [概 要] 警報種別ボタン（故障）を返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * <P>
     * [履 歴] V2_2-33 追加
     * </P>
     *
     * @return BaseButton 警報種別ボタン（故障）
     */
    private BaseButton getButton7() {
        if (button7 == null) {
            button7 = new BaseButton("警報種別");
            button7.setBounds(190, 33, 130, 20);
            button7.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    selectAlarmKindActnPerfomed(ALARM_KIND_TROUBLE);
                }
            });
        }
        return button7;
    }

    /**
     * <P>
     * [概 要] 警報種別ボタン（しきい値）を返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * <P>
     * [履 歴] V2_2-33 追加
     * </P>
     *
     * @return BaseButton 警報種別ボタン（故障）
     */
    private BaseButton getButton8() {
        if (button8 == null) {
            button8 = new BaseButton("警報種別");
            button8.setBounds(190, 123, 130, 20);
            button8.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    selectAlarmKindActnPerfomed(ALARM_KIND_SIKI);
                }
            });
        }
        return button8;
    }

    /**
     * <p>
     * [概 要] ファイル出力、印刷ボタン押下時の処理を行います。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @param e
     *            アクションイベント
     * @param btAction
     *            操作種別（ボタン）
     */
    protected void outputBtnActnPerformed(ActionEvent e, int btAction) {

        // CWK2-0109SP修正開始
        //        // 入力チェックを行います。
        //        if (!chkInputInfo()) {
        //            return;
        //        }
        //        // 処理区分の設定
        //        syoriKbn = btAction;
        //        // 実行時のパラメータ設定
        //        reqBO = setExecParam();
        //
        //        // 検索区分に検索実行を設定
        //        setSearchKbn(reqBO);
        //        // ボタン押下後の共通処理を実行します。
        //        execBtnInit(syoriKbn, reqBO);
        //        // CSV出力データ作成処理を非同期で行うスレッド
        //        EventHistorySrchExecThread thrd = new
        // EventHistorySrchExecThread(this, reqBO, true);
        //        thrd.start();

        // 入力チェックを行います。
        if (!chkInputInfo()) {
            return;
        }
        // 処理区分の設定
        syoriKbn = btAction;
        setSyoriButtonKbn(SYORI_KBN_PRINTFILE);

        // 実行時のパラメータ設定
        reqBO = setExecParam();

        // 検索区分に検索実行を設定
        // 全国検索の場合
        if ((ClientCommonInfo.getInstance()).isAllAreasClient()
                && baseComboBox1.getSelectedIndex() == 0) {
            // 実行処理を設定します。
            reqBO[0].setSrchKbn(EventHistorySrchReqBO.SEARCH_KBN_COUNT);
            reqBO[1].setSrchKbn(EventHistorySrchReqBO.SEARCH_KBN_COUNT);
        } else {
            // 実行処理を設定します。
            reqBO[0].setSrchKbn(EventHistorySrchReqBO.SEARCH_KBN_COUNT);
        }

        // ボタン押下後の共通処理を実行します。
        execBtnInit(syoriKbn, reqBO);

        // 検索実行処理を非同期で行うスレッド
        EventHistorySrchExecThread thrd = new EventHistorySrchExecThread(this,
                reqBO, true, false, true);
        thrd.start();
        // CWK2-0109SP修正終了
    }

    /**
     * <P>
     * [概 要] 検索実行、帳票出力、ファイル出力のパラメータをセットします。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return チェック結果
     */
    private EventHistorySrchReqBO[] setExecParam() {
        // サーバーへのリクエストパラメータの設定
        // 全国検索の場合
        if ((ClientCommonInfo.getInstance()).isAllAreasClient()
                && baseComboBox1.getSelectedIndex() == 0) {
            reqBO = new EventHistorySrchReqBO[2];

            // 画面検索条件
            reqBO[0] = setInputInfoToBO();
            reqBO[1] = setInputInfoToBO();
            // 接続OPCの設定
            reqBO[0].setOpcSbtCd(OpsSbtCdConstants.EAST);
            reqBO[1].setOpcSbtCd(OpsSbtCdConstants.WEST);
            // 遷移元画面フラグを設定します。
            reqBO[0].setGamenFlg(cp.getGamenFlg());
            reqBO[1].setGamenFlg(cp.getGamenFlg());
            // メッセージIDをセットする
            reqBO[0].setMessageId(MESSAGE_ID);
            reqBO[1].setMessageId(MESSAGE_ID);
            // 処理区分をセット
            reqBO[0]
                    .setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
            reqBO[1]
                    .setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
            // 送信元機能IDをセット
            reqBO[0].setSenderFunctionId(FUNCTION_ID);
            reqBO[1].setSenderFunctionId(FUNCTION_ID);
            // 送信元機能名をセット
            reqBO[0].setSenderFunctionName(FUNCTION_NAME);
            reqBO[1].setSenderFunctionName(FUNCTION_NAME);
            // 検索タイプ
            reqBO[0].setSrchType("");
            reqBO[1].setSrchType("");
            reqBO[0].setInitFlg(1);
            reqBO[1].setInitFlg(1);
            // CWK2-0059MA 削除開始
            //            // 検索閾値
            //            reqBO[0].setCountDataMax(maxSearchCnt);
            //            reqBO[1].setCountDataMax(maxSearchCnt);
            //            // CWK2-0109SP 追加開始
            //            // 画面表示閾値
            //            reqBO[0].setCountDispLimit(dispLimitCnt);
            //            reqBO[1].setCountDispLimit(dispLimitCnt);
            //            // CWK2-0109SP 追加終了
            // CWK2-0059MA 削除終了

            // 端末識別区分
            reqBO[0].setOpssbtCd(opcKbn);
            reqBO[1].setOpssbtCd(opcKbn);
        } else {
            reqBO = new EventHistorySrchReqBO[1];
            // 画面検索条件
            reqBO[0] = setInputInfoToBO();

            // 接続OPCの設定
            if (baseComboBox1.getSelectedIndex() > 0) {
                // 選択されたエリアのOPCを設定
                reqBO[0].setOpcSbtCd(Integer.parseInt(baseComboBox1
                        .getSelectedCode().substring(0, 1)));
            } else {
                // ログインユーザーのOPCを設定
                reqBO[0].setOpcSbtCd(opcKbn);
            }
            // 遷移元画面フラグを設定します。
            reqBO[0].setGamenFlg(cp.getGamenFlg());
            // メッセージIDをセットする
            reqBO[0].setMessageId(MESSAGE_ID);
            // 処理区分をセット
            reqBO[0]
                    .setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
            // 送信元機能IDをセット
            reqBO[0].setSenderFunctionId(FUNCTION_ID);
            // 送信元機能名をセット
            reqBO[0].setSenderFunctionName(FUNCTION_NAME);
            // 検索タイプ
            reqBO[0].setSrchType("");
            reqBO[0].setInitFlg(1);
            // CWK2-0059MA 削除開始
            //            // 検索閾値
            //            reqBO[0].setCountDataMax(maxSearchCnt);
            //            // CWK2-0109SP 追加開始
            //            // 画面表示閾値
            //            reqBO[0].setCountDispLimit(dispLimitCnt);
            //            // CWK2-0109SP 追加終了
            // CWK2-0059MA 削除終了

            // 端末識別区分
            reqBO[0].setOpssbtCd(opcKbn);
        }
        return reqBO;
    }

    /**
     * <p>
     * [概 要] 帳票出力処理を行います。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @param newCp
     *            メインデータ
     * @param scrname
     *            画面名
     */
    private void outputPrintHandler(EventHistoryDispCP newCp, String scrname) {
        EventHistoryPrintOut evntPrintOut = null;
        StringBuffer sbfXml = null;
        try {
            sbfXml = new StringBuffer();
            evntPrintOut = new EventHistoryPrintOut();

            // v2_2-33 変更開始
            // XML文字列作成
            //sbfXml.append(evntPrintOut.getXml(reqBO[0], setSelConbNM(),
            //        evntPrintOut.getPrintListAlarmData(newCp, new ArrayList()),
            //        FUNCTION_ID));
            sbfXml.append(evntPrintOut.getXml(reqBO[0], setSelConbNM(), setSearchConditionAlarmKindNM(null),
                    evntPrintOut.getPrintListAlarmData(newCp, new ArrayList()),
                    FUNCTION_ID));
            // v2_2-33 変更終了

            // 帳票印刷 イベント履歴情報表示画面（警報のみ or 複合）を行います。

            // v2_2-33 変更開始
            //evntPrintOut.outputHtml(sbfXml.toString(), FUNCTION_NAME,
            //        FUNCTION_ID);
            evntPrintOut.outputHtml(sbfXml.toString(), FUNCTION_NAME,
                    FUNCTION_ID, newCp.getOutputCondition());
            // v2_2-33 変更終了

        } catch (XsltHelperException exception) {
            // 処理異常ログを出力
            setErrorMsgDlg(exception, FAILED_XSLT_ERROR);
        } catch (IOException exception) {
            // 処理異常ログを出力
            setErrorMsgDlg(exception, FAILED_PRINT_ERROR);
        } catch (Exception exception) {
            // 処理異常ログを出力
            setErrorMsgDlg(exception, FAILED_PRINT_ERROR);
        } finally {
            sbfXml = null;
            evntPrintOut = null;
        }
    }

    /**
     * <p>
     * [概 要] ＣＳＶ出力処理を行います。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @param newCp
     *            メインデータ
     * @param scrname
     *            画面名
     * @param csvflg
     *            CSV処理フラグ
     */
    private void outputCsvHandler(EventHistoryDispCP newCp, String scrname,
            int csvflg) {
        EventHistoryFileOutput evntCsvOut = null;
        try {
            evntCsvOut = new EventHistoryFileOutput();
            // CSV出力 イベント履歴情報表示画面（警報のみ or 複合）を行います。
            evntCsvOut.outputCsv(newCp, this, csvflg);
        } catch (Exception exception) {
            // 処理異常ログを出力
            setErrorMsgDlg(exception, FAILED_CSVOUT_ERROR);
        } finally {
            evntCsvOut = null;
        }
    }

    /**
     * <P>
     * [概 要] 電話、FAX、メールテキストフィールドを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return 電話、FAX、メールテキストフィールド
     */
    private BaseTextField getTextField1() {
        if (textField1 == null) {
            textField1 = new BaseTextField();
            textField1.setBounds(135, 63, 205, 20);
            textField1.setEditable(false);
            textField1.setLimitLen(30, false);
            textField1.setText("電話、ＦＡＸ、メール");
        }
        return textField1;
    }

    /**
     * <P>
     * [概 要] メインパネルを返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return BasePanel メインパネル
     */
    private BasePanel getMainPanel() {
        if (mainPanel == null) {
            mainPanel = new DrowLineBasePanel();
            mainPanel.setLayout(null);
            // 画面表示項目
            mainPanel.add(getPanel1(), null);
            mainPanel.add(getLabel16(), null);
            mainPanel.add(getBaseComboBox16(), null);
            mainPanel.add(getButton2(), null);
            mainPanel.add(getButton4(), null);
            mainPanel.add(getButton5(), null);
            mainPanel.add(getButton6(), null);

        }
        return mainPanel;
    }

    /**
     * <P>
     * [概 要] パネル1を返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return パネル1
     */
    private BasePanel getPanel1() {
        if (panel1 == null) {
            panel1 = new BasePanel();
            panel1.setLayout(null);
            BaseTitledBorder tb = new BaseTitledBorder("");
            panel1.setBorder(tb);
            panel1.setBounds(10, 10, 975, 580);
            panel1.add(getPanel2(), null);
            panel1.add(getPanel3(), null);
            panel1.add(getPanel4(), null);
            panel1.add(getCalendarPanel1(), null);
            panel1.add(getCalendarPanel2(), null);
            panel1.add(getSpinner1(), null);
            panel1.add(getSpinner2(), null);
            panel1.add(getSpinner3(), null);
            panel1.add(getSpinner4(), null);
            panel1.add(getLabel32(), null);
            panel1.add(getLabel33(), null);
            panel1.add(getLabel34(), null);
            panel1.add(getLabel35(), null);
            panel1.add(getLabel36(), null);
            panel1.add(getLabel31(), null);
        }
        return panel1;
    }

    /**
     * <P>
     * [概 要] パネル2を返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return パネル2
     */
    private BasePanel getPanel2() {
        if (panel2 == null) {
            panel2 = new BasePanel();
            panel2.setLayout(null);
            BaseTitledBorder tb = new BaseTitledBorder("検索条件１");
            panel2.setBorder(tb);
            panel2.setBounds(10, 10, 955, 115);
            panel2.add(getLabel1(), null);
            panel2.add(getBaseComboBox1(), null);
            panel2.add(getLabel2(), null);
            panel2.add(getBaseComboBox2(), null);
            panel2.add(getLabel3(), null);
            panel2.add(getBaseComboBox3(), null);
            panel2.add(getLabel4(), null);
            panel2.add(getBaseComboBox4(), null);
            panel2.add(getLabel5(), null);
            panel2.add(getBaseComboBox5(), null);
            panel2.add(getLabel6(), null);
            panel2.add(getBaseComboBox6(), null);
            panel2.add(getButton1(), null);
            panel2.add(getButton3(), null);
        }
        return panel2;
    }

    /**
     * <P>
     * [概 要] パネル3を返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return パネル3
     */
    private BasePanel getPanel3() {
        if (panel3 == null) {
            panel3 = new BasePanel();
            panel3.setLayout(null);
            BaseTitledBorder tb = new BaseTitledBorder("検索条件２");
            panel3.setBorder(tb);
            panel3.setBounds(10, 130, 955, 85);
            panel3.add(getLabel7(), null);
            panel3.add(getBaseComboBox7(), null);
            panel3.add(getLabel8(), null);
            panel3.add(getBaseComboBox8(), null);
            panel3.add(getLabel9(), null);
            panel3.add(getBaseComboBox9(), null);
        }
        return panel3;
    }

    /**
     * <P>
     * [概 要] パネル4を返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return パネル4
     */
    private BasePanel getPanel4() {
        if (panel4 == null) {
            panel4 = new BasePanel();
            panel4.setLayout(null);
            BaseTitledBorder tb = new BaseTitledBorder("イベント区分");
            panel4.setBorder(tb);
            panel4.setBounds(10, 220, 955, 305);
            panel4.add(getPanel5(), null);
            panel4.add(getPanel6(), null);
        }
        return panel4;
    }

    /**
     * <P>
     * [概 要] パネル5を返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return パネル5
     */
    private BasePanel getPanel5() {
        if (panel5 == null) {
            panel5 = new BasePanel();
            panel5.setLayout(null);
            BaseTitledBorder tb = new BaseTitledBorder("");
            panel5.setBorder(tb);
            panel5.setBounds(15, 18, 410, 275);
            panel5.add(getCheckBox1(), null);
            panel5.add(getCheckBox2(), null);
            panel5.add(getCheckBox3(), null);
            panel5.add(getCheckBox4(), null);
            panel5.add(getCheckBox5(), null);
            panel5.add(getCheckBox6(), null);
            panel5.add(getCheckBox7(), null);
            panel5.add(getCheckBox8(), null);
            panel5.add(getCheckBox9(), null);
            panel5.add(getLabel21(), null);
            panel5.add(getLabel19(), null);
            panel5.add(getLabel20(), null);

            // v2_2-33 変更開始
            //panel5.add(getBaseComboBox10(), null);
            //panel5.add(getBaseComboBox11(), null);
            panel5.add(getButton7());
            panel5.add(getButton8());
            // v2_2-33 変更終了

            panel5.add(getBaseComboBox12(), null);
        }
        return panel5;
    }

    /**
     * <P>
     * [概 要] パネル6を返します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return パネル6
     */
    private BasePanel getPanel6() {
        if (panel6 == null) {
            panel6 = new BasePanel();
            panel6.setLayout(null);
            BaseTitledBorder tb = new BaseTitledBorder("");
            panel6.setBorder(tb);
            panel6.setBounds(420, 18, 520, 275);
            panel6.add(getCheckBox10(), null);
            panel6.add(getCheckBox11(), null);
            panel6.add(getCheckBox12(), null);
            panel6.add(getCheckBox13(), null);
            //IV-V1-2-1 削除行
            //panel6.add(getCheckBox14(), null);
            panel6.add(getLabel10(), null);
            panel6.add(getLabel13(), null);
            panel6.add(getLabel14(), null);
            panel6.add(getBaseComboBox13(), null);
            panel6.add(getBaseComboBox14(), null);
            panel6.add(getBaseComboBox15(), null);
            panel6.add(getBaseComboBox17(), null);
            panel6.add(getBaseComboBox18(), null);
            panel6.add(getTextField1(), null);
        }
        return panel6;
    }

    /**
     * <P>
     * [概 要] コンボボックス選択値が変更された場合、呼ばれます。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @param idx
     *            ウインドウイベント
     */
    protected void combAreaChangeActionPerformed(int idx) {

        // 画面表示中イベントを無効にする
        if (invalFlg) {
            return;
        }

        // 検索フラグ
        String[] srchFlg = { "", "", "", "", "", "", "", "", "" };
        String srchType = "";

        // 検索フラグの初期化
        for (int i = 0; i < srchFlg.length; i++) {
            srchFlg[i] = EventHistorySrchReqBO.SEARCH_TYPE_0;
        }

        // 画面検索条件の取得
        // 支店CDを取得します。
        // 支店の東西OPC識別CDを取得します。
        String sitendCdSel = baseComboBox1.getSelectedCode();
        String sitendCd = "";
        String opcCd = "";
        if (sitendCdSel != null && sitendCdSel.length() > 0) {
            sitendCd = sitendCdSel.substring(1);
            opcCd = sitendCdSel.substring(0, 1);
        }
        // 営業店コードを取得します。
        String eigyoCd = baseComboBox2.getSelectedCode();
        // サービスセンタコードを取得します。
        String scCd = baseComboBox3.getSelectedCode();
        // ビルIDを取得します。
        String billId = baseComboBox4.getSelectedCode();
        // フロアCDを取得します。
        String floorCd = baseComboBox5.getSelectedCode();

        // コンボボックスの配列を生成する
        BaseComboBox[] cbx = new BaseComboBox[] { baseComboBox1, baseComboBox2,
                baseComboBox3, baseComboBox4, baseComboBox5, baseComboBox6 };

        // インディクス
        int selected = cbx[idx].getSelectedIndex();
        for (int i = 5; i > idx; i--) {
            cbx[i].removeAllItems();
        }

        // 選択なしの場合、サーバへ送信しない。
        if (selected <= 0) {
            // 下位のコンボボックスを不活性化します。
            for (int i = 5; i > idx; i--) {
                cbx[i].setEnabled(false);
            }
            return;
        } else {
            // 下位のコンボボックスを不活性化します。
            for (int j = 5; j > idx + 1; j--) {
                cbx[j].setEnabled(false);
            }
        }

        // リクエストＢＯを作成
        reqBO = new EventHistorySrchReqBO[1];
        reqBO[0] = new EventHistorySrchReqBO();

        // エリアを選択した場合
        if (idx == 0 && selected > 0) {
            // 検索フラグをタイプ１でセットします。
            srchFlg[1] = EventHistorySrchReqBO.SEARCH_TYPE_1;
            reqBO[0].setSitenCd(Integer.parseInt(sitendCd));
        }

        // 県域を選択した場合
        if (idx == 1 && selected > 0) {
            // 検索フラグをタイプ１でセットします。
            srchFlg[2] = EventHistorySrchReqBO.SEARCH_TYPE_1;
            reqBO[0].setSitenCd(Integer.parseInt(sitendCd));
            reqBO[0].setEigyoCd(Integer.parseInt(eigyoCd));
        }

        // サービスセンタを選択した場合
        if (idx == 2 && selected > 0) {
            // 検索フラグをタイプ１でセットします。
            srchFlg[3] = EventHistorySrchReqBO.SEARCH_TYPE_1;
            reqBO[0].setSitenCd(Integer.parseInt(sitendCd));
            reqBO[0].setEigyoCd(Integer.parseInt(eigyoCd));
            reqBO[0].setScCd(Integer.parseInt(scCd));
        }

        // ビルを選択した場合
        if (idx == 3 && selected > 0) {
            // 検索フラグをタイプ１でセットします。
            srchFlg[4] = EventHistorySrchReqBO.SEARCH_TYPE_1;
            reqBO[0].setSitenCd(Integer.parseInt(sitendCd));
            reqBO[0].setEigyoCd(Integer.parseInt(eigyoCd));
            reqBO[0].setScCd(Integer.parseInt(scCd));
            reqBO[0].setBillId(billId);
        }

        // フロアを選択した場合
        if (idx == 4 && selected > 0) {
            // 検索フラグをタイプ１でセットします。
            srchFlg[5] = EventHistorySrchReqBO.SEARCH_TYPE_1;
            reqBO[0].setSitenCd(Integer.parseInt(sitendCd));
            reqBO[0].setEigyoCd(Integer.parseInt(eigyoCd));
            reqBO[0].setScCd(Integer.parseInt(scCd));
            reqBO[0].setBillId(billId);
            reqBO[0].setFloorCd(Integer.parseInt(floorCd));
        }

        // 初期フラグをセットする
        reqBO[0].setInitFlg(1);

        // メッセージIDをセットする
        reqBO[0].setMessageId(MESSAGE_ID);

        // 東西ＯＰＣ識別ＣＤをセット
        if (opcCd.length() > 0) {
            // エリアが選択されている場合
            reqBO[0].setOpcSbtCd(Integer.parseInt(opcCd));
        } else {
            reqBO[0].setOpcSbtCd(opcKbn);
        }

        // 端末共通情報の設定
        setCilentInfo(reqBO[0]);
        // 処理区分をセット
        reqBO[0].setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);

        // 送信元機能名をセット
        reqBO[0].setSenderFunctionId(FUNCTION_ID);
        reqBO[0].setSenderFunctionName(FUNCTION_NAME);

        // 検索タイプを生成します。
        for (int j = 0; j < srchFlg.length; j++) {
            srchType = srchType + srchFlg[j];
        }

        // 検索タイプをセットする
        reqBO[0].setSrchType(srchType);

        // 画面再処理を非同期で行うスレッド
        endFlg = false;
        SComEventThread thrd = new SComEventThread(this, reqBO[0], true);
        thrd.start();
    }

    /**
     * <P>
     * [概 要] 資産管理会社コンボボックス選択値が変更された場合、呼ばれます。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     */
    protected void combMngCompChangeActionPerformed() {

        // 画面表示中イベントを無効にする
        if (invalFlg) {
            return;
        }

        int selectedIdx = baseComboBox7.getSelectedIndex();
        if (selectedIdx <= 0) {
            baseComboBox8.removeAllItems();
            baseComboBox8.setEnabled(false);
            return;
        }

        // 検索フラグ
        String[] srchFlg = { "", "", "", "", "", "", "", "", "" };
        String srchType = "";

        // 検索フラグの初期化
        for (int i = 0; i < srchFlg.length; i++) {
            srchFlg[i] = EventHistorySrchReqBO.SEARCH_TYPE_0;
        }

        // リクエストＢＯを作成
        reqBO = new EventHistorySrchReqBO[1];
        reqBO[0] = new EventHistorySrchReqBO();
        srchFlg[7] = EventHistorySrchReqBO.SEARCH_TYPE_1;

        // 資産管理会社コードをセットします。
        String code = baseComboBox7.getSelectedCode();
        reqBO[0].setSisnkaiCd(Integer.parseInt(code));

        // 初期フラグをセットする
        reqBO[0].setInitFlg(1);

        // メッセージIDをセットする
        reqBO[0].setMessageId(MESSAGE_ID);

        // 支店の東西OPC識別CDを取得します。
        String sitendCdSel = baseComboBox1.getSelectedCode();
        String opcCd = "";
        if (sitendCdSel != null && sitendCdSel.length() > 0) {
            opcCd = sitendCdSel.substring(0, 1);
        }

        // 東西ＯＰＣ識別ＣＤをセット
        if (opcCd.length() > 0) {
            // エリアが選択されている場合
            reqBO[0].setOpcSbtCd(Integer.parseInt(opcCd));
        } else {
            reqBO[0].setOpcSbtCd(opcKbn);
        }

        // 端末共通情報の設定
        setCilentInfo(reqBO[0]);
        // 処理区分をセット
        reqBO[0].setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);

        // 送信元機能名をセット
        reqBO[0].setSenderFunctionId(FUNCTION_ID);
        reqBO[0].setSenderFunctionName(FUNCTION_NAME);

        // 検索タイプを生成します。
        for (int j = 0; j < srchFlg.length; j++) {
            srchType = srchType + srchFlg[j];
        }

        // 検索タイプをセットする
        reqBO[0].setSrchType(srchType);

        // 画面再処理を非同期で行うスレッド
        endFlg = false;
        SComEventThread thrd = new SComEventThread(this, reqBO[0], true);
        thrd.start();
    }

    /**
     * <P>
     * [概 要] ビル検索画面を呼び表示します。
     * </p>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     */
    private void callBilSrch() {
        // CWK2-0059MA 追加開始
        // ビル検索画面が表示可能かを判定します。
        if (bilSrchCL != null && bilSrchCL.isDisplayable()) {
            if (MHH.isDebug()) {
                MHH.debug("ビル検索画面起動済み");
            }
            return;
        }
        // CWK2-0059MA 追加終了

        // 子画面から遷移パラメータです。
        if (delivListBil == null) {
            delivListBil = new ArrayList();
        }

        // ビル検索画面を生成
        // CWK2-0059MA 修正行
        //        BilSrchCL bilSrchCL = new BilSrchCL(callBackBil);
        bilSrchCL = new BilSrchCL(callBackBil);

        // ビル検索画面を表示
        bilSrchCL.setVisible(true);

        // ビル検索画面に遷移パラメータ情報を譲渡
        bilSrchCL.receiveParentParameter(getBilSrchCp());

        // ビル検索画面の初期情報表示処理を実行
        bilSrchCL.displayBilSrch();
    }

    /**
     * <P>
     * [概 要] ビル検索画面への引渡しパラメータを設定します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @return BilSrchCP ビル検索引渡しパラメータ
     */
    private BilSrchCP getBilSrchCp() {
        // ビル検索引渡しパラメータを設定します。
        BilSrchCP newCp = new BilSrchCP();

        // 東西OPC判別フラグを設定します。
        newCp.setWeOpcFlg(BilDataReqBO.WEOPC_FLG_BASIC);

        // 選択数判別フラグ(選択数判別フラグ（単一行選択）)を設定します。
        newCp.setChoiceSelectedFlg(BilSrchCP.SELECTION_MODE_SINGLE);

        // 業拡判断フラグ（業拡エリア、県域、サービスセンタ、ビルを含みます）を設定します。
        newCp.setGyokakuFlg(BilSrchCP.GYOKAKU_MODE_OFF);

        // 履歴対象フラグ
        newCp.setHistoryTargetFlg(true);

        if (baseComboBox1.getItemCount() > 0
                && baseComboBox1.getSelectedIndex() > 0) {
            // ブロック支店CDを設定します。
            String sitenCd = baseComboBox1.getSelectedCode();
            if (sitenCd != null && sitenCd.length() > 0) {
                newCp.setSitenCd(parseInt(sitenCd.substring(1)));
            }
            // ブロック支店名称
            newCp.setSitenNm(baseComboBox1.getSelectedItem().toString());
        }
        if (baseComboBox2.getItemCount() > 0
                && baseComboBox2.getSelectedIndex() > 0) {
            // 県域支店CDを設定します。
            newCp.setEigyoCd(parseInt(baseComboBox2.getSelectedCode()));
            // 県域支店名称を設定します。
            newCp.setEigyoNm(baseComboBox2.getSelectedItem().toString());
        }
        if (baseComboBox3.getItemCount() > 0
                && baseComboBox3.getSelectedIndex() > 0) {
            // サービスセンタCDを設定します。
            newCp.setScCd(parseInt(baseComboBox3.getSelectedCode()));
            // サービスセンタ名称を設定します。
            newCp.setScNm(baseComboBox3.getSelectedItem().toString());
        }

        // v2_2-49 削除開始
        //if (baseComboBox4.getItemCount() > 0
                //&& baseComboBox4.getSelectedIndex() > 0) {
            // ビルIDを設定します。
            //newCp.setBillId(baseComboBox4.getSelectedCode());
            // ビル名称を設定します。
            //newCp.setBillNm(baseComboBox4.getSelectedItem().toString());
        //}
        // v2_2-49 削除開始

        if (MHH.isDebug()) {
            MHH.debug("ビル検索引渡しパラメータ:" + newCp.toString());
        }
        return newCp;
    }

    /**
     * <P>
     * [概 要] クリアボタン押下時の処理です。
     * </p>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     */
    public void doClearBtn() {
        // エリア～設備種別群をクリアします。
        // コンボボックスの配列を生成する
        BaseComboBox[] cbx = new BaseComboBox[] { baseComboBox1, baseComboBox2,
                baseComboBox3, baseComboBox4, baseComboBox5, baseComboBox6 };
        for (int i = 0; i < cbx.length; i++) {
            cbx[i].removeAllItems();
            cbx[i].setEnabled(false);
        }

        // リクエストＢＯを作成
        reqBO = new EventHistorySrchReqBO[1];
        reqBO[0] = new EventHistorySrchReqBO();
        EventHistorySrchCP clearCp = new EventHistorySrchCP();
        clearCp.setSisnkaiCd(cp.getSisnkaiCd());
        clearCp.setSisnjgshCd(cp.getSisnjgshCd());
        clearCp.setSotignCd(cp.getSotignCd());

        // 検索タイプを作成します。
        String srchType = getInitSrchType(reqBO[0], clearCp, true);
        reqBO[0].setSrchType(srchType);
        reqBO[0].setInitFlg(1);

        // メッセージIDをセットする
        reqBO[0].setMessageId(MESSAGE_ID);

        // 東西ＯＰＣ識別ＣＤをセット
        reqBO[0].setOpcSbtCd(opcKbn);

        // エリア検索範囲ＯＰＣ識別ＣＤをセット
        if (!(ClientCommonInfo.getInstance()).isAllAreasClient()) {
            reqBO[0].setOpssbtCd(opcKbn);
        }

        // 端末共通情報の設定
        setCilentInfo(reqBO[0]);
        // 送信元機能名をセット
        reqBO[0].setSenderFunctionId(FUNCTION_ID);
        reqBO[0].setSenderFunctionName(FUNCTION_NAME);

        // 検索条件クリア処理を非同期で行うスレッド
        endFlg = false;
        SComEventThread thrd = new SComEventThread(this, reqBO[0]);
        thrd.start();
    }

    /**
     * <p>
     * [概 要] 警報一覧から警報を選択した後のコールバックを行います。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @param opsSbtCd
     *            東西OPC識別CD
     * @param keihoId
     *            警報ID
     */
    public void alarmHistorySelCallBack(int opsSbtCd, long keihoId) {
        if (cp != null && parentFrame != null) {
            if (cp.getGamenFlg() == EventHistorySrchCP.FROM_SUPPORT_INFO
                    && parentFrame instanceof IAlarmHistorySelCallBack) {
                // 自画面を非表示
                this.setVisible(false);
                // 親画面を活性化
                parentFrame.setEnabled(true);
                // コールバック処理を呼出
                ((IAlarmHistorySelCallBack) parentFrame)
                        .alarmHistorySelCallBack(opsSbtCd, keihoId);
                // 自画面を閉じる
                closeActionPerformed();
            }
        }
    }

    /**
     * <P>
     * [概 要] ビル検索子画面から遷移パラメータを受けます。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @param newDelivListBil
     *            結果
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
            // コンボボックスの配列を生成する
            BaseComboBox[] cbx = new BaseComboBox[] { baseComboBox1,
                    baseComboBox2, baseComboBox3, baseComboBox4, baseComboBox5,
                    baseComboBox6 };
            for (int i = 0; i < cbx.length; i++) {
                cbx[i].removeAllItems();
                cbx[i].setEnabled(false);
            }

            // リクエストＢＯを作成
            // CWK2-0246SI4 修正行
            //            EventHistorySrchReqBO srhReqBO = new EventHistorySrchReqBO();
            reqBO[0] = new EventHistorySrchReqBO();

            EventHistorySrchCP newCp = new EventHistorySrchCP();
            newCp.setSitenCd(bilDataCp.getSitenCd());
            newCp.setEigyoCd(bilDataCp.getEigyoCd());
            newCp.setScCd(bilDataCp.getScCd());
            newCp.setBillId(bilDataCp.getBillId());

            // CWK2-0246SI4 修正開始
            // 検索タイプを作成します。
            //            String srchType = getCallBackSrchType(srhReqBO, newCp);
            //            srhReqBO.setSrchType(srchType);
            //            srhReqBO.setInitFlg(1);
            //
            //            // メッセージIDをセットする
            //            srhReqBO.setMessageId(MESSAGE_ID);
            //
            //            // 東西ＯＰＣ識別ＣＤをセット
            //            srhReqBO.setOpcSbtCd(bilDataCp.getOpssbtCd());
            //
            //            // エリア検索範囲ＯＰＣ識別ＣＤをセット
            //            if (bilDataCp.getOpssbtCd() != OpsSbtCdConstants.OTHERS) {
            //                srhReqBO.setOpssbtCd(bilDataCp.getOpssbtCd());
            //            }
            //
            //            // 端末共通情報の設定
            //            setCilentInfo(srhReqBO);
            //            // 処理区分をセット
            //            srhReqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
            //
            //            // 送信元機能名をセット
            //            srhReqBO.setSenderFunctionId(FUNCTION_ID);
            //            srhReqBO.setSenderFunctionName(FUNCTION_NAME);

            String srchType = getCallBackSrchType(reqBO[0], newCp);
            reqBO[0].setSrchType(srchType);
            reqBO[0].setInitFlg(1);

            // メッセージIDをセットする
            reqBO[0].setMessageId(MESSAGE_ID);

            // 東西ＯＰＣ識別ＣＤをセット
            reqBO[0].setOpcSbtCd(bilDataCp.getOpssbtCd());

            // エリア検索範囲ＯＰＣ識別ＣＤをセット
            if (bilDataCp.getOpssbtCd() != OpsSbtCdConstants.OTHERS) {
                reqBO[0].setOpssbtCd(bilDataCp.getOpssbtCd());
            }

            // 端末共通情報の設定
            setCilentInfo(reqBO[0]);
            // 処理区分をセット
            reqBO[0]
                    .setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);

            // 送信元機能名をセット
            reqBO[0].setSenderFunctionId(FUNCTION_ID);
            reqBO[0].setSenderFunctionName(FUNCTION_NAME);
            // CWK2-0246SI4 修正終了

            // ビル検索画面表示処理を非同期で行うスレッド
            endFlg = false;
            // CWK2-0246SI4 修正行
            //            SComEventThread thrd = new SComEventThread(this, srhReqBO);
            SComEventThread thrd = new SComEventThread(this, reqBO[0]);
            thrd.start();
        }
    }

    /**
     * <P>
     * [概 要] 検索タイプ（ビル検索画面から戻る場合）を取得します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @param req
     *            リクエスト
     * @param newCp
     *            画面間パラメータです
     * @return 検索タイプ
     */
    private String getCallBackSrchType(EventHistorySrchReqBO req,
            EventHistorySrchCP newCp) {

        // 検索フラグ
        String[] srchFlg = { "", "", "", "", "", "", "", "", "" };
        String srchType = "";
        for (int i = 0; i < srchFlg.length; i++) {
            srchFlg[i] = EventHistorySrchReqBO.SEARCH_TYPE_0;
        }
        String wkStr = null;

        // ブロック支店CDです。
        int wkInt = newCp.getSitenCd();
        req.setSitenCd(wkInt);
        srchFlg[0] = EventHistorySrchReqBO.SEARCH_TYPE_1;
        if (wkInt != NullValueConstants.INT_NULL) {
            srchFlg[1] = EventHistorySrchReqBO.SEARCH_TYPE_1;
        }

        // 県域支店CDです。
        wkInt = newCp.getEigyoCd();
        if (!srchFlg[1].equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
            if (wkInt != NullValueConstants.INT_NULL) {
                req.setEigyoCd(wkInt);
                srchFlg[2] = EventHistorySrchReqBO.SEARCH_TYPE_1;
            }
        }

        // サービスセンタCDです。
        wkInt = newCp.getScCd();
        if (!srchFlg[2].equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
            if (wkInt != NullValueConstants.INT_NULL) {
                req.setScCd(wkInt);
                srchFlg[3] = EventHistorySrchReqBO.SEARCH_TYPE_1;
            }
        }

        // ビルIDです。
        wkStr = newCp.getBillId();
        if (!srchFlg[3].equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
            if (wkStr != null && wkStr.length() > 0) {
                req.setBillId(wkStr);
                srchFlg[4] = EventHistorySrchReqBO.SEARCH_TYPE_1;
            }
        }

        // 検索タイプを生成します。
        for (int j = 0; j < srchFlg.length; j++) {
            srchType = srchType + srchFlg[j];
        }
        return srchType;
    }

    /**
     * <P>
     * [概 要] コンボボックスの選択肢リストを作成します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @param comboBox
     *            コンボボックス
     * @param dataList
     *            データリスト
     * @param keyView
     *            表示内容キー
     * @param keyCode
     *            コードキー
     * @param selCode
     *            選択状態
     * @param addCode
     *            付加情報
     */
    private void setComboboxList(BaseComboBox comboBox, List dataList,
            String keyView, String keyCode, String selCode, String addCode) {
        // 一旦すべて削除
        comboBox.setEnabled(true);
        comboBox.removeAllItems();

        // 空の要素を追加
        BaseComboBoxItem empty = new BaseComboBoxItem("");
        comboBox.addBaseComboBoxItem(empty);

        int idx = 0;
        int delCnt = 0;
        String bkcode = "";
        if (dataList != null) {
            for (int i = 0; i < dataList.size(); i++) {
                Map row = (Map) dataList.get(i);
                String code = null;
                if (row.get(keyCode) != null) {
                    code = row.get(keyCode).toString();
                }
                // 同じコードが一回だけ表示します。
                if (code.equals(bkcode)) {
                    delCnt++;
                    continue;
                } else {
                    bkcode = code;
                }
                // 表示名称を取得します。
                String view = null;
                if (row.get(keyView) != null) {
                    view = row.get(keyView).toString();
                }

                // 選択状態を判断します。
                if (idx == 0 && selCode != null && code != null
                        && (selCode.trim()).equals(code.trim())) {
                    idx = i + 1 - delCnt;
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

                if (MHH.isDebug()) {
                    MHH.debug("code=" + code + ",view=" + view);
                }

                BaseComboBoxItem item = new BaseComboBoxItem(view, code);
                comboBox.addBaseComboBoxItem(item);

            }
            // コンボボックスの値が1件のみの場合の処理
            if (dataList.size() == 1) {
                idx = 1;
            }
        }
        comboBox.setSelectedIndex(idx);
    }

    /**
     * <P>
     * [概 要] コンボボックスの選択肢リストを作成します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @param comboBox
     *            コンボボックス
     * @param dataList
     *            データリスト
     * @param keyView
     *            表示内容キー
     * @param keyCode
     *            コードキー
     * @param selCode
     *            選択状態
     */
    private void setComboboxList(BaseComboBox comboBox, List dataList,
            String keyView, String keyCode, String selCode) {
        setComboboxList(comboBox, dataList, keyView, keyCode, selCode, null);
    }

    /**
     * <P>
     * [概 要] イベント区分から検索条件をBOに設定します。
     * </P>
     * <P>
     * [詳 細] 特にありません。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @param req
     *            リクエストBO
     */
    private void setEventSrchCondition(EventHistorySrchReqBO req) {

        // 遷移元画面ID
        int fromType = cp.getGamenFlg();

        // 警報検索フラグ
        if (checkBox1.isEnabled()) {
            req.setAlarmSrchFlg(checkBox1.isSelected());
        } else {
            req.setAlarmSrchFlg(false);
        }

        // 対応検索フラグ
        if (checkBox10.isEnabled()) {
            req.setTaiouSrchFlg(checkBox10.isSelected());
        } else {
            req.setTaiouSrchFlg(false);
        }

        // 連絡･情報配信検索フラグ
        if (checkBox11.isEnabled()) {
            req.setContactSrchFlg(checkBox11.isSelected());
        } else {
            req.setContactSrchFlg(false);
        }

        // 遠隔制御検索フラグ
        if (checkBox12.isEnabled()) {
            req.setRemoteSrchFlg(checkBox12.isSelected());
        } else {
            req.setRemoteSrchFlg(false);
        }

        // 操作検索フラグ
        if (checkBox13.isEnabled()) {
            req.setEventSrchFlg(checkBox13.isSelected());
        } else {
            req.setEventSrchFlg(false);
        }

        // システム警報試験検索フラグ
        //IV-V1-2-1 削除開始
        //if (checkBox14.isEnabled()) {
        //    req.setSysAlarmSrchFlg(checkBox14.isSelected());
        //} else {
        //    req.setSysAlarmSrchFlg(false);
        //}
        //IV-V1-2-1 削除終了

        // 遠隔制御検索タイプ
        if (baseComboBox17.isEnabled() && baseComboBox17.getSelectedIndex() > 0) {
            req.setRemoteSrchType(baseComboBox17.getSelectedCode());
        } else {
            req.setRemoteSrchType(null);
        }

        // 操作検索タイプ
        if (baseComboBox18.isEnabled() && baseComboBox18.getSelectedIndex() > 0) {
            req.setEventSrchType(baseComboBox18.getSelectedCode());
        } else {
            req.setEventSrchType(null);
        }

        // 警報履歴検索条件
        if (checkBox1.isEnabled() && checkBox1.isSelected()) {
            // 警報の中区分存在するか
            boolean isMKbnExist = false;
            // 故障
            if (checkBox2.isEnabled() && checkBox2.isSelected()) {
                req.setTroubleSrchFlg(true);
                isMKbnExist = true;
            } else {
                req.setTroubleSrchFlg(false);
            }

            // 故障小区分の選択状況
            // v2_2-33 変更開始
            //if (baseComboBox10.isEnabled()
                    //&& baseComboBox10.getSelectedIndex() > 0) {
                //req.setTroubleSrchType(baseComboBox10.getSelectedCode());
            //} else {
                //req.setTroubleSrchType(null);
            //}

            if (checkBox2.isEnabled() && !checkBox2.isSelected()) {
                req.setTroubleSrchType(Integer.toString(SRCH_TYPE_SHOKI));
            } else {
                req.setTroubleSrchType(Integer.toString(troubleSrchType));
            }
            // v2_2-33 変更終了

            // 停電
            if (checkBox3.isEnabled() && checkBox3.isSelected()) {
                req.setTeiDenSrchFlg(true);
                isMKbnExist = true;
            } else {
                req.setTeiDenSrchFlg(false);
            }

            // 停電、故障のB系含む
            if (checkBox4.isEnabled() && checkBox4.isSelected()) {
                req.setTeiDenBSrchFlg(true);
            } else {
                req.setTeiDenBSrchFlg(false);
            }
            // しきい値
            if (checkBox5.isEnabled() && checkBox5.isSelected()) {
                req.setSikiSrchFlg(true);
                isMKbnExist = true;
            } else {
                req.setSikiSrchFlg(false);
            }

            // しきい値小区分の選択状況
            // v2_2-33 変更開始
            //if (baseComboBox11.isEnabled()
                    //&& baseComboBox11.getSelectedIndex() > 0) {
                //req.setSikiSrchType(baseComboBox11.getSelectedCode());
            //} else {
                //req.setSikiSrchType(null);
            //}

            if (checkBox5.isEnabled() && !checkBox5.isSelected()) {
                req.setSikiSrchType(Integer.toString(SRCH_TYPE_SHOKI));
            } else {
                req.setSikiSrchType(Integer.toString(sikiSrchType));
            }
            // v2_2-33 変更終了

            // 通信異常
            if (checkBox6.isEnabled() && checkBox6.isSelected()) {
                req.setCommErrSrchFlg(true);
                isMKbnExist = true;
            } else {
                req.setCommErrSrchFlg(false);
            }
            // 通信異常小区分の選択状況
            if (baseComboBox12.isEnabled()
                    && baseComboBox12.getSelectedIndex() > 0) {
                req.setCommErrSrchType(baseComboBox12.getSelectedCode());
            } else {
                req.setCommErrSrchType(null);
            }

            // 業務規制
            if (checkBox7.isEnabled() && checkBox7.isSelected()) {
                req.setCommErrBSrchFlg(true);
            } else {
                req.setCommErrBSrchFlg(false);
            }

            // 診断情報検索フラグ
            if (checkBox8.isEnabled() && checkBox8.isSelected()) {
                req.setSindanSrchFlg(true);
                isMKbnExist = true;
            } else {
                req.setSindanSrchFlg(false);
            }

            // 試験情報検索フラグ
            if (checkBox9.isEnabled() && checkBox9.isSelected()) {
                req.setTestSrchFlg(true);
                isMKbnExist = true;
            } else {
                req.setTestSrchFlg(false);
            }
            // 中区分が一つでも存在していない場合
            // 各中区分検索フラグを再設定します。
            if (!isMKbnExist) {
                // 故障
                req.setTroubleSrchFlg(true);
                // 停電
                req.setTeiDenSrchFlg(true);
                // 停電、故障のB系含む
                req.setTeiDenBSrchFlg(true);
                // しきい値
                req.setSikiSrchFlg(true);
                // 通信異常
                req.setCommErrSrchFlg(true);
                // 業務規制
                req.setCommErrBSrchFlg(true);
                // 遷移元画面によって、検索条件の設定が違います。
                if (fromType == EventHistorySrchCP.FROM_SUPPORT_HISTORY) {
                    // 試験情報が参照可能
                    req.setTestSrchFlg(true);
                    // 診断情報が参照不可
                    req.setSindanSrchFlg(false);
                } else if (fromType == EventHistorySrchCP.FROM_SUPPORT_INFO) {
                    // 試験情報が参照不可
                    req.setTestSrchFlg(false);
                    // 診断情報が参照不可
                    req.setSindanSrchFlg(false);
                } else {
                    // 試験情報が参照可能
                    req.setTestSrchFlg(true);
                    // 診断情報が参照可能
                    req.setSindanSrchFlg(true);
                }

                // v2_2-33 追加開始
                if (Integer.parseInt(baseComboBox16.getSelectedCode()) == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
                    // 出力条件が発生・復旧ペアの場合 診断情報と試験情報を参照不可に設定
                    req.setTestSrchFlg(false);
                    req.setSindanSrchFlg(false);
                }
                // v2_2-33 追加終了
            }
        }

        // 対応の検索タイプ
        if (checkBox10.isEnabled() && checkBox10.isSelected()) {
            // 中区分のタイプ
            if (baseComboBox13.isEnabled()
                    && baseComboBox13.getSelectedIndex() > 0) {
                req.setTaiouMSrchType(baseComboBox13.getSelectedCode());
                // 小区分のタイプ
                if (baseComboBox14.isEnabled()
                        && baseComboBox14.getSelectedIndex() > 0) {
                    req.setTaiouSSrchType(baseComboBox14.getSelectedCode());
                } else {
                    req.setTaiouSSrchType(null);
                }
            } else {
                // 対応履歴から遷移してきた場合
                if (fromType == EventHistorySrchCP.FROM_SUPPORT_HISTORY) {
                    // 対応履歴のみ設定
                    req
                            .setTaiouMSrchType(EventHistorySrchTeisuuBO.SUPPORT_HIST);
                } else {
                    req.setTaiouMSrchType(null);
                }
            }
        }

        // 連絡・情報配信の検索タイプ
        if (checkBox11.isEnabled() && checkBox11.isSelected()) {
            // 小区分の選択状況
            if (baseComboBox15.isEnabled()
                    && baseComboBox15.getSelectedIndex() > 0) {
                req.setContactSrchType(baseComboBox15.getSelectedCode());
            } else {
                req.setContactSrchType(null);
            }
        }
        // 遠隔制御の検索タイプ
        if (checkBox12.isEnabled() && checkBox12.isSelected()) {
            // 中区分の選択状況
            if (baseComboBox17.isEnabled()
                    && baseComboBox17.getSelectedIndex() > 0) {
                req.setRemoteSrchType(baseComboBox17.getSelectedCode());
            } else {
                req.setRemoteSrchType(null);
            }
        }
        // 操作の検索タイプ
        if (checkBox13.isEnabled() && checkBox13.isSelected()) {
            // 中区分の選択状況
            if (baseComboBox18.isEnabled()
                    && baseComboBox18.getSelectedIndex() > 0) {
                req.setEventSrchType(baseComboBox18.getSelectedCode());
            } else {
                // 対応履歴から遷移してきた場合
                if (fromType == EventHistorySrchCP.FROM_SUPPORT_HISTORY) {
                    // 警報確認のみ設定
                    req
                            .setEventSrchType(EventHistorySrchTeisuuBO.ALARM_CONFIRM_M);
                } else {
                    req.setEventSrchType(null);
                }
            }
        }
    }

    /**
     * <P>
     * [概 要] 取得した詳細データを次の画面へ渡します。
     * </P>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @param srhResData
     *            東西OPCから取得したデータ
     */
    public void showEventHistoryDisp(EventHistorySrchResBO[] srhResData) {

        writeInformationLog("LZ00106",
                new String[] { "EventHistorySrchCL：画面描画" });

        // ワークリスト
        List wkList = null;
        EventHistoryDispCP newCp = null;
        EventHistorySrchReqBO reqPrmBO = null;

        boolean blnEWOpc = false;
        boolean blnAllOpc = false;

        // 検索範囲判断フラグ
        if (srhResData.length == 1) {
            blnEWOpc = true;
        } else if (srhResData.length == 2) {
            blnEWOpc = true;
            // 東西全国検索
            blnAllOpc = true;
        }

        // リクエストが存在するものから取得する
        if (reqBO[0] != null) {
            reqPrmBO = reqBO[0];
        } else if (reqBO[1] != null) {
            reqPrmBO = reqBO[1];
        }

        // 画面間パラメータ
        newCp = new EventHistoryDispCP();
        // 対応基本IDの設定
        newCp.setTaiouId(cp.getTaiouId());
        // 遷移元画面フラグ
        newCp.setGamenFlg(cp.getGamenFlg());

        setSearchConditionCp(newCp, reqPrmBO);
        newCp.setEventSrchBO(reqPrmBO);

        // 遷移元画面から引継いだ東西OPC識別CD
        if (gamenFlg == EventHistorySrchCP.FROM_SUPPORT_HISTORY
                || gamenFlg == EventHistorySrchCP.FROM_SUPPORT_INFO) {
            newCp.setWeOpcFlg(cp.getWeOpcFlg());
        }

        // 警報履歴情報リスト
        wkList = new ArrayList();
        if (blnEWOpc && srhResData[0] != null
                && srhResData[0].getAlamHistoryList() != null) {
            wkList.addAll(srhResData[0].getAlamHistoryList());
        }
        if (blnAllOpc && srhResData[1] != null
                && srhResData[1].getAlamHistoryList() != null) {
            wkList.addAll(srhResData[1].getAlamHistoryList());
        }
        newCp.setEventAlarmHistoryGetList(wkList);

        // 警報マスク履歴情報リスト
        wkList = new ArrayList();
        if (blnEWOpc && srhResData[0] != null
                && srhResData[0].getAlarmMaskGetList() != null) {
            wkList.addAll(srhResData[0].getAlarmMaskGetList());
        }
        if (blnAllOpc && srhResData[1] != null
                && srhResData[1].getAlarmMaskGetList() != null) {
            wkList.addAll(srhResData[1].getAlarmMaskGetList());
        }
        newCp.setEventAlarmMaskHistoryGetList(wkList);

        // 診断情報リスト
        wkList = new ArrayList();
        if (blnEWOpc && srhResData[0] != null
                && srhResData[0].getSindanInfoList() != null) {
            wkList.addAll(srhResData[0].getSindanInfoList());
        }
        if (blnAllOpc && srhResData[1] != null
                && srhResData[1].getSindanInfoList() != null) {
            wkList.addAll(srhResData[1].getSindanInfoList());
        }
        newCp.setSindanInfoGetList(wkList);

        // イベント区分の選択状態によって、遷移先画面がちがいます。
        if (reqPrmBO.getAlarmSrchFlg() && !reqPrmBO.getTaiouSrchFlg()
                && !reqPrmBO.getContactSrchFlg()
                && !reqPrmBO.getRemoteSrchFlg() && !reqPrmBO.getEventSrchFlg()
                && !reqPrmBO.getSysAlarmSrchFlg()) {
            // イベント履歴情報表示画面（警報のみ）
            this.setEnabled(false);
            // 出力条件をセットします。
            // v2_2-33 変更開始
            //newCp.setOutputCondition(Integer.parseInt(baseComboBox16
            //        .getSelectedCode()));
            if (checkBox8.isSelected() || checkBox9.isSelected()) {
                newCp.setOutputCondition(EventHistoryDispCP.OUTPUT_HAHUDT_TIME_SERIES);
            } else {
                newCp.setOutputCondition(Integer.parseInt(baseComboBox16.getSelectedCode()));
            }
            // v2_2-33 変更終了

            // 実行時
            if (syoriKbn == EventHistorySrchReqBO.SYORI_JIKKO) {
                // CWK2-0067SI4 修正行
                // 一覧画面遷移フラグを設定する
                setTransListFlg(true);

                // v2_2-33 変更開始
                // イベント履歴情報表示画面（警報のみ）を起動します。
                //newAlForm.toFront();
                //newAlForm.setVisible(true);
                //newAlForm.receiveParameter(this, newCp);
                //newAlForm = new EventHistoryDispAlarmCL();
                if (newCp.getOutputCondition() == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
                    newPrForm = new EventHistoryDispPairCL();
                    // イベント履歴情報表示画面（発生・復旧ペア）を起動します。
                    newPrForm.toFront();
                    newPrForm.setVisible(true);
                    newPrForm.receiveParameter(this, newCp);
                } else {
                    newAlForm = new EventHistoryDispAlarmCL();
                    // イベント履歴情報表示画面（警報のみ）を起動します。
                    newAlForm.toFront();
                    newAlForm.setVisible(true);
                    newAlForm.receiveParameter(this, newCp);
                }
                // ファイル出力時
            } else if (syoriKbn == EventHistorySrchReqBO.SYORI_FILE) {
                // CSV出力（警報のみ）を行います。
                outputCsvHandler(newCp, FUNCTION_NAME, CSV_SYORI_ALARM);
                wkList = null;
                newCp = null;
                // 印刷時
            } else if (syoriKbn == EventHistorySrchReqBO.SYORI_PRINT) {
                // 帳票出力を行います。
                outputPrintHandler(newCp, FUNCTION_NAME);
                wkList = null;
                newCp = null;
            }
        } else {
            // 対応履歴情報リスト
            wkList = new ArrayList();
            if (blnEWOpc && srhResData[0] != null
                    && srhResData[0].getSupportHistoryList() != null) {
                wkList.addAll(srhResData[0].getSupportHistoryList());
            }
            if (blnAllOpc && srhResData[1] != null
                    && srhResData[1].getSupportHistoryList() != null) {
                wkList.addAll(srhResData[1].getSupportHistoryList());
            }
            newCp.setEventSupportHistoryGetList(wkList);

            // 対応基本情報リスト
            wkList = new ArrayList();
            if (blnEWOpc && srhResData[0] != null
                    && srhResData[0].getSupportBasicList() != null) {
                wkList.addAll(srhResData[0].getSupportBasicList());
            }
            if (blnAllOpc && srhResData[1] != null
                    && srhResData[1].getSupportBasicList() != null) {
                wkList.addAll(srhResData[1].getSupportBasicList());
            }
            newCp.setEventSupportBasicGetList(wkList);

            // 操作履歴情報リスト
            wkList = new ArrayList();
            if (blnEWOpc && srhResData[0] != null
                    && srhResData[0].getEventHistoryList() != null) {
                wkList.addAll(srhResData[0].getEventHistoryList());
            }
            if (blnAllOpc && srhResData[1] != null
                    && srhResData[1].getEventHistoryList() != null) {
                wkList.addAll(srhResData[1].getEventHistoryList());
            }
            newCp.setEventHistoryGetList(wkList);

            // 警報確認情報リスト
            wkList = new ArrayList();
            if (blnEWOpc && srhResData[0] != null
                    && srhResData[0].getEventHistoryAlarmGetList() != null) {
                wkList.addAll(srhResData[0].getEventHistoryAlarmGetList());
            }
            if (blnAllOpc && srhResData[1] != null
                    && srhResData[1].getEventHistoryAlarmGetList() != null) {
                wkList.addAll(srhResData[1].getEventHistoryAlarmGetList());
            }
            newCp.setEventHistoryAlarmGetList(wkList);

            // 一般遠隔制御情報リスト
            wkList = new ArrayList();
            if (blnEWOpc && srhResData[0] != null
                    && srhResData[0].getGeneralRemoteOperaList() != null) {
                wkList.addAll(srhResData[0].getGeneralRemoteOperaList());
            }
            if (blnAllOpc && srhResData[1] != null
                    && srhResData[1].getGeneralRemoteOperaList() != null) {
                wkList.addAll(srhResData[1].getGeneralRemoteOperaList());
            }
            newCp.setEventGeneralRemoteOperaGetList(wkList);

            // MACS制御情報リスト
            wkList = new ArrayList();
            if (blnEWOpc && srhResData[0] != null
                    && srhResData[0].getMACSEqipOperaList() != null) {
                wkList.addAll(srhResData[0].getMACSEqipOperaList());
            }
            if (blnAllOpc && srhResData[1] != null
                    && srhResData[1].getMACSEqipOperaList() != null) {
                wkList.addAll(srhResData[1].getMACSEqipOperaList());
            }
            newCp.setEventMACSEqipOperaGetList(wkList);

            // 連絡・情報配信情報リスト
            wkList = new ArrayList();
            if (blnEWOpc && srhResData[0] != null
                    && srhResData[0].getContactInfoPublishList() != null) {
                wkList.addAll(srhResData[0].getContactInfoPublishList());
            }
            if (blnAllOpc && srhResData[1] != null
                    && srhResData[1].getContactInfoPublishList() != null) {
                wkList.addAll(srhResData[1].getContactInfoPublishList());
            }
            newCp.setEventContactInfoPublishGetList(wkList);

            // アラーム通知情報リスト
            wkList = new ArrayList();
            if (blnEWOpc && srhResData[0] != null
                    && srhResData[0].getAlarmeNotificationGetList() != null) {
                wkList.addAll(srhResData[0].getAlarmeNotificationGetList());
            }
            if (blnAllOpc && srhResData[1] != null
                    && srhResData[1].getAlarmeNotificationGetList() != null) {
                wkList.addAll(srhResData[1].getAlarmeNotificationGetList());
            }
            newCp.setAlarmeNotificationGetList(wkList);

            // システム警報試験情報リスト
            wkList = new ArrayList();
            if (blnEWOpc && srhResData[0] != null
                    && srhResData[0].getSystemAlarmTestList() != null) {
                wkList.addAll(srhResData[0].getSystemAlarmTestList());
            }
            if (blnAllOpc && srhResData[1] != null
                    && srhResData[1].getSystemAlarmTestList() != null) {
                wkList.addAll(srhResData[1].getSystemAlarmTestList());
            }
            newCp.setEventSystemAlarmTestGetList(wkList);

            // 実行時
            if (syoriKbn == EventHistorySrchReqBO.SYORI_JIKKO) {

                // CWK2-0067SI4 修正行
                // 一覧画面遷移フラグを設定する
                setTransListFlg(true);
                // イベント履歴情報表示画面（複合）
                newMlForm = new EventHistoryDispMultiCL();
                // イベント履歴情報表示画面（複合）を起動します。
                newMlForm.toFront();
                newMlForm.setVisible(true);
                newMlForm.receiveParameter(this, newCp);

                // ファイル出力時
            } else if (syoriKbn == EventHistorySrchReqBO.SYORI_FILE) {
                // CSV出力（複合）を行います。
                outputCsvHandler(newCp, FUNCTION_NAME, CSV_SYORI_MULTI);
                wkList = null;
                newCp = null;
            }
        }
    }

    /**
     * <P>
     * [概 要] StringをInteger.parseIntして返します。
     * </P>
     * <P>
     * [詳 細] parseIntに失敗した場合はNullValueConstants.INT_NULLを返します。
     * </P>
     * <P>
     * [備 考] 特にありません。
     * </P>
     * 
     * @param string
     *            int変換したいString
     * @return n int値
     */
    private int parseInt(String string) {
        int n = NullValueConstants.INT_NULL;
        n = Integer.parseInt(string);
        return n;
    }

    /*-------------------------------------------------------------------*/
    /* フィルタポップアップメニューの為の実装 */
    /*-------------------------------------------------------------------*/
    /**
     * <p>
     * [概 要] イベント履歴検索設定メニューアイテムクリエイターを返します。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @return イベント履歴検索設定メニューアイテム
     */
    public static IFilterMenuItemCreation createFilterPopupMenuItemCreator() {

        EventHistorySrchFilterPopupMenuItemCreator menuItemCreator = menuItemCreator = new EventHistorySrchFilterPopupMenuItemCreator();

        // イベント履歴検索設定メニューアイテムクリエイタークラスを返します。
        return menuItemCreator;
    }

    /**
     * <p>
     * [概 要] エラーダイアログを表示します。
     * </p>
     * <p>
     * [詳 細] Exceptionを受け取りエラーログを表示します。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @param e
     *            Exception（エラー）
     * @param errcd
     *            エラーコード
     */
    private void setErrorMsgDlg(Exception e, String errcd) {
        // ログ出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(this.getTitle());
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(errcd);
        logHelper.setException(e);
        logHelper.writeLog();

        // ダイアログを生成
        dialog = BaseDialog.createDialog(this, FUNCTION_NAME, null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, errcd);
        // ダイアログを表示
        dialog.showDialog();

    }

    /**
     * <p>
     * [概 要] 選択されているコンボボックスの名称を設定します。
     * </p>
     * <p>
     * [詳 細] 検索条件で選択されているコンボボックスの名称を設定します。
     * </p>
     * <p>
     * [備 考] 印刷用のクラス。
     * </p>
     * 
     * @return 検索条件のコンボボックスの名称
     */
    private HashMap setSelConbNM() {
        HashMap hmpConb = new HashMap();

        // エリア
        if (baseComboBox1.getSelectedItem() == null
                || String.valueOf(baseComboBox1.getSelectedItem()).equals("")) {
            hmpConb.put(EventHistorySrchResBO.SITEN_NM, STR_NULL);
        } else {
            hmpConb.put(EventHistorySrchResBO.SITEN_NM, baseComboBox1
                    .getSelectedItem());
        }
        // 県域
        if (baseComboBox2.getSelectedItem() == null
                || baseComboBox2.getSelectedItem().equals("")) {
            hmpConb.put(EventHistorySrchResBO.EIGYO_NM, STR_NULL);
        } else {
            hmpConb.put(EventHistorySrchResBO.EIGYO_NM, baseComboBox2
                    .getSelectedItem());
        }
        // サービスセンタ
        if (baseComboBox3.getSelectedItem() == null
                || baseComboBox3.getSelectedItem().equals("")) {
            hmpConb.put(EventHistorySrchResBO.SC_NM, STR_NULL);
        } else {
            hmpConb.put(EventHistorySrchResBO.SC_NM, baseComboBox3
                    .getSelectedItem());
        }
        // ビル
        if (baseComboBox4.getSelectedItem() == null
                || baseComboBox4.getSelectedItem().equals("")) {
            hmpConb.put(EventHistorySrchResBO.BILL_NM, STR_NULL);
        } else {
            hmpConb.put(EventHistorySrchResBO.BILL_NM, baseComboBox4
                    .getSelectedItem());
        }
        // 設置フロア
        if (baseComboBox5.getSelectedItem() == null
                || baseComboBox5.getSelectedItem().equals("")) {
            hmpConb.put(EventHistorySrchResBO.FLOOR_NM, STR_NULL);
        } else {
            hmpConb.put(EventHistorySrchResBO.FLOOR_NM, baseComboBox5
                    .getSelectedItem());
        }
        // 設備・号器
        if (baseComboBox6.getSelectedItem() == null
                || baseComboBox6.getSelectedItem().equals("")) {
            hmpConb.put(EventHistorySrchResBO.SOTI_NAME1, STR_NULL);
        } else {
            hmpConb.put(EventHistorySrchResBO.SOTI_NAME1, baseComboBox6
                    .getSelectedItem());
        }
        // 設備資産管理会社
        if (baseComboBox7.getSelectedItem() == null
                || String.valueOf(baseComboBox7.getSelectedItem()).equals("")) {
            hmpConb.put(EventHistorySrchResBO.SISNKAI_NM, STR_NULL);
        } else {
            hmpConb.put(EventHistorySrchResBO.SISNKAI_NM, baseComboBox7
                    .getSelectedItem());
        }
        // 設備資産管理事務所
        if (baseComboBox8.getSelectedItem() == null
                || baseComboBox8.getSelectedItem().equals("")) {
            hmpConb.put(EventHistorySrchResBO.SISNJGSH_NM, STR_NULL);
        } else {
            hmpConb.put(EventHistorySrchResBO.SISNJGSH_NM, baseComboBox8
                    .getSelectedItem());
        }
        // 設備郡
        if (baseComboBox9.getSelectedItem() == null
                || String.valueOf(baseComboBox9.getSelectedItem()).equals("")) {
            hmpConb.put(EventHistorySrchResBO.SOTIGN_NM, STR_NULL);
        } else {
            hmpConb.put(EventHistorySrchResBO.SOTIGN_NM, baseComboBox9
                    .getSelectedItem());
        }

        // v2_2-33 削除開始
        // 警報（故障）小区分
        //if (baseComboBox10.getSelectedItem() == null
                //|| String.valueOf(baseComboBox10.getSelectedItem()).equals("")) {
            //hmpConb.put(EventHistorySrchResBO.TROUBLESKBN_NM, STR_NULL);
        //} else {
            //hmpConb.put(EventHistorySrchResBO.TROUBLESKBN_NM, baseComboBox10
                    //.getSelectedItem());
        //}
        // 警報（閾値）小区分
        //if (baseComboBox11.getSelectedItem() == null
                //|| String.valueOf(baseComboBox11.getSelectedItem()).equals("")) {
            //hmpConb.put(EventHistorySrchResBO.SIKISKBN_NM, STR_NULL);
        //} else {
            //hmpConb.put(EventHistorySrchResBO.SIKISKBN_NM, baseComboBox11
                    //.getSelectedItem());
        //}
        // v2_2-33 削除終了

        // 警報（通信異常）小区分
        if (baseComboBox12.getSelectedItem() == null
                || String.valueOf(baseComboBox12.getSelectedItem()).equals("")) {
            hmpConb.put(EventHistorySrchResBO.COMMERRSKBN_NM, STR_NULL);
        } else {
            hmpConb.put(EventHistorySrchResBO.COMMERRSKBN_NM, baseComboBox12
                    .getSelectedItem());
        }

        return hmpConb;
    }

    /**
     * <p>
     * [概 要] 選択されているコンボボックスの名称を設定します。
     * </p>
     * <p>
     * [詳 細] 検索条件で選択されているコンボボックスの名称を設定します。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @param reqBONm
     *            検索条件リクエストパラメータ
     */
    private void setSearchConditionConbNM(EventHistorySrchReqBO reqBONm) {

        // エリア
        if (baseComboBox1.getSelectedItem() == null
                || String.valueOf(baseComboBox1.getSelectedItem()).equals("")) {
            reqBONm.setSitenNm(STR_NULL);
        } else {
            reqBONm.setSitenNm(baseComboBox1.getSelectedItem().toString());
        }
        // 県域
        if (baseComboBox2.getSelectedItem() == null
                || baseComboBox2.getSelectedItem().equals("")) {
            reqBONm.setEigyoNm(STR_NULL);
        } else {
            reqBONm.setEigyoNm(baseComboBox2.getSelectedItem().toString());
        }
        // サービスセンタ
        if (baseComboBox3.getSelectedItem() == null
                || baseComboBox3.getSelectedItem().equals("")) {
            reqBONm.setScNm(STR_NULL);
        } else {
            reqBONm.setScNm(baseComboBox3.getSelectedItem().toString());
        }
        // ビル
        if (baseComboBox4.getSelectedItem() == null
                || baseComboBox4.getSelectedItem().equals("")) {
            reqBONm.setBillNm(STR_NULL);
        } else {
            reqBONm.setBillNm(baseComboBox4.getSelectedItem().toString());
        }
        // 設置フロア
        if (baseComboBox5.getSelectedItem() == null
                || baseComboBox5.getSelectedItem().equals("")) {
            reqBONm.setFloorNm(STR_NULL);
        } else {
            reqBONm.setFloorNm(baseComboBox5.getSelectedItem().toString());
        }
        // 設備・号器
        if (baseComboBox6.getSelectedItem() == null
                || baseComboBox6.getSelectedItem().equals("")) {
            reqBONm.setSotiNm(STR_NULL);
        } else {
            reqBONm.setSotiNm(baseComboBox6.getSelectedItem().toString());
        }
        // 設備資産管理会社
        if (baseComboBox7.getSelectedItem() == null
                || String.valueOf(baseComboBox7.getSelectedItem()).equals("")) {
            reqBONm.setSisnkaiNm(STR_NULL);
        } else {
            reqBONm.setSisnkaiNm(baseComboBox7.getSelectedItem().toString());
        }
        // 設備資産管理事務所
        if (baseComboBox8.getSelectedItem() == null
                || baseComboBox8.getSelectedItem().equals("")) {
            reqBONm.setSisnjgshNm(STR_NULL);
        } else {
            reqBONm.setSisnjgshNm(baseComboBox8.getSelectedItem().toString());
        }
        // 設備郡
        if (baseComboBox9.getSelectedItem() == null
                || String.valueOf(baseComboBox9.getSelectedItem()).equals("")) {
            reqBONm.setSotignNm(STR_NULL);
        } else {
            reqBONm.setSotignNm(baseComboBox9.getSelectedItem().toString());
        }

        // v2_2-33 削除開始
        // 警報（故障）小区分
        //if (baseComboBox10.getSelectedItem() == null
                //|| String.valueOf(baseComboBox10.getSelectedItem()).equals("")) {
            //reqBONm.setTroubleSSrchNm(STR_NULL);
        //} else {
            //reqBONm.setTroubleSSrchNm(baseComboBox10.getSelectedItem()
                    //.toString());
        //}
        // 警報（閾値）小区分
        //if (baseComboBox11.getSelectedItem() == null
                //|| String.valueOf(baseComboBox11.getSelectedItem()).equals("")) {
            //reqBONm.setSikiSSrchNm(STR_NULL);
        //} else {
            //reqBONm.setSikiSSrchNm(baseComboBox11.getSelectedItem().toString());
        //}
        // v2_2-33 削除終了

        // 警報（通信異常）小区分
        if (baseComboBox12.getSelectedItem() == null
                || String.valueOf(baseComboBox12.getSelectedItem()).equals("")) {
            reqBONm.setCommErrSSrchNm(STR_NULL);
        } else {
            reqBONm.setCommErrSSrchNm(baseComboBox12.getSelectedItem()
                    .toString());
        }
        // 対応中区分
        if (baseComboBox13.getSelectedItem() == null
                || String.valueOf(baseComboBox13.getSelectedItem()).equals("")) {
            reqBONm.setTaiouMSrchNm(STR_NULL);
        } else {
            reqBONm
                    .setTaiouMSrchNm(baseComboBox13.getSelectedItem()
                            .toString());
        }
        // 対応小区分
        if (baseComboBox14.getSelectedItem() == null
                || String.valueOf(baseComboBox14.getSelectedItem()).equals("")) {
            reqBONm.setTaiouSSrchNm(STR_NULL);
        } else {
            reqBONm
                    .setTaiouSSrchNm(baseComboBox14.getSelectedItem()
                            .toString());
        }
        // 連絡小区分
        if (baseComboBox15.getSelectedItem() == null
                || String.valueOf(baseComboBox15.getSelectedItem()).equals("")) {
            reqBONm.setContactSSrchNm(STR_NULL);
        } else {
            reqBONm.setContactSSrchNm(baseComboBox15.getSelectedItem()
                    .toString());
        }
        // 遠隔制御中区分
        if (baseComboBox17.getSelectedItem() == null
                || String.valueOf(baseComboBox17.getSelectedItem()).equals("")) {
            reqBONm.setRemoteMSrchNm(STR_NULL);
        } else {
            reqBONm.setRemoteMSrchNm(baseComboBox17.getSelectedItem()
                    .toString());
        }
        // 操作履歴中区分
        if (baseComboBox18.getSelectedItem() == null
                || String.valueOf(baseComboBox18.getSelectedItem()).equals("")) {
            reqBONm.setEventMSrchNm(STR_NULL);
        } else {
            reqBONm
                    .setEventMSrchNm(baseComboBox18.getSelectedItem()
                            .toString());
        }
    }

    /**
     * <p>
     * [概 要] リクエストパラメータから画面間パラメータに検索条件を設定します。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @param newCp
     *            イベント履歴表示画面間パラメータ
     * @param reqBONm
     *            検索条件リクエストパラメータ
     */
    private void setSearchConditionCp(EventHistoryDispCP newCp,
            EventHistorySrchReqBO reqBONm) {

        // エリア
        if (reqBONm.getSitenNm() == null || reqBONm.getSitenNm().equals("")) {
            newCp.setSitenNm(STR_NULL);
        } else {
            newCp.setSitenNm(reqBONm.getSitenNm());
        }
        // 県域
        if (reqBONm.getEigyoNm() == null || reqBONm.getEigyoNm().equals("")) {
            newCp.setEigyoNm(STR_NULL);
        } else {
            newCp.setEigyoNm(reqBONm.getEigyoNm());
        }
        // サービスセンタ
        if (reqBONm.getScNm() == null || reqBONm.getScNm().equals("")) {
            newCp.setScNm(STR_NULL);
        } else {
            newCp.setScNm(reqBONm.getScNm());
        }
        // ビル
        if (reqBONm.getBillNm() == null || reqBONm.getBillNm().equals("")) {
            newCp.setBillNm(STR_NULL);
        } else {
            newCp.setBillNm(reqBONm.getBillNm());
        }
        // 設置フロア
        if (reqBONm.getFloorNm() == null || reqBONm.getFloorNm().equals("")) {
            newCp.setFloorNm(STR_NULL);
        } else {
            newCp.setFloorNm(reqBONm.getFloorNm());
        }
        // 設備・号器
        if (reqBONm.getSotiNm() == null || reqBONm.getSotiNm().equals("")) {
            newCp.setSotiNm(STR_NULL);
        } else {
            newCp.setSotiNm(reqBONm.getSotiNm());
        }
        // 設備資産管理会社
        if (reqBONm.getSisnkaiNm() == null || reqBONm.getSisnkaiNm().equals("")) {
            newCp.setSisnkaiNm(STR_NULL);
        } else {
            newCp.setSisnkaiNm(reqBONm.getSisnkaiNm());
        }
        // 設備資産管理事務所
        if (reqBONm.getSisnjgshNm() == null
                || reqBONm.getSisnjgshNm().equals("")) {
            newCp.setSisnjgshNm(STR_NULL);
        } else {
            newCp.setSisnjgshNm(reqBONm.getSisnjgshNm());
        }
        // 設備郡
        if (reqBONm.getSotignNm() == null || reqBONm.getSotignNm().equals("")) {
            newCp.setSotignNm(STR_NULL);
        } else {
            newCp.setSotignNm(reqBONm.getSotignNm());
        }

        // 警報（故障）小区分
        if (reqBONm.getTroubleSSrchNm() == null
                || reqBONm.getTroubleSSrchNm().equals("")) {
            newCp.setTroubleSSrchNm(STR_NULL);
        } else {
            newCp.setTroubleSSrchNm(reqBONm.getTroubleSSrchNm());
        }
        // 警報（閾値）小区分
        if (reqBONm.getSikiSSrchNm() == null
                || reqBONm.getSikiSSrchNm().equals("")) {
            newCp.setSikiSSrchNm(STR_NULL);
        } else {
            newCp.setSikiSSrchNm(reqBONm.getSikiSSrchNm());
        }
        // 警報（通信異常）小区分
        if (reqBONm.getCommErrSSrchNm() == null
                || reqBONm.getCommErrSSrchNm().equals("")) {
            newCp.setCommErrSSrchNm(STR_NULL);
        } else {
            newCp.setCommErrSSrchNm(reqBONm.getCommErrSSrchNm());
        }
        // 対応中区分
        if (reqBONm.getTaiouMSrchNm() == null
                || reqBONm.getTaiouMSrchNm().equals("")) {
            newCp.setTaiouMSrchNm(STR_NULL);
        } else {
            newCp.setTaiouMSrchNm(reqBONm.getTaiouMSrchNm());
        }
        // 対応小区分
        if (reqBONm.getTaiouSSrchNm() == null
                || reqBONm.getTaiouSSrchNm().equals("")) {
            newCp.setTaiouSSrchNm(STR_NULL);
        } else {
            newCp.setTaiouSSrchNm(reqBONm.getTaiouSSrchNm());
        }
        // 連絡小区分
        if (reqBONm.getContactSSrchNm() == null
                || reqBONm.getContactSSrchNm().equals("")) {
            newCp.setContactSSrchNm(STR_NULL);
        } else {
            newCp.setContactSSrchNm(reqBONm.getContactSSrchNm());
        }
        // 遠隔制御中区分
        if (reqBONm.getRemoteMSrchNm() == null
                || reqBONm.getRemoteMSrchNm().equals("")) {
            newCp.setRemoteMSrchNm(STR_NULL);
        } else {
            newCp.setRemoteMSrchNm(reqBONm.getRemoteMSrchNm());
        }
        // 操作履歴中区分
        if (reqBONm.getEventMSrchNm() == null
                || reqBONm.getEventMSrchNm().equals("")) {
            newCp.setEventMSrchNm(STR_NULL);
        } else {
            newCp.setEventMSrchNm(reqBONm.getEventMSrchNm());
        }

        // 警報履歴検索フラグ
        newCp.setAlarmSrchFlg(reqBONm.getAlarmSrchFlg());
        // 診断情報検索フラグ
        newCp.setSindanSrchFlg(reqBONm.getSindanSrchFlg());
        // 試験情報検索フラグ
        newCp.setTestSrchFlg(reqBONm.getTestSrchFlg());
        // 対応検索フラグ
        newCp.setTaiouSrchFlg(reqBONm.getTaiouSrchFlg());
        // 連絡･情報配信検索フラグ
        newCp.setContactSrchFlg(reqBONm.getContactSrchFlg());
        // 遠隔制御検索フラグ
        newCp.setRemoteSrchFlg(reqBONm.getRemoteSrchFlg());
        // 操作履歴検索フラグ
        newCp.setEventSrchFlg(reqBONm.getEventSrchFlg());
        // システム警報試験検索フラグ
        newCp.setSysAlarmSrchFlg(reqBONm.getSysAlarmSrchFlg());
        // 故障検索フラグ
        newCp.setTroubleSrchFlg(reqBONm.getTroubleSrchFlg());
        // 停電検索フラグ
        newCp.setTeiDenSrchFlg(reqBONm.getTeiDenSrchFlg());
        // 故障、停電のB系検索フラグ
        newCp.setTeiDenBSrchFlg(reqBONm.getTeiDenBSrchFlg());
        // 閾値検索フラグ
        newCp.setSikiSrchFlg(reqBONm.getSikiSrchFlg());
        // 通信異常検索フラグ
        newCp.setCommErrSrchFlg(reqBONm.getCommErrSrchFlg());
        // 通信異常のB系検索フラグ
        newCp.setCommErrBSrchFlg(reqBONm.getCommErrBSrchFlg());
        // 連絡･情報配信検索タイプ
        newCp.setContactSrchType(reqBONm.getContactSrchType());
        // 遠隔制御検索タイプ
        newCp.setRemoteSrchType(reqBONm.getRemoteSrchType());
        // 操作履歴検索タイプ
        newCp.setEventSrchType(reqBONm.getEventSrchType());
        // 対応検索タイプ（中区分）
        newCp.setTaiouMSrchType(reqBONm.getTaiouMSrchType());
        // 対応検索タイプ（小区分）
        newCp.setTaiouSSrchType(reqBONm.getTaiouSSrchType());
        // 閾値検索タイプ
        newCp.setSikiSrchType(reqBONm.getSikiSrchType());
        // 通信異常検索タイプ
        newCp.setCommErrSrchType(reqBONm.getCommErrSrchType());
        // 故障検索タイプ
        newCp.setTroubleSrchType(reqBONm.getTroubleSrchType());
        // 開始日付
        newCp.setStartDt(reqBONm.getStartDt());
        // 終了日付
        newCp.setOverDt(reqBONm.getOverDt());
    }

    /**
     * <p>
     * [概 要] 処理完了時のダイアログを返します。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @return ダイアログ
     */
    public BaseDialog resultDialog() {
        if (dialogShowFlag) {
            return theDialog;
        }
        dialogShowFlag = false;
        return null;
    }

    /**
     * <p>
     * [概 要] 検索件数オーバー時のダイアログを返します。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @return ダイアログ
     */
    public EventHistorySrchDialog resultEventDialog() {
        // 故障管理ID:0001405 削除開始
        //if (overdialogShowFlag) {
        //    return overDialog;
        //}
        //overdialogShowFlag = false;
        // 故障管理ID:0001405 削除終了
        return null;
    }

    /**
     * <p>
     * [概 要] 処理ボタンを押下したときに処理します。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @param kbn
     *            押下したボタンを表す処理区分
     * @param srhReqBO
     *            サーバーに渡すリクエストパラメータ
     */
    public void execBtnInit(int kbn, EventHistorySrchReqBO[] srhReqBO) {

        // 制御変数を初期化します。
        endFlg = false; // 画面クローズフラグ
        iAllCount = 0; // 件数フラグ
        opcErrorFlag = false; // 東西サーバー接続エラーフラグ
        // エラーメッセージ表示用変数
        dialogMessage = new String[2];
        dialogMessageId = new String[2];
        // エラーダイアログ
        theDialog = null; // 通常エラーダイアログ
        // 故障管理ID:0001405 削除行
        //overDialog = null; // 閾値超過ダイアログ
        dialogShowFlag = false;
        // 故障管理ID:0001405 削除行
        //overdialogShowFlag = false;
        // CWK2-019SP 追加行
        dispLimitFlag = false;
        opcErrorFlag = false;

        // CWK2-0067SI4 修正行
        // 一覧画面遷移フラグを初期化します。
        setTransListFlg(false);

        for (int i = 0; i < srhReqBO.length; i++) {
            // 処理区分を設定する
            srhReqBO[i].setSyoriKbn(kbn);
            // 端末共通情報の設定
            setCilentInfo(srhReqBO[i]);
        }
    }

    /**
     * <p>
     * [概 要] 端末共通情報を設定します。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @param srhReqBO
     *            サーバーに渡すリクエストパラメータ
     */
    public void setCilentInfo(EventHistorySrchReqBO srhReqBO) {

        // 端末情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
        // 端末区分を設定します。
        srhReqBO.setTermId(clientInfo.getTermId());
        // ユーザ区分を設定します。
        srhReqBO.setUserKbnCd(clientInfo.getUserKbnCd());
        // 全国端末区分
        srhReqBO.setAllAreasClient(clientInfo.isAllAreasClient());
        // ブロック支店存在フラグ
        if (clientInfo.getSitenCd() != null
                && clientInfo.getSitenCd().length > 0) {
            srhReqBO.setSitenFlg(EventHistorySrchReqBO.SITEN_FLG_EXIST);
        } else {
            srhReqBO.setSitenFlg(EventHistorySrchReqBO.SITEN_FLG_NO);
        }
        // 激甚フラグを設定します。
        srhReqBO.setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());
    }

    /**
     * <p>
     * [概 要] 親画面を返します。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @return AbstractFrame
     */
    public AbstractFrame getParentFrame() {

        if (parentFrame instanceof SupportInfoCL) {
            return parentFrame;
        } else {
            return null;
        }
    }

    /**
     * <p>
     * [概 要] 情報ログを出力します。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @param messageId
     *            メッセージ ID
     * @param messageValues
     *            メッセージのプレースホルダに設定する文字列
     */
    private void writeInformationLog(String messageId, String[] messageValues) {

        InformationLogHelper logHelper = new InformationLogHelper();

        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);

        logHelper.writeLog();

    }

    /**
     * <p>
     * [概 要] 遷移元画面のOPC区分を取得します。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @param prmBo
     *            サーバーリクエストBO
     */
    private void setParamOpcKbn(EventHistorySrchReqBO prmBo) {
        if (MHH.isDebug()) {
            MHH.debug("前画からの引継ぎ東西OPC区分 ＝ [" + cp.getWeOpcFlg() + "]");
        }

        // 引継ぎパラメータの東西Opc区分がNull場合
        if (cp.getWeOpcFlg() == OpsSbtCdConstants.EAST
                || cp.getWeOpcFlg() == OpsSbtCdConstants.WEST) {
            // 前画面から引継いだ東西ＯＰＣ識別ＣＤをセット
            prmBo.setOpcSbtCd(cp.getWeOpcFlg());
        } else {
            // 東西ＯＰＣ識別ＣＤをセット
            prmBo.setOpcSbtCd(opcKbn);
        }
    }

    // CWK2-0067SI4 修正開始
    /**
     * <p>
     * [概 要] 一覧画面遷移フラグを取得します。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @return 一覧画面へ遷移 true 一覧画面へ遷移してない false
     */
    public boolean getTransListFlg() {
        return transListFlg;
    }

    /**
     * <p>
     * [概 要] 一覧画面遷移フラグを設定します。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @param newTransListFlg
     *            一覧画面遷移フラグ
     */
    public void setTransListFlg(boolean newTransListFlg) {
        transListFlg = newTransListFlg;
    }

    // CWK2-0067SI4 修正終了

    // CWK2-0109SP 追加開始
    /**
     * <p>
     * [概 要] ボタン押下処理区分を取得します。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] CWK2-0109SP 対応により追加。
     * </p>
     * 
     * @return ボタン押下処理 0：デフォルト 1：実行 2：印刷、ファイル出力
     */
    public int getSyoriButtonKbn() {
        return syoriButtonKbn;
    }

    /**
     * <p>
     * [概 要] ボタン押下処理区分を設定します。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] CWK2-0109SP 対応により追加。
     * </p>
     * 
     * @param newSyoriButtonKbn
     *            ボタン押下処理区分
     */
    public void setSyoriButtonKbn(int newSyoriButtonKbn) {
        syoriButtonKbn = newSyoriButtonKbn;
    }
    // CWK2-0109SP 追加終了

    /**
     * <p>
     * [概 要] 警報種別選択ダイアログを呼び出すメソッドです。
     * </p>
     * <p>
     * [詳 細] 特にありません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * <p>
     * [履 歴] v2_2-33 追加
     * </p>
     *
     * @param alarmKind 警報種別ダイアログの呼び出し元
     */
    private void selectAlarmKindActnPerfomed(int alarmKind) {
        endFlg = false;

        EventHistorySelectAlarmKindDialogCL selAlKindDialog;
        if (alarmKind == ALARM_KIND_TROUBLE) {
            selAlKindDialog = EventHistorySelectAlarmKindDialogCL.createDialog(this, troubleSrchType);
        } else {
            selAlKindDialog = EventHistorySelectAlarmKindDialogCL.createDialog(this, sikiSrchType);
        }
        selAlKindDialog.showDialog();

        selectAlarmKindDialogFlag = alarmKind;
    }

}

/*
 * $Log: EventHistorySrchCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
