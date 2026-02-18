package jp.co.ntt_f.ops.client.monitoring.termmanage.setuptarget.setupalarmconfirmmesrinfocustterm;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
// CWK2-0288SI4 追加開始
import java.lang.reflect.InvocationTargetException;
// CWK2-0288SI4 追加終了
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.cp.TermManageCP;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.util.TermManageUtil;
import jp.co.ntt_f.ops.client.monitoring.termmanage.setuptarget.dispmonitorareamesrinfocustterm.DispMonitorAreaMesrInfoCustTermCL;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilDataCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCL;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.IBilSrchCallBack;
import com.klg.jclass.table.JCCellBorder;
import com.klg.jclass.table.JCCellPosition;
import com.klg.jclass.table.JCTableEnum;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePopupMenu;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.basejtable.BaseJTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseRadioButton;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupalarmconfirmmesrinfocustterm.SetupAlarmConfirmMesrInfoCustTermBO;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import javax.swing.JScrollPane;// 4期更改で修正
import javax.swing.JViewport;// 4期更改で修正
import javax.swing.border.LineBorder;// 4期更改で修正
import java.awt.Color;// 4期更改で修正

/**
 * <p>[概 要] 警報確認設定（災対・情報表示・お客様監視）機能の端末管理画面クラスです。</p>
 * <p>[詳 細] 常駐パスの同期処理を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 * 使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/17 CWK2-0034FC 対応。
 * 2006/05/22 CWK2-0288SI4 対応。
 * 2006/08/23 CWK2-0127MA 対応。
 * 2006/10/13 CWK2-0152FC2 対応。
 * 2012/03/29 II-V1-4 変更。</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 *
 * @author 木下 章子
 * @author 2006/05/17 上間 祐芳 CWK2-0034FC 初期情報取得失敗時画面を強制クローズ
 * @author 2006/05/22 上間 祐芳 CWK2-0288SI4 ダブルバッファ修正
 * @author 2006/08/23 西村 正英 CWK2-0127MA 二重押下防止対応
 * @author 2006/10/13 鈴木 加奈 CWK2-0152FC2 メッセージ変更
 * @author 2012/03/29 尹 喜眞 II-V1-4 変更
 */
public final class SetupAlarmConfirmMesrInfoCustTermCL extends AbstractMonitoringFrame
        implements IBilSrchCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid =
            "$Id: SetupAlarmConfirmMesrInfoCustTermCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDです。
     */
    public static final String FUNCTION_ID = "B030400";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "AB0022";

    /**
     * 画面名称です。
     */
    // CWK2-0127MA 修正開始
    // public static final String FUNCTION_NAME = "警報確認設定(災対・情報表示・お客様監視)";
    public static final String FUNCTION_NAME = "警報確認設定（災対・情報表示・お客様監視）";
    // CWK2-0127MA 修正終了

    /**
     * エリア～ビル(資産管理会社指定)設定テーブルカラムヘッダです。
     */
    private static final String[] AREA_TABLE_COLUMN_HEDAER =
            {"エリア", "県域", "サービスセンタ", "", "", ""};

    /**
     * エリア設定テーブルカラムヘッダグループの列数です。
     */
    private static final int AREA_TABLE_COLUMN_SIZE = AREA_TABLE_COLUMN_HEDAER.length;

    /**
     * ビル設定テーブルカラムヘッダです。
     */
    private static final String[] BIL_TABLE_COLUMN_HEDAER = {"選択", "資産管理会社", "業拡", ""};

    /**
     * ビルテーブルカラムヘッダグループの列数です。
     */
    private static final int BIL_TABLE_COLUMN_SIZE = BIL_TABLE_COLUMN_HEDAER.length;

    /**
     * 設備設定テーブルカラムヘッダです。
     */
    private static final String[] EQUIP_TABLE_COLUMN_HEDAER = {"選択", "資産管理会社", "業拡", ""};

    /**
     * ビル(個別指定)設定テーブルカラムヘッダです。
     */
    private static final String[] BIL_KO_TABLE_COLUMN_HEDAER =
            {"エリア", "県域", "サービスセンタ", "ビル", "資産管理会社", "", "", "", ""};

    /**
     * ビル(個別指定)設定テーブルカラムヘッダグループの列数です。
     */
    private static final int BIL_KO_TABLE_COLUMN_SIZE = BIL_KO_TABLE_COLUMN_HEDAER.length;

    /**
     * 設備設定テーブルカラムヘッダグループの列数です。
     */
    private static final int EQUIP_TABLE_COLUMN_SIZE = EQUIP_TABLE_COLUMN_HEDAER.length;

    // CWK2-0288SI4 削除開始
    // /**
    // * エリアコンボボックスを示す定数です。
    // */
    // private static final int AREA = 0;
    // CWK2-0288SI4 削除終了

    /**
     * 資産管理会社識別(ビル資産)を示す定数です。
     */
    private static final int SISNKAI_SBT_BIL = 1;

    /**
     * 資産管理会社識別(設備資産)を示す定数です。
     */
    private static final int SISNKAI_SBT_EQUIP = 2;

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
     * ビル(個別指定)設定パネルです。
     */
    private BasePanel bilKoPanel = null;

    /**
     * 警報種別設定パネルです。
     */
    private BasePanel alarmKindSetupPanel = null;

    /**
     * 端子種別設定パネルです。
     */
    private BasePanel terminalKindSetupPanel = null;

    /**
     * エリア～ビル(資産管理会社指定)設定タイトルボーダーです。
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
     * ビル(個別指定)設定タイトルボーダーです。
     */
    private BaseTitledBorder bilKoTitleBorder = null;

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

    // CWK2-0288SI4 削除開始
    // /**
    // * ビルラベルです。
    // */
    // private BaseLabel bilLabel = null;
    //
    // /**
    // * 警報種別設定グループです。
    // */
    // private ButtonGroup alarmKindGroup = null;
    // CWK2-0288SI4 削除終了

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
     * エリア設定バッファテーブルです。
     */
    private BaseTable areaSetupBufferTable = null;

    /**
     * ビルテーブルです。
     */
    private BaseTable bilSetupTable = null;

    /**
     * ビルバッファテーブルです。
     */
    private BaseTable bilSetupBufferTable = null;

    /**
     * 設備設定テーブルです。
     */
    private BaseTable equipSetupTable = null;

    /**
     * 設備設定バッファテーブルです。
     */
    private BaseTable equipSetupBufferTable = null;

    /**
     * ビル(個別指定)設定テーブルです。
     */
    private BaseTable bilKoTable = null;

    /**
     * ビル(個別指定)設定バッファテーブルです。
     */
    private BaseTable bilKoBufferTable = null;

    /**
     * エリアテーブルのポップアップメニューです。
     */
    private BasePopupMenu popupMenuArea = null;

    /**
     * ビル(個別指定)設定テーブルのポップアップメニューです。
     */
    private BasePopupMenu popupMenuBil = null;

    /**
     * ベースメニューアイテム(削除)です。
     */
    private BaseMenuItem removeMenuItm = null;

    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private SetupAlarmConfirmMesrInfoCustTermBO reqMessage = null;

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
     * 設備資産(ビルテーブル)ラジオボタンです。
     */
    private BaseRadioButton equipBilRadioButton = null;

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
     * ビル設定テーブルの詳細行です。
     */
    private List bilColList = null;

    /**
     * ビル(個別指定)設定テーブルの詳細行です。
     */
    private List bilKoColList = null;

    /**
     * 県域テーブルの詳細行です。
     */
    private List equipColList = null;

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
     * 停電チェックボックスです。
     */
    private BaseCheckBox powerfailCheckBox = null;

    /**
     * 通信異常チェックボックスです。
     */
    private BaseCheckBox commTrblCheckBox = null;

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
     * 対象設定用監視区域設定登録用リストです。
     */
    private List entryTsKanAreaList = null;

    /**
     * ビル(個別指定)設定登録用リストです。
     */
    private List bilKoList = null;

    /**
     * 警報種別設定の詳細行です。
     */
    private List ararmSbtList = null;

    /**
     * 端子種別設定の詳細行です。
     */
    private List tikiSbtList = null;

    /**
     * ダイアログボックスです。
     */
    private BaseDialog dialog = null;

    /**
     * ビルテーブル、設備テーブル選択がチェックされているかどうかをチェックするフラグです。
     */
    private boolean selectedCheckBoxdFlag;

    /**
     * 運用状態フラグです。
     */
    private boolean operationFlg;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SetupAlarmConfirmMesrInfoCustTermCL.class);

    // CWK2-0034FC 修正開始
    /**
     * 初回表示時判定フラグ（executeInfoDispが最初によばれる時にfalseにする）
     */
    private boolean nowFirstOpen = true;

    /**
     * ウィンドウクローズ判定フラグ
     */
    private boolean isWindowClose = false;
    // CWK2-0034FC 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupAlarmConfirmMesrInfoCustTermCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 初期化処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // 機能IDを設定する
        this.setFunctionId(FUNCTION_ID);
        this.setTitle(FUNCTION_NAME);
        this.setContentPane(getMainPanel());
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 841, 635));
        // フォーカスを設定する。
        this.setFocusTraversalPolicy(addFocus());
        // ポップアップメニューを設定する。
        this.getPopupMenuArea();
        this.getPopupMenuBil();
    }

    /**
     * <p>[概 要] フォーカスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return フォーカストラヴァーサルポリシー
     */
    private BaseFocusTraversalPolicy addFocus() {
        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「エリアコンボボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(areaComboBox);
        // 「県域コンボボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(prefectureComboBox);
        // 「サービスセンタコンボボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(scComboBox);
        // 「追加ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(addButton);
        // 「全ビルラジオボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(allBillRadioButton);
        // 「ビル資産ラジオボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(billsisanRadioButton);
        // 「設備資産ラジオボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(equipBilRadioButton);
        // 「業拡設備ありビルラジオボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(gyokakuRadioButton);
        // 「ビル検索ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(bilSeachButton);
        // 「全設備ラジオボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(allequipRadioButton);
        // 「設備資産ラジオボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(setubisisanRadioButton);
        // 「SMJチェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(smjCheckBox);
        // 「MJチェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(mjCheckBox);
        // 「MNチェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(mnCheckBox);
        // 「STチェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(stCheckBox);
        // 「停電チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(powerfailCheckBox);
        // 「通信異常チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(commTrblCheckBox);
        // 「蓄電池放電チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(storageDischargeCheckBox);
        // 「蓄電池充電チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(storageChargeCheckBox);
        // 「エンジン運転チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(engOpeCheckBox);
        // 「エンジン故障チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(engTrblCheckBox);
        // 「登録ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(entryButton);
        // 「閉じるボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(closeButton);
        return order;
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return メインパネル
     */
    private BasePanel getMainPanel() {
        if (mainPanel == null) {
            mainPanel = new BasePanel();
            mainPanel.setLayout(null);
            mainPanel.add(getAreaSetupPanel(), null); // エリア設定パネルを設定します
            mainPanel.add(getEquipSetupPanel(), null); // ビルパネルを設定します
            mainPanel.add(getBilKoPanel(), null); // ビル(個別指定)設定パネルを設定します
            mainPanel.add(getEntryButton(), null);
            mainPanel.add(getCloseButton(), null);
            mainPanel.add(getTerminalKindSetupPanel(), null);
            mainPanel.add(getAlarmKindSetupPanel(), null);
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] エリア設定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return エリア設定パネル
     */
    private BasePanel getAreaSetupPanel() {
        if (areaSetupPanel == null) {
            areaSetupPanel = new BasePanel();
            areaSetupPanel.setLayout(null);
            areaSetupPanel.setLocation(8, 5);
            areaSetupPanel.setSize(818, 263);
            // タイトルボーダー設定
            areaSetupPanel.setBorder(getAreaSetupTitleBorder());
            areaSetupPanel.add(getAreaComboBox(), null);
            areaSetupPanel.add(getAreaLabel(), null);
            areaSetupPanel.add(getPrefectureLabel(), null);
            areaSetupPanel.add(getScLabel(), null);
            areaSetupPanel.add(getAddButton(), null);
            areaSetupPanel.add(getPrefectureComboBox(), null);
            areaSetupPanel.add(getScComboBox(), null);
            // CWK2-0288SI4 修正開始
            // areaSetupPanel.add(getAreaSetupTermTable(), null);
            areaSetupPanel.add(getAreaSetupTable(), null);
            // CWK2-0288SI4 修正終了
            areaSetupPanel.add(getAreaSetupBufferTable(), null);
            areaSetupPanel.add(getBilSetupPanel(), null);
        }
        return areaSetupPanel;
    }

    /**
     * <p>[概 要] ビル設定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return ビル設定パネル
     */
    private BasePanel getBilSetupPanel() {
        if (bilSetupPanel == null) {
            bilSetupPanel = new BasePanel();
            bilSetupPanel.setLayout(null);
            bilSetupPanel.setBorder(getBilSetupTitleBorder());
            bilSetupPanel.setLocation(12, 122);
            bilSetupPanel.setSize(498, 134);
            bilSetupPanel.add(getBilSetupBufferTable(), null);
            // CWK2-0288SI4 修正開始
            // bilSetupPanel.add(getBilSetupTermTable(), null);
            bilSetupPanel.add(getBilSetupTable(), null);
            // CWK2-0288SI4 修正終了
            bilGroup = new ButtonGroup();
            bilSetupPanel.add(getAllBillRadioButton(), null);
            bilSetupPanel.add(getBillsisanRadioButton(), null);
            bilSetupPanel.add(getGyokakuRadioButton(), null);
            bilSetupPanel.add(getGyokakuLabel(), null);
            bilSetupPanel.add(getEquipBilRadioButton(), null);
        }
        return bilSetupPanel;
    }

    /**
     * <p>[概 要] ビル(個別指定)設定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return ビル(個別指定)設定パネル
     */
    private BasePanel getBilKoPanel() {
        if (bilKoPanel == null) {
            bilKoPanel = new BasePanel();
            bilKoPanel.setLayout(null);
            bilKoPanel.setBorder(getBilKoTitleBorder());
            bilKoPanel.setLocation(8, 270);
            bilKoPanel.setSize(818, 164);
            bilKoPanel.add(getBilSeachButton(), null);
            bilKoPanel.add(getBilKoBufferTable(), null);
            // CWK2-0288SI4 修正開始
            // bilKoPanel.add(getBilKoTermTable(), null);
            bilKoPanel.add(getBilKoTable(), null);
            // CWK2-0288SI4 修正終了
        }
        return bilKoPanel;
    }

    /**
     * <p>[概 要] 設備設定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 設備設定パネル
     */
    private BasePanel getEquipSetupPanel() {
        if (equipSetupPanel == null) {
            equipSetupPanel = new BasePanel();
            equipSetupPanel.setLayout(null);
            equipSetupPanel.setBorder(getEquipSetupTitleBorder());
            equipSetupPanel.setLocation(8, 436);
            equipSetupPanel.setSize(427, 134);
            equipSetupPanel.add(getEquipSetupBufferTable(), null);
            // CWK2-0288SI4 修正開始
            // equipSetupPanel.add(getEquipSetupTermTable(), null);
            equipSetupPanel.add(getEquipSetupTable(), null);
            // CWK2-0288SI4 修正終了
            equipGroup = new ButtonGroup();
            equipSetupPanel.add(getAllequipRadioButton(), null);
            equipSetupPanel.add(getSetubisisanRadioButton(), null);
        }
        return equipSetupPanel;
    }

    /**
     * <p>[概 要] 警報種別設定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 警報種別設定パネル
     */
    private BasePanel getAlarmKindSetupPanel() {
        if (alarmKindSetupPanel == null) {
            alarmKindSetupPanel = new BasePanel();
            alarmKindSetupPanel.setLayout(null);
            alarmKindSetupPanel.setBorder(getAlarmKindSetupTitleBorder());
            alarmKindSetupPanel.setBounds(441, 436, 385, 49);
            alarmKindSetupPanel.add(getSmjCheckBox(), null);
            alarmKindSetupPanel.add(getMjCheckBox(), null);
            alarmKindSetupPanel.add(getMnCheckBox(), null);
            alarmKindSetupPanel.add(getStCheckBox(), null);
            alarmKindSetupPanel.add(getPowerfailCheckBox(), null);
            alarmKindSetupPanel.add(getCommtrblCheckBox(), null);
        }
        return alarmKindSetupPanel;
    }

    /**
     * <p>[概 要] 端子種別設定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 端子種別設定パネル
     */
    private BasePanel getTerminalKindSetupPanel() {
        if (terminalKindSetupPanel == null) {
            terminalKindSetupPanel = new BasePanel();
            terminalKindSetupPanel.setLayout(null);
            terminalKindSetupPanel.setBorder(getTerminalKindSetupTitleBorder());
            terminalKindSetupPanel.setBounds(441, 486, 385, 49);
            terminalKindSetupPanel.add(getStorageElectricDischargeCheckBox(), null);
            terminalKindSetupPanel.add(getStorageChargeCheckBox(), null);
            terminalKindSetupPanel.add(getEngTrblCheckBox(), null);
            terminalKindSetupPanel.add(getEngOpeCheckBox(), null);
        }
        return terminalKindSetupPanel;
    }

    /**
     * <p>[概 要] エリア設定タイトルボーダーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return エリア設定タイトルボーダー
     */
    private BaseTitledBorder getAreaSetupTitleBorder() {
        if (areaSetupTitleBorder == null) {
            areaSetupTitleBorder = new BaseTitledBorder("エリア～ビル(資産管理会社指定)設定");
        }
        return areaSetupTitleBorder;
    }

    /**
     * <p>[概 要] ビル設定タイトルボーダーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return ビル設定タイトルボーダー
     */
    private BaseTitledBorder getBilSetupTitleBorder() {
        if (bilSetupTitleBorder == null) {
            bilSetupTitleBorder = new BaseTitledBorder("ビル");
        }
        return bilSetupTitleBorder;
    }

    /**
     * <p>[概 要] ビル(個別指定)設定タイトルボーダーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return ビル(個別指定)設定タイトルボーダー
     */
    private BaseTitledBorder getBilKoTitleBorder() {
        if (bilKoTitleBorder == null) {
            bilKoTitleBorder = new BaseTitledBorder("ビル(個別指定)設定");
        }
        return bilKoTitleBorder;
    }

    /**
     * <p>[概 要] 設備設定タイトルボーダーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 設備設定タイトルボーダー
     */
    private BaseTitledBorder getEquipSetupTitleBorder() {
        if (equipSetupTitleBorder == null) {
            equipSetupTitleBorder = new BaseTitledBorder("設備(資産管理会社指定)設定");
        }
        return equipSetupTitleBorder;
    }

    /**
     * <p>[概 要] 警報種別設定タイトルボーダーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 警報種別設定タイトルボーダー
     */
    private BaseTitledBorder getAlarmKindSetupTitleBorder() {
        if (alarmKindSetupTitleBorder == null) {
            alarmKindSetupTitleBorder = new BaseTitledBorder("警報種別設定");
        }
        return alarmKindSetupTitleBorder;
    }

    /**
     * <p>[概 要] 端子種別設定タイトルボーダーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 端子種別設定タイトルボーダー
     */
    private BaseTitledBorder getTerminalKindSetupTitleBorder() {
        if (terminalKindSetupTitleBorder == null) {
            terminalKindSetupTitleBorder = new BaseTitledBorder("端子種別設定");
        }
        return terminalKindSetupTitleBorder;
    }

    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return エリアラベル
     */
    private BaseLabel getAreaLabel() {
        if (areaLabel == null) {
            areaLabel = new BaseLabel("エリア　　　　:");
            areaLabel.setLocation(23, 20);
            areaLabel.setSize(95, 25);
        }
        return areaLabel;
    }

    /**
     * <p>[概 要] 県域ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 県域ラベル
     */
    private BaseLabel getPrefectureLabel() {
        if (prefectureLabel == null) {
            prefectureLabel = new BaseLabel("県域　　　　　:");
            prefectureLabel.setLocation(23, 50);
            prefectureLabel.setSize(95, 25);
        }
        return prefectureLabel;
    }

    /**
     * <p>[概 要] サービスセンターラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return サービスセンターラベル
     */
    private BaseLabel getScLabel() {
        if (scLabel == null) {
            scLabel = new BaseLabel("サービスセンタ:");
            scLabel.setLocation(23, 80);
            scLabel.setSize(95, 25);
        }
        return scLabel;
    }


    /**
     * <p>[概 要] エリアコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return エリアコンボボックス
     */
    private BaseComboBox getAreaComboBox() {
        if (areaComboBox == null) {
            areaComboBox = new BaseComboBox();
            areaComboBox.setLocation(123, 20);
            areaComboBox.setSize(90, 25);
            // CWK2-0288SI4 追加開始
            // エリアコンボボックスにアクションリスナを設定する
            areaComboBox.addActionListener(e -> {
                // 県域コンボボックスに表示する値を取得する。
                if (areaComboBox.getSelectedCode() != null) {
                    // 追加ボタンを活性にする。
                    addButton.setEnabled(true);
                    getComboboxInfomation(SetteiCdConstants.REGION);
                } else {
                    // 追加ボタンを非活性にする。
                    addButton.setEnabled(false);
                    // 県域,サービスセンタ,ビルを非活性にする
                    prefectureComboBox.setEnabled(false);
                    scComboBox.setEnabled(false);
                    // サービスセンタ,ビルの選択を０番目に設定
                    prefectureComboBox.setSelectedIndex(0);
                    scComboBox.setSelectedIndex(0);
                }
            });
            // CWK2-0288SI4 追加終了
        }
        return areaComboBox;
    }

    /**
     * <p>[概 要] 県域コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 県域コンボボックス
     */
    private BaseComboBox getPrefectureComboBox() {
        if (prefectureComboBox == null) {
            prefectureComboBox = new BaseComboBox();
            prefectureComboBox.setLocation(123, 50);
            prefectureComboBox.setSize(90, 25);
            // 1行目に表示する空行を設定
            BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
            prefectureComboBox.addBaseComboBoxItem(comboItem1);
            // CWK2-0288SI4 追加開始
            // 県域コンボボックスにアクションリスナを設定する
            prefectureComboBox.addActionListener(e -> {
                // サービスセンターコンボボックスに表示する値を取得する。
                if (prefectureComboBox.getSelectedCode() != null) {
                    getComboboxInfomation(SetteiCdConstants.SC);
                } else {
                    // サービスセンタ,ビルを非活性にする
                    scComboBox.setEnabled(false);
                    // サービスセンタ,ビルの選択を０番目に設定
                    scComboBox.setSelectedIndex(0);
                }
            });
            // CWK2-0288SI4 追加終了
        }
        return prefectureComboBox;
    }

    /**
     * <p>[概 要] サービスセンターコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return サービスセンターコンボボックス
     */
    private BaseComboBox getScComboBox() {
        if (scComboBox == null) {
            scComboBox = new BaseComboBox();
            scComboBox.setLocation(123, 80);
            scComboBox.setSize(150, 25);
            // 1行目に表示する空行を設定
            BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
            scComboBox.addBaseComboBoxItem(comboItem1);
        }
        return scComboBox;
    }

    /**
     * <p>[概 要] 追加ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 追加ボタン
     */
    private BaseButton getAddButton() {
        if (addButton == null) {
            addButton = new BaseButton("追加");
            addButton.setLocation(283, 55);
            // 追加ボタンを非活性にする。
            addButton.setEnabled(false);
            addButton.addActionListener(e -> {
                // 重複チェック処理で重複が存在しなかった場合テーブルに追加処理を実行
                if (checkRepeatAreaSetupTable(editComboForRepeatAreaSetupTable())) {
                    addAreaSetupTable();
                }
            });
        }
        return addButton;
    }

    /**
     * <p>[概 要] ビル検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return ビル検索ボタン
     */
    private BaseButton getBilSeachButton() {
        if (bilSeachButton == null) {
            bilSeachButton = new BaseButton("ビル検索");
            bilSeachButton.setLocation(10, 20);
            bilSeachButton.addActionListener(e -> openBillSearchScreen());
        }
        return bilSeachButton;
    }

    /**
     * <p>[概 要] 全ビルラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 全ビルラジオボタン
     */
    private BaseRadioButton getAllBillRadioButton() {
        if (allBillRadioButton == null) {
            allBillRadioButton = new BaseRadioButton("全ビル");
            allBillRadioButton.setBounds(10, 20, 74, 21);
            allBillRadioButton.addActionListener(e -> {
                // CWK2-0288SI4 修正開始
                // if (allBillRadioButton.isSelected()) {
                // //ビル情報取得処理を行う
                // //ビルテーブルを非活性にする
                // bilSetupTable.setEnabled(false);
                // setCheckBoxEnabled(SetteiCdConstants.BUILDING, false);
                // }
                setCheckBoxEnabled(getVisibleBilSetupTable(), false);
                getVisibleBilSetupTable().repaint();
                // CWK2-0288SI4 修正終了
            });
            bilGroup.add(allBillRadioButton);
        }
        return allBillRadioButton;
    }

    /**
     * <p>[概 要] ビル資産ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return ビル資産ラジオボタン
     */
    private BaseRadioButton getBillsisanRadioButton() {
        if (billsisanRadioButton == null) {
            billsisanRadioButton = new BaseRadioButton("ビル資産");
            billsisanRadioButton.setBounds(10, 40, 97, 21);
            billsisanRadioButton.addActionListener(e -> {
                // CWK2-0288SI4 修正開始
                // if (billsisanRadioButton.isSelected()) {
                // //ビルテーブルを活性にする
                // setCheckBoxEnabled(SetteiCdConstants.BUILDING, true);
                // bilSetupTable.setEnabled(true);
                //
                // }
                setCheckBoxEnabled(getVisibleBilSetupTable(), true);
                getVisibleBilSetupTable().repaint();
                // CWK2-0288SI4 修正終了
            });
            bilGroup.add(billsisanRadioButton);
        }
        return billsisanRadioButton;
    }

    /**
     * <p>[概 要] 設備資産ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 設備資産ラジオボタン
     */
    private BaseRadioButton getEquipBilRadioButton() {
        if (equipBilRadioButton == null) {
            equipBilRadioButton = new BaseRadioButton("設備資産");
            equipBilRadioButton.setBounds(10, 60, 83, 21);
            equipBilRadioButton.addActionListener(e -> {
                // CWK2-0288SI4 修正開始
                // if (equipBilRadioButton.isSelected()) {
                // //ビルテーブルを活性にする
                // setCheckBoxEnabled(SetteiCdConstants.BUILDING, true);
                // bilSetupTable.setEnabled(true);
                // }
                setCheckBoxEnabled(getVisibleBilSetupTable(), true);
                getVisibleBilSetupTable().repaint();
                // CWK2-0288SI4 修正終了
            });
            bilGroup.add(equipBilRadioButton);
        }
        return equipBilRadioButton;
    }

    /**
     * <p>[概 要] 業拡設備有りビルラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 業拡設備有りビルラジオボタン
     */
    private BaseRadioButton getGyokakuRadioButton() {
        if (gyokakuRadioButton == null) {
            gyokakuRadioButton = new BaseRadioButton("業拡設備有りビル");
            gyokakuRadioButton.setBounds(10, 80, 127, 21);
            gyokakuRadioButton.addActionListener(e -> {
                // CWK2-0288SI4 修正開始
                // if (gyokakuRadioButton.isSelected()) {
                // //ビルテーブルを非活性にする
                // setCheckBoxEnabled(SetteiCdConstants.BUILDING, false);
                // bilSetupTable.setEnabled(false);
                // }
                setCheckBoxEnabled(getVisibleBilSetupTable(), false);
                getVisibleBilSetupTable().repaint();
                // CWK2-0288SI4 修正終了
            });

            bilGroup.add(gyokakuRadioButton);
        }
        return gyokakuRadioButton;
    }

    /**
     * <p>[概 要] 全設備ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 全設備ラジオボタン
     */
    private BaseRadioButton getAllequipRadioButton() {
        if (allequipRadioButton == null) {
            allequipRadioButton = new BaseRadioButton("全設備");
            allequipRadioButton.setBounds(10, 20, 76, 21);
            allequipRadioButton.addActionListener(e -> {
                // CWK2-0288SI4 修正開始
                // if (allequipRadioButton.isSelected()) {
                // //設備テーブルを非活性にする
                // setCheckBoxEnabled(SetteiCdConstants.EQUIPMENT, false);
                // bilSetupTable.setEnabled(false);
                // }
                setCheckBoxEnabled(getVisibleEquipSetupTable(), false);
                getVisibleEquipSetupTable().repaint();
                // CWK2-0288SI4 修正終了
            });
            equipGroup.add(allequipRadioButton);
        }
        return allequipRadioButton;
    }

    /**
     * <p>[概 要] 設備資産ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 設備資産ラジオボタン
     */
    private BaseRadioButton getSetubisisanRadioButton() {
        if (setubisisanRadioButton == null) {
            setubisisanRadioButton = new BaseRadioButton("設備資産");
            setubisisanRadioButton.setBounds(10, 40, 76, 21);
            setubisisanRadioButton.addActionListener(e -> {
                // CWK2-0288SI4 修正開始
                // if (setubisisanRadioButton.isSelected()) {
                // //設備テーブルを非活性にする
                // setCheckBoxEnabled(SetteiCdConstants.EQUIPMENT, true);
                // bilSetupTable.setEnabled(false);
                // }
                setCheckBoxEnabled(getVisibleEquipSetupTable(), true);
                getVisibleEquipSetupTable().repaint();
                // CWK2-0288SI4 修正終了
            });
            equipGroup.add(setubisisanRadioButton);
        }
        return setubisisanRadioButton;
    }

    /**
     * <p>[概 要] 監視対象外設備含むラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 監視対象外設備含むラベル
     */
    private BaseLabel getGyokakuLabel() {
        if (gyokakuLabel == null) {
            gyokakuLabel = new BaseLabel();
            gyokakuLabel.setBounds(31, 98, 125, 17);
            gyokakuLabel.setText("(監視対象外設備含む)");
        }
        return gyokakuLabel;
    }

    /**
     * <p>[概 要] SMJチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return SMJチェックボックス
     */
    private BaseCheckBox getSmjCheckBox() {
        if (smjCheckBox == null) {
            smjCheckBox = new BaseCheckBox("ＳＭＪ");
            smjCheckBox.setLocation(10, 18);
            smjCheckBox.setSize(64, 25);
        }
        return smjCheckBox;
    }

    /**
     * <p>[概 要] MJチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return MJチェックボックス
     */
    private BaseCheckBox getMjCheckBox() {
        if (mjCheckBox == null) {
            mjCheckBox = new BaseCheckBox("ＭＪ");
            mjCheckBox.setLocation(69, 18);
            mjCheckBox.setSize(50, 25);
        }
        return mjCheckBox;
    }

    /**
     * <p>[概 要] MNチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return MNチェックボックス
     */
    private BaseCheckBox getMnCheckBox() {
        if (mnCheckBox == null) {
            mnCheckBox = new BaseCheckBox("ＭＮ");
            mnCheckBox.setLocation(115, 18);
            mnCheckBox.setSize(50, 25);
        }
        return mnCheckBox;
    }

    /**
     * <p>[概 要] STチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return STチェックボックス
     */
    private BaseCheckBox getStCheckBox() {
        if (stCheckBox == null) {
            stCheckBox = new BaseCheckBox("ＳＴ");
            stCheckBox.setLocation(163, 18);
            stCheckBox.setSize(50, 25);
        }
        return stCheckBox;
    }

    /**
     * <p>[概 要] 停電チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 停電チェックボックス
     */
    private BaseCheckBox getPowerfailCheckBox() {
        if (powerfailCheckBox == null) {
            powerfailCheckBox = new BaseCheckBox("停電");
            powerfailCheckBox.setLocation(211, 18);
            powerfailCheckBox.setSize(50, 25);
        }
        return powerfailCheckBox;
    }

    /**
     * <p>[概 要] 通信異常チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 通信異常チェックボックス
     */
    private BaseCheckBox getCommtrblCheckBox() {
        if (commTrblCheckBox == null) {
            commTrblCheckBox = new BaseCheckBox("通信異常");
            commTrblCheckBox.setLocation(261, 18);
            commTrblCheckBox.setSize(76, 25);
        }
        return commTrblCheckBox;
    }

    /**
     * <p>[概 要] 蓄電池放電チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 蓄電池放電チェックボックス
     */
    private BaseCheckBox getStorageElectricDischargeCheckBox() {
        if (storageDischargeCheckBox == null) {
            storageDischargeCheckBox = new BaseCheckBox("蓄電池放電");
            storageDischargeCheckBox.setLocation(10, 18);
            storageDischargeCheckBox.setSize(90, 25);
        }
        return storageDischargeCheckBox;
    }

    /**
     * <p>[概 要] 蓄電池充電チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 蓄電池充電チェックボックス
     */
    private BaseCheckBox getStorageChargeCheckBox() {
        if (storageChargeCheckBox == null) {
            storageChargeCheckBox = new BaseCheckBox("蓄電池充電");
            storageChargeCheckBox.setLocation(95, 18);
            storageChargeCheckBox.setSize(88, 25);
        }
        return storageChargeCheckBox;
    }

    /**
     * <p>[概 要] エンジン故障チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return エンジン故障チェックボックス
     */
    private BaseCheckBox getEngTrblCheckBox() {
        if (engTrblCheckBox == null) {
            engTrblCheckBox = new BaseCheckBox("エンジン故障");
            engTrblCheckBox.setLocation(279, 18);
            engTrblCheckBox.setSize(100, 25);
        }
        return engTrblCheckBox;
    }

    /**
     * <p>[概 要] エンジン運転チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return エンジン運転チェックボックス
     */
    private BaseCheckBox getEngOpeCheckBox() {
        if (engOpeCheckBox == null) {
            engOpeCheckBox = new BaseCheckBox("エンジン運転");
            engOpeCheckBox.setLocation(181, 18);
            engOpeCheckBox.setSize(103, 25);
        }
        return engOpeCheckBox;
    }

    /**
     * <p>[概 要] 登録ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 登録ボタン
     */
    private BaseButton getEntryButton() {
        if (entryButton == null) {
            entryButton = new BaseButton("登録");
            entryButton.setLocation(10, 573);
            entryButton.addActionListener(e -> {
                // ビル情報の重複チェックを行い、登録用配列にセット
                checkAreaRepeat();
                // チェックがOKの場合登録確認ダイアログを表示する
                if (checkEntrySetupMonitorArea()) {

                    // 登録情報編集処理
                    editEntryInfomation();

                    String[] message = new String[1];

                    if ((entryTsKanAreaList.size() + bilKoList.size()) > 0) {
                        message[0] = "登録";
                    } else {
                        message[0] = "削除";
                    }

                    dialog = getDialog("CB18003",
                            DialogConstants.MESSAGE_KIND_QUESTION,
                            DialogConstants.BUTTON_KIND_YESNO,
                            message);
                    dialog.showDialog();

                }
            });
        }
        return entryButton;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 閉じるボタン
     */
    private BaseButton getCloseButton() {
        if (closeButton == null) {
            closeButton = new BaseButton("閉じる");
            closeButton.setLocation(714, 573);
            closeButton.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeButton;
    }

    /**
     * <p>[概 要] エリアバッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0288SI4 概要、詳細、備考がメソッドの処理と一致しないため修正</p>
     *
     * @return 監視対象外設備含むラベル
     */
    private BaseTable getAreaSetupBufferTable() {

        if (areaSetupBufferTable == null) {
            // CWK2-0288SI4 修正開始
            // areaSetupBufferTable = getAreaSetupTable();
            areaSetupBufferTable = createAreaSetupTable();
            // CWK2-0288SI4 修正終了
        }
        return areaSetupBufferTable;
    }

    /**
     * <p>[概 要] エリア設定テーブルを返します。</p>
     * <p>[詳 細] 必ずカラムヘッダーを設定して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return エリア設定テーブル
     */
    // CWK2-0288SI4 修正開始
    // private BaseTable getAreaSetupTermTable() {
    private BaseTable getAreaSetupTable() {
        // CWK2-0288SI4 修正終了

        if (areaSetupTable == null) {
            // CWK2-0288SI4 修正開始
            // areaSetupTable = getAreaSetupTable();
            areaSetupTable = createAreaSetupTable();
            // CWK2-0288SI4 修正終了
            areaSetupTable.setVisible(false);
        }
        return areaSetupTable;
    }

    /**
     * <p>[概 要] エリア設定テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return エリア設定テーブル
     */
    // CWK2-0288SI4 修正開始
    // private BaseTable getAreaSetupTable() {
    private BaseTable createAreaSetupTable() {
        // CWK2-0288SI4 修正終了
        // テーブルの生成
        // テーブルの生成
        // BaseTable table = new BaseTable(); ４期更改で修正（JClass由来はコメントアウトで残す）
        BaseJTableDataModel model = new BaseJTableDataModel();// ４期更改で修正
        // 列幅
        int[] columnWidth = {70, 70, 130};
        BaseJTable table = new BaseJTable(model, columnWidth);// ４期更改で修正

        // 選択状態を暗くする
        table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());

        // カラムヘッダ行グループの生成
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(AREA_TABLE_COLUMN_SIZE);
        // 垂直スクロールバーを必要なときに設定
        // table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED); //4期更改で修正
        // ヘッダー用スクロールペイン（4期更改で修正）
        JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        sPaneHeader.setLocation(headerX, headerY);
        sPaneHeader.setSize(headerWidth, headerHeight);
        sPaneHeader.setViewportView(headerTable);
        sPaneHeader.setBorder(new LineBorder(Color.BLACK, 0));
        sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
        panel.add(sPaneHeader);

        // 本体用スクロールペイン（4期更改で修正）
        JScrollPane sPaneBody = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        sPaneBody.setLocation(bodyX, bodyY);
        sPaneBody.setSize(bodyWidth, bodyHeight);
        sPaneBody.setViewportView(bodyTable);
        sPaneBody.setBorder(new LineBorder(Color.BLACK, 0));
        sPaneBody.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
        panel.add(sPaneBody);

        // カラムヘッダ行の生成
        BaseTableRow colRow = new BaseTableRow(AREA_TABLE_COLUMN_SIZE);
        for (int rowloop = 0; rowloop < AREA_TABLE_COLUMN_SIZE; rowloop++) {
            // カラムヘッダセルの値を設定
            colRow.setValueAt(AREA_TABLE_COLUMN_HEDAER[rowloop], rowloop);
            colRow.setCellStyleAt(getCellStyle(JLabel.CENTER, 0, 1), rowloop); // セルスタイルの設定
        }
        // カラムヘッダ行グループに追加する
        columnHeader.addTableRow(colRow);
        // 列幅
        int[] columnWidth = {70, 70, 130, 0};
        // テーブルへヘッダ行の設定
        table.setColumnHeader(columnHeader, columnWidth);

        // テーブルの設定
        table.setEnabled(true);
        table.setLocation(403, 20);
        table.setSize(303, 105);
        // コンパレータを設定
        table.setComparator(new DataCompare());

        // マウスリスナーを登録する
        AreaSetupTableMouseListener mouseListener = new AreaSetupTableMouseListener();
        table.addMouseListener(mouseListener);

        return table;
    }

    /**
     * <p>[概 要] エリア設定テーブルの行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param row        行データ
     * @param colorStyle カラー設定
     * @param bilType    ビルタイプ(0:エリア～ビル設定 1:ビル(個別指定)設定)
     * @return 行グループオブジェクト
     */
    private BaseTableRowGroup makeGroup(SetupAlarmConfirmMesrInfoCustTermBO row,
            int colorStyle, int bilType) {

        PopupTableRowGroup detailRowGroup = null;
        if (bilType == 1) {
            detailRowGroup = new PopupTableRowGroup(BIL_KO_TABLE_COLUMN_SIZE);
        } else {
            detailRowGroup = new PopupTableRowGroup(AREA_TABLE_COLUMN_SIZE);
        }

        // グループ行内ループ
        BaseTableRow detailRow = null;
        if (bilType == 1) {
            detailRow = new BaseTableRow(BIL_KO_TABLE_COLUMN_SIZE);
        } else {
            detailRow = new BaseTableRow(AREA_TABLE_COLUMN_SIZE);
        }
        int columnCount = 0;
        detailRow.setValueAt(row.getSitenNm(), columnCount++); // エリア名称を設定
        detailRow.setValueAt(row.getEigyoNm(), columnCount++); // 県域名称を設定
        detailRow.setValueAt(row.getScNm(), columnCount++); // サービスセンタ名称を設定
        if (bilType == 1) {
            if (row.getBillNm() == null) {
                detailRow.setValueAt(null, columnCount++); // ビル名称を設定
            } else {
                detailRow.setValueAt(row.getBlRank() + row.getBillNm(), columnCount++); // ビル名称を設定
            }
            detailRow.setValueAt(row.getSisnkaiNm(), columnCount++); // 資産管理会社名称を設定
        }
        detailRow.setValueAt(Integer.toString(row.getSitenCd()), columnCount++); // エリアCDを設定(隠し項目)
        detailRow.setValueAt(Integer.toString(row.getEigyoCd()), columnCount++); // 県域CDを設定(隠し項目)
        detailRow.setValueAt(Integer.toString(row.getScCd()), columnCount++); // サービスセンタCDを設定(隠し項目)
        if (bilType == 1) {
            detailRow.setValueAt(row.getBillId(), columnCount++); // ビルIDを設定
        }

        // 列ループ
        for (int rowloop = 0; rowloop < AREA_TABLE_COLUMN_SIZE; rowloop++) {
            // 行にスタイルを設定
            detailRow.setCellStyleAt(getCellStyle(JLabel.LEFT, 1, colorStyle), rowloop);
        }

        // 行グループに行を設定
        detailRowGroup.addTableRow(detailRow);

        return detailRowGroup;
    }

    /**
     * <p>[概 要] ビルバッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return ビルバッファテーブル
     */
    private BaseTable getBilSetupBufferTable() {

        if (bilSetupBufferTable == null) {
            // CWK2-0288SI4 修正開始
            // bilSetupBufferTable = getBilSetupTable();
            bilSetupBufferTable = createBilSetupTable();
            // CWK2-0288SI4 修正終了
        }
        return bilSetupBufferTable;
    }

    /**
     * <p>[概 要] ビルテーブルを返します。</p>
     * <p>[詳 細] 必ずカラムヘッダーを設定して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return ビルテーブル
     */
    // CWK2-0288SI4 修正開始
    // private BaseTable getBilSetupTermTable() {
    private BaseTable getBilSetupTable() {
        // CWK2-0288SI4 修正終了

        if (bilSetupTable == null) {
            // CWK2-0288SI4 修正開始
            // bilSetupTable = getBilSetupTable();
            bilSetupTable = createBilSetupTable();
            // CWK2-0288SI4 修正終了
            bilSetupTable.setVisible(false);
        }
        return bilSetupTable;
    }

    /**
     * <p>[概 要] ビル設定テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return ビル設定テーブル
     */
    // CWK2-0288SI4 修正開始
    // private BaseTable getBilSetupTable() {
    private BaseTable createBilSetupTable() {
        // CWK2-0288SI4 修正終了
        // テーブルの生成
        // BaseTable table = new BaseTable(); ４期更改で修正（JClass由来はコメントアウトで残す）
        BaseJTableDataModel model = new BaseJTableDataModel();// ４期更改で修正
        // 列幅
        int[] columnWidth = {70, 70, 130};
        BaseJTable table = new BaseJTable(model, columnWidth);// ４期更改で修正
        // カラムヘッダ行グループの生成
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(BIL_TABLE_COLUMN_SIZE);
        // 垂直スクロールバーを必要なときに設定
        // table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED); //4期更改で修正
        // ヘッダー用スクロールペイン（4期更改で修正）
        JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        sPaneHeader.setLocation(headerX, headerY);
        sPaneHeader.setSize(headerWidth, headerHeight);
        sPaneHeader.setViewportView(headerTable);
        sPaneHeader.setBorder(new LineBorder(Color.BLACK, 0));
        sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
        panel.add(sPaneHeader);

        // 本体用スクロールペイン（4期更改で修正）
        JScrollPane sPaneBody = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        sPaneBody.setLocation(bodyX, bodyY);
        sPaneBody.setSize(bodyWidth, bodyHeight);
        sPaneBody.setViewportView(bodyTable);
        sPaneBody.setBorder(new LineBorder(Color.BLACK, 0));
        sPaneBody.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
        panel.add(sPaneBody);
        // 選択できない状態にする
        table.setSelectionPolicy(JCTableEnum.SELECT_NONE);

        // カラムヘッダ行の生成
        BaseTableRow colRow = new BaseTableRow(BIL_TABLE_COLUMN_SIZE);
        for (int rowloop = 0; rowloop < BIL_TABLE_COLUMN_SIZE; rowloop++) {
            // カラムヘッダセルの値を設定
            colRow.setValueAt(BIL_TABLE_COLUMN_HEDAER[rowloop], rowloop);
            colRow.setCellStyleAt(getCellStyle(JLabel.CENTER, 0, 1), rowloop); // セルスタイルの設定
        }
        // カラムヘッダ行グループに追加する
        columnHeader.addTableRow(colRow);
        // 列幅
        int[] columnWidth = {30, 248, 30, 0};
        // テーブルへヘッダ行の設定
        table.setColumnHeader(columnHeader, columnWidth);
        // テーブルヘッダの高さを設定
        table.setPixelHeight(JCTableEnum.ALL, 21);

        // テーブルの設定
        table.setEnabled(true);
        table.setLocation(159, 20);
        table.setSize(331, 105);

        return table;
    }

    /**
     * <p>[概 要] ビルテーブルの行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param row 行データ
     * @return 行グループオブジェクト
     */
    private BaseTableRowGroup makeBilGroup(SetupAlarmConfirmMesrInfoCustTermBO row) {

        BaseTableRowGroup detailRowGroup = new BaseTableRowGroup(BIL_TABLE_COLUMN_SIZE);
        // グループ行内ループ
        BaseTableRow detailRow = new BaseTableRow(BIL_TABLE_COLUMN_SIZE);
        // 詳細行設定
        int columnCount = 0;
        // 選択チェックボックスを設定
        BaseCheckBox bilChkBox = new BaseCheckBox();
        if (row.getSetteiCd() == SetteiCdConstants.INDIVIDUAL) {
            bilChkBox.setSelected(true);
            // 選択チェックボックスに1つでもチェックがついていた場合、trueにセット
            selectedCheckBoxdFlag = true;
        }

        // 背景を透明にする
        bilChkBox.setOpaque(false);
        // ラジオボタンをセンタリングする
        bilChkBox.setHorizontalAlignment(JLabel.CENTER);

        detailRow.setValueAt(bilChkBox, columnCount++); // 選択チェックボックス
        detailRow.setValueAt(row.getSisnkaiNm(), columnCount++); // 資産管理会社名称

        if (row.getGykFlg() == 1) {
            detailRow.setValueAt("○", columnCount++); // 業拡
        } else {
            detailRow.setValueAt(null, columnCount++); // 業拡
        }

        detailRow.setValueAt(Integer.toString(row.getSisnkaiCd()), columnCount++); // 資産管理会社CD

        // 列ループ
        for (int rowloop = 0; rowloop < BIL_TABLE_COLUMN_SIZE; rowloop++) {
            // 行にスタイルを設定
            if (rowloop == 1) {
                detailRow.setCellStyleAt(getCellStyle(JLabel.LEFT, 1, 1), rowloop);
            } else {
                detailRow.setCellStyleAt(getCellStyle(JLabel.CENTER, 1, 1), rowloop);
            }
        }

        // 行グループに行を設定
        detailRowGroup.addTableRow(detailRow);

        return detailRowGroup;
    }

    /**
     * <p>[概 要] ビル(個別指定)設定バッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return ビル(個別指定)設定バッファテーブル
     */
    private BaseTable getBilKoBufferTable() {

        if (bilKoBufferTable == null) {
            // CWK2-0288SI4 修正開始
            // bilKoBufferTable = getBilKoTable();
            bilKoBufferTable = createBilKoTable();
            // CWK2-0288SI4 修正終了
        }
        return bilKoBufferTable;
    }


    /**
     * <p>[概 要] ビル(個別指定)設定テーブルを返します。</p>
     * <p>[詳 細] 必ずカラムヘッダーを設定して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return ビル(個別指定)設定テーブル
     */
    // CWK2-0288SI4 修正開始
    // private BaseTable getBilKoTermTable() {
    private BaseTable getBilKoTable() {
        // CWK2-0288SI4 修正終了

        if (bilKoTable == null) {
            // CWK2-0288SI4 修正開始
            // bilKoTable = getBilKoTable();
            bilKoTable = createBilKoTable();
            // CWK2-0288SI4 修正終了
            bilKoTable.setVisible(false);
        }
        return bilKoTable;
    }

    /**
     * <p>[概 要] ビル(個別指定)設定テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return ビル(個別指定)設定テーブル
     */
    // CWK2-0288SI4 修正開始
    // private BaseTable getBilKoTable() {
    private BaseTable createBilKoTable() {
        // CWK2-0288SI4 修正終了
        // テーブルの生成
        // BaseTable table = new BaseTable(); ４期更改で修正（JClass由来はコメントアウトで残す）
        BaseJTableDataModel model = new BaseJTableDataModel();// ４期更改で修正
        // 列幅
        int[] columnWidth = {70, 70, 130};
        BaseJTable table = new BaseJTable(model, columnWidth);// ４期更改で修正
        // 選択状態を暗くする
        table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());

        // カラムヘッダ行グループの生成
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(BIL_KO_TABLE_COLUMN_SIZE);
        // 垂直スクロールバーを必要なときに設定
        // table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED); //4期更改で修正
        // ヘッダー用スクロールペイン（4期更改で修正）
        JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        sPaneHeader.setLocation(headerX, headerY);
        sPaneHeader.setSize(headerWidth, headerHeight);
        sPaneHeader.setViewportView(headerTable);
        sPaneHeader.setBorder(new LineBorder(Color.BLACK, 0));
        sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
        panel.add(sPaneHeader);

        // 本体用スクロールペイン（4期更改で修正）
        JScrollPane sPaneBody = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        sPaneBody.setLocation(bodyX, bodyY);
        sPaneBody.setSize(bodyWidth, bodyHeight);
        sPaneBody.setViewportView(bodyTable);
        sPaneBody.setBorder(new LineBorder(Color.BLACK, 0));
        sPaneBody.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
        panel.add(sPaneBody);

        // カラムヘッダ行の生成
        BaseTableRow colRow = new BaseTableRow(BIL_KO_TABLE_COLUMN_SIZE);
        for (int rowloop = 0; rowloop < BIL_KO_TABLE_COLUMN_SIZE; rowloop++) {
            // カラムヘッダセルの値を設定
            colRow.setValueAt(BIL_KO_TABLE_COLUMN_HEDAER[rowloop], rowloop);
            colRow.setCellStyleAt(getCellStyle(JLabel.CENTER, 0, 1), rowloop); // セルスタイルの設定
        }
        // カラムヘッダ行グループに追加する
        columnHeader.addTableRow(colRow);
        // 列幅
        int[] columnWidth = {70, 70, 130, 165, 300, 0};
        // テーブルへヘッダ行の設定
        table.setColumnHeader(columnHeader, columnWidth);

        // テーブルの設定
        table.setEnabled(true);
        table.setBounds(10, 50, 790, 105);

        // マウスリスナーを登録する
        BilKoTableMouseListener mouseListener = new BilKoTableMouseListener();
        table.addMouseListener(mouseListener);

        return table;
    }

    /**
     * <p>[概 要] 設備設定バッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 設備設定バッファテーブル
     */
    private BaseTable getEquipSetupBufferTable() {

        if (equipSetupBufferTable == null) {
            // CWK2-0288SI4 修正開始
            // equipSetupBufferTable = getEquipSetupTable();
            equipSetupBufferTable = createEquipSetupTable();
            // CWK2-0288SI4 修正終了
        }
        return equipSetupBufferTable;
    }

    /**
     * <p>[概 要] 設備設定テーブルを返します。</p>
     * <p>[詳 細] 必ずカラムヘッダーを設定して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 設備設定テーブル
     */
    // CWK2-0288SI4 修正開始
    // private BaseTable getEquipSetupTermTable() {
    private BaseTable getEquipSetupTable() {
        // CWK2-0288SI4 修正終了

        if (equipSetupTable == null) {
            // CWK2-0288SI4 修正開始
            // equipSetupTable = getEquipSetupTable();
            equipSetupTable = createEquipSetupTable();
            // CWK2-0288SI4 修正終了
            equipSetupTable.setVisible(false);
        }
        return equipSetupTable;
    }

    /**
     * <p>[概 要] 設備設定テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 設備設定テーブル
     */
    // CWK2-0288SI4 修正開始
    // private BaseTable getEquipSetupTable() {
    private BaseTable createEquipSetupTable() {
        // CWK2-0288SI4 修正終了
        // テーブルの生成
        // BaseTable table = new BaseTable(); ４期更改で修正（JClass由来はコメントアウトで残す）
        BaseJTableDataModel model = new BaseJTableDataModel();// ４期更改で修正
        // 列幅
        int[] columnWidth = {70, 70, 130};
        BaseJTable table = new BaseJTable(model, columnWidth);// ４期更改で修正
        // カラムヘッダ行グループの生成
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(EQUIP_TABLE_COLUMN_SIZE);
        // 垂直スクロールバーを必要なときに設定
        // table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED); //4期更改で修正
        // ヘッダー用スクロールペイン（4期更改で修正）
        JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        sPaneHeader.setLocation(headerX, headerY);
        sPaneHeader.setSize(headerWidth, headerHeight);
        sPaneHeader.setViewportView(headerTable);
        sPaneHeader.setBorder(new LineBorder(Color.BLACK, 0));
        sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
        panel.add(sPaneHeader);

        // 本体用スクロールペイン（4期更改で修正）
        JScrollPane sPaneBody = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        sPaneBody.setLocation(bodyX, bodyY);
        sPaneBody.setSize(bodyWidth, bodyHeight);
        sPaneBody.setViewportView(bodyTable);
        sPaneBody.setBorder(new LineBorder(Color.BLACK, 0));
        sPaneBody.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
        panel.add(sPaneBody);

        // 選択できない状態にする
        table.setSelectionPolicy(JCTableEnum.SELECT_NONE);

        // カラムヘッダ行の生成
        BaseTableRow colRow = new BaseTableRow(EQUIP_TABLE_COLUMN_SIZE);
        for (int rowloop = 0; rowloop < EQUIP_TABLE_COLUMN_SIZE; rowloop++) {
            // カラムヘッダセルの値を設定
            colRow.setValueAt(EQUIP_TABLE_COLUMN_HEDAER[rowloop], rowloop);
            colRow.setCellStyleAt(getCellStyle(JLabel.CENTER, 0, 1), rowloop); // セルスタイルの設定
        }
        // カラムヘッダ行グループに追加する
        columnHeader.addTableRow(colRow);
        // 列幅
        int[] columnWidth = {30, 248, 30, 0};
        // テーブルへヘッダ行の設定
        table.setColumnHeader(columnHeader, columnWidth);
        // テーブルヘッダの高さを設定
        table.setPixelHeight(JCTableEnum.ALL, 21);

        // テーブルの設定
        table.setEnabled(true);
        table.setLocation(88, 20);
        table.setSize(327, 105);

        return table;
    }

    /**
     * <p>[概 要] セルスタイルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param horiznAlignment 水平位置設定
     * @param groundSetFlg    セル文字設定フラグ
     * @param colorStyle      文字色スタイル
     * @return セルスタイル
     */
    private BaseCellStyle getCellStyle(int horiznAlignment, int groundSetFlg,
            int colorStyle) {
        // セルスタイルの設定
        BaseCellStyle cellStyle = new BaseCellStyle(); // セルスタイルの生成
        cellStyle.setEditable(false); // セル編集可否設定
        if (horiznAlignment == JLabel.LEFT) {
            cellStyle.setHorizontalAlignment(JLabel.LEFT); // 水平位置設定(左詰)
        } else if (horiznAlignment == JLabel.RIGHT) {
            cellStyle.setHorizontalAlignment(JLabel.RIGHT); // 水平位置設定(右詰)
        } else if (horiznAlignment == JLabel.CENTER) {
            cellStyle.setHorizontalAlignment(JLabel.CENTER); // 水平位置設定(中央)
        }
        cellStyle.setVerticalAlignment(JLabel.CENTER); // 垂直位置設定(中央)
        if (groundSetFlg == 1) {
            if (colorStyle == 1) {
                cellStyle.setForeground(BaseColorConstants.FORE_WIDGETS); // セル文字色設定
            } else {
                cellStyle.setForeground(ScreenColorConstants.FORE_TEMPORARY_UPD); // セル文字色設定
            }
            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);
        } else {
            cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
        }
        return cellStyle;
    }

    /**
     * <p>[概 要] 終了時に呼ばれるメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    @Override
    public void closeActionPerformed() {
        DispMonitorAreaMesrInfoCustTermCL cl =
                (DispMonitorAreaMesrInfoCustTermCL) param.getFrame();
        cl.getInitInfomation();
        // 親画面を活性化します。
        parentFrame.setEnabled(true);

        dispose();

    }

    /**
     * <p>[概 要] 警報確認設定(災対・情報表示・お客様監視)画面に表示されているエリアテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたエリアテーブルのうち、このメソッドが呼び出された
     * 時点で警報確認設定(災対・情報表示・お客様監視)画面に表示されているエリアテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0288SI4 対応により追加。</p>
     *
     * @return 警報確認設定(災対・情報表示・お客様監視)画面に表示されているエリアテーブル
     */
    private BaseTable getVisibleAreaSetupTable() {

        // エリアテーブルが表示されているか判定
        if (getAreaSetupTable().isVisible()) {
            // エリアテーブルを返す。
            return getAreaSetupTable();
        } else {
            // エリアバッファテーブルを返す。
            return getAreaSetupBufferTable();
        }
    }

    /**
     * <p>[概 要] 子画面を表示できるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0127MA 対応により追加。</p>
     *
     * @return 子画面を表示できる場合は true、そうでなければ false
     */
    private boolean isShowChildFrame() {
        // ビル検索画面が表示中又は表示処理中／終了処理中の場合
        if (blSrchCL != null && blSrchCL.isDisplayable()) {
            return false;
        }

        // 全ての子画面が非表示又は表示処理／終了処理が完了している場合
        return true;
    }

    /**
     * <p>[概 要] 警報確認設定(災対・情報表示・お客様監視)画面に表示されているビルテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたビルテーブルのうち、このメソッドが呼び出された
     * 時点で警報確認設定(災対・情報表示・お客様監視)画面に表示されているビルテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0288SI4 対応により追加。</p>
     *
     * @return 警報確認設定(災対・情報表示・お客様監視)画面に表示されているビルテーブル
     */
    private BaseTable getVisibleBilSetupTable() {

        // ビルテーブルが表示されているか判定
        if (getBilSetupTable().isVisible()) {
            // ビルテーブルを返す。
            return getBilSetupTable();
        } else {
            // ビルバッファテーブルを返す。
            return getBilSetupBufferTable();
        }
    }

    /**
     * <p>[概 要] 警報確認設定(災対・情報表示・お客様監視)画面に表示されているビル(個別指定)テーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたビル(個別指定)テーブルのうち、このメソッドが呼び出された
     * 時点で警報確認設定(災対・情報表示・お客様監視)画面に表示されているビル(個別指定)テーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0288SI4 対応により追加。</p>
     *
     * @return 警報確認設定(災対・情報表示・お客様監視)画面に表示されているビル(個別指定)テーブル
     */
    private BaseTable getVisibleBilKoTable() {

        // ビル(個別指定)テーブルが表示されているか判定
        if (getBilKoTable().isVisible()) {
            // ビル(個別指定)テーブルを返す。
            return getBilKoTable();
        } else {
            // ビル(個別指定)バッファテーブルを返す。
            return getBilKoBufferTable();
        }
    }

    /**
     * <p>[概 要] 警報確認設定(災対・情報表示・お客様監視)画面に表示されている設備設定テーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされた設備設定テーブルのうち、このメソッドが呼び出された
     * 時点で警報確認設定(災対・情報表示・お客様監視)画面に表示されている設備設定テーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0288SI4 対応により追加。</p>
     *
     * @return 警報確認設定(災対・情報表示・お客様監視)画面に表示されている設備設定テーブル
     */
    private BaseTable getVisibleEquipSetupTable() {

        // ビル(個別指定)テーブルが表示されているか判定
        if (getEquipSetupTable().isVisible()) {
            // ビル(個別指定)テーブルを返す。
            return getEquipSetupTable();
        } else {
            // ビル(個別指定)バッファテーブルを返す。
            return getEquipSetupBufferTable();
        }
    }

    /**
     * <p>[概 要] 初期情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getInitInfomation() {

        // メッセージを生成
        reqMessage = new SetupAlarmConfirmMesrInfoCustTermBO();
        // 処理Idの設定
        reqMessage.setProcessId("init");

        // 初期情報取得のイベント処理を非同期で行うスレッド
        SetupAlarmConfirmMesrInfoCustTermEventThread thread =
                new SetupAlarmConfirmMesrInfoCustTermEventThread(this, reqMessage);
        thread.start();
    }

    /**
     * <p>[概 要] 監視区域設定登録処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void entrySetupMonitorArea() {

        // メッセージを生成
        reqMessage = new SetupAlarmConfirmMesrInfoCustTermBO();
        // 処理Idの設定
        reqMessage.setProcessId("ent");

        // 資産管理会社識別をセット
        if (billsisanRadioButton.isSelected()) {
            // ビル資産が選択されていた場合、資産管理会社識別にビルをセット
            reqMessage.setSisnkaiSbt(SISNKAI_SBT_BIL);
        } else if (equipBilRadioButton.isSelected()) {
            // 設備資産が選択されていた場合、資産管理会社識別に設備をセット
            reqMessage.setSisnkaiSbt(SISNKAI_SBT_EQUIP);
        }

        // 登録情報をセット
        reqMessage.setDetail(entryTsKanAreaList); // エリア～ビル設定情報
        reqMessage.setBilKodetail(bilKoList); // ビル(個別指定)設定
        reqMessage.setBildetail(bilColList); // エリア～ビル設定のビル
        reqMessage.setEquipdetail(equipColList); // 設備設定
        reqMessage.setKeihousbtDetail(ararmSbtList); // 警報種別設定
        reqMessage.setTikitansisbtDetail(tikiSbtList); // 端子種別設定

        // 東西識別CDと激甚フラグをセット
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

        // OPC区分
        int opcKbn = Integer.parseInt(clientInfo.getConnOpcKbn());
        reqMessage.setOpcKbn(opcKbn);
        reqMessage.setAllAreasClientFlg(clientInfo.isAllAreasClient());

        // 運用状態フラグの設定
        reqMessage.setOperationFlg(operationFlg);

        // 監視区域設定登録のイベント処理を非同期で行うスレッド
        SetupAlarmConfirmMesrInfoCustTermEventThread thread =
                new SetupAlarmConfirmMesrInfoCustTermEventThread(this, reqMessage);
        thread.start();
    }


    /**
     * <p>[概 要] コンボボックス情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param cmbFlg コンボボックス種別フラグ
     */
    public void getComboboxInfomation(int cmbFlg) {

        // メッセージを生成
        reqMessage = new SetupAlarmConfirmMesrInfoCustTermBO();
        // 処理Idの設定
        reqMessage.setProcessId("tkeCmb");
        // コンボボックスフラグの設定
        reqMessage.setCmbFlg(cmbFlg);
        //
        if (cmbFlg == SetteiCdConstants.REGION) {
            // エリアコンボボックスのブロック支店CDをセットする
            reqMessage.setSitenCd(Integer.parseInt(areaComboBox.getSelectedCode()));
        } else if (cmbFlg == SetteiCdConstants.SC) {
            // 県域コンボボックスの県域支店CDをセットする
            reqMessage.setSitenCd(Integer.parseInt(areaComboBox.getSelectedCode()));
            reqMessage.setEigyoCd(Integer.parseInt(prefectureComboBox.getSelectedCode()));
        }

        // コンボボックス情報取得のイベント処理を非同期で行うスレッド
        SetupAlarmConfirmMesrInfoCustTermEventThread thread =
                new SetupAlarmConfirmMesrInfoCustTermEventThread(this, reqMessage);
        thread.start();
    }

    /**
     * <p>[概 要] 結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param resMessage 結果電文
     */
    protected void executeInfoDisp(SetupAlarmConfirmMesrInfoCustTermBO resMessage) {
        // CWK2-0034FC 修正開始
        // ウィンドウが初期表示の場合のみフラグにfalseを設定する。
        if (nowFirstOpen) {
            nowFirstOpen = false;
        }
        // CWK2-0034FC 修正終了
        dialog = null;
        // 初期情報反映
        if ("init".equals(resMessage.getProcessId())) {
            // CWK2-0288SI4 修正開始
            // //テーブルのクリア
            // areaSetupTable.removeAllData();
            // bilSetupTable.removeAllData();
            // equipSetupTable.removeAllData();
            // bilKoTable.removeAllData();
            //
            // SwingUtilities.invokeLater(new Runnable() {
            // public void run() {
            // //各テーブルの非表示
            // getAreaSetupBufferTable().setVisible(true);
            // getAreaSetupTermTable().setVisible(false);
            // getBilSetupBufferTable().setVisible(true);
            // getBilSetupTermTable().setVisible(false);
            // getBilKoBufferTable().setVisible(true);
            // getBilKoTermTable().setVisible(false);
            // getEquipSetupBufferTable().setVisible(true);
            // getEquipSetupTermTable().setVisible(false);
            // }
            // });
            //
            // areaColList = resMessage.getDetail();
            // // 詳細行を設定する
            //
            // BaseTableRowGroup[] areaColListTableRow = new
            // BaseTableRowGroup[areaColList.size()];
            // for (int i = 0; i < areaColList.size(); i++) {
            // areaColListTableRow[i] =
            // makeGroup((SetupAlarmConfirmMesrInfoCustTermBO)(areaColList.get(i)), 1, 0);
            // }
            // // テーブルに追加。
            // getAreaSetupTermTable().addTableRowGroups(areaColListTableRow);
            //
            // bilColList = resMessage.getBildetail();
            // //選択チェックボックスフラグ初期化
            // selectedCheckBoxdFlag = false;
            //
            // //ビルテーブルのテーブル詳細を作成
            // if (bilColList != null) {
            // //ラジオボタン.ビル資産、設備資産が選択されている場合、詳細行を作成
            // BaseTableRowGroup[] tableRow = new BaseTableRowGroup[bilColList.size()];
            // for (int i = 0; i < bilColList.size(); i++) {
            // tableRow[i] =
            // makeBilGroup((SetupAlarmConfirmMesrInfoCustTermBO)(bilColList.get(i)));
            // }
            // // テーブルに追加。
            // getBilSetupTermTable().addTableRowGroups(tableRow);
            // }
            //
            // //業拡設備ありの場合
            // if (resMessage.getSetteiCd() == SetteiCdConstants.EXBIZ_EQUIP_ON) {
            // gyokakuRadioButton.setSelected(true);
            // //ビルテーブルを非活性にする
            // bilSetupTable.setEnabled(false);
            // setCheckBoxEnabled(SetteiCdConstants.BUILDING, false);
            //
            // //全ビルの場合
            // } else if (!selectedCheckBoxdFlag) {
            // allBillRadioButton.setSelected(true);
            // //ビルテーブルを非活性にする
            // bilSetupTable.setEnabled(false);
            // setCheckBoxEnabled(SetteiCdConstants.BUILDING, false);
            // //資産管理会社識別がビルの場合
            // } else if (resMessage.getSisnkaiSbt() == SISNKAI_SBT_BIL) {
            // billsisanRadioButton.setSelected(true);
            // //資産管理会社識別が設備の場合
            // } else if (resMessage.getSisnkaiSbt() == SISNKAI_SBT_EQUIP) {
            // equipBilRadioButton.setSelected(true);
            // }
            //
            // //ビル(個別指定)設定の詳細行を作成
            // bilKoColList = resMessage.getBilKodetail();
            // // 詳細行を設定する
            // BaseTableRowGroup[] bilKoColListTableRow = new
            // BaseTableRowGroup[bilKoColList.size()];
            // for (int i = 0; i < bilKoColList.size(); i++) {
            // bilKoColListTableRow[i]
            // = makeGroup((SetupAlarmConfirmMesrInfoCustTermBO)(bilKoColList.get(i)), 1,
            // 1);
            // }
            // // 設備テーブルに追加。
            // getBilKoTermTable().addTableRowGroups(bilKoColListTableRow);
            //
            // equipColList = resMessage.getEquipdetail();
            // //選択チェックボックスフラグ初期化
            // selectedCheckBoxdFlag = false;
            // //設備テーブルの詳細行を作成
            // BaseTableRowGroup[] tableRow = new BaseTableRowGroup[equipColList.size()];
            // for (int i = 0; i < equipColList.size(); i++) {
            // tableRow[i] =
            // makeBilGroup((SetupAlarmConfirmMesrInfoCustTermBO)(equipColList.get(i)));
            // }
            // // 設備テーブルに追加。
            // getEquipSetupTermTable().addTableRowGroups(tableRow);
            //
            // //選択チェックボックスにひとつもチェックがついていない場合
            // if (!selectedCheckBoxdFlag) {
            // allequipRadioButton.setSelected(true);
            // //設備テーブルを非活性にする
            // equipSetupTable.setEnabled(false);
            // setCheckBoxEnabled(SetteiCdConstants.EQUIPMENT, false);
            // } else {
            // setubisisanRadioButton.setSelected(true);
            // }
            //
            // // エリアコンボボックスに表示する値を取得する。
            // setAreaComboBoxItem(resMessage.getAreaComboboxDetail());
            //
            // //県域、サービスセンタ、ビルのコンボボックスを非活性にする
            // setDisableCombobox();
            //
            // //エリアコンボボックスにアクションリスナを設定する
            // areaComboBox.addActionListener(new ActionListener() {
            // public void actionPerformed(ActionEvent e) {
            // // 県域コンボボックスに表示する値を取得する。
            // if (areaComboBox.getSelectedCode() != null) {
            // //追加ボタンを活性にする。
            // addButton.setEnabled(true);
            // getComboboxInfomation(SetteiCdConstants.REGION);
            // } else {
            // //追加ボタンを非活性にする。
            // addButton.setEnabled(false);
            // //県域,サービスセンタ,ビルを非活性にする
            // prefectureComboBox.setEnabled(false);
            // scComboBox.setEnabled(false);
            // //サービスセンタ,ビルの選択を０番目に設定
            // prefectureComboBox.setSelectedIndex(0);
            // scComboBox.setSelectedIndex(0);
            //
            // }
            // }
            // });
            // //県域コンボボックスにアクションリスナを設定する
            // prefectureComboBox.addActionListener(new ActionListener() {
            // public void actionPerformed(ActionEvent e) {
            // // サービスセンターコンボボックスに表示する値を取得する。
            // if (prefectureComboBox.getSelectedCode() != null) {
            // getComboboxInfomation(SetteiCdConstants.SC);
            // } else {
            // //サービスセンタ,ビルを非活性にする
            // scComboBox.setEnabled(false);
            // //サービスセンタ,ビルの選択を０番目に設定
            // scComboBox.setSelectedIndex(0);
            // }
            // }
            // });
            //
            //
            // //警報種別設定の詳細行を設定
            // setAlarmSbtInfomation(resMessage.getKeihousbtDetail());
            //
            // //端子種別設定の詳細行を設定
            // setTikiSbtInfomation(resMessage.getTikitansisbtDetail());
            //
            // SwingUtilities.invokeLater(new Runnable() {
            // public void run() {
            // //各テーブルの表示
            // getAreaSetupTermTable().setVisible(true);
            // getAreaSetupBufferTable().setVisible(false);
            // getBilSetupTermTable().setVisible(true);
            // getBilSetupBufferTable().setVisible(false);
            // getBilKoTermTable().setVisible(true);
            // getBilKoBufferTable().setVisible(false);
            // getEquipSetupTermTable().setVisible(true);
            // getEquipSetupBufferTable().setVisible(false);
            // }
            // });
            // 初期情報編集処理
            executeInfoDispInit(resMessage);
            // CWK2-0288SI4 修正終了

            // コンボボックス情報取得処理
        } else if ("tkeCmb".equals(resMessage.getProcessId())) {

            // 県域コンボボックスの取得処理の場合
            if (resMessage.getCmbFlg() == SetteiCdConstants.REGION) {
                // 県域コンボボックスに表示する値を取得する。
                setPrefectureComboBoxItem(resMessage.getEigyoComboboxDetail());

                // サービスセンタコンボボックスの取得処理の場合
            } else if (resMessage.getCmbFlg() == SetteiCdConstants.SC) {
                // コンボボックスに表示する値を取得する。
                setScComboboxItem(resMessage.getScComboboxDetail());

            }
        } else if ("ent".equals(resMessage.getProcessId())) {
            // 初期情報編集処理
            executeInfoDispInit(resMessage);
        }
    }

    /**
     * <p>[概 要] 初期情報取得の結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param resMessage 結果電文
     */
    private void executeInfoDispInit(SetupAlarmConfirmMesrInfoCustTermBO resMessage) {
        // CWK2-0288SI4 修正開始
        // テーブルのクリア
        // areaSetupTable.removeAllData();
        // bilSetupTable.removeAllData();
        // equipSetupTable.removeAllData();
        // bilKoTable.removeAllData();
        // 表示されているエリアテーブル
        final BaseTable visibleAreaTable;
        // 表示されていないエリアテーブル
        final BaseTable notVisibleAreaTable;
        // 表示されているビルテーブル
        final BaseTable visibleBilTable;
        // 表示されていないビルテーブル
        final BaseTable notVisibleBilTable;
        // 表示されているビル(個別指定)テーブル
        final BaseTable visibleBilKoTable;
        // 表示されていないビル(個別指定)テーブル
        final BaseTable notVisibleBilKoTable;
        // 表示されている設備テーブル
        final BaseTable visibleEquipTable;
        // 表示されていない設備テーブル
        final BaseTable notVisibleEquipTable;

        // 表示されているエリアテーブルを判定
        if (getAreaSetupTable().isVisible()) {
            visibleAreaTable = getAreaSetupTable();
            notVisibleAreaTable = getAreaSetupBufferTable();
        } else {
            visibleAreaTable = getAreaSetupBufferTable();
            notVisibleAreaTable = getAreaSetupTable();
        }

        // 表示されているビルテーブルを判定
        if (getBilSetupTable().isVisible()) {
            visibleBilTable = getBilSetupTable();
            notVisibleBilTable = getBilSetupBufferTable();
        } else {
            visibleBilTable = getBilSetupBufferTable();
            notVisibleBilTable = getBilSetupTable();
        }

        // 表示されているビル(個別指定)テーブルを判定
        if (getBilKoTable().isVisible()) {
            visibleBilKoTable = getBilKoTable();
            notVisibleBilKoTable = getBilKoBufferTable();
        } else {
            visibleBilKoTable = getBilKoBufferTable();
            notVisibleBilKoTable = getBilKoTable();
        }

        // 表示されている設備テーブルを判定
        if (getEquipSetupTable().isVisible()) {
            visibleEquipTable = getEquipSetupTable();
            notVisibleEquipTable = getEquipSetupBufferTable();
        } else {
            visibleEquipTable = getEquipSetupBufferTable();
            notVisibleEquipTable = getEquipSetupTable();
        }
        // CWK2-0288SI4 修正終了

        areaColList = resMessage.getDetail();
        // CWK2-0288SI4 削除開始
        // SwingUtilities.invokeLater(new Runnable() {
        // public void run() {
        // getAreaSetupBufferTable().setVisible(true);
        // getAreaSetupTermTable().setVisible(false);
        // }
        // });
        // CWK2-0288SI4 削除終了
        // 詳細行を設定する
        BaseTableRowGroup[] areaColListTableRow =
                new BaseTableRowGroup[areaColList.size()];
        for (int i = 0; i < areaColList.size(); i++) {
            areaColListTableRow[i] = makeGroup(
                    (SetupAlarmConfirmMesrInfoCustTermBO) (areaColList.get(i)), 1, 0);
        }
        // テーブルに追加。
        // CWK2-0288SI4 修正開始
        // getAreaSetupTermTable().addTableRowGroups(areaColListTableRow);
        // SwingUtilities.invokeLater(new Runnable() {
        // public void run() {
        // getAreaSetupTermTable().setVisible(true);
        // getAreaSetupBufferTable().setVisible(false);
        // }
        // });
        notVisibleAreaTable.addTableRowGroups(areaColListTableRow);
        // CWK2-0288SI4 修正終了

        bilColList = resMessage.getBildetail();
        // 選択チェックボックスフラグ初期化
        selectedCheckBoxdFlag = false;

        // ビルテーブルのテーブル詳細を作成
        if (bilColList != null) {
            // ラジオボタン.ビル資産、設備資産が選択されている場合、詳細行を作成
            // CWK2-0288SI4 削除開始
            // SwingUtilities.invokeLater(new Runnable() {
            // public void run() {
            // getBilSetupBufferTable().setVisible(true);
            // getBilSetupTermTable().setVisible(false);
            // }
            // });
            // CWK2-0288SI4 削除終了
            BaseTableRowGroup[] tableRow = new BaseTableRowGroup[bilColList.size()];
            for (int i = 0; i < bilColList.size(); i++) {
                tableRow[i] = makeBilGroup(
                        (SetupAlarmConfirmMesrInfoCustTermBO) (bilColList.get(i)));
            }
            // ビルテーブルに追加。
            // CWK2-0288SI4 修正開始
            // getBilSetupTermTable().addTableRowGroups(tableRow);
            // SwingUtilities.invokeLater(new Runnable() {
            // public void run() {
            // getBilSetupTermTable().setVisible(true);
            // getBilSetupBufferTable().setVisible(false);
            // }
            // });
            notVisibleBilTable.addTableRowGroups(tableRow);
            // CWK2-0288SI4 修正終了
        }

        // 業拡設備ありの場合
        if (resMessage.getSetteiCd() == SetteiCdConstants.EXBIZ_EQUIP_ON) {
            gyokakuRadioButton.setSelected(true);
            // CWK2-0288SI4 修正開始
            // ビルテーブルを非活性にする
            // bilSetupTable.setEnabled(false);
            // setCheckBoxEnabled(SetteiCdConstants.BUILDING, false);
            setCheckBoxEnabled(notVisibleBilTable, false);
            // CWK2-0288SI4 修正終了
            // 全ビルの場合
        } else if (!selectedCheckBoxdFlag) {
            allBillRadioButton.setSelected(true);
            // CWK2-0288SI4 修正開始
            // ビルテーブルを非活性にする
            // bilSetupTable.setEnabled(false);
            // setCheckBoxEnabled(SetteiCdConstants.BUILDING, false);
            setCheckBoxEnabled(notVisibleBilTable, false);
            // CWK2-0288SI4 修正終了
        } else if (resMessage.getSisnkaiSbt() == SISNKAI_SBT_BIL) {
            // 資産管理会社識別がビルの場合
            billsisanRadioButton.setSelected(true);
        } else if (resMessage.getSisnkaiSbt() == SISNKAI_SBT_EQUIP) {
            // 資産管理会社識別が設備の場合
            equipBilRadioButton.setSelected(true);
        }

        bilKoColList = resMessage.getBilKodetail();
        // CWK2-0288SI4 削除開始
        // ビル(個別指定)設定の詳細行を作成
        // SwingUtilities.invokeLater(new Runnable() {
        // public void run() {
        // getBilKoBufferTable().setVisible(true);
        // getBilKoTermTable().setVisible(false);
        // }
        // });
        // CWK2-0288SI4 削除終了
        BaseTableRowGroup[] bilKoColListTableRow =
                new BaseTableRowGroup[bilKoColList.size()];
        for (int i = 0; i < bilKoColList.size(); i++) {
            bilKoColListTableRow[i] = makeGroup(
                    (SetupAlarmConfirmMesrInfoCustTermBO) (bilKoColList.get(i)), 1, 1);
        }
        // 設備テーブルに追加。
        // CWK2-0288SI4 修正開始
        // getBilKoTermTable().addTableRowGroups(bilKoColListTableRow);
        // SwingUtilities.invokeLater(new Runnable() {
        // public void run() {
        // getBilKoTermTable().setVisible(true);
        // getBilKoBufferTable().setVisible(false);
        // }
        // });
        notVisibleBilKoTable.addTableRowGroups(bilKoColListTableRow);
        // CWK2-0288SI4 修正終了

        equipColList = resMessage.getEquipdetail();
        // 選択チェックボックスフラグ初期化
        selectedCheckBoxdFlag = false;
        // CWK2-0288SI4 削除開始
        // //設備テーブルの詳細行を作成
        // getEquipSetupBufferTable().setVisible(true);
        // getEquipSetupTermTable().setVisible(false);
        // CWK2-0288SI4 削除終了
        BaseTableRowGroup[] tableRow = new BaseTableRowGroup[equipColList.size()];
        for (int i = 0; i < equipColList.size(); i++) {
            tableRow[i] = makeBilGroup(
                    (SetupAlarmConfirmMesrInfoCustTermBO) (equipColList.get(i)));
        }
        // 設備テーブルに追加。
        // CWK2-0288SI4 修正開始
        // getEquipSetupTermTable().addTableRowGroups(tableRow);
        // SwingUtilities.invokeLater(new Runnable() {
        // public void run() {
        // getEquipSetupTermTable().setVisible(true);
        // getEquipSetupBufferTable().setVisible(false);
        // }
        // });
        notVisibleEquipTable.addTableRowGroups(tableRow);
        // CWK2-0288SI4 修正終了

        // 選択チェックボックスにひとつもチェックがついていない場合
        if (!selectedCheckBoxdFlag) {
            allequipRadioButton.setSelected(true);
            // CWK2-0288SI4 修正開始
            // 設備テーブルを非活性にする
            // equipSetupTable.setEnabled(false);
            // setCheckBoxEnabled(SetteiCdConstants.EQUIPMENT, false);
            setCheckBoxEnabled(notVisibleEquipTable, false);
            // CWK2-0288SI4 修正開始
        } else {
            setubisisanRadioButton.setSelected(true);
        }

        // エリアコンボボックスに表示する値を取得する。
        setAreaComboBoxItem(resMessage.getAreaComboboxDetail());

        // 県域、サービスセンタ、ビルのコンボボックスを非活性にする
        setDisableCombobox();

        // CWK2-0288SI4 修正開始
        // //エリアコンボボックスにアクションリスナを設定する
        // areaComboBox.addActionListener(new ActionListener() {
        // public void actionPerformed(ActionEvent e) {
        // // 県域コンボボックスに表示する値を取得する。
        // if (areaComboBox.getSelectedCode() != null) {
        // //追加ボタンを活性にする。
        // addButton.setEnabled(true);
        // getComboboxInfomation(SetteiCdConstants.REGION);
        // } else {
        // //追加ボタンを非活性にする。
        // addButton.setEnabled(false);
        // //県域,サービスセンタ,ビルを非活性にする
        // prefectureComboBox.setEnabled(false);
        // scComboBox.setEnabled(false);
        // //サービスセンタ,ビルの選択を０番目に設定
        // prefectureComboBox.setSelectedIndex(0);
        // scComboBox.setSelectedIndex(0);
        //
        // }
        // }
        // });
        // //県域コンボボックスにアクションリスナを設定する
        // prefectureComboBox.addActionListener(new ActionListener() {
        // public void actionPerformed(ActionEvent e) {
        // // サービスセンターコンボボックスに表示する値を取得する。
        // if (prefectureComboBox.getSelectedCode() != null) {
        // getComboboxInfomation(SetteiCdConstants.SC);
        // } else {
        // //サービスセンタ,ビルを非活性にする
        // scComboBox.setEnabled(false);
        // //サービスセンタ,ビルの選択を０番目に設定
        // scComboBox.setSelectedIndex(0);
        // }
        // }
        // });
        // CWK2-0288SI4 修正開始


        // 警報種別設定の詳細行を設定
        setAlarmSbtInfomation(resMessage.getKeihousbtDetail());

        // 端子種別設定の詳細行を設定
        setTikiSbtInfomation(resMessage.getTikitansisbtDetail());

        // CWK2-0288SI4 追加開始
        try {
            // AWTイベントディスパッチで非同期に実行
            SwingUtilities.invokeAndWait(() -> {
                notVisibleAreaTable.setVisible(true);
                visibleAreaTable.setVisible(false);
                notVisibleBilTable.setVisible(true);
                visibleBilTable.setVisible(false);
                notVisibleBilKoTable.setVisible(true);
                visibleBilKoTable.setVisible(false);
                notVisibleEquipTable.setVisible(true);
                visibleEquipTable.setVisible(false);
            });
        } catch (InterruptedException e) {
            // 対応する必要はありません
        } catch (InvocationTargetException e) {
            // 対応する必要はありません
        }
        visibleAreaTable.removeAllData();
        visibleBilTable.removeAllData();
        visibleBilKoTable.removeAllData();
        visibleEquipTable.removeAllData();
        // CWK2-0288SI4 追加終了
    }

    /**
     * <p>[概 要] 画面を非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setErrorEnabled() {
        // CWK2-0034FC 修正開始
        isWindowClose = true; // ウィンドウクローズ判定フラグに閉じる設定する。
        // CWK2-0034FC 修正終了

        areaComboBox.setEnabled(false); // エリアコンボボックスを非活性
        prefectureComboBox.setEnabled(false); // 県域コンボボックスを非活性
        scComboBox.setEnabled(false); // サービスセンタコンボボックスを非活性
        addButton.setEnabled(false); // 追加ボタンを非活性
        bilSeachButton.setEnabled(false); // ビル検索ボタンを非活性
        entryButton.setEnabled(false); // 登録ボタンを非活性
        allBillRadioButton.setEnabled(false); // 全ビルラジオボタンを非活性
        billsisanRadioButton.setEnabled(false); // ビル資産ラジオボタンを非活性
        gyokakuRadioButton.setEnabled(false); // 業拡有りビルラジオボタンを非活性
        allequipRadioButton.setEnabled(false); // 全設備ラジオボタンを非活性
        equipBilRadioButton.setEnabled(false); // 設備資産（ビルテーブル）ラジオボタンを非活性
        setubisisanRadioButton.setEnabled(false); // 設備資産（設備テーブル）ラジオボタンを非活性
        // CWK2-0288SI4 修正開始
        // setCheckBoxEnabled(SetteiCdConstants.BUILDING, false); //ビルテーブルのチェックボックスを非活性
        // setCheckBoxEnabled(SetteiCdConstants.EQUIPMENT, false); //設備テーブルのチェックボックスを非活性
        // bilSetupTable.setEnabled(false); //ビルテーブルを非活性
        // equipSetupTable.setEnabled(false); //設備テーブルを非活性
        setCheckBoxEnabled(getVisibleBilSetupTable(), false); // ビルテーブルのチェックボックスを非活性
        setCheckBoxEnabled(getVisibleEquipSetupTable(), false); // 設備テーブルのチェックボックスを非活性
        getVisibleBilSetupTable().setEnabled(false); // ビルテーブルを非活性
        getVisibleEquipSetupTable().setEnabled(false); // 設備テーブルを非活性
        // CWK2-0288SI4 修正終了
        smjCheckBox.setEnabled(false); // SMJチェックボックスを非活性
        mjCheckBox.setEnabled(false); // MJチェックボックスを非活性
        mnCheckBox.setEnabled(false); // MNチェックボックスを非活性
        stCheckBox.setEnabled(false); // STチェックボックスを非活性
        powerfailCheckBox.setEnabled(false); // 停電チェックボックスを非活性
        commTrblCheckBox.setEnabled(false); // 通信異常チェックボックスを非活性
        storageDischargeCheckBox.setEnabled(false); // 蓄電池放電チェックボックスを非活性
        storageChargeCheckBox.setEnabled(false); // 蓄電池充電チェックボックスを非活性
        engTrblCheckBox.setEnabled(false); // エンジンチェックボックス故障を非活性
        engOpeCheckBox.setEnabled(false); // エンジン運転チェックボックス
        gyokakuLabel.setEnabled(false);
        closeButton.requestFocus(); // フォーカスを閉じるボタンに設定

    }

    /**
     * <p>[概 要] 画面情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void frameClear() {

        areaComboBox.removeAllItems();
        prefectureComboBox.removeAllItems();
        scComboBox.removeAllItems();
        // CWK2-0288SI4 修正開始
        // areaSetupTable.removeAllData();
        // bilSetupTable.removeAllData();
        // equipSetupTable.removeAllData();
        // bilKoTable.removeAllData();
        getVisibleAreaSetupTable().removeAllData();
        getVisibleBilSetupTable().removeAllData();
        getVisibleEquipSetupTable().removeAllData();
        getVisibleBilKoTable().removeAllData();
        // CWK2-0288SI4 修正終了
        smjCheckBox.removeAll();
        mjCheckBox.removeAll();
        mnCheckBox.removeAll();
        stCheckBox.removeAll();
        powerfailCheckBox.removeAll();
        commTrblCheckBox.removeAll();
        storageDischargeCheckBox.removeAll();
        storageChargeCheckBox.removeAll();
        engTrblCheckBox.removeAll();
        engOpeCheckBox.removeAll();

    }

    /**
     * <p>[概 要] エリアテーブルのコンテキストポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return エリアポップアップメニュー
     */
    private BasePopupMenu getPopupMenuArea() {
        if (popupMenuArea == null) {
            removeMenuItm = new BaseMenuItem("削除");
            removeMenuItm.addActionListener(e -> removeAreaSetupInfo(1));
            popupMenuArea = new BasePopupMenu();
            popupMenuArea.add(removeMenuItm);
        }
        return popupMenuArea;
    }

    /**
     * <p>[概 要] ビルテーブルコンテキストポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return ビルポップアップメニュー
     */
    private BasePopupMenu getPopupMenuBil() {
        if (popupMenuBil == null) {
            removeMenuItm = new BaseMenuItem("削除");
            removeMenuItm.addActionListener(e -> removeAreaSetupInfo(2));
            popupMenuBil = new BasePopupMenu();
            popupMenuBil.add(removeMenuItm);
        }
        return popupMenuBil;
    }

    /**
     * <p>[概 要] ダイアログを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param dialogMessageId   メッセージID
     * @param dialogMessageType メッセージタイプ
     * @param dialogMessage     ダイアログ表示メッセージ
     * @param buttonKind        ボタン種別
     * @return ダイアログ
     */
    private BaseDialog getDialog(String dialogMessageId,
            int dialogMessageType,
            int buttonKind,
            String[] dialogMessage) {


        // ダイアログの取得
        BaseDialog commonDialog = BaseDialog.createDialog(this,
                this.getTitle(),
                null,
                buttonKind,
                dialogMessageType,
                dialogMessageId,
                dialogMessage);
        return commonDialog;
    }

    /**
     * <p>[概 要] エリア設定テーブルにエリアを追加する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void addAreaSetupTable() {

        SetupAlarmConfirmMesrInfoCustTermBO bo =
                new SetupAlarmConfirmMesrInfoCustTermBO();

        // ブロック支店
        bo.setSitenNm(areaComboBox.getSelectedItem().toString());
        bo.setSitenCd(Integer.parseInt(areaComboBox.getSelectedCode().toString()));

        // 県域支店
        if (prefectureComboBox.getSelectedCode() != null) {
            bo.setEigyoNm(prefectureComboBox.getSelectedItem().toString());
            bo.setEigyoCd(
                    Integer.parseInt(prefectureComboBox.getSelectedCode().toString()));
        } else {
            bo.setEigyoNm("");
            bo.setEigyoCd(0);
        }
        // サービスセンタ
        if (scComboBox.getSelectedCode() != null) {
            bo.setScNm(scComboBox.getSelectedItem().toString());
            bo.setScCd(Integer.parseInt(scComboBox.getSelectedCode().toString()));
        } else {
            bo.setScNm("");
            bo.setScCd(0);
        }

        // CWK2-0288SI4 修正開始
        // getAreaSetupBufferTable().setVisible(true);
        // getAreaSetupTermTable().setVisible(false);
        // //エリアテーブルに行をソートしながら追加する
        // getAreaSetupTermTable().compareAdditionTableRowGroup(makeGroup(bo, 2, 0));
        // getAreaSetupTermTable().setVisible(true);
        // getAreaSetupBufferTable().setVisible(false);
        // エリアテーブルに行をソートしながら追加する
        getVisibleAreaSetupTable().compareAdditionTableRowGroup(makeGroup(bo, 2, 0));
        // CWK2-0288SI4 修正終了

    }

    /**
     * <p>[概 要] エリア、県域、サービスセンタ、ビルコンボボックスの情報を追加チェック用に編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 追加エリアビル詳細
     */
    private SetupAlarmConfirmMesrInfoCustTermBO editComboForRepeatAreaSetupTable() {

        SetupAlarmConfirmMesrInfoCustTermBO editBo =
                new SetupAlarmConfirmMesrInfoCustTermBO();

        // エリアコンボボックスに値をセット
        editBo.setSitenCd(Integer.parseInt(areaComboBox.getSelectedCode().toString()));

        // 県域コンボボックスが選択されていない場合、nullが入っているので、"0"をセットする(nullポインタエラー避け)
        if (prefectureComboBox.getSelectedCode() == null) {
            editBo.setEigyoCd(0);
        } else {
            editBo.setEigyoCd(Integer.parseInt(prefectureComboBox.getSelectedCode()));
        }

        // サービスセンタコンボボックスが選択されていない場合、nullが入っているので、"0"をセットする(nullポインタエラー避け)
        if (scComboBox.getSelectedCode() == null) {
            editBo.setScCd(0);
        } else {
            editBo.setScCd(Integer.parseInt(scComboBox.getSelectedCode()));
        }

        return editBo;

    }


    /**
     * <p>[概 要] 追加する行がエリア設定テーブルに存在するかどうかチェック処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param addData 追加データ
     * @return 追加チェック結果
     */
    private boolean checkRepeatAreaSetupTable(
            SetupAlarmConfirmMesrInfoCustTermBO addData) {

        boolean retCode = true; // リターンコード

        // エリアテーブルからデータソースを取得
        // CWK2-0288SI4 修正開始
        // BaseTableDataModel tableDataModel = (BaseTableDataModel)
        // areaSetupTable.getDataSource();
        BaseTableDataModel tableDataModel =
                (BaseTableDataModel) getVisibleAreaSetupTable().getDataSource();
        // CWK2-0288SI4 修正終了

        // 編集処理
        int numRows = tableDataModel.getNumRows();
        for (int i = 1; i < numRows; i++) {
            // テーブルの詳細テーブル行を1件取得する。
            IBaseTableRow tableRow = tableDataModel.getTableRow(i);
            IBaseTableRowGroup group = tableRow.getTableRowGroup();


            // 同一のレコードが存在する場合、追加を行わない
            if (group.getTableRow(0).getValueAt(3)
                    .equals(Integer.toString(addData.getSitenCd()))
                    && group.getTableRow(0).getValueAt(4)
                            .equals(Integer.toString(addData.getEigyoCd()))
                    && group.getTableRow(0).getValueAt(5)
                            .equals(Integer.toString(addData.getScCd()))) {
                retCode = false;
            }
        }
        return retCode;

    }

    /**
     * <p>[概 要] 追加する行がビル(個別指定)設定テーブルに存在するかどうかチェック処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param addData 追加データ
     * @return 追加チェック結果
     */
    private boolean checkRepeatbilKoTable(SetupAlarmConfirmMesrInfoCustTermBO addData) {

        boolean retCode = true; // リターンコード

        // エリアテーブルからデータソースを取得
        // CWK2-0288SI4 修正開始
        // BaseTableDataModel tableDataModel = (BaseTableDataModel)
        // bilKoTable.getDataSource();
        BaseTableDataModel tableDataModel =
                (BaseTableDataModel) getVisibleBilKoTable().getDataSource();
        // CWK2-0288SI4 修正終了

        // 編集処理
        int numRows = tableDataModel.getNumRows();

        if (addData.getBillId() != null) {
            for (int i = 1; i < numRows; i++) {
                // テーブルの詳細テーブル行を1件取得する。
                IBaseTableRow tableRow = tableDataModel.getTableRow(i);
                IBaseTableRowGroup group = tableRow.getTableRowGroup();


                // 同一のレコードが存在する場合、追加を行わない
                if (group.getTableRow(0).getValueAt(5)
                        .equals(Integer.toString(addData.getSitenCd()))
                        && group.getTableRow(0).getValueAt(6)
                                .equals(Integer.toString(addData.getEigyoCd()))
                        && group.getTableRow(0).getValueAt(7)
                                .equals(Integer.toString(addData.getScCd()))
                        && group.getTableRow(0).getValueAt(8).toString().trim()
                                .equals(addData.getBillId().toString())) {

                    retCode = false;
                }
            }
        } else {
            // ビルが取得できなかった場合、追加を行わない
            retCode = false;
        }

        return retCode;

    }

    /**
     * <p>[概 要] エリア設定コンボボックスの値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param areaComboDetail エリアコンボボックス詳細行
     */
    private void setAreaComboBoxItem(List areaComboDetail) {
        // エリアコンボボックスをクリアする
        areaComboBox.removeAllItems();

        // エリアコンボボックスを活性化する
        areaComboBox.setEnabled(true);
        // 県域,サービスセンタを非活性にする
        prefectureComboBox.setEnabled(false);
        scComboBox.setEnabled(false);

        // 1行目に表示する空行を設定
        BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
        areaComboBox.addBaseComboBoxItem(comboItem1);
        for (int i = 0; i < areaComboDetail.size(); i++) {
            // コンボボックスにセットするエリアを1件取得
            SetupAlarmConfirmMesrInfoCustTermBO detail =
                    (SetupAlarmConfirmMesrInfoCustTermBO) areaComboDetail.get(i);
            // コンボボックスにエリアをセットする
            BaseComboBoxItem comboItem = new BaseComboBoxItem(detail.getSitenNm(),
                    Integer.toString(detail.getSitenCd()));
            areaComboBox.addBaseComboBoxItem(comboItem);
        }
    }

    /**
     * <p>[概 要] 県域コンボボックスにアイテムを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param eigyoComboDetail エリアコンボボックス詳細行
     */
    private void setPrefectureComboBoxItem(List eigyoComboDetail) {
        // 県域コンボボックスをクリアする
        prefectureComboBox.removeAllItems();
        // 県域コンボボックスを活性化する
        prefectureComboBox.setEnabled(true);

        // 1行目に表示する空行を設定
        BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
        prefectureComboBox.addBaseComboBoxItem(comboItem1);
        for (int i = 0; i < eigyoComboDetail.size(); i++) {
            // コンボボックスにセットするエリアを1件取得
            SetupAlarmConfirmMesrInfoCustTermBO detail =
                    (SetupAlarmConfirmMesrInfoCustTermBO) eigyoComboDetail.get(i);
            // コンボボックスにエリアをセットする
            BaseComboBoxItem comboItem = new BaseComboBoxItem(detail.getEigyoNm(),
                    Integer.toString(detail.getEigyoCd()));

            prefectureComboBox.addBaseComboBoxItem(comboItem);
        }
    }

    /**
     * <p>[概 要] サービスセンターコンボボックスにアイテムを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param scComboDetail サービスセンタコンボボックス詳細行
     */
    private void setScComboboxItem(List scComboDetail) {
        // サービスセンタコンボボックスをクリアする
        scComboBox.removeAllItems();
        // サービスセンタコンボボックスを活性化にする
        scComboBox.setEnabled(true);

        // 1行目に表示する空行を設定
        BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
        scComboBox.addBaseComboBoxItem(comboItem1);
        for (int i = 0; i < scComboDetail.size(); i++) {
            // コンボボックスにセットするエリアを1件取得
            SetupAlarmConfirmMesrInfoCustTermBO detail =
                    (SetupAlarmConfirmMesrInfoCustTermBO) scComboDetail.get(i);
            // コンボボックスにエリアをセットする
            BaseComboBoxItem comboItem = new BaseComboBoxItem(detail.getScNm(),
                    Integer.toString(detail.getScCd()));

            scComboBox.addBaseComboBoxItem(comboItem);

        }
    }

    /**
     * <p>[概 要] ビル検索画面呼び出しメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void openBillSearchScreen() {

        if (MHH.isDebug()) {
            MHH.debug("ビル検索画面開始");
        }
        // CWK2-0127MA 追加開始
        // ビル検索画面が表示不可能な場合
        if (!isShowChildFrame()) {
            return;
        }
        // CWK2-0127MA 追加終了
        // CWK2-0127MA 修正開始
        // BilSrchCL frame = new BilSrchCL(this);
        blSrchCL = new BilSrchCL(this);
        // CWK2-0127MA 修正終了
        BilSrchCP parameters = new BilSrchCP();

        // 選択数判別フラグを設定
        parameters.setChoiceSelectedFlg(BilSrchCP.SELECTION_MODE_MULTI);
        // 業拡判断フラグを設定
        parameters.setGyokakuFlg(BilSrchCP.GYOKAKU_MODE_OFF);
        // 東西OPC判別フラグ
        parameters.setWeOpcFlg(3);
        // CWK2-0127MA 修正開始
        // frame.setVisible(true);
        // frame.receiveParentParameter(parameters);
        // frame.displayBilSrch();
        blSrchCL.setVisible(true);
        blSrchCL.receiveParentParameter(parameters);
        blSrchCL.displayBilSrch();
        // CWK2-0127MA 修正終了
    }

    /**
     * <p>[概 要] ビル検索画面を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param newDelivList ビル検索画面からの戻り値
     */
    @Override
    public void bilSrchCallBack(List newDelivList) {

        if (MHH.isDebug()) {
            MHH.debug("ビル検索画面終了");
        }

        if (newDelivList.size() != 0) {

            // 行グループ作成用のビジネスオブジェクトを作成
            SetupAlarmConfirmMesrInfoCustTermBO resMessage =
                    new SetupAlarmConfirmMesrInfoCustTermBO();

            Iterator delivItr = newDelivList.iterator();

            while (delivItr.hasNext()) {
                BilDataCP bilDataCp = (BilDataCP) delivItr.next();
                resMessage.setSitenCd(bilDataCp.getSitenCd());
                resMessage.setEigyoCd(bilDataCp.getEigyoCd());
                resMessage.setScCd(bilDataCp.getScCd());
                resMessage.setBillId(bilDataCp.getBillId());

                if (bilDataCp.getSitenNm() == null) {
                    resMessage.setSitenNm("？？？？？");
                } else {
                    resMessage.setSitenNm(bilDataCp.getSitenNm());
                }

                if (bilDataCp.getEigyoNm() == null) {
                    resMessage.setEigyoNm("？？？？？");
                } else {
                    resMessage.setEigyoNm(bilDataCp.getEigyoNm());
                }

                if (bilDataCp.getScNm() == null) {
                    resMessage.setScNm("？？？？？？？？？？");
                } else {
                    resMessage.setScNm(bilDataCp.getScNm());
                }

                if (bilDataCp.getBillNm() == null) {
                    resMessage.setBillNm("？？？？？？？？？？？？");
                } else {
                    resMessage.setBillNm(bilDataCp.getBillNm());
                }

                if (bilDataCp.getSisnkaiNm() == null) {
                    resMessage.setSisnkaiNm("？？？？？？？？？？？？？？？？？？？？");
                } else {
                    resMessage.setSisnkaiNm(bilDataCp.getSisnkaiNm());
                }

                if (bilDataCp.getBillRankName() == null) {
                    // ビルランクがnullの場合、（全角スペース）をセットする
                    resMessage.setBlRank("　");
                } else {
                    // ビルランクを設定
                    resMessage.setBlRank(bilDataCp.getBillRankName());
                }

                // エリアビルの重複をチェック
                if (checkRepeatbilKoTable(resMessage)) {
                    // コンパレータを設定
                    // CWK2-0288SI4 修正開始
                    // bilKoTable.setComparator(new DataCompareBilKo());
                    getVisibleBilKoTable().setComparator(new DataCompareBilKo());
                    // CWK2-0288SI4 修正終了

                    // 個別テーブルに行をソートしながら追加する
                    // CWK2-0288SI4 修正開始
                    // bilKoTable.compareAdditionTableRowGroup(makeGroup(resMessage, 2,
                    // 1));
                    getVisibleBilKoTable()
                            .compareAdditionTableRowGroup(makeGroup(resMessage, 2, 1));
                    // CWK2-0288SI4 修正終了
                }
            }

        }
    }

    /**
     * <p>[概 要] 警報種別設定の初期表示情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param detail 警報種別設定詳細行
     */
    private void setAlarmSbtInfomation(List detail) {

        // チェックボックスをクリア
        smjCheckBox.setSelected(false);
        mjCheckBox.setSelected(false);
        mnCheckBox.setSelected(false);
        stCheckBox.setSelected(false);
        powerfailCheckBox.setSelected(false);
        commTrblCheckBox.setSelected(false);

        for (int i = 0; i < detail.size(); i++) {
            int alarmSbt = Integer.parseInt(detail.get(i).toString());
            switch (alarmSbt) {
                case KeihouSbtCdConstants.SMJ: // SMJ
                    smjCheckBox.setSelected(true);
                    break;
                case KeihouSbtCdConstants.MJ: // MJ
                    mjCheckBox.setSelected(true);
                    break;
                case KeihouSbtCdConstants.MN: // MN
                    mnCheckBox.setSelected(true);
                    break;
                case KeihouSbtCdConstants.ST: // ST
                    stCheckBox.setSelected(true);
                    break;
                case KeihouSbtCdConstants.POWER_FAILURE: // 停電
                    powerfailCheckBox.setSelected(true);
                    break;
                case KeihouSbtCdConstants.COMM_TROUBLE: // 通信異常
                    commTrblCheckBox.setSelected(true);
                    break;
                default:
                    break;
            }
        }
    }

    /**
     * <p>[概 要] 端子種別設定の初期表示情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param detail 警報種別設定詳細行
     */
    private void setTikiSbtInfomation(List detail) {

        // チェックボックスをクリア
        storageDischargeCheckBox.setSelected(false);
        storageChargeCheckBox.setSelected(false);
        engOpeCheckBox.setSelected(false);
        engTrblCheckBox.setSelected(false);

        for (int i = 0; i < detail.size(); i++) {
            int alarmSbt = Integer.parseInt(detail.get(i).toString());
            switch (alarmSbt) {
                case TikiTansiSbtCdConstants.BATTERY_DISCHARGE: // 蓄電池放電
                    storageDischargeCheckBox.setSelected(true);
                    break;
                case TikiTansiSbtCdConstants.BATTERY_CHARGE: // 蓄電池充電
                    storageChargeCheckBox.setSelected(true);
                    break;
                case TikiTansiSbtCdConstants.ENGINE_OPERATION: // エンジン運転
                    engOpeCheckBox.setSelected(true);
                    break;
                case TikiTansiSbtCdConstants.ENGINE_TROUBLE: // エンジン故障
                    engTrblCheckBox.setSelected(true);
                    break;
                default:
                    break;
            }
        }
    }


    /**
     * <p>[概 要] エリア設定情報の削除処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param tableFlg テーブル種類
     */
    private void removeAreaSetupInfo(int tableFlg) {
        if (tableFlg == 1) {
            // エリア～ビルの現在選択行のレコードを削除する
            // CWK2-0288SI4 修正開始
            // areaSetupTable.removeTableRowGroup
            // ((IBaseTableRowGroup)areaSetupTable.getSelectedTableRowGroup().get(0));
            getVisibleAreaSetupTable().removeTableRowGroup(
                    (IBaseTableRowGroup) getVisibleAreaSetupTable()
                            .getSelectedTableRowGroup().get(0));
            // CWK2-0288SI4 修正終了
        } else if (tableFlg == 2) {
            // ビル(個別指定)設定の現在選択行のレコードを削除する
            // CWK2-0288SI4 修正開始
            // bilKoTable.removeTableRowGroup
            // ((IBaseTableRowGroup)bilKoTable.getSelectedTableRowGroup().get(0));
            getVisibleBilKoTable().removeTableRowGroup(
                    (IBaseTableRowGroup) getVisibleBilKoTable().getSelectedTableRowGroup()
                            .get(0));
            // CWK2-0288SI4 修正終了
        }
    }

    /**
     * <p>[概 要] チェックボックスを活性もしくは非活性にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0288SI4 引数を変更</p>
     *
     * @param targetTable 変更対象テーブル
     * @param enableFlag  活性フラグ
     */
    // CWK2-0288SI4 修正開始
    // private void setCheckBoxEnabled(int tableType, boolean enableFlag) {
    private void setCheckBoxEnabled(BaseTable targetTable, boolean enableFlag) {
        // CWK2-0288SI4 修正終了
        // CWK2-0288SI4修正開始
        // BaseTableDataModel tableDataModel = null;
        // if (tableType == SetteiCdConstants.BUILDING) {
        // // ビルテーブルからデータソースを取得
        // tableDataModel = (BaseTableDataModel) bilSetupTable.getDataSource();
        // } else {
        // // 設備テーブルからデータソースを取得
        // tableDataModel = (BaseTableDataModel) equipSetupTable.getDataSource();
        // }
        BaseTableDataModel tableDataModel =
                (BaseTableDataModel) targetTable.getDataSource();
        // CWK2-0288SI4 修正終了

        // 選択チェックボックスを非活性にする
        int numRows = tableDataModel.getNumRows();
        for (int i = 1; i < numRows; i++) {
            // テーブルの詳細テーブル行を1件取得する
            IBaseTableRow tableRow = tableDataModel.getTableRow(i);
            IBaseTableRowGroup group = tableRow.getTableRowGroup();
            // CWK2-0288SI4修正開始
            // BaseCheckBox cBox = new BaseCheckBox();
            // cBox = (BaseCheckBox)group.getTableRow(0).getValueAt(0);
            // cBox.setEnabled(enableFlag);
            // cBox.setVisible(true);
            // group.getTableRow(0).setValueAt(cBox, 0);
            BaseCheckBox cBox = (BaseCheckBox) group.getTableRow(0).getValueAt(0);
            cBox.setEnabled(enableFlag);
            // CWK2-0288SI4 修正終了

        }
        // CWK2-0288SI4 削除開始
        // if (tableType == SetteiCdConstants.BUILDING) {
        // // ビルテーブルからデータソースを取得
        // bilSetupTable.setVisible(true);
        // bilSetupTable.repaint();
        // } else {
        // // 設備テーブルからデータソースを取得
        // equipSetupTable.setVisible(true);
        // equipSetupTable.repaint();
        // }
        // CWK2-0288SI4 削除終了
    }

    /**
     * <p>[概 要] コンボボックスを非活性にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setDisableCombobox() {
        prefectureComboBox.setEnabled(false);
        scComboBox.setEnabled(false);

    }

    /**
     * <p>[概 要] 登録チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 登録チェック結果
     */
    private boolean checkEntrySetupMonitorArea() {

        // チェック結果
        boolean result = true;
        // 激甚判定
        int operation = TermManageUtil
                .getUpdOperation(ClientCommonInfo.getInstance().getUserKbnCd());
        if (operation == NullValueConstants.INT_NULL) {
            // CWK2-0152FC2 修正行
            // dialog = getDialog("CB12008",
            dialog = getDialog("CB18005",
                    DialogConstants.MESSAGE_KIND_WARNING,
                    DialogConstants.BUTTON_KIND_OK,
                    null);
            dialog.showDialog();
            return false;
        }
        // 運用状態フラグの設定
        operationFlg = (operation == GekijinFlgConstants.SEVERE_OPERATION ? true : false);

        // ビル設定、設備設定で全ビル、全設備以外が設定されている場合
        // 1つ以上チェックがされているかどうかチェック

        // ビルテーブルの選択をチェック
        if (!checkSelectedAsstManageCo(0)) {
            // ビルの「選択」に１つもチェックが入っていない場合

            if (billsisanRadioButton.isSelected()) {
                String[] putMessage = {"ビル資産"};
                dialog = getDialog("CB18002",
                        DialogConstants.MESSAGE_KIND_WARNING,
                        DialogConstants.BUTTON_KIND_OK,
                        putMessage);
                dialog.showDialog();
            } else if (equipBilRadioButton.isSelected()) {
                String[] putMessage = {"設備資産"};
                dialog = getDialog("CB18002",
                        DialogConstants.MESSAGE_KIND_WARNING,
                        DialogConstants.BUTTON_KIND_OK,
                        putMessage);
                dialog.showDialog();
            }
            return false;
        }
        // 設備テーブルの選択をチェック
        if (!checkSelectedAsstManageCo(1)) {
            String[] putMessage = {"設備資産"};
            // 設備の「選択」に１つもチェックが入っていない場合
            dialog = getDialog("CB18002",
                    DialogConstants.MESSAGE_KIND_WARNING,
                    DialogConstants.BUTTON_KIND_OK,
                    putMessage);
            dialog.showDialog();
            return false;
        }

        return result;

    }


    /**
     * <p>[概 要] ビルテーブル,設備テーブルの選択チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param tableType テーブルタイプ
     * @return 選択チェック結果
     */
    private boolean checkSelectedAsstManageCo(int tableType) {

        boolean result = false;

        // 全ビル、全設備、業拡の場合、チェックしない
        if ((tableType == 0 && allBillRadioButton.isSelected())
                || (tableType == 0 && gyokakuRadioButton.isSelected())) {
            return true;
        } else if (tableType == 1 && allequipRadioButton.isSelected()) {
            return true;
        }

        BaseTableDataModel tableDataModel = null;
        if (tableType == 0) {
            // ビルテーブルからデータソースを取得
            // CWK2-0288SI4修正開始
            // tableDataModel = (BaseTableDataModel) bilSetupTable.getDataSource();
            tableDataModel =
                    (BaseTableDataModel) getVisibleBilSetupTable().getDataSource();
            // CWK2-0288SI4 修正終了
        } else {
            // 設備テーブルからデータソースを取得
            // CWK2-0288SI4修正開始
            // tableDataModel = (BaseTableDataModel) equipSetupTable.getDataSource();
            tableDataModel =
                    (BaseTableDataModel) getVisibleEquipSetupTable().getDataSource();
            // CWK2-0288SI4 修正終了
        }

        // 選択チェックを行う
        int numRows = tableDataModel.getNumRows();
        for (int i = 1; i < numRows; i++) {
            // テーブルの詳細テーブル行を1件取得する。
            IBaseTableRow tableRow = tableDataModel.getTableRow(i);
            IBaseTableRowGroup group = tableRow.getTableRowGroup();
            BaseCheckBox cBox = new BaseCheckBox();
            cBox = (BaseCheckBox) group.getTableRow(0).getValueAt(0);

            // チェックボックスがONだったら、リターン
            if (cBox.isSelected()) {
                return true;
            }
        }

        return result;

    }

    /**
     * <p>[概 要] エリア情報の重複チェックを行い、登録リストにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void checkAreaRepeat() {

        // 対象設定用監視区域設定登録用リストを初期化する
        entryTsKanAreaList = new ArrayList();

        // エリアテーブルからデータソースを取得
        // CWK2-0288SI4修正開始
        // BaseTableDataModel tableDataModel = (BaseTableDataModel)
        // areaSetupTable.getDataSource();
        BaseTableDataModel tableDataModel =
                (BaseTableDataModel) getVisibleAreaSetupTable().getDataSource();
        // CWK2-0288SI4 修正終了

        // テーブルの行数を取得
        int numRows = tableDataModel.getNumRows();

        // エリアテーブルにレコードがない場合、チェック終了
        if (tableDataModel.getNumRows() < 2) {
            return;
        }
        // 1行目を無条件に登録用リストに追加
        IBaseTableRow tableRow = tableDataModel.getTableRow(1);
        IBaseTableRowGroup group = tableRow.getTableRowGroup();
        entryTsKanAreaList.add(setBoForEntryCustMonitorArea(group));

        IBaseTableRow tableRow2 = null;
        IBaseTableRowGroup group2 = null;
        // 登録したレコードを前レコードとして保存
        IBaseTableRowGroup group1 = group;

        for (int j = 1; j < numRows; j++) {
            // テーブルの詳細テーブル行を1件取得する。
            tableRow2 = tableDataModel.getTableRow(j);
            group2 = tableRow2.getTableRowGroup();

            // ブロック支店が重複していない場合、登録用リストに追加
            if (!group1.getTableRow(0).getValueAt(3)
                    .equals(group2.getTableRow(0).getValueAt(3))) {
                // 登録用リストに追加
                entryTsKanAreaList.add(setBoForEntryCustMonitorArea(group2));
                // 登録したレコードを前レコードとして保存
                group1 = group2;
            } else if (group1.getTableRow(0).getValueAt(4) != "0") {
                // 前レコードの県域支店CDが0でない場合
                if (!group1.getTableRow(0).getValueAt(4)
                        .equals(group2.getTableRow(0).getValueAt(4))) {
                    // 登録用リストに追加
                    entryTsKanAreaList.add(setBoForEntryCustMonitorArea(group2));
                    // 登録したレコードを前レコードとして保存
                    group1 = group2;

                } else if (group1.getTableRow(0).getValueAt(5) != "0") {
                    // 前レコードのサービスセンタCDが0でない場合
                    if (!group1.getTableRow(0).getValueAt(5)
                            .equals(group2.getTableRow(0).getValueAt(5))) {
                        // 登録用リストに追加
                        entryTsKanAreaList.add(setBoForEntryCustMonitorArea(group2));
                        // 登録したレコードを前レコードとして保存
                        group1 = group2;
                    }
                }
            }
        }
    }


    /**
     * <p>[概 要] 対象設定用監視区域設定登録用リストに追加するビジネスオブジェクト型の行を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param group 行グループ
     * @return ビジネスオブジェクト
     */
    private SetupAlarmConfirmMesrInfoCustTermBO setBoForEntryCustMonitorArea(
            IBaseTableRowGroup group) {

        SetupAlarmConfirmMesrInfoCustTermBO bo =
                new SetupAlarmConfirmMesrInfoCustTermBO();
        // ブロック支店CDをセット
        bo.setSitenCd(Integer.parseInt(group.getTableRow(0).getValueAt(3).toString()));
        // 県域支店CDをセット
        bo.setEigyoCd(Integer.parseInt(group.getTableRow(0).getValueAt(4).toString()));
        // サービスセンタCDをセット
        bo.setScCd(Integer.parseInt(group.getTableRow(0).getValueAt(5).toString()));
        // 設定状況CDをセット

        // 県域支店CDが0の場合、ブロック支店までをセット
        if ("0".equals(group.getTableRow(0).getValueAt(4).toString())) {
            bo.setSetteiCd(SetteiCdConstants.BLOC);
        } else if ("0".equals(group.getTableRow(0).getValueAt(5).toString())) {
            // サービスセンタCDが0の場合、県域支店までをセット
            bo.setSetteiCd(SetteiCdConstants.REGION);
        } else {
            // サービスセンタCD支店までをセット
            bo.setSetteiCd(SetteiCdConstants.SC);
        }

        return bo;

    }


    /**
     * <p>[概 要] 登録情報編集処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void editEntryInfomation() {
        // ビルテーブル編集処理
        bilColList = editSelectedAsstManageCo(SetteiCdConstants.BUILDING);

        // 設備テーブル編集処理
        equipColList = editSelectedAsstManageCo(SetteiCdConstants.EQUIPMENT);

        // 警報種別設定編集処理
        editAlarmSbt();
        // 端子種別設定編集処理
        editTikiSbt();

        // ビル(個別指定)設定編集処理
        bilKoList = editBilKoTableInfo();

    }

    /**
     * <p>[概 要] ビル(個別指定)設定を登録用に編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return ビル(個別指定)設定詳細行リスト
     */
    private List editBilKoTableInfo() {
        List li = new ArrayList();

        // エリアテーブルからデータソースを取得
        // CWK2-0288SI4修正開始
        // BaseTableDataModel tableDataModel = (BaseTableDataModel)
        // bilKoTable.getDataSource();
        BaseTableDataModel tableDataModel =
                (BaseTableDataModel) getVisibleBilKoTable().getDataSource();
        // CWK2-0288SI4 修正終了

        // テーブルの行数を取得
        int numRows = tableDataModel.getNumRows();

        for (int i = 1; i < numRows; i++) {
            SetupAlarmConfirmMesrInfoCustTermBO bo =
                    new SetupAlarmConfirmMesrInfoCustTermBO();

            // ビル(個別指定)設定より行を1件取得
            IBaseTableRow tableRow = tableDataModel.getTableRow(i);
            IBaseTableRowGroup group = tableRow.getTableRowGroup();

            // ブロック支店CDをセット
            bo.setSitenCd(
                    Integer.parseInt(group.getTableRow(0).getValueAt(5).toString()));
            // 県域支店CDをセット
            bo.setEigyoCd(
                    Integer.parseInt(group.getTableRow(0).getValueAt(6).toString()));
            // サービスセンタCDをセット
            bo.setScCd(Integer.parseInt(group.getTableRow(0).getValueAt(7).toString()));
            // ビルIDをセット
            bo.setBillId(group.getTableRow(0).getValueAt(8).toString());

            // 設定状況CDをセット
            // 県域支店CDが0の場合、ブロック支店までをセット
            if ("0".equals(group.getTableRow(0).getValueAt(5).toString())) {
                bo.setSetteiCd(SetteiCdConstants.BLOC);
            } else if ("0".equals(group.getTableRow(0).getValueAt(6).toString())) {
                // サービスセンタCDが0の場合、県域支店までをセット
                bo.setSetteiCd(SetteiCdConstants.REGION);
            } else if ("0".equals(group.getTableRow(0).getValueAt(7).toString())) {
                // ビルIDが0の場合、サービスセンタCD支店までをセット
                bo.setSetteiCd(SetteiCdConstants.SC);
            } else {
                // ビルをセット
                bo.setSetteiCd(SetteiCdConstants.BUILDING);
            }
            li.add(bo);

        }

        return li;
    }

    /**
     * <p>[概 要] ビルテーブル、設備テーブルを登録用に編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param tableType テーブルタイプ
     * @return ビル設定詳細行リストまたは設備設定詳細行リスト
     */
    private List editSelectedAsstManageCo(int tableType) {

        SetupAlarmConfirmMesrInfoCustTermBO bo = null;
        List list = new ArrayList();

        // 全ビル、全資産の場合、全ビルを登録
        if ((tableType == SetteiCdConstants.BUILDING && allBillRadioButton.isSelected()
                || tableType == SetteiCdConstants.EQUIPMENT
                        && allequipRadioButton.isSelected())) {
            bo = new SetupAlarmConfirmMesrInfoCustTermBO();
            // 全ビルを登録
            bo.setSisnkaiCd(0);
            bo.setSetteiCd(SetteiCdConstants.ALL);
            list.add(bo);

        } else if ((tableType == SetteiCdConstants.BUILDING
                && gyokakuRadioButton.isSelected())) {
            // 業拡有りビルのみを登録

            bo = new SetupAlarmConfirmMesrInfoCustTermBO();
            // 業拡設備を登録
            bo.setSisnkaiCd(0);
            bo.setSetteiCd(SetteiCdConstants.EXBIZ_EQUIP_ON);
            list.add(bo);

        } else {
            BaseTableDataModel tableDataModel = null;
            if (tableType == SetteiCdConstants.BUILDING) {
                // ビルテーブルからデータソースを取得
                // CWK2-0288SI4 修正開始
                // tableDataModel = (BaseTableDataModel) bilSetupTable.getDataSource();
                tableDataModel =
                        (BaseTableDataModel) getVisibleBilSetupTable().getDataSource();
                // CWK2-0288SI4 修正終了
            } else {
                // 設備テーブルからデータソースを取得
                // CWK2-0288SI4 修正開始
                // tableDataModel = (BaseTableDataModel) equipSetupTable.getDataSource();
                tableDataModel =
                        (BaseTableDataModel) getVisibleEquipSetupTable().getDataSource();
                // CWK2-0288SI4 修正終了
            }

            // 編集処理
            int numRows = tableDataModel.getNumRows();
            for (int i = 1; i < numRows; i++) {
                // テーブルの詳細テーブル行を1件取得する。
                IBaseTableRow tableRow = tableDataModel.getTableRow(i);
                IBaseTableRowGroup group = tableRow.getTableRowGroup();
                BaseCheckBox cBox = new BaseCheckBox();
                cBox = (BaseCheckBox) group.getTableRow(0).getValueAt(0);
                // 選択がONの場合のみ登録用リストに登録する
                if (cBox.isSelected()) {
                    bo = new SetupAlarmConfirmMesrInfoCustTermBO();
                    bo.setSisnkaiCd(Integer
                            .parseInt(group.getTableRow(0).getValueAt(3).toString()));
                    bo.setSetteiCd(SetteiCdConstants.INDIVIDUAL);
                    list.add(bo);
                }
            }
        }

        return list;
    }

    /**
     * <p>[概 要] 警報種別設定を登録用リストに編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void editAlarmSbt() {
        ararmSbtList = new ArrayList();
        SetupAlarmConfirmMesrInfoCustTermBO bo =
                new SetupAlarmConfirmMesrInfoCustTermBO();
        if (smjCheckBox.isSelected()) { // SMJチェックボックス
            bo.setKeihousbtCd(KeihouSbtCdConstants.SMJ);
            ararmSbtList.add(bo);
        }
        if (mjCheckBox.isSelected()) { // MJチェックボックス
            bo = new SetupAlarmConfirmMesrInfoCustTermBO();
            bo.setKeihousbtCd(KeihouSbtCdConstants.MJ);
            ararmSbtList.add(bo);
        }
        if (mnCheckBox.isSelected()) { // MNチェックボックス
            bo = new SetupAlarmConfirmMesrInfoCustTermBO();
            bo.setKeihousbtCd(KeihouSbtCdConstants.MN);
            ararmSbtList.add(bo);
        }
        if (stCheckBox.isSelected()) { // STチェックボックス
            bo = new SetupAlarmConfirmMesrInfoCustTermBO();
            bo.setKeihousbtCd(KeihouSbtCdConstants.ST);
            ararmSbtList.add(bo);
        }
        if (powerfailCheckBox.isSelected()) { // 停電チェックボックス
            bo = new SetupAlarmConfirmMesrInfoCustTermBO();
            bo.setKeihousbtCd(KeihouSbtCdConstants.POWER_FAILURE);
            ararmSbtList.add(bo);
        }
        if (commTrblCheckBox.isSelected()) { // 通信異常チェックボックス
            bo = new SetupAlarmConfirmMesrInfoCustTermBO();
            bo.setKeihousbtCd(KeihouSbtCdConstants.COMM_TROUBLE);
            ararmSbtList.add(bo);
        }
    }

    /**
     * <p>[概 要] 端子種別設定を登録用リストに編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void editTikiSbt() {
        tikiSbtList = new ArrayList();
        SetupAlarmConfirmMesrInfoCustTermBO bo =
                new SetupAlarmConfirmMesrInfoCustTermBO();
        if (storageDischargeCheckBox.isSelected()) {
            bo.setKeihousbtCd(TikiTansiSbtCdConstants.BATTERY_DISCHARGE);
            tikiSbtList.add(bo);
        }
        if (storageChargeCheckBox.isSelected()) {
            bo = new SetupAlarmConfirmMesrInfoCustTermBO();
            bo.setKeihousbtCd(TikiTansiSbtCdConstants.BATTERY_CHARGE);
            tikiSbtList.add(bo);
        }
        if (engOpeCheckBox.isSelected()) {
            bo = new SetupAlarmConfirmMesrInfoCustTermBO();
            bo.setKeihousbtCd(TikiTansiSbtCdConstants.ENGINE_OPERATION);
            tikiSbtList.add(bo);
        }
        if (engTrblCheckBox.isSelected()) {
            bo = new SetupAlarmConfirmMesrInfoCustTermBO();
            bo.setKeihousbtCd(TikiTansiSbtCdConstants.ENGINE_TROUBLE);
            tikiSbtList.add(bo);
        }
    }


    /**
     * <p>[概 要] 画面間パラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param newParam パラメータ
     */
    public void setParameter(TermManageCP newParam) {
        if (parentFrame == null) {
            parentFrame = newParam.getFrame();
        }
        param = newParam;
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param answer 押下ボタン情報
     */
    @Override
    public void receiveDialogAnswer(int answer) {
        // CWK2-0034FC 修正開始
        // ウィンドウが初期表示かつウィンドウクローズ判定フラグがtrueの場合、ウィンドウを強制クローズする。
        if (nowFirstOpen && isWindowClose) {
            closeActionPerformed();
        }
        // CWK2-0034FC 修正終了

        if (answer == DialogConstants.YES_OPTION) {
            // 監視区域設定登録処理を実行
            entrySetupMonitorArea();

            // OKボタン押下処理
        } else if (answer == DialogConstants.BUTTON_KIND_OK) {
            return;
        } else {
            return;
        }
    }

    /**
     * <p>[概 要] ポップアップを生成するクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     * 使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     *
     * @author 木下 章子
     */
    public final class PopupTableRowGroup extends BaseTableRowGroup {

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         *
         * @param param テーブル項目数
         */
        public PopupTableRowGroup(int param) {
            super(param);
        }

        /**
         * <p>[概 要] 行グループにマウスでクリックされたことを通知されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         *
         * @param event     マウスイベント
         * @param tableType テーブルタイプ
         */
        public void mouseClicked(MouseEvent event, int tableType) {

            // II-V1-4 変更行
            // if (event.getButton() == MouseEvent.BUTTON3) {
            if (event.getModifiers() == MouseEvent.BUTTON3_MASK) {
                // 右クリックされたとき

                if (tableType == 1) {
                    // ポップアップメニューをテーブル上に表示
                    // CWK2-0288SI4 修正開始
                    // popupMenuArea.show(areaSetupTable, event.getX(), event.getY());
                    popupMenuArea.show(getVisibleAreaSetupTable(), event.getX(),
                            event.getY());
                    // CWK2-0288SI4 修正修了
                } else if (tableType == 2) {
                    // ポップアップメニューをテーブル上に表示
                    // CWK2-0288SI4 修正開始
                    // popupMenuBil.show(bilKoTable, event.getX(), event.getY());
                    popupMenuBil.show(getVisibleBilKoTable(), event.getX(), event.getY());
                    // CWK2-0288SI4 修正修了

                }
            }
        }
    }

    /**
     * <p>[概 要] エリアテーブルのマウスリスナークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     * 使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     *
     * @author 木下 章子
     */
    protected final class AreaSetupTableMouseListener extends MouseAdapter {

        /**
         * <p>[概 要] コンポーネント上でマウスがクリックされると呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         *
         * @param event
         * @see java.awt.event.MouseListener#mouseClicked(java.awt.event.MouseEvent)
         */
        @Override
        public void mouseClicked(MouseEvent event) {
            // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、
            // 列インデックスを取得
            // CWK2-0288SI4 修正開始
            // JCCellPosition cp = areaSetupTable.XYToCell(event.getX(), event.getY());
            JCCellPosition cp =
                    getVisibleAreaSetupTable().XYToCell(event.getX(), event.getY());
            // CWK2-0288SI4 修正修了
            int cpRow = cp.row;
            int cpColumn = cp.column;
            if (-999 == cpRow || cpColumn == -999) {
                // 全行、及び全列のときは何もしない
                return;
            }
            // テーブルからデータソースを取得
            // CWK2-0288SI4 修正開始
            // BaseTableDataModel tableDataModel = (BaseTableDataModel)
            // areaSetupTable.getDataSource();
            BaseTableDataModel tableDataModel =
                    (BaseTableDataModel) getVisibleAreaSetupTable().getDataSource();
            // CWK2-0288SI4 修正修了

            // マウスで選択された行を取得
            IBaseTableRow tableRow = tableDataModel.getTableRow(cpRow);

            // 行が所属する行グループを取得
            IBaseTableRowGroup group = tableRow.getTableRowGroup();

            if (group != null && group instanceof PopupTableRowGroup group2) {
                if (group.getTableRow(0).getValueAt(0) != null) {

                    // 行グループにマウスでクリックされたことを通知
                    group2.mouseClicked(event, 1);
                }
            }
        }
    }

    /**
     * <p>[概 要] ビル(個別指定)設定テーブルのマウスリスナークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     * 使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     *
     * @author 木下 章子
     */
    protected final class BilKoTableMouseListener extends MouseAdapter {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid =
                "$Id: SetupAlarmConfirmMesrInfoCustTermCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンポーネント上でマウスがクリックされると呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         *
         * @param event マウスクリックイベント
         * @see java.awt.event.MouseListener#mouseClicked(java.awt.event.MouseEvent)
         */
        @Override
        public void mouseClicked(MouseEvent event) {
            // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、
            // 列インデックスを取得
            // CWK2-0288SI4 修正開始
            // JCCellPosition cp = bilKoTable.XYToCell(event.getX(), event.getY());
            JCCellPosition cp =
                    getVisibleBilKoTable().XYToCell(event.getX(), event.getY());
            // CWK2-0288SI4 修正修了
            int cpRow = cp.row;
            int cpColumn = cp.column;
            if (-999 == cpRow || cpColumn == -999) {
                // 全行、及び全列のときは何もしない
                return;
            }
            // テーブルからデータソースを取得
            // CWK2-0288SI4 修正開始
            // BaseTableDataModel tableDataModel = (BaseTableDataModel)
            // bilKoTable.getDataSource();
            BaseTableDataModel tableDataModel =
                    (BaseTableDataModel) getVisibleBilKoTable().getDataSource();
            // CWK2-0288SI4 修正修了

            // マウスで選択された行を取得
            IBaseTableRow tableRow = tableDataModel.getTableRow(cpRow);

            // 行が所属する行グループを取得
            IBaseTableRowGroup group = tableRow.getTableRowGroup();

            if (group != null && group instanceof PopupTableRowGroup group2) {
                if (group.getTableRow(0).getValueAt(0) != null) {

                    // 行グループにマウスでクリックされたことを通知
                    group2.mouseClicked(event, 2);
                }
            }
        }
    }

    /**
     * <p>[概 要] エリアビル設定スプレッドのコンパレータインナクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     * 使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     *
     * @author 木下 章子
     */
    protected final class DataCompare implements Comparator {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid =
                "$Id: SetupAlarmConfirmMesrInfoCustTermCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] 比較対象行の減算結果を数値で返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         *
         * @param o1 比較対象の行
         * @param o2 追加行
         * @return int 減算結果
         */
        @Override
        public int compare(Object o1, Object o2) {
            // ブロック支店CDを比較
            int comp1 = Integer.parseInt(
                    ((BaseTableRowGroup) o1).getTableRow(0).getValueAt(3).toString());
            int comp2 = Integer.parseInt(
                    ((BaseTableRowGroup) o2).getTableRow(0).getValueAt(3).toString());
            int result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            // ブロック支店CDが同じときは県域支店CDで比較
            comp1 = Integer.parseInt(
                    ((BaseTableRowGroup) o1).getTableRow(0).getValueAt(4).toString());
            comp2 = Integer.parseInt(
                    ((BaseTableRowGroup) o2).getTableRow(0).getValueAt(4).toString());
            result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            // 県域支店CDが同じときはサービスセンタCDで比較
            comp1 = Integer.parseInt(
                    ((BaseTableRowGroup) o1).getTableRow(0).getValueAt(5).toString());
            comp2 = Integer.parseInt(
                    ((BaseTableRowGroup) o2).getTableRow(0).getValueAt(5).toString());
            result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            return result;
        }
    }

    /**
     * <p>[概 要] ビル（個別指定）設定スプレッドのコンパレータインナクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     * 使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     *
     * @author 木下 章子
     */
    protected final class DataCompareBilKo implements Comparator {

        /**
         * <p>[概 要] 比較対象行の減算結果を数値で返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         *
         * @param o1 比較対象の行
         * @param o2 追加行
         * @return int 減算結果
         */
        @Override
        public int compare(Object o1, Object o2) {
            // ブロック支店CDを比較
            int comp1 = Integer.parseInt(
                    ((BaseTableRowGroup) o1).getTableRow(0).getValueAt(5).toString());
            int comp2 = Integer.parseInt(
                    ((BaseTableRowGroup) o2).getTableRow(0).getValueAt(5).toString());
            int result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            // ブロック支店CDが同じときは県域支店CDで比較
            comp1 = Integer.parseInt(
                    ((BaseTableRowGroup) o1).getTableRow(0).getValueAt(6).toString());
            comp2 = Integer.parseInt(
                    ((BaseTableRowGroup) o2).getTableRow(0).getValueAt(6).toString());
            result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            // 県域支店CDが同じときはサービスセンタCDで比較
            comp1 = Integer.parseInt(
                    ((BaseTableRowGroup) o1).getTableRow(0).getValueAt(7).toString());
            comp2 = Integer.parseInt(
                    ((BaseTableRowGroup) o2).getTableRow(0).getValueAt(7).toString());
            result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            // サービスセンタCDが同じときはビルIDで比較
            String compBill1 =
                    ((BaseTableRowGroup) o1).getTableRow(0).getValueAt(8).toString();
            String compBill2 =
                    ((BaseTableRowGroup) o2).getTableRow(0).getValueAt(8).toString();
            result = compBill1.compareTo(compBill2);

            return result;
        }
    }
}

/*
 * $Log: SetupAlarmConfirmMesrInfoCustTermCL.java,v $
 * Revision 1.1.1.1 2017/04/26 10:02:12 cvs
 *
 *
 */
