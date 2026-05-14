package jp.co.ntt_f.ops.client.support.support.supportbasic.common;

// CWK2-0142 SP 追加行
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// CWK2-0108PT2 削除行
//import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
// CWK2-0108PT2 削除行
//import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
// IV-V1-2-1 追加行
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// CWK2-0062 SP,CWK2-0065 SP,CWK2-0066 SP 追加開始
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
// CWK2-0062 SP,CWK2-0065 SP,CWK2-0066 SP 追加終了
// CWK2-0108PT2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
// CWK2-0108PT2 追加行
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePopupMenu;
import jp.co.ntt_f.ops.client.base.util.CacheObject;
		import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// v4-3-2追加開始
import jp.co.ntt_f.ops.client.common.gui.menu.IExternalSystemUrlCallBack;
import jp.co.ntt_f.ops.client.common.gui.menu.ITrblSupportCP;
import jp.co.ntt_f.ops.client.common.gui.menu.TrblSupportCP;
// v4-3-2追加終了
import jp.co.ntt_f.ops.client.common.transitioncontrol.AlreadyCreatedException;
import jp.co.ntt_f.ops.client.common.transitioncontrol.FrameFactory;
import jp.co.ntt_f.ops.client.common.transitioncontrol.TransitionException;
// v4-3-2追加行
import jp.co.ntt_f.ops.client.common.util.misc.SsoBrowserLauncher;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispCL;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispCP;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
// CWK2-0142 SP 追加行
import jp.co.ntt_f.ops.client.support.common.IAllAreaMessageReceiver;
// v2_2-32 追加行
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
// V2_2-50 追加行
import jp.co.ntt_f.ops.client.support.common.SComAllAreaEventThread;
// CWK2-0108PT2 削除行
//import jp.co.ntt_f.ops.client.support.common.IMsgDialogCallBack;
import jp.co.ntt_f.ops.client.support.common.SComScAuthorityJudge;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCL;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCP;
import jp.co.ntt_f.ops.client.support.general.sort.sort.ISortCondInputCallBack;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCP;
import jp.co.ntt_f.ops.client.support.support.alarm.alarmsetuplist.AlarmSetParamCP;
import jp.co.ntt_f.ops.client.support.support.alarm.alarmsetuplist.AlarmSetupListCL;
import jp.co.ntt_f.ops.client.support.support.makeropen.makeropensetuplist.MakerOpenSetupListCL;
import jp.co.ntt_f.ops.client.support.support.makeropen.makeropensetuplist.MakerOpenSetupListCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.scblexbizmonitortarget.ScBlExbizMonitorTarget1CL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.scblmonitorouttarget.ScBlMonitorOutTarget1CL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.scexbizmonitorouttarget.ScExbizMonitorOutTarget1CL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfo.SupportInfoCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfo.SupportInfoCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfoentrydivsel.SupportInfoEntryDivSelCL;
// CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 追加行
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfolist.SupportInfoListCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup.SupportInfoSearchCondSetupCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup.SupportInfoSearchCondSetupCP;
// CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 追加行
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosrchlist.SupportInfoSrchListCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportoutofareainfolist.MonitorOutAreaMainSupportInfoListCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.epccontactlist.EPCContactListCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.epccontactlist.EPCContactListInitCP;
// v4-3-3 削除開始
//import jp.co.ntt_f.ops.client.support.support.troublecard.troublecardlist.TroubleCardListCL;
//import jp.co.ntt_f.ops.client.support.support.troublecard.troublecardlist.TroubleCardListCP;
// v4-3-3 削除終了
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.JohoSbtFlgConstants;
//CWK2-0103MA 削除開始
//import jp.co.ntt_f.ops.common.constants.KeizokuFlgConstants;
//CWK2-0103MA 削除終了
// v3_2-35 削除行
//import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
// CWK2-0142 SP 追加開始
import jp.co.ntt_f.ops.message.cs.support.common.SupportOpcChangeBO;
import jp.co.ntt_f.ops.message.cs.support.common.SupportOpcChangeListBO;
// CWK2-0142 SP 追加終了
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportBasicOutputBO;
//v2_2-50追加行
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryReqBO;
//v2_2-50追加行
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryResBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoListComboBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoResBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoSearchBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応情報の一覧表示系画面の抽象クラスです。</p>
 * <p>[詳 細] 対応情報の一覧表示系画面の共通部分を定義します。<br>
 *            レイアウト情報やコンポーネントをこのクラスに配置することで、一覧系クラスでの冗長な実装をなくします。<br>
 *            画面遷移や各画面へのパラメータ作成ロジックは一覧系で使用する標準的な実装を記述しています。<br>
 *            画面起動ロジックやパラメータの設定項目が画面固有の実装になる場合は、これらをオーバーライドしてください。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/03/10 CWK2-0192 PT CWK2-0193 PT対応。
 *            2006/04/14 CWK2-0062 SP,CWK2-0065 SP,CWK2-0066 SP対応。
 *            2006/04/28 CWK2-0142 SP対応。
 *            2006/05/01 CWK2-0098 FC, CWK2-0051 FC対応。
 *            2006/05/08 CWK2-0017 SP対応。
 *            2006/05/18 CWK2-0059 FC バグ修正。
 *            2006/05/18 CWK2-0079 SP対応。
 *            2006/05/19 CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 対応。
 *            2006/06/01 CWK2-0090PT2 対応。
 *            2006/06/07 CWK2-0160SI4 対応。
 *            2006/06/21 CWK2-0108PT2 対応。
 *            2006/06/22 CWK2-0164SP,CWK2-0165SP 対応。
 *            2006/06/28 CWK2-0036FC, CWK2-0019FC 対応。
 *            2006/06/29 CWK2-0019PT2 対応。
 *            2006/06/29 CWK2-0261PT2 対応。
 *            2006/07/10 CWK2-0009PT3 対応。
 *            2006/07/18 CWK2-0030PT3 対応。
 *            2006/07/27 CWK2-0027MA 対応。
 *            2006/08/16 CWK2-0103MA 対応。
 *            2007/01/15 v2_2-32,50 変更。
 *            2007/02/09 CW22-7017SI 対応。
 *            2007/03/20 CW22-0202SI 対応。
 *            2008/01/23 v3_2-35 削除。
 *            2009/08/19 v4-3-2 追加。
 *            2009/09/01 v4-3-3 削除。
 *            2026/02/13 IV-V1-2-1,IV-V1-2-3 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩 初版
 * @author 2006/03/10 武正 貴嗣 CWK2-0192 PT CWK2-0193 PT対応
 * @author 2006/04/14 原口 雅則 CWK2-0062 SP,CWK2-0065 SP,CWK2-0066 SP対応
 * @author 2006/04/28 山中 泉   CWK2-0142 SP対応
 * @author 2006/05/01 山中 泉   CWK2-0098 FC, CWK2-0051 FC対応
 * @author 2006/05/08 山中 泉   CWK2-0017 SP対応
 * @author 2006/05/18 相原 淳二 CWK2-0059 FC バグ修正
 * @author 2006/05/18 中村 哲也 CWK2-0079 SP対応
 * @author 2006/05/19 西村 正英 CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 対応
 * @author 2006/06/01 西村 正英 CWK2-0090PT2 対応
 * @author 2006/06/07 西村 正英 CWK2-0160SI4 対応
 * @author 2006/06/21 西村 正英 CWK2-0108PT2 対応
 * @author 2006/06/22 西村 正英 CWK2-0164SP,CWK2-0165SP 対応
 * @author 2006/06/28 相原 淳二 CWK2-0036FC,CWK2-0019FC 対応
 * @author 2006/06/29 内海 淳 CWK2-0019PT2 対応
 * @author 2006/06/29 西村 正英 CWK2-0261PT2 対応
 * @author 2006/07/10 山口 優 CWK2-0009PT3 拡縮対応
 * @author 2006/07/18 西村 正英 CWK2-0030PT3 対応
 * @author 2006/07/27 内海 淳 CWK2-0027MA 対応
 * @author 2006/08/16 内海 淳 CWK2-0103MA 対応
 * @author 2007/01/15 田中 正晃 v2_2-32,50 変更
 * @author 2007/02/09 田中 正晃 CW22-7017SI 対応
 * @author 2007/03/20 寺下 真理子 CW22-0202SI 対応
 * @author 2008/01/23 阿部 雄太 v3_2-35 削除
 * @author 2009/08/19 阿部 雄太 v4-3-2 追加
 * @author 2009/09/01 阿部 雄太 v4-3-3 削除
 * @author 2026/02/13 久保田 萌実 IV-V1-2-1,IV-V1-2-3 変更
 */
// CWK2-0108PT2 修正開始
//// CWK2-0142 SP 修正開始
////public abstract class AbstractSupportInfoListCL
////        extends AbstractSupportFrame
////        implements ISortCondInputCallBack,
////        IInputSupportEndInfoCallBack,
////        ISettingBlackoutCallBack,
////        IMsgDialogCallBack {
//public abstract class AbstractSupportInfoListCL
//    extends AbstractSupportFrame
//    implements ISortCondInputCallBack,
//    IInputSupportEndInfoCallBack,
//    ISettingBlackoutCallBack,
//    IMsgDialogCallBack,
//    IAllAreaMessageReceiver {
//// CWK2-0142 SP 修正終了
// v2_2-32 変更開始
public abstract class AbstractSupportInfoListCL extends AbstractSupportFrame implements ISortCondInputCallBack,
                                                                                        IInputSupportEndInfoCallBack,
                                                                                        ISettingBlackoutCallBack,
//                                                                                        IAllAreaMessageReceiver {
                                                                                        IAllAreaMessageReceiver,
                                                                                        IMessageReceiver {
// v2_2-32 変更終了
// CWK2-0108PT2 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractSupportInfoListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    // CWK2-0108PT2 削除開始
//    /**
//     * システム異常エラーのログメッセージＩＤです。
//     */
//    private static final String SYSTEM_ERROR_MESSAGE = "LZ00104";
    // CWK2-0108PT2 削除終了

    //v2_2-50追加開始
    /**
     * リクエスト情報です。
     */
    private SupportEntryReqBO[] reqBO1 = null;

    /**
     * 東接続OPC区分
     */
    private static final int EAST_OPC = 1;

    /**
     * 西接続OPC区分
     */
    private static final int WEST_OPC = 2;
    //v2_2-50追加終了

    /**
     * ブラウザ表示失敗の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_SHOWIE_EXCEPTION = "CZ00115";

    /**
     * ファイル出力が失敗した場合のメッセージＩＤです。
     */
    private static final String FAILED_CSVOUT_ERROR = "CZ00112";

    // CWK2-0108PT2 追加開始
    /**
     * 激甚フラグに起因した場合のエラーダイアログで使用するメッセージ ID です。
     */
    private static final String SEVERE_DESTRUCTION_ERROR = "CZ00116";
    // CWK2-0108PT2 追加終了

    /**
     * メーカ公開確認ダイアログのメッセージＩＤです。
     */
    private static final String MAKER_ALARM_WARNING_MULTI = "CF12001";
    /**
     * メーカ公開確認ダイアログのメッセージＩＤです。
     */
    private static final String MAKER_ALARM_WARNING_SINGLE = "CF12002";
    /**
     * メーカ公開確認ダイアログのメッセージＩＤです。
     */
    private static final String MAKER_ONLY_WARNING_MULTI = "CF12003";
    /**
     * メーカ公開確認ダイアログのメッセージＩＤです。
     */
    private static final String MAKER_ONLY_WARNING_SINGLE = "CF12004";

    // CWK2-0062 SP,CWK2-0065 SP,CWK2-0066 SP 追加開始
    /**
     * 選択数上限値エラーの警告ダイアログのメッセージＩＤです。
     */
    private static final String SELECT_UPPER_LIMIT_ERROR = "CF00001";
    // CWK2-0062 SP,CWK2-0065 SP,CWK2-0066 SP 追加終了

    // v2_2-50 追加開始
    /**
     * ＳＣ再引継ぎ確認ダイアログのメッセージＩＤです。
     */
    private static final String MESSAGE_ID_SCSAIHIKITSUGI = "CF00010";

    /**
     * 登録基本情報を呼び出すメッセージＩＤです。
     */
    private static final String MESSAGE_ID_TOROKU_KIHON = "BF0507";
    // v2_2-50 追加終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AbstractSupportInfoListCL.class);

    // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除開始
//    /**
//     * 日付フォーマットです。
//     */
//    protected static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
    // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除終了

    /**
     * ボタンの横幅の最大です。
     */
    protected static final int BUTTON_WIDTH = 135;

    /**
     * ボタンの縦幅の最大です。
     */
    protected static final int BUTTON_HEIGHT = 25;

    /**
     * 一覧表示用テーブルの幅です。
     */
    // IV-V1-2-1 修正行
    //protected static final int TABLE_WIDTH = 997;
    protected static final int TABLE_WIDTH = 2872;

    /**
     * 一覧表示用テーブルの高さです。
     */
    // IV-V1-2-1 修正行
    //protected static final int TABLE_HEIGHT = 517;
    protected static final int TABLE_HEIGHT = 413;

    // IV-V1-2-1 追加開始
    /**
     * 一覧表示用テーブルヘッダの高さです。
     */
    protected static final int TABLE_HEADER_HEIGHT = 84;

    /**
     * 一覧表示用静止テーブルの幅です。
     */
    protected static final int STAY_TABLE_WIDTH = 144;

    /**
     * 一覧表示用静止テーブルの高さです。
     */
    protected static final int STAY_TABLE_HEIGHT = 433;
    
    // IV-V1-2-1 追加終了

    /**
     * 再対応メニューアイテムの活性状態を表す区分です。
     */
    protected static final int OPEN_ORDER_REDO = 0;

    /**
     * 対応変更メニューアイテムの活性状態を表す区分です。
     */
    protected static final int OPEN_ORDER_CHG = 1;

    /**
     * 対応完了メニューアイテムの活性状態を表す区分です。
     */
    protected static final int OPEN_ORDER_END = 2;

    /**
     * 対応削除メニューアイテムの活性状態を表す区分です。
     */
    protected static final int OPEN_ORDER_DEL = 3;

    /**
     * 記事等一括更新メニューアイテムの活性状態を表す区分です。
     */
    protected static final int OPEN_ORDER_UPD = 4;

    // v4-3-3 削除開始
    /**
     * FDCへの画面遷移を表す区分です。
     */
    //protected static final int OPEN_ORDER_FDC = 5;
    // v4-3-3 削除終了

    /**
     * メーカ公開への画面遷移を表す区分です。
     */
    protected static final int OPEN_ORDER_MAKER = 6;

    /**
     * 定間隔計測（設備）への画面遷移を表す区分です。
     */
    protected static final int OPEN_ORDER_TEIKAN_SETUBI = 7;

    /**
     * 定間隔計測（ビル）への画面遷移を表す区分です。
     */
    protected static final int OPEN_ORDER_TEIKAN_BILL = 8;

    // CWK2-0108PT2 削除開始
//    // CWK2-0142SP 追加開始
//    /**
//     *  ＯＰＣ表示メニューアイテムを表す区分です。
//     */
//    protected static final int SUPPORT_OPC_CHANGE_ON = 9;
//
//    /**
//     *  ＯＰＣ非表示メニューアイテムを表す区分です。
//     */
//    protected static final int SUPPORT_OPC_CHANGE_OFF = 10;
//    // CWK2-0142SP 追加終了
    // CWK2-0108PT2 削除終了

    // v4-3-2追加開始
    /**
     * 代替ユニット検索への画面遷移を表す区分です。
     */
    protected static final int OPEN_ORDER_TRBLSUPPORT = 11;
    // v4-3-2追加終了

    // CWK2-0108PT2 追加開始
    /**
     * 出力種別が印刷：基本情報印刷（一括）である事を示します。
     */
    private static final int OUTPUT_TYPE_BASIC_PRINT_ALL = 1;

    /**
     * 出力種別が印刷：対応基本＋履歴情報（一括）である事を示します。
     */
    private static final int OUTPUT_TYPE_SUPPORT_PRINT_ALL = 2;

    /**
     * 出力種別が印刷：対応基本＋履歴情報（選択）である事を示します。
     */
    private static final int OUTPUT_TYPE_SUPPORT_PRINT_SELECT = 3;

    /**
     * 出力種別がファイル出力：基本情報出力（一括）である事を示します。
     */
    private static final int OUTPUT_TYPE_BASIC_FILE_ALL = 4;

    /**
     * 出力種別がファイル出力：対応基本＋履歴情報（一括）である事を示します。
     */
    private static final int OUTPUT_TYPE_SUPPORT_FILE_ALL = 5;

    /**
     * 出力種別がファイル出力：対応基本＋履歴情報（選択）である事を示します。
     */
    private static final int OUTPUT_TYPE_SUPPORT_FILE_SELECT = 6;
    // CWK2-0108PT2 追加終了

    // v2_2-50 追加開始
    /**
     * ＳＣ再引継ぎフラグ１(引継ぎ済)
     */
    private static final int SC_HIKITSUGIZUMI = 1;

    /**
     * ＳＣ再引継ぎフラグ２(再引継ぎ)
     */
    private static final int SC_SAIHIKITSUGI = 2;

    /**
     * 対応状態ＣＤ２(対応完了)
     */
    private static final int TAIOUKANRYOU = 2;
    // v2_2-50 追加終了

    // CWK2-0142 SP 修正開始
//    /**
//     * メニューアイテムの活性状態です。
//     */
//    protected boolean[] menuItemEnable = new boolean[9];
    /**
     * メニューアイテムの活性状態です。
     */
    // v4-3-2変更開始
    //protected boolean[] menuItemEnable = new boolean[11];
    protected boolean[] menuItemEnable = new boolean[12];
    // v4-3-2変更終了

    // CWK2-0142 SP 修正終了

    // CWK2-0108PT2 削除開始
//    /**
//     * ダイアログ判断フラグです。
//     */
//    private int dialogType = NullValueConstants.INT_NULL;
//
//    /**
//     * ダイアログ表示フラグです。
//     */
//    protected boolean dialogShowFlag = false;
//
//    /**
//     * ダイアログです。
//     */
//    protected BaseDialog theDialog;
    // CWK2-0108PT2 削除終了

    /**
     * 削除選択した場合に確認するため出力するダイアログのメッセージＩＤです。
     */
    private static final String DELETE_CONFIRM_DIALOG = "CZ00016";

    /**
     * 西ＯＰＣの検索でエラー発生した場合のメッセージＩＤです。
     */
    private static final String WEST_ERROR_DIALOG = "CZ00124";

    /**
     * 東ＯＰＣの検索でエラー発生した場合のメッセージＩＤです。
     */
    private static final String EAST_ERROR_DIALOG = "CZ00123";

    //CWK2-0027MA 追加開始
    /**
     * 定数「－」です。
     */
    public static final String STR_NULL = "－";
    //CWK2-0027MA 追加終了

    //CWK2-0027MA 追加開始
    /**
     * 定数「？」です。
     */
    public static final String STR_NO_DATA = "？";
    //CWK2-0027MA 追加終了

    /**
     * 並べ替えで使用するコンボボックスアイテムです。
     */
    protected static final String[][] SORT_COMBO_ITEMS =
           {{"", "00"},
            {"対応番号", "01"},
            {"対応状態", "02"},
            {"ＳＣ引継", "03"},
            {"優先度", "04"},
            {"情報区分・監視設備", "05"},
            {"情報種別", "06"},
            {"エリア", "07"},
            {"県域", "08"},
            {"サービスセンタ", "09"},
            {"ビルランク", "10"},
            {"ビル", "11"},
            {"フロア", "12"},
            {"設備", "13"},
            {"資産管理会社", "14"},
            {"警報種別", "15"},
            {"警報内容", "16"},
            {"対応分類", "17"},
            {"発生日時", "18"},
            {"復旧日時", "19"},
            {"対応発行日時", "20"},
            {"対応完了日時", "21"}};

    // CWK2-0062 SP,CWK2-0065 SP,CWK2-0066 SP 追加開始
    /**
     * 複数行選択のデフォルト上限値を示します。
     */
    private static final int DEFAULT_SELECT_UPPER_LIMIT = 500;
    // CWK2-0062 SP,CWK2-0065 SP,CWK2-0066 SP 追加終了

    /**
     * 対応完了者情報BOを格納する為のキーです。
     */
    private static final String TAIOU_END_BO = ClientUtil.SUPPORT_END_BO;

    /**
     * 印刷及びファイル出力で使用する出力種別です。
     */
    // CWK2-0108PT2 修正開始
//    protected int outputType = 0;
    private int outputType = NullValueConstants.INT_NULL;
    // CWK2-0108PT2 修正終了

    /**
     * メッセージIDです。
     */
    private String messageId = null;

    // CWK2-0108PT2 削除開始
//    /**
//     * 機能名称です。
//     */
//    private String functionName = null;
    // CWK2-0108PT2 削除終了

    /**
     * 一覧表示用リストデータです。
     */
    private List listData = null;

    /**
     * チェックボックスの選択状態を表します。<br>
     * 選択個数が1の時にtrue、それ以外の時はfalseになります。<br>
     * このフラグはコンポーネントの活性／非活性制御に用います。
     */
    // CWK2-0108PT2 修正開始
//    protected boolean enablePolicySingle = false;
    private boolean enablePolicySingle = false;
    // CWK2-0108PT2 修正終了

    /**
     * チェックボックスの選択状態を表します。<br>
     * 選択個数が1以上の時にtrue、それ以外の時はfalseになります。<br>
     * このフラグはコンポーネントの活性／非活性制御に用います。
     */
    // CWK2-0108PT2 修正開始
//    protected boolean enablePolicyMulti = false;
    private boolean enablePolicyMulti = false;
    // CWK2-0108PT2 修正終了

    /**
     * チェックボックスの選択状態を表します。<br>
     * 選択個数に関係なくtrueを保持します。falseになる事はありません。<br>
     * このフラグはコンポーネントの活性／非活性制御に用います。
     */
    // CWK2-0108PT2 修正開始
//    protected boolean enablePolicyAlways = true;
    private boolean enablePolicyAlways = true;
    // CWK2-0108PT2 修正終了

    /**
     * チェックボックスの選択状態を表します。<br>
     * 選択個数が0または1の時にtrue、それ以外の時はfalseを保持します。<br>
     * このフラグはコンポーネントの活性／非活性制御に用います。
     */
    // CWK2-0108PT2 修正開始
//    protected boolean enablePolicyNoneOrSingle = false;
    private boolean enablePolicyNoneOrSingle = false;
    // CWK2-0108PT2 修正終了

    /**
     * チェックボックスの選択状態を表します。<br>
     * 選択個数が0または1の時かつ監視対象の対応基本レコードを選択している時はにtrue、<br>
     * それ以外の時はfalseを保持します。<br>
     * 電力会社連絡先一覧ボタン限定のフラグです。
     * このフラグはコンポーネントの活性／非活性制御に用います。
     */
    // CWK2-0108PT2 修正開始
//    protected boolean enablePolicyEpc = false;
    private boolean enablePolicyEpc = false;
    // CWK2-0108PT2 修正終了

    /**
     * タイマー値です。
     */
    // CWK2-0108PT2 修正開始
//    protected long timerValue = NullValueConstants.LONG_NULL;
    private long timerValue = NullValueConstants.LONG_NULL;
    // CWK2-0108PT2 修正終了

    /**
     * Timerから一定時間毎に起動されるタスクです。
     */
    private RefreshTask task = null;

    /**
     * 一定時間毎にタスクを起動するTimerです。
     */
    private Timer timer = null;

    /**
     * 垂直スクロールバーの値です。
     */
    // CWK2-0108PT2 修正開始
//    protected int sbVertValue = 0;
    // IV-V1-2-1 削除行
    //private int sbVertValue = 0;
    // CWK2-0108PT2 修正終了

    /**
     * 水平スクロールバーの値です。
     */
    // CWK2-0108PT2 修正開始
//    protected int sbHorizValue = 0;
    // IV-V1-2-1 削除行
    //private int sbHorizValue = 0;
    // CWK2-0108PT2 修正終了

    /**
     * コンテントペインです。
     */
    protected BasePanel mainPanel = null;

    /**
     * ヘッダ部分のパネルです。
     */
    protected BasePanel headerPanel = null;

    /**
     * フッター部分のパネルです。
     */
    protected BasePanel footerPanel = null;

    /**
     * 閉じるボタンです。
     */
    protected BaseButton closeButton = null;

    /**
     * 対応メニューボタンです。
     */
    protected BaseButton taiouButton = null;

    /**
     * 対応ポップアップメニューです。
     */
    protected BasePopupMenu taiouPopupMenu = null;

    /**
     * 対応発行メニューアイテムです。
     */
    private BaseMenuItem taiouHakkouMenuItem = null;

    /**
     * 対応状況メニューアイテムです。
     */
    private BaseMenuItem taiouJoukyoMenuItem = null;

    /**
     * 対応変更メニューアイテムです。
     */
    private BaseMenuItem taiouHenkoMenuItem = null;

    /**
     * 対応削除メニューアイテムです。
     */
    private BaseMenuItem taiouSakujoMenuItem = null;

    /**
     * 対応完了メニューアイテムです。
     */
    private BaseMenuItem taiouKanryouMenuItem = null;

    /**
     * 再対応メニューアイテムです。
     */
    private BaseMenuItem reSupportMenuItem = null;

    // v3_2-35 削除開始
    /**
     * アラームメニューアイテムです。
     */
    //private BaseMenuItem alarmMenuItem = null;
    // v3_2-35 削除終了

    // v4-3-3 削除開始
    /**
     * ＦＤＣメニューアイテムです。
     */
    //private BaseMenuItem fdcMenuItem = null;
    // v4-3-3 削除終了

    /**
     * メーカ公開メニューアイテムです。
     */
    private BaseMenuItem makerOpenMenuItem = null;

    /**
     * 検索メニューアイテムです。
     */
    private BaseMenuItem searchMenuItem = null;

    /**
     * 再検索メニューアイテムです。
     */
    private BaseMenuItem researchMenuItem = null;

    /**
     * 記事等一括設定メニューアイテムです。
     */
    protected BaseMenuItem kijiMenuItem = null;

    // CWK2-0142SP 追加開始
    /**
     * ＯＰＣ表示メニューアイテムです。
     */
    protected BaseMenuItem supportOpcChangeOnMenuItem = null;

    /**
     * ＯＰＣ非表示メニューアイテムです。
     */
    protected BaseMenuItem supportOpcChangeOffMenuItem = null;
    // CWK2-0142SP 追加終了

    // v2_2-50 追加開始
    /**
     * ＳＣ再引継ぎメニューアイテムです。
     */
    protected BaseMenuItem scHikitsugiMenuItem = null;
    // v2_2-50 追加終了
    /**
     * 情報メニューボタンです。
     */
    protected BaseButton infoButton = null;

    /**
     * 情報ポップアップメニューです。
     */
    protected BasePopupMenu infoPopupMenu = null;

    /**
     * 定間隔計測（設備）メニューアイテムです。
     */
    protected BaseMenuItem teikanSetubiMenuItem = null;

    /**
     * 定間隔計測（ビル）メニューアイテムです。
     */
    protected BaseMenuItem teikanBillMenuItem = null;

    /**
     * イベント履歴メニューアイテムです。
     */
    protected BaseMenuItem eventHistoryMenuItem = null;

    // v4-3-2追加開始
    /**
     * 代替手配ユニットサポートメニューアイテムです。
     */
    protected BaseMenuItem trblSupportMenuItem = null;
    //  v4-3-2追加終了

    /**
     * 印刷メニューボタンです。
     */
    protected BaseButton printButton = null;

    /**
     * 印刷ポップアップメニュー
     */
    protected BasePopupMenu printPopupMenu = null;

    /**
     * 基本情報印刷（一括）メニューアイテムです。
     */
    private BaseMenuItem basicPrintAllMenuItem = null;

    /**
     * 対応基本＋履歴情報（一括）メニューアイテムです。
     */
    private BaseMenuItem taiouEventAllPrintMenuItem = null;

    /**
     * 対応基本＋履歴情報（選択）メニューアイテムです。
     */
    private BaseMenuItem taiouEventSelPrintMenuItem = null;

    /**
     * ファイル出力メニューボタンです。
     */
    protected BaseButton fileButton = null;

    /**
     * ファイル出力ポップアップメニュー
     */
    protected BasePopupMenu filePopupMenu = null;

    /**
     * 基本情報出力（一括）メニューアイテムです。
     */
    private BaseMenuItem basicFileAllMenuItem = null;

    /**
     * 対応基本＋履歴情報（一括）メニューアイテムです。
     */
    private BaseMenuItem taiouEventAllFileMenuItem = null;

    /**
     * 対応基本＋履歴情報（選択）メニューアイテムです。
     */
    private BaseMenuItem taiouEventSelFileMenuItem = null;

    /**
     * 電力会社連絡ボタンです。
     */
    protected BaseButton denryokuButton = null;

    /**
     * 並べ替え条件入力画面表示用ボタンです。
     */
    protected BaseButton sortButton = null;

    /**
     * 再表示ボタンです。
     */
    protected BaseButton reviewButton = null;

    /**
     * 対応状態コンボボックスです。
     */
    protected BaseComboBox taiouJoutaiComboBox = null;

    /**
     * ＳＣ引継コンボボックスです。
     */
    protected BaseComboBox scComboBox = null;

    /**
     * 監視エリア外対応メニューアイテムです。
     */
    protected BaseMenuItem kansiGaiMenuItem = null;

    /**
     * 並べ替え条件入力画面間の遷移パラメータ情報です。
     */
    // CWK2-0160SI4 修正開始
//    protected SortCondInputCP sortCondInputCP = null;
    private SortCondInputCP sortCondInputCP = null;
    // CWK2-0160SI4 修正終了

    /**
     * 一覧表示用テーブル
     */
    protected BaseSupportInfoListTable infoTable = null;

    /**
     * 一覧表示用テーブル(バッファ)
     */
    protected BaseSupportInfoListTable bufferInfoTable = null;

    // IV-V1-2-1 追加開始
    /**
     * 一覧表示用静止テーブル
     */
    protected BaseSupportInfoListTable stayInfoTable = null;

    /**
     * 一覧表示用テーブルヘッダ
     */
    protected BaseSupportInfoListTable infoTableHeader = null;

    /**
     * 一覧表示用静止テーブルヘッダ
     */
    protected BaseSupportInfoListTable stayInfoTableHeader = null;

    /**
     * 一覧表示用テーブルスクロールペイン
     */
    protected JScrollPane sPane;

    /**
     * 一覧表示用静止テーブルスクロールペイン
     */
    protected JScrollPane staySPane;
    
    /**
     * 行列の外のエラー値です。
     * 
     */
    protected int ROW_COLUMN_ERROR = -999;
    // IV-V1-2-1 追加終了

    /**
     * サーバへ送信するリクエストBOです。
     */
    // CWK2-0108PT2 修正開始
//    protected SupportInfoReqBO[] reqBO = null;
    private SupportInfoReqBO[] reqBO = null;
    // CWK2-0108PT2 修正終了

    /**
     * サーバから受信したレスポンスBOです。
     */
    // CWK2-0108PT2 修正開始
//    protected SupportInfoResBO resBO = null;
    private SupportInfoResBO resBO = null;
    // CWK2-0108PT2 修正終了

    /**
     * サーバから受信したコンボデータBOです。
     */
    // CWK2-0108PT2 修正開始
//    protected SupportInfoListComboBO comboBO = null;
    private SupportInfoListComboBO comboBO = null;
    // CWK2-0108PT2 修正終了

    /**
     * 検索条件BOです。
     */
    // CWK2-0108PT2 修正開始
//    protected SupportInfoSearchBO searchBO = null;
    private SupportInfoSearchBO searchBO = null;
    // CWK2-0108PT2 修正終了

    // CWK2-0108PT2 削除開始
//    /**
//     * 検索条件BOです。
//     */
//    protected int searchMode = NullValueConstants.INT_NULL;
    // CWK2-0108PT2 削除終了

    /**
     * 親画面です。
     */
    protected AbstractFrame parentFrame = null;

    /**
     * 対応完了画面パラメータです。
     */
    // CWK2-0108PT2 修正開始
//    protected SupportEndCP endInfoCp = null;
    private SupportEndCP endInfoCp = null;
    // CWK2-0108PT2 修正終了

    /**
     * 記事など一括設定画面パラメータです。
     */
    // CWK2-0108PT2 修正開始
//    protected Map kijiInfoMap = null;
    private Map kijiInfoMap = null;
    // CWK2-0108PT2 修正終了

    /**
     *  メーカ公開情報リストです。
     */
    // CWK2-0108PT2 修正開始
//    protected List makerOpenList = null;
    private List makerOpenList = null;
    // CWK2-0108PT2 修正終了

    //CWK2-0103MA 削除開始
    ///**
    // *  警報継続中リストです。
    // */
    //// CWK2-0108PT2 修正開始
    ////protected List keihouTyuList = null;
    //private List keihouTyuList = null;
    //// CWK2-0108PT2 修正終了
    //CWK2-0103MA 削除終了

    /**
     * ダイアログ種別です。
     */
    // CWK2-0108PT2 修正開始
//    private int dialogKind = 0;
    private int dialogKind = NullValueConstants.INT_NULL;
    // CWK2-0108PT2 修正終了

    /**
     * ダイアログ種別が対応削除確認ダイアログである事を示します。
     */
    // CWK2-0108PT2 修正開始
//    private static final int DIALOG_KIND_DEL = 1;
    private static final int DIALOG_KIND_DELETE = 0;
    // CWK2-0108PT2 修正終了

    /**
     * ダイアログ種別がメーカ公開確認ダイアログ（対応完了）である事を示します。
     */
    // CWK2-0108PT2 修正開始
//    private static final int DIALOG_KIND_MAKER = 2;
    private static final int DIALOG_KIND_MAKER_END = 1;
    // CWK2-0108PT2 修正終了

    // CWK2-0108PT2 追加開始
    /**
     * ダイアログ種別がメーカ公開確認ダイアログ（対応削除）である事を示します。
     */
    private static final int DIALOG_KIND_MAKER_DELETE = 2;
    // CWK2-0108PT2 追加終了

    /**
     * ダイアログ種別が出力関連異常ダイアログである事を示します。
     */
    private static final int DIALOG_KIND_OUTPUT = 3;

    // CWK2-0108PT2 追加開始
    /**
     * ダイアログ種別が表示制限件数を超えたダイアログである事を示します。
     */
    private static final int DIALOG_KIND_DISP_COUNT_LIMIT = 4;

    /**
     * ダイアログ種別が表示件数の取得異常ダイアログである事を示します。
     */
    private static final int DIALOG_KIND_DISP_COUNT_ERROR = 5;
    // CWK2-0108PT2 追加終了

    // v2_2-50 追加開始
    /**
     * ダイアログ種別がＳＣ再引継ぎ確認ダイアログである事を示します。
     */
    private static final int DIALOG_KIND_SCHIKITSUGI = 6;
    // v2_2-50 追加終了

    /**
     * 初期処理フラグです。
     */
    // CWK2-0108PT2 修正開始
//    protected boolean initFlg = true;
    private boolean initFlg = true;
    // CWK2-0108PT2 修正終了

    /**
     * ポップアップメニュー表示中個数です。
     */
    protected int menuCount = 0;

    /**
     * イベント有効・無効フラグです。
     */
    protected boolean invalFlg = true;

    /**
     *  表示中状態フラグです。
     */
    private boolean displayOnFlg = false;

    // CWK2-0108PT2 削除開始
//    /**
//     *  検索結果ＯＫリストです。
//     */
//    private List rstOkList;
    // CWK2-0108PT2 削除終了

    // CWK2-0142SP 追加開始
    /**
     * 対応OPC表示フラグ．ONです。
     */
    private static final int SUPPORT_OPC_FLG_ON = 1;

    /**
     * 対応OPC表示フラグ．OFFです。
     */
    private static final int SUPPORT_OPC_FLG_OFF = 0;
    // CWK2-0142SP 追加終了

    // CWK2-0108PT2 削除開始
//    // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 追加開始
//    /**
//     * 表示制限件数を超えているかどうかを判定するフラグです。
//     */
//    private boolean isDispLimitCount = false;
//    // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 追加終了
    // CWK2-0108PT2 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 最大化不可で、最小化を指定します。</p>
     * <p>[備 考] 対応業務専用のコンストラクタを呼び出します。</p>
     * @param iconifiedFlag 最小化フラグ
     */
    protected AbstractSupportInfoListCL(boolean iconifiedFlag) {
        super(iconifiedFlag);
    }

    /**
     * <p>[概 要] ヘッダーパネルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ヘッダーパネル
     */
    protected abstract BasePanel getHeaderPanel();

    /**
     * <p>[概 要] フッターパネルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フッターパネル
     */
    protected abstract BasePanel getFooterPanel();

    /**
     * <p>[概 要] 電文IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessageId 電文ID
     */
    protected void setMessageId(String newMessageId) {
        messageId = newMessageId;
    }

    /**
     * <p>[概 要] 電文IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電文ID
     */
    protected String getMessageId() {
        return messageId;
    }

    /**
     * <p>[概 要] 機能名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0108PT2 対応により削除。</p>
     * @param newFunctionName 機能名称
     */
//    protected void setFunctionName(String newFunctionName) {
//        functionName = newFunctionName;
//    }

    /**
     * <p>[概 要] 機能名称を取得設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0108PT2 対応により削除。</p>
     * @return 機能名称
     */
//    protected String getFunctionName() {
//        return functionName;
//    }

    /**
     * <p>[概 要] 検索条件BOを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSrchBo 検索条件BO
     */
    protected void setSearchBO(SupportInfoSearchBO newSrchBo) {
        searchBO = newSrchBo;
    }

    /**
     * <p>[概 要] 検索条件BOを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索条件BO
     */
    protected SupportInfoSearchBO getSearchBO() {
        return searchBO;
    }

    /**
     * <p>[概 要] 検索モードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 対応により削除。</p>
     * @return 検索モード
     */
//    protected int getSearchMode() {
//        return searchMode;
//    }

    /**
     * <p>[概 要] 検索モードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 対応により削除。</p>
     * @param newSearchMode 検索モード
     */
//    protected void setSearchMode(int newSearchMode) {
//        searchMode = newSearchMode;
//    }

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
     * <p>[概 要] 遷移元画面からパラメータを受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame フレーム
     * @param newParameter パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame, Object newParameter) {
        parentFrame = newParentFrame;
        if (newParameter != null) {
            // 画面間パラメータを取得します。
            // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正開始
//            SupportSearchCP cp = (SupportSearchCP) newParameter;
            SupportInfoSearchBO cp = (SupportInfoSearchBO) newParameter;
            // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正終了
            setSearchBO(cp);
        }

        // 対応基本情報を検索します。
        initFlg = true;
        doSearchData(true);
    }

    /**
     * <p>[概 要] 一覧データを作成し、表示させます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableData 一覧表示用データ
     */
    protected void showTableData(final List tableData) {

        // 可視テーブル
        final BaseSupportInfoListTable viewTable;
        // バッファテーブル
        final BaseSupportInfoListTable bufferTable;

        // IV-V1-2-1 追加開始
        // 可視テーブル
        final BaseSupportInfoListTable stayViewTable;
        // IV-V1-2-1 追加終了
        // 対応情報表示テーブルが可視の場合
        if (getInfoTable().isVisible()) {
            viewTable = getInfoTable();
            bufferTable = getBufferInfoTable();
            // IV-V1-2-1 追加行
            stayViewTable = getStayInfoTable();
        } else {
            viewTable = getBufferInfoTable();
            bufferTable = getInfoTable();
            // IV-V1-2-1 追加行
            stayViewTable = getStayInfoTable();
        }

        // テーブルを再度ペイント
        //viewTable.setChkAndBtnStatus(rstOkList);
        viewTable.setChkAndBtnStatus(null);
        // CWK2-0009 PT3 追加行
        viewTable.setHiddenBtnStatusSet();

        bufferTable.setChkBoxStatusSet(viewTable.getChkBoxStatusSet());
        bufferTable.setHiddenBtnStatusSet(viewTable.getHiddenBtnStatusSet());
        // v2_2-32 変更開始
        //bufferTable.createTableData(tableData);
        bufferTable.createTableData(tableData, this.getTitle());
        // IV-V1-2-1 追加開始
        stayViewTable.createTableData(tableData, this.getTitle());
        sPane.setViewportView(bufferTable);
        staySPane.setViewportView(stayViewTable);
        // IV-V1-2-1 追加終了
        // AWTイベントディスパッチスレッドで非同期的に実行
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                viewTable.setVisible(false);
                bufferTable.setVisible(true);
                // ボタンの有効・無効の制御をおこないます。
                bufferTable.buttonController();
                // スクロールバーの位置を設定します。
                // IV-V1-2-1 削除開始
                //bufferTable.getVertSB().setValue(sbVertValue);
                //bufferTable.getHorizSB().setValue(sbHorizValue);
                // IV-V1-2-1 削除終了
            }
        });
        // 可視テーブルのカラムヘッダー以外の全行を削除
        viewTable.removeAllData();

    }

    /**
     * <p>[概 要] 対応発行のメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem
     */
    protected BaseMenuItem getTaiouHakkouMenuItem() {
        if (taiouHakkouMenuItem == null) {
            taiouHakkouMenuItem = new BaseMenuItem();
            taiouHakkouMenuItem.setText("対応発行");
            taiouHakkouMenuItem.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    // 激甚フラグチェック
                    if (isGekijin(Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn()))) {
                        return;
                    }
                    showSupportInfoEntryDivSelCL(); // 対応情報登録（区分選択）画面を起動
                }
            });
        }
        return taiouHakkouMenuItem;
    }

    /**
     * <p>[概 要] 対応情報登録（区分選択）画面を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void showSupportInfoEntryDivSelCL() {
        // CWK2-0059 FC 追加開始
        //SupportInfoEntryDivSelCL supportInfoEntryDivSelCL = new SupportInfoEntryDivSelCL();
        //supportInfoEntryDivSelCL.setVisible(true);
        //supportInfoEntryDivSelCL.receiveParameter(this, null);
        String[] msgId = SupportInfoEntryDivSelCL.getAlarmMessageId();
        if (msgId[0].length() > 0) {
            // CWK2-0108PT2 修正開始
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            BaseDialog dialog = BaseDialog.createDialog(this,
//                    this.getTitle(),
//                    sdf.format(new Date()),
//                    DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_WARNING,
//                    msgId[0]);
//            dialog.showDialog();
            // 警告ダイアログを表示
            showWarningDialog(msgId[0], null);
            // CWK2-0108PT2 修正終了
        } else {
            SupportInfoEntryDivSelCL supportInfoEntryDivSelCL = SupportInfoEntryDivSelCL.getInstance();
            supportInfoEntryDivSelCL.setVisible(true);
            supportInfoEntryDivSelCL.receiveParameter(this, null);
        }
        // CWK2-0059 FC 追加終了

    }

    /**
     * <p>[概 要] 対応状況メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応状況メニューアイテム
     */
    protected BaseMenuItem getTaiouJoukyoMenuItem() {
        if (taiouJoukyoMenuItem == null) {
            taiouJoukyoMenuItem = new BaseMenuItem();
            taiouJoukyoMenuItem.setText("対応状況");
            taiouJoukyoMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    // 表示されているテーブルです。
                    BaseSupportInfoListTable viewTable = getViewTable();
                    List checked = viewTable.getCheckBoList();
                    Iterator it = checked.iterator();
                    while (it.hasNext()) {
                        SupportBasicOutputBO supportInfoSearchResultBO = (SupportBasicOutputBO) it.next();
                        try {
                            showSupportInfoCL(supportInfoSearchResultBO); // 対応情報詳細画面を起動
                        } catch (Exception ex) {
                            if (MHH.isDebug()) {
                                MHH.debug("同じ対応基本番号が起動中でした。");
                            }
                        }
                    }
                }
            });

        }
        return taiouJoukyoMenuItem;
    }

    /**
     * <p>[概 要] 対応状況画面を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param supportInfoSearchResultBO 検索情報検索結果
     */
    private void showSupportInfoCL(SupportBasicOutputBO supportInfoSearchResultBO) {
        SupportInfoCL nextFrame = new SupportInfoCL();
        SupportInfoCP param = new SupportInfoCP();
        param.setBillId(supportInfoSearchResultBO.getBillId()); // ビルIDを設定
        param.setEigyoCd(supportInfoSearchResultBO.getEigyoCd()); // 県域支店CDを設定
        param.setGamenId(this.getFunctionId()); // 画面IDを設定
        param.setScCd(supportInfoSearchResultBO.getScCd()); // サービスセンタCDを設定
        param.setSitenCd(supportInfoSearchResultBO.getSitenCd()); // ブロック支店CDを設定
        param.setSotiId(supportInfoSearchResultBO.getSotiId()); // 監視装置IDを設定
        param.setTaiouId(supportInfoSearchResultBO.getTaiouId()); // 対応基本IDを設定
        param.setOpcSbtCd(supportInfoSearchResultBO.getOpssbtCd()); // 東西OPC区分CDを設定

        nextFrame.receiveParameter(this, param);
        nextFrame.setVisible(true);
    }

    /**
     * <p>[概 要] 対応変更メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem
     */
    protected BaseMenuItem getTaiouHenkoMenuItem() {
        if (taiouHenkoMenuItem == null) {
            taiouHenkoMenuItem = new BaseMenuItem();
            taiouHenkoMenuItem.setText("対応変更");
            taiouHenkoMenuItem.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    // 表示されているテーブルです。
                    BaseSupportInfoListTable viewTable = getViewTable();
                    List dataList = viewTable.getCheckBoList();
                    // 激甚フラグチェック
                    if (isGekijin(dataList)) {
                        // CWK2-0108PT2 修正開始
//                        showGekijinDialog();
                        // エラーダイアログを表示
                        showErrorDialog(SEVERE_DESTRUCTION_ERROR);
                        // CWK2-0108PT2 修正終了
                        return;
                    }
                    chgTaiouBasicData(dataList);
                }
            });
        }
        return taiouHenkoMenuItem;
    }

    /**
     * <p>[概 要] 対応変更メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataList 変更対象データリスト
     */
    private void chgTaiouBasicData(List dataList) {
        // 更新できるデータがない場合
        for (Iterator it = dataList.iterator(); it.hasNext();) {
            SupportBasicOutputBO supportInfoSearchResultBO = (SupportBasicOutputBO) it.next();
            int nJohokbnCd = supportInfoSearchResultBO.getJohokbnCd();
            switch (nJohokbnCd) {
                case JohoKbnCdConstants.BL_MONITOR_OFF:
                    showScBlMonitorOutTarget1CL(supportInfoSearchResultBO); // 対応情報変更（ＢＬ[監視対象外]）画面を起動
                    break;
                case JohoKbnCdConstants.BL_MONITOR_ON:
                    showScBlExbizMonitorTarget1CL(supportInfoSearchResultBO); // 対応情報変更(ＢＬ・業拡[監視対象])画面を起動
                    break;
                case JohoKbnCdConstants.EXBIZ_MONITOR_OFF:
                    showScExbizMonitorOutTarget1CL(supportInfoSearchResultBO); // 対応情報変更(業拡[監視対象外])画面を起動
                    break;
                case JohoKbnCdConstants.EXBIZ_MONITOR_ON:
                    showScBlExbizMonitorTarget1CL(supportInfoSearchResultBO); // 対応情報変更(ＢＬ・業拡[監視対象])画面を起動
                    break;
                default:
            }
        }
    }

    /**
     * <p>[概 要] 対応完了メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem
     */
    protected BaseMenuItem getTaiouKanryouMenuItem() {
        if (taiouKanryouMenuItem == null) {
            taiouKanryouMenuItem = new BaseMenuItem();
            taiouKanryouMenuItem.setText("対応完了");
            final AbstractFrame pframe = this;
            taiouKanryouMenuItem.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    // 表示されているテーブルです。
                    BaseSupportInfoListTable viewTable = getViewTable();
                    List dataList = viewTable.getCheckBoList();
                    // 激甚フラグチェック
                    if (isGekijin(dataList)) {
                        // CWK2-0108PT2 修正開始
//                        showGekijinDialog();
                        // エラーダイアログを表示
                        showErrorDialog(SEVERE_DESTRUCTION_ERROR);
                        // CWK2-0108PT2 修正終了
                        return;
                    }
                    // CWK2-0062 SP,CWK2-0065 SP,CWK2-0066 SP 追加開始
                    if (!checkUpperLimitValue(dataList)) {
                        // CWK2-0108PT2 修正開始
//                        showLimitErrorDialog();
                        // 複数行選択の上限値を取得
                        String selectUpperLimit = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
                        if (selectUpperLimit == null) {
                            selectUpperLimit = String.valueOf(DEFAULT_SELECT_UPPER_LIMIT);
                        }

                        // 警告ダイアログを表示
                        showWarningDialog(SELECT_UPPER_LIMIT_ERROR, new String[]{selectUpperLimit});
                        // CWK2-0108PT2 修正終了
                        return;
                    }
                    // CWK2-0062 SP,CWK2-0065 SP,CWK2-0066 SP 追加終了
                    SupportEndCP cp = new SupportEndCP();
                    ClientCommonInfo ci = ClientCommonInfo.getInstance();

                    // 個人ユーザとして識別されているかどうかを判定
                    if (ci.isPersonalized()) {
                        cp.setTaiouEndKnm(ci.getCompanyNm());
                        cp.setTaiouEndBnm(ci.getBusyoNm());
                        cp.setTaiouEndNm(ci.getPersonalUserName());
                    } else {
                        // キャッシュエリアより対応完了者情報を取得
                        CacheObject co = CacheObject.getInstance();

                        cp = (SupportEndCP) co.getAttribute(TAIOU_END_BO);
                        if (cp == null) {
                            cp = new SupportEndCP();
                        }
                    }

                    InputSupportEndInfoCL frame = new InputSupportEndInfoCL(pframe);
                    frame.receiveParameter(cp);
                    frame.displaySupportEndInfoInput();
                }
            });
        }
        return taiouKanryouMenuItem;
    }

    /**
     * <p>[概 要] 再対応メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem
     */
    protected BaseMenuItem getReSupportMenuItem() {
        if (reSupportMenuItem == null) {
            reSupportMenuItem = new BaseMenuItem();
            reSupportMenuItem.setText("再対応");
            reSupportMenuItem.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    // 表示されているテーブルです。
                    BaseSupportInfoListTable viewTable = getViewTable();
                    List dataList = viewTable.getCheckBoList();
                    // 激甚フラグチェック
                    if (isGekijin(dataList)) {
                        // CWK2-0108PT2 修正開始
//                        showGekijinDialog();
                        // エラーダイアログを表示
                        showErrorDialog(SEVERE_DESTRUCTION_ERROR);
                        // CWK2-0108PT2 修正終了
                        return;
                    }
                    // CWK2-0090PT2 追加開始
                    if (!checkUpperLimitValue(dataList)) {
                        // CWK2-0108PT2 修正開始
//                        showLimitErrorDialog();
                        // 複数行選択の上限値を取得
                        String selectUpperLimit = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
                        if (selectUpperLimit == null) {
                            selectUpperLimit = String.valueOf(DEFAULT_SELECT_UPPER_LIMIT);
                        }

                        // 警告ダイアログを表示
                        showWarningDialog(SELECT_UPPER_LIMIT_ERROR, new String[]{selectUpperLimit});
                        // CWK2-0108PT2 修正終了
                        return;
                    }
                    // CWK2-0090PT2 追加終了
                    taiouUpdate(SupportInfoReqBO.REQ_SBT_TAIOU_REDO);
                }
            });
        }
        return reSupportMenuItem;
    }

    /**
     * <p>[概 要] 対応削除メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem
     */
    protected BaseMenuItem getTaiouSakujoMenuItem() {
        if (taiouSakujoMenuItem == null) {
            taiouSakujoMenuItem = new BaseMenuItem();
            taiouSakujoMenuItem.setText("対応削除");
            taiouSakujoMenuItem.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    // 表示されているテーブルです。
                    BaseSupportInfoListTable viewTable = getViewTable();
                    List dataList = viewTable.getCheckBoList();
                    // 激甚フラグチェック
                    if (isGekijin(dataList)) {
                        // CWK2-0108PT2 修正開始
//                        showGekijinDialog();
                        // エラーダイアログを表示
                        showErrorDialog(SEVERE_DESTRUCTION_ERROR);
                        // CWK2-0108PT2 修正終了
                        return;
                    }
                    // CWK2-0062 SP,CWK2-0065 SP,CWK2-0066 SP 追加開始
                    if (!checkUpperLimitValue(dataList)) {
                        // CWK2-0108PT2 修正開始
//                        showLimitErrorDialog();
                        // 複数行選択の上限値を取得
                        String selectUpperLimit = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
                        if (selectUpperLimit == null) {
                            selectUpperLimit = String.valueOf(DEFAULT_SELECT_UPPER_LIMIT);
                        }

                        // 警告ダイアログを表示
                        showWarningDialog(SELECT_UPPER_LIMIT_ERROR, new String[]{selectUpperLimit});
                        // CWK2-0108PT2 修正終了
                        return;
                    }
                    // CWK2-0062 SP,CWK2-0065 SP,CWK2-0066 SP 追加終了
                    taiouUpdate(SupportInfoReqBO.REQ_SBT_TAIOU_DEL);
                }
            });
        }
        return taiouSakujoMenuItem;
    }

    /**
     * <p>[概 要] 削除確認ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0108PT2 対応により削除。</p>
     */
//    private void showDeleteDialog() {
//        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正開始
////        BaseDialog dialogCon = BaseDialog.createDialog(this,
////                getFunctionName(),
////                DATE_FORMAT.format(new Date()),
////                DialogConstants.BUTTON_KIND_YESNO,
////                DialogConstants.MESSAGE_KIND_QUESTION,
////                DELETE_CONFIRM_DIALOG,
////                new String[]{"対応情報の削除"});
//        BaseDialog dialogCon = BaseDialog.createDialog(this,
//                                                       getFunctionName(),
//                                                       null,
//                                                       DialogConstants.BUTTON_KIND_YESNO,
//                                                       DialogConstants.MESSAGE_KIND_QUESTION,
//                                                       DELETE_CONFIRM_DIALOG,
//                                                       new String[]{"対応情報の削除"});
//        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正終了
//        // ダイアログを表示
//        dialogKind = DIALOG_KIND_DEL;
//        dialogCon.showDialog();
//    }

    /**
     * <p>[概 要] メーカ公開の存在チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqSbt 対応種別
     */
    private void checkMakeOpen(int reqSbt) {
        // 表示されているテーブルです。
        BaseSupportInfoListTable viewTable = getViewTable();
        List checkedList = viewTable.getCheckBoList();
        int checkCount = checkedList.size();

        if (reqSbt == SupportInfoReqBO.REQ_SBT_TAIOU_DEL) {
            if ((makerOpenList != null && makerOpenList.size() > 0)) {
                String msgId = (checkCount > 1) ? MAKER_ONLY_WARNING_MULTI : MAKER_ONLY_WARNING_SINGLE;
                // CWK2-0108PT2 修正開始
//                // メーカ公開チェック
//                // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正開始
////                BaseDialog dialog = BaseDialog.createDialog(this,
////                        getFunctionName(),
////                        DATE_FORMAT.format(new Date()),
////                        DialogConstants.BUTTON_KIND_YESNO,
////                        DialogConstants.MESSAGE_KIND_QUESTION,
////                        msgId);
//                BaseDialog dialog = BaseDialog.createDialog(this,
//                                                            getFunctionName(),
//                                                            null,
//                                                            DialogConstants.BUTTON_KIND_YESNO,
//                                                            DialogConstants.MESSAGE_KIND_QUESTION,
//                                                            msgId);
//                // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正終了
//                // ダイアログを表示します。
//                dialogType = reqSbt;
//                dialogKind = DIALOG_KIND_MAKER;
//                dialog.showDialog();
                // ダイアログ種別をメーカ公開確認ダイアログ（対応削除）に設定
                dialogKind = DIALOG_KIND_MAKER_DELETE;
                // 確認ダイアログを表示
                showQuestionDialog(msgId, null);
                // CWK2-0108PT2 修正終了
            } else {
                // CWK2-0108PT2 修正開始
//                // 削除メッセージを表示します。
//                showDeleteDialog();
                // ダイアログ種別を対応削除確認ダイアログに設定
                dialogKind = DIALOG_KIND_DELETE;
                // 確認ダイアログを表示
                showQuestionDialog(DELETE_CONFIRM_DIALOG, new String[]{"対応情報の削除"});
                // CWK2-0108PT2 修正終了
            }
        } else if (reqSbt == SupportInfoReqBO.REQ_SBT_TAIOU_END) {
            //CWK2-0103MA 修正開始
            //if ((makerOpenList != null && makerOpenList.size() > 0)
            //        || (keihouTyuList != null && keihouTyuList.size() > 0)) {
            if (makerOpenList != null && makerOpenList.size() > 0) {
            //CWK2-0103MA 修正終了
                String msgId = (checkCount > 1) ? MAKER_ALARM_WARNING_MULTI : MAKER_ALARM_WARNING_SINGLE;
                // CWK2-0108PT2 修正開始
//                // メーカ公開チェック
//                // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正開始
////                BaseDialog dialog = BaseDialog.createDialog(this,
////                        getFunctionName(),
////                        DATE_FORMAT.format(new Date()),
////                        DialogConstants.BUTTON_KIND_YESNO,
////                        DialogConstants.MESSAGE_KIND_QUESTION,
////                        msgId);
//                BaseDialog dialog = BaseDialog.createDialog(this,
//                                                            getFunctionName(),
//                                                            null,
//                                                            DialogConstants.BUTTON_KIND_YESNO,
//                                                            DialogConstants.MESSAGE_KIND_QUESTION,
//                                                            msgId);
//                // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正終了
//                // ダイアログを表示します。
//                dialogType = reqSbt;
//                dialogKind = DIALOG_KIND_MAKER;
//                dialog.showDialog();
                // ダイアログ種別をメーカ公開確認ダイアログ（対応完了）に設定
                dialogKind = DIALOG_KIND_MAKER_END;
                // 確認ダイアログを表示
                showQuestionDialog(msgId, null);
                // CWK2-0108PT2 修正終了
            } else {
                // CWK2-0108PT2 修正開始
//                // 対応完了の場合
//                sendRequestToSever(SupportInfoReqBO.REQ_SBT_TAIOU_END);
                sendRequestToSever(true);
                // CWK2-0108PT2 修正終了
            }
        }
    }

    /**
     * <p>[概 要] サーバへの送信をを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param isSupportEnd 対応完了かどうかを示します
     */
    // CWK2-0108PT2 修正開始
//    private void sendRequestToSever(int reqSbt) {
    private void sendRequestToSever(boolean isSupportEnd) {
    // CWK2-0108PT2 修正終了
        if (menuCount == 0 && this.isDisplayable() && this.isEnabled()) {
            if (setDisplayOn(true)) {
                return;
            }
            // タイマータスクをクリアします。
            stop();
            // 再表示ボタン不活性
            if (reviewButton != null) {
                reviewButton.setEnabled(false);
            }

            // 更新処理を非同期で行うスレッド
            SupportInfoListExecThread thrd = new SupportInfoListExecThread(this, reqBO);
            thrd.start();

            // 対応完了の場合
            // CWK2-0108PT2 修正開始
//            if (reqSbt == SupportInfoReqBO.REQ_SBT_TAIOU_END) {
            if (isSupportEnd) {
            // CWK2-0108PT2 修正終了
                CacheObject co = CacheObject.getInstance();
                co.setAttribute(TAIOU_END_BO, endInfoCp);
            }
        }
    }

    /**
     * <p>[概 要] 対応完了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param endInfCP 対応完了者情報
     */
    public void inputSupportEndInfoCallBack(SupportEndCP endInfCP) {
        endInfoCp = endInfCP;
        taiouUpdate(SupportInfoReqBO.REQ_SBT_TAIOU_END);
    }

    /**
     * <p>[概 要] 記事等一括更新処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kijiMap 記事等設定情報
     */
    public void settingBlackoutCallBack(Map kijiMap) {
        kijiInfoMap = kijiMap;
        taiouUpdate(SupportInfoReqBO.REQ_SBT_TAIOU_KIJI);
    }

    /**
     * <p>[概 要] 対応情報変更（ＢＬ[監視対象外]）画面を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param supportInfoSearchResultBO 検索情報検索結果
     */
    private void showScBlMonitorOutTarget1CL(SupportBasicOutputBO supportInfoSearchResultBO) {
        // CWK2-0019FC 修正開始
//        ScBlMonitorOutTarget1CL scBlMonitorOutTarget1CL = new ScBlMonitorOutTarget1CL();
        // CWK2-0019FC 修正終了

        SupportEntryCP param = new SupportEntryCP();
        param.setGamenId(this.getFunctionId());
        param.setTaiouId(supportInfoSearchResultBO.getTaiouId());
        param.setOpcSbtCd(supportInfoSearchResultBO.getOpssbtCd());

        // CWK2-0019FC 追加開始
        ScBlMonitorOutTarget1CL scBlMonitorOutTarget1CL = null;
        try {
            scBlMonitorOutTarget1CL = (ScBlMonitorOutTarget1CL)FrameFactory.createOrDialog(
                    this,
                    ScBlMonitorOutTarget1CL.class,
                    param);
        } catch (AlreadyCreatedException e1) {
            // 他で既に開かれている。
            return;
        } catch (TransitionException e1) {
            // ログ出力、ダイアログ表示は共通部品で実施。
            return;
        }
        // CWK2-0019FC 追加終了
        scBlMonitorOutTarget1CL.receiveParameter(this, param);
        scBlMonitorOutTarget1CL.setVisible(true);
    }

    /**
     * <p>[概 要] 対応情報変更(ＢＬ・業拡[監視対象])画面を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param supportInfoSearchResultBO 検索情報検索結果
     */
    private void showScBlExbizMonitorTarget1CL(SupportBasicOutputBO supportInfoSearchResultBO) {
        // CWK2-0019FC 修正開始
//        ScBlExbizMonitorTarget1CL scBlExbizMonitorTarget1CL = new ScBlExbizMonitorTarget1CL();
        // CWK2-0019FC 修正終了

        SupportEntryCP param = new SupportEntryCP();
        param.setGamenId(this.getFunctionId());
        param.setTaiouId(supportInfoSearchResultBO.getTaiouId());
        param.setOpcSbtCd(supportInfoSearchResultBO.getOpssbtCd());

        // CWK2-0019FC 追加開始
        ScBlExbizMonitorTarget1CL scBlExbizMonitorTarget1CL = null;
        try {
            scBlExbizMonitorTarget1CL = (ScBlExbizMonitorTarget1CL)FrameFactory.createOrDialog(
                    this,
                    ScBlExbizMonitorTarget1CL.class,
                    param);
        } catch (AlreadyCreatedException e1) {
            // 他で既に開かれている。
            return;
        } catch (TransitionException e1) {
            // ログ出力、ダイアログ表示は共通部品で実施。
            return;
        }
        // CWK2-0019FC 追加終了
        scBlExbizMonitorTarget1CL.receiveParameter(this, param);
        scBlExbizMonitorTarget1CL.setVisible(true);
    }

    /**
     * <p>[概 要] 対応情報変更(業拡[監視対象外])画面を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param supportInfoSearchResultBO 検索情報検索結果
     */
    private void showScExbizMonitorOutTarget1CL(SupportBasicOutputBO supportInfoSearchResultBO) {
        // CWK2-0019FC 修正開始
//        ScExbizMonitorOutTarget1CL scExbizMonitorOutTarget1CL = new ScExbizMonitorOutTarget1CL();
        // CWK2-0019FC 修正終了

        SupportEntryCP param = new SupportEntryCP();
        param.setGamenId(this.getFunctionId());
        param.setTaiouId(supportInfoSearchResultBO.getTaiouId());
        param.setOpcSbtCd(supportInfoSearchResultBO.getOpssbtCd());

        // CWK2-0019FC 追加開始
        ScExbizMonitorOutTarget1CL scExbizMonitorOutTarget1CL = null;
        try {
            scExbizMonitorOutTarget1CL = (ScExbizMonitorOutTarget1CL)FrameFactory.createOrDialog(
                    this,
                    ScExbizMonitorOutTarget1CL.class,
                    param);
        } catch (AlreadyCreatedException e1) {
            // 他で既に開かれている。
            return;
        } catch (TransitionException e1) {
            // ログ出力、ダイアログ表示は共通部品で実施。
            return;
        }
        // CWK2-0019FC 追加終了
        scExbizMonitorOutTarget1CL.receiveParameter(this, param);
        scExbizMonitorOutTarget1CL.setVisible(true);
    }

    /**
     * <p>[概 要] ＦＤＣメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/09/01 v4-3-3 削除。</p>
     * @return ＦＤＣメニューアイテム
     */
    //protected BaseMenuItem getFdcMenuItem() {
    //    if (fdcMenuItem == null) {
    //        fdcMenuItem = new BaseMenuItem();
    //        fdcMenuItem.setText("ＦＤＣ");
    //        fdcMenuItem.addActionListener(new java.awt.event.ActionListener() {
    //            public void actionPerformed(java.awt.event.ActionEvent e) {
    //                // 表示されているテーブルです。
    //                BaseSupportInfoListTable viewTable = getViewTable();
    //                List checked = viewTable.getCheckBoList();
    //                if (checked.size() == 1) {
    //                    SupportBasicOutputBO supportInfoSearchResultBO =
    //                                        (SupportBasicOutputBO) checked.get(0);
    //                    showTroubleCardListCL(supportInfoSearchResultBO); // 故障カード一覧画面起動
    //                }
    //            }
    //        });
    //    }
    //    return fdcMenuItem;
    //}

    /**
     * <p>[概 要] 故障カード一覧画面を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/09/01 v4-3-3 削除。</p>
     * @param supportInfoSearchResultBO 検索結果
     */
    //private void showTroubleCardListCL(SupportBasicOutputBO supportInfoSearchResultBO) {
    //
    //    // 次フレーム
    //    TroubleCardListCL nextFrame = new TroubleCardListCL();
    //
    //    // 画面間パラメータを作成
    //    TroubleCardListCP param = new TroubleCardListCP();
    //    // 東西OPC識別CD
    //    param.setOpcSbtCd(supportInfoSearchResultBO.getOpssbtCd());
    //    // 対応基本ID
    //    param.setTaiouId(supportInfoSearchResultBO.getTaiouId());
    //    // 対応基本番号
    //    param.setTaiouNo(supportInfoSearchResultBO.getTaiouNo());
    //    // ブロック支店CD
    //    param.setSitenCd(supportInfoSearchResultBO.getSitenCd());
    //    // エリア
    //    param.setArea(supportInfoSearchResultBO.getSitenNm());
    //    // 県域支店CD
    //    param.setEigyoCd(supportInfoSearchResultBO.getEigyoCd());
    //    // 県域名称
    //    param.setKeniki(supportInfoSearchResultBO.getEigyoNm());
    //    // サービスセンタCD
    //    param.setScCd(supportInfoSearchResultBO.getScCd());
    //    // サービスセンタ名称
    //    param.setSc(supportInfoSearchResultBO.getScNm());
    //    // ビルID
    //    param.setBillId(supportInfoSearchResultBO.getBillId());
    //    // ビル名称
    //    //CWK2-0019PT2 修正開始
    //    //param.setBill(supportInfoSearchResultBO.getBillTaNm());
    //    param.setBill(
    //            StringUtil.ltrim(supportInfoSearchResultBO.getBlrankNm() + supportInfoSearchResultBO.getBillTaNm()));
    //    //CWK2-0019PT2 修正終了
    //    // フロアCD
    //    param.setFloorCd(supportInfoSearchResultBO.getFloorCd());
    //    // フロア
    //    param.setFloor(supportInfoSearchResultBO.getFloorTaNm());
    //    // 監視装置ＩＤ
    //    param.setKanshiSetubiId(supportInfoSearchResultBO.getSotiId());
    //    // 情報種別CD
    //    param.setJohosbtCd(supportInfoSearchResultBO.getJohosbtCd());
    //
    //    // 設備
    //    param.setSetubi(StringUtil.toEmptyString(supportInfoSearchResultBO.getTaiouSotNm())
    //                    + " "
    //                    + StringUtil.toEmptyString(supportInfoSearchResultBO.getSotNm2()));
    //    // 号器
    //    param.setGoki(supportInfoSearchResultBO.getGoki());
    //    // 対応装置種別CD
    //    param.setTaiouSotiSbtCd(supportInfoSearchResultBO.getTaiouSotisbtCd());
    //    // 起動モード
    //    param.setFdcKidoFlg(TroubleCardListCP.FDC_KIDO_FLG_UPD);
    //
    //    // 故障カード一覧画面へ遷移します。
    //    nextFrame.receiveParameter(this, param);
    //    nextFrame.setVisible(true);
    //}

    /**
     * <p>[概 要] メーカ公開メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ公開メニューアイテム
     */
    protected BaseMenuItem getMakerOpenMenuItem() {
        if (makerOpenMenuItem == null) {
            makerOpenMenuItem = new BaseMenuItem();
            makerOpenMenuItem.setText("メーカ公開");
            makerOpenMenuItem.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    // 表示されているテーブルです。
                    BaseSupportInfoListTable viewTable = getViewTable();
                    List checked = viewTable.getCheckBoList();
                    if (checked.size() == 1) {
                        SupportBasicOutputBO supportInfoSearchResultBO =
                                            (SupportBasicOutputBO) checked.get(0);
                        showMakerOpenSetupListCL(supportInfoSearchResultBO);
                    }
                }
            });
        }
        return makerOpenMenuItem;
    }

    /**
     * <p>[概 要] メーカ公開一覧画面を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param supportInfoSearchResultBO 対応情報検索結果
     */
    private void showMakerOpenSetupListCL(SupportBasicOutputBO supportInfoSearchResultBO) {

        // 次フレーム
        MakerOpenSetupListCL nextFrame = new MakerOpenSetupListCL();

        // 画面間パラメータを設定
        MakerOpenSetupListCP param = new MakerOpenSetupListCP();
        // 東西OPC識別CD
        param.setOpcSbtCd(supportInfoSearchResultBO.getOpssbtCd());
        // ブロック支店CD
        param.setSitenCd(supportInfoSearchResultBO.getSitenCd());
        // エリア
        param.setArea(supportInfoSearchResultBO.getSitenNm());
        // 県域支店CD
        param.setEigyoCd(supportInfoSearchResultBO.getEigyoCd());
        // 県域
        param.setKeniki(supportInfoSearchResultBO.getEigyoNm());
        // サービスセンタCD
        param.setScCd(supportInfoSearchResultBO.getScCd());
        // サービスセンタ
        param.setSc(supportInfoSearchResultBO.getScNm());
        // ビルID
        param.setBillId(supportInfoSearchResultBO.getBillId());
        // ビル
        //CWK2-0019PT2 修正開始
        //param.setBill(supportInfoSearchResultBO.getBillTaNm());
        param.setBill(
                StringUtil.ltrim(supportInfoSearchResultBO.getBlrankNm() + supportInfoSearchResultBO.getBillTaNm()));
        //CWK2-0019PT2 修正終了
        // フロアCD
        param.setFloorCd(supportInfoSearchResultBO.getFloorCd());
        // フロア
        param.setFloor(supportInfoSearchResultBO.getFloorTaNm());
        // 監視設備ＩＤ
        param.setKanshiSetubiId(supportInfoSearchResultBO.getSotiId());
        // 設備
        param.setSetubi(StringUtil.toEmptyString(supportInfoSearchResultBO.getTaiouSotNm())
                        + " "
                        + StringUtil.toEmptyString(supportInfoSearchResultBO.getSotNm2()));
        // 号器
        param.setGoki(supportInfoSearchResultBO.getGoki());
        // 対応基本ID
        param.setTaiouId(supportInfoSearchResultBO.getTaiouId());
        // 対応基本番号
        param.setTaiouNo(supportInfoSearchResultBO.getTaiouNo());
        // 対応装置種別CD
        param.setTaiouSotiSbtCd(supportInfoSearchResultBO.getTaiouSotisbtCd());
        // 起動モード
        param.setKidoMode(MakerOpenSetupListCP.KIDO_FLG_UPD);

        // メーカ公開画面へ遷移します。
        nextFrame.receiveParameter(this, param);
        nextFrame.setVisible(true);
    }

    /**
     * <p>[概 要] 記事等一括設定メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 記事等一括設定メニューアイテム
     */
    protected BaseMenuItem getKijiMenuItem() {
        if (kijiMenuItem == null) {
            kijiMenuItem = new BaseMenuItem();
            kijiMenuItem.setText("記事等一括設定");
            kijiMenuItem.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    // 表示されているテーブルです。
                    BaseSupportInfoListTable viewTable = getViewTable();
                    List dataList = viewTable.getCheckBoList();
                    // 激甚フラグチェック
                    if (isGekijin(dataList)) {
                        // CWK2-0108PT2 修正開始
//                        showGekijinDialog();
                        // エラーダイアログを表示
                        showErrorDialog(SEVERE_DESTRUCTION_ERROR);
                        // CWK2-0108PT2 修正終了
                        return;
                    }
                    // CWK2-0062 SP,CWK2-0065 SP,CWK2-0066 SP 追加開始
                    if (!checkUpperLimitValue(dataList)) {
                        // CWK2-0108PT2 修正開始
//                        showLimitErrorDialog();
                        // 複数行選択の上限値を取得
                        String selectUpperLimit = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
                        if (selectUpperLimit == null) {
                            selectUpperLimit = String.valueOf(DEFAULT_SELECT_UPPER_LIMIT);
                        }

                        // 警告ダイアログを表示
                        showWarningDialog(SELECT_UPPER_LIMIT_ERROR, new String[]{selectUpperLimit});
                        // CWK2-0108PT2 修正終了
                        return;
                    }
                    // CWK2-0062 SP,CWK2-0065 SP,CWK2-0066 SP 追加終了
                    showTeidenDialog();
                }
            });
        }
        return kijiMenuItem;
    }

    /**
     * <p>[概 要] 激甚フラグチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西OPC識別コード
     * @param dialogFlg ダイアログ表示フラグ
     * @return チェック結果
     */
    private boolean isGekijin(int opcSbtCd, boolean dialogFlg) {
        if ((opcSbtCd == OpsSbtCdConstants.EAST
            && ClientCommonInfo.getInstance().getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)
            || (opcSbtCd == OpsSbtCdConstants.WEST
                && ClientCommonInfo.getInstance().getWestOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)) {
            if (dialogFlg) {
                // CWK2-0108PT2 修正開始
//                showGekijinDialog();
                // エラーダイアログを表示
                showErrorDialog(SEVERE_DESTRUCTION_ERROR);
                // CWK2-0108PT2 修正終了
            }
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 激甚フラグチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西OPC識別コード
     * @return チェック結果
     */
    private boolean isGekijin(int opcSbtCd) {
        return isGekijin(opcSbtCd, true);
    }

    /**
     * <p>[概 要] 激甚フラグチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataList 選択リスト
     * @return チェック結果
     */
    private boolean isGekijin(List dataList) {
        boolean isExistWest = false;
        boolean isExistEast = false;
        boolean isGekijin = true;
        if (dataList != null && dataList.size() > 0) {
            for (int i = 0; i < dataList.size(); i++) {
                SupportBasicOutputBO basicBo =
                    (SupportBasicOutputBO) dataList.get(i);
                int opcSbtCd = basicBo.getOpssbtCd();
                if (opcSbtCd == OpsSbtCdConstants.WEST) {
                    isExistWest = true;
                } else {
                    isExistEast = true;
                }
                if (isExistWest && isExistEast) {
                    break;
                }
            }
            if (isExistWest) {
                isGekijin =  isGekijin && isGekijin(OpsSbtCdConstants.WEST, false);
            }
            if (isExistEast) {
                isGekijin =  isGekijin && isGekijin(OpsSbtCdConstants.EAST, false);
            }
            return isGekijin;
        } else {
            return false;
        }
    }

    /**
     * <p>[概 要] 激甚チェックダイアログの表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0108PT2 対応により削除。</p>
     */
//    private void showGekijinDialog() {
//        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正開始
////        BaseDialog dialog = BaseDialog.createDialog(this,
////                this.getTitle(),
////                DATE_FORMAT.format(new Date()),
////                DialogConstants.BUTTON_KIND_OK,
////                DialogConstants.MESSAGE_KIND_ERROR,
////                "CZ00116");
//        BaseDialog dialog = BaseDialog.createDialog(this,
//                                                    this.getTitle(),
//                                                    null,
//                                                    DialogConstants.BUTTON_KIND_OK,
//                                                    DialogConstants.MESSAGE_KIND_ERROR,
//                                                    "CZ00116");
//        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正終了
//        // ダイアログを表示します。
//        dialog.showDialog();
//    }

    /**
     * <p>[概 要] 上限値チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0062 SP,CWK2-0065 SP,CWK2-0066 SP 対応により追加。</p>
     * @param dataList 選択リスト
     * @return チェック結果
     */
    private boolean checkUpperLimitValue(List dataList) {

        int selection = dataList.size();

        // 上限値のデフォルト値
        int limit = DEFAULT_SELECT_UPPER_LIMIT;
        // 選択数の上限値を取得
        String str = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
        if (str != null) {
            limit = Integer.parseInt(str);
        }

        if (MHH.isDebug()) {
            MHH.debug("選択数 = " + selection);
            MHH.debug("選択数の上限値 = " + limit);
        }

        // 選択数が上限値を超えた場合
        if (selection > limit) {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 上限値エラーの警告ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0062 SP,CWK2-0065 SP,CWK2-0066 SP 対応により追加。
     *            CWK2-0108PT2 対応により削除。</p>
     */
//    private void showLimitErrorDialog() {
//
//        // 選択数の上限値を取得
//        String limit = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
//        if (limit == null) {
//            limit = String.valueOf(DEFAULT_SELECT_UPPER_LIMIT);
//        }
//
//        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正開始
////        BaseDialog dialog = BaseDialog.createDialog(this,
////                this.getTitle(),
////                DATE_FORMAT.format(new Date()),
////                DialogConstants.BUTTON_KIND_OK,
////                DialogConstants.MESSAGE_KIND_WARNING,
////                SELECT_UPPER_LIMIT_ERROR,
////                new String[]{limit});
//        // ダイアログを生成
//        BaseDialog dialog = BaseDialog.createDialog(this,
//                                                    this.getTitle(),
//                                                    null,
//                                                    DialogConstants.BUTTON_KIND_OK,
//                                                    DialogConstants.MESSAGE_KIND_WARNING,
//                                                    SELECT_UPPER_LIMIT_ERROR,
//                                                    new String[]{limit});
//        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正終了
//
//        // ダイアログを表示
//        dialog.showDialog();
//    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0108PT2 対応により追加。</p>
     * @param newMessageId メッセージ ID
     * @param newException 処理異常ログの出力原因となった例外
     */
    private void writeFatalErrorLog(String newMessageId, Exception newException) {

        // システム異常ログを出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(this.getTitle());
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(newMessageId);
        logHelper.setException(newException);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 確認ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0108PT2 対応により追加。</p>
     * @param newMessageId メッセージ ID
     * @param newMessageValues メッセージに埋め込む文字列
     */
    private void showQuestionDialog(String newMessageId, String[] newMessageValues) {

        BaseDialog dialog;

        if (newMessageValues == null) {

            dialog = BaseDialog.createDialog(this,
                                             this.getTitle(),
                                             null,
                                             DialogConstants.BUTTON_KIND_YESNO,
                                             DialogConstants.MESSAGE_KIND_QUESTION,
                                             newMessageId);
        } else {

            dialog = BaseDialog.createDialog(this,
                                             this.getTitle(),
                                             null,
                                             DialogConstants.BUTTON_KIND_YESNO,
                                             DialogConstants.MESSAGE_KIND_QUESTION,
                                             newMessageId,
                                             newMessageValues);
        }

        dialog.showDialog();
    }

    /**
     * <p>[概 要] 確認ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-50 追加。</p>
     */
    private void showScDialog() {

        BaseDialog dialog = BaseDialog.createDialog(this,
                this.getTitle(),
                null,
                DialogConstants.BUTTON_KIND_OKCANCEL,
                DialogConstants.MESSAGE_KIND_QUESTION,
                AbstractSupportInfoListCL.MESSAGE_ID_SCSAIHIKITSUGI);
        dialog.showDialog();
    }

    /**
     * <p>[概 要] 警告ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0108PT2 対応により追加。</p>
     * @param newMessageId メッセージ ID
     * @param newMessageValues メッセージに埋め込む文字列
     */
    private void showWarningDialog(String newMessageId, String[] newMessageValues) {

        BaseDialog dialog;

        if (newMessageValues == null) {

            dialog = BaseDialog.createDialog(this,
                                             this.getTitle(),
                                             null,
                                             DialogConstants.BUTTON_KIND_OK,
                                             DialogConstants.MESSAGE_KIND_WARNING,
                                             newMessageId);
        } else {

            dialog = BaseDialog.createDialog(this,
                                             this.getTitle(),
                                             null,
                                             DialogConstants.BUTTON_KIND_OK,
                                             DialogConstants.MESSAGE_KIND_WARNING,
                                             newMessageId,
                                             newMessageValues);
        }

        dialog.showDialog();
    }

    /**
     * <p>[概 要] エラーダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0108PT2 対応により追加。</p>
     * @param newMessageId メッセージ ID
     */
    private void showErrorDialog(String newMessageId) {

        // ダイアログを生成
        BaseDialog dialog = BaseDialog.createDialog(this,
                                                    this.getTitle(),
                                                    null,
                                                    DialogConstants.BUTTON_KIND_OK,
                                                    DialogConstants.MESSAGE_KIND_ERROR,
                                                    newMessageId);

        // ダイアログを表示
        dialog.showDialog();
    }

    /**
     * <p>[概 要] アラームメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] v3_2-35 削除</p>
     * @return アラームメニューアイテム
     */
    //protected BaseMenuItem getAlarmMenuItem() {
    //    if (alarmMenuItem == null) {
    //        alarmMenuItem = new BaseMenuItem();
    //        alarmMenuItem.setText("アラーム");
    //        alarmMenuItem.addActionListener(new java.awt.event.ActionListener() {
    //            public void actionPerformed(java.awt.event.ActionEvent e) {
    //                // 表示されているテーブルです。
    //                BaseSupportInfoListTable viewTable = getViewTable();
    //                List checked = viewTable.getCheckBoList();
    //                for (Iterator it = checked.iterator(); it.hasNext();) {
    //                    SupportBasicOutputBO supportInfoSearchResultBO = (SupportBasicOutputBO) it.next();
    //                    showAlarmSetupListCL(supportInfoSearchResultBO); // アラーム設定一覧画面を起動
    //                }
    //            }
    //        });
    //    }
    //    return alarmMenuItem;
    //}

    /**
     * <p>[概 要] アラーム設定一覧画面を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param supportInfoSearchResultBO 検索情報検索結果
     */
    protected void showAlarmSetupListCL(SupportBasicOutputBO supportInfoSearchResultBO) {

        // 次フレーム
        // CWK2-0019FC 修正開始
//        AlarmSetupListCL nextFrame = new AlarmSetupListCL();
        // CWK2-0019FC 修正終了

        // 画面間パラメータを作成
        AlarmSetParamCP param = new AlarmSetParamCP();
        // 東西OPC識別コード
        param.setWeOpcFlg(supportInfoSearchResultBO.getOpssbtCd());
        // ブロック支店コード
        param.setSitenCd(supportInfoSearchResultBO.getSitenCd());
        // エリア
        param.setSitenNm(supportInfoSearchResultBO.getSitenNm());
        // 県域支店コード
        param.setEigyoCd(supportInfoSearchResultBO.getEigyoCd());
        // 県域
        param.setEigyoNm(supportInfoSearchResultBO.getEigyoNm());
        // サービスセンターコード
        param.setScCd(supportInfoSearchResultBO.getScCd());
        // サービスセンタ
        param.setScNm(supportInfoSearchResultBO.getScNm());
        // ビルID
        param.setBillId(supportInfoSearchResultBO.getBillId());

        // ビル
        param.setBillNm(supportInfoSearchResultBO.getBillTaNm());

        // ビルランク
        param.setBilRank(supportInfoSearchResultBO.getBlrankNm());

        // フロア
        param.setFloorNm(supportInfoSearchResultBO.getFloorTaNm());
        // 監視設備ＩＤ
        param.setSotiId(supportInfoSearchResultBO.getSotiId());

        // 設備
        param.setSotiNm(StringUtil.toEmptyString(supportInfoSearchResultBO.getTaiouSotNm())
                        + " "
                        + StringUtil.toEmptyString(supportInfoSearchResultBO.getSotNm2()));
        // 号器
        param.setGoki(supportInfoSearchResultBO.getGoki());
        // 資産管理会社CD
        param.setSisnkaiCd(supportInfoSearchResultBO.getSisnkaiSotaCd());
        // 資産管理会社
        param.setSisnkaiNm(supportInfoSearchResultBO.getSisnkaiNm());
        // 対応基本ID
        param.setTaiouId(supportInfoSearchResultBO.getTaiouId());
        // 対応番号
        param.setTaiouNo(supportInfoSearchResultBO.getTaiouNo());

        // CWK2-0019FC 追加開始
        AlarmSetupListCL nextFrame = null;
        try {
            nextFrame = (AlarmSetupListCL)FrameFactory.createOrDialog(
                    this,
                    AlarmSetupListCL.class,
                    param);
        } catch (AlreadyCreatedException e1) {
            // 他で既に開かれている。
            return;
        } catch (TransitionException e1) {
            // ログ出力、ダイアログ表示は共通部品で実施。
            return;
        }
        // CWK2-0019FC 追加終了

        //アラーム設定一覧画面へ遷移します。
        nextFrame.receiveParameter(this, param);
        nextFrame.setVisible(true);
    }

    /**
     * <p>[概 要] ＳＣ再引継ぎメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-50追加。</p>
     * @return ＳＣ再引継ぎメニューアイテム
     */
    protected BaseMenuItem getSCHikitsugiMenuItem() {
        if (scHikitsugiMenuItem == null) {
            scHikitsugiMenuItem = new BaseMenuItem();
            scHikitsugiMenuItem.setText("ＳＣ再引継ぎ");
            scHikitsugiMenuItem.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    // 表示されているテーブルです。
                    BaseSupportInfoListTable viewTable = getViewTable();
                    List checked = viewTable.getCheckBoList();
                    // 激甚フラグチェック
                    if (isGekijin(checked)) {
                        // エラーダイアログを表示
                        showErrorDialog(SEVERE_DESTRUCTION_ERROR);
                        return;
                    }
                    if (!checkUpperLimitValue(checked)) {
                        // 複数行選択の上限値を取得
                        String selectUpperLimit = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
                        if (selectUpperLimit == null) {
                            selectUpperLimit = String.valueOf(DEFAULT_SELECT_UPPER_LIMIT);
                        }

                        // 警告ダイアログを表示
                        showWarningDialog(SELECT_UPPER_LIMIT_ERROR, new String[]{selectUpperLimit});
                        return;
                    }
                    if (checked.size() > 0) {
                        // ダイアログ種別をＳＣ再引継ぎダイアログに設定
                        dialogKind = DIALOG_KIND_SCHIKITSUGI;
                        // 確認ダイアログを表示
                        showScDialog();
                    }
                }
            });
        }
        return scHikitsugiMenuItem;
    }

    /**
     * <p>[概 要] 検索メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索メニューアイテム
     */
    protected BaseMenuItem getSearchMenuItem() {
        if (searchMenuItem == null) {
            searchMenuItem = new BaseMenuItem();
            searchMenuItem.setText("検索");
            searchMenuItem.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    // 表示されているテーブルです。
                    BaseSupportInfoListTable viewTable = getViewTable();
                    // 対応検索条件設定画面を起動
                    List checked = viewTable.getCheckBoList();
                    SupportBasicOutputBO supportInfoSearchResultBO = null;
                    if (checked.size() == 1) {
                        supportInfoSearchResultBO = (SupportBasicOutputBO) checked.get(0);
                    }
                    showSupportInfoSearchCondSetupCL(supportInfoSearchResultBO);
                }
            });
        }
        return searchMenuItem;
    }

    /**
     * <p>[概 要] 再検索メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 再検索メニューアイテム
     */
    protected BaseMenuItem getResearchMenuItem() {
        if (researchMenuItem == null) {
            researchMenuItem = new BaseMenuItem();
            researchMenuItem.setText("再検索");
            researchMenuItem.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    redoSupportInfoSearchCondSetupCL();
                }
            });
        }
        return researchMenuItem;
    }

    /**
     * <p>[概 要] 対応検索条件設定画面を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void redoSupportInfoSearchCondSetupCL() {
        // 対応状況検索条件設定画面のロックを解除します。
        SupportInfoSearchCondSetupCL.getInstance().setEnabled(true);
        SupportInfoSearchCondSetupCL.getInstance().toFront();
        // 自分画面を消去します
        closeActionPerformed();
    }

    /**
     * <p>[概 要] 監視エリア外対応メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem
     */
    protected BaseMenuItem getKansiGaiMenuItem() {
        if (kansiGaiMenuItem == null) {
            kansiGaiMenuItem = new BaseMenuItem();
            kansiGaiMenuItem.setText("監視エリア外対応");
            kansiGaiMenuItem.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    showMonitorOutAreaMainSupportInfoListCL();
                }
            });
        }
        return kansiGaiMenuItem;
    }

    /**
     * <p>[概 要] 監視エリア外対応画面を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void showMonitorOutAreaMainSupportInfoListCL() {
        // IV-V1-2-1 削除行
        //MonitorOutAreaMainSupportInfoListCL monitorOutAreaMainSupportInfoListCL =
            //MonitorOutAreaMainSupportInfoListCL.getInstance();
        // パラメータは不要
        // IV-V1-2-1 削除行
        // monitorOutAreaMainSupportInfoListCL.setVisible(true);
    }

    /**
     * <p>[概 要] 対応検索条件設定画面を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 対応情報検索結果
     */
    protected void showSupportInfoSearchCondSetupCL(SupportBasicOutputBO bo) {

        // 次画面
        SupportInfoSearchCondSetupCL nextFrame = SupportInfoSearchCondSetupCL.getInstance();

        // 画面間パラメータ
        SupportInfoSearchCondSetupCP cp = null;
        if (bo != null) {
            cp = new SupportInfoSearchCondSetupCP();
            cp.setJohokbnCd(bo.getJohokbnCd()); // 情報区分CD
            cp.setSitenCd(bo.getSitenCd()); // ブロック支店CD
            cp.setSitenNm(bo.getSitenNm()); // ブロック支店名称
            cp.setEigyoCd(bo.getEigyoCd());    // 県域支店CD
            cp.setEigyoNm(bo.getEigyoNm());    // 県域支店名称
            cp.setScCd(bo.getScCd());   // サービスセンタCD
            cp.setScNm(bo.getScNm());   // サービスセンタ名称
            cp.setBillId(bo.getBillId());   // ビルID
            cp.setBillTaNm(bo.getBillTaNm());   // ビル名称（混在）
            cp.setFloorCd(bo.getFloorCd()); // 設置フロアCD
            cp.setFloorTaNm(bo.getFloorTaNm()); // 設置フロア名称（混在）
            cp.setTaiouSotisbtCd(bo.getTaiouSotisbtCd());   // 対応装置種別CD
            cp.setSotiId(bo.getSotiId());   // 監視装置ID
            cp.setTaiouSotNm(bo.getTaiouSotNm());   // 対応装置名称
            cp.setSotNm2(bo.getSotNm2());   // 監視装置名称（個別I)
            cp.setGoki(bo.getGoki());   // 号器
            cp.setSisnkaiSotaCd(bo.getSisnkaiSotaCd()); // 資産管理会社（装置・混在）
            cp.setSisnkaiNm(bo.getSisnkaiTaNm()); // 資産管理会社名称（設備）
            cp.setSisnjgshCd(bo.getSisnjgshCd());   // 資産管理会社事業所CD
            cp.setSisnjgshNm(bo.getSisnjgshNm());   // 資産管理事業所名称（設備）
            cp.setOpcSbtCd(bo.getOpssbtCd());       // OPC種別CD
        }
        // 画面間パラメータを渡す。
        nextFrame.receiveParameter(this, cp);
        nextFrame.setVisible(true);
    }

    /**
     * <p>[概 要] 一括設定ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void showTeidenDialog() {
        BlackoutNewsPackageDelivCP param = new BlackoutNewsPackageDelivCP();
        param.setSelectList(comboBO.getTeidenResultList());
        SettingBlackoutDialog dialog = new SettingBlackoutDialog(this, param);
        dialog.showDialog();
    }

    /**
     * <p>[概 要] 情報ポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報ポップアップメニュー
     */
    protected BasePopupMenu getInfoPopupMenu() {
        if (infoPopupMenu == null) {
            infoPopupMenu = new BasePopupMenu();
            infoPopupMenu.add(getTeikanSetubiMenuItem());
            infoPopupMenu.add(getTeikanBillMenuItem());
            infoPopupMenu.add(getEventHistoryMenuItem());
            infoPopupMenu.addPopupMenuListener(new PopupMenuListener() {
                public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                    menuCount++;
                }
                public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
                    menuCount--;
                }
                public void popupMenuCanceled(PopupMenuEvent e) {
                }
            });
        }
        return infoPopupMenu;
    }

    /**
     * <p>[概 要] 定間隔計測（設備）メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測（設備）メニューアイテム
     */
    protected BaseMenuItem getTeikanSetubiMenuItem() {
        if (teikanSetubiMenuItem == null) {
            teikanSetubiMenuItem = new BaseMenuItem();
            teikanSetubiMenuItem.setText("定間隔計測（設備）");
            teikanSetubiMenuItem.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    // 表示されているテーブルです。
                    BaseSupportInfoListTable viewTable = getViewTable();
                    List checked = viewTable.getCheckBoList();
                    for (Iterator it = checked.iterator(); it.hasNext();) {
                        SupportBasicOutputBO supportInfoSearchResultBO = (SupportBasicOutputBO) it.next();
                        showRegIntMeasDispCL(supportInfoSearchResultBO, OPEN_ORDER_TEIKAN_SETUBI);
                    }
                }
            });
        }
        return teikanSetubiMenuItem;
    }

    /**
     * <p>[概 要] 定間隔計測（ビル）メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測（ビル）メニューアイテム
     */
    protected BaseMenuItem getTeikanBillMenuItem() {
        if (teikanBillMenuItem == null) {
            teikanBillMenuItem = new BaseMenuItem();
            teikanBillMenuItem.setText("定間隔計測（ビル）");
            teikanBillMenuItem.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    // 表示されているテーブルです。
                    BaseSupportInfoListTable viewTable = getViewTable();
                    List checked = viewTable.getCheckBoList();
                    for (Iterator it = checked.iterator(); it.hasNext();) {
                        SupportBasicOutputBO supportInfoSearchResultBO = (SupportBasicOutputBO) it.next();
                        showRegIntMeasDispCL(supportInfoSearchResultBO, OPEN_ORDER_TEIKAN_BILL);
                    }
                }
            });
        }
        return teikanBillMenuItem;
    }

    /**
     * <p>[概 要] 定間隔計測表示画面を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 検索結果
     * @param kbn ビル／設備区分
     */
    private void showRegIntMeasDispCL(SupportBasicOutputBO bo, int kbn) {
        RegIntMeasDispCL nextFrame = new RegIntMeasDispCL();
        RegIntMeasDispCP param = new RegIntMeasDispCP();

        // 設備、ビルの判定
        if (kbn == OPEN_ORDER_TEIKAN_SETUBI) {
            // 定間隔計測表示（設備）の場合
            param.setType(RegIntMeasDispCP.TYPE_EQUIP);
            // 監視装置ID
            param.setSotiId(bo.getSotiId());

        } else {
            // 定間隔計測表示（ビル）の場合
            param.setType(RegIntMeasDispCP.TYPE_BILL);
        }

        // 東西OPC識別CD
        param.setOpssbtCd(bo.getOpssbtCd());

        // ブロック支店CD
        param.setSitenCd(bo.getSitenCd());

        // 県域支店CD
        param.setEigyoCd(bo.getEigyoCd());

        // サービスセンタCD
        param.setScCd(bo.getScCd());

        // ビルID
        param.setBillId(bo.getBillId());

        nextFrame.receiveParentParameter(param);
        nextFrame.displayRegIntMeasDisp();
        nextFrame.setVisible(true);
    }

    /**
     * <p>[概 要] イベント履歴メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベント履歴メニューアイテム
     */
    protected BaseMenuItem getEventHistoryMenuItem() {
        if (eventHistoryMenuItem == null) {
            eventHistoryMenuItem = new BaseMenuItem();
            eventHistoryMenuItem.setText("イベント履歴");
            eventHistoryMenuItem.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    // 表示されているテーブルです。
                    BaseSupportInfoListTable viewTable = getViewTable();
                    List checked = viewTable.getCheckBoList();
                    if (checked.size() == 1) {
                        SupportBasicOutputBO supportInfoSearchResultBO =
                            (SupportBasicOutputBO) checked.get(0);
                        showEventHistorySrchCL(supportInfoSearchResultBO);
                    } else {
                        showEventHistorySrchCL(new SupportBasicOutputBO());
                    }
                }
            });
        }
        return eventHistoryMenuItem;
    }

    /**
     * <p>[概 要] イベント履歴検索設定画面を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 検索結果
     */
    private void showEventHistorySrchCL(SupportBasicOutputBO bo) {

        EventHistorySrchCP param = new EventHistorySrchCP();
        // 東西OPC判別フラグ
        param.setWeOpcFlg(bo.getOpssbtCd());
        // ブロック支店CD
        param.setSitenCd(bo.getSitenCd());
        // 県域支店CD
        param.setEigyoCd(bo.getEigyoCd());
        // サービスセンタCD
        param.setScCd(bo.getScCd());
        // ビルID
        param.setBillId(bo.getBillId());
        // フロアCD
        param.setFloorCd(bo.getFloorCd());
        // 監視装置ID
        param.setSotiId(bo.getSotiId());
        // 資産管理会社CD
        param.setSisnkaiCd(bo.getSisnkaiSotaCd());
        // 資産管理事業所CD
        param.setSisnjgshCd(bo.getSisnjgshCd());
        // 装置群CD
        param.setSotignCd(bo.getSotignCd());

        // 画面フラグ
        param.setGamenFlg(EventHistorySrchCP.FROM_OTHERS);
        // 対応基本ID
        param.setTaiouId(bo.getTaiouId());

        doDisplayEventHistoryCL(param);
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
            // CWK2-0108PT2 修正開始
//            // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正開始
////            BaseDialog alarmDialog = BaseDialog.createDialog(this, this.getTitle(), DATE_FORMAT
////                    .format(new Date()), DialogConstants.BUTTON_KIND_OK,
////                    DialogConstants.MESSAGE_KIND_WARNING, msgId[0], new String[] {msgId[1]});
//            BaseDialog alarmDialog = BaseDialog.createDialog(this,
//                                                             this.getTitle(),
//                                                             null,
//                                                             DialogConstants.BUTTON_KIND_OK,
//                                                             DialogConstants.MESSAGE_KIND_WARNING,
//                                                             msgId[0],
//                                                             new String[] {msgId[1]});
//            // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正終了
//
//            // ダイアログを表示します。
//            alarmDialog.showDialog();
            // 警告ダイアログを表示
            showWarningDialog(msgId[0], new String[] {msgId[1]});
            // CWK2-0108PT2 修正終了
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
     * <p>[概 要] 代替手配ユニットメニューアイテムを返します。</p>
     * <p>[詳 細] 代替手配ユニット検索サポートでは外部システムURL起動処理の例外通知用インターフェイスを使用します。<br>
     *            そのため、当該メニューアイテムを使用するサブクラスではインターフェイスの実装が必要となります。<br>
     *            インターフェイスを実装していないサブクラスには空のメニューアイテムを返します。<br>
     *            代替手配ユニット検索サポートで使用するインターフェイス：IExternalSystemUrlCallBack</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/08/19 v4-3-2 追加</p>
     * @return 代替手配ユニットメニューアイテム
     */
    protected BaseMenuItem getTrblsupportMenuItem() {

        // インターフェイスを実装していない画面でない場合、代替手配ユニットメニューアイテムを返さない。(IV-V1-2-1 故障対応サポート→代替ユニット)
        if (this instanceof IExternalSystemUrlCallBack) {

            if (trblSupportMenuItem == null) {
                trblSupportMenuItem = new BaseMenuItem();
                // IV-V1-2-1 変更開始 
                // trblSupportMenuItem.setText("故障対応サポート");
                trblSupportMenuItem.setText("代替ユニット検索");
                // IV-V1-2-1 変更終了 
                //代替手配ユニットメニューアイテム押下時に処理を実行。(IV-V1-2-1 故障対応サポート→代替ユニット)
                trblSupportMenuItem.addActionListener(new java.awt.event.ActionListener() {
                    public void actionPerformed(java.awt.event.ActionEvent e) {


                        // 代替手配ユニットパラメータを取得。(IV-V1-2-1 故障対応サポート→代替ユニット)
                        ITrblSupportCP itrblSupportCP = getTrblSupportCP();

                        //例外及びエラー発生時の通知対象を設定。
                        IExternalSystemUrlCallBack callBack = itrblSupportCP
                                        .getExternalSystemUrlCallBack();

                        if (MHH.isDebug()) {
                            // IV-V1-2-1 変更開始
//                            MHH.debug("保守支援Web・故障対応サポート起動要求処理開始（他システム連携機能 Ｗｅｂ起動処理）");
                            MHH.debug("保守支援Web・代替ユニット検索サポート起動要求処理開始（他システム連携機能 Ｗｅｂ起動処理）");
                            // IV-V1-2-1 変更終了
                            MHH.debug("引継ぎ情報：監視装置ＩＤ（必須）は" + itrblSupportCP.getSotiId() + "です。");
                            // IV-V1-2-1 削除開始
                            // MHH.debug("引継ぎ情報：警報ＩＤ（任意）は" + itrblSupportCP.getKeihoId() + "です。");
                            // IV-V1-2-1 削除終了
                            MHH.debug("引継ぎ情報：対応基本情報に紐付く東西ＯＰＣ識別ＣＤ（必須）は" + itrblSupportCP.getOpssbtCd() + "です。");
                        }

                        try {
                            int code = SsoBrowserLauncher.launchTrblSupport(
                                itrblSupportCP.getSotiId(),
                                // IV-V1-2-1 変更開始
                                // 画面引渡パラメータから警報IDを削除
                                // itrblSupportCP.getKeihoId(),
                                NullValueConstants.LONG_NULL,
                                // IV-V1-2-1 変更終了
                                itrblSupportCP.getOpssbtCd());
                            if (callBack != null) {
                                // 返却されたコードを通知
                                callBack
                                    .callBackExternalSystemUrlCode(code);
                            }
                        } catch (Exception x) {
                            if (callBack != null) {
                                // 例外を通知
                                callBack
                                    .callBackExternalSystemUrlException(x);
                            }
                        }
                        if (MHH.isDebug()) {
                        // IV-V1-2-1 変更開始
                            // MHH.debug("保守支援Web・故障対応サポート起動要求処理終了（他システム連携機能 Ｗｅｂ起動処理）");
                            MHH.debug("保守支援Web・代替ユニット検索サポート起動要求処理終了（他システム連携機能 Ｗｅｂ起動処理）");
                        // IV-V1-2-1 変更終了
                        }
                    }
                });
            }
            return trblSupportMenuItem;
        }

        // インターフェイスを実装していないサブクラスから呼び出された場合には空のメニューアイテムを返す。
        if (trblSupportMenuItem == null) {
            trblSupportMenuItem = new BaseMenuItem();
        }
        return trblSupportMenuItem;
    }

    /**
     * <p>[概 要] 保守支援Web・代替ユニット検索パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/08/19 v4-3-2 追加</p>
     * @return 保守支援Web・代替ユニット検索引継ぎパラメータ
     */
    private ITrblSupportCP getTrblSupportCP() {

        TrblSupportCP trblSupportCP = new TrblSupportCP();

        // 表示されているテーブルから選択行の対応基本情報を取得。
        BaseSupportInfoListTable viewTable = getViewTable();
        List checked = viewTable.getCheckBoList();
        SupportBasicOutputBO supportInfoSearchResultBO =
                (SupportBasicOutputBO) checked.get(0);

        // 結果の呼び戻しを設定
        trblSupportCP.setExternalSystemUrlCallBack((IExternalSystemUrlCallBack) this);
        // 対応基本情報に紐付く監視装置ＩＤ
        trblSupportCP.setSotiId(supportInfoSearchResultBO.getSotiId());
        // 対応基本情報に紐付く警報ＩＤ
        // IV-V1-2-1 削除開始
        // trblSupportCP.setKeihoId(supportInfoSearchResultBO.getKeihoId());
        // IV-V1-2-1 削除終了
        // 対応基本情報に紐付く東西ＯＰＣ識別ＣＤ
        trblSupportCP.setOpssbtCd(supportInfoSearchResultBO.getOpssbtCd());

        return trblSupportCP;
    }

    /**
     * <p>[概 要] 印刷ポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 印刷ポップアップメニュー
     */
    protected BasePopupMenu getPrintPopupMenu() {
        if (printPopupMenu == null) {
            printPopupMenu = new BasePopupMenu();
            printPopupMenu.add(getBasicPrintAllMenuItem());
            printPopupMenu.add(getTaiouEventAllPrintMenuItem());
            printPopupMenu.add(getTaiouEventSelPrintMenuItem());
            printPopupMenu.addPopupMenuListener(new PopupMenuListener() {
                public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                    menuCount++;
                }
                public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
                    menuCount--;
                }
                public void popupMenuCanceled(PopupMenuEvent e) {
                }
            });
        }
        return printPopupMenu;
    }

    /**
     * <p>[概 要] 基本情報印刷（一括）メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 基本情報印刷（一括）メニューアイテム
     */
    protected BaseMenuItem getBasicPrintAllMenuItem() {
        if (basicPrintAllMenuItem == null) {
            basicPrintAllMenuItem = new BaseMenuItem();
            basicPrintAllMenuItem.setText("基本情報印刷（一括）");
            // CWK2-0108PT2 修正開始
//            basicPrintAllMenuItem.addActionListener(new java.awt.event.ActionListener() {
//                public void actionPerformed(java.awt.event.ActionEvent e) {
//                    outputType = 1;
            basicPrintAllMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 出力種別に印刷：基本情報印刷（一括）を設定
                    outputType = OUTPUT_TYPE_BASIC_PRINT_ALL;
            // CWK2-0108PT2 修正終了
                    taiouOutput(outputType);
                }
            });
        }
        return basicPrintAllMenuItem;
    }

    /**
     * <p>[概 要] 対応基本＋履歴情報（一括）メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  対応基本＋履歴情報（一括）メニューアイテム
     */
    protected BaseMenuItem getTaiouEventAllPrintMenuItem() {
        if (taiouEventAllPrintMenuItem == null) {
            taiouEventAllPrintMenuItem = new BaseMenuItem();
            taiouEventAllPrintMenuItem.setText("対応基本＋履歴情報（一括）");
            // CWK2-0108PT2 修正開始
//            taiouEventAllPrintMenuItem.addActionListener(new java.awt.event.ActionListener() {
//                public void actionPerformed(java.awt.event.ActionEvent e) {
//                    outputType = 2;
            taiouEventAllPrintMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 出力種別に印刷：対応基本＋履歴情報（一括）を設定
                    outputType = OUTPUT_TYPE_SUPPORT_PRINT_ALL;
            // CWK2-0108PT2 修正終了
                    taiouOutput(outputType);
                }
            });
        }
        return taiouEventAllPrintMenuItem;
    }

    /**
     * <p>[概 要] 対応基本＋履歴情報（選択）メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本＋履歴情報（選択）メニューアイテム
     */
    protected BaseMenuItem getTaiouEventSelPrintMenuItem() {
        if (taiouEventSelPrintMenuItem == null) {
            taiouEventSelPrintMenuItem = new BaseMenuItem();
            taiouEventSelPrintMenuItem.setText("対応基本＋履歴情報（選択）");
            // CWK2-0108PT2 修正開始
//            taiouEventSelPrintMenuItem.addActionListener(new java.awt.event.ActionListener() {
//                public void actionPerformed(java.awt.event.ActionEvent e) {
//                    outputType = 3;
            taiouEventSelPrintMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 出力種別に印刷：対応基本＋履歴情報（選択）を設定
                    outputType = OUTPUT_TYPE_SUPPORT_PRINT_SELECT;
            // CWK2-0108PT2 修正終了
                    taiouOutput(outputType);
                }
            });
        }
        return taiouEventSelPrintMenuItem;
    }

    /**
     * <p>[概 要] ファイル出力ポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイル出力ポップアップメニュー
     */
    protected BasePopupMenu getFilePopupMenu() {
        if (filePopupMenu == null) {
            filePopupMenu = new BasePopupMenu();
            filePopupMenu.add(getBasicFileAllMenuItem());
            filePopupMenu.add(getTaiouEventAllFileMenuItem());
            filePopupMenu.add(getTaiouEventSelFileMenuItem());
            filePopupMenu.addPopupMenuListener(new PopupMenuListener() {
                public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                    menuCount++;
                }
                public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
                    menuCount--;
                }
                public void popupMenuCanceled(PopupMenuEvent e) {
                }
            });
        }
        return filePopupMenu;
    }

    /**
     * <p>[概 要] 基本情報出力（一括）メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 基本情報出力（一括）メニューアイテム
     */
    protected BaseMenuItem getBasicFileAllMenuItem() {
        if (basicFileAllMenuItem == null) {
            basicFileAllMenuItem = new BaseMenuItem();
            basicFileAllMenuItem.setText("基本情報出力（一括）");
            // CWK2-0108PT2 修正開始
//            basicFileAllMenuItem.addActionListener(new java.awt.event.ActionListener() {
//                public void actionPerformed(java.awt.event.ActionEvent e) {
//                    outputType = 4;
            basicFileAllMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 出力種別にファイル出力：基本情報出力（一括）を設定
                    outputType = OUTPUT_TYPE_BASIC_FILE_ALL;
            // CWK2-0108PT2 修正終了
                    taiouOutput(outputType);
                }
            });
        }
        return basicFileAllMenuItem;
    }

    /**
     * <p>[概 要] 対応基本＋履歴情報（一括）メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本＋履歴情報（一括）メニューアイテム
     */
    protected BaseMenuItem getTaiouEventAllFileMenuItem() {
        if (taiouEventAllFileMenuItem == null) {
            taiouEventAllFileMenuItem = new BaseMenuItem();
            taiouEventAllFileMenuItem.setText("対応基本＋履歴情報（一括）");
            // CWK2-0108PT2 修正開始
//            taiouEventAllFileMenuItem.addActionListener(new java.awt.event.ActionListener() {
//                public void actionPerformed(java.awt.event.ActionEvent e) {
//                    outputType = 5;
            taiouEventAllFileMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 出力種別にファイル出力：対応基本＋履歴情報（一括）を設定
                    outputType = OUTPUT_TYPE_SUPPORT_FILE_ALL;
            // CWK2-0108PT2 修正終了
                    taiouOutput(outputType);
                }
            });
        }
        return taiouEventAllFileMenuItem;
    }

    /**
     * <p>[概 要] 対応基本＋履歴情報（選択）メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本＋履歴情報（選択）メニューアイテム
     */
    protected BaseMenuItem getTaiouEventSelFileMenuItem() {
        if (taiouEventSelFileMenuItem == null) {
            taiouEventSelFileMenuItem = new BaseMenuItem();
            taiouEventSelFileMenuItem.setText("対応基本＋履歴情報（選択）");
            // CWK2-0108PT2 修正開始
//            taiouEventSelFileMenuItem.addActionListener(new java.awt.event.ActionListener() {
//                public void actionPerformed(java.awt.event.ActionEvent e) {
//                    outputType = 6;
            taiouEventSelFileMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 出力種別にファイル出力：対応基本＋履歴情報（選択）を設定
                    outputType = OUTPUT_TYPE_SUPPORT_FILE_SELECT;
            // CWK2-0108PT2 修正終了
                    taiouOutput(outputType);
                }
            });
        }
        return taiouEventSelFileMenuItem;
    }

    /**
     * <p>[概 要] 選択されたリストから対応情報を印刷します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOutputType 印刷及びファイル出力で使用する出力種別
     */
    // CWK2-0108PT2 修正開始
//    private void taiouOutput(int outPutType) {
    private void taiouOutput(int newOutputType) {
    // CWK2-0108PT2 修正終了
        List outPutData = null;
        BaseSupportInfoListTable viewTable = getViewTable();
        // CWK2-0164SP,CWK2-0165SP 修正開始
//        // 履歴出力フラグ
//        int historyFlg = 0;
        // 履歴出力かどうかを示すフラグ
        boolean ishistoryOutput = false;
        // CWK2-0164SP,CWK2-0165SP 修正終了
        // CWK2-0108PT2 修正開始
//        // 基本一括出力、基本＋履歴（一括出力）
//        if (outPutType == 1 || outputType == 4) {
//            outPutData = viewTable.getDisplayList();
//            historyFlg = 0;
//        } else if (outputType == 2 || outputType == 5) {
//            outPutData = viewTable.getDisplayList();
//            historyFlg = 1;
//        } else {
//            // 基本＋履歴（選択のみ）
//            outPutData = viewTable.getCheckBoList();
//            historyFlg = 1;
//        }
        // 印刷及びファイル出力で使用する出力種別を判定
        switch (newOutputType) {

            // 印刷：基本情報印刷（一括）の場合
            case OUTPUT_TYPE_BASIC_PRINT_ALL:
            // ファイル出力：基本情報出力（一括）の場合
            case OUTPUT_TYPE_BASIC_FILE_ALL:

                outPutData = viewTable.getDisplayList();
                // CWK2-0164SP,CWK2-0165SP 修正開始
//                historyFlg = 0;
                ishistoryOutput = false;
                // CWK2-0164SP,CWK2-0165SP 修正終了
                break;
            // 印刷：対応基本＋履歴情報（一括）の場合
            case OUTPUT_TYPE_SUPPORT_PRINT_ALL:
            // ファイル出力：対応基本＋履歴情報（一括）の場合
            case OUTPUT_TYPE_SUPPORT_FILE_ALL:

                outPutData = viewTable.getDisplayList();
                // CWK2-0164SP,CWK2-0165SP 修正開始
//                historyFlg = 1;
                ishistoryOutput = true;
                // CWK2-0164SP,CWK2-0165SP 修正終了

                break;
            // 上記以外の場合（印刷及びファイル出力：対応基本＋履歴情報（選択））
            default:

                outPutData = viewTable.getCheckBoList();
                // CWK2-0164SP,CWK2-0165SP 修正開始
//                historyFlg = 1;
                ishistoryOutput = true;
                // CWK2-0164SP,CWK2-0165SP 修正終了
                break;
        }
        // CWK2-0108PT2 修正終了

        // 東西のリストを作ります。
        List westList = new ArrayList();
        List eastList = new ArrayList();
        if (outPutData.size() > 0) {
            for (int i = 0; i < outPutData.size(); i++) {
                SupportBasicOutputBO search = (SupportBasicOutputBO)outPutData.get(i);
                int wkOpcKbn = search.getOpssbtCd();
                if (wkOpcKbn == OpsSbtCdConstants.WEST) {
                    westList.add(search);
                } else if (wkOpcKbn == OpsSbtCdConstants.EAST) {
                    eastList.add(search);
                }
            }
        }
        // リクエストBO
        if (westList.size() > 0 && eastList.size() > 0) {
            reqBO = new SupportInfoReqBO[2];
            // CWK2-0164SP,CWK2-0165SP 修正開始
//            reqBO[0] = makeOutPutReqBO(OpsSbtCdConstants.EAST, eastList, historyFlg);
//            reqBO[1] = makeOutPutReqBO(OpsSbtCdConstants.WEST, westList, historyFlg);
            reqBO[0] = makeOutPutReqBO(OpsSbtCdConstants.EAST, eastList, ishistoryOutput);
            reqBO[1] = makeOutPutReqBO(OpsSbtCdConstants.WEST, westList, ishistoryOutput);
            // CWK2-0164SP,CWK2-0165SP 修正終了
        } else if (westList.size() > 0) {
            reqBO = new SupportInfoReqBO[1];
            // CWK2-0164SP,CWK2-0165SP 修正開始
//            reqBO[0] = makeOutPutReqBO(OpsSbtCdConstants.WEST, westList, historyFlg);
            reqBO[0] = makeOutPutReqBO(OpsSbtCdConstants.WEST, westList, ishistoryOutput);
            // CWK2-0164SP,CWK2-0165SP 修正終了
        } else if (eastList.size() > 0) {
            reqBO = new SupportInfoReqBO[1];
            // CWK2-0164SP,CWK2-0165SP 修正開始
//            reqBO[0] = makeOutPutReqBO(OpsSbtCdConstants.EAST, eastList, historyFlg);
            reqBO[0] = makeOutPutReqBO(OpsSbtCdConstants.EAST, eastList, ishistoryOutput);
            // CWK2-0164SP,CWK2-0165SP 修正終了
        }

        // タイマー起動OFF
        SupportInfoListExecThread thrd = new SupportInfoListExecThread(this, reqBO);
        thrd.start();
    }

    /**
     * <p>[概 要] エラーダイアログを出します。</p>
     * <p>[詳 細] Exceptionを受け取りエラーログを出します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0108PT2 対応により削除。</p>
     * @param e Exception（エラー）
     * @param errcd エラーコード
     */
//    private void setErrorMsgDlg(Exception e, String errcd) {
//        //ログ出力
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(this.getTitle());
//        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
//        logHelper.setMessageId(errcd);
//        logHelper.setException(e);
//        logHelper.writeLog();
//
//        // ダイアログを生成
//        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正開始
////        BaseDialog dialog = BaseDialog.createDialog(this,
////                                         this.getTitle(),
////                                         DATE_FORMAT.format(new Date()),
////                                         DialogConstants.BUTTON_KIND_OK,
////                                         DialogConstants.MESSAGE_KIND_ERROR,
////                                         errcd);
//        BaseDialog dialog = BaseDialog.createDialog(this,
//                                                    this.getTitle(),
//                                                    null,
//                                                    DialogConstants.BUTTON_KIND_OK,
//                                                    DialogConstants.MESSAGE_KIND_ERROR,
//                                                    errcd);
//        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正終了
//        // ダイアログを表示
//        dialog.showDialog();
//
//    }

    /**
     * <p>[概 要] 電力会社連絡先一覧画面を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 検索結果
     */
    protected void showEPCContactListCL(SupportBasicOutputBO bo) {

        // CWK2-0036FC 修正開始
//        EPCContactListCL nextFrame = new EPCContactListCL();
        // CWK2-0036FC 修正終了
        EPCContactListInitCP param = null;

        // 画面間パラメータがあるならパラメータを設定する
        if (bo != null) {
            param = new EPCContactListInitCP();
            // 東西ＯＰＣ識別ＣＤ
            param.setOpcSbtCd(bo.getOpssbtCd());
            // 画面ID
            param.setGamenId(this.getFunctionId());
            // 対応基本ID
            param.setTaiouId(bo.getTaiouId());
            // ブロック支店CD
            param.setSitenCd(bo.getSitenCd());
            // 県域支店CD
            param.setEigyoCd(bo.getEigyoCd());
            // サービスセンタCD
            param.setScCd(bo.getScCd());
            // ビルID
            param.setBillId(bo.getBillId());
            // 装置ID
            param.setSotiId(bo.getSotiId());
            // 警報ID
            param.setKeihoId(bo.getKeihoId());
            // ビル名称
            if (bo.getBillTaNm() != null) {
                param.setBillTaNm(bo.getBillTaNm());
            }
            // 設置フロアＣＤ
            if (bo.getFloorCd() != NullValueConstants.INT_NULL) {
                param.setFloorCd(bo.getFloorCd());
            }
            // 設置フロア名称
            if (bo.getFloorTaNm() != null) {
                param.setFloorTaNm(bo.getFloorTaNm());
            }
            // 警報内容
            if (bo.getKeihouTaNm() != null) {
                param.setKeihouTaNm(bo.getKeihouTaNm());
            }
            // 警報種別
            if (bo.getKeihousbtNm() != null) {
                param.setKeihousbtNm(bo.getKeihousbtNm());
            }
            // 資産管理事業所ＣＤ
            if (bo.getSisnjgshCd() != NullValueConstants.INT_NULL) {
                param.setSisnjgshCd(bo.getSisnjgshCd());
            }
            // 資産管理会社ＣＤ（ビル）
            if (bo.getSisnkaiCd() != NullValueConstants.INT_NULL) {
                param.setSisnkaiCd(bo.getSisnkaiCd());
            }
            // 資産管理会社ＣＤ（混在）
            if (bo.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
                param.setSisnkaiSotaCd(bo.getSisnkaiSotaCd());
            }
            // 資産管理会社名称（混在）
            if (bo.getSisnkaiTaNm() != null) {
                param.setSisnkaiTaNm(bo.getSisnkaiTaNm());
            }
            // 対応分類名称
            if (bo.getTaioubunruiNm() != null) {
                param.setTaioubunruiNm(bo.getTaioubunruiNm());
            }
            // 対応装置名称
            if (bo.getTaiouSotNm() != null) {
                param.setTaiouSotNm(bo.getTaiouSotNm());
            }
        } else {
            param = new EPCContactListInitCP();
            // 画面ID
            param.setGamenId(this.getFunctionId());
        }

        if (MHH.isDebug()) {
            MHH.debug("電力会社連絡先一覧画面間パラメータ：" + param.toString());
        }
        // CWK2-0036FC 追加開始
        EPCContactListCL nextFrame = null;
        try {
            nextFrame = (EPCContactListCL)FrameFactory.createOrShow(this, EPCContactListCL.class, param);
        } catch (AlreadyCreatedException e1) {
            // 他で既に開かれている。
            return;
        } catch (TransitionException e1) {
            // ログ出力、ダイアログ表示は共通部品で実施。
            return;
        }
        // CWK2-0036FC 追加終了

        nextFrame.receiveParameter(this, param);
        nextFrame.setVisible(true);
    }

    /**
     * <p>[概 要] 処理完了ダイアログを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0108PT2 対応により削除。</p>
     * @return ダイアログ
     */
//    public BaseDialog resultDialog() {
//        if (dialogShowFlag) {
//            dialogShowFlag = false;
//            return theDialog;
//        }
//        dialogShowFlag = false;
//        return null;
//    }

    /**
     * <p>[概 要] 一覧画面を閉じる際に行なう共通的な処理を行ないます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // 定期リフレッシュのタスクをストップします。
        // CWK2-0079SP 追加開始
        if (timer != null) {
            timer.cancel();
        }
        // CWK2-0079SP 追加終了
        stop();

        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 追加開始
        // CWK2-0108PT2 修正開始
//        // 機能 ID が対応情報検索一覧以外及び表示制限件数を超えている場合
//        if (!getFunctionId().equals(SupportInfoSrchListCL.FUNCTION_ID) && isDispLimitCount) {
        // 機能 ID が対応情報検索一覧以外 及び ダイアログ種別が表示制限件数を超えたダイアログの場合
        if (!getFunctionId().equals(SupportInfoSrchListCL.FUNCTION_ID) && dialogKind == DIALOG_KIND_DISP_COUNT_LIMIT) {
        // CWK2-0108PT2 修正終了

            SupportBasicOutputBO outputBO = null;

            // 応答電文がある場合
            if (resBO != null) {

                outputBO = new SupportBasicOutputBO();
                outputBO.setSitenCd(resBO.getSitenCd());
                outputBO.setEigyoCd(resBO.getEigyoCd());
                outputBO.setScCd(resBO.getScCd());
                outputBO.setOpssbtCd(resBO.getOpcSbtCd());
            }

            // 対応情報検索条件設定画面を起動
            showSupportInfoSearchCondSetupCL(outputBO);
        }
        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 追加終了
    }

    /**
     * <p>[概 要] チェックボックス選択状態が変更されたときに呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void chgCheckBoxState() {
        // 表示されているテーブルです。
        BaseSupportInfoListTable viewTable = getViewTable();

        // チェックボックス選択個数を取得
        List checkedList = viewTable.getCheckBoList();
        int checkCount = checkedList.size();

        // 複数選択可を表すフラグを更新
        enablePolicyMulti = checkCount >= 1;
        // 複数選択不可を表すフラグを更新
        enablePolicySingle = checkCount == 1;
        // 選択無or複数選択不可のフラグを更新
        enablePolicyNoneOrSingle = checkCount == 0 || checkCount == 1;
        // 選択状態無視のフラグを更新
        enablePolicyAlways = checkCount >= 0;
        // メニューアイテムの活性状態を設定します。
        setMenuItemStatus(checkedList);
        // CWK2-0192PT CWK2-0193PT 修正開始
        // 電力会社連絡先一覧ボタンの選択不可を表すフラグを更新します。
        setEnablePolicyEpc(checkedList, checkCount);
        // CWK2-0192PT CWK2-0193PT 修正終了

        // 画面のボタン制御ロジックを呼び出す
        buttonController();
    }

    /**
     * <p>[概 要] テーブルからチェック時に呼び出されるイベントハンドラです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void buttonController() {
        // 表示されているテーブルです。
        BaseSupportInfoListTable viewTable = getViewTable();
        // ユーザ区分コード
        int userKbnCd = ClientCommonInfo.getInstance().getUserKbnCd();

        // 対応ボタン内サブメニュー
        // 対応発行
        getTaiouHakkouMenuItem().setEnabled(enablePolicyAlways);
        // 対応変更
        // CWK2-0017 SP 修正開始
//        getTaiouHenkoMenuItem().setEnabled(enablePolicyMulti && menuItemEnable[OPEN_ORDER_CHG]);
        getTaiouHenkoMenuItem().setEnabled(enablePolicySingle && menuItemEnable[OPEN_ORDER_CHG]);
        // CWK2-0017 SP 修正終了
        // 対応削除
        getTaiouSakujoMenuItem().setEnabled(enablePolicyMulti && menuItemEnable[OPEN_ORDER_DEL]);
        // 対応完了
        getTaiouKanryouMenuItem().setEnabled(enablePolicyMulti && menuItemEnable[OPEN_ORDER_END]);
        // CWK-0142 SP 追加開始
        // CW22-7017SI 変更開始
        //getSupportOpcChangeOnMenuItem().setEnabled(enablePolicyMulti
                //&& (SupportInfoSearchCondSetupCL.existInstance()));
        getSupportOpcChangeOnMenuItem().setEnabled(enablePolicyMulti
                && (SupportInfoSearchCondSetupCL.existInstance())
                && (userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER
                || userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER
                || userKbnCd == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER));
        // CW22-7017SI 変更終了
        // v2_2-32 変更開始
        //getSupportOpcChangeOffMenuItem().setEnabled(enablePolicyMulti);
        getSupportOpcChangeOffMenuItem().setEnabled(enablePolicyMulti
                && (userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER
                || userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER
                || userKbnCd == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER));
        // v2_2-32 変更終了
        // CWK2-0142 SP 追加終了
        // アラーム
        // CWK2-0017 SP 修正開始
//        getAlarmMenuItem().setEnabled(enablePolicyMulti
//                        && (userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER
//                            ||  userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER));
        // v3_2-35 削除開始
        //getAlarmMenuItem().setEnabled(enablePolicySingle
        //        && (userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER
        //            ||  userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER));
        // v3_2-35 削除終了
        // CWK2-0017 SP 修正終了
        // 再対応
        getReSupportMenuItem().setEnabled(enablePolicyMulti && menuItemEnable[OPEN_ORDER_REDO]);
        // 監視エリア外
        getKansiGaiMenuItem().setEnabled(enablePolicyAlways);
        // 対応状況
        // CWK2-0017 SP 修正開始
//        getTaiouJoukyoMenuItem().setEnabled(enablePolicyMulti);
        getTaiouJoukyoMenuItem().setEnabled(enablePolicySingle);
        // CWK2-0017 SP 修正終了
        // 記事等一括変更
        getKijiMenuItem().setEnabled(enablePolicyMulti && menuItemEnable[OPEN_ORDER_UPD]);
        // 検索
        getSearchMenuItem().setEnabled(enablePolicyNoneOrSingle && (!SupportInfoSearchCondSetupCL.existInstance()));
        // 再検索
        getResearchMenuItem().setEnabled(true);
        // メーカ公開
        getMakerOpenMenuItem().setEnabled(enablePolicySingle && menuItemEnable[OPEN_ORDER_MAKER]);
        // ＦＤＣ（故障カード）
        // v4-3-3 削除行
        //getFdcMenuItem().setEnabled(enablePolicySingle && menuItemEnable[OPEN_ORDER_FDC]);
        // v2_2-50 追加開始
        // ＳＣ再引継ぎ
        getSCHikitsugiMenuItem().setEnabled(
                enablePolicyMulti
                && (userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER
                || userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER
                || userKbnCd == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER));
        if (getSCHikitsugiMenuItem().isEnabled()) {
            List checked = viewTable.getCheckBoList();
            for (Iterator it = checked.iterator(); it.hasNext();) {
                SupportBasicOutputBO supportInfoSearchResultBO = (SupportBasicOutputBO) it.next();
                if (supportInfoSearchResultBO.getScHikitugiFlg() != SC_HIKITSUGIZUMI
                        || supportInfoSearchResultBO.getTaiouJyoutai() == TAIOUKANRYOU) {
                    getSCHikitsugiMenuItem().setEnabled(false);
                    break;
                }
            }
        }
        // v2_2-50 追加終了
        // 情報ボタン
        if (infoButton != null) {
            infoButton.setEnabled(true);
            // CWK2-0017 SP 修正開始
//            getTeikanSetubiMenuItem().setEnabled(enablePolicyMulti && menuItemEnable[OPEN_ORDER_TEIKAN_SETUBI]);
//            getTeikanBillMenuItem().setEnabled(enablePolicyMulti && menuItemEnable[OPEN_ORDER_TEIKAN_BILL]);
            getTeikanSetubiMenuItem().setEnabled(enablePolicySingle && menuItemEnable[OPEN_ORDER_TEIKAN_SETUBI]);
            getTeikanBillMenuItem().setEnabled(enablePolicySingle && menuItemEnable[OPEN_ORDER_TEIKAN_BILL]);
            // CWK2-0017 SP 修正終了
            getEventHistoryMenuItem().setEnabled(enablePolicyNoneOrSingle);
            // v4-3-2追加行
            getTrblsupportMenuItem().setEnabled(enablePolicySingle && menuItemEnable[OPEN_ORDER_TRBLSUPPORT]);
        }

        // 電力会社ボタン
        if (denryokuButton != null) {
            // CWK2-0192PT CWK2-0193PT 修正開始
//            denryokuButton.setEnabled(enablePolicyNoneOrSingle);
            denryokuButton.setEnabled(enablePolicyEpc);
            // CWK2-0192PT CWK2-0193PT 修正終了
        }

        // 印刷ボタン
        if (printButton != null) {
            printButton.setEnabled(viewTable.getDataCount() > 0);
            getBasicPrintAllMenuItem().setEnabled(enablePolicyAlways);
            getTaiouEventAllPrintMenuItem().setEnabled(enablePolicyAlways);
            getTaiouEventSelPrintMenuItem().setEnabled(enablePolicyMulti);
        }

        // ファイル出力ボタン
        if (fileButton != null) {
            fileButton.setEnabled(viewTable.getDataCount() > 0);
            getBasicFileAllMenuItem().setEnabled(enablePolicyAlways);
            getTaiouEventAllFileMenuItem().setEnabled(enablePolicyAlways);
            getTaiouEventSelFileMenuItem().setEnabled(enablePolicyMulti);
        }

        // テーブルにデータがない場合：並べ替えボタンとフィルターコンボを無効にします。
        if (sortButton != null) {
            sortButton.setEnabled(viewTable.getDataCount() > 1);
        }

        // フィルタコンボボックス
        if (scComboBox != null && taiouJoutaiComboBox != null) {
            if (getListData() == null || getListData().size() == 0) {
                scComboBox.setEnabled(false);
                taiouJoutaiComboBox.setEnabled(false);
            } else {
                scComboBox.setEnabled(true);
                taiouJoutaiComboBox.setEnabled(true);
            }
        }

        // 再表示ボタン
        if (reviewButton != null) {
            reviewButton.setEnabled(enablePolicyAlways);
        }
    }

    /**
     * <p>[概 要] 画面遷移が可能であるかどうかの判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param checked 選択されたデータリスト
     */
    protected void setMenuItemStatus(List checked) {
        // 起動可／起動不可フラグ
        for (int i = 0; i < menuItemEnable.length; i++) {
            menuItemEnable[i] = true;
        }

        // メニューアイテムの活性状態の設定
        for (Iterator it = checked.iterator(); it.hasNext();) {
            SupportBasicOutputBO dataBo = (SupportBasicOutputBO) it.next();
            int taiouJyotai = dataBo.getTaiouJyoutai();
            String billId = dataBo.getBillId();
            String sotiId = dataBo.getSotiId();
            int johokbnCd = dataBo.getJohokbnCd();
            // 再対応
            menuItemEnable[OPEN_ORDER_REDO] = (menuItemEnable[OPEN_ORDER_REDO]
                                          && taiouJyotai == TaiouJyoutaiCdConstants.FIN);
            // 対応変更
            menuItemEnable[OPEN_ORDER_CHG] = (menuItemEnable[OPEN_ORDER_CHG]
                                                              && checkPermit(dataBo));
            // 対応完了
            menuItemEnable[OPEN_ORDER_END] = (menuItemEnable[OPEN_ORDER_END]
                                          && taiouJyotai != TaiouJyoutaiCdConstants.FIN);
            // 対応削除
            menuItemEnable[OPEN_ORDER_DEL] = menuItemEnable[OPEN_ORDER_CHG];
            // 記事等一括更新
            menuItemEnable[OPEN_ORDER_UPD] = menuItemEnable[OPEN_ORDER_CHG];
            // FDCへの画面遷移
            // v4-3-3 削除開始
            //menuItemEnable[OPEN_ORDER_FDC] = (menuItemEnable[OPEN_ORDER_FDC]
            //                              && (johokbnCd == JohoKbnCdConstants.BL_MONITOR_ON
            //                                  || johokbnCd == JohoKbnCdConstants.EXBIZ_MONITOR_ON)
            //                              && (sotiId != null && sotiId.trim().length() > 0));
            // v4-3-3 削除終了
            // メーカ公開への画面遷移
            menuItemEnable[OPEN_ORDER_MAKER] = (menuItemEnable[OPEN_ORDER_MAKER]
                                          && taiouJyotai != TaiouJyoutaiCdConstants.FIN
                                          && (johokbnCd == JohoKbnCdConstants.BL_MONITOR_ON
                                              || johokbnCd == JohoKbnCdConstants.EXBIZ_MONITOR_ON)
                                          && (sotiId != null && sotiId.trim().length() > 0));
            // 定間隔計測（設備）
            menuItemEnable[OPEN_ORDER_TEIKAN_SETUBI] = (menuItemEnable[OPEN_ORDER_TEIKAN_SETUBI]
                                          && (johokbnCd == JohoKbnCdConstants.BL_MONITOR_ON
                                              || johokbnCd == JohoKbnCdConstants.EXBIZ_MONITOR_ON)
                                          && (sotiId != null && sotiId.trim().length() > 0)
                                          && (billId != null && billId.trim().length() > 0));
            // CWK2-0098 FC 修正開始
            // 定間隔計測（ビル）
//            menuItemEnable[OPEN_ORDER_TEIKAN_BILL] = (menuItemEnable[OPEN_ORDER_TEIKAN_BILL]
//                                          && (johokbnCd == JohoKbnCdConstants.BL_MONITOR_ON
//                                              || johokbnCd == JohoKbnCdConstants.EXBIZ_MONITOR_ON)
//                                          && (billId != null && billId.trim().length() > 0));
            menuItemEnable[OPEN_ORDER_TEIKAN_BILL] = (menuItemEnable[OPEN_ORDER_TEIKAN_BILL]
                                            && (billId != null && billId.trim().length() > 0));
            // CWK2-0098 FC 修正終了
            // v4-3-2追加開始
            // 代替手配ユニット (IV-V1-2-1 故障対応サポート→代替手配ユニット)
            // 対応基本情報に監視装置ＩＤが設定されていない場合には非活性
            menuItemEnable[OPEN_ORDER_TRBLSUPPORT] = (menuItemEnable[OPEN_ORDER_TRBLSUPPORT]
                                                                     && (sotiId != null && sotiId.trim().length() > 0));
            // v4-3-2追加終了
            boolean continueFlg = false;
            for (int i = 0; i < menuItemEnable.length; i++) {
                continueFlg = continueFlg || menuItemEnable[i];
            }
            if (!continueFlg) {
                break;
            }
        }
    }

    /**
     * <p>[概 要] 電力会社連絡先一覧画面へ遷移が可能であるかどうかの判定を行います。</p>
     * <p>[詳 細] 選択されているチェックボックスが0または1の場合、かつ、<br>
     *            監視対象の装置の場合、フラグをtrueに更新します。<br>
     *            それ以外は、フラグをfalseに更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * CWK2-0192PT CWK2-0193PT 改修により追加
     * @param checked 選択されたデータリスト
     * @param chkCnt 選択されているデータ件数
     */
    protected void setEnablePolicyEpc(List checked, int chkCnt) {

        // 選択されているレコードが0件の場合、無条件にフラグをtrueに設定
        if (chkCnt == 0) {
            enablePolicyEpc = true;
        // 選択されているレコードが1件の場合、監視対象であればフラグをtrueに設定
        } else if (chkCnt == 1) {
            Iterator it = checked.iterator();
            if (it.hasNext()) {
                SupportBasicOutputBO dataBo = (SupportBasicOutputBO) it.next();

                // CWK2-0098 FC 修正開始
//                // 情報区分CDがBL監視対象(1)または業拡監視対象(3)の場合
//                if (JohoKbnCdConstants.BL_MONITOR_ON == dataBo.getJohokbnCd()
//                 || JohoKbnCdConstants.EXBIZ_MONITOR_ON == dataBo.getJohokbnCd()) {
//                    enablePolicyEpc = true;
//                } else {
//                    enablePolicyEpc = false;
//                }
                if (dataBo.getBillId() == null) {
                    enablePolicyEpc = false;
                } else {
                    enablePolicyEpc = true;
                }
                // CWK2-0098 FC 修正終了
            }
        // 選択されているレコードが2件以上の場合、無条件にフラグをfalseに設定
        } else {
            enablePolicyEpc = false;
        }
    }

    /**
     * <p>[概 要] 現在可視状態となっているテーブルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現在可視状態のテーブル。
     */
    protected BaseSupportInfoListTable getViewTable() {
        // 対応情報表示テーブルが可視の場合
        if (getInfoTable().isVisible()) {
            return getInfoTable();
        } else {
            return getBufferInfoTable();
        }
    }

    /**
     * <p>[概 要] ダイアログからの応答を処理します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ダイアログからの応答
     */
    public void receiveDialogAnswer(int answer) {

        // CWK2-0108PT2 修正開始
//        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 追加開始
//        // 表示制限件数を超えている場合(表示件数取得処理で接続異常が発生した場合も含む)
//        if (isDispLimitCount) {
//
//            // 応答電文の処理結果が異常の場合
//            if (resBO != null && resBO.isProcessResultError()) {
//
//                isDispLimitCount = false;
//
//                // 初期表示以外の場合
//                if (!initFlg) {
//                    return;
//                }
//            }
//            closeActionPerformed();
//        }
//        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 追加終了
//
//        if (dialogKind != 0) {
//            if (dialogKind == DIALOG_KIND_DEL) {
//                if (answer == DialogConstants.YES_OPTION) {
//                    sendRequestToSever(SupportInfoReqBO.REQ_SBT_TAIOU_DEL);
//                }
//            } else if (dialogKind == DIALOG_KIND_MAKER) {
//                if (answer == DialogConstants.YES_OPTION) {
//                    // メーカ公開などチェック
//                    sendRequestToSever(dialogType);
//                }
//            } else if (dialogKind == DIALOG_KIND_OUTPUT) {
//                if (answer == DialogConstants.OK_OPTION) {
//                    if (outputType <= 3) {
//                        // 帳票出力の場合
//                        runSupportInftoPrint();
//                    } else {
//                        // ファイル出力の場合
//                        runSupportInftoFileOutput();
//                    }
//                }
//            }
//        } else {
//            if ((answer == DialogConstants.YES_OPTION
//                    || answer == DialogConstants.OK_OPTION)
//                    && initFlg) {
//                //画面を閉じます。
//                closeActionPerformed();
//            }
//        }
//        initFlg = false;
//        dialogKind = 0;
//        dialogType = 0;
        // ダイアログ種別が対応削除確認ダイアログ または メーカ公開確認ダイアログ（対応削除）の場合
        if (dialogKind == DIALOG_KIND_DELETE || dialogKind == DIALOG_KIND_MAKER_DELETE) {

            if (answer == DialogConstants.YES_OPTION) {
                sendRequestToSever(false);
            }
        // ダイアログ種別がメーカ公開確認ダイアログ（対応完）の場合
        } else if (dialogKind == DIALOG_KIND_MAKER_END) {

            if (answer == DialogConstants.YES_OPTION) {
                sendRequestToSever(true);
            }
        // ダイアログ種別が出力関連異常ダイアログの場合
        } else if (dialogKind == DIALOG_KIND_OUTPUT) {

            if (answer == DialogConstants.OK_OPTION) {
                // 印刷及びファイル出力で使用する出力種別を判定
                switch (outputType) {

                    // 印刷：基本情報印刷（一括）の場合
                    case OUTPUT_TYPE_BASIC_PRINT_ALL:
                    // 印刷：対応基本＋履歴情報（一括）の場合
                    case OUTPUT_TYPE_SUPPORT_PRINT_ALL:
                    // 印刷：対応基本＋履歴情報（選択）の場合
                    case OUTPUT_TYPE_SUPPORT_PRINT_SELECT:

                        // 印刷処理を実行
                        runSupportInftoPrint();
                        // CWK2-0164SP,CWK2-0165SP 削除開始
//                        // 出力種別を初期化
//                        outputType = NullValueConstants.INT_NULL;
                        // CWK2-0164SP,CWK2-0165SP 削除終了
                        break;
                    // ファイル出力：基本情報出力（一括）の場合
                    case OUTPUT_TYPE_BASIC_FILE_ALL:
                    // ファイル出力：対応基本＋履歴情報（一括）の場合
                    case OUTPUT_TYPE_SUPPORT_FILE_ALL:
                    // ファイル出力：対応基本＋履歴情報（選択）の場合
                    case OUTPUT_TYPE_SUPPORT_FILE_SELECT:

                        // ファイル出力処理を実行
                        runSupportInftoFileOutput();
                        // CWK2-0164SP,CWK2-0165SP 削除開始
//                        // 出力種別を初期化
//                        outputType = NullValueConstants.INT_NULL;
                        // CWK2-0164SP,CWK2-0165SP 削除終了
                        break;
                    // 上記以外の場合
                    default:

                        // 何も行ないません
                        break;
                }
            }
        // ダイアログ種別が表示制限件数を超えたダイアログの場合
        } else if (dialogKind == DIALOG_KIND_DISP_COUNT_LIMIT) {

            // CWK2-0164SP,CWK2-0165SP 修正開始
//            if (answer == DialogConstants.OK_OPTION) {
            if (answer == DialogConstants.OK_OPTION && outputType == NullValueConstants.INT_NULL) {
            // CWK2-0164SP,CWK2-0165SP 修正終了
                // 画面終了処理を実行
                closeActionPerformed();
            }
        // ダイアログ種別が表示件数の取得異常ダイアログの場合
        } else if (dialogKind == DIALOG_KIND_DISP_COUNT_ERROR) {

            if (answer == DialogConstants.OK_OPTION && initFlg) {
                // 画面終了処理を実行
                closeActionPerformed();
            }
        // v2_2-50 追加開始
        // ダイアログ種別がＳＣ再引継ぎの場合
        } else if (dialogKind == DIALOG_KIND_SCHIKITSUGI) {
            // OKボタン押下時
            if (answer == DialogConstants.OK_OPTION) {
                // 表示されているテーブルです。
                BaseSupportInfoListTable viewTable = getViewTable();
                List checked = viewTable.getCheckBoList();
                List checkedEast = new ArrayList();
                List checkedWest = new ArrayList();

                SupportBasicOutputBO supportInfoSearchResultBO = null;

                for (int i = 0; i < checked.size(); i++) {
                    supportInfoSearchResultBO = (SupportBasicOutputBO) checked.get(i);
                    if (MHH.isDebug()) {
                        MHH.debug("■■■SC引継ぎ東西判定");
                    }
                    //東西判定
                    if (supportInfoSearchResultBO.getOpssbtCd() == EAST_OPC) {
                        checkedEast.add(supportInfoSearchResultBO);
                    } else if (supportInfoSearchResultBO.getOpssbtCd() == WEST_OPC) {
                        checkedWest.add(supportInfoSearchResultBO);
                    }
                }

                if (checkedEast.size() == 0
                        && checkedWest.size() == 0) {
                    if (MHH.isDebug()) {
                        MHH.debug("□□□対象無し");
                    }
                }

                if (MHH.isDebug()) {
                    MHH.debug("■■■SC引継ぎ東データ設定");
                }
                SupportEntryBO[] scEastDataBO = new SupportEntryBO[checkedEast.size()];
                for (int i = 0; i < checkedEast.size(); i++) {
                    supportInfoSearchResultBO = (SupportBasicOutputBO) checkedEast.get(i);
                    scEastDataBO[i] = new SupportEntryBO();
                    // 入力情報をセットします。
                    setScDataBO(supportInfoSearchResultBO, scEastDataBO, i);
                }

                if (MHH.isDebug()) {
                    MHH.debug("■■■SC引継ぎ西データ設定");
                }
                SupportEntryBO[] scWestDataBO = new SupportEntryBO[checkedWest.size()];
                for (int i = 0; i < checkedWest.size(); i++) {
                    supportInfoSearchResultBO = (SupportBasicOutputBO) checkedWest.get(i);
                    scWestDataBO[i] = new SupportEntryBO();
                    // 入力情報をセットします。
                    setScDataBO(supportInfoSearchResultBO, scWestDataBO, i);
                }

                if (checkedEast.size() > 0
                        && checkedWest.size() > 0) {
                    // 全国処理
                    if (MHH.isDebug()) {
                        MHH.debug("■■■片側処理(全国)");
                    }
                    reqBO1 = new SupportEntryReqBO[2];
                    reqBO1[0] = new SupportEntryReqBO();
                    reqBO1[1] = new SupportEntryReqBO();
                    //東西ＯＰＣ識別ＣＤをセット
                    reqBO1[0].setOpcSbtCd(EAST_OPC);
                    reqBO1[1].setOpcSbtCd(WEST_OPC);
                    // 呼び出し元をセットする。

                    reqBO1[0].setScData(scEastDataBO);
                    reqBO1[1].setScData(scWestDataBO);
                    reqBO1[0].setCallOrigin(SupportEntryReqBO.CALL_ORIGIN_INDIVIDUAL);
                    reqBO1[1].setCallOrigin(SupportEntryReqBO.CALL_ORIGIN_INDIVIDUAL);
                    // 対応要求種別CDをセット
                    reqBO1[0].setReqSbtCd(SupportInfoReqSbtCdConstants.SC_UPDATE);
                    reqBO1[1].setReqSbtCd(SupportInfoReqSbtCdConstants.SC_UPDATE);
                    // 電文IDセット
                    reqBO1[0].setMessageId(MESSAGE_ID_TOROKU_KIHON);
                    reqBO1[1].setMessageId(MESSAGE_ID_TOROKU_KIHON);
                    // 初期表示フラグ
                    reqBO1[0].setInitFlg(false);
                    reqBO1[1].setInitFlg(false);
                    // 送信元機能名をセット
                    reqBO1[0].setSenderFunctionName(this.getTitle());
                    reqBO1[1].setSenderFunctionName(this.getTitle());
                    // 送信元機能IDをセット
                    reqBO1[0].setSenderFunctionId(this.getFunctionId());
                    reqBO1[1].setSenderFunctionId(this.getFunctionId());
                    // 処理区分をセット
                    reqBO1[0].setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
                    reqBO1[1].setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);

                } else if (checkedEast.size() > 0) {
                    // 片側処理(東)
                    if (MHH.isDebug()) {
                        MHH.debug("■■■片側処理(東)");
                    }

                    reqBO1 = new SupportEntryReqBO[1];
                    reqBO1[0] = new SupportEntryReqBO();
                    //東西ＯＰＣ識別ＣＤをセット
                    reqBO1[0].setOpcSbtCd(EAST_OPC);
                    // 呼び出し元をセットする。
                    reqBO1[0].setScData(scEastDataBO);
                    reqBO1[0].setCallOrigin(SupportEntryReqBO.CALL_ORIGIN_INDIVIDUAL);
                    // 対応要求種別CDをセット
                    reqBO1[0].setReqSbtCd(SupportInfoReqSbtCdConstants.SC_UPDATE);
                    // 電文IDセット
                    reqBO1[0].setMessageId(MESSAGE_ID_TOROKU_KIHON);
                    // 初期表示フラグ
                    reqBO1[0].setInitFlg(false);
                    // 送信元機能名をセット
                    reqBO1[0].setSenderFunctionName(this.getTitle());
                    // 送信元機能IDをセット
                    reqBO1[0].setSenderFunctionId(this.getFunctionId());
                    // 処理区分をセット
                    reqBO1[0].setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);

                } else if (checkedWest.size() > 0) {
                    // 片側処理(西)
                    if (MHH.isDebug()) {
                        MHH.debug("■■■片側処理(西)");
                    }

                    reqBO1 = new SupportEntryReqBO[1];
                    reqBO1[0] = new SupportEntryReqBO();
                    //東西ＯＰＣ識別ＣＤをセット
                    reqBO1[0].setOpcSbtCd(WEST_OPC);
                    // 呼び出し元をセットする。
                    reqBO1[0].setScData(scWestDataBO);
                    reqBO1[0].setCallOrigin(SupportEntryReqBO.CALL_ORIGIN_INDIVIDUAL);
                    // 対応要求種別CDをセット
                    reqBO1[0].setReqSbtCd(SupportInfoReqSbtCdConstants.SC_UPDATE);
                    // 電文IDセット
                    reqBO1[0].setMessageId(MESSAGE_ID_TOROKU_KIHON);
                    // 初期表示フラグ
                    reqBO1[0].setInitFlg(false);
                    // 送信元機能名をセット
                    reqBO1[0].setSenderFunctionName(this.getTitle());
                    // 送信元機能IDをセット
                    reqBO1[0].setSenderFunctionId(this.getFunctionId());
                    // 処理区分をセット
                    reqBO1[0].setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
                }

                // 登録スレッド起動
                SComAllAreaEventThread thrd = new SComAllAreaEventThread(this, reqBO1);
                thrd.start();
            }
            // v2_2-50 追加終了
        // 上記以外の場合
        } else {

            if ((answer == DialogConstants.YES_OPTION || answer == DialogConstants.OK_OPTION) && initFlg) {
                // 画面終了処理を実行
                closeActionPerformed();
            }
        }

        // 初期処理フラグを初期化
        initFlg = false;
        // ダイアログ種別を初期化
        dialogKind = NullValueConstants.INT_NULL;
        // CWK2-0164SP,CWK2-0165SP 追加開始
        // 出力種別を初期化
        outputType = NullValueConstants.INT_NULL;
        // CWK2-0164SP,CWK2-0165SP 追加終了
        // CWK2-0108PT2 修正終了
        // CWK2-0030PT3 追加開始
        if (reviewButton != null && !reviewButton.isEnabled()) {

            reviewButton.setEnabled(true);
        }
        // CWK2-0030PT3 追加終了
    }

    /**
     * <p>[概 要] 入力情報をセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-50 追加
     * @param supportInfoSearchResultBO 選択した対応データ
     * @param scDataBO 選択データ
     * @param i 選択番号
     */
    private void setScDataBO(
            SupportBasicOutputBO supportInfoSearchResultBO, SupportEntryBO[] scDataBO, int i) {

        // CW22-0202SI 修正開始
        //scDataBO[i].setScHikitugiFlg(SC_SAIHIKITSUGI);
        //scDataBO[i].setBillId(supportInfoSearchResultBO.getBillId());
        //scDataBO[i].setBillTaNm(supportInfoSearchResultBO.getBillTaNm());
        //scDataBO[i].setEigyoCd(supportInfoSearchResultBO.getEigyoCd());
        //scDataBO[i].setEigyoNm(supportInfoSearchResultBO.getEigyoNm());
        //scDataBO[i].setEigyoRid(supportInfoSearchResultBO.getEigyoRid());
        //scDataBO[i].setFloorCd(supportInfoSearchResultBO.getFloorCd());
        //scDataBO[i].setFloorTaNm(supportInfoSearchResultBO.getFloorTaNm());
        //scDataBO[i].setGoki(supportInfoSearchResultBO.getGoki());
        //scDataBO[i].setHaSitenCd(supportInfoSearchResultBO.getHaSitenCd());
        //scDataBO[i].setHatuDt(supportInfoSearchResultBO.getHatuDt());
        //scDataBO[i].setHaUserkbnCd(supportInfoSearchResultBO.getHaUserkbnCd());
        //scDataBO[i].setHukuDt(supportInfoSearchResultBO.getHukuDt());
        //scDataBO[i].setJohokbnCd(supportInfoSearchResultBO.getJohokbnCd());
        //scDataBO[i].setJohosbtCd(supportInfoSearchResultBO.getJohosbtCd());
        //scDataBO[i].setJohosbtFlg(supportInfoSearchResultBO.getJohosbtFlg());
        //scDataBO[i].setKeihoId(supportInfoSearchResultBO.getKeihoId());
        //scDataBO[i].setKeihoSibtCd(supportInfoSearchResultBO.getKeihoSibtCd());
        //scDataBO[i].setKeihoSistCd(supportInfoSearchResultBO.getKeihoSistCd());
        //scDataBO[i].setKeihouCd(supportInfoSearchResultBO.getKeihouCd());
        //scDataBO[i].setKeihousbtCd(supportInfoSearchResultBO.getKeihousbtCd());
        //scDataBO[i].setKeihousbtNm(supportInfoSearchResultBO.getKeihousbtNm());
        //scDataBO[i].setKeihouTaNm(supportInfoSearchResultBO.getKeihouTaNm());
        //scDataBO[i].setKiji400(supportInfoSearchResultBO.getKiji400());
        //scDataBO[i].setOpcSbtCd(supportInfoSearchResultBO.getOpssbtCd());
        //scDataBO[i].setScCd(supportInfoSearchResultBO.getScCd());
        //scDataBO[i].setScNm(supportInfoSearchResultBO.getScNm());
        //scDataBO[i].setScRid(supportInfoSearchResultBO.getScRid());
        //scDataBO[i].setSisnjgshCd(supportInfoSearchResultBO.getSisnjgbuCd());
        //scDataBO[i].setSisnjgshNm(supportInfoSearchResultBO.getSisnjgshNm());
        //scDataBO[i].setSisnkaiBkRid(supportInfoSearchResultBO.getSisnkaiBkRid());
        //scDataBO[i].setSisnkaiSotaCd(supportInfoSearchResultBO.getSisnkaiSotaCd());
        //scDataBO[i].setSisnkaiTaNm(supportInfoSearchResultBO.getSisnkaiTaNm());
        //scDataBO[i].setSitenCd(supportInfoSearchResultBO.getSitenCd());
        //scDataBO[i].setSitenNm(supportInfoSearchResultBO.getSitenNm());
        //scDataBO[i].setSitenRid(supportInfoSearchResultBO.getSitenRid());
        //scDataBO[i].setSotiId(supportInfoSearchResultBO.getSotiId());
        //scDataBO[i].setSotNm2(supportInfoSearchResultBO.getSotNm2());
        //scDataBO[i].setSyukeiKbn(supportInfoSearchResultBO.getSyukeiKbn());
        //scDataBO[i].setTaiocyuFlg(supportInfoSearchResultBO.getTaiocyuFlg());
        //scDataBO[i].setTaioubunruiCd(supportInfoSearchResultBO.getTaioubunruiCd());
        //scDataBO[i].setTaioubunruiNm(supportInfoSearchResultBO.getTaioubunruiNm());
        //scDataBO[i].setTaiouEndBnm(supportInfoSearchResultBO.getTaiouEndBnm());
        //scDataBO[i].setTaiouEndKnm(supportInfoSearchResultBO.getTaiouEndKnm());
        //scDataBO[i].setTaiouEndNm(supportInfoSearchResultBO.getTaiouEndNm());
        //scDataBO[i].setTaiouHakkouBnm(supportInfoSearchResultBO.getTaiouHakkouBnm());
        //scDataBO[i].setTaiouHakkouKnm(supportInfoSearchResultBO.getTaiouHakkouKnm());
        //scDataBO[i].setTaiouHakkouMdt(supportInfoSearchResultBO.getTaiouHakkouMdt());
        //scDataBO[i].setTaiouHakkouNm(supportInfoSearchResultBO.getTaiouHakkouNm());
        //scDataBO[i].setTaiouId(supportInfoSearchResultBO.getTaiouId());
        //scDataBO[i].setTaiouJyoutai(supportInfoSearchResultBO.getTaiouJyoutai());
        //scDataBO[i].setTaiouKanMdt(supportInfoSearchResultBO.getTaiouKanMdt());
        //scDataBO[i].setTaiouNo(supportInfoSearchResultBO.getTaiouNo());
        //scDataBO[i].setTaiouSotNm(supportInfoSearchResultBO.getTaiouSotNm());
        //scDataBO[i].setTaiouYusenCd(supportInfoSearchResultBO.getTaiouYusenCd());
        scDataBO[i].setScHikitugiFlg(SC_SAIHIKITSUGI);
        scDataBO[i].setTaiouId(supportInfoSearchResultBO.getTaiouId());
        scDataBO[i].setOpcSbtCd(supportInfoSearchResultBO.getOpssbtCd());
        // CW22-0202SI 修正終了
    }
    /**
     * <p>[概 要] 情報一覧リストテーブルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報一覧リストテーブル
     */
    protected abstract BaseSupportInfoListTable getInfoTable();

    /**
     * <p>[概 要] 情報一覧リストテーブル(バッファ)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報一覧リストテーブル
     */
    protected abstract BaseSupportInfoListTable getBufferInfoTable();

    // IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 情報一覧リストテーブルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報一覧リストテーブル
     */
    protected abstract BaseSupportInfoListTable getStayInfoTable();
    // IV-V1-2-1 追加終了

    /**
     * <p>[概 要] フォーカス移動順序を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected abstract void setFocusControl();

    /**
     * <p>[概 要] コンポーネントの初期化処理を行ないます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected abstract void initializeComponent();

    /**
     * <p>[概 要] サーバ検索直後表示フラグです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected int svrComFlag = 0;

    /**
     * <p>[概 要] 並べ替え条件入力画面から遷移パラメータ情報を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSortCondInputCP 並べ替え条件入力画面から受け取った遷移パラメータ情報
     */
    public void sortCondInputCallBack(SortCondInputCP newSortCondInputCP) {
        // 前回の遷移パラメータ情報と同じ場合
        if (!newSortCondInputCP.hasChanged()) {
            return;
        }

        // 並べ替え条件入力画面から受け取った遷移パラメータ情報を取得
        this.sortCondInputCP = newSortCondInputCP;
        sort();
    }

    /**
     * <p>[概 要] 並べ替え条件入力画面へ譲渡する遷移パラメータ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並べ替え条件入力画面へ譲渡する遷移パラメータ情報
     */
    public SortCondInputCP getSortCondInputCP() {

        // CWK2-0160SI4 追加開始
        // 遷移パラメータ情報がない場合
        if (sortCondInputCP == null) {

            // 遷移パラメータ情報を生成
            sortCondInputCP = new SortCondInputCP();
        }
        // CWK2-0160SI4 追加終了
        return sortCondInputCP;
    }

    /**
     * <p>[概 要] 一覧表示用リストデータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 一覧表示用リストデータ
     */
    protected List getListData() {
        return listData;
    }

    /**
     * <p>[概 要] 一覧表示用リストデータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newListData 一覧表示用リストデータ
     */
    protected void setListData(List newListData) {
        listData = newListData;
    }

    /**
     * <p>[概 要] 一覧表示用テーブルを非同期で更新します。</p>
     * <p>[詳 細] テーブルを更新する際にはこのメソッドを実行してください。</p>
     * <p>[備 考] 特にありません。</p>
     * @param list テーブルに反映させるリスト
     */
    protected void updateListTable(List list) {
        if (svrComFlag == 1) {
            showTableData(list);
            return;
        }
        // テーブルの更新を非同期で行う為のスレッドを生成
        SupportInfoListTableUpdThread thread = new SupportInfoListTableUpdThread(this, list);
        // テーブルの更新を非同期で行う為のスレッドを開始
        thread.start();
    }

    /**
     * <p>[概 要] 更新・削除の権限チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param search 対応情報検索結果
     * @return true 可 false 不可
     */
    protected boolean checkPermit(SupportBasicOutputBO search) {
        boolean result = false;
        try {
            result = SComScAuthorityJudge.judge(
                        search.getHaUserkbnCd(),
                        search.getHaSitenCd(), 3,
                        ClientCommonInfo.getInstance().getUserKbnCd(),
                        ClientCommonInfo.getInstance().getSitenCd() == null ? NullValueConstants.INT_NULL
                                        : ClientCommonInfo.getInstance().getSitenCd()[0], 3);
        } catch (Exception e) {
            result = false;
        }
        return result;
    }

    /**
     * <p>[概 要] 応答電文を受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 対応により追加。</p>
     * @param message 検索結果
     */
    public void receiveMessage(ICsMessage message) {
        receiveMessage(message, false);
    }

    /**
     * <p>[概 要] 応答電文を受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 検索結果
     * @param isDispCountProcessing 表示件数取得処理かどうかを示します
     */
    // CWK2-0108PT2 修正開始
//    // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正開始
////    public void receiveMessage(ICsMessage message) {
//    public void receiveMessage(ICsMessage message, boolean newDispLimitCount) {
//    // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正終了
    public void receiveMessage(ICsMessage message, boolean isDispCountProcessing) {
    // CWK2-0108PT2 修正終了

        // 応答電文を取得
        // v2_2-32 変更開始
        //resBO = (SupportInfoResBO) message;
        try {
            resBO = (SupportInfoResBO) message;
        } catch (ClassCastException e) {
            // タイマーを開始します。
            if (timerValue != NullValueConstants.LONG_NULL) {
                initTimer();
            }
            // 再表示ボタン活性化
            if (reviewButton != null) {
                reviewButton.setEnabled(true);
            }
            doSearchData(true);
            return;
        }
        // v2_2-32 変更終了

        // CWK2-0108PT2 修正開始
//        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 追加開始
//        // 表示制限件数を超えている場合(表示件数取得処理時に接続異常が発生した場合も含む)
//        if (newDispLimitCount) {
//            this.isDispLimitCount = newDispLimitCount;
//            setDisplayOn(false);
//            return;
//        }
//        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 追加終了
//
//        // 更新結果ＯＫリスト
//        rstOkList = resBO.getOkList();
//        if (!resBO.isProcessResultNormal()) {
//            int reqSbtCd = reqBO[0].getReqSbtCd();
//            // 帳票出力以外の場合、エラー発生しても、タイマーを続ける
//            if (reqSbtCd != SupportInfoReqBO.REQ_SBT_OUTPUT
//                    && reqSbtCd != SupportInfoReqBO.REQ_SBT_SEARCH) {
//                if (rstOkList != null && rstOkList.size() > 0) {
//                    svrComFlag = 1;
//                    doDisplay();
//                    svrComFlag = 0;
//                // 更新系の場合も激甚時であれば再表示を行います。
//                } else if (reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_KIJI
//                         || reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_REDO
//                         || reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_DEL
//                         || reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_END) {
//                    svrComFlag = 1;
//                    doDisplay();
//                    svrComFlag = 0;
//
//                } else {
//                    setDisplayOn(false);
//                    // タイマーを開始します。
//                    if (timerValue != NullValueConstants.LONG_NULL) {
//                        initTimer();
//                    }
//                    // 再表示ボタン活性化
//                    if (reviewButton != null) {
//                        reviewButton.setEnabled(true);
//                    }
//                }
//            } else if (reqSbtCd == SupportInfoReqBO.REQ_SBT_SEARCH) {
//                String msgId = resBO.getDialogMessageId();
//                if (msgId != null && (msgId.equals(WEST_ERROR_DIALOG)
//                        || msgId.equals(EAST_ERROR_DIALOG))) {
//                    svrComFlag = 1;
//                    doDisplay();
//                    svrComFlag = 0;
//                } else if (!initFlg) {
//                    setDisplayOn(false);
//                    // タイマーを開始します。
//                    if (timerValue != NullValueConstants.LONG_NULL) {
//                        initTimer();
//                    }
//                    // 再表示ボタン活性化
//                    if (reviewButton != null) {
//                        reviewButton.setEnabled(true);
//                    }
//                }
//            } else if (reqSbtCd == SupportInfoReqBO.REQ_SBT_OUTPUT) {
//                String msgId = resBO.getDialogMessageId();
//                if (msgId != null && (msgId.equals(WEST_ERROR_DIALOG)
//                        || msgId.equals(EAST_ERROR_DIALOG))) {
//                    dialogKind = DIALOG_KIND_OUTPUT;
//                }
//            }
//        } else {
//            if ((reqBO[0]).getReqSbtCd() != 5) {
//                svrComFlag = 1;
//                doDisplay();
//                svrComFlag = 0;
//            } else {
//                if (outputType <= 3) {
//                    // 帳票出力の場合
//                    runSupportInftoPrint();
//                } else {
//                    // ファイル出力の場合
//                    runSupportInftoFileOutput();
//                }
//            }
//        }
        // 応答電文の処理結果が正常の場合
        if (resBO.isProcessResultNormal()) {

            // 表示件数取得処理の場合
            if (isDispCountProcessing) {

                // ダイアログ種別を表示制限件数を超えたダイアログに設定
                dialogKind = DIALOG_KIND_DISP_COUNT_LIMIT;
            } else {

                // 印刷及びファイル出力で使用する出力種別を判定
                switch (outputType) {

                    // 印刷：基本情報印刷（一括）の場合
                    case OUTPUT_TYPE_BASIC_PRINT_ALL:
                    // 印刷：対応基本＋履歴情報（一括）の場合
                    case OUTPUT_TYPE_SUPPORT_PRINT_ALL:
                    // 印刷：対応基本＋履歴情報（選択）の場合
                    case OUTPUT_TYPE_SUPPORT_PRINT_SELECT:

                        // 印刷処理を実行
                        runSupportInftoPrint();
                        // 出力種別を初期化
                        outputType = NullValueConstants.INT_NULL;
                        break;
                    // ファイル出力：基本情報出力（一括）の場合
                    case OUTPUT_TYPE_BASIC_FILE_ALL:
                    // ファイル出力：対応基本＋履歴情報（一括）の場合
                    case OUTPUT_TYPE_SUPPORT_FILE_ALL:
                    // ファイル出力：対応基本＋履歴情報（選択）の場合
                    case OUTPUT_TYPE_SUPPORT_FILE_SELECT:

                        // ファイル出力処理を実行
                        runSupportInftoFileOutput();
                        // 出力種別を初期化
                        outputType = NullValueConstants.INT_NULL;
                        break;
                    // 上記以外の場合（印刷 または ファイル出力以外の場合）
                    default:

                        svrComFlag = 1;
                        doDisplay();
                        svrComFlag = 0;
                        break;
                }
            }
        // 上記以外の場合（応答電文の処理結果が異常）
        } else {

            // 表示件数取得処理の場合
            if (isDispCountProcessing) {

                //
                setDisplayOn(false);
                // ダイアログ種別を表示件数の取得異常ダイアログに設定
                dialogKind = DIALOG_KIND_DISP_COUNT_ERROR;
            } else {

                // 応答電文の要求種別 CD を判定
                switch (resBO.getReqSbtCd()) {

                    // 検索の場合
                    case SupportInfoReqBO.REQ_SBT_SEARCH:

                        if (resBO.getDialogMessageId().equals(WEST_ERROR_DIALOG)
                            || resBO.getDialogMessageId().equals(EAST_ERROR_DIALOG)) {

                            svrComFlag = 1;
                            doDisplay();
                            svrComFlag = 0;
                        } else {

                            if (!initFlg) {
                                setDisplayOn(false);
                                // タイマーを開始します。
                                if (timerValue != NullValueConstants.LONG_NULL) {
                                    initTimer();
                                }
                                // 再表示ボタン活性化
                                if (reviewButton != null) {
                                    reviewButton.setEnabled(true);
                                }
                            }
                        }
                        break;
                    // 帳票出力の場合
                    case SupportInfoReqBO.REQ_SBT_OUTPUT:

                        if (resBO.getDialogMessageId().equals(WEST_ERROR_DIALOG)
                            || resBO.getDialogMessageId().equals(EAST_ERROR_DIALOG)) {

                            // ダイアログ種別を出力関連異常ダイアログに設定
                            dialogKind = DIALOG_KIND_OUTPUT;
                        }
                        break;
                    // 上記以外の場合（検索 または 帳票出力以外の場合）
                    default:

                        svrComFlag = 1;
                        doDisplay();
                        svrComFlag = 0;
                        break;
                }
            }
        }
        // CWK2-0108PT2 修正終了
    }

    /**
     * <p>[概 要] 画面表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void doDisplay() {
        // 検索結果を一覧表示用リストに設定します。
        setListData(resBO.getBasicResultList());

        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正開始
//        // ソートを行いテーブルを更新する。
//        if (getSearchMode() == SupportInfoReqBO.SEARCH_MODE_BASIC) {
        // 機能 ID が対応情報一覧の場合
        if (getFunctionId().equals(SupportInfoListCL.FUNCTION_ID)) {
        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正終了
            filterAndSort();
        } else {
            sort();
        }
        displayOnFlg = false;

        // 初期表示のみ実行
        if (initFlg) {
            // コンボボックスの表示
            if (resBO.getComboData() != null) {
                comboBO = resBO.getComboData();
                // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正開始
//                if (getSearchMode() == SupportInfoReqBO.SEARCH_MODE_BASIC) {
                // 機能 ID が対応情報一覧の場合
                if (getFunctionId().equals(SupportInfoListCL.FUNCTION_ID)) {
                // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正終了
                    displayComboBox();
                }
            }

            // タイマー値の設定
            if (resBO.getTimerVal() != NullValueConstants.LONG_NULL) {
                timerValue = resBO.getTimerVal() * 1000;
            }
            initFlg = false;
        }

        // タイマーを開始します。
        if (timerValue != NullValueConstants.LONG_NULL) {
            initTimer();
        }

        // 再表示ボタン活性化
        if (reviewButton != null) {
            reviewButton.setEnabled(true);
        }
    }

    /**
     * <p>[概 要] 一覧情報を検索及び取得するための要求電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param processDialogVisibleFlag 処理中ダイアログを表示するかどうかを判定するフラグ
     */
    // CWK2-0108PT2 修正開始
//    public void doSearchData(boolean dialogFlg) {
    private void doSearchData(boolean processDialogVisibleFlag) {
    // CWK2-0108PT2 修正終了
        // 端末情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除開始
//        // 検索タイプ
//        String srchType = "";
//        String srchType1 = "";
//        String srchType2 = "";
//
//        if (getSearchMode() == SupportInfoReqBO.SEARCH_MODE_BASIC) {
//            srchType1 = "1111100000";
//            srchType2 = "0000100000";
//        } else if (getSearchMode() == SupportInfoReqBO.SEARCH_MODE_SERACH) {
//            srchType1 = "0000100000";
//            srchType2 = "0000100000";
//        } else if (getSearchMode() == SupportInfoReqBO.SEARCH_MODE_OUTAREA) {
//            srchType1 = "1001100000";
//            srchType2 = "0000100000";
//        }
//        srchType = (initFlg) ? srchType1 : srchType2;
        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除終了

        // 東西OPC識別区分
        int opcSbtCd = NullValueConstants.INT_NULL;
        int sitenCd = NullValueConstants.INT_NULL;
        // 検索条件BOが存在する場合
        if (searchBO != null) {
            opcSbtCd = searchBO.getOpcSbtCd();
            sitenCd = searchBO.getSitenCd();
        }
        // 検索を行います。
        boolean isAllArea = clientInfo.isAllAreasClient();
        if (isAllArea && sitenCd == NullValueConstants.INT_NULL) {
            if (MHH.isDebug()) {
                MHH.debug("●●●激甚用埋め込みデバッグ●●●");
                MHH.debug("全国ユーザです。");
            }
            reqBO = new SupportInfoReqBO[2];
            // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正開始
//            reqBO[0] = makeSearchReqBO(srchType, OpsSbtCdConstants.EAST);
//            reqBO[1] = makeSearchReqBO(srchType, OpsSbtCdConstants.WEST);
            reqBO[0] = makeSearchReqBO(OpsSbtCdConstants.EAST);
            reqBO[1] = makeSearchReqBO(OpsSbtCdConstants.WEST);
            // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正終了
        } else {
            if (opcSbtCd == NullValueConstants.INT_NULL) {
                opcSbtCd = Integer.parseInt(clientInfo.getConnOpcKbn());
            }
            if (MHH.isDebug()) {
                MHH.debug("●●●激甚用埋め込みデバッグ●●●");
                MHH.debug("東または西ユーザです。OPC = " + opcSbtCd);
            }
            reqBO = new SupportInfoReqBO[1];
            // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正開始
//            reqBO[0] = makeSearchReqBO(srchType, opcSbtCd);
            reqBO[0] = makeSearchReqBO(opcSbtCd);
            // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正終了
        }
        // 再表示ボタン不活性
        if (reviewButton != null) {
            reviewButton.setEnabled(false);
        }

        // CWK2-0108PT2 修正開始
//        // 初期表示処理を非同期で行うスレッド
//        SupportInfoListExecThread thrd = new SupportInfoListExecThread(this, reqBO, true, dialogFlg);
        // 一覧情報を検索及び取得するための処理を非同期で行うためのスレッドを開始
        SupportInfoListExecThread thrd = new SupportInfoListExecThread(this, reqBO, true, processDialogVisibleFlag);
        // CWK2-0108PT2 修正終了
        thrd.start();
    }

    /**
     * <p>[概要]一定時間経過するとリフレッシュを実行するタスクを呼びます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    protected void start() {

        // 現在のタスクを終了
        stop();

        // 新規タスクを開始
        task = new RefreshTask();
        timer.schedule(task, timerValue);
    }

    /**
     * <p>[概要]一定時間経過するとリフレッシュを実行するタスクを終了させます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    protected void stop() {
        if (task != null) {
            task.cancel();
            task = null;
        }
    }

    /**
     * <p>[概 要] タイマーの初期化処理を行ないます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initTimer() {
        if (timer == null) {
            timer = new Timer(true);
        }
        //定間隔リフレッシュをスタートさせます。
        start();
    }

    /**
     * <p>[概 要] 印刷ボタンのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void runSupportInftoPrint() {
        // データのマジ
        BaseSupportInfoListTable viewTable = getViewTable();
        List newList = viewTable.getDisplayList();
        Map fdcCardMap = new HashMap();
        Map makerOpenMap = new HashMap();
        Map rirekiInfoMap = new HashMap();
        if (resBO != null) {
            Map wkMap1 = resBO.getTaiouRirekiMap();
            if (wkMap1 != null) {
                rirekiInfoMap.putAll(wkMap1);
            }
            Map wkMap2 = resBO.getMakerKoukaiMap();
            if (wkMap2 != null) {
                makerOpenMap.putAll(wkMap2);
            }
            Map wkMap3 = resBO.getKosyoMap();
            if (wkMap3 != null) {
                fdcCardMap.putAll(wkMap3);
            }
        }
        SupportInfoResBO outputBO = new SupportInfoResBO();
        // CWK2-0108PT2 修正開始
//        if (outputType == 3) {
        // 出力種別が印刷：対応基本＋履歴情報（選択）の場合
        if (outputType == OUTPUT_TYPE_SUPPORT_PRINT_SELECT) {
        // CWK2-0108PT2 修正終了
            newList = viewTable.getCheckBoList();
        }
        outputBO.setBasicResultList(newList);
        outputBO.setTaiouRirekiMap(rirekiInfoMap);
        outputBO.setMakerKoukaiMap(makerOpenMap);
        outputBO.setKosyoMap(fdcCardMap);

        // xmlを取得します。
        String xmlFile = null;
        try {
            // v2_2-32 変更開始
            //xmlFile = SupportInfoPrintXmlHelper.getXml(outputBO, outputType);
            xmlFile = SupportInfoPrintXmlHelper.getXml(outputBO, outputType, this.getFunctionId());
            // v2_2-32 変更終了
        } catch (Exception e) {
            // CWK2-0108PT2 修正開始
//            // システム異常ログを出力
//            setErrorLog(SYSTEM_ERROR_MESSAGE, e);
//            // ダイアログ表示
//            // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正開始
////            BaseDialog dialog = BaseDialog.createDialog(this, getFunctionName(),
////                DATE_FORMAT.format(new Date()),
////                DialogConstants.BUTTON_KIND_OK,
////                DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_SHOWIE_EXCEPTION);
//            BaseDialog dialog = BaseDialog.createDialog(this,
//                                                        getFunctionName(),
//                                                        null,
//                                                        DialogConstants.BUTTON_KIND_OK,
//                                                        DialogConstants.MESSAGE_KIND_ERROR,
//                                                        MESSAGE_ID_SHOWIE_EXCEPTION);
//            // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正終了
//            dialog.showDialog();
            // システム異常ログを出力
            writeFatalErrorLog(MESSAGE_ID_SHOWIE_EXCEPTION, e);
            // エラーダイアログを表示
            showErrorDialog(MESSAGE_ID_SHOWIE_EXCEPTION);
            // CWK2-0108PT2 修正終了
            return;
        }

        try {
            // CWK2-0108PT2 修正開始
//            // html ファイル出力処理
//            SupportInfoPrintXmlHelper.outputHtml(xmlFile, getFunctionName(), getFunctionName(), outputType);
            SupportInfoPrintXmlHelper.outputHtml(xmlFile, this.getTitle(), this.getTitle(), outputType);
            // CWK2-0108PT2 修正終了
        } catch (Exception e) {
            // CWK2-0108PT2 修正開始
//            // エラーログを出力
//            setErrorLog(SYSTEM_ERROR_MESSAGE, e);
//            // ダイアログ表示
//            // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正開始
////            BaseDialog dialog = BaseDialog.createDialog(this, getFunctionName(),
////                DATE_FORMAT.format(new Date()),
////                DialogConstants.BUTTON_KIND_OK,
////                DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_SHOWIE_EXCEPTION);
//            BaseDialog dialog = BaseDialog.createDialog(this,
//                                                        getFunctionName(),
//                                                        null,
//                                                        DialogConstants.BUTTON_KIND_OK,
//                                                        DialogConstants.MESSAGE_KIND_ERROR,
//                                                        MESSAGE_ID_SHOWIE_EXCEPTION);
//            // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正終了
//            dialog.showDialog();
            // システム異常ログを出力
            writeFatalErrorLog(MESSAGE_ID_SHOWIE_EXCEPTION, e);
            // エラーダイアログを表示
            showErrorDialog(MESSAGE_ID_SHOWIE_EXCEPTION);
            // CWK2-0108PT2 修正終了
            return;
        }
    }

    /**
     * <p>[概 要] 出力ボタンのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void runSupportInftoFileOutput() {
        // データのマジ
        BaseSupportInfoListTable viewTable = getViewTable();
        List newList = viewTable.getDisplayList();
        Map fdcCardMap = new HashMap();
        Map makerOpenMap = new HashMap();
        Map rirekiInfoMap = new HashMap();
        if (resBO != null) {
            Map wkMap1 = resBO.getTaiouRirekiMap();
            if (wkMap1 != null) {
                rirekiInfoMap.putAll(wkMap1);
            }
            Map wkMap2 = resBO.getMakerKoukaiMap();
            if (wkMap2 != null) {
                makerOpenMap.putAll(wkMap2);
            }
            Map wkMap3 = resBO.getKosyoMap();
            if (wkMap3 != null) {
                fdcCardMap.putAll(wkMap3);
            }
        }
        SupportInfoResBO outputBO = new SupportInfoResBO();
        // CWK2-0108PT2 修正開始
//        if (outputType == 6) {
        // 出力種別がファイル出力：対応基本＋履歴情報（選択）の場合
        if (outputType == OUTPUT_TYPE_SUPPORT_FILE_SELECT) {
        // CWK2-0108PT2 修正終了
            // 基本＋履歴（選択のみ）
            newList = viewTable.getCheckBoList();
        }
        outputBO.setBasicResultList(newList);
        outputBO.setTaiouRirekiMap(rirekiInfoMap);
        outputBO.setMakerKoukaiMap(makerOpenMap);
        outputBO.setKosyoMap(fdcCardMap);
        try {
            // CWK2-0108PT2 修正開始
//            // ファイル出力を行います。
//            SupportInfoListFileOutput.outputCsvMain(outputBO, this, getFunctionName(), outputType - 3);
            SupportInfoListFileOutput.outputCsvMain(outputBO, this, this.getTitle(), outputType - 3);
            // CWK2-0108PT2 修正終了
        } catch (Exception exception) {
            // CWK2-0108PT2 修正開始
//            // 処理異常ログを出力
//            setErrorMsgDlg(exception, FAILED_CSVOUT_ERROR);
            // システム異常ログを出力
            writeFatalErrorLog(FAILED_CSVOUT_ERROR, exception);
            // エラーダイアログを表示
            showErrorDialog(FAILED_CSVOUT_ERROR);
            // CWK2-0108PT2 修正終了
        }
    }

    /**
     * <p>[概 要] サーバ側への送信（更新）を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqSbtCd 要求種別 CD
     */
    private void taiouUpdate(int reqSbtCd) {
        // メーカ公開情報初期化
        //CWK2-0103MA 削除開始
        //keihouTyuList = new ArrayList();
        //CWK2-0103MA 削除終了
        makerOpenList = new ArrayList();
        // 端末情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
        int opcSbtCd = NullValueConstants.INT_NULL;
        int sitenCd = NullValueConstants.INT_NULL;
        // 検索条件BOが存在する場合
        if (searchBO != null) {
            opcSbtCd = searchBO.getOpcSbtCd();
            sitenCd = searchBO.getSitenCd();
        }
        // 検索を行います。
        boolean isAllArea = clientInfo.isAllAreasClient();
        if (isAllArea && sitenCd == NullValueConstants.INT_NULL) {

            if (MHH.isDebug()) {
                MHH.debug("全国端末です");
            }

            // 全国端末の場合のリクエスト情報を設定します。
            reqBO = makeAllUpdateReqBO(reqSbtCd);

        } else {
            if (opcSbtCd == NullValueConstants.INT_NULL) {
                opcSbtCd = Integer.parseInt(clientInfo.getConnOpcKbn());
            }
            if (MHH.isDebug()) {
                MHH.debug("全国端末ではありません");
            }
            reqBO = new SupportInfoReqBO[1];
            reqBO[0] = makeUpdateReqBO(reqSbtCd, opcSbtCd);
        }

        if (MHH.isDebug()) {
            for (int i = 0; i < reqBO.length; i++) {
                MHH.debug("リクエストデータ" + reqBO[i].toString());
            }
        }

        // 記事等一括設定、再対応はメーカ公開のチェックをしません。
        if (reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_KIJI
                || reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_REDO) {
            // CWK2-0108PT2 修正開始
//            // 更新処理を非同期で行うスレッド
//            sendRequestToSever(reqSbtCd);
            sendRequestToSever(false);
            // CWK2-0108PT2 修正終了
        } else if (reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_DEL
                || reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_END) {
            // メーカ公開チェック
            checkMakeOpen(reqSbtCd);
        }
    }

    /**
     * <p>[概 要] 検索するための要求電文を生成し、返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西 OPC 識別 CD
     * @return 検索するための要求電文
     */
    // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正開始
//    protected SupportInfoReqBO makeSearchReqBO(String srchType, int opcKbn) {
    private SupportInfoReqBO makeSearchReqBO(int newOpcSbtCd) {
    // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正終了

        // リクエストＢＯを作成
        SupportInfoReqBO requestBO = getRequestBO(newOpcSbtCd);

        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 追加開始
        // 機能 ID が対応情報一覧の場合
        if (getFunctionId().equals(SupportInfoListCL.FUNCTION_ID)) {

            // 検索モードを対応情報一覧の件数取得に設定
            requestBO.setSearchMode(SupportInfoReqBO.SEARCH_COUNT_BASIC);

            // 初期表示の場合
            if (initFlg) {
                // 検索タイプを対応情報一覧の初期表示に設定
                requestBO.setSrchType("1111100000");
            } else {
                // 検索タイプを対応情報一覧の再表示に設定
                requestBO.setSrchType("0000100000");
            }
        // 機能 ID が監視対象エリア外重要対応情報一覧の場合
        } else if (getFunctionId().equals(MonitorOutAreaMainSupportInfoListCL.FUNCTION_ID)) {

            // 検索モードを監視対象エリア外重要対応情報一覧の件数取得に設定
            requestBO.setSearchMode(SupportInfoReqBO.SEARCH_COUNT_OUTAREA);

            // 初期表示の場合
            if (initFlg) {
                // 検索タイプを監視対象エリア外重要対応情報一覧の初期表示に設定
                requestBO.setSrchType("1001100000");
            } else {
                // 検索タイプを監視対象エリア外重要対応情報一覧の再表示に設定
                requestBO.setSrchType("0000100000");
            }
        // 機能 ID が上記以外(対応情報検索一覧)の場合
        } else {

            // 検索モードを対応情報検索一覧の件数取得に設定
            requestBO.setSearchMode(SupportInfoReqBO.SEARCH_COUNT_SERACH);

            // 初期表示の場合
            if (initFlg) {
                // 検索タイプを対応情報検索一覧の初期表示に設定
                // CWK2-0261PT2 修正開始
//                requestBO.setSrchType("0000100000");
                requestBO.setSrchType("0001100000");
                // CWK2-0261PT2 修正終了
            } else {
                // 検索タイプを対応情報検索一覧の再表示に設定
                requestBO.setSrchType("0000100000");
            }
        }
        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 追加終了

        // CWK2-0108PT2 修正開始
//        // 対応要求種別CDをセット
//        requestBO.setReqSbtCd(0);
        requestBO.setReqSbtCd(SupportInfoReqBO.REQ_SBT_SEARCH);
        // CWK2-0108PT2 修正終了

        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除開始
//        // コンボボックスの検索タイプをセットします。
//        requestBO.setSrchType(srchType);
        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除終了

        // 処理区分をセット
        requestBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
        return requestBO;
    }

    /**
     * <p>[概 要] 検索するための要求電文を生成し、返します。</p>
     * <p>詳 細] 特にありません。</p>
     * <p>備 考] 特にありません。</p>
     * @param reqSbtCd 要求種別 CD
     * @return 検索するための要求電文
     */
    private SupportInfoReqBO[] makeAllUpdateReqBO(int reqSbtCd) {

        // リクエストＢＯを作成
        SupportInfoReqBO[] requestBO = null;

        // 東西データ格納リスト
        List eastDataLst = new ArrayList();
        List westDataLst = new ArrayList();

        // チェックされたデータリストを取得します。
        BaseSupportInfoListTable viewTable = getViewTable();
        List updlis = viewTable.getCheckBoList();

        // 東西のデータがあるかを判定します。(暫定：対応基本番号のWかEで判断)
        for (int i = 0; i < updlis.size(); i++) {

            // 各レコードのOPC種別CD取得
            int opsCd = ((SupportBasicOutputBO) updlis.get(i)).getOpssbtCd();

            // 東のデータの場合
            if (OpsSbtCdConstants.EAST == opsCd) {
                // 東のリストにデータを格納します。
                eastDataLst.add(updlis.get(i));

            // 西のデータの場合
            } else if (OpsSbtCdConstants.WEST == opsCd) {
                // 西のリストにデータを格納します。
                westDataLst.add(updlis.get(i));

            }
        }

        /*
         *  ▼東西のデータをサーバに飛ばす際は、東⇒西の順番でなければ、
         *    エラーダイアログが東西逆に出てくるロジックになっています。
         */
        // 東西データの存在によって作成するリクエストデータの配列数を分けます。
        // 東西データともにある場合
        if (eastDataLst.size() > 0 && westDataLst.size() > 0) {
            if (MHH.isDebug()) {
                MHH.debug("東西データ設定します。");
            }
            requestBO = new SupportInfoReqBO[2];
            requestBO[0] = makeUpdateReqBO(reqSbtCd, OpsSbtCdConstants.EAST, eastDataLst);
            requestBO[1] = makeUpdateReqBO(reqSbtCd, OpsSbtCdConstants.WEST, westDataLst);

        // 東のみデータが存在する場合
        } else if (eastDataLst.size() > 0 && westDataLst.size() == 0) {
            if (MHH.isDebug()) {
                MHH.debug("東データ設定します。");
            }
            requestBO = new SupportInfoReqBO[2];
            requestBO[0] = makeUpdateReqBO(reqSbtCd, OpsSbtCdConstants.EAST);
            requestBO[1] = makeUpdateReqBO(reqSbtCd, OpsSbtCdConstants.WEST, null);

        // 西のみデータが存在する場合
        } else if (eastDataLst.size() == 0 && westDataLst.size() > 0) {
            if (MHH.isDebug()) {
                MHH.debug("西データ設定します。");
            }
            requestBO = new SupportInfoReqBO[2];
            requestBO[0] = makeUpdateReqBO(reqSbtCd, OpsSbtCdConstants.EAST, null);
            requestBO[1] = makeUpdateReqBO(reqSbtCd, OpsSbtCdConstants.WEST);

        }
        return requestBO;
    }

    /**
     * <p>概 要] 対応情報を更新するための要求電文を生成し、返します。</p>
     * <p>詳 細] 特にありません。</p>
     * <p>備 考] 特にありません。</p>
     * @param reqSbtCd 要求種別 CD
     * @param opcKbn  東西 OPC 識別 CD
     * @return 対応情報を更新するための要求電文
     */
    private SupportInfoReqBO makeUpdateReqBO(int reqSbtCd, int opcKbn) {

        // リクエストＢＯを作成
        SupportInfoReqBO requestBO = getRequestBO(opcKbn);

        //対応要求種別CDをセット
        requestBO.setReqSbtCd(reqSbtCd);
        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除開始
//        // 更新データリストを作ります。
//        boolean chkKengenFlg = false;
//        if (reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_KIJI
//                || reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_DEL) {
//            chkKengenFlg = true;
//        }
        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除終了
        // チェックされたデータリスト
        BaseSupportInfoListTable viewTable = getViewTable();
        List updlis = viewTable.getCheckBoList();

        // メーカ公開のチェック
        if (reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_DEL
                || reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_END) {
            setMakerOpenKeihouTyuList(updlis);
        }

        // 対応基本IDリストをセットします。
        if (updlis != null && updlis.size() > 0) {
            long[] taiouIdList = new long[updlis.size()];
            String[] taiouNoList = new String[updlis.size()];
            SupportBasicOutputBO[] taiouDataList = new SupportBasicOutputBO[updlis.size()];
            for (int i = 0; i < updlis.size(); i++) {
                taiouIdList[i] = ((SupportBasicOutputBO) updlis.get(i)).getTaiouId();
                taiouNoList[i] = ((SupportBasicOutputBO) updlis.get(i)).getTaiouNo();
                taiouDataList[i] = new SupportBasicOutputBO();
                taiouDataList[i].setTaiouId(((SupportBasicOutputBO) updlis.get(i)).getTaiouId());
                taiouDataList[i].setTaiouNo(((SupportBasicOutputBO) updlis.get(i)).getTaiouNo());
                taiouDataList[i].setSitenCd(((SupportBasicOutputBO) updlis.get(i)).getSitenCd());
                taiouDataList[i].setSitenRid(((SupportBasicOutputBO) updlis.get(i)).getSitenRid());
                taiouDataList[i].setEigyoCd(((SupportBasicOutputBO) updlis.get(i)).getEigyoCd());
                taiouDataList[i].setEigyoRid(((SupportBasicOutputBO) updlis.get(i)).getEigyoRid());
                taiouDataList[i].setScCd(((SupportBasicOutputBO) updlis.get(i)).getScCd());
                taiouDataList[i].setScRid(((SupportBasicOutputBO) updlis.get(i)).getScRid());
                taiouDataList[i].setBillId(((SupportBasicOutputBO) updlis.get(i)).getBillId());
                taiouDataList[i].setBillRid(((SupportBasicOutputBO) updlis.get(i)).getBillRid());
                //CWK2-0027MA 修正開始
                //taiouDataList[i].setBillTaNm(((SupportBasicOutputBO) updlis.get(i)).getBillTaNm());
                taiouDataList[i].setBillTaNm(
                        cnvStringNmtoNullHand(((SupportBasicOutputBO) updlis.get(i)).getBillTaNm()));
                //CWK2-0027MA 修正終了
                taiouDataList[i].setOpssbtCd(((SupportBasicOutputBO) updlis.get(i)).getOpssbtCd());

                // イベント履歴登録用にリクエストパラメータの設定を追加します。
                taiouDataList[i].setFloorCd(((SupportBasicOutputBO) updlis.get(i)).getFloorCd());
                //CWK2-0027MA 修正開始
                //taiouDataList[i].setFloorTaNm(((SupportBasicOutputBO) updlis.get(i)).getFloorTaNm());
                taiouDataList[i].setFloorTaNm(
                        cnvStringNmtoNullHand(((SupportBasicOutputBO) updlis.get(i)).getFloorTaNm()));
                //CWK2-0027MA 修正開始
                taiouDataList[i].setSotiId(((SupportBasicOutputBO) updlis.get(i)).getSotiId());
                //CWK2-0027MA 修正開始
                //taiouDataList[i].setTaiouSotNm(((SupportBasicOutputBO) updlis.get(i)).getTaiouSotNm());
                taiouDataList[i].setTaiouSotNm(
                        cnvStringNmtoNullHand(((SupportBasicOutputBO) updlis.get(i)).getTaiouSotNm()));
                //CWK2-0027MA 修正終了
                taiouDataList[i].setSisnkaiBkRid(((SupportBasicOutputBO) updlis.get(i)).getSisnkaiBkRid());
                taiouDataList[i].setSisnkaiSotaCd(((SupportBasicOutputBO) updlis.get(i)).getSisnkaiSotaCd());
                taiouDataList[i].setSisnjgshCd(((SupportBasicOutputBO) updlis.get(i)).getSisnjgshCd());
                //CWK2-0027MA 修正開始
                //taiouDataList[i].setSisnkaiTaNm(((SupportBasicOutputBO) updlis.get(i)).getSisnkaiTaNm());
                //taiouDataList[i].setKeihouTaNm(((SupportBasicOutputBO) updlis.get(i)).getKeihouTaNm());
                //taiouDataList[i].setTaioubunruiNm(((SupportBasicOutputBO) updlis.get(i)).getTaioubunruiNm());
                //taiouDataList[i].setKeihousbtNm(((SupportBasicOutputBO) updlis.get(i)).getKeihousbtNm());
                taiouDataList[i].setSisnkaiTaNm(
                        cnvStringNmtoNullHand(((SupportBasicOutputBO) updlis.get(i)).getSisnkaiTaNm()));
                taiouDataList[i].setKeihouTaNm(
                        cnvStringNmtoNullHand(((SupportBasicOutputBO) updlis.get(i)).getKeihouTaNm()));
                taiouDataList[i].setTaioubunruiNm(
                        cnvStringNmtoNullHand(((SupportBasicOutputBO) updlis.get(i)).getTaioubunruiNm()));
                taiouDataList[i].setKeihousbtNm(
                        cnvStringNmtoNullHand(((SupportBasicOutputBO) updlis.get(i)).getKeihousbtNm()));
                //CWK2-0027MA 修正終了
                //CWK2-0027MA 追加開始
                taiouDataList[i].setKsouchiRid(((SupportBasicOutputBO) updlis.get(i)).getKsouchiRid());
                taiouDataList[i].setSisnkaiCd(((SupportBasicOutputBO) updlis.get(i)).getSisnkaiCd());
                taiouDataList[i].setSisnkaiSoRid(((SupportBasicOutputBO) updlis.get(i)).getSisnkaiSoRid());
                taiouDataList[i].setSisnjgshRid(((SupportBasicOutputBO) updlis.get(i)).getSisnjgshRid());
                //CWK2-0027MA 追加終了
            }
            requestBO.setTaiouIdList(taiouIdList);
            requestBO.setTaiouNoList(taiouNoList);
            requestBO.setTaiouDataList(taiouDataList);
        } else {
            requestBO.setTaiouIdList(null);
        }
        // 対応完了の場合
        if (reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_END) {
            if (endInfoCp != null) {
                requestBO.setTaiouEndKnm(endInfoCp.getTaiouEndKnm());
                requestBO.setTaiouEndBnm(endInfoCp.getTaiouEndBnm());
                requestBO.setTaiouEndNm(endInfoCp.getTaiouEndNm());
            }
        } else if (reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_KIJI) {
            // 記事等一括設定の場合
            if (kijiInfoMap != null) {
                if (kijiInfoMap.get(SettingBlackoutDialog.KIJI) != null) {
                    requestBO.setKiji400(kijiInfoMap.get(SettingBlackoutDialog.KIJI).toString());
                }
                if (kijiInfoMap.get(SettingBlackoutDialog.SYUKEI_KBN) != null) {
                    requestBO.setSyukeiKbn(kijiInfoMap.get(SettingBlackoutDialog.SYUKEI_KBN).toString());
                }
                if (kijiInfoMap.get(SettingBlackoutDialog.TIDEN_GENIN) != null) {
                    requestBO.setTidenGein(kijiInfoMap.get(SettingBlackoutDialog.TIDEN_GENIN).toString());
                }
                if (kijiInfoMap.get(SettingBlackoutDialog.UPDATE_FLG) != null) {
                    String updateFlg = kijiInfoMap.get(SettingBlackoutDialog.UPDATE_FLG).toString();
                    requestBO.setTidenGeinFlg(updateFlg.substring(0, 1).equals("1"));
                    requestBO.setSyukeiKbnFlg(updateFlg.substring(1, 2).equals("1"));
                    requestBO.setKiji400Flg(updateFlg.substring(2, 3).equals("1"));
                }
            }
        }

        // 検索タイプをセットします。
        requestBO.setSrchType("0000100000");

        // 処理区分をセット
        requestBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
        return requestBO;
    }

    /**
     * <p>概 要] 対応情報を更新するための要求電文を生成し、返します。</p>
     * <p>詳 細] 特にありません。</p>
     * <p>備 考] 特にありません。</p>
     * @param reqSbtCd 要求種別 CD
     * @param opcKbn  東西 OPC 識別 CD
     * @param updlis 東西に分けられた情報
     * @return 対応情報を更新するための要求電文
     */
    private SupportInfoReqBO makeUpdateReqBO(int reqSbtCd, int opcKbn, List updlis) {

        // リクエストＢＯを作成
        SupportInfoReqBO requestBO = getRequestBO(opcKbn);

        //対応要求種別CDをセット
        requestBO.setReqSbtCd(reqSbtCd);
        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除開始
//        // 更新データリストを作ります。
//        boolean chkKengenFlg = false;
//        if (reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_KIJI
//                || reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_DEL) {
//            chkKengenFlg = true;
//        }
        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除終了

        // メーカ公開のチェック
        if (updlis != null
                && (reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_DEL
                || reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_END)) {
            setMakerOpenKeihouTyuList(updlis);
        }

        // 対応基本IDリストをセットします。
        if (updlis != null && updlis.size() > 0) {
            long[] taiouIdList = new long[updlis.size()];
            String[] taiouNoList = new String[updlis.size()];
            SupportBasicOutputBO[] taiouDataList = new SupportBasicOutputBO[updlis.size()];
            for (int i = 0; i < updlis.size(); i++) {
                taiouIdList[i] = ((SupportBasicOutputBO) updlis.get(i)).getTaiouId();
                taiouNoList[i] = ((SupportBasicOutputBO) updlis.get(i)).getTaiouNo();
                taiouDataList[i] = new SupportBasicOutputBO();
                taiouDataList[i].setTaiouId(((SupportBasicOutputBO) updlis.get(i)).getTaiouId());
                taiouDataList[i].setTaiouNo(((SupportBasicOutputBO) updlis.get(i)).getTaiouNo());
                taiouDataList[i].setSitenCd(((SupportBasicOutputBO) updlis.get(i)).getSitenCd());
                taiouDataList[i].setSitenRid(((SupportBasicOutputBO) updlis.get(i)).getSitenRid());
                taiouDataList[i].setEigyoCd(((SupportBasicOutputBO) updlis.get(i)).getEigyoCd());
                taiouDataList[i].setEigyoRid(((SupportBasicOutputBO) updlis.get(i)).getEigyoRid());
                taiouDataList[i].setScCd(((SupportBasicOutputBO) updlis.get(i)).getScCd());
                taiouDataList[i].setScRid(((SupportBasicOutputBO) updlis.get(i)).getScRid());
                taiouDataList[i].setBillId(((SupportBasicOutputBO) updlis.get(i)).getBillId());
                taiouDataList[i].setBillRid(((SupportBasicOutputBO) updlis.get(i)).getBillRid());
                //CWK2-0027MA 修正開始
                //taiouDataList[i].setBillTaNm(((SupportBasicOutputBO) updlis.get(i)).getBillTaNm());
                taiouDataList[i].setBillTaNm(
                        cnvStringNmtoNullHand(((SupportBasicOutputBO) updlis.get(i)).getBillTaNm()));
                //CWK2-0027MA 修正終了

                // イベント履歴登録用にリクエストパラメータの設定を追加します。
                taiouDataList[i].setFloorCd(((SupportBasicOutputBO) updlis.get(i)).getFloorCd());
                //CWK2-0027MA 修正開始
                //taiouDataList[i].setFloorTaNm(((SupportBasicOutputBO) updlis.get(i)).getFloorTaNm());
                taiouDataList[i].setFloorTaNm(
                        cnvStringNmtoNullHand(((SupportBasicOutputBO) updlis.get(i)).getFloorTaNm()));
                //CWK2-0027MA 修正終了
                taiouDataList[i].setSotiId(((SupportBasicOutputBO) updlis.get(i)).getSotiId());
                //CWK2-0027MA 修正開始
                //taiouDataList[i].setTaiouSotNm(((SupportBasicOutputBO) updlis.get(i)).getTaiouSotNm());
                taiouDataList[i].setTaiouSotNm(
                        cnvStringNmtoNullHand(((SupportBasicOutputBO) updlis.get(i)).getTaiouSotNm()));
                //CWK2-0027MA 修正終了
                taiouDataList[i].setSisnkaiBkRid(((SupportBasicOutputBO) updlis.get(i)).getSisnkaiBkRid());
                taiouDataList[i].setSisnkaiSotaCd(((SupportBasicOutputBO) updlis.get(i)).getSisnkaiSotaCd());
                taiouDataList[i].setSisnjgshCd(((SupportBasicOutputBO) updlis.get(i)).getSisnjgshCd());
                //CWK2-0027MA 修正開始
                //taiouDataList[i].setSisnkaiTaNm(((SupportBasicOutputBO) updlis.get(i)).getSisnkaiTaNm());
                //taiouDataList[i].setKeihouTaNm(((SupportBasicOutputBO) updlis.get(i)).getKeihouTaNm());
                //taiouDataList[i].setTaioubunruiNm(((SupportBasicOutputBO) updlis.get(i)).getTaioubunruiNm());
                //taiouDataList[i].setKeihousbtNm(((SupportBasicOutputBO) updlis.get(i)).getKeihousbtNm());
                taiouDataList[i].setSisnkaiTaNm(
                        cnvStringNmtoNullHand(((SupportBasicOutputBO) updlis.get(i)).getSisnkaiTaNm()));
                taiouDataList[i].setKeihouTaNm(
                        cnvStringNmtoNullHand(((SupportBasicOutputBO) updlis.get(i)).getKeihouTaNm()));
                taiouDataList[i].setTaioubunruiNm(
                        cnvStringNmtoNullHand(((SupportBasicOutputBO) updlis.get(i)).getTaioubunruiNm()));
                taiouDataList[i].setKeihousbtNm(
                        cnvStringNmtoNullHand(((SupportBasicOutputBO) updlis.get(i)).getKeihousbtNm()));
                //CWK2-0027MA 修正終了
                //CWK2-0027MA 追加開始
                taiouDataList[i].setKsouchiRid(((SupportBasicOutputBO) updlis.get(i)).getKsouchiRid());
                taiouDataList[i].setSisnkaiCd(((SupportBasicOutputBO) updlis.get(i)).getSisnkaiCd());
                taiouDataList[i].setSisnkaiSoRid(((SupportBasicOutputBO) updlis.get(i)).getSisnkaiSoRid());
                taiouDataList[i].setSisnjgshRid(((SupportBasicOutputBO) updlis.get(i)).getSisnjgshRid());
                //CWK2-0027MA 追加終了
            }
            requestBO.setTaiouIdList(taiouIdList);
            requestBO.setTaiouNoList(taiouNoList);
            requestBO.setTaiouDataList(taiouDataList);
        } else {
            requestBO.setTaiouIdList(null);
        }
        // 対応完了の場合
        if (reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_END) {
            if (endInfoCp != null) {
                requestBO.setTaiouEndKnm(endInfoCp.getTaiouEndKnm());
                requestBO.setTaiouEndBnm(endInfoCp.getTaiouEndBnm());
                requestBO.setTaiouEndNm(endInfoCp.getTaiouEndNm());
            }
        } else if (reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_KIJI) {
            // 記事等一括設定の場合
            if (kijiInfoMap != null) {
                if (kijiInfoMap.get(SettingBlackoutDialog.KIJI) != null) {
                    requestBO.setKiji400(kijiInfoMap.get(SettingBlackoutDialog.KIJI).toString());
                }
                if (kijiInfoMap.get(SettingBlackoutDialog.SYUKEI_KBN) != null) {
                    requestBO.setSyukeiKbn(kijiInfoMap.get(SettingBlackoutDialog.SYUKEI_KBN).toString());
                }
                if (kijiInfoMap.get(SettingBlackoutDialog.TIDEN_GENIN) != null) {
                    requestBO.setTidenGein(kijiInfoMap.get(SettingBlackoutDialog.TIDEN_GENIN).toString());
                }
                if (kijiInfoMap.get(SettingBlackoutDialog.UPDATE_FLG) != null) {
                    String updateFlg = kijiInfoMap.get(SettingBlackoutDialog.UPDATE_FLG).toString();
                    requestBO.setTidenGeinFlg(updateFlg.substring(0, 1).equals("1"));
                    requestBO.setSyukeiKbnFlg(updateFlg.substring(1, 2).equals("1"));
                    requestBO.setKiji400Flg(updateFlg.substring(2, 3).equals("1"));
                }
            }
        }
        // 検索タイプをセットします。
        requestBO.setSrchType("0000100000");

        // 処理区分をセット
        requestBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
        return requestBO;
    }

    /**
     * <p>概 要] 印刷及びファイル出力するための要求電文を生成し、返します。</p>
     * <p>詳 細] 特にありません。</p>
     * <p>備 考] 特にありません。</p>
     * @param opcKbn  東西 OPC 識別 CD
     * @param outPutData 出力データ
     * @param ishistoryOutput 履歴出力かどうかを示します
     * @return 印刷及びファイル出力するための要求電文
     */
    // CWK2-0164SP,CWK2-0165SP 修正開始
//    protected SupportInfoReqBO makeOutPutReqBO(int opcKbn, List outPutData, int historyFlg) {
    private SupportInfoReqBO makeOutPutReqBO(int opcKbn, List outPutData, boolean ishistoryOutput) {
    // CWK2-0164SP,CWK2-0165SP 修正終了

        // リクエストＢＯを作成
        SupportInfoReqBO requestBO = getRequestBO(opcKbn);

        // CWK2-0164SP,CWK2-0165SP 追加開始
        // 履歴出力の場合
        if (ishistoryOutput) {

            // 機能 ID が対応情報一覧の場合
            if (getFunctionId().equals(SupportInfoListCL.FUNCTION_ID)) {

                // 検索モードを対応情報一覧の件数取得に設定
                requestBO.setSearchMode(SupportInfoReqBO.SEARCH_COUNT_BASIC);
            // 機能 ID が監視対象エリア外重要対応情報一覧の場合
            } else if (getFunctionId().equals(MonitorOutAreaMainSupportInfoListCL.FUNCTION_ID)) {

                // 検索モードを監視対象エリア外重要対応情報一覧の件数取得に設定
                requestBO.setSearchMode(SupportInfoReqBO.SEARCH_COUNT_OUTAREA);
            // 機能 ID が上記以外(対応情報検索一覧)の場合
            } else {

                // 検索モードを対応情報検索一覧の件数取得に設定
                requestBO.setSearchMode(SupportInfoReqBO.SEARCH_COUNT_SERACH);
            }

            // 検索タイプを履歴出力に設定
            requestBO.setSrchType("0000011100");
        } else {

            // 検索タイプを基本情報出力に設定
            requestBO.setSrchType("0000001100");
        }
        // CWK2-0164SP,CWK2-0165SP 追加終了

        // 要求種別 CD を設定
        requestBO.setReqSbtCd(SupportInfoReqBO.REQ_SBT_OUTPUT);

        // CWK2-0164SP,CWK2-0165SP 削除開始
//        // コンボボックスの検索タイプをセットします。
//        String srchType = "0000001100";
//        if (historyFlg == 1) {
//            srchType = "0000011100";
//        }
//        requestBO.setSrchType(srchType);
        // CWK2-0164SP,CWK2-0165SP 削除終了

        // 処理区分をセット
        requestBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);

        // 出力データリスト
        long[] taiouId = null;
        if (outPutData.size() > 0) {
            taiouId = new long[outPutData.size()];
            for (int i = 0; i < outPutData.size(); i++) {
                SupportBasicOutputBO supportInfoSearchResultBO =
                    (SupportBasicOutputBO) outPutData.get(i);
                taiouId[i] = supportInfoSearchResultBO.getTaiouId();
            }
        }
        requestBO.setTaiouIdList(taiouId);
        return requestBO;
    }

    /**
     * <p>概 要] リクエストBOの共通項目をセットします。</p>
     * <p>詳 細] 特にありません。</p>
     * <p>備 考] 特にありません。</p>
     * @param opcKbn 東西OPC識別区分
     * @return リクエストBO
     */
    protected SupportInfoReqBO getRequestBO(int opcKbn) {

        SupportInfoReqBO requestBO = new SupportInfoReqBO();
        // メッセージIDをセットする
        requestBO.setMessageId(getMessageId());
        // 東西ＯＰＣ識別ＣＤをセット
        requestBO.setOpcSbtCd(opcKbn);
         // 端末情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
        // 端末区分を設定します。
        requestBO.setTermId(clientInfo.getTermId());
        // ユーザ区分を設定します。
        requestBO.setUserKbnCd(clientInfo.getUserKbnCd());

        // 送信元機能名をセット
        requestBO.setSenderFunctionId(getFunctionId());
        // CWK2-0108PT2 修正開始
//        requestBO.setSenderFunctionName(getFunctionName());
        requestBO.setSenderFunctionName(this.getTitle());
        // CWK2-0108PT2 修正終了

        // 検索条件BOの編集
        if (searchBO == null) {
            searchBO = new SupportInfoSearchBO();
        }
        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除開始
//        requestBO.setSearchMode(getSearchMode());
        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除終了

        // 激甚フラグを設定します。
        int gekijinFlg = (opcKbn == OpsSbtCdConstants.EAST)
                ? clientInfo.getEastOpcSvreFlag() : clientInfo.getWestOpcSvreFlag();
        requestBO.setGekijinFlg(gekijinFlg);

        // ブロック支店存在フラグ
        if (clientInfo.getSitenCd() != null && clientInfo.getSitenCd().length > 0) {
            requestBO.setSitenFlg(1);
        } else {
            requestBO.setSitenFlg(0);
        }
        // 検索条件をリクエストBOにセットします。
        requestBO.setSearchBO(searchBO);

        return requestBO;
    }


    /**
     * <p>[概 要] メーカ公開データリストを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataList 更新対象データリスト
     */
    private void setMakerOpenKeihouTyuList(List dataList) {
        if (dataList == null || dataList.size() == 0) {
            return;
        }
        for (int i = 0; i < dataList.size(); i++) {
            SupportBasicOutputBO search = (SupportBasicOutputBO)dataList.get(i);
            // メーカ公開情報
            if (search.getJohosbtFlg() == JohoSbtFlgConstants.FLAG_ON) {
                makerOpenList.add(search.getTaiouNo());
            }
            //CWK2-0103MA 削除開始
            //// 警報継続中
            //if (search.getKeizokuFlg() == KeizokuFlgConstants.ON) {
            //    keihouTyuList.add(search.getTaiouNo());
            //}
            //CWK2-0103MA 削除終了
        }
    }

    /**
     * <p>[概 要] 再表示処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDialogVisibleFlag 処理中ダイアログを表示するかどうかを判定するフラグ
     */
    // CWK2-0108PT2 修正開始
//    public void doRefreshAction(boolean dialogFlg) {
    public void doRefreshAction(boolean newDialogVisibleFlag) {
    // CWK2-0108PT2 修正終了
        // CWK2-0108PT2 修正開始
//        if (menuCount == 0 && this.isDisplayable() && this.isEnabled()) {
        // 表示中のポップアップメニューが無い 及び 自画面が活性化状態の場合
        if (menuCount == 0 && this.isEnabled()) {
        // CWK2-0108PT2 修正終了
            if (setDisplayOn(true)) {
                return;
            }
            // 現在のタスクを終了
            if (timerValue != NullValueConstants.LONG_NULL) {
                stop();
            }
            // CWK2-0108PT2 修正開始
//            doSearchData(dialogFlg);
            doSearchData(newDialogVisibleFlag);
            // CWK2-0108PT2 修正終了
        }
    }

    /**
     * <p>[概 要] 他機能より再表示処理を実行します。</p>
     * <p>[詳 細] 処理中ダイアログを非表示で再表示処理を実行します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void doRefreshAction() {
        // 処理中ダイアログを非表示で再表示を実行
        doRefreshAction(false);
    }

    /**
     * <p>[概 要] 自動再表示処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void doTimerRefresh() {
        // CWK2-0108PT2 削除開始
//        // 画面はもう既に消した場合
//        if (!this.isDisplayable()) {
//            return;
//        }
        // CWK2-0108PT2 削除終了
        // 画面がモーダル化している場合、タイマーを再作成
        if ((!this.isEnabled() || menuCount != 0)) {
            if (!displayOnFlg) {
                initTimer();
            }
            return;
        }
        // 表示中ならば、再表示を要求しない。
        if (setDisplayOn(true)) {
            return;
        }
        doSearchData(false);
    }

    /**
     * <p>[概 要] コンボボックスの表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void displayComboBox() {
        if (comboBO != null) {
            invalFlg = false;
            // 対応状態コンボボックスの作成
            List wkList = comboBO.getTaiouJyoutaiList();
            if (wkList != null && wkList.size() > 0) {
                for (int i = 1; i < wkList.size(); i++) {
                    Map wkMap = (Map)wkList.get(i);
                    int code = Integer.parseInt(wkMap.get(SupportInfoListComboBO.TAIOU_JYOUTAI).toString());
                    if (TaiouJyoutaiCdConstants.FIN == code) {
                        wkList.remove(i);
                        break;
                    }
                }
                setComboBoxList(taiouJoutaiComboBox, wkList, SupportInfoListComboBO.TAIOU_JYOUTAI,
                                SupportInfoListComboBO.TAIOU_JYOUTAI_NM, true);
            }
            // SC引継ぎコンボボックスの作成
            wkList = comboBO.getScHikitugiList();
            if (wkList != null && wkList.size() > 0) {
                setComboBoxList(scComboBox, wkList, SupportInfoListComboBO.SC_HIKITUGI_CD,
                                SupportInfoListComboBO.SC_HIKITUGI_NM, true);
            }
            invalFlg = true;
        }
    }

    /**
     * <p>[概 要] フィルター処理と並べ替え処理を同時に行い、テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void filter() {
        // 表示されているテーブルを取得します。
        // IV-V1-2-1 削除行
        //BaseSupportInfoListTable viewTable = getViewTable();
        // スクロールバーの値を取得します。
        // IV-V1-2-1 削除開始
        //sbVertValue = viewTable.getVertSB().getValue();
        //sbHorizValue = viewTable.getHorizSB().getValue();
        // IV-V1-2-1 削除終了

        String taio = taiouJoutaiComboBox.getSelectedCode();
        String sc = scComboBox.getSelectedCode();
        int iTtaio = taiouJoutaiComboBox.getSelectedIndex();
        int iSc = scComboBox.getSelectedIndex();
        if (iSc > 0) {
            infoTable.setScKbn(Integer.parseInt(sc));
            bufferInfoTable.setScKbn(Integer.parseInt(sc));
            // IV-V1-2-1 追加行
            stayInfoTable.setScKbn(Integer.parseInt(sc));
        } else {
            infoTable.setScKbn(NullValueConstants.INT_NULL);
            bufferInfoTable.setScKbn(NullValueConstants.INT_NULL);
            // IV-V1-2-1 追加行
            stayInfoTable.setScKbn(NullValueConstants.INT_NULL);
        }
        if (iTtaio > 0) {
            infoTable.setTaiouJyoutaiFlg(Integer.parseInt(taio));
            bufferInfoTable.setTaiouJyoutaiFlg(Integer.parseInt(taio));
            // IV-V1-2-1 追加行
            stayInfoTable.setScKbn(Integer.parseInt(taio));
        } else {
            infoTable.setTaiouJyoutaiFlg(NullValueConstants.INT_NULL);
            bufferInfoTable.setTaiouJyoutaiFlg(NullValueConstants.INT_NULL);
            // IV-V1-2-1 追加行
            stayInfoTable.setScKbn(NullValueConstants.INT_NULL);
        }

        // テーブルを更新
        // CWK2-0108PT2 削除開始
//        rstOkList = null;
        // CWK2-0108PT2 削除終了
        updateListTable(getListData());
    }

    /**
     * <p>[概 要] フィルター処理と並べ替え処理を同時に行い、テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void filterAndSort() {
        String taio = taiouJoutaiComboBox.getSelectedCode();
        String sc = scComboBox.getSelectedCode();
        int iTtaio = taiouJoutaiComboBox.getSelectedIndex();
        int iSc = scComboBox.getSelectedIndex();
        if (iSc > 0) {
            infoTable.setScKbn(Integer.parseInt(sc));
            bufferInfoTable.setScKbn(Integer.parseInt(sc));
            // IV-V1-2-1 追加行
            stayInfoTable.setScKbn(Integer.parseInt(sc));
        } else {
            infoTable.setScKbn(NullValueConstants.INT_NULL);
            bufferInfoTable.setScKbn(NullValueConstants.INT_NULL);
            // IV-V1-2-1 追加行
            stayInfoTable.setScKbn(NullValueConstants.INT_NULL);
        }
        if (iTtaio > 0) {
            infoTable.setTaiouJyoutaiFlg(Integer.parseInt(taio));
            bufferInfoTable.setTaiouJyoutaiFlg(Integer.parseInt(taio));
            // IV-V1-2-1 追加行
            stayInfoTable.setScKbn(Integer.parseInt(taio));
        } else {
            infoTable.setTaiouJyoutaiFlg(NullValueConstants.INT_NULL);
            bufferInfoTable.setTaiouJyoutaiFlg(NullValueConstants.INT_NULL);
            // IV-V1-2-1 追加行
            stayInfoTable.setScKbn(NullValueConstants.INT_NULL);
        }
        sort();
    }

    /**
     * <p>[概 要] 並べ替え条件入力画面の内容をもとに、一覧データの並べ替えを行ないます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void sort() {
        // 表示されているテーブルを取得します。
        // IV-V1-2-1 削除行
        //BaseSupportInfoListTable viewTable = getViewTable();
        // スクロールバーの値を取得します。
        // IV-V1-2-1 削除開始
        //sbVertValue = viewTable.getVertSB().getValue();
        //sbHorizValue = viewTable.getHorizSB().getValue();
        // IV-V1-2-1 削除終了

        if (sortCondInputCP == null) {
            ComparatorSupportInfoList comparator = new ComparatorSupportInfoList();
            // CWK2-0051 FC 修正開始
//            comparator.setParam(3, 4, 18, 1, true, true, false, false);
            // FC引継ぎフラグをソートから削除
            // IV-V1-2-3 変更開始
            // 発生日時(降順)のみに変更
//            comparator.setParam(4, 18, 1, true, false, false);
            comparator.setParam(18, 0, 0, false, true, true);
            // IV-V1-2-3 変更終了
            // CWK2-0051 FC 修正終了
            // ソート処理
            Collections.sort(getListData(), comparator);
        } else if (sortCondInputCP.getFirstSelectedIndex() != -1
            && sortCondInputCP.getSecondSelectedIndex() != -1
            && sortCondInputCP.getThirdSelectedIndex() != -1) {

            // ソートダイアログの結果を取得します
            int iFirst = sortCondInputCP.getFirstSelectedIndex();
            int iSecond = sortCondInputCP.getSecondSelectedIndex();
            int iThird = sortCondInputCP.getThirdSelectedIndex();
            boolean bFirst = sortCondInputCP.isFirstOrderAscending();
            boolean bSecond = sortCondInputCP.isSecondOrderAscending();
            boolean bThird = sortCondInputCP.isThirdOrderAscending();
            // コンパレーターの生成
            ComparatorSupportInfoList comparator = new ComparatorSupportInfoList();
            comparator.setParam(iFirst, iSecond, iThird, bFirst, bSecond, bThird);
            // ソート処理
            Collections.sort(getListData(), comparator);
        }

        // テーブルを更新
        updateListTable(getListData());
    }

    /**
     * <p>[概 要] コンボボックスにデータセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox 設定対象コンボボックス
     * @param comboData コンボボックスに設定するリスト
     * @param codeKey コードを取得するキー
     * @param nameKey 名称を取得するキー
     * @param addBlank 空欄のあるかどうか
     */
    private void setComboBoxList(BaseComboBox comboBox, List comboData,
            String codeKey, String nameKey, boolean addBlank) {
        // 一旦すべて削除
        comboBox.setEnabled(true);
        comboBox.removeAllItems();

        if (addBlank) {
        // 空の要素を追加
            BaseComboBoxItem empty = new BaseComboBoxItem("");
            comboBox.addBaseComboBoxItem(empty);
        }
        for (int i = 0; i < comboData.size(); i++) {
            Map record = (Map) comboData.get(i);
            BaseComboBoxItem item = null;
            String code = null;
            String view = null;

            // コンボボックスのコードを取得
            if (record.get(codeKey) != null) {
                code = record.get(codeKey).toString();
            }

            // コンボボックスの値を取得
            if (record.get(nameKey) != null) {
                view = record.get(nameKey).toString();
            }
            item = new BaseComboBoxItem(view, code);
            comboBox.addBaseComboBoxItem(item);
        }
    }

    /**
     * <p>[概 要] 画面の再表示フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFlg 画面表示フラグ
     * @return 画面表示フラグ
     */
    private synchronized boolean setDisplayOn(boolean newFlg) {
        if (!newFlg) {
            displayOnFlg = false;
            return false;
        } else {
            if (displayOnFlg) {
                return true;
            } else {
                displayOnFlg = true;
                return false;
            }
        }
    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] ERRログを出します。</p>
     * <p>[備 考] 処理にエラーが起きた時間を出します。</p>
     * <p>[履 歴] CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 対応により削除。</p>
     * @param errId エラーログに出力するID
     */
//    private void setErrorLog(String errId) {
//        // ログ出力
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(getFunctionName());
//        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
//        logHelper.setMessageId(errId);
//        logHelper.writeLog();
//    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] ERRログを出します。</p>
     * <p>[備 考] 処理にエラーが起きた時間を出します。</p>
     * <p>[履 歴] CWK2-0108PT2 対応により削除。</p>
     * @param errId エラーログに出力するID
     * @param ex 例外
     */
//    private void setErrorLog(String errId, Exception ex) {
//        // ログ出力
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(getFunctionName());
//        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
//        logHelper.setMessageId(errId);
//        logHelper.setException(ex);
//        logHelper.writeLog();
//    }

    /**
     * <p>[概 要] 定間隔リフレッシュ機能を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private class RefreshTask extends TimerTask {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: AbstractSupportInfoListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public RefreshTask() {
        }

        /**
         * <p>[概 要] リフレッシュを行います。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public void run() {
            // リフレッシュ処理を行う（各画面固有処理）
            doTimerRefresh();
        }
    }

    // CWK2-0142SP 追加開始
    /**
     * <p>[概 要] ＯＰＣ更新処理機能を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0142SP対応により追加。</p>
     * @param opcKbn ＯＰＣ更新フラグ
     */
    private void supportOpcChange(int opcKbn) {
        // チェックされたデータリストを取得します。
        BaseSupportInfoListTable viewTable = getViewTable();
        List updlis = viewTable.getCheckBoList();

        // ＯＰＣ更新処理機能に渡すリスト
        List opcList = new ArrayList();

        // 東西のデータがあるかを判定します。(暫定：対応基本番号のWかEで判断)
        for (int i = 0; i < updlis.size(); i++) {

            // 各レコードのOPC種別CD取得
            int opsCd = ((SupportBasicOutputBO) updlis.get(i)).getOpssbtCd();
            // 対応基本ＩＤを取得
            long taiouId = ((SupportBasicOutputBO) updlis.get(i)).getTaiouId();

            SupportOpcChangeBO bo = new SupportOpcChangeBO();
            // ＯＰＣ更新情報の設定を行う。
            bo.setTaiouId(taiouId);
            bo.setOpsDispKbn(opcKbn);
            bo.setTaiouOpcSbtCd(opsCd);
            opcList.add(bo);

        }

        SupportOpcChangeUtil.changeTaiouOpc(opcList, this);
    }

    /**
     * <p>[概要]サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * <p>[履 歴] CWK2-0142SP対応により追加。</p>
     * @param message メッセージ。
     */
    public void receiveMessage(ICsMessage[] message) {

        SupportOpcChangeListBO[] resBOs = null;

        //v2_2-50 追加行
        SupportEntryResBO[] resBOt = null;

        // 全国端末の場合
        if (message != null && message.length == 2) {
            if (MHH.isDebug()) {
                MHH.debug("全国OPCレシーブ処理");
            }
            //v2_2-50　修正開始
            //resBOs = new SupportOpcChangeListBO[2];
            if (message[0] == null || message[1] == null) {
                return;
            }

            //OPC表示又はOPC非表示を選択した場合
            if (SupportOpcChangeUtil.MESSAGE_ID.equals(message[0].getMessageId())
                    && SupportOpcChangeUtil.MESSAGE_ID.equals(message[1].getMessageId())) {
                resBOs = new SupportOpcChangeListBO[2];
                resBOs[0] = (SupportOpcChangeListBO) message[0];
                resBOs[1] = (SupportOpcChangeListBO) message[1];

                if (MHH.isDebug()) {
                    MHH.debug("１回目のエラーコード：" + resBOs[0].getProcessResult());
                    MHH.debug("２回目のエラーコード：" + resBOs[1].getProcessResult());
                }
                if (resBOs[0].isProcessResultError()
                        && resBOs[1].isProcessResultError()) {
                    return;
                }

                //SC再引継ぎを選択した場合
            } else if (MESSAGE_ID_TOROKU_KIHON.equals(message[0].getMessageId())
                    && MESSAGE_ID_TOROKU_KIHON.equals(message[1].getMessageId())) {
                resBOt = new SupportEntryResBO[2];
                resBOt[0] = (SupportEntryResBO) message[0];
                resBOt[1] = (SupportEntryResBO) message[1];

                if (MHH.isDebug()) {
                    MHH.debug("１回目のエラーコード：" + resBOt[0].getProcessResult());
                    MHH.debug("２回目のエラーコード：" + resBOt[1].getProcessResult());
                }
                if (resBOt[0].isProcessResultError()
                        && resBOt[1].isProcessResultError()) {
                    return;
                }
            } else {
                return;
            }
            //if (MHH.isDebug()) {
            //    MHH.debug("１回目のエラーコード：" + resBOs[0].getProcessResult());
            //    MHH.debug("２回目のエラーコード：" + resBOs[1].getProcessResult());
            //}
            //if (resBOs[0].isProcessResultError()
            //        && resBOs[1].isProcessResultError()) {
            //    return;
            //}
            //v2_2-50 修正終了

            // 再表示します。
            setDisplayOn(true);
            //スレッドを終了させます。
            // タイマータスクをクリアします。
            if (timerValue != NullValueConstants.LONG_NULL) {
                stop();
            }
            doSearchData(false);

        // 片OPCのみの場合
        } else if (message != null && message.length == 1) {
            if (MHH.isDebug()) {
                MHH.debug("片側OPCレシーブ処理");
            }
            //v2_2-50 修正開始
            //resBOs = new SupportOpcChangeListBO[1];

            if (message[0] == null) {
                return;
            }
            //OPC表示又はOPC非表示を選択した場合
            if (SupportOpcChangeUtil.MESSAGE_ID.equals(message[0].getMessageId())) {
                resBOs = new SupportOpcChangeListBO[1];
                resBOs[0] = (SupportOpcChangeListBO) message[0];

                if (MHH.isDebug()) {
                    MHH.debug("エラーコード：" + resBOs[0].getProcessResult());
                }
                if (resBOs[0].isProcessResultError()) {
                    return;
                }

                //SC再引継ぎを選択した場合
            } else if (MESSAGE_ID_TOROKU_KIHON.equals(message[0].getMessageId())) {
                resBOt = new SupportEntryResBO[1];
                resBOt[0] = (SupportEntryResBO) message[0];

                if (MHH.isDebug()) {
                    MHH.debug("エラーコード：" + resBOt[0].getProcessResult());
                }
                if (resBOt[0].isProcessResultError()) {
                    return;
                }
            } else {
                return;
            }

            //if (MHH.isDebug()) {
            //    MHH.debug("エラーコード：" + resBOs[0].getProcessResult());
            //}
            //if (resBOs[0].isProcessResultError()) {
            //    return;
            //}
            //v2_2-50 修正終了

            // 再表示します。
            setDisplayOn(true);
            //スレッドを終了させます。
            // タイマータスクをクリアします。
            if (timerValue != NullValueConstants.LONG_NULL) {
                stop();
            }
            doSearchData(false);

        }
    }

    /**
     * <p>[概 要] ＯＰＣ表示メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0142SP対応により追加。</p>
     * @return ＯＰＣ表示メニューアイテム
     */
    protected BaseMenuItem getSupportOpcChangeOnMenuItem() {
        if (supportOpcChangeOnMenuItem == null) {
            supportOpcChangeOnMenuItem = new BaseMenuItem();
            supportOpcChangeOnMenuItem.setText("ＯＰＣ表示");
            supportOpcChangeOnMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    // 表示されているテーブルです。
                    BaseSupportInfoListTable viewTable = getViewTable();
                    List dataList = viewTable.getCheckBoList();
                    // 激甚フラグチェック
                    if (isGekijin(dataList)) {
                        // CWK2-0108PT2 修正開始
//                        showGekijinDialog();
                        // エラーダイアログを表示
                        showErrorDialog(SEVERE_DESTRUCTION_ERROR);
                        // CWK2-0108PT2 修正終了
                        return;
                    }
                    // CWK2-0090PT2 追加開始
                    if (!checkUpperLimitValue(dataList)) {
                        // CWK2-0108PT2 修正開始
//                        showLimitErrorDialog();
                        // 複数行選択の上限値を取得
                        String selectUpperLimit = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
                        if (selectUpperLimit == null) {
                            selectUpperLimit = String.valueOf(DEFAULT_SELECT_UPPER_LIMIT);
                        }

                        // 警告ダイアログを表示
                        showWarningDialog(SELECT_UPPER_LIMIT_ERROR, new String[]{selectUpperLimit});
                        // CWK2-0108PT2 修正終了
                        return;
                    }
                    // CWK2-0090PT2 追加終了
                    supportOpcChange(SUPPORT_OPC_FLG_ON);
                }
            });
        }
        return supportOpcChangeOnMenuItem;

    }

    /**
     * <p>[概 要] ＯＰＣ非表示メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0142SP対応により追加。</p>
     * @return ＯＰＣ非表示メニューアイテム
     */
    protected BaseMenuItem getSupportOpcChangeOffMenuItem() {
        if (supportOpcChangeOffMenuItem == null) {
            supportOpcChangeOffMenuItem = new BaseMenuItem();
            supportOpcChangeOffMenuItem.setText("ＯＰＣ非表示");
            supportOpcChangeOffMenuItem.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {

                    // 表示されているテーブルです。
                    BaseSupportInfoListTable viewTable = getViewTable();
                    List dataList = viewTable.getCheckBoList();
                    // 激甚フラグチェック
                    if (isGekijin(dataList)) {
                        // CWK2-0108PT2 修正開始
//                        showGekijinDialog();
                        // エラーダイアログを表示
                        showErrorDialog(SEVERE_DESTRUCTION_ERROR);
                        // CWK2-0108PT2 修正終了
                        return;
                    }
                    // CWK2-0090PT2 追加開始
                    if (!checkUpperLimitValue(dataList)) {
                        // CWK2-0108PT2 修正開始
//                        showLimitErrorDialog();
                        // 複数行選択の上限値を取得
                        String selectUpperLimit = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
                        if (selectUpperLimit == null) {
                            selectUpperLimit = String.valueOf(DEFAULT_SELECT_UPPER_LIMIT);
                        }

                        // 警告ダイアログを表示
                        showWarningDialog(SELECT_UPPER_LIMIT_ERROR, new String[]{selectUpperLimit});
                        // CWK2-0108PT2 修正終了
                        return;
                    }
                    // CWK2-0090PT2 追加終了
                    supportOpcChange(SUPPORT_OPC_FLG_OFF);
                }
            });
        }
        return supportOpcChangeOffMenuItem;

    }
    // CWK2-0142SP 追加終了

    //CWK2-0027MA 追加開始
    /**
     * <p>[概 要] コードがnullの場合に？や－の文字列をnullに変換します。</p>
     * <p>[詳 細] 対応履歴登録時の為の逆コンバータ。</p>
     * <p>[備 考] 逆ハイフンハテナ対応の手入力用。</p>
     * @param val 変換対象の文字列
     * @return 変換後の文字列
     */
    private String cnvStringNmtoNullHand(String val) {

        if (val != null) {
            // ブランク削除
            val = val.trim();
            // 文字列にー？がある場合はnullにして返す
            if (val.length() == 1
                && (val.equals(STR_NULL) || val.equals(STR_NO_DATA))) {
                val = null;
            }
        }        // CWK2-0040SI4 修正終了

        return val;
    }
    //CWK2-0027MA 追加終了
}

/*
 * $Log: AbstractSupportInfoListCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */