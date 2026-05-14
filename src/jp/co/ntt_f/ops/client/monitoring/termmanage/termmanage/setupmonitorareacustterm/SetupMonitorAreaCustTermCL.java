package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupmonitorareacustterm;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
//CWK2-0284SI4 追加開始
import java.lang.reflect.InvocationTargetException;
//CWK2-0284SI4 追加終了
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.cp.TermManageCP;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.util.TermManageUtil;
import jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect.PublishingConnect;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorsetupsttncustterm.DispMonitorSetupSttnCustTermCL;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilDataCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCL;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.IBilSrchCallBack;

import java.util.List;

import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellBorder;
//import com.klg.jclass.table.JCCellPosition;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePopupMenu;
//IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellInfo;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
//IV-V1-2-1 変更終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
//IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
//IV-V1-2-1 変更終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
//IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermBO;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseRadioButton;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視区域設定（お客様端末）機能の端末管理画面クラスです。</p>
 * <p>[詳 細] 常駐パスの同期処理を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/03/29 CWK2-0045SI4 対応。
 *            2006/04/27 CWK2-0136FC 対応。
 *            2006/05/17 CWK2-0284SI4 対応。
 *            2006/08/23 CWK2-0127MA 対応。
 *            2012/03/29 II-V1-4 変更。
 *            2012/08/31 CWII-1562 SIバグ修正。
 *            2026/03/23 IV-V1-2-1 削除。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $  </p>
 * @author 木下 章子
 * @author 2006/03/29 瀧宮 善正 CWK2-0045SI4 バグ修正
 * @author 2006/04/27 上間 祐芳 CWK2-0136FC 初期情報取得失敗時画面を強制クローズ
 * @author 2006/05/17 瀧宮 善正 CWK2-0284SI4 ダブルバッファ対応
 * @author 2006/08/23 西村 正英 CWK2-0127MA 二重押下防止対応
 * @author 2012/03/29 尹 喜眞 II-V1-4 変更
 * @author 2012/08/31 林 範そく CWII-1562 SIバグ修正
 * @author 2026/03/23 彭 淮靖 IV-V1-2-1 削除
 */
public final class SetupMonitorAreaCustTermCL extends AbstractMonitoringFrame
                                                implements IBilSrchCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorAreaCustTermCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDです。
     */
    public static final String FUNCTION_ID = "B021600";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "AB0016";

    /**
     * 画面名称です。
     */
    // CWK2-0127MA 修正開始
//    public static final String FUNCTION_NAME = "監視区域設定(お客様端末)";
    public static final String FUNCTION_NAME = "監視区域設定（お客様端末）";
    // CWK2-0127MA 修正終了

    /**
     * エリア設定テーブルカラムヘッダです。
     */
    private static final String[] AREA_TABLE_COLUMN_HEDAER = {"エリア", "県域", "サービスセンタ", "ビル", "", "", "", ""};

    /**
     * エリア設定テーブルカラムヘッダグループの列数です。
     */
    private static final int AREA_TABLE_COLUMN_SIZE = AREA_TABLE_COLUMN_HEDAER.length;

    /**
     * ビル設定テーブルカラムヘッダです。
     */
    private static final String[] BIL_TABLE_COLUMN_HEDAER = {"選択", "資産管理会社", "業拡", ""};

    /**
     * ビル設定テーブルカラムヘッダグループの列数です。
     */
    private static final int BIL_TABLE_COLUMN_SIZE = BIL_TABLE_COLUMN_HEDAER.length;

    /**
     * 設備設定テーブルカラムヘッダです。
     */
    private static final String[] EQUIP_TABLE_COLUMN_HEDAER = {"選択", "資産管理会社", "業拡", ""};

    /**
     * 設備設定テーブルカラムヘッダグループの列数です。
     */
    public static final int EQUIP_TABLE_COLUMN_SIZE = EQUIP_TABLE_COLUMN_HEDAER.length;

    /**
     * エリアコンボボックスを示す定数です。
     */
    public static final int AREA = 0;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupMonitorAreaCustTermCL.class);

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * エリア設定パネルです。
     */
    private BasePanel areaSetupPanel = null;

    /**
     * ビル設定パネルです。
     */
    private BasePanel bilSetupPanel = null;

    /**
     * 設備設定パネルです。
     */
    private BasePanel equipSetupPanel = null;

    /**
     * 警報種別設定パネルです。
     */
    private BasePanel alarmKindSetupPanel = null;

    /**
     * 端子種別設定パネルです。
     */
    private BasePanel terminalKindSetupPanel = null;

    /**
     * 端末名ラベルです。
     */
    private BaseLabel termNameLabel = null;

    /**
     * 端末名テキストフィールドです。
     */
    private BaseTextField termNameTextField = null;

    /**
     * エリア設定タイトルボーダーです。
     */
    private BaseTitledBorder areaSetupTitleBorder = null;

    /**
     * ビル設定タイトルボーダーです。
     */
    private BaseTitledBorder bilSetupTitleBorder = null;

    /**
     * 設備設定タイトルボーダーです。
     */
    private BaseTitledBorder equipSetupTitleBorder = null;

    /**
     * 警報種別設定タイトルボーダーです。
     */
    private BaseTitledBorder alarmKindSetupTitleBorder = null;

    /**
     * 端子種別設定タイトルボーダーです。
     */
    private BaseTitledBorder terminalKindSetupTitleBorder = null;

    /**
     * エリアコンボボックスです。
     */
    private BaseComboBox areaComboBox = null;

    /**
     * エリアラベルです。
     */
    private BaseLabel areaLabel = null;

    /**
     * 県域ラベルです。
     */
    private BaseLabel prefectureLabel = null;

    /**
     * サービスセンターラベルです。
     */
    private BaseLabel scLabel = null;

    /**
     * ビルラベルです。
     */
    private BaseLabel bilLabel = null;

    //CWK2-0284SI4 削除開始
//    /**
//     * 警報種別設定グループです。
//     */
//    private ButtonGroup alarmKindGroup = null;
    //CWK2-0284SI4 削除終了

    /**
     * 追加ボタンです。
     */
    private BaseButton addButton = null;

    /**
     * ビル検索ボタンです。
     */
    private BaseButton bilSeachButton = null;

    /**
     * 県域コンボボックスです。
     */
    private BaseComboBox prefectureComboBox = null;

    /**
     * サービスセンターコンボボックスです。
     */
    private BaseComboBox scComboBox = null;

    /**
     * ビルコンボボックスです。
     */
    private BaseComboBox bilComboBox = null;

    /**
     * 登録ボタンです。
     */
    private BaseButton entryButton = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * エリア設定テーブルです。
     */
    private BaseTable areaSetupTable = null;

    /**
     * ビル設定テーブルです。
     */
    private BaseTable bilSetupTable = null;

    /**
     * 設備設定テーブルです。
     */
    private BaseTable equipSetupTable = null;

    /**
     * エリア設定バッファテーブルです。
     */
    private BaseTable bufferAreaTable = null;

    /**
     * ビル設定バッファテーブルです。
     */
    private BaseTable bufferBilTable = null;

    /**
     * 設備設定バッファテーブルです。
     */
    private BaseTable bufferEquipTable = null;

    /**
     * SMJチェックボックスです。
     */
    private BaseCheckBox smjCheckBox = null;

    /**
     * MJチェックボックスです。
     */
    private BaseCheckBox mjCheckBox = null;

    /**
     * MNチェックボックスです。
     */
    private BaseCheckBox mnCheckBox = null;

    /**
     * STチェックボックスです。
     */
    private BaseCheckBox stCheckBox = null;

    /**
     * USチェックボックスです。
     */
    private BaseCheckBox usCheckBox = null;

    /**
     * DIチェックボックスです。
     */
    private BaseCheckBox diCheckBox = null;

    /**
     * 停電チェックボックスです。
     */
    private BaseCheckBox powerfailCheckBox = null;

    /**
     * 通信異常チェックボックスです。
     */
    private BaseCheckBox commTrblCheckBox = null;

    /**
     * RE試験中チェックボックスです。
     */
    private BaseCheckBox reTestCheckBox = null;

    /**
     * 蓄電池放電チェックボックスです。
     */
    private BaseCheckBox storageDischargeCheckBox = null;

    /**
     * 蓄電池充電チェックボックスです。
     */
    private BaseCheckBox storageChargeCheckBox = null;

    /**
     * エンジン故障チェックボックスです。
     */
    private BaseCheckBox engTrblCheckBox = null;

    /**
     * エンジン運転チェックボックスです。
     */
    private BaseCheckBox engOpeCheckBox = null;

    /**
     * 劣化判定中チェックボックスです。
     */
    private BaseCheckBox lostJudgeCheckBox = null;

    /**
     * DTチェックボックスです。
     */
    private BaseCheckBox dtCheckBox = null;

    /**
     * ポップアップメニューです。
     */
    private BasePopupMenu popupMenu = null;

    /**
     * ベースメニューアイテム1(削除)です。
     */
    private BaseMenuItem removeMenuItm = null;

    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private SetupMonitorAreaCustTermBO reqMessage = null;

    /**
     * 自画面の親フレームです。
     */
    private AbstractMonitoringFrame parentFrame = null;

    // CWK2-0127MA 追加開始
    /**
     * ビル検索画面のインスタンスです。
     */
    private BilSrchCL blSrchCL;
    // CWK2-0127MA 追加終了

    /**
     * 画面間パラメータ取得です。
     */
    private TermManageCP param = null;

    /**
     * ビルラジオボタングループです。
     */
    private ButtonGroup bilGroup = null;

    /**
     * 設備ラジオボタングループです。
     */
    private ButtonGroup equipGroup = null;

    /**
     * 全ビルラジオボタンです。
     */
    private BaseRadioButton allBillRadioButton = null;

    /**
     * ビル資産ラジオボタンです。
     */
    private BaseRadioButton billsisanRadioButton = null;

    /**
     * 業拡設備有りビルラジオボタンです。
     */
    private BaseRadioButton gyokakuRadioButton = null;

    /**
     * 監視対象外設備含むラベルです。
     */
    private BaseLabel gyokakuLabel = null;

    /**
     * 全設備ラジオボタンです。
     */
    private BaseRadioButton allequipRadioButton = null;

    /**
     * 設備資産ラジオボタンです。
     */
    private BaseRadioButton setubisisanRadioButton = null;

    /**
     * エリアテーブルの詳細行です。
     */
    private List areaColList = null;

    /**
     * ビルテーブルの詳細行です。
     */
    private List bilColList = null;

    /**
     * 設備テーブルの詳細行です。
     */
    private List equipColList = null;

    /**
     * 警報種別設定の詳細行です。
     */
    private List ararmSbtList = null;

    /**
     * 端子種別設定の詳細行です。
     */
    private List tikiSbtList = null;

    /**
     * お客様用監視区域設定登録用リストです。
     */
    private List entryCustList = null;

    /**
     * ダイアログボックスです。
     */
    private BaseDialog dialog = null;

    /**
     * ダイアログのOK押下時の処理種別です。
     */
    protected String dialogProcessKind = null;

    /**
     * ビルテーブル、設備テーブル選択がチェックされているかどうかをチェックするフラグです。
     */
    private boolean selectedCheckBoxdFlag = true;

    /**
     * 運用状態フラグ
     */
    private boolean operationFlg;

    //CWK2-0045SI4 修正開始
    /**
     * ビル検索画面生成有無フラグ
     */
    private boolean isExistsFlg = false;
    //CWK2-0045SI4 修正終了

    //CWK2-0136FC 修正開始
    /**
     * 初回表示時判定フラグ（executeInfoDispが最初によばれる時にfalseにする）
     */
    private boolean nowFirstOpen = true;

    /**
     * ウィンドウクローズ判定フラグ
     */
    private boolean isWindowClose = false;
    //CWK2-0136FC 修正終了

    /**
     * コンストラクタです。
     */
    public SetupMonitorAreaCustTermCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 初期化処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // IV-V1-2-1 削除開始
        // //機能IDを設定する
        // this.setFunctionId(FUNCTION_ID);
        // this.setTitle("監視区域設定(お客様端末)");
        // this.setContentPane(getMainPanel());
        // this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 964, 549));
        // //フォーカスを設定する。
        // this.setFocusTraversalPolicy(addFocus());
        // //ポップアップメニューを設定する。
        // this.getPopupMenu();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] フォーカストラヴァーサルポリシーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フォーカストラヴァーサルポリシー
     */
    private BaseFocusTraversalPolicy addFocus() {
        // IV-V1-2-1 削除開始
        // // フォーカストラヴァーサルポリシーを生成
        // BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // // 「端末名テキストフィールド」をフォーカスオーダー次に設定
        // order.addOrderComponent(termNameTextField);
        // // 「エリアコンボボックス」をフォーカスオーダー次に設定
        // order.addOrderComponent(areaComboBox);
        // // 「県域コンボボックス」をフォーカスオーダー次に設定
        // order.addOrderComponent(prefectureComboBox);
        // // 「サービスセンタコンボボックス」をフォーカスオーダー次に設定
        // order.addOrderComponent(scComboBox);
        // // 「ビルコンボボックス」をフォーカスオーダー次に設定
        // order.addOrderComponent(bilComboBox);
        // // 「追加ボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(addButton);
        // // 「ビル検索ボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(bilSeachButton);
        // // 「全ビルラジオボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(allBillRadioButton);
        // // 「ビル資産ラジオボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(billsisanRadioButton);
        // // 「業拡設備ありビルラジオボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(gyokakuRadioButton);
        // // 「全設備ラジオボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(allequipRadioButton);
        // // 「設備資産ラジオボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(setubisisanRadioButton);
        // // 「SMJチェックボックス」をフォーカスオーダー次に設定
        // order.addOrderComponent(smjCheckBox);
        // // 「MJチェックボックス」をフォーカスオーダー次に設定
        // order.addOrderComponent(mjCheckBox);
        // // 「MNチェックボックス」をフォーカスオーダー次に設定
        // order.addOrderComponent(mnCheckBox);
        // // 「STチェックボックス」をフォーカスオーダー次に設定
        // order.addOrderComponent(stCheckBox);
        // // 「USチェックボックス」をフォーカスオーダー次に設定
        // order.addOrderComponent(usCheckBox);
        // // 「DIチェックボックス」をフォーカスオーダー次に設定
        // order.addOrderComponent(diCheckBox);
        // // 「DTチェックボックス」をフォーカスオーダー次に設定
        // order.addOrderComponent(dtCheckBox);
        // // 「停電チェックボックス」をフォーカスオーダー次に設定
        // order.addOrderComponent(powerfailCheckBox);
        // // 「通信異常チェックボックス」をフォーカスオーダー次に設定
        // order.addOrderComponent(commTrblCheckBox);
        // // 「RE試験中チェックボックス」をフォーカスオーダー次に設定
        // order.addOrderComponent(reTestCheckBox);
        // // 「蓄電池放電チェックボックス」をフォーカスオーダー次に設定
        // order.addOrderComponent(storageDischargeCheckBox);
        // // 「蓄電池充電チェックボックス」をフォーカスオーダー次に設定
        // order.addOrderComponent(storageChargeCheckBox);
        // // 「エンジン故障チェックボックス」をフォーカスオーダー次に設定
        // order.addOrderComponent(engTrblCheckBox);
        // // 「エンジン運転チェックボックス」をフォーカスオーダー次に設定
        // order.addOrderComponent(engOpeCheckBox);
        // // 「劣化判定中チェックボックス」をフォーカスオーダー次に設定
        // order.addOrderComponent(lostJudgeCheckBox);
        // // 「閉じるボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(closeButton);
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return order;
        return null;
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   パネル
     */
    private BasePanel getMainPanel() {
        // IV-V1-2-1 削除開始
        // if (mainPanel == null) {
        //     mainPanel = new BasePanel();
        //     mainPanel.setLayout(null);
        //     mainPanel.add(getTermNameLabel(), null);
        //     mainPanel.add(getTermNameTextField(), null);
        //     mainPanel.add(getAreaSetupPanel(), null);          // エリア設定パネルを設定します
        //     mainPanel.add(getEquipSetupPanel(), null);         // ビル設定パネルを設定します
        //     mainPanel.add(getAlarmKindSetupPanel(), null);     // 警報種別設定パネルを設定します
        //     mainPanel.add(getTerminalKindSetupPanel(), null);  // 端子種別設定パネルを設定します
        //     mainPanel.add(getEntryButton(), null);
        //     mainPanel.add(getCloseButton(), null);
        //     mainPanel.add(getBilSetupPanel(), null);
        //
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return mainPanel;
        return null;
    }

    /**
     * <p>[概 要] エリア設定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return    エリア設定パネル
     */
    private BasePanel getAreaSetupPanel() {
        // IV-V1-2-1 削除開始
        // if (areaSetupPanel == null) {
        //     areaSetupPanel = new BasePanel();
        //     areaSetupPanel.setLayout(null);
        //     areaSetupPanel.setLocation(10, 34);
        //     areaSetupPanel.setSize(940, 197);
        //     // タイトルボーダー設定
        //     areaSetupPanel.setBorder(getAreaSetupTitleBorder());
        //     areaSetupPanel.add(getAreaComboBox(), null);
        //     areaSetupPanel.add(getAreaLabel(), null);
        //     areaSetupPanel.add(getPrefectureLabel(), null);
        //     areaSetupPanel.add(getScLabel(), null);
        //     areaSetupPanel.add(getBilLabel(), null);
        //     areaSetupPanel.add(getAddButton(), null);
        //     areaSetupPanel.add(getBilSeachButton(), null);
        //     areaSetupPanel.add(getPrefectureComboBox(), null);
        //     areaSetupPanel.add(getScComboBox(), null);
        //     areaSetupPanel.add(getBilComboBox(), null);
        //     areaSetupPanel.add(getAreaSetupTable(), null);
        //     areaSetupPanel.add(getBufferAreaTable(), null);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return areaSetupPanel;
        return null;
    }

    /**
     * <p>[概 要] ビル設定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return    ビル設定パネル
     */
    private BasePanel getBilSetupPanel() {
        // IV-V1-2-1 削除開始
        // if (bilSetupPanel == null) {
        //     bilSetupPanel = new BasePanel();
        //     bilSetupPanel.setLayout(null);
        //     bilSetupPanel.setBorder(getBilSetupTitleBorder());
        //     bilSetupPanel.setLocation(10, 232);
        //     bilSetupPanel.setSize(503, 155);
        //     bilSetupPanel.add(getBilSetupTable(), null);
        //     bilSetupPanel.add(getBufferBilTable(), null);
        //     bilGroup = new ButtonGroup();
        //     bilSetupPanel.add(getAllBillRadioButton(), null);
        //     bilSetupPanel.add(getBillsisanRadioButton(), null);
        //     bilSetupPanel.add(getGyokakuRadioButton(), null);
        //     bilSetupPanel.add(getGyokakuLabel(), null);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return bilSetupPanel;
        return null;
    }

    /**
     * <p>[概 要] 設備設定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return    設備設定パネル
     */
    private BasePanel getEquipSetupPanel() {
        // IV-V1-2-1 削除開始
        // if (equipSetupPanel == null) {
        //     equipSetupPanel = new BasePanel();
        //     equipSetupPanel.setLayout(null);
        //     equipSetupPanel.setBorder(getEquipSetupTitleBorder());
        //     equipSetupPanel.setLocation(520, 232);
        //     equipSetupPanel.setSize(430, 155);
        //     equipSetupPanel.add(getEquipSetupTable(), null);
        //     equipSetupPanel.add(getBufferEquipTable(), null);
        //     equipGroup = new ButtonGroup();
        //     equipSetupPanel.add(getAllequipRadioButton(), null);
        //     equipSetupPanel.add(getSetubisisanRadioButton(), null);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return equipSetupPanel;
        return null;
    }

    /**
     * <p>[概 要] 警報種別設定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return    警報種別設定パネル
     */
    private BasePanel getAlarmKindSetupPanel() {
        // IV-V1-2-1 削除開始
        // if (alarmKindSetupPanel == null) {
        //     alarmKindSetupPanel = new BasePanel();
        //     alarmKindSetupPanel.setLayout(null);
        //     alarmKindSetupPanel.setBorder(getAlarmKindSetupTitleBorder());
        //     alarmKindSetupPanel.setLocation(10, 387);
        //     alarmKindSetupPanel.setSize(622, 48);
        //     alarmKindSetupPanel.add(getSmjCheckBox(), null);
        //     alarmKindSetupPanel.add(getMjCheckBox(), null);
        //     alarmKindSetupPanel.add(getMnCheckBox(), null);
        //     alarmKindSetupPanel.add(getStCheckBox(), null);
        //     alarmKindSetupPanel.add(getUsCheckBox(), null);
        //     alarmKindSetupPanel.add(getDiCheckBox(), null);
        //     alarmKindSetupPanel.add(getPowerfailCheckBox(), null);
        //     alarmKindSetupPanel.add(getCommtrblCheckBox(), null);
        //     alarmKindSetupPanel.add(getReTestCheckBox(), null);
        //     alarmKindSetupPanel.add(getDtCheckBox(), null);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return alarmKindSetupPanel;
        return null;
    }

    /**
     * <p>[概 要] 端子種別設定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return    端子種別設定パネル
     */
    private BasePanel getTerminalKindSetupPanel() {
        // IV-V1-2-1 削除開始
        // if (terminalKindSetupPanel == null) {
        //     terminalKindSetupPanel = new BasePanel();
        //     terminalKindSetupPanel.setLayout(null);
        //     terminalKindSetupPanel.setBorder(getTerminalKindSetupTitleBorder());
        //     terminalKindSetupPanel.setLocation(10, 435);
        //     terminalKindSetupPanel.setSize(494, 49);
        //     terminalKindSetupPanel.add(getStorageElectricDischargeCheckBox(), null);
        //     terminalKindSetupPanel.add(getStorageChargeCheckBox(), null);
        //     terminalKindSetupPanel.add(getEngTrblCheckBox(), null);
        //     terminalKindSetupPanel.add(getEngOpeCheckBox(), null);
        //     terminalKindSetupPanel.add(getLostJudgeCheckBox(), null);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return terminalKindSetupPanel;
        return null;
    }

    /**
     * <p>[概 要] エリア設定タイトルボーダーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return    エリア設定タイトルボーダー
     */
    private BaseTitledBorder getAreaSetupTitleBorder() {
        // IV-V1-2-1 削除開始
        // if (areaSetupTitleBorder == null) {
        //     areaSetupTitleBorder = new BaseTitledBorder("エリア～ビル設定");
        //     areaSetupTitleBorder.setTitleFont(FontFactory.getDefaultBoldFont());
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return areaSetupTitleBorder;
        return null;
    }

    /**
     * <p>[概 要] ビル設定タイトルボーダーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return    ビル設定タイトルボーダー
     */
    private BaseTitledBorder getBilSetupTitleBorder() {
        // IV-V1-2-1 削除開始
        // if (bilSetupTitleBorder == null) {
        //     bilSetupTitleBorder = new BaseTitledBorder("ビル(資産管理会社指定)設定");
        //     bilSetupTitleBorder.setTitleFont(FontFactory.getDefaultBoldFont());
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return bilSetupTitleBorder;
        return null;        
    }

    /**
     * <p>[概 要] 設備設定タイトルボーダーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return    設備設定タイトルボーダー
     */
    private BaseTitledBorder getEquipSetupTitleBorder() {
        // IV-V1-2-1 削除開始
        // if (equipSetupTitleBorder == null) {
        //     equipSetupTitleBorder = new BaseTitledBorder("設備(資産管理会社指定)設定");
        //     equipSetupTitleBorder.setTitleFont(FontFactory.getDefaultBoldFont());
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return equipSetupTitleBorder;
        return null;
    }

    /**
     * <p>[概 要] 警報種別設定タイトルボーダーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return    警報種別設定タイトルボーダー
     */
    private BaseTitledBorder getAlarmKindSetupTitleBorder() {
        // IV-V1-2-1 削除開始
        // if (alarmKindSetupTitleBorder == null) {
        //     alarmKindSetupTitleBorder = new BaseTitledBorder("警報種別設定");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return alarmKindSetupTitleBorder;
        return null;
    }

    /**
     * <p>[概 要] 端子種別設定タイトルボーダーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return    端子種別設定タイトルボーダー
     */
    private BaseTitledBorder getTerminalKindSetupTitleBorder() {
        // IV-V1-2-1 削除開始
        // if (terminalKindSetupTitleBorder == null) {
        //     terminalKindSetupTitleBorder = new BaseTitledBorder("端子種別設定");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return terminalKindSetupTitleBorder;
        return null;
    }

    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return    エリアラベル
     */
    private BaseLabel getAreaLabel() {
        // IV-V1-2-1 削除開始
        // if (areaLabel == null) {
        //     areaLabel = new BaseLabel("エリア        :");
        //     areaLabel.setLocation(20, 20);
        //     areaLabel.setSize(95, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return areaLabel;
        return null;        
    }

    /**
     * <p>[概 要] 県域ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return    県域ラベル
     */
    private BaseLabel getPrefectureLabel() {
        // IV-V1-2-1 削除開始
        // if (prefectureLabel == null) {
        //     prefectureLabel = new BaseLabel("県域          :");
        //     prefectureLabel.setLocation(20, 55);
        //     prefectureLabel.setSize(95, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return prefectureLabel;
        return null;
    }

    /**
     * <p>[概 要] サービスセンターラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return    サービスセンターラベル
     */
    private BaseLabel getScLabel() {
        // IV-V1-2-1 削除開始
        // if (scLabel == null) {
        //     scLabel = new BaseLabel("サービスセンタ:");
        //     scLabel.setLocation(20, 90);
        //     scLabel.setSize(95, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return scLabel;
        return null;
    }

    /**
     * <p>[概 要] ビルラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return    ビルラベル
     */
    private BaseLabel getBilLabel() {
        // IV-V1-2-1 削除開始
        // if (bilLabel == null) {
        //     bilLabel = new BaseLabel("ビル          :");
        //     bilLabel.setLocation(20, 125);
        //     bilLabel.setSize(95, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return bilLabel;
        return null;
    }

    /**
     * <p>[概 要] 全ビルラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   全ビルラジオボタン
     */
    private BaseRadioButton getAllBillRadioButton() {
        // IV-V1-2-1 削除開始
        // if (allBillRadioButton == null) {
        //     allBillRadioButton = new BaseRadioButton("全ビル");
        //     allBillRadioButton.setBounds(10, 15, 74, 21);
        //     allBillRadioButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             if (allBillRadioButton.isSelected()) {
        //                 //ビルテーブルを非活性にする
        //                 //CWK2-0284SI4 修正開始
//      //                   bilSetupTable.setEnabled(false);
        //                 getVisibleBilTable().setEnabled(false);
//      //                   setCheckBoxEnabled(SetteiCdConstants.BUILDING, false);
        //                 setCheckBoxEnabled(SetteiCdConstants.BUILDING, false, true);
        //                 //CWK2-0284SI4 修正修了
        //             }
        //         }
        //     });
        //     bilGroup.add(allBillRadioButton);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return allBillRadioButton;
        return null;
    }

    /**
     * <p>[概 要] ビル資産ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビル資産ラジオボタン
     */
    private BaseRadioButton getBillsisanRadioButton() {
        // IV-V1-2-1 削除開始
        // if (billsisanRadioButton == null) {
        //     billsisanRadioButton = new BaseRadioButton("ビル資産");
        //     billsisanRadioButton.setBounds(10, 35, 97, 21);
        //     billsisanRadioButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             if (billsisanRadioButton.isSelected()) {
        //                 //CWK2-0284SI4 修正開始
//      //                   //ビルテーブルを非活性にする
//      //                   bilSetupTable.setEnabled(false);
        //                 //ビルテーブルを活性にする
        //                 getVisibleBilTable().setEnabled(true);
//      //                   setCheckBoxEnabled(SetteiCdConstants.BUILDING, true);
        //                 setCheckBoxEnabled(SetteiCdConstants.BUILDING, true, true);
        //                 //CWK2-0284SI4 修正修了
        //             }
        //         }
        //     });
        //     bilGroup.add(billsisanRadioButton);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return billsisanRadioButton;
        return null;
    }

    /**
     * <p>[概 要] 業拡設備有りビルラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   業拡設備有りビルラジオボタン
     */
    private BaseRadioButton getGyokakuRadioButton() {
        // IV-V1-2-1 削除開始
        // if (gyokakuRadioButton == null) {
        //     gyokakuRadioButton = new BaseRadioButton("業拡設備有りビル");
        //     gyokakuRadioButton.setBounds(10, 55, 127, 21);
        //     gyokakuRadioButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             if (gyokakuRadioButton.isSelected()) {
        //                 //ビルテーブルを非活性にする
        //                 //CWK2-0284SI4 修正開始
//      //                   bilSetupTable.setEnabled(false);
        //                 getVisibleBilTable().setEnabled(false);
//      //                   setCheckBoxEnabled(SetteiCdConstants.BUILDING, false);
        //                 setCheckBoxEnabled(SetteiCdConstants.BUILDING, false, true);
        //                 //CWK2-0284SI4 修正修了
        //             }
        //         }
        //     });
        //
        //     bilGroup.add(gyokakuRadioButton);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return gyokakuRadioButton;
        return null;
    }

    /**
     * <p>[概 要] 全設備ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   全設備ラジオボタン
     */
    private BaseRadioButton getAllequipRadioButton() {
        // IV-V1-2-1 削除開始
        // if (allequipRadioButton == null) {
        //     allequipRadioButton = new BaseRadioButton("全設備");
        //     allequipRadioButton.setBounds(10, 15, 76, 21);
        //     allequipRadioButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             if (allequipRadioButton.isSelected()) {
        //                 //設備テーブルを非活性にする
        //                 //CWK2-0284SI4 修正開始
//      //                   bilSetupTable.setEnabled(false);
        //                 getVisibleEquipTable().setEnabled(false);
//      //                   setCheckBoxEnabled(SetteiCdConstants.EQUIPMENT, false);
        //                 setCheckBoxEnabled(SetteiCdConstants.EQUIPMENT, false, true);
//      //               } else {
//      //                   //設備テーブルを活性にする
//      //                   bilSetupTable.setEnabled(true);
//      //                   setCheckBoxEnabled(SetteiCdConstants.EQUIPMENT, true);
        //                 //CWK2-0284SI4 修正修了
        //             }
        //         }
        //     });
        //     equipGroup.add(allequipRadioButton);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return allequipRadioButton;
        return null;
    }

    /**
     * <p>[概 要] 設備資産ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   設備資産ラジオボタン
     */
    private BaseRadioButton getSetubisisanRadioButton() {
        // IV-V1-2-1 削除開始
        // if (setubisisanRadioButton == null) {
        //     setubisisanRadioButton = new BaseRadioButton("設備資産");
        //     setubisisanRadioButton.setBounds(10, 35, 76, 21);
        //     setubisisanRadioButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             if (setubisisanRadioButton.isSelected()) {
        //                 //CWK2-0284SI4 修正開始
//      //                   //設備テーブルを非活性にする
//      //                   bilSetupTable.setEnabled(false);
        //                 //設備設定を活性にする
        //                 getVisibleEquipTable().setEnabled(true);
//      //                   setCheckBoxEnabled(SetteiCdConstants.EQUIPMENT, true);
        //                 setCheckBoxEnabled(SetteiCdConstants.EQUIPMENT, true, true);
        //                 //CWK2-0284SI4 修正修了
        //             }
        //         }
        //     });
        //     equipGroup.add(setubisisanRadioButton);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return setubisisanRadioButton;
        return null;
    }

    /**
     * <p>[概 要] 監視対象外設備含むラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視対象外設備含むラベル
     */
    private BaseLabel getGyokakuLabel() {
        // IV-V1-2-1 削除開始
        // if (gyokakuLabel == null) {
        //     gyokakuLabel = new BaseLabel();
        //     gyokakuLabel.setBounds(35, 75, 125, 17);
        //     gyokakuLabel.setText("(監視対象外設備含む)");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return gyokakuLabel;
        return null;
    }

    /**
     * <p>[概 要] 端末名ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末名ラベル
     */
    private BaseLabel getTermNameLabel() {
        // IV-V1-2-1 削除開始
        // if (termNameLabel == null) {
        //     termNameLabel = new BaseLabel("端末名：");
        //     termNameLabel.setLocation(10, 5);
        //     termNameLabel.setSize(54, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return termNameLabel;
        return null;
    }

    /**
     * <p>[概 要] 端末名テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末名テキストフィールド
     */
    private BaseTextField getTermNameTextField() {
        // IV-V1-2-1 削除開始
        // if (termNameTextField == null) {
        //     termNameTextField = new BaseTextField();
        //     termNameTextField.setEditable(false);
        //     termNameTextField.setLimitLen(30, false);
        //     termNameTextField.setLocation(60, 5);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return termNameTextField;
        return null;
    }

    /**
     * <p>[概 要] SMJチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   SMJチェックボックス
     */
    private BaseCheckBox getSmjCheckBox() {
        // IV-V1-2-1 削除開始
        // if (smjCheckBox == null) {
        //     smjCheckBox = new BaseCheckBox("ＳＭＪ");
        //     smjCheckBox.setLocation(10, 18);
        //     smjCheckBox.setSize(66, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return smjCheckBox;
        return null;
    }

    /**
     * <p>[概 要] MJチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   MJチェックボックス
     */
    private BaseCheckBox getMjCheckBox() {
        // IV-V1-2-1 削除開始
        // if (mjCheckBox == null) {
        //     mjCheckBox = new BaseCheckBox("ＭＪ");
        //     mjCheckBox.setLocation(75, 18);
        //     mjCheckBox.setSize(50, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return mjCheckBox;
        return null;
    }

    /**
     * <p>[概 要] MNチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   MNチェックボックス
     */
    private BaseCheckBox getMnCheckBox() {
        // IV-V1-2-1 削除開始
        // if (mnCheckBox == null) {
        //     mnCheckBox = new BaseCheckBox("ＭＮ");
        //     mnCheckBox.setLocation(130, 18);
        //     mnCheckBox.setSize(50, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return mnCheckBox;
        return null;
    }

    /**
     * <p>[概 要] STチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   STチェックボックス
     */
    private BaseCheckBox getStCheckBox() {
        // IV-V1-2-1 削除開始
        // if (stCheckBox == null) {
        //     stCheckBox = new BaseCheckBox("ＳＴ");
        //     stCheckBox.setLocation(185, 18);
        //     stCheckBox.setSize(50, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return stCheckBox;
        return null;
    }

    /**
     * <p>[概 要] USチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   USチェックボックス
     */
    private BaseCheckBox getUsCheckBox() {
        // IV-V1-2-1 削除開始
        // if (usCheckBox == null) {
        //     usCheckBox = new BaseCheckBox("ＵＳ");
        //     usCheckBox.setLocation(240, 18);
        //     usCheckBox.setSize(50, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return usCheckBox;
        return null;
    }

    /**
     * <p>[概 要] DIチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   DIチェックボックス
     */
    private BaseCheckBox getDiCheckBox() {
        // IV-V1-2-1 削除開始
        // if (diCheckBox == null) {
        //     diCheckBox = new BaseCheckBox("ＤＩ");
        //     diCheckBox.setLocation(295, 18);
        //     diCheckBox.setSize(50, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return diCheckBox;
        return null;
    }

    /**
     * <p>[概 要] 停電チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   停電チェックボックス
     */
    private BaseCheckBox getPowerfailCheckBox() {
        // IV-V1-2-1 削除開始
        // if (powerfailCheckBox == null) {
        //     powerfailCheckBox = new BaseCheckBox("停電");
        //     powerfailCheckBox.setLocation(405, 18);
        //     powerfailCheckBox.setSize(50, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return powerfailCheckBox;
        return null;
    }

    /**
     * <p>[概 要] 通信異常チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   通信異常チェックボックス
     */
    private BaseCheckBox getCommtrblCheckBox() {
        // IV-V1-2-1 削除開始
        // if (commTrblCheckBox == null) {
        //     commTrblCheckBox = new BaseCheckBox("通信異常");
        //     commTrblCheckBox.setLocation(460, 18);
        //     commTrblCheckBox.setSize(79, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return commTrblCheckBox;
        return null;
    }

    /**
     * <p>[概 要] RE試験中チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   RE試験中チェックボックス
     */
    private BaseCheckBox getReTestCheckBox() {
        // IV-V1-2-1 削除開始
        // if (reTestCheckBox == null) {
        //     reTestCheckBox = new BaseCheckBox("RE試験中");
        //     reTestCheckBox.setLocation(540, 18);
        //     reTestCheckBox.setSize(75, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return reTestCheckBox;
        return null;
    }

    /**
     * <p>[概 要] 蓄電池放電チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   蓄電池放電チェックボックス
     */
    private BaseCheckBox getStorageElectricDischargeCheckBox() {
        // IV-V1-2-1 削除開始
        // if (storageDischargeCheckBox == null) {
        //     storageDischargeCheckBox = new BaseCheckBox("蓄電池放電");
        //     storageDischargeCheckBox.setLocation(7, 18);
        //     storageDischargeCheckBox.setSize(90, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return storageDischargeCheckBox;
        return null;
    }

    /**
     * <p>[概 要] 蓄電池充電チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   蓄電池充電チェックボックス
     */
    private BaseCheckBox getStorageChargeCheckBox() {
        // IV-V1-2-1 削除開始
        // if (storageChargeCheckBox == null) {
        //     storageChargeCheckBox = new BaseCheckBox("蓄電池充電");
        //     storageChargeCheckBox.setLocation(100, 18);
        //     storageChargeCheckBox.setSize(88, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行      
        // return storageChargeCheckBox;
        return null;
    }

    /**
     * <p>[概 要] エンジン故障チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エンジン故障チェックボックス
     */
    private BaseCheckBox getEngTrblCheckBox() {
        // IV-V1-2-1 削除開始
        // if (engTrblCheckBox == null) {
        //     engTrblCheckBox = new BaseCheckBox("エンジン故障");
        //     engTrblCheckBox.setLocation(192, 18);
        //     engTrblCheckBox.setSize(103, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return engTrblCheckBox;
        return null;
    }

    /**
     * <p>[概 要] エンジン運転チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エンジン運転チェックボックス
     */
    private BaseCheckBox getEngOpeCheckBox() {
        // IV-V1-2-1 削除開始
        // if (engOpeCheckBox == null) {
        //     engOpeCheckBox = new BaseCheckBox("エンジン運転");
        //     engOpeCheckBox.setLocation(295, 18);
        //     engOpeCheckBox.setSize(103, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return engOpeCheckBox;
        return null;
    }

    /**
     * <p>[概 要] 劣化判定中チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   劣化判定中チェックボックス
     */
    private BaseCheckBox getLostJudgeCheckBox() {
        // IV-V1-2-1 削除開始
        // if (lostJudgeCheckBox == null) {
        //     lostJudgeCheckBox = new BaseCheckBox("劣化判定中");
        //     lostJudgeCheckBox.setLocation(400, 18);
        //     lostJudgeCheckBox.setSize(85, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return lostJudgeCheckBox;
        return null;
    }

    /**
     * <p>[概 要] DTチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   DTチェックボックス
     */
    private BaseCheckBox getDtCheckBox() {
        // IV-V1-2-1 削除開始
        // if (dtCheckBox == null) {
        //     dtCheckBox = new BaseCheckBox("ＤＴ");
        //     dtCheckBox.setLocation(350, 18);
        //     dtCheckBox.setSize(50, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return dtCheckBox;
        return null;
    }

    /**
     * <p>[概 要] 追加ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   追加ボタン
     */
    private BaseButton getAddButton() {
        // IV-V1-2-1 削除開始
        // if (addButton == null) {
        //     addButton = new BaseButton("追加");
        //     addButton.setLocation(325, 55);
        //     //追加ボタンを非活性にする。
        //     addButton.setEnabled(false);
        //     addButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             //重複チェックを実行
        //             if (checkRepeatAreaSetupTable(editComboForRepeatAreaSetupTable())) {
        //                 //重複なしの場合、テーブルに追加処理を実行
        //                 addAreaSetupTable();
        //             }
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return addButton;
        return null;
    }

    /**
     * <p>[概 要] ビル検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビル検索ボタン
     */
    private BaseButton getBilSeachButton() {
        // IV-V1-2-1 削除開始
        // if (bilSeachButton == null) {
        //     bilSeachButton = new BaseButton("ビル検索");
        //     bilSeachButton.setLocation(325, 90);
        //     bilSeachButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             // ビル検索情報取得処理を呼び出す。
        //             openBillSearchScreen();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return bilSeachButton;
        return null;
    }

    /**
     * <p>[概 要] エリアコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エリアコンボボックス
     */
    private BaseComboBox getAreaComboBox() {
        // IV-V1-2-1 削除開始      
        // if (areaComboBox == null) {
        //     areaComboBox = new BaseComboBox();
        //     areaComboBox.setLocation(120, 20);
        //     areaComboBox.setSize(90, 25);
        //     // CWK2-0284SI4 追加開始
        //     //エリアコンボボックスにアクションリスナを設定する
        //     areaComboBox.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             // 県域コンボボックスに表示する値を取得する。
        //             if (areaComboBox.getSelectedCode() != null) {
        //                 //追加ボタンを活性にする。
        //                 addButton.setEnabled(true);
        //                 getComboboxInfomation(SetteiCdConstants.REGION);
        //             } else {
        //                 //追加ボタンを非活性にする。
        //                 addButton.setEnabled(false);
        //                 //県域,サービスセンタ,ビルを非活性にする
        //                 prefectureComboBox.setEnabled(false);
        //                 scComboBox.setEnabled(false);
        //                 bilComboBox.setEnabled(false);
        //                 //サービスセンタ,ビルの選択を０番目に設定
        //                 prefectureComboBox.setSelectedIndex(0);
        //                 scComboBox.setSelectedIndex(0);
        //                 bilComboBox.setSelectedIndex(0);
        //
        //             }
        //         }
        //     });
        //     // CWK2-0284SI4 追加終了
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return areaComboBox;
        return null;
    }

    /**
     * <p>[概 要] 県域コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   県域コンボボックス
     */
    private BaseComboBox getPrefectureComboBox() {
        // IV-V1-2-1 削除開始
        // if (prefectureComboBox == null) {
        //     prefectureComboBox = new BaseComboBox();
        //     prefectureComboBox.setLocation(120, 55);
        //     prefectureComboBox.setSize(90, 25);
        //     //1行目に表示する空行を設定
        //     BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
        //     prefectureComboBox.addBaseComboBoxItem(comboItem1);
        //     // CWK2-0284SI4 追加開始
        //     //県域コンボボックスにアクションリスナを設定する
        //     prefectureComboBox.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             // サービスセンターコンボボックスに表示する値を取得する。
        //             if (prefectureComboBox.getSelectedCode() != null) {
        //                 getComboboxInfomation(SetteiCdConstants.SC);
        //             } else {
        //                 //サービスセンタ,ビルを非活性にする
        //                 scComboBox.setEnabled(false);
        //                 bilComboBox.setEnabled(false);
        //                 //サービスセンタ,ビルの選択を０番目に設定
        //                 scComboBox.setSelectedIndex(0);
        //                 bilComboBox.setSelectedIndex(0);
        //             }
        //         }
        //     });
        //     // CWK2-0284SI4 追加終了
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return prefectureComboBox;
        return null;
    }

    /**
     * <p>[概 要] サービスセンターコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   サービスセンターコンボボックス
     */
    private BaseComboBox getScComboBox() {
        // IV-V1-2-1 削除開始
        // if (scComboBox == null) {
        //     scComboBox = new BaseComboBox();
        //     scComboBox.setLocation(120, 90);
        //     scComboBox.setSize(150, 25);
        //     //1行目に表示する空行を設定
        //     BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
        //     scComboBox.addBaseComboBoxItem(comboItem1);
        //     // CWK2-0284SI4 追加開始
        //     //サービスセンタコンボボックスにアクションリスナを設定する
        //     scComboBox.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             //ビルコンボボックスに表示する値を取得する。
        //             if (scComboBox.getSelectedCode() != null) {
        //                 getComboboxInfomation(SetteiCdConstants.BUILDING);
        //             } else {
        //                 //ビルを非活性にする
        //                 bilComboBox.setEnabled(false);
        //                 bilComboBox.setSelectedIndex(0);
        //             }
        //         }
        //     });
        //     // CWK2-0284SI4 追加終了
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return scComboBox;
        return null;
    }

    /**
     * <p>[概 要] ビルコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビルコンボボックス
     */
    private BaseComboBox getBilComboBox() {
        // IV-V1-2-1 削除開始
        // if (bilComboBox == null) {
        //     bilComboBox = new BaseComboBox();
        //     bilComboBox.setLocation(120, 125);
        //     // CWII-1562 SI 修正行
        //     //bilComboBox.setSize(172, 25);
        //     bilComboBox.setSize(180, 25);
        //     //はじめに表示する空行を設定
        //     BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
        //     bilComboBox.addBaseComboBoxItem(comboItem1);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return bilComboBox;
        return null;
    }

    /**
     * <p>[概 要] 登録ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   登録ボタン
     */
    private BaseButton getEntryButton() {
        // IV-V1-2-1 削除開始
        // if (entryButton == null) {
        //     entryButton = new BaseButton("登録");
        //     entryButton.setLocation(10, 487);
        //     entryButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             //重複チェックを行い、登録用配列にセット
        //             checkAreaRepeat();
        //             //その他のチェックを行い、チェックOKの場合登録処理を行う
        //             if (checkEntrySetupMonitorArea()) {
        //                 //設定情報登録チェックを行う
        //                 checkEntryTasSys();
        //             }
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return entryButton;
        return null;
    }

    /**
     * <p>[概 要] エリア設定一覧テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エリア設定一覧テーブル
     */
    private BaseTable getAreaSetupTable() {
        // IV-V1-2-1 削除開始
        // if (areaSetupTable == null) {
        //     areaSetupTable = createAreaTable();
        //     areaSetupTable.setVisible(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return areaSetupTable;
        return null;
    }

    /**
     * <p>[概 要] エリア設定バッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エリア設定バッファテーブル
     */
    private BaseTable getBufferAreaTable() {
        // IV-V1-2-1 削除開始
        // if (bufferAreaTable == null) {
        //     bufferAreaTable = createAreaTable();
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return bufferAreaTable;
        return null;
    }

    /**
     * <p>[概 要] エリア設定テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エリア設定テーブル
     */
    private BaseTable createAreaTable() {
        // IV-V1-2-1 削除開始
        // // テーブルの生成
        // BaseTable table = new BaseTable();
        // // 選択状態を暗くする
        // table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        //
        // // カラムヘッダ行グループの生成
        // BaseTableRowGroup columnHeader = new BaseTableRowGroup(AREA_TABLE_COLUMN_SIZE);
        // //垂直スクロールバーを必要なときに設定
        // table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED);
        //
        // // カラムヘッダ行の生成
        // BaseTableRow colRow = new BaseTableRow(AREA_TABLE_COLUMN_SIZE);
        // for (int rowloop = 0; rowloop < AREA_TABLE_COLUMN_SIZE; rowloop++) {
        //     // カラムヘッダセルの値を設定
        //     colRow.setValueAt(AREA_TABLE_COLUMN_HEDAER[rowloop], rowloop);
        //     colRow.setCellStyleAt(getCellStyle(JLabel.CENTER, 0, 1), rowloop);    //セルスタイルの設定
        // }
        //
        // // カラムヘッダ行グループに追加する
        // columnHeader.addTableRow(colRow);
        // // 列幅
        // int[] columnWidth = {70, 70, 130, 165, 0 };
        // // テーブルへヘッダ行の設定
        // table.setColumnHeader(columnHeader, columnWidth);
        //
        // // テーブルの設定
        // table.setEnabled(true);
        // table.setLocation(472, 20);
        // table.setSize(460, 168);
        //
        // // CWK2-0284SI4 修正開始
        // //マウスリスナーを登録する
        // AreaSetupTableMouseListener mouseListener = new AreaSetupTableMouseListener();
        // table.addMouseListener(mouseListener);
        // // CWK2-0284SI4 修正終了
        //
        // table.repaint();
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return table;
        return null;
    }

    /**
     * <p>[概 要] エリア設定テーブルの行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    row 行データ
     * @param    colorStyle カラー設定
     * @return   行グループオブジェクト
     */
    private BaseTableRowGroup makeGroup(SetupMonitorAreaCustTermBO row, int colorStyle) {
        // IV-V1-2-1 削除開始
        // PopupTableRowGroup detailRowGroup = new PopupTableRowGroup(AREA_TABLE_COLUMN_SIZE);
        // BaseTableRow detailRow = new BaseTableRow(AREA_TABLE_COLUMN_SIZE);
        // int columnCount = 0;
        // detailRow.setValueAt(row.getSitenNm(), columnCount++);                     //エリア名称を設定
        // detailRow.setValueAt(row.getEigyoNm(), columnCount++);                     //県域名称を設定
        // detailRow.setValueAt(row.getScNm(), columnCount++);                        //サービスセンタ名称を設定
        // if (row.getBillNm() == null) {
        //     detailRow.setValueAt(null, columnCount++);    //ビル名称を設定
        // } else {
        //     detailRow.setValueAt(row.getBlRank() + row.getBillNm(), columnCount++);    //ビル名称を設定
        // }
        // detailRow.setValueAt(Integer.toString(row.getSitenCd()), columnCount++);   //エリアCDを設定(隠し項目)
        // detailRow.setValueAt(Integer.toString(row.getEigyoCd()), columnCount++);   //県域CDを設定(隠し項目)
        // detailRow.setValueAt(Integer.toString(row.getScCd()), columnCount++);      //サービスセンタCDを設定(隠し項目)
        // detailRow.setValueAt(row.getBillId(), columnCount++);                      //ビルIDを設定(隠し項目)
        //
        // //列ループ
        // for (int rowloop = 0; rowloop < AREA_TABLE_COLUMN_SIZE; rowloop++) {
        //     //行にスタイルを設定
        //     detailRow.setCellStyleAt(getCellStyle(JLabel.LEFT, 1, colorStyle), rowloop);
        // }
        // //行グループに行を設定
        // detailRowGroup.addTableRow(detailRow);
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return detailRowGroup;
        return null;
    }

    /**
     * <p>[概 要] ビル設定一覧テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビル設定一覧テーブル
     */
    private BaseTable getBilSetupTable() {
        // IV-V1-2-1 削除開始
        // if (bilSetupTable == null) {
        //     bilSetupTable = createBilTable();
        //     bilSetupTable.setVisible(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return bilSetupTable;
        return null;
    }

    /**
     * <p>[概 要] ビル設定バッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビル設定バッファテーブル
     */
    private BaseTable getBufferBilTable() {
        // IV-V1-2-1 削除開始
        // if (bufferBilTable == null) {
        //     bufferBilTable = createBilTable();
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return bufferBilTable;
        return null;
    }

    /**
     * <p>[概 要] ビル設定テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビル設定テーブル
     */
    private BaseTable createBilTable() {
        // IV-V1-2-1 削除開始
        // // テーブルの生成
        // BaseTable table = new BaseTable();
        // // カラムヘッダ行グループの生成
        // BaseTableRowGroup columnHeader = new BaseTableRowGroup(BIL_TABLE_COLUMN_SIZE);
        // //垂直スクロールバーを必要なときに設定
        // table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED);
        // //選択できない状態にする
        // table.setSelectionPolicy(JCTableEnum.SELECT_NONE);
        //
        // // カラムヘッダ行の生成
        // BaseTableRow colRow = new BaseTableRow(BIL_TABLE_COLUMN_SIZE);
        // for (int rowloop = 0; rowloop < BIL_TABLE_COLUMN_SIZE; rowloop++) {
        //     // カラムヘッダセルの値を設定
        //     colRow.setValueAt(BIL_TABLE_COLUMN_HEDAER[rowloop], rowloop);
        //     colRow.setCellStyleAt(getCellStyle(JLabel.CENTER, 0, 1), rowloop);    //セルスタイルの設定
        // }
        // // カラムヘッダ行グループに追加する
        // columnHeader.addTableRow(colRow);
        // // 列幅
        // int[] columnWidth = {30, 248, 30, 0 };
        // // テーブルへヘッダ行の設定
        // table.setColumnHeader(columnHeader, columnWidth);
        // //テーブルヘッダの高さを設定
        // table.setPixelHeight(JCTableEnum.ALL, 21);
        //
        // // テーブルの設定
        // table.setEnabled(true);
        // table.setLocation(163, 20);
        // table.setSize(331, 126);
        // table.repaint();
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return table;
        return null;
    }

    /**
     * <p>[概 要] ビルテーブルの行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    row 行データ
     * @return   行グループオブジェクト
     */
    private BaseTableRowGroup makeBilGroup(SetupMonitorAreaCustTermBO row) {
        // IV-V1-2-1 削除開始
        // //CWK2-0284SI4 修正開始
//      //   BaseTableRowGroup detailRowGroup = new BaseTableRowGroup(AREA_TABLE_COLUMN_SIZE);
//      //   BaseTableRow detailRow = new BaseTableRow(AREA_TABLE_COLUMN_SIZE);
        // BaseTableRowGroup detailRowGroup = new BaseTableRowGroup(BIL_TABLE_COLUMN_SIZE);
        // BaseTableRow detailRow = new BaseTableRow(BIL_TABLE_COLUMN_SIZE);
        // //CWK2-0284SI4 修正終了
        //
        // //詳細行設定
        // int columnCount = 0;
        // //選択チェックボックスを設定
        // BaseCheckBox bilChkBox = new BaseCheckBox();
        // if (row.getSetteiCd() == SetteiCdConstants.INDIVIDUAL) {
        //     bilChkBox.setSelected(true);
        //     //選択チェックボックスに1つでもチェックがついていた場合、trueにセット
        //     selectedCheckBoxdFlag = true;
        // }
        //
        // //背景を透明にする
        // bilChkBox.setOpaque(false);
        // //ラジオボタンをセンタリングする
        // bilChkBox.setHorizontalAlignment(JLabel.CENTER);
        //
        // detailRow.setValueAt(bilChkBox, columnCount++);            //選択チェックボックス
        // detailRow.setValueAt(row.getSisnkaiNm(), columnCount++);   //資産管理会社名称
        //
        // if (row.getGykFlg() == 1) {
        //     detailRow.setValueAt("○", columnCount++);             //業拡
        // } else {
        //     detailRow.setValueAt(null, columnCount++);            //業拡
        // }
        //
        // detailRow.setValueAt(Integer.toString(row.getSisnkaiCd()), columnCount++);   //資産管理会社CD
        //
        // //列ループ
        // //CWK2-0284SI4 修正開始
//      //   for (int rowloop = 0; rowloop < AREA_TABLE_COLUMN_SIZE; rowloop++) {
        // for (int rowloop = 0; rowloop < BIL_TABLE_COLUMN_SIZE; rowloop++) {
        // //CWK2-0284SI4 修正終了
        //     //行にスタイルを設定
        //     if (rowloop == 1) {
        //         detailRow.setCellStyleAt(getCellStyle(JLabel.LEFT, 1, 1), rowloop);
        //     } else {
        //         detailRow.setCellStyleAt(getCellStyle(JLabel.CENTER, 1, 1), rowloop);
        //     }
        // }
        // //行グループに行を設定
        // detailRowGroup.addTableRow(detailRow);
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return detailRowGroup;
        return null;
    }

    /**
     * <p>[概 要] 設備設定一覧テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   設備設定一覧テーブル
     */
    private BaseTable getEquipSetupTable() {
        // IV-V1-2-1 削除開始
        // if (equipSetupTable == null) {
        //     equipSetupTable = createEquipTable();
        //     equipSetupTable.setVisible(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return equipSetupTable;
        return null;
    }

    /**
     * <p>[概 要] 設備設定バッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   設備設定バッファテーブル
     */
    private BaseTable getBufferEquipTable() {
        // IV-V1-2-1 削除開始      
        // if (bufferEquipTable == null) {
        //     bufferEquipTable = createEquipTable();
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return bufferEquipTable;
        return null;
    }

    /**
     * <p>[概 要] 設備設定テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   設備設定テーブル
     */
    private BaseTable createEquipTable() {
        // IV-V1-2-1 削除開始
        // // テーブルの生成
        // BaseTable table = new BaseTable();
        // // カラムヘッダ行グループの生成
        // BaseTableRowGroup columnHeader = new BaseTableRowGroup(EQUIP_TABLE_COLUMN_SIZE);
        // //垂直スクロールバーを必要なときに設定
        // table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED);
        // //選択できない状態にする
        // table.setSelectionPolicy(JCTableEnum.SELECT_NONE);
        //
        // // カラムヘッダ行の生成
        // BaseTableRow colRow = new BaseTableRow(EQUIP_TABLE_COLUMN_SIZE);
        // for (int rowloop = 0; rowloop < EQUIP_TABLE_COLUMN_SIZE; rowloop++) {
        //     // カラムヘッダセルの値を設定
        //     colRow.setValueAt(EQUIP_TABLE_COLUMN_HEDAER[rowloop], rowloop);
        //     colRow.setCellStyleAt(getCellStyle(JLabel.CENTER, 0, 1), rowloop);  //セルスタイルの設定
        // }
        // // カラムヘッダ行グループに追加する
        // columnHeader.addTableRow(colRow);
        // // 列幅
        // int[] columnWidth = {30, 248, 30, 0 };
        // //  テーブルへヘッダ行の設定
        // table.setColumnHeader(columnHeader, columnWidth);
        // //テーブルヘッダの高さを設定
        // table.setPixelHeight(JCTableEnum.ALL, 21);
        //
        // // テーブルの設定
        // table.setEnabled(true);
        // table.setLocation(90, 20);
        // table.setSize(327, 126);
        //
        // table.repaint();
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return table;
        return null;
        
    }

    /**
     * <p>[概 要] セルスタイルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    horiznAlignment 水平位置設定
     * @param    groundSetFlg    セル文字設定フラグ
     * @param    colorStyle      文字色スタイル
     * @return   セルスタイル
     */
    private BaseCellStyle getCellStyle(int horiznAlignment, int groundSetFlg, int colorStyle) {
        // IV-V1-2-1 削除開始
        // //セルスタイルの設定
        // BaseCellStyle cellStyle = new BaseCellStyle();                       //セルスタイルの生成
        // cellStyle.setEditable(false);                                        //セル編集可否設定
        // if (horiznAlignment == JLabel.LEFT) {
        //     cellStyle.setHorizontalAlignment(JLabel.LEFT);                    //水平位置設定(左詰)
        // } else if (horiznAlignment == JLabel.RIGHT) {
        //     cellStyle.setHorizontalAlignment(JLabel.RIGHT);                   //水平位置設定(右詰)
        // } else if (horiznAlignment == JLabel.CENTER) {
        //     cellStyle.setHorizontalAlignment(JLabel.CENTER);                  //水平位置設定(中央)
        // }
        // cellStyle.setVerticalAlignment(JLabel.CENTER);                        //垂直位置設定(中央)
        // if (groundSetFlg == 1) {
        // 
        //     if (colorStyle == 1) {
        //         cellStyle.setForeground(BaseColorConstants.FORE_WIDGETS);          //セル文字色設定
        //     } else {
        //         cellStyle.setForeground(ScreenColorConstants.FORE_TEMPORARY_UPD);  //セル文字色設定
        //     }
        //     cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);
        // } else {
        //     cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return cellStyle;
        return null;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   閉じるボタン
     */
    private BaseButton getCloseButton() {
        // IV-V1-2-1 削除開始
        // if (closeButton == null) {
        //     closeButton = new BaseButton("閉じる");
        //     closeButton.setLocation(838, 487);
        //     closeButton.addActionListener(new CloseButtonActionAdapter(this));
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return closeButton;
        return null;
    }

    /**
     * <p>[概 要] 終了時に呼ばれるメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // IV-V1-2-1 削除開始
        // DispMonitorSetupSttnCustTermCL cl = (DispMonitorSetupSttnCustTermCL)param.getFrame();
        // cl.getInitInfomation();
        //
        // parentFrame.setEnabled(true);
        // PublishingConnect.getInstance().removeDispMonitorSetupSttnCustTermChildCL();
        // dispose();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 現在監視区域設定(お客様端末)機能の画面に表示されているエリアテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたエリアテーブルのうち、このメソッドが呼び出された
     *            時点で監視区域設定(お客様端末)機能の画面に表示されているエリアテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0284SI4 対応により追加。</p>
     * @return 監視区域設定(お客様端末)機能の画面に表示されていエリアるテーブル
     */
    private BaseTable getVisibleAreaTable() {
        // IV-V1-2-1 削除開始
        // // エリアテーブルが表示されている場合
        // if (getAreaSetupTable().isVisible()) {
        //     // エリアテーブルを返す。
        //     return getAreaSetupTable();
        // } else {
        //     // エリアバッファテーブルを返す。
        //     return getBufferAreaTable();
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 追加行
        return null;
    }

    /**
     * <p>[概 要] 現在監視区域設定(お客様端末)機能の画面に表示されているビルテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたビルテーブルのうち、このメソッドが呼び出された
     *            時点で監視区域設定(お客様端末)機能の画面に表示されているビルテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0284SI4 対応により追加。</p>
     * @return 監視区域設定(お客様端末)機能の画面に表示されているビルテーブル
     */
    private BaseTable getVisibleBilTable() {
        // IV-V1-2-1 削除開始
        // ビルテーブルが表示されている場合
        // if (getBilSetupTable().isVisible()) {
        //     // ビルテーブルを返す。
        //    return getBilSetupTable();
        // } else {
        //     // ビルバッファテーブルを返す。
        //     return getBufferBilTable();
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 追加行
        return null;
    }

    /**
     * <p>[概 要] 現在監視区域設定(お客様端末)機能の画面に表示されている設備設定テーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされた設備設定テーブルのうち、このメソッドが呼び出された
     *            時点で監視区域設定(お客様端末)機能の画面に表示されている設備設定テーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0284SI4 対応により追加。</p>
     * @return 監視区域設定(お客様端末)機能の画面に表示されている設備設定テーブル
     */
    private BaseTable getVisibleEquipTable() {
        // IV-V1-2-1 削除開始
        // // 設備設定テーブルが表示されている場合
        // if (getEquipSetupTable().isVisible()) {
        //     // 設備設定テーブルを返す。
        //     return getEquipSetupTable();
        // } else {
        //     // 設備設定バッファテーブルを返す。
        //     return getBufferEquipTable();
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 追加行
        return null;
    }

    /**
     * <p>[概 要] 子画面を表示できるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0127MA 対応により追加。</p>
     * @return 子画面を表示できる場合は true、そうでなければ false
     */
    private boolean isShowChildFrame() {
        // IV-V1-2-1 削除開始
        // // ビル検索画面が表示中又は表示処理中／終了処理中の場合
        // if (blSrchCL != null && blSrchCL.isDisplayable()) {
        //     return false;
        // }
        //
        // // 全ての子画面が非表示又は表示処理／終了処理が完了している場合
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return true;
        return false;
    }

    /**
     * <p>[概 要] 初期情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getInitInfomation() {
        // IV-V1-2-1 削除開始
        // // メッセージを生成
        // reqMessage = new SetupMonitorAreaCustTermBO();
        // //処理Idの設定
        // reqMessage.setProcessId("init");
        // //端末管理IDの設定
        // reqMessage.setTermManageId(param.getTermManageId());
        //
        // // 初期情報取得のイベント処理を非同期で行うスレッド
        // SetupMonitorAreaCustTermEventThread thread = new SetupMonitorAreaCustTermEventThread(this, reqMessage);
        // thread.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 監視区域設定登録処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void entrySetupMonitorArea() {
        // IV-V1-2-1 削除開始
        // // 他社資産設定削除フラグを取得
        // boolean delFlg = reqMessage.isTasSysFlg();
        // // メッセージを生成
        // reqMessage = new SetupMonitorAreaCustTermBO();
        // // 処理Idの設定
        // reqMessage.setProcessId("ent");
        // // 端末管理IDの設定
        // reqMessage.setTermManageId(param.getTermManageId());
        // // 端末管理名称の設定
        // reqMessage.setTermManageName(param.getTermManageName());
        // // 他社資産設定削除フラグを設定
        // reqMessage.setTasSysFlg(delFlg);
        // 
        // // 登録情報編集処理
        // editEntryInfomation();
        // // 登録情報をセット
        // reqMessage.setDetail(entryCustList);
        // reqMessage.setBildetail(bilColList);
        // reqMessage.setEquipdetail(equipColList);
        // reqMessage.setKeihousbtDetail(ararmSbtList);
        // reqMessage.setTikitaisisbtDetail(tikiSbtList);
        //
        // // 運用状態フラグの設定
        // reqMessage.setOperationFlg(operationFlg);
        //
        // // 監視区域設定登録のイベント処理を非同期で行うスレッド
        // SetupMonitorAreaCustTermEventThread thread = new SetupMonitorAreaCustTermEventThread(this, reqMessage);
        // thread.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 他社資産情報設定登録チェック処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void checkEntryTasSys() {
        // IV-V1-2-1 削除開始
        // // メッセージを生成
        // reqMessage = new SetupMonitorAreaCustTermBO();
        // //処理Idの設定
        // reqMessage.setProcessId("chkEnt");
        // //端末管理IDの設定
        // reqMessage.setTermManageId(param.getTermManageId());
        //
        // // 登録情報編集処理
        // editEntryInfomation();
        // // 登録情報をセット
        // reqMessage.setDetail(entryCustList);
        // reqMessage.setBildetail(bilColList);
        // reqMessage.setEquipdetail(equipColList);
        // reqMessage.setKeihousbtDetail(ararmSbtList);
        // reqMessage.setTikitaisisbtDetail(tikiSbtList);
        //
        // // 他社資産情報設定登録チェックのイベント処理を非同期で行うスレッド
        // SetupMonitorAreaCustTermEventThread thread = new SetupMonitorAreaCustTermEventThread(this, reqMessage);
        // thread.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンボボックス情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cmbFlg コンボボックス種別フラグ
     */
    private void getComboboxInfomation(int cmbFlg) {
        // IV-V1-2-1 削除開始
        // // メッセージを生成
        // reqMessage = new SetupMonitorAreaCustTermBO();
        // //処理Idの設定
        // reqMessage.setProcessId("tke");
        // //コンボボックスフラグの設定
        // reqMessage.setCmbFlg(cmbFlg);
        // //
        // if (cmbFlg == SetteiCdConstants.REGION) {
        //     //エリアコンボボックスのブロック支店CDをセットする
        //     reqMessage.setSitenCd(Integer.parseInt(areaComboBox.getSelectedCode()));
        // } else if (cmbFlg == SetteiCdConstants.SC) {
        //     //県域コンボボックスの県域支店CDをセットする
        //     reqMessage.setEigyoCd(Integer.parseInt(prefectureComboBox.getSelectedCode()));
        // } else if (cmbFlg == SetteiCdConstants.BUILDING) {
        //     //サービスセンタコンボボックスのサービスセンタ支店CDをセットする
        //     reqMessage.setScCd(Integer.parseInt(scComboBox.getSelectedCode()));
        // }
        //
        // // コンボボックス情報取得のイベント処理を非同期で行うスレッド
        // SetupMonitorAreaCustTermEventThread thread = new SetupMonitorAreaCustTermEventThread(this, reqMessage);
        // thread.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resMessage 結果電文
     */
    protected void executeInfoDisp(SetupMonitorAreaCustTermBO resMessage) {
        // IV-V1-2-1 削除開始
        // //CWK2-0136FC 修正開始
        // //ウィンドウが初期表示の場合のみフラグにfalseを設定する。
        // if (nowFirstOpen) {
        //     nowFirstOpen = false;
        // }
        // //CWK2-0136FC 修正終了
        //
        // dialog = null;
        // //初期情報反映
        // if (resMessage.getProcessId().equals("init")) {
        //     //CWK2-0284SI4 修正開始
//      //       //ビルのクリア
//      //       areaSetupTable.removeAllData();
//      //       bilSetupTable.removeAllData();
//      //       equipSetupTable.removeAllData();
//      //       areaColList = resMessage.getDetail();
//      //
//      //       SwingUtilities.invokeLater(new Runnable() {
//      //           public void run() {
//      //               getBufferAreaTable().setVisible(true);
//      //               getAreaSetupTable().setVisible(false);
//      //               getBufferBilTable().setVisible(true);
//      //               getBilSetupTable().setVisible(false);
//      //               getBufferEquipTable().setVisible(true);
//      //               getEquipSetupTable().setVisible(false);
//      //           }
//      //       });
//      //
//      //       BaseTableRowGroup[] tableRow = new BaseTableRowGroup[areaColList.size()];
//      //
//      //       if (areaColList != null) {
//      //           if (areaColList.size() == 0) {
//      //               entryButton.setEnabled(false);
//      //           } else {
//      //               entryButton.setEnabled(true);
//      //           }
//      //           for (int i = 0; i < areaColList.size(); i++) {
//      //               tableRow[i] = makeGroup((SetupMonitorAreaCustTermBO)(areaColList.get(i)), 1);
//      //           }
//      //       } else {
//      //           entryButton.setEnabled(false);
//      //       }
//      //
//      //       // テーブルに追加
//      //       getAreaSetupTable().addTableRowGroups(tableRow);
//      //
//      //       //マウスリスナーを登録する
//      //       AreaSetupTableMouseListener mouseListener = new AreaSetupTableMouseListener();
//      //       getAreaSetupTable().addMouseListener(mouseListener);
//      //
//      //       bilColList = resMessage.getBildetail();
//      //       //選択チェックボックスフラグ初期化
//      //       selectedCheckBoxdFlag = false;
//      //
//      //       tableRow = new BaseTableRowGroup[bilColList.size()];
//      //
//      //       if (bilColList != null) {
//      //           for (int i = 0; i < bilColList.size(); i++) {
//      //               tableRow[i] = makeBilGroup((SetupMonitorAreaCustTermBO)(bilColList.get(i)));
//      //           }
//      //       }
//      //       // テーブルに追加
//      //       getBilSetupTable().addTableRowGroups(tableRow);
//      //
//      //       //選択チェックボックスにひとつもチェックがついていない場合
//      //       if (resMessage.getSetteiCd() == SetteiCdConstants.EXBIZ_EQUIP_ON) {
//      //           gyokakuRadioButton.setSelected(true);
//      //           bilSetupTable.setEnabled(false);
//      //           setCheckBoxEnabled(SetteiCdConstants.BUILDING, false);
//      //       } else if (!selectedCheckBoxdFlag) {
//      //           if (!gyokakuRadioButton.isSelected()) {
//      //               allBillRadioButton.setSelected(true);
//      //           }
//      //           //ビルテーブルを非活性にする
//      //           bilSetupTable.setEnabled(false);
//      //           setCheckBoxEnabled(SetteiCdConstants.BUILDING, false);
//      //       } else {
//      //           billsisanRadioButton.setSelected(true);
//      //       }
//      //
//      //       equipColList = resMessage.getEquipdetail();
//      //       //選択チェックボックスフラグ初期化
//      //       selectedCheckBoxdFlag = false;
//      //
//      //       tableRow = new BaseTableRowGroup[equipColList.size()];
//      //
//      //       if (equipColList != null) {
//      //           for (int i = 0; i < equipColList.size(); i++) {
//      //               tableRow[i] = makeBilGroup((SetupMonitorAreaCustTermBO)(equipColList.get(i)));
//      //           }
//      //       }
//      //       // テーブルに追加
//      //       getEquipSetupTable().addTableRowGroups(tableRow);
//      //
//      //       //選択チェックボックスにひとつもチェックがついていない場合
//      //       if (!selectedCheckBoxdFlag) {
//      //           allequipRadioButton.setSelected(true);
//      //           //設備テーブルを非活性にする
//      //           equipSetupTable.setEnabled(false);
//      //           setCheckBoxEnabled(SetteiCdConstants.EQUIPMENT, false);
//      //       } else {
//      //           setubisisanRadioButton.setSelected(true);
//      //       }
//      //
//      //       SwingUtilities.invokeLater(new Runnable() {
//      //           public void run() {
//      //               getAreaSetupTable().setVisible(true);
//      //               getBufferAreaTable().setVisible(false);
//      //               getBilSetupTable().setVisible(true);
//      //               getBufferBilTable().setVisible(false);
//      //               getEquipSetupTable().setVisible(true);
//      //               getBufferEquipTable().setVisible(false);
//      //               //端末名テキストフィールドに名称をセット
//      //               termNameTextField.setText(param.getTermManageName());
//      //           }
//      //       });
//      //
//      //       //警報種別設定の詳細行を設定
//      //       setAlarmSbtInfomation(resMessage.getKeihousbtDetail());
//      //
//      //       //端子種別設定の詳細行を設定
//      //       setTikiSbtInfomation(resMessage.getTikitaisisbtDetail());
//      //
//      //       // エリアコンボボックスに表示する値を取得する。
//      //       setAreaComboBoxItem(resMessage.getAreaComboboxDetail());
//      //
//      //       //県域、サービスセンタ、ビルのコンボボックスを非活性にする
//      //       setDisableCombobox();
//      //
//      //      //エリアコンボボックスにアクションリスナを設定する
//      //      areaComboBox.addActionListener(new ActionListener() {
//      //           public void actionPerformed(ActionEvent e) {
//      //               // 県域コンボボックスに表示する値を取得する。
//      //               if (areaComboBox.getSelectedCode() != null) {
//      //                   //追加ボタンを活性にする。
//      //                   addButton.setEnabled(true);
//      //                   getComboboxInfomation(SetteiCdConstants.REGION);
//      //               } else {
//      //                   //追加ボタンを非活性にする。
//      //                   addButton.setEnabled(false);
//      //                   //県域,サービスセンタ,ビルを非活性にする
//      //                   prefectureComboBox.setEnabled(false);
//      //                   scComboBox.setEnabled(false);
//      //                   bilComboBox.setEnabled(false);
//      //                   //サービスセンタ,ビルの選択を０番目に設定
//      //                   prefectureComboBox.setSelectedIndex(0);
//      //                   scComboBox.setSelectedIndex(0);
//      //                   bilComboBox.setSelectedIndex(0);
//      //               }
//      //           }
//      //       });
//      //
//      //       //県域コンボボックスにアクションリスナを設定する
//      //       prefectureComboBox.addActionListener(new ActionListener() {
//      //           public void actionPerformed(ActionEvent e) {
//      //               // サービスセンターコンボボックスに表示する値を取得する。
//      //               if (prefectureComboBox.getSelectedCode() != null) {
//      //                   getComboboxInfomation(SetteiCdConstants.SC);
//      //               } else {
//      //                   //サービスセンタ,ビルを非活性にする
//      //                   scComboBox.setEnabled(false);
//      //                   bilComboBox.setEnabled(false);
//      //                   //サービスセンタ,ビルの選択を０番目に設定
//      //                   scComboBox.setSelectedIndex(0);
//      //                   bilComboBox.setSelectedIndex(0);
//      //               }
//      //           }
//      //     });
//      //
//      //       //サービスセンタコンボボックスにアクションリスナを設定する
//      //       scComboBox.addActionListener(new ActionListener() {
//      //           public void actionPerformed(ActionEvent e) {
//      //               //ビルコンボボックスに表示する値を取得する。
//      //               if (scComboBox.getSelectedCode() != null) {
//      //                   getComboboxInfomation(SetteiCdConstants.BUILDING);
//      //               } else {
//      //                   //ビルを非活性にする
//      //                   bilComboBox.setEnabled(false);
//      //                   bilComboBox.setSelectedIndex(0);
//      //               }
//      //           }
//      //       });
        //     //初期情報編集処理
        //     executeInfoDispInit(resMessage);
        //     //CWK2-0284SI4 修正終了
        //
        // //コンボボックス情報取得処理
        // } else if (resMessage.getProcessId().equals("tke")) {
        //
        //     //県域コンボボックスの取得処理の場合
        //     if (resMessage.getCmbFlg() == SetteiCdConstants.REGION) {
        //         // 県域コンボボックスに表示する値を取得する。
        //         setPrefectureComboBoxItem(resMessage.getEigyoComboboxDetail());
        //
        //     //サービスセンタコンボボックスの取得処理の場合
        //     } else if (resMessage.getCmbFlg() == SetteiCdConstants.SC) {
        //        // コンボボックスに表示する値を取得する。
        //         setScComboboxItem(resMessage.getScComboboxDetail());
        //
        //     } else if (resMessage.getCmbFlg() == SetteiCdConstants.BUILDING) {
        //         // コンボボックスに表示する値を取得する。
        //         setBilComboboxItem(resMessage.getBilComboboxDetail());
        //     }
        // } else if (resMessage.getProcessId().equals("ent")) {
        //
        //     //初期情報編集処理
        //     executeInfoDispInit(resMessage);
        //
        // //他社資産情報設定チェック処理反映
        // } else if (resMessage.getProcessId().equals("chkEnt")) {
        //     reqMessage = resMessage;
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 初期情報取得の結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resMessage 結果電文
     */
    private void executeInfoDispInit(SetupMonitorAreaCustTermBO resMessage) {
        // IV-V1-2-1 削除開始
        // //CWK2-0284SI4 修正開始
//      //   //ビルのクリア
//      //   areaSetupTable.removeAllData();
//      //   bilSetupTable.removeAllData();
//      //   equipSetupTable.removeAllData();
        // areaColList = resMessage.getDetail();
        //
//      //   getBufferAreaTable().setVisible(true);
//      //   getAreaSetupTable().setVisible(false);
//      //   getBufferBilTable().setVisible(true);
//      //   getBilSetupTable().setVisible(false);
//      //   getBufferEquipTable().setVisible(true);
//      //   getEquipSetupTable().setVisible(false);
        //
        // // 表示されているエリアテーブル
        // final BaseTable visibleAreaTable;
        // // 表示されていないエリアテーブル
        // final BaseTable notVisibleAreaTable;
        // // 表示されているビルテーブル
        // final BaseTable visibleBilTable;
        // // 表示されていないビルテーブル
        // final BaseTable notVisibleBilTable;
        // // 表示されている設備設定テーブル
        // final BaseTable visibleEquipTable;
        // // 表示されていない設備設定テーブル
        // final BaseTable notVisibleEquipTable;
        // 
        // // エリアテーブルが表示されている場合
        // if (getAreaSetupTable().isVisible()) {
        //
        //     visibleAreaTable = getAreaSetupTable();
        //     notVisibleAreaTable = getBufferAreaTable();
        // } else {
        //
        //     visibleAreaTable = getBufferAreaTable();
        //     notVisibleAreaTable = getAreaSetupTable();
        // }
        //
        // // ビルテーブルが表示されている場合
        // if (getBilSetupTable().isVisible()) {
        //
        //     visibleBilTable = getBilSetupTable();
        //     notVisibleBilTable = getBufferBilTable();
        // } else {
        //
        //     visibleBilTable = getBufferBilTable();
        //     notVisibleBilTable = getBilSetupTable();
        // }
        //
        // // 設備設定テーブルが表示されている場合
        // if (getEquipSetupTable().isVisible()) {
        //
        //     visibleEquipTable = getEquipSetupTable();
        //     notVisibleEquipTable = getBufferEquipTable();
        // } else {
        //
        //     visibleEquipTable = getBufferEquipTable();
        //     notVisibleEquipTable = getEquipSetupTable();
        // }
        // //CWK2-0284SI4 修正終了
        //
        // BaseTableRowGroup[] tableRow = new BaseTableRowGroup[areaColList.size()];
        //
        // if (areaColList != null) {
        //     if (areaColList.size() == 0) {
        //         entryButton.setEnabled(false);
        //     } else {
        //         entryButton.setEnabled(true);
        //     }
        //     for (int i = 0; i < areaColList.size(); i++) {
        //         tableRow[i] = makeGroup((SetupMonitorAreaCustTermBO)(areaColList.get(i)), 1);
        //     }
        // } else {
        //     entryButton.setEnabled(false);
        // }
        // // テーブルに追加
        // //CWK2-0284SI4 修正開始
//      //   getAreaSetupTable().addTableRowGroups(tableRow);
        // notVisibleAreaTable.addTableRowGroups(tableRow);
        // try {
        //     SwingUtilities.invokeAndWait(new Runnable() {
        //         public void run() {
        //             visibleAreaTable.setVisible(false);
        //             notVisibleAreaTable.setVisible(true);
        //         }
        //     });
        // } catch (InterruptedException e) {
        //     // 対応する必要はありません
        // } catch (InvocationTargetException e) {
        //     // 対応する必要はありません
        // }
        // visibleAreaTable.removeAllData();
        // //CWK2-0284SI4 修正終了
        //
        // bilColList = resMessage.getBildetail();
        // //選択チェックボックスフラグ初期化
        // selectedCheckBoxdFlag = false;
        //
        // tableRow = new BaseTableRowGroup[bilColList.size()];
        //
        // if (bilColList != null) {
        //     for (int i = 0; i < bilColList.size(); i++) {
        //         tableRow[i] = makeBilGroup((SetupMonitorAreaCustTermBO)(bilColList.get(i)));
        //     }
        // }
        // // テーブルに追加
        // //CWK2-0284SI4 修正開始
//      //   getBilSetupTable().addTableRowGroups(tableRow);
        // notVisibleBilTable.addTableRowGroups(tableRow);
        // try {
        //     SwingUtilities.invokeAndWait(new Runnable() {
        //         public void run() {
        //             visibleBilTable.setVisible(false);
        //             notVisibleBilTable.setVisible(true);
        //         }
        //     });
        // } catch (InterruptedException e) {
        //     // 対応する必要はありません
        // } catch (InvocationTargetException e) {
        //     // 対応する必要はありません
        // }
        // visibleBilTable.removeAllData();
        // //CWK2-0284SI4 修正終了
        //
        // //選択チェックボックスにひとつもチェックがついていない場合
        // if (resMessage.getSetteiCd() == SetteiCdConstants.EXBIZ_EQUIP_ON) {
        //     gyokakuRadioButton.setSelected(true);
        //     //CWK2-0284SI4 修正開始
//      //       bilSetupTable.setEnabled(false);
        //     getVisibleBilTable().setEnabled(false);
//      //       setCheckBoxEnabled(SetteiCdConstants.BUILDING, false);
        //     setCheckBoxEnabled(SetteiCdConstants.BUILDING, false, false);
        //     //CWK2-0284SI4 修正終了
        // } else if (!selectedCheckBoxdFlag) {
        //     if (!gyokakuRadioButton.isSelected()) {
        //         allBillRadioButton.setSelected(true);
        //     }
        //     //ビルテーブルを非活性にする
        //     //CWK2-0284SI4 修正開始
//      //       bilSetupTable.setEnabled(false);
        //     getVisibleBilTable().setEnabled(false);
//      //       setCheckBoxEnabled(SetteiCdConstants.BUILDING, false);
        //     setCheckBoxEnabled(SetteiCdConstants.BUILDING, false, false);
        //     //CWK2-0284SI4 修正終了
        // } else {
        //     billsisanRadioButton.setSelected(true);
        // }
        //
        // equipColList = resMessage.getEquipdetail();
        // //選択チェックボックスフラグ初期化
        // selectedCheckBoxdFlag = false;
        //
        // tableRow = new BaseTableRowGroup[equipColList.size()];
        //
        // if (equipColList != null) {
        //     for (int i = 0; i < equipColList.size(); i++) {
        //         tableRow[i] = makeBilGroup((SetupMonitorAreaCustTermBO)(equipColList.get(i)));
        //     }
        // }
        // // テーブルに追加
        // //CWK2-0284SI4 修正開始
//      //   getEquipSetupTable().addTableRowGroups(tableRow);
        // notVisibleEquipTable.addTableRowGroups(tableRow);
        // try {
        //     SwingUtilities.invokeAndWait(new Runnable() {
        //         public void run() {
        //             visibleEquipTable.setVisible(false);
        //             notVisibleEquipTable.setVisible(true);
        //         }
        //     });
        // } catch (InterruptedException e) {
        //     // 対応する必要はありません
        // } catch (InvocationTargetException e) {
        //     // 対応する必要はありません
        // }
        // visibleEquipTable.removeAllData();
        // //CWK2-0284SI4 修正終了
        // 
        // //選択チェックボックスにひとつもチェックがついていない場合
        // if (!selectedCheckBoxdFlag) {
        //     allequipRadioButton.setSelected(true);
        //     //設備テーブルを非活性にする
        //     //CWK2-0284SI4 修正開始
//      //       equipSetupTable.setEnabled(false);
        //     getVisibleEquipTable().setEnabled(false);
//      //       setCheckBoxEnabled(SetteiCdConstants.EQUIPMENT, false);
        //     setCheckBoxEnabled(SetteiCdConstants.EQUIPMENT, false, false);
        //     //CWK2-0284SI4 修正終了
        // } else {
        //     setubisisanRadioButton.setSelected(true);
        // }
        //
        // //CWK2-0284SI4 修正開始
//      //   getAreaSetupTable().setVisible(true);
//      //   getBufferAreaTable().setVisible(false);
//      //   getBilSetupTable().setVisible(true);
//      //   getBufferBilTable().setVisible(false);
//      //   getEquipSetupTable().setVisible(true);
//      //   getBufferEquipTable().setVisible(false);
        // // CWK2-0284SI4 修正終了
        //
        // //警報種別設定の詳細行を設定
        // setAlarmSbtInfomation(resMessage.getKeihousbtDetail());
        //
        // //端子種別設定の詳細行を設定
        // setTikiSbtInfomation(resMessage.getTikitaisisbtDetail());
        //
        // //端末名テキストフィールドに名称をセット
        // //CWK2-0284SI4 修正開始
//      //   termNameTextField.setValue(param.getTermManageName());
        // try {
        //     SwingUtilities.invokeAndWait(new Runnable() {
        //         public void run() {
        //             termNameTextField.setText(param.getTermManageName());
        //         }
        //     });
        // } catch (InterruptedException e) {
        //     // 対応する必要はありません
        // } catch (InvocationTargetException e) {
        //     // 対応する必要はありません
        // }
        // // CWK2-0284SI4 修正終了
        //
        // // エリアコンボボックスに表示する値を取得する。
        // setAreaComboBoxItem(resMessage.getAreaComboboxDetail());
        //
        // //県域、サービスセンタ、ビルのコンボボックスを非活性にする
        // setDisableCombobox();
        //
        //   // CWK2-0284SI4 削除開始
//      //   //エリアコンボボックスにアクションリスナを設定する
//      //   areaComboBox.addActionListener(new ActionListener() {
//      //       public void actionPerformed(ActionEvent e) {
//      //           // 県域コンボボックスに表示する値を取得する。
//      //           if (areaComboBox.getSelectedCode() != null) {
//      //               //追加ボタンを活性にする。
//      //               addButton.setEnabled(true);
//      //               getComboboxInfomation(SetteiCdConstants.REGION);
//      //           } else {
//      //               //追加ボタンを非活性にする。
//      //               addButton.setEnabled(false);
//      //               //県域,サービスセンタ,ビルを非活性にする
//      //               prefectureComboBox.setEnabled(false);
//      //               scComboBox.setEnabled(false);
//      //               bilComboBox.setEnabled(false);
//      //               //サービスセンタ,ビルの選択を０番目に設定
//      //               prefectureComboBox.setSelectedIndex(0);
//      //               scComboBox.setSelectedIndex(0);
//      //               bilComboBox.setSelectedIndex(0);
//      //
//      //           }
//      //       }
//      //   });
//      //
//      //   //県域コンボボックスにアクションリスナを設定する
//      //   prefectureComboBox.addActionListener(new ActionListener() {
//      //       public void actionPerformed(ActionEvent e) {
//      //           // サービスセンターコンボボックスに表示する値を取得する。
//      //           if (prefectureComboBox.getSelectedCode() != null) {
//      //               getComboboxInfomation(SetteiCdConstants.SC);
//      //           } else {
//      //               //サービスセンタ,ビルを非活性にする
//      //               scComboBox.setEnabled(false);
//      //               bilComboBox.setEnabled(false);
//      //               //サービスセンタ,ビルの選択を０番目に設定
//      //               scComboBox.setSelectedIndex(0);
//      //               bilComboBox.setSelectedIndex(0);
//      //           }
//      //       }
//      //   });
//      //
//      //   //サービスセンタコンボボックスにアクションリスナを設定する
//      //   scComboBox.addActionListener(new ActionListener() {
//      //       public void actionPerformed(ActionEvent e) {
//      //           //ビルコンボボックスに表示する値を取得する。
//      //           if (scComboBox.getSelectedCode() != null) {
//      //               getComboboxInfomation(SetteiCdConstants.BUILDING);
//      //           } else {
//      //               //ビルを非活性にする
//      //               bilComboBox.setEnabled(false);
//      //               bilComboBox.setSelectedIndex(0);
//      //           }
//      //       }
//      //   });
        //   // CWK2-0284SI4 削除終了
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面を非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setErrorEnabled() {
        // IV-V1-2-1 削除開始
        // //CWK2-0136FC 修正開始
        // isWindowClose = true;  //ウィンドウクローズ判定フラグに閉じる設定する。
        // //CWK2-0136FC 修正終了
        //
        // areaComboBox.setEnabled(false);             //エリアコンボボックスを非活性
        // prefectureComboBox.setEnabled(false);       //県域コンボボックスを非活性
        // scComboBox.setEnabled(false);               //サービスセンタコンボボックスを非活性
        // bilComboBox.setEnabled(false);              //ビルコンボボックスを非活性
        // addButton.setEnabled(false);                //追加ボタンを非活性
        // bilSeachButton.setEnabled(false);           //ビル検索ボタンを非活性
        // entryButton.setEnabled(false);              //登録ボタンを非活性
        // allBillRadioButton.setEnabled(false);       //全ビルラジオボタンを非活性
        // billsisanRadioButton.setEnabled(false);     //ビル資産ラジオボタンを非活性
        // gyokakuRadioButton.setEnabled(false);       //業拡有りビルラジオボタンを非活性
        // allequipRadioButton.setEnabled(false);      //全設備ラジオボタンを非活性
        // gyokakuLabel.setEnabled(false);             //監視対象外設備含むラベル
        // setubisisanRadioButton.setEnabled(false);   //設備資産（設備テーブル）ラジオボタンを非活性
        // //CWK2-0284SI4 修正開始
//      //   setCheckBoxEnabled(SetteiCdConstants.BUILDING, false);  //ビルテーブルのチェックボックスを非活性
//      //   setCheckBoxEnabled(SetteiCdConstants.EQUIPMENT, false); //設備テーブルのチェックボックスを非活性
        // setCheckBoxEnabled(SetteiCdConstants.BUILDING, false, false);  //ビルテーブルのチェックボックスを非活性
        // setCheckBoxEnabled(SetteiCdConstants.EQUIPMENT, false, false); //設備テーブルのチェックボックスを非活性
//      //   bilSetupTable.setEnabled(false);            //ビルテーブルを非活性
//      //   equipSetupTable.setEnabled(false);          //設備テーブルを非活性
        // getVisibleBilTable().setEnabled(false);     //ビルテーブルを非活性
        // getVisibleEquipTable().setEnabled(false);   //設備テーブルを非活性
        // //CWK2-0284SI4 修正終了
        // smjCheckBox.setEnabled(false);              //SMJチェックボックスを非活性
        // mjCheckBox.setEnabled(false);               //MJチェックボックスを非活性
        // mnCheckBox.setEnabled(false);               //MNチェックボックスを非活性
        // stCheckBox.setEnabled(false);               //STチェックボックスを非活性
        // usCheckBox.setEnabled(false);               //USチェックボックスを非活性
        // diCheckBox.setEnabled(false);               //DIチェックボックスを非活性
        // dtCheckBox.setEnabled(false);               //DTチェックボックスを非活性
        // powerfailCheckBox.setEnabled(false);        //停電チェックボックスを非活性
        // commTrblCheckBox.setEnabled(false);         //通信異常チェックボックスを非活性
        // reTestCheckBox.setEnabled(false);           //RE試験中チェックボックスを非活性
        // storageDischargeCheckBox.setEnabled(false); //蓄電池放電チェックボックスを非活性
        // storageChargeCheckBox.setEnabled(false);    //蓄電池充電を非活性
        // engTrblCheckBox.setEnabled(false);          //エンジン故障を非活性
        // engOpeCheckBox.setEnabled(false);           //エンジン運転チェックボックス
        // lostJudgeCheckBox.setEnabled(false);        //劣化判定中チェックボックスを非活性
        // // 閉じるボタンにフォーカスを移す。
        // closeButton.requestFocus();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void frameClear() {
        // IV-V1-2-1 削除開始
        // areaComboBox.removeAllItems();
        // prefectureComboBox.removeAllItems();
        // scComboBox.removeAllItems();
        // bilComboBox.removeAllItems();
        // //CWK2-0284SI4 修正開始
//      //   areaSetupTable.removeAllData();
//      //   bilSetupTable.removeAllData();
//      //   equipSetupTable.removeAllData();
        // getVisibleAreaTable().removeAllData();      //エリアテーブル情報を削除
        // getVisibleBilTable().removeAllData();       //ビルテーブル情報を削除
        // getVisibleEquipTable().removeAllData();     //設備設定テーブル情報を削除
        // //CWK2-0284SI4 修正終了
        // smjCheckBox.removeAll();
        // mjCheckBox.removeAll();
        // mnCheckBox.removeAll();
        // stCheckBox.removeAll();
        // usCheckBox.removeAll();
        // diCheckBox.removeAll();
        // dtCheckBox.removeAll();
        // powerfailCheckBox.removeAll();
        // commTrblCheckBox.removeAll();
        // reTestCheckBox.removeAll();
        // storageDischargeCheckBox.removeAll();
        // storageChargeCheckBox.removeAll();
        // engTrblCheckBox.removeAll();
        // engOpeCheckBox.removeAll();
        // lostJudgeCheckBox.removeAll();
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンテキストポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   コンテキストポップアップメニュー
     */
    private BasePopupMenu getPopupMenu() {
        // IV-V1-2-1 削除開始
        // if (popupMenu  == null) {
        //     removeMenuItm = new BaseMenuItem("削除");
        //     removeMenuItm.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             removeAreaSetupInfo();
        //         }
        //     });
        //     popupMenu = new BasePopupMenu();
        //     popupMenu.add(removeMenuItm);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return popupMenu;
        return null;
    }

    /**
     * <p>[概 要] ダイアログを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dialogMessageId   </p>
     * @param dialogMessageType メッセージタイプ
     * @param dialogMessage     ダイアログ表示メッセージ
     * @param buttonKind        ボタン種別
     * @return  ダイアログ
     */
    private BaseDialog getDialog(String    dialogMessageId,
                                  int       dialogMessageType,
                                  int       buttonKind,
                                  String[]  dialogMessage) {
        // IV-V1-2-1 削除開始
        // //ダイアログの取得
        // BaseDialog commonDialog = BaseDialog.createDialog(this,
        //                                                   this.getTitle(),
        //                                                   null,
        //                                                   buttonKind,
        //                                                   dialogMessageType,
        //                                                   dialogMessageId,
        //                                                   dialogMessage
        //                                                   );
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return commonDialog;
        return null;
    }

    /**
     * <p>[概 要] エリア設定テーブルにエリアを追加する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void addAreaSetupTable() {
        // IV-V1-2-1 削除開始
        // SetupMonitorAreaCustTermBO bo = new SetupMonitorAreaCustTermBO();
        //
        // //ブロック支店
        // bo.setSitenNm(areaComboBox.getSelectedItem().toString());
        // bo.setSitenCd(Integer.parseInt(areaComboBox.getSelectedCode().toString()));
        //
        // //県域支店
        // if (prefectureComboBox.getSelectedCode() != null) {
        //     bo.setEigyoNm(prefectureComboBox.getSelectedItem().toString());
        //     bo.setEigyoCd(Integer.parseInt(prefectureComboBox.getSelectedCode().toString()));
        // } else {
        //     bo.setEigyoNm("");
        //     bo.setEigyoCd(0);
        // }
        // サービスセンタ
        // if (scComboBox.getSelectedCode() != null) {
        //     bo.setScNm(scComboBox.getSelectedItem().toString());
        //     bo.setScCd(Integer.parseInt(scComboBox.getSelectedCode().toString()));
        // } else {
        //     bo.setScNm("");
        //     bo.setScCd(0);
        // }
        // //ビル
        // if (bilComboBox.getSelectedCode() != null) {
        //     bo.setBillNm(bilComboBox.getSelectedItem().toString());
        //     bo.setBillId(bilComboBox.getSelectedCode().substring(1));
        //     bo.setBlRank(bilComboBox.getSelectedCode().substring(0, 1));
        // } else {
        //     bo.setBlRank("");
        //     bo.setBillNm("");
        //     bo.setBillId("0");
        // }
        //
        // // コンパレータを設定
        // // CWK2-0284SI4修正開始
//      //   areaSetupTable.setComparator(new DataCompare());
        // getVisibleAreaTable().setComparator(new DataCompare());
        // // CWK2-0284SI4 修正終了
        //
        // //エリアテーブルに行をソートしながら追加する
        // // CWK2-0284SI4 修正開始
//      //   areaSetupTable.compareAdditionTableRowGroup(makeGroup(bo, 2));
        // getVisibleAreaTable().compareAdditionTableRowGroup(makeGroup(bo, 2));
        // // CWK2-0284SI4 修正終了
        //
        // //登録ボタンを活性化する
        // entryButton.setEnabled(true);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ビジネスオブジェクト内のエリア、県域、サービスセンタ、ビルコンボボックスの情報を追加チェック用に編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビジネスオブジェクト
     */
    private SetupMonitorAreaCustTermBO editComboForRepeatAreaSetupTable() {
        // IV-V1-2-1 削除開始
        // SetupMonitorAreaCustTermBO editBo = new SetupMonitorAreaCustTermBO();
        //
        // //エリアコンボボックスに値をセット
        // editBo.setSitenCd(Integer.parseInt(areaComboBox.getSelectedCode().toString()));
        //
        // //県域コンボボックスが選択されていない場合、nullが入っているので、"0"をセットする(nullポインタエラー避け)
        // if (prefectureComboBox.getSelectedCode() == null) {
        //     editBo.setEigyoCd(0);
        // } else {
        //     editBo.setEigyoCd(Integer.parseInt(prefectureComboBox.getSelectedCode()));
        // }
        //
        // //サービスセンタコンボボックスが選択されていない場合、nullが入っているので、"0"をセットする(nullポインタエラー避け)
        // if (scComboBox.getSelectedCode() == null) {
        //     editBo.setScCd(0);
        // } else {
        //     editBo.setScCd(Integer.parseInt(scComboBox.getSelectedCode()));
        // }
        //
        // //ビルセンタコンボボックスが選択されていない場合、nullが入っているので、"0"をセットする(nullポインタエラー避け)
        // if (bilComboBox.getSelectedCode() == null) {
        //     editBo.setBillId("0");
        // } else {
        //     editBo.setBillId(bilComboBox.getSelectedCode().substring(1));
        // }
        // IV-V1-2-1 削除終了 
        // IV-V1-2-1 変更行
        // return editBo;
        return null;
    }

    /**
     * <p>[概 要] 追加する行がエリア設定テーブルに存在するかどうかチェック処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param   addData  追加データ
     * @return  追加する行がエリア設定テーブルに存在するかどうかをチェックするフラグ
     */
    private boolean checkRepeatAreaSetupTable(SetupMonitorAreaCustTermBO addData) {
        // IV-V1-2-1 削除開始
        // boolean retCode    = true;   //リターンコード
        //
        // //エリアテーブルからデータソースを取得
        // //CWK2-0284SI4 修正開始
//      //   BaseTableDataModel tableDataModel = (BaseTableDataModel) areaSetupTable.getDataSource();
        // BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleAreaTable().getDataSource();
        // //CWK2-0284SI4 修正終了
        //
        // //編集処理
        // int numRows = tableDataModel.getNumRows();
        // for (int i = 1; i < numRows; i++) {
        //     //テーブルの詳細テーブル行を1件取得する。
        //     IBaseTableRow tableRow = tableDataModel.getTableRow(i);
        //     IBaseTableRowGroup group = tableRow.getTableRowGroup();
        //
        //     //同一のレコードが存在する場合、追加を行わない
        //     if (Integer.parseInt(group.getTableRow(0).getValueAt(4).toString()) == addData.getSitenCd()
        //          && Integer.parseInt(group.getTableRow(0).getValueAt(5).toString()) == addData.getEigyoCd()
        //          && Integer.parseInt(group.getTableRow(0).getValueAt(6).toString()) == addData.getScCd()
        //          && (group.getTableRow(0).getValueAt(7).toString().trim()).equals(addData.getBillId().toString())) {
        //         retCode =  false;
        //     }
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return retCode;
        return false;
    }

    /**
     * <p>[概 要] エリア設定コンボボックスの値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  areaComboDetail  エリアコンボボックス詳細行
     */
    private void setAreaComboBoxItem(List areaComboDetail) {
        // IV-V1-2-1 削除開始
        // //エリアコンボボックスをクリアする
        // areaComboBox.removeAllItems();
        //
        // //エリアコンボボックスを活性化する
        // areaComboBox.setEnabled(true);
        // //県域,サービスセンタ,ビルを非活性にする
        // prefectureComboBox.setEnabled(false);
        // scComboBox.setEnabled(false);
        // bilComboBox.setEnabled(false);
        //
        // //1行目に表示する空行を設定
        // BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
        // areaComboBox.addBaseComboBoxItem(comboItem1);
        // for (int i = 0; i < areaComboDetail.size(); i++) {
        //  //コンボボックスにセットするエリアを1件取得
        //  SetupMonitorAreaCustTermBO detail = (SetupMonitorAreaCustTermBO)areaComboDetail.get(i);
        //  //コンボボックスにエリアをセットする
        //  BaseComboBoxItem comboItem = new BaseComboBoxItem(detail.getSitenNm(), Integer.toString(detail.getSitenCd()));
        //
        //  areaComboBox.addBaseComboBoxItem(comboItem);
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 県域コンボボックスにアイテムを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  eigyoComboDetail  エリアコンボボックス詳細行
     */
    private void setPrefectureComboBoxItem(List eigyoComboDetail) {
        // IV-V1-2-1 削除開始
        // //県域コンボボックスをクリアする
        // prefectureComboBox.removeAllItems();
        // //県域コンボボックスを活性化する
        // prefectureComboBox.setEnabled(true);
        //
        // //1行目に表示する空行を設定
        // BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
        // prefectureComboBox.addBaseComboBoxItem(comboItem1);
        // for (int i = 0; i < eigyoComboDetail.size(); i++) {
        //     //コンボボックスにセットするエリアを1件取得
        //     SetupMonitorAreaCustTermBO detail = (SetupMonitorAreaCustTermBO)eigyoComboDetail.get(i);
        //     //コンボボックスにエリアをセットする
        //     BaseComboBoxItem comboItem
        //         = new BaseComboBoxItem(detail.getEigyoNm(), Integer.toString(detail.getEigyoCd()));
        //
        //     prefectureComboBox.addBaseComboBoxItem(comboItem);
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] サービスセンターコンボボックスにアイテムを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param scComboDetail サービスセンタコンボボックス詳細行
     */
    private void setScComboboxItem(List scComboDetail) {
        // IV-V1-2-1 削除開始
        // //サービスセンタコンボボックスをクリアする
        // scComboBox.removeAllItems();
        // //サービスセンタコンボボックスを活性化にする
        // scComboBox.setEnabled(true);
        //
        // //1行目に表示する空行を設定
        // BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
        // scComboBox.addBaseComboBoxItem(comboItem1);
        // for (int i = 0; i < scComboDetail.size(); i++) {
        //     //コンボボックスにセットするエリアを1件取得
        //     SetupMonitorAreaCustTermBO detail = (SetupMonitorAreaCustTermBO)scComboDetail.get(i);
        //     //コンボボックスにエリアをセットする
        //     BaseComboBoxItem comboItem
        //         = new BaseComboBoxItem(detail.getScNm(), Integer.toString(detail.getScCd()));
        //
        //     scComboBox.addBaseComboBoxItem(comboItem);
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ビルコンボボックスにアイテムを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilComboDetail ビルコンボボックス詳細行
     */
    private void setBilComboboxItem(List bilComboDetail) {
        // IV-V1-2-1 削除開始
        // //ビルコンボボックスをクリアする
        // bilComboBox.removeAllItems();
        // //ビルコンボボックスを活性化する
        // bilComboBox.setEnabled(true);
        //
        // //はじめに表示する空行を設定
        // BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
        // bilComboBox.addBaseComboBoxItem(comboItem1);
        // for (int i = 0; i < bilComboDetail.size(); i++) {
        //     //コンボボックスにセットするエリアを1件取得
        //     SetupMonitorAreaCustTermBO detail = (SetupMonitorAreaCustTermBO)bilComboDetail.get(i);
        //     //コンボボックスにエリアをセットする
        //     BaseComboBoxItem comboItem
        //         = new BaseComboBoxItem(detail.getBillNm(), detail.getBlRank() + detail.getBillId());
        //     bilComboBox.addBaseComboBoxItem(comboItem);
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ビル検索画面呼び出しメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void openBillSearchScreen() {
        // IV-V1-2-1 削除開始
        // if (MHH.isDebug()) {
        //     MHH.debug("ビル検索画面開始");
        // }
        // // CWK2-0127MA 追加開始
        // // ビル検索画面が表示不可能な場合
        // if (!isShowChildFrame()) {
        //     return;
        // }
        // // CWK2-0127MA 追加終了
        // // CWK2-0127MA 修正開始
//      //   BilSrchCL frame = new BilSrchCL(this);
        // blSrchCL = new BilSrchCL(this);
        // // CWK2-0127MA 修正終了
        // BilSrchCP parameters = new BilSrchCP();
        //
        // //選択数判別フラグを設定
        // parameters.setChoiceSelectedFlg(BilSrchCP.SELECTION_MODE_MULTI);
        // //業拡判断フラグを設定
        // parameters.setGyokakuFlg(BilSrchCP.GYOKAKU_MODE_OFF);
        // //東西OPC判別フラグ
        // parameters.setWeOpcFlg(0);
        // // CWK2-0127MA 修正開始
//      //   frame.setVisible(true);
//      //   frame.receiveParentParameter(parameters);
//      //   frame.displayBilSrch();
        // blSrchCL.setVisible(true);
        // blSrchCL.receiveParentParameter(parameters);
        // blSrchCL.displayBilSrch();
        // // CWK2-0127MA 修正終了
        //
        // //CWK2-0045SI4 修正開始
        // //配信接続要求機能にビル検索画面オブジェクトを登録
        // // CWK2-0127MA 修正開始
//      //   PublishingConnect.getInstance().addDispMonitorSetupSttnCustTermChildCL(frame);
        // PublishingConnect.getInstance().addDispMonitorSetupSttnCustTermChildCL(blSrchCL);
        // // CWK2-0127MA 修正終了
        // //ビル検索画面生成有無フラグを立てる。
        // isExistsFlg = true;
        // //CWK2-0045SI4 修正終了
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ビル検索画面終了時に呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelivList ビル検索画面からの戻り値
     */
    public void bilSrchCallBack(List newDelivList) {
        // IV-V1-2-1 削除開始      
        // if (MHH.isDebug()) {
        //     MHH.debug("ビル検索画面終了");
        // }
        //
        // if (newDelivList.size() != 0) {
        //
        //     //行グループ作成用のビジネスオブジェクトを作成
        //     SetupMonitorAreaCustTermBO resMessage = new SetupMonitorAreaCustTermBO();
        //
        //     Iterator delivItr = newDelivList.iterator();
        //     while (delivItr.hasNext()) {
        //         BilDataCP bilDataCp = (BilDataCP)delivItr.next();
        //
        //         resMessage.setSitenCd(bilDataCp.getSitenCd()); //ブロック支店CD
        //         resMessage.setEigyoCd(bilDataCp.getEigyoCd()); //県域支店CD
        //         resMessage.setScCd(bilDataCp.getScCd());       //サービスセンタCD
        //         resMessage.setBillId(bilDataCp.getBillId());   //ビルID
        //
        //         if (bilDataCp.getSitenNm() == null) {              //ブロック支店名称
        //             resMessage.setSitenNm("？？？？？");
        //         } else {
        //             resMessage.setSitenNm(bilDataCp.getSitenNm());
        //         }
        //
        //         if (bilDataCp.getEigyoNm() == null) {              //県域支店名称
        //             resMessage.setEigyoNm("？？？？？");
        //         } else {
        //             resMessage.setEigyoNm(bilDataCp.getEigyoNm());
        //         }
        //
        //         if (bilDataCp.getScNm() == null) {                 //サービスセンタ名称
        //             resMessage.setScNm("？？？？？？？？？？");
        //         } else {
        //             resMessage.setScNm(bilDataCp.getScNm());
        //         }
        //
        //         if (bilDataCp.getBillNm() == null) {                //ビル名称
        //             resMessage.setBillNm("？？？？？？？？？？？？");
        //         } else {
        //             resMessage.setBillNm(bilDataCp.getBillNm());
        //         }
        //
        //         if (bilDataCp.getBillRankName() == null) {
        //             //ビルランクがnullの場合、'　'（全角スペース）をセットする
        //             resMessage.setBlRank("　");
        //         } else {
        //             //ビルランクを設定
        //             resMessage.setBlRank(bilDataCp.getBillRankName());
        //         }
        //
        //         //エリアビルの重複をチェック
        //         if (checkRepeatAreaSetupTable(resMessage)) {
        //             // コンパレータを設定
        //             // CWK2-0284SI4 修正開始
//      //               areaSetupTable.setComparator(new DataCompare());
        //             getVisibleAreaTable().setComparator(new DataCompare());
        //             // CWK2-0284SI4 修正終了
        //
        //             //エリアテーブルに行をソートしながら追加する
        //             // CWK2-0284SI4 修正開始
//      //              areaSetupTable.compareAdditionTableRowGroup(makeGroup(resMessage, 2));
        //             getVisibleAreaTable().compareAdditionTableRowGroup(makeGroup(resMessage, 2));
        //             // CWK2-0284SI4 修正終了
        //         }
        //     }
        //
        //     entryButton.setEnabled(true);
        //
        //     if (MHH.isDebug()) {
        //         //CWK2-0045SI4 修正開始
//      //           MHH.debug("ピンポイント端末設定表示画面端末グループ名称取得処理要求電文" + reqMessage.toString());
        //         MHH.debug("監視区域設定(お客様端末)表示画面区域情報取得処理要求電文" + reqMessage.toString());
        //         //CWK2-0045SI4 修正終了
        //     }
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 警報種別設定の初期表示情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    detail 警報種別設定詳細行
     */
    private void setAlarmSbtInfomation(List detail) {
        // IV-V1-2-1 削除開始
        // for (int i = 0; i < detail.size(); i++) {
        //     int alarmSbt = Integer.parseInt(detail.get(i).toString());
        //     switch (alarmSbt) {
        //     case KeihouSbtCdConstants.SMJ:
        //         smjCheckBox.setSelected(true);
        //         break;
        //     case KeihouSbtCdConstants.MJ:
        //         mjCheckBox.setSelected(true);
        //         break;
        //     case KeihouSbtCdConstants.MN:
        //         mnCheckBox.setSelected(true);
        //         break;
        //     case KeihouSbtCdConstants.ST:
        //         stCheckBox.setSelected(true);
        //         break;
        //     case KeihouSbtCdConstants.US:
        //         usCheckBox.setSelected(true);
        //         break;
        //     case KeihouSbtCdConstants.DI:
        //         diCheckBox.setSelected(true);
        //         break;
        //     case KeihouSbtCdConstants.DT:
        //         dtCheckBox.setSelected(true);
        //         break;
        //     case KeihouSbtCdConstants.POWER_FAILURE:
        //         powerfailCheckBox.setSelected(true);
        //         break;
        //     case KeihouSbtCdConstants.COMM_TROUBLE:
        //         commTrblCheckBox.setSelected(true);
        //         break;
        //     case KeihouSbtCdConstants.RE_TESTING:
        //         reTestCheckBox.setSelected(true);
        //         break;
        //     default:
        //         break;
        //     }
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 端子種別設定の初期表示情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    detail 警報種別設定詳細行
     */
    private void setTikiSbtInfomation(List detail) {
        // IV-V1-2-1 削除開始
        // for (int i = 0; i < detail.size(); i++) {
        //     int alarmSbt = Integer.parseInt(detail.get(i).toString());
        //     switch (alarmSbt) {
        //     case TikiTansiSbtCdConstants.BATTERY_DISCHARGE:     //蓄電池放電
        //         storageDischargeCheckBox.setSelected(true);
        //         break;
        //     case TikiTansiSbtCdConstants.BATTERY_CHARGE:        //蓄電池充電
        //         storageChargeCheckBox.setSelected(true);
        //         break;
        //     case TikiTansiSbtCdConstants.ENGINE_TROUBLE:        //エンジン故障
        //         engTrblCheckBox.setSelected(true);
        //         break;
        //     case TikiTansiSbtCdConstants.ENGINE_OPERATION:      //エンジン運転
        //         engOpeCheckBox.setSelected(true);
        //         break;
        //     case TikiTansiSbtCdConstants.REKKA_TEST:            //劣化判定試験
        //         lostJudgeCheckBox.setSelected(true);
        //         break;
        //     default:
        //         break;
        //     }
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] エリア設定情報の削除処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void removeAreaSetupInfo() {
        // IV-V1-2-1 削除開始
        // //現在選択行のレコードを削除する
        // //CWK2-0284SI4 修正開始
//      //   areaSetupTable.removeTableRowGroup
//      //        ((IBaseTableRowGroup)areaSetupTable.getSelectedTableRowGroup().get(0));
        // getVisibleAreaTable().removeTableRowGroup
        //     ((IBaseTableRowGroup)getVisibleAreaTable().getSelectedTableRowGroup().get(0));
        // //CWK2-0284SI4 修正終了
        //
        // //エリアテーブルからデータソースを取得
        // //CWK2-0284SI4 修正開始
//      //   BaseTableDataModel tableDataModel = (BaseTableDataModel) areaSetupTable.getDataSource();
        // BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleAreaTable().getDataSource();
        // //CWK2-0284SI4 修正終了
        //
        // //削除後のエリアテーブルの件数取得
        // int numRows = tableDataModel.getNumRows();
        //
        // //取得したデータを破棄
        // tableDataModel.dispose();
        //
        // //エリアテーブル内のデータが０件になったら登録ボタンを非活性化する
        // if (numRows > 1) {
        //     entryButton.setEnabled(true);
        // } else {
        //     entryButton.setEnabled(false);
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] チェックボックスを非活性にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  tableType  テーブル種別
     * @param  enableFlag 活性、非活性フラグ
     * @param  dispatch イベントディスパッチスレッドで起動する場合はtrue
     */
// CWK2-0284SI4 修正開始
//    private void setCheckBoxEnabled(int tableType, boolean enableFlag) {
    private void setCheckBoxEnabled(int tableType, boolean enableFlag, boolean dispatch) {
        // IV-V1-2-1 削除開始      
        // final BaseTable table;
// CWK2-0284SI4 修正終了
        // BaseTableDataModel tableDataModel = null;
        // if (tableType == SetteiCdConstants.BUILDING) {
        //     // ビルテーブルからデータソースを取得
        //     // CWK2-0284SI4 修正開始
//      //       tableDataModel = (BaseTableDataModel) bilSetupTable.getDataSource();
        //     table = getVisibleBilTable();
        //     tableDataModel = (BaseTableDataModel)table.getDataSource();
        //     // CWK2-0284SI4 修正終了
        // } else {
        //     // 設備テーブルからデータソースを取得
        //     // CWK2-0284SI4 修正開始
//      //       tableDataModel = (BaseTableDataModel) equipSetupTable.getDataSource();
        //     table = getVisibleEquipTable();
        //     tableDataModel = (BaseTableDataModel)table.getDataSource();
        //     // CWK2-0284SI4 修正終了
        // }
        //
        // //選択チェックボックスを非活性にする
        // int numRows = tableDataModel.getNumRows();
        // for (int i = 1; i < numRows; i++) {
        //     //テーブルの詳細テーブル行を1件取得する。
        //     IBaseTableRow tableRow = tableDataModel.getTableRow(i);
        //     IBaseTableRowGroup group = tableRow.getTableRowGroup();
        //     // CWK2-0284SI4 修正開始
//      //       BaseCheckBox cBox = new BaseCheckBox();
//      //       cBox = (BaseCheckBox)group.getTableRow(0).getValueAt(0);
//      //       cBox.setEnabled(enableFlag);
//      //       cBox.setVisible(true);
//      //       group.getTableRow(0).setValueAt(cBox, 0);
        //     BaseCheckBox cBox = (BaseCheckBox)group.getTableRow(0).getValueAt(0);
        //     cBox.setEnabled(enableFlag);
        //     // CWK2-0284SI4 修正終了
        // }
        // CWK2-0284SI4 修正開始
//      //   if (tableType == SetteiCdConstants.BUILDING) {
//      //       // ビルテーブルからデータソースを取得
//      //       bilSetupTable.setVisible(true);
//      //       bilSetupTable.repaint();
//      //   } else {
//      //       // 設備テーブルからデータソースを取得
//      //       equipSetupTable.setVisible(true);
//      //       equipSetupTable.repaint();
//      //   }
        // if (dispatch) {
        //     table.setVisible(true);
        //     table.repaint();
        // } else {
        //     try {
        //         SwingUtilities.invokeAndWait(new Runnable () {
        //             public void run() {
        //                 table.setVisible(true);
        //                 table.repaint();
        //             }
        //         });
        //     } catch (InterruptedException e) {
        //         // 対応する必要はありません
        //     } catch (InvocationTargetException e) {
        //         // 対応する必要はありません
        //     }
        // }
        // // CWK2-0284SI4 修正終了
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンボボックスを非活性にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setDisableCombobox() {
        // IV-V1-2-1 削除開始
        // prefectureComboBox.setEnabled(false);
        // scComboBox.setEnabled(false);
        // bilComboBox.setEnabled(false);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 登録チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  boolean
     */
    private boolean checkEntrySetupMonitorArea() {
        // IV-V1-2-1 削除開始
        // //チェック結果
        // boolean result = true;
        // //激甚判定
        // int operation = TermManageUtil.getUpdOperation(UserDivCdConstants.CUSTOMER_USER);
        // if (operation == NullValueConstants.INT_NULL) {
        //    dialog = getDialog("CB12008",
        //            DialogConstants.MESSAGE_KIND_WARNING,
        //            DialogConstants.BUTTON_KIND_OK,
        //            null);
        //    dialog.showDialog();
        //    return false;
        // }
        // // 運用状態フラグの設定
        // operationFlg = (operation == GekijinFlgConstants.SEVERE_OPERATION ? true : false);
        //
        // //ビル設定、設備設定で全ビル、全設備以外が設定されている場合
        // //1つ以上チェックがされているかどうかチェック
        //
        // //ビルテーブルの選択をチェック
        // if (!checkSelectedAsstManageCo(0)) {
        //     //ビルの「選択」に１つもチェックが入っていない場合
        //     String[] putMessage = {"ビル資産"};
        //     dialog = getDialog("CB12002",
        //            DialogConstants.MESSAGE_KIND_WARNING,
        //            DialogConstants.BUTTON_KIND_OK,
        //            putMessage);
        //     dialog.showDialog();
        //    return false;
        // }
        // //設備テーブルの選択をチェック
        // if (!checkSelectedAsstManageCo(1)) {
        //     //設備の「選択」に１つもチェックが入っていない場合
        //     String[] putMessage = {"設備資産"};
        //     dialog = getDialog("CB12002",
        //            DialogConstants.MESSAGE_KIND_WARNING,
        //            DialogConstants.BUTTON_KIND_OK,
        //            putMessage);
        //     dialog.showDialog();
        //     return false;
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return result;
        return false;
    }

    /**
     * <p>[概 要] ビルテーブル,設備テーブルのチェックボックスが選択されているかをチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param   tableType テーブルタイプ
     * @return  チェックボックスが選択されているかを示すフラグ
     */
    private boolean checkSelectedAsstManageCo(int tableType) {
        // IV-V1-2-1 削除開始
        // boolean result = false;
        //
        // //全ビル、全設備、業拡の場合、チェックしない
        // if ((tableType == 0 && allBillRadioButton.isSelected())
        //         || (tableType == 0 && gyokakuRadioButton.isSelected())) {
        //     return true;
        // } else if (tableType == 1 && allequipRadioButton.isSelected()) {
        //     return true;
        // }
        //
        // BaseTableDataModel tableDataModel = null;
        // if (tableType == 0) {
        //     // ビルテーブルからデータソースを取得
        //     // CWK2-0284SI4 修正開始
//      //       tableDataModel = (BaseTableDataModel) bilSetupTable.getDataSource();
        //     tableDataModel = (BaseTableDataModel) getVisibleBilTable().getDataSource();
        //     // CWK2-0284SI4 修正終了
        // } else {
        //     // 設備テーブルからデータソースを取得
        //     // CWK2-0284SI4 修正開始
//      //       tableDataModel = (BaseTableDataModel) equipSetupTable.getDataSource();
        //     tableDataModel = (BaseTableDataModel) getVisibleEquipTable().getDataSource();
        //     // CWK2-0284SI4 修正終了
        // }
        //
        // //選択チェックを行う
        // int numRows = tableDataModel.getNumRows();
        // for (int i = 1; i < numRows; i++) {
        //     //テーブルの詳細テーブル行を1件取得する。
        //     IBaseTableRow tableRow = tableDataModel.getTableRow(i);
        //     IBaseTableRowGroup group = tableRow.getTableRowGroup();
        //     BaseCheckBox cBox = new BaseCheckBox();
        //     cBox = (BaseCheckBox)group.getTableRow(0).getValueAt(0);
        //
        //     //チェックボックスがONだったら、リターン
        //     if (cBox.isSelected()) {
        //         return true;
        //     }
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return result;
        return false;
    }

    /**
     * <p>[概 要] エリア情報の重複チェックを行い、登録リストにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void checkAreaRepeat() {
        // IV-V1-2-1 削除開始
        // //お客様用監視区域設定登録用リストを初期化する
        // entryCustList = new ArrayList();
        //
        // //エリアテーブルからデータソースを取得
        // //CWK2-0284SI4 修正開始
//      //   BaseTableDataModel tableDataModel = (BaseTableDataModel) areaSetupTable.getDataSource();
        // BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleAreaTable().getDataSource();
        // //CWK2-0284SI4 修正終了
        //
        // //選択チェックボックスを非活性にする
        // int numRows = tableDataModel.getNumRows();
        //
        // //エリアテーブルにレコードがない場合、チェック終了
        // if (tableDataModel.getNumRows() < 2) {
        //     return;
        // }
        // //1行目を無条件に登録用リストに追加
        // IBaseTableRow tableRow = tableDataModel.getTableRow(1);
        // IBaseTableRowGroup group = tableRow.getTableRowGroup();
        // entryCustList.add(setBoForEntryCustMonitorArea(group));
        //
        // //登録したレコードを前レコードとして保存
        // IBaseTableRowGroup group1 = group;
        //
        // //重複をチェックする
        // for (int j = 1; j < numRows; j++) {
        //     //テーブルの詳細テーブル行を1件取得する。
        //     IBaseTableRow tableRow2 = tableDataModel.getTableRow(j);
        //     IBaseTableRowGroup group2 = tableRow2.getTableRowGroup();
        //
        //     //ブロック支店が重複していない場合、登録用リストに追加
        //     if (!group1.getTableRow(0).getValueAt(4).toString().trim()
        //             .equals(group2.getTableRow(0).getValueAt(4).toString().trim())) {
        //         //登録用リストに追加
        //         entryCustList.add(setBoForEntryCustMonitorArea(group2));
        //         //登録したレコードを前レコードとして保存
        //         group1 = group2;
        //     } else if (!group1.getTableRow(0).getValueAt(5).equals("0")) {
        //         //前レコードの県域支店CDが0でない場合
        //         if (!group1.getTableRow(0).getValueAt(5).toString().trim()
        //                 .equals(group2.getTableRow(0).getValueAt(5).toString().trim())) {
        //             //登録用リストに追加
        //             entryCustList.add(setBoForEntryCustMonitorArea(group2));
        //             //登録したレコードを前レコードとして保存
        //             group1 = group2;
        //
        //         } else if (!group1.getTableRow(0).getValueAt(6).equals("0")) {
        //             //前レコードのサービスセンタCDが0でない場合
        //             if (!group1.getTableRow(0).getValueAt(6).toString().trim()
        //                     .equals(group2.getTableRow(0).getValueAt(6).toString().trim())) {
        //                 //登録用リストに追加
        //                 entryCustList.add(setBoForEntryCustMonitorArea(group2));
        //                 //登録したレコードを前レコードとして保存
        //                 group1 = group2;
        //             } else if (!group1.getTableRow(0).getValueAt(7).equals("0")) {
        //                 // 前レコードのビルIDが0でない場合
        //                 if (!group1.getTableRow(0).getValueAt(7).toString().trim()
        //                         .equals(group2.getTableRow(0).getValueAt(7).toString().trim())) {
        //                     //登録用リストに追加
        //                     entryCustList.add(setBoForEntryCustMonitorArea(group2));
        //                     //登録したレコードを前レコードとして保存
        //                     group1 = group2;
        //                 }
        //             }
        //         }
        //     }
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] お客様用監視区域設定登録用リストに追加するビジネスオブジェクト型の行を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    group                      行グループ
     * @return   ビジネスオブジェクト
     */
    private SetupMonitorAreaCustTermBO setBoForEntryCustMonitorArea(IBaseTableRowGroup group) {
        // IV-V1-2-1 削除開始
        // SetupMonitorAreaCustTermBO bo = new SetupMonitorAreaCustTermBO();
        // //ブロック支店CDをセット
        // bo.setSitenCd(Integer.parseInt(group.getTableRow(0).getValueAt(4).toString()));
        // //県域支店CDをセット
        // bo.setEigyoCd(Integer.parseInt(group.getTableRow(0).getValueAt(5).toString()));
        // //サービスセンタCDをセット
        // bo.setScCd(Integer.parseInt(group.getTableRow(0).getValueAt(6).toString()));
        // //ビルIDをセット
        // bo.setBillId(group.getTableRow(0).getValueAt(7).toString());
        // //設定状況CDをセット
        //
        // //県域支店CDが0の場合、ブロック支店までをセット
        // if (group.getTableRow(0).getValueAt(5).toString().trim().equals("0")) {
        //     bo.setSetteiCd(SetteiCdConstants.BLOC);
        // } else if (group.getTableRow(0).getValueAt(6).toString().trim().equals("0")) {
        //     //サービスセンタCDが0の場合、県域支店までをセット
        //     bo.setSetteiCd(SetteiCdConstants.REGION);
        // } else if (group.getTableRow(0).getValueAt(7).toString().trim().equals("0")) {
        //     //ビルIDが0の場合、サービスセンタCD支店までをセット
        //     bo.setSetteiCd(SetteiCdConstants.SC);
        // } else {
        //     //ビルをセット
        //     bo.setSetteiCd(SetteiCdConstants.BUILDING);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return bo;
        return null;
    }

    /**
     * <p>[概 要] 登録情報編集処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void editEntryInfomation() {
        // IV-V1-2-1 削除開始
        // //ビルテーブル編集処理
        // bilColList = editSelectedAsstManageCo(SetteiCdConstants.BUILDING);
        // //設備テーブル編集処理
        // equipColList = editSelectedAsstManageCo(SetteiCdConstants.EQUIPMENT);
        //
        // //警報種別設定編集処理
        // editAlarmSbt();
        // //端子種別設定編集処理
        // editTikiSbt();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ビルテーブル、設備テーブルを登録用に編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param   tableType テーブルタイプ
     * @return  登録用リストコレクション
     */
    private List editSelectedAsstManageCo(int tableType) {
        // IV-V1-2-1 削除開始
        // SetupMonitorAreaCustTermBO bo = null;
        // List list = new ArrayList();
        //
        // //全ビル、全資産の場合、全ビルを登録
        // if ((tableType == SetteiCdConstants.BUILDING && allBillRadioButton.isSelected()
        //       || tableType == SetteiCdConstants.EQUIPMENT && allequipRadioButton.isSelected())
        //        ) {
        //    bo = new SetupMonitorAreaCustTermBO();
        //    //全ビルを登録
        //    bo.setSisnkaiCd(0);
        //    bo.setSetteiCd(SetteiCdConstants.ALL);
        //    list.add(bo);
        // 
       // } else if ((tableType == SetteiCdConstants.BUILDING && gyokakuRadioButton.isSelected())) {
        //
        //    bo = new SetupMonitorAreaCustTermBO();
        //    //業拡有りビルを登録
        //    bo.setSisnkaiCd(0);
        //    bo.setSetteiCd(SetteiCdConstants.EXBIZ_EQUIP_ON);
        //    list.add(bo);
        //
       // } else {
        //    BaseTableDataModel tableDataModel = null;
        //    if (tableType == SetteiCdConstants.BUILDING) {
        //        // ビルテーブルからデータソースを取得
        //        // CWK2-0284SI4 修正開始
//      //          tableDataModel = (BaseTableDataModel) bilSetupTable.getDataSource();
        //        tableDataModel = (BaseTableDataModel) getVisibleBilTable().getDataSource();
        //        // CWK2-0284SI4 修正終了
        //    } else {
        //        // 設備テーブルからデータソースを取得
        //        // CWK2-0284SI4 修正開始
//      //          tableDataModel = (BaseTableDataModel) equipSetupTable.getDataSource();
        //        tableDataModel = (BaseTableDataModel) getVisibleEquipTable().getDataSource();
        //        // CWK2-0284SI4 修正終了
        //    }
        //
        //    //編集処理
        //    int numRows = tableDataModel.getNumRows();
        //    for (int i = 1; i < numRows; i++) {
        //        //テーブルの詳細テーブル行を1件取得する。
        //        IBaseTableRow tableRow = tableDataModel.getTableRow(i);
        //        IBaseTableRowGroup group = tableRow.getTableRowGroup();
        //        BaseCheckBox cBox = new BaseCheckBox();
        //        cBox = (BaseCheckBox)group.getTableRow(0).getValueAt(0);
        //        //選択がONの場合のみ登録用リストに登録する
        //        if (cBox.isSelected()) {
        //            bo = new SetupMonitorAreaCustTermBO();
        //            bo.setSisnkaiCd(Integer.parseInt(group.getTableRow(0).getValueAt(3).toString()));
        //            bo.setSetteiCd(SetteiCdConstants.INDIVIDUAL);
        //            list.add(bo);
        //        }
        //    }
       // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
       // return list;
        return null;
    }

    /**
     * <p>[概 要] 警報種別設定を登録用リストに編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void editAlarmSbt() {
        // IV-V1-2-1 削除開始
        // ararmSbtList = new ArrayList();
        // SetupMonitorAreaCustTermBO bo = new SetupMonitorAreaCustTermBO();
        // if (smjCheckBox.isSelected()) {
        //     bo.setKeihousbtCd(KeihouSbtCdConstants.SMJ);
        //     ararmSbtList.add(bo);
        // }
        // if (mjCheckBox.isSelected()) {
        //     bo = new SetupMonitorAreaCustTermBO();
        //     bo.setKeihousbtCd(KeihouSbtCdConstants.MJ);
        //     ararmSbtList.add(bo);
        // }
        // if (mnCheckBox.isSelected()) {
        //     bo = new SetupMonitorAreaCustTermBO();
        //     bo.setKeihousbtCd(KeihouSbtCdConstants.MN);
        //     ararmSbtList.add(bo);
        // }
        // if (stCheckBox.isSelected()) {
        //     bo = new SetupMonitorAreaCustTermBO();
        //     bo.setKeihousbtCd(KeihouSbtCdConstants.ST);
        //     ararmSbtList.add(bo);
        // }
        // if (usCheckBox.isSelected()) {
        //     bo = new SetupMonitorAreaCustTermBO();
        //     bo.setKeihousbtCd(KeihouSbtCdConstants.US);
        //     ararmSbtList.add(bo);
        // }
        // if (diCheckBox.isSelected()) {
        //     bo = new SetupMonitorAreaCustTermBO();
        //     bo.setKeihousbtCd(KeihouSbtCdConstants.DI);
        //     ararmSbtList.add(bo);
        // }
        // if (dtCheckBox.isSelected()) {
        //     bo = new SetupMonitorAreaCustTermBO();
        //     bo.setKeihousbtCd(KeihouSbtCdConstants.DT);
        //     ararmSbtList.add(bo);
        // }
        // if (powerfailCheckBox.isSelected()) {
        //     bo = new SetupMonitorAreaCustTermBO();
        //     bo.setKeihousbtCd(KeihouSbtCdConstants.POWER_FAILURE);
        //     ararmSbtList.add(bo);
        // }
        // if (commTrblCheckBox.isSelected()) {
        //     bo = new SetupMonitorAreaCustTermBO();
        //     bo.setKeihousbtCd(KeihouSbtCdConstants.COMM_TROUBLE);
        //     ararmSbtList.add(bo);
        // }
        // if (reTestCheckBox.isSelected()) {
        //     bo = new SetupMonitorAreaCustTermBO();
        //     bo.setKeihousbtCd(KeihouSbtCdConstants.RE_TESTING);
        //     ararmSbtList.add(bo);
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 端子種別設定を登録用リストに編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void editTikiSbt() {
        // IV-V1-2-1 削除開始
        // tikiSbtList = new ArrayList();
        // SetupMonitorAreaCustTermBO bo = new SetupMonitorAreaCustTermBO();
        // if (storageDischargeCheckBox.isSelected()) {
        //     bo.setKeihousbtCd(TikiTansiSbtCdConstants.BATTERY_DISCHARGE);
        //     tikiSbtList.add(bo);
        // }
        // if (storageChargeCheckBox.isSelected()) {
        //     bo = new SetupMonitorAreaCustTermBO();
        //     bo.setKeihousbtCd(TikiTansiSbtCdConstants.BATTERY_CHARGE);
        //     tikiSbtList.add(bo);
        // }
        // if (engTrblCheckBox.isSelected()) {
        //     bo = new SetupMonitorAreaCustTermBO();
        //     bo.setKeihousbtCd(TikiTansiSbtCdConstants.ENGINE_TROUBLE);
        //     tikiSbtList.add(bo);
        // }
        // if (engOpeCheckBox.isSelected()) {
        //     bo = new SetupMonitorAreaCustTermBO();
        //     bo.setKeihousbtCd(TikiTansiSbtCdConstants.ENGINE_OPERATION);
        //     tikiSbtList.add(bo);
        // }
        // if (lostJudgeCheckBox.isSelected()) {
        //     bo = new SetupMonitorAreaCustTermBO();
        //     bo.setKeihousbtCd(TikiTansiSbtCdConstants.REKKA_TEST);
        //     tikiSbtList.add(bo);
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面間パラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParam パラメータ
     */
    public void setParameter(TermManageCP newParam) {
        // IV-V1-2-1 削除開始
        // if (parentFrame == null) {
        //     parentFrame = newParam.getFrame();
        //
        //     // 配信接続要求機能に画面オブジェクトを登録
        //     PublishingConnect.getInstance().addDispMonitorSetupSttnCustTermChildCL(this);
        // }
        // param = newParam;
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    answer 押下ボタン情報
     */
    public void receiveDialogAnswer(int answer) {
        // IV-V1-2-1 削除開始
        // //CWK2-0136FC 修正開始
        // //ウィンドウが初期表示かつウィンドウクローズ判定フラグがtrueの場合、ウィンドウを強制クローズする。
        // if (nowFirstOpen && isWindowClose) {
        //     closeActionPerformed();
        // }
        // //CWK2-0136FC 修正終了
        // if (answer == DialogConstants.YES_OPTION && dialogProcessKind == "ent") {
        //     //監視区域設定登録処理を実行
        //     entrySetupMonitorArea();
        //     //OKボタン押下時判定FLGを初期化
        //     dialogProcessKind = null;
        // //OKボタン押下処理
        // } else if (answer == DialogConstants.BUTTON_KIND_OK) {
        //     return;
        // } else {
        //     return;
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 自画面を最前面に移動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0045SI4対応により追加。</p>
     */
    public void toFront() {
        // IV-V1-2-1 削除開始
        // super.toFront();
        //
        // if (isExistsFlg) {
        //     //一度ビル検索画面を生成していた場合、配信接続要求機能から削除する。
        //     PublishingConnect.getInstance().removeDispMonitorSetupSttnCustTermChildCL();
        //     //ビル検索画面生成有無フラグを倒す。
        //     isExistsFlg = false;
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ポップアップを生成するクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $  </p>
     * @author 木下 章子
     * @author 2026/03/23 彭 淮靖 IV-V1-2-1 削除
     */
    private final class PopupTableRowGroup extends BaseTableRowGroup {

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param param パラメータ
         */
        public PopupTableRowGroup(int param) {
            super(param);
        }

        /**
         * <p>[概 要] 行グループにマウスでクリックされたことを通知されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param event マウスイベント
         */
        public void mouseClicked(MouseEvent event) {
            // IV-V1-2-1 削除開始
            // // II-V1-4 変更開始
            // //右クリックが押された場合
            // // if (event.getButton() == MouseEvent.BUTTON3) {
            // if (event.getModifiers() == MouseEvent.BUTTON3_MASK) {
            // // II-V1-4 変更終了
            //     // ポップアップメニューをテーブル上に表示
            //     // CWK2-0284SI4 修正開始
//          //       popupMenu.show(areaSetupTable, event.getX(), event.getY());
            //     popupMenu.show(getVisibleAreaTable(), event.getX(), event.getY());
            //     // CKW2-0284SI4 修正修了
            // }
            // IV-V1-2-1 削除終了
        }
    }

    /**
     * <p>[概 要] テーブルのマウスリスナークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $  </p>
     * @author 木下 章子
     * @author 2026/03/23 彭 淮靖 IV-V1-2-1 削除
     */
    private final class AreaSetupTableMouseListener extends MouseAdapter {

        /**
         * <p>[概 要] コンポーネント上でマウスがクリックされると呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param event
         * @see java.awt.event.MouseListener#mouseClicked(java.awt.event.MouseEvent)
         */
        public void mouseClicked(MouseEvent event) {
            // IV-V1-2-1 削除開始
            // // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、
            // // 列インデックスを取得
            // // CWK2-0284SI4 修正開始
//          //   JCCellPosition cp = areaSetupTable.XYToCell(event.getX(), event.getY());
            // JCCellPosition cp = getVisibleAreaTable().XYToCell(event.getX(), event.getY());
            // // CWK2-0284SI4 修正修了
            // int cpRow = cp.row;
            // int cpColumn = cp.column;
            // if (-999 == cpRow || cpColumn == -999) {
            //     // 全行、及び全列のときは何もしない
            //     return;
            // }
            // // テーブルからデータソースを取得
            // // CWK2-0284SI4 修正開始
//          //   BaseTableDataModel tableDataModel = (BaseTableDataModel) areaSetupTable.getDataSource();
            // BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleAreaTable().getDataSource();
            // // CWK2-0284SI4 修正修了
            //
            // // マウスで選択された行を取得
            // IBaseTableRow tableRow = tableDataModel.getTableRow(cpRow);
            //
            // // 行が所属する行グループを取得
            // IBaseTableRowGroup group = tableRow.getTableRowGroup();
            //
            // if (group != null && group instanceof PopupTableRowGroup) {
            //     if (group.getTableRow(0).getValueAt(0) != null) {
            //         PopupTableRowGroup group2 = (PopupTableRowGroup) group;
            //         // 行グループにマウスでクリックされたことを通知
            //         group2.mouseClicked(event);
            //     }
            // }
            // IV-V1-2-1 削除終了
        }
    }


    /**
     * <p>[概 要] コンパレータインナクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $  </p>
     * @author 木下 章子
     * @author 2026/03/23 彭 淮靖 IV-V1-2-1 削除
     */
    // IV-V1-2-1 削除開始
    // private final class DataCompare implements Comparator {

        /**
         * <p>[概 要] 比較対象行の減算結果を数値で返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param     o1  比較対象の行
         * @param     o2  追加行
         * @return    int 減算結果
         */
        // public int compare(Object o1, Object o2) {
        //     //ブロック支店CDを比較
        //     int comp1 = Integer.parseInt(((BaseTableRowGroup)o1).getTableRow(0).getValueAt(4).toString());
        //     int comp2 = Integer.parseInt(((BaseTableRowGroup)o2).getTableRow(0).getValueAt(4).toString());
        //     int result = comp1 - comp2;
        //     if (result != 0) {
        //         // 比較結果を返す
        //         return result;
        //     }
        //
        //     //ブロック支店CDが同じときは県域支店CDで比較
        //     comp1 = Integer.parseInt(((BaseTableRowGroup)o1).getTableRow(0).getValueAt(5).toString());
        //     comp2 = Integer.parseInt(((BaseTableRowGroup)o2).getTableRow(0).getValueAt(5).toString());
        //     result = comp1 - comp2;
        //     if (result != 0) {
        //         // 比較結果を返す
        //         return result;
        //     }
        //
        //     //県域支店CDが同じときはサービスセンタCDで比較
        //     comp1 = Integer.parseInt(((BaseTableRowGroup)o1).getTableRow(0).getValueAt(6).toString());
        //     comp2 = Integer.parseInt(((BaseTableRowGroup)o2).getTableRow(0).getValueAt(6).toString());
        //     result = comp1 - comp2;
        //     if (result != 0) {
        //         // 比較結果を返す
        //         return result;
        //     }
        // 
        //     //サービスセンタCDが同じときはビルIDで比較
        //     String compBill1 = ((BaseTableRowGroup)o1).getTableRow(0).getValueAt(7).toString();
        //     String compBill2 = ((BaseTableRowGroup)o2).getTableRow(0).getValueAt(7).toString();
        //    result = compBill1.compareTo(compBill2);
        //
        //     return result;
        // }
    // }
    // IV-V1-2-1 削除終了
}

/*
 * $Log: SetupMonitorAreaCustTermCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
