package jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Map;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
//CWK2-0030FC2 追加開始
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//CWK2-0030FC2 追加終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0089 SI3 リソース改善 対応により追加
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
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
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseSpinner;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// II-V1-5-7 削除開始
//import jp.co.ntt_f.ops.client.common.mapsys.IEmScrDispReqBO;
//import jp.co.ntt_f.ops.client.common.mapsys.IMapSysTarget;
// II-V1-5-7 削除終了
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.ReadComboValueManager;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.SComMonitoringAreaParamSetter;
import jp.co.ntt_f.ops.client.support.common.StringSplitter;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilDataCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCL;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.IBilSrchCallBack;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.support.support.supportbasic.custsearch.CustSearchCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.custsearch.CustSearchinfoCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.custsearch.ICustSearchCallBack;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.support.support.supportbasic.exbizequipsrch.ExbizEquipSrchCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.exbizequipsrch.ExbizEquipSrchDelivCP;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.support.support.supportbasic.exbizequipsrch.ExbizEquipSrchTransferCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.exbizequipsrch.IExbizEquipSrchCallBack;

import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosrchlist.SupportInfoSrchListCL;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.JohosbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouYusenCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch.BilDataReqBO;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoListComboBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoResBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoSearchBO;
import jp.co.nttcom.parts.io.ComwareConfigAccessException;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応情報検索条件設定画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/2/22 リソース改善 対応。
 *            2006/05/19 CWK2-0106SP 対応。
 *            2006/08/21 CWK2-0030FC2 対応。
 *            2006/12/26 v2_2-32,49,50 変更。
 *            2008/02/19 v3_2-35 変更。
 *            2012/06/25 II-V1-5-7 変更。
 *            2026/03/09 IV-V1-2-1 削除</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平野 学 初版
 * @author 2006/2/22 千葉 哲也 CWK2-0089 SI3 リソース改善対応
 * @author 2006/05/19 西村 正英 CWK2-0106SP 対応
 * @author 2006/08/21 内海 淳 CWK2-0030FC2 対応
 * @author 2006/12/26 田中 正晃 v2_2-32,49,50 変更
 * @author 2008/02/19 阿部 雄太 v3_2-35 変更
 * @author 2012/06/25 林 範そく II-V1-5-7 変更
 * @author 2026/03/09 西川 徹   IV-V1-2-1 削除
 */
public final class SupportInfoSearchCondSetupCL extends AbstractSupportFrame
                                            // II-V1-5-7 変更開始
                                            //implements IMapSysTarget,
                                            //            IBilSrchCallBack,
                                            implements IBilSrchCallBack,
                                            // II-V1-5-7 変更終了
                                                        ICustSearchCallBack,
                                                        IExbizEquipSrchCallBack,
                                                        IMessageReceiver,
                                                        IParameterReceiver {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportInfoSearchCondSetupCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * メッセージIDです。
     */
    private static final String MESSAGE_ID = "BF0001";

    /**
     * このクラスの唯一のインスタンスを格納する変数です。
     */
    private static SupportInfoSearchCondSetupCL thisInstance = null;

    /**
     * 対応情報検索のための条件設定を行うBOです。
     */
    private SupportInfoSearchBO searchConditionBO = new SupportInfoSearchBO();

    /**
     * SupportInfoSrchSetCLの機能 ID です。
     */
    private static final String FUNCTION_ID = "F010100";

    /**
     * 機能名です。
     */
    private static final String FUNCTION_NAME = "対応情報検索条件設定画面";

    /**
     * 入力エラー（範囲）(警報発生日時)のメッセージＩＤです。
     */
    private static final String HANI_ERR_HATU_MSG = "CF11003";

    /**
     * 入力エラー（範囲）(警報復旧日時)のメッセージＩＤです。
     */
    private static final String HANI_ERR_FUKU_MSG = "CF11004";

    // CWK2-0106SP 削除開始
//    /**
//     * データ無しのメッセージＩＤです。
//     */
//    private static final String NODATA_ERR_MSG = "CZ00013";
//
//    /**
//     * 取得件数のメッセージＩＤです。
//     */
//    private static final String KENSU_MSG = "CF11001";
    // CWK2-0106SP 削除終了

    /**
     * 集計区分コンボボックスのXMLファイル名です。
     */
    private static final String TOTAL_DIV_XML = "totaldiv.xml";

    // CWK2-0106SP 削除開始
//    /**
//     * コンボボックス初期表示を制御するカウンタです。
//     */
//    private int comboCounter = -1;
//
//    /**
//     * 対応情報検索結果のリストです。
//     */
//    private List supportInfoSearchResultList = null;
    // CWK2-0106SP 削除終了

    /**
     * ビル検索の子画面から受け取った遷移パラメータです。
     */
    private List delivListBil = null;

    /**
     * お客様検索の子画面から受け取った遷移パラメータです。
     */
    private List delivListCust = null;
    // IV-V1-2-1 削除開始
    ///**
    // * 業拡設備検索の子画面から受け取った遷移パラメータです。
    // */
    //private List delivListEx = null;
    // IV-V1-2-1 削除終了
    /**
     * 顧客IDです。
     */
    private String kokyakuId = null;

    /**
     * コンテントペインです。
     */
    private BasePanel jContentPane = null;

    /**
     * 対応番号ラベルです。
     */
    private BaseLabel baseLabel1 = null;

    /**
     * 対応番号テキストフィールドです。
     */
    private BaseTextField baseTextField1 = null;

    /**
     * 警報チェックボックスです。
     */
    private BaseCheckBox baseCheckBox1 = null;

    /**
     * 対応番号パネルです。
     */
    private BasePanel jPanelTaiouNo = null;

    /**
     * 情報種別パネルです。
     */
    private BasePanel jPanel = null;

    /**
     * 申告チェックボックスです。
     */
    private BaseCheckBox baseCheckBox2 = null;

    /**
     * 問合せチェックボックスです。
     */
    private BaseCheckBox baseCheckBox3 = null;

    /**
     * 作業発見チェックボックスです。
     */
    private BaseCheckBox baseCheckBox4 = null;

    /**
     * 対応前チェックボックスです。
     */
    private BaseCheckBox baseCheckBox5 = null;

    /**
     * 対応中チェックボックスです。
     */
    private BaseCheckBox baseCheckBox6 = null;

    /**
     * 対応完了チェックボックスです。
     */
    private BaseCheckBox baseCheckBox7 = null;

    /**
     * 対応状態パネルです。
     */
    private BasePanel jPanel1 = null;

    /**
     * 重要チェックボックスです。
     */
    private BaseCheckBox baseCheckBox8 = null;

    /**
     * 一般チェックボックスです。
     */
    private BaseCheckBox baseCheckBox9 = null;

    /**
     * 保全チェックボックスです。
     */
    private BaseCheckBox baseCheckBox10 = null;

    /**
     * 優先度パネルです。
     */
    private BasePanel jPanel2 = null;

    /**
     * ～ラベルです。
     */
    private BaseLabel baseLabel = null;

    /**
     * 情報区分ラベルです。
     */
    private BaseLabel baseLabel2 = null;

    /**
     * 情報区分コンボボックスです。
     */
    private BaseComboBox baseComboBox1 = null;

    /**
     * ＳＣ引継ラベルです。
     */
    private BaseLabel baseLabel3 = null;

    /**
     * ＳＣ引継コンボボックスです。
     */
    private BaseComboBox baseComboBox2 = null;

    /**
     * エリアラベルです。
     */
    private BaseLabel baseLabel4 = null;

    /**
     * エリアコンボボックスです。
     */
    private BaseComboBox areaComboBox = null;

    /**
     * 県域ラベルです。
     */
    private BaseLabel baseLabel5 = null;

    /**
     * 県域コンボボックスです。
     */
    private BaseComboBox kenikiComboBox = null;

    /**
     * サービスセンタラベルです。
     */
    private BaseLabel baseLabel6 = null;

    /**
     * サービスセンタコンボボックスです。
     */
    private BaseComboBox scComboBox = null;

    /**
     * ビル検索ボタンです。
     */
    private BaseButton baseButton1 = null;

    /**
     * お客様検索ボタンです。
     */
    // IV-V1-2-1 削除行
    // private BaseButton baseButton2 = null;

    /**
     * 業拡設備検索ボタンです。
     */
    // IV-V1-2-1 削除行
    // private BaseButton baseButton3 = null;

    /**
     * クリアボタンです。
     */
    private BaseButton baseButton4 = null;

    /**
     * ビルラベルです。
     */
    private BaseLabel baseLabel7 = null;

    /**
     * ビルコンボボックスです。
     */
    private BaseComboBox billComboBox = null;

    /**
     * フロアラベルです。
     */
    private BaseLabel baseLabel8 = null;

    /**
     * フロアコンボボックスです。
     */
    private BaseComboBox floorComboBox = null;

    /**
     * 設備・号器ラベルです。
     */
    private BaseLabel baseLabel9 = null;

    /**
     * 設備・号器コンボボックスです。
     */
    private BaseComboBox setubiComboBox = null;

    /**
     * 資産管理会社ラベルです。
     */
    private BaseLabel baseLabel10 = null;

    /**
     * 資産管理会社コンボボックスです。
     */
    private BaseComboBox sisnkaiComboBox = null;

    /**
     * 資産管理事業所ラベルです。
     */
    private BaseLabel baseLabel11 = null;

    /**
     * 資産管理事業所コンボボックスです。
     */
    private BaseComboBox sisnjgshComboBox = null;

    // CWK2-0106SP 削除開始
//    /**
//     * ビルの場合のパネルです。
//     */
//    private BasePanel jPanelBillDisplay = null;
    // CWK2-0106SP 削除終了

    /**
     * 警報種別パネルです。
     */
    private BasePanel jPanel3 = null;

    /**
     * ＳＭＪチェックボックスです。
     */
    private BaseCheckBox baseCheckBox11 = null;

    /**
     * ＭＪチェックボックスです。
     */
    private BaseCheckBox baseCheckBox12 = null;

    /**
     * 通信異常チェックボックスです。
     */
    private BaseCheckBox baseCheckBox13 = null;

    /**
     * 停電チェックボックスです。
     */
    private BaseCheckBox baseCheckBox14 = null;

    /**
     * ＭＮチェックボックスです。
     */
    private BaseCheckBox baseCheckBox15 = null;

    /**
     * ＳＴチェックボックスです。
     */
    private BaseCheckBox baseCheckBox16 = null;

    /**
     * ＵＳチェックボックスです。
     */
    private BaseCheckBox baseCheckBox17 = null;

    /**
     * ＲＥ試験中チェックボックスです。
     */
    private BaseCheckBox baseCheckBox18 = null;

    /**
     * その他チェックボックスです。
     */
    private BaseCheckBox baseCheckBox19 = null;

    /**
     * 対応分類ラベルです。
     */
    private BaseLabel baseLabel12 = null;

    /**
     * 対応分類コンボボックスです。
     */
    private BaseComboBox baseComboBox11 = null;

    /**
     * 停電原因ラベルです。
     */
    private BaseLabel baseLabel13 = null;

    /**
     * 停電原因コンボボックスです。
     */
    private BaseComboBox baseComboBox12 = null;

    /**
     * 集計区分ラベルです。
     */
    private BaseLabel baseLabel14 = null;

    /**
     * 集計区分コンボボックスです。
     */
    private BaseComboBox baseComboBox13 = null;

    // v2_2-32 追加開始
    /**
     * ＯＰＣ表示コンボボックスです。
     */
    private BaseComboBox baseComboBox21 = null;
    // v2_2-32 追加終了

    /**
     * 対応進捗状況パネルです。
     */
    private BasePanel jPanel4 = null;

    /**
     * ０報連絡ラベルです。
     */
    private BaseLabel baseLabel15 = null;

    /**
     * ０報連絡コンボボックスです。
     */
    private BaseComboBox baseComboBox14 = null;

    /**
     * 電力会社連絡ラベルです。
     */
    private BaseLabel baseLabel16 = null;

    /**
     * 電力会社連絡コンボボックスです。
     */
    private BaseComboBox baseComboBox15 = null;

    /**
     * 駆付要請ラベルです。
     */
    private BaseLabel baseLabel17 = null;

    /**
     * 駆付要請コンボボックスです。
     */
    private BaseComboBox baseComboBox16 = null;

    /**
     * 駆付ラベルです。
     */
    private BaseLabel baseLabel18 = null;

    /**
     * 駆付コンボボックスです。
     */
    private BaseComboBox baseComboBox17 = null;

    /**
     * 修理・措置ラベルです。
     */
    private BaseLabel baseLabel19 = null;

    /**
     * 修理・措置コンボボックスです。
     */
    private BaseComboBox baseComboBox18 = null;

    /**
     * 終報連絡ラベルです。
     */
    private BaseLabel baseLabel20 = null;

    /**
     * 終報連絡コンボボックスです。
     */
    private BaseComboBox baseComboBox19 = null;

    /**
     * 最終検査ラベルです。
     */
    private BaseLabel baseLabel21 = null;

    /**
     * 最終検査コンボボックスです。
     */
    private BaseComboBox baseComboBox20 = null;

    /**
     * 期間指定パネルです。
     */
    private BasePanel jPanel5 = null;

    /**
     * レイアウト調整用ラベル１です。
     */
    private BaseLabel baseLabel98 = null;

    /**
     * レイアウト調整用ラベル２です。
     */
    private BaseLabel baseLabel99 = null;

    /**
     * 期間指定（上段）パネルです。
     */
    private BasePanel jPanel6 = null;

    /**
     * 期間指定（下段段）ラベルです。
     */
    private BasePanel jPanel7 = null;

    /**
     * 警報発生日時チェックボックスです。
     */
    private BaseCheckBox baseCheckBox20 = null;

    /**
     * 時Spinner（警報発生日時：開始）です。
     */
    private BaseSpinner baseSpinner1 = null;

    /**
     * 時ラベル（警報発生日時：開始）です。
     */
    private BaseLabel baseLabel22 = null;

    /**
     * 分Spinner（警報発生日時：開始）です。
     */
    private BaseSpinner baseSpinner2 = null;

    /**
     * 分～ラベル（警報発生日時：開始）です。
     */
    private BaseLabel baseLabel23 = null;

    /**
     * 時Spinner（警報発生日時：終了）です。
     */
    private BaseSpinner baseSpinner3 = null;

    /**
     * 時ラベル（警報発生日時：終了）です。
     */
    private BaseLabel baseLabel24 = null;

    /**
     * 分Spinner（警報発生日時：終了）です。
     */
    private BaseSpinner baseSpinner4 = null;

    /**
     * 分～ラベル（警報発生日時：終了）です。
     */
    private BaseLabel baseLabel25 = null;

    /**
     * 警報復旧日時チェックボックスです。
     */
    private BaseCheckBox baseCheckBox21 = null;

    /**
     * 時Spinner（警報復旧日時：開始）です。
     */
    private BaseSpinner baseSpinner5 = null;

    /**
     * 時ラベル（警報復旧日時：開始）です。
     */
    private BaseLabel baseLabel26 = null;

    /**
     * 分Spinner（警報復旧日時：開始）です。
     */
    private BaseSpinner baseSpinner6 = null;

    /**
     * 分～ラベル（警報復旧日時：開始）です。
     */
    private BaseLabel baseLabel27 = null;

    /**
     * 時Spinner（警報復旧日時：終了）です。
     */
    private BaseSpinner baseSpinner7 = null;

    /**
     * 時ラベル（警報復旧日時：終了）です。
     */
    private BaseLabel baseLabel28 = null;

    /**
     * 分Spinner（警報復旧日時：終了）です。
     */
    private BaseSpinner baseSpinner8 = null;

    /**
     * 分～ラベル（警報復旧日時：終了）です。
     */
    private BaseLabel baseLabel29 = null;

    /**
     * 書式パネルです。
     */
    private BasePanel jPanel8 = null;

    /**
     * （YYYY/MM/DD）ラベル（開始）です。
     */
    private BaseLabel baseLabel30 = null;

    /**
     * （HH）ラベル（開始）です。
     */
    private BaseLabel baseLabel31 = null;

    /**
     * （MM)ラベル（開始）です。
     */
    private BaseLabel baseLabel32 = null;

    /**
     * （YYYY/MM/DD）ラベル（終了）です。
     */
    private BaseLabel baseLabel34 = null;

    /**
     * （HH）ラベル（終了）です。
     */
    private BaseLabel baseLabel35 = null;

    /**
     * （MM）ラベル（終了）です。
     */
    private BaseLabel baseLabel36 = null;

    /**
     * 実行ボタンです。
     */
    private BaseButton baseButton9 = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton baseButton10 = null;

    /**
     * 警報発生日時（開始）カレンダーパネルです。
     */
    private BaseCalendarPanel baseCalendarPanel = null;

    /**
     * 警報発生日時（終了）カレンダーパネルです。
     */
    private BaseCalendarPanel baseCalendarPanel1 = null;

    /**
     * 警報復旧日時（開始）カレンダーパネルです。
     */
    private BaseCalendarPanel baseCalendarPanel2 = null;

    /**
     * 警報復旧日時（終了）カレンダーパネルです。
     */
    private BaseCalendarPanel baseCalendarPanel3 = null;

    /**
     * 画面間パラメータです。
     */
    private SupportInfoSearchCondSetupCP cp = null;
    // IV-V1-2-1 削除開始
    ///**
    // * お客様検索画面です。
    // */
    //private CustSearchCL custSearchCL = null;
    // IV-V1-2-1 削除終了
    /**
     * ビル検索画面です。
     */
    private BilSrchCL bilSearchCL = null;
    // IV-V1-2-1 削除開始
    ///**
    // * 業拡設備検索画面です。
    // */
    //private ExbizEquipSrchCL exbizEquipSrchCL = null;
    // IV-V1-2-1 削除終了
    // CWK2-0106SP 削除開始
//    /**
//     * ダイアログの結果です。
//     */
//    private int answer = 0;
    // CWK2-0106SP 削除終了

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 検索イベント（県域)です。
     */
    private static final int SEARCH_EIGYO = 0;

    /**
     * 検索イベント（サービスセンタ)です。
     */
    private static final int SEARCH_SC = 1;

    /**
     * 検索イベント（ビル)です。
     */
    private static final int SEARCH_BUILDING = 2;

    /**
     * 検索イベント（フロア)です。
     */
    private static final int SEARCH_FLOOR = 3;

    /**
     * 検索イベント（設備・号器)です。
     */
    private static final int SEARCH_EQUIP = 4;

    // CWK2-0106SP 削除開始
//    /**
//     * 検索イベント（資産管理会社)です。
//     */
//    private static final int SEARCH_SISNKAI = 5;
//
//    /**
//     * 検索イベント（資産管理事業所)です。
//     */
//    private static final int SEARCH_SISNJGSH = 6;
//
//    /**
//     * 検索イベント（エリア)です。
//     */
//    private static final int SEARCH_BLOCK_BRANCH = 7;
//
//    /**
//     * 検索イベント開始です。
//     */
//    private static final int SEARCH_START = 0;
//
//    /**
//     * 検索イベント終了です。
//     */
//    private static final int SEARCH_END = 1;
    // CWK2-0106SP 削除終了

    /**
     * 空のコンボボックスの値です。
     */
    private static final String COMBO_EMPTY = "";

    /**
     * イベント有効・無効フラグです。
     */
    private boolean invalFlg = true;

    // CWK2-0106SP 削除開始
//    /**
//     * エラーフラグ（処理異常が発生した場合： true）
//     */
//    private boolean errorFlg = false;
    // CWK2-0106SP 削除終了

    /**
     * 資産管理会社の内容を保持します。
     */
    private List sisnKaiItems = new ArrayList();

    /**
     * 業拡設備検索結果内容を保持します。
     */
    ExbizEquipSrchDelivCP exbizEquipSrchCp = null;

    /**
     * レスポンス情報です。
     */
    private SupportInfoResBO resBO;

    /**
     * リクエスト情報です。
     */
    private SupportInfoReqBO reqBO;

    // CWK2-0106SP 削除開始
//    /**
//     * 業拡対象外のビルＩＤの退避です。
//     */
//    private String backBillId;
//
//    /**
//     * 業拡対象外の設備ＩＤの退避です。
//     */
//    private String backSotiId;
//
//    /**
//     * 検索結果の最大件数です。
//     */
//    private int maxSelCount = 0;
    // CWK2-0106SP 削除終了

    /**
     * 初期表示フラグです。
     */
    private boolean initFlg = true;

    // v3_2-35 追加開始
    /**
     * 対応分類に紐づくOPC識別CDです。
     */
    private int taiOpc = 0;
    // v3_2-35 追加終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SupportInfoSearchCondSetupCL.class);

//  ********************************************************************************************
//  ***************************    設備監視画面表示要求受信機能    *****************************
//  ********************************************************************************************
    /**
     * <p>[概 要] 「設備監視画面表示要求」表示対象画面の表示可能フラグを返します。</p>
     * <p>[詳 細] 表示可能フラグに関しては、trueは表示可能となり、falseは表示不可能となります。</p>
     * <p>[備 考] 「設備監視画面表示要求」表示対象画面の表示可能フラグを</p>
     * <p>[備 考] 決定するためのロジックをここで記述します。</p>
     * <p>[履 歴] 2012/06/25 II-V1-5-7 削除</p>
     * @return 「設備監視画面表示要求」表示対象画面の表示可能フラグ
     */
    //public boolean isCanVisibleMapSys() {
    //    return true;
    //}

    /**
     * <p>[概 要] 「設備監視画面表示要求」表示対象画面表示パラメータを渡すメソッドです。</p>
     * <p>[詳 細] 設備監視画面表示要求接続管理機能のためのリストを引数に渡します。</p>
     * <p>[備 考] reqBOから必要な値取り出すロジックをここで記述します。</p>
     * <p>[履 歴] 2012/06/25 II-V1-5-7 削除</p>
     * @param bo 画面表示パラメータ
     */
    //public void receiveMapSysParameter(IEmScrDispReqBO bo) {
    //
    //    // 画面間パラメータを作成
    //    cp = new SupportInfoSearchCondSetupCP();
    //    cp.setSitenCd(bo.getSitenCd());          // ブロック支店CD
    //    cp.setSitenNm(bo.getSitenNm());          // ブロック支店名称
    //    cp.setEigyoCd(bo.getEigyoCd());          // 県域支店CD
    //    cp.setEigyoNm(bo.getEigyoNm());          // 県域支店名称
    //    cp.setScCd(bo.getScCd());                // サービスセンタCD
    //    cp.setScNm(bo.getScNm());                // サービスセンタ名称
    //    cp.setBillId(bo.getBilId());             // ビルID
    //    cp.setBillTaNm(bo.getBillNm());          // ビル名称
    //    cp.setSisnkaiSotaCd(bo.getSisnkaiCd());  // 資産管理会社CD
    //    cp.setSisnkaiNm(bo.getSisnkai());        // 資産管理会社名称
    //    cp.setOpcSbtCd(bo.getOpcSbtCd());        // OPC種別コード
    //}

    /**
     * <p>[概 要] 「設備監視画面表示要求」表示対象画面初期化処理を行います。</p>
     * <p>[詳 細] 画面初期化処理の後、画面が表示されます。</p>
     * <p>[備 考] 画面初期化処理のロジックをここで記述します。</p>
     * <p>[履 歴] 2012/06/25 II-V1-5-7 削除</p>
     */
    //public void dispMapSys() {
    //    // パラメータ受信メソッドを実行し初期処理を行なう
    //    this.receiveParameter(cp);
    //}

    /**
     * <p>[概 要] ダイアログからの応答を処理します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAnswer ダイアログからの応答
     */
    public void receiveDialogAnswer(int newAnswer) {
        // CWK2-0106SP 削除開始
//        // ダイアログの応答を設定します。
//        this.answer = newAnswer;
        // CWK2-0106SP 削除終了

        // ダイアログの押下結果の判定
        switch (newAnswer) {
        case DialogConstants.YES_OPTION:
            // ダイアログ結果が返ってきた場合に、対応情報検索一覧画面を表示します。
            showResult();
            break;
        case DialogConstants.BUTTON_KIND_OK:
            if (initFlg) {
                // 初期表示でエラーの場合、画面を終了します
                closeActionPerformed();
            }
            break;
        case DialogConstants.NO_OPTION:
        default:
            break;
        }
    }

    /**
     * <p>[概 要] 検索結果を表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void showResult() {
        // 検索結果を表示する場合、当画面をモーダル化する
        // 対応情報検索一覧画面が閉じられるまでモーダルしないといけない
        this.setEnabled(false);

        SupportInfoSrchListCL frame = SupportInfoSrchListCL.getInstance();
        frame.setVisible(true);
        // CWK2-0106SP 修正開始
//        frame.receiveParameter(this, searchConditionBO, resBO);
        frame.receiveParameter(this, searchConditionBO);
        // CWK2-0106SP 修正終了
    }

    /**
     * <p>[概 要] サーバからレスポンスメッセージを受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message レスポンスメッセージ前画面から受け取った画面間パラメータ
     */
    public void receiveMessage(ICsMessage message) {
        // レスポンスメッセージがエラーでない場合処理を行う
        if (message != null) {
            resBO = (SupportInfoResBO) message;

            if (resBO.isProcessResultError()) {
                if (resBO.getProcessResult()
                        .equals(ProcessResultConstants.ERROR)) {
                    return;
                }
            }

            // 画面表示します
            if (reqBO.getDesisionType() == AbstractSupportRequestMsgBO.DESISION_TYPE_P_1) {
                SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        // 画面表示します。
                        doResultDisplay();
                        initFlg = false;
                    }
                });
            }
        }
    }

    /**
     * <p>[概要]画面終了時に呼ばれます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void closeActionPerformed() {
        // インスタンスをクリアします。
        thisInstance = null;
        // 終了処理です。
        dispose();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンスの生成を禁止します。</p>
     */
    private SupportInfoSearchCondSetupCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static SupportInfoSearchCondSetupCL getInstance() {

        if (!existInstance()) {
            // インスタンスが作成されていなければ新たに作成する。
            SupportInfoSearchCondSetupCL.thisInstance = new SupportInfoSearchCondSetupCL();
        }

        return thisInstance;
    }

    /**
     * <p>[概 要] このクラスのインスタンスが作成されているかどうかを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンスが作成されているかを表すフラグ
     */
    public static boolean existInstance() {
        return thisInstance == null ? false : true;
    }

    /**
     * <p>[概 要] 対応情報検索一覧画面を表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void doDisplaySupportInfoSearchCondSetupCL() {
        getInitData();
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // 機能IDを設定
        setFunctionId(FUNCTION_ID);
        this.setTitle("対応情報検索条件設定");

        // 実行時及び商用環境ではコメント解除(実行時及び商用環境用)
        //IV-V1-2-1 修正行
        // this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1024, 680));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1024 + GraphicsUtil.WINDOW_MARGIN_LEFT
             + GraphicsUtil.WINDOW_MARGIN_RIGHT, 680 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));

        // 東西OPC識別CDを設定します。
        // デフォルトは共通端末情報から取得します。
        opcSbtCd = Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn());

        // 各部品を設定します。
        this.setContentPane(getJContentPane());
    }

    /**
     * <p>[概 要] 対応情報検索一覧画面を表示するかユーザに確認します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0106SP 対応により削除。</p>
     * @param bo 検索結果
     */
//    public void confirmShowResult(SupportInfoResBO bo) {
//
//        resBO = bo;
//        supportInfoSearchResultList = bo.getBasicResultList();
//
//        // 処理結果が正常の場合、ダイアログを出力します。
//        if (bo.isProcessResultNormal()) {
//
//            int nHits = supportInfoSearchResultList.size();
//            if (nHits > 0) {
//                if (maxSelCount != 0 && maxSelCount <= nHits) {
//                    dialog = BaseDialog.createDialog(this, this.getTitle(),
//                            null, DialogConstants.BUTTON_KIND_YESNO,
//                            DialogConstants.MESSAGE_KIND_QUESTION, KENSU_MSG, new String[] {Integer.toString(nHits)});
//
//                    dialog.showDialog();
//                } else {
//                    showResult();
//                }
//            } else {
//                // エラーダイアログを出力します。
//                // ダイアログを生成します。
//                SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//
//                // メッセージを取得します。
//                dialog = BaseDialog.createDialog(this, this.getTitle(),
//                        sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                        DialogConstants.MESSAGE_KIND_WARNING, NODATA_ERR_MSG);
//
//                dialog.showDialog();
//            }
//        }
//    }

    /**
     * <p>[概 要] コンボボックスに値が設定されているかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox コンボボックス
     * @return コンボボックスが設定されているかどうか
     */
    private boolean isCombo(BaseComboBox comboBox) {
        boolean result = false;
        if (comboBox == null || comboBox.getItemCount() < 1
                || !comboBox.isEnabled() || comboBox.getSelectedCode() == null
                || comboBox.getSelectedCode().equals(COMBO_EMPTY)) {
            result = false;
        } else {
            result = true;
        }
        return result;
    }

    /**
     * <p>[概 要] コンテントペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BasePanel コンテントペイン
     */
    private BasePanel getJContentPane() {
        if (jContentPane == null) {
            // v2_2-32 追加行
            baseLabel15 = new BaseLabel();
            baseLabel14 = new BaseLabel();
            baseLabel13 = new BaseLabel();
            baseLabel12 = new BaseLabel();
            baseLabel6 = new BaseLabel();
            baseLabel5 = new BaseLabel();
            baseLabel4 = new BaseLabel();
            baseLabel3 = new BaseLabel();
            baseLabel2 = new BaseLabel();
            baseLabel1 = new BaseLabel();
            jContentPane = new BasePanel();
            jContentPane.setLayout(null);
            baseLabel2.setBounds(12, 76, 120, 25);
            baseLabel2.setText("情報区分：");
            baseLabel3.setBounds(331, 76, 75, 25);
            baseLabel3.setText("ＳＣ引継：");
            baseLabel4.setBounds(12, 107, 120, 25);
            baseLabel4.setText("エリア：");
            baseLabel5.setBounds(331, 107, 70, 25);
            baseLabel5.setText("県域：");
            baseLabel6.setBounds(560, 107, 120, 25);
            baseLabel6.setText("サービスセンタ：");
            baseLabel12.setBounds(716, 302, 120, 25);
            baseLabel12.setText("対応分類：");
            baseLabel13.setBounds(12, 364, 120, 25);
            baseLabel13.setText("停電原因：");
            baseLabel14.setBounds(318, 364, 120, 25);
            baseLabel14.setText("集計区分：");
            // v2_2-32 追加開始
            baseLabel15.setBounds(710, 364, 120, 25);
            baseLabel15.setText("ＯＰＣ表示：");
            // v2_2-32 追加終了
            jContentPane.add(getJPanelTaiouNo(), null);
            jContentPane.add(getJPanel(), null);
            jContentPane.add(getJPanel1(), null);
            jContentPane.add(getJPanel2(), null);
            jContentPane.add(baseLabel2, null);
            jContentPane.add(getBaseComboBox1(), null);
            jContentPane.add(baseLabel3, null);
            jContentPane.add(getBaseComboBox2(), null);
            jContentPane.add(baseLabel4, null);
            jContentPane.add(getBaseComboBox4(), null);
            jContentPane.add(baseLabel5, null);
            jContentPane.add(getBaseComboBox5(), null);
            jContentPane.add(baseLabel6, null);
            jContentPane.add(getBaseComboBox51(), null);
            jContentPane.add(getBaseButton1(), null);
            // IV-V1-2-1 削除開始
            // jContentPane.add(getBaseButton2(), null);
            // jContentPane.add(getBaseButton3(), null);
            // IV-V1-2-1 削除終了
            jContentPane.add(getBaseButton4(), null);
            jContentPane.add(getJPanel3(), null);
            jContentPane.add(baseLabel12, null);
            jContentPane.add(getBaseComboBox11(), null);
            jContentPane.add(baseLabel13, null);
            jContentPane.add(getBaseComboBox12(), null);
            jContentPane.add(baseLabel14, null);
            jContentPane.add(getBaseComboBox13(), null);
            // v2_2-32 追加開始
            jContentPane.add(baseLabel15, null);
            jContentPane.add(getBaseComboBox21(), null);
            // v2_2-32 追加終了
            jContentPane.add(getJPanel4(), null);
            jContentPane.add(getJPanel5(), null);
            jContentPane.add(getBaseButton9(), null);
            jContentPane.add(getBaseButton10(), null);

            baseLabel11 = new BaseLabel();
            baseLabel10 = new BaseLabel();
            baseLabel9 = new BaseLabel();
            baseLabel8 = new BaseLabel();
            baseLabel7 = new BaseLabel();
            baseLabel7.setBounds(12, 138, 120, 25);
            baseLabel7.setText("ビル：");
            baseLabel8.setBounds(12, 169, 120, 25);
            baseLabel8.setText("フロア：");
            baseLabel9.setBounds(12, 200, 120, 25);
            baseLabel9.setText("設備・号器：");
            baseLabel10.setBounds(12, 231, 120, 25);
            baseLabel10.setText("資産管理会社：");
            baseLabel11.setBounds(12, 262, 120, 25);
            baseLabel11.setText("資産管理事業所：");

            jContentPane.add(baseLabel7, null);
            jContentPane.add(getBaseComboBox6(), null);
            jContentPane.add(baseLabel8, null);
            jContentPane.add(getBaseComboBox7(), null);
            jContentPane.add(baseLabel9, null);
            jContentPane.add(getBaseComboBox8(), null);
            jContentPane.add(baseLabel11, null);
            jContentPane.add(getBaseComboBox10(), null);
            jContentPane.add(baseLabel10, null);
            jContentPane.add(getBaseComboBox9(), null);

            //jContentPane.add(getJPanelBillDisplay(), null);
        }
        return jContentPane;
    }

    /**
     * <p>[概 要] 対応番号テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseTextField 対応番号テキストフィールド
     */
    private BaseTextField getBaseTextField1() {
        if (baseTextField1 == null) {
            baseTextField1 = new BaseTextField();
            baseTextField1.setBounds(138, 12, 80, 25);
            baseTextField1.setLimitLen(11, false);
            baseTextField1.addKeyListener (new KeyListener() {
                public void keyPressed(KeyEvent newE) {
                }
                public void keyTyped(KeyEvent newE) {
                }
                public void keyReleased(KeyEvent newE) {
                    setSrchButtonStatus();
                }
            });
        }
        return baseTextField1;
    }

    /**
     * <p>[概 要] 警報チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseCheckBox 警報チェックボックス
     */
    private BaseCheckBox getBaseCheckBox1() {
        if (baseCheckBox1 == null) {
            baseCheckBox1 = new BaseCheckBox();
            baseCheckBox1.setSelected(false);
            baseCheckBox1.setText("警報");
            baseCheckBox1.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setSrchButtonStatus();
                }
            });
        }
        return baseCheckBox1;
    }

    /**
     * <p>[概 要] 入力チェックを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 入力が妥当な場合はtrue、それ以外はfalseを返す。
     */
    public boolean checkInput() {
        boolean result = true;
        // 警報発生日時のエラーチェックです。
        if (baseCheckBox20.isSelected()
                && (baseCalendarPanel.getDate() != null && !baseCalendarPanel.getDate().equals(""))
                && (baseCalendarPanel1.getDate() != null && !baseCalendarPanel1.getDate().equals(""))) {

            String start = baseCalendarPanel.getDate()
                + " "
                + baseSpinner1.getValue()
                + ":"
                + baseSpinner2.getValue();

            String end = baseCalendarPanel1.getDate()
                + " "
                + baseSpinner3.getValue()
                + ":"
                + baseSpinner4.getValue();

            if (!(getTime(start) <= getTime(end))) {
                result = false;
                // ダイアログを生成します。
                SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
                // メッセージを取得します。
                String massage = MessageHandlerUtil.getMessage(HANI_ERR_HATU_MSG, new String[]{"警報発生日時"});
                dialog = BaseDialog.createDialog(this, this.getTitle(),
                        sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR, HANI_ERR_HATU_MSG, massage);
            }
        }
        // 警報復旧日時のエラーチェックです。
        if (result && baseCheckBox21.isSelected()
                && (baseCalendarPanel2.getDate() != null && !baseCalendarPanel2.getDate().equals(""))
                && (baseCalendarPanel3.getDate() != null && !baseCalendarPanel3.getDate().equals(""))) {

            String start = baseCalendarPanel2.getDate()
                + " "
                + baseSpinner5.getValue()
                + ":"
                + baseSpinner6.getValue();

            String end = baseCalendarPanel3.getDate()
                + " "
                + baseSpinner7.getValue()
                + ":"
                + baseSpinner8.getValue();

            if (!(getTime(start) <= getTime(end))) {
                result = false;
                // ダイアログを生成します。
                SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
                // メッセージを取得します。
                String massage = MessageHandlerUtil.getMessage(HANI_ERR_FUKU_MSG, new String[]{"警報復旧日時"});
                dialog = BaseDialog.createDialog(this, this.getTitle(),
                        sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR, HANI_ERR_FUKU_MSG, massage);
            }
        }
        // 入力チェック結果が妥当でない場合
        if (!result) {
            dialog.showDialog();
        }
        return result;
    }

    /**
     * <p>[概 要] Stringによる日付表現をDateに変換し、さらにそれを示すlongに変換して返します。</p>
     * <p>[詳 細] 引数dateStringが日付として解釈できない場合は0を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dateString Stringの日付表現
     * @return longに変換されたDate
     */
    private long getTime(String dateString) {

        long result = 0;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd HH:mm");
        Date date = null;

        try {
            date = sdf.parse(dateString);
            result = date.getTime();
        } catch (ParseException e) {
            if (MHH.isDebug()) {
                MHH.debug(e.getMessage());
            }
        }

        return result;
    }

    /**
     * <p>[概 要] 検索を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] エリアが選択されていない場合は、全国端末かどうかを判定し、
     *            東西両方に検索をかける。</p>
     */
    private void execute() {
        // 端末情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

        if (checkInput()) {

            // 対応情報検索BOを生成する
            searchConditionBO = getSearchConditionBO();
            setOpcSbtCd();
            SupportInfoReqBO[] reqSrchBO;

            // OPC区分取得処理
            if (isCombo(areaComboBox)) {
                reqSrchBO = new SupportInfoReqBO[1];
                reqSrchBO[0] = new SupportInfoReqBO();
                // コンボボックスが設定されている場合
                reqSrchBO[0].setMessageId(MESSAGE_ID);
                // CWK2-0106SP 修正開始
//                reqSrchBO[0].setSearchMode(SupportInfoReqBO.SEARCH_MODE_SERACH);
                reqSrchBO[0].setSearchMode(SupportInfoReqBO.SEARCH_COUNT_SERACH);
                // CWK2-0106SP 修正終了
                reqSrchBO[0].setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
                reqSrchBO[0].setSrchType("0001100000");
                // v3_2-35 変更開始
                //reqSrchBO[0].setOpcSbtCd(opcSbtCd);
                // 対応分類が選択されている場合、対応分類に紐づくOPC識別CDを東西OPC識別CDに設定します
                if (isCombo(baseComboBox11)) {
                    reqSrchBO[0].setOpcSbtCd(taiOpc);
                } else {
                    reqSrchBO[0].setOpcSbtCd(opcSbtCd);
                }
                // v3_2-35 変更終了
                reqSrchBO[0].setSenderFunctionId(FUNCTION_ID);
                reqSrchBO[0].setSenderFunctionName(FUNCTION_NAME);

                // 激甚状態をセットします。
                 reqSrchBO[0].setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());

                // ブロック支店存在フラグ
                if (clientInfo.getSitenCd() != null && clientInfo.getSitenCd().length > 0) {
                    reqSrchBO[0].setSitenFlg(1);
                } else {
                    reqSrchBO[0].setSitenFlg(0);
                }
                reqSrchBO[0].setSearchBO(searchConditionBO);
            } else {
                // 全国端末かどうかを判定する
                boolean isAllAreasClient = ClientCommonInfo.getInstance().isAllAreasClient();
                if (isAllAreasClient) {
                    // v3_2-35 変更開始
                    //reqSrchBO = new SupportInfoReqBO[2];
                    //reqSrchBO[0] = new SupportInfoReqBO();
                    //reqSrchBO[1] = new SupportInfoReqBO();

                    // 対応分類が選択されている場合、対応分類に紐づくOPC識別CDを東西OPC識別CDに設定します
                    if (isCombo(baseComboBox11)) {
                        reqSrchBO = new SupportInfoReqBO[1];
                        reqSrchBO[0] = new SupportInfoReqBO();
                        reqSrchBO[0].setMessageId(MESSAGE_ID);
                        reqSrchBO[0].setSearchMode(SupportInfoReqBO.SEARCH_COUNT_SERACH);
                        reqSrchBO[0].setSrchType("0001100000");
                        reqSrchBO[0].setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
                        reqSrchBO[0].setSearchBO(searchConditionBO);
                        reqSrchBO[0].setSenderFunctionId(FUNCTION_ID);
                        reqSrchBO[0].setSenderFunctionName(FUNCTION_NAME);
                        reqSrchBO[0].setOpcSbtCd(taiOpc);

                        // 激甚フラグを設定します。
                        reqSrchBO[0].setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());
                        // ブロック支店存在フラグ
                        if (clientInfo.getSitenCd() != null && clientInfo.getSitenCd().length > 0) {
                          reqSrchBO[0].setSitenFlg(1);
                        } else {
                          reqSrchBO[0].setSitenFlg(0);
                        }

                    } else {
                        reqSrchBO = new SupportInfoReqBO[2];
                        reqSrchBO[0] = new SupportInfoReqBO();
                        reqSrchBO[1] = new SupportInfoReqBO();
                    // v3_2-35 変更終了

                    // 全国端末の場合

                    // 西の検索条件を設定
                    reqSrchBO[0].setMessageId(MESSAGE_ID);
                    // CWK2-0106SP 修正開始
//                    reqSrchBO[0].setSearchMode(SupportInfoReqBO.SEARCH_MODE_SERACH);
                    reqSrchBO[0].setSearchMode(SupportInfoReqBO.SEARCH_COUNT_SERACH);
                    // CWK2-0106SP 修正終了
                    reqSrchBO[0].setSrchType("0001100000");
                    reqSrchBO[0].setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
                    reqSrchBO[0].setSearchBO(searchConditionBO);
                    reqSrchBO[0].setOpcSbtCd(OpsSbtCdConstants.WEST);
                    reqSrchBO[0].setSenderFunctionId(FUNCTION_ID);
                    reqSrchBO[0].setSenderFunctionName(FUNCTION_NAME);

                    // 東の検索条件を設定
                    reqSrchBO[1].setMessageId(MESSAGE_ID);
                    // CWK2-0106SP 修正開始
//                    reqSrchBO[1].setSearchMode(SupportInfoReqBO.SEARCH_MODE_SERACH);
                    reqSrchBO[1].setSearchMode(SupportInfoReqBO.SEARCH_COUNT_SERACH);
                    // CWK2-0106SP 修正終了
                    reqSrchBO[1].setSrchType("0001100000");
                    reqSrchBO[1].setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
                    reqSrchBO[1].setSearchBO(searchConditionBO);
                    reqSrchBO[1].setOpcSbtCd(OpsSbtCdConstants.EAST);
                    reqSrchBO[1].setSenderFunctionId(FUNCTION_ID);
                    reqSrchBO[1].setSenderFunctionName(FUNCTION_NAME);

                    // 激甚フラグを設定します。
                    reqSrchBO[0].setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());
                    reqSrchBO[1].setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());

                    // ブロック支店存在フラグ
                    if (clientInfo.getSitenCd() != null && clientInfo.getSitenCd().length > 0) {
                        reqSrchBO[0].setSitenFlg(1);
                        reqSrchBO[1].setSitenFlg(1);
                    } else {
                        reqSrchBO[0].setSitenFlg(0);
                        reqSrchBO[1].setSitenFlg(0);
                    }
                    // v3_2-35 追加行
                    }
                } else {
                    // 全国端末でない場合
                    reqSrchBO = new SupportInfoReqBO[1];
                    reqSrchBO[0] = new SupportInfoReqBO();
                    reqSrchBO[0].setMessageId(MESSAGE_ID);
                    // CWK2-0106SP 修正開始
//                    reqSrchBO[0].setSearchMode(SupportInfoReqBO.SEARCH_MODE_SERACH);
                    reqSrchBO[0].setSearchMode(SupportInfoReqBO.SEARCH_COUNT_SERACH);
                    // CWK2-0106SP 修正終了
                    reqSrchBO[0].setSrchType("0001100000");
                    reqSrchBO[0].setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
                    reqSrchBO[0].setSearchBO(searchConditionBO);
                    reqSrchBO[0].setOpcSbtCd(opcSbtCd);
                    reqSrchBO[0].setSenderFunctionId(FUNCTION_ID);
                    reqSrchBO[0].setSenderFunctionName(FUNCTION_NAME);

                    // 激甚状態をセットします。
                    reqSrchBO[0].setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());

                    // ブロック支店存在フラグ
                    if (clientInfo.getSitenCd() != null && clientInfo.getSitenCd().length > 0) {
                        reqSrchBO[0].setSitenFlg(1);
                    } else {
                        reqSrchBO[0].setSitenFlg(0);
                    }
                }
            }

            // 検索を実行します
            SupportInfoSearchExecThread thrd = new SupportInfoSearchExecThread(this, reqSrchBO);
            thrd.start();
        }
    }

    /**
     * <p>[概 要] 検索を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ここでは東西ＯＰＣ識別ＣＤは設定されません。</p>
     * @return 対応情報検索のための要求／応答 BO
     */
    private SupportInfoSearchBO getSearchConditionBO() {
        // 対応番号
        SupportInfoSearchBO searchBO = new SupportInfoSearchBO();

        searchBO.setTaiouNo(trimAll(baseTextField1.getText()));

        // 情報種別 ///////////////////////////////////////////////////////////////////
        // 警報
        if (baseCheckBox1.isSelected()) {
            searchBO.setTaiouSbtCd1(JohosbtCdConstants.ALARM);
        } else {
            searchBO.setTaiouSbtCd1(NullValueConstants.INT_NULL);
        }
        // 申告
        if (baseCheckBox2.isSelected()) {
            searchBO.setTaiouSbtCd2(JohosbtCdConstants.DECLARATION);
        } else {
            searchBO.setTaiouSbtCd2(NullValueConstants.INT_NULL);
        }
        // 問合
        if (baseCheckBox3.isSelected()) {
            searchBO.setTaiouSbtCd3(JohosbtCdConstants.INQUIRY);
        } else {
            searchBO.setTaiouSbtCd3(NullValueConstants.INT_NULL);
        }
        // 作業発見
        if (baseCheckBox4.isSelected()) {
            searchBO.setTaiouSbtCd4(JohosbtCdConstants.WORK_DISCOVERY);
        } else {
            searchBO.setTaiouSbtCd4(NullValueConstants.INT_NULL);
        }
        // 対応状態 ///////////////////////////////////////////////////////////////////
        // 対応前
        if (baseCheckBox5.isSelected()) {
            searchBO.setTaiouJotaiCd1(TaiouJyoutaiCdConstants.YET);
        } else {
            searchBO.setTaiouJotaiCd1(NullValueConstants.INT_NULL);
        }
        // 対応中
        if (baseCheckBox6.isSelected()) {
            searchBO.setTaiouJotaiCd2(TaiouJyoutaiCdConstants.EXECUTING);
        } else {
            searchBO.setTaiouJotaiCd2(NullValueConstants.INT_NULL);
        }
        // 対応完了
        if (baseCheckBox7.isSelected()) {
            searchBO.setTaiouJotaiCd3(TaiouJyoutaiCdConstants.FIN);
        } else {
            searchBO.setTaiouJotaiCd3(NullValueConstants.INT_NULL);
        }
        // 優先度 ///////////////////////////////////////////////////////////////////
        // 重要
        if (baseCheckBox8.isSelected()) {
            searchBO.setTaiouYusenCd1(TaiouYusenCdConstants.IMPORTANT);
        } else {
            searchBO.setTaiouYusenCd1(NullValueConstants.INT_NULL);
        }
        // 一般
        if (baseCheckBox9.isSelected()) {
            searchBO.setTaiouYusenCd2(TaiouYusenCdConstants.GENERAL);
        } else {
            searchBO.setTaiouYusenCd2(NullValueConstants.INT_NULL);
        }
        // 保全
        if (baseCheckBox10.isSelected()) {
            searchBO.setTaiouYusenCd3(TaiouYusenCdConstants.PRESERVATION);
        } else {
            searchBO.setTaiouYusenCd3(NullValueConstants.INT_NULL);
        }
        // 情報区分コード
        searchBO.setJohokbnCd(parseInt(baseComboBox1.getSelectedCode()));

        // ＳＣ引継フラグ
        searchBO.setScHikitugiFlg(parseInt(baseComboBox2.getSelectedCode()));

        // エリアＣＤ
        String sitenCd = areaComboBox.getSelectedCode();
        if (sitenCd != null && sitenCd.length() > 0) {
            searchBO.setSitenCd(parseInt(sitenCd.substring(1)));
            searchBO.setOpcSbtCd(parseInt(sitenCd.substring(0, 1)));
        } else {
            searchBO.setSitenCd(NullValueConstants.INT_NULL);
        }

        // 県域支店ＣＤ
        searchBO.setEigyoCd(parseInt(kenikiComboBox.getSelectedCode()));

        // サービスセンタコード
        searchBO.setScCd(parseInt(scComboBox.getSelectedCode()));

        // ビルＩＤ
        searchBO.setBillId(StringUtil.toNull(billComboBox.getSelectedCode()));

        // 設置フロアコード
        searchBO.setFloorCd(parseInt(floorComboBox.getSelectedCode()));

        // 監視装置ＩＤ
        String sotiId = setubiComboBox.getSelectedCode();
        if (sotiId != null && sotiId.length() > 0) {
            searchBO.setSotiId(sotiId);
        } else {
            searchBO.setSotiId(null);
        }

        // 資産管理会社ＣＤ（名称）
        Object cb9Obj = sisnkaiComboBox.getSelectedItem();
        if (cb9Obj instanceof BaseComboBoxItem) {
            // コンボボックスが選択されている
            searchBO.setSisnkaiCd(parseInt(sisnkaiComboBox.getSelectedCode()));
        } else if (sisnkaiComboBox.getSelectedCode() == null
                || sisnkaiComboBox.getSelectedCode().trim().equals(COMBO_EMPTY)) {
            // コンボボックスが選択されていない
            searchBO.setSisnkaiCd(NullValueConstants.INT_NULL);
        } else {
            // コンボボックスに入力されている
            searchBO.setSisnkaiTaNm(sisnkaiComboBox.getSelectedCode());
        }

        // 資産管理事業所ＣＤ（名称）
        Object cb10Obj = sisnjgshComboBox.getSelectedItem();
        if (cb10Obj instanceof BaseComboBoxItem) {
            // コンボボックスが選択されている
            searchBO.setSisnjgshCd(parseInt(sisnjgshComboBox.getSelectedCode()));
        } else if (sisnjgshComboBox.getSelectedCode() == null
                || sisnjgshComboBox.getSelectedCode().trim().equals(COMBO_EMPTY)) {
            // コンボボックスが選択されていない
            searchBO.setSisnjgshCd(NullValueConstants.INT_NULL);
        } else {
            // コンボボックスに入力されている
            searchBO.setSisnjgshNm(sisnjgshComboBox.getSelectedCode());
        }

        // 警報種別ＣＤ１
        if (baseCheckBox11.isSelected()) {
            searchBO.setKeihoSbtCd1(KeihouSbtCdConstants.SMJ);
        } else {
            searchBO.setKeihoSbtCd1(NullValueConstants.INT_NULL);
        }

        // 警報種別ＣＤ２
        if (baseCheckBox12.isSelected()) {
            searchBO.setKeihoSbtCd2(KeihouSbtCdConstants.MJ);
        } else {
            searchBO.setKeihoSbtCd2(NullValueConstants.INT_NULL);
        }

        // 警報種別ＣＤ３
        if (baseCheckBox13.isSelected()) {
            searchBO.setKeihoSbtCd3(KeihouSbtCdConstants.COMM_TROUBLE);
        } else {
            searchBO.setKeihoSbtCd3(NullValueConstants.INT_NULL);
        }

        // 警報種別ＣＤ４
        if (baseCheckBox14.isSelected()) {
            searchBO.setKeihoSbtCd4(KeihouSbtCdConstants.POWER_FAILURE);
        } else {
            searchBO.setKeihoSbtCd4(NullValueConstants.INT_NULL);
        }

        // 警報種別ＣＤ５
        if (baseCheckBox15.isSelected()) {
            searchBO.setKeihoSbtCd5(KeihouSbtCdConstants.MN);
        } else {
            searchBO.setKeihoSbtCd5(NullValueConstants.INT_NULL);
        }

        // 警報種別ＣＤ６
        if (baseCheckBox16.isSelected()) {
            searchBO.setKeihoSbtCd6(KeihouSbtCdConstants.ST);
        } else {
            searchBO.setKeihoSbtCd6(NullValueConstants.INT_NULL);
        }

        // 警報種別ＣＤ７
        if (baseCheckBox17.isSelected()) {
            searchBO.setKeihoSbtCd7(KeihouSbtCdConstants.US);
        } else {
            searchBO.setKeihoSbtCd7(NullValueConstants.INT_NULL);
        }

        // 警報種別ＣＤ８
        if (baseCheckBox18.isSelected()) {
            searchBO.setKeihoSbtCd8(KeihouSbtCdConstants.RE_TESTING);
        } else {
            searchBO.setKeihoSbtCd8(NullValueConstants.INT_NULL);
        }

        // 警報種別ＣＤ９
        if (baseCheckBox19.isSelected()) {
            searchBO.setKeihoSbtCd9(KeihouSbtCdConstants.OTHERS);
        } else {
            searchBO.setKeihoSbtCd9(NullValueConstants.INT_NULL);
        }

        // 対応分類ＣＤ
        // v3_2-35 変更開始
        // searchBO.setTaioubunruiCd(parseInt(baseComboBox11.getSelectedCode()));
        // 対応分類コンボが選択された状態か判断する
        if (isCombo(baseComboBox11)) {
            // コンボボックスが選択されている場合のみ設定する
            taiOpc = parseInt(baseComboBox11.getSelectedCode().substring(0, 1));
            searchBO.setTaioubunruiCd(parseInt(baseComboBox11.getSelectedCode().substring(1)));
        }
        // v3_2-35 変更終了

        // 停電原因ＣＤ
        searchBO.setTidenGeinCd(parseInt(baseComboBox12.getSelectedCode()));

        // 集計区分
        BaseComboBoxItem combo = (BaseComboBoxItem)baseComboBox13.getSelectedItem();
        searchBO.setSyukeiKbn(StringUtil.toNull(combo.toString()));

        // v2_2- 追加開始
        // ＯＰＣ表示
        searchBO.setOpcHyoji(parseInt(baseComboBox21.getSelectedCode()));
        // v2_2-32 追加終了

        // ０報連絡状態
        searchBO.setZerohouCd(parseInt(baseComboBox14.getSelectedCode()));

        // 電力会社連絡状態ＣＤ
        searchBO.setRenDenCd(parseInt(baseComboBox15.getSelectedCode()));

        // 駆付け要請状態ＣＤ
        searchBO.setKaketukeReCd(parseInt(baseComboBox16.getSelectedCode()));

        // 駆付け状態ＣＤ
        searchBO.setKaketukeCd(parseInt(baseComboBox17.getSelectedCode()));

        // 修理状態ＣＤ
        searchBO.setSyuuriCd(parseInt(baseComboBox18.getSelectedCode()));

        // 終報連絡状態ＣＤ
        searchBO.setRenEndCd(parseInt(baseComboBox19.getSelectedCode()));

        // 最終検査状態ＣＤ
        searchBO.setEknsaCd(parseInt(baseComboBox20.getSelectedCode()));

        // チェックボックスが選択されている場合、条件に設定します。
        // 警報発生日時（開始）
        searchBO.setKeihoHasseiDtSt(null);
        // 警報発生日時（終了）
        searchBO.setKeihoHasseiDtEn(null);
        if (baseCheckBox20.isSelected()) {
            // 警報発生日時（開始）
            String wkStr = baseCalendarPanel.getDate();
            if (wkStr != null && wkStr.length() > 0) {
                searchBO.setKeihoHasseiDtSt(baseCalendarPanel.getDate() + " "
                        + baseSpinner1.getValue() + ":" + baseSpinner2.getValue()
                );
            }

            // 警報発生日時（終了）
            wkStr = baseCalendarPanel1.getDate();
            if (wkStr != null && wkStr.length() > 0) {
                searchBO.setKeihoHasseiDtEn(baseCalendarPanel1.getDate() + " "
                        + baseSpinner3.getValue() + ":" + baseSpinner4.getValue()
                );
            }
        }

        // チェックボックスが選択されている場合、条件に設定します。
        // 警報復旧日時（開始）
        searchBO.setKeihoHukkyuDtSt(null);
        // 警報復旧日時（終了）
        searchBO.setKeihoHukkyuDtEd(null);
        if (baseCheckBox21.isSelected()) {
            // 警報復旧日時（開始）
            String wkStr = baseCalendarPanel2.getDate();
            if (wkStr != null && wkStr.length() > 0) {
                searchBO.setKeihoHukkyuDtSt(baseCalendarPanel2.getDate() + " "
                        + baseSpinner5.getValue() + ":" + baseSpinner6.getValue()
                );
            }
            // 警報復旧日時（終了）
            wkStr = baseCalendarPanel3.getDate();
            if (wkStr != null && wkStr.length() > 0) {
                searchBO.setKeihoHukkyuDtEd(baseCalendarPanel3.getDate() + " "
                        + baseSpinner7.getValue() + ":" + baseSpinner8.getValue()
                );
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("searchConditionBO:" + searchBO.toString());
        }

        return searchBO;
    }

    /**
     * <p>[概 要] OPC区分取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setOpcSbtCd() {
        // OPC区分取得処理です。
        if (!isCombo(areaComboBox)) {
            // 取得できない場合は、端末共通情報から取得します。
            opcSbtCd = Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn());
        } else {
            // エリアが選択された場合、OPC区分を取得します。
            String sitenCd = areaComboBox.getSelectedCode();
            opcSbtCd = Integer.parseInt(sitenCd.substring(0, 1));
        }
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
     * <p>[概 要] 情報種別パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel 情報種別パネル
     */
    private BasePanel getJPanelTaiouNo() {
        if (jPanelTaiouNo == null) {
            jPanelTaiouNo = new BasePanel();
            jPanelTaiouNo.setLayout(null);
            jPanelTaiouNo.setBounds(0, 0, 260, 70);
            baseLabel1.setBounds(12, 12, 120, 25);
            baseLabel1.setText("対応番号：");
            jPanelTaiouNo.add(baseLabel1, null);
            jPanelTaiouNo.add(getBaseTextField1(), null);
        }
        return jPanelTaiouNo;
    }

    /**
     * <p>[概 要] 情報種別パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel 情報種別パネル
     */
    private BasePanel getJPanel() {
        if (jPanel == null) {
            jPanel = new BasePanel();
            BaseTitledBorder tb = new BaseTitledBorder("情報種別");
            jPanel.setBorder(tb);
            jPanel.setBounds(264, 1, 286, 59);
            jPanel.add(getBaseCheckBox1(), null);
            jPanel.add(getBaseCheckBox2(), null);
            jPanel.add(getBaseCheckBox3(), null);
            jPanel.add(getBaseCheckBox4(), null);
        }
        return jPanel;
    }

    /**
     * <p>[概 要] 申告チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseCheckBox 申告チェックボックス
     */
    private BaseCheckBox getBaseCheckBox2() {
        if (baseCheckBox2 == null) {
            baseCheckBox2 = new BaseCheckBox();
            baseCheckBox2.setSelected(false);
            baseCheckBox2.setText("申告");
            baseCheckBox2.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setSrchButtonStatus();
                }
            });
        }
        return baseCheckBox2;
    }

    /**
     * <p>[概 要] 問合せチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseCheckBox 問合せチェックボックス
     */
    private BaseCheckBox getBaseCheckBox3() {
        if (baseCheckBox3 == null) {
            baseCheckBox3 = new BaseCheckBox();
            baseCheckBox3.setSelected(false);
            baseCheckBox3.setText("問合せ");
            baseCheckBox3.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setSrchButtonStatus();
                }
            });
        }
        return baseCheckBox3;
    }

    /**
     * <p>[概 要] 作業発見チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseCheckBox 作業発見チェックボックス
     */
    private BaseCheckBox getBaseCheckBox4() {
        if (baseCheckBox4 == null) {
            baseCheckBox4 = new BaseCheckBox();
            baseCheckBox4.setSelected(false);
            baseCheckBox4.setText("作業発見");
            baseCheckBox4.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setSrchButtonStatus();
                }
            });
        }
        return baseCheckBox4;
    }

    /**
     * <p>[概 要] 対応前チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseCheckBox 対応前チェックボックス
     */
    private BaseCheckBox getBaseCheckBox5() {
        if (baseCheckBox5 == null) {
            baseCheckBox5 = new BaseCheckBox();
            baseCheckBox5.setSelected(false);
            baseCheckBox5.setText("対応前");
            baseCheckBox5.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setSrchButtonStatus();
                }
            });
        }
        return baseCheckBox5;
    }

    /**
     * <p>[概 要] 対応中チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseCheckBox 対応中チェックボックス
     */
    private BaseCheckBox getBaseCheckBox6() {
        if (baseCheckBox6 == null) {
            baseCheckBox6 = new BaseCheckBox();
            baseCheckBox6.setSelected(false);
            baseCheckBox6.setText("対応中");
            baseCheckBox6.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setSrchButtonStatus();
                }
            });
        }
        return baseCheckBox6;
    }

    /**
     * <p>[概 要] 対応完了チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseCheckBox 対応完了チェックボックス
     */
    private BaseCheckBox getBaseCheckBox7() {
        if (baseCheckBox7 == null) {
            baseCheckBox7 = new BaseCheckBox();
            baseCheckBox7.setSelected(false);
            baseCheckBox7.setText("対応完了");
            baseCheckBox7.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setSrchButtonStatus();
                }
            });
        }
        return baseCheckBox7;
    }

    /**
     * <p>[概 要] 対応状態パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel 対応状態パネル
     */
    private BasePanel getJPanel1() {
        if (jPanel1 == null) {
            jPanel1 = new BasePanel();
            BaseTitledBorder tb = new BaseTitledBorder("対応状態");
            jPanel1.setBorder(tb);
            jPanel1.add(getBaseCheckBox5(), null);
            jPanel1.add(getBaseCheckBox6(), null);
            jPanel1.add(getBaseCheckBox7(), null);
            jPanel1.setBorder(tb);
            jPanel1.setBounds(559, 1, 240, 59);
        }
        return jPanel1;
    }

    /**
     * <p>[概 要] 重要チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseCheckBox 重要チェックボックス
     */
    private BaseCheckBox getBaseCheckBox8() {
        if (baseCheckBox8 == null) {
            baseCheckBox8 = new BaseCheckBox();
            baseCheckBox8.setText("重要");
            baseCheckBox8.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setSrchButtonStatus();
                }
            });
        }
        return baseCheckBox8;
    }

    /**
     * <p>[概 要] 一般チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseCheckBox 一般チェックボックス
     */
    private BaseCheckBox getBaseCheckBox9() {
        if (baseCheckBox9 == null) {
            baseCheckBox9 = new BaseCheckBox();
            baseCheckBox9.setText("一般");
            baseCheckBox9.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setSrchButtonStatus();
                }
            });
        }
        return baseCheckBox9;
    }

    /**
     * <p>[概 要] 保全チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseCheckBox 保全チェックボックス
     */
    private BaseCheckBox getBaseCheckBox10() {
        if (baseCheckBox10 == null) {
            baseCheckBox10 = new BaseCheckBox();
            baseCheckBox10.setText("保全");
            baseCheckBox10.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setSrchButtonStatus();
                }
            });
        }
        return baseCheckBox10;
    }

    /**
     * <p>[概 要] 優先度パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel 優先度パネル
     */
    private BasePanel getJPanel2() {
        if (jPanel2 == null) {
            jPanel2 = new BasePanel();
            jPanel2.setBounds(808, 1, 200, 59);
            BaseTitledBorder tb = new BaseTitledBorder("");
            tb.setTitle("優先度");
            jPanel2.setBorder(tb);
            jPanel2.add(getBaseCheckBox8(), null);
            jPanel2.add(getBaseCheckBox9(), null);
            jPanel2.add(getBaseCheckBox10(), null);
        }
        return jPanel2;
    }

    /**
     * <p>[概 要] 情報区分コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseComboBox
     */
    private BaseComboBox getBaseComboBox1() {
        if (baseComboBox1 == null) {
            baseComboBox1 = new BaseComboBox();
            baseComboBox1.setSize(155, 25);
            baseComboBox1.setLocation(142, 76);
            baseComboBox1.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        setSrchButtonStatus();
                        setEnableOfBillSrchButton();
                        setEnableOfCustSrchButton();
                        setEnableOfExSrchButton();
                    }
                }
            });
        }
        return baseComboBox1;
    }

    /**
     * <p>[概 要] ビル検索ボタンの使用可否をセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setEnableOfBillSrchButton() {
        baseButton1.setEnabled(true);
    }

    /**
     * <p>[概 要] お客様検索ボタンの使用可否をセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setEnableOfCustSrchButton() {
      // IV-V1-2-1 削除開始
//        if (baseButton2 != null && baseComboBox1 != null) {
//            if (baseComboBox1.getSelectedItem().toString().equals("業拡（監視対象外）")) {
//                baseButton2.setEnabled(true);
//            } else {
//                baseButton2.setEnabled(false);
//            }
//        }
      // IV-V1-2-1 削除開始
    }

    /**
     * <p>[概 要] 業拡設備検索ボタンの使用可否をセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setEnableOfExSrchButton() {
      // IV-V1-2-1 削除開始
//        if (baseButton3 != null && baseComboBox1 != null) {
//            if (baseComboBox1.getSelectedItem().toString().equals("業拡（監視対象外）")) {
//                baseButton3.setEnabled(true);
//            } else {
//                baseButton3.setEnabled(false);
//            }
//        }
      // IV-V1-2-1 削除終了  
    }

    /**
     * <p>[概 要] ＳＣ引継コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseComboBox ＳＣ引継コンボボックス
     */
    private BaseComboBox getBaseComboBox2() {
        if (baseComboBox2 == null) {
            baseComboBox2 = new BaseComboBox();
            baseComboBox2.setBounds(411, 76, 95, 25);
            baseComboBox2.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        setSrchButtonStatus();
                    }
                }
            });
        }
        return baseComboBox2;
    }

    /**
     * <p>[概 要] エリアコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseComboBox エリアコンボボックス
     */
    private BaseComboBox getBaseComboBox4() {
        if (areaComboBox == null) {
            areaComboBox = new BaseComboBox();
            areaComboBox.setBounds(142, 107, 155, 25);

            areaComboBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combAreaChangeActionPerformed(SEARCH_EIGYO);
                    }
                }
            });
        }
        return areaComboBox;
    }

    /**
     * <p>[概 要] 県域コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseComboBox 県域コンボボックス
     */
    private BaseComboBox getBaseComboBox5() {
        if (kenikiComboBox == null) {
            kenikiComboBox = new BaseComboBox();
            kenikiComboBox.setBounds(411, 107, 95, 25);
            kenikiComboBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combAreaChangeActionPerformed(SEARCH_SC);
                    }
                }
            });
        }
        return kenikiComboBox;
    }

    /**
     * <p>[概 要] サービスセンタコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseComboBox サービスセンタコンボボックス
     */
    private BaseComboBox getBaseComboBox51() {
        if (scComboBox == null) {
            scComboBox = new BaseComboBox();
            scComboBox.setBounds(667, 107, 155, 25);
            scComboBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combAreaChangeActionPerformed(SEARCH_BUILDING);
                    }
                }
            });
        }
        return scComboBox;
    }

    /**
     * <p>[概 要] ビルコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseComboBox ビルコンボボックス
     */
    private BaseComboBox getBaseComboBox6() {
        if (billComboBox == null) {
            billComboBox = new BaseComboBox();
            billComboBox.setBounds(142, 138, 184, 25);
            billComboBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combAreaChangeActionPerformed(SEARCH_FLOOR);
                    }
                }
            });
        }
        return billComboBox;
    }

    /**
     * <p>[概 要] フロアコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseComboBox フロアコンボボックス
     */
    private BaseComboBox getBaseComboBox7() {
        if (floorComboBox == null) {
            floorComboBox = new BaseComboBox();
            floorComboBox.setBounds(142, 169, 285, 25);
            floorComboBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combAreaChangeActionPerformed(SEARCH_EQUIP);
                    }
                }
            });
        }
        return floorComboBox;
    }

    /**
     * <p>[概 要] 設備・号器コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseComboBox 設備・号器コンボボックス
     */
    private BaseComboBox getBaseComboBox8() {
        if (setubiComboBox == null) {
            setubiComboBox = new BaseComboBox();
            setubiComboBox.setBounds(143, 200, 570, 25);
        }
        return setubiComboBox;
    }

    /**
     * <p>[概 要] ビル検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseButton ビル検索ボタン
     */
    private BaseButton getBaseButton1() {
        if (baseButton1 == null) {
            baseButton1 = new BaseButton();
            baseButton1.setLocation(888, 81);
            baseButton1.setText("ビル検索");
            baseButton1.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    if (bilSearchCL != null) {
                        if (bilSearchCL.isDisplayable()) {
                            return;
                        }
                    }
                    bilSrch();
                }
            });
        }
        return baseButton1;
    }

    /**
     * <p>[概 要] ビル検索画面を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void bilSrch() {
        // 子画面から遷移パラメータです。
        if (delivListBil == null) {
            delivListBil = new ArrayList();
        }
        // ビル検索画面を呼び出します。
        this.bilSearchCL = new BilSrchCL(this);
        bilSearchCL.setVisible(true);
        bilSearchCL.receiveParentParameter(getBilSrchCp());
        bilSearchCL.displayBilSrch();
    }

    /**
     * <p>[概 要] ビル検索画面への引渡しパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BilSrchCP ビル検索引渡しパラメータ
     */
    private BilSrchCP getBilSrchCp() {
        // ビル検索引渡しパラメータを設定します。
        BilSrchCP nextFrameCp = new BilSrchCP();

        // 東西OPC判別フラグを設定します。
        nextFrameCp.setWeOpcFlg(BilDataReqBO.WEOPC_FLG_BASIC);

        // 選択数判別フラグ(選択数判別フラグ（単一行選択）)を設定します。
        nextFrameCp.setChoiceSelectedFlg(BilSrchCP.SELECTION_MODE_SINGLE);

        // 業拡判断フラグ（業拡エリア、県域、サービスセンタ、ビルを含みます）を設定します。
        nextFrameCp.setGyokakuFlg(BilSrchCP.GYOKAKU_MODE_OFF);

        // 履歴対象フラグ
        nextFrameCp.setHistoryTargetFlg(true);

        if (isCombo(areaComboBox)) {
            // ブロック支店CDを設定します。
            String sitenCd = areaComboBox.getSelectedCode();
            nextFrameCp.setSitenCd(parseInt(sitenCd.substring(1)));
            // ブロック支店名称
            nextFrameCp.setSitenNm(areaComboBox.getSelectedItem().toString());
        }
        if (isCombo(kenikiComboBox)) {
            // 県域支店CDを設定します。
            nextFrameCp.setEigyoCd(parseInt(kenikiComboBox.getSelectedCode()));
            // 県域支店名称を設定します。
            nextFrameCp.setEigyoNm(kenikiComboBox.getSelectedItem().toString());
        }
        if (isCombo(scComboBox)) {
            // サービスセンタCDを設定します。
            nextFrameCp.setScCd(parseInt(scComboBox.getSelectedCode()));
            // サービスセンタ名称を設定します。
            nextFrameCp.setScNm(scComboBox.getSelectedItem().toString());
        }
        // v2_2-49 削除開始
        //if (billComboBox != null && billComboBox.getSelectedIndex() > 0) {
        //    // ビルIDを設定します。
        //    nextFrameCp.setBillId(billComboBox.getSelectedCode());
        //    // ビル名称を設定します。
        //    nextFrameCp.setBillNm(billComboBox.getSelectedItem().toString().trim());
        //}
        // v2_2-49 削除終了
        if (MHH.isDebug()) {
            MHH.debug("ビル検索引渡しパラメータ:" + nextFrameCp.toString());
        }

        return nextFrameCp;
    }

    /**
     * <p>[概 要] お客様検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseButton お客様検索ボタン
     */
    // IV-V1-2-1 削除開始
//    private BaseButton getBaseButton2() {
//        if (baseButton2 == null) {
//            baseButton2 = new BaseButton();
//            baseButton2.setLocation(888, 106);
//            baseButton2.setText("お客様検索");
//            baseButton2.addActionListener(new java.awt.event.ActionListener() {
//                public void actionPerformed(java.awt.event.ActionEvent e) {
//                    if (custSearchCL != null) {
//                        if (custSearchCL.isDisplayable()) {
//                            return;
//                        }
//                    }
//                    custSearchinfo();
//                }
//            });
//        }
//
//      return baseButton2;
//    }
    // IV-V1-2-1 削除終了
    /**
     * <p>[概 要] お客様検索画面を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    // IV-V1-2-1 削除開始
//    private void custSearchinfo() {
//        // 子画面から遷移パラメータです。
//        if (delivListCust == null) {
//            delivListCust = new ArrayList();
//        }
//        // お客様検索画面を呼び出します
//        this.custSearchCL = new CustSearchCL(this, null);
//        this.custSearchCL.setVisible(true);
//    }
    // IV-V1-2-1 削除終了
    /**
     * <p>[概 要] 業拡設備検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseButton 業拡設備検索ボタン
     */
    // IV-V1-2-1 削除開始
//    private BaseButton getBaseButton3() {
//        if (baseButton3 == null) {
//            baseButton3 = new BaseButton();
//            baseButton3.setLocation(888, 131);
//            baseButton3.setText("業拡設備検索");
//            baseButton3.addActionListener(new java.awt.event.ActionListener() {
//                public void actionPerformed(java.awt.event.ActionEvent e) {
//                    if (exbizEquipSrchCL != null) {
//                        if (exbizEquipSrchCL.isDisplayable()) {
//                            return;
//                        }
//                    }
//                    exbizEquipSrch();
//                }
//            });
//       }
//      
//      return baseButton3;
//    }
    // IV-V1-2-1 削除終了
    /**
     * <p>[概 要] 業拡設備検索画面を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    // IV-V1-2-1 削除開始
//    private void exbizEquipSrch() {
//        // 子画面から遷移パラメータです。
//        if (delivListEx == null) {
//            delivListEx = new ArrayList();
//        }

//        // 業拡設備検索画面を呼び出します。
//        this.exbizEquipSrchCL = new ExbizEquipSrchCL(this, getExbizEquipSrchCP());
//        exbizEquipSrchCL.setVisible(true);
//    }
    // IV-V1-2-1 削除終了
    /**
     * <p>[概 要] 業拡設備検索画面への引渡しパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return ExbizEquipSrchTransferCP 業拡設備検索引渡しパラメータ
     */
    // IV-V1-2-1 削除開始
//    private ExbizEquipSrchTransferCP getExbizEquipSrchCP() {
//        // 業拡設備検索引渡しパラメータを設定します。
//        ExbizEquipSrchTransferCP nextFrameCp = new ExbizEquipSrchTransferCP();
//
//        // 東西OPC判別フラグを設定します。
//        nextFrameCp.setOpcCd(opcSbtCd);
//        // 顧客ＩＤを設定します。
//        nextFrameCp.setKkkId(this.kokyakuId);
//        // お客様会社名称を設定します。
//        if (delivListCust != null && delivListCust.size() > 0) {
//            CustSearchinfoCP custSearchinfoCp = (CustSearchinfoCP) delivListCust.get(0);
//            if (custSearchinfoCp.getCostomerNm() != null) {
//                nextFrameCp.setSisnkaiNm(custSearchinfoCp.getCostomerNm());
//            }
//        }
//
//        if (isCombo(areaComboBox)) {
//            // ブロック支店CDを設定します。
//            String sitenCd = areaComboBox.getSelectedCode();
//            nextFrameCp.setSitenCd(parseInt(sitenCd.substring(1)));
//            // ブロック支店名称
//            nextFrameCp.setSitenNm(areaComboBox.getSelectedItem().toString());
//        }
//        if (isCombo(kenikiComboBox)) {
//            // 県域支店CDを設定します。
//            nextFrameCp.setEigyoCd(parseInt(kenikiComboBox.getSelectedCode()));
//            // 県域支店名称を設定します。
//            nextFrameCp.setEigyoNm(kenikiComboBox.getSelectedItem().toString());
//        }
//        if (isCombo(scComboBox)) {
//            // サービスセンタCDを設定します。
//            nextFrameCp.setScCd(parseInt(scComboBox.getSelectedCode()));
//            // サービスセンタ名称を設定します。
//            nextFrameCp.setScNm(scComboBox.getSelectedItem().toString());
//        }
//        if (billComboBox != null && billComboBox.getSelectedIndex() > 0) {
//            // ビルIDを設定します。
//            nextFrameCp.setBillId(billComboBox.getSelectedCode());
//            // ビル名称を設定します。
//            nextFrameCp.setBillNm(billComboBox.getSelectedItem().toString().trim());
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("業拡設備検索引渡しパラメータ:" + nextFrameCp.toString());
//        }
//
//        return nextFrameCp;
//    }
    // IV-V1-2-1 削除終了
    /**
     * <p>[概 要] クリアボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseButton クリアボタン
     */
    private BaseButton getBaseButton4() {
        if (baseButton4 == null) {
            baseButton4 = new BaseButton();
            baseButton4.setLocation(888, 156);
            baseButton4.setText("クリア");
            baseButton4.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    clearCombo();
                }
            });
        }
        return baseButton4;
    }

    /**
     * <p>[概 要] エリアから号器までのフィールドをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void clearCombo() {
        try {
            // エリアのコンボボックスを初期化します。
            areaComboBox.setSelectedIndex(0);
            combAreaChangeActionPerformed(SEARCH_EIGYO);

            // 顧客IDをクリアします。
            this.kokyakuId = null;
            delivListCust = null;

            invalFlg = false;
            // 資産管理会社、資産事業所をクリアします。
            setComboboxList(sisnkaiComboBox, sisnKaiItems,
                    SupportInfoListComboBO.SISNKAI_NM,
                    SupportInfoListComboBO.SISNKAI_CD, "");
            sisnjgshComboBox.removeAllItems();
            sisnjgshComboBox.setEnabled(false);
            // 実行ボタンの活性化制御
            setSrchButtonStatus();
            // イベントを有効にします。
            invalFlg = true;
        } catch (IllegalArgumentException iae) {
            if (MHH.isDebug()) {
                MHH.debug(iae);
            }
        }
    }

    /**
     * <p>[概 要] 資産管理会社コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseComboBox 資産管理会社コンボボックス
     */
    private BaseComboBox getBaseComboBox9() {
        if (sisnkaiComboBox == null) {
            sisnkaiComboBox = new BaseComboBox();
            sisnkaiComboBox.setBounds(143, 231, 400, 25);
            // 編集可能
            sisnkaiComboBox.setEditable(false);
            sisnkaiComboBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    combSisnkaiChangeActionPerformed();
                }
            });
        }
        return sisnkaiComboBox;
    }

    /**
     * <p>[概 要] 資産管理事業所コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseComboBox 資産管理事業所コンボボックス
     */
    private BaseComboBox getBaseComboBox10() {
        if (sisnjgshComboBox == null) {
            sisnjgshComboBox = new BaseComboBox();
            sisnjgshComboBox.setBounds(143, 262, 285, 25);
            sisnjgshComboBox.setEditable(false);
        }
        return sisnjgshComboBox;
    }

    /**
     * <p>[概 要] 警報種別パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0106SP 対応により削除。</p>
     * @return BasePanel 警報種別パネル
     */
//    private BasePanel getJPanelBillDisplay() {
//        if (jPanelBillDisplay == null) {
//            jPanelBillDisplay = new BasePanel();
//            jPanelBillDisplay.setLayout(null);
//            jPanelBillDisplay.setBounds(0, 138, 800, 152);
//            baseLabel11 = new BaseLabel();
//            baseLabel10 = new BaseLabel();
//            baseLabel9 = new BaseLabel();
//            baseLabel8 = new BaseLabel();
//            baseLabel7 = new BaseLabel();
//            baseLabel7.setBounds(12, 0, 120, 25);
//            baseLabel7.setText("ビル：");
//            baseLabel8.setBounds(12, 31, 120, 25);
//            baseLabel8.setText("フロア：");
//            baseLabel9.setBounds(12, 62, 120, 25);
//            baseLabel9.setText("設備・号器：");
//            baseLabel10.setBounds(12, 93, 120, 25);
//            baseLabel10.setText("資産管理会社：");
//            baseLabel11.setBounds(12, 124, 120, 25);
//            baseLabel11.setText("資産管理事業所：");
//
//            jPanelBillDisplay.add(baseLabel7, null);
//            jPanelBillDisplay.add(getBaseComboBox6(), null);
//            jPanelBillDisplay.add(baseLabel8, null);
//            jPanelBillDisplay.add(getBaseComboBox7(), null);
//            jPanelBillDisplay.add(baseLabel9, null);
//            jPanelBillDisplay.add(getBaseComboBox8(), null);
//            jPanelBillDisplay.add(baseLabel11, null);
//            jPanelBillDisplay.add(getBaseComboBox10(), null);
//            jPanelBillDisplay.add(baseLabel10, null);
//            jPanelBillDisplay.add(getBaseComboBox9(), null);
//        }
//        return jPanelBillDisplay;
//    }

    /**
     * <p>[概 要] 警報種別パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BasePanel 警報種別パネル
     */
    private BasePanel getJPanel3() {
        if (jPanel3 == null) {
            jPanel3 = new BasePanel();
            BaseTitledBorder tb = new BaseTitledBorder("警報種別");
            jPanel3.setBorder(tb);
            jPanel3.setBounds(12, 293, 615, 63);
            jPanel3.add(getBaseCheckBox11(), null);
            jPanel3.add(getBaseCheckBox12(), null);
            jPanel3.add(getBaseCheckBox13(), null);
            jPanel3.add(getBaseCheckBox14(), null);
            jPanel3.add(getBaseCheckBox15(), null);
            jPanel3.add(getBaseCheckBox16(), null);
            jPanel3.add(getBaseCheckBox17(), null);
            jPanel3.add(getBaseCheckBox18(), null);
            jPanel3.add(getBaseCheckBox19(), null);
        }
        return jPanel3;
    }

    /**
     * <p>[概 要] ＳＭＪチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseCheckBox ＳＭＪチェックボックス
     */
    private BaseCheckBox getBaseCheckBox11() {
        if (baseCheckBox11 == null) {
            baseCheckBox11 = new BaseCheckBox();
            baseCheckBox11.setText("ＳＭＪ");
            baseCheckBox11.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setSrchButtonStatus();
                }
            });
        }
        return baseCheckBox11;
    }

    /**
     * <p>[概 要] ＭＪチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseCheckBox ＭＪチェックボックス
     */
    private BaseCheckBox getBaseCheckBox12() {
        if (baseCheckBox12 == null) {
            baseCheckBox12 = new BaseCheckBox();
            baseCheckBox12.setText("ＭＪ");
            baseCheckBox12.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setSrchButtonStatus();
                }
            });
        }
        return baseCheckBox12;
    }

    /**
     * <p>[概 要] 通信異常チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseCheckBox 通信異常チェックボックス
     */
    private BaseCheckBox getBaseCheckBox13() {
        if (baseCheckBox13 == null) {
            baseCheckBox13 = new BaseCheckBox();
            baseCheckBox13.setText("通信異常");
            baseCheckBox13.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setSrchButtonStatus();
                }
            });
        }
        return baseCheckBox13;
    }

    /**
     * <p>[概 要] 停電チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseCheckBox 停電チェックボックス
     */
    private BaseCheckBox getBaseCheckBox14() {
        if (baseCheckBox14 == null) {
            baseCheckBox14 = new BaseCheckBox();
            baseCheckBox14.setText("停電");
            baseCheckBox14.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setSrchButtonStatus();
                }
            });
        }
        return baseCheckBox14;
    }

    /**
     * <p>[概 要] ＭＮチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseCheckBox ＭＮチェックボックス
     */
    private BaseCheckBox getBaseCheckBox15() {
        if (baseCheckBox15 == null) {
            baseCheckBox15 = new BaseCheckBox();
            baseCheckBox15.setText("ＭＮ");
            baseCheckBox15.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setSrchButtonStatus();
                }
            });
        }
        return baseCheckBox15;
    }

    /**
     * <p>[概 要] ＳＴチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseCheckBox ＳＴチェックボックス
     */
    private BaseCheckBox getBaseCheckBox16() {
        if (baseCheckBox16 == null) {
            baseCheckBox16 = new BaseCheckBox();
            baseCheckBox16.setText("ＳＴ");
            baseCheckBox16.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setSrchButtonStatus();
                }
            });
        }
        return baseCheckBox16;
    }

    /**
     * <p>[概 要] ＵＳチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseCheckBox ＵＳチェックボックス
     */
    private BaseCheckBox getBaseCheckBox17() {
        if (baseCheckBox17 == null) {
            baseCheckBox17 = new BaseCheckBox();
            baseCheckBox17.setText("ＵＳ");
            baseCheckBox17.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setSrchButtonStatus();
                }
            });
        }
        return baseCheckBox17;
    }

    /**
     * <p>[概 要] ＲＥ試験中チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseCheckBox ＲＥ試験中チェックボックス
     */
    private BaseCheckBox getBaseCheckBox18() {
        if (baseCheckBox18 == null) {
            baseCheckBox18 = new BaseCheckBox();
            baseCheckBox18.setText("ＲＥ試験中");
            baseCheckBox18.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setSrchButtonStatus();
                }
            });
        }
        return baseCheckBox18;
    }

    /**
     * <p>[概 要] その他チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseCheckBox その他チェックボックス
     */
    private BaseCheckBox getBaseCheckBox19() {
        if (baseCheckBox19 == null) {
            baseCheckBox19 = new BaseCheckBox();
            baseCheckBox19.setText("その他");
            baseCheckBox19.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setSrchButtonStatus();
                }
            });
        }
        return baseCheckBox19;
    }

    /**
     * <p>[概 要] 対応分類コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseComboBox 対応分類コンボボックス
     */
    private BaseComboBox getBaseComboBox11() {
        if (baseComboBox11 == null) {
            baseComboBox11 = new BaseComboBox();
            baseComboBox11.setBounds(784, 302, 220, 25);
            baseComboBox11.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        setSrchButtonStatus();
                    }
                }
            });
        }
        return baseComboBox11;
    }

    /**
     * <p>[概 要] 停電原因コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseComboBox 停電原因コンボボックス
     */
    private BaseComboBox getBaseComboBox12() {
        if (baseComboBox12 == null) {
            baseComboBox12 = new BaseComboBox();
            baseComboBox12.setBounds(143, 364, 160, 25);
            baseComboBox12.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        setSrchButtonStatus();
                    }
                }
            });
        }
        return baseComboBox12;
    }

    /**
     * <p>[概 要] 集計区分コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseComboBox 集計区分コンボボックス
     */
    private BaseComboBox getBaseComboBox13() {
        if (baseComboBox13 == null) {
            baseComboBox13 = new BaseComboBox();
            baseComboBox13.setBounds(404, 364, 160, 25);

            BaseComboBoxItem empty = new BaseComboBoxItem(COMBO_EMPTY);
            baseComboBox13.addBaseComboBoxItem(empty);

            // コンボ内容を設定します。
            String[][] strs = null;
            try {
                strs = ReadComboValueManager.getComboValues(this, TOTAL_DIV_XML, false);
            } catch (ComwareConfigAccessException e) {
                // CWK2-0089 SI3 リソース改善 追加開始
                // 警告ログを出力
                WarningLogHelper warningLogHelper = new WarningLogHelper();
                warningLogHelper.setExecutorName(FUNCTION_NAME);
                warningLogHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                warningLogHelper.setMessageId("LF16002");
                warningLogHelper.setMessageValues(new String[] {"集計区分コンボボックス作成"});
                warningLogHelper.setException(e);
                warningLogHelper.writeLog();
                // CWK2-0089 SI3 リソース改善 追加終了
            }

            int length = strs.length;
            for (int i = 0; i < length; i++) {
                String view = trimAll(strs[i][1]);
                if (view != null && view.length() > 0) {
                    if (view.getBytes().length > 20) {
                        String[] temp = StringSplitter.split(view, 20);
                        view = temp[0];
                    }
                } else {
                    view = "";
                }
                // アイテムを追加。
                baseComboBox13.addBaseComboBoxItem(new BaseComboBoxItem(
                        view, strs[i][0]));
            }
            baseComboBox13.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        setSrchButtonStatus();
                    }
                }
            });
        }
        return baseComboBox13;
    }

    /**
     * <p>[概 要] OPC表示コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-32追加
     * @return BaseComboBox ＳＣ引継コンボボックス
     */
    private BaseComboBox getBaseComboBox21() {
        if (baseComboBox21 == null) {
            baseComboBox21 = new BaseComboBox();
            baseComboBox21.setBounds(784, 364, 95, 25);
            baseComboBox21.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        setSrchButtonStatus();
                    }
                }
            });
        }
        return baseComboBox21;
    }

    /**
     * <p>[概 要] 対応進捗状況パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BasePanel 対応進捗状況パネル
     */
    private BasePanel getJPanel4() {
        if (jPanel4 == null) {
            baseLabel99 = new BaseLabel();
            baseLabel98 = new BaseLabel();
            baseLabel21 = new BaseLabel();
            baseLabel20 = new BaseLabel();
            baseLabel19 = new BaseLabel();
            baseLabel18 = new BaseLabel();
            baseLabel17 = new BaseLabel();
            baseLabel16 = new BaseLabel();
            baseLabel15 = new BaseLabel();
            GridLayout gridLayout2 = new GridLayout();
            jPanel4 = new BasePanel();
            BaseTitledBorder tb = new BaseTitledBorder("対応進捗状況");
            jPanel4.setLayout(gridLayout2);
            jPanel4.setBorder(tb);
            jPanel4.setLocation(12, 396);
            jPanel4.setSize(997, 80);
            gridLayout2.setRows(2);
            baseLabel98.setText(COMBO_EMPTY);
            baseLabel99.setText(COMBO_EMPTY);

            gridLayout2.setColumns(8);
            baseLabel15.setText("       ０報連絡：");
            baseLabel16.setText("     電力会社連絡：");
            baseLabel17.setText("         駆付要請：");
            baseLabel18.setText("             駆付：");
            baseLabel19.setText("       修理・措置：");
            baseLabel20.setText("     終報連絡：");
            baseLabel21.setText("         最終検査：");
            jPanel4.add(baseLabel15, null);
            jPanel4.add(getBaseComboBox14(), null);
            jPanel4.add(baseLabel16, null);
            jPanel4.add(getBaseComboBox15(), null);
            jPanel4.add(baseLabel17, null);
            jPanel4.add(getBaseComboBox16(), null);
            jPanel4.add(baseLabel18, null);
            jPanel4.add(getBaseComboBox17(), null);
            jPanel4.add(baseLabel19, null);
            jPanel4.add(getBaseComboBox18(), null);
            jPanel4.add(baseLabel20, null);
            jPanel4.add(getBaseComboBox19(), null);
            jPanel4.add(baseLabel21, null);
            jPanel4.add(getBaseComboBox20(), null);
            jPanel4.add(baseLabel98, null);
            jPanel4.add(baseLabel99, null);
        }
        return jPanel4;
    }

    /**
     * <p>[概 要] ０報連絡コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseComboBox ０報連絡コンボボックス
     */
    private BaseComboBox getBaseComboBox14() {
        if (baseComboBox14 == null) {
            baseComboBox14 = new BaseComboBox();
            baseComboBox14.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        setSrchButtonStatus();
                    }
                }
            });
        }
        return baseComboBox14;
    }

    /**
     * <p>[概 要] 電力会社連絡コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseComboBox 電力会社連絡コンボボックス
     */
    private BaseComboBox getBaseComboBox15() {
        if (baseComboBox15 == null) {
            baseComboBox15 = new BaseComboBox();
            baseComboBox15.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        setSrchButtonStatus();
                    }
                }
            });
        }
        return baseComboBox15;
    }

    /**
     * <p>[概 要] 駆付要請コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseComboBox 駆付要請コンボボックス
     */
    private BaseComboBox getBaseComboBox16() {
        if (baseComboBox16 == null) {
            baseComboBox16 = new BaseComboBox();
            baseComboBox16.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        setSrchButtonStatus();
                    }
                }
            });
        }
        return baseComboBox16;
    }

    /**
     * <p>[概 要] 駆付コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseComboBox 駆付コンボボックス
     */
    private BaseComboBox getBaseComboBox17() {
        if (baseComboBox17 == null) {
            baseComboBox17 = new BaseComboBox();
            baseComboBox17.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        setSrchButtonStatus();
                    }
                }
            });
        }
        return baseComboBox17;
    }

    /**
     * <p>[概 要] 修理・措置コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseComboBox 修理・措置コンボボックス
     */
    private BaseComboBox getBaseComboBox18() {
        if (baseComboBox18 == null) {
            baseComboBox18 = new BaseComboBox();
            baseComboBox18.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        setSrchButtonStatus();
                    }
                }
            });
        }
        return baseComboBox18;
    }

    /**
     * <p>[概 要] 終報連絡コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseComboBox 終報連絡コンボボックス
     */
    private BaseComboBox getBaseComboBox19() {
        if (baseComboBox19 == null) {
            baseComboBox19 = new BaseComboBox();
            baseComboBox19.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        setSrchButtonStatus();
                    }
                }
            });
        }
        return baseComboBox19;
    }

    /**
     * <p>[概 要] 最終検査コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseComboBox 最終検査コンボボックス
     */
    private BaseComboBox getBaseComboBox20() {
        if (baseComboBox20 == null) {
            baseComboBox20 = new BaseComboBox();
            baseComboBox20.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        setSrchButtonStatus();
                    }
                }
            });
        }
        return baseComboBox20;
    }

    /**
     * <p>[概 要] 期間指定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BasePanel 期間指定パネル
     */
    private BasePanel getJPanel5() {
        if (jPanel5 == null) {
            jPanel5 = new BasePanel();
            BaseTitledBorder tb = new BaseTitledBorder("期間指定");
            GridLayout gridLayout5 = new GridLayout();
            jPanel5.setLayout(gridLayout5);
            jPanel5.setBorder(tb);
            gridLayout5.setRows(3);
            gridLayout5.setColumns(1);
            jPanel5.add(getJPanel6(), null);
            jPanel5.add(getJPanel7(), null);
            jPanel5.add(getJPanel8(), null);
            jPanel5.setBounds(12, 482, 997, 123);
        }
        return jPanel5;
    }

    /**
     * <p>[概 要] 期間指定（上段）パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BasePanel 期間指定（上段）パネル
     */
    private BasePanel getJPanel6() {
        if (jPanel6 == null) {
            baseLabel25 = new BaseLabel();
            baseLabel24 = new BaseLabel();
            baseLabel23 = new BaseLabel();
            baseLabel22 = new BaseLabel();
            jPanel6 = new BasePanel();
            jPanel6.setLayout(null);
            baseLabel22.setBounds(346, 5, 20, 25);
            baseLabel22.setText("時");
            baseLabel23.setBounds(416, 5, 50, 25);
            baseLabel23.setText("分　～　");
            baseLabel24.setBounds(706, 5, 20, 25);
            baseLabel24.setText("時");
            baseLabel25.setBounds(776, 5, 20, 25);
            baseLabel25.setText("分");
            jPanel6.add(getBaseCheckBox20(), null);
            jPanel6.add(getBaseSpinner1(), null);
            jPanel6.add(baseLabel22, null);
            jPanel6.add(getBaseSpinner2(), null);
            jPanel6.add(baseLabel23, null);
            jPanel6.add(getBaseSpinner3(), null);
            jPanel6.add(baseLabel24, null);
            jPanel6.add(getBaseSpinner4(), null);
            jPanel6.add(baseLabel25, null);
            jPanel6.add(getBaseCalendarPanel(), null);
            jPanel6.add(getBaseCalendarPanel1(), null);
        }
        return jPanel6;
    }

    /**
     * <p>[概 要] 期間指定（下段段）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BasePanel 期間指定（下段段）ラベル
     */
    private BasePanel getJPanel7() {
        if (jPanel7 == null) {
            baseLabel29 = new BaseLabel();
            baseLabel28 = new BaseLabel();
            baseLabel27 = new BaseLabel();
            baseLabel26 = new BaseLabel();
            jPanel7 = new BasePanel();
            jPanel7.setLayout(null);
            baseLabel26.setBounds(346, 5, 20, 25);
            baseLabel26.setText("時");
            baseLabel27.setBounds(416, 5, 50, 25);
            baseLabel27.setText("分　～　");
            baseLabel28.setBounds(706, 5, 20, 25);
            baseLabel28.setText("時");
            baseLabel29.setBounds(776, 5, 20, 25);
            baseLabel29.setText("分");
            jPanel7.add(getBaseCheckBox21(), null);
            jPanel7.add(getBaseSpinner5(), null);
            jPanel7.add(baseLabel26, null);
            jPanel7.add(getBaseSpinner6(), null);
            jPanel7.add(baseLabel27, null);
            jPanel7.add(getBaseSpinner7(), null);
            jPanel7.add(baseLabel28, null);
            jPanel7.add(getBaseSpinner8(), null);
            jPanel7.add(baseLabel29, null);
            jPanel7.add(getBaseCalendarPanel2(), null);
            jPanel7.add(getBaseCalendarPanel3(), null);
        }
        return jPanel7;
    }

    /**
     * <p>[概 要] 警報発生日時チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseCheckBox 警報発生日時チェックボックス
     */
    private BaseCheckBox getBaseCheckBox20() {
        if (baseCheckBox20 == null) {
            baseCheckBox20 = new BaseCheckBox();
            baseCheckBox20.setText("発生日時");
            baseCheckBox20.setBounds(5, 5, 100, 25);
            baseCheckBox20.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setSrchButtonStatus();
                }
            });
        }
        return baseCheckBox20;
    }

    /**
     * <p>[概 要] 時Spinner（警報発生日時：開始）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseSpinner 時Spinner（警報発生日時：開始）
     */
    private BaseSpinner getBaseSpinner1() {
        if (baseSpinner1 == null) {
            baseSpinner1 = new BaseSpinner();
            baseSpinner1.setDefinition(0, 0, 23, 1, "#00");
            baseSpinner1.setBounds(301, 5, 40, 25);
        }
        return baseSpinner1;
    }

    /**
     * <p>[概 要] 分Spinner（警報発生日時：開始）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseSpinner 分Spinner（警報発生日時：開始）
     */
    private BaseSpinner getBaseSpinner2() {
        if (baseSpinner2 == null) {
            baseSpinner2 = new BaseSpinner();
            baseSpinner2.setDefinition(0, 0, 59, 1, "#00");
            baseSpinner2.setBounds(371, 5, 40, 25);
        }
        return baseSpinner2;
    }

    /**
     * <p>[概 要] 時Spinner（警報発生日時：終了）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseSpinner 時Spinner（警報発生日時：終了）
     */
    private BaseSpinner getBaseSpinner3() {
        if (baseSpinner3 == null) {
            baseSpinner3 = new BaseSpinner();
            baseSpinner3.setDefinition(getHour(), 0, 23, 1, "#00");
            baseSpinner3.setBounds(661, 5, 40, 25);
        }
        return baseSpinner3;
    }

    /**
     * <p>[概 要] 分Spinner（警報発生日時：終了）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseSpinner 分Spinner（警報発生日時：終了）
     */
    private BaseSpinner getBaseSpinner4() {
        if (baseSpinner4 == null) {
            baseSpinner4 = new BaseSpinner();
            baseSpinner4.setDefinition(getMinute(), 0, 59, 1, "#00");
            baseSpinner4.setBounds(731, 5, 40, 25);
        }
        return baseSpinner4;
    }

    /**
     * <p>[概 要] 警報復旧日時チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseCheckBox 警報復旧日時チェックボックス
     */
    private BaseCheckBox getBaseCheckBox21() {
        if (baseCheckBox21 == null) {
            baseCheckBox21 = new BaseCheckBox();
            baseCheckBox21.setBounds(5, 5, 100, 25);
            baseCheckBox21.setText("復旧日時");
            baseCheckBox21.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setSrchButtonStatus();
                }
            });
        }
        return baseCheckBox21;
    }

    /**
     * <p>[概 要] 時Spinner（警報復旧日時：開始）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseSpinner 時Spinner（警報復旧日時：開始）
     */
    private BaseSpinner getBaseSpinner5() {
        if (baseSpinner5 == null) {
            baseSpinner5 = new BaseSpinner();
            baseSpinner5.setDefinition(0, 0, 23, 1, "#00");
            baseSpinner5.setBounds(301, 5, 40, 25);
        }
        return baseSpinner5;
    }

    /**
     * <p>[概 要] 分Spinner（警報復旧日時：開始）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseSpinner 分Spinner（警報復旧日時：開始）
     */
    private BaseSpinner getBaseSpinner6() {
        if (baseSpinner6 == null) {
            baseSpinner6 = new BaseSpinner();
            baseSpinner6.setDefinition(0, 0, 59, 1, "#00");
            baseSpinner6.setBounds(371, 5, 40, 25);
        }
        return baseSpinner6;
    }

    /**
     * <p>[概 要] 時Spinner（警報復旧日時：終了）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BaseSpinner 時Spinner（警報復旧日時：終了）
     */
    private BaseSpinner getBaseSpinner7() {
        if (baseSpinner7 == null) {
            baseSpinner7 = new BaseSpinner();
            baseSpinner7.setDefinition(getHour(), 0, 23, 1, "#00");
            baseSpinner7.setBounds(661, 5, 40, 25);
        }
        return baseSpinner7;
    }

    /**
     * <p>[概 要] 分Spinner（警報復旧日時：終了）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseSpinner 分Spinner（警報復旧日時：終了）
     */
    private BaseSpinner getBaseSpinner8() {
        if (baseSpinner8 == null) {
            baseSpinner8 = new BaseSpinner();
            baseSpinner8.setDefinition(getMinute(), 0, 59, 1, "#00");
            baseSpinner8.setBounds(731, 5, 40, 25);
        }
        return baseSpinner8;
    }

    /**
     * <p>[概 要] 書式パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel 書式パネル
     */
    private BasePanel getJPanel8() {
        if (jPanel8 == null) {
            baseLabel = new BaseLabel();
            baseLabel36 = new BaseLabel();
            baseLabel35 = new BaseLabel();
            baseLabel34 = new BaseLabel();
            baseLabel32 = new BaseLabel();
            baseLabel31 = new BaseLabel();
            baseLabel30 = new BaseLabel();
            jPanel8 = new BasePanel();
            jPanel8.setLayout(null);
            baseLabel30.setBounds(111, 5, 120, 25);
            baseLabel30.setText("（YYYY/MM/DD）");
            baseLabel31.setBounds(305, 5, 40, 25);
            baseLabel31.setText("（HH）");
            baseLabel32.setBounds(371, 5, 40, 25);
            baseLabel32.setText("（MM）");
            baseLabel34.setBounds(471, 5, 120, 25);
            baseLabel34.setText("（YYYY/MM/DD）");
            baseLabel35.setBounds(661, 5, 40, 25);
            baseLabel35.setText("（HH）");
            baseLabel36.setBounds(731, 5, 40, 25);
            baseLabel36.setText("（MM）");
            baseLabel.setBounds(440, 5, 40, 25);
            baseLabel.setText("～");
            jPanel8.add(baseLabel30, null);
            jPanel8.add(baseLabel31, null);
            jPanel8.add(baseLabel32, null);
            jPanel8.add(baseLabel34, null);
            jPanel8.add(baseLabel35, null);
            jPanel8.add(baseLabel36, null);
            jPanel8.add(baseLabel, null);
        }
        return jPanel8;
    }

    /**
     * <p>[概 要] 実行ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 実行ボタン
     */
    private BaseButton getBaseButton9() {
        if (baseButton9 == null) {
            baseButton9 = new BaseButton();
            baseButton9.setText("実行");
            baseButton9.setLocation(12, 616);
            baseButton9.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    execute();
                }
            });
        }
        return baseButton9;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 閉じるボタン
     */
    private BaseButton getBaseButton10() {
        if (baseButton10 == null) {
            baseButton10 = new BaseButton();
            baseButton10.setText("閉じる");
            baseButton10.setLocation(888, 616);
            baseButton10.addActionListener(new CloseButtonActionAdapter(this));
        }
        return baseButton10;
    }

    /**
     * <p>[概 要] 前画面のインスタンスとパラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 前画面のインスタンス
     * @param parameter 前画面から受け取った画面間パラメータ
     */
    public void receiveParameter(AbstractFrame parentFrame, Object parameter) {

        if (parameter == null) {
            // パラメータが null の場合、コンボボックスの初期表示処理を行う
            doDisplaySupportInfoSearchCondSetupCL();
        }

        if ((isEnabled() || parentFrame instanceof SupportInfoSrchListCL)
                && parameter != null) {
            // 画面をロックされていない場合
            this.cp = (SupportInfoSearchCondSetupCP) parameter;

            // コンボボックスを初期表示する。
            doDisplaySupportInfoSearchCondSetupCL();
        }
    }
    
    // IV-V1-2-3 追加開始
    /**
     * <p>[概 要] 前画面のインスタンスとパラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 前画面のインスタンス
     * @param parameter 前画面から受け取った画面間パラメータ
     */
    public void receiveSearchParameter(AbstractFrame parentFrame, Object parameter) {

        this.cp = (SupportInfoSearchCondSetupCP) parameter;

        // コンボボックスを初期表示する。
        doDisplaySupportInfoSearchCondSetupCL();
    }
    // IV-V1-2-3 追加終了

    /**
     * <p>[概 要] 前画面からパラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameter 前画面から受け取った画面間パラメータ
     */
    public void receiveParameter(Object parameter) {
        receiveParameter(null, parameter);
    }

    /**
     * <p>[概 要] 警報発生日（開始）カレンダーパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseCalendarPanel
     */
    private BaseCalendarPanel getBaseCalendarPanel() {
        if (baseCalendarPanel == null) {
            baseCalendarPanel = new BaseCalendarPanel();
            baseCalendarPanel.setBounds(111, 5, 157, 26);
            // デフォルトを設定します。
            baseCalendarPanel.setDate(getPrevDay());
            baseCalendarPanel.getDateTxtFld().getDocument()
                    .addDocumentListener(new DocumentListener() {
                public void insertUpdate(DocumentEvent e) {
                    setSrchButtonStatus();
                }
                public void removeUpdate(DocumentEvent e) {
                    setSrchButtonStatus();
                }
                public void changedUpdate(DocumentEvent e) {
                }
            });
        }
        return baseCalendarPanel;
    }

    /**
     * <p>[概 要] 警報発生日（終了）カレンダーパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseCalendarPanel
     */
    private BaseCalendarPanel getBaseCalendarPanel1() {
        if (baseCalendarPanel1 == null) {
            baseCalendarPanel1 = new BaseCalendarPanel();
            baseCalendarPanel1.setBounds(471, 5, 157, 26);
            // デフォルトを設定します。
            baseCalendarPanel1.setDate(getToday());
            baseCalendarPanel1.getDateTxtFld().getDocument()
                    .addDocumentListener(new DocumentListener() {
                public void insertUpdate(DocumentEvent e) {
                    setSrchButtonStatus();
                }
                public void removeUpdate(DocumentEvent e) {
                    setSrchButtonStatus();
                }
                public void changedUpdate(DocumentEvent e) {
                }
            });
        }
        return baseCalendarPanel1;
    }
    /**
     * <p>[概 要] 警報復旧日（開始）カレンダーパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseCalendarPanel
     */
    private BaseCalendarPanel getBaseCalendarPanel2() {
        if (baseCalendarPanel2 == null) {
            baseCalendarPanel2 = new BaseCalendarPanel();
            baseCalendarPanel2.setBounds(111, 5, 157, 26);
            // デフォルトを設定します。
            baseCalendarPanel2.setDate(getPrevDay());
            baseCalendarPanel2.getDateTxtFld().getDocument()
                    .addDocumentListener(new DocumentListener() {
                public void insertUpdate(DocumentEvent e) {
                    setSrchButtonStatus();
                }
                public void removeUpdate(DocumentEvent e) {
                    setSrchButtonStatus();
                }
                public void changedUpdate(DocumentEvent e) {
                }
            });
        }
        return baseCalendarPanel2;
    }
    /**
     * <p>[概 要] 警報復旧日（終了）カレンダーパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseCalendarPanel
     */
    private BaseCalendarPanel getBaseCalendarPanel3() {
        if (baseCalendarPanel3 == null) {
            baseCalendarPanel3 = new BaseCalendarPanel();
            baseCalendarPanel3.setBounds(471, 5, 157, 26);
            // デフォルトを設定します。
            baseCalendarPanel3.setDate(getToday());
            baseCalendarPanel3.getDateTxtFld().getDocument()
                    .addDocumentListener(new DocumentListener() {
                public void insertUpdate(DocumentEvent e) {
                    setSrchButtonStatus();
                }
                public void removeUpdate(DocumentEvent e) {
                    setSrchButtonStatus();
                }
                public void changedUpdate(DocumentEvent e) {
                }
            });
        }
        return baseCalendarPanel3;
    }

    /**
     * <p>[概 要] 前日の日付を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 前日の日付
     */
    private String getPrevDay() {
        GregorianCalendar date = new GregorianCalendar();
        date.add(Calendar.DATE, -1);

        // フォーマット作成
        DecimalFormat zero = new DecimalFormat("00");

        int year = date.get(Calendar.YEAR);
        int month = date.get(Calendar.MONTH) + 1;
        int day = date.get(Calendar.DATE);
        String precDay = year + "/" + zero.format(month) + "/" + zero.format(day);

        return precDay;
    }

    /**
     * <p>[概 要] 今日の日付を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 今日の日付
     */
    private String getToday() {
        GregorianCalendar date = new GregorianCalendar();

        // フォーマット作成
        DecimalFormat zero = new DecimalFormat("00");

        int year = date.get(Calendar.YEAR);
        int month = date.get(Calendar.MONTH) + 1;
        int day = date.get(Calendar.DATE);
        String today = year + "/" + zero.format(month) + "/" + zero.format(day);

        return today;
    }

    /**
     * <p>[概 要] 現在の時(24時間)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時(24時間)
     */
    private int getHour() {

        GregorianCalendar date = new GregorianCalendar();
        int hour = date.get(Calendar.HOUR_OF_DAY);

        return hour;
    }

    /**
     * <p>[概 要] 現在の分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 分
     */
    private int getMinute() {

        GregorianCalendar date = new GregorianCalendar();
        int minute = date.get(Calendar.MINUTE);

        return minute;
    }

    /*-------------------------------------------------------------------*/
    /* フィルタポップアップメニューの為の実装                            */
    /*-------------------------------------------------------------------*/
    /**
     * <p>[概 要] 対応情報検索条件設定メニューアイテムクリエイターを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応情報検索条件設定メニューアイテム
     */
    public static IFilterMenuItemCreation createFilterPopupMenuItemCreator() {

        SupportSituationFilterPopupMenuItemCreator menuItemCreator =
            menuItemCreator = new SupportSituationFilterPopupMenuItemCreator();

        // 対応情報検索条件設定メニューアイテムクリエイタークラスを返します。
        return menuItemCreator;
    }

    /**
     * <p>[概 要] 検索条件設定画面表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void doResultDisplay() {
        // コンボボックスデータBOを作成します。
        SupportInfoListComboBO comboBO = new SupportInfoListComboBO();
        if (resBO.getComboData() != null) {
            comboBO = resBO.getComboData();
        }

        // 検索条件BOを取得する
        SupportInfoSearchBO dataBO = new SupportInfoSearchBO();
        if (reqBO.getSearchBO() != null) {
            dataBO = reqBO.getSearchBO();
        }

        // イベントが無効にセット
        invalFlg = false;
        String selCode = "";
        // エリアコンボボックス
        List wkList = comboBO.getAreaResultList();
        if (wkList != null && wkList.size() > 0) {
            selCode = "";
            if (dataBO.getSitenCd() != NullValueConstants.INT_NULL) {
                selCode = Integer.toString(dataBO.getSitenCd());
            }
            setComboboxList(areaComboBox, wkList,
                    SupportInfoListComboBO.SITEN_NM,
                    SupportInfoListComboBO.SITEN_CD,
                    selCode, SupportInfoListComboBO.OPSSBT_CD);
        }
        boolean oyaFlg = (areaComboBox.getSelectedIndex() > 0);
        if (!oyaFlg) {
            kenikiComboBox.setEnabled(false);
        }
        // 県域コンボボックス
        wkList = comboBO.getPreRegResultList();
        if (oyaFlg && wkList != null && wkList.size() > 0) {
            selCode = "";
            if (dataBO.getEigyoCd() != NullValueConstants.INT_NULL) {
                selCode = Integer.toString(dataBO.getEigyoCd());
            }
            setComboboxList(kenikiComboBox, wkList,
                    SupportInfoListComboBO.EIGYO_NM,
                    SupportInfoListComboBO.EIGYO_CD, selCode);
        }
        oyaFlg = (kenikiComboBox.getSelectedIndex() > 0);
        if (!oyaFlg) {
            scComboBox.setEnabled(false);
        }
        // サービスセンタコンボボックス
        wkList = comboBO.getServCntResultList();
        if (oyaFlg && wkList != null && wkList.size() > 0) {
            selCode = "";
            if (dataBO.getScCd() != NullValueConstants.INT_NULL) {
                selCode = Integer.toString(dataBO.getScCd());
            }
            setComboboxList(scComboBox, wkList,
                    SupportInfoListComboBO.SC_NM,
                    SupportInfoListComboBO.SC_CD, selCode);
        }
        oyaFlg = (scComboBox.getSelectedIndex() > 0);
        if (!oyaFlg) {
            billComboBox.setEnabled(false);
        }
        // ビルコンボボックス
        wkList = comboBO.getBillCntResultList();
        if (oyaFlg && wkList != null && wkList.size() > 0) {
            selCode = "";
            if (dataBO.getBillId() != null) {
                selCode = dataBO.getBillId();
            }
            setComboboxList(billComboBox, wkList,
                    SupportInfoListComboBO.BILL_NM,
                    SupportInfoListComboBO.BILL_ID, selCode);
        }
        oyaFlg = (billComboBox.getSelectedIndex() > 0);
        if (!oyaFlg) {
            floorComboBox.setEnabled(false);
        }
        // フロアコンボボックス
        wkList = comboBO.getFloorCntResultList();
        if (oyaFlg && wkList != null && wkList.size() > 0) {
            selCode = "";
            if (dataBO.getFloorCd() != NullValueConstants.INT_NULL) {
                selCode = String.valueOf(dataBO.getFloorCd());
            }
            setComboboxList(floorComboBox, wkList,
                    SupportInfoListComboBO.FLOOR_NM,
                    SupportInfoListComboBO.FLOOR_CD, selCode);
        }
        oyaFlg = (floorComboBox.getSelectedIndex() > 0);
        if (!oyaFlg) {
            setubiComboBox.setEnabled(false);
        }

        // 設備コンボボックス
        wkList = comboBO.getSetubiGoukiCntResultList();
        if (wkList != null && wkList.size() > 0) {
            selCode = "";
            if (dataBO.getSotiId() != null) {
                selCode = dataBO.getSotiId();
            }
            setEquipComboboxList(setubiComboBox, wkList,
                    SupportInfoListComboBO.SOT_NM1,
                    SupportInfoListComboBO.SOTI_ID, selCode);
        }

        // 資産管理会社コンボボックス
        wkList = comboBO.getSisanKResultList();
        if (wkList != null && wkList.size() > 0) {
            selCode = "";
            if (dataBO.getSisnkaiCd() != NullValueConstants.INT_NULL) {
                selCode = Integer.toString(dataBO.getSisnkaiCd());
            }
            setComboboxList(sisnkaiComboBox, wkList,
                    SupportInfoListComboBO.SISNKAI_NM,
                    SupportInfoListComboBO.SISNKAI_CD, selCode);
            // 資産管理会社リストを退避します。
            sisnKaiItems = wkList;
        }

        oyaFlg = (sisnkaiComboBox.getSelectedIndex() > 0);
        if (!oyaFlg) {
            sisnjgshComboBox.setEnabled(false);
        }
        // 資産事務所コンボボックス
        wkList = comboBO.getSisanJResultList();
        if (oyaFlg && wkList != null && wkList.size() > 0) {
            selCode = "";
            if (dataBO.getSisnjgshCd() != NullValueConstants.INT_NULL) {
                selCode = Integer.toString(dataBO.getSisnjgshCd());
            }
            setComboboxList(sisnjgshComboBox, wkList,
                    SupportInfoListComboBO.SISNJGSH_NM,
                    SupportInfoListComboBO.SISNJGSH_CD, selCode);
        }

        if (reqBO.getInitFlg()) {
            // テキストボックスの表示
            if (dataBO.getJohokbnCd() != NullValueConstants.INT_NULL
                    && dataBO.getJohokbnCd() == JohoKbnCdConstants.EXBIZ_MONITOR_OFF) {
                if (cp != null) {
                    // ビル～設備までの名称をセットします。
                    if (cp.getBillTaNm() != null && cp.getBillTaNm().trim().length() > 0) {
                        setDisableCombobox(billComboBox, cp.getBillTaNm(), cp.getBillId());
                    }

                    // フロア名称のセット
                    if (cp.getFloorTaNm() != null && cp.getFloorTaNm().trim().length() > 0) {
                        setDisableCombobox(floorComboBox, cp.getFloorTaNm(), String.valueOf(cp.getFloorCd()));
                    }

                    // 設備名称のセット
                    if (cp.getTaiouSotNm() != null && cp.getTaiouSotNm().trim().length() > 0) {
                        setDisableCombobox(setubiComboBox, cp.getTaiouSotNm(), cp.getSotiId());
                    }
                }
            }

            // CWK2-0106SP 削除開始
//            // 検索結果の閾値を取得
//            if (resBO.getMaxSelCount() != NullValueConstants.INT_NULL) {
//                maxSelCount = resBO.getMaxSelCount();
//            }
            // CWK2-0106SP 削除終了

            // 情報区分コンボボックス
            wkList = comboBO.getJyohoKbnResultList();
            if (wkList != null && wkList.size() > 0) {
                selCode = "";
                setComboboxList(baseComboBox1, wkList,
                        SupportInfoListComboBO.JOHOKBN_NM,
                        SupportInfoListComboBO.JOHOKBN_CD, selCode);
            }

            // ＳＣ引継コンボボックス
            wkList = comboBO.getScHikitugiList();
            if (wkList != null && wkList.size() > 0) {
                selCode = "";
                setComboboxList(baseComboBox2, wkList,
                        SupportInfoListComboBO.SC_HIKITUGI_NM,
                        SupportInfoListComboBO.SC_HIKITUGI_CD, selCode);
            }

            // 対応分類コンボボックス
            wkList = comboBO.getTaiouBnruiResultList();
            if (wkList != null && wkList.size() > 0) {
                selCode = "";
                setComboboxList(baseComboBox11, wkList,
                        SupportInfoListComboBO.TAIOUBUNRUI_NM,
                        SupportInfoListComboBO.TAIOUBUNRUI_CD, selCode);
            }
            // 停電原因コンボボックス
            wkList = comboBO.getTeidenResultList();
            if (wkList != null && wkList.size() > 0) {
                selCode = "";
                setComboboxList(baseComboBox12, wkList,
                        SupportInfoListComboBO.TIDEN_GEIN,
                        SupportInfoListComboBO.TIDEN_GEIN_CD, selCode);
            }
            // v2_2-32追加開始
            // ＯＰＣ表示コンボボックス
            wkList = comboBO.getOpcList();
            if (wkList != null && wkList.size() > 0) {
                selCode = "";
                setComboboxList(baseComboBox21, wkList,
                        SupportInfoListComboBO.OPC_NM,
                        SupportInfoListComboBO.OPC_CD, selCode);
            }
            // v2_2-32追加終了
            // ０報連絡コンボボックス
            wkList = comboBO.getZerohoList();
            if (wkList != null && wkList.size() > 0) {
                selCode = "";
                setComboboxList(baseComboBox14, wkList,
                        SupportInfoListComboBO.ZEROHOU_NM,
                        SupportInfoListComboBO.ZEROHOU_CD, selCode);
            }
            // 電力会社連絡コンボボックス
            wkList = comboBO.getRendenList();
            if (wkList != null && wkList.size() > 0) {
                selCode = "";
                setComboboxList(baseComboBox15, wkList,
                        SupportInfoListComboBO.REN_DEN_NM,
                        SupportInfoListComboBO.REN_DEN_CD, selCode);
            }
            // 駆付要請コンボボックス
            wkList = comboBO.getKaketukeReList();
            if (wkList != null && wkList.size() > 0) {
                selCode = "";
                setComboboxList(baseComboBox16, wkList,
                        SupportInfoListComboBO.KAKETUKE_RE_NM,
                        SupportInfoListComboBO.KAKETUKE_RE_CD, selCode);
            }
            // 駆付コンボボックス
            wkList = comboBO.getKaketukeList();
            if (wkList != null && wkList.size() > 0) {
                selCode = "";
                setComboboxList(baseComboBox17, wkList,
                        SupportInfoListComboBO.KAKETUKE_NM,
                        SupportInfoListComboBO.KAKETUKE_CD, selCode);
            }
            // 修理・措置コンボボックス
            wkList = comboBO.getSyuuriList();
            if (wkList != null && wkList.size() > 0) {
                selCode = "";
                setComboboxList(baseComboBox18, wkList,
                        SupportInfoListComboBO.SYUURI_NM,
                        SupportInfoListComboBO.SYUURI_CD, selCode);
            }
            // 終報連絡 コンボボックス
            wkList = comboBO.getRenendList();
            if (wkList != null && wkList.size() > 0) {
                selCode = "";
                setComboboxList(baseComboBox19, wkList,
                        SupportInfoListComboBO.REN_END_NM,
                        SupportInfoListComboBO.REN_END_CD, selCode);
            }
            // 最終検査コンボボックス
            wkList = comboBO.getEkensaList();
            if (wkList != null && wkList.size() > 0) {
                selCode = "";
                setComboboxList(baseComboBox20, wkList,
                        SupportInfoListComboBO.EKNSA_NM,
                        SupportInfoListComboBO.EKNSA_CD, selCode);
            }
        }
        // 実行ボタンの活性制御
        setSrchButtonStatus();
        // イベント有効フラグを有効にする
        invalFlg = true;
    }

    /**
     * <p>概 要] リクエストBOの共通項目をセットします。</p>
     * <p>詳 細] 特にありません。</p>
     * <p>備 考] 特にありません。</p>
     * @return リクエストBO
     */
    private SupportInfoReqBO getRequestBO() {
        SupportInfoReqBO requestBO = new SupportInfoReqBO();
        // メッセージIDをセットする
        requestBO.setMessageId(MESSAGE_ID);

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

        return requestBO;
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

        // 検索条件ＢＯを作成
        SupportInfoSearchBO srchBo = new SupportInfoSearchBO();
        if (cp != null) {
            srchBo.setSitenCd(cp.getSitenCd());
            srchBo.setEigyoCd(cp.getEigyoCd());
            srchBo.setScCd(cp.getScCd());
            if (cp.getJohokbnCd() != JohoKbnCdConstants.EXBIZ_MONITOR_OFF) {
                srchBo.setBillId(cp.getBillId());
                srchBo.setFloorCd(cp.getFloorCd());
                srchBo.setSotiId(cp.getSotiId());
                srchBo.setTaiouSotiSbtCd(cp.getTaiouSotisbtCd());
            }
            srchBo.setSisnkaiCd(cp.getSisnkaiSotaCd());
            srchBo.setSisnjgshCd(cp.getSisnjgshCd());
            srchBo.setJohokbnCd(cp.getJohokbnCd());
        }
        reqBO.setSearchBO(srchBo);

        // OPC区分取得処理です。
        setOpcSbtCd();
        if (cp != null) {
            reqBO.setOpcSbtCd(cp.getOpcSbtCd());
            opcSbtCd = cp.getOpcSbtCd();
        } else {
            reqBO.setOpcSbtCd(opcSbtCd);
        }

        // 処理区分をセット
        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
        // CWK2-0106SP 修正開始
//        // 端末情報を取得
//        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
        // CWK2-0106SP 修正終了
        // 激甚状態をセットします。
        reqBO.setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());

        // 初期表示処理を非同期で行うスレッド
        SComEventThread thrd = new SComEventThread(this, reqBO);
        thrd.start();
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
        // CWK2-0106SP 修正開始
//        String bkcode = "";
        // CWK2-0106SP 修正終了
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
                    String tmpStr = code;
                    if (addLength > 0) {
                        tmpStr = tmpStr.substring(addLength);
                    }
                    if (selCode.equals(tmpStr)) {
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
     * <p>[概 要] コンボボックスの選択肢リストを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox コンボボックス
     * @param dataList データリスト
     * @param keyView 表示内容キー
     * @param keyCode コードキー
     * @param selCode 選択状態
     */
    private void setEquipComboboxList(BaseComboBox comboBox,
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
        // CWK2-0106SP 修正開始
//        String bkcode = "";
        // CWK2-0106SP 修正終了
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
                    if (selCode.equals(code)) {
                        idx = i + 1;
                    }
                }
                BaseComboBoxItem item = new BaseComboBoxItem(view, code);
                comboBox.addBaseComboBoxItem(item);
            }
        }
        comboBox.setSelectedIndex(idx);
    }

    /**
     * <P>[概 要] コンボボックス選択値が変更された場合、呼ばれます。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param idx ウインドウイベント
     */
    protected void combAreaChangeActionPerformed(int idx) {
        // 画面表示中イベントを無効にする
        if (!invalFlg) {
            return;
        }

        // 検索フラグ
        String[] srchFlg = {"", "", "", "", "", "", "", ""};
        String srchType = "";
        for (int i = 0; i < srchFlg.length; i++) {
            srchFlg[i] = SupportInfoReqBO.SEARCH_TYPE_OFF;
        }
        // コンボボックスを初期化します。
        BaseComboBox[] cbx = new BaseComboBox[] {areaComboBox, kenikiComboBox,
                scComboBox, billComboBox, floorComboBox, setubiComboBox};

        // 検索条件の取得をします。
        String sitenSelCd = areaComboBox.getSelectedCode();

        // 画面入力値をリクエストBOへセットします。
        SupportInfoSearchBO srchBo = new SupportInfoSearchBO();
        if (sitenSelCd != null && sitenSelCd.length() > 0) {
            srchBo.setSitenCd(parseInt(sitenSelCd.substring(1)));
        }
        if (idx > 0) {
            srchBo.setEigyoCd(getComboSelCode(kenikiComboBox));
        }
        if (idx > 1) {
            srchBo.setScCd(getComboSelCode(scComboBox));
        }
        if (idx > 2) {
            srchBo.setBillId(billComboBox.getSelectedCode());
        }
        if (idx > 3) {
            srchBo.setFloorCd(getComboSelCode(floorComboBox));
        }

        // サーバへ送信するかどうかを判断する
        if (cbx[idx].getSelectedIndex() > 0) {
            srchFlg[idx + 1] = SupportInfoReqBO.SEARCH_TYPE_ON;
            // 現在情報をクリアします。
            clearComboBox(srchFlg, idx + 1);
        } else {
            // 現在情報をクリアします。
            clearComboBox(srchFlg, idx + 1);
            // 実行ボタンの活性制御
            setSrchButtonStatus();
            return;
        }

        // リクエストＢＯを作成
        reqBO = getRequestBO();

        // 初期フラグをセットする
        reqBO.setInitFlg(false);
        // データBOをセット
        reqBO.setSearchBO(srchBo);
        // CWK2-0106SP 修正開始
//        // 端末情報インスタンスを取得します。
//        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
        // CWK2-0106SP 修正終了
        // 東西ＯＰＣ識別ＣＤをセット
        setOpcSbtCd();
        reqBO.setOpcSbtCd(opcSbtCd);
        // 激甚フラグを設定します。
        reqBO.setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());

        // 検索タイプを生成します。
        for (int j = 0; j < srchFlg.length; j++) {
            srchType = srchType + srchFlg[j];
        }
        reqBO.setSrchType(srchType);

        // 処理区分をセット
        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);

        // 初期表示処理を非同期で行うスレッド
        SComEventThread thrd = new SComEventThread(this, reqBO);
        thrd.start();
    }

    /**
     * <P>[概 要] 資産管理会社のコンボボックス選択値が変更された場合、呼ばれます。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     */
    protected void combSisnkaiChangeActionPerformed() {
        // 画面表示中イベントを無効にする
        if (!invalFlg) {
            return;
        }

        // 会社が選択されていない場合
        sisnjgshComboBox.removeAllItems();
        // コンボボックスが入力されている場合は、事業所をクリアします。
        if (sisnkaiComboBox.getSelectedIndex() <= 0) {
            // コンボの使用可否を設定します。
            sisnjgshComboBox.setEnabled(false);
            // 実行ボタンの活性制御
            setSrchButtonStatus();
        } else {
            // リクエストＢＯを作成
            sisnjgshComboBox.setEnabled(true);
            reqBO = getRequestBO();
            SupportInfoSearchBO srchBo = new SupportInfoSearchBO();

            // 画面入力値をリクエストBOへセットします。
            srchBo.setSisnkaiCd(getComboSelCode(sisnkaiComboBox));

            // 初期フラグをセットする
            reqBO.setInitFlg(false);
            // データBOをセット
            reqBO.setSearchBO(srchBo);
            // CWK2-0106SP 修正開始
//            // 端末情報インスタンスを取得します。
//            ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
            // CWK2-0106SP 修正終了
            // 東西ＯＰＣ識別ＣＤをセット
            setOpcSbtCd();
            reqBO.setOpcSbtCd(opcSbtCd);
            // 激甚状態をセットします。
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
     * <p>[概 要] お客様子画面から遷移パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelivListCust 結果
     */
    public void custSearchCallBack(List newDelivListCust) {
        this.delivListCust = newDelivListCust;

        // 戻り値が取得できた場合、戻り値を設定します。
        if (delivListCust != null && delivListCust.size() > 0) {
            CustSearchinfoCP custSearchinfoCp = (CustSearchinfoCP) delivListCust.get(0);
            if (MHH.isDebug()) {
                MHH.debug("お客様検索戻りパラメータ:" + custSearchinfoCp.toString());
            }
            // 顧客IDを取得します。
            this.kokyakuId = custSearchinfoCp.getKokyakuId();

            // 資産管理事業所までの名称をセットします。
            setDisableCombobox(sisnkaiComboBox, custSearchinfoCp.getCostomerNm(), null);
            setDisableCombobox(sisnjgshComboBox, custSearchinfoCp.getBusyoNm(), null);
        }
    }

    /**
     * <p>[概 要] ビル検索子画面から遷移パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelivListBil 結果
     */
    public void bilSrchCallBack(List newDelivListBil) {
        this.delivListBil = newDelivListBil;

        // 戻り値が取得できた場合、戻り値を設定します。
        if (delivListBil.size() > 0) {

            BilDataCP bilDataCp = (BilDataCP)delivListBil.get(0);
            if (MHH.isDebug()) {
                MHH.debug("ビル検索戻りパラメータ:" + bilDataCp.toString());
            }

            // データBOを作成
            SupportInfoSearchBO srchBo = new SupportInfoSearchBO();
            srchBo.setSitenCd(bilDataCp.getSitenCd());
            srchBo.setEigyoCd(bilDataCp.getEigyoCd());
            srchBo.setScCd(bilDataCp.getScCd());
            srchBo.setBillId(bilDataCp.getBillId());

            String srchType = getNewSrchType(srchBo, false);
            // 画面設定情報が変わったかどうかを判断する
            if (srchType.equals("00000000")) {
                setSrchButtonStatus();
                return;
            }

            // リクエストＢＯを作成
            reqBO = getRequestBO();

            // 検索タイプをセットします。
            reqBO.setSearchBO(srchBo);
            reqBO.setSrchType(srchType);
            // 初期処理フラグをセットします
            reqBO.setInitFlg(false);
            // CWK2-0106SP 修正開始
//            // 端末情報インスタンスを取得します。
//            ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
            // CWK2-0106SP 修正終了
            // 東西ＯＰＣ識別ＣＤをセット
            setOpcSbtCd();
            reqBO.setOpcSbtCd(opcSbtCd);

            // 激甚状態をセットします。
            reqBO.setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());

            // 初期表示処理を非同期で行うスレッド
            SComEventThread thrd = new SComEventThread(this, reqBO);
            thrd.start();
        }
    }

    /**
     * <p>[概 要] 業拡設備検索から遷移パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelivCp 結果
     */
    public void exbizEquipSrchCallBack(ExbizEquipSrchDelivCP newDelivCp) {
        exbizEquipSrchCp = newDelivCp;

        // 戻り値が取得できた場合、戻り値を設定します。
        if (exbizEquipSrchCp != null) {
            if (MHH.isDebug()) {
                MHH.debug("業拡設備検索戻りパラメータ:" + exbizEquipSrchCp.toString());
            }

            // データBOを作成
            SupportInfoSearchBO srchBo = new SupportInfoSearchBO();
            srchBo.setSitenCd(exbizEquipSrchCp.getSitenCd());
            srchBo.setEigyoCd(exbizEquipSrchCp.getEigyoCd());
            srchBo.setScCd(exbizEquipSrchCp.getScCd());

            // 検索フラグを取得する
            String srchType = getNewSrchType(srchBo, true);
            // ビル～設備までの名称をセットします。
            // ビル名称のセット
            setDisableCombobox(billComboBox, exbizEquipSrchCp.getBillNm(),
                    exbizEquipSrchCp.getBillId());

            // フロア名称のセット
            setDisableCombobox(floorComboBox, exbizEquipSrchCp.getBasyo(), null);

            // 設備名称のセット
            setDisableCombobox(setubiComboBox, exbizEquipSrchCp.getSotiNm(),
                    exbizEquipSrchCp.getHontaiSotiId());

            // 画面設定情報が変わったかどうかを判断する
            if (srchType.equals("00000000")) {
                setSrchButtonStatus();
                return;
            }

            // リクエストＢＯを作成
            reqBO = getRequestBO();
            reqBO.setSearchBO(srchBo);

            // 検索タイプをセットします。
            reqBO.setSrchType(srchType);
            // 初期処理フラグをセットします
            reqBO.setInitFlg(false);
            // 東西ＯＰＣ識別ＣＤをセット
            setOpcSbtCd();
            reqBO.setOpcSbtCd(opcSbtCd);

            // 激甚状態をセットします。
            reqBO.setGekijinFlg(SComMonitoringAreaParamSetter.getGekijinFlg());

            // 初期表示処理を非同期で行うスレッド
            SComEventThread thrd = new SComEventThread(this, reqBO);
            thrd.start();
        }
    }

    /**
     * <p>[概 要] 検索条件ＢＯと画面設定情報比較し、変更したかどうかを判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param srchBo 検索条件BO
     * @param isExbizEquip 業拡対象外かどうか
     * @return 検索タイプ
     */
    private String getNewSrchType(SupportInfoSearchBO srchBo, boolean isExbizEquip) {
        // 検索フラグ
        String[] srchFlg = {"", "", "", "", "", "", "", ""};
        for (int i = 0; i < srchFlg.length; i++) {
            srchFlg[i] = SupportInfoReqBO.SEARCH_TYPE_OFF;
        }
        int startClear = NullValueConstants.INT_NULL;
        String srchType = "";
        String billId = billComboBox.getSelectedCode();

        if (srchBo.getSitenCd() != getSitenSelCode()) {
            // エリアの選択状態を調整します。
            setSitenSelCode(intToString(srchBo.getSitenCd()));

            // 県域が検索必要の場合
            if (srchBo.getSitenCd() != NullValueConstants.INT_NULL) {
                srchFlg[1] = SupportInfoReqBO.SEARCH_TYPE_ON;
            }
            if (srchBo.getEigyoCd() != NullValueConstants.INT_NULL) {
                srchFlg[2] = SupportInfoReqBO.SEARCH_TYPE_ON;
            }
            if (srchBo.getScCd() != NullValueConstants.INT_NULL  && !isExbizEquip) {
                srchFlg[3] = SupportInfoReqBO.SEARCH_TYPE_ON;
            }
            if (srchBo.getBillId() != null && srchBo.getBillId().trim().length() > 0
                    && !isExbizEquip) {
                srchFlg[4] = SupportInfoReqBO.SEARCH_TYPE_ON;
            }
            startClear = 1;
        } else {
            // 県域が変更された場合
            if (srchBo.getEigyoCd() != getComboSelCode(kenikiComboBox)) {
                // 県域の選択状態を変更します。
                chgComboSelectedIndex(kenikiComboBox, intToString(srchBo.getEigyoCd()));
                // サービスセンタが検索必要の場合
                if (srchBo.getEigyoCd() != NullValueConstants.INT_NULL) {
                    srchFlg[2] = SupportInfoReqBO.SEARCH_TYPE_ON;
                }
                if (srchBo.getScCd() != NullValueConstants.INT_NULL  && !isExbizEquip) {
                    srchFlg[3] = SupportInfoReqBO.SEARCH_TYPE_ON;
                }
                if (srchBo.getBillId() != null && srchBo.getBillId().trim().length() > 0
                        && !isExbizEquip) {
                    srchFlg[4] = SupportInfoReqBO.SEARCH_TYPE_ON;
                }
                startClear = 2;
            } else {
                // サービスセンタが変更された場合
                if (srchBo.getScCd() != getComboSelCode(scComboBox)) {
                    // サービスセンタの選択状態を変更します。
                    chgComboSelectedIndex(scComboBox, intToString(srchBo.getScCd()));

                    // ビルが検索必要の場合
                    if (srchBo.getScCd() != NullValueConstants.INT_NULL && !isExbizEquip) {
                        srchFlg[3] = SupportInfoReqBO.SEARCH_TYPE_ON;
                    }
                    if (srchBo.getBillId() != null && srchBo.getBillId().trim().length() > 0
                            && !isExbizEquip) {
                        srchFlg[4] = SupportInfoReqBO.SEARCH_TYPE_ON;
                    }
                    startClear = 3;
                } else {
                    // ビルが変更された場合
                    if (!isStrEquals(srchBo.getBillId(), billId) && !isExbizEquip) {
                        // ビルの選択状態を変更します。
                        chgComboSelectedIndex(billComboBox, srchBo.getBillId());

                        // フロアが検索必要の場合
                        if (srchBo.getBillId() != null && srchBo.getBillId().trim().length() > 0) {
                            srchFlg[4] = SupportInfoReqBO.SEARCH_TYPE_ON;
                            startClear = 4;
                        }
                        if (!billComboBox.isEnabled()) {
                            srchFlg[3] = SupportInfoReqBO.SEARCH_TYPE_ON;
                            startClear = 3;
                        }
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
     * <p>[概 要] コンボボックスの選択値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param combBox エラーの種類
     * @return 選択されたコード値
     */
    private int getComboSelCode(BaseComboBox combBox) {
        int selectedIdx = combBox.getSelectedIndex();
        int wkSelCd = NullValueConstants.INT_NULL;
        String code = combBox.getSelectedCode();
        if (selectedIdx > 0 && code != null && code.trim().length() > 0) {
            wkSelCd = Integer.parseInt(code.trim());
        }
        return wkSelCd;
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
     * <p>[概 要] エリアコンボボックスの選択値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selSitenCd 支店コード
     */
    private void setSitenSelCode(String selSitenCd) {
        invalFlg = false;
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
        invalFlg = true;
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
        // CWK2-0106SP 削除開始
//        boolean isEquals = false;
        // CWK2-0106SP 削除終了
        str1 = str1 == null ? "" : str1;
        str2 = str2 == null ? "" : str2;
        return str2.equals(str1);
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
        invalFlg = false;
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
        invalFlg = true;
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
        invalFlg = false;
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
        invalFlg = true;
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
        invalFlg = false;
        // 一旦すべて削除
        comboBox.setEnabled(false);
        comboBox.removeAllItems();

        // 空の要素を追加
        BaseComboBoxItem item = new BaseComboBoxItem("");
        comboBox.addBaseComboBoxItem(item);
        comboBox.setSelectedIndex(0);
        // 名称、コードをセットします。
        if (view != null && view.trim().length() > 0) {
            String tmp = (code == null) ? "" : code;
            item = new BaseComboBoxItem(view.trim(), tmp.trim());
            comboBox.addBaseComboBoxItem(item);
            comboBox.setSelectedIndex(1);
        }
        invalFlg = true;
    }

    /**
     * <p>[概 要] 実行ボタンの活性化状態の制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setSrchButtonStatus() {
        boolean isExist = false;
        // チェックボックスリストを作成します。
        BaseCheckBox[] chk = new BaseCheckBox[] {baseCheckBox1,
            baseCheckBox2, baseCheckBox3, baseCheckBox4, baseCheckBox5, baseCheckBox6,
            baseCheckBox7, baseCheckBox8, baseCheckBox9, baseCheckBox10, baseCheckBox11,
            baseCheckBox12, baseCheckBox13, baseCheckBox14, baseCheckBox15, baseCheckBox16,
            baseCheckBox17, baseCheckBox18, baseCheckBox19
        };

        // コンボボックスリストを作成します。
        BaseComboBox[] cbx = new BaseComboBox[] {baseComboBox1,
            baseComboBox2, areaComboBox, kenikiComboBox, scComboBox, billComboBox,
            floorComboBox, setubiComboBox, sisnkaiComboBox, sisnjgshComboBox, baseComboBox11,
            baseComboBox12, baseComboBox13, baseComboBox14, baseComboBox15, baseComboBox16,
            baseComboBox17, baseComboBox18, baseComboBox19, baseComboBox20
            // v2_2-32追加行
            , baseComboBox21
        };
        for (int i = 0; i < cbx.length; i++) {
            if (cbx[i].getSelectedIndex() > 0) {
                isExist = true;
                break;
            }
        }
        // 発生日時
        if (!isExist) {
            String hsSt = baseCalendarPanel.getDate();
            String hsEd = baseCalendarPanel1.getDate();
            if (baseCheckBox20.isSelected() && (
                    (hsSt != null && hsSt.length() > 0)
                    || (hsEd != null && hsEd.length() > 0))) {
                isExist = true;
            }
        }
        // 復旧日時
        if (!isExist) {
            String fkSt = baseCalendarPanel2.getDate();
            String fkEd = baseCalendarPanel3.getDate();
            if (baseCheckBox21.isSelected() && (
                    (fkSt != null && fkSt.length() > 0)
                    || (fkEd != null && fkEd.length() > 0))) {
                isExist = true;
            }
        }

        if (!isExist) {
            for (int i = 0; i < chk.length; i++) {
                if (chk[i].isEnabled() && chk[i].isSelected()) {
                    isExist = true;
                    break;
                }
            }
        }
        if (!isExist) {
            String taiouNo = trimAll(baseTextField1.getText());
            if (taiouNo != null && taiouNo.trim().length() > 0) {
                isExist = true;
            }
        }
        baseButton9.setEnabled(isExist);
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
}

/*
 * $Log: SupportInfoSearchCondSetupCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
